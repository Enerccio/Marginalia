---
label: Seguimiento de personajes
order: 19
---

# Seguimiento de personajes

El reparto de tu libro en la barra lateral: una lista de personajes con una etiqueta, una nota, un icono y un color, las relaciones entre ellos y un mapa de esas relaciones. Un modelo puede mantener las relaciones al día a partir del texto de la historia.

<a id="the-characters-tab"></a>

## La pestaña Personajes

La barra lateral izquierda del [editor de historias](../books/story-editor.md) incorpora una pestaña **Personajes** junto a *Esquema*. Encima de la
lista hay una fila de botones: **Añadir** (un personaje nuevo), un menú con la importación de entradas de lore, el **Mapa de relaciones**,
un botón con un globo de diálogo para el prompt y un engranaje con los ajustes de [seguir la historia](#following-the-story) (pasa el cursor por encima para ver los
nombres). Debajo, **Relaciones de la historia** indica hasta dónde se ha leído la historia para extraer las relaciones; haz clic para abrir el
panel. Aparece cuando el libro tiene dos o más personajes.

El botón del globo de diálogo abre una ventana emergente con **En el prompt**, **Profundidad** y un rol, igual que la [Nota del autor](authors-note.md);
el botón se muestra en verde mientras los personajes están en el prompt. Cuando *En el prompt* está marcado, cada generación recibe los personajes como un mensaje: una línea con el nombre, la etiqueta entre corchetes
y la nota de cada personaje, y una lista de las relaciones (`Mara -> Tomas: employs`, `<->` cuando va en ambos
sentidos). *Profundidad* es el número de mensajes que quedan después de él (`0` es el final del todo, después de tus instrucciones, `1` justo antes de ellas) y
el rol es *Sistema*, *Asistente* o *Usuario*. El texto toma sus tokens del espacio reservado para la historia. No se inserta nada
mientras el libro no tenga personajes. Los ajustes se guardan con el libro.

