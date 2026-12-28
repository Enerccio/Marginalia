---
label: Lore Updater
order: 31
---

# Lore Updater

Lore-Einträge beschreiben die Welt so, wie sie war, als du sie geschrieben hast. Wenn die Geschichte sie verändert – der König stirbt, die Stadt fällt, ein Geheimnis wird bekannt –, ist der Eintrag veraltet. Ihn zu ändern würde aber jedes andere Buch verändern, das dasselbe Lorebook verwendet. Der Lore Updater führt stattdessen in einem Buch **Versionen** eines Eintrags: Die Turns des Buchs verwenden die Version, die an ihrer Stelle in der Geschichte gilt, und der Eintrag selbst bleibt unverändert, bis du entscheidest, eine Version in ihn zu schreiben.

<a id="how-versions-hold"></a>

## Wie Versionen gelten

Eine Version gehört zu dem Teil, nach dem sie gilt. Ein Turn verwendet die neueste Version des letzten Teils vor ihm. Eine Version, die bei Teil 12 erstellt wurde, wird also ab Teil 13 verwendet, und ein Turn, der nach Teil 8 geschrieben wurde, verwendet weiterhin den älteren Text. Eine Version kann auch ab dem Anfang des Buchs gelten.

Versionen folgen den [Verzweigungen](../books/branches-and-story-tree.md) der Geschichte: Eine Version, die bei einem Teil einer anderen Verzweigung oder eines anderen Swipes erstellt wurde, bleibt erhalten, gilt aber nur, solange dieser Teil auf der aktiven Verzweigung liegt. Eine Neugenerierung oder ein Swipe verwendet die Versionen der Teile vor dem Teil, den er ersetzt. Ein Eintrag ohne Version verwendet seinen eigenen Text.

