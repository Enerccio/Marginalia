---
label: Einträge & Aktivierung
order: 90
---

# Einträge & Aktivierung

<a id="the-entry-list"></a>

## Die Eintragsliste

Jede Zeile des Lorebook-Editors ist ein Eintrag:

| Spalte | |
|---|---|
| Kontrollkästchen | **Aktiviert**. Deaktivierte Einträge werden nie verwendet. |
| **Eintragsname** | Dein Name für den Eintrag. Wird nicht an das Modell gesendet. |
| **Reihenfolge** | Position des Eintrags im Prompt, siehe [Reihenfolge und Einfügen](#order-and-insertion). Neue Einträge erhalten `100`. |
| **Tags** | Tags, die den Eintrag aktivieren, siehe [Tags](#tags). |
| ⌄ | Zeigt die Details des Eintrags. |
| Vergrößern | Öffnet den Eintrag im [Vollbild-Editor](lorebooks.md#editing-in-full-screen) (Desktop). |
| Papierkorb | Löscht den Eintrag (nach Bestätigung). |

**Eintrag hinzufügen** in der Symbolleiste fügt einen Eintrag mit der Reihenfolge `100` hinzu. Änderungen werden beim Tippen gespeichert.

<a id="searching-and-deleting-many-entries"></a>

### Viele Einträge suchen und löschen

Das Feld mit der Lupe neben den Schaltflächen zeigt nur die Einträge, die den Text in ihrem Namen, Inhalt, ihrer Notiz
oder ihrem Filter enthalten (die Groß-/Kleinschreibung spielt keine Rolle); leere es, um wieder alle zu sehen. Es
durchsucht nur die Einträge des ausgewählten Lorebooks, nicht die der Unter-Lorebooks. Im Handy-Layout steht das Feld
über der Liste.

Neben dem Feld befinden sich zwei weitere Felder, die die Liste einschränken. **Tags** zeigt die Einträge, die das Tag
haben (aufgelistet werden die Tags, die mindestens ein Eintrag des Lorebooks hat; die *negativen* Tags werden nicht
berücksichtigt). **Status** zeigt **Alle**, **Aktiviert**, **Deaktiviert** oder **Konstant (keine Schlüssel)** – die
Einträge, die aktiviert sind und keinen Filter haben, also für jeden Abschnitt verwendet werden. Suche, Tag und Status
werden kombiniert: Ein Eintrag muss zu allen passen. Im Handy-Layout stehen die beiden Felder unter dem Suchfeld.

Die Kontrollkästchen-Spalte links wählt Einträge aus (das Kästchen in der Kopfzeile wählt alle angezeigten aus, sodass
eine Suche und anschließend das Kopfzeilen-Kästchen die Treffer auswählen). Ist etwas ausgewählt, erscheint in der
Symbolleiste **Ausgewählte löschen** mit der Anzahl der Einträge; es wird einmal nachgefragt, dann werden sie in den
[Papierkorb](../trash.md) verschoben. Die [Massenbearbeitung](lorebooks.md#mass-edit) hat ebenfalls eine Schaltfläche
**Markierte löschen**. Auf dem Handy enthält das Menü **⋮** der Einträge **Select entries**: Vor den Einträgen
erscheinen Kontrollkästchen, und **Ausgewählte löschen** erscheint mit der Anzahl der angehakten (dort hat ein Eintrag
auch seine eigene Schaltfläche **Delete entry**).


<a id="search-and-replace"></a>

## Suchen und Ersetzen

**Suchen und Ersetzen** (rechts von **Eintrag hinzufügen**) ändert ein Wort, einen Namen oder eine Wendung im Namen, im
Text und im Kommentar aller Einträge des Lorebooks auf einmal. Es funktioniert wie das
[Suchen und Ersetzen der Geschichte](../books/story-editor.md#search-and-replace), ohne die Optionen für Zusammenfassungen und Zweige: **Suchen** listet die
Einträge mit Treffern auf (die Tabelle zeigt ihre Namen) sowie die Treffer darin, wie sie sind und wie sie sein werden,
**Ersetzen** ändert die Einträge. Es gibt die Optionen **Per Regex suchen** (siehe [Reguläre Ausdrücke](../regular-expressions.md)) und
**Groß-/Kleinschreibung beachten** (standardmäßig an; gesperrt, solange Regex an ist, das mit `(?i)` die
Groß-/Kleinschreibung ignorieren kann). Deaktivierte Einträge werden ebenfalls durchsucht. Auf dem Handy öffnet die
Schaltfläche (ein Symbol neben dem Kontrollkästchen *Aktiviert*) dasselbe Fenster im Handy-Layout.

![Das Fenster „Suchen und Ersetzen“ eines Lorebooks, die Treffer in einem Eintrag aufgeklappt](../../images/lorebook-search-replace.png)

Die Befehlszeile des Story-Editors hat `/search-replace-lore-entries` für das Lorebook des geöffneten Buchs, siehe
[Befehle](../commands/index.md#commands-that-come-with-marginalia).

<a id="entry-details"></a>

## Eintragsdetails

Die Schaltfläche ⌄ öffnet die Details:

![Ein Eintrag mit seinen Details](../../images/lorebook-entry.png)

| Feld | |
|---|---|
| **Inhalt** | Der Text, der in den Prompt eingeht. Eine [Vorlage](#templates-in-entries): Sie kann Variablen und Makros verwenden. Lässt sich in [Sektionen](#sections) aufteilen. |
| **Filtermodus** | **Schlüsselwörter (beliebiges)**, **Schlüsselwörter (alle)**, **Text** oder **Regex**: wie *Filtertext/-muster* abgeglichen wird. |
| **Filtertext/-muster** | Der Filter, siehe [Filter](#filters). Leer bedeutet kein Filter. |
| **Einfügemodus** | **Im Lore-Block** oder **Vor dem Benutzerprompt**, siehe [Reihenfolge und Einfügen](#order-and-insertion). |
| **Inhaltseinstufung** | **Allgemein**, **Für Erwachsene** oder **Explizit**: wie explizit der gesamte Eintrag ist. Ein Modell mit niedrigerer Grenze erhält den Eintrag nie, siehe [Einstufungen von Einträgen und Sektionen](lorebooks.md#ratings-of-entries-and-sections). |
| **Activation Context** | Wo nach dem Filter gesucht wird: **Anweisungen** (die Anfrage für den Abschnitt, Standard) oder **Anweisungen und Abschnitte der Geschichte**, siehe [In die Geschichte schauen](#looking-into-the-story). |
| **Abschnitte** | Bei *Anweisungen und Abschnitte der Geschichte*: wie viele der neuesten Abschnitte der Geschichte zusammen mit der Anfrage durchsucht werden, mindestens 1. |
| **Ab Nachricht** | Der Eintrag wird erst ab dem Abschnitt mit dieser Nummer verwendet, siehe [Einen Eintrag auf einige Abschnitte beschränken](#limiting-an-entry-to-some-parts). Leer: von Anfang an. |
| **Bis Nachricht** | Der Eintrag wird nur bis zum Abschnitt mit dieser Nummer verwendet. Leer: bis zum Ende. |
| **Bedingung** | Eine Vorlage, die einen wahren Wert ergeben muss, damit der Eintrag verwendet wird, siehe [Eine Bedingung für einen Eintrag](#a-condition-for-an-entry). Leer: keine Bedingung. |
| **Negative Tags (Ausschluss)** | Tags, die den Eintrag abschalten, siehe [Tags](#tags). |
| **Auch die Zusammenfassungen durchsuchen** | Wenn angehakt, wird der Filter auch in den [Zusammenfassungen](../books/summaries.md) der bisherigen Geschichte gesucht, und zwar in denen, die die nächste Anfrage senden würde (eine Zusammenfassung, die nicht mehr zu ihrer Geschichte passt, wird ausgelassen). Benötigt einen Filter. |
| **Den Inhalt nicht nach anderen Einträgen durchsuchen** | Wenn angehakt, holen die Wörter im Inhalt dieses Eintrags nie andere Einträge dazu, siehe [Durch andere Einträge hereingeholte Einträge](#entries-brought-in-by-other-entries). |
| **Nur über andere Einträge** | Wenn angehakt, wird der Eintrag nie aufgrund der Anfrage oder der Geschichte selbst verwendet, sondern nur, wenn sein Filter im Inhalt eines anderen verwendeten Eintrags gefunden wird, siehe [Durch andere Einträge hereingeholte Einträge](#entries-brought-in-by-other-entries). |
| **Notiz** | Deine Notizen. Werden nicht an das Modell gesendet. Aus SillyTavern importierte Einträge führen hier die Einstellungen auf, die nicht importiert werden konnten. |

Schreibe den Inhalt so, wie das Modell ihn lesen soll – eine kurze, sachliche Beschreibung funktioniert am besten:

> **Captain Varro** – Kommandant der Hafenwache von Ostra, in den Fünfzigern, vernarbte linke Hand. Dem Herzog treu
> ergeben, misstraut der Magiergilde. Spricht in kurzen, abgehackten Sätzen.

<a id="sections"></a>

## Sektionen

Der Inhalt eines Eintrags lässt sich in benannte **Sektionen** aufteilen, jede mit eigener Inhaltseinstufung, zum
Beispiel *Unnamed* (die allgemeine Beschreibung) und *Intimate* (als Explizit eingestuft). Ein Modell erhält die
Sektionen, die seine [Grenze der Inhaltseinstufung](lorebooks.md#ratings-of-entries-and-sections) zulässt, nacheinander in ihrer Reihenfolge, getrennt durch
eine Leerzeile; der Filter des Eintrags und alles andere arbeiten mit dem Text der Sektionen, die das Modell erhält.

- **Sektion hinzufügen** über dem Inhalt teilt den Inhalt auf: Dein bisheriger Text wird zur Sektion *Unnamed*, und die
  neue Sektion wird geöffnet.
- Bei Sektionen steht über dem Inhalt für jede ein Tab: Klicke einen an, um seinen Text zu bearbeiten. Neben den Tabs
  stehen der Name der Sektion, ihre **Inhaltseinstufung** (leer: die Einstufung des Eintrags) sowie Schaltflächen, um sie
  nach vorn oder hinten zu verschieben und zu löschen.
- Ohne Sektionen hat ein Eintrag eine unbenannte Sektion, seinen Inhalt; lösche die Sektionen bis auf eine, und der
  Eintrag ist wieder ein einfacher Eintrag.

Die Sektionen und die Einstufung des Eintrags werden in den Details des Eintrags in der Liste, im
[Vollbild-Editor](lorebooks.md#editing-in-full-screen) und im kleinen Bearbeitungsfenster des
[Lorebook-Tabs des Story-Editors](../books/story-editor.md) bearbeitet, das außerdem jede Sektion unter ihrem Namen und ihrer Einstufung
anzeigt.

![Die Details eines Eintrags mit zwei Sektionen: Die zweite, Diary, als Für Erwachsene eingestuft, ist geöffnet](../../images/lorebook-entry-inline-sections.png)

![Ein Eintrag mit einer zweiten, als Für Erwachsene eingestuften Sektion im Bearbeitungsdialog des Story-Editors](../../images/lorebook-entry-sections.png)
<a id="activation"></a>

## Aktivierung

Vor jedem erzeugten Abschnitt geht Marginalia die Einträge des Lorebooks des Buchs und seiner
[Unter-Lorebooks](lorebooks.md#sub-lorebooks) durch. Ein Eintrag wird **aktiviert**, wenn:

1. der Eintrag aktiviert ist und sein Lorebook ebenfalls;
2. der Abschnitt, der geschrieben wird, in seinem Abschnittsbereich liegt, falls er einen hat (**Ab Nachricht**, **Bis Nachricht**);
3. keines seiner **negativen Tags** ein Tag des Buchs ist;
4. er keine **Tags** hat oder mindestens eines davon ein Tag des Buchs ist;
5. seine **Bedingung**, falls er eine hat, wahr ist, siehe [Eine Bedingung für einen Eintrag](#a-condition-for-an-entry);
6. er keinen **Filter** hat oder der Filter auf die Anweisungen für den Abschnitt passt (oder, bei **Activation Context** *Anweisungen und Abschnitte der Geschichte*, auf die Anweisungen und die neuesten Abschnitte der Geschichte).

Alle Bedingungen müssen erfüllt sein. Ein Eintrag ohne Tags und Filter ist immer aktiv.

### Tags

Tags verbinden Einträge mit **Buch-Tags** (festgelegt im Tab [About](../books/managing-books.md#the-about-tab) des Buchs).
Mit ihnen kannst du ein Lorebook für mehrere Bücher verwenden, die unterschiedliche Teile davon brauchen:

| Tags des Eintrags | Negative Tags | Aktiv in einem Buch mit den Tags... |
|---|---|---|
| - | - | immer |
| `winter` | - | `winter` |
| `winter`, `book-2` | - | `winter` **oder** `book-2` |
| - | `book-1` | alles außer `book-1` |
| `winter` | `book-1` | `winter`, außer es hat auch `book-1` |

Tags müssen exakt übereinstimmen. Ein negatives Tag hat immer Vorrang vor einem Tag.

Tags können auch einem ganzen Lorebook gegeben werden (das Feld **Tags** des [Lorebooks](lorebooks.md); aus Dateien importierte
Lorebooks können sie mitbringen). Sie zählen dann als Tags jedes seiner Einträge.

<a id="filters"></a>

### Filter

Ein Filter aktiviert den Eintrag nur dann, wenn die **Anfrage für den Abschnitt** ihn erwähnt. Er wird mit dem
[User-Prompt](../books/prompts.md#user-prompt) des Abschnitts so verglichen, wie dieser gesendet wird - also mit *Schauplatz der Szene*, *POV-Figur*,
*Anwesende Figuren* und *Anweisungen*, die du eingegeben hast, eingebettet in den Wortlaut der User-Prompt-Vorlage.

| Modus | Passt, wenn |
|---|---|
| **Schlüsselwörter (beliebiges)** | Der Filter ist eine durch Kommas getrennte Liste von Schlüsselwörtern (`Varro, Ostra`); die Anfrage enthält mindestens eines davon, Groß- und Kleinschreibung wird nicht beachtet. Leerzeichen um ein Schlüsselwort werden ignoriert. |
| **Schlüsselwörter (alle)** | Dieselbe Liste, aber die Anfrage muss jedes Schlüsselwort enthalten. |
| **Text** | Der Text kommt irgendwo in der Anfrage vor, Groß- und Kleinschreibung wird nicht beachtet. `varro` passt auf *Captain Varro*. |
| **Regex** | Der [reguläre Ausdruck](../regular-expressions.md#in-a-lorebook-entry-filter) passt irgendwo in der Anfrage, ohne Beachtung der Groß- und Kleinschreibung und auch über Zeilen hinweg. |

Zum Beispiel passt der Regex `\b(varro|captain)\b` auf das ganze Wort *Varro* oder *Captain*, und
`varro.*(harbor|docks)` passt nur, wenn Varro und der Hafen oder die Docks beide erwähnt werden, und zwar in dieser Reihenfolge.

!!!warning Standardmäßig sieht der Filter die Anfrage, nicht die Geschichte
Sofern der Eintrag nicht in die Geschichte schaut (siehe [In die Geschichte schauen](#looking-into-the-story)), prüft ein Filter nur die
Anweisungen für den neuen Abschnitt, nicht den Text früherer Abschnitte. Ein Eintrag über Varro wird
aktiviert, wenn Varro in der Szene, den Figuren oder den Anweisungen des Abschnitts erwähnt wird, den du gerade schreibst - trage ihn
bei *Anwesende Figuren* ein, wenn er in der Szene ist.

Die Anfrage enthält auch den Text der User-Prompt-Vorlage selbst. Ein Filter für ein Wort, das die Vorlage verwendet
(die Standardvorlage erwähnt *characters*, *plot*, *tone*...), ist immer aktiv.
!!!

Ein ungültiger regulärer Ausdruck passt nie; der Eintrag bleibt inaktiv.

Kombiniere Tags und einen Filter, wenn ein Eintrag nur in manchen Büchern verwendet werden soll, und dort nur, wenn er relevant ist.

<a id="looking-into-the-story"></a>

### In die Geschichte schauen

Standardmäßig wird der Filter nur in der Anfrage für den Abschnitt gesucht, ein Eintrag über den Drachen wird also verwendet, wenn *du*
den Drachen erwähnst. Wenn die Geschichte den Eintrag im Spiel halten soll - der Drache kam im letzten Abschnitt vor, deine neue Anweisung
sagt nur „er fliegt davon“ -, stelle **Activation Context** des Eintrags auf **Anweisungen und Abschnitte der Geschichte** und **Abschnitte**
auf die Anzahl der neuesten Abschnitte, die zusammen mit der Anfrage durchsucht werden sollen (`1` ist der Abschnitt vor dem, der gerade geschrieben wird, `2` sind die beiden
davor...).

- Der Filter wird im Text dieser Abschnitte und in der Anfrage gemeinsam gesucht, die Schlüsselwörter von **Schlüsselwörter (alle)** dürfen also auf
  beide verteilt sein. Die Anfrage zählt immer.
- Durchsucht wird nur der Text der Abschnitte, nicht ihre Zusammenfassungen, und nur die Abschnitte des Zweigs, an dem du schreibst (ein Swipe oder
  eine Neugenerierung durchsucht nicht den Abschnitt, den er bzw. sie ersetzt).
- Eine Geschichte, die kürzer als **Abschnitte** ist, wird ganz durchsucht. Marginalia liest nur so viele Abschnitte, wie die eingeschalteten Einträge brauchen,
  ein Lorebook ohne solche Einträge rührt die Geschichte also gar nicht an.
- Einträge, die durch [andere Einträge](#entries-brought-in-by-other-entries) hereingeholt werden, werden nicht in der Geschichte gesucht, sondern nur im
  Inhalt der Einträge, die verwendet wurden.

<a id="limiting-an-entry-to-some-parts"></a>

### Einen Eintrag auf bestimmte Abschnitte beschränken

Manches Weltwissen gilt nur für einen Teil der Geschichte: die Verkleidung einer Figur, die in Kapitel 5 auffliegt, die Gerüchte,
bevor der Krieg beginnt. Trage bei **Ab Nachricht** und/oder **Bis Nachricht** die Nummern der Abschnitte ein, so wie die Gliederung der Geschichte
sie nummeriert (der erste Abschnitt ist `1`; beide Nummern sind eingeschlossen). Der Eintrag wird dann nur verwendet, wenn der Abschnitt, der geschrieben wird,
eine Nummer innerhalb des Bereichs hat, ganz gleich, was sein Filter sagt - ein Eintrag ohne Filter ist nur innerhalb des Bereichs ein konstanter Eintrag.

- Ein leeres Feld setzt keine Grenze: nur **Ab Nachricht** `10` heißt „ab Abschnitt 10“, nur **Bis Nachricht** `4` heißt „bis Abschnitt 4“.
- Der Abschnitt, der geschrieben wird, ist der nach dem letzten Abschnitt des Zweigs (eine Geschichte mit 9 Abschnitten schreibt Abschnitt `10`). Ein Swipe oder eine
  Neugenerierung schreibt den Abschnitt, den er bzw. sie ersetzt.
- Abschnitte ohne Text zählen auch mit, wie in der Gliederung. Das Löschen oder Einfügen von Abschnitten verschiebt die Nummern.
- Wenn **Ab Nachricht** größer als **Bis Nachricht** ist, wird der Eintrag nie verwendet.
- Ein Eintrag außerhalb seines Bereichs wird auch nicht durch [andere Einträge](#entries-brought-in-by-other-entries) hereingeholt.
- Die Erweiterung [Lorebook VCS](../extensions/index.md) bewahrt den Bereich in den Versionen eines Eintrags; Import, Export und Klonen eines
  Lorebooks behalten ihn bei.

<a id="a-condition-for-an-entry"></a>

### Eine Bedingung für einen Eintrag

Die **Bedingung** ist eine Vorlage, geschrieben wie der [Inhalt eines Eintrags](#templates-in-entries), die Marginalia vor
jedem Abschnitt rendert. Der Eintrag wird nur verwendet, wenn das Ergebnis **wahr** ist: alles außer einem leeren Ergebnis, `0`, `false`, `no` und `off`
(in beliebiger Schreibweise). Sie sieht dasselbe wie der Inhalt: die POV-Figur, die anwesenden Figuren, die Szene, die
Anweisungen des Zugs, die bisherige Geschichte und die Variablen.

![Ein Eintrag mit einer Bedingung: Der Eintrag wird nur verwendet, wenn Tomáš die POV-Figur ist und Mizuki anwesend ist](../../images/lorebook-condition.png)

| Bedingung | Der Eintrag wird verwendet, wenn |
|---|---|
| `{%{{{#if presentCharacters}}yes{{/if}}}%}` | der Zug anwesende Figuren hat |
| `{%{{{eval::povCharacter == "Fiora"}}}%}` | Fiora die POV-Figur ist (siehe [Ausdrücke](../templates/macros.md#expressions)) |
| `{%{{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}}%}` | Fiora die POV-Figur ist und Mara anwesend ist |
| `{%{{{getvar::revealed}}}%}` | die Variable `revealed` einen Wert hat (gesetzt von einem früheren Abschnitt, siehe [Makro-Referenz](../templates/macros.md#variables)) |
| `{%{{{command::authors-note}}}%}` | der [Befehl](../commands/index.md) etwas zurückgibt (nur ein Befehl, der für Makros gemacht ist, kann verwendet werden) |

So funktioniert es:

- Sie wird nach dem Aktiviert-Schalter, dem Abschnittsbereich und den Tags geprüft und **vor dem Filter**: Ein Eintrag, dessen Bedingung
  falsch ist, wird auch dann nicht verwendet, wenn sein Filter passt, und er wird auch nicht durch [andere Einträge](#entries-brought-in-by-other-entries) hereingeholt.
- Eine Bedingung, die **nicht entschieden werden kann**, zählt als falsch, und die [Vorschau](#preview-activation) sagt, warum: Sie ist keine gültige Vorlage,
  sie verwendet einen Namen, den es nicht gibt (ein Tippfehler), einen Befehl, den es nicht gibt oder der nicht für Makros gemacht ist, oder die Zeit ist abgelaufen.
  Bei den ersten beiden wird das Feld schon während des Tippens rot.
- Sie liest nur. Ein `{%{{{setvar}}}%}` in einer Bedingung ändert nichts, weder für den Prompt noch für die anderen Einträge, und als Befehle stehen
  nur die zur Verfügung, die ausschließlich lesen.
- Sie wird für jeden Eintrag und Abschnitt einmal gerendert, `{%{{{random::yes::no}}}%}` ändert seine Meinung also nicht zwischen dem ersten Durchgang und
  den Durchgängen der Scan-Tiefe.
- Die [Vorschau](#preview-activation) nennt die Einträge, deren Bedingung falsch ist: *Nicht verwendet: Bedingung ist falsch*.

  ![Die Vorschau der Aktivierung: Der Eintrag von Mizuki wird nicht verwendet, weil seine Bedingung falsch ist](../../images/lorebook-condition-preview.png)
- Alle Bedingungen eines Abschnitts teilen sich **60 Sekunden**. Sind sie aufgebraucht, zählen die übrigen Bedingungen als falsch
  (*condition failed*, timeout). Eine laufende Bedingung wird nicht abgebrochen, die Zeit wird vor der nächsten geprüft.
- Import und Export von Lorebooks, das Klonen und die Erweiterung Lorebook VCS behalten die Bedingung bei.

<a id="entries-brought-in-by-other-entries"></a>

### Einträge, die durch andere Einträge hereingeholt werden

Normalerweise aktiviert nur die Anfrage für den Abschnitt Einträge. Mit einer **Scan-Tiefe** (dem Feld des
[Lorebooks](lorebooks.md#the-lorebook-editor); `0`, die Voreinstellung, schaltet dies aus) wird der Inhalt der aktivierten
Einträge nach den Filtern der nicht aktivierten Einträge durchsucht, als wäre er Teil der Anfrage. Ein Eintrag, dessen
Filter dort gefunden wird, wird ebenfalls aktiviert. Das ist **Durchgang 1**; der Inhalt der Einträge, die er aktiviert hat, wird in Durchgang 2 durchsucht
und so weiter, so viele Durchgänge, wie die Scan-Tiefe angibt (höchstens 5).

Bei einer Scan-Tiefe von `1` wird zum Beispiel ein Eintrag *Captain Varro* (Filter `varro`) durch die Anfrage aktiviert, und in seinem Inhalt
steht „...dient dem Herzog von Ostra“. Dann wird auch ein Eintrag *Ostra* (Filter `ostra`) aktiviert, obwohl die Anfrage die
Stadt nie erwähnt. Bei einer Scan-Tiefe von `2` würde der Eintrag *Ostra* seinerseits einen Eintrag über den Hafen hereinholen, den er erwähnt.

- Nur **Filter** zählen: Ein Eintrag, der bereits verwendet wird, weil er keinen Filter hat, braucht nichts, und ein Eintrag, der
  ausgeschaltet oder durch seine Tags ausgeschlossen ist, wird nicht hereingeholt.
- Der durchsuchte Inhalt ist der Text des Eintrags, wie er geschrieben ist, die Vorlagen darin werden nicht ausgeführt.
- Die **Scan-Tiefe** des Lorebooks, das das **Buch verwendet**, gilt für seine eigenen Einträge und für die Einträge seiner Unter-Lorebooks. Ein
  Unter-Lorebook kann eine eigene Tiefe haben (**Scan-Tiefe als Unter-Lorebook** in seinen Einstellungen, leer: die des Lorebooks, das das Buch
  verwendet): Seine Einträge werden dann nur in den Durchgängen bis zu dieser Tiefe durch den Inhalt anderer gefunden, bei `0` nie. Es werden
  so viele Durchgänge gemacht, wie die größte Tiefe angibt. Das Feld eines Unter-Lorebooks zählt nur, solange es ein Unter-Lorebook ist; wenn ein Buch es
  direkt verwendet, zählt seine normale **Scan-Tiefe**.
- Ein Eintrag, bei dem **Den Inhalt nicht nach anderen Einträgen durchsuchen** angehakt ist, kann aktiviert werden, holt aber niemanden herein.
- Ein Eintrag, bei dem **Nur über andere Einträge** angehakt ist, wird nie durch die Anfrage gefunden: Er wird nur verwendet, wenn der Inhalt eines verwendeten
  Eintrags seinen Filter enthält. Ohne Scan-Tiefe oder ohne Filter wird er überhaupt nie verwendet; die
  [Vorschau](#preview-activation) sagt *Nicht verwendet: nur über den Inhalt anderer Einträge verwendet*.
- Die Reihenfolge im Prompt hängt nicht davon ab, wie ein Eintrag gefunden wurde, siehe [Reihenfolge und Einfügen](#order-and-insertion).
- Erweiterungen, die ändern, welche Einträge verwendet werden (siehe [Erweiterungen](../extensions/index.md)), werden auch zu den hereingeholten
  Einträgen befragt.
<a id="preview-activation"></a>

## Aktivierung in der Vorschau anzeigen

**Aktivierung in der Vorschau anzeigen** (die Schaltfläche mit dem Auge in der Werkzeugleiste des Lorebook-Editors und auf dem Telefon neben der Schaltfläche zum Suchen und Ersetzen) beantwortet die Frage „Welche Einträge würden für diesen Text verwendet?“, ohne etwas zu generieren. Geben Sie den Text der Anfrage in **Text des Zugs** ein (die Szene, die Figuren und die Anweisungen, so wie Sie sie auch sonst eingeben würden), und die Tabelle listet jeden Eintrag des Lorebooks und seiner Unter-Lorebooks in der Reihenfolge auf, in der die Einträge verwendet werden:

- ein grünes Häkchen für die Einträge, die verwendet würden, und eine graue Markierung für die anderen;
- das Lorebook des Eintrags, seine **Reihenfolge**, den **Durchgang** (leer bei den Einträgen, die der Text aktiviert hat, `1`, `2`... bei den Einträgen, die durch [andere Einträge](#entries-brought-in-by-other-entries) hereingeholt wurden);
- den **Grund**: kein Filter, Filter im Text gefunden, Filter im Inhalt eines anderen Eintrags gefunden (mit dem Filter und dem Eintrag) oder warum nicht: ausgeschaltet, der Teil liegt außerhalb seines Bereichs, ein negatives Tag des Buchs, dem Buch fehlt ein Tag des Eintrags, die Bedingung ist falsch oder konnte nicht entschieden werden, der Filter wurde nicht gefunden.

Auch die Tags entscheiden mit, wählen Sie also ein Buch in **Tags des Buchs** aus, um dessen Tags zu verwenden (ohne Buch zählen keine Tags). Dieses Buch liefert außerdem die Teile seiner Geschichte für die Einträge, die [in die Geschichte schauen](#looking-into-the-story) (ohne Buch durchsuchen sie nur den Text), und die Nummer des nächsten Teils für die Einträge, die [auf bestimmte Teile beschränkt](#limiting-an-entry-to-some-parts) sind (ohne Buch wird ihr Bereich nicht geprüft).
Der Text, den Sie eingeben, gilt für die [Bedingungen](#a-condition-for-an-entry) als die Anweisungen des Zugs; mit einem Buch werden auch dessen Variablen sowie die Erzählperspektive, die anwesenden Figuren und die Szene seines letzten Teils verwendet (die Befehle einer Bedingung werden in der Vorschau nicht ausgeführt). Unter dem Text steht in einer Zeile, wie viele Einträge verwendet würden und wie viele Tokens an Lore das ungefähr sind. Dabei wird die Scantiefe des Lorebooks verwendet.

Im [Vollbild-Editor](lorebooks.md#editing-in-full-screen) finden Sie das Auge auch in der Namenszeile jedes Eintrags-Tabs: Die Vorschau öffnet sich für diesen Eintrag, seine Zeile ist ausgewählt, und eine Zeile über der Tabelle sagt, ob er verwendet würde und warum. Diese Angabe ändert sich, während Sie tippen. Ändern Sie den Filter im Tab und drücken Sie dann in der Vorschau auf **Aktualisieren**, um die Wirkung zu sehen.

![Vorschau der Aktivierung eines Lorebooks](../../images/lorebook-preview-activation.png)

**Grenze der Inhaltseinstufung** zeigt in der Vorschau, was ein Modell mit dieser Grenze erhält: Die Einträge und Abschnitte oberhalb davon werden weggelassen, wie bei einer Generierung mit diesem Modell. Leer: keine Grenze.

Die Vorschau wendet nur die Regeln von Marginalia an: Der Text ist der, den Sie eingeben (nicht die Vorlage des Benutzerprompts darum herum), und was eine [Erweiterung](../extensions/index.md) ändert, während ein Teil generiert wird, ist darin nicht enthalten.

<a id="order-and-insertion"></a>

## Reihenfolge und Einfügen

Aktivierte Einträge werden nach **Reihenfolge** sortiert in den Prompt eingesetzt, die niedrigste zuerst. Einträge mit derselben Reihenfolge behalten die Abfolge, in der sie erstellt wurden. Die Einträge aller einbezogenen Lorebooks werden gemeinsam sortiert.

Der **Einfügemodus** legt fest, wohin ein Eintrag kommt:

| Modus | Wo |
|---|---|
| **Im Lore-Block** | In den Block `{%{{{backgroundLore}}}%}` der [Master-Vorlage](../books/prompts.md#master-template) – *World & lore context* in der Standardvorlage, in der Systemnachricht. Verwenden Sie ihn für Hintergrundwissen. |
| **Vor dem Benutzerprompt** | Unmittelbar vor der Anfrage für den Teil, am Ende des Prompts. Darauf achtet das Modell am stärksten. Verwenden Sie ihn sparsam, für das, was genau diesen Teil beeinflussen muss (den momentanen Zustand einer Figur, eine Regel für die Szene). |

Die Einträge werden durch eine Leerzeile getrennt. Lore zählt zum [Kontextlimit](../protocols.md#limits); bei vielen langen Einträgen passt weniger von der Geschichte in den Prompt.

<a id="templates-in-entries"></a>

## Vorlagen in Einträgen

Der Inhalt eines Eintrags ist eine Vorlage wie die [Buch-Prompts](../books/prompts.md#templates). Er kann Folgendes verwenden:

| Variable | |
|---|---|
| `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` | Die Anweisungen für den Teil. |
| `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` | Die Erzähleinstellungen des Buchs. |

und alle [Makros](../templates/macros.md). Zum Beispiel ein Eintrag, der sich an die Perspektivfigur anpasst:

{%{
```handlebars
Varro {{#povCharacter}}is seen through the eyes of {{.}}: {{/povCharacter}}a stern, scarred officer.
```
}%}

Alle aktivierten Einträge eines Teils teilen sich ihre Variablen in der Reihenfolge der Aktivierung: Ein Eintrag kann mit `setvar` einen Wert setzen, den spätere Einträge in der Reihenfolge (und die Master-Vorlage) mit `getvar` lesen.

Ein Syntaxfehler im Inhalt wird unter dem Feld angezeigt. Der Eintrag wird trotzdem gespeichert; solange der Fehler nicht behoben ist, wird sein Inhalt als reiner Text verwendet, ohne die Vorlage zu verarbeiten.

<a id="tips"></a>

## Tipps

- Halten Sie Einträge kurz und sachlich; das Modell braucht keine Prosa, sondern Fakten.
- Ein Eintrag pro Figur, Ort oder Konzept, damit jeder für sich aktiviert werden kann.
- Verwenden Sie immer aktive Einträge für den Kern der Welt, Filter für die Figuren und Orte und Tags, um ein Lorebook zwischen Büchern zu teilen.
- Prüfen Sie bei einem generierten Teil mit **Prompt anzeigen**, was aktiviert wurde, oder testen Sie einen Text vor dem Schreiben mit [Aktivierung in der Vorschau anzeigen](#preview-activation).
- Setzen Sie die Scantiefe sparsam ein: Ein Durchgang reicht für die meisten Bücher, und jeder Durchgang kann mehr Lore hereinholen, als Sie wollten.
