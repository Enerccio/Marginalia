---
label: 设置语音服务器
order: 28
---

# 为有声书设置语音服务器

[有声书](audiobook.md)扩展需要一个可以通过 HTTP 访问的 **Chatterbox-TTS-Server**（[devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server)，FastAPI，MIT 许可证）。本页讲的是服务器一侧。这里的内容是在一台机器上试验得出的（一块 32 GB 的 AMD Radeon AI PRO R9700，前面是 LiteLLM，`llama-server` 使用路由模式）；你的硬件和代理可能需要不同的取值。

<a id="which-setup-is-yours"></a>

## 你属于哪种情况？

| 你的情况 | 该怎么做 |
|---|---|
| 语音服务器运行在**另一台机器**上、运行在 CPU 上，或者运行在一块**除语言模型外**还有足够空间的显卡上 | 运行服务器，把它的地址填入后端，**不选择 GPU 锁**。无需其他操作。 |
| 语音服务器和语言模型**共用一块显卡**，而且放不下两者 | 你需要一个 [GPU 锁](../administration/gpus.md)：它的**获取**步骤负责释放显卡并启动语音服务器，**释放**步骤负责停止语音服务器。本页其余部分都与此有关。 |
| 语言模型是云端模型 | 没有什么需要释放：把语音服务器运行在任何你喜欢的地方，不选择 GPU 锁。 |

所以：**是的，只有当两个模型在同一块 GPU 上轮流使用时，才需要前置和后置请求。** 轮流交替正是由它们实现的：插件只在一个*批次*（你一次点击启动的全部内容）前后各发出一次，而不是在每个部分前后都发出。

<a id="1-the-speech-server"></a>

## 1. 语音服务器

在容器中（或从源代码）运行 Chatterbox-TTS-Server，使 `GET /api/model-info` 能够正常响应。需要注意的事项：

- **模型。** Turbo（`chatterbox-turbo`）是扩展的默认模型，也是测试中听起来最好的；只有当文本所用语言与书本身的语言不同时，才需要多语言模型。模型在服务器的 `config.yaml`（或 `POST /save_settings` 和 `POST /restart_server`）中设置。后端的*语音模型*必须是服务器在其 GPU 锁的获取步骤之后所加载的那个模型。
- **日语需要镜像中带有 `pykakasi`。** 没有它，服务器会记录 *pykakasi not available - Japanese text processing skipped*，并把汉字读错。请把 `RUN python3 -m pip install --no-cache-dir pykakasi` 添加到它的 Dockerfile 中（在 `COPY . .` 之前）。希伯来语、俄语和中文的软件包也存在同样的静默跳过问题。
- **声音**是服务器 `reference_audio/` 文件夹中的文件（请挂载该文件夹，这样它们不会丢失）。扩展会在批次开始前自行上传你的演员的音频片段（`POST /upload_reference`），名称由片段的哈希值生成。服务器没有删除接口：片段会在那里不断堆积。
- 服务器**没有身份验证**。不要公开它的端口；如果它不在私有网络中，请在前面放一个代理。
- `restart: "no"` 适用于由其他程序按需启动的容器。`restart: unless-stopped` 会在开机时启动它，白白占用显卡。

在后端中（*Settings → Extension Settings → Audiobook Settings*）填入它的地址；如果服务器确实在本机或你的网络中，请勾选*服务器在本机或我的网络中*，然后点击**测试连接**：看到 *the server answers, the model is loaded* 就说明成功了。
扩展会访问 `/tts`（完整参数集：声音、语言、夸张度、CFG 权重、温度、语速、种子）以及 `GET /api/model-info`、`/get_predefined_voices`、`/get_reference_files`、`/upload_reference`。如果你和服务器之间有代理，它必须放行所有这些请求。

<a id="higgs-audio-v3-in-comfyui"></a>

## ComfyUI 中的 Higgs Audio v3

