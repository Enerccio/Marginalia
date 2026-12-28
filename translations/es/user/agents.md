---
label: Agentes (experimental)
order: 958
icon: cpu
---

# Agentes (experimental)

!!!warning Experimental
Los agentes son nuevos en la versión 1.4.0 y se han usado poco con modelos reales. Es posible que encuentres asperezas: llamadas a herramientas que un modelo poco capaz hace mal,
ejecuciones que gastan más tokens de lo que esperabas, una pantalla de revisión que da más trabajo del que debería y un comportamiento que cambia
de una versión a otra. Tu libro está protegido (el agente trabaja sobre una copia, el resultado se revisa y se hace una copia de seguridad antes de
aplicarlo), pero **haz tu propia copia de seguridad de un libro antes de adoptar el resultado de un agente**, fija un presupuesto de tokens y vigila las
primeras ejecuciones en la [consola](#the-console). Se agradecen los informes sobre lo que haya salido mal.
!!!

Un **agente** es un modelo que trabaja por su cuenta en uno de tus libros durante mucho tiempo y usa como herramientas los [comandos](commands/index.md)
que le permitas: puede leer la historia, contrastarla con el lorebook e informarte. La pestaña **Agentes de libros** es
donde los creas, defines qué puede hacer cada uno, inicias y detienes sus ejecuciones, hablas con ellos en la [consola](#the-console) y los clonas.
La pestaña **Agentes de lorebooks** es lo mismo para los agentes que trabajan sobre un lorebook en lugar de un libro; consulta [Agentes de lorebooks](#lorebook-agents).

**Iniciar** pone en marcha al agente: trabaja en segundo plano, ronda a ronda, llamando a los comandos que permitiste y a sus propias herramientas de archivos, hasta que
termina, te hace una pregunta, alcanza un límite o tú lo pausas o lo detienes (consulta [Una ejecución](#a-run)). Trabaja sobre una [copia](#the-working-copy) oculta del
libro, de modo que tu libro no se toca mientras trabaja (el propio libro queda [bloqueado](#the-book-is-locked)); cuando termina, [revisas su resultado](#reviewing-the-result) y adoptas lo que quieras.

Las pestañas solo aparecen si un administrador te ha concedido el [permiso](administration/permissions.md) **Agentes** (los administradores siempre
lo tienen, pero los límites son los mismos que para todos: los predeterminados, salvo que rellenen los ajustes de su propio permiso; por eso, un administrador que necesite más agentes, más ejecuciones o más espacio en el área de trabajo lo configura ahí; un límite modificado llega a una ejecución en curso cuando se pausa y se reanuda). En un teléfono, cada agente es una tarjeta con los mismos botones; consulta [En un teléfono](#on-a-phone).

<a id="the-table"></a>

## La tabla

| Columna | |
|---|---|
| **ID del agente** | El identificador del agente. |
| **Nombre** | El nombre que le diste. |
| **Libro** | El libro en el que trabaja el agente. |
| **Estado** | Lo que está haciendo su ejecución: *En ejecución*, *Te espera*, *Espera aprobación*, *Pausándose*, *En pausa*, *Deteniéndose*, *Detenida, resultado conservado*, *Terminada, espera la revisión*, *Aplicada*. Un agente sin ejecución indica *No se está ejecutando*, o *Desactivado* cuando está apagado. |
| **Última ejecución** | Cuándo empezó la ejecución más reciente del agente; *nunca* para un agente sin ejecuciones. |

![La pestaña Agentes](../images/agents-tab.png)

Encima de la tabla, dos campos filtran la lista: **Nombre** y **Libro** muestran solo los agentes cuyo nombre, o cuyo libro, contiene todas las palabras que escribas, en cualquier orden y sin distinguir mayúsculas de minúsculas. Los encabezados **Nombre**, **Libro**, **Estado** y **Última ejecución** ordenan la tabla (púlsalos de nuevo para invertir el orden; los agentes que nunca se ejecutaron aparecen primero cuando la última ejecución está en orden ascendente). En un teléfono, un selector **Ordenar por** sobre las tarjetas las ordena por nombre, por estado o por la ejecución más reciente primero.

Los botones al final de cada fila dependen de la ejecución:

| Botón | |
|---|---|
| **Iniciar** | Abre un menú. **Iniciar de inmediato**: el agente trabaja por su cuenta en su tarea (sus instrucciones) y te enteras cuando te pregunta algo o termina. **Iniciar en la consola**: abre la [consola](#the-console) y le indica al agente que no trabaje todavía, sino que te pregunte enseguida qué quieres que haga; la ejecución se convierte entonces en una [conversación](#a-run) que continúa hasta que pulses **Finalizar**. |
| **Reanudar** | Continúa una ejecución en pausa o detenida (aparece en lugar de **Iniciar**). Pide una nota opcional para el agente; consulta [Reanudar una ejecución](#resuming-a-run). |
| **Pausar** | Pausa una ejecución que está trabajando o esperándote. |
| **Pausar ahora** | Aparece mientras el agente trabaja: lo pausa sin esperar a que termine la ronda; consulta [Pausar y detener](#a-run). |
| **Consola** | Abre la [consola](#the-console) del agente. |
| **Detener** | Pregunta si quieres **conservar el resultado** (la ejecución se podrá reanudar más tarde) o **descartarlo**. |
| **Editar** | Abre el agente. |
| **Clonar** | Copia el agente; consulta [Clonar](#cloning). |
| **Eliminar** | Mueve el agente, con sus ejecuciones, a la [papelera](trash.md). |

Si el agente está desactivado, no tiene modelo o ya tienes todas las ejecuciones simultáneas que se te permiten, no se puede iniciar y se te indica el motivo.

![El menú del botón Iniciar](../images/agent-start-menu.png)

Un agente tiene como máximo una ejecución sin terminar, y un libro tiene como máximo un agente.
<a id="a-run"></a>

## Una ejecución

Una ejecución es el trabajo del agente. Funciona por rondas: se consulta una vez al modelo, este responde con texto y/o con llamadas a sus herramientas, los resultados vuelven a él, y así sucesivamente.
Cada ronda se guarda, así que una ejecución puede pausarse y continuar más tarde, incluso después de reiniciar el servidor. El agente dispone de los comandos que usted le permitió y
de estos propios:

| Herramienta | |
|---|---|
| Archivos | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` en su propio espacio de trabajo (notas que conserva entre ejecuciones). Junto al espacio de trabajo ve el archivo de solo lectura `/AGENTS.md`, con sus instrucciones tal como las tenía al empezar la ejecución, que puede volver a leer cuando quiera y nunca modificar. `list_files` y `grep_files` aceptan un patrón de nombre (`glob`, por ejemplo `*.md` o `chapters/*.md`), `copy_file` copia una carpeta con todo su contenido (una forma rápida de conservar una versión de las notas), `merge_files` une varios archivos en uno sin que el texto pase por el modelo (el último nombre de una ruta puede ser un patrón como `/chapters/*.md`), `unzip_file` descomprime un [archivo zip](#unpacking-a-zip-file) del espacio de trabajo en una carpeta nueva. `replace_in_file` y `regex_replace_in_file` aceptan también una **carpeta** como ruta: cambian todas las apariciones en todos los archivos de texto que contiene (solo los archivos cuyo nombre coincide con `glob`, si se indica) e informan de `path: n replacements` por cada archivo. Se trata de una **simulación** (no se escribe nada, el informe dice qué cambiaría) a menos que el agente pase `dry_run` false; es todo o nada (si un archivo no puede escribirse, no se cambia ninguno) y se rechaza, sin cambiar nada, cuando cambiarían más de `max_files` archivos (100 si el agente no indica otro número). Un solo archivo también puede ser una simulación. `list_command_results` y `save_command_result` conservan el resultado largo de un comando sin que el agente tenga que escribirlo de nuevo: los últimos diez resultados se guardan enteros (el agente ve uno largo recortado), y uno se guarda en un archivo por su número, el más reciente si no se indica ninguno; después el agente pasa el archivo como `@file:/path`. |
| `@file:/path` | No es una herramienta sino una forma de llamar a una: un argumento de texto de un comando que sea exactamente `@file:/notes/chapter.md` se sustituye por el contenido de ese archivo del espacio de trabajo del agente, de modo que el agente puede escribir un texto largo en un archivo una sola vez, comprobarlo y pasarlo a un comando (el resultado muestra la referencia corta en la llamada, el comando recibe el texto). `write_file` y `append_file` lo aceptan también como contenido, lo que copia un archivo o lo añade a otro: un archivo largo puede escribirse por partes, cada una dentro de la respuesta más larga del modelo, y unirse así. |
| `@result` | Como `@file:`, pero para el resultado de un comando: un argumento de texto que sea exactamente `@result` se sustituye por el resultado completo del último comando que llamó el agente, y `@result:3` por el resultado con ese número (`list_command_results` muestra los números). Un texto generado pasa de un comando al siguiente, o a `write_file` y `append_file`, sin que el agente lo escriba. |
| `search_manual`, `read_manual_page` | Consultan el manual de usuario de Marginalia (las mismas páginas que lee el asistente de ayuda): cómo funciona una plantilla de prompt o una macro, qué hace un ajuste de un lorebook. Solo lectura; todos los agentes las tienen. |
| `view_image` | Mira un archivo de imagen de su espacio de trabajo (PNG, JPEG, GIF o WebP): la imagen se muestra al modelo en el siguiente mensaje. Solo la tiene un agente cuyo modelo está marcado como que ve imágenes (**El modelo ve imágenes** en el agente). Una imagen grande se reduce antes de enviarse, un GIF muestra su primer fotograma, y solo las cuatro imágenes más recientes permanecen ante el modelo (una más antigua se convierte en una nota, y el agente puede volver a mirarla). Las imágenes provienen de usted (**Subir archivo**, o [adjuntas a un mensaje](#the-console)); el agente no puede crearlas. |
| Imágenes para comandos | Un comando que envía imágenes a un modelo propio, como [`generate-lore-entry`](extensions/lore-generator.md#commands), acepta un parámetro `images`: una lista de rutas de archivos de imagen del espacio de trabajo (como máximo 8). Quien tiene que ver las imágenes es el modelo del comando, no el del agente, así que el agente puede pasar imágenes aunque su propio modelo no vea imágenes. |
| `update_plan` | Su lista de tareas pendientes. |
| `report` | Un hallazgo para usted (qué encontró, dónde y cuán grave es: *Nota*, *Advertencia* o *Problema*). El agente continúa después; usted lee los hallazgos en la [consola](#the-console) y en la [revisión](#reviewing-the-result), aparte de su informe final. Un hallazgo por llamada, como máximo 200 por ejecución. |
| `get_run_status` | Cuántas rondas y tokens ha usado, cuánto contexto, y la respuesta más larga que puede escribir; su plan; y sus subagentes: una línea para cada uno con su estado, ronda, tokens, lo último que hizo y su tarea. Al agente también se le comunican en su prompt estos límites de su modelo, de modo que escribe un texto largo por partes. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | Sus [puntos de control](#checkpoints): guarda un punto de restauración de la copia de trabajo y de su espacio de trabajo (con una etiqueta), los enumera, muestra qué cambió desde uno (los ajustes, partes, lorebooks y entradas del libro que se añadieron, cambiaron o eliminaron, y los archivos del espacio de trabajo; con una ruta, solo ese archivo o carpeta, y en un archivo de texto las frases que difieren), vuelve a uno (cuando termina la ronda) y elimina uno que no necesita. |
| `get_sync_report` | Solo después de una reanudación que asumió cambios suyos: enumera de nuevo lo que usted cambió en el libro mientras la ejecución estaba en pausa y lo que de ello llegó a la copia del agente; véase [Reanudar una ejecución](#resuming-a-run). |
| `request_compaction` | Compacta su propio contexto: cuando termina la ronda escribe el resumen de su trabajo anterior, como con `/compact`. Se le indica que guarde antes sus notas en un archivo. Véase [Cuando el contexto se llena](#running-a-command-yourself). |
| `ask_user` | Una pregunta para usted. La ejecución espera (*Te espera*). |
| `finish` | Su informe: la ejecución queda *Hecha*. El informe se muestra como motivo del estado. |

Cómo termina una ejecución un tramo de trabajo:

- **Te espera:** el agente respondió sin llamar a ninguna herramienta, o le preguntó algo. Respóndale en la [consola](#the-console).
- **Hecha:** el agente llamó a `finish` (en una ejecución que usted inició *de inmediato*). Una ejecución que inició *en la consola* es una conversación: el informe del agente le llega como una pregunta, la ejecución espera su siguiente mensaje, y solo **Finalizar** en la consola (o **Detener**) la termina. El resultado de una ejecución *Hecha* espera su [revisión](#reviewing-the-result).
- **En pausa**, con el motivo: se alcanzó el límite de rondas, el presupuesto de tokens o el límite de contexto, no se pudo consultar al modelo (un error del
  proveedor, su límite de IA), o se reinició el servidor. **Reanudar** continúa desde la última ronda completa, véase [Cuando el servidor se detiene](#when-the-server-stops).
- **Failed:** el propio ejecutor falló; el motivo dice qué ocurrió.

**Pausar** surte efecto entre dos rondas: primero terminan la solicitud al modelo y las llamadas en curso. Eso puede tardar
mucho (un modelo lento, una generación larga), así que existe **Pausar ahora**: cancela la solicitud al modelo, cuya respuesta se descarta, y la llamada
en curso, responde como no realizadas las llamadas de la ronda que no se hicieron, y la ejecución queda *En pausa* en un instante. Lo que habría
costado la solicitud descartada se pierde; reanude como de costumbre. **Detener** hace lo mismo: no espera a la solicitud ni a la llamada en curso, se cancelan y la ejecución termina de inmediato
(conservada o descartada, según lo que haya elegido).

![La pregunta al detener una ejecución](../images/agent-stop.png)

A un comando en curso se le ordena detenerse, y un comando escrito para poder detenerse (los que escriben con un modelo, buscan y reemplazan) termina de inmediato y deja lo que había
hecho hasta ese momento. Uno que no puede detenerse puede terminar de todos modos; en cualquier caso se le dice al agente que no se sabe si la llamada se realizó, y este comprueba el estado con un comando de lectura
cuando continúa. Los comandos de los subagentes se cancelan del mismo modo cuando la ejecución se pausa, se detiene o se le envía un mensaje de inmediato.

Mientras el agente espera un lugar libre en su modelo (véase [Un modelo, varios agentes](#one-model-several-agents)) está *En ejecución*; un **Pausar** o **Detener** pone fin a esa espera de inmediato.
<a id="the-console"></a>

## La consola

**Consola** abre una ventana con la última ejecución del agente, con ocho pestañas: **Ejecución**, **Ejecuciones**, **Espacio de trabajo**, **Puntos de control**, **Contexto**, **Copia del libro**, **Subagentes** y **Diagnóstico**.

![Una ejecución iniciada en la consola: el agente pregunta qué hacer](../images/agent-console-start.png)

**Ejecución** muestra la *transcripción*: lo que le dijiste al agente, lo que él respondió (ambos en [Markdown](https://commonmark.org/help/), de modo que las listas, los encabezados y los énfasis se ven como tales) y cada comando o herramienta de archivos que llamó, plegado en una sola línea con los argumentos (haz clic en ella para ver los argumentos y el resultado, que se muestra como texto sin formato). Cuando el modelo envía su **razonamiento** (lo que pensó antes de responder), un bloque plegado *Razonamiento* lo muestra antes de la respuesta, y la descarga lo incluye. Que lo recibas o no depende del modelo y del servidor: tiene que informar de él, y tu IA debe tener el razonamiento activado. Mientras una solicitud está en curso, la consola muestra lo que el modelo ha escrito hasta el momento (su razonamiento, abierto para que puedas seguirlo, y su texto) en un bloque marcado *Trabajando...* al final de la transcripción, encima de los mensajes que esperan; cuando la ronda termina, se sustituye por los bloques definitivos. Mientras se muestra, la consola lee la ejecución dos veces por segundo; en otro caso, cada dos segundos. Solo el agente mismo se muestra así, no sus subagentes, y lo que el modelo escribe dentro de una llamada (un archivo largo, por ejemplo) aparece únicamente cuando la ronda termina. Cada mensaje lleva a la derecha de su primera línea la hora a la que se escribió (la hora del día, con la fecha si fue otro día; pasa el cursor por encima para ver la hora completa), así puedes saber cuánto tiempo trabajó el agente y cuándo se detuvo. El estado de la ejecución, el **contexto** (cuántos tokens usó la última solicitud del límite del modelo, para que veas lo cerca que está la ejecución de una pausa), las rondas y los tokens que usó (y el presupuesto de tokens, cuando lo hay) quedan encima, y el cuadro para tu mensaje debajo, mientras la transcripción se desplaza. Lo que el agente espera aparece en la transcripción en el lugar donde se escribió, como una burbuja propia que permanece allí cuando la ejecución continúa:

![La consola mientras el agente trabaja: un mensaje del autor espera en la cola](../images/agent-console-run.png)

- una **Pregunta del agente**, cuando la ejecución está en estado *Te espera*; escribe la respuesta en el cuadro y pulsa **Enviar** (o **Ctrl+Enter**), y el agente continúa;
- un **Informe del agente**, cuando llamó a `finish`.

![La pregunta de un agente, con las respuestas que sugiere](../images/agent-console-question.png)

![El informe del agente al final de una conversación](../images/agent-console-report.png)

![La pregunta de un agente, con las respuestas que sugiere](../images/agent-console-question.png)

![El informe del agente al final de una conversación](../images/agent-console-report.png)

La línea situada encima de la transcripción muestra el estado de la ejecución y sus cifras: las rondas, el tamaño del contexto frente a su tope, el **Límite de respuesta** (el máximo de tokens que el modelo del agente puede escribir en una respuesta; una llamada que necesita más se corta, por lo que el agente escribe los textos largos por partes) y el total de tokens. Cuando el agente ha hecho un plan (`update_plan`), aparece allí un botón **Plan** con los pasos hechos sobre el total (**Plan 2/5**); abre los pasos en una ventana emergente, cada uno con una marca de *Hecho*, *En curso* o *Pendiente*. Cuando ha informado de hallazgos (`report`), un botón **Hallazgos** con su número (**Hallazgos 3**) los abre del mismo modo, cada uno con su gravedad. Los hallazgos se conservan con la ejecución, así que siguen ahí tras una pausa, un reinicio y cuando miras una ejecución anterior en el historial; el archivo Markdown de una ejecución (**Descargar**) los incluye en una sección **Hallazgos**.

![El plan del agente](../images/agent-console-plan.png)

![Los hallazgos del agente](../images/agent-console-findings.png)

En una conversación también puedes escribir mientras el agente **trabaja**. El mensaje queda **en cola**: aparece como una burbuja de línea discontinua al final de la transcripción y el agente lo lee en cuanto termina la ronda en la que está: la solicitud al modelo que está en camino y las llamadas que hizo terminan primero, y la siguiente solicitud ya contiene tu mensaje (varios mensajes en cola van juntos como uno solo). Cuando no debe esperar ni siquiera a eso, pulsa el pequeño botón **Enviar ahora** (el del rayo) de la burbuja: el agente abandona la ronda en la que está (la solicitud al modelo se cancela, se rechaza un comando que esperaba tu aprobación, las llamadas que no se hicieron se marcan como omitidas) y lee a continuación tu mensaje. El botón de la **papelera** que hay junto a él retira el mensaje mientras el agente aún no lo haya leído (lo mismo vale para un comando en cola). Los comandos que ya se ejecutaron quedan hechos. Los mensajes y comandos en cola se conservan tras un reinicio del servidor (se leen cuando reanudas), y una ejecución que no es una conversación (iniciada *de inmediato*) no acepta mensajes mientras trabaja.
<a id="running-a-command-yourself"></a>

### Ejecutar un comando tú mismo

Bajo la transcripción está la línea de comandos de la aplicación (la misma de la pestaña de la historia: escribe `/`, y la lista y la ayuda del comando aparecen encima) con lo que puedes ejecutar sobre el agente: `/compact`, `/clear-workspace` y los
[comandos que el agente puede llamar](#allowed-commands) que solo leen o añaden datos (no se ofrece un comando que modifique o elimine datos, pues pediría que lo confirmes
en una ventana del libro, y una ejecución no tiene ninguna). El comando lo ejecutas tú, no el agente: a este se le dice, en un mensaje tuyo, que lo ejecutaste y qué respondió
(y que lo que leyó antes puede estar desactualizado si el comando cambió la copia de trabajo), de modo que nunca cree haber hecho una llamada que no hizo. Funciona como un mensaje:
cuando la ejecución espera (*Te espera*) o está *En pausa*, el comando se ejecuta de inmediato y la ejecución queda como estaba; cuando una [conversación](#the-console) está en marcha, el comando se
pone en cola, como una burbuja de trazo discontinuo marcada como *Comando*, y se ejecuta al final del turno del agente, donde el agente habría esperado (el agente no continúa por ello).
El pequeño botón **Ejecutar ahora** de la burbuja descarta la ronda en la que está el agente, ejecuta el comando y deja que el agente continúe desde ahí. Un comando que tarda mucho
bloquea el cuadro: espera a que termine antes de escribir al agente.

![Un comando del autor en la consola: /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** libera el contexto. Se le pide al agente que lea todo lo anterior y escriba un resumen (lo que pediste, lo que está hecho, lo que encontró,
sus notas y su plan, lo que estaba a punto de hacer); ese resumen sustituye todo lo anterior en lo que lee el modelo. En la transcripción sigues viendo todo,
y el resumen aparece como un bloque plegado, **Resumen del trabajo anterior**; la exportación también lo conserva. El texto que sigue al comando, si lo hay, es lo que el resumen debe destacar.
La petición es del propio agente y sus tokens cuentan para la ejecución. La pregunta que se le hace al agente es su **Prompt de compactación**: el del agente; si no, tu
predeterminado en [Ajustes](account.md#templates); si no, el del administrador; y si no, el integrado. Si el contexto está ya tan lleno que la petición
no cabe, los mensajes más antiguos se dejan fuera (el resumen indica cuántos). Hazlo antes de que el contexto se llene; la línea de uso muestra lo cerca que está. Justo después de la compactación, el contexto que se muestra es una estimación de lo que contendrá la siguiente petición (el resumen, el prompt del sistema y las definiciones de las herramientas); la primera respuesta del modelo tras ella lo sustituye por la cifra real.

**El contexto se llena.** Cuando el contexto del modelo supera el 75 % de su límite, el agente recibe un aviso después de cada ronda (un mensaje de la ejecución, que ves en la
transcripción): cuánto se ha llenado y que debería guardar lo que no quiere perder en un archivo de su espacio de trabajo, actualizar su plan y llamar a `request_compaction`. Por encima del 90 %, el aviso dice que la ejecución
se detiene cuando el contexto se llena. Si el agente no compacta antes de que el contexto supere la proporción **Compact at** de su definición (90 % salvo que indiques otra cosa), la ejecución lo hace por sí sola: la misma compactación, el resumen empieza por "compacted automatically" y no se avisa además al agente. Una compactación que falla no cambia nada, se informa al agente, y la ejecución lo vuelve a intentar solo varias rondas más tarde. La compactación que pide el agente es la misma que la tuya (su **Prompt de compactación**, véase [Crear y editar un agente](#creating-and-editing-an-agent), sus tokens cuentan para la ejecución); si falla, no se cambia nada y se informa al agente.
Los avisos necesitan un límite de contexto: el más bajo entre el límite del agente y los límites de su modelo.

**Una llamada que el servidor del modelo no pudo leer.** Cuando un modelo escribe un texto largo dentro de una llamada, su respuesta puede acabar a mitad del texto (se alcanza el límite de *una respuesta*, los **reply tokens** del protocolo o los **max completion tokens** de la IA; se aplica un valor predeterminado del servidor cuando no hay ninguno de los dos; o el modelo simplemente se detiene; el contexto, por lleno que esté, es un límite distinto), y el servidor rechaza la llamada incompleta ("Failed to parse tool call arguments as JSON"). Volver a preguntar con la misma conversación cometería el mismo error, así que la ejecución no se limita a pausarse: se le dice al agente en la transcripción que su última respuesta no pudo usarse y que no se hizo nada, y que escriba los textos largos en un archivo de su espacio de trabajo en varios pasos más pequeños; después se le vuelve a preguntar, hasta tres veces seguidas. Si sigue fallando, la ejecución se pausa, y lo que se le dijo permanece en la transcripción, de modo que **Reanudar** hace una pregunta distinta de la que falló. Lo mismo vale para un subagente.

Una llamada que se cortó pero llegó a la aplicación (el resultado de la llamada dice "not valid JSON ... cut off in the middle") permanece en la transcripción tal como la escribió el modelo, para que puedas leerla, pero se devuelve al modelo con argumentos vacíos: de lo contrario, un servidor que vuelve a leer las llamadas anteriores rechazaría todas las peticiones siguientes, y la ejecución no podría continuar sin retroceder.

**Llamadas desbocadas.** Un modelo puede caer en un bucle y escribir la misma llamada cientos de veces en una sola respuesta; los resultados llenarían el contexto antes de la siguiente petición. La ejecución hace como máximo 32 llamadas de una respuesta, y la repetición de una llamada que solo lee (la misma herramienta con los mismos argumentos, en la misma respuesta) se hace una sola vez. Las llamadas que se omiten no aparecen en la transcripción, y el agente recibe un aviso que lo indica.

**Dar vueltas en círculo.** Un modelo también puede repetirse a lo largo de muchas respuestas: la misma consulta (listar archivos, listar lorebooks...) con el mismo resultado, ronda tras ronda, sin avanzar. La ejecución vigila esto. Cuando el agente hace rondas que solo miran, no cambian nada y son iguales a otras anteriores (mismas llamadas, mismos resultados), se le avisa en la tercera de que nada ha cambiado. Si continúa, en la quinta se le quitan las herramientas durante una petición: tiene que responder en texto plano qué estaba haciendo y qué lo bloquea, y la ejecución **se pausa** con esa respuesta como último mensaje, de modo que veas por qué estaba atascado en lugar de pagar otras cien rondas. **Reanudar** (o escribirle) le devuelve las herramientas y empieza a contar de nuevo. No se cuenta una ronda en la que algo cambió, ni mientras trabajan subagentes. Un subagente que se repite se detiene del mismo modo, y lo que dijo es su respuesta al agente que lo inició.

**`/clear-workspace [what to keep]`** elimina los archivos y todas las carpetas del [espacio de trabajo](#the-working-copy) de la ejecución (tras tu confirmación, como con el botón del espacio de trabajo). Indica a continuación lo que
quieres conservar, separado por espacios: archivos, carpetas (con todo lo que contienen) o patrones como `*.md` o `chapters/*.md`; una ruta con espacios va entre comillas dobles
(`/clear-workspace /notes.md "/my drafts" *.png`). Las carpetas que están por encima de un archivo conservado permanecen. Si algo de lo indicado no existe, no se elimina nada. `/AGENTS.md` y los puntos de control no forman
parte del espacio de trabajo y nunca se tocan. Se le dice al agente qué se eliminó y qué se conservó. En la transcripción, un comando que ejecutaste es una burbuja con el comando y lo que respondió.

Cuando el modelo del agente ve imágenes (véase [Crear y editar un agente](#creating-and-editing-an-agent)), **Adjuntar imagen** está junto a **Enviar**: elige un archivo PNG, JPEG, GIF o WebP, o pega una imagen del portapapeles
en el cuadro del mensaje (**Ctrl+V**), y queda esperando sobre el cuadro (la cruz la quita) hasta que envíes. Con un mensaje pueden ir hasta ocho imágenes; el texto puede estar vacío.
Las imágenes se guardan en la carpeta **uploads** del espacio de trabajo (si el nombre ya existe, se le añade un número: `map-2.png`), dentro de los límites y reglas del espacio de trabajo,
y al modelo se le muestran junto con tu mensaje. Elimínalas en la pestaña **Espacio de trabajo** cuando ya no las necesites.

Los botones de la parte inferior son **Pausar**, **Reanudar** y **Detener**, que hacen lo que se indica en la tabla, y **Finalizar**, que termina una ejecución que te espera (su trabajo ha terminado, *Hecha*).

La ventana consulta la ejecución cada dos segundos mientras está abierta; **Actualizar** lo hace al instante. La pestaña **Ejecución** muestra la última ejecución que no se descartó, de modo que una ejecución que terminó o falló puede seguir leyéndose ahí hasta que el agente inicie una nueva; las ejecuciones más antiguas están en **Ejecuciones**.

**Ejecuciones** es el historial del agente: cada ejecución que tuvo, la más reciente primero, con su fecha, estado, rondas, tokens y resultado. Usa el ojo para **abrir** una
ejecución en la pestaña **Ejecución** y volver a leer sus pasos y su informe (la ejecución que abres se queda ahí hasta que abras otra), la flecha para
**descargar** su transcripción como archivo Markdown (lo que se dijo y cuándo, cada comando con sus argumentos y resultado, el informe, las conversaciones de los subagentes), y la papelera para **eliminarla**.
Una ejecución eliminada va a la [papelera](trash.md). Una ejecución en curso no se puede eliminar; deténla primero. Las ejecuciones que detuviste y **descartaste** también están en la lista,
de modo que puedes leer lo que hicieron o eliminarlas; la pestaña **Ejecución** solo las muestra cuando las abres.

![La pestaña Ejecuciones](../images/agent-runs.png)

**Espacio de trabajo** muestra los archivos del agente: sus notas e informes, que conserva entre ejecuciones. Haz clic en una carpeta para entrar (**Subir** vuelve atrás), haz clic en un
archivo de texto para leerlo, usa las flechas para descargar un archivo o la papelera para eliminarlo, y **Vaciar** elimina todo (las notas obsoletas confunden a una ejecución nueva).
**Nueva carpeta** crea una carpeta dentro de la abierta y **Subir archivo** coloca ahí un archivo de tu ordenador, de modo que puedes entregar al agente
una guía, una guía de estilo o un borrador. **Nuevo archivo de texto** te permite escribir uno aquí mismo: ponle un nombre (con carpetas si quieres, `notes/plot.md`; las que falten se crean)
y su contenido, y **Guardar** lo coloca en la carpeta abierta. Si no se puede guardar, el cuadro de diálogo dice por qué y conserva tu texto. Valen las mismas reglas que para los archivos del propio agente: los nombres no pueden tener `\ < > : " | ? *`, un punto
o un espacio al final, ni ser demasiado largos o estar demasiado anidados; se aplican los límites de tamaño de archivo y de número de archivos; y un archivo subido debe ser de texto (UTF-8),
porque el agente solo puede leer texto, una imagen (PNG, JPEG, GIF o WebP, reconocida por lo que contiene el archivo, no por su nombre;
hasta 5 MB, y cuenta para el total y para el número de archivos como cualquier archivo) o un archivo zip (hasta 10 MB, conservado tal cual; el agente lo descomprime, véase [más abajo](#unpacking-a-zip-file)). Un archivo nunca se sustituye por una subida o un archivo nuevo: elimina primero el antiguo.
Los archivos no se pueden cambiar mientras el agente trabaja; pausalo primero. El espacio de trabajo tiene un límite de tamaño, de tamaño de archivo y de número de archivos, que tu administrador puede fijar en tu [permiso](administration/permissions.md#settings-of-a-permission); la línea
bajo la tabla indica cuánto se usa. El nombre `AGENTS.md` en la parte superior lo ocupan tus instrucciones, que el agente ve ahí (el archivo no se puede escribir ni eliminar).

![La pestaña Espacio de trabajo](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Descomprimir un archivo zip

Sube un archivo zip en la pestaña **Workspace** (**Subir archivo**) cuando el agente deba trabajar con muchos archivos a la vez, por ejemplo los capítulos de un borrador, y pídele que lo descomprima: el agente dispone de la herramienta `unzip_file`, que descomprime `/uploads/draft.zip` en la carpeta nueva `/uploads/draft` (o en una carpeta que se le indique; la carpeta no debe existir todavía). La descompresión es de todo o nada y nunca se confía en un archivo comprimido:

- Solo se conservan los archivos de texto (UTF-8), las imágenes (PNG, JPEG, GIF, WebP) y los archivos zip. Las demás entradas se omiten y se nombran en la respuesta que recibe el agente. Un archivo zip contenido dentro se guarda, pero nunca se descomprime por sí solo.
- Los archivos deben caber en lo que admite el espacio de trabajo (tamaño, tamaño de archivo, número de archivos); si no, no se descomprime nada.
- Se rechaza por completo un archivo comprimido con una entrada que sube por encima de la carpeta (`../x`) o que empieza por `/`, y también uno con el mismo nombre dos veces (aunque solo cambie en mayúsculas y minúsculas), con un nombre que sea a la vez archivo y carpeta, con más de 5 000 entradas, o que esté cifrado o dañado.
- Una bomba zip se rechaza: un archivo que al descomprimirse ocupa más de lo que cabe en el espacio de trabajo, o más de 100 veces su propio tamaño.

<a id="sub-agents"></a>

## Subagentes

Un agente puede encargar un trabajo a un **subagente**: un ayudante con una conversación propia que realiza una tarea y responde con un texto. Dispone de los comandos y archivos del agente (o del modelo en el que se ejecuta, véase [más abajo](#models-for-sub-agents)) y trabaja en la misma copia de trabajo y el mismo espacio de trabajo (lo que cambia en el libro permanece), pero no conoce la conversación del agente, así que el agente tiene que explicarlo todo en la tarea. La ventaja es que lo que el subagente lee y prueba queda fuera del contexto del agente: revisar un capítulo, auditar los nombres, redactar un fragmento.

Indica en **Máximo de subagentes** del [agente](#creating-and-editing-an-agent) cuántos pueden trabajar a la vez. Cero (el valor por defecto) significa ninguno: al agente ni siquiera se le dice que existen.

- Con **uno**, el agente inicia un subagente y espera (queda *aparcado*) hasta que este termina; la llamada devuelve su respuesta.
- Con **más**, iniciar un subagente devuelve el control de inmediato y el agente puede seguir, iniciar otros, consultarlos (`agent_status`), esperar una respuesta (`await_agent`) o detener uno (`cancel_agent`). La llamada que alcanza el límite espera a que termine alguno de ellos y devuelve lo que ha terminado.

Reglas que valen en ambos casos:

- Un subagente **lee todo el espacio de trabajo, pero solo escribe en una carpeta propia**, `/tmp/sub1`, `/tmp/sub2`... (se crea al iniciarse el subagente, y lo que una ejecución anterior dejó en una carpeta del mismo nombre se borra). Su respuesta se guarda allí como `result.md`, de modo que, cuando una respuesta larga se muestra recortada, el agente la lee entera en ese archivo. Los archivos los encuentras en la pestaña **Workspace**; cuentan para la cuota del espacio de trabajo y permanecen hasta que lo vacíes.
- Un subagente se ejecuta en el modelo principal del agente, salvo que el agente pida otro; véase [Modelos para subagentes](#models-for-sub-agents).
- Un comando de un subagente que modifica datos sigue el ajuste **Comandos destructivos** del agente: con *Preguntar antes*, la misma [ventana](#asking-you) te lo pregunta a ti, y ese subagente espera tu respuesta (si pausas la ejecución, se rechaza).
- Un subagente **no puede iniciar subagentes**, terminar la ejecución, preguntarte ni crear puntos de control; termina respondiendo con un texto.
- Todo cuenta en el **presupuesto único de la ejecución**: rondas, tokens, los límites del modelo. Un subagente que alcanza un límite falla y lo dice; entonces el agente choca con el mismo límite.
- Cuántas solicitudes pueden estar en camino hacia el modelo a la vez lo determina el valor de **Requests to the model at once** que te haya dado tu administrador (uno si no está definido): con uno, el agente y su subagente se turnan.
- Las llamadas que modifican el libro o el espacio de trabajo se hacen de una en una, las haga quien las haga, de modo que dos subagentes nunca escriben en el mismo instante. Aun así, no encargues a dos de ellos que cambien la misma parte.
- **Pausar la ejecución pausa también a los subagentes.** Se detienen en su siguiente punto estable (entre dos solicitudes o dos llamadas, de inmediato si pausas de inmediato) y lo que dijeron e hicieron se conserva con la ejecución, de modo que **Reanudar** continúa donde estaba todo: los subagentes siguen con su conversación, y una llamada del agente que esperaba a uno (`await_agent`, o `spawn_agent` con un límite de uno) vuelve a esperar, como si nada hubiera pasado. Un subagente que ya había terminado antes de la pausa sigue ahí para que el agente pueda consultarlo. Detener una ejecución y conservarla hace lo mismo; descartarla, restaurar un punto de control (el libro en el que trabajaron los subagentes se sustituye) y que el agente termine o te pregunte algo los finalizan definitivamente. A un agente que termina su turno mientras aún hay subagentes trabajando se le avisa una vez; si lo vuelve a hacer, se detienen.
- Sus conversaciones no aparecen en la pestaña **Run**. La pestaña **Subagentes** de la consola las muestra: elige uno arriba para leer lo que el agente le dijo, lo que respondió, los comandos que llamó con sus resultados y cómo terminó (la respuesta que dio, o por qué falló o fue cancelado), en los mismos bloques que la transcripción. Sigue la ejecución mientras trabaja y también muestra los subagentes de una ejecución anterior (elige antes esa ejecución en la pestaña **Ejecuciones**). Una llamada `spawn_agent` en la pestaña **Run** tiene un botón **Subagente** que abre su conversación. Una conversación sobre la que el agente retrocedió (un rewind) aparece en gris y marcada como *olvidado por el agente*. La **descarga** de la ejecución (en la pestaña **Ejecuciones**) incluye una sección por cada subagente, con su tarea, su estado y todos los mensajes y llamadas.

![La pestaña Subagentes](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modelos para subagentes

El agente tiene un **modelo principal**, elegido en la parte superior del cuadro de diálogo. En **Modelos para subagentes** puedes añadir otros, por ejemplo un modelo barato que solo lee o uno con buena prosa que redacta. Cada uno tiene un **rol** (su nombre), una **descripción** (cuándo usarlo: el agente la lee para elegir), su IA y protocolo, un **límite de contexto** opcional, y lo que puede usar:

![Un modelo para subagentes](../images/agent-models.png)

- **Can use commands and tools.** Desactivado, un subagente con este modelo solo responde con texto: no recibe comandos ni herramientas.
- **Limit the commands.** Desactivado, un subagente con este modelo dispone de los comandos del agente. Activado, solo de los que marques, y de ellos solo los que el agente tiene permitidos (los comandos permitidos del agente siguen siendo el límite superior). Las herramientas para archivos no son comandos, así que todos los subagentes las tienen. El modelo principal tiene el mismo ajuste, para los subagentes que se ejecutan en él (el botón **Editar** de su fila).

Al agente se le comunican los roles, las descripciones y los comandos de cada modelo, y inicia un subagente con uno mediante el `profile` de `spawn_agent`; si se omite, se usa su propio modelo. La casilla **Los subagentes pueden usar el modelo principal** (activada por defecto) desactiva esa última opción: el agente debe entonces nombrar otro modelo y, si no hay ninguno, no recibe ninguna herramienta para subagentes. Un subagente tiene los límites de su propio modelo (cuánto puede leer y cuán larga puede ser su respuesta), y la pestaña **Subagentes** y los diagnósticos indican en qué modelo se ejecutó cada uno.

<a id="one-model-several-agents"></a>

## Un modelo, varios agentes

Un servidor local suele tener una sola ranura (una GPU): si le pides dos respuestas a la vez, ambas van lentísimas o agotan el tiempo de espera. Las **Conexiones** del [modelo](inference-providers.md#general-settings) (1 salvo que indiques más) hacen que cada solicitud se turne, en el orden en que llegaron: las solicitudes de tus agentes, de los agentes de otros usuarios y tu propia escritura en la ventana de la historia. Una ejecución que espera sigue *En ejecución*, y **Pausar** o **Detener** ponen fin a la espera de inmediato. Entre dos respuestas del modelo un agente no retiene ninguna conexión, así que tu generación puede colarse entre medias.
<a id="when-you-are-not-there"></a>

## Cuando no estás

Un agente que te necesita, termina o falla avisa a las pantallas abiertas de la aplicación (la insignia en la pestaña, un aviso). Cuando no tienes ninguna pantalla abierta, también puede enviar un mensaje corto a una dirección que indiques en [Ajustes](account.md), si un administrador te ha dado el [permiso *Notifications*](administration/permissions.md) (los administradores lo tienen) («Message to a URL when an agent needs you»): tu tema de **ntfy** (la aplicación ntfy del teléfono lo muestra enseguida), una URL de mensaje de **Gotify** o un webhook de **Discord**; elige el **Formato** que quiera el servicio. **Enviar un mensaje de prueba** lo prueba con lo que hay en los campos. El mensaje nombra al agente y dice lo que quiere («te espera», «ha terminado», «pide la aprobación del comando ...», «ha fallado», «se ha pausado: motivo») en tu idioma. **También cuando la aplicación está abierta** lo envía en cualquier caso.

El servidor es quien llama a la dirección, así que un administrador puede desactivarlo para todos (Admin, *Agentes*), y solo se llama a direcciones de internet, a menos que el administrador haya marcado además **Permitir direcciones de esta máquina y de redes privadas** en tu permiso: para un ntfy o un Gotify en la misma máquina o en tu propia red, pídelo. El mensaje de prueba indica cuándo se rechaza la dirección. Trata la dirección como una contraseña cuando contenga un secreto: cualquiera que la conozca puede leer lo que se envía, el servidor nunca la escribe en su registro, no se siguen las redirecciones y solo se llama a `http` y `https`.

<a id="asking-you"></a>

## Cuando te necesita

Cuando el agente te necesita, se te avisa estés donde estés en la aplicación:

- un **número en la pestaña Agentes** cuenta los agentes que te esperan, y el botón **Consola** de ese agente aparece resaltado;
- aparece un **aviso** con un botón **Abrir** que abre la consola de ese agente.

El agente te necesita cuando *te pregunta algo o espera tu siguiente mensaje*, te pide **aprobar un comando**, *ha terminado*, *ha fallado* o
*se ha pausado por sí mismo* (se alcanza un límite, no se pudo consultar al modelo, se reinició el servidor). Una pausa que hayas pedido tú no cuenta.

Los agentes trabajan mientras estás ausente, así que esto no depende de que la aplicación esté abierta: el número sigue ahí cuando vuelves a iniciar sesión, y todas las ventanas del navegador que tengas abiertas reciben el aviso. Al abrir la consola del agente, el aviso desaparece (las demás ventanas se actualizan).

Cuando el agente está configurado en **Preguntar antes** y quiere ejecutar un comando que modifica o elimina datos, la ejecución se detiene en *Espera aprobación* y sobre la consola aparece una ventana
con el comando y sus argumentos. **Aprobar** deja que se ejecute; **Denegar** le dice al agente que lo has rechazado y este continúa.
Pausar o detener la ejecución (o detener el servidor) no cuenta como una denegación: al agente no se le dice nada, y cuando pulsas **Reanudar**, la ventana vuelve a aparecer para el mismo comando. El comando sigue actuando sobre la [copia](#the-working-copy) del libro. Si la consola está
cerrada, la ventana estará ahí en cuanto la abras.

![La ventana que pide la aprobación de un comando](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Cuando el servidor se detiene

Al detener el servidor, primero se pausan las ejecuciones que están trabajando, igual que con **Pausar ahora** (se le dan al servidor unos segundos): la petición y la llamada en curso se abandonan, la ejecución queda *En pausa* con el motivo «The server was stopped», y con **Reanudar** continúa. Si en cambio el servidor se mata o se cae, el siguiente arranque pausa las ejecuciones que encuentra trabajando («Interrupted by a restart of the server»). Todo lo que hizo la ejecución se conserva: las rondas guardadas, la copia, el espacio de trabajo y los mensajes y comandos que tenías en cola. Lo que se pierde es la ronda que no se había terminado. Al reanudar, se trata la llamada en la que estaba la ejecución:

- Una llamada que **no había empezado** (esperaba tu aprobación, o su turno después de otra llamada) se vuelve a hacer, de modo que un comando que necesita tu aprobación te la pide otra vez. Una llamada que solo lee también se vuelve a hacer.
- Una llamada que **había empezado a cambiar algo** puede haberse hecho a medias: se le dice al agente que su resultado es desconocido y lo comprueba con una herramienta de lectura antes de repetirla; las llamadas posteriores se marcan como no realizadas.
- Un comando tuyo que se estaba ejecutando cuando el servidor se detuvo continúa cuando lo hace la ejecución. `/compact` y `/clear-workspace` se ejecutan de nuevo; cualquier otro comando que hubiera empezado **no** se ejecuta de nuevo (puede haberse hecho a medias): se le dice al agente y este lo comprueba. Los mensajes y comandos que venían después se entregan como de costumbre.
- El plan del agente y los resultados de sus comandos (`list_command_results`, `@result`) también se conservan, de modo que el agente los tiene después del reinicio.
- Las llamadas de un subagente que estaban en el aire se tratan como las del agente: las que no habían empezado se hacen, la que había empezado se le comunica como «outcome unknown», y un subagente que esperaba tu aprobación la pide de nuevo.
- Si el servidor se **mata** (`kill -9`, un corte de luz) mientras se ejecuta un comando, el comando muere con él; lo que hizo es como se ha descrito más arriba.

<a id="the-working-copy"></a>

## La copia de trabajo

Cada ejecución trabaja sobre una **copia de tu libro** y de sus libros de lore que la aplicación crea cuando la ejecución empieza: los mensajes, resúmenes, etiquetas y ajustes
tal como están en ese momento, y el libro de lore con sus sublibros de lore. La copia está oculta: no aparece en las listas de libros ni de libros de lore. Todo lo que
hace el agente lo hace sobre la copia; tu libro se queda como estaba.

Cuando el agente tiene activado **Escribir el libro con el modelo del agente** (lo está por defecto), la copia recibe además el **modelo del agente** (la IA y el protocolo de su perfil de modelo principal) en lugar de la IA y el protocolo de tu libro, cada vez que la ejecución empieza o
se reanuda. Así, los comandos que escriben con un modelo (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, los resúmenes) y los comandos de modelo de las extensiones (el Lore Generator, el Arc Outline) usan el modelo del agente aunque tu libro esté configurado con otro, o con ninguno;
un `profile` indicado en la llamada sigue teniendo prioridad. Con el ajuste desactivado usan el modelo del libro. Esto no es un cambio de tu libro: la revisión no lo lista y, al aplicar el resultado, la IA y el protocolo de tu libro quedan como están.

La copia se coloca en la [carpeta](books/folders.md) de tu libro, de modo que el agente escribe con los ajustes que fijan las carpetas (idioma,
plantillas, punto de vista, tiempo verbal, estilo y los prompts), igual que el libro. La copia no es contenido de la carpeta: no se cuenta
en ella y el trabajo que se hace en ella no cambia el *Last modified* de la carpeta. La copia sigue al libro si lo mueves mientras la ejecución está en pausa.
Aplicar el resultado nunca mueve tu libro.

Una ejecución en pausa conserva su copia y vuelve a trabajar sobre ella cuando la reanudas. Una ejecución *Hecha*, o que has detenido y conservado, la mantiene hasta que
[tomes su resultado o lo descartes](#reviewing-the-result). Cuando la ejecución es *Fallida*, descartas su resultado o se aplican sus cambios, la copia se elimina definitivamente, y la siguiente ejecución
crea una nueva a partir del libro tal como esté entonces.
<a id="resuming-a-run"></a>

## Reanudar una ejecución

Una ejecución en pausa o conservada no retiene el bloqueo de tu libro, así que puedes editarlo mientras tanto. Cuando **Reanudar** la ejecución, su copia de trabajo se pone al día con lo que hiciste:

- Lo que cambiaste tú y no el agente (una parte, una entrada de lorebook, un ajuste, una etiqueta...) pasa a la copia. Una parte que añadiste también entra y el agente puede continuar a partir de ella; lo que borraste se borra de la copia.
- Lo que tú y el agente cambiasteis a textos distintos **se queda como lo tiene el agente**: nada de lo que hizo el agente se pierde. Es un [conflicto](#reviewing-the-result) que resuelves al revisar el resultado, con los dos textos delante.
- Lo que cambiaste tú y el agente borró sigue borrado, y lo que borraste tú y el agente cambió se queda en la copia; la revisión muestra ambos casos.

No hace falta hacer clic en nada: la sincronización forma parte de reanudar y tarda un momento (unos pocos segundos cuando has cambiado cientos de elementos). El estado de la copia antes de sincronizar se guarda como un [punto de control](#checkpoints) automático. Al continuar, el agente recibe un mensaje que le cuenta lo ocurrido, con los nombres por los que conoce los elementos ("While the run was paused the user changed the book..."), y puede volver a consultarlo con `get_sync_report`.

**Un conflicto no desaparece por sí solo.** Cada vez que reanudas se vuelve a comparar la copia con el libro, de modo que el conflicto se vuelve a informar, y se le vuelve a avisar al agente, cada vez que reanudes, hasta que lo resuelvas: cambiando tu lado del libro (al texto del agente, o de vuelta a como estaba) o en la revisión.

**Una nota al reanudar.** **Reanudar** abre una ventana pequeña con un campo *Nota para el agente (opcional)*. Lo que escribas ahí es lo primero que lee el agente cuando continúa, después del informe de los cambios que hiciste en el libro. Está pensada para un cambio de rumbo ("deja el lorebook en paz", "empieza por el capítulo 3") y, a diferencia de un mensaje en una conversación, sirve para cualquier ejecución, también para una que no espera tus mensajes. Déjala vacía para reanudar como antes.

![Reanudar una ejecución con una nota](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Revisar el resultado

Cuando una ejecución está *Hecha* (o la detuviste con **Detener y conservar el resultado**), la fila del agente y la consola tienen un botón **Revisar los cambios**. Abre una ventana con todo lo que el agente cambió, comparado con tu libro **tal como está ahora**, una línea por cambio. Cuando el agente informó de hallazgos, aparecen listados sobre los cambios (**Findings (3)**), de modo que una auditoría que no cambió nada también tiene algo que mostrar:

![Revisar el resultado de una ejecución](../images/agent-review.png)

- **Libro:** su nombre, descripción, idioma, punto de vista, tiempo verbal, estilo, plantillas, el número de versiones que se conservan por parte, sus etiquetas y los datos que una extensión guarda en el libro (un esquema de arcos, el seguimiento de personajes).
- **Parte:** una parte cuyo texto, instrucciones, ambientación de la escena, personaje de punto de vista, personajes presentes o resumen cambió el agente, una parte que escribió o una parte que borró. Las variables que una generación guarda con una parte (y los datos de las extensiones) se traspasan con ella, como el campo **Datos**.
- **Lorebook** y **Entry:** un lorebook o una entrada que el agente creó, cambió (también movió, renombró, o con otras etiquetas u otros sublibros) o borró.
- **Annotation:** una [nota](books/annotations.md#annotations-and-agents) sobre un pasaje de una parte que el agente creó, cambió (la nota, el tipo, el estado) o borró.

Marca las líneas que quieras y después **Aplicar los cambios elegidos**. Los botones sobre la lista marcan **todas**, **ninguna**, **solo las partes nuevas** (la rama nueva que escribió el agente, nada más), **solo las anotaciones** o todo **sin conflictos**. Una línea que necesita otra (una parte nueva necesita la parte a la que sigue, si esta también es nueva) la arrastra consigo al marcarla y pierde a sus seguidoras al desmarcarla. Haz clic en una línea para verla a la derecha: el texto de tu libro ahora y el texto que se escribirá, **que puedes editar** antes de aplicar. Si no escribes nada, se aplica el texto del agente.

Tu libro puede haber cambiado desde que empezó la ejecución (puedes editarlo en cuanto la ejecución no esté trabajando). Lo que solo cambiaste tú no está en la lista y se queda como está. Lo que ambos cambiasteis a lo mismo no es un cambio. Lo que ambos cambiasteis a textos **distintos** es un **conflicto**: empieza sin marcar, y cuando lo marcas, el texto que ves a la derecha sustituye al texto del libro. **Usar el del libro** pone el texto del libro en el cuadro (la línea entonces no cambia nada de ese campo), **Usar el del agente** vuelve a poner el del agente; o escribe tú mismo el resultado. Una línea que no se puede traspasar (la parte a la que sigue, o el lorebook en el que está, se borró de tu libro) lo indica y no se puede marcar.

![Un conflicto en la revisión](../images/agent-review-conflict.png)

Bajo los textos, **Diferencias** muestra lo que cambia **palabra por palabra**: lo que solo está ahora en el libro aparece tachado en rojo, y lo que solo está en el texto que se aplicará, en verde (sigue lo que escribas en el cuadro). En un conflicto muestra además lo que cambió el agente y lo que cambiaste tú desde que empezó la ejecución, cada uno a partir del libro tal como estaba entonces, para que veas quién hizo qué. Una línea en la que el agente cambió más de una cosa (una parte cuyo texto y ambientación de la escena cambiaron, una entrada con contenido nuevo y una nota) tiene una casilla **Tomar este cambio** junto a cada una: desmarca una para aplicar la línea sin ese cambio, y el libro conserva su propio valor de ese campo. El lugar de una parte en la historia va con la parte y no tiene casilla, y lo que el agente creó o borró se toma o se deja como un todo. **Mostrar en la copia** (en una línea que el agente creó o cambió) abre la [copia del libro](#the-copy-of-the-book) en esa parte o entrada, para leerla en su lugar.

![Las diferencias de un conflicto, palabra por palabra](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Datos que guardan las extensiones (JSON)

Las extensiones guardan sus propios datos en un libro, en sus partes, libros de lore y entradas (un esquema de arco, el seguimiento de personajes, las variables de una generación). Son JSON, y la revisión los muestra con **formato legible** junto con la línea
**Combinar datos JSON** al lado del texto que se aplicará. Los datos no se toman en bloque: lo que solo cambió el agente se toma del agente, lo que solo cambió tu libro se queda, y lo que ambos cambiaron en **lugares distintos** se junta lugar por lugar. Solo hay conflicto donde ambos cambiaron el **mismo** lugar a valores distintos (el orden de las claves no importa); hasta que decidas, allí se usa la versión del agente.

**Combinar datos JSON** abre una ventana con los datos de las tres versiones superpuestas como un árbol: *Al empezar la ejecución*, *En el libro ahora*, el *Agente* y el *Resultado*, cada uno en una columna, con una marca de lo que cambió
y dónde (el agente, el libro, ambos, un conflicto). Solo se muestran los lugares que cambiaron (desmarca **Solo lo que cambió** para verlos todos); un lugar solo se abre cuando lo abres, así que un documento grande no supone ningún problema.

![Los datos de una extensión superpuestos](../images/agent-json-merge.png)

- Selecciona un lugar y toma sus datos de una de las versiones (**Usar el del agente**, **Usar el del libro**, **Usar el del inicio de la ejecución**), **Omitir** (la clave o el elemento no estará en el resultado), o **Juntar desde dentro** (los lugares de su interior deciden, cada uno por su cuenta). Una clave o un elemento que solo tiene una versión se copia al resultado tomándolo de esa versión. Tomar un objeto o una lista completos de una versión anula lo que elegiste
  dentro de él, pero no para siempre: si lo vuelves a juntar desde dentro, tus elecciones regresan.
- Los elementos de una **lista** no tienen nombre, así que se emparejan por lo que son: primero los mismos datos, luego el mismo `uuid`, `id` o `name`, después los que más se parecen, y lo que sobra en el mismo número y
  del mismo tipo se toma como modificado. Cuando la suposición es errónea, usa **Dividir** para separar un elemento en los de cada versión, o **Hacer coincidir con…** otro elemento con el que el primero no tenga ninguna versión en común.
- **Abrir** (o un doble clic) trabaja con un solo lugar: la ruta que hay sobre el árbol te devuelve hacia arriba.
- La pestaña **Texto** muestra los datos del lugar abierto como texto: los datos del agente puedes **editarlos**, los demás son solo de lectura (el libro, el inicio de la ejecución, el resultado), y **Mostrar la diferencia con** marca lo que difiere palabra
  por palabra. Lo que escribes se comprueba como JSON cuando vuelves al árbol, cambias lo que se muestra, abres otro lugar o tomas el resultado; si no es JSON válido te quedas donde estás, se te indica qué está mal y no se
  cambia nada. El texto válido reemplaza los datos del agente en ese lugar y todo lo que hay dentro se vuelve a comparar.
- **Empezar de nuevo** olvida lo que decidiste y escribiste; **Tomar el resultado** entrega el resultado a la revisión, donde es el texto que se aplicará (la línea queda como la dejaste mientras la revisión está abierta).

La revisión también tiene **Usar el del agente** y **Usar el del libro** para un campo de este tipo, para tomar uno de los dos tal cual, y **Empezar de nuevo** para volver a los datos juntados.

![Los datos del esquema de arco en la revisión, con Combinar datos JSON](../images/agent-review-json.png)

Un libro de lore que usan otros libros se marca como **Compartido**: el cambio va al propio libro de lore, así que los otros libros también lo reciben. Empieza sin marcar.

La aplicación se hace sobre el libro **en el sitio**: las partes conservan sus direcciones, otros libros conservan sus enlaces a un libro de lore, y lo que el agente eliminó va a la papelera. Antes se hace una **copia de seguridad del libro tal como estaba**
(está entre las copias de seguridad del libro, con sus libros de lore), y los cambios se hacen todos juntos o ninguno. **Mostrar la rama en la que terminó el agente** también cambia el libro a la rama en la que estaba el agente, cuando está
entre lo que aplicaste. Los resúmenes de las partes que se editaron quedan desactualizados como tras una edición a mano; los resúmenes propios del agente se toman tal como están.

Cuando se aplican los cambios, la ejecución queda *Aplicada* y se eliminan su copia y sus puntos de control. **Descartar el resultado** descarta la copia y deja el libro como está. Hasta que hagas una de las dos cosas, el agente tiene una ejecución sin terminar y
no puede iniciar otra.

<a id="the-copy-of-the-book"></a>

### La copia del libro

La pestaña **Copia del libro** muestra, para leer, el libro en el que trabaja el agente: la **historia**, una rama cada vez (elige la rama arriba; cada parte con su número, el swipe que es entre los demás tras la misma parte, sus palabras, ambientación de la escena,
punto de vista y, plegados, sus instrucciones y su resumen), y los **libros de lore** con sus entradas (elige uno para ver su contenido, nota, etiquetas y ajustes). No es una ventana de tu libro: nada de lo que hay en ella se puede cambiar, no se hace
copia de seguridad de la copia y ninguna extensión ve un libro abierto. Se lee al abrir la pestaña y al pulsar **Actualizar**, también mientras el agente trabaja, así que muestra lo que el agente ha escrito hasta ahora. Está disponible mientras la ejecución tiene su copia
(no después de que el resultado se haya aplicado o descartado).

![La pestaña Copia del libro](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnóstico

La pestaña **Diagnóstico** cuenta lo que hizo la ejecución a partir de su transcripción, para averiguar qué necesita un agente de sus herramientas y de su prompt. Funciona con cualquier ejecución, también con una antigua (elígela primero en **Ejecuciones**), y se genera al abrir la pestaña y al pulsar **Actualizar**.

![La pestaña Diagnóstico](../images/agent-diagnostics.png)

- **Resumen general**: rondas y llamadas, cuántas llamadas fallaron, el tiempo del modelo, de las llamadas y de las pausas (un intervalo de 30 minutos o más entre dos pasos es una pausa, no trabajo), el contexto en su punto máximo y al final, los tokens, las compactaciones, tus mensajes y los avisos que el ejecutor dio al agente (una llamada ilegible, demasiadas llamadas, un contexto lleno).
- **Herramientas**: para cada herramienta, las llamadas, los errores, los resultados que se cortaron, cuántas veces fue la única llamada de una ronda, los caracteres que escribió el agente, cuántas llamadas pasaron un texto como `@file:` o `@result`, cuántas escribieron un texto largo (300 caracteres o más) y cuántas de ellas lo copiaron de un resultado que el agente acababa de recibir, los tokens de sus resultados (aproximados, a partir de los caracteres), la proporción sobre todos los resultados, el resultado más largo y el tiempo.
- **Lo que informaron las peticiones**: se registra mientras la ejecución trabaja, así que solo para ejecuciones hechas después de añadirse esto (una ejecución anterior indica que no tiene nada): cuánto esperaron las peticiones la primera palabra (el servidor leyendo el prompt, de modo que un tiempo corto significa que su caché estaba caliente), cuánto tardaron en escribirse las respuestas y cuántos tokens por segundo, cuánto del prompt el servidor no volvió a leer (la caché; llama.cpp y OpenAI lo informan), cuánto de las respuestas fue razonamiento, por qué terminaron las respuestas (`length` significa que el límite de una respuesta la cortó), las llamadas que el modelo escribió y no se hicieron (repeticiones, los límites, las políticas de lotes), el tiempo que las peticiones esperaron un lugar, los resúmenes escritos y lo que costaron, y lo mismo para cada bloque de 25 rondas.
- **Lo que escribió el modelo**: los caracteres de los argumentos, del texto junto a las llamadas y del razonamiento, en total y por cada bloque de 25 rondas con el tiempo del modelo, para ver a dónde va su salida y si en algún momento dejó de usar `@file`. **Longest arguments** muestra el comienzo de las llamadas más grandes, con la ruta de una herramienta de archivos.
- **Rondas perdidas por un patrón**: la misma herramienta llamada ronda tras ronda (tres o más), marcada cuando una búsqueda iba justo antes; y las llamadas repetidas con los mismos argumentos. Muestran dónde una herramienta que acepte muchos elementos, o más llamadas en una respuesta, ahorraría rondas.
- **Errores** con los argumentos de la primera llamada que recibió cada mensaje (para ver qué envió el modelo cuando una llamada falló), los **resultados más grandes**, las **rondas más lentas**, las **compactaciones** y los **subagentes** con las herramientas que llamó cada uno.

**Descargar** da el informe como Markdown, **Descargar JSON** como JSON, **Copiar** pone el Markdown en el portapapeles. Los tiempos son los intervalos entre las filas guardadas, así que son aproximados: el tiempo de una respuesta incluye la espera de un lugar libre en el modelo.
<a id="the-context"></a>

### El contexto

La pestaña **Contexto** muestra lo que el modelo lee con su **próxima solicitud**, desglosado, para que puedas ver adónde van los tokens y depurar un agente que se comporta de forma extraña. Se genera cuando abres la pestaña y cuando pulsas **Actualizar** (no mientras la ejecución trabaja: cuenta los tokens de cada parte).

- Tres gráficos: los **tipos de partes** frente al límite del contexto (el prompt del agente, tus instrucciones, las notas del ejecutor, las definiciones de las herramientas, el resumen de una compactación, tus mensajes, las respuestas del agente, los resultados de sus llamadas y lo que queda libre), **cada parte en el orden en que se envía** (una barra por cada una, con el color de su tipo: una herramienta con una descripción enorme o un resultado que llena el contexto destaca a simple vista), y el **contexto en cada respuesta del modelo**: una barra apilada con aquello de lo que estaba hecho (los mismos tipos, estimados), el tamaño que el modelo **informó** como una línea y el límite como una línea discontinua. Donde la línea queda por encima de las barras, el modelo contó más que la estimación (imágenes, el formato del proveedor); una barra que baja es una compactación o un retroceso.
- Una **tabla de las partes** con el tipo, el nombre, los tokens y la proporción del contexto. Elige una fila para leer **exactamente el texto que se envía al modelo** para esa parte: una sección del mensaje del sistema, la descripción y los parámetros de una herramienta, un mensaje, los argumentos de una llamada o el resultado de una.
- **Descargar** entrega todo el contexto en un único archivo Markdown (el mensaje del sistema con sus secciones, cada herramienta con su descripción y su esquema, la conversación mensaje por mensaje, cada texto dentro de un bloque de código), **Copiar** pone ese mismo texto en el portapapeles.

![La pestaña Contexto](../images/agent-context.png)

Los tamaños de las partes son estimaciones; el número que informó el modelo es el real (la solicitud y su respuesta). En el gráfico de las respuestas, el prompt, las instrucciones y las herramientas están como están ahora (una respuesta más antigua puede haber tenido otros si los cambiaste), y la conversación está como era entonces: un resumen sustituyó lo que había antes, y lo que un retroceso dejó atrás desaparece de las respuestas posteriores (una compactación que a su vez fue retrocedida no se recupera, y las barras posteriores quedan algo pequeñas). El mensaje del sistema y las herramientas son los que usaría la próxima solicitud, así que un cambio en el prompt, en las instrucciones o en los comandos permitidos se ve de inmediato. Los mensajes son la transcripción tal como está guardada, sin lo que añade una reanudación (un «sigue», las respuestas a las llamadas que una interrupción dejó abiertas). El razonamiento no forma parte del contexto (no se le devuelve al modelo) y las imágenes aparecen como sus nombres de archivo. Lo que una compactación sustituyó tampoco está en el contexto; la pestaña **Ejecución** y la descarga de **Ejecuciones** todavía lo conservan.

<a id="checkpoints"></a>

## Puntos de control

Un **punto de control** es un punto de restauración de la copia de trabajo de la ejecución (las partes, los resúmenes, los lorebooks y los datos de las extensiones, con los identificadores que se le dieron al agente) y del
espacio de trabajo del agente, de modo que un trabajo que salió mal pueda deshacerse: el agente vuelve atrás con `checkpoint_restore`, o lo haces tú en la pestaña **Puntos de control** de la consola. Quién los crea:

- **Inicio de la ejecución**, que se crea cuando empieza la ejecución. Nunca se descarta.
- **Automático**, que crea la ejecución antes de una ronda en la que el agente llama a algo que puede cambiar el libro o el espacio de trabajo (un comando que no es una simple lectura, o una herramienta de archivos que escribe), y solo cuando algo
  cambió desde el último punto de control. Se conservan los últimos cinco; el más antiguo se elimina cuando se crea uno nuevo.
- **Hecho a propósito**, por el agente con `checkpoint` (se le indica que cree uno antes de un paso arriesgado) o por ti con **Guardar un punto de control**. Permanecen hasta que se eliminan.

![La pestaña Puntos de control](../images/agent-checkpoints.png)

Todos los puntos de control de una ejecución comparten una **cuota** que el administrador fija en el [permiso](administration/permissions.md#settings-of-a-permission) (100 MB si está vacía). Una parte se reserva para los automáticos, para que el
agente no pueda agotarla toda; un punto de control hecho a propósito que no cabe es **rechazado**, y no se elimina nada a espaldas de quien lo pidió. Entonces el agente recibe la lista y elimina lo que no necesita
(no el punto de control del inicio, ni el más reciente); tú puedes eliminar cualquiera en la pestaña. Cada uno es un archivo comprimido (un ZIP del libro como JSON, los pares y los archivos del espacio de trabajo) que puedes **descargar**.

**Restaurar** vuelve a crear la copia de trabajo a partir del punto de control: es una copia nueva, la anterior se elimina, el espacio de trabajo es el guardado (los archivos escritos después desaparecen) y los identificadores del agente para los elementos
que estaban allí siguen funcionando. El estado anterior se guarda antes como un punto de control automático, si hay espacio, de modo que una restauración pueda deshacerse. Una restauración tarda más o menos lo mismo que el inicio de una ejecución (medio minuto para un libro
de dos mil partes). Puedes restaurar mientras el agente no trabaja; el agente se restaura a sí mismo entre dos rondas y se le informa de lo que volvió. Los puntos de control desaparecen cuando la ejecución suelta su copia.

**Retroceder** es una restauración que también hace volver atrás la *conversación*. Una restauración por sí sola deja al agente recordando un trabajo que ya no está en el libro, así que una ejecución que quieres enviar en otra dirección necesita un retroceso: la copia de trabajo y el espacio de trabajo vuelven al punto de control, los mensajes posteriores al lugar donde se creó el punto de control se ven en gris en la transcripción (todavía puedes leerlos, y la exportación los incluye) y el agente ya no los lee, y un aviso le cuenta al agente lo ocurrido, de modo que rehaga el trabajo si todavía hace falta. La ejecución tiene que estar en pausa o detenida (pon antes en pausa a un agente que te está esperando); después la **Reanudar** y continúa a partir del aviso. Solo se puede retroceder a un punto de control mientras su lugar en la conversación siga formando parte de ella: tras un retroceso a un punto de control anterior, los posteriores (de la conversación que se deshizo) solo se pueden restaurar. Un punto de control creado antes de que existiera el retroceso no conoce su lugar y solo se puede restaurar. Lo que hizo una compactación después del punto de control se deshace con el retroceso; el agente vuelve a leer los mensajes que la compactación había sustituido.

**Volver a un mensaje.** No tienes que elegir un punto de control: cada mensaje que escribiste al agente tiene un botón **Retroceder** debajo en la transcripción de la pestaña **Ejecución**. Hace volver la conversación a antes de ese mensaje: el agente olvida el mensaje y todo lo posterior, y la copia de trabajo y el espacio de trabajo vuelven al punto de control más reciente creado antes de él (el ejecutor crea uno antes de cada ronda que cambia algo, así que normalmente es justo en el mensaje). El estado de una ejecución solo se conoce en sus puntos de control, de modo que cuando el más cercano es anterior al mensaje, también se olvidan los mensajes entre ese punto de control y el tuyo; la confirmación indica de qué punto de control se trata y cuántos mensajes se pierden. Los mensajes olvidados permanecen en la transcripción, en gris. El botón funciona mientras el agente te espera (se pone en pausa para ello), está en pausa o se detuvo y se conservó; mientras el agente trabaja está desactivado. Después **Reanudas** la ejecución, y continúa a partir del aviso.
<a id="creating-and-editing-an-agent"></a>

## Crear y editar un agente

**New agent** abre la misma ventana que **Edit**:

![La ventana de un nuevo agente](../images/agent-dialog.png)

| Campo | |
|---|---|
| **Nombre** | Obligatorio. |
| **Activado** | Un agente desactivado no se puede iniciar; sus ejecuciones existentes no se tocan. |
| **Libro** | El libro en el que trabaja el agente, obligatorio. Solo se ofrecen los libros que no tienen agente, y el libro de un agente no se puede cambiar después. Un [agente de lorebook](#lorebook-agents) tiene aquí **Lorebook** en su lugar, con las mismas reglas. |
| **Modelo**, **Protocolos** | El modelo y el protocolo con los que habla el agente. Los dos o ninguno; un agente sin ellos no se puede iniciar. |
| **Escribir el libro con el modelo del agente** | Activado (el valor predeterminado): los comandos que tienen un modelo que escribe algo (el siguiente turno, los swipes, los resúmenes y los comandos de extensiones como el Lore Generator y el Arc Outline) usan el modelo de arriba, sea cual sea el modelo de su libro. Desactivado: usan el modelo de su libro (un comando de extensión recurre a su modelo predeterminado de [Settings](account.md) cuando el libro no tiene ninguno). Así se combinan modelos: uno potente que piensa y otro más barato o más fluido que escribe. Un comando aún puede indicar otro perfil de modelo del agente. |
| **Llamadas en una misma respuesta** | Cuántas de las llamadas que el agente escribe en una respuesta se realizan. *Todos juntos, ignorando las políticas de lote*: se realizan todas las llamadas (lo más rápido). *Juntos, los comandos marcados como Solo por separado* (el valor predeterminado): las llamadas se realizan juntas, pero un comando cuya columna **Lote** dice *Solo*, como uno que hace una llamada a un modelo, se realiza en una respuesta propia, y se avisa al agente. *Una llamada por respuesta*: solo se realiza la primera llamada y el agente escribe la siguiente después de haber leído el resultado; es más lento (cada llamada es una ronda propia, con el razonamiento del modelo), pero puede reaccionar a cada resultado. **Un error siempre termina la respuesta**, en todos los modos: las llamadas posteriores a la que falló no se realizan (se responden con «no realizada porque una llamada anterior falló») y el agente lee primero el error. |
| **El modelo ve imágenes** | Márcalo cuando el modelo admita imágenes (la API del modelo no lo indica, así que lo indicas tú). Entonces el agente tiene `view_image` y puedes adjuntar imágenes a tus mensajes; sin esta opción nunca recibe una imagen. |
| **Idioma** | El idioma de todo lo que lee el agente: las descripciones de sus comandos, sus resultados y sus errores, y los textos integrados de la ejecución (su prompt del sistema predeterminado, los avisos de la ejecución, el prompt de compactación) cuando existen en ese idioma (inglés, japonés, chino); el [idioma de los prompts](account.md#prompt-language) de tus ajustes no se aplica a los agentes. El inglés es el valor predeterminado y la opción más segura, porque los comandos y sus parámetros están en inglés sea cual sea el idioma (las descripciones en otro idioma mezclan ambos), y los modelos, sobre todo los pequeños, usan las herramientas con más fiabilidad así. La lista contiene los idiomas instalados en la aplicación (una extensión puede añadir uno, como la localización al chino). **No tiene nada que ver con el idioma del libro**: al agente se le dice que escriba el texto del libro en el idioma del libro, que puede leer con `get-book-info`. Una ejecución conserva el idioma con el que se inició; un cambio se aplica a la siguiente ejecución. |
| **Comandos destructivos** | Qué ocurre cuando el agente quiere un comando que cambia o elimina datos: *Ejecutarlos*, *Preguntar antes* (una [ventana](#asking-you) te pide que lo apruebes) o *Rechazarlos*. |
| **Máximo de turnos**, **Presupuesto de tokens de una ejecución**, **Context limit** | Límites opcionales de una ejecución. El límite que te haya dado tu administrador se aplica en cualquier caso. |
| **Máximo de subagentes** | Cuántos [subagentes](#sub-agents) puede tener el agente trabajando a la vez, de 0 a 10. Vacío o cero significa ninguno. |
| **Modelos para subagentes** | Los [modelos](#models-for-sub-agents) con los que puede funcionar un subagente, y si puede funcionar con el principal. |
| **Compact at (% of context)** | Cuando el contexto del modelo supera este porcentaje de su límite y el agente no [compactó su trabajo](#running-a-command-yourself) por sí mismo, la ejecución lo hace: el agente escribe el resumen de su trabajo anterior, que lo sustituye. Vacío equivale a 90, cero significa nunca (la ejecución se detiene entonces cuando el contexto está lleno); en otro caso, de 50 a 99. |
| **Prompt del sistema** | Lo que se le dice al agente que sea. Déjalo vacío y el agente sigue el predeterminado (el tuyo de [Settings](account.md#templates), si no el de tu administrador, si no el integrado), que se muestra en gris. El icono de información tiene **Insertar la plantilla predeterminada**, que rellena el predeterminado para que puedas editar una copia; vacía el campo de nuevo para volver a seguir el predeterminado. |
| **Prompt de compactación** | Lo que se le pide al agente cuando tú lo [`/compact`](#running-a-command-yourself): que escriba el resumen que sustituye su trabajo anterior. Vacío sigue el predeterminado, como el prompt del sistema, con el mismo icono de información. |
| **Instrucciones (agents.md)** | Tus instrucciones para el agente, añadidas a su prompt en cada ejecución. El agente puede leerlas, nunca cambiarlas. Vacío sigue tu predeterminado de [Settings](account.md#templates), si tienes uno (se muestra en gris); si no, no hay ninguna. El icono de información tiene **Insertar la plantilla predeterminada**, que rellena tu predeterminado para que puedas editar una copia. Debajo, una línea indica lo que pesan el prompt, las instrucciones y los comandos marcados en **cada solicitud**, en tokens (una estimación, a la que se suman las herramientas para archivos y para la ejecución y las notas del runner). |
| **Comandos permitidos** | Véase más abajo. |

![Los prompts del agente y las sugerencias de la plantilla predeterminada](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Comandos permitidos

Al agente solo se le ofrecen los comandos que marcas. La tabla enumera todos los comandos con su efecto (*Destructivo* cambia o elimina datos, *No destructivo* solo lee o añade). El cuadro **Selección** marca muchos a la vez: **Todo**, **Ninguno** o **Todos los no destructivos** (el valor predeterminado de un agente nuevo), o un rol; si marcas un comando tú mismo, la selección pasa a ser *Personalizada*. El campo **Buscar comandos** situado sobre la tabla muestra solo los comandos que contienen todas las palabras que escribas (en cualquier orden, en el nombre o en la descripción); la selección sigue aplicándose a todos los comandos, también a los ocultos. Los comandos que aporta una extensión siguen permitidos cuando la extensión no está cargada, solo que no los ves. La columna **Lote** indica si el comando se usa *Juntos* con otras llamadas en una misma respuesta o *Solo* (un comando que hace una llamada a un modelo, como `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` o la compactación, va solo; véase **Llamadas en una misma respuesta** más arriba). Se puede cambiar el tamaño de todas las columnas. La columna **Tokens** es lo que la definición del comando (su nombre, descripción y parámetros) añade a cada solicitud del agente, y la línea situada bajo las instrucciones suma los marcados: el conjunto completo ronda los 20 000 tokens, así que una selección más pequeña (un rol) deja más espacio en el contexto para el trabajo.

![Los comandos permitidos, con los roles del cuadro Selección](../images/agent-commands.png)

Los roles son conjuntos de comandos para una tarea. Todos pueden leer el libro y los lorebooks (todos los comandos que solo leen, también los de las extensiones), y ninguno puede eliminar datos:

| Rol | Además de leer |
|---|---|
| **Auditor** | Nada más: comprobaciones de continuidad, auditorías de nombres y términos, informes. |
| **Guardián del lore** | Crea y actualiza entradas de lorebook y lorebooks, sus etiquetas y sublorebooks. |
| **Editor** | Edita y añade a las partes, establece sus campos, mantiene los resúmenes (también hace que el modelo los escriba de nuevo) y la información y las etiquetas del libro. |
| **Redactor** | Añade partes y ramas, edita y añade, deja que el modelo escriba el siguiente turno (`/next`, `/swipe`), mantiene los resúmenes, crea y actualiza entradas de lorebook con lo que inventa. |

Cada comando marcado añade su definición a cada solicitud, así que un rol es también la forma más barata de conseguir un prompt pequeño para un modelo débil.
<a id="on-a-phone"></a>

## En un teléfono

El diseño para teléfono tiene las pestañas **Book agents** y **Lorebook agents** en el panel lateral, para los usuarios que pueden usar agentes, con el número de agentes que te necesitan junto a sus nombres. Cada agente es una tarjeta con su nombre, su estado y los botones de la tabla (se reparten en más líneas). Las ventanas (la consola, la revisión, los ajustes del agente) ocupan toda la pantalla, y la revisión muestra la tabla encima del detalle del elemento. Todo funciona como en el escritorio, solo que más pequeño. La consola está pensada para el pulgar:

![La pestaña Agentes en un teléfono](../images/phone-agents.png)

![La consola en un teléfono](../images/phone-agent-console.png)

![La pestaña Agentes en un teléfono](../images/phone-agents.png)

![La consola en un teléfono](../images/phone-agent-console.png)

- **Las pestañas son iconos** (ejecutar, ejecuciones, espacio de trabajo, puntos de control, contexto, copia del libro, subagentes, diagnósticos); el título de la ventana indica cuál está abierta.
- **Pausar, Pausar ahora, Reanudar, Finalizar y Detener son botones de icono en la parte inferior, y solo se muestran los que se pueden usar en ese momento**; **Review changes** conserva sus palabras, porque es lo que espera una ejecución terminada. **Refresh** y **Close** son iconos en la cabecera.
- **El cuadro de mensaje es de una sola línea**, con los iconos **Enviar** y **Adjuntar imagen** a su lado. La **línea de comandos** (el icono de terminal) permanece oculta hasta que la abres, para que el teclado no tape la transcripción sin necesidad. Los mensajes de la transcripción usan todo el ancho.
- **Las tablas son listas de tarjetas**: una ejecución, un punto de control, un comando de los ajustes del agente o un elemento de la revisión muestran cada uno su nombre y su estado, con los detalles debajo y sus botones más abajo, en lugar de columnas. Los archivos del espacio de trabajo muestran su tamaño bajo el nombre, y la barra de herramientas del espacio de trabajo son iconos. La tabla de contexto conserva el número, el nombre y los tokens; el tipo y la proporción de una parte aparecen bajo el texto de la parte que eliges.

- **La barra superior muestra quién te espera.** Mientras el panel lateral está cerrado, un número rojo en la barra superior (junto al título de la sección abierta) cuenta los agentes que te necesitan, igual que hacen las insignias de las pestañas **Book agents** y **Lorebook agents** en el panel; tócalo para ir a la pestaña de los agentes que esperan (primero los agentes de libros). Está oculto cuando nadie espera, mientras el panel está abierto y en las dos pestañas de agentes.
- **Desliza entre las secciones.** Un deslizamiento lateral sobre el contenido va a la siguiente sección del panel (deslizando hacia la izquierda) o a la anterior (hacia la derecha). No hace nada con el panel abierto ni mientras la aplicación bloquea la navegación, y un toque que empieza en un campo de texto, en una tabla o en cualquier elemento con desplazamiento lateral se deja para ese elemento.

Para trabajar mucho tiempo con la transcripción o la revisión, una pantalla más grande sigue siendo más cómoda.

<a id="cloning"></a>

## Clonación

**Clone** pide un nombre y un libro que no tenga agente (un lorebook que no tenga ninguno, en el caso de un agente de lorebook), y copia la definición del
agente y sus archivos (no sus ejecuciones) en un nuevo agente de ese libro. Puedes tener tantos agentes, clones incluidos, como permita tu administrador (cinco, salvo que haya fijado otro número);
al llegar al límite, **Nuevo agente** y **Clone** se desactivan e indican el motivo.

![Clonación de un agente](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Agentes de lorebooks

Un **agente de lorebook** trabaja sobre uno de tus lorebooks y sus sublorebooks, no sobre un libro: ordena el lore, fusiona entradas sobre el
mismo tema, divide las que mezclan temas, completa lo que falta a partir de lo que le indicas, copia un lorebook para empezar una variante, y así
sucesivamente. Lo creas y lo ejecutas en la pestaña **Agentes de lorebooks**, y todo lo demás es como en un agente de un libro: la ejecución, la
[consola](#the-console), los [puntos de control](#checkpoints), la [revisión](#reviewing-the-result) y el [bloqueo](#the-book-is-locked).

- **Su lorebook.** Un lorebook tiene como máximo un agente, y el lorebook de un agente no se puede cambiar después. Puede ser el lorebook de un libro,
  un sublorebook de uno, o un lorebook que ningún libro usa; el agente trabaja sobre él y sobre todos sus sublorebooks. Un agente de libro de un libro que usa
  el lorebook y el agente de lorebook no pueden ejecutarse al mismo tiempo: se rechaza el segundo mientras el primero lo tiene bloqueado.
- **Su copia.** La ejecución trabaja sobre una copia oculta del lorebook y de sus sublorebooks. No contiene ninguna historia: la pestaña
  **Copia del lorebook** de la consola muestra solo los lorebooks.
- **Sus comandos.** Se le ofrecen los comandos de los agentes de lorebooks: por defecto los de los lorebooks (listar, leer, buscar,
  crear, actualizar, mover, copiar, fusionar y eliminar entradas y lorebooks, sus etiquetas y sublorebooks) y los comandos de lorebook
  de las extensiones (como los del Lore Generator). Un administrador puede añadir otros que funcionen sin una historia, como
  los generadores de nombres, en Admin → [Agent commands](administration/index.md). La lista de **Comandos permitidos** de su ventana contiene solo estos.
- **Su prompt.** Un prompt de sistema vacío usa un prompt integrado escrito para lorebooks (los prompts predeterminados de tus ajustes y de los del
  administrador son para agentes de libros, así que no se aplican); tus instrucciones predeterminadas tampoco se aplican. Escribe las entradas en el
  idioma de las entradas que ya existen.
- **Aceptar el resultado.** La revisión enumera los lorebooks y las entradas que cambió, añadió y eliminó, y tú incorporas al lorebook lo que
  quieras. No se hace ninguna copia de seguridad de un libro: una entrada o un lorebook que se elimina va a la papelera.
- **Eliminar el lorebook** elimina a su agente.

<a id="content-ratings"></a>

## Clasificaciones de contenido

Un agente recibe solo el lore que todos los modelos con los que puede hablar están autorizados a recibir: sus modelos (el principal y los de
sus [subagentes](#sub-agents)), y el modelo del libro cuando este no usa uno propio. Decide el **Límite de clasificación del contenido** más estricto
de todos ellos (consulta [Clasificaciones de contenido](lorebooks/lorebooks.md#content-ratings)). Los
lorebooks con una clasificación superior permanecen en la copia de trabajo tal como están, pero el agente no los ve: no puede listarlos, leerlos,
buscarlos, modificarlos ni eliminarlos, y la revisión no muestra ningún cambio en ellos. Un agente cuyos modelos no tienen límite lo ve
todo.

Lo mismo ocurre con las entradas y las [secciones](lorebooks/entries.md#sections) con una clasificación superior al límite: el agente lee y
modifica solo las secciones que ve (`set-lore-section`, `rename-lore-section`, `delete-lore-section`; con una sola sección
visible también `update-lore-entry`), las demás permanecen como están, y no puede eliminar una entrada que tenga secciones que
no ve. Cuando incorporas los cambios, cada sección de una entrada modificada es un campo independiente (su texto y su
clasificación), de modo que puedes aceptar unas secciones y dejar otras.

<a id="lore-notes-of-an-imported-book"></a>

## Notas de lore de un libro importado

Después de [importar](books/story-editor.md#after-an-import) un manuscrito, la aplicación ofrece un agente que extrae el lore del libro:
**Take lore notes with an agent...** (el mismo elemento está en el menú de ajustes ⚙ de una historia, **Análisis**). Primero pregunta:

![La pregunta antes de que el agente empiece](../images/lore-notes-confirm.png)

Después crea un agente
llamado **Lore notes** para el libro, con el modelo y el protocolo del libro, y lo pone en marcha (se abre su consola).

- Lee la historia de la primera parte a la última, unas pocas partes cada vez, y guarda sus notas en los archivos de su espacio de trabajo
  (personajes, lugares, objetos, términos) para poder continuar después de una pausa. Los resúmenes le ayudan a orientarse; las partes son su fuente.
- Después escribe una entrada para cada personaje, lugar, objeto, grupo o término en el lorebook del libro (se crea un lorebook para el libro
  si no tiene ninguno), con los nombres que usa la historia como filtro, en el idioma del libro. Añade datos a una entrada que ya existe y no
  escribe lo mismo dos veces.
- Puede leer la historia y los lorebooks y escribir entradas; no puede modificar la historia ni eliminar nada.

Es un agente como cualquier otro: el libro queda [bloqueado](#the-book-is-locked) mientras trabaja, trabaja sobre una [copia](#the-working-copy), y lo
que escribió es tuyo solo después de que lo [revises](#reviewing-the-result) y lo incorpores. Lee las entradas antes de hacerlo: solo sabe lo que dice el
texto, y un libro largo cuesta muchas solicitudes. Las instrucciones son las del agente (**Editar** las muestra; puedes cambiarlas antes de volver a ponerlo en marcha).
Se rechaza cuando no puedes usar agentes, cuando el libro no tiene modelo y cuando el libro ya tiene un agente (un libro tiene uno).
<a id="the-book-is-locked"></a>

## El libro está bloqueado

Mientras una ejecución de un agente trabaja o espera una respuesta tuya, **su libro está bloqueado**: puedes leerlo, pero nada lo modifica, de modo que el agente nunca trabaja sobre un texto que cambia bajo sus pies. La lista de libros no abre un libro bloqueado, sino que te indica qué agente lo tiene, y se rechazan la generación, la edición, la búsqueda y sustitución, los resúmenes y el borrado del libro. **Pausa** o **Detener** la ejecución para volver a editar el libro; una ejecución en pausa, detenida o terminada no lo bloquea.

![Un libro en el que trabaja un agente, en la lista de libros](../images/agent-locked-book.png)

Los **lorebooks del libro** se bloquean con él: el lorebook que usa el libro y sus sublorebooks. En la pestaña Lorebooks, un lorebook así se muestra como en un teléfono, como texto plano y sin ninguna edición, con una nota que indica qué agente lo tiene; **Actualizar** lo muestra de nuevo para editarlo después de que hayas pausado o detenido la ejecución. Los demás lorebooks no se ven afectados. Una ejecución de un [agente de lorebook](#lorebook-agents) bloquea de la misma manera su lorebook y los sublorebooks de este.

<a id="agents-and-folders"></a>

### Agentes y carpetas

Un libro en una [carpeta](books/folders.md) en el que trabaja un agente conserva su lugar y sus ajustes: se rechaza mover o eliminar una carpeta que lo contenga, así como cambiar un ajuste que esa carpeta transmite hacia abajo (idioma, plantillas, punto de vista, tiempo verbal, estilo, prompts), indicando el nombre del libro y del agente. Cambiar el nombre de una carpeta o su descripción no se rechaza. Una ejecución en pausa, detenida o terminada lo libera.

![El lorebook de un libro en el que trabaja un agente](../images/agent-locked-lorebook.png)
