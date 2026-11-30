---
label: Real Language Translator
order: 3
---

# Real Language Translator

Permite que los personajes de tu historia hablen un **idioma real**: una historia ambientada en Japón puede estar escrita en inglés por ti y por el modelo, y el diálogo directo de los personajes se convierte en
japonés auténtico (kana y kanji, o romaji), con el inglés guardado detrás. Es el [Conlang Translator](conlang-translator.md) para un idioma que existe: la misma idea y las mismas
pantallas, sin léxico.

!!!
El texto de la historia contiene la **traducción**. Todo lo que lee la historia para dársela a un modelo (la siguiente generación, los resúmenes, el análisis del lorebook, las anotaciones, las demás extensiones)
lee el **inglés** a partir del cual se tradujo el diálogo, así que escribes y diriges la historia en inglés. Al hacer clic en un diálogo traducido se muestra el inglés.
!!!

!!!warning Trabajo en curso
Ya están la traducción de partes, de rangos y de frases, los ajustes, la pestaña del libro, el visor, la exportación y los [comandos](#commands). Una segunda pasada que pula la traducción,
varios idiomas reales en un mismo libro y un idioma por personaje no están; consulta [Limits](#limits).
!!!

<a id="the-idea"></a>

## La idea

1. Un **idioma** es un conjunto breve de reglas para el traductor: la **escritura** (kana y kanji, solo kana, romaji), si se escriben los **sufijos honoríficos** de los nombres, cómo se elige el
   **registro del habla** según la relación entre quien habla y quien escucha, cómo se escriben los **nombres** y cualquier otra cosa que quieras que se respete. El modelo ya conoce el idioma, así que
   no hay léxico. Los idiomas se guardan en tus ajustes, una sola vez, y puede usarlos cualquier número de libros.
2. Un **libro** (o una carpeta de libros) elige su idioma. Una parte se traduce **a mano** desde su menú, **por sí sola** cuando es definitiva, o **un rango cada vez**.
3. Una única petición al modelo por cada parte clasifica todos los diálogos directos (¿este personaje lo dice en el idioma, o en inglés?, ¿lo entiende quien escucha?) y traduce los que
   corresponde, con la voz y el registro que piden el personaje y la relación.
4. El inglés se conserva (en los datos del libro, como el *origen* del diálogo) y es lo que lee cualquier modelo. La traducción es el original: lo que cambies en ella a mano se mantiene, y una parte que
   hayas editado nunca se sobrescribe sin que lo sepas.

La extensión comprueba lo que puede sin coste: el diálogo citado debe estar en la parte, el idioma debe ser el del libro y la traducción debe estar en la **escritura** que pediste (una traducción
en romaji con kanji, o una solo en kana con kanji, se conserva y se *notifica*). No puede comprobar el japonés en sí: lee unas cuantas partes antes de lanzar una tanda larga.

<a id="languages"></a>

## Idiomas

Un idioma se edita en **Settings → Extension Settings → Real Language Translator**.

| Botón | |
|---|---|
| **Add** | Un idioma nuevo. Parte de uno de los **ajustes predefinidos** (japonés en kana y kanji, solo en kana, en romaji, u otro idioma), que rellena los campos; cambia lo que quieras. |
| **Edit**, **Delete**, **Move up**, **Move down** | El idioma seleccionado. Al borrar se pide confirmación. |
| **Duplicate** | Una copia independiente con un nombre nuevo. Un libro que elige un idioma lo comparte con todos los demás libros que lo eligen; hacer una copia es la manera de reservar un idioma para un solo libro. |

El editor tiene estos campos:

![Los idiomas en los ajustes](../../images/plugin-reallang-settings.png)

| Campo | |
|---|---|
| **Name** | Cómo lo llamas tú ("Japonés, romaji para la novela"). |
| **The language as the model names it** | La palabra con la que el modelo responde cuando un diálogo está en el idioma ("Japanese"); si se deja vacío: el nombre. |
| **Script** | *Kana and kanji*, *Kana only*, *Romaji (Latin letters)* o *Another script (not checked)*. |
| **Write the honorific suffixes of names** | san, sama, kun... |
| **Also write how it is read (romaji)** | El modelo escribe además la lectura de la traducción; la ventana emergente la muestra encima del inglés. |
| **Politeness and speech level**, **Names of people and places**, **Other rules** | Textos breves para el traductor. Los ajustes predefinidos de japonés traen un texto para los dos primeros (forma llana entre iguales cercanos, forma cortés con desconocidos, keigo hacia superiores; los nombres extranjeros en katakana). |

![El editor de un idioma](../../images/plugin-reallang-editor.png)

Debajo de la lista están las opciones que los libros y las carpetas **heredan** de ti: el idioma, si una parte se traduce por sí sola, y el modelo y el protocolo de la traducción. Pulsa **Save** en la
pantalla de Settings para conservar los cambios.

<a id="choosing-the-language-of-a-book"></a>

## Elegir el idioma de un libro

La pestaña **Prompts** de la ventana del libro, en *Extension Settings*, tiene los campos de la extensión; la ventana de la carpeta tiene los mismos. Vacío significa *heredar*: de la carpeta superior y, después, de tus ajustes.

| Campo | |
|---|---|
| **Language of the speech** | El idioma al que se traduce el libro. Vacío: el libro no se traduce. |
| **Translate a new part by itself** | Una parte se traduce cuando es definitiva: después de una generación, después de la anotación y la reescritura automáticas si el libro las tiene, como un paso de [lo que sigue a la parte](../books/story-editor.md#what-follows-a-generated-part) (el panel de las ejecuciones lo muestra y su botón **Stop** lo detiene). |
| **Model of the translation**, **Protocol of the translation** | Vacío: el modelo y el protocolo del libro; si no, tus valores por defecto. |
| **Readers of the published book see** | Lo que muestra el [visor](#what-the-reader-sees). |

![Los campos de un libro](../../images/plugin-reallang-book.png)

<a id="the-real-language-tab-of-the-book"></a>

## La pestaña Real language del libro

La ventana de la historia tiene una pestaña **Real language** (en el mismo panel que los capítulos y el lorebook) para el idioma de *este* libro, con **Refresh** para volver a leerlo.

![La pestaña Real language de la historia, con los hablantes y su comprensión](../../images/plugin-reallang-tab.png)

**Speakers.** Quién habla el idioma **en este libro** (un libro con [más de un idioma](#more-than-one-language-in-a-book) tiene una pestaña *Speakers* para cada uno). Por defecto lo habla todo el mundo salvo los personajes de la lista (o solo los de la lista). El texto de la historia prevalece sobre esto ("dijo ella en inglés",
"el guardia no entendió ni una palabra"). De cada personaje anota el **género** y la **voz**: el registro del habla depende de ello. Escribe aquí la edad, el rango y cómo habla el personaje con
los demás ("un oficial joven, cortés con sus superiores, directo con los amigos"): eso es lo que permite al traductor elegir entre la forma llana y el keigo. Los hablantes pertenecen al libro.

Cada personaje puede tener además un nivel de **comprensión**: *understands nothing*, *knows a few words*, *follows most of it* o *follows everything*. Déjalo vacío (o en *follows everything*) y no se
dice nada a los modelos. Úsalo para quienes oyen el idioma sin hablarlo: *Tomáš: understands nothing (Japanese)*, *Otros aldeanos: follows most of it* (el nombre es solo texto, así que sirve para un grupo). Los niveles son
**fijos para todo el libro** y se entregan a los modelos como información; lo que un personaje haga con ella depende del modelo, y siempre puedes añadir más en las instrucciones ("Tomáš no entiende lo que dicen").
Llegan a los modelos de dos maneras: el **modelo de la historia** recibe un mensaje breve con los niveles (insertado en el prompt igual que la Author's Note; la casilla situada encima de la lista permite desactivarlo y el número indica a cuántos
mensajes del final se coloca), y el modelo que **revisa una parte** (*Annotate with AI*) los recibe como una sección de los hechos, de modo que puede señalar a un personaje que reacciona a palabras que no puede entender. Si prefieres
colocar el texto tú, desactiva la inserción y usa la [macro](../templates/macros.md#commands) {%{`{{command::reallang-understanding}}`}%} en una plantilla; admite una lista opcional de los personajes que se deben incluir.

**Languages.** Los demás idiomas del libro, además del que indica su campo **Language of the speech**: consulta [más abajo](#more-than-one-language-in-a-book).

**Quick translate.** Escribe un texto en inglés, si quieres quién lo dice y a quién, y pulsa **Translate**: el modelo lo traduce con las reglas del idioma (si hay varios idiomas, elige
cuál). No se escribe nada en la historia; copias la traducción.

**Glossary.** Cómo se escriben en el idioma los nombres y las palabras especiales de la historia (una [sección más abajo](#the-glossary-of-names-and-special-words)); hay una pestaña *Glossary* para cada idioma del libro.
<a id="the-glossary-of-names-and-special-words"></a>

## El glosario de nombres y palabras especiales

Sin un glosario, el modelo vuelve a elegir en cada parte cómo se escribe un nombre: `Saellen` es `サエレン` en una parte y se queda en letras latinas en la siguiente, `Tomáš` se convierte en `トマーシュ` o en `トマシュ`. El glosario fija la elección una sola vez. Una entrada tiene

- la **palabra** tal como la escribe la historia (`Saellen`, `witch`), que es la clave de la entrada; las mayúsculas y minúsculas no importan;
- **cómo se escribe** en el idioma (`サエレン`, `魔女`), o *keep it as it is* (dejarla como está) para un título, un lugar o un término inventado que no se traduce;
- **cómo se lee** (opcional, para un idioma con lectura: `魔女` se lee `ウィッチ`), y una **nota** para el traductor (el tratamiento honorífico que recibe el personaje, el orden del apellido);
- si **se aplica**.

**Tres niveles, combinados.** El glosario de un idioma existe en tres niveles: el **idioma** (en su editor, en *Settings → Extension Settings*: los nombres y términos de todos los libros en este idioma), las **carpetas** en las que está el libro (una serie define los nombres que comparten sus libros; las carpetas se anidan) y el **libro** (el suyo propio, el que más se usa). El modelo recibe la *unión*; para una misma palabra **gana el nivel más cercano**, así que un libro puede escribir un nombre de otra manera que su carpeta. La pestaña *Glossary* de la pestaña *Real language* los muestra todos con el nivel del que procede cada entrada y modifica una entrada allí donde está. Una palabra de un nivel superior que este libro no deba usar se **desactiva para este libro** (una entrada del libro que está desactivada; actívela de nuevo del mismo modo, o bórrela para recuperar la palabra del nivel superior). Una entrada del libro puede **subirse** a una carpeta o al idioma cuando resulta ser común. El glosario de una carpeta y el de un libro se guardan **para cada idioma** del libro, porque un nombre se escribe de manera distinta en cada idioma.

**Qué hace la traducción con él.** El glosario forma parte de la petición, así que el modelo escribe las palabras tal como figuran en la lista. Un glosario de hasta 100 entradas va entero en cada petición (un servidor que guarda el prompt en caché lo lee una sola vez); uno más grande va con las entradas que tiene la parte. Después de la respuesta, el plugin lo **comprueba**: un diálogo cuyo inglés tiene una palabra del glosario pero cuya traducción no la escribe como dice el glosario se conserva y **se notifica** (decide el autor). Un nombre para el que el modelo **tuvo que elegir** una forma escrita, y que el glosario no incluye, se añade al glosario del libro como **propuesta** (la columna *Status* dice *Proposed*; una pestaña *Glossary* abierta lo muestra de inmediato): el modelo lo usa a partir de entonces, y *Accept* indica que usted lo ha revisado, o *Edit* lo cambia. Una palabra que ya exista en cualquier nivel (aunque esté desactivada) nunca vuelve a proponerse.

![El glosario del libro: las entradas de los tres niveles, un nombre que propuso el modelo espera a ser aceptado](../../images/plugin-reallang-glossary.png)

![Una entrada del glosario](../../images/plugin-reallang-glossary-entry.png)

![El glosario al final del editor de un idioma](../../images/plugin-reallang-editor-glossary.png)

Sus comandos están en la tabla de más abajo. Una parte que un libro tradujo antes de que existiera el glosario conserva su traducción; tradúzcala de nuevo para usar el glosario.

<a id="extracting-the-words-by-model"></a>

## Extraer las palabras con el modelo

Escribir el glosario a mano es lento en un libro largo. La pestaña **Word extraction** (junto a las pestañas del glosario de la pestaña *Real language*) hace que el modelo lea un **intervalo de partes** y enumere los nombres y palabras especiales que encuentre, con la forma que tiene cada uno en el idioma. Todo lo que encuentra y que el glosario todavía no tiene se añade al glosario del libro como **propuesta**: el modelo lo usa desde la siguiente petición, y usted lo acepta, lo edita o lo borra en la pestaña *Glossary*. Nada cambia en la historia.

![La pestaña Word extraction después de una ejecución: los términos que encontró el modelo están en el glosario como propuestas](../../images/plugin-reallang-extraction.png)

- **Language.** Cuando hay más de un idioma en el libro, el idioma para el que es el glosario.
- **Prompt.** Instrucciones para el modelo: qué buscar y cómo se escribe cada clase de palabra en el idioma. Elija uno de la biblioteca, o *None: only my specification*. El plugin trae un prompt para japonés (lugares y organizaciones del mundo real en su forma japonesa habitual, nombres extranjeros inventados en katakana, nombres japoneses en kanji con la lectura, términos acuñados del mundo como kanji con una lectura en katakana, *gikun*); está marcado como *built-in* y siempre está ahí.
- **Specification.** Texto libre para *este* libro, añadido después del prompt: qué dejar fuera (personajes secundarios), cómo escribir aquí una clase de palabra, una grafía que usted quiera. Sin prompt, es todo lo que se le dice al modelo.
- **From part / To part**, y después **Extract the words**. Las partes se leen una tras otra (una parte son minutos del tiempo de un modelo lento), la pestaña muestra *Part 3 of 12*, y **Stop** detiene la ejecución después de la parte que se está leyendo. Una parte que falla se cuenta y la ejecución continúa; un libro sin idioma, sin modelo, o sin prompt ni especificación, termina la ejecución.

Las palabras que el glosario ya tiene (en cualquier nivel, aunque estén desactivadas) se le indican al modelo y no vuelven a proponerse, así que una segunda ejecución sobre el mismo intervalo añade solo lo nuevo. La *categoría* en la que el modelo puso un término («Fictional coined term / gikun») se escribe en la nota de la entrada. Usted no tiene que describir la salida: el plugin pide un formato fijo, diga lo que diga el prompt.

**La biblioteca de prompts.** *Settings → Extension Settings → Real Language Translator* tiene la lista **Extraction prompts**: sus propios prompts con un nombre y las instrucciones, para añadir, editar, borrar y reordenar. **Copy a built-in prompt** pone en su lista una copia del incorporado para que la modifique. Los prompts le pertenecen a usted, no a un libro; un libro recuerda cuál eligió y su especificación.

![La biblioteca de prompts de extracción en los ajustes](../../images/plugin-reallang-prompts.png)

<a id="more-than-one-language-in-a-book"></a>

## Más de un idioma en un libro

Una historia con hablantes de japonés y de coreano necesita los dos. Un libro nombra **un primer idioma** (el campo de arriba, que una carpeta o sus ajustes también pueden dar) y la pestaña **Languages** añade **otros idiomas**
de su biblioteca, uno a uno, y los vuelve a quitar.

- **Cada idioma tiene sus propios hablantes**, en una pestaña propia. El primer idioma lo hablan todos excepto los personajes que usted liste, como antes; **un idioma que usted añade empieza como «only the listed characters
  speak it» sin nadie en la lista**, así que no se le pide nada hasta que usted indique quién lo habla. Liste un personaje como excepción del primer idioma cuando el suyo sea otro idioma, o al primer idioma
  también se le pedirá su diálogo (un diálogo que reclaman dos idiomas se queda con el que se pide primero). Un personaje puede hablar más de un idioma (inclúyalo en ambos; el texto de la parte le dice al modelo en cuál
  está cada diálogo).
- **Una petición para cada idioma**: las reglas y las notas de un solo idioma, y solo los diálogos de sus hablantes. Una parte con diálogos en dos idiomas requiere dos peticiones, una tras otra; la segunda
  lee la parte con el inglés de los diálogos de la primera y deja esos diálogos traducidos. Una parte cuyo punto de vista y personajes presentes están todos fuera de los hablantes de un idioma no se pide para
  ese idioma (una parte que no nombra a ningún personaje se pide para todos los idiomas que tienen hablantes).
- **Un pasaje sabe cuál es su idioma.** **Translate dialogs (real language)** de nuevo para un idioma deja intactos los diálogos de los otros, y **Put the English back** puede aplicarse a un idioma o a todos.
- **Los menús preguntan qué idioma** cuando el libro tiene más de uno: el menú de una parte (uno de los idiomas o *All languages*) y el clic derecho sobre una frase seleccionada (un idioma).
  **Translate parts** tiene un campo *Language* (todos los idiomas por defecto); *the parts that are not translated* significa «no traducidas a ese idioma».
- **La ejecución automática** traduce una parte nueva a todos los idiomas cuyos hablantes puedan estar en ella.
<a id="translating"></a>

## Traducción

- **A mano:** el menú de una parte tiene el submenú **Translate** (el clic derecho sobre el texto también lo tiene), y en él **Translate dialogs (real language)** (estos elementos y **Translate parts (real language)** solo aparecen en un libro que tenga un idioma de este plugin). Una parte que ya está traducida se vuelve a traducir **desde su inglés**. Un libro con más de un idioma pregunta primero [cuál](#more-than-one-language-in-a-book).
- **Automáticamente:** con **Translate a new part by itself**, una parte generada se traduce en cuanto es definitiva. Al *regenerar* una parte, esta recibe un inglés nuevo y se elimina la traducción antigua.
- **Seguir una traducción.** La traducción de una parte (a mano, de una selección o automática) no bloquea la página: aparece en el [panel de las ejecuciones](../books/story-editor.md#the-panel-of-the-runs), abajo a la izquierda, con el final del **razonamiento** del modelo o de su **respuesta** a medida que llegan, y un botón **Stop**. Mientras tanto la parte muestra *Translating the speech of the part...*, y nada más puede traducirla. **Stop** cancela la petición al instante y no inicia ninguna otra; con varios idiomas, los que se escribieron antes se quedan traducidos. La traducción de un [intervalo](#translating) tiene su propia ventana, que permanece abierta junto a la historia.
- **Diálogos que el modelo pasó por alto:** a veces una traducción deja algún diálogo en inglés. **Translate → Translate missing dialogs (real language)**, en el menú de una parte, traduce solo los diálogos que siguen en inglés y deja como están los ya traducidos; con texto seleccionado, la opción del clic derecho **Translate → Translate missing dialogs in selection (real language)** hace lo mismo con los diálogos que toca la selección. Al modelo se le envía la parte tal como está, con los diálogos traducidos incluidos, y se le piden solo los que siguen en inglés, de modo que la ejecución es más barata que traducir la parte entera. No se escribe nada más que diálogos, así que no sirve para traducir una frase que el modelo no considere diálogo: para eso usa *Translate selected text*.
- **Una frase que escribiste:** selecciónala en el texto de una parte, haz clic derecho y elige **Translate → Translate selected text (real language)**. El modelo la traduce teniendo en cuenta la historia que la rodea; el inglés se
  conserva como original. Se rechaza una selección que contenga un diálogo traducido.
- **Un intervalo:** **Translate parts (real language)**, en el menú de herramientas de la historia, abre una ventana que permanece abierta junto a la historia: *Translate the parts that are not translated*, *Translate the
  translated parts again* o *Put the English back*, de una parte a otra, con un botón **Stop**.

![La ventana que traduce un intervalo de partes](../../images/plugin-reallang-range.png)

Una traducción se guarda como cualquier cambio del texto: el historial de la parte recibe una versión, la parte **no se marca como editada** y el inglés se conserva. **Un diálogo que cambiaste a mano se
deja como está** cuando la parte se vuelve a traducir o se devuelve al inglés, porque contiene tus palabras.

<a id="what-the-reader-sees"></a>

## Lo que ve el lector

Un diálogo traducido lleva una **línea de puntos**; al hacer clic sobre él se muestra el inglés en una ventana emergente: la lectura (cuando el idioma la pide), quién lo dijo y si quien escucha no lo entiende, y una
nota en rojo cuando editaste la traducción después de que se hiciera.

**Edit the source** (un botón de la ventana emergente, solo en tus propias vistas) abre una ventana con la traducción tal como la tiene la historia y el inglés que leen los modelos. Úsalo cuando un hablante nativo haya corregido
a mano el japonés y el inglés ahora diga otra cosa, o cuando el modelo haya entendido mal el inglés. Al guardar, el diálogo recibe su nuevo inglés, se toma la traducción tal como está ahora como aquella a la que corresponde ese inglés
(la nota en rojo desaparece) y los modelos leen el nuevo inglés en su lugar. El texto de la parte no cambia. `reallang-edit-source` hace lo mismo desde la línea de comandos.

**Search and replace in the sources** (el botón con las flechas, en la parte superior de la pestaña *Real language*) abre la ventana de búsqueda y reemplazo de la aplicación sobre los originales en inglés de los diálogos traducidos
de la rama activa (texto sin formato o una expresión regular). Solo cambian los originales; las palabras de la propia traducción se reemplazan con la búsqueda y reemplazo del libro.

![La ventana que edita el original de un diálogo](../../images/plugin-reallang-source.png)

![Búsqueda y reemplazo sobre los originales en inglés de los diálogos](../../images/plugin-reallang-search-replace.png)

![Un diálogo traducido con el inglés en una ventana emergente](../../images/plugin-reallang-story.png)

El [libro publicado](../books/publishing.md) lo muestra como pida el libro, con **Readers of the published book see**: *the translation, the English on click* (la opción predeterminada), *the translation
only* (el inglés nunca se envía al navegador del lector) o *the English only*.

<a id="exporting"></a>

## Exportación

Cuando el libro tiene diálogos traducidos, el cuadro de diálogo de [exportación](../books/export.md) tiene el campo **Translated speech (real language)**: *the translation as it is*, *the English only*, *the translation with
the English in footnotes* o *the English with the translation in footnotes*. Una exportación nunca cambia el texto guardado del libro.

![El cuadro de diálogo de exportación con los diálogos traducidos](../../images/plugin-reallang-export.png)

<a id="together-with-the-conlang-translator"></a>

## Junto con Conlang Translator

Un libro puede tener ambas cosas: un idioma inventado para los elfos y japonés para el pueblo. Cada plugin tiene sus propios hablantes, su propio ajuste de idioma y sus propios pasajes, y los pasajes de uno y otro no se
interfieren. El inglés que lee cualquier modelo recupera los dos. La [exportación](../books/export.md) combina las notas al pie de ambos en una sola numeración, y el visor dibuja los diálogos de los dos en la misma página. Pon
el mismo valor en **Readers of the published book see** para ambos: cada página se dibuja una sola vez, por el plugin que llega primero a ella.
<a id="commands"></a>

## Comandos

Todo lo que hacen las pantallas es también un comando, para la [línea de comandos](../commands/index.md) y para los [agentes](../agents.md). A un idioma se hace referencia por su **nombre** (no importan las mayúsculas) o por su id; a una parte, por su identificador o
su posición en la rama activa (la primera parte es la 1).

| Comando | |
|---|---|
| `reallang-list`, `reallang-create`, `reallang-update`, `reallang-delete` | La biblioteca. `reallang-create` admite un `preset` (`ja-kana-kanji`, `ja-kana`, `ja-romaji`, `other`). `reallang-delete` pide confirmación. |
| `reallang-set-book-language` | El idioma del libro abierto (el campo **Language of the speech** de sus *Extension Settings*). |
| `reallang-add-book-language`, `reallang-remove-book-language` | Los demás idiomas del libro abierto. Al quitar uno, se pide confirmación al usuario. |
| `reallang-status` | El idioma del libro y qué partes están traducidas. |
| `reallang-translate-part`, `reallang-translate-range`, `reallang-translate-sentence`, `reallang-translate-text`, `reallang-revert-to-source` | Traducir: una parte (`missingOnly` traduce solo los diálogos que siguen en inglés, `within` cita un pasaje para limitarlo a ese), un rango (`mode` *new* o *again*), una frase de una parte, un texto que solo se devuelve, y la vuelta al inglés. Con el `language` opcional se refieren a un solo idioma del libro (por defecto a todos; para una frase o un texto, al primero). |
| `reallang-glossary`, `reallang-glossary-set`, `reallang-glossary-remove`, `reallang-glossary-accept`, `reallang-glossary-switch`, `reallang-glossary-move` | El [glosario](#the-glossary-of-names-and-special-words) del libro abierto en un idioma: leer las entradas combinadas con su nivel, añadir o cambiar una entrada en un `level` (`language`, `folder` con el nombre `folder`, `book`), quitar una (pide confirmación), aceptar las propuestas, desactivar o activar para el libro una palabra de un nivel superior, subir de nivel una entrada del libro. |
| `reallang-extract-terms`, `reallang-extraction-set` | La [extracción de palabras](#extracting-the-words-by-model): `reallang-extraction-set` elige el `prompt` y escribe el `specification` del libro abierto (lo que se omite se mantiene), `reallang-extract-terms` lee las partes from..to y propone los términos para el glosario del libro (`language` para el idioma). |
| `reallang-extraction-prompts`, `reallang-extraction-prompt-set`, `reallang-extraction-prompt-remove` | La biblioteca de prompts de extracción: listar los incorporados y los tuyos, añadir o cambiar uno (si se nombra uno incorporado, se hace una copia), quitar uno (pide confirmación). |
| `reallang-edit-source` | Define el original en inglés de un diálogo traducido (`part`, `speech` según la numeración de `reallang-list-passages`, `source`); la traducción tal como está ahora pasa a ser la que le corresponde. Sustituye al original anterior. |
| `reallang-get-source`, `reallang-list-passages` | Lectura: el texto de una parte tal como lo leen los modelos (el inglés), y los diálogos traducidos de una parte con su lectura y su inglés. |
| `reallang-speakers`, `reallang-set-speakers-mode`, `reallang-set-speaker`, `reallang-remove-speaker` | Quién habla el idioma en el libro abierto (`language` nombra uno de los idiomas del libro, por defecto el primero); `reallang-set-speaker` también fija el nivel de `understands`. |
| `reallang-set-understanding-prompt` | Si los niveles de comprensión se insertan automáticamente en el prompt de la historia, y a cuántos mensajes del final. |
| `reallang-understanding` | Quién no entiende qué idioma, en forma de texto, para la [macro](../templates/macros.md#commands) {%{`{{command::reallang-understanding::<characters>}}`}%} (los personajes son opcionales). |

Un idioma son unas pocas líneas de reglas y no tiene copia de trabajo durante la ejecución de un agente (el Conlang Translator copia un idioma con su léxico): un agente que crea o cambia un idioma modifica tu biblioteca de inmediato. Los hablantes,
los ajustes del libro y los pasajes son del libro, y la copia del libro que usa la ejecución los incluye.

<a id="limits"></a>

## Limitaciones

- **La calidad depende del modelo.** La cortesía es la parte difícil del japonés; las reglas y las notas sobre los personajes la guían, y unas cuantas partes leídas por una persona permiten decidir si bastan.
- **Los hablantes deciden qué idiomas se piden**, a partir del punto de vista y de los personajes presentes en una parte. Un idioma con la lista de hablantes definida puede pasar por alto el diálogo de un personaje que la parte no
  nombra; dentro de una petición, decide el texto de la parte.
- **No hay una segunda pasada** que reescriba una traducción para que suene natural, y todavía no hay comprobación mediante retrotraducción.
- **No hay furigana.** La lectura es una línea en la ventana emergente, no texto ruby en la página.
- **Una parte que tradujo el otro plugin de traducción** la lee este modelo con esa traducción en el texto (no con su inglés); solo se le indica que ese diálogo está en otro idioma.
- **Un teléfono** tiene el panel y el editor; el lado de la historia (menús, ventana de rango, clic en la historia) no se ha probado ahí.
