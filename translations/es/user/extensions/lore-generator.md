---
label: Lore Generator
order: 10
---

# Lore Generator

Permite que el modelo escriba por ti el contenido de una [entrada de lorebook](../lorebooks/entries.md). Lee el lore que ya tienes, de modo que la entrada nueva encaje con el mundo, y compacta el resultado en la forma breve y densa en la que mejor funcionan las entradas de lore.

!!!
Lore Generator funciona en la [disposición para teléfono](../phone.md#extensions): el botón de la varita está en la fila de una entrada, y la ventana muestra el prompt encima del resultado.
!!!

<a id="opening-the-generator"></a>

## Abrir el generador

Con la extensión instalada, cada fila del editor de lorebooks tiene un botón de varita (**Generar entrada de lore**). Abre el generador para esa entrada. Si la entrada ya tiene contenido, el diálogo lo indica en la parte superior: copiar el resultado a la entrada reemplaza el contenido.

Otras extensiones pueden abrir la misma ventana para un texto propio: **Escribir con el generador de lore** en el diálogo de un [PNJ temporal](temporary-npcs.md). Entonces el modelo ve todo el lore del libro, y **Usar el texto** ocupa el lugar de **Copiar a la entrada de lore**: devuelve el texto compactado a ese diálogo y cierra la ventana. No se recuerda nada con una entrada de lore.

El [editor a pantalla completa](../lorebooks/lorebooks.md#editing-in-full-screen) también tiene la varita: en cada fila de su lista de entradas, y como **Generar entrada de lore** en la fila del nombre de una pestaña de entrada. Lo que copias a la entrada se ve de inmediato en su pestaña. Cuando se abre desde un libro (su pestaña *Lorebook*, o la pestaña de lorebook de la historia), el editor conoce el libro, así que el libro paga el modelo igual que en la página de lorebooks.

El generador empieza con tu **Modelo predeterminado** y tu **Protocolo predeterminado** de *Ajustes*, véase [Cuenta y ajustes](../account.md). Las listas **Modelo** y **Protocolos** bajo el encabezado del diálogo permiten usar otro modelo o protocolo para esta generación (la elección no se guarda); el protocolo es opcional. Sin un modelo solo se muestra una advertencia.

![El generador de lore](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## Qué ve el modelo

Las dos opciones de la parte superior del diálogo deciden qué lore entra en la petición:

| Opción | |
|---|---|
| **Lorebook actual** (predeterminado) / **Todo el lore** | Solo las entradas del lorebook en el que está la entrada, sin contar sus [sublorebooks](../lorebooks/lorebooks.md); o las entradas de ese lorebook junto con todos sus sublorebooks. |
| **Only up to position (n)** (predeterminado) / **Todas las entradas** | *n* es el orden de la entrada. Solo se muestran las entradas que van antes que ella (un orden menor, o el mismo orden y creadas antes), de modo que el modelo construye sobre lo que ya existe y no recibe lore escrito después de la entrada. *Todas las entradas* muestra todo. |

La entrada que estás generando nunca se incluye, tenga contenido o no. Que otras entradas o lorebooks estén activados, sus etiquetas y filtros y su modo de inserción se ignoran: lo que eliges aquí es lo que se envía, en el orden en que las entradas se insertan en un prompt. Las plantillas de las entradas se procesan como de costumbre.

## Prompts

El prompt de generación es lo que le pides al modelo que escriba. Los prompts se enumeran en el cuadro junto a las opciones, en la misma fila superior; el texto del seleccionado está en el área de texto de la izquierda, y puedes cambiarlo para una sola generación sin guardarlo. Las dos mitades del diálogo están separadas por un divisor que puedes arrastrar.

| Botón | |
|---|---|
| **Guardar** | Guarda el texto con el nombre seleccionado. |
| **Guardar como** | Pide un nombre y guarda el texto como un prompt nuevo (o reemplaza uno con ese nombre, tras preguntar). |
| **Eliminar** | Elimina el prompt seleccionado. Al eliminar el último, vuelve el prompt integrado `DEFAULT`. |

El prompt integrado tiene marcadores entre corchetes (el tema, los detalles que incluir, la extensión, la estructura): rellénalos antes de ejecutarlo. Los prompts pertenecen a tu cuenta, y el que usaste por última vez vuelve a estar seleccionado la próxima vez que se abra el diálogo.

<a id="managing-the-prompts-in-the-settings"></a>

### Gestionar los prompts en los ajustes

*Ajustes → Extension Settings → Lore Generator* enumera todos tus prompts de generación con la primera línea de cada uno. Selecciona uno para editar su texto debajo de la lista. **Nuevo** añade un prompt vacío con el nombre que indiques, **Renombrar** cambia el nombre (el prompt conserva su lugar y sigue siendo el último usado si lo era), **Duplicar** copia el prompt seleccionado justo debajo de él como *nombre (copy)*, y **Eliminar** lo quita tras preguntar; al eliminar el último, vuelve el prompt integrado `DEFAULT`. Como los demás ajustes, los cambios se almacenan al pulsar **Guardar** en la página de ajustes.

<a id="generation-and-compaction"></a>

## Generación y compactación

El lado derecho tiene dos pestañas.

**Generación** - **Ejecutar la generación** envía el lore seguido del prompt de generación. La respuesta aparece a medida que se escribe, con el razonamiento del modelo (cuando lo da) en una sección *Proceso de razonamiento* encima. **Detener** (en lugar de *Ejecutar la generación*) la termina antes de tiempo; lo escrito hasta ese momento se conserva.

**Compactación** - disponible cuando ya hay una generación. **Ejecutar la compactación** envía el mismo lore seguido del prompt de compactación, con el texto generado dentro, y el modelo lo condensa en una entrada compacta. El prompt de compactación se define en *Ajustes → Extension Settings → Lore Generator*; cuando está vacío, se usa el integrado (elimina la prosa y conserva los hechos). Volver a ejecutar la generación descarta la compactación.

![La compactación de una entrada generada](../../images/plugin-loregenerator-compaction.png)

Mientras el modelo trabaja, todos los controles quedan bloqueados salvo **Detener**; tampoco puedes cerrar el diálogo.

<a id="remembered-per-entry"></a>

### Recordado por entrada

Cuando usas **Copiar a la entrada de lore**, las opciones de esa generación se almacenan con la entrada: el texto del prompt, de qué prompt guardado procede, las opciones de lore y de entradas y las categorías de nombres marcadas. Al volver a abrir el generador para esa entrada se restauran, con prioridad sobre el último prompt que usaste y tus categorías de nombres guardadas. Una entrada en la que nunca se generó nada se abre con los valores predeterminados habituales. Las opciones pertenecen a la entrada, así que viajan con las copias de seguridad y las exportaciones del lorebook.

<a id="tools"></a>

### Herramientas

Cuando hay instalada una suite de [herramientas para el modelo](tools.md) (nombres del [Name generator](name-generator.md) o del [Name provider](name-provider.md), lugares del [Place provider](place-provider.md)), la fila superior tiene un botón **Herramientas**. Abre la ventana donde eliges qué suites, y de las que tienen categorías cuáles, puede usar el modelo; véase [Herramientas para el modelo](tools.md) para saber cómo funciona. Mientras haya algo marcado, el modelo puede llamar a las herramientas durante la generación (no durante la compactación), y la indicación de cada suite que recibe se añade al final del prompt de generación. La elección se guarda con tu cuenta y con la entrada.

<a id="attachments"></a>

### Adjuntos

Debajo del prompt puedes añadir archivos para que el modelo los mire: imágenes de referencia, un mapa, una ficha de personaje. Suéltalos en el área de subida, elígelos o pégalos en el prompt con Ctrl+V (una captura de pantalla o un archivo copiado se convierte en adjunto; el texto pegado se inserta como de costumbre). Hasta 20 MB cada uno. Se enumeran con su nombre, tipo y tamaño, y el botón de la papelera quita uno. Se envían con la generación, no con la compactación, y solo puedes añadirlos y eliminarlos mientras no hay ninguna generación en curso.

Que el modelo pueda usarlos depende del modelo y del [proveedor de inferencia](../inference-providers.md): las imágenes se envían como imágenes, el audio solo como WAV o MP3, y los demás archivos como archivos. Cuando el proveedor rechaza un adjunto, recibes un mensaje y no se genera nada.

<a id="copying-the-result"></a>

## Copiar el resultado

**Copiar a la entrada de lore** está disponible cuando la compactación tiene un resultado. El texto compactado pasa a ser el **contenido** de la entrada, y el texto generado antes de la compactación pasa a su **nota**. Ambos se reemplazan. Si la compactación es un único bloque de código (el prompt integrado lo pide, para que el texto sea fácil de copiar), se quita el bloque de código que lo rodea. El lorebook se actualiza y el diálogo permanece abierto; **Salir** lo cierra.
<a id="commands"></a>

## Comandos

El generador también funciona sin el diálogo, como tres [comandos](../commands/index.md) para la línea de comandos y para los [agentes](../agents.md). Hacen los mismos dos pasos que el diálogo y, como él, no almacenan nada: devuelven el texto, y ponerlo en una entrada (lo que hace **Copiar a la entrada de lore**) corresponde a quien llama, de modo que los tres solo leen. El lorebook y la entrada se indican por número, como en `/list-lorebooks` y `/list-lore-entries`; el modelo es tu modelo y protocolo predeterminados.

| Comando | Qué hace |
|---|---|
| `/list-lore-templates [template]` | Enumera tus prompts de generación guardados (nombre, longitud, comienzo del texto) y el último usado. Con un nombre devuelve el texto completo de ese prompt. |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | Genera un texto con el lore del lorebook, lo compacta (como `/compact-lore-entry`) y devuelve el texto compactado; con `compact` `false` devuelve el texto generado tal cual. El texto enviado es una plantilla seguida del prompt de quien llama (véase más abajo). Con `images` el modelo también mira imágenes, como con los adjuntos del diálogo. |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | Compacta el texto con el mismo lore y devuelve el resultado, sin el bloque de código alrededor. |

La entrada a la que va destinado el texto decide qué lore ve el modelo. Indica su handle o su número como `entry` (y el `lorebook` en el que está, por handle o número, cuando das el número) y el lore es el mismo que en el diálogo: con `limit` `UP_TO_POSITION` (el valor predeterminado) las entradas anteriores a ella, nunca la entrada misma. Una entrada que aún no existe no tiene número: indica en su lugar el `order` que tendrá (el `order` de `/list-lore-entries`, el menor va primero) y el modelo ve las entradas anteriores a ese orden; sin ninguno de los dos, el texto se escribe para una entrada nueva después de todas las demás. `scope` es `CURRENT_LOREBOOK` (el valor predeterminado) o `ALL_LORE`, `limit` es `UP_TO_POSITION` o `ALL_ENTRIES`, como en el diálogo.

Una generación es tan buena como su prompt, así que el comando parte siempre de uno de tus prompts de generación guardados (véase [Prompts](#prompts)): el que se nombra en `template`, o el último usado cuando no se nombra ninguno. El `prompt` de quien llama lo sigue bajo el encabezado *Task for this entry* y es donde van el tema, los hechos, la extensión y las secciones, que es lo que pide la plantilla. `template` `none` envía solo el prompt, para quien ha escrito él mismo el prompt completo, por ejemplo tras obtener el texto de una plantilla con `/list-lore-templates` y editarlo. Un comando al que se llama con una plantilla y sin prompt envía solo la plantilla.

Los `images` de `/generate-lore-entry` son las imágenes que el diálogo adjuntaría a la generación. Un [agente](../agents.md) pasa una lista de rutas de archivos de imagen de su espacio de trabajo (`/refs/map.png`; como máximo 8, PNG, JPEG, GIF o WebP, reducidas cuando son grandes), que colocas allí con **Subir archivo** en la pestaña Workspace. La barra de comandos no tiene forma de nombrar una imagen, así que `images` es para agentes. Es tu modelo predeterminado el que mira las imágenes: si no admite imágenes, el comando falla y lo indica. Solo la generación admite imágenes, como en el diálogo; la compactación trabaja solo con el texto.

El parámetro `compact` de `/generate-lore-entry` es `true` por defecto: el comando genera y compacta en una sola llamada, de modo que un [agente](../agents.md) necesita un único comando y no puede olvidar el segundo paso. Pasa `compact` `false` para obtener el texto generado largo (por ejemplo para revisarlo o editarlo), y ejecuta `/compact-lore-entry` sobre él más tarde.

Aquí el modelo no recibe herramientas. Quien quiera nombres los pide antes, con `/generate-names` del [Name generator](name-generator.md) o `/pick-real-names` del [Name provider](name-provider.md), y escribe en el prompt los que le gusten. Un agente también puede tomar el texto de una plantilla con `/list-lore-templates`, cambiarlo y pasar el resultado como prompt.

<a id="storage"></a>

## Almacenamiento

Los prompts y el prompt de compactación se almacenan con tus ajustes, así que las [copias de seguridad de la base de datos](../administration/database-backups.md) los incluyen. No se almacena nada con el lorebook; el texto generado existe en el diálogo solo hasta que lo copias.
