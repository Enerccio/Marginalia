---
label: Audiolibro
order: 27
---

# Audiolibro

Convierte un libro en un audiolibro, parte por parte, con un servidor de síntesis de voz: una voz para el narrador y una para cada personaje, guardadas
junto con las partes del libro y reproducidas en el lector. Puede dejarlo funcionar por su cuenta (el modelo etiqueta quién habla y cómo, y el servidor de voz
lee) para obtener un borrador, o trabajar las partes una por una en el **Estudio de audiolibros**, viendo exactamente lo que se envía al
servidor de voz y modificándolo a mano, y exportar el resultado como archivos mp3 con marcas de capítulo.

La extensión no genera la voz por sí misma: se comunica con un **Chatterbox-TTS-Server** que usted mismo pone en marcha (consulte
[Configurar el servidor de voz](audiobook-server.md)). El texto del libro nunca se modifica ni se envía a nadie más que a los servidores
que usted haya indicado; el audio se guarda en su propia instalación, como recursos vinculados a las partes.

<a id="what-you-need"></a>

## Qué necesita

- Un servidor de voz y, si comparte la tarjeta gráfica con su modelo de lenguaje, las solicitudes que le hacen sitio y lo detienen de nuevo
  ([Configurar el servidor de voz](audiobook-server.md)).
- Voces: un breve **clip de referencia** (de 12 a 30 segundos de una sola persona, sin música) para cada voz que quiera clonar, o uno de los archivos de voz
  que tiene el servidor. Un narrador necesita una voz de lectura tranquila y estable.
- Para un libro con varias voces, un modelo de lenguaje capaz de etiquetar el texto. Por defecto es el modelo del libro.
- **ffmpeg** es opcional. Sin él todo funciona con mp3. Con él en el servidor (viene en la imagen de Docker, y en un equipo de escritorio se encuentra en el `PATH` o en las carpetas habituales,
  como `/opt/homebrew/bin`; la variable `MARGINALIA_FFMPEG` lo indica cuando está en otro sitio), la exportación admite el formato **m4b**, y un administrador puede guardar el audio como wav.

<a id="the-settings"></a>

## Los ajustes

*Settings → Extension Settings → Audiobook Settings* es el panel de su cuenta; guarde la página de *Ajustes* después de cambiarlo.

![El panel con un backend y los actores](../../images/plugin-audiobook-settings.png)

### Backends

Un backend es un servidor de voz y el modelo con el que habla. Añada uno con **+**. **Duplicate** copia el seleccionado (dirección, claves, bloqueo de GPU,
voz, valores por defecto y las solicitudes previas y posteriores a un lote) con un nombre nuevo: la forma rápida de obtener un backend con otro modelo en la misma máquina,
por ejemplo Higgs junto a Chatterbox, donde después cambia el modelo, la dirección y las solicitudes de arranque y parada.

