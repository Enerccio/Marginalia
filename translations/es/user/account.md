---
label: Cuenta y ajustes
order: 920
icon: person
---

# Cuenta y ajustes

Todo lo que creas en Marginalia pertenece a tu cuenta: libros, lorebooks, etiquetas, proveedores de inferencia, protocolos
y ajustes. Los demás usuarios no los ven (salvo los libros que [publicas](books/publishing.md)), y tú no ves los suyos.

<a id="your-account"></a>

## Tu cuenta

Los botones de la parte inferior del espacio de trabajo:

| Botón | |
|---|---|
| **Language** | El idioma de la interfaz de usuario, consulta [Idioma](#language). |
| botón de sol / luna | Junto al idioma: cambia entre el tema oscuro y el claro, consulta [Tema](#theme). |
| **Change Password** | Cambia tu contraseña, nombre de usuario y nombre completo, consulta más abajo. |
| **Logout** | Cierra tu sesión en este dispositivo. |
| **Admin** | Solo para administradores, consulta [Administración](administration/index.md). |

<a id="changing-the-password"></a>

### Cambiar la contraseña

**Change Password** abre un diálogo con tu **Username**, **Full Name**, **Current Password**, **Password** y
**Repeat password**:

- introduce tu **contraseña actual** para cualquier cambio (déjala vacía si tu cuenta no tiene contraseña);
- para cambiar la contraseña, introduce la nueva en los dos campos de contraseña;
- deja vacíos los dos campos de contraseña para cambiar solo el nombre y conservar la contraseña;
- marca **Log out everywhere else (other browsers and all saved logins)** para cerrar la sesión de tu cuenta en todos los demás dispositivos
  sin cambiar la contraseña, consulta más abajo;
- el nombre de usuario no puede estar en uso por otra cuenta, tampoco con otras mayúsculas, y no puede contener
  `/ \ : * ? " < > |`, empezar o terminar con un punto, ni terminar con `-deleted`. Al cambiarlo, tus archivos se mueven con él y se cierra
  la sesión de tu cuenta en tus otros dispositivos.

Haz clic en **OK** para guardar. Si la contraseña actual es incorrecta, no se guarda nada.

Cambiar la contraseña pone fin a todos los inicios de sesión guardados (*Save login*), en todos los dispositivos, incluido este: tendrán que volver a iniciar sesión
con la nueva contraseña. También se cierran tus otras sesiones que estén abiertas en este momento (un navegador en otro dispositivo que aún muestre
el espacio de trabajo); solo continúa aquella en la que estás trabajando. Si has perdido un dispositivo o se ha filtrado tu contraseña,
al cambiarla se cierra la sesión en ese dispositivo.

**Log out everywhere else** hace lo mismo sin una contraseña nueva: se olvidan todos los inicios de sesión guardados de tu cuenta y
se cierran todas las demás sesiones abiertas. Úsalo cuando hayas dejado tu sesión iniciada en algún sitio, por ejemplo en un ordenador que
no es tuyo. Requiere tu contraseña actual, como cualquier otro cambio en este diálogo. La sesión en la que estás se mantiene, pero
su inicio de sesión guardado también se olvida, así que este navegador también te pedirá la contraseña la próxima vez.

Una generación iniciada por una sesión que se ha cerrado (también al cerrar sesión) se detiene con ella; los agentes siguen trabajando y encontrarás
sus resultados cuando vuelvas.

<a id="language"></a>

### Idioma

El selector **Language** situado encima de los botones cambia la interfaz de usuario a otro idioma. La elección se guarda en
tu cuenta: la página se vuelve a cargar con el nuevo idioma, al igual que todas las demás páginas que tengas abiertas (también en otro
dispositivo), y se vuelve a usar la próxima vez que inicies sesión. La pantalla de inicio de sesión siempre está en el idioma predeterminado.

La lista contiene solo los idiomas instalados. Marginalia incluye inglés, japonés, francés, español, alemán, coreano e italiano; un administrador
puede añadir más cargando una [extensión](extensions/index.md), por ejemplo
la [localización al chino](extensions/chinese-localization.md). Los textos que un idioma no traduce se muestran en inglés. Las extensiones incluidas traen sus propios textos en japonés, chino, francés, español, alemán, coreano e italiano (los chinos se muestran cuando está cargada la localización al chino).
Las fechas se escriben como es habitual en ese idioma. Tus libros y sus textos no se traducen, solo la interfaz.

![El selector Language](../images/language-selector.png)

![El espacio de trabajo en japonés](../images/ui-japanese.png)

<a id="theme"></a>

### Tema

El botón situado junto al selector **Language** cambia la interfaz de usuario entre el tema oscuro (el predeterminado) y el
claro. La elección se guarda en tu cuenta y se vuelve a usar la próxima vez que inicies sesión, en cualquier dispositivo; una página que
ya esté abierta en otra pestaña cambia cuando se vuelve a cargar. Los gráficos y el mapa de relaciones toman los colores del tema
al abrirse.

![El espacio de trabajo con el tema claro](../images/theme-light.png)

<a id="logging-in"></a>

### Iniciar sesión

**Save login**, en la pantalla de inicio de sesión, mantiene tu sesión iniciada en este dispositivo durante 30 días (en un servidor requiere HTTPS, consulta
[Servidor (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Logout** le pone fin.

Una cuenta puede tener la contraseña vacía; en ese caso inicias sesión solo con el nombre de usuario. Si un administrador ha borrado tu
contraseña olvidada, inicia sesión de esta forma y establece enseguida una nueva con **Change Password**. Esto resulta práctico para la aplicación de escritorio en
tu propio ordenador, pero no lo hagas nunca en un servidor al que otros puedan acceder.

<a id="settings"></a>

## Ajustes

La pestaña **Settings** contiene tus valores predeterminados para todos tus libros.

![La pestaña Settings](../images/settings-defaults.png)

En la parte superior hay tres botones:

- **Import Backup as New Book** - crea un libro a partir de un archivo de copia de seguridad, consulta
  [Copias de seguridad de libros](books/backups.md#importing-a-backup-as-a-new-book);
- **Discard Changes** - descarta los cambios sin guardar y vuelve a cargar los ajustes guardados;
- **Save** - guarda los ajustes.

!!!info Cambios sin guardar
Los ajustes no se guardan automáticamente. En cuanto cambias un campo (incluidos los ajustes de las extensiones), aparece *Unsaved changes*
en la parte superior y se bloquean las demás pestañas, **Admin** y **Logout**. Haz clic en **Save** o en **Discard Changes** para
desbloquearlos.
!!!

<a id="general-settings"></a>

### Ajustes generales

| Campo | |
|---|---|
| **Default Model** | El [proveedor de inferencia](inference-providers.md) con el que empiezan los libros nuevos. |
| **Default Protocol** | El [protocolo](protocols.md) con el que empiezan los libros nuevos. |
| **Default model for annotating**, **Default protocol for annotating** | El modelo que [anota una parte](books/annotations.md#letting-a-model-annotate) cuando no eliges otro para esa ejecución. Si se deja vacío, es el modelo del libro. |
| **Backup Strategy** | [Copias de seguridad de libros](books/backups.md#automatic-backups) automáticas para los libros sin estrategia propia: *No Backups*, *After N Messages* o *After N Minutes*, con el número al lado. |
| **Versions kept per part** | Cuántas versiones anteriores del texto de una parte conserva el [historial](books/version-history.md#how-many-versions-are-kept) en todos tus libros, a menos que una carpeta, un libro o el administrador lo limiten más. Si se deja vacío, aquí no se establece ningún límite; **0** no conserva historial. |
| **Parts loaded at once in the story** | Cuántas partes de un libro mantienen cargadas la [historia](books/story-editor.md) y el [visor](books/publishing.md). La historia empieza por las últimas partes, y el visor donde dejaste de leer (o por las primeras partes); las partes anteriores y posteriores se cargan a medida que te desplazas, y las que quedan lejos de ti se vuelven a descargar. Si se deja vacío, se cargan todas las partes a la vez. |
| **Minutes a paused run waits** | Cuánto tiempo espera una ejecución que has pausado en el [panel de las ejecuciones](books/story-editor.md#the-panel-of-the-runs) ([lo que sigue a una parte generada](books/story-editor.md#what-follows-a-generated-part), el **Write automatically** del planificador) antes de su siguiente paso si no pulsas **Resume**. 15 de forma predeterminada; **0** espera hasta que la reanudes. |
| **Daily goal: words written**, **Daily goal: minutes of editing** | El objetivo diario para el calendario de las [estadísticas de escritura](books/statistics.md#the-daily-goal): las palabras que escribes tú y los minutos que dedicas a editar, sumando todos tus libros. Si se deja vacío, no hay objetivo. |
| **Record writing statistics**, **Keep statistics for (months)** | Si se contabilizan tus [estadísticas de escritura](books/statistics.md#privacy-clearing-not-recording-keeping-less) y cuántos meses de ellas se conservan (vacío o 0: todas). Un administrador puede desactivar el registro para todos y fijar un plazo más corto. |

*Default Model* y *Default Protocol* se usan solo al crear un libro; cambiarlos no modifica los libros
existentes. La extensión [Lore Generator](extensions/lore-generator.md) no tiene libro y genera con ellos. La estrategia de copias de seguridad se aplica a todos los libros sin *Per manuscript override*, a partir de su siguiente parte generada.
<a id="templates"></a>

### Plantillas

Los valores predeterminados de los [prompts del libro](books/prompts.md):

| Campo | |
|---|---|
| **Prompt language** | El idioma de los prompts integrados: inglés (el predeterminado), japonés, francés, español, alemán, italiano, coreano o chino cuando está cargada la [localización china](extensions/chinese-localization.md). Consulta [Idioma de los prompts](#prompt-language) más abajo. |
| **Master Template** | El armazón del prompt, consulta [Plantilla maestra](books/prompts.md#master-template). |
| **Point of View (POV)**, **Tense** | La voz narrativa y el tiempo verbal. |
| **Style** | Las pautas de estilo y tono. |
| **Default User Prompt** | La petición para cada parte, consulta [Prompt de usuario](books/prompts.md#user-prompt). |
| **Default Summary Prompt** | La petición de un [resumen](books/summaries.md#the-summary-prompt). |
| **Default Meta Summary Prompt** | La petición de un [metarresumen](books/summaries.md#the-meta-summary-prompt), que fusiona resúmenes. |
| **Redraft System Prompt**, **Redraft Prompt** | El mensaje de sistema y el último mensaje de una [reescritura](books/story-editor.md#redrafting-a-part) de una parte, consulta [Prompt de reescritura](books/prompts.md#redraft-prompt). |
| **Annotate System Prompt**, **Annotate Prompt** | El mensaje de sistema y el último mensaje de la petición para que un modelo [anote](books/annotations.md#letting-a-model-annotate) una parte, consulta [Prompt de anotación](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Lo que el modelo busca al anotar, para los libros y carpetas que no definen nada, consulta [Prompt de anotación](books/prompts.md#annotate-prompt). |
| **Impersonate Prompt** | La petición para que un modelo [redacte las instrucciones](books/story-editor.md#drafting-the-instructions) del siguiente turno en tu lugar, consulta [Prompt de suplantación](books/prompts.md#impersonate-prompt). |
| **Compaction prompt of agents** | Solo para usuarios que pueden usar [agentes](agents.md). Lo que se les pide a tus agentes cuando les aplicas [`/compact`](agents.md#running-a-command-yourself), si su propio prompt de compactación está vacío; si aquí está vacío, se usa el que definió tu administrador y, si no, el integrado. |
| **Instructions of agents (agents.md)** | Solo para usuarios que pueden usar [agentes](agents.md). Tus instrucciones para los agentes que no tienen unas propias, añadidas a su prompt en cada ejecución. Si está vacío, no hay ninguna. |
| **Message to a URL when an agent needs you**, **Format of the message**, **Also when the application is open**, **Send a test message** | Solo para usuarios con el permiso [*Notifications*](administration/permissions.md) (y no solo para quienes usan [agentes](agents.md)), en la pestaña *General*, y solo si tu administrador lo permite. Adónde enviar un mensaje breve cuando un agente pregunta algo, te espera, termina o falla y tienes la aplicación cerrada: consulta [Cuando no estás](agents.md#when-you-are-not-there). |
| **System prompt of agents** | Solo para usuarios que pueden usar [agentes](agents.md). Lo que se les dice a tus agentes que son cuando su propio prompt de sistema está vacío; si aquí está vacío, se usa el que definió tu administrador y, si no, el integrado. Es texto sin formato, no una plantilla. |

![La pestaña Templates](../images/settings-templates.png)

Más abajo, para un usuario que puede usar agentes, están los prompts de los agentes:

![Los prompts de los agentes en la pestaña Templates](../images/settings-templates-agents.png)

Cada campo muestra en gris el valor predeterminado integrado mientras está vacío, y tiene el cuadro emergente de sugerencias con
**Insert Default Template** y las [variables y macros](templates/index.md) disponibles.

<a id="prompt-language"></a>

#### Idioma de los prompts

**Prompt language** elige el idioma de los prompts integrados: lo que representa un campo vacío (el texto en gris cambia
en cuanto eliges otro idioma) y, por tanto, lo que se envía al modelo para la generación, los resúmenes, la reescritura, las anotaciones
y la suplantación. También lo siguen los prompts de los plugins que tienen los suyos propios (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) y los de los agentes.
Es independiente del idioma de la interfaz: puedes usar la aplicación en inglés y enviar prompts en japonés.
Un modelo sigue mejor las instrucciones en el idioma de la historia, así que elige aquel en el que están escritos tus libros. Solo cambian
los prompts integrados: un prompt que hayas escrito tú, aquí o en un libro o carpeta, se queda como está. Un [agente](agents.md)
lee sus prompts y avisos en su propio idioma (*Language* en los ajustes del agente), no en este.

Estos valores predeterminados se aplican de inmediato a **todos los libros cuyo propio campo esté vacío**, no solo a los libros nuevos. Un libro que
define su propio valor en su pestaña *Prompts* lo conserva. Así que:

- define aquí lo que comparten todos tus libros;
- define lo que es particular de un libro en su pestaña *Prompts*;
- vacía el campo de un libro para que vuelva al valor predeterminado de *Settings*.

<a id="styles"></a>

### Estilos

Los estilos de texto de tus libros: cómo se ve el texto de las partes en la historia y en el lector. La pestaña muestra los estilos **Normal**
y **Book**, que vienen con la aplicación y no se pueden cambiar (están marcados como *built in*), además de los tuyos.
Selecciona un estilo para editarlo a la derecha; estos son los botones de debajo de la lista:

- **Duplicate** - crea un estilo propio a partir del seleccionado (también a partir de uno integrado: así es como se empieza), con el nombre
  *... (copy)*, que luego puedes renombrar y cambiar;
- **Delete** - elimina un estilo tuyo; un estilo integrado no se puede eliminar;
- **Set as default** - convierte el estilo en el que usan los libros, salvo que [elijan otro](books/story-editor.md#text-styles) en el
  menú de ajustes de la historia. El estilo predeterminado está marcado como *default* en la lista.
- **Export** e **Import** - guardan el estilo seleccionado en un archivo `.style.json` y añaden a los tuyos los estilos de un archivo así (no se almacenan
  hasta que guardas los ajustes). Consulta [Compartir un estilo](books/styling-guide.md#share-a-style-export-and-import).

La [guía de estilos](books/styling-guide.md) recorre todas las opciones y tiene un estilo de ejemplo para descargar.

![La pestaña Styles, con el estilo de terror de la guía de estilos seleccionado](../images/settings-styles.png)

Para un estilo propio, el formulario de la derecha tiene un **Name**, la casilla **For exports (not offered for books)** y dos pestañas. Un estilo es
para libros o para exportaciones: un estilo para exportaciones se ofrece en el [cuadro de diálogo de exportación](books/export.md#print-styles) (la aplicación trae
cuatro, las apariencias de las exportaciones a HTML, EPUB, PDF y Word) y no puede ser el estilo predeterminado de los libros, y un estilo para libros no se ofrece
en el cuadro de diálogo de exportación. La lista los marca con *(export)*.

- **Options** - en grupos: *Text* (fuente, tamaño, interlineado, espaciado entre letras y entre palabras, color, alineación, división de palabras con guion, el espacio
  entre párrafos, la **sangría de primera línea** de los párrafos y una **letra capital** después de los encabezados), *Page* (el ancho de la columna
  de texto, centrada, y el **color de fondo**, que llena toda la zona detrás del texto), *Emphasis, links and code* (los colores del texto en cursiva y en negrita y de los enlaces, la
  fuente del código), *Quotes*, *Headings* (fuente, tamaño del primer nivel, color, alineación, versalitas) y el símbolo y el
  color del *Scene break* (`---`). Una casilla admite cualquier valor CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); una casilla vacía
  mantiene la apariencia de la aplicación. Las casillas de fuente ofrecen combinaciones de fuentes habituales y admiten las tuyas.
- **Custom CSS** - CSS propio, añadido después de las opciones y aplicado dentro del estilo, de modo que una regla que escribas solo afecta al
  texto con este estilo: `.chat-message-markdown p { text-indent: 1.5em !important; }` pone sangría a los párrafos, y las declaraciones sueltas
  (`font-size: 1.2rem;`) se aplican a todo el texto. Debajo, **Generated CSS** muestra la hoja de estilo que generan las opciones (de solo lectura).
  Las llaves `{ }` deben estar emparejadas; si no, el estilo no se guarda.

![La pestaña Custom CSS de un estilo](../images/settings-styles-css.png)

Debajo del formulario, **Preview** muestra un texto de ejemplo con el estilo y refleja cada cambio a medida que escribes.

Como las demás pestañas, la pestaña Styles se guarda con el **Save** de los ajustes, y **Discard Changes** también descarta sus
cambios: duplicar, editar, eliminar y establecer el predeterminado solo cambian la copia de trabajo, y *Unsaved changes* (y
el bloqueo) aparece en cuanto haces cualquiera de esas cosas. Al guardar, se rechaza un estilo sin nombre o un CSS personalizado cuyas llaves no
estén emparejadas.
<a id="exports"></a>

### Exportaciones

Con qué se exporta cada formato de archivo: la pestaña tiene una sección para cada formato que tiene algo que configurar (**Plain text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown with front matter**, **Obsidian vault**; haz clic en su nombre para abrirla).

- **Print style** (HTML, Word, PDF y EPUB, los formatos con tipografías y colores): el estilo que el [cuadro de exportación](books/export.md) preselecciona
  para el formato. Al principio es el aspecto que la aplicación trae para ese formato (**HTML page**, **PDF book**...); la lista contiene los
  [estilos para exportaciones](#styles), los integrados y los tuyos. Elige otro para exportar ese formato con él cada vez, hasta que cambies la
  elección en el cuadro para una exportación concreta.
- **Front matter** (Markdown con front matter y el almacén de Obsidian): el bloque YAML con el que empieza el archivo, con `{{title}}`, `{{author}}`,
  `{{language}}` y `{{exportDate}}`. Si está vacío, se usa el bloque predeterminado.
- **Title page** (todos los formatos salvo los destinados a otras herramientas; el almacén de Obsidian la tiene en la nota del libro): la plantilla de la portada, una plantilla de Handlebars que escribe Markdown, con `{{title}}` y
  `{{author}}` (el icono de información del campo los enumera). Si está vacía, se usa la predeterminada: el título como encabezado y el autor en cursiva debajo.
  **Fill default**, en el recuadro de información, te permite partir de la predeterminada.
- **Authorship statement** (todos los formatos salvo el chat de SillyTavern): el texto que la casilla *Include authorship statement* de la exportación
  añade al final: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` y `{{models}}` (los modelos separados por comas, vacío cuando no hay ninguno). Si está vacío, se usa el texto predeterminado.

Estas son tus versiones: un libro o una carpeta pueden tener las suyas propias; consulta [Plantilla de la portada](books/export.md#title-page-template). La pestaña se guarda con el **Save** de los ajustes, y **Discard Changes** descarta sus cambios, como en las demás. Una plantilla que no sea válida
se rechaza al guardar. Un estilo que crees en la pestaña Styles se puede elegir aquí después de guardar.

![La pestaña Exports, con la sección HTML abierta](../images/settings-exports.png)

<a id="tags"></a>

### Etiquetas

Una tabla con todas tus etiquetas (las que pones a libros, lorebooks y entradas de lorebook) con el número de objetos con los que está
relacionada cada una. Haz clic en el encabezado de una columna para ordenar por ella. A diferencia de las demás pestañas, esta actúa al instante: no forma parte de los
cambios sin guardar y no tiene nada que guardar.

![La pestaña Tags](../images/settings-tags.png)

| Botón | |
|---|---|
| **Rename** (lápiz) | Pide el nuevo nombre de la etiqueta; todos los objetos conservan la etiqueta con el nuevo nombre. |
| **Delete** (papelera) | Pide confirmación y, después, elimina la etiqueta y la quita de todos los objetos que la tienen. |

Si el nuevo nombre es el de otra etiqueta (los nombres se comparan sin distinguir mayúsculas de minúsculas), al renombrarla las dos etiquetas
pasarían a ser la misma, así que se te pregunta si quieres **fusionarlas**. La fusión pasa a la etiqueta existente todo lo que tenía la etiqueta
renombrada y elimina esta última; un objeto que tenga ambas se queda con la etiqueta existente una sola vez. Si cancelas, no cambia
nada y la etiqueta conserva su nombre anterior.

![Pregunta sobre si fusionar dos etiquetas](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Atajos de teclado

Las teclas de los [atajos del editor de historias](books/story-editor.md#keyboard-shortcuts) (funcionan en el editor
de historias en un ordenador; el [diseño para teléfono](phone.md) no tiene ninguno).
La tabla enumera todas las acciones, también las que aportan las [extensiones](extensions/index.md), con su tecla, además de las teclas de los botones de la ventana [Organise](books/folders.md#organise) de la lista de libros. Cada elemento del menú de ajustes de la historia, del menú de una parte y del menú contextual (clic derecho) de su texto es aquí una acción (la mayoría no tienen tecla hasta que se la asignas), y los menús muestran la tecla junto al elemento.

| Botón | |
|---|---|
| **Record** | Pulsa la nueva combinación de teclas (los modificadores primero o a la vez, p. ej. `Ctrl+Shift+K`); un clic en cualquier otro sitio la cancela. |
| **Reset to default** | Devuelve a la acción su tecla predeterminada. |
| **Clear** | La acción se queda sin tecla. |

Una nota en rojo señala una tecla que comparten dos acciones, una tecla que el navegador se reserva (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` y similares,
que nunca llegan a la página) y `Alt` con una letra (en algunos teclados escribe un carácter, p. ej. en macOS). Una tecla sin
`Ctrl`, `Alt` o `Meta` solo funciona cuando ningún campo de texto tiene el foco. Las teclas se guardan con **Save**, como los demás
ajustes, y se aplican al instante en las historias abiertas.

![Ajustes, atajos de teclado](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Notificaciones

Una notificación de escritorio del navegador cuando un modelo termina, para que puedas salir de la pestaña mientras trabaja. La pestaña tiene una casilla
**Use desktop notifications**, los botones que se describen más abajo y una lista de lo que genera notificaciones:

- **Story generation**, **Annotate with AI**, **Annotate with AI (automatic)**, **Redraft**, **Redraft (automatic)**, **Draft Instructions**,
  **Summary**, **Resummarize all summaries** y **Help assistant**, así como lo que añaden las [extensiones](extensions/index.md), con el nombre de la extensión
  (*Reviewer: generate a review*, *Lore Generator: generate lore*, *Image Generator: generate the image*, *Arc Outline: generate chapters*...).
  Las entradas de *Manga Generator* marcadas como *(automatic)* corresponden a su modo continuo.
- Las entradas marcadas como *(automatic)* son las ejecuciones que el libro inicia por sí solo: la [anotación automática](books/story-editor.md) después de una generación
  y la reescritura que la sigue. Se eligen aparte del cuadro de diálogo que abres tú: con **Annotate with AI** marcada y
  **Annotate with AI (automatic)** sin marcar, la anotación automática es silenciosa; si solo está marcada la entrada automática, solo notifica la
  anotación automática.
- Una ejecución que termina con un error también genera una notificación (*… failed*); una que detienes tú, no.

La casilla activa las notificaciones para tu cuenta y habilita dos botones. **Register this browser** pide el permiso al navegador
(a partir de ese clic); la línea bajo los botones indica lo que dice este navegador: permitidas, bloqueadas (permítelas en la configuración del sitio
del navegador) o todavía sin preguntar. El permiso pertenece al navegador, no a tu cuenta: cada navegador o dispositivo en el que quieras
notificaciones se tiene que registrar una vez; la casilla y la lista son las mismas en todas partes. **Send a test notification** muestra una al
instante, incluso mientras la página está en primer plano.

El campo **Filter** acota la lista por nombre; **Check shown** y **Uncheck shown** actúan sobre las entradas que muestra y dejan las demás como
están. Una notificación solo se muestra mientras no estás mirando la página (estás en otra pestaña, o la ventana no está en primer plano); al hacer clic en ella
vuelves a la página.

Las notificaciones necesitan una dirección `https://` o `localhost`: en una dirección `http://` sin más de un servidor de tu red, el navegador no las
ofrece, y la pestaña lo indica. Una pestaña que el navegador ha puesto en suspensión (normalmente en un teléfono) tampoco puede mostrarlas. La pestaña se guarda con el
**Save** de los ajustes, como las demás.

<a id="phrase-watch-list"></a>

### Lista de frases vigiladas

Tu [lista de frases vigiladas](books/annotations.md#watching-for-phrases), que usan todos los libros (las carpetas y los libros añaden las suyas), y las
**plantillas de anotación** entre las que eligen sus entradas y las entradas de las carpetas y los libros: lo que dice la nota de una frase encontrada,
su tipo y si se le da al modelo. Se guarda con el **Save** de los ajustes, como las demás pestañas.

![La lista de frases vigiladas en los ajustes](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Claves de API

Son claves para programas y scripts que usan Marginalia a través de su API HTTP (`/api/v1`): un programa envía la clave en la cabecera
`Authorization: Bearer <key>` y puede hacer lo mismo que tú, en tus libros. Solo están disponibles para los administradores y los usuarios con el permiso
[*API access*](administration/permissions.md), o para todo el mundo cuando el administrador ha abierto la API a todos los usuarios; si no lo tienes, la pestaña
lo indica. El administrador también puede desactivar las claves de API (**Admin → API access**); en ese caso, la pestaña lo indica.

![La pestaña de claves de API](../images/settings-api-keys.png)

![Una clave nueva, que se muestra una sola vez](../images/api-key-created.png)

**New API key** te pide un **Name** (qué usa la clave, para que sepas cuál revocar), el **Access** y cuándo
caduca, en **Expires** (al cabo de un número de días, o nunca si se deja vacío). El acceso puede ser cualquier combinación de:

| Acceso | |
|---|---|
| **Read** | Tus libros y carpetas, y los comandos que solo leen. |
| **Write** | Todos los comandos, también los que modifican o eliminan; incluye *Read*. |
| **Update the installation** | Solo para administradores: la [actualización](administration/updates.md) de la instalación (su estado, su registro y cómo iniciarla). |
| **Manage the extensions** | Solo para administradores: instalar, actualizar, detener y eliminar [extensiones](administration/extensions.md). |

Todas las claves pueden leer la versión de Marginalia. Da a cada clave solo lo que su programa necesite: un script que instala plugins solo necesita
*Manage the extensions*, y una clave así no puede tocar tus libros. La actualización y las extensiones dejan de funcionar para una clave cuando su propietario deja de ser administrador; el resto de
sus accesos se mantiene.

La clave se muestra una sola vez, justo después de crearla: cópiala en ese momento, porque Marginalia solo guarda una huella de ella y no puede volver a mostrarla. La
lista muestra tus claves con el comienzo de cada una, cuándo se creó, cuándo caduca y cuándo se usó por última vez; el botón de la papelera
**revoca** una clave, y los programas que la usan pierden el acceso de inmediato. El botón del lápiz **edita** una clave: su nombre, su acceso y
los días que faltan para que caduque (vacío: nunca; los días restantes aparecen ya rellenados, y una clave que ha caducado conserva su caducidad a menos que introduzcas
un nuevo número de días). La clave en sí no cambia, así que los programas que la usan continúan con el nuevo acceso. Una clave también deja de funcionar cuando
caduca y cuando un administrador retira el permiso. Las claves se guardan en el momento de crearlas, editarlas o revocarlas, no con el botón
**Save** de los ajustes.

<a id="devices"></a>

#### Dispositivos

Cuando el administrador ofrece el **inicio de sesión de dispositivos** (**Admin → API access**), un programa o un dispositivo puede iniciar sesión sin una clave:

1. Muestra un código como `WDJB-MJHT` y un enlace a este Marginalia.
2. Abre el enlace (inicia sesión primero si se te pide), o pulsa **Connect a device** en esta pestaña y escribe el código.
3. Comprueba el nombre del dispositivo y pulsa **Approve** (o **Deny**).

**Pair a device** muestra en su lugar un código QR: un dispositivo con cámara lo escanea y queda aprobado automáticamente, sin tener que escribir ningún código. Mantén la
ventana abierta hasta que indique que el dispositivo está conectado. Si la dirección que aparece es `localhost`, cámbiala por aquella a la que pueda llegar el dispositivo
(la dirección de este ordenador en tu red, o la dirección pública del servidor). El código funciona una sola vez, y solo mientras la ventana está abierta.

![Emparejar un dispositivo: la dirección a la que llega el dispositivo y el código QR que hay que escanear](../images/api-pair-device.png)

Un dispositivo puede leer y escribir, pero nunca actualizar la instalación ni gestionar las extensiones. Aparece en la lista junto a tus claves y se revoca de la
misma manera; mantiene la sesión iniciada (renueva sus tokens por sí solo) hasta que lo revoques, hasta que el administrador desactive el inicio de sesión de dispositivos o hasta que
pase sin usarse el tiempo que haya fijado el administrador.

**La página de la API**: abre `/api/v1/` de tu Marginalia en un navegador (por ejemplo, `https://marginalia.example.org/api/v1/`) para ver todas las
llamadas, sus argumentos y sus respuestas. Pega una clave en **API key**, en la parte superior: la página mostrará entonces también todos los comandos que esa clave puede
ejecutar, cada uno con sus argumentos, y **Try it out** → **Execute** envía la llamada con esa clave y muestra la respuesta. Las llamadas son
reales: un comando modifica tu libro, y una actualización reinicia el servidor. La página conserva la clave solo mientras la pestaña está abierta, y nunca en el disco.

La lista de tus libros indica la [carpeta](books/folders.md) en la que está cada libro (su nombre y su ruta), y la lista de tus carpetas
muestra cómo están anidadas y qué libros contiene cada una. Un libro que tenga marcada la opción **Only in the extended API** en su
[pestaña About](books/managing-books.md#the-about-tab) queda fuera de ambas listas, a menos que el programa pida todos los libros (`?all`); aun así, un
programa puede trabajar con él mediante su uuid.

Para los desarrolladores, las llamadas se describen en el [manual para desarrolladores](../developer/api.md).

<a id="extension-settings"></a>

### Ajustes de extensiones

Son los ajustes de las [extensiones](extensions/index.md) instaladas, con una sección por extensión (por ejemplo, *Reviewer Settings*
y *SideQuery Settings*). Se guardan con el mismo botón **Save**. La pestaña está vacía cuando no hay instalada ninguna extensión que tenga
ajustes.

![La pestaña Extension Settings con los ajustes de Lore Generator](../images/settings-extensions.png)
