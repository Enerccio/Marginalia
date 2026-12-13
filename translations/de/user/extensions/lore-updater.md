---
label: Lore Updater
order: 31
---

# Lore Updater

Lore-Einträge beschreiben die Welt so, wie sie war, als Sie sie geschrieben haben. Wenn die Geschichte sie verändert – der König stirbt, die Stadt fällt, ein Geheimnis wird bekannt –, ist der Eintrag veraltet. Ihn zu ändern würde aber jedes andere Buch verändern, das dasselbe Lorebook verwendet. Der Lore Updater führt stattdessen in einem Buch **Versionen** eines Eintrags: Die Abschnitte des Buches verwenden die Version, die an ihrer Stelle in der Geschichte gilt, und der Eintrag selbst bleibt unverändert, bis Sie entscheiden, eine Version in ihn zu schreiben.

<a id="how-versions-hold"></a>

## Wie Versionen gelten

Eine Version gehört zu dem Teil, nach dem sie gilt. Ein Turn verwendet die neueste Version des letzten Teils vor ihm. Eine Version, die bei Teil 12 erstellt wurde, wird also ab Teil 13 verwendet, und ein Turn, der nach Teil 8 geschrieben wurde, verwendet weiterhin den älteren Text. Eine Version kann auch ab dem Anfang des Buches gelten.

Versionen folgen den [Verzweigungen](../books/branches-and-story-tree.md) der Geschichte: Eine Version, die bei einem Teil einer anderen Verzweigung oder eines anderen Swipes erstellt wurde, bleibt erhalten, gilt aber nur, solange dieser Teil auf der aktiven Verzweigung liegt. Eine Neugenerierung oder ein Swipe verwendet die Versionen der Teile vor dem Teil, den sie ersetzen. Ein Eintrag ohne Version verwendet seinen eigenen Text.

Nur der Text des Eintrags hat Versionen. Ob ein Eintrag verwendet wird (sein Filter, seine Tags, der Bereich der Teile), richtet sich weiterhin nach den eigenen Einstellungen des Eintrags, und eine Suche im Inhalt verwendeter Einträge nach anderen Einträgen liest den eigenen Text des Eintrags.

<a id="in-the-lore-tab-of-the-book"></a>

## Im Tab „Lore“ des Buches

