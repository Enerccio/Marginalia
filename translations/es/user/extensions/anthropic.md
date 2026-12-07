---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Añade los modelos Claude de Anthropic como [proveedor de inferencia](../inference-providers.md), a través de la propia API de Anthropic en lugar de una compatible con OpenAI.

También se puede acceder a Claude mediante agregadores como OpenRouter con el proveedor normal *OpenAI Compatible*. Esta extensión se comunica directamente con la API de Claude (el SDK de Anthropic), lo que ofrece cosas que un punto de acceso compatible no da: los **resúmenes del pensamiento del modelo** mostrados como razonamiento, el esfuerzo de los modelos Claude 4.6 y posteriores, y los recuentos exactos de tokens que Anthropic informa y calcula.

!!!warning El texto de tu historia se envía a Anthropic
Cada solicitud de una IA que use este proveedor (el prompt con la historia, las entradas del lorebook y los resúmenes, las respuestas del modelo, los archivos e imágenes que envía un agente o un comando) se envía a los servidores de Anthropic (`api.anthropic.com`, o el proxy que hayas configurado). Las condiciones y la política de privacidad de Anthropic para la API determinan qué ocurre allí con esos datos (conservación, medidas de seguridad que pueden rechazar una solicitud). Los demás proveedores envían al servidor que hayas elegido, que puede ser el tuyo.
No uses este proveedor para textos que no puedas enviar a Anthropic. En un servidor compartido con otros usuarios, un administrador que comparta una IA de este proveedor envía a Anthropic el texto de las historias de todos los que la usen.
!!!

<a id="installing"></a>

## Instalación

Carga la extensión en *Admin → Extensions*, como se describe en [Gestionar extensiones](../administration/extensions.md).
El archivo JAR es grande (unos 36 MB): contiene el SDK de Anthropic y las bibliotecas que solo necesita el SDK. Nada más en Marginalia las utiliza.

Una vez cargada, la lista **Type** del cuadro de diálogo del proveedor de inferencia tiene una nueva entrada, **Extension**, y la lista **Provider** en la parte superior de la pestaña *Per Type Settings* ofrece **Anthropic Claude** (se elige automáticamente mientras sea la única opción).
Si no hay cargada ninguna extensión que proporcione IA, **Extension** no se ofrece.

<a id="adding-a-claude-provider"></a>

## Añadir un proveedor Claude

