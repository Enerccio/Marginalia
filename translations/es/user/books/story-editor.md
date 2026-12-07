---
label: Editor de historias
order: 90
---

# Editor de historias

La pestaña **Story** de un libro es donde escribes. Muestra las partes de la [rama activa](branches-and-story-tree.md)
desde el principio hasta el final.

![El editor de historias](../../images/hero-story-editor.png)

Esta página describe la disposición de escritorio. En un teléfono, la historia ocupa una sola columna y el esquema está en un panel desplegable; consulta
[Usar Marginalia en un teléfono](../phone.md#the-story).

| Zona | |
|---|---|
| **Outline** (izquierda) | Una entrada por parte, `#1`, `#2`... con el ID de la parte en la base de datos. Haz clic en una entrada para desplazarte hasta la parte (si todavía no está cargada, primero se cargan las partes anteriores). La cabecera muestra cuántas partes tiene la rama. Una parte que tiene un [resumen](summaries.md) lleva un pequeño icono de documento después de su entrada. La extensión [Chapter Marker](../extensions/chapter-marker.md) muestra aquí los títulos de los capítulos. |
| **Lorebook** (izquierda, junto a Outline) | Un vistazo al lore del libro, con un cuadro de búsqueda y una edición rápida del texto de una entrada; consulta [La pestaña del lorebook](#the-lorebook-tab). |
| **Annotations** (izquierda, junto a Outline) | Las [notas](annotations.md) sobre pasajes de la historia, de todo el libro. |
| **Planner** (izquierda, junto a Outline) | Las escenas que piensas escribir, una lista que rellenas a mano; consulta [La pestaña del planificador](#the-planner-tab). |
| **Story** (centro) | El texto de cada parte, con su menú (☰) y sus metadatos a la derecha, y debajo la barra inferior. |
| **Barra inferior** | El botón **Summaries** (icono de lista) y el menú de ajustes (⚙) a la izquierda, la línea de comandos y el botón **+** a la derecha. |

Así se ve un libro nuevo. Todo esto son pestañas que puedes organizar como quieras, incluida la historia; consulta
[Organizar las pestañas](#arranging-the-tabs). El separador entre la barra lateral y la historia se puede arrastrar, y Marginalia
recuerda dónde lo dejaste (se guarda con el libro) y vuelve a esa posición cuando abres el libro de nuevo.

La historia siempre se abre por abajo, en la parte más reciente. Un libro largo no se dibuja entero de una vez: solo se cargan
las últimas partes, y las anteriores se van añadiendo por arriba a medida que subes, sin mover la parte que estás leyendo. Las partes del
otro extremo se vuelven a descargar, de modo que no quedan cargadas más de las que indica el ajuste **Parts loaded at once in the story** de tu
[cuenta](../account.md) (si está vacío, se cargan todas). Si te desplazas más rápido de lo que llegan las partes, una marca *Loading
earlier parts* (o *later parts*) en el borde indica que hay más. Al hacer clic en una parte del esquema, o al encontrar una
con la búsqueda, se cargan las partes que la rodean, y al empezar una parte nueva vuelves al final de la historia.

<a id="searching-the-story"></a>

### Buscar en la historia

Encima del esquema hay un campo de búsqueda para el texto de la **rama en la que estás** (la búsqueda del árbol de la historia
busca en todas las ramas). Como un libro largo no se carga entero de una vez, la búsqueda del navegador (Ctrl+F) no puede encontrar
texto en las partes que no están cargadas; esta sí puede.

- Escribe lo que buscas; la búsqueda empieza cuando dejas de teclear. Si escribes varias palabras, todas deben estar en la misma parte; una frase
  va entre comillas dobles (`"old key"`) y `*` representa cualquier secuencia de caracteres (`light*house`). No se distingue entre mayúsculas y minúsculas.
- Cada lugar donde aparece una palabra es una coincidencia, y se numeran a lo largo de toda la rama. Debajo del campo verás
  *Match 3 of 27, in part #5* y una barra que indica por dónde vas. La historia se desplaza hasta la coincidencia y carga las partes que la rodean
  si no están cargadas.
- Los botones **arriba** y **abajo** van a la coincidencia anterior y a la siguiente (después de la última se vuelve a la primera).
  **Enter** en el campo hace lo mismo que el botón de abajo, y **Shift+Enter** lo mismo que el de arriba.
- Todas las coincidencias de las partes cargadas aparecen resaltadas en el texto, y la coincidencia en la que estás, con un color más intenso. Vacía el
  campo para quitar el resaltado.

En el teléfono, la búsqueda está en el panel del esquema; el panel se cierra al mostrar una coincidencia, así que vuelve a abrirlo para ir a la siguiente.

<a id="the-lorebook-tab"></a>

### La pestaña del lorebook

La pestaña **Lorebook** de la barra lateral muestra el lore del lorebook del libro sin salir de la historia, así que no tienes que
cambiar de pestaña para comprobar lo que dice una entrada o para corregir una palabra en ella. Se vuelve a leer cada vez que regresas a la pestaña *Story*, de modo que
los cambios que hayas hecho en la pestaña *Lorebook* del libro se ven al instante.

- El **cuadro de búsqueda** de la parte superior muestra solo las entradas que contienen el texto en su nombre, contenido, nota o filtro (no se distingue entre mayúsculas y minúsculas).
- El **lápiz** de una entrada abre una pequeña ventana con su nombre, si se usa o no, el filtro y cómo se busca, el contenido
  y la nota; **Save** los guarda (las etiquetas, el orden y los ajustes de activación se cambian en la pestaña *Lorebook* del libro). No se puede
  cambiar nada mientras un agente está trabajando en el lorebook.
- El **botón de ampliar** (⤢) abre el [editor de lorebook a pantalla completa](../lorebooks/lorebooks.md#editing-in-full-screen) (solo en escritorio): el que está
  junto al cuadro de búsqueda lo abre en el lorebook, el de una entrada, en esa entrada, y el de un sublorebook (con *Include sub lorebooks*), en
  ese lorebook. La pestaña se vuelve a cargar cuando cierras el editor.

- Cada entrada es una fila con su nombre y el lápiz; la flecha la despliega para mostrar su **contenido** (con formato Markdown) y el **texto que la activa** (el
  *Filtering Text/Pattern*, con una indicación cuando es una expresión regular).
- **Include sub lorebooks** muestra el lorebook y cada uno de sus sublorebooks (y los de estos, sea cual sea la profundidad) como filas propias, con sus entradas
  debajo; haz clic en la flecha de un lorebook para ocultar sus entradas. Sin esta opción solo se enumeran las entradas del lorebook del libro.
- Las entradas y los lorebooks que están desactivados (no se usan para la historia) se muestran atenuados.
- Un libro sin lorebook muestra un aviso en su lugar.

![La pestaña Lorebook con dos entradas desplegadas](../../images/story-lorebook-tab.png)

Como todas las pestañas del editor, se puede arrastrar fuera para convertirla en un panel propio; consulta más abajo.
<a id="the-planner-tab"></a>

### La pestaña del planificador

La pestaña **Planner** es una lista de las escenas por las que quieres que pase la historia, en el orden que quieras. Cada escena son los detalles del turno
que la escribe: un **título** para la lista, la **ambientación de la escena**, el **personaje con el punto de vista (POV)**, los **personajes presentes** y las **instrucciones**, los mismos cuatro
campos que en el formulario de nuevo turno.

![La pestaña Planner con cuatro escenas, la primera ya escrita](../../images/planner-tab.png)

- **Add scene** abre un formulario para una escena nueva, que se añade al final de la lista. El lápiz edita una escena, las flechas la suben o la bajan y la papelera la elimina.
- El **+** de la fila de una escena **inserta una escena nueva** justo debajo, entre esa escena y la siguiente.
- El botón de fusión de una escena **la fusiona con la siguiente**: se abre un formulario con los detalles de ambas ya unidos (los dos títulos, las ambientaciones
  y las instrucciones una debajo de otra, los personajes presentes de ambas y el personaje POV de la primera; cuando la segunda escena tiene otro, el formulario
  indica cuál). Cambia lo que no encaje y pulsa **Merge** (o <kbd>Ctrl/Cmd+Enter</kbd>): las dos escenas se convierten en una, en el lugar de la primera. Esta queda
  como hecha solo si las dos lo estaban.
- **Import from the branch** añade una escena por cada parte de la rama en la que está el libro (desde la primera parte hasta la más reciente) que tenga detalles de turno: su
  ambientación, personaje POV, personajes presentes e instrucciones, con la primera línea de las instrucciones como título. Las partes sin detalles de turno
  se omiten, y las escenas se añaden después de las que ya tienes, sin marcar como hechas. Úsalo para planificar la reescritura de una historia que ya has escrito: importa, fusiona los turnos
  que van juntos, inserta lo que falte y luego escribe las escenas en una rama nueva o en una copia del libro.
- La casilla que hay delante de una escena indica que está **hecha** (escrita): el título aparece tachado y la escena atenuada. Nada la marca por ti; márcala
  cuando hayas escrito la escena. La línea que hay sobre la lista cuenta cuántas están hechas.
- **Haz clic en una escena** para poner sus detalles en el **formulario de nuevo turno** (el formulario se abre con la ambientación, el POV, los personajes presentes y las instrucciones de la
  escena; lo que hubiera allí se sustituye) y pulsa **Generate** cuando estés conforme. En el teléfono, primero se cierra el panel lateral.
- **Write automatically** escribe las siguientes escenas que no están hechas, una tras otra, en su orden, sin que tengas que
  hacer ningún clic. Elige cuántas (por defecto, todas). Cada escena pasa por el ciclo completo de una parte que generas: la parte se
  genera a partir de los detalles de la escena, después se ejecuta [lo que sigue a una parte generada](#what-follows-a-generated-part) (la
  anotación y el nuevo borrador automáticos, los traductores, los rastreadores, el audio, según los tenga el libro), la escena se marca como hecha y empieza
  la siguiente.
  - **Summarize while writing** (activado por defecto) evita que el prompt pierda las escenas más antiguas: después de una escena, cuando las partes
    sin [resumen](summaries.md) suman más de lo indicado en **Summarize when the text without a summary is over**, se
    resumen, pero al menos lo indicado en **Keep the newest text without a summary** se queda tal cual. Los resúmenes siempre terminan al final de una
    parte. Fusionar resúmenes antiguos en [metarresúmenes](summaries.md#meta-summaries) sigue siendo cosa tuya.
  - **Pause**, en su entrada del [panel de las ejecuciones](#the-panel-of-the-runs), deja que termine el trabajo en curso (la escena, o el paso
    posterior a su parte) y luego se detiene antes del siguiente paso o escena; **Resume** continúa. También retiene lo que sigue a la parte de la escena: pausa
    mientras se escribe una escena para revisarla antes de su anotación, o durante la anotación para corregir las notas antes del nuevo borrador.
    Un **Resume** en cualquiera de las dos entradas hace que ambas continúen.
  - No arranca si algún paso posterior a una parte se quedaría esperándote: la anotación automática que pregunta antes de añadir sus notas,
    o un nuevo borrador que pregunta antes de aplicarse. Primero haz que el libro los acepte sin preguntar (o desactívalos); el mensaje nombra
    los pasos.
  - La ejecución es una sola entrada del [panel de las ejecuciones](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, y su **Stop** la detiene
    donde esté: las escenas escritas hasta ese momento siguen marcadas, la escena en curso no se marca (su parte permanece en la historia). Cerrar la
    página también la detiene, igual que un paso que falle; un mensaje indica cuántas escenas se escribieron.

  ![Write automatically: cuántas escenas, y los resúmenes por el camino](../../images/planner-write-automatically.png)
- Las escenas se guardan con el libro, así que están en sus copias de seguridad y en sus copias. Un modelo también puede añadir escenas: el [asistente de trama](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  de la extensión Arc Outline y un [agente](../agents.md) pueden leer y modificar el planificador con [comandos](../commands/index.md#the-planner); la lista
  muestra al instante lo que hayan añadido.

![El formulario para una escena nueva](../../images/planner-scene-dialog.png)

![Un clic en una escena rellena el formulario de nuevo turno con sus detalles](../../images/planner-new-turn.png)

Como cualquier pestaña del editor, se puede arrastrar fuera para convertirla en un panel propio; consulta más abajo.

<a id="arranging-the-tabs"></a>

### Organizar las pestañas

El editor es un conjunto de pestañas: la propia **Story** (las partes y la barra inferior que hay debajo), el **Outline**, el **Lorebook** y las
pestañas que añaden las [extensiones](../extensions/index.md) (Characters, Arcs, Side Query...). Arrastra una pestaña por su cabecera para
reorganizarlas (solo en el escritorio; el teléfono mantiene una sola columna con el esquema en un panel lateral). Un libro nuevo tiene el Outline y el Lorebook en un panel
a la izquierda y la Story en una columna propia a la derecha; puedes poner la historia donde quieras, por ejemplo en el centro con el
esquema a un lado y el lore al otro, o encima del esquema:

- Suéltala en una de las franjas discontinuas que aparecen encima, entre y debajo de los paneles de una columna para **separarla** en un
  panel propio dentro de esa columna; los paneles de una columna se apilan uno debajo de otro.
- Suéltala en una de las franjas altas que aparecen a la izquierda, a la derecha o entre las columnas para **separarla a un lado**: obtiene una
  columna propia, junto a las demás. Ensancha el editor con los divisores para hacer sitio a más columnas.

Los paneles y las columnas están separados por divisores: arrástralos para dar a cada panel el espacio que necesites. Los tamaños se guardan
con la disposición.

![La barra lateral con Characters en una columna propia y Side Query debajo](../../images/story-editor-tabs.png)

- Suéltala en la cabecera de pestañas o en el cuerpo de otro panel para **unirla** a ese panel (si la sueltas sobre una pestaña, se coloca antes de esa
  pestaña; si la sueltas en el cuerpo, se coloca la última). Un panel que pierde su última pestaña desaparece, y lo mismo ocurre con una columna sin paneles.

La disposición y los tamaños se guardan con el libro, así que son los mismos la próxima vez que lo abras y en cualquier navegador, y también se guarda la pestaña que muestra
cada panel. La pestaña de una extensión que no está cargada conserva su sitio para cuando
la extensión vuelva.

La historia siempre está en algún sitio: su pestaña no se puede cerrar, y una pestaña que comparte panel con otras queda oculta
mientras haya otra seleccionada. Todo lo que muestra una parte trae de vuelta la historia: hacer clic en una entrada del esquema o en un resultado de la
búsqueda, elegir una rama en el [árbol de la historia](branches-and-story-tree.md) e iniciar una generación seleccionan primero la
pestaña **Story**. Mientras una generación prepara su prompt (normalmente unos segundos), las demás pestañas están desactivadas; en cuanto el modelo empieza a escribir, se pueden
usar de nuevo; consulta [más abajo](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Minimizar pestañas

Todas las pestañas salvo la de la historia tienen un pequeño botón **⌄** (una flecha hacia abajo) junto a su nombre. Sirve para **minimizar** la pestaña: la pestaña sale de su panel (un panel
con todas sus pestañas minimizadas desaparece por el momento) y en una barra al borde del editor aparece un icono redondo que la representa, un círculo de color con un dibujo (una lista para
el esquema, un libro para el lorebook, un bocadillo para las anotaciones, una lupa para Side Query, etc.; una pestaña de una
extensión que no tenga dibujo recibe una o dos letras). Pasa el ratón por encima del icono para ver de qué pestaña se trata. No se cierra nada: la pestaña conserva lo que estaba mostrando. Haz clic en el
icono y la pestaña vuelve al panel y al lugar entre las pestañas donde estaba, y se muestra.

La barra está presente mientras haya alguna pestaña minimizada. El botón de su parte superior (las flechas en círculo) envía la barra al siguiente lado del
editor, en el sentido de las agujas del reloj: izquierda, arriba, derecha, abajo. La historia no se puede minimizar, así que siempre hay algo en la pantalla.

![Pestañas minimizadas en la barra al borde del editor](../../images/story-minimized-tabs.png)

Los iconos siguen el orden alfabético de los nombres de las pestañas hasta que lo cambies: arrastra un icono sobre otro y ocupará
el lugar de ese. Qué pestañas están minimizadas, dónde está la barra y el orden de los iconos se guardan con el libro, junto con la disposición y los tamaños.

<a id="maximizing-a-tab"></a>

### Maximizar una pestaña

Haz **doble clic** en el nombre de una pestaña y esta ocupará sola todo el editor: las demás pestañas, los demás paneles y la barra de pestañas
minimizadas quedan ocultos por el momento. Vuelve a hacer doble clic y todo regresa a como estaba, con los mismos paneles, tamaños y
pestañas visibles. Abrir otra pestaña (desde el menú o con un atajo de teclado) también lo restaura todo. La maximización no se guarda
con el libro: un libro que se vuelve a abrir muestra todos sus paneles.

<a id="the-default-arrangement"></a>

### La disposición predeterminada

Un libro nuevo se abre con la disposición estándar (el esquema, el lorebook y las anotaciones a la izquierda, la historia a la
derecha). Para convertir tu propia disposición en la estándar, coloca las pestañas como te gusten (paneles, tamaños, pestañas minimizadas, el lado de
la barra) y elige **Save layout as my default** en el menú de ajustes (⚙) de la historia. A partir de entonces, todo libro que no tenga una disposición
propia (un libro que no hayas reorganizado) se abrirá con ella; un libro que hayas organizado conserva su disposición. La disposición predeterminada
se guarda en tus ajustes de usuario.

Para volver a la disposición predeterminada, elige **Restore default layout** en el menú de ajustes (⚙) de la historia y confirma. Es
la que guardaste, o la estándar si no guardaste ninguna. Solo devuelve las pestañas a su sitio (y olvida los tamaños y lo que está
minimizado): tus textos, la pestaña que muestra cada panel y las pestañas de las extensiones se mantienen, estas últimas en el primer panel.

<a id="writing-the-next-part"></a>

## Escribir la siguiente parte

1. Haz clic en **+** en la esquina inferior derecha. Se abre el panel *New Turn Instructions*.
2. Rellena los campos. Todos son opcionales, pero el modelo necesita al menos alguna indicación:

   | Campo | |
   |---|---|
   | **Scene Setting** | Dónde y cuándo transcurre la parte, p. ej. *El faro, una noche tormentosa de finales de otoño*. |
   | **POV Character** | Desde el punto de vista de quién se escribe la parte. |
   | **Present Characters** | Quién está en la escena y en qué estado. |
   | **Instructions** | Qué debe ocurrir en esta parte. |

   *Scene Setting*, *POV Character* y *Present Characters* se rellenan a partir de la última parte, así que solo tienes que cambiar
   lo que sea distinto. *Instructions* empieza vacío cada vez.
3. Haz clic en **Generate**.

![El panel New Turn Instructions](../../images/new-turn-instructions.png)

La nueva parte aparece al final y se va completando a medida que el modelo la escribe. En los [modelos de razonamiento](../inference-providers.md#reasoning-models),
primero aparece el razonamiento bajo **View Reasoning**.

Mientras se genera una parte, el botón **+** se convierte en un botón rojo **Stop**. Al detener la generación, el texto escrito hasta
ese momento se conserva como la parte.

<a id="while-a-part-is-generated"></a>

### Mientras se genera una parte

Durante los primeros segundos, mientras se compone el prompt a partir del libro, toda la ventana del libro espera. En cuanto el modelo empieza
a escribir, solo quedan retenidas la nueva parte y las partes anteriores:

- **La nueva parte** no se puede tocar hasta que esté terminada: ni editar, ni menú.
- **Las partes anteriores** se quedan donde están: puedes editarlas, anotarlas y reescribir sus borradores, pero no eliminarlas, fusionarlas ni crear ramas desde ellas, y la
  historia permanece en su rama (sin swipes y sin cambiar de rama). Un cambio en una parte anterior, o en el lore, no llega a la
  parte que se está escribiendo: su prompt ya estaba compuesto. Cuenta para lo que venga después.
- **Todo lo demás está libre**: el lore, los ajustes y el prompt del libro, las pestañas de la barra izquierda (Side Query, Arc Outline, notas...),
  la barra de comandos. Una petición al modelo espera a que haya una conexión libre del modelo si la generación ocupa la única que hay.
- **En espera**: un segundo turno, buscar y reemplazar, una importación al libro y el borrado masivo. Las pestañas del árbol y de copias de seguridad también esperan.

Lo que la ventana muestra atenuado también se rechaza cuando lo pide un comando, un agente o una extensión: Marginalia indica qué lo está impidiendo
(*This is in use: …*).

**Salir del libro detiene la generación.** El botón de salida pregunta antes; *Yes* equivale a **Stop**: se conserva lo que ha llegado. Cerrar
la pestaña del navegador hace lo mismo, y el navegador pregunta antes de cerrar o recargar la pestaña mientras se genera una parte. Una breve pérdida
de la red, o un portátil cerrado durante un minuto, no cuentan como salir: la página vuelve y muestra lo que ha llegado entretanto.

Cuando el modelo devuelve un error (servidor inaccesible, clave de API incorrecta, contexto demasiado largo...), el error se muestra.
Si todavía no ha llegado ningún texto, la historia se queda como estaba: una parte o un swipe nuevos se eliminan y una parte regenerada recupera su
texto anterior. El texto que ya hubiera llegado antes del error se conserva, como con **Stop**. Soluciona el problema y
vuelve a generar.

La forma en que los campos entran en el prompt la define el [User Prompt](prompts.md#user-prompt) del libro. Con el user prompt
predeterminado, el modelo los recibe como *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* y *Plot Specifications for the Next Part*.

!!!
El texto se escribe en Markdown: `*italics*`, `**bold**`, `# Heading`, etc. se muestran con formato. Una parte con un
encabezado `#` es un capítulo para la extensión [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Redactar un borrador de las instrucciones

¿No sabes qué debería pasar a continuación? **Draft Instructions**, bajo el campo *Instructions* del panel, permite que el modelo escriba
las instrucciones en tu lugar, tal como lo harías tú. Se abre una ventana con:

| | |
|---|---|
| **Guidance** | De qué debería tratar la parte: una idea aproximada, una dirección («ella se enfrenta a él por la carta») o nada en absoluto, y entonces el modelo continúa la historia por donde esta lleve. Empieza con lo que ya hayas escrito en *Instructions*. |
| **Plan of the Story** | Solo cuando algo proporciona uno. [Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) lo hace, con los datos del capítulo actual. Es de solo lectura; el modelo lo sigue. |

**Draft Instructions** pone en marcha el modelo y va mostrando la respuesta en **Drafted Instructions**, que puedes cambiar o vaciar
antes de continuar; **Draft Again** lo intenta una vez más y **Stop** conserva lo que haya llegado. No se cambia nada hasta que hagas clic en
**Use as Instructions**: entonces el texto reemplaza el campo *Instructions* del panel (los demás campos no se tocan) y el panel se abre
de nuevo, listo para **Generate**.

El modelo recibe la historia hasta el momento (la parte más antigua en forma de [resúmenes](summaries.md), como en una generación), la ambientación de la escena, el punto de vista y
los personajes presentes que estén en el panel, el lore de la última parte, tus instrucciones más recientes como ejemplos de cómo las escribes, tu
orientación y el plan. No ve las entradas de tu lorebook que activaría un turno nuevo. La petición es el
[prompt de suplantación](prompts.md#impersonate-prompt). El modelo es el del libro; redactar el borrador consume tokens como cualquier petición.

![Redacción del borrador de las instrucciones del siguiente turno](../../images/impersonate-dialog.png)

Lo mismo hace el comando [`/impersonate`](../commands/index.md), que devuelve el texto. Los [agentes](../agents.md) no disponen de él: escriben
la historia con sus propias instrucciones.
<a id="the-settings-menu"></a>

## El menú de ajustes

El menú de ajustes (⚙) de la barra inferior reúne lo que actúa sobre toda la historia. **Search and replace** está arriba del todo; el resto está en submenús
(también en el teléfono, salvo los elementos exclusivos de escritorio):

| Submenú | Elementos |
|---|---|
| **Appearance** | **Change Styles For Text**, **Highlight Generated Text** y **Annotations in the margin** (solo en escritorio, el último) |
| **Analysis** | **Annotate a range of parts with AI**, **Create summaries**, **Take lore notes with an agent**, **Automatic annotation**, **Phrase watch list**, **Branch Tokens**, **Lore Usage**, **Statistics** |
| **Import & export** | **Import**, **Export story** (y los elementos de las extensiones que importan o exportan, como **Export instructions**) |
| **Cleanup** | **Clear history of the book**, **Empty trash of the history**, **Mass delete** |
| **Layout** (solo en escritorio) | **Save layout as my default**, **Restore default layout** |

Los elementos que aportan las [extensiones](../extensions/index.md) están en el submenú que les corresponde, o al final del menú. Las teclas de los elementos están en
*Settings → Keyboard shortcuts*, donde cada elemento se nombra junto con su submenú (*Analysis › Statistics*). Las secciones siguientes indican dónde está cada elemento.

<a id="the-part-menu"></a>

## El menú de la parte

Cada parte tiene un menú (☰) en su esquina superior derecha. **Edit**, **Discard Changes**, **Regenerate**, **Swipe**, **Redraft**, **History** e **Images** están en el
propio menú, **Delete** es su último elemento, y el resto está en cuatro submenús: **Annotations** (*Annotate part*, *Annotate with AI*), **Summary**
(*Generate summary* / *View summary*, *Delete summary*), **Inspect** (*Show Prompt*, *Compare Prompt*, *Token Usage*, *Lore Usage*) y **Branch & merge** (*Branch Story*,
*Merge into previous part*). Un submenú que no tiene nada para la parte no se muestra. El Reviewer añade su submenú **Review** después de *Summary*. Los elementos:

| Elemento | |
|---|---|
| **Edit** | Convierte el texto en un campo editable. **Save** (el mismo elemento del menú) lo guarda. Al iniciar una generación o salir de la pestaña también se guardan las ediciones abiertas. |
| **Discard Changes** | Solo mientras se edita el texto: cierra el campo sin guardar, y la parte conserva el texto con el que se guardó por última vez. Si has cambiado el texto, primero se te pregunta. |
| **Regenerate** | Vuelve a escribir la última parte, reemplazando su texto. Solo en la última parte. |
| **Swipe** | Escribe otra versión de la última parte y conserva la anterior como una rama aparte. Solo en la última parte. Consulta [Ramas y árbol de la historia](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Redraft** | Permite que el modelo vuelva a escribir esta parte a partir de tus instrucciones, en cualquier parte, consulta [más abajo](#redrafting-a-part). No mientras se edita el texto. |
| **History (n)** | Las [versiones del texto](version-history.md) de la parte, con el número de versiones: compáralas, recupera una, ponle nombre a una. No mientras se edita el texto. |
| **Annotate part** | Crea una [nota](annotations.md#making-an-annotation) sobre toda la parte. Para anotar palabras, selecciónalas y haz clic derecho (**Annotate selection**). |
| **Annotate with AI** | Permite que un modelo [revise la parte](annotations.md#letting-a-model-annotate) y proponga notas. No mientras se edita el texto. Para varias partes a la vez, usa **Annotate a range of parts with AI** en el menú de ajustes (⚙), y para cada parte nueva, **Automatic annotation** (consulta [Anotaciones](annotations.md#annotating-every-new-part-automatically)). |
| **Branch Story** | Empieza una rama nueva desde esta parte, consulta [Ramas y árbol de la historia](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Merge into previous part** | Añade el texto de esta parte a la parte anterior, consulta [más abajo](#merging-a-part-into-the-previous-one). No en la primera parte. |
| **Show Prompt** | Muestra el prompt exacto que se envió al modelo para esta parte, en las pestañas *YAML*, *JSON* y *Raw*. |
| **Token Usage** | Muestra cómo se usó el contexto del modelo para esta parte: un gráfico de las secciones del prompt (instrucciones del modelo, lore, las imágenes del lore, resúmenes, la historia hasta el momento, tus instrucciones, el espacio reservado para la respuesta) y el tamaño de cada mensaje enviado al modelo. Si parte de la historia no cupo, indica cuántas partes quedaron fuera. Las partes escritas antes de que esto se registrara no tienen gráfico. |
| **Lore Usage** | Enumera las entradas del [lorebook](../lorebooks/index.md) que entraron en el prompt de esta parte, con los tokens que costó cada una y qué la encontró (el prompt, o el contenido de otra entrada cuando el lorebook busca en mayor profundidad). Las partes escritas a mano, las escritas antes de que esto se registrara o las escritas para un libro sin lorebook indican que no se registró nada. Para todo el libro, usa **Lore Usage** en el menú de ajustes (⚙), consulta [más abajo](#which-lore-entries-were-used). |
| **Images** | Adjunta imágenes a la parte, consulta [Imágenes](#images). |
| **Generate summary** / **View summary** | Resume la historia hasta esta parte, o muestra el resumen, consulta [Resúmenes](summaries.md). |
| **Delete summary** | Quita el resumen de esta parte. En el caso de un [metarresumen](summaries.md#meta-summaries), pregunta si quieres deshacerlo o eliminarlo por completo. |
| **Delete** | Elimina la parte, consulta [más abajo](#deleting-a-part). |

*Regenerate* y *Swipe* usan los detalles del turno de la última parte (consulta [más abajo](#turn-details)). Para cambiar lo que
debe ocurrir, edítalos primero.

![El menú de una parte, con el submenú Inspect abierto](../../images/story-part-menu.png)

![Token Usage de una parte](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadatos de la parte

Junto a cada parte:

| | |
|---|---|
| **Order #n \| DB ID: m** | La posición de la parte en la rama, y su ID en la base de datos. |
| **Model** | El proveedor de inferencia que escribió la parte. |
| **Tokens: x (y)** | `x` tokens de texto en la parte, `y` tokens en el prompt que la produjo. |
| **Words** | Palabras de la parte. |
| **Turn Details** | Las instrucciones a partir de las cuales se escribió la parte. |

<a id="turn-details"></a>

### Detalles del turno

**Turn Details** abre los campos *Scene Setting*, *POV Character*, *Present Characters* e *Instructions* a partir de los cuales
se escribió la parte. En la última parte se pueden cambiar (los cambios se guardan al momento) y los usan *Regenerate* y
*Swipe*. En las partes anteriores son de solo lectura.

![Detalles del turno de una parte](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Editar el texto

El texto generado es tuyo y puedes cambiarlo. Elige **Edit** en el menú de la parte, cambia el texto y elige **Save**. Las partes
editadas se envían al modelo tal como las has dejado.

Editar una parte que abarca un [resumen](summaries.md) deja ese resumen desactualizado; Marginalia lo detecta en la siguiente
generación y descarta el resumen. Para que esto no te pille por sorpresa, **Save** comprueba primero el texto nuevo: cuando
fuera a dejar resúmenes desactualizados, una ventana indica cuántos y ofrece **Back to editing** (no se guarda nada y el editor sigue
abierto con tu texto), **Save anyway** (los resúmenes quedan desactualizados) y **Save and revalidate summaries** (el texto se
guarda y los resúmenes siguen siendo válidos, para un cambio que no altera lo que dicen, como una errata). La comprobación se hace con
**Save** (el menú, el atajo y el botón del editor); los guardados automáticos, por ejemplo cuando inicias una generación
con el editor abierto, no preguntan.

<a id="keyboard-shortcuts"></a>

## Atajos de teclado

En un ordenador (el [diseño para teléfono](../phone.md) no tiene ninguno), el ciclo de escritura se puede manejar con el teclado:

| Tecla | |
|---|---|
| `+` | Abre el panel *New Turn Instructions* con el cursor en *Instructions*. |
| `Ctrl+Enter` | Genera desde el panel abierto. `Esc` lo cierra; el teclado vuelve a la historia. |
| `Ctrl+.` | Detiene la generación en curso. |
| `s` / `r` | **Swipe** / **Regenerate** en la última parte. |
| `e` | Abre el editor de la parte más visible en la pantalla (la última parte cuando no hay ninguna). |
| `Ctrl+S` | Guarda la parte que se está editando (también mientras el cursor está en su texto). |
| `/` | Pone el cursor en la barra de comandos (primero se muestra la pestaña de la historia). |
| `Ctrl+Shift+F` | Abre la pestaña *Outline* y pone el cursor en la búsqueda de la rama (`Enter` / `Shift+Enter` van a la coincidencia siguiente / anterior). |
| `Ctrl+Shift+H` | Abre la ventana *Search and replace* del libro. |
| `a` | **Annotate selection**: crea una nota sobre el texto seleccionado en una parte. |
| `Alt+PageDown` / `Alt+PageUp` | Muestra la pestaña siguiente / anterior, recorriendo las pestañas de todas las hojas en el orden del diseño y volviendo a empezar. |

Una tecla sin `Ctrl`, `Alt` o `Meta` (como `+`, `s`, `r`, `e`, `a`, `/`) solo funciona cuando ningún campo de texto tiene el foco, así que
nunca estorba al escribir. Los atajos funcionan en la pestaña de la historia del libro abierto y no mientras haya otra ventana
abierta por encima. Los botones muestran su tecla en la descripción emergente, y el menú de la última parte la muestra después de *Edit*, *Regenerate* y *Swipe*. En un Mac, `Cmd` funciona donde una tecla indica `Ctrl` (a menos que hayas asignado esa tecla `Cmd` a otra acción). Puedes cambiar todas las teclas en
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Eliminar una parte

**Delete** quita la parte de la historia. Las partes que la seguían se quedan y continúan desde la parte anterior, así que
eliminar una parte en medio de la historia simplemente la saca. Si eliminas la última parte, la anterior pasa a ser el nuevo
final de la rama.

<a id="deleting-many-parts-at-once"></a>

### Eliminar muchas partes a la vez

El menú de ajustes (⚙) tiene **Mass delete**. Al activarlo aparece una casilla a la izquierda de cada parte y, debajo de
la historia, una barra con el número de partes marcadas y un botón **Delete**. Marca las partes de las que quieras deshacerte (las marcas se conservan
mientras te desplazas, aunque la historia solo carga una ventana de las partes); con **Shift + clic** en una casilla marcas (o desmarcas) todas las partes
que hay entre ella y la que pulsaste antes; una parte marcada se tiñe de rojo. Después pulsa **Delete**: tras una confirmación, las partes se eliminan
una a una mientras se muestra una barra de progreso que no se puede detener. Se eliminan igual que una sola parte: las partes que seguían a una parte
eliminada continúan desde la anterior a ella, y las partes eliminadas van a la papelera. Luego se vuelve a mostrar la historia y el borrado masivo
queda desactivado. **Cancel** en la barra, o elegir otra vez **Mass delete**, lo desactiva sin eliminar nada. Iniciar una
generación también lo desactiva. Una parte marcada sobre la que esté trabajando una ventana o una traducción se queda en la historia, y Marginalia dice qué
la tiene ocupada.

![Borrado masivo con algunas partes marcadas](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Reescribir una parte

**Regenerate** y **Swipe** solo actúan sobre la última parte y la escriben desde cero. **Redraft** actúa sobre cualquier parte, incluso una
antigua en medio de la historia, y conserva lo que no pidas cambiar. Elige **Redraft** en el menú de la parte:

1. Escribe qué debe cambiar en **Instructions for the redraft**: *añade más diálogo entre los dos*, *alarga la
   pelea*, *quita la explicación del mapa*, *deja el final como está*. Si dejas las instrucciones vacías, la parte se vuelve a escribir con
   los mismos acontecimientos.
2. Elige **Length** si la parte debe quedar **Shorter** o **Longer** (el valor predeterminado es **Same length**): después de tus instrucciones
   se añade una frase que lo pide (consulta [Redraft Shorter Prompt y Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Elige **Redraft**. El texto va apareciendo en **Redrafted text**; **Stop** lo termina antes de tiempo. Elige **Redraft again** para
   hacer otro intento, con otras instrucciones si quieres. **Differences** muestra, palabra por palabra, qué ha cambiado respecto a la parte.
   Cuando la parte tiene [anotaciones](annotations.md) abiertas, **Deal with the open annotations of the part** (marcada al principio)
   se las da también al modelo, y **Apply** las marca como resueltas.
3. El texto reescrito es un campo que todavía puedes editar (el icono de su esquina lo agranda para que quepa todo el texto), y **Differences** sigue tus cambios. **Apply** sustituye el texto de la parte por él; **Close** lo
   descarta. Nada cambia en el libro antes de **Apply**.

![La ventana de reescritura: las instrucciones, el texto nuevo y las diferencias](../../images/redraft-dialog.png)

El modelo recibe los [prompts de reescritura](prompts.md#redraft-prompt): la parte, tus instrucciones, la historia anterior
a la parte (la historia más antigua en forma de [resúmenes](summaries.md) donde los haya válidos, y el resto como texto, empezando por la parte más reciente
cuando no cabe todo), tanta historia posterior a la parte como quepa (hasta una cuarta parte del espacio), el lore que los
lorebooks dan ahora a esa parte (se calcula de nuevo para el turno de la parte, así que un cambio en una entrada llega a la reescritura; el lore
con el que se escribió la parte solo se usa cuando el libro no tiene ningún lorebook), el punto de vista, el tiempo verbal y el estilo del libro, y la ambientación de la escena, el personaje del punto de vista, los
personajes presentes y las instrucciones del turno del que salió la parte. La historia posterior a la parte está ahí para que el texto nuevo siga
conduciendo a ella: los acontecimientos de los que dependen las partes siguientes deben mantenerse.

La parte conserva su lugar, su resumen, sus imágenes y los datos de cómo se generó; se sustituyen el texto, sus palabras y sus tokens,
y la parte cuenta como editada. Aplicar la reescritura es una edición como **Save** en el editor, así que los [resúmenes](summaries.md)
que describen el texto antiguo quedan desactualizados, y Marginalia dice cuántos son. Un resumen en la propia parte es uno de ellos.

Cuando un resumen describe la parte (la parte tiene uno, o lo tiene una parte más reciente de la rama), la ventana tiene la casilla
**Revalidate the summaries this redraft makes outdated**, desmarcada al principio. Márcala cuando los resúmenes sigan diciendo
lo correcto (la reescritura cambió la redacción, no lo que ocurre): entonces **Apply** vuelve a calcular su hash y siguen siendo
válidos. Déjala desmarcada cuando hayan cambiado los acontecimientos, y vuelve a hacer los resúmenes.

La ventana no bloquea la historia, consulta [Trabajar junto a la ventana](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Trabajar junto a las ventanas de reescritura y de anotación

En un ordenador, las ventanas **Redraft** y **Annotate with AI** se colocan a la derecha de la historia y la dejan utilizable: puedes leer,
desplazarte y editar la historia mientras el modelo escribe. Arrastra una ventana por su título para moverla, o por su borde para cambiar su tamaño. La flecha
(⌄) del título pliega la ventana en el [panel de las ejecuciones](#the-panel-of-the-runs), en la parte inferior izquierda de la página: el modelo
sigue trabajando, **Open** (o un clic en la entrada) recupera la ventana y **Stop** detiene el modelo (cuando ha terminado, **Close** cierra
la ventana). En un teléfono las ventanas siguen cubriendo la historia, pero se pliegan del mismo modo.

![La ventana de reescritura junto a la historia mientras el modelo escribe, y la ejecución en el panel de abajo a la izquierda](../../images/redraft-beside-story.png)

**Close y Stop son dos cosas distintas.** El **Stop** propio de la ventana detiene el modelo y la ventana se queda con lo que haya llegado. **Close**
mientras el modelo trabaja no lo detiene: la ventana se pliega en el panel y el modelo sigue en su cola; su respuesta estará en la
ventana cuando la vuelvas a abrir. Cierra una ventana cuyo modelo haya terminado, o usa **Close** en el panel, y desaparece; cerrar el libro o la pestaña del navegador
detiene también una ventana plegada. Lo mismo vale
para las demás ventanas que esperan a un modelo: un **resumen** (y *Create summaries*, *Rewrite all summaries*), el
[Reviewer](../extensions/reviewer.md), la descripción del libro, los generadores de lore y de esquemas, los generadores de imágenes y de manga, y
el redactor de personas de Beta Readers. Las ventanas *Studio* y *Convert* del audiolibro tampoco bloquean la página; cerrarlas nunca
ha detenido la conversión.

Mientras hay una ventana abierta (o plegada) sobre una parte, la parte muestra junto a su menú lo que está haciendo (*Redrafting · The book*), y
**Regenerate**, **Swipe**, **Redraft**, **Annotate with AI**, **Merge into previous** y **Delete** están desactivados para esa parte, de modo que la
ventana no pierda su parte. Editar la parte sigue siendo posible. Cerrar el libro cierra sus ventanas y detiene sus modelos. Una parte en la que esté trabajando un
[traductor](../extensions/real-language-translator.md) muestra *Translating the speech of the part...* del mismo modo, y
dos traductores nunca trabajan a la vez en una misma parte: el segundo dice que la parte está en uso.

- Cuando haces **Apply** de una reescritura de la parte entera y la parte ha cambiado después de abrirse la ventana (la editaste mientras tanto),
  Marginalia pregunta primero: entonces **Differences** compara la parte tal como está ahora con la reescritura, para que veas qué se sustituiría
  al aplicarla; elige **Apply anyway** o **Cancel**. Una reescritura que [se aplica sola](annotations.md#annotating-every-new-part-automatically) no
  lo hace cuando la parte ha cambiado: en su lugar, la ventana te espera.
- Cuando la parte se ha eliminado antes de que hagas **Apply** de la reescritura o añadas las anotaciones, la ventana lo dice, no escribe nada y
  se cierra.
<a id="the-panel-of-the-runs"></a>

### El panel de ejecuciones

Todo lo que está trabajando ahora mismo en tus libros con un modelo aparece en la parte inferior izquierda de cada página: una generación, un redraft o una anotación, una traducción del traductor [Real Language](../extensions/real-language-translator.md) o [Conlang](../extensions/conlang-translator.md), una reescritura de los resúmenes, el Knowledge Tracker leyendo la historia, una conversión de [Audiobook](../extensions/audiobook.md), un comando de la barra de comandos que tarda un rato (*Draft instructions*, un resumen...: su ventana se sitúa a un lado y se pliega como las demás), un [agente](../agents.md) trabajando. También aparecen, mientras el modelo responde, las ventanas en las que esperas una respuesta: **Impersonate**, el asistente de ayuda, una traducción rápida, el diseñador de Conlang, un chat de Side Query (y la asignación de nombre a su pestaña), Beta Readers o el asistente de trama. El panel muestra tus ejecuciones de **todas tus páginas abiertas** (otra pestaña, el teléfono), no solo las que se iniciaron en esta página. Si no hay nada en marcha, no se muestra nada.
La ventana de los Knowledge y State Trackers también es una entrada del panel: si la cierras mientras el modelo trabaja, se pliega en él.

![El panel de ejecuciones abierto: el redraft plegado en él, con el final del texto del modelo, Open y Stop](../../images/runs-panel.png)

- **Cerrado** es una pequeña barra: la primera ejecución, cuántas más hay (*Translating the speech of the part... · 2 more*) y una barra en movimiento mientras un modelo trabaja. Haz clic en ella para abrir la lista; se abre sola cuando pliegas una ventana en ella.
- **Abierto**, cada ejecución muestra lo que hace, el libro, cuánto tiempo lleva, qué está esperando y el final de lo que escribe el modelo:
  - *Waiting for the model: 2 requests before this one* cuando el modelo está ocupado con otras solicitudes (consulta *Connections* en [Proveedores de inferencia](../inference-providers.md));
  - *The model is thinking...* o *The model is writing...*, con el final de su razonamiento o de su respuesta debajo;
  - *Waits for you* cuando la ejecución espera una decisión tuya (un redraft por aplicar, una propuesta del Knowledge Tracker por revisar, la pregunta del Prompt Inspector antes de una generación, un comando del asistente de trama por autorizar).
- **Pause** (en [lo que sigue a una parte generada](#what-follows-a-generated-part) y en **Write automatically** del planificador) deja que termine el paso en curso y luego retiene la ejecución antes del paso siguiente: *Pauses after this step* mientras el paso trabaja, y después *Paused, goes on at ...* (o *Paused until you resume it*). **Resume** deja que continúe.

  ![Una ejecución de Write automatically en pausa en el panel de ejecuciones, con Resume y Stop](../../images/runs-panel-paused.png)
- **Stop** detiene la ejecución, dondequiera que se haya iniciado. **Open**, o un clic en la entrada, vuelve a mostrar una ventana plegada (solo en la página en la que se abrió) o la propia ejecución; se llama **Review** cuando la ejecución te está esperando. Una ejecución del Knowledge Tracker abre su libro en esta página (cuando no hay otro libro abierto aquí; si lo hay, se te pide que lo cierres primero), cambia a la pestaña Knowledge y muestra la revisión. El **Stop** de un agente lo pone en pausa. **Close** cierra una ventana definitivamente (y detiene su modelo).
- **Lo que ya terminó** permanece en la lista durante dos horas, debajo de lo que está en marcha, con el resultado (*Completed*, *Failed*) y cuánto tardó: una traducción, resúmenes, lo que siguió a una parte, la sesión de un agente, una importación, un trabajo que continuó después de que salieras de su página. **Close** lo quita de la lista. No se conservan las generaciones de la historia ni las ejecuciones que detuviste.
- En un ordenador puedes mover el panel arrastrándolo por su asa (⋮ a su izquierda); se queda donde lo dejes en este navegador. En la mitad inferior de la página crece hacia arriba cuando lo abres, igual que en su esquina, y siempre se mantiene dentro de la página. Cuando se coloca donde está el botón redondo del [asistente de ayuda](../administration/help-assistant.md) (sobre un libro, ambos están en la esquina inferior izquierda), el botón se aparta y vuelve cuando el sitio queda libre.

Cuando una ejecución que iniciaste termina después de que se haya cerrado su página, otra de tus páginas abiertas envía su [notificación](../account.md#notifications) (en el caso de las ejecuciones que la tienen, como la reescritura de los resúmenes).

**Lo que se rechaza mientras hay algo en marcha.** La parte siguiente no se genera mientras haya abierta una ventana de [redraft](#redrafting-a-part) del libro (ciérrala, o aplícala, antes) o mientras un comando de la barra de comandos esté a punto de generar. Una parte no se fusiona con la anterior mientras una ventana o una traducción trabaje en esta última, y buscar y reemplazar deja fuera la parte que una generación está escribiendo (se cuenta como omitida). Un [agente](../agents.md) no se pone en marcha en un libro que esté abierto en una ventana o en el que esté trabajando cualquier otra cosa. Cuando varias ejecuciones esperan a un mismo modelo, tu siguiente generación pasa por delante de la anotación, la traducción o el audio de la parte anterior.

<a id="redrafting-only-a-passage"></a>

### Redraft de un solo pasaje

Para reescribir unas pocas frases y dejar intacto el resto de la parte, selecciónalas en el texto de la parte y haz **clic derecho** (una pulsación larga en el teléfono): el menú tiene **Redraft selection**. (El menú ☰ de la parte no ofrece esta opción, porque al abrirlo se puede perder la selección en algunos navegadores.) La ventana funciona como se ha descrito arriba, con dos diferencias: muestra el **Selected text**, y el redraft es solo el texto que lo sustituye. El modelo recibe la parte entera con la selección marcada, además de la historia y el lore que la rodean, de modo que el nuevo pasaje enlaza con las frases anteriores y posteriores. **Differences** compara la selección con el texto reescrito; **Apply** pone el texto reescrito en el lugar de la selección y conserva el resto de la parte, incluidos el espacio o el salto de línea en los bordes de la selección. Si hay [anotaciones](annotations.md) abiertas, la casilla ofrece solo aquellas cuyo pasaje se solapa con la selección. Si la parte se modificó después de que seleccionaras el texto (en otra ventana), **Apply** lo rechaza y tienes que volver a seleccionarlo. Mientras se está editando la parte, se usa la selección del editor, y la edición se guarda primero.


<a id="what-follows-a-generated-part"></a>

### Lo que sigue a una parte generada

Cuando una parte que has generado (desde la página o desde la barra de comandos) está completa, el libro puede hacer más cosas con ella por sí solo, en este orden:

1. **Annotate**: la [anotación automática](annotations.md#annotating-every-new-part-automatically) revisa la parte.
2. **Mark phrases**: la [lista de frases vigiladas](annotations.md#watching-for-phrases) anota las frases que encuentra (sin modelo).
3. **Redraft**: la parte se vuelve a escribir para atender las notas.
4. **Translate**: los traductores [Real language](../extensions/real-language-translator.md) y [Conlang](../extensions/conlang-translator.md) traducen sus diálogos.
5. **Knowledge** y **State**: el [Knowledge Tracker](../extensions/knowledge-tracker.md) y el [State Tracker](../extensions/state-tracker.md) la leen, los dos al mismo tiempo.
6. **Audio**: [Audiobook](../extensions/audiobook.md) la convierte en audio.

Solo se ejecutan los pasos que el libro tiene activados. Se ejecutan en el servidor, así que puedes cerrar la página, y forman una sola entrada en el [panel de ejecuciones](#the-panel-of-the-runs): *After part 14: Annotate ✓ · Redraft … · Translate*, con el texto del modelo y un único **Stop**. Lo que cambia el texto va primero, para que el tracker y el audio reciban el texto definitivo. Un paso que te espera (notas o un redraft que elegir) abre su ventana, y la entrada tiene **Review** para abrirla en otra página.

- **Pause** en la entrada deja que termine el paso en curso y retiene el siguiente, por ejemplo para corregir o añadir notas después de la anotación y antes de que se ejecute el redraft. La entrada dice *Paused, goes on at ...*; **Resume** deja que continúe de inmediato. Pasados los minutos de **Minutes a paused run waits** de [tus ajustes](../account.md#general-settings) (15, a menos que lo cambies), continúa por sí sola; con 0 espera hasta que pulses **Resume**. **Stop** funciona mientras está en pausa, y la pausa se mantiene en el servidor como todo lo demás: cerrar la página no cambia nada.
- **Stop**, cerrar una ventana que te espera o un paso que falla ponen fin al proceso en ese punto: lo que ya se ha hecho se conserva, el resto no se ejecuta, y un mensaje indica lo que queda pendiente para hacerlo a mano (cada paso tiene su propia acción en la parte).
- Mientras se ejecuta el **redraft**, no se puede generar la parte siguiente (se te indicaría qué ejecución lo impide); mientras se ejecutan los demás pasos, sí se puede.
- La parte no se puede eliminar hasta que su texto sea definitivo; volver a generarla pone fin a lo que seguía a su versión anterior.
- Un [agente](../agents.md) realiza estos pasos con sus propios comandos: nada sigue a una parte generada por un agente.
<a id="merging-a-part-into-the-previous-one"></a>

## Fusionar una parte con la anterior

A un modelo que se detuvo a mitad de una frase (por el límite de respuesta o una conexión cortada) no se le puede pedir de forma fiable que «continúe» el mismo texto. En su lugar, escribe la siguiente parte (*continúa desde donde se detuvo la última parte*) y une las dos con **Merge into previous part** en el menú de la segunda. Se abre una revisión:

- **Join the texts with**: una línea en blanco, un salto de línea, un espacio o nada. La opción viene preseleccionada según el final del texto anterior: un párrafo nuevo después de un texto que terminaba una frase, un espacio después de uno que quedó cortado.
- La **ambientación de la escena**, el **personaje del punto de vista**, los **personajes presentes** y las **instrucciones** de ambos turnos, combinados en campos que puedes editar. Lo que los dos turnos tienen en común al principio se conserva una sola vez («Escribe el duelo. Que sea breve» y «Escribe el duelo. Añade lluvia» dan el primero, y «Añade lluvia» en la línea siguiente).
- **Data**: lo que guardan las dos partes, valor por valor (por ejemplo, las [variables](../templates/macros.md) de la historia y los datos de las extensiones), indicando si el valor es igual, distinto o si solo está en una de las partes. La parte fusionada conserva el valor de la **parte posterior** (es donde se encuentra ahora la historia), a menos que elijas para él el valor de la parte anterior o lo dejes fuera. Los valores iguales se ocultan salvo que pidas verlos.

![La revisión antes de fusionar una parte con la anterior](../../images/part-merge-dialog.png)

La parte anterior conserva su lugar, su resumen y la forma en que se generó (prompt, modelo, tiempos); recibe el texto unido, el razonamiento y las imágenes unidos, y sus palabras y tokens se vuelven a contar. La parte que fusionaste se elimina (queda en la [Papelera](../trash.md)) y lo que venía después continúa desde la parte anterior. Los resúmenes que abarcan las dos partes quedan desactualizados, como después de una edición. El [historial](version-history.md#backups-copies-and-the-trash) de la parte fusionada se elimina, y la parte que permanece tiene el texto unido como una versión **Merged**. La parte no se puede fusionar si es la primera parte del libro, o si la parte que la precede tiene otras continuaciones (swipes de la parte): elimínalas o conviértelas primero en una rama.

<a id="images"></a>

## Imágenes

Una parte puede tener imágenes: un mapa, el retrato de un personaje, una ilustración. Elige **Images** en el menú de la parte para abrir la lista de imágenes de esa parte.

![El diálogo Images de una parte](../../images/images-dialog.png)

- **Add image** (o soltar un archivo sobre él) sube una imagen PNG, JPEG, GIF o WebP de hasta 10 MB. Las imágenes WebP se convierten a PNG al subirlas, porque los archivos de Word y PDF no pueden contener WebP.
- **Caption** se muestra debajo de la imagen. Puede estar vacío.
- **Position in the part** es una cuadrícula de 3x3. La columna es el lado del texto (izquierda, centro, derecha) y la fila es el lugar dentro de él: arriba es antes del texto, en medio es en la mitad del texto y abajo es después de él. Haz clic en un cuadro para elegir.
- **Text flows around the image** permite que el texto rodee la imagen en lugar de quedar encima y debajo de ella. A la izquierda o a la derecha, el texto corre al lado de la imagen. En la columna central, el texto queda a ambos lados: unos cuantos bloques del texto (unos 400 caracteres, dos bloques como mínimo) en esa fila se convierten en dos columnas, la primera parte a la izquierda de la imagen y el resto a la derecha, de modo que el texto se lee bajando por la columna izquierda y continúa en la derecha. Dos imágenes en el mismo lugar quedan una encima de la otra entre las columnas. Cuando el texto no tiene espacio para dos columnas (hay un solo párrafo, o la franja de arriba ya ha ocupado los bloques), la imagen forma un bloque propio, centrado.
- **Width** es el ancho de la imagen como porcentaje del ancho del texto. **Automatic** mantiene el tamaño de la imagen (nunca más ancha que el texto; una imagen con texto a ambos lados ocupa el 30 %). Una imagen junto a la que fluye el texto ocupa como máximo el 60 %, y una con texto a ambos lados como máximo el 40 %, para que al texto le quede algo de espacio. La altura sigue las proporciones de la imagen.
- El botón de la papelera quita la imagen de la parte.

![La posición de una imagen: en el medio, con el texto fluyendo a su alrededor](../../images/images-position.png)

**Preview as in the viewer** (un botón del diálogo, y la misma entrada en el menú de la parte cuando la parte tiene imágenes) muestra la parte tal como la muestra el [visor](publishing.md), con el estilo de texto del libro: las imágenes donde las pusiste, y un interruptor para una pantalla ancha o estrecha (de teléfono). Usa el texto del editor tal como está en ese momento, guardado o no.

![La vista previa: el texto en dos columnas con la imagen entre ellas](../../images/images-preview.png)

El editor de historias no utiliza la posición: muestra las imágenes debajo del texto de la parte, como una lista. La posición la usan el visor y las [exportaciones](export.md#images).

El lugar del texto donde va una imagen no depende de números guardados con ella: el texto se corta entre sus bloques (los párrafos, las listas, las citas y los bloques de código nunca se cortan), así que las imágenes permanecen donde deben cuando editas el texto. El medio es el punto entre bloques más cercano a la mitad del texto; una imagen situada abajo y rodeada por el texto se coloca antes del último bloque, para que al menos ese bloque corra a su lado. Las imágenes en el mismo lugar mantienen el orden de la lista; las que están una junto a otra en el mismo lugar (y no dejan que el texto fluya a su alrededor) se disponen en fila cuando caben. PDF y Word hacen lo mismo con las imágenes que tienen un ancho definido.

Las imágenes **no forman parte del texto**. El modelo nunca las ve, no están en el prompt, no cuentan como tokens y no cambian los [resúmenes](summaries.md). Tampoco son Markdown: un enlace `![](...)` escrito en el texto no es una imagen de la parte; usa **Images** en su lugar.

Conviene saber:

- **Regenerate** conserva las imágenes de la parte, incluso cuando la generación falla. **Swipe** escribe una parte nueva (una nueva versión junto a la anterior), que empieza sin imágenes. **Branch Story** copia las imágenes a la parte nueva.
- Las imágenes pertenecen a tu cuenta. En el [visor](publishing.md), los lectores de un libro publicado también las ven, a menos que desmarques **Show the images to readers** en la pestaña *About* del libro.
- Una [copia de seguridad](backups.md) recuerda qué imágenes tiene una parte, pero no incluye los archivos de imagen. Al restaurar una copia de seguridad en otra cuenta o en otra instalación, las partes quedan sin sus imágenes.
- Quitar una imagen de una parte solo la retira de esa parte. El archivo se conserva y sigue apareciendo en [Recursos](../resources.md), donde puedes descargarlo, reemplazarlo o eliminarlo. Si lo eliminas allí, se quita de todas las partes que lo usan. El archivo en sí permanece en la carpeta de datos.

<a id="summaries"></a>

## Resúmenes

El botón **Summaries** de la barra inferior (a la izquierda del menú de ajustes ⚙) abre la vista general de los resúmenes de la rama, donde se pueden editar, eliminar y fusionar en metarresúmenes. La información emergente del botón muestra cuántos tokens ocupan en el prompt los resúmenes en uso. Consulta [Resúmenes](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Cuánto contexto ocupa la historia

El menú de ajustes (⚙) tiene **Branch Tokens**. Muestra, antes de que generes nada, cuánto ocupa en el prompt la historia de la rama activa: una barra para la historia **sin resúmenes** (todas las partes) y **con resúmenes** (los resúmenes y las partes posteriores al más reciente), y una tabla con las partes, los tokens y la proporción del **presupuesto del prompt** (el contexto del modelo del libro menos el espacio para la respuesta). Solo cuentan los resúmenes que todavía describen la historia; los que ya no coinciden se mencionan por su nombre y se descartan cuando se genera una parte. El lore, la plantilla de sistema y las instrucciones del turno ocupan espacio del mismo presupuesto. Sin un modelo con un tamaño de contexto, la tabla no muestra proporciones.

![Branch Tokens](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Qué entradas de lore se usaron

**Lore Usage**, en el menú de ajustes (⚙, **Analysis**), indica qué entradas del lorebook del libro usaron las generaciones y cuáles no se usaron nunca,
para que puedas depurar un lorebook según lo que realmente hace y no a base de suposiciones. Cada generación registra qué entradas entraron en su prompt
(y los tokens de cada una); la ventana suma esos datos de todas las partes:

- **Parts** elige qué se cuenta: la **Active branch**, o **All branches**, es decir, todas las ramas y todos los swipes del libro.
- **From part** y **To part** limitan el intervalo, con la misma numeración que el esquema (la primera parte de una rama es la 1; en todas las ramas, el número indica
  la profundidad de la parte en el árbol); déjalos vacíos para ir desde el principio hasta el final.
- **Show** conserva las entradas que fueron **Never used**, **Sometimes used** o **Always used** en las partes contadas.

![La ventana Lore Usage](../../images/lore-usage.png)

La tabla tiene una línea por cada entrada de los lorebooks del libro, con las más usadas primero: su lorebook, si no se usó nunca, se usó a veces o se usó
siempre, en cuántas partes (de las que tienen registro, con el porcentaje), los tokens que costó en total y por uso, y la primera y la
última parte que la usaron. Haz clic en un encabezado para ordenar. Una entrada que se usó antes pero que ahora no está en los lorebooks del libro (porque se borró o se movió, o porque
su lorebook está desactivado o ya no pertenece al libro) permanece en la lista con la marca *not in the lorebook now*; una borrada no tiene nombre.

Solo se cuentan las partes que tienen registro: una parte escrita a mano, escrita antes de que Marginalia guardara este registro o escrita cuando el libro no tenía
lorebook no lo tiene, y la ventana indica cuántas hay. Las entradas *Always used* podrían ser entradas constantes, y las *never used* son candidatas a eliminarse o a
tener un filtro mejor; [**Preview activation**](../lorebooks/entries.md#preview-activation), en el editor de lorebooks, muestra por qué una entrada no se activa ahora.

<a id="text-styles"></a>

## Estilos de texto

El menú de ajustes (⚙) de la barra inferior tiene **Appearance → Change Styles For Text**, un menú con una entrada por estilo, ordenadas por nombre.
Para saber cómo crear un estilo, consulta la [guía de estilos](styling-guide.md).
Un estilo decide el aspecto del texto de las partes: tipo de letra, tamaño, colores, alineación, encabezados... La aplicación incluye dos
estilos que no se pueden modificar: **Normal** (el aspecto de la aplicación) y **Book** (un estilo de lectura similar al de un libro, el que usa el
[visor](publishing.md)), y puedes crear los tuyos en [Settings → Styles](../account.md#styles).

- La primera entrada, **Default (...)**, sigue tu *estilo predeterminado* (el que está marcado en *Settings → Styles*, o Normal si no
  has elegido ninguno). Un libro nuevo no tiene estilo propio y muestra ese.
- Al elegir otra entrada, el estilo se guarda **en el libro**, por lo que sustituye al predeterminado solo en ese libro; la entrada marcada es
  la que el libro tiene ahora. **Default** deshace la elección.
- Si borras un estilo, los libros que lo usaban vuelven a tu estilo predeterminado.

![Appearance, Change Styles For Text: los estilos entre los que elegir](../../images/story-style-menu.png)

En el estilo **Book**, los párrafos se justifican y las palabras largas se dividen con guiones automáticamente, usando el diccionario del
**Language** del libro (se define en la [pestaña About](managing-books.md#the-about-tab)). De la división de palabras se encarga el navegador;
para unos pocos idiomas poco comunes no dispone de diccionario y el texto simplemente no se divide.

Los libros que tenían activado el antiguo interruptor *Change Styles For Text* siguen mostrando el estilo Book hasta que elijas otra entrada.

<a id="highlighting-generated-text"></a>

## Resaltar el texto generado

El menú de ajustes (⚙) tiene además la opción marcable **Highlight Generated Text**. Mientras está activada, las palabras que escribió un modelo se
resaltan en todas las partes, de modo que destaca lo que tú añadiste o reescribiste. Marginalia sigue el texto a través de las
[versiones de la parte](version-history.md): cada versión se superpone a la anterior, y las palabras que tienen en común conservan
a su autor, así que una frase que hayas escrito dentro de un texto generado sigue siendo tuya por muchas veces que el modelo reescriba el resto. Una parte
que nunca has editado se resalta entera; una parte que escribiste tú no tiene nada resaltado. Lo que escribió un agente cuenta como escrito por el
modelo. El interruptor no se guarda: vuelve a estar desactivado cuando se abre de nuevo la página.

Una parte con el [historial desactivado](version-history.md) no tiene versiones que seguir: se compara con el texto que el modelo generó
al principio. El resaltado también funciona en el [teléfono](../phone.md).

El mismo recuento proporciona la proporción: la pestaña **Info** del libro tiene **Authorship of the branch** con un botón **Calculate**, que indica
qué porcentaje de las palabras de la rama activa escribiste tú y qué porcentaje generó un modelo, y
[la exportación](export.md) puede terminar el archivo con una declaración al respecto.

![Texto generado resaltado y el menú de ajustes](../../images/highlight-generated.png)

<a id="commands"></a>

## Comandos

Junto al menú que hay debajo de la historia hay una **línea de comandos**: escribe `/` para ver los comandos, elige uno y pulsa **Enter**
(o el botón de reproducción) para ejecutarlo. Lo que devuelve un comando se muestra en una pequeña ventana encima de la línea. Consulta
[Comandos](../commands/index.md) para saber cómo escribir los argumentos, qué muestra la ayuda y cómo detener un comando que tarda
un rato. Por ahora, la línea de comandos solo está en la pestaña de la historia del diseño de escritorio.
<a id="search-and-replace"></a>

## Buscar y reemplazar

El menú de ajustes (⚙) también tiene **Clear history of the book** y **Empty trash of the history**, consulta [Historial de versiones](version-history.md#deleting-versions).

El menú de ajustes (⚙) también tiene **Search and replace**, que cambia de una sola vez una palabra, un nombre o una frase en toda
la historia. La ventana tiene un campo **Search for** y un campo **Replace with**, además de estas opciones:

![El menú de ajustes con Search and replace](../../images/story-settings-menu.png)

![La ventana Search and replace con una búsqueda escrita](../../images/search-replace-dialog.png)

| Opción | Por defecto | Significado |
|---|---|---|
| **Search by regex** | desactivada | El texto de búsqueda es una [expresión regular](../regular-expressions.md) y el reemplazo puede usar sus grupos (`$1`). Si no, el texto se busca tal como lo escribes. |
| **Case sensitive** | activada | Un texto solo se encuentra con las mayúsculas y minúsculas con que lo escribiste (*John* no encuentra *john*). Desactivada: no se distingue entre mayúsculas y minúsculas. Queda bloqueada mientras **Search by regex** está activada. |
| **Search in summaries** | activada | También se busca y se cambia en los [resúmenes](summaries.md). |
| **Search in all branches** | desactivada | Se busca en todas las [ramas](branches-and-story-tree.md); si no, solo en la activa. |
| **Revalidate all summaries** | activada | Después del reemplazo, todos los [resúmenes](summaries.md) del libro vuelven a ser válidos, consulta más abajo. |

Con una expresión regular, las mayúsculas y minúsculas siempre se toman tal como las escribes; empiézala con `(?i)` para ignorarlas. Pulsa **Search**
(el botón a la derecha de los campos; en el teléfono, debajo de ellos). La barra de progreso muestra cuánto se ha avanzado y **Stop**,
a su lado, interrumpe la búsqueda. Una búsqueda no cambia nada.

La tabla enumera cada parte de la historia y cada resumen que tiene alguna coincidencia, con su tipo y su id. Abre una fila para ver
las coincidencias que contiene: el texto que rodea la coincidencia tal como está y tal como quedará después del reemplazo. Una coincidencia
o un reemplazo demasiado largos para mostrarse aparecen como *[searched text]* o *[replace text]*.

![Las coincidencias de una búsqueda, con la primera parte abierta](../../images/search-replace-found.png)

Pulsar **Enter** en el campo **Search for** o **Replace with** hace lo mismo que **Search**.

Cuando termina la búsqueda, los campos y las opciones se bloquean y se activa el botón **Replace**. **Search again** olvida
lo que se encontró y desbloquea la ventana, para que puedas cambiar la búsqueda. **Replace** cambia la historia: la ventana queda
completamente congelada (ni siquiera **Stop** funciona) hasta que termina, y después vuelve a estar vacía. Las partes reemplazadas se marcan
como editadas, como si las hubieras editado tú.

Un reemplazo en el texto que describe un [resumen](summaries.md#when-summaries-become-outdated) dejaría ese resumen desactualizado.
Con **Revalidate all summaries** activada, Marginalia vuelve a calcular el valor de comprobación de todos los resúmenes del libro (también los de
todas las ramas, los que el reemplazo no tocó y los que ya estaban desactualizados), de modo que después todos son
válidos. Eso también convierte en válido un resumen desactualizado sin que nadie revise su texto, así que úsala cuando sepas que los
resúmenes siguen diciendo lo correcto.

Con la opción desactivada, solo se ponen al día los resúmenes que abarca la búsqueda. Los que no abarca (resúmenes de
ramas en las que no se busca, que comparten sus partes anteriores con la rama activa; o todos ellos cuando no se busca en los
resúmenes) quedan desactualizados. Si hay resúmenes así, Marginalia te dice cuántos son y te pregunta si quieres continuar. Un
resumen que ya estaba desactualizado sigue estándolo.

![La advertencia sobre los resúmenes que quedarían desactualizados](../../images/search-replace-warning.png)

En la [disposición para teléfono](../phone.md), la misma ventana tiene los campos y los botones uno debajo de otro, y la tabla tiene una sola
columna que muestra el tipo y el id y, debajo, la coincidencia y el reemplazo.

La [vista general de resúmenes](summaries.md#search-and-replace-in-the-summaries) tiene la misma ventana, solo para los resúmenes.

La misma búsqueda con reemplazo se puede ejecutar desde la [línea de comandos](../commands/index.md#commands-that-come-with-marginalia)
con `/search-replace-parts`; pregunta antes de reemplazar.

<a id="importing-into-the-book"></a>

## Importar en el libro

El menú de ajustes (⚙) tiene **Import** (bajo **Import & export**). Es la ventana de la pestaña Books que crea un libro nuevo a partir
de un archivo (consulta [Gestionar libros](managing-books.md#creating-a-book)), pero para el libro en el que estás: en este caso las partes se **añaden a la
historia**. La opción **Source** puede ser el archivo zip de archivos `.md`, un documento (Word, LibreOffice, RTF, Markdown, texto
sin formato, EPUB), el zip de un almacén de Obsidian o el zip de un proyecto de Scrivener; cada una tiene el mismo texto y las mismas opciones que allí
(las palabras por parte y el nivel de encabezado de los capítulos), y una línea indica lo que creará la importación. No se ofrecen los chats de SillyTavern
ni de LM Studio: son un árbol de ramas, que no tiene cabida en medio de una historia.

**Put the parts** indica dónde van:

- **At the end of the story**: después de la última parte de la rama activa (la primera parte de un libro vacío).
- **Before a part** o **After a part**: elige la parte de la lista (los números son las posiciones en la rama activa, con el
  comienzo del texto). Las partes se colocan entre dos partes: todo lo que seguía a ese punto, con todas sus ramas, pasa a seguir a las
  partes nuevas, y ninguna parte se cambia ni se vuelve a crear. El final de la historia se queda donde estaba (la historia es esa cantidad de partes más larga).
  Los resúmenes que abarcan ese punto quedan desactualizados, porque describen la historia sin las partes nuevas: la
  ventana de [resúmenes](summaries.md) los muestra y los vuelve a crear.

![La ventana de importación de un libro](../images/book-import-into.png)

Las partes de un archivo comprimido son los archivos en el orden de sus nombres, comparando como números las cifras que contienen (`2.md`
antes que `10.md`), también dentro de las carpetas del archivo comprimido. Se omiten las carpetas, los archivos ocultos (`.name`), la carpeta `__MACOSX` y los archivos que no son
`.md`. Cada archivo es el texto de una parte tal cual; no se envía al modelo ni se modifica, y todas las partes cuentan
como escritas por ti.

La importación muestra una barra de progreso con el número de partes completadas. **Stop** la termina después de la parte que se está guardando: las partes
que ya se habían añadido permanecen en la historia (la importación no se deshace), y un mensaje indica cuántas se importaron.

<a id="after-an-import"></a>

### Después de una importación

Cuando las partes ya están en el libro, una ventana **Import finished** ofrece las dos cosas que hacen más fácil seguir escribiendo una historia larga (un libro que
se acaba de importar como nuevo se abre primero, y la ventana aparece delante de él). Ambas están también en el menú de ajustes (⚙, **Analysis**), así que
se pueden hacer más tarde o repetir:

- **Create summaries...** escribe los resúmenes de lo que se importó, consulta [Crear resúmenes](summaries.md#create-summaries). Hazlo primero: un agente
  bloquea el libro mientras trabaja.
- **Take lore notes with an agent...** inicia un [agente](../agents.md) que lee la historia y escribe los personajes, lugares, objetos y
  términos que encuentra como entradas del lorebook del libro, consulta [Notas de lore](../agents.md#lore-notes-of-an-imported-book).

**Not now** cierra la ventana y no hace ninguna de las dos cosas.

![La ventana después de una importación](../../images/import-finished.png)

La misma importación en un lorebook se describe en [Importar y exportar](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Exportar la historia

El menú de ajustes (⚙) también tiene **Export story**, que guarda la rama activa como archivo de texto, Markdown, HTML, Word, PDF o EPUB.
Consulta [Exportar un libro](export.md).

<a id="what-the-model-gets"></a>

## Qué recibe el modelo

Para cada parte nueva, Marginalia envía:

1. La **plantilla maestra** como mensaje de sistema: rol, entradas del [lorebook](../lorebooks/index.md), punto de vista,
   tiempo verbal, estilo y [resúmenes](summaries.md). El prompt de jailbreak del
   [proveedor de inferencia](../inference-providers.md#general-settings), si está activado, va primero.
2. Las partes anteriores de la rama activa como respuestas previas del propio modelo: tantas como quepan en el
   [límite de contexto](../protocols.md#limits), empezando por las más recientes. Las partes más antiguas que no caben se dejan fuera (a menos que un
   [resumen](summaries.md) las abarque).
3. El **prompt de usuario** con las instrucciones para la parte nueva.

*Show Prompt* en cualquier parte muestra exactamente lo que se envió. Consulta [Prompts del libro](prompts.md) para ver las plantillas.
