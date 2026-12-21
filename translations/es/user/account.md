---
label: Cuenta y ajustes
order: 920
icon: person
---

# Cuenta y ajustes

Todo lo que creas en Marginalia pertenece a tu cuenta: libros, lorebooks, etiquetas, proveedores de inferencia, protocolos
y ajustes. Los demás usuarios no los ven (salvo los libros que [publiques](books/publishing.md)), y tú no ves los suyos.

<a id="your-account"></a>

## Tu cuenta

Los botones de la parte inferior del espacio de trabajo:

| Botón | |
|---|---|
| **Idioma** | El idioma de la interfaz de usuario, consulta [Idioma](#language). |
| botón de sol / luna | Junto al idioma: alterna entre el tema oscuro y el claro, consulta [Tema](#theme). |
| **Cambiar la contraseña** | Cambia tu contraseña, nombre de usuario y nombre completo, consulta más abajo. |
| **Cerrar sesión** | Cierra tu sesión en este dispositivo. |
| **Administración** | Solo para administradores, consulta [Administración](administration/index.md). |

<a id="changing-the-password"></a>

### Cambiar la contraseña

**Cambiar la contraseña** abre un cuadro de diálogo con tu **Nombre de usuario**, **Nombre completo**, **Contraseña actual**, **Contraseña** y
**Repetir la contraseña**:

- introduce tu **contraseña actual** para cualquier cambio (déjala vacía si tu cuenta no tiene contraseña);
- para cambiar la contraseña, introduce la nueva en los dos campos de contraseña;
- deja vacíos los dos campos de contraseña para cambiar solo el nombre y conservar la contraseña;
- marca **Log out everywhere else (other browsers and all saved logins)** para cerrar la sesión de tu cuenta en todos los demás dispositivos
  sin cambiar la contraseña, consulta más abajo;
- el nombre de usuario no puede estar en uso en otra cuenta, tampoco con otras mayúsculas, y no puede contener
  `/ \ : * ? " < > |`, empezar o terminar con un punto, ni terminar en `-deleted`. Al cambiarlo, tus archivos se mueven con él y se cierra
  la sesión de tu cuenta en tus otros dispositivos.

Haz clic en **Aceptar** para guardar. Si la contraseña actual es incorrecta, no se guarda nada.

Cambiar la contraseña anula todas las sesiones guardadas (*Mantener la sesión iniciada*), en todos los dispositivos, incluido este: en ellos habrá que
volver a iniciar sesión con la nueva contraseña. Las demás sesiones que tengas abiertas en este momento (un navegador en otro dispositivo que todavía muestre
el espacio de trabajo) también se cierran; solo continúa aquella en la que estás trabajando. Si has perdido un dispositivo o se ha filtrado tu contraseña,
al cambiarla se cierra la sesión en ese dispositivo.

**Log out everywhere else** hace lo mismo sin una contraseña nueva: se olvidan todas las sesiones guardadas de tu cuenta y se
cierran todas las demás sesiones abiertas. Úsalo cuando hayas dejado la sesión iniciada en algún sitio, por ejemplo en un ordenador que
no es tuyo. Necesita tu contraseña actual, como cualquier otro cambio de este cuadro de diálogo. La sesión en la que estás se mantiene, pero
también se olvida su inicio de sesión guardado, así que este navegador te pedirá la contraseña la próxima vez.

Una generación iniciada por una sesión que se ha cerrado (también al cerrar sesión tú) se detiene con ella; los agentes siguen trabajando y encontrarás
sus resultados cuando vuelvas.

<a id="language"></a>

### Idioma

El selector **Idioma**, encima de los botones, cambia la interfaz de usuario a otro idioma. La elección se guarda en
tu cuenta: la página se recarga con el nuevo idioma, igual que cualquier otra página que tengas abierta (también en otro
dispositivo), y se vuelve a usar la próxima vez que inicies sesión. La pantalla de inicio de sesión aparece en el idioma que pide tu navegador, cuando la
aplicación lo tiene (en caso contrario, en el idioma predeterminado); mientras no elijas un idioma, la aplicación sigue en ese mismo también después
de iniciar sesión.

La lista contiene solo los idiomas instalados. Marginalia incluye inglés, japonés, francés, español, alemán, coreano e italiano; un administrador
puede añadir más cargando una [extensión](extensions/index.md), por ejemplo la
[localización al chino](extensions/chinese-localization.md). Los textos que un idioma no traduce se muestran en inglés. Las extensiones incluidas traen sus propios textos en japonés, chino, francés, español, alemán, coreano e italiano (los chinos se muestran cuando está cargada la localización al chino).
Las fechas se escriben a la manera de cada idioma. Tus libros y sus textos no se traducen, solo la interfaz.

![El selector de idioma](../images/language-selector.png)

![El espacio de trabajo en japonés](../images/ui-japanese.png)

<a id="theme"></a>

### Tema

El botón que está junto al selector **Idioma** cambia la interfaz de usuario entre el tema oscuro (el predeterminado) y el
claro. La elección se guarda en tu cuenta y se vuelve a usar la próxima vez que inicies sesión, en cualquier dispositivo; una página que
ya esté abierta en otra pestaña cambia al recargarla. Los gráficos y el mapa de relaciones toman los colores del tema
en el momento en que se abren.

![El espacio de trabajo con el tema claro](../images/theme-light.png)

<a id="logging-in"></a>

### Iniciar sesión

**Mantener la sesión iniciada**, en la pantalla de inicio de sesión, mantiene tu sesión abierta en este dispositivo durante 30 días (en un servidor necesita HTTPS, consulta
[Servidor (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Cerrar sesión** la termina.

Una cuenta puede tener la contraseña vacía; en ese caso inicias sesión solo con el nombre de usuario. Si un administrador ha borrado tu
contraseña olvidada, inicia sesión de este modo y establece enseguida una nueva con **Cambiar la contraseña**. Esto resulta práctico para la aplicación de escritorio en
tu propio ordenador, pero no lo hagas nunca en un servidor al que otras personas puedan acceder.

<a id="settings"></a>

## Ajustes

La pestaña **Ajustes** contiene tus valores predeterminados para todos tus libros.

![La pestaña Ajustes](../images/settings-defaults.png)

Arriba hay tres botones:

- **Importar copia de seguridad como libro nuevo**: crea un libro a partir de un archivo de copia de seguridad, consulta
  [Copias de seguridad de libros](books/backups.md#importing-a-backup-as-a-new-book);
- **Descartar los cambios**: desecha los cambios sin guardar y vuelve a cargar los ajustes guardados;
- **Guardar**: guarda los ajustes.

!!!info Cambios sin guardar
Los ajustes no se guardan automáticamente. En cuanto cambias un campo (también los ajustes de las extensiones), arriba aparece *Unsaved changes*
y las demás pestañas, **Administración** y **Cerrar sesión** quedan bloqueadas. Haz clic en **Guardar** o en **Descartar los cambios** para
desbloquearlas.
!!!

<a id="general-settings"></a>

### Ajustes generales

| Campo | |
|---|---|
| **Modelo predeterminado** | El [proveedor de inferencia](inference-providers.md) con el que empiezan los libros nuevos. |
| **Protocolo predeterminado** | El [protocolo](protocols.md) con el que empiezan los libros nuevos. |
| **Modelo predeterminado para anotar**, **Protocolo predeterminado para anotar** | El modelo que [anota una parte](books/annotations.md#letting-a-model-annotate) cuando no eliges otro para la ejecución. Si está vacío, es el modelo del libro. |
| **Estrategia de copia de seguridad** | [Copias de seguridad automáticas de los libros](books/backups.md#automatic-backups) para los que no tienen una estrategia propia: *Sin copias de seguridad*, *Tras N mensajes* o *Tras N minutos*, con el número al lado. |
| **Versiones conservadas por parte** | Cuántas versiones anteriores del texto de una parte guarda el [historial](books/version-history.md#how-many-versions-are-kept) en todos tus libros, salvo que una carpeta, un libro o el administrador lo limiten más. Vacío no pone ningún límite aquí; **0** no guarda historial. |
| **Partes cargadas a la vez en la historia** | Cuántas partes de un libro mantienen cargadas la [historia](books/story-editor.md) y el [visor](books/publishing.md). La historia empieza por las últimas partes; el visor, por donde dejaste de leer (o por las primeras partes). Las partes anteriores y posteriores se cargan a medida que te desplazas, y las que quedan lejos se descargan de nuevo. Vacío carga todas las partes a la vez. |
| **Minutos que espera una ejecución en pausa** | Cuánto tiempo espera antes de su siguiente paso una ejecución que has puesto en pausa en el [panel de las ejecuciones](books/story-editor.md#the-panel-of-the-runs) ([lo que sigue a una parte generada](books/story-editor.md#what-follows-a-generated-part), el **Escribir automáticamente** del planificador) si no pulsas **Reanudar**. 15 de forma predeterminada; **0** espera hasta que la reanudes. |
| **Objetivo diario: palabras escritas**, **Objetivo diario: minutos de edición** | El objetivo de un día para el calendario de las [estadísticas de escritura](books/statistics.md#the-daily-goal): las palabras que escribes tú y los minutos que editas, en el conjunto de tus libros. Vacío significa que no hay objetivo. |
| **Registrar las estadísticas de escritura**, **Keep statistics for (months)** | Si se cuentan tus [estadísticas de escritura](books/statistics.md#privacy-clearing-not-recording-keeping-less) y cuántos meses se conservan (vacío o 0: todos). Un administrador puede desactivar el registro para todos y fijar un plazo más corto. |

*Modelo predeterminado* y *Protocolo predeterminado* solo se usan al crear un libro; cambiarlos no modifica los libros
existentes. La extensión [Lore Generator](extensions/lore-generator.md) no tiene libro y genera con ellos. La estrategia de copia de seguridad se aplica a todos los libros que no tengan un *Ajuste propio de cada manuscrito*, a partir de su siguiente parte generada.
<a id="templates"></a>

### Plantillas

Los valores predeterminados de los [prompts del libro](books/prompts.md):

| Campo | |
|---|---|
| **Idioma de los prompts** | El idioma de los prompts integrados: inglés (el predeterminado), japonés, francés, español, alemán, italiano, coreano o chino cuando está cargada la [localización al chino](extensions/chinese-localization.md). Consulta [Idioma de los prompts](#prompt-language) más abajo. |
| **Plantilla principal** | El armazón del prompt; consulta [Plantilla principal](books/prompts.md#master-template). |
| **Punto de vista (POV)**, **Tiempo verbal** | La voz narrativa y el tiempo verbal. |
| **Estilo** | Las pautas de estilo y tono. |
| **Prompt de usuario predeterminado** | La petición para cada parte; consulta [Prompt de usuario](books/prompts.md#user-prompt). |
| **Prompt de resumen predeterminado** | La petición de un [resumen](books/summaries.md#the-summary-prompt). |
| **Prompt de metarresumen predeterminado** | La petición de un [metarresumen](books/summaries.md#the-meta-summary-prompt), que combina varios resúmenes. |
| **Prompt del sistema de reescritura**, **Prompt de reescritura** | El mensaje de sistema y el último mensaje de una [reescritura](books/story-editor.md#redrafting-a-part) de una parte; consulta [Prompt de reescritura](books/prompts.md#redraft-prompt). |
| **Prompt del sistema de anotación**, **Prompt de anotación** | El mensaje de sistema y el último mensaje de la petición para que un modelo [anote](books/annotations.md#letting-a-model-annotate) una parte; consulta [Prompt de anotación](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Lo que busca el modelo cuando anota, para los libros y carpetas que no definen nada; consulta [Prompt de anotación](books/prompts.md#annotate-prompt). |
| **Prompt de suplantación** | La petición para que un modelo [redacte las instrucciones](books/story-editor.md#drafting-the-instructions) del siguiente turno en tu lugar; consulta [Prompt de suplantación](books/prompts.md#impersonate-prompt). |
| **Prompt de compactación de los agentes** | Solo para los usuarios que pueden usar [agentes](agents.md). Lo que se pide a tus agentes cuando les aplicas [`/compact`](agents.md#running-a-command-yourself), si su propio prompt de compactación está vacío; si aquí está vacío, se usa el que haya definido tu administrador y, si no, el integrado. |
| **Instrucciones de los agentes (agents.md)** | Solo para los usuarios que pueden usar [agentes](agents.md). Tus instrucciones para los agentes que no tienen unas propias, añadidas a su prompt en cada ejecución. Si está vacío, no hay ninguna. |
| **Mensaje a una URL cuando un agente te necesita**, **Formato del mensaje**, **También cuando la aplicación está abierta**, **Enviar un mensaje de prueba** | Solo para los usuarios con el permiso [*Notificaciones*](administration/permissions.md) (y no solo para quienes usan [agentes](agents.md)), en la pestaña *General*, y solo si tu administrador lo permite. Adónde enviar un mensaje breve cuando un agente pregunta algo, te espera, termina o falla y tienes la aplicación cerrada: consulta [Cuando no estás](agents.md#when-you-are-not-there). |
| **Prompt del sistema de los agentes** | Solo para los usuarios que pueden usar [agentes](agents.md). Lo que se indica a tus agentes que son cuando su propio prompt del sistema está vacío; si aquí está vacío, se usa el que haya definido tu administrador y, si no, el integrado. Es texto sin formato, no una plantilla. |

![La pestaña Plantillas](../images/settings-templates.png)

Más abajo, para un usuario que puede usar agentes, están los prompts de los agentes:

![Los prompts de los agentes en la pestaña Plantillas](../images/settings-templates-agents.png)

Cada campo muestra en gris el valor predeterminado integrado mientras está vacío, y tiene la ventana emergente de ayuda con
**Insertar la plantilla predeterminada** y las [variables y macros](templates/index.md) disponibles.

<a id="prompt-language"></a>

#### Idioma de los prompts

**Idioma de los prompts** elige el idioma de los prompts integrados: lo que representa un campo vacío (el texto en gris cambia
en cuanto eliges otro idioma) y, por tanto, lo que se envía al modelo para la generación, los resúmenes, la reescritura, las anotaciones
y la suplantación. Los prompts de los plugins que tienen los suyos (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) y los de los agentes también lo siguen.
Es independiente del idioma de la interfaz: puedes usar la aplicación en inglés y enviar prompts en japonés.
Un modelo sigue mejor las instrucciones en el idioma de la historia, así que elige aquel en el que están escritos tus libros. Solo cambian los
prompts integrados: un prompt que hayas escrito tú, aquí o en un libro o una carpeta, se queda como está. Un [agente](agents.md)
lee sus prompts y avisos en su propio idioma (*Idioma* en los ajustes del agente), no en este.

Estos valores predeterminados se aplican a **todos los libros cuyo campo propio está vacío**, de inmediato, no solo a los libros nuevos. Un libro que
define su propio valor en su pestaña *Prompts* lo conserva. Así que:

- define aquí lo que comparten todos tus libros;
- define en la pestaña *Prompts* de un libro lo que es particular de ese libro;
- vacía el campo de un libro para que vuelva a usar el valor predeterminado de *Ajustes*.

<a id="styles"></a>

### Estilos

Los estilos de texto de tus libros: el aspecto del texto de las partes en la historia y en el lector. La pestaña muestra los estilos **Normal**
y **Libro**, que vienen con la aplicación y no se pueden cambiar (están marcados como *integrado*), y los tuyos propios.
Selecciona un estilo para editarlo a la derecha; los botones situados bajo la lista son:

- **Duplicar** - crea un estilo propio a partir del seleccionado (también de uno integrado: así se empieza), con el nombre
  *... (copy)*, que luego puedes renombrar y cambiar;
- **Eliminar** - elimina un estilo tuyo; un estilo integrado no se puede eliminar;
- **Establecer como predeterminado** - convierte el estilo en el que usan los libros salvo que [elijan otro](books/story-editor.md#text-styles) en el
  menú de ajustes de la historia. El estilo predeterminado está marcado como *predeterminado* en la lista.
- **Exportar** e **Importar** - guardan el estilo seleccionado como un archivo `.style.json` y añaden los estilos de un archivo así a los tuyos (no se almacenan
  hasta que guardas los ajustes). Consulta [Compartir un estilo](books/styling-guide.md#share-a-style-export-and-import).

La [guía de estilos](books/styling-guide.md) repasa todas las opciones y tiene un estilo de ejemplo para descargar.

![La pestaña Estilos, con el estilo de terror de la guía de estilos seleccionado](../images/settings-styles.png)

Para un estilo propio, el formulario de la derecha tiene un **Nombre**, la casilla **Para exportaciones (no se ofrece para los libros)** y dos pestañas. Un estilo es
para libros o para exportaciones: un estilo para exportaciones se ofrece en el [diálogo de exportación](books/export.md#print-styles) (la aplicación trae
cuatro, las apariencias de las exportaciones a HTML, EPUB, PDF y Word) y no puede ser el estilo predeterminado de los libros, y un estilo para libros no se ofrece
en el diálogo de exportación. La lista los marca con *(export)*.

- **Opciones** - por grupos: *Texto* (fuente, tamaño, altura de línea, espaciado entre letras y entre palabras, color, alineación, división de palabras, el espacio
  entre párrafos, la **sangría de primera línea** de los párrafos y una **letra capital** tras los títulos), *Página* (el ancho de la
  columna de texto, centrada, y el **color de fondo**, que rellena toda el área detrás del texto), *Énfasis, enlaces y código* (los colores del texto en cursiva y en negrita y de los enlaces, y la
  fuente del código), *Citas*, *Títulos* (fuente, tamaño del primer nivel, color, alineación, versalitas) y el símbolo y
  el color del *Cambio de escena* (`---`). Cada casilla admite cualquier valor CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); una casilla vacía
  mantiene el aspecto de la aplicación. Las casillas de fuente ofrecen combinaciones de fuentes habituales y admiten las tuyas.
- **CSS personalizado** - CSS tuyo, añadido después de las opciones y aplicado dentro del estilo, de modo que una regla que escribas solo afecta al
  texto con este estilo: `.chat-message-markdown p { text-indent: 1.5em !important; }` sangra los párrafos, y las declaraciones sueltas
  (`font-size: 1.2rem;`) se aplican a todo el texto. Debajo, **CSS generado** muestra la hoja de estilos que producen las opciones (solo lectura).
  Las llaves `{ }` deben estar emparejadas; si no, el estilo no se guarda.

![La pestaña CSS personalizado de un estilo](../images/settings-styles-css.png)

Debajo del formulario, la **Vista previa** muestra un texto de ejemplo con el estilo y refleja cada cambio a medida que escribes.

Como las demás pestañas, la pestaña Estilos se guarda con el **Guardar** de los ajustes, y **Descartar los cambios** también desecha sus
cambios: duplicar, editar, eliminar y establecer el predeterminado solo modifican la copia de trabajo, y *Unsaved changes* (y
el candado) aparece en cuanto haces cualquiera de estas cosas. Al guardar, se rechaza un estilo sin nombre o un CSS personalizado cuyas llaves no estén
emparejadas.
<a id="exports"></a>

### Exportaciones

Con qué se exporta cada formato de archivo: la pestaña tiene una sección para cada formato que tiene algo que configurar (**Texto sin formato**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown con front matter**, **Bóveda de Obsidian**; haz clic en su nombre para abrirla).

- **Estilo de impresión** (HTML, Word, PDF y EPUB, los formatos con fuentes y colores): el estilo que el [cuadro de diálogo de exportación](books/export.md) preselecciona
  para el formato. Al principio es la apariencia que la aplicación trae para el formato (**Página HTML**, **Libro en PDF**...); la lista contiene los
  [estilos para exportaciones](#styles), los integrados y los tuyos. Elige otro para exportar siempre ese formato con él, hasta que cambies la
  elección en el cuadro de diálogo para una exportación concreta.
- **Front matter** (Markdown con front matter y la bóveda de Obsidian): el bloque YAML con el que empieza el archivo, con `{{title}}`, `{{author}}`,
  `{{language}}` y `{{exportDate}}`. Si está vacío, se usa el bloque predeterminado.
- **Portada** (todos los formatos salvo los destinados a otras herramientas; la bóveda de Obsidian la tiene en la nota del libro): la plantilla de la portada, una plantilla Handlebars que escribe Markdown, con `{{title}}` y
  `{{author}}` (el icono de información del campo las enumera). Si está vacía, se usa la predeterminada: el título como encabezado y el autor en cursiva debajo.
  **Fill default**, en la ventana emergente de información, te permite partir de la predeterminada.
- **Declaración de autoría** (todos los formatos salvo el chat de SillyTavern): el texto que la casilla *Incluir la declaración de autoría* de la exportación
  añade al final: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` y `{{models}}` (los modelos separados por comas; vacío cuando no hay ninguno). Si está vacío, se usa el texto predeterminado.

Estas son tus versiones: un libro o una carpeta pueden tener las suyas, consulta [Plantilla de la portada](books/export.md#title-page-template). La pestaña se guarda con el **Guardar** de los ajustes y **Descartar los cambios** descarta sus cambios, como las demás. Una plantilla que no sea válida
se rechaza al guardar. Un estilo que crees en la pestaña Styles se puede elegir aquí después de guardar.

![La pestaña Exports, con la sección HTML abierta](../images/settings-exports.png)

<a id="tags"></a>

### Etiquetas

Una tabla con todas tus etiquetas (las que das a los libros, los lorebooks y las entradas de los lorebooks) con el número de objetos con los que está
relacionada cada etiqueta. Haz clic en el encabezado de una columna para ordenar por ella. A diferencia de las demás pestañas, actúa al instante: no forma parte de los
cambios sin guardar y no tiene nada que guardar.

![La pestaña Tags](../images/settings-tags.png)

| Botón | |
|---|---|
| **Cambiar nombre** (lápiz) | Pide el nuevo nombre de la etiqueta; todos los objetos conservan la etiqueta con el nuevo nombre. |
| **Eliminar** (papelera) | Pide confirmación; después elimina la etiqueta y la quita de todos los objetos que la tienen. |

Si el nuevo nombre es el de otra etiqueta (los nombres se comparan sin distinguir mayúsculas de minúsculas), el cambio de nombre haría que las dos etiquetas fueran la
misma, así que se te pregunta si quieres **fusionarlas**. La fusión pasa todo lo etiquetado con la etiqueta renombrada a la etiqueta
existente y elimina la renombrada; un objeto que tenga ambas acaba con la etiqueta existente una sola vez. Si cancelas, no cambia
nada y la etiqueta conserva su nombre anterior.

![Pregunta sobre si fusionar dos etiquetas](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Atajos de teclado

Las teclas de los [atajos del editor de historias](books/story-editor.md#keyboard-shortcuts) (funcionan en el editor
de historias en un ordenador; la [disposición para teléfono](phone.md) no tiene ninguno).
La tabla enumera todas las acciones, también las que aportan las [extensiones](extensions/index.md), con su tecla, y las teclas de los botones de la ventana [Organise](books/folders.md#organise) de la lista de libros. Cada elemento del menú de ajustes de la historia, del menú de un fragmento y del menú contextual de su texto es aquí una acción (la mayoría no tienen tecla hasta que les asignas una), y los menús muestran la tecla junto al elemento.

| Botón | |
|---|---|
| **Grabar** | Pulsa la nueva combinación de teclas (los modificadores primero o a la vez, p. ej. `Ctrl+Shift+K`); un clic en cualquier otro sitio cancela. |
| **Restablecer el valor predeterminado** | Devuelve a la acción su tecla predeterminada. |
| **Vaciar** | La acción se queda sin tecla. |

Una nota en rojo señala una tecla que comparten dos acciones, una tecla que el navegador se reserva (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` y similares,
la página nunca las recibe) y `Alt` con una letra (escribe un carácter en algunos teclados, p. ej. en macOS). Una tecla sin
`Ctrl`, `Alt` ni `Meta` solo funciona cuando ningún campo de texto tiene el foco. Las teclas se guardan con **Guardar**, como los demás
ajustes, y se aplican de inmediato en las historias abiertas.

![Ajustes, Keyboard shortcuts](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Notificaciones

Una notificación de escritorio del navegador cuando un modelo ha terminado, para que puedas salir de la pestaña mientras trabaja. La pestaña tiene una casilla
**Usar notificaciones de escritorio**, los botones que se describen más abajo y una lista de lo que genera notificaciones:

- **Generación de la historia**, **Anotar con IA**, **Annotate with AI (automatic)**, **Reescribir**, **Redraft (automatic)**, **Redactar instrucciones**,
  **Resumen**, **Volver a resumir todos los resúmenes** y **Asistente de ayuda**, además de lo que añaden las [extensiones](extensions/index.md), con el nombre de la extensión
  (*Revisor: generar una revisión*, *Generador de lore: generar lore*, *Generador de imágenes: generar la imagen*, *Esquema de arcos: generar capítulos*...).
  Las entradas de *Generador de manga* marcadas como *(automatic)* son su modo continuo.
- Las entradas marcadas como *(automatic)* son las ejecuciones que el libro inicia por sí solo: la [anotación automática](books/story-editor.md) después de una generación
  y la reescritura que le sigue. Se eligen aparte del cuadro de diálogo que abres tú: con **Anotar con IA** marcada y
  **Annotate with AI (automatic)** sin marcar, la anotación automática es silenciosa; con solo la entrada automática marcada, solo notifica la anotación
  automática.
- Una ejecución que termina con un error también notifica (*… failed*); una que detienes tú, no.

La casilla activa las notificaciones para tu cuenta y habilita dos botones. **Registrar este navegador** pide permiso al navegador
(a partir de ese clic); la línea situada bajo los botones indica lo que dice este navegador: permitidas, bloqueadas (permítelas en la configuración del sitio
del navegador) o todavía sin preguntar. El permiso pertenece al navegador, no a tu cuenta: cada navegador o dispositivo en el que quieras
recibir notificaciones tiene que registrarse una vez; la casilla y la lista son las mismas en todas partes. **Enviar una notificación de prueba** muestra una al
instante, incluso mientras la página está en primer plano.

El campo **Filtro** reduce la lista por nombre; **Marcar las mostradas** y **Desmarcar las mostradas** actúan sobre las entradas que muestra y dejan las demás como
están. Una notificación solo se muestra mientras no estás mirando la página (estás en otra pestaña o la ventana no está en primer plano); al hacer clic en ella,
vuelves a la página.

Las notificaciones necesitan una dirección `https://` o `localhost`: en una dirección `http://` sin más de un servidor de tu red, el navegador no las
ofrece, y la pestaña lo indica. Una pestaña que el navegador ha suspendido (normalmente en un teléfono) tampoco puede mostrarlas. La pestaña se guarda con el
**Guardar** de los ajustes, como las demás.

<a id="phrase-watch-list"></a>

### Lista de frases vigiladas

Tu [lista de frases vigiladas](books/annotations.md#watching-for-phrases), que usan todos los libros (las carpetas y los libros añaden las suyas), y las
**plantillas de anotación** entre las que eligen sus entradas y las de las carpetas y los libros: lo que dice la nota de una frase encontrada,
su tipo y si se le proporciona al modelo. Se guarda con el **Guardar** de los ajustes, como las demás pestañas.

![La lista de frases vigiladas en los ajustes](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Claves de API

Claves para programas y scripts que usan Marginalia a través de su API HTTP (`/api/v1`): un programa envía la clave en la cabecera
`Authorization: Bearer <key>` y hace lo que tú podrías hacer, en tus libros. Solo para administradores y usuarios con el permiso
[*Acceso a la API*](administration/permissions.md), o para todo el mundo cuando el administrador ha abierto la API a todos los usuarios; sin él, la pestaña
lo indica. El administrador también puede desactivar las claves de API (**Admin → Acceso a la API**); entonces la pestaña lo indica.

![La pestaña de claves de API](../images/settings-api-keys.png)

![Una clave nueva, que se muestra una sola vez](../images/api-key-created.png)

**Nueva clave de API** pide un **Nombre** (qué es lo que usa la clave, para que sepas cuál revocar), el **Acceso** y cuándo
**Caduca** (al cabo de un número de días, o nunca si se deja vacío). El acceso es cualquier combinación de:

| Acceso | |
|---|---|
| **Leer** | Tus libros y carpetas, y los comandos que solo leen. |
| **Write** | Todos los comandos, incluidos los que modifican o eliminan; incluye *Leer*. |
| **Actualizar la instalación** | Solo para administradores: la [actualización](administration/updates.md) de la instalación (su estado, su registro, su puesta en marcha). |
| **Gestionar las extensiones** | Solo para administradores: instalar, actualizar, detener y quitar [extensiones](administration/extensions.md). |

Todas las claves pueden leer la versión de Marginalia. Da a cada clave solo lo que su programa necesite: un script que instala plugins solo necesita
*Gestionar las extensiones*, y una clave así no puede tocar tus libros. La actualización y las extensiones dejan de funcionar para una clave cuando su propietario deja de ser administrador; el resto
de su acceso se mantiene.

La clave se muestra una sola vez, justo después de crearla: cópiala en ese momento, porque Marginalia solo guarda una huella de ella y no puede volver a mostrarla. La
lista muestra tus claves con el comienzo de cada una, cuándo se creó, cuándo caduca y cuándo se usó por última vez; el botón de la papelera
**revoca** una clave, y los programas que la usan pierden el acceso al instante. El botón del lápiz **edita** una clave: su nombre, su acceso y
los días que faltan para que caduque (vacío: nunca; los días restantes aparecen ya rellenados, y una clave caducada conserva su caducidad a menos que introduzcas
nuevos días). La clave en sí no cambia, así que los programas que la usan siguen funcionando con el nuevo acceso. Una clave también deja de funcionar cuando
caduca y cuando un administrador retira el permiso. Las claves se guardan cuando las creas, las editas o las revocas, no con el
botón **Guardar** de los ajustes.

<a id="devices"></a>

#### Dispositivos

Cuando el administrador ofrece el **inicio de sesión de dispositivos** (**Admin → Acceso a la API**), un programa o un dispositivo puede iniciar sesión sin clave:

1. Muestra un código como `WDJB-MJHT` y un enlace a este Marginalia.
2. Abre el enlace (inicia sesión primero si se te pide), o pulsa **Conectar un dispositivo** en esta pestaña y escribe el código.
3. Comprueba el nombre del dispositivo y pulsa **Aprobar** (o **Denegar**).

**Emparejar un dispositivo** muestra en su lugar un código QR: un dispositivo con cámara lo escanea y queda aprobado automáticamente, sin ningún código que escribir. Mantén la
ventana abierta hasta que indique que el dispositivo está conectado. Si la dirección que contiene es `localhost`, cámbiala por la que el dispositivo puede alcanzar
(la dirección de este ordenador en tu red, o la pública del servidor). El código funciona una sola vez, y solo mientras la ventana está abierta.

![Emparejar un dispositivo: la dirección que el dispositivo puede alcanzar y el código QR que hay que escanear](../images/api-pair-device.png)

Un dispositivo lee y escribe, pero nunca actualiza la instalación ni gestiona las extensiones. Aparece en la lista junto a tus claves y se revoca de la
misma manera; mantiene la sesión iniciada (renueva sus tokens por sí solo) hasta que lo revoques, el administrador desactive el inicio de sesión de dispositivos o
pase sin usarse el tiempo que el administrador haya fijado.

**La página de la API**: abre `/api/v1/` de tu Marginalia en un navegador (por ejemplo `https://marginalia.example.org/api/v1/`) para ver todas las
llamadas, sus argumentos y sus respuestas. Pega una clave en **Clave de API**, en la parte superior: la página también muestra entonces todos los comandos que esa clave puede
ejecutar, cada uno con sus argumentos, y **Try it out** → **Execute** envía la llamada con esa clave y muestra la respuesta. Las llamadas son
reales: un comando modifica tu libro, una actualización reinicia el servidor. La página conserva la clave solo mientras la pestaña está abierta, nunca en el disco.

La lista de tus libros indica la [carpeta](books/folders.md) en la que está cada libro (su nombre y su ruta), y la lista de tus carpetas
muestra cómo se anidan y qué libros contiene cada una. Un libro con **Solo en la API extendida** marcado en su
[pestaña About](books/managing-books.md#the-about-tab) queda fuera de ambas listas salvo que el programa pida todos los libros (`?all`); aun así, un
programa puede trabajar con él mediante su uuid.

Para los desarrolladores, las llamadas se describen en el [manual del desarrollador](../developer/api.md).

<a id="extension-settings"></a>

### Ajustes de las extensiones

Ajustes de las [extensiones](extensions/index.md) instaladas, una sección por extensión (por ejemplo *Ajustes del revisor*
y *Ajustes de SideQuery*). Se guardan con el mismo botón **Guardar**. La pestaña está vacía cuando no hay instalada ninguna extensión con
ajustes.

![La pestaña Extension Settings con los ajustes de Lore Generator](../images/settings-extensions.png)
