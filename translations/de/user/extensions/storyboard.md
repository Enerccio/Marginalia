---
label: Storyboard
order: 32
---

# Storyboard

Verwandle Szenen deiner Geschichte in Videoclips. Das Modell schreibt aus den Teilen, die du auswählst, ein Drehbuch und teilt es dann in Clips von bis zu etwa fünf Sekunden auf, jeweils mit einem Prompt für ein Videomodell. Storyboard erstellt die Videos nicht selbst: Du nimmst die Prompts mit in das Programm, das sie erstellt (ComfyUI, ein Online-Dienst), und bringst die fertigen Videos zurück, um die Szene der Reihe nach zu sehen.

Wähle **Storyboard** im Einstellungsmenü (⚙) des [Story-Editors](../books/story-editor.md). Das Storyboard wird zusammen mit dem Buch gespeichert und ist deshalb in den [Backups](../books/backups.md) und Kopien des Buches enthalten.

Oben wählst du das Sprachmodell und das Protokoll, die die Texte schreiben, und das **Videomodell**, das die Videos erstellen wird: Die Prompts werden in dem Stil geschrieben, den es versteht. *General* passt zu den meisten Modellen; *LTX-2* und *Wan 2.2* haben einen eigenen Stil und eine eigene Anzahl von Frames.

<a id="scenes-and-the-script"></a>

## Szenen und das Drehbuch

1. **Neue Szene** fügt eine Szene hinzu. Gib ihr einen Titel und den ersten und den letzten Teil der Geschichte, den sie zeigt.
2. **Kontext davor** und **Kontext danach** sind weitere Teile, die das Modell als Hintergrund liest, aber nicht zeigt.
3. Beschreibe die Szene, wenn du magst: was gezeigt werden soll, die Stimmung, das Tempo, was weggelassen werden soll. Die Beschreibung kann auch nur eine Passage der Teile auswählen.
4. **Drehbuch schreiben** gibt das Drehbuch als Stream aus: den Schauplatz, wer anwesend ist, und nummerierte Beats, jeweils mit Handlung, Dialog und Länge in Sekunden (0,5 bis 5). Ein Beat wird meist zu einem Clip dieser Länge. Bearbeite das Drehbuch nach Belieben, alles Weitere wird daraus erstellt.

![Das Drehbuch einer Szene](../../images/plugin-storyboard-script.png)

Das Lore des Buches, das die Szene aktiviert, bekommt das Modell ebenfalls. Die Augen-Schaltfläche zeigt die gesamte Anfrage.

Wenn du später einen Teil der Geschichte bearbeitest, zeigt dir die Szene, welche Teile sich seit dem Schreiben des Drehbuchs geändert haben. Nichts wird von selbst neu geschrieben: Schreibe das Drehbuch erneut, oder klicke auf **Passt noch**.

<a id="cast-and-look"></a>

## Besetzung und Aussehen

Ein Videomodell kennt deine Figuren nicht, und jeder Clip wird für sich erstellt. **Besetzung und Aussehen** hält für das ganze Buch fest, wie jede Figur und jeder Ort aussieht. Mit **Aus der Szene entwerfen** lässt du das Modell diejenigen aus dem Drehbuch beschreiben, die noch nicht vorhanden sind; du kannst sie bearbeiten und eigene hinzufügen.

![Besetzung und Aussehen](../../images/plugin-storyboard-cast.png)

Ein Prompt nennt sie in eckigen Klammern, zum Beispiel `[Mizuki] opens the door`. Das Videomodell erhält statt des Namens das **Aussehen** und die **Kurze Bezeichnung**, wenn der Name im selben Prompt erneut vorkommt. So wirkt sich eine Änderung des Aussehens auf alle Prompts gleichzeitig aus. Ein **Referenzbild** ist für Videomodelle gedacht, die eines annehmen; es liegt im ZIP des Exports.

## Clips

**Clips erstellen** teilt das Drehbuch in Clips auf. Sie erscheinen nacheinander, während das Modell schreibt. Wähle einen aus, um ihn zu bearbeiten: seine Länge, Einstellung, Kamera, Handlung, Licht, Figuren, Ort, Dialog und Ton, wie er endet, und den Prompt. Unter dem Prompt steht, was das Videomodell erhält.

![Die Clips einer Szene, einer davon geöffnet](../../images/plugin-storyboard-clips.png)

| Aktion | Was sie bewirkt |
|---|---|
| **Neu schreiben** | Das Modell schreibt den Clip nach deiner Anweisung neu („näher“, „sie lächelt nicht“). |
| **Teilen** | Macht aus einem Clip zwei. |
| **Mit dem nächsten verbinden** | Macht aus zwei Clips einen. Die Videos beider bleiben erhalten. |
| **Danach einfügen** | Schreibt einen neuen Clip zwischen diesem und dem nächsten. |
| **Prompt neu schreiben** | Schreibt den Prompt aus den Feldern neu, die unverändert bleiben. |
| **Rückgängig** | Nimmt die letzte Änderung durch das Modell oder die letzte Löschung zurück. Ein zweiter Klick stellt sie wieder her. |

