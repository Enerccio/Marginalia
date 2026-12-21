---
label: Revisor
order: 2
---

# Revisor

Permite que el modelo revise lo que has escrito: reacciones de lectores, la crítica de un editor, una comprobación de continuidad: lo que le pidas en el prompt. Las revisiones se guardan con la parte, junto a la historia, y nunca pasan a formar parte del libro.

![Una revisión de una parte de la historia](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Revisar una parte

El menú (☰) de cada parte en el [editor de historias](../books/story-editor.md) tiene un submenú **Revisar**:

| Elemento | |
|---|---|
| **Ver / generar revisión** | Abre el cuadro de diálogo de la revisión. Si la parte aún no tiene ninguna revisión, se genera una de inmediato. |
| **Opciones avanzadas** | Abre las [opciones avanzadas](#advanced-options) y luego genera una revisión con ellas. |
| **Eliminar revisión** | Elimina todas las revisiones de la parte. |
| **Ver / generar hilo** | Abre el [hilo de revisión](#review-threads) de la parte. Si la parte aún no tiene ninguno, se escribe uno de inmediato. |
| **Hilo: opciones avanzadas** | Las [opciones avanzadas](#advanced-options) de un hilo; luego escribe un hilo nuevo con ellas. |
| **Eliminar los hilos** | Elimina todos los hilos de la parte. |

En el cuadro de diálogo de la revisión:

- **‹** / **›** recorren las revisiones de la parte; **›** en la última revisión genera una nueva;
- **Detener la generación** interrumpe la revisión que se está escribiendo;
- haz clic en el texto de una revisión para editarlo; se guarda al hacer clic fuera del campo;
- *Proceso de razonamiento* muestra el razonamiento de los [modelos de razonamiento](../inference-providers.md#reasoning-models);
- **Cerrar** cierra el cuadro de diálogo.

<a id="review-threads"></a>

## Hilos de revisión

Un hilo de revisión es la revisión en forma de debate de foro, dibujado como tal: la publicación del autor pidiendo opiniones y, después, los comentarios de los lectores, con las respuestas anidadas bajo los comentarios a los que contestan, con nombres de usuario, puntuaciones y etiquetas de usuario. El modelo solo escribe los nombres, las puntuaciones, las etiquetas y los textos; los avatares, las horas y los botones se los inventa el plugin (solo el botón **−** y la línea a la izquierda de un comentario hacen algo: pliegan el comentario y sus respuestas).

![Un hilo de revisión: la publicación del autor y los comentarios anidados de los lectores](../../images/plugin-reviewer-thread.png)

Un hilo nuevo se escribe en solicitudes de unos pocos comentarios (*Comentarios por solicitud*) hasta que tiene *Comentarios de un hilo nuevo*; el cuadro de diálogo muestra los comentarios a medida que se escriben. Después:

- **Generar más** pide una solicitud más: el modelo recibe el hilo tal como está y escribe nuevos comentarios a la publicación o respuestas a cualquier comentario, también en lo más profundo de una discusión. Los comentarios que añade aparecen marcados como **nuevo** hasta la siguiente solicitud;
- **‹** / **›** recorren los hilos de la parte; **›** en el último escribe un hilo nuevo;
- **Detener la generación** detiene la solicitud; lo que se estaba escribiendo se descarta y el hilo queda como estaba.

El hilo usa el mismo modelo, protocolo y contexto de la historia que una revisión (véase más abajo), con el **Prompt del hilo (usuario)** del perfil como petición. El plugin añade el formato de la respuesta (JSON de la publicación y los comentarios) después del prompt, así que el prompt solo dice de qué trata el hilo: los lectores, su estado de ánimo, lo que comentan. El modelo debe ser capaz de escribir JSON; a un proveedor que admite un esquema JSON se le pide que lo siga.

<a id="what-the-model-gets"></a>

## Qué recibe el modelo

De forma predeterminada, la revisión usa el **mismo prompt con el que se escribió la parte** (*Usar la información estándar del prompt*): el prompt de sistema con el trasfondo y los resúmenes, las partes anteriores, después la propia parte y, por último, el prompt de revisión. El modelo revisa la parte con todo el contexto de la historia.

El **preprompt** del perfil, si está definido, va primero como mensaje de sistema.

<a id="advanced-options"></a>

## Opciones avanzadas

| Opción | |
|---|---|
| **Prompt alternativo** | Un prompt de revisión distinto para esta revisión. Al principio contiene el prompt del perfil. |
| **Usar la información estándar del prompt** | Activada: el prompt con el que se escribió la parte, como se explica arriba. Desactivada: solo las partes de la historia, con las opciones siguientes. Cuando el modelo de la revisión tiene un [límite de clasificación de contenido](../lorebooks/lorebooks.md#content-ratings) inferior al de algunos lorebooks del libro, no se envía el prompt guardado (puede contener su trasfondo): desactiva esta opción y la revisión recibirá solo el trasfondo que el modelo puede recibir. |
| **Incluir el lorebook** | (solo con la anterior desactivada) Añade el trasfondo que estaba activo cuando se escribió la parte. |
| **Con resúmenes** | (solo con la anterior desactivada) Envía primero los [resúmenes](../books/summaries.md) de la historia y después las partes posteriores al resumen más reciente, igual que una generación: la parte con el resumen más reciente y todo lo anterior a ella quedan representados por los resúmenes. Los resúmenes toman primero su espacio del límite de tokens; las partes reciben el resto, de la más reciente a la más antigua. Un resumen cuya historia se modificó después de hacerlo no se envía (la revisión no lo elimina). Desactivada: sin resúmenes, tantas de las últimas partes como quepan. |
| **Enviar el texto original** | Solo se muestra cuando hay cargado un traductor ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)). Desactivada: la revisión lee el inglés que hay detrás de los diálogos traducidos, como hacen todos los modelos. Activada: la parte revisada (y, con *Usar la información estándar del prompt* desactivada, las partes anteriores) se envía tal como está guardada, con los diálogos traducidos. El prompt con el que se escribió la parte (*Usar la información estándar del prompt* activada) se construyó a partir del inglés y sigue así. |
| **Límite de tokens** | (solo con la anterior desactivada) Cuántos tokens de historia se envían: las partes hasta la revisada, incluida, de la más reciente a la más antigua, tantas como quepan. Al principio contiene el espacio disponible para el prompt del modelo. |
| **Comentarios de un hilo nuevo**, **Comentarios por solicitud** | (solo en hilos) Como en el [perfil](#profiles), para este hilo. |

Con *Usar la información estándar del prompt* desactivada, el cuadro de diálogo muestra el tamaño de la solicitud (*Total tokens*). **Generar** abre el cuadro de diálogo de la revisión con estas opciones; las demás revisiones que se generen en ese cuadro de diálogo también las usan. En un hilo, el prompt alternativo sustituye al prompt del hilo y *Generar* escribe un hilo nuevo.

![Opciones avanzadas de revisión](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Perfiles

Los ajustes del revisor están en **Ajustes → Extension Settings → Reviewer Settings**. Se organizan en **perfiles**:

![Los ajustes del Revisor](../../images/plugin-reviewer-settings.png)

| Campo | |
|---|---|
| **Perfil** | El perfil que se va a editar, que es también el que se usa en todas las revisiones. |
| **Nuevo**, **Renombrar**, **Eliminar** | Gestionan los perfiles. El perfil *_Default* no se puede renombrar ni eliminar. |
| **Reviewer Model** | El [proveedor de inferencia](../inference-providers.md) que escribe las revisiones. Vacío: el modelo del libro. |
| **Reviewer Protocol** | El [protocolo](../protocols.md). Vacío: el protocolo del libro. |
| **Preprompt de la revisión (sistema)** | Un mensaje de sistema que se envía primero, p. ej., *You are a demanding fiction editor.* |
| **Postprompt de la revisión (usuario)** | La petición de la revisión, que se envía al final. |
| **Prompt del hilo (usuario)** | La petición de un [hilo de revisión](#review-threads); el formato de la respuesta se añade después. |
| **Comentarios de un hilo nuevo** | Cuántos comentarios recibe un hilo nuevo (30 de forma predeterminada). |
| **Comentarios por solicitud** | Cuántos comentarios pide una solicitud (10 de forma predeterminada) y cuántos añade **Generar más**. |

Haz clic en **Guardar** en la parte superior de la página de *Ajustes* para conservar los cambios.

El postprompt predeterminado simula un debate en un foro de historias: un hilo inventado con treinta respuestas de distintos lectores, positivas y negativas. Otras ideas:

- *List continuity errors in the last part compared to the earlier story. Quote the passages.*
- *As a line editor, point out clichés, repetitions and weak verbs in the last part, with suggestions.*
- *Describe how a first-time reader would feel at the end of this part, and what they expect next.*

Crea un perfil para cada tipo de revisión y selecciona el que quieras antes de revisar. Usar un modelo más barato para las revisiones ahorra costes: defínelo como *Reviewer Model* del perfil.

<a id="storage"></a>

## Almacenamiento

Las revisiones y los hilos se guardan con la parte de la historia, así que forman parte de las [copias de seguridad del libro](../books/backups.md) y de sus copias. [Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) no los copia. Los perfiles se guardan en tus ajustes de usuario.
