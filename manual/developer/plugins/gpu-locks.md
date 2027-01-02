---
label: GPU locks
order: 63
covers:
  - marginalia/src/main/resources/migration/V29__gpus.sql
  - marginalia/src/main/resources/migration/V30__gpu_used_outside.sql
  - marginalia/src/main/resources/migration/V34__gpu_card_arbiter.sql
  - tools/gpu-control
  - marginalia/plugins/image-generator/src/main/java/com/github/enerccio/marginalia/extensions/imagegenerator
  - marginalia/plugins/audiobook/src/main/java/com/github/enerccio/marginalia/extensions/audiobook
  - marginalia/libs/http-hooks
verified: 696eadace
---

# GPU locks

One graphics card shared by several models and servers (a language model, an image server, a speech server) is managed by the
platform's `GpuService`: the entities `Gpu`, `GpuLock` and `GpuStep`, the turns, the variables of the steps and the use from a
plugin are described in the documentation of LLM Vaadin Commons, **[GPU locks](https://enerccio.github.io/llm-vaadin-commons/gpu-locks/)**.

What Marginalia adds:

- The administrator sets the cards and locks up in *Admin → GPUs* (`GpuPanel`); the user side is in the manual,
  [GPUs](../../user/administration/gpus.md).
- The tables are created by Marginalia's migrations `V29__gpus.sql`, `V30__gpu_used_outside.sql`, `V32__gpu_lock_always_steps.sql`
  and `V34__gpu_card_arbiter.sql` (the card arbiter: `gpus.arbiter_url` / `arbiter_token`, `gpu_locks.card_models` / `card_containers`).
- The **card arbiter** a GPU can name is `tools/gpu-control` (Python, standard library only): its WebSocket `/gpu/lease` keeps one
  holder of the card at a time (`CardArbiter`, FIFO, `release_requested` to the holder when someone waits) and switches the card itself
  (`switch_card`: unload the routers' other models, stop the other containers except `GPU_CONTROL_KEEP_RUNNING`, ensure the asked
  containers, load the asked models). The protocol is in its README and at the top of `gpu_control.py`; its tests are
  `test_gpu_control.py` (`CardArbiterTest` for the queue, `LeaseSocketTest` over a real WebSocket against the stand-in router and
  Docker daemon). The platform's client is `WebSocketCardLeaseClient`.
- An `OpenAICompatible` AI takes the lock of its `gpuLock` for every request (`GatedInferenceService`) and passes its model id.
- Two plugins take a lock per job, never per window: the **Image Generator** for one image or for reading the LoRAs of its server (`ImageJob`, with the model of its
  backend) or for a batch another extension draws (`ImageBatch`; a backend with a gate of its own takes no lock) and the **Audiobook** for one batch of speech (`SpeechBatch`, with the model of its backend and of its recognizer; its
  restart of a dead server calls `reload()`). The library [http-hooks](libraries/http-hooks.md) gives them the lock select of
  their settings.
