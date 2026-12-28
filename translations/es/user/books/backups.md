---
label: Copias de seguridad del libro
order: 50
---

# Copias de seguridad del libro

Una copia de seguridad de un libro es una instantánea de ese libro: sus ajustes y prompts, todas las partes de todas las ramas, los resúmenes, las etiquetas y el lorebook. Usa las copias de seguridad para volver a un estado anterior de la historia, para hacer una copia de un libro o para trasladar un libro a otra instalación de Marginalia o a otro usuario.

Las copias de seguridad de un libro son independientes de las [copias de seguridad de la base de datos](../administration/database-backups.md) que los administradores hacen de toda la instalación.

![La pestaña Backups de un libro](../../images/book-backups.png)

<a id="taking-a-backup"></a>

## Hacer una copia de seguridad

En la pestaña **Copias de seguridad** del libro, haz clic en **Hacer copia de seguridad**. La copia aparece al principio de la lista con su **Fecha**, el número de **Mensajes** (partes) que contiene y el número de **Imágenes** (las [imágenes de las partes](story-editor.md#images)) que usan sus partes.

Las copias de seguridad también pueden hacerse de forma automática, véase [más abajo](#automatic-backups).

Una copia de seguridad contiene todo el árbol de la historia, los resúmenes y las [anotaciones](annotations.md) de las partes; al restaurarla, al copiar un libro y al importar una copia de seguridad, las notas se recuperan.

<a id="the-history-of-the-parts"></a>

## El historial de las partes

Una copia de seguridad no contiene el [historial de versiones](version-history.md) de las partes a menos que lo pidas: marca **Incluir el historial de versiones** junto a **Hacer copia de seguridad** (al principio está desmarcado, porque el historial puede ocupar varias veces el tamaño de la historia). Al restaurar una copia de este tipo, ya sea como el libro o como una copia, las versiones vuelven con sus nombres, el razonamiento de las generadas y la papelera del historial; las versiones se recortan hasta el límite del libro al que llegan. Las copias de seguridad automáticas nunca incluyen el historial. Restaurar una copia sin historial da a cada parte una primera versión, como en un libro anterior al historial.

<a id="backups-and-folders"></a>

## Copias de seguridad y carpetas

Una copia de seguridad recuerda las [carpetas](folders.md) en las que estaba su libro, de la superior hacia abajo, cada una con su nombre, descripción, idioma y los ajustes de texto que establece. **Restore as new book** y **Clonar copia de seguridad** colocan el libro nuevo en la carpeta que indica la copia, si todavía la tienes; si no, en las carpetas con los mismos nombres (una que ya tengas se usa tal cual, y una que falte se crea con los ajustes que tenía). Una copia sin carpeta, o con carpetas que no se pueden crear, se restaura en el nivel superior. **Restaurar** sobre un libro (completa o solo los mensajes) mantiene el libro en su carpeta. Las etiquetas de una carpeta no están en la copia. Las copias más antiguas se restauran como antes.

<a id="pictures-in-a-backup"></a>

## Imágenes en una copia de seguridad

Una copia de seguridad recuerda **qué imágenes** tienen las partes (y sus pies de imagen), pero **no los archivos de imagen**. Así las copias, incluidas las automáticas, se mantienen pequeñas. Las imágenes permanecen en tus [Resources](../resources.md). Para llevar las imágenes con una copia, las empaquetas cuando la [exportas](#exporting-and-importing).

<a id="restoring-a-backup"></a>

## Restaurar una copia de seguridad

Haz clic en **Restaurar** junto a la copia de seguridad y elige:

| Opción | Qué se restaura |
|---|---|
| **Restauración completa** | Todo: nombre, descripción, publicación, prompts y demás ajustes del libro, etiquetas, modelo, protocolo, lorebook y todas las partes. |
| **Restaurar solo los mensajes** | Solo las partes (todas las ramas) y los resúmenes. Los ajustes, los prompts y el lorebook actuales del libro se quedan como están. |

!!!warning
Restaurar reemplaza **todas las partes** del libro por las de la copia de seguridad. Las partes escritas después de la copia se pierden.
Haz antes una copia de seguridad del estado actual si es posible que quieras recuperarlo.
!!!

La ventana del libro se cierra y se vuelve a abrir con el libro restaurado.

Las imágenes de las partes restauradas, y cualquier otro archivo al que apunten las partes (el audio de un [audiolibro](../extensions/audiobook.md), por ejemplo), son los que enumera la copia, siempre que todavía los tengas en [Resources](../resources.md). Un recurso que hayas eliminado desde entonces desaparece de la parte. Restaurar no recupera los archivos eliminados, salvo que la copia provenga de una exportación con los recursos que hayas [importado](#importing-a-backup).

El **modelo y el protocolo** se buscan entre tus proveedores de inferencia y protocolos: primero el mismo que figura en la copia, después uno con el mismo nombre. Si no existe ninguno de los dos, el libro conserva su modelo o protocolo actual.

Los **lorebooks** de la copia se comparan con los tuyos. Cuando existe un lorebook con el mismo nombre pero con otra identidad, Marginalia pregunta, para cada uno, si quieres **Vincular al existente** o **Crear nuevo** a partir de la copia. Los lorebooks que no tienes en absoluto pueden importarse (**Importar**) o dejarse fuera (**No importar**).

![Elegir qué hacer con los lorebooks](../../images/lorebook-import.png)

<a id="copying-a-book"></a>

## Copiar un libro

**Clonar copia de seguridad** crea un libro nuevo a partir de la copia, con el nombre que introduzcas. El libro original no cambia. Úsalo para probar algo radical con una copia del libro, o para empezar un libro nuevo con el mismo comienzo.

Si la copia apunta a recursos (imágenes, el audio de un audiolibro, otros archivos), Marginalia pregunta **Con recursos** o **Sin recursos**:

- *Con recursos* da al libro nuevo **sus propias copias** de ellos (los mismos archivos, entradas nuevas en [Resources](../resources.md)), de modo que eliminar o reemplazar una imagen en un libro no afecta al otro. Los recursos que hayas eliminado desde que se hizo la copia se omiten.
- *Sin recursos* clona solo el texto.

![Clonar con o sin recursos](../../images/backup-clone-images.png)
<a id="exporting-and-importing"></a>

## Exportar e importar

**Export** descarga la copia de seguridad como un archivo JSON (`<book name>_backup.json`). Guárdalo como copia adicional, o llévalo a otra instalación.

Si la copia de seguridad hace referencia a recursos, Marginalia pregunta si quieres empaquetarlos (las imágenes de las partes y cualquier otro archivo que mencionen sus datos, como el audio de un audiolibro):

![Exportar una copia de seguridad que contiene imágenes](../../images/backup-export-images.png)

- **Sin recursos** descarga el JSON de inmediato, como se ha descrito. Los recursos solo se mencionan en él.
- **Con recursos** empaqueta la copia de seguridad y todos sus recursos en un **archivo ZIP** (`<book name>_backup.zip`). Una barra de progreso muestra cuántos se han completado; el archivo se construye en disco, un archivo cada vez, de modo que incluso un libro con muchos archivos grandes no consume mucha memoria. El audiolibro de un libro largo ocupa cientos de megabytes: empaquétalo solo cuando lo necesites. Cuando esté listo, haz clic en **Descargar**. El archivo se conserva solo hasta que cierres ese cuadro de diálogo.

Si un recurso no se puede empaquetar porque lo eliminaste o falta su archivo, el cuadro de diálogo indica cuántos se han quedado fuera.

La casilla **Incluir los ajustes heredados en la exportación** (activada por defecto, junto a los botones de exportación) decide qué dice el archivo sobre los ajustes que el libro recibe de sus [carpetas](folders.md#where-the-settings-of-a-book-come-from). Si está activada, el idioma, la plantilla maestra, el punto de vista, el tiempo verbal, el estilo y los prompts que el libro no define por sí mismo se escriben en el archivo como valores propios, tomados de las carpetas en las que estaba el libro cuando se hizo la copia (primero la más cercana) y después de tus ajustes, de modo que el libro se lee igual en una instalación o una cuenta que no tenga esas carpetas ni esos ajustes; los valores predeterminados integrados no se escriben. Si está desactivada, el archivo contiene solo lo que el libro define por sí mismo. El archivo nunca indica en qué carpeta está el libro: dónde se archiva un libro es una decisión local. (La exportación de la historia, [Exportar un libro](export.md), escribe solo el texto y no incluye ajustes.)

El ZIP contiene `backup.json` (el mismo JSON), `resources.json` (la lista de recursos) y los archivos. No hace falta descomprimirlo: las dos formas de recuperar una copia de seguridad aceptan tanto el `.zip` como el `.json`.

Hay dos formas de recuperar un archivo de copia de seguridad:

- **Importar copia de seguridad** en la pestaña *Copias de seguridad* añade el archivo a la lista de copias de seguridad de **este libro**. No cambia nada hasta que lo *Restaurar*.
- **Importar copia de seguridad como libro nuevo** en la pestaña *Ajustes* crea un **libro nuevo** a partir del archivo.

Ambas aceptan un archivo `.json` o `.zip`. El archivo se sube al servidor y se lee desde allí, así que una copia de seguridad grande no supone ningún problema.

<a id="external-files"></a>

### Archivos externos

Los archivos que están en una [ubicación de almacenamiento](../administration/storage-locations.md) del administrador, como los vídeos, no se empaquetan en el ZIP. Este solo contiene las referencias a ellos, y Marginalia te indica cuántos son. Si se restaura en la misma instalación y por el mismo usuario, el libro vuelve a encontrar los archivos. En cualquier otro sitio donde se restaure el libro, estos archivos no estarán disponibles.

<a id="importing-a-backup"></a>

### Importar una copia de seguridad

Cuando el archivo es un ZIP con imágenes, las imágenes se añaden primero a tus [Recursos](../resources.md) y la copia de seguridad las usa después. Una imagen que ya tienes (el mismo archivo) no se almacena de nuevo: se usa la existente, de modo que importar tu propia exportación no añade nada. Un archivo JSON sin imágenes se importa tal cual.

Al importar **como libro nuevo**, el libro nuevo recibe **sus propias entradas** en Recursos, incluso cuando ya tienes las mismas imágenes: las entradas apuntan a los mismos archivos, por lo que no se usa el espacio en disco dos veces. Si el archivo no tiene imágenes (un JSON simple), el libro nuevo recibe copias de las imágenes que el archivo enumera y que todavía conservas; las que no tienes se omiten. Todo lo que haya en el archivo que no sea una imagen utilizable (que no sea PNG, JPEG, GIF o WebP, o que sea demasiado grande) se ignora.

<a id="importing-a-backup-as-a-new-book"></a>

### Importar una copia de seguridad como libro nuevo

1. Abre la pestaña **Ajustes** y haz clic en **Importar copia de seguridad como libro nuevo**.
2. Escribe el **Nombre del libro nuevo**: la subida se habilita en cuanto se rellena el nombre.
3. Sube el archivo de copia de seguridad.
4. Decide qué hacer con los lorebooks, si se te pregunta.

El libro nuevo aparece en la pestaña *Libros*.

<a id="deleting-backups"></a>

## Eliminar copias de seguridad

El botón de la papelera elimina una copia de seguridad de forma definitiva. Las copias de seguridad automáticas no rotan: permanecen hasta que las elimines.

<a id="automatic-backups"></a>

## Copias de seguridad automáticas

Marginalia puede hacer una copia de seguridad por su cuenta mientras escribes. Define el valor predeterminado para todos los libros en **Ajustes → General Settings → Backup Strategy**:

| Estrategia | |
|---|---|
| **Sin copias de seguridad** | Sin copias de seguridad automáticas. |
| **Tras N mensajes** | Una copia de seguridad después de cada *N* partes generadas. |
| **Tras N minutos** | Una copia de seguridad después de generar una parte, cuando hayan pasado al menos *N* minutos desde la última copia de seguridad automática. |

Para usar una estrategia distinta en un libro, marca **Ajuste propio de cada manuscrito** en su pestaña *Copias de seguridad* y elige allí la estrategia y el número. Al desmarcarlo, el libro vuelve al valor predeterminado de *Ajustes*.

Las copias de seguridad automáticas se hacen solo después de generar una parte, así que un libro que solo lees no recibe copias nuevas.

<a id="where-backups-are-stored"></a>

## Dónde se almacenan las copias de seguridad

Cada copia de seguridad es un archivo JSON en la carpeta de datos de Marginalia:

```
~/.marginalia/data/<your login>/backups/manuscripts/<book id>/
```

Con la [versión Docker](../getting-started/docker-server.md) esta carpeta es `./data/data/<login>/...` en el host. Los archivos no están en la base de datos, así que una [copia de seguridad de la base de datos](../administration/database-backups.md) no los contiene. Incluye la carpeta `.marginalia` completa en tus propias copias de seguridad.

Los archivos de imagen tampoco están en las copias de seguridad: están en la carpeta `data/<your login>/images`, junto a `backups`. Tampoco están en una [copia de seguridad de la base de datos](../administration/database-backups.md); consulta allí los detalles.
