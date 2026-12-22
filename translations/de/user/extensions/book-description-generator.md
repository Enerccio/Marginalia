---
label: Buchbeschreibungs-Generator
order: 21
---

# Buchbeschreibungs-Generator

Lässt das Modell den **Namen** und die **Beschreibung** eines Buches aus seiner Geschichte schreiben. Du wählst, welchen Teil der Geschichte es liest, und kopierst das Ergebnis in das Buch.

<a id="opening-it"></a>

## Öffnen

Ist die Erweiterung installiert, hat der Tab **Info / Über** des Buchfensters ganz unten eine Schaltfläche **Namen und Beschreibung generieren**. Sie funktioniert auch im [Telefon-Layout](../phone.md#extensions). Der Dialog zeigt links die Optionen und rechts das Ergebnis.

![Das Fenster, das den Namen und die Beschreibung generiert](../../images/plugin-book-description.png)

| Option | |
|---|---|
| **Modell**, **Protokolle** | Womit die Generierung läuft. Sie startet mit dem Modell und dem Protokoll des Buches, sonst mit deinen Standardwerten aus *Einstellungen* (siehe [Konto & Einstellungen](../account.md)); die Auswahl gilt nur für diese Generierung. Ohne Modell erscheint nur eine Warnung. |
| **Ab Nachricht**, **Bis Nachricht** | Der Bereich der Geschichte, in den Nummern der Nachrichten mit Text des aktiven Zweigs. Der Anfang der Nachricht wird unter dem Feld angezeigt, sodass du erkennst, um welche es sich handelt. Voreingestellt ist die ganze Geschichte. |
| **Zusammenfassungen verwenden** | Eine [Zusammenfassung](../books/summaries.md) ersetzt die Nachrichten, die sie abdeckt, wenn alle davon im Bereich liegen; das macht einen langen Bereich deutlich günstiger. Eine Zusammenfassung, die über den Bereich hinausreicht, wird nicht verwendet, ebenso wenig eine, die die Geschichte nicht mehr beschreibt (stattdessen werden die Nachrichten verwendet). Wird für das nächste Mal gespeichert. |
| **Antwortformat** | *Automatisch* verlangt JSON in einem Schema, wenn der Dienst des Modells eines annehmen kann, und Markdown, wenn nicht. *JSON* besteht auf einem Schema. *JSON ohne Schema* beschreibt das JSON stattdessen im Prompt, für einen Server, der ein Schema nicht zusammen mit dem Denken des Modells annehmen kann. *Markdown* verlangt den Namen als erste Überschrift und darunter die Beschreibung. Was auch immer das Modell schreibt, wird als JSON oder als Markdown gelesen, sodass auch ein Modell, das die Anweisung ignoriert, verstanden wird. Wird für das nächste Mal gespeichert. |

Unter den Optionen zeigt ein Zähler, wie viele Tokens der Bereich mit dem Prompt umfasst, wie viele das Modell aufnimmt und ob die Geschichte unverändert gesendet wird oder zuerst zu Notizen verarbeitet werden muss.

**Generieren** startet das Modell, dieselbe Schaltfläche hält es an. Der Name und die Beschreibung erscheinen rechts, jeweils mit einer eigenen Schaltfläche **In das Buch kopieren**: Sie übernimmt den Text in das Feld des Tabs „Info / Über“ und speichert das Buch sofort (der Titel des Buchfensters ändert sich ebenfalls). Lässt sich die Antwort nicht als Name und Beschreibung lesen, zeigt der Dialog den Text, den das Modell geschrieben hat.

<a id="a-story-that-is-too-long"></a>

## Eine zu lange Geschichte

Ist der Bereich größer, als das Modell aufnimmt, wird die Geschichte der Reihe nach in passende Teile geteilt, und das Modell schreibt zu jedem davon **Notizen** (sie erscheinen unter *Notizen*, sobald sie fertig sind). Die Beschreibung wird dann aus den Notizen statt aus der Geschichte geschrieben. Notizen, die noch immer zu lang sind, werden geteilt und erneut zusammengefasst, bis zu vier Runden lang. Eine einzelne Nachricht, die größer als ein Teil ist, wird an einem Absatz, einer Zeile oder einem Satz getrennt.

!!!
Ist weder beim Modell noch beim Protokoll eine Kontextgröße festgelegt, kann das Plugin nicht erkennen, was zu lang ist, und sendet die Geschichte immer unverändert.
!!!

## Prompts

Es gibt zwei Prompts: den, der den Namen und die Beschreibung schreibt, und den, der die Notizen zu einem Teil einer langen Geschichte schreibt. Sie sind [vererbte Einstellungen](../books/prompts.md#inherited-settings): Ein Buch verwendet seinen eigenen, sonst den des nächsten übergeordneten Ordners, der einen festlegt, sonst deinen, sonst den eingebauten Text.

| Prompt | Variablen |
|---|---|
| **Beschreibungsprompt** | `{{story}}` (die Geschichte oder die daraus gemachten Notizen), `{{fromNotes}}`, `{{bookName}}`, `{{bookDescription}}` |
| **Notizprompt** | `{{story}}` (der Teil), `{{part}}`, `{{parts}}`, `{{bookName}}`, `{{bookDescription}}` |

Du legst sie im Tab *Prompts* des Buches unter *Einstellungen der Erweiterung* fest, im Dialog eines Ordners oder für alle deine Bücher unter *Einstellungen → Einstellungen der Erweiterung → Book Description Generator*. Die Anweisungen, die dem Modell sagen, wie es die Antwort schreiben soll (JSON oder Markdown), hängt die Erweiterung hinter den Beschreibungsprompt an, sodass dein Prompt nur sagen muss, was geschrieben werden soll.
