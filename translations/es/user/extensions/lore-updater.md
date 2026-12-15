---
label: Lore Updater
order: 31
---

# Lore Updater

Las entradas de lore describen el mundo tal como era cuando las escribiste. Cuando la historia lo cambia (el rey muere, la ciudad cae,
un secreto se hace público), la entrada queda desactualizada, pero cambiarla cambiaría todos los demás libros que usan el mismo
lorebook. El Lore Updater, en cambio, guarda **versiones** de una entrada en un solo libro: los turnos del libro usan la versión que
rige en su lugar de la historia, y la propia entrada se queda como está hasta que decides escribirle una versión.

<a id="how-versions-hold"></a>

## Cómo rigen las versiones

Una versión pertenece a la parte después de la cual rige. Un turno usa la versión más reciente de la última parte anterior a él, así que una
versión hecha en la parte 12 se usa desde la parte 13 en adelante, y un turno escrito después de la parte 8 sigue usando el texto más antiguo. Una versión
también puede regir desde el principio del libro.

Las versiones siguen las [ramas](../books/branches-and-story-tree.md) de la historia: una versión hecha en una parte de otra
rama o de otro swipe se conserva, pero solo rige mientras esa parte está en la rama activa. Un regenerate o un swipe usa
las versiones de las partes anteriores a la parte que reemplaza. Una entrada sin versión usa su propio texto.

Solo el texto de la entrada tiene versiones. Que una entrada se use o no (su filtro, sus etiquetas, el rango de partes) sigue
dependiendo de los ajustes propios de la entrada, y una búsqueda en el contenido de las entradas usadas para encontrar otras entradas lee el texto propio de la entrada.

<a id="in-the-lore-tab-of-the-book"></a>

## En la pestaña Lore del libro

La [pestaña Lore](../lorebooks/entries.md#entry-details) de un libro muestra, encima del texto de una entrada abierta, si el libro
guarda versiones de ella:

- Para una entrada con versiones, el campo de texto muestra la versión que rige al final de la rama activa. Cambiarla
  cambia la versión del libro, no la entrada: el cambio pasa a ser una versión de la última parte de la rama (o cambia la
  versión que esa parte ya tiene). **Edit the entry itself** cambia el campo al texto propio de la entrada, que lo usan todos los libros; **Edit the book's version** vuelve atrás.
- Para cualquier otra entrada, **Keep versions in this book** empieza a guardar versiones de ella. Hasta que cambies su texto en este
  libro, los turnos siguen usando el texto propio de la entrada.

La página Lorebooks del espacio de trabajo siempre edita las propias entradas.

![Una entrada con una versión en la pestaña Lore del libro](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## La pestaña Lore updates

La barra lateral izquierda del [editor de historias](../books/story-editor.md) tiene una pestaña **Lore updates** (en el panel de la historia
en un teléfono). Enumera las entradas de las que el libro guarda versiones. Al abrir una, muestra el texto propio de la entrada y sus versiones
en la rama activa, la más reciente primero; la que los turnos usan ahora aparece en negrita. Cada versión muestra su parte, si la escribiste
tú o el modelo, y el motivo del modelo.

| Botón | |
|---|---|
| **Show** | El texto completo de la versión (o de la entrada). |
| **Difference from the previous version** | Qué cambió respecto a la versión anterior en esta rama (o respecto al texto propio de la entrada, para la primera), palabra por palabra. |
| **Difference from the entry's own text** | Qué cambió respecto a la propia entrada. |
| **Edit** | Cambia el texto de la versión. |
| **Write into the entry** | Convierte la versión en el texto propio de la entrada, para todos los libros que usan la entrada; este libro deja de guardar versiones de ella. Con la extensión [Lorebook VCS](lorebook-vcs.md) instalada, el texto anterior se conserva en el historial de la entrada. |
| **Delete** | Borra la versión. |
| **New version here** | Una versión nueva que rige después de la última parte de la rama activa, a partir del texto que rige ahora. |
| **Stop keeping versions** | Borra las versiones de la entrada en este libro; los turnos vuelven a usar el texto propio de la entrada. |

Las versiones hechas en otras ramas están bajo **On other branches**. El cuadro de la parte superior de la pestaña elige una entrada del
lorebook del libro (y de sus sublorebooks) de la que guardar versiones.

![La pestaña Lore updates con las versiones de una entrada](../../images/plugin-loreupdater.png)

![La diferencia de una versión respecto al texto propio de la entrada](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Leer la historia

**Read the story** permite que un modelo lea las partes que aún no ha leído, con las entradas de lore que esas partes usaron, y proponga
versiones nuevas de las entradas que la historia cambió. Escribe el texto nuevo completo de una entrada con el estilo propio de la entrada y conserva
lo que sigue siendo cierto; las escenas que no cambian nada duradero (ropa, estados de ánimo, dónde está alguien) no cambian ninguna entrada. La pestaña
muestra cuántas partes de la rama activa se han leído y la respuesta a medida que se escribe; **Stop** la cancela.

Las propuestas se abren para su revisión: cada una muestra la diferencia respecto al texto que regía antes, el motivo del modelo y la parte.
Puedes editar un texto antes de aplicarlo y desmarcar lo que no quieras. **Apply** guarda los textos marcados como versiones
de sus partes. Las partes cuentan como leídas en cualquier caso, así que la lectura siguiente continúa después de ellas; cuando la historia es larga, una
lectura abarca tantas partes como el modelo pueda leer de una vez, y la pestaña indica cuántas quedan.

![La revisión de las versiones nuevas que propone una lectura](../../images/plugin-loreupdater-review.png)

Solo se leen las entradas que usaron las generaciones de las partes: las partes que escribiste tú mismo, o escritas antes de que el libro registrara su
uso de lore, no aportan entradas.

**Settings** en la pestaña elige el modelo y el protocolo de la lectura (vacío: los del propio libro) y tiene **Read from
the start**, que hace que la lectura siguiente empiece otra vez en la primera parte. Las instrucciones que sigue el modelo son el
**Lore update prompt** de los ajustes de extensión de un libro o de una [carpeta](../books/folders.md#where-the-settings-of-a-book-come-from)
(la pestaña Prompts del libro); si está vacío, usa el integrado.

<a id="taking-changes-back"></a>

## Deshacer cambios

Todo cambio de las versiones (uno que hiciste tú, uno que hizo el modelo, una versión escrita en la entrada) aparece en el
**change log** al pie de la pestaña, y **Revert** lo deshace mientras el texto siga como lo dejó el cambio.
Cada lectura deja también un **checkpoint**: volver a él devuelve todas las versiones del libro a como estaban antes de
esa lectura (como están ahora se conserva también como checkpoint).

<a id="storage"></a>

## Almacenamiento

Las versiones, el registro y hasta dónde ha leído el modelo se guardan con el libro (y pasan a sus copias de seguridad); los checkpoints
son archivos del libro.
