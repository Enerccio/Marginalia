---
label: Jobs
order: 86
---

# Jobs

Alles, was die Anwendung von einer **externen KI** verlangt, ist ein *Job*: eine Generierung, eine Zusammenfassung, eine Annotation, ein Agentenlauf, ein in Audio umgewandeltes Kapitel, ein Bild. Jeder Job wird protokolliert: für welchen Benutzer er lief, wann er begann und endete, wie er endete und jeder *Aufruf*, den er an ein Modell oder an ein Sprach- oder Bild-Backend gerichtet hat, ebenfalls mit eigenem Beginn und Ende. Der Tab **Jobs** der Admin-Seite zeigt das Protokoll; die Seite `/jobs` zeigt, was gerade läuft.

Gespeichert werden nur Metadaten: wer, wann, wie lange, welche KI oder welcher Server (der Name der KI oder der Host des Sprach- oder Bildservers; nie der Adresspfad oder die Query), das Modell, wie der Job endete und die kurze Fehlermeldung bei einem Fehlschlag. **Kein Prompt, keine Antwort, kein Text** wird jemals gespeichert.

<a id="what-is-one-job"></a>

## Was ein Job ist

- Eine **Anfrage, die nichts bündelt** (eine Generierung, eine Annotation, eine Neufassung, eine Impersonation, eine Zusammenfassung eines Teils, eine Frage an den Hilfe-Assistenten, eine Anfrage eines Plugins wie die Übersetzung eines Teils oder eines Lore-Eintrags), ist ein eigener Job mit einem Aufruf. Seine Art ist die Art der Arbeit (`generation`, `annotate`, `summary` ...).
- Ein **Neuschreiben der Zusammenfassungen** ist ein Job (`summary`) mit einem Aufruf pro geschriebener Zusammenfassung.
- Eine **Arbeitssitzung eines Agentenlaufs** ist ein Job (`agent`) mit einem Aufruf pro Runde des Agenten; ein Lauf, der pausiert und fortgesetzt wird, hat für jede Sitzung einen Job, und die Anfragen eines Sub-Agenten sind eigene Jobs.
- Eine **Umwandlung in Audio** ist ein Job (`audiobook`) pro Stapel von Teilen, wobei die Anfragen des Labelling-Modells und jedes gesprochene Stück seine Aufrufe sind.
- Ein Bild, das mit dem **Bildgenerator** erzeugt wird, ist ein eigener Job (`image-generator`) mit einem Bildaufruf.

<a id="what-runs-now-jobs"></a>

## Was jetzt läuft: `/jobs`

![Die Seite /jobs mit einer laufenden Generierung](../../images/jobs-live.png)

Öffne `/jobs` unter der Adresse deines Marginalia (zum Beispiel `http://localhost:8080/jobs`; der Link **Die Live-Ansicht öffnen** des Tabs erledigt das). Die Seite verlangt den Login wie jede andere Seite und zeigt Benutzern, die keine Administratoren sind, nichts an. Die Liste wird alle zwei Sekunden aktualisiert und zeigt zu jedem laufenden Job den Benutzer, die Art, wie lange er läuft, wie viele seiner Aufrufe fertig sind und was gerade läuft (die KI oder der Server und wie lange der Aufruf wartet) sowie das Buch des Laufs, für den der Job arbeitet, mit seinem **Stopp**. Das ist der schnelle Blick, wenn der Server ausgelastet scheint: Eine lange Liste von Aufrufen, die auf ein Modell warten, verrät dir, warum alles langsam ist.

