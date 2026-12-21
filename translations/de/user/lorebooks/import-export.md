---
label: Import & Export
order: 80
---

# Import & Export

<a id="exporting"></a>

## Exportieren

Wähle das Lorebook im Editor aus und klicke auf die Schaltfläche **Export** (Dateisymbol, *Lorebook exportieren*). Der Browser lädt
`<lorebook name>.json` herunter, mit:

- dem Lorebook und **allen seinen Unter-Lorebooks** (jede Ebene), mit ihren Namen, Beschreibungen, ihrem Aktivierungszustand und ihren Tags;
- jedem Eintrag mit Inhalt, Notiz, Reihenfolge, Filter, Einfügemodus, Tags und negativen Tags.

Nutze die Datei, um eine Kopie aufzubewahren, eine Welt mit anderen Benutzern zu teilen oder sie auf eine andere Installation umzuziehen. Die Daten, die
[Erweiterungen](../extensions/index.md) in einem Lorebook oder einem Eintrag speichern, stehen ebenfalls in der Datei und werden beim Import wiederhergestellt.
Die Eintragsversionen der Erweiterung [Lorebook VCS](../extensions/lorebook-vcs.md) gehören zu den alten Einträgen und erscheinen nicht
bei den Einträgen, die der Import anlegt; die Erweiterung hat dafür einen eigenen Export.

<a id="exporting-for-sillytavern"></a>

### Exportieren für SillyTavern

