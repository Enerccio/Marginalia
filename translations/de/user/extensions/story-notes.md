---
label: Story-Notizen
order: 27
---

# Story-Notizen

Ein kleines Wiki für dein Buch, in der Seitenleiste: Seiten für den Handlungsverlauf, den du planst, eine Idee, die du noch nicht verwenden willst, die Regeln eines Magiesystems, das, was der Schurke wirklich will. Es sind deine eigenen Gedanken, in deinen eigenen Worten, mit Tags und Links zwischen den Seiten. Anders als die [Author's Note](authors-note.md), die ein einzelner Text ist, der bei jeder Generierung mitgeschickt wird, werden die Notizen nicht von selbst an das Modell gesendet. Der [Plot-Assistent](arc-outline.md#developing-the-plot-in-a-conversation) und Agenten können sie lesen und sie ändern, wenn du es ihnen erlaubst.

<a id="the-notes-tab"></a>

## Der Tab „Notizen“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) bekommt neben *Gliederung* einen Tab **Notizen**. Er zeigt die Seiten des Buchs so, wie deine [globalen Notizen](../notes.md) angezeigt werden: eine Seite zum Lesen mit ihren `[[links]]` zum Folgen, die Seiten, die auf sie verlinken, und die Tabs **Bearbeiten**, **Alle Seiten** und **Suchen**. Die erste Seite ist die Seite **Notes** des Buchs. Alles über das Lesen, Schreiben und Verlinken von Seiten steht auf der Seite [Notizen](../notes.md); ein Link von der Seite eines Buchs zu deinen globalen Notizen ist `[[global:Title]]`.

Eine Seite zeigt ihre Tags unter dem Titel und eine Zeile, wenn die letzte Änderung von einem Befehl stammt und nicht von dir. Diese Zeile verschwindet, wenn du die Seite selbst speicherst. **Für Assistenten sichtbar** befindet sich im Tab *Bearbeiten* (siehe unten).

Die Seiten werden mit deinem Konto im Namensraum des Buchs gespeichert, sie sind also in den Sicherungen und Kopien des Buchs enthalten. Ein Buch, dessen Notizen mit einer älteren Version der Erweiterung geschrieben wurden, erhält sie beim ersten Öffnen als Seiten.

<a id="what-assistants-can-see"></a>

## Was Assistenten sehen können

„Assistenten“ sind die Befehle, die die Notizen mitbringen und die von Agenten, Makros und dem Plot-Assistenten verwendet werden. Eine Seite, bei der **Für Assistenten sichtbar** ausgeschaltet ist, existiert für sie nicht: Sie wird nicht aufgelistet, gefunden, gelesen oder geändert, und ein Titel, den nur sie trägt, wird abgelehnt, wenn sie versuchen, ihn anzulegen. Schalte die Option aus für alles, was nur du sehen sollst. Seiten, die du ausgeschaltet hast, sind weiterhin in deinen Sicherungen enthalten.

Die Befehle (für die Befehlsleiste und für Agenten; der Titel ist die Adresse einer Seite):

| Befehl | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | Die Seiten, eine einzelne Seite mit ihrem Text, ihren Links und den Seiten, die auf sie verlinken, und eine Suche. |
| `/create-note <title> [<content> [<tags>]]` | Fügt eine Seite hinzu. |
| `/append-to-note <note> <text>` | Fügt am Ende einer Seite einen Absatz hinzu. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Ändern eine Seite oder ersetzen einen Teil ihres Textes: `find` muss genau so wie geschrieben in der Seite vorkommen (Groß- und Kleinschreibung zählt) und, sofern `all` nicht `true` ist, genau einmal; mit `all` wird jedes Vorkommen ersetzt, etwa für einen Namen oder einen Begriff auf der ganzen Seite. Die Antwort gibt an, wie viele Stellen ersetzt wurden. Diese Befehle ändern vorhandenen Text, sie sind also *destruktiv*: Ein Agent, der auf Nachfragen eingestellt ist, fragt dich zuerst. |
| `/delete-note <note>` | Löscht eine Seite, nach einer Bestätigung. |
| `/note-text <note>` | Der Text einer Seite, gedacht für Makros: {%{`{{command::note-text::Magic}}`}%} setzt ihn in eine Vorlage ein. Leer bei einer Seite, die nicht existiert oder ausgeblendet ist. |

Eine Seite, die ein Befehl geändert hat, ist mit dem Zauberstab markiert, bis du sie selbst speicherst.

<a id="with-the-plot-wizard"></a>

## Mit dem Plot-Assistenten

Wenn diese Erweiterung installiert ist, hat der [Plot-Assistent](arc-outline.md#developing-the-plot-in-a-conversation) der Arc Outline die Option **Die Notizen senden** (die Titel mit ihren ersten Zeilen, den vollständigen Text oder nichts) und eine Werkzeuggruppe **Notizen**: Das Modell kann die Seiten durchsuchen und lesen, ihren Links folgen, eine Seite hinzufügen oder eine ergänzen, wenn du es bittest, etwas festzuhalten, und Text in einer Seite ändern. Vor dem Ändern des Textes einer Seite wird zuerst gefragt, solange *Vor dem Ändern oder Löschen etwas fragen* eingeschaltet ist; der Assistent kann keine Seite löschen. Die Option und die Gruppe findest du in der Tabelle des Assistenten.

![Der Plot-Assistent mit den Notiz-Werkzeugen: Er hat eine Seite gelesen und ihr die offene Frage hinzugefügt](../../images/plugin-storynotes-wizard.png)

<a id="other-extensions"></a>

## Andere Erweiterungen

Die Erweiterung stellt anderen Erweiterungen zwei Textquellen zur Verfügung (die [Side Query](side-query.md) kann sie über ihren Stecker-Button anhängen): **Story notes (titles)** und **Story notes (all)**. Beide lassen die ausgeblendeten Seiten weg.
