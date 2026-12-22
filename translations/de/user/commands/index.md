---
label: Befehle
order: 945
icon: terminal
---

# Befehle

Befehle sind kleine Aktionen, die du durch Eintippen ausführst, statt dich durch Menüs zu klicken: etwas in der Geschichte oder
in den Lorebooks nachschlagen, suchen und ersetzen, ein Backup erstellen. [Erweiterungen](../extensions/index.md) bringen eigene Befehle mit, zum
Beispiel um einen Lore-Eintrag zu erzeugen oder Namen zu erfinden. Mit denselben Befehlen arbeitet auch ein [Agent](../agents.md), daher
tut ein Befehl genau eine klare Sache und sagt, was er tut: Du kannst es beim Tippen nachlesen.

Die **Befehlszeile** ist das Feld neben dem Menü unterhalb der Geschichte, im [Story-Editor](../books/story-editor.md).

<a id="running-a-command"></a>

## Einen Befehl ausführen

1. Klicke in die Befehlszeile und tippe `/`. Die Liste zeigt alle Befehle, jeweils mit Namen und einer kurzen
   Beschreibung. Wenn du weitertippst, wird die Liste enger: Der Filter durchsucht den Namen des Befehls, seinen Titel und seine Beschreibung.
2. Wähle den Befehl mit der Maus oder mit den Pfeiltasten und **Enter**. Ein Befehl, der nichts braucht, wird sofort ausgeführt; bei
   einem Befehl mit Argumenten wird `/name ` ins Feld geschrieben, und du machst mit den Argumenten weiter.
![Die Liste der Befehle, geöffnet durch Eintippen eines Schrägstrichs](../../images/command-list.png)

3. Tippe die Argumente und drücke **Enter** oder klicke auf die Play-Schaltfläche neben dem Feld, um den Befehl auszuführen. Das Feld wird
   geleert, sobald der Befehl startet; ein Text, der kein Befehl ist, bleibt stehen, sodass du ihn korrigieren kannst.

Text, der nicht mit `/` beginnt, ist kein Befehl, und es wird nichts ausgeführt. Wenn du aus dem Feld herausklickst oder **Esc** drückst,
wird nie etwas ausgeführt, du kannst also nicht versehentlich einen Befehl starten.

<a id="the-help"></a>

## Die Hilfe

Während du tippst, öffnet sich über dem Feld ein kleines Fenster. Es verdeckt einen Teil der Geschichte, verschiebt aber nichts, und es schließt sich, wenn
du das Feld verlässt oder den Befehl ausführst. Es zeigt:

