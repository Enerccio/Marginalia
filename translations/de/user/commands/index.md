---
label: Befehle
order: 945
icon: terminal
---

# Befehle

Befehle sind kleine Aktionen, die du durch Eintippen ausführst, statt dich durch Menüs zu klicken: etwas in der Geschichte oder
in den Lorebooks nachschlagen, suchen und ersetzen, eine Sicherung anlegen. [Erweiterungen](../extensions/index.md) fügen eigene Befehle hinzu, zum
Beispiel um einen Lore-Eintrag zu erzeugen oder Namen zu erfinden. Mit denselben Befehlen arbeitet auch ein [Agent](../agents.md). Deshalb
tut ein Befehl genau eine klare Sache und sagt, was er tut: Du kannst es lesen, während du tippst.

Die **Befehlszeile** ist das Feld neben dem Menü unterhalb der Geschichte, im [Geschichten-Editor](../books/story-editor.md).

<a id="running-a-command"></a>

## Einen Befehl ausführen

1. Klicke in die Befehlszeile und tippe `/`. Die Liste zeigt alle Befehle, jeweils mit Namen und kurzer
   Beschreibung. Wenn du weitertippst, wird die Liste eingegrenzt: Der Filter berücksichtigt den Namen des Befehls, seinen Titel und seine Beschreibung.
2. Wähle den Befehl mit der Maus oder mit den Pfeiltasten und **Enter** aus. Ein Befehl, der nichts benötigt, wird sofort ausgeführt; bei
   einem, der Argumente erwartet, wird `/name ` in das Feld geschrieben, und du machst mit den Argumenten weiter.
![Die Liste der Befehle, geöffnet durch Eintippen eines Schrägstrichs](../../images/command-list.png)

3. Tippe die Argumente ein und drücke **Enter**, oder klicke auf die Wiedergabe-Schaltfläche neben dem Feld, um den Befehl auszuführen. Das Feld wird geleert,
   sobald der Befehl startet; ein Text, der kein Befehl ist, bleibt stehen, damit du ihn korrigieren kannst.

Text, der nicht mit `/` beginnt, ist kein Befehl, und es wird nichts ausgeführt. Wenn du neben das Feld klickst oder **Esc** drückst,
wird nie etwas ausgeführt, du kannst also keinen Befehl versehentlich starten.

<a id="the-help"></a>

## Die Hilfe

Während du tippst, öffnet sich über dem Feld ein kleines Fenster. Es verdeckt einen Teil der Geschichte, verschiebt aber nichts, und es schließt sich, wenn
du das Feld verlässt oder den Befehl ausführst. Es zeigt:

- was der Befehl tut,
- die Formen des Befehls (siehe [Formen](#forms-of-a-command)), die zu dem passen, was du bisher getippt hast, wobei das Argument, das du
  gerade tippst, hervorgehoben und beschrieben wird,
- was der Befehl zurückgibt,
- einen Hinweis, wenn du mehr Argumente getippt hast, als der Befehl annimmt, oder wenn es keinen Befehl mit diesem Namen gibt.

![Die Hilfe von /search-replace-lore-entries, während das zweite Argument getippt wird](../../images/command-help.png)

Solange du noch den Namen tippst, ist die Liste der Befehle die Hilfe.

<a id="arguments"></a>

## Argumente

Argumente werden durch Leerzeichen getrennt, und mehrere Leerzeichen hintereinander zählen wie eines. Um ein Leerzeichen *innerhalb* eines Arguments zu schreiben, hast du
drei Möglichkeiten:

| Du tippst                     | Der Befehl erhält                | Warum                                        |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | ein Argument, `two words`       | `\ ` (Backslash, Leerzeichen) ist ein Leerzeichen         |
| `/search-parts "two words"`  | ein Argument, `two words`       | doppelte Anführungszeichen halten alles darin zusammen |
| `/search-parts say\ "hi"`    | ein Argument, `say hi`          | Anführungszeichen können mitten in einem Argument beginnen |

Die anderen Sonderzeichen:

| Du tippst                      | Du erhältst                    |
|-------------------------------|----------------------------|
| `\\`                          | einen Backslash                |
| `\"`                          | ein doppeltes Anführungszeichen, mit oder ohne Anführungszeichen darum herum: `"say \"hi\""` ist `say "hi"` |
| `""`                          | ein leeres Argument          |

Ein Backslash vor irgendetwas anderem bleibt, wie er ist, `C:\books\story` wird also unverändert übergeben. Wenn du ein Anführungszeichen öffnest und
es nie schließt, gehört alles bis zum Zeilenende zu diesem Argument.

Argumente sind Text. Ein Befehl, der eine Zahl, ein Ja/Nein oder eine von wenigen Optionen erwartet, wandelt den Text selbst um; wenn der Text nicht
passt, wird der Befehl nicht ausgeführt, und eine Benachrichtigung weist darauf hin.

<a id="forms-of-a-command"></a>

## Formen eines Befehls

Ein Befehl kann unterschiedliche Argumente annehmen: `/list-parts` ohne alles und `/list-parts 2` mit einem Argument
sind zwei **Formen** desselben Befehls. Marginalia wählt die Form anhand der Anzahl der Argumente, die du getippt hast, und danach, wie sie
aussehen. Wenn keine Form passt, meldet eine Benachrichtigung, dass der Befehl diese Argumente nicht annimmt, und die Hilfe zeigt die
Formen, die es gibt.

<a id="the-result"></a>

## Das Ergebnis

Wenn ein Befehl etwas zurückgibt, wird es in einem Fenster über der Befehlszeile angezeigt. Schließe es mit dem Kreuz oder mit **Esc**,
oder mach einfach weiter: Es verschwindet, wenn du etwas Neues tippst oder einen anderen Befehl ausführst. Ein Befehl, der nichts zurückgibt, zeigt
kein Fenster.

![Das Ergebnis von /take-backup über der Befehlszeile](../../images/command-result.png)

Wenn ein Befehl fehlschlägt oder es keinen solchen Befehl gibt, erhältst du eine Benachrichtigung mit dem Grund.

<a id="commands-that-take-time"></a>

## Befehle, die Zeit brauchen

Die meisten Befehle antworten sofort. Ein Befehl, der Zeit braucht, zeigt ein Fenster mit einem animierten Balken und einer Schaltfläche **Stopp**. Das
Fenster steht an der Seite, und die Seite bleibt benutzbar; mit seinem ⌄ klappst du es in das
[Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs) ein, wo der Befehl zusammen mit dem, was das Modell schreibt, auf
all deinen Seiten aufgeführt ist. Unter dem Balken kann der Befehl angeben, was er gerade tut, und in kleinerer
Schrift die Einzelheiten des Schritts. **Stopp** bricht den Befehl ab; er sollte sofort zurückkehren. Die Befehle, die das Modell
eine Zusammenfassung oder Notizen schreiben lassen, wie `/generate-annotation`, sind von dieser Art.

`/next`, `/swipe` und `/regenerate`, in die Befehlsleiste der Geschichte getippt, haben kein solches Fenster: Der neue Teil strömt in die
Geschichte, wie wenn du den runden Knopf drückst, der runde Knopf stoppt ihn, und die Geschichte ist nur so gesperrt wie bei jeder Generierung (du kannst
weiter an der Lore, den anderen Teilen und den seitlichen Tabs arbeiten). Das Ergebnis des Befehls erscheint über der Leiste, wenn der Teil fertig ist. Bis
dahin lehnt die Leiste einen zweiten dieser Befehle ab (du behältst den Text und kannst ihn später ausführen); andere Befehle funktionieren.

![Das Fenster eines laufenden Befehls](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## Befehle, die Daten ändern

Jeder Befehl sagt, was er mit den bereits vorhandenen Daten macht, und die Befehlsleiste zeigt dies als kleines Etikett neben
dem Befehl, in der Liste und in der Hilfe:

- **Destruktiv** (rot) - der Befehl ändert oder entfernt vorhandene Daten, wie die Befehle zum Suchen und Ersetzen, die
  das Buch umschreiben. Zeige mit der Maus auf das Etikett, um die Erklärung zu sehen.
- **Nicht destruktiv** (grün) - der Befehl liest nur Daten oder fügt neue Daten hinzu, wie `/take-backup`, das eine Sicherung hinzufügt und
  sonst nichts ändert.

Das Etikett ist eine Information für dich; es hält den Befehl nicht auf, wenn du ihn ausführst. Ein [Agent](../agents.md) richtet sich danach: Er
bekommt einen destruktiven Befehl nicht, oder er muss dich vorher fragen, oder er führt ihn aus, je nachdem, was für diesen Agenten eingestellt ist. Ein Befehl, der von sich aus um
Bestätigung bittet, ist unten beschrieben.

<a id="commands-that-ask-first"></a>

## Befehle, die vorher fragen

Ein Befehl, der viel ändert, kann vorher nachfragen. Die Befehle zum Suchen und Ersetzen haben keine Vorschau. Deshalb zeigen sie nach der
Suche, wie viele Treffer sie in wie vielen Elementen gefunden haben und was wodurch ersetzt würde, und nur **Ja**
ändert das Buch; **Nein** lässt alles, wie es war. Die Frage bleibt stehen, bis du sie beantwortest.

![Die Rückfrage von /search-replace-parts](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Befehle, die Marginalia mitbringt

| Befehl                               | Was er tut                                                                         |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | Suchen und Ersetzen in der Geschichte des geöffneten Buchs, wie das Fenster **Suchen und Ersetzen** im Story-Tab. Die Optionen sind `true`/`false`, in dieser Reihenfolge, und jede, die du weglässt, hat die Voreinstellung dieses Fensters ([regex](../regular-expressions.md) nein, Groß-/Kleinschreibung beachten ja, Zusammenfassungen ja, alle Zweige nein, neu validieren ja); um eine zu setzen, gib auch die davor an. `maxHits` verweigert ein Ersetzen, das mehr Treffer findet als diese Zahl, und bei `dryRun` `true` wird nichts geändert: Die Antwort zählt die Treffer und zeigt einige, so sieht ein Agent nach, bevor er ersetzt. Es gibt keine Vorschau: Nach der Suche wirst du gefragt, ob die gefundene Anzahl an Treffern ersetzt werden soll, und nur **Ja** ändert das Buch. Das Ersetzen kann nicht angehalten werden. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | Dasselbe für die Einträge (Name, Text und Kommentar) des Lorebooks des geöffneten Buchs. |
| `/take-backup`                       | Erstellt eine Sicherung des geöffneten Buchs; sie erscheint im Tab **Sicherungen** des Buchs. Meldet, dass kein Buch geöffnet ist, wenn keines offen ist. |
| `/get-book-info` | Name, Einstellungen, Modell, Summen (Teile, Wörter, Token) und Tags des geöffneten Buchs. |
| `/list-parts [branch] [offset] [limit]` | Die Teile eines Zweigs: Handle, Position, Größe, Swipes, Stand der Zusammenfassung und eine kurze Vorschau. |
| `/get-part <part> [branch] [offset] [length] [field]` | Der Text eines Teils in Abschnitten (oder sein `instructions`, `scene`, `pov`, `present` oder `reasoning`) und woraus er entstanden ist. |
| `/list-swipes <part> [branch]` | Die Alternativen (Swipes) eines Teils, mit der Nummer des Zweigs, der die jeweilige zeigt. |
| `/list-branches [offset] [limit]` | Die Zweige des Buchs, nummeriert, mit der Stelle, an der sich jeder von den anderen trennt. |
| `/get-part-metrics <part> [branch]` | Token, Zeiten, Modell und Protokoll eines Teils. |
| `/show-prompt <part> [branch] [offset] [length]` | Der Prompt, aus dem ein generierter Teil entstanden ist, so wie er gespeichert wurde. |
| `/search-parts <query> [limit]` | Volltextsuche in den Teilen aller Zweige, mit Textausschnitten. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | Wie oft und wo Namen oder Wörter vorkommen (Voreinstellungen: kein Regex, Groß-/Kleinschreibung egal, nur Teile, aktiver Zweig). |
| `/compare-parts <a> <b> [branchA] [branchB]` | Die Sätze, die sich zwischen zwei Teilen unterscheiden; `0` als `b` vergleicht Teil `a` mit dem Text, den das Modell zuerst erzeugt hat. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | Token (mit dem Tokenizer des Modells des Buchs), Wörter und Zeichen eines Textes, oder eines Teils, wenn der Text sein Handle ist. |
| `/list-summaries [branch]` | Die Zusammenfassungen eines Zweigs, die Teile, die sie abdecken, und ob sie noch gültig sind. |
| `/get-summary <part> [branch]` | Die Zusammenfassung eines Teils. |
| `/check-summaries [branch]` | Die veralteten Zusammenfassungen und die bearbeiteten Teile, durch die sie veraltet sind. |
| `/get-template-variables <scope> [part] [branch]` | Die Vorlagenvariablen des Buchs (`global`) oder eines Teils (`part`). |
| `/list-lorebooks` | Die Lorebooks des geöffneten Buchs (das Stammbuch und seine Unterbücher) mit ihren Nummern, der Anzahl der Einträge, Tags und Unterbüchern. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | Die Einträge eines Lorebooks mit ihren Einstellungen und einer Vorschau; der Filter behält die Einträge, deren Name oder Tag ihn enthält. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | Ein Eintrag: Einstellungen, Schlüssel, Aktivierung (Rekursion, Kontext, Bereich von Teilen, Bedingung), Tags, Kommentar, seine Inhaltseinstufung, seine Abschnitte (Name, Einstufung, Länge) und sein Text in Stücken. |
| `/search-lore <query> [regex] [limit]` | Die Einträge aller Lorebooks des Buchs, deren Name, Text oder Kommentar die Suchanfrage enthalten, mit Textausschnitten. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | Welche Einträge eine Generierung für einen Text oder für einen Zug wie den, der einen Teil erzeugt hat, verwenden würde, und warum (kein Filter, Filter gefunden – im Text oder im Inhalt eines anderen Eintrags, wenn das Lorebook eine [Scan-Tiefe](../lorebooks/entries.md#entries-brought-in-by-other-entries) hat – oder nicht verwendet, weil er ausgeschaltet ist, ein Tag des Buchs entscheidet oder der Filter nicht im Text vorkommt), mit dem Lore-Text und seinen Token. Der Text kann das Handle eines Teils sein. |
| `/list-annotations [status [part [offset [limit]]]]` | Die [Anmerkungen](../books/annotations.md) des Buchs oder eines Teils: die offenen, sofern `status` nicht `resolved`, `dismissed`, `orphaned` oder `all` angibt. |
| `/get-annotation <annotation>` | Eine Anmerkung vollständig, mit dem Text rund um ihre Textstelle. |
| `/get-book-statistics [range] [side]` | Was Tag für Tag am geöffneten Buch getan wurde (Token, Wörter, Teile, Bearbeitungen, Zeit, Größe): siehe [Schreibstatistik](../books/statistics.md#commands). |
| `/get-statistics [range] [by] [side]` | Dasselbe für alle deine Bücher, nach Tag oder nach Buch. Braucht kein geöffnetes Buch. |

<a id="reading-the-story"></a>

### Die Geschichte lesen

Die oben stehenden Befehle, die das Buch lesen (`/get-book-info` bis `/get-template-variables`), ändern nichts; sie antworten in JSON-Text,
sodass auch ein Agent sie verwenden kann. Jede Zeile einer Antwort hat ein **`handle`**: die Kennung des Teils (oder Lorebooks oder Eintrags), die
sich nicht ändert, wenn Teile hinzugefügt, verschoben oder gelöscht werden. Ein Teil wird durch sein Handle angegeben oder durch seine **Position** in einem Zweig, wobei der erste
Teil der Geschichte `1` ist; ein Zweig durch das Handle eines seiner Teile oder durch seine **Nummer** aus `/list-branches` (die Nummern folgen
der Entstehung der Enden der Zweige, sie ändern sich also, wenn ein Zweig hinzugefügt oder gelöscht wird). Positionen und Nummern lassen sich leichter tippen,
Handles sollte ein Agent verwenden, und die Befehle, die die Geschichte ändern, nehmen nur Handles an. Ohne Angabe eines Zweigs arbeiten die Befehle mit
dem aktiven Zweig. Listen werden mit `offset` und `limit` seitenweise ausgegeben, lange Texte werden in Stücke geschnitten (`offset`, `length`), und die Antwort nennt
die Gesamtlänge. Wie bei den anderen Befehlen sind die Optionen positionsabhängig: Um eine zu setzen, gib auch die davor an.

Die Befehle, die die Lorebooks lesen (`/list-lorebooks` bis `/preview-lore-activation`), funktionieren genauso und erreichen nur die Lorebooks des geöffneten
Buchs: das Stamm-Lorebook und seine Unterbücher. Ein Lorebook wird durch sein **Handle** oder seine **Nummer** aus `/list-lorebooks` angegeben (das Stammbuch ist `1`), ein Eintrag durch sein
**Handle** oder seine **Nummer im Lorebook**, in der Reihenfolge des Lorebooks (der erste Eintrag ist `1`); die Nummern ändern sich, wenn Einträge oder Unterbücher
hinzugefügt oder entfernt werden. Ohne Angabe eines Lorebooks wird das Stamm-Lorebook verwendet.
<a id="changing-the-story-and-the-lore"></a>

### Die Geschichte und die Lore ändern

Diese Befehle ändern das geöffnete Buch (oder die Arbeitskopie eines Agenten, denn dort landen dessen Änderungen). Ein Teil, ein Lorebook oder ein Eintrag wird immer über sein **Handle** angegeben, nie über eine Position oder eine Nummer: Diese verschieben sich, wenn etwas hinzugefügt oder gelöscht wird, und eine Position, die beim Lesen noch stimmte, kann beim Schreiben schon zu einem anderen Teil gehören. Die Optionen werden wie bisher nach ihrer Position angegeben. Ein Befehl, der Text oder Daten entfernt, ist `DESTRUCTIVE` und bittet dich um Bestätigung (bei einem Agenten greift stattdessen sein Modus für destruktive Aktionen); Hinzufügen und Ändern sind es nicht. Eine Bearbeitung der Geschichte kann dazu führen, dass Zusammenfassungen veraltet sind (eine Zusammenfassung trägt den Hash der Geschichte, die sie beschreibt): Die Antwort listet sie auf und sagt, was zu tun ist: `/revalidate-summaries`, wenn sie noch stimmen, `/regenerate-summary`, wenn nicht.

| Befehl | Was er tut |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | Ersetzt im Text eines Teils `old` durch `new`; `old` muss genau einmal gefunden werden, sonst ändert sich nichts und die Fehlermeldung sagt, wie oft es gefunden wurde. `field` bearbeitet stattdessen die `instructions`-, `scene`-, `pov`- oder `present`-Zeichen des Zugs. |
| `/replace-part-text <part> <text> [field]` | Ersetzt den gesamten Text eines Teils. Fragt vorher nach. |
| `/append-to-part <part> <text> [separator]` | Hängt Text an das Ende eines Teils an, nach einer Leerzeile, sofern `separator` nichts anderes festlegt. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | Ändert, woraus ein Teil erzeugt wurde und was eine neue Generierung davon wiederverwendet; ein leerer Text leert ein Feld, ein weggelassenes Feld bleibt erhalten. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | Schreibt einen neuen Teil nach dem letzten Teil des aktiven Zweigs oder nach `parent` (ein neuer Zweig); er wird zum Ende des aktiven Zweigs. |
| `/insert-part <text> <part> [before]` | Fügt einen neuen Teil direkt nach `part` in die Geschichte ein (oder direkt davor, wenn `before` den Wert `true` hat). Alles, was auf diese Stelle folgte, einschließlich aller Zweige, folgt nun auf den neuen Teil; nichts wird gelöscht oder neu erzeugt, daher behalten die anderen Teile ihre Zusammenfassungen und Daten und rücken eine Position nach unten. Die Zusammenfassungen, die diese Stelle abdeckten, werden veraltet (die Antwort sagt, welche). Am Ende des Zweigs entspricht das `/create-part`. |
| `/branch-part <part>` | Kopiert einen Teil (und seine Zusammenfassung) neben ihn, als neuen Swipe, der einen Zweig beginnt, und macht die Kopie zum aktiven Ende. |
| `/delete-part <part>` | Löscht einen Teil und seine Zusammenfassung; die darauf folgenden Teile bleiben erhalten. Fragt vorher nach. |
| `/switch-branch <part>` | Macht den Zweig, der durch einen Teil verläuft, zum aktiven. |
| `/set-summary <part> <text>` | Ersetzt den Text der Zusammenfassung an einem Teil. |
| `/remove-summary <part> [unwind]` | Entfernt die Zusammenfassung eines Teils (`unwind` stellt wieder her, was eine Meta-Zusammenfassung ersetzt hat). Fragt vorher nach. |
| `/revalidate-summaries [part]` | Erklärt, dass die veralteten Zusammenfassungen die Geschichte noch immer richtig beschreiben (alle des aktiven Zweigs oder nur die jenes Teils). Verwende dies nur, wenn du es geprüft hast. |
| `/regenerate-summary <part>` | Lässt das Modell die Zusammenfassung an einem Teil neu erstellen. Langsam, kostet Tokens. |
| `/create-meta-summary <from> <to>` | Lässt das Modell die Zusammenfassungen vom Teil `from` (die neueste) zurück bis `to` zu einer zusammenführen. Langsam, kostet Tokens. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | Lässt das Modell den nächsten Teil schreiben, wie die Schaltfläche **New turn**. Langsam, kostet Tokens; pro Buch läuft immer nur eine Generierung, die anderen warten. `profile` nennt eines der Modellprofile eines Agenten. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | Lässt das Modell eine weitere Version des letzten Teils eines Zweigs schreiben. Was du weglässt, wird aus dem Teil übernommen. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | Lässt das Modell den letzten Teil eines Zweigs neu schreiben und ersetzt dabei seinen Text. Fragt vorher nach. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | Lässt das Modell einen beliebigen Teil nach deinen Anweisungen neu schreiben (siehe [Einen Teil überarbeiten](../books/story-editor.md#redrafting-a-part)) und ersetzt seinen Text. `prompt` ist ein Überarbeitungs-Prompt, der anstelle desjenigen des Buchs verwendet wird, `profile` ein Modellprofil eines Agenten, `apply` `false` gibt nur den Text zurück. `DESTRUCTIVE`; fragt vorher nach. Langsam, kostet Tokens. |
| `/impersonate [instructions] [outline] [prompt]` | Lässt das Modell an deiner Stelle die Anweisungen für den nächsten Zug entwerfen (siehe [Die Anweisungen entwerfen](../books/story-editor.md#drafting-the-instructions)) und gibt den Text zurück; nichts wird geändert. `instructions` gibt an, wovon der Teil handeln soll (leer führt die Geschichte dorthin fort, wohin sie führt), `outline` ist ein Plan der Geschichte für das Modell, `prompt` ein Impersonate-Prompt, der anstelle desjenigen des Buchs verwendet wird. Nur für dich in der Befehlsleiste: Einem [Agenten](../agents.md) wird er nicht angeboten. Langsam, kostet Tokens. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | Ändert die beschreibenden Einstellungen des Buchs; nur die Werte, die du angibst. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | Ersetzt die Prompt-Vorlagen des Buchs. Jede wird vorher geprüft. `DESTRUCTIVE`: Eine fehlerhafte Vorlage verdirbt jede spätere Generierung. |
| `/set-book-tags [add] [remove]` | Fügt Tags des Buchs hinzu und entfernt sie (durch Kommas getrennt). |
| `/set-book-history-limit [maxVersions]` | Legt fest, wie viele Versionen eines Teils der [Verlauf](../books/version-history.md#how-many-versions-are-kept) des Buchs aufbewahrt (`0` bewahrt von nun an keine auf); ohne Zahl setzt das Buch keine Grenze. Die Grenzen der Ordner, des Benutzers und des Administrators gelten weiterhin. Löscht keine Version. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | Fügt einem Lorebook einen Eintrag hinzu (der Wurzel, wenn keines angegeben ist; ein Buch ohne Lorebook erhält eines, das wie das Buch heißt). `keys` ist eine durch Kommas getrennte Liste von Schlüsselwörtern; `filteringMode` ist `KEYWORDS_OR` (Standard), `KEYWORDS_AND`, `TEXT` oder `REGEX`. Ein Problem in der Vorlage oder im regulären Ausdruck wird gespeichert und gemeldet. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | Ändert die Felder, die du angibst. |
| `/delete-lore-entry <entry>` | Löscht einen Eintrag. Fragt vorher nach. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | Legt den Text (und die Einstufung) eines [Abschnitts](../lorebooks/entries.md#sections) des Eintrags fest, bzw. eines neuen Abschnitts, wenn es keinen mit diesem Namen gibt (an der Position `position`, ab 1 gezählt; ohne Angabe am Ende). |
| `/rename-lore-section <entry> <section> <name>` | Benennt einen Abschnitt um. |
| `/delete-lore-section <entry> <section>` | Löscht einen Abschnitt. Fragt vorher nach. |
| `/move-lore-entry <entry> <lorebook>` | Verschiebt einen Eintrag in ein anderes Lorebook des Buchs. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | Ändert die Tags und die negativen Tags eines Eintrags (durch Kommas getrennt). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | Ändert, wann ein Eintrag verwendet wird: `preventRecursion`, `recursionOnly` und `activationSummaries` (`true` / `false`), `activationContext` (`INSTRUCTIONS` oder `INCLUDE_PARTS`) mit `activationParts`, den Bereich der Teile `fromMessage` / `toMessage` (0 hebt eine Grenze auf) und die Vorlage `condition` (ein leerer Text entfernt sie). Ein als leerer Text angegebener Wert bleibt unverändert (außer `condition`). |
| `/create-lorebook <name> [parent]` | Erstellt ein Lorebook, das ein Unterbuch von `parent` ist (der Wurzel, wenn keines angegeben ist; ein Buch ohne Lorebook erhält zuerst eines). |
| `/set-lorebook <lorebook> [name] [enabled]` | Benennt ein Lorebook um oder schaltet es ein oder aus. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | Ändert, welche Lorebooks ein Lorebook enthält; ein Lorebook kann sich nicht selbst enthalten. Bei einem [Agenten](../agents.md) holt `/add-subbook` auch ein Lorebook zurück, das er zuvor gelöscht oder aus seinem übergeordneten Lorebook herausgenommen hat (er nennt es mit dem Handle, das es hatte), samt seinen Einträgen. |
| `/delete-lorebook <lorebook>` | Löscht ein Lorebook mit seinen Einträgen (nicht die Wurzel). Fragt vorher nach. |
| `/copy-lore-entry <entry> [lorebook] [name]` | Erstellt eine Kopie eines Eintrags mit seinen Feldern, Tags und den Daten von Erweiterungen, in `lorebook` (dem Lorebook des Eintrags, wenn keines angegeben ist) und mit dem Namen `name` (demselben Namen, wenn keiner angegeben ist). |
| `/merge-lore-entries <entry> <from> [payload]` | Führt den Eintrag `from` in `entry` zusammen und löscht `from`: `entry` behält seinen Namen und seine Einstellungen und erhält die Schlüssel und Tags beider sowie den Text `payload` (wenn keiner angegeben ist, die beiden Texte nacheinander). Die Abschnitte werden nach Namen zusammengeführt: Ein Abschnitt von `from`, der `entry` fehlt, wird hinzugefügt, der Text eines Abschnitts, den beide haben, wird verbunden (oder `payload`, beim Abschnitt *Unnamed*). Fragt vorher nach. |
| `/copy-lorebook <lorebook> [name] [parent]` | Erstellt ein neues Lorebook mit einer Kopie jedes Eintrags von `lorebook`, als Unterbuch von `parent` (der Wurzel, wenn keines angegeben ist). Die Unterbücher des Originals werden zu Unterbüchern der Kopie, sie werden nicht kopiert. |
| `/merge-lorebooks <lorebook> <from>` | Verschiebt jeden Eintrag und jedes Unterbuch von `from` in `lorebook` und löscht `from` (nicht die Wurzel). Die Einträge bleiben, wie sie sind; führe die Duplikate mit `/merge-lore-entries` zusammen. Fragt vorher nach. |
<a id="annotations"></a>

### Anmerkungen

Die Befehle, die [Anmerkungen](../books/annotations.md) lesen (`/list-annotations`, `/get-annotation`), antworten wie die anderen Lesebefehle in JSON.
Eine Anmerkung wird über ihr **Handle** angegeben, ein Teil bei den Befehlen, die etwas ändern, über sein Handle. Diese Befehle ändern nur die Notizen,
nie die Geschichte, daher fragt nur das Löschen vorher nach. Ein Agent kann sie alle verwenden; seine Notizen gelangen in dein Buch, wenn du [das Ergebnis prüfst](../books/annotations.md#annotations-and-agents).

| Befehl | Was er tut |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | Fügt einem Teil eine Notiz hinzu. `quote` sind die Worte der Passage, aus dem Teil kopiert: Die Notiz sitzt an dieser Passage und wandert mit ihr, wenn der Text bearbeitet wird. Ohne Zitat oder mit einem, das nicht im Text steht, gilt die Notiz für den ganzen Teil (die Antwort sagt das). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | Ändert die Notiz, den Typ oder ob das Modell die Notiz bekommt; ein leerer Text oder Typ bleibt, wie er ist. |
| `/resolve-annotation <annotation> [status]` | Setzt den Status: `resolved` (Standard), `dismissed` oder `open`. |
| `/reattach-annotation <annotation> [quote]` | Verschiebt eine Notiz zu der Passage, die das Zitat in ihrem Teil findet; ohne Zitat gilt die Notiz für den ganzen Teil. |
| `/delete-annotation <annotation>` | Löscht eine Notiz (sie kann aus dem Papierkorb wiederhergestellt werden). Fragt vorher nach. |
| `/scan-phrases [from to]` | Prüft die Teile des aktiven Zweigs anhand der [Liste beobachteter Formulierungen](../books/annotations.md) des Buchs und fügt für jeden neuen Treffer eine Notiz hinzu (ohne Modell). Ohne Argumente den ganzen Zweig; mit zwei Teilen die Teile vom einen bis zum anderen. Antwortet, wie viele Notizen erstellt wurden. |
| `/generate-annotation <part> [profile]` | Lässt das Modell den Teil wie bei [Mit KI annotieren](../books/annotations.md#letting-a-model-annotate) prüfen und fügt alles, was es findet, als Notizen hinzu (Quelle *KI*; ein Zitat, das nicht im Text steht, ergibt eine Notiz zum ganzen Teil). Es wird nicht nachgefragt: Die Notizen sind die einzige Änderung, und sie können erledigt, bearbeitet oder gelöscht werden. Es prüft mit dem Modell des Buchs; ein Agent verwendet sein eigenes Modell, wenn *Das Buch mit dem Modell des Agenten schreiben* eingeschaltet ist (wie bei den Befehlen des Lore Generator), `profile` ist ein Modellprofil eines Agenten. Läuft allein, braucht Zeit, kostet Tokens. |

<a id="the-planner"></a>

### Der Planer

Die Befehle für den [Planer](../books/story-editor.md#the-planner-tab) des Buchs. Eine Szene wird über ihre **Nummer** in der Liste angegeben (ab 1, `/get-planned-scenes`
zeigt sie an); die Nummern ändern sich, wenn eine Szene verschoben oder gelöscht wird, also lies die Liste nach einer Änderung erneut. Sie ändern nur den Planer, nie die Geschichte. Für das Hinzufügen,
Verschieben und Als-erledigt-Markieren einer Szene wird nicht nachgefragt; das Ändern des Texts einer Szene und das Löschen einer Szene sind destruktiv (ein [Agent](../agents.md) wird wie bei anderen
destruktiven Befehlen gefragt).

| Befehl | Was er tut |
|---------|--------------|
| `/get-planned-scenes` | Die Szenen mit Nummer, Titel, Schauplatz, Perspektivfigur, anwesenden Figuren, Anweisungen und ob sie erledigt sind. |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Fügt am Ende der Liste eine Szene hinzu. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Ändert den Titel und die angegebenen Details; was weggelassen wird, bleibt, ein leerer Text leert es. |
| `/set-planned-scene-done <scene> [done]` | Markiert die Szene als geschrieben (`done` ist standardmäßig `true`) oder als nicht geschrieben. |
| `/move-planned-scene <scene> <to>` | Verschiebt die Szene an die Position `to` (1 ist die erste, die letzte Position, wenn die Zahl zu groß ist). |
| `/delete-planned-scene <scene>` | Löscht die Szene. |

Die Befehle, bei denen das Modell schreibt oder prüft, brauchen Zeit: `/generate-annotation` und die beiden Zusammenfassungen zeigen das **Stopp**-Fenster,
`/next`, `/swipe` und `/regenerate` streamen in die Geschichte (siehe [Befehle, die Zeit brauchen](#commands-that-take-time)).

<a id="commands-that-come-with-extensions"></a>

## Befehle, die mit Erweiterungen kommen

Du siehst sie in der Liste, solange die Erweiterung geladen ist; jede ist in der Dokumentation ihrer Erweiterung beschrieben.

| Befehl | Erweiterung | Was er tut |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | Deine gespeicherten Generierungs-Prompts oder den Text eines davon. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | Generiert den Text eines Lore-Eintrags mit der Lore des Lorebooks, verdichtet ihn (außer `compact` ist `false`) und gibt ihn zurück. Speichert nichts. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | Verdichtet einen generierten Text zu einem kompakten Lore-Eintragstext und gibt ihn zurück. Speichert nichts. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | Die Kategorien erfundener Namen und Namen aus einer davon. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | Die Listen echter Namen und aus einer davon ausgewählte Namen. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | Die Typen echter Orte, eine Suche nach Name, Typ und Land, die Orte rund um einen Punkt und die Entfernung zwischen zwei Orten. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | Die Handlungsbögen und Kapitel der Gliederung. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | Einen Handlungsbogen hinzufügen, ändern, verschieben und löschen (`<arc>` ist seine Nummer). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | Dasselbe für die Kapitel eines Handlungsbogens. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Die Generatoren des Tabs Arcs. Sie geben das Ergebnis zurück und fügen es nur mit `save` zur Gliederung hinzu. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | Die Figuren des Buchs und eine davon mit ihrer Notiz und ihren Beziehungen. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | Eine Figur hinzufügen, ändern und löschen. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | Die Beziehungen zwischen Figuren. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | Die Seiten der Notizen des Buchs (nicht die vor Assistenten verborgenen), eine mit Text und Links und eine Suche. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | Eine Seite hinzufügen, ergänzen, ändern, bearbeiten und löschen; `note-text` ist für das Makro {%{`{{command::note-text::Title}}`}%} gedacht. |

Die Befehle des Lore Generator, des Name generator, des Name provider und des Place provider lesen nur: Die generierenden geben Text zurück und
überlassen es dir oder dem Agenten, der sie aufgerufen hat, ihn in einen Eintrag zu übernehmen. Die Befehle von Arc Outline und
Character Tracker ändern auch die Gliederung und die Figuren des geöffneten Buchs; nur ihre `delete`-Befehle sind destruktiv. Die Story Notes
ändern ebenfalls die Seiten des geöffneten Buchs; dort sind auch `update-note` und `edit-note` destruktiv, da sie vorhandenen Text ersetzen.

<a id="limits"></a>

## Einschränkungen

- Die Befehlszeile befindet sich im Story-Tab des Desktop-Layouts. Die [Telefonansicht](../phone.md) hat sie noch nicht.
- Ein Befehl läuft als du, in deiner Sitzung, und arbeitet mit dem Buch, das du geöffnet hast.
