---
label: Berechtigungen
order: 95
---

# Berechtigungen

Eine Berechtigung erlaubt es einem Benutzer, etwas zu tun, das nicht für alle gedacht ist. Administratoren erteilen Berechtigungen einzeln an Benutzer; wer keine hat, kann alles andere in Marginalia wie gewohnt tun (Bücher schreiben, Lorebooks aufbauen, die Modelle nutzen, die Administratoren [teilen](../inference-providers.md#shared-providers)).

| Berechtigung | Was sie erlaubt | Einstellungen |
|---|---|---|
| **Eigene Modelle anlegen** | [Inferenz-Anbieter](../inference-providers.md) hinzufügen: Ohne sie kann der Benutzer nur die Anbieter nutzen, die Administratoren teilen; die Anbieter, die er bereits hat, funktionieren weiter und können weiterhin bearbeitet werden. | |
| **Hilfeassistent** | Den [Hilfeassistenten](help-assistant.md) fragen, den Chat, der aus dem Handbuch antwortet. | **Limits anwenden** und **Navigation in der Oberfläche erlauben**, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |
| **Agenten** | (Experimentell, siehe [Agenten](../agents.md)) Die Tabs **Buch-Agenten** und **Lorebook-Agenten**: [Agenten](../agents.md) anlegen, klonen und auf einem Buch oder einem Lorebook ausführen. | **Maximale Anzahl Agenten**, **Gleichzeitige Läufe**, **Gleichzeitige Anfragen an das Modell (je Lauf)**, **Token-Budget eines Laufs** und die Kontingente für Kopien und Dateien, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |
| **Versionsverlauf** | Die höchste Anzahl an [Versionen eines Abschnitts](../books/version-history.md#how-many-versions-are-kept), die der Verlauf der Bücher des Benutzers aufbewahrt. Jeder Benutzer hat sie mit 50 (auch ein Benutzer ohne diese Zeile); eine Berechtigung, die nicht erteilt ist, bedeutet: kein Verlauf für diesen Benutzer. | **Aufbewahrte Versionen je Abschnitt**, eine Obergrenze, die die Ordner, die Bücher und der Benutzer nicht erhöhen können. Eine leere Zahl setzt hier kein Limit. Eine Berechtigung, die du hinzufügst, startet bei 50. |
| **API-Zugriff** | Schlüssel der [HTTP-API](../account.md#api-keys): Programme, die als der Benutzer in dessen Büchern handeln. Wird die Berechtigung entzogen, funktionieren die Schlüssel des Benutzers nicht mehr. Administratoren brauchen keine Berechtigung, und nur sie können einem Schlüssel Zugriff auf das Update oder die Erweiterungen geben. | |
| **Benachrichtigungen** | Die [Nachricht an eine URL](../agents.md#when-you-are-not-there), die der Server sendet, wenn ein Agent den Benutzer braucht und keine Oberfläche geöffnet ist. Der Server ruft eine Adresse auf, die der Benutzer eingegeben hat, daher ist dies eine eigene Berechtigung: Ohne sie fehlen die Felder in den Einstellungen des Benutzers, und es wird nichts gesendet. | **Adressen auf diesem Rechner und in privaten Netzwerken erlauben**, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |

Administratoren haben immer alle Berechtigungen, sie brauchen keine, also gibt es nichts, was man ihnen erteilen müsste (die Schaltflächen und Bereiche eines Administrators hängen nie von einer Berechtigung ab). Neue Benutzer haben keine Berechtigung: Erteile ihnen gleich nach dem [Hinzufügen](users.md#adding-a-user), was sie brauchen.

<a id="giving-and-taking-permissions"></a>

## Berechtigungen erteilen und entziehen

Die Schlüssel-Schaltfläche unter **Admin → Users**, in der Zeile des Benutzers, öffnet die Berechtigungen dieses Benutzers:

![Die Berechtigungen eines Benutzers](../../images/permissions-dialog.png)

Das Fenster ist eine Tabelle der Berechtigungen, die der Benutzer hat, mit drei Spalten:

| Spalte | |
|---|---|
| **Name** | Die Berechtigung. Eine Berechtigung mit Einstellungen hat einen Pfeil vor ihrem Namen, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |
| **Erteilt** | Ob die Berechtigung wirkt. Eine Berechtigung, die nicht erteilt ist, ist dasselbe wie keine, wird aber samt ihren Einstellungen aufbewahrt, sodass du sie für eine Weile ausschalten und wieder einschalten kannst. |
| Die Papierkorb-Schaltfläche | Löscht die Berechtigung (und ihre Einstellungen) endgültig. |

Um eine Berechtigung zu erteilen, klicke über der Tabelle auf **Berechtigung hinzufügen** und wähle eine der Berechtigungen, die der Benutzer noch nicht hat; sie wird der Tabelle hinzugefügt, erteilt. Gespeichert wird erst, wenn du auf **Speichern** klickst:

![Eine Berechtigung zum Hinzufügen auswählen](../../images/permissions-add.png)

- **Speichern** ist ausgeschaltet, solange es nichts zu speichern gibt.
- **Beenden** schließt das Fenster; bei ungespeicherten Änderungen fragt es zuerst nach, sodass keine Änderung versehentlich verloren geht.
- Eine Berechtigung, die du löschst, bleibt bis zum Speichern in der Tabelle und wird beim Speichern endgültig gelöscht. Bis dahin bekommst du sie zurück, indem du das Fenster mit **Beenden** ohne Speichern schließt.

Nach dem Speichern wird die Seite des Benutzers neu geladen, wenn er angemeldet ist, sodass die Schaltflächen und Bereiche, die von den Berechtigungen abhängen, sofort erscheinen oder verschwinden. Deine eigene Seite wird nicht neu geladen, auch wenn du deine eigenen Berechtigungen änderst.

<a id="settings-of-a-permission"></a>

## Einstellungen einer Berechtigung

Manche Berechtigungen haben Einstellungen, die zum Benutzer gehören, nicht zur ganzen Installation. Die Zeile einer solchen Berechtigung beginnt mit einem Pfeil: Klicke darauf, um die Einstellungen aufzuklappen (beim Öffnen des Fensters sind sie zugeklappt, eine gerade hinzugefügte Berechtigung ist aufgeklappt), und klicke erneut, um sie zuzuklappen. Das Zuklappen hält nur eine lange Liste kurz; es ändert nichts und zählt nicht als ungespeicherte Änderung.

![Die Einstellungen der Berechtigung Hilfeassistent](../../images/permissions-settings.png)

**Hilfeassistent**, **Agenten** und **Benachrichtigungen** haben welche. Die des Hilfeassistenten:

| Einstellung | |
|---|---|
| **Limits anwenden** | Ob bei einem geteilten Modell die Fragen des Benutzers wie jede andere Anfrage auf sein Limit und seine Nutzung angerechnet werden, siehe [Wer zahlt](help-assistant.md#who-pays). Standardmäßig aus. |
| **Navigation in der Oberfläche erlauben** | Erlaubt dem Assistenten, einen Bereich zu öffnen, einen Tab auszuwählen oder den Dialog zum Hinzufügen zu öffnen, wenn der Benutzer ihn bittet, ihm den Weg zu zeigen, siehe [Den Weg zeigen](help-assistant.md#showing-the-way). Standardmäßig aus. |

Die der Agenten; ein leeres Feld bedeutet den Standardwert:

| Einstellung | |
|---|---|
| **Maximale Anzahl Agenten** | Wie viele Agenten der Benutzer haben kann, die Klone eines Agenten eingeschlossen. Bei leerem Feld fünf. Null erlaubt dem Benutzer, seine Agenten zu behalten und auszuführen, aber keinen weiteren anzulegen oder zu klonen. Ein gelöschter Agent gibt seinen Platz frei. |
| **Gleichzeitige Läufe** | Wie viele Läufe des Benutzers gleichzeitig arbeiten können. Bei leerem Feld einer. |
| **Gleichzeitige Anfragen an das Modell (je Lauf)** | Wie viele Anfragen an das Modell ein Lauf gleichzeitig offen haben kann, der Agent und seine [Sub-Agenten](../agents.md#sub-agents) zusammen. Bei leerem Feld eine: Während ein Sub-Agent das Modell fragt, wartet der Agent, und umgekehrt. Mehr lässt Sub-Agenten parallel zum Agenten arbeiten (das Modell des Agenten kann außerdem eine eigene [Obergrenze für Anfragen](../inference-providers.md#general-settings) haben, die ebenfalls gilt). |
| **Token-Budget eines Laufs** | Die höchste Anzahl an Tokens (gesendet und erzeugt), die ein Lauf des Benutzers verbrauchen darf. Leer oder null bedeutet kein Limit. |
| **Arbeitskopien** | Wie viele Arbeitskopien von Büchern die Läufe des Benutzers gleichzeitig aufbewahren. Ein Lauf, der nicht beendet ist, behält seine Kopie, ein pausierter ebenfalls, und gibt sie zurück, wenn er beendet, gestoppt oder gelöscht wird. Leer oder null bedeutet kein Limit außer der Anzahl der Agenten. |
| **Größte Datei (KB)** | Die größte Datei, die ein Agent des Benutzers in seinen Arbeitsbereich schreiben kann. Bei leerem Feld 1024 (1 MB). |
| **Größe des Arbeitsbereichs (MB)** | Wie viel alle Dateien im Arbeitsbereich eines Agenten des Benutzers zusammen einnehmen dürfen. Bei leerem Feld 20. |
| **Dateien in einem Arbeitsbereich** | Wie viele Dateien der Arbeitsbereich eines Agenten des Benutzers enthalten kann, Ordner sind kostenlos. Bei leerem Feld 500. |
| **Checkpoints eines Laufs (MB)** | Wie viel alle [Checkpoints](../agents.md#checkpoints) eines Laufs (Wiederherstellungspunkte der Arbeitskopie und ihres Arbeitsbereichs) zusammen einnehmen dürfen; ein Teil davon bleibt für die automatischen reserviert. Bei leerem Feld 100. |

![Die Einstellungen der Berechtigung Agenten](../../images/permissions-settings-agents.png)

Die der Benachrichtigungen:

| Einstellung | |
|---|---|
| **Adressen auf diesem Rechner und in privaten Netzwerken erlauben** | Eine Unterberechtigung: Das Kontrollkästchen lässt sich nur ankreuzen, solange **Benachrichtigungen** erteilt ist (sonst ist es ausgegraut, und der Entzug der Berechtigung entfernt das Häkchen). Ohne sie werden nur Adressen im Internet aufgerufen: nicht `localhost`, kein privates Netzwerk (`10.x.x.x`, `172.16-31.x.x`, `192.168.x.x`), keine Link-Local- oder Shared-Adresse (`169.254.x.x`, wo Cloud-Hosts ihren Metadatendienst haben, `100.64-127.x.x`), nicht die Unique-Local-Adressen von IPv6. Kreuze es für einen Benutzer an, dessen ntfy oder Gotify auf demselben Rechner oder in deinem eigenen Netzwerk läuft. Standardmäßig aus. Ein Name wird anhand der Adressen geprüft, in die er aufgelöst wird; ein Name, der auf eine private Adresse zeigt, wird also ebenfalls abgelehnt, genauso einer, der nicht gefunden werden kann. |

Administratoren brauchen weder die Berechtigung noch die Unterberechtigung: Sie erhalten die Nachrichten und dürfen lokale Adressen verwenden. Lass die Unterberechtigung auf einem Server, den du mit Leuten teilst, denen du nicht voll vertraust, ausgeschaltet: Sonst würde der Server Anfragen an alles stellen, was der Benutzer eingibt, innerhalb deines Netzwerks.

<a id="when-permissions-were-introduced"></a>

## Als die Berechtigungen eingeführt wurden

Vor den Berechtigungen waren **Benutzer können eigene Modelle anlegen** und der Schalter **Aktiviert** des Hilfeassistenten (mit **Limits anwenden** und **Navigation in der Oberfläche erlauben**) Einstellungen der ganzen Installation. Marginalia hat sie beim Update in Berechtigungen überführt: Jeder Benutzer, der damals existierte, erhielt **Eigene Modelle anlegen**, wenn alle Modelle anlegen konnten (das war der Standard), und **Hilfeassistent** mit denselben beiden Einstellungen, wenn der Assistent aktiviert war. Für sie ändert sich nichts, bis du es änderst; Benutzer, die du ab jetzt hinzufügst, starten ohne Berechtigung.
