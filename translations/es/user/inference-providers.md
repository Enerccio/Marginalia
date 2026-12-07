---
label: Proveedores de inferencia
order: 980
icon: server
---

# Proveedores de inferencia

Un proveedor de inferencia es una conexión con un modelo: la dirección de la API, la clave de API, el modelo y sus límites. Cada
libro usa un proveedor. Puedes tener tantos como quieras, por ejemplo un modelo grande en la nube para la historia y uno
pequeño en local para hacer experimentos, y cambiar el proveedor de un libro en cualquier momento.

Los proveedores pertenecen a tu cuenta. Los demás usuarios no los ven, ni tampoco sus claves de API. Las claves de API se guardan cifradas (consulta
[La carpeta de datos](administration/index.md#the-data-folder)).

Para añadir un proveedor se necesita el permiso **Create own models**, que te concede un administrador (los administradores
lo tienen siempre, consulta [Permisos](administration/permissions.md)). Sin él solo puedes usar los proveedores que los
administradores [comparten](#shared-providers) contigo; el botón **Add Inference Provider** no se muestra.

![La pestaña de proveedores de inferencia](../images/inference-providers-list.png)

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
La versión Docker de Marginalia también usa el puerto 8080. Si ejecutas llama.cpp en la misma máquina, inícialo en otro
puerto (`llama-server --port 8081`).
!!!

!!!
Con la [versión Docker](getting-started/docker-server.md), `localhost` se refiere al contenedor de Marginalia. Usa
`http://host.docker.internal:<port>/v1` para un servidor de modelos en la misma máquina, consulta
[Modelos en la misma máquina](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Añadir un proveedor

Abre la pestaña **Inference Providers** y haz clic en **Add Inference Provider**. Los proveedores existentes se editan con el botón del lápiz y se eliminan con el botón de la papelera. El botón de clonar (dos hojas) crea una copia de un proveedor con un nombre que tú confirmas (el del original seguido de *(Copy)*): la copia tiene la misma dirección, modelo, **API key** (o los ajustes de la extensión), razonamiento, límites de tokens y parámetros, así que para tener un segundo modelo en el mismo servicio basta un nombre y un clic.
La copia no está compartida y no tiene límites ni consumo propios. Solo puedes clonar tus propios proveedores (no uno compartido por un administrador, cuya clave no debes ver) y solo cuando tienes permiso para crear proveedores.

En la parte superior del diálogo:

| Campo | |
|---|---|
| **Name** | El nombre que le das al proveedor, y que se muestra al elegir un modelo para un libro. Incluye el modelo, p. ej. `OpenRouter - Claude Sonnet`. |
| **Type** | El tipo de API: **OpenAI Compatible**, o **Extension** para un proveedor que aporta una [extensión](extensions/index.md) (solo se ofrece mientras haya cargada una extensión así, p. ej. [Google Gemini](extensions/google-genai.md) o [Anthropic Claude](extensions/anthropic.md)). El tipo no se puede cambiar una vez creado el proveedor. |
| **Provider** | Solo para el tipo **Extension**: de qué extensión es este proveedor. Sus propios ajustes aparecen en la pestaña *Per Type Settings*. |

<a id="per-type-settings"></a>

### Pestaña Per Type Settings

![Per Type Settings con la lista de modelos cargada](../images/inference-provider.png)

La pestaña es más alta que el diálogo y tiene desplazamiento. Los campos inferiores:

![Tiempo de espera, reintentos, parámetros adicionales y Test Connection](../images/inference-provider-2.png)

| Campo | |
|---|---|
| **OpenAI URL (ends with /v1)** | La dirección base de la API, consulta [la tabla de arriba](#supported-apis). Sin `/chat/completions`. |
| **Api Key** | La clave del servicio. Un servidor local normalmente no la comprueba: deja el campo vacío y Marginalia enviará el valor de relleno `none`. |
| **Model** | El modelo que se va a usar. Haz clic en **Refresh** para cargar la lista de modelos desde la API, o escribe tú mismo el ID del modelo (p. ej. `anthropic/claude-sonnet-4.5` en OpenRouter). |
| **Timeout (seconds)** | Cuánto tiempo se espera a que la API responda, y a que llegue más texto una vez que ha empezado a escribir. El valor predeterminado es 300. Los modelos con razonamiento pueden necesitar minutos antes del primer texto; una petición que no recibe nada durante este tiempo falla con un mensaje de tiempo de espera agotado (el pensamiento de un modelo cuenta como texto, así que no se corta a un modelo que sigue pensando). Un cambio se aplica a partir de la siguiente petición, también en el caso de un agente que esté trabajando. |
| **Retries** | Cuántas veces se repite una petición cuando la API responde con un límite de frecuencia (429) o un error del servidor (5xx), o cuando no se puede contactar con ella. La espera entre intentos va aumentando, y se respeta la cabecera `Retry-After` de la API. El valor predeterminado es 2; 0 desactiva los reintentos. Solo se reintenta el inicio de una petición, el texto que ya ha llegado nunca se escribe dos veces. Las [anotaciones](books/annotations.md), el [Knowledge Tracker](extensions/knowledge-tracker.md) y el [State Tracker](extensions/state-tracker.md) también vuelven a preguntar, el mismo número de veces, cuando la respuesta del modelo ha llegado pero no se puede leer (un JSON roto). |
| **Tokenizer** | Cómo cuenta Marginalia los tokens de los textos para este proveedor. **Automatic** (el predeterminado) prueba uno tras otro los endpoints de tokenización del servidor (OpenAI, llama.cpp, LiteLLM) y usa el primero que responda, o una estimación local si ninguno lo hace. Elige uno para usar solo ese, o **LOCAL_TOKKIT** para la estimación local, que nunca llama al servidor (útil cuando contar haría que el servidor cargara otro modelo). Un modelo con **GPU lock** se cuenta automáticamente con la estimación local mientras la GPU tiene cargada otra cosa, de modo que el recuento nunca lo carga fuera de su turno en la GPU. Aquí también aparecen los tokenizadores de plugins; reciben la dirección, el modelo y el texto, nunca la clave de la API, y solo cuando tú los eliges. **Test tokenizer** cuenta un texto de muestra con lo que probaría el proveedor y muestra qué respondió cada uno. Cuando creas un proveedor, se preselecciona un tokenizador de plugin que encaje con la dirección hasta que elijas tú. |
| **Send the thinking back** | Si el modelo recibe de vuelta su propio pensamiento en la siguiente petición, consulta [Send the thinking back](#send-the-thinking-back). Solo para proveedores compatibles con OpenAI: los proveedores de Anthropic y Google envían por sí mismos lo que sus API necesitan. |
| **Additional Parameters** | Un objeto JSON con campos extra para cada petición a este proveedor, p. ej. `{"top_k": 40, "min_p": 0.05}` para un servidor local, o `{"provider": {"order": ["anthropic"]}}` para OpenRouter. Un campo definido aquí prevalece sobre el mismo ajuste del [protocolo](protocols.md) (p. ej. `temperature`) o sobre el límite de respuesta (`max_completion_tokens`). Debe ser un objeto JSON válido o quedar vacío. |

Cuando editas un proveedor existente, la clave de la API no se vuelve a mostrar. Se conserva tal cual a menos que hagas clic en **Reset Api Key** e introduzcas una nueva.

**Refresh** pide a la API su lista de modelos (`/v1/models`) con la URL y la clave del formulario. Si falla con *Failed to download model list*, comprueba la URL (debe terminar en `/v1`), la clave y que el servidor esté en marcha.
Algunos servicios no ofrecen una lista de modelos; en ese caso, escribe el ID del modelo.

**Test Connection** comprueba los valores del formulario sin guardarlos: pide a la API su lista de modelos y después una respuesta de un solo token al **Model** seleccionado, sin reintentos. Un mensaje de éxito significa que la URL, la clave y el modelo funcionan juntos. Un fallo indica la causa (consulta [Mensajes de error](#error-messages)). Algunos servicios no tienen lista de modelos; en ese caso, a la prueba le basta con la respuesta de un token.

<a id="general-settings"></a>

### Pestaña General Settings

![General Settings de un proveedor de inferencia](../images/inference-provider-general.png)

| Campo | |
|---|---|
| **Max Context Size** | Obligatorio. Cuántos tokens acepta el modelo en total, sumando prompt y respuesta. |
| **Max Response Tokens** | Obligatorio. La respuesta más larga que puede escribir el modelo. Se envía a la API como `max_completion_tokens`, y esta parte del contexto se reserva para la respuesta. Debe ser menor que *Max Context Size*. |
| **Connections** | Cuántas peticiones pueden estar en curso hacia este modelo a la vez: todas ellas, de cualquier usuario y de cualquier tipo (tu generación, una consulta paralela, una traducción, una anotación, [agentes](agents.md#one-model-several-agents), plugins). Las demás esperan su turno, en el orden en que llegaron; una generación que tiene que esperar muestra *Waiting for the model: N requests before this one*, y **Stop** la saca de la cola. **1** (el predeterminado) para un servidor local con un solo slot (una GPU); un modelo en la nube que atiende varias peticiones a la vez puede tener más, de modo que una consulta paralela pueda ejecutarse junto a una generación. |
| **GPU lock** | Solo cuando el administrador ha configurado [GPUs](administration/gpus.md): el bloqueo de la GPU en la que se ejecuta este modelo, cuando la tarjeta se comparte con otros modelos o con servidores de imagen y voz. En ese caso, cada petición espera su turno en la GPU (contada junto con las peticiones anteriores) y, cuando la GPU tiene cargada otra cosa, primero la libera y carga este modelo siguiendo los pasos del bloqueo. Vacío: sin bloqueo. |
| **Multimodal (accepts images)** | El modelo entiende imágenes, así que las [imágenes de las entradas del lorebook](lorebooks/lorebooks.md#editing-in-full-screen) que usa un turno se envían junto con su texto. Desactivado por defecto: actívalo solo para un modelo que acepte imágenes; un modelo sin visión rechaza la petición y el turno falla. Las imágenes de las entradas del bloque de lore van en un mensaje propio justo después del prompt de sistema (con una respuesta breve del modelo), y las demás con tu prompt. |
| **Image placement** | (con *Multimodal*) Dónde van las imágenes. *In the system message* (solo compatible con OpenAI): las imágenes del bloque de lore van en el propio mensaje de sistema, junto al texto del lore; solo para un servidor y una plantilla de chat que admitan imágenes ahí; la mayoría no lo hace y la petición falla. *Before the text of the user message*: cada imagen va antes del texto de su mensaje, como lo quiere Gemma 4. *After the text of the user message* (la predeterminada): después de él. El audio y los archivos siempre van después del texto. |
| **Function definitions** | Dónde lee el modelo las funciones que puede llamar (en [agentes](agents.md), consultas paralelas y plugins que ofrecen funciones). *In the system message* (la predeterminada): solo como las herramientas de la petición, que la plantilla de chat del modelo coloca en el turno de sistema. *Before* / *After the text of the user message*: además, se escriben al principio o al final del último mensaje del usuario. Las herramientas se envían siempre también, ya que el servidor las necesita para reconocer una llamada. |
| **Function call rule**, **Rule placement** | Una regla que se añade a cada petición que ofrece funciones, para modelos que escriben una llamada como texto en su respuesta en lugar de hacerla, o que dejan de hacer llamadas. Por ejemplo: *Actúas únicamente mediante llamadas a funciones. Nunca escribas una llamada como texto en tu respuesta; para usar una función, llámala.* La ubicación indica dónde va: en el mensaje de sistema, o al principio o al final del último mensaje del usuario (la predeterminada); Gemma 4 la sigue mucho mejor en el mensaje del usuario. Vacío: sin regla. |
| **Merge subsequent roles** | Antes de enviar una petición, los mensajes consecutivos del mismo rol (usuario, usuario, usuario) se unen en un solo mensaje, separados por una línea en blanco. Úsalo con un servidor llama.cpp y un modelo con atención de ventana deslizante (Gemma) cuando un plugin inserte un bloque como mensaje de usuario justo antes de tu último mensaje (por ejemplo, el Knowledge Tracker o el State Tracker): el bloque pasa a ser el principio del último mensaje del usuario, donde llama.cpp guarda un punto de control del prompt, de modo que la historia anterior sigue en caché y solo se vuelve a leer el final. Las llamadas a funciones y sus resultados nunca se unen, ni tampoco dos mensajes que tengan ambos imágenes. |
| **Needs Jailbreak**, **Jailbreak Prompt** | Un prompt adicional para modelos que se niegan a escribir cierto contenido. Cuando está marcado, el prompt de jailbreak se coloca al principio de todo el prompt. |
| **Enable Reasoning**, **Reasoning Effort** | Para modelos con razonamiento («pensamiento»), consulta [Modelos con razonamiento](#reasoning-models). |

Marginalia reserva **Max Response Tokens** del contexto para la respuesta y llena el resto con el prompt: las plantillas, las entradas del [lorebook](lorebooks/index.md) y los [resúmenes](books/summaries.md) entran en el recuento, y las partes más antiguas de la historia que no caben se dejan fuera. Con un contexto de 32 000 tokens y respuestas de hasta 2 000 tokens, el prompt dispone de 30 000 tokens.

Toma el valor de **Max Context Size** de la documentación del servicio y ponlo un poco más bajo: el recuento de tokens no siempre es exacto, y una petición que supera el límite real falla. Un [protocolo](protocols.md) puede reducir ambos límites para algunos libros, pero no aumentarlos.
<a id="error-messages"></a>

## Mensajes de error

Cuando la API rechaza una solicitud, Marginalia indica qué hay que corregir en lugar de mostrar un error interno, seguido de lo que dijo la propia API:

![Un error del proveedor mostrado al usuario](../images/error-dialog.png)

| Mensaje | Causa |
|---|---|
| *The provider rejected the API key.* | **Api Key** incorrecta, caducada o ausente. |
| *The API key is not allowed to use this model or endpoint.* | La clave es válida, pero no tiene acceso al modelo. |
| *The provider does not know the configured model.* | **Model** incorrecto; usa **Refresh** para ver los nombres que conoce la API. |
| *Nothing was found at the configured URL.* | **OpenAI URL** incorrecta; normalmente termina en `/v1`. |
| *The prompt does not fit into the context of the model.* | **Max Context Size** es mayor que lo que el modelo acepta en realidad. Redúcelo. |
| *The provider is limiting requests.* | Límite de frecuencia o cuota agotada, incluso después de los reintentos. |
| *The provider failed to process the request.* | El servicio tiene un problema (5xx), incluso después de los reintentos. |
| *The provider did not answer in time.* | Aumenta **Timeout (seconds)** o revisa el servidor. |
| *Cannot connect to the provider.* | El servidor no está en marcha o Marginalia no puede acceder a él, o la URL tiene una errata. |
| *The provider rejected the request.* | Otro tipo de rechazo, a menudo un campo no admitido en **Additional Parameters** o un razonamiento que el modelo no admite. |

<a id="warning-before-sending"></a>

## Aviso antes de enviar

Marginalia llena el contexto solo hasta **Max Context Size** menos **Max Response Tokens**. Si el prompt terminado sigue siendo más grande que eso (por ejemplo, porque una extensión añadió texto o el recuento de tokens no era exacto), un aviso muestra los tamaños estimados antes de enviar la solicitud. La solicitud se envía de todos modos; la API puede rechazarla o recortar el prompt.

![El aviso sobre un prompt que quizá no quepa](../images/context-warning.png)

<a id="reasoning-models"></a>

## Modelos de razonamiento

Los modelos de razonamiento piensan antes de responder. Con **Enable Reasoning** marcado, Marginalia envía a la API el **Reasoning Effort** elegido (*None*, *Low*, *Medium* o *High*) como `reasoning_effort`. Más esfuerzo suele significar un texto mejor planificado, pero respuestas más lentas y más caras. No todas las API admiten este parámetro; si las solicitudes fallan con el razonamiento activado, desactívalo.

Algunos modelos aceptan otros valores: la plantilla de chat de un modelo local puede querer `xhigh` o `off` y rechazar `medium`. Elige *Custom* y escribe el valor en **Custom Reasoning Effort**; se envía exactamente como lo escribas (no se envía nada mientras el campo esté vacío). Los proveedores de las extensiones (Anthropic, Google Gen AI, Grok) no usan este texto y dejan que el modelo piense con su configuración predeterminada.

Cuando el modelo devuelve su razonamiento (como `reasoning_content` o `reasoning`, según el servidor), se muestra encima de la parte generada, en **View Reasoning**. El razonamiento no forma parte de la historia y no se devuelve al modelo, a menos que configures **Send the thinking back** (más abajo).

<a id="send-the-thinking-back"></a>

### Devolver el razonamiento al modelo

**Send the thinking back** (en *Per Type Settings* de un proveedor compatible con OpenAI) indica si el razonamiento del modelo se le devuelve, como el `reasoning_content` de su mensaje anterior, en la siguiente solicitud:

| Valor | |
|---|---|
| **None** (predeterminado) | Nunca. Es lo adecuado para la mayoría de los modelos y servidores, y para las API que rechazan un campo desconocido. |
| **Between tool calls** | Solo mientras continúan las llamadas a herramientas de una misma respuesta: el modelo que llamó a una herramienta recibe de vuelta su propio razonamiento junto con el resultado. Un mensaje nuevo tuyo empieza sin el razonamiento anterior. Es lo que pide Google para Gemma 4 (*los pensamientos no deben eliminarse entre las llamadas a funciones*, pero sí entre turnos). |
| **Always** | También con las respuestas anteriores que tengan razonamiento, cuando el chat lo conserva (el asistente de trama del Arc Outline lo hace). Un servidor cuya plantilla descarta por sí sola el razonamiento antiguo, como la de Gemma 4, lo ignora. |

Se aplica al bucle de herramientas (el asistente de trama, los generadores que usan herramientas) y a los agentes: un agente recibe de vuelta el razonamiento de sus rondas anteriores mientras continúan las llamadas a herramientas de un mismo turno (el razonamiento se conserva con el mensaje en la consola, no en el mensaje almacenado). El servidor tiene que aceptar el campo: llama.cpp lo hace (lee `reasoning_content`, no `reasoning`), también detrás de LiteLLM; un proveedor que rechace campos de mensaje desconocidos dará error, así que en ese caso déjalo en *None*.

![Razonamiento de una parte generada](../images/reasoning-view.png)

El razonamiento cuenta como parte de la respuesta: asigna a los modelos de razonamiento un **Max Response Tokens** mayor, o el texto puede quedar cortado después de un razonamiento largo.

<a id="token-counting"></a>

## Recuento de tokens

Marginalia cuenta tokens para decidir qué parte de la historia cabe en el prompt. Cuando puede, se lo pregunta al proveedor, y prueba estos métodos en orden:

1. el endpoint de recuento de tokens de OpenAI (`/v1/responses/input_tokens`),
2. el endpoint `/tokenize` de llama.cpp,
3. el endpoint `/tokenize` de LiteLLM,
4. el endpoint `/v1/messages/count_tokens` de LiteLLM (para los modelos de Anthropic),
5. una estimación local con el tokenizador de OpenAI.

A partir de entonces se usa el primer método que funcione. La estimación local se acerca bastante en la mayoría de los modelos, pero no es exacta, lo que es otra razón para mantener **Max Context Size** un poco por debajo del límite real. Los proveedores de tipo *Extension* cuentan como indique su extensión; los de [Google Gemini](extensions/google-genai.md) y [Anthropic Claude](extensions/anthropic.md) piden al proveedor que haga el recuento.

<a id="prompt-cache"></a>

## Caché de prompts

Cada solicitud que Marginalia hace para un tipo de trabajo (una parte nueva, una anotación, una reescritura, un resumen...) lleva la cabecera `X-Session-ID`, un hash que es el mismo para el mismo usuario y tipo de trabajo. Un servidor o proxy que mantenga una caché de prompts puede usarlo para encontrar la caché de la solicitud anterior de ese tipo. Un servidor que no lo conozca lo ignora. Consulta [Caché de prompts e identificador de sesión](prompt-cache.md), con un ejemplo para un slot de llama.cpp guardado en disco.

<a id="shared-providers"></a>

## Proveedores compartidos

En una instalación con varios usuarios, un administrador puede **compartir** un proveedor: marca **Shared with all users** en el cuadro de diálogo del proveedor (la casilla solo aparece para los administradores). A partir de ese momento, todos los usuarios lo encuentran en la lista **Model** de sus libros y en su pestaña **Inference Providers**, marcado como *Shared* **Yes**. Pueden usarlo, pero no pueden abrirlo, ver su dirección ni su clave de API, modificarlo o eliminarlo; solo su propietario puede hacerlo. Los libros, las copias de seguridad y las restauraciones que hacen referencia a un proveedor compartido siguen funcionando para todos los que pueden verlo.

![Un proveedor compartido en la pestaña Inference Providers de un usuario normal](../images/provider-shared-user.png)

Compartir un proveedor permite a los demás usuarios gastar la cuota que el propietario tiene en el servicio. Para impedir que los usuarios añadan proveedores propios, de modo que solo puedan usar los compartidos, consulta [Usuarios y proveedores](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Límites de los proveedores compartidos

Un administrador puede limitar lo que cada usuario puede hacer con un proveedor compartido. En la pestaña **Inference Providers**, el administrador propietario de un proveedor compartido tiene en su fila un botón **Limits** (un usuario con un candado), que abre una tabla con los límites establecidos. **Add limit** crea uno nuevo: elige el usuario y un tipo de límite.

![Los límites de un proveedor compartido](../images/provider-limits.png)

| Tipo de límite | Significado |
|---|---|
| Unlimited | Sin límite (lo mismo que no tener ninguno). |
| Token limit | El usuario puede usar hasta el número de tokens indicado por periodo. |
| Not available | El usuario no puede usar el proveedor; cualquier cosa que le fuera a enviar una petición falla. |

Un **límite de tokens** tiene un **reinicio** (diario, semanal desde el lunes o mensual; periodos naturales en la zona horaria del servidor) y tres límites, cada uno de los cuales puede dejarse vacío para no limitar: los tokens **enviados**, los tokens **generados** y ambos juntos (**en total**). El primero que se alcance detiene al usuario hasta el siguiente reinicio. Si se establecen los tres, la suma del límite de enviados y el de generados no debe ser inferior al total (en ese caso el total nunca podría alcanzarse); de lo contrario, el cuadro de diálogo no permite guardar. Por ejemplo, un total de 100,000 con 100,000 enviados y 20,000 generados es correcto, pero un total de 100,000 con 20,000 enviados y 10,000 generados no lo es.

![Añadir un límite](../images/provider-limit-edit.png)

Nada se reinicia mediante un temporizador: los tokens usados empiezan desde cero cuando el usuario usa el proveedor (o consulta sus límites) por primera vez en un periodo nuevo. El tamaño de una petición se conoce antes de enviarla, así que se rechaza toda petición cuyo prompt haría que el usuario superase el límite de **enviados** o el límite **en total** (el prompt se mide con la estimación propia de Marginalia, que puede diferir un poco del recuento del servicio). Los tokens **generados** no se conocen de antemano: se cuentan cuando termina la petición, de modo que el usuario solo se detiene una vez alcanzado el límite, y la última respuesta puede sobrepasarlo. Los usuarios sin un límite en la tabla no tienen restricciones.

Para evitar que los tokens generados sobrepasen el límite, marca **Hard limit** (solo disponible con un límite de tokens generados). Una petición reserva espacio para la respuesta más grande que permite (el **Max Response Size** del proveedor, o el del protocolo si es menor), y con un límite estricto se rechaza cuando esa reserva no cabe en lo que queda del límite de generados. Por tanto, un límite estricto inferior al tamaño de respuesta del proveedor rechaza todas las peticiones; la tabla y la información del usuario muestran *hard* junto a un límite de este tipo. El límite estricto solo cubre los tokens generados; la última respuesta todavía puede sobrepasar el límite **en total**.

Todos los usuarios ven los proveedores compartidos en su pestaña como filas de solo lectura. El botón de **información** (el círculo con una *i*) de un proveedor compartido muestra su propio límite: lo que han usado en este periodo, los límites y cuándo se reinician. Cuando se alcanza un límite, el editor de historias, los resúmenes y las extensiones muestran un error en lugar de enviar la petición.

![Los límites que ve un usuario, con lo usado en este periodo](../images/provider-limit-info.png)

<a id="usage"></a>

## Consumo

La pestaña **Inference Providers** muestra, para cada proveedor, los **Tokens sent** (el prompt, o «prefill») y los **Tokens generated** (la respuesta, razonamiento incluido) que has usado con él, sumados entre todos tus libros, resúmenes y extensiones. Un proveedor compartido tiene un recuento propio para cada usuario, así que solo ves tu parte.

Los administradores disponen además en la pestaña de un botón **Usage per user**, que abre una tabla con lo que cada usuario ha usado de cada proveedor (tokens enviados, tokens generados, peticiones y la hora de la última).

![Consumo por usuario](../images/provider-usage.png)

Las cifras son las que comunica el servicio. Cuando un servicio no las comunica (o cuando detienes una petición a medias), se cuenta con la estimación local descrita en [Recuento de tokens](#token-counting), por lo que esas cifras son aproximadas. Una petición que falla antes de que llegue ningún texto no se cuenta. A menos que un administrador te haya fijado un [límite](#limits-of-shared-providers) en un proveedor compartido, los recuentos son meramente informativos.

!!!
Marginalia pide al servicio que comunique los recuentos de tokens (`stream_options` con `include_usage`). Para cambiarlo en un proveedor, pon tu propio `stream_options` en sus **Additional Parameters**, por ejemplo `{"stream_options": {"include_usage": false}}`: sustituye lo que envía Marginalia, y se usa la estimación local.
!!!

<a id="using-a-provider-in-a-book"></a>

## Usar un proveedor en un libro

Cada libro tiene su modelo en el campo **Model** de su pestaña **About**. Para usar un proveedor en todos los libros nuevos, selecciónalo como **Default Model** en la pestaña **Settings**. Cambiar el proveedor de un libro surte efecto a partir de la siguiente parte generada; las partes escritas antes se quedan como están.

<a id="troubleshooting"></a>

## Solución de problemas

| Problema | Qué comprobar |
|---|---|
| *Failed to download model list* | Que la URL termine en `/v1`, la clave de API, y que el servidor esté en marcha y sea accesible desde Marginalia. Escribe el ID del modelo si el servicio no tiene lista de modelos. |
| *The provider did not answer in time.* | Aumenta el **Timeout (seconds)** del proveedor; los modelos de razonamiento pueden necesitar minutos. |
| *The provider is limiting requests.* | Espera, o aumenta **Retries**. |
| *Book is missing model.* | El libro no tiene proveedor. Selecciona uno en **About → Model**. |
| *Contextual limit not sufficient.* | El prompt, sin nada de la historia, no cabe en el contexto menos los tokens de respuesta. Aumenta **Max Context Size** (o **Max Context Tokens** del protocolo), reduce **Max Response Tokens**, o acorta las plantillas y las entradas del lorebook. |
| El texto se corta a la mitad | **Max Response Tokens** (o **Max Reply Tokens** del protocolo) es demasiado bajo, sobre todo para los modelos de razonamiento. |
| Errores de la API con el razonamiento activado | La API no admite `reasoning_effort`. Desactiva **Enable Reasoning**. |
