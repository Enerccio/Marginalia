---
label: Recursos
order: 960
icon: image
---

# Recursos

La pestaña **Recursos** muestra la lista de los archivos que has subido a Marginalia: las
[imágenes de las partes](books/story-editor.md#images) de tus libros y el audio que extensiones como
[Audiobook](extensions/audiobook.md) guardan junto con ellas. Es el lugar para volver a encontrar un archivo, escuchar un audio,
descargarlo, sustituirlo por uno mejor sin tocar los libros que lo usan y deshacerte de lo que ya
no necesitas.

![La pestaña Recursos](../images/resources-tab.png)

Los archivos se agrupan según lo que los usa: cada fila de la tabla es un objeto (por ejemplo, una parte de un libro,
`ChatMessage #123`) con el número de sus archivos, su tamaño total y la fecha del más reciente. Haz clic en la flecha de la
fila para abrir el objeto y ver sus archivos. La tabla se carga a medida que te desplazas y que abres un grupo, de modo que sigue siendo rápida
incluso con miles de archivos. Haz clic en el encabezado de una columna para ordenar por ella; los grupos y los archivos que contienen la siguen. Por defecto,
los más recientes aparecen primero.

| Fila / columna | |
|---|---|
| **Usado por** | El objeto al que se añadieron los archivos. *nada* agrupa los archivos que no usa nada. *(gone)* junto al nombre significa que el objeto se eliminó o ya no existe; probablemente los archivos ya no hacen falta: la [limpieza](administration/cleanup.md) del administrador los elimina cuando nada más los usa. Dentro de un grupo: una pequeña vista previa de una imagen y el nombre del archivo tal como se subió. |
| **Tipo** | El tipo del archivo, p. ej. `image/png`. *Archivo externo* indica un archivo que no está en la carpeta de datos sino en una [ubicación de almacenamiento](administration/storage-locations.md) del administrador; no se puede abrir mientras ese disco no esté disponible. |
| **Tamaño** | El tamaño del archivo; en un grupo, la suma de sus archivos. |
| **Creado** | Cuándo se subió el archivo; en un grupo, el del archivo más reciente. |

Esta es una nota que se guarda para ti. Una imagen sigue funcionando después de que desaparezca la parte a la que se añadió, y la misma imagen puede
ser usada por varias partes (por ejemplo, después de [ramificar](books/branches-and-story-tree.md)
la historia, la rama tiene las mismas imágenes que la parte de la que se creó); la limpieza conserva un archivo mientras alguna parte
lo siga usando.

<a id="play"></a>

## Reproducir

Un archivo de tipo audio (`audio/mpeg`, `audio/wav`...) tiene un botón **Reproducir** (triángulo) delante de los demás botones.
Reproduce el archivo en la página; mientras suena, el botón se convierte en **Pausa**, y vuelve a ser Reproducir cuando lo detienes o
termina el audio. Solo se reproduce un archivo a la vez: al iniciar otro, se detiene el que estaba sonando.

<a id="download"></a>

## Descargar

El botón de descarga (flecha hacia abajo) de la fila guarda el archivo en tu ordenador.

<a id="replace-the-content"></a>

## Sustituir el contenido

El botón de subida de la fila abre un cuadro de diálogo donde eliges un archivo nuevo. El nuevo contenido se guarda como un archivo nuevo y
la entrada pasa a apuntar a él, de modo que **todo lo que usa la entrada muestra el nuevo contenido**; no tienes que cambiar
las partes. Úsalo para cambiar una imagen por una versión mejor o para corregir una subida equivocada.

- Una imagen solo puede sustituirse por otra imagen (PNG, JPEG, GIF o WebP, de hasta 10 MB, igual que al
  [añadir imágenes](books/story-editor.md#images)).
- El nombre de la entrada pasa a ser el del nuevo archivo.
- El archivo anterior no se elimina de la carpeta de datos; consulta [más abajo](#what-delete-does).
- El archivo nuevo de una entrada externa se guarda en la carpeta de datos; el archivo externo se deja tal como está.

![Sustituir el contenido de un recurso](../images/resources-replace.png)

<a id="deleting"></a>

## Eliminar

El botón de la papelera de la fila elimina un archivo. Para eliminar varios, márcalos en la primera columna y elige
**Eliminar la selección** encima de la tabla. Marcar un grupo (la fila de un objeto) elimina todos sus archivos. La casilla del encabezado selecciona todos los grupos. Marginalia pide confirmación antes de eliminar.

<a id="what-delete-does"></a>

### Qué hace eliminar

- El archivo desaparece de la tabla y de las partes que lo usan: una parte simplemente deja de mostrar la imagen. El texto,
  los resúmenes y las exportaciones de la parte no cambian.
- La entrada solo se **marca como eliminada**. La [limpieza](administration/cleanup.md) de la administración la elimina
  definitivamente de la base de datos.
- **El archivo permanece en la carpeta de datos** (`data/<your login>/images`), también después de la limpieza. Eliminar un recurso
  no libera espacio en disco por sí mismo: un administrador elimina los archivos que ya no usa nada en la pestaña
  [Resource Files](administration/resource-files.md) de la administración.
- Hasta que la limpieza elimine la entrada, puedes recuperarla desde la [papelera](trash.md): el archivo sigue en la carpeta de datos,
  así que la imagen vuelve a funcionar. Después de la limpieza, solo una [copia de seguridad de toda la base de datos](administration/database-backups.md)
  hecha antes contiene la entrada; el archivo en sí sigue en la carpeta.
