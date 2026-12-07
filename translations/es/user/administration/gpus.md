---
label: GPUs
order: 84
---

# GPUs

Una tarjeta gráfica suele albergar un solo modelo a la vez: el modelo de lenguaje, el de imágenes o el de voz. La pestaña **GPUs** de la
página de administración permite que los modelos y servidores de una misma tarjeta se turnen en ella, de modo que una imagen o un audiolibro no empiecen mientras el modelo de
lenguaje ocupa toda la tarjeta, y que el modelo de lenguaje vuelva cuando se necesite.

Lo configuras una vez, como administrador; después, cada usuario elige un bloqueo para su IA o sus backends.

<a id="what-it-is-made-of"></a>

## De qué se compone

| | |
|---|---|
| **GPU** | Una tarjeta (o cualquier máquina que albergue un modelo a la vez): su nombre, **Also used outside Marginalia** (consulta [más abajo](#a-gpu-that-others-use-too)) y el **card arbiter** con su token, cuando otros programas comparten la tarjeta a través de gpu-control (consulta [Sharing the card with other programs](#sharing-the-card-with-other-programs)). |
| **GPU lock** (bloqueo de GPU) | Una forma de usar una GPU: lo que está cargado en ella. Por ejemplo, *Modelo de lenguaje*, *ComfyUI* y *Voz* en la misma GPU. Un bloqueo tiene dos listas ordenadas de pasos: los **acquire steps** lo cargan (arrancar un contenedor, cargar un modelo, descargar lo que deba salir antes) y los **release steps** liberan de él la tarjeta (detener el contenedor, descargar el modelo). Una tercera lista, los **steps before every job**, se ejecuta antes de cada trabajo del bloqueo, tanto si la GPU lo tiene cargado como si no (antes de los acquire steps cuando no lo tiene): es para lo que hay que asegurar siempre, porque otra cosa puede haber usado la tarjeta. **Jobs at once** limita cuántos trabajos del bloqueo se ejecutan a la vez (un servidor de imágenes que genera una imagen cada vez: 1; 0 para no poner límite). En una GPU con card arbiter, **Models on the card** y **Containers on the card** indican qué debe contener la tarjeta para ese bloqueo. |
| **GPU step** (paso de GPU) | Una petición HTTP: una dirección, un método, cabeceras (`Name: value`, una por línea, guardadas cifradas, de modo que ahí se puede escribir una clave bearer), un cuerpo, un tiempo de espera máximo (vacío: 60 segundos) y una pausa tras la respuesta. Un paso puede usarse en varios bloqueos, por ejemplo un paso *descargar el modelo de lenguaje* que tanto el bloqueo de imágenes como el de voz ejecutan primero. **Test** hace la petición al momento. |

![La ventana de un bloqueo](../../images/gpu-lock-dialog.png)

Elige el bloqueo en:

- los [ajustes de una IA](../inference-providers.md) (**GPU lock** en los ajustes generales), para el modelo de lenguaje;
- un backend del [Generador de imágenes](../extensions/image-generator.md#one-gpu-for-the-model-and-the-images);
- un backend del [Audiolibro](../extensions/audiobook-server.md#one-gpu-for-the-model-and-the-speech).

La casilla **GPU lock** solo aparece cuando existe al menos un bloqueo.

<a id="variables-in-the-steps"></a>

## Variables en los pasos

Un paso puede nombrar aquello para lo que es el trabajo, de modo que un solo paso sirva para varios modelos y no haga falta editar los bloqueos cuando pruebes otro. En la
dirección, las cabeceras y el cuerpo:

| Variable | Es |
|---|---|
| `{{model}}` | el modelo que usa el trabajo: el id de modelo de la IA (tal como figura en los ajustes de la IA, por ejemplo `openai/big-32b` a través de LiteLLM), el modelo de un backend de audiolibro (`higgs-audio-v3`, `chatterbox-turbo`), del reconocimiento de voz o del backend de imágenes; vacío en un trabajo sin modelo (la limpieza de clips) |
| `{{lock}}` | el nombre del bloqueo |
| `{{text_model}}` | solo en un trabajo de generación de texto: el id de modelo de su IA (el mismo que `{{model}}`); vacío en los trabajos de voz e imagen |
| `{{last_text_model}}` | en todos los trabajos: el modelo de la última generación de texto en este bloqueo, que se recuerda desde el momento en que ese trabajo empieza (así, un trabajo de texto ve el suyo propio); vacío antes de la primera generación de texto y tras reiniciar Marginalia |

Los filtros cambian el valor: `{{model | strip:openai/}}` quita el prefijo cuando el valor empieza por él (el nombre de ruta de LiteLLM, que el
servidor que hay detrás no conoce), `{{model | last}}` conserva lo que sigue al último `/`, `{{model | json}}` lo escapa para una cadena JSON y
`{{model | url}}` lo codifica para una dirección; se pueden encadenar (`{{model | last | json}}`). Los acquire steps y los steps before every job
reciben los valores del trabajo; los release steps reciben los del último trabajo del bloqueo que está cargado (el modelo que se va a descargar). **Test**
ejecuta un paso con las variables vacías.

<a id="how-the-turns-work"></a>

## Cómo funcionan los turnos

- Cada petición a un modelo, cada imagen y cada lote o muestra de audiolibro toma el bloqueo de su IA o backend **mientras dura**.
- Cuando la GPU ya está cargada con ese bloqueo, el trabajo empieza al momento y no se ejecuta ningún paso, salvo los **steps before every job** del bloqueo.
- Cuando está cargada con otro bloqueo, el trabajo espera a que terminen los trabajos de ese bloqueo. Entonces se ejecutan los **release steps** de ese bloqueo (todos,
  aunque alguno falle), luego los steps before every job y los **acquire steps** del nuevo bloqueo (en orden; el primer fallo los detiene y el trabajo falla con
  el mensaje del paso).
- Cuando falla un release step, el nuevo bloqueo no se carga en absoluto (la tarjeta puede seguir llena): el trabajo falla con el error y la GPU se queda
  con el bloqueo que tenía. El siguiente trabajo de otro bloqueo intenta liberarla de nuevo.
- Después de un trabajo, la GPU **sigue cargada** con su bloqueo. No se descarga nada con un temporizador: una ventana de imágenes que se deja abierta, plegada o cerrada
  no retiene ninguna GPU, y el modelo de imágenes sigue cargado hasta que el modelo de lenguaje (u otro bloqueo) necesite la tarjeta.
- Los trabajos esperan en el orden en que llegaron. En cuanto un trabajo está esperando otro bloqueo, los trabajos nuevos del bloqueo cargado esperan detrás de él, de modo que un modelo de lenguaje
  muy ocupado no puede dejar una imagen esperando para siempre.
- Una IA o un backend sin bloqueo, o con un bloqueo que se ha eliminado, no espera por nada.

Lo que contiene una GPU solo se sabe mientras la aplicación está en marcha: tras un reinicio no consta que haya nada cargado, y el primer trabajo ejecuta únicamente sus
acquire steps.

<a id="a-gpu-that-others-use-too"></a>

## Una GPU que también usan otros

Los bloqueos solo ordenan los trabajos de Marginalia. Lo que sabe sobre el contenido de la tarjeta procede de sus propios trabajos: tras un reinicio de Marginalia, o cuando otro
programa, un script o una persona carga un modelo en la tarjeta (una petición al enrutador que despierta el modelo de lenguaje, un flujo de trabajo puesto en cola en la propia página
de ComfyUI), lo que Marginalia cree que está cargado es erróneo, y un trabajo puede empezar con la tarjeta llena.

- **Also used outside Marginalia** en la GPU hace que Marginalia deje de fiarse de lo que sabe: los **acquire steps se ejecutan antes de cada trabajo**, no solo
  cuando la GPU cambia de bloqueo (los release steps siguen ejecutándose solo cuando hay un cambio). En ese caso, los acquire steps de cada bloqueo deben hacer sitio por sí mismos (descargar los
  demás modelos, detener el otro servidor) y poder repetirse sin problemas: arrancar un servidor que ya está en marcha, descargar un modelo que no está cargado y detener
  un contenedor ya detenido deben responder con éxito, o todos los trabajos fallarán. El coste es hacer esas peticiones en cada trabajo.
- Los **steps before every job** hacen lo mismo para un solo bloqueo sin afectar a los demás: solo los pasos que hay que comprobar cada vez (descargar los modelos del otro
  programa, asegurarse de que un servidor responde) se ejecutan antes de cada trabajo; el resto, solo cuando hay un cambio.
- El lugar seguro para esto es la propia máquina de la GPU, por la que pasan todos los usuarios: un proxy cuyo *arrancar ComfyUI* descarga antes el modelo de lenguaje,
  o un hook del enrutador que detiene ComfyUI antes de cargar el modelo de lenguaje. Así nadie puede llenar la tarjeta dos veces, sea cual sea el programa que lo pida.
<a id="sharing-the-card-with-other-programs"></a>

## Compartir la tarjeta con otros programas

Los pasos anteriores permiten que los trabajos de Marginalia se turnen, y *Also used outside Marginalia* hace que compruebe la tarjeta antes de cada trabajo. Eso no
basta cuando se ejecuta a la vez otro programa que también usa la tarjeta por turnos (un asistente con su propio modelo y servidor de voz en el
mismo router `llama-server`): cada programa comprueba la tarjeta solo cuando empieza su trabajo y nada la retiene mientras el trabajo se ejecuta, así que la descarga que hace un programa
puede expulsar el modelo del otro **en mitad de una respuesta**.

[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control) puede ser el **árbitro de la tarjeta**: el que decide quién
tiene la tarjeta. Un programa se conecta a él y mantiene una **concesión** (*lease*) mientras usa la tarjeta; los demás esperan en el orden en que la pidieron. gpu-control
se encarga él mismo de cambiar lo que hay en la tarjeta: descarga los modelos y detiene los contenedores que el siguiente titular no necesita, arranca y carga los que
ha pedido, y solo entonces le entrega la tarjeta. Como es el único que cambia la tarjeta, siempre sabe qué contiene.

Para usarlo:

1. En la GPU, pon en **Card arbiter** la dirección de la concesión de gpu-control (`wss://gpu-server:8000/gpu/lease`, o simplemente la raíz de gpu-control,
   `http://gpu-control:8000`) y su **token** (`GPU_CONTROL_TOKEN`). A gpu-control hay que acceder directamente, no a través de LiteLLM, que no
   transmite la conexión.
2. En cada bloqueo de la GPU, escribe lo que la tarjeta debe contener para él: **Models on the card** (los identificadores de modelo del router, separados por comas,
   se admiten variables: `{{model | strip:openai/}}` para el modelo que use la IA, sea cual sea) y **Containers on the card** (`chatterbox`, `comfyui-amd`,
   los nombres que conoce gpu-control). Un bloqueo que ejecuta un modelo de voz junto al modelo de lenguaje enumera ambos.
3. Quita los pasos que descargan o detienen cosas (*Descargar el modelo de lenguaje*, *Detener ComfyUI*, `/llama/unload` con `keep`): ahora lo hace
   gpu-control, y una descarga hecha por Marginalia expulsaría el modelo del programa que tiene la tarjeta. Los pasos que hacen otra cosa (un calentamiento,
   vaciar una caché) pueden quedarse; se ejecutan como antes.

Cómo se comporta:

- Marginalia conserva la concesión **entre sus trabajos** (el modelo sigue caliente, igual que con un bloqueo cargado sin árbitro). Cuando otro programa pide
  la tarjeta, los trabajos en curso terminan, no empieza ningún trabajo nuevo y Marginalia devuelve la tarjeta. Su siguiente trabajo espera en la cola y recupera la tarjeta
  cuando le llega el turno.
- Un trabajo de un bloqueo que necesita modelos distintos de los que se entregaron con la tarjeta (otra IA en el mismo bloqueo) vuelve a pedir la tarjeta.
- Cuando Marginalia se detiene o pierde la red, la conexión se cierra y la tarjeta queda libre al instante; cuando gpu-control se reinicia, Marginalia
  vuelve a conectarse con el siguiente trabajo.
- Un trabajo que espera la tarjeta se puede detener como de costumbre. Mientras espera, la pestaña muestra quién tiene la tarjeta (*Waiting for the card (joi holds
  it)*).
- **El coste:** cuando dos programas se turnan rápidamente, cada respuesta espera a que termine el trabajo en curso del otro y a que se haga el cambio (unos 20 segundos para volver a cargar
  un modelo de 12B). Un agente que llama a funciones devuelve la tarjeta entre una llamada y otra cuando alguien está esperando.
- Con un árbitro de la tarjeta no hace falta *Also used outside Marginalia*: la concesión indica qué contiene la tarjeta.

El otro programa también debe usar la concesión (Joi lo hace); uno que cargue modelos por su cuenta seguirá llenando la tarjeta a espaldas de quien la tiene.

<a id="the-tab"></a>

## La pestaña

La pestaña enumera las GPU con el bloqueo que cada una tiene cargado ahora (*Unknown* cuando todavía no se ha ejecutado nada o se ha descargado) y cuántos trabajos se están ejecutando
y esperando en ella; después, los bloqueos y los pasos, cada uno con botones para añadir, editar y eliminar. **Refresh** vuelve a leer lo que contienen las GPU.

![La pestaña de las GPU con una GPU, un bloqueo y los pasos](../../images/admin-gpus.png)

**Unload now** libera una GPU a mano, por ejemplo para usar la tarjeta en algo ajeno a Marginalia: espera a los trabajos en curso, ejecuta los
pasos de liberación del bloqueo cargado y deja la GPU como desconocida (también cuando un paso ha fallado; el mensaje dice cuál). El siguiente trabajo vuelve a cargar
su bloqueo.

Al eliminar una GPU se eliminan sus bloqueos; al eliminar un paso, se quita de los bloqueos que lo ejecutan. Las IA y los backends que indicaban un bloqueo eliminado se ejecutan
sin ninguno.

<a id="an-example-one-card-several-models"></a>

## Un ejemplo: una tarjeta, varios modelos

Con `llama-server` detrás de LiteLLM y un proxy del estilo de [`tools/gpu-control`](../extensions/audiobook-server.md#what-answers-those-addresses)
que arranca y detiene contenedores:

| Paso | Solicitud |
|---|---|
| Descargar el modelo de lenguaje | `POST http://litellm:4000/v1/chat/completions` con la cabecera `X-Llama-Unload: all` (consulta [Liberar la GPU para otro modelo](../prompt-cache.md#freeing-the-gpu-for-another-model)) |
| Arrancar ComfyUI / Detener ComfyUI | `POST http://litellm:4000/gpu/comfy/start` / `.../stop` |

Si solo la usa Marginalia, cada bloqueo libera la tarjeta de lo suyo y nada más:

| Bloqueo | Pasos de adquisición | Pasos de liberación | Trabajos a la vez |
|---|---|---|---|
| Modelo de lenguaje | (ninguno: el router lo carga con la siguiente solicitud) | Descargar el modelo de lenguaje | 1 |
| Imágenes de ComfyUI | Arrancar ComfyUI | Detener ComfyUI | 1 |
| Voz de ComfyUI | Arrancar ComfyUI | Detener ComfyUI | 1 |
| Reconocimiento de voz de ComfyUI | Arrancar ComfyUI | Detener ComfyUI | 1 |
| Limpieza de clips | Arrancar ComfyUI | Detener ComfyUI | 1 |

Una tanda de voz después de un chat ejecuta *Descargar el modelo de lenguaje* (la liberación del modelo de lenguaje) y *Arrancar ComfyUI*; el siguiente mensaje del chat ejecuta
primero *Detener ComfyUI*. Los bloqueos de ComfyUI están separados a propósito: pasar de uno a otro detiene y arranca ComfyUI, que es lo que libera la memoria que un modelo
retiene después de descargarse (Higgs en fp32 retiene unos 16 GB de la memoria del servidor), de modo que el modelo de imágenes, Higgs, el de reconocimiento y los de limpieza
nunca están dentro a la vez.

Con **Also used outside Marginalia**, en cambio, cada adquisición debe hacer sitio por sí misma: *Modelo de lenguaje* adquiere con *Detener ComfyUI*, y todos los bloqueos
de ComfyUI con *Descargar el modelo de lenguaje, Arrancar ComfyUI*.

Cuando otro programa usa **el mismo router `llama-server`** con un modelo propio (por ejemplo, un modelo pequeño junto a su modelo de voz), *Descargar el
modelo de lenguaje* expulsaría también su modelo, y su propia descarga expulsaría el de Marginalia. `tools/gpu-control` tiene una llamada que descarga todos los modelos del
router **excepto** los que se nombran: un paso `POST http://litellm:4000/gpu/llama/unload` con el cuerpo `{"keep": ["{{model | strip:openai/}}"]}` (su README explica el
*pass-through*). Conviértelo en un **paso previo a cada trabajo** de *Modelo de lenguaje*: cada IA de ese bloqueo conserva su propio modelo, elijas el que elijas; el otro programa hace lo mismo con su propio modelo antes de cada uno de sus trabajos.
Cuando el modelo que se conserva es el único cargado, la llamada no hace nada y responde al instante, así que ninguno de los dos programas necesita saber nada del otro.

Cuando **un solo bloqueo sirve al modelo de lenguaje y al modelo de voz** (ambos funcionan uno al lado del otro en la tarjeta), `{{model}}` en ese paso es el modelo
de voz durante un trabajo de voz, que no coincide con ningún modelo del router, y el modelo de lenguaje se descargaría justo después de cada respuesta. En su lugar, conserva
`{{last_text_model}}`, `{"keep": ["{{last_text_model | strip:openai/}}"]}`: cada trabajo del bloqueo conserva el modelo de la última generación
de texto, sea cual sea el tipo de trabajo. Antes de la primera generación de texto no se conserva nada, y la primera carga su modelo.

Para ComfyUI, el paso equivalente es `POST http://litellm:4000/gpu/comfy/ensure`: no hace nada cuando ComfyUI responde, arranca el contenedor cuando
está detenido y lo reinicia cuando está en marcha pero ComfyUI no responde (se ha caído por dentro o se ha colgado), y después espera hasta que esté listo. Como paso previo a cada trabajo
de los bloqueos de ComfyUI, garantiza que ComfyUI esté en funcionamiento, lo haya detenido quien lo haya detenido.

La IA del modelo de lenguaje elige *Modelo de lenguaje*; el backend de imágenes, *Imágenes de ComfyUI*; el backend de voz, *Voz de ComfyUI*; y el
[reconocimiento de voz](../extensions/audiobook.md#speech-recognition) y la [limpieza de clips](../extensions/audiobook.md#cleanup-of-clips) del
Audiobook, sus propios bloqueos.