Die Schaltfläche **Export** öffnet ein Menü mit zwei Punkten: **Lorebook exportieren** (die oben beschriebene Datei) und **Nach SillyTavern exportieren**,
das das Lorebook als World-Info-Datei von SillyTavern herunterlädt, die SillyTavern importieren kann. Es ist die Umkehrung des
[Imports](#importing-sillytavern-world-info):

| Marginalia | SillyTavern |
|---|---|
| *Eintragsname* | Titel / Memo (`comment`) |
| *Inhalt*, *Reihenfolge*, *Aktiviert* | Inhalt, Reihenfolge, deaktiviert |
| Kein Filter | Konstanter Eintrag (🔵) |
| Filter *Text* | Ein primärer Schlüssel |
| *Schlüsselwörter (beliebiges)* | Ein primärer Schlüssel für jedes Schlüsselwort |
| *Schlüsselwörter (alle)* | Das erste Schlüsselwort ist der primäre Schlüssel, die übrigen sind sekundäre Schlüssel mit der Logik *AND ALL* |
| *Regex* | Ein Schlüssel in der Schreibweise `/pattern/flags` |
| *Im Lore-Block* | Position *before character definitions* |
| *Vor dem Benutzerprompt* | Position *at depth* 1 |
| Tags | Charakterfilter (nach Name); negative Tags nur, wenn der Eintrag keine Tags hat (*exclude*) |

Die **Unter-Lorebooks werden zusammengeführt**: Die Datei enthält zuerst die Einträge des Lorebooks und dann die seiner Unter-Lorebooks, da
SillyTavern keine Lorebooks innerhalb von Lorebooks kennt. Was in SillyTavern keine Entsprechung hat, wird weggelassen: die *Notiz* eines
Eintrags, negative Tags zusammen mit Tags sowie die Daten von Erweiterungen. SillyTavern sucht die Schlüssel im jüngsten Chatverlauf, siehe
[was anders funktioniert](#what-works-differently) für die andere Richtung.

!!! warning
Ein regulärer Ausdruck ist in der Java-Syntax geschrieben. SillyTavern verwendet JavaScript. Einfache Ausdrücke funktionieren also, aber
Java-spezifische Konstrukte (possessive Quantoren, `\p{...}`-Klassen) finden dort keine Treffer.
!!!

<a id="importing-a-marginalia-lorebook"></a>

## Ein Marginalia-Lorebook importieren

1. Klicke auf die Schaltfläche **Importieren** (Dateisymbol) und wähle **Marginalia-Lorebook importieren**.
2. Lade eine aus Marginalia exportierte Datei hoch.

Der Import legt immer **neue** Lorebooks an – das Lorebook und seine Unter-Lorebooks, mit derselben Struktur –, auch wenn
du bereits Lorebooks mit denselben Namen hast. Das importierte Lorebook wird im Editor ausgewählt. Tags werden anhand
ihres Namens deinen vorhandenen Tags zugeordnet oder neu angelegt.

Auch Dateien aus älteren Marginalia-Versionen (ein einzelnes Lorebook ohne Unter-Lorebooks) lassen sich importieren.

!!!
Lorebooks sind auch in [Buch-Backups](../books/backups.md) enthalten. Beim Wiederherstellen oder Klonen eines Backups können Lorebooks verknüpft werden,
die du bereits hast, anstatt Kopien anzulegen; siehe [Ein Backup wiederherstellen](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Ein Lorebook importieren, das ein anderer Benutzer teilt

**Von anderem Benutzer importieren** im Importmenü listet die Lorebooks, die andere Benutzer [teilen](lorebooks.md#sharing-a-lorebook), mit
Name, Autor und Beschreibung auf; öffne eine Zeile, um die Einträge zu lesen, und klicke auf **Importieren**, um eine private Kopie zu erhalten. Enthalten sind nur die Unter-Lorebooks,
die der Autor teilt. Anders als beim Import einer Datei muss nichts exportiert und verschickt werden: Der Autor setzt lediglich den Haken bei
**Mit anderen Benutzern teilen**.

<a id="importing-an-archive-of-text-files"></a>

## Ein Archiv mit Textdateien importieren

1. Klicke auf die Schaltfläche **Importieren** und wähle **Aus Archiv importieren**.
2. Lade eine `.zip`-Datei mit `.md`-Dateien (Markdown) hoch.
3. Prüfe die **Eintragsnamen** in der Tabelle, ändere sie bei Bedarf und klicke dann auf **Importieren**.

![Das Fenster zum Hochladen des Archivs](../../images/archive-lorebook-upload.png)

![Die Namen der Einträge vor dem Import](../../images/archive-entry-names.png)

Marginalia legt ein neues Lorebook an, das nach der Datei (ohne `.zip`) benannt ist, mit **einem Eintrag für jede `.md`-Datei**. Die
Dateien werden in der Reihenfolge ihrer Namen verarbeitet, wobei Zahlen in den Namen als Zahlen verglichen werden (`2.md` kommt vor
`10.md`), auch in Ordnern des Archivs; die Einträge erhalten in dieser Abfolge die *Reihenfolge* 1, 2, 3 ... Die gesamte Datei bildet den
*Inhalt*. Andere Dateien, Ordner, versteckte Dateien (`.name`) und der Ordner `__MACOSX` von Archiven, die auf einem Mac erstellt wurden, werden übersprungen.

**Eintragsnamen** werden aus folgenden Quellen ausgefüllt, in dieser Reihenfolge:

1. eine Datei `names.txt` im Stammverzeichnis des Archivs: ein Name pro Zeile, die erste Zeile für die erste `.md`-Datei in der
   oben genannten Reihenfolge und so weiter (bei einer leeren Zeile gilt für diese Datei die nächste Regel; überzählige Zeilen werden ignoriert). So kannst du
   viele Dateien auf einmal benennen, zum Beispiel mit einem Skript;
2. die erste Überschrift der Datei (`# Chapter 1` ergibt *Chapter 1*);
3. der Dateiname ohne `.md`.

Die Tabelle im Dialog zeigt das Ergebnis, und du kannst jeden Namen überschreiben.

Anschließend zeigt der Import seinen Fortschritt an. **Stopp** beendet ihn nach dem Eintrag, der gerade gespeichert wird: Das Lorebook behält die Einträge, die
bereits importiert wurden (der Import wird nicht rückgängig gemacht), und eine Meldung teilt mit, wie viele der Dateien importiert wurden.

Die Einträge werden **deaktiviert** importiert: Sie haben keinen Filter und würden daher aktiviert mit jeder Anfrage gesendet werden, was
bei einem ganzen Buch voller Kapitel kaum erwünscht ist. Aktiviere die, die du brauchst, mit einem Filter oder [Tags](entries.md#tags) –
mit **Massenbearbeitung** geht das bei vielen Einträgen schnell.

Wenn du dieselben Dateien stattdessen als Teile in eine Geschichte einfügen möchtest, siehe [Importieren ins Buch](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## SillyTavern-World-Info importieren

1. Klicke auf die Schaltfläche **Importieren** und wähle **Aus SillyTavern importieren**.
2. Lade die aus SillyTavern exportierte World-Info-Datei (`.json`) hoch.
3. Trage unter **Namen ändern** die Namen ein, die du ändern möchtest, falls es welche gibt (siehe unten), und klicke auf **Importieren**.

Marginalia legt ein neues Lorebook an, das nach der World Info (oder nach der Datei) benannt ist, und wandelt jeden Eintrag um:

| SillyTavern | Marginalia |
|---|---|
| Titel / Memo (`comment`) | *Eintragsname* (der erste Schlüssel, wenn es keinen Titel gibt) |
| Content | *Inhalt* - Makros wie `{%{{{user}}}%}` und `{%{{{char}}}%}` funktionieren weiterhin, siehe [Makros](../templates/macros.md) |
| Order | *Reihenfolge* |
| Disabled | *Aktiviert* nicht angehakt |
| Constant (🔵) oder keine Schlüssel | immer aktiv (kein Filter) |
| Primärschlüssel, optionale Sekundärschlüssel mit ihrer Logik | ein Filter, siehe unten |
| Case-sensitive, match whole words | in den Filter eingebaut |
| Position *before / after character definitions*, *example messages* | *Im Lore-Block* |
| Position *author's note* (top / bottom), *at depth* | *Vor dem Benutzerprompt* |
| Character filter | Tags (bei *exclude* negative Tags), nach Figurenname und Tag |

**Aus Schlüsseln werden Filter.** Ein einzelner einfacher Schlüssel wird zu einem *Text*-Filter (`dragon`). Alles andere - mehrere Schlüssel,
Sekundärschlüssel (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), als `/regex/` geschriebene Schlüssel, Beachtung der Groß- und Kleinschreibung oder
Suche nach ganzen Wörtern - wird zu einem einzigen *Regex*-Filter, der dasselbe leistet. Zum Beispiel werden die Schlüssel `dragon`, `wyrm` mit dem Sekundärschlüssel
`fire` (*AND ANY*) zu:

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

Du musst diese Ausdrücke nicht lesen können; bearbeite sie nur, wenn du dich mit regulären Ausdrücken auskennst.

<a id="renaming-characters"></a>

### Figuren umbenennen

World Info, die für die Geschichte einer anderen Person geschrieben wurde, enthält oft die richtigen Figuren unter den falschen Namen. Das Fenster **Namen ändern**,
das sich nach dem Hochladen öffnet, ändert sie während des Imports. Jede Zeile besteht aus einem alten und seinem neuen Namen: Wähle den
alten Namen aus der Liste (die in der Datei gefundenen Titel, Schlüssel und Figurennamen) oder tippe ihn ein, und tippe dann den neuen Namen ein.
**Umbenennung hinzufügen** fügt eine Zeile hinzu, das Kreuz entfernt eine. <kbd>Enter</kbd> in einem Feld startet den Import.

Ein alter Name wird überall ersetzt, wo er als ganzes Wort steht, unabhängig von der Groß- und Kleinschreibung: `Alice`, `alice` und `Alice's` werden zum neuen
Namen, `Malice` bleibt, und `ALICE` wird zum neuen Namen in Großbuchstaben. Die Umbenennungen ändern den Namen des Lorebooks sowie die
Namen, Schlüssel (auch innerhalb von `/regex/`-Schlüsseln), Inhalte und Figurenfilter der Einträge. Alle Umbenennungen erfolgen gleichzeitig,
sodass zwei Figuren ihre Namen tauschen können.

Ist **Dem Modell die Umbenennungen mitteilen** angehakt (die Voreinstellung), erhält das Lorebook für jede Umbenennung einen zusätzlichen Eintrag mit einem Namen
wie `Alice → Beatrice`, der besagt, dass Beatrice früher Alice hieß und dass mit einer Erwähnung von Alice Beatrice gemeint ist. Sein
Filter sind die beiden Namen (*Schlüsselwörter (beliebiges)*), sodass er immer dann hinzukommt, wenn einer der beiden Namen in der Anfrage vorkommt, zum Beispiel wenn
ältere Abschnitte der Geschichte noch den alten Namen verwenden oder das Modell die Figur aus dem Original kennt. Lösche diese
Einträge, sobald nichts mehr den alten Namen verwendet.

Lass die Liste leer, um die Datei unverändert zu importieren.

<a id="what-works-differently"></a>

### Was anders funktioniert

SillyTavern-Einstellungen ohne Entsprechung in Marginalia werden in der **Notiz** des Eintrags aufgeführt, zum Beispiel
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Dazu gehören:

- probability, inclusion groups, sticky, cooldown und delay - der Eintrag ist einfach immer dann aktiv, wenn er zutrifft;
- das Einfügen *at depth* - der Eintrag wird stattdessen vor dem Benutzerprompt eingefügt.

Der größte Unterschied ist, **womit die Schlüssel abgeglichen werden**. SillyTavern durchsucht den jüngsten Chatverlauf. Marginalia gleicht sie mit
der [Anfrage für den Abschnitt, der gerade geschrieben wird](entries.md#filters), ab - also mit dessen Szene, Figuren und Anweisungen - und ein importierter
Eintrag beginnt genau damit (sein **Activation Context** ist *Anweisungen*). Ein Eintrag, den SillyTavern aktiviert hat, weil
ein Name in den letzten Nachrichten fiel, wird in Marginalia also nur aktiviert, wenn du den Namen im aktuellen Zug erwähnst. Um dasselbe Verhalten
wie in SillyTavern zu erhalten, setze den **Activation Context** des Eintrags auf *Anweisungen und Abschnitte der Geschichte* und **Abschnitte** auf
die Anzahl der neuesten Abschnitte, die durchsucht werden sollen, siehe [In die Geschichte schauen](entries.md#looking-into-the-story). Die rekursive Aktivierung (Einträge, die andere Einträge aktivieren)
wird beim Import ebenfalls nicht eingestellt: Schalte sie über die **scan depth** des Lorebooks ein, siehe
[Einträge, die durch andere Einträge hinzukommen](entries.md#entries-brought-in-by-other-entries).

Sieh dir nach dem Import die Einträge durch und entscheide, welche immer aktiv sein sollen, welche ihre Filter behalten und
welche sich besser mit [Tags](entries.md#tags) handhaben lassen.
