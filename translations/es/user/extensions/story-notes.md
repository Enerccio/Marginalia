---
label: Notas de la historia
order: 27
---

# Notas de la historia

Una pequeña wiki para tu libro, en la barra lateral: páginas para la trama que estás planeando, una idea que todavía no estás listo para usar, las
reglas de un sistema de magia, lo que el villano quiere de verdad. Son tus propias reflexiones, con tus palabras, con etiquetas y
enlaces entre las páginas. A diferencia de la [Nota del autor](authors-note.md), que es un único texto enviado en cada generación, las
notas no se envían al modelo por sí solas. El [asistente de trama](arc-outline.md#developing-the-plot-in-a-conversation) y
los agentes pueden leerlas, y modificarlas si se lo permites.

<a id="the-notes-tab"></a>

## La pestaña Notas

La barra lateral izquierda del [editor de historias](../books/story-editor.md) recibe una pestaña **Notas** junto a *Esquema*. Muestra las páginas del
libro del mismo modo que se muestran tus [notas globales](../notes.md): una página para leer, con su `[[links]]` para seguir, las páginas que
enlazan a ella y las pestañas **Editar**, **Todas las páginas** y **Buscar**. La primera página es la página **Notas** del libro. Todo lo relativo a
leer, escribir y enlazar páginas está en la página de [Notas](../notes.md); un enlace desde una página de un libro a tus notas globales es
`[[global:Title]]`.

Una página muestra sus etiquetas bajo el título, y una línea cuando el último cambio vino de un comando, no de ti. Esa línea desaparece cuando
guardas la página tú mismo. **Visible para los asistentes** está en la pestaña *Editar* (ver más abajo).

Las páginas se guardan con tu cuenta en el espacio de nombres del libro, así que están en las copias de seguridad y en las copias del libro. Un libro cuyas
notas se escribieron con una versión anterior de la extensión las recibe como páginas la primera vez que se abre.

<a id="what-assistants-can-see"></a>

## Lo que pueden ver los asistentes

Los "asistentes" son los comandos que traen las notas, que usan los agentes, las macros y el asistente de trama. Una página con **Visible para los
asistentes** desactivado no existe para ellos: no se lista, ni se encuentra, ni se lee, ni se modifica, y un título que solo tenga ella se
rechaza cuando intentan crearlo. Desactívalo para lo que solo tú debas ver. Las páginas que has desactivado siguen estando en
tus copias de seguridad.

Los comandos (para la barra de comandos y para los agentes; el título es la dirección de una página):

| Comando | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | Las páginas, una página con su texto, sus enlaces y las páginas que enlazan a ella, y una búsqueda. |
| `/create-note <title> [<content> [<tags>]]` | Añade una página. |
| `/append-to-note <note> <text>` | Añade un párrafo al final de una página. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Cambian una página, o reemplazan un fragmento de su texto: `find` debe estar en la página exactamente como está escrito (las mayúsculas y minúsculas importan) y, a menos que `all` sea `true`, exactamente una vez; con `all` se reemplazan todas las apariciones, para un nombre o un término en toda la página. La respuesta dice cuántos fragmentos se reemplazaron. Estos cambian texto que ya existe, así que son *destructivos*: un agente configurado para preguntar te pregunta primero. |
| `/delete-note <note>` | Elimina una página, tras una confirmación. |
| `/note-text <note>` | El texto de una página, pensado para las macros: {%{`{{command::note-text::Magic}}`}%} lo pone en una plantilla. Vacío para una página que no existe o está oculta. |

Una página que un comando ha cambiado se marca con la varita hasta que la guardes tú mismo.

<a id="with-the-plot-wizard"></a>

## Con el asistente de trama

Cuando esta extensión está instalada, el [asistente de trama](arc-outline.md#developing-the-plot-in-a-conversation) del Arc Outline tiene
una opción **Enviar las notas** (los títulos con sus primeras líneas, el texto completo, o nada) y un grupo de herramientas **Notas**:
el modelo puede buscar y leer las páginas, seguir sus enlaces, añadir una página o añadir contenido a una cuando le pides que guarde algo, y
cambiar texto en una. Cambiar el texto de una página se pregunta primero mientras *Preguntarme antes de que cambie o elimine algo* esté
activado; el asistente no puede eliminar una página. Consulta la opción y el grupo en la tabla del asistente.

![El asistente de trama con las herramientas de Notas: leyó una página y le añadió la pregunta abierta](../../images/plugin-storynotes-wizard.png)

<a id="other-extensions"></a>

## Otras extensiones

La extensión ofrece dos fuentes de texto a otras extensiones (la [Consulta paralela](side-query.md) puede adjuntarlas desde su botón
de enchufe): **Story notes (titles)** y **Story notes (all)**. Ambas omiten las páginas ocultas.
