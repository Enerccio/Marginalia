---
label: Archivos de recursos
order: 85
---

# Archivos de recursos

Los archivos de los [recursos](../resources.md) (las imágenes que los usuarios adjuntan a las partes de la historia, los archivos subidos) se guardan en la
carpeta de datos de cada usuario, en `data/<login>/images` y `data/<login>/resources`. Eliminar un recurso, o reemplazar su
contenido, solo cambia la base de datos: el archivo permanece en el disco, y ni la [limpieza](cleanup.md) ni ningún otro proceso
lo elimina. **Archivos de recursos** encuentra los archivos que ya no usa nada, permite descargarlos y los elimina del
disco para recuperar el espacio.

<a id="cleaning-up-the-files"></a>

## Limpiar los archivos

1. Abra la pestaña **Resource Files** de la página de administración y haga clic en **Analizar archivos**. Una barra de progreso muestra las carpetas que se van leyendo.
   No se modifica nada.
2. La tabla enumera los archivos **a los que no apunta ningún recurso**: la ruta (`<user folder>/images/<file>`), el tamaño y la fecha de su
   última modificación. Todos aparecen marcados. Desmarque lo que quiera conservar; **Seleccionar todo** y **No seleccionar nada** cambian todos
   a la vez, y la flecha de la cabecera de la primera columna hace lo mismo. Una línea sobre la tabla indica cuántos de los archivos
   no se usan, su tamaño y cuántos están marcados.
3. Si lo desea, haga clic en **Descargar como ZIP** para obtener los archivos marcados en un solo archivo comprimido (las entradas se nombran por su ruta), o en la
   flecha de una fila para descargar un único archivo. Esa es la copia de seguridad que conviene guardar antes de eliminar.
4. **Eliminar la selección** borra del disco los archivos marcados tras pedirle confirmación. **Cerrar** vacía la tabla sin
   eliminar nada.

![La pestaña Resource Files tras un análisis](../../images/admin-resource-files.png)

!!!warning
Los archivos eliminados no se pueden recuperar. Si tiene dudas, descárguelos antes como ZIP.
!!!

<a id="what-counts-as-used"></a>

## Qué se considera en uso

Un archivo está en uso cuando **cualquier recurso de cualquier usuario apunta a él**, incluso uno eliminado: un recurso de la
[papelera](../trash.md) puede restaurarse, y su imagen debe volver a funcionar. Por eso los archivos de los recursos eliminados aparecen en la lista
solo después de que la [limpieza](cleanup.md) haya quitado los recursos de la base de datos, junto con los archivos de contenido que se
reemplazó (el archivo antiguo se queda) y los archivos que dejaron las subidas fallidas.

Los archivos se comparan por nombre (un identificador aleatorio), en las carpetas de todos los usuarios, también en las carpetas `<login>-deleted` de
los usuarios eliminados: sus archivos siguen *en uso* hasta que la limpieza purga al usuario y sus recursos.

También se analizan los archivos que Marginalia guardó en las [ubicaciones de almacenamiento](storage-locations.md) administradas; la tabla muestra el nombre de
la ubicación delante de la ruta. Un archivo de ese tipo aparece en la lista cuando tiene una hora de antigüedad, de modo que una subida que aún está en curso no corre peligro. Las ubicaciones
vinculadas, y las ubicaciones cuyo disco no está presente, nunca se tocan.

Por lo demás, solo se leen las carpetas `images` y `resources` de las carpetas de la carpeta de datos, nada más (las copias de seguridad de la base de datos,
los espacios de trabajo de los agentes y similares no se tocan).

Un archivo que un usuario sube después del análisis no se elimina: **Eliminar la selección** vuelve a leer la base de datos y conserva los archivos a los que
ya apunten recursos en ese momento (el mensaje indica cuántos archivos se conservaron).

El análisis lee la carpeta de datos, lo que puede tardar un rato si hay muchos archivos; **Detener** en la barra de progreso lo cancela.