| Ajuste | Qué hace |
|---|---|
| Name | El nombre que se muestra en el cuadro de diálogo Convert. |
| Address | La dirección base del servidor de voz, o de lo que le reenvía las solicitudes, por ejemplo `http://localhost:8004`. |
| Clave de API | Se envía como token de portador (bearer) si el servidor (o su proxy) lo exige. Se guarda cifrada y no se vuelve a mostrar; escriba una nueva para sustituirla, o **Quitar la clave**. |
| Speech model | **Chatterbox Turbo** (inglés, con etiquetas de sonido como `[sigh]`, el más rápido y el predeterminado), **Chatterbox** (inglés, con una *exaggeration* de la interpretación), **Chatterbox Multilingual** (23 idiomas), **DramaBox in ComfyUI** (inglés, emociones intensas; véase [más abajo](#dramabox-acted-emotions)) o **Higgs Audio v3 in ComfyUI** (muchos idiomas, expresa el estado de ánimo de una línea y sonidos como llanto, jadeos o un gemido; véase [más abajo](#higgs-audio-v3-emotions-and-sounds)). El [bloqueo de GPU](../administration/gpus.md) del backend (o las solicitudes previas a un lote) debe dejar cargado este modelo. Un libro que necesite otro modelo usa otro backend. |
| GPU lock | El [bloqueo de GPU](../administration/gpus.md) de la GPU en la que se ejecuta el servidor, cuando la comparte con el modelo de lenguaje u otros servidores (también con el del [Image Generator](image-generator.md)): cada lote y cada muestra espera su turno en la GPU y el bloqueo carga primero el servidor de voz. Solo aparece si el administrador ha configurado bloqueos de GPU. |
| The server is on this machine or on my network | Permite direcciones de la red local. Déjelo desactivado para un servidor en la nube: así no se le puede hacer llamar a su propia máquina. |
| Timeout of a request | Cuánto se espera por un fragmento de voz. |
| Restart the server after (pieces) | Para un servidor de voz que pierde memoria y es terminado por el sistema durante un lote largo: tras esta cantidad de fragmentos se repiten, en mitad del lote, las solicitudes posteriores al lote y luego las previas (detener, iniciar, cargar), y el trabajo continúa con un servidor limpio. 0 (el valor por defecto) nunca lo hace. Un servidor que se cae se vuelve a iniciar de todos modos, sea cual sea este valor; consulte [Solución de problemas](audiobook-server.md#troubleshooting). |
| Key of the requests around a batch | La clave que las solicitudes previas y posteriores a un lote envían como `Authorization: Bearer`. Se guarda cifrada y no se vuelve a mostrar (**Quitar la clave** la borra), de modo que no hace falta escribirla en las cabeceras de cada solicitud, donde sería legible. Vacía: se usa la *Clave de API* de arriba, que es lo que conviene cuando un único proxy, como LiteLLM, atiende todo. Una solicitud que tenga su propia cabecera `Authorization` la conserva. |
| Narrator voice | El narrador de un libro que no tiene reparto. Un archivo de voz del servidor se escribe `predefined:Henry.wav`. |
| Precision | Solo Higgs: la precisión con la que calcula el modelo. **fp32** (el valor por defecto) es la opción segura: en una tarjeta AMD, **bf16** convertía fragmentos en galimatías, efectos de sonido y voces equivocadas. bf16 necesita aproximadamente la mitad de memoria gráfica (unos 8 GB en lugar de 16) y es más rápido donde funciona. |
| Send the text of the clip to Higgs | Solo Higgs, experimental: con el clip se envía también el [texto del clip](#voices-and-clips). Déjelo desactivado: en las pruebas cambiaba la voz. |
| Check the length of the pieces | Activado por defecto. Un fragmento mucho más largo que su texto (4 s más 0,6 s por palabra: el modelo siguió hablando, o emitió un sonido en lugar de las palabras) se vuelve a generar con la siguiente semilla, hasta **Reintentos** veces; se conserva la primera toma de longitud correcta, y si no la más corta. |
| Check the words with speech recognition | Desactivado por defecto, activado para DramaBox; necesita el [reconocimiento de voz](#speech-recognition). Después de cada lote se transcribe cada fragmento y se compara con su texto. Un fragmento que se desvíe en más de **Max. word errors (%)** de sus palabras se vuelve a generar con la siguiente semilla y se comprueba de nuevo, hasta **Reintentos** rondas; se conserva la toma con menos palabras erróneas. La conversión indica cuántos fragmentos se rehicieron y cuántos siguen difiriendo. |
| Defaults of a segment | Temperatura, peso de CFG, velocidad y tamaño de bloque con los que empieza un fragmento (el estudio puede cambiarlos para un solo fragmento). Higgs solo usa la temperatura, DramaBox ninguno. |
| Before a batch, After a batch | Solicitudes que se hacen alrededor de cada lote de partes (y de cada muestra), dentro del bloqueo de GPU. Liberar la tarjeta gráfica e iniciar el servidor de voz es tarea del bloqueo de GPU; consulte [Una GPU para el modelo y la voz](audiobook-server.md#one-gpu-for-the-model-and-the-speech). Vacío, no hace nada. |

**Probar la conexión** hace lo mismo que un lote: toma el bloqueo de GPU (de modo que un servidor de voz detenido se inicia), hace las solicitudes previas al lote, pregunta al servidor si está disponible y tiene un modelo cargado,
y hace las solicitudes posteriores al lote. Sin bloqueo ni solicitudes, solo pregunta.

Un libro con fragmentos en otro alfabeto (japonés en un libro en inglés) los envía al modelo multilingüe, si dispone de un backend
para él, con su idioma; si no tiene ninguno, se quedan en el modelo del libro (DramaBox solo habla inglés y los lee mal). Un libro con Higgs los conserva: Higgs los lee por sí mismo, con la misma voz.
<a id="higgs-audio-v3-emotions-and-sounds"></a>

### Higgs Audio v3: emociones y sonidos

Con un backend **Higgs Audio v3 in ComfyUI** se oyen las etiquetas del modelo de lenguaje. La dirección del backend es la de tu ComfyUI
(con los nodos de TTS Audio Suite, consulta [Configurar el servidor de voz](audiobook-server.md#higgs-audio-v3-in-comfyui)).

- Se interpreta la **entonación** de cada fragmento de diálogo: triste, enfadada, alegre, divertida, tensa, temerosa, sorprendida, tierna, sarcástica, suplicante, desesperada,
  asqueada, excitada, un susurro o un grito. Una entonación fuerte (intensidad de 0.8 o más) es más expresiva; una tenue (por debajo de 0.2) se lee de forma neutra.
  El narrador lee siempre de forma neutra.
- El modelo de lenguaje puede incluir más **sonidos** en el diálogo que con Chatterbox Turbo: risa, risita, risilla, suspiro, jadeo, tos, carraspeo,
  sorbo por la nariz, estornudo, gemido, llanto, sollozo, grito, resuello, quejido, tarareo y chistido.
- El programa también lee la **narración que rodea cada diálogo** (en inglés) y da al diálogo el sonido que esta nombra, cuando el modelo no ha puesto ninguno:
  *"You look funny," she giggled.* recibe una risita, *She burst out laughing. "Careful!"* una risa, *a soft moan escaped her lips. "Yes..."* un quejido,
  *panting* o *out of breath* un resuello, *cried quietly* o *burst into tears* un llanto. Descarta lo que solo parece un sonido: *"Stop!" she cried.*
  (una exclamación), *moaned about the weather*, *the wind moaned*, *the floorboards groaned*, *stifled a giggle*, *didn't laugh*, y un sonido que la narración
  atribuye a otro personaje con nombre. *"You look funny," he mocked her.* recibe una entonación sarcástica o divertida y ningún sonido. La narración en sí se lee tal como está escrita.
- **El narrador siempre lee de forma neutra**: sin sonidos y sin estado de ánimo, también en un diálogo que el modelo dejó al narrador.
- Higgs no necesita un clip por estado de ánimo: basta un clip de una voz. Copia la grabación del clip, así que importa más que sea limpio que con Chatterbox
  ([Un buen clip](#a-good-clip)).
- Cada fragmento lo genera ComfyUI y su memoria se vacía después (unos segundos por fragmento), lo que evita que algunas tarjetas gráficas se bloqueen.
- Higgs suele continuar tras la última palabra de un fragmento (una respiración, el comienzo de otro sonido) y el clip termina a mitad, lo que se oye como
  un breve «whoosh» antes de la pausa. Con **ffmpeg** la extensión recorta esa cola y aplica un fundido de salida a cada fragmento; sin él, los fragmentos quedan tal como los generó Higgs.
- El modelo Higgs Audio v3 tiene una **licencia de investigación y no comercial**: un audiolibro que vendas necesita una licencia de Boson AI.

<a id="dramabox-acted-emotions"></a>

### DramaBox: emociones interpretadas

**DramaBox in ComfyUI** interpreta una línea con más fuerza que los otros modelos: un grito, un sollozo en la voz, un susurro tembloroso. Habla **solo en inglés** y
su dirección es la de tu ComfyUI con los nodos de TTS Audio Suite, igual que con Higgs (consulta [Configurar el servidor de voz](audiobook-server.md#dramabox-in-comfyui)).

- A DramaBox se le indica con palabras cómo hablar. La extensión escribe una breve indicación antes de cada fragmento y pone el texto entre comillas:
  `A woman says angrily, "Get out."` Solo se pronuncia lo que está entre comillas. La indicación recoge al hablante, la entonación y la intensidad (por debajo de 0.2: simplemente
  *says*); la ves en el texto hablado del fragmento en el estudio y puedes escribir la tuya allí, que entonces se queda tal como la escribiste.
- *A man*, *A woman* o *A person* proviene del **Género** del [actor](#actors) que se oye, o de lo que dice el etiquetado sobre un hablante sin nombre. Defínelo
  en tus actores. El narrador siempre lee de forma uniforme.
- **No hay sonidos**: una etiqueta de sonido, como una risa, se omite.
- Necesita voces creadas a partir de un **clip**, del que usa los primeros 10 segundos, o una voz de la suite.
- A veces dice algo que no está en el texto, sobre todo antes de la primera palabra. Por eso **Comprobar las palabras con reconocimiento de voz** está activado en un backend de DramaBox
  y vuelve a generar ese fragmento; configura el [reconocimiento de voz](#speech-recognition), pues sin él no se comprueba nada.
- Sus clips empiezan y terminan con silencio, un siseo o respiraciones. Con **ffmpeg** la extensión los recorta; sin él se quedan.
- Un diálogo largo se genera en varios fragmentos más cortos con la misma indicación y se unen.
- **Licencia:** la LTX-2 Community License. Una empresa con unos ingresos anuales de 10 millones de dólares estadounidenses o más necesita una licencia de pago, lo que publiques debe
  indicar que ha sido generado por máquina, y no puedes imitar a una persona sin su consentimiento. Lee la licencia antes de publicar un audiolibro hecho con él.

<a id="dramabox-for-the-emotional-lines-only"></a>

#### DramaBox solo para las líneas emotivas

Un libro puede usar dos motores. Cuando tienes un backend de DramaBox y otro backend en uso, elige el de DramaBox en **Backend para el diálogo emocional** bajo
*Backend en uso*. DramaBox entonces dice una línea cuando se cumple todo lo siguiente; el backend en uso lee todo lo demás:

- la dice un personaje, no el narrador;
- tiene una entonación distinta de neutra o calmada, con una intensidad de 0.4 o más, por lo que la parte tiene que estar etiquetada;
- está en alfabeto latino y no contiene ningún sonido;
- la voz del hablante es un clip.

No lo uses para un libro en otro idioma que no sea inglés. Una conversión genera primero todos los fragmentos de un motor y después los del otro, de modo que la tarjeta gráfica cambia
de modelo una sola vez por lote, no en cada línea. Las partes que ya están anotadas conservan sus motores hasta que las anotes de nuevo.

<a id="speech-recognition"></a>

### Reconocimiento de voz

El **Reconocimiento de voz** transcribe lo que dice un fragmento de diálogo. Comprueba los fragmentos de un lote (cuando un backend tiene activado **Comprobar las palabras con reconocimiento de voz**) y reconoce el [texto de un clip de voz](#voices-and-clips). Elige dónde se ejecuta:

| Ajuste | Qué hace |
|---|---|
| Reconocimiento de voz | **ComfyUI (Granite ASR)**: el modelo de voz Granite de TTS Audio Suite en tu ComfyUI (la dirección es la de ComfyUI). **Compatible con OpenAI (whisper)**: cualquier servidor con `/v1/audio/transcriptions`, como un servidor whisper (faster-whisper, speaches) o la API de OpenAI. |
| Address, Api key | La dirección de ComfyUI, o la base de la API (con o sin `/v1`); la clave se guarda cifrada. Dirección vacía: sin reconocimiento de voz. |
| GPU lock | El [GPU lock](../administration/gpus.md) que usa el reconocimiento. Con una sola tarjeta y Higgs en fp32, dale un bloqueo propio cuyos pasos reinicien ComfyUI: ComfyUI mantiene el modelo de voz en la memoria del servidor, y cargar el reconocimiento junto a él agotaba la memoria del servidor. |
| Model of the recognition | Vacío: `granite-speech-4.1-2b` para ComfyUI, `whisper-1` para el compatible con OpenAI. |
| Timeout, The server is on this machine or on my network | Igual que en un backend. |

**Probar la conexión** comprueba que ComfyUI tiene los nodos, o que el servidor responde. Los fragmentos de un lote se comprueban después del lote, cuando se devuelve el servidor de voz, de modo que el reconocimiento y el modelo de voz nunca necesitan la tarjeta a la vez.
<a id="cleanup-of-clips"></a>

### Limpieza de clips

**Limpieza de clips** limpia un clip de referencia en un ComfyUI con el [TTS Audio Suite](audiobook-server.md#higgs-audio-v3-in-comfyui) (el mismo que sirve para Higgs). El resultado es una nueva **versión** del clip en [Voces y clips](#voices-and-clips); el clip original se conserva.

| Ajuste | Qué hace |
|---|---|
| Address, Api key | La dirección de ComfyUI; la clave se guarda cifrada. Si la dirección está vacía, no hay limpieza. |
| GPU lock | El [bloqueo de GPU](../administration/gpus.md) que toma la limpieza. Dale uno propio, distinto del de la voz o del reconocimiento de voz, cuyos pasos reinician ComfyUI, para que los modelos de limpieza nunca se carguen junto al modelo de voz. |
| Timeout, The server is on this machine or on my network | Igual que en un backend (el tiempo de espera es para una limpieza, 10 minutos por defecto: ComfyUI descarga un modelo la primera vez que se usa). |
| Cleanup | Las limpiezas (preajustes) entre las que elegir en Voces y clips, por nombre. Cada una es una lista de pasos que se ejecutan uno tras otro. **Limpiezas predeterminadas** recupera las que vienen de serie. |

Un paso puede ser:

- **Modelo de separación**: un modelo de la suite que divide el audio en dos, la parte *extraída* y la parte *restante*, y conserva una de ellas. Qué
  parte contiene la voz depende del modelo: un modelo de voces (`MelBandRoformer`) extrae la voz; un modelo de eliminación de ruido o de reverberación extrae el ruido o la
  sala, así que hay que conservar la parte restante. **Aggressiveness** (de 0 a 20) decide cuánto se elimina.
- **Voice fixer**: restaura una voz degradada (un teléfono, una grabación antigua). Cambia el sonido de la voz más que una separación.
- **ffmpeg (aquí)**: el filtro de **Limpiar con ffmpeg**, ejecutado por la aplicación entre los pasos en ComfyUI.
- **Normalizar el volumen (aquí)**: sube (o baja) el nivel del clip hasta el volumen que indiques (-18 LUFS, como el audiolibro, por defecto), con
  ffmpeg en la aplicación. Solo cambia el nivel; los picos se mantienen por debajo de la saturación. Ponlo en último lugar, después de los pasos que quitan algo (dejan
  la voz más baja). Una limpieza con solo este paso (y el filtro de ffmpeg) no usa ComfyUI ni su bloqueo de GPU.

Las limpiezas que vienen de serie: *Voice from music* (la voz de una película o una canción), *Remove noise*, *Remove echo* (la sala y el eco),
*Raise a quiet voice* (el paso de volumen solo), *Restore the voice* y *Film or game clip* (la voz separada de la música, luego la sala, luego el ruido: quitar primero el ruido hacía que la sala
de un clip de película se notara más). *Remove echo* necesita un arreglo en algunas configuraciones de ComfyUI, consulta [el servidor de voz](audiobook-server.md#higgs-audio-v3-in-comfyui). **Probar la conexión** comprueba que ComfyUI tiene los nodos y rellena la lista de modelos con los de tu
servidor. ComfyUI descarga los modelos la primera vez que una limpieza los usa.

<a id="shared-speech-servers"></a>

### Servidores de voz compartidos

En una instalación con varios usuarios, el administrador puede mantener servidores de voz para todos, de modo que una máquina con GPU se configure una sola vez y nadie necesite una dirección ni una clave. El administrador lo hace en el mismo panel (las últimas secciones, que solo ven los administradores): **Servidores de voz compartidos** abre una ventana con los mismos campos que un backend propio, además de quién puede usarlo: **todos los usuarios**, o los usuarios elegidos en la lista. Un interruptor, **Los usuarios pueden añadir servidores de voz propios**, decide si siguen permitidos los backends de abajo.

Lo que obtienes:

- **Backend en uso**, en la parte superior del panel, enumera los servidores compartidos que puedes usar (marcados con *(shared)*) y los tuyos. La ventana *Convertir en audio* y el estudio usan el que elijas; los comandos también lo usan.
- Solo ves el nombre de un servidor compartido, nunca su dirección, sus claves ni sus peticiones. Los lotes de todos los usuarios en una misma dirección de servidor esperan unos a otros, de modo que dos usuarios no pueden arrancar la misma GPU dos veces.
- Cuando el administrador te retira un servidor, se rechaza un trabajo que aún lo nombre; elige otro.
- Cuando el administrador desactiva tus servidores propios, el panel lo indica. Los que añadiste se conservan y vuelven a usarse si el interruptor se activa de nuevo.
- La *Voz del narrador* de un servidor compartido debería ser un archivo de voz del servidor (`predefined:Henry.wav`): un clip de referencia es un recurso de un solo usuario y los demás no pueden leerlo. Las voces de tus actores funcionan como siempre.

<a id="actors"></a>

### Actores

Un **actor** es una voz tuya: un clip de referencia (uno de tus [recursos](../resources.md) de audio, o uno nuevo subido aquí) o un
archivo de voz del servidor, con voces propias para un **estado de ánimo** (un susurro, un grito) o un **idioma** (un clip que habla
japonés). El idioma prevalece sobre el estado de ánimo, y si no hay una voz para ellos, lee la voz del actor. Tus actores se guardan en
tu cuenta; cualquier libro puede asignar un actor a su narrador y a sus personajes.

Un actor puede tener un **eslogan**, una breve nota tuya: el personaje que interpreta, un libro, *grave y antigua*, cualquier etiqueta que te ayude a
elegir el adecuado. Los selectores de actor (los ajustes, el reparto) lo muestran bajo el nombre, y *Voces y clips* lo muestra bajo el nombre en
la lista de actores. En el reparto, escribe en un cuadro de actor para encontrar a un actor por una parte de su nombre o de su eslogan.

**Género** indica si la voz es de hombre o de mujer. [DramaBox](#dramabox-acted-emotions) lo recibe con cada línea; los demás modelos no lo necesitan.

**Vista previa**, junto a una voz (en el actor, los ajustes y el reparto), hace que se digan unas frases con ella (una breve en el idioma de la voz, en el caso de un idioma) y las reproduce; cuando la GPU tiene cargado otro modelo, el bloqueo de GPU carga primero el servidor de voz. La flecha junto a él ofrece otras muestras: **con sonidos** (un suspiro, una risa, un jadeo) para los modelos que los pronuncian (Chatterbox Turbo, Higgs Audio v3), y, para Higgs y DramaBox, cada **estado de ánimo** del etiquetado (triste, susurrado, sarcástico...). Cuando la voz es un clip, el botón con el archivo de audio reproduce al instante el
**clip de referencia** tal como está guardado (sin servidor de voz, sin GPU). Los actores se enumeran por nombre.

Cada muestra ocupa la GPU solo para sí misma. La GPU se queda cargada con el servidor de voz después de una muestra, de modo que las siguientes llegan al instante, hasta que una petición del modelo de lenguaje (o de otro servidor) necesita la GPU.

![Un actor con una voz para un estado de ánimo](../../images/plugin-audiobook-actor.png)
<a id="voices-and-clips"></a>

### Voces y clips

**Voces y clips** (junto a los actores) es una única ventana para tus actores y los clips a partir de los cuales se clonan sus voces. Tiene tres pestañas, una al lado de otra al principio: **Actores**, **Clips** y **Clip**. Arrastra una pestaña para colocarla junto a otra, debajo o unida a ella; la ventana se abre de nuevo tal como la dejaste.

- **Actores**: cada uno con su voz, cuántas otras voces (estados de ánimo, idiomas) tiene y la peor calidad de sus clips; puedes añadir, editar o eliminar uno.
  La mira de un actor cuya voz es un clip selecciona ese clip en **Clips**, abriendo las carpetas que lo contienen.
- **Clips**: tus clips en **carpetas** (por ejemplo, una por personaje), con las **versiones** creadas a partir de un clip debajo de él, cada una con su duración, su **calidad** y dónde se usa (actores, con el estado de ánimo o el idioma, y los narradores de tus backends). **Añadir un clip** sube uno.
  Las carpetas empiezan cerradas; lo que abres permanece abierto mientras la ventana siga abierta, también después de modificar un clip.
  - Marca clips (las carpetas no tienen casilla) para trabajar con varios a la vez. **Combinar** crea un clip nuevo con los clips marcados uno tras otro, en el orden de la lista, sin pausa entre ellos: una referencia más larga a partir de tomas cortas de una voz. Recibe su nombre a partir de ellos, se guarda en su carpeta si comparten una y recibe sus textos cuando cada uno tiene el suyo; los clips marcados se conservan. Los clips wav del mismo formato se unen tal cual; los clips mp3 o los wav de formatos distintos necesitan ffmpeg. **Eliminar los marcados** elimina los clips marcados tras pedir confirmación; un clip que aún se usa permanece, y el mensaje lo nombra.
- **Clip**: el clip seleccionado.
  - **Nombre** y **Carpeta**: cambia el nombre del clip (el archivo conserva el suyo) y colócalo en una carpeta; para crear una nueva, escribe su nombre. Una versión permanece en la carpeta del clip a partir del cual se creó, e indica de qué se creó y cómo.
  - Su **forma de onda**: haz clic para situar el cursor de reproducción ahí y pulsa **Reproducir**, o arrastra sobre ella para seleccionar un intervalo (los campos **Desde** y **Hasta** lo siguen, con precisión de centésimas de segundo, y la selección sigue a los campos). La lupa amplía la selección para ajustar un borde con precisión; la otra vuelve a mostrar el clip completo. **Reproducir la selección** reproduce el intervalo; **Escuchar alrededor del corte** reproduce un segundo y medio a cada lado sin el intervalo: cómo suena el clip cuando se corta ese intervalo.
  - **Descargar** el clip (con el nombre del clip y de su versión), leer qué problemas tiene, **Reemplazar...** o **Eliminar** (solo cuando nada lo usa; sus versiones pasan al clip a partir del cual se crearon).
  - **Limpiar con ffmpeg** crea una versión con menos siseo y zumbido constantes. No elimina música, efectos ni otras voces.
  - **Limpiar con IA** crea una versión con la [limpieza](#cleanup-of-clips) elegida en ComfyUI. Se ejecuta en segundo plano: puedes seguir trabajando, y un mensaje avisa cuando la versión está lista.
  - **Recortar** crea una versión solo con el intervalo seleccionado del clip (**Conservar esta parte**) o sin él (**Cortar esta parte**), para un sonido que ninguna limpieza elimina: un animal, una tos, una puerta. Las uniones llevan un fundido para que no se oiga un chasquido. Un clip wav se recorta sin ffmpeg; un mp3 lo necesita.
  - **Usar esta versión** coloca una versión en todos los lugares donde se usa el clip a partir del cual se creó. Las partes se vuelven a generar con la nueva voz, y el clip antiguo permanece hasta que lo elimines.
  - **Probar la voz**: escribe un texto y pulsa **Hablar**: el backend en uso lo dice con este clip exactamente como lo escribiste (sin etiquetado, sin sonidos añadidos), con la **Semilla** que indiques (vacía: 42, la de las conversiones), y lo reproduce. El ⓘ enumera las etiquetas que lee el modelo del backend, en su propia sintaxis (`[cough]` para Chatterbox Turbo, `<|sfx:cough|>` o `<|emotion:sadness|>` para Higgs); un clic coloca una en el texto. Usa el bloqueo de GPU del backend y aparece en los trabajos como una conversión. La limpieza y el reconocimiento de un clip también son trabajos.
  - **Texto del clip**: las palabras que se pronuncian en el clip. Escríbelas, o pulsa **Reconocer** para que el [reconocimiento de voz](#speech-recognition) las transcriba, corrígelas y pulsa **Guardar**. El diálogo del actor muestra el mismo campo para el clip de la voz del actor. Una versión y un reemplazo heredan el texto. Higgs lo recibe solo cuando el backend lo envía (desactivado por defecto).
- **Reemplazar...** coloca otro clip, uno tuyo o uno que subas, en todos los lugares donde se usa el clip.

Los selectores de una voz (el actor, el narrador de un backend) muestran un clip como *carpeta / clip › versión*.

<a id="a-good-clip"></a>

#### Un buen clip

Un modelo de voz copia la **grabación**, no solo la voz: la sala, un siseo, la música bajo una escena de película reaparecen en cada línea, a menudo como un suave «zumbido» bajo las palabras que ningún filtro aplicado al resultado elimina. Por eso:

- Usa una grabación limpia de una sola persona hablando, con pausas reales (una muestra de un actor de doblaje, una lectura hecha en casa en una habitación silenciosa), de 12 a 30 segundos. Un clip recortado de una película o una serie es el peor caso.
- Las marcas de calidad se miden a partir del clip: **Limpio** (las pausas están al menos 45 dB por debajo de la voz), **Aceptable** (35 a 45 dB, o más de 30 s, que Chatterbox recorta), **Deficiente** (sonido de fondo, menos de 35 dB; distorsionado; de menos de 8 s). Si un clip no es limpio, se te avisa al añadirlo.
- Un modelo de separación conserva lo que suena a voz: el ulular de un búho o el canto de un pájaro permanecen (en la prueba con varios modelos). Corta ese sonido con **Recortar**.
- Limpia un clip con IA ([Limpieza de clips](#cleanup-of-clips)): en la prueba, la limpieza *Film or game clip* llevó un clip con siseo, zumbido y eco de *Deficiente* a *Limpio* (las pausas pasaron de 38 a 89 dB por debajo de la voz). Escucha la versión antes de usarla: un modelo de separación también puede eliminar una respiración o el final de una palabra suave. La limpieza con ffmpeg solo reduce un ruido constante: en un clip de película ganó unos 3 dB y el clip siguió siendo *Deficiente*.
- Sin ComfyUI, limpia un clip a mano: con la reducción de ruido de [Audacity](https://www.audacityteam.org/), usando un perfil de ruido tomado de una pausa del clip, o con un eliminador de voz como [Ultimate Vocal Remover](https://github.com/Anjok07/ultimatevocalremovergui) para un clip con música.

<a id="converting-new-parts-by-itself"></a>

### Convertir las partes nuevas automáticamente

*Convertir las partes nuevas en audio automáticamente* es el valor predeterminado para todos tus libros; consulta [Conversión automática](#automatic-conversion).
<a id="the-cast-and-the-pronunciation-of-a-book"></a>

## El reparto y la pronunciación de un libro

Ambos se guardan con el libro (viajan en su copia de seguridad) y se editan desde el cuadro de diálogo **Convertir en audio**.

**Reparto** indica quién lee: un actor para el **narrador**, uno para **otros hablantes** (cualquiera a quien el modelo nombre y que el reparto no tenga; vacío: lee el narrador) y uno para cada **personaje**. Un personaje tiene un nombre y otros nombres con los que el texto puede referirse a él (*Tom* para *Tomáš Novák*), separados por comas; una intervención se asigna al personaje cuando coincide su nombre, alguno de los otros nombres o una palabra del nombre que ningún otro personaje comparta, sin distinguir mayúsculas de minúsculas ni acentos. **Añadir los personajes del libro** rellena la lista a partir del punto de vista y de los personajes presentes en las partes.

![El reparto de un libro](../../images/plugin-audiobook-cast.png)

A los **Hablantes sin nombre** (el guardia, el posadero, la chica de la ventana) se les puede dar a cada uno una voz propia a partir de una o dos grabaciones. Asigna al reparto unos actores base: **Otros hombres**, **Otras mujeres** y, si quieres, **Niños** (vacío: la voz de las mujeres, más aguda). Entonces el etiquetado también indica el género y la edad de cada hablante que el reparto no nombra, y cada uno de ellos habla con una *variación* del clip base de su tipo: algo más aguda o más grave, con otros formantes, más rápida o más lenta, más oscura o más brillante. Un chico adolescente recibe la voz de los hombres, una chica adolescente y un niño la de las mujeres, y un hablante anciano una más grave y más lenta. La variación se obtiene a partir del nombre del hablante y del libro, de modo que el mismo hablante suena igual en todos los capítulos y en cada ejecución. Si dejas las tres vacías, todos los hablantes sin nombre los lee **Otros hablantes**, como antes.

Los hablantes encontrados hasta ahora aparecen listados bajo las bases, con el género y la edad que recibieron la primera vez (una parte posterior no los cambia). Puedes corregir el género o la edad, escuchar al hablante, darle **otra variación** (el dado) o quitarlo de la lista. Un hablante modificado se vuelve a generar la próxima vez que se conviertan las partes.

Una variación necesita **ffmpeg** con el filtro *rubberband* en el servidor (los paquetes de Debian y Ubuntu, que la imagen de Docker instala, normalmente se compilan con él; `ffmpeg -filters | grep rubberband` muestra si el tuyo lo incluye). Cada variación se crea una sola vez, cuando se necesita por primera vez, y se guarda como una copia oculta de su clip, por lo que viaja con tus copias de seguridad. Sin ffmpeg, el reparto lo indica: los hablantes sin nombre comparten la voz base de su tipo, y las variaciones ya creadas se siguen usando. Una variación solo modifica un clip tuyo; un actor cuya voz es una voz del servidor de voz se usa tal cual.

**Pronunciación** es cómo se escribe el texto *para la voz*; el libro en sí nunca se modifica. El **diccionario** sustituye palabras completas (importan las mayúsculas y minúsculas) por lo que se dice en su lugar: una transcripción fonética para un nombre o una palabra inventada, o una lectura en kana para el japonés. Para un libro en inglés, las reglas también leen en voz alta otras cosas: números, ordinales, años, horas, cantidades de dinero y abreviaturas como palabras, un encabezado que es solo un número como *Chapter four. The Arch* (la palabra antes del número es tuya), las marcas de markdown como `*` se eliminan, y un cambio de escena (`***`, `---`) no se lee, sino que se convierte en una pausa más larga. Desactiva las reglas para un libro en otro idioma; el diccionario se sigue aplicando. **Probar un texto** muestra cómo se leerá un fragmento de texto. Un fragmento cuyo texto hablado cambia se vuelve a generar; los demás se conservan.

![La pronunciación de un libro](../../images/plugin-audiobook-pronunciation.png)
<a id="converting-a-book"></a>

## Convertir un libro

*Menú Herramientas del editor de la historia (el botón del engranaje) → **Convertir en audio***.

![El diálogo antes de empezar](../../images/plugin-audiobook-convert.png)

1. Elige el **backend** y pulsa **Cargar**: se muestran las partes con texto de la rama activa (la primera es la 1) con lo que tiene cada una:
   *No generada*, *Etiquetada* (se guardan las etiquetas del modelo, aún sin audio), *Generada* (con un botón de reproducir y otro de descarga) o
   *Generada (el texto cambió)* (el audio se hizo a partir de un texto anterior y se vuelve a hacer); se añade *(definitiva)* a una parte que el estudio marca como definitiva.
2. Deja desactivada la opción **Label the parts with a language model** para obtener la versión sencilla: el narrador lee todos los párrafos. Actívala para que
   el modelo decida quién pronuncia cada intervención hablada, cómo (con calma, susurrando, a gritos...) y dónde encaja una etiqueta de sonido, y el reparto aporta las
   voces. Se elige el modelo del libro; escoge otro si lo prefieres. Primero se etiquetan las partes y después se leen en voz alta. Una parte que ya tiene etiquetas para su texto se lee
   con ellas también cuando la casilla está desactivada (no se consulta al modelo), de modo que volver a ejecutar un libro etiquetado sin la casilla no convierte sus diálogos en simple narración; **Quitar etiquetas** es la forma de pedir narración simple o etiquetas nuevas.
3. Marca las partes (la casilla del encabezado las marca todas) y **planifica** qué hacer con ellas; la columna **Plan** lo muestra y todavía no se hace nada:
   **Generar** (crea lo que falta; una parte que está al día no se vuelve a crear), **Regenerar** (elimina el audio, quita las etiquetas y genera),
   **Eliminar audio** (los fragmentos y el audio unido de la parte; las etiquetas se conservan), **Quitar etiquetas** (se vuelve a consultar al modelo la próxima vez que se cree la parte),
   **Borrar el plan**. Los pasos se suman en una parte (Eliminar audio y Quitar etiquetas sin Generar solo limpian); una parte marcada como definitiva queda fuera de todo plan.
4. **Iniciar** lleva a cabo el plan. Si va a quitar audio o etiquetas, pregunta antes. Lo que hay que generar pasa a tu cola, que sigue funcionando cuando cierras la ventana
   y cuando sales de la página; una parte que espera o se está procesando en la cola queda fuera de un plan. El estado, los fragmentos creados hasta el momento y el mensaje del trabajo se muestran en la fila de la parte.
   Mientras el modelo etiqueta una parte, su fila dice *Labelling pieces 17-32 of 120* (al modelo se le consultan unos 16 fragmentos cada vez); **haz clic en el estado** de una parte que se etiquetó para leer, en cada solicitud, el
   razonamiento del modelo y su respuesta, a medida que llegan. Cuando termina el etiquetado de la parte (también si falla o se detiene), todo ello se conserva con la parte, cada ejecución después de las anteriores;
   vuelve a leerlo, o elimínalo, con **Razonamiento** en el estudio. Las etiquetas nuevas y el audio nuevo no lo tocan, y forma parte de las copias de seguridad y las exportaciones del libro junto con el audio.

![La cola: fragmentos creados hasta el momento y una descarga cuando una parte está terminada](../../images/plugin-audiobook-queue.png)

Cómo se crea una parte, para que sepas qué esperar:

- El texto lo **divide el programa**, nunca el modelo, en fragmentos de narración y fragmentos de diálogo directo (entre comillas dobles rectas o
  tipográficas, o entre corchetes angulares japoneses; un encabezado es narración). El modelo solo *etiqueta* los fragmentos numerados. Un texto
  con etiquetas de sonido solo se usa cuando es el fragmento con las etiquetas añadidas y nada más modificado, de modo que el modelo nunca puede cambiar tu libro.
- **Quién pronuncia un fragmento lo decide el modelo en el caso del diálogo; la narración es del narrador.** Una carta, una nota, un mensaje o los pensamientos de un personaje no llevan comillas, así que el
  programa los considera narración. Un fragmento así lo lee el personaje (la voz del reparto) solo cuando **empieza en cursiva** (`*...*` o `_..._`) y el modelo nombra al
  personaje, a partir del contexto (una firma, «la letra era inconfundible»). La narración en tercera persona, también cuando se cuenta desde el punto de vista de un personaje («Ella observó cómo
  Percy cruzaba la habitación»), es siempre del narrador: el programa ignora el personaje que el modelo asigna a un fragmento sin cursiva. Las cursivas de énfasis, de sonidos o de palabras extranjeras son
  también narración. Las palabras son siempre tuyas.
- **La instrucción para el modelo es una plantilla que puedes cambiar.** *Settings → Extension Settings → Audiobook Settings → Labelling prompt* es tu valor predeterminado; un libro (pestaña *Prompts* →
  *Extension Settings* → *Audiobook*) o una carpeta pueden tener el suyo propio. Vacío significa el de la carpeta superior, luego el tuyo y después el integrado. Se escribe igual que los demás
  [prompts](../books/prompts.md): las variables son `{{characters}}`, `{{deliveries}}`, `{{tags}}` y `{{wordsPerTag}}`, y el globo de pistas tiene **Insertar la plantilla predeterminada**. Una
  instrucción modificada hace que las etiquetas de las partes se vuelvan a consultar la próxima vez que se creen.
- **El volumen de las partes se nivela** cuando está instalado el programa ffmpeg (el mismo que crea el `.m4b`): el audio unido de cada parte se lleva a un mismo volumen
  (EBU R128, lineal, de modo que se conserva la dinámica; **-18 LUFS** salvo que lo cambies en *Settings → Extension Settings → Audiobook Settings*, donde también puedes desactivarlo). Los fragmentos
  se conservan tal como los entregó el servidor; solo se nivela la parte unida, de modo que un audiolibro no cambia de volumen de una parte a otra. **Las partes creadas antes** no se tocan hasta que
  las conviertas de nuevo: eso las une otra vez a partir de los fragmentos guardados y las nivela, y no le pide nada al servidor de voz (tampoco se descarga el modelo de lenguaje). Desactivar la
  nivelación deja como están las partes que ya se habían nivelado. Si ffmpeg falla en una parte, esta conserva su audio como estaba y el resultado lo indica.
- Todas las partes de un mismo clic se crean en **un solo lote por modelo de voz**: las solicitudes previas al lote se ejecutan una vez, luego se leen en voz alta todos los fragmentos
  y después se ejecutan una vez las solicitudes posteriores al lote. Así se evita que la tarjeta gráfica tenga que cambiar de modelo para cada parte.
- Cada fragmento se **conserva según su contenido** (texto, voz, modelo, idioma, ajustes, semilla). Una parte que ya está al día no cuesta
  nada, un párrafo modificado es el único fragmento que se vuelve a crear, y una parte que falló conserva los fragmentos ya creados cuando pulsas
  **Reintentar**.
- Los fragmentos se unen con pausas que dependen de dónde se encuentren (después de un encabezado, entre párrafos, antes de *dijo él*) en un solo mp3 por
  parte, que se conserva con la parte.
- Mientras se ejecuta una generación tuya, la voz espera, de modo que el modelo de lenguaje no se descarga mientras lo usas.
- Una parte que marcaste como **definitiva** en el estudio no se toca, y el diálogo indica cuántas hay.
- **El audiolibro completo** une todas las partes que tienen el audio al día en un solo mp3, con una marca de capítulo para cada parte, y muestra un enlace de descarga debajo de la lista (se nombran las partes que quedaron fuera). El mismo archivo es el formato de exportación *one mp3 with chapter marks*.
- **Detener todo** cancela las partes que esperan y detiene de inmediato la que se está procesando: la solicitud al modelo de lenguaje (el etiquetado) o al servidor de voz (el fragmento que se está leyendo) se descarta, sin esperar a que termine. Un lote detenido antes de empezar no envía las solicitudes previas, así que el modelo de lenguaje sigue cargado. Una parte cuyos fragmentos se habían creado todos antes de la detención aún recibe su audio (solo se une); las demás conservan los fragmentos que tienen, y la siguiente ejecución crea solo los que faltan. **Descargar** entrega el mp3 de una parte terminada.
<a id="the-audiobook-studio"></a>

## El Estudio de audiolibros

*Menú Tools → **Estudio de audiolibros*** (la voz de la pieza seleccionada, con una vista previa, está junto a su interlocutor) es donde se crea el audiolibro definitivo, una parte cada vez: ves el guion, lo modificas, escuchas una
pieza y creas la parte.

![El estudio con una intervención seleccionada](../../images/plugin-audiobook-studio.png)

- Mientras la parte se anota o se crea, una barra indica que hay algo en marcha y los botones que iniciarían más trabajo esperan.
- **Anotar** crea el guion de la parte (con el modelo de lenguaje si así lo pides, y si no con el narrador) y muestra las piezas en una
  tabla: interlocutor, entonación, intensidad, el texto hablado y una marca para las piezas que has modificado. Mientras se ejecuta aparece junto a él un botón **Detener** que cancela la solicitud al modelo de lenguaje.
- **Razonamiento** muestra lo que el modelo de lenguaje dijo cada vez que etiquetó la parte (la fecha de la ejecución y las piezas de cada solicitud, su razonamiento y su respuesta), para que veas por qué una línea fue a un interlocutor o recibió una entonación. **Eliminar el razonamiento** lo borra; las etiquetas y el audio se conservan.
- Selecciona una pieza para editar su **interlocutor**, el **texto hablado**, la **entonación**, la **intensidad** (la exageración de la voz, en los modelos
  que la tienen; en Higgs la entonación y la intensidad son las marcas como `<|emotion:sadness|>` al principio del texto hablado, y en DramaBox la indicación previa al discurso entre comillas, que las siguen cuando las cambias), el **idioma**, la **semilla** y la **pausa posterior**. **Aplicar** conserva el cambio y **bloquea** la pieza: una nueva anotación deja intacta una pieza bloqueada.
  **Desbloquear** la devuelve a la anotación. *La solicitud que recibe el servidor de voz* muestra la solicitud exacta.
- **Escuchar** crea el audio de una pieza (solo de esa pieza; el servidor de voz se inicia para ella); **Otra toma** la crea de nuevo con una nueva
  semilla, y las **tomas** se conservan para que puedas elegir la que más te guste (*Usar esta toma y escucharla*). A menudo una buena voz es cuestión de
  semilla.
- **Crear la parte a partir de este guion** une las piezas tal como están, sin una nueva anotación.
- El **estado** de la parte es *borrador*, *revisada* o *definitiva*. Una parte definitiva no se vuelve a anotar ni a convertir, y la exportación puede
  limitarse a las partes definitivas.

<a id="exporting"></a>

## Exportación

El audiolibro es un formato de *Exportar la historia* del libro: **Audiolibro (un mp3 por capítulo, en un zip)**, **Audiolibro (un mp3 con marcas de capítulo)** y, cuando ffmpeg está instalado, **Audiolibro (un m4b con capítulos)**. Se componen con el audio de las partes que
están al día: una parte que no tiene audio, o cuyo audio es más antiguo que su texto o que su guion en el estudio, se deja fuera y la ventana
indica cuáles. Los archivos mp3 llevan etiquetas ID3 (el título del libro, el capítulo, la pista), y el archivo único tiene
marcas de capítulo que reproductores como VLC y la mayoría de las aplicaciones de audiolibros muestran; el zip incluye una lista de reproducción. La casilla **Audiolibro: solo las partes marcadas como definitivas**
limita la exportación a las partes que has terminado en el estudio.

El **m4b** es el formato que quieren Apple Books y la mayoría de las aplicaciones de audiolibros para el teléfono: audio AAC (64 kbit/s, suficiente para la voz hablada) en un contenedor MP4 con los capítulos, el título, el autor y el género. Lo crea ffmpeg, así que el formato
solo se ofrece en un servidor que tenga ffmpeg. El audio almacenado como mp3 se codifica una segunda vez para ello; el audio almacenado como wav se codifica una sola vez.

<a id="how-the-audio-is-stored"></a>

### Cómo se almacena el audio

Un administrador lo elige para toda la instalación en *Settings → Extension Settings → Audiobook Settings* (la última sección, que solo ven los administradores):

- **mp3** (predeterminado): pequeño, se une sin decodificador y no necesita ffmpeg. El m4b es un segundo paso con pérdida.
- **wav**: sin pérdida, unas diez veces más grande (una hora de voz ocupa unos 170 MB) y necesita ffmpeg. Las piezas se piden al servidor de voz como wav y se unen como wav; el navegador lo reproduce tal cual;
  las exportaciones mp3 y zip las codifica ffmpeg (96 kbit/s) y el m4b se codifica una sola vez.

La elección se aplica a lo que se cree a partir de ese momento. Las partes creadas antes conservan su audio y se entienden tal como son; una parte de ambos tipos (una pieza bloqueada del estudio de antes) se une como wav, y una exportación de
partes de ambos tipos funciona, pero necesita ffmpeg.

Una exportación de todo el libro se crea a partir de los archivos almacenados de las partes en archivos temporales del servidor y se descarga desde allí, de modo que su
duración no está limitada por la memoria de la aplicación, pero la carpeta temporal necesita espacio para aproximadamente el doble del audio del libro (con wav,
unos 350 MB por hora) mientras se crea.

![El cuadro de diálogo de exportación con los formatos de audiolibro](../../images/plugin-audiobook-export.png)

<a id="automatic-conversion"></a>

## Conversión automática

Un libro puede crear por sí mismo el audio de una parte nueva, en cuanto la parte es definitiva: después de la anotación automática, la reescritura y las
traducciones si el libro las tiene, como último paso de [lo que sigue a la parte](../books/story-editor.md#what-follows-a-generated-part)
(en el panel de ejecuciones hasta que el audio esté creado; su botón **Stop** saca la parte de la cola). Está **desactivada** de forma predeterminada. Elígela en la pestaña *Prompts* del libro, en los ajustes de extensiones,
para una carpeta de libros, o para todos tus libros en los ajustes del audiolibro; prevalece la más cercana:

- **No**,
- **Sí: el narrador lee la parte**,
- **Yes: labelled by the model of the book, the cast gives the voices**; un libro sin modelo obtiene la narración simple, y se te avisa.

![El ajuste en un libro](../../images/plugin-audiobook-auto.png)

La parte entra en tu cola, con el reparto y la pronunciación del libro. Un aviso te dice que está en cola y otro que su
audio está listo o ha fallado; solo se muestran en la página que inició la generación, y el trabajo está en cualquier caso en la ventana *Convertir en audio*.

<a id="listening"></a>

## Escucha

Un libro publicado (o el lector) que tiene partes con audio dispone de una barra de reproducción: reproducir, pausa, detener, la velocidad, y la parte que se oye marcada en el texto. Empieza desde la selección o
desde la primera parte a la vista, reproduce las partes en orden y obtiene la siguiente mientras suena la actual, y los controles multimedia del dispositivo reconocen el libro. El audio creado a partir de un texto anterior de una parte
no se ofrece. El audio se sirve al propietario del libro y, mientras el libro está publicado, a todos los que pueden abrirlo; un libro que se retira de la publicación deja de servirse de inmediato (en la siguiente parte que cargue el reproductor).

![El reproductor en el lector](../../images/plugin-audiobook-player.png)

<a id="a-part-without-audio"></a>

### Una parte sin audio

El reproductor se detiene en una parte que no tiene audio, para que no se salte una parte de la historia, y lo avisa. Cuando la extensión [Read Aloud](tts-reader.md) está instalada, la barra muestra además un botón con un altavoz, **Read this part (and the next ones without audio) with the voice of the browser**. No se lee nada con una voz automática a menos que lo pulses. Entonces lee esa parte y las siguientes que no tienen audio con la voz de tu dispositivo, y cuando llega a una parte que sí tiene audio, el reproductor retoma el control. Las partes posteriores sin audio de la misma escucha se leen del mismo modo sin volver a preguntar; **Detener** la silencia, y al iniciar de nuevo el reproductor se vuelve a preguntar. La voz, la velocidad y el tono son los de Read Aloud.
<a id="commands"></a>

## Comandos

Lo mismo como [comandos](../commands/index.md) (la línea de comandos del editor de la historia, la macro `command` de una plantilla, un agente). Las partes se numeran como las numera el diálogo Convert, o se nombran por su identificador.

| Comando | Qué hace |
|---|---|
| `/audiobook-status [from [to]]` | El servidor de voz en uso, la forma en que el libro convierte por sí solo, cuántas partes tienen audio (ninguna, listo, más antiguo que el texto, más antiguo que el guion), el estado de cada parte listada en el estudio y la cola. Solo es lento cuando el libro es largo. |
| `/audiobook-convert [from [to [labelling [what [wait]]]]]` | Pone las partes en la cola (todo el libro sin argumentos, una sola parte cuando solo se indica `from`). `labelling` `true` usa el modelo del libro; `what` es `audio` o `script` (solo el guion para el estudio, no se pronuncia nada). Con `wait` `true` el comando permanece activo hasta que terminan los trabajos, muestra cuánto han avanzado e informa de cómo terminó cada uno; si lo detienes, cancela los trabajos que no han empezado. |
| `/audiobook-stop` | Cancela las partes en espera; la que se está ejecutando se detiene tras su fragmento. |
| `/audiobook-set-part-status part status` | `draft`, `reviewed` o `final` en el estudio; la parte necesita un guion. |
| `/audiobook-cast` | El narrador, el sustituto y los personajes del reparto con sus actores, los actores base de los hablantes sin nombre y los hablantes sin nombre encontrados hasta ahora (género, edad, variación). |

![El resultado de un comando](../../images/plugin-audiobook-command.png)

El audio se genera para **tu** libro, no para la copia de trabajo oculta de un [agente](../agents.md): un agente puede leer el reparto, pero recibe una negativa de los demás comandos, que le indica que debes ejecutarlos tú. Ejecútalos desde la línea de comandos, o encarga a un agente que prepare el libro (anotar, revisar) y conviértelo tú mismo.

<a id="notifications"></a>

## Notificaciones

Cuando termina un lote de conversiones, el navegador puede avisarte ([notificaciones](../account.md#notifications), de modo que puedas dejar la pestaña mientras trabaja el servidor de voz). En la lista de notificaciones de la página *Ajustes* hay dos líneas: **Convertir en audio** (los lotes que inicias en el diálogo o con el comando) y **Convert to audio (automatic)** (una parte nueva que se convirtió en audio por sí sola). Un lote que detuviste no notifica; un lote con una parte fallida avisa de que falló.

![La lista de notificaciones](../../images/plugin-audiobook-notifications.png)

<a id="what-it-does-not-do-yet"></a>

## Lo que no hace (todavía)

- Solo mp3 y wav (sin opus); el volumen de los fragmentos es el que dan las voces.
- Sin efectos de sonido ni ambiente.
- Tres motores de voz: Chatterbox, y Higgs Audio v3 y DramaBox en ComfyUI.
- La audición de una voz fuera de un segmento.
- El reparto no forma parte de la copia de seguridad de un libro en lo que respecta a tus *actors*: un libro restaurado conserva su reparto, pero nombra actores que deben existir en tu cuenta.
