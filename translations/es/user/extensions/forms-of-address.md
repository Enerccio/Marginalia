---
label: Tratamientos
order: 33
---

# Tratamientos

Cómo se llaman entre sí los personajes de un libro: nombre de pila, apellido, un apodo, *Profesor*, *Sensei*, *-san*. Lo rellenas
una sola vez, para cada pareja de personajes, y el modelo lo recibe en cada generación, de modo que un personaje no diga *Tom* en un capítulo
y *señor Hale* en el siguiente.

<a id="the-forms-of-address-tab"></a>

## La pestaña Tratamientos

La barra lateral izquierda del [editor de historias](../books/story-editor.md) incorpora una pestaña **Tratamientos** junto a *Esquema*. Los cambios
se guardan en el libro a medida que los haces y los usa la siguiente generación.

![La pestaña Tratamientos](../../images/plugin-formsofaddress.png)

1. Añade los personajes: **Importar personajes** ofrece los del [Character Tracker](character-tracker.md) y las entradas de los
   [lorebooks](../lorebooks/index.md) del libro, y tú marcas los que quieras. **Añadir personaje** añade uno por su nombre.
2. Rellena la matriz. Una **fila** es el personaje que habla y una **columna**, aquel a quien se dirige, así que las dos direcciones de una
   pareja son dos campos: Mizuki dice *Hájek-san*, Tomáš dice *Mizuki*.

Escribe en un campo lo que dice quien habla. Las distintas formas se separan con comas y puedes añadir cuándo se usa cada una:
`Captain, in private Rin`. Mientras escribes, el campo te sugiere cómo llaman los demás a ese personaje y las partes del nombre. Deja un
campo vacío cuando no importe: solo se envían al modelo los campos rellenos.

Al hacer clic en un nombre puedes cambiar el nombre del personaje (las formas se conservan) o eliminarlo con todas sus formas.

!!!
Un doble clic en la pestaña la muestra sola en todo el editor, lo que ayuda cuando el reparto es grande. Otro doble clic vuelve a mostrar la historia.
!!!

<a id="importing-characters"></a>

## Importar personajes

![Importar personajes](../../images/plugin-formsofaddress-import.png)

Un lorebook también tiene lugares y cosas, así que al principio no hay nada marcado; la descripción emergente de un nombre muestra el texto de su entrada. La
importación copia solo los nombres. Los personajes que ya están en la matriz no se ofrecen, así que puedes volver a importar cuando el libro tenga
otros nuevos.

<a id="where-it-goes-in-the-prompt"></a>

## Dónde va en el prompt

| Campo | |
|---|---|
| **Insertar en el prompt** | Activa o desactiva la inserción sin eliminar las formas. |
| **Profundidad de inserción** | Dónde van las formas, contando en mensajes desde el final del prompt: `0` - después de las instrucciones del turno (el último mensaje de todos), `1` - justo antes de ellas, `2` - antes de la última parte de la historia, y así sucesivamente. Una profundidad grande las coloca justo después del prompt de sistema. |
| **Rol** | Si se envían como un mensaje de *Sistema*, de *Usuario* o de *Asistente*. |

Debajo de los campos hay una estimación del tamaño en tokens, que se restan del espacio disponible para la historia. Se envían todas las parejas rellenas,
así que una matriz grande ocupa más.

<a id="the-forms-as-a-macro"></a>

## Las formas como macro

En lugar de la inserción automática, puedes colocar las formas tú mismo con una [macro](../templates/macros.md#commands), en la plantilla
maestra, el prompt de usuario o una entrada de lorebook:

| Macro | Resultado |
|---|---|
| {%{`{{command::forms-of-address}}`}%} | Las formas de todos los personajes. |
| {%{`{{command::forms-of-address::{{presentCharacters}}}}`}%} | Solo las que se dan entre los **Personajes presentes** del turno. También puedes escribir nombres, separados por comas. |

Basta con una parte de un nombre: *Rin* encuentra a *Rin Kobayashi*. La macro funciona tanto si **Insertar en el prompt** está activado como si no, así que desactívalo
cuando uses la macro o el modelo recibirá las formas dos veces.

Los [agentes](../agents.md) pueden leer las formas con el mismo comando, `forms-of-address`.

<a id="storage"></a>

## Almacenamiento

Las formas se guardan con el libro, así que forman parte de las [copias de seguridad de libros](../books/backups.md) y de las copias.