使用 **Higgs Audio v3 in ComfyUI** 语音模型的后端，是与装有 [TTS Audio Suite](https://github.com/comfyanonymous/ComfyUI) 节点的 [ComfyUI](https://github.com/diodiogod/TTS-Audio-Suite) 通信，而不是与 Chatterbox-TTS-Server 通信。它的地址就是 ComfyUI 的地址（例如 `http://gpu-server:8188`）。这是在同一块 AMD R9700 上、使用 `yanwk/comfyui-boot:rocm` 镜像搭建的。

1. **安装该套件**到 ComfyUI 的 `custom_nodes` 文件夹中（`git clone https://github.com/diodiogod/TTS-Audio-Suite`）。它的 Python 包会装进容器。若想在容器重新创建后保留这些包，请给 pip 指定一个位于卷上的文件夹：把 `PIP_USER=true` 添加到容器的环境变量中，并挂载 `./storage/local:/root/.local`。
2. **绝对不要让 pip 替换镜像自带的 torch**（CUDA 版本会取代 ROCm 版本）。把已安装的版本写入一个文件，并以它作为约束条件进行安装：
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   不要整体运行该套件的 `install.py`：它可能会重新安装 torch。`librosa` 不在它的 `requirements.txt` 中，没有它套件无法加载。
3. **模型**：`hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b`（约 8 GB），也可以让套件在第一次使用时自行下载。它需要约 8 GB 的显存。
4. 当 ComfyUI 和该节点都就绪时，后端中的**测试连接**会显示 *the server answers* 以及该节点的模型。

扩展对它所做的操作如下：把演员阵容的音频片段上传到 ComfyUI 的输入文件夹（`POST /upload/image`，名称由片段生成）；通过 `GET /object_info` 列出套件中的声音和音频片段；为每个片段向 `/prompt` 提交它自己的工作流；在 `/history` 上等待，并从 `/view` 获取音频（该工作流还会把 TTS 节点的生成信息交给核心的 `PreviewAny` 节点：套件在出错时会返回一秒钟的静音，并且运行显示为成功，只有这份信息才能表明该片段失败了，这样该片段会连同原因一起报错，而不是被保留下来）：如果 Marginalia 一侧有 ffmpeg，则获取 flac 格式，在最后一个词之后裁剪、淡出，再存为 mp3 或 wav；如果没有 ffmpeg，则获取 ComfyUI 的 mp3，不做裁剪（此时无法以 wav 格式存储）。**每个片段之后，它都会以 `{"free_memory": true}` 调用 `POST /free`**：在 R9700 上，已加载的模型连续生成第三个片段时会使显卡崩溃（`HSA_STATUS_ERROR_EXCEPTION`，ComfyUI 退出）；在片段之间清空内存可以保持模型已加载并避免这个问题，代价是每个片段大约多 3 秒。ComfyUI 在批次前后的启动和停止，使用与语音服务器相同类型的请求（[这些步骤](#the-steps)）。

**在 AMD 显卡上请使用 fp32。** 使用精度 `auto`（在 R9700 和 ROCm 7.2 上为 bf16）时，许多片段出来的是乱码、音效（一句关于敲击的台词变成了十一下敲门声）或错误的声音，而更换种子只是在碰运气。同样的片段在 fp32 下则一字不差。后端的**精度**默认是 fp32；它需要约 16 GB 的显存。套件中的 Granite 语音识别在 bf16 下有同样的问题（从第二次识别起出现乱码），所以扩展也以 float32 运行它。

**音频片段的清理**（[音频片段的清理](audiobook.md#cleanup-of-clips)）还会用到同一套件中的另外两个节点：`VocalRemovalNode`（分离模型）和 `VoiceFixerNode`，以及 ComfyUI 的 `LoadAudio` 和 `SaveAudio`；不需要其他节点包。套件会在第一次使用时下载模型（MelBand Roformer 模型每个约 900 MB）。在 R9700 上，MelBand 模型（人声、降噪）和声音修复器都能正常工作，一段 16 秒的片段大约需要 25 秒。UVR 模型起初则不行：

- `UVR-DeEcho-DeReverb`（*Remove echo* 和 *Film or game clip* 会用到）失败，报错 `module 'samplerate' has no attribute 'resample'`。容器里装的是 `samplerate` 0.1.0，这是一个需要系统库 `libsamplerate` 的封装，而镜像里没有这个库。当前版本的包自带该库；请连同 torch 的版本锁定一起安装，然后重启 ComfyUI：
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  之后，一段 16 秒的片段去混响大约需要 5 秒。
- `UVR-DeNoise` 下载失败（套件的地址返回 404）；要使用它，请手动把文件放进 `models/TTS/UVR/`。MelBand 降噪模型不需要这一步，它正是默认清理所用的模型。

套件中的 **Fish Audio S2 Pro** 引擎在那块显卡上无法工作：它输出的音频是无效数值（NaN）。Higgs Audio v3 的权重采用研究和非商业许可证。
<a id="dramabox-in-comfyui"></a>

## ComfyUI 中的 DramaBox

使用语音模型 **ComfyUI 中的 DramaBox** 的后端，与 Higgs 使用同一个 ComfyUI 和同一个 [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite)（即上文的第 1 步和第 2 步）。不同之处如下：

- **模型**会在首次使用时由该套件下载（约 16 GB），并且需要占用约 24 GB 显存，因此在 32 GB 的显卡上无法与 Higgs 同时放下。它需要支持 CUDA 或 ROCm 的显卡。
- 当 ComfyUI 中有节点 `DramaBoxEngineNode` 时，**测试连接**会显示*服务器有响应*以及模型的信息。
- 扩展会发送自己的提示词，并使用该节点的默认设置（`duration_multiplier` 1.1、`memory_mode` fast、`precision` auto），并且与 Higgs 一样，在每次生成之后释放内存。
- **Higgs 和 DramaBox 共用一个 ComfyUI**：当引擎切换时，扩展会先让 ComfyUI 卸载模型。请为每个后端分别设置一个独立的 [GPU 锁](../administration/gpus.md)，其释放步骤是停止 ComfyUI，具体做法见[下文](#one-gpu-for-the-model-and-the-speech)：ComfyUI 可能会把已卸载的模型保留在服务器的内存中。
- 该模型采用 **LTX-2 Community License** 许可，参见 [DramaBox](audiobook.md#dramabox-acted-emotions)。

<a id="one-gpu-for-the-model-and-the-speech"></a>

## 让模型与语音共用一块 GPU

装着语言模型的显卡没有空间再放语音模型。管理员需要在 [Admin → GPUs](../administration/gpus.md) 中一次性设置好切换：为每一种可能加载到该显卡上的内容配置一块 GPU 和一个锁，然后在语言模型的 AI 设置和语音后端中选择对应的锁。对任何代理来说，方案都是一样的：

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

当 GPU 上装着语言模型时，语音后端的一个批次（或一个试听样本）会先执行语音锁的获取步骤，然后处理所有片段；之后 GPU 上会一直保持加载着语音服务器。下一次发往语言模型的请求会等待该批次完成，执行语音锁的释放步骤（停止服务器），然后继续。连续多个批次和样本只需承担一次切换的开销。

**顺序不能调换。** 在测试中，语言模型占用着显卡时就启动语音容器，会把主机内存占满（30 GB 内存、交换空间都用完，随后 OOM killer 还终止了其他服务）：卸载**必须先做**。第一个失败的获取步骤会终止整个步骤列表，因此不会在已满的显卡上启动任何东西；而当某个释放步骤失败时，下一个锁根本不会被加载（GPU 可能仍然是满的），任务会带着错误信息失败。无论其中某一个释放步骤出现什么情况，所有释放步骤都会执行。

**Higgs、DramaBox、语音识别和音频片段清理共用一个 ComfyUI** 时，各自都要有一个独立的锁，所有锁的步骤相同（获取：卸载语言模型，启动 ComfyUI；释放：停止 ComfyUI）。ComfyUI 会把它卸载过的模型保留在服务器内存中（fp32 的 Higgs 约 16 GB），在测试中，紧接着再加载语音识别模型就让服务器内存耗尽了；每个都有自己的锁时，每次切换都会重启 ComfyUI，因此任何时候只会加载其中一个。

为什么要*停止*容器，而不是在服务器内部卸载模型：在服务器内部卸载，多次切换模型之后仍会有约 1 GB 的显存被占用；停止容器则可以完全释放。

<a id="the-steps"></a>

### 步骤

每个步骤包含方法、地址、请求头、请求体、超时时间和之后的等待时间（秒）；请求头是加密存储的，因此可以把代理的密钥写进去（`Authorization: Bearer ...`）。如果所有请求前面都有一个 LiteLLM，语音锁的步骤如下（*Before 1* 到 *3* 是它的获取步骤，*After 1* 是它的释放步骤）：

| | 方法和地址 | 请求头 | 请求体 | 作用 |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`, `Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | 卸载语言模型；由钩子自己应答，耗时 1 到 2 秒。 |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | 启动语音容器，并在服务器就绪时应答（约 13 秒）。 |
| Before 3（仅当服务器启动时不带模型） | `POST http://litellm:4000/gpu/tts/load` | | | 加载模型（8 到 14 秒，首次下载时为 50 秒）。 |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | 停止容器（不到 1 秒）。 |

对于 **Higgs** 后端，*Before 2* 是 `POST http://litellm:4000/gpu/comfy/start`（ComfyUI 启动完成时应答，约 15 秒；模型会随第一个片段加载），没有 *Before 3*，*After 1* 是 `POST http://litellm:4000/gpu/comfy/stop`。这两个透传端点写在 `tools/gpu-control` 的 README 中。

语言模型会自己恢复：下一次普通请求会让路由器重新加载它（大型模型约需一分钟；若使用[提示词缓存钩子](../prompt-cache.md)，你当前会话的缓存也会恢复），因此批次结束后不需要再专门发请求来加载它。

没有 LiteLLM 时，同样的请求会发往任何负责启动和停止你的容器的服务；唯一的规则就是上面的顺序。

<a id="what-answers-those-addresses"></a>

### 谁来应答这些地址

- **`X-Llama-Unload`** 由 LiteLLM 的钩子 `gpu_unload.py` 应答，其代码在[为另一个模型释放 GPU](../prompt-cache.md#freeing-the-gpu-for-another-model) 中有说明（不使用缓存钩子也能工作）。对于路由 `openai/*`，请求体中的模型名称必须以 `openai/` 开头：否则会返回 400，而此时模型已经被卸载了。
- **`/gpu/tts/start`、`/stop`、`/load`** 是 LiteLLM 的**透传端点（pass-through endpoints）**，指向仓库中的小型控制器 `tools/gpu-control`，它按名称启动和停止容器。它的 README 中有带 **Docker socket proxy** 的 compose 文件（这样控制器只能启动和停止容器，不能做别的事；socket 本身就相当于主机上的 root 权限），以及容易设置错的几项：`POST=1`、`ALLOW_START=1`、`ALLOW_STOP=1`、**`CONTAINERS=0`**。在 LiteLLM 中：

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

  （容器名为 `chatterbox`，`GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info` 告诉控制器要等待什么；控制器的令牌只保存在它的 `.env` 和 LiteLLM 的环境变量中，Marginalia 始终只持有 LiteLLM 的密钥）。
- **所有容器和 LiteLLM 共用一个 Docker 网络**（`docker network create ai`，只需创建一次）。请把 `networks: [default, ai]` 和外部网络 `ai` 写进每个 compose 文件：手动执行的 `docker network connect` 会在容器重新创建时丢失。

<a id="checking-it"></a>

## 检查

1. `curl http://<speech server>/api/model-info` 有响应（启动之后 `loaded` 为 true）。
2. 在后端中点击**测试连接**，应提示模型已加载。如果 GPU 锁是唯一启动服务器的方式，请在选择了该锁的情况下测试：*服务器有响应，但未加载模型*，说明这是一个刚停止后又启动、仍需加载模型的服务器。
3. 用**转换为音频**转换一个简短的部分。窗口会显示各个片段的生成过程；完成后，语音容器应已停止，`nvidia-smi` / `nvtop` / `rocm-smi` 显示显卡重新空闲。
4. 如果模型加载后的第一次调用耗时较长，那是引擎在预热（只发生一次，第一次运行时为 28 秒，之后再没有出现）。
<a id="troubleshooting"></a>

## 故障排查

| 现象 | 原因 |
|---|---|
| *No model is loaded* / 503 "TTS engine model is not currently loaded" | 服务器启动时没有加载模型(某个启动包装脚本把模型卸载了一次):请把步骤 **Before 3** 加入锁的获取步骤中。 |
| 前几个片段能正常生成,随后服务器提示 *Model not loaded*,日志中出现 `Request received for /api/unload` | 卸载模型的不是 Marginalia(扩展从不调用 `/api/unload`):典型情况是容器中的启动包装脚本,它等待服务器应答后就把模型卸载,以便“减轻启动负担”。由于单线程的服务器正忙,它的等待可能要到第一个片段完成之后才结束,于是卸载恰好发生在批量生成的中途(容器日志中出现 `urllib` 超时的回溯信息,就是该脚本在等待)。在 compose 文件中要找的写法是 `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"`。请把它替换为 `command: ["python3", "server.py"]`:只要启动,Turbo 就已加载;卸载这一步原本只是为了在启动之后让显卡保持空闲,而由控制器启动和停止的容器并不需要这样做。要判断是谁发出了卸载请求,请查看扩展的日志(*Admin → Extensions → Log*):其中列出了批量生成前后的每一个请求,包括地址和应答时间,以及各片段开始和结束的时间;GPU 锁的各个步骤则记录在应用程序日志中。如果卸载发生在日志显示批量生成正在进行的时候,或者来自不在该列表中的地址,那就不是扩展发出的。 |
| 批量生成中途停止(扩展日志显示 *Cannot reach*,或者服务器日志突然中断),而手动重启后又能正常工作 | 服务器已经崩溃,通常是因为占用了全部内存而被系统终止(在主机上查看 `dmesg \| grep -i oom`:会看到一个占用数 GB 内存的 `python3` 进程)。此时扩展会自行重启服务器(依次执行批量生成之后的请求、GPU 锁的释放和获取步骤,再执行批量生成之前的请求),并将该片段重新生成一次;如果服务器无法恢复,或者马上又崩溃,批量生成的其余部分会立即失败,日志中会说明原因。为避免内存泄漏的服务器走到这一步,请在后端中设置 **每隔多少片段重启服务器**(例如 100),并为容器设置 `mem_limit`,这样系统就只会终止该容器。 |
| ComfyUI 上的 Higgs:大约生成 15 个片段之后,每个片段都失败,提示 *Higgs failed on the server: CUDA out of memory*(`Tried to allocate 1.45 GiB`),直到重启 ComfyUI 为止 | Higgs 的音频编解码器始终没有被释放:transformers 5.15.1 会把加载过的每一个编解码器都保存在缓存中(`@lru_cache` 作用于 `HiggsAudioV2TokenizerModel` 的某个方法),模型每重新加载一次,就会占用显卡约 770 MB(fp32)。而 ComfyUI 卸载模型之后,套件会为每个片段重新加载一次。请把后端中的 **每隔多少片段重启服务器** 设为 10,或者在套件丢弃模型时清空该缓存(`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`),直到 transformers 修复这个问题。 |
| 转换立即失败,并显示代理的应答 | GPU 锁的第一个获取步骤失败了(密钥错误,或找不到卸载路由);列表特意在此处停止。 |
| 批量生成开始时主机内存耗尽 | 语言模型仍留在显卡上:语音锁中缺少卸载步骤,或者卸载步骤不在第一位,又或者语言模型的 AI 没有设置同一块 GPU 的锁。 |
| 日语被读成乱码 | 服务器的镜像中缺少 `pykakasi`;此外,该片段所用的后端也必须是多语言版本。 |
| 在代理之后上传音频片段失败 | 代理必须原样传递 multipart 请求体(`/upload_reference`)。尚未通过 LiteLLM 透传进行测试;在问题解决之前,请使用服务器上的语音文件(`predefined:Name.wav`)。 |
| 其他用户的批量任务把模型从你的任务下卸载了 | 同一块显卡上的每个后端和 AI 都必须指定同一个 [GPU](../administration/gpus.md) 的锁:只有这样它们才会轮流使用。没有锁的后端不会等待任何人。同一块显卡上的两个 Marginalia 安装实例不共享同一个 GPU。 |
