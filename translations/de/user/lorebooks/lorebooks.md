---
label: Lorebooks erstellen
order: 100
---

# Lorebooks erstellen

<a id="the-lorebook-editor"></a>

## Der Lorebook-Editor

Öffnen Sie den Tab **Lorebooks**. Der Editor zeigt jeweils ein Lorebook an; wählen Sie es im Feld **Lorebook** ganz oben aus.
Lorebooks gehören zu Ihrem Konto: Andere Benutzer sehen sie nicht, es sei denn, Sie [teilen](#sharing-a-lorebook) eines.

Die Werkzeugleiste hat zwei Zeilen, die in einem schmalen Fenster auf weitere Zeilen umbrechen: die erste für die Lorebooks (**Lorebook** bis **Lorebooks taggen**), die zweite für die Einträge des ausgewählten Lorebooks (**Eintrag hinzufügen** bis **Aktualisieren**).

| Schaltfläche | |
|---|---|
| **Lorebook** | Wählt das Lorebook zum Bearbeiten aus. |
| **Nur Wurzel-Lorebooks** | Listet nur die Lorebooks auf, die kein Unter-Lorebook eines anderen sind (das ausgewählte Lorebook bleibt in der Liste). |
| **Lorebook hinzufügen** | Erstellt ein neues Lorebook namens *Neues Lorebook* und wählt es aus. |
| Clone (Symbol mit zwei Blättern) | Erstellt eine Kopie des ausgewählten Lorebooks: fragt nach dem Namen (dem des Originals mit *(Copy)*) und wählt die Kopie aus. Die Kopie hat dieselben Einträge (mit ihren Einstellungen, Tags und negativen Tags), Tags, die Beschreibung und die Daten von Erweiterungen. Die Unter-Lorebooks werden nicht kopiert, die Kopie verwendet dieselben. Das Original wird nicht verändert. |
| **Lorebook löschen** | Löscht das ausgewählte Lorebook (nach Bestätigung). |
| Import (Dateisymbol) | **Marginalia-Lorebook importieren**, **Aus SillyTavern importieren**, **Aus Archiv importieren** (eine ZIP-Datei mit `.md`-Dateien) oder **Von anderem Benutzer importieren** (ein Lorebook, das ein anderer Benutzer [teilt](#sharing-a-lorebook)), siehe [Import und Export](import-export.md). |
| Export (Dateisymbol) | Lädt das Lorebook samt seinen Unter-Lorebooks herunter, siehe [Import und Export](import-export.md#exporting). |
| Tags (Tag-Symbol) | **Lorebooks taggen**: versieht viele Lorebooks auf einmal mit einem Tag, siehe [unten](#tagging-many-at-once). Wird bei einem Lorebook, das in einem Buch geöffnet ist, nicht angezeigt. |
| Description (Zeilensymbol, das letzte der ersten Zeile) | **Beschreibung bearbeiten**: öffnet ein Fenster, in dem Sie festhalten, worum es im Lorebook geht, siehe [unten](#description). |
| **Eintrag hinzufügen** | Fügt dem Lorebook einen Eintrag hinzu, siehe [Einträge und Aktivierung](entries.md). |
| **Vollbild-Editor** | Öffnet die Einträge des Lorebooks in einem Vollbildfenster mit Tabs, siehe [Im Vollbild bearbeiten](#editing-in-full-screen). Nur am Desktop. |
| **Suchen und Ersetzen** | Ändert einen Text im Namen, Text und Kommentar der Einträge des Lorebooks, siehe [Suchen und Ersetzen](entries.md#search-and-replace). |
| **Massenbearbeitung** | Öffnet alle Einträge des Lorebooks und seiner Unter-Lorebooks in einer Tabelle, siehe [Massenbearbeitung](#mass-edit). |
| Tags (Tag-Symbol, rechts von **Suchen und Ersetzen**, zweite Zeile) | **Einträge taggen**: versieht viele Einträge des ausgewählten Lorebooks auf einmal mit einem Tag, siehe [unten](#tagging-many-at-once). |
| **Aktivierung in der Vorschau anzeigen** | Zeigt, welche Einträge ein Zug mit einem von Ihnen eingegebenen Text verwenden würde und warum, siehe [Vorschau der Aktivierung](entries.md#preview-activation). |
| **Aktualisieren** | Lädt die Einträge neu. |
| Suchfeld | Zeigt nur die Einträge an, die den Text enthalten, siehe [Viele Einträge suchen und löschen](entries.md#searching-and-deleting-many-entries). |
| **Ausgewählte löschen** | Erscheint, wenn in der Liste Einträge ausgewählt sind; löscht sie nach Bestätigung. |

Unter der Werkzeugleiste stehen die Einstellungen des ausgewählten Lorebooks:

| Feld | |
|---|---|
| **Name** | Der Name des Lorebooks, der angezeigt wird, wenn Sie es für ein Buch oder als Unter-Lorebook auswählen. |
| **Unter-Lorebooks** | Andere Lorebooks, deren Einträge zusammen mit diesem einbezogen werden, siehe [unten](#sub-lorebooks). Klicken Sie auf den Namen eines ausgewählten Unter-Lorebooks, um es zu öffnen. |
| **Tags** | Tags des gesamten Lorebooks; sie zählen als Tags jedes einzelnen seiner Einträge, siehe [Tags](entries.md#tags). |
| **Scan-Tiefe** | `0` bis `5`: wie oft der Inhalt der verwendeten Einträge nach den Filtern der anderen Einträge durchsucht wird, siehe [Von anderen Einträgen hereingeholte Einträge](entries.md#entries-brought-in-by-other-entries). Sie gilt für die Einträge des Lorebooks, das ein Buch verwendet, und für die seiner Unter-Lorebooks, sofern ein Unter-Lorebook keine eigene Tiefe hat (nächste Zeile). |
| **Scan-Tiefe als Unter-Lorebook** | Leer oder `0` bis `5`: die Scan-Tiefe für die Einträge dieses Lorebooks, solange es ein Unter-Lorebook desjenigen ist, das ein Buch verwendet. Leer bedeutet die Scan-Tiefe jenes Lorebooks, `0`, dass die Einträge dieses Lorebooks nie durch den Inhalt anderer gefunden werden. |
| **Inhaltseinstufung** | **Allgemein**, **Für Erwachsene** oder **Explizit**: wie explizit das Lorebook ist. Ein Modell, dessen Grenze für die Inhaltseinstufung niedriger liegt, erhält weder dieses Lorebook noch seine Unter-Lorebooks, siehe [Inhaltseinstufungen](#content-ratings). |
| **Aktiviert** | Ist das Häkchen nicht gesetzt, trägt das Lorebook nichts bei – weder seine Einträge noch die seiner Unter-Lorebooks. |
| **Mit anderen Benutzern teilen** | Ist das Häkchen gesetzt, können andere Benutzer das Lorebook ansehen und eine Kopie importieren, siehe [unten](#sharing-a-lorebook). Bei einem neuen Lorebook ist es nicht gesetzt. |

Unter den Einstellungen steht die [Beschreibung](#description) des Lorebooks, falls es eine hat.

Der Rest des Editors ist die Liste der [Einträge](entries.md). Alle Änderungen werden gespeichert, sobald Sie sie vornehmen.

<a id="description"></a>

### Beschreibung

Die Beschreibung besteht aus ein paar Wörtern (oder Zeilen) über das Lorebook: um welche Welt es geht, wozu es dient, welches Buch es verwendet. Klicken Sie auf das Zeilensymbol in der ersten Zeile der Werkzeugleiste, schreiben Sie die Beschreibung in das Fenster und bestätigen Sie; ein leerer Text entfernt sie. Ein Lorebook mit Beschreibung zeigt sie in einer Zeile unter seinen Einstellungen an, mit Auslassungspunkten abgeschnitten, wenn sie nicht hineinpasst; lassen Sie den Mauszeiger auf der Zeile ruhen, um den ganzen Text zu lesen. Die Beschreibung wird zusammen mit dem Lorebook kopiert (Klonen, Export, Import, Sicherungen) und ist der Text, den andere Benutzer neben seinem Namen sehen, wenn Sie es teilen.

![Das Fenster für die Beschreibung eines Lorebooks](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Ein Lorebook teilen

Setzen Sie das Häkchen bei **Mit anderen Benutzern teilen**, und jeder andere Benutzer dieser Installation sieht das Lorebook unter **Von anderem Benutzer importieren** (die Import-Schaltfläche in der ersten Zeile der Werkzeugleiste), mit seinem Namen, seinem Autor (Ihrem vollständigen Namen oder, falls Sie keinen haben, Ihrem Anmeldenamen) und seiner Beschreibung. Die anderen können eine Zeile aufklappen, um die Einträge (und die Einträge der Unter-Lorebooks) zu lesen, und eine Kopie importieren. Entfernen Sie das Häkchen, verschwindet das Lorebook aus ihrer Liste; bereits angefertigte Kopien bleiben ihnen erhalten.

* Teilen bedeutet nur Lesen. Niemand sonst kann Ihr Lorebook ändern, löschen oder in einem Buch verwenden; Ihr Lorebook bleibt Ihres, und Sie sehen es wie zuvor.
* Ein Import erzeugt **neue Lorebooks des anderen Benutzers**: das Lorebook und seine **geteilten** Unter-Lorebooks, beliebig tief verschachtelt, mit ihren Einträgen, Tags und Beschreibungen, so verknüpft wie bei Ihnen. Die Kopien sind privat (nicht geteilt), was Sie danach mit Ihrem Lorebook tun, erreicht sie nicht, und was die anderen ändern, erreicht Ihres nicht.
* **Nur Unter-Lorebooks, die selbst geteilt sind, werden angezeigt und kopiert.** Ein nicht geteiltes Unter-Lorebook wird zusammen mit allem darunter ausgelassen, auch mit einem geteilten Lorebook darunter. Wenn Sie **Mit anderen Benutzern teilen** bei einem Lorebook ankreuzen, das nicht geteilte Unter-Lorebooks hat, werden Sie gefragt, ob diese ebenfalls geteilt werden sollen: **Ja** teilt das Lorebook und alle diese (beliebig tief), **Nein** teilt nur das Lorebook, **Abbrechen** teilt nichts und lässt das Kästchen leer. Ein Unter-Lorebook, das Sie später hinzufügen, wird erst geteilt, wenn Sie es selbst teilen.
* Wenn Sie das Häkchen entfernen, wird nur das Teilen dieses Lorebooks beendet; seine Unter-Lorebooks bleiben geteilt (und erscheinen eigenständig in der Liste der anderen), bis Sie auch bei ihnen das Häkchen entfernen.
* Gelöschte Lorebooks, die Arbeitskopien von Agenten und Ihre eigenen Lorebooks werden nicht aufgelistet, und für einen gelöschten Benutzer wird nichts aufgelistet.

Unter den Einstellungen wird die geschätzte Zahl der Tokens der aktivierten Einträge des Lorebooks angezeigt. Der Link **Mit Unterbüchern zählen** daneben addiert
die Tokens der aktivierten Einträge des Lorebooks und aller seiner Unter-Lorebooks, beliebig tief, und zeigt die Summe daneben an. Wie beim
Schreiben einer Geschichte wird ein deaktiviertes Unter-Lorebook zusammen mit den Lorebooks darunter ausgelassen, und ein Lorebook, das an mehr als einer Stelle Unter-Lorebook ist, zählt nur einmal.
Die Summe ist eine Zählung zum Zeitpunkt Ihres Klicks: Ändern Sie einen Eintrag, verschwindet sie; klicken Sie erneut, um neu zu zählen.

Ein Lorebook eines Buchs, an dem ein Agent arbeitet, wird schreibgeschützt angezeigt (siehe [Agenten](../agents.md)), ohne **Eintrag hinzufügen**, **Suchen und Ersetzen**, **Massenbearbeitung**, **Lorebook löschen** und die Einstellungen; **Lorebook hinzufügen**, Import, Export und **Aktualisieren** bleiben erhalten, sodass Sie jederzeit ein weiteres Lorebook beginnen können.
<a id="mass-edit"></a>

## Massenbearbeitung

**Massenbearbeitung** öffnet ein Fenster mit allen Einträgen des ausgewählten Lorebooks **und seiner Unter-Lorebooks** (in beliebiger Tiefe) in einer einzigen Tabelle,
sortiert nach der **Reihenfolge** der Einträge (Einträge mit derselben Reihenfolge nach Lorebook, dann nach Name). Sie dient dazu, ein großes Lorebook aufzuräumen:

- Ändern Sie das Kästchen *enabled*, den **Eintragsname**, die **Reihenfolge**, die **Tags**, den **Filtermodus**, das **Filtering**, den **Einfügemodus**, die
  **Negative Tags**, den **Activation Context** mit seinen **Abschnitte**, den Bereich der Abschnitte (**Ab Nachricht** und **Bis Nachricht**, leer: keine Begrenzung) und
  die **Notiz** eines Eintrags direkt in der Tabelle, wie im Editor. Jeder Eintrag ist eine Zeile; die Tabelle lässt sich nach unten scrollen (und zur Seite, wenn das
  Fenster schmal ist). Wenn Sie die Reihenfolge ändern, rückt die Zeile an ihre neue Position. Der Text eines Eintrags wird in der Tabelle gekürzt angezeigt; öffnen Sie den Eintrag im
  Lorebook, um ihn vollständig zu lesen oder zu bearbeiten.
- Das Feld **Lorebook** einer Zeile gibt an, in welchem Lorebook sich der Eintrag befindet. Wählen Sie ein anderes aus (das Lorebook selbst oder eines seiner Unter-Lorebooks), um den Eintrag dorthin zu verschieben.
- Um viele Einträge zu verschieben, haken Sie sie an (das Kästchen in der Kopfzeile hakt alle an), wählen Sie unten **In Lorebook verschieben** aus und klicken Sie auf **Markierte verschieben**.
- Um viele Einträge zu löschen, haken Sie sie an und klicken Sie auf **Markierte löschen**; es wird einmal nachgefragt, dann werden sie in den [Papierkorb](../trash.md) verschoben.
- Ein Lorebook, an dem ein Agent arbeitet, ist gesperrt: Seine Einträge sind ausgegraut und können weder geändert noch verschoben werden, und es kann auch nichts
  hineinverschoben werden. Dies wird für jedes Lorebook einzeln geprüft, sodass ein Lorebook frei sein kann, während eines seiner Unter-Lorebooks gesperrt ist (weil es von einem anderen Buch verwendet wird).
  **Aktualisieren** liest das Fenster neu ein, damit Sie sehen, ob eine Sperre aufgehoben wurde.

Das Lorebook im Editor wird aktualisiert, wenn das Fenster nach einer Änderung geschlossen wird.

![Massenbearbeitung eines Lorebooks und seiner Unter-Lorebooks](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Bearbeiten im Vollbild

**Vollbild-Editor** (zweite Zeile der Symbolleiste) öffnet das ausgewählte Lorebook in einem Fenster, das den Bildschirm ausfüllt, um an langen Einträgen zu arbeiten (die Schaltfläche zum Vergrößern in der Zeile eines Eintrags öffnet das Fenster bei diesem Eintrag). Der Tab *Lorebook* im Fenster eines Buchs hat dieselbe Schaltfläche für das dort angezeigte Lorebook. Als Titel trägt das Fenster den Namen des Lorebooks. Es besteht aus Tabs wie der [Story-Editor](../books/story-editor.md): Ziehe einen Tab, um ihn neben oder unter einen anderen zu setzen, und ziehe an den Trennlinien zwischen ihnen.

![Der Lorebook-Editor im Vollbild: die Liste der Einträge und zwei in Tabs geöffnete Einträge](../../images/lorebook-fullscreen.png)

- Der Tab **Einträge** listet die Einträge auf, mit dem Suchfeld und den Tag- und Statusfiltern der Lorebook-Seite, **Eintrag hinzufügen**, **Massenbearbeitung**, **Einträge taggen**, **Aktivierung in der Vorschau anzeigen** und **Aktualisieren** (Massenbearbeitung und Tags zeigen ihre Änderungen auch in den offenen Tabs). Mit **Unter-Lorebooks einbeziehen** listet er auch die Einträge der [Unter-Lorebooks](#sub-lorebooks) auf, jeden mit dem Namen seines Lorebooks. **Eintrag hinzufügen** fügt den Eintrag dann dem Lorebook hinzu, das daneben ausgewählt ist, und der Tab eines solchen Eintrags nennt sein Lorebook. Dieser Tab lässt sich nicht schließen. Jede Zeile hat drei Schaltflächen:
  - **Öffnen** (Stiftsymbol, auch per Doppelklick auf die Zeile) zeigt den Eintrag in dem Eintrags-Tab, den du zuletzt benutzt hast, oder öffnet, wenn es keinen gibt, einen in einer Spalte rechts von der Liste;
  - **In neuem Tab öffnen** (Pfeilsymbol) fügt neben dem zuletzt benutzten Eintrags-Tab einen Tab für den Eintrag hinzu;
  - **Löschen** (Papierkorbsymbol) löscht den Eintrag nach einer Bestätigung und schließt seinen Tab.

  Ein Eintrag ist höchstens in einem Tab geöffnet: Öffnest du ihn erneut, wird der Tab angezeigt, den er bereits hat.
- Ein **Eintrags-Tab** enthält von oben nach unten: den **Name**, die **Reihenfolge**, die **Inhaltseinstufung** und **Aktiviert**; **Einstellungen**, ein einklappbares Feld mit den übrigen Einstellungen des Eintrags (Filtermodus und Filter, Einfügemodus, Aktivierungskontext und -teile, Tags und negative Tags, der Bereich der Teile, die Kontrollkästchen zur Rekursion und die Bedingung, siehe [Einträge & Aktivierung](entries.md)); dann die [Abschnitte](entries.md#sections) des Inhalts (die Tabs und **Abschnitt hinzufügen**) und den **Inhalt** des geöffneten Abschnitts in einem Markdown-Editor (jeder Tab merkt sich, ob er den Text, den Text und die Vorschau oder nur die Vorschau zeigt, auch wenn das Fenster erneut geöffnet wird), sowie daneben die **Notiz**, wenn **Notiz anzeigen** angehakt ist. Das Augensymbol öffnet die [Aktivierungsvorschau](entries.md#preview-activation) für diesen Eintrag. Die unterste Zeile zeigt die geschätzten Tokens des Inhalts und in Rot, was mit seiner Vorlage nicht stimmt (gespeichert wird er trotzdem). Einen Tab schließt du mit seinem **×**.

  ![Ein Eintrags-Tab mit zwei Abschnitten: Der zweite, Diary, mit der Einstufung Mature, ist geöffnet](../../images/lorebook-fullscreen-sections.png)

- **Bilder in Einträgen.** Füge ein Bild in den Inhalt ein, ziehe eines darauf oder wähle eines mit der Bild-Schaltfläche der Symbolleiste aus (PNG, JPEG, GIF oder WebP, bis zu 10 MB). Es wird bei deinen Dateien gespeichert (Tab *Ressourcen*), und der Inhalt erhält dort, wo der Cursor war, eine Zeile wie `![Map](resource:…)`. Die Vorschau zeigt das Bild, und der Text in Klammern ist seine Bildunterschrift. Lösche die Zeile, um das Bild aus dem Eintrag zu entfernen. Das Modell liest den Eintrag ohne diese Zeilen. Die Bilder selbst werden nur gesendet, wenn in den Einstellungen des Modells *Multimodal (nimmt Bilder an)* steht (siehe [Inferenzanbieter](../inference-providers.md)). Bilder wandern mit dem Lorebook mit: Ein Klon, eine Kopie eines geteilten Lorebooks, eine exportierte Lorebook-Datei und eine Buchsicherung mit ihren Dateien enthalten sie, und die Kopie erhält eigene Bilder. Der SillyTavern-Export und die Buchexporte lassen sie weg. Der Tab *Lorebook* der Story zeigt sie unter dem Text des Eintrags. Wenn die Bilder gesendet werden, berücksichtigt eine Generierung sie beim Platz im Prompt (für die bisherige Story bleibt weniger Platz), beim *Token-Verbrauch* des Teils und bei den Tokens des Eintrags in der *Lore-Nutzung*: Anthropic und Google zählen sie exakt, bei den anderen Modellen schätzt Marginalia etwa ein Token je 750 Pixel des Bildes, so wie es gesendet wird (ein großes Bild wird vorher auf 1568 Pixel an seiner längsten Seite verkleinert). Die Schätzungen des Lorebook-Editors, der Lorebook-Ansicht und der Aktivierungsvorschau zählen die Bilder auf dieselbe Weise (als ob das Modell sie annähme) und den Text ohne die Bildzeilen.
- **Zwischen Einträgen springen.** Klicke mit Ctrl (auf dem Mac mit Cmd) auf den Namen oder ein Schlüsselwort eines anderen Eintrags im Inhalt, im Text oder in der Vorschau, um diesen Eintrag in dem zuletzt benutzten Tab zu öffnen; hältst du zusätzlich Shift gedrückt, öffnet er sich in einem neuen Tab. Die unterste Zeile listet außerdem nach **Erwähnt in:** die Einträge auf, deren Inhalt diesen Eintrag nennt. Klicke auf einen, um ihn zu öffnen, oder mit Shift für einen neuen Tab. Genannt wird ein Eintrag durch seinen Namen und durch die Wörter seines Filters (jedes Schlüsselwort, der gesamte Text eines *Text*-Filters, die Treffer eines regulären Ausdrucks), jeweils als ganze Wörter und unabhängig von Groß- und Kleinschreibung. Das kommt dem nahe, was die [Rekursion](entries.md) verfolgt, ist aber nicht dasselbe: Die Rekursion findet ein Schlüsselwort auch innerhalb eines längeren Worts, verlangt alle Schlüsselwörter eines *AND*-Filters und prüft die Tags und die Bedingung.
- Der Markdown-Editor hat eine Symbolleiste (fett, kursiv, durchgestrichen, eine Linie, Überschriften, Zitat, Code, Codeblock, Tabelle und die drei Arten von Listen) und rechts die Ansichten *edit*, *edit with preview* (die Voreinstellung) und *preview*. Die üblichen Tasten funktionieren (Ctrl+B, Ctrl+I...); Tab springt zum nächsten Feld, statt einzurücken. Was du tippst, wird gespeichert, sobald du kurz mit dem Tippen aufhörst und wenn du den Editor verlässt.
- Die Kopfzeile zeigt die geschätzten Tokens der aktivierten Einträge, **Mit Unterbüchern zählen** und **Search and replace**, das den ersetzten Text auch in den offenen Tabs anzeigt.

Alle Änderungen werden sofort gespeichert, sodass bei **Schließen** nichts verloren geht. Das Fenster merkt sich für jedes Lorebook, wie du es verlassen hast: Beim nächsten Mal öffnet es sich mit denselben Einträgen in denselben Tabs und in derselben Anordnung (inzwischen gelöschte Einträge werden ausgelassen). Die Lorebook-Seite zeigt die Einträge wieder an, wenn das Fenster geschlossen wird.

**Änderungen von anderer Stelle.** Eine Änderung in einem Tab wird in den Eintrag gespeichert, so wie er in diesem Moment abgelegt ist. Was anderswo (Lorebook-Seite, Massenbearbeitung, ein anderes Fenster) in den *anderen* Feldern des Eintrags geändert wurde, bleibt also erhalten, und der Tab zeigt es an. Wurde der **Inhalt** oder die **Notiz** anderswo geändert, seit der Tab sie angezeigt hat, wird dein Text nicht darübergespeichert: Die unterste Zeile weist darauf hin und bietet **Meinen Text behalten** (deinen trotzdem speichern) und **Den gespeicherten Text laden** (deinen verwerfen). Wird ein Eintrag anderswo gelöscht, schließt sich sein Tab.
Das Fenster verfolgt auch, was gespeichert wird, während es geöffnet ist: Wenn ein Agent oder ein anderes Fenster (ein anderer Browser-Tab, der Lorebook-Tab der Story) einen Eintrag speichert oder löscht, wird die Liste neu geladen, und der Tab dieses Eintrags zeigt ihn so, wie er jetzt ist (der Tab eines gelöschten Eintrags schließt sich). Ein Tab, dessen Text auf **Meinen Text behalten** oder **Den gespeicherten Text laden** wartet, bleibt unverändert, bis du antwortest. Eine Änderung, die in derselben Sekunde gespeichert wird, in der du tippst, kann sich trotzdem damit überschneiden: Die unterste Zeile fragt dann wie oben beschrieben nach.

**Agenten.** Das Fenster wird nicht angeboten, während ein Agent an einem Buch arbeitet, das das Lorebook verwendet. Startet ein Lauf, während das Fenster geöffnet ist, wird es bei deiner nächsten Änderung oder beim Wechseln der Tabs schreibgeschützt: Eine Leiste nennt den Agenten (und sagt dir, falls deine letzte Änderung nicht gespeichert werden konnte). Pausiere oder stoppe den Lauf und klicke dann auf **Erneut prüfen**: Die Einträge werden so geladen, wie der Lauf sie hinterlassen hat, und du kannst wieder bearbeiten.

Die Erweiterungen [Lore Generator](../extensions/lore-generator.md) und [Lorebook VCS](../extensions/lorebook-vcs.md) funktionieren auch hier: Der Zauberstab befindet sich in den Zeilen der Liste und in der Namenszeile eines Eintrags-Tabs, das Revisionsfeld liegt über der Liste, und die Revisionsleiste eines Eintrags ist in seinem Tab.
<a id="tagging-many-at-once"></a>

## Viele auf einmal taggen

Die zwei Tag-Schaltflächen der Werkzeugleiste öffnen ein Fenster, das einen Tag auf viele Elemente anwendet oder ihn von ihnen entfernt: **Lorebooks taggen** listet
deine Lorebooks auf, **Einträge taggen** die Einträge des ausgewählten Lorebooks. Wähle den **Tag** aus (oder tippe einen neuen ein und drücke Enter);
die Liste zeigt jedes Element mit seinen Tags, und die Elemente, die den gewählten Tag haben, stehen zuerst, wobei der Tag hervorgehoben ist. Die
Schaltflächen **+** und **-** einer Zeile wenden den Tag auf dieses Element an oder entfernen ihn; hake mehrere Elemente an (das Kästchen in der Kopfzeile hakt alle an) und
verwende unten **Den Tag auf die Markierten anwenden** oder **Den Tag von den Markierten entfernen**, um das für alle zu tun. Ein Element,
an dem ein Agent arbeitet (ein Lorebook eines Buchs mit laufendem Agenten und damit alle seine Einträge), ist ausgegraut und kann nicht geändert werden,
bis der Lauf pausiert oder gestoppt ist. Das Fenster taggt auch [Bücher](../books/managing-books.md#tagging-many-books-at-once).
Die Tags, die es auf Einträge setzt, sind die gewöhnlichen, siehe [Tags](entries.md#tags); negative Tags werden am Eintrag selbst gesetzt.

![Die Einträge eines Lorebooks taggen](../../images/multi-tag-entries.png)

<a id="using-a-lorebook-in-a-book"></a>

## Ein Lorebook in einem Buch verwenden

Öffne das Buch und seinen Tab **Lorebook** und wähle das Lorebook im Feld **Lorebook** aus. Der Editor darunter zeigt das
Lorebook, sodass du beim Schreiben Einträge hinzufügen und ändern kannst. Leere das Feld, um ohne Lorebook zu schreiben.

Ein Buch verwendet genau ein Lorebook. Um mehrere zu verwenden, lege ein Lorebook an, das sie als Unter-Lorebooks einschließt, und verwende dieses.

Dasselbe Lorebook kann von beliebig vielen Büchern verwendet werden. Änderungen daran wirken sich bei allen ab dem nächsten
generierten Teil aus; bereits geschriebene Teile behalten die Lore, mit der sie geschrieben wurden.

<a id="sub-lorebooks"></a>

## Unter-Lorebooks

**Unter-Lorebooks** schließt die Einträge anderer Lorebooks in dieses ein. Ein typischer Aufbau:

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- Unter-Lorebooks können eigene Unter-Lorebooks haben; alle Ebenen werden eingeschlossen.
- Ein Lorebook kann Unter-Lorebook mehrerer Lorebooks sein. Wird es mehr als einmal erreicht, werden seine Einträge trotzdem
  nur einmal verwendet.
- Ein Lorebook kann sich nicht selbst einschließen, weder direkt noch über andere Lorebooks: Eine solche Auswahl wird mit
  *Das Unter-Lorebook kann nicht ausgewählt werden: Zyklus erkannt.* abgelehnt.
- Ein deaktiviertes Unter-Lorebook wird zusammen mit allem, was es einschließt, ausgelassen.

![Ein Lorebook mit zwei Unter-Lorebooks: die Tokens mit und ohne sie](../../images/lorebook-sub-lorebooks.png)

Die Einträge aller eingeschlossenen Lorebooks werden zusammengeführt und nach ihrer [Reihenfolge](entries.md#order-and-insertion) sortiert,
unabhängig davon, aus welchem Lorebook sie stammen.

<a id="content-ratings"></a>

## Inhaltseinstufungen

Manche Anbieter lehnen explizite Inhalte ab, oder du möchtest sie ihnen nicht schicken, während ein Modell auf deinem eigenen Server
alles bekommen darf. Mit Inhaltseinstufungen kann ein Lorebook beidem dienen: Bewahre die expliziten Teile in eigenen Unter-Lorebooks auf, stufe
sie ein und gib den Modellen eine Grenze.

- Jedes Lorebook hat im [Editor](#the-lorebook-editor) eine **Inhaltseinstufung**: **Allgemein** (der Standard), **Für Erwachsene**
  oder **Explizit**.
- Jedes Modell hat in seinen [Einstellungen](../inference-providers.md#adding-a-provider) eine **Grenze der Inhaltseinstufung**; leer
  bedeutet keine Grenze.
- Ein Modell bekommt nie ein Lorebook, das über seiner Grenze eingestuft ist, und auch nichts, was unter diesem Lorebook liegt. Das gilt für jedes Unter-Lorebook
  darunter, egal wie tief, auch für eines, das zugleich Unter-Lorebook eines Lorebooks ist, das das Modell sieht.

Ein typischer Aufbau:

```
"Saga"                     General
 ├─ "Characters"           General    what everyone may read
 │   └─ "Characters (18+)" Explicit   the explicit side of the same people
 └─ "Places"               General
```

Ein Cloud-Modell mit der Grenze **Allgemein** schreibt mit *Saga*, *Characters* und *Places*; ein lokales Modell ohne Grenze
bekommt zusätzlich *Characters (18+)*.

Die Grenze zählt überall, wo Lore an ein Modell geht: bei der [Generierung](../books/story-editor.md), bei Zusammenfassungen, Anmerkungen und
Neuentwürfen, bei Vorlagen, die einen Befehl ausführen, bei [Agenten](../agents.md#content-ratings) und bei den Erweiterungen, die Lore senden
(die Handlungsbogen-Gliederung, die Bild- und Manga-Generatoren, die Tracker, der Lore-Generator, Nebenabfragen, der Reviewer, der
SillyTavern-Konverter, der Conlang-Designer). Eine Erweiterung, die nur Lore senden würde, die das Modell nicht bekommen darf, sagt das
stattdessen. Ein Agent sieht nur, was alle seine
Modelle bekommen dürfen: Die darüber liegenden Lorebooks stehen nicht in seinen Listen, Suchen oder Ersetzungen, und er kann sie nicht
über ihr Handle öffnen. Er kann auch kein Lorebook löschen oder zusammenführen, das solche Unter-Lorebooks hat.

Lore wandert nie in ein Lorebook, das niedriger eingestuft ist als das, aus dem sie stammt: Das Verschieben, Kopieren oder Zusammenführen eines Eintrags oder eines
Lorebooks in ein niedriger eingestuftes wird abgelehnt, ändere also zuerst die Einstufung, wenn du das wirklich willst. Ein von einem Agenten kopiertes Lorebook
bekommt die Einstufung, die sein Original dort hatte, wo es war (auch wenn sie von einem Lorebook darüber kam). Die Einstufung geht mit
in Klone, Exporte, Importe, Backups und Arbeitskopien von Agenten.

<a id="ratings-of-entries-and-sections"></a>

### Einstufungen von Einträgen und Abschnitten

Ein Eintrag kann eine eigene Inhaltseinstufung haben (die **Inhaltseinstufung** des Eintrags), und sein Inhalt kann in
[Abschnitte](entries.md#sections) unterteilt werden, jeder mit einer Einstufung. So kann eine Figur im selben Eintrag eine allgemeine Beschreibung und einen expliziten
Abschnitt haben:

- Ein Modell bekommt nie einen Eintrag, der über seiner Grenze eingestuft ist.
- Von den anderen Einträgen bekommt es nur die Abschnitte, die es darf: Ein Abschnitt zählt mit der höheren Einstufung aus seiner eigenen und der des
  Eintrags. Ein Eintrag, dessen Abschnitte alle über der Grenze liegen, wird gar nicht gesendet (auch nicht als leerer Eintrag).
- Die Einstufung des Lorebooks zählt weiterhin zuerst: Ein Eintrag eines Lorebooks, das das Modell nicht bekommt, wird nie gesendet, egal
  wie er selbst eingestuft ist.

<a id="disabling-and-deleting"></a>

## Deaktivieren und löschen

Entferne das Häkchen bei **Aktiviert**, um ein Lorebook eine Weile auszuschalten, zum Beispiel um zu sehen, wie sich ein Buch ohne es liest. Bücher verwenden es
weiterhin, und es funktioniert wieder, wenn du das Häkchen setzt.

**Lorebook löschen** entfernt das Lorebook aus deinen Listen. Bücher, die es verwendet haben, bekommen seine Einträge nicht mehr, und Lorebooks,
die es als Unter-Lorebook eingeschlossen haben, überspringen es. Die Daten bleiben in der Datenbank, bis ein Administrator die
[Bereinigung](../administration/cleanup.md) ausführt, und bis dahin kannst du das Lorebook aus dem [Papierkorb](../trash.md) wiederherstellen; Kopien in [Buch-Backups](../books/backups.md) und exportierten Dateien sind nicht
betroffen.
