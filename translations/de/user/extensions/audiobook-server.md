---
label: Den Sprachserver einrichten
order: 28
---

# Den Sprachserver für das Hörbuch einrichten

Die Erweiterung [Hörbuch](audiobook.md) braucht einen **Chatterbox-TTS-Server** ([devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server),
FastAPI, MIT-Lizenz), den sie über HTTP erreichen kann. Diese Seite behandelt die Serverseite. Was hier steht, wurde auf einem einzigen Rechner ausprobiert (eine AMD Radeon AI PRO R9700
mit 32 GB, LiteLLM vor allem anderen, `llama-server` im Router-Modus); deine Hardware und dein Proxy brauchen eventuell andere Werte.

<a id="which-setup-is-yours"></a>

## Welche Einrichtung passt zu dir?

| Deine Situation | Was zu tun ist |
|---|---|
| Der Sprachserver läuft auf **einem anderen Rechner**, auf der CPU oder auf einer Grafikkarte, die **neben dem Sprachmodell** noch Platz hat | Starte den Server, trage seine Adresse in ein Backend ein und **wähle keine GPU-Sperre**. Mehr ist nicht nötig. |
| Der Sprachserver und das Sprachmodell **teilen sich eine Grafikkarte** und passen nicht gleichzeitig darauf | Du brauchst eine [GPU-Sperre](../administration/gpus.md): Ihre **Acquire**-Schritte geben die Karte frei und starten den Sprachserver, ihre **Release**-Schritte stoppen ihn. Der Rest dieser Seite. |
| Das Sprachmodell ist ein Cloud-Modell | Es gibt nichts freizugeben: Lass den Sprachserver laufen, wo du möchtest, und wähle keine GPU-Sperre. |

Also: **Ja, Pre- und Post-Requests werden nur gebraucht, wenn sich die beiden Modelle eine GPU abwechselnd teilen.** Sie sorgen für den Wechsel: Das Plugin führt
sie einmal rund um einen *Stapel* aus (alles, was du mit einem Klick gestartet hast), nicht rund um jeden einzelnen Teil.

<a id="1-the-speech-server"></a>

## 1. Der Sprachserver

Starte den Chatterbox-TTS-Server in einem Container (oder aus dem Quellcode), sodass `GET /api/model-info` antwortet. Wichtig ist Folgendes:

- **Das Modell.** Turbo (`chatterbox-turbo`) ist die Voreinstellung der Erweiterung und klang in den Tests am besten; das mehrsprachige Modell brauchst du nur für Text in einer anderen Sprache als der des Buches. Das Modell wird in der `config.yaml` des Servers eingestellt
  (oder über `POST /save_settings` und `POST /restart_server`). Das *Sprachmodell* des Backends muss das Modell sein, das der Server nach den Acquire-Schritten seiner GPU-Sperre geladen hat.
- **Für Japanisch braucht das Image `pykakasi`.** Ohne dieses Paket schreibt der Server ins Log *pykakasi not available - Japanese text processing skipped* und liest Kanji falsch vor. Füge `RUN python3 -m pip install --no-cache-dir pykakasi` zu seinem Dockerfile hinzu (vor `COPY . .`). Dasselbe stille Überspringen gibt es bei den Paketen für Hebräisch, Russisch und Chinesisch.
- **Stimmen** sind Dateien im Ordner `reference_audio/` des Servers (binde ihn ein, damit sie erhalten bleiben). Die Erweiterung lädt die Clips deiner Sprecher vor einem Stapel selbst hoch (`POST /upload_reference`), unter einem Namen, der aus dem Hash des Clips gebildet wird. Der Server hat keinen Löschaufruf: Die Clips sammeln sich dort an.
- Der Server hat **keine Authentifizierung**. Veröffentliche seinen Port nicht; setze einen Proxy davor, wenn er nicht in einem privaten Netzwerk steht.
- `restart: "no"` für einen Container, den etwas anderes bei Bedarf startet. `restart: unless-stopped` startet ihn beim Hochfahren und belegt die Karte unnötig.

