---
label: Administración
order: 910
icon: tools
---

# Administración

Los administradores gestionan la instalación de Marginalia: las cuentas de usuario, las copias de seguridad de la base de datos, la limpieza de los datos eliminados, las actualizaciones y las extensiones. La primera cuenta, creada en el [primer inicio](../getting-started/first-start.md), es de administrador; esa cuenta puede convertir también a otros usuarios en administradores.

Los administradores son también usuarios normales con sus propios libros: no ven los libros, los lorebooks ni los ajustes de los demás usuarios, solo los lorebooks y los protocolos que esos usuarios comparten con todo el mundo.

<a id="the-admin-page"></a>

## La página de administración

Los administradores tienen un botón **Administración** en la parte inferior del espacio de trabajo. En el [diseño para teléfono](../phone.md#administration) (una ventana de menos de 768 píxeles de ancho) es la pestaña **Administración** del panel lateral. Abre la página de administración con estas pestañas:

| Pestaña | |
|---|---|
| **Usuarios** | Crear, editar y eliminar cuentas, y dar [permisos](permissions.md) a los usuarios. Consulta [Usuarios](users.md). |
| **Copias de seguridad de la base de datos** | Copias de seguridad de toda la base de datos, a petición o programadas, y su restauración. Consulta [Copias de seguridad de la base de datos](database-backups.md). |
| **Limpieza** | Eliminar de forma permanente los datos borrados. Consulta [Limpieza](cleanup.md). |
| **Archivos de recursos** | Encontrar los archivos de recursos que ya no usa nada, descargarlos como ZIP y borrarlos del disco. Consulta [Archivos de recursos](resource-files.md). |
| **Ubicaciones de almacenamiento** | Carpetas fuera de la carpeta de datos para archivos grandes, como vídeos, y quién puede usarlas. Consulta [Ubicaciones de almacenamiento](storage-locations.md). |
| **Asistente de ayuda** | El chat que responde preguntas a partir del manual: el modelo, los prompts y quién lo paga. Consulta [Asistente de ayuda](help-assistant.md). |
| **Agentes** | El prompt de sistema y el prompt de compactación que siguen los agentes cuando ni ellos ni su usuario tienen uno propio. Vacío significa el prompt integrado; el icono de información tiene **Insertar la plantilla predeterminada**, que lo rellena para que puedas editar una copia. Lo que los usuarios pueden hacer con los agentes es su [permiso](permissions.md). También **Los agentes pueden enviar mensajes a los webhooks de los usuarios**: el servidor llama a la dirección que un usuario escribió en sus ajustes cuando un agente lo necesita y tiene la aplicación cerrada ([Cuando no estás](../agents.md#when-you-are-not-there)); desactívalo donde eso no sea aceptable. |
| **Comandos de los agentes** | Qué comandos se pueden dar a cada tipo de agente: una pestaña para **Agentes de libros** (todos los comandos por defecto) y otra para **Agentes de lorebooks** (por defecto, los comandos de los lorebooks y de las extensiones que trabajan con lorebooks). Marca un comando para ofrecerlo a ese tipo de agente, por ejemplo un generador de nombres a los agentes de lorebooks, o desmárcalo para que no lo tengan; los comandos que solo funcionan juntos (una lista de categorías de nombres y el generador de nombres) se marcan y se desmarcan a la vez; un agente sigue recibiendo solo los comandos que permite su propia lista. Lo que marques o desmarques se mantiene así, también cuando la extensión del comando se vuelve a instalar o se actualiza; el botón de restablecer devuelve al comando su valor predeterminado. |
| **Estadísticas** | Si se registran o no las [estadísticas de escritura](../books/statistics.md), cuánto tiempo se conservan, y cómo borrar las estadísticas de un usuario o de todo el mundo. Consulta [Estadísticas](statistics.md). |
| **Tareas** | El registro de todo lo que se pidió a una IA externa (quién, cuándo, qué llamadas, cómo terminaron), un filtro que borra a mano las entradas antiguas, y la página `/jobs` con las tareas que se están ejecutando ahora. Consulta [Tareas](jobs.md). |
| **GPU** | Una tarjeta gráfica compartida por el modelo de lenguaje y los servidores de imagen y voz: las GPU, los bloqueos de GPU (cómo se carga cada modelo y se libera la tarjeta de él) y los pasos que ejecutan, qué contiene cada GPU ahora y **Descargar ahora**. Consulta [GPU](gpus.md). |
| **Actualizar** | En un servidor Docker: la versión en ejecución, la versión más reciente de la rama que sigue el servidor y el botón que actualiza y reinicia Marginalia. Consulta [Actualizaciones](updates.md). |
| **Acceso a la API** | Cómo pueden iniciar sesión los programas en la [API HTTP](../account.md#api-keys): **Claves de API**, el **Inicio de sesión de dispositivos (OAuth)** (desactivado por defecto) y si **Todos los usuarios pueden usar la API** (desactivado: solo los administradores y los usuarios con el permiso *Acceso a la API*), y cuánto duran los tokens de los dispositivos (**Access token lifetime**, **Refresh token lifetime**). Desactivar una vía detiene al instante sus claves o dispositivos; volver a activarla los recupera. |
| **Extensiones** | Instalar y quitar extensiones. Consulta [Gestión de extensiones](extensions.md). |

![La pestaña Agentes de la página de administración](../../images/admin-agents.png)

![La pestaña Comandos de los agentes: el generador de nombres marcado para los agentes de lorebooks](../../images/admin-agent-commands.png)

![La pestaña Acceso a la API de la página de administración con el inicio de sesión de dispositivos activado](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## La carpeta de datos

Todo lo que almacena Marginalia está en la carpeta `.marginalia` del directorio personal del usuario que lo ejecuta (`./data` en el equipo anfitrión con la [instalación con Docker](../getting-started/docker-server.md)):

| Ruta | |
|---|---|
| `marginalia.sqlite` (con `-wal`, `-shm`) | La base de datos: usuarios, libros, lorebooks, ajustes, todo. |
| `secret.key` | Clave que cifra las claves de API en la base de datos. Se crea en el primer inicio y solo puede leerla su propietario (en Linux y macOS); sin ella no se pueden leer las claves de API guardadas. Si otros usuarios del ordenador pueden leerla, el registro lo indica: `chmod 600 secret.key`. |
| `db-backups/` | [Copias de seguridad de la base de datos](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Copias de seguridad de libros](../books/backups.md) de cada usuario. |
| `extensions/` | Los JAR de las [extensiones](extensions.md) instaladas. |
| `update/` | Los archivos mediante los cuales se comunican Marginalia y el [vigilante de actualizaciones](updates.md#setting-up-the-watcher) de un servidor Docker: el estado, el registro de la última actualización, la petición. |
| `agent-workspaces/<agent id>/` | Los archivos de un [agente](../agents.md#the-working-copy) (sus notas e informes, que conserva entre ejecuciones). |
| `agent-runs/<run id>/` | Lo que conserva una ejecución de un agente: el principio del libro (para mostrarte los cambios, se elimina junto con la copia de trabajo), los puntos de control y los hallazgos (se eliminan cuando la limpieza purga la ejecución). |
| `desktop/logs/` | Registros de la [aplicación de escritorio](../getting-started/desktop-app.md). |

Para hacer una copia de seguridad de toda una instalación, detén Marginalia y copia esta carpeta (incluido `secret.key`). Mientras se está ejecutando, usa las [copias de seguridad de la base de datos](database-backups.md) para la base de datos; las copias de seguridad de libros y las extensiones son archivos normales y se pueden copiar en cualquier momento.
