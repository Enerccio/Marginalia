---
label: Aplicación de escritorio
order: 100
---

# Aplicación de escritorio

La aplicación de escritorio es una versión autónoma de Marginalia para un solo ordenador. Incluye su propio entorno de ejecución de Java y su propio servidor, escucha únicamente en tu ordenador y se abre en tu navegador predeterminado.

<a id="download"></a>

## Descarga

Descarga el instalador o el archivo comprimido para tu sistema desde la
[página de versiones](https://github.com/Enerccio/Marginalia/releases). Para cada sistema se publican cuatro variantes:

| Archivo | Contenido |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | El instalador: `.deb` en Linux (Debian, Ubuntu y derivados), `.dmg` en macOS, `.msi` en Windows |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | El mismo instalador **con todos los [plugins](../extensions/index.md) integrados** ya instalados (véase más abajo) |
| `marginalia-<version>-<os>-<arch>-app` | La aplicación: `Marginalia.app` en macOS, `Marginalia.exe` en Windows, `bin/Marginalia` en Linux |
| `marginalia-<version>-<os>-<arch>` | Una carpeta portátil que se inicia con un script, con [opciones](#options) de línea de comandos |

Hay versiones disponibles para Windows x64, macOS (Apple Silicon e Intel) y Linux (x64 y arm64). `<arch>` en el nombre del archivo es `x86_64` para procesadores Intel y AMD de 64 bits (Windows, macOS Intel, Linux) y `aarch64` para ARM (Apple Silicon, Linux arm64).

**Comprobar una descarga (opcional).** GitHub certifica cada archivo: un registro firmado que acredita que lo generó la propia compilación del repositorio de Marginalia, y a partir de qué commit. Con la [herramienta de línea de comandos de GitHub](https://cli.github.com/):

```sh
gh attestation verify marginalia-1.13.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

Muestra *Verification succeeded* si el archivo es exactamente el que generó la compilación, y falla si ha sido modificado.

<a id="install-and-start"></a>

## Instalación e inicio

+++ macOS
Con el instalador: abre el `.dmg` y arrastra *Marginalia* a *Aplicaciones*. Con el archivo comprimido:

1. Extrae el archivo y mueve `Marginalia.app` a *Aplicaciones*.
2. Ábrela. La aplicación está firmada por su desarrollador. Cuando una versión también está notarizada por Apple, su `.dmg` se abre sin ninguna pregunta. En caso contrario (una versión antigua o una que no está notarizada), macOS se niega a abrirla la primera vez: abre *Ajustes del Sistema → Privacidad y seguridad*, desplázate hasta el mensaje sobre Marginalia y haz clic en *Abrir de todos modos*, o ejecuta:

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
Con el instalador: ejecuta el `.msi`. Se instala para tu usuario (no hacen falta derechos de administrador), añade Marginalia al menú Inicio y al escritorio, y un `.msi` más reciente actualiza la versión instalada (tus datos permanecen en `.marginalia`). Con el archivo comprimido:

1. Extrae el archivo.
2. Ejecuta `Marginalia\Marginalia.exe`.
3. Es posible que SmartScreen avise de un editor desconocido. Haz clic en *Más información* → *Ejecutar de todas formas*.
+++ Linux
Con el `.deb` (Debian, Ubuntu y derivados):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

Se instala en `/opt/marginalia` y añade *Marginalia* al menú de aplicaciones; `sudo apt remove marginalia` lo desinstala (tus datos en `~/.marginalia` se conservan). Con el archivo comprimido:

1. Extrae el archivo.
2. Ejecuta `Marginalia/bin/Marginalia`.
+++ Carpeta portátil
1. Extrae el archivo.
2. Ejecuta `bin/marginalia` (`bin\marginalia.bat` en Windows).
+++

El inicio tarda unos segundos. Después, Marginalia se abre en tu navegador en `http://127.0.0.1:8765` y muestra el cuadro de diálogo del [primer inicio](first-start.md).

<a id="installer-with-the-plugins"></a>

### Instalador con los plugins

El instalador **completo** (`-full` en el nombre del archivo) es la misma aplicación e incluye todos los plugins que forman parte de Marginalia (los proveedores de Anthropic y Google, Reviewer, Beta Readers, Side Query, Arc Outline, los generadores y el resto). La primera vez que se inicia Marginalia, los plugins se copian en `~/.marginalia/extensions` y aparecen en *Admin → Extensions*; con el instalador simple, los instalas tú mismo allí, uno por uno.

- Un plugin se instala una sola vez. Si lo eliminas en *Admin → Extensions*, permanece eliminado, también después de actualizar a una versión más reciente de Marginalia (que trae los plugins más nuevos y los coloca junto a los antiguos; Marginalia usa el más reciente y conserva los JAR anteriores en `extensions/old-versions`). Un plugin que sea nuevo en una actualización sí se instala.
- Instalar el instalador completo sobre el simple (o al revés) conserva tus datos y ajustes, y lo mismo ocurre con cada actualización.
- El instalador simple no elimina plugins. Los plugins que hayas instalado tú mismo nunca se tocan.

<a id="tray-icon"></a>

## Icono de la bandeja

Mientras se ejecuta, Marginalia muestra su icono (una página de manuscrito con un pequeño árbol ramificado en el margen) en la bandeja del sistema (en la barra de menús en macOS). Su menú tiene dos opciones:

- **Open Marginalia**: vuelve a abrir Marginalia en el navegador, por ejemplo después de cerrar la pestaña.
- **Quit Marginalia**: detiene el servidor. Cerrar la pestaña del navegador no detiene Marginalia.

Si inicias la aplicación por segunda vez mientras ya se está ejecutando, solo se abre en el navegador.

![El icono de la bandeja y su menú](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## Dónde están tus datos

| Qué | Dónde |
|---|---|
| Base de datos, copias de seguridad, extensiones | `~/.marginalia` (`%USERPROFILE%\.marginalia` en Windows) |
| Registros | `~/.marginalia/desktop/logs/marginalia.log` (la ejecución anterior se conserva como `marginalia.log.1`) |

Para trasladar Marginalia a otro ordenador, ciérrala y copia la carpeta `.marginalia` (con `secret.key`, que descifra las claves de API guardadas). Antes de hacer cambios importantes, haz una [copia de seguridad de la base de datos](../administration/database-backups.md).

<a id="options"></a>

## Opciones

El lanzador portátil acepta estas opciones:

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning Otras direcciones
Con `--host 0.0.0.0` (u otra dirección) Marginalia es accesible desde tu red mediante HTTP sin cifrar. Para acceder desde otros dispositivos, usa en su lugar el [servidor](docker-server.md) tras HTTPS.
!!!

<a id="updating"></a>

## Actualización

Cierra Marginalia, sustituye la aplicación (o la carpeta portátil) por la nueva versión y vuelve a iniciarla. Tus datos permanecen en `.marginalia` y se actualizan automáticamente en el primer inicio; antes de que cambie la estructura de la base de datos, Marginalia guarda una [copia](../administration/database-backups.md#copy-before-an-upgrade) en `db-backups`. Las extensiones se compilan para una versión concreta de Marginalia, así que actualízalas al mismo tiempo (véase [Gestión de extensiones](../administration/extensions.md)).

<a id="uninstalling"></a>

## Desinstalación

Elimina la aplicación o la carpeta. Para eliminar también tus datos, borra la carpeta `.marginalia`.
