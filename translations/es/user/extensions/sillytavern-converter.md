---
label: Conversor
order: 16
---

# Conversor

!!!
Esta extensión se llamaba *SillyTavern Converter* antes de la versión 1.6.0. Solo cambió el nombre; sus archivos, los datos guardados con tus libros y las disposiciones guardadas son los mismos.
!!!

Reescribe un chat de rol de [SillyTavern](https://github.com/SillyTavern/SillyTavern) como una historia, turno a turno: carga el
chat (o una conversación de [LM Studio](https://lmstudio.ai)) en un libro, deja que el modelo lo divida en *detalles de turno* a partir del chat y del lore del libro, y pasa cada turno
al nuevo formulario de turno de la historia con un clic.

La fuente no tiene por qué ser un chat: el conversor también puede tomar las partes de otro de tus libros (desde un archivo de copia de seguridad o
desde el propio libro) y darte sus instrucciones una por una, para [rehacer un libro](#redrafting-a-book).

Para crear un libro directamente a partir de un chat (todos los mensajes, o cada pareja de usuario y asistente, una parte), consulta
[Importar desde SillyTavern](../books/managing-books.md#importing-from-sillytavern). El conversor sirve para el camino contrario: tienes el
chat a mano y vuelves a escribir la historia, con el modelo, a partir de instrucciones hechas del chat.

!!!
El Conversor funciona también en la [disposición para móvil](../phone.md#extensions); consulta [En el móvil](#on-a-phone).
!!!

<a id="the-converter-tab"></a>

## La pestaña Conversor

La barra lateral izquierda del [editor de historias](../books/story-editor.md) incluye una pestaña **Conversor** (con texto pequeño, y la pestaña se desplaza
cuando la barra es baja). Encima de sus dos listas está la sección **Convertir en detalles de turno**, cerrada hasta que la abres para que
las listas tengan espacio. Contiene:

| | |
|---|---|
| **Modelo** y **Protocolo** | Con qué trabaja la varita. Empiezan con el modelo y el protocolo del libro; la elección se guarda con el libro. |
| **Desde**, **Hasta** | El intervalo de mensajes con el que trabaja la varita. Escribe los números, haz clic en el chat o usa **Todo**. |
| Recuento de tokens | Cuántos tokens ocupa la petición: los mensajes del intervalo más el prompt y el lore (contado una sola vez). Úsalo para mantener el intervalo dentro del contexto del modelo. |
| **Convertir el intervalo** | La varita: pide al modelo los detalles de turno del intervalo. Se convierte en **Detener** mientras el modelo trabaja. |
| Botón del lápiz | Edita el prompt de la varita (variables `{{backgroundLore}}`, `{{chat}}`, `{{firstMessage}}`, `{{lastMessage}}`, `{{previousTurn}}`), con un botón **Predeterminado**. |
| **Ajustar a los turnos** | Mueve el intervalo a los límites de los turnos, véase más abajo. Se guarda con el libro. |
| **Modo automático** | Muestra los controles que convierten todo el intervalo por lotes, véase más abajo. |

<a id="align-to-turns"></a>

### Ajustar a los turnos

Un turno de la historia son los mensajes del usuario (las instrucciones) seguidos del mensaje del personaje. Con **Ajustar a los
turnos** marcado, cada intervalo que eliges (haciendo clic, escribiendo los números o con **Todo**) se mueve a los límites de los turnos:
el inicio retrocede hasta el primer mensaje de su turno, y el final retrocede hasta el último mensaje del personaje anterior,
de modo que el intervalo nunca termine en un mensaje del usuario que pertenece al turno siguiente. El final del chat se queda donde está. Un
intervalo que cae por completo en los mensajes del usuario previos a una respuesta se amplía hacia delante hasta esa respuesta.

<a id="auto-mode"></a>

### Modo automático

**Modo automático** muestra una línea con **Mensajes por lote**, el botón **Convertir por lotes** y cuántas peticiones supone,
con los tokens que ocupan en total. El botón divide el intervalo actual en lotes de ese número de mensajes y los envía
al modelo uno tras otro (tras pedir confirmación), igual que hace la varita con un solo intervalo. Con **Ajustar a los turnos**, cada
lote termina al final de un turno (el último mensaje del personaje dentro del tamaño, o el final del turno cuando este es más largo
que el tamaño), de modo que ningún turno se parte en dos; sin esa opción los lotes se cortan exactamente por el número, y un turno situado en el límite
puede quedar dividido en dos.

Mientras se ejecuta, el chat muestra el lote en el que va, la línea de estado indica qué lote es de cuántos, y el botón se convierte en
**Detener**. Los detalles de turno de cada lote se guardan en cuanto termina, como con la varita (los turnos que tocan el intervalo
y que no has marcado se sustituyen). Cuando todos los lotes terminan, el intervalo queda como lo tenías y se abre la pestaña
**Detalles del turno**. Un lote cuya respuesta no se puede usar (vacía, o que no coincide con lo pedido) se vuelve a enviar, hasta tres veces en total. Cuando lo detienes, o un lote sigue fallando, la notificación explica el motivo y el intervalo es lo que queda, de modo que puedes continuar desde ahí.

<a id="what-a-range-continues-from"></a>

### De dónde continúa un intervalo

El prompt indica al modelo los detalles del último turno que termina antes del intervalo (su escenario, el personaje del punto de vista, los personajes presentes
y las instrucciones, en `{{previousTurn}}`), de modo que los turnos del intervalo se mantienen en la misma escena hasta
que el chat la cambie. El personaje del punto de vista se elige para cada turno a partir de sus mensajes: aquel cuyos pensamientos relatan. Así es como un lote del modo automático continúa el anterior: los detalles de turno de
un lote se guardan antes de enviar el siguiente. Cuando no hay ningún turno antes del intervalo, esa parte del prompt se omite.

<a id="the-chat"></a>

## El chat

Sube el archivo `.jsonl` de un chat (en SillyTavern está en `data/<user>/chats/<character>/`, o expórtalo desde el
chat), o una conversación de LM Studio (`<number>.conversation.json` en la carpeta `.lmstudio/conversations` de tu carpeta personal). Los
dos se distinguen por lo que hay en el archivo. El chat no debe tener ramas: de cada mensaje se lee el swipe que se mostró (en LM Studio, la versión
que se mostró), y los mensajes ocultos del sistema y los vacíos se omiten; el prompt del sistema de una conversación de LM Studio, su razonamiento
y las llamadas a herramientas no son mensajes del chat. Si tu chat tiene ramas, importa primero la que quieras reescribir (consulta
[Importar desde SillyTavern](../books/managing-books.md#importing-from-sillytavern) para unir ramas en un árbol).

La pestaña **Chat** es una tabla de los mensajes: una casilla, el número y el mensaje, con el nombre de quien lo dijo en negrita encima del
texto (los mensajes del usuario se marcan con `»`).

- Marca la casilla de un mensaje que ya hayas revisado, para ver qué queda. El botón con la doble flecha
  encima de la tabla se desplaza hasta el siguiente mensaje sin marcar (el posterior al que marcaste o pulsaste por última vez, volviendo a empezar desde
  el principio al llegar al final).
- **Haz clic** en un mensaje para convertirlo en el intervalo, y **Mayús+clic** en otro para ampliar el intervalo hasta él. El intervalo se
  resalta y el recuento de tokens lo sigue.
- **Cambiar nombres** da otros nombres a los personajes, véase más abajo.
- El botón con la cruz encima de la tabla elimina del libro el chat y los detalles de turno (tras pedir confirmación).

![La pestaña Conversor con un chat y el intervalo elegido](../../images/plugin-stconverter-chat.png)

<a id="rename-names"></a>

### Cambiar nombres

Cuando los personajes tienen en tu historia otros nombres que en el chat (por ejemplo porque los cambiaste al
[importar el lore](../lorebooks/import-export.md#renaming-characters)), pulsa **Cambiar nombres** encima de los mensajes. Cada fila es un nombre antiguo,
elegido de la lista (quienes hablan en el chat y los personajes de los detalles de turno) o escrito a mano, y su nombre nuevo. **Guardar** cambia los nombres
al instante en los mensajes y en los detalles de turno que tengas, también en los marcados, y el modelo recibe los mensajes con los nombres nuevos; no hay que
volver a subir ni a convertir nada.

- Un nombre antiguo se sustituye dondequiera que aparezca como palabra completa, sin distinguir mayúsculas de minúsculas. Añade una fila para cada forma que use el chat (*Alice Liddell* y *Alice*).
- **Añadir los cambios de nombre del lorebook** añade los cambios de nombre hechos cuando se importó el lore del libro. El botón aparece cuando el lorebook del
  libro (o uno de sus sublorebooks) tiene las entradas que crea la importación con **Informar al modelo de los cambios de nombre**.
- Los nombres antiguos son siempre los del archivo, que se queda como está: cambia una fila para dar a un personaje otro nombre, quítala para recuperar el
  nombre antiguo.

Los cambios de nombre se guardan con el libro, también para el próximo chat que cargues. Funcionan igual para las partes de un libro.
<a id="turn-details"></a>

## Detalles del turno

Usa la varita y se abre la pestaña **Detalles del turno** con lo que ha preparado el modelo, en el orden del chat. Cada fila es un turno:
los mensajes de los que se compone y, en un solo elemento, el escenario, el personaje de punto de vista, los personajes presentes y
las instrucciones, cada uno bajo una línea en negrita con su nombre.
Al modelo se le indica que cubra cada mensaje del rango exactamente una vez; los números fuera del rango se recortan para ajustarlos a él.

- **Haz clic en una fila** para abrir el formulario de *nuevo turno* de la historia y copiar en él los cuatro campos del turno. Cambia lo que
  quieras y genera. (La casilla y el botón de borrar de una fila no abren el formulario.)
- Marca la casilla de un turno que ya hayas usado; la flecha doble va al siguiente turno sin marcar.
- El botón de unir de un turno **lo une con el siguiente**: se abre un formulario con los detalles de ambos ya juntos (los
  escenarios y las instrucciones uno debajo de otro, los personajes presentes de los dos, el personaje de punto de vista del primero; cuando
  el segundo turno tiene otro distinto, el formulario lo indica). Cambia lo que no encaje y pulsa **Unir**
  (o <kbd>Ctrl/Cmd+Enter</kbd>): las dos filas se convierten en una que cubre los mensajes de ambas, marcada solo si ambas lo estaban.
- Las flechas de un turno **lo suben o lo bajan** en la lista, para escribir los turnos en un orden distinto al que tienen en el chat (un turno
  conserva los mensajes que cubre). Los turnos creados a partir de las partes de un libro no se pueden mover: su orden es el de las partes.
- Si vuelves a usar la varita en un rango, **se sustituyen** los turnos anteriores que tocan ese rango, salvo los marcados; los turnos nuevos
  ocupan su lugar en el orden del chat y se conserva el orden que hayas hecho moviendo turnos.
- **Empezar de nuevo** borra todos los detalles del turno, también los marcados (previa confirmación), y elige todo el chat como rango, para convertirlo
  otra vez, por ejemplo con otro prompt u otro modelo. El chat con sus marcas, los cambios de nombre, el prompt y el modelo se mantienen.

![Los detalles del turno que ha preparado el modelo](../../images/plugin-stconverter-turns.png)

<a id="redrafting-a-book"></a>

## Reescribir un libro

Para escribir un libro de nuevo, parte por parte, carga el antiguo como fuente. La pestaña muestra **Subir un chat**, **Cargar una copia de seguridad** y
**Elegir un libro** mientras no tiene fuente:

- **Elegir un libro** abre una lista de tus libros (sin incluir aquel en el que estás). Se cargan las partes de la rama en la que está el libro,
  desde la primera parte hasta aquella en la que está ahora.
- **Cargar una copia de seguridad** toma un archivo de copia de seguridad de un libro: el JSON, el `.zip` con las imágenes, o un archivo que hayas descargado de las
  [copias de seguridad](../books/backups.md) de un libro. La copia solo se lee, no se restaura nada. La rama es la que tenía el libro
  cuando se hizo la copia.

De cada parte el conversor conserva las instrucciones, el escenario, el personaje de punto de vista, los personajes presentes y el texto de la parte,
y nada más (ni resúmenes, ni lorebook, ni razonamiento, ni imágenes, ni otras ramas, ni ajustes), de modo que un libro largo ocupa poco.
Un libro sin partes no carga nada, y una copia de seguridad cuyas partes no conducen de vuelta a la primera parte se rechaza por estar dañada.

La pestaña tiene entonces dos listas, como con un chat pero sin la varita (el libro ya tiene sus instrucciones, así que la sección **Convert
to turn details** no aparece):

- **Partes** es el texto de cada parte, con la misma casilla y la flecha hasta la siguiente parte sin marcar. Lee el texto antiguo junto
  a la historia que escribes.
- **Detalles del turno** tiene una fila por parte con su escenario, personaje de punto de vista, personajes presentes e instrucciones.
  **Haz clic en una fila** para pasarlos al formulario de nuevo turno de la historia, como con un chat, y genera la nueva parte. Marca los
  turnos que hayas terminado. Se pueden **unir** dos turnos como con un chat (el botón de unir del primero), para escribir dos partes
  del libro antiguo como una sola; los turnos unidos se guardan con el libro.

Con un libro solo se conserva una fuente. Para cargar otra, quita la actual con la cruz (previa confirmación); esto
también olvida las marcas hechas en ella.

<a id="on-a-phone"></a>

## En el móvil

En el diseño para móvil, la pestaña **Conversor** está en el panel lateral de la historia, junto al esquema y las demás pestañas de extensiones (abre el
panel con el botón de la parte superior izquierda de la historia). Todo lo anterior funciona igual, con estas diferencias:

- No hay tecla Shift, así que **el rango se elige con dos toques**: toca un mensaje para empezar el rango y toca otro para terminarlo (el rango va
  de uno a otro, en cualquier orden); el siguiente toque empieza un rango nuevo. También puedes escribir **Desde** y **Hasta** o usar **Todo**.
- Los detalles del turno no tienen una columna para los números de los mensajes: son la primera línea de cada turno (**Msj.**).
- **Toca un turno** y el panel se cierra y se abre el formulario de nuevo turno de la historia con los cuatro campos rellenos.
- La pestaña es más fácil de usar en horizontal; los diálogos (el prompt de la varita, la elección de un libro) se ajustan a la pantalla.

<a id="storage"></a>

## Almacenamiento

El archivo subido se guarda como un [recurso](../resources.md) tuyo (un chat de SillyTavern puede ocupar megabytes, con todo lo
que SillyTavern añade a los mensajes), vinculado al libro. Las partes de un libro se guardan del mismo modo, como un pequeño archivo JSON
(`<book name>.redraft.json`) con las instrucciones y el texto; el libro solo guarda las marcas. Las marcas, los detalles del turno, los cambios de nombre, el modelo y el prompt se guardan en
los atributos del libro, así que están en las [copias de seguridad del libro](../books/backups.md) y en las copias.

!!!warning
El archivo del chat no está en las copias de seguridad del libro, y una copia de un libro apunta al mismo archivo. Tras una restauración, las marcas y los detalles
del turno siguen ahí, pero el conversor vuelve a pedir el chat (sube el mismo archivo; esto sustituye los detalles del turno
y las marcas). Lo mismo ocurre con las partes de un libro: carga de nuevo el libro o la copia de seguridad y vuelve a marcar. Quitar la fuente
con la cruz elimina el recurso.
!!!
