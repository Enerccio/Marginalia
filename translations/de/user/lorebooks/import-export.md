---
label: Import & Export
order: 80
---

# Import & Export

<a id="exporting"></a>

## Exportieren

Wähle das Lorebook im Editor aus und klicke auf die Schaltfläche **Export** (Dateisymbol, *Lorebook exportieren*). Der Browser lädt
`<lorebook name>.json` herunter, mit:

- dem Lorebook und **allen seinen Unter-Lorebooks** (auf jeder Ebene), mit Namen, Beschreibung, Aktiviert-Status und Tags;
- jedem Eintrag mit Inhalt, Notiz, Reihenfolge, Filter, Einfügemodus, Tags und negativen Tags.

Nutze die Datei, um eine Kopie aufzubewahren, eine Welt mit anderen Benutzern zu teilen oder sie auf eine andere Installation zu übertragen. Die Daten, die
[Erweiterungen](../extensions/index.md) in einem Lorebook oder einem Eintrag speichern, sind ebenfalls in der Datei enthalten und werden beim Import wiederhergestellt.
Eintragsrevisionen der Erweiterung [Lorebook VCS](../extensions/lorebook-vcs.md) gehören zu den alten Einträgen und erscheinen nicht
bei den Einträgen, die der Import anlegt; die Erweiterung hat dafür einen eigenen Export.

<a id="exporting-for-sillytavern"></a>

### Für SillyTavern exportieren

