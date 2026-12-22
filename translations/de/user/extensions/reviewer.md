---
label: Rezensent
order: 2
---

# Rezensent

Lass das Modell prüfen, was du geschrieben hast: Leserreaktionen, die Kritik einer Lektorin oder eines Lektors, eine Kontinuitätsprüfung – je nachdem, was du ihm als Prompt vorgibst. Rezensionen werden beim Abschnitt neben der Geschichte gespeichert und werden nie Teil des Buches.

![Eine Rezension eines Geschichtsabschnitts](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Einen Abschnitt rezensieren

Das Menü (☰) jedes Abschnitts im [Story-Editor](../books/story-editor.md) enthält ein Untermenü **Review**:

| Eintrag | |
|---|---|
| **View / Generate Review** | Öffnet den Rezensionsdialog. Hat der Abschnitt noch keine Rezension, wird sofort eine generiert. |
| **Advanced Options** | Öffnet die [erweiterten Optionen](#advanced-options) und generiert dann eine Rezension mit ihnen. |
| **Delete Review** | Entfernt alle Rezensionen des Abschnitts. |
| **View / Generate Thread** | Öffnet den [Rezensions-Thread](#review-threads) des Abschnitts. Hat der Abschnitt noch keinen, wird sofort einer geschrieben. |
| **Thread: Advanced Options** | Die [erweiterten Optionen](#advanced-options) eines Threads; anschließend wird mit ihnen ein neuer Thread geschrieben. |
| **Delete Threads** | Entfernt alle Threads des Abschnitts. |

Im Rezensionsdialog gilt:

- **‹** / **›** blättern durch die Rezensionen des Abschnitts; **›** bei der letzten Rezension generiert eine neue;
- **Stop generating** unterbricht die Rezension, die gerade geschrieben wird;
- klicke auf den Text einer Rezension, um ihn zu bearbeiten; er wird gespeichert, sobald du außerhalb des Feldes klickst;
- *Thinking Process* zeigt die Überlegungen von [Reasoning-Modellen](../inference-providers.md#reasoning-models);
- **Close** schließt den Dialog.

<a id="review-threads"></a>

## Rezensions-Threads

Ein Rezensions-Thread ist die Rezension als Forendiskussion, auch genauso dargestellt: der Beitrag der Autorin oder des Autors, die um Feedback bittet, dann die Kommentare der Leser, Antworten verschachtelt unter den Kommentaren, auf die sie sich beziehen, mit Benutzernamen, Bewertungen und Flairs. Das Modell schreibt nur die Namen, Bewertungen, Flairs und Texte; die Avatare, die Zeitangaben und die Schaltflächen werden vom Plugin erfunden (nur die Schaltfläche **−** und die Linie links neben einem Kommentar haben eine Funktion: Sie klappen den Kommentar samt Antworten ein).

![Ein Rezensions-Thread: der Beitrag der Autorin oder des Autors und die verschachtelten Kommentare der Leser](../../images/plugin-reviewer-thread.png)

Ein neuer Thread wird in Anfragen mit einigen wenigen Kommentaren geschrieben (*Kommentare pro Anfrage*), bis er die Anzahl *Kommentare eines neuen Threads* erreicht hat; der Dialog zeigt die Kommentare, während sie geschrieben werden. Danach:

- **Mehr generieren** stellt eine weitere Anfrage: Das Modell erhält den bisherigen Thread und schreibt neue Kommentare zum Beitrag oder Antworten auf beliebige Kommentare, auch tief in einer Diskussion. Die hinzugefügten Kommentare sind bis zur nächsten Anfrage als **neu** markiert;
- **‹** / **›** blättern durch die Threads des Abschnitts; **›** beim letzten schreibt einen neuen Thread;
- **Generierung stoppen** beendet die Anfrage; was gerade geschrieben wurde, wird verworfen, und der Thread bleibt, wie er war.

Der Thread verwendet dasselbe Modell, dasselbe Protokoll und denselben Story-Kontext wie eine Rezension (siehe unten), mit dem **Thread-Prompt** des Profils als Anfrage. Das Plugin hängt das Format der Antwort (JSON mit dem Beitrag und den Kommentaren) hinter den Prompt, sodass der Prompt nur sagen muss, worum es im Thread geht: die Leser, ihre Stimmung, worüber sie diskutieren. Das Modell muss JSON schreiben können; ein Anbieter, der ein JSON-Schema akzeptiert, wird aufgefordert, es einzuhalten.

<a id="what-the-model-gets"></a>

## Was das Modell erhält

Standardmäßig verwendet die Rezension **denselben Prompt, aus dem der Abschnitt geschrieben wurde** (*Standard-Promptinfo verwenden*): den System-Prompt mit dem Lore und den Zusammenfassungen, die früheren Abschnitte, dann den Abschnitt selbst und zuletzt den Rezensions-Prompt. Das Modell rezensiert den Abschnitt also mit dem vollen Kontext der Geschichte.

Der **Vorprompt** des Profils kommt, falls gesetzt, als Systemnachricht zuerst.

<a id="advanced-options"></a>

## Erweiterte Optionen

| Option | |
|---|---|
| **Prompt überschreiben** | Ein anderer Rezensions-Prompt für diese Rezension. Beginnt mit dem Prompt des Profils. |
| **Standard-Promptinfo verwenden** | An: der Prompt, aus dem der Abschnitt geschrieben wurde, wie oben. Aus: nur die Geschichtsabschnitte, mit den folgenden Optionen. Liegt das [Inhaltsfreigabe-Limit](../lorebooks/lorebooks.md#content-ratings) des Modells der Rezension unter dem einiger Lorebooks des Buches, wird der gespeicherte Prompt nicht gesendet (er könnte deren Lore enthalten): Schalte die Option aus, dann erhält die Rezension nur den Lore, den das Modell bekommen darf. |
| **Lorebook einbeziehen** | (nur wenn aus) Fügt den Lore hinzu, der beim Schreiben des Abschnitts aktiv war. |
| **Mit Zusammenfassungen** | (nur wenn aus) Sendet zuerst die [Zusammenfassungen](../books/summaries.md) der Geschichte, dann die Abschnitte nach der neuesten Zusammenfassung, so wie es auch eine Generierung tut: Der Abschnitt mit der neuesten Zusammenfassung und alles davor werden durch die Zusammenfassungen vertreten. Die Zusammenfassungen beanspruchen ihren Platz zuerst vom Token-Limit, die Abschnitte erhalten den Rest, die neuesten zuerst. Eine Zusammenfassung, deren Geschichte nach ihrer Erstellung geändert wurde, wird nicht gesendet (die Rezension entfernt sie nicht). Aus: keine Zusammenfassungen, so viele der letzten Abschnitte, wie hineinpassen. |
| **Originaltext senden** | Wird nur angezeigt, wenn ein Übersetzer ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)) geladen ist. Aus: Die Rezension liest das Englisch hinter der übersetzten Rede, wie es jedes Modell tut. An: Der rezensierte Abschnitt (und, bei ausgeschaltetem *Standard-Promptinfo verwenden*, die früheren Abschnitte) wird so gesendet, wie er gespeichert ist, mit der Rede in der Übersetzung. Der Prompt, aus dem der Abschnitt geschrieben wurde (*Standard-Promptinfo verwenden* an), wurde aus dem Englischen erstellt und bleibt es. |
| **Token-Limit** | (nur wenn aus) Wie viele Token der Geschichte gesendet werden: die Abschnitte bis einschließlich des rezensierten, die neuesten zuerst, so viele wie hineinpassen. Beginnt mit dem Platz für den Prompt des Modells. |
| **Kommentare eines neuen Threads**, **Kommentare pro Anfrage** | (nur Threads) Wie im [Profil](#profiles), für diesen Thread. |

Ist *Standard-Promptinfo verwenden* aus, zeigt der Dialog die Größe der Anfrage (*Total tokens*). **Generieren** öffnet den Rezensionsdialog mit diesen Optionen; weitere Rezensionen, die in diesem Dialog generiert werden, verwenden sie ebenfalls. Bei einem Thread ersetzt die Prompt-Überschreibung den Thread-Prompt, und *Generieren* schreibt einen neuen Thread.

![Erweiterte Rezensionsoptionen](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Profile

Die Einstellungen des Rezensenten findest du unter **Settings → Extension Settings → Reviewer Settings**. Sie sind in **Profilen** organisiert:

![Die Einstellungen des Rezensenten](../../images/plugin-reviewer-settings.png)

| Feld | |
|---|---|
| **Profil** | Das Profil, das du bearbeitest – und das für alle Rezensionen verwendet wird. |
| **Neu**, **Umbenennen**, **Löschen** | Profile verwalten. Das Profil *_Default* kann nicht umbenannt oder gelöscht werden. |
| **Reviewer Model** | Der [Inferenzanbieter](../inference-providers.md), der Rezensionen schreibt. Leer: das Modell des Buches. |
| **Reviewer Protocol** | Das [Protokoll](../protocols.md). Leer: das Protokoll des Buches. |
| **Rezensions-Vorprompt (System)** | Eine Systemnachricht, die zuerst gesendet wird, z. B. *Du bist ein anspruchsvoller Lektor für Belletristik.* |
| **Rezensions-Nachprompt (Benutzer)** | Die Anfrage für die Rezension, die zuletzt gesendet wird. |
| **Thread-Prompt (Benutzer)** | Die Anfrage für einen [Rezensions-Thread](#review-threads); das Format der Antwort wird dahinter angefügt. |
| **Kommentare eines neuen Threads** | Wie viele Kommentare ein neuer Thread erhält (standardmäßig 30). |
| **Kommentare pro Anfrage** | Wie viele Kommentare eine Anfrage erbittet (standardmäßig 10) und wie viele **Mehr generieren** hinzufügt. |

Klicke oben auf der Seite *Einstellungen* auf **Speichern**, um die Änderungen zu behalten.

Der Standard-Nachprompt simuliert eine Diskussion in einem Geschichtenforum: ein erfundener Thread mit dreißig Antworten verschiedener Leser, positiven wie negativen. Weitere Ideen:

- *Liste Kontinuitätsfehler im letzten Abschnitt im Vergleich zur bisherigen Geschichte auf. Zitiere die Passagen.*
- *Weise als Zeilenlektor auf Klischees, Wiederholungen und schwache Verben im letzten Abschnitt hin, mit Verbesserungsvorschlägen.*
- *Beschreibe, wie sich eine Leserin oder ein Leser, die oder der die Geschichte zum ersten Mal liest, am Ende dieses Abschnitts fühlen würde und was sie oder er als Nächstes erwartet.*

Lege für jede Art von Rezension ein eigenes Profil an und wähle vor dem Rezensieren das gewünschte aus. Ein günstigeres Modell für Rezensionen spart Kosten: Lege es als *Reviewer Model* des Profils fest.

<a id="storage"></a>

## Speicherung

Rezensionen und Threads werden beim Geschichtsabschnitt gespeichert, sind also Teil von [Buch-Backups](../books/backups.md) und Kopien. [Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) kopiert sie nicht. Profile werden in deinen Benutzereinstellungen gespeichert.