Der [Tab „Lore“](../lorebooks/entries.md#entry-details) eines Buches zeigt über dem Text eines geöffneten Eintrags an, ob das Buch Versionen davon führt:

- Bei einem Eintrag mit Versionen zeigt das Textfeld die Version, die am Ende der aktiven Verzweigung gilt. Wenn Sie sie ändern, ändern Sie die Version des Buches, nicht den Eintrag: Die Änderung wird zu einer Version des letzten Teils der Verzweigung (oder ändert die Version, die dieser Teil bereits hat). **Edit the entry itself** schaltet das Feld auf den eigenen Text des Eintrags um, den jedes Buch verwendet; **Edit the book's version** schaltet zurück.
- Bei jedem anderen Eintrag beginnt **Keep versions in this book**, Versionen davon zu führen. Solange Sie seinen Text in diesem Buch nicht ändern, verwenden die Abschnitte weiterhin den eigenen Text des Eintrags.

Die Seite „Lorebooks“ des Arbeitsbereichs bearbeitet immer die Einträge selbst.

<a id="the-lore-updates-tab"></a>

## Der Tab „Lore updates“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Lore updates** (auf dem Smartphone in der Schublade der Geschichte). Er listet die Einträge auf, von denen das Buch Versionen führt. Wenn Sie einen öffnen, sehen Sie den eigenen Text des Eintrags und seine Versionen auf der aktiven Verzweigung, die neueste zuerst; die Version, die die Abschnitte gerade verwenden, steht fett. Jede Version zeigt ihren Teil, ob Sie oder das Modell sie geschrieben haben, und die Begründung des Modells.

| Button | |
|---|---|
| **Show** | Der gesamte Text der Version (oder des Eintrags). |
| **Difference from the previous version** | Was sich gegenüber der vorherigen Version auf dieser Verzweigung geändert hat (bei der ersten gegenüber dem eigenen Text des Eintrags), Wort für Wort. |
| **Difference from the entry's own text** | Was sich gegenüber dem Eintrag selbst geändert hat. |
| **Edit** | Ändert den Text der Version. |
| **Write into the entry** | Macht die Version zum eigenen Text des Eintrags, für jedes Buch, das den Eintrag verwendet; dieses Buch führt dann keine Versionen mehr davon. Ist die Erweiterung [Lorebook VCS](lorebook-vcs.md) installiert, bleibt der vorherige Text in der Historie des Eintrags erhalten. |
| **Delete** | Löscht die Version. |
| **New version here** | Eine neue Version, die nach dem letzten Teil der aktiven Verzweigung gilt und mit dem Text beginnt, der jetzt gilt. |
| **Stop keeping versions** | Löscht die Versionen des Eintrags in diesem Buch; die Abschnitte verwenden wieder den eigenen Text des Eintrags. |

Die Versionen, die auf anderen Verzweigungen erstellt wurden, stehen unter **On other branches**. Das Feld oben im Tab wählt einen Eintrag des Lorebooks des Buches (und seiner Unter-Lorebooks) aus, von dem Versionen geführt werden sollen.

<a id="reading-the-story"></a>

## Die Geschichte lesen

**Read the story** lässt ein Modell die Teile lesen, die es noch nicht gelesen hat, zusammen mit den Lore-Einträgen, die diese Teile verwendet haben, und neue Versionen der Einträge vorschlagen, die die Geschichte verändert hat. Es schreibt den gesamten neuen Text eines Eintrags im eigenen Stil des Eintrags und behält, was noch gilt; Szenen, die nichts Dauerhaftes ändern (Kleidung, Stimmungen, wo jemand steht), ändern keinen Eintrag. Der Tab zeigt, wie viele Teile der aktiven Verzweigung gelesen wurden, und die Antwort, während sie geschrieben wird; **Stop** bricht sie ab.

Die Vorschläge öffnen sich zur Prüfung: Jeder zeigt den Unterschied zum Text, der vorher galt, die Begründung des Modells und den Teil. Sie können einen Text bearbeiten, bevor Sie ihn übernehmen, und abwählen, was Sie nicht möchten. **Apply** speichert die ausgewählten Texte als Versionen ihrer Teile. Die Teile gelten in jedem Fall als gelesen, sodass das nächste Lesen danach weitergeht; bei einer langen Geschichte umfasst ein Lesedurchgang so viele Teile, wie das Modell auf einmal lesen kann, und der Tab zeigt an, wie viele noch übrig sind.

Gelesen werden nur Einträge, die die Generierungen der Teile verwendet haben: Teile, die Sie selbst geschrieben haben oder die geschrieben wurden, bevor das Buch seine Lore-Nutzung aufzeichnete, liefern keine Einträge.

**Settings** im Tab wählt das Modell und das Protokoll des Lesens (leer: die des Buches) und enthält **Read from the start**, wodurch das nächste Lesen wieder beim ersten Teil beginnt. Die Anweisungen, denen das Modell folgt, sind der **Lore update prompt** in den Erweiterungseinstellungen eines Buches oder eines [Ordners](../books/folders.md#where-the-settings-of-a-book-come-from) (Tab „Prompts“ des Buches); ist er leer, wird der eingebaute verwendet.

<a id="taking-changes-back"></a>

## Änderungen zurücknehmen

Jede Änderung der Versionen – eine von Ihnen, eine vom Modell, eine in den Eintrag geschriebene Version – steht im **Änderungsprotokoll** am Ende des Tabs, und **Revert** nimmt sie zurück, solange der Text noch so ist, wie die Änderung ihn hinterlassen hat. Jedes Lesen hinterlässt außerdem einen **Checkpoint**: Wenn Sie zu ihm zurückgehen, kehren alle Versionen des Buches zu dem Stand vor diesem Lesen zurück (der jetzige Stand wird ebenfalls als Checkpoint gesichert).

<a id="storage"></a>

## Speicherung

Die Versionen, das Protokoll und wie weit das Modell gelesen hat, werden mit dem Buch gespeichert (und gehen in dessen Backups ein); die Checkpoints sind Dateien des Buches.
