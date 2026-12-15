---
label: Lore Updater
order: 31
---

# Lore Updater

Lore-Einträge beschreiben die Welt so, wie sie war, als Sie sie geschrieben haben. Wenn die Geschichte sie verändert - der König stirbt, die Stadt fällt,
ein Geheimnis wird bekannt -, ist der Eintrag veraltet, aber ihn zu ändern würde jedes andere Buch ändern, das dasselbe
Lorebook verwendet. Der Lore Updater führt stattdessen in einem Buch **Versionen** eines Eintrags: Die Turns des Buches verwenden die Version, die
an ihrer Stelle in der Geschichte gilt, und der Eintrag selbst bleibt unverändert, bis Sie entscheiden, eine Version in ihn zu schreiben.

<a id="how-versions-hold"></a>

## Wie Versionen gelten

Eine Version gehört zu dem Teil, nach dem sie gilt. Ein Turn verwendet die neueste Version des letzten Teils vor ihm; eine
Version, die bei Teil 12 angelegt wurde, gilt also ab Teil 13, und ein Turn, der nach Teil 8 geschrieben wurde, verwendet noch den älteren Text. Eine Version
kann auch ab dem Anfang des Buches gelten.

Versionen folgen den [Verzweigungen](../books/branches-and-story-tree.md) der Geschichte: Eine Version, die bei einem Teil einer anderen
Verzweigung oder eines anderen Swipes angelegt wurde, bleibt erhalten, gilt aber nur, solange dieser Teil auf der aktiven Verzweigung liegt. Ein Neugenerieren oder ein Swipe verwendet
die Versionen der Teile vor dem Teil, den es ersetzt. Ein Eintrag ohne Version verwendet seinen eigenen Text.

Nur der Text des Eintrags hat Versionen. Ob ein Eintrag verwendet wird (sein Filter, seine Tags, der Bereich der Teile), richtet sich
weiterhin nach den eigenen Einstellungen des Eintrags, und eine Suche im Inhalt verwendeter Einträge nach anderen Einträgen liest den eigenen
Text des Eintrags.

<a id="in-the-lore-tab-of-the-book"></a>

## Im Lore-Tab des Buches

