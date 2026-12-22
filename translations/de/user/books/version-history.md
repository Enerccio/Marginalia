---
label: Versionsverlauf
order: 85
---

# Versionsverlauf eines Abschnitts

Jedes Mal, wenn sich der Text eines Abschnitts ändert, bewahrt Marginalia den bisherigen Text auf. Du kannst dir frühere Versionen eines Abschnitts ansehen,
nachvollziehen, was sich zwischen ihnen geändert hat, eine Version wiederherstellen, einer Version einen Namen geben, damit sie nie verloren geht, und den alten Text durchsuchen.

Ein Abschnitt wird verändert durch das Modell, das ihn schreibt (die erste Generierung, **Neu generieren**, **Variante**, [**Überarbeiten**](story-editor.md#redrafting-a-part)),
durch dich (**Bearbeiten** und **Speichern**), durch eine Massenaktion (**Suchen und Ersetzen**, einen Import, einen Befehl), durch einen
[Agenten](../agents.md), durch eine [Erweiterung](../extensions/index.md), durch das [Zusammenführen](story-editor.md#merging-a-part-into-the-previous-one)
zweier Abschnitte und durch das Wiederherstellen einer Version. Jede dieser Änderungen erzeugt eine **Version** mit Zeitpunkt und Urheber:

| Quelle | |
|---|---|
| **Generiert**, **Neu generiert**, **Überarbeitet** | Ein Modell hat den Text geschrieben. Die Version nennt Modell und Protokoll und behält die Überlegungen (Reasoning), die dazugehörten. |
| **Autor** | Du hast den Text getippt. Eine Änderung durch einen Befehl, eine Massenaktion, einen Import oder einen Agenten wird in der Zeile der Version vermerkt (ein Agent ist gekennzeichnet). |
| **Erweiterung** | Eine Erweiterung hat den Text geändert. |
| **Zusammengeführt** | Der Text eines Abschnitts, der mit diesem zusammengeführt wurde. |
| **Wiederhergestellt** | Eine Version, die obenauf wiederhergestellt wurde, eine Kopie der Version, die sie nennt. |
| **Gespeicherte Version** | Eine Version, die du von Hand mit einem Namen gespeichert hast. |

Der Verlauf ist keine zweite Kopie des Buchs. Die Versionen werden getrennt von den Abschnitten gespeichert, sodass ein langer Verlauf die Geschichte
nicht langsamer macht, und ein Buch, das exportiert, veröffentlicht oder im Viewer gelesen wird, enthält nur den aktuellen Text.

<a id="looking-at-the-history"></a>

## Den Verlauf ansehen

Wähle **Verlauf** im Menü (☰) des Abschnitts. Die Zahl in Klammern gibt an, wie viele Versionen der Abschnitt hat. (Der Eintrag wird
nicht angeboten, solange der Text des Abschnitts bearbeitet wird, und auch nicht für einen Abschnitt, der noch nicht gespeichert ist.)

![Das Menü eines Abschnitts mit dem Eintrag Verlauf](../../images/history-part-menu.png)

![Der Verlauf eines Abschnitts: links die Versionen, rechts die ausgewählte Version mit den Änderungen](../../images/history-dialog.png)

In der Liste links steht die neueste Version oben. Jede Zeile zeigt den Zeitpunkt, die Quelle, die Anzahl der Wörter und den
Namen der Version, falls sie einen hat; die neueste Version ist mit **Aktuell** markiert: Sie ist der Text, den der Abschnitt jetzt hat. Klicke auf eine Zeile,
um diese Version rechts zu sehen. Über dem Text wählst du, womit sie verglichen wird:

| | |
|---|---|
| **Vorherige Version** | Die Änderungen gegenüber der davorliegenden Version, Wort für Wort. |
| **Aktueller Text** | Die Änderungen gegenüber dem Text, den der Abschnitt jetzt hat. |
| **Nur Text** | Der Text, wie er war, ohne Vergleich. |

Bei einer Version, die ein Modell geschrieben hat, zeigt ein aufklappbarer Block die Überlegungen (Reasoning). Eine **Wiederhergestellt**-Version nennt, von welcher Version sie
eine Kopie ist.

Auf dem Smartphone füllt der Dialog den Bildschirm: Die Versionen erscheinen als Karten über der ausgewählten Version, und es wird keine Maus benötigt.

<a id="putting-a-version-back"></a>

## Eine Version zurückholen

Es gibt zwei Wege, und sie unterscheiden sich darin, was mit den nachfolgenden Versionen geschieht:

| | |
|---|---|
| **Obenauf wiederherstellen** | Der Text der gewählten Version wird wieder zum Text des Abschnitts, und zwar als neue **Wiederhergestellt**-Version ganz oben. Nichts geht verloren: Die dazwischenliegenden Versionen bleiben in der Liste. Nutze es, um eine frühere Formulierung zurückzuholen. |
| **Bis hierher zurücksetzen** | Der Abschnitt geht zur gewählten Version zurück, und **alle neueren Versionen kommen in den Papierkorb** des Verlaufs (du wirst gefragt und erfährst, wie viele es sind). Sie können wieder aus dem Papierkorb geholt werden. Nutze es, um eine ganze Reihe von Änderungen rückgängig zu machen. |

Beides verändert den Abschnitt wie eine Bearbeitung: Die [Zusammenfassungen](summaries.md), die den alten Text beschreiben, gelten als veraltet,
Marginalia nennt dir, wie viele es sind, und der Abschnitt gilt als bearbeitet. Die Geschichte zeigt den wiederhergestellten Text sofort an.

<a id="naming-a-version"></a>

## Eine Version benennen

Eine Version mit Namen ist eine **gespeicherte Version**, und der Verlauf entfernt sie nie von selbst.

- **Version speichern** im Dialog speichert den Text, den der Abschnitt jetzt hat, mit einem Namen, den du vergibst.
- **Bezeichnung …** gibt einer vorhandenen Version einen Namen oder ändert oder entfernt ihn.

Nutze es, bevor du etwas Riskantes ausprobierst: *der Entwurf, der der Lektorin gefiel*, *vor der Kürzung des Duells*.

<a id="deleting-versions"></a>

## Versionen löschen

- **Löschen** legt eine Version in den **Papierkorb des Verlaufs**. Setze einen Haken bei **Gelöschte Versionen anzeigen**, um den Papierkorb zu sehen (die Zeilen sind
  ausgegraut); **Aus dem Papierkorb holen** setzt eine Version an ihren früheren Platz in der Liste zurück, und **Delete permanently** entfernt eine endgültig.
  Die neueste Version kann nicht gelöscht werden: Sie ist der Text des Abschnitts.
- **Papierkorb leeren** löscht alles im Papierkorb endgültig.
- **Verlauf löschen** löscht alle Versionen des Abschnitts außer der aktuellen endgültig. Der Dialog nennt, wie viele Versionen entfernt werden und
  wie viel Platz sie belegen. **Gespeicherte Versionen und die erste generierte Version behalten** (zunächst angehakt) behält die Versionen, die du benannt hast,
  und das Erste, was das Modell für den Abschnitt geschrieben hat.

![Was Verlauf löschen gleich löschen wird](../../images/history-clear.png)

Das Einstellungsmenü (⚙) der Geschichte bietet dasselbe für das ganze Buch: **Verlauf des Buchs löschen** und **Empty trash of the
history**.

![Das Einstellungsmenü der Geschichte mit den Aktionen für den Verlauf des Buchs](../../images/history-menu.png)

<a id="how-many-versions-are-kept"></a>

## Wie viele Versionen aufbewahrt werden

Ein Abschnitt behält **50 Versionen**, sofern keine Begrenzung etwas anderes vorgibt. Wenn eine neue Version eine zu viel wäre, entfernt der Verlauf
zuerst die älteste Version im Papierkorb und danach die älteste Version, die nicht im Papierkorb liegt. Versionen im Papierkorb
zählen zur Begrenzung, bis sie endgültig entfernt werden. Drei Versionen werden nie entfernt: die neueste, die mit einem Namen und
das Erste, was das Modell für den Abschnitt generiert hat (sie zählen auch nicht zur Begrenzung).

Die Begrenzung lässt sich auf vier Ebenen festlegen, und **die strengste gilt**:

| Ebene | Wo |
|---|---|
| Das Buch | **Aufbewahrte Versionen je Abschnitt** im Tab [About](managing-books.md#the-about-tab) des Buchs. |
| Die Ordner | **Aufbewahrte Versionen je Abschnitt** in den [Einstellungen des Ordners](folders.md#folder-settings); alle Ordner oberhalb des Buchs werden berücksichtigt. |
| Du | **Aufbewahrte Versionen je Abschnitt** im Tab [Settings](../account.md). |
| Der Administrator | Die [Berechtigung](../administration/permissions.md) **Version history**, eine Obergrenze für den Benutzer. |

Ein leeres Feld bedeutet, dass diese Ebene keine Begrenzung setzt. **0** bewahrt gar keinen Verlauf auf (die vorhandenen Versionen bleiben, bis du sie
löschst, aber es kommt nichts Neues hinzu). Das Feld zeigt als Hinweis die Begrenzung, die es erbt, und welche Ebene sie setzt, zum
Beispiel *Auf 20 begrenzt durch den Ordner „Novels“*. Ein Buch kann eine darüber gesetzte Begrenzung nicht erhöhen.

<a id="searching-the-old-text"></a>

## Den alten Text durchsuchen

Die Hauptsuchen betrachten nur den aktuellen Text, sodass ein alter Satz, den du geändert hast, einen Abschnitt nicht als Treffer erscheinen lässt. Um ihn zu finden,
setze einen Haken bei **Versionen einbeziehen** (zunächst aus und nicht gespeichert, damit dich eine Suche nie mit altem Text überrascht):

- in der [erweiterten Suche der Bücher](managing-books.md#advanced-search): Ein Buch wird gefunden, wenn eine frühere Version
  eines seiner Abschnitte die Wörter enthält;
- in der Suche der [Zweigansicht](branches-and-story-tree.md#searching-all-branches): Ein Abschnitt, der die Wörter nur in einer früheren Version hat, wird
  markiert, der Treffer lautet *Gefunden in der Version vom 12 Oct 2026 14:05 (Generiert)*, und **Im Verlauf anzeigen** öffnet den Verlauf des
  Abschnitts bei dieser Version.

![Ein Abschnitt, der über eine frühere Version gefunden wurde](../../images/history-search.png)

Ein Agent kann dasselbe mit dem Befehl `search-parts` und seiner Option `includeVersions` tun; jeder Treffer nennt dann, aus welcher Version
er stammt. Versionen im Papierkorb werden nicht durchsucht, und **Suchen und Ersetzen** ändert nie eine Version.

<a id="backups-copies-and-the-trash"></a>

## Backups, Kopien und der Papierkorb

- Ein [Buch-Backup](backups.md#the-history-of-the-parts) kann den Verlauf mitnehmen (**Versionsverlauf einbeziehen**,
  zunächst nicht angehakt, weil er groß sein kann). Das Wiederherstellen eines solchen Backups, als Buch oder als Kopie, bringt die Versionen zurück,
  mit ihren Namen und dem Papierkorb. Ein Backup ohne Verlauf gibt jedem Abschnitt eine erste Version.
- Ein [Duplikat eines Buchs](managing-books.md#cloning-a-book) beginnt seinen eigenen Verlauf: eine Version je Abschnitt, aus dem Text, mit dem er kopiert wurde.
- Wird ein Abschnitt oder ein Buch gelöscht, gehen seine Versionen mit; sie liegen im [Papierkorb](../trash.md), solange der Abschnitt dort liegt, und
  werden mit ihm endgültig gelöscht.
- Wird ein Abschnitt mit dem vorherigen zusammengeführt, wird der Verlauf des zusammengeführten Abschnitts entfernt; der Text erscheint im Verlauf
  des bestehenden Abschnitts als **Zusammengeführt**-Version.
<a id="books-from-before-the-history"></a>

## Bücher aus der Zeit vor dem Verlauf

Als Marginalia aktualisiert wurde, haben alle bereits vorhandenen Abschnitte ihre ersten Versionen erhalten: Ein Abschnitt, den ein Modell geschrieben hat, beginnt mit einer
**Generiert**-Version des Textes, so wie das Modell ihn geschrieben hat (mit seinem Reasoning und dem verwendeten Modell), und hat eine **Autor**-Version,
wenn du ihn seitdem bearbeitet hast; jeder andere Abschnitt beginnt mit einer **Autor**-Version. Die früheren Bearbeitungen dieser Abschnitte
sind nicht bekannt und stehen nicht in der Liste.
