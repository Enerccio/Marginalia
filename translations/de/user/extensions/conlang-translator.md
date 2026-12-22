---
label: Conlang Translator
order: 17
---

# Conlang Translator

Lässt die Figuren deiner Geschichte eine konstruierte Sprache sprechen. Du beschreibst die Sprache (ihre Regeln und ihre Wörter), und das Modell
schreibt die **direkte Rede** der Figuren, die sie sprechen, in dieser Sprache, während die Geschichte dahinter auf Englisch bleibt.

!!!
Der Text der Geschichte enthält die **Conlang**. Alles, was die Geschichte für ein Modell liest (die nächste Generierung, die Zusammenfassungen,
der Lorebook-Scan, die Annotationen, die anderen Erweiterungen), liest das **Englisch**, aus dem die Rede übersetzt wurde. Das Modell muss also nie
deine Sprache verstehen, um die Geschichte fortzusetzen. Ein Klick auf eine übersetzte Rede zeigt das Englisch.
!!!

!!!warning Work in progress
Die Erweiterung funktioniert für Menschen, die die hier beschriebenen Bildschirme nutzen, und über [Befehle](#commands) auch für einen Agenten. Das Smartphone bietet nur einen Teil davon, siehe
[Einschränkungen](#limits).
!!!

<a id="the-idea"></a>

## Die Idee

1. Eine **Sprache** besteht aus zwei Dingen: **Regeln** (Text, für das Modell geschrieben wie ein Grammatikbuch) und einem **Lexikon** (den Wörtern, die
   meist vom Modell geschrieben und von dir beurteilt werden). Sprachen werden einmalig in deinen Einstellungen gespeichert, und beliebig viele Bücher nutzen sie.
2. Ein **Buch** (oder ein Ordner mit Büchern) wählt seine Sprache. Ein Abschnitt wird **von Hand** über sein Menü übersetzt, **automatisch**, wenn er
   final ist, oder **ein Bereich auf einmal**.
3. Eine Anfrage an das Modell pro Abschnitt klassifiziert jede direkte Rede (wird sie in der Sprache gesprochen oder in der Gemeinsprache der
   Geschichte, von dieser Figur, vom Zuhörer verstanden?) und übersetzt die Rede, für die das zutrifft. Ein Wort, das der Sprache fehlt, wird
   nach den Regeln erfunden, **mit Begründung gemeldet** und als **neu** ins Lexikon aufgenommen, damit du es annehmen, ändern, sperren oder verwerfen kannst.
4. Das Englisch bleibt erhalten (in den Daten des Buchs, als *Quelle* der Rede) und wird von jedem Modell gelesen. Die Conlang ist das Original:
   Was du darin von Hand änderst, bleibt bestehen, und ein Abschnitt, den du bearbeitest, wird nie hinter deinem Rücken überschrieben.
<a id="languages"></a>

## Sprachen

Eine Sprache bearbeitest du unter **Settings → Extension Settings → Conlang Translator**, dem Bereich, in dem deine Sprachen aufgelistet sind.

![Die Sprachen in den Einstellungen](../../images/plugin-conlang-settings.png)

| Schaltfläche | |
|---|---|
| **Neue Sprache** | Eine leere Sprache. |
| **Eine Sprache entwerfen** | Ein [Assistent](#the-designer), in dem das Modell jeden Teil einer neuen Sprache vorschlägt und du ihn bearbeitest und übernimmst. |
| **Bearbeiten** | Der [Editor](#the-editor) der ausgewählten Sprache. |
| **Duplizieren** | Eine unabhängige Kopie mit neuem Namen, samt Wörtern. Nutze sie, um eine Änderung auszuprobieren (eine Kopie ist außerdem der einzige Weg, eine Sprache *für ein einzelnes Buch* zu haben: Ein Buch, das eine Sprache wählt, teilt sie mit jedem anderen Buch, das sie wählt). |
| **Vergleichen** | Übernimmt nach einer [Prüfung](#comparing-and-merging) die Änderungen einer anderen Sprache in die ausgewählte. |
| **Exportieren**, **Importieren** | Eine Sprache als Dokument (JSON): die Regeln und das Lexikon, ohne die Verknüpfungen zu einem Buch. Beim Import einer Sprache, deren Namen du schon hast, kannst du wählen, ob du die Unterschiede prüfen oder eine neue Sprache anlegen möchtest. |
| **Löschen** | Nach einer Rückfrage. |

Oben stehen **Modell und Protokoll des Designers**. Unter der Liste stehen die Einstellungen, die Bücher und Ordner von dir **erben**: die Sprache, ob ein Teil für sich übersetzt wird, sowie das Modell und das Protokoll der Übersetzung. Ein Buch oder ein Ordner kann eigene festlegen, siehe [Die Sprache eines Buches wählen](#choosing-the-language-of-a-book). **Speichern** auf dem Einstellungsbildschirm sichert deine Änderungen (die Wörter, die eine Übersetzung in der Zwischenzeit hinzugefügt hat, gehen nicht verloren: Eine Sprache, die du nicht angefasst hast, wird beim Speichern des Bildschirms neu eingelesen).

<a id="the-editor"></a>

### Der Editor

Der Editor ist ein Fenster mit fünf Tabs; er arbeitet bis **Speichern** mit einer Kopie und lässt sich in der Größe ändern, verschieben und maximieren.

| Tab | |
|---|---|
| **Übersicht** | Der Name, eine Beschreibung für dich, die Option **Ein Bindestrich ist Teil eines Wortes** (aus: `thal-orun` und `thalorun` sind dasselbe Wort; an: Der Bindestrich gehört zur Form) sowie das **Beispielbuch** und das **Beispiel-Lorebook**, die der Designer liest. |
| **Regeln** | Die Regeln in **Abschnitten** (Laute und Schreibweise, Grammatik, Wortbildung ...). Jeder Abschnitt legt fest, **wer ihn liest**: *der Übersetzer* (wird in jeder Anfrage mitgeschickt), *nur der Designer* (die Geschichte der Sprache, Hinweise zur Wortbildung) oder *niemand* (deine eigenen Notizen). Das Plugin wertet die Regeln nicht aus: Sie sind Text für das Modell. |
| **Kategorien** | Gruppen von Wörtern (*Menschen & Gesellschaft*, *Natur*, *Partikel* ...). Das Lexikon wird unter diesen Überschriften angezeigt und an das Modell geschickt. Eine Kategorie, die **immer mitgeschickt** wird (Partikel, Pronomen, Zahlen), geht in jede Anfrage ein, auch wenn das Lexikon zu groß ist, um ganz gesendet zu werden. |
| **Register** | Die Sprechweisen (*förmlich*, *sanft*, *vulgär*, *archaisch* ...) mit einer Notiz. Ein Konzept kann für jedes Register eine eigene Form haben; das Modell wählt danach, wer spricht und zu wem. |
| **Lexikon** | Die Wörter, siehe unten. |

![Die Regeln einer Sprache](../../images/plugin-conlang-rules.png)

<a id="the-lexicon"></a>

### Das Lexikon

![Das Lexikon einer Sprache](../../images/plugin-conlang-lexicon.png)

Die Tabelle hat eine **Suche** (nach Wort oder Bedeutung), Filter nach **Kategorie** und **Status** sowie die Aktionen **Hinzufügen**, **Bearbeiten**, **Übernehmen**, **Sperren**, **Ausmustern**, **Löschen** und **Alle neuen übernehmen**. Ein Wort hat:

- die **Form** (wie die Geschichte es schreibt), optional die Form in einer **Schrift**, eine **Kategorie** und eine **Art** (Wurzel, Kompositum, Partikel, Name, Zahl, Wendung);
- eine oder mehrere **Bedeutungen** (ein Homophon hat mehrere, jeweils mit Wortart und Notiz) und die **weiteren Formen des Konzepts** (das förmliche, sanfte und vulgäre Wort für dieselbe Sache, gemeinsam angezeigt und gesendet);
- die **Begründung**: warum das Modell das Wort gewählt hat (die Regel oder die Wurzeln). Du liest sie, um das Wort zu beurteilen, und sie fließt in spätere Anfragen ein, damit die nächste Neuschöpfung derselben Logik folgt;
- einen **Ursprung**: von dir oder vom Modell (mit dem Teil, für den es erfunden wurde, dem Modell und dem Zeitpunkt). Ein Wort des Modells, das du bearbeitest, wird zu deinem;
- einen **Status**: **Neu** (das Modell hat es erstellt und du hast noch nicht hineingeschaut), **Übernommen**, **Gesperrt** (das Modell darf es verwenden, aber nie neu definieren) oder **Ausgemustert** (aufbewahrt, aber dem Modell nicht angeboten: für ein Wort, das ersetzt wurde).

Ein Wort, das das Modell braucht und das im Lexikon fehlt, wird **nie verworfen, nur weil es neu ist**: Es wird sofort hinzugefügt, damit der nächste Teil dasselbe auf dieselbe Weise sagt, und wartet als *Neu*. (Ein geöffneter Tab *Wörter* des Buches zeigt es sofort an.) Eine Übersetzung, die Wörter verwendet, die nicht im Lexikon stehen und die das Modell **nicht** gemeldet hat, wird markiert, weil sich nicht sagen lässt, ob das Wort ein Fehler ist.

<a id="names-for-the-name-generator"></a>

### Namen für den Namensgenerator

Der Tab **Namen** des Editors macht die Sprache für den [Namensgenerator](name-generator.md) verfügbar: Die Namen, die er liefert, klingen wie die Sprache. Füge eine **Namenskategorie** hinzu (zum Beispiel *Orte* oder *Personen*) und markiere dann die Wörter des Lexikons, aus denen sie besteht. Die **Suche** und der **Kategoriefilter** grenzen die Liste ein, **Alle angezeigten markieren** und **Markierung aller angezeigten aufheben** wirken auf die angezeigten Wörter, und **Namen in der Vorschau** erzeugt 20 Namen aus den aktuell markierten Wörtern, bevor du etwas speicherst. Der Namensgenerator trainiert eine Markov-Kette auf den markierten Wörtern, deshalb braucht eine Kategorie einige Wörter (ein Dutzend oder mehr ergibt bessere Namen).

Gespeichert wird nur deine Auswahl, nicht die Wörter: Ein Wort, das du änderst, wird so gelesen, wie es jetzt ist, und ein Wort, das du löschst oder ausmusterst, bleibt bei der Erzeugung der Namen außen vor. Nachdem du die Einstellungen gespeichert hast, wird die Kategorie im Namensgenerator angeboten (im Dialog **Tools** des Lore-Generators und der Handlungsbogen-Gliederung, im Befehl `generate-names`, im Lauf eines Agenten) als *Conlang - Sprache - Kategorie*. Sie gehört dir: Ein anderer Benutzer der Installation sieht nur seine eigenen Kategorien.

![Der Tab Namen: eine Namenskategorie, die Wörter, aus denen sie besteht, und zwanzig Namen daraus](../../images/plugin-conlang-names.png)

<a id="the-designer"></a>

### Der Designer

Das Menü **Mit KI entwerfen** des Editors bittet das Modell um Hilfe, immer mit der Sprache **so, wie sie ist** (ihre Regeln, Register, Kategorien, das Lexikon und das Beispiel-Lorebook), und immer als **Vorschlag**: Nichts wird geschrieben, bevor du es geprüft hast.

![Das Menü des Designers](../../images/plugin-conlang-designer-menu.png)

| Aktion | |
|---|---|
| **Wörter generieren ...** | Wörter für eine Kategorie, in einer bestimmten Anzahl, mit einer Notiz („die Küche eines Belagerungslagers“). |
| **Einen Abschnitt mit KI hinzufügen ...** | Ein neuer Abschnitt der Regeln für das, was ihnen fehlt (Zahlen, Farben, Höflichkeit), und die Wörter, die er braucht. |
| **Einen Abschnitt neu schreiben ...** | Das Modell schreibt einen Abschnitt so um, wie du es verlangst. Das Modell liefert den **ganzen Abschnitt** zurück, deshalb ist ein sehr langer Abschnitt langsam und teuer: Halte Abschnitte kurz, ein Thema pro Abschnitt. |
| **Die Sprache prüfen** | Eine Liste von Widersprüchen, Lücken und Wörtern, die das Lautsystem verletzen, jeweils mit Abschnitt und Korrekturvorschlag. Nichts wird geändert. |
| **Den Designer fragen ...** | Ein Gespräch; eine Antwort mit Wörtern oder Abschnitten lässt sich als Änderungen prüfen. |

**Eine Sprache entwerfen** im Bereich ist ein Assistent mit sieben Schritten (der Auftrag, die Laute, die Schrift, die Grammatik, die Wortbildung, die ersten Wörter nach Kategorien und ein Test mit Sätzen). Jeder Schritt ist ein Abschnitt, den das Modell vorschlägt und den du bearbeitest, mit einer Notiz verfeinerst und übernimmst; die Sprache existiert bis **Beenden / Abschließen** nur im Fenster.

![Der Assistent, der eine Sprache entwirft](../../images/plugin-conlang-wizard.png)

<a id="comparing-and-merging"></a>

### Vergleichen und Zusammenführen

**Vergleichen** (und der Import einer Sprache, die du schon hast) öffnet ein Fenster mit den Unterschieden zwischen zwei Sprachen, jeweils eine Zeile mit einem Kontrollkästchen: was hinzugefügt, geändert, gelöscht oder verschoben wurde, und zwar bei den Feldern, Regeln, Kategorien, Registern, Wörtern und Namenskategorien der Sprache. Eine Änderung, die beide Seiten unterschiedlich vorgenommen haben, ist ein **Konflikt**: Dein Wert bleibt erhalten, bis du den der anderen Seite wählst oder einen eigenen schreibst. Was du auswählst, wird in die Sprache auf dem Bildschirm geschrieben und gespeichert, wenn du den Einstellungsbildschirm speicherst. Dasselbe Fenster zeigt, was der Designer vorschlägt.

![Die Prüfung der Unterschiede zwischen zwei Sprachen](../../images/plugin-conlang-review.png)
<a id="choosing-the-language-of-a-book"></a>

## Die Sprache eines Buchs wählen

Der Tab **Prompts** im Fenster des Buchs enthält unter *Einstellungen der Erweiterung* die Felder der Erweiterung; das Fenster des Ordners hat dieselben. Leer bedeutet *erben*: erst der Ordner
darüber, dann die Einstellungen deines Benutzers.

![Die Felder eines Buchs](../../images/plugin-conlang-book.png)

| Feld | |
|---|---|
| **Sprache der Rede** | Die Sprache, in die das Buch übersetzt wird. Leer: Das Buch wird nicht übersetzt. |
| **Einen neuen Abschnitt von selbst übersetzen** | Ein Abschnitt wird übersetzt, wenn er final ist: nach einer Generierung, nach der automatischen Kommentierung und Überarbeitung, falls das Buch sie hat, als Schritt von [dem, was auf den Abschnitt folgt](../books/story-editor.md#what-follows-a-generated-part) (das Panel der Läufe zeigt ihn an, sein **Stopp** hält ihn an). |
| **Modell der Übersetzung**, **Protokoll der Übersetzung** | Leer: das Modell und das Protokoll des Buchs, sonst deine Standardeinstellungen. |
| **Leser des veröffentlichten Buchs sehen** | Was der [Viewer](#the-viewer) anzeigt. |

<a id="the-conlang-tab-of-the-book"></a>

## Der Tab Plansprache des Buchs

Das Fenster der Geschichte hat einen Tab **Plansprache** (im selben Dock wie die Kapitel und das Lorebook; zieh ihn dorthin, wo du ihn haben möchtest) für die Sprache *dieses* Buchs. Er hat vier eigene Tabs, und **Aktualisieren** liest die Sprache neu ein, nachdem du sie im Fenster des Buchs geändert hast. Hat ein Buch [mehr als eine Sprache](#more-than-one-language-in-a-book), gibt es neben **Aktualisieren** ein Feld, das auswählt, auf welche davon sich die Tabs *Wörter*, *Sprecher* und *Schnellübersetzung* beziehen.

<a id="words"></a>

### Wörter

Das Lexikon der Sprache des Buchs, mit der Suche, den Filtern und den Aktionen des [Editors](#the-lexicon): Schlage beim Schreiben ein Wort nach, bearbeite es, übernimm die Wörter, die das Modell erfunden hat, sperre eines oder ziehe es zurück. Die Änderung wird sofort in deiner Bibliothek gespeichert (die Wörter, die eine Übersetzung in der Zwischenzeit hinzugefügt hat, gehen nicht verloren).

<a id="speakers"></a>

### Sprecher

Wer die Sprache **in diesem Buch** spricht. Die Sprecher gehören zum Buch, nicht zur Sprache: Dieselbe Sprache wird in einer anderen Geschichte von anderen Menschen gesprochen, deshalb enthält eine Sprache, die du duplizierst, exportierst oder vergleichst, keine Figuren.

Standardmäßig **sprechen alle die Sprache außer den aufgeführten Figuren** (oder umgekehrt nur die aufgeführten). Das ist nur die Voreinstellung: Der Text setzt sie außer Kraft („sagte sie in der Gemeinsprache“, „die Wache verstand kein Wort“), und das Modell entscheidet für jede Rede selbst. Für jede Figur kannst du das **Geschlecht** vermerken (eine Sprache, die das Geschlecht markiert, liegt falsch, wenn der Abschnitt nur „sie“ sagt) und die **Stimme** („förmlich, knapp, derb“), die das Modell mit den Registern der Sprache abgleicht. Änderungen werden sofort im Buch gespeichert.

Jede Figur kann außerdem eine Stufe des **Verstehens** haben: *versteht nichts*, *kennt ein paar Wörter*, *versteht das meiste* oder *versteht alles*. Lässt du das Feld leer (oder auf *versteht alles*), wird den Modellen nichts mitgeteilt. Nutze es für Menschen, die die Sprache hören, ohne sie zu sprechen: *Tomáš: versteht nichts*, *Übrige Dorfbewohner: versteht das meiste* (der Name ist nur Text, daher funktioniert auch eine Gruppe). Die Stufen sind **für das ganze Buch fest** und werden den Modellen als Information übergeben; was eine Figur damit anfängt, liegt beim Modell, und du kannst in den Anweisungen jederzeit mehr sagen („Tomáš versteht nicht, was sie sagen“).
Sie erreichen die Modelle auf zwei Wegen: Das **Geschichtsmodell** erhält eine kurze Nachricht mit den Stufen (wie die Anmerkung des Autors in den Prompt eingefügt; das Kästchen über der Liste schaltet sie ab, und die Zahl gibt an, wie viele Nachrichten vom Ende entfernt sie steht), und das Modell, das **einen Abschnitt prüft** (*Mit KI kommentieren*), erhält sie als Abschnitt der Fakten, sodass es eine Figur markieren kann, die auf Worte reagiert, denen sie nicht folgen kann. Möchtest du den Text lieber selbst platzieren, schalte das Einfügen ab und verwende das [Makro](../templates/macros.md#commands) {%{`{{command::conlang-understanding}}`}%} in einer Vorlage; es nimmt optional eine Liste von Figuren entgegen, die behalten werden sollen.

![Der Tab Plansprache: die Sprecher und zwei Figuren, die der Sprache nicht folgen](../../images/plugin-conlang-tab.png)

<a id="languages"></a>

### Sprachen

Die anderen Sprachen des Buchs neben der, die das Feld **Sprache der Rede** nennt: siehe [Mehr als eine Sprache in einem Buch](#more-than-one-language-in-a-book).

<a id="quick-translate"></a>

### Schnellübersetzung

Schreibe einen Text auf Englisch (eine Wendung, einen Namen, eine Zeile, die du noch nicht geschrieben hast), optional wer ihn sagt und zu wem, und klicke auf **Übersetzen**: Das Modell übersetzt ihn in die
Sprache des Buchs mit den Regeln, den Registern und dem Lexikon sowie den Notizen der im Text genannten Figuren. Es wird nichts in die Geschichte geschrieben. Das Ergebnis ist die
Übersetzung, eine Anmerkung zu den Entscheidungen und die **Wörter, die die Übersetzung brauchte** und die im Lexikon fehlten, jeweils mit Bedeutung und Begründung; wähle die gewünschten aus und klicke auf **Die ausgewählten Wörter importieren**:
Sie kommen als *neu* ins Lexikon, genauso wie die Wörter eines übersetzten Abschnitts. Wörter in der Übersetzung, die weder im Lexikon stehen noch gemeldet wurden, werden als Warnung aufgelistet.

<a id="more-than-one-language-in-a-book"></a>

## Mehr als eine Sprache in einem Buch

Ein Epos kann eine Sprache für die Elfen, eine andere für die Zwerge und eine dritte für die Orks haben. Ein Buch nennt **zuerst eine Sprache** (das Feld oben, das auch ein Ordner oder deine Einstellungen vorgeben können),
und der Tab **Sprachen** im Tab **Plansprache** fügt **weitere Sprachen** aus deiner Bibliothek einzeln hinzu und nimmt sie wieder weg.

- **Jede Sprache hat ihre eigenen Sprecher.** Der Tab *Sprecher* bezieht sich auf die Sprache, die das Feld oben auswählt. Die erste Sprache sprechen wie bisher alle außer den Figuren, die du aufführst;
  **eine Sprache, die du hinzufügst, beginnt als „nur die aufgeführten Figuren sprechen sie“, ohne dass jemand aufgeführt ist**, daher wird für sie nichts angefragt, bis du aufführst, wer sie spricht. Führe eine Figur als Ausnahme der ersten
  Sprache auf, wenn eine andere Sprache ihre ist, oder wenn die erste Sprache auch für ihre Rede angefragt wird (eine Rede, die zwei Sprachen beanspruchen, bleibt bei der Sprache, die zuerst angefragt wird). Eine Figur kann mehr als eine Sprache sprechen
  (führe sie in beiden auf; der Text des Abschnitts sagt dem Modell, in welcher Sprache eine Rede gehalten wird).
- **Eine Anfrage für jede Sprache.** Eine Anfrage enthält nur die Regeln und das Lexikon einer Sprache und nur die Reden ihrer Sprecher; ein Abschnitt mit der Rede zweier Sprachen braucht zwei Anfragen, eine nach
  der anderen. Die zweite liest den Abschnitt mit dem Englisch der Reden der ersten und lässt diese übersetzten Reden unverändert. Ein Abschnitt, dessen Erzählperspektive und anwesende Figuren alle außerhalb der Sprecher einer
  Sprache liegen, wird für diese Sprache nicht angefragt (ein Abschnitt, der keine Figur nennt, wird für jede Sprache angefragt, die Sprecher hat).
- **Eine Passage kennt ihre Sprache.** Das Popover, der Export und der Viewer funktionieren wie bisher; **Dialoge übersetzen (Plansprache)** noch einmal für eine Sprache lässt die Reden der anderen unberührt, und **Put the English back**
  kann für eine Sprache oder für alle gelten.
- **Die Menüs fragen, welche Sprache** gemeint ist, wenn das Buch mehr als eine hat: das Menü eines Abschnitts (*Dialoge übersetzen (Plansprache)*: eine der Sprachen oder *All languages*) und der Rechtsklick auf einen markierten Satz (eine Sprache).
  **Abschnitte übersetzen (Plansprache)** hat ein Feld *Sprache* (standardmäßig alle Sprachen); *die Abschnitte, die nicht übersetzt sind* bedeutet „in dieser Sprache nicht übersetzt“.
- **Der automatische Lauf** übersetzt einen neuen Abschnitt in jede Sprache, deren Sprecher darin vorkommen können.
<a id="translating"></a>

## Übersetzen

- **Von Hand:** Das Menü eines Abschnitts hat das Untermenü **Übersetzen** (der Rechtsklick auf den Text hat es auch), und darin **Dialoge übersetzen (Plansprache)** (diese Einträge und **Abschnitte übersetzen (Plansprache)** werden nur in einem Buch angezeigt, das eine Sprache dieses Plugins hat). Ein Abschnitt, der schon übersetzt ist, wird **aus seinem Englisch** neu übersetzt. So übersetzt du einen Abschnitt auch neu, nachdem sich die Regeln oder das Lexikon geändert haben. Ein Buch mit mehr als einer Sprache fragt zuerst, [welche](#more-than-one-language-in-a-book).
- **Von selbst:** Mit **Einen neuen Abschnitt von selbst übersetzen** wird ein generierter Abschnitt übersetzt, sobald er final ist. Ein *Neu generieren* eines Abschnitts gibt ihm neues Englisch und entfernt die alte Übersetzung.
- **Reden, die das Modell übersehen hat:** Manchmal lässt eine Übersetzung eine Rede auf Englisch stehen. **Übersetzen → Fehlende Dialoge übersetzen (Plansprache)** im Menü eines Abschnitts übersetzt nur die Reden, die noch auf Englisch sind, und lässt die übersetzten unverändert. Bei markiertem Text tut der Rechtsklick **Übersetzen → Fehlende Dialoge in der Auswahl übersetzen (Plansprache)** dasselbe für die Reden, die die Auswahl berührt. Das Modell bekommt den Abschnitt so, wie er ist, mit den übersetzten Reden darin, und wird nur um die Reden gebeten, die noch auf Englisch sind. Der Lauf ist daher günstiger als die Übersetzung des ganzen Abschnitts. Es wird nichts als Rede geschrieben. Damit lässt sich also kein Satz übersetzen, den das Modell nicht als Rede erkennt: Nimm dafür *Translate selected text*.
- **Ein Satz, den du selbst geschrieben hast:** Markiere ihn im Text eines Abschnitts, klicke mit der rechten Maustaste und wähle **Übersetzen → Markierten Text übersetzen (Plansprache)**. Das Modell übersetzt den markierten Text
  (Leerzeichen und ein Paar Anführungszeichen darum bleiben außen vor) mit der Sprache, den Notizen der Figuren und der Geschichte darum herum. Der Text wird durch die Übersetzung ersetzt, und
  das Englisch bleibt als Quelle der Rede erhalten, sodass ein Klick darauf das Englisch zeigt wie bei jeder übersetzten Rede. Die Wörter, die das Modell erfinden musste, werden dem Lexikon als
  *neu* hinzugefügt, wie bei einem übersetzten Abschnitt. Eine Auswahl, die eine übersetzte Rede enthält, wird abgelehnt (setze zuerst das Englisch zurück), ebenso eine Auswahl in einem Abschnitt, der sich inzwischen geändert hat.
- **Ein Bereich:** **Abschnitte übersetzen (Plansprache)** im Werkzeugmenü der Geschichte öffnet ein Fenster, das neben der Geschichte geöffnet bleibt.

  ![Abschnitte übersetzen](../../images/plugin-conlang-range.png)

  Wähle **Ab Abschnitt** und **Bis Abschnitt** (Abschnitte mit Text, gezählt ab 1 wie im Export) und was geschehen soll: *Translate the parts that are not translated*, *Translate the translated
  parts again* (nachdem sich die Regeln oder das Lexikon geändert haben) oder nach einer Rückfrage *Put the English back*. Das Fenster sagt, wie viele Abschnitte der Bereich enthält und auf wie viele sich die Auswahl
  auswirkt, zeigt *Part n of m* und einen Knopf **Stopp**, der nach dem Abschnitt wirkt, der gerade bearbeitet wird (eine bereits begonnene Anfrage an das Modell lässt sich nicht zurücknehmen). Ein Abschnitt, bei dem es fehlschlägt, wird
  mitgezählt, und der Lauf geht weiter. Eine fehlende Sprache oder ein fehlendes Modell beendet ihn. Die Geschichte wird neu gezeichnet, wenn der Lauf zu Ende ist. Bearbeitest du einen Abschnitt, während der Lauf läuft, schlägt nur dieser eine Abschnitt fehl, nicht der Lauf.

Eine Übersetzung wird wie jede Änderung des Textes gespeichert: Der Verlauf des Abschnitts bekommt eine Version, der Abschnitt wird **nicht als bearbeitet markiert**, und das Englisch bleibt erhalten. **Eine Rede, die du von Hand geändert hast, bleibt unverändert**, wenn der Abschnitt erneut übersetzt oder ins Englische zurückgesetzt wird, denn sie enthält deine Worte.

!!!
Eine Übersetzung dauert so lange, wie das Modell für den Abschnitt braucht: auf einem lokalen Modell, das nachdenkt, Minuten. Die Erweiterung bittet das Modell nachzudenken (die Übersetzung von Genus, Numerus und
Sprachebene wird dadurch viel besser), also gib dem Modell ein großzügiges Ausgabelimit.
!!!

<a id="what-the-reader-sees"></a>

## Was der Leser sieht

<a id="in-the-story"></a>

### In der Geschichte

Eine übersetzte Rede hat eine **gepunktete Linie**. Ein Klick darauf zeigt das Englisch in einem Popover: wer es gesagt hat, und *(not understood by the listener)*, wenn der Zuhörer die
Sprache nicht versteht. Ein roter Hinweis sagt, dass du den Text der Plansprache nach der Übersetzung bearbeitet hast, sodass das Englisch vielleicht nicht mehr dem entspricht, was dort jetzt steht.

**Edit the source** (ein Knopf im Popover, nur in deinen eigenen Ansichten; die Leser eines veröffentlichten Buchs haben ihn nicht) öffnet ein kleines Fenster mit der Übersetzung, wie die Geschichte sie hat, und dem Englisch,
das die Modelle lesen. Nutze es, wenn ein Muttersprachler die Übersetzung von Hand korrigiert hat und das Englisch jetzt etwas anderes sagt, oder wenn das Modell das Englisch falsch hatte. Beim Speichern bekommt die Rede ihr neues
Englisch, die Übersetzung in ihrem jetzigen Stand gilt als die, zu der das Englisch gehört (der rote Hinweis verschwindet), und von da an lesen die Modelle das neue Englisch an dessen Stelle. Der Text des Abschnitts wird nicht
geändert, und *Dialoge übersetzen (Plansprache)* ersetzt wieder beides. `conlang-edit-source` tut dasselbe von der Kommandozeile aus.

![Das Fenster, in dem die Quelle einer Rede bearbeitet wird](../../images/plugin-conlang-source.png)

**Search and replace in the sources** (der Knopf mit den Pfeilen oben im Tab Conlang) öffnet das Such-und-Ersetzen-Fenster der Anwendung über die englischen Quellen der übersetzten Reden des
aktiven Zweigs (einfacher Text oder ein regulärer Ausdruck, mit oder ohne Beachtung der Groß- und Kleinschreibung; die Tabelle listet die Reden mit einem Treffer nach Abschnitt und Nummer der Rede auf). Nutze es für einen Namen, der im Englischen auf zwei Arten geschrieben wurde.
Nur die Quellen ändern sich; um die Wörter der Übersetzung selbst zu ändern, nimm Suchen und Ersetzen des Buchs. Eine Rede, deren Quelle nach der Suche geändert wurde, bleibt unverändert und wird mitgezählt.

![Suchen und Ersetzen über die englischen Quellen der Reden](../../images/plugin-conlang-search-replace.png)

![Das Englisch hinter einer übersetzten Rede](../../images/plugin-conlang-story.png)

<a id="the-viewer"></a>

### Der Viewer

Der Viewer eines [veröffentlichten Buchs](../books/publishing.md) zeigt die übersetzte Rede so, wie das Buch es verlangt, mit dem Feld **Leser des veröffentlichten Buchs sehen** (eine Auswahl des Buchs oder seiner Ordner; deine eigenen Standardwerte
bestimmen nie, was ein Leser sieht):

| | |
|---|---|
| **Die Plansprache, das Englische per Klick** | Die Voreinstellung. Ein Klick (ein Tippen auf dem Handy) öffnet das Popover mit dem Englisch. |
| **Nur die Plansprache** | Das Englisch wird nie an den Browser des Lesers gesendet. |
| **Nur das Englische** | Das Buch, als wäre es nie übersetzt worden. |

Im Klick-Modus enthält die Seite nur die Plansprache; das Englisch einer Rede wird vom Server geholt, wenn der Leser darauf klickt.

![Das Englisch hinter einer übersetzten Rede, im Viewer](../../images/plugin-conlang-viewer.png)

<a id="exporting"></a>

## Export

Wenn das Buch übersetzte Rede enthält, hat der [Export](../books/export.md)-Dialog das Feld **Übersetzte Rede**:

![Der Export-Dialog](../../images/plugin-conlang-export.png)

| | |
|---|---|
| **Die Plansprache, wie sie ist** | Die Voreinstellung: der Text, wie er gespeichert ist. |
| **Nur das Englische** | Die Rede wird durch ihr Englisch ersetzt. |
| **Die Plansprache, das Englische in Fußnoten** | Jede übersetzte Rede bekommt eine Fußnote mit dem Englisch (und dem Sprecher). |
| **Das Englische, die Plansprache in Fußnoten** | Umgekehrt. |

Die Fußnoten sind die [Fußnoten des Exports](../books/export.md#footnotes): verlinkte Anmerkungen in HTML und EPUB, Endnoten nach jedem Abschnitt im Klartext, echte Fußnoten am Seitenende in Word und PDF. Eine Rede, die du nach der Übersetzung bearbeitet hast,
bleibt unverändert und hat keine Fußnote. Der gespeicherte Text des Buchs wird durch einen Export nie geändert.
<a id="commands"></a>

## Befehle

Alles, was die Oberflächen tun, ist auch ein Befehl, für die [Kommandozeile](../commands/index.md) und für [Agenten](../agents.md): Ein Agent kann eine Sprache anlegen, sie ausbauen, ein Buch übersetzen und das Ergebnis prüfen, ohne dass eine Person an den Dialogen sitzt. Eine Sprache wird über ihren **Namen** (Groß- und Kleinschreibung spielt keine Rolle) oder ihre ID angesprochen; ein Abschnitt der Regeln über seinen Titel oder seine Nummer in `conlang-list-rules`; eine Kategorie über ihren Namen oder ihre Nummer; ein Wort über seine Form (die ID von `conlang-list-words` nur, um Homophone zu unterscheiden); ein Teil wie in den anderen Befehlen der Anwendung über sein Handle oder seine Position auf dem aktiven Zweig (der erste Teil ist 1). Die Kommandozeile nimmt jedes Argument eines Befehls entgegen; ein Agent darf die optionalen weglassen.

| Befehl | |
|---|---|
| `conlang-list`, `conlang-get`, `conlang-create`, `conlang-duplicate`, `conlang-update`, `conlang-delete`, `conlang-export`, `conlang-import`, `conlang-set-references` | Die Bibliothek. `conlang-delete` fragt nach und steht einem Agenten nicht zur Verfügung. |
| `conlang-list-name-categories`, `conlang-add-name-category`, `conlang-update-name-category`, `conlang-delete-name-category`, `conlang-preview-names` | Die Namenskategorien für den [Namensgenerator](name-generator.md) (der Tab **Namen**). Hinzufügen und Aktualisieren nehmen die Wörter des Lexikons (`;` dazwischen) oder eine ganze Kategorie des Lexikons; beim Löschen wird die Benutzerin oder der Benutzer gefragt; die Vorschau braucht den Namensgenerator. Die eigenen Befehle `list-name-categories` und `generate-names` des Generators listen die Namen auf und erzeugen sie. |
| `conlang-set-book-language` | Die Sprache des geöffneten Buchs (das Feld **Sprache der Rede** in seinen *Einstellungen der Erweiterung*). |
| `conlang-add-book-language`, `conlang-remove-book-language` | Die anderen Sprachen des geöffneten Buchs. Beim Entfernen wird die Benutzerin oder der Benutzer gefragt; der Befehl steht einem Agenten nicht zur Verfügung. |
| `conlang-list-rules`, `conlang-get-rules`, `conlang-add-rules`, `conlang-update-rules`, `conlang-delete-rules`, `conlang-move-rules` | Die Abschnitte der Regeln. |
| `conlang-list-categories`, `conlang-add-category`, `conlang-update-category`, `conlang-move-category`, `conlang-delete-category` | Die Kategorien der Wörter. |
| `conlang-list-registers`, `conlang-add-register`, `conlang-update-register`, `conlang-delete-register` | Die Register. |
| `conlang-list-words` | Das Lexikon, seitenweise, mit Filtern: Kategorie, Status (*neu*, akzeptiert, gesperrt, ausgemustert) und ein Text. |
| `conlang-get-word`, `conlang-add-word`, `conlang-update-word`, `conlang-delete-word` | Ein Wort. Ein Wort, das ein Agent hinzufügt oder ändert, gehört dem Modell und ist **neu**; ein gesperrtes Wort kann nicht geändert oder gelöscht werden. |
| `conlang-lock-word`, `conlang-unlock-word`, `conlang-retire-word`, `conlang-restore-word`, `conlang-accept-words` | Der Status der Wörter. |
| `conlang-check-lexicon` | Wiederholte Bedeutungen, Wörter ohne Kategorie, Komposita mit Teilen, die nicht im Lexikon stehen, und die Homophone (zur Information). Kein Modell. |
| `conlang-status` | Die Sprache des Buchs und welche Teile übersetzt sind. |
| `conlang-translate-part`, `conlang-translate-range`, `conlang-translate-sentence`, `conlang-translate-text`, `conlang-revert-to-source` | Übersetzen: ein Teil (`missingOnly` übersetzt nur die Reden, die noch auf Englisch sind, `within` zitiert eine Passage, um darauf zu beschränken), ein Bereich (`mode` *neu* oder *erneut*), ein Satz eines Teils, ein Text, der nur zurückgegeben wird, und das Englische zurück. Bei einem Bereich wird für *erneut* die Benutzerin oder der Benutzer gefragt; beim Englischen zurück ebenso. Mit dem optionalen `language` beziehen sie sich auf eine Sprache des Buchs (standardmäßig auf alle, bei einem Satz oder einem Text auf die erste). |
| `conlang-edit-source` | Legt die englische Quelle einer übersetzten Rede fest (`part`, `speech` so, wie `conlang-list-passages` sie nummeriert, `source`); die Übersetzung, wie sie jetzt ist, gilt als die, zu der sie gehört. Ersetzt die alte Quelle. |
| `conlang-check-translation`, `conlang-get-source`, `conlang-list-passages` | Lesen: die Wörter einer übersetzten Rede, die das Lexikon nicht hat, der Text eines Teils, wie die Modelle ihn lesen (das Englische), und die übersetzten Reden eines Teils mit ihrem Englisch. |
| `conlang-speakers`, `conlang-set-speakers-mode`, `conlang-set-speaker`, `conlang-remove-speaker` | Wer die Sprache im geöffneten Buch spricht (`language` nennt eine der Sprachen des Buchs, standardmäßig die erste); `conlang-set-speaker` setzt auch die Stufe von `understands`. |
| `conlang-set-understanding-prompt` | Ob die Verständnisstufen von selbst in den Prompt der Geschichte eingefügt werden und wie viele Nachrichten vom Ende an. |
| `conlang-design-words`, `conlang-design-rules`, `conlang-rewrite-rules`, `conlang-design-stage`, `conlang-ask-designer`, `conlang-try-sentences` | Der Designer. Mit `ask true` gibt ein Befehl den Vorschlag als nummerierte Liste von Änderungen zurück und hält ihn; es wird nichts geändert. |
| `conlang-review` | Die Prüfung der Sprache durch den Designer: nur Befunde. |
| `conlang-apply-changes` | Wendet die gehaltenen Änderungen an, alle oder die angegebenen Nummern (dasselbe wie **Anwenden** in der Prüfung). |
| `conlang-pending-changes`, `conlang-take-pending-changes`, `conlang-discard-pending-changes` | Was ein Agentenlauf im Buch hinterlassen hat, siehe [unten](#agent-runs). |
| `conlang-understanding` | Wer welche Sprache nicht versteht, als Text, für das Makro {%{`{{command::conlang-understanding::<characters>}}`}%} (die Figuren sind optional). |
| `conlang-lexicon`, `conlang-rules` | Das Lexikon und die Regeln, die eine Übersetzungsanfrage sendet, als Text, für die [Makros](../templates/macros.md#commands) {%{`{{command::conlang-lexicon::<language>}}`}%} und {%{`{{command::conlang-rules::<language>}}`}%}. |

<a id="agent-runs"></a>

### Agentenläufe

Ein Agent arbeitet an einer **Kopie des Buchs**, und die Sprachen gehören nicht zum Buch, daher kann ein Agent deine Bibliothek nicht hinter deinem Rücken verändern. Wenn ein Lauf zum ersten Mal eine Sprache **ändert** (ein Wort, eine Regel oder die Wörter, die eine Übersetzung erfindet), wird diese Sprache in die Kopie des Buchs kopiert, zusammen mit der Version, von der sie kopiert wurde; von da an liest und schreibt der Lauf seine eigene Kopie. Ein Lauf, der nur liest oder nur mit den vorhandenen Wörtern übersetzt, kopiert nie etwas. Die Kopie geht dorthin, wohin die Kopie des Buchs geht: zu den Checkpoints und ihrer Wiederherstellung, zur Prüfung des Laufs und zu seinem Löschen.

Wenn du das Ergebnis des Laufs **anwendest**, landet die Sprache im Buch, **nicht in deiner Bibliothek**. Der Tab **Plansprache** des Buchs zeigt dann *An agent run changed the language ...* mit **Prüfen** und **Verwerfen**. Die Prüfung vergleicht drei Versionen: die Sprache, als der Lauf sie kopiert hat, die Version des Laufs und deine Bibliothek, wie sie jetzt ist. Was du in der Zwischenzeit in der Bibliothek geändert hast, bleibt also erhalten, und was ihr beide geändert habt, ist ein Konflikt, den du entscheidest. Dasselbe über Befehle: `conlang-pending-changes` listet die Änderungen als Nummern auf, und `conlang-take-pending-changes` übernimmt sie (es fragt dich). Eine Sprache, die der Lauf angelegt hat, wird nach deiner Bestätigung als Ganzes hinzugefügt.

Der Lauf liest die Bibliothek, bis er zum ersten Mal eine Sprache ändert, danach seine eigene Kopie: Was du in einer Sprache änderst, während der Lauf arbeitet, sieht der Lauf nicht, geht aber auch nicht verloren.

<a id="limits"></a>

## Grenzen

- **Die Qualität hängt vom Modell ab.** Die Erweiterung prüft, was sie kostenlos prüfen kann (dass die zitierte Rede im Teil steht, die Sprache, die Wörter gegen das Lexikon und ihre Regeln für Komposita und Affixe), und meldet den Rest; deine Grammatik prüft sie nicht. Probiere eine Sprache an einigen Teilen aus, bevor du einen langen Lauf startest, und nutze **Die Sprache prüfen** des Designers, wenn sich ein Fehler wiederholt.
- **Eine Sprache wird von den Büchern geteilt, die sie verwenden.** Ein Wort, das du änderst, oder ein Wort, das eine Übersetzung hinzufügt, ändert sie für jedes Buch der Reihe. Das ist so gewollt (eine Welt), und mit **Duplizieren** hältst du eine Sprache getrennt.
- **Die Sprachänderungen eines Agenten warten im Buch.** Du übernimmst sie in die Bibliothek, nachdem der Lauf angewendet wurde; eine Sprache wird nicht gesperrt, während ein Lauf arbeitet.
- **Befehle ersetzen kein Wort in der Geschichte**, und eine erneute Übersetzung kann die Übersetzungen, deren Englisch sich nicht geändert hat, nicht beibehalten (jeder Teil des Bereichs wird erneut angefragt).
- **Ein Smartphone** hat das Panel, den Editor, die Prüfung und den Assistenten, aber das Raster des Lexikons scrollt seitwärts; das Antippen einer Rede im Viewer funktioniert; die Seite der Geschichte (das Menü eines Teils, das Bereichsfenster, der Klick in der Geschichte) wurde dort nicht ausprobiert.
