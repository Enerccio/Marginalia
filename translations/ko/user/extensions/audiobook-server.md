---
label: 음성 서버 설정하기
order: 28
---

# 오디오북용 음성 서버 설정하기

[오디오북](audiobook.md) 확장 기능을 쓰려면 HTTP로 접속할 수 있는 **Chatterbox-TTS-Server**([devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server),
FastAPI, MIT 라이선스)가 필요합니다. 이 페이지는 서버 쪽 설정을 다룹니다. 여기 적힌 내용은 한 대의 컴퓨터(AMD Radeon AI PRO R9700,
32GB, 모든 것 앞에 LiteLLM을 두고 `llama-server`를 라우터 모드로 사용)에서 시험한 것입니다. 사용하는 하드웨어와 프록시에 따라 다른 값이 필요할 수 있습니다.

<a id="which-setup-is-yours"></a>

## 어떤 구성에 해당하나요?

| 상황 | 해야 할 일 |
|---|---|
| 음성 서버가 **다른 컴퓨터**에서 돌아가거나, CPU에서 돌아가거나, **언어 모델과 함께** 쓸 여유가 있는 카드에서 돌아가는 경우 | 서버를 실행하고, 그 주소를 백엔드에 입력하고, **GPU 잠금은 선택하지 않습니다**. 그 외에 필요한 것은 없습니다. |
| 음성 서버와 언어 모델이 **카드 하나를 나눠 쓰는데** 둘이 함께 들어가지 않는 경우 | [GPU 잠금](../administration/gpus.md)이 필요합니다. 잠금의 **acquire** 단계가 카드를 비우고 음성 서버를 시작하며, **release** 단계가 음성 서버를 멈춥니다. 이 페이지의 나머지 내용이 여기에 해당합니다. |
| 언어 모델이 클라우드 모델인 경우 | 비울 것이 없습니다. 음성 서버를 원하는 곳에서 실행하고 GPU 잠금은 선택하지 않습니다. |

정리하면, **사전 요청과 사후 요청은 두 모델이 GPU 하나를 번갈아 쓸 때만 필요합니다.** 이 요청들이 차례를 만들어 주며, 플러그인은
각 부분마다가 아니라 *일괄 작업*(한 번의 클릭으로 시작한 모든 것) 전후에 한 번씩만 요청합니다.

<a id="1-the-speech-server"></a>

## 1. 음성 서버

Chatterbox-TTS-Server를 컨테이너(또는 소스)에서 실행해 `GET /api/model-info`가 응답하도록 합니다. 중요한 점은 다음과 같습니다.

- **모델.** Turbo(`chatterbox-turbo`)가 확장 기능의 기본값이며 시험에서 가장 소리가 좋았습니다. 다국어 모델은 책과 다른 언어의 텍스트에만 필요합니다. 모델은 서버의 `config.yaml`
  (또는 `POST /save_settings`와 `POST /restart_server`)에서 정합니다. 백엔드의 *음성 모델*은 GPU 잠금의 acquire 단계가 끝난 뒤 서버가 불러 둔 모델과 같아야 합니다.
- **일본어를 쓰려면 이미지에 `pykakasi`가 있어야 합니다.** 없으면 서버가 *pykakasi not available - Japanese text processing skipped*라고 기록하고 한자를 잘못 읽습니다. Dockerfile의 `COPY . .` 앞에 `RUN python3 -m pip install --no-cache-dir pykakasi`를 추가하세요. 히브리어, 러시아어, 중국어 패키지도 같은 식으로 조용히 건너뛰는 문제가 있습니다.
- **목소리**는 서버의 `reference_audio/` 폴더에 있는 파일입니다(유지되도록 마운트하세요). 확장 기능은 일괄 작업 전에 배우의 클립을 직접 업로드하며(`POST /upload_reference`), 이름은 클립의 해시로 만듭니다. 서버에는 삭제 호출이 없어서 클립이 계속 쌓입니다.
- 서버에는 **인증이 없습니다**. 포트를 공개하지 마세요. 사설 네트워크가 아니라면 앞에 프록시를 두세요.
- `restart: "no"`는 다른 무언가가 필요할 때 시작하는 컨테이너에 쓰는 설정입니다. `restart: unless-stopped`는 부팅할 때 컨테이너를 시작해 아무 일도 하지 않으면서 카드를 차지합니다.

