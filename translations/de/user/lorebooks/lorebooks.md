---
label: Lorebooks erstellen
order: 100
---

# Lorebooks erstellen

<a id="the-lorebook-editor"></a>

## Der Lorebook-Editor

Öffne den Tab **Lorebooks**. Der Editor zeigt jeweils ein Lorebook an; wähle es oben im Feld **Lorebook** aus.
Lorebooks gehören zu deinem Konto: Andere Benutzer sehen sie nicht, es sei denn, du [teilst](#sharing-a-lorebook) eines.

Die Werkzeugleiste hat zwei Zeilen, die in einem schmalen Fenster auf mehrere Zeilen umbrechen: die erste für die Lorebooks (**Lorebook** bis **Tag lorebooks**), die zweite für die Einträge des ausgewählten Lorebooks (**Add Entry** bis **Refresh**).

| Schaltfläche | |
|---|---|
| **Lorebook** | Wählt das Lorebook aus, das du bearbeiten möchtest. |
| **Nur Wurzel-Lorebooks** | Listet nur die Lorebooks auf, die kein Unter-Lorebook eines anderen sind (das ausgewählte Lorebook bleibt in der Liste). |
| **Lorebook hinzufügen** | Erstellt ein neues Lorebook mit dem Namen *New Lorebook* und wählt es aus. |
| Klonen (Symbol mit zwei Blättern) | Erstellt eine Kopie des ausgewählten Lorebooks: Du wirst nach dem Namen gefragt (vorgeschlagen wird der des Originals mit *(Copy)*), und die Kopie wird ausgewählt. Die Kopie enthält dieselben Einträge (mit ihren Einstellungen, Tags und negativen Tags), Tags, die Beschreibung und die Daten von Erweiterungen. Die Unter-Lorebooks werden nicht kopiert, die Kopie verwendet dieselben. Das Original bleibt unverändert. |
| **Lorebook löschen** | Löscht das ausgewählte Lorebook (nach einer Bestätigung). |
| Import (Dateisymbol) | **Marginalia-Lorebook importieren**, **Aus SillyTavern importieren**, **Aus Archiv importieren** (ein Zip-Archiv mit `.md`-Dateien) oder **Von anderem Benutzer importieren** (ein Lorebook, das ein anderer Benutzer [teilt](#sharing-a-lorebook)), siehe [Import & Export](import-export.md). |
| Export (Dateisymbol) | Lädt das Lorebook samt seinen Unter-Lorebooks herunter, siehe [Import & Export](import-export.md#exporting). |
| Tags (Tag-Symbol) | **Lorebooks taggen**: Versieht viele Lorebooks auf einmal mit einem Tag, siehe [unten](#tagging-many-at-once). Wird nicht angezeigt, wenn das Lorebook in einem Buch geöffnet ist. |
| Beschreibung (Zeilensymbol, letztes der ersten Zeile) | **Beschreibung bearbeiten**: Öffnet ein Fenster, in dem du schreibst, worum es in dem Lorebook geht, siehe [unten](#description). |
| **Eintrag hinzufügen** | Fügt dem Lorebook einen Eintrag hinzu, siehe [Einträge & Aktivierung](entries.md). |
| **Vollbild-Editor** | Öffnet die Einträge des Lorebooks in einem Vollbildfenster mit Tabs, siehe [Im Vollbild bearbeiten](#editing-in-full-screen). Nur am Desktop. |
| **Suchen und Ersetzen** | Ändert einen Text im Namen, im Text und im Kommentar der Einträge des Lorebooks, siehe [Suchen und Ersetzen](entries.md#search-and-replace). |
| **Massenbearbeitung** | Öffnet alle Einträge des Lorebooks und seiner Unter-Lorebooks in einer Tabelle, siehe [Massenbearbeitung](#mass-edit). |
| Tags (Tag-Symbol, rechts neben **Suchen und Ersetzen**, zweite Zeile) | **Einträge taggen**: Versieht viele Einträge des ausgewählten Lorebooks auf einmal mit einem Tag, siehe [unten](#tagging-many-at-once). |
| **Aktivierung in der Vorschau anzeigen** | Zeigt, welche Einträge ein Durchgang mit einem von dir eingegebenen Text verwenden würde und warum, siehe [Aktivierung in der Vorschau anzeigen](entries.md#preview-activation). |
| **Aktualisieren** | Lädt die Einträge neu. |
| Suchfeld | Zeigt nur die Einträge an, in denen der Text vorkommt, siehe [Viele Einträge suchen und löschen](entries.md#searching-and-deleting-many-entries). |
| **Ausgewählte löschen** | Erscheint, wenn in der Liste Einträge ausgewählt sind; löscht sie nach einer Bestätigung. |

Unter der Werkzeugleiste stehen die Einstellungen des ausgewählten Lorebooks:

| Feld | |
|---|---|
| **Name** | Der Name des Lorebooks, der angezeigt wird, wenn du es für ein Buch oder als Unter-Lorebook auswählst. |
| **Unter-Lorebooks** | Andere Lorebooks, deren Einträge zu diesem hinzugenommen werden, siehe [unten](#sub-lorebooks). Klicke auf den Namen eines ausgewählten Unter-Lorebooks, um es zu öffnen. |
| **Tags** | Tags des gesamten Lorebooks; sie gelten als Tags jedes seiner Einträge, siehe [Tags](entries.md#tags). |
| **Scan-Tiefe** | `0` bis `5`: Wie oft der Inhalt der verwendeten Einträge nach den Filtern der anderen Einträge durchsucht wird, siehe [Von anderen Einträgen hinzugeholte Einträge](entries.md#entries-brought-in-by-other-entries). Sie gilt für die Einträge des Lorebooks, das ein Buch verwendet, und für die seiner Unter-Lorebooks, sofern ein Unter-Lorebook nicht eine eigene Tiefe hat (nächste Zeile). |
| **Scan-Tiefe als Unter-Lorebook** | Leer oder `0` bis `5`: die Scan-Tiefe für die Einträge dieses Lorebooks, solange es ein Unter-Lorebook des Lorebooks ist, das ein Buch verwendet. Leer bedeutet die Scan-Tiefe dieses Lorebooks, `0` bedeutet, dass die Einträge dieses Lorebooks nie über den Inhalt anderer gefunden werden. |
| **Inhaltseinstufung** | **Allgemein**, **Für Erwachsene** oder **Explizit**: wie explizit das Lorebook ist. Ein Modell, dessen Grenze für die Inhaltseinstufung niedriger liegt, erhält dieses Lorebook und seine Unter-Lorebooks nie, siehe [Inhaltseinstufungen](#content-ratings). |
| **Aktiviert** | Wenn das Häkchen entfernt ist, trägt das Lorebook nichts bei – weder seine Einträge noch die seiner Unter-Lorebooks. |
| **Mit anderen Benutzern teilen** | Wenn aktiviert, können andere Benutzer das Lorebook ansehen und eine Kopie importieren, siehe [unten](#sharing-a-lorebook). Bei einem neuen Lorebook ausgeschaltet. |

Unter den Einstellungen steht die [Beschreibung](#description) des Lorebooks, sofern es eine hat.

Der Rest des Editors ist die Liste der [Einträge](entries.md). Alle Änderungen werden gespeichert, während du sie vornimmst.

<a id="description"></a>

### Beschreibung

Die Beschreibung besteht aus ein paar Worten (oder Zeilen) über das Lorebook: um welche Welt es geht, wofür es gedacht ist, welches Buch es verwendet. Klicke in der ersten Zeile der Werkzeugleiste auf das Zeilensymbol, schreibe sie in das Fenster und bestätige; ein leerer Text entfernt sie. Hat ein Lorebook eine Beschreibung, wird sie in einer Zeile unter den Einstellungen angezeigt und mit Auslassungspunkten gekürzt, wo sie nicht hineinpasst; fahre mit dem Mauszeiger über die Zeile, um sie ganz zu lesen. Die Beschreibung wird mit dem Lorebook kopiert (Klonen, Export, Import, Backups) und ist der Text, den andere Benutzer neben dem Namen sehen, wenn du es teilst.

![Das Fenster mit der Beschreibung eines Lorebooks](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Ein Lorebook teilen

Aktiviere **Mit anderen Benutzern teilen**, und jeder andere Benutzer dieser Installation sieht das Lorebook unter **Von anderem Benutzer importieren** (die Import-Schaltfläche in der ersten Zeile der Werkzeugleiste), mit seinem Namen, seinem Autor (dein vollständiger Name oder dein Login, wenn du keinen hast) und seiner Beschreibung. Sie können eine Zeile öffnen, um die Einträge (und die Einträge der Unter-Lorebooks) zu lesen, und eine Kopie importieren. Entfernst du das Häkchen, verschwindet das Lorebook aus ihrer Liste; Kopien, die sie bereits angelegt haben, bleiben ihnen erhalten.

* Teilen bedeutet nur Lesezugriff. Niemand sonst kann dein Lorebook ändern, löschen oder in einem Buch verwenden; dein Lorebook bleibt deins, und du siehst es wie zuvor.
* Ein Import erzeugt **neue Lorebooks des anderen Benutzers**: das Lorebook und seine **geteilten** Unter-Lorebooks, egal wie tief verschachtelt, mit ihren Einträgen, Tags und Beschreibungen, verknüpft wie bei dir. Die Kopien sind privat (nicht geteilt); was du danach mit deinem Lorebook machst, wirkt sich nicht auf sie aus, und was sie ändern, wirkt sich nicht auf deines aus.
* **Nur Unter-Lorebooks, die selbst geteilt sind, werden angezeigt und kopiert.** Ein Unter-Lorebook, das nicht geteilt ist, wird samt allem, was darunter liegt, weggelassen, auch ein geteiltes Lorebook darunter. Wenn du **Mit anderen Benutzern teilen** bei einem Lorebook aktivierst, das nicht geteilte Unter-Lorebooks hat, fragt dich eine Rückfrage, ob diese ebenfalls geteilt werden sollen: **Ja** teilt das Lorebook und alle diese Unter-Lorebooks (egal wie tief), **Nein** teilt nur das Lorebook, **Abbrechen** teilt nichts und lässt das Kästchen deaktiviert. Ein Unter-Lorebook, das du später hinzufügst, ist nicht geteilt, bis du es teilst.
* Wenn du das Häkchen entfernst, wird nur dieses Lorebook nicht mehr geteilt; seine Unter-Lorebooks bleiben geteilt (und erscheinen von selbst in der Liste der anderen), bis du auch bei ihnen das Häkchen entfernst.
* Gelöschte Lorebooks, die Arbeitskopien von Agenten und deine eigenen Lorebooks werden nicht aufgelistet, und für einen gelöschten Benutzer wird nichts aufgelistet.

Unter den Einstellungen wird die Schätzung der Tokens der aktivierten Einträge des Lorebooks angezeigt. Der Link **Mit Unterbüchern zählen** daneben addiert
die Tokens der aktivierten Einträge des Lorebooks und aller seiner Unter-Lorebooks, egal wie tief, und zeigt die Summe daneben an. Wie beim Schreiben einer
Geschichte wird ein deaktiviertes Unter-Lorebook samt den Lorebooks darunter weggelassen, und ein Lorebook, das an mehr als einer Stelle ein Unter-Lorebook ist, wird nur einmal gezählt.
Die Summe ist eine Zählung zum Zeitpunkt deines Klicks: Änderst du einen Eintrag, verschwindet sie; klicke erneut, um neu zu zählen.

Ein Lorebook eines Buchs, an dem ein Agent arbeitet, wird schreibgeschützt angezeigt (siehe [Agenten](../agents.md)), ohne **Eintrag hinzufügen**, **Suchen und Ersetzen**, **Massenbearbeitung**, **Lorebook löschen** und die Einstellungen; **Lorebook hinzufügen**, Import, Export und **Aktualisieren** bleiben erhalten, sodass du jederzeit ein weiteres Lorebook beginnen kannst.
<a id="mass-edit"></a>

## Massenbearbeitung

**Massenbearbeitung** öffnet ein Fenster mit allen Einträgen des ausgewählten Lorebooks **und seiner Unter-Lorebooks** (beliebig tief) in einer Tabelle,
sortiert nach der **Reihenfolge** der Einträge (Einträge mit gleicher Reihenfolge nach Lorebook, dann nach Name). Sie dient dazu, ein großes Lorebook aufzuräumen:

- Ändere das Kästchen *aktiviert*, den **Eintragsname**, die **Reihenfolge**, die **Tags**, den **Filtermodus**, den **Filter**, den **Einfügemodus**, die
  **Negativ-Tags**, den **Aktivierungskontext** mit seinen **Abschnitten**, den Bereich der Abschnitte (**Ab Nachricht** und **Bis Nachricht**, leer: keine Begrenzung) und
  die **Notiz** eines Eintrags direkt in der Tabelle, so wie im Editor. Jeder Eintrag ist eine Zeile; die Tabelle lässt sich nach unten scrollen (und zur Seite, wenn das
  Fenster schmal ist). Die Zeile springt an ihren neuen Platz, wenn du die Reihenfolge änderst. Der Text eines Eintrags wird in der Tabelle gekürzt; öffne den Eintrag im
  Lorebook, um ihn ganz zu lesen oder zu bearbeiten.
- Das Feld **Lorebook** einer Zeile gibt an, in welchem Lorebook der Eintrag liegt. Wähle ein anderes aus (das Lorebook selbst oder eines seiner Unter-Lorebooks), um den Eintrag dorthin zu verschieben.
- Um viele Einträge zu verschieben, hake sie an (das Kästchen in der Kopfzeile wählt alle aus), wähle unten **In Lorebook verschieben** und klicke auf **Markierte verschieben**.
- Um viele Einträge zu löschen, hake sie an und klicke auf **Markierte löschen**; du wirst einmal um Bestätigung gebeten, dann werden sie in den [Papierkorb](../trash.md) verschoben.
- Ein Lorebook, an dem ein Agent arbeitet, ist gesperrt: Seine Einträge sind ausgegraut und können nicht geändert oder verschoben werden, und es kann auch nichts hineinverschoben werden. Das wird für jedes Lorebook einzeln geprüft, ein Lorebook kann also frei sein, während eines seiner Unter-Lorebooks gesperrt ist (weil es von einem anderen Buch verwendet wird).
  **Aktualisieren** liest das Fenster neu ein, damit du siehst, ob eine Sperre aufgehoben wurde.

Das Lorebook im Editor wird aktualisiert, wenn du das Fenster nach einer Änderung schließt.

![Massenbearbeitung eines Lorebooks und seiner Unter-Lorebooks](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Im Vollbild bearbeiten

**Vollbild-Editor** (zweite Zeile der Werkzeugleiste) öffnet das ausgewählte Lorebook in einem Fenster, das den ganzen Bildschirm ausfüllt, damit du an langen Einträgen arbeiten kannst (die Schaltfläche zum Vergrößern in der Zeile eines Eintrags öffnet das Fenster direkt bei diesem Eintrag); der Tab *Lorebook* im Fenster eines Buchs hat dieselbe Schaltfläche, und zwar für das dort angezeigte Lorebook. Das Fenster trägt den Namen des Lorebooks als Titel. Es besteht aus Tabs, ähnlich wie beim [Story-Editor](../books/story-editor.md): Ziehe einen Tab neben oder unter einen anderen und verschiebe die Trennlinien zwischen ihnen.

![Der Vollbild-Editor für Lorebooks: die Liste der Einträge und zwei Einträge in Tabs](../../images/lorebook-fullscreen.png)

- Der Tab **Einträge** listet die Einträge auf, mit dem Suchfeld und den Tag- und Status-Filtern der Lorebook-Seite sowie **Eintrag hinzufügen**, **Massenbearbeitung**, **Einträge taggen**, **Aktivierung in der Vorschau anzeigen** und **Aktualisieren** (Massenbearbeitung und Tags zeigen ihre Änderungen auch in den geöffneten Tabs). Mit **Unter-Lorebooks einbeziehen** listet er auch die Einträge der [Unter-Lorebooks](#sub-lorebooks) auf, jeweils mit dem Namen ihres Lorebooks; **Eintrag hinzufügen** fügt den Eintrag dann dem Lorebook hinzu, das du daneben auswählst, und der Tab eines solchen Eintrags nennt sein Lorebook. Dieser Tab lässt sich nicht schließen. Jede Zeile hat drei Schaltflächen:
  - **Öffnen** (Stift-Symbol, auch per Doppelklick auf die Zeile) zeigt den Eintrag in dem Eintrags-Tab, den du zuletzt benutzt hast, oder öffnet, wenn es keinen gibt, einen in einer Spalte rechts neben der Liste;
  - **In neuem Tab öffnen** (Pfeil-Symbol) fügt einen Tab für den Eintrag hinzu, neben dem Eintrags-Tab, den du zuletzt benutzt hast;
  - **Löschen** (Papierkorb-Symbol) löscht den Eintrag nach einer Bestätigung und schließt seinen Tab.

  Ein Eintrag ist höchstens in einem Tab geöffnet: Öffnest du ihn erneut, wird der Tab angezeigt, den er schon hat.
- Ein **Eintrags-Tab** enthält von oben nach unten: **Name**, **Reihenfolge**, **Inhaltseinstufung** und **Aktiviert**; **Einstellungen**, ein Bereich zum Einklappen, mit den übrigen Einstellungen des Eintrags (Filtermodus und Filter, Einfügemodus, Aktivierungskontext und Teile, Tags und negative Tags, der Bereich der Teile, die Kontrollkästchen für die Rekursion und die Bedingung, siehe [Einträge & Aktivierung](entries.md)); dann die [Abschnitte](entries.md#sections) des Inhalts (die Tabs und **Abschnitt hinzufügen**) und den **Inhalt** des geöffneten Abschnitts in einem Markdown-Editor (jeder Tab merkt sich, ob er den Text, den Text mit der Vorschau oder die Vorschau zeigt, auch wenn das Fenster erneut geöffnet wird), und daneben die **Notiz**, wenn **Notiz anzeigen** angehakt ist. Das Auge öffnet die [Aktivierungsvorschau](entries.md#preview-activation) für diesen Eintrag. Die untere Zeile zeigt die geschätzten Tokens des Inhalts und, in Rot, was an seiner Vorlage nicht stimmt (er wird trotzdem gespeichert). Schließe einen Tab mit seinem **×**.

  ![Ein Eintrags-Tab mit zwei Abschnitten: Der zweite, Diary, mit der Einstufung Mature, ist geöffnet](../../images/lorebook-fullscreen-sections.png)

- **Bilder in Einträgen.** Füge ein Bild in den Inhalt ein, ziehe eines darauf oder wähle eines mit der Bild-Schaltfläche der Werkzeugleiste (PNG, JPEG, GIF oder WebP, bis 10 MB). Es wird bei deinen Dateien gespeichert (Tab *Ressourcen*), und der Inhalt erhält dort, wo der Cursor stand, eine Zeile wie `![Map](resource:…)`; die Vorschau zeigt das Bild, und der Text in Klammern ist seine Bildunterschrift. Lösche die Zeile, um das Bild aus dem Eintrag zu entfernen. Das Modell liest den Eintrag ohne diese Zeilen. Die Bilder selbst werden nur gesendet, wenn in den Einstellungen des Modells *Multimodal (nimmt Bilder an)* steht (siehe [Inferenzanbieter](../inference-providers.md)). Bilder wandern mit dem Lorebook: Ein Klon, eine Kopie eines geteilten Lorebooks, eine exportierte Lorebook-Datei und eine Buchsicherung mit ihren Dateien enthalten sie, und die Kopie bekommt eigene Bilder. Der SillyTavern-Export und die Buchexporte lassen sie weg. Der Tab *Lorebook* der Story zeigt sie unter dem Text des Eintrags. Wenn die Bilder gesendet werden, rechnet eine Generierung sie in den Platz des Prompts ein (die bisherige Story bekommt weniger Platz), in den *Token-Verbrauch* des Teils und in die Tokens des Eintrags in der *Lore-Nutzung*: Anthropic und Google zählen sie exakt, bei den anderen Modellen schätzt Marginalia etwa ein Token pro 750 Pixel des Bildes, so wie es gesendet wird (ein großes Bild wird zuvor auf 1568 Pixel an der längsten Seite verkleinert). Die Schätzungen des Lorebook-Editors, der Lorebook-Ansicht und der Aktivierungsvorschau zählen die Bilder genauso (als würde das Modell sie annehmen) und den Text ohne die Bildzeilen.
- **Zwischen Einträgen springen.** Klicke mit Strg (auf dem Mac Cmd) auf den Namen oder ein Schlüsselwort eines anderen Eintrags im Inhalt, im Text oder in der Vorschau, um diesen Eintrag in dem Tab zu öffnen, den du zuletzt benutzt hast; mit zusätzlich Shift öffnet er sich in einem neuen Tab. Die untere Zeile listet außerdem nach **Erwähnt in:** die Einträge auf, deren Inhalt diesen nennt; klicke auf einen, um ihn zu öffnen, mit Shift für einen neuen Tab. Ein Eintrag wird durch seinen Namen und durch die Wörter seines Filters genannt (jedes Schlüsselwort, der ganze Text eines *Text*-Filters, was ein regulärer Ausdruck trifft), als ganze Wörter und ohne Rücksicht auf Groß- und Kleinschreibung. Das entspricht ungefähr dem, was die [Rekursion](entries.md) verfolgt, ist aber nicht dasselbe: Die Rekursion findet ein Schlüsselwort auch innerhalb eines längeren Wortes, braucht alle Schlüsselwörter eines *AND*-Filters und prüft die Tags und die Bedingung.
- Die Vorschau zeigt jede Zeile des Textes in einer eigenen Zeile; die zwei Leerzeichen am Zeilenende, die Markdown verlangt, sind nicht nötig.
- Der Markdown-Editor hat eine Werkzeugleiste (fett, kursiv, durchgestrichen, eine Linie, Überschriften, Zitat, Code, Codeblock, Tabelle und die drei Arten von Listen) und rechts die Ansichten *Bearbeiten*, *Bearbeiten mit Vorschau* (die Voreinstellung) und *Vorschau*. Die üblichen Tastenkürzel funktionieren (Strg+B, Strg+I ...); Tab springt zum nächsten Feld, statt einzurücken. Was du tippst, wird gespeichert, wenn du kurz innehältst und wenn du den Editor verlässt.
- Die Kopfzeile zeigt die geschätzten Tokens der aktivierten Einträge, **Mit Unterbüchern zählen** und **Search and replace**, was den ersetzten Text auch in den geöffneten Tabs zeigt.

Alle Änderungen werden beim Bearbeiten gespeichert, deshalb geht mit **Schließen** nichts verloren. Das Fenster merkt sich für jedes Lorebook, wie du es verlassen hast: Beim nächsten Öffnen erscheint es mit denselben Einträgen in denselben Tabs, gleich angeordnet (inzwischen gelöschte Einträge fehlen). Die Lorebook-Seite zeigt die Einträge wieder an, wenn das Fenster geschlossen ist.

**Anderswo vorgenommene Änderungen.** Eine Änderung in einem Tab wird in den Eintrag so gespeichert, wie er in diesem Moment abgelegt ist; was also anderswo (Lorebook-Seite, Massenbearbeitung, anderes Fenster) in den *anderen* Feldern des Eintrags geändert wurde, bleibt erhalten, und der Tab zeigt es. Wurde der **Inhalt** oder die **Notiz** anderswo geändert, seit der Tab sie angezeigt hat, wird dein Text nicht darüber gespeichert: Die untere Zeile weist darauf hin, mit **Meinen Text behalten** (deinen trotzdem speichern) und **Den gespeicherten Text laden** (deinen verwerfen). Ein anderswo gelöschter Eintrag schließt seinen Tab. Das Fenster folgt auch dem, was gespeichert wird, solange es geöffnet ist: Wenn ein Agent oder ein anderes Fenster (ein anderer Browser-Tab, der Lorebook-Tab der Story) einen Eintrag speichert oder löscht, wird die Liste neu geladen, und der Tab dieses Eintrags zeigt ihn, wie er jetzt ist (der Tab eines gelöschten Eintrags wird geschlossen). Ein Tab, dessen Text auf **Meinen Text behalten** oder **Den gespeicherten Text laden** wartet, bleibt unverändert, bis du antwortest. Eine Änderung, die in derselben Sekunde gespeichert wird, in der du tippst, kann sich trotzdem überschneiden: Die untere Zeile fragt dann wie oben.

**Agenten.** Das Fenster wird nicht angeboten, solange ein Agent an einem Buch arbeitet, das das Lorebook verwendet. Startet ein Lauf, während das Fenster geöffnet ist, wird das Fenster bei deiner nächsten Änderung oder wenn du den Tab wechselst schreibgeschützt: Eine Leiste nennt den Agenten (und sagt, wenn deine letzte Änderung nicht gespeichert werden konnte). Pausiere oder beende den Lauf und klicke dann auf **Erneut prüfen**: Die Einträge werden so geladen, wie der Lauf sie hinterlassen hat, und du kannst wieder bearbeiten.

Die Erweiterungen [Lore Generator](../extensions/lore-generator.md) und [Lorebook VCS](../extensions/lorebook-vcs.md) funktionieren hier ebenfalls: Der Zauberstab befindet sich in den Zeilen der Liste und in der Namenszeile eines Eintrags-Tabs, das Revisionsfeld liegt über der Liste, und die Revisionsleiste eines Eintrags ist in seinem Tab.
<a id="tagging-many-at-once"></a>

## Viele auf einmal taggen

Die beiden Tag-Schaltflächen der Werkzeugleiste öffnen ein gemeinsames Fenster, in dem du einen Tag auf viele Elemente setzen oder von ihnen entfernen kannst: **Lorebooks taggen** listet
deine Lorebooks auf, **Einträge taggen** die Einträge des ausgewählten Lorebooks. Wähle den **Tag** (oder tippe einen neuen ein und drücke Enter);
die Liste zeigt jedes Element mit seinen Tags, und die Elemente mit dem gewählten Tag stehen zuerst, der Tag ist hervorgehoben. Die
Schaltflächen **+** und **-** einer Zeile wenden den Tag auf dieses Element an oder entfernen ihn; hake mehrere Elemente an (das Kästchen in der Kopfzeile hakt alle an) und
nutze unten **Den Tag auf die Markierten anwenden** oder **Den Tag von den Markierten entfernen**, um es für alle gemeinsam zu tun. Ein Element,
an dem gerade ein Agent arbeitet (ein Lorebook eines Buchs mit laufendem Agenten und damit auch alle seine Einträge), ist ausgegraut und kann nicht geändert werden,
bis der Lauf pausiert oder gestoppt wird. Das Fenster taggt auch [Bücher](../books/managing-books.md#tagging-many-books-at-once).
Die Tags, die es auf Einträge setzt, sind die gewöhnlichen, siehe [Tags](entries.md#tags); negative Tags werden am Eintrag selbst gesetzt.

![Die Einträge eines Lorebooks taggen](../../images/multi-tag-entries.png)

<a id="using-a-lorebook-in-a-book"></a>

## Ein Lorebook in einem Buch verwenden

Öffne das Buch und seinen Tab **Lorebook** und wähle das Lorebook im Feld **Lorebook** aus. Der Editor darunter zeigt das
Lorebook, sodass du beim Schreiben Einträge hinzufügen und ändern kannst. Leere das Feld, um ohne Lorebook zu schreiben.

Ein Buch verwendet ein Lorebook. Um mehrere zu verwenden, erstelle ein Lorebook, das sie als Unter-Lorebooks einbindet, und verwende dieses.

Dasselbe Lorebook kann von beliebig vielen Büchern verwendet werden. Änderungen daran wirken sich ab dem nächsten generierten Teil
auf alle aus; bereits geschriebene Teile behalten die Lore, mit der sie geschrieben wurden.

<a id="sub-lorebooks"></a>

## Unter-Lorebooks

**Unter-Lorebooks** bindet die Einträge anderer Lorebooks in dieses ein. Ein typischer Aufbau:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- Unter-Lorebooks können eigene Unter-Lorebooks haben; alle Ebenen werden eingebunden.
- Ein Lorebook kann Unter-Lorebook mehrerer Lorebooks sein. Wird es mehrfach erreicht, werden seine Einträge trotzdem
  nur einmal verwendet.
- Ein Lorebook kann sich nicht selbst einbinden, weder direkt noch über andere Lorebooks: Eine solche Auswahl wird mit
  *Das Unter-Lorebook kann nicht ausgewählt werden: Zyklus erkannt.* abgelehnt.
- Ein deaktiviertes Unter-Lorebook wird samt allem, was es einbindet, ausgelassen.

![Ein Lorebook mit zwei Unter-Lorebooks: die Tokens mit und ohne sie](../../images/lorebook-sub-lorebooks.png)

Die Einträge aller eingebundenen Lorebooks werden zusammengeführt und nach ihrer [Reihenfolge](entries.md#order-and-insertion) sortiert,
unabhängig davon, aus welchem Lorebook sie stammen.

<a id="content-ratings"></a>

## Inhaltseinstufungen

Manche Anbieter lehnen explizite Inhalte ab, oder du möchtest sie nicht dorthin senden, während ein Modell auf deinem eigenen Server
alles bekommen darf. Mit Inhaltseinstufungen kann ein Lorebook beides bedienen: Lege die expliziten Teile in eigene Unter-Lorebooks, stufe
sie ein und gib den Modellen eine Grenze.

- Jedes Lorebook hat eine **Inhaltseinstufung** im [Editor](#the-lorebook-editor): **Allgemein** (der Standard), **Für Erwachsene**
  oder **Explizit**.
- Jedes Modell hat eine **Grenze der Inhaltseinstufung** in seinen [Einstellungen](../inference-providers.md#adding-a-provider); leer
  bedeutet keine Grenze.
- Ein Modell bekommt nie ein Lorebook, das über seiner Grenze eingestuft ist, und auch nichts, was darunter hängt. Das gilt für jedes Unter-Lorebook
  darunter, egal wie tief, auch für eines, das Unter-Lorebook eines Lorebooks ist, das das Modell ebenfalls sieht.

Ein typischer Aufbau:

```
"Saga"                     General
 ├─ "Characters"           General    what everyone may read
 │   └─ "Characters (18+)" Explicit   the explicit side of the same people
 └─ "Places"               General
```

Ein Cloud-Modell mit der Grenze **Allgemein** schreibt mit *Saga*, *Characters* und *Places*; ein lokales Modell ohne Grenze
bekommt zusätzlich *Characters (18+)*.

Die Grenze gilt überall dort, wo Lore an ein Modell geht: bei der [Generierung](../books/story-editor.md), bei Zusammenfassungen, Annotationen und
Neufassungen, bei Templates, die einen Befehl ausführen, bei [Agenten](../agents.md#content-ratings) und bei den Erweiterungen, die Lore senden
(die Handlungsskizze, die Bild- und Manga-Generatoren, die Tracker, der Lore-Generator, Nebenanfragen, der Reviewer, der
SillyTavern-Konverter, der Conlang-Designer). Eine Erweiterung, die nur Lore senden würde, die das Modell nicht bekommen darf, sagt das
stattdessen. Ein Agent sieht nur das, was alle seine
Modelle bekommen dürfen: Die darüber liegenden Lorebooks stehen nicht in seinen Listen, seinen Suchen oder seinen Ersetzungen, und er kann sie nicht
über ihr Handle öffnen. Er kann auch kein Lorebook löschen oder zusammenführen, das solche Unter-Lorebooks hat.

Lore wandert nie in ein niedriger eingestuftes Lorebook als das, aus dem sie kommt: Das Verschieben, Kopieren oder Zusammenführen eines Eintrags oder eines
Lorebooks in ein niedriger eingestuftes wird abgelehnt, ändere also zuerst die Einstufung, wenn du es wirklich willst. Ein von einem Agenten kopiertes Lorebook
bekommt die Einstufung, die sein Original an der Stelle hatte (auch wenn es aus einem darüber liegenden Lorebook stammte). Die Einstufung wird bei
Klonen, Exporten, Importen, Backups und den Arbeitskopien von Agenten mitgenommen.

<a id="ratings-of-entries-and-sections"></a>

### Einstufungen von Einträgen und Abschnitten

Ein Eintrag kann eine eigene Inhaltseinstufung haben (die **Inhaltseinstufung** des Eintrags), und sein Inhalt kann in
[Abschnitte](entries.md#sections) mit jeweils eigener Einstufung aufgeteilt werden. So kann eine Figur eine allgemeine Beschreibung und einen expliziten
Abschnitt im selben Eintrag haben:

- Ein Modell bekommt nie einen Eintrag, der über seiner Grenze eingestuft ist.
- Von den übrigen Einträgen bekommt es nur die Abschnitte, die es darf: Ein Abschnitt zählt mit der höheren von seiner eigenen Einstufung und der
  des Eintrags. Ein Eintrag, dessen Abschnitte alle über der Grenze liegen, wird gar nicht gesendet (auch nicht als leerer Eintrag).
- Die Einstufung des Lorebooks zählt weiterhin zuerst: Ein Eintrag eines Lorebooks, das das Modell nicht bekommt, wird nie gesendet, egal wie
  seine eigene Einstufung ist.

<a id="disabling-and-deleting"></a>

## Deaktivieren und Löschen

Entferne das Häkchen bei **Aktiviert**, um ein Lorebook für eine Weile abzuschalten, zum Beispiel um zu sehen, wie sich ein Buch ohne es liest. Bücher behalten
es bei, und es wirkt wieder, wenn du das Häkchen setzt.

**Lorebook löschen** entfernt das Lorebook aus deinen Listen. Bücher, die es verwendet haben, bekommen seine Einträge nicht mehr, und Lorebooks,
die es als Unter-Lorebook eingebunden hatten, überspringen es. Die Daten bleiben in der Datenbank, bis ein Administrator
[Cleanup](../administration/cleanup.md) ausführt, und bis dahin kannst du das Lorebook aus dem [Papierkorb](../trash.md) wiederherstellen; Kopien in [Buch-Backups](../books/backups.md) und exportierten Dateien sind nicht
betroffen.
