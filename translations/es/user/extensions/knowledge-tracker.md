---
label: Knowledge Tracker
order: 11
---

# Knowledge Tracker

Lleva la cuenta de lo que saben los personajes de tu historia, y de lo que **no** saben, y lo incluye en el prompt. Un modelo
tiende a dejar que un personaje sepa cosas sobre personas a las que nunca ha conocido (su nombre, su trabajo, su cara) a menos que
las instrucciones lo impidan; con el Knowledge Tracker, el prompt dice, para cada personaje seguido que está en la escena,
qué sabe ese personaje y que no sabe nada más.

!!!
Tú eliges a quién se sigue. Solo se describen al modelo los personajes que añades a la pestaña, y solo mientras están
entre los *personajes presentes* de la parte que se está escribiendo. No se adivina nada a partir del texto de la historia.
!!!

<a id="the-knowledge-tab"></a>

## La pestaña Knowledge

La barra lateral izquierda del [editor de historias](../books/story-editor.md) incorpora una pestaña **Knowledge** junto a *Outline*. Todo se guarda en el libro a medida que lo cambias.

![La pestaña Knowledge](../../images/plugin-knowledgetracker.png)

**Track a character** pide un **nombre** y, opcionalmente, **alias**: los demás nombres con los que se escribe el personaje en el
campo *Present Characters* de una parte, separados por comas. Un nombre o un alias solo puede pertenecer a un personaje seguido.

**Import from the Character Tracker** (el icono de persona junto a **Track a character**) empieza a seguir personajes del
[Character Tracker](character-tracker.md) del mismo libro. Muestra los personajes que el libro todavía no sigue (ni como nombre
ni como alias) con sus lemas, todos marcados; desmarca los que quieras dejar fuera y pulsa **Import**. Solo se toman los
nombres: el lema y la nota describen a un personaje, no son algo que él sepa. Con **Their relationships count as
meetings**, un personaje importado ya conoce a las personas con las que está relacionado en el Character Tracker (se escriben en su
lista **Has met** como si las hubieras escrito tú, así que el procesamiento las conserva).

**Who has met whom** (el icono del apretón de manos, junto al de importar) establece de una vez quién conoce a quién entre los personajes seguidos, sin
escribir nombres. Elige un personaje a la izquierda; a la derecha, cada uno de los demás personajes seguidos tiene una casilla, marcada cuando
el elegido ya lo ha conocido. Marca para añadir el encuentro, desmarca para quitarlo; cada cambio se guarda al momento y las tarjetas lo muestran
cuando cierras la ventana. Un encuentro va en un solo sentido: marcar a Thomas para Fiora no marca a Fiora para Thomas, a menos que **Mutual** esté marcado: entonces cada marca
o desmarca se hace en los dos sentidos a la vez, lo que es más rápido cuando los dos ya se conocen (se aplica a los cambios que
haces mientras está marcado, no a los encuentros que ya estaban establecidos). Un encuentro marcado
cuenta como tuyo (el procesamiento lo conserva); uno que desmarques y que la historia muestre vuelve si esa parte se lee de nuevo. Se necesitan
al menos dos personajes seguidos.

Abre un personaje con la flecha de su tarjeta para ver lo que sabe:

