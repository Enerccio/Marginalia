---
label: Seguimiento de personajes
order: 19
---

# Seguimiento de personajes

El reparto de tu libro en la barra lateral: una lista de personajes con un lema, una nota, un icono y un color, las
relaciones entre ellos y un mapa de esas relaciones.

<a id="the-characters-tab"></a>

## La pestaña Characters

La barra lateral izquierda del [editor de historias](../books/story-editor.md) incorpora una pestaña **Characters** junto a *Outline*. Encima
de la lista hay una fila de botones: **Add** (un personaje nuevo), un menú con la importación de entradas de lore, el
**Relationship map** y un botón con un bocadillo para el prompt (pasa el cursor por encima para ver los nombres).

El botón del bocadillo abre un panel emergente con **In prompt**, **Depth** y un rol, como la [Nota del autor](authors-note.md);
el botón está en verde mientras los personajes están en el prompt. Cuando *In prompt* está marcado, cada generación recibe los personajes como un mensaje: una línea con el nombre, el lema entre corchetes
y la nota de cada personaje, y una lista de las relaciones (`Mara -> Tomas: employs`, `<->` cuando es en ambos
sentidos). *Depth* es el número de mensajes que van detrás (`0` al final del todo, después de tus instrucciones; `1` justo antes de ellas) y
el rol es *System*, *Assistant* o *User*. El texto resta sus tokens del espacio disponible para la historia. No se inserta nada
mientras el libro no tenga personajes. Los ajustes se guardan con el libro.

