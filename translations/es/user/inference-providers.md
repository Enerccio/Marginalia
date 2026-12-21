---
label: Proveedores de inferencia
order: 980
icon: server
---

# Proveedores de inferencia

Un proveedor de inferencia es una conexión con un modelo: la dirección de la API, la clave de API, el modelo y sus
límites. Cada libro usa un proveedor. Puedes tener tantos como quieras, por ejemplo un modelo grande en la nube para
la historia y uno pequeño en local para hacer experimentos, y cambiar un libro de uno a otro en cualquier momento.

Los proveedores pertenecen a tu cuenta. Los demás usuarios no los ven, ni tampoco sus claves de API. Las claves de API
se almacenan cifradas (consulta [La carpeta de datos](administration/index.md#the-data-folder)).

Para añadir un proveedor se necesita el permiso **Crear modelos propios**, que te concede un administrador (los
administradores lo tienen siempre, consulta [Permisos](administration/permissions.md)). Sin él solo puedes usar los proveedores que los
administradores [comparten](#shared-providers) contigo; el botón **Añadir proveedor de inferencia** no se muestra.

![La pestaña Inference Providers](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## API compatibles

Marginalia funciona con cualquier API que implemente la interfaz **OpenAI Chat Completions** (`/v1/chat/completions`,
con streaming). La mayoría de los servicios y servidores locales lo hacen:

| Servicio | URL de OpenAI |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| Proxy de LiteLLM | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

Los puertos son los predeterminados de cada servidor; usa aquellos en los que tu servidor se esté ejecutando realmente.

!!!warning Puerto 8080
La versión de Marginalia para Docker también usa el puerto 8080. Si ejecutas llama.cpp en la misma máquina, inícialo
en otro puerto (`llama-server --port 8081`).
!!!

!!!
Con la [versión para Docker](getting-started/docker-server.md), `localhost` se refiere al contenedor de Marginalia. Usa
`http://host.docker.internal:<port>/v1` para un servidor de modelos en la misma máquina; consulta
[Modelos en la misma máquina](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Añadir un proveedor

Abra la pestaña **Proveedores de inferencia** y haga clic en **Añadir proveedor de inferencia**. Los proveedores existentes se editan con el botón del lápiz
y se eliminan con el botón de la papelera. El botón de clonar (dos hojas) hace una copia de un proveedor con un nombre que usted
confirma (el del original con *(Copy)*): la copia tiene la misma dirección, modelo, **clave de API** (o los ajustes de la
extensión), razonamiento, límites de tokens y parámetros, así que un segundo modelo del mismo servicio solo requiere un nombre y un clic.
La copia no se comparte y no tiene límites ni consumo propios. Solo puede clonar sus propios proveedores (no uno compartido de
un administrador, cuya clave no debe ver) y solo cuando tiene permiso para crear proveedores.

En la parte superior del cuadro de diálogo:

| Campo | |
|---|---|
| **Nombre** | El nombre que usted le da al proveedor, que se muestra cuando elige un modelo para un libro. Incluya el modelo, p. ej. `OpenRouter - Claude Sonnet`. |
| **Tipo** | La clase de API: **Compatible con OpenAI**, o **Extensión** para un proveedor que aporta una [extensión](extensions/index.md) (solo se ofrece mientras haya una extensión así cargada, p. ej. [Google Gemini](extensions/google-genai.md) o [Anthropic Claude](extensions/anthropic.md)). El tipo no se puede cambiar una vez creado el proveedor. |
| **Proveedor** | Solo para el tipo **Extensión**: de qué extensión es este proveedor. Sus propios ajustes rellenan la pestaña *Ajustes por tipo*. |
| **Límite de clasificación del contenido** | Vacío (sin límite), **General**, **Para adultos** o **Explícito**: los lorebooks con una clasificación superior, y sus sublorebooks, nunca se envían a este modelo, ni tampoco las entradas y las secciones de entradas con una clasificación superior. Consulte [Clasificación del contenido](lorebooks/lorebooks.md#content-ratings). Un clon conserva el límite. |

<a id="per-type-settings"></a>

### Ajustes por tipo

![Ajustes por tipo con la lista de modelos cargada](../images/inference-provider.png)

La pestaña es más alta que el cuadro de diálogo y se desplaza. Los campos inferiores:

![Tiempo de espera, reintentos, parámetros adicionales y Probar la conexión](../images/inference-provider-2.png)

| Campo | |
|---|---|
| **URL de OpenAI (termina en /v1)** | La dirección base de la API, consulte [la tabla anterior](#supported-apis). Sin `/chat/completions`. |
| **Clave de API** | La clave del servicio. Un servidor local normalmente no la comprueba: deje el campo vacío y Marginalia envía el marcador de posición `none`. |
| **Modelo** | El modelo que se va a usar. Haga clic en **Actualizar** para cargar la lista de modelos desde la API, o escriba usted mismo el ID del modelo (p. ej. `anthropic/claude-sonnet-4.5` en OpenRouter). |
| **Tiempo de espera (segundos)** | Cuánto tiempo esperar a que la API responda, y a que llegue más texto una vez que empezó a escribir. El valor predeterminado es 300. Los modelos de razonamiento pueden necesitar minutos antes del primer texto; una solicitud que no recibe nada durante este tiempo falla con un mensaje de tiempo de espera agotado (el razonamiento de un modelo cuenta como texto, así que un modelo que sigue razonando no se corta). Un cambio se aplica a partir de la siguiente solicitud, también a la de un agente que está trabajando. |
| **Reintentos** | Cuántas veces se repite una solicitud cuando la API responde con un límite de frecuencia (429) o un error del servidor (5xx), o no se puede conectar con ella. La espera entre intentos va aumentando, y se respeta una cabecera `Retry-After` de la API. El valor predeterminado es 2; 0 desactiva los reintentos. Solo se reintenta el inicio de una solicitud; el texto que ya llegó nunca se escribe dos veces. Las [anotaciones](books/annotations.md), el [Knowledge Tracker](extensions/knowledge-tracker.md) y el [State Tracker](extensions/state-tracker.md) también vuelven a preguntar, el mismo número de veces, cuando la respuesta del modelo llegó pero no se puede leer (un JSON mal formado). |
| **Tokenizador** | Cómo cuenta Marginalia los tokens de los textos para este proveedor. **Automático** (el predeterminado) prueba uno tras otro los endpoints de tokenización del servidor (OpenAI, llama.cpp, LiteLLM) y usa el primero que responde, o una estimación local cuando ninguno lo hace. Elija uno para usar solo ese, o **LOCAL_TOKKIT** para la estimación local que nunca llama al servidor (útil cuando contar haría que el servidor cargara otro modelo). Un modelo con un **Bloqueo de GPU** se cuenta automáticamente con la estimación local mientras la GPU está ocupada con otra cosa, de modo que contar nunca lo carga fuera de su turno en la GPU. Aquí también aparecen los tokenizadores de plugins; reciben la dirección, el modelo y el texto, nunca la clave de API, y solo cuando usted los elige. **Probar el tokenizador** cuenta un texto de ejemplo con lo que probaría el proveedor y muestra qué respondió cada uno. Cuando crea un proveedor, queda preseleccionado un tokenizador de plugin que corresponda a la dirección, hasta que usted elija uno. |
| **Reenviar el razonamiento** | Si el modelo recibe de vuelta su propio razonamiento en la siguiente solicitud; consulte [Reenviar el razonamiento](#send-the-thinking-back). Solo para proveedores compatibles con OpenAI: los proveedores de Anthropic y Google envían por sí mismos lo que sus API necesitan. |
| **Parámetros adicionales** | Un objeto JSON con campos adicionales para cada solicitud a este proveedor, p. ej. `{"top_k": 40, "min_p": 0.05}` para un servidor local, o `{"provider": {"order": ["anthropic"]}}` para OpenRouter. Un campo definido aquí prevalece sobre el mismo ajuste del [protocolo](protocols.md) (p. ej. `temperature`) o sobre el límite de respuesta (`max_completion_tokens`). Debe ser un objeto JSON válido o estar vacío. |

Cuando edita un proveedor existente, la clave de API no se vuelve a mostrar. Se conserva tal cual, a menos que haga clic en
**Restablecer la clave de API** e introduzca una nueva.

**Actualizar** pide a la API su lista de modelos (`/v1/models`) con la URL y la clave del formulario. Si falla con
*Failed to download model list*, compruebe la URL (debe terminar en `/v1`), la clave y que el servidor esté en marcha.
Algunos servicios no ofrecen una lista de modelos; en ese caso, escriba el ID del modelo.

**Probar la conexión** comprueba los valores del formulario sin guardar: pide a la API su lista de modelos y después una
respuesta de un solo token del **Modelo** seleccionado, sin reintentos. Un mensaje de éxito significa que la URL, la clave y el modelo funcionan
juntos. Un fallo indica la causa (consulte [Mensajes de error](#error-messages)). Algunos servicios no tienen lista de modelos; en
ese caso, la prueba solo necesita la respuesta de un token.

### General Settings

![General Settings de un proveedor de inferencia](../images/inference-provider-general.png)

| Campo | |
|---|---|
| **Tamaño máximo del contexto** | Obligatorio. Cuántos tokens acepta el modelo en total, sumando prompt y respuesta. |
| **Máximo de tokens de respuesta** | Obligatorio. La respuesta más larga que puede escribir el modelo. Se envía a la API como `max_completion_tokens`, y esa misma cantidad del contexto se mantiene libre para la respuesta. Debe ser menor que *Tamaño máximo del contexto*. |
| **Conexiones** | Cuántas solicitudes pueden estar en curso hacia este modelo a la vez: todas, de todos los usuarios y de cualquier clase (su generación, una consulta paralela, una traducción, una anotación, los [agentes](agents.md#one-model-several-agents), los plugins). Las demás esperan su turno, en el orden en que llegaron; una generación que tiene que esperar indica *Waiting for the model: N requests before this one*, y **Detener** la saca de la cola. **1** (el valor predeterminado) para un servidor local con un solo slot (una GPU); un modelo en la nube que responde varias solicitudes a la vez puede tener más, de modo que una consulta paralela pueda ejecutarse junto a una generación. |
| **Bloqueo de GPU** | Solo cuando el administrador ha configurado [GPU](administration/gpus.md): el bloqueo de la GPU en la que se ejecuta este modelo, cuando la tarjeta se comparte con otros modelos o con servidores de imágenes y de voz. Cada solicitud espera entonces su turno en la GPU (contado junto con las solicitudes anteriores) y, cuando la GPU está ocupada con otra cosa, primero la libera y carga este modelo con los pasos del bloqueo. Vacío: sin bloqueo. |
| **Multimodal (acepta imágenes)** | El modelo entiende imágenes, así que las [imágenes de las entradas del lorebook](lorebooks/lorebooks.md#editing-in-full-screen) que usa un turno se envían junto con su texto. Desactivado de forma predeterminada: actívelo solo para un modelo que acepte imágenes; un modelo sin visión rechaza la solicitud y el turno falla. Las imágenes de las entradas del bloque de lore van en un mensaje propio justo después del prompt del sistema (con una breve respuesta del modelo); las demás, con su prompt. |
| **Posición de las imágenes** | (con *Multimodal*) Dónde van las imágenes. *En el mensaje del sistema* (solo compatible con OpenAI): las imágenes del bloque de lore van en el propio mensaje del sistema, junto al texto del lore; solo para un servidor y una plantilla de chat que admitan imágenes ahí; la mayoría no lo hace y la solicitud falla. *Antes del texto del mensaje del usuario*: cada imagen va antes del texto de su mensaje, como lo quiere Gemma 4. *Después del texto del mensaje del usuario* (el predeterminado): después de él. El audio y los archivos siempre van después del texto. |
| **Definiciones de funciones** | Dónde lee el modelo las funciones que puede llamar (en los [agentes](agents.md), las consultas paralelas y los plugins que ofrecen funciones). *En el mensaje del sistema* (el predeterminado): solo como las herramientas de la solicitud, que la plantilla de chat del modelo coloca en el turno del sistema. *Antes* / *Después del texto del mensaje del usuario*: además, se escriben al principio o al final del último mensaje del usuario. Las herramientas también se envían siempre, ya que el servidor las necesita para reconocer una llamada. |
| **Regla de llamadas a funciones**, **Posición de la regla** | Una regla que se añade a cada solicitud que ofrece funciones, para modelos que escriben una llamada como texto en su respuesta en lugar de hacerla, o que dejan de hacer llamadas. Por ejemplo: *You act only through function calls. Never write a call as text in your reply; to use a function, call it.* La posición indica dónde va: en el mensaje del sistema, o al principio o al final del último mensaje del usuario (el predeterminado); Gemma 4 la sigue mucho mejor en el mensaje del usuario. Vacío: sin regla. |
| **Combinar roles consecutivos** | Antes de enviar una solicitud, los mensajes consecutivos del mismo rol (usuario, usuario, usuario) se unen en un solo mensaje, separados por una línea vacía. Úselo con un servidor llama.cpp y un modelo con atención de ventana deslizante (Gemma) cuando un plugin inserta un bloque como mensaje de usuario justo antes del último suyo (por ejemplo, el Knowledge Tracker o el State Tracker): el bloque pasa entonces a ser el comienzo del último mensaje del usuario, donde llama.cpp guarda un punto de control del prompt, de modo que la historia anterior permanece en caché y solo se vuelve a leer el final. Las llamadas a funciones y sus resultados nunca se unen, ni tampoco dos mensajes que tengan ambos imágenes. |
| **Necesita jailbreak**, **Prompt de jailbreak** | Un prompt adicional para modelos que se niegan a escribir cierto contenido. Cuando está marcado, el prompt de jailbreak se coloca al principio del todo del prompt. |
| **Activar el razonamiento**, **Esfuerzo de razonamiento** | Para modelos de razonamiento («thinking»), consulte [Modelos de razonamiento](#reasoning-models). |

Marginalia mantiene libre para la respuesta la cantidad de contexto indicada en **Máximo de tokens de respuesta** y llena el resto con el prompt:
se cuentan las plantillas, las entradas del [lorebook](lorebooks/index.md) y los [resúmenes](books/summaries.md), y las partes más antiguas
de la historia que no caben se omiten. Con un contexto de 32 000 tokens y respuestas de hasta 2 000 tokens,
el prompt dispone de 30 000 tokens.

Tome el **Tamaño máximo del contexto** de la documentación del servicio y póngalo un poco más bajo: el recuento de tokens no
siempre es exacto, y una solicitud que supera el límite real falla. Un [protocolo](protocols.md) puede reducir ambos límites
para algunos libros, pero no aumentarlos.
<a id="error-messages"></a>

## Mensajes de error

Cuando la API rechaza una solicitud, Marginalia indica qué hay que corregir en lugar de mostrar un error interno, seguido de lo que
la propia API ha respondido:

![Un error del proveedor mostrado al usuario](../images/error-dialog.png)

| Mensaje | Causa |
|---|---|
| *The provider rejected the API key.* | **Clave de API** incorrecta, caducada o ausente. |
| *La clave de API no tiene permiso para usar este modelo o este endpoint.* | La clave es válida, pero no tiene acceso al modelo. |
| *The provider does not know the configured model.* | **Modelo** incorrecto; usa **Actualizar** para ver los nombres que la API conoce. |
| *Nothing was found at the configured URL.* | **OpenAI URL** incorrecta; normalmente termina en `/v1`. |
| *The prompt does not fit into the context of the model.* | **Tamaño máximo del contexto** es mayor que lo que el modelo acepta en realidad. Redúcelo. |
| *The provider is limiting requests.* | Límite de frecuencia o cuota agotada, incluso después de los reintentos. |
| *The provider failed to process the request.* | El servicio tiene un problema (5xx), incluso después de los reintentos. |
| *The provider did not answer in time.* | Aumenta **Tiempo de espera (segundos)** o revisa el servidor. |
| *Cannot connect to the provider.* | El servidor no está en marcha o Marginalia no puede acceder a él, o la URL tiene una errata. |
| *The provider rejected the request.* | Otro rechazo, a menudo por un campo no admitido en **Parámetros adicionales** o por un razonamiento que el modelo no admite. |

<a id="warning-before-sending"></a>

## Aviso antes de enviar

Marginalia llena el contexto solo hasta **Tamaño máximo del contexto** menos **Máximo de tokens de respuesta**. Si aun así el prompt
terminado es más grande (por ejemplo, porque una extensión ha añadido texto o el recuento de tokens no era exacto), un aviso muestra los
tamaños estimados antes de enviar la solicitud. La solicitud se envía de todos modos; la API puede rechazarla o recortar el prompt.

![El aviso sobre un prompt que quizá no quepa](../images/context-warning.png)

<a id="reasoning-models"></a>

## Modelos de razonamiento

Los modelos de razonamiento piensan antes de responder. Con **Activar el razonamiento** marcado, Marginalia envía a la API el
**Esfuerzo de razonamiento** elegido (*Ninguno*, *Bajo*, *Medio* o *Alto*) como `reasoning_effort`. Un mayor esfuerzo suele significar
un texto mejor planificado, pero respuestas más lentas y caras. No todas las API admiten el parámetro; si las solicitudes
fallan con el razonamiento activado, desactívalo.

Algunos modelos aceptan otros valores: la plantilla de chat de un modelo local puede querer `xhigh` o `off`, y rechazar `medium`. Elige
*Personalizado* y escribe el valor en **Esfuerzo de razonamiento personalizado**; se envía exactamente como lo escribas (no se envía nada mientras
el campo esté vacío). Los proveedores de las extensiones (Anthropic, Google Gen AI, Grok) no usan el texto y dejan que el modelo
piense con su valor predeterminado.

Cuando el modelo devuelve su razonamiento (como `reasoning_content` o `reasoning`, según el servidor), se muestra
encima de la parte generada, en **Ver el razonamiento**. El razonamiento no forma parte de la historia y no se reenvía al
modelo, a menos que configures **Reenviar el razonamiento** (más abajo).

<a id="send-the-thinking-back"></a>

### Reenviar el razonamiento

**Reenviar el razonamiento** (en *Ajustes por tipo* de un proveedor compatible con OpenAI) indica si el razonamiento del modelo vuelve a él, como el `reasoning_content` de su
mensaje anterior, en la siguiente solicitud:

| Valor | |
|---|---|
| **Ninguno** (predeterminado) | Nunca. Es lo adecuado para la mayoría de los modelos y servidores, y para las API que rechazan un campo desconocido. |
| **Entre llamadas a herramientas** | Solo mientras continúan las llamadas a herramientas de una misma respuesta: el modelo que ha llamado a una herramienta recibe de vuelta su propio razonamiento junto con el resultado. Un mensaje nuevo tuyo empieza sin el razonamiento anterior. Esto es lo que Google pide para Gemma 4 (*los razonamientos no deben eliminarse entre las llamadas a funciones*, pero sí entre turnos). |
| **Siempre** | También con las respuestas anteriores que tienen razonamiento, allí donde el chat lo conserva (el asistente de trama del Arc Outline lo hace). Un servidor cuya plantilla descarta por sí sola el razonamiento antiguo, como la de Gemma 4, lo ignora. |

Se aplica al bucle de herramientas (el asistente de trama y los generadores que usan herramientas) y a los agentes: un agente recibe de vuelta el razonamiento de
sus rondas anteriores mientras continúan las llamadas a herramientas de un mismo turno (el razonamiento se conserva con el mensaje en la
consola, no en el mensaje almacenado). El servidor tiene que aceptar el campo: llama.cpp lo hace (lee
`reasoning_content`, no `reasoning`), también detrás de LiteLLM; un proveedor que rechaza los campos de mensaje desconocidos falla, y en ese caso
déjalo en *Ninguno*.

![Razonamiento de una parte generada](../images/reasoning-view.png)

El razonamiento cuenta como parte de la respuesta: asigna a los modelos de razonamiento un **Máximo de tokens de respuesta** mayor, o el texto puede quedar
cortado tras un razonamiento largo.

<a id="token-counting"></a>

## Recuento de tokens

Marginalia cuenta los tokens para decidir cuánto de la historia cabe en el prompt. Se lo pide al proveedor cuando puede,
y prueba estos métodos en orden:

1. el endpoint de recuento de tokens de OpenAI (`/v1/responses/input_tokens`),
2. el endpoint `/tokenize` de llama.cpp,
3. el endpoint `/tokenize` de LiteLLM,
4. el endpoint `/v1/messages/count_tokens` de LiteLLM (para los modelos de Anthropic),
5. una estimación local con el tokenizador de OpenAI.

A partir de entonces se usa el primer método que funcione. La estimación local se acerca mucho en la mayoría de los modelos, pero no es exacta, lo que
es otra razón para mantener **Tamaño máximo del contexto** un poco por debajo del límite real. Los proveedores del tipo *Extensión* cuentan
como indique su extensión; los de [Google Gemini](extensions/google-genai.md) y [Anthropic Claude](extensions/anthropic.md) piden al proveedor que cuente.

<a id="prompt-cache"></a>

## Caché de prompts

Cada solicitud que Marginalia hace para un tipo de trabajo (una parte nueva, una anotación, una nueva redacción, un resumen...) lleva la cabecera
`X-Session-ID`, un hash que es el mismo para el mismo usuario y el mismo tipo. Un servidor o proxy que mantenga una caché de prompts puede usarlo
para encontrar la caché de la solicitud anterior de ese tipo. Un servidor que no lo conozca lo ignora. Consulta
[Caché de prompts e identificador de sesión](prompt-cache.md), con un ejemplo de un slot de llama.cpp guardado en disco.

<a id="shared-providers"></a>

## Proveedores compartidos

En una instalación con varios usuarios, un administrador puede **compartir** un proveedor: marca **Compartido con todos los usuarios** en
el cuadro de diálogo del proveedor (la casilla solo aparece para los administradores). A partir de entonces, cada usuario lo encuentra en la lista **Modelo**
de sus libros y en su pestaña **Proveedores de inferencia**, marcado como *Compartido* **Sí**. Pueden usarlo, pero no pueden
abrirlo, ver su dirección ni su clave de API, modificarlo ni eliminarlo; solo su propietario puede hacerlo. Los libros, las copias de seguridad y las restauraciones que hacen referencia a
un proveedor compartido siguen funcionando para todos los que pueden verlo.

![Un proveedor compartido en la pestaña Proveedores de inferencia de un usuario normal](../images/provider-shared-user.png)

Compartir un proveedor permite a los demás usuarios gastar la cuota que el propietario tiene en el servicio. Para impedir que los usuarios añadan sus
propios proveedores, de modo que solo puedan usar los compartidos, consulta
[Usuarios y proveedores](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Límites de los proveedores compartidos

Un administrador puede limitar lo que cada usuario puede hacer con un proveedor compartido. En la pestaña **Proveedores de inferencia**, el
administrador propietario de un proveedor compartido tiene en su fila un botón **Límites** (un usuario con un candado), que abre una tabla con
los límites establecidos. **Añadir límite** crea uno nuevo: elige el usuario y un tipo de límite.

![Los límites de un proveedor compartido](../images/provider-limits.png)

| Tipo de límite | Significado |
|---|---|
| Unlimited | Sin límite (lo mismo que no tener ninguno). |
| Token limit | El usuario puede usar hasta el número indicado de tokens por periodo. |
| Not available | El usuario no puede usar el proveedor; todo lo que intente enviarle una petición falla. |

Un **token limit** tiene un **reset** (diario, semanal a partir del lunes o mensual; periodos naturales en la zona horaria del
servidor) y tres límites que pueden dejarse vacíos cada uno para que no haya límite: los tokens **enviados**, los tokens **generados** y
ambos juntos (**en total**). El primero que se alcance detiene al usuario hasta el siguiente restablecimiento. Si se establecen los tres, la suma
del límite de enviados y el de generados no debe ser inferior al total (en ese caso el total nunca podría alcanzarse); de lo contrario, el cuadro de diálogo
se niega a guardar. Por ejemplo, un total de 100,000 con 100,000 enviados y 20,000 generados es válido; un total de 100,000 con
20,000 enviados y 10,000 generados no lo es.

![Añadir un límite](../images/provider-limit-edit.png)

Nada se restablece mediante un temporizador: los tokens usados vuelven a empezar desde cero cuando el usuario usa el proveedor (o consulta sus límites)
por primera vez en un nuevo periodo. El tamaño de una petición se conoce antes de enviarla, así que se rechaza una petición cuyo prompt haría
que el usuario superara el límite de **enviados** o **en total** (el prompt se mide con la estimación propia de Marginalia,
que puede diferir un poco del recuento del servicio). Los tokens **generados** no se conocen de antemano: se cuentan
cuando termina la petición, por lo que el usuario solo se detiene una vez alcanzado el límite y la última respuesta puede sobrepasarlo. Los usuarios
sin un límite en la tabla no tienen restricciones.

Para evitar que los tokens generados sobrepasen el límite, marca **Hard limit** (solo disponible con un límite de tokens generados).
Cada petición reserva espacio para la respuesta más grande que permite (el **Max Response Size** del proveedor, o el del
protocolo si es menor), y con un límite estricto se rechaza cuando esa reserva no cabe en lo que queda del límite de
generados. Así, un límite estricto inferior al tamaño de respuesta del proveedor rechaza todas las peticiones; la tabla y la
información del usuario muestran *estricto* junto a ese tipo de límite. El límite estricto solo cubre los tokens generados; la última respuesta aún puede
sobrepasar el límite **en total**.

Cada usuario ve los proveedores compartidos en su pestaña como filas de solo lectura. El botón **info** (el círculo con una *i*) de un
proveedor compartido muestra su propio límite: lo que ha usado en este periodo, los límites y cuándo se restablecen. Cuando se alcanza un
límite, el editor de historias, los resúmenes y las extensiones muestran un error en lugar de enviar la petición.

![Los límites que ve un usuario, con lo usado en este periodo](../images/provider-limit-info.png)

<a id="usage"></a>

## Uso

La pestaña **Proveedores de inferencia** muestra, para cada proveedor, los **Tokens enviados** (el prompt, «prefill») y los **Tokens generados** (la
respuesta, razonamiento incluido) que has usado con él, sumados entre todos tus libros, resúmenes y extensiones. Un proveedor
compartido lleva un recuento propio para cada usuario, así que solo ves tu parte.

Los administradores disponen además en la pestaña de un botón **Uso por usuario**, que abre una tabla con lo que cada usuario ha usado de cada
proveedor (tokens enviados, tokens generados, peticiones y la hora de la última).

![Uso por usuario](../images/provider-usage.png)

Las cifras son las que comunica el servicio. Un servicio que no las comunique (o una petición que detengas a la mitad)
se cuenta con la estimación local descrita en [Recuento de tokens](#token-counting), así que esas cifras son aproximadas.
Una petición que falla antes de que llegue ningún texto no se cuenta. A menos que un administrador te haya fijado un
[límite](#limits-of-shared-providers) en un proveedor compartido, los recuentos son meramente informativos.

!!!
Marginalia pide al servicio que comunique los recuentos de tokens (`stream_options` con `include_usage`). Para cambiar esto en un
proveedor, pon tu propio `stream_options` en sus **Parámetros adicionales**, por ejemplo
`{"stream_options": {"include_usage": false}}`: sustituye lo que envía Marginalia y se usa la estimación local.
!!!

<a id="using-a-provider-in-a-book"></a>

## Usar un proveedor en un libro

Cada libro tiene su modelo en el campo **Modelo** de su pestaña **Información**. Para usar un proveedor en todos los libros nuevos, selecciónalo
como **Modelo predeterminado** en la pestaña **Ajustes**. Cambiar el proveedor de un libro tiene efecto a partir de la siguiente parte
generada; las partes escritas antes se quedan como están.

<a id="troubleshooting"></a>

## Solución de problemas

| Problema | Qué comprobar |
|---|---|
| *Failed to download model list* | Que la URL termine en `/v1`, la clave de API y que el servidor esté en marcha y sea accesible desde Marginalia. Escribe el ID del modelo si el servicio no tiene lista de modelos. |
| *The provider did not answer in time.* | Aumenta **Tiempo de espera (segundos)** en el proveedor; los modelos de razonamiento pueden necesitar minutos. |
| *The provider is limiting requests.* | Espera o aumenta **Reintentos**. |
| *Al libro le falta el modelo.* | El libro no tiene proveedor. Selecciona uno en **Información → Modelo**. |
| *El límite de contexto no es suficiente.* | El prompt, sin nada de historia, no cabe en el contexto menos los tokens de respuesta. Aumenta **Tamaño máximo del contexto** (o **Máximo de tokens de contexto** del protocolo), reduce **Máximo de tokens de respuesta** o acorta las plantillas y las entradas del lorebook. |
| El texto se corta a la mitad | **Máximo de tokens de respuesta** (o **Máximo de tokens de respuesta** del protocolo) es demasiado bajo, sobre todo en los modelos de razonamiento. |
| Errores de la API con el razonamiento activado | La API no admite `reasoning_effort`. Desactiva **Activar el razonamiento**. |