Ziehe die Clips oder nutze die Pfeile, um ihre Reihenfolge zu ändern. Ein **Gesperrt**er Clip wird vom Modell nicht verändert und bleibt erhalten, wenn du die Clips neu erstellst.

Die Liste markiert, was nicht mehr zusammenpasst: Das Drehbuch wurde nach dem Erstellen des Clips geändert, ein Feld wurde nach dem Schreiben des Prompts geändert, ein Clip setzt einen anderen fort, der nicht mehr davor steht, der Dialog ist für den Clip zu lang, oder das Video wurde aus einem anderen Prompt erstellt.

<a id="clips-that-continue-each-other"></a>

### Clips, die einander fortsetzen

Ein Clip kann am letzten Bild des Clips davor anknüpfen. Hat dieser Clip ein Video, macht **Letztes Bild des Clips davor** dieses Bild zum **Startbild** des aktuellen Clips, für ein Videomodell, das von einem Bild ausgeht. Du kannst auch selbst ein Startbild hochladen.

<a id="taking-the-prompts-out"></a>

## Die Prompts herausholen

**Prompt kopieren** kopiert den Prompt eines Clips. **Exportieren** enthält alle, für die geöffnete Szene oder für alle Szenen: in die Zwischenablage, als Shotliste zum Lesen (Markdown), als JSON für deine Skripte und Workflows oder als ZIP mit beidem und den Bildern.

Jeder Clip hat einen kurzen **Code**, etwa `k7f3`. Behalte ihn im Namen der Videodatei: Dann findet das Video seinen Clip. Der Export schlägt einen Dateinamen mit dem Code vor.

<a id="bringing-the-videos-back"></a>

## Die Videos zurückbringen

Ziehe die Videos auf den Tab **Clips** oder klicke auf **Videos hinzufügen** (MP4, MOV, WebM oder MKV). Ein Video mit dem Code eines Clips im Namen wird diesem Clip zugeordnet; bei den anderen wählst du den Clip aus. Ein Clip kann mehrere Videos haben: Wähle das, das verwendet wird, und lösche die anderen, wenn du sie nicht brauchst.

Storyboard speichert eine kleine Vorschau jedes Videos. **Szene abspielen** spielt die Clips der Reihe nach ab; ein Clip ohne Video zeigt seinen Text so lange, wie der Clip dauert. Ein Klick springt zum nächsten Clip.

Wenn deine Administratorin oder dein Administrator einen Ort für die vollständigen Videos festgelegt hat, wird auch das Original gespeichert, und **Original abspielen** zeigt es. Bei einem verknüpften Ordner übernimmt **Nach neuen Videos suchen** die Videos, die dort mit dem Code eines Clips im Namen aufgetaucht sind.

<a id="settings"></a>

## Einstellungen

*Settings → Extension Settings → Storyboard Settings* enthält:

- einen Text, der jeder Anfrage vorangestellt wird,
- die Sprache der Prompts: standardmäßig Englisch, was die meisten Videomodelle am besten verstehen. Der Dialog bleibt in der Sprache der Geschichte,
- die Prompts für das Drehbuch, die Besetzung, die Clips und die Änderungen an einem Clip,
- für jedes Videomodell seine Bildrate, die Anzahl der Frames, die es erstellen kann, die Größe, ob es Ton erzeugt und wie es seinen Prompt haben möchte.

<a id="for-administrators"></a>

### Für Administratoren

Dieselbe Seite enthält den Speicher für die Videos, für alle auf der Installation. Lege zuerst die [Speicherorte](../administration/storage-locations.md) mit den Benutzern an, die sie verwenden dürfen.

| Einstellung | |
|---|---|
| **Hochgeladene Videos speichern in** | Ein verwalteter Speicherort für die vollständigen Videos. Ohne einen wird nur die Vorschau gespeichert. |
| **Neue Videos suchen in** | Ein verknüpfter Speicherort, zum Beispiel der Ausgabeordner von ComfyUI, und optional ein Ordner darin. |

Die Vorschauen benötigen das Programm **ffmpeg** auf dem Server, im `PATH` oder über die Umgebungsvariable `MARGINALIA_FFMPEG` benannt. Ohne es gibt es keine kleinen Vorschauen und keine letzten Bilder; ein Video wird dann unverändert gespeichert, wenn ein Speicherort festgelegt ist oder wenn es nicht größer als 10 MB ist.
