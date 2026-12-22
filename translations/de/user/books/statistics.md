---
label: Schreibstatistik
order: 75
---

# Schreibstatistik

Marginalia zählt mit, was mit deinen Büchern geschieht, Tag für Tag: wie viele Wörter du geschrieben hast und wie viele die Modelle, wie lange du geschrieben hast, wie viele Tokens an die Modelle gesendet wurden und wie groß das Buch geworden ist. Das Fenster **Statistik** zeigt dir das für ein Buch oder für alle zusammen, als Zahlen, als Diagramme und als **Kalender** der Tage, an denen du gearbeitet hast, mit deiner **Serie** und einem **Tagesziel**.

Die Zahlen sind nur für dich: Jedes Konto sieht nur seine eigenen Bücher. Die Zählung beginnt mit Version 1.6.0; was davor geschah, wird so gut es geht [aus dem Verlauf der Abschnitte rekonstruiert](#days-before-the-statistics).

<a id="opening-the-window"></a>

## Das Fenster öffnen

- **Ein Buch:** Im Einstellungsmenü (die Zahnräder unter der Geschichte) findest du **Statistik**. Das Fenster zählt dieses Buch.
- **Alle Bücher:** In der Bücherliste findest du **Statistik** im Menü **Verwalten**. Das Fenster addiert alle deine Bücher und hat zwei weitere Tabs, **Bücher** und **Nach Buch**.

Beide Fenster funktionieren gleich. Oben wählst du den **Zeitraum** (*Heute*, *Gestern*, *Letzte 7 Tage*, *Letzte 30 Tage*, *Dieser Monat*, *Gesamte Zeit* oder *Benutzerdefiniert* mit einem Datum bei **Von** und **Bis**) und **Gezählt für**: **Alle**, **Ich** (du und die Modelle, die du beauftragt hast) oder **Agenten** (was [Agenten](../agents.md) getan haben, das wird getrennt geführt). Die Tage sind die Tage nach der Uhr des Servers.

![Die Statistik eines Buches: die Tage](../../images/statistics-book.png)

Unter der Auswahl stehen die Summen des Zeitraums, darunter die Tabs.

<a id="what-is-counted"></a>

## Was gezählt wird

| | |
|---|---|
| **Geschriebene Wörter** | Wörter, die du selbst geschrieben hast: der Text, den du in einem Abschnitt, im Geschichteneditor oder an anderer Stelle beim Bearbeiten eines Abschnitts getippt hast. |
| **Generierte Wörter** | Wörter, die die Modelle für das Buch geschrieben haben. |
| **Entfernte Wörter** | Wörter, die verschwunden sind: Text, den du aus einem Abschnitt gelöscht hast, oder ein Abschnitt, den du gelöscht hast. |
| **Erstellte Abschnitte**, **Gelöschte Abschnitte**, **Bearbeitungen** | Wie viele Abschnitte erstellt und gelöscht wurden und wie oft du einen geänderten Abschnitt gespeichert hast. |
| **Gesendete Tokens**, **Generierte Tokens**, **Anfragen** | Was für dieses Buch an die Modelle gegangen ist (jedes Mal der gesamte Prompt) und was zurückkam, und wie viele Anfragen dafür nötig waren. |
| **Offen** | Wie lange das Buch auf deinem Bildschirm geöffnet war. |
| **Bearbeiten** | Wie lange du in einem Abschnitt getippt hast. Eine längere Pause hält die Uhr an. |
| **Generierung läuft** | Wie lange ein Modell für das Buch gearbeitet hat. |
| **Laufende Agenten** | Wie lange ein Agent am Buch gearbeitet hat. |
| **Growth** | Wie viel größer (oder kleiner) das Buch über den Zeitraum geworden ist, in Wörtern. |

Die Zeiten sind die echte Uhrzeit. Wenn zwei Bücher gleichzeitig offen sind oder drei Agenten gleichzeitig laufen, zählt die Summe diese Zeitspanne nur einmal, sodass die Zeilen der Bücher zusammen mehr ergeben können als die Summe (das Fenster weist darauf hin). Die Wörter und Tokens addieren sich dagegen.

Das Importieren eines Buches oder eines Textes (ein Archiv, ein Chat aus SillyTavern), das Kopieren eines Buches und das Wiederherstellen eines Backups zählen nichts: Der Text wurde nicht hier geschrieben. Was die Agenten tun, wird auf ihrer Seite gezählt (**Agenten**), und zwar für das ursprüngliche Buch, obwohl sie an einer Kopie arbeiten; dazu gehört auch Arbeit, die verworfen oder nie in das Buch übernommen wurde.

<a id="the-tabs"></a>

## Die Tabs

| Tab | |
|---|---|
| **Tage** | Eine Zeile für jeden Tag, an dem etwas war: alle oben genannten Zahlen, der neueste Tag zuerst. Klicke auf eine Spaltenüberschrift, um zu sortieren. |
| **Wörter** | Ein Diagramm der geschriebenen, generierten und entfernten Wörter pro Tag. Ein langer Zeitraum wird nach Woche oder Monat zusammengefasst. |
| **Zeit** | Ein Diagramm der Stunden, in denen das Buch offen war, du bearbeitet hast, generiert wurde und ein Agent lief. |
| **Tokens** | Ein Diagramm der gesendeten und generierten Tokens. |
| **Größe** | Die Größe des Buches am Ende jedes Tages und wie stark es an jedem Tag gewachsen ist, in **Wörtern** oder in **Tokens**. |
| **Bücher** | (alle Bücher) Eine Zeile für jedes Buch, auch für die im [Papierkorb](../trash.md) und die nicht mehr vorhandenen, mit Ordner, Zahlen, Zeit und Wachstum sowie seinem Anteil. **Gelöschte Bücher anzeigen** blendet die Bücher im Papierkorb und die nicht mehr vorhandenen ein oder aus. Ein Klick auf ein Buch öffnet es. |
| **Nach Buch** | (alle Bücher) Die Bücher als Balken, nach der Zahl, die du bei **Diagramm nach** wählst. Die zehn größten werden angezeigt, die übrigen bilden einen Balken, *Sonstiges*. |
| **Kalender** | Die Tage, an denen du gearbeitet hast, deine Serien und dein Ziel, siehe unten. |

![Die Zeit pro Tag](../../images/statistics-time.png)

Die Größe eines Buches wird einen Moment nach einer Änderung gemessen, anhand der Wörter und Tokens, die die Abschnitte gespeichert haben. Die Tokens eines alten Abschnitts sind die, die beim Schreiben gezählt wurden, daher ändert ein Wechsel des Modells des Buches keine Zahl.

<a id="the-calendar"></a>

## Der Kalender

Der Tab **Kalender** zeigt für jeden Tag des letzten Jahres ein kleines Quadrat (53 Wochen, auf dem Handy 16), eine Woche pro Spalte, der neueste Tag unten rechts in der Ecke und mit einem Rahmen markiert. Je dunkler das Quadrat, desto mehr hast du an diesem Tag geschafft. Wenn du den Mauszeiger über einen Tag hältst, siehst du das Datum, die Wörter, die du geschrieben hast, die Zeit, die du bearbeitet hast, und wann du zuletzt daran warst (ein `~` steht hinter einem Tag, der aus dem Verlauf rekonstruiert wurde).

![Der Kalender aller Bücher mit dem Tagesziel](../../images/statistics-global-calendar.png)

Ein Tag zählt als **Tag mit Arbeit daran**, wenn du Wörter geschrieben, einen Abschnitt bearbeitet, einen Abschnitt erstellt oder Zeit mit Bearbeiten verbracht hast. Was die Agenten getan haben, nur generierte Wörter und das Öffnen eines Buches zählen nicht: Der Kalender handelt von *deinem* Schreiben. Ein Quadrat, das nur ein wenig dunkler ist als ein leeres, ist ein Tag, an dem du gearbeitet, aber wenig geschrieben hast.

Mit **Geschriebene Wörter** oder **Bearbeiten** (Minuten der Bearbeitung) wählst du, wonach die Quadrate schattiert werden. Der Kalender zeigt immer die letzten Wochen, unabhängig vom **Zeitraum**, der darüber gewählt ist.

Über dem Kalender:

| | |
|---|---|
| **Aktuelle Serie (Tage)** | Die Tage in Folge, an denen du gearbeitet hast, von heute zurückgezählt. Ein heutiger Tag, an dem du noch nicht gearbeitet hast, unterbricht sie nicht: Die Serie wird dann ab gestern gezählt. |
| **Längste Serie (Tage)** | Die längste Folge von Tagen am Stück, aus der gesamten Zeit. |
| **Tage mit Arbeit daran** | An wie vielen der angezeigten Tage du gearbeitet hast. |
| **Zielserie (Tage)**, **Längste Zielserie (Tage)** | Wie die obigen Serien, für Tage, die dein Tagesziel erreicht haben (wenn du eines festgelegt hast, im Fenster aller Bücher). |

<a id="the-daily-goal"></a>

### Das Tagesziel

Lege ein Ziel im Tab **Einstellungen** fest, in den allgemeinen Einstellungen:

| Feld | |
|---|---|
| **Tagesziel: geschriebene Wörter** | Die Wörter, die du an einem Tag schreibst, über alle deine Bücher. Wörter, die die Modelle generieren, zählen nicht. |
| **Tagesziel: Minuten Bearbeitung** | Die Minuten, die du an einem Tag bearbeitest, über alle deine Bücher. |

![Die Ziele in den Einstellungen](../../images/settings-daily-goal.png)

Lass ein Feld leer, wenn du kein Ziel haben möchtest. Sind beide gesetzt, erreicht ein Tag das Ziel, wenn er **beide** erreicht. Das Fenster mit **allen Büchern** zeigt dann als zwei Balken, wie weit du heute bist (*Heute: 310 von 500 Wörtern*), die Schattierung des Kalenders richtet sich nach dem Ziel (ein Tag, der es erreicht hat, ist am dunkelsten), und die **Zielserie** zählt die Tage, die es erreicht haben. Ohne Ziel richtet sich die Schattierung nach deinem arbeitsreichsten Tag im Kalender. Das Fenster eines einzelnen Buches hat kein Ziel (ein Ziel über alle Bücher sagt für eines davon wenig aus): Seine Quadrate werden im Verhältnis zum arbeitsreichsten Tag dieses Buches schattiert.

Hat ein Tag keine aufgezeichnete Zeit (siehe unten) und der Kalender ist nach **Bearbeiten** schattiert, wird er nur als Tag markiert, an dem gearbeitet wurde.

![Die Statistik aller Bücher auf einem Handy](../../images/phone-statistics.png)

<a id="days-before-the-statistics"></a>

## Tage vor der Statistik

Vor Version 1.6.0 wurde keine Statistik geführt. Beim Update hat Marginalia die früheren Tage aus dem Verlauf der Abschnitte rekonstruiert: Die erste Fassung eines Abschnitts ist ein erstellter Abschnitt mit den Wörtern, die er hatte, eine spätere ist eine Bearbeitung, und ein Abschnitt, der nicht mehr da ist, ist eine Löschung. Diese Tage sind eine Schätzung. Sie sind in der Liste der Tage mit einem `~` markiert, und das Fenster sagt dir, wie viele es sind; die Tokens eines rekonstruierten Tages sind nur ein Mindestwert. Die **Zeit** lässt sich nicht rekonstruieren, weil sie niemand aufgezeichnet hat: Das Fenster nennt den Tag, ab dem sie aufgezeichnet wird (*Die Zeit wird aufgezeichnet ab ...*), die Tage davor zeigen einen Strich und fehlen im Zeitdiagramm. Der **Kalender** zählt einen rekonstruierten Tag wie jeden anderen als Tag mit Arbeit.
<a id="privacy-clearing-not-recording-keeping-less"></a>

## Datenschutz: löschen, nicht erfassen, weniger aufbewahren

Die Statistik zeigt, wann du an einem Buch gearbeitet hast und wie lange, und sie speichert Namen und Ordner jedes Buchs, auch von Büchern, die du gelöscht hast. Sie gehört dir, und du entscheidest, was davon übrig bleibt.

![Schreibstatistik erfassen und Statistik aufbewahren für, in den Einstellungen](../../images/settings-statistics-privacy.png)

- **Die Statistik dieses Buchs löschen** (Schaltfläche im Fenster eines Buchs) und **Die gesamte Statistik löschen** (im Fenster aller Bücher) löschen die Zählungen, die Zeiten und die Größen nach einer Rückfrage endgültig. Die Bücher selbst werden nicht verändert. Danach wird weitergezählt, bei null beginnend.
- In der Liste der Bücher hat ein Buch, das im Papierkorb liegt oder nicht mehr existiert, die Schaltfläche **Vergessen**, die nur seine Statistik löscht.
- **Schreibstatistik erfassen** in den [Einstellungen](../account.md) schaltet das Zählen für deine Bücher aus. Was bereits erfasst wurde, bleibt, bis du es löschst; das Fenster weist darauf hin, dass nichts Neues gezählt wird. Eine Administratorin oder ein Administrator kann das Erfassen auch für alle ausschalten, mit demselben Hinweis.
- **Keep statistics for (months)** in den Einstellungen löscht die Tage, die älter sind, einmal am Tag und beim Speichern. Leer oder 0 behält alles. Der Administrator kann eine Grenze für alle festlegen, und es gilt die kürzere von beiden. Von den Größen eines Buchs bleibt die letzte vor der Grenze erhalten, damit das Wachstum des ersten aufbewahrten Tages noch berechnet werden kann.

Der [Administrator](../administration/statistics.md) kann die Statistik eines Benutzers oder aller Benutzer löschen.

<a id="commands"></a>

## Befehle

Zwei [Befehle](../commands/index.md) lesen dieselben Zahlen: `/get-book-statistics [range] [side]` für das geöffnete Buch, Tag für Tag, und `/get-statistics [range] [by] [side]` für alle deine Bücher, nach Tag oder nach Buch. Der Zeitraum ist `today`, `yesterday`, `last-7-days`, `last-30-days`, `this-month`, `all-time`, ein Tag (`2026-03-14`) oder zwei Tage (`2026-03-01..2026-03-14`). Auch ein [Agent](../agents.md) kann sie verwenden.
