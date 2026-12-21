---
label: Berechtigungen
order: 95
---

# Berechtigungen

Eine Berechtigung erlaubt einem Benutzer etwas, das nicht für alle gedacht ist. Administratoren erteilen den Benutzern Berechtigungen einzeln;
wer keine hat, kann alles andere in Marginalia wie gewohnt tun (Bücher schreiben, Lorebooks aufbauen, die Modelle verwenden, die
Administratoren [freigeben](../inference-providers.md#shared-providers)).

| Berechtigung | Was sie erlaubt | Einstellungen |
|---|---|---|
| **Eigene Modelle anlegen** | [Inferenzanbieter](../inference-providers.md) hinzufügen: Ohne sie kann der Benutzer nur die Anbieter verwenden, die die Administratoren freigeben. Die Anbieter, die er bereits hat, funktionieren weiter und lassen sich weiterhin bearbeiten. | |
| **Hilfeassistent** | Dem [Hilfeassistenten](help-assistant.md) Fragen stellen, dem Chat, der aus dem Handbuch antwortet. | **Limits anwenden** und **Navigation in der Oberfläche erlauben**, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |
| **Agenten** | (Experimentell, siehe [Agenten](../agents.md)) Die Tabs **Buch-Agenten** und **Lorebook-Agenten**: [Agenten](../agents.md) anlegen, klonen und auf ein Buch oder ein Lorebook ansetzen. | **Maximale Anzahl Agenten**, **Gleichzeitige Läufe**, **Gleichzeitige Anfragen an das Modell**, **Token-Budget eines Laufs** und die Kontingente für Kopien und Dateien, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |
| **Versionsverlauf** | Die höchste Zahl an [Versionen eines Abschnitts](../books/version-history.md#how-many-versions-are-kept), die der Verlauf der Bücher des Benutzers aufbewahrt. Jeder Benutzer hat sie mit 50 (auch ein Benutzer ohne diese Zeile); eine nicht erteilte Berechtigung bedeutet, dass es für diesen Benutzer keinen Verlauf gibt. | **Aufbewahrte Versionen je Abschnitt**, eine Obergrenze, die weder die Ordner noch die Bücher noch der Benutzer anheben können. Eine leere Zahl setzt hier kein Limit. Eine Berechtigung, die du hinzufügst, beginnt bei 50. |
| **API-Zugriff** | Schlüssel für die [HTTP API](../account.md#api-keys): Programme, die in den Büchern des Benutzers in dessen Namen handeln. Wird die Berechtigung entzogen, funktionieren die Schlüssel des Benutzers nicht mehr. Administratoren brauchen keine Berechtigung, und nur sie können einem Schlüssel Zugriff auf das Update oder die Erweiterungen geben. | |
| **Benachrichtigungen** | Die [Nachricht an eine URL](../agents.md#when-you-are-not-there), die der Server sendet, wenn ein Agent den Benutzer braucht und kein Bildschirm geöffnet ist. Der Server ruft eine Adresse auf, die der Benutzer eingegeben hat, deshalb ist dies eine eigene Berechtigung: Ohne sie fehlen die Felder in den Einstellungen des Benutzers, und es wird nichts gesendet. | **Adressen auf diesem Rechner und in privaten Netzwerken erlauben**, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |

Administratoren haben immer alle Berechtigungen, sie brauchen keine, also gibt es nichts, was man ihnen erteilen müsste (die Schaltflächen und Bereiche
eines Administrators hängen nie von einer Berechtigung ab). Neue Benutzer haben keine Berechtigung: Gib ihnen, was sie brauchen, gleich nachdem
du sie [hinzugefügt](users.md#adding-a-user) hast.

<a id="giving-and-taking-permissions"></a>

## Berechtigungen erteilen und entziehen

Die Schlüssel-Schaltfläche unter **Admin → Users**, in der Zeile des Benutzers, öffnet die Berechtigungen dieses Benutzers:

![Die Berechtigungen eines Benutzers](../../images/permissions-dialog.png)

Das Fenster ist eine Tabelle der Berechtigungen, die der Benutzer hat, mit drei Spalten:

| Spalte | |
|---|---|
| **Name** | Die Berechtigung. Eine Berechtigung mit Einstellungen hat einen Pfeil vor ihrem Namen, siehe [Einstellungen einer Berechtigung](#settings-of-a-permission). |
| **Erteilt** | Ob die Berechtigung wirkt. Eine nicht erteilte Berechtigung ist dasselbe wie keine, sie wird aber mitsamt ihren Einstellungen behalten, sodass du sie eine Zeit lang abschalten und wieder einschalten kannst. |
| Die Papierkorb-Schaltfläche | Löscht die Berechtigung (und ihre Einstellungen) endgültig. |

Um eine Berechtigung zu erteilen, klicke über der Tabelle auf **Berechtigung hinzufügen** und wähle eine der Berechtigungen, die der Benutzer noch nicht hat;
sie wird erteilt in die Tabelle aufgenommen. Gespeichert wird erst, wenn du auf **Speichern** klickst:

![Eine Berechtigung zum Hinzufügen auswählen](../../images/permissions-add.png)

- **Speichern** ist deaktiviert, solange es nichts zu speichern gibt.
- **Beenden** schließt das Fenster; bei ungespeicherten Änderungen wird zuerst nachgefragt, sodass eine Änderung nie versehentlich
  verworfen wird.
- Eine Berechtigung, die du löschst, bleibt in der Tabelle, bis du speicherst, und wird dann endgültig gelöscht. Davor holst du sie
  zurück, indem du das Fenster mit **Beenden** ohne Speichern schließt.

Nach dem Speichern wird die Seite des Benutzers neu geladen, wenn er angemeldet ist, sodass die Schaltflächen und Bereiche, die von den
Berechtigungen abhängen, sofort erscheinen oder verschwinden. Deine eigene Seite wird nicht neu geladen, auch dann nicht, wenn du deine eigenen Berechtigungen änderst.

<a id="settings-of-a-permission"></a>

## Einstellungen einer Berechtigung

Manche Berechtigungen haben Einstellungen, die zum Benutzer gehören, nicht zur gesamten Installation. Die Zeile einer solchen Berechtigung
beginnt mit einem Pfeil: Klicke darauf, um die Einstellungen aufzuklappen (beim Öffnen des Fensters sind sie zugeklappt, und eine Berechtigung, die du
gerade hinzugefügt hast, ist aufgeklappt), und klicke erneut, um sie zuzuklappen. Das Zuklappen dient nur dazu, eine lange Liste kurz zu halten; es ändert
nichts und zählt nicht als ungespeicherte Änderung.

![Die Einstellungen der Berechtigung Hilfeassistent](../../images/permissions-settings.png)

**Hilfeassistent**, **Agenten** und **Benachrichtigungen** haben solche Einstellungen. Die des Hilfeassistenten:

| Einstellung | |
|---|---|
| **Limits anwenden** | Bei einem freigegebenen Modell: ob die Fragen des Benutzers wie jede andere Anfrage auf sein Limit und seine Nutzung angerechnet werden, siehe [Wer bezahlt](help-assistant.md#who-pays). Standardmäßig aus. |
| **Navigation in der Oberfläche erlauben** | Lässt den Assistenten einen Bereich öffnen, einen Tab auswählen oder den Dialog zum Hinzufügen von etwas öffnen, wenn der Benutzer ihn bittet, ihm den Weg zu zeigen, siehe [Den Weg zeigen](help-assistant.md#showing-the-way). Standardmäßig aus. |

Die der Agenten; ein leeres Feld steht für den Standardwert:

| Einstellung | |
|---|---|
| **Maximale Anzahl Agenten** | Wie viele Agenten der Benutzer haben kann, die Klone eines Agenten eingeschlossen. Fünf, wenn leer. Bei null kann der Benutzer seine Agenten behalten und ausführen, aber keinen weiteren anlegen oder klonen. Ein gelöschter Agent gibt seinen Platz frei. |
| **Gleichzeitige Läufe** | Wie viele Läufe des Benutzers gleichzeitig arbeiten können. Einer, wenn leer. |
| **Gleichzeitige Anfragen an das Modell (je Lauf)** | Wie viele Anfragen an das Modell ein Lauf gleichzeitig offen haben kann, der Agent und seine [Sub-Agenten](../agents.md#sub-agents) zusammen. Eine, wenn leer: Während ein Sub-Agent das Modell befragt, wartet der Agent, und umgekehrt. Mehr lässt Sub-Agenten parallel zum Agenten arbeiten (das Modell des Agenten kann außerdem eine eigene [Obergrenze für Anfragen](../inference-providers.md#general-settings) haben, die ebenfalls gilt). |
| **Token-Budget eines Laufs** | Die Höchstzahl an Tokens (gesendete und erzeugte), die ein Lauf des Benutzers verbrauchen kann. Leer oder null bedeutet kein Limit. |
| **Arbeitskopien** | Wie viele Arbeitskopien von Büchern die Läufe des Benutzers gleichzeitig behalten. Ein nicht abgeschlossener Lauf behält seine Kopie, auch ein pausierter, und gibt sie zurück, wenn er abgeschlossen, gestoppt oder gelöscht wird. Leer oder null bedeutet kein Limit außer der Zahl der Agenten. |
| **Größte Datei (KB)** | Die größte Datei, die ein Agent des Benutzers in seinen Arbeitsbereich schreiben kann. 1024 (1 MB), wenn leer. |
| **Größe des Arbeitsbereichs (MB)** | Wie viel Platz alle Dateien im Arbeitsbereich eines Agenten des Benutzers zusammen belegen können. 20, wenn leer. |
| **Dateien in einem Arbeitsbereich** | Wie viele Dateien der Arbeitsbereich eines Agenten des Benutzers enthalten kann, Ordner zählen nicht. 500, wenn leer. |
| **Checkpoints eines Laufs (MB)** | Wie viel Platz alle [Checkpoints](../agents.md#checkpoints) eines Laufs (Wiederherstellungspunkte der Arbeitskopie und ihres Arbeitsbereichs) zusammen belegen können; ein Teil davon ist für die automatischen reserviert. 100, wenn leer. |

![Die Einstellungen der Berechtigung Agenten](../../images/permissions-settings-agents.png)

Die der Benachrichtigungen:

| Einstellung | |
|---|---|
| **Adressen auf diesem Rechner und in privaten Netzwerken erlauben** | Eine Unterberechtigung: Das Kästchen lässt sich nur ankreuzen, solange **Benachrichtigungen** erteilt ist (sonst ist es ausgegraut, und beim Entziehen der Berechtigung wird das Häkchen entfernt). Ohne sie werden nur Adressen im Internet aufgerufen: nicht `localhost`, kein privates Netzwerk (`10.x.x.x`, `172.16-31.x.x`, `192.168.x.x`), keine Link-Local- oder Shared-Adresse (`169.254.x.x`, wo Cloud-Anbieter ihren Metadatendienst betreiben, `100.64-127.x.x`), nicht die Unique-Local-Adressen von IPv6. Kreuze sie für einen Benutzer an, dessen ntfy oder Gotify auf demselben Rechner oder in deinem eigenen Netzwerk läuft. Standardmäßig aus. Ein Name wird anhand der Adressen geprüft, zu denen er aufgelöst wird. Ein Name, der auf eine private Adresse zeigt, wird also ebenfalls abgelehnt, genauso wie einer, der sich nicht auflösen lässt. |

Administratoren brauchen weder die Berechtigung noch die Unterberechtigung: Sie erhalten die Nachrichten und dürfen lokale Adressen verwenden. Auf einem
Server, den du mit Menschen teilst, denen du nicht vollständig vertraust, lass die Unterberechtigung ausgeschaltet: Sonst würde der Server Anfragen an alles
stellen, was der Benutzer eintippt, und zwar innerhalb deines Netzwerks.

<a id="when-permissions-were-introduced"></a>

## Als die Berechtigungen eingeführt wurden

Vor den Berechtigungen waren **Benutzer können eigene Modelle anlegen** und der Schalter **Aktiviert** des Hilfeassistenten (mit
**Limits anwenden** und **Navigation in der Oberfläche erlauben**) Einstellungen der gesamten Installation. Marginalia hat sie beim Update
in Berechtigungen überführt: Jeder damals vorhandene Benutzer erhielt **Eigene Modelle anlegen**, sofern alle Modelle anlegen
konnten (das war der Standard), und **Hilfeassistent** mit denselben beiden Einstellungen, sofern der Assistent aktiviert war. Für diese Benutzer ändert sich
nichts, bis du es änderst; Benutzer, die du von nun an hinzufügst, beginnen ohne Berechtigung.
