---
label: Instruction Exporter
order: 12
---

# Instruction Exporter

Kopiert die Anweisungen der Geschichte samt Szenenumgebung, POV-Figur und anwesenden Figuren in die Zwischenablage.

<a id="how-it-works"></a>

## Funktionsweise

Die Erweiterung fügt dem Einstellungsmenü (⚙) des [Story-Editors](../books/story-editor.md) den Eintrag **Anweisungen exportieren** hinzu.
Sie geht die Abschnitte des aktiven Zweigs durch, vom ersten Abschnitt bis zum aktuellen Ende der Geschichte, sammelt die Felder,
aus denen jeder Abschnitt generiert wurde, und kopiert sie als einen zusammenhängenden Text. Jedes ausgefüllte Feld wird als sein Name, gefolgt von einem
Doppelpunkt, und seinem Inhalt in der nächsten Zeile geschrieben; die Abschnitte sind durch eine Leerzeile getrennt, in der Reihenfolge der Geschichte:

![Anweisungen exportieren im Einstellungsmenü](../../images/plugin-instructionexporter.png)

```
Scene Setting:
A harbour town at dawn
POV Character:
Mara
Present Characters:
Mara, the harbourmaster
Instructions:
Mara arrives and is questioned.

Scene Setting:
...
```

Leere Felder werden weggelassen, ebenso Abschnitte, in denen nichts ausgefüllt ist. Du kannst den Text überall einfügen – um die Handlungsskizze
des Buchs aufzubewahren, um die Anweisungen in einem anderen Buch wiederzuverwenden oder um sie an jemand anderen weiterzugeben.

<a id="usage"></a>

## Verwendung

Es gibt nichts zu konfigurieren. Öffne ein Buch und wähle im Einstellungsmenü *Anweisungen exportieren*; eine Meldung bestätigt,
dass der Text in der Zwischenablage liegt. Ist in keinem dieser Felder des Zweigs etwas ausgefüllt, wird nichts kopiert, und du wirst darauf hingewiesen.

Exportiert wird nur der aktive Zweig – um einen anderen zu exportieren, wechsle zuerst zu ihm.

!!!
Browser erlauben einer Seite nur dann, in die Zwischenablage zu schreiben, wenn sie über `https://` oder auf `localhost` geöffnet wird. Über einfaches
`http://` auf einer anderen Adresse hat der Eintrag keine Wirkung.
!!!
