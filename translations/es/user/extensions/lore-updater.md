---
label: Lore Updater
order: 31
---

# Lore Updater

Las entradas del lorebook describen el mundo tal como era cuando las escribiste. Cuando la historia lo cambia (muere el rey, cae la ciudad, un secreto se hace público), la entrada queda desactualizada, pero modificarla cambiaría todos los demás libros que usan el mismo lorebook. El Lore Updater mantiene en su lugar **versiones** de una entrada dentro de un solo libro: los turnos del libro usan la versión vigente en su punto de la historia, y la entrada en sí queda como está hasta que decidas escribir una versión en ella.

<a id="how-versions-hold"></a>

## Cómo rigen las versiones

Una versión pertenece a la parte después de la cual rige. Un turno usa la versión más reciente de la última parte anterior a él, de modo que una versión creada en la parte 12 se usa a partir de la parte 13, y un turno escrito después de la parte 8 sigue usando el texto más antiguo. Una versión también puede regir desde el comienzo del libro.

Las versiones siguen las [ramas](../books/branches-and-story-tree.md) de la historia: una versión creada en una parte de otra rama o de otro swipe se conserva, pero solo rige mientras esa parte esté en la rama activa. Una regeneración o un swipe usa las versiones de las partes anteriores a la parte que reemplaza. Una entrada sin versión usa su propio texto.

Solo el texto de la entrada tiene versiones. Que una entrada se use o no (su filtro, sus etiquetas, el rango de partes) sigue dependiendo de la configuración propia de la entrada, y una búsqueda en el contenido de las entradas usadas para encontrar otras entradas lee el texto propio de la entrada.

<a id="in-the-lore-tab-of-the-book"></a>

## En la pestaña Lore del libro

La [pestaña Lore](../lorebooks/entries.md#entry-details) de un libro muestra, encima del texto de una entrada abierta, si el libro mantiene versiones de ella:

- En una entrada con versiones, el campo de texto muestra la versión vigente al final de la rama activa. Modificarlo cambia la versión del libro, no la entrada: el cambio se convierte en una versión de la última parte de la rama (o modifica la versión que esa parte ya tiene). **Edit the entry itself** pasa el campo al texto propio de la entrada, que usan todos los libros; **Edit the book's version** vuelve a la versión del libro.
- En cualquier otra entrada, **Keep versions in this book** empieza a mantener versiones de ella. Mientras no cambies su texto en este libro, los turnos siguen usando el texto propio de la entrada.

La página Lorebooks del espacio de trabajo siempre edita las entradas en sí.

<a id="the-lore-updates-tab"></a>

## La pestaña Lore updates

La barra lateral izquierda del [editor de historias](../books/story-editor.md) incorpora una pestaña **Lore updates** (en el cajón de la historia en un teléfono). Enumera las entradas de las que el libro mantiene versiones. Al abrir una, muestra el texto propio de la entrada y sus versiones en la rama activa, la más reciente primero; la que usan los turnos ahora aparece en negrita. Cada versión indica su parte, si la escribiste tú o el modelo, y el motivo del modelo.

| Botón | |
|---|---|
| **Show** | El texto completo de la versión (o de la entrada). |
| **Difference from the previous version** | Qué cambió respecto de la versión anterior en esta rama (o del texto propio de la entrada, en el caso de la primera), palabra por palabra. |
| **Difference from the entry's own text** | Qué cambió respecto de la entrada en sí. |
| **Edit** | Modifica el texto de la versión. |
| **Write into the entry** | Convierte la versión en el texto propio de la entrada, para todos los libros que la usan; este libro deja de mantener versiones de ella. Con la extensión [Lorebook VCS](lorebook-vcs.md) instalada, el texto anterior se conserva en el historial de la entrada. |
| **Delete** | Elimina la versión. |
| **New version here** | Una versión nueva que rige después de la última parte de la rama activa, a partir del texto vigente ahora. |
| **Stop keeping versions** | Elimina las versiones de la entrada en este libro; los turnos vuelven a usar el texto propio de la entrada. |

Las versiones creadas en otras ramas están en **On other branches**. El cuadro de la parte superior de la pestaña permite elegir una entrada del lorebook del libro (y de sus sublorebooks) de la cual mantener versiones.

<a id="reading-the-story"></a>

## Leer la historia

**Read the story** hace que un modelo lea las partes que aún no ha leído, junto con las entradas del lorebook que esas partes usaron, y proponga nuevas versiones de las entradas que la historia cambió. Escribe el texto nuevo completo de una entrada con el estilo propio de la entrada y conserva lo que sigue siendo cierto; las escenas que no cambian nada de forma duradera (la ropa, el estado de ánimo, dónde está parado alguien) no modifican ninguna entrada. La pestaña muestra cuántas partes de la rama activa se han leído y la respuesta mientras se escribe; **Stop** la cancela.

Las propuestas se abren para su revisión: cada una muestra la diferencia respecto del texto que regía antes, el motivo del modelo y la parte. Puedes editar un texto antes de aplicarlo y desmarcar lo que no quieras. **Apply** guarda los textos marcados como versiones de sus partes. Las partes cuentan como leídas en cualquier caso, así que la lectura siguiente continúa después de ellas; cuando la historia es larga, una lectura abarca tantas partes como el modelo pueda leer a la vez, y la pestaña indica cuántas quedan.

Solo se leen las entradas que usaron las generaciones de las partes: las partes que escribiste tú mismo, o las escritas antes de que el libro registrara su uso del lorebook, no aportan ninguna entrada.

**Settings** en la pestaña permite elegir el modelo y el protocolo de la lectura (vacío: los del propio libro) e incluye **Read from the start**, que hace que la siguiente lectura vuelva a empezar por la primera parte. Las instrucciones que sigue el modelo son el **Lore update prompt** de los ajustes de extensiones de un libro o de una [carpeta](../books/folders.md#where-the-settings-of-a-book-come-from) (la pestaña Prompts del libro); si está vacío, usa el integrado.

<a id="taking-changes-back"></a>

## Deshacer cambios

Cada cambio en las versiones (uno que hiciste tú, uno que hizo el modelo, una versión escrita en la entrada) aparece en el **change log** al final de la pestaña, y **Revert** lo deshace mientras el texto siga como lo dejó el cambio. Cada lectura deja además un **checkpoint**: volver a él devuelve todas las versiones del libro a como estaban antes de esa lectura (lo que son ahora también se guarda como un checkpoint).

<a id="storage"></a>

## Almacenamiento

Las versiones, el registro y hasta dónde ha leído el modelo se guardan con el libro (y pasan a sus copias de seguridad); los checkpoints son archivos del libro.
