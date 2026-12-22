---
label: Reguläre Ausdrücke
order: 935
icon: search
---

# Reguläre Ausdrücke

Ein regulärer Ausdruck (*Regex*) ist ein kurzes Muster, das Text beschreibt, statt ihn auszuschreiben: „das Wort Harry, aber
nicht Harrys“, „zwei beliebige Wörter in Anführungszeichen“, „drei oder mehr Leerzeichen hintereinander“. Marginalia verwendet sie an zwei Stellen:

- **Suchen und Ersetzen** in der [Geschichte](books/story-editor.md#search-and-replace) und in einem
  [Lorebook](lorebooks/entries.md#search-and-replace) sowie die zugehörigen [Befehle](commands/index.md), wenn **Per Regex suchen** aktiviert ist. Das Muster findet den Text, die Ersetzung kann Teile davon wiederverwenden.
- Der **Regex**-Filter eines [Lorebook-Eintrags](lorebooks/entries.md#activation), der entscheidet, wann der Eintrag in
  den Prompt aufgenommen wird.

Der Dialekt ist der von Java. Diese Seite zeigt, was du am häufigsten brauchen wirst; die vollständige Referenz ist am Ende verlinkt.

!!!
Für einfache Wörter brauchst du keine Regex. Ist **Per Regex suchen** ausgeschaltet, wird der Text genau so gesucht, wie du ihn eingibst, ein
`.` oder ein `(` darin ist also einfach ein Punkt oder eine Klammer. Schalte die Regex nur ein, wenn ein einzelner fester Text nicht ausreicht.
!!!

<a id="the-building-blocks"></a>

## Die Bausteine

| Schreibe | Findet | Beispiel |
|---|---|---|
| ein Buchstabe oder eine Ziffer | genau dieses Zeichen | `cat` findet *cat* in *concatenate* |
| `.` | ein beliebiges Zeichen (keinen Zeilenumbruch) | `c.t` findet *cat*, *cot*, *c7t* |
| `\d` `\w` `\s` | eine Ziffer, einen Buchstaben/eine Ziffer/`_`, ein Leerzeichen oder einen Zeilenumbruch | `\d\d` findet *42* |
| `[abc]` `[a-z]` | eines der aufgelisteten Zeichen oder einen Bereich | `gr[ae]y` findet *grey* und *gray* |
| `[^abc]` | ein Zeichen, das *nicht* aufgelistet ist | `[^"]` ist alles außer einem Anführungszeichen |
| `\b` | die Grenze eines Wortes | `\bcat\b` findet *cat*, aber nicht *concatenate* |
| `^` `$` | den Anfang und das Ende einer Zeile | `^Chapter` findet *Chapter* am Anfang einer Zeile |
| `x?` `x*` `x+` | `x` null- oder einmal, beliebig oft, mindestens einmal | `colou?r` findet *color* und *colour* |
| `x{2,4}` | `x` zwei- bis viermal | `\.{3}` sind drei Punkte hintereinander |
| `\` | das nächste Zeichen wird wörtlich genommen | `\.` ist ein Punkt, `\?` ein Fragezeichen, `\(` eine Klammer |

Klammern bilden eine **Gruppe**, und ein senkrechter Strich innerhalb einer Gruppe bedeutet „oder“: `(Mr|Mrs) Dursley` findet *Mr Dursley* und
*Mrs Dursley*, und `\b(Voldemort|You-Know-Who)\b` findet einen der beiden Namen. Ein `?`, `*` oder `+` hinter einer Gruppe gilt für die
ganze Gruppe: `(very )+good` findet *very good* und *very very good*.

Die Zeichen `. ? * + ^ $ | \ ( ) [ ] { }` haben eine eigene Bedeutung. Um nach einem von ihnen als solchem zu suchen,
setze ein `\` davor: Um *Really?!* zu finden, schreibe `Really\?!`.

Standardmäßig ignoriert eine Regex nichts: *harry* findet nicht *Harry*. Setze `(?i)` an den Anfang, um die Groß-/Kleinschreibung zu ignorieren:
`(?i)harry` findet *Harry*, *HARRY* und *harry*. (Die Fenster „Suchen und Ersetzen“ sperren **Groß-/Kleinschreibung beachten**, solange die Regex
eingeschaltet ist; so schaltest du die Unterscheidung dort also ab. Der **Regex**-Filter im Lorebook ignoriert die Groß-/Kleinschreibung immer.)

Ein Treffer ohne jede Länge (ein Muster wie `a*`, das nichts finden kann) wird von „Suchen und Ersetzen“ ignoriert.

<a id="typical-uses-in-a-story"></a>

## Typische Anwendungen in einer Geschichte

Jede Zeile ist etwas, das du an einem Buch vielleicht tun möchtest. **Suchen** ist das, was du in *Suchen nach* eingibst, **Ersetzen** das, was du
in *Ersetzen durch* eingibst.

| Was du möchtest | Suchen | Ersetzen |
|---|---|---|
| Eine Figur umbenennen, aber nicht als Teil eines längeren Wortes (*Harry*, aber nicht *Harrys* oder *Harrison*) | `\bHarry\b` | `Henry` |
| Umbenennen, egal in welcher Schreibung | `(?i)\bharry\b` | `Henry` |
| Einen Namen und seinen Genitiv in einem Schritt umbenennen | `\bHarry('s)?\b` | `Henry$1` |
| Gerade Anführungszeichen in geschwungene umwandeln | `"([^"]*)"` | `“$1”` |
| Drei Punkte in ein einziges Auslassungszeichen | `\.{3}` | `…` |
| Zwei oder mehr Leerzeichen in eines | ` {2,}` | ` ` (ein Leerzeichen) |
| Leerzeichen am Zeilenende entfernen | ` +$` | (leer) |
| Ein langer Strich aus zwei Bindestrichen | ` ?-- ?` | ` — ` |
| *Nachname, Vorname* in *Vorname Nachname* umstellen | `(\w+), (\w+)` | `$2 $1` |
| Herausfinden, wo ein Wort vorkommt, ohne etwas zu ändern | das Muster | (leer lassen und nur **Suchen** drücken) |

Um mehrere Schreibweisen zu einem Namen zusammenzuführen, suche `\b(Voldemort|You-Know-Who|He-Who-Must-Not-Be-Named)\b` und ersetze es durch
`Tom Riddle`.

<a id="taking-the-match-into-the-replacement"></a>

### Den Treffer in die Ersetzung übernehmen

Alles, was eine Regex in runde Klammern setzt, ist eine **Gruppe**, von links nach der öffnenden Klammer nummeriert: Die Ersetzung
`$1` ist der Text der ersten Gruppe, `$2` der der zweiten, `$0` der gesamte Treffer. In `(\w+), (\w+)` ist die erste Gruppe das
Wort vor dem Komma, die zweite das Wort danach, daher vertauscht `$2 $1` beide: Aus *Potter, Harry* wird *Harry Potter*.

Du kannst eine Gruppe benennen, `(?<last>\w+), (?<first>\w+)`, und den Namen in der Ersetzung verwenden: `${first} ${last}`.

Ein `$` oder ein `\`, das in der Ersetzung als solches erhalten bleiben soll, muss maskiert werden: Um *$5* in den Text zu schreiben, gib `\$5` ein.
Ohne Regex wird die Ersetzung immer genau so übernommen, wie du sie eingegeben hast.

Ist das Muster fehlerhaft (eine Klammer, die nie geschlossen wird) oder nennt die Ersetzung eine Gruppe, die das Muster nicht hat,
weist eine Benachrichtigung darauf hin und es passiert nichts; eine Suche ändert nie etwas.

<a id="match-only-in-a-context"></a>

### Nur in einem Kontext finden

Ein *Lookahead* `(?=...)` und ein *Lookbehind* `(?<=...)` betrachten den Text um den Treffer herum, ohne ihn mitzunehmen, sodass nur der
Teil außerhalb davon ersetzt wird:

| Suchen | Findet |
|---|---|
| `Harry(?= Potter)` | *Harry* nur, wenn *Potter* folgt (und lässt *Potter* unberührt) |
| `(?<=Professor )McGonagall` | *McGonagall* nur nach *Professor* |
| `Harry(?! Potter)` | *Harry*, auf das nicht *Potter* folgt |

<a id="lazy-and-greedy"></a>

### Lazy und greedy

`*` und `+` nehmen so viel mit, wie sie können: In `He said "yes" and "no"` findet das Muster `".*"` den ganzen Text `"yes" and "no"`.
Füge ein `?` hinzu (`".*?"`) oder lege fest, was nicht erlaubt ist (`"[^"]*"`), um am ersten schließenden Anführungszeichen zu stoppen.

Die Suche behandelt jede Zeile für sich: `.` überschreitet keinen Zeilenumbruch, und `^` und `$` finden am Anfang und am Ende
jeder Zeile eines Abschnitts, nicht nur des gesamten Textes. Um einen Zeilenumbruch zu finden, schreibe `\n`.

<a id="in-a-lorebook-entry-filter"></a>

## Im Filter eines Lorebook-Eintrags

Der Filter eines Lorebook-Eintrags, der auf **Regex** gestellt ist, wird an beliebiger Stelle gegen die Anfrage für den Abschnitt geprüft. Er ignoriert
die Groß-/Kleinschreibung, und `.` findet dort auch Zeilenumbrüche, sodass `varro.*harbor` Varro und den Hafen auch in verschiedenen Zeilen findet.
Typische Filter:

- `\bvarro\b` – Varro als ganzes Wort.
- `\b(varro|captain)\b` – Varro oder der Kapitän.
- `varro.*(harbor|docks)` – Varro und dann, später, der Hafen oder die Docks.
- `dragons?` – *dragon* oder *dragons*.
- `(?<!no )magic` – *magic*, es sei denn, es steht direkt nach *no*.

Eine ungültige Regex aktiviert den Eintrag nie, und der Grund wird ins Log geschrieben. Wie ein Eintrag sonst ausgewählt wird, steht unter
[Einträge und Aktivierung](lorebooks/entries.md#activation).

<a id="in-the-commands"></a>

## In den Befehlen

[`/search-replace-parts`](commands/index.md#commands-that-come-with-marginalia) und `/search-replace-lore-entries` erhalten
die Regex als drittes Argument (`true`), nach der Suche und der Ersetzung. Die Befehlszeile wird an Leerzeichen getrennt, daher wird ein
Muster oder eine Ersetzung mit Leerzeichen in doppelte Anführungszeichen gesetzt. Ein Backslash vor einem Buchstaben wird unverändert weitergegeben
(`\b`, `\d`), aber `\\` wird zu einem einzelnen Backslash und `\"` zu einem Anführungszeichen; ein wörtlicher Backslash im Muster lautet also `\\\\`.

```
/search-replace-parts "\bHarry\b" Henry true
/search-replace-parts "(\w+), (\w+)" "$2 $1" true
/search-replace-parts "(?i)\bharry\b" Henry true
```

Die Befehle zeigen keine Trefferliste: Sie fragen dich, ob die gefundene Anzahl an Treffern ersetzt werden soll. Wenn du dir bei einem Muster
nicht sicher bist, probiere es zuerst im Fenster **Suchen und Ersetzen** aus, das jeden Treffer so zeigt, wie er ist und wie er danach
aussehen wird.

<a id="tips"></a>

## Tipps

- Probiere ein Muster zuerst mit **Suchen** aus und öffne einige der Zeilen: Das Fenster zeigt jeden Treffer mit seiner Umgebung, so wie er
  ist und wie er danach aussehen wird. Ersetze erst, wenn das Ergebnis dem entspricht, was du wolltest.
- Fange einfach an und erweitere das Muster Schritt für Schritt; ein Muster, das zu viel findet, braucht meist `\b` um ein Wort oder `?`,
  um ein `*` zu stoppen.
- Ein [Backup](books/backups.md) vor einem großen Ersetzen ist schnell gemacht (`/take-backup`), und ein Ersetzen lässt sich nicht mehr abbrechen, sobald es
  begonnen hat.
- Geänderte Zusammenfassungen: Wenn das Ersetzen den Text berührt, aus dem eine [Zusammenfassung](books/summaries.md) erstellt wurde, warnt das Fenster,
  dass die Zusammenfassung veraltet sein würde; siehe [Suchen und Ersetzen](books/story-editor.md#search-and-replace).

<a id="further-reading"></a>

## Weiterführende Informationen

Diese Seite deckt die Grundlagen ab. Die vollständige Syntax von Java, mit jedem Konstrukt, jedem Flag und jeder Zeichenklasse, steht in der
[Dokumentation von `java.util.regex.Pattern`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/regex/Pattern.html),
und die Syntax der Ersetzung (`$1`, `${name}`, `\$`) in
[`Matcher.appendReplacement`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/regex/Matcher.html#appendReplacement(java.lang.StringBuilder,java.lang.String)).
