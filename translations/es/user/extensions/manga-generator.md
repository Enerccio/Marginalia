---
label: Generador de manga
order: 8
---

# Generador de manga

Convierte tu historia en un manga: el modelo adapta partes del libro a un guion de páginas y viñetas, y después escribe etiquetas para generar imágenes de cada viñeta, listas para Stable Diffusion, Forge, Midjourney y similares. También puede traducir el guion a otro idioma. Es una adaptación de la extensión
[MangaGenerator](https://github.com/Enerccio/SillyTavern-MangaGenerator) de SillyTavern.

<a id="opening-it"></a>

## Cómo abrirlo

Elige **Manga Generator** en el menú de ajustes (⚙) del [editor de historias](../books/story-editor.md). Se abre una ventana grande;
no se añade nada a la pantalla de la historia. Puedes arrastrar la ventana y cambiar su tamaño.

## Mangas

Un libro puede tener varios mangas, que aparecen como pestañas en la parte superior de la ventana. Los botones situados junto a las pestañas permiten añadir un manga (+),
cambiarle el nombre, moverlo a la izquierda o a la derecha y eliminarlo. Cada manga se guarda con el libro, así que está incluido en las copias de seguridad y en las copias del libro.

Debajo de las pestañas están los ajustes del manga abierto:

| Ajuste | Qué hace |
|---|---|
| Modelo y protocolo | A dónde se envían las peticiones. Por defecto, los del propio libro; se recuerda la última elección. |
| Presupuesto de tokens | La longitud del guion que se le pide al modelo (`{{tokenBudget}}` en el prompt). |
| Partes por sección | Cuántas partes de la historia adapta una sección nueva. |
| Contexto anterior / posterior | Cuántas partes más, antes y después de esas, entrega una sección nueva al modelo como trasfondo. |
| Prompt del guion, prompt de las etiquetas | Sustituyen los prompts integrados en este manga. **Reset to default** recupera el texto integrado. |
| Reglas adicionales | Se insertan en lugar de `{{additionalRules}}` en el prompt del guion, para tus propias reglas (sin efectos de sonido, un estilo...). |
| Traducción | El idioma al que se traducen los guiones, qué se traduce, tus requisitos, *Auto-translate* y el prompt de traducción; consulta [Traducción](#translation). |
| Copiar todo | Copia al portapapeles todos los guiones del manga, después todas las traducciones y después todos los textos de etiquetas. |
| Modo continuo | Genera el manga por sí solo; consulta [Modo continuo](#continuous-mode). |

<a id="settings"></a>

## Ajustes

*Settings → Extension Settings → Manga Generator Settings* contiene los valores con los que empieza un manga **nuevo**: el presupuesto de tokens, las partes por
sección, el contexto anterior y posterior, el prompt del guion, el prompt de las etiquetas y las reglas adicionales, los ajustes de traducción
(idioma de destino, qué traducir, requisitos de traducción, *Auto-translate* y el prompt de traducción), además de un texto que se coloca antes de cada
petición, para las instrucciones que valen para todos tus mangas. Un prompt que se deja vacío o sin cambios es el integrado. Los mangas que ya hayas creado
conservan sus propios ajustes. El panel se guarda con el botón **Save** de la página *Settings*.

<a id="sections"></a>

## Secciones

**Add section** añade una sección para las partes de la historia que siguen a la última sección (la primera empieza en la parte 1).
Las partes se numeran a partir de 1, como en el esquema. Una sección muestra:

- **Adapt from part / to part**: las partes que el modelo convierte en viñetas,
- **Context from part / to part**: las partes que el modelo lee; las que quedan fuera del intervalo adaptado son solo trasfondo
  (sucesos anteriores o lo que viene después), y se le indica al modelo que no las adapte. Cambia cualquiera de los cuatro números siempre que
  quieras un fragmento distinto.

Cada sección tiene tres vistas, **Script**, **Tags** y **Translation**:

1. **Generate script** va escribiendo el guion en la sección a medida que se genera. El razonamiento de un modelo de razonamiento se muestra encima
   (*Thought for 12.3 s*). El guion continúa la numeración de páginas de la sección anterior y no repite lo que ese
   guion ya cubre.
2. Cambia a **Tags** y pulsa **Generate tags**: para cada viñeta del guion, etiquetas de los personajes y de la escena.
3. Cambia a **Translation** y pulsa **Translate**: el guion en el idioma del manga; consulta [Traducción](#translation).

![La ventana del Generador de manga con el guion de una sección](../../images/plugin-manga.png)

Cada texto se puede **editar** a mano (el lápiz) y **copiar**, y una generación se puede detener con **Abort**: se conserva lo que el modelo
haya escrito hasta ese momento. Las secciones se generan de forma independiente, así que puedes iniciar varias; mientras algún modelo esté escribiendo, no se pueden
eliminar secciones ni modificar los mangas.

![La misma sección en la vista Tags](../../images/plugin-manga-tags.png)

**Override** da a una sección su propio prompt del guion, prompt de las etiquetas o reglas adicionales, o un **Rules addendum** que se añade a
las reglas del manga en lugar de sustituirlas. El ojo muestra la petición exacta que recibiría el modelo, con su tamaño.

<a id="translation"></a>

## Traducción

La traducción es una pasada independiente: lee el guion de una sección (tal como está en ese momento, incluso si lo has editado) y lo vuelve a escribir en
otro idioma. Las etiquetas no se traducen, ya que los generadores de imágenes leen etiquetas en inglés. **Translation**, en los ajustes del manga,
define lo siguiente:

![La traducción de un manga: alemán, solo diálogos, con requisitos](../../images/plugin-manga-translation-settings.png)

| Ajuste | Qué hace |
|---|---|
| Idioma de destino | El idioma en el que se escribe la traducción, nombrado tal como debe leerlo el modelo: *inglés*, *portugués de Brasil*, *japonés*... No se traduce nada mientras esté vacío. |
| Qué traducir | **Dialogue only**: las frases que los personajes dicen en voz alta; **Everything on the page**: los diálogos, los pensamientos, los cartuchos de texto, los carteles y los efectos de sonido, es decir, lo que el lector ve rotulado en la página; **The whole script**: además, los títulos de las páginas, las etiquetas, las notas de composición y de cámara y las descripciones de las viñetas. Lo que no se traduce queda como está en el guion. |
| Requisitos de traducción | Tus propios requisitos, que se insertan en lugar de `{{translationRules}}` en el prompt de traducción: cómo traducir los nombres (conservarlos, transcribirlos, usar una forma concreta), si se mantienen los honoríficos como *-san*, cómo expresar un término propio del mundo. |
| Traducción automática | Cuando está activada, la traducción se ejecuta sola justo después de generar un guion (con *Generate script* o con el modo continuo). Cuando está desactivada, traduces cada sección con **Translate** en su vista *Translation*. |
| Prompt de traducción | Sustituye el prompt de traducción integrado en este manga. Se reemplazan `{{targetLanguage}}`, `{{translationScope}}` (las instrucciones de *What to translate*) y `{{translationRules}}`. |

La petición de traducción incluye el guion de la sección y la traducción de la sección anterior, para que los nombres y los
términos se traduzcan igual en todo el manga; no incluye texto de la historia ni lore. Cada sección se traduce con el modelo
y el protocolo del manga. La traducción se puede editar, copiar y detener igual que el guion, y el ojo muestra su petición.

![La vista Translation de una sección: sus diálogos en alemán](../../images/plugin-manga-translation.png)

<a id="continuous-mode"></a>

## Modo continuo

**Continuous mode** (junto a *Add section*) permite que el manga se escriba solo, un tipo de texto cada vez, de modo que el modelo recibe el mismo prompt
una y otra vez (y un servidor que mantenga una caché de prompts puede reutilizarlo: el guion, las etiquetas y la traducción tienen cada uno su propio
[identificador de sesión](../prompt-cache.md)). Elige qué genera en la casilla situada junto al botón:

- **Scripts only**: recorre las secciones en orden y genera el guion de cada sección que no lo tenga (una sección que ya tiene
  guion se deja como está). Cuando todas tienen uno, añade una sección para las siguientes partes de la historia (como hace *Add section*, con
  las *Parts per section* y el contexto del manga), genera su guion y continúa, hasta que a la historia no le queden partes para otra
  sección.
- **Tags only**: genera las etiquetas de cada sección que tiene guion pero no etiquetas. No añade secciones; termina cuando todos los guiones tienen
  sus etiquetas.
- **Translations only**: traduce el guion de cada sección que tiene guion pero no traducción, igual que *Tags only*. Necesita el
  idioma de destino.

Con *Auto-translate* activado, *Scripts only* traduce cada guion que escribe antes de pasar a la sección siguiente.

En cualquiera de estos casos, termina cuando pulsas **Stop continuous mode** (el botón se convierte en este; se conserva lo que el modelo haya escrito hasta ese momento). Un fallo
del modelo, una sección sin texto en sus partes o una respuesta vacía también lo detienen, con un mensaje. Mientras está en marcha, las secciones no se pueden
generar ni cambiar a mano, y los mangas no se pueden modificar. Si cierras la ventana mientras está en marcha, se pliega en el [panel de ejecuciones](../books/story-editor.md#the-panel-of-the-runs) y continúa; si lo cierras allí, se detiene. La vista se desplaza hasta cada sección en la que trabaja. Para obtener los guiones y las etiquetas, ejecuta primero *Scripts only* y después *Tags only*.
<a id="the-lore-and-the-size-of-the-context"></a>

## El lore y el tamaño del contexto

El modelo recibe el texto de las partes de la sección y, junto con él, el lore que ese texto pide: las entradas del lorebook del libro (y de sus
sub-lorebooks) cuyos filtros aparecen en ese texto, encontradas como en una generación, incluida la profundidad de búsqueda. También llegan las entradas que están
siempre activas. Así, los personajes y lugares de esas partes llegan al modelo con sus descripciones, que las etiquetas de imagen
necesitan.

Todo ello tiene que caber en el **tamaño de contexto** del modelo: el contexto de la IA y del protocolo, menos el espacio para la
respuesta. Cuando las entradas no caben, se dejan fuera las últimas (un aviso indica cuántas; el ojo también lo muestra): reduce la sección
o acorta el lore. Una petición que no cabe ni siquiera sin el lore se envía de todos modos, con una advertencia.

<a id="what-is-different-from-sillytavern"></a>

## Qué es distinto respecto a SillyTavern

- Un mensaje de chat es una **parte** de la historia; no hay nombres delante de los mensajes, ni persona ni ficha de personaje:
  los personajes salen del lorebook.
- El «trigger» de la información del mundo de la extensión no es necesario: el propio texto activa el lore.
- El tamaño del contexto se toma de la IA y del protocolo; no hay ningún ajuste para ello.
- Una sección nueva abarca 3 partes con 1 parte de contexto a cada lado, ya que una parte de una historia es mucho más larga que un mensaje de chat.
  Cámbialo en los ajustes (más abajo).
- Las pestañas se mueven con los botones de flecha, no arrastrándolas.
