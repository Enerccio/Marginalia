---
label: Setting up the speech server
order: 28
---

# Setting up the speech server for the Audiobook

The [Audiobook](audiobook.md) extension needs a **Chatterbox-TTS-Server** ([devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server),
FastAPI, MIT licence) that it can reach over HTTP. This page is the server side. What is on it was tried on one machine (an AMD Radeon AI PRO R9700
with 32 GB, LiteLLM in front of everything, `llama-server` in router mode); your hardware and proxy may need other values.

## Which setup is yours?

| Your situation | What to do |
|---|---|
| The speech server runs on **another machine**, on the CPU, or on a card with room for it **next to the language model** | Run the server, put its address into a backend, **pick no GPU lock**. Nothing else is needed. |
| The speech server and the language model **share one card** and do not fit together | You need a [GPU lock](../administration/gpus.md): its **acquire** steps free the card and start the speech server, its **release** steps stop it. The rest of this page. |
| The language model is a cloud model | Nothing to free: run the speech server where you like and pick no GPU lock. |

So: **yes, pre and post requests are needed only when the two models take turns on one GPU.** They are what makes the turns: the plugin makes
them once around a *batch* (everything you started with one click), not around every part.

## 1. The speech server

Run Chatterbox-TTS-Server in a container (or from source) so that `GET /api/model-info` answers. Things that matter:

- **The model.** Turbo (`chatterbox-turbo`) is the default of the extension and the best sounding in the tests; the multilingual model is needed only for text in another language than the book's. The model is set in the server's `config.yaml`
  (or `POST /save_settings` and `POST /restart_server`). The *Speech model* of the backend must be the model the server has loaded after the acquire steps of its GPU lock.
- **Japanese needs `pykakasi` in the image.** Without it the server logs *pykakasi not available - Japanese text processing skipped* and reads kanji wrongly. Add `RUN python3 -m pip install --no-cache-dir pykakasi` to its Dockerfile (before `COPY . .`). The same silent skip exists for Hebrew, Russian and Chinese packages.
- **Voices** are files in the server's `reference_audio/` folder (mount it, so they survive). The extension uploads the clips of your actors itself (`POST /upload_reference`) before a batch, under a name made from the hash of the clip. The server has no delete call: clips pile up there.
- The server has **no authentication**. Do not publish its port; put a proxy in front of it if it is not on a private network.
- `restart: "no"` for a container that something else starts on demand. `restart: unless-stopped` starts it at boot and takes the card for nothing.

In the backend (*Settings → Extension Settings → Audiobook Settings*) put its address, tick *The server is on this machine or on my network* if it is, press **Test connection**: *the server answers, the model is loaded* is what you want.
The extension speaks to `/tts` (the full set of parameters: voice, language, exaggeration, CFG weight, temperature, speed, seed) and `GET /api/model-info`, `/get_predefined_voices`, `/get_reference_files`, `/upload_reference`. If a proxy is between you and the server, it has to pass all of these.

## Higgs Audio v3 in ComfyUI

