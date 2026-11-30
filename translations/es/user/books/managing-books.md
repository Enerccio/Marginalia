---
label: Gestionar libros
order: 100
---

# Gestionar libros
<a id="the-book-list"></a>

## La lista de libros

La pestaña **Books** muestra tus libros. Los libros de otros usuarios no aparecen. La lista muestra una [carpeta](folders.md) cada vez, con las
carpetas de la actual por encima de sus libros; en el nivel superior, si no has creado carpetas, son simplemente todos tus libros.

![La pestaña Books](../../images/books.png)

| Columna | |
|---|---|
| **Name** | El nombre del libro. |
| **Tags** | Las etiquetas del libro. |
| **Created** | Cuándo se creó el libro. |
| **Last Modified** | Cuándo se modificó el libro por última vez. |

La lista se ordena por *Last Modified*, con los más recientes primero. Haz clic en el encabezado de una columna para ordenar por ella; si hay varias columnas
ordenadas, la lista se ordena por todas ellas en orden.

La fila situada debajo de los encabezados filtra la lista:

- **Name** - libros cuyo nombre *empieza* por el texto. Usa `*` como comodín: `*dragon` encuentra todos los libros que tengan
  "dragon" en cualquier parte del nombre.
- **Tags** - libros que tienen *todas* las etiquetas seleccionadas.

El botón de actualizar, al final de la fila de filtros, vuelve a cargar la lista.

