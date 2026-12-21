---
label: Notas
order: 950
icon: note
---

# Notas

Tus notas son un pequeño wiki propio: páginas con título, etiquetas y texto en Markdown, enlazadas entre sí como las páginas de
Wikipedia. Las **notas globales** te pertenecen a ti, no a un libro, y se pueden abrir desde cualquier lugar de la aplicación. Un libro
también puede tener páginas propias (la extensión [Notas de la historia](extensions/story-notes.md) las muestra en el editor de la historia); ambas
se consultan y se escriben de la misma manera, y un enlace puede llevar de unas a otras.

<a id="opening-the-global-notes"></a>

## Abrir las notas globales

El botón redondo con la nota adhesiva abre tus notas globales junto a lo que estés haciendo: la lista de libros, el editor de la
historia, un cuadro de ajustes. La página y sus diálogos se hacen a un lado para dejarles espacio, así que puedes leer una nota
y escribir al mismo tiempo. El mismo botón vuelve a cerrarlas. Arrastra el borde de las notas para hacerlas más anchas o más
estrechas; el ancho se recuerda en tu navegador. En un teléfono, las notas suben desde la parte inferior de la pantalla.

La primera vez que las abres ves la **Página principal**, que se crea vacía para ti: un buen lugar para enlaces a las páginas
que más usas.

<a id="reading-and-browsing"></a>

## Leer y navegar

Una página se muestra como se lee: su título, sus etiquetas y su texto. Cada `[[link]]` del texto se puede pulsar y abre la página
que nombra; un enlace a una página que todavía no existe abre un marcador con **Crear**, que inicia esa página. Debajo del texto
están las páginas que **enlazan aquí**.

Los botones junto a las pestañas vuelven **atrás** a la página de donde venías, van a la **página principal** y crean una
**página nueva**.

| Pestaña | |
|---|---|
| **Leer** | La página tal como se ha descrito arriba. |
| **Editar** | El título, las etiquetas (separadas por comas), el texto en Markdown y *Visible para los asistentes*. **Guardar** lo almacena, **Cancelar** vuelve a la lectura, **Eliminar la página** la borra (la página principal no se puede eliminar). Al salir de una página con cambios, se pregunta antes de descartarlos. |
| **Todas las páginas** | Todas las páginas de estas notas por título, con la primera línea del texto y las etiquetas; se cargan más al desplazarte. Pulsa una para leerla. |
| **Buscar** | Busca en los títulos, las etiquetas y el texto de **todas** tus páginas, las globales y las de cada libro; un resultado de otro lugar indica dónde está. Las palabras de la búsqueda deben estar todas en una página; `"two words"` busca las palabras juntas y `drag*` busca las palabras que empiezan por *arras*. |

Un título es único entre las páginas de las mismas notas (no importan las mayúsculas) y no puede contener corchetes, una barra
(`|`) ni un salto de línea: un enlace no podría nombrarla. Al cambiar el nombre de una página, se cambian los enlaces a ella
en tus otras páginas.

<a id="links"></a>

## Enlaces

| Escrito | Lleva a |
|---|---|
| `[[Title]]` | La página *Título* de las mismas notas (las globales, o las del mismo libro). |
| `[[Title\|other words]]` | La misma página, mostrando *otras palabras*. |
| `[[global:Title]]` | La página *Título* de tus notas globales, desde las notas de un libro. |
| `[[<book uuid>:Title]]` | La página *Título* de las notas de un libro. |

**Imágenes.** En Editar, **Añadir imagen** sube una imagen a la página (o puedes soltarla allí). Las imágenes de la página aparecen
listadas debajo de su texto: pulsa una para colocarla en el texto donde esté el cursor (como `![name](resource:…)`), y la cruz la quita de la
página al guardar. El botón de copiar envía la imagen al portapapeles, para pegarla en otro programa (los navegadores lo permiten
solo en una página servida por HTTPS o desde tu propio ordenador). Una imagen que el texto todavía muestra se conserva. Las imágenes
viajan con el libro cuando se copia o se hace una copia de seguridad.

No tienes que recordar títulos ni identificadores: mientras escribes `[[` en el texto, debajo aparece una lista que sugiere lo que
encaja con lo escrito hasta ese momento: las páginas de estas notas, tus **notas globales** y tus **libros** (con las carpetas en
las que están). Pulsa una, o elígela con las flechas del teclado y Enter. Una página completa el enlace. Las notas globales o un libro
pueden poner su prefijo (`global:`, el uuid del libro), y entonces la lista muestra sus páginas. Escape oculta la lista hasta que vuelvas a escribir.

Una página de otro libro o de las notas globales se abre en el mismo lugar, con una línea que indica de quién es la página.

<a id="where-they-are-kept"></a>

## Dónde se guardan

Las páginas se almacenan en la base de datos junto con tu cuenta; los demás usuarios nunca las ven. Las páginas de un libro están en
sus [copias de seguridad](books/backups.md) y copias y regresan con ellas; se eliminan de forma definitiva cuando el libro se elimina de forma definitiva.
Las notas globales se guardan junto con el resto de tus datos en las copias de seguridad de la base de datos del administrador.
