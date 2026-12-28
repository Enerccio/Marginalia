---
label: Administration
order: 910
icon: tools
---

# Administration

Administratoren verwalten die Marginalia-Installation: Benutzerkonten, Datenbanksicherungen, die Bereinigung gelöschter Daten, Updates und Erweiterungen. Das erste Konto, das beim [ersten Start](../getting-started/first-start.md) angelegt wird, ist ein Administrator; es kann auch andere Benutzer zu Administratoren machen.

Administratoren sind zugleich normale Benutzer mit eigenen Büchern. Sie sehen weder die Bücher, Lorebooks oder Einstellungen anderer Benutzer, sondern nur die Lorebooks und Protokolle, die diese Benutzer mit allen teilen.

<a id="the-admin-page"></a>

## Die Admin-Seite

Administratoren haben unten im Arbeitsbereich eine Schaltfläche **Administration**. Im [Smartphone-Layout](../phone.md#administration) (ein Fenster, das schmaler als 768 Pixel ist) ist es der Tab **Administration** der Seitenleiste. Sie öffnet die Admin-Seite mit diesen Tabs:

| Tab | |
|---|---|
| **Benutzer** | Konten anlegen, bearbeiten und löschen sowie Benutzern [Berechtigungen](permissions.md) geben. Siehe [Benutzer](users.md). |
| **Datenbanksicherungen** | Sicherungen der gesamten Datenbank, auf Abruf oder nach Zeitplan, und deren Wiederherstellung. Siehe [Datenbanksicherungen](database-backups.md). |
| **Bereinigung** | Gelöschte Daten endgültig entfernen. Siehe [Bereinigung](cleanup.md). |
| **Ressourcendateien** | Dateien von Ressourcen finden, die nicht mehr verwendet werden, sie als ZIP herunterladen und von der Festplatte löschen. Siehe [Ressourcendateien](resource-files.md). |
| **Speicherorte** | Ordner außerhalb des Datenordners für große Dateien wie Videos, und wer sie verwenden darf. Siehe [Speicherorte](storage-locations.md). |
| **Hilfeassistent** | Der Chat, der Fragen anhand des Handbuchs beantwortet: das Modell, die Prompts und wer die Kosten trägt. Siehe [Hilfeassistent](help-assistant.md). |
| **Agenten** | Der System-Prompt und der Kompaktierungs-Prompt, denen Agenten folgen, wenn weder sie noch ihr Benutzer einen eigenen haben. Leer bedeutet der eingebaute Prompt; das Info-Symbol enthält **Standardvorlage einfügen**, das ihn einfügt, damit du eine Kopie bearbeiten kannst. Was Benutzer mit Agenten tun dürfen, ist ihre [Berechtigung](permissions.md). Dazu **Agenten dürfen Nachrichten an die Webhooks der Benutzer senden**: Der Server ruft die Adresse auf, die ein Benutzer in seinen Einstellungen eingetragen hat, wenn ein Agent ihn braucht und die Anwendung bei ihm geschlossen ist ([Wenn du nicht da bist](../agents.md#when-you-are-not-there)); schalte das aus, wo das nicht akzeptabel ist. |
| **Befehle der Agenten** | Welche Befehle jede Art von Agent erhalten kann: ein Tab für **Buch-Agenten** (standardmäßig alle Befehle) und einer für **Lorebook-Agenten** (standardmäßig die Befehle der Lorebooks und der Erweiterungen, die mit Lorebooks arbeiten). Hake einen Befehl an, um ihn dieser Art von Agent anzubieten, zum Beispiel einen Namensgenerator den Lorebook-Agenten, oder nimm den Haken weg, um ihn ihnen vorzuenthalten; Befehle, die nur zusammen funktionieren (eine Liste von Namenskategorien und der Namensgenerator), werden gemeinsam an- und abgehakt; ein Agent erhält trotzdem nur die Befehle, die seine eigene Liste erlaubt. Was du an- oder abhakst, bleibt so bestehen, auch wenn die Erweiterung des Befehls erneut installiert oder aktualisiert wird; die Zurücksetzen-Schaltfläche stellt den Standard des Befehls wieder her. |
| **Statistik** | Ob die [Schreibstatistik](../books/statistics.md) überhaupt aufgezeichnet wird, wie lange sie aufbewahrt wird, und das Löschen der Statistik eines Benutzers oder aller. Siehe [Statistik](statistics.md). |
| **Jobs** | Das Protokoll von allem, was an eine externe KI gerichtet wurde (wer, wann, welche Aufrufe, wie sie endeten), ein Filter, der alte Einträge von Hand löscht, und die Seite `/jobs` mit den Jobs, die gerade laufen. Siehe [Jobs](jobs.md). |
| **GPUs** | Eine Grafikkarte, die sich das Sprachmodell sowie die Bild- und Sprachserver teilen: die GPUs, die GPU-Sperren (wie jedes Modell geladen und die Karte davon befreit wird) und die Schritte, die sie ausführen, was jede GPU gerade hält, und **Jetzt entladen**. Siehe [GPUs](gpus.md). |
| **Aktualisieren** | Auf einem Docker-Server: die laufende Version, die neueste Version des Branches, dem der Server folgt, und die Schaltfläche, die Marginalia aktualisiert und neu startet. Siehe [Updates](updates.md). |
| **API-Zugriff** | Wie sich Programme an der [HTTP-API](../account.md#api-keys) anmelden dürfen: **API-Schlüssel**, die **Geräteanmeldung (OAuth)** (standardmäßig aus) und ob **Alle Benutzer dürfen die API verwenden** (aus: nur Administratoren und Benutzer mit der Berechtigung *API-Zugriff*), und wie lange die Tokens von Geräten gültig sind (**Access token lifetime**, **Refresh token lifetime**). Wenn du einen Weg ausschaltest, enden seine Schlüssel oder Geräte sofort; schaltest du ihn wieder ein, funktionieren sie wieder. |
| **Erweiterungen** | Erweiterungen installieren und entfernen. Siehe [Erweiterungen verwalten](extensions.md). |

![Der Tab Agenten der Admin-Seite](../../images/admin-agents.png)

![Der Tab Befehle der Agenten: der Namensgenerator ist für die Lorebook-Agenten angehakt](../../images/admin-agent-commands.png)

![Der Tab API-Zugriff der Admin-Seite mit eingeschalteter Geräteanmeldung](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## Der Datenordner

Alles, was Marginalia speichert, liegt im Ordner `.marginalia` im Home-Verzeichnis des Benutzers, der Marginalia ausführt (`./data` auf dem Host beim [Docker-Setup](../getting-started/docker-server.md)):

| Pfad | |
|---|---|
| `marginalia.sqlite` (mit `-wal`, `-shm`) | Die Datenbank: Benutzer, Bücher, Lorebooks, Einstellungen, alles. |
| `secret.key` | Schlüssel, der die API-Schlüssel in der Datenbank verschlüsselt. Wird beim ersten Start erstellt und ist nur für seinen Besitzer lesbar (unter Linux und macOS); ohne ihn lassen sich gespeicherte API-Schlüssel nicht lesen. Ist er für andere Benutzer des Computers lesbar, steht das im Protokoll: `chmod 600 secret.key`. |
| `db-backups/` | [Datenbanksicherungen](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Buchsicherungen](../books/backups.md) jedes Benutzers. |
| `extensions/` | Installierte JARs der [Erweiterungen](extensions.md). |
| `update/` | Die Dateien, über die Marginalia und der [Update-Watcher](updates.md#setting-up-the-watcher) eines Docker-Servers miteinander kommunizieren: der Status, das Protokoll des letzten Updates, die Anforderung. |
| `agent-workspaces/<agent id>/` | Die Dateien eines [Agenten](../agents.md#the-working-copy) (seine Notizen und Berichte, die er zwischen den Läufen aufbewahrt). |
| `agent-runs/<run id>/` | Was ein Lauf eines Agenten aufbewahrt: der Anfang des Buchs (um dir die Änderungen zu zeigen, wird mit der Arbeitskopie entfernt), die Checkpoints und die Ergebnisse (werden entfernt, wenn der Lauf von der Bereinigung gelöscht wird). |
| `desktop/logs/` | Protokolle der [Desktop-App](../getting-started/desktop-app.md). |

Um eine ganze Installation zu sichern, beende Marginalia und kopiere diesen Ordner (einschließlich `secret.key`). Solange Marginalia läuft, nutze für die Datenbank die [Datenbanksicherungen](database-backups.md); Buchsicherungen und Erweiterungen sind einfache Dateien und können jederzeit kopiert werden.