1. Obtén una clave de API en la [Claude Console](https://platform.claude.com).
2. En la pestaña **Inference Providers**, haz clic en **Add Inference Provider**, introduce un **Name**, elige el tipo **Extension** y el proveedor **Anthropic Claude**.
3. Rellena los *General Settings* (tamaño del contexto, tamaño de la respuesta, [razonamiento](#reasoning)) y los ajustes del proveedor en la pestaña *Per Type Settings*, y después haz clic en **Test Connection**.

| Campo | |
|---|---|
| **Api Key** | La clave de la Claude Console. Se guarda cifrada y no se vuelve a mostrar; al editar el proveedor, haz clic en **Reset** para introducir otra. |
| **Model** | El modelo que se va a usar, p. ej. `claude-opus-5-5` o `claude-sonnet-5-5`. **Refresh** muestra los modelos que puede usar tu clave; puedes escribir un nombre que no esté en la lista. |
| **URL** | Opcional. Si se deja vacío, se usa la API de Anthropic (`api.anthropic.com`); rellénalo para enviar las solicitudes a través de un proxy. |
| **Timeout (seconds)** | Cuánto tiempo esperar a que Anthropic responda, y a que llegue más texto una vez que ha empezado a escribir. El valor predeterminado es 300. |
| **Retries** | Cuántas veces se repite una solicitud cuando Anthropic responde con un límite de frecuencia (429) o un error del servidor (5xx, también 529 *overloaded*), o no se puede contactar con él. El valor predeterminado es 2; con 0 se desactivan los reintentos. |
| **Prompt caching** | Cuánto tiempo conserva Anthropic el prompt que ha leído, para que la siguiente solicitud que empiece igual lea esa parte de la caché: **5 minutes** (el valor predeterminado), **1 hour** u **Off**. Consulta [Caché de prompts](#prompt-caching). |

**Test Connection** muestra la lista de modelos y pide unos pocos tokens al elegido, con los valores del cuadro de diálogo (antes de guardarlos).

![Los Per Type Settings del proveedor Anthropic Claude](../../images/plugin-anthropic.png)

![La lista Inference Providers con un proveedor Claude](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## Razonamiento

Los ajustes de razonamiento son los de la configuración general del proveedor, como en cualquier otro:

- Con **Enabled Reasoning** desactivado no se envía nada sobre el pensamiento. Los modelos que piensan de forma predeterminada (a Opus 5.5 no se le puede decir que no lo haga) lo hacen, y su pensamiento no se muestra; los demás no piensan.
- Con la opción activada, el modelo envía resúmenes de su pensamiento y estos se muestran como el razonamiento de la parte de la historia. En Claude 4.6 y posteriores, **Reasoning Effort** es el esfuerzo del modelo (bajo, medio, alto) con pensamiento adaptativo: el modelo decide cuánto pensar. En los modelos anteriores (Claude 4.5 y previos, entre ellos Haiku 4.5) es un presupuesto de 1 024, 8 192 o 24 576 tokens de pensamiento. **None** equivale a tenerlo desactivado; **Custom** da 8 192 tokens a los modelos anteriores y deja el esfuerzo de los más nuevos en manos del modelo.

Los tokens de pensamiento cuentan como tokens generados y se descuentan del tamaño de respuesta que hayas fijado: si el modelo lo gasta todo pensando, la parte de la historia llega vacía y el error indica que se ha agotado el tamaño de la respuesta. Aumenta **Max Response Tokens** o reduce el esfuerzo. Claude necesita un tamaño de respuesta en cada solicitud: cuando ni el proveedor ni el protocolo fijan uno, se usa 16 000.

<a id="what-works"></a>

## Qué funciona

Todo lo que necesita una historia funciona igual que con un proveedor compatible con OpenAI: la respuesta en streaming, detener una generación, los resúmenes, las [extensiones que llaman al modelo](index.md), las funciones que el modelo puede llamar (el [Generador de nombres](name-generator.md) ofrece algunas), y las imágenes (JPEG, PNG, GIF, WebP), los PDF y los archivos de texto adjuntos a un mensaje. Los tokens que usa cada usuario se cuentan en las columnas **Tokens sent** y **Tokens generated** a partir de las cifras que informa Anthropic (los tokens leídos de la caché y los escritos en ella cuentan como enviados), y se aplican los [límites](../inference-providers.md#limits-of-shared-providers) de un proveedor compartido.

Los recuentos de tokens que se muestran en la historia (el tamaño de una parte, el prompt) los calcula Anthropic (la solicitud `count_tokens` del modelo), una vez para cada texto: las respuestas se recuerdan. Cuando no se puede consultar a Anthropic (sin clave, sin red, un error), Marginalia estima el recuento por su cuenta durante un minuto y después vuelve a intentarlo; un texto que se guarda o se edita mientras hay otro guardado en curso también se estima. Anthropic cuenta de la misma forma las imágenes del lore que acompañan a un prompt.

Hay dos diferencias respecto a otros proveedores:

- **La temperatura, top p y las penalizaciones del protocolo no se envían.** La API actual de Claude las rechaza; el modelo genera con sus propios ajustes de muestreo. El tamaño de respuesta del protocolo sí se usa.
- Una conversación tiene que empezar y terminar con un mensaje del usuario, y Claude no continúa una respuesta. El prompt de un libro siempre lo cumple; una solicitud de una extensión que no lo cumpla se rechaza con un error "bad request".

<a id="prompt-caching"></a>

## Caché de prompts

Cada parte nueva vuelve a enviar el prompt completo: las instrucciones, las entradas del lorebook, los resúmenes y la historia hasta el momento.
Con **Prompt caching** activado, Anthropic conserva lo que ha leído, y la siguiente solicitud lee de la caché la parte que empieza igual. Leer de la caché cuesta mucho menos que leer el prompt y hace que la respuesta empiece antes; escribir en ella cuesta un poco más que la entrada normal (más con **1 hour** que con **5 minutes**). El tiempo vuelve a empezar con cada solicitud que usa la caché, así que **5 minutes** va bien para escribir a un ritmo constante y **1 hour** para pausas largas entre partes.

La caché solo ayuda en la medida en que el prompt nuevo empiece como el anterior (consulta [Por qué una caché puede no ayudar](../prompt-cache.md#why-a-cache-may-not-help)): una entrada del lorebook que aparece o desaparece cerca del principio del prompt hace que todo lo que viene después sea nuevo. Un prompt corto no se guarda en caché en absoluto (el mínimo depende del modelo). Cuántos tokens han salido de la caché forma parte del consumo que informa Anthropic. Ponlo en **Off** si usas un proxy que rechaza este ajuste.

<a id="when-the-extension-is-not-loaded"></a>

## Cuando la extensión no está cargada

Los proveedores que hayas creado permanecen en la lista cuando se descarga la extensión, con el tipo *Extension: anthropic*, y vuelven a funcionar cuando se carga de nuevo. Mientras no esté cargada, un libro que use uno de esos proveedores no puede generar: el error te indica que cargues la extensión o que elijas otro proveedor. El proveedor aún se puede abrir y sus ajustes generales se pueden cambiar; los ajustes de Claude solo se muestran cuando la extensión está cargada, y no se modifican.

<a id="not-supported"></a>

## No compatible

- **Amazon Bedrock, Google Vertex AI y Microsoft Foundry.** Solo se admiten claves de API de la API de Claude.
- Las herramientas que se ejecutan en los servidores de Anthropic (búsqueda web, ejecución de código).