백엔드(*Settings → Extension Settings → Audiobook Settings*)에 서버 주소를 입력하고, 서버가 이 컴퓨터나 내 네트워크에 있다면 *서버가 이 컴퓨터나 내 네트워크에 있습니다*에 체크한 다음 **연결 테스트**를 누릅니다. *the server answers, the model is loaded*가 나오면 됩니다.
확장 기능은 `/tts`(전체 매개변수: 목소리, 언어, exaggeration, CFG weight, temperature, speed, seed)와 `GET /api/model-info`, `/get_predefined_voices`, `/get_reference_files`, `/upload_reference`로 통신합니다. 사용자와 서버 사이에 프록시가 있다면 이 모두를 통과시켜야 합니다.

<a id="higgs-audio-v3-in-comfyui"></a>

## ComfyUI의 Higgs Audio v3

음성 모델이 **Higgs Audio v3 in ComfyUI**인 백엔드는 Chatterbox-TTS-Server가 아니라 [TTS Audio Suite](https://github.com/comfyanonymous/ComfyUI)의 노드가 설치된 [ComfyUI](https://github.com/diodiogod/TTS-Audio-Suite)와 통신합니다. 주소는 ComfyUI의 주소입니다(예:
`http://gpu-server:8188`). 같은 AMD R9700에서 `yanwk/comfyui-boot:rocm` 이미지로 설정했습니다.

1. ComfyUI의 `custom_nodes` 폴더에 **스위트를 설치**합니다(`git clone https://github.com/diodiogod/TTS-Audio-Suite`). 스위트의 Python 패키지는 컨테이너에 설치됩니다. 컨테이너를 다시 만들어도 유지하려면 pip에 볼륨 위의 폴더를 지정하세요. 컨테이너 환경에 `PIP_USER=true`를 추가하고
   `./storage/local:/root/.local`를 마운트합니다.
2. **pip이 이미지의 torch를 교체하게 두지 마세요**(CUDA 빌드가 ROCm 빌드를 대체하게 됩니다). 설치된 버전을 파일에 적어 두고, 그 파일을 제약 조건으로 지정해 설치합니다.
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   스위트의 `install.py`를 통째로 실행하지 마세요. torch를 다시 설치할 수 있습니다. `librosa`는 스위트의 `requirements.txt`에 들어 있지 않으며, 이것이 없으면 스위트가 로드되지 않습니다.
3. **모델**: `hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b`(약 8GB)를 쓰거나, 스위트가 처음 사용할 때 내려받게 합니다. 그래픽 카드 메모리가 약 8GB 필요합니다.
4. ComfyUI와 노드가 준비되어 있으면 백엔드의 **연결 테스트**가 노드의 모델과 함께 *the server answers*라고 알려 줍니다.

