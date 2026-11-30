---
label: Übersetzer für echte Sprachen
order: 3
---

# Übersetzer für echte Sprachen

Damit sprechen die Figuren deiner Geschichte eine **echte Sprache**: Eine Geschichte, die in Japan spielt, kannst du zusammen mit dem Modell auf Englisch schreiben, und die direkte Rede der Figuren wird zu
authentischem Japanisch (Kana und Kanji oder Romaji), wobei das Englische dahinter erhalten bleibt. Es ist der [Conlang Translator](conlang-translator.md) für eine Sprache, die es wirklich gibt: dieselbe Idee und dieselben
Bildschirme, nur ohne Lexikon.

!!!
Der Text der Geschichte enthält die **Übersetzung**. Alles, was die Geschichte einem Modell vorliest (die nächste Generierung, die Zusammenfassungen, der Scan der Lorebooks, die Anmerkungen, die anderen Erweiterungen),
liest das **Englische**, aus dem die Rede übersetzt wurde. Du schreibst und lenkst die Geschichte also auf Englisch. Ein Klick auf eine übersetzte Rede zeigt das Englische.
!!!

!!!warning In Arbeit
Die Übersetzung von Teilen, Bereichen und Sätzen, die Einstellungen, der Tab des Buches, der Viewer, der Export und die [Befehle](#commands) sind vorhanden. Ein zweiter Durchgang, der die Übersetzung überarbeitet,
mehrere echte Sprachen in einem Buch und eine Sprache pro Figur sind es nicht, siehe [Einschränkungen](#limits).
!!!

<a id="the-idea"></a>

## Die Idee

1. Eine **Sprache** ist ein kurzer Satz von Regeln für den Übersetzer: die **Schrift** (Kana und Kanji, nur Kana, Romaji), ob die **Höflichkeitssuffixe** von Namen geschrieben werden, wie die
   **Sprachebene** aus der Beziehung zwischen Sprecher und Zuhörer gewählt wird, wie **Namen** geschrieben werden, und alles andere, was eingehalten werden soll. Das Modell kennt die Sprache selbst, deshalb
   gibt es kein Lexikon. Sprachen werden einmal in deinen Einstellungen gespeichert, und beliebig viele Bücher nutzen sie.
2. Ein **Buch** (oder ein Ordner mit Büchern) wählt seine Sprache. Ein Teil wird **von Hand** über sein Menü übersetzt, **von selbst**, wenn er endgültig ist, oder **ein ganzer Bereich auf einmal**.
3. Eine Anfrage an das Modell pro Teil ordnet jede direkte Rede ein (wird sie in der Sprache oder auf Englisch gesagt, von dieser Figur, und vom Zuhörer verstanden?) und übersetzt die Rede, die in der Sprache
   gesagt wird, in der Stimme und der Sprachebene, die die Figur und die Beziehung verlangen.
4. Das Englische wird aufbewahrt (in den Daten des Buches, als *Quelle* der Rede) und von jedem Modell gelesen. Die Übersetzung ist das Original: Was du darin von Hand änderst, bleibt, und ein Teil, den du
   bearbeitest, wird nie hinter deinem Rücken überschrieben.

Die Erweiterung prüft, was sie kostenlos prüfen kann: Die zitierte Rede muss im Teil vorkommen, die Sprache muss die des Buches sein, und die Übersetzung muss in der **Schrift** stehen, die du verlangt hast (eine
Romaji-Übersetzung mit Kanji darin oder eine reine Kana-Übersetzung mit Kanji wird behalten und *gemeldet*). Das Japanische selbst kann sie nicht prüfen: Lies vor einem langen Durchlauf ein paar Teile.

<a id="languages"></a>

## Sprachen

Eine Sprache wird unter **Settings → Extension Settings → Real Language Translator** bearbeitet.

| Schaltfläche | |
|---|---|
| **Add** | Eine neue Sprache. Sie beginnt als eine der **Vorlagen** (Japanisch in Kana und Kanji, nur in Kana, in Romaji oder eine andere Sprache), die die Felder ausfüllt; ändere, was du möchtest. |
| **Edit**, **Delete**, **Move up**, **Move down** | Die ausgewählte Sprache. Beim Löschen wird nachgefragt. |
| **Duplicate** | Eine unabhängige Kopie mit neuem Namen. Ein Buch, das eine Sprache wählt, teilt sie sich mit jedem anderen Buch, das sie wählt; mit einer Kopie behältst du eine Sprache für ein einzelnes Buch. |

Der Editor hat diese Felder:

![Die Sprachen in den Einstellungen](../../images/plugin-reallang-settings.png)

| Feld | |
|---|---|
| **Name** | Wie du sie nennst („Japanisch, Romaji für den Roman“). |
| **The language as the model names it** | Das Wort, mit dem das Modell bei einer Rede in dieser Sprache antwortet („Japanese“); leer: der Name. |
| **Script** | *Kana and kanji*, *Kana only*, *Romaji (Latin letters)* oder *Another script (not checked)*. |
| **Write the honorific suffixes of names** | san, sama, kun... |
| **Also write how it is read (romaji)** | Das Modell schreibt zusätzlich die Lesung der Übersetzung; das Popover zeigt sie über dem Englischen an. |
| **Politeness and speech level**, **Names of people and places**, **Other rules** | Kurze Texte für den Übersetzer. Die japanischen Vorlagen bringen für die ersten beiden einen Text mit (einfache Form unter vertrauten Gleichgestellten, die höfliche Form bei Fremden, Keigo gegenüber Höhergestellten; ein ausländischer Name in Katakana). |

![Der Editor einer Sprache](../../images/plugin-reallang-editor.png)

Unter der Liste stehen die Auswahlen, die Bücher und Ordner von dir **erben**: die Sprache, ob ein Teil von selbst übersetzt wird, sowie Modell und Protokoll der Übersetzung. Speichere den
Einstellungsbildschirm mit **Save**, um deine Änderungen zu behalten.

<a id="choosing-the-language-of-a-book"></a>

## Die Sprache eines Buches wählen

Der Tab **Prompts** im Buchfenster enthält unter *Extension Settings* die Felder der Erweiterung; das Ordnerfenster hat dieselben. Leer bedeutet *erben*: vom Ordner darüber, dann von deinen Einstellungen.

| Feld | |
|---|---|
| **Language of the speech** | Die Sprache, in die das Buch übersetzt wird. Leer: Das Buch wird nicht übersetzt. |
| **Translate a new part by itself** | Ein Teil wird übersetzt, wenn er endgültig ist: nach einer Generierung, nach der automatischen Anmerkung und Neufassung, falls das Buch diese nutzt, als Schritt dessen, [was auf den Teil folgt](../books/story-editor.md#what-follows-a-generated-part) (das Panel der Durchläufe zeigt ihn, sein **Stop** hält ihn an). |
| **Model of the translation**, **Protocol of the translation** | Leer: Modell und Protokoll des Buches, sonst deine Standardwerte. |
| **Readers of the published book see** | Was der [Viewer](#what-the-reader-sees) anzeigt. |

![Die Felder eines Buches](../../images/plugin-reallang-book.png)

<a id="the-real-language-tab-of-the-book"></a>

## Der Tab Real language des Buches

Das Fenster der Geschichte hat einen Tab **Real language** (im selben Dock wie die Kapitel und das Lorebook) für die Sprache *dieses* Buches, mit **Refresh**, um ihn neu einzulesen.

![Der Tab Real language der Geschichte, mit den Sprechern und ihrem Verständnis](../../images/plugin-reallang-tab.png)

**Speakers.** Wer die Sprache **in diesem Buch** spricht (ein Buch mit [mehr als einer Sprache](#more-than-one-language-in-a-book) hat für jede einen Tab *Speakers*). Standardmäßig spricht sie jeder außer den aufgeführten Figuren (oder nur die aufgeführten). Der Text hat Vorrang („sagte sie auf Englisch“,
„der Wächter verstand kein Wort“). Notiere für jede Figur das **Geschlecht** und die **Stimme**: Die Sprachebene richtet sich danach. Schreib hier das Alter, den Rang und die Art auf, wie die Figur mit
anderen spricht („ein junger Offizier, höflich gegenüber Vorgesetzten, direkt unter Freunden“): Das ermöglicht dem Übersetzer die Wahl zwischen der einfachen Form und Keigo. Die Sprecher gehören zum Buch.

Jede Figur kann außerdem eine Stufe des **Verstehens** haben: *understands nothing*, *knows a few words*, *follows most of it* oder *follows everything*. Lass das Feld leer (oder wähle *follows everything*), und den
Modellen wird nichts mitgeteilt. Nutze es für die Leute, die die Sprache hören, ohne sie zu sprechen: *Tomáš: understands nothing (Japanese)*, *Other villagers: follows most of it* (der Name ist nur Text, eine Gruppe funktioniert also auch). Die Stufen sind
**für das ganze Buch fest** und werden den Modellen als Information übergeben; was eine Figur damit anfängt, bleibt dem Modell überlassen, und du kannst in den Anweisungen jederzeit mehr sagen („Tomáš versteht nicht, was sie sagen“).
Sie erreichen die Modelle auf zwei Wegen: Das **Story-Modell** bekommt eine kurze Nachricht mit den Stufen (wie die Author's Note in den Prompt eingefügt; das Kontrollkästchen über der Liste schaltet das ab, und die Zahl gibt an, wie viele
Nachrichten vom Ende entfernt sie steht), und das Modell, das **einen Teil prüft** (*Annotate with AI*), bekommt sie als Abschnitt der Fakten, sodass es eine Figur markieren kann, die auf Worte reagiert, denen sie nicht folgen kann. Wenn du den Text lieber
selbst platzieren möchtest, schalte das Einfügen ab und verwende das [Makro](../templates/macros.md#commands) {%{`{{command::reallang-understanding}}`}%} in einer Vorlage; es nimmt optional eine Liste der Figuren entgegen, die behalten werden sollen.

**Languages.** Die weiteren Sprachen des Buches neben der, die sein Feld **Language of the speech** nennt: siehe [unten](#more-than-one-language-in-a-book).

**Quick translate.** Schreib einen Text auf Englisch, optional mit der Angabe, wer ihn zu wem sagt, und drücke **Translate**: Das Modell übersetzt ihn nach den Regeln der Sprache (bei mehreren Sprachen wählst du,
welche). In die Geschichte wird nichts geschrieben; du kopierst die Übersetzung.

**Glossary.** Wie die Namen und besonderen Wörter der Geschichte in der Sprache geschrieben werden (ein [Abschnitt weiter unten](#the-glossary-of-names-and-special-words)); für jede Sprache des Buches gibt es einen Tab *Glossary*.
<a id="the-glossary-of-names-and-special-words"></a>

## Das Glossar der Namen und besonderen Wörter

Ohne Glossar entscheidet das Modell in jedem Teil neu, wie ein Name geschrieben wird: `Saellen` ist in einem Teil `サエレン` und bleibt in einem anderen in lateinischen Buchstaben, `Tomáš` wird zu `トマーシュ` oder `トマシュ`. Das Glossar legt die Wahl ein für alle Mal fest. Ein Eintrag hat

- das **Wort**, wie die Geschichte es schreibt (`Saellen`, `witch`), den Schlüssel des Eintrags, Groß- und Kleinschreibung spielt keine Rolle;
- **wie es** in der Sprache **geschrieben wird** (`サエレン`, `魔女`), oder *keep it as it is* für einen Titel, einen Ort oder einen erfundenen Begriff, der nicht übersetzt wird;
- **wie es gelesen wird** (optional, für eine Sprache mit einer Lesung: `魔女`, gelesen `ウィッチ`), und eine **Notiz** für den Übersetzer (die Höflichkeitsanrede, die die Figur bekommt, die Reihenfolge des Familiennamens);
- ob er **gilt**.

**Drei Ebenen, zusammengeführt.** Das Glossar einer Sprache liegt auf drei Ebenen: auf der **Sprache** (in ihrem Editor, in *Settings → Extension Settings*: die Namen und Begriffe aller Bücher in dieser Sprache), auf den **Ordnern**, in denen das Buch liegt (eine Reihe legt die Namen fest, die ihre Bücher gemeinsam haben; die Ordner sind ineinander verschachtelt), und auf dem **Buch** (sein eigenes, das am meisten genutzte). Das Modell bekommt die *Vereinigung* aller Einträge; bei demselben Wort **gewinnt die nächstgelegene Ebene**, sodass ein Buch einen Namen anders schreiben kann als sein Ordner. Der Tab *Glossary* des Tabs *Real language* zeigt alle Einträge mit der Ebene, aus der sie jeweils stammen, und ändert einen Eintrag dort, wo er liegt. Ein Wort einer höheren Ebene, das dieses Buch nicht verwenden soll, wird **für dieses Buch ausgeschaltet** (ein Eintrag des Buchs, der aus ist; schalte ihn auf dieselbe Weise wieder ein, oder lösche ihn, um das Wort der höheren Ebene zurückzubekommen). Ein Eintrag des Buchs kann in einen Ordner oder in die Sprache **nach oben verschoben** werden, wenn sich herausstellt, dass er allgemein gebraucht wird. Das Glossar eines Ordners und eines Buchs wird **für jede Sprache** des Buchs getrennt geführt, weil ein Name in jeder Sprache anders geschrieben wird.

**Was die Übersetzung damit macht.** Das Glossar ist Teil der Anfrage, also schreibt das Modell die Wörter wie aufgeführt. Ein Glossar mit bis zu 100 Einträgen geht vollständig in jede Anfrage ein (ein Server, der den Prompt zwischenspeichert, liest es nur einmal); ein größeres geht mit den Einträgen ein, die der Teil enthält. Nach der Antwort **prüft** das Plugin sie: Eine wörtliche Rede, deren englischer Text ein Wort des Glossars enthält, deren Übersetzung es aber nicht so schreibt, wie das Glossar es vorgibt, wird behalten und **gemeldet** (der Autor entscheidet). Ein Name, für den das Modell eine Schreibweise **wählen musste** und den das Glossar nicht aufführt, wird dem Glossar des Buchs als **Vorschlag** hinzugefügt (in der Spalte *Status* steht *Proposed*; ein geöffneter Tab *Glossary* zeigt ihn sofort an): Das Modell verwendet ihn von da an, und *Accept* besagt, dass du ihn dir angesehen hast, oder *Edit* ändert ihn. Ein Wort, das irgendeine Ebene bereits enthält (auch ausgeschaltet), wird nie erneut vorgeschlagen.

![Das Glossar des Buchs: die Einträge der drei Ebenen, ein vom Modell vorgeschlagener Name wartet darauf, angenommen zu werden](../../images/plugin-reallang-glossary.png)

![Ein Eintrag des Glossars](../../images/plugin-reallang-glossary-entry.png)

![Das Glossar am Ende des Editors einer Sprache](../../images/plugin-reallang-editor-glossary.png)

Die Befehle dafür stehen in der Tabelle weiter unten. Ein Teil, den ein Buch übersetzt hat, bevor es das Glossar gab, behält seine Übersetzung; übersetze ihn erneut, um das Glossar zu verwenden.

<a id="extracting-the-words-by-model"></a>

## Die Wörter vom Modell extrahieren lassen

Das Glossar von Hand zu schreiben, ist bei einem langen Buch mühsam. Im Tab **Word extraction** (neben den Glossar-Tabs des Tabs *Real language*) liest das Modell einen **Bereich von Teilen** und listet die Namen und besonderen Wörter auf, die es findet, jeweils mit der Form, die sie in der Sprache haben. Alles, was es findet und das Glossar noch nicht enthält, wird dem Glossar des Buchs als **Vorschlag** hinzugefügt: Das Modell verwendet es ab der nächsten Anfrage, und du kannst es im Tab *Glossary* annehmen, bearbeiten oder löschen. An der Geschichte ändert sich nichts.

![Der Tab Word extraction nach einem Durchlauf: Die Begriffe, die das Modell gefunden hat, stehen als Vorschläge im Glossar](../../images/plugin-reallang-extraction.png)

- **Language.** Bei mehr als einer Sprache im Buch: die Sprache, für die das Glossar bestimmt ist.
- **Prompt.** Anweisungen für das Modell: wonach es suchen soll und wie jede Art von Wort in der Sprache geschrieben wird. Wähle einen aus der Bibliothek oder *None: only my specification*. Das Plugin bringt einen Prompt für Japanisch mit (reale Orte und Organisationen in ihrer üblichen japanischen Form, erfundene ausländische Namen in Katakana, japanische Namen in Kanji mit der Lesung, eigens geprägte Begriffe der Welt als Kanji mit einer Katakana-Lesung, *gikun*); er ist als *built-in* gekennzeichnet und immer vorhanden.
- **Specification.** Freier Text für *dieses* Buch, der nach dem Prompt angefügt wird: was ausgelassen werden soll (Nebenfiguren), wie eine bestimmte Art von Wort hier geschrieben werden soll, eine Schreibweise, die du möchtest. Ohne Prompt ist das alles, was dem Modell gesagt wird.
- **From part / To part**, dann **Extract the words**. Die Teile werden nacheinander gelesen (ein Teil kostet bei einem langsamen Modell Minuten), der Tab zeigt *Part 3 of 12* an, **Stop** hält nach dem Teil an, der gerade gelesen wird. Ein Teil, der fehlschlägt, wird gezählt, und der Durchlauf geht weiter; bei einem Buch ohne Sprache, ohne Modell oder ohne Prompt und Spezifikation endet der Durchlauf.

Die Wörter, die das Glossar bereits enthält (auf irgendeiner Ebene, auch ausgeschaltet), werden dem Modell mitgeteilt und nicht erneut vorgeschlagen, sodass ein zweiter Durchlauf über denselben Bereich nur Neues hinzufügt. Die *Kategorie*, in die das Modell einen Begriff eingeordnet hat („Fictional coined term / gikun“), wird in die Notiz des Eintrags geschrieben. Die Ausgabe musst du nicht beschreiben: Das Plugin verlangt ein festes Format, egal was der Prompt sagt.

**Die Bibliothek der Prompts.** *Settings → Extension Settings → Real Language Translator* enthält die Liste **Extraction prompts**: deine eigenen Prompts mit einem Namen und den Anweisungen, zum Hinzufügen, Bearbeiten, Löschen und Umsortieren. **Copy a built-in prompt** legt eine Kopie des mitgelieferten Prompts in deine Liste, damit du sie ändern kannst. Die Prompts gehören dir, nicht einem Buch; ein Buch merkt sich, welchen es gewählt hat, und seine Spezifikation.

![Die Bibliothek der Extraktions-Prompts in den Einstellungen](../../images/plugin-reallang-prompts.png)

<a id="more-than-one-language-in-a-book"></a>

## Mehr als eine Sprache in einem Buch

Eine Geschichte mit japanisch und koreanisch sprechenden Figuren braucht beides. Ein Buch nennt **zuerst eine Sprache** (das Feld oben, das auch ein Ordner oder deine Einstellungen vorgeben können), und der Tab **Languages** fügt **weitere Sprachen**
aus deiner Bibliothek einzeln hinzu und entfernt sie wieder.

- **Jede Sprache hat ihre eigenen Sprecher**, in einem eigenen Tab. Die erste Sprache wird wie bisher von allen gesprochen außer von den Figuren, die du aufführst; **eine Sprache, die du hinzufügst, beginnt mit „only the listed characters
  speak it“, wobei niemand aufgeführt ist**, sodass für sie nichts angefragt wird, bis du aufführst, wer sie spricht. Führe eine Figur als Ausnahme der ersten Sprache auf, wenn eine andere Sprache die ihre ist, sonst wird auch die erste Sprache
  für ihre wörtliche Rede angefragt (eine wörtliche Rede, die zwei Sprachen beanspruchen, bleibt bei der, die zuerst angefragt wird). Eine Figur kann mehr als eine Sprache sprechen (führe sie in beiden auf; der Text des Teils sagt dem Modell, in welcher
  eine wörtliche Rede gesprochen wird).
- **Eine Anfrage für jede Sprache**: die Regeln und Notizen einer Sprache und nur die wörtliche Rede ihrer Sprecher. Ein Teil mit wörtlicher Rede in zwei Sprachen braucht zwei Anfragen, eine nach der anderen; die zweite
  liest den Teil mit dem englischen Text der wörtlichen Rede aus der ersten und lässt diese übersetzten Stellen übersetzt. Ein Teil, dessen Erzählperspektive und anwesende Figuren alle nicht zu den Sprechern einer Sprache gehören, wird für diese
  Sprache nicht angefragt (ein Teil, der keine Figur nennt, wird für jede Sprache angefragt, die Sprecher hat).
- **Eine Textstelle kennt ihre Sprache.** **Translate dialogs (real language)** erneut für eine Sprache auszuführen, lässt die wörtliche Rede der anderen unberührt, und **Put the English back** kann für eine Sprache oder für alle gelten.
- **Die Menüs fragen, welche Sprache** gemeint ist, wenn das Buch mehr als eine hat: das Menü eines Teils (eine der Sprachen oder *All languages*) und der Rechtsklick auf einen markierten Satz (eine Sprache).
  **Translate parts** hat ein Feld *Language* (standardmäßig alle Sprachen); *the parts that are not translated* bedeutet „in dieser Sprache nicht übersetzt“.
- **Der automatische Durchlauf** übersetzt einen neuen Teil in jede Sprache, deren Sprecher darin vorkommen können.
<a id="translating"></a>

## Übersetzen

- **Von Hand:** Das Menü eines Teils hat das Untermenü **Translate** (auch der Rechtsklick auf den Text hat eines), und darin **Translate dialogs (real language)** (diese Einträge und **Translate parts (real language)** werden nur in einem Buch angezeigt, das eine Sprache dieses Plugins hat). Ein Teil, der bereits übersetzt ist, wird erneut **aus seinem Englisch** übersetzt. Ein Buch mit mehr als einer Sprache fragt zuerst, [welche](#more-than-one-language-in-a-book).
- **Von selbst:** Mit **Translate a new part by itself** wird ein generierter Teil übersetzt, sobald er endgültig ist. Ein *regenerate* eines Teils gibt ihm neues Englisch und entfernt die alte Übersetzung.
- **Eine Übersetzung verfolgen.** Die Übersetzung eines Teils (von Hand, einer Auswahl oder von selbst) blockiert die Seite nicht: Sie wird im [Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs) unten links aufgeführt, mit dem Ende der **Überlegungen** des Modells oder seiner **Antwort**, so wie sie eintreffen, und einer Schaltfläche **Stop**. Der Teil zeigt währenddessen *Translating the speech of the part...* an, und nichts anderes kann ihn übersetzen. **Stop** bricht die Anfrage sofort ab und startet keine weitere; bei mehreren Sprachen bleiben die Sprachen übersetzt, die davor geschrieben wurden. Die Übersetzung eines [Bereichs](#translating) hat ein eigenes Fenster, das neben der Geschichte geöffnet bleibt.
- **Reden, die das Modell übersehen hat:** Eine Übersetzung lässt manchmal eine Rede auf Englisch stehen. **Translate → Translate missing dialogs (real language)** im Menü eines Teils übersetzt nur die Reden, die noch auf Englisch sind, und lässt die übersetzten, wie sie sind; bei markiertem Text tut der Rechtsklick **Translate → Translate missing dialogs in selection (real language)** dasselbe für die Reden, die die Auswahl berührt. Das Modell bekommt den Teil so geschickt, wie er ist, mit den übersetzten Reden darin, und wird nur um die Reden gebeten, die noch auf Englisch sind, sodass der Lauf günstiger ist als die Übersetzung des ganzen Teils. Es wird nichts als Rede geschrieben, daher ist dies kein Weg, einen Satz zu übersetzen, den das Modell nicht als Rede ansieht: Verwenden Sie dafür *Translate selected text*.
- **Ein Satz, den Sie geschrieben haben:** Markieren Sie ihn im Text eines Teils, klicken Sie mit der rechten Maustaste und wählen Sie **Translate → Translate selected text (real language)**. Das Modell übersetzt ihn mit der Geschichte, die ihn umgibt; das Englische wird
  als Quelle behalten. Eine Auswahl, die eine übersetzte Rede enthält, wird abgelehnt.
- **Ein Bereich:** **Translate parts (real language)** im Werkzeugmenü der Geschichte öffnet ein Fenster, das neben der Geschichte geöffnet bleibt: *Translate the parts that are not translated*, *Translate the
  translated parts again* oder *Put the English back*, von einem Teil bis zu einem Teil, mit einer Schaltfläche **Stop**.

![Das Fenster, das einen Bereich von Teilen übersetzt](../../images/plugin-reallang-range.png)

Eine Übersetzung wird wie jede Änderung des Textes gespeichert: Der Verlauf des Teils erhält eine Version, der Teil wird **nicht als bearbeitet markiert**, und das Englische bleibt erhalten. **Eine Rede, die Sie von Hand geändert haben, bleibt
unverändert**, wenn der Teil erneut übersetzt oder auf Englisch zurückgesetzt wird, weil sie Ihre Worte enthält.

<a id="what-the-reader-sees"></a>

## Was der Leser sieht

Eine übersetzte Rede hat eine **gepunktete Linie**; ein Klick darauf zeigt das Englische in einem Popover: die Lesung (wenn die Sprache sie verlangt), wer es gesagt hat und ob der Zuhörer es nicht versteht, sowie einen roten
Hinweis, wenn Sie die Übersetzung bearbeitet haben, nachdem sie erstellt wurde.

**Edit the source** (eine Schaltfläche im Popover, nur in Ihren eigenen Ansichten) öffnet ein Fenster mit der Übersetzung, wie die Geschichte sie hat, und dem Englischen, das die Modelle lesen. Verwenden Sie es, wenn ein Muttersprachler das
Japanische von Hand korrigiert hat und das Englische nun etwas anderes sagt, oder wenn das Modell beim Englischen falsch lag. Beim Speichern erhält die Rede ihr neues Englisch, die Übersetzung, wie sie jetzt ist, gilt als diejenige, zu der das Englische gehört
(der rote Hinweis verschwindet), und die Modelle lesen an seiner Stelle das neue Englisch. Der Text des Teils wird nicht geändert. `reallang-edit-source` tut dasselbe von der Kommandozeile aus.

**Search and replace in the sources** (die Schaltfläche mit den Pfeilen oben im Tab *Real language*) öffnet das Fenster zum Suchen und Ersetzen der Anwendung über die englischen Quellen der übersetzten Reden
des aktiven Zweigs (einfacher Text oder ein regulärer Ausdruck). Nur die Quellen ändern sich; die Wörter der Übersetzung selbst ersetzen Sie mit dem Suchen und Ersetzen des Buchs.

![Das Fenster, das die Quelle einer Rede bearbeitet](../../images/plugin-reallang-source.png)

![Suchen und Ersetzen über die englischen Quellen der Reden](../../images/plugin-reallang-search-replace.png)

![Eine übersetzte Rede mit dem Englischen in einem Popover](../../images/plugin-reallang-story.png)

Das [veröffentlichte Buch](../books/publishing.md) zeigt sie so, wie das Buch es verlangt, mit **Readers of the published book see**: *the translation, the English on click* (die Voreinstellung), *the translation
only* (das Englische wird nie an den Browser des Lesers gesendet) oder *the English only*.

<a id="exporting"></a>

## Exportieren

Wenn das Buch übersetzte Rede enthält, hat der Dialog für den [Export](../books/export.md) das Feld **Translated speech (real language)**: *the translation as it is*, *the English only*, *the translation with
the English in footnotes* oder *the English with the translation in footnotes*. Der gespeicherte Text des Buchs wird durch einen Export nie verändert.

![Der Export-Dialog mit der übersetzten Rede](../../images/plugin-reallang-export.png)

<a id="together-with-the-conlang-translator"></a>

## Zusammen mit dem Conlang Translator

Ein Buch kann beides enthalten: eine erfundene Sprache für die Elfen und Japanisch für die Stadt. Jedes Plugin hat seine eigenen Sprecher, seine eigene Spracheinstellung und seine eigenen Passagen, und die Passagen der beiden berühren
einander nicht. Das Englische, das jedes Modell liest, hat beide zurück. Der [Export](../books/export.md) fasst die Fußnoten beider in einer Nummerierung zusammen, und der Viewer zeichnet die Rede beider auf derselben Seite. Stellen Sie
für beide denselben Wert in **Readers of the published book see** ein: Eine Seite wird nur einmal gezeichnet, und zwar von dem Plugin, das zuerst an sie gelangt.
<a id="commands"></a>

## Befehle

Alles, was die Bildschirme tun, ist auch ein Befehl, für die [Befehlszeile](../commands/index.md) und für [Agenten](../agents.md). Eine Sprache wird mit ihrem **Namen** (Groß- und Kleinschreibung spielt keine Rolle) oder ihrer ID angesprochen; ein Abschnitt mit seinem Handle oder seiner Position auf dem aktiven Zweig (der erste Abschnitt ist 1).

| Befehl | |
|---|---|
| `reallang-list`, `reallang-create`, `reallang-update`, `reallang-delete` | Die Bibliothek. `reallang-create` nimmt ein `preset` entgegen (`ja-kana-kanji`, `ja-kana`, `ja-romaji`, `other`). `reallang-delete` fragt nach. |
| `reallang-set-book-language` | Die Sprache des geöffneten Buchs (das Feld **Language of the speech** in seinen *Extension Settings*). |
| `reallang-add-book-language`, `reallang-remove-book-language` | Die anderen Sprachen des geöffneten Buchs. Das Entfernen fragt beim Benutzer nach. |
| `reallang-status` | Die Sprache des Buchs und welche Abschnitte übersetzt sind. |
| `reallang-translate-part`, `reallang-translate-range`, `reallang-translate-sentence`, `reallang-translate-text`, `reallang-revert-to-source` | Übersetzen: ein Abschnitt (`missingOnly` übersetzt nur die Redebeiträge, die noch auf Englisch sind, `within` zitiert eine Passage, um das auf sie zu beschränken), ein Bereich (`mode` *new* oder *again*), ein Satz eines Abschnitts, ein Text, der nur zurückgegeben wird, und das Englische zurück. Mit dem optionalen `language` betreffen sie eine Sprache des Buchs (standardmäßig alle, bei einem Satz oder Text die erste). |
| `reallang-glossary`, `reallang-glossary-set`, `reallang-glossary-remove`, `reallang-glossary-accept`, `reallang-glossary-switch`, `reallang-glossary-move` | Das [Glossar](#the-glossary-of-names-and-special-words) des geöffneten Buchs in einer Sprache: die zusammengeführten Einträge mit ihrer Ebene lesen, einen Eintrag auf einer `level` hinzufügen oder ändern (`language`, `folder` mit dem Namen `folder`, `book`), einen entfernen (fragt nach), die Vorschläge annehmen, ein Wort einer höheren Ebene für das Buch aus- oder einschalten, einen Eintrag des Buchs nach oben verschieben. |
| `reallang-extract-terms`, `reallang-extraction-set` | Die [Wortextraktion](#extracting-the-words-by-model): `reallang-extraction-set` wählt den `prompt` und schreibt die `specification` des geöffneten Buchs (was weggelassen wird, bleibt bestehen), `reallang-extract-terms` liest die Abschnitte von..bis und schlägt die Begriffe dem Glossar des Buchs vor (`language` für die Sprache). |
| `reallang-extraction-prompts`, `reallang-extraction-prompt-set`, `reallang-extraction-prompt-remove` | Die Bibliothek der Extraktions-Prompts: die eingebauten und deine eigenen auflisten, einen hinzufügen oder ändern (wird ein eingebauter benannt, entsteht eine Kopie), einen entfernen (fragt nach). |
| `reallang-edit-source` | Legt die englische Quelle eines übersetzten Redebeitrags fest (`part`, `speech` in der Nummerierung von `reallang-list-passages`, `source`); die Übersetzung in ihrem jetzigen Stand gilt als die dazugehörige. Ersetzt die alte Quelle. |
| `reallang-get-source`, `reallang-list-passages` | Lesen: der Text eines Abschnitts, wie die Modelle ihn lesen (das Englische), und die übersetzten Redebeiträge eines Abschnitts mit ihrer Lesung und dem Englischen. |
| `reallang-speakers`, `reallang-set-speakers-mode`, `reallang-set-speaker`, `reallang-remove-speaker` | Wer die Sprache im geöffneten Buch spricht (`language` nennt eine der Sprachen des Buchs, standardmäßig die erste); `reallang-set-speaker` legt auch die Stufe von `understands` fest. |
| `reallang-set-understanding-prompt` | Ob die Verständnisstufen von selbst in den Prompt der Geschichte eingefügt werden und wie viele Nachrichten vom Ende entfernt. |
| `reallang-understanding` | Wer welcher Sprache nicht folgt, als Text, für das {%{`{{command::reallang-understanding::<characters>}}`}%}-[Makro](../templates/macros.md#commands) (die Figuren sind optional). |

Eine Sprache besteht aus ein paar Zeilen Regeln und hat keine Arbeitskopie für einen Agentenlauf (der Conlang Translator kopiert eine Sprache mitsamt ihrem Lexikon): Ein Agent, der eine Sprache anlegt oder ändert, ändert deine Bibliothek sofort. Die Sprecher, die Einstellungen des Buchs und die Passagen gehören zum Buch, und die Kopie des Buchs für den Lauf enthält sie.

<a id="limits"></a>

## Grenzen

- **Die Qualität ist die des Modells.** Höflichkeit ist das Schwierige am Japanischen; die Regeln und die Notizen zu den Figuren lenken sie, und ein paar von einem Menschen gelesene Abschnitte entscheiden, ob das genügt.
- **Die Sprecher entscheiden, welche Sprachen angefordert werden**, ausgehend von der Erzählperspektive und den anwesenden Figuren eines Abschnitts. Der Redebeitrag einer Figur, die der Abschnitt nicht nennt, kann bei einer Sprache, deren Sprecher aufgelistet sind, übersehen werden; innerhalb einer Anfrage entscheidet der Text des Abschnitts.
- **Kein zweiter Durchgang**, der eine Übersetzung auf Natürlichkeit hin umschreibt, und noch keine Prüfung durch Rückübersetzung.
- **Kein Furigana.** Die Lesung ist eine Zeile im Popover, kein Ruby-Text auf der Seite.
- **Ein Abschnitt, den das andere Übersetzer-Plugin übersetzt hat**, wird von diesem Modell mit dieser Übersetzung im Text gelesen (nicht mit seinem Englisch); ihm wird nur mitgeteilt, dass die Rede dort in einer anderen Sprache ist.
- **Ein Smartphone** hat das Panel und den Editor; die Seite der Geschichte (Menüs, Bereichsfenster, Klick in der Geschichte) wurde dort nicht erprobt.
