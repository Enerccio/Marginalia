---
label: Server (Docker)
order: 90
---

# Server (Docker)

Betreiben Sie Marginalia als Server, wenn mehrere Personen es nutzen oder wenn Sie es von anderen Geräten aus öffnen möchten. Jeder Benutzer bekommt eigene Bücher, Lorebooks, Inferenzanbieter und Protokolle.

<a id="requirements"></a>

## Voraussetzungen

- [Docker](https://docs.docker.com/get-docker/) mit Docker Compose
- Etwa 1 GB Arbeitsspeicher für Marginalia
- Für den Zugriff über das Internet: eine Domain und ein Reverse Proxy mit HTTPS (siehe [unten](#https-and-reverse-proxy))

<a id="install"></a>

## Installation

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
docker compose up -d
```

Beim ersten `docker compose up` wird das Image aus dem Quellcode gebaut, was einige Minuten dauert. Marginalia lauscht danach auf Port **8080**. Öffnen Sie `http://<server>:8080` und legen Sie das Administratorkonto an (siehe [Erster Start](first-start.md)).

<a id="prebuilt-image"></a>

### Vorgefertigtes Image

Statt aus dem Quellcode zu bauen, können Sie das Image verwenden, das mit jeder Version veröffentlicht wird (`linux/amd64` und `linux/arm64`).
Ersetzen Sie in `docker-compose.yml` den Block `build:` durch `image:`:

```yaml
services:
  marginalia:
    image: ghcr.io/enerccio/marginalia:latest
```

`latest` ist die neueste Version, `edge` die Entwicklungsversion, und `1.1.0` (oder `1.1`) legt eine bestimmte Version fest. Der Rest der Datei bleibt gleich.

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

| Einstellung | Wirkung |
|---|---|
| `ports` | `"8080:8080"` veröffentlicht Marginalia auf Port 8080 des Hosts. Verwenden Sie `"127.0.0.1:8080:8080"`, wenn nur ein Reverse Proxy auf demselben Host darauf zugreifen soll. |
| `volumes` | `./data` enthält die Datenbank, Sicherungen und Erweiterungen. Bewahren Sie diesen Ordner auf und nehmen Sie ihn in Ihre Serversicherungen auf. Er wird beim ersten Start angelegt, falls er nicht existiert; beim Start macht der Container den Benutzer, unter dem Marginalia im Container läuft (`jetty`), zu dessen Eigentümer, sodass die Dateien darin auf dem Host der ID dieses Benutzers gehören. |
| `-Xmx1g` | Maximaler Arbeitsspeicher. Erhöhen Sie ihn (zum Beispiel `-Xmx2g`) bei vielen Benutzern oder sehr großen Büchern. |

Nachdem Sie die Datei geändert haben, übernehmen Sie die Änderung mit `docker compose up -d`.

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

| Variable | Standard | Wirkung |
|---|---|---|
| `MARGINALIA_DATA` | `~/.marginalia` (`/var/marginalia/.marginalia` im Image) | Ordner für Datenbank, Sicherungen, Erweiterungen und den Schlüssel, der API-Schlüssel verschlüsselt. Ändern Sie ihn nur zusammen mit einem passenden Volume (`./data:/your/folder`); der Container korrigiert beim Start den Eigentümer dieses Ordners. |
| `MARGINALIA_DEFAULT_LANGUAGE` | `en` | Sprache der Anmeldeseite und der Benutzer, die keine gewählt haben (`en` oder `ja`; die Sprache einer Erweiterung kann hier nicht verwendet werden). |
| `MARGINALIA_ALLOW_PERSISTENT_LOGIN` | `true` | `false` blendet *Save login* aus. |
| `MARGINALIA_PERSISTENT_LOGIN_TTL` | `2592000` | Wie lange eine gespeicherte Anmeldung gilt, in Sekunden (30 Tage). |
| `MARGINALIA_TRUSTED_PROXIES` | leer | Reverse Proxys, deren Header `X-Forwarded-For` Glauben geschenkt wird, siehe [unten](#https-and-reverse-proxy). Ersetzt `-DtrustedProxies`. |
| `MARGINALIA_COOKIE_NAMESPACE` | leer | Ein Name, der den Namen der *Save login*-Cookies vorangestellt wird, siehe [Mehrere Anwendungen auf einem Host](#several-applications-on-one-host). Wird er gesetzt, werden alle abgemeldet, die ihre Anmeldung gespeichert haben. |
| `MARGINALIA_SESSION_COOKIE` | `JSESSIONID_MARGINALIA` im Image (`JSESSIONID` außerhalb davon) | Name des Sitzungs-Cookies, siehe [Mehrere Anwendungen auf einem Host](#several-applications-on-one-host). |

Dieselben Einstellungen können als Java-Optionen angegeben werden, `-Dmarginalia.default-language=ja`, die Vorrang vor den Variablen haben. Ein unpassender Wert (Text für die Anzahl der Sekunden, eine unbekannte Sprache) verhindert, dass Marginalia startet; der Grund steht im Log.

<a id="https-and-reverse-proxy"></a>

## HTTPS und Reverse Proxy

!!!danger Verwenden Sie über das Internet kein unverschlüsseltes HTTP
Passwörter und Anmelde-Cookies werden bei jeder Anfrage mitgesendet. Bei unverschlüsseltem HTTP kann jeder auf dem Übertragungsweg sie mitlesen.
Stellen Sie Marginalia hinter einen Reverse Proxy mit HTTPS.
!!!

Auch die Option *Save login* auf dem Anmeldebildschirm benötigt HTTPS: Ihre Cookies sind als sicher markiert, sodass Browser sie nur bei HTTPS-Verbindungen behalten.

Marginalia aktualisiert die Seite über eine WebSocket-Verbindung, daher muss der Proxy WebSocket-Upgrades weiterleiten. Beispiele für `marginalia.example.com`:

+++ Caddy
Caddy holt das Zertifikat und leitet WebSockets automatisch weiter.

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

Fehlgeschlagene Anmeldungen werden pro Benutzer und pro Client-Adresse gedrosselt (nach 30 Fehlversuchen von einer Adresse werden Anmeldungen von dort für eine wachsende Zeitspanne abgelehnt, bis zu 15 Minuten). Marginalia glaubt dem Header `X-Forwarded-For` nur bei einem Proxy, den Sie benennen: Ohne diese Angabe scheinen alle Benutzer von der Adresse des Proxys zu kommen, und 30 Fehlversuche von irgendjemandem sperren alle für eine Weile. Behalten Sie den Header in der Proxy-Konfiguration bei (wie oben) und setzen Sie `MARGINALIA_TRUSTED_PROXIES=<address or range of the proxy>` in `environment` von `docker-compose.yml`. Ein Proxy auf dem Docker-Host erreicht den Container aus dem Docker-Netzwerk, normalerweise `172.16.0.0/12`; mehrere Einträge werden durch Kommas getrennt. Die Drosselung wird im Arbeitsspeicher gehalten, ein Neustart von Marginalia setzt sie zurück.

<a id="several-applications-on-one-host"></a>

### Mehrere Anwendungen auf einem Host

Browser speichern Cookies pro Hostname, **nicht pro Port**: Marginalia auf `localhost:8080` und ein anderes Programm auf `localhost:8090` (oder zwei Programme auf einer Domain hinter einem Proxy) teilen sich die Cookies von `localhost`. Ist das andere Programm ebenfalls eine Java-Webanwendung (eine andere Anwendung, die auf der Plattform von Marginalia aufbaut, oder ein zweites Marginalia), verwenden beide das Sitzungs-Cookie `JSESSIONID`, und jeder Besuch der einen meldet Sie bei der anderen ab. Das Image nennt sein Sitzungs-Cookie deshalb `JSESSIONID_MARGINALIA`. Wenn Sie zwei Marginalia-Container auf einem Host betreiben, geben Sie dem zweiten andere Namen: `MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA2` und `MARGINALIA_COOKIE_NAMESPACE=second` (die *Save login*-Cookies). Ein eigener Hostname für jede Anwendung (`marginalia.example.com`, `other.example.com`) vermeidet das Problem ganz ohne Einstellungen.

<a id="models-on-the-same-machine"></a>

## Modelle auf demselben Rechner

Innerhalb des Containers ist `localhost` der Container selbst, nicht der Server. Um einen Modellserver zu nutzen, der auf dem Docker-Host läuft (llama.cpp, Ollama, LM Studio...), verwenden Sie die Adresse `http://host.docker.internal:<port>/v1` im [Inferenzanbieter](../inference-providers.md). Unter Linux fügen Sie Folgendes zum Dienst in `docker-compose.yml` hinzu:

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

Beim [vorgefertigten Image](#prebuilt-image) verwenden Sie stattdessen `docker compose pull` und `docker compose up -d`.

Die Datenbank wird beim Start der neuen Version automatisch aktualisiert. Marginalia speichert eine [Kopie der Datenbank](../administration/database-backups.md#copy-before-an-upgrade), bevor es deren Struktur ändert, erstellen Sie aber vorher auch selbst eine [Datenbanksicherung](../administration/database-backups.md).

<a id="automatic-updates"></a>

### Automatische Updates

`rebuild.sh` (Linux, macOS) und `rebuild.bat` (Windows) im Wurzelverzeichnis des Repositorys übernehmen das Update für Sie; führen Sie sie von Hand oder über einen Cronjob bzw. eine geplante Aufgabe aus. Sie rufen den Remote-Stand des Branches ab, auf dem sich der Checkout befindet (welcher auch immer das ist), und tun nichts, wenn es nichts Neues gibt (`--force` baut trotzdem neu und startet neu, zum Beispiel nach einer Änderung an `docker-compose.yml`). Andernfalls führen sie `git pull` aus, bauen die [mitgelieferten Plugins](#plugins) und das Image, **während Marginalia weiterläuft**, stoppen dann den Container, kopieren die Plugin-JARs nach `data/extensions` (wobei die installierten ersetzt werden) und starten die neue Version. Schlägt ein Schritt fehl, bricht das Skript mit einer Meldung ab; betrifft es den Pull oder einen Build, läuft die alte Version weiter, und beim nächsten Lauf wird erneut gebaut.

`--stop-first` stoppt den Container vor dem Build, für einen Server, dessen Arbeitsspeicher nicht für die Anwendung und den Build gleichzeitig reicht; Marginalia ist dann während des gesamten Builds nicht erreichbar.

Unter Linux müssen die Skripte gar nicht von Hand ausgeführt werden: Ist der Update-Watcher installiert, aktualisiert ein Administrator den Server per Knopfdruck, siehe [Updates](../administration/updates.md).

## Plugins

Das Docker-Image enthält die [Erweiterungen](../extensions/index.md) nicht, und sie müssen aus demselben Quellcode wie die Anwendung gebaut werden. Dafür brauchen Sie weder Java noch Maven: `marginalia/plugins/docker-compose.yml` baut sie alle in einem Container, der zuerst die Anwendung und dann jedes Plugin baut, und kopiert die JARs nach `marginalia/plugins/build`:

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

Der erste Build dauert einige Minuten (er lädt die Abhängigkeiten der Anwendung herunter). Kopieren Sie dann die JARs nach `data/extensions` und starten Sie Marginalia neu, oder laden Sie sie unter *Admin → Extensions* (siehe [Erweiterungen](../administration/extensions.md)). `rebuild.sh` / `rebuild.bat` übernehmen das Kopieren für Sie, sodass auf einem Server, der sie verwendet, die Plugins immer zusammen mit der Anwendung aktualisiert werden.
<a id="health"></a>

## Zustand

Das Image hat einen Docker-Health-Check: `docker ps` zeigt `(health: starting)`, während Marginalia startet (bis zu zwei
Minuten), dann `(healthy)`. Der Status ist `unhealthy`, wenn `http://localhost:8080/health` nicht mehr mit `200` antwortet. Docker
startet einen fehlerhaften Container nicht von selbst neu; nutzen Sie den Status für Ihre Überwachung oder ein Auto-Heal-Werkzeug.

`/health` braucht keine Anmeldung, sodass auch ein Überwachungswerkzeug oder ein Load Balancer die Adresse verwenden kann (über den Proxy:
`https://marginalia.example.com/health`). Sie antwortet mit `200` und `{"status":"UP"}`, wenn Marginalia läuft und seine Datenbank
antwortet, und mit `503` und `{"status":"DOWN",...}`, während es startet oder wenn etwas nicht stimmt. Mehr zeigt sie nicht
(keine Version, keine Details); den Grund finden Sie im Protokoll.

<a id="logs"></a>

## Protokolle

```sh
docker compose logs -f marginalia
```
