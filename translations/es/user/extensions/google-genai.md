---
label: Google Gemini
order: 14
---

# Google Gemini

Añade los modelos Gemini de Google como [proveedor de inferencia](../inference-providers.md), a través de la propia API de Google en lugar de una
compatible con OpenAI.

Google también ofrece un punto de acceso compatible con OpenAI, que funciona con el proveedor normal *OpenAI Compatible*. Esta
extensión se comunica directamente con la API de Gemini (el Google Gen AI SDK), lo que aporta cosas que el punto de acceso compatible
no ofrece: los **resúmenes del razonamiento del modelo** mostrados como razonamiento, el nivel de razonamiento de Gemini 3 y el
presupuesto de razonamiento de los modelos anteriores, los filtros de seguridad y los recuentos exactos de tokens que informa Google.

!!!warning El texto de tu historia se envía a Google
Cada petición de una IA que usa este proveedor (el prompt con la historia, las entradas del lorebook y los resúmenes, las
respuestas del modelo, los archivos e imágenes que envía un agente o un comando) se envía a los servidores de Google
(`generativelanguage.googleapis.com`, o el proxy que hayas configurado). Los términos y la política de privacidad de Google para la API de Gemini deciden
qué ocurre allí con esos datos (cuánto tiempo se conservan, si se usan para mejorar los modelos; esto depende del plan de tu clave de API). Los
demás proveedores envían los datos al servidor que hayas elegido, que puede ser el tuyo. No uses este proveedor para texto que no puedas enviar a
Google. En un servidor compartido con otros usuarios, un administrador que comparte una IA de este proveedor envía a Google el texto de las historias de
todas las personas que la usan.
!!!

<a id="installing"></a>

## Instalación

Carga la extensión en *Admin → Extensions*, como se describe en [Gestionar extensiones](../administration/extensions.md).
El JAR es grande (unos 14 MB): contiene el SDK de Google y las bibliotecas que solo necesita el SDK. Nada más en Marginalia
las usa.

Una vez cargada, la lista **Type** del diálogo de proveedor de inferencia tiene una entrada nueva, **Extension**, y la lista **Provider**
de la parte superior de la pestaña *Per Type Settings* ofrece **Google Gemini** (se elige automáticamente mientras sea el único).
Si no hay ninguna extensión cargada que proporcione IA, no se ofrece **Extension**.

<a id="adding-a-gemini-provider"></a>

## Añadir un proveedor Gemini

