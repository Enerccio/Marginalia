---
label: Server (Docker)
order: 90
---

# Server (Docker)

Betreibe Marginalia als Server, wenn mehrere Personen es nutzen oder wenn du es von anderen Geräten aus öffnen möchtest. Jeder Nutzer
bekommt seine eigenen Bücher, Lorebooks, Inferenzanbieter und Protokolle.

<a id="requirements"></a>

## Voraussetzungen

- [Docker](https://docs.docker.com/get-docker/) mit Docker Compose
- Etwa 1 GB Arbeitsspeicher für Marginalia
- Für den Zugriff über das Internet: eine Domain und ein Reverse-Proxy mit HTTPS (siehe [unten](#https-and-reverse-proxy))

<a id="install"></a>

## Installation

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
docker compose up -d
```

Das erste `docker compose up` baut das Image aus dem Quellcode, was einige Minuten dauert. Danach lauscht Marginalia auf Port
**8080**. Öffne `http://<server>:8080` und lege das Administratorkonto an (siehe [Erster Start](first-start.md)).

<a id="prebuilt-image"></a>

### Vorgefertigtes Image

Statt aus dem Quellcode zu bauen, kannst du das Image verwenden, das mit jedem Release veröffentlicht wird (`linux/amd64` und `linux/arm64`).
Ersetze in `docker-compose.yml` den Block `build:` durch `image:`:

```yaml
services:
  marginalia:
    image: ghcr.io/enerccio/marginalia:latest
```

`latest` ist das neueste Release, `edge` die Entwicklungsversion, und `1.1.0` (oder `1.1`) legt ein bestimmtes Release fest. Der Rest
der Datei bleibt unverändert.

<a id="configuration"></a>

## Konfiguration

Alles wird in `docker-compose.yml` eingestellt:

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

| Einstellung | Was sie bewirkt |
|---|---|
| `ports` | `"8080:8080"` veröffentlicht Marginalia auf Port 8080 des Hosts. Verwende `"127.0.0.1:8080:8080"`, wenn nur ein Reverse-Proxy auf demselben Host darauf zugreifen soll. |
| `volumes` | `./data` enthält die Datenbank, Backups und Erweiterungen. Behalte es und nimm es in deine Server-Backups auf. Es wird beim ersten Start angelegt, falls es nicht existiert; beim Start weist der Container es dem Benutzer zu, unter dem Marginalia im Container läuft (`jetty`), die Dateien darin gehören also der ID dieses Benutzers auf dem Host. |
| `-Xmx1g` | Maximaler Arbeitsspeicher. Erhöhe ihn (zum Beispiel `-Xmx2g`) bei vielen Nutzern oder sehr großen Büchern. |

Nach einer Änderung der Datei wendest du sie mit `docker compose up -d` an.

<a id="environment-variables"></a>

### Umgebungsvariablen

Die eigenen Einstellungen von Marginalia sind Umgebungsvariablen des Dienstes, neben `JAVA_TOOL_OPTIONS`:

```yaml
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g
      - MARGINALIA_DEFAULT_LANGUAGE=ja
      - MARGINALIA_PERSISTENT_LOGIN_TTL=604800
      - MARGINALIA_TRUSTED_PROXIES=172.16.0.0/12
```

| Variable | Standard | Was sie bewirkt |
|---|---|---|
| `MARGINALIA_DATA` | `~/.marginalia` (`/var/marginalia/.marginalia` im Image) | Ordner der Datenbank, der Backups, der Erweiterungen und des Schlüssels, der API-Schlüssel verschlüsselt. Ändere ihn nur zusammen mit einem passenden Volume (`./data:/your/folder`); der Container korrigiert beim Start den Besitzer dieses Ordners. |
| `MARGINALIA_DEFAULT_LANGUAGE` | `en` | Sprache der Anmeldeseite und der Nutzer, die keine gewählt haben (`en` oder `ja`; die Sprache einer Erweiterung kann hier nicht verwendet werden). |
| `MARGINALIA_ALLOW_PERSISTENT_LOGIN` | `true` | `false` blendet *Angemeldet bleiben* aus. |
| `MARGINALIA_PERSISTENT_LOGIN_TTL` | `2592000` | Wie lange eine gespeicherte Anmeldung gilt, in Sekunden (30 Tage). |
| `MARGINALIA_TRUSTED_PROXIES` | leer | Reverse-Proxys, deren Header `X-Forwarded-For` als vertrauenswürdig gilt, siehe [unten](#https-and-reverse-proxy). Ersetzt `-DtrustedProxies`. |
| `MARGINALIA_COOKIE_NAMESPACE` | leer | Ein Name, der den Namen der Cookies von *Angemeldet bleiben* vorangestellt wird, siehe [Mehrere Anwendungen auf einem Host](#several-applications-on-one-host). Wenn du ihn setzt, werden alle abgemeldet, die sich das Login gemerkt haben. |
| `MARGINALIA_SESSION_COOKIE` | `JSESSIONID_MARGINALIA` im Image (`JSESSIONID` außerhalb) | Name des Sitzungs-Cookies, siehe [Mehrere Anwendungen auf einem Host](#several-applications-on-one-host). |

Dieselben Einstellungen lassen sich als Java-Optionen angeben, `-Dmarginalia.default-language=ja`; sie haben Vorrang vor den
Variablen. Ein Wert, der nicht passt (Text statt der Anzahl Sekunden, eine unbekannte Sprache), verhindert den Start von Marginalia;
der Grund steht im Log.

<a id="https-and-reverse-proxy"></a>

## HTTPS und Reverse-Proxy

!!!danger Verwende kein einfaches HTTP über das Internet
Passwörter und Login-Cookies werden bei jeder Anfrage mitgesendet. Über einfaches HTTP kann sie jeder auf dem Weg mitlesen.
Stelle Marginalia hinter einen Reverse-Proxy mit HTTPS.
!!!

Auch die Option *Angemeldet bleiben* auf dem Anmeldebildschirm braucht HTTPS: Ihre Cookies sind als secure markiert, daher behalten Browser sie
nur bei HTTPS-Verbindungen.

Marginalia aktualisiert die Seite über eine WebSocket-Verbindung, deshalb muss der Proxy WebSocket-Upgrades weiterleiten. Beispiele
für `marginalia.example.com`:

+++ Caddy
Caddy besorgt das Zertifikat und leitet WebSockets automatisch weiter.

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

Fehlgeschlagene Anmeldungen werden pro Nutzer und pro Client-Adresse gedrosselt (nach 30 Fehlversuchen von einer Adresse werden Anmeldungen von dort
für eine wachsende Zeit abgelehnt, bis zu 15 Minuten). Marginalia vertraut dem Header `X-Forwarded-For` nur bei einem Proxy, den du
benennst: Ohne das scheinen alle Nutzer von der Adresse des Proxys zu kommen, und 30 Fehlversuche von irgendjemandem sperren alle für
eine Weile. Behalte den Header in der Proxy-Konfiguration bei (wie oben) und setze `MARGINALIA_TRUSTED_PROXIES=<address or range of the proxy>`
im `environment` von `docker-compose.yml`. Ein Proxy auf dem Docker-Host erreicht den Container aus dem Docker-Netzwerk,
normalerweise `172.16.0.0/12`; mehrere Einträge werden durch Kommas getrennt. Die Drosselung liegt im Arbeitsspeicher,
ein Neustart von Marginalia setzt sie zurück.

<a id="several-applications-on-one-host"></a>

### Mehrere Anwendungen auf einem Host

Browser speichern Cookies pro Hostname, **nicht pro Port**: Marginalia auf `localhost:8080` und ein anderes Programm auf
`localhost:8090` (oder zwei Programme auf einer Domain hinter einem Proxy) teilen sich die Cookies von `localhost`. Ist das andere Programm
ebenfalls eine Java-Webanwendung (eine andere Anwendung auf der Plattform von Marginalia, eine zweite Marginalia), verwenden beide das
Sitzungs-Cookie `JSESSIONID`, und jeder Besuch bei der einen meldet dich bei der anderen ab. Das Image benennt sein Sitzungs-Cookie deshalb
`JSESSIONID_MARGINALIA`. Wenn du zwei Marginalia-Container auf einem Host betreibst, gib dem zweiten andere Namen:
`MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA2` und `MARGINALIA_COOKIE_NAMESPACE=second` (die Cookies von *Angemeldet bleiben*). Ein
eigener Hostname für jede Anwendung (`marginalia.example.com`, `other.example.com`) vermeidet das ohne Einstellungen.

<a id="models-on-the-same-machine"></a>

## Modelle auf demselben Rechner

Innerhalb des Containers ist `localhost` der Container selbst, nicht der Server. Um einen Modellserver zu nutzen, der auf dem
Docker-Host läuft (llama.cpp, Ollama, LM Studio ...), verwende die Adresse `http://host.docker.internal:<port>/v1` im
[Inferenzanbieter](../inference-providers.md). Füge unter Linux dem Dienst in `docker-compose.yml` Folgendes hinzu:

```yaml
    extra_hosts:
      - "host.docker.internal:host-gateway"
```

Der Modellserver muss außerdem auf einer Adresse lauschen, die der Container erreichen kann, nicht nur auf `127.0.0.1`.

<a id="updating"></a>

## Aktualisieren

```sh
git pull
docker compose up -d --build
```

Beim [vorgefertigten Image](#prebuilt-image) verwendest du stattdessen `docker compose pull` und `docker compose up -d`.

Die Datenbank wird automatisch aktualisiert, wenn die neue Version startet. Marginalia speichert eine
[Kopie der Datenbank](../administration/database-backups.md#copy-before-an-upgrade), bevor es ihre Struktur ändert,
aber mache vorher trotzdem selbst ein [Datenbank-Backup](../administration/database-backups.md).

<a id="automatic-updates"></a>

### Automatische Updates

`rebuild.sh` (Linux, macOS) und `rebuild.bat` (Windows) im Wurzelverzeichnis des Repositorys erledigen das Update für dich; starte sie
von Hand oder über einen Cron-Job bzw. eine geplante Aufgabe. Sie holen den Remote des Branches, auf dem der Checkout steht (welcher es auch ist),
und tun nichts, wenn es nichts Neues gibt (`--force` baut und startet trotzdem neu, zum Beispiel nach einer Änderung von
`docker-compose.yml`). Andernfalls führen sie `git pull` aus, bauen die [mitgelieferten Plugins](#plugins) und das Image, **während
Marginalia weiterläuft**, stoppen dann den Container, kopieren die Plugin-JARs nach `data/extensions` (und ersetzen die
installierten) und starten die neue Version. Schlägt ein Schritt fehl, hält das Skript mit einer Meldung an; ist es der Pull
oder ein Build, läuft die alte Version weiter, und der nächste Durchlauf baut erneut.

`--stop-first` stoppt den Container vor dem Build, für einen Server, dessen Arbeitsspeicher für die Anwendung
und den Build zusammen nicht reicht; Marginalia ist dann während des gesamten Builds nicht erreichbar.

Unter Linux müssen die Skripte gar nicht von Hand gestartet werden: Ist der Update-Watcher installiert, aktualisiert ein Administrator den
Server mit einem Button, siehe [Updates](../administration/updates.md).

## Plugins

Das Docker-Image enthält die [Erweiterungen](../extensions/index.md) nicht, und sie müssen aus demselben
Quellcode wie die Anwendung gebaut werden. Dafür brauchst du weder Java noch Maven: `marginalia/plugins/docker-compose.yml` baut alle
in einem Container, der zuerst die Anwendung und dann jedes Plugin baut und die JARs nach
`marginalia/plugins/build` kopiert:

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

Der erste Build dauert mehrere Minuten (er lädt die Abhängigkeiten der Anwendung herunter). Kopiere die JARs anschließend nach
`data/extensions` und starte Marginalia neu, oder lade sie unter *Admin → Extensions* (siehe
[Erweiterungen](../administration/extensions.md)). `rebuild.sh` / `rebuild.bat` erledigen das Kopieren für dich, sodass auf einem Server,
der sie verwendet, die Plugins immer zusammen mit der Anwendung aktualisiert werden.
## Health

Das Image enthält einen Docker-Health-Check: `docker ps` zeigt `(health: starting)`, während Marginalia startet (bis zu zwei Minuten), danach `(healthy)`. Der Status ist `unhealthy`, wenn `http://localhost:8080/health` nicht mehr mit `200` antwortet. Docker startet einen fehlerhaften Container nicht von selbst neu; nutze den Status für dein Monitoring oder ein Auto-Heal-Tool.

`/health` erfordert keine Anmeldung, daher können es auch ein Monitoring-Tool oder ein Load Balancer verwenden (über den Proxy: `https://marginalia.example.com/health`). Es antwortet mit `200` und `{"status":"UP"}`, wenn Marginalia läuft und seine Datenbank antwortet, und mit `503` und `{"status":"DOWN",...}`, während es startet oder wenn etwas nicht stimmt. Es zeigt sonst nichts an (keine Version, keine Details); den Grund findest du im Log.

## Logs

```sh
docker compose logs -f marginalia
```
