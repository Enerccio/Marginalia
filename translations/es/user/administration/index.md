---
label: Administración
order: 910
icon: tools
---

# Administración

Los administradores gestionan la instalación de Marginalia: las cuentas de usuario, las copias de seguridad de la base de datos, la limpieza de los datos eliminados,
las actualizaciones y las extensiones. La primera cuenta, creada en el [primer arranque](../getting-started/first-start.md), es de administrador;
desde ella se puede convertir también a otros usuarios en administradores.

Los administradores son además usuarios normales con sus propios libros: no ven los libros, los lorebooks ni los ajustes de otros usuarios, solo los lorebooks y los protocolos que esos usuarios comparten con todo el mundo.

<a id="the-admin-page"></a>

## La página Admin

Los administradores tienen un botón **Admin** en la parte inferior del espacio de trabajo. En el [diseño para teléfono](../phone.md#administration) (una ventana
de menos de 768 píxeles de ancho) es la pestaña **Admin** del panel lateral. Abre la página de administración con estas pestañas:

| Pestaña | |
|---|---|
| **Users** | Crear, editar y eliminar cuentas, y dar [permisos](permissions.md) a los usuarios. Consulta [Usuarios](users.md). |
| **Database Backups** | Copias de seguridad de toda la base de datos, a petición o de forma programada, y su restauración. Consulta [Copias de seguridad de la base de datos](database-backups.md). |
| **Cleanup** | Eliminar de forma permanente los datos borrados. Consulta [Limpieza](cleanup.md). |
| **Resource Files** | Encontrar los archivos de recursos que ya nada utiliza, descargarlos en un ZIP y borrarlos del disco. Consulta [Archivos de recursos](resource-files.md). |
| **Help assistant** | El chat que responde preguntas a partir del manual: el modelo, los prompts y quién lo paga. Consulta [Asistente de ayuda](help-assistant.md). |
| **Agents** | El prompt de sistema y el prompt de compactación que siguen los agentes cuando ni ellos ni su usuario tienen uno propio. Si se deja vacío, se usa el prompt integrado; el icono de información tiene **Insert Default Template**, que lo rellena para que puedas editar una copia. Lo que los usuarios pueden hacer con los agentes depende de su [permiso](permissions.md). También está **Agents may send messages to the webhooks of users**: el servidor llama a la dirección que un usuario escribió en sus ajustes cuando un agente lo necesita y tiene la aplicación cerrada ([Cuando no estás](../agents.md#when-you-are-not-there)); desactívalo donde eso no sea aceptable. |
| **Statistics** | Si se registran o no las [estadísticas de escritura](../books/statistics.md), cuánto tiempo se conservan, y el borrado de las estadísticas de un usuario o de todos. Consulta [Estadísticas](statistics.md). |
| **Jobs** | El registro de todo lo que se ha pedido a una IA externa (quién, cuándo, qué llamadas y cómo terminaron), un filtro que borra a mano las entradas antiguas, y la página `/jobs` con los trabajos que se están ejecutando ahora. Consulta [Trabajos](jobs.md). |
| **GPUs** | Una sola tarjeta gráfica compartida por el modelo de lenguaje y los servidores de imagen y voz: las GPU, los bloqueos de GPU (cómo se carga cada modelo y cómo se libera de él la tarjeta) y los pasos que ejecutan, lo que cada GPU tiene cargado ahora y **Unload now**. Consulta [GPU](gpus.md). |
| **Update** | En un servidor Docker: la versión en ejecución, la versión más reciente de la rama que sigue el servidor y el botón que actualiza y reinicia Marginalia. Consulta [Actualizaciones](updates.md). |
| **API access** | Cómo pueden iniciar sesión los programas en la [API HTTP](../account.md#api-keys): **API keys**, el **Device login (OAuth)** (desactivado por defecto) y si **Every user may use the API** (desactivado: solo los administradores y los usuarios con el permiso *API access*), y cuánto duran los tokens de los dispositivos (**Access token lifetime**, **Refresh token lifetime**). Al desactivar una de estas vías, sus claves o dispositivos dejan de funcionar de inmediato; al volver a activarla, se recuperan. |
| **Extensions** | Instalar y quitar extensiones. Consulta [Gestión de extensiones](extensions.md). |

![La pestaña Agents de la página Admin](../../images/admin-agents.png)

![La pestaña API access de la página Admin con el inicio de sesión por dispositivo activado](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## La carpeta de datos

Todo lo que Marginalia guarda está en la carpeta `.marginalia` del directorio personal del usuario que lo ejecuta (`./data`
en el equipo anfitrión con la [instalación con Docker](../getting-started/docker-server.md)):

| Ruta | |
|---|---|
| `marginalia.sqlite` (con `-wal`, `-shm`) | La base de datos: usuarios, libros, lorebooks, ajustes, todo. |
| `secret.key` | Clave que cifra las claves de API guardadas en la base de datos. Se crea en el primer arranque y solo puede leerla su propietario (en Linux y macOS); sin ella, las claves de API guardadas no se pueden leer. Si otros usuarios del ordenador pueden leerla, el registro lo indica: `chmod 600 secret.key`. |
| `db-backups/` | [Copias de seguridad de la base de datos](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Copias de seguridad de libros](../books/backups.md) de cada usuario. |
| `extensions/` | Archivos JAR de las [extensiones](extensions.md) instaladas. |
| `update/` | Los archivos a través de los cuales se comunican Marginalia y el [vigilante de actualizaciones](updates.md#setting-up-the-watcher) de un servidor Docker: el estado, el registro de la última actualización y la solicitud. |
| `agent-workspaces/<agent id>/` | Los archivos de un [agente](../agents.md#the-working-copy) (sus notas e informes, que conserva entre ejecuciones). |
| `agent-runs/<run id>/` | Lo que guarda una ejecución de un agente: el estado inicial del libro (para mostrarte los cambios; se elimina junto con la copia de trabajo), los puntos de control y los hallazgos (se eliminan cuando la limpieza purga la ejecución). |
| `desktop/logs/` | Registros de la [aplicación de escritorio](../getting-started/desktop-app.md). |

Para hacer una copia de seguridad de una instalación completa, detén Marginalia y copia esta carpeta (incluido `secret.key`). Mientras esté en marcha, usa las
[copias de seguridad de la base de datos](database-backups.md) para la base de datos; las copias de seguridad de libros y las extensiones son archivos normales y se pueden
copiar en cualquier momento.
