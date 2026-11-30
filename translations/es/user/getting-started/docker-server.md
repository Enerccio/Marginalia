---
label: Servidor (Docker)
order: 90
---

# Servidor (Docker)

Ejecuta Marginalia como servidor cuando lo usen varias personas o cuando quieras abrirlo desde otros dispositivos. Cada usuario
tiene sus propios libros, lorebooks, proveedores de inferencia y protocolos.

<a id="requirements"></a>

## Requisitos

- [Docker](https://docs.docker.com/get-docker/) con Docker Compose
- Alrededor de 1 GB de memoria para Marginalia
- Para el acceso por internet: un dominio y un proxy inverso con HTTPS (consulta [más abajo](#https-and-reverse-proxy))

<a id="install"></a>

## Instalación

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
docker compose up -d
```

El primer `docker compose up` construye la imagen a partir del código fuente, lo que tarda unos minutos. Después, Marginalia escucha en el puerto
**8080**. Abre `http://<server>:8080` y crea la cuenta de administrador (consulta [Primer inicio](first-start.md)).

<a id="prebuilt-image"></a>

### Imagen precompilada

En lugar de construir a partir del código fuente, puedes usar la imagen publicada con cada versión (`linux/amd64` y `linux/arm64`).
En `docker-compose.yml`, sustituye el bloque `build:` por `image:`:

```yaml
services:
  marginalia:
    image: ghcr.io/enerccio/marginalia:latest
```

`latest` es la versión más reciente, `edge` la versión en desarrollo, y `1.1.0` (o `1.1`) fija una versión concreta. El resto
del archivo queda igual.

<a id="configuration"></a>

## Configuración

Todo se configura en `docker-compose.yml`:

```yaml
services:
  marginalia:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: marginalia-app
    restart: unless-stopped
    ports:
      - "8080:8080"
    volumes:
      - ./data:/var/marginalia/.marginalia
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/var/marginalia/.marginalia/heapdump.hprof
```

| Ajuste | Qué hace |
|---|---|
| `ports` | `"8080:8080"` publica Marginalia en el puerto 8080 del equipo anfitrión. Usa `"127.0.0.1:8080:8080"` cuando solo deba acceder a él un proxy inverso del mismo equipo. |
| `volumes` | `./data` contiene la base de datos, las copias de seguridad y las extensiones. Consérvala e inclúyela en las copias de seguridad de tu servidor. Se crea en el primer inicio si no existe; al arrancar, el contenedor hace que pertenezca al usuario con el que se ejecuta Marginalia dentro del contenedor (`jetty`), de modo que sus archivos pertenecen al ID de ese usuario en el equipo anfitrión. |
| `-Xmx1g` | Memoria máxima. Auméntala (por ejemplo, `-Xmx2g`) si hay muchos usuarios o libros muy grandes. |

Después de cambiar el archivo, aplica los cambios con `docker compose up -d`.

<a id="environment-variables"></a>

### Variables de entorno

Los ajustes propios de Marginalia son variables de entorno del servicio, junto a `JAVA_TOOL_OPTIONS`:

```yaml
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g
      - MARGINALIA_DEFAULT_LANGUAGE=ja
      - MARGINALIA_PERSISTENT_LOGIN_TTL=604800
      - MARGINALIA_TRUSTED_PROXIES=172.16.0.0/12
```

| Variable | Valor predeterminado | Qué hace |
|---|---|---|
| `MARGINALIA_DATA` | `~/.marginalia` (`/var/marginalia/.marginalia` en la imagen) | Carpeta de la base de datos, las copias de seguridad, las extensiones y la clave que cifra las claves de API. Cámbiala solo junto con el volumen correspondiente (`./data:/your/folder`); el contenedor corrige el propietario de esta carpeta al arrancar. |
| `MARGINALIA_DEFAULT_LANGUAGE` | `en` | Idioma de la página de inicio de sesión y de los usuarios que no han elegido ninguno (`en` o `ja`; aquí no se puede usar el idioma de una extensión). |
| `MARGINALIA_ALLOW_PERSISTENT_LOGIN` | `true` | `false` oculta *Save login*. |
| `MARGINALIA_PERSISTENT_LOGIN_TTL` | `2592000` | Cuánto dura un inicio de sesión guardado, en segundos (30 días). |
| `MARGINALIA_TRUSTED_PROXIES` | vacío | Proxies inversos cuya cabecera `X-Forwarded-For` se considera fiable; consulta [más abajo](#https-and-reverse-proxy). Sustituye a `-DtrustedProxies`. |
| `MARGINALIA_COOKIE_NAMESPACE` | vacío | Un nombre que se antepone a los nombres de las cookies de *Save login*; consulta [Varias aplicaciones en un mismo equipo](#several-applications-on-one-host). Al definirlo, se cierra la sesión de todos los que habían guardado el inicio de sesión. |
| `MARGINALIA_SESSION_COOKIE` | `JSESSIONID_MARGINALIA` en la imagen (`JSESSIONID` fuera de ella) | Nombre de la cookie de sesión; consulta [Varias aplicaciones en un mismo equipo](#several-applications-on-one-host). |

Los mismos ajustes se pueden indicar como opciones de Java, `-Dmarginalia.default-language=ja`, que tienen prioridad sobre las
variables. Un valor no válido (texto en el número de segundos, un idioma desconocido) impide que Marginalia
arranque; el motivo aparece en el registro.

<a id="https-and-reverse-proxy"></a>

## HTTPS y proxy inverso

!!!danger No uses HTTP sin cifrar por internet
Las contraseñas y las cookies de inicio de sesión se envían con cada petición. Con HTTP sin cifrar, cualquiera que esté en el camino puede leerlas.
Pon Marginalia detrás de un proxy inverso con HTTPS.
!!!

La opción *Save login* de la pantalla de inicio de sesión también necesita HTTPS: sus cookies están marcadas como seguras, así que los navegadores solo las conservan
en conexiones HTTPS.

Marginalia actualiza la página mediante una conexión WebSocket, por lo que el proxy debe reenviar las actualizaciones a WebSocket. Ejemplos
para `marginalia.example.com`:

+++ Caddy
Caddy obtiene el certificado y reenvía los WebSockets automáticamente.

```
marginalia.example.com {
    reverse_proxy localhost:8080
}
```
+++ nginx
```nginx
server {
    listen 443 ssl;
    server_name marginalia.example.com;

    ssl_certificate     /etc/letsencrypt/live/marginalia.example.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/marginalia.example.com/privkey.pem;

    client_max_body_size 100m;   # uploads of backups and extensions

    location / {
        proxy_pass http://127.0.0.1:8080;
        proxy_http_version 1.1;
        proxy_set_header Upgrade $http_upgrade;
        proxy_set_header Connection "upgrade";
        proxy_set_header Host $host;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        proxy_read_timeout 1h;   # long generations keep the connection open
    }
}
```
+++

Los inicios de sesión fallidos se limitan por usuario y por dirección de cliente (tras 30 fallos desde una dirección, se rechazan los
inicios de sesión desde ella durante un tiempo cada vez mayor, de hasta 15 minutos). Marginalia solo se fía de la cabecera `X-Forwarded-For` de un proxy que
indiques: sin eso, parece que todos los usuarios llegan desde la dirección del proxy, y 30 fallos de cualquiera bloquean a todos durante un
rato. Mantén la cabecera en la configuración del proxy (como arriba) y define `MARGINALIA_TRUSTED_PROXIES=<address or range of the proxy>`
en el `environment` de `docker-compose.yml`. Un proxy en el equipo anfitrión de Docker llega al contenedor desde la red de
Docker, normalmente `172.16.0.0/12`; varias entradas se separan con comas. La limitación se guarda en memoria,
así que reiniciar Marginalia la borra.

<a id="several-applications-on-one-host"></a>

### Varias aplicaciones en un mismo equipo

Los navegadores guardan las cookies por nombre de equipo, **no por puerto**: Marginalia en `localhost:8080` y otro programa en
`localhost:8090` (o dos programas en un mismo dominio detrás de un mismo proxy) comparten las cookies de `localhost`. Cuando el otro programa
es también una aplicación web de Java (otra aplicación creada sobre la plataforma de Marginalia, un segundo Marginalia), ambos usan la
cookie de sesión `JSESSIONID` y cada visita a uno cierra tu sesión en el otro. Por eso la imagen llama a su cookie de
sesión `JSESSIONID_MARGINALIA`. Cuando ejecutes dos contenedores de Marginalia en un mismo equipo, da otros nombres al segundo:
`MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA2` y `MARGINALIA_COOKIE_NAMESPACE=second` (las cookies de *Save login*). Un
nombre de equipo distinto para cada uno (`marginalia.example.com`, `other.example.com`) lo evita sin necesidad de ajustes.

<a id="models-on-the-same-machine"></a>

## Modelos en la misma máquina

Dentro del contenedor, `localhost` es el propio contenedor, no el servidor. Para usar un servidor de modelos que se ejecuta en el
equipo anfitrión de Docker (llama.cpp, Ollama, LM Studio...), usa la dirección `http://host.docker.internal:<port>/v1` en el
[proveedor de inferencia](../inference-providers.md). En Linux, añade esto al servicio en `docker-compose.yml`:

```yaml
    extra_hosts:
      - "host.docker.internal:host-gateway"
```

El servidor de modelos también debe escuchar en una dirección a la que el contenedor pueda llegar, no solo en `127.0.0.1`.

<a id="updating"></a>

## Actualización

```sh
git pull
docker compose up -d --build
```

Con la [imagen precompilada](#prebuilt-image), usa `docker compose pull` y `docker compose up -d` en su lugar.

La base de datos se actualiza automáticamente cuando arranca la nueva versión. Marginalia guarda una
[copia de la base de datos](../administration/database-backups.md#copy-before-an-upgrade) antes de cambiar su estructura,
pero haz también primero una [copia de seguridad de la base de datos](../administration/database-backups.md) por tu cuenta.

<a id="automatic-updates"></a>

### Actualizaciones automáticas

`rebuild.sh` (Linux, macOS) y `rebuild.bat` (Windows), en la raíz del repositorio, hacen la actualización por ti; ejecútalos a
mano o desde una tarea de cron o una tarea programada. Consultan el remoto de la rama en la que está la copia de trabajo (sea cual sea)
y no hacen nada cuando no hay novedades (`--force` reconstruye y reinicia de todos modos, por ejemplo después de cambiar
`docker-compose.yml`). En caso contrario, ejecutan `git pull`, construyen los [plugins incluidos](#plugins) y la imagen **mientras
Marginalia sigue en marcha**, y después detienen el contenedor, copian los JAR de los plugins en `data/extensions` (sustituyendo los
instalados) y arrancan la nueva versión. Si falla algún paso, el script se detiene con un mensaje; cuando lo que falla es la descarga de cambios
o una construcción, la versión anterior sigue en marcha, y la siguiente ejecución vuelve a construir.

`--stop-first` detiene el contenedor antes de la construcción, para un servidor que no tenga memoria suficiente para la aplicación
y la construcción a la vez; en ese caso, Marginalia está fuera de servicio durante toda la construcción.

En Linux no hace falta ejecutar los scripts a mano en absoluto: con el vigilante de actualizaciones instalado, un administrador actualiza el
servidor con un botón; consulta [Actualizaciones](../administration/updates.md).

## Plugins

La imagen de Docker no contiene las [extensiones](../extensions/index.md), y estas deben construirse a partir del mismo
código fuente que la aplicación. Para ello no necesitas Java ni Maven: `marginalia/plugins/docker-compose.yml` las construye
todas en un contenedor, que primero construye la aplicación y después cada plugin, y copia los JAR en
`marginalia/plugins/build`:

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

La primera construcción tarda varios minutos (descarga las dependencias de la aplicación). Después, copia los JAR en
`data/extensions` y reinicia Marginalia, o cárgalos en *Admin → Extensions* (consulta
[Extensiones](../administration/extensions.md)). `rebuild.sh` / `rebuild.bat` hacen la copia por ti, así que en un servidor
que los use los plugins siempre se actualizan junto con la aplicación.
<a id="health"></a>

## Estado

La imagen tiene una comprobación de estado de Docker: `docker ps` muestra `(health: starting)` mientras Marginalia arranca (hasta dos
minutos) y después `(healthy)`. Pasa a `unhealthy` cuando `http://localhost:8080/health` deja de responder con `200`. Docker
no reinicia por sí solo un contenedor en mal estado; usa el estado para tu sistema de monitorización o para una herramienta de reparación automática.

`/health` no requiere iniciar sesión, así que una herramienta de monitorización o un balanceador de carga también pueden usarlo (a través del proxy:
`https://marginalia.example.com/health`). Responde `200` y `{"status":"UP"}` cuando Marginalia está en marcha y su base de datos
responde, y `503` con `{"status":"DOWN",...}` mientras está arrancando o cuando algo va mal. No muestra nada más
(ni versión ni detalles); el motivo está en el registro.

<a id="logs"></a>

## Registros

```sh
docker compose logs -f marginalia
```