Cada fila tiene botones: la estrella convierte el libro en [favorito](folders.md#favorites), el lápiz lo abre, **Move to folder** lo mete
en una [carpeta](folders.md), el botón de clonar hace una copia y el botón de la papelera lo elimina. La cabecera tiene **New folder**,
el menú **Manage** (**Organise**, la ventana para [mover y copiar](folders.md#organise) libros y carpetas, **Tag books**,
**Statistics** y el submenú **Mass changes**) e **Import**, que crea un libro nuevo a partir de archivos que ya tienes (consulta [Importar un libro](#importing-a-book)).

<a id="a-book-is-open-in-one-window"></a>

### Un libro se abre en una sola ventana

Un libro solo puede estar abierto en una ventana a la vez, también entre las pestañas del navegador, otros navegadores y el teléfono. Cuando abres un libro que está
abierto en otro sitio, Marginalia indica desde cuándo y ofrece **Open here**: el libro se abre entonces aquí y su ventana del otro sitio
se cierra, explicando el motivo (si allí se está generando una parte, la pregunta lo indica y **Open here** detiene la generación; lo que se haya
escrito hasta ese momento se conserva). **Cancel** lo deja donde está. Cuando inicias sesión y Marginalia abre el libro que tenías abierto la última vez, no le quita el
libro a otra ventana: lo deja cerrado y te dice dónde está. Una ventana de una pestaña que se cerró o de un dispositivo que se apagó
no retiene el libro: **Open here** lo recupera al instante.

<a id="advanced-search"></a>

### Búsqueda avanzada

**Search** (en la cabecera, junto a **Manage**; la lupa de la cabecera en un teléfono) abre una ventana que encuentra libros por más criterios de los que
permite la fila de filtros. Rellena lo que quieras comprobar, deja vacío el resto y pulsa **Search** (o Enter en un campo de texto):

| Campo | Encuentra libros... |
| ----- | -------------- |
| **Name** | cuyo nombre contiene el texto (`*` es un comodín). |
| **Tags to include** | que tienen las etiquetas: *All of the tags* o *Any of the tags*, según elijas junto al campo. |
| **Tags to exclude** | que no tienen las etiquetas: con *Any of the tags* se excluye un libro que tenga al menos una de ellas; con *All of the tags*, solo un libro que las tenga todas. |
| **Created from / to**, **Modified from / to** | creados o modificados por última vez dentro del intervalo; el día de una fecha *to* está incluido. |
| **Number of parts from / to** | con ese número de partes en todas sus ramas (las partes que están en la papelera no cuentan). |
| **Text** | con una parte que contenga todas las palabras del texto. Las palabras, `"phrases"` y `*` funcionan como en [la búsqueda de la historia](story-editor.md#searching-the-story). |
| **Include versions** | desactivado (por defecto): solo se busca en el texto actual de las partes; activado: un libro también aparece cuando las palabras están en una versión anterior de una de sus partes, consulta [Historial de versiones](version-history.md#searching-the-old-text). |
| **Search in all branches** | desactivado (por defecto): el texto solo se busca en la rama en la que está el libro (la historia tal como la ves al abrirlo); activado: en las partes de todas las ramas. |

Un libro tiene que superar todas las comprobaciones que hayas rellenado. Los libros encontrados aparecen debajo con sus etiquetas, con los modificados más recientemente primero;
al hacer clic en el encabezado de una columna se ordenan por ella. El botón de la carpeta abre un libro (en su ventana, por encima de la búsqueda, de modo que al cerrar el
libro vuelves a los resultados). **Clear** vacía los campos.

![La búsqueda avanzada de libros](../../images/book-search-advanced.png)

<a id="cloning-a-book"></a>

### Clonar un libro

El botón de clonar pide el **Name** del libro nuevo (por defecto, el nombre del original con *(Copy)*) y tiene la
casilla **Only current branch**, marcada por defecto. El libro nuevo es un libro independiente que recibe:

![Clonar un libro](../../images/book-clone.png)

- los ajustes del libro (descripción, idioma, prompts, punto de vista, tiempo verbal, estilo, ajustes de copia de seguridad), los datos
  que las extensiones guardan en el libro y las etiquetas;
- el mismo **Model**, **Protocol** y **lorebook**. El lorebook se *enlaza*, no se copia: un cambio en él se refleja en ambos
  libros;
- la historia, con su propia copia de las partes, sus resúmenes e imágenes. Con **Only current branch** solo se copian las partes que van desde
  el principio hasta el final de la [rama activa](branches-and-story-tree.md); sin esa opción se copian todas las
  ramas.

El clon inicia su propio [historial de versiones](version-history.md#backups-copies-and-the-trash) (una versión por parte); el historial del original no se copia.

El clon no está publicado, aunque el original lo esté. El original no cambia. El clon se coloca en la misma
[carpeta](folders.md) que el original.

<a id="tagging-many-books-at-once"></a>

### Etiquetar muchos libros a la vez

**Tag books** (en el menú **Manage** de la cabecera) abre una ventana que pone una etiqueta a muchos libros, o se la quita, sin abrir
cada uno. Elige la etiqueta en **Tag** (o escribe una nueva y pulsa Enter) y la lista mostrará todos los libros con sus etiquetas; los libros que tienen
la etiqueta elegida aparecen primero y la muestran resaltada. Cada fila tiene un botón **+** que aplica la etiqueta a ese libro y un
botón **-** que la quita. Para hacer lo mismo con varios libros, marca sus casillas (la casilla de la cabecera las marca todas)
y usa **Apply the tag to the checked** o **Remove the tag from the checked** en la parte inferior. Un libro en el que está trabajando un agente aparece
atenuado: está bloqueado, así que no se puede marcar ni modificar hasta que la ejecución se pause o se detenga. La misma ventana permite etiquetar
[lorebooks y sus entradas](../lorebooks/lorebooks.md#tagging-many-at-once).

![Etiquetar libros](../../images/multi-tag-books.png)

<a id="changing-the-model-and-protocol-of-many-books"></a>

### Cambiar el modelo y el protocolo de muchos libros

El submenú **Mass changes** del menú **Manage** tiene la opción **Mass Change Model/Protocol**. Abre una ventana que asigna un
**Model** y/o un **Protocol** a muchos libros sin abrir cada uno. Si dejas un cuadro vacío (muestra *Do not replace*), esa
parte de los libros se queda como está: elige solo un modelo para cambiar los modelos y conservar los protocolos. La tabla enumera por nombre los libros de
la [carpeta](folders.md) actual, con el modelo y el protocolo que tienen ahora; **Include subfolders** añade los libros
que hay por debajo de ella. Escribe en el filtro situado bajo **Name** para acotar la lista, marca los
libros que quieras cambiar (la casilla de la cabecera marca todos los libros que se muestran) y pulsa **Replace and exit**. Los libros que el
filtro oculta quedan desmarcados, así que solo se cambia lo que ves. Un libro en el que está trabajando un agente aparece atenuado: está bloqueado, así que no
se puede marcar ni modificar hasta que la ejecución se pause o se detenga.

![Cambiar el modelo y el protocolo de muchos libros](../../images/mass-change-model-protocol.png)

La opción **Mass Change Language** del mismo menú funciona igual con el **Language** de los libros: elige el idioma,
filtra y marca los libros, y pulsa **Replace and exit**. La tabla muestra el idioma que tiene cada libro ahora, incluido lo que hereda
de sus carpetas (consulta [Idioma](folders.md#language)).

![Cambiar el idioma de muchos libros](../../images/mass-change-language.png)

La opción **Mass Change Only in the Extended API** configura la casilla [Solo en la API ampliada](#the-about-tab) en muchos libros: márcala
para que los libros no aparezcan en la lista de libros de la [API HTTP](../account.md#api-keys), o desmárcala para que vuelvan a aparecer; después filtra y
marca los libros y pulsa **Replace and exit**. La tabla muestra el ajuste que tiene cada libro ahora.

<a id="renaming-many-books"></a>

### Cambiar el nombre de muchos libros

La opción **Mass Rename** cambia de una vez el nombre de los libros marcados. Elige cómo:

| Modo | Qué hace |
|---|---|
| **Add prefix** | Pone el **Text to add** delante del nombre. |
| **Add postfix** | Pone el **Text to add** detrás del nombre. |
| **Find and replace** | Sustituye cada aparición de **Find** en el nombre por **Replace with** (si está vacío, la elimina). El texto se toma tal cual, no como un patrón; **Case sensitive** está desactivado por defecto. |
| **Number the books** | Numera los libros: **Name pattern** es el nuevo nombre, con `{name}` para el nombre actual y `{n}` para el número, por ejemplo `{name} {n}`, `{n}. {name}` o `Chapter {n}`. El primer libro marcado recibe el número de **Start at**, cada uno de los siguientes suma el valor de **Step**, y **Digits** rellena el número con ceros (`007`). |

![Numerar los libros de todas las carpetas](../../images/mass-rename.png)

La columna **New name** muestra mientras escribes lo que recibiría cada libro marcado, así que revísala antes de pulsar **Rename**. La
numeración cuenta los libros marcados en el orden de la lista (por nombre). Se eliminan los espacios al principio y al final del nuevo
nombre. No se cambia ningún nombre, y la ventana permanece abierta, cuando falta un texto, cuando el patrón no tiene `{n}`, cuando ningún nombre
cambiaría o cuando algún nombre quedaría vacío. El filtrado, **Include subfolders** y los libros bloqueados funcionan como en los demás cambios
masivos.

**Tag books** y la opción **Tag folders** actúan del mismo modo sobre los libros, o sobre las carpetas, de la carpeta actual.
<a id="creating-a-book"></a>

## Crear un libro

1. Haz clic en **Add Book**.
2. Escribe el nombre y confirma.

El libro nuevo se guarda en la [carpeta](folders.md) que muestra la lista, igual que los libros que importes. Se abre de inmediato. Empieza con tu **Default Model** y tu **Default Protocol** de la pestaña *Settings*
(consulta [Cuenta y ajustes](../account.md)), si los has definido; si no, selecciónalos en la pestaña *About* antes de
generar.

<a id="importing-a-book"></a>

### Importar un libro

**Import**, en la cabecera de la lista (el botón de archivo en un teléfono), abre una única ventana para todo aquello a partir de lo cual se puede crear un libro nuevo.
Elige el **Source**; el texto, los archivos admitidos y las opciones bajo el nombre dependen de él:

| Source | Qué se sube | Opciones |
|---|---|---|
| **Import from archive** | un `.zip` de archivos `.md`, una parte por cada archivo, consulta [Importar en el libro](story-editor.md#importing-into-the-book) | ninguna |
| **Import from SillyTavern** | uno o varios chats `.jsonl`, consulta [más abajo](#importing-from-sillytavern) | unir los mensajes del usuario y del asistente |
| **Import from LM Studio** | una o varias conversaciones, consulta [más abajo](#importing-from-lm-studio) | unir los mensajes del usuario y del asistente |
| **Import from a document** | un manuscrito en un solo archivo (Word, LibreOffice, RTF, Markdown, texto sin formato, EPUB), consulta [más abajo](#importing-a-finished-manuscript) | palabras por parte, nivel de título de los capítulos |
| **Import from an Obsidian vault** | el `.zip` de una bóveda, consulta [más abajo](#from-an-obsidian-vault-or-a-scrivener-project) | las mismas |
| **Import from a Scrivener project** | el `.zip` de un proyecto `.scriv`, consulta [más abajo](#from-an-obsidian-vault-or-a-scrivener-project) | las mismas |

Sube el archivo, ponle un nombre al libro (se rellena a partir del archivo, del título de un documento o del personaje de un chat; el libro se
llama *New book* si lo dejas vacío) y haz clic en **Import**. Una ventana de progreso con **Stop** muestra las partes que se van guardando;
si la detienes, se conserva lo que ya se había guardado. Un archivo que el origen no puede leer se rechaza con un aviso, y los demás archivos subidos se mantienen.

La misma ventana, abierta desde el menú de ajustes (⚙) de un libro, añade las partes a ese libro en el lugar que elijas, consulta
[Importar en el libro](story-editor.md#importing-into-the-book).

![Los orígenes de la ventana de importación](../../images/import-source.png)

![Importación de un zip de archivos de texto como libro nuevo](../../images/archive-upload.png)

<a id="importing-a-finished-manuscript"></a>

### Importar un manuscrito terminado

Para un borrador que ya existe, elige **Import from a document** y sube el archivo: un `.docx` (Word), `.odt` (LibreOffice,
OpenOffice), `.rtf` (texto enriquecido, de WordPad, TextEdit y cualquier otro programa), `.md` (un archivo Markdown), `.txt` (texto sin formato) o `.epub` (un libro electrónico). El texto se convierte en las partes de un libro nuevo, todo él marcado como escrito por ti (la importación no cuenta como escritura en las
[estadísticas](statistics.md) y el historial de una parte dice *Import from a document*).

- **Capítulos.** Un párrafo con un estilo *Heading* (un título `#` en un archivo Markdown) empieza un capítulo, y cada capítulo comienza con su título (el
  primer título de una parte es el título de su capítulo, como en la [exportación](export.md)). **Chapters start at heading level** indica qué títulos
  son esos: el nivel que elijas y los que están por encima (al principio se elige el nivel más alto que tenga el documento); los títulos
  más profundos se quedan en el texto como títulos menores. Un documento sin títulos es un solo capítulo. El *Title* del documento no se
  importa como texto, sino que da nombre al libro (en un archivo Markdown, el `title:` de una cabecera al principio, o un único título `#` delante de
  los capítulos `##`). Un archivo de texto sin formato no tiene títulos, así que una línea independiente que diga `Chapter 12`, `Part IV: The Return`,
  `Book two` o `Prologue` (también `Epilogue`, `Interlude`, `Preface`, `Foreword`, `Afterword`) empieza un capítulo; en ese caso no hace falta
  elegir el nivel de título.
- **Words per part.** El texto se corta entre párrafos en partes de aproximadamente este número de palabras (1000 al principio), en el límite de párrafo
  más cercano a esa cifra. Una parte nunca contiene el final de un capítulo y el principio del siguiente, y un capítulo no se corta
  sin motivo: lo que sobraría al final de un capítulo, cuando es menos de la mitad de la cifra, se queda con la parte anterior,
  de modo que un capítulo de hasta una vez y media la cifra es una sola parte. Un párrafo más largo que la cifra no se corta.
- Una línea bajo el nombre indica cuántos capítulos, palabras y partes creará la importación; cambia a medida que cambias las opciones.
- **Párrafos de un archivo de texto.** Las líneas en blanco separan los párrafos y las líneas de un párrafo se unen (el texto ajustado a una
  columna se convierte en un solo párrafo); un archivo sin líneas en blanco tiene un párrafo en cada línea. Un archivo Markdown se conserva tal como está
  escrito, cortado en las líneas en blanco, los títulos y los bloques de código; también se lee el texto en Windows-1252 en lugar de UTF-8.
- **Formato.** La cursiva y la negrita se conservan (como `*italic*`, `**bold**` de Markdown); el resto del formato (fuentes, tamaños,
  alineación), las imágenes, los encabezados y pies de página, las notas al pie, los comentarios y el texto eliminado del control de cambios no se importan. Las tablas se
  leen celda por celda.

![Importación de un documento de Word, cortado en partes de unas 500 palabras](../../images/document-import.png)

Un archivo `.doc` antiguo tiene que guardarse antes como `.docx`, `.odt` o `.rtf`.

**Un EPUB** se lee página por página en su orden de lectura. Los títulos de las páginas (de `h1` a `h6`) son los capítulos; una página sin
título que aparezca nombrada en el índice del libro electrónico recibe ese nombre como título. La cubierta, el índice, las notas al pie y
las lecturas del texto ruby se omiten, y el título del libro electrónico da nombre al libro. No se puede leer un libro protegido por DRM.

<a id="from-an-obsidian-vault-or-a-scrivener-project"></a>

#### Desde una bóveda de Obsidian o un proyecto de Scrivener

Ambos son carpetas, así que primero comprime la carpeta en un zip (en un Mac, **Compress** en el Finder; el `.scriv` de Scrivener también es una carpeta) y sube el `.zip`. Las opciones son las
mismas que para un documento.

- **Bóveda de Obsidian.** Cada nota (`.md`) es un capítulo que lleva el nombre de la nota (o el `title:` de su cabecera), en el orden de las rutas y con los números
  contados como números (`Chapter 2` antes que `Chapter 10`). Una carpeta es una parte situada por encima de sus notas, y los títulos dentro de una nota quedan por debajo del
  título de la propia nota. Los enlaces `[[Note|text]]` se convierten en su texto; las inserciones (`[[file]]` precedido de `!`), los comentarios `%%...%%`, los identificadores de bloque y el marcador de un aviso destacado (callout) se eliminan; un
  resaltado `==text==` queda como texto normal. Las carpetas ocultas (`.obsidian`, `.trash`), los archivos adjuntos y las notas sin texto se omiten. Si la
  bóveda contiene notas que no forman parte de la historia, bórralas antes de comprimirla.
- **Proyecto de Scrivener.** Se importa el manuscrito (la carpeta *Draft* del archivador, en Scrivener 2 y 3), no la investigación, la papelera ni los documentos
  que no están marcados como *included in compile*. Una carpeta, o un documento que tiene documentos debajo, es un título (su profundidad en el archivador es su
  nivel, y su nombre, el texto); los documentos que son todo lo que contiene una carpeta son sus escenas, una tras otra con un separador de escena
  entre ellas (sus títulos no se usan). Un documento situado directamente en el manuscrito o en una carpeta de otras carpetas es un capítulo con su título. El
  nombre del proyecto da nombre al libro.

Sea cual sea el origen, el libro nuevo se abre cuando termina la importación (también si la detuviste), y la ventana [**Import finished**](story-editor.md#after-an-import) ofrece escribir
los resúmenes de las partes y dejar que un agente tome las notas para el lorebook.

<a id="importing-from-sillytavern"></a>

### Importar desde SillyTavern

Para continuar un juego de rol o una historia que empezaste en [SillyTavern](https://github.com/SillyTavern/SillyTavern), usa
**Import → Import from SillyTavern**. En SillyTavern, exporta el chat
(*Manage chat files*, o toma los archivos `.jsonl` de `data/<user>/chats/<character>/`) y después:

1. Sube **uno o varios** chats `.jsonl`. Un archivo que no sea un chat de SillyTavern se rechaza, y los demás se mantienen.
2. Ponle un nombre al libro (se rellena a partir del personaje del primer chat).
3. Marca **Merge user and assistant messages into one part** si quieres una parte por turno: el mensaje del usuario
   (varios mensajes seguidos se unen con una línea vacía) pasa a ser las *instructions* de la parte, y la respuesta que le sigue,
   su texto. Sin esta opción, cada mensaje es una parte independiente, con su texto como texto de la parte, de modo que el libro se lee como
   se leía el chat.
4. Haz clic en **Import**. Una ventana de progreso con **Stop** muestra las partes que se van guardando; si la detienes, se conserva lo que ya se había guardado.

![Importación de un chat de SillyTavern](../../images/sillytavern-import.png)

SillyTavern copia el chat cuando creas una *branch* o un *checkpoint*, así que los chats de una misma historia comparten su
comienzo. Súbelos juntos y Marginalia encontrará los mensajes comunes y los guardará una sola vez: los chats se convierten en las
ramas de un mismo árbol, que puedes recorrer en la [vista de árbol](story-editor.md). Los *swipes* (respuestas alternativas) de un mensaje se convierten en partes hermanas, y el libro se abre al final del chat que se escribió en último lugar (según la fecha de su
último mensaje). Los chats que no empiezan con el mismo mensaje se convierten en primeras partes separadas. Los mensajes ocultos (del sistema) se
omiten, igual que los swipes vacíos. El razonamiento y el nombre del modelo de una respuesta se conservan con la parte.

<a id="importing-from-lm-studio"></a>

### Importar desde LM Studio

Para continuar una conversación que tuviste en [LM Studio](https://lmstudio.ai), usa **Import → Import from LM Studio**.
LM Studio guarda cada conversación en un archivo `<number>.conversation.json` en la carpeta `.lmstudio/conversations` de tu carpeta personal (en Windows,
`%USERPROFILE%\.lmstudio\conversations`). Funciona igual que [Importar desde SillyTavern](#importing-from-sillytavern):

1. Sube **una o varias** conversaciones. Un archivo que no sea una conversación de LM Studio se rechaza, y los demás se mantienen.
2. Ponle un nombre al libro (se rellena con el nombre de la conversación, o con el nombre del archivo si no tiene ninguno).
3. Marca **Merge user and assistant messages into one part** para tener una parte por turno (tu mensaje son las *instructions* de la parte), o déjala
   sin marcar para que cada mensaje sea una parte independiente.
4. Haz clic en **Import**.

![La ventana de importación desde LM Studio con una conversación subida](../../images/lmstudio-import.png)

Las versiones de un mensaje que conserva LM Studio (las respuestas que regeneraste, el texto que editaste) se convierten en partes hermanas, y el libro se abre en la versión que se
estaba mostrando; las conversaciones que comparten su comienzo se unen en un mismo árbol. El proceso de pensamiento de un modelo de razonamiento se conserva
como el razonamiento de la parte, junto con el nombre del modelo. El prompt de sistema de la conversación, las llamadas a herramientas y los archivos adjuntos no se
importan.

Para empezar un libro a partir de un archivo de copia de seguridad, usa **Import Backup as New Book** en la pestaña *Settings*, consulta
[Copias de seguridad de libros](backups.md#importing-a-backup-as-a-new-book).
<a id="the-about-tab"></a>

## La pestaña About

![La pestaña About de un libro](../../images/book-about.png)

| Campo | |
|---|---|
| **Name** | El nombre del libro. |
| **Tags** | Etiquetas para ordenar tus libros y para la activación de [lorebooks](../lorebooks/entries.md). Escribe para elegir una etiqueta existente o crear una nueva. |
| **Description** | De qué trata el libro. Está disponible para las plantillas de prompts como la descripción del libro. |
| **Language** | El idioma en el que está escrito el libro. Se usa para la separación automática en sílabas del texto en el estilo de lectura de libro y en el [visor](publishing.md); no cambia lo que escribe el modelo. Vacío significa *heredar*: el idioma de la [carpeta](folders.md#language) más cercana por encima del libro que defina uno y, si no, inglés; la casilla muestra entonces cuál es y de dónde viene. |
| **Model** | El [proveedor de inferencia](../inference-providers.md) que escribe este libro. |
| **Protocols** | El [protocolo](../protocols.md) con los ajustes de generación. |
| **Versions kept per part** | Cuántas versiones anteriores del texto de una parte conserva el [historial](version-history.md). Vacío significa *heredar*: el número en gris de la casilla es el límite que se aplica y la línea de debajo indica qué carpeta, tus ajustes o el administrador lo establece. **0** no conserva ningún historial. |
| **Published** | Permite que otros usuarios lean el libro, consulta [Publicación y visor](publishing.md). Una vez marcada, el enlace de lectura del libro (`<address of Marginalia>/view/<book ID>`) aparece debajo de la casilla; cópialo y envíalo a los lectores. |
| **Show the images to readers** | Marcada de forma predeterminada. Los lectores de un libro publicado ven las imágenes de sus partes; desmárcala para mostrarles solo el texto. Tú siempre ves tus propias imágenes. |
| **Only in the extended API** | Desmarcada de forma predeterminada. Los programas que usan la [API HTTP](../account.md#api-keys) ven el libro en su lista de libros solo cuando piden todos los libros; aun así pueden trabajar con él mediante su uuid. Sirve para libros que un script no debería tomar de forma predeterminada, como borradores o libros archivados. |

Los cambios se guardan a medida que escribes.

Debajo hay recuentos de solo lectura:

| | |
|---|---|
| **Total Word Count**, **Total Token Count** | Todas las partes del libro, en todas las ramas. |
| **Active Branch Word Count**, **Active Branch Token Count** | Solo las partes de la [rama activa](branches-and-story-tree.md). |
| **Authorship of the branch** | Pulsa **Calculate**: qué porcentaje de las palabras de la rama activa escribiste tú y qué porcentaje generó un modelo, además del número de palabras. Se calcula a partir del [historial de versiones](version-history.md) de cada parte, así que tarda un rato en un libro largo, y una parte con el historial desactivado se compara con el texto que el modelo generó primero. Consulta [Resaltado del texto generado](story-editor.md#highlighting-generated-text). |

Un libro necesita un modelo y un protocolo para generar. Sin ellos, la generación se detiene con *Book is missing model.* o
*Book is missing protocol.*

<a id="deleting-a-book"></a>

## Eliminar un libro

Haz clic en el botón de la papelera en la lista de libros y confirma. El libro desaparece de tu lista.

Un libro no se elimina mientras algo trabaja en él: una parte que se está generando, un lote de resúmenes, una traducción, una ventana de reescritura o de anotaciones, o el libro abierto en otra ventana. En ese caso, Marginalia indica qué lo impide (*This is in use: ...*); espera a que termine o
detenlo, y vuelve a eliminar. Lo mismo ocurre al restaurar una [copia de seguridad](backups.md) en el libro mientras otra ventana o una ejecución trabaja en él.

Los libros eliminados no se borran de la base de datos de inmediato. Hasta que un administrador los borre, con todas sus partes,
mediante [Limpieza](../administration/cleanup.md), puedes recuperar el libro desde la pestaña [Papelera](../trash.md). Hasta entonces, los datos siguen estando en las
[copias de seguridad de la base de datos](../administration/database-backups.md). Las [copias de seguridad](backups.md) propias del libro son archivos y se quedan
donde están.
