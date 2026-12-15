---
label: Lore Updater
order: 31
---

# Lore Updater

Las entradas de lore describen el mundo tal como era cuando las escribiste. Cuando la historia lo cambia (muere el rey, cae la ciudad, se descubre un secreto), la entrada queda desactualizada, pero modificarla cambiaría todos los demás libros que usan el mismo lorebook. El Lore Updater guarda en su lugar **versiones** de una entrada en un solo libro: los turnos del libro usan la versión que rige en su punto de la historia, y la entrada misma se queda como está hasta que decidas escribir una versión en ella.

<a id="how-versions-hold"></a>

## Cómo rigen las versiones

Una versión pertenece a la parte después de la cual rige. Un turno usa la versión más reciente de la última parte anterior a él, de modo que una versión creada en la parte 12 se usa a partir de la parte 13, y un turno escrito después de la parte 8 sigue usando el texto más antiguo. Una versión también puede regir desde el comienzo del libro.

Las versiones siguen las [ramas](../books/branches-and-story-tree.md) de la historia: una versión creada en una parte de otra rama o de otro swipe se conserva, pero solo rige mientras esa parte esté en la rama activa. Una regeneración o un swipe usa las versiones de las partes anteriores a la parte que reemplaza. Una entrada sin versión usa su propio texto.

Solo el texto de la entrada tiene versiones. Que una entrada se use o no (su filtro, sus etiquetas, el rango de partes) sigue dependiendo de los ajustes propios de la entrada, y la búsqueda de otras entradas en el contenido de las entradas usadas lee el texto propio de la entrada.

<a id="in-the-lore-tab-of-the-book"></a>

## En la pestaña Lore del libro

La [pestaña Lore](../lorebooks/entries.md#entry-details) de un libro muestra, encima del texto de una entrada abierta, si el libro guarda versiones de ella:

- En una entrada con versiones, el campo de texto muestra la versión que rige al final de la rama activa. Modificarlo cambia la versión del libro, no la entrada: el cambio se convierte en una versión de la última parte de la rama (o modifica la versión que esa parte ya tiene). **Editar la entrada misma** cambia el campo al texto propio de la entrada, que usan todos los libros; **Editar la versión del libro** vuelve al texto del libro.
- En cualquier otra entrada, **Guardar versiones en este libro** empieza a guardar versiones de ella. Hasta que cambies su texto en este libro, los turnos siguen usando el texto propio de la entrada.

La página de lorebooks del espacio de trabajo siempre edita las entradas mismas.

![Una entrada con una versión en la pestaña Lore del libro](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## La pestaña Actualizaciones del lore

La barra lateral izquierda del [editor de la historia](../books/story-editor.md) tiene una pestaña **Actualizaciones del lore** (en el panel deslizable de la historia en un teléfono). Enumera las entradas de las que el libro guarda versiones. Al abrir una se ven el texto propio de la entrada y sus versiones en la rama activa, las más nuevas primero; la que usan ahora los turnos aparece en negrita. De cada versión se indican su parte, si la escribiste tú o el modelo, y el motivo del modelo.

| Botón | |
|---|---|
| **Mostrar** | El texto completo de la versión (o de la entrada). |
| **Diferencia con la versión anterior** | Lo que cambió respecto a la versión anterior en esta rama (o respecto al texto propio de la entrada, en la primera), palabra por palabra. |
| **Diferencia con el texto propio de la entrada** | Lo que cambió respecto a la entrada misma. |
| **Editar** | Modifica el texto de la versión. |
| **Escribir en la entrada** | Convierte la versión en el texto propio de la entrada, para todos los libros que la usan; este libro deja de guardar versiones de ella. Con la extensión [Lorebook VCS](lorebook-vcs.md) instalada, el texto anterior se conserva en el historial de la entrada. |
| **Eliminar** | Elimina la versión. |
| **Nueva versión aquí** | Una versión nueva que rige después de la última parte de la rama activa, a partir del texto que rige ahora. |
| **Dejar de guardar versiones** | Elimina las versiones de la entrada en este libro; los turnos vuelven a usar el texto propio de la entrada. |

Las versiones creadas en otras ramas están bajo **On other branches**. El cuadro de la parte superior de la pestaña permite elegir una entrada del lorebook del libro (y de sus sublorebooks) de la que guardar versiones.

![La pestaña Actualizaciones del lore con las versiones de una entrada](../../images/plugin-loreupdater.png)

![La diferencia de una versión con el texto propio de la entrada](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Leer la historia

**Leer la historia** permite que un modelo lea las partes que aún no ha leído, junto con las entradas de lore que esas partes usaron, y proponga versiones nuevas de las entradas que la historia cambió. Escribe el texto nuevo completo de una entrada con el estilo propio de la entrada y conserva lo que sigue siendo cierto; las escenas que no cambian nada de forma duradera (la ropa, los estados de ánimo, dónde está alguien) no modifican ninguna entrada. La pestaña muestra cuántas partes de la rama activa se han leído y la respuesta mientras se escribe; **Detener** la cancela.

Las propuestas se abren para su revisión: cada una muestra la diferencia con el texto que regía antes, el motivo del modelo y la parte. Puedes editar un texto antes de aplicarlo y desmarcar lo que no quieras. **Aplicar** guarda los textos marcados como versiones de sus partes. Las partes cuentan como leídas en ambos casos, así que la siguiente lectura continúa después de ellas; cuando la historia es larga, cada lectura abarca tantas partes como el modelo pueda leer a la vez, y la pestaña indica cuántas quedan.

![La revisión de las versiones nuevas que propone una lectura](../../images/plugin-loreupdater-review.png)

Solo se leen las entradas que usaron las generaciones de las partes: las partes que escribiste tú, o las escritas antes de que el libro registrara su uso del lore, no aportan entradas.

**Ajustes** en la pestaña elige el modelo y el protocolo de la lectura (vacío: los propios del libro) y contiene **Read from the start**, que hace que la siguiente lectura vuelva a empezar en la primera parte. Las instrucciones que sigue el modelo son el **Prompt de actualización del lore** de los ajustes de extensión de un libro o de una [carpeta](../books/folders.md#where-the-settings-of-a-book-come-from) (la pestaña Prompts del libro); si está vacío, usa el integrado.

<a id="taking-changes-back"></a>

## Deshacer cambios

Cada cambio de las versiones (uno que hiciste tú, uno que hizo el modelo, una versión escrita en la entrada) aparece en el **change log** al pie de la pestaña, y **Revert** lo deshace mientras el texto siga como lo dejó el cambio. Cada lectura deja además un **checkpoint**: volver a él devuelve todas las versiones del libro a como estaban antes de esa lectura (lo que son ahora se guarda también como checkpoint).

<a id="storage"></a>

## Almacenamiento

Las versiones, el registro y hasta dónde ha leído el modelo se guardan con el libro (y entran en sus copias de seguridad); los checkpoints son archivos del libro.