A backend with the speech model **Higgs Audio v3 in ComfyUI** talks to a [ComfyUI](https://github.com/comfyanonymous/ComfyUI) with the nodes of the
[TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite), not to Chatterbox-TTS-Server. Its address is the one of ComfyUI (for example
`http://gpu-server:8188`). It was set up on the same AMD R9700 in the `yanwk/comfyui-boot:rocm` image.

1. **Install the suite** into the `custom_nodes` folder of ComfyUI (`git clone https://github.com/diodiogod/TTS-Audio-Suite`). Its Python packages go into the
   container. To keep them when the container is recreated, give pip a folder on a volume: add `PIP_USER=true` to the environment of the container and mount
   `./storage/local:/root/.local`.
2. **Never let pip replace the torch of the image** (a CUDA build would replace the ROCm one). Write the installed versions into a file and install with it as a
   constraint:
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   Do not run the suite's `install.py` as a whole: it may reinstall torch. `librosa` is not in its `requirements.txt` and the suite does not load without it.
3. **The model**: `hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b` (about 8 GB), or let the
   suite download it the first time. It needs about 8 GB of the graphics card.
4. **Test connection** in the backend says *the server answers* with the model of the node when ComfyUI and the node are there.

What the extension does with it: it uploads the clips of the cast into the input folder of ComfyUI (`POST /upload/image`, under a name made from the clip), lists
the voices of the suite and the clips with `GET /object_info`, posts a workflow of its own to `/prompt` for every piece, waits on `/history` and fetches the audio
from `/view` (the workflow also hands the generation info of the TTS node to the core `PreviewAny` node: the suite answers an error with a second of silence and a run that succeeded, and only that info tells the piece failed, which then fails with the reason instead of being kept): with ffmpeg on the Marginalia side as flac, which it trims after the last word, fades out and stores as mp3 or wav; without ffmpeg as the mp3 of ComfyUI, untrimmed (wav storage then does not work). **After every piece it calls `POST /free` with
`{"free_memory": true}`**: on the R9700 the third piece in a row on the loaded model crashed the graphics card (`HSA_STATUS_ERROR_EXCEPTION`, ComfyUI exits);
emptying the memory between pieces keeps the model loaded and avoids it, for about 3 seconds a piece. ComfyUI is started and stopped around a batch with the
same kind of requests as the speech server ([the requests](#the-requests)).

**Use fp32 on an AMD card.** With the precision `auto` (bf16 on the R9700 with ROCm 7.2) many pieces came out as gibberish, as sound effects (a line about
banging became eleven knocks) or in a wrong voice, and changing the seed only moved the luck. The same pieces in fp32 were word-perfect. The backend's
**Precision** is fp32 by default; it needs about 16 GB of the card. The Granite speech recognition of the suite has the same problem in bf16 (gibberish from
the second recognition on), so the extension runs it in float32 as well.

**The cleanup of clips** ([Cleanup of clips](audiobook.md#cleanup-of-clips)) uses two more nodes of the same suite, `VocalRemovalNode` (separation
models) and `VoiceFixerNode`, with `LoadAudio` and `SaveAudio` of ComfyUI; no other node pack is needed. The suite downloads a model the first time it is
used (the MelBand Roformer models are about 900 MB each). On the R9700 the MelBand models (vocals, denoise) and the voice fixer worked, about 25 seconds
for a 16-second clip. The UVR models first did not:

- `UVR-DeEcho-DeReverb` (used by *Remove echo* and *Film or game clip*) failed with `module 'samplerate' has no attribute 'resample'`. The container
  had `samplerate` 0.1.0, a wrapper that needs the system library `libsamplerate`, which the image lacks. The current package brings its own; install
  it with the torch pin and restart ComfyUI:
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  After it, de-reverb took about 5 seconds for a 16-second clip.
- `UVR-DeNoise` failed to download (the address of the suite answered 404); put the file into `models/TTS/UVR/` by hand to use it. The MelBand denoise
  model needs no such step and is the one of the default cleanups.

The **Fish Audio S2 Pro** engine of the suite did not work on that card: its audio came out as invalid numbers (NaN). The Higgs Audio v3 weights are under a
research and non-commercial licence.

## DramaBox in ComfyUI

A backend with the speech model **DramaBox in ComfyUI** uses the same ComfyUI and the same [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite) as Higgs
(steps 1 and 2 above). What differs:

- **The model** is downloaded by the suite the first time it is used (about 16 GB) and needs about 24 GB of the graphics card, so it does not fit next to
  Higgs on a card with 32 GB. It needs a card with CUDA or ROCm.
- **Test connection** says *the server answers* with the model when ComfyUI has the node `DramaBoxEngineNode`.
- The extension sends its own prompt with the default settings of the node (`duration_multiplier` 1.1, `memory_mode` fast, `precision` auto) and frees the memory
  after every generation, as for Higgs.
- **Higgs and DramaBox on one ComfyUI**: when the engine changes, the extension has ComfyUI unload the models first. Give each backend a
  [GPU lock](../administration/gpus.md) of its own whose release stops ComfyUI, as described [below](#one-gpu-for-the-model-and-the-speech): ComfyUI may keep
  an unloaded model in the memory of the server.
- The model is under the **LTX-2 Community License**, see [DramaBox](audiobook.md#dramabox-acted-emotions).

## One GPU for the model and the speech

A card that holds the language model has no room for the speech model. The administrator sets up the swap once under
[Admin → GPUs](../administration/gpus.md), with a GPU and a lock for each thing that can be loaded on it, and picks the lock in the AI of the
language model and in the speech backend. The plan is the same for any proxy:

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

A batch (or a sample) of the speech backend runs the acquire steps of the speech lock when the GPU holds the language model, then all the
pieces; the GPU stays loaded with the speech server after it. The next request to the language model waits for the batch, runs the release
step of the speech lock (stop the server) and goes on. Several batches and samples in a row pay for the swap once.

**The order is not negotiable.** Starting the speech container while the language model holds the card filled the host's memory in the test
(30 GB of RAM, the swap, then the OOM killer took other services): the unload **must come first**. The first failing acquire step ends the
list, so nothing starts on a full card; and when a release step fails, the next lock is not loaded at all (the GPU may still be full) and the
job fails with the error. The release steps all run, whatever happens to one of them.

**Higgs, DramaBox, the speech recognition and the cleanup of clips on one ComfyUI** each get a lock of their own, all with the same steps (unload the
language model, start ComfyUI; release: stop ComfyUI). ComfyUI keeps a model it unloaded in the server's memory (fp32 Higgs is about 16 GB), and loading
the speech recognition next to it ran the server out of memory in the test; with a lock for each every switch restarts ComfyUI, so only one of them is ever
loaded.

Why *stop* the container instead of unloading the model inside the server: an unload inside the server left about 1 GB of the card taken after
many model swaps; stopping the container frees everything.

### The steps

Each step is a method, an address, headers, a body, a timeout and a wait afterwards (seconds); the headers are stored encrypted, so the key of the
proxy can be written into them (`Authorization: Bearer ...`). With a LiteLLM in front of everything, the steps of the speech lock are (*Before 1*
to *3* are its acquire steps, *After 1* its release step):

| | Method and address | Headers | Body | Does |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`, `Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | Unloads the language model; answered by the hook itself, takes 1 to 2 s. |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | Starts the speech container and answers when the server is ready (about 13 s). |
| Before 3 (only if the server starts without a model) | `POST http://litellm:4000/gpu/tts/load` | | | Loads the model (8 to 14 s, 50 s the first time it is downloaded). |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | Stops the container (under a second). |

For a **Higgs** backend *Before 2* is `POST http://litellm:4000/gpu/comfy/start` (it answers when ComfyUI is up, about 15 s; the model is loaded with the first
piece), there is no *Before 3*, and *After 1* is `POST http://litellm:4000/gpu/comfy/stop`. The two pass-throughs are in the README of `tools/gpu-control`.

The language model comes back by itself: the next ordinary request makes the router load it (about a minute for a big model; with the
[prompt cache hook](../prompt-cache.md) the cache of your session is restored), so no request after the batch is needed for it.

Without LiteLLM the same requests go to whatever starts and stops your containers; the only rule is the order above.

### What answers those addresses

- **`X-Llama-Unload`** is answered by the hook `gpu_unload.py` of LiteLLM, described with its code in
  [Freeing the GPU for another model](../prompt-cache.md#freeing-the-gpu-for-another-model) (it works without the cache hook). With a route `openai/*` the model name in the body must start with `openai/`: another name is answered 400 *after* the models were unloaded.
- **`/gpu/tts/start`, `/stop`, `/load`** are LiteLLM **pass-through endpoints** to the small controller `tools/gpu-control` of the repository, which starts and stops containers by name. Its
  README has the compose file with the **Docker socket proxy** (so the controller can start and stop containers and do nothing else; the socket itself is root on the host) and the settings that are easy to get wrong: `POST=1`, `ALLOW_START=1`, `ALLOW_STOP=1`, **`CONTAINERS=0`**. In LiteLLM:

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

  (the container is named `chatterbox` and `GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info` tells the controller what to wait for; the controller's token stays in its `.env` and in LiteLLM's environment, Marginalia only ever has the key of LiteLLM).
- **All the containers and LiteLLM share a Docker network** (`docker network create ai`, once). Put `networks: [default, ai]` and the external network `ai` into each compose file: a `docker network connect` done by hand is lost when a container is recreated.

## Checking it

1. `curl http://<speech server>/api/model-info` answers (`loaded` true after a start).
2. *Test connection* in the backend says the model is loaded. If the GPU lock is the only thing that starts the server, test it with the lock picked: *the server answers, no model is loaded* is the answer of a stopped-and-started one that still has to load.
3. Convert one short part in **Convert to audio**. The window shows the pieces being made; afterwards the speech container should be stopped and `nvidia-smi` / `nvtop` / `rocm-smi` show the card free again.
4. If the first call after a model load takes long, that is the engine warming up (once, 28 s in the first run, not seen again).

## Troubleshooting

| Symptom | Cause |
|---|---|
| *No model is loaded* / 503 "TTS engine model is not currently loaded" | The server started empty (a start wrapper that unloads the model once): add the step **Before 3** to the acquire steps of the lock. |
| The first pieces are made, then the server says *Model not loaded* and its log shows `Request received for /api/unload` | Something other than Marginalia unloads the model (the extension never calls `/api/unload`): typically a startup wrapper in the container that waits for the server to answer and then unloads the model "to keep boot cheap". Its wait can end only after the first piece, because the single-threaded server was busy, and the unload then lands in the middle of the batch (a `urllib` timeout traceback in the container log is that wrapper waiting). The pattern to look for in the compose file is a `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"`. Replace it with `command: ["python3", "server.py"]`: a start alone gives a loaded Turbo, and the unload only ever served to keep the card free after a boot, which a container that the controller starts and stops does not need. To tell who sent it, read the log of the extension (*Admin → Extensions → Log*): it lists every request before and after a batch with its address and the time it was answered, and when the pieces start and end; the steps of the GPU lock are in the application log. An unload that comes while the log says the batch is running, or from an address that is not in the list, is not the extension's. |
| The batch stops in the middle (the log of the extension says *Cannot reach*, or the server's log just ends) and a restart by hand works | The server died, typically killed by the system for taking all the memory (`dmesg \| grep -i oom` on the host: a `python3` process of many GB). The extension then restarts it itself (the requests after the batch, the release and acquire steps of the GPU lock, then the requests before it) and makes the piece again once; when the server cannot be brought back, or is gone again at once, the rest of the batch fails at once and the log says why. To keep a leaking server from getting that far set **Restart the server after (pieces)** in the backend (for example 100), and a `mem_limit` on the container so that the system kills only it. |
| Higgs on ComfyUI: after some 15 pieces every piece fails with *Higgs failed on the server: CUDA out of memory* (`Tried to allocate 1.45 GiB`), until ComfyUI is restarted | The audio codec of Higgs is never freed: transformers 5.15.1 keeps every codec it loaded in a cache (`@lru_cache` on a method of `HiggsAudioV2TokenizerModel`), about 770 MB of the card in fp32 for every reload of the model, and the suite reloads it for every piece once ComfyUI has unloaded it. Set **Restart the server after (pieces)** in the backend to 10, or clear that cache when the suite drops the model (`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`) until transformers fixes it. |
| The conversion fails at once with the answer of the proxy | The first acquire step of the GPU lock failed (a wrong key, the unload route not found); the list stops there on purpose. |
| The host runs out of memory when the batch starts | The language model was still on the card: the unload step is missing from the speech lock or is not first, or the AI of the language model has no lock of the same GPU. |
| Japanese is read as nonsense | `pykakasi` is missing in the image of the server; the backend must also be the multilingual one for that piece. |
| The upload of a clip fails behind a proxy | The proxy has to pass a multipart body (`/upload_reference`) unchanged. Not tested through LiteLLM pass-through; use a voice file of the server (`predefined:Name.wav`) until it works. |
| Another user's batch unloads the model under yours | Every backend and AI on one card must name a lock of the same [GPU](../administration/gpus.md): only then do they take turns. A backend without a lock does not wait for anyone. Two Marginalia installations on one card do not share a GPU. |
