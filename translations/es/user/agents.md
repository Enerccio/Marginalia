---
label: Agentes (experimental)
order: 958
icon: cpu
---

# Agentes (experimental)

!!!warning Experimental
Los agentes son una novedad de la versión 1.4.0 y se han usado poco con modelos reales. Cabe esperar asperezas: llamadas a herramientas que un modelo débil hace mal,
ejecuciones que cuestan más tokens de lo que creías, una pantalla de revisión que da más trabajo del que debería y un comportamiento que cambia
de una versión a otra. Tu libro está protegido (el agente trabaja sobre una copia, el resultado se revisa y se hace una copia de seguridad antes de
aplicarlo), pero **guarda tu propia copia de seguridad de un libro antes de incorporar el resultado de un agente**, fija un presupuesto de tokens y vigila las
primeras ejecuciones en la [consola](#the-console). Se agradecen los informes de lo que haya fallado.
!!!

Un **agente** es un modelo que trabaja por su cuenta en uno de tus libros, durante mucho tiempo, usando como herramientas los [comandos](commands/index.md)
que le permitas: puede leer la historia, contrastarla con el lorebook e informarte. En la pestaña **Agentes de libros** es
donde los creas, decides qué puede hacer cada uno, inicias y detienes sus ejecuciones, hablas con ellos en la [consola](#the-console) y los clonas.
La pestaña **Agentes de lorebooks** es lo mismo para los agentes que trabajan en un lorebook en lugar de en un libro; consulta [Agentes de lorebooks](#lorebook-agents).

**Iniciar** pone en marcha al agente: trabaja en segundo plano, ronda a ronda, llamando a los comandos que le has permitido y a sus propias herramientas de archivos, hasta que
termina, te pregunta algo, alcanza un límite o tú lo pausas o lo detienes (consulta [Una ejecución](#a-run)). Trabaja sobre una [copia](#the-working-copy) oculta del
libro, así que tu libro no se toca mientras trabaja (el libro en sí está [bloqueado](#the-book-is-locked)); cuando termina,
[revisas su resultado](#reviewing-the-result) e incorporas lo que quieras.

Las pestañas solo aparecen si un administrador te ha concedido el [permiso](administration/permissions.md) **Agentes** (los administradores siempre
lo tienen, pero los límites son los mismos para todos: los valores por defecto, salvo que rellenen los ajustes de su propio permiso, de modo que un administrador que necesite más agentes, ejecuciones o espacio en el área de trabajo lo configura ahí; un límite modificado llega a una ejecución en marcha cuando esta se pausa y se reanuda). En un teléfono, cada agente es una tarjeta con los mismos botones; consulta [En un teléfono](#on-a-phone).

<a id="the-table"></a>

## La tabla

| Columna | |
|---|---|
| **ID del agente** | El identificador del agente. |
| **Nombre** | El nombre que le has puesto. |
| **Libro** | El libro en el que trabaja el agente. |
| **Estado** | Lo que está haciendo su ejecución: *En ejecución*, *Te espera*, *Espera aprobación*, *Pausándose*, *En pausa*, *Deteniéndose*, *Detenida, resultado conservado*, *Terminada, espera la revisión*, *Aplicada*. Un agente sin ninguna ejecución indica *No se está ejecutando*, o *Desactivado* cuando está apagado. |
| **Última ejecución** | Cuándo comenzó la ejecución más reciente del agente; *nunca* para un agente sin ejecuciones. |

![La pestaña Agentes](../images/agents-tab.png)

Encima de la tabla, dos campos filtran la lista: **Nombre** y **Libro** muestran solo los agentes cuyo nombre, o el nombre de cuyo libro, contiene todas las palabras que escribas, en cualquier orden y sin distinguir mayúsculas de minúsculas. Los encabezados **Nombre**, **Libro**, **Estado** y **Última ejecución** ordenan la tabla (pulsa de nuevo para invertir el orden; los agentes que nunca se han ejecutado aparecen primero cuando la última ejecución está en orden ascendente). En un teléfono, un selector **Ordenar por** situado sobre las tarjetas las ordena por nombre, por estado o por la ejecución más reciente primero.

Los botones del final de cada fila dependen de la ejecución:

| Botón | |
|---|---|
| **Iniciar** | Abre un menú. **Iniciar de inmediato**: el agente trabaja por su cuenta en su tarea (sus instrucciones) y tienes noticias suyas cuando pregunta algo o termina. **Iniciar en la consola**: abre la [consola](#the-console) y le dice al agente que no trabaje todavía, sino que te pregunte enseguida qué quieres que haga; la ejecución es entonces una [conversación](#a-run) que continúa hasta que pulses **Finalizar**. |
| **Reanudar** | Continúa una ejecución pausada o detenida (se muestra en lugar de **Iniciar**). Pide una nota opcional para el agente; consulta [Reanudar una ejecución](#resuming-a-run). |
| **Pausar** | Pausa una ejecución que está trabajando o te está esperando. |
| **Pausar ahora** | Se muestra mientras el agente trabaja: lo pausa sin esperar a que termine la ronda; consulta [Pausar y Detener](#a-run). |
| **Consola** | Abre la [consola](#the-console) del agente. |
| **Detener** | Pregunta si quieres **conservar el resultado** (la ejecución se puede reanudar más tarde) o **descartarlo**. |
| **Editar** | Abre el agente. |
| **Clone** | Copia el agente; consulta [Clonar](#cloning). |
| **Eliminar** | Mueve el agente, con sus ejecuciones, a la [papelera](trash.md). |

El inicio se rechaza, indicando el motivo, cuando el agente está desactivado, no tiene modelo o ya tienes en marcha todas las ejecuciones que puedes tener a la vez.

![El menú del botón Iniciar](../images/agent-start-menu.png)

Un agente tiene como máximo una ejecución sin concluir, y un libro tiene como máximo un agente.
<a id="a-run"></a>

## Una ejecución

Una ejecución es el trabajo del agente. Funciona por rondas: se consulta al modelo una vez, este responde con texto y/o llamadas a sus herramientas, los resultados vuelven, y así sucesivamente.
Cada ronda se guarda, de modo que una ejecución se puede pausar y continuar más tarde, incluso después de reiniciar el servidor. El agente dispone de los comandos que le hayas permitido y
de estos propios:

| Herramienta | |
|---|---|
| Archivos | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` en su propio espacio de trabajo (notas que conserva entre ejecuciones). Junto al espacio de trabajo ve el archivo de solo lectura `/AGENTS.md`, tus instrucciones tal como eran al empezar la ejecución, que puede volver a leer cuando quiera y nunca modificar. `list_files` y `grep_files` admiten un patrón de nombres (`glob`, por ejemplo `*.md` o `chapters/*.md`), `copy_file` copia una carpeta con todo su contenido (una forma rápida de conservar una versión de las notas), `merge_files` une varios archivos en uno sin que el texto pase por el modelo (el último nombre de una ruta puede ser un patrón como `/chapters/*.md`), `unzip_file` descomprime un [archivo zip](#unpacking-a-zip-file) del espacio de trabajo en una carpeta nueva. `replace_in_file` y `regex_replace_in_file` admiten también una **carpeta** como ruta: cambian cada aparición en todos los archivos de texto que hay debajo de ella (solo los archivos cuyo nombre coincida con `glob`, si se indica) e informan de `path: n replacements` para cada archivo. Se trata de una **simulación** (no se escribe nada, el informe dice qué cambiaría) a menos que el agente pase `dry_run` como false; es todo o nada (si no se puede escribir un archivo, no se cambia ninguno) y se rechaza, sin cambiar nada, cuando cambiarían más de `max_files` archivos (100, salvo que el agente indique más). También se puede hacer una simulación con un solo archivo. `list_command_results` y `save_command_result` conservan el resultado largo de un comando sin que el agente tenga que volver a escribirlo: los diez últimos resultados se guardan enteros (el agente ve recortado uno largo), y cualquiera se guarda en un archivo por su número, o el más reciente si no se indica ninguno; después pasa el archivo como `@file:/path`. |
| `@file:/path` | No es una herramienta, sino una forma de llamarlas: un argumento de texto de un comando que sea exactamente `@file:/notes/chapter.md` se sustituye por el contenido de ese archivo del espacio de trabajo del agente, de modo que el agente puede escribir un texto largo en un archivo una sola vez, revisarlo y pasárselo a un comando (el resultado muestra la referencia corta en la llamada; el comando recibe el texto). `write_file` y `append_file` también lo admiten como contenido, lo que copia un archivo o lo añade a otro: un archivo largo se puede escribir por partes, cada una dentro de la respuesta más larga del modelo, y armarse de esta manera. |
| `@result` | Como `@file:`, pero para el resultado de un comando: un argumento de texto que sea exactamente `@result` se sustituye por el resultado completo del último comando que llamó el agente, y `@result:3` por el resultado con ese número (`list_command_results` muestra los números). Un texto generado pasa de un comando al siguiente, o a `write_file` y `append_file`, sin que el agente tenga que volver a escribirlo. |
| `search_manual`, `read_manual_page` | Consultan algo en el manual de usuario de Marginalia (las mismas páginas que lee el asistente de ayuda): cómo funciona una plantilla de prompt o una macro, qué hace un ajuste de un lorebook. Solo lectura; todos los agentes las tienen. |
| `view_image` | Mira un archivo de imagen de su espacio de trabajo (PNG, JPEG, GIF o WebP): la imagen se muestra al modelo en el siguiente mensaje. Solo lo tiene un agente cuyo modelo esté marcado como capaz de ver imágenes (**El modelo ve imágenes** en el agente). Una imagen grande se reduce antes de enviarse, de un GIF se muestra el primer fotograma, y solo las cuatro imágenes más recientes permanecen delante del modelo (una más antigua pasa a ser una nota, y el agente puede volver a mirarla). Las imágenes vienen de ti (**Subir archivo**, o [adjuntas a un mensaje](#the-console)); el agente no puede crear ninguna. |
| Imágenes para comandos | Un comando que envía imágenes a un modelo propio, como [`generate-lore-entry`](extensions/lore-generator.md#commands), admite un parámetro `images`: una lista de rutas de archivos de imagen del espacio de trabajo (como máximo 8). Quien tiene que verlas es el modelo del comando, no el del agente, así que el agente puede pasar imágenes aunque su propio modelo no vea imágenes. |
| `update_plan` | Su lista de tareas pendientes. |
| `report` | Un hallazgo para ti (qué encontró, dónde y qué gravedad tiene: *Nota*, *Advertencia* o *Problema*). El agente continúa después; los hallazgos los lees en la [consola](#the-console) y en la [revisión](#reviewing-the-result), aparte de su informe final. Un hallazgo por llamada, como máximo 200 por ejecución. |
| `get_run_status` | Cuántas rondas y tokens ha usado, cuánto contexto, y la respuesta más larga que puede escribir; su plan; y sus subagentes: una línea por cada uno con su estado, ronda, tokens, lo último que hizo y su tarea. Al agente también se le indican estos límites de su modelo en su prompt, así que escribe un texto largo por partes. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | Sus [puntos de control](#checkpoints): guarda un punto de restauración de la copia de trabajo y de su espacio de trabajo (con una etiqueta), los enumera, muestra qué ha cambiado desde uno (los ajustes, partes, lorebooks y entradas del libro que se añadieron, cambiaron o eliminaron, y los archivos del espacio de trabajo; con una ruta, solo ese archivo o carpeta, y para un archivo de texto las frases que difieren), vuelve a uno (cuando termina la ronda) y elimina uno que no necesita. |
| `get_sync_report` | Solo después de una reanudación que incorporó cambios tuyos: vuelve a enumerar lo que cambiaste en el libro mientras la ejecución estaba en pausa y qué parte de ello llegó a la copia del agente; consulta [Reanudar una ejecución](#resuming-a-run). |
| `request_compaction` | Compacta su propio contexto: cuando termina la ronda escribe el resumen de su trabajo anterior, como con `/compact`. Se le indica que guarde primero sus notas en un archivo. Consulta [Cuando el contexto se llena](#running-a-command-yourself). |
| `ask_user` | Una pregunta para ti. La ejecución espera (*Te espera*). |
| `finish` | Su informe: la ejecución queda como *Hecha*. El informe se muestra como el motivo del estado. |

Cómo termina una ejecución un tramo de trabajo:

- **Te espera:** el agente respondió sin ninguna llamada a herramientas, o te preguntó algo. Contéstale en la [consola](#the-console).
- **Hecha:** el agente llamó a `finish` (en una ejecución que iniciaste *de inmediato*). Una ejecución que iniciaste *en la consola* es una conversación: el informe del agente te llega como una pregunta, la ejecución espera tu siguiente mensaje, y solo **Finalizar** en la consola (o **Detener**) la termina. El resultado de una ejecución *Hecha* espera tu [revisión](#reviewing-the-result).
- **En pausa**, con el motivo: se ha alcanzado el límite de rondas, el presupuesto de tokens o el límite de contexto, no se pudo consultar al modelo (un error del
  proveedor, tu límite en la IA), o se reinició el servidor. **Reanudar** continúa desde la última ronda completa; consulta [Cuando el servidor se detiene](#when-the-server-stops).
- **Fallida:** falló el propio sistema que ejecuta al agente; el motivo dice qué ocurrió.

**Pausar** surte efecto entre dos rondas: la petición al modelo y las llamadas en curso terminan primero. Eso puede tardar
mucho (un modelo lento, una generación larga), por lo que existe **Pausar ahora**: cancela la petición al modelo, cuya respuesta se descarta, y la llamada
en curso, responde como tales las llamadas de la ronda que no se llegaron a hacer, y la ejecución queda *En pausa* en un momento. Lo que habría costado la petición descartada
se pierde; reanuda como de costumbre. **Detener** hace lo mismo: no espera a la petición ni a la llamada en curso, se cancelan y la ejecución termina de inmediato
(conservada o descartada, según hayas elegido).

![La pregunta al detener una ejecución](../images/agent-stop.png)

A un comando en curso se le indica que se detenga, y un comando escrito para poder detenerse (los que escriben con un modelo, buscar y reemplazar) termina de inmediato y deja lo que había
hecho hasta ese momento. Uno que no se pueda detener puede llegar a terminar; en cualquier caso, al agente se le indica que no se sabe si la llamada se realizó y, cuando continúa, comprueba el estado con un comando
de lectura. Los comandos de los subagentes se cancelan del mismo modo cuando la ejecución se pausa, se detiene o recibe un mensaje de inmediato.

Mientras el agente espera un hueco libre en su modelo (consulta [Un modelo, varios agentes](#one-model-several-agents)) está *En ejecución*; **Pausar** o **Detener** ponen fin a esa espera de inmediato.
<a id="the-console"></a>

## La consola

**Consola** abre una ventana con la última ejecución del agente, con ocho pestañas: **Ejecución**, **Ejecuciones**, **Espacio de trabajo**, **Puntos de control**, **Contexto**, **Copia del libro**, **Subagentes** y **Diagnóstico**.

![Una ejecución iniciada en la consola: el agente pregunta qué hacer](../images/agent-console-start.png)

**Ejecución** muestra la *transcripción*: lo que le dijiste al agente, lo que respondió (ambos como [Markdown](https://commonmark.org/help/), de modo que las listas, los encabezados y el énfasis se ven como tales) y cada comando o herramienta de archivos que llamó, plegado en una línea con los
argumentos (haz clic para verlos junto con el resultado, mostrado como texto sin formato). Cuando el modelo envía su **razonamiento** (lo que pensó antes de responder), un bloque plegado *Razonamiento* lo muestra antes de la respuesta, y el archivo descargado lo incluye. Que recibas alguno depende del modelo y del servidor: este tiene que informarlo, y tu IA debe tener el razonamiento activado. Mientras hay una petición en marcha, la consola muestra lo que el modelo ha escrito hasta el momento (su razonamiento, abierto para que puedas seguirlo, y su texto) en un bloque marcado como *Trabajando...* al final de la transcripción, encima de los mensajes en espera; cuando termina la ronda, lo sustituyen los bloques definitivos. Mientras se muestra, la consola lee la ejecución dos veces por segundo; en caso contrario, cada dos segundos. Solo se muestra así el agente en sí, no sus subagentes, y lo que el modelo escribe dentro de una llamada (un archivo largo, por ejemplo) no aparece hasta que termina la ronda. Cada mensaje lleva a la derecha de su primera línea la hora en que se escribió (la hora del día, con la fecha cuando fue otro día; pasa el cursor por encima para ver el momento completo), así puedes saber cuánto tiempo trabajó el agente y cuándo se detuvo. El estado de la ejecución, el **contexto** (cuántos tokens usó la última petición respecto al límite del modelo, para que veas lo cerca que está la ejecución de una pausa), las rondas y los tokens que ha usado (y el presupuesto de tokens, cuando hay
uno) permanecen por encima, y el cuadro para tu mensaje por debajo, mientras la transcripción se desplaza. Lo que el agente está esperando aparece en la transcripción en el punto donde se escribió, como un globo propio que se queda ahí cuando la ejecución continúa:

![La consola mientras el agente trabaja: un mensaje del autor espera en la cola](../images/agent-console-run.png)

- una **Pregunta del agente**, cuando la ejecución está en *Te espera*; escribe la respuesta en el cuadro y pulsa **Enviar** (o **Ctrl+Enter**), y el agente continúa;
- un **Informe del agente**, cuando ha llamado a `finish`.

![La pregunta de un agente, con las respuestas que sugiere](../images/agent-console-question.png)

![El informe del agente al final de una conversación](../images/agent-console-report.png)

![La pregunta de un agente, con las respuestas que sugiere](../images/agent-console-question.png)

![El informe del agente al final de una conversación](../images/agent-console-report.png)

La línea situada encima de la transcripción muestra el estado de la ejecución y sus cifras: las rondas, el tamaño del contexto frente a su tope, el **Límite de respuesta** (el máximo de tokens que el modelo del agente puede escribir en una respuesta; una llamada que necesite más se corta, así que el agente escribe los textos largos por partes) y el total de tokens. Cuando el agente ha hecho un plan (`update_plan`), aparece ahí un botón **Plan** con los pasos terminados del total (**Plan 2/5**); abre los pasos en una ventana emergente, cada uno con una marca de *Hecho*, *En curso* o *Pendiente*. Cuando ha comunicado hallazgos (`report`), un botón **Hallazgos** con su número (**Hallazgos 3**) los abre del mismo modo, cada uno con su gravedad. Los hallazgos se guardan con la ejecución, así que siguen ahí después de una pausa, de un reinicio y cuando consultas una ejecución anterior en el historial; el archivo Markdown de una ejecución (**Descargar**) los recoge en una sección **Hallazgos**.

![El plan del agente](../images/agent-console-plan.png)

![Los hallazgos del agente](../images/agent-console-findings.png)

En una conversación también puedes escribir mientras el agente **trabaja**. El mensaje queda **en cola**: aparece como un globo con borde discontinuo al final de la transcripción y el agente
lo lee en cuanto termina la ronda en la que está: primero acaban la petición al modelo que está en camino y las llamadas que hizo, y la siguiente petición ya contiene
tu mensaje (varios mensajes en cola van juntos como uno solo). Cuando no deba esperar ni siquiera a eso, pulsa el
pequeño botón **Enviar ahora** (rayo) del globo: el agente abandona la ronda en la que está (se cancela la petición al modelo, se rechaza un comando que esperaba tu aprobación
y las llamadas que no se hicieron se marcan como omitidas) y lee tu mensaje a continuación. El botón de la **papelera** que está al lado retira el mensaje mientras el agente
no lo haya leído aún (lo mismo vale para un comando en cola). Los comandos que ya se ejecutaron siguen hechos. Los mensajes y comandos en cola se conservan tras un reinicio del servidor (se leen cuando reanudas), y
una ejecución que no es una conversación (iniciada *de inmediato*) no admite mensajes mientras trabaja.
<a id="running-a-command-yourself"></a>

### Ejecutar un comando tú mismo

Debajo de la transcripción está la línea de comandos de la aplicación (la de la pestaña de la historia: escribe `/`, y la lista y la ayuda del comando aparecen encima), con lo que puedes ejecutar sobre el agente: `/compact`, `/clear-workspace` y los
[comandos que el agente puede llamar](#allowed-commands) que solo leen o añaden datos (no se ofrece ningún comando que cambie o elimine datos, ya que te pediría confirmación
en una ventana del libro, y una ejecución no la tiene). El comando lo ejecutas tú, no el agente: se le dice, en un mensaje tuyo, que lo ejecutaste y qué respondió
(y que lo que leyó antes puede estar desactualizado si el comando cambió la copia de trabajo), de modo que nunca cree que hizo una llamada que no hizo. Funciona como un mensaje:
donde la ejecución espera (*Te espera*) o está *En pausa*, el comando se ejecuta de inmediato y la ejecución se queda como está; donde una [conversación](#the-console) está trabajando, se
pone en cola, como un globo de borde discontinuo marcado como *Comando*, y se ejecuta al final del turno del agente, donde el agente habría esperado (el agente no continúa a causa de ello).
El pequeño botón **Ejecutar ahora** del globo descarta la ronda en la que está el agente, ejecuta el comando y deja que el agente continúe desde ahí. Un comando que tarda mucho
ocupa el cuadro: espera a que termine antes de escribir al agente.

![Un comando del autor en la consola: /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** libera el contexto. Se pide al agente que lea todo lo ocurrido hasta el momento y escriba un resumen (lo que pediste, lo que está hecho, lo que ha averiguado,
sus notas y su plan, lo que estaba a punto de hacer); ese resumen sustituye todo lo anterior en lo que lee el modelo. En la transcripción sigues viéndolo todo,
y el resumen aparece como un bloque plegado, **Resumen del trabajo anterior**; la exportación también lo conserva. El texto que escribas después del comando, si lo hay, es lo que el resumen debe destacar.
La petición es del propio agente y sus tokens cuentan para la ejecución. La pregunta que se le hace al agente es su **Prompt de compactación**: el del agente; si no, tu
valor predeterminado en [Settings](account.md#templates); si no, el del administrador; y si no, el que viene incorporado. Si el contexto ya está tan lleno que la petición
no cabe, los mensajes más antiguos se dejan fuera de ella (el resumen indica cuántos). Hazlo antes de que el contexto se llene; la línea de uso muestra lo cerca que está. Justo después de la compactación, el contexto que se muestra es una estimación de lo que contendrá la siguiente petición (el resumen, el prompt de sistema y las definiciones de las herramientas); la primera respuesta del modelo posterior a ella la sustituye por la cifra real.

**El contexto se va llenando.** Una vez que el contexto del modelo supera el 75% de su límite, el agente recibe un aviso después de cada ronda (un mensaje de la ejecución, que ves en la
transcripción): cuán lleno está, y que debe guardar lo que no puede perder en un archivo de su espacio de trabajo, actualizar su plan y llamar a `request_compaction`. Por encima del 90%, el aviso dice que la ejecución
se detiene cuando el contexto está lleno. Si el agente no compacta antes de que el contexto supere la proporción **Compact at** de su definición (90% salvo que indiques otra cosa), la ejecución lo hace por sí sola: la misma compactación, el resumen empieza con "compacted automatically" y no se avisa además al agente. Una compactación que falla no cambia nada, se informa al agente, y la ejecución solo vuelve a intentarlo algunas rondas después. La compactación que pide el agente es la misma que la tuya (su **Prompt de compactación**, consulta [Creating and editing an agent](#creating-and-editing-an-agent); sus tokens cuentan para la ejecución); si falla, no se cambia nada y se informa al agente.
Los avisos necesitan un límite de contexto: el menor entre el límite del agente y los límites de su modelo.

**Una llamada que el servidor del modelo no pudo leer.** Cuando un modelo escribe un texto largo dentro de una llamada, su respuesta puede terminar en mitad del texto (se alcanza el límite de *una respuesta*, los **reply tokens** del protocolo o los **max completion tokens** de la IA; cuando no se ha fijado ninguno de los dos se aplica un valor predeterminado del servidor; o el modelo simplemente se detiene. El contexto, por lleno que esté, es un límite distinto), y el servidor rechaza la llamada incompleta ("Failed to parse tool call arguments as JSON"). Volver a preguntar con la misma conversación llevaría al mismo error, así que la ejecución no se limita a pausarse: en la transcripción se le dice al agente que su última respuesta no se pudo usar y que no se hizo nada, y que escriba los textos largos en un archivo de su espacio de trabajo en varios pasos más pequeños; después se le vuelve a preguntar, hasta tres veces seguidas. Si sigue fallando, la ejecución se pausa, y lo que se le dijo permanece en la transcripción, de modo que **Reanudar** plantea una pregunta distinta de la que falló. Lo mismo ocurre con un subagente.

Una llamada que se cortó pero que llegó a la aplicación (el resultado de la llamada dice "not valid JSON ... cut off in the middle") permanece en la transcripción tal como la escribió el modelo, para que puedas leerla, pero se devuelve al modelo con los argumentos vacíos: de lo contrario, un servidor que vuelve a leer las llamadas anteriores rechazaría todas las peticiones siguientes, y la ejecución no podría continuar sin rebobinar.

**Llamadas descontroladas.** Un modelo puede caer en un bucle y escribir la misma llamada cientos de veces en una sola respuesta; los resultados llenarían el contexto antes de la siguiente petición. La ejecución realiza como máximo 32 llamadas de una respuesta, y la repetición de una llamada que solo lee (la misma herramienta con los mismos argumentos, en la misma respuesta) se hace una sola vez. Las llamadas que se omiten no están en la transcripción, y el agente recibe un aviso que lo dice.

**Dar vueltas en círculo.** Un modelo también puede repetirse a lo largo de muchas respuestas: la misma consulta (listar archivos, listar lorebooks...) con el mismo resultado, ronda tras ronda, sin llegar a ninguna parte. La ejecución vigila que eso no ocurra. Cuando el agente hace rondas que solo miran, no cambian nada y son iguales a otras anteriores (las mismas llamadas, los mismos resultados), a la tercera se le dice que nada ha cambiado. Si continúa, a la quinta se le retiran las herramientas durante una petición: tiene que responder en texto sin formato qué estaba haciendo y qué se lo impide, y la ejecución **se pausa** con esa respuesta como último mensaje, de modo que ves por qué estaba atascado en lugar de pagar otras cien rondas. **Reanudar** (o escribirle) le devuelve las herramientas y empieza a contar de nuevo. No se cuenta una ronda en la que algo cambió, ni las que transcurren mientras hay subagentes trabajando. Un subagente que se repite se detiene de la misma forma, y lo que dijo es su respuesta al agente que lo inició.

**`/clear-workspace [what to keep]`** elimina los archivos y todas las carpetas del [espacio de trabajo](#the-working-copy) de la ejecución (después de que lo confirmes, como con el botón del espacio de trabajo). Indica a continuación lo que
quieres conservar, separado por espacios: archivos, carpetas (con todo lo que contienen) o patrones como `*.md` o `chapters/*.md`; una ruta con espacios va entre comillas dobles
(`/clear-workspace /notes.md "/my drafts" *.png`). Las carpetas que están por encima de un archivo conservado se mantienen. Si algo de lo que nombras no existe, no se elimina nada. `/AGENTS.md` y los puntos de control no
forman parte del espacio de trabajo y nunca se tocan. Se informa al agente de lo que se eliminó y de lo que se conservó. En la transcripción, un comando que ejecutaste es un globo con el comando y lo que respondió.

Cuando el modelo del agente ve imágenes (consulta [Creating and editing an agent](#creating-and-editing-an-agent)), **Adjuntar imagen** está junto a **Enviar**: elige un archivo PNG, JPEG, GIF o WebP, o pega una imagen desde el portapapeles
en el cuadro de mensaje (**Ctrl+V**), y esperará encima del cuadro (la cruz la retira) hasta que envíes. Con cada mensaje van hasta ocho imágenes; el texto puede estar vacío.
Las imágenes se guardan en la carpeta **uploads** del espacio de trabajo (un nombre que ya está ocupado recibe un número: `map-2.png`), dentro de los límites y reglas del espacio de trabajo,
y se muestran al modelo junto con tu mensaje. Elimínalas en la pestaña **Espacio de trabajo** cuando ya no las necesites.

Los botones de la parte inferior son **Pausar**, **Reanudar** y **Detener**, que hacen lo mismo que en la tabla, y **Finalizar**, que termina una ejecución que te espera (su trabajo ha concluido, *Hecha*).

La ventana consulta la ejecución cada dos segundos mientras está abierta; **Actualizar** lo hace de inmediato. La pestaña **Ejecución** muestra la ejecución más reciente que no se haya descartado, de modo que una ejecución que terminó o falló aún puede leerse ahí hasta que el agente inicie una nueva; las ejecuciones más antiguas están en **Ejecuciones**.

**Ejecuciones** es el historial del agente: todas las ejecuciones que ha tenido, la más reciente primero, con su fecha, estado, rondas, tokens y resultado. Usa el ojo para **abrir** una
ejecución en la pestaña **Ejecución** y volver a leer sus pasos y su informe (la ejecución que abres permanece ahí hasta que abras otra), la flecha para
**descargar** su transcripción como archivo Markdown (lo que se dijo y cuándo, cada comando con sus argumentos y su resultado, el informe, las conversaciones de los subagentes) y la papelera para **eliminarla**.
Una ejecución eliminada va a la [papelera](trash.md). Una ejecución en curso no se puede eliminar; detenla antes. Las ejecuciones que detuviste y **descartaste** también están en la lista,
así que puedes leer lo que hicieron o eliminarlas; la pestaña **Ejecución** solo las muestra cuando las abres.

![La pestaña Ejecuciones](../images/agent-runs.png)

**Espacio de trabajo** muestra los archivos del agente: sus notas e informes, que conserva entre ejecuciones. Haz clic en una carpeta para entrar (**Subir** vuelve atrás), haz clic en un
archivo de texto para leerlo, usa las flechas para descargar un archivo o la papelera para eliminarlo, y **Vaciar** lo elimina todo (las notas obsoletas confunden a una ejecución nueva).
**Nueva carpeta** crea una carpeta dentro de la que está abierta, y **Subir archivo** pone ahí un archivo de tu ordenador, para que puedas entregar al agente
un encargo, una guía de estilo o un borrador. Rigen las mismas reglas que para los archivos del propio agente: los nombres no pueden contener `\ < > : " | ? *`, ni terminar en punto
o espacio, ni ser demasiado largos o estar a demasiada profundidad; se aplican los límites de tamaño de archivo y de número de archivos, y un archivo subido debe ser de texto (UTF-8),
porque el agente solo puede leer texto, una imagen (PNG, JPEG, GIF o WebP, reconocida por lo que contiene el archivo, no por su nombre;
de hasta 5 MB, y cuenta para el total y para el número de archivos como cualquier otro) o un archivo zip (de hasta 10 MB, que se guarda tal cual; el agente lo descomprime, consulta [más abajo](#unpacking-a-zip-file)). Una subida nunca sustituye un archivo: elimina antes el antiguo.
Los archivos no se pueden cambiar mientras el agente trabaja; ponlo en pausa primero. El espacio de trabajo tiene un límite de tamaño, de tamaño de archivo y de número de archivos, que tu administrador puede fijar en tu [permiso](administration/permissions.md#settings-of-a-permission); la línea
situada bajo la tabla indica cuánto se ha usado. El nombre `AGENTS.md` en el nivel superior está reservado para tus instrucciones, que el agente ve ahí (el archivo no se puede escribir ni eliminar).

![La pestaña Espacio de trabajo](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Descomprimir un archivo zip

Sube un archivo zip en la pestaña **Espacio de trabajo** (**Subir archivo**) cuando el agente deba trabajar con muchos archivos a la vez, por ejemplo los capítulos de
un borrador, y pídele que lo descomprima: el agente tiene la herramienta `unzip_file`, que descomprime `/uploads/draft.zip` en la carpeta nueva
`/uploads/draft` (o en una carpeta que se le indique; la carpeta no debe existir todavía). La descompresión es todo o nada, y nunca se confía en un archivo comprimido:

- Solo se conservan los archivos de texto (UTF-8), las imágenes (PNG, JPEG, GIF, WebP) y los archivos zip. Las demás entradas se dejan fuera y se nombran en la respuesta al
  agente. Un archivo zip que esté dentro se guarda, pero nunca se descomprime por sí solo.
- Los archivos deben caber en el sitio que le queda al espacio de trabajo (tamaño, tamaño de cada archivo, número de archivos); si no, no se descomprime nada.
- Un archivo comprimido con una entrada que lleve por encima de la carpeta (`../x`) o que empiece por `/` se rechaza entero, igual que uno que tenga el mismo nombre dos veces (aunque
  difiera en mayúsculas y minúsculas), un nombre que sea a la vez un archivo y una carpeta, más de 5 000 entradas, o que esté cifrado o dañado.
- Las bombas zip se rechazan: un archivo comprimido que al descomprimirse ocupe más de lo que cabe en el espacio de trabajo, o más de 100 veces su propio tamaño.

<a id="sub-agents"></a>

## Subagentes

Un agente puede pasar un encargo a un **subagente**: un ayudante con una conversación propia que hace una tarea y responde con un texto. Tiene los comandos y archivos del agente (o del modelo en el que se ejecuta, ver [más abajo](#models-for-sub-agents)) y trabaja en la misma copia de trabajo y en el mismo espacio de trabajo (lo que cambia en el libro se queda), pero no conoce la conversación del agente, así que el agente tiene que decirlo todo en la tarea. La idea es que lo que el subagente lee y prueba quede fuera del contexto del agente: revisar un capítulo, comprobar los nombres, redactar una parte.

Pon en **Máximo de subagentes**, en el [agente](#creating-and-editing-an-agent), cuántos pueden trabajar a la vez. Cero (el valor predeterminado) es ninguno: al agente ni siquiera se le dice que existen.

- Con **uno**, el agente inicia un subagente y espera (queda *aparcado*) hasta que el subagente termina; la llamada devuelve su respuesta.
- Con **más**, iniciar un subagente devuelve el control enseguida y el agente puede seguir, iniciar otros, mirarlos (`agent_status`), esperar una respuesta (`await_agent`) o detener uno (`cancel_agent`). La llamada que alcanza el límite espera hasta que uno de ellos acaba y devuelve lo que ha terminado.

Reglas que valen en ambos casos:

- Un subagente **lee todo el espacio de trabajo, pero solo escribe en una carpeta propia**, `/tmp/sub1`, `/tmp/sub2`... (se crea cuando el subagente empieza, y se borra lo que una ejecución anterior dejara en una carpeta con el mismo nombre). Su respuesta se guarda allí como `result.md`, así que, cuando una respuesta larga se muestra cortada, el agente la lee entera en ese archivo. Encontrarás los archivos en la pestaña **Espacio de trabajo**; ocupan parte de la cuota del espacio de trabajo y se quedan hasta que lo vacíes.
- Un subagente se ejecuta en el modelo principal del agente a menos que el agente pida otro, ver [Modelos para subagentes](#models-for-sub-agents).
- Un comando de un subagente que cambia datos sigue el ajuste **Comandos destructivos** del agente: con *Preguntar antes*, la misma [ventana](#asking-you) te pregunta a ti, y ese subagente espera tu respuesta (pausar la ejecución lo rechaza).
- Un subagente **no puede iniciar subagentes**, terminar la ejecución, preguntarte nada ni crear puntos de control; acaba respondiendo con un texto.
- Todo cuenta en el **presupuesto único de la ejecución**: rondas, tokens, los límites del modelo. Un subagente que llega a un límite falla y lo dice; entonces el agente se topa con el mismo límite.
- Cuántas peticiones van de camino al modelo a la vez depende del valor de **Requests to the model at once** que te haya dado tu administrador (una si no se ha fijado): con una, el agente y su subagente se turnan.
- Las llamadas que cambian el libro o el espacio de trabajo se hacen de una en una, las haga quien las haga, así que dos subagentes nunca escriben en el mismo instante. Aun así, no les pidas a dos que cambien la misma parte.
- **Pausar la ejecución pausa también a los subagentes.** Se detienen en su siguiente punto estable (entre dos peticiones o dos llamadas, o de inmediato cuando pausas de inmediato), y lo que dijeron e hicieron se guarda con la ejecución, así que al **Reanudar** todo sigue donde estaba: los subagentes continúan su conversación, y una llamada del agente que esperaba a uno (`await_agent`, o `spawn_agent` con un límite de uno) vuelve a esperar, como si no hubiera pasado nada. Un subagente que ya había acabado antes de la pausa sigue ahí para que el agente pueda preguntar por él. Detener una ejecución y conservarla hace lo mismo; descartarla, restaurar un punto de control (el libro en el que trabajaban los subagentes se sustituye) y que el agente termine o te pregunte algo acaban con ellos definitivamente. A un agente que finaliza su turno mientras todavía hay subagentes trabajando se le avisa una vez; si lo vuelve a hacer, se detienen.
- Sus conversaciones no están en la pestaña **Ejecución**. La pestaña **Subagentes** de la consola las muestra: elige arriba una para leer lo que el agente le dijo, lo que él dijo, los comandos que llamó con sus resultados y cómo terminó (la respuesta que dio, o por qué falló o se canceló), en los mismos bloques que la transcripción. Sigue la ejecución mientras esta trabaja, y también muestra los subagentes de una ejecución anterior (elige primero esa ejecución en la pestaña **Ejecuciones**). Una llamada `spawn_agent` en la pestaña **Ejecución** tiene un botón **Subagente** que abre su conversación. Una conversación sobre la que el agente volvió atrás (un rebobinado) aparece en gris y marcada como *olvidado por el agente*. La **descarga** de la ejecución (en la pestaña **Ejecuciones**) tiene una sección para cada subagente, con su tarea, su estado y todos los mensajes y llamadas.

![La pestaña Subagentes](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modelos para subagentes

El agente tiene un **modelo principal**, que se elige en la parte superior del cuadro de diálogo. En **Modelos para subagentes** puedes añadir otros, por ejemplo un modelo barato que solo lea o uno con soltura que redacte. Cada uno tiene un **role** (su nombre), una **description** (cuándo usarlo: el agente la lee para elegir), su IA y protocolo, un **context limit** opcional y lo que puede usar:

![Un modelo para subagentes](../images/agent-models.png)

- **Can use commands and tools.** Desactivado, un subagente en este modelo solo responde con texto: no recibe comandos ni herramientas.
- **Limit the commands.** Desactivado, un subagente en este modelo tiene los comandos del agente. Activado, solo los que marques, y de esos solo los que el agente tenga permitidos (los comandos permitidos del agente siguen siendo el límite máximo). Las herramientas para archivos no son comandos, así que todos los subagentes las tienen. El modelo principal tiene el mismo ajuste, para los subagentes que se ejecutan en él (el botón **Editar** de su fila).

Al agente se le indican los roles, las descripciones y los comandos de cada modelo, e inicia un subagente en uno de ellos con el `profile` de `spawn_agent`; si lo omite, usa su propio modelo. La casilla **Los subagentes pueden usar el modelo principal** (activada de forma predeterminada) suprime esa última opción: entonces el agente debe nombrar otro modelo, y si no hay ninguno, no recibe ninguna herramienta para subagentes. Un subagente tiene los límites de su propio modelo (cuánto puede leer y lo larga que puede ser su respuesta), y la pestaña **Subagentes** y los diagnósticos indican en qué modelo se ejecutó cada uno.

<a id="one-model-several-agents"></a>

## Un modelo, varios agentes

Un servidor local suele tener un solo hueco (una GPU): si le pides dos respuestas a la vez, ambas van a paso de tortuga o se agota el tiempo de espera. El valor de **Conexiones** del [modelo](inference-providers.md#general-settings) (1 a menos que pongas más) hace que todas las peticiones que le llegan se turnen, en el orden en que llegaron: las peticiones de tus agentes, las de los agentes de otros usuarios y tu propia escritura en la ventana de la historia. Una ejecución que espera sigue *En ejecución*, y una **Pausa** o un **Detener** ponen fin a la espera de inmediato. Entre dos respuestas del modelo, un agente no ocupa ninguna conexión, así que tu generación puede colarse en medio.
<a id="when-you-are-not-there"></a>

## Cuando no estás

Un agente que te necesita, que termina o que falla avisa a las pantallas abiertas de la aplicación (la insignia de la pestaña, un aviso). Cuando no hay ninguna pantalla tuya abierta, también puede enviar un mensaje corto a una dirección que indiques en [Configuración](account.md), si un administrador te concedió el [permiso *Notificaciones*](administration/permissions.md) (los administradores lo tienen) ("Message to a URL when an agent needs you"): tu tema de **ntfy** (la aplicación ntfy del teléfono lo muestra al momento), una URL de mensajes de **Gotify** o un webhook de **Discord**; elige el **Formato** que quiera el servicio. **Enviar un mensaje de prueba** lo comprueba con lo que hay en los campos. El mensaje nombra al agente y dice en tu idioma lo que quiere ("waits for you", "finished", "asks for the approval of the command ...", "failed", "was paused: reason"). **También cuando la aplicación está abierta** lo envía en cualquier caso.

Es el servidor el que llama a la dirección, así que un administrador puede desactivarlo para todo el mundo (Admin, *Agentes*), y solo se llama a direcciones de internet a menos que el administrador también haya marcado **Permitir direcciones de esta máquina y de redes privadas** en tu permiso: para un ntfy o un Gotify en la misma máquina o en tu propia red, pídelo. El mensaje de prueba indica cuándo se rechaza la dirección. Trata la dirección como una contraseña cuando contenga un secreto: cualquiera que la conozca puede leer lo que se envía, el servidor nunca la escribe en su registro, no se siguen las redirecciones y solo se llama a `http` y `https`.

<a id="asking-you"></a>

## Cuando te pide algo

Cuando el agente te necesita, se te avisa estés donde estés en la aplicación:

- un **número en la pestaña Agentes** cuenta los agentes que te esperan, y el botón **Consola** de cada uno de ellos aparece resaltado;
- aparece un **aviso** con un botón **Abrir** que abre la consola de ese agente.

El agente te necesita cuando *te pregunta algo o espera tu siguiente mensaje*, te pide que **apruebes un comando**, ha *terminado*, ha *fallado* o
se ha *puesto en pausa por sí mismo* (se ha alcanzado un límite, no se pudo consultar al modelo, se reinició el servidor). Una pausa que pediste tú no cuenta.

Los agentes trabajan mientras no estás, así que esto no depende de que la aplicación esté abierta: el número está ahí cuando vuelves a iniciar sesión, y todas las
ventanas del navegador que tengas abiertas reciben el aviso. Al abrir la consola del agente se borra (las demás ventanas se actualizan).

Cuando el agente está configurado en **Preguntar antes** y quiere ejecutar un comando que cambia o elimina datos, la ejecución se detiene en *Espera aprobación* y aparece
una ventana sobre la consola con el comando y sus argumentos. **Aprobar** deja que se ejecute, **Denegar** le dice al agente que te has negado y este continúa.
Poner en pausa o detener la ejecución (o detener el servidor) no cuenta como una denegación: al agente no se le dice nada y, cuando pulsas **Reanudar**, la ventana vuelve a aparecer para el mismo comando. El comando sigue actuando sobre la [copia](#the-working-copy) del libro. Si la consola está
cerrada, la ventana estará ahí en cuanto la abras.

![La ventana que pide la aprobación de un comando](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Cuando se detiene el servidor

Al detener el servidor, primero se ponen en pausa las ejecuciones que están trabajando, como hace **Pausar ahora** (le da unos segundos al servidor): se abandonan la petición y la llamada en curso, la ejecución queda *En pausa* con el motivo "The server was stopped", y con **Reanudar** continúa. Si en cambio el servidor se mata o se cae, el siguiente arranque pone en pausa las ejecuciones que encuentra trabajando ("Interrupted by a restart of the server"). Todo lo que hizo la ejecución se conserva: las rondas guardadas, la copia, el espacio de trabajo y los mensajes y comandos que tenías en cola. Lo que se pierde es la ronda que no había terminado. Al reanudar, se resuelve la llamada en la que estaba la ejecución:

- Una llamada que **no había empezado** (esperaba tu aprobación, o su turno después de otra llamada) se vuelve a hacer, así que un comando que necesita tu aprobación te la pide de nuevo. Una llamada que solo lee también se vuelve a hacer.
- Una llamada que **había empezado a cambiar algo** puede haberse hecho en parte: se le dice al agente que su resultado es desconocido y él lo comprueba con una herramienta de lectura antes de repetirla; las llamadas posteriores se marcan como no realizadas.
- Un comando tuyo que se estaba ejecutando cuando se detuvo el servidor continúa cuando lo hace la ejecución. `/compact` y `/clear-workspace` se vuelven a ejecutar; cualquier otro comando que hubiera empezado **no** se vuelve a ejecutar (puede haberse hecho en parte): se le dice al agente y este lo comprueba. Los mensajes y comandos que venían después se entregan como de costumbre.
- El plan del agente y los resultados de sus comandos (`list_command_results`, `@result`) también se conservan, así que el agente los tiene después del reinicio.
- Las llamadas de un subagente que estaban en curso se tratan como las del agente: las que no habían empezado se hacen, la que había empezado se le comunica como "outcome unknown", y un subagente que esperaba tu aprobación la pide de nuevo.
- Si el servidor se **mata** (`kill -9`, un corte de luz) mientras se ejecuta un comando, el comando muere con él; lo que hizo queda como se ha descrito arriba.

<a id="the-working-copy"></a>

## La copia de trabajo

Cada ejecución trabaja sobre una **copia de tu libro** y de sus lorebooks que la aplicación crea cuando empieza la ejecución: los mensajes, resúmenes, etiquetas y ajustes
tal como están en ese momento, y el lorebook con sus sublorebooks. La copia está oculta: no aparece en las listas de libros y lorebooks. Haga lo que haga
el agente, lo hace sobre la copia; tu libro se queda como estaba.

Cuando el agente tiene activado **Escribir el libro con el modelo del agente** (así es por defecto), la copia recibe además el **modelo del agente** (la IA y el protocolo de su perfil de modelo principal) en lugar de la IA y el protocolo de tu libro, cada vez que la ejecución empieza o
se reanuda. Así, los comandos que escriben con un modelo (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, los resúmenes) y los comandos de modelo de las extensiones (el Lore Generator, el Arc Outline) usan el modelo del agente incluso cuando tu libro está configurado con otro, o con ninguno;
un `profile` nombrado en la llamada sigue teniendo prioridad. Con el ajuste desactivado usan el modelo del libro. Esto no es un cambio de tu libro: la revisión no lo incluye, y al aplicar el resultado la IA y el protocolo de tu libro se quedan como están.

La copia se coloca en la [carpeta](books/folders.md) de tu libro, de modo que el agente escribe con los ajustes que fijan las carpetas (idioma,
plantillas, punto de vista, tiempo verbal, estilo y los prompts), como hace el libro. La copia no es contenido de la carpeta: no se cuenta
en ella y el trabajo que se hace en la copia no cambia la *última modificación* de la carpeta. La copia sigue al libro si lo mueves mientras la ejecución está en pausa.
Aplicar el resultado nunca mueve tu libro.

Una ejecución en pausa conserva su copia y vuelve a trabajar en ella cuando la reanudas. Una ejecución que está *Hecha*, o que detuviste y conservaste, la mantiene hasta que
[incorporas su resultado o lo descartas](#reviewing-the-result). Cuando la ejecución queda como *Fallida*, descartas su resultado o se aplican sus cambios, la copia se elimina definitivamente, y la siguiente ejecución
crea una nueva a partir del libro tal como esté entonces.
<a id="resuming-a-run"></a>

## Reanudar una ejecución

Una ejecución en pausa o conservada no bloquea tu libro, así que puedes editarlo mientras tanto. Cuando eliges **Reanudar** la ejecución, su copia de trabajo se pone al día con lo que hiciste:

- Lo que cambiaste tú y el agente no (una parte, una entrada de lorebook, un ajuste, una etiqueta...) pasa a la copia. Una parte que añadiste también pasa y el agente puede construir sobre ella; lo que eliminaste se elimina de la copia.
- Lo que tú y el agente cambiasteis con textos distintos **se queda como lo tiene el agente**: no se pierde nada de lo que hizo. Es un [conflicto](#reviewing-the-result) que resuelves cuando revisas el resultado, con los dos textos delante.
- Lo que cambiaste tú y el agente eliminó sigue eliminado, y lo que eliminaste tú y el agente cambió permanece en la copia; la revisión muestra ambas cosas.

No hace falta ningún clic: la sincronización forma parte de la reanudación y tarda un momento (unos segundos si cambiaste cientos de elementos). El estado de la copia anterior a ella se guarda como un [punto de control](#checkpoints) automático. Cuando el agente continúa, se le informa en un mensaje de lo que pasó, con los nombres por los que conoce
los elementos ("While the run was paused the user changed the book..."), y puede volver a preguntar con `get_sync_report`.

**Un conflicto no desaparece por sí solo.** Cada reanudación vuelve a comparar la copia con el libro, así que el conflicto se notifica de nuevo, y se le vuelve a comunicar al agente, cada vez que reanudas, hasta que lo resuelvas: cambiando tu lado del libro (al texto del agente, o de vuelta a como estaba), o en la revisión.

**Una nota al reanudar.** **Reanudar** abre una pequeña ventana con un campo *Nota para el agente (opcional)*. Lo que escribas ahí es lo primero que lee el agente cuando continúa, después del informe de los cambios que hiciste en el libro. Está pensado para un cambio de rumbo ("deja el lorebook como está", "empieza por el capítulo 3") y, a diferencia de un mensaje a una conversación, funciona en todas las ejecuciones, también en las que no esperan tus mensajes. Déjalo vacío para reanudar como antes.

![Reanudar una ejecución con una nota](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Revisar el resultado

Cuando una ejecución está *Hecha* (o la detuviste con **Detener y conservar el resultado**), la fila del agente y la consola tienen un botón **Revisar los cambios**. Abre una ventana con
todo lo que cambió el agente, comparado con tu libro **tal como está ahora**, en una línea cada cosa. Cuando el agente ha informado de hallazgos, aparecen listados encima de los cambios (**Findings (3)**), de modo que una auditoría que no cambió nada todavía tiene algo que mostrar:

![Revisar el resultado de una ejecución](../images/agent-review.png)

- **Book:** su nombre, descripción, idioma, punto de vista, tiempo verbal, estilo, plantillas, el número de versiones que se conservan por parte, sus etiquetas y los datos que una extensión guarda en el libro (un esquema de arco, el registro de personajes).
- **Part:** una parte cuyo texto, instrucciones, escenario de la escena, personaje del punto de vista, personajes presentes o resumen cambió el agente, una parte que escribió o una parte que eliminó. Las variables que una generación guarda con una parte (y los datos de las extensiones) se toman junto con ella, como el campo **Datos**.
- **Lorebook** y **Entry:** un lorebook o una entrada que el agente creó, cambió (también si la movió, la renombró o le puso otras etiquetas u otros sublibros) o eliminó.
- **Annotation:** una [nota](books/annotations.md#annotations-and-agents) sobre un pasaje de una parte que el agente creó, cambió (la nota, el tipo, el estado) o eliminó.

Marca las líneas que quieras y pulsa **Aplicar los cambios elegidos**. Los botones de encima de la lista marcan **all** (todas), **ninguno**, **only new parts** (la nueva rama que escribió el agente, nada más), **only annotations** o todo
lo que está **without conflicts**. Una línea que necesita otra (una parte nueva necesita la parte a la que sigue, si esa también es nueva) la incluye cuando la marcas, y pierde las que dependen de ella cuando la desmarcas. Haz clic en una línea para verla
a la derecha: el texto de tu libro actual y el texto que se escribirá, **que puedes editar** antes de aplicar. Si no escribes nada, se aplica el texto del agente.

Puede que tu libro haya cambiado desde que empezó la ejecución (puedes editarlo en cuanto la ejecución deja de trabajar). Lo que solo cambiaste tú no está en la lista y se queda. Lo que los dos cambiasteis a lo mismo no es
ningún cambio. Lo que los dos cambiasteis con textos **distintos** es un **conflicto**: empieza desmarcado y, al marcarlo, el texto que ves a la derecha sustituye al texto del libro. **Usar el del libro** pone el texto del libro
en el cuadro (entonces la línea no cambia nada en ese campo), **Usar el del agente** vuelve a poner el del agente; o escribe tú el resultado. Una línea que no se puede tomar (la parte a la que sigue, o el lorebook en el que
está, se eliminó de tu libro) lo indica y no se puede marcar.

![Un conflicto en la revisión](../images/agent-review-conflict.png)

Debajo de los textos, **Diferencias** muestra lo que cambia **palabra por palabra**: lo que solo está en el libro ahora, tachado en rojo; lo que solo está en el texto que se va a aplicar, en verde (se actualiza según lo que escribes en el cuadro). En un conflicto también
muestra lo que cambió el agente y lo que cambiaste tú desde que empezó la ejecución, cada cosa respecto al libro tal como estaba entonces, para que puedas ver quién hizo qué. Una línea en la que el agente cambió más de una cosa (una parte cuyo texto y escenario de la escena
cambiaron, una entrada con contenido y nota nuevos) tiene una casilla **Tomar este cambio** junto a cada una: desmarca una para aplicar la línea sin ella, y el libro conserva su propio valor de ese campo. El lugar de una parte en la historia va con la parte y no tiene casilla,
y lo que el agente creó o eliminó se toma o se deja como un todo. **Mostrar en la copia** (en una línea que el agente creó o cambió) abre la [copia del libro](#the-copy-of-the-book) en esa parte o entrada, para leerla en su sitio.

![Las diferencias de un conflicto, palabra por palabra](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Datos que guardan las extensiones (JSON)

Las extensiones guardan sus propios datos en un libro, en sus partes, lorebooks y entradas (un esquema de arco, el seguimiento de personajes, las variables de una generación). Son JSON, y la revisión los muestra **con formato legible**, con el botón
**Combinar datos JSON** junto al texto que se aplicará. Los datos no se toman en bloque: lo que solo cambió el agente se toma del agente, lo que solo cambió tu libro se conserva, y lo que ambos cambiaron en **lugares
distintos** se combina lugar por lugar. Solo hay conflicto cuando ambos cambiaron el **mismo** lugar con valores distintos (el orden de las claves no importa); mientras no decidas, ahí se usa la versión del agente.

**Combinar datos JSON** abre una ventana con los datos de las tres versiones superpuestos en forma de árbol: *Al empezar la ejecución*, *En el libro ahora*, *Agente* y *Resultado*, cada uno en una columna, con una marca de qué cambió
y dónde (el agente, el libro, ambos, un conflicto). Solo se muestran los lugares que cambiaron (desmarca **Solo lo que cambió** para verlos todos); un lugar se despliega solo cuando lo abres, así que un documento grande no es problema.

![Los datos de una extensión superpuestos](../images/agent-json-merge.png)

- Selecciona un lugar y toma sus datos de una versión (**Usar el del agente**, **Usar el del libro**, **Usar el del inicio de la ejecución**), **Omitir** (la clave o el elemento no está en el resultado) o **Put together from
  inside** (deciden los lugares que contiene, cada uno por su cuenta). Una clave o un elemento que solo tiene una versión se copia en el resultado al tomarlo de esa versión. Tomar un objeto o una lista completos de una versión anula lo que hayas elegido
  dentro, pero no para siempre: vuelve a combinarlo desde dentro y recuperarás tus elecciones.
- Los elementos de una **lista** no tienen nombre, así que se emparejan según lo que son: primero los datos idénticos, después los que tienen el mismo `uuid`, `id` o `name`, luego los que más se parecen, y lo que sobre en igual número y
  del mismo tipo se considera modificado. Cuando la suposición sea errónea, usa **Dividir** para separar un elemento en los de cada versión, o **Hacer coincidir con…** para unirlo a otro elemento con el que no tenga ninguna versión en común.
- **Abrir** (o un doble clic) permite trabajar con un solo lugar: la ruta que aparece sobre el árbol te lleva de vuelta hacia arriba.
- La pestaña **Texto** muestra como texto los datos del lugar abierto: los datos del agente se pueden **editar**, los demás son solo de lectura (el libro, el inicio de la ejecución, el resultado), y **Mostrar la diferencia con** marca palabra
  por palabra lo que difiere. Lo que escribas se comprueba como JSON cuando vuelves al árbol, cambias lo que se muestra, abres otro lugar o tomas el resultado; si no es JSON válido, te quedas donde estás, se te indica qué está mal y no se cambia
  nada. Un texto válido sustituye los datos del agente en ese lugar y todo lo que contiene se vuelve a comparar.
- **Empezar de nuevo** olvida lo que decidiste y escribiste; **Tomar el resultado** entrega el resultado a la revisión, donde pasa a ser el texto que se aplicará (la línea queda como la dejaste mientras la revisión esté abierta).

La revisión también tiene **Usar el del agente** y **Usar el del libro** para un campo así, para tomar una de las dos versiones tal como está, y **Empezar de nuevo** para volver a los datos combinados.

![Los datos del esquema de arco en la revisión, con Combinar datos JSON](../images/agent-review-json.png)

Un lorebook que usan otros libros está marcado como **Compartido**: el cambio va al propio lorebook, así que los demás libros también lo reciben. Aparece desmarcado al principio.

Los cambios se aplican al libro **en el mismo lugar**: las partes conservan sus direcciones, los demás libros conservan sus vínculos con un lorebook, y lo que el agente eliminó va a la papelera. Primero se hace una **copia de seguridad del libro tal como estaba**
(está entre las copias de seguridad del libro, con sus lorebooks), y los cambios se hacen todos juntos o no se hace ninguno. **Mostrar la rama en la que terminó el agente** también cambia el libro a la rama en la que estaba el agente, cuando está
entre lo que aplicaste. Los resúmenes de las partes editadas quedan desactualizados, como tras una edición a mano; los resúmenes propios del agente se toman tal como están.

Cuando los cambios se aplican, la ejecución queda como *Aplicada* y se eliminan su copia y sus puntos de control. **Descartar el resultado** desecha la copia y deja el libro como está. Mientras no hagas una de las dos cosas, el agente tiene una ejecución sin terminar y
no puede empezar otra.

<a id="the-copy-of-the-book"></a>

### La copia del libro

La pestaña **Copia del libro** muestra el libro en el que trabaja el agente, para leerlo: la **historia**, una rama cada vez (elige la rama arriba; cada parte con su número, qué swipe es entre los demás que siguen a la misma parte, sus palabras, la ambientación de la escena,
el punto de vista y, plegados, sus instrucciones y su resumen), y los **lorebooks** con sus entradas (elige una para ver su contenido, nota, etiquetas y ajustes). No es una ventana de tu libro: nada de lo que hay en ella se puede cambiar, no se hace ninguna copia de seguridad
de la copia y ninguna extensión ve un libro abierto. Se lee cuando abres la pestaña y cuando pulsas **Actualizar**, también mientras el agente trabaja, así que muestra lo que el agente ha escrito hasta ese momento. Está disponible mientras la ejecución tiene su copia
(no después de que el resultado se haya aplicado o descartado).

![La pestaña Copia del libro](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnóstico

La pestaña **Diagnóstico** cuenta lo que hizo la ejecución a partir de su transcripción, para averiguar qué necesita un agente de sus herramientas y de su prompt. Funciona con cualquier ejecución, también con una antigua (elígela primero en **Ejecuciones**), y se genera cuando abres la pestaña y cuando pulsas **Actualizar**.

![La pestaña Diagnóstico](../images/agent-diagnostics.png)

- **Resumen general**: rondas y llamadas, cuántas llamadas fallaron, el tiempo del modelo, de las llamadas y de las pausas (un intervalo de 30 minutos o más entre dos pasos es una pausa, no trabajo), el contexto en su máximo y al final, los tokens, las compactaciones, tus mensajes y los avisos que el ejecutor dio al agente (una llamada ilegible, demasiadas llamadas, un contexto lleno).
- **Herramientas**: para cada herramienta, las llamadas, los errores, los resultados que se recortaron, cuántas veces fue la única llamada de una ronda, los caracteres que escribió el agente, cuántas llamadas pasaron un texto como `@file:` o `@result`, cuántas escribieron por completo un texto largo (300 caracteres o más) y cuántas de esas lo copiaron de un resultado que el agente acababa de recibir, los tokens de sus resultados (aproximados, a partir de los caracteres), la proporción sobre todos los resultados, el resultado más largo y el tiempo.
- **What the requests reported**: se registra mientras la ejecución trabaja, así que solo existe para ejecuciones hechas después de que se añadiera (una ejecución anterior indica que no tiene nada): cuánto esperaron las solicitudes la primera palabra (el servidor leyendo el prompt, así que un tiempo corto significa que su caché estaba caliente), cuánto tardaron en escribirse las respuestas y cuántos tokens por segundo, cuánto del prompt no volvió a leer el servidor (la caché; llama.cpp y OpenAI lo informan), cuánto de las respuestas fue razonamiento, por qué terminaron las respuestas (`length` significa que el límite de una respuesta la cortó), las llamadas que escribió el modelo y que no se hicieron (repeticiones, los límites, las políticas de lotes), el tiempo que las solicitudes esperaron un sitio, los resúmenes escritos y lo que costaron, y lo mismo para cada bloque de 25 rondas.
- **What the model wrote**: los caracteres de los argumentos, del texto junto a las llamadas y del razonamiento, en total y para cada bloque de 25 rondas con el tiempo del modelo, para ver adónde va su producción y si dejó de usar `@file` en algún momento. **Longest arguments** muestra el comienzo de las llamadas más grandes, con la ruta en el caso de una herramienta de archivos.
- **Rounds lost to a pattern**: la misma herramienta llamada ronda tras ronda (tres o más), marcada cuando justo antes hubo una búsqueda; y las llamadas repetidas con los mismos argumentos. Muestran dónde una herramienta que admita muchos elementos, o más llamadas en una respuesta, ahorraría rondas.
- **Errors** con los argumentos de la primera llamada que recibió cada mensaje (para ver qué envió el modelo cuando una llamada falló), los **biggest results**, las **slowest rounds**, las **compactions** y los **sub-agents** con las herramientas que llamó cada uno.

**Descargar** da el informe en Markdown, **Descargar JSON** en JSON, y **Copiar** pone el Markdown en el portapapeles. Los tiempos son los intervalos entre las filas almacenadas, así que son aproximados: el tiempo de una respuesta incluye la espera hasta que haya un sitio libre en el modelo.
<a id="the-context"></a>

### El contexto

La pestaña **Contexto** muestra lo que el modelo lee con su **próxima solicitud**, desglosado, para que puedas ver adónde van los tokens y depurar un agente que se comporta de forma extraña. Se genera cuando abres la pestaña y cuando pulsas **Actualizar** (no mientras la ejecución trabaja: cuenta los tokens de cada parte).

- Tres gráficos: los **tipos de partes** frente al límite del contexto (el prompt del agente, tus instrucciones, las notas del ejecutor, las definiciones de las herramientas, el resumen de una compactación, tus mensajes, las respuestas del agente, los resultados de sus llamadas y lo que queda libre), **cada parte en el orden en que se envía** (una barra por cada una, con el color de su tipo: una herramienta cuya descripción es enorme o un resultado que llena el contexto destacan a la vista) y el **contexto en cada respuesta del modelo**: una barra apilada con aquello de lo que estaba hecho (los mismos tipos, estimados), el tamaño que el modelo **comunicó** como una línea y el límite como una línea discontinua. Donde la línea está por encima de las barras, el modelo contó más que la estimación (imágenes, el formato del proveedor); una barra que baja indica una compactación o un retroceso.
- Una **tabla de las partes** con el tipo, el nombre, los tokens y la proporción del contexto. Elige una fila para leer **exactamente el texto que se envía al modelo** en esa parte: una sección del mensaje de sistema, la descripción y los parámetros de una herramienta, un mensaje, los argumentos de una llamada o el resultado de una.
- **Descargar** entrega todo el contexto en un solo archivo Markdown (el mensaje de sistema con sus secciones, cada herramienta con su descripción y su esquema, la conversación mensaje a mensaje, cada texto en un bloque de código), **Copiar** pone el mismo texto en el portapapeles.

![La pestaña Contexto](../images/agent-context.png)

Los tamaños de las partes son estimaciones; el número que comunicó el modelo es el real (la solicitud y su respuesta). En el gráfico de las respuestas, el prompt, las instrucciones y las herramientas son como están ahora (una respuesta antigua puede haber tenido otros si los cambiaste), mientras que la conversación es como era entonces: un resumen sustituyó lo que había antes de él, y aquello sobre lo que volvió un retroceso ha desaparecido de las respuestas posteriores (una compactación que a su vez se retrocedió no se recupera, por lo que las barras posteriores a ella son un poco más pequeñas de lo debido). El mensaje de sistema y las herramientas son los que usaría la próxima solicitud, así que un cambio en el prompt, las instrucciones o los comandos permitidos se ve enseguida. Los mensajes son la transcripción tal como está almacenada, sin lo que añade una reanudación (un «sigue», las respuestas a las llamadas que una interrupción dejó abiertas). El razonamiento no forma parte del contexto (no se le devuelve al modelo) y las imágenes aparecen con sus nombres de archivo. Lo que sustituyó una compactación tampoco está en el contexto; la pestaña **Ejecución** y la descarga de **Ejecuciones** todavía lo tienen.

<a id="checkpoints"></a>

## Puntos de control

Un **punto de control** es un punto de restauración de la copia de trabajo de la ejecución (las partes, los resúmenes, los lorebooks y los datos de las extensiones, con los identificadores que se dieron al agente) y del
espacio de trabajo del agente, para que un trabajo que salió mal se pueda deshacer: el agente vuelve atrás con `checkpoint_restore`, o lo haces tú en la pestaña **Puntos de control** de la consola. Quién los crea:

- **Inicio de la ejecución**, creado cuando comienza la ejecución. Nunca se descarta por rotación.
- **Automático**, creado por el ejecutor antes de una ronda en la que el agente llama a algo que puede cambiar el libro o el espacio de trabajo (un comando que no es una simple lectura, o una herramienta de archivos que escribe), y solo cuando algo
  ha cambiado desde el último punto de control. Se conservan los cinco últimos; el más antiguo desaparece cuando se crea uno nuevo.
- **Hecho a propósito**, por el agente con `checkpoint` (se le indica que cree uno antes de un paso arriesgado) o por ti con **Guardar un punto de control**. Permanecen hasta que se eliminan.

![La pestaña Puntos de control](../images/agent-checkpoints.png)

Todos los puntos de control de una ejecución comparten una **cuota** que el administrador fija en el [permiso](administration/permissions.md#settings-of-a-permission) (100 MB si se deja vacía). Una parte se reserva para los automáticos, de modo que el
agente no pueda agotarla; un punto de control hecho a propósito que no cabe se **rechaza**, no se elimina nada a espaldas de quien lo pidió. El agente recibe entonces la lista y elimina lo que no necesita
(no el punto de control del inicio, ni el más reciente); tú puedes eliminar cualquiera en la pestaña. Cada uno es un archivo comprimido (un ZIP del libro en JSON, los pares y los archivos del espacio de trabajo) que puedes **descargar**.

**Restaurar** vuelve a crear la copia de trabajo a partir del punto de control: es una copia nueva, la antigua se elimina, el espacio de trabajo es el guardado (los archivos escritos después han desaparecido) y los identificadores que tiene el agente para los elementos
que estaban allí siguen funcionando. Antes se guarda el estado anterior como punto de control automático, si hay sitio, para que la restauración se pueda revertir. Una restauración tarda más o menos lo mismo que el inicio de una ejecución (medio minuto para un libro
de dos mil partes). Puedes restaurar mientras el agente no está trabajando; el agente restaura por sí mismo entre dos rondas y se le informa de lo que se ha recuperado. Los puntos de control desaparecen cuando la ejecución suelta su copia.

**Retroceder** es una restauración que además lleva atrás la *conversación*. Una restauración por sí sola deja al agente recordando un trabajo que ya no está en el libro, así que una ejecución que quieras encaminar en otra dirección necesita un retroceso: la copia de trabajo y el espacio de trabajo vuelven al punto de control, los mensajes posteriores al lugar donde se creó el punto de control quedan atenuados en la transcripción (todavía puedes leerlos, y la exportación los incluye) y el agente deja de leerlos, y un aviso le explica al agente lo que ha pasado, para que vuelva a hacer el trabajo si aún es necesario. La ejecución tiene que estar en pausa o detenida (primero pon en pausa un agente que te esté esperando); después pulsas **Reanudar** y continúa a partir del aviso. Solo se puede retroceder a un punto de control mientras su lugar en la conversación siga formando parte de ella: tras un retroceso a un punto de control anterior, los posteriores (de la conversación que se deshizo) solo se pueden restaurar. Un punto de control creado antes de que existiera el retroceso no conoce su lugar y solo se puede restaurar. Lo que hizo una compactación después del punto de control se deshace con el retroceso; el agente vuelve a leer los mensajes que la compactación había sustituido.

**Volver a un mensaje.** No tienes que elegir un punto de control: cada mensaje que escribiste al agente tiene debajo un botón **Retroceder** en la transcripción de la pestaña **Ejecución**. Lleva la conversación a antes de ese mensaje: el agente olvida el mensaje y todo lo que vino después, y la copia de trabajo y el espacio de trabajo vuelven al punto de control más reciente que se creó antes de él (el ejecutor crea uno antes de cada ronda que cambia algo, así que normalmente queda justo en el mensaje). El estado de una ejecución solo se conoce en sus puntos de control, así que, cuando el más cercano es anterior al mensaje, los mensajes que hay entre ese punto de control y el tuyo también se olvidan; la confirmación indica de qué punto de control se trata y cuántos mensajes se van. Los mensajes olvidados permanecen en la transcripción, atenuados. El botón funciona mientras el agente te espera (se le pone en pausa para ello), está en pausa o se detuvo y se conservó; mientras el agente trabaja está desactivado. Después pulsas **Reanudar** en la ejecución, y continúa a partir del aviso.
<a id="creating-and-editing-an-agent"></a>

## Crear y editar un agente

**Nuevo agente** abre la misma ventana que **Editar**:

![La ventana de un agente nuevo](../images/agent-dialog.png)

| Campo | |
|---|---|
| **Nombre** | Obligatorio. |
| **Activado** | Un agente desactivado no se puede iniciar; sus ejecuciones existentes no se tocan. |
| **Libro** | El libro en el que trabaja el agente, obligatorio. Solo se ofrecen los libros que no tienen agente, y el libro de un agente no se puede cambiar después. Un [agente de lorebook](#lorebook-agents) tiene aquí **Lorebook** en su lugar, con las mismas reglas. |
| **Modelo**, **Protocolos** | El modelo y el protocolo con los que habla el agente. Ambos, o ninguno; un agente sin ellos no se puede iniciar. |
| **Escribir el libro con el modelo del agente** | Activado (por defecto): los comandos que hacen que un modelo escriba algo (el siguiente turno, los swipes, los resúmenes y los comandos de extensiones como Lore Generator y Arc Outline) usan el modelo de arriba, sea cual sea el modelo de tu libro. Desactivado: usan el modelo de tu libro (un comando de extensión recurre a tu modelo por defecto de [Settings](account.md) cuando el libro no tiene ninguno). Así es como se mezclan modelos: uno potente que piensa y otro más barato o más fluido que escribe. Un comando puede además indicar otro perfil de modelo del agente. |
| **Llamadas en una misma respuesta** | Cuántas de las llamadas que el agente escribe en una respuesta se realizan. *Todos juntos, ignorando las políticas de lote*: todas las llamadas (lo más rápido). *Juntos, los comandos marcados como Solo por separado* (por defecto): las llamadas se realizan juntas, pero un comando cuya columna **Lote** dice *Solo*, como el que hace una llamada a un modelo, se realiza en una respuesta propia, y se avisa al agente. *Una llamada por respuesta*: solo se realiza la primera llamada y el agente escribe la siguiente después de haber leído el resultado; es más lento (cada llamada es un turno aparte, con el razonamiento del modelo), pero puede reaccionar a cada resultado. Un **error siempre termina la respuesta**, en todos los modos: las llamadas posteriores a la que ha fallado no se realizan (se responden con «not made because an earlier call failed») y el agente lee primero el error. |
| **El modelo ve imágenes** | Márcalo cuando el modelo admita imágenes (la API del modelo no lo indica, así que lo indicas tú). El agente tiene entonces `view_image` y puedes adjuntar imágenes a tus mensajes; sin ello nunca recibe una imagen. |
| **Idioma** | El idioma de todo lo que lee el agente: las descripciones de sus comandos, sus resultados y sus errores, y los textos integrados de la ejecución (su prompt del sistema predeterminado, los avisos de la ejecución, el prompt de compactación) cuando existen en ese idioma (inglés, japonés, chino); el [idioma de los prompts](account.md#prompt-language) de tus ajustes no se aplica a los agentes. El inglés es el predeterminado y la opción más segura, porque los comandos y sus parámetros están en inglés sea cual sea el idioma (las descripciones en otro idioma mezclan ambos), y los modelos, sobre todo los pequeños, usan las herramientas con más fiabilidad así. La lista contiene los idiomas instalados en la aplicación (una extensión puede añadir uno, como la localización al chino). **No tiene nada que ver con el idioma del libro**: al agente se le dice que escriba el texto del libro en el idioma del libro, que puede consultar con `get-book-info`. Una ejecución conserva el idioma con el que se inició; un cambio se aplica a la siguiente ejecución. |
| **Comandos destructivos** | Qué ocurre cuando el agente quiere usar un comando que modifica o elimina datos: *Ejecutarlos*, *Preguntar antes* (una [ventana](#asking-you) te pide que lo apruebes) o *Rechazarlos*. |
| **Máximo de turnos**, **Presupuesto de tokens de una ejecución**, **Context limit** | Límites opcionales de una ejecución. El límite que te haya dado tu administrador se aplica en cualquier caso. |
| **Máximo de subagentes** | Cuántos [subagentes](#sub-agents) puede tener el agente trabajando a la vez, de 0 a 10. Vacío o cero significa ninguno. |
| **Modelos para subagentes** | Los [modelos](#models-for-sub-agents) con los que puede ejecutarse un subagente, y si puede ejecutarse con el principal. |
| **Compact at (% of context)** | Cuando el contexto del modelo supera esta proporción de su límite y el agente no ha [compactado su trabajo](#running-a-command-yourself) por sí mismo, lo hace la ejecución: el agente escribe el resumen de su trabajo anterior, que lo sustituye. Vacío es 90, cero es nunca (la ejecución se detiene entonces cuando el contexto está lleno); en otro caso, de 50 a 99. |
| **Prompt del sistema** | Lo que se le dice al agente que sea. Déjalo vacío y el agente sigue el predeterminado (el tuyo de [Settings](account.md#templates), si no el de tu administrador, si no el integrado), que se muestra en gris. El icono de información tiene **Insertar la plantilla predeterminada**, que rellena el campo con el predeterminado para que puedas editar una copia; vacía el campo otra vez para volver a seguir el predeterminado. |
| **Prompt de compactación** | Lo que se le pide al agente cuando lo [`/compact`](#running-a-command-yourself): que escriba el resumen que sustituye a su trabajo anterior. Vacío sigue el predeterminado, como el prompt del sistema, con el mismo icono de información. |
| **Instrucciones (agents.md)** | Tus instrucciones para el agente, que se añaden a su prompt en cada ejecución. El agente puede leerlas, pero nunca cambiarlas. Vacío sigue tu valor predeterminado de [Settings](account.md#templates), si tienes uno (se muestra en gris); si no, no hay ninguna. El icono de información tiene **Insertar la plantilla predeterminada**, que rellena el campo con tu valor predeterminado para que puedas editar una copia. Debajo, una línea indica cuánto pesan el prompt, las instrucciones y los comandos marcados en **cada solicitud**, en tokens (una estimación, con las herramientas para archivos y para la ejecución y las notas del ejecutor aparte, que se suman). |
| **Comandos permitidos** | Ver más abajo. |

![Los prompts del agente y las indicaciones de la plantilla predeterminada](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Comandos permitidos

Al agente solo se le ofrecen los comandos que marques. La tabla muestra todos los comandos con su efecto (*Destructivo* modifica o elimina
datos, *No destructivo* solo lee o añade). El cuadro **Selección** marca muchos a la vez: **Todos**, **Ninguno** o **Todos los no destructivos**
(el predeterminado para un agente nuevo), o un rol; si marcas un comando por tu cuenta, la selección pasa a ser *Personalizada*. El campo **Buscar comandos** situado encima de la tabla muestra solo los comandos que contienen todas las palabras que escribas (en cualquier orden, en el nombre o en la descripción); la selección sigue aplicándose a todos los comandos, también a los ocultos. Los comandos que aporta una extensión siguen permitidos
cuando la extensión no está cargada, simplemente no los ves. La columna **Lote** indica si el comando se usa *Juntos* con otras llamadas en una misma respuesta o *Solo* (un comando que hace una llamada a un modelo, como `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` o la compactación, va solo; ver **Llamadas en una misma respuesta** más abajo). Todas las columnas se pueden redimensionar. La columna **Tokens** indica lo que la definición del comando (su nombre, descripción y parámetros) añade a cada solicitud del agente, y
la línea situada debajo de las instrucciones suma los marcados: el conjunto completo ronda los 20 000 tokens, así que una selección más pequeña (un rol) deja más espacio en el contexto para el trabajo.

![Los comandos permitidos, con los roles del cuadro Selección](../images/agent-commands.png)

Los roles son conjuntos de comandos para una tarea. Todos pueden leer el libro y los lorebooks (todos los comandos que solo leen, también los de las extensiones), y ninguno puede eliminar datos:

| Rol | Además de leer |
|---|---|
| **Auditor** | Nada: comprobaciones de continuidad, auditorías de nombres y términos, informes. |
| **Guardián del lore** | Crea y actualiza entradas de lorebook y lorebooks, sus etiquetas y sublorebooks. |
| **Editor** | Edita partes y añade texto al final de ellas, establece sus campos, mantiene los resúmenes (también hace que el modelo los vuelva a escribir) y la información y las etiquetas del libro. |
| **Redactor** | Añade partes y ramas, edita y añade texto al final, deja que el modelo escriba el siguiente turno (`/next`, `/swipe`), mantiene los resúmenes, y crea y actualiza entradas de lorebook de lo que inventa. |

Cada comando marcado añade su definición a cada solicitud, así que un rol es también la forma más barata de conseguir un prompt pequeño para un modelo poco capaz.
<a id="on-a-phone"></a>

## En un teléfono

El diseño para teléfono tiene una pestaña **Agentes** en el panel lateral, para los usuarios que pueden usar agentes, con el número de agentes que te necesitan junto a su nombre. Cada agente es una tarjeta con su nombre, su estado y los botones de la tabla (pasan a varias líneas). Las ventanas —la consola, la revisión, la configuración del agente— llenan la pantalla, y la revisión muestra la tabla encima del detalle del elemento. Todo funciona como en el escritorio, solo que más pequeño. La consola está pensada para manejarla con el pulgar:

![La pestaña Agentes en un teléfono](../images/phone-agents.png)

![La consola en un teléfono](../images/phone-agent-console.png)

![La pestaña Agentes en un teléfono](../images/phone-agents.png)

![La consola en un teléfono](../images/phone-agent-console.png)

- **Las pestañas son iconos** (run, runs, workspace, checkpoints, context, book copy, sub-agents, diagnostics); el título de la ventana indica cuál está abierta.
- **Pause, Pause now, Resume, Finish y Stop son botones de icono en la parte inferior, y solo se muestran los que se pueden usar en ese momento**; **Review changes** conserva su texto, porque es lo que espera una ejecución terminada. **Refresh** y **Close** son iconos en la cabecera.
- **El cuadro de mensaje es de una sola línea**, con los iconos **Enviar** y **Adjuntar imagen** al lado. La **command line** (el icono de terminal) permanece oculta hasta que la abres, para que el teclado no tape la transcripción sin necesidad. Los mensajes de la transcripción usan todo el ancho.
- **Las tablas son listas de tarjetas**: una ejecución, un punto de control, un comando de la configuración del agente y un elemento de la revisión muestran cada uno su nombre y su estado, con los detalles debajo y sus botones más abajo, en lugar de columnas. Los archivos del espacio de trabajo muestran su tamaño debajo del nombre, y la barra de herramientas del espacio de trabajo son iconos. La tabla de contexto conserva el número, el nombre y los tokens; el tipo y la proporción de una parte aparecen debajo del texto de la parte que elijas.

- **La barra superior muestra quién te espera.** Mientras el panel lateral está cerrado, un número rojo en la barra superior (junto al título de la parte abierta) cuenta los agentes que te necesitan, igual que lo hace el distintivo de la pestaña **Agentes** en el panel lateral; tócalo para ir a la pestaña **Agentes**. Está oculto cuando nadie espera, mientras el panel lateral está abierto y en la propia pestaña Agentes.
- **Desliza para pasar de una parte a otra.** Un deslizamiento lateral sobre el contenido lleva a la siguiente parte del panel lateral (deslizando hacia la izquierda) o a la anterior (hacia la derecha). No hace nada con el panel lateral abierto o mientras la aplicación bloquea la navegación, y un toque que empieza en un campo de texto, una tabla o cualquier cosa que se desplace lateralmente queda para ese elemento.

Para trabajar mucho rato con la transcripción o la revisión, una pantalla más grande sigue siendo más cómoda.

<a id="cloning"></a>

## Clonar

**Clone** pide un nombre y un libro que no tenga agente (un lorebook que no tenga ninguno, en el caso de un agente de lorebooks), y copia la definición del
agente y sus archivos (no sus ejecuciones) a un nuevo agente de ese libro. Puedes tener tantos agentes, clones incluidos, como permita tu administrador (cinco, salvo que fije otro número);
al llegar al límite, **Nuevo agente** y **Clone** están desactivados y explican por qué.

![Clonar un agente](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Agentes de lorebooks

Un **agente de lorebooks** trabaja en uno de tus lorebooks y sus sublorebooks, no en un libro: ordena el lore, fusiona las entradas sobre
el mismo tema, divide las que mezclan temas, completa lo que falta a partir de lo que le cuentes, copia un lorebook para empezar una variante,
etc. Lo creas y lo ejecutas en la pestaña **Agentes de lorebooks**, y todo lo demás es como en un agente de un libro: la ejecución, la
[consola](#the-console), los [puntos de control](#checkpoints), la [revisión](#reviewing-the-result) y el [bloqueo](#the-book-is-locked).

- **Su lorebook.** Un lorebook tiene como máximo un agente, y el lorebook de un agente no se puede cambiar después. Puede ser el lorebook de un libro,
  un sublorebook de uno de ellos o un lorebook que ningún libro usa; el agente trabaja en él y en todos sus sublorebooks. Un agente de libro de un libro que usa
  el lorebook y el agente de lorebooks no pueden ejecutarse a la vez: el segundo se rechaza mientras el primero lo tenga bloqueado.
- **Su copia.** La ejecución trabaja en una copia oculta del lorebook y sus sublorebooks. No contiene ninguna historia: la pestaña
  **Copia del lorebook** de la consola muestra solo los lorebooks.
- **Sus comandos.** Solo se le ofrecen los comandos de los lorebooks: listar, leer, buscar, crear, actualizar, mover, copiar,
  fusionar y eliminar entradas y lorebooks, sus etiquetas y sublorebooks, y los comandos de lorebooks de las extensiones (como los del
  Lore Generator). La lista de **Comandos permitidos** de su ventana solo tiene estos.
- **Su prompt.** Un prompt de sistema vacío va a continuación de un prompt integrado escrito para lorebooks (los prompts predeterminados de tu configuración y del
  administrador son para agentes de libro, así que no se aplican); tus instrucciones predeterminadas tampoco se aplican. Escribe las entradas en el
  idioma de las entradas que ya existen.
- **Incorporar el resultado.** La revisión enumera los lorebooks y las entradas que ha cambiado, añadido y eliminado, y tú incorporas al lorebook lo que
  quieras. No se hace ninguna copia de seguridad de un libro: una entrada o un lorebook eliminados van a la papelera.
- **Eliminar el lorebook** elimina su agente.

<a id="content-ratings"></a>

## Clasificaciones de contenido

Un agente solo recibe el lore que todos los modelos con los que puede hablar tienen permitido recibir: sus modelos (el principal y los de
sus [subagentes](#sub-agents)), y el modelo del libro cuando no usa uno propio. Decide el
**Límite de clasificación del contenido** más estricto de todos ellos (consulta [Clasificaciones de contenido](lorebooks/lorebooks.md#content-ratings)). Los
lorebooks con una clasificación superior permanecen en la copia de trabajo tal como están, pero el agente no los ve: no puede listarlos, leerlos,
buscar en ellos, cambiarlos ni eliminarlos, y la revisión no muestra ningún cambio en ellos. Un agente cuyos modelos no tienen límite lo ve
todo.

Lo mismo vale para las entradas y las [secciones](lorebooks/entries.md#sections) con una clasificación superior al límite: el agente lee y
cambia solo las secciones que ve (`set-lore-section`, `rename-lore-section`, `delete-lore-section`; con una sección
visible también `update-lore-entry`), las demás permanecen como están, y no puede eliminar una entrada que tenga secciones que no
ve. Cuando incorporas los cambios, cada sección de una entrada modificada es un campo aparte (su texto y su
clasificación), así que puedes incorporar unas secciones y dejar otras.

<a id="lore-notes-of-an-imported-book"></a>

## Notas de lore de un libro importado

Después de [importar](books/story-editor.md#after-an-import) un manuscrito, la aplicación ofrece un agente que recoge el lore del libro:
**Take lore notes with an agent...** (el mismo elemento está en el menú de configuración ⚙ de una historia, **Análisis**). Primero pregunta:

![La pregunta antes de que el agente empiece](../images/lore-notes-confirm.png)

Después crea un agente
llamado **Lore notes** para el libro, con el modelo y el protocolo del libro, y lo inicia (se abre su consola).

- Lee la historia desde la primera parte hasta la última, unas pocas partes cada vez, y guarda sus notas en los archivos de su espacio de trabajo
  (personajes, lugares, cosas, términos) para poder continuar después de una pausa. Los resúmenes le ayudan a orientarse; las partes son su fuente.
- Luego escribe una entrada por cada personaje, lugar, cosa, grupo o término en el lorebook del libro (se crea un lorebook para el libro
  cuando no tiene ninguno), con los nombres que usa la historia como filtro, en el idioma del libro. Añade datos a una entrada que ya existe y no
  escribe lo mismo dos veces.
- Puede leer la historia y los lorebooks y escribir entradas; no puede cambiar la historia ni eliminar nada.

Es un agente como cualquier otro: el libro está [bloqueado](#the-book-is-locked) mientras trabaja, trabaja sobre una [copia](#the-working-copy), y lo que
ha escrito solo es tuyo después de que lo [revises](#reviewing-the-result) y lo incorpores. Lee las entradas antes de hacerlo: solo sabe lo que
dice el texto, y un libro largo cuesta muchas solicitudes. Las instrucciones son las del agente (**Editar** las muestra, y puedes cambiarlas antes de volver a iniciarlo).
Se rechaza cuando no tienes permiso para usar agentes, cuando el libro no tiene modelo y cuando el libro ya tiene un agente (un libro tiene uno).
<a id="the-book-is-locked"></a>

## El libro está bloqueado

Mientras una ejecución de un agente está trabajando o esperándote, **su libro está bloqueado**: puedes leerlo, pero nada lo cambia, de modo que el agente nunca
trabaja sobre un texto que se mueve por debajo de él. La lista de libros no abre un libro bloqueado, sino que te indica qué agente lo tiene, y
se rechazan la generación, la edición, buscar y reemplazar, los resúmenes y el borrado del libro. Usa **Pausar** o **Detener** en la ejecución para volver a editar el libro;
una ejecución en pausa, detenida o terminada no lo bloquea.

![Un libro en el que trabaja un agente en la lista de libros](../images/agent-locked-book.png)

Los **lorebooks del libro** se bloquean con él: el lorebook que usa el libro y sus sublorebooks. En la pestaña Lorebooks, un lorebook así se
muestra como en un teléfono, como texto sin formato y sin ninguna posibilidad de edición, con una nota que dice qué agente lo tiene; **Actualizar** vuelve a mostrarlo para
editarlo después de que hayas pausado o detenido la ejecución. Los demás lorebooks no se ven afectados. Una ejecución de un [agente de lorebook](#lorebook-agents) bloquea su lorebook y los sublorebooks de este de la misma manera.

<a id="agents-and-folders"></a>

### Agentes y carpetas

Un libro de una [carpeta](books/folders.md) en el que trabaja un agente conserva su lugar y sus ajustes: mover o borrar una carpeta que esté por encima de él, y
cambiar un ajuste que dicha carpeta transmite (idioma, plantillas, punto de vista, tiempo verbal, estilo, prompts), se rechaza indicando el nombre del libro
y el agente. Cambiar el nombre de una carpeta, o su descripción, no se rechaza. Una ejecución en pausa, detenida o terminada libera el libro.

![El lorebook de un libro en el que trabaja un agente](../images/agent-locked-lorebook.png)