확장 기능이 하는 일은 다음과 같습니다. 캐스트의 클립을 ComfyUI의 입력 폴더에 업로드하고(`POST /upload/image`, 클립으로 만든 이름 사용), 스위트의 목소리와 클립을 `GET /object_info`로 나열하고, 각 조각마다 자체 워크플로를 `/prompt`에 보내고, `/history`에서 기다린 뒤 `/view`에서 오디오를 가져옵니다(워크플로는 TTS 노드의 생성 정보도 핵심 `PreviewAny` 노드에 넘깁니다. 스위트는 오류가 나도 1초의 무음과 성공한 실행으로 응답하므로, 조각이 실패했음을 알려 주는 것은 이 정보뿐이며, 그러면 그 조각은 보관되지 않고 이유와 함께 실패합니다). Marginalia 쪽에 ffmpeg가 있으면 flac으로 받아 마지막 단어 뒤를 잘라내고 페이드 아웃한 다음 mp3나 wav로 저장하고, ffmpeg가 없으면 ComfyUI의 mp3를 자르지 않고 그대로 받습니다(이 경우 wav 저장은 동작하지 않습니다). **조각마다 끝난 뒤 `POST /free`를
`{"free_memory": true}`와 함께 호출합니다.** R9700에서는 불러 둔 모델로 세 번째 조각을 연달아 만들 때 그래픽 카드가 멈췄습니다(`HSA_STATUS_ERROR_EXCEPTION`, ComfyUI 종료).
조각 사이에 메모리를 비우면 모델을 불러 둔 채로 이를 피할 수 있으며, 조각당 약 3초가 더 걸립니다. ComfyUI는 음성 서버와
같은 종류의 요청으로 일괄 작업 전후에 시작하고 멈춥니다([단계](#the-steps)).

**AMD 카드에서는 fp32를 사용하세요.** 정밀도 `auto`(ROCm 7.2의 R9700에서는 bf16)로는 많은 조각이 알아들을 수 없는 소리, 효과음(두드린다는 문장이
노크 소리 열한 번이 되었습니다), 또는 엉뚱한 목소리로 나왔고, 시드를 바꿔도 운에 따라 달라질 뿐이었습니다. 같은 조각을 fp32로 만들면 단어 하나 틀리지 않았습니다. 백엔드의
**정밀도**는 기본값이 fp32이며 카드 메모리가 약 16GB 필요합니다. 스위트의 Granite 음성 인식도 bf16에서 같은 문제가 있어(두 번째 인식부터 알아들을 수 없는 결과)
확장 기능은 이것도 float32로 실행합니다.

**클립 정리**([클립 정리](audiobook.md#cleanup-of-clips))는 같은 스위트의 노드 두 개, `VocalRemovalNode`(분리
모델)와 `VoiceFixerNode`를 ComfyUI의 `LoadAudio`, `SaveAudio`와 함께 사용하며, 다른 노드 팩은 필요하지 않습니다. 스위트는 모델을 처음 사용할 때 내려받습니다
(MelBand Roformer 모델은 각각 약 900MB입니다). R9700에서는 MelBand 모델(보컬, 노이즈 제거)과 voice fixer가 동작했고, 16초짜리 클립에
약 25초가 걸렸습니다. UVR 모델은 처음에는 동작하지 않았습니다.

- `UVR-DeEcho-DeReverb`(*Remove echo*와 *Film or game clip*이 사용)는 `module 'samplerate' has no attribute 'resample'` 오류로 실패했습니다. 컨테이너에는 `samplerate` 0.1.0이 있었는데, 이 래퍼는 이미지에 없는 시스템 라이브러리 `libsamplerate`가 필요합니다. 현재 패키지는 이를 자체적으로 포함하므로, torch 고정과 함께 설치하고
  ComfyUI를 다시 시작하세요.
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  그 후 잔향 제거는 16초짜리 클립에 약 5초가 걸렸습니다.
- `UVR-DeNoise`는 내려받기에 실패했습니다(스위트의 주소가 404로 응답). 사용하려면 파일을 직접 `models/TTS/UVR/`에 넣으세요. MelBand 노이즈 제거
  모델은 이런 단계가 필요 없으며 기본 정리에 쓰이는 모델입니다.

스위트의 **Fish Audio S2 Pro** 엔진은 그 카드에서 동작하지 않았습니다. 오디오가 잘못된 숫자(NaN)로 나왔습니다. Higgs Audio v3 가중치는
연구용·비상업적 라이선스를 따릅니다.
<a id="dramabox-in-comfyui"></a>

## ComfyUI의 DramaBox

음성 모델 **ComfyUI의 DramaBox** 백엔드는 Higgs와 같은 ComfyUI, 같은 [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite)를 사용합니다(위의 1단계와 2단계). 다른 점은 다음과 같습니다.

- **모델**은 처음 사용할 때 스위트가 내려받으며(약 16 GB), 그래픽 카드 메모리를 약 24 GB 사용하므로 32 GB 카드에서는 Higgs와 함께 올라가지 않습니다. CUDA 또는 ROCm을 지원하는 카드가 필요합니다.
- ComfyUI에 `DramaBoxEngineNode` 노드가 있으면 **연결 테스트**는 모델과 함께 *서버가 응답합니다*라고 알려 줍니다.
- 확장 기능은 노드의 기본 설정(`duration_multiplier` 1.1, `memory_mode` fast, `precision` auto)으로 자체 프롬프트를 보내며, Higgs와 마찬가지로 생성이 끝날 때마다 메모리를 해제합니다.
- **하나의 ComfyUI에서 Higgs와 DramaBox 함께 쓰기**: 엔진이 바뀌면 확장 기능이 먼저 ComfyUI가 모델을 언로드하도록 합니다. 각 백엔드에 [GPU 잠금](../administration/gpus.md)을 따로 지정하고, 그 잠금의 해제 단계에서 [아래](#one-gpu-for-the-model-and-the-speech)에 설명한 대로 ComfyUI를 중지하세요. ComfyUI는 언로드한 모델을 서버 메모리에 계속 보관할 수 있습니다.
- 이 모델에는 **LTX-2 Community License**가 적용됩니다. [DramaBox](audiobook.md#dramabox-acted-emotions)를 참고하세요.

<a id="one-gpu-for-the-model-and-the-speech"></a>

## 하나의 GPU로 모델과 음성 함께 쓰기

언어 모델이 올라가 있는 카드에는 음성 모델이 들어갈 자리가 없습니다. 관리자는 [Admin → GPUs](../administration/gpus.md)에서 교체 설정을 한 번만 해 두면 됩니다. GPU 하나와, 그 GPU에 올릴 수 있는 각 항목마다 잠금을 하나씩 만들고, 언어 모델의 AI 설정과 음성 백엔드에서 사용할 잠금을 고릅니다. 어떤 프록시를 쓰든 계획은 같습니다.

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

음성 백엔드의 일괄 작업(또는 샘플)은 GPU에 언어 모델이 올라가 있으면 음성 잠금의 획득 단계를 실행한 다음 모든 조각을 처리합니다. 그 뒤에도 GPU에는 음성 서버가 올라간 채로 남습니다. 언어 모델에 대한 다음 요청은 일괄 작업이 끝나기를 기다렸다가 음성 잠금의 해제 단계(서버 중지)를 실행한 뒤 진행됩니다. 일괄 작업과 샘플이 연달아 이어져도 교체 비용은 한 번만 듭니다.

**순서는 바꿀 수 없습니다.** 언어 모델이 카드를 차지한 상태에서 음성 컨테이너를 시작했더니, 테스트에서 호스트 메모리가 가득 찼습니다(RAM 30 GB, 스왑, 그다음 OOM killer가 다른 서비스를 종료했습니다). 언로드가 **반드시 먼저** 와야 합니다. 실패한 첫 번째 획득 단계에서 목록이 끝나므로 가득 찬 카드에서는 아무것도 시작되지 않습니다. 해제 단계가 실패하면 GPU가 아직 가득 차 있을 수 있으므로 다음 잠금은 아예 로드하지 않고 작업이 오류와 함께 실패합니다. 해제 단계는 그중 하나에 무슨 일이 생기든 모두 실행됩니다.

**하나의 ComfyUI에서 Higgs, DramaBox, 음성 인식, 클립 정리를 함께 쓰는 경우** 각각 자기 잠금을 가지며, 모두 같은 단계를 씁니다(획득: 언어 모델 언로드, ComfyUI 시작. 해제: ComfyUI 중지). ComfyUI는 언로드한 모델을 서버 메모리에 보관하고(fp32 Higgs는 약 16 GB), 테스트에서는 그 옆에 음성 인식을 로드하자 서버 메모리가 부족해졌습니다. 잠금을 각각 두면 전환할 때마다 ComfyUI가 재시작되므로 한 번에 하나만 로드됩니다.

서버 안에서 모델을 언로드하지 않고 컨테이너를 *중지*하는 이유: 서버 안에서 언로드했더니 모델을 여러 번 교체한 뒤 카드의 약 1 GB가 계속 점유된 채로 남았습니다. 컨테이너를 중지하면 모두 해제됩니다.

<a id="the-steps"></a>

### 단계

각 단계는 메서드, 주소, 헤더, 본문, 타임아웃, 그리고 이후 대기 시간(초)으로 이루어집니다. 헤더는 암호화되어 저장되므로 프록시의 키를 헤더에 적어 넣어도 됩니다(`Authorization: Bearer ...`). 모든 요청 앞에 LiteLLM이 있을 때 음성 잠금의 단계는 다음과 같습니다(*Before 1*~*3*은 획득 단계이고, *After 1*은 해제 단계입니다).

| | 메서드와 주소 | 헤더 | 본문 | 동작 |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`, `Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | 언어 모델을 언로드합니다. 훅이 직접 응답하며 1~2초 걸립니다. |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | 음성 컨테이너를 시작하고, 서버가 준비되면 응답합니다(약 13초). |
| Before 3 (서버가 모델 없이 시작되는 경우에만) | `POST http://litellm:4000/gpu/tts/load` | | | 모델을 로드합니다(8~14초, 처음 내려받을 때는 50초). |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | 컨테이너를 중지합니다(1초 미만). |

**Higgs** 백엔드에서는 *Before 2*가 `POST http://litellm:4000/gpu/comfy/start`이고(ComfyUI가 올라오면 응답하며 약 15초 걸립니다. 모델은 첫 번째 조각과 함께 로드됩니다), *Before 3*은 없으며, *After 1*은 `POST http://litellm:4000/gpu/comfy/stop`입니다. 두 패스스루는 `tools/gpu-control`의 README에 있습니다.

언어 모델은 저절로 돌아옵니다. 다음 일반 요청이 오면 라우터가 모델을 로드하므로(큰 모델은 약 1분 걸립니다. [프롬프트 캐시 훅](../prompt-cache.md)이 있으면 세션의 캐시가 복원됩니다) 일괄 작업 뒤에 따로 요청을 보낼 필요는 없습니다.

LiteLLM이 없다면 같은 요청이 컨테이너를 시작하고 중지하는 어떤 수단으로든 전달됩니다. 지켜야 할 규칙은 위의 순서뿐입니다.

<a id="what-answers-those-addresses"></a>

### 이 주소에 응답하는 것

- **`X-Llama-Unload`**에는 LiteLLM의 훅 `gpu_unload.py`이 응답합니다. 코드와 함께 [다른 모델을 위해 GPU 비우기](../prompt-cache.md#freeing-the-gpu-for-another-model)에 설명되어 있습니다(캐시 훅 없이도 동작합니다). 라우트가 `openai/*`이면 본문의 모델 이름은 `openai/`로 시작해야 합니다. 다른 이름이면 모델이 언로드된 *뒤에* 400으로 응답합니다.
- **`/gpu/tts/start`, `/stop`, `/load`**은 저장소의 작은 컨트롤러 `tools/gpu-control`로 연결되는 LiteLLM **패스스루 엔드포인트**입니다. 이 컨트롤러는 이름으로 컨테이너를 시작하고 중지합니다. 컨트롤러의 README에는 **Docker socket proxy**가 포함된 compose 파일(컨트롤러가 컨테이너를 시작하고 중지하는 일만 할 수 있도록 하기 위한 것이며, 소켓 자체는 호스트의 root 권한입니다)과 틀리기 쉬운 설정인 `POST=1`, `ALLOW_START=1`, `ALLOW_STOP=1`, **`CONTAINERS=0`**이 있습니다. LiteLLM에서는 다음과 같이 합니다.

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

  (컨테이너 이름은 `chatterbox`이고, `GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info`는 컨트롤러에 무엇을 기다릴지 알려 줍니다. 컨트롤러의 토큰은 `.env`와 LiteLLM의 환경 변수에만 두며, Marginalia가 가지는 것은 LiteLLM의 키뿐입니다).
- **모든 컨테이너와 LiteLLM은 하나의 Docker 네트워크를 공유합니다**(`docker network create ai`, 한 번만 실행). 각 compose 파일에 `networks: [default, ai]`과 외부 네트워크 `ai`를 넣으세요. 손으로 실행한 `docker network connect`은 컨테이너를 다시 만들면 사라집니다.

<a id="checking-it"></a>

## 확인하기

1. `curl http://<speech server>/api/model-info`가 응답합니다(시작 직후에는 `loaded`가 true).
2. 백엔드의 *연결 테스트*에서 모델이 로드되었다고 나옵니다. 서버를 시작하는 것이 GPU 잠금뿐이라면 잠금을 고른 상태에서 테스트하세요. *서버가 응답합니다, 로드된 모델이 없습니다*는 중지했다가 시작한 서버가 아직 모델을 로드해야 할 때의 응답입니다.
3. **오디오로 변환**에서 짧은 부분 하나를 변환해 보세요. 창에 조각이 만들어지는 과정이 표시되고, 끝난 뒤에는 음성 컨테이너가 중지되어 있어야 하며 `nvidia-smi` / `nvtop` / `rocm-smi`에서 카드가 다시 비어 있는 것으로 나옵니다.
4. 모델을 로드한 뒤 첫 호출이 오래 걸린다면 엔진이 예열되는 것입니다(한 번뿐이며, 첫 실행에서 28초였고 이후에는 나타나지 않았습니다).
<a id="troubleshooting"></a>

## 문제 해결

| 증상 | 원인 |
|---|---|
| *No model is loaded* / 503 "TTS engine model is not currently loaded" | 서버가 빈 상태로 시작되었습니다(모델을 한 번 내려 버리는 시작 래퍼 때문입니다). 잠금의 획득 단계에 **Before 3** 단계를 추가하세요. |
| 처음 몇 조각은 만들어지지만, 이후 서버가 *Model not loaded*라고 답하고 로그에 `Request received for /api/unload`가 나타남 | Marginalia가 아닌 다른 무언가가 모델을 내리고 있습니다(확장 기능은 `/api/unload`을 절대 호출하지 않습니다). 대표적인 경우는 컨테이너의 시작 래퍼로, 서버가 응답할 때까지 기다린 다음 "부팅 비용을 줄이기 위해" 모델을 내립니다. 단일 스레드 서버가 바빴기 때문에 이 래퍼의 대기가 첫 번째 조각이 끝난 뒤에야 끝날 수 있고, 그러면 모델 내리기가 일괄 처리 도중에 실행됩니다(컨테이너 로그의 `urllib` 타임아웃 트레이스백은 이 래퍼가 기다리고 있다는 표시입니다). compose 파일에서 찾아야 할 패턴은 `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"`입니다. 이를 `command: ["python3", "server.py"]`로 바꾸세요. 시작만 하면 Turbo가 로드된 상태가 되고, 모델 내리기는 부팅 후 카드를 비워 두는 용도로만 쓰였는데, 컨트롤러가 시작하고 멈추는 컨테이너에는 그럴 필요가 없습니다. 누가 보냈는지 확인하려면 확장 기능의 로그(*Admin → Extensions → Log*)를 읽어 보세요. 일괄 처리 전후의 모든 요청이 주소와 응답 시각과 함께 나열되고, 조각이 시작되고 끝나는 시점도 표시됩니다. GPU 잠금의 단계는 애플리케이션 로그에 있습니다. 로그에 일괄 처리가 진행 중이라고 되어 있는데 모델 내리기가 들어왔거나, 목록에 없는 주소에서 왔다면 확장 기능이 보낸 것이 아닙니다. |
| 일괄 처리가 도중에 멈추고(확장 기능의 로그에 *Cannot reach*가 나오거나 서버 로그가 그냥 끊김) 수동으로 다시 시작하면 동작함 | 서버가 종료되었습니다. 대개 메모리를 전부 차지해서 시스템이 강제 종료한 경우입니다(호스트에서 `dmesg \| grep -i oom`를 확인하면 수 GB짜리 `python3` 프로세스가 보입니다). 이 경우 확장 기능이 직접 서버를 다시 시작하고(일괄 처리 이후의 요청, GPU 잠금의 해제 및 획득 단계, 그다음 일괄 처리 이전의 요청 순서) 해당 조각을 한 번 다시 만듭니다. 서버를 되살리지 못하거나 곧바로 다시 죽으면 나머지 일괄 처리는 즉시 실패하고, 로그에 이유가 기록됩니다. 메모리가 새는 서버가 그 지경까지 가지 않게 하려면 백엔드에서 **다음 조각 수 후 서버 다시 시작**을 설정하고(예: 100), 컨테이너에 `mem_limit`를 지정해 시스템이 그 컨테이너만 종료하도록 하세요. |
| ComfyUI의 Higgs: 약 15조각 이후 ComfyUI를 다시 시작할 때까지 모든 조각이 *Higgs failed on the server: CUDA out of memory*(`Tried to allocate 1.45 GiB`)로 실패함 | Higgs의 오디오 코덱이 해제되지 않습니다. transformers 5.15.1은 불러온 모든 코덱을 캐시에 보관하며(`HiggsAudioV2TokenizerModel`의 메서드에 있는 `@lru_cache`), 모델을 다시 불러올 때마다 fp32 기준으로 카드 메모리 약 770 MB가 쓰입니다. ComfyUI가 모델을 내리고 나면 스위트는 조각마다 모델을 다시 불러옵니다. 백엔드에서 **다음 조각 수 후 서버 다시 시작**을 10으로 설정하거나, transformers가 수정될 때까지 스위트가 모델을 버릴 때 그 캐시를 비우세요(`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`). |
| 변환이 프록시의 응답과 함께 즉시 실패함 | GPU 잠금의 첫 번째 획득 단계가 실패했습니다(잘못된 키, 찾을 수 없는 모델 내리기 경로 등). 목록은 의도적으로 그 지점에서 중단됩니다. |
| 일괄 처리가 시작될 때 호스트의 메모리가 부족해짐 | 언어 모델이 아직 카드에 남아 있었습니다. 음성 잠금에 모델 내리기 단계가 없거나 첫 번째가 아니거나, 언어 모델의 AI에 같은 GPU의 잠금이 지정되어 있지 않은 경우입니다. |
| 일본어가 엉뚱하게 읽힘 | 서버 이미지에 `pykakasi`가 없습니다. 해당 조각에는 백엔드도 다국어용이어야 합니다. |
| 프록시 뒤에서 클립 업로드가 실패함 | 프록시가 multipart 본문(`/upload_reference`)을 그대로 통과시켜야 합니다. LiteLLM 패스스루를 통한 방식은 테스트되지 않았습니다. 동작할 때까지는 서버의 음성 파일(`predefined:Name.wav`)을 사용하세요. |
| 다른 사용자의 일괄 처리가 내 일괄 처리 아래에서 모델을 내림 | 한 카드를 쓰는 모든 백엔드와 AI는 같은 [GPU](../administration/gpus.md)의 잠금을 지정해야 합니다. 그래야만 차례를 지킵니다. 잠금이 없는 백엔드는 누구도 기다리지 않습니다. 한 카드를 쓰는 두 Marginalia 설치는 GPU를 공유하지 않습니다. |
