---
label: Aktualisierungen
order: 65
---

# Aktualisierungen

Auf einem [Docker-Server](../getting-started/docker-server.md), der aus einem Git-Checkout gebaut wurde, kann ein Administrator
Marginalia im Tab **Update** der Admin-Seite aktualisieren, ohne sich am Server anzumelden: Der Server holt die
neueste Version des Branches, auf dem sein Checkout steht, baut die Anwendung und die
[mitgelieferten Plugins](../getting-started/docker-server.md#plugins) und startet neu.

Dafür braucht es ein kleines Programm auf dem Server, den **Update-Watcher**, der [einmalig eingerichtet wird](#setting-up-the-watcher).
Ohne ihn zeigt der Tab nur die laufende Version und weist darauf hin, dass der Watcher nicht läuft. Dasselbe zeigen die
[Desktop-App](../getting-started/desktop-app.md) und ein Server mit dem
[vorgefertigten Image](../getting-started/docker-server.md#prebuilt-image): Sie werden aktualisiert, indem du die neue
Version installierst.

<a id="the-update-tab"></a>

## Der Tab „Update"

| | |
|---|---|
| **Running version** | Die Version und der Commit der laufenden Marginalia. |
| **Branch** | Der Branch, auf dem der Checkout auf dem Server steht, und der Remote-Branch, dem er folgt (zum Beispiel `dev`, folgt `origin/dev`), der neueste Commit dieses Remote-Branches und wann der Server zuletzt nachgesehen hat. Der Server sieht alle 15 Minuten nach. |
| Status | *A new version is available*, wenn der neueste Commit nicht der laufende ist, sonst *Marginalia is up to date*. Während ein Update läuft, steht das im Tab. |
| **Last update** | Wann das letzte von hier gestartete Update endete und ob es abgeschlossen wurde oder fehlgeschlagen ist. |

Der Server folgt dem Branch, der dort ausgecheckt ist, egal welcher es ist: Um eine Installation auf einen anderen Branch umzustellen,
führe `git switch` im Checkout auf dem Server aus; der Tab zeigt den neuen Branch nach dem nächsten Nachsehen.

| Schaltfläche | |
|---|---|
| **Aktualisieren und neu starten** | Bittet den Server nach einer Bestätigung um ein Update. Es baut und startet auch dann neu, wenn es nichts Neues gibt (nützlich zum Beispiel nach einer Änderung an `docker-compose.yml`). |
| **Aktualisieren** | Liest den Status erneut. Der Tab aktualisiert sich nicht von selbst. |
| **Protokoll** | Die Ausgabe des letzten Updates: was Git und der Build geschrieben haben. |

Dasselbe geht auch aus einem Skript, mit einem [API-Schlüssel](../account.md#api-keys), der den Zugriff **Die Installation aktualisieren** hat: den Status lesen, ein Update anfordern und das Protokoll lesen (siehe das [Entwicklerhandbuch](../../developer/api.md)).

<a id="what-an-update-does"></a>

## Was ein Update macht

1. Die neue Version wird gebaut: `git pull`, die Plugins, das Image. Das dauert mehrere Minuten, und **Marginalia läuft
   weiter**, solange es dauert. Der Tab zeigt *The update is running*; im **Protokoll** siehst du, wie weit es ist.
2. Marginalia wird angehalten, die neuen Plugins werden nach `data/extensions` kopiert (und ersetzen die installierten) und die
   neue Version startet. Das dauert ein bis zwei Minuten (siehe [Health](../getting-started/docker-server.md#health)).
   Alle, die gerade arbeiten, werden unterbrochen, und alles, was gerade generiert wird, wird gestoppt: Die Bestätigung sagt dir,
   wie viele [Jobs](jobs.md) in diesem Moment laufen. Wähle also einen ruhigen Zeitpunkt.
3. Die Datenbank wird beim Start der neuen Version aktualisiert, nachdem eine
   [Kopie davon](database-backups.md#copy-before-an-upgrade) gespeichert wurde. Mache zusätzlich selbst ein [Datenbank-Backup](database-backups.md).

Wenn der Build fehlschlägt, wird nichts angehalten: Die bisherige Version läuft weiter, **Last update** zeigt *fehlgeschlagen* und
das Protokoll nennt den Grund. Das nächste Update baut erneut, auch wenn es nichts Neues zu holen gibt.

<a id="setting-up-the-watcher"></a>

## Den Watcher einrichten

Marginalia läuft in einem Container und kann weder den Git-Checkout noch Docker erreichen; ein solcher Zugriff würde
jeden, der in die Anwendung gelangt, zum Administrator des Servers machen. Deshalb bittet sie nur darum: Sie schreibt eine Datei in
ihren [Datenordner](index.md#the-data-folder), und der Watcher, der auf dem Server außerhalb des Containers läuft, erledigt
die Arbeit. Der Watcher ist das Skript `tools/update-watcher/watch.sh` des Checkouts; er führt immer nur `rebuild.sh`
desselben Checkouts aus (siehe [Automatische Updates](../getting-started/docker-server.md#automatic-updates)).

<a id="linux-with-systemd"></a>

### Linux mit systemd

Im Checkout auf dem Server (dem Ordner mit `docker-compose.yml`):

```sh
sudo tools/update-watcher/install.sh
```

Das installiert und startet drei Units:

| Unit | |
|---|---|
| `marginalia-update.service` | Führt den Watcher einmal aus. |
| `marginalia-update.path` | Startet ihn in dem Moment, in dem die Anwendung ein Update anfordert. |
| `marginalia-update.timer` | Startet ihn zwei Minuten nach dem Boot und danach alle 15 Minuten, um nach neuen Commits zu suchen. |

Öffne **Admin → Update** und klicke auf **Aktualisieren**: Der Tab zeigt den Branch und den neuesten Commit. Mehr ist nicht nötig.

| Option | |
|---|---|
| `--name NAME` | Der Name der Units (Standard `marginalia-update`). Zwei Checkouts auf einem Rechner (eine Test- und eine Produktivinstallation) brauchen jeweils einen eigenen Namen. |
| `--user USER` | Führt den Watcher als diesen Benutzer statt als root aus, siehe [unten](#who-the-watcher-runs-as). |
| `--uninstall` | Hält die Units an und entfernt sie (mit demselben `--name`). |

`systemctl status marginalia-update.service` zeigt den letzten Lauf und `journalctl -u marginalia-update.service` dessen
Ausgabe (derselbe Text wie im **Protokoll**, und der Grund, wenn der Watcher selbst nicht arbeiten konnte). Die Units enthalten den Pfad
des Checkouts: Wenn du den Checkout verschoben hast, führe `install.sh` erneut aus.

<a id="without-systemd-cron"></a>

### Ohne systemd (cron)

Lasse den Watcher jede Minute laufen; er tut nichts, wenn niemand ein Update angefordert hat und er vor weniger als
15 Minuten beim Remote nachgesehen hat, das kostet also nichts:

```
* * * * * /path/to/Marginalia/tools/update-watcher/watch.sh >> /var/log/marginalia-update.log 2>&1
```

Trage die Zeile in die Crontab von root (`sudo crontab -e`) oder eines anderen Benutzers ein, siehe unten. Ein Update startet dann
innerhalb einer Minute nach dem Klick.

<a id="settings"></a>

### Einstellungen

Der Watcher liest diese Umgebungsvariablen (mit systemd: `sudo systemctl edit marginalia-update.service`- und
`Environment=NAME=value`-Zeilen unter `[Service]`):

| Variable | |
|---|---|
| `MARGINALIA_DATA_DIR` | Der Datenordner auf dem Server, wenn er nicht `data` im Checkout ist (die linke Seite des Volumes in `docker-compose.yml`). |
| `MARGINALIA_REBUILD_ARGS` | Die Argumente von `rebuild.sh`, standardmäßig `--force`. Auf einem Server ohne genug Speicher für Anwendung und Build zusammen verwende `--force --stop-first`: Marginalia wird dann vor dem Build angehalten und ist für dessen gesamte Dauer nicht erreichbar. |
| `MARGINALIA_CHECK_MINUTES` | Wie alt der Status werden darf, bevor ein Lauf ohne Anforderung erneut beim Remote nachsieht, standardmäßig 15. Mit systemd bestimmt der Timer, wie oft der Watcher läuft. |

<a id="who-the-watcher-runs-as"></a>

### Als wer der Watcher läuft

Standardmäßig läuft der Watcher als **root**: Er muss Docker benutzen und in den Datenordner schreiben, der dem
Benutzer des Containers gehört. Git selbst wird als Eigentümer des Checkouts ausgeführt, damit die Dateien von Git ihm gehören.

Der Watcher führt aus, was der Branch enthält (`rebuild.sh`, das `Dockerfile`), wie jedes Update von Hand auch: Folge nur
einem Repository, dem du vertraust, und halte den Checkout nur für seinen Eigentümer beschreibbar, denn wer dort `rebuild.sh` oder
`watch.sh` ändern kann, führt Befehle als der Benutzer des Watchers aus.

Mit `--user USER` (oder der Crontab dieses Benutzers) läuft er als jemand anderes. Dieser Benutzer muss Docker benutzen dürfen
(was auf den meisten Systemen so viel wie root bedeutet), muss den Checkout besitzen und muss in `data/update` und
`data/extensions` schreiben können, die normalerweise dem Benutzer des Containers gehören.

<a id="windows-and-macos"></a>

### Windows und macOS

Für Docker Desktop gibt es keinen fertigen Watcher. Aktualisiere mit `rebuild.bat` / `rebuild.sh` von Hand oder über eine geplante
Aufgabe, siehe [Automatische Updates](../getting-started/docker-server.md#automatic-updates).

<a id="troubleshooting"></a>

## Fehlerbehebung

| | |
|---|---|
| *The update watcher does not run on the server* | Der Watcher hat seit einer Stunde oder noch nie einen Status geschrieben. Prüfe `systemctl status marginalia-update.timer marginalia-update.path` und `journalctl -u marginalia-update.service`. Wenn der Datenordner nicht `data` im Checkout ist, setze `MARGINALIA_DATA_DIR`. |
| *Branch ... follows no remote branch* | Der Checkout steht auf einem Branch ohne Upstream (oder auf einem losgelösten Commit), also gibt es nichts zu holen. Auf dem Server: `git switch <branch>` oder `git branch --set-upstream-to=origin/<branch>`. |
| *The server could not reach the Git repository* | `git fetch` ist beim letzten Nachsehen fehlgeschlagen (kein Netzwerk, ein privates Repository ohne Zugangsdaten für den Eigentümer des Checkouts). Der angezeigte neueste Commit kann veraltet sein. |
| Das Update wurde angefordert, und nichts passiert | Mit cron startet es innerhalb einer Minute. Eine Anforderung, die eine Stunde lang niemand aufgegriffen hat, wird verworfen, damit sie nicht überraschend startet, wenn der Watcher repariert wird. |
| *Last update: ..., failed* | Lies das **Protokoll**. Ein fehlgeschlagenes `git pull` bedeutet meist, dass der Checkout eigene Änderungen hat (bearbeitete Dateien, lokale Commits): Löse das auf dem Server. Ein fehlgeschlagener Build lässt die alte Version weiterlaufen. |

Die Dateien des Watchers liegen in `update` des Datenordners: `status.properties` (was der Tab zeigt), `update.log`
(das letzte Update) und für einen Moment `request`.