Die Schaltfläche **Export** öffnet ein Menü mit zwei Einträgen: **Lorebook exportieren** (die Datei oben) und **Nach SillyTavern exportieren**.
Letzteres lädt das Lorebook als World-Info-Datei für SillyTavern herunter, die SillyTavern importieren kann. Es ist die Umkehrung des
[Imports](#importing-sillytavern-world-info):

| Marginalia | SillyTavern |
|---|---|
| *Eintragsname* | Titel / Memo (`comment`) |
| *Inhalt*, *Reihenfolge*, *Aktiviert* | Inhalt, Reihenfolge, deaktiviert |
| Kein Filter | Konstanter Eintrag (🔵) |
| Filter *Text* | Ein primärer Schlüssel |
| *Schlüsselwörter (beliebiges)* | Ein primärer Schlüssel für jedes Schlüsselwort |
| *Schlüsselwörter (alle)* | Das erste Schlüsselwort ist der primäre Schlüssel, die übrigen sind sekundäre Schlüssel mit der Logik *AND ALL* |
| *Regex* | Ein Schlüssel, geschrieben als `/pattern/flags` |
| *Im Lore-Block* | Position *before character definitions* |
| *Vor dem Benutzerprompt* | Position *at depth* 1 |
| Tags | Zeichenfilter (nach Name); negative Tags nur, wenn der Eintrag keine Tags hat (*exclude*) |

Die **Unter-Lorebooks werden zusammengeführt**: Die Datei enthält zuerst die Einträge des Lorebooks, dann die seiner Unter-Lorebooks, da
SillyTavern keine Lorebooks innerhalb von Lorebooks kennt. Was in SillyTavern keine Entsprechung hat, bleibt weg: die *Notiz* eines
Eintrags, negative Tags zusammen mit Tags, die Daten von Erweiterungen. SillyTavern sucht die Schlüssel im aktuellen Chatverlauf; siehe
[was anders funktioniert](#what-works-differently) für die andere Richtung.

!!! warning
A regular expression is written in the Java syntax. SillyTavern uses JavaScript, so simple expressions work, but
something Java-only (possessive quantifiers, `\p{...}` classes) does not match there.
!!!

<a id="importing-a-marginalia-lorebook"></a>

## Ein Marginalia-Lorebook importieren

1. Klicke auf die Schaltfläche **Import** (Dateisymbol) und wähle **Marginalia-Lorebook importieren**.
2. Lade eine aus Marginalia exportierte Datei hoch.

Der Import legt immer **neue** Lorebooks an – das Lorebook und seine Unter-Lorebooks mit derselben Struktur –, auch wenn
du bereits Lorebooks mit denselben Namen hast. Das importierte Lorebook wird im Editor ausgewählt. Tags werden über den Namen
mit deinen vorhandenen Tags abgeglichen oder neu angelegt.

Dateien aus älteren Marginalia-Versionen (ein einzelnes Lorebook ohne Unter-Lorebooks) lassen sich ebenfalls importieren.

!!!
Lorebooks sind auch in [Buch-Backups](../books/backups.md) enthalten. Beim Wiederherstellen oder Klonen eines Backups können Verknüpfungen zu Lorebooks
entstehen, die du bereits hast, statt Kopien anzulegen; siehe [Ein Backup wiederherstellen](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Ein Lorebook importieren, das ein anderer Benutzer teilt

**Von anderem Benutzer importieren** im Import-Menü listet die Lorebooks auf, die andere Benutzer [teilen](lorebooks.md#sharing-a-lorebook), mit
Name, Autor und Beschreibung; öffne eine Zeile, um die Einträge zu lesen, und klicke auf **Importieren**, um eine private Kopie zu erhalten. Nur die Unter-Lorebooks,
die der Autor teilt, sind enthalten. Anders als beim Dateiimport muss nichts exportiert und verschickt werden: Der Autor
aktiviert nur **Mit anderen Benutzern teilen**.

<a id="importing-an-archive-of-text-files"></a>

## Ein Archiv mit Textdateien importieren

1. Klicke auf die Schaltfläche **Import** und wähle **Aus Archiv importieren**.
2. Lade eine `.zip`-Datei mit `.md`-Dateien (Markdown) hoch.
3. Prüfe die **Eintragsnamen** in der Tabelle, ändere sie bei Bedarf und klicke dann auf **Importieren**.

![Das Fenster zum Hochladen des Archivs](../../images/archive-lorebook-upload.png)

![Die Namen der Einträge vor dem Import](../../images/archive-entry-names.png)

Marginalia legt ein neues Lorebook an, das nach der Datei benannt ist (ohne `.zip`), mit **einem Eintrag für jede `.md`-Datei**. Die
Dateien werden in der Reihenfolge ihrer Namen übernommen, wobei Zahlen in den Namen als Zahlen verglichen werden (`2.md` steht vor
`10.md`), auch in Ordnern des Archivs; die Einträge erhalten in dieser Abfolge die *Reihenfolge* 1, 2, 3 ... Die ganze Datei ist der
*Inhalt*. Andere Dateien, Ordner, versteckte Dateien (`.name`) und der Ordner `__MACOSX` von Archiven, die auf einem Mac erstellt wurden, werden übersprungen.

Die **Eintragsnamen** werden in dieser Reihenfolge gefüllt aus:

1. einer Datei `names.txt` im Stammverzeichnis des Archivs: ein Name pro Zeile, die erste Zeile für die erste `.md`-Datei in der
   oben genannten Reihenfolge und so weiter (eine leere Zeile überlässt diese Datei der nächsten Regel; überzählige Zeilen werden ignoriert). Damit kannst du
   viele Dateien auf einmal benennen, zum Beispiel per Skript;
2. der ersten Überschrift der Datei (`# Chapter 1` ergibt *Chapter 1*);
3. dem Dateinamen ohne `.md`.

Die Tabelle im Dialog zeigt das Ergebnis, und du kannst jeden Namen überschreiben.

Der Import zeigt dann seinen Fortschritt an. **Stopp** beendet ihn nach dem Eintrag, der gerade gespeichert wird: Das Lorebook behält die Einträge, die
bereits importiert wurden (der Import wird nicht rückgängig gemacht), und eine Meldung zeigt, wie viele der Dateien importiert wurden.

Die Einträge werden **deaktiviert** importiert: Sie haben keinen Filter, sodass sie im aktivierten Zustand mit jeder Anfrage gesendet würden, was
bei einem ganzen Buch voller Kapitel kaum gewünscht ist. Aktiviere die, die du brauchst, mit einem Filter oder [Tags](entries.md#tags) –
die **Massenbearbeitung** ist der schnelle Weg, das für viele Einträge zu tun.

Wenn du dieselben Dateien stattdessen als Teile in eine Geschichte einfügen möchtest, siehe [In das Buch importieren](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## SillyTavern-Weltinfos importieren

1. Klicke auf die Schaltfläche **Importieren** und wähle **Aus SillyTavern importieren**.
2. Lade die aus SillyTavern exportierte Weltinfo-Datei (`.json`) hoch.
3. Füge unter **Namen ändern** gegebenenfalls die Namen hinzu, die du ändern möchtest (siehe unten), und klicke auf **Importieren**.

Marginalia legt ein neues Lorebook an, das nach der Weltinfo (oder nach der Datei) benannt ist, und wandelt jeden Eintrag um:

| SillyTavern | Marginalia |
|---|---|
| Titel / Memo (`comment`) | *Eintragsname* (der erste Schlüssel, wenn es keinen Titel gibt) |
| Inhalt | *Inhalt* - Makros wie `{%{{{user}}}%}` und `{%{{{char}}}%}` funktionieren weiterhin, siehe [Makros](../templates/macros.md) |
| Reihenfolge | *Reihenfolge* |
| Deaktiviert | *Aktiviert* nicht angehakt |
| Konstant (🔵) oder keine Schlüssel | immer aktiv (kein Filter) |
| Primäre Schlüssel, optionale sekundäre Schlüssel mit ihrer Logik | ein Filter, siehe unten |
| Groß-/Kleinschreibung beachten, ganze Wörter abgleichen | im Filter enthalten |
| Position *vor / nach den Charakterdefinitionen*, *Beispielnachrichten* | *Im Lore-Block* |
| Position *Notiz des Autors* (oben / unten), *in Tiefe* | *Vor dem Benutzerprompt* |
| Charakterfilter | Tags (oder negative Tags bei *Ausschließen*), nach Charaktername und Tag |

**Schlüssel werden zu Filtern.** Ein einzelner einfacher Schlüssel wird zu einem *Text*-Filter (`dragon`). Alles andere - mehrere Schlüssel,
sekundäre Schlüssel (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), als `/regex/` geschriebene Schlüssel, Abgleich mit Beachtung der Groß-/Kleinschreibung oder nur ganzer Wörter -
wird zu einem *Regex*-Filter, der dasselbe leistet. Die Schlüssel `dragon`, `wyrm` mit dem sekundären Schlüssel
`fire` (*AND ANY*) werden zum Beispiel zu:

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

Du musst diese Ausdrücke nicht lesen können; bearbeite sie nur, wenn du dich mit regulären Ausdrücken auskennst.

<a id="renaming-characters"></a>

### Charaktere umbenennen

Weltinfos, die für die Geschichte eines anderen geschrieben wurden, haben oft die richtigen Charaktere unter den falschen Namen. Das Fenster **Namen ändern**, das sich nach dem Hochladen öffnet, ändert sie beim Import. Jede Zeile enthält einen alten und einen neuen Namen: Wähle den
alten Namen aus der Liste (den in der Datei gefundenen Titeln, Schlüsseln und Charakternamen) oder tippe ihn ein, und tippe dann den neuen Namen ein.
**Umbenennung hinzufügen** fügt eine Zeile hinzu, das Kreuz entfernt eine. <kbd>Enter</kbd> in einem Feld startet den Import.

Ein alter Name wird überall ersetzt, wo er als ganzes Wort steht, unabhängig von der Groß-/Kleinschreibung: `Alice`, `alice` und `Alice's` werden zum neuen
Namen, `Malice` bleibt unverändert, und `ALICE` wird zum neuen Namen in Großbuchstaben. Die Umbenennungen ändern den Namen des Lorebooks sowie die
Namen, Schlüssel (auch innerhalb von `/regex/`-Schlüsseln), Inhalte und Charakterfilter der Einträge. Alle Umbenennungen erfolgen gleichzeitig,
sodass zwei Charaktere ihre Namen tauschen können.

Ist **Dem Modell die Umbenennungen mitteilen** angehakt (die Voreinstellung), erhält das Lorebook für jede Umbenennung einen weiteren Eintrag, benannt
wie `Alice → Beatrice`, der besagt, dass Beatrice früher Alice hieß und dass eine Erwähnung von Alice Beatrice meint. Sein
Filter besteht aus den beiden Namen (*Schlüsselwörter (beliebiges)*), sodass er immer dann hinzukommt, wenn einer der beiden Namen in der Anfrage vorkommt, zum Beispiel wenn
ältere Abschnitte der Geschichte noch den alten Namen verwenden oder das Modell den Charakter aus dem Original kennt. Lösche diese
Einträge, sobald nichts mehr den alten Namen verwendet.

Lass die Liste leer, um die Datei unverändert zu importieren.

<a id="what-works-differently"></a>

### Was anders funktioniert

SillyTavern-Einstellungen ohne Entsprechung in Marginalia werden in der **Notiz** des Eintrags aufgeführt, zum Beispiel
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Das sind:

- Wahrscheinlichkeit, Inklusionsgruppen, Sticky, Cooldown und Verzögerung - der Eintrag ist einfach immer aktiv, wenn er passt;
- Einfügen *in Tiefe* - der Eintrag kommt stattdessen vor den Benutzerprompt.

Der größte Unterschied ist, **womit die Schlüssel abgeglichen werden**. SillyTavern durchsucht den letzten Chat. Marginalia gleicht die
[Anfrage für den Abschnitt, der gerade geschrieben wird](entries.md#filters) ab - also Szene, Charaktere und Anweisungen - und ein importierter
Eintrag beginnt genau damit (sein **Activation Context** ist *Anweisungen*), sodass ein Eintrag, den SillyTavern aktiviert hat, weil
ein Name in den letzten Nachrichten vorkam, in Marginalia nur dann aktiviert wird, wenn du den Namen im Zug erwähnst. Um das Verhalten von
SillyTavern zu erhalten, setze den **Activation Context** des Eintrags auf *Anweisungen und Abschnitte der Geschichte* und **Abschnitte** auf
die Anzahl der neuesten Abschnitte, die durchsucht werden sollen, siehe [In die Geschichte hineinschauen](entries.md#looking-into-the-story). Auch die rekursive Aktivierung (Einträge, die andere Einträge aktivieren)
wird vom Import nicht eingerichtet: Schalte sie mit der **scan depth** des Lorebooks ein, siehe
[Von anderen Einträgen hereingeholte Einträge](entries.md#entries-brought-in-by-other-entries).

Sieh dir nach dem Import die Einträge durch und entscheide, welche immer aktiv sein sollen, welche ihre Filter behalten und
welche sich besser mit [Tags](entries.md#tags) lösen lassen.
