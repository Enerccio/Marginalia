---
label: Ubicaciones de almacenamiento
order: 84
---

# Ubicaciones de almacenamiento

Marginalia guarda los archivos de sus usuarios en su [carpeta de datos](index.md#the-data-folder). Los archivos grandes, sobre todo los vídeos, pueden estar mejor en otro disco. Una **ubicación de almacenamiento** es una carpeta fuera de la carpeta de datos que abres a usuarios concretos. Las [extensiones](extensions.md) que trabajan con archivos grandes ofrecen las ubicaciones que un usuario puede utilizar; los archivos aparecen en los [recursos](../resources.md) del usuario como *Archivo externo*.

<a id="adding-a-location"></a>

## Añadir una ubicación

1. Abre la pestaña **Ubicaciones de almacenamiento** de la página de administración y haz clic en **Añadir ubicación**.
2. Introduce un **Nombre**, que es el que ven los usuarios, y la **Carpeta en el servidor**, con su ruta completa. La carpeta debe existir.
3. Elige el **Uso de los archivos**. No se puede cambiar más tarde.

    | | |
    |---|---|
    | **Gestionada** | Los archivos que suben los usuarios se escriben aquí, en una carpeta para cada usuario. Un usuario solo puede utilizar sus propios archivos. La pestaña [Archivos de recursos](resource-files.md) encuentra y elimina los que ya no usa nada. |
    | **Enlazada** | La carpeta ya contiene archivos, por ejemplo una colección de vídeos. Los usuarios pueden explorarlos y utilizarlos. Marginalia solo los lee: nunca escribe, mueve ni elimina nada aquí. |

4. Elige los **Usuarios que pueden usarla**. Esto vale también para los administradores: añádete tú mismo si quieres usar la ubicación.
5. **Probar** comprueba que la carpeta existe y se puede leer y, en una ubicación gestionada, que Marginalia puede escribir en ella. **Guardar** hace las mismas comprobaciones.

![Añadir una ubicación de almacenamiento](../../images/admin-storage-locations.png)

!!!warning
Todos los usuarios de una ubicación enlazada pueden ver y utilizar **todos los archivos de la carpeta y de sus subcarpetas**, excepto los ocultos (su nombre empieza por un punto). No se siguen los enlaces que salen de la carpeta.
!!!

La carpeta no puede ser la carpeta de datos de Marginalia, estar dentro de ella ni contenerla. Una carpeta gestionada no debe solaparse con la carpeta de otra ubicación, y dos instalaciones no pueden compartir una misma carpeta.

<a id="with-docker"></a>

## Con Docker

El contenedor solo ve las carpetas que montas en él. Añade cada una como volumen en `docker-compose.yml`, con `:ro` (solo lectura) para una ubicación enlazada:

```yaml
    volumes:
      - ./data:/var/marginalia/.marginalia
      - /mnt/disk2/marginalia-videos:/media/managed
      - /mnt/disk2/film-archive:/media/archive:ro
```

Reinicia el contenedor e introduce como carpeta la ruta **dentro del contenedor**: `/media/managed`, `/media/archive`.

Una carpeta gestionada debe poder escribirla el usuario `jetty` del contenedor. Marginalia no cambia el propietario de estas carpetas; hazlo una sola vez:

```sh
docker compose exec -u root marginalia chown jetty:jetty /media/managed
```

<a id="when-the-disk-is-not-there"></a>

## Cuando el disco no está

Los archivos de una ubicación que no está montada **no están disponibles**, pero no se pierden: los libros y los recursos siguen apuntando a ellos y vuelven a funcionar en cuanto el disco regresa. *Archivos de recursos* omite la ubicación mientras tanto.

Marginalia coloca un pequeño archivo llamado `.storage-location` en una carpeta gestionada. Si falta, se considera que el disco no está montado y no se escribe nada, de modo que las subidas nunca acaban en un punto de montaje vacío. Deja el archivo donde está y muévelo junto con la carpeta cuando la cambies de sitio.

<a id="changing-and-removing-a-location"></a>

## Modificar y eliminar una ubicación

- **Mover la carpeta**: muévela con todo su contenido, luego edita la ubicación e introduce la nueva carpeta. Los archivos se encuentran allí.
- **Quitar a un usuario de la lista**: los archivos que usa de la ubicación dejan de estar disponibles para él, y para los lectores de sus libros publicados, hasta que lo vuelvas a añadir.
- **Eliminar una ubicación** no borra ningún archivo. El mensaje indica cuántos de sus archivos están en uso; dejan de estar disponibles. Añade una ubicación con la misma carpeta y el mismo uso de los archivos para recuperarlos.

<a id="backups"></a>

## Copias de seguridad

Los archivos externos no están en ninguna copia de seguridad que haga Marginalia: ni en una [copia de seguridad de un libro](../books/backups.md#external-files) ni en una [copia de seguridad de la base de datos](database-backups.md). Haz tú mismo copia de seguridad de las carpetas.
