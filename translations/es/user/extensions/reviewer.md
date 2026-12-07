---
label: Reviewer
order: 2
---

# Reviewer

Permite que el modelo reseñe lo que has escrito: reacciones de lectores, la crítica de un editor, una revisión de continuidad, lo que le pidas. Las reseñas se guardan con la parte, junto a la historia, y nunca pasan a formar parte del libro.

![Reseña de una parte de la historia](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Reseñar una parte

El menú (☰) de cada parte en el [editor de historias](../books/story-editor.md) incluye un submenú **Review**:

| Elemento | |
|---|---|
| **View / Generate Review** | Abre el cuadro de diálogo de reseñas. Si la parte aún no tiene ninguna reseña, se genera una de inmediato. |
| **Advanced Options** | Abre las [opciones avanzadas](#advanced-options) y después genera una reseña con ellas. |
| **Delete Review** | Elimina todas las reseñas de la parte. |
| **View / Generate Thread** | Abre el [hilo de reseñas](#review-threads) de la parte. Si la parte aún no tiene ninguno, se escribe uno de inmediato. |
| **Thread: Advanced Options** | Las [opciones avanzadas](#advanced-options) de un hilo; después escribe un hilo nuevo con ellas. |
| **Delete Threads** | Elimina todos los hilos de la parte. |

En el cuadro de diálogo de reseñas:

- **‹** / **›** permiten recorrer las reseñas de la parte; **›** en la última reseña genera una nueva;
- **Stop generating** interrumpe la reseña que se está escribiendo;
- haz clic en el texto de una reseña para editarlo; se guarda al hacer clic fuera del campo;
- *Thinking Process* muestra el razonamiento de los [modelos de razonamiento](../inference-providers.md#reasoning-models);
- **Close** cierra el cuadro de diálogo.

<a id="review-threads"></a>

## Hilos de reseñas

Un hilo de reseñas es la reseña en forma de debate de foro, y se muestra como tal: la publicación del autor pidiendo opiniones y, a continuación, los comentarios de los lectores, con las respuestas anidadas bajo los comentarios que contestan, además de nombres de usuario, puntuaciones y distintivos. El modelo escribe únicamente los nombres, las puntuaciones, los distintivos y los textos; los avatares, las horas y los botones los inventa el plugin (solo el botón **−** y la línea a la izquierda de un comentario hacen algo: pliegan el comentario y sus respuestas).

![Un hilo de reseñas: la publicación del autor y los comentarios anidados de los lectores](../../images/plugin-reviewer-thread.png)

Un hilo nuevo se escribe mediante peticiones de unos pocos comentarios (*Comments per request*) hasta que tiene los indicados en *Comments in a new thread*; el cuadro de diálogo muestra los comentarios a medida que se escriben. Después:

- **Generate more** hace una petición más: el modelo recibe el hilo tal como está y escribe nuevos comentarios a la publicación o respuestas a cualquier comentario, incluso en lo más profundo de una discusión. Los comentarios que añade aparecen marcados como **new** hasta la siguiente petición;
- **‹** / **›** permiten recorrer los hilos de la parte; **›** en el último escribe un hilo nuevo;
- **Stop generating** detiene la petición; lo que se estaba escribiendo se descarta y el hilo queda como estaba.

El hilo usa el mismo modelo, protocolo y contexto de la historia que una reseña (véase más abajo), con el **Thread Prompt** del perfil como petición. El plugin añade el formato de la respuesta (JSON de la publicación y los comentarios) después del prompt, así que el prompt solo indica de qué trata el hilo: los lectores, su estado de ánimo, lo que comentan. El modelo debe ser capaz de escribir JSON; si el proveedor admite un esquema JSON, se le pide que lo siga.

<a id="what-the-model-gets"></a>

## Qué recibe el modelo

De forma predeterminada, la reseña usa el **mismo prompt a partir del cual se escribió la parte** (*Use standard prompt info*): el prompt de sistema con el lore y los resúmenes, las partes anteriores, después la propia parte y, por último, el prompt de reseña. El modelo reseña la parte con todo el contexto de la historia.

El **pre-prompt** del perfil, si está definido, va en primer lugar como mensaje de sistema.

<a id="advanced-options"></a>

## Opciones avanzadas

| Opción | |
|---|---|
| **Prompt Override** | Un prompt de reseña distinto para esta reseña. Inicialmente contiene el prompt del perfil. |
| **Use standard prompt info** | Activada: el prompt a partir del cual se escribió la parte, como se explica arriba. Desactivada: solo las partes de la historia, con las opciones siguientes. |
| **Include Lorebook** | (solo si está desactivada) Añade el lore que estaba activo cuando se escribió la parte. |
| **With summaries** | (solo si está desactivada) Envía primero los [resúmenes](../books/summaries.md) de la historia y después las partes posteriores al resumen más reciente, igual que en una generación: la parte que tiene el resumen más reciente y todo lo anterior quedan representados por los resúmenes. Los resúmenes ocupan primero su espacio dentro del límite de tokens y las partes reciben el resto, empezando por las más recientes. Un resumen cuya historia se modificó después de crearlo no se envía (la reseña no lo elimina). Desactivada: sin resúmenes, tantas de las últimas partes como quepan. |
| **Send original text** | Solo aparece cuando hay cargado un traductor ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)). Desactivada: la reseña lee el inglés que hay detrás de los diálogos traducidos, como hacen todos los modelos. Activada: la parte reseñada (y, con *Use standard prompt info* desactivada, las partes anteriores) se envía tal como está guardada, con los diálogos traducidos. El prompt a partir del cual se escribió la parte (*Use standard prompt info* activada) se construyó con el inglés y se mantiene así. |
| **Token Limit** | (solo si está desactivada) Cuántos tokens de historia se envían: las partes hasta la reseñada, incluida, empezando por las más recientes, tantas como quepan. Inicialmente contiene el espacio que el modelo tiene para el prompt. |
| **Comments in a new thread**, **Comments per request** | (solo para hilos) Como en el [perfil](#profiles), pero para este hilo. |

Con *Use standard prompt info* desactivada, el cuadro de diálogo muestra el tamaño de la petición (*Total tokens*). **Generate** abre el cuadro de diálogo de reseñas con estas opciones; las demás reseñas que generes en él también las usarán. En el caso de un hilo, el prompt alternativo sustituye al prompt del hilo y *Generate* escribe un hilo nuevo.

![Opciones avanzadas de reseña](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Perfiles

Los ajustes de Reviewer están en **Settings → Extension Settings → Reviewer Settings**. Se organizan en **perfiles**:

![Los ajustes de Reviewer](../../images/plugin-reviewer-settings.png)

| Campo | |
|---|---|
| **Profile** | El perfil que se va a editar, que es también el que se usa para todas las reseñas. |
| **New**, **Rename**, **Delete** | Gestionan los perfiles. El perfil *_Default* no se puede renombrar ni eliminar. |
| **Reviewer Model** | El [proveedor de inferencia](../inference-providers.md) que escribe las reseñas. Vacío: el modelo del libro. |
| **Reviewer Protocol** | El [protocolo](../protocols.md). Vacío: el protocolo del libro. |
| **Review Pre-Prompt (System)** | Un mensaje de sistema que se envía en primer lugar, p. ej., *Eres un editor de ficción exigente.* |
| **Review Post-Prompt (User)** | La petición de la reseña, que se envía en último lugar. |
| **Thread Prompt (User)** | La petición de un [hilo de reseñas](#review-threads); el formato de la respuesta se añade después. |
| **Comments in a new thread** | Cuántos comentarios recibe un hilo nuevo (30 de forma predeterminada). |
| **Comments per request** | Cuántos comentarios pide cada petición (10 de forma predeterminada) y cuántos añade **Generate more**. |

Haz clic en **Save**, en la parte superior de la página *Settings*, para conservar los cambios.

El post-prompt predeterminado simula un debate en un foro de historias: un hilo inventado con treinta respuestas de distintos lectores, positivas y negativas. Otras ideas:

- *Enumera los errores de continuidad de la última parte con respecto a la historia anterior. Cita los pasajes.*
- *Como corrector de estilo, señala los clichés, las repeticiones y los verbos débiles de la última parte, con sugerencias.*
- *Describe cómo se sentiría al final de esta parte alguien que la lee por primera vez y qué espera que ocurra después.*

Crea un perfil para cada tipo de reseña y selecciona el que quieras antes de reseñar. Usar un modelo más barato para las reseñas reduce el coste: indícalo como *Reviewer Model* del perfil.

<a id="storage"></a>

## Almacenamiento

Las reseñas y los hilos se guardan con la parte de la historia, así que se incluyen en las [copias de seguridad de los libros](../books/backups.md) y en las copias.
[Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) no los copia. Los perfiles se guardan en tus ajustes de usuario.