- was der Befehl tut,
- die Formen des Befehls (siehe [Formen](#forms-of-a-command)), die zu dem passen, was du bisher getippt hast, wobei das Argument, das du
  gerade tippst, hervorgehoben ist und seine Beschreibung angezeigt wird,
- was der Befehl zurückgibt,
- einen Hinweis, wenn du mehr Argumente getippt hast, als der Befehl annimmt, oder wenn kein Befehl diesen Namen hat.

![Die Hilfe von /search-replace-lore-entries, während das zweite Argument getippt wird](../../images/command-help.png)

Solange du noch den Namen tippst, ist die Liste der Befehle die Hilfe.

<a id="arguments"></a>

## Argumente

Argumente werden durch Leerzeichen getrennt, und mehrere Leerzeichen hintereinander zählen als eines. Um ein Leerzeichen *innerhalb* eines Arguments zu schreiben, hast du
drei Möglichkeiten:

| Du tippst                    | Der Befehl erhält               | Warum                                      |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | ein Argument, `two words`       | `\ ` (Backslash, Leerzeichen) ist ein Leerzeichen |
| `/search-parts "two words"`  | ein Argument, `two words`       | doppelte Anführungszeichen halten alles darin zusammen |
| `/search-parts say\ "hi"`    | ein Argument, `say hi`          | Anführungszeichen können mitten in einem Argument beginnen |

Die übrigen Sonderzeichen:

| Du tippst                     | Du erhältst                |
|-------------------------------|----------------------------|
| `\\`                          | einen Backslash            |
| `\"`                          | ein doppeltes Anführungszeichen, mit oder ohne umgebende Anführungszeichen: `"say \"hi\""` ergibt `say "hi"` |
| `""`                          | ein leeres Argument        |

Ein Backslash vor einem anderen Zeichen bleibt unverändert, sodass `C:\books\story` unverändert weitergegeben wird. Wenn du ein Anführungszeichen öffnest und
nie schließt, gehört alles bis zum Zeilenende zu diesem Argument.

Argumente sind Text. Ein Befehl, der eine Zahl, ein Ja/Nein oder eine von wenigen Optionen erwartet, wandelt den Text selbst um; passt der Text
nicht, wird der Befehl nicht ausgeführt, und eine Benachrichtigung weist darauf hin.

<a id="forms-of-a-command"></a>

## Formen eines Befehls

Ein Befehl kann unterschiedliche Argumente annehmen: `/list-parts` ohne etwas und `/list-parts 2` mit einem Argument
sind zwei **Formen** desselben Befehls. Marginalia wählt die Form nach der Anzahl der getippten Argumente und danach, wie sie
aussehen. Passt keine Form, weist eine Benachrichtigung darauf hin, dass der Befehl diese Argumente nicht annimmt, und die Hilfe zeigt die
Formen, die er hat.

<a id="the-result"></a>

## Das Ergebnis

Wenn ein Befehl etwas zurückgibt, wird es in einem Fenster über der Befehlszeile angezeigt. Schließe es mit dem Kreuz, mit **Esc**
oder arbeite einfach weiter: Es verschwindet, sobald du etwas Neues tippst oder einen anderen Befehl ausführst. Ein Befehl, der nichts zurückgibt, zeigt
kein Fenster.

![Das Ergebnis von /take-backup über der Befehlszeile](../../images/command-result.png)

Schlägt ein Befehl fehl oder gibt es den Befehl nicht, erhältst du eine Benachrichtigung mit dem Grund.

<a id="commands-that-take-time"></a>

## Befehle, die Zeit brauchen

Die meisten Befehle antworten sofort. Ein Befehl, der Zeit braucht, zeigt ein Fenster mit einem animierten Balken und einer Schaltfläche **Stopp**. Das
Fenster steht am Rand, und die Seite bleibt benutzbar; mit dem ⌄ klappst du es in das
[Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs) ein, wo der Befehl zusammen mit dem, was das Modell schreibt, auf
allen deinen Seiten aufgelistet ist. Unter dem Balken kann der Befehl angeben, was er gerade tut, und in kleinerer
Schrift die Einzelheiten des Schritts. **Stopp** bricht den Befehl ab; er sollte sofort zurückkehren. Die Befehle, bei denen das Modell
eine Zusammenfassung oder Notizen schreibt, wie `/generate-annotation`, gehören zu dieser Art.

`/next`, `/swipe` und `/regenerate`, in die Befehlszeile der Geschichte getippt, haben kein solches Fenster: Der neue Abschnitt wird in die
Geschichte gestreamt, wie wenn du die runde Schaltfläche drückst, die runde Schaltfläche stoppt ihn, und die Geschichte ist nur so gesperrt wie bei jeder Generierung (du kannst
weiter im Lore, in den anderen Abschnitten und in den Seitenreitern arbeiten). Das Ergebnis des Befehls erscheint über der Zeile, wenn der Abschnitt fertig ist. Bis
dahin lehnt die Zeile einen zweiten dieser Befehle ab (du behältst den Text und kannst ihn später ausführen); andere Befehle funktionieren.

![Das Fenster eines laufenden Befehls](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## Befehle, die Daten ändern

Jeder Befehl sagt, was er mit den bereits vorhandenen Daten tut, und die Befehlszeile zeigt es als kleines Label neben
dem Befehl, in der Liste und in der Hilfe:

- **Destruktiv** (rot) - der Befehl ändert oder entfernt vorhandene Daten, wie die Befehle zum Suchen und Ersetzen, die
  das Buch umschreiben. Zeige auf das Label, um die Erklärung zu sehen.
- **Nicht destruktiv** (grün) - der Befehl liest Daten nur oder fügt neue hinzu, wie `/take-backup`, das ein Backup hinzufügt und
  sonst nichts ändert.

Das Label ist eine Information für dich; es hält den Befehl nicht auf, wenn du ihn ausführst. Ein [Agent](../agents.md) richtet sich danach: Er
bekommt keinen destruktiven Befehl, oder er muss dich zuerst fragen, oder er führt ihn aus, je nachdem, wie es für diesen Agenten eingestellt ist. Ein Befehl, der von sich aus um
Bestätigung bittet, wird unten beschrieben.

<a id="commands-that-ask-first"></a>

## Befehle, die zuerst fragen

Ein Befehl, der viel ändert, kann nachfragen, bevor er etwas tut. Die Befehle zum Suchen und Ersetzen haben keine Vorschau, daher zeigen sie nach der
Suche, wie viele Treffer sie in wie vielen Elementen gefunden haben und was durch was ersetzt würde, und nur **Ja**
ändert das Buch; **Nein** lässt alles, wie es war. Die Frage bleibt stehen, bis du antwortest.

![Die Frage von /search-replace-parts](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Mit Marginalia mitgelieferte Befehle

| Befehl                               | Was er macht                                                                       |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | Sucht und ersetzt in der Geschichte des geöffneten Buches, wie das Fenster **Suchen und Ersetzen** im Geschichten-Tab. Die Optionen sind `true`/`false`, in dieser Reihenfolge, und jede, die du weglässt, hat den Standardwert dieses Fensters ([Regex](../regular-expressions.md) nein, Groß-/Kleinschreibung beachten ja, Zusammenfassungen ja, alle Verzweigungen nein, erneut validieren ja); wenn du eine setzen willst, gib auch die davor an. `maxHits` lehnt ein Ersetzen ab, das mehr Treffer findet als diesen Wert, und mit `dryRun` `true` wird nichts geändert: Die Antwort zählt die Treffer und zeigt einige davon, so schaut ein Agent nach, bevor er ersetzt. Es gibt keine Vorschau: Nach der Suche wirst du gefragt, ob die Anzahl der gefundenen Treffer ersetzt werden soll, und erst **Ja** ändert das Buch. Das Ersetzen lässt sich nicht abbrechen. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | Dasselbe für die Einträge (Name, Text und Kommentar) des Lorebooks des geöffneten Buches. |
| `/take-backup`                       | Erstellt eine Sicherung des geöffneten Buches; sie erscheint im Tab **Sicherungen** des Buches. Meldet, dass kein Buch geöffnet ist, wenn keines offen ist. |
| `/get-book-info` | Name, Einstellungen, Modell, Summen (Abschnitte, Wörter, Tokens) und Tags des geöffneten Buches. |
| `/list-parts [branch] [offset] [limit]` | Die Abschnitte einer Verzweigung: Handle, Position, Größe, Swipes, Zusammenfassungsstatus und eine kurze Vorschau. |
| `/get-part <part> [branch] [offset] [length] [field]` | Der Text eines Abschnitts in Teilstücken (oder sein `instructions`, `scene`, `pov`, `present` oder `reasoning`) und woraus er entstanden ist. |
| `/list-swipes <part> [branch]` | Die Alternativen (Swipes) eines Abschnitts, mit der Nummer der Verzweigung, die jede davon zeigt. |
| `/list-branches [offset] [limit]` | Die Verzweigungen des Buches, nummeriert, mit der Angabe, wo sich jede von den anderen abspaltet. |
| `/get-part-metrics <part> [branch]` | Tokens, Zeitangaben, Modell und Protokoll eines Abschnitts. |
| `/show-prompt <part> [branch] [offset] [length]` | Der Prompt, aus dem ein generierter Abschnitt entstanden ist, so wie er gespeichert wurde. |
| `/search-parts <query> [limit]` | Volltextsuche in den Abschnitten aller Verzweigungen, mit Textausschnitten. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | Wie oft und wo Namen oder Wörter vorkommen (Standard: kein Regex, Groß-/Kleinschreibung egal, nur Abschnitte, aktive Verzweigung). |
| `/compare-parts <a> <b> [branchA] [branchB]` | Die Sätze, die sich zwischen zwei Abschnitten unterscheiden; `0` als `b` vergleicht Abschnitt `a` mit dem Text, den das Modell zuerst erzeugt hat. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | Tokens (mit dem Tokenizer des Modells des Buches), Wörter und Zeichen eines Textes oder eines Abschnitts, wenn der Text sein Handle ist. |
| `/list-summaries [branch]` | Die Zusammenfassungen einer Verzweigung, die Abschnitte, die sie abdecken, und ob sie noch gültig sind. |
| `/get-summary <part> [branch]` | Die Zusammenfassung eines Abschnitts. |
| `/check-summaries [branch]` | Die veralteten Zusammenfassungen und die bearbeiteten Abschnitte, die sie veraltet haben. |
| `/get-template-variables <scope> [part] [branch]` | Die Template-Variablen des Buches (`global`) oder eines Abschnitts (`part`). |
| `/list-lorebooks` | Die Lorebooks des geöffneten Buches (das Hauptbuch und seine Unterbücher) mit ihren Nummern, Eintragszahlen, Tags und Unterbüchern. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | Die Einträge eines Lorebooks mit ihren Einstellungen und einer Vorschau; der Filter behält die Einträge, deren Name oder Tag ihn enthält. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | Ein Eintrag: Einstellungen, Schlüssel, Aktivierung (Rekursion, Kontext, Bereich von Abschnitten, Bedingung), Tags, Kommentar, seine Inhaltseinstufung, seine Sektionen (Name, Einstufung, Länge) und sein Text in Teilstücken. |
| `/search-lore <query> [regex] [limit]` | Die Einträge aller Lorebooks des Buches, deren Name, Text oder Kommentar die Suchanfrage enthalten, mit Textausschnitten. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | Welche Einträge eine Generierung für einen Text oder für einen Durchgang wie den, der einen Abschnitt erzeugt hat, verwenden würde, und warum (kein Filter, Filter gefunden – im Text oder im Inhalt eines anderen Eintrags, wenn das Lorebook eine [Scantiefe](../lorebooks/entries.md#entries-brought-in-by-other-entries) hat – oder nicht verwendet, weil er ausgeschaltet ist, ein Tag des Buches entscheidet oder der Filter nicht im Text steht), mit dem Lore-Text und seinen Tokens. Der Text kann das Handle eines Abschnitts sein. |
| `/list-annotations [status [part [offset [limit]]]]` | Die [Anmerkungen](../books/annotations.md) des Buches oder eines Abschnitts: die offenen, sofern `status` nicht `resolved`, `dismissed`, `orphaned` oder `all` sagt. |
| `/get-annotation <annotation>` | Eine Anmerkung vollständig, mit dem Text rund um ihre Textstelle. |
| `/get-book-statistics [range] [side]` | Was am geöffneten Buch Tag für Tag gemacht wurde (Tokens, Wörter, Abschnitte, Bearbeitungen, Zeit, Größe): siehe [Schreibstatistik](../books/statistics.md#commands). |
| `/get-statistics [range] [by] [side]` | Dasselbe für alle deine Bücher, nach Tag oder nach Buch. Braucht kein geöffnetes Buch. |

<a id="reading-the-story"></a>

### Die Geschichte lesen

Die Befehle oben, die das Buch lesen (`/get-book-info` bis `/get-template-variables`), ändern nichts; sie antworten in JSON-Text,
sodass sie auch ein Agent verwenden kann. Jede Zeile einer Antwort hat ein **`handle`**: die Kennung des Abschnitts (oder Lorebooks oder Eintrags), die
sich nicht ändert, wenn Abschnitte hinzugefügt, verschoben oder gelöscht werden. Ein Abschnitt wird durch sein Handle angegeben oder durch seine **Position** auf einer Verzweigung, wobei der erste
Abschnitt der Geschichte `1` ist; eine Verzweigung durch das Handle eines beliebigen ihrer Abschnitte oder durch ihre **Nummer** ab `/list-branches` (die Nummern folgen
der Erstellung der Enden der Verzweigungen und ändern sich daher, wenn eine Verzweigung hinzugefügt oder gelöscht wird). Positionen und Nummern lassen sich leichter eintippen,
Handles sind das, was ein Agent verwenden sollte, und die Befehle, die die Geschichte ändern, nehmen nur Handles. Ohne Angabe einer Verzweigung arbeiten die Befehle mit
der aktiven Verzweigung. Listen werden mit `offset` und `limit` seitenweise ausgegeben, lange Texte werden in Teilstücke zerlegt (`offset`, `length`), und die Antwort nennt
die Gesamtlänge. Wie bei den anderen Befehlen sind die Optionen positionsabhängig: Wenn du eine setzen willst, gib auch die davor an.

Die Befehle, die die Lorebooks lesen (`/list-lorebooks` bis `/preview-lore-activation`), funktionieren genauso und erreichen nur die Lorebooks des geöffneten
Buches: das Haupt-Lorebook und seine Unterbücher. Ein Lorebook wird durch sein **Handle** oder seine **Nummer** ab `/list-lorebooks` angegeben (das Haupt-Lorebook ist `1`), ein Eintrag durch sein
**Handle** oder seine **Nummer im Lorebook**, in der Reihenfolge des Lorebooks (der erste Eintrag ist `1`); die Nummern ändern sich, wenn Einträge oder Unterbücher
hinzugefügt oder entfernt werden. Ohne Angabe eines Lorebooks wird das Haupt-Lorebook verwendet.
<a id="changing-the-story-and-the-lore"></a>

### Die Geschichte und die Lore ändern

Diese Befehle verändern das geöffnete Buch (oder die Arbeitskopie eines Agenten, in die die Änderungen eines Agenten gehen). Ein Abschnitt, ein Lorebook oder
ein Eintrag wird immer über sein **Handle** angegeben, nie über eine Position oder eine Nummer: Diese verschieben sich, wenn etwas hinzugefügt oder gelöscht wird, und eine
Position, die beim Lesen stimmte, kann beim Schreiben schon ein anderer Abschnitt sein. Die Optionen sind wie bisher positional. Ein
Befehl, der Text oder Daten entfernt, ist `DESTRUCTIVE` und bittet dich um Bestätigung (bei einem Agenten greift stattdessen sein destruktiver Modus);
Hinzufügen und Ändern nicht. Eine Änderung an der Geschichte kann Zusammenfassungen veralten lassen (eine Zusammenfassung trägt den Hash der Geschichte,
die sie beschreibt): Die Antwort listet sie auf und sagt, was zu tun ist, `/revalidate-summaries`, wenn sie noch stimmen, `/regenerate-summary`, wenn nicht.

| Befehl | Was er tut |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | Ersetzt `old` durch `new` im Text eines Abschnitts; `old` muss genau einmal vorkommen, sonst ändert sich nichts, und die Fehlermeldung sagt, wie oft es gefunden wurde. `field` bearbeitet stattdessen die Zeichen `instructions`, `scene`, `pov` oder `present` des Turns. |
| `/replace-part-text <part> <text> [field]` | Ersetzt den gesamten Text eines Abschnitts. Fragt vorher nach. |
| `/append-to-part <part> <text> [separator]` | Fügt Text am Ende eines Abschnitts an, nach einer Leerzeile, sofern `separator` nichts anderes sagt. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | Ändert, woraus ein Abschnitt entstanden ist, was eine neue Generierung davon wiederverwendet; ein leerer Text leert ein Feld, ein weggelassenes Feld bleibt unverändert. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | Schreibt einen neuen Abschnitt nach dem letzten Abschnitt des aktiven Zweigs oder nach `parent` (ein neuer Zweig); er wird zum Ende des aktiven Zweigs. |
| `/insert-part <text> <part> [before]` | Fügt einen neuen Abschnitt direkt nach `part` in die Geschichte ein (oder direkt davor, wenn `before` `true` ist). Alles, was auf diese Stelle folgte, alle Zweige eingeschlossen, folgt jetzt dem neuen Abschnitt; nichts wird gelöscht oder neu erstellt, sodass die anderen Abschnitte ihre Zusammenfassungen und Daten behalten und eine Position nach unten rücken. Die Zusammenfassungen, die die Stelle abgedeckt haben, veralten (die Antwort sagt, welche). Am Ende des Zweigs ist es dasselbe wie `/create-part`. |
| `/branch-part <part>` | Kopiert einen Abschnitt (und seine Zusammenfassung) direkt daneben, ein neuer Swipe, der einen Zweig beginnt, und macht die Kopie zum aktiven Ende. |
| `/delete-part <part>` | Löscht einen Abschnitt und seine Zusammenfassung; die Abschnitte, die ihm folgten, bleiben erhalten. Fragt vorher nach. |
| `/switch-branch <part>` | Macht den Zweig durch einen Abschnitt zum aktiven. |
| `/set-summary <part> <text>` | Ersetzt den Text der Zusammenfassung eines Abschnitts. |
| `/remove-summary <part> [unwind]` | Entfernt die Zusammenfassung eines Abschnitts (`unwind` bringt zurück, was eine Meta-Zusammenfassung ersetzt hat). Fragt vorher nach. |
| `/revalidate-summaries [part]` | Erklärt, dass die veralteten Zusammenfassungen die Geschichte weiterhin beschreiben (alle des aktiven Zweigs oder nur die dieses Abschnitts). Nutze es nur, wenn du es geprüft hast. |
| `/regenerate-summary <part>` | Lässt das Modell die Zusammenfassung eines Abschnitts neu erstellen. Langsam, kostet Tokens. |
| `/create-meta-summary <from> <to>` | Lässt das Modell die Zusammenfassungen vom Abschnitt `from` (dem neuesten) zurück bis `to` zu einer einzigen zusammenführen. Langsam, kostet Tokens. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | Lässt das Modell den nächsten Abschnitt schreiben, wie die Schaltfläche **New turn**. Langsam, kostet Tokens; pro Buch läuft jeweils eine Generierung, die anderen warten. `profile` nennt eines der Modellprofile eines Agenten. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | Lässt das Modell eine andere Version des letzten Abschnitts eines Zweigs schreiben. Was du weglässt, wird aus dem Abschnitt übernommen. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | Lässt das Modell den letzten Abschnitt eines Zweigs neu schreiben und ersetzt dessen Text. Fragt vorher nach. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | Lässt das Modell einen beliebigen Abschnitt nach deinen Anweisungen neu schreiben (siehe [Einen Abschnitt überarbeiten](../books/story-editor.md#redrafting-a-part)) und ersetzt dessen Text. `prompt` ist ein Redraft-Prompt, der anstelle des Prompts des Buchs verwendet wird, `profile` ein Modellprofil eines Agenten, `apply` `false` gibt nur den Text zurück. `DESTRUCTIVE`; fragt vorher nach. Langsam, kostet Tokens. |
| `/impersonate [instructions] [outline] [prompt]` | Lässt das Modell die Anweisungen des nächsten Turns an deiner Stelle entwerfen (siehe [Die Anweisungen entwerfen](../books/story-editor.md#drafting-the-instructions)) und gibt den Text zurück; nichts wird geändert. `instructions` ist, worum es in dem Abschnitt gehen soll (leer setzt die Geschichte dort fort, wohin sie führt), `outline` ein Plan der Geschichte für das Modell, `prompt` ein Impersonate-Prompt, der anstelle des Prompts des Buchs verwendet wird. Nur für dich in der Befehlsleiste: Einem [Agenten](../agents.md) wird er nicht angeboten. Langsam, kostet Tokens. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | Ändert die beschreibenden Einstellungen des Buchs; nur die Werte, die du angibst. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | Ersetzt die Prompt-Vorlagen des Buchs. Jede wird zuerst geprüft. `DESTRUCTIVE`: Eine fehlerhafte Vorlage verdirbt jede spätere Generierung. |
| `/set-book-tags [add] [remove]` | Fügt Tags des Buchs hinzu und entfernt sie (durch Kommas getrennt). |
| `/set-book-history-limit [maxVersions]` | Legt fest, wie viele Versionen eines Abschnitts der [Verlauf](../books/version-history.md#how-many-versions-are-kept) des Buchs aufbewahrt (`0` bewahrt ab jetzt keine auf); ohne Zahl setzt das Buch keine Grenze. Die Grenzen der Ordner, des Benutzers und des Administrators gelten weiterhin. Löscht keine Version. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | Fügt einem Lorebook einen Eintrag hinzu (der Root, wenn keines angegeben ist; ein Buch ohne Lorebook bekommt eines, benannt wie das Buch). `keys` ist eine Liste von Schlüsselwörtern, durch Kommas getrennt; `filteringMode` ist `KEYWORDS_OR` (Standard), `KEYWORDS_AND`, `TEXT` oder `REGEX`. Ein Problem der Vorlage oder des regulären Ausdrucks wird gespeichert und gemeldet. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | Ändert die Felder, die du angibst. |
| `/delete-lore-entry <entry>` | Löscht einen Eintrag. Fragt vorher nach. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | Setzt den Text (und die Bewertung) eines [Abschnitts](../lorebooks/entries.md#sections) des Eintrags, ein neuer Abschnitt, wenn es keinen mit diesem Namen gibt (bei `position`, ab 1 gezählt; ohne Angabe am Ende). |
| `/rename-lore-section <entry> <section> <name>` | Benennt einen Abschnitt um. |
| `/delete-lore-section <entry> <section>` | Löscht einen Abschnitt. Fragt vorher nach. |
| `/move-lore-entry <entry> <lorebook>` | Verschiebt einen Eintrag in ein anderes Lorebook des Buchs. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | Ändert die Tags und negativen Tags eines Eintrags (durch Kommas getrennt). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | Ändert, wann ein Eintrag verwendet wird: `preventRecursion`, `recursionOnly` und `activationSummaries` (`true` / `false`), `activationContext` (`INSTRUCTIONS` oder `INCLUDE_PARTS`) mit `activationParts`, den Bereich der Abschnitte `fromMessage` / `toMessage` (0 hebt eine Grenze auf) und die Vorlage `condition` (ein leerer Text entfernt sie). Ein Wert, der als leerer Text angegeben wird, bleibt unverändert (außer `condition`). |
| `/create-lorebook <name> [parent]` | Erstellt ein Lorebook, das ein Unterbuch von `parent` ist (der Root, wenn keines angegeben ist; ein Buch ohne Lorebook bekommt zuerst eines). |
| `/set-lorebook <lorebook> [name] [enabled]` | Benennt ein Lorebook um oder schaltet es ein oder aus. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | Ändert, welche Lorebooks ein Lorebook enthält; ein Lorebook kann sich nicht selbst enthalten. Bei einem [Agenten](../agents.md) holt `/add-subbook` außerdem ein Lorebook zurück, das er früher gelöscht oder aus seinem übergeordneten Lorebook herausgenommen hat (es wird mit dem Handle benannt, das es hatte), samt seinen Einträgen. |
| `/delete-lorebook <lorebook>` | Löscht ein Lorebook samt seinen Einträgen (nicht den Root). Fragt vorher nach. |
| `/copy-lore-entry <entry> [lorebook] [name]` | Erstellt eine Kopie eines Eintrags mit seinen Feldern, Tags und den Daten der Erweiterungen, in `lorebook` (dem Lorebook des Eintrags, wenn keines angegeben ist) und benannt `name` (derselbe Name, wenn keiner angegeben ist). |
| `/merge-lore-entries <entry> <from> [payload]` | Führt den Eintrag `from` in `entry` zusammen und löscht `from`: `entry` behält seinen Namen und seine Einstellungen und bekommt die Schlüssel und Tags von beiden, und den Text `payload` (wenn keiner angegeben ist, die beiden Texte hintereinander). Die Abschnitte werden nach Namen zusammengeführt: Ein Abschnitt von `from`, der `entry` fehlt, wird hinzugefügt, der Text eines Abschnitts, den beide haben, wird verbunden (oder `payload`, beim Abschnitt *Unnamed*). Fragt vorher nach. |
| `/copy-lorebook <lorebook> [name] [parent]` | Erstellt ein neues Lorebook mit einer Kopie jedes Eintrags von `lorebook`, als Unterbuch von `parent` (der Root, wenn keines angegeben ist). Die Unterbücher des Originals werden zu Unterbüchern der Kopie, sie werden nicht kopiert. |
| `/merge-lorebooks <lorebook> <from>` | Verschiebt jeden Eintrag und jedes Unterbuch von `from` nach `lorebook` und löscht `from` (nicht den Root). Die Einträge bleiben, wie sie sind; führe die Duplikate mit `/merge-lore-entries` zusammen. Fragt vorher nach. |
<a id="annotations"></a>

### Anmerkungen

Die Befehle, die [Anmerkungen](../books/annotations.md) lesen (`/list-annotations`, `/get-annotation`), antworten wie die anderen Lesebefehle in JSON;
eine Anmerkung wird über ihr **Handle** angegeben, ein Teil bei den Befehlen, die etwas ändern, über sein Handle. Diese Befehle ändern nur die Notizen,
nie die Geschichte, deshalb fragt nur das Löschen vorher nach. Ein Agent kann sie alle nutzen; seine Notizen gelangen in dein Buch, wenn du [das Ergebnis prüfst](../books/annotations.md#annotations-and-agents).

| Befehl | Was er macht |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | Fügt einem Teil eine Notiz hinzu. `quote` sind die Worte der Passage, aus dem Teil kopiert: Die Notiz sitzt an dieser Passage und folgt ihr, wenn der Text bearbeitet wird. Ohne Zitat oder mit einem Zitat, das nicht im Text steht, bezieht sich die Notiz auf den ganzen Teil (die Antwort sagt das). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | Ändert die Notiz, den Typ oder ob das Modell die Notiz bekommt; ein leerer Text oder Typ bleibt unverändert. |
| `/resolve-annotation <annotation> [status]` | Setzt den Status: `resolved` (Standard), `dismissed` oder `open`. |
| `/reattach-annotation <annotation> [quote]` | Verschiebt eine Notiz an die Passage, die das Zitat in ihrem Teil findet; ohne Zitat bezieht sich die Notiz auf den ganzen Teil. |
| `/delete-annotation <annotation>` | Löscht eine Notiz (sie lässt sich aus dem Papierkorb wiederherstellen). Fragt vorher nach. |
| `/scan-phrases [from to]` | Prüft die Teile des aktiven Zweigs auf die [Beobachtungsliste für Formulierungen](../books/annotations.md) des Buchs und fügt für jeden neuen Treffer eine Notiz hinzu (ohne Modell). Ohne Argumente der ganze Zweig; mit zwei Teilen die Teile von einem bis zum anderen. Antwortet, wie viele Notizen erstellt wurden. |
| `/generate-annotation <part> [profile]` | Lässt das Modell den Teil prüfen wie [Mit KI annotieren](../books/annotations.md#letting-a-model-annotate) und fügt alles, was es findet, als Notizen hinzu (Quelle *KI*; ein Zitat, das nicht im Text steht, ergibt eine Notiz zum ganzen Teil). Es wird nichts nachgefragt: Die Notizen sind die einzige Änderung, und sie können erledigt, bearbeitet oder gelöscht werden. Es prüft mit dem Modell des Buchs; ein Agent nutzt sein eigenes Modell, wenn *Das Buch mit dem Modell des Agenten schreiben* aktiviert ist (wie bei den Befehlen des Lore Generators), `profile` ist ein Modellprofil eines Agenten. Läuft allein, braucht Zeit, kostet Tokens. |

<a id="the-planner"></a>

### Der Planer

Die Befehle für den [Planer](../books/story-editor.md#the-planner-tab) des Buchs. Eine Szene wird über ihre **Nummer** in der Liste angegeben (ab 1, `/get-planned-scenes`
zeigt sie an); die Nummern ändern sich, wenn eine Szene verschoben oder gelöscht wird, lies die Liste deshalb nach einer Änderung erneut. Sie ändern nur den Planer, nie die Geschichte. Eine Szene hinzuzufügen,
zu verschieben und als erledigt zu markieren, wird nicht nachgefragt; den Text einer Szene zu ändern und eine zu löschen sind destruktiv (ein [Agent](../agents.md) wird wie bei anderen
destruktiven Befehlen gefragt).

| Befehl | Was er macht |
|---------|--------------|
| `/get-planned-scenes` | Die Szenen mit Nummer, Titel, Szenenumgebung, Erzählfigur, anwesenden Figuren, Anweisungen und der Angabe, ob sie erledigt sind. |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Fügt am Ende der Liste eine Szene hinzu. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Ändert den Titel und die angegebenen Details; was weggelassen wird, bleibt bestehen, ein leerer Text leert das Feld. |
| `/set-planned-scene-done <scene> [done]` | Markiert die Szene als geschrieben (`done` ist standardmäßig `true`) oder als nicht geschrieben. |
| `/move-planned-scene <scene> <to>` | Verschiebt die Szene an die Stelle `to` (1 ist die erste, bei einer zu großen Zahl die letzte Stelle). |
| `/delete-planned-scene <scene>` | Löscht die Szene. |

Die Befehle, bei denen das Modell schreibt oder prüft, brauchen Zeit: `/generate-annotation` und die beiden Zusammenfassungen zeigen das Fenster **Stopp**,
`/next`, `/swipe` und `/regenerate` laufen direkt in die Geschichte (siehe [Befehle, die Zeit brauchen](#commands-that-take-time)).

<a id="commands-that-come-with-extensions"></a>

## Befehle, die mit Erweiterungen kommen

Du siehst diese in der Liste, solange die Erweiterung geladen ist; jeder ist in der Dokumentation seiner Erweiterung beschrieben.

| Befehl | Erweiterung | Was er macht |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | Deine gespeicherten Generierungsprompts oder der Text eines Prompts. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | Generiert den Text eines Lore-Eintrags mit dem Lore des Lorebooks, verdichtet ihn (außer `compact` ist `false`) und gibt ihn zurück. Speichert nichts. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | Verdichtet einen generierten Text zu einem dichten Lore-Eintragstext und gibt ihn zurück. Speichert nichts. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | Die Kategorien erfundener Namen und Namen aus einer davon. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | Die Listen echter Namen und aus einer davon ausgewählte Namen. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | Die Typen echter Orte, eine Suche nach Name, Typ und Land, die Orte rund um einen Punkt und die Entfernung zweier Orte. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | Die Handlungsbögen und Kapitel der Gliederung. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | Einen Handlungsbogen hinzufügen, ändern, verschieben und löschen (`<arc>` ist seine Nummer). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | Dasselbe für die Kapitel eines Handlungsbogens. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Die Generatoren des Tabs Arcs. Sie geben das Ergebnis zurück und fügen es nur mit `save` der Gliederung hinzu. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | Die Figuren des Buchs und eine Figur mit ihrer Notiz und ihren Beziehungen. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | Eine Figur hinzufügen, ändern und löschen. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | Die Beziehungen zwischen Figuren. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | Die Seiten der Notizen des Buchs (nicht die, die vor Assistenten verborgen sind), eine davon mit Text und Links sowie eine Suche. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | Eine Seite hinzufügen, ergänzen, ändern, bearbeiten und löschen; `note-text` ist für das Makro {%{`{{command::note-text::Title}}`}%} gedacht. |

Die Befehle des Lore Generators, des Name generators, des Name providers und des Place providers lesen nur: Die generierenden geben Text zurück und
überlassen es dir oder dem Agenten, der sie aufgerufen hat, ihn in einen Eintrag zu übernehmen. Die Befehle des Arc Outline und des
Character Tracker ändern außerdem die Gliederung und die Figuren des geöffneten Buchs; nur ihre `delete`-Befehle sind destruktiv. Die Story Notes
ändern ebenfalls die Seiten des geöffneten Buchs; dort sind `update-note` und `edit-note` ebenfalls destruktiv, da sie vorhandenen Text ersetzen.

<a id="limits"></a>

## Einschränkungen

- Die Befehlszeile befindet sich im Story-Tab des Desktop-Layouts. Die [Telefonansicht](../phone.md) hat sie noch nicht.
- Ein Befehl läuft als du, in deiner Sitzung, und arbeitet mit dem Buch, das du geöffnet hast.