El botón de la varita, situado entre ellos, tiene las opciones de menú **Importar entradas de lore como personajes** e **Import characters from lore
with AI**, consulta [más abajo](#importing-characters-from-the-lorebook).

La lista está ordenada por nombre. Cada personaje tiene su propio color y muestra su **nombre** con la **etiqueta** debajo, en
letra más pequeña (dos líneas como máximo). Los botones de un personaje:

| Botón | |
|---|---|
| chevron | Expande el personaje para mostrar su **icono** y su **nota**. |
| lápiz | Abre el personaje en el cuadro de diálogo. |
| papelera | Elimina el personaje y todas sus relaciones, tras una confirmación. |

Los personajes se guardan con el libro en cuanto los cambias, así que se incluyen en sus copias de seguridad.

![La pestaña Personajes](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Elegir personajes para un turno

El formulario de [turno nuevo](../books/story-editor.md) tiene los campos **Personaje del punto de vista** y **Personajes presentes**. Siguen siendo
texto libre, pero cada uno tiene al final un botón con un icono de persona que muestra los personajes del libro, ordenados por nombre.
Un nombre elegido en la lista de **Personaje del punto de vista** sustituye lo que haya en el campo; un nombre elegido en la lista de
**Personajes presentes** se añade al final, después de una coma, a menos que ya esté. La lista se lee al abrirla,
así que un personaje que acabas de añadir aparece en ella. Aun así puedes escribir cualquier nombre, y un nombre en el campo no tiene por qué ser
un personaje del libro.

<a id="the-character-dialog"></a>

## El cuadro de diálogo del personaje

**Añadir** (el botón con el signo más; su descripción emergente dice *Añadir personaje nuevo*) y el lápiz abren el mismo cuadro de diálogo:

| Campo | |
|---|---|
| **Nombre** | Obligatorio. |
| **Etiqueta / Lema** | Unas pocas palabras sobre el personaje, que se muestran en la lista y en el mapa. |
| **Nota** | Cualquier cosa que quieras recordar. |
| **Icono** | Sube un PNG, JPEG o GIF. Se reduce a un máximo de 200 x 200 píxeles, manteniendo las proporciones. |
| **Color** | Fondo del personaje en la lista y en el mapa. |

Los campos se aplican con **Guardar**.

![Un personaje con sus relaciones](../../images/plugin-charactertracker-dialog.png)

Si pulsas **Cancelar** (o Esc) mientras hay cambios sin guardar, incluida una
relación que rellenaste pero todavía no añadiste, se te pregunta si quieres descartarlos.

![La pregunta al cancelar un personaje con cambios sin guardar](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Relaciones

Cuando abres un personaje existente, el cuadro de diálogo también muestra sus relaciones: aquellas a las que apunta el personaje (`→`),
aquellas que apuntan a él (`←`) y las unidireccionales (`↔`), cada una con un nombre y una etiqueta. Una relación que el modelo extrajo
de la historia muestra además el fragmento del que procede.

| Botón | |
|---|---|
| candado | Bloquea la relación: la [limpieza](#tidying-the-relationships) la deja como está. |
| lápiz | Corrige el nombre, la etiqueta o la dirección. Lo que corriges pasa a ser tuyo: volver a leer el fragmento no lo deshace. |
| × | Ya no es cierta: la relación pasa al historial y sale del mapa y del prompt. |

**Historial** muestra las relaciones que fueron sustituidas, eliminadas o depuradas, junto con el fragmento de la historia en el que terminaron. La flecha vuelve a dejar una
como vigente; la papelera la elimina definitivamente.

Para añadir una, busca el otro personaje, elige la **Dirección** (*este personaje → otro*, *otro → este
personaje* o *en ambos sentidos*), escribe un **Nombre** (p. ej., *emplea a*, *amigos*) y, si quieres, una **Etiqueta**, y pulsa **Añadir
relación** (el botón está encima de estos campos). Las relaciones se guardan al instante. Un personaje nuevo puede recibir relaciones
una vez que se ha guardado.
<a id="following-the-story"></a>

## Seguir la historia

El panel **Relaciones de la historia** permite que un modelo lea la historia y deduzca qué ha cambiado entre los personajes:
desconocidos que se hicieron amigos, un compromiso que se rompió, un nuevo empleador, una confianza que se volvió sospecha. Lee las partes
de la rama activa en orden, desde el **Start point** (por defecto, el inicio del libro; las partes anteriores nunca se leen), y
recuerda hasta dónde llegó.

- **Process now** lee las partes que aún no se han procesado, y **Process next part** solo la siguiente. Una serie larga pregunta primero cuántas
  solicitudes hará falta. **Actualizar desde la historia** en el [mapa de relaciones](#the-relationship-map) hace lo mismo que *Process now*, y
  el mapa muestra los cambios a medida que se aplican.
- El modelo recibe todos los personajes del libro con sus lemas, las relaciones actuales y las partes, y responde con lo que hay que añadir,
  cambiar o terminar. Solo los personajes de la lista reciben relaciones: añade primero un personaje cuando la historia introduzca uno nuevo. Cada cambio necesita
  una cita de la parte. Los cambios que no encajan (un personaje desconocido, una relación que ya existe) se descartan. Las partes en las que
  no se menciona a ningún personaje de la lista no se envían.
- Busca lo que perdura (familia, amor, amistad, enemistad, trabajo, rango, deudas, promesas, confianza), no una discusión ni un estado de ánimo.
- Un panel muestra el progreso y lo que el modelo escribe mientras lo escribe; puedes seguir leyendo y escribiendo. Con **Ask before applying** activado
  (lo predeterminado), la ejecución te espera: **Revisar los cambios** muestra los cambios de cada par de personajes, con la relación que termina tachada
  y el nombre y el lema nuevos, que puedes corregir, y la cita. Desmarca lo que esté mal y pulsa **Aplicar**; **Cancelar** deja
  todo como estaba, y las mismas partes se proponen de nuevo la próxima vez.
- Una relación que cambia no se sobrescribe: la antigua, también una que hayas escrito tú, pasa al **Historial** en el diálogo de sus personajes,
  desde donde puedes restaurarla.
- **Processed parts** enumera las partes que se leyeron; **Reprocess from here** deshace todo lo leído desde esa parte y de las posteriores
  (las relaciones que escribiste o corregiste se conservan) y las vuelve a leer. Hazlo después de reescribir una parte anterior. Una parte regenerada, un swipe o
  otra rama deshacen por sí solos lo que provenía de las partes que ya no están, y recuperan lo que esas partes habían terminado.

<a id="the-log-of-automatic-changes"></a>

### El registro de los cambios automáticos

Lo que se aplica sin revisión (una ejecución con **Ask before applying** desactivado, la ordenación automática, un comando sin `ask`) se escribe en
**Applied automatically** en el panel: qué personajes, de qué parte (o *ordenado*) y qué cambió (*amigos → rivales*). **Revert**
deshace un cambio como si lo hubieras desmarcado en la revisión. Una fila se deja como está si has modificado la relación a mano desde entonces.

<a id="returning-to-an-earlier-point"></a>

### Volver a un punto anterior

Antes de cada ejecución que aplica cambios, el plugin crea un **punto de control** de las relaciones y del lugar hasta donde había leído.
**Puntos de control** en el panel enumera los de la rama activa, del más reciente al más antiguo. **Return to this point** deshace esa ejecución y todo lo posterior,
incluidos los cambios que hayas hecho a mano en las relaciones desde entonces; lo que tenías se guarda como punto de control. Los personajes en sí y los
ajustes se quedan como están ahora. Los últimos 20 puntos de control de un libro se guardan entre tus archivos (*Recursos*), no en el libro, de modo que las copias de seguridad y
las copias del libro no los incluyen.

<a id="tidying-the-relationships"></a>

### Ordenar las relaciones

El mapa se rellena parte por parte, así que puede decir lo mismo dos veces o conservar lo que la historia ya ha superado. **Ordenar las relaciones** pregunta al
modelo por las relaciones de los personajes mencionados en las últimas partes procesadas. Puede **drop** una que ha terminado o que nunca fue una
relación, **update** una que ha evolucionado o está mal redactada, y **merge** las de los mismos dos personajes que dicen lo mismo. Cada
cambio viene con un motivo y se revisa como cualquier otro. Las relaciones bloqueadas se conservan, y también las de los personajes que no aparecen en las últimas
partes. Lo que la ordenación termina pasa al historial como *ordenado*; una relación que escribe se marca como *by the tidy*.

<a id="settings"></a>

### Ajustes

El engranaje contiene los ajustes del libro:

- **Process new parts automatically** (desactivado por defecto): cuando una parte es definitiva, el modelo la lee (a más tardar antes de la siguiente generación), como
  un paso de [lo que sigue a la parte](../books/story-editor.md#what-follows-a-generated-part). Con **Ask before applying** activado, la historia se lee
  solo cuando pulsas **Process now**: nunca se te impone una revisión en mitad de la escritura. Así que desactiva *Ask before applying* para que
  el mapa se mantenga actualizado por sí solo.
- **Ask before applying**: desactivado, los cambios se aplican de inmediato y se escriben en el registro.
- **Parts per run**: cuántas partes lee una solicitud.
- **Tidy automatically** y **Tidy after this many parts**: la ordenación también se ejecuta por sí sola al final de una ejecución que aplica sus cambios sin
  preguntar, una vez que se han leído tantas partes desde la última. Lee esa cantidad de las últimas partes.
- **Lorebook for the model**: las entradas que activan las partes (lo predeterminado), el lorebook completo o ninguno.
- **Model for the extraction** y **Protocol for the extraction**: vacío significa el modelo del libro.
- **Use these settings for new books** los guarda como los ajustes con los que empieza un libro en el que nunca se usó el Character Tracker; **Forget the
  settings for new books** vuelve a los integrados. Los libros que tienen personajes conservan sus propios ajustes.

### Prompts

Los mensajes de sistema de la lectura (**Prompt de las relaciones**) y de la ordenación (**Prompt de la ordenación de las relaciones**) son
[ajustes heredados](../books/prompts.md#inherited-settings): un libro usa los suyos; si no, la carpeta más cercana por encima que defina uno; si no, los tuyos;
y si no, el texto integrado en el idioma de tus prompts. Defínelos en la pestaña *Prompts* del libro, en *Ajustes de la extensión*, en el diálogo de una carpeta,
o para todos tus libros en *Settings → Extension Settings → Character Tracker*. Conserva el formato de respuesta JSON del texto integrado: el plugin lee
la respuesta según ese formato.
<a id="importing-characters-from-the-lorebook"></a>

## Importar personajes desde el lorebook

Si tus personajes ya están en el lorebook, el menú de la varita los crea por ti. **Import lore entries as characters** abre un cuadro de diálogo con las entradas del lorebook del libro y de todos sus sublorebooks, ordenadas por su *order*. Cada una muestra su nombre, una casilla y un icono **i** que muestra el contenido de la entrada en una ventana emergente, para echarle un vistazo rápido antes de decidir; la casilla del encabezado de la lista marca o desmarca todas. **Importar** crea un personaje con el nombre de cada entrada marcada (el lema, la nota, el icono y el color quedan vacíos para que los rellenes tú), y **Cerrar** sale sin importar nada.

Las entradas no se comparan con los personajes que ya tienes: si importas la misma entrada dos veces, se crean dos personajes.

![Importar personajes desde el lorebook](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Con un modelo

**Importar personajes del lore con IA** permite que un modelo lea el lorebook y escriba los personajes por ti: su nombre, lema, nota y un color que le vaya bien y, si quieres, las relaciones entre ellos. Lee todas las entradas del lorebook del libro y de sus sublorebooks, también las que tratan de lugares o de sucesos, ya que un personaje puede aparecer mencionado solo en la entrada de otra cosa.

| Campo | |
|---|---|
| modelo | El modelo y el protocolo que se van a usar; al principio, el modelo del libro (tu modelo predeterminado cuando el libro no tiene ninguno). |
| **Importar también las relaciones entre los personajes** | El modelo también escribe las relaciones que encuentra en el lore (*padre de*, *emplea a*, *amigos*...). El cuadro de diálogo recuerda tu elección. |
| **Instrucciones adicionales** | Se añaden al prompt solo para esta importación, por ejemplo *solo los personajes principales* o *escribe las notas en inglés*. |

**Leer el lore** (o <kbd>Ctrl/Cmd+Enter</kbd> en *Instrucciones adicionales*) inicia la importación. Un lorebook grande se envía en varias solicitudes, con tanto contenido cada vez como quepa en el modelo; cada solicitud recibe además la lista de los personajes que tienes y de los encontrados hasta el momento, para que el modelo use los mismos nombres y no incluya dos veces a un personaje. El cuadro de diálogo muestra qué solicitud está en curso y cuántos personajes ha escrito ya el modelo; el botón se convierte en **Detener**, que termina la importación y conserva lo encontrado hasta ese momento. Si una solicitud falla o su respuesta no se puede leer, se avisa debajo del botón.

A continuación, el cuadro de diálogo muestra la lista de lo que ha encontrado, todo marcado:

- **Personajes**: los nuevos (*Nuevo*) y los que ya tienes cuyo lema o nota siguen vacíos, o cuyo color es el predeterminado (*Rellena los campos vacíos*). Un personaje se reconoce por su nombre; las mayúsculas y los espacios no importan. Solo se rellenan los campos vacíos de tus personajes; un lema o una nota que hayas escrito tú nunca se modifica. Los personajes que ya están en el tracker y a los que no hay nada que añadir no aparecen en la lista; la línea que hay encima de la lista los cuenta. Pasa el cursor sobre una nota para leerla entera.
- **Relaciones** (cuando las has pedido): las relaciones que el libro aún no tiene, cada una con sus personajes (`→` de uno a otro, `↔` en ambos sentidos), su nombre y su lema.

![La importación desde el lore: los personajes que ha encontrado el modelo, nuevos y a los que rellena campos](../../images/plugin-charactertracker-lore-import.png)

Desmarca lo que no quieras y pulsa **Importar**. Una relación de un personaje nuevo que has desmarcado no se importa. Si vuelves a ejecutar la importación más adelante, solo añade lo que es nuevo.

El prompt se llama **Prompt de la importación desde el lore** y está en *Settings → Extension Settings → Character Tracker*; déjalo vacío para usar el integrado (se muestra en el campo). Le indica al modelo qué debe buscar; el plugin añade a continuación el formato de la respuesta, de modo que tu prompt no tiene que describir el JSON. El modelo responde en JSON con un esquema; un modelo cuyo proveedor no admite esquemas recibe el formato solo a través del prompt.

**Tokens de lore por solicitud**, justo al lado, limita cuánto del lorebook entra en una solicitud. Si está vacío, envía todo lo que admite el contexto del modelo (su tamaño y el de su respuesta, según los ajustes de la IA; cuando la IA no tiene tamaño de contexto, unos 8000 tokens). Un número menor genera más solicitudes con respuestas más cortas, lo que ayuda a un modelo que pierde el hilo con una lista larga.

<a id="the-relationship-map"></a>

## El mapa de relaciones

**Mapa de relaciones** muestra todas las relaciones del libro como un grafo. Cada personaje que tiene una relación es un círculo con su icono (o un recuadro si no tiene) sobre su color, con su nombre y su lema; cada relación es una flecha entre dos personajes con su nombre y su lema. Una flecha apunta al destino; una relación unidireccional tiene una flecha en ambos extremos. Los personajes sin relaciones no aparecen en el mapa. **Actualizar desde la historia** lee las partes que aún no se han procesado en busca de cambios; consulta [Seguir la historia](#following-the-story).

![El mapa de relaciones](../../images/plugin-charactertracker-map.png)

Los personajes se disponen en anillos alrededor de un personaje (al principio, el que tiene más relaciones): los personajes con los que está relacionado quedan en el primer anillo, los suyos en el segundo y así sucesivamente. **Haz doble clic en un personaje** para organizar el mapa a su alrededor. También puedes arrastrar los personajes, mover el mapa y hacer zoom con la rueda del ratón.

<a id="commands"></a>

## Comandos

Los personajes también son [comandos](../commands/index.md), para la línea de comandos y para los [agentes](../agents.md). Actúan sobre el libro que está abierto (en el caso de un agente, sobre su copia de trabajo), y una pestaña Personajes abierta muestra el cambio al instante. Un personaje se indica por su **nombre** (las mayúsculas no importan) o por su **número** en `/list-characters` (el orden de los nombres) cuando dos personajes tienen el mismo nombre. Una relación se indica por su número en `/list-character-relations`. Un comando que modifica un personaje solo toma los campos que le des; un texto vacío borra un lema o una nota. El icono solo se puede establecer en el cuadro de diálogo.

| Comando | Qué hace |
|---|---|
| `/list-characters` | Los personajes ordenados por nombre: lema, color, si tienen nota y número de relaciones. Solo lee. |
| `/get-character character` | Un personaje con su nota y sus relaciones. Solo lee. |
| `/create-character name [tagline [note [color]]]` | Añade un personaje. `color` es `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Modifica un personaje. |
| `/delete-character character` | Elimina un personaje con sus relaciones, tras una confirmación. |
| `/list-character-relations [character]` | Las relaciones, o las de un personaje. Solo lee. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Añade una relación de `source` a `target` (*emplea a*), o con `bidirectional` `true` una en la que ambos son iguales (*amigos*). |
| `/update-character-relation relationship [name [tagline]]` | Cambia el nombre o el lema de una relación. |
| `/delete-character-relation relationship` | Elimina una relación, tras una confirmación. |
| `/character-relations-status` | Cómo siguen las relaciones a la historia: los ajustes y hasta dónde se ha leído. Solo lee. |
| `/character-relations-process [parts [ask]]` | Lee las partes que aún no se han procesado (como máximo `parts`) y aplica lo que ha cambiado. Con `ask` `true` devuelve los cambios como una lista numerada. |
| `/apply-character-relation-changes [changes]` | Aplica los cambios que esperan una revisión, todos o los números que indiques (`1,3`). |
| `/character-relations-tidy [ask]` | [Ordena](#tidying-the-relationships) las relaciones. |
| `/character-relations-reprocess part` | Deshace lo leído a partir de la parte indicada y de las posteriores, tras una confirmación. |
| `/character-relations-set-start [part]` | Establece el punto de inicio; sin una parte, el principio del libro. |
| `/character-tracker-map` | Los personajes y sus relaciones como el texto que recibe el prompt. Solo lee. |

`character-tracker-map` está pensado para la [macro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands): colócala en la plantilla maestra, en el prompt del usuario o en una entrada del lorebook para situar los personajes donde quieras dentro del prompt, en lugar de la inserción automática de la pestaña Personajes (o además de ella). Siempre refleja el estado actual de los personajes, esté o no activada la inserción.

Añadir y modificar no es destructivo; solo lo son los comandos `delete` y el reprocesado, sobre los cuales se puede configurar un agente para que te pregunte antes.

El [asistente de trama](arc-outline.md) del Arc Outline usa los mismos comandos cuando marcas sus herramientas de **Personajes**, de modo que puedes desarrollar el reparto mientras hablas de la trama.

<a id="phone"></a>

## Teléfono

La pestaña está en el cajón de la historia, junto al esquema, como la [Nota del autor](authors-note.md). Los botones de los personajes de punto de vista y presentes también están en el formulario de nuevo turno del teléfono.
