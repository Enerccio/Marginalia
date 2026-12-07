---
label: Anotaciones
order: 95
---

# Anotaciones

Una **anotación** es una nota para ti sobre un pasaje de una parte: *escena floja*, *la cronología está mal*, *revisar*. Funciona como
un comentario en un procesador de texto: el texto de la historia queda limpio, el pasaje solo se marca y la nota vive a
su lado. Las notas también pueden venir de un modelo o de una [extensión](../extensions/index.md) que revisa la historia.

Una anotación es **para el autor**. No se envía al modelo a menos que tú lo indiques para esa nota; consulta
[Dar una nota al modelo](#giving-a-note-to-the-model).

<a id="what-an-annotation-is"></a>

## Qué es una anotación

| | |
|---|---|
| **Pasaje** | Las palabras de las que trata la nota, o la **parte entera**. |
| **Nota** | Lo que quieres recordar. |
| **Tipo** | Una palabra opcional que eliges tú (*continuidad*, *estilo*, *ritmo*...). |
| **Origen** | Quién la escribió: tú, un modelo (*AI*), un *agent* o una *extension*. La marca en el texto tiene un color distinto para cada uno. |
| **Estado** | *Open*, *Resolved*, *Dismissed* u *Orphaned*. Solo las notas abiertas se marcan en el texto. |

Una parte puede tener cualquier número de anotaciones, incluso sobre pasajes que se solapan.

<a id="making-an-annotation"></a>

## Crear una anotación

**Sobre un pasaje.** Selecciona las palabras en el texto de la parte (pueden tener formato y la selección no tiene que ser
exacta), luego haz **clic derecho** sobre ellas (una pulsación larga en un teléfono) y elige **Annotate selection**, o pulsa su [tecla](story-editor.md#keyboard-shortcuts) (`a`). La ventana muestra el pasaje; escribe la nota, un
tipo opcional e indica si el modelo recibe la nota, y pulsa **Save**. El menú (☰) de la parte no tiene esa opción: al abrirlo se pierde la selección. El menú del clic derecho tiene **Annotate selection**, [**Redraft selection**](story-editor.md#redrafting-only-a-passage) y **Copy**, y sustituye
al del navegador sobre el texto de una parte, por eso también tiene **Copy**. Mientras se edita la parte, se usa la selección del
editor: primero se guarda la edición.

**Sobre la parte entera.** Elige **Annotate part** en el menú de la parte.

**Con un modelo.** Elige **Annotate with AI**; consulta [más abajo](#letting-a-model-annotate).

**Desde la línea de comandos** (y para extensiones): [`/create-annotation`](../commands/index.md#annotations).

![El menú del clic derecho sobre el texto de una parte](../../images/story-text-menu.png)

![La ventana de una anotación nueva](../../images/annotation-dialog.png)

<a id="reading-the-annotations"></a>

## Leer las anotaciones

Un pasaje con una nota abierta aparece subrayado con una **línea ondulada**, con un color según quién escribió la nota (azul tú, naranja un
modelo, verde un agente, rojo una extensión). Una nota que está dentro de otra se subraya más abajo, para que se vean las dos.

![La nota de un pasaje subrayado, abierta junto a la marca](../../images/annotation-popover.png)

- **Haz clic en el texto subrayado** para ver las notas que abarcan ese punto (todas ellas donde los pasajes se solapan). Se abren
  junto al texto; en un teléfono, toca el pasaje.
- Un **bocadillo con un número** en la cabecera de una parte cuenta las notas de la parte que requieren atención. Haz clic en él para
  verlas todas, también las que tratan de la parte entera y las que han perdido su pasaje.
- En el **margen** (el menú de engranajes de la historia, **Annotations in the margin**; solo en ordenador, y se recuerda para ti), las notas de cada parte aparecen en una columna
  a la izquierda de su texto, en el orden de sus pasajes, en lugar de en la ventana emergente. La nota bajo el puntero y su pasaje subrayado se iluminan a la vez, y un clic en
  un pasaje hace visible su nota. Son las mismas notas (resolver, editar...); las notas resueltas y descartadas no se muestran ahí, igual que no se subrayan.
- La pestaña **Annotations** enumera las notas de todo el libro, agrupadas por parte en el orden de la historia, con un filtro
  (*Need a look*, *Closed*, *All*). **Show in story** (o el número de la parte) te lleva a la parte.

![Las notas en el margen de una parte](../../images/annotations-margin.png)

![La pestaña Annotations](../../images/annotations-tab.png)

Cada nota muestra quién la escribió, su tipo, su estado, el pasaje, la nota y estas acciones:

| | |
|---|---|
| ✓ **Resolve** | El problema está solucionado. La nota desaparece del texto y se queda en la lista. |
| ✗ **Dismiss** | No merece la pena ocuparse de la nota. Ocurre lo mismo. |
| ↶ **Reopen** | Recupera una nota cerrada. |
| ✎ **Edit** | Cambia la nota y el tipo. |
| 🗑 **Delete** | Elimina la nota; se puede restaurar desde la [papelera](../trash.md). |
| **Give to the model with the part** | Ver más abajo. |
| **Attach to selection** | Para una nota sin pasaje: selecciona texto en la parte y luego haz clic aquí. |

<a id="annotations-follow-the-text"></a>

## Las anotaciones siguen al texto

No tienes que preocuparte de dónde está una nota cuando editas. Marginalia mantiene el pasaje de cada nota junto a las palabras
de las que trataba:

- el texto añadido o eliminado **antes** del pasaje lo desplaza;
- una edición **dentro** del pasaje lo alarga o lo acorta;
- las palabras que escribes **justo al principio o al final** del pasaje quedan fuera de él;
- corregir una errata en un pasaje de una sola palabra mantiene la nota en esa palabra.

Cuando el pasaje se **elimina** o se reescribe de modo que no se puede encontrar, la nota pasa a estar **Orphaned**. Se conserva: asóciala
a otro pasaje (**Attach to selection**), descártala o elimínala. Si recuperas las palabras (deshacer), la nota
vuelve a encontrar su pasaje.

Cuando una parte se **genera de nuevo**, el texto es nuevo, así que las notas vuelven a buscar sus pasajes por las palabras que citaban;
aquellas cuyas palabras han desaparecido quedan huérfanas. Cuando dos partes se [fusionan](story-editor.md#merging-a-part-into-the-previous-one), las notas de la posterior pasan a
la parte fusionada. Una **rama** de una parte copia sus notas. Las notas forman parte de las [copias de seguridad](backups.md), de las copias de un libro y
de las exportaciones de una copia de seguridad.
<a id="letting-a-model-annotate"></a>

## Dejar que un modelo anote

**Annotate with AI**, en el menú de una parte, pide a un modelo que la revise. Indicas qué debe buscar (*señala errores de continuidad*,
*diálogos flojos*, *contradice el lore*; si lo dejas vacío, se usa lo que el libro, su carpeta o tus ajustes
[hayan fijado de una vez](prompts.md#annotate-prompt) y, si no, la tarea del prompt), eliges el modelo y pulsas **Annotate**.

El modelo lee la parte igual que lo hace el [reescrito](story-editor.md#redrafting-a-part): la parte, la historia anterior (la historia
más antigua en forma de [resúmenes](summaries.md)), toda la historia posterior que quepa, el lore y el estilo del libro, y las
notas que la parte ya tiene, para no repetirlas. Nunca da posiciones: **cita** el pasaje, y Marginalia
busca la cita en el texto. Una cita que no se encuentra no se pierde: la nota se propone como una nota sobre toda la parte,
marcada como *not found in the text*.

**No se añade nada al libro hasta que lo aceptas.** Las notas que propone el modelo aparecen en una lista, cada una con su casilla (todas
marcadas); desmarca las que no quieras y elige **Add the selected annotations**.

En un ordenador, la ventana no bloquea la historia, y puedes plegarla en la esquina de la página mientras el modelo trabaja; consulta
[Trabajar junto a la ventana](story-editor.md#working-beside-the-redraft-and-annotation-windows).

| Opción | |
|---|---|
| **Model** | El modelo que revisa. Si está vacío, es el **Default model for annotating** de tus [ajustes](../account.md#general-settings) y, si no, el modelo del libro. Revisar es una tarea de análisis, así que a menudo no es el modelo que escribe la prosa. |
| **Answer format** | *Automatic* (estructurado, cuando el modelo puede responder en JSON), *Structured (JSON)*, *Text blocks* (para modelos que no se ciñen a un formato) o *Free critique, then extraction* (el modelo escribe una crítica libre y un segundo modelo, normalmente más barato, la convierte en notas: elígelo en **Model that extracts the notes**). |

![Las notas que un modelo propone para una parte](../../images/annotate-ai-proposals.png)

**Un rango de partes (por lotes).** **Annotate with AI**, en el menú de una parte, revisa solo esa parte. Para revisar varias, abre el
menú de ajustes (⚙) de la historia y elige **Annotate a range of parts with AI** (también en el teléfono). Es la misma ventana, en la que además
eliges **From part** y **To part** (ambos son obligatorios y **Annotate** espera a que los indiques; no importa cuál
sea el anterior; solo aparecen las partes que tienen texto). **Annotate** revisa entonces las partes del rango una tras otra, con las mismas instrucciones, formato
de respuesta y modelo, y cada una se lee con la historia que la rodea, como si fuera una sola parte. Las propuestas aparecen agrupadas bajo el número de
su parte, todas marcadas, y **Add the selected annotations** añade cada una a su parte. **Stop** detiene la parte en curso
y no empieza ninguna más; lo que se haya encontrado hasta entonces permanece en la lista. Si la respuesta sobre una parte no se puede leer o la parte
no cabe en el contexto del modelo, se salta (la ventana indica cuál) y el proceso continúa; un fallo del modelo pone fin al proceso.
Cada parte es una petición al modelo, así que un rango largo cuesta otras tantas peticiones (y tokens).

![Anotación de un rango de partes: las propuestas aparecen bajo el número de su parte](../../images/annotate-ai-batch.png)

**Datos de las extensiones.** Una [extensión](../extensions/index.md) que sepa más sobre la historia de lo que dice su texto puede transmitírselo al
revisor, que entonces marca como errores de continuidad los pasajes que lo contradicen. El [Knowledge Tracker](../extensions/knowledge-tracker.md#annotating-with-what-the-characters-know)
lo hace: le dice al modelo qué sabía cada personaje seguido de la parte cuando esta empieza, de modo que se anota si un personaje usa un nombre que nunca
ha oído. Los datos están en el [prompt de anotación](prompts.md#annotate-prompt) incorporado (un prompt propio tiene que usar
`{%{{{facts}}}%}`); sin una extensión así, el prompt queda como estaba.

Si una respuesta no se puede leer, Marginalia le dice al modelo qué falla y vuelve a preguntar, tantas veces como indiquen los
**Retries** de la IA (2, salvo que lo hayas cambiado; consulta [modelos](../inference-providers.md)); si sigue sin poder leerse, se muestra la
respuesta del modelo para que el trabajo no se pierda. El prompt es el [prompt de anotación](prompts.md#annotate-prompt).

<a id="annotating-every-new-part-automatically"></a>

### Anotar automáticamente cada parte nueva

El menú de ajustes (⚙) de la historia tiene **Automatic annotation** (también en el teléfono; una marca de verificación indica que está activada). Hace que el
libro revise cada parte justo después de generarla y, opcionalmente, que la reescriba. Los ajustes se guardan con el libro:

| Opción | |
|---|---|
| **Model**, **Protocol** | El modelo que revisa. Si está vacío, es el modelo del libro (no el **Default model for annotating** de tus ajustes, que es con el que empieza la ventana que abres tú). |
| **What to look for** | Las instrucciones, como en **Annotate with AI**. Si está vacío, se usa lo que el libro hereda (consulta [Prompt de anotación](prompts.md#annotate-prompt)) y, si no, la tarea del prompt; cuando empiezas con el campo vacío, este muestra después el texto que se ha usado. |
| **Annotate every generated part automatically** | La activa. Después de generar una parte (una parte nueva, un swipe o una regeneración; no una que se haya detenido o haya fallado), el modelo la revisa **de inmediato**, sin ventana: el [panel de las ejecuciones](story-editor.md#the-panel-of-the-runs) la muestra como un paso de [lo que sigue a la parte](story-editor.md#what-follows-a-generated-part). |
| **Add the annotations without asking** | Cuando el modelo termina, se añaden las notas que ha encontrado. Sin esta opción, la ventana de anotación se abre con las propuestas (en la página en la que generaste; desde **Review** en el panel, en cualquier página) y espera a que las elijas, como cuando la inicias tú. |
| **Then redraft the part to address the annotations** | Solo junto con la anterior. Una vez añadidas las notas, el modelo [reescribe](story-editor.md#redrafting-a-part) la parte, con las anotaciones abiertas de la parte y sin instrucciones propias. Escribe con el modelo del libro y no toca los resúmenes: la parte es nueva y ningún resumen la describe. Si el modelo no ha encontrado nada, no hay nada que reescribir. |
| **Apply the redraft without asking** | Solo junto con la reescritura. Cuando el modelo termina, el texto reescrito sustituye al texto de la parte y las notas que ha atendido se marcan como resueltas. Sin esta opción, o si cambiaste la parte mientras el modelo escribía, se abre la ventana de reescritura con el resultado y te espera. |

La ventana de reescritura que te espera tiene dos pestañas: **Redrafted text** (el texto, su razonamiento y las diferencias respecto a la parte) y **Original text with annotations** (la parte tal como estaba, con los pasajes de las notas abiertas marcados como en la historia y las notas debajo; haz clic en una marca para saltar a su nota, o pasa el puntero sobre cualquiera de las dos para iluminar ambas). Mira el original para ver qué se le pidió al modelo que atendiera, y cambia el texto o aplícalo.

![Los ajustes de la anotación automática](../../images/annotate-auto.png)

**Cerrar una ventana que te espera, o pulsar Stop en el panel, pone fin a lo que sigue a la parte.** No se añade ni se aplica nada más, y
los pasos posteriores (una traducción, el audio) no se ejecutan; el mensaje del panel los nombra, para que puedas hacerlos a mano. Lo que ya se
haya añadido o aplicado se queda. Mientras se ejecuta la reescritura, no se puede generar una parte nueva (continuaría a partir del texto antiguo); mientras se
están creando las notas, sí se puede.

Cada parte generada cuesta al menos una petición más al modelo (dos con la reescritura). Si generas con un servidor local que solo guarda un prompt en su caché,
la revisión sustituye en ella a la historia y la siguiente generación tiene que volver a leer la historia: elige otro **Model** para la revisión, o
un segundo servidor.
<a id="watching-for-phrases"></a>

## Vigilar frases

Una **lista de frases vigiladas** recoge las palabras que no quieres en la prosa: clichés (*un escalofrío le recorrió la espalda*, *tapiz*), los tics de
un modelo, un nombre que descartaste. Cada parte se revisa en busca de ellas **sin ningún modelo**, y cada lugar donde se encuentra una frase se convierte en una anotación de
ese pasaje (su origen es *Phrase watch list*, y junto a él se indica la entrada con la que coincidió). A partir de ahí es una nota como cualquier otra:
deja que la [reescritura](#redrafting-to-address-the-notes) se ocupe de ella, o usa **Dismiss** con una coincidencia que esté bien (en un diálogo, por ejemplo).

![La lista de frases vigiladas de un libro](../../images/phrase-watch-dialog.png)

Las frases no quedan prohibidas en la salida del modelo. Una prohibición solo detendría una frase una vez empezada y empujaría al modelo hacia el
sinónimo más cercano; una nota sobre el texto terminado permite reescribir el pasaje en su conjunto.

**Dónde están las listas.** En tus ajustes hay una pestaña **Phrase watch list** con tu lista, que usan todos los libros; una
[carpeta](folders.md#folder-settings) añade una lista para los libros que contiene y las carpetas que están por debajo, y un libro añade la suya en **Phrase watch
list**, en el menú de ajustes (⚙) de la historia. Las listas se suman. Una entrada con la misma frase que una heredada la sustituye (para darle
otra plantilla, por ejemplo), y una marcada como **Off here** la quita para esa carpeta o ese libro; las frases heredadas aparecen debajo de las tuyas,
cada una con **Switch off here**.

**Cómo se encuentra una frase.** Sin distinguir mayúsculas de minúsculas y solo como palabras completas (*tapiz* no se encuentra en
*tapices*); cualquier espacio o salto de línea coincide con cualquier otro, y las comillas y los apóstrofos rectos y tipográficos coinciden entre sí. Marca **Regular expression** para escribir en su lugar una
[expresión regular](../regular-expressions.md), que tampoco distingue mayúsculas de minúsculas. Una expresión que no se pueda usar se rechaza al
guardar. Como máximo se crean 100 notas en una parte.

**Plantillas de anotación.** Lo que dice una nota es una **plantilla de anotación** de tus ajustes (la misma pestaña): un nombre, la **Note**, donde
`{%{{{match}}}%}` son las palabras encontradas y `{%{{{phrase}}}%}` la entrada de la lista, un **Type** (el color de la marca) y **Give to the model
with the part** (consulta [Dar una nota al modelo](#giving-a-note-to-the-model)). Cada entrada de una lista elige una; una entrada sin plantilla
recibe una nota integrada (*Watched phrase: "…"*), sin tipo y que no se da al modelo.

**Cuándo se revisan las partes.** En **Phrase watch list** del libro:

| Opción | |
|---|---|
| **Annotate the watched phrases in every generated part** | Después de generar una parte, se revisa justo después de la [anotación automática](#annotating-every-new-part-automatically) (un paso de [lo que sigue a la parte](story-editor.md#what-follows-a-generated-part), esté o no activada la anotación automática). Cuando el libro además reescribe automáticamente (**Add the annotations without asking** y **Then redraft the part…** de la anotación automática), la reescritura se ocupa también de estas notas; una reescritura aplicada sin preguntar se vuelve a revisar y, si ha vuelto a escribir alguna frase, se reescribe de nuevo, tres veces como máximo (las coincidencias de la última quedan como notas para ti). Las partes que escribe un [agente](../agents.md) también se revisan. |
| **Save and scan the story** | Guarda la lista y revisa ahora las partes de la rama activa, para un libro que ya está escrito: todas, o las que van de **From part** a **To part** (los números de las partes en la rama). El comando `/scan-phrases [from to]` hace lo mismo. |

Un lugar que ya tiene una nota de la lista para la misma frase no recibe una segunda, tampoco si la descartaste, así que la historia se puede
volver a revisar después de que haya cambiado. Una nota resuelta no cuenta: cuando la frase sigue ahí (una reescritura la ha vuelto a escribir), recibe
una nota nueva. Las plantillas de anotación pertenecen a tus ajustes: un libro exportado con lo que hereda se lleva
las frases consigo, y en otra instalación sus notas son la integrada.

<a id="giving-a-note-to-the-model"></a>

## Dar una nota al modelo

Marca **Give to the model with the part** en una nota y pasará a ser también una nota para el modelo: las notas de las partes que están
en el prompt van a la plantilla maestra como `{%{{{annotations}}}%}` (la plantilla integrada tiene un bloque *Author's notes on the
story*; una plantilla propia tiene que usar la variable). Solo se dan las notas **abiertas** que tengan esta casilla marcada, y solo las de las
partes que caben en el prompt. Úsala para lo que el modelo debe tener presente mientras continúa (*este personaje está escondiendo
la carta*), no para observaciones de edición.

<a id="redrafting-to-address-the-notes"></a>

## Reescribir para atender las notas

Cuando una parte tiene notas abiertas, la ventana de [reescritura](story-editor.md#redrafting-a-part) muestra una casilla **Deal with the open
annotations of the part**. Si está marcada, el modelo recibe las notas (el pasaje y la nota) junto con tus instrucciones y
reescribe la parte para atenderlas; cuando aplicas la reescritura con **Apply**, esas notas se marcan como resueltas. En la
[reescritura de una selección](story-editor.md#redrafting-only-a-passage) solo se dan las notas cuyo pasaje se solapa con la
selección.

<a id="commands"></a>

## Comandos

[`/list-annotations`](../commands/index.md#annotations), `/get-annotation`, `/create-annotation`, `/update-annotation`,
`/resolve-annotation`, `/reattach-annotation` y `/delete-annotation` trabajan con las notas desde la línea de comandos.
Las extensiones pueden usar los mismos comandos. [`/generate-annotation <part>`](../commands/index.md#annotations) es **Annotate with AI** en forma de comando: el modelo revisa la parte con el modelo del libro
(un agente usa su propio modelo cuando *Write the book with the model of the agent* está activado; `profile` elige otro perfil de modelo del agente), con las instrucciones, el formato de respuesta y el prompt del libro, y cada nota que encuentra se añade al momento,
ya que no hay nadie que las elija. Es una sola petición al modelo, así que se ejecuta por separado y consume tokens.

<a id="annotations-and-agents"></a>

## Anotaciones y agentes

Un [agente](../agents.md) lee y escribe anotaciones con los mismos comandos: puede anotar un libro entero (*continuidad*, *estilo*...), resolver las notas que ha atendido, editarlas
o borrarlas. Trabaja sobre una copia del libro, así que nada llega a tus notas hasta que [revisas el resultado](../agents.md#reviewing-the-result):

- Una nota creada por el agente es una línea **Annotation - Added**; una que ha resuelto, descartado o reescrito aparece como **Changed** (con la nota, el tipo, el estado y *give to the model* como
  campos, cada uno con su propia casilla **Take this change**); una que ha borrado, como **Deleted**. Las notas de una parte que el agente ha borrado se van con la parte y no tienen líneas.
- La línea dice en qué parte está la nota (`3: ` y el comienzo de la nota); **Show in the copy** abre la parte en la copia del agente. Una nota sobre una parte escrita por el agente necesita
  esa parte: al marcar la nota se marca también la parte.
- **Only annotations**, encima de la lista, marca solamente las notas. El pasaje de una nota que aceptas es el mismo cuando el texto de la parte es el mismo; cuando aceptas el
  texto nuevo de la parte escrito por el agente, o tu propio texto es distinto, la nota vuelve a buscar sus palabras en el texto de tu libro y, si no puede, se convierte en una nota sobre la parte entera.
- Una nota que escribiste mientras el agente estaba en pausa llega a su copia cuando se reanuda (y una nota que resolviste queda resuelta allí), de modo que la conoce; una nota que habéis cambiado
  tanto tú como el agente es un conflicto como cualquier otro.
