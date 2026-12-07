---
label: Reviewer
order: 2
---

# Reviewer

Lässt das Modell begutachten, was du geschrieben hast: Reaktionen von Lesern, die Kritik eines Lektors, eine Prüfung auf Widersprüche – was immer du im Prompt verlangst. Reviews werden beim Teil gespeichert, neben der Geschichte, und werden nie Teil des Buchs.

![Ein Review eines Teils der Geschichte](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Einen Teil begutachten

Das Menü (☰) jedes Teils im [Story-Editor](../books/story-editor.md) erhält ein Untermenü **Review**:

| Eintrag | |
|---|---|
| **View / Generate Review** | Öffnet den Review-Dialog. Hat der Teil noch kein Review, wird sofort eines erzeugt. |
| **Advanced Options** | Öffnet die [erweiterten Optionen](#advanced-options) und erzeugt dann ein Review damit. |
| **Delete Review** | Entfernt alle Reviews des Teils. |
| **View / Generate Thread** | Öffnet den [Review-Thread](#review-threads) des Teils. Hat der Teil noch keinen, wird sofort einer geschrieben. |
| **Thread: Advanced Options** | Die [erweiterten Optionen](#advanced-options) eines Threads; danach wird ein neuer Thread damit geschrieben. |
| **Delete Threads** | Entfernt alle Threads des Teils. |

Im Review-Dialog:

- mit **‹** / **›** blätterst du durch die Reviews des Teils; **›** beim letzten Review erzeugt ein neues;
- **Stop generating** unterbricht das Review, das gerade geschrieben wird;
- klicke auf den Text eines Reviews, um ihn zu bearbeiten; er wird gespeichert, sobald du außerhalb des Felds klickst;
- *Thinking Process* zeigt die Überlegungen von [Reasoning-Modellen](../inference-providers.md#reasoning-models);
- **Close** schließt den Dialog.

## Review-Threads

Ein Review-Thread ist das Review in Form einer Forumsdiskussion und sieht auch so aus: der Beitrag des Autors, der um Feedback bittet, dann die Kommentare der Leser, mit Antworten, die unter den jeweiligen Kommentaren eingerückt sind, samt Benutzernamen, Punktzahlen und Flairs. Das Modell schreibt nur die Namen, Punktzahlen, Flairs und Texte; die Avatare, Zeitangaben und Schaltflächen denkt sich das Plugin aus (nur die Schaltfläche **−** und die Linie links neben einem Kommentar haben eine Funktion: Sie klappen den Kommentar und seine Antworten ein).

![Ein Review-Thread: der Beitrag des Autors und die verschachtelten Kommentare der Leser](../../images/plugin-reviewer-thread.png)

Ein neuer Thread wird in Anfragen zu je einigen Kommentaren geschrieben (*Comments per request*), bis er so viele hat, wie unter *Comments in a new thread* angegeben; der Dialog zeigt die Kommentare, während sie entstehen. Danach:

- **Generate more** startet eine weitere Anfrage: Das Modell erhält den bisherigen Thread und schreibt neue Kommentare zum Beitrag oder Antworten auf beliebige Kommentare, auch tief in einer Diskussion. Die hinzugefügten Kommentare sind bis zur nächsten Anfrage als **new** markiert;
- mit **‹** / **›** blätterst du durch die Threads des Teils; **›** beim letzten schreibt einen neuen Thread;
- **Stop generating** bricht die Anfrage ab; was sie gerade geschrieben hat, wird verworfen, und der Thread bleibt, wie er war.

Der Thread verwendet dasselbe Modell, dasselbe Protokoll und denselben Kontext der Geschichte wie ein Review (siehe unten), mit dem **Thread Prompt** des Profils als Anfrage. Das Plugin fügt nach dem Prompt das Format der Antwort an (JSON mit dem Beitrag und den Kommentaren), sodass der Prompt nur beschreibt, worum es im Thread geht: die Leser, ihre Stimmung, worüber sie diskutieren. Das Modell muss JSON schreiben können; ein Anbieter, der ein JSON-Schema annimmt, wird aufgefordert, sich daran zu halten.

<a id="what-the-model-gets"></a>

## Was das Modell erhält

Standardmäßig verwendet das Review **denselben Prompt, aus dem der Teil geschrieben wurde** (*Use standard prompt info*): den System-Prompt mit der Lore und den Zusammenfassungen, die früheren Teile, dann den Teil selbst und schließlich den Review-Prompt. Das Modell begutachtet den Teil also mit dem vollständigen Kontext der Geschichte.

Der **Pre-Prompt** des Profils steht, falls gesetzt, als Systemnachricht ganz am Anfang.

<a id="advanced-options"></a>

## Erweiterte Optionen

| Option | |
|---|---|
| **Prompt Override** | Ein anderer Review-Prompt für dieses Review. Ist zunächst mit dem Prompt des Profils ausgefüllt. |
| **Use standard prompt info** | An: der Prompt, aus dem der Teil geschrieben wurde, wie oben. Aus: nur die Teile der Geschichte, mit den folgenden Optionen. |
| **Include Lorebook** | (nur wenn aus) Fügt die Lore hinzu, die beim Schreiben des Teils aktiv war. |
| **With summaries** | (nur wenn aus) Sendet zuerst die [Zusammenfassungen](../books/summaries.md) der Geschichte, dann die Teile nach der neuesten Zusammenfassung, so wie bei einer Generierung: Der Teil mit der neuesten Zusammenfassung und alles davor werden durch die Zusammenfassungen vertreten. Die Zusammenfassungen belegen zuerst ihren Platz im Token-Limit, die Teile erhalten den Rest, die neuesten zuerst. Eine Zusammenfassung, deren Geschichte nach ihrer Erstellung geändert wurde, wird nicht gesendet (das Review entfernt sie nicht). Aus: keine Zusammenfassungen, so viele der letzten Teile, wie hineinpassen. |
| **Send original text** | Wird nur angezeigt, wenn ein Übersetzer ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)) geladen ist. Aus: Das Review liest das Englisch hinter der übersetzten wörtlichen Rede, wie jedes Modell. An: Der begutachtete Teil (und, wenn *Use standard prompt info* aus ist, auch die früheren Teile) wird so gesendet, wie er gespeichert ist, mit der wörtlichen Rede in der Übersetzung. Der Prompt, aus dem der Teil geschrieben wurde (*Use standard prompt info* an), wurde aus dem Englischen aufgebaut und bleibt so. |
| **Token Limit** | (nur wenn aus) Wie viele Token der Geschichte gesendet werden: die Teile bis einschließlich des begutachteten, die neuesten zuerst, so viele, wie hineinpassen. Ist zunächst mit dem Platz ausgefüllt, den das Modell für den Prompt hat. |
| **Comments in a new thread**, **Comments per request** | (nur bei Threads) Wie im [Profil](#profiles), für diesen Thread. |

Ist *Use standard prompt info* aus, zeigt der Dialog die Größe der Anfrage an (*Total tokens*). **Generate** öffnet den Review-Dialog mit diesen Optionen; weitere Reviews, die in diesem Dialog erzeugt werden, verwenden sie ebenfalls. Bei einem Thread ersetzt der Prompt Override den Thread-Prompt, und *Generate* schreibt einen neuen Thread.

![Erweiterte Review-Optionen](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Profile

Die Einstellungen des Reviewers findest du unter **Settings → Extension Settings → Reviewer Settings**. Sie sind in **Profilen** organisiert:

![Die Einstellungen des Reviewers](../../images/plugin-reviewer-settings.png)

| Feld | |
|---|---|
| **Profile** | Das Profil, das bearbeitet wird – und das für alle Reviews verwendet wird. |
| **New**, **Rename**, **Delete** | Profile verwalten. Das Profil *_Default* kann weder umbenannt noch gelöscht werden. |
| **Reviewer Model** | Der [Inferenzanbieter](../inference-providers.md), der die Reviews schreibt. Leer: das Modell des Buchs. |
| **Reviewer Protocol** | Das [Protokoll](../protocols.md). Leer: das Protokoll des Buchs. |
| **Review Pre-Prompt (System)** | Eine Systemnachricht, die zuerst gesendet wird, z. B. *Du bist ein anspruchsvoller Lektor für Belletristik.* |
| **Review Post-Prompt (User)** | Die Bitte um das Review, wird zuletzt gesendet. |
| **Thread Prompt (User)** | Die Anfrage für einen [Review-Thread](#review-threads); das Format der Antwort wird danach angefügt. |
| **Comments in a new thread** | Wie viele Kommentare ein neuer Thread erhält (standardmäßig 30). |
| **Comments per request** | Wie viele Kommentare eine Anfrage verlangt (standardmäßig 10) und wie viele **Generate more** hinzufügt. |

Klicke oben auf der Seite *Settings* auf **Save**, um die Änderungen zu behalten.

Der Standard-Post-Prompt simuliert eine Diskussion in einem Forum für Geschichten: einen erfundenen Thread mit dreißig Antworten verschiedener Leser, positiven wie negativen. Weitere Ideen:

- *Liste die Widersprüche im letzten Teil im Vergleich zur früheren Geschichte auf. Zitiere die Stellen.*
- *Weise als Stillektor auf Klischees, Wiederholungen und schwache Verben im letzten Teil hin und mache Vorschläge.*
- *Beschreibe, wie sich jemand, der die Geschichte zum ersten Mal liest, am Ende dieses Teils fühlen würde und was er als Nächstes erwartet.*

Lege für jede Art von Review ein eigenes Profil an und wähle vor dem Begutachten das gewünschte aus. Ein günstigeres Modell für Reviews spart Kosten: Trage es als *Reviewer Model* des Profils ein.

<a id="storage"></a>

## Speicherung

Reviews und Threads werden beim jeweiligen Teil der Geschichte gespeichert und sind daher in [Buch-Backups](../books/backups.md) und Kopien enthalten. [Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) kopiert sie nicht. Profile werden in deinen Benutzereinstellungen gespeichert.
