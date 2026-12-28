---
label: Entradas y activación
order: 90
---

# Entradas y activación

<a id="the-entry-list"></a>

## La lista de entradas

Cada fila del editor del lorebook es una entrada:

| Columna | |
|---|---|
| casilla | **Activado**. Las entradas desactivadas no se usan nunca. |
| **Nombre de la entrada** | El nombre que tú le das a la entrada. No se envía al modelo. |
| **Orden** | Posición de la entrada en el prompt, véase [Orden e inserción](#order-and-insertion). Las entradas nuevas reciben `100`. |
| **Etiquetas** | Etiquetas que activan la entrada, véase [Etiquetas](#tags). |
| ⌄ | Muestra los detalles de la entrada. |
| expandir | Abre la entrada en el [editor de pantalla completa](lorebooks.md#editing-in-full-screen) (escritorio). |
| papelera | Elimina la entrada (tras confirmarlo). |

**Añadir entrada** en la barra de herramientas añade una entrada con el orden `100`. Los cambios se guardan a medida que escribes.

<a id="searching-and-deleting-many-entries"></a>

### Buscar y eliminar muchas entradas

El cuadro con la lupa que hay junto a los botones muestra solo las entradas que contienen el texto en su nombre, contenido, nota o
filtro (no se distinguen mayúsculas y minúsculas); bórralo para volver a ver todas. Solo mira las entradas del lorebook
seleccionado, no las de los sublorebooks. En la versión para teléfono, el cuadro está encima de la lista.

Junto al cuadro hay otros dos cuadros que limitan la lista. **Etiquetas** muestra las entradas que tienen esa etiqueta (enumera las etiquetas que
tiene al menos una entrada del lorebook; las etiquetas *negativas* no se tienen en cuenta). **Estado** muestra **Todo**, **Activado**,
**Desactivado** o **Constantes (sin claves)**: las entradas que están activadas y no tienen filtro, por lo que se usan en todas las partes.
La búsqueda, la etiqueta y el estado se combinan: una entrada debe cumplir los tres. En la versión para teléfono, los dos cuadros están debajo del
cuadro de búsqueda.

La columna de casillas de la izquierda selecciona entradas (la de la cabecera selecciona todas las que se muestran, de modo que, si buscas y luego
marcas la casilla de la cabecera, se seleccionan las coincidencias). Cuando hay algo seleccionado, aparece **Eliminar la selección** en la barra de herramientas con el número
de entradas; pide confirmación una vez y luego las mueve a la [papelera](../trash.md). La [edición en masa](lorebooks.md#mass-edit) también tiene un
botón **Eliminar los marcados**. En el teléfono, el menú **⋮** de las entradas tiene **Select entries**: aparecen casillas delante de
las entradas, y **Eliminar la selección** aparece con el número de las marcadas (allí cada entrada tiene además su propio botón **Delete
entry**).


<a id="search-and-replace"></a>

## Buscar y reemplazar

**Buscar y reemplazar** (a la derecha de **Añadir entrada**) cambia una palabra, un nombre o una frase en el nombre, el texto y el comentario de
todas las entradas del lorebook a la vez. Funciona como el [buscar y reemplazar de la historia](../books/story-editor.md#search-and-replace),
sin las opciones de resúmenes y ramas: **Buscar** enumera las entradas con coincidencias (la tabla muestra sus nombres) y
las coincidencias que contienen, tal como están y como quedarán, y **Reemplazar** modifica las entradas. Tiene las opciones **Buscar con expresión regular** (véase [Expresiones regulares](../regular-expressions.md)) y **Distinguir mayúsculas y minúsculas** (activada por defecto; bloqueada mientras la expresión regular está activa, que
puede usar `(?i)` para ignorar las mayúsculas y minúsculas). También se buscan las entradas desactivadas. En el teléfono, el botón (un icono junto a la
casilla *Activado*) abre la misma ventana con el diseño para teléfono.

![La ventana Buscar y reemplazar de un lorebook, con las coincidencias de una entrada abiertas](../../images/lorebook-search-replace.png)

La línea de comandos del editor de la historia tiene `/search-replace-lore-entries` para el lorebook del libro abierto, véase
[Comandos](../commands/index.md#commands-that-come-with-marginalia).

<a id="entry-details"></a>

## Detalles de la entrada

El botón ⌄ abre los detalles:

![Una entrada con sus detalles](../../images/lorebook-entry.png)

| Campo | |
|---|---|
| **Contenido** | El texto que entra en el prompt. Es una [plantilla](#templates-in-entries): puede usar variables y macros. Se puede dividir en [secciones](#sections). |
| **Versión corta** | Unas pocas líneas que el modelo recibe en lugar del contenido hasta que necesita la entrada completa, véase [Versiones cortas](#short-versions). |
| **Modo de filtrado** | **Palabras clave (cualquiera)**, **Palabras clave (todas)**, **Texto** o **Expresión regular**: cómo se compara el *Texto o patrón de filtrado*. |
| **Texto o patrón de filtrado** | El filtro, véase [Filtros](#filters). Vacío significa sin filtro. |
| **Modo de inserción** | **En el bloque de lore** o **Antes del prompt de usuario**, véase [Orden e inserción](#order-and-insertion). |
| **Clasificación del contenido** | **General**, **Para adultos** o **Explícito**: lo explícita que es la entrada entera. Un modelo cuyo límite sea inferior no recibe nunca la entrada, véase [Clasificación de entradas y secciones](lorebooks.md#ratings-of-entries-and-sections). |
| **Activation Context** | Dónde se busca el filtro: **Instrucciones** (la petición de la parte, el valor por defecto) o **Instrucciones y partes de la historia**, véase [Buscar en la historia](#looking-into-the-story). |
| **Partes** | Con *Instrucciones y partes de la historia*: cuántas de las partes más recientes de la historia se examinan junto con la petición, como mínimo 1. |
| **Desde el mensaje** | La entrada se usa solo a partir de la parte con este número, véase [Limitar una entrada a algunas partes](#limiting-an-entry-to-some-parts). Vacío: desde el principio. |
| **Hasta el mensaje** | La entrada se usa solo hasta la parte con este número. Vacío: hasta el final. |
| **Condición** | Una plantilla que debe dar un valor verdadero para que la entrada se use, véase [Una condición para una entrada](#a-condition-for-an-entry). Vacío: sin condición. |
| **Etiquetas negativas (exclusión)** | Etiquetas que desactivan la entrada, véase [Etiquetas](#tags). |
| **Buscar también en los resúmenes** | Si está marcada, el filtro se busca también en los [resúmenes](../books/summaries.md) de la historia hasta ese momento, los que enviaría la siguiente petición (un resumen que ya no coincide con su historia se omite). Necesita un filtro. |
| **No buscar otras entradas en su contenido** | Si está marcada, las palabras del contenido de esta entrada nunca hacen entrar a otras entradas, véase [Entradas traídas por otras entradas](#entries-brought-in-by-other-entries). |
| **Solo a través de otras entradas** | Si está marcada, la entrada nunca se usa por la petición ni por la historia en sí; solo cuando su filtro se encuentra en el contenido de otra entrada que se haya usado, véase [Entradas traídas por otras entradas](#entries-brought-in-by-other-entries). |
| **Nota** | Tus notas. No se envían al modelo. Las entradas importadas de SillyTavern enumeran los ajustes que no se pudieron importar aquí. |

Escribe el contenido tal como quieres que lo lea el modelo; una descripción breve y objetiva es lo que mejor funciona:

> **Capitán Varro** - comandante de la guardia del puerto de Ostra, cincuentón, con una cicatriz en la mano izquierda. Leal al Duque, desconfía
> del gremio de magos. Habla con frases cortas y secas.

<a id="sections"></a>

## Secciones

El contenido de una entrada se puede dividir en **secciones** con nombre, cada una con su propia clasificación del contenido, por ejemplo *Unnamed*
(la descripción general) e *Intimate* (clasificada como Explícito). Un modelo recibe las secciones que permite su
[límite de clasificación del contenido](lorebooks.md#ratings-of-entries-and-sections), una tras otra en su orden y separadas por una línea
vacía; el filtro de la entrada y todo lo demás actúan sobre el texto de las secciones que recibe el modelo.

- **Añadir sección** encima del contenido divide el contenido: el texto que tenías pasa a ser la sección *Unnamed* y se abre la nueva
  sección.
- Con secciones, encima del contenido hay una pestaña para cada una: haz clic en una para editar su texto. Junto a las pestañas están su nombre, su
  **Clasificación del contenido** (vacía: la clasificación de la entrada), botones para moverla antes o después y para eliminarla.
- Sin secciones, una entrada tiene una sola sección sin nombre, su contenido; elimina secciones hasta que quede una y la entrada vuelve a ser
  simple.

Las secciones y la clasificación de la entrada se editan en los detalles de la entrada en la lista, en el
[editor de pantalla completa](lorebooks.md#editing-in-full-screen) y en la pequeña ventana de edición de la
[pestaña Lorebook del editor de la historia](../books/story-editor.md), que también muestra cada sección con su nombre y clasificación.

![Los detalles de una entrada con dos secciones: la segunda, Diary, clasificada como Para adultos, está abierta](../../images/lorebook-entry-inline-sections.png)

![Una entrada con una segunda sección, clasificada como Para adultos, en el diálogo de edición del editor de la historia](../../images/lorebook-entry-sections.png)
<a id="short-versions"></a>

## Versiones cortas

Un filtro ahorra tokens al dejar fuera una entrada, pero entonces el modelo no sabe que ese personaje o ese lugar existe.
Con una **versión corta** siempre lo sabe: recibe unas pocas líneas en lugar de la entrada, y abre la entrada completa por sí mismo cuando
la parte que está a punto de escribir lo necesita.

Marca **Versión corta** debajo del contenido y escribe entre una y tres frases: quién o qué es, qué no se debe confundir
(si un personaje está vivo, qué es para los demás) y qué contiene la entrada completa. Por ejemplo:

> Mara Venn, 41 años, práctica del puerto de Saltmere, hermana de Osric. Está viva. La entrada completa recoge su aspecto, su manera de hablar y su secreto.

- **Escribir con el modelo** redacta el texto a partir del contenido con un modelo que tú eliges. Léelo, cámbialo y después pulsa **Use this
  text**. Las secciones con una clasificación superior a la de la entrada no se leen para esto, porque quien recibe la entrada recibe la versión corta.
- **Cuando el filtro coincide** indica qué se envía en ese caso: **Enviar la entrada completa** (la opción por defecto) o **Enviar la versión corta**.
- Debajo del texto ves cuántos tokens ocupa la versión corta y cuántos ocupa el contenido.
- Si después cambias el contenido, una nota avisa de que la entrada ha cambiado desde que se escribió la versión corta. Vuelve a escribirla o
  pulsa **Sigue siendo válida**.

![La versión corta de una entrada cuyo contenido se cambió después](../../images/lorebook-short-version.png)

![Una versión corta escrita por el modelo](../../images/lorebook-short-version-dialog.png)

Lo que recibe el prompt de una parte de una entrada con versión corta:

| La entrada | El prompt recibe |
|---|---|
| Su filtro coincide | La entrada completa, o la versión corta si así lo elegiste |
| Su filtro no coincide | La versión corta |
| No tiene filtro | La versión corta |
| Está desactivada, o excluida por sus etiquetas, su condición, su rango de partes o su clasificación de contenido | Nada |

El modelo abre las entradas con una función, así que necesita un modelo capaz de llamar a funciones; los demás escriben con las versiones cortas. La función se
ofrece solo cuando el prompt incluye alguna entrada en versión corta, y se reserva una parte del contexto (como máximo una décima parte) para lo que el modelo abra.
Un modelo pequeño puede olvidarse de abrir entradas que necesita, o abrir demasiadas: en ese caso, desactiva las versiones cortas.
[**Uso del lore**](../books/story-editor.md#which-lore-entries-were-used) muestra qué entradas se enviaron en versión corta y cuáles abrió el modelo.

Las versiones cortas sirven para escribir las partes de la historia. La anotación, la reescritura, los resúmenes, los agentes y las extensiones reciben el texto completo de
las entradas que se usan.
<a id="activation"></a>

## Activación

Antes de generar cada parte, Marginalia revisa las entradas del lorebook del libro y de sus
[sublorebooks](lorebooks.md#sub-lorebooks). Una entrada se **activa** cuando:

1. la entrada está habilitada, y su lorebook también;
2. la parte que se está escribiendo está dentro de su rango de partes, si tiene uno (**Desde el mensaje**, **Hasta el mensaje**);
3. ninguna de sus **etiquetas negativas** es una etiqueta del libro;
4. no tiene **etiquetas**, o al menos una de ellas es una etiqueta del libro;
5. su **condición**, si tiene una, es verdadera, véase [Una condición para una entrada](#a-condition-for-an-entry);
6. no tiene **filtro**, o el filtro coincide con las instrucciones de la parte (o, con **Activation Context** *Instrucciones y partes de la historia*, con las instrucciones y las partes más recientes de la historia).

Deben cumplirse todas las condiciones. Una entrada sin etiquetas ni filtro está siempre activa.

<a id="tags"></a>

### Etiquetas

Las etiquetas conectan las entradas con las **etiquetas del libro** (que se definen en la pestaña [About](../books/managing-books.md#the-about-tab) del libro).
Úselas para compartir un mismo lorebook entre libros que necesitan partes distintas de él:

| Etiquetas de la entrada | Etiquetas negativas | Activa en un libro con la etiqueta... |
|---|---|---|
| - | - | siempre |
| `winter` | - | `winter` |
| `winter`, `book-2` | - | `winter` **o** `book-2` |
| - | `book-1` | cualquiera menos `book-1` |
| `winter` | `book-1` | `winter`, salvo que también tenga `book-1` |

Las etiquetas deben coincidir exactamente. Una etiqueta negativa siempre prevalece sobre una etiqueta.

Las etiquetas también pueden asignarse a un lorebook entero (el campo **Etiquetas** del [lorebook](lorebooks.md); los lorebooks importados
desde archivos pueden traerlas). En ese caso cuentan como etiquetas de cada una de sus entradas.

<a id="filters"></a>

### Filtros

Un filtro activa la entrada solo cuando la **solicitud de la parte** la menciona. Se compara con el
[prompt del usuario](../books/prompts.md#user-prompt) de la parte tal como se envía: la *Ambientación de la escena*, el *Personaje del punto de vista*,
los *Personajes presentes* y las *Instrucciones* que usted escribió, dentro de la redacción de la plantilla del prompt del usuario.

| Modo | Coincide cuando |
|---|---|
| **Palabras clave (cualquiera)** | El filtro es una lista de palabras clave separadas por comas (`Varro, Ostra`); la solicitud contiene al menos una de ellas, sin distinguir mayúsculas de minúsculas. Los espacios alrededor de una palabra clave se ignoran. |
| **Palabras clave (todas)** | La misma lista, pero la solicitud debe contener todas las palabras clave. |
| **Texto** | El texto aparece en cualquier parte de la solicitud, sin distinguir mayúsculas de minúsculas. `varro` coincide con *Captain Varro*. |
| **Expresión regular** | La [expresión regular](../regular-expressions.md#in-a-lorebook-entry-filter) coincide en cualquier parte de la solicitud, sin distinguir mayúsculas de minúsculas y a través de varias líneas. |

Por ejemplo, la expresión regular `\b(varro|captain)\b` coincide con la palabra completa *Varro* o *Captain*, y
`varro.*(harbor|docks)` coincide solo cuando se mencionan tanto Varro como el puerto o los muelles, en ese orden.

!!!warning Por defecto el filtro ve la solicitud, no la historia
A menos que la entrada mire dentro de la historia (véase [Mirar dentro de la historia](#looking-into-the-story)), un filtro comprueba únicamente las instrucciones de
la nueva parte, no el texto de las partes anteriores. Una entrada sobre Varro se
activa cuando Varro se menciona en la escena, los personajes o las instrucciones de la parte que está escribiendo; póngalo
en *Personajes presentes* cuando esté en la escena.

La solicitud contiene también el texto de la propia plantilla del prompt del usuario. Un filtro para una palabra que la plantilla utiliza
(la predeterminada menciona *characters*, *plot*, *tone*...) está siempre activo.
!!!

Una expresión regular no válida nunca coincide; la entrada permanece inactiva.

Combine etiquetas y un filtro cuando una entrada deba usarse solo en algunos libros y, en ellos, solo cuando sea relevante.

<a id="looking-into-the-story"></a>

### Mirar dentro de la historia

Por defecto el filtro se busca únicamente en la solicitud de la parte, de modo que una entrada sobre el dragón se usa cuando *usted*
menciona al dragón. Cuando la historia deba mantener la entrada en juego (el dragón estaba en la última parte y su nueva instrucción
solo dice «se aleja volando»), establezca **Activation Context** de la entrada en **Instrucciones y partes de la historia** y **Partes**
en el número de las partes más recientes en las que buscar junto con la solicitud (`1` es la parte anterior a la que se está escribiendo, `2` las dos
anteriores...).

- El filtro se busca en el texto de esas partes y en la solicitud en conjunto, de modo que las palabras clave de **Palabras clave (todas)** pueden estar repartidas
  entre ellas. La solicitud siempre cuenta.
- Solo se busca en el texto de las partes, no en sus resúmenes, y solo en las partes de la rama que está escribiendo (un swipe o
  una regeneración no busca en la parte que reemplaza).
- Una historia más corta que **Partes** se examina entera. Marginalia lee únicamente tantas partes como necesiten las entradas activadas,
  así que un lorebook sin esas entradas no toca la historia en absoluto.
- Las entradas incorporadas por [otras entradas](#entries-brought-in-by-other-entries) no se buscan en la historia, solo en el
  contenido de las entradas que se usaron.

<a id="limiting-an-entry-to-some-parts"></a>

### Limitar una entrada a algunas partes

Cierta información solo es verdadera durante una parte de la historia: el disfraz de un personaje que queda al descubierto en el capítulo 5, los rumores
antes de que empiece la guerra. Rellene **Desde el mensaje** y/o **Hasta el mensaje** con los números de las partes, tal como los numera el esquema de la historia
(la primera parte es `1`; ambos números están incluidos). La entrada se usa entonces solo cuando la parte que se está escribiendo tiene
un número dentro del rango, diga lo que diga su filtro: una entrada sin filtro es constante únicamente dentro del rango.

- Un campo vacío significa sin límite: solo **Desde el mensaje** `10` es «de la parte 10 en adelante», solo **Hasta el mensaje** `4` es «hasta la parte 4».
- La parte que se está escribiendo es la siguiente a la última parte de la rama (una historia de 9 partes escribe la parte `10`). Un swipe o una
  regeneración escribe la parte que reemplaza.
- Las partes sin texto también cuentan, igual que en el esquema. Eliminar o insertar partes desplaza los números.
- Si **Desde el mensaje** es mayor que **Hasta el mensaje**, la entrada no se usa nunca.
- Una entrada fuera de su rango tampoco es incorporada por [otras entradas](#entries-brought-in-by-other-entries).
- La extensión [Lorebook VCS](../extensions/index.md) conserva el rango en las versiones de una entrada; la importación, la exportación y la clonación de un
  lorebook también lo conservan.

<a id="a-condition-for-an-entry"></a>

### Una condición para una entrada

La **Condición** es una plantilla, escrita como el [contenido de una entrada](#templates-in-entries), que Marginalia procesa antes de
cada parte. La entrada se usa solo cuando el resultado es **verdadero**: cualquier cosa excepto un resultado vacío, `0`, `false`, `no` y `off`
(en cualquier combinación de mayúsculas y minúsculas). Ve lo mismo que el contenido: el personaje del punto de vista, los personajes presentes, la escena, las
instrucciones del turno, la historia hasta ahora y las variables.

![Una entrada con una condición: la entrada se usa solo cuando Tomáš es el punto de vista y Mizuki está presente](../../images/lorebook-condition.png)

| Condición | La entrada se usa cuando |
|---|---|
| `{%{{{#if presentCharacters}}yes{{/if}}}%}` | el turno tiene personajes presentes |
| `{%{{{eval::povCharacter == "Fiora"}}}%}` | el punto de vista es Fiora (véase [Expresiones](../templates/macros.md#expressions)) |
| `{%{{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}}%}` | Fiora es el punto de vista y Mara está presente |
| `{%{{{getvar::revealed}}}%}` | la variable `revealed` tiene un valor (establecido por una parte anterior, véase [Referencia de macros](../templates/macros.md#variables)) |
| `{%{{{command::authors-note}}}%}` | el [comando](../commands/index.md) responde con algo (solo puede usarse un comando pensado para macros) |

Cómo funciona:

- Se comprueba después del interruptor de habilitación, el rango de partes y las etiquetas, y **antes del filtro**: una entrada cuya condición es
  falsa no se usa aunque su filtro coincida, y tampoco la incorporan [otras entradas](#entries-brought-in-by-other-entries).
- Una condición que **no se puede decidir** cuenta como falsa y la [vista previa](#preview-activation) explica por qué: no es una plantilla válida,
  usa un nombre que no existe (una errata), un comando que no existe o que no está pensado para macros, o se agotó el tiempo.
  El campo se pone en rojo mientras escribe en los dos primeros casos.
- Solo lee. Un `{%{{{setvar}}}%}` en una condición no cambia nada, ni para el prompt ni para las demás entradas, y los comandos son
  los que solo leen.
- Se procesa una vez por cada entrada y parte, de modo que `{%{{{random::yes::no}}}%}` no cambia de opinión entre la primera pasada y
  las pasadas de la profundidad de análisis.
- La [vista previa](#preview-activation) nombra las entradas cuya condición es falsa: *No usada: la condición es falsa*.

  ![La vista previa de la activación: la entrada de Mizuki no se usa porque su condición es falsa](../../images/lorebook-condition-preview.png)
- Todas las condiciones de una parte comparten **60 segundos**. Cuando se agotan, las condiciones que quedan cuentan como falsas
  (*condition failed*, timeout). Una condición que se está ejecutando no se detiene; el tiempo se comprueba antes de la siguiente.
- La importación y exportación de lorebooks, la clonación y la extensión Lorebook VCS conservan la condición.

<a id="entries-brought-in-by-other-entries"></a>

### Entradas incorporadas por otras entradas

Normalmente solo la solicitud de la parte activa entradas. Con una **profundidad de análisis** (el campo del
[lorebook](lorebooks.md#the-lorebook-editor); `0`, que es el valor predeterminado, la desactiva) se busca en el contenido de las entradas que
se activaron los filtros de las entradas que no se activaron, como si formara parte de la solicitud. Una entrada cuyo
filtro se encuentra allí se activa también. Esa es la **pasada 1**; el contenido de las entradas que activó se busca en la pasada 2,
y así sucesivamente, tantas pasadas como indique la profundidad de análisis (como máximo 5).

Por ejemplo, con una profundidad de análisis de `1`, una entrada *Captain Varro* (filtro `varro`) se activa por la solicitud, y su contenido
dice «...sirve al duque de Ostra». Una entrada *Ostra* (filtro `ostra`) se activa entonces también, aunque la solicitud nunca
mencione la ciudad. Con una profundidad de análisis de `2`, la entrada *Ostra* incorporaría a su vez una entrada sobre el puerto que menciona.

- Solo cuentan los **filtros**: una entrada que ya se usa porque no tiene filtro no necesita nada, y una entrada que está
  desactivada, o excluida por sus etiquetas, no se incorpora.
- El contenido en el que se busca es el texto de la entrada tal como está escrito; las plantillas que contiene no se ejecutan. En una entrada que se usa con su
  [versión corta](#short-versions), se busca en la versión corta.
- La **profundidad de análisis** del lorebook que **usa el libro** cuenta para sus propias entradas y para las entradas de sus sublorebooks. Un sublorebook
  puede tener una profundidad propia (**Profundidad de análisis como sublorebook** en su configuración; si está vacía, la del lorebook que usa
  el libro): sus entradas solo se encuentran entonces por el contenido de otras en las pasadas hasta esa profundidad, `0` nunca. Las pasadas que se hacen
  son tantas como indique la mayor profundidad. El campo de un sublorebook cuenta solo mientras es un sublorebook; cuando un libro lo usa
  directamente, cuenta su **Profundidad de análisis** normal.
- Una entrada con **No buscar otras entradas en su contenido** marcada puede activarse, pero no incorpora a nadie.
- Una entrada con **Solo a través de otras entradas** marcada nunca es encontrada por la solicitud: se usa solo cuando el contenido de una entrada
  que se usó contiene su filtro. Sin profundidad de análisis, o sin filtro, no se usa nunca; la
  [vista previa](#preview-activation) dice *No usada: se usa solo a través del contenido de otras entradas*.
- El orden en el prompt no depende de cómo se encontró una entrada, véase [Orden e inserción](#order-and-insertion).
- A las extensiones que cambian qué entradas se usan (véase [Extensiones](../extensions/index.md)) se les consulta también por las entradas
  que se incorporan.
<a id="preview-activation"></a>

## Vista previa de la activación

**Vista previa de la activación** (el botón con el ojo en la barra de herramientas del editor del lorebook y, en el teléfono, junto al botón de buscar y reemplazar) responde a la pregunta «¿qué entradas se usarían para este texto?» sin generar nada. Escribe el texto de la petición en **Texto del turno** (la escena, los personajes y las instrucciones, tal como los introducirías) y la tabla muestra todas las entradas del lorebook y de sus sublorebooks, en el orden en que se usan:

- una marca verde para las entradas que se usarían y una marca gris para las demás;
- el lorebook de la entrada, su **Orden**, la **Pasada** (vacía para las entradas que activó el texto, `1`, `2`... para las entradas incorporadas por [otras entradas](#entries-brought-in-by-other-entries));
- **Enviada como**: la entrada completa o su [versión corta](#short-versions) (también para una entrada cuyo filtro no se encontró);
- el **Motivo**: sin filtro, filtro encontrado en el texto, filtro encontrado en el contenido de otra entrada (con el filtro y la entrada), o por qué no: desactivada, la parte queda fuera de su rango, una etiqueta negativa del libro, el libro no tiene una etiqueta de la entrada, la condición es falsa o no se pudo decidir, no se encontró el filtro.

Las etiquetas también influyen, así que elige un libro en **Etiquetas del libro** para usar sus etiquetas (sin libro, no cuenta ninguna etiqueta). Ese libro también aporta las partes de su historia para las entradas que [miran dentro de la historia](#looking-into-the-story) (sin libro, solo buscan en el texto) y el número de la siguiente parte para las entradas [limitadas a algunas partes](#limiting-an-entry-to-some-parts) (sin libro, no se comprueba su rango). El texto que escribes es las instrucciones del turno para las [condiciones](#a-condition-for-an-entry); si hay un libro, también se usan sus variables y el punto de vista, los personajes presentes y la escena de su última parte (los comandos de una condición no se ejecutan en la vista previa). Debajo del texto, una línea indica cuántas entradas se usarían y unos cuántos tokens de lore suponen. Se usa la profundidad de análisis del lorebook.

En el [editor de pantalla completa](lorebooks.md#editing-in-full-screen) el ojo también está en la fila del nombre de cada pestaña de entrada: la vista previa se abre para esa entrada, su fila queda seleccionada y una línea sobre la tabla indica si se usaría y por qué, y esto cambia a medida que escribes. Cambia el filtro en la pestaña y luego pulsa **Actualizar** en la vista previa para ver el efecto.

![Vista previa de la activación de un lorebook](../../images/lorebook-preview-activation.png)

![La entrada de Mizuki entra con su versión corta, no se encontró su filtro](../../images/lorebook-short-version-preview.png)

**Límite de clasificación del contenido** muestra qué recibiría un modelo con ese límite: las entradas y secciones por encima de él se omiten, igual que en una generación con ese modelo. Vacío: sin límite.

La vista previa aplica solo las reglas de Marginalia: el texto es el que escribes (no la plantilla del prompt de usuario que lo rodea), y lo que una [extensión](../extensions/index.md) modifica mientras se genera una parte no forma parte de ella.

<a id="order-and-insertion"></a>

## Orden e inserción

Las entradas activadas se colocan en el prompt ordenadas por **Orden**, de menor a mayor. Las entradas con el mismo orden conservan el orden en que se crearon. Las entradas de todos los lorebooks incluidos se ordenan juntas.

**Modo de inserción** decide dónde va una entrada:

| Modo | Dónde |
|---|---|
| **En el bloque de lore** | En el bloque `{%{{{backgroundLore}}}%}` de la [plantilla maestra](../books/prompts.md#master-template): *World & lore context* en la plantilla por defecto, dentro del mensaje del sistema. Úsalo para el conocimiento de fondo. |
| **Antes del prompt de usuario** | Justo antes de la petición de la parte, al final del prompt. Es a lo que el modelo presta más atención. Úsalo con moderación, para lo que deba influir en esta parte concreta (el estado actual de un personaje, una regla para la escena). |

Las entradas se separan con una línea vacía. El lore cuenta para el [límite de contexto](../protocols.md#limits); con muchas entradas largas, cabe menos historia en el prompt.

<a id="templates-in-entries"></a>

## Plantillas en las entradas

El contenido de una entrada es una plantilla, como los [prompts del libro](../books/prompts.md#templates). Puede usar:

| Variable | |
|---|---|
| `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` | Las instrucciones de la parte. |
| `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` | Los ajustes narrativos del libro. |

y todas las [macros](../templates/macros.md). Por ejemplo, una entrada que se adapta al personaje del punto de vista:

{%{
```handlebars
Varro {{#povCharacter}}is seen through the eyes of {{.}}: {{/povCharacter}}a stern, scarred officer.
```
}%}

Todas las entradas activadas de una parte comparten sus variables en el orden de activación: una entrada puede `setvar` un valor que las entradas posteriores en el orden (y la plantilla maestra) leen con `getvar`.

Un error de sintaxis en el contenido se muestra debajo del campo. La entrada se guarda igualmente; hasta que se corrija, su contenido se usa como texto plano, sin procesar la plantilla.

<a id="tips"></a>

## Consejos

- Mantén las entradas cortas y factuales; el modelo no necesita prosa, necesita hechos.
- Una entrada por personaje, lugar o concepto, para que cada una pueda activarse por separado.
- Usa entradas siempre activas para el núcleo del mundo, filtros para el reparto y los lugares, y etiquetas para compartir un lorebook entre libros.
- Da una [versión corta](#short-versions) a las entradas largas de los personajes importantes, para que el modelo nunca olvide que existen.
- Comprueba qué se activó con **Mostrar el prompt** en una parte generada, o prueba un texto antes de escribir con la [Vista previa de la activación](#preview-activation).
- Usa la profundidad de análisis con moderación: una pasada basta para la mayoría de los libros, y cada pasada puede incorporar más lore del que querías.
