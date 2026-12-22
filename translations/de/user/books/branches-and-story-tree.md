---
label: Zweige & Geschichtsbaum
order: 80
---

# Zweige & Geschichtsbaum

Marginalia zwingt dich nie, eine Version zu verwerfen. Jede Alternative, die du ausprobierst, bleibt als **Zweig** der Geschichte erhalten, und du kannst jederzeit zu jedem davon zurückkehren.

<a id="how-the-story-tree-works"></a>

## So funktioniert der Geschichtsbaum

Jeder Teil setzt den vorherigen Teil fort. Hat ein Teil mehr als eine Fortsetzung, verzweigt sich die Geschichte: Jeder Pfad vom ersten Teil bis zu einem Ende ist ein Zweig.

```
#1 ─ #2 ─ #3 ─ #4 ─ #5          ← branch A
           └─ #4' ─ #5' ─ #6'   ← branch B (active)
```

Der **aktive Zweig** ist der Zweig, den der [Geschichtseditor](story-editor.md) anzeigt und fortsetzt. Nur seine Teile werden an das Modell gesendet; die anderen Zweige haben keinen Einfluss auf die Geschichte.

Es gibt drei Wege, einen neuen Zweig zu erhalten:

| | Was passiert | Die alte Version |
|---|---|---|
| **Variante** (letzter Teil) | Das Modell schreibt eine weitere Version des letzten Teils. | Bleibt als eigener Zweig erhalten. |
| **Geschichte verzweigen** (beliebiger Teil) | Die Geschichte wird ab diesem Teil auf einem neuen Zweig fortgesetzt. | Die Teile danach bleiben auf dem alten Zweig. |
| **Neu generieren** (letzter Teil) | Das Modell schreibt den letzten Teil an Ort und Stelle noch einmal. | Wird ersetzt – es entsteht kein Zweig. |

*Variante* und *Neu generieren* findest du nur im Menü des letzten Teils; *Geschichte verzweigen* steht im Menü jedes Teils.

<a id="trying-another-version-of-the-last-part"></a>

## Eine andere Version des letzten Teils ausprobieren

