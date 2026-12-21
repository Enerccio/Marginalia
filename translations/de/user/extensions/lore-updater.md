---
label: Lore-Aktualisierer
order: 31
---

# Lore-Aktualisierer

Lore-Einträge beschreiben die Welt so, wie sie war, als du sie geschrieben hast. Wenn sich die Geschichte ändert – der König stirbt, die Stadt fällt,
ein Geheimnis wird bekannt –, ist der Eintrag veraltet, aber ihn zu ändern, würde jedes andere Buch ändern, das dasselbe
Lorebook verwendet. Der Lore-Aktualisierer führt stattdessen **Versionen** eines Eintrags in einem einzelnen Buch: Die Züge des Buchs verwenden die Version, die
an ihrer Stelle in der Geschichte gilt, und der Eintrag selbst bleibt, wie er ist, bis du dich entscheidest, eine Version in ihn zu schreiben.

<a id="how-versions-hold"></a>

## Wie Versionen gelten

Eine Version gehört zu dem Teil, nach dem sie gilt. Ein Zug verwendet die neueste Version des letzten Teils vor ihm. Eine
bei Teil 12 erstellte Version wird also ab Teil 13 verwendet, und ein nach Teil 8 geschriebener Zug verwendet noch den älteren Text. Eine Version
kann auch ab dem Anfang des Buchs gelten.

Versionen folgen den [Zweigen](../books/branches-and-story-tree.md) der Geschichte: Eine Version, die bei einem Teil eines anderen
Zweigs oder eines anderen Swipes erstellt wurde, bleibt erhalten, gilt aber nur, solange dieser Teil auf dem aktiven Zweig liegt. Eine Neugenerierung oder ein Swipe verwendet
die Versionen der Teile vor dem Teil, den sie bzw. er ersetzt. Ein Eintrag ohne Version verwendet seinen eigenen Text.

