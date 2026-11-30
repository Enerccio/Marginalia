---
label: Jobs
order: 86
---

# Jobs

Alles, was die Anwendung von einer **externen KI** verlangt, ist ein *Job*: eine Generierung, eine Zusammenfassung, eine Anmerkung, ein Agentenlauf, ein in Audio
umgewandeltes Kapitel, ein Bild. Jeder Job wird protokolliert: mit dem Benutzer, für den er lief, wann er begann und endete, wie er endete, und jedem *Aufruf*,
den er an ein Modell oder an ein Sprach- oder Bild-Backend gerichtet hat, wiederum mit eigenem Beginn und Ende. Der Tab **Jobs** der Admin-Seite zeigt das Protokoll;
die Seite `/jobs` zeigt, was gerade jetzt läuft.

Es werden nur Metadaten aufbewahrt: wer, wann, wie lange, welche KI oder welcher Server (der Name der KI oder der Host des Sprach- oder Bildservers; niemals
der Pfad der Adresse oder die Query), das Modell, wie der Aufruf endete und die kurze Fehlermeldung eines Fehlschlags. **Kein Prompt, keine Antwort, kein Text** wird
jemals gespeichert.

<a id="what-is-one-job"></a>

## Was ein einzelner Job ist

- Eine **Anfrage, die nichts zu einer Gruppe zusammenfasst** (eine Generierung, eine Anmerkung, eine Neufassung, eine Impersonation, eine Zusammenfassung eines Teils, eine Frage an den Hilfe-Assistenten, eine Anfrage eines Plugins wie die Übersetzung eines Teils oder ein Lore-Eintrag), ist ein eigener Job mit einem Aufruf. Seine Art ist die Art der Arbeit (`generation`, `annotate`, `summary`...).
- Ein **Neuschreiben der Zusammenfassungen** ist ein Job (`summary`) mit einem Aufruf pro geschriebener Zusammenfassung.
- Eine **Arbeitssitzung eines Agentenlaufs** ist ein Job (`agent`) mit einem Aufruf pro Runde des Agenten; ein Lauf, der pausiert und fortgesetzt wird, hat für jede Sitzung einen Job, und die Anfragen eines Unteragenten sind eigene Jobs.
- Eine **Umwandlung in Audio** ist ein Job (`audiobook`) pro Stapel von Teilen, mit den Anfragen des Labelling-Modells und jedem gesprochenen Stück als Aufrufen.
- Ein vom **Image Generator** erzeugtes Bild ist ein eigener Job (`image-generator`) mit einem Bildaufruf.

<a id="what-runs-now-jobs"></a>

## Was jetzt läuft: `/jobs`

![Die Seite /jobs mit einer laufenden Generierung](../../images/jobs-live.png)

Öffnen Sie `/jobs` unter der Adresse Ihres Marginalia (zum Beispiel `http://localhost:8080/jobs`; der Link **Open the live view** des Tabs
tut das). Die Seite verlangt wie jede andere Seite die Anmeldung und zeigt Benutzern, die keine Administratoren sind, nichts. Die Liste wird alle
zwei Sekunden aktualisiert und zeigt für jeden laufenden Job den Benutzer, die Art, wie lange er schon läuft, wie viele seiner Aufrufe erledigt sind und was gerade
unterwegs ist (die KI oder der Server und wie lange der Aufruf schon wartet), sowie das Buch des Laufs, für den der Job arbeitet, mit dessen **Stop**. Sie ist der schnelle Blick, wenn der Server beschäftigt wirkt: Eine lange Liste von Aufrufen, die auf
ein einziges Modell warten, sagt Ihnen, warum alles langsam ist.