Wenn dir der letzte Teil nicht gefällt, wähle in seinem Menü **Variante**. Das Modell schreibt den Teil mit denselben [Details des Zugs](story-editor.md#turn-details) noch einmal, und die neue Version wird zum Ende des aktiven Zweigs. Die vorherige Version bleibt als eigener Zweig erhalten; in der [Zweigansicht](#the-branch-view) kannst du zu ihr zurückwechseln.

Wenn du ändern möchtest, was passieren soll, bevor du es erneut versuchst, öffne **Details des Zugs** des letzten Teils und bearbeite die Anweisungen.

Verwende **Neu generieren** allein, wenn du die alte Version nicht brauchst: Es überschreibt den Teil.

<a id="branching-from-an-earlier-part"></a>

## Von einem früheren Teil aus verzweigen

Um die Geschichte ab einem früheren Punkt in eine andere Richtung zu lenken, öffne das Menü dieses Teils und wähle **Geschichte verzweigen**. Marginalia kopiert den Teil auf einen neuen Zweig und macht ihn zum Ende des aktiven Zweigs, sodass der Geschichtseditor nun mit diesem Teil endet. Mach wie gewohnt mit **+** weiter.

Die Teile, die danach kamen, gehen nicht verloren: Sie bleiben auf dem alten Zweig.

[Zusammenfassungen](summaries.md) des kopierten Teils werden mit ihm kopiert.

<a id="the-branch-view"></a>

## Die Zweigansicht

Der Tab **Zweigansicht** zeigt den gesamten Geschichtsbaum. Jeder Teil ist eine Karte mit Datum, Schauplatz, anwesenden Figuren und Anweisungen; fahre mit der Maus über eine Karte, um alle Details zu sehen.

![Der Geschichtsbaum](../../images/story-tree.png)

- Die Teile des **aktiven Zweigs** sind hervorgehoben, und sein letzter Teil ist markiert.
- **Klicke auf den letzten Teil eines anderen Zweigs**, um diesen Zweig zum aktiven Zweig zu machen. Das Buch wechselt zum Tab *Geschichte* und zeigt ihn an. Nur die Enden von Zweigen lassen sich anklicken; um von einem Teil in der Mitte aus fortzufahren, verwende [Geschichte verzweigen](#branching-from-an-earlier-part).
- Lange Abschnitte ohne jede Verzweigung (mehr als 20 Teile) werden zu einem Block zusammengeklappt, der die ersten zehn und die letzten zehn Teile zeigt. Klicke auf den Block, um alle Teile anzuzeigen.

<a id="searching-all-branches"></a>

### Alle Zweige durchsuchen

Das Feld über dem Baum durchsucht den Text **aller Zweige** des Buchs, nicht nur des aktiven. Gib ein, wonach du suchst, und drücke **Enter** oder klicke auf **Suchen**; das Feld merkt sich deine letzten Suchen, wähle eine aus der Liste, um sie zu wiederholen. Das **x** im Feld löscht die Suche.

- Ein Teil passt, wenn sein Text **jedes Wort** enthält, das du eingegeben hast, in beliebiger Reihenfolge: `lighthouse key` findet die Teile, die beide Wörter enthalten. Setze Wörter in doppelte Anführungszeichen, um nach einer Wortgruppe zu suchen: `"lighthouse key"`.
- Verwende `*` für beliebige Zeichen: `light*` findet *lighthouse* und *lightning*. Andere Zeichen, darunter `%`, `_` und `\`, werden so gesucht, wie sie sind.
- Groß- und Kleinschreibung spielen keine Rolle. Bei Buchstaben mit Akzenten findet ein klein geschriebenes Wort auch dasselbe Wort in GROSSBUCHSTABEN oder mit großem Anfangsbuchstaben (`žluťoučký` findet *Žluťoučký* und *ŽLUŤOUČKÝ*).
- Durchsucht wird nur der Text der Teile, nicht die Anweisungen, der Schauplatz oder das Lorebook. Teile, die du gelöscht hast, werden nicht durchsucht.

![Die Zweigansicht mit einer Suche](../../images/story-tree-search.png)

Das Kontrollkästchen **Versionen einbeziehen** neben dem Feld durchsucht auch die früheren [Versionen des Textes](version-history.md#searching-the-old-text) der Teile; ein Teil, der die Wörter nur in einer alten Version enthält, wird ebenfalls hervorgehoben, nennt die Version und hat neben **In der Geschichte anzeigen** die Schaltfläche **Show in history**.

Jeder passende Teil wird orange **hervorgehoben** und zeigt den Text rund um die Fundstelle; die Zeile über dem Baum nennt, wie viele Teile gefunden wurden. Lange Abschnitte, die sonst zusammengeklappt wären, werden geöffnet, wenn sie einen Treffer enthalten. Die Suche bleibt bestehen, bis du sie löschst oder das Buchfenster schließt, und die Hervorhebung wird aktualisiert, wenn du zum Tab zurückkehrst.

Klicke in einem hervorgehobenen Teil auf **In der Geschichte anzeigen**, um ihn zu lesen:

- Liegt der Teil auf dem aktiven Zweig, wechselt das Buch zum Tab *Geschichte* und scrollt zu ihm.
- Liegt er auf einem anderen Zweig, wird dieser Zweig zuerst zum aktiven Zweig. Er endet am nächstgelegenen Zweigende unterhalb des gefundenen Teils (am neueren, wenn es zwei gibt), sodass der Geschichtseditor die Geschichte bis zum gefundenen Teil und das, was darauf folgte, zeigt. Anschließend wechselt das Buch zum Tab *Geschichte* und scrollt zu dem Teil, der kurz aufblinkt.

Das Wechseln des Zweigs ist dasselbe wie ein Klick auf das Ende eines Zweigs im Baum: Nichts geht verloren, der vorherige Zweig bleibt unverändert, und du kannst vom Baum aus zu ihm zurückkehren.

<a id="deleting-parts-and-branches"></a>

## Teile und Zweige löschen

**Löschen** im Menü eines Teils entfernt nur diesen Teil. Die Teile danach rücken nach oben und setzen den davorliegenden Teil fort. Um einen ganzen Zweig zu entfernen, lösche seine Teile vom Ende her.

Die Wort- und Token-Zählungen im Tab *Info* zeigen sowohl das gesamte Buch (alle Zweige) als auch den aktiven Zweig.
