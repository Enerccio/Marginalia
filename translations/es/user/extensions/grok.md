---
label: xAI Grok
order: 26
---

# xAI Grok

Añade los modelos Grok de xAI como [proveedor de inferencia](../inference-providers.md), a través de la propia API de xAI.

También se puede acceder a Grok con el proveedor normal *OpenAI Compatible* y la URL `https://api.x.ai/v1`. Esta extensión se comunica
directamente con la API de xAI, lo que permite mostrar el razonamiento como tal, obtener los recuentos exactos de tokens que informa xAI (incluidos los
tokens de razonamiento) y contabilizarlos, y disponer de una lista de modelos y una prueba de conexión hechas para el servicio.

!!!warning El texto de tu historia se envía a xAI
Todas las solicitudes de una IA que use este proveedor (el prompt con la historia, las entradas del lorebook y los resúmenes, las
respuestas del modelo, las imágenes que envíe un agente o un comando) se envían a los servidores de xAI (`api.x.ai`, o el proxy que hayas configurado).
Las condiciones y la política de privacidad de xAI para la API determinan lo que ocurre allí con esos datos. Los demás proveedores envían al servidor que hayas elegido,
que puede ser el tuyo. No uses este proveedor para textos que no tengas permiso de enviar a xAI. En un servidor compartido con otros usuarios, un
administrador que comparta una IA de este proveedor envía a xAI el texto de las historias de todos los que la usen.
!!!

<a id="installing"></a>

## Instalación

Carga la extensión en *Admin → Extensions*, como se describe en [Gestionar extensiones](../administration/extensions.md). Una vez
cargada, la lista **Type** del diálogo del proveedor de inferencia tiene la entrada **Extension**, y la lista **Provider** en la parte superior de
la pestaña *Per Type Settings* ofrece **xAI Grok**.

<a id="adding-a-grok-provider"></a>

## Añadir un proveedor Grok

1. Consigue una clave de API en la [xAI Console](https://console.x.ai).
2. En la pestaña **Inference Providers**, haz clic en **Add Inference Provider**, introduce un **Name**, elige el tipo **Extension** y el
   proveedor **xAI Grok**.
3. Rellena los *General Settings* (tamaño del contexto, tamaño de la respuesta, [razonamiento](#reasoning)) y los ajustes del proveedor en la
   pestaña *Per Type Settings*, y después haz clic en **Test Connection**.

![Un proveedor Grok](../../images/plugin-grok.png)

![El proveedor Grok en la lista](../../images/plugin-grok-list.png)

| Campo | |
|---|---|
| **Api Key** | La clave de la xAI Console. Se guarda cifrada y no se vuelve a mostrar; cuando edites el proveedor, haz clic en **Reset** para introducir otra. |
| **Model** | El modelo que se va a usar, p. ej. `grok-4` o `grok-3-mini`. **Refresh** muestra los modelos que puede usar tu clave; puedes escribir un nombre que no esté en la lista. |
| **URL** | Opcional. Si está vacío, se usa la API de xAI (`https://api.x.ai/v1`); rellénalo para enviar las solicitudes a través de un proxy. |
| **Timeout (seconds)** | Cuánto tiempo esperar a que xAI responda, y a que llegue más texto una vez que ha empezado a escribir. El valor predeterminado es 300. |
| **Retries** | Cuántas veces se repite una solicitud cuando xAI responde con un límite de frecuencia (429) o un error del servidor (5xx), o no se puede contactar con él. El valor predeterminado es 2; 0 desactiva los reintentos. |
| **Send the reasoning effort** | *Automatic* envía el esfuerzo solo a `grok-3-mini`, *Always* a todos los modelos y *Never* a ninguno. Un esfuerzo *Custom* no se envía nunca. |

**Test Connection** obtiene la lista de modelos y pide unos pocos tokens al modelo elegido, con los valores del diálogo (antes de que los guardes).

<a id="reasoning"></a>

## Razonamiento

Los ajustes de razonamiento son los de los ajustes generales del proveedor, como en cualquier otro proveedor. Con el razonamiento activado, el
razonamiento que muestra un modelo llega como razonamiento de la parte de la historia. El esfuerzo solo se envía a los modelos que lo admiten
(`grok-3-mini`: *low*, o *high* para medio y alto); los demás modelos Grok piensan como lo hacen de forma predeterminada y rechazan el parámetro.

<a id="what-works"></a>

## Qué funciona

La transmisión en streaming, la detención, los esquemas JSON, las funciones que el modelo puede llamar, las imágenes (JPEG, PNG) y los archivos de texto como adjuntos, los límites
de las IA compartidas y el recuento de uso funcionan igual que con el proveedor compatible con OpenAI. El uso es el que informa xAI; los tokens
de razonamiento cuentan como tokens generados. La temperatura, top p y las penalizaciones del [protocolo](../protocols.md) se envían cuando
están activadas; algunos modelos de razonamiento rechazan las penalizaciones. No se admiten: las herramientas del lado del servidor de xAI (búsqueda en directo, ejecución de código)
ni la generación de imágenes o vídeo.
