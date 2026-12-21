---
label: Actualizador de lore
order: 31
---

# Actualizador de lore

Las entradas de lore describen el mundo tal como era cuando las escribiste. Cuando la historia lo cambia - el rey muere, la ciudad cae,
un secreto sale a la luz -, la entrada queda desfasada, pero modificarla modificaría todos los demás libros que usan el mismo
lorebook. El Actualizador de lore guarda en su lugar **versiones** de una entrada en un solo libro: los turnos del libro usan la versión que
rige en su punto de la historia, y la entrada misma se queda como está hasta que decidas escribir una versión en
ella.

<a id="how-versions-hold"></a>

## Cómo rigen las versiones

Una versión pertenece a la parte a partir de la cual rige. Un turno usa la versión más reciente de la última parte anterior a él, así que una
versión creada en la parte 12 se usa desde la parte 13 en adelante, y un turno escrito después de la parte 8 sigue usando el texto antiguo. Una versión
también puede regir desde el comienzo del libro.

Las versiones siguen las [ramas](../books/branches-and-story-tree.md) de la historia: una versión creada en una parte de otra
rama u otro swipe se conserva, pero solo rige mientras esa parte esté en la rama activa. Una regeneración o un swipe usa
las versiones de las partes anteriores a la parte que reemplaza. Una entrada sin ninguna versión usa su propio texto.

Solo el texto de la entrada tiene versiones: en una entrada con [secciones](../lorebooks/entries.md#sections), el texto de su primera
sección. Que una entrada se use o no (su filtro, sus etiquetas, el rango de partes) sigue
dependiendo de los ajustes de la propia entrada, y una búsqueda de otras entradas en el contenido de las entradas usadas lee el texto propio
de la entrada.

<a id="in-the-lore-tab-of-the-book"></a>

## En la pestaña Lore del libro

La [pestaña Lore](../lorebooks/entries.md#entry-details) de un libro muestra, encima del texto de una entrada abierta, si el libro
guarda versiones de ella (con secciones, mientras la primera sección esté abierta):

- En una entrada con versiones, el campo de texto muestra la versión que rige al final de la rama activa. Al cambiarlo
  cambias la versión del libro, no la entrada: el cambio se convierte en una versión de la última parte de la rama (o modifica la
  versión que esa parte ya tiene). **Editar la entrada misma** pasa el campo al texto propio de la entrada, que usan todos los
  libros; **Editar la versión del libro** vuelve a la versión.
- En cualquier otra entrada, **Guardar versiones en este libro** empieza a guardar versiones de ella. Hasta que cambies su texto en este
  libro, los turnos siguen usando el texto propio de la entrada.

La página Lorebooks del espacio de trabajo siempre edita las entradas mismas.

![Una entrada con una versión en la pestaña Lore del libro](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## La pestaña Actualizaciones del lore

La barra lateral izquierda del [editor de historias](../books/story-editor.md) recibe una pestaña **Actualizaciones del lore** (en el panel deslizante de la historia
en un teléfono). En ella aparecen las entradas de las que el libro guarda versiones. Al abrir una se muestran el texto propio de la entrada y sus versiones
en la rama activa, empezando por la más reciente; la que usan los turnos ahora está en negrita. Cada versión muestra su parte, si la escribiste tú
o el modelo, y el motivo del modelo.

| Botón | |
|---|---|
| **Mostrar** | El texto completo de la versión (o de la entrada). |
| **Diferencia con la versión anterior** | Lo que cambió respecto a la versión previa en esta rama (o al texto propio de la entrada, en el caso de la primera), palabra por palabra. |
| **Diferencia con el texto propio de la entrada** | Lo que cambió respecto a la entrada misma. |
| **Editar** | Cambia el texto de la versión. |
| **Escribir en la entrada** | Convierte la versión en el texto propio de la entrada, para todos los libros que la usan; este libro deja de guardar versiones de ella. Con la extensión [Lorebook VCS](lorebook-vcs.md) instalada, el texto anterior se conserva en el historial de la entrada. |
| **Eliminar** | Elimina la versión. |
| **Nueva versión aquí** | Una versión nueva que rige a partir de la última parte de la rama activa y que parte del texto que rige ahora. |
| **Dejar de guardar versiones** | Elimina las versiones de la entrada en este libro; los turnos vuelven a usar el texto propio de la entrada. |

Las versiones creadas en otras ramas están en **On other branches**. El cuadro de la parte superior de la pestaña permite elegir una entrada del
lorebook del libro (y de sus sublorebooks) para guardar versiones de ella.

![La pestaña Actualizaciones del lore con las versiones de una entrada](../../images/plugin-loreupdater.png)

![La diferencia de una versión con el texto propio de la entrada](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Leer la historia

**Leer la historia** hace que un modelo lea las partes que todavía no ha leído, junto con las entradas de lore que usaron esas partes, y proponga
versiones nuevas de las entradas que la historia ha cambiado. Escribe el texto nuevo completo de una entrada en el estilo de la propia entrada y conserva
lo que sigue siendo cierto; las escenas que no cambian nada duradero (la ropa, los estados de ánimo, dónde está alguien) no cambian ninguna entrada. La pestaña
muestra cuántas partes de la rama activa se han leído y la respuesta mientras se escribe; **Detener** la cancela.

Las propuestas se abren para su revisión: cada una muestra la diferencia con el texto que regía antes, el motivo del modelo y la parte.
Puedes editar un texto antes de aplicarlo y desmarcar lo que no quieras. **Aplicar** guarda los textos marcados como versiones
de sus partes. Las partes cuentan como leídas en cualquier caso, así que la siguiente lectura continúa después de ellas; cuando la historia es larga, una
lectura abarca tantas partes como el modelo pueda leer de una vez, y la pestaña indica cuántas quedan.

![La revisión de las versiones nuevas que propone una lectura](../../images/plugin-loreupdater-review.png)

Solo se leen las entradas que usaron las generaciones de las partes: las partes que escribiste tú, o las escritas antes de que el libro registrara su
uso del lore, no aportan ninguna entrada.

**Ajustes**, en la pestaña, permite elegir el modelo y el protocolo de la lectura (vacío: los del propio libro) y tiene **Read from
the start**, que hace que la siguiente lectura vuelva a empezar por la primera parte. Las instrucciones que sigue el modelo son el
**Prompt de actualización del lore** de los ajustes de extensiones de un libro o de una [carpeta](../books/folders.md#where-the-settings-of-a-book-come-from)
(la pestaña Prompts del libro); si está vacío, se usa el integrado.

<a id="taking-changes-back"></a>

## Deshacer cambios

Todos los cambios de las versiones - uno que hiciste tú, uno que hizo el modelo, una versión escrita en la entrada - aparecen en el
**change log** al final de la pestaña, y **Revert** lo deshace mientras el texto siga tal como lo dejó el cambio.
Cada lectura deja además un **checkpoint**: volver a él devuelve todas las versiones del libro a como estaban antes de
esa lectura (lo que son ahora también se guarda como checkpoint).

<a id="storage"></a>

## Almacenamiento

Las versiones, el registro y hasta dónde ha leído el modelo se guardan con el libro (y se incluyen en sus copias de seguridad); los checkpoints
son archivos del libro.
