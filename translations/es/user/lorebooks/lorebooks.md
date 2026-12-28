---
label: Crear lorebooks
order: 100
---

# Crear lorebooks

<a id="the-lorebook-editor"></a>

## El editor de lorebooks

Abre la pestaña **Lorebooks**. El editor muestra un lorebook a la vez; elígelo en el campo **Lorebook** de la parte superior.
Los lorebooks pertenecen a tu cuenta: otros usuarios no los ven, a menos que [compartas](#sharing-a-lorebook) alguno.

La barra de herramientas tiene dos filas, que se reparten en más líneas en una ventana estrecha: la primera para los lorebooks (de **Lorebook** a **Tag lorebooks**), la segunda para las entradas del lorebook seleccionado (de **Add Entry** a **Refresh**).

| Botón | |
|---|---|
| **Lorebook** | Selecciona el lorebook que quieres editar. |
| **Solo lorebooks raíz** | Muestra solo los lorebooks que no son sublorebook de otro (el lorebook seleccionado se mantiene en la lista). |
| **Añadir lorebook** | Crea un lorebook nuevo llamado *Nuevo lorebook* y lo selecciona. |
| Clonar (icono de dos hojas) | Hace una copia del lorebook seleccionado: pide el nombre (el del original con *(Copy)*) y selecciona la copia. La copia tiene las mismas entradas (con sus ajustes, etiquetas y etiquetas negativas), etiquetas, descripción y datos de extensiones. Sus sublorebooks no se copian: la copia usa los mismos. El original no cambia. |
| **Eliminar lorebook** | Elimina el lorebook seleccionado (tras confirmar). |
| Importar (icono de archivo) | **Importar lorebook de Marginalia**, **Importar desde SillyTavern**, **Importar desde un archivo comprimido** (un zip de archivos `.md`) o **Importar de otro usuario** (un lorebook que otro usuario [comparte](#sharing-a-lorebook)); consulta [Importar y exportar](import-export.md). |
| Exportar (icono de archivo) | Descarga el lorebook con sus sublorebooks; consulta [Importar y exportar](import-export.md#exporting). |
| Etiquetas (icono de etiquetas) | **Etiquetar lorebooks**: pone una etiqueta a muchos lorebooks a la vez; consulta [más abajo](#tagging-many-at-once). No se muestra en un lorebook que está abierto en un libro. |
| Descripción (icono de líneas, el último de la primera fila) | **Editar la descripción**: abre una ventana para escribir de qué trata el lorebook; consulta [más abajo](#description). |
| **Añadir entrada** | Añade una entrada al lorebook; consulta [Entradas y activación](entries.md). |
| **Editor a pantalla completa** | Abre las entradas del lorebook en una ventana a pantalla completa con pestañas; consulta [Edición a pantalla completa](#editing-in-full-screen). Solo en escritorio. |
| **Buscar y reemplazar** | Cambia un texto en el nombre, el texto y el comentario de las entradas del lorebook; consulta [Buscar y reemplazar](entries.md#search-and-replace). |
| **Edición masiva** | Abre en una sola tabla todas las entradas del lorebook y de sus sublorebooks; consulta [Edición masiva](#mass-edit). |
| Etiquetas (icono de etiquetas, a la derecha de **Buscar y reemplazar**, segunda fila) | **Etiquetar entradas**: pone una etiqueta a muchas entradas del lorebook seleccionado a la vez; consulta [más abajo](#tagging-many-at-once). |
| **Vista previa de la activación** | Muestra qué entradas usaría un turno con un texto que escribas y por qué; consulta [Vista previa de la activación](entries.md#preview-activation). |
| **Actualizar** | Vuelve a cargar las entradas. |
| Cuadro de búsqueda | Muestra solo las entradas que contienen el texto; consulta [Buscar y eliminar muchas entradas](entries.md#searching-and-deleting-many-entries). |
| **Eliminar la selección** | Aparece cuando hay entradas seleccionadas en la lista; las elimina tras confirmar. |

Debajo de la barra de herramientas están los ajustes del lorebook seleccionado:

| Campo | |
|---|---|
| **Nombre** | El nombre del lorebook, que se muestra cuando lo eliges para un libro o como sublorebook. |
| **Sublorebooks** | Otros lorebooks cuyas entradas se incluyen junto con las de este; consulta [más abajo](#sub-lorebooks). Haz clic en el nombre de un sublorebook seleccionado para abrirlo. |
| **Etiquetas** | Etiquetas de todo el lorebook; cuentan como etiquetas de cada una de sus entradas. Consulta [Etiquetas](entries.md#tags). |
| **Profundidad de análisis** | De `0` a `5`: cuántas veces se examina el contenido de las entradas que se usaron para buscar los filtros de las demás entradas; consulta [Entradas que traen otras entradas](entries.md#entries-brought-in-by-other-entries). Vale para las entradas del lorebook que usa un libro y para las de sus sublorebooks, salvo que un sublorebook tenga su propia profundidad (fila siguiente). |
| **Profundidad de análisis como sublorebook** | Vacío, o de `0` a `5`: la profundidad de análisis de las entradas de este lorebook mientras es sublorebook del que usa un libro. Vacío significa la profundidad de análisis de ese lorebook; `0` significa que el contenido de otras entradas nunca encuentra las entradas de este lorebook. |
| **Clasificación del contenido** | **General**, **Para adultos** o **Explícito**: lo explícito que es el lorebook. Un modelo cuyo límite de clasificación del contenido sea inferior nunca recibe este lorebook ni sus sublorebooks; consulta [Clasificaciones del contenido](#content-ratings). |
| **Activado** | Si no está marcado, el lorebook no aporta nada: ni sus entradas ni las de sus sublorebooks. |
| **Compartir con otros usuarios** | Si está marcado, otros usuarios pueden ver el lorebook e importar una copia; consulta [más abajo](#sharing-a-lorebook). Desactivado en un lorebook nuevo. |

Debajo de los ajustes está la [descripción](#description) del lorebook, si la tiene.

El resto del editor es la lista de [entradas](entries.md). Todos los cambios se guardan a medida que los haces.

<a id="description"></a>

### Descripción

La descripción son unas pocas palabras (o líneas) sobre el lorebook: qué mundo es, para qué sirve, qué libro lo usa. Haz clic en el icono de líneas de la primera fila de la barra de herramientas, escríbela en la ventana y confirma; un texto vacío la elimina. Un lorebook que tiene descripción la muestra en una línea bajo sus ajustes, cortada con puntos suspensivos donde no cabe; pasa el puntero del ratón sobre la línea para leerla completa. La descripción se copia con el lorebook (clonación, exportación, importación, copias de seguridad) y es el texto que otros usuarios ven junto a su nombre cuando lo compartes.

![La ventana de la descripción de un lorebook](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Compartir un lorebook

Marca **Compartir con otros usuarios** y todos los demás usuarios de esta instalación verán el lorebook en **Importar de otro usuario** (el botón de importación de la primera fila de la barra de herramientas), con su nombre, su autor (tu nombre completo, o tu nombre de usuario si no tienes) y su descripción. Pueden abrir una fila para leer las entradas (y las entradas de los sublorebooks) e importar una copia. Si lo desmarcas, el lorebook desaparece de su lista; las copias que ya hicieron siguen siendo suyas.

* Compartir es solo lectura. Nadie más puede modificar, eliminar ni usar tu lorebook en un libro; tu lorebook sigue siendo tuyo y lo ves como antes.
* Una importación crea **lorebooks nuevos del otro usuario**: el lorebook y sus sublorebooks **compartidos**, a cualquier profundidad, con sus entradas, etiquetas y descripción, enlazados como los tuyos. Las copias son privadas (no compartidas), lo que hagas después con tu lorebook no las afecta, y lo que ellos cambien no afecta al tuyo.
* **Solo se muestran y se copian los sublorebooks que están compartidos.** Un sublorebook que no está compartido se deja fuera junto con todo lo que hay debajo de él, también un lorebook compartido que esté por debajo. Cuando marcas **Compartir con otros usuarios** en un lorebook que tiene sublorebooks sin compartir, una pregunta te pide si quieres compartirlos también: **Sí** comparte el lorebook y todos ellos (a cualquier profundidad), **No** comparte solo el lorebook, **Cancelar** no comparte nada y deja la casilla sin marcar. Un sublorebook que añadas más tarde no se comparte hasta que lo compartas.
* Al desmarcar la casilla se deja de compartir solo ese lorebook; sus sublorebooks siguen compartidos (y aparecen por sí solos en la lista de los demás) hasta que los desmarques también.
* Los lorebooks eliminados, las copias de trabajo de los agentes y tus propios lorebooks no aparecen en la lista, y no se muestra nada de un usuario que ha sido eliminado.

Bajo los ajustes se muestra la estimación de los tokens de las entradas activadas del lorebook. El enlace **Contar con los sublibros** que hay junto a ella suma
los tokens de las entradas activadas del lorebook y de todos sus sublorebooks, a cualquier profundidad, y muestra el total a su lado. Igual que cuando se
escribe una historia, un sublorebook desactivado se deja fuera junto con los lorebooks que hay debajo de él, y un lorebook que es sublorebook en más de un lugar cuenta una sola vez.
El total es un recuento del momento en que haces clic: si cambias una entrada, desaparece; haz clic de nuevo para volver a contar.

Un lorebook de un libro en el que trabaja un agente se muestra en solo lectura (consulta [Agentes](../agents.md)), sin **Añadir entrada**, **Buscar y reemplazar**, **Edición masiva**, **Eliminar lorebook** ni los ajustes; **Añadir lorebook**, la importación, la exportación y **Actualizar** se mantienen, de modo que siempre puedes empezar otro lorebook.
<a id="mass-edit"></a>

## Edición masiva

**Edición masiva** abre una ventana con todas las entradas del lorebook seleccionado **y de sus sublorebooks** (a cualquier profundidad) en una sola tabla,
ordenadas por el **Orden** de las entradas (las entradas con el mismo orden, por lorebook y después por nombre). Sirve para poner en orden un lorebook grande:

- Cambie en el mismo lugar, como en el editor, la casilla de *activada*, el **Nombre de la entrada**, el **Orden**, las **Etiquetas**, el **Modo de filtrado**, el **Filtering**, el **Modo de inserción**, las
  **Negative Tags**, el **Activation Context** con sus **Partes**, el rango de partes (**Desde el mensaje** y **Hasta el mensaje**, vacío: sin límite) y
  la **Nota** de una entrada. Cada entrada ocupa una línea; la tabla se desplaza hacia abajo (y hacia los lados cuando la
  ventana es estrecha). La fila pasa a su nuevo lugar cuando cambia el orden. El texto de una entrada aparece abreviado en la tabla; abra la entrada en
  el lorebook para leerla o editarla por completo.
- La casilla **Lorebook** de una fila indica en qué lorebook está la entrada. Elija otro (el propio lorebook o cualquiera de sus sublorebooks) para mover la entrada allí.
- Para mover muchas entradas, márquelas (la casilla del encabezado las marca todas), elija **Mover al lorebook** en la parte inferior y pulse **Mover los marcados**.
- Para eliminar muchas entradas, márquelas y pulse **Eliminar los marcados**; se pide confirmación una sola vez y las entradas pasan a la [papelera](../trash.md).
- Un lorebook en el que trabaja un agente está bloqueado: sus entradas aparecen atenuadas y no se pueden cambiar ni mover, y no se puede mover nada
  a él. Esto se comprueba en cada lorebook, de modo que un lorebook puede estar libre mientras uno de sus sublorebooks está bloqueado (lo usa otro libro).
  **Actualizar** vuelve a leer la ventana para ver si un bloqueo ya ha desaparecido.

El lorebook del editor se actualiza al cerrar la ventana después de un cambio.

![Edición masiva de un lorebook y sus sublorebooks](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Edición a pantalla completa

**Editor a pantalla completa** (segunda fila de la barra de herramientas) abre el lorebook seleccionado en una ventana que ocupa toda la pantalla, pensada para trabajar
con entradas largas (el botón de expandir de la fila de una entrada abre la ventana en esa entrada); la pestaña *Lorebook* de la ventana de un libro tiene el mismo botón, para el lorebook que se muestra allí. La ventana lleva como título el nombre del lorebook. Es un conjunto de pestañas como el del [editor de la historia](../books/story-editor.md): arrastra una pestaña para colocarla junto a otra o debajo de ella, y arrastra los divisores que hay entre ellas.

![El editor de lorebooks a pantalla completa: la lista de entradas y dos entradas abiertas en pestañas](../../images/lorebook-fullscreen.png)

- La pestaña **Entradas** muestra la lista de entradas, con el cuadro de búsqueda y los filtros de etiquetas y de estado de la página del lorebook, y los botones **Añadir entrada**, **Edición masiva**, **Etiquetar entradas**, **Vista previa de la activación** y **Actualizar** (la edición masiva y las etiquetas muestran sus cambios también en las pestañas abiertas). Con **Incluir sublorebooks** muestra también las entradas de los [sublorebooks](#sub-lorebooks), cada una con el nombre de su lorebook; entonces **Añadir entrada** añade la entrada al lorebook elegido junto a ese botón, y la pestaña de una entrada así indica el nombre de su lorebook. Esta pestaña no se puede cerrar. Cada fila tiene tres botones:
  - **Abrir** (icono de lápiz, también con doble clic en la fila) muestra la entrada en la pestaña de entrada que usaste por última vez o, si no hay ninguna, abre una en una columna a la derecha de la lista;
  - **Abrir en una pestaña nueva** (icono de flecha) añade una pestaña para la entrada, junto a la última pestaña de entrada que usaste;
  - **Eliminar** (icono de papelera) elimina la entrada tras pedir confirmación y cierra su pestaña.

  Una entrada está abierta como máximo en una pestaña: si la abres de nuevo, se muestra la pestaña que ya tiene.
- Una **pestaña de entrada** tiene, de arriba abajo: el **Nombre**, el **Orden**, la **Clasificación del contenido** y **Activado**; **Ajustes**, un panel plegable, con el resto de los ajustes de la entrada (modo de filtrado y filtro, modo de inserción, contexto de activación y partes, etiquetas y etiquetas negativas, el rango de partes, las casillas de recursión y la condición; consulta [Entradas y activación](entries.md)); después las [secciones](entries.md#sections) del contenido (las pestañas y **Añadir sección**) y el **contenido** de la sección abierta en un editor de Markdown (cada pestaña recuerda si muestra el texto, el texto y la vista previa, o la vista previa, también cuando la ventana se vuelve a abrir), y la **nota** a su lado cuando **Mostrar la nota** está marcado. El ojo abre la [vista previa de la activación](entries.md#preview-activation) de esta entrada. La línea inferior muestra los tokens estimados del contenido y, en rojo, lo que falla en su plantilla (se guarda de todos modos). Cierra una pestaña con su **×**.

  ![Una pestaña de entrada con dos secciones: la segunda, Diary, clasificada como Mature, está abierta](../../images/lorebook-fullscreen-sections.png)

- **Imágenes en las entradas.** Pega una imagen en el contenido, suelta una sobre él o elige una con el botón de imagen de la barra de herramientas (PNG, JPEG, GIF o WebP, hasta 10 MB). Se guarda con tus archivos (la pestaña *Recursos*) y el contenido recibe una línea como `![Map](resource:…)` donde estaba el cursor; la vista previa muestra la imagen, y el texto entre corchetes es su leyenda. Borra la línea para quitar la imagen de la entrada. El modelo lee la entrada sin estas líneas. Las imágenes en sí solo se envían cuando los ajustes del modelo dicen *Multimodal (acepta imágenes)* (consulta [Proveedores de inferencia](../inference-providers.md)). Las imágenes viajan con el lorebook: una clonación, una copia de un lorebook compartido, un archivo de lorebook exportado y una copia de seguridad de un libro con sus archivos las incluyen, y la copia recibe imágenes propias. La exportación a SillyTavern y las exportaciones del libro las omiten. La pestaña *Lorebook* de la historia las muestra bajo el texto de la entrada. Cuando se envían las imágenes, una generación las cuenta en el espacio del prompt (la historia hasta el momento recibe menos espacio), en el *Uso de tokens* de la parte y en los tokens de la entrada en *Uso del lore*: Anthropic y Google las cuentan con exactitud; para los demás modelos, Marginalia estima aproximadamente un token por cada 750 píxeles de la imagen tal como se envía (una imagen grande se reduce antes a 1568 píxeles en su lado más largo). Las estimaciones del editor de lorebooks, de la vista del lorebook y de la vista previa de la activación cuentan las imágenes de la misma manera (como si el modelo las aceptara) y el texto sin las líneas de imagen.
- **Saltar entre entradas.** Ctrl+clic (Cmd+clic en un Mac) en el nombre o en una palabra clave de otra entrada dentro del contenido, en el texto o en la vista previa, para abrir esa entrada en la pestaña que usaste por última vez; con Shift también, se abre en una pestaña nueva. La línea inferior también enumera, después de **Mencionado en:**, las entradas cuyo contenido nombra a esta; haz clic en una para abrirla, o Shift+clic para abrirla en una pestaña nueva. Una entrada se nombra por su nombre y por las palabras de su filtro (cada palabra clave, el texto completo de un filtro de *Texto*, lo que coincide con una expresión regular), como palabras completas, sin distinguir mayúsculas de minúsculas. Esto se parece a lo que sigue la [recursión](entries.md), pero no es lo mismo: la recursión también encuentra una palabra clave dentro de una palabra más larga, necesita todas las palabras clave de un filtro *AND* y comprueba las etiquetas y la condición.
- La vista previa muestra cada línea del texto en su propia línea; los dos espacios al final de una línea que pide Markdown no son necesarios.
- El editor de Markdown tiene una barra de herramientas (negrita, cursiva, tachado, una línea, encabezados, cita, código, bloque de código, tabla y los tres tipos de listas) y, a la derecha, las vistas *edit*, *edit with preview* (la predeterminada) y *preview*. Funcionan los atajos habituales (Ctrl+B, Ctrl+I...); Tab pasa al campo siguiente en lugar de sangrar. Lo que escribes se guarda cuando dejas de escribir un momento y cuando sales del editor.
- La cabecera muestra los tokens estimados de las entradas activadas, **Contar con los sublibros** y **Search and replace**, que muestra el texto reemplazado también en las pestañas abiertas.

Todos los cambios se guardan a medida que los haces, así que **Cerrar** no pierde nada. La ventana recuerda cómo la dejaste, para cada lorebook: la próxima vez se abre con las mismas entradas en las mismas pestañas, dispuestas de la misma manera (las entradas eliminadas entretanto se omiten). La página del lorebook vuelve a mostrar las entradas cuando se cierra la ventana.

**Cambios hechos en otro sitio.** Un cambio en una pestaña se guarda en la entrada tal como está almacenada en ese momento, de modo que lo que se haya cambiado en otro sitio (la página del lorebook, la edición masiva, otra ventana) en los *demás* campos de la entrada se conserva, y la pestaña lo muestra. Si el **contenido** o la **nota** se cambió en otro sitio desde que la pestaña lo mostró, tu texto no se guarda encima: la línea inferior lo indica, con **Conservar mi texto** (guardar el tuyo de todos modos) y **Cargar el texto guardado** (descartar el tuyo). Una entrada eliminada en otro sitio cierra su pestaña.
La ventana también sigue lo que se guarda mientras está abierta: cuando un agente u otra ventana (otra pestaña del navegador, la pestaña de lorebook de la historia) guarda o elimina una entrada, la lista se carga de nuevo y la pestaña de esa entrada la muestra como está ahora (la pestaña de una entrada eliminada se cierra). Una pestaña cuyo texto espera a **Conservar mi texto** o **Cargar el texto guardado** se deja como está hasta que respondas. Un cambio guardado en el mismo segundo en que escribes todavía puede cruzarse: la línea inferior pregunta entonces como se ha descrito.

**Agentes.** La ventana no se ofrece mientras un agente trabaja en un libro que usa el lorebook. Si una ejecución empieza con la ventana abierta, la ventana pasa a ser de solo lectura en tu siguiente cambio o cuando cambies de pestaña: una barra indica el nombre del agente (y avisa cuando tu último cambio no pudo guardarse). Pausa o detén la ejecución y haz clic en **Comprobar de nuevo**: las entradas se cargan como las dejó la ejecución y puedes volver a editar.

Las extensiones [Lore Generator](../extensions/lore-generator.md) y [Lorebook VCS](../extensions/lorebook-vcs.md) también funcionan aquí: la varita está en las filas de la lista y en la fila del nombre de una pestaña de entrada, el panel de revisiones está encima de la lista y la barra de revisiones de una entrada está en su pestaña.
<a id="tagging-many-at-once"></a>

## Etiquetar muchos a la vez

Los dos botones de etiquetas de la barra de herramientas abren una misma ventana que pone una etiqueta a muchos elementos, o se la quita: **Tag lorebooks** muestra la lista de tus lorebooks y **Tag entries**, las entradas del lorebook seleccionado. Elige la **Tag** (o escribe una nueva y pulsa Enter); la lista muestra cada elemento con sus etiquetas, y los elementos que tienen la etiqueta elegida aparecen primero, con la etiqueta resaltada. Los botones **+** y **-** de cada fila aplican o quitan la etiqueta de ese elemento; marca varios elementos (la casilla de la cabecera los marca todos) y usa **Apply the tag to the checked** o **Remove the tag from the checked**, al pie de la ventana, para hacerlo con todos ellos. Un elemento en el que trabaja un agente (un lorebook de un libro con un agente en ejecución y, por tanto, todas sus entradas) aparece atenuado y no se puede modificar hasta que la ejecución se pause o se detenga. La ventana también etiqueta [libros](../books/managing-books.md#tagging-many-books-at-once).
Las etiquetas que pone en las entradas son las normales, consulta [Etiquetas](entries.md#tags); las etiquetas negativas se definen en la propia entrada.

![Etiquetado de las entradas de un lorebook](../../images/multi-tag-entries.png)

<a id="using-a-lorebook-in-a-book"></a>

## Usar un lorebook en un libro

Abre el libro y su pestaña **Lorebook**, y elige el lorebook en el campo **Lorebook**. El editor de debajo muestra el lorebook, así que puedes añadir y modificar entradas mientras escribes. Vacía el campo para escribir sin lorebook.

Un libro usa un único lorebook. Para usar varios, crea un lorebook que los incluya como sublorebooks y usa ese.

Un mismo lorebook puede ser usado por cualquier número de libros. Los cambios que le hagas afectan a todos ellos a partir de la siguiente parte generada; las partes que ya estaban escritas conservan el lore con el que se escribieron.

<a id="sub-lorebooks"></a>

## Sublorebooks

**Sublorebooks** incluye en este lorebook las entradas de otros lorebooks. Una configuración típica:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- Los sublorebooks pueden tener a su vez sublorebooks propios; se incluyen todos los niveles.
- Un lorebook puede ser sublorebook de varios lorebooks. Cuando se llega a él más de una vez, sus entradas se usan igualmente una sola vez.
- Un lorebook no puede incluirse a sí mismo, ni directamente ni a través de otros lorebooks: esa elección se rechaza con *No se puede seleccionar el sublorebook: se ha detectado un ciclo.*
- Un sublorebook desactivado se deja fuera junto con todo lo que incluye.

![Un lorebook con dos sublorebooks: los tokens con ellos y sin ellos](../../images/lorebook-sub-lorebooks.png)

Las entradas de todos los lorebooks incluidos se juntan y se ordenan según su [orden](entries.md#order-and-insertion), sin importar de qué lorebook procedan.

<a id="content-ratings"></a>

## Clasificación del contenido

Algunos proveedores rechazan el contenido explícito, o puede que no quieras enviárselo, mientras que un modelo en tu propio servidor puede recibirlo todo. La clasificación del contenido permite que un mismo lorebook sirva para ambos casos: guarda las partes explícitas en sus propios sublorebooks, clasifícalas y ponles un límite a los modelos.

- Cada lorebook tiene una **Clasificación del contenido** en el [editor](#the-lorebook-editor): **General** (la predeterminada), **Para adultos** o **Explícito**.
- Cada modelo tiene un **Límite de clasificación del contenido** en su [configuración](../inference-providers.md#adding-a-provider); vacío significa sin límite.
- Un modelo nunca recibe un lorebook con una clasificación superior a su límite, ni nada que cuelgue de él. Esto vale para todos los sublorebooks que haya por debajo, por profundos que sean, también para uno que sea sublorebook de un lorebook que el modelo sí ve.

Una configuración típica:

```
"Saga"                     General
 ├─ "Characters"           General    what everyone may read
 │   └─ "Characters (18+)" Explicit   the explicit side of the same people
 └─ "Places"               General
```

Un modelo en la nube con el límite **General** escribe con *Saga*, *Personajes* y *Lugares*; un modelo local sin límite recibe además *Personajes (18+)*.

El límite se aplica allí donde el lore se envía a un modelo: la [generación](../books/story-editor.md), los resúmenes, las anotaciones y las reescrituras, las plantillas que ejecutan un comando, los [agentes](../agents.md#content-ratings) y las extensiones que envían lore (el esquema de arcos, los generadores de imágenes y de manga, los rastreadores, el generador de lore, las consultas paralelas, el revisor, el conversor de SillyTavern, el diseñador de lenguas construidas). Una extensión que enviaría únicamente lore que el modelo no puede recibir lo indica en lugar de enviarlo. Un agente solo ve lo que pueden recibir todos sus modelos: los lorebooks de arriba que no estén en sus listas, sus búsquedas o sus sustituciones, y no puede abrirlos mediante su identificador. Tampoco puede eliminar ni fusionar un lorebook que tenga sublorebooks de ese tipo.

El lore nunca pasa a un lorebook con una clasificación inferior a la del lorebook de origen: mover, copiar o fusionar una entrada o un lorebook en uno de clasificación inferior se rechaza, así que cambia primero la clasificación si es lo que quieres. Un lorebook copiado por un agente recibe la clasificación que tenía el original en el lugar donde estaba (también cuando procedía de un lorebook superior). La clasificación acompaña a los clones, las exportaciones, las importaciones, las copias de seguridad y las copias de trabajo de los agentes.

<a id="ratings-of-entries-and-sections"></a>

### Clasificación de entradas y secciones

Una entrada puede tener una clasificación del contenido propia (la **Clasificación del contenido** de la entrada), y su contenido puede dividirse en [secciones](entries.md#sections), cada una con su clasificación. Así, un mismo personaje puede tener una descripción general y una sección explícita en la misma entrada:

- Un modelo nunca recibe una entrada con una clasificación superior a su límite.
- De las demás entradas solo recibe las secciones que puede: una sección cuenta con la más alta entre su propia clasificación y la de la entrada. Una entrada cuyas secciones superan todas el límite no se envía en absoluto (tampoco como entrada vacía).
- La clasificación del lorebook sigue contando en primer lugar: una entrada de un lorebook que el modelo no recibe nunca se envía, sea cual sea su propia clasificación.

<a id="disabling-and-deleting"></a>

## Desactivar y eliminar

Desmarca **Activado** para desactivar un lorebook durante un tiempo, por ejemplo para ver cómo se lee un libro sin él. Los libros siguen usándolo y vuelve a funcionar cuando lo marcas.

**Eliminar lorebook** quita el lorebook de tus listas. Los libros que lo usaban dejan de recibir sus entradas, y los lorebooks que lo incluían como sublorebook lo omiten. Los datos permanecen en la base de datos hasta que un administrador ejecuta [Cleanup](../administration/cleanup.md), y hasta entonces puedes restaurar el lorebook desde la [Papelera](../trash.md); las copias en las [copias de seguridad de los libros](../books/backups.md) y en los archivos exportados no se ven afectadas.
