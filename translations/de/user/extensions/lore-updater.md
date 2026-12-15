---
label: Lore Updater
order: 31
---

# Lore Updater

Lore-Einträge beschreiben die Welt so, wie sie war, als Sie sie geschrieben haben. Wenn die Geschichte sie verändert - der König stirbt, die Stadt fällt,
ein Geheimnis wird bekannt -, ist der Eintrag veraltet, aber ihn zu ändern würde jedes andere Buch verändern, das dasselbe
Lorebook verwendet. Der Lore Updater führt stattdessen in einem Buch **Versionen** eines Eintrags: Die Turns des Buches verwenden die Version, die
an ihrer Stelle in der Geschichte gilt, und der Eintrag selbst bleibt, wie er ist, bis Sie entscheiden, eine Version in ihn zu schreiben.

<a id="how-versions-hold"></a>

## Wie Versionen gelten

Eine Version gehört zu dem Abschnitt, nach dem sie gilt. Ein Turn verwendet die neueste Version des letzten Abschnitts vor ihm, sodass eine
Version, die bei Abschnitt 12 erstellt wurde, ab Abschnitt 13 verwendet wird, und ein Turn, der nach Abschnitt 8 geschrieben wurde, noch den älteren Text verwendet. Eine Version
kann auch ab dem Anfang des Buches gelten.

Versionen folgen den [Zweigen](../books/branches-and-story-tree.md) der Geschichte: Eine Version, die an einem Abschnitt eines anderen
Zweigs oder eines anderen Swipes erstellt wurde, bleibt erhalten, gilt aber nur, solange dieser Abschnitt im aktiven Zweig liegt. Ein Neu-Generieren oder ein Swipe verwendet
die Versionen der Abschnitte vor dem Abschnitt, den es ersetzt. Ein Eintrag ohne Version verwendet seinen eigenen Text.

Nur der Text des Eintrags hat Versionen. Ob ein Eintrag verwendet wird (sein Filter, seine Tags, der Bereich der Abschnitte), folgt weiterhin
den eigenen Einstellungen des Eintrags, und eine Suche im Inhalt verwendeter Einträge nach anderen Einträgen liest den eigenen
Text des Eintrags.

<a id="in-the-lore-tab-of-the-book"></a>

## Im Tab Lore des Buches