| | |
|---|---|
| **Knows** (verde) / **Does not know** (rojo) | Una frase corta sobre cualquier cosa: una persona, un lugar, un secreto, un suceso (*Peter sabe de la conspiración contra el duque*, *Fiora no sabe que Thomas es su padre*). Escribe explícitamente lo que un personaje **no** sabe, eso es lo que el modelo respeta. |
| El orden y **#12** | El conocimiento más reciente está arriba (también en el conocimiento antiguo). Un elemento que el modelo ha aprendido termina con el número, en pequeño, de la parte en la que se aprendió (**#12**): un clic desplaza la historia hasta esa parte y la hace destellar (en un teléfono, primero cierra el panel lateral). Los elementos que escribiste tú no tienen número, y tampoco lo tiene uno cuya parte no está en la rama activa (es de otra rama, o la parte se eliminó). |
| **Add knowledge** | Añade un elemento, activo al instante. Limítalo a **una sola idea**: un elemento que dice dos cosas (*no sabe quién es Thomas, nunca lo ha conocido*) se retira en cuanto una de ellas deja de ser cierta. El botón **edit** cambia el texto y el tipo. |
| **Retract** (el círculo con una barra) | El elemento ya no es cierto (*no ha conocido a Thomas* después de que se conozcan). No se elimina: pasa a ser *conocimiento antiguo* y ya no se envía al modelo. |
| **Lock** (el candado, en los elementos que el modelo ha aprendido) | La [pasada de limpieza](#tidying-the-knowledge) nunca ve un elemento bloqueado: úsalo para lo que debe permanecer, como una traición o un secreto. La historia todavía puede contradecir un elemento bloqueado (un personaje que pierde la memoria): la lectura de la historia lo retira como de costumbre. |
| **Delete** | Elimina un elemento para siempre, previa confirmación. Retract lo conserva, así que úsalo en caso de duda. |
| **Select items** (junto a **Add knowledge**) | Elimina muchos elementos rápidamente: cada elemento del personaje, incluidos los antiguos, recibe una casilla. **Select all** / **Deselect all** las marca o desmarca, **Delete selected (n)** elimina para siempre los marcados tras una sola confirmación, **Cancel** sale de la selección. |
| **Has met** | Las personas a las que el personaje ha conocido, anotadas por el [procesamiento](#processing). El procesamiento puede anotar un nombre que no es una persona (una nota en el campo de personajes presentes): abre **Edit** y cambia la lista **Has met**, un nombre tras otro separados por comas. Los nombres que escribes se mantienen cuando la historia se lee de nuevo; uno que quites solo vuelve si se lee de nuevo la parte en la que se vio. |
| **Old knowledge (n)** | Plegado de forma predeterminada. Cada elemento antiguo dice por qué es antiguo: *retracted* (con el número de la parte cuya lectura lo retiró, cuando lo hizo el modelo), *declined* en una revisión, o *tidied*. Se puede **copiar**, **editar**, **restaurar** (vuelve a estar activo, a partir de ahora) o eliminar. |

<a id="mass-changes"></a>

### Cambios en bloque

El botón **Mass changes** (el icono de lista junto a **Track a character**) abre una ventana con todos los personajes seguidos y
todos sus elementos, también los antiguos, en una cuadrícula con casillas: el tipo, el texto, el estado (*Active*, o antiguo: *retracted*,
*declined in a review*, *tidied*), de dónde viene (*Initial state*, *Written by hand*, *Learned from the story*) y
la parte en la que se aprendió. Marca elementos en tantas cuadrículas como quieras (la casilla del encabezado de una cuadrícula marca todos sus elementos,
**Select all** / **Deselect all** en la barra inferior, todos los elementos de todos los personajes) y después:

| | |
|---|---|
| **Retract selected (n)** | Los elementos activos marcados pasan a ser conocimiento antiguo, como hace **Retract** con uno. |
| **Restore selected (n)** | Los elementos antiguos marcados vuelven a estar activos, a partir de ahora. |
| **Delete selected (n)** | Elimina para siempre los elementos marcados, tras una sola confirmación. |
| **Copy selected (n)** | Copia los elementos marcados, de todos los personajes, para pegarlos en otro personaje. |
| **Paste (n)** (en el encabezado de cada personaje) | Añade los elementos copiados a ese personaje. Un elemento pegado cuenta como escrito a mano (uno inicial sigue siendo inicial) y conserva su tipo, su bloqueo y si es antiguo; se omite el que el personaje ya tiene (mismo tipo y texto). Los elementos copiados se mantienen hasta la siguiente copia, también después de cerrar la ventana, así que se pueden pegar en varios personajes. |

Los números de los botones indican a cuántos de los elementos marcados afecta cada uno. Las marcas se mantienen después de un cambio, de modo que los elementos
retirados se pueden eliminar a continuación.

**Export to JSON** (en la parte superior de la ventana) descarga como archivo los personajes seguidos del libro (nombres, alias, elementos con su
tipo, estado, origen y bloqueo, y las personas a las que han conocido); nada del procesamiento, así que sirve para cualquier libro.
**Import from JSON** lee uno de esos archivos en el libro y solo añade: un personaje cuyo nombre el libro ya sigue (como
nombre o como alias) recibe los alias, elementos y personas conocidas que todavía no tiene (se omite un elemento con el mismo tipo y
texto), y los demás pasan a ser nuevos personajes seguidos; un alias que ya tiene otro personaje se deja fuera. Un elemento importado
no tiene detrás ninguna parte de este libro, así que un reprocesamiento nunca lo descarta: uno que el modelo había aprendido cuenta como escrito a mano, y uno
antiguo sigue siendo antiguo. El mensaje que aparece tras la importación dice cuántos personajes se añadieron o actualizaron y cuántos elementos se añadieron
o ya estaban.
<a id="what-goes-into-the-prompt"></a>

## Qué entra en el prompt

Por cada personaje seguido que esté entre los personajes presentes, el prompt recibe un bloque como este:

```
What the characters of this scene know. A character acts only on the knowledge listed for it:

Fiora knows: Mara, a courier of the Guild of Lamps and the sister of her friend Nell; she owes the Guild of Lamps forty crowns.
Fiora does not know: that her father is alive, or that Thomas is her father.
Fiora has met: Mara.
Fiora is currently with: Mara, Thomas.
Fiora has never met or heard of anyone else in this story and knows nothing else of its secrets, plans or events.
```

Solo se envían los elementos activos. La última línea (la línea de **mundo cerrado**) es la que impide que el modelo le dé al personaje
conocimientos que no puede tener; abarca lo que cuenta la historia (personas, lugares, secretos, planes, sucesos), no lo que una persona de ese
mundo sabe de todos modos, así que un personaje sigue conociendo su propio pueblo. Puedes desactivar la línea en los ajustes. Un personaje
seguido que no está presente no recibe nada en absoluto, ni siquiera una línea que diga que no sabe.

<a id="who-is-present"></a>

### Quién está presente

El bloque se construye a partir del campo **Present Characters** de la parte. El campo es texto libre, así que se lee con flexibilidad:

- el texto entre paréntesis o corchetes se ignora: `Tomáš (tired), Mizuki` son Tomáš y Mizuki;
- los nombres se dividen en los **separadores** (por defecto: `,` `;` un salto de línea, `/`, `|`, `、` `，` `；`);
- lo que va después de ` - ` o `:` es una nota y se descarta (`Mara - wounded`);
- no importan las mayúsculas o minúsculas, los acentos ni un *the* inicial;
- un nombre tiene que coincidir **entero**: *Mara's brother* no es *Mara*. Usa los alias cuando un personaje se escriba de más
  de una manera. La idea es que una coincidencia no detectada cuesta un bloque, mientras que una coincidencia falsa describiría a un personaje que no está
  en la escena.

El campo *Point of View* no se lee por sí solo, así que escribe también el personaje del punto de vista entre los personajes presentes.

<a id="processing"></a>

## Procesamiento

El plugin sigue la historia. El **procesamiento** lee en orden las partes de la rama activa, desde el **punto de inicio** en adelante, y
mantiene un **cursor** (la última parte que ha leído). Sin el modelo, anota quién ha conocido a quién: un personaje seguido ha conocido todos los nombres
que figuran con él en el campo de personajes presentes, y el bloque los enumera. Con el modelo, además, averigua lo que los
personajes **han aprendido** (consulta [Leer lo que aprenden los personajes](#reading-what-the-characters-learn)).

![El panel de procesamiento](../../images/plugin-knowledgetracker-processing.png)

El panel de la parte superior de la pestaña muestra en qué punto está. Se recarga solo cuando una parte nueva es definitiva (después de la
anotación y la reescritura automáticas, si el libro las tiene); si añades, editas o eliminas partes de alguna otra forma, pulsa el botón **Refresh**
(las flechas junto al engranaje) para volver a leer la historia. Tiene:

- **Process now**: lee las partes que aún no se han procesado.
- **Process next part**: lee solo la primera parte que aún no se ha procesado, un paso cada vez (con el modelo: una solicitud para esa parte, diga lo que diga *Parts per run*). Úsalo para probar los ajustes o para ver qué encuentra el modelo en una sola parte. El comando `knowledge-process` con `parts` puesto a 1 hace lo mismo.
- **Start point**: la parte en la que empieza el procesamiento (*Start of the book* por defecto). Las partes anteriores nunca se leen. Si lo mueves
  hacia atrás, se vuelven a leer las partes desde el nuevo inicio; si lo mueves hacia delante, se conserva lo que ya se había leído.
- **Processed parts**: las últimas partes que se han leído. Se marca la parte cuyo texto **ha cambiado desde que se procesó** (porque la editaste o la
  reescribiste); nada se vuelve a procesar por sí solo por ese motivo. El botón de una fila, **Reprocess from here**,
  retira lo que salió de esa parte y de las posteriores (los elementos y las retractaciones que escribiste a mano se quedan) y vuelve a leerlas.

Cuando bajas por la lista de personajes y dejas atrás estos botones, **Process now**, **Process next part** y **Tidy knowledge**
se ofrecen también en la barra de la parte superior de la pestaña, para que puedas procesar sin tener que volver arriba.

Lo que el plugin hace por sí solo cuando **Process new parts automatically** está activado (está desactivado por defecto):

- Antes de que empiece una generación, se procesan las partes escritas desde la última vez, de modo que el prompt sepa quién ha conocido a quién. Una parte
  que está siendo sustituida por un *Regenerate* o un swipe se deja como está. Con el modelo, esto solo lee con el modelo cuando
  **Ask before applying** está desactivado (ver más abajo); si no, solo anota quién ha conocido a quién, y la búsqueda de lo que encuentra el modelo se inicia
  desde la pestaña, porque nunca se te impone una revisión en mitad de una generación.
- Cuando una parte se **regenera** y llega el texto nuevo, se retira lo que se aprendió del texto antiguo.
- Cuando haces **swipe** o cambias a otra rama, el cursor vuelve a la última parte que comparten ambas ramas.
<a id="reading-what-the-characters-learn"></a>

## Leer lo que aprenden los personajes

Marca **Read what the characters learn with the model** en los ajustes. Entonces **Process now** pregunta al modelo, para las siguientes partes de la historia, qué **ha aprendido** cada personaje seguido que aparece en ellas: lo que vio, oyó, leyó o le contaron. También indica qué elementos **contradice** la historia (*nunca ha visto a Thomas* después de que se conozcan). La petición contiene las partes (con su punto de vista y los personajes presentes), lo que cada personaje seguido sabe ahora y, según elijas, el lorebook; se le dice al modelo que omita lo que cualquier persona de ese mundo sabe de todos modos (quién es el rey) y lo que se desprende del propio personaje (una súcubo sabe que tiene cola), y que no informe de nada de lo que no esté seguro. No se pregunta en absoluto por un personaje seguido que no está presente en ninguna de las partes.

Cada ejecución es una petición al modelo. Cuando **Process now** necesitaría más de tres (un largo tramo de historia aún sin procesar, o un valor bajo en **Parts per run**), primero te dice cuántas partes y peticiones son y, aproximadamente, cuánto texto pasa por el modelo, y solo empieza cuando lo confirmas. Cada petición lleva además las instrucciones, el lorebook y los conocimientos de los personajes, así que el coste real es mayor que el del texto solo.

Cuando **Ask before applying** está desactivado, los cambios se aplican enseguida y cada uno se anota en el registro **Applied automatically**, en la sección Processing de la pestaña: quién obtuvo o perdió qué, y a partir de qué parte. Nada del registro se puede editar, pero cada fila tiene un botón **Revert**: un elemento añadido se rechaza (queda en *Old knowledge*, igual que una adición rechazada en la revisión) y un elemento retirado vuelve a estar activo. Una fila cuyo elemento hayas editado, borrado o retirado a mano desde entonces se deja como está. El registro conserva los últimos 200 cambios.

<a id="returning-to-an-earlier-point"></a>

### Volver a un punto anterior

Antes de cada ejecución que cambia los conocimientos (una ejecución desde la pestaña, con o sin revisión, la lectura automática de partes nuevas, los comandos `knowledge-process` y `knowledge-tidy`, una limpieza y una lectura sin el modelo), el seguimiento crea un **punto de control**: el estado completo de sus personajes tal como lo encontró la ejecución, con el lugar hasta el que había leído (*Start of the book* antes de la primera ejecución). **Checkpoints**, en el panel Processing, los muestra, del más reciente al más antiguo: la parte hasta la que había leído el seguimiento, la hora, qué tipo de ejecución vino después y cuánto añadió y retiró. Solo aparecen los puntos de control cuya parte está en la rama activa.

**Return to this point**, en una fila, deshace esa ejecución y todo lo posterior: los personajes y sus conocimientos, las partes procesadas y el registro de cambios automáticos pasan a ser los del punto de control, y la siguiente ejecución vuelve a leer las partes posteriores a su parte, incluidas las de la ejecución deshecha. Tus ajustes y el punto de inicio se quedan como están ahora. Pide confirmación primero, porque se deshace todo lo aprendido después del punto de control, también los cambios que hayas hecho a mano desde entonces; lo que tenía el seguimiento se guarda como un punto de control (*before a return to a checkpoint*), así que puedes volver a él. Úsalo cuando una ejecución o una serie de ejecuciones haya salido mal, o después de restaurar una copia de seguridad antigua del libro, si quieres que el seguimiento se ponga al día desde un punto en el que confías.

El seguimiento conserva los últimos 20 puntos de control de un libro, y siempre el anterior a la última ejecución, por muchas peticiones que haya necesitado esa ejecución (una ejecución larga crea un punto de control antes de cada una de sus peticiones): esa fila dice *the latest run starts here*, de modo que la ejecución entera se puede deshacer incluso cuando sus otros puntos de control han desplazado a los más antiguos. Se guardan entre tus archivos (*Resources*, agrupados por libro), no en el libro, así que las copias de seguridad y las copias del libro no los incluyen.

Con **Ask before applying** desactivado, la parte nueva se lee en cuanto es definitiva: cuando termina la generación o, si el libro tiene activada la anotación automática (y la reescritura) o una traducción, cuando eso termina, de modo que el modelo lee el texto que conservas y trabaja mientras tú lo lees. Es un paso de [lo que viene después de la parte](../books/story-editor.md#what-follows-a-generated-part). La siguiente generación encuentra entonces los conocimientos al día y no espera. Lo que quede pendiente (una ejecución que detuviste, una ventana que cerraste) se lee antes de la siguiente generación, como antes.

Mientras el modelo trabaja, un pequeño **panel de progreso** flota sobre la página. **No es modal**: puedes seguir leyendo y editando la historia, y puedes **arrastrarlo** por su título. Al cerrarlo se oculta, pero el trabajo continúa (**Cancel** lo detiene).

![El panel de progreso](../../images/plugin-knowledgetracker-progress.png)

Mientras el modelo responde, el panel muestra **What the model is writing** a medida que llega: primero su razonamiento y después la respuesta, para que una larga espera con un modelo lento no sea una barra vacía. Cuando la petición termina, el mismo texto queda en **What the model thought** (un bloque por cada petición de la ejecución, con lo que respondió), también cuando no propuso **nada** y no se abre ninguna revisión: la pestaña conserva un botón **Last run: what the model thought** que vuelve a abrir el panel, para que veas por qué no se añadió nada.

Cuando el modelo ha respondido, el panel lo indica y muestra **Review changes**; el mismo botón está en el panel de procesamiento de la pestaña (*3 changes to review*). **La revisión nunca se abre sola.** Es una tabla de los cambios, agrupados por personaje:

![Revisión de los cambios](../../images/plugin-knowledgetracker-review.png)

Debajo de la tabla, **What the model thought** (cerrado al principio) contiene el razonamiento del modelo que precedió a su respuesta, cuando el modelo lo envía: muestra por qué se propuso un cambio, o por qué falta uno que esperabas, para que puedas valorar el cambio antes de aplicarlo. Un modelo que no razona no muestra nada ahí.

| | |
|---|---|
| La casilla | Si el cambio se aplica. Al principio están todas marcadas; cada personaje tiene **Check all** / **Uncheck all**. |
| **Retract** / **Add** | Una retirada convierte un elemento en antiguo (se conserva, consulta [la pestaña](#the-knowledge-tab)). Una adición es un elemento nuevo, *Knows* o *Does not know*. El texto y el tipo de una adición se pueden **editar** antes de aplicarla. |
| La cita | Las palabras de la parte que lo demuestran, y en qué parte están. Una cita que no se encuentra en esa parte aparece señalada: puede que el modelo se la haya inventado, compruébala antes de aceptar. |

**Apply** aplica los cambios marcados y sigue adelante. **Cancel** detiene toda la serie y no cambia nada: las mismas partes se proponen de nuevo la próxima vez. Una adición que desmarques **se conserva como conocimiento antiguo** con su cita (puedes restaurarla); una retirada sin marcar deja el elemento como está. Lo que dijo el modelo y no se pudo usar (un personaje por el que no se le preguntó, un elemento que no existe, un cambio sin cita, algo que el personaje ya sabe) aparece en *Left out*. Lo que se aplicó lleva su parte, así que **Reprocess from here** lo retira de nuevo. Si la historia cambió mientras revisabas (otra rama, una parte borrada), los cambios no se aplican y vuelves a procesar.

Las partes se leen en **ejecuciones** de **Parts per run** (1 por defecto); una que no cabe en el contexto del modelo se recorta hasta lo que cabe. Una serie continúa, ejecución tras ejecución, hasta la última parte asentada; en una serie que te pregunta, una ejecución en la que el modelo no encontró nada se salta sin preguntar. Con **Ask before applying** desactivado, los cambios se aplican enseguida y el panel lleva un registro con una línea por ejecución.

!!!
El prompt se ha probado con un modelo en unas pocas escenas, no de forma amplia: evita que los personajes aprendan lo que no percibieron, pero revisa lo que se propone, sobre todo en el caso de personajes que están en una escena larga. La petición se envía al modelo que elijas más abajo, con el coste y la privacidad habituales de ese servicio.
!!!
<a id="tidying-the-knowledge"></a>

## Ordenar el conocimiento

El modelo anota lo que aprende cada personaje y, a lo largo de una historia extensa, la lista crece y acumula más detalles menores de los que querrías enviar al modelo en cada petición. **Tidy knowledge** (junto a **Process now**, necesita el ajuste del modelo) le pide al modelo que vuelva a leer lo que sabe un personaje, con las últimas partes procesadas de la historia como contexto, y que

- **descarte** un elemento que no vale la pena conservar: trivialidades, un detalle de una escena que vieron todos los que estaban en ella (la historia ya lo recoge), algo que los acontecimientos posteriores han dejado atrás, algo que dice lo mismo que otro elemento;
- **fusione** varios elementos sobre un mismo asunto en uno solo que conserve todos los hechos.

Un elemento descartado o fusionado no se borra: pasa a ser *Old knowledge* y se puede restaurar. Los cambios se revisan, como los de una lectura (lo decide **Ask before applying**), o se aplican de inmediato y se anotan en el registro con un botón **Revert**.

La pasada solo puede tocar lo que el modelo aprendió y tú no has **bloqueado**. Los elementos iniciales, los que añadiste o editaste a mano, los bloqueados y los antiguos nunca se modifican (los dos primeros tipos y los bloqueados se le muestran al modelo para que pueda ver qué duplicaría un elemento). Que ninguna parte haya mencionado un secreto desde hace mucho tiempo no es motivo para descartarlo, y el prompt así lo indica; cuando el modelo duda, conserva el elemento. Un personaje con menos elementos aprendidos por el modelo que los que marca **Tidy: from this many items** (8) no se ordena, y **Tidy: parts of context** (10) es cuántas de las últimas partes procesadas lee.

**Tidy automatically** (un ajuste, desactivado de forma predeterminada) ejecuta la ordenación por sí sola al final de un proceso cuyos cambios se aplican sin preguntar (con **Ask before applying** desactivado, y por tanto también la lectura automática de las partes nuevas), una vez que el modelo ha leído **Tidy after this many parts** (10) partes desde la última ordenación. Lo que cambia se aplica y se anota en el registro con un botón **Revert**, y el registro del proceso lo indica. Un proceso que revisas tú nunca inicia una ordenación por sí solo, y un personaje con muy pocos elementos se omite sin consultar al modelo.

Lo mismo desde la barra de comandos: `knowledge-tidy` (`ask true` para obtener los cambios en forma de lista; la pestaña abierta muestra entonces el botón de revisión), y `lock-knowledge` / `unlock-knowledge` con el personaje y el número del elemento.

<a id="settings"></a>

## Ajustes

El engranaje situado junto a *Track a character*:

| Ajuste | |
|---|---|
| **In prompt** | Inserta el bloque en el prompt de cada generación. El botón se pone verde mientras está activado. |
| **Depth** | Dónde se coloca, contando en mensajes desde el final del prompt: `0` después de las instrucciones del turno, `1` justo antes de ellas. Nunca va antes del prompt de sistema. |
| **Role** | Si se envía como mensaje *System*, *Assistant* o *User*. |
| **Say that nothing else is known** | La línea de mundo cerrado. |
| **Give what the characters know to the annotation** | Activado (predeterminado): [Annotate with AI](#annotating-with-what-the-characters-know) recibe lo que sabían los personajes seguidos de la parte en el momento en que esta empieza. |
| **Process new parts automatically** | Consulta [Procesamiento](#processing). |
| **Read what the characters learn with the model** | Al procesar, se le pregunta al modelo qué ha aprendido cada personaje seguido y este lo propone. Desactivado (predeterminado): el procesamiento solo anota quién ha conocido a quién, lo cual no cuesta nada. |
| **Ask before applying** | Activado (predeterminado): cada propuesta se muestra para su revisión. Desactivado: se aplica de inmediato y se anota en el registro. |
| **Let the model read earlier parts** | Mientras lee las partes nuevas, el modelo puede leer la parte en la que se aprendió un elemento (los elementos dicen "learned in part 12"), para ver si lo que está leyendo lo confirma, lo repite o lo contradice: algo sabido de oídas que ahora se ve con los propios ojos, por ejemplo. Como máximo 5 lecturas de una parte cada una por petición, el texto de una parte larga se recorta a lo que cabe en el contexto, y la revisión muestra qué partes ha leído. Cada lectura es una ronda más hacia el modelo, así que está desactivado de forma predeterminada. Un modelo que no puede llamar a funciones lee la petición como antes. |
| **Parts per run** | Cuántas partes lee una petición. Un número mayor sale más barato, pero produce una respuesta más larga y una revisión más difícil. |
| **Tidy automatically**, **Tidy after this many parts** | La pasada de ordenación se ejecuta sola al final de un proceso que aplica sus cambios sin preguntar, cada este número de partes (10). Desactivado de forma predeterminada. |
| **Tidy: parts of context** | Cuántas de las últimas partes procesadas lee la pasada de ordenación (10). |
| **Tidy: from this many items** | Un personaje con menos elementos aprendidos por el modelo (y no bloqueados) no se ordena (8). |
| **Lorebook for the model** | *Entries the parts activate* (predeterminado: las entradas que una generación usaría para estas partes), *The whole lorebook* (todas las entradas; cuando no cabe en el contexto, se envían las activadas y la nota lo indica) o *No lorebook*. |
| **Model / Protocol for the extraction** | Vacío: el modelo del libro. Para esto basta un modelo más barato y, en un servidor que mantiene una sola caché de prompt, usar un modelo aparte evita que esta se reemplace. |
| **Separators of this book** | Cómo se divide en nombres el campo de personajes presentes, uno por línea (una línea nueva es `\n`). Una palabra como `and` divide cuando está entre espacios, así que *Jack and Jill* sigue siendo un solo nombre hasta que la añadas. |
| **My separators (all books)** | Lo mismo para todos tus libros. Los separadores propios del libro tienen prioridad; si no hay ni unos ni otros, se usan los integrados. |

**Use these settings for new books** (debajo de los ajustes del modelo) guarda los ajustes de este libro, incluidos la lectura con el modelo, el modelo y el protocolo, como aquellos con los que empieza un libro en el que nunca se ha usado Knowledge Tracker, de modo que un libro nuevo lee con tu modelo desde su primer proceso. Los separadores del libro se quedan en él. **Forget the settings for new books** vuelve a los ajustes integrados. Los libros que ya usan el seguimiento conservan sus propios ajustes.

## Prompts

El mensaje de sistema de la lectura (**Knowledge extraction prompt**) y el de la pasada de ordenación (**Knowledge tidy prompt**) son [ajustes heredados](../books/prompts.md#inherited-settings): un libro usa el suyo; si no, el de la carpeta más cercana por encima de él que defina uno; si no, el tuyo; y, si no, el texto integrado que se probó con un modelo real.

Configúralos en la pestaña *Prompts* del libro, en *Extension Settings*, en el cuadro de diálogo de una carpeta o, para todos tus libros, en *Settings → Extension Settings → Knowledge Tracker* (si está vacío, se muestra el texto integrado en gris). Conserva el formato de respuesta JSON del texto integrado: el plugin lee la respuesta basándose en él. Las instrucciones para `read_part` las añade el plugin cuando el modelo puede leer partes anteriores, así que tu prompt no las necesita.
<a id="annotating-with-what-the-characters-know"></a>

## Anotar con lo que saben los personajes

El bloque anterior evita que el modelo haga omnisciente a un personaje *mientras escribe*. Los mismos registros ayudan también a encontrar los deslices que se colaron de todos modos. Cuando un modelo [anota una parte](../books/annotations.md#letting-a-model-annotate) (**Anotar con IA**, un intervalo de partes, la anotación automática, `/generate-annotation`), el seguimiento le dice lo que sabían los personajes seguidos de esa parte **cuando la parte comienza**, y el editor señala a un personaje que dice, piensa o hace lo que no puede saber: *Fiora saluda a Thomas por su nombre; los registros dicen que nunca lo ha conocido.* La nota nombra el hecho.

- **Los hechos son los de la parte, no los del final del libro.** Lo que un personaje aprendió en una parte posterior todavía no se sabe; un elemento que una parte posterior retracta seguía siendo cierto. Lo que aporta la propia parte (lo que se aprende, a quién se conoce, lo que deja de ser cierto en ella) se enumera aparte, para que la primera mitad de la parte no se coteje con la segunda.
- **Qué personajes.** Los seguidos que figuran en los *Present Characters* de la parte, son su punto de vista o se nombran en su texto (una palabra completa, sin distinguir mayúsculas, también los alias).
- **Se omiten los elementos que no son hechos en ningún momento**: los que retractaste a mano, los que descartó la pasada de limpieza y los que rechazaste en una revisión.
- **Solo lo que está registrado.** Se le dice al modelo que lo que los registros no dicen no es un hecho, así que no señala a un personaje por algo de lo que el seguimiento simplemente nunca tuvo noticia. *Indicar que no se sabe nada más* añade además «(nobody else)» a las personas que un personaje ha conocido.
- Si el seguimiento no leyó una parte anterior a la revisada, los hechos lo indican: falta lo que los personajes aprendieron allí, y usar antes **Procesar ahora** da una revisión mejor.
- Los hechos cuestan tokens en la petición de la anotación, solo en las partes que tienen un personaje seguido. Desactívalos con **Dar a la anotación lo que saben los personajes**.

<a id="the-block-as-a-macro"></a>

## El bloque como macro

En lugar de la inserción automática (o además de ella) puedes colocar el bloque tú mismo con la [macro {%{`{{command::knowledge-tracker-block::<characters>}}`}%}](../templates/macros.md#commands). El argumento es la lista de los personajes de la escena, de modo que una plantilla puede pasar el campo de la parte:

```
{%{{{command::knowledge-tracker-block::{{presentCharacters}}}}}%}
```

La macro imprime el bloque tanto si **En el prompt** está activado como si no, así que desactívalo cuando uses la macro, o el modelo lo recibirá dos veces. La profundidad y el rol no se aplican a la macro (el bloque forma parte del mensaje que la contiene). No imprime nada cuando ninguno de los personajes de la lista está en seguimiento. La respuesta de una macro de comando se guarda con la parte desde la que continúa la parte nueva, así que una segunda generación desde la misma parte no ve un cambio que hayas hecho entre medias; una regeneración y un swipe vuelven a preguntar.

<a id="commands"></a>

## Comandos

Para la [línea de comandos](../commands/index.md) y para los agentes:

| Comando | |
|---|---|
| `knowledge-status` | Los ajustes y en qué punto está el procesamiento. |
| `list-tracked-characters`, `add-tracked-character`, `update-tracked-character`, `delete-tracked-character` | Los personajes seguidos, indicados por nombre, alias o número. |
| `list-knowledge`, `add-knowledge`, `retract-knowledge`, `restore-knowledge`, `delete-knowledge` | Los elementos de un personaje, indicados por su número en `list-knowledge`. |
| `knowledge-process` | Procesa ahora (`parts`: como máximo esa cantidad). Con el modelo activado, `ask true` devuelve lo que encontró el modelo como cambios numerados y los retiene: todavía no se cambia nada. La pestaña Conocimiento, si está abierta, muestra un botón **changes found by a command** que abre la revisión habitual (Aplicar / Cancelar); un agente los aplica con `apply-knowledge-changes`. |
| `apply-knowledge-changes` | Aplica los cambios retenidos, todos o los números indicados (lo mismo que **Aplicar** en la revisión de la pestaña). |
| `knowledge-tidy` | La pasada de limpieza. Con `ask true` devuelve los cambios como una lista numerada y los retiene (la pestaña muestra un botón para revisarlos; `apply-knowledge-changes` los aplica). |
| `lock-knowledge`, `unlock-knowledge` | Bloquea un elemento (personaje, número de elemento) para que la pasada de limpieza no lo toque, o lo desbloquea. |
| `knowledge-reprocess` | Reprocesa a partir de una parte (su identificador o posición); antes pide confirmación. Con el modelo activado solo hace retroceder el estado; `knowledge-process` vuelve a leer las partes. |
| `knowledge-set-start` | Fija el punto de partida; sin una parte, el comienzo del libro. |
| `knowledge-tracker-block` | El bloque como texto, para la macro. |

La línea de comandos separa sus argumentos por los espacios: pon entre comillas una lista de personajes (`/knowledge-tracker-block "Fiora, Mara"`).

<a id="storage"></a>

## Almacenamiento

Todo se guarda con el libro (en sus atributos), así que forma parte de las [copias de seguridad del libro](../books/backups.md) y de las copias. Los [puntos de control](#returning-to-an-earlier-point) no: son archivos tuyos vinculados al libro.
