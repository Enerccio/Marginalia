---
label: Seguimiento de estado
order: 29
---

# Seguimiento de estado

Lleva la cuenta del **estado** actual de tus personajes: qué visten, qué llevan, el arma que tienen a mano, sus heridas,
su estado de ánimo o cualquier otra cosa que definas. Pone en el prompt el estado de los personajes que están en la escena. Un modelo
olvida con facilidad que la espada se perdió hace dos capítulos o que la capa está empapada. Con el Seguimiento de estado, el prompt dice, para
cada personaje seguido que aparece en la escena, qué es cierto de él ahora.

!!!
Tú eliges a quién se sigue y qué se sigue de cada uno. Solo se describen al modelo los personajes que añades a la pestaña,
y solo mientras están entre los *personajes presentes* de la parte que se está escribiendo. Puedes mantener el estado tú mismo o dejar que un
modelo lea la historia y proponga los cambios (consulta [Seguir la historia](#following-the-story)).
!!!

<a id="categories"></a>

## Categorías

Una **categoría** es una cosa que se puede seguir de un personaje. Cada categoría tiene:

- un **nombre**, que es también como la llama el prompt (*Wearing*, *Weapon at hand*, *Carrying*);
- un **tipo**:
  - **Single value**: un valor corto, y un valor nuevo sustituye al anterior (el arma a mano, el lugar).
  - **List**: entradas que se añaden y se quitan una a una (lo que lleva consigo, las heridas).
  - **Description**: un texto que se reescribe entero (la ropa, el estado de ánimo).
- una **instrucción para el modelo**: qué entra en la categoría y qué no. El modelo la lee cuando sigue la
  historia.
- **Only what the text says**: activada, el valor solo cambia cuando el texto lo dice; desactivada, también ante consecuencias evidentes (mojado
  después de nadar).
- **Say "none" when empty**: el prompt dice *none* cuando el personaje no tiene valor (un arma perdida) en lugar de omitir la
  categoría.

<a id="my-categories"></a>

### Mis categorías

Tus propias categorías están en **Settings → Extension Settings → State Tracker**. Los libros copian sus categorías de estas. Hasta
que las cambies, tienes cinco integradas: *Wearing*, *Weapon at hand*, *Carrying*, *Injuries* y *Mood*. Añade, edita y
elimina categorías allí y pulsa **Save** en la pantalla Settings. **Reset to the built-in categories** recupera las
cinco integradas.

<a id="the-categories-of-a-book"></a>

### Las categorías de un libro

Un libro guarda su **propia copia** de cada categoría que usa, de modo que una copia de seguridad o una exportación del libro lo tiene todo, y eliminar
una de tus categorías nunca estropea un libro. El botón **Categories of this book** de la pestaña State las muestra:

- **Add from my categories** copia una de tus categorías al libro.
- **New category for this book** crea una categoría que solo existe en este libro (la carga de un barco, una sintonía mágica). Una
  categoría así aparece marcada como *Only in this book*. **Save to my categories** la añade a tus categorías, para que otros libros puedan usarla también.
- Una copia que ya no es igual a tu categoría aparece marcada como *Differs from your category*. **Update from my categories**
  toma tu versión. Nada se actualiza sin ti, porque una instrucción cambiada cambia lo que hace el modelo.
- Editar una categoría la cambia solo en este libro. Su tipo no se puede cambiar mientras haya personajes con valores en ella.
- Eliminar una categoría del libro elimina los valores que todos los personajes tengan en ella.

<a id="the-state-tab"></a>

## La pestaña State

La barra lateral izquierda del [editor de la historia](../books/story-editor.md) incorpora una pestaña **State**. Todo se guarda en el libro a medida que
lo cambias.

![La pestaña State con un personaje seguido](../../images/plugin-statetracker.png)

![El historial de un valor](../../images/plugin-statetracker-history.png)

**Track a character** pide un **nombre**, opcionalmente unos **alias** (los otros nombres con los que se escribe al personaje en el
campo *Present Characters* de una parte, separados por comas) y las **categorías seguidas**. La lista ofrece las categorías del
libro y las tuyas; al elegir una de las tuyas, se copia al libro. Un caballo puede seguir solo *Injuries* mientras que la heroína
lo sigue todo.

**Import from the Character Tracker** (el icono de persona junto a **Track a character**) empieza a seguir personajes del
[Character Tracker](character-tracker.md) del mismo libro. Muestra los personajes que el libro todavía no sigue (ni como nombre
ni como alias) con sus lemas, todos ellos marcados; desmarca los que quieras dejar fuera, revisa las **categorías seguidas** que recibe cada
personaje importado (las del libro y las tuyas, como arriba) y pulsa **Import**. Solo se toman los nombres; un personaje puede
recibir otras categorías más tarde con el lápiz.

Cada personaje seguido tiene una tarjeta, cerrada al principio: ábrela con la flecha de la tarjeta para ver sus categorías, cada una con
su valor o sus valores actuales:

- **+** establece el valor de una categoría de valor único o de descripción (el valor actual pasa al historial) o añade una entrada a una lista.
- El lápiz edita un valor, la cruz lo **quita**: ya no es cierto, así que pasa al historial y no se envía al modelo.
- El candado marca un valor como **bloqueado** (una cicatriz, la espada familiar). La [limpieza](#tidying-the-state) deja en paz los valores bloqueados; la
  historia sí puede cambiarlos.
- **History** muestra los valores pasados de la categoría con el motivo por el que terminaron (*replaced*, *removed* o *tidied*) y, cuando fue el modelo
  quien les puso fin, la parte en la que lo leyó. **Restore** hace que un valor
  pasado vuelva a ser el actual (en una categoría de valor único o de descripción, el actual pasa al historial en su lugar). Delete elimina un
  valor para siempre.

El lápiz del personaje edita su nombre, sus alias y sus categorías. Desmarcar una categoría la oculta pero conserva sus valores; al marcarla
de nuevo, vuelven. La papelera deja de seguir al personaje y elimina todo su estado.
<a id="following-the-story"></a>

## Seguir la historia

El panel **Processing**, en la parte superior de la pestaña State, permite que un modelo lea la historia y deduzca qué ha cambiado: una capa empapada en el río, un farol que pasa a otras manos, una espada desenvainada, una carta perdida. Lee las partes de la rama activa en orden, desde el **Start point** (por defecto, el principio del libro; las partes anteriores nunca se leen), y recuerda hasta dónde ha llegado.

![Los ajustes de procesamiento](../../images/plugin-statetracker-settings.png)

![La revisión de los cambios propuestos](../../images/plugin-statetracker-review.png)

- **Process now** lee las partes que aún no se han procesado; **Process next part**, solo la siguiente. En una serie larga, primero te pregunta, indicando cuántas peticiones hará falta. Cuando al desplazarte por la lista de personajes dejas atrás estos botones, **Process now**, **Process next part** y **Tidy the state** también se ofrecen en la barra de la parte superior de la pestaña.
- El modelo recibe los personajes seguidos que están presentes en las partes, con sus categorías, la instrucción de cada una y los valores actuales, y responde con los cambios. Cada cambio necesita una cita de la parte. Los cambios que no encajan (una categoría que el personaje no sigue, un valor que ya tiene, una cita de una parte que no existe) se descartan.
- Un panel muestra el progreso y lo que el modelo va escribiendo mientras escribe; puedes seguir leyendo y escribiendo. Con **Ask before applying** activado (la opción por defecto), la pasada te espera: **Review changes** muestra los cambios por personaje, con el valor que termina tachado y el valor nuevo, que puedes corregir, y la cita. Desmarca lo que esté mal y pulsa **Apply**; **Cancel** lo deja todo como estaba, y las mismas partes se vuelven a proponer la próxima vez.
- Un valor que el modelo ha leído muestra la parte de la que procede. **Processed parts** enumera las partes que se han leído; **Reprocess from here** retira todo lo leído en esa parte y en las posteriores (los valores que hayas escrito o corregido se conservan) y las vuelve a leer. Hazlo después de reescribir una parte anterior. Si una parte se regenera, se hace un swipe o se cambia de rama, lo que procedía de las partes que ya no están se retira automáticamente.

<a id="the-story-clock"></a>

### El reloj de la historia

Con **Story clock** activado (en los ajustes; está desactivado por defecto), el modelo sigue además el tiempo de la historia. En la misma petición que el estado, indica para cada parte lo que esa parte dice sobre el tiempo: *a la mañana siguiente*, *tres días después*, *esa noche*, *el cuadragésimo día desde que despertaste*, *el veinte de abril*, un vago *las semanas se confundían unas con otras* (marcado como aproximado), o bien un flashback, un recuerdo o un sueño del pasado, que no hace avanzar el reloj ni cambia nada en el estado. El modelo no cuenta: es el plugin el que suma los días.

![El reloj de la historia en los ajustes de procesamiento](../../images/plugin-statetracker-clock.png)

![Corregir a mano el tiempo de una parte](../../images/plugin-statetracker-clock-dialog.png)

- **Day 1 is the day of** nombra el acontecimiento a partir del cual se cuentan los días (*the awakening*): el tiempo se muestra como *Day 14 after the awakening, evening*. **Day at the start point**, **Time of day** y **Date at the start point** indican el tiempo anterior a la primera parte que se lee; si hay una fecha, el reloj también cuenta fechas (*20 April 1453*).
- El panel Processing muestra el **story time** actual, y cada parte procesada muestra el tiempo que queda después de ella. Un día o una fecha indicados expresamente sustituyen a una estimación anterior. Una parte que solo cambia el momento del día a uno anterior (de la tarde a *despertó con las primeras luces*) hace pasar el reloj al día siguiente.
- El botón del reloj de una parte (o de la línea del tiempo de la historia, para la última parte) **fija el tiempo a mano**: un punto fijo (día, momento del día, fecha) que una nueva lectura de la parte no sustituye y a partir del cual el reloj sigue contando. **Remove the fixed point**, en el mismo cuadro de diálogo, hace que vuelva a contar la lectura del modelo.
- En la revisión, el tiempo aparece primero, bajo **Story time**, con la cita de cada parte; desmarca lo que esté mal.
- El bloque del prompt empieza con el tiempo (*Story time: day 14 after the awakening, evening.*), también cuando no hay ningún personaje seguido en la escena.
- Un valor recuerda el día de la historia en que se estableció (*day 4*). La limpieza ve cuánto tiempo ha pasado desde entonces (*una taza de té, establecida hace 9 días*) y elimina lo que ya ha tenido tiempo de desvanecerse.
- Con el reloj activado, todas las partes se envían al modelo, incluso las que no tienen ningún personaje seguido, porque cualquier parte puede hacer avanzar el tiempo.
- Un reprocesamiento, una regeneración u otra rama retiran lo que se había leído en las partes que ya no están, igual que ocurre con el estado; los puntos fijos que hayas establecido se conservan.

<a id="the-log-of-automatic-changes"></a>

### El registro de cambios automáticos

Lo que se aplica sin revisión (una pasada con **Ask before applying** desactivado, la limpieza automática, un comando sin `ask`) se anota en **Applied automatically**, en el panel Processing: quién, qué categoría, de qué parte (o *tidied*) y qué ha cambiado (*+ farol*, *− cuerda*, *espada corta → hacha*). En el registro no se puede editar nada, pero cada fila tiene un botón **Revert**. Funciona como si hubieras desmarcado el cambio en la revisión: el valor que creó el cambio se elimina y el valor al que puso fin vuelve a ser el actual. Una fila se deja como está si desde entonces has cambiado el valor a mano (lo has editado, quitado, restaurado o eliminado, o has dado otro valor a una categoría de valor único). El registro conserva los últimos 200 cambios.

![El registro de cambios automáticos](../../images/plugin-statetracker-log.png)

<a id="returning-to-an-earlier-point"></a>

### Volver a un punto anterior

Antes de cada pasada que aplica cambios (una pasada de la pestaña, con o sin revisión; la lectura automática de partes nuevas; los comandos; una limpieza), el rastreador guarda un **checkpoint**: el estado completo de sus personajes tal como lo encontró la pasada, con el reloj de la historia y el lugar hasta el que había leído (*Start of the book* antes de la primera pasada). **Checkpoints**, en el panel Processing, los enumera empezando por el más reciente: la parte hasta la que había leído el rastreador, la hora, qué tipo de pasada vino a continuación y cuántos cambios aplicó. Solo aparecen los checkpoints cuya parte está en la rama activa.

![Un cambio deshecho](../../images/plugin-statetracker-reverted.png)

**Return to this point**, en una fila, deshace esa pasada y todo lo que vino después: los valores de los personajes (actuales y pasados), las marcas del reloj de la historia, las partes procesadas y el registro de cambios automáticos pasan a ser los del checkpoint, y la siguiente pasada vuelve a leer las partes posteriores a la suya, también las de la pasada deshecha. Lo que tenía el rastreador se guarda como un checkpoint (*before a return to a checkpoint*), así que puedes volver a ello. Tus ajustes, el punto de inicio, los ajustes del reloj y las categorías del libro se quedan como están ahora (una categoría que hayas eliminado desde entonces reaparece si los valores del checkpoint la usan). Antes pide confirmación, porque se deshace todo lo leído después del checkpoint, incluidos los cambios que hayas hecho a mano desde entonces. Úsalo cuando una serie de pasadas haya salido mal, o después de restaurar una copia de seguridad antigua del libro, si quieres que el rastreador se ponga al día desde un punto del que te fíes.

El rastreador conserva los últimos 20 checkpoints de un libro, y siempre el anterior a la pasada más reciente, por muchas peticiones que haya necesitado (una pasada larga guarda un checkpoint antes de cada una de sus peticiones): esa fila dice *the latest run starts here*, de modo que se puede deshacer la pasada entera aunque sus demás checkpoints hayan desplazado a los más antiguos. Se guardan entre tus archivos (*Resources*, agrupados por libro), no en el libro, así que las copias de seguridad y las copias del libro no los incluyen.

<a id="tidying-the-state"></a>

### Ordenar el estado

Algunos estados se desvanecen sin que la historia lo diga: un estado de ánimo, la ropa mojada, estar sin aliento, una taza que se sigue sosteniendo mucho después de la comida. **Tidy the state**, en el panel Processing, pregunta al modelo por ellos. El modelo lee las últimas partes procesadas junto con los valores actuales de los personajes seguidos que aparecen en esas partes, y con cada valor puede:

![La revisión de una limpieza](../../images/plugin-statetracker-tidy-review.png)

- **eliminarlo**: ya no es cierto o ya no merece la pena conservarlo;
- **actualizarlo**: las partes muestran que ha evolucionado (el enfado se ha convertido en alivio);
- **fusionar** entradas de una lista que son lo mismo (*cuerda* y *rollo de cuerda*).

Los valores que no menciona se quedan como están, y los valores bloqueados también. Cada cambio viene con un motivo. Un valor que escribe la limpieza (una actualización o una fusión) se marca como *by the tidy*, con la última parte que leyó, ya que la historia no lo ha dicho; si lo editas, pasa a ser tuyo. Lo revisas como en cualquier otra pasada (o se aplica de inmediato cuando **Ask before applying** está desactivado). Un valor al que la limpieza pone fin pasa al historial como *tidied*, y **Reprocess from here** en la última parte leída antes de la limpieza la deshace. Los personajes que no aparecen en las últimas partes no se tocan, así que la cuerda que lleva alguien que ha estado ausente durante veinte capítulos se conserva.

Con **Tidy automatically** activado (la opción por defecto), la limpieza también se ejecuta sola al final de una pasada que aplica sus cambios sin preguntar, una vez que se han leído **Tidy after this many parts** partes (10 por defecto) desde la última limpieza. Una pasada que revisas nunca inicia una limpieza, para no imponerte una segunda revisión.

En los ajustes (el engranaje):

- **Process new parts automatically**: cuando una parte es definitiva, el modelo la lee (como muy tarde, antes de la siguiente generación). Con **Ask before applying** activado, solo se lee cuando pulsas **Process now**: nunca se te impone una revisión mientras estás escribiendo.
- **Ask before applying**: desactivado, los cambios se aplican de inmediato y se anotan en el registro (ver más arriba).
- **Parts per run**: cuántas partes lee una petición.
- **Tidy automatically** y **Tidy after this many parts**: consulta [Ordenar el estado](#tidying-the-state). La limpieza también lee ese mismo número de las últimas partes procesadas.
- **Lorebook for the model**: las entradas que activan las partes (opción por defecto), el lorebook completo o ninguna.
- **Model for the extraction** y **Protocol for the extraction**: si se dejan vacíos, se usa el modelo del libro.
- **Use these settings for new books** guarda los ajustes de este libro (incluidos el modelo y el protocolo; los separadores se quedan con el libro) como los ajustes con los que empieza un libro en el que nunca se haya usado el State Tracker. **Forget the settings for new books** vuelve a los ajustes de fábrica. Los libros que ya usan el rastreador conservan sus propios ajustes.
## Prompts

El mensaje de sistema de la lectura (**State extraction prompt**) y el de la limpieza (**State tidy prompt**) son
[ajustes heredados](../books/prompts.md#inherited-settings): un libro usa el suyo propio; si no, el de la carpeta más cercana por encima de él que defina uno;
si no, el tuyo; y si no, el texto integrado en el idioma de tus prompts (el inglés se probó con un modelo real).

Configúralos en la pestaña *Prompts* del libro, bajo *Extension Settings*, en el cuadro de diálogo de una carpeta o, para todos tus libros, en
*Settings → Extension Settings → State Tracker* (si está vacío, muestra el texto integrado en gris). Conserva el formato de respuesta JSON del
texto integrado: el plugin lee la respuesta según ese formato. El plugin añade las reglas del [reloj de la historia](#the-story-clock) después
del prompt de extracción cuando el libro sigue el tiempo, así que tu prompt no las necesita.

<a id="in-the-prompt"></a>

## En el prompt

El botón del engranaje contiene los ajustes del libro:

- **In prompt** inserta el estado de los personajes seguidos de la escena en el prompt de cada generación (el engranaje se pone
  verde mientras está activado).
- **Depth** y **Role** indican dónde va, igual que en la nota del autor: *Depth* es el número de mensajes que quedan después (0 después de las
  instrucciones del turno, 1 justo antes de ellas).
- **Name separators** indica cómo se divide el campo *Present Characters* (por defecto, `,` `;` `/` `|` y los saltos de línea). Las notas entre
  corchetes o paréntesis se ignoran, así que `Mara (asleep), Fiora` encuentra a ambos.

El prompt recibe a los personajes de la escena que tienen algo que decir:

```
The current state of the characters of this scene. Keep to it; it changes only when the story changes it:

Fiora:
- Wearing: torn green cloak, leather boots
- Weapon at hand: none
- Carrying: rope; lantern
```

Puedes poner el mismo texto en cualquier lugar de una plantilla con la macro
{%{`{{command::state-tracker-block::{{presentCharacters}}}}`}%} (admite como argumento cualquier lista de nombres). La macro imprime el
estado tanto si **In prompt** está activado como si no, así que desactívalo cuando uses la macro, o el modelo recibirá el estado dos veces.

<a id="commands"></a>

## Comandos

Para la barra de comandos y para los agentes:

| Comando | Qué hace |
|---|---|
| `state-status` | Los ajustes, las categorías del libro y aquellas de las tuyas de las que no tiene copia. |
| `list-state-characters` | Los personajes seguidos con sus categorías. |
| `track-state-character` | Empieza a seguir a un personaje: nombre, alias y categorías por nombre. |
| `stop-tracking-state-character` | Deja de seguir a un personaje y borra su estado (pregunta antes). |
| `list-character-state` | Los valores de un personaje, actuales y pasados, numerados. |
| `set-character-state` | Define un valor: personaje, categoría y texto. |
| `remove-character-state` | Quita un valor por su número: pasa al historial. |
| `state-tracker-block` | El texto del prompt para una lista de personajes (la macro). |
| `state-process` | Deja que el modelo lea las partes siguientes y aplica los cambios; con `ask true` los devuelve numerados en su lugar. |
| `apply-state-changes` | Aplica los cambios que devolvieron `state-process` o `state-tidy`, todos o los números indicados. |
| `set-story-time` | Define a mano el tiempo de la historia después de una parte procesada (día, momento del día, fecha); sin ninguno de ellos, quita el punto fijo. |
| `state-tidy` | Deja que el modelo descarte, actualice o fusione los valores que se han desvanecido; con `ask true` devuelve los cambios numerados en su lugar. |
| `state-reprocess` | Retira lo que se leyó de una parte y de las posteriores (pregunta antes). |
| `state-set-start` | Define la parte donde empieza la lectura. |