Der [Tab Lore](../lorebooks/entries.md#entry-details) eines Buches zeigt über dem Text eines geöffneten Eintrags an, ob das Buch
Versionen davon führt:

- Bei einem Eintrag mit Versionen zeigt das Textfeld die Version, die am Ende des aktiven Zweigs gilt. Ändern Sie sie, ändern
  Sie die Version des Buches, nicht den Eintrag: Die Änderung wird zu einer Version des letzten Abschnitts des Zweigs (oder ändert die
  Version, die dieser Abschnitt bereits hat). **Den Eintrag selbst bearbeiten** schaltet das Feld auf den eigenen Text des Eintrags um, den jedes Buch
  verwendet; **Die Version des Buchs bearbeiten** schaltet zurück.
- Bei jedem anderen Eintrag beginnt **Versionen in diesem Buch führen**, Versionen von ihm zu führen. Solange Sie seinen Text in diesem
  Buch nicht ändern, verwenden die Turns weiterhin den eigenen Text des Eintrags.

Die Seite Lorebooks des Arbeitsbereichs bearbeitet immer die Einträge selbst.

![Ein Eintrag mit einer Version im Tab Lore des Buches](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## Der Tab Lore-Aktualisierungen

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Lore-Aktualisierungen** (auf einem Smartphone in der Schublade der Geschichte).
Er listet die Einträge auf, von denen das Buch Versionen führt. Öffnen Sie einen, sehen Sie den eigenen Text des Eintrags und seine Versionen
im aktiven Zweig, die neueste zuerst; die, die die Turns gerade verwenden, ist fett. Jede Version zeigt ihren Abschnitt, ob
Sie oder das Modell sie geschrieben haben, und die Begründung des Modells.

| Schaltfläche | |
|---|---|
| **Anzeigen** | Der ganze Text der Version (oder des Eintrags). |
| **Unterschied zur vorigen Version** | Was sich gegenüber der Version davor in diesem Zweig geändert hat (bei der ersten gegenüber dem eigenen Text des Eintrags), Wort für Wort. |
| **Unterschied zum eigenen Text des Eintrags** | Was sich gegenüber dem Eintrag selbst geändert hat. |
| **Bearbeiten** | Ändert den Text der Version. |
| **In den Eintrag schreiben** | Macht die Version zum eigenen Text des Eintrags, für jedes Buch, das den Eintrag verwendet; dieses Buch führt dann keine Versionen mehr davon. Ist die Erweiterung [Lorebook VCS](lorebook-vcs.md) installiert, bleibt der vorherige Text im Verlauf des Eintrags erhalten. |
| **Löschen** | Löscht die Version. |
| **Neue Version hier** | Eine neue Version, die nach dem letzten Abschnitt des aktiven Zweigs gilt, ausgehend von dem Text, der jetzt gilt. |
| **Keine Versionen mehr führen** | Löscht die Versionen des Eintrags in diesem Buch; die Turns verwenden wieder den eigenen Text des Eintrags. |

Die Versionen, die in anderen Zweigen erstellt wurden, stehen unter **On other branches**. Das Feld oben im Tab wählt einen Eintrag des
Lorebooks des Buches (und seiner Unter-Lorebooks), von dem Versionen geführt werden sollen.

![Der Tab Lore-Aktualisierungen mit den Versionen eines Eintrags](../../images/plugin-loreupdater.png)

![Der Unterschied einer Version zum eigenen Text des Eintrags](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Die Geschichte lesen

**Die Geschichte lesen** lässt ein Modell die Abschnitte lesen, die es noch nicht gelesen hat, zusammen mit den Lore-Einträgen, die diese Abschnitte verwendet haben, und
neue Versionen der Einträge vorschlagen, die die Geschichte verändert hat. Es schreibt den ganzen neuen Text eines Eintrags im eigenen Stil des Eintrags und behält,
was noch zutrifft; Szenen, die nichts Dauerhaftes ändern (Kleidung, Stimmungen, wo jemand steht), ändern keinen Eintrag. Der Tab
zeigt, wie viele Abschnitte des aktiven Zweigs gelesen wurden, und die Antwort, während sie geschrieben wird; **Stopp** bricht sie ab.

Die Vorschläge öffnen sich zur Durchsicht: Jeder zeigt den Unterschied zum Text, der vorher galt, die Begründung des Modells und den Abschnitt.
Sie können einen Text bearbeiten, bevor Sie ihn anwenden, und abwählen, was Sie nicht wollen. **Anwenden** speichert die angehakten Texte als Versionen
ihrer Abschnitte. Die Abschnitte gelten in jedem Fall als gelesen, sodass das nächste Lesen danach weitergeht; ist die Geschichte lang, umfasst ein
Lesen so viele Abschnitte, wie das Modell auf einmal lesen kann, und der Tab sagt, wie viele noch übrig sind.

![Die Durchsicht der neuen Versionen, die ein Lesen vorschlägt](../../images/plugin-loreupdater-review.png)

Gelesen werden nur Einträge, die die Generierungen der Abschnitte verwendet haben: Abschnitte, die Sie selbst geschrieben haben oder die geschrieben wurden, bevor das Buch seine
Lore-Verwendung aufzeichnete, bringen keine Einträge mit.

**Einstellungen** im Tab wählt das Modell und das Protokoll des Lesens (leer: die des Buches) und enthält **Read from
the start**, wodurch das nächste Lesen wieder beim ersten Abschnitt beginnt. Die Anweisungen, denen das Modell folgt, sind der
**Prompt der Lore-Aktualisierung** aus den Erweiterungseinstellungen eines Buches oder eines [Ordners](../books/folders.md#where-the-settings-of-a-book-come-from)
(der Tab Prompts des Buches); ist er leer, wird der eingebaute verwendet.

<a id="taking-changes-back"></a>

## Änderungen zurücknehmen

Jede Änderung der Versionen - eine von Ihnen, eine vom Modell, eine in den Eintrag geschriebene Version - wird im
**change log** am unteren Rand des Tabs aufgelistet, und **Revert** nimmt sie zurück, solange der Text noch so ist, wie die Änderung ihn hinterlassen hat.
Jedes Lesen hinterlässt außerdem einen **checkpoint**: Wenn Sie zu ihm zurückgehen, kehren alle Versionen des Buches zu dem Stand zurück, den sie vor
diesem Lesen hatten (der jetzige Stand wird ebenfalls als checkpoint gespeichert).

<a id="storage"></a>

## Speicherung

Die Versionen, das Protokoll und wie weit das Modell gelesen hat, werden mit dem Buch gespeichert (und gehen in dessen Backups ein); die Checkpoints
sind Dateien des Buches.
