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
| expand | Öffnet den Eintrag im [Vollbild-Editor](lorebooks.md#editing-in-full-screen) (Desktop). |
| trash | Löscht den Eintrag (nach Bestätigung). |

**Eintrag hinzufügen** in der Symbolleiste fügt einen Eintrag mit der Reihenfolge `100` hinzu. Änderungen werden beim Tippen gespeichert.

<a id="searching-and-deleting-many-entries"></a>

### Viele Einträge durchsuchen und löschen

Das Feld mit der Lupe neben den Schaltflächen zeigt nur die Einträge, die den Text in ihrem Namen, Inhalt, in der Notiz oder im
Filter haben (Groß- und Kleinschreibung spielt keine Rolle); leere das Feld, um wieder alle zu sehen. Es berücksichtigt nur die Einträge des ausgewählten
Lorebooks, nicht die der untergeordneten Lorebooks. Im Smartphone-Layout steht das Feld über der Liste.

Neben dem Feld gibt es zwei weitere Felder, die die Liste einschränken. **Tags** zeigt die Einträge, die den Tag haben (es listet die Tags auf, die
mindestens ein Eintrag des Lorebooks hat; die *negativen* Tags werden nicht berücksichtigt). **Status** zeigt **Alle**, **Aktiviert**,
**Deaktiviert** oder **Konstant (keine Schlüssel)** – die Einträge, die aktiviert sind und keinen Filter haben, sodass sie für jeden Abschnitt verwendet werden.
Suche, Tag und Status werden kombiniert: Ein Eintrag muss zu allen passen. Im Smartphone-Layout stehen die beiden Felder unter dem
Suchfeld.

Die Kontrollkästchen-Spalte links wählt Einträge aus (das Kästchen in der Kopfzeile wählt alle angezeigten aus, sodass du erst suchen und dann
mit dem Kästchen in der Kopfzeile die Treffer auswählen kannst). Sobald etwas ausgewählt ist, erscheint in der Symbolleiste **Ausgewählte löschen** mit der Anzahl
der Einträge; es fragt einmal nach und verschiebt sie dann in den [Papierkorb](../trash.md). Die [Massenbearbeitung](lorebooks.md#mass-edit) hat ebenfalls eine
Schaltfläche **Markierte löschen**. Auf dem Smartphone hat das Menü **⋮** der Einträge den Punkt **Select entries**: Vor den Einträgen erscheinen Kontrollkästchen,
und **Ausgewählte löschen** erscheint mit der Anzahl der markierten (ein Eintrag hat dort außerdem eine eigene Schaltfläche **Delete
entry**).


<a id="search-and-replace"></a>

## Suchen und Ersetzen

**Suchen und Ersetzen** (rechts von **Eintrag hinzufügen**) ändert ein Wort, einen Namen oder eine Wendung im Namen, im Text und im Kommentar
aller Einträge des Lorebooks auf einmal. Es funktioniert wie das [Suchen und Ersetzen der Geschichte](../books/story-editor.md#search-and-replace),
ohne die Optionen für Zusammenfassungen und Zweige: **Suchen** listet die Einträge mit Treffern auf (die Tabelle zeigt ihre Namen) und
die Treffer darin, wie sie jetzt sind und wie sie danach sein werden, **Ersetzen** ändert die Einträge. Es hat die Optionen **Per Regex suchen** (siehe [Reguläre Ausdrücke](../regular-expressions.md)) und **Groß-/Kleinschreibung beachten** (standardmäßig an; gesperrt, solange Regex aktiv ist, das
`(?i)` nutzen kann, um die Schreibweise zu ignorieren). Deaktivierte Einträge werden ebenfalls durchsucht. Auf dem Smartphone öffnet die Schaltfläche (ein Symbol neben dem
Kontrollkästchen *Aktiviert*) dasselbe Fenster im Smartphone-Layout.

![Das Fenster Suchen und Ersetzen eines Lorebooks, die Treffer in einem Eintrag geöffnet](../../images/lorebook-search-replace.png)

Die Befehlszeile des Story-Editors hat `/search-replace-lore-entries` für das Lorebook des geöffneten Buchs, siehe
[Befehle](../commands/index.md#commands-that-come-with-marginalia).

<a id="entry-details"></a>

## Eintragsdetails

Die Schaltfläche ⌄ öffnet die Details:

![Ein Eintrag mit seinen Details](../../images/lorebook-entry.png)

| Feld | |
|---|---|
| **Inhalt** | Der Text, der in den Prompt kommt. Eine [Vorlage](#templates-in-entries): Sie kann Variablen und Makros verwenden. Kann in [Abschnitte](#sections) aufgeteilt werden. |
| **Filtermodus** | **Schlüsselwörter (beliebiges)**, **Schlüsselwörter (alle)**, **Text** oder **Regex**: wie *Filtertext/-muster* abgeglichen wird. |
| **Filtertext/-muster** | Der Filter, siehe [Filter](#filters). Leer bedeutet kein Filter. |
| **Einfügemodus** | **Im Lore-Block** oder **Vor dem Benutzerprompt**, siehe [Reihenfolge und Einfügen](#order-and-insertion). |
| **Inhaltseinstufung** | **Allgemein**, **Für Erwachsene** oder **Explizit**: wie explizit der gesamte Eintrag ist. Ein Modell mit niedrigerem Limit erhält den Eintrag nie, siehe [Einstufungen von Einträgen und Abschnitten](lorebooks.md#ratings-of-entries-and-sections). |
| **Activation Context** | Wo nach dem Filter gesucht wird: **Anweisungen** (die Anfrage für den Abschnitt, der Standard) oder **Anweisungen und Abschnitte der Geschichte**, siehe [Die Geschichte durchsuchen](#looking-into-the-story). |
| **Abschnitte** | Bei *Anweisungen und Abschnitte der Geschichte*: wie viele der neuesten Abschnitte der Geschichte zusammen mit der Anfrage durchsucht werden, mindestens 1. |
| **Ab Nachricht** | Der Eintrag wird erst ab dem Abschnitt mit dieser Nummer verwendet, siehe [Einen Eintrag auf einige Abschnitte beschränken](#limiting-an-entry-to-some-parts). Leer: ab dem Anfang. |
| **Bis Nachricht** | Der Eintrag wird nur bis zum Abschnitt mit dieser Nummer verwendet. Leer: bis zum Ende. |
| **Bedingung** | Eine Vorlage, die einen wahren Wert liefern muss, damit der Eintrag verwendet wird, siehe [Eine Bedingung für einen Eintrag](#a-condition-for-an-entry). Leer: keine Bedingung. |
| **Negative Tags (Ausschluss)** | Tags, die den Eintrag ausschalten, siehe [Tags](#tags). |
| **Auch die Zusammenfassungen durchsuchen** | Wenn angehakt, wird der Filter auch in den [Zusammenfassungen](../books/summaries.md) der bisherigen Geschichte gesucht, also in denen, die die nächste Anfrage senden würde (eine Zusammenfassung, die nicht mehr zu ihrer Geschichte passt, wird ausgelassen). Braucht einen Filter. |
| **Den Inhalt nicht nach anderen Einträgen durchsuchen** | Wenn angehakt, bringen die Wörter im Inhalt dieses Eintrags nie andere Einträge herein, siehe [Von anderen Einträgen hereingeholte Einträge](#entries-brought-in-by-other-entries). |
| **Nur über andere Einträge** | Wenn angehakt, wird der Eintrag nie wegen der Anfrage oder der Geschichte selbst verwendet, sondern nur, wenn sein Filter im Inhalt eines anderen verwendeten Eintrags gefunden wird, siehe [Von anderen Einträgen hereingeholte Einträge](#entries-brought-in-by-other-entries). |
| **Notiz** | Deine Notizen. Werden nicht an das Modell gesendet. Aus SillyTavern importierte Einträge listen die Einstellungen auf, die hier nicht importiert werden konnten. |

Schreibe den Inhalt so, wie das Modell ihn lesen soll – eine kurze, sachliche Beschreibung funktioniert am besten:

> **Captain Varro** - commander of the harbor watch of Ostra, fifties, scarred left hand. Loyal to the Duke, distrusts
> the mages' guild. Speaks in short, clipped sentences.

<a id="sections"></a>

## Sektionen

Der Inhalt eines Eintrags kann in benannte **Sektionen** aufgeteilt werden, jede mit ihrer eigenen Inhaltseinstufung, zum Beispiel *Unnamed*
(die allgemeine Beschreibung) und *Intimate* (als Explizit eingestuft). Ein Modell erhält die Sektionen, die sein
[Limit der Inhaltseinstufung](lorebooks.md#ratings-of-entries-and-sections) erlaubt, nacheinander in ihrer Reihenfolge, getrennt durch eine leere
Zeile; der Filter des Eintrags und alles andere wirken auf den Text der Sektionen, die das Modell erhält.

- **Sektion hinzufügen** über dem Inhalt teilt den Inhalt auf: Der bisherige Text wird zur Sektion *Unnamed* und die neue
  Sektion wird geöffnet.
- Bei vorhandenen Sektionen steht über dem Inhalt für jede ein Tab: Klicke auf einen, um seinen Text zu bearbeiten. Neben den Tabs stehen sein Name, seine
  **Inhaltseinstufung** (leer: die Einstufung des Eintrags), Schaltflächen, um ihn früher oder später einzuordnen, und zum Löschen.
- Ohne Sektionen hat ein Eintrag eine unbenannte Sektion, seinen Inhalt; lösche die Sektionen bis auf eine, und der Eintrag ist
  wieder einfach.

Die Sektionen und die Einstufung des Eintrags werden in den Details des Eintrags in der Liste, im
[Vollbild-Editor](lorebooks.md#editing-in-full-screen) und im kleinen Bearbeitungsfenster des
[Lorebook-Tabs des Story-Editors](../books/story-editor.md) bearbeitet, das außerdem jede Sektion mit ihrem Namen und ihrer Einstufung zeigt.

![Die Details eines Eintrags mit zwei Sektionen: Die zweite, Diary, als Für Erwachsene eingestuft, ist geöffnet](../../images/lorebook-entry-inline-sections.png)

![Ein Eintrag mit einer zweiten Sektion, als Für Erwachsene eingestuft, im Bearbeitungsdialog des Story-Editors](../../images/lorebook-entry-sections.png)
<a id="activation"></a>

## Aktivierung

Vor jedem generierten Abschnitt geht Marginalia die Einträge des Lorebooks des Buches und seiner
[Unter-Lorebooks](lorebooks.md#sub-lorebooks) durch. Ein Eintrag ist **aktiviert**, wenn:

1. der Eintrag aktiviert ist und sein Lorebook ebenfalls;
2. der Abschnitt, der geschrieben wird, innerhalb seines Abschnittsbereichs liegt, falls er einen hat (**Ab Nachricht**, **Bis Nachricht**);
3. keiner seiner **negativen Tags** ein Tag des Buches ist;
4. er keine **Tags** hat oder mindestens eines davon ein Tag des Buches ist;
5. seine **Bedingung**, falls er eine hat, wahr ist, siehe [Eine Bedingung für einen Eintrag](#a-condition-for-an-entry);
6. er keinen **Filter** hat oder der Filter auf die Anweisungen für den Abschnitt passt (oder, mit **Activation Context** *Anweisungen und Abschnitte der Geschichte*, auf die Anweisungen und die neuesten Abschnitte der Geschichte).

Alle Bedingungen müssen erfüllt sein. Ein Eintrag ohne Tags und Filter ist immer aktiv.

### Tags

Tags verbinden Einträge mit den **Buch-Tags** (festgelegt im Tab [About](../books/managing-books.md#the-about-tab) des Buches).
Mit ihnen teilst du ein Lorebook zwischen Büchern, die jeweils andere Teile davon brauchen:

| Tags des Eintrags | Negative Tags | Aktiv in einem Buch mit dem Tag ... |
|---|---|---|
| - | - | immer |
| `winter` | - | `winter` |
| `winter`, `book-2` | - | `winter` **oder** `book-2` |
| - | `book-1` | allem außer `book-1` |
| `winter` | `book-1` | `winter`, es sei denn, es hat auch `book-1` |

Tags müssen genau übereinstimmen. Ein negatives Tag gewinnt immer gegen ein Tag.

Tags kannst du auch einem ganzen Lorebook geben (das Feld **Tags** des [Lorebooks](lorebooks.md); aus Dateien importierte
Lorebooks können sie mitbringen). Sie gelten dann als Tags jedes seiner Einträge.

<a id="filters"></a>

### Filter

Ein Filter aktiviert den Eintrag nur dann, wenn die **Anfrage für den Abschnitt** ihn erwähnt. Er wird mit dem
[User-Prompt](../books/prompts.md#user-prompt) des Abschnitts abgeglichen, so wie er gesendet wird – dem *Schauplatz der Szene*, der *POV-Figur*,
den *Anwesenden Figuren* und den *Anweisungen*, die du eingegeben hast, eingebettet in den Wortlaut der User-Prompt-Vorlage.

| Modus | Trifft zu, wenn |
|---|---|
| **Schlüsselwörter (beliebiges)** | Der Filter ist eine Liste von Schlüsselwörtern, durch Kommas getrennt (`Varro, Ostra`); die Anfrage enthält mindestens eines davon, ohne Beachtung der Groß- und Kleinschreibung. Leerzeichen um ein Schlüsselwort werden ignoriert. |
| **Schlüsselwörter (alle)** | Dieselbe Liste, aber die Anfrage muss jedes Schlüsselwort enthalten. |
| **Text** | Der Text kommt irgendwo in der Anfrage vor, ohne Beachtung der Groß- und Kleinschreibung. `varro` trifft auf *Captain Varro* zu. |
| **Regex** | Der [reguläre Ausdruck](../regular-expressions.md#in-a-lorebook-entry-filter) trifft irgendwo in der Anfrage zu, ohne Beachtung der Groß- und Kleinschreibung, über Zeilen hinweg. |

Der reguläre Ausdruck `\b(varro|captain)\b` trifft zum Beispiel auf das ganze Wort *Varro* oder *Captain* zu, und
`varro.*(harbor|docks)` trifft nur zu, wenn Varro und der Hafen oder die Docks beide erwähnt werden, in dieser Reihenfolge.

!!!warning Standardmäßig sieht der Filter die Anfrage, nicht die Geschichte
Solange der Eintrag nicht in die Geschichte hineinschaut (siehe [In die Geschichte hineinschauen](#looking-into-the-story)), prüft ein Filter nur die Anweisungen für
den neuen Abschnitt, nicht den Text früherer Abschnitte. Ein Eintrag über Varro wird
aktiviert, wenn Varro in der Szene, den Figuren oder den Anweisungen des Abschnitts erwähnt wird, den du gerade schreibst – setze ihn
in *Anwesende Figuren*, wenn er in der Szene ist.

Die Anfrage enthält auch den Text der User-Prompt-Vorlage selbst. Ein Filter auf ein Wort, das die Vorlage verwendet
(die Standardvorlage erwähnt *characters*, *plot*, *tone* ...), ist immer aktiv.
!!!

Ein ungültiger regulärer Ausdruck trifft nie zu; der Eintrag bleibt inaktiv.

Kombiniere Tags und einen Filter, wenn ein Eintrag nur in manchen Büchern verwendet werden soll und dort nur, wenn er relevant ist.

<a id="looking-into-the-story"></a>

### In die Geschichte hineinschauen

Standardmäßig wird der Filter nur in der Anfrage für den Abschnitt gesucht, sodass ein Eintrag über den Drachen verwendet wird, wenn *du*
den Drachen erwähnst. Wenn die Geschichte den Eintrag im Spiel halten soll – der Drache kam im letzten Abschnitt vor, deine neue Anweisung
lautet nur „er fliegt davon“ –, setze **Activation Context** des Eintrags auf **Anweisungen und Abschnitte der Geschichte** und **Abschnitte**
auf die Anzahl der neuesten Abschnitte, die zusammen mit der Anfrage durchsucht werden sollen (`1` ist der Abschnitt vor dem, der gerade geschrieben wird, `2` die zwei
davor ...).

- Der Filter wird im Text dieser Abschnitte und in der Anfrage zusammen gesucht, sodass Schlüsselwörter von **Schlüsselwörter (alle)** auf
  beide verteilt sein können. Die Anfrage zählt immer.
- Durchsucht wird nur der Text der Abschnitte, nicht ihre Zusammenfassungen, und nur die Abschnitte des Zweigs, an dem du schreibst (ein Swipe oder
  eine Neugenerierung durchsucht den Abschnitt nicht, den sie ersetzt).
- Eine Geschichte, die kürzer als **Abschnitte** ist, wird ganz durchsucht. Marginalia liest nur so viele Abschnitte, wie die eingeschalteten Einträge brauchen,
  sodass ein Lorebook ohne solche Einträge die Geschichte überhaupt nicht anfasst.
- Einträge, die von [anderen Einträgen](#entries-brought-in-by-other-entries) hereingeholt werden, werden nicht in der Geschichte gesucht, sondern nur im
  Inhalt der Einträge, die verwendet wurden.

<a id="limiting-an-entry-to-some-parts"></a>

### Einen Eintrag auf einige Abschnitte beschränken

Manches Wissen gilt nur für einen Teil der Geschichte: die Verkleidung einer Figur, die in Kapitel 5 auffliegt, die Gerüchte
vor Kriegsbeginn. Trage in **Ab Nachricht** und/oder **Bis Nachricht** die Nummern der Abschnitte ein, so wie die Gliederung der Geschichte sie
nummeriert (der erste Abschnitt ist `1`; beide Nummern sind eingeschlossen). Der Eintrag wird dann nur verwendet, wenn der Abschnitt, der geschrieben wird, eine Nummer
innerhalb des Bereichs hat, unabhängig von seinem Filter – ein Eintrag ohne Filter ist nur innerhalb des Bereichs ein konstanter Eintrag.

- Ein leeres Feld bedeutet keine Grenze: nur **Ab Nachricht** `10` heißt „ab Abschnitt 10“, nur **Bis Nachricht** `4` heißt „bis Abschnitt 4“.
- Der Abschnitt, der geschrieben wird, ist der nach dem letzten Abschnitt des Zweigs (eine Geschichte mit 9 Abschnitten schreibt Abschnitt `10`). Ein Swipe oder eine
  Neugenerierung schreibt den Abschnitt, den sie ersetzt.
- Auch Abschnitte ohne Text zählen, wie in der Gliederung. Das Löschen oder Einfügen von Abschnitten verschiebt die Nummern.
- Ist **Ab Nachricht** größer als **Bis Nachricht**, wird der Eintrag nie verwendet.
- Ein Eintrag außerhalb seines Bereichs wird auch nicht von [anderen Einträgen](#entries-brought-in-by-other-entries) hereingeholt.
- Die Erweiterung [Lorebook VCS](../extensions/index.md) bewahrt den Bereich in den Versionen eines Eintrags; Import, Export und Klonen eines
  Lorebooks behalten ihn bei.

<a id="a-condition-for-an-entry"></a>

### Eine Bedingung für einen Eintrag

Die **Bedingung** ist eine Vorlage, geschrieben wie der [Inhalt eines Eintrags](#templates-in-entries), die Marginalia vor
jedem Abschnitt auswertet. Der Eintrag wird nur verwendet, wenn das Ergebnis **wahr** ist: alles außer einem leeren Ergebnis, `0`, `false`, `no` und `off`
(in beliebiger Schreibweise). Die Vorlage sieht dasselbe wie der Inhalt: die Point-of-View-Figur, die anwesenden Figuren, die Szene, die
Anweisungen des Zuges, die bisherige Geschichte und die Variablen.

![Ein Eintrag mit einer Bedingung: Der Eintrag wird nur verwendet, wenn Tomáš die Erzählperspektive hat und Mizuki anwesend ist](../../images/lorebook-condition.png)

| Bedingung | Der Eintrag wird verwendet, wenn |
|---|---|
| `{%{{{#if presentCharacters}}yes{{/if}}}%}` | der Zug anwesende Figuren hat |
| `{%{{{eval::povCharacter == "Fiora"}}}%}` | die Erzählperspektive bei Fiora liegt (siehe [Ausdrücke](../templates/macros.md#expressions)) |
| `{%{{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}}%}` | Fiora die Erzählperspektive hat und Mara anwesend ist |
| `{%{{{getvar::revealed}}}%}` | die Variable `revealed` einen Wert hat (von einem früheren Abschnitt gesetzt, siehe [Makro-Referenz](../templates/macros.md#variables)) |
| `{%{{{command::authors-note}}}%}` | der [Befehl](../commands/index.md) mit etwas antwortet (nur ein Befehl, der für Makros gemacht ist, kann verwendet werden) |

So funktioniert es:

- Sie wird nach dem Schalter „aktiviert“, dem Abschnittsbereich und den Tags geprüft und **vor dem Filter**: Ein Eintrag, dessen Bedingung
  falsch ist, wird nicht verwendet, selbst wenn sein Filter zutrifft, und er wird auch nicht von [anderen Einträgen](#entries-brought-in-by-other-entries) hereingeholt.
- Eine Bedingung, die **nicht entschieden werden kann**, zählt als falsch, und die [Vorschau](#preview-activation) nennt den Grund: Es ist keine gültige Vorlage,
  sie verwendet einen Namen, der nicht existiert (ein Tippfehler), einen Befehl, der nicht existiert oder nicht für Makros gemacht ist, oder die Zeit ist abgelaufen.
  Bei den ersten beiden Fällen wird das Feld rot, während du tippst.
- Sie liest nur. Ein `{%{{{setvar}}}%}` in einer Bedingung ändert nichts, weder für den Prompt noch für die anderen Einträge, und die Befehle sind
  nur solche, die lediglich lesen.
- Sie wird für jeden Eintrag und Abschnitt einmal ausgewertet, sodass `{%{{{random::yes::no}}}%}` seine Meinung nicht zwischen dem ersten Durchlauf und
  den Durchläufen der Scan-Tiefe ändert.
- Die [Vorschau](#preview-activation) nennt die Einträge, deren Bedingung falsch ist: *Nicht verwendet: Bedingung ist falsch*.

  ![Die Vorschau der Aktivierung: Der Eintrag von Mizuki wird nicht verwendet, weil seine Bedingung falsch ist](../../images/lorebook-condition-preview.png)
- Alle Bedingungen eines Abschnitts teilen sich **60 Sekunden**. Sind sie aufgebraucht, zählen die übrigen Bedingungen als falsch
  (*condition failed*, Timeout). Eine Bedingung, die gerade läuft, wird nicht abgebrochen; die Zeit wird vor der nächsten geprüft.
- Lorebook-Import und -Export, Klonen und die Erweiterung Lorebook VCS behalten die Bedingung bei.

<a id="entries-brought-in-by-other-entries"></a>

### Von anderen Einträgen hereingeholte Einträge

Normalerweise aktiviert nur die Anfrage für den Abschnitt Einträge. Mit einer **Scan-Tiefe** (dem Feld des
[Lorebooks](lorebooks.md#the-lorebook-editor); `0`, der Standardwert, schaltet sie ab) wird der Inhalt der Einträge, die
aktiviert wurden, nach den Filtern der Einträge durchsucht, die es nicht wurden, als wäre er Teil der Anfrage. Ein Eintrag, dessen
Filter dort gefunden wird, wird ebenfalls aktiviert. Das ist **Durchlauf 1**; der Inhalt der Einträge, die dabei aktiviert wurden, wird in Durchlauf 2 durchsucht,
und so weiter, so viele Durchläufe, wie die Scan-Tiefe angibt (höchstens 5).

Mit einer Scan-Tiefe von `1` wird zum Beispiel ein Eintrag *Captain Varro* (Filter `varro`) von der Anfrage aktiviert, und sein Inhalt
lautet „...dient dem Herzog von Ostra“. Ein Eintrag *Ostra* (Filter `ostra`) wird dann ebenfalls aktiviert, obwohl die Anfrage die Stadt nie
erwähnt. Mit einer Scan-Tiefe von `2` würde der Eintrag *Ostra* wiederum einen Eintrag über den Hafen hereinholen, den er erwähnt.

- Nur **Filter** zählen: Ein Eintrag, der schon verwendet wird, weil er keinen Filter hat, braucht nichts, und ein Eintrag, der
  ausgeschaltet oder durch seine Tags ausgeschlossen ist, wird nicht hereingeholt.
- Durchsucht wird der Inhalt des Eintrags so, wie er geschrieben ist; die Vorlagen darin werden nicht ausgeführt.
- Die **Scan-Tiefe** des Lorebooks, das das **Buch verwendet**, gilt für seine eigenen Einträge und für die Einträge seiner Unter-Lorebooks. Ein Unter-Lorebook
  kann eine eigene Tiefe haben (**Scan-Tiefe als Unter-Lorebook** in seinen Einstellungen, leer: die des Lorebooks, das das Buch
  verwendet): Seine Einträge werden dann nur in den Durchläufen bis zu dieser Tiefe über den Inhalt anderer gefunden, `0` nie. Es werden so viele Durchläufe gemacht,
  wie die größte Tiefe angibt. Das Feld eines Unter-Lorebooks gilt nur, solange es ein Unter-Lorebook ist; wenn ein Buch es
  direkt verwendet, gilt seine normale **Scan-Tiefe**.
- Ein Eintrag mit angehaktem **Den Inhalt nicht nach anderen Einträgen durchsuchen** kann aktiviert werden, holt aber niemanden herein.
- Ein Eintrag mit angehaktem **Nur über andere Einträge** wird nie von der Anfrage gefunden: Er wird nur verwendet, wenn der Inhalt eines Eintrags,
  der verwendet wurde, seinen Filter enthält. Ohne Scan-Tiefe oder ohne Filter wird er überhaupt nie verwendet; die
  [Vorschau](#preview-activation) sagt *Nicht verwendet: nur über den Inhalt anderer Einträge verwendet*.
- Die Reihenfolge im Prompt hängt nicht davon ab, wie ein Eintrag gefunden wurde, siehe [Reihenfolge und Einfügung](#order-and-insertion).
- Erweiterungen, die ändern, welche Einträge verwendet werden (siehe [Erweiterungen](../extensions/index.md)), werden auch zu den Einträgen
  befragt, die hereingeholt werden.
<a id="preview-activation"></a>

## Aktivierung in der Vorschau anzeigen

**Aktivierung in der Vorschau anzeigen** (die Schaltfläche mit dem Auge in der Werkzeugleiste des Lorebook-Editors, auf dem Smartphone neben der Schaltfläche für Suchen und Ersetzen) beantwortet die Frage „Welche Einträge würden für diesen Text verwendet?“, ohne etwas zu generieren. Gib den Text der Anfrage in **Text des Zugs** ein (die Szene, die Figuren und die Anweisungen, so wie du sie eingeben würdest), und die Tabelle listet alle Einträge des Lorebooks und seiner Unter-Lorebooks in der Reihenfolge auf, in der sie verwendet werden:

- ein grünes Häkchen für die Einträge, die verwendet würden, und ein graues Zeichen für die übrigen;
- das Lorebook des Eintrags, seine **Reihenfolge**, der **Durchgang** (leer bei den Einträgen, die der Text aktiviert hat, `1`, `2` ... bei den Einträgen, die durch [andere Einträge](#entries-brought-in-by-other-entries) hinzugekommen sind);
- der **Grund**: kein Filter, Filter im Text gefunden, Filter im Inhalt eines anderen Eintrags gefunden (mit dem Filter und dem Eintrag), oder warum nicht: ausgeschaltet, der Teil liegt außerhalb des Bereichs, ein negativer Tag des Buchs, dem Buch fehlt ein Tag des Eintrags, die Bedingung ist falsch oder konnte nicht entschieden werden, der Filter wurde nicht gefunden.

Auch die Tags entscheiden mit. Wähle deshalb unter **Tags des Buchs** ein Buch aus, dessen Tags verwendet werden sollen (ohne Buch zählen keine Tags). Dieses Buch liefert außerdem die Teile seiner Geschichte für die Einträge, die [in die Geschichte schauen](#looking-into-the-story) (ohne Buch durchsuchen sie nur den Text), und die Nummer des nächsten Teils für die Einträge, die [auf bestimmte Teile beschränkt sind](#limiting-an-entry-to-some-parts) (ohne Buch wird ihr Bereich nicht geprüft). Der Text, den du eingibst, gilt für die [Bedingungen](#a-condition-for-an-entry) als die Anweisungen des Zugs; mit einem Buch werden außerdem seine Variablen und die Erzählperspektive, die anwesenden Figuren und die Szene seines letzten Teils verwendet (die Befehle einer Bedingung werden in der Vorschau nicht ausgeführt). Unter dem Text sagt eine Zeile, wie viele Einträge verwendet würden und wie viele Tokens Lore das ungefähr sind. Die Scantiefe des Lorebooks wird berücksichtigt.

Im [Vollbild-Editor](lorebooks.md#editing-in-full-screen) befindet sich das Auge auch in der Namenszeile jedes Eintrags-Tabs: Die Vorschau öffnet sich für diesen Eintrag, seine Zeile ist markiert, und eine Zeile über der Tabelle sagt, ob er verwendet würde und warum; das ändert sich, während du tippst. Ändere den Filter im Tab und klicke dann in der Vorschau auf **Aktualisieren**, um die Wirkung zu sehen.

![Aktivierung eines Lorebooks in der Vorschau](../../images/lorebook-preview-activation.png)

**Grenze der Inhaltseinstufung** zeigt in der Vorschau, was ein Modell mit dieser Grenze erhält: Die Einträge und Abschnitte oberhalb davon werden weggelassen, genau wie bei einer Generierung mit diesem Modell. Leer: keine Grenze.

Die Vorschau wendet nur die Regeln von Marginalia an: Der Text ist der, den du eingibst (nicht die Benutzerprompt-Vorlage drumherum), und was eine [Erweiterung](../extensions/index.md) während der Generierung eines Teils ändert, gehört nicht dazu.

<a id="order-and-insertion"></a>

## Reihenfolge und Einfügen

Aktivierte Einträge werden nach **Reihenfolge** sortiert in den Prompt eingefügt, der niedrigste zuerst. Einträge mit derselben Reihenfolge behalten die Reihenfolge, in der sie erstellt wurden. Einträge aus allen eingebundenen Lorebooks werden gemeinsam sortiert.

**Einfügemodus** bestimmt, wohin ein Eintrag kommt:

| Modus | Wohin |
|---|---|
| **Im Lore-Block** | In den `{%{{{backgroundLore}}}%}`-Block der [Master-Vorlage](../books/prompts.md#master-template) – *World & lore context* in der Standardvorlage, in der System-Nachricht. Verwende ihn für Hintergrundwissen. |
| **Vor dem Benutzerprompt** | Direkt vor der Anfrage für den Teil, am Ende des Prompts. Das Modell schenkt ihm die meiste Aufmerksamkeit. Setze ihn sparsam ein, für das, was genau diesen Teil beeinflussen muss (der aktuelle Zustand einer Figur, eine Regel für die Szene). |

Einträge werden durch eine Leerzeile getrennt. Lore zählt zum [Kontextlimit](../protocols.md#limits); bei vielen langen Einträgen passt weniger von der Geschichte in den Prompt.

<a id="templates-in-entries"></a>

## Vorlagen in Einträgen

Der Inhalt eines Eintrags ist eine Vorlage wie die [Buch-Prompts](../books/prompts.md#templates). Er kann Folgendes verwenden:

| Variable | |
|---|---|
| `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` | Die Anweisungen für den Teil. |
| `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` | Die Erzähleinstellungen des Buchs. |

und alle [Makros](../templates/macros.md). Zum Beispiel ein Eintrag, der sich an die Figur der Erzählperspektive anpasst:

{%{
```handlebars
Varro {{#povCharacter}}is seen through the eyes of {{.}}: {{/povCharacter}}a stern, scarred officer.
```
}%}

Alle aktivierten Einträge eines Teils teilen ihre Variablen in der Reihenfolge der Aktivierung: Ein Eintrag kann einen Wert mit `setvar` setzen, den spätere Einträge in der Reihenfolge (und die Master-Vorlage) mit `getvar` lesen.

Ein Syntaxfehler im Inhalt wird unter dem Feld angezeigt. Der Eintrag wird trotzdem gespeichert; bis der Fehler behoben ist, wird sein Inhalt als reiner Text verwendet, ohne die Vorlage zu verarbeiten.

<a id="tips"></a>

## Tipps

- Halte Einträge kurz und sachlich; das Modell braucht keine Prosa, sondern Fakten.
- Ein Eintrag pro Figur, Ort oder Konzept, damit sich jeder für sich aktivieren lässt.
- Verwende immer aktive Einträge für den Kern der Welt, Filter für Figuren und Orte und Tags, um ein Lorebook zwischen Büchern zu teilen.
- Prüfe mit **Prompt anzeigen** bei einem generierten Teil, was aktiviert wurde, oder probiere einen Text aus, bevor du schreibst, mit [Aktivierung in der Vorschau anzeigen](#preview-activation).
- Setze die Scantiefe sparsam ein: Ein Durchgang reicht für die meisten Bücher, und jeder weitere Durchgang kann mehr Lore hinzuholen, als du wolltest.
