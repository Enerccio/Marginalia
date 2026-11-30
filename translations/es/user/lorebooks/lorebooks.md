---
label: Crear lorebooks
order: 100
---

# Crear lorebooks

<a id="the-lorebook-editor"></a>

## El editor de lorebooks

Abre la pestaña **Lorebooks**. El editor muestra un lorebook cada vez; elígelo en el campo **Lorebook** de la parte superior.
Los lorebooks pertenecen a tu cuenta: los demás usuarios no los ven, a menos que [compartas](#sharing-a-lorebook) alguno.

La barra de herramientas tiene dos filas, que se reparten en más líneas en una ventana estrecha: la primera es para los lorebooks (de **Lorebook** a **Tag lorebooks**), la segunda para las entradas del lorebook seleccionado (de **Add Entry** a **Refresh**).

| Botón | |
|---|---|
| **Lorebook** | Selecciona el lorebook que se va a editar. |
| **Only root lorebooks** | Lista solo los lorebooks que no son sublorebook de otro (el lorebook seleccionado se mantiene en la lista). |
| **Add Lorebook** | Crea un lorebook nuevo llamado *New Lorebook* y lo selecciona. |
| Clonar (icono de dos hojas) | Hace una copia del lorebook seleccionado: pide el nombre (el del original con *(Copy)*) y selecciona la copia. La copia tiene las mismas entradas (con sus ajustes, etiquetas y etiquetas negativas), etiquetas, descripción y datos de las extensiones. Sus sublorebooks no se copian; la copia usa los mismos. El original no cambia. |
| **Delete Lorebook** | Elimina el lorebook seleccionado (tras confirmarlo). |
| Importar (icono de archivo) | **Import Marginalia Lorebook**, **Import from SillyTavern**, **Import from archive** (un zip de archivos `.md`) o **Import from other user** (un lorebook que otro usuario [comparte](#sharing-a-lorebook)), consulta [Importar y exportar](import-export.md). |
| Exportar (icono de archivo) | Descarga el lorebook con sus sublorebooks, consulta [Importar y exportar](import-export.md#exporting). |
| Etiquetas (icono de etiquetas) | **Tag lorebooks**: pone una etiqueta a muchos lorebooks a la vez, consulta [más abajo](#tagging-many-at-once). No se muestra para un lorebook que está abierto en un libro. |
| Descripción (icono de líneas, el último de la primera fila) | **Edit description**: abre una ventana para escribir de qué trata el lorebook, consulta [más abajo](#description). |
| **Add Entry** | Añade una entrada al lorebook, consulta [Entradas y activación](entries.md). |
| **Full-screen editor** | Abre las entradas del lorebook en una ventana a pantalla completa con pestañas, consulta [Editar a pantalla completa](#editing-in-full-screen). Solo en ordenadores de escritorio. |
| **Search and replace** | Cambia un texto en el nombre, el texto y el comentario de las entradas del lorebook, consulta [Buscar y reemplazar](entries.md#search-and-replace). |
| **Mass edit** | Abre en una sola tabla todas las entradas del lorebook y de sus sublorebooks, consulta [Edición en masa](#mass-edit). |
| Etiquetas (icono de etiquetas, a la derecha de **Search and replace**, segunda fila) | **Tag entries**: pone una etiqueta a muchas entradas del lorebook seleccionado a la vez, consulta [más abajo](#tagging-many-at-once). |
| **Preview activation** | Muestra qué entradas usaría un turno con un texto que escribas y por qué, consulta [Vista previa de la activación](entries.md#preview-activation). |
| **Refresh** | Vuelve a cargar las entradas. |
| Cuadro de búsqueda | Muestra solo las entradas que contienen el texto, consulta [Buscar y eliminar muchas entradas](entries.md#searching-and-deleting-many-entries). |
| **Delete selected** | Aparece cuando hay entradas seleccionadas en la lista; las elimina tras confirmarlo. |

Debajo de la barra de herramientas están los ajustes del lorebook seleccionado:

| Campo | |
|---|---|
| **Name** | El nombre del lorebook, que se muestra cuando lo eliges para un libro o como sublorebook. |
| **Sub Lorebooks** | Otros lorebooks cuyas entradas se incluyen junto con las de este, consulta [más abajo](#sub-lorebooks). Haz clic en el nombre de un sublorebook seleccionado para abrirlo. |
| **Tags** | Etiquetas de todo el lorebook; cuentan como etiquetas de cada una de sus entradas, consulta [Etiquetas](entries.md#tags). |
| **Scan depth** | De `0` a `5`: cuántas veces se busca en el contenido de las entradas usadas para aplicar los filtros de las demás entradas, consulta [Entradas traídas por otras entradas](entries.md#entries-brought-in-by-other-entries). Vale para las entradas del lorebook que usa un libro y para las de sus sublorebooks, a menos que un sublorebook tenga su propia profundidad (fila siguiente). |
| **Scan depth as a sub lorebook** | Vacío, o de `0` a `5`: la profundidad de búsqueda para las entradas de este lorebook mientras es un sublorebook del que usa un libro. Vacío significa la profundidad de búsqueda de ese lorebook, y `0` que las entradas de este lorebook nunca se encuentran a través del contenido de otras. |
| **Enabled** | Si no está marcada, el lorebook no aporta nada: ni sus entradas ni las de sus sublorebooks. |
| **Share with other users** | Si está marcada, los demás usuarios pueden ver el lorebook e importar una copia, consulta [más abajo](#sharing-a-lorebook). Desactivada en un lorebook nuevo. |

Debajo de los ajustes está la [descripción](#description) del lorebook, cuando tiene una.

El resto del editor es la lista de [entradas](entries.md). Todos los cambios se guardan a medida que los haces.

<a id="description"></a>

### Descripción

La descripción son unas pocas palabras (o líneas) sobre el lorebook: qué mundo es, para qué sirve, qué libro lo usa. Haz clic en el icono de líneas de la primera fila de la barra de herramientas, escríbela en la ventana y confirma; un texto vacío la elimina. Un lorebook que tiene descripción la muestra en una línea debajo de sus ajustes, cortada con puntos suspensivos donde no cabe; deja el puntero del ratón sobre la línea para leerla entera. La descripción se copia junto con el lorebook (clonar, exportar, importar, copias de seguridad) y es el texto que los demás usuarios ven junto a su nombre cuando lo compartes.

![La ventana de la descripción de un lorebook](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Compartir un lorebook

Marca **Share with other users** y todos los demás usuarios de esta instalación verán el lorebook en **Import from other user** (el botón de importar de la primera fila de la barra de herramientas), con su nombre, su autor (tu nombre completo, o tu nombre de usuario si no tienes uno) y su descripción. Pueden abrir una fila para leer las entradas (y las entradas de los sublorebooks) e importar una copia. Desmárcala y el lorebook desaparece de su lista; las copias que ya hayan hecho siguen siendo suyas.

* Compartir es solo para lectura. Nadie más puede cambiar, eliminar ni usar tu lorebook en un libro; tu lorebook sigue siendo tuyo y lo ves como antes.
* Una importación crea **lorebooks nuevos del otro usuario**: el lorebook y sus sublorebooks **compartidos**, a cualquier nivel de profundidad, con sus entradas, etiquetas y descripción, enlazados como lo están los tuyos. Las copias son privadas (no compartidas), lo que hagas después con tu lorebook no les llega, y lo que ellos cambien no llega al tuyo.
* **Solo se muestran y se copian los sublorebooks que están compartidos ellos mismos.** Un sublorebook que no está compartido queda fuera junto con todo lo que hay debajo de él, incluso un lorebook compartido que esté debajo. Cuando marcas **Share with other users** en un lorebook que tiene sublorebooks sin compartir, una pregunta te consulta si quieres compartirlos también: **Yes** comparte el lorebook y todos ellos (a cualquier nivel de profundidad), **No** comparte solo el lorebook, **Cancel** no comparte nada y deja la casilla sin marcar. Un sublorebook que añadas más tarde no se comparte hasta que lo compartas.
* Desmarcar la casilla deja de compartir solo ese lorebook; sus sublorebooks siguen compartidos (y aparecen por sí solos en la lista de los demás) hasta que los desmarques también.
* Los lorebooks eliminados, las copias de trabajo de los agentes y tus propios lorebooks no aparecen en la lista, y no se lista nada de un usuario que ha sido eliminado.

Debajo de los ajustes se muestra la estimación de los tokens de las entradas activadas del lorebook. El enlace **Count with subbooks** que hay al lado suma
los tokens de las entradas activadas del lorebook y de todos sus sublorebooks, a cualquier nivel de profundidad, y muestra el total junto a él. Igual que cuando se
escribe una historia, un sublorebook desactivado queda fuera junto con los lorebooks que tiene debajo, y un lorebook que es sublorebook en más de un sitio cuenta una sola vez.
El total es un recuento del momento en que haces clic: si cambias una entrada, desaparece; vuelve a hacer clic para contar de nuevo.

Un lorebook de un libro en el que trabaja un agente se muestra en modo de solo lectura (consulta [Agentes](../agents.md)), sin **Add Entry**, **Search and replace**, **Mass edit**, **Delete Lorebook** ni los ajustes; **Add Lorebook**, importar, exportar y **Refresh** se mantienen, así que siempre puedes empezar otro lorebook.
## Mass edit

**Mass edit** abre una ventana con todas las entradas del lorebook seleccionado **y de sus sublorebooks** (por muy profundos que estén) en una sola tabla,
ordenadas según el **Order** de las entradas (las entradas con el mismo orden, por lorebook y luego por nombre). Sirve para ordenar un lorebook grande:

- Cambie directamente la casilla *enabled*, el **Entry Name**, el **Order**, los **Tags**, el **Filtering Mode**, el **Filtering**, el **Insertion Mode**, las
  **Negative Tags**, el **Activation Context** con sus **Parts**, el intervalo de partes (**From message** y **To message**; vacío: sin límite) y
  la **Note** de una entrada, igual que en el editor. Cada entrada ocupa una línea; la tabla se desplaza hacia abajo (y hacia los lados cuando la
  ventana es estrecha). La fila se mueve a su nuevo lugar cuando cambia el orden. El texto de una entrada aparece abreviado en la tabla; abra la entrada en
  el lorebook para leerlo o editarlo entero.
- La casilla **Lorebook** de una fila indica en qué lorebook está la entrada. Elija otro (el propio lorebook o cualquiera de sus sublorebooks) para mover allí la entrada.
- Para mover muchas entradas, márquelas (la casilla del encabezado las marca todas), elija **Move to lorebook** en la parte inferior y pulse **Move checked**.
- Para eliminar muchas entradas, márquelas y pulse **Delete checked**; pide confirmación una sola vez y las mueve a la [papelera](../trash.md).
- Un lorebook en el que está trabajando un agente queda bloqueado: sus entradas aparecen atenuadas y no se pueden cambiar ni mover, y tampoco se puede mover nada
  a él. Esto se comprueba para cada lorebook, de modo que un lorebook puede estar libre mientras uno de sus sublorebooks está bloqueado (porque lo usa otro libro).
  **Refresh** vuelve a leer la ventana para ver si un bloqueo ha desaparecido.

El lorebook del editor se actualiza cuando se cierra la ventana después de un cambio.

![Edición masiva de un lorebook y sus sublorebooks](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Editar a pantalla completa

**Full-screen editor** (segunda fila de la barra de herramientas) abre el lorebook seleccionado en una ventana que ocupa toda la pantalla, para trabajar en entradas largas (el botón de expandir en la fila de una entrada abre la ventana en esa entrada); la pestaña *Lorebook* de la ventana de un libro tiene el mismo botón, para el lorebook que se muestra allí. La ventana lleva como título el nombre del lorebook. Es un conjunto de pestañas como el del [editor de la historia](../books/story-editor.md): arrastra una pestaña para ponerla al lado o debajo de otra, y arrastra los separadores que hay entre ellas.

![El editor de lorebooks a pantalla completa: la lista de entradas y dos entradas abiertas en pestañas](../../images/lorebook-fullscreen.png)

- La pestaña **Entries** muestra la lista de entradas, con el cuadro de búsqueda y los filtros de etiquetas y de estado de la página del lorebook, **Add Entry**, **Mass edit**, **Tag entries**, **Preview activation** y **Refresh** (la edición en masa y las etiquetas muestran sus cambios también en las pestañas abiertas). Con **Include sub lorebooks** muestra también las entradas de los [sublorebooks](#sub-lorebooks), cada una con el nombre de su lorebook; en ese caso, **Add Entry** añade la entrada al lorebook elegido junto al botón, y la pestaña de una entrada así indica el nombre de su lorebook. No se puede cerrar. Cada fila tiene tres botones:
  - **Open** (icono de lápiz, o también doble clic en la fila) muestra la entrada en la última pestaña de entrada que hayas usado o, si no hay ninguna, abre una en una columna a la derecha de la lista;
  - **Open in new tab** (icono de flecha) añade una pestaña para la entrada, junto a la última pestaña de entrada que hayas usado;
  - **Delete** (icono de papelera) borra la entrada tras pedir confirmación y cierra su pestaña.

  Una entrada está abierta como máximo en una pestaña: si la abres de nuevo, se muestra la pestaña que ya tiene.
- Una **pestaña de entrada** tiene, empezando por arriba: **Name**, **Order** y **Enabled**; **Settings**, un panel que puedes plegar, con el resto de los ajustes de la entrada (modo de filtrado y filtro, modo de inserción, contexto de activación y partes, etiquetas y etiquetas negativas, el intervalo de partes, las casillas de recursión y la condición; consulta [Entradas y activación](entries.md)); después, el **contenido** en un editor de Markdown (cada pestaña recuerda si muestra el texto, el texto y la vista previa, o solo la vista previa, también cuando se vuelve a abrir la ventana), y la **nota** a su lado cuando **Show note** está marcada. El ojo abre la [vista previa de activación](entries.md#preview-activation) para esta entrada. La línea inferior muestra los tokens estimados del contenido y, en rojo, qué problema tiene su plantilla (se guarda de todos modos). Cierra una pestaña con su **×**.
- **Imágenes en las entradas.** Pega una imagen en el contenido, suelta una sobre él o elige una con el botón de imagen de la barra de herramientas (PNG, JPEG, GIF o WebP, hasta 10 MB). Se guarda con tus archivos (la pestaña *Resources*) y en el contenido aparece una línea como `![Map](resource:…)` donde estaba el cursor; la vista previa muestra la imagen, y el texto entre corchetes es su pie de foto. Borra la línea para quitar la imagen de la entrada. El modelo lee la entrada sin estas líneas. Las imágenes en sí solo se envían cuando los ajustes del modelo indican *Multimodal (accepts images)* (consulta [Proveedores de inferencia](../inference-providers.md)). Las imágenes viajan con el lorebook: un clon, una copia de un lorebook compartido, un archivo de lorebook exportado y una copia de seguridad de un libro con sus archivos las incluyen, y la copia recibe sus propias imágenes. La exportación a SillyTavern y las exportaciones de libros las dejan fuera. La pestaña *Lorebook* de la historia las muestra debajo del texto de la entrada. Cuando las imágenes se envían, una generación las cuenta en el espacio del prompt (la historia hasta el momento dispone de menos espacio), en el *Token Usage* de la parte y en los tokens de la entrada en *Lore Usage*: Anthropic y Google las cuentan con exactitud; para los demás modelos, Marginalia calcula aproximadamente un token por cada 750 píxeles de la imagen tal como se envía (una imagen grande se reduce primero hasta que su lado más largo mide 1568 píxeles). Las estimaciones del editor de lorebooks, de la vista del lorebook y de la vista previa de activación cuentan las imágenes del mismo modo (como si el modelo las aceptara) y el texto sin las líneas de imagen.
- **Saltar de una entrada a otra.** Haz Ctrl+clic (Cmd+clic en un Mac) en el nombre o en una palabra clave de otra entrada dentro del contenido, en el texto o en la vista previa, para abrir esa entrada en la última pestaña que hayas usado; si además mantienes Shift, se abre en una pestaña nueva. La línea inferior también enumera, después de **Mentioned in:**, las entradas cuyo contenido nombra a esta; haz clic en una para abrirla, o Shift+clic para abrirla en una pestaña nueva. Una entrada se nombra por su nombre y por las palabras de su filtro (cada palabra clave, el texto completo de un filtro *Text*, aquello con lo que coincide una expresión regular), como palabras completas, sin distinguir entre mayúsculas y minúsculas. Esto se parece a lo que sigue la [recursión](entries.md), pero no es igual: la recursión también encuentra una palabra clave dentro de una palabra más larga, necesita todas las palabras clave de un filtro *AND* y comprueba las etiquetas y la condición.
- El editor de Markdown tiene una barra de herramientas (negrita, cursiva, tachado, una línea, encabezados, cita, código, bloque de código, tabla y los tres tipos de listas) y, a la derecha, las vistas *edit*, *edit with preview* (la predeterminada) y *preview*. Las teclas habituales funcionan (Ctrl+B, Ctrl+I...); Tab pasa al campo siguiente en lugar de sangrar el texto. Lo que escribes se guarda cuando dejas de escribir un momento y cuando sales del editor.
- La cabecera muestra los tokens estimados de las entradas activadas, **Count with subbooks** y **Search and replace**, que también muestra el texto reemplazado en las pestañas abiertas.

Todos los cambios se guardan a medida que los haces, así que con **Close** no se pierde nada. La ventana recuerda cómo la dejaste, para cada lorebook: la próxima vez se abre con las mismas entradas en las mismas pestañas, dispuestas de la misma manera (las entradas borradas desde entonces se omiten). La página del lorebook vuelve a mostrar las entradas cuando se cierra la ventana.

**Cambios hechos en otro lugar.** Un cambio en una pestaña se guarda en la entrada tal como está almacenada en ese momento, de modo que lo que se haya cambiado en otro sitio (la página del lorebook, la edición en masa, otra ventana) en los *demás* campos de la entrada se conserva, y la pestaña lo muestra. Si el **contenido** o la **nota** se cambiaron en otro lugar desde que la pestaña los mostró, tu texto no se guarda encima: la línea inferior lo indica, con **Keep my text** (guardar el tuyo de todos modos) y **Load the saved text** (descartar el tuyo). Una entrada borrada en otro lugar cierra su pestaña.
La ventana también sigue lo que se guarda mientras está abierta: cuando un agente u otra ventana (otra pestaña del navegador, la pestaña del lorebook de la historia) guarda o borra una entrada, la lista se carga de nuevo y la pestaña de esa entrada la muestra tal como está ahora (la pestaña de una entrada borrada se cierra). Una pestaña cuyo texto está esperando a **Keep my text** o **Load the saved text** se deja como está hasta que respondas. Un cambio guardado en el mismo segundo en que escribes todavía puede cruzarse: en ese caso, la línea inferior pregunta como se ha explicado arriba.

**Agentes.** La ventana no se ofrece mientras un agente trabaja en un libro que usa el lorebook. Si una ejecución comienza mientras la ventana está abierta, la ventana pasa a ser de solo lectura en tu siguiente cambio o cuando cambias de pestaña: una barra indica el nombre del agente (y avisa cuando tu último cambio no se pudo guardar). Pausa o detén la ejecución y haz clic en **Check again**: las entradas se cargan tal como las dejó la ejecución y puedes volver a editar.

Las extensiones [Lore Generator](../extensions/lore-generator.md) y [Lorebook VCS](../extensions/lorebook-vcs.md) también funcionan aquí: la varita está en las filas de la lista y en la fila del nombre de una pestaña de entrada, el panel de revisiones está encima de la lista y la barra de revisiones de una entrada está en su pestaña.

<a id="tagging-many-at-once"></a>

## Etiquetar muchos elementos a la vez

Los dos botones de etiquetas de la barra de herramientas abren una ventana que pone una etiqueta a muchos elementos, o se la quita: **Tag lorebooks** muestra la lista de tus lorebooks, **Tag entries** las entradas del lorebook seleccionado. Elige la etiqueta en **Tag** (o escribe una nueva y pulsa Enter); la lista muestra cada elemento con sus etiquetas, y los elementos que tienen la etiqueta elegida aparecen primero, con la etiqueta resaltada. Los botones **+** y **-** de una fila aplican o quitan la etiqueta a ese elemento; marca varios elementos (la casilla de la cabecera los marca todos) y usa **Apply the tag to the checked** o **Remove the tag from the checked**, en la parte inferior, para hacerlo con todos ellos. Un elemento en el que trabaja un agente (un lorebook de un libro con un agente en ejecución y, por tanto, todas sus entradas) aparece atenuado y no se puede cambiar hasta que la ejecución se pause o se detenga. La ventana también etiqueta [libros](../books/managing-books.md#tagging-many-books-at-once).
Las etiquetas que pone a las entradas son las normales, consulta [Etiquetas](entries.md#tags); las etiquetas negativas se definen en la propia entrada.

![Etiquetar las entradas de un lorebook](../../images/multi-tag-entries.png)
<a id="using-a-lorebook-in-a-book"></a>

## Usar un lorebook en un libro

Abre el libro y su pestaña **Lorebook**, y elige el lorebook en el campo **Lorebook**. El editor que aparece debajo muestra el lorebook, así que puedes añadir y cambiar entradas mientras escribes. Vacía el campo para escribir sin lorebook.

Un libro usa un solo lorebook. Para usar varios, crea un lorebook que los incluya como sublorebooks y usa ese.

El mismo lorebook puede usarse en cualquier número de libros. Los cambios que hagas en él afectan a todos ellos a partir de la siguiente parte generada; las partes ya escritas conservan el lore con el que se escribieron.

<a id="sub-lorebooks"></a>

## Sublorebooks

**Sub Lorebooks** incluye en este lorebook las entradas de otros. Una configuración típica:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- Los sublorebooks pueden tener sus propios sublorebooks; se incluyen todos los niveles.
- Un lorebook puede ser sublorebook de varios lorebooks. Cuando se llega a él más de una vez, sus entradas se siguen usando una sola vez.
- Un lorebook no puede incluirse a sí mismo, ni directamente ni a través de otros lorebooks: esa elección se rechaza con
  *Cannot select sub lorebook: cycle detected.*
- Un sublorebook desactivado se deja fuera junto con todo lo que incluye.

![Un lorebook con dos sublorebooks: los tokens con ellos y sin ellos](../../images/lorebook-sub-lorebooks.png)

Las entradas de todos los lorebooks incluidos se juntan y se ordenan según su [orden](entries.md#order-and-insertion), sin importar de qué lorebook vengan.

<a id="disabling-and-deleting"></a>

## Desactivar y eliminar

Desmarca **Enabled** para apagar un lorebook durante un tiempo, por ejemplo para ver cómo se lee un libro sin él. Los libros siguen usándolo, y vuelve a funcionar cuando lo marcas de nuevo.

**Delete Lorebook** quita el lorebook de tus listas. Los libros que lo usaban dejan de recibir sus entradas, y los lorebooks que lo incluían como sublorebook lo omiten. Los datos permanecen en la base de datos hasta que un administrador ejecuta [Cleanup](../administration/cleanup.md), y hasta entonces puedes restaurar el lorebook desde la [Trash](../trash.md); las copias en las [copias de seguridad de los libros](../books/backups.md) y en los archivos exportados no se ven afectadas.
