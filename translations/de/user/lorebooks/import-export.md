---
label: Import & Export
order: 80
---

# Import & Export

<a id="exporting"></a>

## Exportieren

Wähle das Lorebook im Editor aus und klicke auf die Schaltfläche **Export** (Dateisymbol, *Lorebook exportieren*). Der Browser lädt
`<lorebook name>.json` herunter, und zwar mit:

- dem Lorebook und **allen seinen Unter-Lorebooks** (auf jeder Ebene) mit Namen, Beschreibung, Aktivierungsstatus und Tags;
- jedem Eintrag mit Inhalt, [Kurzfassung](entries.md#short-versions), Notiz, Reihenfolge, Filter, Einfügemodus, Tags und Negativ-Tags.

Nutze die Datei, um eine Kopie aufzubewahren, eine Welt mit anderen Benutzern zu teilen oder sie auf eine andere Installation zu übertragen. Die Daten, die
[Erweiterungen](../extensions/index.md) in einem Lorebook oder einem Eintrag speichern, sind ebenfalls in der Datei enthalten und werden beim Import wiederhergestellt.
Eintragsrevisionen der Erweiterung [Lorebook VCS](../extensions/lorebook-vcs.md) gehören zu den alten Einträgen und erscheinen
nicht bei den Einträgen, die der Import erstellt; die Erweiterung hat dafür einen eigenen Export.

<a id="exporting-for-sillytavern"></a>

### Für SillyTavern exportieren

Die Schaltfläche **Export** öffnet ein Menü: **Lorebook exportieren** (die oben beschriebene Datei), **Nach Markdown exportieren**
([eine Datei zum Lesen](#exporting-as-markdown)) und **Nach SillyTavern exportieren**. Letzteres lädt das Lorebook als SillyTavern-World-Info-Datei herunter, die SillyTavern importieren kann. Es ist die Umkehrung des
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
| Tags | Zeichenfilter (nach Name); Negativ-Tags nur, wenn der Eintrag keine Tags hat (*exclude*) |

Die **Unter-Lorebooks werden zusammengeführt**: Die Datei enthält zuerst die Einträge des Lorebooks, dann die seiner Unter-Lorebooks, da
SillyTavern keine Lorebooks innerhalb von Lorebooks kennt. Was in SillyTavern keine Entsprechung hat, bleibt weg: die *Notiz* eines
Eintrags, Negativ-Tags zusammen mit Tags und die Daten von Erweiterungen. SillyTavern gleicht die Schlüssel mit dem letzten Chatverlauf ab; zur anderen Richtung siehe
[was anders funktioniert](#what-works-differently).

!!! warning
Ein regulärer Ausdruck ist in der Java-Syntax geschrieben. SillyTavern verwendet JavaScript, einfache Ausdrücke funktionieren daher, aber
Java-spezifische Konstrukte (possessive Quantifizierer, `\p{...}`-Klassen) passen dort nicht.
!!!

<a id="exporting-as-markdown"></a>

### Als Markdown exportieren

**Nach Markdown exportieren** im Menü der Schaltfläche **Export** erzeugt eine einzelne Textdatei, `<lorebook name>.md`, zum Lesen, Drucken oder Weitergeben an
jemanden ohne Marginalia. Sie lässt sich nicht als Lorebook mit seinen Einstellungen zurückimportieren; verwende dafür **Lorebook exportieren**.
Ein Fenster fragt nach:

- **Grenze der Inhaltseinstufung**: die höchste [Inhaltseinstufung](lorebooks.md#content-ratings), die in die Datei aufgenommen wird. Leer bedeutet, dass
  alles exportiert wird.
- **Unter-Lorebooks einbeziehen**: ob die Unter-Lorebooks, auf jeder Ebene, in der Datei auf das Lorebook folgen (wird angezeigt, wenn es welche hat).

Die Datei hat eine Überschrift für das Lorebook, eine für jeden Eintrag in ihrer Reihenfolge und eine für jeden benannten Abschnitt eines Eintrags. Unter
der Überschrift eines Eintrags stehen sein Filter, seine Tags und Negativ-Tags, seine Notiz und sein Inhalt so, wie du ihn geschrieben hast, mit
unveränderten [Makros](../templates/macros.md). Überschriften innerhalb eines Inhalts werden nach unten verschoben, damit sie unter der Überschrift ihres
Eintrags bleiben. Deaktivierte Lorebooks und Einträge sind in der Datei enthalten und mit *Deaktiviert* markiert. Bilder werden weggelassen.

Mit einer Grenze fehlt alles, was höher eingestuft ist, spurlos in der Datei:

- ein Unter-Lorebook über der Grenze, mit seinen Einträgen und jedem Unter-Lorebook darunter (auch einem, das ein anderes Lorebook ebenfalls einbezieht);
- ein Eintrag über der Grenze oder einer, dessen Abschnitte alle darüber liegen;
- ein Abschnitt über der Grenze. Auch der Filter, die Tags und die Notiz seines Eintrags werden weggelassen, da sie verraten könnten, worum es
  im Abschnitt geht.

Die Namen und Beschreibungen dessen, was bleibt, werden unverändert exportiert. Prüfe also, dass sie nichts erwähnen, was du draußen halten willst. Ein
Lorebook, das selbst höher als die Grenze eingestuft ist, kann mit dieser nicht exportiert werden.

<a id="importing-a-marginalia-lorebook"></a>

## Ein Marginalia-Lorebook importieren

1. Klicke auf die Schaltfläche **Import** (Dateisymbol) und wähle **Marginalia-Lorebook importieren**.
2. Lade eine aus Marginalia exportierte Datei hoch.

Der Import erstellt immer **neue** Lorebooks – das Lorebook und seine Unter-Lorebooks mit derselben Struktur –, auch wenn
du bereits Lorebooks mit denselben Namen hast. Das importierte Lorebook wird im Editor ausgewählt. Tags werden anhand des Namens
mit deinen vorhandenen Tags abgeglichen oder neu angelegt.

Dateien aus älteren Marginalia-Versionen (ein einzelnes Lorebook ohne Unter-Lorebooks) lassen sich ebenfalls importieren.

!!!
Lorebooks werden auch in [Buch-Backups](../books/backups.md) mitgeführt. Beim Wiederherstellen oder Klonen eines Backups kann eine Verknüpfung zu Lorebooks
entstehen, die du schon hast, statt Kopien zu erstellen; siehe [Ein Backup wiederherstellen](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Ein von einem anderen Benutzer geteiltes Lorebook importieren

**Von anderem Benutzer importieren** im Importmenü listet die Lorebooks auf, die andere Benutzer [teilen](lorebooks.md#sharing-a-lorebook), mit
Name, Autor und Beschreibung; öffne eine Zeile, um die Einträge zu lesen, und klicke auf **Importieren**, um eine private Kopie zu erhalten. Es sind nur die Unter-Lorebooks
enthalten, die der Autor teilt. Anders als beim Dateiimport muss nichts exportiert und verschickt werden: Der Autor
aktiviert lediglich **Mit anderen Benutzern teilen**.

<a id="importing-an-archive-of-text-files"></a>

## Ein Archiv mit Textdateien importieren

1. Klicke auf die Schaltfläche **Import** und wähle **Aus Archiv importieren**.
2. Lade eine `.zip`-Datei mit `.md`-Dateien (Markdown) hoch.
3. Prüfe die **Eintragsnamen** in der Tabelle, ändere sie bei Bedarf und klicke dann auf **Importieren**.

![Das Fenster zum Hochladen des Archivs](../../images/archive-lorebook-upload.png)

![Die Namen der Einträge vor dem Import](../../images/archive-entry-names.png)

Marginalia erstellt ein neues Lorebook, das nach der Datei benannt wird (ohne `.zip`), mit **einem Eintrag für jede `.md`-Datei**. Die
Dateien werden in der Reihenfolge ihrer Namen verarbeitet, wobei Zahlen in den Namen als Zahlen verglichen werden (`2.md` kommt vor
`10.md`), auch in Ordnern des Archivs; die Einträge erhalten in dieser Abfolge die *Reihenfolge* 1, 2, 3 ... Die ganze Datei wird zum
*Inhalt*. Andere Dateien, Ordner, versteckte Dateien (`.name`) und der Ordner `__MACOSX` von auf einem Mac erstellten Archiven werden übersprungen.

Die **Eintragsnamen** werden in dieser Reihenfolge ermittelt:

1. aus einer Datei `names.txt` im Stammverzeichnis des Archivs: ein Name pro Zeile, die erste Zeile für die erste `.md`-Datei in der
   oben genannten Reihenfolge und so weiter (eine leere Zeile überlässt diese Datei der nächsten Regel; überzählige Zeilen werden ignoriert). Damit lassen sich
   viele Dateien auf einmal benennen, zum Beispiel per Skript;
2. aus der ersten Überschrift der Datei (`# Chapter 1` ergibt *Chapter 1*);
3. aus dem Dateinamen ohne `.md`.

Die Tabelle im Dialog zeigt das Ergebnis, und du kannst jeden Namen überschreiben.

Anschließend zeigt der Import seinen Fortschritt. **Stopp** beendet ihn nach dem Eintrag, der gerade gespeichert wird: Das Lorebook behält die Einträge, die
schon importiert wurden (der Import wird nicht rückgängig gemacht), und eine Meldung nennt, wie viele der Dateien importiert wurden.

Die Einträge werden **deaktiviert** importiert: Sie haben keinen Filter, würden also aktiviert mit jeder Anfrage gesendet, was
bei einem ganzen Buch voller Kapitel kaum gewünscht ist. Aktiviere die, die du brauchst, mit einem Filter oder [Tags](entries.md#tags) –
**Massenbearbeitung** ist der schnelle Weg dafür, wenn es viele Einträge sind.

Wenn du dieselben Dateien stattdessen als Teile in eine Geschichte übernehmen willst, siehe [In das Buch importieren](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## SillyTavern-World-Info importieren

1. Klicke auf die Schaltfläche **Importieren** und wähle **Aus SillyTavern importieren**.
2. Lade die aus SillyTavern exportierte World-Info-Datei (`.json`) hoch.
3. Füge unter **Namen ändern** die Namen hinzu, die du ändern möchtest, falls es welche gibt (siehe unten), und klicke auf **Importieren**.

Marginalia legt ein neues Lorebook an, das nach der World Info (oder nach der Datei) benannt ist, und wandelt jeden Eintrag um:

| SillyTavern | Marginalia |
|---|---|
| Titel / Memo (`comment`) | *Eintragsname* (der erste Schlüssel, wenn es keinen Titel gibt) |
| Inhalt | *Inhalt* - Makros wie `{%{{{user}}}%}` und `{%{{{char}}}%}` funktionieren weiterhin, siehe [Makros](../templates/macros.md) |
| Reihenfolge | *Reihenfolge* |
| Deaktiviert | *Aktiviert* nicht angehakt |
| Konstant (🔵) oder keine Schlüssel | immer aktiv (kein Filter) |
| Primäre Schlüssel, optionale sekundäre Schlüssel mit ihrer Logik | ein Filter, siehe unten |
| Groß-/Kleinschreibung beachten, nur ganze Wörter | im Filter enthalten |
| Position *vor / nach den Charakterdefinitionen*, *Beispielnachrichten* | *Im Lore-Block* |
| Position *Autorennotiz* (oben / unten), *in Tiefe* | *Vor dem Benutzerprompt* |
| Charakterfilter | Tags (oder negative Tags bei *ausschließen*), nach Charaktername und Tag |

**Aus Schlüsseln werden Filter.** Ein einzelner einfacher Schlüssel wird zu einem *Text*-Filter (`dragon`). Alles andere - mehrere Schlüssel,
sekundäre Schlüssel (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), als `/regex/` geschriebene Schlüssel, Beachtung der Groß-/Kleinschreibung oder Treffer auf ganze Wörter -
wird zu einem *Regex*-Filter, der dasselbe leistet. Die Schlüssel `dragon`, `wyrm` mit dem sekundären Schlüssel
`fire` (*AND ANY*) werden zum Beispiel zu:

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

Du musst diese Ausdrücke nicht lesen können; bearbeite sie nur, wenn du dich mit regulären Ausdrücken auskennst.

<a id="renaming-characters"></a>

### Figuren umbenennen

World Info, die für die Geschichte einer anderen Person geschrieben wurde, enthält oft die richtigen Figuren unter den falschen Namen. Das Fenster **Namen ändern**,
das sich nach dem Hochladen öffnet, ändert sie beim Import. Jede Zeile besteht aus einem alten und einem neuen Namen: Wähle den
alten Namen aus der Liste (den in der Datei gefundenen Titeln, Schlüsseln und Charakternamen) oder tippe ihn ein, und gib dann den neuen Namen ein.
Mit **Umbenennung hinzufügen** fügst du eine Zeile hinzu, das Kreuz entfernt eine. <kbd>Enter</kbd> in einem Feld startet den Import.

Ein alter Name wird überall ersetzt, wo er als ganzes Wort steht, unabhängig von der Groß-/Kleinschreibung: `Alice`, `alice` und `Alice's` werden zum neuen
Namen, `Malice` bleibt unverändert, und `ALICE` wird zum neuen Namen in Großbuchstaben. Die Umbenennungen ändern den Namen des Lorebooks sowie die
Namen, Schlüssel (auch innerhalb von `/regex/`-Schlüsseln), Inhalte und Charakterfilter der Einträge. Alle Umbenennungen werden gleichzeitig vorgenommen,
sodass zwei Figuren ihre Namen tauschen können.

Ist **Dem Modell die Umbenennungen mitteilen** angehakt (die Voreinstellung), erhält das Lorebook für jede Umbenennung einen zusätzlichen Eintrag, benannt
wie `Alice → Beatrice`, der besagt, dass Beatrice früher Alice hieß und dass eine Erwähnung von Alice Beatrice meint. Sein
Filter besteht aus den beiden Namen (*Schlüsselwörter (beliebiges)*), sodass er immer dann einbezogen wird, wenn einer der beiden Namen in der Anfrage vorkommt, zum Beispiel wenn
ältere Abschnitte der Geschichte noch den alten Namen verwenden oder das Modell die Figur aus dem Original kennt. Lösche diese
Einträge, sobald nichts mehr den alten Namen verwendet.

Lass die Liste leer, um die Datei unverändert zu importieren.

<a id="what-works-differently"></a>

### Was anders funktioniert

SillyTavern-Einstellungen ohne Entsprechung in Marginalia werden in der **Notiz** des Eintrags aufgeführt, zum Beispiel
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Das sind:

- Wahrscheinlichkeit, Inklusionsgruppen, Sticky, Cooldown und Verzögerung - der Eintrag ist einfach immer aktiv, wenn er zutrifft;
- Einfügen *in Tiefe* - der Eintrag steht stattdessen vor dem Benutzerprompt.

Der größte Unterschied liegt darin, **womit die Schlüssel abgeglichen werden**. SillyTavern durchsucht den letzten Chat. Marginalia gleicht dagegen
die [Anfrage für den Abschnitt, der gerade geschrieben wird](entries.md#filters) ab - ihre Szene, Figuren und Anweisungen - und ein importierter
Eintrag beginnt genau damit (sein **Activation Context** ist *Instructions*). Ein Eintrag, den SillyTavern aktiviert hat, weil
ein Name in den letzten Nachrichten vorkam, wird in Marginalia also nur aktiviert, wenn du den Namen in der Runde erwähnst. Um das Verhalten von
SillyTavern zu erhalten, stelle den **Activation Context** des Eintrags auf *Anweisungen und Abschnitte der Geschichte* und **Abschnitte** auf
die Anzahl der neuesten Abschnitte, die durchsucht werden sollen, siehe [Die Geschichte durchsuchen](entries.md#looking-into-the-story). Auch die rekursive Aktivierung (Einträge, die andere Einträge aktivieren)
wird vom Import nicht eingerichtet: Schalte sie mit der **scan depth** des Lorebooks ein, siehe
[Einträge, die von anderen Einträgen hereingeholt werden](entries.md#entries-brought-in-by-other-entries).

Sieh die Einträge nach dem Import durch und entscheide, welche immer aktiv sein sollen, welche ihre Filter behalten und
welche sich besser mit [Tags](entries.md#tags) lösen lassen.