Die [Kurzfassung](../lorebooks/entries.md#short-versions) eines Eintrags gehört dem Eintrag selbst und hat keine Versionen; wenn das Modell den Eintrag öffnet, erhält es die Version des Buchs.

Nur der Text des Eintrags hat Versionen: bei einem Eintrag mit [Abschnitten](../lorebooks/entries.md#sections) der Text seines ersten Abschnitts. Ob ein Eintrag verwendet wird (sein Filter, seine Tags, der Bereich der Teile), richtet sich weiterhin nach den eigenen Einstellungen des Eintrags, und eine Suche im Inhalt verwendeter Einträge nach weiteren Einträgen liest den eigenen Text des Eintrags.

<a id="in-the-lore-tab-of-the-book"></a>

## Im Lore-Tab des Buchs

Der [Lore-Tab](../lorebooks/entries.md#entry-details) eines Buchs zeigt oberhalb des Textes eines geöffneten Eintrags, ob das Buch Versionen davon führt (bei Abschnitten, solange der erste Abschnitt geöffnet ist):

- Bei einem Eintrag mit Versionen zeigt das Textfeld die Version, die am Ende der aktiven Verzweigung gilt. Wenn du sie änderst, änderst du die Version des Buchs, nicht den Eintrag: Die Änderung wird zu einer Version des letzten Teils der Verzweigung (oder ändert die Version, die dieser Teil schon hat). **Den Eintrag selbst bearbeiten** schaltet das Feld auf den eigenen Text des Eintrags um, den jedes Buch verwendet; **Die Version des Buchs bearbeiten** schaltet zurück.
- Bei jedem anderen Eintrag beginnst du mit **Versionen in diesem Buch führen**, Versionen davon zu führen. Solange du seinen Text in diesem Buch nicht änderst, verwenden die Turns weiterhin den eigenen Text des Eintrags.

Die Seite „Lorebooks“ des Arbeitsbereichs bearbeitet immer die Einträge selbst.

![Ein Eintrag mit einer Version im Lore-Tab des Buchs](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## Der Tab „Lore updates“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Lore-Aktualisierungen** (auf dem Smartphone in der Schublade der Geschichte). Er listet die Einträge auf, von denen das Buch Versionen führt. Wenn du einen öffnest, siehst du den eigenen Text des Eintrags und seine Versionen auf der aktiven Verzweigung, die neueste zuerst; die, die die Turns gerade verwenden, ist fett gedruckt. Jede Version zeigt ihren Teil, ob du oder das Modell sie geschrieben hat, und die Begründung des Modells.

| Button | |
|---|---|
| **Anzeigen** | Der vollständige Text der Version (oder des Eintrags). |
| **Unterschied zur vorigen Version** | Was sich gegenüber der Version davor auf dieser Verzweigung geändert hat (bei der ersten gegenüber dem eigenen Text des Eintrags), Wort für Wort. |
| **Unterschied zum eigenen Text des Eintrags** | Was sich gegenüber dem Eintrag selbst geändert hat. |
| **Bearbeiten** | Ändert den Text der Version. |
| **In den Eintrag schreiben** | Macht die Version zum eigenen Text des Eintrags, für jedes Buch, das den Eintrag verwendet; dieses Buch führt dann keine Versionen mehr davon. Ist die Erweiterung [Lorebook VCS](lorebook-vcs.md) installiert, bleibt der vorherige Text im Verlauf des Eintrags erhalten. |
| **Löschen** | Löscht die Version. |
| **Neue Version hier** | Eine neue Version, die nach dem letzten Teil der aktiven Verzweigung gilt, ausgehend vom Text, der jetzt gilt. |
| **Keine Versionen mehr führen** | Löscht die Versionen des Eintrags in diesem Buch; die Turns verwenden wieder den eigenen Text des Eintrags. |

Die Versionen, die auf anderen Verzweigungen erstellt wurden, stehen unter **On other branches**. Das Feld oben im Tab wählt einen Eintrag aus dem Lorebook des Buchs (und seinen Unter-Lorebooks) aus, von dem Versionen geführt werden sollen.

![Der Tab „Lore-Aktualisierungen“ mit den Versionen eines Eintrags](../../images/plugin-loreupdater.png)

![Der Unterschied einer Version zum eigenen Text des Eintrags](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Die Geschichte lesen

**Die Geschichte lesen** lässt ein Modell die Teile lesen, die es noch nicht gelesen hat, zusammen mit den Lore-Einträgen, die diese Teile verwendet haben, und neue Versionen der Einträge vorschlagen, die die Geschichte verändert hat. Es schreibt den vollständigen neuen Text eines Eintrags im eigenen Stil des Eintrags und behält, was weiterhin zutrifft; Szenen, die nichts Dauerhaftes ändern (Kleidung, Stimmungen, wo jemand steht), ändern keinen Eintrag. Der Tab zeigt, wie viele Teile der aktiven Verzweigung gelesen wurden, und die Antwort, während sie geschrieben wird; **Stopp** bricht sie ab.

Die Vorschläge öffnen sich zur Durchsicht: Jeder zeigt den Unterschied zum Text, der vorher galt, die Begründung des Modells und den Teil. Du kannst einen Text bearbeiten, bevor du ihn übernimmst, und abwählen, was du nicht möchtest. **Anwenden** speichert die angehakten Texte als Versionen ihrer Teile. Die Teile gelten in jedem Fall als gelesen, sodass das nächste Lesen danach fortfährt; bei einer langen Geschichte liest ein Durchgang so viele Teile, wie das Modell auf einmal lesen kann, und der Tab sagt, wie viele noch übrig sind.

![Die Durchsicht der neuen Versionen, die ein Lesedurchgang vorschlägt](../../images/plugin-loreupdater-review.png)

Gelesen werden nur Einträge, die die Generierungen der Teile verwendet haben: Teile, die du selbst geschrieben hast oder die geschrieben wurden, bevor das Buch seine Lore-Nutzung aufzeichnete, bringen keine Einträge mit.

**Einstellungen** im Tab wählt das Modell und das Protokoll des Lesens (leer: das des Buchs) und enthält **Read from the start**, womit das nächste Lesen wieder beim ersten Teil beginnt. Die Anweisungen, denen das Modell folgt, sind der **Prompt der Lore-Aktualisierung** in den Erweiterungseinstellungen eines Buchs oder eines [Ordners](../books/folders.md#where-the-settings-of-a-book-come-from) (der Prompts-Tab des Buchs); ist er leer, wird der eingebaute verwendet.

<a id="taking-changes-back"></a>

## Änderungen zurücknehmen

Jede Änderung der Versionen – eine, die du gemacht hast, eine, die das Modell gemacht hat, eine in den Eintrag geschriebene Version – wird im **Änderungsprotokoll** unten im Tab aufgelistet, und **Revert** nimmt sie zurück, solange der Text noch so ist, wie die Änderung ihn hinterlassen hat. Jedes Lesen hinterlässt außerdem einen **Checkpoint**: Wenn du zu ihm zurückgehst, kehren alle Versionen des Buchs zu dem Stand vor diesem Lesen zurück (der jetzige Stand wird ebenfalls als Checkpoint aufbewahrt).

<a id="storage"></a>

## Speicherung

Die Versionen, das Protokoll und der Stand, bis zu dem das Modell gelesen hat, werden mit dem Buch gespeichert (und gehen in seine Backups ein); die Checkpoints sind Dateien des Buchs.
