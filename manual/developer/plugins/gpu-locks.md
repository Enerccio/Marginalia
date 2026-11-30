---
label: GPU locks
order: 63
covers:
  - marginalia/src/main/resources/migration/V29__gpus.sql
  - marginalia/src/main/resources/migration/V30__gpu_used_outside.sql
  - marginalia/plugins/image-generator/src/main/java/com/github/enerccio/marginalia/extensions/imagegenerator
  - marginalia/plugins/audiobook/src/main/java/com/github/enerccio/marginalia/extensions/audiobook
  - marginalia/libs/http-hooks
verified: 2c9f33fb7
---

# GPU locks

One graphics card shared by several models and servers (a language model, an image server, a speech server) is managed by the
platform's `GpuService`: the entities `Gpu`, `GpuLock` and `GpuStep`, the turns, the variables of the steps and the use from a
plugin are described in the documentation of LLM Vaadin Commons, **[GPU locks](https://enerccio.github.io/llm-vaadin-commons/gpu-locks/)**.

What Marginalia adds:

- The administrator sets the cards and locks up in *Admin → GPUs* (`GpuPanel`); the user side is in the manual,
  [GPUs](../../user/administration/gpus.md).
- The tables are created by Marginalia's migrations `V29__gpus.sql` and `V30__gpu_used_outside.sql`.
- An `OpenAICompatible` AI takes the lock of its `gpuLock` for every request (`GatedInferenceService`) and passes its model id.
- Two plugins take a lock per job, never per window: the **Image Generator** for one image (`ImageJob`, with the model of its
  backend) and the **Audiobook** for one batch of speech (`SpeechBatch`, with the model of its backend and of its recognizer; its
  restart of a dead server calls `reload()`). The library [http-hooks](libraries/http-hooks.md) gives them the lock select of
  their settings.