Unter den Jobs listet **Runs** auf, was gerade an einem Buch arbeitet und verhindert, dass Teile davon gelöscht oder unter ihm verändert werden
(siehe das [Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs), das jedem Benutzer dasselbe für die eigenen
Bücher zeigt): den Benutzer, das Buch, was er tut, wo er steht (was das Panel sagt: *Waiting for the model*, *The model is thinking/writing...*, *Working*, *Waits
for you*, und bei einer Generierung deren Phase, etwa *INFERENCE*, während sie ihren Teil schreibt; das Fenster eines geöffneten Buchs zeigt dort nichts), seit wann und wie viele Objekte er festhält (das Buch, Teile). Das Fenster eines geöffneten Buchs ist ebenfalls ein Lauf. **Stop**
stoppt den Lauf so, wie es sein Benutzer tun würde. **End** beendet nach einer Rückfrage einen Lauf, ohne seine Arbeit zu stoppen: Was er festhält, wird sofort
zurückgegeben. Verwenden Sie es nur für einen Lauf, der nie endet; seine Arbeit kann noch schreiben, wenn sie wieder aufwacht. Die meisten solchen Läufe enden von selbst: Ein Lauf,
für den eine Stunde lang nichts gearbeitet hat und der weder auf Sie noch auf sein Modell wartet, wird vom Server beendet, ebenso das Fenster einer Seite,
die geschlossen wurde.

<a id="the-log-the-jobs-tab"></a>

## Das Protokoll: der Tab Jobs

![Der Tab Jobs der Admin-Seite](../../images/admin-jobs.png)

| | |
|---|---|
| **User, Kind, Status** | Filter. Die *Art* ist das, was der Job ist (`generation`, `summary`, `annotate`, `agent`, `audiobook`, `image-generator`...); eine Anfrage von Code, der seine Arbeit nicht benannt hat, ist `untagged`. |
| **Older than (days)** | Nur die Jobs, die vor so vielen Tagen oder früher begonnen haben. |
| **Refresh** | Liest das Protokoll neu ein. |
| **Delete these jobs** | Löscht nach einer Rückfrage, die die Anzahl nennt, die vom Filter angezeigten Jobs und ihre Aufrufe endgültig. Ist kein Filter gesetzt, wird das gesamte Protokoll gelöscht. |
| **Open the live view** | Öffnet `/jobs` in einem neuen Browser-Tab. |

Klicken Sie auf eine Zeile, um die Aufrufe des Jobs zu sehen: den Typ (Sprachmodell, Audio, Bild), die KI oder den Server, das Modell, Beginn, Ende, Dauer,
Status und den Fehler eines fehlgeschlagenen Aufrufs. Ein als fehlgeschlagen angezeigter Job hat einen Aufruf gemacht, der fehlgeschlagen ist, oder wurde von dem Code, der ihn ausgeführt hat,
als fehlgeschlagen beendet; ein abgebrochener Aufruf ist einer, den Sie gestoppt haben (oder einer, der noch lief, als sein Job endete).

![Die Aufrufe einer Hörbuch-Umwandlung](../../images/admin-jobs-calls.png)

Ein fehlgeschlagener Job zeigt, welcher Aufruf fehlgeschlagen ist und warum:

![Eine fehlgeschlagene Umwandlung mit dem Fehler ihres Sprachaufrufs](../../images/admin-jobs-failed.png)

**Nichts wird von selbst gelöscht.** Das Protokoll wächst mit jeder Anfrage, leeren Sie es also von Zeit zu Zeit: Setzen Sie *Older than (days)*
(zum Beispiel 30), sehen Sie sich an, was aufgelistet wird, und löschen Sie. Die [Bereinigung](cleanup.md) entfernt die Jobs eines Benutzers zusammen mit dem Benutzer.

![Die Jobs, die älter als 30 Tage sind, und die Rückfrage, bevor sie gelöscht werden](../../images/admin-jobs-old.png)

![Die Rückfrage, bevor die Jobs gelöscht werden](../../images/admin-jobs-delete.png)

Ein Job wird in das Protokoll geschrieben, wenn er endet; ein noch laufender Job steht nur auf `/jobs`. Wird die Anwendung gestoppt, gehen die laufenden Jobs
verloren (sie wurden nie beendet). Ein Job, den niemand beendet hat und der eine halbe Stunde lang keinen Aufruf macht, wird als abgeschlossen beendet.
