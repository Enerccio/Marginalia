---
label: Notas
order: 950
icon: note
---

# Notas

Tus notas son una pequeña wiki propia: páginas con un título, etiquetas y texto en Markdown, enlazadas entre sí como las páginas de
Wikipedia. Las **notas globales** son tuyas, no pertenecen a ningún libro, y se pueden abrir desde cualquier parte de la aplicación. Un libro también
puede tener páginas propias (la extensión [Story Notes](extensions/story-notes.md) las muestra en el editor de la historia); unas y otras se
consultan y se escriben del mismo modo, y un enlace puede llevar de unas a otras.

<a id="opening-the-global-notes"></a>

## Abrir las notas globales

El botón redondo con la nota adhesiva abre tus notas globales junto a lo que estés haciendo: la lista de libros, el editor de la
historia, un cuadro de ajustes. La página y sus cuadros de diálogo les hacen sitio, de modo que puedes leer una nota y escribir al mismo tiempo.
El mismo botón las vuelve a cerrar. Arrastra el borde de las notas para hacerlas más anchas o más estrechas; el ancho se recuerda en
tu navegador. En un teléfono las notas suben desde la parte inferior de la pantalla, y el botón se oculta mientras el panel con las pestañas está abierto.

La primera vez que las abres ves la **Página principal**, que se crea vacía para ti: un buen lugar para poner enlaces a las páginas
que más usas.

<a id="reading-and-browsing"></a>

## Leer y explorar

Una página se muestra tal como la leerías: su título, sus etiquetas y su texto. Cada `[[link]]` del texto se puede pulsar y abre
la página que nombra; un enlace a una página que todavía no existe abre un marcador de posición con **Crear**, que inicia esa página.
Debajo del texto aparecen las páginas que **enlazan aquí**.

Los botones situados junto a las pestañas permiten volver **atrás** a la página de la que vienes, ir a la **página principal** y empezar una **página nueva**.

| Pestaña | |
|---|---|
| **Leer** | La página tal como se ha descrito más arriba. |
| **Editar** | El título, las etiquetas (separadas por comas), el texto en Markdown y *Visible para los asistentes*. **Guardar** lo almacena, **Cancelar** vuelve a la lectura, **Eliminar la página** la borra (la página principal no se puede eliminar). Si sales de una página modificada, se te pregunta antes de descartar los cambios. |
| **Todas las páginas** | Todas las páginas de estas notas por título, con la primera línea del texto y las etiquetas; se cargan más a medida que te desplazas. Pulsa una para leerla. |
| **Buscar** | Busca en los títulos, las etiquetas y el texto de **todas** tus páginas, las globales y las de cada libro; un resultado de otro lugar indica dónde está. Todas las palabras de la consulta deben aparecer en la página; `"two words"` busca las palabras juntas y `drag*` busca palabras que empiezan por *drag*. |

Un título es único entre las páginas de las mismas notas (las mayúsculas y minúsculas no importan) y no puede contener corchetes, una barra vertical (`|`) ni un
salto de línea: un enlace no podría nombrarlo. Al cambiar el nombre de una página, se actualizan los enlaces que apuntan a ella en tus otras páginas.

<a id="links"></a>

## Enlaces

| Escrito | Lleva a |
|---|---|
| `[[Title]]` | La página *Title* de las mismas notas (las globales, o las del mismo libro). |
| `[[Title\|other words]]` | La misma página, mostrando *other words*. |
| `[[global:Title]]` | La página *Title* de tus notas globales, desde las notas de un libro. |
| `[[<book uuid>:Title]]` | La página *Title* de las notas de un libro. |

**Imágenes.** En Editar, **Añadir imagen** sube una imagen a la página (o suéltala allí). Las imágenes de la página aparecen listadas debajo de su
texto: pulsa una para insertarla en el texto donde esté el cursor (como `![name](resource:…)`), y la cruz la quita de la página
al guardar. El botón de copiar copia la imagen al portapapeles, para pegarla en otro programa (los navegadores solo lo permiten en
una página servida por HTTPS o desde tu propio ordenador). Una imagen que el texto sigue mostrando se conserva. Las imágenes acompañan al libro cuando se copia o se hace una copia de seguridad.

No tienes que recordar títulos ni identificadores: mientras escribes `[[` en el texto, una lista debajo sugiere lo que encaja con lo que
has escrito hasta ese momento: las páginas de estas notas, tus **notas globales** y tus **libros** (con las carpetas en las que están). Pulsa uno,
o elígelo con las teclas de flecha y Enter. Una página completa el enlace. Las notas globales o un libro añaden su prefijo
(`global:`, el uuid del libro), y entonces la lista muestra sus páginas. Esc oculta la lista hasta que sigas escribiendo.

Una página de otro libro o de las notas globales se abre en el mismo lugar, con una línea que indica de quién es la página.

<a id="where-they-are-kept"></a>

## Dónde se guardan

Las páginas se almacenan en la base de datos junto con tu cuenta; otros usuarios nunca las ven. Las páginas de un libro están en sus
[copias de seguridad](books/backups.md) y en sus copias, y vuelven con ellas; se eliminan definitivamente cuando el libro se elimina de forma definitiva.
Las notas globales se guardan con el resto de tus datos en las copias de seguridad de la base de datos del administrador.