Der [Lore-Tab](../lorebooks/entries.md#entry-details) eines Buches zeigt über dem Text eines geöffneten Eintrags an, ob das Buch
Versionen davon führt:

- Bei einem Eintrag mit Versionen zeigt das Textfeld die Version, die am Ende der aktiven Verzweigung gilt. Wenn Sie sie ändern,
  ändern Sie die Version des Buches, nicht den Eintrag: Die Änderung wird zu einer Version des letzten Teils der Verzweigung (oder ändert die
  Version, die dieser Teil bereits hat). **Edit the entry itself** schaltet das Feld auf den eigenen Text des Eintrags um, den jedes Buch
  verwendet; **Edit the book's version** schaltet zurück.
- Bei jedem anderen Eintrag beginnt **Keep versions in this book**, Versionen davon zu führen. Solange Sie seinen Text in diesem
  Buch nicht ändern, verwenden die Turns weiterhin den eigenen Text des Eintrags.

Die Seite Lorebooks des Arbeitsbereichs bearbeitet immer die Einträge selbst.

![Ein Eintrag mit einer Version im Lore-Tab des Buches](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## Der Tab Lore updates

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Lore updates** (auf einem Smartphone in der Schublade der
Geschichte). Er listet die Einträge auf, von denen das Buch Versionen führt. Öffnen Sie einen, sehen Sie den eigenen Text des Eintrags und seine Versionen
auf der aktiven Verzweigung, die neueste zuerst; die, die die Turns gerade verwenden, ist fett gesetzt. Jede Version zeigt ihren Teil, ob
Sie oder das Modell sie geschrieben haben, und die Begründung des Modells.

| Button | |
|---|---|
| **Show** | Der ganze Text der Version (oder des Eintrags). |
| **Difference from the previous version** | Was sich gegenüber der Version davor auf dieser Verzweigung geändert hat (bei der ersten gegenüber dem eigenen Text des Eintrags), Wort für Wort. |
| **Difference from the entry's own text** | Was sich gegenüber dem Eintrag selbst geändert hat. |
| **Edit** | Ändert den Text der Version. |
| **Write into the entry** | Macht die Version zum eigenen Text des Eintrags, für jedes Buch, das den Eintrag verwendet; dieses Buch führt dann keine Versionen mehr davon. Ist die Erweiterung [Lorebook VCS](lorebook-vcs.md) installiert, bleibt der vorherige Text in der Historie des Eintrags erhalten. |
| **Delete** | Löscht die Version. |
| **New version here** | Eine neue Version, die nach dem letzten Teil der aktiven Verzweigung gilt, ausgehend vom Text, der jetzt gilt. |
| **Stop keeping versions** | Löscht die Versionen des Eintrags in diesem Buch; die Turns verwenden wieder den eigenen Text des Eintrags. |

Die Versionen, die auf anderen Verzweigungen angelegt wurden, stehen unter **On other branches**. Das Feld oben im Tab wählt einen Eintrag des
Lorebooks des Buches (und seiner Unter-Lorebooks) aus, von dem Versionen geführt werden sollen.

![Der Tab Lore updates mit den Versionen eines Eintrags](../../images/plugin-loreupdater.png)

![Der Unterschied einer Version zum eigenen Text des Eintrags](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Die Geschichte lesen

**Read the story** lässt ein Modell die Teile lesen, die es noch nicht gelesen hat, zusammen mit den Lore-Einträgen, die diese Teile verwendet haben, und
neue Versionen der Einträge vorschlagen, die die Geschichte verändert hat. Es schreibt den vollständigen neuen Text eines Eintrags im eigenen Stil des Eintrags und behält,
was weiterhin zutrifft; Szenen, die nichts Bleibendes ändern (Kleidung, Stimmungen, wo jemand steht), ändern keinen Eintrag. Der Tab
zeigt, wie viele Teile der aktiven Verzweigung gelesen wurden, und die Antwort, während sie geschrieben wird; **Stop** bricht sie ab.

Die Vorschläge öffnen sich zur Prüfung: Jeder zeigt den Unterschied zum Text, der vorher galt, die Begründung des Modells und den Teil.
Sie können einen Text bearbeiten, bevor Sie ihn übernehmen, und abwählen, was Sie nicht möchten. **Apply** speichert die markierten Texte als Versionen
ihrer Teile. Die Teile gelten in jedem Fall als gelesen, sodass die nächste Lesung danach weitermacht; bei einer langen Geschichte liest eine
Lesung so viele Teile, wie das Modell auf einmal lesen kann, und der Tab sagt, wie viele noch übrig sind.

![Die Prüfung der neuen Versionen, die eine Lesung vorschlägt](../../images/plugin-loreupdater-review.png)

Gelesen werden nur Einträge, die die Generierungen der Teile verwendet haben: Teile, die Sie selbst geschrieben haben oder die geschrieben wurden, bevor das Buch seine
Lore-Verwendung aufgezeichnet hat, bringen keine Einträge mit.

**Settings** im Tab wählt das Modell und das Protokoll der Lesung (leer: die des Buches) und enthält **Read from
the start**, wodurch die nächste Lesung wieder beim ersten Teil beginnt. Die Anweisungen, denen das Modell folgt, sind der
**Lore update prompt** in den Erweiterungseinstellungen eines Buches oder eines [Ordners](../books/folders.md#where-the-settings-of-a-book-come-from)
(der Tab Prompts des Buches); ist er leer, wird der eingebaute verwendet.

<a id="taking-changes-back"></a>

## Änderungen zurücknehmen

Jede Änderung der Versionen - eine von Ihnen, eine vom Modell, eine in den Eintrag geschriebene Version - wird im
**change log** unten im Tab aufgelistet, und **Revert** nimmt sie zurück, solange der Text noch so ist, wie ihn die Änderung hinterlassen hat.
Jede Lesung hinterlässt außerdem einen **checkpoint**: Wenn Sie dorthin zurückgehen, kehren alle Versionen des Buches zu dem Stand vor
dieser Lesung zurück (der aktuelle Stand wird ebenfalls als Checkpoint gesichert).

<a id="storage"></a>

## Speicherung

Die Versionen, das Log und wie weit das Modell gelesen hat, werden mit dem Buch gespeichert (und gehen in seine Backups ein); die Checkpoints
sind Dateien des Buches.
