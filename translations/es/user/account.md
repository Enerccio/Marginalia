---
label: Cuenta y ajustes
order: 920
icon: person
---

# Cuenta y ajustes

Todo lo que creas en Marginalia pertenece a tu cuenta: libros, lorebooks, etiquetas, proveedores de inferencia, protocolos y ajustes. Los demás usuarios no los ven (salvo los libros que [publiques](books/publishing.md)), y tú tampoco ves los suyos.

<a id="your-account"></a>

## Tu cuenta

Los botones de la parte inferior del espacio de trabajo:

| Botón | |
|---|---|
| **Idioma** | El idioma de la interfaz de usuario, véase [Idioma](#language). |
| botón de sol / luna | Junto al selector de idioma: cambia entre el tema oscuro y el claro, véase [Tema](#theme). |
| **Cambiar la contraseña** | Cambia tu contraseña, tu nombre de usuario y tu nombre completo, véase más abajo. |
| **Cerrar sesión** | Cierra tu sesión en este dispositivo. |
| **Administración** | Solo para administradores, véase [Administración](administration/index.md). |

<a id="changing-the-password"></a>

### Cambiar la contraseña

**Cambiar la contraseña** abre un cuadro de diálogo con tu **Nombre de usuario**, **Nombre completo**, **Contraseña actual**, **Contraseña** y **Repetir la contraseña**:

- introduce tu **contraseña actual** para cada cambio (déjala vacía si tu cuenta no tiene contraseña);
- para cambiar la contraseña, escribe la nueva en los dos campos de contraseña;
- deja vacíos los dos campos de contraseña para cambiar solo el nombre y conservar la contraseña;
- marca **Log out everywhere else (other browsers and all saved logins)** para cerrar la sesión de tu cuenta en todos los demás dispositivos sin cambiar la contraseña, véase más abajo;
- el nombre de usuario no puede estar en uso por otra cuenta, tampoco con otras mayúsculas o minúsculas, y no puede contener `/ \ : * ? " < > |`, empezar ni terminar con un punto, ni terminar con `-deleted`. Al cambiarlo, tus archivos se mueven con él y se cierra la sesión de tu cuenta en tus otros dispositivos.

Haz clic en **Aceptar** para guardar. Si la contraseña actual es incorrecta, no se guarda nada.

Cambiar la contraseña termina todos los inicios de sesión guardados (*Mantener la sesión iniciada*), en todos los dispositivos, incluido este: tendrán que iniciar sesión de nuevo con la nueva contraseña. Tus otras sesiones abiertas en este momento (un navegador de otro dispositivo que todavía muestra el espacio de trabajo) también se terminan; solo continúa la sesión en la que estás trabajando. Si perdiste un dispositivo o se filtró tu contraseña, cambiar la contraseña cierra la sesión en ese dispositivo.

**Log out everywhere else** hace lo mismo sin una contraseña nueva: se olvidan todos los inicios de sesión guardados de tu cuenta y se terminan todas las demás sesiones abiertas. Úsalo cuando hayas dejado tu sesión abierta en algún sitio, por ejemplo en un ordenador que no es tuyo. Necesita tu contraseña actual, como cualquier otro cambio de este cuadro de diálogo. La sesión en la que estás se mantiene, pero su inicio de sesión guardado también se olvida, así que este navegador te pedirá la contraseña la próxima vez.

Una generación que haya iniciado una sesión terminada (también al cerrar sesión) se detiene con ella; los agentes siguen trabajando y encontrarás sus resultados cuando vuelvas.

<a id="language"></a>

### Idioma

El selector de **Idioma** situado encima de los botones cambia la interfaz de usuario a otro idioma. La elección se guarda en tu cuenta: la página se recarga con el nuevo idioma, y también cualquier otra página que tengas abierta (incluso en otro dispositivo), y se vuelve a usar la próxima vez que inicies sesión. La pantalla de inicio de sesión aparece en el idioma que pide tu navegador, si la aplicación lo tiene (si no, en el idioma predeterminado); mientras no elijas un idioma, la aplicación se queda en ese también después de iniciar sesión.

La lista contiene solo los idiomas que están instalados. Marginalia incluye inglés, japonés, francés, español, alemán, coreano e italiano; un administrador puede añadir más cargando una [extensión](extensions/index.md), por ejemplo la [localización al chino](extensions/chinese-localization.md). Los textos que un idioma no traduce se muestran en inglés. Las extensiones incluidas traen sus propios textos en japonés, chino, francés, español, alemán, coreano e italiano (los textos en chino se muestran cuando está cargada la localización al chino). Las fechas se escriben como lo hace ese idioma. Tus libros y sus textos no se traducen, solo la interfaz.

![El selector de idioma](../images/language-selector.png)

![El espacio de trabajo en japonés](../images/ui-japanese.png)

<a id="theme"></a>

### Tema

El botón situado junto al selector de **Idioma** cambia la interfaz de usuario entre el tema oscuro (el predeterminado) y el claro. La elección se guarda en tu cuenta y se vuelve a usar la próxima vez que inicies sesión, en cualquier dispositivo; una página que ya esté abierta en otra pestaña cambia al recargarla. Los gráficos y el mapa de relaciones adoptan los colores del tema cuando se abren.

![El espacio de trabajo en el tema claro](../images/theme-light.png)

<a id="logging-in"></a>

### Iniciar sesión

**Mantener la sesión iniciada** en la pantalla de inicio de sesión te mantiene conectado en este dispositivo durante 30 días (en un servidor necesita HTTPS, véase [Servidor (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Cerrar sesión** lo termina.

Una cuenta puede tener la contraseña vacía; entonces inicias sesión solo con el nombre de usuario. Si un administrador borró tu contraseña olvidada, inicia sesión así y establece enseguida una contraseña nueva con **Cambiar la contraseña**. Es práctico para la aplicación de escritorio en tu propio ordenador, pero nunca lo hagas en un servidor al que otros puedan acceder.

<a id="settings"></a>

## Ajustes

La pestaña **Ajustes** contiene tus valores predeterminados para todos tus libros.

![La pestaña Ajustes](../images/settings-defaults.png)

En la parte superior hay tres botones:

- **Importar copia de seguridad como libro nuevo**: crea un libro a partir de un archivo de copia de seguridad, véase [Copias de seguridad de libros](books/backups.md#importing-a-backup-as-a-new-book);
- **Descartar los cambios**: descarta los cambios sin guardar y vuelve a cargar los ajustes guardados;
- **Guardar**: guarda los ajustes.

!!!info Cambios sin guardar
Los ajustes no se guardan automáticamente. En cuanto cambias un campo (también los ajustes de las extensiones), aparece *Unsaved changes* en la parte superior y se bloquean las demás pestañas, **Administración** y **Cerrar sesión**. Haz clic en **Guardar** o en **Descartar los cambios** para desbloquearlos.
!!!

<a id="general-settings"></a>

### Ajustes generales

| Campo | |
|---|---|
| **Modelo predeterminado** | El [proveedor de inferencia](inference-providers.md) con el que empiezan los libros nuevos. |
| **Protocolo predeterminado** | El [protocolo](protocols.md) con el que empiezan los libros nuevos. |
| **Modelo predeterminado para anotar**, **Protocolo predeterminado para anotar** | El modelo que [anota una parte](books/annotations.md#letting-a-model-annotate) cuando no eliges otro para la ejecución. Si está vacío, se usa el modelo del libro. |
| **Estrategia de copia de seguridad** | [Copias de seguridad de libros](books/backups.md#automatic-backups) automáticas para los libros sin estrategia propia: *Sin copias de seguridad*, *Tras N mensajes* o *Tras N minutos*, con el número al lado. |
| **Versiones conservadas por parte** | Cuántas versiones anteriores del texto de una parte conserva el [historial](books/version-history.md#how-many-versions-are-kept) para todos tus libros, salvo que una carpeta, un libro o el administrador lo limite más. Vacío no establece ningún límite aquí; **0** no conserva historial. |
| **Partes cargadas a la vez en la historia** | Cuántas partes de un libro mantienen cargadas la [historia](books/story-editor.md) y el [visor](books/publishing.md). La historia empieza con las últimas partes, el visor donde dejaste la lectura (o las primeras partes); las partes anteriores y posteriores se cargan a medida que te desplazas y las que quedan lejos de ti se descartan de nuevo. Vacío carga todas las partes a la vez. |
| **Minutos que espera una ejecución en pausa** | Cuánto espera antes de su siguiente paso una ejecución que pusiste en pausa en el [panel de las ejecuciones](books/story-editor.md#the-panel-of-the-runs) ([lo que sigue a una parte generada](books/story-editor.md#what-follows-a-generated-part), el **Escribir automáticamente** del planificador) cuando no pulsas **Reanudar**. 15 de forma predeterminada; **0** espera hasta que la reanudes. |
| **Objetivo diario: palabras escritas**, **Objetivo diario: minutos de edición** | El objetivo de un día para el calendario de las [estadísticas de escritura](books/statistics.md#the-daily-goal): las palabras que escribes tú mismo y los minutos que editas, sumando todos tus libros. Vacío significa sin objetivo. |
| **Registrar las estadísticas de escritura**, **Keep statistics for (months)** | Si se cuentan tus [estadísticas de escritura](books/statistics.md#privacy-clearing-not-recording-keeping-less) y cuántos meses de ellas se conservan (vacío o 0: todas). Un administrador puede desactivar el registro para todos y establecer un plazo más corto. |

*Modelo predeterminado* y *Protocolo predeterminado* se usan solo cuando se crea un libro; cambiarlos no modifica los libros existentes. La extensión [Lore Generator](extensions/lore-generator.md) no tiene libro y genera con ellos. La estrategia de copia de seguridad se aplica a todos los libros sin un *Ajuste propio de cada manuscrito*, a partir de su siguiente parte generada.
<a id="templates"></a>

### Plantillas

Los valores predeterminados de los [prompts del libro](books/prompts.md):

| Campo | |
|---|---|
| **Idioma de los prompts** | El idioma de los prompts integrados: inglés (el predeterminado), japonés, francés, español, alemán, italiano, coreano o chino cuando la [localización al chino](extensions/chinese-localization.md) está cargada. Consulta [Idioma de los prompts](#prompt-language) más abajo. |
| **Plantilla principal** | El marco del prompt, consulta la [Plantilla principal](books/prompts.md#master-template). |
| **Punto de vista (POV)**, **Tiempo verbal** | La voz narrativa y el tiempo verbal. |
| **Estilo** | Pautas de estilo y de tono. |
| **Prompt de usuario predeterminado** | La petición para cada parte, consulta el [prompt de usuario](books/prompts.md#user-prompt). |
| **Prompt de resumen predeterminado** | La petición de un [resumen](books/summaries.md#the-summary-prompt). |
| **Prompt de metarresumen predeterminado** | La petición de un [metarresumen](books/summaries.md#the-meta-summary-prompt), que fusiona resúmenes. |
| **Prompt del sistema de reescritura**, **Prompt de reescritura** | El mensaje del sistema y el último mensaje de una [reescritura](books/story-editor.md#redrafting-a-part) de una parte, consulta el [prompt de reescritura](books/prompts.md#redraft-prompt). |
| **Prompt del sistema de anotación**, **Prompt de anotación** | El mensaje del sistema y el último mensaje de la petición para que un modelo [anote](books/annotations.md#letting-a-model-annotate) una parte, consulta el [prompt de anotación](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Lo que el modelo busca cuando anota, para los libros y las carpetas que no definen nada, consulta el [prompt de anotación](books/prompts.md#annotate-prompt). |
| **Prompt de suplantación** | La petición para que un modelo [redacte las instrucciones](books/story-editor.md#drafting-the-instructions) del siguiente turno en tu lugar, consulta el [prompt de suplantación](books/prompts.md#impersonate-prompt). |
| **Prompt de compactación de los agentes** | Solo para los usuarios que pueden usar [agentes](agents.md). Lo que se pide a tus agentes cuando los [`/compact`](agents.md#running-a-command-yourself), si su propio prompt de compactación está vacío; si está vacío aquí, se usa el que estableció tu administrador o, en su defecto, el integrado. |
| **Instrucciones de los agentes (agents.md)** | Solo para los usuarios que pueden usar [agentes](agents.md). Tus instrucciones para los agentes que no tienen las suyas, añadidas a su prompt en cada ejecución. Vacío significa que no hay ninguna. |
| **Mensaje a una URL cuando un agente te necesita**, **Formato del mensaje**, **También cuando la aplicación está abierta**, **Enviar un mensaje de prueba** | Solo para los usuarios con el permiso [*Notifications*](administration/permissions.md) (y no solo los que usan [agentes](agents.md)), en la pestaña *General*, y solo si tu administrador lo permite. Dónde enviar un mensaje breve cuando un agente pregunta algo, te espera, termina o falla y tienes la aplicación cerrada: consulta [Cuando no estás](agents.md#when-you-are-not-there). |
| **Prompt del sistema de los agentes** | Solo para los usuarios que pueden usar [agentes](agents.md). Lo que se les dice a tus agentes que deben ser cuando su propio prompt del sistema está vacío; si está vacío aquí, se usa el que estableció tu administrador o, en su defecto, el integrado. Texto sin formato, no una plantilla. |

![La pestaña Templates](../images/settings-templates.png)

Más abajo, para un usuario que puede usar agentes, están los prompts de los agentes:

![Los prompts de los agentes en la pestaña Templates](../images/settings-templates-agents.png)

Cada campo muestra en gris el valor predeterminado integrado mientras está vacío, y tiene la ventana de sugerencias con
**Insertar la plantilla predeterminada** y las [variables y macros](templates/index.md) disponibles.

<a id="prompt-language"></a>

#### Idioma de los prompts

**Idioma de los prompts** elige el idioma de los prompts integrados: lo que representa un campo vacío (el texto gris cambia
en cuanto eliges otro idioma) y, por tanto, lo que se envía al modelo para la generación, los resúmenes, la reescritura, las anotaciones
y la suplantación. Los prompts de los plugins que tienen los suyos (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook, Storyboard) y los de los agentes también lo siguen.
Es independiente del idioma de la interfaz: puedes usar la aplicación en inglés y enviar prompts en japonés.
Un modelo sigue mejor las instrucciones en el idioma de la historia, así que elige aquel en el que están escritos tus libros. Solo cambian
los prompts integrados: un prompt que hayas escrito tú, aquí o en un libro o una carpeta, se queda como está. Un [agente](agents.md)
lee sus prompts y avisos en su propio idioma (*Idioma* en los ajustes del agente), no en este.

Estos valores predeterminados se aplican a **todos los libros cuyo campo propio está vacío**, de inmediato, no solo a los libros nuevos. Un libro que
define su propio valor en su pestaña *Prompts* lo conserva. Por tanto:

- define aquí lo que comparten todos tus libros;
- define en su pestaña *Prompts* lo que es especial de un libro;
- vacía el campo de un libro para devolverlo al valor predeterminado de *Ajustes*.

<a id="styles"></a>

### Estilos

Los estilos de texto de tus libros: cómo se ve el texto de las partes en la historia y en el lector. La pestaña muestra los estilos **Normal**
y **Libro**, que trae la aplicación y que no se pueden cambiar (están marcados como *integrado*), y los tuyos.
Selecciona un estilo para editarlo a la derecha; los botones bajo la lista:

- **Duplicar**: crea un estilo propio a partir del seleccionado (también a partir de uno integrado: así es como se empieza), llamado
  *... (copy)*, que después puedes renombrar y cambiar;
- **Eliminar**: elimina un estilo tuyo; un estilo integrado no se puede eliminar;
- **Establecer como predeterminado**: convierte el estilo en el que usan los libros salvo que [elijan otro](books/story-editor.md#text-styles) en el
  menú de ajustes de la historia. El estilo predeterminado está marcado como *predeterminado* en la lista.
- **Exportar** e **Importar**: guardan el estilo seleccionado como un archivo `.style.json` y añaden a los tuyos los estilos de un archivo así (no se almacenan
  hasta que guardes los ajustes). Consulta [Compartir un estilo](books/styling-guide.md#share-a-style-export-and-import).

La [guía de estilos](books/styling-guide.md) repasa cada opción y incluye un estilo de ejemplo para descargar.

![La pestaña Styles, con el estilo de terror de la guía de estilos seleccionado](../images/settings-styles.png)

Para un estilo propio, el formulario de la derecha tiene un **Nombre**, la casilla **Para exportaciones (no se ofrece para los libros)** y dos pestañas. Un estilo es
para libros o para exportaciones: un estilo para exportaciones se ofrece en el [cuadro de diálogo de exportación](books/export.md#print-styles) (la aplicación trae
cuatro, los aspectos de las exportaciones a HTML, EPUB, PDF y Word) y no puede ser el estilo predeterminado de los libros, y un estilo para libros no se ofrece
en el cuadro de diálogo de exportación. La lista los marca como *(export)*.

- **Opciones**: en grupos: *Texto* (fuente, tamaño, interlineado, espaciado entre letras y entre palabras, color, alineación, separación silábica, el espacio
  entre párrafos, la **sangría de primera línea** de los párrafos y una **letra capital** después de los títulos), *Página* (el ancho de la columna de texto,
  centrada, y el **color de fondo**, que rellena toda el área detrás del texto), *Énfasis, enlaces y código* (los colores del texto en cursiva y en negrita y de los enlaces, la
  fuente del código), *Citas*, *Títulos* (fuente, tamaño del primer nivel, color, alineación, versalitas) y el símbolo y
  el color del *Cambio de escena* (`---`). Una casilla admite cualquier valor CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); una casilla vacía
  conserva el aspecto de la aplicación. Las casillas de fuente ofrecen combinaciones de fuentes habituales y admiten las tuyas.
- **CSS personalizado**: CSS propio, añadido después de las opciones y aplicado dentro del estilo, de modo que una regla que escribas solo vale para el
  texto con este estilo: `.chat-message-markdown p { text-indent: 1.5em !important; }` aplica sangría a los párrafos, las declaraciones simples
  (`font-size: 1.2rem;`) se aplican a todo el texto. Debajo, **CSS generado** muestra la hoja de estilos que crean las opciones (solo lectura).
  Las llaves `{ }` deben corresponderse, o el estilo no se guarda.

![La pestaña Custom CSS de un estilo](../images/settings-styles-css.png)

Bajo el formulario, la **Vista previa** muestra un texto de ejemplo con el estilo y sigue cada cambio mientras escribes.

Como las demás pestañas, la pestaña Styles se guarda con el **Guardar** de los ajustes, y **Descartar los cambios** también descarta los suyos:
duplicar, editar, eliminar y establecer el valor predeterminado solo cambian la copia de trabajo, y aparece *Unsaved changes* (y
el candado) en cuanto haces cualquiera de ellos. Un estilo sin nombre, o un CSS personalizado cuyas llaves no se correspondan, se
rechaza al guardar.
<a id="exports"></a>

### Exportaciones

Con qué se exporta cada formato de archivo: la pestaña tiene una sección para cada formato que tenga algo que configurar (**Texto sin formato**, **Markdown**, **HTML**,
**Palabra**, **PDF**, **EPUB**, **Markdown con front matter**, **Bóveda de Obsidian**; haz clic en su nombre para abrirla).

- **Estilo de impresión** (HTML, Word, PDF y EPUB, los formatos con tipos de letra y colores): el estilo que el [cuadro de exportación](books/export.md) preselecciona
  para el formato. Empieza con el aspecto que la aplicación trae para el formato (**Página HTML**, **Libro en PDF**...); la lista contiene los
  [estilos para exportaciones](#styles), los incluidos de serie y los tuyos. Elige otro para exportar ese formato siempre con él, hasta que cambies la
  elección en el cuadro para una sola exportación.
- **Front matter** (Markdown con front matter y la bóveda de Obsidian): el bloque YAML con el que empieza el archivo, con `{{title}}`, `{{author}}`,
  `{{language}}` y `{{exportDate}}`. Si lo dejas vacío, se usa el bloque predeterminado.
- **Portada** (todos los formatos salvo los destinados a otras herramientas; la bóveda de Obsidian la tiene en la nota del libro): la plantilla de la portada, una plantilla Handlebars que escribe Markdown, con `{{title}}` y
  `{{author}}` (el icono de información del campo las enumera). Si la dejas vacía, se usa la predeterminada: el título como encabezado y el autor en cursiva debajo.
  **Fill default** en la ventana de información te hace partir de la plantilla predeterminada.
- **Declaración de autoría** (todos los formatos salvo el chat de SillyTavern): el texto que la casilla *Incluir la declaración de autoría* de la exportación
  añade al final: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` y `{{models}}` (los modelos separados por comas, vacío cuando no hay ninguno). Si lo dejas vacío, se usa el texto predeterminado.

Estas son tus versiones: un libro o una carpeta puede tener la suya, consulta [Plantilla de portada](books/export.md#title-page-template). La pestaña se guarda con el botón **Guardar** de los ajustes y **Descartar los cambios** deshace sus cambios, como las demás. Una plantilla que no sea válida
se rechaza al guardar. Un estilo que crees en la pestaña Styles se puede elegir aquí después de guardar.

![La pestaña Exportaciones, con la sección HTML abierta](../images/settings-exports.png)

<a id="tags"></a>

### Etiquetas

Una tabla con todas tus etiquetas (las que das a libros, lorebooks y entradas de lorebook) con el número de objetos con los que se relaciona cada
etiqueta. Haz clic en el encabezado de una columna para ordenar por ella. A diferencia de las demás pestañas, actúa al instante: no forma parte de los
cambios sin guardar y no tiene nada que guardar.

![La pestaña Etiquetas](../images/settings-tags.png)

| Botón | |
|---|---|
| **Renombrar** (lápiz) | Pide el nuevo nombre de la etiqueta; todos los objetos conservan la etiqueta con el nuevo nombre. |
| **Eliminar** (papelera) | Pide confirmación y luego elimina la etiqueta y la quita de todos los objetos que la tienen. |

Si el nuevo nombre es el de otra etiqueta (los nombres se comparan sin distinguir mayúsculas de minúsculas), el cambio de nombre haría que las dos etiquetas fueran la
misma, así que se te pregunta si quieres **fusionarlas**. Fusionar pasa todo lo que tiene la etiqueta renombrada a la etiqueta
existente y elimina la renombrada; un objeto que tenga ambas acaba con la etiqueta existente una sola vez. Si cancelas, nada
cambia y la etiqueta conserva su nombre anterior.

![Pregunta sobre si fusionar dos etiquetas](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Atajos de teclado

Las teclas de los [atajos del editor de historias](books/story-editor.md#keyboard-shortcuts) (funcionan en el editor de historias
en un ordenador; la [vista para teléfono](phone.md) no tiene ninguno).
La tabla enumera cada acción con su tecla: primero las acciones del editor de historias, después las de los menús y las que aportan las [extensiones](extensions/index.md), y las teclas de los botones de la ventana [Organizar](books/folders.md#organise) de la lista de libros. Cada elemento del menú de ajustes de la historia, del menú de una parte y del menú del clic derecho de su texto es aquí una acción (la mayoría no tiene tecla hasta que le das una), y los menús muestran la tecla junto al elemento.

| Botón | |
|---|---|
| **Grabar** | Pulsa la nueva combinación de teclas (primero los modificadores o a la vez, p. ej. `Ctrl+Shift+K`); un clic en cualquier otro sitio cancela. |
| **Restablecer el valor predeterminado** | Devuelve a la acción su tecla predeterminada. |
| **Vaciar** | La acción se queda sin tecla. |

Una nota roja señala una tecla que comparten dos acciones, una tecla que el navegador se reserva (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` y similares,
la página nunca las recibe) y `Alt` con una letra (escribe un carácter en algunos teclados, p. ej. en macOS). Una tecla sin
`Ctrl`, `Alt` ni `Meta` funciona solo cuando ningún campo de texto tiene el foco. Las teclas se guardan con **Guardar**, como los demás
ajustes, y se aplican al instante en las historias abiertas.

![Ajustes, Atajos de teclado](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Notificaciones

Una notificación de escritorio del navegador cuando un modelo termina, para que puedas dejar la pestaña mientras trabaja. La pestaña tiene una casilla
**Usar notificaciones de escritorio**, los botones de debajo y una lista de lo que notifica:

- **Generación de la historia**, **Anotar con IA**, **Anotar con IA (automatic)**, **Reescribir**, **Reescribir (automatic)**, **Redactar instrucciones**,
  **Resumen**, **Volver a resumir todos los resúmenes** y **Asistente de ayuda**, y lo que añaden las [extensiones](extensions/index.md), con el nombre de la extensión
  (*Revisor: generar una revisión*, *Generador de lore: generar lore*, *Generador de imágenes: generar la imagen*, *Esquema de arcos: generar capítulos*...).
  Las entradas del *Generador de manga* marcadas con *(automatic)* son su modo continuo.
- Las entradas marcadas con *(automatic)* son las ejecuciones que el libro inicia por sí mismo: la [anotación automática](books/story-editor.md) tras una generación
  y la reescritura que la sigue. Se eligen aparte del cuadro de diálogo que abres tú: con **Anotar con IA** marcada y
  **Anotar con IA (automatic)** sin marcar, la anotación automática es silenciosa; con solo la entrada automática marcada, solo la anotación
  automática notifica.
- Una ejecución que termina con un error también notifica (*… failed*); una que detienes tú mismo no.

La casilla activa las notificaciones para tu cuenta y habilita dos botones. **Registrar este navegador** pide el permiso al navegador
(a partir de ese clic); la línea bajo los botones indica lo que dice este navegador: permitido, bloqueado (permítelo en los ajustes del sitio
del navegador) o aún sin preguntar. El permiso pertenece al navegador, no a tu cuenta: cada navegador o dispositivo en el que quieras
notificaciones tiene que registrarse una vez; la casilla y la lista son las mismas en todas partes. **Enviar una notificación de prueba** muestra una al
instante, también cuando la página está en primer plano.

El campo **Filtro** reduce la lista por nombre; **Marcar las mostradas** y **Desmarcar las mostradas** actúan sobre las entradas que muestra y dejan las demás
como están. Una notificación solo se muestra mientras no estás mirando la página (otra pestaña, o la ventana no está en primer plano); al hacer clic en ella
vuelves a la página.

Las notificaciones necesitan una dirección `https://` o `localhost`: en una dirección `http://` simple de un servidor de tu red el navegador no
las ofrece, y la pestaña lo indica. Una pestaña que el navegador ha puesto en suspensión (normalmente en un teléfono) tampoco puede mostrarlas. La pestaña se guarda con el
botón **Guardar** de los ajustes, como las demás.

<a id="phrase-watch-list"></a>

### Lista de frases vigiladas

Tu [lista de frases vigiladas](books/annotations.md#watching-for-phrases), que usan todos los libros (las carpetas y los libros añaden las suyas), y las
**plantillas de anotación** de las que eligen sus entradas y las de las carpetas y los libros: lo que dice la nota de una frase encontrada,
su tipo y si se entrega al modelo. Se guarda con el botón **Guardar** de los ajustes, como las demás pestañas.

![La lista de frases vigiladas en los ajustes](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Claves de API

Claves para programas y scripts que usan Marginalia a través de su API HTTP (`/api/v1`): un programa envía la clave en la cabecera
`Authorization: Bearer <key>` y hace lo que tú podrías hacer, en tus libros. Solo para administradores y usuarios con el permiso
[*Acceso a la API*](administration/permissions.md), o para todo el mundo cuando el administrador ha abierto la API a todos los usuarios; sin ese permiso, la pestaña
lo indica. El administrador también puede desactivar las claves de API (**Admin → Acceso a la API**); entonces la pestaña lo indica.

![La pestaña Claves de API](../images/settings-api-keys.png)

![Una clave nueva, mostrada una sola vez](../images/api-key-created.png)

**Nueva clave de API** pide un **Nombre** (lo que usa la clave, para que sepas cuál revocar), el **Acceso** y cuándo
**Caduca** (después de un número de días, o nunca si se deja vacío). El acceso es cualquier combinación de:

| Acceso | |
|---|---|
| **Leer** | Tus libros y carpetas, y los comandos que solo leen. |
| **Write** | Todos los comandos, también los que modifican o eliminan; incluye *Leer*. |
| **Actualizar la instalación** | Solo para administradores: la [actualización](administration/updates.md) de la instalación (su estado, su registro, iniciarla). |
| **Gestionar las extensiones** | Solo para administradores: instalar, actualizar, detener y eliminar [extensiones](administration/extensions.md). |

Toda clave puede leer la versión de Marginalia. Da a una clave solo lo que necesita su programa: un script que instala plugins necesita únicamente
*Gestionar las extensiones*, y una clave así no puede tocar tus libros. La actualización y las extensiones dejan de funcionar para una clave cuando su propietario deja de ser administrador; el resto de su
acceso se mantiene.

La clave se muestra una sola vez, justo después de crearla: cópiala entonces, porque Marginalia solo guarda una huella de ella y no puede volver a mostrarla. La
lista muestra tus claves con el comienzo de cada una, cuándo se creó, cuándo caduca y cuándo se usó por última vez; el botón de la papelera
**revoca** una clave, y los programas que la usan pierden el acceso de inmediato. El botón del lápiz **edita** una clave: su nombre, su acceso y
los días que faltan para que caduque (vacío: nunca; los días restantes aparecen ya rellenados, y una clave que ya ha caducado conserva su caducidad a menos que introduzcas
nuevos días). La clave en sí no cambia, de modo que los programas que la usan siguen funcionando con el nuevo acceso. Una clave también deja de funcionar cuando
caduca y cuando un administrador retira el permiso. Las claves se guardan al crearlas, editarlas o revocarlas, no con el botón
**Guardar** de los ajustes.

<a id="devices"></a>

#### Dispositivos

Cuando el administrador ofrece el **inicio de sesión de dispositivos** (**Admin → Acceso a la API**), un programa o un dispositivo puede iniciar sesión sin una clave:

1. Muestra un código como `WDJB-MJHT` y un enlace a este Marginalia.
2. Abre el enlace (inicia sesión antes si te lo piden), o pulsa **Conectar un dispositivo** en esta pestaña y escribe el código.
3. Comprueba el nombre del dispositivo y pulsa **Aprobar** (o **Denegar**).

**Emparejar un dispositivo** muestra en su lugar un código QR: un dispositivo con cámara lo escanea, sin código que escribir. La ventana indica entonces el nombre del dispositivo:
pulsa **Aprobar** para conectarlo (o **Denegar**). Mantén la ventana abierta hasta que indique que el dispositivo está conectado. Si la dirección que aparece es `localhost`, cámbiala por la que alcanza el dispositivo
(la dirección de este ordenador en tu red, o la pública del servidor). El código funciona una sola vez, y solo mientras la ventana está abierta.

![Emparejar un dispositivo: la dirección que alcanza el dispositivo y el código QR que hay que escanear](../images/api-pair-device.png)

Un dispositivo lee y escribe, pero nunca actualiza la instalación ni gestiona las extensiones. Aparece en la lista junto a tus claves y se revoca de la
misma manera; permanece con la sesión iniciada (renueva sus tokens por sí mismo) hasta que lo revoques, el administrador desactive el inicio de sesión de dispositivos, o
no se use durante el tiempo que haya fijado el administrador.

**La página de la API**: abre `/api/v1/` de tu Marginalia en un navegador (por ejemplo `https://marginalia.example.org/api/v1/`) para ver todas las
llamadas, sus argumentos y sus respuestas. Pega una clave en **Clave de API** en la parte superior: la página mostrará entonces también todos los comandos que esa clave puede
ejecutar, cada uno con sus argumentos, y **Try it out** → **Execute** envía la llamada con esa clave y muestra la respuesta. Las llamadas son
reales: un comando modifica tu libro, una actualización reinicia el servidor. La página conserva la clave solo mientras la pestaña está abierta, nunca en el disco.

La lista de tus libros indica la [carpeta](books/folders.md) en la que está cada libro (su nombre y su ruta), y la lista de tus carpetas
muestra cómo se anidan y qué libros contiene cada una. Un libro con **Solo en la API extendida** marcado en su
[pestaña Acerca de](books/managing-books.md#the-about-tab) queda fuera de ambas listas, a menos que el programa pida todos los libros (`?all`); un
programa aún puede trabajar con él mediante su uuid.

Para desarrolladores, las llamadas se describen en el [manual del desarrollador](../developer/api.md).

<a id="extension-settings"></a>

### Ajustes de las extensiones

Ajustes de las [extensiones](extensions/index.md) instaladas, una sección por extensión (por ejemplo *Ajustes del revisor*
y *Ajustes de SideQuery*). Se guardan con el mismo botón **Guardar**. La pestaña está vacía cuando no hay instalada ninguna extensión con
ajustes.

![La pestaña Extension Settings con los ajustes de Lore Generator](../images/settings-extensions.png)
