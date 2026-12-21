---
label: Exportar un libro
order: 55
---

# Exportar un libro

Exportar convierte la historia en un archivo que puedes leer, imprimir, enviar o publicar en otro lugar. A diferencia de una
[copia de seguridad](backups.md), solo contiene el texto, como un libro terminado.

Solo se exporta la [rama activa](branches-and-story-tree.md): las mismas partes que muestra el editor de la historia. Para exportar
otra versión de la historia, cambia primero a esa rama.

<a id="exporting"></a>

## Cómo exportar

1. Abre el libro y ve a la pestaña **Historia**.
2. Abre el menú de ajustes (⚙) de la barra inferior y elige **Exportar la historia**.
3. Rellena el cuadro de diálogo y elige **Exportar**.
4. Marginalia reúne las partes de la rama y escribe el archivo, lo que tarda un momento en un libro largo. Una barra
   de progreso muestra cuánto lleva.
5. Cuando el archivo está listo, un cuadro de diálogo lo ofrece para descargarlo. Elige el botón **Descargar** para guardarlo.

![El cuadro de diálogo Exportar la historia](../../images/export-dialog.png)

| Campo | |
|---|---|
| **Formato** | El tipo de archivo, ver más abajo. |
| **Estilo de impresión** | Solo para los formatos que tienen fuentes y colores (HTML, Word, PDF, EPUB). El aspecto del texto, elegido entre los estilos *para exportaciones*: la aplicación trae uno para cada uno de estos formatos, **Página HTML**, **Libro electrónico (EPUB)**, **Libro en PDF** y **Documento de Word**, que son los aspectos que siempre han tenido las exportaciones y se eligen solos al escoger el formato, y puedes crear los tuyos, consulta [Estilos de impresión](#print-styles). El estilo que elegiste para el formato en [Settings → Exports](../account.md#exports) es el preseleccionado. |
| **Nombre del archivo** | Nombre del archivo descargado sin la extensión, que añade Marginalia. Al principio es el nombre del libro. |
| **Título del libro** | El título que aparece en el archivo (portada y propiedades del archivo). Al principio es el nombre del libro; cambiarlo no cambia el nombre del libro. |
| **Autor** | Al principio es tu nombre completo, tomado de tu [cuenta](../account.md). Si está vacío, no hay autor. |
| **Desde el mensaje**, **Hasta el mensaje** | Qué partes exportar. Las partes se cuentan desde 1 en el orden de la historia; las partes sin texto no se cuentan. Deja vacío **Hasta el mensaje** para exportar hasta el final. |
| **Incluir la portada** | El archivo empieza con una primera página con el título y el autor. |
| **Incluir la declaración de autoría** | El archivo termina con una breve declaración sobre quién escribió las palabras: cuántas escribiste tú y cuántas generó un modelo, en palabras y en porcentaje, con los modelos. Algunas editoriales y concursos la piden. Se calcula a partir del [historial de versiones](version-history.md) de las partes exportadas (consulta [Resaltar el texto generado](story-editor.md#highlighting-generated-text)). No se ofrece para el chat de SillyTavern. El texto es una plantilla en [Settings → Exports](../account.md#exports). |

![La exportación terminada, lista para descargar](../../images/export-download.png)

<a id="formats"></a>

## Formatos

| Formato | |
|---|---|
| **Texto sin formato** (`.txt`) | Solo el texto en UTF-8. El formato, como la *cursiva*, se descarta, y los párrafos se separan con una línea vacía. |
| **Markdown** (`.md`) | El texto tal como está escrito en la historia, para editores como Obsidian o Typora, un sitio estático o un repositorio. El énfasis, los encabezados, las citas, las listas, los bloques de código y los cambios de escena siguen siendo Markdown. El HTML sin procesar del texto se conserva tal como se escribió; el lector de Markdown decide si lo muestra. |
| **HTML** (`.html`) | Una sola página con un estilo de libro incluido, para que se vea igual en todos los navegadores. Se puede imprimir y no tiene archivos externos. |
| **Documento de Word** (`.docx`) | Se abre en Word, LibreOffice y programas similares. Texto justificado, con el título y el autor indicados en las propiedades del archivo. |
| **PDF** (`.pdf`) | Páginas A5 con fuentes incrustadas que cubren texto latino, griego y cirílico, y una fuente japonesa incluida (Noto Sans JP) para kana, kanji y puntuación japonesa. El texto de otra escritura (caracteres exclusivamente chinos, coreano, árabe) no se dibuja: el PDF no tiene ninguna fuente para él. |
| **EPUB** (`.epub`) | Un libro electrónico para lectores de libros electrónicos y aplicaciones de lectura. Los libros largos se dividen en varios archivos dentro del EPUB para que los lectores sigan siendo rápidos. |
| **HTML para Archive of Our Own** (`.html`) | Para publicar en AO3, ver [más abajo](#for-other-tools). |
| **Markdown con front matter** (`.md`) | Para generadores de sitios estáticos, ver [más abajo](#for-other-tools). |
| **Chat de SillyTavern** (`.jsonl`) | La historia como un chat, ver [más abajo](#for-other-tools). |
| **Bóveda de Obsidian** (`.zip`) | Los capítulos y el lorebook como notas enlazadas, ver [más abajo](#for-other-tools). |
| **LaTeX** (`.zip`) | Un proyecto LaTeX del libro (`main.tex` y las imágenes), ver [más abajo](#for-other-tools). |

El texto de las partes es Markdown. El énfasis, los encabezados, las citas, las listas, los bloques de código y los cambios de escena (`---`) se conservan en
todos los formatos que pueden mostrarlos. El HTML sin procesar del texto se muestra como texto y nunca se ejecuta.

<a id="footnotes"></a>

## Notas al pie

Una nota al pie se escribe en el texto de una parte como `[^1]` donde va la llamada y `[^1]: the note` en una línea propia (la etiqueta puede ser cualquier palabra). Todos los formatos las tienen: **Markdown** conserva la sintaxis; **HTML**, **EPUB** y **HTML para Archive of Our Own** ponen un pequeño número elevado que enlaza con las notas situadas bajo el texto de la parte (AO3 recibe el marcado sencillo que su editor conserva); el **texto sin formato** escribe la llamada como `[1]` y las notas como líneas que empiezan por `[1]` después del texto de la parte, que es el aspecto de una nota al final. **Word** y **PDF** tienen verdaderas notas al pie: la llamada es un pequeño número elevado, y la nota está al pie de la misma página, en una letra más pequeña (en el PDF, bajo una línea corta, y las páginas se componen hasta que cada una tiene el espacio que necesitan sus notas; Word numera y coloca las notas por sí mismo, así que se ajustan si editas el documento). Las extensiones también pueden usarlas: la extensión Conlang Translator escribe el inglés de cada intervención como una nota al pie.

<a id="images"></a>

## Imágenes

Las [imágenes](story-editor.md#images) de las partes se colocan donde indica su posición (después del texto, a menos que hayas elegido otro
lugar), con sus pies de imagen y con el ancho que les hayas dado (un porcentaje del ancho del texto; sin ancho, la imagen conserva
su tamaño, reducida hasta que quepa en la página). No todos los formatos pueden poner texto al lado de una imagen:

| Formato | |
|---|---|
| **HTML**, **EPUB** | Incrustadas (en la página, o como archivos del libro). El texto fluye alrededor de las imágenes a la izquierda o a la derecha; una imagen en el centro queda entre dos columnas de texto. En una pantalla estrecha van encima del texto, y un lector sin columnas (algunos lectores de libros electrónicos) muestra el primer texto, la imagen y el resto uno debajo de otro. Las imágenes contiguas en un mismo lugar se ponen en fila. |
| **Documento de Word** | La imagen alrededor de la cual fluye el texto está en una pequeña tabla que Word coloca a un lado o en el centro, y Word ajusta el texto a su alrededor (a ambos lados en el caso del centro, línea por línea); el pie de imagen queda debajo de la imagen. Las imágenes con ancho que caben una al lado de otra forman una fila de una tabla. |
| **PDF** | El texto fluye alrededor de las imágenes laterales, y el pie de imagen se dibuja debajo de la imagen. Una imagen en el centro queda entre dos columnas de texto alineado a la izquierda (una banda que no cabe al final de una página empieza en la siguiente). Las imágenes con ancho que caben una al lado de otra forman una fila. Una imagen demasiado alta para el resto de la página pasa a la página siguiente. |
| **Markdown** | Incrustadas en el archivo como imágenes `![caption](data:...)` con el pie en cursiva debajo, así que sigue siendo un solo archivo. Se conserva la posición dentro del texto; el ancho y el texto que fluye, no. No todos los lectores muestran las imágenes incrustadas (GitHub no lo hace), y un libro con muchas imágenes tiene líneas muy largas, así que adjunta imágenes a las partes solo cuando las quieras en una exportación a Markdown. |
| **Texto sin formato** | Se marcan con `[Image]` o `[Image: caption]` en su lugar dentro del texto. |
| **HTML para Archive of Our Own** | Se marcan con `[Image: caption]`: AO3 solo admite imágenes a partir de enlaces. |
| **Bóveda de Obsidian** | Se guardan en la carpeta `Attachments` de la bóveda y se incrustan en la nota de su capítulo en su lugar, con el pie en cursiva. |
| **LaTeX** | Se guardan en la carpeta `images` del proyecto y se incluyen en el texto en su lugar (una figura con el ancho de la imagen, nunca más ancha que el texto) con el pie debajo. El texto no fluye a su alrededor. |
| **Chat de SillyTavern** | Se omiten; un chat solo tiene texto. |
<a id="for-other-tools"></a>

## Para otras herramientas

Estos formatos están pensados para una herramienta que los lee, no para leerlos. No tienen la opción *Estilo de impresión*.

**HTML para Archive of Our Own.** AO3 pide el título, el autor y los títulos de los capítulos en campos propios y descarta lo que no
reconoce (bloques de estilo, la página que rodea el texto, imágenes que no son enlaces), así que el archivo no tiene portada. Ábrelo en un navegador para ver la obra tal
como quedará al pegarla. Cada capítulo (una parte que empieza con un encabezado y las partes que la siguen hasta el siguiente encabezado) tiene su título encima de dos
comentarios, `BEGIN chapter N` y `END chapter N`: copia lo que hay entre ellos en el editor HTML del capítulo en AO3 y el título en su
campo de título. El texto es HTML limpio, sin saltos de línea entre las etiquetas, porque AO3 convierte cada salto de línea en un `<br>`.

**Markdown con front matter.** El mismo Markdown que el formato *Markdown*, pero el archivo empieza con un bloque YAML (`title`, `author`, `lang`,
`date` de la exportación) que leen Jekyll, Hugo, Eleventy y generadores similares, en lugar de una portada; **Incluir la portada** no tiene efecto sobre
él. El bloque es una plantilla que puedes cambiar en [Settings → Exports](../account.md#exports) (`{{title}}`, `{{author}}`, `{{language}}`,
`{{exportDate}}`; el título y el autor ya vienen escapados para usarlos entre comillas dobles).

**Chat de SillyTavern.** Un archivo JSON Lines que lee la importación de chats de SillyTavern: el personaje lleva el nombre del libro y tú eres el
autor. Cada parte de la historia es un mensaje del personaje (el texto) y, cuando la parte se escribió con instrucciones, estas van antes como
tu mensaje. El razonamiento del modelo, si la parte lo tiene, se conserva como razonamiento del mensaje. La portada no se aplica.

**Bóveda de Obsidian.** Un ZIP con una carpeta que lleva el nombre del libro; descomprímelo y abre la carpeta como bóveda. Contiene una nota con el nombre del libro (el
front matter, la portada y las listas de los capítulos y del lore), una nota por cada capítulo en `Chapters` (con enlaces al capítulo anterior y
al siguiente), una nota por cada entrada activada del [lorebook](../lorebooks/index.md) del libro y de sus sublorebooks en `Lore/<lorebook>` (las etiquetas
de la entrada son las etiquetas de la nota, su comentario es un callout) y las imágenes en `Attachments`. En cada nota, la primera mención del nombre de
una entrada (un nombre de al menos tres caracteres, palabras completas, tal como está escrito) es un enlace a su nota, de modo que la vista de grafo muestra qué entrada aparece en qué
capítulo. Una parte con encabezado inicia un capítulo; las partes anteriores al primer encabezado forman la nota *Comienzo* (o *Historia* cuando el libro no tiene encabezados).
El front matter y la portada son plantillas que puedes cambiar en [Settings → Exports](../account.md#exports).

**LaTeX.** Un ZIP con una carpeta que lleva el nombre del libro. `main.tex` es un `book` que se compila con `pdflatex`, `xelatex` o `lualatex`, y las imágenes de las partes están en `images`. La portada es un `titlepage` hecho con la
[plantilla de portada](../account.md#exports). El encabezado de menor nivel de profundidad de la historia es un capítulo, el nivel siguiente una sección, y así sucesivamente; no se
numeran (una historia pone nombre a sus propios capítulos), pero aparecen en un índice. El énfasis, las citas, las listas, los bloques de código y los cortes de escena
se convierten en lo que son en LaTeX, las notas al pie son notas al pie de verdad, los caracteres que tienen un significado para LaTeX se escriben como texto y el idioma
del libro selecciona la partición de palabras (`babel`) cuando es uno de los habituales. Un libro con texto en japonés, chino o coreano necesita `xelatex` o `lualatex` (`pdflatex` se detiene con un mensaje): el archivo carga para ello `xeCJK` o
`luatexja`, y con `xelatex` eliges una fuente que tenga tus caracteres (la línea que hay que cambiar está en el comentario que hay encima, por ejemplo
`\setCJKmainfont{Noto Serif CJK JP}`); si no, solo se usa la fuente china que viene con `xeCJK`. Sube el ZIP a [Overleaf](https://www.overleaf.com) o descomprímelo
y ejecuta `pdflatex main.tex` (dos veces, para el índice). El estilo de impresión no se aplica: el aspecto es el de la clase; cámbialo en el
preámbulo de `main.tex`.

<a id="print-styles"></a>

## Estilos de impresión

La exportación usa los estilos de texto de [Settings → Styles](../account.md#styles) que están marcados como **For exports**. Los estilos son para libros
(la historia y el lector) o para exportaciones: el menú *Cambiar los estilos del texto* y el lector muestran solo los del primer tipo, y el diálogo de exportación solo los
del segundo. Los cuatro que vienen incluidos son los aspectos de los formatos; usa **Duplicar** en uno (o en un estilo de libro, y marca **For exports**) para crear el tuyo, por
ejemplo el estilo Book en papel. El estilo se calcula para papel: los colores que dependen del tema de la aplicación (el texto claro del tema
oscuro) pasan a ser oscuros para una página blanca.

| Formato | Qué aporta el estilo |
|---|---|
| **HTML** | Toda la hoja de estilos del estilo, incluidos el **custom CSS**, las **drop caps** (letras capitulares), el ancho del texto y el fondo; la portada y el índice conservan el aspecto del formato. |
| **EPUB** | La hoja de estilos del estilo sin el custom CSS (no todos los lectores electrónicos lo entienden; algunos además imponen sus propias fuentes y tamaños). |
| **PDF** | La familia tipográfica (serif, sans o monospace de las fuentes incrustadas, elegida según la lista de fuentes), el tamaño, el interlineado, la alineación, el espacio entre párrafos, la sangría de la primera línea, el **color de fondo** de la página (toda la página, incluida la portada), los colores del texto, la cursiva, la negrita, las citas, los encabezados y el corte de escena, la alineación y el tamaño de los encabezados y el símbolo del corte de escena. |
| **Documento de Word** | Lo mismo que el PDF, con la fuente indicada en el estilo (Word muestra una propia cuando el ordenador no la tiene) en lugar de las incrustadas. El fondo es el color de la página: Word lo muestra en pantalla, pero no lo imprime a menos que *Print background colors and images* esté activado en sus opciones de impresión. |

Las drop caps, el custom CSS (PDF, Word, EPUB), las versalitas de los encabezados y el ancho del texto no se aplican en los archivos PDF y
Word.

<a id="title-page-template"></a>

## Plantilla de portada

La portada se escribe a partir de una plantilla, una para todos los formatos. Cámbiala en [Settings → Exports](../account.md#exports): la plantilla es Markdown
con `{{title}}` (el título del libro del diálogo) y `{{author}}`, por ejemplo `## {{title}}` y una línea `written by {{author}}`. La predeterminada es el
título como encabezado y el autor en cursiva.

Las mismas plantillas (la portada, el front matter, la declaración de autoría) se pueden cambiar **para un libro o para una carpeta**: en la pestaña *Prompts* del libro y en la
ventana de la carpeta, **Ajustes de la extensión** tiene un panel para cada formato de exportación, con un campo para cada una de sus plantillas. Se usa primero la versión propia del libro; si no, la de la
carpeta más cercana por encima de él; si no, la tuya de *Settings → Exports*; y si no, la predeterminada, de modo que una serie puede tener su propia portada. Un campo vacío se hereda e indica de dónde.
<a id="table-of-contents"></a>

## Índice

Cuando el texto contiene capítulos, el archivo lleva un índice después de la portada. Un capítulo es una parte de la
historia que contiene un encabezado Markdown (una línea que empieza por `#`, p. ej. `# Chapter 3: The Harbour`): la misma regla que
usa el plugin [Chapter Marker](../extensions/chapter-marker.md) en la barra lateral de la historia. El primer encabezado de una parte es su título; las partes
sin encabezado pertenecen al capítulo que las precede. Una historia sin ningún encabezado no tiene índice.

Las palabras que la exportación añade por sí misma, como el título del índice, están en el idioma del libro (definido en
los ajustes del libro), no en el idioma de la interfaz; si la aplicación no tiene textos para un idioma, se usan los del inglés.

![La portada y el índice de un PDF exportado](../../images/export-result.png)

En PDF, Word y EPUB, cada capítulo empieza en una página nueva. La portada y el índice también ocupan sus propias
páginas.

Las entradas son enlaces a los capítulos:

| Formato | |
|---|---|
| **HTML** | Enlaces a los capítulos de la página. |
| **PDF** | Entradas en las que se puede hacer clic, con la página del capítulo; además, los capítulos aparecen en el esquema (marcadores) que tu lector de PDF muestra junto a las páginas. |
| **EPUB** | El índice del lector, que además es una página del libro situada después de la portada. |
| **Documento de Word** (`.docx`) | Entradas en las que se puede hacer clic, con la página del capítulo. Word pide actualizar los campos al abrir el archivo; responde **Sí** para rellenar los números de página (LibreOffice los rellena por sí solo). Es una lista de enlaces y no un campo de tabla de contenido de Word. |
| **Markdown** | Sin índice. Los encabezados de los capítulos permanecen en el texto, y la mayoría de los editores de Markdown crean un esquema a partir de ellos. |
| **Texto sin formato** | Sin índice. |

<a id="page-numbers"></a>

## Números de página

Los archivos PDF y Word llevan el número de página en el pie de todas las páginas excepto la portada. El número es la
posición de la página en el archivo, así que la portada es la página 1 y la primera página que la sigue es la 2. Los demás formatos
no tienen páginas propias.

<a id="the-title-page"></a>

## La portada

Con **Incluir la portada**, el archivo empieza con el título del libro y el autor en una página aparte. La página se
genera a partir de una plantilla integrada (`DEFAULT_EXPORT_HEADER_TEMPLATE`), que todavía no se puede editar en la aplicación.

<a id="good-to-know"></a>

## Conviene saber

- La exportación es una instantánea de la rama en el momento en que eliges **Exportar**. Las partes generadas o editadas después no están en
  el archivo.
- El archivo exportado se conserva solo hasta que cierras el cuadro de diálogo de descarga. Vuelve a exportar si lo necesitas más adelante.
- Los resúmenes, los lorebooks, las instrucciones y el razonamiento del modelo no se exportan, solo el texto y las imágenes de las partes. Para guardarlo
  todo, haz una [copia de seguridad](backups.md).
