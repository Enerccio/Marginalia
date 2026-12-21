---
label: Rezensent
order: 2
---

# Rezensent

Lässt das Modell prüfen, was du geschrieben hast: Leserreaktionen, die Kritik eines Lektors, eine Kontinuitätsprüfung – was immer du ihm als Prompt vorgibst. Rezensionen werden beim Abschnitt gespeichert, neben der Geschichte, und werden nie Teil des Buches.

![Die Rezension eines Abschnitts der Geschichte](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Einen Abschnitt prüfen

Das Menü (☰) jedes Abschnitts im [Story-Editor](../books/story-editor.md) bekommt ein Untermenü **Prüfen**:

| Eintrag | |
|---|---|
| **Rezension anzeigen / generieren** | Öffnet den Rezensionsdialog. Hat der Abschnitt noch keine Rezension, wird sofort eine generiert. |
| **Erweiterte Optionen** | Öffnet die [erweiterten Optionen](#advanced-options) und generiert dann mit ihnen eine Rezension. |
| **Rezension löschen** | Entfernt alle Rezensionen des Abschnitts. |
| **Thread anzeigen / generieren** | Öffnet den [Rezensions-Thread](#review-threads) des Abschnitts. Hat der Abschnitt noch keinen, wird sofort einer geschrieben. |
| **Thread: Erweiterte Optionen** | Die [erweiterten Optionen](#advanced-options) eines Threads; schreibt dann mit ihnen einen neuen Thread. |
| **Threads löschen** | Entfernt alle Threads des Abschnitts. |

Im Rezensionsdialog:

- **‹** / **›** blättern durch die Rezensionen des Abschnitts; **›** bei der letzten Rezension generiert eine neue;
- **Generierung stoppen** bricht die Rezension ab, die gerade geschrieben wird;
- klicke auf den Text einer Rezension, um ihn zu bearbeiten; er wird gespeichert, sobald du außerhalb des Feldes klickst;
- *Denkprozess* zeigt die Überlegungen von [Reasoning-Modellen](../inference-providers.md#reasoning-models);
- **Schließen** schließt den Dialog.

<a id="review-threads"></a>

## Rezensions-Threads

Ein Rezensions-Thread ist die Rezension als Forendiskussion, auch so dargestellt: der Beitrag des Autors, der um Feedback bittet, dann die Kommentare der Leser, Antworten eingerückt unter den Kommentaren, auf die sie antworten, mit Benutzernamen, Punktzahlen und Flairs. Das Modell schreibt nur die Namen, Punktzahlen, Flairs und Texte; die Avatare, die Zeitangaben und die Schaltflächen denkt sich das Plugin aus (nur die Schaltfläche **−** und die Linie links neben einem Kommentar bewirken etwas: Sie klappen den Kommentar und seine Antworten ein).

![Ein Rezensions-Thread: der Beitrag des Autors und die verschachtelten Kommentare der Leser](../../images/plugin-reviewer-thread.png)

Ein neuer Thread wird in Anfragen zu je einigen Kommentaren (*Kommentare pro Anfrage*) geschrieben, bis er *Kommentare eines neuen Threads* erreicht hat; der Dialog zeigt die Kommentare, während sie geschrieben werden. Danach gilt:

- **Mehr generieren** stellt eine weitere Anfrage: Das Modell erhält den bisherigen Thread und schreibt neue Kommentare zum Beitrag oder Antworten auf beliebige Kommentare, auch tief in einer Diskussion. Die hinzugefügten Kommentare sind bis zur nächsten Anfrage als **neu** markiert;
- **‹** / **›** blättern durch die Threads des Abschnitts; **›** beim letzten schreibt einen neuen Thread;
- **Generierung stoppen** bricht die Anfrage ab; was sie gerade geschrieben hat, wird verworfen, und der Thread bleibt, wie er war.

Der Thread verwendet dasselbe Modell, dasselbe Protokoll und denselben Story-Kontext wie eine Rezension (siehe unten), mit dem **Thread-Prompt (Benutzer)** des Profils als Anfrage. Das Plugin fügt nach dem Prompt das Format der Antwort an (JSON des Beitrags und der Kommentare), sodass der Prompt nur sagt, worum es im Thread geht: die Leser, ihre Stimmung, worüber sie diskutieren. Das Modell muss JSON schreiben können; ein Anbieter, der ein JSON-Schema annimmt, wird angewiesen, sich daran zu halten.

<a id="what-the-model-gets"></a>

## Was das Modell bekommt

Standardmäßig verwendet die Rezension **denselben Prompt, aus dem der Abschnitt geschrieben wurde** (*Standard-Promptinfo verwenden*): den System-Prompt mit dem Lore und den Zusammenfassungen, die früheren Abschnitte, dann den Abschnitt selbst und zuletzt den Rezensions-Prompt. Das Modell prüft den Abschnitt mit dem vollen Kontext der Geschichte.

Der **Vorprompt** des Profils steht, falls gesetzt, als Systemnachricht am Anfang.

<a id="advanced-options"></a>

## Erweiterte Optionen

| Option | |
|---|---|
| **Prompt überschreiben** | Ein anderer Rezensions-Prompt für diese Rezension. Anfangs steht darin der Prompt des Profils. |
| **Standard-Promptinfo verwenden** | An: der Prompt, aus dem der Abschnitt geschrieben wurde, wie oben. Aus: nur die Abschnitte der Geschichte, mit den Optionen unten. Wenn das Modell der Rezension eine [Grenze für die Inhaltseinstufung](../lorebooks/lorebooks.md#content-ratings) hat, die unter der mancher Lorebooks des Buches liegt, wird der gespeicherte Prompt nicht gesendet (er könnte deren Lore enthalten): Schalte dies aus, und die Rezension erhält nur das Lore, das das Modell bekommen darf. |
| **Lorebook einbeziehen** | (nur bei Aus) Fügt das Lore hinzu, das aktiv war, als der Abschnitt geschrieben wurde. |
| **Mit Zusammenfassungen** | (nur bei Aus) Sendet zuerst die [Zusammenfassungen](../books/summaries.md) der Geschichte, dann die Abschnitte nach der neuesten Zusammenfassung, so wie bei einer Generierung: Der Abschnitt mit der neuesten Zusammenfassung und alles davor werden durch die Zusammenfassungen vertreten. Die Zusammenfassungen nehmen sich ihren Platz zuerst aus dem Token-Limit, die Abschnitte bekommen den Rest, die neuesten zuerst. Eine Zusammenfassung, deren Geschichte nach ihrer Erstellung geändert wurde, wird nicht gesendet (die Rezension entfernt sie nicht). Aus: keine Zusammenfassungen, so viele der letzten Abschnitte, wie hineinpassen. |
| **Originaltext senden** | Wird nur angezeigt, wenn ein Übersetzer ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)) geladen ist. Aus: Die Rezension liest das Englische hinter der übersetzten Rede, wie jedes Modell. An: Der geprüfte Abschnitt (und, wenn *Standard-Promptinfo verwenden* aus ist, die früheren Abschnitte) wird so gesendet, wie er gespeichert ist, mit der Rede in der Übersetzung. Der Prompt, aus dem der Abschnitt geschrieben wurde (*Standard-Promptinfo verwenden* an), wurde aus dem Englischen erstellt und bleibt so. |
| **Token-Limit** | (nur bei Aus) Wie viele Token der Geschichte gesendet werden: die Abschnitte bis einschließlich des geprüften, die neuesten zuerst, so viele wie hineinpassen. Anfangs steht darin der Platz, den das Modell für den Prompt hat. |
| **Kommentare eines neuen Threads**, **Kommentare pro Anfrage** | (nur Threads) Wie im [Profil](#profiles), für diesen Thread. |

Ist *Standard-Promptinfo verwenden* aus, zeigt der Dialog die Größe der Anfrage (*Total tokens*). **Generieren** öffnet den Rezensionsdialog mit diesen Optionen; weitere in diesem Dialog generierte Rezensionen verwenden sie ebenfalls. Bei einem Thread ersetzt die Prompt-Überschreibung den Thread-Prompt, und *Generieren* schreibt einen neuen Thread.

![Erweiterte Rezensionsoptionen](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Profile

Die Einstellungen des Rezensenten findest du unter **Einstellungen → Extension Settings → Reviewer Settings**. Sie sind in **Profilen** organisiert:

![Die Einstellungen des Rezensenten](../../images/plugin-reviewer-settings.png)

| Feld | |
|---|---|
| **Profil** | Das Profil, das bearbeitet wird – und das für alle Rezensionen verwendet wird. |
| **Neu**, **Umbenennen**, **Löschen** | Profile verwalten. Das Profil *_Default* kann weder umbenannt noch gelöscht werden. |
| **Reviewer Model** | Der [Inferenzanbieter](../inference-providers.md), der die Rezensionen schreibt. Leer: das Modell des Buches. |
| **Reviewer Protocol** | Das [Protokoll](../protocols.md). Leer: das Protokoll des Buches. |
| **Rezensions-Vorprompt (System)** | Eine Systemnachricht, die zuerst gesendet wird, z. B. *You are a demanding fiction editor.* |
| **Rezensions-Nachprompt (Benutzer)** | Die Bitte um die Rezension, zuletzt gesendet. |
| **Thread-Prompt (Benutzer)** | Die Anfrage für einen [Rezensions-Thread](#review-threads); das Format der Antwort wird danach angefügt. |
| **Kommentare eines neuen Threads** | Wie viele Kommentare ein neuer Thread bekommt (standardmäßig 30). |
| **Kommentare pro Anfrage** | Wie viele Kommentare eine Anfrage anfordert (standardmäßig 10) und wie viele **Mehr generieren** hinzufügt. |

Klicke oben auf der Seite *Einstellungen* auf **Speichern**, um die Änderungen zu behalten.

Der standardmäßige Nachprompt simuliert eine Diskussion in einem Story-Forum: einen erfundenen Thread mit dreißig Antworten verschiedener Leser, positiven wie negativen. Weitere Ideen:

- *List continuity errors in the last part compared to the earlier story. Quote the passages.*
- *As a line editor, point out clichés, repetitions and weak verbs in the last part, with suggestions.*
- *Describe how a first-time reader would feel at the end of this part, and what they expect next.*

Lege für jede Art von Rezension ein Profil an und wähle vor dem Prüfen das gewünschte aus. Ein günstigeres Modell für Rezensionen spart Kosten: Stelle es als *Reviewer Model* des Profils ein.

<a id="storage"></a>

## Speicherung

Rezensionen und Threads werden beim Abschnitt der Geschichte gespeichert, sie sind also Teil von [Buch-Backups](../books/backups.md) und Kopien. [Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) kopiert sie nicht. Profile werden in deinen Benutzereinstellungen gespeichert.
