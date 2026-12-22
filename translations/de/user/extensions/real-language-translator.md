---
label: Übersetzer für echte Sprachen
order: 3
---

# Übersetzer für echte Sprachen

Lässt die Figuren deiner Geschichte eine **echte Sprache** sprechen: Eine Geschichte, die in Japan spielt, kannst du zusammen mit dem Modell auf Englisch schreiben, und die wörtliche Rede der Figuren wird zu
authentischem Japanisch (Kana und Kanji oder Romaji), wobei das Englische dahinter erhalten bleibt. Es ist der [Conlang-Übersetzer](conlang-translator.md) für eine Sprache, die es wirklich gibt: dieselbe Idee und dieselben
Bildschirme, nur ohne Lexikon.

!!!
Der Text der Geschichte enthält die **Übersetzung**. Alles, was die Geschichte einem Modell vorliest (die nächste Generierung, die Zusammenfassungen, der Lorebook-Scan, die Kommentare, die anderen Erweiterungen),
liest das **Englisch**, aus dem die Rede übersetzt wurde. Du schreibst und steuerst die Geschichte also auf Englisch. Ein Klick auf eine übersetzte Rede zeigt das Englisch.
!!!

!!!warning Work in progress
Die Übersetzung von Abschnitten, Bereichen und Sätzen, die Einstellungen, der Tab des Buchs, der Viewer, der Export und die [Befehle](#commands) sind vorhanden. Ein zweiter Durchgang, der die Übersetzung glättet,
mehrere echte Sprachen in einem Buch und eine Sprache pro Figur sind es nicht, siehe [Grenzen](#limits).
!!!

<a id="the-idea"></a>

## Die Idee

1. Eine **Sprache** ist ein kurzer Satz von Regeln für den Übersetzer: die **Schrift** (Kana und Kanji, nur Kana, Romaji), ob die **Höflichkeitssuffixe** der Namen geschrieben werden, wie die
   **Sprachebene** aus der Beziehung zwischen Sprecher und Zuhörer gewählt wird, wie **Namen** geschrieben werden, und alles Weitere, woran du dich halten möchtest. Das Modell kennt die Sprache selbst, deshalb
   gibt es kein Lexikon. Sprachen werden einmal in deinen Einstellungen gespeichert, und beliebig viele Bücher nutzen sie.
2. Ein **Buch** (oder ein Ordner mit Büchern) wählt seine Sprache. Ein Abschnitt wird **von Hand** über sein Menü übersetzt, **von selbst**, sobald er final ist, oder **bereichsweise**.
3. Eine Anfrage an das Modell pro Abschnitt klassifiziert jede wörtliche Rede (wird sie in der Sprache oder auf Englisch gesprochen, von dieser Figur, vom Zuhörer verstanden?) und übersetzt die Rede, bei der das
   zutrifft, in der Stimme und auf der Sprachebene, die die Figur und die Beziehung verlangen.
4. Das Englisch bleibt erhalten (in den Daten des Buchs, als *Quelle* der Rede) und wird von jedem Modell gelesen. Die Übersetzung ist das Original: Was du von Hand darin änderst, bleibt bestehen, und ein Abschnitt, den du
   bearbeitest, wird nie hinter deinem Rücken überschrieben.

Die Erweiterung prüft, was sich kostenlos prüfen lässt: Die zitierte Rede muss im Abschnitt stehen, die Sprache muss die des Buchs sein, und die Übersetzung muss in der gewünschten **Schrift** vorliegen (eine Romaji-Übersetzung
mit Kanji darin oder eine reine Kana-Übersetzung mit Kanji wird behalten und *gemeldet*). Das Japanisch selbst kann sie nicht prüfen: Lies vor einem langen Durchlauf ein paar Abschnitte.

<a id="languages"></a>

## Sprachen

Eine Sprache wird unter **Settings → Einstellungen der Erweiterung → Real Language Translator** bearbeitet.

| Schaltfläche | |
|---|---|
| **Hinzufügen** | Eine neue Sprache. Sie beginnt als eine der **Vorlagen** (Japanisch in Kana und Kanji, nur in Kana, in Romaji oder eine andere Sprache), die die Felder ausfüllt; ändere, was du möchtest. |
| **Bearbeiten**, **Löschen**, **Nach oben**, **Nach unten** | Die ausgewählte Sprache. Beim Löschen wird nachgefragt. |
| **Duplizieren** | Eine unabhängige Kopie mit einem neuen Namen. Ein Buch, das eine Sprache wählt, teilt sie mit jedem anderen Buch, das sie wählt; mit einer Kopie behältst du eine Sprache nur für ein Buch. |

Der Editor hat diese Felder:

![Die Sprachen in den Einstellungen](../../images/plugin-reallang-settings.png)

| Feld | |
|---|---|
| **Name** | Wie du sie nennst („Japanisch, Romaji für den Roman“). |
| **Die Sprache, wie das Modell sie nennt** | Das Wort, mit dem das Modell bei einer Rede in dieser Sprache antwortet („Japanese“); leer: der Name. |
| **Skript / Schrift** | *Kana und Kanji*, *Nur Kana*, *Romaji (lateinische Buchstaben)* oder *Eine andere Schrift (nicht geprüft)*. |
| **Write the honorific suffixes of names** | san, sama, kun... |
| **Also write how it is read (romaji)** | Das Modell schreibt zusätzlich die Lesung der Übersetzung; das Popover zeigt sie über dem Englisch. |
| **Höflichkeit und Sprachebene**, **Namen von Personen und Orten**, **Weitere Regeln** | Kurze Texte für den Übersetzer. Die Japanisch-Vorlagen bringen einen Text für die ersten beiden mit (Normalform unter engen Gleichgestellten, Höflichkeitsform gegenüber Fremden, Keigo gegenüber Höhergestellten; ein fremder Name in Katakana). |

![Der Editor einer Sprache](../../images/plugin-reallang-editor.png)

Unter der Liste stehen die Einstellungen, die Bücher und Ordner von dir **erben**: die Sprache, ob ein Abschnitt von selbst übersetzt wird, sowie das Modell und das Protokoll der Übersetzung. **Speichern** auf dem
Bildschirm Settings, um deine Änderungen zu behalten.

<a id="choosing-the-language-of-a-book"></a>

## Die Sprache eines Buchs wählen

Der Tab **Prompts** im Buchfenster hat unter *Einstellungen der Erweiterung* die Felder der Erweiterung; das Ordnerfenster hat dieselben. Leer bedeutet *erben*: vom Ordner darüber, dann aus deinen Einstellungen.

| Feld | |
|---|---|
| **Sprache der Rede** | Die Sprache, in die das Buch übersetzt wird. Leer: Das Buch wird nicht übersetzt. |
| **Einen neuen Abschnitt von selbst übersetzen** | Ein Abschnitt wird übersetzt, wenn er final ist: nach einer Generierung, nach der automatischen Kommentierung und Überarbeitung, falls das Buch sie hat, als Schritt von [dem, was auf den Abschnitt folgt](../books/story-editor.md#what-follows-a-generated-part) (das Panel der Läufe zeigt ihn, sein **Stopp** hält ihn an). |
| **Modell der Übersetzung**, **Protokoll der Übersetzung** | Leer: das Modell und das Protokoll des Buchs, sonst deine Standardwerte. |
| **Leser des veröffentlichten Buchs sehen** | Was der [Viewer](#what-the-reader-sees) zeigt. |

![Die Felder eines Buchs](../../images/plugin-reallang-book.png)

<a id="the-real-language-tab-of-the-book"></a>

## Der Tab „Real language“ des Buchs

Das Geschichtsfenster hat einen Tab **Real language** (im selben Dock wie die Kapitel und das Lorebook) für die Sprache *dieses* Buchs, mit **Aktualisieren**, um sie neu einzulesen.

![Der Tab Real language der Geschichte mit den Sprechern und ihrem Verständnis](../../images/plugin-reallang-tab.png)

**Sprecher.** Wer die Sprache **in diesem Buch** spricht (ein Buch mit [mehr als einer Sprache](#more-than-one-language-in-a-book) hat für jede einen Tab *Sprecher*). Standardmäßig sprechen alle sie, außer den aufgeführten Figuren (oder nur die aufgeführten). Der Text hat Vorrang („sie sagte es auf Englisch“,
„die Wache verstand kein Wort“). Notiere für jede Figur das **Geschlecht** und die **Stimme**: Die Sprachebene richtet sich danach. Schreibe hier das Alter, den Rang und wie die Figur mit
anderen spricht („eine junge Offizierin, höflich gegenüber Vorgesetzten, direkt zu Freunden“): Daran kann der Übersetzer zwischen Normalform und Keigo wählen. Die Sprecher gehören zum Buch.

Jede Figur kann außerdem eine Stufe des **Verstehens** haben: *versteht nichts*, *kennt ein paar Wörter*, *versteht das meiste* oder *versteht alles*. Lässt du sie leer (oder auf *versteht alles*), wird den
Modellen nichts mitgeteilt. Nutze sie für Leute, die die Sprache hören, ohne sie zu sprechen: *Tomáš: versteht nichts (Japanisch)*, *Andere Dorfbewohner: versteht das meiste* (der Name ist nur Text, also funktioniert auch eine Gruppe). Die Stufen sind
**statisch für das ganze Buch** und werden den Modellen als Information übergeben; was eine Figur damit macht, bleibt dem Modell überlassen, und du kannst in den Anweisungen immer mehr sagen („Tomáš versteht nicht, was sie sagen“).
Sie erreichen die Modelle auf zwei Wegen: Das **Geschichtsmodell** erhält eine kurze Nachricht mit den Stufen (sie wird wie die Author's Note in den Prompt eingefügt; das Kontrollkästchen über der Liste schaltet sie ab, und die Zahl gibt an, wie viele
Nachrichten vom Ende entfernt sie steht), und das Modell, das **einen Abschnitt prüft** (*Mit KI kommentieren*), erhält sie als Abschnitt der Fakten, sodass es eine Figur markieren kann, die auf Worte reagiert, denen sie nicht folgen kann. Wenn du den Text lieber
selbst platzieren möchtest, schalte das Einfügen ab und nutze das [Makro](../templates/macros.md#commands) {%{`{{command::reallang-understanding}}`}%} in einer Vorlage; es nimmt eine optionale Liste von Figuren entgegen, die berücksichtigt werden sollen.

**Sprachen.** Die anderen Sprachen des Buchs, neben der, die das Feld **Sprache der Rede** nennt: siehe [unten](#more-than-one-language-in-a-book).

**Schnellübersetzung.** Schreibe einen Text auf Englisch, optional mit der Angabe, wer ihn zu wem sagt, und drücke **Übersetzen**: Das Modell übersetzt ihn mit den Regeln der Sprache (bei mehreren Sprachen wähle
die gewünschte aus). Nichts wird in die Geschichte geschrieben; du kopierst die Übersetzung.

**Glossar.** Wie die Namen und die besonderen Wörter der Geschichte in der Sprache geschrieben werden (ein [Abschnitt weiter unten](#the-glossary-of-names-and-special-words)); ein Tab *Glossar* für jede Sprache des Buchs.
<a id="the-glossary-of-names-and-special-words"></a>

## Das Glossar der Namen und besonderen Wörter

Ohne Glossar entscheidet das Modell in jedem Teil neu, wie ein Name geschrieben wird: `Saellen` ist in einem Teil `サエレン` und bleibt im nächsten in lateinischen Buchstaben, `Tomáš` wird zu `トマーシュ` oder `トマシュ`. Das Glossar legt die Wahl ein für alle Mal fest. Ein Eintrag besteht aus

- dem **Wort**, wie die Geschichte es schreibt (`Saellen`, `witch`), dem Schlüssel des Eintrags; Groß- und Kleinschreibung spielen keine Rolle;
- **wie es geschrieben wird** in der Sprache (`サエレン`, `魔女`), oder *so lassen, wie es ist* bei einem Titel, einem Ort oder einem erfundenen Begriff, der nicht übersetzt wird;
- **wie es gelesen wird** (optional, für eine Sprache mit einer Lesung: `魔女` gelesen `ウィッチ`) und einer **Notiz** für den Übersetzer (die Anrede, die die Figur bekommt, die Reihenfolge des Familiennamens);
- ob er **gilt**.

**Drei Ebenen, zusammengeführt.** Das Glossar einer Sprache liegt auf drei Ebenen: der **Sprache** (in ihrem Editor, unter *Settings → Extension Settings*: die Namen und Begriffe aller Bücher in dieser Sprache), den **Ordnern**, in denen das Buch liegt (eine Reihe legt die Namen fest, die ihre Bücher teilen; Ordner lassen sich verschachteln), und dem **Buch** (sein eigenes, das am häufigsten genutzte). Das Modell erhält die *Vereinigung*; bei demselben Wort **gewinnt die nächste Ebene**, sodass ein Buch einen Namen anders schreiben kann als sein Ordner. Der Tab *Glossar* im Tab *Echte Sprache* zeigt alle Einträge mit der Ebene, aus der jeder stammt, und ändert einen Eintrag dort, wo er liegt. Ein Wort einer höheren Ebene, das dieses Buch nicht verwenden soll, wird **für dieses Buch ausgeschaltet** (ein Eintrag des Buches, der aus ist; schalte ihn auf dieselbe Weise wieder ein oder lösche ihn, um das Wort der höheren Ebene zurückzubekommen). Ein Eintrag des Buches kann in einen Ordner oder in die Sprache **hochgeschoben** werden, wenn sich zeigt, dass er allgemein gilt. Das Glossar eines Ordners und eines Buches wird **für jede Sprache** des Buches geführt, weil ein Name in jeder Sprache anders geschrieben wird.

**Was die Übersetzung damit macht.** Das Glossar ist Teil der Anfrage, sodass das Modell die Wörter so schreibt, wie sie aufgeführt sind. Ein Glossar mit bis zu 100 Einträgen geht vollständig in jede Anfrage (ein Server, der den Prompt zwischenspeichert, liest es nur einmal); ein größeres geht mit den Einträgen, die der Teil enthält. Nach der Antwort **prüft** das Plugin sie: Eine Rede, deren englischer Text ein Wort des Glossars enthält, deren Übersetzung es aber nicht so schreibt, wie das Glossar es vorgibt, bleibt erhalten und wird **gemeldet** (die Autorin oder der Autor entscheidet). Ein Name, für den das Modell eine Schreibweise **wählen musste** und den das Glossar nicht aufführt, wird dem Glossar des Buches als **Vorschlag** hinzugefügt (die Spalte *Status* zeigt *Vorgeschlagen*; ein geöffneter Tab *Glossar* zeigt ihn sofort): Das Modell verwendet ihn ab da, und *Übernehmen* besagt, dass du ihn dir angesehen hast, oder *Bearbeiten* ändert ihn. Ein Wort, das eine Ebene schon hat (auch ausgeschaltet), wird nie wieder vorgeschlagen.

![Das Glossar des Buches: die Einträge der drei Ebenen, ein vom Modell vorgeschlagener Name wartet darauf, übernommen zu werden](../../images/plugin-reallang-glossary.png)

![Ein Eintrag des Glossars](../../images/plugin-reallang-glossary-entry.png)

![Das Glossar am Ende des Editors einer Sprache](../../images/plugin-reallang-editor-glossary.png)

Die Befehle dafür stehen in der Tabelle unten. Ein Teil, den ein Buch übersetzt hat, bevor es das Glossar gab, behält seine Übersetzung; übersetze ihn erneut, um das Glossar zu verwenden.

<a id="extracting-the-words-by-model"></a>

## Die Wörter per Modell extrahieren

Das Glossar von Hand zu schreiben ist bei einem langen Buch mühsam. Im Tab **Wortextraktion** (neben den Glossar-Tabs des Tabs *Echte Sprache*) liest das Modell einen **Bereich von Teilen** und listet die Namen und besonderen Wörter auf, die es findet, jeweils mit der Form, die sie in der Sprache haben. Alles, was es findet und was das Glossar noch nicht hat, wird dem Glossar des Buches als **Vorschlag** hinzugefügt: Das Modell verwendet es ab der nächsten Anfrage, und du übernimmst, bearbeitest oder löschst es im Tab *Glossar*. An der Geschichte ändert sich nichts.

![Der Tab Wortextraktion nach einem Durchlauf: Die vom Modell gefundenen Begriffe stehen als Vorschläge im Glossar](../../images/plugin-reallang-extraction.png)

- **Sprache.** Bei mehr als einer Sprache im Buch die Sprache, für die das Glossar gedacht ist.
- **Prompt.** Anweisungen für das Modell: wonach es suchen soll und wie jede Art von Wort in der Sprache geschrieben wird. Wähle einen aus der Bibliothek oder *Keiner: nur meine Vorgabe*. Das Plugin bringt einen Prompt für Japanisch mit (Orte und Organisationen der realen Welt in ihrer üblichen japanischen Form, erfundene fremde Namen in Katakana, japanische Namen in Kanji mit der Lesung, erfundene Begriffe der Welt als Kanji mit einer Katakana-Lesung, *Gikun*); er ist als *eingebaut* gekennzeichnet und immer vorhanden.
- **Vorgabe.** Freier Text für *dieses* Buch, der nach dem Prompt angefügt wird: was ausgelassen werden soll (Nebenfiguren), wie eine Art von Wort hier geschrieben wird, eine Schreibweise, die du möchtest. Ohne Prompt ist das alles, was dem Modell gesagt wird.
- **Von Teil / Bis Teil**, dann **Die Wörter extrahieren**. Die Teile werden nacheinander gelesen (ein Teil bedeutet bei einem langsamen Modell Minuten), der Tab zeigt *Part 3 of 12*, **Stopp** hält nach dem Teil an, der gerade gelesen wird. Ein Teil, der fehlschlägt, wird gezählt, und der Durchlauf geht weiter; ein Buch ohne Sprache, ohne Modell oder ohne Prompt und ohne Vorgabe beendet den Durchlauf.

Die Wörter, die das Glossar schon hat (auf jeder Ebene, auch ausgeschaltet), werden dem Modell mitgeteilt und nicht erneut vorgeschlagen, sodass ein zweiter Durchlauf über denselben Bereich nur Neues hinzufügt. Die *Kategorie*, in die das Modell einen Begriff einordnet („Erfundener Begriff / Gikun“), wird in die Notiz des Eintrags geschrieben. Du beschreibst die Ausgabe nicht: Das Plugin verlangt ein festes Format, was auch immer der Prompt sagt.

**Die Bibliothek der Prompts.** Unter *Settings → Extension Settings → Real Language Translator* findest du die Liste **Extraktionsprompts**: deine eigenen Prompts mit einem Namen und den Anweisungen, die du hinzufügen, bearbeiten, löschen und umsortieren kannst. **Einen eingebauten Prompt kopieren** legt eine Kopie des eingebauten Prompts in deine Liste, damit du ihn ändern kannst. Die Prompts gehören dir, nicht einem Buch; ein Buch merkt sich, welchen es gewählt hat, und seine Vorgabe.

![Die Bibliothek der Extraktionsprompts in den Einstellungen](../../images/plugin-reallang-prompts.png)

<a id="more-than-one-language-in-a-book"></a>

## Mehr als eine Sprache in einem Buch

Eine Geschichte mit japanisch und koreanisch sprechenden Figuren braucht beide. Ein Buch nennt **eine Sprache zuerst** (das Feld oben, das auch ein Ordner oder deine Einstellungen vorgeben können), und der Tab **Sprachen** fügt **weitere Sprachen** aus deiner Bibliothek einzeln hinzu und nimmt sie wieder weg.

- **Jede Sprache hat ihre eigenen Sprecher**, in einem eigenen Tab. Die erste Sprache wird wie bisher von allen gesprochen außer den Figuren, die du auflistest; **eine hinzugefügte Sprache beginnt mit „nur die aufgelisteten Figuren sprechen sie“ und niemandem in der Liste**, sodass sie nicht angefragt wird, bis du auflistest, wer sie spricht. Führe eine Figur als Ausnahme der ersten Sprache auf, wenn eine andere Sprache ihre ist, sonst wird die erste Sprache auch für ihre Reden angefragt (eine Rede, die zwei Sprachen beanspruchen, bleibt bei der Sprache, die zuerst angefragt wird). Eine Figur kann mehr als eine Sprache sprechen (führe sie in beiden auf; der Text des Teils sagt dem Modell, in welcher eine Rede gehalten wird).
- **Eine Anfrage je Sprache**: die Regeln und Notizen einer Sprache und nur die Reden ihrer Sprecher. Ein Teil mit Reden in zwei Sprachen braucht zwei Anfragen, nacheinander; die zweite liest den Teil mit dem Englisch der Reden der ersten und lässt diese Reden übersetzt. Ein Teil, dessen Erzählperspektive und anwesende Figuren alle außerhalb der Sprecher einer Sprache liegen, wird für diese Sprache nicht angefragt (ein Teil, der keine Figur nennt, wird für jede Sprache angefragt, die Sprecher hat).
- **Eine Passage kennt ihre Sprache.** Erneutes **Dialoge übersetzen (echte Sprache)** für eine Sprache lässt die Reden der anderen in Ruhe, und **Put the English back** kann für eine Sprache oder für alle gelten.
- **Die Menüs fragen nach der Sprache**, wenn das Buch mehr als eine hat: das Menü eines Teils (eine der Sprachen oder *All languages*) und der Rechtsklick auf einen markierten Satz (eine Sprache). **Translate parts** hat ein Feld *Sprache* (standardmäßig alle Sprachen); *die Teile, die nicht übersetzt sind* bedeutet „in dieser Sprache nicht übersetzt“.
- **Der automatische Durchlauf** übersetzt einen neuen Teil in jede Sprache, deren Sprecher darin vorkommen können.
<a id="translating"></a>

## Übersetzen

- **Von Hand:** Das Menü eines Abschnitts hat das Untermenü **Übersetzen** (auch das Rechtsklick-Menü auf dem Text hat eines), und darin **Dialoge übersetzen (echte Sprache)** (diese Einträge und **Abschnitte übersetzen (echte Sprache)** werden nur in einem Buch angezeigt, das eine Sprache dieses Plugins hat). Ein Abschnitt, der schon übersetzt ist, wird **von seinem Englisch aus** neu übersetzt. Ein Buch mit mehr als einer Sprache fragt zuerst, [welche](#more-than-one-language-in-a-book).
- **Von selbst:** Mit **Einen neuen Abschnitt von selbst übersetzen** wird ein generierter Abschnitt übersetzt, sobald er final ist. Eine *Neugenerierung* eines Abschnitts gibt ihm neues Englisch und entfernt die alte Übersetzung.
- **Eine Übersetzung verfolgen.** Die Übersetzung eines Abschnitts (von Hand, einer Auswahl oder von selbst) blockiert die Seite nicht: Sie wird im [Panel der Läufe](../books/story-editor.md#the-panel-of-the-runs) unten links aufgelistet, mit dem Ende des **Reasonings** des Modells oder seiner **Antwort**, sobald sie eintreffen, und einer Schaltfläche **Stopp**. Der Abschnitt zeigt währenddessen *Die Rede des Abschnitts wird übersetzt ...*, und nichts anderes kann ihn übersetzen. **Stopp** bricht die Anfrage sofort ab und startet keine weitere; bei mehreren Sprachen bleiben die Sprachen, die davor geschrieben wurden, übersetzt. Die Übersetzung eines [Bereichs](#translating) hat ein eigenes Fenster, das neben der Geschichte geöffnet bleibt.
- **Reden, die das Modell übersehen hat:** Manchmal lässt eine Übersetzung eine Rede auf Englisch stehen. **Übersetzen → Fehlende Dialoge übersetzen (echte Sprache)** im Menü eines Abschnitts übersetzt nur die Reden, die noch auf Englisch sind, und lässt die übersetzten unverändert; bei markiertem Text erledigt das der Rechtsklick **Übersetzen → Fehlende Dialoge in der Auswahl übersetzen (echte Sprache)** für die Reden, die die Auswahl berührt. Das Modell bekommt den Abschnitt so, wie er ist, mit den übersetzten Reden darin, und wird nur nach den Reden gefragt, die noch auf Englisch sind; der Lauf ist daher günstiger als eine Übersetzung des ganzen Abschnitts. Es wird nichts außer Rede geschrieben, deshalb ist das kein Weg, einen Satz zu übersetzen, den das Modell nicht als Rede erkennt: Nutze dafür *Ausgewählten Text übersetzen*.
- **Ein Satz, den du geschrieben hast:** Markiere ihn im Text eines Abschnitts, klicke mit der rechten Maustaste und wähle **Übersetzen → Ausgewählten Text übersetzen (echte Sprache)**. Das Modell übersetzt ihn mit der Geschichte darum herum; das Englisch bleibt als Quelle erhalten. Eine Auswahl, die eine übersetzte Rede enthält, wird abgelehnt.
- **Ein Bereich:** **Abschnitte übersetzen (echte Sprache)** im Werkzeugmenü der Geschichte öffnet ein Fenster, das neben der Geschichte geöffnet bleibt: *Die nicht übersetzten Abschnitte übersetzen*, *Die übersetzten Abschnitte erneut übersetzen* oder *Das Englisch zurückholen*, von einem Abschnitt bis zu einem Abschnitt, mit einem **Stopp**.

![Das Fenster, das einen Bereich von Abschnitten übersetzt](../../images/plugin-reallang-range.png)

Eine Übersetzung wird wie jede Änderung des Textes gespeichert: Der Verlauf des Abschnitts bekommt eine Version, der Abschnitt wird **nicht als bearbeitet markiert**, und das Englisch bleibt erhalten. **Eine Rede, die du von Hand geändert hast, bleibt unverändert**, wenn der Abschnitt erneut übersetzt oder auf Englisch zurückgesetzt wird, denn sie enthält deine Worte.

<a id="what-the-reader-sees"></a>

## Was der Leser sieht

Eine übersetzte Rede hat eine **gepunktete Linie**; ein Klick darauf zeigt das Englisch in einem Popover: die Lesung (wenn die Sprache sie verlangt), wer es gesagt hat und ob der Zuhörer es nicht versteht, und einen roten Hinweis, wenn du die Übersetzung nach ihrer Erstellung bearbeitet hast.

**Quelle bearbeiten** (eine Schaltfläche im Popover, nur in deinen eigenen Ansichten) öffnet ein Fenster mit der Übersetzung, wie die Geschichte sie hat, und dem Englisch, das die Modelle lesen. Nutze es, wenn ein Muttersprachler das Japanisch von Hand korrigiert hat und das Englisch jetzt etwas anderes sagt, oder wenn das Modell das Englisch falsch gemacht hat. Beim Speichern bekommt die Rede ihr neues Englisch, die Übersetzung in ihrem jetzigen Zustand gilt als die, zu der das Englisch gehört (der rote Hinweis verschwindet), und die Modelle lesen stattdessen das neue Englisch. Der Text des Abschnitts wird nicht geändert. `reallang-edit-source` tut dasselbe von der Kommandozeile aus.

**Suchen und Ersetzen in den Quellen** (die Schaltfläche mit den Pfeilen oben im Tab *Echte Sprache*) öffnet das Such-und-Ersetzen-Fenster der Anwendung über den englischen Quellen der übersetzten Reden des aktiven Zweigs (einfacher Text oder ein regulärer Ausdruck). Nur die Quellen ändern sich; die Worte der Übersetzung selbst ersetzt du mit dem Suchen und Ersetzen des Buchs.

![Das Fenster, das die Quelle einer Rede bearbeitet](../../images/plugin-reallang-source.png)

![Suchen und Ersetzen in den englischen Quellen der Reden](../../images/plugin-reallang-search-replace.png)

![Eine übersetzte Rede mit dem Englisch in einem Popover](../../images/plugin-reallang-story.png)

Das [veröffentlichte Buch](../books/publishing.md) zeigt sie so, wie das Buch es mit **Leser des veröffentlichten Buchs sehen** verlangt: *die Übersetzung, das Englisch per Klick* (die Voreinstellung), *nur die Übersetzung* (das Englisch wird nie an den Browser des Lesers gesendet) oder *nur das Englisch*.

<a id="exporting"></a>

## Exportieren

Wenn das Buch übersetzte Rede enthält, hat der [Export](../books/export.md)-Dialog das Feld **Übersetzte Rede (echte Sprache)**: *die Übersetzung, wie sie ist*, *nur das Englisch*, *die Übersetzung mit dem Englisch in Fußnoten* oder *das Englisch mit der Übersetzung in Fußnoten*. Der gespeicherte Text des Buchs wird durch einen Export nie geändert.

![Der Export-Dialog mit der übersetzten Rede](../../images/plugin-reallang-export.png)

<a id="together-with-the-conlang-translator"></a>

## Zusammen mit dem Conlang Translator

Ein Buch kann beides enthalten: eine erfundene Sprache für die Elfen und Japanisch für die Stadt. Jedes Plugin hat seine eigenen Sprecher, seine eigene Spracheinstellung und seine eigenen Passagen, und die Passagen der beiden berühren einander nicht. Das Englisch, das jedes Modell liest, enthält beide wieder. Der [Export](../books/export.md) fasst die Fußnoten beider in einer Nummerierung zusammen, und der Viewer zeichnet die Rede beider auf derselben Seite. Stelle bei **Leser des veröffentlichten Buchs sehen** für beide denselben Wert ein: Eine Seite wird einmal gezeichnet, und zwar von dem Plugin, das als Erstes an die Reihe kommt.
<a id="commands"></a>

## Befehle

Alles, was die Bildschirme leisten, ist auch ein Befehl, für die [Befehlszeile](../commands/index.md) und für [Agenten](../agents.md). Eine Sprache wird über ihren **Namen** (Groß- und Kleinschreibung spielen keine Rolle) oder ihre ID angesprochen; ein Teil über sein Handle oder seine Position auf dem aktiven Zweig (der erste Teil ist 1).

| Befehl | |
|---|---|
| `reallang-list`, `reallang-create`, `reallang-update`, `reallang-delete` | Die Bibliothek. `reallang-create` nimmt ein `preset` (`ja-kana-kanji`, `ja-kana`, `ja-romaji`, `other`). `reallang-delete` fragt nach. |
| `reallang-set-book-language` | Die Sprache des geöffneten Buches (das Feld **Sprache der Rede** in den *Einstellungen der Erweiterung*). |
| `reallang-add-book-language`, `reallang-remove-book-language` | Die weiteren Sprachen des geöffneten Buches. Beim Entfernen wird der Benutzer gefragt. |
| `reallang-status` | Die Sprache des Buches und welche Teile übersetzt werden. |
| `reallang-translate-part`, `reallang-translate-range`, `reallang-translate-sentence`, `reallang-translate-text`, `reallang-revert-to-source` | Übersetzen: ein Teil (`missingOnly` übersetzt nur die Reden, die noch auf Englisch sind, `within` zitiert eine Passage, auf die es sich beschränken soll), ein Bereich (`mode` *neu* oder *again*), ein Satz eines Teils, ein Text, der nur zurückgegeben wird, und das Englische zurück. Mit dem optionalen `language` beziehen sie sich auf eine Sprache des Buches (standardmäßig auf alle, bei einem Satz oder einem Text auf die erste). |
| `reallang-glossary`, `reallang-glossary-set`, `reallang-glossary-remove`, `reallang-glossary-accept`, `reallang-glossary-switch`, `reallang-glossary-move` | Das [Glossar](#the-glossary-of-names-and-special-words) des geöffneten Buches in einer Sprache: die zusammengeführten Einträge mit ihrer Ebene lesen, einen Eintrag an einem `level` hinzufügen oder ändern (`language`, `folder` mit dem Namen `folder`, `book`), einen entfernen (fragt nach), die Vorschläge übernehmen, ein Wort einer höheren Ebene für das Buch aus- oder einschalten, einen Eintrag des Buches eine Ebene nach oben verschieben. |
| `reallang-extract-terms`, `reallang-extraction-set` | Die [Wortextraktion](#extracting-the-words-by-model): `reallang-extraction-set` wählt den `prompt` und schreibt den `specification` des geöffneten Buches (was ausgelassen wird, bleibt bestehen), `reallang-extract-terms` liest die Teile von..bis und schlägt dem Glossar des Buches die Begriffe vor (`language` für die Sprache). |
| `reallang-extraction-prompts`, `reallang-extraction-prompt-set`, `reallang-extraction-prompt-remove` | Die Bibliothek der Extraktions-Prompts: die eingebauten und deine eigenen auflisten, einen hinzufügen oder ändern (wer einen eingebauten nennt, erzeugt eine Kopie), einen entfernen (fragt nach). |
| `reallang-edit-source` | Legt die englische Quelle einer übersetzten Rede fest (`part`, `speech` wie `reallang-list-passages` sie nummeriert, `source`); die Übersetzung in ihrem jetzigen Stand gilt als die, zu der sie gehört. Ersetzt die alte Quelle. |
| `reallang-get-source`, `reallang-list-passages` | Lesen: der Text eines Teils, wie die Modelle ihn lesen (das Englische), und die übersetzten Reden eines Teils mit ihrer Lesung und dem Englischen. |
| `reallang-speakers`, `reallang-set-speakers-mode`, `reallang-set-speaker`, `reallang-remove-speaker` | Wer die Sprache im geöffneten Buch spricht (`language` nennt eine der Sprachen des Buches, standardmäßig die erste); `reallang-set-speaker` legt auch die Ebene von `understands` fest. |
| `reallang-set-understanding-prompt` | Ob die Verständnisebenen von selbst in den Prompt der Geschichte eingefügt werden und wie viele Nachrichten vom Ende her. |
| `reallang-understanding` | Wer welcher Sprache nicht folgt, als Text für das {%{`{{command::reallang-understanding::<characters>}}`}%}-[Makro](../templates/macros.md#commands) (die Figuren sind optional). |

Eine Sprache besteht aus ein paar Zeilen Regeln und hat keine Arbeitskopie für einen Agentenlauf (der Conlang Translator kopiert eine Sprache samt Lexikon): Ein Agent, der eine Sprache anlegt oder ändert, ändert deine Bibliothek sofort. Die Sprecher, die Einstellungen des Buches und die Passagen gehören zum Buch, und die Kopie des Buches im Lauf trägt sie mit.

<a id="limits"></a>

## Grenzen

- **Die Qualität hängt vom Modell ab.** Die Höflichkeit ist das Schwierigste am Japanischen; die Regeln und die Anmerkungen zu den Figuren leiten sie an, ein paar von einem Menschen gelesene Teile zeigen, ob sie ausreichen.
- **Die Sprecher bestimmen, welche Sprachen angefragt werden**, ausgehend vom Blickwinkel und von den anwesenden Figuren eines Teils. Eine Rede einer Figur, die der Teil nicht nennt, kann von einer Sprache übersehen werden, deren Sprecher aufgelistet sind; innerhalb einer Anfrage entscheidet der Text des Teils.
- **Kein zweiter Durchgang**, der eine Übersetzung natürlicher umschreibt, und noch keine Prüfung durch Rückübersetzung.
- **Kein Furigana.** Die Lesung ist eine Zeile im Popover, kein Ruby-Text auf der Seite.
- **Ein Teil, den das andere Übersetzer-Plugin übersetzt hat**, wird von diesem Modell mit dieser Übersetzung im Text gelesen (nicht mit seinem Englisch); ihm wird nur gesagt, dass die Rede dort in einer anderen Sprache ist.
- **Ein Smartphone** hat das Panel und den Editor; die Seite der Geschichte (Menüs, Bereichsfenster, Klick in die Geschichte) wurde dort nicht ausprobiert.
