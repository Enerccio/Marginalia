---
label: Lore Generator
order: 10
---

# Lore Generator

Permite que el modelo escriba por ti el contenido de una [entrada de lorebook](../lorebooks/entries.md). Lee el lore que ya tienes,
de modo que la entrada nueva encaje con el mundo, y compacta el resultado en la forma breve y densa en la que mejor funcionan las entradas de lore.

!!!
Lore Generator funciona en el [diseño para teléfono](../phone.md#extensions): el botón de la varita está en la fila de una entrada, y la ventana tiene el prompt encima del resultado.
!!!

<a id="opening-the-generator"></a>

## Abrir el generador

Con la extensión instalada, cada fila del editor de lorebook tiene un botón de varita (**Generate lore entry**). Abre
el generador para esa entrada. Si la entrada ya tiene contenido, el diálogo lo indica arriba: copiar el resultado a
la entrada reemplaza el contenido.

Otras extensiones pueden abrir la misma ventana para un texto propio: **Write with the Lore Generator** en el diálogo de un
[NPC temporal](temporary-npcs.md). El modelo ve entonces todo el lore del libro, y **Use the text** ocupa el lugar de
**Copy to Lore Entry**: devuelve el texto compactado a ese diálogo y cierra la ventana. No se recuerda nada
con una entrada de lore.

El [editor a pantalla completa](../lorebooks/lorebooks.md#editing-in-full-screen) también tiene la varita: en cada fila de su lista de
entradas, y como **Generate lore entry** en la fila del nombre de una pestaña de entrada. Lo que copias a la entrada se ve de inmediato en su pestaña.
Cuando se abre desde un libro (su pestaña *Lorebook*, o la pestaña de lorebook de la historia), el editor conoce el libro, así que el libro paga
el modelo igual que en la página del lorebook.

El generador empieza con tu **Default Model** y tu **Default Protocol** de *Settings*; consulta
[Account & settings](../account.md). Las listas **Model** y **Protocols** bajo la cabecera del diálogo permiten usar
otro modelo o protocolo para esta generación (la elección no se guarda); el protocolo es opcional. Sin un modelo, solo
muestra una advertencia.

![El generador de lore](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## Qué ve el modelo

Las dos opciones de la parte superior del diálogo deciden qué lore entra en la petición:

| Opción | |
|---|---|
| **Current Lorebook** (por defecto) / **All Lore** | Solo las entradas del lorebook en el que está la entrada, sin tener en cuenta sus [sublorebooks](../lorebooks/lorebooks.md); o las entradas de ese lorebook junto con todos sus sublorebooks. |
| **Only up to position (n)** (por defecto) / **All entries** | *n* es el orden de la entrada. Solo se muestran las entradas que van antes (un orden menor, o el mismo orden y creadas antes), de modo que el modelo construye sobre lo que ya existe y no recibe lore escrito después de la entrada. *All entries* lo muestra todo. |

La entrada que estás generando nunca se incluye, con contenido o sin él. Da igual que otras entradas o lorebooks estén
activados, sus etiquetas y filtros y su modo de inserción se ignoran: lo que eliges aquí es lo que se envía, en el
orden en que las entradas se insertan en un prompt. Las plantillas de las entradas se procesan como de costumbre.

## Prompts

El prompt de generación es lo que le pides al modelo que escriba. Los prompts aparecen en la lista junto a las opciones, en la
misma fila superior; el texto del seleccionado está en el área de texto de la izquierda, y puedes cambiarlo para una sola
generación sin guardarlo. Las dos mitades del diálogo están separadas por un divisor que puedes arrastrar.

| Botón | |
|---|---|
| **Save** | Guarda el texto con el nombre seleccionado. |
| **Save as** | Pide un nombre y guarda el texto como un prompt nuevo (o reemplaza uno con ese nombre, tras preguntar). |
| **Delete** | Borra el prompt seleccionado. Cuando se borra el último, vuelve el prompt `DEFAULT` integrado. |

El prompt integrado tiene marcadores entre corchetes (el tema, los detalles que incluir, la longitud, la estructura):
rellénalos antes de ejecutarlo. Los prompts pertenecen a tu cuenta, y el que usaste por última vez vuelve a estar seleccionado la próxima vez que
se abre el diálogo.

<a id="managing-the-prompts-in-the-settings"></a>

### Gestionar los prompts en los ajustes

*Settings → Extension Settings → Lore Generator* enumera todos tus prompts de generación con la primera línea de cada uno. Selecciona uno
para editar su texto debajo de la lista. **New** añade un prompt vacío con el nombre que indiques, **Rename** cambia el nombre (el
prompt conserva su lugar y sigue siendo el usado por última vez si lo era), **Duplicate** copia el prompt seleccionado justo debajo como
*nombre (copy)*, y **Delete** lo elimina tras preguntar; cuando se borra el último, vuelve el prompt `DEFAULT` integrado. Como los demás ajustes, los cambios se guardan cuando haces clic en **Save** en la página de ajustes.

<a id="generation-and-compaction"></a>

## Generación y compactación

El lado derecho tiene dos pestañas.

**Generation** - **Run Generation** envía el lore seguido del prompt de generación. La respuesta aparece a medida que se
escribe, con el razonamiento del modelo (cuando lo da) en una sección *Thinking Process* encima. **Stop** (en lugar de
*Run Generation*) la termina antes de tiempo; se conserva lo escrito hasta ese momento.

**Compaction** - disponible cuando hay una generación. **Run Compaction** envía el mismo lore seguido del
prompt de compactación, con el texto generado dentro, y el modelo lo condensa en una entrada compacta. El prompt de
compactación se define en *Settings → Extension Settings → Lore Generator*; cuando está vacío, se usa el integrado (quita
la prosa y conserva los hechos). Ejecutar de nuevo la generación descarta la compactación.

![La compactación de una entrada generada](../../images/plugin-loregenerator-compaction.png)

Mientras el modelo trabaja, todos los controles quedan bloqueados salvo **Stop**; tampoco puedes cerrar el diálogo.

<a id="remembered-per-entry"></a>

### Recordado por entrada

Cuando haces **Copy to Lore Entry**, las opciones de esa generación se guardan con la entrada: el texto del prompt, de qué prompt
guardado procede, las elecciones de lore y de entradas y las categorías de nombres marcadas. Al volver a abrir el generador para esa entrada
se restauran, con prioridad sobre el prompt que usaste por última vez y tus categorías de nombres guardadas. Una entrada en la que
nunca se generó nada se abre con los valores habituales. Las opciones pertenecen a la entrada, así que viajan con las copias de seguridad y
las exportaciones del lorebook.

### Tools

Cuando hay instalado un conjunto de [herramientas para el modelo](tools.md) (nombres del [Name generator](name-generator.md) o del
[Name provider](name-provider.md), lugares del [Place provider](place-provider.md)), la fila superior tiene un botón **Tools**.
Abre la ventana en la que eliges qué conjuntos, y de los que tienen categorías cuáles, puede usar el modelo; consulta
[Tools for the model](tools.md) para ver cómo funciona. Mientras haya algo marcado, el modelo puede llamar a las herramientas durante la
generación (no durante la compactación), y la sugerencia de cada conjunto que recibe se añade al final del prompt de generación. La elección
se guarda con tu cuenta y con la entrada.

### Attachments

Bajo el prompt puedes añadir archivos para que el modelo los mire: imágenes de referencia, un mapa, una ficha de personaje. Suéltalos en
la zona de subida, elígelos, o pégalos en el prompt con Ctrl+V (una captura de pantalla o un archivo copiado se convierte en un
adjunto; el texto pegado se inserta como siempre). Hasta 20 MB cada uno. Se enumeran con su nombre, tipo y tamaño, y el botón de papelera
quita uno. Se envían con la generación, no con la compactación, y solo puedes añadirlos y borrarlos mientras
no se ejecuta ninguna generación.

Que el modelo pueda usarlos depende del modelo y del [proveedor de inferencia](../inference-providers.md): las imágenes
se envían como imágenes, el audio solo como WAV o MP3, los demás archivos como archivos. Cuando el proveedor rechaza un adjunto, recibes un
mensaje y no se genera nada.

<a id="copying-the-result"></a>

## Copiar el resultado

**Copy to Lore Entry** está disponible cuando la compactación tiene un resultado. El texto compactado pasa a ser el **contenido** de
la entrada, y el texto generado antes de la compactación va a su **nota**. Ambos se reemplazan. Si la compactación
es un único bloque de código (el prompt integrado lo pide, para que el texto sea fácil de copiar), se
quita el bloque de código que lo rodea. El lorebook se actualiza y el diálogo sigue abierto; **Exit** lo cierra.
<a id="commands"></a>

## Comandos

El generador también funciona sin el diálogo, como tres [comandos](../commands/index.md) para la línea de comandos y para los
[agentes](../agents.md). Hacen los mismos dos pasos que el diálogo y, como él, no guardan nada: devuelven
el texto, y meterlo en una entrada (lo que hace **Copy to Lore Entry**) corresponde a quien llama, por lo que los tres solo leen. El
lorebook y la entrada se indican por número, como en `/list-lorebooks` y `/list-lore-entries`; el modelo es tu modelo
y protocolo por defecto.

| Comando | Qué hace |
|---|---|
| `/list-lore-templates [template]` | Enumera tus prompts de generación guardados (nombre, longitud, inicio del texto) y el usado por última vez. Con un nombre devuelve el texto completo de ese prompt. |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | Genera un texto con el lore del lorebook, lo compacta (como `/compact-lore-entry`) y devuelve el texto compactado; con `compact` `false` devuelve el texto generado tal cual. El texto enviado es una plantilla seguida del prompt de quien llama (véase más abajo). Con `images` el modelo también mira imágenes, como con los adjuntos del diálogo. |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | Compacta el texto con el mismo lore y devuelve el resultado, sin el bloque de código que lo rodea. |

La entrada a la que se destina el texto decide qué lore ve el modelo. Indica su identificador o su número como `entry` (y el `lorebook` en el que está, por identificador o número, cuando indicas el número) y el lore es el mismo que en
el diálogo: con `limit` `UP_TO_POSITION` (el valor por defecto) las entradas anteriores a ella, nunca la propia entrada. Una entrada que
todavía no existe no tiene número: indica en su lugar el `order` que tendrá (el `order` de `/list-lore-entries`, el menor va primero)
y el modelo ve las entradas anteriores a ese orden; sin ninguno de los dos, el texto se escribe para una entrada nueva después de todas las demás.
`scope` es `CURRENT_LOREBOOK` (el valor por defecto) o `ALL_LORE`, `limit` es `UP_TO_POSITION` o `ALL_ENTRIES`, como en el diálogo.

Una generación es tan buena como su prompt, así que el comando parte siempre de uno de tus prompts de generación guardados (véase
[Prompts](#prompts)): el indicado en `template`, o el usado por última vez cuando no se indica ninguno. El `prompt` de quien llama
va a continuación, bajo el encabezado *Task for this entry*, y es donde van el tema, los hechos, la longitud y las secciones,
que es lo que pide la plantilla. `template` `none` envía solo el prompt, para quien ha escrito el prompt entero
por sí mismo, por ejemplo tras obtener el texto de una plantilla con `/list-lore-templates` y editarlo. Un comando
al que se llama con una plantilla y sin prompt envía solo la plantilla.

Las `images` de `/generate-lore-entry` son las imágenes que el diálogo adjuntaría a la generación. Un [agente](../agents.md) pasa una lista de
rutas de archivos de imagen de su espacio de trabajo (`/refs/map.png`; como máximo 8, PNG, JPEG, GIF o WebP, reducidas cuando son grandes), que tú colocas allí con
**Upload file** en la pestaña Workspace. La barra de comandos no tiene forma de indicar una imagen, así que `images` es para los agentes. Es tu modelo por defecto el que mira las
imágenes: si no admite imágenes, el comando falla y lo dice. Solo la generación admite imágenes, como en el diálogo; la compactación trabaja solo con el texto.

El parámetro `compact` de `/generate-lore-entry` es `true` por defecto: el comando genera y compacta en una sola llamada, de modo que un [agente](../agents.md) necesita un único comando y no puede olvidar el segundo paso. Pasa `compact` `false` para obtener el texto largo generado (por ejemplo para revisarlo o editarlo), y ejecuta `/compact-lore-entry` sobre él más tarde.

Aquí el modelo no recibe herramientas. Quien llama y quiere nombres los pide antes, con `/generate-names` del
[Name generator](name-generator.md) o `/pick-real-names` del [Name provider](name-provider.md), y escribe en el prompt los que
le gustan. Un agente también puede tomar el texto de una plantilla de `/list-lore-templates`, cambiarlo y pasar el
resultado como prompt.

<a id="storage"></a>

## Almacenamiento

Los prompts y el prompt de compactación se guardan con tus ajustes, así que las [copias de seguridad de la base de datos](../administration/database-backups.md)
los incluyen. No se guarda nada con el lorebook; el texto generado existe solo en el diálogo hasta que lo copias.
