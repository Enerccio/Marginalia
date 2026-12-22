---
label: Prompt Inspector
order: 4
---

# Prompt Inspector

Zeigt den Prompt einer Generierung an, bevor er an das Modell gesendet wird, und fragt, ob er gesendet werden soll.

<a id="how-it-works"></a>

## So funktioniert es

Die Erweiterung fügt **Prompt vor dem Senden prüfen** zur Gruppe *Analyse* im Einstellungsmenü (⚙) des
[Story-Editors](../books/story-editor.md) hinzu. Es ist ein Eintrag mit Kontrollkästchen: Wähle ihn aus, um die Prüfung einzuschalten, und wähle ihn noch einmal aus, um sie
auszuschalten. Die Auswahl ist eine Einstellung deines Benutzers und gilt für alle deine Bücher.

Solange die Prüfung eingeschaltet ist, hält eine Generierung (ein neuer Abschnitt, ein Swipe, eine Neugenerierung) direkt vor der Anfrage an und öffnet einen Dialog,
**Diesen Prompt an das Modell senden?** Der Text ist der Prompt, so wie das Modell ihn bekommt, nachdem jede andere Erweiterung ihn
verändert hat: jede Nachricht unter ihrer Rolle – `[SYSTEM]` (die Vorlage, die Lore und die Zusammenfassungen), die früheren Abschnitte der
Geschichte als `[USER]`- und `[ASSISTANT]`-Nachrichten und zuletzt die Anweisungen des aktuellen Zuges. Mitgesendete Bilder werden am
Ende ihrer Nachricht mitgezählt.

![Der Prompt vor dem Senden](../../images/plugin-prompt-inspector.png)

- **Senden** sendet die Anfrage, und die Generierung läuft wie gewohnt weiter.
- **Abbrechen** beendet die Generierung. Der Abschnitt, der dafür begonnen wurde, wird wieder entfernt (ein neu generierter Abschnitt bekommt seinen alten Text
  zurück), so wie wenn eine Generierung fehlschlägt, bevor Text eintrifft.

<a id="notes"></a>

## Hinweise

- Der Prompt wird zuerst aufgebaut, wie bei jeder Generierung, und du wirst als letzten Schritt vor der Anfrage gefragt. Wenn eine Zusammenfassung
  ungültig geworden ist, kommt die übliche Frage, ob ohne sie fortgefahren werden soll, vor der Anzeige des Prompts. Bevor du antwortest, wird keine Anfrage an
  das Modell gestellt.
- Nur Generierungen, die im Story-Editor gestartet werden, werden angehalten. [Agenten](../agents.md) und Befehle haben keine Seite, auf der sie den Prompt anzeigen könnten, und ihre Generierungen laufen ungefragt weiter.
- Der Dialog lässt sich verschieben und in der Größe ändern, und der Text kann markiert und kopiert werden. Er muss beantwortet werden: Esc und ein Klick außerhalb schließen ihn nicht. Wenn du die Seite bei geöffnetem Dialog schließt, zählt das als *Abbrechen*: Die Generierung wird beendet und nichts wird gesendet, sobald der Server bemerkt, dass die Seite weg ist (das kann eine Weile dauern).
- Andere Benutzer werden nicht gefragt, und der Schalter bleibt erhalten, wenn die Seite neu geladen wird.