Unterhalb der Jobs listet **Läufe** auf, was gerade an einem Buch arbeitet und verhindert, dass Teile davon gelöscht oder unter ihm verändert werden (siehe das [Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs), das jedem Benutzer dasselbe für seine eigenen Bücher zeigt): der Benutzer, das Buch, was der Lauf tut, wo er steht (was das Panel sagt: *Waiting for the model*, *The model is thinking/writing...*, *Working*, *Waits for you*, und bei einer Generierung ihre Phase, etwa *INFERENCE*, während sie ihren Teil schreibt; das Fenster eines geöffneten Buchs zeigt dort nichts), seit wann und wie viele Objekte er festhält (das Buch, Teile). Das Fenster eines geöffneten Buchs ist ebenfalls ein Lauf. **Stopp** hält den Lauf an, so wie es sein Benutzer täte. **Beenden** beendet nach einer Rückfrage einen Lauf, ohne seine Arbeit anzuhalten: Was er festhält, wird sofort freigegeben. Nutze es nur für einen Lauf, der nie endet; seine Arbeit kann noch schreiben, wenn sie wieder aufwacht. Die meisten solcher Läufe enden von selbst: Ein Lauf, für den eine Stunde lang nichts gearbeitet hat und der weder auf dich noch auf sein Modell wartet, wird vom Server beendet, ebenso das Fenster einer Seite, die geschlossen wurde.

<a id="the-log-the-jobs-tab"></a>

## Das Protokoll: der Tab Jobs

![Der Tab Jobs der Admin-Seite](../../images/admin-jobs.png)

| | |
|---|---|
| **User, Kind, Status** | Filter. Die *Art* ist das, was der Job ist (`generation`, `summary`, `annotate`, `agent`, `audiobook`, `image-generator` ...); eine Anfrage von Code, der seine Arbeit nicht benannt hat, ist `untagged`. |
| **Älter als (Tage)** | Nur die Jobs, die vor so vielen Tagen oder früher begonnen haben. |
| **Aktualisieren** | Liest das Protokoll erneut. |
| **Diese Jobs löschen** | Löscht die Jobs, die der Filter anzeigt, samt ihren Aufrufen endgültig, nach einer Rückfrage, die nennt, wie viele es sind. Ist kein Filter gesetzt, wird das gesamte Protokoll gelöscht. |
| **Die Live-Ansicht öffnen** | Öffnet `/jobs` in einem neuen Tab. |

Klicke auf eine Zeile, um die Aufrufe des Jobs zu sehen: den Typ (Sprachmodell, Audio, Bild), die KI oder den Server, das Modell, Beginn, Ende, Dauer, Status und den Fehler eines fehlgeschlagenen Aufrufs. Ein Job, der als fehlgeschlagen angezeigt wird, hat einen Aufruf gemacht, der fehlschlug, oder wurde vom Code, der ihn ausführte, als fehlgeschlagen beendet; ein abgebrochener Aufruf ist einer, den du gestoppt hast (oder einer, der noch lief, als sein Job endete).

![Die Aufrufe einer Hörbuch-Umwandlung](../../images/admin-jobs-calls.png)

Ein fehlgeschlagener Job zeigt, welcher Aufruf fehlschlug und warum:

![Eine fehlgeschlagene Umwandlung mit dem Fehler ihres Sprachaufrufs](../../images/admin-jobs-failed.png)

**Nichts wird von selbst gelöscht.** Das Protokoll wächst mit jeder Anfrage, leere es also von Zeit zu Zeit: Setze *Älter als (Tage)* (zum Beispiel 30), sieh dir an, was aufgelistet wird, und lösche. Die [Bereinigung](cleanup.md) entfernt die Jobs eines Benutzers zusammen mit dem Benutzer.

![Die Jobs, die älter als 30 Tage sind, und die Rückfrage vor dem Löschen](../../images/admin-jobs-old.png)

![Die Rückfrage vor dem Löschen der Jobs](../../images/admin-jobs-delete.png)

Ein Job wird ins Protokoll geschrieben, wenn er endet; ein Job, der noch läuft, steht nur auf `/jobs`. Wenn die Anwendung stoppt, gehen die Jobs, die gerade liefen, verloren (sie wurden nie beendet). Ein Job, den niemand beendet hat und der eine halbe Stunde lang keinen Aufruf macht, wird als abgeschlossen beendet.