1. Obtén una clave de API en [Google AI Studio](https://aistudio.google.com/apikey).
2. En la pestaña **Inference Providers**, haz clic en **Add Inference Provider**, escribe un **Name**, elige el tipo **Extension** y
   el proveedor **Google Gemini**.
3. Rellena los *General Settings* (tamaño del contexto, tamaño de la respuesta, [razonamiento](#reasoning)) y los ajustes del
   proveedor en la pestaña *Per Type Settings*, y después haz clic en **Test Connection**.

![Los ajustes generales de un proveedor del tipo Extension](../../images/plugin-googlegenai-general.png)

![Los Per Type Settings del proveedor Google Gemini](../../images/plugin-googlegenai.png)

El proveedor aparece entonces en la lista como cualquier otro, con el nombre del proveedor en la columna *Type*:

![La lista Inference Providers con un proveedor Google Gemini](../../images/plugin-googlegenai-list.png)

| Campo | |
|---|---|
| **Api Key** | La clave de Google AI Studio. Se guarda cifrada y no se vuelve a mostrar; al editar el proveedor, haz clic en **Reset** para introducir otra. |
| **Model** | El modelo que se va a usar, p. ej. `gemini-2.5-flash` o `gemini-3-pro-preview`. **Refresh** muestra los modelos que tu clave puede usar para escribir texto; puedes escribir un nombre que no esté en la lista. |
| **URL** | Opcional. Si se deja vacío se usa la API de Google (`generativelanguage.googleapis.com`); rellénalo para enviar las peticiones a través de un proxy. |
| **Timeout (seconds)** | Cuánto tiempo esperar a que Google responda, y a que llegue más texto una vez que ha empezado a escribir. El valor por defecto es 300. |
| **Retries** | Cuántas veces se repite una petición cuando Google responde con un límite de frecuencia (429) o un error del servidor (5xx), o cuando no se puede contactar con él. El valor por defecto es 2; con 0 se desactivan los reintentos. |
| **Turn off the safety filters** | Envía `BLOCK_NONE` para las categorías de seguridad ajustables (acoso, discurso de odio, contenido sexualmente explícito, contenido peligroso). La ficción suele toparse con los filtros. Google sigue bloqueando cierto contenido se envíe lo que se envíe. |

**Test Connection** obtiene la lista de modelos y pide unos pocos tokens al elegido, con los valores del diálogo (antes de que
los guardes).

<a id="reasoning"></a>

## Razonamiento

Los ajustes de razonamiento son los de los ajustes generales del proveedor, como en cualquier proveedor:

- Con **Enabled Reasoning** desactivado, el modelo razona como lo hace por defecto y su razonamiento no se muestra.
- Con la opción activada, el modelo envía los resúmenes de su razonamiento y se muestran como el razonamiento de la parte de la historia. El
  **Reasoning Effort** determina cuánto razona: en los modelos Gemini 3 es el nivel de razonamiento (low, medium, high), en los
  modelos anteriores un presupuesto de 1 024, 8 192 o 24 576 tokens de razonamiento. **None** es lo mismo que desactivado.

Los tokens de razonamiento cuentan como tokens generados y se descuentan del tamaño de respuesta que hayas configurado: si el modelo lo gasta todo en
razonar, la parte de la historia vuelve vacía y el error indica que se agotó el tamaño de la respuesta. Aumenta **Max Response Tokens**
o reduce el esfuerzo.

<a id="what-works"></a>

## Qué funciona

Todo lo que necesita una historia funciona como con un proveedor compatible con OpenAI: la transmisión en directo, detener una generación, los resúmenes,
las [extensiones que llaman al modelo](index.md), las funciones que el modelo puede llamar (el
[generador de nombres](name-generator.md) ofrece algunas) y las imágenes y archivos adjuntos a un mensaje. Los tokens que usa un usuario se cuentan en las
columnas **Tokens sent** y **Tokens generated** a partir de las cifras que informa Google, y se aplican los
[límites](../inference-providers.md#limits-of-shared-providers) de un proveedor compartido.

Los recuentos de tokens que se muestran en la historia (el tamaño de una parte, el prompt) los calcula Google (la petición `countTokens` del
modelo), una vez para cada texto: las respuestas se recuerdan. Cuando no se puede consultar a Google (sin clave, sin red, un error), Marginalia
estima el recuento por sí misma durante un minuto y después vuelve a intentarlo con Google; un texto que se guarda o se edita mientras hay otro guardado
en curso también se estima. La estimación difiere un poco de lo que factura Google. Las imágenes del lore que acompañan a un
prompt las cuenta Google de la misma manera.

<a id="when-the-extension-is-not-loaded"></a>

## Cuando la extensión no está cargada

Los proveedores que hayas creado permanecen en la lista cuando se descarga la extensión, con el tipo *Extension: google-genai*, y
vuelven a funcionar cuando la extensión se carga. Mientras no está cargada, un libro que use uno de esos proveedores no puede generar: el error
te indica que cargues la extensión o que elijas otro proveedor. El proveedor se puede seguir abriendo y sus ajustes generales se pueden
cambiar; los ajustes de Gemini solo se muestran cuando la extensión está cargada, y no se modifican.

<a id="not-supported"></a>

## No compatible

- **Vertex AI** (Google Cloud con un proyecto y credenciales). Solo se admiten claves de API de la API de Gemini.
- La generación de imágenes y los demás tipos de salida de Gemini: solo se escribe texto.
