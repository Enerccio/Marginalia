---
label: Manga Generator
order: 8
---

# Manga Generator

Mach aus deiner Geschichte einen Manga: Das Modell adaptiert Teile des Buchs zu einem Skript aus Seiten und Panels und schreibt dann für jedes Panel Tags zur Bilderzeugung – fertig für Stable Diffusion, Forge, Midjourney und Ähnliches. Es kann das Skript auch in eine andere Sprache übersetzen. Das Werkzeug ist eine Portierung der Erweiterung
[MangaGenerator](https://github.com/Enerccio/SillyTavern-MangaGenerator) von SillyTavern.

<a id="opening-it"></a>

## Öffnen

Wähle **Manga Generator** im Einstellungsmenü (⚙) des [Story-Editors](../books/story-editor.md). Es öffnet sich ein großes Fenster; auf dem Story-Bildschirm selbst kommt nichts hinzu. Du kannst das Fenster verschieben und seine Größe ändern.

## Mangas

Ein Buch kann mehrere Mangas haben, die als Tabs oben im Fenster angezeigt werden. Mit den Schaltflächen neben den Tabs kannst du einen Manga hinzufügen (+), umbenennen, nach links oder rechts verschieben und löschen. Ein Manga wird zusammen mit dem Buch gespeichert und ist daher auch in den Sicherungen und Kopien des Buchs enthalten.

Unter den Tabs stehen die Einstellungen des geöffneten Mangas:

| Einstellung | Was sie bewirkt |
|---|---|
| Model and protocol | Wohin die Anfragen gehen. Standardmäßig das Modell und Protokoll des Buchs; die letzte Wahl wird gemerkt. |
| Token budget | Wie lang das Skript sein soll, um das das Modell gebeten wird (`{{tokenBudget}}` im Prompt). |
| Parts per section | Wie viele Teile der Geschichte ein neuer Abschnitt adaptiert. |
| Context before / after | Wie viele zusätzliche Teile davor und danach ein neuer Abschnitt dem Modell als Hintergrund mitgibt. |
| Script prompt, Tags prompt | Ersetzen die eingebauten Prompts dieses Mangas. **Reset to default** holt den eingebauten Text zurück. |
| Additional rules | Wird im Skript-Prompt anstelle von `{{additionalRules}}` eingesetzt, für eigene Regeln (keine Soundeffekte, ein bestimmter Stil ...). |
| Translation | Die Sprache, in die die Skripte übersetzt werden, was übersetzt wird, deine Anforderungen, *Auto-translate* und der Übersetzungs-Prompt, siehe [Übersetzung](#translation). |
| Copy all | Kopiert alle Skripte des Mangas, dann alle Übersetzungen und dann alle Tag-Texte in die Zwischenablage. |
| Continuous mode | Erzeugt den Manga selbstständig, siehe [Fortlaufender Modus](#continuous-mode). |

<a id="settings"></a>

## Einstellungen

*Settings → Extension Settings → Manga Generator Settings* enthält die Werte, mit denen ein **neuer** Manga beginnt: das Token-Budget, die Teile pro Abschnitt, den Kontext davor und danach, den Skript-Prompt, den Tags-Prompt und die zusätzlichen Regeln, die Übersetzungseinstellungen (Zielsprache, was übersetzt wird, Anforderungen an die Übersetzung, *Auto-translate* und den Übersetzungs-Prompt) – sowie einen Text, der jeder Anfrage vorangestellt wird, für Anweisungen, die für alle deine Mangas gelten. Ein leer gelassener oder unveränderter Prompt entspricht dem eingebauten. Ein bereits angelegter Manga behält seine eigenen Einstellungen. Gespeichert wird dieser Bereich mit der Schaltfläche **Save** auf der Seite *Settings*.

<a id="sections"></a>

## Abschnitte

**Add section** fügt einen Abschnitt für die Teile der Geschichte hinzu, die auf den letzten Abschnitt folgen (der erste beginnt mit Teil 1). Die Teile werden wie in der Gliederung ab 1 nummeriert. Ein Abschnitt zeigt:

- **Adapt from part / to part** – die Teile, aus denen das Modell Panels macht,
- **Context from part / to part** – die Teile, die das Modell liest; jene außerhalb des adaptierten Bereichs dienen nur als Hintergrund (frühere Ereignisse oder das, was als Nächstes kommt), und dem Modell wird gesagt, dass es sie nicht adaptieren soll. Ändere jede der vier Zahlen, wann immer du einen anderen Ausschnitt möchtest.

Jeder Abschnitt hat drei Ansichten, **Script**, **Tags** und **Translation**:

1. **Generate script** schreibt das Skript fortlaufend in den Abschnitt. Die Überlegungen eines Reasoning-Modells werden darüber angezeigt (*Thought for 12.3 s*). Das Skript führt die Seitenzahlen des vorherigen Abschnitts weiter und wiederholt nicht, was dessen Skript bereits abdeckt.
2. Wechsle zu **Tags** und wähle **Generate tags**: Für jedes Panel des Skripts entstehen Tags für die Figuren und die Szene.
3. Wechsle zu **Translation** und wähle **Translate**: Du erhältst das Skript in der Sprache des Mangas, siehe [Übersetzung](#translation).

![Das Fenster des Manga Generators mit dem Skript eines Abschnitts](../../images/plugin-manga.png)

Jeden Text kannst du von Hand **bearbeiten** (der Stift) und **kopieren**, und eine laufende Erzeugung lässt sich mit **Abort** stoppen – was das Modell bis dahin geschrieben hat, bleibt erhalten. Die Abschnitte werden unabhängig voneinander erzeugt, du kannst also mehrere starten; solange irgendein Modell schreibt, können keine Abschnitte gelöscht und keine Mangas geändert werden.

![Derselbe Abschnitt in der Ansicht Tags](../../images/plugin-manga-tags.png)

**Override** gibt einem einzelnen Abschnitt einen eigenen Skript-Prompt, Tags-Prompt oder eigene zusätzliche Regeln, oder ein **Rules addendum**, das zu den Regeln des Mangas hinzugefügt wird, statt sie zu ersetzen. Das Auge zeigt die genaue Anfrage, die das Modell erhalten würde, samt ihrer Größe.

<a id="translation"></a>

## Übersetzung

Die Übersetzung ist ein eigener Durchgang: Sie liest das Skript eines Abschnitts (in seinem aktuellen Stand, auch wenn du es bearbeitet hast) und schreibt es in einer anderen Sprache neu. Die Tags werden nicht übersetzt – Bildgeneratoren lesen englische Tags. Unter **Translation** in den Einstellungen des Mangas legst du Folgendes fest:

![Die Übersetzung eines Mangas: Deutsch, nur Dialoge, mit Anforderungen](../../images/plugin-manga-translation-settings.png)

| Einstellung | Was sie bewirkt |
|---|---|
| Target language | Die Sprache, in der die Übersetzung geschrieben wird, so benannt, wie das Modell sie lesen soll: *English*, *Brazilian Portuguese*, *Japanese* ... Solange das Feld leer ist, wird nichts übersetzt. |
| What to translate | **Dialogue only** – die Sätze, die die Figuren laut aussprechen; **Everything on the page** – die Dialoge, die Gedanken, die Textkästen, die Schilder und die Soundeffekte, also alles, was Lesende als Schrift auf der Seite sehen; **The whole script** – auch die Seitentitel, die Beschriftungen, die Hinweise zu Layout und Kamera und die Beschreibungen der Panels. Was nicht übersetzt wird, bleibt so, wie es im Skript steht. |
| Translation requirements | Deine eigenen Anforderungen, die im Übersetzungs-Prompt anstelle von `{{translationRules}}` eingesetzt werden: wie Namen zu übersetzen sind (beibehalten, transkribieren, eine vorgegebene Form verwenden), ob Höflichkeitsanreden wie *-san* erhalten bleiben, wie ein Begriff aus der Welt wiederzugeben ist. |
| Auto-translate | Ist die Option eingeschaltet, läuft die Übersetzung von selbst, direkt nachdem ein Skript erzeugt wurde (durch *Generate script* oder durch den fortlaufenden Modus). Ist sie ausgeschaltet, übersetzt du einen Abschnitt mit **Translate** in seiner Ansicht *Translation*. |
| Translation prompt | Ersetzt für diesen Manga den eingebauten Prompt der Übersetzung. `{{targetLanguage}}`, `{{translationScope}}` (die Anweisungen von *What to translate*) und `{{translationRules}}` werden ersetzt. |

Die Anfrage für die Übersetzung enthält das Skript des Abschnitts und die Übersetzung des vorherigen Abschnitts, damit Namen und Begriffe im ganzen Manga gleich übersetzt werden; sie enthält weder Text der Geschichte noch Lore. Ein Abschnitt wird mit dem Modell und Protokoll des Mangas übersetzt. Die Übersetzung lässt sich wie das Skript bearbeiten, kopieren und stoppen, und das Auge zeigt ihre Anfrage.

![Die Ansicht Translation eines Abschnitts: seine Dialoge auf Deutsch](../../images/plugin-manga-translation.png)

<a id="continuous-mode"></a>

## Fortlaufender Modus

**Continuous mode** (neben *Add section*) lässt den Manga sich selbst schreiben, immer nur eine Textart auf einmal, sodass das Modell wieder und wieder denselben Prompt bekommt (und ein Server mit Prompt-Cache ihn wiederverwenden kann: Skript, Tags und Übersetzung haben jeweils eine eigene [Sitzungs-ID](../prompt-cache.md)). Was erzeugt werden soll, wählst du im Feld neben der Schaltfläche:

- **Scripts only** – geht die Abschnitte der Reihe nach durch und erzeugt das Skript für jeden Abschnitt, der noch keines hat (ein Abschnitt mit Skript bleibt unverändert). Wenn alle eines haben, fügt der Modus einen Abschnitt für die nächsten Teile der Geschichte hinzu – so wie *Add section*, mit den *Parts per section* und dem Kontext des Mangas –, erzeugt dessen Skript und macht weiter, bis die Geschichte keinen Teil mehr für einen weiteren Abschnitt übrig hat.
- **Tags only** – erzeugt die Tags für jeden Abschnitt, der ein Skript, aber noch keine Tags hat. Er fügt keinen Abschnitt hinzu und endet, wenn jedes Skript seine Tags hat.
- **Translations only** – übersetzt das Skript jedes Abschnitts, der ein Skript, aber noch keine Übersetzung hat, genau wie *Tags only*. Dafür ist die Zielsprache erforderlich.

Ist *Auto-translate* eingeschaltet, übersetzt *Scripts only* jedes geschriebene Skript, bevor es mit dem nächsten Abschnitt weitermacht.

In jeder dieser Varianten endet der Modus, wenn du **Stop continuous mode** drückst (die Schaltfläche verwandelt sich in diese; was das Modell bis dahin geschrieben hat, bleibt erhalten). Ein Fehler des Modells, ein Abschnitt, dessen Teile keinen Text enthalten, oder eine leere Antwort stoppen ihn ebenfalls, mit einer Meldung. Während er läuft, können die Abschnitte nicht von Hand erzeugt oder geändert werden, und die Mangas lassen sich nicht ändern. Schließt du das Fenster, während er läuft, wird es in das [Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs) eingeklappt und der Modus läuft weiter; schließt du ihn dort, wird er gestoppt. Jeder Abschnitt, an dem er arbeitet, wird in den sichtbaren Bereich gescrollt. Um die Skripte und die Tags zu bekommen, starte zuerst *Scripts only* und danach *Tags only*.
<a id="the-lore-and-the-size-of-the-context"></a>

## Die Lore und die Größe des Kontexts

Das Modell erhält den Text der Teile des Abschnitts und dazu die Lore, die der Text verlangt: Einträge des Lorebooks des Buchs (und seiner untergeordneten Lorebooks), deren Filter in diesem Text vorkommen, gefunden wie bei einer Generierung, einschließlich der Scan-Tiefe. Einträge, die immer aktiv sind, kommen ebenfalls mit. So erreichen die Figuren und Orte dieser Teile das Modell mit ihren Beschreibungen, die die Bild-Tags brauchen.

All das muss in die **context size** des Modells passen – der Kontext der KI und des Protokolls, abzüglich des Platzes für die Antwort. Wenn die Einträge nicht hineinpassen, werden die späteren weggelassen (ein Hinweis sagt, wie viele; auch das Auge zeigt es) – verkleinern Sie den Abschnitt oder kürzen Sie die Lore. Eine Anfrage, die selbst ohne die Lore nicht passt, wird trotzdem gesendet, mit einer Warnung.

<a id="what-is-different-from-sillytavern"></a>

## Was anders ist als in SillyTavern

- Eine Chatnachricht ist ein **Teil** der Geschichte; es gibt keine Namen vor den Nachrichten, keine Persona und keine Charakterkarte – die Figuren kommen aus dem Lorebook.
- Der World-Info-„Trigger“ der Erweiterung wird nicht benötigt: Die Lore wird durch den Text selbst aktiviert.
- Die Kontextgröße wird von der KI und dem Protokoll übernommen, es gibt dafür keine Einstellung.
- Ein neuer Abschnitt umfasst 3 Teile mit 1 Teil Kontext auf jeder Seite, da ein Teil einer Geschichte weit länger ist als eine Chatnachricht. Ändern Sie das in den Einstellungen (unten).
- Tabs werden mit den Pfeilschaltflächen verschoben, nicht durch Ziehen.
