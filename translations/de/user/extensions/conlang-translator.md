---
label: Conlang-Übersetzer
order: 17
---

# Conlang-Übersetzer

Lässt die Figuren deiner Geschichte eine konstruierte Sprache sprechen. Du beschreibst die Sprache (ihre Regeln und ihre Wörter), und das Modell
schreibt die **wörtliche Rede** der Figuren, die sie sprechen, in dieser Sprache, während die Geschichte das Englische dahinter behält.

!!!
Der Text der Geschichte enthält die **Conlang**. Alles, was die Geschichte einem Modell vorliest (die nächste Generierung, die Zusammenfassungen,
der Lorebook-Scan, die Anmerkungen, die anderen Erweiterungen), liest das **Englische**, aus dem die Rede übersetzt wurde, sodass das Modell
deine Sprache nie verstehen muss, um die Geschichte weiterzuführen. Ein Klick auf eine übersetzte Rede zeigt das Englische.
!!!

!!!warning In Arbeit
Die Erweiterung funktioniert für Menschen, die die hier beschriebenen Bildschirme verwenden, und über [Befehle](#commands) für einen Agenten. Das Telefon hat nur einen Teil davon, siehe
[Einschränkungen](#limits).
!!!

<a id="the-idea"></a>

## Die Idee

1. Eine **Sprache** besteht aus zwei Dingen: **Regeln** (Text, für das Modell wie ein Grammatikbuch geschrieben) und einem **Lexikon** (den Wörtern, größtenteils
   vom Modell geschrieben und von dir beurteilt). Sprachen werden einmal in deinen Einstellungen gespeichert, und beliebig viele Bücher verwenden sie.
2. Ein **Buch** (oder ein Ordner mit Büchern) wählt seine Sprache. Ein Teil wird **von Hand** über sein Menü übersetzt, **von selbst**, wenn er
   fertig ist, oder **ein ganzer Bereich auf einmal**.
3. Eine Anfrage an das Modell pro Teil ordnet jede wörtliche Rede ein (wird sie in der Sprache gesprochen oder in der gemeinsamen Sprache der
   Geschichte, von dieser Figur, vom Zuhörer verstanden?) und übersetzt die Rede, die in der Sprache gesprochen wird. Ein Wort, das der Sprache fehlt, wird
   nach den Regeln erfunden, **mit der Begründung gemeldet** und dem Lexikon als **neu** hinzugefügt, damit du es annehmen, ändern, sperren oder verwerfen kannst.
4. Das Englische bleibt erhalten (in den Daten des Buchs, als *Quelle* der Rede) und wird von jedem Modell gelesen. Die Conlang ist das Original:
   Was du von Hand an ihr änderst, bleibt, und ein Teil, den du bearbeitest, wird nie hinter deinem Rücken überschrieben.
<a id="languages"></a>

## Sprachen

Eine Sprache bearbeiten Sie unter **Settings → Extension Settings → Conlang Translator**, dem Bereich, der Ihre Sprachen auflistet.

![Die Sprachen in den Einstellungen](../../images/plugin-conlang-settings.png)

| Schaltfläche | |
|---|---|
| **New language** | Eine leere Sprache. |
| **Design a language** | Ein [Assistent](#the-designer), in dem das Modell jeden Teil einer neuen Sprache vorschlägt und Sie ihn bearbeiten und annehmen. |
| **Edit** | Der [Editor](#the-editor) der ausgewählten Sprache. |
| **Duplicate** | Eine unabhängige Kopie mit neuem Namen, samt Wörtern und allem. Damit können Sie eine Änderung ausprobieren (eine Kopie ist auch die einzige Möglichkeit, eine Sprache *nur für ein Buch* zu haben: Ein Buch, das eine Sprache wählt, teilt sie mit jedem anderen Buch, das sie wählt). |
| **Compare** | Übernimmt nach einer [Durchsicht](#comparing-and-merging) die Änderungen einer anderen Sprache in die ausgewählte. |
| **Export**, **Import** | Eine Sprache als Dokument (JSON): die Regeln und das Lexikon, ohne die Verknüpfungen zu Büchern. Importieren Sie eine Sprache, deren Namen Sie schon haben, werden Ihnen die Durchsicht der Unterschiede oder eine neue Sprache angeboten. |
| **Delete** | Nach einer Rückfrage. |

Oben stehen **Modell und Protokoll des Designers**. Unter der Liste finden Sie die Einstellungen, die Bücher und Ordner von Ihnen **erben**: die Sprache, ob ein Teil von selbst übersetzt wird,
sowie Modell und Protokoll der Übersetzung. Ein Buch oder Ordner kann eigene festlegen, siehe [Die Sprache eines Buches
wählen](#choosing-the-language-of-a-book). Mit **Save** auf der Seite Settings behalten Sie Ihre Änderungen (die Wörter, die eine Übersetzung inzwischen hinzugefügt hat,
gehen nicht verloren: Eine Sprache, die Sie nicht angerührt haben, wird beim Speichern der Seite neu eingelesen).

<a id="the-editor"></a>

### Der Editor

Der Editor ist ein Fenster mit fünf Tabs. Er arbeitet bis zum **Save** auf einer Kopie und lässt sich in der Größe ändern, verschieben und maximieren.

| Tab | |
|---|---|
| **Overview** | Der Name, eine Beschreibung für Sie, die Option **A hyphen is a part of a word** (aus: `thal-orun` und `thalorun` sind dasselbe Wort; an: Der Bindestrich gehört zur Wortform) sowie das **example book** und das **example lorebook**, die der Designer liest. |
| **Rules** | Die Regeln in **Abschnitten** (Laute und Schreibung, Grammatik, Wortbildung ...). Jeder Abschnitt gibt an, **wer ihn liest**: *the translator* (wird mit jeder Anfrage gesendet), *only the designer* (die Geschichte der Sprache, Notizen zum Bilden von Wörtern) oder *nobody* (Ihre eigenen Notizen). Das Plugin wertet die Regeln nicht aus: Sie sind Text für das Modell. |
| **Categories** | Gruppen von Wörtern (*Menschen und Gesellschaft*, *Natur*, *Partikeln* ...). Das Lexikon wird unter diesen Überschriften angezeigt und an das Modell gesendet. Eine Kategorie mit der Eigenschaft **always sent** (Partikeln, Pronomen, Zahlen) geht in jede Anfrage ein, selbst wenn das Lexikon zu groß ist, um es vollständig zu senden. |
| **Registers** | Die Sprechstile (*förmlich*, *sanft*, *vulgär*, *archaisch* ...) mit einer Notiz. Ein Begriff kann für jedes Register eine eigene Form haben; das Modell wählt danach, wer mit wem spricht. |
| **Lexicon** | Die Wörter, siehe unten. |

![Die Regeln einer Sprache](../../images/plugin-conlang-rules.png)

<a id="the-lexicon"></a>

### Das Lexikon

![Das Lexikon einer Sprache](../../images/plugin-conlang-lexicon.png)

Die Tabelle bietet eine **Suche** (nach Wort oder Bedeutung), Filter nach **Kategorie** und **Status** und die Aktionen **Add**, **Edit**, **Accept**,
**Lock**, **Retire**, **Delete** und **Accept all new**. Ein Wort hat:

- die **Form** (so, wie die Geschichte es schreibt), wahlweise die Form in einer **Schrift**, eine **Kategorie** und eine **Art** (Wurzel, Zusammensetzung, Partikel,
  Name, Zahl, Wendung);
- eine oder mehrere **Bedeutungen** (ein Homophon hat mehrere, jede mit Wortart und Notiz) und die **anderen Formen des Begriffs**
  (das förmliche, sanfte und vulgäre Wort für dieselbe Sache, gemeinsam angezeigt und gesendet);
- die **Begründung**: warum das Modell das Wort gewählt hat (die Regel oder die Wurzeln). Sie lesen sie, um das Wort zu beurteilen, und sie fließt in spätere Anfragen ein,
  damit die nächste Erfindung derselben Logik folgt;
- eine **Herkunft**: von Ihnen oder vom Modell (mit dem Teil, für den es erfunden wurde, dem Modell und dem Zeitpunkt). Ein Wort des Modells, das Sie bearbeiten, wird zu Ihrem;
- einen **Status**: **New** (das Modell hat es gebildet und Sie haben es noch nicht angesehen), **Accepted**, **Locked** (das Modell darf es verwenden, aber nie neu definieren) oder **Retired**
  (bleibt erhalten, wird dem Modell aber nicht angeboten: für ein Wort, das ersetzt wurde).

Ein Wort, das das Modell braucht, das dem Lexikon aber fehlt, wird **nie verworfen, nur weil es neu ist**: Es wird sofort hinzugefügt, sodass der nächste Teil dasselbe auf dieselbe
Weise sagt, und wartet als *New* (ein geöffneter Tab *Words* des Buches zeigt es sofort an). Eine Übersetzung, die Wörter verwendet, die nicht im Lexikon stehen und die das Modell **nicht** gemeldet hat, wird markiert, weil
niemand wissen kann, ob das Wort ein Fehler ist.

<a id="names-for-the-name-generator"></a>

### Namen für den Namensgenerator

Der Tab **Names** des Editors stellt die Sprache dem [Namensgenerator](name-generator.md) zur Verfügung: Die Namen, die er liefert, klingen wie die Sprache. Fügen Sie eine **Namenskategorie** hinzu
(zum Beispiel *Orte* oder *Personen*) und haken Sie dann die Wörter des Lexikons an, aus denen sie besteht. Die **Suche** und der **Kategoriefilter** grenzen die Liste ein, **Check all shown** und **Uncheck all shown**
wirken auf die angezeigten Wörter, und **Preview names** erzeugt 20 Namen aus den gerade angehakten Wörtern, noch bevor Sie etwas speichern. Der Namensgenerator trainiert eine Markow-Kette mit den angehakten
Wörtern, daher braucht eine Kategorie einige Wörter (ein Dutzend oder mehr ergibt bessere Namen).

Gespeichert wird nur Ihre Auswahl, nicht die Wörter selbst: Ein Wort, das Sie ändern, wird in seinem aktuellen Stand gelesen, und eines, das Sie löschen oder ausmustern, wird beim Erzeugen der Namen ausgelassen. Nachdem Sie die Einstellungen gespeichert haben, wird die
Kategorie im Namensgenerator (im Dialog **Tools** des Lore-Generators und der Handlungsbogen-Gliederung, beim Befehl `generate-names`, im Lauf eines Agenten) als *Conlang - Sprache - Kategorie* angeboten.
Sie gehört nur Ihnen: Ein anderer Benutzer der Installation sieht nur seine eigenen Kategorien.

![Der Tab Names: eine Namenskategorie, die Wörter, aus denen sie besteht, und zwanzig Namen daraus](../../images/plugin-conlang-names.png)

<a id="the-designer"></a>

### Der Designer

Das Menü **Design with AI** des Editors bittet das Modell um Hilfe, immer mit der Sprache, **wie sie ist** (ihre Regeln, Register, Kategorien, ihr Lexikon und das Beispiel-Lorebook), und
immer als **Vorschlag**: Nichts wird geschrieben, bevor Sie es durchgesehen haben.

![Das Menü des Designers](../../images/plugin-conlang-designer-menu.png)

| Aktion | |
|---|---|
| **Generate words...** | Wörter für eine Kategorie, in gewünschter Anzahl, mit einer Notiz („die Küche eines Belagerungslagers“). |
| **Add a section with AI...** | Ein neuer Abschnitt der Regeln für das, was ihnen fehlt (Zahlen, Farben, Höflichkeit), samt den Wörtern, die er braucht. |
| **Rewrite a section...** | Das Modell schreibt einen Abschnitt nach Ihren Wünschen um. Es gibt den **ganzen Abschnitt** zurück, sodass ein sehr langer Abschnitt langsam und teuer ist: Halten Sie die Abschnitte kurz, mit jeweils einem Thema. |
| **Review the language** | Eine Liste von Widersprüchen, Lücken und Wörtern, die gegen das Lautsystem verstoßen, jeweils mit Abschnitt und Korrekturvorschlag. Es wird nichts geändert. |
| **Ask the designer...** | Ein Gespräch; eine Antwort mit Wörtern oder Abschnitten kann als Änderungen durchgesehen werden. |

**Design a language** im Bereich ist ein Assistent in sieben Schritten (der Auftrag, die Laute, die Schrift, die Grammatik, die Wortbildung, die ersten Wörter nach Kategorien und ein Test mit
Sätzen). Jeder Schritt ist ein Abschnitt, den das Modell vorschlägt und den Sie bearbeiten, mit einer Notiz verfeinern und annehmen; die Sprache existiert bis zum **Finish** nur in diesem Fenster.

![Der Assistent, der eine Sprache entwirft](../../images/plugin-conlang-wizard.png)

<a id="comparing-and-merging"></a>

### Vergleichen und Zusammenführen

**Compare** (ebenso der Import einer Sprache, die Sie schon haben) öffnet ein Fenster mit den Unterschieden zwischen zwei Sprachen, jeder als Zeile mit einem Kontrollkästchen: was
bei den Feldern der Sprache, den Regeln, Kategorien, Registern, Wörtern und Namenskategorien hinzugefügt, geändert, gelöscht oder verschoben wurde. Eine Änderung, die beide Seiten unterschiedlich vorgenommen haben, ist ein **Konflikt**:
Ihr Wert bleibt erhalten, bis Sie den der anderen Seite wählen oder einen eigenen schreiben. Was Sie auswählen, wird in die Sprache auf dem Bildschirm übernommen und gespeichert, wenn Sie die Seite Settings speichern. Dasselbe
Fenster zeigt, was der Designer vorschlägt.

![Die Durchsicht der Unterschiede zwischen zwei Sprachen](../../images/plugin-conlang-review.png)
<a id="choosing-the-language-of-a-book"></a>

## Die Sprache eines Buches wählen

Der Tab **Prompts** im Buchfenster enthält unter *Extension Settings* die Felder der Erweiterung; das Ordnerfenster hat dieselben. Leer bedeutet *erben*: zuerst vom übergeordneten Ordner, dann aus den Einstellungen Ihres Benutzerkontos.

![Die Felder eines Buches](../../images/plugin-conlang-book.png)

| Feld | |
|---|---|
| **Language of the speech** | Die Sprache, in die das Buch übersetzt wird. Leer: Das Buch wird nicht übersetzt. |
| **Translate a new part by itself** | Ein Teil wird übersetzt, sobald er endgültig ist: nach einer Generierung, nach der automatischen Annotation und Überarbeitung, falls das Buch diese nutzt, als ein Schritt dessen, [was auf den Teil folgt](../books/story-editor.md#what-follows-a-generated-part) (das Panel der Läufe zeigt ihn an, sein **Stop** hält ihn an). |
| **Model of the translation**, **Protocol of the translation** | Leer: Modell und Protokoll des Buches, sonst Ihre Standardwerte. |
| **Readers of the published book see** | Was der [Viewer](#the-viewer) anzeigt. |

<a id="the-conlang-tab-of-the-book"></a>

## Der Tab Conlang des Buches

Das Story-Fenster hat einen Tab **Conlang** (im selben Dock wie die Kapitel und das Lorebook; ziehen Sie ihn, wohin Sie möchten) für die Sprache *dieses* Buches. Er hat selbst vier Tabs, und **Refresh** liest die Sprache neu ein, nachdem Sie sie im Fenster des Buches geändert haben. Ein Buch mit [mehr als einer Sprache](#more-than-one-language-in-a-book) hat neben **Refresh** ein Feld, mit dem Sie wählen, auf welche davon sich die Tabs *Words*, *Speakers* und *Quick translate* beziehen.

### Words

Das Lexikon der Sprache des Buches, mit der Suche, den Filtern und den Aktionen des [Editors](#the-lexicon): Schlagen Sie beim Schreiben ein Wort nach, bearbeiten Sie es, übernehmen Sie die Wörter, die das Modell erfunden hat, sperren Sie eines oder mustern Sie es aus. Die Änderung wird sofort in Ihrer Bibliothek gespeichert (die Wörter, die eine Übersetzung in der Zwischenzeit hinzugefügt hat, gehen nicht verloren).

### Speakers

Wer die Sprache **in diesem Buch** spricht. Die Sprecher gehören zum Buch, nicht zur Sprache: Dieselbe Sprache wird in einer anderen Geschichte von anderen Menschen gesprochen, deshalb enthält eine Sprache, die Sie duplizieren, exportieren oder vergleichen, keine Figuren.

Standardmäßig **spricht jeder die Sprache, außer den aufgelisteten Figuren** (oder umgekehrt nur die aufgelisteten). Das ist nur die Vorgabe: Der Text hat Vorrang („sagte sie in der Gemeinsprache“, „die Wache verstand kein Wort“), und das Modell entscheidet bei jeder wörtlichen Rede. Zu jeder Figur können Sie das **Geschlecht** vermerken (eine Sprache, die das Geschlecht markiert, trifft es falsch, wenn im Teil nur „ihr“ steht) und die **Stimme** („förmlich, knapp, derb“), die das Modell den Sprachregistern der Sprache zuordnet. Änderungen werden sofort im Buch gespeichert.

Jede Figur kann außerdem eine Stufe des **Verstehens** haben: *understands nothing*, *knows a few words*, *follows most of it* oder *follows everything*. Lassen Sie das Feld leer (oder wählen Sie *follows everything*), wird den Modellen nichts mitgeteilt. Nutzen Sie es für die Leute, die die Sprache hören, ohne sie zu sprechen: *Tomáš: understands nothing*, *Andere Dorfbewohner: follows most of it* (der Name ist nur Text, also funktioniert auch eine Gruppe). Die Stufen sind **für das ganze Buch fest** und werden den Modellen als Information übergeben; was eine Figur daraus macht, bleibt dem Modell überlassen, und in den Anweisungen können Sie immer mehr sagen („Tomáš versteht nicht, was sie sagen“).
Sie erreichen die Modelle auf zwei Wegen: Das **Story-Modell** erhält eine kurze Nachricht mit den Stufen (in den Prompt eingefügt wie die Author's Note; das Kontrollkästchen über der Liste schaltet sie ab, und die Zahl gibt an, wie viele Nachrichten vom Ende entfernt sie eingefügt wird), und das Modell, das **einen Teil prüft** (*Annotate with AI*), erhält sie als Abschnitt der Fakten, sodass es eine Figur markieren kann, die auf Wörter reagiert, denen sie nicht folgen kann. Wenn Sie den Text lieber selbst platzieren möchten, schalten Sie das Einfügen ab und verwenden Sie das [Makro](../templates/macros.md#commands) {%{`{{command::conlang-understanding}}`}%} in einer Vorlage; es nimmt optional eine Liste der Figuren an, die behalten werden sollen.

![Der Tab Conlang: die Sprecher und zwei Figuren, die der Sprache nicht folgen](../../images/plugin-conlang-tab.png)

### Languages

Die weiteren Sprachen des Buches, neben derjenigen, die sein Feld **Language of the speech** nennt: siehe [Mehr als eine Sprache in einem Buch](#more-than-one-language-in-a-book).

### Quick translate

Schreiben Sie einen Text auf Englisch (eine Wendung, einen Namen, eine Zeile, die Sie noch nicht geschrieben haben), geben Sie optional an, wer ihn zu wem sagt, und drücken Sie **Translate**: Das Modell übersetzt ihn in die Sprache des Buches, mit den Regeln, den Sprachregistern und dem Lexikon sowie den Notizen zu den im Text genannten Figuren. In die Geschichte wird nichts geschrieben. Das Ergebnis besteht aus der Übersetzung, einer Anmerkung zu den getroffenen Entscheidungen und den **Wörtern, die die Übersetzung benötigte** und die im Lexikon fehlten, jeweils mit Bedeutung und Begründung; wählen Sie die gewünschten aus und klicken Sie auf **Import the selected words**:
Sie kommen als *new* ins Lexikon, genau wie die Wörter eines übersetzten Teils. Wörter in der Übersetzung, die weder im Lexikon stehen noch gemeldet wurden, werden als Warnung aufgelistet.

<a id="more-than-one-language-in-a-book"></a>

## Mehr als eine Sprache in einem Buch

Ein Epos kann eine Zunge für die Elfen haben, eine andere für die Zwerge und eine dritte für die Orks. Ein Buch nennt **zuerst eine Sprache** (das Feld oben, das auch von einem Ordner oder Ihren Einstellungen vorgegeben werden kann), und der Tab **Languages** im Tab **Conlang** fügt nacheinander **weitere Sprachen** aus Ihrer Bibliothek hinzu und entfernt sie auch wieder.

- **Jede Sprache hat ihre eigenen Sprecher.** Der Tab *Speakers* bezieht sich auf die Sprache, die das Feld oben auswählt. Die erste Sprache wird wie bisher von allen gesprochen, außer von den Figuren, die Sie auflisten;
  **eine hinzugefügte Sprache beginnt als „nur die aufgelisteten Figuren sprechen sie“, ohne dass jemand aufgelistet ist**, sodass für sie nichts angefragt wird, bis Sie auflisten, wer sie spricht. Führen Sie eine Figur als Ausnahme der ersten Sprache auf, wenn eine andere Sprache die ihre ist, sonst wird die erste Sprache auch für ihre Rede angefragt (eine Rede, die zwei Sprachen beanspruchen, bleibt bei derjenigen, die zuerst angefragt wird). Eine Figur kann mehr als eine Sprache sprechen
  (listen Sie sie bei beiden auf; der Text des Teils sagt dem Modell, in welcher eine Rede gehalten ist).
- **Eine Anfrage für jede Sprache.** Eine Anfrage enthält nur die Regeln und das Lexikon einer Sprache und nur die Reden ihrer Sprecher; ein Teil mit Reden in zwei Sprachen braucht zwei Anfragen, eine nach der anderen. Die zweite liest den Teil mit dem Englisch der Reden aus der ersten und lässt diese Reden übersetzt. Ein Teil, dessen Erzählperspektive und anwesende Figuren alle nicht zu den Sprechern einer Sprache gehören, wird für diese Sprache nicht angefragt (ein Teil, der keine Figur nennt, wird für jede Sprache angefragt, die Sprecher hat).
- **Eine Passage kennt ihre Sprache.** Das Popover, der Export und der Viewer funktionieren wie bisher; **Translate dialogs (constructed language)** erneut für eine Sprache lässt die Reden der anderen unberührt, und **Put the English back**
  kann für eine Sprache oder für alle gelten.
- **Die Menüs fragen, welche Sprache**, wenn das Buch mehr als eine hat: das Menü eines Teils (*Translate dialogs (constructed language)*: eine der Sprachen oder *All languages*) und der Rechtsklick auf einen markierten Satz (eine Sprache).
  **Translate parts (constructed language)** hat ein Feld *Language* (standardmäßig alle Sprachen); *the parts that are not translated* bedeutet „in dieser Sprache nicht übersetzt“.
- **Der automatische Lauf** übersetzt einen neuen Teil in jede Sprache, deren Sprecher darin vorkommen können.
<a id="translating"></a>

## Übersetzen

- **Von Hand:** Das Menü eines Teils hat das Untermenü **Translate** (der Rechtsklick auf den Text hat ebenfalls eines), und darin **Translate dialogs (constructed language)** (diese Einträge und **Translate parts** werden nur in einem Buch angezeigt, das eine Sprache dieses Plugins hat). Ein bereits übersetzter Teil wird erneut **aus seinem Englisch** übersetzt. So übersetzen Sie also auch einen
  Teil neu, nachdem sich die Regeln oder das Lexikon geändert haben. Ein Buch mit mehr als einer Sprache fragt zuerst, [welche](#more-than-one-language-in-a-book).
- **Von selbst:** Mit **Translate a new part by itself** wird ein generierter Teil übersetzt, sobald er endgültig ist. Ein *regenerate* eines Teils gibt ihm neues Englisch und entfernt die alte Übersetzung.
- **Dialogstellen, die das Modell übersehen hat:** Eine Übersetzung lässt manchmal eine Dialogstelle auf Englisch stehen. **Translate → Translate missing dialogs (constructed language)** im Menü eines Teils übersetzt nur die Dialogstellen, die noch auf Englisch sind, und lässt die übersetzten, wie sie sind; ist Text markiert, erledigt der Rechtsklick **Translate → Translate missing dialogs in selection (constructed language)** dasselbe für die Dialogstellen, die die Markierung berührt. Das Modell erhält den Teil so, wie er ist, mit den übersetzten Dialogstellen darin, und wird nur um die Dialogstellen gebeten, die noch auf Englisch sind. Der Durchlauf ist daher günstiger als eine Übersetzung des ganzen Teils. Geschrieben wird ausschließlich wörtliche Rede, auf diesem Weg lässt sich also kein Satz übersetzen, den das Modell nicht als wörtliche Rede ansieht: Verwenden Sie dafür *Translate selected text*.
- **Ein Satz, den Sie geschrieben haben:** Markieren Sie ihn im Text eines Teils, klicken Sie mit der rechten Maustaste und wählen Sie **Translate → Translate selected text (constructed language)**. Das Modell übersetzt den markierten Text
  (Leerzeichen und ein Paar Anführungszeichen darum werden weggelassen) mit der Sprache, den Notizen zu den Figuren und der Geschichte ringsum; der Text wird durch die Übersetzung ersetzt, und
  das Englisch wird als Quelle der Dialogstelle aufbewahrt, sodass ein Klick darauf das Englisch zeigt wie bei jeder übersetzten Dialogstelle. Die Wörter, die das Modell erfinden musste, werden dem Lexikon als
  *new* hinzugefügt, wie bei einem übersetzten Teil. Eine Markierung, die eine übersetzte Dialogstelle enthält, wird abgelehnt (stellen Sie zuerst das Englisch wieder her), ebenso eine Markierung in einem Teil, der sich in der Zwischenzeit geändert hat.
- **Ein Bereich:** **Translate parts (constructed language)** im Werkzeugmenü der Geschichte öffnet ein Fenster, das neben der Geschichte offen bleibt.

  ![Teile übersetzen](../../images/plugin-conlang-range.png)

  Wählen Sie **From part** und **To part** (Teile mit Text, ab 1 gezählt wie im Export) und was geschehen soll: *Translate the parts that are not translated*, *Translate the translated
  parts again* (nachdem sich die Regeln oder das Lexikon geändert haben) oder, nach einer Rückfrage, *Put the English back*. Das Fenster gibt an, wie viele Teile der Bereich enthält und auf wie viele sich die Auswahl
  auswirkt, zeigt *Part n of m* und einen **Stop**, der nach dem Teil wirksam wird, der gerade bearbeitet wird (eine bereits begonnene Anfrage an das Modell lässt sich nicht zurücknehmen). Ein Teil, der fehlschlägt, wird
  gezählt, und der Durchlauf geht weiter; fehlt die Sprache oder das Modell, endet er. Die Geschichte wird neu gezeichnet, wenn der Durchlauf vorbei ist. Ein Teil, den Sie währenddessen bearbeiten, lässt nur diesen einen Teil fehlschlagen, nicht den ganzen Durchlauf.

Eine Übersetzung wird wie jede Änderung am Text gespeichert: Der Verlauf des Teils erhält eine Version, der Teil wird **nicht als bearbeitet markiert**, und das Englisch bleibt erhalten. **Eine Dialogstelle, die Sie von Hand geändert haben,
bleibt, wie sie ist**, wenn der Teil erneut übersetzt oder auf Englisch zurückgesetzt wird, denn sie enthält Ihre Worte.

!!!
Eine Übersetzung dauert so lange, wie das Modell für den Teil braucht: Minuten bei einem lokalen Modell, das nachdenkt. Die Erweiterung bittet das Modell nachzudenken (die Übersetzung von Genus, Numerus und
Sprachregister wird dadurch viel besser), geben Sie dem Modell daher ein großzügiges Ausgabelimit.
!!!

<a id="what-the-reader-sees"></a>

## Was die Leser sehen

<a id="in-the-story"></a>

### In der Geschichte

Eine übersetzte Dialogstelle hat eine **gepunktete Linie**. Ein Klick darauf zeigt das Englisch in einem Popover: wer es gesagt hat, und *(not understood by the listener)*, wenn die zuhörende Person die
Sprache nicht versteht; ein roter Hinweis besagt, dass Sie den Conlang-Text nach der Übersetzung bearbeitet haben, sodass das Englisch möglicherweise nicht mehr dem entspricht, was dort jetzt steht.

**Edit the source** (eine Schaltfläche im Popover, nur in Ihren eigenen Ansichten; die Leser eines veröffentlichten Buches haben sie nicht) öffnet ein kleines Fenster mit der Übersetzung, wie sie in der Geschichte steht, und dem Englisch,
das die Modelle lesen. Verwenden Sie es, wenn ein Muttersprachler die Übersetzung von Hand korrigiert hat und das Englisch nun etwas anderes sagt, oder wenn das Modell das Englisch falsch verstanden hat. Beim Speichern erhält die Dialogstelle ihr neues
Englisch, die Übersetzung in ihrem jetzigen Stand gilt als diejenige, zu der das Englisch gehört (der rote Hinweis verschwindet), und von da an lesen die Modelle an ihrer Stelle das neue Englisch. Der Text des Teils wird nicht
geändert, und ein erneutes *Translate dialogs (constructed language)* ersetzt beides. `conlang-edit-source` erledigt dasselbe von der Befehlszeile aus.

![Das Fenster zum Bearbeiten der Quelle einer Dialogstelle](../../images/plugin-conlang-source.png)

**Search and replace in the sources** (die Schaltfläche mit den Pfeilen oben im Tab Conlang) öffnet das Fenster „Suchen und Ersetzen“ der Anwendung für die englischen Quellen der übersetzten Dialogstellen des
aktiven Zweigs (reiner Text oder ein regulärer Ausdruck, mit oder ohne Beachtung der Groß- und Kleinschreibung; die Tabelle führt die Dialogstellen mit einem Treffer nach Teil und Nummer der Dialogstelle auf). Verwenden Sie es für einen Namen, der im Englischen auf zwei Arten geschrieben wurde.
Nur die Quellen ändern sich; um die Wörter der Übersetzung selbst zu ändern, verwenden Sie das Suchen und Ersetzen des Buches. Eine Dialogstelle, deren Quelle nach der Suche geändert wurde, bleibt, wie sie ist, und wird gezählt.

![Suchen und Ersetzen in den englischen Quellen der Dialogstellen](../../images/plugin-conlang-search-replace.png)

![Das Englisch hinter einer übersetzten Dialogstelle](../../images/plugin-conlang-story.png)

<a id="the-viewer"></a>

### Der Viewer

Der Viewer eines [veröffentlichten Buches](../books/publishing.md) zeigt die übersetzte Dialogstelle so, wie das Buch es verlangt, über das Feld **Readers of the published book see** (eine Einstellung des Buches oder seiner Ordner; Ihre eigenen Standardwerte entscheiden nie
darüber, was ein Leser sieht):

| | |
|---|---|
| **The conlang, the English on a click** | Die Voreinstellung. Ein Klick (ein Antippen auf dem Smartphone) öffnet das Popover mit dem Englisch. |
| **The conlang only** | Das Englisch wird nie an den Browser des Lesers gesendet. |
| **The English only** | Das Buch, als wäre es nie übersetzt worden. |

Im Klick-Modus enthält die Seite nur die Conlang; das Englisch einer Dialogstelle wird vom Server abgerufen, wenn der Leser sie anklickt.

![Das Englisch hinter einer übersetzten Dialogstelle, im Viewer](../../images/plugin-conlang-viewer.png)

<a id="exporting"></a>

## Exportieren

Wenn das Buch übersetzte wörtliche Rede enthält, hat der [Export](../books/export.md)-Dialog das Feld **Translated speech**:

![Der Exportdialog](../../images/plugin-conlang-export.png)

| | |
|---|---|
| **The conlang, as it is** | Die Voreinstellung: der Text, wie er gespeichert ist. |
| **The English only** | Die Dialogstelle wird durch ihr Englisch ersetzt. |
| **The conlang, the English in footnotes** | Jede übersetzte Dialogstelle erhält eine Fußnote mit dem Englisch (und dem Sprecher). |
| **The English, the conlang in footnotes** | Umgekehrt. |

Die Fußnoten sind die [Fußnoten des Exports](../books/export.md#footnotes): verlinkte Anmerkungen in HTML und EPUB, Endnoten nach jedem Teil im reinen Text, echte Fußnoten am Seitenende in Word und PDF. Eine Dialogstelle, die Sie nach der Übersetzung bearbeitet haben,
bleibt, wie sie ist, und hat keine Fußnote. Der gespeicherte Text des Buches wird durch einen Export nie geändert.
<a id="commands"></a>

## Befehle

Alles, was die Bildschirme tun, gibt es auch als Befehl, für die [Kommandozeile](../commands/index.md) und für [Agenten](../agents.md): Ein Agent kann eine Sprache erschaffen, sie ausbauen, ein Buch übersetzen und das Ergebnis prüfen, ohne
dass ein Mensch an den Dialogen sitzt. Eine Sprache wird über ihren **Namen** (Groß- und Kleinschreibung spielt keine Rolle) oder ihre ID angesprochen; ein Regelabschnitt über seinen Titel oder seine Nummer in `conlang-list-rules`; eine Kategorie über ihren Namen oder ihre Nummer; ein Wort über seine
Form (die ID aus `conlang-list-words` nur, um gleichlautende Wörter auseinanderzuhalten); ein Teil wie in den anderen Befehlen der Anwendung über sein Handle oder seine Position im aktiven Zweig (der erste Teil ist 1). Die Kommandozeile erwartet jedes
Argument eines Befehls; ein Agent darf die optionalen weglassen.

| Befehl | |
|---|---|
| `conlang-list`, `conlang-get`, `conlang-create`, `conlang-duplicate`, `conlang-update`, `conlang-delete`, `conlang-export`, `conlang-import`, `conlang-set-references` | Die Bibliothek. `conlang-delete` fragt nach und steht einem Agenten nicht zur Verfügung. |
| `conlang-list-name-categories`, `conlang-add-name-category`, `conlang-update-name-category`, `conlang-delete-name-category`, `conlang-preview-names` | Die Namenskategorien für den [Name generator](name-generator.md) (der Tab **Names**). Beim Hinzufügen und Aktualisieren gibst du die Wörter des Lexikons an (mit `;` dazwischen) oder eine ganze Kategorie des Lexikons; das Löschen fragt beim Benutzer nach; die Vorschau benötigt den Name generator. Die eigenen Befehle des Generators, `list-name-categories` und `generate-names`, listen die Namen auf und erzeugen sie. |
| `conlang-set-book-language` | Die Sprache des geöffneten Buchs (das Feld **Language of the speech** in dessen *Extension Settings*). |
| `conlang-add-book-language`, `conlang-remove-book-language` | Die weiteren Sprachen des geöffneten Buchs. Das Entfernen fragt beim Benutzer nach und steht einem Agenten nicht zur Verfügung. |
| `conlang-list-rules`, `conlang-get-rules`, `conlang-add-rules`, `conlang-update-rules`, `conlang-delete-rules`, `conlang-move-rules` | Die Abschnitte der Regeln. |
| `conlang-list-categories`, `conlang-add-category`, `conlang-update-category`, `conlang-move-category`, `conlang-delete-category` | Die Kategorien der Wörter. |
| `conlang-list-registers`, `conlang-add-register`, `conlang-update-register`, `conlang-delete-register` | Die Sprachregister. |
| `conlang-list-words` | Das Lexikon, seitenweise, mit Filtern: Kategorie, Status (*new*, accepted, locked, retired) und ein Text. |
| `conlang-get-word`, `conlang-add-word`, `conlang-update-word`, `conlang-delete-word` | Ein Wort. Ein Wort, das ein Agent hinzufügt oder ändert, gilt als Wort des Modells und ist **new**; ein gesperrtes Wort kann weder geändert noch gelöscht werden. |
| `conlang-lock-word`, `conlang-unlock-word`, `conlang-retire-word`, `conlang-restore-word`, `conlang-accept-words` | Der Status der Wörter. |
| `conlang-check-lexicon` | Doppelte Bedeutungen, Wörter ohne Kategorie, Zusammensetzungen mit Bestandteilen, die nicht im Lexikon stehen, und die gleichlautenden Wörter (zur Information). Ohne Modell. |
| `conlang-status` | Die Sprache des Buchs und welche Teile übersetzt sind. |
| `conlang-translate-part`, `conlang-translate-range`, `conlang-translate-sentence`, `conlang-translate-text`, `conlang-revert-to-source` | Übersetzen: ein Teil (`missingOnly` übersetzt nur die wörtliche Rede, die noch auf Englisch ist, `within` zitiert eine Passage, um dies darauf zu beschränken), ein Bereich (`mode` *new* oder *again*), ein einzelner Satz eines Teils, ein Text, der nur zurückgegeben wird, und das Englische zurück. Ein Bereich fragt bei *again* beim Benutzer nach; ebenso das Zurücksetzen auf Englisch. Mit dem optionalen `language` beziehen sie sich auf eine bestimmte Sprache des Buchs (standardmäßig auf alle, bei einem Satz oder einem Text auf die erste). |
| `conlang-edit-source` | Legt die englische Vorlage einer übersetzten wörtlichen Rede fest (`part`, `speech` in der Nummerierung von `conlang-list-passages`, `source`); die Übersetzung in ihrem jetzigen Stand gilt als die zugehörige. Ersetzt die alte Vorlage. |
| `conlang-check-translation`, `conlang-get-source`, `conlang-list-passages` | Lesen: die Wörter einer übersetzten wörtlichen Rede, die nicht im Lexikon stehen, der Text eines Teils, wie ihn die Modelle lesen (das Englische), und die übersetzte wörtliche Rede eines Teils mit ihrem Englisch. |
| `conlang-speakers`, `conlang-set-speakers-mode`, `conlang-set-speaker`, `conlang-remove-speaker` | Wer die Sprache im geöffneten Buch spricht (`language` nennt eine der Sprachen des Buchs, standardmäßig die erste); `conlang-set-speaker` legt außerdem die Stufe von `understands` fest. |
| `conlang-set-understanding-prompt` | Ob die Verständnisstufen von selbst in den Prompt der Geschichte eingefügt werden, und wie viele Nachrichten vom Ende entfernt. |
| `conlang-design-words`, `conlang-design-rules`, `conlang-rewrite-rules`, `conlang-design-stage`, `conlang-ask-designer`, `conlang-try-sentences` | Der Designer. Mit `ask true` gibt ein Befehl den Vorschlag als nummerierte Liste von Änderungen zurück und hält ihn bereit; geändert wird nichts. |
| `conlang-review` | Die Prüfung der Sprache durch den Designer: nur Befunde. |
| `conlang-apply-changes` | Wendet die bereitgehaltenen Änderungen an, alle oder die angegebenen Nummern (dasselbe wie **Apply** in der Prüfung). |
| `conlang-pending-changes`, `conlang-take-pending-changes`, `conlang-discard-pending-changes` | Was ein Agentenlauf im Buch hinterlassen hat, siehe [unten](#agent-runs). |
| `conlang-understanding` | Wer welche Sprache nicht versteht, als Text, für das Makro {%{`{{command::conlang-understanding::<characters>}}`}%} (die Figuren sind optional). |
| `conlang-lexicon`, `conlang-rules` | Das Lexikon und die Regeln, die eine Übersetzungsanfrage mitschickt, als Text, für die [Makros](../templates/macros.md#commands) {%{`{{command::conlang-lexicon::<language>}}`}%} und {%{`{{command::conlang-rules::<language>}}`}%}. |

<a id="agent-runs"></a>

### Agentenläufe

Ein Agent arbeitet an einer **Kopie des Buchs**, und die Sprachen sind nicht Teil des Buchs. Ein Agent kann deine Bibliothek also nicht hinter deinem Rücken verändern. Wenn ein Lauf eine Sprache zum ersten Mal **ändert** (ein Wort, eine Regel oder die Wörter,
die eine Übersetzung erfindet), wird diese Sprache in die Kopie des Buchs übernommen, zusammen mit der Version, von der sie kopiert wurde; von da an liest und schreibt der Lauf seine eigene Kopie. Ein Lauf, der nur liest oder nur mit den
vorhandenen Wörtern übersetzt, kopiert nie etwas. Die Kopie geht überallhin, wohin auch die Kopie des Buchs geht: in die Checkpoints und deren Wiederherstellung, in die Prüfung des Laufs und in dessen Löschung.

Wenn du das Ergebnis des Laufs **anwendest**, landet die Sprache im Buch, **nicht in deiner Bibliothek**. Der Tab **Conlang** des Buchs zeigt dann *An agent run changed the language ...* mit **Review** und **Drop**.
Review vergleicht drei Versionen: die Sprache zu dem Zeitpunkt, als der Lauf sie kopiert hat, die Version des Laufs und deine Bibliothek im jetzigen Stand. Was du inzwischen in der Bibliothek geändert hast, bleibt also erhalten, und was ihr beide geändert habt, ist ein Konflikt, über den du
entscheidest. Dasselbe geht mit Befehlen: `conlang-pending-changes` listet die Änderungen als Nummern auf, und `conlang-take-pending-changes` übernimmt sie (es fragt bei dir nach). Eine Sprache, die der Lauf neu erstellt hat, wird nach deiner Bestätigung vollständig hinzugefügt.

Der Lauf liest aus der Bibliothek, bis er eine Sprache zum ersten Mal ändert, und danach aus seiner eigenen Kopie: Was du an einer Sprache änderst, während der Lauf arbeitet, sieht der Lauf nicht, es geht aber auch nicht verloren.

<a id="limits"></a>

## Grenzen

- **Die Qualität ist die des Modells.** Die Erweiterung prüft, was sie kostenlos prüfen kann (dass die zitierte wörtliche Rede im Teil vorkommt, die Sprache, die Wörter anhand des Lexikons und seiner Regeln für
  Zusammensetzungen und Affixe), und meldet den Rest; deine Grammatik prüft sie nicht. Probiere eine Sprache vor einem langen Lauf an ein paar Teilen aus und nutze **Review the language** des Designers, wenn sich ein Fehler wiederholt.
- **Eine Sprache wird von den Büchern geteilt, die sie verwenden.** Ein Wort, das du änderst, oder ein Wort, das eine Übersetzung hinzufügt, ändert sie für jedes Buch der Reihe. Das ist so gewollt (eine Welt), und
  mit **Duplicate** hältst du eine Sprache getrennt.
- **Die Sprachänderungen eines Agenten warten im Buch.** Du übernimmst sie in die Bibliothek, nachdem der Lauf angewendet wurde; eine Sprache wird nicht gesperrt, während ein Lauf arbeitet.
- **Befehle ersetzen kein Wort in der Geschichte**, und eine erneute Übersetzung kann die Übersetzungen nicht behalten, deren Englisch sich nicht geändert hat (jeder Teil des Bereichs wird neu angefragt).
- **Auf einem Smartphone** gibt es das Panel, den Editor, die Prüfung und den Assistenten, aber die Tabelle des Lexikons scrollt seitwärts; das Antippen einer wörtlichen Rede im Viewer funktioniert; die Seite der Geschichte (das Menü eines Teils, das Bereichsfenster, der Klick in der Geschichte) wurde dort nicht ausprobiert.
