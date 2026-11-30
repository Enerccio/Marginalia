---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Añade los modelos Claude de Anthropic como un [proveedor de inferencia](../inference-providers.md), a través de la propia API de Anthropic en lugar de una compatible con OpenAI.

También se puede acceder a Claude a través de agregadores como OpenRouter con el proveedor normal *OpenAI Compatible*. Esta extensión se comunica directamente con la API de Claude (el SDK de Anthropic), lo que ofrece cosas que un punto de acceso compatible no tiene: los **resúmenes del pensamiento del modelo**, que se muestran como razonamiento, el esfuerzo de los modelos Claude 4.6 y posteriores, y los recuentos exactos de tokens que Anthropic informa y calcula.

!!!warning El texto de tu historia va a Anthropic
Cada solicitud de una IA que usa este proveedor (el prompt con la historia, las entradas del lorebook y los resúmenes, las respuestas del modelo, los archivos e imágenes que envía un agente o un comando) se envía a los servidores de Anthropic (`api.anthropic.com`, o el proxy que configures). Los términos y la política de privacidad de Anthropic para la API determinan lo que ocurre allí con esos datos (conservación, salvaguardas que pueden rechazar una solicitud). Los demás proveedores envían al servidor que hayas elegido, que puede ser el tuyo. No uses este proveedor para textos que no puedas enviar a Anthropic. En un servidor compartido con otros usuarios, un administrador que comparte una IA de este proveedor envía a Anthropic el texto de las historias de todos los que la usan.
!!!

<a id="installing"></a>

## Instalación

Carga la extensión en *Admin → Extensions*, como se describe en [Gestión de extensiones](../administration/extensions.md).
El JAR es grande (unos 36 MB): contiene el SDK de Anthropic y las bibliotecas que solo necesita el SDK. Nada más en Marginalia las usa.

Una vez cargada, la lista **Type** del cuadro de diálogo del proveedor de inferencia tiene una entrada nueva, **Extension**, y la lista **Provider** de la parte superior de la pestaña *Per Type Settings* ofrece **Anthropic Claude** (se elige automáticamente mientras sea la única). Si no hay cargada ninguna extensión que proporcione IA, no se ofrece **Extension**.

<a id="adding-a-claude-provider"></a>

## Añadir un proveedor de Claude