Trage im Backend (*Settings → Extension Settings → Audiobook Settings*) seine Adresse ein, setze bei Bedarf den Haken bei *Der Server steht auf diesem Rechner oder in meinem Netzwerk* und klicke auf **Verbindung testen**: Du möchtest *the server answers, the model is loaded* sehen.
Die Erweiterung spricht mit `/tts` (dem vollständigen Satz an Parametern: Stimme, Sprache, Exaggeration, CFG-Gewicht, Temperatur, Geschwindigkeit, Seed) und `GET /api/model-info`, `/get_predefined_voices`, `/get_reference_files`, `/upload_reference`. Steht ein Proxy zwischen dir und dem Server, muss er all das durchlassen.

## Higgs Audio v3 in ComfyUI

Ein Backend mit dem Sprachmodell **Higgs Audio v3 in ComfyUI** spricht mit einem [ComfyUI](https://github.com/comfyanonymous/ComfyUI) mit den Nodes der
[TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite), nicht mit dem Chatterbox-TTS-Server. Seine Adresse ist die von ComfyUI (zum Beispiel
`http://gpu-server:8188`). Es wurde auf derselben AMD R9700 im Image `yanwk/comfyui-boot:rocm` eingerichtet.

1. **Installiere die Suite** in den Ordner `custom_nodes` von ComfyUI (`git clone https://github.com/diodiogod/TTS-Audio-Suite`). Ihre Python-Pakete kommen in den
   Container. Damit sie erhalten bleiben, wenn der Container neu erstellt wird, gib pip einen Ordner auf einem Volume: Füge `PIP_USER=true` zur Umgebung des Containers hinzu und binde
   `./storage/local:/root/.local` ein.
2. **Lass pip niemals das torch des Images ersetzen** (ein CUDA-Build würde den ROCm-Build ersetzen). Schreibe die installierten Versionen in eine Datei und installiere mit ihr als
   Constraint:
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   Führe die `install.py` der Suite nicht als Ganzes aus: Sie könnte torch neu installieren. `librosa` steht nicht in ihrer `requirements.txt`, und die Suite lässt sich ohne es nicht laden.
3. **Das Modell**: `hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b` (etwa 8 GB), oder lass es die
   Suite beim ersten Mal herunterladen. Es braucht etwa 8 GB der Grafikkarte.
4. **Verbindung testen** im Backend meldet *the server answers* mit dem Modell des Nodes, wenn ComfyUI und der Node vorhanden sind.

Was die Erweiterung damit macht: Sie lädt die Clips der Besetzung in den Eingabeordner von ComfyUI hoch (`POST /upload/image`, unter einem aus dem Clip gebildeten Namen), listet
die Stimmen der Suite und die Clips mit `GET /object_info` auf, sendet für jedes Stück einen eigenen Workflow an `/prompt`, wartet auf `/history` und holt das Audio
von `/view` (der Workflow reicht außerdem die Generierungsinfo des TTS-Nodes an den Core-Node `PreviewAny` weiter: Die Suite beantwortet einen Fehler mit einer Sekunde Stille und einem erfolgreichen Lauf, und nur diese Info zeigt, dass das Stück fehlgeschlagen ist; es schlägt dann mit der Begründung fehl, statt behalten zu werden): mit ffmpeg auf der Marginalia-Seite als flac, das sie nach dem letzten Wort beschneidet, ausblendet und als mp3 oder wav speichert; ohne ffmpeg als mp3 von ComfyUI, unbeschnitten (die Speicherung als wav funktioniert dann nicht). **Nach jedem Stück ruft sie `POST /free` mit
`{"free_memory": true}` auf**: Auf der R9700 brachte das dritte Stück in Folge auf dem geladenen Modell die Grafikkarte zum Absturz (`HSA_STATUS_ERROR_EXCEPTION`, ComfyUI beendet sich);
den Speicher zwischen den Stücken zu leeren, hält das Modell geladen und vermeidet das, für etwa 3 Sekunden pro Stück. ComfyUI wird rund um einen Stapel mit
derselben Art von Requests gestartet und gestoppt wie der Sprachserver ([die Schritte](#the-steps)).

**Verwende fp32 auf einer AMD-Karte.** Mit der Genauigkeit `auto` (bf16 auf der R9700 mit ROCm 7.2) kamen viele Stücke als Kauderwelsch heraus, als Geräusche (eine Zeile über
Hämmern wurde zu elf Klopfern) oder in einer falschen Stimme, und ein anderer Seed verschob nur das Glück. Dieselben Stücke in fp32 waren wortgenau. Die
**Genauigkeit** des Backends ist standardmäßig fp32; sie braucht etwa 16 GB der Karte. Die Granite-Spracherkennung der Suite hat in bf16 dasselbe Problem (Kauderwelsch ab
der zweiten Erkennung), deshalb lässt die Erweiterung sie ebenfalls in float32 laufen.

**Die Bereinigung von Clips** ([Bereinigung von Clips](audiobook.md#cleanup-of-clips)) nutzt zwei weitere Nodes derselben Suite, `VocalRemovalNode` (Trennmodelle)
und `VoiceFixerNode`, mit `LoadAudio` und `SaveAudio` von ComfyUI; ein weiteres Node-Paket ist nicht nötig. Die Suite lädt ein Modell beim ersten
Gebrauch herunter (die MelBand-Roformer-Modelle sind je etwa 900 MB groß). Auf der R9700 funktionierten die MelBand-Modelle (Vocals, Denoise) und der Voice Fixer, etwa 25 Sekunden
für einen 16-Sekunden-Clip. Die UVR-Modelle funktionierten zunächst nicht:

- `UVR-DeEcho-DeReverb` (genutzt von *Remove echo* und *Film or game clip*) schlug mit `module 'samplerate' has no attribute 'resample'` fehl. Der Container
  hatte `samplerate` 0.1.0, einen Wrapper, der die Systembibliothek `libsamplerate` braucht, die dem Image fehlt. Das aktuelle Paket bringt eine eigene mit; installiere
  es mit dem torch-Pin und starte ComfyUI neu:
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  Danach dauerte das Entfernen des Halls etwa 5 Sekunden für einen 16-Sekunden-Clip.
- `UVR-DeNoise` ließ sich nicht herunterladen (die Adresse der Suite antwortete mit 404); lege die Datei von Hand in `models/TTS/UVR/`, um es zu nutzen. Das MelBand-Denoise-Modell
  braucht diesen Schritt nicht und ist das der Standard-Bereinigungen.

Die Engine **Fish Audio S2 Pro** der Suite funktionierte auf dieser Karte nicht: Ihr Audio kam als ungültige Zahlen (NaN) heraus. Die Gewichte von Higgs Audio v3 stehen unter einer
Forschungs- und nicht-kommerziellen Lizenz.
## DramaBox in ComfyUI

Ein Backend mit dem Sprachmodell **DramaBox in ComfyUI** nutzt dasselbe ComfyUI und dieselbe [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite) wie Higgs
(Schritte 1 und 2 oben). Was anders ist:

- **Das Modell** wird beim ersten Gebrauch von der Suite heruntergeladen (etwa 16 GB) und braucht etwa 24 GB der Grafikkarte; neben
  Higgs passt es daher nicht auf eine Karte mit 32 GB. Du brauchst eine Karte mit CUDA oder ROCm.
- **Verbindung testen** meldet *the server answers* mit dem Modell, wenn ComfyUI den Node `DramaBoxEngineNode` hat.
- Die Erweiterung sendet einen eigenen Prompt mit den Standardeinstellungen des Nodes (`duration_multiplier` 1.1, `memory_mode` fast, `precision` auto) und gibt den Speicher
  nach jeder Erzeugung wieder frei, wie bei Higgs.
- **Higgs und DramaBox in einem ComfyUI**: Wechselt die Engine, lässt die Erweiterung ComfyUI zuerst die Modelle entladen. Gib jedem Backend eine
  eigene [GPU-Sperre](../administration/gpus.md), deren Freigabe ComfyUI stoppt, wie [unten](#one-gpu-for-the-model-and-the-speech) beschrieben: ComfyUI kann ein entladenes Modell im Arbeitsspeicher des Servers behalten.
- Das Modell steht unter der **LTX-2 Community License**, siehe [DramaBox](audiobook.md#dramabox-acted-emotions).

<a id="one-gpu-for-the-model-and-the-speech"></a>

## Eine GPU für das Modell und die Sprache

Eine Karte, die das Sprachmodell hält, hat keinen Platz für das Sprachausgabemodell. Der Administrator richtet den Wechsel einmal unter
[Admin → GPUs](../administration/gpus.md) ein, mit einer GPU und einer Sperre für alles, was darauf geladen werden kann, und wählt die Sperre in der KI des
Sprachmodells und im Sprachbackend aus. Der Plan ist für jeden Proxy derselbe:

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

Ein Stapel (oder eine Probe) des Sprachbackends führt die Acquire-Schritte der Sprach-Sperre aus, wenn die GPU das Sprachmodell hält, danach alle
Abschnitte; die GPU bleibt danach mit dem Sprachserver geladen. Die nächste Anfrage an das Sprachmodell wartet auf den Stapel, führt den Release-Schritt
der Sprach-Sperre aus (Server stoppen) und macht weiter. Mehrere Stapel und Proben hintereinander zahlen den Wechsel nur einmal.

**Die Reihenfolge ist nicht verhandelbar.** Als der Sprachcontainer gestartet wurde, während das Sprachmodell die Karte belegte, füllte das im Test den Speicher des Hosts
(30 GB RAM, dann der Swap, dann nahm der OOM-Killer andere Dienste mit): Das Entladen **muss zuerst kommen**. Der erste fehlschlagende Acquire-Schritt beendet die
Liste, sodass nichts auf einer vollen Karte startet; und wenn ein Release-Schritt fehlschlägt, wird die nächste Sperre gar nicht geladen (die GPU ist vielleicht noch voll) und der
Auftrag scheitert mit dem Fehler. Die Release-Schritte laufen alle, egal was mit einem von ihnen passiert.

**Higgs, DramaBox, die Spracherkennung und die Bereinigung von Clips in einem ComfyUI** bekommen jeweils eine eigene Sperre, alle mit denselben Schritten (Sprachmodell
entladen, ComfyUI starten; Release: ComfyUI stoppen). ComfyUI behält ein entladenes Modell im Speicher des Servers (fp32-Higgs sind etwa 16 GB), und das Laden
der Spracherkennung daneben brachte den Server im Test an die Speichergrenze; mit je einer eigenen Sperre startet jeder Wechsel ComfyUI neu, sodass immer nur eines davon
geladen ist.

Warum den Container *stoppen*, statt das Modell im Server zu entladen: Ein Entladen im Server ließ nach
vielen Modellwechseln etwa 1 GB der Karte belegt; das Stoppen des Containers gibt alles frei.

<a id="the-steps"></a>

### Die Schritte

Jeder Schritt besteht aus einer Methode, einer Adresse, Headern, einem Body, einem Timeout und einer Wartezeit danach (Sekunden); die Header werden verschlüsselt gespeichert, sodass der Schlüssel des
Proxys darin stehen kann (`Authorization: Bearer ...`). Mit einem LiteLLM vor allem sind die Schritte der Sprach-Sperre so (*Before 1*
bis *3* sind ihre Acquire-Schritte, *After 1* ihr Release-Schritt):

| | Methode und Adresse | Header | Body | Wirkung |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`, `Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | Entlädt das Sprachmodell; wird vom Hook selbst beantwortet, dauert 1 bis 2 s. |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | Startet den Sprachcontainer und antwortet, wenn der Server bereit ist (etwa 13 s). |
| Before 3 (nur wenn der Server ohne Modell startet) | `POST http://litellm:4000/gpu/tts/load` | | | Lädt das Modell (8 bis 14 s, 50 s beim ersten Herunterladen). |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | Stoppt den Container (unter einer Sekunde). |

Bei einem **Higgs**-Backend ist *Before 2* `POST http://litellm:4000/gpu/comfy/start` (es antwortet, wenn ComfyUI läuft, etwa 15 s; das Modell wird mit dem ersten
Abschnitt geladen), es gibt kein *Before 3*, und *After 1* ist `POST http://litellm:4000/gpu/comfy/stop`. Die beiden Pass-throughs stehen in der README von `tools/gpu-control`.

Das Sprachmodell kommt von selbst zurück: Die nächste normale Anfrage lässt den Router es laden (etwa eine Minute bei einem großen Modell; mit dem
[Prompt-Cache-Hook](../prompt-cache.md) wird der Cache deiner Sitzung wiederhergestellt), sodass dafür nach dem Stapel keine Anfrage nötig ist.

Ohne LiteLLM gehen dieselben Anfragen an das, was deine Container startet und stoppt; die einzige Regel ist die Reihenfolge oben.

<a id="what-answers-those-addresses"></a>

### Was diese Adressen beantwortet

- **`X-Llama-Unload`** wird vom Hook `gpu_unload.py` von LiteLLM beantwortet, der samt Code unter
  [Die GPU für ein anderes Modell freigeben](../prompt-cache.md#freeing-the-gpu-for-another-model) beschrieben ist (er funktioniert auch ohne den Cache-Hook). Bei einer Route `openai/*` muss der Modellname im Body mit `openai/` beginnen: Ein anderer Name wird mit 400 beantwortet, *nachdem* die Modelle entladen wurden.
- **`/gpu/tts/start`, `/stop`, `/load`** sind **Pass-through-Endpunkte** von LiteLLM zum kleinen Controller `tools/gpu-control` aus dem Repository, der Container anhand ihres Namens startet und stoppt. Seine
  README enthält die Compose-Datei mit dem **Docker-Socket-Proxy** (damit der Controller Container starten und stoppen kann und sonst nichts; der Socket selbst ist root auf dem Host) und die Einstellungen, bei denen man leicht etwas falsch macht: `POST=1`, `ALLOW_START=1`, `ALLOW_STOP=1`, **`CONTAINERS=0`**. In LiteLLM:

  ```yaml
  general_settings:
    pass_through_endpoints:
      - path: "/gpu/tts/start"
        target: "http://gpu-control:8000/chatterbox/start"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/stop"
        target: "http://gpu-control:8000/chatterbox/stop"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/load"
        target: "http://chatterbox:8004/restart_server"
  ```

  (der Container heißt `chatterbox`, und `GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info` sagt dem Controller, worauf er warten soll; das Token des Controllers bleibt in seiner `.env` und in der Umgebung von LiteLLM, Marginalia hat immer nur den Schlüssel von LiteLLM).
- **Alle Container und LiteLLM teilen sich ein Docker-Netzwerk** (`docker network create ai`, einmalig). Trage `networks: [default, ai]` und das externe Netzwerk `ai` in jede Compose-Datei ein: Ein von Hand ausgeführtes `docker network connect` geht verloren, wenn ein Container neu erstellt wird.

<a id="checking-it"></a>

## Prüfen

1. `curl http://<speech server>/api/model-info` antwortet (`loaded` true nach einem Start).
2. *Verbindung testen* im Backend meldet, dass das Modell geladen ist. Wenn die GPU-Sperre das Einzige ist, was den Server startet, teste mit ausgewählter Sperre: *the server answers, no model is loaded* ist die Antwort eines gestoppten und neu gestarteten Servers, der das Modell noch laden muss.
3. Wandle einen kurzen Teil mit **In Audio umwandeln** um. Das Fenster zeigt, wie die Abschnitte erzeugt werden; danach sollte der Sprachcontainer gestoppt sein, und `nvidia-smi` / `nvtop` / `rocm-smi` zeigen die Karte wieder frei.
4. Wenn der erste Aufruf nach dem Laden des Modells lange dauert, ist das die Engine, die sich aufwärmt (einmalig, 28 s im ersten Lauf, danach nicht mehr beobachtet).
<a id="troubleshooting"></a>

## Fehlerbehebung

| Symptom | Ursache |
|---|---|
| *No model is loaded* / 503 "TTS engine model is not currently loaded" | Der Server wurde leer gestartet (ein Start-Wrapper, der das Modell einmal entlädt): Füge den Schritt **Before 3** zu den Acquire-Schritten der Sperre hinzu. |
| Die ersten Stücke werden erzeugt, dann meldet der Server *Model not loaded* und sein Log zeigt `Request received for /api/unload` | Etwas anderes als Marginalia entlädt das Modell (die Erweiterung ruft `/api/unload` nie auf): typischerweise ein Start-Wrapper im Container, der wartet, bis der Server antwortet, und das Modell dann entlädt, „damit der Start günstig bleibt“. Sein Warten kann erst nach dem ersten Stück enden, weil der Server mit nur einem Thread beschäftigt war, und das Entladen fällt dann mitten in den Stapel (ein `urllib`-Timeout-Traceback im Container-Log ist dieser wartende Wrapper). Das Muster, nach dem du in der Compose-Datei suchen solltest, ist `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"`. Ersetze es durch `command: ["python3", "server.py"]`: Ein Start allein ergibt ein geladenes Turbo, und das Entladen diente nur dazu, die Karte nach einem Boot frei zu halten, was ein Container, den der Controller startet und stoppt, nicht braucht. Um herauszufinden, wer es gesendet hat, lies das Log der Erweiterung (*Admin → Extensions → Log*): Es listet jede Anfrage vor und nach einem Stapel mit ihrer Adresse und dem Zeitpunkt der Antwort auf sowie wann die Stücke beginnen und enden; die Schritte der GPU-Sperre stehen im Anwendungs-Log. Ein Entladen, das kommt, während das Log sagt, dass der Stapel läuft, oder von einer Adresse, die nicht in der Liste steht, stammt nicht von der Erweiterung. |
| Der Stapel bricht in der Mitte ab (das Log der Erweiterung sagt *Cannot reach*, oder das Log des Servers endet einfach) und ein Neustart von Hand funktioniert | Der Server ist abgestürzt, typischerweise vom System beendet, weil er den gesamten Speicher belegt hat (`dmesg \| grep -i oom` auf dem Host: ein `python3`-Prozess mit vielen GB). Die Erweiterung startet ihn dann selbst neu (die Anfragen nach dem Stapel, die Release- und Acquire-Schritte der GPU-Sperre, dann die Anfragen davor) und erzeugt das Stück noch einmal; kann der Server nicht zurückgeholt werden oder ist er sofort wieder weg, schlägt der Rest des Stapels sofort fehl und das Log nennt den Grund. Damit ein Server mit Speicherleck nicht so weit kommt, stelle im Backend **Server neu starten nach (Stücke)** ein (zum Beispiel 100) und setze ein `mem_limit` am Container, damit das System nur ihn beendet. |
| Higgs auf ComfyUI: nach etwa 15 Stücken schlägt jedes Stück mit *Higgs failed on the server: CUDA out of memory* fehl (`Tried to allocate 1.45 GiB`), bis ComfyUI neu gestartet wird | Der Audio-Codec von Higgs wird nie freigegeben: transformers 5.15.1 hält jeden geladenen Codec in einem Cache (`@lru_cache` auf einer Methode von `HiggsAudioV2TokenizerModel`), etwa 770 MB der Karte in fp32 bei jedem erneuten Laden des Modells, und die Suite lädt es für jedes Stück neu, sobald ComfyUI es entladen hat. Stelle im Backend **Server neu starten nach (Stücke)** auf 10 ein oder leere diesen Cache, wenn die Suite das Modell fallen lässt (`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`), bis transformers das behebt. |
| Die Konvertierung schlägt sofort mit der Antwort des Proxys fehl | Der erste Acquire-Schritt der GPU-Sperre ist fehlgeschlagen (ein falscher Schlüssel, die Unload-Route wurde nicht gefunden); die Liste hält dort absichtlich an. |
| Dem Host geht der Speicher aus, wenn der Stapel startet | Das Sprachmodell war noch auf der Karte: Der Unload-Schritt fehlt in der Sprach-Sperre oder steht nicht an erster Stelle, oder die KI des Sprachmodells hat keine Sperre derselben GPU. |
| Japanisch wird wie Unsinn gelesen | `pykakasi` fehlt im Image des Servers; das Backend muss für dieses Stück außerdem das mehrsprachige sein. |
| Der Upload eines Clips hinter einem Proxy schlägt fehl | Der Proxy muss einen Multipart-Body (`/upload_reference`) unverändert durchreichen. Nicht über das LiteLLM-Pass-through getestet; verwende eine Stimmdatei des Servers (`predefined:Name.wav`), bis es funktioniert. |
| Der Stapel eines anderen Nutzers entlädt das Modell unter deinem | Jedes Backend und jede KI auf einer Karte muss eine Sperre derselben [GPU](../administration/gpus.md) nennen: Nur dann kommen sie abwechselnd an die Reihe. Ein Backend ohne Sperre wartet auf niemanden. Zwei Marginalia-Installationen auf einer Karte teilen sich keine GPU. |
