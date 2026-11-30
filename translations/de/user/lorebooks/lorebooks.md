---
label: Lorebooks erstellen
order: 100
---

# Lorebooks erstellen

<a id="the-lorebook-editor"></a>

## Der Lorebook-Editor

Öffne den Tab **Lorebooks**. Der Editor zeigt jeweils ein Lorebook; du wählst es oben im Feld **Lorebook** aus.
Lorebooks gehören zu deinem Konto: Andere Benutzer sehen sie nicht, außer du [teilst](#sharing-a-lorebook) eines.

Die Werkzeugleiste hat zwei Zeilen, die in einem schmalen Fenster auf weitere Zeilen umbrechen: die erste für die Lorebooks (**Lorebook** bis **Tag lorebooks**), die zweite für die Einträge des ausgewählten Lorebooks (**Add Entry** bis **Refresh**).

| Schaltfläche | |
|---|---|
| **Lorebook** | Wählt das Lorebook aus, das bearbeitet werden soll. |
| **Only root lorebooks** | Listet nur die Lorebooks auf, die kein Unter-Lorebook eines anderen sind (das ausgewählte Lorebook bleibt in der Liste). |
| **Add Lorebook** | Erstellt ein neues Lorebook namens *New Lorebook* und wählt es aus. |
| Klonen (Symbol mit zwei Blättern) | Erstellt eine Kopie des ausgewählten Lorebooks: fragt nach dem Namen (der des Originals mit *(Copy)*) und wählt die Kopie aus. Die Kopie hat dieselben Einträge (mit ihren Einstellungen, Tags und negativen Tags), Tags, die Beschreibung und die Daten von Erweiterungen. Die Unter-Lorebooks werden nicht kopiert, die Kopie verwendet dieselben. Das Original wird nicht verändert. |
| **Delete Lorebook** | Löscht das ausgewählte Lorebook (nach Bestätigung). |
| Import (Dateisymbol) | **Import Marginalia Lorebook**, **Import from SillyTavern**, **Import from archive** (eine Zip-Datei mit `.md`-Dateien) oder **Import from other user** (ein Lorebook, das ein anderer Benutzer [teilt](#sharing-a-lorebook)), siehe [Import und Export](import-export.md). |
| Export (Dateisymbol) | Lädt das Lorebook mit seinen Unter-Lorebooks herunter, siehe [Import und Export](import-export.md#exporting). |
| Tags (Tag-Symbol) | **Tag lorebooks**: versieht viele Lorebooks auf einmal mit einem Tag, siehe [unten](#tagging-many-at-once). Wird bei einem Lorebook, das in einem Buch geöffnet ist, nicht angezeigt. |
| Beschreibung (Zeilensymbol, das letzte der ersten Zeile) | **Edit description**: öffnet ein Fenster, in dem du festhältst, worum es im Lorebook geht, siehe [unten](#description). |
| **Add Entry** | Fügt dem Lorebook einen Eintrag hinzu, siehe [Einträge und Aktivierung](entries.md). |
| **Full-screen editor** | Öffnet die Einträge des Lorebooks in einem Vollbildfenster mit Tabs, siehe [Im Vollbild bearbeiten](#editing-in-full-screen). Nur am Desktop. |
| **Search and replace** | Ändert einen Text im Namen, im Text und im Kommentar der Einträge des Lorebooks, siehe [Suchen und Ersetzen](entries.md#search-and-replace). |
| **Mass edit** | Öffnet alle Einträge des Lorebooks und seiner Unter-Lorebooks in einer Tabelle, siehe [Massenbearbeitung](#mass-edit). |
| Tags (Tag-Symbol, rechts von **Search and replace**, zweite Zeile) | **Tag entries**: versieht viele Einträge des ausgewählten Lorebooks auf einmal mit einem Tag, siehe [unten](#tagging-many-at-once). |
| **Preview activation** | Zeigt, welche Einträge ein Zug mit einem von dir eingegebenen Text verwenden würde und warum, siehe [Vorschau der Aktivierung](entries.md#preview-activation). |
| **Refresh** | Lädt die Einträge neu. |
| Suchfeld | Zeigt nur die Einträge an, die den Text enthalten, siehe [Viele Einträge suchen und löschen](entries.md#searching-and-deleting-many-entries). |
| **Delete selected** | Erscheint, wenn in der Liste Einträge ausgewählt sind; löscht sie nach Bestätigung. |

Unter der Werkzeugleiste stehen die Einstellungen des ausgewählten Lorebooks:

| Feld | |
|---|---|
| **Name** | Der Name des Lorebooks, der angezeigt wird, wenn du es für ein Buch oder als Unter-Lorebook auswählst. |
| **Sub Lorebooks** | Andere Lorebooks, deren Einträge zusammen mit diesem eingebunden werden, siehe [unten](#sub-lorebooks). Klicke auf den Namen eines ausgewählten Unter-Lorebooks, um es zu öffnen. |
| **Tags** | Tags des gesamten Lorebooks; sie gelten als Tags jedes seiner Einträge, siehe [Tags](entries.md#tags). |
| **Scan depth** | `0` bis `5`: wie oft der Inhalt der verwendeten Einträge nach den Filtern der anderen Einträge durchsucht wird, siehe [Einträge, die durch andere Einträge hereingeholt werden](entries.md#entries-brought-in-by-other-entries). Der Wert gilt für die Einträge des Lorebooks, das ein Buch verwendet, und für die seiner Unter-Lorebooks, sofern ein Unter-Lorebook keine eigene Tiefe hat (nächste Zeile). |
| **Scan depth as a sub lorebook** | Leer oder `0` bis `5`: die Scan-Tiefe für die Einträge dieses Lorebooks, solange es ein Unter-Lorebook desjenigen ist, das ein Buch verwendet. Leer bedeutet die Scan-Tiefe jenes Lorebooks, `0`, dass die Einträge dieses Lorebooks nie durch den Inhalt anderer gefunden werden. |
| **Enabled** | Ist das Häkchen nicht gesetzt, trägt das Lorebook nichts bei – weder seine Einträge noch die seiner Unter-Lorebooks. |
| **Share with other users** | Ist das Häkchen gesetzt, können andere Benutzer das Lorebook ansehen und eine Kopie importieren, siehe [unten](#sharing-a-lorebook). Bei einem neuen Lorebook ausgeschaltet. |

Unter den Einstellungen steht die [Beschreibung](#description) des Lorebooks, falls es eine hat.

Der Rest des Editors ist die Liste der [Einträge](entries.md). Alle Änderungen werden gespeichert, während du sie vornimmst.

<a id="description"></a>

### Beschreibung

Die Beschreibung besteht aus ein paar Wörtern (oder Zeilen) über das Lorebook: welche Welt es ist, wofür es gedacht ist, welches Buch es verwendet. Klicke auf das Zeilensymbol in der ersten Zeile der Werkzeugleiste, schreibe die Beschreibung in das Fenster und bestätige; ein leerer Text entfernt sie. Ein Lorebook mit Beschreibung zeigt diese in einer Zeile unter seinen Einstellungen an, mit Auslassungspunkten abgeschnitten, wo sie nicht hineinpasst; lass den Mauszeiger auf der Zeile ruhen, um alles zu lesen. Die Beschreibung wird zusammen mit dem Lorebook kopiert (Klonen, Export, Import, Backups) und ist der Text, den andere Benutzer neben seinem Namen sehen, wenn du es teilst.

![Das Fenster für die Beschreibung eines Lorebooks](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Ein Lorebook teilen

Setze das Häkchen bei **Share with other users**, und jeder andere Benutzer dieser Installation sieht das Lorebook unter **Import from other user** (die Import-Schaltfläche in der ersten Zeile der Werkzeugleiste), mit seinem Namen, seinem Autor (dein vollständiger Name oder dein Login, wenn du keinen hast) und seiner Beschreibung. Die anderen können eine Zeile aufklappen, um die Einträge (und die Einträge der Unter-Lorebooks) zu lesen, und eine Kopie importieren. Entfernst du das Häkchen, verschwindet das Lorebook aus ihrer Liste; Kopien, die sie bereits erstellt haben, bleiben ihre.

* Teilen bedeutet nur Lesen. Niemand sonst kann dein Lorebook ändern, löschen oder in einem Buch verwenden; dein Lorebook bleibt deins, und du siehst es wie zuvor.
* Ein Import erzeugt **neue Lorebooks des anderen Benutzers**: das Lorebook und seine **geteilten** Unter-Lorebooks, egal wie tief verschachtelt, mit ihren Einträgen, Tags und Beschreibungen, so verknüpft wie bei dir. Die Kopien sind privat (nicht geteilt), was du danach mit deinem Lorebook machst, erreicht sie nicht, und was die anderen ändern, erreicht deines nicht.
* **Nur Unter-Lorebooks, die selbst geteilt sind, werden angezeigt und kopiert.** Ein nicht geteiltes Unter-Lorebook wird zusammen mit allem darunter ausgelassen, auch mit einem geteilten Lorebook darunter. Wenn du **Share with other users** bei einem Lorebook ankreuzt, das nicht geteilte Unter-Lorebooks hat, wirst du gefragt, ob diese auch geteilt werden sollen: **Yes** teilt das Lorebook und sie alle (egal wie tief verschachtelt), **No** teilt nur das Lorebook, **Cancel** teilt nichts und lässt das Kästchen ohne Häkchen. Ein Unter-Lorebook, das du später hinzufügst, ist erst geteilt, wenn du es teilst.
* Das Entfernen des Häkchens beendet nur das Teilen dieses Lorebooks; seine Unter-Lorebooks bleiben geteilt (und erscheinen eigenständig in der Liste der anderen), bis du auch bei ihnen das Häkchen entfernst.
* Gelöschte Lorebooks, die Arbeitskopien von Agenten und deine eigenen Lorebooks werden nicht aufgelistet, und für einen gelöschten Benutzer wird nichts aufgelistet.

Unter den Einstellungen wird die geschätzte Anzahl der Tokens der aktivierten Einträge des Lorebooks angezeigt. Der Link **Count with subbooks** daneben addiert
die Tokens der aktivierten Einträge des Lorebooks und aller seiner Unter-Lorebooks, egal wie tief verschachtelt, und zeigt die Summe daneben an. Wie beim
Schreiben einer Geschichte wird ein deaktiviertes Unter-Lorebook zusammen mit den Lorebooks darunter ausgelassen, und ein Lorebook, das an mehr als einer Stelle Unter-Lorebook ist, zählt nur einmal.
Die Summe ist eine Zählung zum Zeitpunkt deines Klicks: Änderst du einen Eintrag, verschwindet sie; klicke erneut, um neu zu zählen.

Ein Lorebook eines Buchs, an dem ein Agent arbeitet, wird schreibgeschützt angezeigt (siehe [Agenten](../agents.md)), ohne **Add Entry**, **Search and replace**, **Mass edit**, **Delete Lorebook** und die Einstellungen; **Add Lorebook**, Import, Export und **Refresh** bleiben erhalten, sodass du jederzeit ein weiteres Lorebook beginnen kannst.
## Mass edit

**Mass edit** öffnet ein Fenster mit allen Einträgen des ausgewählten Lorebooks **und seiner Unter-Lorebooks** (beliebig tief verschachtelt) in einer einzigen Tabelle, sortiert nach der **Order** der Einträge (Einträge mit gleicher Order nach Lorebook, dann nach Name). Es dient dazu, ein großes Lorebook aufzuräumen:

- Ändere das Kästchen *enabled*, den **Entry Name**, die **Order**, die **Tags**, den **Filtering Mode**, das **Filtering**, den **Insertion Mode**, die
  **Negative Tags**, den **Activation Context** mit seinen **Parts**, den Bereich der Teile (**From message** und **To message**, leer: keine Begrenzung) und
  die **Note** eines Eintrags direkt in der Tabelle, wie im Editor. Jeder Eintrag ist eine Zeile; die Tabelle lässt sich nach unten scrollen (und zur Seite, wenn das
  Fenster schmal ist). Wenn du die Order änderst, wandert die Zeile an ihre neue Position. Der Text eines Eintrags wird in der Tabelle gekürzt; öffne den Eintrag im
  Lorebook, um ihn vollständig zu lesen oder zu bearbeiten.
- Das Feld **Lorebook** einer Zeile zeigt, in welchem Lorebook sich der Eintrag befindet. Wähle ein anderes (das Lorebook selbst oder eines seiner Unter-Lorebooks), um den Eintrag dorthin zu verschieben.
- Um viele Einträge zu verschieben, hake sie an (das Kästchen in der Kopfzeile hakt alle an), wähle unten **Move to lorebook** und drücke **Move checked**.
- Um viele Einträge zu löschen, hake sie an und drücke **Delete checked**; es wird einmal nachgefragt, dann werden sie in den [Papierkorb](../trash.md) verschoben.
- Ein Lorebook, an dem ein Agent arbeitet, ist gesperrt: Seine Einträge sind ausgegraut und können weder geändert noch verschoben werden, und nichts kann
  hineinverschoben werden. Das wird für jedes Lorebook einzeln geprüft, sodass ein Lorebook frei sein kann, während eines seiner Unter-Lorebooks gesperrt ist (weil es von einem anderen Buch verwendet wird).
  **Refresh** liest das Fenster neu ein, damit du siehst, ob eine Sperre aufgehoben ist.

Das Lorebook im Editor wird aktualisiert, wenn das Fenster nach einer Änderung geschlossen wird.

![Mass edit eines Lorebooks und seiner Unter-Lorebooks](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Bearbeiten im Vollbild

**Full-screen editor** (zweite Zeile der Werkzeugleiste) öffnet das ausgewählte Lorebook in einem bildschirmfüllenden Fenster, um an langen Einträgen zu arbeiten (die Vergrößern-Schaltfläche in der Zeile eines Eintrags öffnet das Fenster bei diesem Eintrag). Der Tab *Lorebook* im Fenster eines Buches hat dieselbe Schaltfläche für das angezeigte Lorebook. Das Fenster trägt den Namen des Lorebooks als Titel. Es besteht aus Tabs wie beim [Story-Editor](../books/story-editor.md): Ziehen Sie einen Tab, um ihn neben oder unter einen anderen zu setzen, und ziehen Sie an den Trennlinien dazwischen.

![Der Lorebook-Editor im Vollbild: die Liste der Einträge und zwei in Tabs geöffnete Einträge](../../images/lorebook-fullscreen.png)

- Der Tab **Entries** listet die Einträge auf, mit dem Suchfeld und den Tag- und Statusfiltern der Lorebook-Seite, **Add Entry**, **Mass edit**, **Tag entries**, **Preview activation** und **Refresh** (Massenbearbeitung und Tags zeigen ihre Änderungen auch in den geöffneten Tabs). Mit **Include sub lorebooks** listet er auch die Einträge der [Unter-Lorebooks](#sub-lorebooks) auf, jeweils mit dem Namen ihres Lorebooks; **Add Entry** fügt den Eintrag dann dem daneben ausgewählten Lorebook hinzu, und der Tab eines solchen Eintrags nennt sein Lorebook. Dieser Tab lässt sich nicht schließen. Jede Zeile hat drei Schaltflächen:
  - **Open** (Stiftsymbol, auch per Doppelklick auf die Zeile) zeigt den Eintrag in dem Eintrags-Tab, den Sie zuletzt benutzt haben, oder öffnet, wenn es keinen gibt, einen in einer Spalte rechts neben der Liste;
  - **Open in new tab** (Pfeilsymbol) fügt neben dem zuletzt benutzten Eintrags-Tab einen Tab für den Eintrag hinzu;
  - **Delete** (Papierkorbsymbol) löscht den Eintrag nach einer Bestätigung und schließt seinen Tab.

  Ein Eintrag ist höchstens in einem Tab geöffnet: Wenn Sie ihn erneut öffnen, wird der Tab angezeigt, den er bereits hat.
- Ein **Eintrags-Tab** enthält, von oben nach unten: den **Name**, die **Order** und **Enabled**; **Settings**, einen einklappbaren Bereich mit den übrigen Einstellungen des Eintrags (Filtermodus und Filter, Einfügemodus, Aktivierungskontext und -teile, Tags und negative Tags, der Bereich der Teile, die Kontrollkästchen zur Rekursion und die Bedingung, siehe [Einträge und Aktivierung](entries.md)); dann den **content** in einem Markdown-Editor (jeder Tab merkt sich, ob er den Text, den Text samt Vorschau oder nur die Vorschau zeigt, auch wenn das Fenster erneut geöffnet wird) und daneben die **note**, wenn **Show note** angehakt ist. Das Auge öffnet die [Aktivierungsvorschau](entries.md#preview-activation) für diesen Eintrag. Die unterste Zeile zeigt die geschätzten Tokens des Inhalts und in Rot, was an seiner Vorlage nicht stimmt (gespeichert wird er trotzdem). Einen Tab schließen Sie mit seinem **×**.
- **Bilder in Einträgen.** Fügen Sie ein Bild in den Inhalt ein, ziehen Sie eines darauf oder wählen Sie eines über die Bild-Schaltfläche der Werkzeugleiste aus (PNG, JPEG, GIF oder WebP, bis zu 10 MB). Es wird bei Ihren Dateien gespeichert (Tab *Resources*), und der Inhalt erhält an der Cursorposition eine Zeile wie `![Map](resource:…)`; die Vorschau zeigt das Bild, und der Text in Klammern ist seine Bildunterschrift. Löschen Sie die Zeile, um das Bild aus dem Eintrag zu entfernen. Das Modell liest den Eintrag ohne diese Zeilen. Die Bilder selbst werden nur gesendet, wenn in den Einstellungen des Modells *Multimodal (accepts images)* angegeben ist (siehe [Inferenzanbieter](../inference-providers.md)). Bilder wandern mit dem Lorebook mit: Ein Klon, eine Kopie eines geteilten Lorebooks, eine exportierte Lorebook-Datei und eine Buchsicherung mit ihren Dateien enthalten sie, und die Kopie bekommt eigene Bilder. Der SillyTavern-Export und die Buchexporte lassen sie weg. Der Tab *Lorebook* der Geschichte zeigt sie unter dem Text des Eintrags. Wenn die Bilder gesendet werden, zählt eine Generierung sie beim Platz im Prompt mit (für die bisherige Geschichte bleibt weniger Platz), ebenso in der *Token Usage* des Teils und in den Tokens des Eintrags in *Lore Usage*: Anthropic und Google zählen sie exakt, bei den anderen Modellen schätzt Marginalia etwa ein Token pro 750 Pixel des Bildes in der Größe, in der es gesendet wird (ein großes Bild wird zuvor auf 1568 Pixel an seiner längsten Seite verkleinert). Die Schätzungen des Lorebook-Editors, der Lorebook-Ansicht und der Aktivierungsvorschau zählen die Bilder auf dieselbe Weise (als ob das Modell sie annähme) und den Text ohne die Bildzeilen.
- **Zwischen Einträgen springen.** Klicken Sie mit Ctrl (Cmd auf einem Mac) auf den Namen oder ein Schlüsselwort eines anderen Eintrags im Inhalt, im Text oder in der Vorschau, um diesen Eintrag in dem zuletzt benutzten Tab zu öffnen; mit zusätzlich Shift öffnet er sich in einem neuen Tab. Die unterste Zeile listet außerdem nach **Mentioned in:** die Einträge auf, deren Inhalt diesen Eintrag nennt; klicken Sie auf einen, um ihn zu öffnen, mit Shift-Klick in einem neuen Tab. Genannt wird ein Eintrag durch seinen Namen und durch die Wörter seines Filters (jedes Schlüsselwort, den ganzen Text eines *Text*-Filters, das, worauf ein regulärer Ausdruck passt), jeweils als ganze Wörter, unabhängig von Groß- und Kleinschreibung. Das kommt dem nahe, was die [Rekursion](entries.md) verfolgt, ist aber nicht dasselbe: Die Rekursion findet ein Schlüsselwort auch innerhalb eines längeren Wortes, benötigt alle Schlüsselwörter eines *AND*-Filters und prüft die Tags und die Bedingung.
- Der Markdown-Editor hat eine Werkzeugleiste (fett, kursiv, durchgestrichen, eine Linie, Überschriften, Zitat, Code, Codeblock, Tabelle und die drei Arten von Listen) und rechts die Ansichten *edit*, *edit with preview* (Standard) und *preview*. Die üblichen Tasten funktionieren (Ctrl+B, Ctrl+I...); Tab wechselt zum nächsten Feld, statt einzurücken. Was Sie tippen, wird gespeichert, wenn Sie kurz mit dem Tippen innehalten und wenn Sie den Editor verlassen.
- Die Kopfzeile zeigt die geschätzten Tokens der aktivierten Einträge, **Count with subbooks** und **Search and replace**, das den ersetzten Text auch in den geöffneten Tabs anzeigt.

Alle Änderungen werden gespeichert, während Sie sie vornehmen, sodass bei **Close** nichts verloren geht. Das Fenster merkt sich für jedes Lorebook, wie Sie es verlassen haben: Beim nächsten Mal öffnet es sich mit denselben Einträgen in denselben Tabs und in derselben Anordnung (inzwischen gelöschte Einträge werden weggelassen). Die Lorebook-Seite zeigt die Einträge wieder an, wenn das Fenster geschlossen wird.

**Änderungen von anderer Stelle.** Eine Änderung in einem Tab wird in den Eintrag gespeichert, so wie er in diesem Moment abgelegt ist. Was anderswo (auf der Lorebook-Seite, per Massenbearbeitung, in einem anderen Fenster) in den *anderen* Feldern des Eintrags geändert wurde, bleibt also erhalten, und der Tab zeigt es an. Wurde der **content** oder die **note** anderswo geändert, seit der Tab sie angezeigt hat, wird Ihr Text nicht darüber gespeichert: Die unterste Zeile weist darauf hin und bietet **Keep my text** (Ihren Text trotzdem speichern) und **Load the saved text** (Ihren Text verwerfen) an. Ein anderswo gelöschter Eintrag schließt seinen Tab.
Das Fenster folgt auch dem, was gespeichert wird, während es offen ist: Wenn ein Agent oder ein anderes Fenster (ein anderer Browser-Tab, der Lorebook-Tab der Geschichte) einen Eintrag speichert oder löscht, wird die Liste neu geladen, und der Tab dieses Eintrags zeigt ihn so, wie er jetzt ist (der Tab eines gelöschten Eintrags wird geschlossen). Ein Tab, dessen Text auf **Keep my text** oder **Load the saved text** wartet, bleibt unverändert, bis Sie antworten. Eine Änderung, die in derselben Sekunde gespeichert wird, in der Sie tippen, kann sich dennoch damit überschneiden: Dann fragt die unterste Zeile wie oben nach.

**Agenten.** Das Fenster wird nicht angeboten, solange ein Agent an einem Buch arbeitet, das das Lorebook verwendet. Startet ein Lauf, während das Fenster offen ist, wird das Fenster bei Ihrer nächsten Änderung oder beim Wechseln des Tabs schreibgeschützt: Eine Leiste nennt den Agenten (und meldet, wenn Ihre letzte Änderung nicht gespeichert werden konnte). Pausieren oder stoppen Sie den Lauf und klicken Sie dann auf **Check again**: Die Einträge werden so geladen, wie der Lauf sie hinterlassen hat, und Sie können wieder bearbeiten.

Die Erweiterungen [Lore Generator](../extensions/lore-generator.md) und [Lorebook VCS](../extensions/lorebook-vcs.md) funktionieren auch hier: Der Zauberstab befindet sich in den Zeilen der Liste und in der Namenszeile eines Eintrags-Tabs, der Revisionsbereich über der Liste, und die Revisionsleiste eines Eintrags in dessen Tab.

<a id="tagging-many-at-once"></a>

## Viele auf einmal taggen

Die beiden Tag-Schaltflächen der Werkzeugleiste öffnen ein Fenster, mit dem Sie einen Tag an viele Elemente anhängen oder von ihnen entfernen: **Tag lorebooks** listet Ihre Lorebooks auf, **Tag entries** die Einträge des ausgewählten Lorebooks. Wählen Sie den **Tag** aus (oder tippen Sie einen neuen ein und drücken Sie Enter); die Liste zeigt jedes Element mit seinen Tags, und die Elemente mit dem ausgewählten Tag stehen zuerst, wobei der Tag hervorgehoben ist. Die Schaltflächen **+** und **-** einer Zeile fügen den Tag für dieses Element hinzu oder entfernen ihn; haken Sie mehrere Elemente an (das Kästchen in der Kopfzeile hakt alle an) und verwenden Sie unten **Apply the tag to the checked** oder **Remove the tag from the checked**, um dies für alle zu tun. Ein Element, an dem ein Agent arbeitet (ein Lorebook eines Buches mit laufendem Agenten, und damit alle seine Einträge), ist ausgegraut und kann nicht geändert werden, bis der Lauf pausiert oder gestoppt wird. Das Fenster taggt auch [Bücher](../books/managing-books.md#tagging-many-books-at-once).
Die Tags, die es an Einträge anhängt, sind die gewöhnlichen, siehe [Tags](entries.md#tags); negative Tags werden am Eintrag selbst festgelegt.

![Die Einträge eines Lorebooks taggen](../../images/multi-tag-entries.png)
<a id="using-a-lorebook-in-a-book"></a>

## Ein Lorebook in einem Buch verwenden

Öffnen Sie das Buch und seinen Tab **Lorebook** und wählen Sie das Lorebook im Feld **Lorebook** aus. Der Editor darunter zeigt das
Lorebook an, sodass Sie während des Schreibens Einträge hinzufügen und ändern können. Leeren Sie das Feld, um ohne Lorebook zu schreiben.

Ein Buch verwendet ein einziges Lorebook. Wenn Sie mehrere nutzen möchten, legen Sie ein Lorebook an, das diese als Unter-Lorebooks einbindet, und verwenden Sie dieses.

Dasselbe Lorebook kann von beliebig vielen Büchern verwendet werden. Änderungen daran wirken sich auf alle diese Bücher ab dem nächsten generierten Teil
aus; bereits geschriebene Teile behalten die Lore, mit der sie geschrieben wurden.

<a id="sub-lorebooks"></a>

## Unter-Lorebooks

**Sub Lorebooks** bindet die Einträge anderer Lorebooks in dieses ein. Ein typischer Aufbau:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- Unter-Lorebooks können eigene Unter-Lorebooks haben; alle Ebenen werden einbezogen.
- Ein Lorebook kann Unter-Lorebook mehrerer Lorebooks sein. Wird es mehr als einmal erreicht, werden seine Einträge trotzdem nur
  einmal verwendet.
- Ein Lorebook kann sich nicht selbst einbinden, weder direkt noch über andere Lorebooks: Eine solche Auswahl wird mit
  *Cannot select sub lorebook: cycle detected.* abgelehnt.
- Ein deaktiviertes Unter-Lorebook wird samt allem, was es einbindet, ausgelassen.

![Ein Lorebook mit zwei Unter-Lorebooks: die Tokens mit und ohne sie](../../images/lorebook-sub-lorebooks.png)

Die Einträge aller eingebundenen Lorebooks werden zusammengeführt und nach ihrer [Reihenfolge](entries.md#order-and-insertion) sortiert,
unabhängig davon, aus welchem Lorebook sie stammen.

<a id="disabling-and-deleting"></a>

## Deaktivieren und Löschen

Entfernen Sie das Häkchen bei **Enabled**, um ein Lorebook für eine Weile auszuschalten, zum Beispiel um zu sehen, wie sich ein Buch ohne es liest. Bücher verwenden
es weiterhin, und es funktioniert wieder, sobald Sie das Häkchen setzen.

**Delete Lorebook** entfernt das Lorebook aus Ihren Listen. Bücher, die es verwendet haben, erhalten seine Einträge nicht mehr, und Lorebooks,
die es als Unter-Lorebook eingebunden haben, überspringen es. Die Daten bleiben in der Datenbank, bis ein Administrator die
[Bereinigung](../administration/cleanup.md) ausführt, und bis dahin können Sie das Lorebook aus dem [Papierkorb](../trash.md) wiederherstellen; Kopien in [Buch-Backups](../books/backups.md) und exportierten Dateien sind nicht
betroffen.
