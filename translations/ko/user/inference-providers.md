---
label: 추론 제공자
order: 980
icon: server
---

# 추론 제공자

추론 제공자는 모델에 대한 연결입니다. API 주소, API 키, 모델, 모델의 한도를 담고 있습니다. 모든 책은 제공자 하나를 사용합니다. 제공자는 원하는 만큼 만들 수 있습니다. 예를 들어 이야기에는 대형 클라우드 모델을, 실험에는 작은 로컬 모델을 두고, 언제든지 책이 쓰는 제공자를 바꿀 수 있습니다.

제공자는 사용자의 계정에 속합니다. 다른 사용자는 제공자나 API 키를 볼 수 없습니다. API 키는 암호화되어 저장됩니다([The data folder](administration/index.md#the-data-folder) 참조).

제공자를 추가하려면 **Create own models** 권한이 필요하며, 이 권한은 관리자가 부여합니다(관리자는 항상 이 권한을 가집니다. [Permissions](administration/permissions.md) 참조). 권한이 없으면 관리자가 [공유](#shared-providers)해 준 제공자만 사용할 수 있고, **Add Inference Provider** 버튼은 표시되지 않습니다.

![Inference Providers 탭](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## 지원하는 API

Marginalia는 **OpenAI Chat Completions** 인터페이스(`/v1/chat/completions`, 스트리밍 포함)를 구현한 모든 API와 함께 작동합니다. 대부분의 서비스와 로컬 서버가 이를 지원합니다.

| 서비스 | OpenAI URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM proxy | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

표의 포트는 각 서버의 기본값입니다. 서버가 실제로 사용하는 포트를 입력하세요.

!!!warning 포트 8080
Docker 버전의 Marginalia도 8080 포트를 사용합니다. 같은 컴퓨터에서 llama.cpp를 실행한다면 다른 포트로 시작하세요(`llama-server --port 8081`).
!!!

!!!
[Docker 버전](getting-started/docker-server.md)에서 `localhost`는 Marginalia 컨테이너를 가리킵니다. 같은 컴퓨터에 있는 모델 서버에는 `http://host.docker.internal:<port>/v1`를 사용하세요. [같은 컴퓨터의 모델](getting-started/docker-server.md#models-on-the-same-machine)을 참조하세요.
!!!
<a id="adding-a-provider"></a>

## Provider 추가하기

**Inference Providers** 탭을 열고 **Add Inference Provider**를 클릭합니다. 기존 provider는 펜 버튼으로 편집하고 휴지통 버튼으로 삭제합니다. 복제 버튼(종이 두 장 모양)은 사용자가 확인한 이름(원본 이름에 *(Copy)*를 붙인 것)으로 provider의 사본을 만듭니다. 사본은 주소, 모델, **API key**(또는 확장의 설정), reasoning, 토큰 한도, 매개변수가 모두 같으므로, 같은 서비스의 두 번째 모델은 이름을 정하고 클릭 한 번이면 추가할 수 있습니다. 사본은 공유되지 않으며 자체 한도나 사용량도 없습니다. 복제는 자신의 provider만 할 수 있고(관리자가 공유한 provider는 그 키를 볼 수 없어야 하므로 안 됩니다), provider를 만들 권한이 있어야 합니다.

대화 상자 위쪽의 항목은 다음과 같습니다.

| 항목 | |
|---|---|
| **Name** | provider에 붙이는 이름으로, 책에 사용할 모델을 고를 때 표시됩니다. 예를 들어 `OpenRouter - Claude Sonnet`처럼 모델 이름을 넣으세요. |
| **Type** | API의 종류입니다. **OpenAI Compatible**, 또는 [확장](extensions/index.md)이 제공하는 provider를 위한 **Extension**이 있습니다(**Extension**은 그런 확장이 로드되어 있을 때만 선택할 수 있습니다. 예: [Google Gemini](extensions/google-genai.md), [Anthropic Claude](extensions/anthropic.md)). provider를 만든 뒤에는 종류를 바꿀 수 없습니다. |
| **Provider** | 종류가 **Extension**일 때만 나타납니다. 어느 확장의 provider인지 정합니다. 해당 확장의 자체 설정이 *Per Type Settings* 탭에 표시됩니다. |

### Per Type Settings

![모델 목록을 불러온 Per Type Settings](../images/inference-provider.png)

이 탭은 대화 상자보다 길어서 스크롤됩니다. 아래쪽 항목은 다음과 같습니다.

![제한 시간, 재시도, 추가 매개변수와 Test Connection](../images/inference-provider-2.png)

| 항목 | |
|---|---|
| **OpenAI URL (ends with /v1)** | API의 기본 주소입니다. [위의 표](#supported-apis)를 참고하세요. `/chat/completions` 없이 입력합니다. |
| **Api Key** | 서비스의 키입니다. 로컬 서버는 보통 키를 확인하지 않습니다. 이 칸을 비워 두면 Marginalia가 자리표시 값 `none`를 보냅니다. |
| **Model** | 사용할 모델입니다. **Refresh**를 클릭해 API에서 모델 목록을 불러오거나, 모델 ID를 직접 입력하세요(예: OpenRouter에서는 `anthropic/claude-sonnet-4.5`). |
| **Timeout (seconds)** | API가 응답할 때까지, 그리고 글을 쓰기 시작한 뒤 다음 글이 올 때까지 기다리는 시간입니다. 기본값은 300입니다. reasoning 모델은 첫 글이 나오기까지 몇 분이 걸릴 수 있습니다. 이 시간 동안 아무것도 받지 못한 요청은 제한 시간 초과 메시지와 함께 실패합니다(모델의 생각도 글로 간주하므로, 계속 생각 중인 모델은 끊기지 않습니다). 값을 바꾸면 작업 중인 agent의 요청을 포함해 다음 요청부터 적용됩니다. |
| **Retries** | API가 요청 한도 초과(429)나 서버 오류(5xx)로 응답하거나 API에 연결할 수 없을 때 요청을 몇 번 다시 보낼지 정합니다. 시도 사이의 대기 시간은 점점 길어지며, API의 `Retry-After` 헤더를 따릅니다. 기본값은 2이고, 0이면 재시도하지 않습니다. 요청의 시작 단계만 재시도하므로, 이미 도착한 글이 두 번 쓰이는 일은 없습니다. |
| **Tokenizer** | Marginalia가 이 provider에 대해 글의 토큰 수를 세는 방법입니다. **Automatic**(기본값)은 서버의 tokenizer 엔드포인트(OpenAI, llama.cpp, LiteLLM)를 차례로 시도해 처음으로 응답하는 것을 사용하고, 아무것도 응답하지 않으면 로컬 추정치를 사용합니다. 하나를 고르면 그것만 사용합니다. **LOCAL_TOKKIT**을 고르면 서버를 전혀 호출하지 않는 로컬 추정치를 사용합니다(토큰을 세는 것만으로 서버가 다른 모델을 로드하게 되는 경우에 유용합니다). 플러그인의 tokenizer도 여기에 표시됩니다. 플러그인 tokenizer는 주소, 모델, 글을 전달받지만 API key는 절대 받지 않으며, 사용자가 선택했을 때만 전달받습니다. **Test tokenizer**는 provider가 시도할 방법들로 예시 글의 토큰을 세고 각각의 응답을 보여 줍니다. provider를 새로 만들 때는 직접 선택하기 전까지, 주소에 맞는 플러그인 tokenizer가 미리 선택됩니다. |
| **Send the thinking back** | 모델이 다음 요청에서 자신의 생각을 다시 받을지 정합니다. [Send the thinking back](#send-the-thinking-back)을 참고하세요. OpenAI 호환 provider에만 해당합니다. Anthropic과 Google provider는 각 API에 필요한 것을 알아서 보냅니다. |
| **Additional Parameters** | 이 provider로 보내는 모든 요청에 추가할 필드를 담은 JSON 객체입니다. 예를 들어 로컬 서버에는 `{"top_k": 40, "min_p": 0.05}`, OpenRouter에는 `{"provider": {"order": ["anthropic"]}}`을 씁니다. 여기에서 설정한 필드는 [protocol](protocols.md)의 같은 설정(예: `temperature`)이나 응답 한도(`max_completion_tokens`)보다 우선합니다. 유효한 JSON 객체이거나 비어 있어야 합니다. |

기존 provider를 편집할 때 API key는 다시 표시되지 않습니다. **Reset Api Key**를 클릭해 새 키를 입력하지 않는 한 그대로 유지됩니다.

**Refresh**는 입력란의 URL과 키로 API에 모델 목록(`/v1/models`)을 요청합니다. *Failed to download model list*와 함께 실패하면 URL(`/v1`로 끝나야 합니다)과 키, 그리고 서버가 실행 중인지 확인하세요. 모델 목록을 제공하지 않는 서비스도 있으므로, 그럴 때는 모델 ID를 직접 입력하세요.

**Test Connection**은 저장하지 않고 입력란의 값을 검사합니다. API에 모델 목록을 요청한 다음, 선택한 **Model**에 토큰 하나짜리 응답을 재시도 없이 요청합니다. 성공 메시지가 나오면 URL, 키, 모델이 함께 잘 작동한다는 뜻입니다. 실패하면 원인을 알려 줍니다([오류 메시지](#error-messages) 참고). 모델 목록이 없는 서비스도 있는데, 이 경우 테스트에는 토큰 하나짜리 응답만 있으면 됩니다.

### General Settings

![inference provider의 General Settings](../images/inference-provider-general.png)

| 항목 | |
|---|---|
| **Max Context Size** | 필수 항목입니다. 프롬프트와 응답을 합쳐 모델이 받아들이는 전체 토큰 수입니다. |
| **Max Response Tokens** | 필수 항목입니다. 모델이 쓸 수 있는 가장 긴 응답의 길이입니다. API에는 `max_completion_tokens`로 전달되며, 컨텍스트에서 이만큼은 응답을 위해 비워 둡니다. *Max Context Size*보다 작아야 합니다. |
| **Connections** | 이 모델로 동시에 보낼 수 있는 요청의 수입니다. 모든 사용자의 모든 종류의 요청(사용자의 생성, side query, 번역, annotation, [agent](agents.md#one-model-several-agents), 플러그인)이 포함됩니다. 나머지는 들어온 순서대로 차례를 기다립니다. 기다려야 하는 생성에는 *Waiting for the model: N requests before this one*이 표시되며, **Stop**을 누르면 대기열에서 빠집니다. 슬롯이 하나인(GPU 하나) 로컬 서버에는 **1**(기본값)을 씁니다. 여러 요청에 동시에 응답하는 클라우드 모델은 더 큰 값을 설정할 수 있으며, 그러면 생성과 함께 side query를 실행할 수 있습니다. |
| **GPU lock** | 관리자가 [GPU](administration/gpus.md)를 설정한 경우에만 나타납니다. 그래픽 카드를 다른 모델이나 이미지·음성 서버와 함께 쓸 때, 이 모델이 실행되는 GPU의 lock입니다. 그러면 모든 요청이 GPU에서 자기 차례를 기다리며(앞선 요청들과 함께 셉니다), GPU에 다른 것이 올라가 있으면 먼저 lock의 단계에 따라 GPU를 비우고 이 모델을 로드합니다. 비어 있으면 lock을 쓰지 않습니다. |
| **Multimodal (accepts images)** | 모델이 이미지를 이해하므로, 한 turn에서 사용하는 [lorebook 항목의 이미지](lorebooks/lorebooks.md#editing-in-full-screen)를 글과 함께 보냅니다. 기본값은 꺼짐입니다. 이미지를 받는 모델에만 켜세요. 시각 기능이 없는 모델은 요청을 거부하고 turn이 실패합니다. lore 블록에 있는 항목의 이미지는 system prompt 바로 뒤에 별도의 메시지로 (모델의 짧은 응답과 함께) 들어가고, 나머지는 사용자의 프롬프트와 함께 들어갑니다. |
| **Image placement** | (*Multimodal*을 켠 경우) 이미지를 어디에 넣을지 정합니다. *In the system message*(OpenAI 호환만 해당): lore 블록의 이미지를 lore 글 옆, system 메시지 자체에 넣습니다. 서버와 chat template이 그 위치의 이미지를 받는 경우에만 사용하세요. 대부분은 받지 않으며 요청이 실패합니다. *Before the text of the user message*: Gemma 4가 원하는 방식대로 각 이미지를 해당 메시지의 글 앞에 넣습니다. *After the text of the user message*(기본값): 글 뒤에 넣습니다. 오디오와 파일은 항상 글 뒤에 옵니다. |
| **Function definitions** | 모델이 호출할 수 있는 function을 어디에서 읽을지 정합니다([agent](agents.md), side query, function을 제공하는 플러그인에 해당). *In the system message*(기본값): 요청의 tools로만 보내며, 모델의 chat template이 이를 system turn에 넣습니다. *Before* / *After the text of the user message*: 가장 최근 user 메시지의 앞이나 끝에도 글로 적어 넣습니다. 서버가 호출을 인식하려면 tools가 필요하므로 tools는 항상 함께 보냅니다. |
| **Function call rule**, **Rule placement** | function을 제공하는 모든 요청에 추가하는 규칙입니다. function을 실제로 호출하지 않고 응답에 글로 써 버리거나, 호출을 멈추는 모델을 위한 것입니다. 예: *You act only through function calls. Never write a call as text in your reply; to use a function, call it.* 위치(placement)는 규칙을 어디에 넣을지 정합니다. system 메시지, 또는 가장 최근 user 메시지의 앞이나 끝(기본값)입니다. Gemma 4는 user 메시지에 있을 때 훨씬 잘 따릅니다. 비어 있으면 규칙을 넣지 않습니다. |
| **Merge subsequent roles** | 요청을 보내기 전에, 같은 role이 연속되는 메시지(user, user, user)를 빈 줄로 구분해 하나의 메시지로 합칩니다. llama.cpp 서버와 sliding window attention을 쓰는 모델(Gemma)을 사용하면서, 플러그인이 사용자의 가장 최근 메시지 바로 앞에 블록을 user 메시지로 삽입하는 경우(예: Knowledge Tracker나 State Tracker)에 사용하세요. 그러면 그 블록이 가장 최근 user 메시지의 시작 부분이 되고, llama.cpp는 이 지점에 프롬프트의 체크포인트를 유지하므로, 그 앞의 이야기는 캐시에 남고 끝부분만 다시 읽습니다. function 호출과 그 결과는 합치지 않으며, 둘 다 이미지가 있는 두 메시지도 합치지 않습니다. |
| **Needs Jailbreak**, **Jailbreak Prompt** | 일부 내용의 작성을 거부하는 모델을 위한 추가 프롬프트입니다. 체크하면 jailbreak prompt가 프롬프트의 맨 앞에 들어갑니다. |
| **Enable Reasoning**, **Reasoning Effort** | reasoning("생각하는") 모델을 위한 항목입니다. [Reasoning 모델](#reasoning-models)을 참고하세요. |

Marginalia는 컨텍스트에서 **Max Response Tokens**만큼을 응답을 위해 비워 두고 나머지를 프롬프트로 채웁니다. 템플릿, [lorebook](lorebooks/index.md) 항목, [요약](books/summaries.md)이 여기에 포함되며, 들어가지 않는 이야기의 가장 오래된 부분은 제외됩니다. 컨텍스트가 32 000 토큰이고 응답이 최대 2 000 토큰이면, 프롬프트에는 30 000 토큰이 배정됩니다.

**Max Context Size**는 서비스 문서에 나온 값을 참고하되, 조금 낮게 설정하세요. 토큰 수 계산이 항상 정확하지는 않으며, 실제 한도를 넘는 요청은 실패합니다. [protocol](protocols.md)은 일부 책에 대해 두 한도를 모두 낮출 수 있지만 높일 수는 없습니다.
<a id="error-messages"></a>

## 오류 메시지

API가 요청을 거부하면 Marginalia는 내부 오류를 그대로 보여주는 대신 무엇을 고쳐야 하는지 알려주고, 이어서 API가 보낸 내용을
함께 표시합니다.

![사용자에게 표시된 제공자의 오류](../images/error-dialog.png)

| 메시지 | 원인 |
|---|---|
| *The provider rejected the API key.* | **Api Key**가 잘못되었거나 만료되었거나 비어 있습니다. |
| *The API key is not allowed to use this model or endpoint.* | 키는 유효하지만 해당 모델에 접근할 권한이 없습니다. |
| *The provider does not know the configured model.* | **Model**이 잘못되었습니다. **Refresh**를 사용하면 API가 알고 있는 이름을 볼 수 있습니다. |
| *Nothing was found at the configured URL.* | **OpenAI URL**이 잘못되었습니다. 보통 `/v1`(으)로 끝납니다. |
| *The prompt does not fit into the context of the model.* | **Max Context Size**가 모델이 실제로 받아들이는 크기보다 큽니다. 값을 낮추세요. |
| *The provider is limiting requests.* | 재시도한 후에도 속도 제한에 걸렸거나 할당량이 소진된 상태입니다. |
| *The provider failed to process the request.* | 재시도한 후에도 서비스에 문제가 있습니다(5xx). |
| *The provider did not answer in time.* | **Timeout (seconds)** 값을 늘리거나 서버를 확인하세요. |
| *Cannot connect to the provider.* | 서버가 실행 중이 아니거나 Marginalia에서 접속할 수 없거나, URL에 오타가 있습니다. |
| *The provider rejected the request.* | 그 밖의 거부입니다. **Additional Parameters**에 지원되지 않는 필드가 있거나 모델이 지원하지 않는 추론을 사용한 경우가 많습니다. |

<a id="warning-before-sending"></a>

## 전송 전 경고

Marginalia는 **Max Context Size**에서 **Max Response Tokens**를 뺀 크기까지만 컨텍스트를 채웁니다. 그래도 완성된 프롬프트가
이보다 크면(예를 들어 확장이 텍스트를 추가했거나 토큰 수 계산이 어긋난 경우), 요청을 보내기 전에 예상 크기를 알려주는 경고가
표시됩니다. 요청은 그대로 전송되며, API가 이를 거부하거나 프롬프트를 잘라낼 수 있습니다.

![프롬프트가 들어가지 않을 수 있다는 경고](../images/context-warning.png)

<a id="reasoning-models"></a>

## 추론 모델

추론 모델은 답하기 전에 먼저 생각합니다. **Enable Reasoning**을 선택하면 Marginalia는 고른
**Reasoning Effort**(*None*, *Low*, *Medium*, *High*)를 `reasoning_effort`(으)로 API에 보냅니다. 노력 수준이 높을수록 대체로
더 잘 구상된 글이 나오지만, 응답은 더 느려지고 비용도 늘어납니다. 모든 API가 이 매개변수를 지원하는 것은 아니므로, 추론을
켰을 때 요청이 실패하면 끄세요.

모델이 추론 내용을 돌려주면(서버에 따라 `reasoning_content` 또는 `reasoning`), 생성된 부분 위의 **View Reasoning**에서 볼 수 있습니다.
추론 내용은 이야기의 일부가 아니며, **Send the thinking back**(아래 참고)을 설정하지 않는 한 모델에게 다시 보내지 않습니다.

<a id="send-the-thinking-back"></a>

### 생각 내용 다시 보내기

**Send the thinking back**(OpenAI 호환 제공자의 *Per Type Settings*에 있음)은 모델의 생각 내용을 다음 요청에서 이전 메시지의
`reasoning_content`(으)로 모델에게 되돌려 줄지를 정합니다.

| 값 | |
|---|---|
| **None** (기본값) | 보내지 않습니다. 대부분의 모델과 서버, 그리고 알 수 없는 필드를 거부하는 API에 알맞습니다. |
| **Between tool calls** | 한 답변의 도구 호출이 이어지는 동안에만 보냅니다. 도구를 호출한 모델은 결과와 함께 자신의 생각 내용을 돌려받습니다. 여러분이 새 메시지를 보내면 이전 생각 내용 없이 시작합니다. Google이 Gemma 4에 요구하는 방식입니다(*함수 호출 사이에서는 생각을 제거해서는 안 되지만*, 대화 차례 사이에서는 제거해야 합니다). |
| **Always** | 채팅에 생각 내용이 보관되는 경우(Arc Outline의 플롯 마법사가 그렇습니다), 생각 내용이 있는 이전 답변에도 함께 보냅니다. Gemma 4의 템플릿처럼 오래된 생각 내용을 스스로 버리는 템플릿을 쓰는 서버는 이를 무시합니다. |

이 설정은 도구 루프(플롯 마법사, 도구를 사용하는 생성기)와 에이전트에 적용됩니다. 에이전트는 한 차례의 도구 호출이 이어지는
동안 이전 라운드의 생각 내용을 돌려받습니다(생각 내용은 저장된 메시지가 아니라 콘솔의 메시지에 함께 보관됩니다). 서버가 이
필드를 받아들여야 합니다. llama.cpp는 받아들이며(`reasoning`이 아니라 `reasoning_content`을 읽습니다), LiteLLM 뒤에 있어도 마찬가지입니다.
알 수 없는 메시지 필드를 거부하는 제공자에서는 요청이 실패하므로, 그럴 때는 *None*으로 두세요.

![생성된 부분의 추론 내용](../images/reasoning-view.png)

추론은 응답 크기에 포함됩니다. 추론 모델에는 **Max Response Tokens**를 더 크게 주세요. 그러지 않으면 긴 추론 뒤에 본문이
잘릴 수 있습니다.

<a id="token-counting"></a>

## 토큰 계산

Marginalia는 이야기를 프롬프트에 얼마나 담을 수 있는지 정하기 위해 토큰 수를 셉니다. 가능하면 제공자에게 물어보며,
다음 방법을 순서대로 시도합니다.

1. OpenAI 토큰 계산 엔드포인트(`/v1/responses/input_tokens`),
2. llama.cpp의 `/tokenize` 엔드포인트,
3. LiteLLM의 `/tokenize` 엔드포인트,
4. LiteLLM의 `/v1/messages/count_tokens` 엔드포인트(Anthropic 모델용),
5. OpenAI 토크나이저를 사용한 로컬 추정.

처음으로 성공한 방법을 이후에도 계속 사용합니다. 로컬 추정은 대부분의 모델에서 실제와 가깝지만 정확하지는 않으므로,
**Max Context Size**를 실제 한도보다 조금 낮게 두어야 하는 또 하나의 이유가 됩니다. *Extension* 유형의 제공자는 해당 확장이
정한 방식으로 계산합니다. [Google Gemini](extensions/google-genai.md)와 [Anthropic Claude](extensions/anthropic.md) 확장은 제공자에게 계산을 요청합니다.

<a id="prompt-cache"></a>

## 프롬프트 캐시

Marginalia가 어떤 종류의 작업(새 부분, 주석, 다시 쓰기, 요약 등)을 위해 보내는 모든 요청에는 `X-Session-ID` 헤더가 붙습니다.
이 값은 해시이며, 같은 사용자와 같은 작업 종류라면 항상 같습니다. 프롬프트 캐시를 유지하는 서버나 프록시는 이 값을 이용해
같은 종류의 이전 요청에 대한 캐시를 찾을 수 있습니다. 이 헤더를 모르는 서버는 무시합니다. llama.cpp의 슬롯 하나를 디스크에
보관하는 예시를 포함해, [프롬프트 캐시와 세션 ID](prompt-cache.md)를 참고하세요.

<a id="shared-providers"></a>

## 공유 제공자

여러 사용자가 쓰는 설치 환경에서는 관리자가 제공자를 **공유**할 수 있습니다. 제공자 대화 상자에서 **Shared with all users**를
선택하세요(이 체크박스는 관리자에게만 보입니다). 그러면 모든 사용자의 책에 있는 **Model** 목록과 **Inference Providers** 탭에
해당 제공자가 *Shared* **Yes**로 표시되어 나타납니다. 사용자는 이 제공자를 사용할 수 있지만, 열어 보거나 주소나 API 키를
확인하거나 변경 또는 삭제할 수는 없습니다. 그런 작업은 소유자만 할 수 있습니다. 공유 제공자를 참조하는 책, 백업, 복원은
그 제공자를 볼 수 있는 모든 사람에게 계속 정상적으로 동작합니다.

![일반 사용자의 Inference Providers 탭에 보이는 공유 제공자](../images/provider-shared-user.png)

제공자를 공유하면 다른 사용자가 해당 서비스에서 소유자의 할당량을 사용하게 됩니다. 사용자가 자신의 제공자를 추가하지 못하게
하여 공유 제공자만 쓰도록 하려면 [사용자와 제공자](administration/users.md#users-and-providers)를 참고하세요.
<a id="limits-of-shared-providers"></a>

## 공유 프로바이더의 제한

관리자는 각 사용자가 공유 프로바이더로 할 수 있는 일을 제한할 수 있습니다. **Inference Providers** 탭에서, 공유 프로바이더를 소유한 관리자에게는 해당 행에 **Limits** 버튼(자물쇠가 달린 사용자)이 표시되며, 이 버튼을 누르면 설정된 제한이 담긴 표가 열립니다. **Add limit**으로 새 제한을 만듭니다. 사용자와 제한 유형을 선택하면 됩니다.

![공유 프로바이더의 제한](../images/provider-limits.png)

| 제한 유형 | 의미 |
|---|---|
| Unlimited | 제한 없음(제한을 두지 않은 것과 같습니다). |
| Token limit | 사용자는 기간마다 지정된 토큰 수까지 사용할 수 있습니다. |
| Not available | 사용자는 이 프로바이더를 사용할 수 없습니다. 프로바이더로 요청을 보내는 작업은 모두 실패합니다. |

**토큰 제한**에는 **초기화** 주기(매일, 월요일부터 시작하는 매주, 또는 매월. 서버 시간대의 달력 기간 기준)와 세 가지 제한이 있으며, 각 제한은 비워 두면 제한이 없습니다. 세 가지는 **보낸** 토큰, **생성된** 토큰, 그리고 둘을 합친 것(**합계**)입니다. 어느 하나라도 먼저 도달하면 다음 초기화까지 사용자는 사용할 수 없습니다. 세 가지를 모두 설정하는 경우, 보낸 토큰 제한과 생성된 토큰 제한을 더한 값이 합계보다 작으면 안 되며(그러면 합계에는 결코 도달할 수 없습니다), 그렇지 않으면 대화 상자에서 저장을 거부합니다. 예를 들어 합계 100,000에 보낸 토큰 100,000, 생성된 토큰 20,000은 괜찮지만, 합계 100,000에 보낸 토큰 20,000, 생성된 토큰 10,000은 안 됩니다.

![제한 추가](../images/provider-limit-edit.png)

타이머에 따라 초기화되는 것은 없습니다. 사용한 토큰은 사용자가 새 기간에 처음으로 프로바이더를 사용할 때(또는 자신의 제한을 확인할 때) 0부터 다시 시작합니다. 요청의 크기는 보내기 전에 알 수 있으므로, 프롬프트 때문에 **보낸** 토큰 또는 **합계** 제한을 넘게 되는 요청은 거부됩니다(프롬프트는 Marginalia 자체 추정치로 측정하며, 서비스의 계산과는 조금 다를 수 있습니다). **생성된** 토큰은 미리 알 수 없습니다. 요청이 끝난 뒤에 계산되므로, 사용자는 제한에 도달한 뒤에야 차단되며 마지막 응답은 제한을 넘을 수 있습니다. 표에 제한이 없는 사용자는 제한을 받지 않습니다.

생성된 토큰이 제한을 넘지 않게 하려면 **Hard limit**을 체크하세요(생성된 토큰 제한이 있을 때만 사용할 수 있습니다). 요청은 허용되는 가장 큰 응답(프로바이더의 **Max Response Size**, 또는 프로토콜의 값이 더 낮으면 그 값)만큼의 여유를 미리 확보하며, 하드 제한에서는 그 확보량이 생성된 토큰 제한의 남은 양에 들어가지 않으면 요청이 거부됩니다. 따라서 프로바이더의 응답 크기보다 낮은 하드 제한은 모든 요청을 거부합니다. 표와 사용자의 정보 창에서는 이런 제한 옆에 *hard*가 표시됩니다. 하드 제한은 생성된 토큰에만 적용되므로, **합계** 제한은 여전히 마지막 응답에서 넘을 수 있습니다.

모든 사용자는 자신의 탭에서 공유 프로바이더를 읽기 전용 행으로 볼 수 있습니다. 공유 프로바이더의 **info** 버튼(*i*가 있는 원)을 누르면 자신의 제한, 즉 이번 기간에 사용한 양, 제한 값, 초기화 시점이 표시됩니다. 제한에 도달하면 스토리 편집기, 요약, 확장 기능은 요청을 보내는 대신 오류를 표시합니다.

![사용자에게 보이는 제한과 이번 기간의 사용량](../images/provider-limit-info.png)

<a id="usage"></a>

## 사용량

**Inference Providers** 탭에는 프로바이더별로 지금까지 사용한 **Tokens sent**(프롬프트, "prefill")와 **Tokens generated**(추론을 포함한 응답)가 모든 책, 요약, 확장 기능에 걸쳐 합산되어 표시됩니다. 공유 프로바이더는 사용자마다 따로 집계하므로, 자신의 몫만 보입니다.

관리자에게는 이 탭에 **Usage per user** 버튼도 표시되며, 이 버튼을 누르면 모든 사용자가 각 프로바이더에서 사용한 양(보낸 토큰, 생성된 토큰, 요청 수, 마지막 요청 시각)이 담긴 표가 열립니다.

![사용자별 사용량](../images/provider-usage.png)

이 숫자는 서비스가 보고한 값입니다. 값을 보고하지 않는 서비스(또는 도중에 중단한 요청)는 [토큰 계산](#token-counting)에서 설명하는 로컬 추정치로 계산하므로, 그런 경우의 숫자는 근삿값입니다. 텍스트가 하나도 도착하기 전에 실패한 요청은 계산하지 않습니다. 관리자가 공유 프로바이더에 대해 [제한](#limits-of-shared-providers)을 설정하지 않았다면, 이 집계는 참고용일 뿐입니다.

!!!
Marginalia는 서비스에 토큰 수를 보고해 달라고 요청합니다(`stream_options`와 `include_usage`). 어떤 프로바이더에서 이를 바꾸려면, 해당 프로바이더의 **Additional Parameters**에 직접 `stream_options`를 넣으세요. 예를 들면 `{"stream_options": {"include_usage": false}}`입니다. 이 값이 Marginalia가 보내는 값을 대체하며, 로컬 추정치가 사용됩니다.
!!!

<a id="using-a-provider-in-a-book"></a>

## 책에서 프로바이더 사용하기

각 책의 모델은 해당 책의 **About** 탭에 있는 **Model** 필드에서 지정합니다. 새로 만드는 모든 책에 어떤 프로바이더를 사용하려면, **Settings** 탭에서 **Default Model**로 선택하세요. 책의 프로바이더를 바꾸면 다음에 생성하는 부분부터 적용되며, 그전에 작성된 부분은 그대로 남습니다.

<a id="troubleshooting"></a>

## 문제 해결

| 문제 | 확인할 사항 |
|---|---|
| *Failed to download model list* | URL이 `/v1`로 끝나는지, API 키, 서버가 실행 중이고 Marginalia에서 접속할 수 있는지 확인하세요. 서비스에 모델 목록이 없다면 모델 ID를 직접 입력하세요. |
| *The provider did not answer in time.* | 프로바이더의 **Timeout (seconds)** 값을 늘리세요. 추론 모델은 몇 분이 걸릴 수 있습니다. |
| *The provider is limiting requests.* | 기다리거나 **Retries** 값을 늘리세요. |
| *Book is missing model.* | 책에 프로바이더가 없습니다. **About → Model**에서 선택하세요. |
| *Contextual limit not sufficient.* | 스토리를 전혀 넣지 않은 프롬프트조차 컨텍스트에서 응답 토큰을 뺀 크기에 들어가지 않습니다. **Max Context Size**(또는 프로토콜의 **Max Context Tokens**)를 늘리거나, **Max Response Tokens**를 줄이거나, 템플릿과 로어북 항목을 줄이세요. |
| 텍스트가 중간에 끊김 | **Max Response Tokens**(또는 프로토콜의 **Max Reply Tokens**)가 너무 낮습니다. 특히 추론 모델에서 그렇습니다. |
| 추론을 켜면 API에서 오류 발생 | API가 `reasoning_effort`를 지원하지 않습니다. **Enable Reasoning**을 끄세요. |
