---
label: Verwaltung
order: 910
icon: tools
---

# Verwaltung

Administratoren verwalten die Installation von Marginalia: Benutzerkonten, Datenbank-Backups, das Bereinigen gelöschter Daten,
Updates und Erweiterungen. Das erste Konto, das beim [ersten Start](../getting-started/first-start.md) angelegt wird, ist ein Administrator;
es kann auch andere Benutzer zu Administratoren machen.

Administratoren sind zugleich normale Benutzer mit eigenen Büchern. Sie sehen weder die Bücher noch die Lorebooks oder Einstellungen anderer Benutzer, sondern nur die Lorebooks und Protokolle, die diese Benutzer mit allen teilen.

<a id="the-admin-page"></a>

## Die Seite Admin

Administratoren haben unten im Arbeitsbereich eine Schaltfläche **Admin**. Im [Handy-Layout](../phone.md#administration) (ein Fenster,
das schmaler als 768 Pixel ist) ist es der Tab **Admin** der ausklappbaren Seitenleiste. Er öffnet die Admin-Seite mit diesen Tabs:

| Tab | |
|---|---|
| **Users** | Konten anlegen, bearbeiten und löschen sowie Benutzern [Berechtigungen](permissions.md) erteilen. Siehe [Benutzer](users.md). |
| **Database Backups** | Backups der gesamten Datenbank, auf Wunsch oder nach Zeitplan, und deren Wiederherstellung. Siehe [Datenbank-Backups](database-backups.md). |
| **Cleanup** | Gelöschte Daten endgültig entfernen. Siehe [Bereinigung](cleanup.md). |
| **Resource Files** | Die Dateien von Ressourcen finden, die nichts mehr verwendet, sie als ZIP herunterladen und von der Festplatte löschen. Siehe [Ressourcendateien](resource-files.md). |
| **Help assistant** | Der Chat, der Fragen anhand des Handbuchs beantwortet: das Modell, die Prompts und wer dafür bezahlt. Siehe [Hilfe-Assistent](help-assistant.md). |
| **Agents** | Der System-Prompt und der Komprimierungs-Prompt, denen Agenten folgen, wenn weder sie selbst noch ihr Benutzer eigene haben. Leer bedeutet: der eingebaute Prompt. Das Info-Symbol bietet **Insert Default Template**, das ihn einfügt, damit du eine Kopie bearbeiten kannst. Was Benutzer mit Agenten tun dürfen, regelt ihre [Berechtigung](permissions.md). Außerdem **Agents may send messages to the webhooks of users**: Der Server ruft die Adresse auf, die ein Benutzer in seinen Einstellungen eingetragen hat, wenn ein Agent ihn braucht und er die Anwendung geschlossen hat ([Wenn du nicht da bist](../agents.md#when-you-are-not-there)); schalte das ab, wo es nicht akzeptabel ist. |
| **Statistics** | Ob die [Schreibstatistiken](../books/statistics.md) überhaupt erfasst werden, wie lange sie aufbewahrt werden, und das Löschen der Statistiken eines Benutzers oder aller. Siehe [Statistiken](statistics.md). |
| **Jobs** | Das Protokoll von allem, was von einer externen KI verlangt wurde (wer, wann, welche Aufrufe, wie sie endeten), ein Filter, mit dem du alte Einträge von Hand löschst, und die Seite `/jobs` mit den Jobs, die gerade laufen. Siehe [Jobs](jobs.md). |
| **GPUs** | Eine Grafikkarte, die sich das Sprachmodell und die Bild- und Sprachserver teilen: die GPUs, die GPU-Sperren (wie jedes Modell geladen und die Karte wieder von ihm befreit wird) und die Schritte, die sie ausführen, was jede GPU gerade enthält, und **Unload now**. Siehe [GPUs](gpus.md). |
| **Update** | Auf einem Docker-Server: die laufende Version, die neueste Version des Branches, dem der Server folgt, und die Schaltfläche, die Marginalia aktualisiert und neu startet. Siehe [Updates](updates.md). |
| **API access** | Wie sich Programme an der [HTTP-API](../account.md#api-keys) anmelden dürfen: **API keys**, der **Device login (OAuth)** (standardmäßig aus) und ob **Every user may use the API** gilt (aus: nur Administratoren und Benutzer mit der Berechtigung *API access*), sowie wie lange die Tokens von Geräten gültig sind (**Access token lifetime**, **Refresh token lifetime**). Wird ein Anmeldeweg abgeschaltet, funktionieren seine Schlüssel oder Geräte sofort nicht mehr; wird er wieder eingeschaltet, sind sie wieder da. |
| **Extensions** | Erweiterungen installieren und entfernen. Siehe [Erweiterungen verwalten](extensions.md). |

![Der Tab Agents der Admin-Seite](../../images/admin-agents.png)

![Der Tab API access der Admin-Seite mit eingeschaltetem Device Login](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## Der Datenordner

Alles, was Marginalia speichert, liegt im Ordner `.marginalia` im Home-Verzeichnis des Benutzers, unter dem es läuft (beim
[Docker-Setup](../getting-started/docker-server.md) ist das `./data` auf dem Host):

| Pfad | |
|---|---|
| `marginalia.sqlite` (mit `-wal`, `-shm`) | Die Datenbank: Benutzer, Bücher, Lorebooks, Einstellungen, alles. |
| `secret.key` | Schlüssel, der die API-Schlüssel in der Datenbank verschlüsselt. Wird beim ersten Start angelegt und ist nur für seinen Eigentümer lesbar (unter Linux und macOS); ohne ihn lassen sich gespeicherte API-Schlüssel nicht lesen. Ist er für andere Benutzer des Computers lesbar, steht das im Log: `chmod 600 secret.key`. |
| `db-backups/` | [Datenbank-Backups](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Buch-Backups](../books/backups.md) jedes Benutzers. |
| `extensions/` | JAR-Dateien der installierten [Erweiterungen](extensions.md). |
| `update/` | Die Dateien, über die Marginalia und der [Update-Watcher](updates.md#setting-up-the-watcher) eines Docker-Servers miteinander kommunizieren: der Status, das Log des letzten Updates, die Anforderung. |
| `agent-workspaces/<agent id>/` | Die Dateien eines [Agenten](../agents.md#the-working-copy) (seine Notizen und Berichte, die er zwischen den Läufen behält). |
| `agent-runs/<run id>/` | Was ein Lauf eines Agenten aufbewahrt: den Ausgangsstand des Buches (um dir die Änderungen zu zeigen; wird zusammen mit der Arbeitskopie entfernt), die Checkpoints und die Befunde (werden entfernt, wenn die Bereinigung den Lauf endgültig löscht). |
| `desktop/logs/` | Logs der [Desktop-App](../getting-started/desktop-app.md). |

Um eine ganze Installation zu sichern, beende Marginalia und kopiere diesen Ordner (einschließlich `secret.key`). Während es läuft, verwende
[Datenbank-Backups](database-backups.md) für die Datenbank; Buch-Backups und Erweiterungen sind gewöhnliche Dateien und können
jederzeit kopiert werden.
