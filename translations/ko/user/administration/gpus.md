---
label: GPU
order: 84
---

# GPU

그래픽 카드는 대개 한 번에 하나의 모델만 담을 수 있습니다. 언어 모델이든, 이미지 모델이든, 음성 모델이든 말입니다. Admin 페이지의 **GPUs** 탭을 사용하면 한 카드를 쓰는 모델과 서버가 차례대로 카드를 사용합니다. 그래서 언어 모델이 카드를 가득 채운 상태에서 이미지나 오디오북 작업이 시작되지 않고, 언어 모델은 필요할 때 다시 돌아옵니다.

관리자로서 한 번만 설정해 두면, 이후에는 모든 사용자가 자신의 AI나 백엔드에 사용할 잠금을 고르면 됩니다.

<a id="what-it-is-made-of"></a>

## 구성 요소

| | |
|---|---|
| **GPU** | 카드 한 장(또는 한 번에 하나의 모델만 담는 컴퓨터)입니다. 이름, **Also used outside Marginalia**([아래](#a-gpu-that-others-use-too) 참조), 그리고 다른 프로그램이 gpu-control을 통해 카드를 함께 쓸 때 필요한 **card arbiter**와 그 토큰이 있습니다([다른 프로그램과 카드 함께 쓰기](#sharing-the-card-with-other-programs) 참조). |
| **GPU lock** | GPU를 사용하는 한 가지 방식, 즉 GPU에 무엇을 올리는지를 정합니다. 예를 들어 같은 GPU에 *언어 모델*, *ComfyUI*, *음성*을 둘 수 있습니다. 잠금에는 순서가 있는 단계 목록이 두 개 있습니다. **acquire steps**는 잠금을 올리고(컨테이너 시작, 모델 로드, 먼저 내려야 할 것 언로드), **release steps**는 카드에서 잠금을 비웁니다(컨테이너 중지, 모델 언로드). 세 번째 목록인 **steps before every job**은 GPU가 그 잠금을 이미 담고 있든 아니든 해당 잠금의 모든 작업 전에 실행됩니다(담고 있지 않다면 acquire steps보다 먼저 실행됩니다). 다른 무언가가 카드를 사용했을 수 있어서 매번 확인해야 하는 일에 씁니다. **Jobs at once**는 이 잠금의 작업을 동시에 몇 개까지 실행할지 제한합니다(한 번에 이미지 하나를 만드는 이미지 서버라면 1, 제한이 없으면 0). card arbiter가 있는 GPU에서는 **Models on the card**와 **Containers on the card**로 이 잠금을 위해 카드에 무엇이 있어야 하는지 지정합니다. |
| **GPU step** | HTTP 요청 하나입니다. 주소, 메서드, 헤더(`Name: value`, 한 줄에 하나씩이며 암호화해 저장하므로 bearer 키를 적어도 됩니다), 본문, 제한 시간(비워 두면 60초), 응답 후 대기 시간으로 이루어집니다. 단계 하나를 여러 잠금에서 쓸 수 있습니다. 예를 들어 *언어 모델 언로드* 단계 하나를 이미지 잠금과 음성 잠금이 모두 가장 먼저 실행할 수 있습니다. **Test**를 누르면 바로 요청을 보냅니다. |

![잠금 설정 창](../../images/gpu-lock-dialog.png)

잠금은 다음 위치에서 고릅니다.

- 언어 모델의 경우 [AI 설정](../inference-providers.md)(일반 설정의 **GPU lock**)
- [Image Generator](../extensions/image-generator.md#one-gpu-for-the-model-and-the-images)의 백엔드
- [Audiobook](../extensions/audiobook-server.md#one-gpu-for-the-model-and-the-speech)의 백엔드

**GPU lock** 상자는 잠금이 하나 이상 있을 때만 표시됩니다.

<a id="variables-in-the-steps"></a>

## 단계에서 쓰는 변수

단계에서 작업의 대상을 변수로 가리킬 수 있습니다. 그러면 단계 하나로 여러 모델을 처리할 수 있고, 다른 모델을 시험할 때 잠금을 수정할 필요가 없습니다. 주소, 헤더, 본문에서 다음을 사용할 수 있습니다.

| 변수 | 값 |
|---|---|
| `{{model}}` | 작업이 사용하는 모델: AI의 모델 ID(AI 설정에 적힌 그대로이며, 예를 들어 LiteLLM을 거치면 `openai/big-32b`), 오디오북 백엔드의 모델(`higgs-audio-v3`, `chatterbox-turbo`), 음성 인식이나 이미지 백엔드의 모델. 모델이 없는 작업(클립 정리)에서는 비어 있습니다 |
| `{{lock}}` | 잠금의 이름 |
| `{{text_model}}` | 텍스트 생성 작업 전용: 해당 AI의 모델 ID(`{{model}}`와 같음). 음성 및 이미지 작업에서는 비어 있습니다 |
| `{{last_text_model}}` | 모든 작업: 이 잠금에서 마지막으로 실행한 텍스트 생성의 모델이며, 그 작업이 시작되는 순간부터 기억합니다(따라서 텍스트 작업은 자기 자신의 모델을 봅니다). 첫 텍스트 생성 전과 Marginalia를 다시 시작한 후에는 비어 있습니다 |

필터로 값을 바꿀 수 있습니다. `{{model | strip:openai/}}`는 값이 해당 접두사로 시작하면 접두사를 제거하고(뒤에 있는 서버는 모르는 LiteLLM의 라우트 이름), `{{model | last}}`는 마지막 `/` 뒤의 부분만 남기며, `{{model | json}}`는 JSON 문자열에 맞게 이스케이프하고, `{{model | url}}`는 주소에 맞게 인코딩합니다. 필터는 이어서 쓸 수 있습니다(`{{model | last | json}}`). acquire steps와 steps before every job은 현재 작업의 값을 받고, release steps는 올라와 있는 잠금의 마지막 작업 값(언로드할 모델)을 받습니다. **Test**는 변수를 비운 채로 단계를 실행합니다.

<a id="how-the-turns-work"></a>

## 차례가 돌아가는 방식

- 모델에 보내는 모든 요청, 모든 이미지, 모든 오디오북 배치나 샘플은 **자신이 실행되는 동안** 해당 AI나 백엔드의 잠금을 잡습니다.
- GPU에 이미 그 잠금이 올라와 있으면 작업이 바로 시작되며, 잠금의 **steps before every job** 말고는 어떤 단계도 실행되지 않습니다.
- 다른 잠금이 올라와 있으면 작업은 그 잠금의 작업들이 끝날 때까지 기다립니다. 그런 다음 그 잠금의 **release steps**가 실행되고(하나가 실패해도 전부 실행됩니다), 이어서 새 잠금의 steps before every job과 **acquire steps**가 실행됩니다(순서대로 실행되며, 처음 실패한 곳에서 멈추고 작업은 그 단계의 메시지와 함께 실패합니다).
- release step이 실패하면 새 잠금은 아예 올리지 않습니다(카드가 아직 가득 차 있을 수 있기 때문입니다). 작업은 오류와 함께 실패하고 GPU는 기존 잠금을 그대로 유지합니다. 다른 잠금의 다음 작업이 다시 비우기를 시도합니다.
- 작업이 끝난 뒤에도 GPU에는 그 잠금이 **올라온 채로 남습니다**. 타이머에 따라 언로드되는 것은 없습니다. 이미지 창을 열어 두든, 접어 두든, 닫든 GPU를 붙잡지 않으며, 이미지 모델은 언어 모델(또는 다른 잠금)이 카드를 필요로 할 때까지 올라와 있습니다.
- 작업은 들어온 순서대로 기다립니다. 어떤 작업이 다른 잠금을 기다리기 시작하면, 올라와 있는 잠금의 새 작업은 그 뒤에서 기다립니다. 따라서 바쁜 언어 모델 때문에 이미지가 끝없이 기다리는 일은 없습니다.
- 잠금이 없거나 삭제된 잠금이 지정된 AI나 백엔드는 아무것도 기다리지 않습니다.

GPU에 무엇이 올라와 있는지는 애플리케이션이 실행되는 동안에만 알 수 있습니다. 다시 시작한 후에는 올라와 있는 것으로 알려진 것이 없으며, 첫 작업은 acquire steps만 실행합니다.

<a id="a-gpu-that-others-use-too"></a>

## 다른 곳에서도 쓰는 GPU

잠금은 Marginalia의 작업 순서만 정합니다. 카드에 무엇이 있는지에 대한 Marginalia의 정보는 자체 작업에서 나옵니다. Marginalia를 다시 시작했거나, 다른 프로그램, 스크립트, 사람이 카드에 모델을 올리면(언어 모델을 깨우는 라우터 요청, ComfyUI 자체 페이지에서 대기열에 넣은 워크플로) Marginalia가 올라와 있다고 생각하는 내용이 틀리게 되고, 가득 찬 카드에서 작업이 시작될 수 있습니다.

- GPU의 **Also used outside Marginalia**를 켜면 Marginalia는 자신이 아는 정보를 더 이상 믿지 않습니다. GPU의 잠금이 바뀔 때만이 아니라 **모든 작업 전에 acquire steps가 실행됩니다**(release steps는 여전히 잠금이 바뀔 때만 실행됩니다). 그러면 각 잠금의 acquire steps는 스스로 공간을 확보해야 하고(다른 모델 언로드, 다른 서버 중지), 반복 실행해도 안전해야 합니다. 이미 실행 중인 서버를 시작하거나, 올라와 있지 않은 모델을 언로드하거나, 중지된 컨테이너를 중지할 때도 성공으로 응답해야 하며, 그러지 않으면 모든 작업이 실패합니다. 대신 작업마다 이 요청들을 보내는 비용이 듭니다.
- **Steps before every job**은 다른 잠금에는 영향을 주지 않고 한 잠금에만 같은 일을 합니다. 매번 확인해야 하는 단계(다른 프로그램의 모델 언로드, 서버가 응답하는지 확인)만 모든 작업 전에 실행하고, 나머지는 잠금이 바뀔 때만 실행합니다.
- 이런 처리를 하기에 안전한 곳은 모든 사용자가 거쳐 가는 GPU 컴퓨터 자체입니다. 예를 들어 *ComfyUI 시작* 요청이 오면 언어 모델을 먼저 언로드하는 프록시나, 언어 모델을 올리기 전에 ComfyUI를 중지하는 라우터 훅이 있습니다. 그러면 어떤 프로그램이 요청하든 아무도 카드를 이중으로 채울 수 없습니다.
<a id="sharing-the-card-with-other-programs"></a>

## 다른 프로그램과 카드 함께 쓰기

위의 단계들은 Marginalia 자체의 작업들이 서로 차례를 지키게 해 주고, *Also used outside Marginalia*를 켜면 모든 작업 전에 카드를 확인합니다. 하지만 카드를 번갈아 쓰는 다른 프로그램이 동시에 실행될 때(같은 `llama-server` 라우터에서 자체 모델과 음성 서버를 돌리는 어시스턴트 등)는 이것으로 충분하지 않습니다. 각 프로그램은 자기 작업이 시작될 때만 카드를 확인하고, 작업이 실행되는 동안에는 아무도 카드를 붙잡아 두지 않으므로, 한 프로그램의 모델 내리기가 다른 프로그램의 모델을 **답변 도중에** 쫓아낼 수 있습니다.

[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control)은 **카드 중재자**, 즉 누가 카드를 쓸지 결정하는 역할을 할 수 있습니다. 프로그램은 여기에 연결해서 카드를 쓰는 동안 **임대(lease)**를 보유하고, 다른 프로그램들은 요청한 순서대로 기다립니다. 카드의 전환은 gpu-control이 직접 합니다. 다음 보유자에게 필요 없는 모델은 내리고 컨테이너는 중지한 뒤, 요청한 것들을 시작하고 불러온 다음에야 카드를 넘겨줍니다. 카드를 바꾸는 것은 gpu-control뿐이므로, 카드에 무엇이 올라가 있는지 항상 알고 있습니다.

사용 방법은 다음과 같습니다.

1. GPU에서 **Card arbiter**에 gpu-control의 임대 주소(`wss://gpu-server:8000/gpu/lease`, 또는 gpu-control의 루트 주소인 `http://gpu-control:8000`만 써도 됩니다)와 **token**(`GPU_CONTROL_TOKEN`)을 설정합니다. gpu-control에는 LiteLLM을 거치지 말고 직접 연결해야 합니다. LiteLLM은 이 연결을 전달해 주지 않습니다.
2. GPU의 각 잠금마다 그 잠금을 위해 카드에 무엇이 올라가 있어야 하는지 적습니다. **Models on the card**(라우터의 모델 ID를 쉼표로 구분하며, 변수를 쓸 수 있습니다. `{{model | strip:openai/}}`은 AI가 사용하는 모델을 가리킵니다)와 **Containers on the card**(`chatterbox`, `comfyui-amd`처럼 gpu-control이 알고 있는 이름)입니다. 언어 모델 옆에서 음성 모델도 함께 돌리는 잠금이라면 둘 다 적습니다.
3. 무언가를 내리거나 중지하는 단계(*Unload the language model*, *Stop ComfyUI*, `keep`을 사용하는 `/llama/unload`)는 제거합니다. 이제 그 일은 gpu-control이 하며, Marginalia가 직접 모델을 내리면 카드를 보유 중인 프로그램의 모델이 쫓겨납니다. 다른 일을 하는 단계(워밍업, 캐시 비우기 등)는 남겨 두어도 되며, 이전과 똑같이 실행됩니다.

동작 방식은 다음과 같습니다.

- Marginalia는 **작업과 작업 사이에도** 임대를 유지합니다(중재자가 없을 때 불러온 잠금이 그러듯이 모델이 준비된 상태로 남습니다). 다른 프로그램이 카드를 요청하면, 실행 중인 작업은 끝까지 진행하고 새 작업은 시작하지 않은 채 Marginalia가 카드를 돌려줍니다. 다음 작업은 줄을 서서 기다리다가 차례가 오면 카드를 다시 받습니다.
- 카드를 받을 때와 다른 모델이 필요한 잠금의 작업(같은 잠금을 쓰는 다른 AI)은 카드를 다시 요청합니다.
- Marginalia가 중지되거나 네트워크가 끊기면 연결이 닫히고 카드는 즉시 비워집니다. gpu-control이 다시 시작되면 Marginalia는 다음 작업 때 다시 연결합니다.
- 카드를 기다리는 작업은 평소처럼 중지할 수 있습니다. 기다리는 동안 탭에는 누가 카드를 보유하고 있는지 표시됩니다(*Waiting for the card (joi holds it)*).
- **대가:** 두 프로그램이 빠르게 번갈아 쓰면, 답변마다 상대방의 실행 중인 작업과 전환이 끝나기를 기다려야 합니다(12B 모델을 다시 불러오는 데 약 20초). 함수를 호출하는 에이전트는 누군가 기다리고 있으면 호출과 호출 사이에 카드를 돌려줍니다.
- 카드 중재자를 쓰면 *Also used outside Marginalia*는 필요 없습니다. 카드에 무엇이 올라가 있는지는 임대가 알려 주기 때문입니다.

상대 프로그램도 임대를 사용해야 합니다(Joi는 사용합니다). 제멋대로 모델을 불러오는 프로그램은 여전히 보유자 몰래 카드를 채워 버립니다.

<a id="the-tab"></a>

## 탭

이 탭에는 GPU 목록이 각 GPU에 지금 불러온 잠금(아직 아무것도 실행되지 않았거나 내려진 상태라면 *Unknown*), 그리고 실행 중이거나 대기 중인 작업 수와 함께 표시되고, 그 아래에 잠금과 단계 목록이 나옵니다. 각각 추가, 편집, 삭제 버튼이 있습니다. **Refresh**를 누르면 GPU에 무엇이 올라가 있는지 다시 읽어 옵니다.

![GPU 하나, 잠금 하나, 단계들이 있는 GPUs 탭](../../images/admin-gpus.png)

**Unload now**는 GPU를 직접 비웁니다. 예를 들어 카드를 Marginalia 바깥의 일에 쓰고 싶을 때 사용합니다. 실행 중인 작업이 끝나기를 기다린 뒤, 불러온 잠금의 해제 단계를 실행하고 GPU를 알 수 없음 상태로 둡니다(단계가 실패한 경우에도 마찬가지이며, 어떤 단계인지는 메시지에 표시됩니다). 다음 작업은 자기 잠금을 다시 불러옵니다.

GPU를 삭제하면 그 잠금들도 삭제됩니다. 단계를 삭제하면 그 단계를 실행하던 잠금에서도 빠집니다. 삭제된 잠금을 지정했던 AI와 백엔드는 잠금 없이 실행됩니다.

<a id="an-example-one-card-several-models"></a>

## 예시: 카드 하나, 여러 모델

LiteLLM 뒤에 `llama-server`이 있고, 컨테이너를 시작하고 중지하는 [`tools/gpu-control`](../extensions/audiobook-server.md#what-answers-those-addresses) 방식의 프록시가 있는 경우입니다.

| 단계 | 요청 |
|---|---|
| Unload the language model | 헤더 `X-Llama-Unload: all`을 포함한 `POST http://litellm:4000/v1/chat/completions`([다른 모델을 위해 GPU 비우기](../prompt-cache.md#freeing-the-gpu-for-another-model) 참고) |
| Start ComfyUI / Stop ComfyUI | `POST http://litellm:4000/gpu/comfy/start` / `.../stop` |

Marginalia만 카드를 쓴다면, 각 잠금은 자기가 차지한 카드만 비우면 되고 그 이상은 필요 없습니다.

| 잠금 | 획득 단계 | 해제 단계 | 동시 작업 수 |
|---|---|---|---|
| Language model | (없음: 다음 요청 때 라우터가 불러옵니다) | Unload the language model | 1 |
| ComfyUI images | Start ComfyUI | Stop ComfyUI | 1 |
| ComfyUI speech | Start ComfyUI | Stop ComfyUI | 1 |
| ComfyUI speech recognition | Start ComfyUI | Stop ComfyUI | 1 |
| Clip cleanup | Start ComfyUI | Stop ComfyUI | 1 |

채팅 후에 음성을 일괄 생성하면 *Unload the language model*(언어 모델의 해제 단계)과 *Start ComfyUI*가 실행되고, 다음 채팅 메시지에서는 먼저 *Stop ComfyUI*가 실행됩니다. ComfyUI 잠금들을 따로 둔 것은 의도한 것입니다. 한 잠금에서 다른 잠금으로 넘어갈 때 ComfyUI가 중지되었다가 다시 시작되는데, 모델을 내린 뒤에도 계속 붙잡고 있는 메모리(fp32 Higgs는 서버 메모리를 약 16GB 붙잡고 있습니다)가 이렇게 해야 풀립니다. 그 덕분에 이미지 모델, Higgs, 음성 인식 모델, 정리 모델이 동시에 올라가 있는 일이 없습니다.

**Also used outside Marginalia**를 켜면 대신 각 획득 단계가 스스로 자리를 만들어야 합니다. *Language model*은 *Stop ComfyUI*로 획득하고, 모든 ComfyUI 잠금은 *Unload the language model, Start ComfyUI*로 획득합니다.

다른 프로그램이 **같은 `llama-server` 라우터**를 자체 모델(예를 들어 음성 모델 옆에 두는 작은 모델)과 함께 쓴다면, *Unload the language model*은 그 프로그램의 모델까지 쫓아내고, 그 프로그램의 모델 내리기는 Marginalia의 모델을 쫓아냅니다. `tools/gpu-control`에는 지정한 모델을 **제외한** 라우터의 모든 모델을 내리는 호출이 있습니다. 본문이 `{"keep": ["{{model | strip:openai/}}"]}`인 `POST http://litellm:4000/gpu/llama/unload` 단계입니다(패스스루 설정은 해당 README에 있습니다). 이것을 *Language model*의 **모든 작업 전 단계**로 지정하세요. 그러면 어떤 AI를 고르든 그 잠금을 쓰는 AI는 모두 자기 모델을 유지합니다. 상대 프로그램도 각 작업 전에 자기 모델에 대해 똑같이 하면 됩니다. 유지할 모델만 올라가 있으면 이 호출은 아무것도 하지 않고 바로 응답하므로, 두 프로그램 모두 서로의 존재를 알 필요가 없습니다.

**하나의 잠금이 언어 모델과 음성 모델을 모두 담당하는 경우**(둘이 카드에서 나란히 실행됩니다), 그 단계의 `{{model}}`은 음성 작업 중에는 음성 모델이 되는데, 라우터의 어떤 모델과도 일치하지 않으므로 언어 모델이 답변 직후마다 내려가 버립니다. 이럴 때는 대신 `{{last_text_model}}`을 유지하도록 `{"keep": ["{{last_text_model | strip:openai/}}"]}`처럼 지정하세요. 그러면 잠금의 모든 작업이 종류에 상관없이 마지막 텍스트 생성에 사용한 모델을 유지합니다. 첫 번째 텍스트 생성 전에는 유지하는 모델이 없으며, 첫 생성 때 해당 모델을 불러옵니다.

ComfyUI에도 같은 종류의 단계가 있습니다. `POST http://litellm:4000/gpu/comfy/ensure`입니다. ComfyUI가 응답하면 아무것도 하지 않고, 컨테이너가 중지되어 있으면 시작하며, 실행 중인데 ComfyUI가 응답하지 않으면(내부에서 충돌했거나 멈춘 경우) 다시 시작한 뒤 준비될 때까지 기다립니다. ComfyUI 잠금들의 모든 작업 전 단계로 지정해 두면, 누가 중지했든 ComfyUI가 살아 있는지 확실히 챙길 수 있습니다.

언어 모델의 AI는 *Language model*을, 이미지 백엔드는 *ComfyUI images*를, 음성 백엔드는 *ComfyUI speech*를 선택하고, Audiobook의 [음성 인식](../extensions/audiobook.md#speech-recognition)과 [클립 정리](../extensions/audiobook.md#cleanup-of-clips)는 각자의 잠금을 선택합니다.
