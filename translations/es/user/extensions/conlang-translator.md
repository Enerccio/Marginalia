---
label: Conlang Translator
order: 17
---

# Conlang Translator

Permite que los personajes de tu historia hablen una lengua construida. Tú describes la lengua (sus reglas y sus palabras) y el modelo
escribe en esa lengua el **discurso directo** de los personajes que la hablan, mientras la historia conserva el inglés que hay detrás.

!!!
El texto de la historia contiene la **conlang**. Todo lo que lee la historia para dársela a un modelo (la siguiente generación, los resúmenes,
el análisis del lorebook, las anotaciones, las demás extensiones) lee el **inglés** del que se tradujo el diálogo, así que el modelo nunca
tiene que entender tu lengua para continuar la historia. Al hacer clic en un diálogo traducido se muestra el inglés.
!!!

!!!warning Trabajo en curso
La extensión funciona para una persona que use las pantallas descritas aquí y, mediante [comandos](#commands), para un agente. El teléfono solo tiene una parte; consulta
[Limitaciones](#limits).
!!!

<a id="the-idea"></a>

## La idea

1. Una **lengua** son dos cosas: **reglas** (texto, escrito para el modelo como un libro de gramática) y un **léxico** (las palabras, escritas
   en su mayoría por el modelo y juzgadas por ti). Las lenguas se guardan una sola vez en tus ajustes, y las puede usar cualquier número de libros.
2. Un **libro** (o una carpeta de libros) elige su lengua. Una parte se traduce **a mano** desde su menú, **por sí sola** cuando
   es definitiva, o **un intervalo cada vez**.
3. Una petición al modelo por cada parte clasifica cada diálogo en discurso directo (¿se dice en la lengua, o en la lengua común de la
   historia, lo dice este personaje, lo entiende quien escucha?) y traduce el diálogo que corresponda. Una palabra que falte en la lengua se inventa
   siguiendo las reglas, se **comunica junto con el motivo** y se añade al léxico como **nueva**, para que la aceptes, la cambies, la bloquees o la descartes.
4. El inglés se conserva (en los datos del libro, como el *original* del diálogo) y es lo que lee cualquier modelo. La conlang es el original:
   lo que cambies en ella a mano se mantiene, y una parte que edites nunca se sobrescribe a tus espaldas.
<a id="languages"></a>

## Idiomas

Un idioma se edita en **Settings → Extension Settings → Conlang Translator**, el panel que muestra la lista de tus idiomas.

![Los idiomas en los ajustes](../../images/plugin-conlang-settings.png)

| Button | |
|---|---|
| **New language** | Un idioma vacío. |
| **Design a language** | Un [asistente](#the-designer) en el que el modelo propone cada parte de un idioma nuevo, y tú la editas y la aceptas. |
| **Edit** | El [editor](#the-editor) del idioma seleccionado. |
| **Duplicate** | Una copia independiente con un nombre nuevo, palabras incluidas. Úsala para probar un cambio (una copia es también la única forma de tener un idioma *para un solo libro*: un libro que elige un idioma lo comparte con todos los demás libros que lo eligen). |
| **Compare** | Incorpora los cambios de otro idioma al seleccionado, tras una [revisión](#comparing-and-merging). |
| **Export**, **Import** | Un idioma como documento (JSON): las reglas y el léxico, sin los vínculos con ningún libro. Si importas un idioma cuyo nombre ya tienes, se te ofrece revisar las diferencias o crear un idioma nuevo. |
| **Delete** | Tras una pregunta de confirmación. |

En la parte superior están el **modelo y el protocolo del diseñador**. Debajo de la lista están las opciones que los libros y las carpetas **heredan** de ti: el idioma, si una parte se traduce sola,
y el modelo y el protocolo de la traducción. Un libro o una carpeta puede definir los suyos; consulta [Elegir el idioma de un
libro](#choosing-the-language-of-a-book). Pulsa **Save** en la pantalla Settings para conservar tus cambios (las palabras que una traducción haya añadido mientras tanto
no se pierden: un idioma que no hayas tocado se vuelve a leer al guardar la pantalla).

<a id="the-editor"></a>

### El editor

El editor es una ventana con cinco pestañas; trabaja sobre una copia hasta que pulsas **Save**, y se puede redimensionar, arrastrar y maximizar.

| Tab | |
|---|---|
| **Overview** | El nombre, una descripción para ti, la opción **A hyphen is a part of a word** (desactivada: `thal-orun` y `thalorun` son la misma palabra; activada, el guion pertenece a la forma), y el **libro de ejemplo** y el **lorebook de ejemplo** que lee el diseñador. |
| **Rules** | Las reglas en **secciones** (sonidos y ortografía, gramática, formación de palabras...). Cada sección indica **quién la lee**: *the translator* (se envía en cada petición), *only the designer* (la historia del idioma, notas para crear palabras) o *nobody* (tus propias notas). El plugin no interpreta las reglas: son texto para el modelo. |
| **Categories** | Grupos de palabras (*Personas y sociedad*, *Naturaleza*, *Partículas*...). El léxico se muestra y se envía al modelo bajo estos encabezados. Una categoría que **se envía siempre** (partículas, pronombres, números) va en todas las peticiones, incluso cuando el léxico es demasiado grande para enviarlo entero. |
| **Registers** | Los estilos de habla (*formal*, *suave*, *vulgar*, *arcaico*...) con una nota. Un concepto puede tener una forma para cada registro; el modelo elige según quién habla y a quién. |
| **Lexicon** | Las palabras, ver más abajo. |

![Las reglas de un idioma](../../images/plugin-conlang-rules.png)

<a id="the-lexicon"></a>

### El léxico

![El léxico de un idioma](../../images/plugin-conlang-lexicon.png)

La cuadrícula tiene una **búsqueda** (por palabra o significado), filtros por **categoría** y **estado**, y las acciones **Add**, **Edit**, **Accept**,
**Lock**, **Retire**, **Delete** y **Accept all new**. Una palabra tiene:

- la **forma** (cómo la escribe la historia), opcionalmente la forma en una **escritura**, una **categoría** y un **tipo** (raíz, compuesto, partícula,
  nombre propio, número, frase);
- uno o varios **significados** (un homófono tiene varios, cada uno con su categoría gramatical y una nota) y las **otras formas del concepto**
  (la palabra formal, suave y vulgar para la misma cosa, que se muestran y se envían juntas);
- la **justificación**: por qué el modelo eligió la palabra (la regla o las raíces). La lees para juzgar la palabra, y vuelve a incluirse en peticiones posteriores
  para que la siguiente invención siga la misma lógica;
- un **origen**: tuyo, o del modelo (con la parte para la que se inventó, el modelo y la hora). Una palabra del modelo que edites pasa a ser tuya;
- un **estado**: **New** (la creó el modelo y todavía no la has mirado), **Accepted**, **Locked** (el modelo puede usarla, pero nunca redefinirla) o **Retired**
  (se conserva, pero no se ofrece al modelo: para una palabra que se ha sustituido).

Una palabra que el modelo necesita pero que falta en el léxico **nunca se descarta por ser nueva**: se añade de inmediato, para que la siguiente parte diga lo mismo de la misma
manera, y queda a la espera como *New* (una pestaña *Words* del libro que esté abierta la muestra al instante). Una traducción que usa palabras que no están en el léxico y de las que el modelo **no** ha informado se marca, porque
nadie puede saber si la palabra es un error.

<a id="names-for-the-name-generator"></a>

### Nombres para el Name generator

La pestaña **Names** del editor pone el idioma a disposición del [Name generator](name-generator.md): los nombres que genera suenan como el idioma. Añade una **categoría de nombres**
(por ejemplo, *Lugares* o *Personas*) y después marca las palabras del léxico que la forman. La **búsqueda** y el **filtro de categoría** acotan la lista, **Check all shown** y **Uncheck all shown**
actúan sobre las palabras que se muestran, y **Preview names** crea 20 nombres a partir de las palabras que están marcadas en ese momento, antes de que guardes nada. El Name generator entrena una cadena de Markov con las palabras
marcadas, así que una categoría necesita unas cuantas palabras (con una docena o más salen mejores nombres).

Solo se conserva tu selección, no las palabras: una palabra que cambies se lee tal como está en cada momento, y una que borres o retires se deja fuera al crear los nombres. Después de guardar los ajustes, la
categoría se ofrece en el Name generator (el diálogo **Tools** del generador de lore y del esquema de arco, el comando `generate-names`, la ejecución de un agente) como *Conlang - idioma - categoría*.
Es solo tuya: otro usuario de la instalación ve únicamente sus propias categorías.

![La pestaña Names: una categoría de nombres, las palabras que la forman y veinte nombres creados con ellas](../../images/plugin-conlang-names.png)

<a id="the-designer"></a>

### El diseñador

El menú **Design with AI** del editor pide ayuda al modelo, siempre con el idioma **tal como está** (sus reglas, registros, categorías, léxico y el lorebook de ejemplo), y
siempre en forma de **propuesta**: no se escribe nada antes de que lo revises.

![El menú del diseñador](../../images/plugin-conlang-designer-menu.png)

| Action | |
|---|---|
| **Generate words...** | Palabras para una categoría, en la cantidad que indiques, con una nota («la cocina de un campamento de asedio»). |
| **Add a section with AI...** | Una nueva sección de las reglas para lo que les falta (números, colores, cortesía) y las palabras que necesita. |
| **Rewrite a section...** | El modelo reescribe una sección según le pidas. El modelo devuelve la **sección entera**, así que una sección muy larga resulta lenta y costosa: mantén las secciones cortas, con un tema cada una. |
| **Review the language** | Una lista de contradicciones, lagunas y palabras que rompen el sistema de sonidos, cada una con una sección y una solución. No se cambia nada. |
| **Ask the designer...** | Una conversación; una respuesta con palabras o secciones se puede revisar como cambios. |

**Design a language**, en el panel, es un asistente de siete pasos (las indicaciones iniciales, los sonidos, la escritura, la gramática, la formación de palabras, las primeras palabras por categoría y una prueba con
frases). Cada paso es una sección que el modelo propone y que tú editas, afinas con una nota y aceptas; el idioma existe solo en la ventana hasta que pulsas **Finish**.

![El asistente que diseña un idioma](../../images/plugin-conlang-wizard.png)

<a id="comparing-and-merging"></a>

### Comparar y fusionar

**Compare** (y la importación de un idioma que ya tienes) abre una ventana con las diferencias entre dos idiomas, cada una en una línea con una casilla: lo que se ha añadido,
cambiado, borrado o movido entre los campos del idioma, las reglas, las categorías, los registros, las palabras y las categorías de nombres. Un cambio que ambas partes han hecho de forma distinta es un **conflicto**:
se conserva tu valor hasta que elijas el suyo o escribas uno propio. Lo que escojas se escribe en el idioma que está en pantalla, y se almacena cuando guardas la pantalla Settings. La
misma ventana muestra lo que propone el diseñador.

![La revisión de las diferencias entre dos idiomas](../../images/plugin-conlang-review.png)
<a id="choosing-the-language-of-a-book"></a>

## Elegir el idioma de un libro

La pestaña **Prompts** de la ventana del libro, en *Extension Settings*, tiene los campos de la extensión; la ventana de la carpeta tiene los mismos. Vacío significa *heredar*: de la carpeta
superior y, después, de los ajustes de tu usuario.

![Los campos de un libro](../../images/plugin-conlang-book.png)

| Campo | |
|---|---|
| **Language of the speech** | El idioma al que se traduce el libro. Vacío: el libro no se traduce. |
| **Translate a new part by itself** | Una parte se traduce cuando es definitiva: después de una generación, después de la anotación y la reescritura automáticas si el libro las tiene, como un paso de [lo que sigue a la parte](../books/story-editor.md#what-follows-a-generated-part) (el panel de las ejecuciones lo muestra y su botón **Stop** lo detiene). |
| **Model of the translation**, **Protocol of the translation** | Vacío: el modelo y el protocolo del libro; si no, tus valores predeterminados. |
| **Readers of the published book see** | Lo que muestra el [visor](#the-viewer). |

<a id="the-conlang-tab-of-the-book"></a>

## La pestaña Conlang del libro

La ventana de la historia tiene una pestaña **Conlang** (en el mismo panel acoplable que los capítulos y el lorebook; arrástrala donde quieras) para el idioma de *este* libro. Tiene cuatro pestañas
propias, y **Refresh** vuelve a leer el idioma después de que lo hayas cambiado en la ventana del libro. Un libro con [más de un idioma](#more-than-one-language-in-a-book) tiene un campo
junto a **Refresh** que elige a cuál de ellos se refieren las pestañas *Words*, *Speakers* y *Quick translate*.

### Words

El léxico del idioma del libro, con la búsqueda, los filtros y las acciones del [editor](#the-lexicon): consulta una palabra mientras escribes, edítala, acepta las palabras que el
modelo ha inventado, bloquea o retira alguna. El cambio se guarda en tu biblioteca al instante (las palabras que una traducción haya añadido mientras tanto no se pierden).

### Speakers

Quién habla el idioma **en este libro**. Los hablantes pertenecen al libro, no al idioma: el mismo idioma lo hablan otras personas en otra historia, así que un idioma
que dupliques, exportes o compares no lleva consigo ningún personaje.

De forma predeterminada, **todos hablan el idioma excepto los personajes de la lista** (o, al revés, solo los de la lista). Esto es únicamente el punto de partida: el
texto tiene prioridad («dijo ella en la lengua común», «el guardia no entendió ni una palabra») y el modelo decide en cada intervención. De cada personaje
puedes anotar el **género** (un idioma que marca el género se equivoca cuando la parte solo dice «ella») y la **voz** («formal, cortante, tosca»), que
el modelo hace corresponder con los registros del idioma. Los cambios se guardan en el libro al instante.

Cada personaje puede tener además un nivel de **comprensión**: *understands nothing*, *knows a few words*, *follows most of it* o *follows everything*. Si lo dejas vacío (o en *follows everything*), no se
les dice nada a los modelos. Úsalo para las personas que oyen el idioma sin hablarlo: *Tomáš: understands nothing*, *Other villagers: follows most of it* (el nombre es solo texto, así que también sirve para un grupo). Los niveles son
**fijos para todo el libro** y se entregan a los modelos como información; lo que un personaje haga con ella queda en manos del modelo, y siempre puedes precisar más en las instrucciones («Tomáš no entiende lo que dicen»).
Llegan a los modelos de dos maneras: el **modelo de la historia** recibe un mensaje breve con los niveles (insertado en el prompt como la Author's Note; la casilla que está encima de la lista lo desactiva y el número indica a cuántos
mensajes del final se coloca), y el modelo que **revisa una parte** (*Annotate with AI*) los recibe como una sección de los hechos, para que pueda señalar a un personaje que reacciona a palabras que no puede entender. Si prefieres
colocar el texto tú, desactiva la inserción y usa la [macro](../templates/macros.md#commands) {%{`{{command::conlang-understanding}}`}%} en una plantilla; admite una lista opcional de los personajes que se deben conservar.

![La pestaña Conlang: los hablantes y dos personajes que no entienden bien el idioma](../../images/plugin-conlang-tab.png)

### Languages

Los otros idiomas del libro, además del que indica su campo **Language of the speech**: consulta [Más de un idioma en un libro](#more-than-one-language-in-a-book).

### Quick translate

Escribe un texto en inglés (una frase, un nombre, una línea que aún no has escrito), si quieres con quién lo dice y a quién, y pulsa **Translate**: el modelo lo traduce al
idioma del libro con las reglas, los registros y el léxico, y las notas de los personajes que se nombran en el texto. No se escribe nada en la historia. El resultado es la
traducción, una nota sobre las decisiones tomadas y las **palabras que la traducción necesitaba** y que le faltaban al léxico, cada una con su significado y el motivo; selecciona las que quieras y pulsa **Import the selected words**:
entran en el léxico como *new*, igual que las palabras de una parte traducida. Las palabras de la traducción que no están en el léxico ni se han comunicado como nuevas aparecen en una advertencia.

<a id="more-than-one-language-in-a-book"></a>

## Más de un idioma en un libro

Una epopeya puede tener una lengua para los elfos, otra para los enanos y una tercera para los orcos. Un libro nombra **un idioma en primer lugar** (el campo de más arriba, que también puede venir de una carpeta o de tus ajustes)
y la pestaña **Languages** de la pestaña **Conlang** añade **otros idiomas** de tu biblioteca, uno a uno, y también los quita.

- **Cada idioma tiene sus propios hablantes.** La pestaña *Speakers* se refiere al idioma que elige el campo de la parte superior. El primer idioma lo hablan todos excepto los personajes que pongas en la lista, como antes;
  **un idioma que añades empieza como «solo lo hablan los personajes de la lista» sin nadie en la lista**, así que no se pide nada en ese idioma hasta que indiques quién lo habla. Pon a un personaje como excepción del primer
  idioma cuando el suyo sea otro; de lo contrario, sus intervenciones se pedirán también en el primer idioma (una intervención que reclaman dos idiomas se queda con el que se pide primero). Un personaje puede hablar más de un idioma
  (ponlo en las listas de ambos; el texto de la parte le dice al modelo en cuál está cada intervención).
- **Una petición por cada idioma.** Una petición contiene las reglas y el léxico de un solo idioma, y únicamente las intervenciones de sus hablantes; una parte con intervenciones en dos idiomas requiere dos peticiones, una después
  de la otra. La segunda lee la parte con el inglés de las intervenciones de la primera y deja esas intervenciones traducidas. Si el punto de vista y los personajes presentes de una parte quedan todos fuera de los hablantes de un
  idioma, esa parte no se pide en ese idioma (una parte que no nombra a ningún personaje se pide en todos los idiomas que tienen hablantes).
- **Cada pasaje sabe cuál es su idioma.** La ventana emergente, la exportación y el visor funcionan como antes; si vuelves a usar **Translate dialogs (constructed language)** para un idioma, las intervenciones de los demás no se tocan, y **Put the English back**
  puede aplicarse a un idioma o a todos.
- **Los menús preguntan qué idioma** cuando el libro tiene más de uno: el menú de una parte (*Translate dialogs (constructed language)*: uno de los idiomas o *All languages*) y el clic derecho sobre una oración seleccionada (un solo idioma).
  **Translate parts (constructed language)** tiene un campo *Language* (todos los idiomas de forma predeterminada); *the parts that are not translated* significa «no traducidas en ese idioma».
- **La ejecución automática** traduce una parte nueva a todos los idiomas cuyos hablantes puedan estar en ella.
<a id="translating"></a>

## Traducir

- **A mano:** el menú de una parte tiene el submenú **Translate** (el clic derecho sobre el texto también tiene uno), y en él **Translate dialogs (constructed language)** (estos elementos y **Translate parts** solo se muestran en un libro que tiene un idioma de este plugin). Una parte que ya está traducida se vuelve a traducir **desde su inglés**, así que también es la forma de retraducir una
  parte después de que hayan cambiado las reglas o el léxico. Un libro con más de un idioma pregunta primero [cuál](#more-than-one-language-in-a-book).
- **Sola:** con **Translate a new part by itself**, una parte generada se traduce en cuanto es definitiva. Un *regenerate* de una parte le da un inglés nuevo y elimina la traducción anterior.
- **Intervenciones que el modelo se saltó:** a veces una traducción deja una intervención en inglés. **Translate → Translate missing dialogs (constructed language)** en el menú de una parte traduce solo las intervenciones que siguen en inglés y deja las traducidas como están; con texto seleccionado, el clic derecho **Translate → Translate missing dialogs in selection (constructed language)** hace lo mismo con las intervenciones que toca la selección. Al modelo se le envía la parte tal como está, con las intervenciones traducidas incluidas, y se le piden solo las que siguen en inglés, así que la ejecución sale más barata que traducir la parte entera. No se escribe nada que no sea una intervención, así que no sirve para traducir una frase que el modelo no ve como diálogo: para eso usa *Translate selected text*.
- **Una frase que escribiste tú:** selecciónala en el texto de una parte, haz clic derecho y elige **Translate → Translate selected text (constructed language)**. El modelo traduce el texto seleccionado
  (se dejan fuera los espacios y un par de comillas que lo rodeen) con el idioma, las notas de los personajes y la historia de alrededor; el texto se sustituye por la traducción y
  el inglés se conserva como origen de la intervención, de modo que un clic sobre ella muestra el inglés como en cualquier intervención traducida. Las palabras que el modelo haya tenido que inventar se añaden al léxico como
  *new*, igual que al traducir una parte. Se rechaza una selección que contenga una intervención ya traducida (primero vuelve a poner el inglés), y también una hecha en una parte que haya cambiado entretanto.
- **Un intervalo:** **Translate parts (constructed language)** en el menú de herramientas de la historia abre una ventana que permanece abierta junto a la historia.

  ![Translate parts](../../images/plugin-conlang-range.png)

  Elige **From part** y **To part** (partes con texto, contadas desde 1 como en la exportación) y qué hacer: *Translate the parts that are not translated*, *Translate the translated
  parts again* (después de que hayan cambiado las reglas o el léxico) o *Put the English back*, previa confirmación. La ventana indica cuántas partes abarca el intervalo y sobre cuántas actúa la
  opción elegida, muestra *Part n of m* y un **Stop** que surte efecto después de la parte que se está procesando (una petición al modelo que ya ha empezado no se puede retirar). Una parte que falla se
  contabiliza y la ejecución continúa; la falta de un idioma o de un modelo la termina. La historia se vuelve a dibujar cuando acaba la ejecución. Si editas una parte mientras se ejecuta, falla esa parte, no la ejecución.

Una traducción se guarda como cualquier cambio del texto: el historial de la parte recibe una versión, la parte **no se marca como editada** y el inglés se conserva. **Una intervención que hayas cambiado a mano
se deja como está** cuando la parte se vuelve a traducir o se devuelve al inglés, porque contiene tus palabras.

!!!
Una traducción tarda lo que tarde el modelo con la parte: minutos en un modelo local que razona. La extensión pide al modelo que razone (así la traducción del género, el número y el
registro es mucho mejor), por lo que conviene dar al modelo un límite de salida generoso.
!!!

<a id="what-the-reader-sees"></a>

## Lo que ve el lector

<a id="in-the-story"></a>

### En la historia

Una intervención traducida tiene una **línea de puntos**. Un clic sobre ella muestra el inglés en una ventana emergente: quién la dijo, y *(not understood by the listener)* cuando quien escucha no entiende el
idioma; una nota roja indica que editaste el texto en el idioma construido después de la traducción, así que puede que el inglés ya no corresponda a lo que dice ahora.

**Edit the source** (un botón de la ventana emergente, solo en tus propias vistas; los lectores de un libro publicado no lo tienen) abre una pequeña ventana con la traducción tal como está en la historia y el inglés
que leen los modelos. Úsalo cuando un hablante nativo haya corregido a mano la traducción y el inglés diga ahora otra cosa, o cuando el modelo haya entendido mal el inglés. Al guardar, la intervención recibe su nuevo
inglés, la traducción tal como está ahora pasa a ser aquella a la que corresponde el inglés (la nota roja desaparece) y a partir de entonces los modelos leen el nuevo inglés en su lugar. El texto de la parte no se
cambia, y *Translate dialogs (constructed language)* de nuevo sustituye ambos. `conlang-edit-source` hace lo mismo desde la línea de comandos.

![La ventana que edita el origen de una intervención](../../images/plugin-conlang-source.png)

**Search and replace in the sources** (el botón con las flechas en la parte superior de la pestaña Conlang) abre la ventana de buscar y reemplazar de la aplicación sobre los orígenes en inglés de las intervenciones traducidas de la
rama activa (texto sin formato o una expresión regular, distinguiendo o no mayúsculas y minúsculas; la tabla enumera las intervenciones que tienen una coincidencia por número de parte y de intervención). Úsalo para un nombre que se escribió de dos maneras en el inglés.
Solo cambian los orígenes; para cambiar las palabras de la propia traducción usa el buscar y reemplazar del libro. Una intervención cuyo origen haya cambiado después de la búsqueda se deja como está y se contabiliza.

![Buscar y reemplazar en los orígenes en inglés de las intervenciones](../../images/plugin-conlang-search-replace.png)

![El inglés que hay detrás de una intervención traducida](../../images/plugin-conlang-story.png)

<a id="the-viewer"></a>

### El visor

El visor de un [libro publicado](../books/publishing.md) muestra la intervención traducida de la forma que pida el libro, con el campo **Readers of the published book see** (una opción del libro o de sus carpetas; tus propios valores predeterminados nunca
deciden lo que ve un lector):

| | |
|---|---|
| **The conlang, the English on a click** | La opción predeterminada. Un clic (un toque en el teléfono) abre la ventana emergente con el inglés. |
| **The conlang only** | El inglés nunca se envía al navegador del lector. |
| **The English only** | El libro como si nunca se hubiera traducido. |

En el modo de clic, la página solo contiene el idioma construido; el inglés de una intervención se pide al servidor cuando el lector hace clic en ella.

![El inglés que hay detrás de una intervención traducida, en el visor](../../images/plugin-conlang-viewer.png)

<a id="exporting"></a>

## Exportar

Cuando el libro tiene intervenciones traducidas, el cuadro de diálogo de [exportación](../books/export.md) tiene el campo **Translated speech**:

![El cuadro de diálogo de exportación](../../images/plugin-conlang-export.png)

| | |
|---|---|
| **The conlang, as it is** | La opción predeterminada: el texto tal como está guardado. |
| **The English only** | La intervención se sustituye por su inglés. |
| **The conlang, the English in footnotes** | Cada intervención traducida recibe una nota al pie con el inglés (y quién habla). |
| **The English, the conlang in footnotes** | Al revés. |

Las notas al pie son las [notas al pie de la exportación](../books/export.md#footnotes): notas enlazadas en HTML y EPUB, notas al final de cada parte en texto sin formato y verdaderas notas al pie de página en Word y PDF. Una intervención que editaste después de que
se tradujera se queda como está y no tiene nota al pie. Una exportación nunca cambia el texto guardado del libro.
<a id="commands"></a>

## Comandos

Todo lo que hacen las pantallas es también un comando, para la [línea de comandos](../commands/index.md) y para los [agentes](../agents.md): un agente puede crear un idioma, hacerlo crecer, traducir un libro y comprobar el resultado sin
que haya una persona ante los diálogos. A un idioma se le llama por su **nombre** (las mayúsculas y minúsculas no importan) o por su id; a una sección de reglas, por su título o por su número en `conlang-list-rules`; a una categoría, por su nombre o número; a una palabra, por su
forma (el id de `conlang-list-words` solo sirve para distinguir homófonos); a una parte, igual que en los demás comandos de la aplicación, por su identificador o por su posición en la rama activa (la primera parte es la 1). La línea de comandos exige todos
los argumentos de un comando; un agente puede omitir los opcionales.

| Comando | |
|---|---|
| `conlang-list`, `conlang-get`, `conlang-create`, `conlang-duplicate`, `conlang-update`, `conlang-delete`, `conlang-export`, `conlang-import`, `conlang-set-references` | La biblioteca. `conlang-delete` pide confirmación y no está disponible para un agente. |
| `conlang-list-name-categories`, `conlang-add-name-category`, `conlang-update-name-category`, `conlang-delete-name-category`, `conlang-preview-names` | Las categorías de nombres para el [Generador de nombres](name-generator.md) (la pestaña **Names**). Añadir y actualizar admiten las palabras del léxico (`;` entre ellas) o una categoría entera del léxico; eliminar se lo pregunta al usuario; la vista previa necesita el Generador de nombres. Los comandos `list-name-categories` y `generate-names` del propio generador listan y crean los nombres. |
| `conlang-set-book-language` | El idioma del libro abierto (el campo **Language of the speech** de su *Extension Settings*). |
| `conlang-add-book-language`, `conlang-remove-book-language` | Los demás idiomas del libro abierto. Quitar uno se lo pregunta al usuario y no está disponible para un agente. |
| `conlang-list-rules`, `conlang-get-rules`, `conlang-add-rules`, `conlang-update-rules`, `conlang-delete-rules`, `conlang-move-rules` | Las secciones de las reglas. |
| `conlang-list-categories`, `conlang-add-category`, `conlang-update-category`, `conlang-move-category`, `conlang-delete-category` | Las categorías de las palabras. |
| `conlang-list-registers`, `conlang-add-register`, `conlang-update-register`, `conlang-delete-register` | Los registros. |
| `conlang-list-words` | El léxico, por páginas, con filtros: categoría, estado (*new*, aceptada, bloqueada, retirada) y un texto. |
| `conlang-get-word`, `conlang-add-word`, `conlang-update-word`, `conlang-delete-word` | Una palabra. Una palabra que un agente añade o cambia cuenta como del modelo y queda como **new**; una palabra bloqueada no se puede cambiar ni eliminar. |
| `conlang-lock-word`, `conlang-unlock-word`, `conlang-retire-word`, `conlang-restore-word`, `conlang-accept-words` | El estado de las palabras. |
| `conlang-check-lexicon` | Significados repetidos, palabras sin categoría, compuestos con partes que no están en el léxico y los homófonos (a título informativo). Sin modelo. |
| `conlang-status` | El idioma del libro y qué partes están traducidas. |
| `conlang-translate-part`, `conlang-translate-range`, `conlang-translate-sentence`, `conlang-translate-text`, `conlang-revert-to-source` | Traducción: una parte (`missingOnly` traduce solo los parlamentos que siguen en inglés, `within` cita un pasaje para limitarlo a él), un intervalo (`mode` *new* o *again*), una frase de una parte, un texto que solo se devuelve y la vuelta al inglés. Un intervalo consulta al usuario en el caso de *again*; la vuelta al inglés también. Con el argumento opcional `language` se refieren a un solo idioma del libro (por omisión, a todos; al primero en el caso de una frase o un texto). |
| `conlang-edit-source` | Establece el original en inglés de un parlamento traducido (`part`, `speech` según la numeración de `conlang-list-passages`, `source`); la traducción tal como está ahora pasa a considerarse la que le corresponde. Sustituye al original anterior. |
| `conlang-check-translation`, `conlang-get-source`, `conlang-list-passages` | Lectura: las palabras de un parlamento traducido que no están en el léxico, el texto de una parte tal como lo leen los modelos (en inglés) y los parlamentos traducidos de una parte con su inglés. |
| `conlang-speakers`, `conlang-set-speakers-mode`, `conlang-set-speaker`, `conlang-remove-speaker` | Quién habla el idioma en el libro abierto (`language` nombra uno de los idiomas del libro; por omisión, el primero); `conlang-set-speaker` también establece el nivel de `understands`. |
| `conlang-set-understanding-prompt` | Si los niveles de comprensión se insertan solos en el prompt de la historia, y a cuántos mensajes del final. |
| `conlang-design-words`, `conlang-design-rules`, `conlang-rewrite-rules`, `conlang-design-stage`, `conlang-ask-designer`, `conlang-try-sentences` | El diseñador. Con `ask true`, un comando devuelve la propuesta como una lista numerada de cambios y la retiene; no se cambia nada. |
| `conlang-review` | La revisión del idioma por el diseñador: solo observaciones. |
| `conlang-apply-changes` | Aplica los cambios retenidos, todos o los de los números indicados (igual que **Apply** en la revisión). |
| `conlang-pending-changes`, `conlang-take-pending-changes`, `conlang-discard-pending-changes` | Lo que una ejecución de un agente dejó en el libro; véase [más abajo](#agent-runs). |
| `conlang-understanding` | Quién no entiende qué idioma, como texto, para la macro {%{`{{command::conlang-understanding::<characters>}}`}%} (los personajes son opcionales). |
| `conlang-lexicon`, `conlang-rules` | El léxico y las reglas que envía una petición de traducción, como texto, para las [macros](../templates/macros.md#commands) {%{`{{command::conlang-lexicon::<language>}}`}%} y {%{`{{command::conlang-rules::<language>}}`}%}. |

<a id="agent-runs"></a>

### Ejecuciones de agentes

Un agente trabaja sobre una **copia del libro**, y los idiomas no forman parte del libro, así que un agente no puede cambiar tu biblioteca a tus espaldas. La primera vez que una ejecución **cambia** un idioma (una palabra, una regla o las palabras
que una traducción inventa), ese idioma se copia en la copia del libro, junto con la versión de la que se copió; a partir de entonces, la ejecución lee y escribe en su propia copia. Una ejecución que solo lee, o que solo traduce con las
palabras que ya tiene, nunca copia nada. La copia va allá donde vaya la copia del libro: los puntos de control y su restauración, la revisión de la ejecución y su eliminación.

Cuando **aplicas** el resultado de la ejecución, el idioma llega al libro, **no a tu biblioteca**. La pestaña **Conlang** del libro muestra entonces *An agent run changed the language ...* con **Review** y **Drop**.
Review compara tres versiones: el idioma en el momento en que la ejecución lo copió, la versión de la ejecución y tu biblioteca tal como está ahora; así se conserva lo que hayas cambiado en la biblioteca entretanto, y lo que hayáis cambiado ambos es un conflicto que
te toca decidir. Lo mismo mediante comandos: `conlang-pending-changes` lista los cambios numerados y `conlang-take-pending-changes` los incorpora (te pide confirmación). Un idioma creado por la ejecución se añade entero cuando lo confirmas.

La ejecución lee la biblioteca hasta que cambia un idioma por primera vez, y a partir de ahí su propia copia: lo que cambies en un idioma mientras la ejecución trabaja no lo ve la ejecución, pero tampoco se pierde.

<a id="limits"></a>

## Límites

- **La calidad es la del modelo.** La extensión comprueba lo que puede sin coste (que el parlamento citado esté en la parte, el idioma, las palabras frente al léxico y sus reglas para
  compuestos y afijos) e informa del resto; no revisa tu gramática. Prueba un idioma en unas pocas partes antes de una ejecución larga, y usa **Review the language** del diseñador cuando un error se repita.
- **Un idioma lo comparten los libros que lo usan.** Una palabra que cambies, o una palabra que añada una traducción, lo cambia para todos los libros de la serie. Es algo intencionado (un solo mundo), y
  **Duplicate** es la forma de mantener un idioma aparte.
- **Los cambios de idioma de un agente esperan en el libro.** Eres tú quien los incorpora a la biblioteca, después de aplicar la ejecución; un idioma no se bloquea mientras una ejecución trabaja.
- **Los comandos no sustituyen una palabra en la historia**, y una retraducción no puede conservar las traducciones cuyo inglés no ha cambiado (se vuelve a pedir cada parte del intervalo).
- **Un teléfono** tiene el panel, el editor, la revisión y el asistente, pero la cuadrícula del léxico se desplaza lateralmente; tocar un parlamento en el visor funciona; la parte relativa a la historia (el menú de una parte, la ventana de intervalo, el clic en la historia) no se ha probado en él.
