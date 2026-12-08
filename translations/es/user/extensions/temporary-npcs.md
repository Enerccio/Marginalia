---
label: PNJ temporales
order: 30
---

# PNJ temporales

Personajes secundarios para las próximas escenas - un posadero, un guardia, el capitán de un barco - anotados como un nombre y un texto,
igual que pequeñas entradas de lorebook. Marcas los que el modelo debe conocer ahora; los PNJ marcados entran en el prompt de cada
turno del libro hasta que los desmarques, sin palabras clave de lorebook ni reglas de activación.

<a id="the-temporary-npcs-tab"></a>

## La pestaña Temporary NPCs

La barra lateral izquierda del [editor de historias](../books/story-editor.md) gana una pestaña **PNJ temporales** (en el panel desplegable de la historia
en un teléfono). En ella aparecen todos los PNJ que el libro puede usar:

- los PNJ de **todos mis libros**, compartidos por todos los libros que escribes,
- los PNJ de cada **folder** en la que está el libro (y de las carpetas que están por encima), compartidos por los libros de esa carpeta,
- los PNJ de **este libro**.

Cada fila muestra el nombre, el comienzo del texto y dónde se guarda el PNJ. La casilla que tiene delante pone el PNJ
en el prompt de los turnos de este libro. La marca se guarda por libro: un PNJ de todos mis libros puede estar marcado en un libro y no
en otro.

| Control | |
|---|---|
| **Inserción** | En qué parte del prompt entran los PNJ marcados, ver [más abajo](#where-they-go). Se guarda por libro. |
| **Buscar** | Muestra solo los PNJ cuyo nombre o texto contiene todas las palabras que escribes. |
| **Añadir** | Un PNJ nuevo. Elige dónde se guarda (**Guardado para**) y dale un nombre y un texto. |
| **Editar** | Modifica el PNJ seleccionado (o haz doble clic sobre él). Al cambiar **Guardado para**, se mueve a ese nivel. |
| **Eliminar** | Elimina el PNJ seleccionado. Un PNJ de todos mis libros o de una carpeta desaparece también para los demás libros. |
| **Mover a** | Mueve el PNJ seleccionado a todos mis libros, a una de las carpetas del libro o a este libro. Sigue marcado. |
| **Desmarcar todo** | Saca todos los PNJ del prompt de este libro. |

Debajo de **Inserción**, la pestaña muestra cuántos PNJ están marcados y cuántos tokens ocupan aproximadamente.

<a id="writing-an-npc-with-the-lore-generator"></a>

## Escribir un PNJ con el Lore Generator

Cuando el [Lore Generator](lore-generator.md) está instalado, el cuadro de diálogo del PNJ tiene un botón **Escribir con el generador de lore**. Este
abre la ventana del Lore Generator para el PNJ, con todo lo que ofrece para una entrada de lore: tus prompts de generación guardados, las
herramientas, el modelo, la generación y la compactación. El modelo lee todo el lore del libro. **Usar el texto**, en la parte inferior
de la ventana, pone el texto compactado en el campo **Texto** del PNJ y cierra la ventana; pulsa **Guardar** en el PNJ para conservarlo. Para
esto, el libro necesita un lorebook.

<a id="where-they-go"></a>

## Dónde se insertan

Los PNJ marcados se escriben uno detrás de otro, cada uno con su nombre en una línea propia (`### Name`) seguido de su texto.

| Insertion | |
|---|---|
| **Con el lore** | Se añaden después de las entradas de lorebook activadas, de modo que forman parte de {%{`{{backgroundLore}}`}%} en la plantilla maestra. Es la opción predeterminada. |
| **Antes de las instrucciones del turno** | Se ponen delante del prompt de usuario, como una entrada de lorebook insertada con *Before User Prompt*. |
| **Only where a template has {%{`{{temporary-npcs}}`}%}** | No se insertan solos: los colocas tú con la variable de plantilla. |

La variable {%{`{{temporary-npcs}}`}%} imprime los PNJ marcados del libro en cualquier [plantilla](../templates/templates.md) -
la plantilla maestra, el prompt de usuario, una entrada de lorebook, los prompts de resumen -, sea cual sea la opción de **Inserción** elegida. Si
la usas con *With the lore* o *Before the instructions*, el modelo recibe los PNJ dos veces, así que en ese caso elige *Only where a template
has it*. Los PNJ sin marcar nunca se envían.

<a id="storage"></a>

## Almacenamiento

Los PNJ de todos mis libros se guardan en tus ajustes de usuario, los de una carpeta con la carpeta y los de un libro (junto con las
marcas y la inserción) con el libro, de modo que cada uno entra en las copias de seguridad del lugar donde se guarda.
