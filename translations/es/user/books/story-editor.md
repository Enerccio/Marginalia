---
label: Editor de la historia
order: 90
---

# Editor de la historia

La pestaña **Historia** de un libro es donde escribes. Muestra las partes de la [rama activa](branches-and-story-tree.md)
desde el principio hasta el final.

![El editor de la historia](../../images/hero-story-editor.png)

Esta página describe la disposición en el escritorio. En un teléfono la historia ocupa una sola columna, con el esquema en un panel lateral; consulta
[Usar Marginalia en un teléfono](../phone.md#the-story).

| Área | |
|---|---|
| **Esquema** (izquierda) | Una entrada por parte, `#1`, `#2`... con el ID de la parte en la base de datos. Haz clic en una entrada para desplazarte hasta la parte (cuando todavía no está cargada, primero se cargan las partes anteriores). El encabezado muestra cuántas partes tiene la rama. Una parte que tiene un [resumen](summaries.md) lleva un pequeño icono de documento tras su entrada. La extensión [Chapter Marker](../extensions/chapter-marker.md) muestra aquí los títulos de los capítulos. |
| **Lorebook** (izquierda, junto al Esquema) | Un vistazo al lore del libro, con un cuadro de búsqueda y una edición rápida del texto de una entrada; consulta [La pestaña Lorebook](#the-lorebook-tab). |
| **Anotaciones** (izquierda, junto al Esquema) | Las [notas](annotations.md) sobre pasajes de la historia, de todo el libro. |
| **Planificador** (izquierda, junto al Esquema) | Las escenas que planeas escribir, una lista que rellenas a mano; consulta [La pestaña del planificador](#the-planner-tab). |
| **Historia** (centro) | El texto de cada parte, con su menú (☰) y sus metadatos a la derecha, y debajo la barra inferior. |
| **Barra inferior** | El botón **Resúmenes** (icono de lista) y el menú de ajustes (⚙) a la izquierda, la línea de comandos y el botón **+** a la derecha. |

Así se ve un libro nuevo. Todos estos elementos son pestañas que puedes disponer como quieras, incluida la historia; consulta
[Organizar las pestañas](#arranging-the-tabs). El divisor entre la barra lateral y la historia se puede arrastrar, y Marginalia
recuerda dónde lo dejaste (se guarda con el libro) y vuelve a ese punto cuando abres el libro de nuevo.

La historia siempre se abre por abajo, en la parte más reciente. Un libro largo no se dibuja todo de una vez: solo se cargan
las últimas partes, y las anteriores se añaden por arriba a medida que te desplazas hacia arriba, sin mover la parte que estás leyendo. Las partes del
otro extremo se vuelven a descartar, de modo que no permanecen cargadas más de las que indica el ajuste **Partes cargadas a la vez en la historia** de tu
[cuenta](../account.md) (si se deja vacío, se cargan todas). Si te desplazas más rápido de lo que llegan las partes, una marca *Loading
earlier parts* (o *later parts*) en el borde indica que hay más. Al hacer clic en una parte del esquema, o al encontrar una
con la búsqueda, se cargan las partes que la rodean, y al empezar una parte nueva vuelves al final de la historia.

<a id="searching-the-story"></a>

### Buscar en la historia

Encima del esquema hay un campo de búsqueda para el texto de la **rama en la que estás** (la búsqueda del árbol de la historia
busca en todas las ramas). Como un libro largo no se carga todo de una vez, la búsqueda del navegador (Ctrl+F) no puede encontrar
texto en las partes que no están cargadas; esta sí.

- Escribe lo que buscas; la búsqueda empieza cuando dejas de escribir. Si son varias palabras, todas deben estar en la misma parte, una frase
  va entre comillas dobles (`"old key"`) y `*` representa cualquier carácter (`light*house`). No se distingue entre mayúsculas y minúsculas.
- Cada lugar donde aparece una palabra es una coincidencia, y se numeran a lo largo de toda la rama. Debajo del campo ves
  *Match 3 of 27, in part #5* y una barra que indica por dónde vas. La historia se desplaza hasta la coincidencia y carga las partes que la rodean
  cuando no están cargadas.
- Los botones **arriba** y **abajo** van a la coincidencia anterior y a la siguiente (después de la última se vuelve a la primera).
  **Enter** en el campo hace lo mismo que el botón de abajo, y **Shift+Enter** lo mismo que el de arriba.
- Todas las coincidencias de las partes cargadas se resaltan en el texto, y la coincidencia en la que estás, con un color más intenso. Vacía el
  campo para quitar el resaltado.

En el teléfono la búsqueda está en el panel lateral del esquema; el panel se cierra cuando muestra una coincidencia, vuelve a abrirlo para ir a la siguiente.

<a id="the-lorebook-tab"></a>

### La pestaña Lorebook

La pestaña **Lorebook** de la barra lateral muestra el lore del lorebook del libro sin salir de la historia, así que no tienes que
cambiar de pestaña para comprobar lo que dice una entrada, o para corregir en ella una palabra. Se vuelve a leer cada vez que regresas a la pestaña *Historia*, por lo que
los cambios que hayas hecho en la pestaña *Lorebook* del libro aparecen de inmediato.

- El **cuadro de búsqueda** de la parte superior muestra solo las entradas que contienen el texto en su nombre, contenido, nota o filtro (no se distingue entre mayúsculas y minúsculas).
- El **lápiz** de una entrada abre una pequeña ventana con su nombre, si se usa, el filtro y cómo se busca, su clasificación
  del contenido, el contenido (con sus [secciones](../lorebooks/entries.md#sections), de una en una) y la nota; **Guardar** los escribe (las etiquetas, el orden y los ajustes de activación se cambian en la pestaña *Lorebook* del libro). No
  se puede cambiar nada mientras un agente trabaja en el lorebook.
- El **botón de expandir** (⤢) abre el [editor de lorebooks a pantalla completa](../lorebooks/lorebooks.md#editing-in-full-screen) (solo en escritorio): el
  que está junto al cuadro de búsqueda, en el lorebook; el de una entrada, en esa entrada; el de un sublorebook (con *Incluir sublorebooks*), en
  ese lorebook. La pestaña se vuelve a cargar cuando cierras el editor.

- Cada entrada es una fila con su nombre y el lápiz; la flecha la abre para mostrar su **contenido** (representado como Markdown) y el **texto que la activa** (el
  *Texto o patrón de filtrado*, con una nota cuando es una expresión regular). Una entrada con
  [secciones](../lorebooks/entries.md#sections) muestra cada una bajo su nombre y su clasificación del contenido, y una entrada clasificada muestra su
  **Clasificación del contenido**.
- **Incluir sublorebooks** muestra el lorebook y cada uno de sus sublorebooks (y los de estos, a cualquier profundidad) como filas propias, con sus entradas
  debajo; haz clic en la flecha de un lorebook para ocultar sus entradas. Sin esta opción solo se listan las entradas del lorebook del libro.
- Las entradas y los lorebooks desactivados (no se usan para la historia) aparecen atenuados.
- Un libro sin lorebook muestra una nota en su lugar.

![La pestaña Lorebook con dos entradas abiertas](../../images/story-lorebook-tab.png)

![Una entrada con dos secciones en la pestaña Lorebook: Unnamed y Diary, clasificada como Mature](../../images/lorebook-tab-sections.png)

Como todas las pestañas del editor, se puede arrastrar fuera a un panel propio; consulta más abajo.
<a id="the-planner-tab"></a>

### La pestaña del planificador

La pestaña **Planificador** es una lista de las escenas por las que quieres que pase la historia, en el orden en que las quieres. Cada escena contiene los datos de un turno que
la escribe: un **título** para la lista, la **ambientación de la escena**, el **Personaje del punto de vista**, los **personajes presentes** y las **instrucciones**, los mismos cuatro
campos que el formulario de nuevo turno.

![La pestaña del planificador con cuatro escenas, la primera ya escrita](../../images/planner-tab.png)

- **Añadir escena** abre un formulario para una escena nueva, que va al final de la lista. El lápiz edita una escena, las flechas la mueven hacia arriba o hacia abajo y la papelera la elimina.
- El **+** de la fila de una escena **inserta una escena nueva** justo debajo, entre esa escena y la siguiente.
- El botón de combinar de una escena **la combina con la siguiente**: se abre un formulario con los datos de ambas ya unidos (los dos títulos, las ambientaciones
  y las instrucciones una debajo de otra, los personajes presentes de ambas y el Personaje del punto de vista de la primera; cuando la segunda escena tiene otro, el formulario
  indica cuál). Cambia lo que no encaje y pulsa **Merge** (o <kbd>Ctrl/Cmd+Enter</kbd>): las dos escenas se convierten en una, en el lugar de la primera. Solo queda
  marcada como hecha si ambas lo estaban.
- **Importar desde la rama** añade una escena por cada parte de la rama en la que está el libro (desde la primera parte hasta la más reciente) que tenga datos de turno: su
  ambientación de la escena, Personaje del punto de vista, personajes presentes e instrucciones, con la primera línea de las instrucciones como título. Las partes sin datos de turno
  se omiten, y las escenas van después de las que ya tienes, sin marcar como hechas. Úsalo para planificar la reescritura de una historia que ya has escrito: importa, combina los turnos
  que deban ir juntos, inserta lo que falte y después escribe las escenas en una rama nueva o en una copia del libro.
- La casilla delante de una escena indica que está **hecha** (escrita): el título aparece tachado y la escena, atenuada. Nada lo comprueba por ti: márcala
  cuando hayas escrito la escena. La línea de encima de la lista cuenta cuántas están hechas.
- **Haz clic en una escena** para pasar sus datos al **formulario de nuevo turno** (el formulario se abre con la ambientación de la escena, el punto de vista, los personajes presentes y las instrucciones de la
  escena; lo que hubiera en él se sustituye) y pulsa **Generar** cuando te convenza. En el teléfono, primero se cierra el panel lateral.
- **Escribir automáticamente** escribe las siguientes escenas que no estén hechas, una tras otra, en su orden, sin que tengas que
  hacer clic en nada. Elige cuántas (todas, por defecto). Cada escena pasa por el ciclo completo de una parte que generas: la parte se
  genera a partir de los datos de la escena, después se ejecuta [lo que sigue a una parte generada](#what-follows-a-generated-part) (la anotación
  y la reescritura automáticas, los traductores, los rastreadores, el audio, según los tenga el libro), la escena se marca como hecha y empieza
  la siguiente.
  - **Resumir mientras se escribe** (activado por defecto) evita que el prompt pierda las escenas más antiguas: después de una escena, cuando las partes
    sin [resumen](summaries.md) suman más que **Summarize when the text without a summary is over**, se
    resumen, pero al menos **Keep the newest text without a summary** se queda como está. Los resúmenes siempre terminan al final de una
    parte. Combinar resúmenes antiguos en [metarresúmenes](summaries.md#meta-summaries) sigue siendo cosa tuya.
  - **Pausar**, en su entrada del [panel de las ejecuciones](#the-panel-of-the-runs), deja que termine el trabajo en curso (la escena o el paso
    posterior a su parte) y se detiene antes del siguiente paso o escena; **Reanudar** continúa. También retiene lo que sigue a la parte de la escena: pausa
    mientras se escribe una escena para revisarla antes de su anotación, o durante la anotación para corregir las notas antes de la reescritura.
    Un **Reanudar** en cualquiera de las dos entradas deja que ambas continúen.
  - No arranca mientras haya un paso posterior a una parte que vaya a esperarte: la anotación automática que pregunta antes de añadir sus notas,
    o una reescritura que pregunta antes de aplicarse. Primero deja que el libro los acepte sin preguntar (o desactívalos); el mensaje nombra
    los pasos.
  - La ejecución es una entrada del [panel de las ejecuciones](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, y su botón **Detener** la para
    donde esté: las escenas escritas hasta entonces siguen marcadas y la escena en curso no se marca (su parte se queda en la historia). Cerrar la
    página también la detiene, igual que un paso que falle; un mensaje indica cuántas escenas se escribieron.

  ![Escribir automáticamente: cuántas escenas, y los resúmenes por el camino](../../images/planner-write-automatically.png)
- Las escenas se guardan con el libro, así que están en sus copias de seguridad y en sus copias. Un modelo también puede añadir escenas: el [asistente de trama](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  de la extensión Arc Outline y un [agente](../agents.md) pueden leer y modificar el planificador con [comandos](../commands/index.md#the-planner); la lista
  muestra al instante lo que han añadido.

![El formulario para una escena nueva](../../images/planner-scene-dialog.png)

![Un clic en una escena rellena el formulario de nuevo turno con sus datos](../../images/planner-new-turn.png)

Como todas las pestañas del editor, se puede arrastrar fuera a un panel propio; consulta más abajo.

<a id="arranging-the-tabs"></a>

### Organizar las pestañas

El editor es un conjunto de pestañas: la propia **Historia** (las partes y la barra inferior que hay debajo de ellas), el **Esquema**, el **Lorebook** y las
pestañas que añaden las [extensiones](../extensions/index.md) (Characters, Arcs, Side Query...). Arrastra una pestaña por su encabezado para
reorganizarlas (solo en el ordenador; el teléfono mantiene una sola columna con el esquema en un panel lateral). Un libro nuevo tiene el Esquema y el Lorebook en un panel
a la izquierda y la Historia en una columna propia a la derecha; puedes poner la historia donde quieras, por ejemplo en el centro, con el
esquema a un lado y el lore al otro, o encima del esquema:

- Suéltala sobre una de las franjas discontinuas que aparecen encima, entre y debajo de los paneles de una columna para **separarla** en un
  panel propio dentro de esa columna; los paneles de una columna se apilan unos debajo de otros.
- Suéltala sobre una de las franjas altas de la izquierda, de la derecha o de entre las columnas para **separarla hacia un lado**: tendrá una
  columna propia, junto a las demás. Ensancha el editor con los separadores para hacer sitio a más columnas.

Los paneles y las columnas están separados por divisores: arrástralos para dar a cada panel el espacio que necesites. Los tamaños se guardan
con la disposición.

![La barra lateral con Characters en una columna propia y Side Query debajo](../../images/story-editor-tabs.png)

- Suéltala sobre el encabezado de pestañas o sobre el cuerpo de otro panel para **unirla** a ese panel (al soltarla sobre una pestaña se coloca antes de esa
  pestaña; al soltarla sobre el cuerpo, se coloca al final). Un panel que pierde su última pestaña desaparece, y lo mismo ocurre con una columna sin paneles.

La disposición y los tamaños se guardan con el libro, de modo que se mantienen la próxima vez que lo abras y en cualquier navegador, igual que la pestaña que muestra
cada panel. Una pestaña de una extensión que no está cargada conserva su sitio para cuando
la extensión vuelva.

La historia siempre está en algún sitio: su pestaña no se puede cerrar, y una pestaña que comparte panel con otras queda oculta
mientras haya otra seleccionada. Todo lo que muestra una parte vuelve a traer la historia: al hacer clic en una entrada del esquema o en un resultado de la
búsqueda, al elegir una rama en el [árbol de la historia](branches-and-story-tree.md) y al iniciar una generación, primero se selecciona la pestaña
**Historia**. Mientras una generación prepara su prompt (normalmente unos segundos), las demás pestañas están desactivadas; una vez que el modelo empieza a escribir, vuelven a
poder usarse; consulta [más abajo](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Minimizar pestañas

Todas las pestañas menos la de la historia tienen un pequeño botón **⌄** (una flecha en forma de ángulo) junto al nombre. Sirve para **minimizar** la pestaña: la pestaña sale de su panel (un panel
cuyas pestañas están todas minimizadas desaparece mientras tanto) y en una barra situada en el
borde del editor aparece un icono redondo de ella, un círculo de color con un dibujo (una lista para
el esquema, un libro para el libro de lore, un bocadillo para las anotaciones, una lupa para Side Query, y así sucesivamente; la pestaña de una
extensión que no tiene dibujo recibe una o dos letras). Pasa el cursor sobre el icono para ver de qué pestaña se trata. No se cierra
nada, la pestaña conserva lo que estaba mostrando. Haz clic en el
icono y la pestaña vuelve al panel y al lugar que ocupaba entre las pestañas, y se muestra.

La barra está ahí mientras haya alguna pestaña minimizada. El botón de su parte superior (las flechas en círculo) envía la barra al siguiente lado del
editor, en el sentido de las agujas del reloj: izquierda, arriba, derecha, abajo. La historia no se puede minimizar, así que siempre hay algo en pantalla.

![Pestañas minimizadas en la barra del borde del editor](../../images/story-minimized-tabs.png)

Los iconos están en el orden alfabético de los nombres de las pestañas hasta que lo cambies: arrastra un icono sobre otro y ocupará
el lugar de este último. Las pestañas minimizadas, el lugar donde está la barra y el orden de los iconos se guardan con el libro, junto con la disposición y los tamaños.

<a id="maximizing-a-tab"></a>

### Maximizar una pestaña

Haz **doble clic** en el nombre de una pestaña y ocupará ella sola todo el editor: las demás pestañas, los demás paneles y la barra de pestañas
minimizadas quedan ocultos mientras tanto. Vuelve a hacer doble clic en él y todo regresa a como estaba, con los mismos paneles, tamaños y
pestañas visibles. Abrir otra pestaña (desde el menú o con un atajo de teclado) también hace que vuelva todo. La maximización no se guarda
con el libro: un libro que se abre de nuevo muestra todos sus paneles.

<a id="the-default-arrangement"></a>

### La disposición predeterminada

Un libro nuevo se abre con la disposición estándar (el esquema, el libro de lore y las anotaciones a la izquierda, la historia a la
derecha). Para que tu propia disposición sea la estándar, coloca las pestañas como te guste (paneles, tamaños, pestañas minimizadas, el lado de
la barra) y elige **Guardar la disposición como mi predeterminada** en el menú de ajustes (⚙) de la historia. A partir de entonces, todo libro que no tenga una disposición
propia (un libro que no hayas reorganizado) se abre con ella; un libro que hayas organizado conserva la suya. La predeterminada se
guarda en tus ajustes de usuario.

Para volver a la disposición predeterminada, elige **Restaurar la disposición predeterminada** en el menú de ajustes (⚙) de la historia y confirma. Es
la que guardaste, o la estándar si no guardaste ninguna. Solo devuelve las pestañas a su sitio (y olvida los tamaños y lo que está
minimizado): tus textos, la pestaña que muestra cada panel y las pestañas de las extensiones permanecen, estas últimas en el primer panel.

<a id="writing-the-next-part"></a>

## Escribir la siguiente parte

1. Haz clic en **+** en la esquina inferior derecha. Se abre el panel *Instrucciones del nuevo turno*.
2. Rellena los campos. Todos son opcionales, pero el modelo necesita al menos alguna indicación:

   | Campo | |
   |---|---|
   | **Ambientación de la escena** | Dónde y cuándo transcurre la parte, p. ej. *El faro, una noche de tormenta a finales de otoño*. |
   | **Personaje del punto de vista** | Desde el punto de vista de quién se escribe la parte. |
   | **Personajes presentes** | Quién está en la escena, y en qué estado. |
   | **Instrucciones** | Qué debe ocurrir en esta parte. |

   *Ambientación de la escena*, *Personaje del punto de vista* y *Personajes presentes* se rellenan a partir de la última parte, así que solo cambias
   lo que sea distinto. *Instrucciones* empieza vacío cada vez.
3. Haz clic en **Generar**.

![El panel Instrucciones del nuevo turno](../../images/new-turn-instructions.png)

La nueva parte aparece al final y se va rellenando a medida que el modelo la escribe. En los [modelos de razonamiento](../inference-providers.md#reasoning-models)
el razonamiento aparece primero bajo **Ver el razonamiento**.

Mientras se genera una parte, el botón **+** se convierte en un botón rojo **Detener**. Al detener, el texto escrito hasta
ese momento se conserva como la parte.

<a id="while-a-part-is-generated"></a>

### Mientras se genera una parte

Durante los primeros segundos, mientras el prompt se compone a partir del libro, toda la ventana del libro espera. En cuanto el modelo empieza
a escribir, solo quedan retenidas la parte nueva y las anteriores:

- **La parte nueva** no se puede tocar hasta que esté terminada: ni edición ni menú.
- **Las partes anteriores** se quedan donde están: puedes editarlas, anotarlas y volver a redactarlas, pero no eliminarlas, fusionarlas ni crear ramas en ellas, y la
  historia se mantiene en su rama (sin deslizar entre versiones ni cambiar de rama). Un cambio en una parte anterior, o en el lore, no llega a la
  parte que se está escribiendo: su prompt ya estaba compuesto. Cuenta para lo que venga después.
- **Todo lo demás está libre**: el lore, los ajustes y el prompt del libro, las pestañas de la barra izquierda (consulta paralela, esquema del arco, notas...),
  la barra de comandos. Una petición al modelo espera a que haya una conexión libre con el modelo si la generación ocupa la única.
- **Pendiente**: un segundo turno, buscar y reemplazar, una importación al libro y la eliminación masiva. Las pestañas del árbol y de las copias de seguridad también esperan.

Lo que la ventana muestra atenuado también se rechaza cuando lo pide un comando, un agente o una extensión: Marginalia indica qué lo impide
(*This is in use: …*).

**Salir del libro detiene la generación.** El botón de salida pregunta antes; *Sí* es lo mismo que **Detener**: se conserva lo que haya llegado. Cerrar
la pestaña del navegador hace lo mismo, y el navegador pregunta antes de que la pestaña se cierre o se recargue mientras se genera una parte. Una breve pérdida
de la red, o un portátil cerrado durante un minuto, no es salir: la página vuelve y muestra lo que haya llegado mientras tanto.

Cuando el modelo devuelve un error (servidor inaccesible, clave de API incorrecta, contexto demasiado largo...), se muestra el error.
Si todavía no había llegado ningún texto, la historia se queda como estaba: se elimina la parte o la versión nueva y una parte regenerada recupera su
texto anterior. El texto que ya había llegado antes del error se conserva, como con **Detener**. Soluciona el problema y
vuelve a generar.

La forma en que los campos entran en el prompt la determina el [prompt de usuario](prompts.md#user-prompt) del libro. Con el prompt de usuario
predeterminado, el modelo los recibe como *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* y *Plot Specifications for the Next Part*.

!!!
El texto se escribe en Markdown: `*italics*`, `**bold**`, `# Heading`, etc. se muestran con formato. Una parte con un
encabezado `#` es un capítulo para la extensión [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Redactar las instrucciones

¿No sabes qué debería pasar después? **Redactar instrucciones**, debajo del campo *Instrucciones* del panel, permite que el modelo escriba
las instrucciones en tu lugar, como lo harías tú. Se abre una ventana con:

| | |
|---|---|
| **Orientación** | De qué debe tratar la parte: una idea aproximada, una dirección («ella le pide explicaciones sobre la carta») o nada en absoluto, y el modelo continúa la historia hacia donde lleve. Empieza con lo que ya hayas escrito en *Instrucciones*. |
| **Plan de la historia** | Solo cuando algo proporciona uno. El [esquema del arco](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) lo hace, con los datos del capítulo actual. Es de solo lectura; el modelo lo sigue. |

**Redactar instrucciones** pone en marcha el modelo y va mostrando la respuesta a medida que llega en **Instrucciones redactadas**, que puedes cambiar o vaciar
antes de continuar; **Redactar de nuevo** lo intenta otra vez, **Detener** conserva lo que haya llegado. No se cambia nada hasta que haces clic en
**Usar como instrucciones**: entonces el texto sustituye las *Instrucciones* del panel (los demás campos no se tocan) y el panel se abre
de nuevo, listo para **Generar**.

El modelo recibe la historia hasta el momento (la historia más antigua en forma de [resúmenes](summaries.md), como en una generación), la ambientación de la escena, el punto de vista y
los personajes presentes que figuran en el panel, el lore de la última parte, tus instrucciones más recientes como ejemplos de cómo las escribes, tu
orientación y el plan. No ve las entradas de tu libro de lore que un nuevo turno activaría. La petición es el
[prompt de suplantación](prompts.md#impersonate-prompt). El modelo es el del libro; redactar cuesta tokens como cualquier petición.

![Redactar las instrucciones del siguiente turno](../../images/impersonate-dialog.png)

Lo mismo hace el comando [`/impersonate`](../commands/index.md), que devuelve el texto. Los [agentes](../agents.md) no lo reciben: escriben
la historia con sus propias instrucciones.
<a id="the-settings-menu"></a>

## El menú de ajustes

El menú de ajustes (⚙) de la barra inferior agrupa lo que actúa sobre toda la historia. **Buscar y reemplazar** está arriba; el resto está en submenús
(también en el teléfono, salvo los elementos que solo existen en el escritorio):

| Submenú | Elementos |
|---|---|
| **Apariencia** | **Cambiar los estilos del texto**, **Resaltar el texto generado** y **Anotaciones en el margen** (solo en escritorio, el último) |
| **Análisis** | **Anotar un intervalo de partes con IA**, **Crear resúmenes**, **Tomar notas de lore con un agente**, **Anotación automática**, **Lista de frases vigiladas**, **Tokens de la rama**, **Uso del lore**, **Estadísticas** |
| **Importar y exportar** | **Importar**, **Exportar la historia** (y los elementos de las extensiones que importan o exportan, como **Exportar instrucciones**) |
| **Limpieza** | **Borrar el historial del libro**, **Vaciar la papelera del historial**, **Eliminación masiva** |
| **Disposición** (solo en escritorio) | **Guardar la disposición como mi predeterminada**, **Restaurar la disposición predeterminada** |

Los elementos que aportan las [extensiones](../extensions/index.md) están en el submenú que les corresponde, o al final del menú. Las teclas de los elementos están en
*Settings → Keyboard shortcuts*, donde cada elemento aparece con su submenú (*Análisis › Estadísticas*). Las secciones siguientes indican dónde está cada elemento.

<a id="the-part-menu"></a>

## El menú de la parte

Cada parte tiene un menú (☰) en su esquina superior derecha. **Editar**, **Descartar los cambios**, **Regenerar**, **Variante**, **Reescribir**, **Historial** e **Imágenes** están en el
propio menú, **Eliminar** es su último elemento, y el resto está en cuatro submenús: **Anotaciones** (*Anotar la parte*, *Anotar con IA*), **Resumen**
(*Generar resumen* / *Ver resumen*, *Eliminar resumen*), **Inspeccionar** (*Mostrar el prompt*, *Comparar prompt*, *Uso de tokens*, *Uso del lore*) y **Ramas y fusión** (*Crear una rama*,
*Combinar con la parte anterior*). Un submenú que no tiene nada para la parte no se muestra. El Reviewer añade su submenú **Revisión** después de *Resumen*. Los elementos:

| Elemento | |
|---|---|
| **Editar** | Convierte el texto en un campo editable. **Guardar** (el mismo elemento del menú) lo guarda. Iniciar una generación o salir de la pestaña también guarda las ediciones abiertas. |
| **Descartar los cambios** | Solo mientras se edita el texto: cierra el campo sin guardar, y la parte conserva el texto con el que se guardó por última vez. Si has cambiado el texto, primero se te pregunta. |
| **Regenerar** | Escribe de nuevo la última parte y sustituye su texto. Solo en la última parte. |
| **Variante** | Escribe otra versión de la última parte y conserva la anterior como una rama aparte. Solo en la última parte. Consulta [Ramas y árbol de la historia](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Reescribir** | Permite que el modelo escriba de nuevo esta parte a partir de tus instrucciones, en cualquier parte, consulta [más abajo](#redrafting-a-part). No mientras se edita el texto. |
| **Historial (n)** | Las [versiones del texto](version-history.md) de la parte, con el número de versiones: compáralas, restaura una o ponle nombre. No mientras se edita el texto. |
| **Anotar la parte** | Crea una [nota](annotations.md#making-an-annotation) sobre toda la parte. Para anotar palabras, selecciónalas y haz clic derecho (**Anotar la selección**). |
| **Anotar con IA** | Permite que un modelo [revise la parte](annotations.md#letting-a-model-annotate) y proponga notas. No mientras se edita el texto. Para varias partes a la vez, usa **Anotar un intervalo de partes con IA** en el menú de ajustes (⚙), y para cada parte nueva, **Anotación automática** (consulta [Anotaciones](annotations.md#annotating-every-new-part-automatically)). |
| **Crear una rama** | Inicia una rama nueva desde esta parte, consulta [Ramas y árbol de la historia](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Combinar con la parte anterior** | Añade el texto de esta parte a la parte que la precede, consulta [más abajo](#merging-a-part-into-the-previous-one). No en la primera parte. |
| **Mostrar el prompt** | Muestra el prompt exacto que se envió al modelo para esta parte, en las pestañas *YAML*, *JSON* y *Sin procesar*. |
| **Uso de tokens** | Muestra cómo se usó el contexto del modelo para esta parte: un gráfico de las secciones del prompt (instrucciones del modelo, lore, las imágenes del lore, resúmenes, la historia hasta el momento, tus instrucciones, el espacio reservado para la respuesta) y el tamaño de cada mensaje enviado al modelo. Si una parte de la historia no cabía, indica cuántas partes se dejaron fuera. Las partes escritas antes de que se registrara esto no tienen gráfico. |
| **Uso del lore** | Enumera las entradas del [lorebook](../lorebooks/index.md) que entraron en el prompt de esta parte, con los tokens que costó cada una y qué la encontró (el prompt, o el contenido de otra entrada cuando el lorebook busca en mayor profundidad). Las partes escritas a mano, escritas antes de que se registrara esto o escritas para un libro sin lorebook indican que no se registró nada. Para todo el libro, usa **Uso del lore** en el menú de ajustes (⚙), consulta [más abajo](#which-lore-entries-were-used). |
| **Imágenes** | Adjunta imágenes a la parte, consulta [Imágenes](#images). |
| **Generar resumen** / **Ver resumen** | Resume la historia hasta esta parte, o muestra el resumen, consulta [Resúmenes](summaries.md). |
| **Eliminar resumen** | Quita el resumen de esta parte. En el caso de un [meta resumen](summaries.md#meta-summaries), pregunta si quieres deshacerlo o eliminarlo por completo. |
| **Eliminar** | Elimina la parte, consulta [más abajo](#deleting-a-part). |

*Regenerar* y *Variante* usan los detalles del turno de la última parte (consulta [más abajo](#turn-details)). Para cambiar lo que debe
ocurrir, edítalos antes.

![El menú de una parte, con el submenú Inspeccionar abierto](../../images/story-part-menu.png)

![Uso de tokens de una parte](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadatos de la parte

Junto a cada parte:

| | |
|---|---|
| **Order #n \| DB ID: m** | La posición de la parte en la rama y su ID en la base de datos. |
| **Modelo** | El proveedor de inferencia que escribió la parte. |
| **Tokens: x (y)** | `x` tokens de texto en la parte, `y` tokens en el prompt que la produjo. |
| **Palabras** | Palabras de la parte. |
| **Detalles del turno** | Las instrucciones a partir de las cuales se escribió la parte. |

<a id="turn-details"></a>

### Detalles del turno

**Detalles del turno** abre la *Ambientación de la escena*, el *Personaje del punto de vista*, los *Personajes presentes* y las *Instrucciones* a partir de los cuales se
escribió la parte. En la última parte se pueden cambiar (los cambios se guardan enseguida) y los usan *Regenerar* y
*Variante*. En las partes anteriores son de solo lectura.

![Detalles del turno de una parte](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Editar el texto

El texto generado es tuyo y puedes cambiarlo. Elige **Editar** en el menú de la parte, cambia el texto y elige **Guardar**. Las partes
editadas se envían al modelo tal como las has editado.

Editar una parte que cubre un [resumen](summaries.md) deja ese resumen obsoleto; Marginalia lo detecta en la siguiente
generación y descarta el resumen. Para que esto no ocurra por sorpresa, **Guardar** comprueba antes el texto nuevo: cuando
vaya a dejar resúmenes obsoletos, una ventana indica cuántos y ofrece **Volver a la edición** (no se guarda nada y el editor sigue
abierto con tu texto), **Guardar de todos modos** (los resúmenes quedan obsoletos) y **Guardar y revalidar los resúmenes** (el texto se
guarda y los resúmenes siguen siendo válidos, para un cambio que no altera lo que dicen, como una errata). La comprobación se hace con
**Guardar** (el menú, el atajo y el botón del editor); los guardados automáticos, por ejemplo cuando inicias una generación
con el editor abierto, no preguntan.

<a id="keyboard-shortcuts"></a>

## Atajos de teclado

En un ordenador (la [disposición para teléfono](../phone.md) no tiene ninguno), el ciclo de escritura funciona con el teclado:

| Tecla | |
|---|---|
| `+` | Abre el panel *Instrucciones del nuevo turno* con el cursor en *Instrucciones*. |
| `Ctrl+Enter` | Genera desde el panel abierto. `Esc` lo cierra; el teclado vuelve a la historia. |
| `Ctrl+.` | Detiene la generación en curso. |
| `s` / `r` | **Variante** / **Regenerar** la última parte. |
| `e` | Abre el editor de la parte más visible en la pantalla (la última parte cuando no hay ninguna). |
| `Ctrl+S` | Guarda la parte que se está editando (también mientras el cursor está en su texto). |
| `/` | Pone el cursor en la barra de comandos (antes se muestra la pestaña de la historia). |
| `Ctrl+Shift+F` | Abre la pestaña *Esquema* y pone el cursor en la búsqueda de la rama (`Enter` / `Shift+Enter` van a la coincidencia siguiente / anterior). |
| `Ctrl+Shift+H` | Abre la ventana *Buscar y reemplazar* del libro. |
| `a` | **Anotar la selección**: crea una nota sobre el texto seleccionado en una parte. |
| `Alt+PageDown` / `Alt+PageUp` | Muestra la pestaña siguiente / anterior, recorriendo las pestañas de todas las hojas en el orden de la disposición y vuelta a empezar. |

Una tecla sin `Ctrl`, `Alt` ni `Meta` (como `+`, `s`, `r`, `e`, `a`, `/`) solo funciona cuando ningún campo de texto tiene el foco, así que
nunca estorba al escribir. Los atajos funcionan en la pestaña de la historia del libro abierto y no mientras haya otra ventana
abierta encima. Los botones muestran su tecla en la información emergente, y el menú de la última parte la muestra después de *Editar*, *Regenerar* y *Variante*. En un Mac, `Cmd` funciona donde una tecla indica `Ctrl` (a menos que hayas asignado esa tecla `Cmd` a otra acción). Puedes cambiar todas las teclas en
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Eliminar una parte

**Eliminar** quita la parte de la historia. Las partes que la seguían se quedan y continúan a partir de la parte anterior, así que
eliminar una parte en medio de la historia simplemente la saca. Si eliminas la última parte, la anterior pasa a ser el nuevo
final de la rama.

<a id="deleting-many-parts-at-once"></a>

### Eliminar muchas partes a la vez

El menú de ajustes (⚙) tiene **Eliminación masiva**. Al activarla, aparece una casilla a la izquierda de cada parte y una barra bajo
la historia con el número de partes marcadas y un botón **Eliminar**. Marca las partes de las que quieras deshacerte (las marcas se conservan
mientras te desplazas, ya que la historia carga solo una ventana de las partes); con **Shift + clic** en una casilla se marcan (o se desmarcan) todas las partes
que hay entre ella y la que pulsaste antes; las partes marcadas se tiñen de rojo. Después pulsa **Eliminar**: tras una confirmación, las partes se eliminan
una a una con una barra de progreso que no se puede detener. Se eliminan igual que una parte suelta: las partes que seguían a una parte
eliminada continúan a partir de la anterior, y las partes eliminadas van a la papelera. Luego la historia se muestra de nuevo y la eliminación masiva
queda desactivada. **Cancelar** en la barra, o elegir de nuevo **Eliminación masiva**, la desactiva sin eliminar nada. Iniciar una
generación también la desactiva. Una parte marcada en la que esté trabajando una ventana o una traducción se deja en la historia, y Marginalia dice qué
la está usando.

![Eliminación masiva con algunas partes marcadas](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Reescribir una parte

**Regenerar** y **Variante** solo funcionan con la última parte y la escriben desde cero. **Reescribir** funciona con cualquier parte, también con una
antigua en medio de la historia, y conserva lo que no pidas cambiar. Elige **Reescribir** en el menú de la parte:

1. Escribe lo que debe cambiar en **Instrucciones para la reescritura**: *añade más diálogo entre los dos*, *alarga la
   pelea*, *quita la explicación del mapa*, *deja el final como está*. Si dejas las instrucciones vacías, la parte se escribe de nuevo con
   los mismos acontecimientos.
2. Elige **Extensión** si la parte debe quedar **Más corto** o **Más largo** (el valor predeterminado es **La misma extensión**): se añade
   después de tus instrucciones una frase que lo pide (consulta [Redraft Shorter Prompt y Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Elige **Reescribir**. El texto va apareciendo en **Texto reescrito**; **Detener** lo interrumpe antes de que termine. Elige **Reescribir de nuevo** para
   hacer otro intento, con otras instrucciones si quieres. **Diferencias** muestra, palabra por palabra, qué ha cambiado respecto a la parte.
   Cuando la parte tiene [anotaciones](annotations.md) abiertas, **Deal with the open annotations of the part** (marcada al principio)
   se las da también al modelo, y **Aplicar** las marca como resueltas.
3. El texto reescrito es un campo que aún puedes editar (el icono de su esquina lo amplía para que quepa todo el texto), y **Diferencias** refleja tus cambios. **Aplicar** sustituye el texto de la parte por él; **Cerrar** lo
   descarta. Nada cambia en el libro antes de **Aplicar**.

![La ventana de reescritura: las instrucciones, el texto nuevo y las diferencias](../../images/redraft-dialog.png)

El modelo recibe los [prompts de reescritura](prompts.md#redraft-prompt): la parte, tus instrucciones, la historia anterior
a la parte (la historia más antigua en forma de [resúmenes](summaries.md) donde los haya válidos, el resto como texto, empezando por la parte más reciente
cuando no cabe todo), todo lo que quepa de la historia posterior a la parte (hasta un cuarto del espacio), el lore que los
libros de lore aportan ahora a esa parte (se calcula de nuevo para el turno de la parte, de modo que la edición de una entrada llega a la reescritura; el lore
con el que se escribió la parte se usa solo cuando el libro no tiene ningún libro de lore), el punto de vista, el tiempo verbal y el estilo del libro, así como la ambientación de la escena, el personaje del punto de vista, los personajes
presentes y las instrucciones del turno del que salió la parte. La historia posterior a la parte se incluye para que el texto nuevo siga conduciendo
hacia ella: los acontecimientos de los que dependen las partes siguientes deberían mantenerse.

La parte conserva su lugar, su resumen, sus imágenes y la forma en que se generó; el texto, sus palabras y sus tokens se sustituyen,
y la parte cuenta como editada. Aplicar la reescritura es una edición como **Guardar** en el editor, así que los [resúmenes](summaries.md)
que describen el texto antiguo quedan desactualizados, y Marginalia indica cuántos son. Un resumen de la propia parte es uno de ellos.

Cuando un resumen describe la parte (la parte tiene uno, o lo tiene una parte más reciente de la rama), la ventana incluye la casilla
**Revalidate the summaries this redraft makes outdated**, desmarcada al principio. Márcala cuando los resúmenes sigan diciendo
lo correcto (la reescritura ha cambiado la redacción, no lo que ocurre): **Aplicar** recalcula entonces su hash y siguen siendo
válidos. Déjala desmarcada cuando los acontecimientos hayan cambiado, y vuelve a crear los resúmenes.

La ventana no bloquea la historia, consulta [Trabajar junto a la ventana](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Trabajar junto a las ventanas de reescritura y anotación

En un ordenador, las ventanas **Reescribir** y **Anotar con IA** se sitúan a la derecha de la historia y permiten seguir usándola: puedes leer,
desplazarte y editar la historia mientras el modelo escribe. Arrastra una ventana por su título para moverla, o por su borde para cambiar su tamaño. La flecha
(⌄) del título pliega la ventana en el [panel de las ejecuciones](#the-panel-of-the-runs), en la parte inferior izquierda de la página: el modelo
continúa, **Abrir** (o un clic en la entrada) vuelve a mostrar la ventana y **Detener** detiene el modelo (una vez que ha terminado, **Cerrar** cierra
la ventana). En un teléfono las ventanas siguen cubriendo la historia, pero se pliegan del mismo modo.

![La ventana de reescritura junto a la historia mientras el modelo escribe, y la ejecución en el panel de la parte inferior izquierda](../../images/redraft-beside-story.png)

**Cerrar y Detener son dos cosas distintas.** El botón **Detener** de la propia ventana detiene el modelo y la ventana se queda con lo que haya llegado. **Cerrar**
mientras el modelo trabaja no lo detiene: la ventana se pliega en el panel y el modelo sigue en su cola; su respuesta estará en la
ventana cuando la abras de nuevo. Si cierras una ventana cuyo modelo ha terminado, o usas **Cerrar** en el panel, desaparece; cerrar el libro o la pestaña del navegador
detiene también las ventanas plegadas. Lo mismo vale
para las demás ventanas que esperan a un modelo: un **resumen** (y *Crear resúmenes*, *Rewrite all summaries*), el
[Reviewer](../extensions/reviewer.md), la descripción del libro, los generadores de lore y de esquemas, los generadores de imágenes y de manga, y
el escritor de personas de Beta Readers. Las ventanas *Studio* y *Convert* del audiolibro tampoco bloquean la página; cerrarlas nunca ha
detenido la conversión.

Mientras hay una ventana abierta (o plegada) sobre una parte, la parte muestra junto a su menú lo que está haciendo (*Redrafting · The book*), y
**Regenerar**, **Variante**, **Reescribir**, **Anotar con IA**, **Merge into previous** y **Eliminar** están desactivados para esa parte, de modo que la
ventana no pierda su parte. Sigue siendo posible editar la parte. Al cerrar el libro se cierran sus ventanas y se detienen sus modelos. Una parte en la que está trabajando un
[traductor](../extensions/real-language-translator.md) muestra *Traduciendo el diálogo de la parte...* del mismo modo, y
dos traductores nunca trabajan a la vez en una misma parte: el segundo indica que la parte está en uso.

- Cuando eliges **Aplicar** en una reescritura de la parte entera y la parte ha cambiado después de abrir la ventana (la has editado entretanto),
  Marginalia pregunta primero: **Diferencias** compara entonces la parte tal como está ahora con la reescritura, para que veas qué se
  sustituiría al aplicarla; elige **Aplicar de todos modos** o **Cancelar**. Una reescritura que [se aplica sola](annotations.md#annotating-every-new-part-automatically) no
  lo hace si la parte ha cambiado: en ese caso, la ventana te espera.
- Cuando la parte se ha eliminado antes de que elijas **Aplicar** en la reescritura o de que añadas las anotaciones, la ventana lo indica, no escribe nada y
  se cierra.
<a id="the-panel-of-the-runs"></a>

### El panel de las ejecuciones

Todo lo que está trabajando ahora mismo en tus libros con un modelo aparece abajo a la izquierda en todas las páginas: una generación, una
reescritura o una anotación, una traducción del traductor de [Real Language](../extensions/real-language-translator.md) o de
[Conlang](../extensions/conlang-translator.md), una renovación de los resúmenes, el Knowledge Tracker leyendo la historia, una conversión de [Audiobook](../extensions/audiobook.md), un comando de
la barra de comandos que tarda un rato (*Redactar instrucciones*, un resumen...: su ventana se queda a un lado y se pliega como las demás), un
[agente](../agents.md) trabajando. Las
ventanas en las que esperas una respuesta también figuran mientras el modelo contesta: **Impersonate**, el asistente de ayuda, una traducción
rápida, el diseñador de Conlang, un chat de Side Query (y la elección del nombre de su pestaña), Beta Readers o el asistente de trama. Muestra tus
ejecuciones de **todas tus páginas abiertas** (otra pestaña, el teléfono), no solo las que se iniciaron en esta página. Si no hay nada en marcha, no se muestra nada.
La ventana de los Knowledge Tracker y State Tracker también es una entrada del panel: si la cierras mientras el modelo trabaja, se pliega dentro de él.

![El panel de las ejecuciones abierto: la reescritura plegada dentro de él, con el final del texto del modelo, Abrir y Detener](../../images/runs-panel.png)

- **Cerrado**, es una pequeña barra: la primera ejecución, cuántas más hay (*Translating the speech of the part... · 2 more*) y una barra en movimiento
  mientras un modelo trabaja. Haz clic en ella para abrir la lista; se abre sola cuando pliegas una ventana dentro de ella.
- **Abierto**, cada ejecución muestra qué hace, el libro, cuánto tiempo lleva, qué está esperando y el final de lo que escribe el modelo:
  - *Waiting for the model: 2 requests before this one* cuando el modelo está ocupado con otras peticiones (consulta
    *Conexiones* en [Proveedores de inferencia](../inference-providers.md));
  - *El modelo está pensando...* o *El modelo está escribiendo...*, con el final de su razonamiento o de su respuesta debajo;
  - *Te espera* cuando la ejecución aguarda una decisión tuya (una reescritura por aplicar, una propuesta del Knowledge Tracker por revisar,
    la pregunta del Prompt Inspector antes de una generación, un comando del asistente de trama por autorizar).
- **Pausar** (en [lo que sigue a una parte generada](#what-follows-a-generated-part) y en **Escribir automáticamente** del planificador) deja
  que termine el paso en curso y luego retiene la ejecución antes del paso siguiente: *Se pausa después de este paso* mientras el paso trabaja, y después
  *Paused, goes on at ...* (o *En pausa hasta que la reanudes*). **Reanudar** hace que continúe.

  ![Una ejecución en pausa de Escribir automáticamente en el panel de las ejecuciones, con Reanudar y Detener](../../images/runs-panel-paused.png)
- **Detener** detiene la ejecución, se haya iniciado donde se haya iniciado. **Abrir**, o un clic en la entrada, vuelve a mostrar una ventana plegada (solo en la
  página en la que se abrió) o la propia ejecución; es **Revisar** cuando la ejecución te espera. Una ejecución del Knowledge Tracker abre su
  libro en esta página (cuando no hay otro libro abierto aquí; si lo hay, se te pide que lo cierres primero), cambia a la pestaña Conocimiento
  y muestra la revisión. El **Detener** de un agente lo pone en pausa. **Cerrar** cierra una ventana definitivamente (y detiene su modelo).
- **Lo que ha terminado** permanece en la lista durante dos horas, debajo de lo que está en marcha, con el resultado (*Completada*, *Fallida*) y cuánto tardó: una
  traducción, unos resúmenes, lo que siguió a una parte, la sesión de un agente, una importación, un trabajo que continuó después de que salieras de su página. **Cerrar**
  lo quita de la lista. Las generaciones de la historia y las ejecuciones que has detenido no se conservan.
- En un ordenador puedes mover el panel por su asa (⋮ a su izquierda); se queda donde lo dejes en este navegador. En la mitad inferior de
  la página crece hacia arriba cuando lo abres, igual que en su esquina, y siempre se mantiene dentro de la página. Cuando está donde se encuentra el botón
  redondo del [asistente de ayuda](../administration/help-assistant.md) (sobre un libro, ambos están en la esquina inferior izquierda), el botón se aparta
  y vuelve cuando el sitio queda libre.

Cuando una ejecución que iniciaste termina después de que se haya cerrado su página, otra página tuya abierta envía su [notificación](../account.md#notifications)
(en las ejecuciones que la tienen, como la renovación de los resúmenes).

**Qué se rechaza mientras algo está en marcha.** La parte siguiente no se genera mientras haya una ventana de [reescritura](#redrafting-a-part) del libro
abierta (ciérrala, o aplícala, primero) ni mientras un comando de la barra de comandos esté a punto de generar. Una parte no se fusiona con la parte
anterior mientras una ventana o una traducción trabajen en esta última, y buscar y reemplazar deja fuera la parte que una generación está escribiendo (se
cuenta como omitida). Un [agente](../agents.md) no empieza en un libro que esté abierto en una ventana o en el que esté trabajando cualquier otra cosa. Cuando
varias ejecuciones esperan a un mismo modelo, tu siguiente generación pasa por delante de la anotación, la traducción o el audio de la parte anterior.

<a id="redrafting-only-a-passage"></a>

### Reescribir solo un pasaje

Para reescribir unas cuantas frases y dejar el resto de la parte como está, selecciónalas en el texto de la parte y haz **clic derecho** (una
pulsación larga en un teléfono): el menú tiene **Reescribir la selección**. (El menú ☰ de la parte no ofrece esta opción, porque al abrirlo se puede
perder la selección en algunos navegadores.) La ventana funciona como se ha explicado arriba, con dos diferencias: muestra el **Texto seleccionado**, y la
reescritura es solo el texto que lo sustituye. El modelo recibe la parte entera con la selección marcada, además de la historia y el lore
que la rodean, para que el nuevo pasaje enlace con las frases de antes y de después. **Diferencias** compara la selección con el
texto reescrito; **Aplicar** pone el texto reescrito en el lugar de la selección y conserva el resto de la parte, incluido el
espacio o salto de línea en los bordes de la selección. Si hay [anotaciones](annotations.md) abiertas, la casilla solo ofrece aquellas
cuyo pasaje se solapa con la selección. Si la parte se modificó después de que seleccionaras el texto (en otra ventana), **Aplicar** lo rechaza
y tienes que seleccionarlo de nuevo. Mientras se edita la parte, se usa la selección del editor, y primero se guarda la edición.


<a id="what-follows-a-generated-part"></a>

### Lo que sigue a una parte generada

Cuando una parte que has generado (desde la página o desde la barra de comandos) está completa, el libro puede hacer más cosas con ella por sí solo, en este orden:

1. **Anotar**: la [anotación automática](annotations.md#annotating-every-new-part-automatically) revisa la parte.
2. **Marcar frases**: la [lista de frases vigiladas](annotations.md#watching-for-phrases) anota las frases que encuentra (sin modelo).
3. **Reescribir**: la parte se vuelve a escribir para atender las notas.
4. **Traducir**: los traductores de [Real language](../extensions/real-language-translator.md) y [Conlang](../extensions/conlang-translator.md) traducen sus diálogos.
5. **Conocimiento** y **Estado**: el [Knowledge Tracker](../extensions/knowledge-tracker.md) y el [State Tracker](../extensions/state-tracker.md) la leen, los dos a la vez.
6. **Audio**: [Audiobook](../extensions/audiobook.md) la convierte en audio.

Solo se ejecutan los pasos que el libro tiene activados. Se ejecutan en el servidor, así que puedes cerrar la página, y forman una única entrada en el
[panel de las ejecuciones](#the-panel-of-the-runs): *After part 14: Anotar ✓ · Reescribir … · Traducir*, con el texto del modelo y un solo
**Detener**. Lo que cambia el texto va primero, para que el rastreador y el audio reciban el texto definitivo. Un paso que te espera (notas o una reescritura
por elegir) abre su ventana, y la entrada tiene **Revisar** para abrirla en otra página.

- **Pausar** en la entrada deja que termine el paso en curso y retiene el siguiente, por ejemplo para corregir o añadir notas después de la
  anotación y antes de que se ejecute la reescritura. La entrada indica *Paused, goes on at ...*; **Reanudar** hace que continúe enseguida. Pasados los
  minutos indicados en **Minutos que espera una ejecución en pausa** en [tus ajustes](../account.md#general-settings) (15, salvo que lo cambies), continúa por
  sí sola; con 0 espera hasta que pulses **Reanudar**. **Detener** funciona mientras está en pausa, y la pausa se mantiene en el servidor como todo lo demás:
  cerrar la página no cambia nada.
- **Detener**, cerrar una ventana que te espera o un paso que falla ponen fin a la secuencia ahí: lo que se ha hecho se conserva, el resto no se ejecuta y un
  mensaje indica lo que queda por hacer a mano (cada paso tiene su propia acción en la parte).
- Mientras se ejecuta la **reescritura**, no se puede generar la parte siguiente (se te indicaría qué ejecución lo impide); mientras se ejecutan los demás pasos, sí se puede.
- La parte no se puede eliminar hasta que su texto sea definitivo; generarla de nuevo pone fin a lo que seguía a su versión anterior.
- Un [agente](../agents.md) realiza estos pasos con sus propios comandos: nada sigue a una parte generada por un agente.
<a id="merging-a-part-into-the-previous-one"></a>

## Combinar una parte con la anterior

A un modelo que se detuvo en mitad de una frase (por el límite de la respuesta o una conexión cortada) no se le puede pedir de forma fiable que «continúe» el mismo texto. En su lugar, escribe la parte siguiente (*continúa desde donde se detuvo la última parte*) y une las dos con
**Combinar con la parte anterior** en el menú de la segunda. Se abre una revisión:

- **Unir los textos con**: una línea en blanco, un salto de línea, un espacio o nada. La opción viene preseleccionada según el final del texto
  anterior: un párrafo después de un texto que terminaba una frase, un espacio después de uno que quedó cortado.
- La **preparación de la escena**, el **Personaje del punto de vista**, los **personajes presentes** y las **instrucciones** de ambos turnos, combinados en campos
  que puedes editar. Lo que los dos turnos tienen en común al principio se conserva una sola vez («Escribe el duelo. Que sea breve» y «Escribe el
  duelo. Añade lluvia» dan el primero, y «Añade lluvia» en la línea siguiente).
- **Datos**: lo que conservan las dos partes, valor por valor (por ejemplo, las [variables](../templates/macros.md) de la historia
  y los datos de las extensiones), indicando si el valor es el mismo, distinto o solo está en una de las partes. La parte combinada
  conserva el valor de la **parte posterior** (es donde se encuentra ahora la historia), salvo que elijas para él el valor de la parte
  anterior o descartes el valor. Los valores que son iguales se ocultan a menos que pidas verlos.

![La revisión antes de combinar una parte con la anterior](../../images/part-merge-dialog.png)

La parte anterior conserva su lugar, su resumen y la forma en que se generó (prompt, modelo, tiempos); recibe el texto unido,
el razonamiento y las imágenes unidos, y sus palabras y tokens se vuelven a contar. La parte que has combinado se elimina (está en
la [Papelera](../trash.md)) y lo que venía después de ella continúa a partir de la parte anterior. Los resúmenes que cubren las dos partes quedan
desactualizados, igual que después de una edición. El [historial](version-history.md#backups-copies-and-the-trash) de la parte que se ha combinado se borra, y la parte que permanece tiene el texto unido como una versión **Combinada**. La parte no se puede combinar cuando es la primera parte del libro, ni cuando la parte que la precede tiene
otras continuaciones (variantes de la parte): elimínalas o conviértelas primero en una rama.

<a id="images"></a>

## Imágenes

Una parte puede tener imágenes: un mapa, el retrato de un personaje, una ilustración. Elige **Imágenes** en el menú de la parte para abrir la
lista de las imágenes de la parte.

![El cuadro de diálogo Imágenes de una parte](../../images/images-dialog.png)

- **Añadir imagen** (o soltar un archivo sobre él) sube una imagen PNG, JPEG, GIF o WebP de hasta 10 MB. Las imágenes WebP se
  convierten a PNG al subirlas, porque los archivos de Word y PDF no pueden contener WebP.
- **Pie de imagen** se muestra debajo de la imagen. Puede estar vacío.
- **Posición en la parte** es una cuadrícula de 3x3. La columna es el lado del texto (izquierda, centro, derecha) y la fila es el lugar dentro de él:
  arriba es antes del texto, en medio es en la mitad de este y abajo es después. Haz clic en una casilla para elegir.
- **El texto rodea la imagen** permite que el texto fluya alrededor de la imagen en lugar de por encima y por debajo de ella. A la izquierda o a la
  derecha, el texto corre al lado de la imagen. En la columna central, el texto queda a ambos lados: unos cuantos bloques del texto (unos 400
  caracteres, dos bloques como mínimo) en esa fila se convierten en dos columnas, la primera parte a la izquierda de la imagen y el resto a la
  derecha, de modo que el texto se lee bajando por la columna izquierda y continúa en la derecha. Dos imágenes en el mismo lugar quedan una encima de la otra
  entre las columnas. Cuando no hay texto suficiente para dos columnas (solo un párrafo, o los bloques ya están ocupados por la banda
  superior), la imagen forma un bloque propio, centrado.
- **Ancho** es la anchura de la imagen como porcentaje de la anchura del texto. **Automático** mantiene el tamaño de la
  imagen (nunca más ancha que el texto; una imagen con texto a ambos lados es del 30 %). Una imagen junto a la que corre el texto ocupa como máximo el 60 %,
  y una con texto a ambos lados, como máximo el 40 %, para que el texto conserve algo de espacio.
  La altura sigue las proporciones de la imagen.
- El botón de la papelera quita la imagen de la parte.

![La posición de una imagen: en el centro, con el texto rodeándola](../../images/images-position.png)

**Vista previa como en el visor** (un botón del cuadro de diálogo, y la misma entrada en el menú de la parte cuando esta tiene imágenes) muestra la
parte tal como la muestra el [visor](publishing.md), con el estilo de texto del libro: las imágenes donde las has colocado,
y un selector para una pantalla ancha o estrecha (de teléfono). Usa el texto que hay ahora en el editor, esté guardado o no.

![La vista previa: el texto en dos columnas con la imagen entre ellas](../../images/images-preview.png)

El propio editor de la historia no usa la posición: muestra las imágenes debajo del texto de la parte, como una lista. La posición
la usan el visor y las [exportaciones](export.md#images).

El lugar del texto donde va una imagen no depende de números guardados con ella: el texto se corta entre sus bloques (los párrafos,
las listas, las citas y los bloques de código nunca se cortan), así que las imágenes se quedan donde les corresponde cuando editas el texto. El centro es el
punto entre bloques más cercano a la mitad del texto; una imagen que el texto rodea y que está abajo se coloca antes del
último bloque, para que al menos ese bloque corra a su lado. Las imágenes en el mismo lugar mantienen el orden de la lista; las que están una junto a otra en el mismo lugar (y no dejan que el texto las rodee) se disponen en fila cuando caben. PDF y Word lo hacen con las imágenes que tienen un ancho.

Las imágenes **no forman parte del texto**. El modelo nunca las ve, no están en el prompt, no cuentan como
tokens y no cambian los [resúmenes](summaries.md). Tampoco son Markdown: un enlace `![](...)` escrito en
el texto no es una imagen de la parte; usa **Imágenes** en su lugar.

Conviene saber:

- **Regenerar** conserva las imágenes de la parte, también cuando la generación falla. **Variante** escribe una parte nueva
  (una versión nueva junto a la anterior), que empieza sin imágenes. **Crear una rama** copia las imágenes en la parte nueva.
- Las imágenes pertenecen a tu cuenta. En el [visor](publishing.md), quienes leen un libro publicado también las ven, a menos que desmarques
  **Mostrar las imágenes a los lectores** en la pestaña *Información* del libro.
- Una [copia de seguridad](backups.md) recuerda qué imágenes tiene una parte, pero no los archivos de imagen. Restaurar una copia de seguridad en
  otra cuenta u otra instalación da partes sin sus imágenes.
- Quitar una imagen de una parte solo la separa de la parte. El archivo permanece y sigue apareciendo en
  [Recursos](../resources.md), donde puedes descargarlo, reemplazarlo o eliminarlo. Si lo eliminas allí, se quita de todas
  las partes que lo usan. El archivo en sí permanece en la carpeta de datos.

<a id="summaries"></a>

## Resúmenes

El botón **Resúmenes** de la barra inferior (a la izquierda del menú de ajustes ⚙) abre la vista general de los resúmenes de la
rama, donde se pueden editar, eliminar y combinar en metarresúmenes. La descripción emergente del botón muestra cuántos
tokens ocupan en el prompt los resúmenes en uso. Consulta [Resúmenes](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Cuánto del contexto ocupa la historia

El menú de ajustes (⚙) tiene **Tokens de la rama**. Muestra, antes de que generes nada, cuánto del prompt ocupa la historia de la rama
activa: una barra para la historia **sin resúmenes** (todas las partes) y **con resúmenes** (los resúmenes
y las partes posteriores al más reciente), y una tabla con las partes, los tokens y la proporción del **presupuesto del prompt**
(el contexto del modelo del libro menos el espacio para la respuesta). Solo cuentan los resúmenes que todavía describen la historia;
los que ya no coinciden se nombran, y se descartan cuando se genera una parte. El lore, la plantilla del sistema y las
instrucciones del turno toman espacio del mismo presupuesto. Sin un modelo con tamaño de contexto, la tabla no muestra proporciones.

![Tokens de la rama](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Qué entradas del lore se usaron

**Uso del lore**, en el menú de ajustes (⚙, **Análisis**), indica qué entradas del lorebook del libro usaron las generaciones y cuáles no se usaron nunca,
para poder podar un lorebook según lo que hace y no a base de suposiciones. Cada generación registra qué entradas entraron en su prompt
(y los tokens de cada una); la ventana suma esos datos a lo largo de las partes:

- **Partes** elige qué se cuenta: la **Rama activa**, o **Todas las ramas**, es decir, cada rama y cada swipe del libro.
- **Desde la parte** y **Hasta la parte** limitan el intervalo, numerado como en el esquema (la primera parte de una rama es la 1; en todas las ramas, el número es la
  profundidad de la parte en el árbol); déjalos vacíos para abarcar desde el principio y hasta el final.
- **Mostrar** deja las entradas que fueron **Nunca usada**, **A veces usada** o **Siempre usada** en las partes contadas.

![La ventana Uso del lore](../../images/lore-usage.png)

La tabla tiene una línea por cada entrada de los lorebooks del libro, con las más usadas primero: su lorebook, si nunca se usó, se usó a veces o
siempre, en cuántas partes (de las partes que tienen registro, con el porcentaje), los tokens que costó en total y por uso, y la primera y la
última parte que la usaron. Haz clic en un encabezado para ordenar. Una entrada que se usó antes pero que ahora no está en los lorebooks del libro (eliminada, movida, o
cuyo lorebook está desactivado o ya no pertenece al libro) permanece en la lista marcada como *ya no está en el lorebook*; una eliminada no tiene nombre.

Solo se cuentan las partes que tienen registro: una parte escrita a mano, escrita antes de que Marginalia guardara este registro, o escrita cuando el libro no tenía
lorebook no tiene ninguno, y la ventana indica cuántas son. Las entradas *Siempre usada* podrían ser entradas constantes; las *Nunca usada* son candidatas a eliminarse o a
tener un filtro mejor; [**Vista previa de la activación**](../lorebooks/entries.md#preview-activation), en el editor del lorebook, muestra por qué una entrada no se activa ahora.

<a id="text-styles"></a>

## Estilos del texto

El menú de ajustes (⚙) de la barra inferior tiene **Appearance → Cambiar los estilos del texto**, un menú con una entrada por estilo, ordenadas por nombre.
Para saber cómo crear un estilo, consulta la [guía de estilos](styling-guide.md).
Un estilo decide qué aspecto tiene el texto de las partes: fuente, tamaño, colores, alineación, encabezados... La aplicación trae dos
estilos que no se pueden modificar: **Normal** (el aspecto de la aplicación) y **Libro** (un estilo de lectura similar al de un libro, el que usa el
[visor](publishing.md)), y puedes crear los tuyos en [Settings → Styles](../account.md#styles).

- La primera entrada, **Predeterminado (...)**, sigue tu *estilo predeterminado* (el que está marcado en *Settings → Styles*; Normal si no
  has elegido ninguno). Un libro nuevo no tiene estilo propio y muestra ese.
- Al elegir otra entrada, el estilo se guarda **en el libro**, así que sustituye al predeterminado solo en ese libro; la entrada marcada es
  la que el libro tiene ahora. **Predeterminado** anula la elección.
- Si eliminas un estilo, los libros que lo usaban vuelven a tu estilo predeterminado.

![Appearance, Cambiar los estilos del texto: los estilos entre los que elegir](../../images/story-style-menu.png)

En el estilo **Libro**, los párrafos están justificados y las palabras largas se dividen con guiones automáticamente, usando el diccionario del
**Idioma** del libro (se define en la [pestaña About](managing-books.md#the-about-tab)). La división de palabras la hace el navegador;
para unos pocos idiomas poco comunes no tiene diccionario y el texto simplemente no se divide.

Los libros que tenían activado el antiguo interruptor *Cambiar los estilos del texto* siguen mostrando el estilo Libro hasta que elijas otra entrada.

<a id="highlighting-generated-text"></a>

## Resaltar el texto generado

El menú de ajustes (⚙) también tiene la opción marcable **Resaltar el texto generado**. Mientras está activada, las palabras que escribió un modelo aparecen
resaltadas en todas las partes, de modo que lo que añadiste o reescribiste destaca. Marginalia sigue el texto a través de las
[versiones de la parte](version-history.md): cada versión se superpone a la anterior, y las palabras que tienen en común conservan
a quien las escribió, así que una frase que tecleaste dentro de un texto generado sigue siendo tuya por muchas veces que el modelo reescriba el resto. Una parte
que nunca editaste se resalta entera; en una parte que escribiste tú no hay nada resaltado. Lo que escribió un agente cuenta como
del modelo. El interruptor no se guarda: vuelve a estar desactivado cuando se abre de nuevo la página.

Una parte cuyo [historial está desactivado](version-history.md) no tiene versiones que seguir: se compara con el texto que el modelo generó
primero. El resaltado también funciona en el [teléfono](../phone.md).

El mismo recuento da la proporción: la pestaña **Info** del libro tiene **Autoría de la rama** con un botón **Calcular**, que indica
qué porcentaje de las palabras de la rama activa escribiste tú y cuántas generó un modelo, y
[la exportación](export.md) puede terminar el archivo con una declaración al respecto.

![Texto generado resaltado y el menú de ajustes](../../images/highlight-generated.png)

<a id="commands"></a>

## Comandos

Junto al menú que está debajo de la historia hay una **línea de comandos**: escribe `/` para ver los comandos, elige uno y pulsa **Enter**
(o el botón de reproducir) para ejecutarlo. Lo que devuelve un comando se muestra en una pequeña ventana encima de la línea. Consulta
[Comandos](../commands/index.md) para saber cómo escribir los argumentos, qué muestra la ayuda y cómo detener un comando que tarda un
rato. Por ahora, la línea de comandos solo está en la pestaña de la historia de la versión de escritorio.
<a id="search-and-replace"></a>

## Buscar y reemplazar

El menú de ajustes (⚙) también tiene **Borrar el historial del libro** y **Vaciar la papelera del historial**, consulta [Historial de versiones](version-history.md#deleting-versions).

El menú de ajustes (⚙) también tiene **Buscar y reemplazar**, que cambia una palabra, un nombre o una frase en toda la historia de
una sola vez. La ventana tiene un campo **Buscar** y un campo **Reemplazar por**, además de estas opciones:

![El menú de ajustes con Buscar y reemplazar](../../images/story-settings-menu.png)

![La ventana Buscar y reemplazar con una búsqueda escrita](../../images/search-replace-dialog.png)

| Opción | Valor predeterminado | Significado |
|---|---|---|
| **Buscar con expresión regular** | desactivada | El texto de búsqueda es una [expresión regular](../regular-expressions.md) y el reemplazo puede usar sus grupos (`$1`). Si no, el texto se busca tal como está escrito. |
| **Distinguir mayúsculas y minúsculas** | activada | Un texto solo se encuentra con las mayúsculas y minúsculas con que lo escribiste (*John* no encuentra *john*). Desactivada: no importan. Queda bloqueada mientras **Buscar con expresión regular** está activada. |
| **Buscar en los resúmenes** | activada | También se buscan y cambian los [resúmenes](summaries.md). |
| **Buscar en todas las ramas** | desactivada | Se busca en todas las [ramas](branches-and-story-tree.md); si no, solo en la activa. |
| **Revalidar todos los resúmenes** | activada | Después del reemplazo, todos los [resúmenes](summaries.md) del libro vuelven a ser válidos; ver más abajo. |

Con una expresión regular, las mayúsculas y minúsculas siempre se tienen en cuenta tal como están escritas; empiézala con `(?i)` para ignorarlas. Pulsa **Buscar**
(el botón a la derecha de los campos; en el teléfono, debajo de ellos). La barra de progreso muestra cuánto se ha avanzado y **Detener**,
junto a ella, interrumpe la búsqueda. Una búsqueda no cambia nada.

La tabla enumera cada parte de la historia y cada resumen que tiene una coincidencia, con su tipo y su id. Abre una fila para ver las
coincidencias que contiene: el texto que rodea la coincidencia tal como está y tal como quedará después del reemplazo. Una coincidencia o un reemplazo
demasiado largo para mostrarlo se escribe como *[texto buscado]* o *[texto de reemplazo]*.

![Las coincidencias de una búsqueda, con la primera parte abierta](../../images/search-replace-found.png)

Pulsar **Enter** en el campo **Buscar** o **Reemplazar por** hace lo mismo que **Buscar**.

Cuando termina la búsqueda, los campos y las opciones quedan bloqueados y se activa el botón **Reemplazar**. **Buscar de nuevo** olvida
lo encontrado y desbloquea la ventana, para que puedas cambiar la búsqueda. **Reemplazar** cambia la historia: la ventana queda congelada
por completo (ni siquiera **Detener** funciona) hasta que termina, y entonces vuelve a estar vacía. Las partes reemplazadas se marcan como
editadas, como si las hubieras editado tú.

Un reemplazo en el texto que describe un [resumen](summaries.md#when-summaries-become-outdated) dejaría el resumen desactualizado.
Con **Revalidar todos los resúmenes** activada, Marginalia vuelve a calcular el valor de comprobación de todos los resúmenes del libro (los de
todas las ramas también, los que el reemplazo no tocó y los que ya estaban desactualizados), de modo que todos son válidos
después. Eso también convierte en válido un resumen desactualizado sin que nadie revise su texto, así que úsala cuando sepas que
los resúmenes siguen diciendo lo correcto.

Con la opción desactivada, solo se actualizan los resúmenes que abarca la búsqueda. Los que no abarca (los resúmenes de las
ramas en las que no se busca, que comparten sus primeras partes con la rama activa; o todos cuando no se busca en los
resúmenes) quedan desactualizados. Si hay resúmenes así, Marginalia te dice cuántos son y pregunta si quieres continuar. Un
resumen que ya estaba desactualizado sigue estándolo.

![La advertencia sobre los resúmenes que quedarían desactualizados](../../images/search-replace-warning.png)

En el [diseño para teléfono](../phone.md), la misma ventana tiene los campos y botones uno debajo de otro, y la tabla tiene una
sola columna que muestra el tipo y el id y, debajo, la coincidencia y el reemplazo.

La [vista general de resúmenes](summaries.md#search-and-replace-in-the-summaries) tiene la misma ventana solo para los resúmenes.

La misma búsqueda y reemplazo se puede ejecutar desde la [línea de comandos](../commands/index.md#commands-that-come-with-marginalia)
con `/search-replace-parts`; pide confirmación antes de reemplazar.

<a id="importing-into-the-book"></a>

## Importar en el libro

El menú de ajustes (⚙) tiene **Importar** (en **Importar y exportar**). Es la ventana de la pestaña Books que crea un libro nuevo a partir de
un archivo (consulta [Gestionar libros](managing-books.md#creating-a-book)), pero para el libro en el que estás: en este caso, las partes se **añaden a la
historia**. El origen (**Source**) es uno de estos: el archivo zip con archivos `.md`, un documento (Word, LibreOffice, RTF, Markdown, texto
sin formato, EPUB), el zip de una bóveda de Obsidian o el zip de un proyecto de Scrivener; cada uno tiene el mismo texto y las mismas opciones que allí
(las palabras por parte y el nivel de encabezado de los capítulos), y una línea indica lo que creará la importación. Los chats de SillyTavern
y LM Studio no se ofrecen: son un árbol de ramas, que no tiene cabida en medio de una historia.

**Colocar las partes** indica adónde van:

- **Al final de la historia**: después de la última parte de la rama activa (la primera parte de un libro vacío).
- **Antes de una parte** o **Después de una parte**: elige la parte de la lista (los números son las posiciones en la rama activa, con el
  comienzo del texto). Las partes se colocan entre dos partes: todo lo que seguía a ese lugar, con todas sus ramas, sigue a las partes
  nuevas, y ninguna parte se cambia ni se vuelve a crear. El final de la historia se queda donde estaba (la historia es esa cantidad de partes más larga).
  Los resúmenes que abarcan ese lugar quedan desactualizados, ya que describen la historia sin las partes nuevas: la
  ventana de [resúmenes](summaries.md) los muestra y los vuelve a crear.

![La ventana de importación de un libro](../images/book-import-into.png)

Las partes de un archivo zip son los archivos en el orden de sus nombres, con los números dentro de los nombres comparados como números (`2.md`
antes que `10.md`), también en las carpetas del archivo zip. Se omiten las carpetas, los archivos ocultos (`.name`), la carpeta `__MACOSX` y los archivos que no son
`.md`. El archivo es el texto de la parte tal como está; no se envía al modelo ni se cambia, y todas las partes cuentan
como escritas por ti.

La importación muestra una barra de progreso con el número de partes terminadas. **Detener** la finaliza después de la parte que se está guardando: las partes
que ya se habían añadido se quedan en la historia (la importación no se deshace), y un mensaje indica cuántas se importaron.

<a id="after-an-import"></a>

### Después de una importación

Cuando las partes están en el libro, una ventana **Importación terminada** ofrece las dos cosas que facilitan seguir escribiendo una historia larga (un libro que
se acaba de importar como nuevo se abre primero, y la ventana aparece delante de él). Las dos están también en el menú de ajustes (⚙, **Análisis**), así que
se pueden hacer más tarde o repetir:

- **Create summaries...** escribe los resúmenes de lo que se importó, consulta [Crear resúmenes](summaries.md#create-summaries). Hazlo primero: un agente
  bloquea el libro mientras trabaja.
- **Take lore notes with an agent...** inicia un [agente](../agents.md) que lee la historia y escribe los personajes, lugares, cosas y
  términos que encuentra como entradas del lorebook del libro, consulta [Notas de lore](../agents.md#lore-notes-of-an-imported-book).

**Ahora no** cierra la ventana y no hace ninguna de las dos.

![La ventana después de una importación](../../images/import-finished.png)

La misma importación en un lorebook se describe en [Importar y exportar](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Exportar la historia

El menú de ajustes (⚙) también tiene **Exportar la historia**, que guarda la rama activa como un archivo de texto, Markdown, HTML, Word, PDF o
EPUB. Consulta [Exportar un libro](export.md).

<a id="what-the-model-gets"></a>

## Qué recibe el modelo

Para cada parte nueva, Marginalia envía:

1. La **plantilla maestra** como mensaje de sistema: rol, entradas del [lorebook](../lorebooks/index.md), punto de vista,
   tiempo verbal, estilo y [resúmenes](summaries.md). El prompt de jailbreak del
   [proveedor de inferencia](../inference-providers.md#general-settings), si está activado, va primero.
2. Las partes anteriores de la rama activa como respuestas anteriores del propio modelo: tantas como quepan en el
   [límite de contexto](../protocols.md#limits), empezando por las más recientes. Las partes más antiguas que no caben se dejan fuera (salvo que un
   [resumen](summaries.md) las cubra).
3. El **prompt de usuario** con las instrucciones para la parte nueva.

*Mostrar el prompt* en cualquier parte muestra exactamente lo que se envió. Consulta [Prompts del libro](prompts.md) para ver las plantillas.
