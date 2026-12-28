---
label: Story Notes
order: 27
---

# Story Notes

Ein kleines Wiki für dein Buch in der Seitenleiste: Seiten für den Plot, den du gerade planst, eine Idee, die du noch nicht verwenden willst, die Regeln eines Magiesystems oder das, was der Schurke wirklich will. Es sind deine eigenen Gedanken in deinen eigenen Worten, mit Tags und Links zwischen den Seiten. Anders als die [Anmerkung des Autors](authors-note.md), die ein einzelner Text ist und bei jeder Generierung mitgesendet wird, werden die Notizen nicht von allein an das Modell gesendet. Der [Plot-Assistent](arc-outline.md#developing-the-plot-in-a-conversation) und Agenten können sie lesen und, wenn du es erlaubst, auch ändern.

<a id="the-notes-tab"></a>

## Der Tab „Notes“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) bekommt neben *Gliederung* einen Tab **Notizen**. Er zeigt die Seiten des Buches so, wie deine [globalen Notizen](../notes.md) angezeigt werden: eine Seite zum Lesen mit ihrem `[[links]]` zum Folgen, die Seiten, die auf sie verlinken, und die Tabs **Bearbeiten**, **Alle Seiten** und **Suchen**. Die erste Seite ist die Seite **Notizen** des Buches. Alles zum Lesen, Schreiben und Verlinken von Seiten steht auf der Seite [Notizen](../notes.md); ein Link von einer Seite des Buches zu deinen globalen Notizen ist `[[global:Title]]`.

![Eine Seite im Tab „Notizen“: ihre Links und die Seite, die auf sie verlinkt](../../images/plugin-storynotes-tab.png)

Eine Seite zeigt unter dem Titel ihre Tags und eine Zeile, wenn die letzte Änderung von einem Befehl stammt und nicht von dir. Diese Zeile verschwindet, sobald du die Seite selbst speicherst. **Für Assistenten sichtbar** findest du im Tab *Bearbeiten* (siehe unten).

Die Seiten werden mit deinem Konto im Namensraum des Buches gespeichert, sodass sie in den Backups und Kopien des Buches enthalten sind. Ein Buch, dessen Notizen mit einer älteren Version der Erweiterung geschrieben wurden, bekommt sie beim ersten Öffnen als Seiten.

<a id="what-assistants-can-see"></a>

## Was Assistenten sehen können

„Assistenten“ sind die Befehle, die die Notizen mitbringen und die Agenten, Makros und der Plot-Assistent verwenden. Eine Seite, bei der **Für Assistenten sichtbar** ausgeschaltet ist, existiert für sie nicht: Sie wird nicht aufgelistet, gefunden, gelesen oder geändert, und ein Titel, den nur sie hat, wird abgelehnt, wenn sie versuchen, ihn anzulegen. Schalte die Option bei allem aus, was nur du sehen sollst. Seiten, die du ausgeschaltet hast, sind weiterhin in deinen Backups enthalten.

Die Befehle (für die Befehlsleiste und für Agenten; der Titel ist die Adresse einer Seite):

| Befehl | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | Die Seiten, eine Seite mit ihrem Text, ihren Links und den Seiten, die auf sie verlinken, und eine Suche. |
| `/create-note <title> [<content> [<tags>]]` | Fügt eine Seite hinzu. |
| `/append-to-note <note> <text>` | Fügt am Ende einer Seite einen Absatz hinzu. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Ändern eine Seite oder ersetzen ein Stück ihres Textes: `find` muss genau so in der Seite stehen (Groß- und Kleinschreibung zählt) und, sofern `all` nicht `true` ist, genau einmal; mit `all` wird jedes Vorkommen ersetzt, etwa für einen Namen oder einen Begriff auf der ganzen Seite. Die Antwort nennt, wie viele Stücke ersetzt wurden. Diese Befehle ändern vorhandenen Text und sind deshalb *destruktiv*: Ein Agent, der auf Nachfragen eingestellt ist, fragt dich vorher. |
| `/delete-note <note>` | Löscht eine Seite nach einer Bestätigung. |
| `/note-text <note>` | Der Text einer Seite, gemacht für Makros: {%{`{{command::note-text::Magic}}`}%} setzt ihn in eine Vorlage ein. Leer bei einer Seite, die nicht existiert oder ausgeblendet ist. |

Eine Seite, die ein Befehl geändert hat, ist mit dem Zauberstab markiert, bis du sie selbst speicherst.

<a id="with-the-plot-wizard"></a>

## Mit dem Plot-Assistenten

Wenn diese Erweiterung installiert ist, hat der [Plot-Assistent](arc-outline.md#developing-the-plot-in-a-conversation) der Arc Outline eine Option **Die Notizen senden** (die Titel mit ihren ersten Zeilen, den vollen Text oder nichts) und eine Gruppe von Werkzeugen **Notizen**: Das Modell kann die Seiten durchsuchen und lesen, ihren Links folgen, eine Seite hinzufügen oder etwas zu einer Seite ergänzen, wenn du es bittest, etwas festzuhalten, und Text in einer Seite ändern. Das Ändern des Textes einer Seite wird vorher erfragt, solange *Vor dem Ändern oder Löschen etwas fragen* eingeschaltet ist; der Assistent kann keine Seite löschen. Die Option und die Gruppe findest du in der Tabelle des Assistenten.

![Der Plot-Assistent mit den Notizen-Werkzeugen: Er hat eine Seite gelesen und die offene Frage dort ergänzt](../../images/plugin-storynotes-wizard.png)

<a id="other-extensions"></a>

## Andere Erweiterungen

Die Erweiterung bietet anderen Erweiterungen zwei Textquellen an (die [Side Query](side-query.md) kann sie über ihren Plug-Button anhängen): **Story notes (titles)** und **Story notes (all)**. Beide lassen die ausgeblendeten Seiten weg.
