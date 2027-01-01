---
label: Anreden
order: 33
---

# Anreden

Wie die Figuren eines Buches einander nennen: Vorname, Nachname, Spitzname, *Professor*, *Sensei*, *-san*. Du trägst das einmal für jedes Figurenpaar ein, und das Modell bekommt es bei jeder Generierung mit, damit eine Figur nicht in einem Kapitel *Tom* und im nächsten *Herr Hale* sagt.

<a id="the-forms-of-address-tab"></a>

## Der Tab Anreden

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) bekommt neben *Gliederung* einen Tab **Anreden**. Änderungen werden direkt beim Bearbeiten im Buch gespeichert und bei der nächsten Generierung verwendet.

![Der Tab Anreden](../../images/plugin-formsofaddress.png)

1. Füge die Figuren hinzu: **Charaktere importieren** bietet die des [Character Tracker](character-tracker.md) und die Einträge der [Lorebooks](../lorebooks/index.md) des Buches an, und du hakst an, welche du haben möchtest. **Charakter hinzufügen** fügt eine Figur über ihren Namen hinzu.
2. Fülle die Matrix aus. Eine **Zeile** ist die Figur, die spricht, eine **Spalte** die, die angesprochen wird. Die beiden Richtungen eines Paares sind also zwei Felder: Mizuki sagt *Hájek-san*, Tomáš sagt *Mizuki*.

Schreibe in ein Feld, was die sprechende Figur sagt. Mehrere Formen trennst du durch Kommas, und du kannst ergänzen, wann welche verwendet wird: `Captain, in private Rin`. Während du tippst, schlägt dir das Feld vor, wie die anderen diese Figur nennen, sowie die Bestandteile des Namens. Lass ein Feld leer, wenn es keine Rolle spielt: Nur die ausgefüllten Felder werden an das Modell gesendet.

Ein Klick auf einen Namen benennt die Figur um (die Formen bleiben erhalten) oder löscht sie mit all ihren Formen.

!!!
Ein Doppelklick auf den Tab zeigt ihn allein im gesamten Editor, was bei einer großen Besetzung hilft. Ein weiterer Doppelklick holt die Geschichte zurück.
!!!

<a id="importing-characters"></a>

## Charaktere importieren

![Charaktere importieren](../../images/plugin-formsofaddress-import.png)

Ein Lorebook enthält auch Orte und Dinge, deshalb ist zunächst nichts angehakt; der Tooltip eines Namens zeigt den Text seines Eintrags. Beim Import werden nur die Namen kopiert. Figuren, die bereits in der Matrix stehen, werden nicht angeboten, du kannst also erneut importieren, wenn das Buch neue bekommt.

<a id="where-it-goes-in-the-prompt"></a>

## Wo es im Prompt landet

| Feld | |
|---|---|
| **In den Prompt einfügen** | Schaltet das Einfügen ein oder aus, ohne die Formen zu löschen. |
| **Einfügetiefe** | Wo die Formen eingefügt werden, gezählt in Nachrichten vom Ende des Prompts aus: `0` – nach den Anweisungen des Zuges (der allerletzten Nachricht), `1` – direkt davor, `2` – vor dem letzten Teil der Geschichte, und so weiter. Eine große Tiefe setzt sie direkt hinter den System-Prompt. |
| **Rolle** | Ob sie als Nachricht vom Typ *System*, *Benutzer* oder *Assistent* gesendet werden. |

Unter den Feldern steht eine Schätzung der Größe in Tokens, die vom Platz für die Geschichte abgehen. Alle ausgefüllten Paare werden gesendet, eine große Matrix braucht also mehr.

<a id="the-forms-as-a-macro"></a>

## Die Formen als Makro

Statt des automatischen Einfügens kannst du die Formen auch selbst mit einem [Makro](../templates/macros.md#commands) platzieren, im Master-Template, im User-Prompt oder in einem Lorebook-Eintrag:

| Makro | Ergebnis |
|---|---|
| {%{`{{command::forms-of-address}}`}%} | Die Formen aller Figuren. |
| {%{`{{command::forms-of-address::{{presentCharacters}}}}`}%} | Nur die zwischen den **Anwesende Figuren** des Zuges. Du kannst auch Namen angeben, durch Kommas getrennt. |

Ein Teil eines Namens genügt: *Rin* findet *Rin Kobayashi*. Das Makro funktioniert unabhängig davon, ob **In den Prompt einfügen** eingeschaltet ist. Schalte die Option also aus, wenn du das Makro verwendest, sonst bekommt das Modell die Formen doppelt.

[Agenten](../agents.md) können die Formen mit demselben Befehl lesen, `forms-of-address`.

<a id="storage"></a>

## Speicherung

Die Formen werden zusammen mit dem Buch gespeichert und sind somit Teil von [Buch-Backups](../books/backups.md) und Kopien.