1. Consigue una clave de API en la [Claude Console](https://platform.claude.com).
2. En la pestaña **Inference Providers**, haz clic en **Add Inference Provider**, escribe un **Name**, elige el tipo **Extension** y el proveedor **Anthropic Claude**.
3. Rellena los *General Settings* (tamaño del contexto, tamaño de la respuesta, [razonamiento](#reasoning)) y los ajustes del proveedor en la pestaña *Per Type Settings*; después haz clic en **Test Connection**.

| Campo | |
|---|---|
| **Api Key** | La clave de la Claude Console. Se guarda cifrada y no vuelve a mostrarse; cuando edites el proveedor, haz clic en **Reset** para introducir otra. |
| **Model** | El modelo que se va a usar, p. ej. `claude-opus-5-5` o `claude-sonnet-5-5`. **Refresh** muestra los modelos que tu clave puede usar; puedes escribir un nombre que no esté en la lista. |
| **URL** | Opcional. Si se deja vacío, se usa la API de Anthropic (`api.anthropic.com`); rellénalo para enviar las solicitudes a través de un proxy. |
| **Timeout (seconds)** | Cuánto tiempo esperar a que Anthropic responda, y a que llegue más texto una vez que ha empezado a escribir. El valor predeterminado es 300. |
| **Retries** | Cuántas veces se repite una solicitud cuando Anthropic responde con un límite de frecuencia (429) o un error del servidor (5xx, también 529 *overloaded*), o cuando no se puede contactar con él. El valor predeterminado es 2; con 0 se desactivan los reintentos. |

**Test Connection** obtiene la lista de modelos y le pide unos pocos tokens al elegido, con los valores del cuadro de diálogo (antes de que los guardes).

![Los Per Type Settings del proveedor Anthropic Claude](../../images/plugin-anthropic.png)

![La lista de Inference Providers con un proveedor de Claude](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## Razonamiento

Los ajustes de razonamiento son los de los ajustes generales del proveedor, como en cualquier proveedor:

- Con **Enabled Reasoning** desactivado no se envía nada sobre el pensamiento. Los modelos que piensan de forma predeterminada (a Opus 5.5 no se le puede decir que no lo haga) siguen haciéndolo, y su pensamiento no se muestra; los demás no piensan.
- Con la opción activada, el modelo envía resúmenes de su pensamiento y se muestran como el razonamiento de la parte de la historia. En Claude 4.6 y posteriores, el **Reasoning Effort** es el esfuerzo del modelo (low, medium, high) con pensamiento adaptativo: el modelo decide cuánto pensar. En los modelos anteriores (Claude 4.5 y anteriores, entre ellos Haiku 4.5), es un presupuesto de 1 024, 8 192 o 24 576 tokens de pensamiento. **None** equivale a desactivado.

Los tokens de pensamiento cuentan como tokens generados y se descuentan del tamaño de respuesta que hayas fijado: si el modelo lo gasta todo en pensar, la parte de la historia llega vacía y el error indica que se ha agotado el tamaño de la respuesta. Aumenta **Max Response Tokens** o reduce el esfuerzo. Claude necesita un tamaño de respuesta en cada solicitud: cuando ni el proveedor ni el protocolo lo fijan, se usa 16 000.

<a id="what-works"></a>

## Qué funciona

Todo lo que necesita una historia funciona igual que con un proveedor compatible con OpenAI: la transmisión en streaming, la detención de una generación, los resúmenes, las [extensiones que llaman al modelo](index.md), las funciones que el modelo puede invocar (el [Generador de nombres](name-generator.md) ofrece algunas), y las imágenes (JPEG, PNG, GIF, WebP) y los archivos PDF y de texto adjuntos a un mensaje. Los tokens que usa un usuario se cuentan en las columnas **Tokens sent** y **Tokens generated** a partir de las cifras que informa Anthropic (los tokens leídos de la caché y escritos en ella cuentan como enviados), y se aplican los [límites](../inference-providers.md#limits-of-shared-providers) de un proveedor compartido.

Los recuentos de tokens que se muestran en la historia (el tamaño de una parte, el prompt) los calcula Anthropic (la solicitud `count_tokens` del modelo), una vez por cada texto: las respuestas se recuerdan. Cuando no se puede consultar a Anthropic (sin clave, sin red, un error), Marginalia estima el recuento por sí misma durante un minuto y después vuelve a intentarlo; un texto que se guarda o se edita mientras hay otro guardado en curso también se estima. Las imágenes del lore que acompañan a un prompt las cuenta Anthropic del mismo modo.

Hay dos cosas que difieren de otros proveedores:

- **No se envían la temperatura, el top p ni las penalizaciones del protocolo.** La API actual de Claude los rechaza; el modelo muestrea con sus propios ajustes. El tamaño de respuesta del protocolo sí se usa.
- Una conversación tiene que empezar y terminar con un mensaje del usuario, y Claude no continúa una respuesta. El prompt de un libro siempre lo cumple; una solicitud de una extensión que no lo cumpla se rechaza con un error "bad request".

<a id="when-the-extension-is-not-loaded"></a>

## Cuando la extensión no está cargada

Los proveedores que has creado permanecen en la lista cuando se descarga la extensión, con el tipo *Extension: anthropic*, y vuelven a funcionar cuando se carga la extensión. Mientras no esté cargada, un libro que use uno de esos proveedores no puede generar: el error te indica que cargues la extensión o que elijas otro proveedor. El proveedor se puede seguir abriendo y se pueden cambiar sus ajustes generales; los ajustes de Claude solo se muestran cuando la extensión está cargada, y no se tocan.

<a id="not-supported"></a>

## No compatible

- **Amazon Bedrock, Google Vertex AI y Microsoft Foundry.** Solo se admiten claves de API de la API de Claude.
- El almacenamiento en caché de prompts y las herramientas que se ejecutan en los servidores de Anthropic (búsqueda web, ejecución de código).
