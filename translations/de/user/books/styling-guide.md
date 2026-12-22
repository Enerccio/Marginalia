---
label: Styling-Leitfaden
order: 54
---

# Styling-Leitfaden: Lass dein Buch wie dein Buch aussehen

Ein **Textstil** legt fest, wie der Text deiner Teile aussieht: die Schrift, die Farben, die Breite der Spalte, die Überschriften und die Linie
zwischen den Szenen. Dieser Leitfaden führt dich von der ersten Änderung bis zum fertigen Erscheinungsbild und endet mit einem vollständigen Beispiel zum Herunterladen: ein Stil für ein
Horrorbuch, der alle Optionen nutzt und dazu etwas eigenes CSS.

Wo ein Stil verwendet wird:

| Wo | Was passiert |
|---|---|
| **Der Story-Editor** | Der Stil des Buches (oder dein Standard) bestimmt das Aussehen jedes Teils. Siehe [Textstile](story-editor.md#text-styles). |
| **Der Reader** | Ein [veröffentlichtes Buch](publishing.md) wird in dem Stil gelesen, den der *Leser* aus seinen eigenen Stilen gewählt hat (bis dahin im Stil Book). |
| **Exporte** | Ein Stil, der als **For exports** markiert ist, wird im [Export-Dialog](export.md#print-styles) ausgewählt. HTML und EPUB übernehmen das Stylesheet, PDF und Word übernehmen die Zahlenwerte (siehe [was jeder Export übernimmt](#what-the-exports-take)). |

<a id="make-your-first-style"></a>

## Deinen ersten Stil erstellen

1. Öffne **Settings → Styles** (den [Tab „Styles“](../account.md#styles)).
2. Wähle in der Liste **Book** aus und klicke auf **Duplizieren**. Die eingebauten Stile lassen sich nicht ändern, daher beginnst du immer mit einer Kopie namens
   *Book (copy)*. Gib ihr einen Namen.
3. Ändere ein paar Felder auf dem Tab **Optionen**. Die **Vorschau** unter dem Formular zeigt einen Beispieltext (einen Kapiteltitel, Hervorhebung, ein Zitat, einen Szenenwechsel,
   eine kleinere Überschrift) und folgt jeder Änderung, während du tippst.
4. Klicke in den Einstellungen auf **Speichern**. Vorher wird nichts gespeichert, und mit **Änderungen verwerfen** wirfst du die Arbeit weg.
5. Öffne im Story-Editor das Einstellungsmenü (⚙) → **Darstellung** → **Stile für Text ändern** und setze ein Häkchen bei deinem Stil. Er wird im
   Buch gespeichert. Um den Stil für alle deine Bücher zu verwenden, wähle ihn in der Liste aus und klicke auf **Als Standard festlegen**.

![Die Stile im Menü der Geschichte](../../images/story-style-menu.png)

Ein leeres Feld behält das Aussehen der Anwendung bei, ein Stil sagt also nur, was du anders haben willst. Ein Stil, bei dem alle Felder leer sind, ist das schlichte Erscheinungsbild.

<a id="the-options"></a>

## Die Optionen

Jedes Feld nimmt einen CSS-Wert. Einheiten, die du brauchen wirst: `rem` (die Größe des Seitentextes, 1rem sind normalerweise 16px), `em` (die Größe des
aktuellen Textes), `px`, `%`, und Farben als `#336699`, `rgb(51, 102, 153)` oder als Name wie `ivory`.

### Text

| Option | Was sie bewirkt | Beispiel |
|---|---|---|
| **Font family** | Die Schrift des Textes. Gib eine Liste an: Die erste, die der Computer hat, wird verwendet, die letzte sollte eine generische Familie sein (`serif`, `sans-serif`, `monospace`). | `"Garamond", "Georgia", serif` |
| **Schriftgröße** | Die Größe des Textes. | `1.1rem` |
| **Zeilenhöhe** | Der Abstand zwischen den Zeilen. Eine einfache Zahl ist ein Vielfaches der Schriftgröße. | `1.7` |
| **Buchstabenabstand**, **Wortabstand** | Zusätzlicher Abstand zwischen Buchstaben und zwischen Wörtern. Kleine Werte: Ein winziger Buchstabenabstand lässt den Text luftig wirken. | `0.01em`, `0.05em` |
| **Textfarbe** | Die Farbe des Textes. | `#cfc6bb` |
| **Text align** | `left`, `right`, `center` oder `justify`. | `justify` |
| **Hyphenation** | Trennt lange Wörter am Zeilenende. Es verwendet das Wörterbuch der [Sprache](managing-books.md#the-about-tab) des Buches, lege also zuerst die Sprache fest. Am besten zusammen mit *justify*. | an |
| **Paragraph spacing** | Der Abstand unter einem Absatz. Ein Buch hat meist wenig davon, bei Einzug der ersten Zeile gar keinen. | `0.3em` |
| **Einzug der ersten Zeile** | Rückt die erste Zeile eines Absatzes ein, wie in einem gedruckten Buch, außer nach einer Überschrift oder einem Szenenwechsel. | `1.5em` |
| **Drop cap** | Ein großer erster Buchstabe im ersten Absatz nach einer Überschrift. | an |

<a id="page"></a>

### Seite

| Option | Was sie bewirkt | Beispiel |
|---|---|---|
| **Textbreite** | Eine Spalte mit eigener Breite, zentriert. Eine Zeile mit 60 bis 75 Zeichen liest sich am besten, also etwa `34em` bis `40em`. | `38em` |
| **Hintergrundfarbe** | Die Farbe hinter dem Text; sie füllt die gesamte Fläche, nicht nur die Textblöcke. Wähle eine Textfarbe, die darauf gut lesbar ist. | `#0c0a0a` |

<a id="emphasis-links-and-code"></a>

### Hervorhebung, Links und Code

| Option | Was sie bewirkt |
|---|---|
| **Emphasis color** | Die Farbe von *kursivem* Text. |
| **Strong color** | Die Farbe von **fettem** Text. |
| **Linkfarbe** | Die Farbe von Links. |
| **Code font family** | Die Schrift von `code` und von Codeblöcken. |

<a id="quotes"></a>

### Zitate

| Option | Was sie bewirkt |
|---|---|
| **Quote color** | Die Farbe des Textes eines Zitats (`> a line`). |
| **Quote border color** | Die Farbe des Balkens am Rand eines Zitats. |

<a id="headings"></a>

### Überschriften

| Option | Was sie bewirkt |
|---|---|
| **Heading font family** | Die Schrift der Überschriften `#`, `##` und `###`. |
| **Heading size** | Die Größe der ersten Ebene; die tieferen Ebenen sind proportional kleiner. |
| **Farbe der Überschriften** | Die Farbe der Überschriften. |
| **Heading align** | `left`, `center` oder `right`. |
| **Heading small caps** | Setzt die Überschriften in Kapitälchen. |

<a id="scene-break"></a>

### Szenenwechsel

Eine Zeile mit `---` im Text ist ein Wechsel zwischen Szenen. Standardmäßig sind es drei Punkte. **Scene break text** ist das, was stattdessen angezeigt wird
(`* * *`, `~`, `† † †`), **Farbe des Szenenwechsels** ist seine Farbe.

<a id="custom-css"></a>

## Eigenes CSS

Die Optionen decken die gängigen Dinge ab. Für alles andere nimmt der Tab **Eigenes CSS** dein eigenes CSS auf, das nach allem anderen hinzugefügt wird und nur
innerhalb des Stils gilt. Es gibt zwei Möglichkeiten, es zu schreiben:

- **Einfache Deklarationen** gelten für den gesamten Bereich, der den Text enthält:

  ```css
  box-shadow: inset 0 0 120px rgba(0, 0, 0, 0.8);
  ```

- **Regeln** mit einem Selektor. Schreibe sie mit `&` (dem Bereich des Stils) davor oder ohne: In beiden Fällen betreffen sie nur Text, der diesen Stil hat.

  ```css
  & .chat-message-markdown h1 { text-shadow: 0 0 12px #8e1b17; }
  & .chat-message-markdown a:hover { color: #b3261e; }
  ```

Der Text eines Teils steckt in einem Element mit der Klasse `chat-message-markdown`, ein Selektor für etwas im Text beginnt also dort. Das
Feld **Generiertes CSS** unter dem CSS-Feld zeigt das Stylesheet, das die Optionen erzeugen: Kopiere daraus die Selektoren, um zu sehen, was du überschreiben kannst.

| Du willst ändern | Selektor (nach `& .chat-message-markdown`) |
|---|---|
| Absätze | `p` |
| Überschriften | `h1`, `h2`, `h3` |
| kursiv, fett | `em`, `strong` |
| Links | `a`, `a:hover` |
| Zitate | `blockquote` |
| Listen | `ul`, `ol`, `li` |
| Code | `code` (im Text), `pre` (Block) |
| Szenenwechsel | `hr`, `hr::after` (das Symbol) |
| die erste Zeile eines Absatzes | `p::first-line` |
| markierter Text | `::selection` |

Gut zu wissen:

- **Die geschweiften Klammern `{ }` müssen zueinander passen**, sonst wird der Stil beim Speichern abgelehnt. Kommentare `/* ... */` sind in Ordnung.
- Einige Regeln, die die Anwendung braucht, sind `!important` (der Text wird nie breiter als sein Bereich, lange Wörter werden umgebrochen, Absätze behalten ihre Zeilenumbrüche). Dein CSS kann diese nicht überschreiben; alles andere kann es überschreiben, weil es zuletzt kommt.
- CSS kann ändern, wie etwas aussieht, nicht was es sagt. Es erreicht nicht die Werkzeugleisten und Tabs rund um den Text.
- Eigenes CSS wird in der Geschichte, im Reader und in HTML-Exporten verwendet. EPUB, PDF und Word übernehmen es nicht.

<a id="what-the-exports-take"></a>

## Was die Exporte übernehmen

Ein Stil für Exporte wird im [Export-Dialog](export.md#print-styles) ausgewählt; **Dupliziere** einen Stil und setze ein Häkchen bei **For exports**, oder beginne mit einem der vier,
die die Anwendung mitbringt. Farben, die vom Theme der Anwendung abhängen (der helle Text des dunklen Themes), werden beim Export zu dunklen Farben für eine weiße
Seite.

| | HTML | EPUB | PDF | Word |
|---|---|---|---|---|
| Schriften, Größen, Zeilenhöhe, Abstände, Ausrichtung, Einzug der ersten Zeile | ✓ | ✓ | ✓ | ✓ |
| Farben von Text, Hervorhebung, Strong, Zitaten, Überschriften, Szenenwechsel | ✓ | ✓ | ✓ | ✓ |
| Hintergrundfarbe | ✓ | ✓ | ✓ | ✓ (die Farbe der Seite) |
| Textbreite, Initialen, Silbentrennung, Kapitälchen der Überschriften | ✓ | ✓ | | |
| eigenes CSS | ✓ | | | |

E-Book-Reader verwenden oft ihre eigenen Schriften, Größen und Farben, egal was das Stylesheet sagt. PDF und Word können nur die Schriften verwenden, die das Format kennt: Das PDF wählt Serif, Sans oder Monospace aus dem Schriftstapel, den du geschrieben hast; Word nennt die erste Schrift des
Stapels und zeigt seine eigene an, falls dem Computer die Schrift fehlt.
<a id="share-a-style-export-and-import"></a>

## Einen Stil teilen: Exportieren und Importieren

Unter der Liste der Stile speichert **Exportieren** den ausgewählten Stil als Datei (`name.style.json`; auch ein eingebauter Stil kann exportiert werden), und **Importieren** liest eine solche Datei ein. Ein importierter Stil wird als neuer Stil zu deinen eigenen Stilen hinzugefügt, er wird erst gespeichert, wenn du auf **Speichern** klickst, und er behält seinen Namen. Benenne ihn also um, falls du bereits einen ähnlichen hast.

Die Datei ist im JSON-Format:

```json
{
  "format": "marginalia-text-style",
  "version": 1,
  "styles": [
    {
      "name": "My style",
      "forExport": false,
      "options": { "FONT_SIZE": "1.1rem", "TEXT_COLOR": "#222222" },
      "customCss": "& .chat-message-markdown h1 { letter-spacing: 0.1em; }"
    }
  ]
}
```

Sie kann mehrere Stile enthalten, und du kannst einen auch von Hand schreiben. Die Optionen werden in Großbuchstaben benannt (`FONT_SIZE`, `TEXT_COLOR`, `SCENE_BREAK_TEXT`...); das [Horror-Beispiel](#an-example-a-horror-book) enthält alle. Eine Option, die diese Version von Marginalia nicht kennt, wird weggelassen (du erfährst, wie viele), eine Datei aus einer neueren Formatversion wird abgelehnt, ebenso ein Stil, dessen eigenes CSS nicht zusammenpassende geschweifte Klammern enthält.

<a id="an-example-a-horror-book"></a>

## Ein Beispiel: ein Horrorroman

[Lade den Horror-Stil herunter](../../files/horror-book.style.json) (`horror-book.style.json`), importiere ihn unter *Settings → Styles* und wähle ihn aus, um ihn in der Vorschau zu sehen. Er setzt **jede Option** und verwendet eigenes CSS für das, was die Optionen nicht abdecken:

| | |
|---|---|
| **Seite** | Fast schwarzer Hintergrund `#0c0a0a`, eine Spalte von `38em` und eine dunkle Vignette, die sich an den Rändern zusammenzieht (eigenes CSS). |
| **Text** | Garamond mit `1.12rem`, Zeilenhöhe `1.8`, Blocksatz mit Silbentrennung, ein Erstzeileneinzug von `1.6em` und kaum Abstand zwischen den Absätzen, wie in einem gedruckten Roman. Der Text hat das Grau alten Papiers `#cfc6bb`, mit einer Initiale nach jeder Überschrift. |
| **Hervorhebung** | Kursivschrift in staubigem Rosa `#b99a94`, Fettschrift in Blutrot `#b3261e`. |
| **Links** | Krankhaftes Grün `#8fa07e`, das rot und wellenförmig wird, wenn der Mauszeiger darauf liegt (eigenes CSS). |
| **Zitate** | Grauer Text mit einem dunkelroten Balken `#5c1010` und einem schwachen roten Fleck dahinter (eigenes CSS). |
| **Überschriften** | Palatino in Kapitälchen, zentriert, dunkelrot `#8e1b17`, mit einem schwachen Leuchten (eigenes CSS). |
| **Szenenwechsel** | `† † †` in Dunkelrot; Listen erhalten ein Kreuz statt eines Punkts (eigenes CSS). |
| **Code** | Courier New auf nahezu schwarzem Hintergrund. |

![Eine Geschichte im Horror-Stil](../../images/story-style-horror.png)

Um ihn an einem echten Text auszuprobieren, füge Folgendes in einen Abschnitt ein (oder die Vorschau zeigt einen ähnlichen Beispieltext):

```markdown
# Chapter One: The House on Harrow Lane

The rain had been falling for *three days* when Mara found the door. It was not on the plan of the house, and it was **warm** to the touch.

> Do not open it after dark. — scratched into the plaster, in a hand that was not hers

She counted the steps down. Thirteen. At the bottom there were:

- a lantern, still burning;
- a chair, turned to face the wall;
- her own name, written in the dust.

---

By morning the lantern was out, and the [house records](https://example.com) said nobody had lived there for forty years.
```

Ändere ihn dann: Setze den Hintergrund auf `#14100c` für ein kerzenbeleuchtetes Braun, stelle die **Textbreite** auf `32em` für eine schmalere Seite, oder entferne das eigene CSS, um zu sehen, was die Optionen allein bewirken. Wenn du einen Look hast, der dir gefällt, **exportiere** ihn und bewahre die Datei bei deinem Buch auf.
