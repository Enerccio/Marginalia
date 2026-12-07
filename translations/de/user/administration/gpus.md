---
label: GPUs
order: 84
---

# GPUs

Eine Grafikkarte fasst oft nur ein Modell auf einmal: das Sprachmodell oder das Bildmodell oder das Modell für die Sprachausgabe. Über den Tab **GPUs** der Admin-Seite können sich die Modelle und Server auf einer Karte abwechseln. So startet kein Bild und kein Hörbuch, während das Sprachmodell die Karte belegt, und das Sprachmodell kommt zurück, wenn es gebraucht wird.

Du richtest das als Administrator einmal ein; danach wählt jeder Benutzer einen Lock für seine KI oder seine Backends.

<a id="what-it-is-made-of"></a>

## Woraus es besteht

| | |
|---|---|
| **GPU** | Eine Karte (oder jede Maschine, die nur ein Modell auf einmal fasst): ihr Name, **Also used outside Marginalia** (siehe [unten](#a-gpu-that-others-use-too)) und der **card arbiter** mit seinem Token, wenn sich andere Programme die Karte über gpu-control teilen (siehe [Die Karte mit anderen Programmen teilen](#sharing-the-card-with-other-programs)). |
| **GPU lock** | Eine Art, eine GPU zu nutzen: was darauf geladen ist. Zum Beispiel *Sprachmodell*, *ComfyUI* und *Sprachausgabe* auf derselben GPU. Ein Lock hat zwei geordnete Listen von Schritten: Die **acquire steps** laden ihn (einen Container starten, ein Modell laden, vorher entladen, was weichen muss), die **release steps** räumen ihn wieder von der Karte (den Container stoppen, das Modell entladen). Eine dritte Liste, die **steps before every job**, läuft vor jedem Auftrag des Locks, egal ob die GPU ihn gerade hält oder nicht (wenn nicht, dann vor den Acquire-Schritten): für alles, was jedes Mal sichergestellt sein muss, weil etwas anderes die Karte benutzt haben könnte. **Jobs at once** begrenzt, wie viele Aufträge des Locks gleichzeitig laufen (bei einem Bildserver, der immer nur ein Bild erzeugt: 1; 0 für keine Begrenzung). Bei einer GPU mit card arbiter legen **Models on the card** und **Containers on the card** fest, was die Karte für den Lock enthalten muss. |
| **GPU step** | Eine HTTP-Anfrage: eine Adresse, eine Methode, Header (`Name: value`, einer pro Zeile, verschlüsselt gespeichert, sodass dort auch ein Bearer-Schlüssel stehen kann), ein Body, ein Timeout (leer: 60 Sekunden) und eine Wartezeit nach der Antwort. Ein Schritt kann von mehreren Locks verwendet werden, zum Beispiel ein Schritt *Sprachmodell entladen*, den sowohl der Bild-Lock als auch der Sprachausgabe-Lock zuerst ausführen. **Test** führt die Anfrage sofort aus. |

![Das Fenster eines Locks](../../images/gpu-lock-dialog.png)

Den Lock wählst du hier aus:

- in den [Einstellungen einer KI](../inference-providers.md) (**GPU lock** in den allgemeinen Einstellungen), für das Sprachmodell;
- in einem Backend des [Image Generator](../extensions/image-generator.md#one-gpu-for-the-model-and-the-images);
- in einem Backend des [Audiobook](../extensions/audiobook-server.md#one-gpu-for-the-model-and-the-speech).

Das Feld **GPU lock** wird nur angezeigt, wenn mindestens ein Lock existiert.

<a id="variables-in-the-steps"></a>

## Variablen in den Schritten

Ein Schritt kann benennen, wofür der Auftrag gedacht ist. So bedient ein einziger Schritt mehrere Modelle, und du musst die Locks nicht bearbeiten, wenn du ein anderes ausprobierst. In der Adresse, den Headern und dem Body:

| Variable | Bedeutung |
|---|---|
| `{{model}}` | das Modell, das der Auftrag verwendet: die Modell-ID der KI (so wie sie in den KI-Einstellungen steht, zum Beispiel `openai/big-32b` über LiteLLM), das Modell eines Audiobook-Backends (`higgs-audio-v3`, `chatterbox-turbo`), der Spracherkennung oder des Bild-Backends; leer bei einem Auftrag ohne Modell (die Bereinigung von Clips) |
| `{{lock}}` | der Name des Locks |
| `{{text_model}}` | nur bei einem Auftrag zur Texterzeugung: die Modell-ID seiner KI (dieselbe wie `{{model}}`); leer bei Sprach- und Bildaufträgen |
| `{{last_text_model}}` | bei jedem Auftrag: das Modell der letzten Texterzeugung auf diesem Lock, gemerkt ab dem Moment, in dem dieser Auftrag startet (ein Textauftrag sieht also sein eigenes); leer vor der ersten Texterzeugung und nach einem Neustart von Marginalia |

Filter verändern den Wert: `{{model | strip:openai/}}` entfernt das Präfix, wenn der Wert damit beginnt (der Routenname von LiteLLM, den der Server dahinter nicht kennt), `{{model | last}}` behält, was auf das letzte `/` folgt, `{{model | json}}` maskiert den Wert für eine JSON-Zeichenkette und `{{model | url}}` kodiert ihn für eine Adresse; sie lassen sich verketten (`{{model | last | json}}`). Die Acquire-Schritte und die Schritte vor jedem Auftrag erhalten die Werte des Auftrags; die Release-Schritte erhalten die des letzten Auftrags des geladenen Locks (das Modell, das entladen werden soll). **Test** führt einen Schritt mit leeren Variablen aus.

<a id="how-the-turns-work"></a>

## Wie das Abwechseln funktioniert

- Jede Anfrage an ein Modell, jedes Bild und jeder Stapel oder jede Hörprobe eines Hörbuchs belegt den Lock der jeweiligen KI oder des Backends **für die eigene Dauer**.
- Wenn die GPU bereits mit diesem Lock geladen ist, startet der Auftrag sofort und es läuft kein Schritt, außer den **steps before every job** des Locks.
- Wenn sie mit einem anderen Lock geladen ist, wartet der Auftrag, bis die Aufträge jenes Locks fertig sind. Dann laufen die **release steps** jenes Locks (alle, auch wenn einer fehlschlägt), danach die Schritte vor jedem Auftrag und die **acquire steps** des neuen Locks (der Reihe nach; der erste Fehler bricht sie ab, und der Auftrag schlägt mit der Meldung des Schritts fehl).
- Wenn ein Release-Schritt fehlschlägt, wird der neue Lock gar nicht geladen (die Karte könnte noch voll sein): Der Auftrag schlägt mit dem Fehler fehl, und die GPU bleibt bei dem Lock, den sie hatte. Der nächste Auftrag eines anderen Locks versucht erneut, sie freizuräumen.
- Nach einem Auftrag **bleibt** die GPU mit seinem Lock **geladen**. Nichts wird nach Zeitablauf entladen: Ein Bildfenster, das offen, eingeklappt oder geschlossen ist, hält keine GPU belegt, und das Bildmodell bleibt geladen, bis das Sprachmodell (oder ein anderer Lock) die Karte braucht.
- Aufträge warten in der Reihenfolge, in der sie eingegangen sind. Sobald ein Auftrag auf einen anderen Lock wartet, stellen sich neue Aufträge des geladenen Locks hinter ihm an. So kann ein viel beschäftigtes Sprachmodell ein Bild nicht ewig warten lassen.
- Eine KI oder ein Backend ohne Lock, oder mit einem Lock, der gelöscht wurde, wartet auf nichts.

Was eine GPU enthält, ist nur bekannt, solange die Anwendung läuft: Nach einem Neustart ist nichts als geladen bekannt, und der erste Auftrag führt nur seine Acquire-Schritte aus.

<a id="a-gpu-that-others-use-too"></a>

## Eine GPU, die auch andere nutzen

Die Locks ordnen nur die Aufträge von Marginalia. Was es über den Inhalt der Karte weiß, stammt aus seinen eigenen Aufträgen: Nach einem Neustart von Marginalia, oder wenn ein anderes Programm, ein Skript oder eine Person ein Modell auf die Karte lädt (eine Anfrage an den Router, die das Sprachmodell aufweckt, ein Workflow, der auf der eigenen Seite von ComfyUI eingereiht wird), ist falsch, was Marginalia für geladen hält, und ein Auftrag kann auf einer vollen Karte starten.

- **Also used outside Marginalia** bei der GPU sorgt dafür, dass Marginalia sich nicht mehr auf sein Wissen verlässt: Die **Acquire-Schritte laufen vor jedem Auftrag**, nicht nur, wenn die GPU den Lock wechselt (die Release-Schritte laufen weiterhin nur bei einem Wechsel). Die Acquire-Schritte jedes Locks müssen dann selbst Platz schaffen (die anderen Modelle entladen, den anderen Server stoppen) und gefahrlos wiederholbar sein: Das Starten eines Servers, der schon läuft, das Entladen eines Modells, das nicht geladen ist, und das Stoppen eines gestoppten Containers müssen mit Erfolg antworten, sonst schlägt jeder Auftrag fehl. Das kostet diese Anfragen bei jedem Auftrag.
- Die **steps before every job** leisten dasselbe für einen einzelnen Lock ohne die anderen: Nur die Schritte, die jedes Mal geprüft werden müssen (die Modelle des anderen Programms entladen, sicherstellen, dass ein Server antwortet), laufen vor jedem Auftrag, der Rest nur bei einem Wechsel.
- Der sichere Ort dafür ist die GPU-Maschine selbst, über die alle Nutzer gehen: ein Proxy, dessen *ComfyUI starten* zuerst das Sprachmodell entlädt, oder ein Router-Hook, der ComfyUI stoppt, bevor er das Sprachmodell lädt. Dann kann niemand die Karte doppelt belegen, egal welches Programm anfragt.
<a id="sharing-the-card-with-other-programs"></a>

## Die Karte mit anderen Programmen teilen

Mit den oben beschriebenen Schritten wechseln sich die Jobs von Marginalia selbst ab, und *Also used outside Marginalia* sorgt dafür, dass die Karte vor jedem Job geprüft wird. Das reicht nicht, wenn gleichzeitig ein anderes Programm läuft, das sich ebenfalls mit anderen auf der Karte abwechselt (ein Assistent mit eigenem Modell und eigenem Sprachserver am selben `llama-server`-Router): Jedes Programm prüft die Karte nur beim Start seines Jobs, und nichts hält sie fest, während der Job läuft. Das Entladen durch das eine Programm kann also das Modell des anderen **mitten in einer Antwort** hinauswerfen.

[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control) kann als **Karten-Arbiter** dienen: als die Instanz, die entscheidet, wer die Karte hat. Ein Programm verbindet sich damit und hält eine **Lease** (ein Nutzungsrecht), solange es die Karte verwendet; die anderen warten in der Reihenfolge ihrer Anfragen. gpu-control stellt die Karte selbst um: Es entlädt die Modelle und stoppt die Container, die der nächste Inhaber nicht braucht, startet und lädt die angeforderten und übergibt ihm erst dann die Karte. Da gpu-control als Einziges die Karte verändert, weiß es immer, was sich auf ihr befindet.

So wird es verwendet:

1. Bei der GPU **Card arbiter** auf die Adresse der Lease von gpu-control setzen (`wss://gpu-server:8000/gpu/lease` oder einfach die Stammadresse von gpu-control, `http://gpu-control:8000`) und dazu das **token** eintragen (`GPU_CONTROL_TOKEN`). gpu-control muss direkt erreichbar sein, nicht über LiteLLM, das die Verbindung nicht weiterreicht.
2. Bei jedem Lock der GPU eintragen, was die Karte dafür enthalten muss: **Models on the card** (die Modell-IDs des Routers, durch Kommas getrennt, Variablen sind erlaubt: `{{model | strip:openai/}}` für das Modell, das die KI gerade verwendet) und **Containers on the card** (`chatterbox`, `comfyui-amd`, die Namen, die gpu-control kennt). Ein Lock, bei dem ein Sprachmodell für die Sprachausgabe neben dem Textmodell läuft, führt beide auf.
3. Die Schritte entfernen, die etwas entladen oder stoppen (*Unload the language model*, *Stop ComfyUI*, `/llama/unload` mit `keep`): Das übernimmt jetzt gpu-control, und ein eigenes Entladen durch Marginalia würde das Modell des Programms hinauswerfen, das gerade die Karte hält. Schritte, die etwas anderes tun (ein Aufwärmen, das Leeren eines Caches), können bleiben; sie laufen wie bisher.

So verhält es sich:

- Marginalia behält die Lease **zwischen seinen Jobs** (das Modell bleibt warm, so wie bei einem geladenen Lock ohne Arbiter). Wenn ein anderes Programm die Karte anfordert, werden die laufenden Jobs beendet, es startet kein neuer Job, und Marginalia gibt die Karte zurück. Der nächste Job von Marginalia stellt sich an und bekommt die Karte zurück, wenn er an der Reihe ist.
- Ein Job eines Locks, der andere Modelle braucht als die, für die die Karte vergeben wurde (eine andere KI am selben Lock), fordert die Karte erneut an.
- Wenn Marginalia beendet wird oder die Netzwerkverbindung verliert, wird die Verbindung geschlossen und die Karte ist sofort frei; wenn gpu-control neu startet, verbindet sich Marginalia beim nächsten Job erneut.
- Ein Job, der auf die Karte wartet, kann wie gewohnt gestoppt werden. Während er wartet, zeigt der Tab an, wer die Karte hält (*Waiting for the card (joi holds it)*).
- **Der Preis:** Wenn sich zwei Programme in schneller Folge abwechseln, wartet jede Antwort auf den laufenden Job des anderen und auf das Umschalten (etwa 20 Sekunden, um ein 12B-Modell wieder zu laden). Ein Agent, der Funktionen aufruft, gibt die Karte zwischen seinen Aufrufen zurück, wenn jemand wartet.
- Mit einem Karten-Arbiter ist *Also used outside Marginalia* nicht nötig: Die Lease gibt an, was sich auf der Karte befindet.

Das andere Programm muss die Lease ebenfalls verwenden (Joi tut das); eines, das Modelle auf eigene Faust lädt, füllt die Karte trotzdem, während der Inhaber sie noch nutzt.

<a id="the-tab"></a>

## Der Tab

Der Tab listet die GPUs auf, jeweils mit dem Lock, mit dem sie gerade geladen ist (*Unknown*, wenn noch nichts gelaufen ist oder sie entladen wurde), und der Anzahl der Jobs, die auf ihr laufen und warten. Darunter folgen die Locks und die Schritte, jeweils mit Schaltflächen zum Hinzufügen, Bearbeiten und Löschen. **Refresh** liest erneut aus, was sich auf den GPUs befindet.

![Der Tab „GPUs“ mit einer GPU, einem Lock und den Schritten](../../images/admin-gpus.png)

**Unload now** gibt eine GPU von Hand frei, zum Beispiel um die Karte für etwas außerhalb von Marginalia zu nutzen: Es wartet auf die laufenden Jobs, führt die Freigabeschritte des geladenen Locks aus und lässt den Zustand der GPU als unbekannt zurück (auch wenn ein Schritt fehlgeschlagen ist; die Meldung nennt ihn). Der nächste Job lädt seinen Lock wieder.

Wird eine GPU gelöscht, werden auch ihre Locks gelöscht; wird ein Schritt gelöscht, wird er aus den Locks entfernt, die ihn ausführen. KIs und Backends, die einen gelöschten Lock angegeben hatten, laufen ohne Lock.

<a id="an-example-one-card-several-models"></a>

## Ein Beispiel: eine Karte, mehrere Modelle

Mit `llama-server` hinter LiteLLM und einem Proxy nach Art von [`tools/gpu-control`](../extensions/audiobook-server.md#what-answers-those-addresses), der Container startet und stoppt:

| Schritt | Anfrage |
|---|---|
| Unload the language model | `POST http://litellm:4000/v1/chat/completions` mit dem Header `X-Llama-Unload: all` (siehe [Die GPU für ein anderes Modell freigeben](../prompt-cache.md#freeing-the-gpu-for-another-model)) |
| Start ComfyUI / Stop ComfyUI | `POST http://litellm:4000/gpu/comfy/start` / `.../stop` |

Wird die Karte nur von Marginalia genutzt, räumt jeder Lock bei der Freigabe nur das Eigene von der Karte und nicht mehr:

| Lock | Schritte beim Belegen | Schritte beim Freigeben | Jobs gleichzeitig |
|---|---|---|---|
| Language model | (keine: der Router lädt es mit der nächsten Anfrage) | Unload the language model | 1 |
| ComfyUI images | Start ComfyUI | Stop ComfyUI | 1 |
| ComfyUI speech | Start ComfyUI | Stop ComfyUI | 1 |
| ComfyUI speech recognition | Start ComfyUI | Stop ComfyUI | 1 |
| Clip cleanup | Start ComfyUI | Stop ComfyUI | 1 |

Ein Stapel Sprachausgaben nach einem Chat führt *Unload the language model* (die Freigabe des Textmodells) und *Start ComfyUI* aus; die nächste Chatnachricht führt zuerst *Stop ComfyUI* aus. Die ComfyUI-Locks sind absichtlich getrennt: Beim Wechsel von einem zum anderen wird ComfyUI gestoppt und gestartet, und genau das gibt den Speicher frei, den ein Modell nach dem Entladen noch belegt (Higgs in fp32 behält etwa 16 GB des Serverspeichers). So befinden sich das Bildmodell, Higgs, die Modelle für die Spracherkennung und die für die Bereinigung nie gemeinsam darin.

Mit **Also used outside Marginalia** muss stattdessen jedes Belegen selbst Platz schaffen: *Language model* belegt mit *Stop ComfyUI*, und jeder ComfyUI-Lock mit *Unload the language model, Start ComfyUI*.

Wenn ein anderes Programm **denselben `llama-server`-Router** mit einem eigenen Modell nutzt (zum Beispiel ein kleines Modell neben seinem Sprachausgabemodell), würde *Unload the language model* auch dessen Modell hinauswerfen, und dessen eigenes Entladen würde das Modell von Marginalia hinauswerfen. `tools/gpu-control` hat einen Aufruf, der alle Modelle des Routers entlädt, **außer** den genannten: ein Schritt `POST http://litellm:4000/gpu/llama/unload` mit dem Body `{"keep": ["{{model | strip:openai/}}"]}` (die zugehörige README beschreibt die Durchleitung). Diesen Aufruf als **Schritt vor jedem Job** von *Language model* einrichten: Jede KI an diesem Lock behält ihr eigenes Modell, egal welche gewählt wird; das andere Programm macht vor jedem seiner Jobs dasselbe mit seinem eigenen Modell. Ist das zu behaltende Modell als einziges geladen, tut der Aufruf nichts und antwortet sofort, sodass keines der beiden Programme vom anderen wissen muss.

Wenn **ein Lock sowohl das Textmodell als auch das Sprachausgabemodell bedient** (beide laufen nebeneinander auf der Karte), steht `{{model}}` in diesem Schritt während eines Sprachausgabe-Jobs für das Sprachausgabemodell, zu dem kein Modell des Routers passt, und das Textmodell würde direkt nach jeder Antwort entladen. Stattdessen `{{last_text_model}}` behalten, `{"keep": ["{{last_text_model | strip:openai/}}"]}`: Jeder Job des Locks behält das Modell der letzten Textgenerierung, egal welcher Art der Job ist. Vor der ersten Textgenerierung wird nichts behalten, und die erste lädt ihr Modell.

Für ComfyUI ist `POST http://litellm:4000/gpu/comfy/ensure` ein Schritt derselben Art: Er tut nichts, wenn ComfyUI antwortet, startet den Container, wenn er gestoppt ist, und startet ihn neu, wenn er läuft, ComfyUI aber nicht antwortet (intern abgestürzt oder hängt), und wartet dann, bis ComfyUI bereit ist. Als Schritt vor jedem Job der ComfyUI-Locks stellt er sicher, dass ComfyUI läuft, egal wer es gestoppt hat.

Die KI des Textmodells wählt *Language model*, das Bild-Backend *ComfyUI images*, das Sprachausgabe-Backend *ComfyUI speech*, und die [Spracherkennung](../extensions/audiobook.md#speech-recognition) sowie die [Bereinigung von Clips](../extensions/audiobook.md#cleanup-of-clips) des Audiobook wählen jeweils ihre eigenen Locks.