Nur der Text des Eintrags hat Versionen: bei einem Eintrag mit [Abschnitten](../lorebooks/entries.md#sections) der Text seines ersten
Abschnitts. Ob ein Eintrag verwendet wird (sein Filter, seine Tags, der Bereich der Teile), richtet sich weiterhin
nach den eigenen Einstellungen des Eintrags, und eine Suche im Inhalt verwendeter Einträge nach anderen Einträgen liest den eigenen
Text des Eintrags.

<a id="in-the-lore-tab-of-the-book"></a>

## Im Lore-Tab des Buchs

Der [Lore-Tab](../lorebooks/entries.md#entry-details) eines Buchs zeigt über dem Text eines geöffneten Eintrags an, ob das Buch
Versionen davon führt (bei Abschnitten, während der erste Abschnitt geöffnet ist):

- Bei einem Eintrag mit Versionen zeigt das Textfeld die Version, die am Ende des aktiven Zweigs gilt. Wenn du es änderst,
  änderst du die Version des Buchs, nicht den Eintrag: Die Änderung wird zu einer Version des letzten Teils des Zweigs (oder ändert die
  Version, die dieser Teil bereits hat). **Den Eintrag selbst bearbeiten** schaltet das Feld auf den eigenen Text des Eintrags um, den jedes Buch
  verwendet; **Die Version des Buchs bearbeiten** schaltet zurück.
- Bei jedem anderen Eintrag beginnt **Versionen in diesem Buch führen** damit, Versionen davon zu führen. Bis du seinen Text in diesem
  Buch änderst, verwenden die Züge weiterhin den eigenen Text des Eintrags.

Die Seite Lorebooks des Arbeitsbereichs bearbeitet immer die Einträge selbst.

![Ein Eintrag mit einer Version im Lore-Tab des Buchs](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## Der Tab Lore-Aktualisierungen

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Lore-Aktualisierungen** (auf dem Smartphone im Drawer
der Geschichte). Er listet die Einträge auf, von denen das Buch Versionen führt. Öffnest du einen, siehst du den eigenen Text des Eintrags und seine Versionen
auf dem aktiven Zweig, die neueste zuerst; diejenige, die die Züge jetzt verwenden, ist fett. Jede Version zeigt ihren Teil, ob du
oder das Modell sie geschrieben hat, und die Begründung des Modells.

| Schaltfläche | |
|---|---|
| **Anzeigen** | Der ganze Text der Version (oder des Eintrags). |
| **Unterschied zur vorigen Version** | Was sich gegenüber der vorherigen Version auf diesem Zweig geändert hat (oder bei der ersten gegenüber dem eigenen Text des Eintrags), Wort für Wort. |
| **Unterschied zum eigenen Text des Eintrags** | Was sich gegenüber dem Eintrag selbst geändert hat. |
| **Bearbeiten** | Ändert den Text der Version. |
| **In den Eintrag schreiben** | Macht die Version zum eigenen Text des Eintrags, für jedes Buch, das den Eintrag verwendet; dieses Buch führt dann keine Versionen mehr davon. Ist die Erweiterung [Lorebook VCS](lorebook-vcs.md) installiert, bleibt der vorherige Text in der Historie des Eintrags erhalten. |
| **Löschen** | Löscht die Version. |
| **Neue Version hier** | Eine neue Version, die nach dem letzten Teil des aktiven Zweigs gilt, ausgehend von dem Text, der jetzt gilt. |
| **Keine Versionen mehr führen** | Löscht die Versionen des Eintrags in diesem Buch; die Züge verwenden wieder den eigenen Text des Eintrags. |

Die auf anderen Zweigen erstellten Versionen stehen unter **On other branches**. Im Feld oben im Tab wählst du einen Eintrag aus dem
Lorebook des Buchs (und seinen Unter-Lorebooks), von dem Versionen geführt werden sollen.

![Der Tab Lore-Aktualisierungen mit den Versionen eines Eintrags](../../images/plugin-loreupdater.png)

![Der Unterschied einer Version zum eigenen Text des Eintrags](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Die Geschichte lesen

**Die Geschichte lesen** lässt ein Modell die Teile lesen, die es noch nicht gelesen hat, zusammen mit den Lore-Einträgen, die diese Teile verwendet haben, und neue
Versionen der Einträge vorschlagen, die die Geschichte verändert hat. Es schreibt den gesamten neuen Text eines Eintrags im Stil des Eintrags und behält bei,
was noch zutrifft; Szenen, die nichts Dauerhaftes ändern (Kleidung, Stimmungen, wo jemand steht), ändern keinen Eintrag. Der Tab
zeigt, wie viele Teile des aktiven Zweigs gelesen wurden, und die Antwort, während sie geschrieben wird; **Stopp** bricht ab.

Die Vorschläge öffnen sich zur Prüfung: Jeder zeigt den Unterschied zum zuvor geltenden Text, die Begründung des Modells und den Teil.
Du kannst einen Text bearbeiten, bevor du ihn anwendest, und abwählen, was du nicht möchtest. **Anwenden** speichert die ausgewählten Texte als Versionen
ihrer Teile. Die Teile gelten in beiden Fällen als gelesen, sodass das nächste Lesen nach ihnen weitermacht; wenn die Geschichte lang ist, nimmt ein
Lesen so viele Teile, wie das Modell auf einmal lesen kann, und der Tab gibt an, wie viele noch übrig sind.

![Die Prüfung der neuen Versionen, die ein Lesen vorschlägt](../../images/plugin-loreupdater-review.png)

Gelesen werden nur Einträge, die bei den Generierungen der Teile verwendet wurden: Teile, die du selbst geschrieben hast oder die geschrieben wurden, bevor das Buch seine
Lore-Nutzung aufgezeichnet hat, bringen keine Einträge mit.

**Einstellungen** im Tab wählt das Modell und das Protokoll des Lesens (leer: die des Buchs) und enthält **Read from
the start**, wodurch das nächste Lesen wieder beim ersten Teil beginnt. Die Anweisungen, denen das Modell folgt, sind der
**Prompt der Lore-Aktualisierung** in den Erweiterungseinstellungen eines Buchs oder eines [Ordners](../books/folders.md#where-the-settings-of-a-book-come-from)
(der Tab Prompts des Buchs); ist er leer, wird der eingebaute verwendet.

<a id="taking-changes-back"></a>

## Änderungen zurücknehmen

Jede Änderung an den Versionen – eine von dir, eine vom Modell, eine in den Eintrag geschriebene Version – ist im
**change log** unten im Tab aufgeführt, und **Revert** nimmt sie zurück, solange der Text noch so ist, wie die Änderung ihn hinterlassen hat.
Jedes Lesen hinterlässt außerdem einen **checkpoint**: Kehrst du zu ihm zurück, werden alle Versionen des Buchs auf den Stand vor
diesem Lesen zurückgesetzt (ihr jetziger Stand wird ebenfalls als checkpoint gespeichert).

<a id="storage"></a>

## Speicherung

Die Versionen, das Protokoll und wie weit das Modell gelesen hat, werden mit dem Buch gespeichert (und sind in seinen Backups enthalten); die checkpoints
sind Dateien des Buchs.
