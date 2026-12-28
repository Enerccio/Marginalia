---
label: Notas de la historia
order: 27
---

# Notas de la historia

Un pequeño wiki para tu libro, en la barra lateral: páginas para la trama que estás planificando, una idea que todavía no quieres usar, las reglas de un sistema de magia, lo que el villano quiere en realidad. Son tu propio pensamiento, con tus propias palabras, con etiquetas y enlaces entre las páginas. A diferencia de la [nota del autor](authors-note.md), que es un único texto que se envía con cada generación, las notas no se envían al modelo por sí solas. El [asistente de trama](arc-outline.md#developing-the-plot-in-a-conversation) y los agentes pueden leerlas, y modificarlas si se lo permites.

<a id="the-notes-tab"></a>

## La pestaña Notas

La barra lateral izquierda del [editor de historias](../books/story-editor.md) incluye una pestaña **Notas** junto a *Esquema*. Muestra las páginas del libro del mismo modo que se muestran tus [notas globales](../notes.md): una página para leer con su `[[links]]` para seguirlo, las páginas que enlazan a ella, y las pestañas **Editar**, **Todas las páginas** y **Buscar**. La primera página es la página **Notas** del libro. Todo lo relativo a leer, escribir y enlazar páginas está en la página de [Notas](../notes.md); un enlace desde una página del libro a tus notas globales es `[[global:Title]]`.

![Una página en la pestaña Notas: sus enlaces y la página que enlaza a ella](../../images/plugin-storynotes-tab.png)

Una página muestra sus etiquetas bajo el título, y una línea cuando el último cambio vino de un comando y no de ti. Esa línea desaparece cuando guardas la página tú mismo. **Visible para los asistentes** está en la pestaña *Editar* (más abajo).

Las páginas se guardan con tu cuenta, en el espacio de nombres del libro, de modo que están en las copias de seguridad y en las copias del libro. Un libro cuyas notas se escribieron con una versión anterior de la extensión las recibe como páginas la primera vez que se abre.

<a id="what-assistants-can-see"></a>

## Qué pueden ver los asistentes

Los «asistentes» son los comandos que traen las notas, que usan los agentes, las macros y el asistente de trama. Una página con **Visible para los asistentes** desactivado no existe para ellos: no aparece en los listados, no la encuentran, no la leen ni la modifican, y si intentan crear una página con un título que solo tiene esa página, se les rechaza. Desactívalo para lo que solo debas ver tú. Las páginas que hayas desactivado siguen estando en tus copias de seguridad.

Los comandos (para la barra de comandos y para los agentes; el título es la dirección de una página):

| Comando | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | Las páginas, una página con su texto, sus enlaces y las páginas que enlazan a ella, y una búsqueda. |
| `/create-note <title> [<content> [<tags>]]` | Añade una página. |
| `/append-to-note <note> <text>` | Añade un párrafo al final de una página. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Modifican una página, o reemplazan un fragmento de su texto: `find` debe estar en la página exactamente como está escrito (importan las mayúsculas y minúsculas) y, salvo que `all` sea `true`, exactamente una vez; con `all` se reemplaza cada aparición, para un nombre o un término en toda la página. La respuesta indica cuántos fragmentos se reemplazaron. Estos comandos cambian texto que ya existe, así que son *destructivos*: un agente configurado para preguntar te consulta antes. |
| `/delete-note <note>` | Elimina una página, tras una confirmación. |
| `/note-text <note>` | El texto de una página, pensado para macros: {%{`{{command::note-text::Magic}}`}%} lo inserta en una plantilla. Vacío si la página no existe o está oculta. |

Una página que un comando ha modificado se marca con la varita hasta que la guardes tú mismo.

<a id="with-the-plot-wizard"></a>

## Con el asistente de trama

Cuando esta extensión está instalada, el [asistente de trama](arc-outline.md#developing-the-plot-in-a-conversation) del esquema de arcos tiene una opción **Enviar las notas** (los títulos con sus primeras líneas, el texto completo, o nada) y un grupo de herramientas **Notas**: el modelo puede buscar y leer las páginas, seguir sus enlaces, añadir una página o añadir contenido a una cuando le pides que guarde algo, y modificar el texto de una. Modificar el texto de una página se pregunta antes mientras *Preguntarme antes de que cambie o elimine algo* esté activado; el asistente no puede eliminar una página. Consulta la opción y el grupo en la tabla del asistente.

![El asistente de trama con las herramientas de Notas: leyó una página y le añadió la pregunta abierta](../../images/plugin-storynotes-wizard.png)

<a id="other-extensions"></a>

## Otras extensiones

La extensión ofrece dos fuentes de texto a otras extensiones (la [consulta lateral](side-query.md) puede adjuntarlas desde su botón de enchufe): **Story notes (titles)** y **Story notes (all)**. Ambas excluyen las páginas ocultas.
