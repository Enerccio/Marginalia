---
label: Usar Marginalia en un teléfono
order: 985
icon: device-mobile
---

# Usar Marginalia en un teléfono

Marginalia tiene un diseño pensado para teléfonos. Desde el navegador del móvil puedes escribir, editar y regenerar partes, editar lorebooks, gestionar tus modelos y (si eres administrador) la instalación. El diseño para teléfono **no es una copia del de escritorio**: las mismas cosas se disponen en una sola columna, algunas ventanas son más sencillas y no todas las extensiones funcionan en él. Esta página enumera las diferencias.

Para leer un libro en el teléfono existe además el [visor](books/publishing.md), que está pensado para ello.

<a id="when-the-phone-layout-is-used"></a>

## Cuándo se usa el diseño para teléfono

Marginalia mira el ancho de la ventana del navegador **cuando se carga la página**. Si es menor de 768 píxeles, obtienes el diseño para teléfono; si es mayor, el [espacio de trabajo](index.md#the-workspace) normal.

- Las tabletas y los teléfonos en horizontal suelen superar los 768 píxeles y obtienen el diseño de escritorio.
- El diseño **no cambia mientras trabajas**. Si giras el teléfono o la tableta, o cambias el tamaño de la ventana, el diseño se queda como estaba hasta que **recargues la página**. Así que, para obtener el diseño de escritorio, más grande, en una tableta o en un teléfono girado, gíralo y recarga; para volver al diseño para teléfono, devuélvelo a su posición y vuelve a recargar.
- Una ventana de navegador de escritorio estrecha también obtiene el diseño para teléfono, lo cual resulta útil para probarlo.

Igual que el de escritorio, el diseño para teléfono se puede añadir a la pantalla de inicio como si fuera una aplicación (*Install app* / *Add to Home Screen* en el menú del navegador).

<a id="the-workspace"></a>

## El espacio de trabajo

Las pestañas de la izquierda se sustituyen por un **panel lateral**. Toca el botón de menú de la barra superior para abrirlo y toca una pestaña para cambiar a ella. La pestaña en la que estás ocupa toda la pantalla y su nombre aparece en la barra superior.

![El espacio de trabajo en el teléfono con el panel lateral abierto](../images/phone-workspace-drawer.png)

El panel lateral tiene las mismas pestañas que el de escritorio (**Libros**, **Lorebooks**, **Ajustes**, **Protocolos**, **Proveedores de inferencia**, **Agentes de libros** y **Agentes de lorebooks** —solo para los usuarios que pueden usar [agentes](agents.md#on-a-phone)—, **Recursos** y **Papelera**) y, para un administrador, **Administración** (el botón del escritorio es aquí una pestaña). Abajo están el selector de **Idioma**, **Cambiar la contraseña** y **Cerrar sesión**. Las extensiones pueden añadir botones, pero solo en los lugares que conocen en el teléfono; consulta [Extensiones](#extensions).

Mientras la pestaña **Ajustes** tiene cambios sin guardar, el panel lateral queda bloqueado, igual que en el escritorio: primero guarda o descarta los cambios.

<a id="books"></a>

### Libros

La lista de libros es de una sola columna. Encima de ella están el filtro por nombre, el filtro por etiquetas y los botones de ordenación (**Última modificación**, **Creado**, **Nombre**; toca de nuevo el activo para invertir el orden), y después **Añadir libro**, la lupa (la [búsqueda avanzada](books/managing-books.md#advanced-search): etiquetas que incluir y excluir, fechas, número de partes y texto) y actualizar. Cada libro tiene botones: la estrella lo marca como favorito, **Mover a la carpeta** lo coloca en una [carpeta](books/folders.md), el lápiz lo abre y la papelera lo elimina (y lo envía a la [Papelera](trash.md)).

![La lista de libros en un teléfono](../images/phone-book-list.png)

La lista muestra una [carpeta](books/folders.md) cada vez, como en el escritorio: la ruta de la carpeta en la que estás, en forma de botones para volver atrás; la casilla **Incluir subcarpetas**; luego las carpetas por encima de los libros (toca una para entrar; indica cuántos libros contiene) y, en el nivel superior, la carpeta virtual **Favoritos**. Los filtros por nombre y por etiquetas buscan en la carpeta actual, o en todo lo que hay por debajo si marcas *Incluir subcarpetas*. **Añadir libro** y las importaciones colocan el libro nuevo en la carpeta en la que estás. La carpeta en la que estás se recuerda.

![Carpetas en un teléfono](../images/phone-folders.png)

![El menú de la lista de libros](../images/phone-books-menu.png)

Una carpeta se crea con el botón **Nueva carpeta** de la cabecera, y se renombra, se configura (descripción, etiquetas, idioma, modelo y protocolo para sus libros) o se elimina desde el botón **⋮** de su fila. El botón **⋮** de la cabecera contiene las ventanas que actúan sobre muchos libros: **Organizar** (los dos paneles de carpetas aparecen uno encima del otro en el teléfono, y no hay indicación de teclado), **Etiquetar libros**, **Etiquetar carpetas** y los cambios masivos de [carpetas](books/folders.md) (modelo y protocolo, idioma, renombrar). El idioma de un libro también puede heredarse de una carpeta desde aquí, y la pestaña *Prompts* muestra de dónde procede cada valor.

### Lorebooks

El teléfono ofrece **todo el editor de lorebooks** del escritorio, dispuesto en una sola columna. El lorebook se elige en un cuadro de selección; el botón **⋮** que tiene al lado abre el menú del lorebook: **Añadir lorebook**, **Clone**, **Eliminar**, **Importar** (un archivo de lorebook, un archivo de SillyTavern, un archivo zip de archivos Markdown, un lorebook que comparte otro usuario), **Exportar** (el lorebook o el formato de SillyTavern), **Etiquetar lorebooks** y **Editar la descripción**. Bajo la casilla *Activado*, el recuento de tokens y los botones de **Buscar y reemplazar** y de la **vista previa de activación**, la sección **Ajustes** se abre con el nombre, los sublorebooks, las etiquetas, la profundidad de escaneo y *Compartir con otros usuarios* del lorebook. Consulta [Lorebooks](lorebooks/index.md).

Debajo están **Añadir entrada** (y el **⋮** con la edición masiva y las etiquetas de varias entradas), el cuadro de búsqueda y las entradas. Una entrada se abre mostrando en una fila su casilla de activación y su nombre; una vez abierta, tiene un formulario: nombre, orden, etiquetas, modo de filtrado y texto, modo de inserción, etiquetas negativas, el contexto de activación y su alcance, *Buscar también en los resúmenes*, *Prevent recursion*, *Solo a través de otras entradas*, el contenido, la nota y **Delete entry**. Todo lo que se cambia se guarda al instante, como en el escritorio. Bajo el cuadro de búsqueda están los cuadros de etiquetas y de estado que limitan la lista; **Seleccionar entradas**, en el menú **⋮**, coloca una casilla delante de cada entrada y muestra **Eliminar la selección** para las marcadas. Lo que no está aquí: la casilla *Solo lorebooks raíz*.

La pestaña **Lorebook** del panel lateral de la historia muestra el lore del libro como la pestaña del escritorio: un cuadro de búsqueda, las entradas, que se abren para mostrar su contenido, y el lápiz que edita el texto de una entrada.

El mismo editor se usa en la pestaña *Lorebook* de un libro. Cuando el lorebook del libro tiene sublorebooks, el cuadro **Lorebook mostrado** que hay debajo cambia la pestaña a cualquiera de ellos, y de vuelta, sin modificar el lorebook del libro. Mientras un [agente](agents.md) trabaja en un libro que usa el lorebook, este se muestra como texto y no se puede cambiar nada en él.

![Un lorebook en un teléfono](../images/phone-lorebook.png)

![El menú del lorebook](../images/phone-lorebook-menu.png)

![Los ajustes del lorebook](../images/phone-lorebook-settings.png)

![Una entrada abierta en su formulario, con las revisiones del Lorebook VCS encima](../images/phone-lorebook-entry.png)

El botón que hay junto a la casilla *Activado* abre **Buscar y reemplazar** para las entradas del lorebook; consulta [Entradas](lorebooks/entries.md#search-and-replace).

![Buscar y reemplazar de un lorebook en un teléfono](../images/phone-lorebook-search-replace.png)

<a id="settings-protocols-providers-resources-trash"></a>

### Ajustes, protocolos, proveedores, recursos y papelera

- Los **Ajustes** son los mismos que en el escritorio, dispuestos en una columna estrecha; **Importar copia de seguridad como libro nuevo** es el botón que está encima de *Descartar los cambios*.
- **Protocolos** y **Proveedores de inferencia** muestran cada elemento como texto con los botones al lado (debajo, en el caso de los proveedores, que tienen más). Las ventanas de edición son las del escritorio, de modo que un protocolo se puede [compartir](protocols.md#sharing-a-protocol) desde el teléfono, y el botón **Importar de otro usuario** que hay encima de la lista importa un protocolo que comparte otro usuario.
- **Recursos** agrupa los archivos según el objeto que los usa (abre un grupo con su flecha); cada archivo es una tarjeta (una imagen, el nombre, el tipo, el tamaño, la fecha y los botones para descargar, reemplazar y eliminar), con una casilla para *Eliminar la selección*; marcar un grupo elimina todos sus archivos.
- **Papelera** muestra cada objeto eliminado como una tarjeta (nombre, tipo, cuándo se eliminó). La explicación de la papelera está tras el botón *i*; los botones de los filtros pasan a una segunda línea. La restauración funciona como se describe en [Papelera](trash.md).

![Los recursos en un teléfono](../images/phone-resources.png)

![Los proveedores de inferencia en un teléfono, con el botón de información de un proveedor compartido](../images/phone-providers.png)

![La papelera en un teléfono](../images/phone-trash.png)
<a id="the-book-window"></a>

## La ventana del libro

Al abrir un libro se muestra a **pantalla completa**. El botón de cierre es la **✕** de la esquina superior, y las pestañas (*Información / Sobre*, *Prompts*, *Lorebook*, *Historia*, *Vista de ramas*, *Copias de seguridad*) forman una sola fila que se desplaza hacia los lados. Hacen lo mismo que en el escritorio (véase [Libros](books/index.md)), con sus campos en una sola columna.

<a id="the-story"></a>

### La historia

La pestaña de la historia es una sola columna de partes. Las diferencias con respecto al [editor de la historia](books/story-editor.md):

![La historia de un libro en un teléfono](../images/phone-book-story.png)

- El **esquema** (y las pestañas que añaden las extensiones junto a él, como la [Nota del autor](extensions/authors-note.md)) está en un **panel lateral**. Se abre con el botón de la parte superior izquierda.
- El botón **Resúmenes** y el menú de ajustes (⚙, con *Cambiar los estilos del texto*, *Buscar y reemplazar*, *Importar*, *Eliminación masiva* y *Exportar la historia*) están en la barra superior, no en la parte inferior.
- El botón **+** para una parte nueva está en la parte inferior.
- La ventana de **Resúmenes** tiene su barra de menú (*Buscar y reemplazar*, *Create summaries...*, *Volver a resumir todos los resúmenes*, *Exportar resúmenes*, *Importar resúmenes*) en una fila propia; en una pantalla estrecha, las opciones están detrás del botón **⋯**. [Importar resúmenes](books/summaries.md#export-and-import-of-the-summaries) es la misma ventana que en el escritorio, adaptada al ancho de la pantalla.

![Importar resúmenes en un teléfono](../images/phone-summaries-import.png)
- [Anotaciones](books/annotations.md): la pestaña **Anotaciones** está en el panel lateral junto al esquema; al tocar un pasaje subrayado se abre su nota; **Anotar la parte** y **Anotar con IA** están en el menú de la parte, y **Anotar la selección** en el menú que aparece al mantener pulsado el texto seleccionado.
- **Buscar y reemplazar** abre la misma ventana que en el escritorio, con los campos y los botones uno debajo de otro:

  ![Buscar y reemplazar de la historia en un teléfono](../images/phone-search-replace.png)

- Una parte es solo su texto bajo una pequeña línea con dos iconos. El primero es el **menú** de la parte (editar, regenerar, deslizar, ramificar, historial, mostrar el prompt, imágenes, resumen, eliminar); el segundo abre una **ventana emergente** con lo que el escritorio muestra en la columna a la derecha de una parte: los ids, el modelo, el protocolo, los tokens, las palabras y los detalles del turno.
- **Historial** en el menú de una parte abre el [historial de versiones](books/version-history.md) como una página a pantalla completa: las versiones son tarjetas encima de la versión seleccionada, con las mismas acciones que en el escritorio.

  ![El historial de versiones de una parte en un teléfono](../images/phone-history.png)

- **Estadísticas** está en el menú de ajustes de la historia (las estadísticas del libro) y en un botón de la cabecera de la lista de libros (todos los libros). La ventana es una página a pantalla completa; su calendario muestra las últimas 16 semanas (un año en el escritorio), véase [Estadísticas de escritura](books/statistics.md).

  ![Las estadísticas de todos los libros en un teléfono](../images/phone-statistics.png)

- La vista general de los [resúmenes](books/summaries.md) mantiene un ancho fijo y se desplaza hacia los lados.

<a id="administration"></a>

## Administración

Un administrador tiene la pestaña **Administración** en el panel lateral, con las mismas pestañas que la [página del escritorio](administration/index.md) en una fila que se desplaza hacia los lados: *Usuarios*, *Copias de seguridad de la base de datos*, *Limpieza*, *Archivos de recursos*, *Asistente de ayuda*, *Agentes*, *Comandos de los agentes*, *Actualizar* y *Extensiones*. Las listas (usuarios, copias de seguridad, extensiones) son tarjetas con sus botones debajo del texto, y las barras de herramientas pasan a una segunda línea. Instalar una extensión (*Load Extension*) y subir una copia de seguridad de la base de datos abren el selector de archivos del teléfono. Los demás usuarios no ven la pestaña.

![Los usuarios de la pestaña Administración en un teléfono](../images/phone-admin-users.png)

![Las copias de seguridad de la base de datos en un teléfono](../images/phone-admin-backups.png)

<a id="what-is-missing"></a>

## Qué falta

El teléfono hace lo mismo que el escritorio, con estas diferencias:

| Falta o es distinto en el teléfono | Dónde hacerlo |
|---|---|
| La casilla *Solo lorebooks raíz* y la selección de muchas entradas del lorebook para eliminarlas de una vez | Diseño de escritorio. |
| La barra de comandos, los atajos de teclado, la vista de diferencias de una parte regenerada y las notas al margen | Diseño de escritorio; necesitan un teclado o una pantalla ancha. |
| Las ventanas con muchas columnas o con dos paneles (la vista general de los [resúmenes](books/summaries.md), la conversación de Beta Readers, el Generador de manga) son pequeñas | Funcionan: en horizontal es más cómodo. |

Todo lo que no figura en esta lista funciona igual que en el escritorio: generar, editar, regenerar, deslizar y ramificar partes, resúmenes y metarresúmenes, prompts del libro, el árbol de ramas, copias de seguridad del libro, exportación, recursos, la papelera, lorebooks y la administración.

<a id="extensions"></a>

## Extensiones

El diseño para teléfono tiene sus propias clases, así que una extensión debe ser compatible con él de forma explícita. Las extensiones que vienen con Marginalia:

| Extensión | En el teléfono |
|---|---|
| [Arc Outline](extensions/arc-outline.md) | Funciona. La pestaña Arcs está en el panel lateral del esquema. |
| [Author's Note](extensions/authors-note.md) | Funciona. La nota está en el panel lateral del esquema de la historia. |
| [Beta Readers](extensions/beta-readers.md) | Funciona. La pestaña Beta Readers está en el panel lateral del esquema; el espacio para la conversación es pequeño, en horizontal es más cómodo. |
| [Book Description Generator](extensions/book-description-generator.md) | Funciona. El botón está al final de la pestaña *Información / Sobre*; el diálogo muestra las opciones encima del resultado. |
| [Chapter Marker](extensions/chapter-marker.md) | Funciona. Los títulos de los capítulos están en el panel lateral del esquema. |
| [Character Tracker](extensions/character-tracker.md) | Funciona. La pestaña Characters está en el panel lateral del esquema. |
| [Story Notes](extensions/story-notes.md) | Funciona. La pestaña Notes está en el panel lateral del esquema; el diálogo de la página se ajusta a la pantalla, y una página larga es más fácil de escribir en horizontal. |
| [Conlang Translator](extensions/conlang-translator.md) | Parcialmente. El panel de *Settings → Extension Settings*, el editor, la revisión y el asistente funcionan (la cuadrícula del léxico se desplaza hacia los lados), y también el toque sobre un discurso traducido en el visor; la parte de la historia (**Translate dialogs**, **Traducir partes (lengua construida)**, el clic en la historia) no se ha probado en un teléfono, véase [Límites](extensions/conlang-translator.md#limits). |
| [Converter](extensions/sillytavern-converter.md) | Funciona. La pestaña Converter está en el panel lateral del esquema; el rango del chat se elige con dos toques, véase [En un teléfono](extensions/sillytavern-converter.md#on-a-phone). |
| [Instruction Exporter](extensions/instruction-exporter.md) | Funciona. **Exportar instrucciones** está en el menú de ajustes de la historia. |
| [Generador de manga](extensions/manga-generator.md) | Funciona. **Generador de manga** está en el menú de ajustes de la historia; su ventana es grande, así que en horizontal es más cómodo. |
| [Storyboard](extensions/storyboard.md) | Pensada para una pantalla grande: su ventana tiene varios paneles uno junto a otro. Use un ordenador. |
| [Reviewer](extensions/reviewer.md) | Funciona. Sus opciones están en el menú de una parte y sus ajustes en *Settings → Extension Settings*. |
| [Side Query](extensions/side-query.md) | Funciona. La pestaña Side Query está en el panel lateral del esquema. |
| [Lore Generator](extensions/lore-generator.md) | Funciona. El botón de la varita está en la fila de cada entrada del lorebook; su ventana muestra el prompt encima del resultado. |
| [Lorebook VCS](extensions/lorebook-vcs.md) | Funciona. El panel del lorebook está debajo de su fila *Activado*, y las revisiones de una entrada están en la parte superior de su formulario. |
| [Generador de imágenes](extensions/image-generator.md) | Funciona. **Generar imagen** está en el menú de una parte. |

Las extensiones de otras fuentes pueden comportarse de otra manera o no añadir nada en el teléfono; aparecen donde su autor las hizo funcionar. Si una extensión parece faltar, compruébelo en el diseño de escritorio. Cómo una extensión es compatible con el teléfono se describe en el [manual para desarrolladores](../developer/plugins/extendable.md#the-phone-twins).

<a id="tips"></a>

## Consejos

- Escribir un texto largo en un teléfono es más fácil en modo horizontal. El diseño sigue siendo el del teléfono después del giro, hasta que se recarga la página.
- Si necesita algo que falta en el teléfono, ponga el teléfono de lado y recargue, o abra Marginalia en una ventana más ancha; sus libros y ajustes son los mismos en todas partes.
- Para llegar a Marginalia desde un teléfono, debe ejecutarse como [servidor](getting-started/docker-server.md): la [aplicación de escritorio](getting-started/desktop-app.md) solo escucha en su ordenador.