El botón de la varita que está entre ellos tiene las opciones de menú **Import lore entries as characters** e **Import characters from lore
with AI**; consulta [más abajo](#importing-characters-from-the-lorebook).

La lista está ordenada por nombre. Cada personaje aparece sobre su propio color y muestra su **nombre** con el **lema** debajo en
letra más pequeña (dos líneas como máximo). Los botones de un personaje:

| Botón | |
|---|---|
| flecha | Despliega el personaje para mostrar su **icono** y su **nota**. |
| lápiz | Abre el personaje en el cuadro de diálogo. |
| papelera | Elimina el personaje y todas sus relaciones, previa confirmación. |

Los personajes se guardan con el libro en cuanto los cambias, así que se incluyen en sus copias de seguridad.

![La pestaña Characters](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Elegir personajes para un turno

El formulario de [nuevo turno](../books/story-editor.md) tiene los campos **POV character** y **Present characters**. Siguen siendo
de texto libre, pero cada uno tiene al final un botón con un icono de persona que muestra los personajes del libro, ordenados por nombre.
Un nombre elegido en la lista de **POV character** sustituye lo que haya en el campo; un nombre elegido en la lista de
**Present characters** se añade al final, después de una coma, a menos que ya esté. La lista se lee en el momento de abrirla,
así que un personaje que acabas de añadir ya aparece en ella. Puedes seguir escribiendo cualquier nombre, y un nombre del campo no tiene por qué ser
un personaje del libro.

<a id="the-character-dialog"></a>

## El cuadro de diálogo del personaje

**Add** (el botón con el signo más; su texto emergente dice *Add new character*) y el lápiz abren el mismo cuadro de diálogo:

| Campo | |
|---|---|
| **Name** | Obligatorio. |
| **Tagline** | Unas pocas palabras sobre el personaje, que se muestran en la lista y en el mapa. |
| **Note** | Cualquier cosa que quieras recordar. |
| **Icon** | Sube un PNG, JPEG o GIF. Se reduce a un máximo de 200 x 200 píxeles, conservando las proporciones. |
| **Color** | Fondo del personaje en la lista y en el mapa. |

Los campos se aplican con **Save**.

![Un personaje con sus relaciones](../../images/plugin-charactertracker-dialog.png)

Si pulsas **Cancel** (o Esc) cuando hay cambios sin guardar, incluida una
relación que has rellenado pero aún no has añadido, se te pregunta si quieres descartarlos.

![La pregunta al cancelar un personaje con cambios sin guardar](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Relaciones

Cuando abres un personaje existente, el cuadro de diálogo muestra también sus relaciones: aquellas en las que el personaje apunta a otro (`→`),
las que apuntan a él (`←`) y las unidireccionales (`↔`), cada una con un nombre y un lema. El botón de la papelera
elimina una relación.

Para añadir una, busca el otro personaje, elige la **Direction** (*this character → other*, *other → this
character* o *both ways*), escribe un **Name** (p. ej., *da empleo a*, *amigos*) y, si quieres, un **Tagline**, y pulsa **Add
relationship** (el botón está encima de estos campos). Las relaciones se guardan al instante. Un personaje nuevo puede tener relaciones
una vez que se ha guardado.

<a id="importing-characters-from-the-lorebook"></a>

## Importar personajes desde el lorebook

Si tus personajes ya están en el lorebook, el menú de la varita los crea por ti. **Import lore entries as
characters** abre un cuadro de diálogo con las entradas del lorebook del libro y de todos sus sublorebooks, ordenadas según su
*order*. Cada una muestra su nombre y una casilla, además de un icono **i** que enseña el contenido de la entrada en un panel emergente, para echarle un vistazo rápido
antes de decidir; la casilla de la cabecera de la lista las marca o desmarca todas. **Import** crea un personaje
con el nombre de cada entrada marcada (el lema, la nota, el icono y el color quedan vacíos para que los rellenes); **Close** cierra
sin importar nada.

Las entradas no se comparan con los personajes que ya tienes: si importas dos veces la misma entrada, se crean dos personajes.

![Importación de personajes desde el lorebook](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Con un modelo

**Import characters from lore with AI** permite que un modelo lea el lorebook y escriba los personajes por ti: su nombre,
lema, nota y un color que les vaya bien y, si quieres, las relaciones entre ellos. Lee todas las entradas del
lorebook del libro y de sus sublorebooks, también las que tratan de lugares o acontecimientos, ya que es posible que un personaje solo se mencione
en la entrada de otra cosa.

| Campo | |
|---|---|
| model | El modelo y el protocolo que se van a usar; al principio, el modelo del libro (tu modelo predeterminado si el libro no tiene ninguno). |
| **Also import the relationships between the characters** | El modelo escribe además las relaciones que encuentra en el lore (*padre de*, *da empleo a*, *amigos*...). El cuadro de diálogo recuerda tu elección. |
| **Extra instructions** | Se añaden al prompt solo para esta importación; por ejemplo, *solo los personajes principales* o *escribe las notas en inglés*. |

**Read the lore** (o <kbd>Ctrl/Cmd+Enter</kbd> en *Extra instructions*) inicia el proceso. Un lorebook grande se envía en varias
peticiones, cada vez con todo lo que quepa en el modelo; cada petición recibe además la lista de los personajes que tienes y de los
encontrados hasta el momento, para que el modelo use los mismos nombres y no incluya dos veces a un personaje. El cuadro de diálogo muestra qué petición
está en curso y cuántos personajes ha escrito el modelo; el botón se convierte en **Stop**, que termina la importación y conserva
lo encontrado hasta entonces. Si una petición falla o su respuesta no se puede leer, se avisa debajo del botón.

Después, el cuadro de diálogo muestra lo que ha encontrado, todo marcado:

- **Characters**: los nuevos (*New*) y los que ya tienes cuyo lema o nota siguen vacíos, o cuyo color es
  el predeterminado (*Fills empty fields*). Los personajes se emparejan por su nombre, sin tener en cuenta las mayúsculas ni los espacios. Solo se
  rellenan los campos vacíos de tus personajes; un lema o una nota que hayas escrito tú nunca se modifica. Los personajes que ya están en la
  lista y a los que no hay nada que añadir no aparecen; la línea que hay encima de la lista indica cuántos son. Pasa el cursor por encima de una nota para leerla entera.
- **Relationships** (si las has pedido): las relaciones que el libro aún no tiene, cada una con sus personajes
  (`→` de uno a otro, `↔` en ambos sentidos), su nombre y su lema.

![La importación desde el lore: los personajes que ha encontrado el modelo, los nuevos y los que completa](../../images/plugin-charactertracker-lore-import.png)

Desmarca lo que no quieras y pulsa **Import**. Las relaciones de un personaje nuevo que hayas desmarcado no se importan. Si más adelante vuelves a ejecutar
la importación, solo se añade lo nuevo.

El prompt es **Prompt of the import from lore**, en *Settings → Extension Settings → Character Tracker*; déjalo vacío
para usar el que viene incorporado (se muestra en el campo). Le dice al modelo qué debe buscar; el plugin añade detrás el formato de la
respuesta, así que tu prompt no tiene que describir el JSON. El modelo responde en JSON con un esquema; un modelo cuyo
proveedor no admite esquemas obtiene el formato únicamente del prompt.

**Tokens of lore per request**, al lado, limita la cantidad de lorebook que entra en una petición. Si se deja vacío, se envía todo lo que
admita el contexto del modelo (su tamaño y el de su respuesta, según los ajustes de la IA; cuando la IA no tiene tamaño de contexto, unos 8000
tokens). Un número más pequeño genera más peticiones con respuestas más cortas, lo que ayuda a un modelo que se pierde en las listas largas.
<a id="the-relationship-map"></a>

## El mapa de relaciones

**Relationship map** muestra todas las relaciones del libro en forma de grafo. Cada personaje que tiene alguna relación es un
círculo con su icono (o un recuadro si no lo tiene) sobre su color, con su nombre y su lema; cada relación es una flecha
entre dos personajes con su nombre y su lema. La flecha apunta al destino; una relación unidireccional tiene una
flecha en ambos extremos. Los personajes sin relaciones no aparecen en el mapa.

![El mapa de relaciones](../../images/plugin-charactertracker-map.png)

Los personajes se disponen en anillos alrededor de uno de ellos (al principio, el que tiene más relaciones): los
personajes relacionados con él están en el primer anillo, los relacionados con estos en el segundo, y así sucesivamente. **Haz doble clic en un personaje** para
reorganizar el mapa a su alrededor. También puedes arrastrar los personajes, desplazar el mapa y hacer zoom con la rueda del ratón.

<a id="commands"></a>

## Comandos

Los personajes también son [comandos](../commands/index.md), para la línea de comandos y para los [agentes](../agents.md). Actúan sobre
el libro que está abierto (en el caso de un agente, sobre su copia de trabajo), y una pestaña Characters abierta muestra el cambio al instante. Un personaje se
indica por su **nombre** (no importan las mayúsculas ni las minúsculas), o por su **número** en `/list-characters` (el orden de los nombres) cuando dos
personajes se llaman igual. Una relación se indica por su número en `/list-character-relations`. Un comando que modifica un
personaje solo cambia los campos que le des; un texto vacío borra un lema o una nota. El icono solo se puede establecer en el
cuadro de diálogo.

| Comando | Qué hace |
|---|---|
| `/list-characters` | Los personajes ordenados por nombre: lema, color, si tienen nota y número de relaciones. Solo lee. |
| `/get-character character` | Un personaje con su nota y sus relaciones. Solo lee. |
| `/create-character name [tagline [note [color]]]` | Añade un personaje. `color` es `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Modifica un personaje. |
| `/delete-character character` | Elimina un personaje junto con sus relaciones, previa confirmación. |
| `/list-character-relations [character]` | Las relaciones, o las de un personaje. Solo lee. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Añade una relación de `source` a `target` (*da empleo a*), o con `bidirectional` `true` una en la que ambos están en igualdad (*amigos*). |
| `/update-character-relation relationship [name [tagline]]` | Cambia el nombre o el lema de una relación. |
| `/delete-character-relation relationship` | Elimina una relación, previa confirmación. |
| `/character-tracker-map` | Los personajes y sus relaciones como el texto que recibe el prompt. Solo lee. |

`character-tracker-map` está pensado para la [macro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands): ponla en la
plantilla maestra, en el prompt de usuario o en una entrada del lorebook para colocar los personajes donde quieras dentro del prompt, en lugar de (o
además de) la inserción automática de la pestaña Characters. Siempre refleja el estado actual de los personajes, esté o no
activada la inserción.

Añadir y modificar no es destructivo; solo lo son los comandos `delete`, sobre los que se puede configurar un agente para que te pregunte.

El [asistente de trama](arc-outline.md) del Arc Outline usa los mismos comandos cuando marcas sus herramientas **Characters**, así que puedes desarrollar el reparto mientras hablas de la trama.

<a id="phone"></a>

## Teléfono

La pestaña está en el panel lateral de la historia, junto al esquema, igual que la [Author's Note](authors-note.md). Los botones para el
POV y los personajes presentes también están en el formulario de nuevo turno del teléfono.
