---
label: Bildgenerator
order: 13
---

# Bildgenerator

Erzeugt ein Bild für einen Abschnitt der Geschichte. Das Modell schreibt aus dem Abschnitt den Bild-Prompt, du bearbeitest ihn, ein Bild-Backend zeichnet
das Bild, du würfelst so lange neu, bis es passt, und übernimmst es – es wird zu einem Bild des Abschnitts, wie eines, das du von Hand mit *Bilder* im
Abschnittsmenü hinzufügst (es wird in der Geschichte und in den Exporten angezeigt).

Die Erweiterung erzeugt selbst keine Bilder: Sie spricht mit einem **ComfyUI**-Server oder mit einem Server mit der **OpenAI-Images-API** (die auch
von stable-diffusion.cpp, LiteLLM und vielen gehosteten Diensten gesprochen wird).

<a id="adding-a-backend"></a>

## Ein Backend hinzufügen

*Einstellungen → Extension Settings → Image Generator Settings* listet die Backends auf. Füge eines hinzu (+), fülle es aus und speichere die Seite *Einstellungen*.

| Einstellung | Was sie bewirkt |
|---|---|
| Name, Type | Der Name, der im Fenster angezeigt wird. **ComfyUI** oder **OpenAI-Images-API**. |
| Address | Die Basisadresse des Servers, zum Beispiel `http://localhost:8188` für ComfyUI. |
| Api key | Wird als Bearer-Token an den Bildserver gesendet. Er wird verschlüsselt gespeichert und nicht mehr angezeigt; gib einen neuen ein, um ihn zu ersetzen, oder wähle **Den Schlüssel entfernen**. |
| Key of the requests around the images | Wird als `Authorization: Bearer` mit jeder Anfrage [vor und nach den Bildern](#one-gpu-for-the-model-and-the-images) gesendet, die keinen eigenen `Authorization`-Header hat, zum Beispiel der Schlüssel eines LiteLLM-Proxys. Verschlüsselt gespeichert. Leer: Es wird der Api key verwendet. |
| Model | Nur OpenAI-Images-API: das `model` der Anfrage. |
| Workflow | Nur ComfyUI: ein in ComfyUI mit **Save (API Format)** gespeicherter Workflow. Schreibe `{{prompt}}`, `{{negative}}`, `{{seed}}`, `{{width}}` und `{{height}}` an die passenden Stellen und `{{lora}}` / `{{lora_strength}}` in einen LoRA-Loader, um [die LoRA im Fenster auszuwählen](#choosing-a-lora). |
| The server is on this machine or on my network | Erlaubt Adressen des lokalen Netzwerks. Lass die Option für einen Server in der Cloud ausgeschaltet: Dann kann er nicht dazu gebracht werden, deinen eigenen Rechner aufzurufen. |
| Width, Height | Womit das Fenster startet (du kannst sie dort für ein einzelnes Bild ändern). |
| Prompt form | Wie das Sprachmodell den Prompt für dieses Backend schreibt, passend zu seinem Bildmodell: **Tags** (kurze, durch Kommas getrennte Wendungen, für SDXL, Pony, Illustrious), **Descriptive sentences** (ein Absatz, für Flux, Krea, Qwen-Image, Z-Image) oder **Freier Text**, deine eigene Anweisung für den Prompt-Schreiber (sie beginnt mit der zuletzt gewählten). Ein Backend, das vor dieser Einstellung angelegt wurde, schreibt Tags oder verwendet die Anweisung, die du damals festgelegt hattest, als freien Text. Die eingebauten Anweisungen sind in deiner [Prompt-Sprache](../account.md#prompt-language) verfasst und verlangen den Bild-Prompt auf Englisch, das Bildmodelle am besten lesen. |
| Timeout | Wie lange auf ein Bild gewartet wird. |
| GPU lock | Die [GPU-Sperre](../administration/gpus.md) der GPU, auf der der Server läuft, wenn er sie sich mit dem Sprachmodell oder anderen Servern teilt; siehe [Eine GPU](#one-gpu-for-the-model-and-the-images). Wird nur angezeigt, wenn der Administrator GPU-Sperren eingerichtet hat. |

![Ein Backend in den Einstellungen](../../images/plugin-imagegenerator-settings.png)

**Verbindung testen** prüft die Adresse und den Schlüssel.

Das Panel hat außerdem zwei Texte, die ein Buch ändern kann:

- **Stil** – wird jedem Prompt vorangestellt: das Aussehen der Bilder, zum Beispiel *Aquarell, weiches Licht*. Auch dem Prompt-Schreiber wird er mitgeteilt, damit der Prompt keinen anderen Stil beschreibt.
- **Negativer Prompt** – was die Bilder nicht zeigen dürfen. Ein Turbo-Modell, das ohne Guidance (CFG 1) läuft, ignoriert ihn. Der negative
  Prompt, den ein Backend vorher hatte, wird beim ersten Öffnen des Panels hierhin übernommen.

Was du im Panel festlegst, ist dein Standard. Ein Buch (sein Tab *Prompts*) oder ein [Ordner](../books/folders.md) kann unter
*Extension Settings → Image Generator* eigene Werte festlegen; ein Buch verwendet seine eigenen, sonst die des nächstgelegenen Ordners, sonst deine.

<a id="making-an-image"></a>

## Ein Bild erzeugen

![Bild generieren im Menü eines Abschnitts](../../images/plugin-imagegenerator-menu.png)

1. Wähle im Menü eines Abschnitts **Bild generieren**. Noch wird nichts an ein Modell gesendet: Trage zuerst ein, woran sich der Prompt-Schreiber halten soll, und klicke dann auf **Den Prompt mit dem Modell schreiben** (oder drücke <kbd>Ctrl+Enter</kbd> in *Details*). Das Modell des Fensters (standardmäßig das des Buchs, die letzte Wahl wird gemerkt) schreibt den Prompt des Abschnitts; du kannst es mit **Abbrechen** stoppen, den Prompt ändern, ihn selbst schreiben oder erneut schreiben lassen. Diese Angaben gelten nur für das Schreiben des Prompts, nicht für das Bild selbst:
   - **Lorebook-Einträge senden** – die Einträge des Lorebooks des Buchs (und seiner Unter-Lorebooks) gehen wie bei einer Generierung an das Modell, damit es weiß, wie die Figuren und Orte aussehen. Ein Eintrag wird gesendet, wenn seine Filter im Abschnitt gefunden werden: in seinem Text, den Anweisungen, der Szenerie, dem Blickwinkel und den anwesenden Figuren, oder in deinen *Details*. Einträge, die immer aktiv sind, kommen ebenfalls mit. Es passen nur so viele hinein, wie der Kontext des Modells erlaubt (ein Hinweis nennt, wie viele weggelassen wurden). Die Wahl wird gemerkt.
   - **Details** – was das Bild zeigen muss oder wie es aussehen soll (*nachts, Nahaufnahme ihres Gesichts, das rote Kleid*); der Prompt-Schreiber hält sich daran. Sie gelten nur für dieses Fenster.
2. Wähle das Backend und klicke auf **Generieren**. Das Bild wird aus dem **Prompt** mit vorangestelltem **Stil** und dem **Negativen Prompt** erzeugt; beide beginnen mit den Werten des Buchs (oder deinem Standard), und eine Änderung gilt nur für dieses Fenster (der Stil wird auch dem Prompt-Schreiber mitgeteilt). Die Größe beginnt mit der des Backends und kann für dieses Fenster geändert werden.
3. Das Bild erscheint. **Neu würfeln** erzeugt ein weiteres mit einem neuen Seed, **Verwerfen** verwirft es, **Übernehmen** fügt es dem Abschnitt hinzu und schließt das Fenster. **Abbrechen** stoppt ein Bild, das gerade erzeugt wird (ComfyUI wird angewiesen, den Auftrag abzubrechen).

![Das Fenster mit dem vom Modell geschriebenen Prompt](../../images/plugin-imagegenerator-prompt.png)

![Das Bild, mit Übernehmen, Verwerfen und Neu würfeln](../../images/plugin-imagegenerator.png)

Der geöffnete Abschnitt zeigt das neue Bild sofort unter seinem Text.

Das Fenster merkt sich, was du für jeden Abschnitt verwendet hast: Details, Stil, Negativer Prompt, Prompt und Größe werden beim Schreiben des Prompts und beim Generieren mit dem Abschnitt gespeichert, und wenn du das Fenster das nächste Mal für diesen Abschnitt öffnest, startet es damit. Ein Abschnitt, für den du noch nie ein Bild erzeugt hast, beginnt mit dem Stil und dem Negativen Prompt des Buchs.

<a id="choosing-a-lora"></a>

## Eine LoRA auswählen

Eine LoRA ist eine kleine Erweiterung des Bildmodells, meist für einen Stil. Mit ComfyUI kannst du sie im Fenster auswählen, statt den Workflow für jede einzelne neu zu speichern:

1. Schreibe im exportierten Workflow `{{lora}}` als `lora_name` des LoRA-Loaders (*Load LoRA*, `LoraLoaderModelOnly` oder
   `LoraLoader`) und `{{lora_strength}}` als seine Stärke (`strength_model`; bei `LoraLoader` auch `strength_clip`).
2. Das Fenster zeigt dann **LoRA** mit den LoRA-Dateien des Servers (seinem Ordner `models/loras`) und **LoRA-Stärke**. Du kannst auch den Namen einer Datei eingeben, die die Liste nicht anzeigt.
3. **Keine** (eine leere LoRA) nimmt die LoRA-Loader aus dem Workflow heraus, sodass das Bild ohne sie erzeugt wird.

Die LoRA und die Stärke, mit denen du generierst, werden für das Backend gemerkt und sind beim nächsten Mal wieder da. Ebenso die Liste: Ein Server, der sich die GPU teilt, läuft beim Öffnen des Fensters oft nicht (die Anfragen vor dem ersten Bild starten ihn), deshalb bietet das Fenster die LoRAs an, die der Server zuletzt aufgelistet hat, und fragt nach dem ersten Bild erneut. Nur wenn die Liste noch nie abgefragt werden konnte, weist ein Hinweis darauf hin, dass die LoRAs nicht gelesen werden konnten; du kannst trotzdem den Namen einer Datei eingeben.
<a id="one-gpu-for-the-model-and-the-images"></a>

## Eine GPU für das Modell und die Bilder

Bei nur einer kleinen GPU können das Sprachmodell und das Bildmodell nicht gleichzeitig geladen sein. Der Administrator richtet das einmalig für
jedes Modell und jeden Server auf dieser GPU ein, unter [Admin → GPUs](../administration/gpus.md): eine **GPU-Sperre** für das Sprachmodell und eine für
den Bildserver, jeweils mit den Anfragen, die es laden und die GPU davon freigeben. Wähle die Sperre des Bildservers unter **GPU-Sperre** des
Backends aus (und die Sperre des Sprachmodells in dessen [KI-Einstellungen](../inference-providers.md)).

Jedes Bild kommt dann auf der GPU der Reihe nach dran:

- Ist die GPU bereits mit dem Bildserver geladen, startet das Bild sofort; zwischen Rerolls wird nichts entladen.
- Hält sie das Sprachmodell (oder einen anderen Server), wartet das Bild, bis das Modell geantwortet hat, die Sperre des Modells die GPU freigibt
  und die Sperre des Bildservers sie lädt.
- Zwischen den Bildern wird nichts gehalten: Ob du das Fenster schließt, einklappst oder offen lässt, es bleibt keine GPU belegt. Die nächste Anfrage an das
  Sprachmodell gibt die GPU vom Bildserver von selbst frei, und der Bildserver bleibt bis dahin geladen.

Das Fenster zeigt *Generating the image*, solange es auf seinen Zug wartet.

**Anfragen vor und nach jedem Bild.** Ein Backend kann außerdem zwei eigene Listen mit Anfragen haben, die innerhalb der Sperre um jedes
Bild herum ausgeführt werden: **Vor jedem Bild** und **Nach jedem Bild**. Das Freigeben der GPU gehört zur GPU-Sperre; nutze diese Listen für alles andere, was der
Server rund um ein Bild braucht. Jede Liste wird eine Anfrage nach der anderen abgearbeitet (**Eine Anfrage hinzufügen** fügt eine hinzu, der Papierkorb entfernt eine). Jede
Anfrage hat eine Adresse, eine Methode (standardmäßig `POST`), Header (`Name: value`, einen pro Zeile), einen Body, ein **timeout** (leer: 60 Sekunden,
höchstens 600) und **Wait afterwards** (Sekunden Pause nach der Antwort). Die Header werden verschlüsselt gespeichert, genau wie der API-Schlüssel.

Schlägt eine Anfrage der *Vorher*-Liste fehl, werden die übrigen nicht ausgeführt und das Bild wird abgebrochen (die Meldung nennt die fehlgeschlagene Anfrage: *Request 2
of 3: ...*). Die *Nachher*-Liste wird **vollständig** abgearbeitet, egal was mit einer ihrer Anfragen passiert; ein Fehler wird im Log der
Erweiterung vermerkt, das Bild bleibt erhalten. Ein Backend, das mit der einzelnen Anfrage einer früheren Version gespeichert wurde, zeigt diese als erste Anfrage der
Liste.

Backends, die gespeichert wurden, bevor es GPU-Sperren gab, verlieren ihre Einstellungen **GPU (name)** und **Release after idle**: Wähle stattdessen eine GPU-Sperre aus und verschiebe
Anfragen, die die GPU freigegeben haben (das Entladen des Sprachmodells, `POST <address>/free` von ComfyUI), in die Schritte der Sperren.

<a id="what-is-not-done"></a>

## Was nicht umgesetzt ist

- Backends gehören einzelnen Nutzern, nicht einzelnen Büchern.
