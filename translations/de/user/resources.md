---
label: Ressourcen
order: 960
icon: image
---

# Ressourcen

Der Tab **Ressourcen** listet die Dateien auf, die du in Marginalia hochgeladen hast: die
[Bilder der Abschnitte](books/story-editor.md#images) deiner Bücher und das Audio, das Erweiterungen wie das
[Hörbuch](extensions/audiobook.md) dort ablegen. In diesem Tab findest du eine Datei wieder, kannst Audio anhören, Dateien herunterladen, sie durch eine bessere ersetzen, ohne die Bücher anzufassen, die sie verwenden, und alles wegwerfen, was du nicht mehr brauchst.

![Der Tab Ressourcen](../images/resources-tab.png)

Die Dateien sind danach gruppiert, wovon sie verwendet werden: Jede Zeile der Tabelle ist ein Objekt (zum Beispiel ein Abschnitt eines Buches, `ChatMessage #123`) mit der Anzahl seiner Dateien, ihrer Gesamtgröße und dem Datum der neuesten. Klicke auf den Pfeil in der Zeile, um das Objekt zu öffnen und seine Dateien zu sehen. Die Tabelle lädt beim Scrollen und beim Öffnen einer Gruppe nach, damit sie auch bei Tausenden von Dateien schnell bleibt. Klicke auf eine Spaltenüberschrift, um danach zu sortieren; die Gruppen und die Dateien darin folgen der Sortierung. Standardmäßig stehen die neuesten zuerst.

| Zeile / Spalte | |
|---|---|
| **Verwendet von** | Das Objekt, dem die Dateien hinzugefügt wurden. *nichts* fasst die Dateien zusammen, die von nichts verwendet werden. *(gone)* hinter dem Namen bedeutet, dass das Objekt gelöscht wurde oder nicht mehr existiert; die Dateien werden wahrscheinlich nicht mehr gebraucht: Die [Bereinigung](administration/cleanup.md) durch den Administrator entfernt sie, sobald nichts anderes sie mehr verwendet. Innerhalb einer Gruppe: eine kleine Vorschau eines Bildes und der Name der Datei, wie sie hochgeladen wurde. |
| **Typ** | Der Typ der Datei, z. B. `image/png`. *Externe Datei* kennzeichnet eine Datei, die nicht im Datenordner liegt, sondern in einem [Speicherort](administration/storage-locations.md) des Administrators; sie lässt sich nicht öffnen, solange dieser Datenträger nicht verfügbar ist. |
| **Größe** | Die Größe der Datei, bei einer Gruppe die Summe ihrer Dateien. |
| **Erstellt** | Wann die Datei hochgeladen wurde, bei einer Gruppe die neueste Datei. |

Zur Erinnerung: Ein Bild funktioniert weiter, auch nachdem der Abschnitt, dem es hinzugefügt wurde, verschwunden ist, und dasselbe Bild kann von mehreren Abschnitten verwendet werden (zum Beispiel, wenn du die Geschichte [verzweigst](books/branches-and-story-tree.md): Die Verzweigung hat dieselben Bilder wie der Abschnitt, aus dem sie entstanden ist); die Bereinigung behält eine Datei, solange noch ein Abschnitt sie verwendet.

<a id="play"></a>

## Abspielen

Eine Datei eines Audiotyps (`audio/mpeg`, `audio/wav` ...) hat vor den übrigen Schaltflächen eine Schaltfläche **Abspielen** (Dreieck). Sie spielt die Datei direkt auf der Seite ab; die Schaltfläche wird während der Wiedergabe zu **Pausieren** und wieder zu Abspielen, wenn du sie stoppst oder das Audio zu Ende ist. Es spielt immer nur eine Datei gleichzeitig: Wenn du eine andere startest, wird die laufende angehalten.

<a id="download"></a>

## Herunterladen

Die Schaltfläche zum Herunterladen (Pfeil nach unten) in der Zeile speichert die Datei auf deinem Computer.

<a id="replace-the-content"></a>

## Inhalt ersetzen

Die Schaltfläche zum Hochladen in der Zeile öffnet einen Dialog, in dem du eine neue Datei auswählst. Der neue Inhalt wird als neue Datei gespeichert und der Eintrag verweist nun darauf, sodass **alles, was den Eintrag verwendet, den neuen Inhalt zeigt**; du musst die Abschnitte nicht ändern. Nutze das, um ein Bild gegen eine bessere Version auszutauschen oder einen falschen Upload zu korrigieren.

- Ein Bild kann nur durch ein Bild ersetzt werden (PNG, JPEG, GIF oder WebP, bis zu 10 MB, wie beim
  [Hinzufügen von Bildern](books/story-editor.md#images)).
- Der Name des Eintrags wird zum Namen der neuen Datei.
- Die vorherige Datei wird nicht aus dem Datenordner gelöscht, siehe [unten](#what-delete-does).
- Die neue Datei einer externen Datei wird im Datenordner gespeichert; die externe Datei bleibt unverändert.

![Den Inhalt einer Ressource ersetzen](../images/resources-replace.png)

<a id="deleting"></a>

## Löschen

Die Papierkorb-Schaltfläche in der Zeile löscht eine Datei. Um mehrere zu löschen, hake sie in der ersten Spalte an und wähle über der Tabelle **Ausgewählte löschen**. Wenn du eine Gruppe (eine Zeile eines Objekts) anhakst, werden alle ihre Dateien gelöscht. Das Kontrollkästchen in der Kopfzeile wählt alle Gruppen aus. Marginalia fragt nach, bevor es löscht.

<a id="what-delete-does"></a>

### Was beim Löschen passiert

- Die Datei verschwindet aus der Tabelle und aus den Abschnitten, die sie verwenden: Ein Abschnitt zeigt dann einfach kein Bild mehr. Text, Zusammenfassungen und Exporte des Abschnitts bleiben unverändert.
- Der Eintrag wird nur **als gelöscht markiert**. Die [Bereinigung](administration/cleanup.md) in der Administration entfernt ihn endgültig aus der Datenbank.
- **Die Datei bleibt im Datenordner** (`data/<your login>/images`), auch nach der Bereinigung. Das Löschen einer Ressource gibt also von sich aus keinen Speicherplatz frei: Ein Administrator entfernt die Dateien, die nichts mehr verwendet, im Tab [Resource Files](administration/resource-files.md) der Administration.
- Bis die Bereinigung den Eintrag entfernt, kannst du ihn aus dem [Papierkorb](trash.md) zurückholen: Die Datei liegt noch im Datenordner, das Bild funktioniert also wieder. Nach der Bereinigung enthält den Eintrag nur noch ein zuvor angelegtes [Backup der gesamten Datenbank](administration/database-backups.md); die Datei selbst liegt weiterhin im Ordner.
