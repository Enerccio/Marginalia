---
label: Manga-Generator
order: 8
---

# Manga-Generator

Verwandle deine Geschichte in einen Manga: Das Modell adaptiert Teile des Buches zu einem Skript aus Seiten und Panels und schreibt anschließend für jedes Panel Tags zur Bildgenerierung - bereit für Stable Diffusion, Forge, Midjourney und Ähnliches. Es kann das Skript auch in eine andere Sprache übersetzen. Der Manga-Generator ist eine Portierung der
[MangaGenerator](https://github.com/Enerccio/SillyTavern-MangaGenerator)-Erweiterung von SillyTavern.

<a id="opening-it"></a>

## Öffnen

Wähle **Manga-Generator** im Einstellungsmenü (⚙) des [Story-Editors](../books/story-editor.md). Es öffnet sich ein großes Fenster;
auf dem Story-Bildschirm selbst wird nichts hinzugefügt. Du kannst das Fenster verschieben und seine Größe ändern.

## Mangas

Ein Buch kann mehrere Mangas enthalten, die als Tabs am oberen Rand des Fensters angezeigt werden. Mit den Schaltflächen neben den Tabs fügst du einen Manga hinzu (+), benennst ihn um, verschiebst ihn nach links oder rechts und löschst ihn. Ein Manga wird zusammen mit dem Buch gespeichert und ist daher in den Backups und Kopien des Buches enthalten.

Unter den Tabs stehen die Einstellungen des geöffneten Mangas:

| Einstellung | Was sie bewirkt |
|---|---|
| Modell und Protokoll | Wohin die Anfragen gehen. Standardmäßig das des Buches; die letzte Wahl wird gemerkt. |
| Token-Budget | Wie lang das Skript sein soll, um das das Modell gebeten wird (`{{tokenBudget}}` im Prompt). |
| Abschnitte je Sektion | Wie viele Teile der Geschichte eine neue Sektion adaptiert. |
| Kontext davor / danach | Wie viele weitere Teile vor und nach diesen eine neue Sektion dem Modell als Hintergrund mitgibt. |
| Skript-Prompt, Tags-Prompt | Ersetzen die eingebauten Prompts dieses Mangas. **Auf Standard zurücksetzen** stellt den eingebauten Text wieder her. |
| Zusätzliche Regeln | Werden im Skript-Prompt anstelle von `{{additionalRules}}` eingesetzt, für eigene Regeln (keine Soundeffekte, ein Stil ...). |
| Übersetzung | Die Sprache, in die die Skripte übersetzt werden, was übersetzt wird, deine Vorgaben, *Automatisch übersetzen* und der Übersetzungs-Prompt, siehe [Übersetzung](#translation). |
| Alles kopieren | Kopiert jedes Skript des Mangas, dann jede Übersetzung, dann jeden Tags-Text in die Zwischenablage. |
| Dauermodus | Generiert den Manga selbstständig, siehe [Dauermodus](#continuous-mode). |

<a id="settings"></a>

## Einstellungen

*Settings → Extension Settings → Manga Generator Settings* enthält, womit ein **neuer** Manga startet: das Token-Budget, die Abschnitte je Sektion, den Kontext davor und danach, den Skript-Prompt, den Tags-Prompt und die zusätzlichen Regeln, die Übersetzungseinstellungen (Zielsprache, was übersetzt wird, Übersetzungsvorgaben, *Automatisch übersetzen* und der Übersetzungs-Prompt) - und einen Text, der jeder Anfrage vorangestellt wird, für Anweisungen, die für alle deine Mangas gelten. Ein leerer oder unveränderter Prompt ist der eingebaute. Ein bereits erstellter Manga behält seine eigenen Einstellungen. Das Panel wird mit der Schaltfläche **Speichern** auf der Seite *Einstellungen* gespeichert.

<a id="sections"></a>

## Sektionen

**Abschnitt hinzufügen** fügt eine Sektion für die Teile der Geschichte hinzu, die auf die letzte Sektion folgen (die erste beginnt bei Teil 1).
Die Teile sind wie in der Gliederung ab 1 nummeriert. Eine Sektion zeigt:

- **Adapt from part / to part** - die Teile, die das Modell in Panels umsetzt,
- **Context from part / to part** - die Teile, die das Modell liest; die außerhalb des adaptierten Bereichs sind nur Hintergrund
  (frühere Ereignisse oder das, was als Nächstes kommt), und dem Modell wird gesagt, dass es sie nicht adaptieren soll. Ändere jede der vier Zahlen, wann immer
  du einen anderen Ausschnitt möchtest.

Jede Sektion hat drei Ansichten, **Skript**, **Tags** und **Übersetzung**:

1. **Skript generieren** streamt das Skript in die Sektion. Das Nachdenken eines Reasoning-Modells wird darüber angezeigt
   (*Thought for 12.3 s*). Das Skript setzt die Seitenzahlen der vorherigen Sektion fort und wiederholt nicht, was
   deren Skript bereits abdeckt.
2. Wechsle zu **Tags** und **Tags generieren**: für jedes Panel des Skripts Tags für die Figuren und die Szene.
3. Wechsle zu **Übersetzung** und **Übersetzen**: das Skript in der Sprache des Mangas, siehe [Übersetzung](#translation).

![Das Manga-Generator-Fenster mit dem Skript einer Sektion](../../images/plugin-manga.png)

Jeder Text kann von Hand **bearbeitet** (der Stift) und **kopiert** werden, und eine Generierung kann mit **Abbrechen** gestoppt werden - was das Modell bis dahin geschrieben hat, bleibt erhalten. Sektionen werden unabhängig voneinander generiert, du kannst also mehrere starten; solange ein Modell schreibt, können Sektionen nicht gelöscht und Mangas nicht geändert werden.

![Dieselbe Sektion in der Tags-Ansicht](../../images/plugin-manga-tags.png)

**Überschreiben** gibt einer Sektion einen eigenen Skript-Prompt, Tags-Prompt oder eigene zusätzliche Regeln, oder eine **Regelergänzung**, die den Regeln des Mangas hinzugefügt wird, anstatt sie zu ersetzen. Das Auge zeigt die genaue Anfrage, die das Modell erhalten würde, samt ihrer Größe.

<a id="translation"></a>

## Übersetzung

Die Übersetzung ist ein eigener Durchgang: Sie liest das Skript einer Sektion (so, wie es jetzt ist, auch wenn du es bearbeitet hast) und schreibt es in
einer anderen Sprache neu. Die Tags werden nicht übersetzt - Bildgeneratoren lesen englische Tags. **Übersetzung** in den Einstellungen des Mangas
legt fest:

![Die Übersetzung eines Mangas: Deutsch, nur Dialoge, mit Vorgaben](../../images/plugin-manga-translation-settings.png)

| Einstellung | Was sie bewirkt |
|---|---|
| Zielsprache | Die Sprache, in der die Übersetzung geschrieben wird, so benannt, wie das Modell sie lesen soll: *English*, *Brazilian Portuguese*, *Japanese* ... Solange das Feld leer ist, wird nichts übersetzt. |
| Was übersetzt wird | **Nur Dialoge** - die Zeilen, die die Figuren laut sagen; **Alles auf der Seite** - die Dialoge, die Gedanken, die Textkästen, die Schilder und die Soundeffekte, also alles, was ein Leser beschriftet auf der Seite sieht; **Das ganze Skript** - auch die Seitentitel, die Beschriftungen, die Layout- und Kameranotizen und die Beschreibungen der Panels. Was nicht übersetzt wird, bleibt so, wie es im Skript steht. |
| Übersetzungsvorgaben | Deine eigenen Vorgaben, die im Übersetzungs-Prompt anstelle von `{{translationRules}}` eingesetzt werden: wie die Namen übersetzt werden (beibehalten, transkribieren, eine bestimmte Form verwenden), ob Höflichkeitssuffixe wie *-san* beibehalten werden, wie ein Begriff der Welt wiedergegeben wird. |
| Automatisch übersetzen | Wenn aktiviert, läuft die Übersetzung automatisch direkt nach der Generierung eines Skripts (durch *Skript generieren* oder durch den Dauermodus). Wenn deaktiviert, übersetzt du eine Sektion mit **Übersetzen** in ihrer Ansicht *Übersetzung*. |
| Übersetzungs-Prompt | Ersetzt den eingebauten Prompt der Übersetzung für diesen Manga. `{{targetLanguage}}`, `{{translationScope}}` (die Anweisungen von *Was übersetzt wird*) und `{{translationRules}}` werden ersetzt. |

Die Anfrage der Übersetzung enthält das Skript der Sektion und die Übersetzung der vorherigen Sektion, damit Namen und
Begriffe im ganzen Manga gleich übersetzt werden; sie enthält keinen Story-Text und kein Lorebook. Eine Sektion wird mit dem Modell
und Protokoll des Mangas übersetzt. Die Übersetzung kann wie das Skript bearbeitet, kopiert und gestoppt werden, und das Auge zeigt ihre Anfrage.

![Die Ansicht Übersetzung einer Sektion: ihre Dialoge auf Deutsch](../../images/plugin-manga-translation.png)

<a id="continuous-mode"></a>

## Dauermodus

Der **Dauermodus** (neben *Abschnitt hinzufügen*) lässt den Manga sich selbst schreiben, jeweils eine Textart auf einmal, sodass das Modell immer wieder denselben Prompt erhält
(und ein Server, der einen Prompt-Cache vorhält, ihn wiederverwenden kann: Skript, Tags und Übersetzung haben jeweils eine eigene
[Session-ID](../prompt-cache.md)). Im Feld neben der Schaltfläche wählst du, was generiert wird:

- **Nur Skripte** - geht die Sektionen der Reihe nach durch und generiert das Skript jeder Sektion, die keines hat (eine Sektion mit
  Skript bleibt unverändert). Haben alle eines, fügt es eine Sektion für die nächsten Teile der Geschichte hinzu - wie *Abschnitt hinzufügen*, mit
  den *Abschnitten je Sektion* und dem Kontext des Mangas -, generiert deren Skript und macht weiter, bis die Geschichte keinen Teil mehr für eine weitere
  Sektion hat.
- **Nur Tags** - generiert die Tags jeder Sektion, die ein Skript, aber keine Tags hat. Es fügt keine Sektion hinzu; es endet, wenn jedes Skript
  seine Tags hat.
- **Nur Übersetzungen** - übersetzt das Skript jeder Sektion, die ein Skript, aber keine Übersetzung hat, wie *Nur Tags*. Es braucht die
  Zielsprache.

Ist *Automatisch übersetzen* aktiviert, übersetzt *Nur Skripte* jedes Skript, das es schreibt, bevor es mit der nächsten Sektion weitermacht.

In jeder Variante endet es, wenn du **Dauermodus beenden** drückst (die Schaltfläche verwandelt sich dazu; was das Modell bis dahin geschrieben hat, bleibt erhalten). Auch ein Fehler
des Modells, eine Sektion ohne Text in ihren Teilen oder eine leere Antwort beendet es, mit einer Meldung. Solange es läuft, können die Sektionen nicht
generiert oder von Hand geändert werden, und die Mangas können nicht geändert werden. Schließt du das Fenster, während es läuft, wird es in das [Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs) eingeklappt und läuft weiter; schließt du es dort, wird es beendet. Jede Sektion, an der es arbeitet, wird
ins Bild gescrollt. Um die Skripte und die Tags zu erhalten, führe zuerst *Nur Skripte* und danach *Nur Tags* aus.
<a id="the-lore-and-the-size-of-the-context"></a>

## Das Lore und die Kontextgröße

Das Modell erhält den Text der Teile des Abschnitts und dazu das Lore, das der Text braucht: Einträge des Lorebooks des Buchs (und seiner
Unter-Lorebooks), deren Filter in diesem Text vorkommen, gefunden wie bei einer Generierung, einschließlich der Scan-Tiefe. Einträge, die
immer aktiv sind, kommen ebenfalls dazu. So gelangen die Figuren und Orte dieser Teile mit ihren Beschreibungen zum Modell, die die Bild-Tags
benötigen.

Alles zusammen muss in die **Kontextgröße** des Modells passen – den Kontext der KI und des Protokolls, abzüglich des Platzes für die
Antwort. Wenn die Einträge nicht hineinpassen, werden die späteren weggelassen (ein Hinweis nennt die Anzahl; das Auge zeigt es ebenfalls) – verkleinere den Abschnitt oder kürze das Lore. Eine Anfrage, die selbst ohne das Lore nicht hineinpasst, wird trotzdem gesendet, mit einer Warnung.

<a id="what-is-different-from-sillytavern"></a>

## Was sich gegenüber SillyTavern unterscheidet

- Eine Chat-Nachricht ist ein **Teil** der Geschichte; es gibt keine Namen vor den Nachrichten, keine Persona und keine Charakterkarte –
  die Figuren stammen aus dem Lorebook.
- Der World-Info-„Trigger“ der Erweiterung wird nicht benötigt: Das Lore wird durch den Text selbst aktiviert.
- Die Kontextgröße wird von der KI und dem Protokoll übernommen, dafür gibt es keine Einstellung.
- Ein neuer Abschnitt umfasst 3 Teile mit je 1 Teil Kontext auf jeder Seite, da ein Teil einer Geschichte viel länger ist als eine Chat-Nachricht.
  Ändere das in den Einstellungen (unten).
- Tabs werden mit den Pfeiltasten verschoben, nicht per Ziehen.
