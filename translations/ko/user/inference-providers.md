---
label: 추론 제공자
order: 980
icon: server
---

# 추론 제공자

추론 제공자는 모델에 대한 연결 설정으로, API 주소, API 키, 모델과 그 한도로 이루어집니다. 모든 책은 제공자 하나를 사용합니다. 제공자는 원하는 만큼 만들 수 있습니다. 예를 들어 이야기용으로는 큰 클라우드 모델을, 실험용으로는 작은 로컬 모델을 두고, 책에서 사용하는 제공자를 언제든지 바꿀 수 있습니다.

제공자는 사용자의 계정에 속합니다. 다른 사용자는 제공자나 그 API 키를 볼 수 없습니다. API 키는 암호화되어 저장됩니다([데이터 폴더](administration/index.md#the-data-folder) 참고).

제공자를 추가하려면 **Create own models** 권한이 필요하며, 이 권한은 관리자가 부여합니다(관리자는 항상 이 권한을 가집니다. [권한](administration/permissions.md) 참고). 권한이 없으면 관리자가 [공유](#shared-providers)해 준 제공자만 사용할 수 있고, **Add Inference Provider** 버튼은 표시되지 않습니다.

![Inference Providers 탭](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## 지원하는 API

Marginalia는 **OpenAI Chat Completions** 인터페이스(`/v1/chat/completions`, 스트리밍 포함)를 구현한 모든 API와 함께 작동합니다. 대부분의 서비스와 로컬 서버가 이를 지원합니다.

| 서비스 | OpenAI URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM 프록시 | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

포트 번호는 각 서버의 기본값입니다. 실제로 서버가 실행 중인 포트를 사용하세요.

!!!warning 8080 포트
Docker 버전의 Marginalia도 8080 포트를 사용합니다. 같은 컴퓨터에서 llama.cpp를 실행한다면 다른 포트로 시작하세요(`llama-server --port 8081`).
!!!

!!!
[Docker 버전](getting-started/docker-server.md)에서 `localhost`는 Marginalia 컨테이너를 가리킵니다. 같은 컴퓨터에 있는 모델 서버에는 `http://host.docker.internal:<port>/v1`를 사용하세요. [같은 컴퓨터의 모델](getting-started/docker-server.md#models-on-the-same-machine)을 참고하세요.
!!!
<a id="adding-a-provider"></a>

## 제공자 추가하기

**Inference Providers** 탭을 열고 **Add Inference Provider**를 클릭합니다. 이미 있는 제공자는 펜 버튼으로 편집하고 휴지통 버튼으로 삭제합니다. 복제 버튼(종이 두 장 모양)은 제공자의 사본을 만들며, 이름은 직접 확인합니다(원본 이름에 *(Copy)*가 붙습니다). 사본은 주소, 모델, **API key**(또는 확장의 설정), 추론, 토큰 한도, 매개변수가 원본과 같으므로, 같은 서비스의 두 번째 모델은 이름을 정하고 클릭 한 번이면 추가됩니다. 사본은 공유되지 않으며, 자체 한도나 사용량 기록도 없는 상태로 시작합니다. 복제는 본인의 제공자만 할 수 있고(관리자의 공유 제공자는 키를 보아서는 안 되므로 복제할 수 없습니다), 제공자를 만들 권한이 있을 때만 가능합니다.

대화 상자 맨 위에는 다음 항목이 있습니다.

| 필드 | |
|---|---|
| **Name** | 제공자에 붙이는 이름으로, 책에서 사용할 모델을 고를 때 표시됩니다. 모델 이름을 포함하세요. 예: `OpenRouter - Claude Sonnet`. |
| **Type** | API의 종류입니다. **OpenAI Compatible**, 또는 [확장](extensions/index.md)이 제공하는 제공자를 위한 **Extension**이 있습니다(그런 확장이 로드되어 있을 때만 선택할 수 있습니다. 예: [Google Gemini](extensions/google-genai.md), [Anthropic Claude](extensions/anthropic.md)). 제공자를 만든 뒤에는 유형을 바꿀 수 없습니다. |
| **Provider** | **Extension** 유형에서만 사용합니다. 어느 확장의 제공자인지 정합니다. 해당 확장의 설정이 *Per Type Settings* 탭에 표시됩니다. |

### Per Type Settings

![모델 목록을 불러온 Per Type Settings](../images/inference-provider.png)

이 탭은 대화 상자보다 길어서 스크롤됩니다. 아래쪽 필드는 다음과 같습니다.

![시간 제한, 재시도, 추가 매개변수, Test Connection](../images/inference-provider-2.png)

| 필드 | |
|---|---|
| **OpenAI URL (ends with /v1)** | API의 기본 주소입니다. [위의 표](#supported-apis)를 참고하세요. `/chat/completions`는 빼고 입력합니다. |
| **Api Key** | 서비스의 키입니다. 로컬 서버는 보통 키를 확인하지 않으므로 필드를 비워 두면 Marginalia가 임시 값 `none`를 보냅니다. |
| **Model** | 사용할 모델입니다. **Refresh**를 클릭해 API에서 모델 목록을 불러오거나, 모델 ID를 직접 입력합니다(예: OpenRouter의 `anthropic/claude-sonnet-4.5`). |
| **Timeout (seconds)** | API의 응답을 기다리는 시간이며, 글을 쓰기 시작한 뒤에 다음 텍스트를 기다리는 시간이기도 합니다. 기본값은 300입니다. 추론 모델은 첫 텍스트가 나오기까지 몇 분이 걸릴 수 있습니다. 이 시간 동안 아무것도 받지 못한 요청은 시간 초과 메시지와 함께 실패합니다(모델의 생각도 텍스트로 치므로, 계속 생각 중인 모델은 끊기지 않습니다). 값을 바꾸면 다음 요청부터 적용되며, 작업 중인 에이전트의 요청에도 적용됩니다. |
| **Retries** | API가 속도 제한(429)이나 서버 오류(5xx)로 응답하거나 API에 연결할 수 없을 때 요청을 다시 보내는 횟수입니다. 시도 사이의 대기 시간은 점점 길어지며, API가 보낸 `Retry-After` 헤더를 따릅니다. 기본값은 2이고, 0이면 재시도하지 않습니다. 요청의 시작 단계만 재시도하므로, 이미 도착한 텍스트가 두 번 쓰이는 일은 없습니다. [Annotations](books/annotations.md), [Knowledge Tracker](extensions/knowledge-tracker.md), [State Tracker](extensions/state-tracker.md)는 모델의 답이 도착했지만 읽을 수 없을 때(깨진 JSON)에도 같은 횟수만큼 다시 요청합니다. |
| **Tokenizer** | 이 제공자에서 Marginalia가 텍스트의 토큰 수를 세는 방식입니다. **Automatic**(기본값)은 서버의 토크나이저 엔드포인트(OpenAI, llama.cpp, LiteLLM)를 차례로 시도해 처음 응답하는 것을 사용하고, 아무것도 응답하지 않으면 로컬 추정치를 사용합니다. 하나를 골라 그것만 사용할 수도 있고, 서버를 전혀 호출하지 않는 로컬 추정 방식인 **LOCAL_TOKKIT**을 고를 수도 있습니다(토큰을 세는 것만으로 서버가 다른 모델을 불러오게 될 때 유용합니다). **GPU lock**이 설정된 모델은 GPU에 다른 것이 올라가 있는 동안에는 알아서 로컬 추정치로 세므로, 토큰을 세느라 GPU 차례가 아닐 때 모델을 불러오는 일은 없습니다. 플러그인의 토크나이저도 여기에 표시됩니다. 플러그인 토크나이저는 직접 선택했을 때만 주소, 모델, 텍스트를 전달받으며, API 키는 절대 받지 않습니다. **Test tokenizer**는 제공자가 시도할 방식들로 예시 텍스트의 토큰을 세고 각각의 응답을 보여 줍니다. 제공자를 만들 때 주소에 맞는 플러그인 토크나이저가 있으면, 직접 고르기 전까지 미리 선택되어 있습니다. |
| **Send the thinking back** | 다음 요청에서 모델에게 자신의 생각을 다시 보낼지 정합니다. [Send the thinking back](#send-the-thinking-back)을 참고하세요. OpenAI 호환 제공자에만 해당합니다. Anthropic과 Google 제공자는 각 API에 필요한 것을 알아서 보냅니다. |
| **Additional Parameters** | 이 제공자로 보내는 모든 요청에 추가할 필드를 담은 JSON 객체입니다. 예를 들어 로컬 서버에는 `{"top_k": 40, "min_p": 0.05}`, OpenRouter에는 `{"provider": {"order": ["anthropic"]}}`를 쓸 수 있습니다. 여기에서 정한 필드는 [프로토콜](protocols.md)의 같은 설정(예: `temperature`)이나 응답 한도(`max_completion_tokens`)보다 우선합니다. 올바른 JSON 객체이거나 비어 있어야 합니다. |

기존 제공자를 편집할 때 API 키는 다시 표시되지 않습니다. **Reset Api Key**를 클릭해 새 키를 입력하지 않는 한 그대로 유지됩니다.

**Refresh**는 양식에 입력한 URL과 키로 API에 모델 목록(`/v1/models`)을 요청합니다. *Failed to download model list*가 나오며 실패하면 URL(`/v1`로 끝나야 합니다)과 키가 맞는지, 서버가 실행 중인지 확인하세요. 모델 목록을 제공하지 않는 서비스도 있으며, 이때는 모델 ID를 직접 입력합니다.

**Test Connection**은 저장하지 않고 양식의 값을 확인합니다. API에 모델 목록을 요청한 다음, 선택한 **Model**에 토큰 하나짜리 답을 재시도 없이 요청합니다. 성공 메시지가 나오면 URL, 키, 모델이 함께 제대로 작동한다는 뜻입니다. 실패하면 원인을 알려 줍니다([오류 메시지](#error-messages) 참고). 모델 목록이 없는 서비스도 있는데, 그런 경우에는 토큰 하나짜리 답만 받으면 테스트를 통과합니다.

### General Settings

![추론 제공자의 General Settings](../images/inference-provider-general.png)

| 필드 | |
|---|---|
| **Max Context Size** | 필수. 모델이 받을 수 있는 전체 토큰 수로, 프롬프트와 응답을 합친 값입니다. |
| **Max Response Tokens** | 필수. 모델이 쓸 수 있는 가장 긴 응답 길이입니다. API에 `max_completion_tokens`로 전달되며, 컨텍스트에서 이만큼은 응답용으로 비워 둡니다. *Max Context Size*보다 작아야 합니다. |
| **Connections** | 이 모델에 동시에 보낼 수 있는 요청 수입니다. 모든 사용자의 모든 종류의 요청(내 생성, 보조 질의, 번역, 주석, [에이전트](agents.md#one-model-several-agents), 플러그인)이 포함됩니다. 나머지는 들어온 순서대로 차례를 기다립니다. 기다려야 하는 생성에는 *Waiting for the model: N requests before this one*이 표시되며, **Stop**을 누르면 대기열에서 빠집니다. 슬롯이 하나(GPU 하나)인 로컬 서버에는 **1**(기본값)을 사용합니다. 여러 요청에 동시에 답하는 클라우드 모델은 더 크게 설정할 수 있으며, 그러면 생성과 함께 보조 질의를 실행할 수 있습니다. |
| **GPU lock** | 관리자가 [GPU](administration/gpus.md)를 설정한 경우에만 있습니다. 그래픽 카드를 다른 모델이나 이미지·음성 서버와 함께 쓸 때, 이 모델이 실행되는 GPU의 잠금을 지정합니다. 그러면 모든 요청이 GPU 차례를 기다리고(앞선 요청들과 함께 순번이 매겨집니다), GPU에 다른 것이 올라가 있으면 먼저 GPU를 비운 뒤 잠금에 정의된 단계에 따라 이 모델을 불러옵니다. 비워 두면 잠금이 없습니다. |
| **Multimodal (accepts images)** | 모델이 이미지를 이해한다는 설정으로, 해당 턴에 사용되는 [로어북 항목의 이미지](lorebooks/lorebooks.md#editing-in-full-screen)가 텍스트와 함께 전송됩니다. 기본값은 꺼짐입니다. 이미지를 받는 모델에서만 켜세요. 비전 기능이 없는 모델은 요청을 거부하여 턴이 실패합니다. 로어 블록에 있는 항목의 이미지는 시스템 프롬프트 바로 뒤의 별도 메시지(모델의 짧은 답 포함)에 담기고, 나머지는 내 프롬프트와 함께 전송됩니다. |
| **Image placement** | (*Multimodal*과 함께) 이미지를 어디에 넣을지 정합니다. *In the system message*(OpenAI 호환만 해당): 로어 블록의 이미지를 시스템 메시지 안, 로어 텍스트 옆에 직접 넣습니다. 그 위치의 이미지를 받아들이는 서버와 채팅 템플릿에서만 사용하세요. 대부분은 받아들이지 않아 요청이 실패합니다. *Before the text of the user message*: Gemma 4가 원하는 방식대로, 각 이미지를 해당 메시지의 텍스트 앞에 넣습니다. *After the text of the user message*(기본값): 텍스트 뒤에 넣습니다. 오디오와 파일은 항상 텍스트 뒤에 옵니다. |
| **Function definitions** | 모델이 호출할 수 있는 함수를 어디에서 읽을지 정합니다([에이전트](agents.md), 보조 질의, 함수를 제공하는 플러그인에서 해당). *In the system message*(기본값): 요청의 도구로만 전달하며, 모델의 채팅 템플릿이 이를 시스템 턴에 넣습니다. *Before* / *After the text of the user message*: 가장 최근 사용자 메시지의 처음이나 끝에도 풀어서 적습니다. 도구는 항상 함께 전송됩니다. 서버가 호출을 인식하려면 필요하기 때문입니다. |
| **Function call rule**, **Rule placement** | 함수를 제공하는 모든 요청에 덧붙이는 규칙입니다. 함수를 실제로 호출하지 않고 답변에 텍스트로 적거나, 호출을 멈춰 버리는 모델을 위한 것입니다. 예: *You act only through function calls. Never write a call as text in your reply; to use a function, call it.* 배치 설정은 규칙을 넣을 위치를 정합니다. 시스템 메시지, 또는 가장 최근 사용자 메시지의 처음이나 끝(기본값)입니다. Gemma 4는 사용자 메시지에 있을 때 훨씬 잘 따릅니다. 비워 두면 규칙이 없습니다. |
| **Merge subsequent roles** | 요청을 보내기 전에, 같은 역할의 메시지가 연달아 있으면(user, user, user) 빈 줄로 구분하여 하나의 메시지로 합칩니다. llama.cpp 서버와 슬라이딩 윈도 어텐션을 쓰는 모델(Gemma)을 사용하면서, 플러그인이 가장 최근 메시지 바로 앞에 블록을 사용자 메시지로 끼워 넣는 경우(예: Knowledge Tracker나 State Tracker)에 사용하세요. 그러면 블록이 가장 최근 사용자 메시지의 시작 부분이 됩니다. llama.cpp는 이 위치에 프롬프트의 체크포인트를 유지하므로, 그 앞의 이야기는 캐시에 남고 끝부분만 다시 읽습니다. 함수 호출과 그 결과는 합치지 않으며, 둘 다 이미지가 있는 두 메시지도 합치지 않습니다. |
| **Needs Jailbreak**, **Jailbreak Prompt** | 일부 내용을 쓰기를 거부하는 모델을 위한 추가 프롬프트입니다. 체크하면 탈옥 프롬프트가 프롬프트의 맨 앞에 들어갑니다. |
| **Enable Reasoning**, **Reasoning Effort** | 추론("생각하는") 모델용입니다. [추론 모델](#reasoning-models)을 참고하세요. |

Marginalia는 컨텍스트에서 **Max Response Tokens**만큼을 응답용으로 비워 두고 나머지를 프롬프트로 채웁니다. 템플릿, [로어북](lorebooks/index.md) 항목, [요약](books/summaries.md)이 모두 계산에 포함되며, 다 들어가지 않으면 이야기의 가장 오래된 부분이 빠집니다. 컨텍스트가 32 000 토큰이고 응답이 최대 2 000 토큰이면 프롬프트에는 30 000 토큰이 돌아갑니다.

**Max Context Size**는 서비스의 문서에 나온 값을 참고하되 약간 낮게 설정하세요. 토큰 수 계산이 항상 정확하지는 않으며, 실제 한도를 넘는 요청은 실패합니다. [프로토콜](protocols.md)로 일부 책에서 두 한도를 낮출 수는 있지만 높일 수는 없습니다.
<a id="error-messages"></a>

## 오류 메시지

API가 요청을 거부하면 Marginalia는 내부 오류를 그대로 보여 주지 않고 무엇을 고쳐야 하는지 알려 주며, 그 뒤에 API가 보낸 내용을 덧붙입니다.

![사용자에게 표시된 제공자의 오류](../images/error-dialog.png)

| 메시지 | 원인 |
|---|---|
| *The provider rejected the API key.* | **Api Key**가 잘못되었거나 만료되었거나 없습니다. |
| *The API key is not allowed to use this model or endpoint.* | 키는 유효하지만 해당 모델을 사용할 권한이 없습니다. |
| *The provider does not know the configured model.* | **Model**이 잘못되었습니다. **Refresh**를 사용하면 API가 알고 있는 이름을 볼 수 있습니다. |
| *Nothing was found at the configured URL.* | **OpenAI URL**이 잘못되었습니다. 보통 `/v1`(으)로 끝납니다. |
| *The prompt does not fit into the context of the model.* | **Max Context Size**가 모델이 실제로 받을 수 있는 크기보다 큽니다. 값을 낮추세요. |
| *The provider is limiting requests.* | 재시도한 뒤에도 요청 빈도 제한에 걸리거나 할당량이 소진된 상태입니다. |
| *The provider failed to process the request.* | 재시도한 뒤에도 서비스에 문제가 있습니다(5xx). |
| *The provider did not answer in time.* | **Timeout (seconds)** 값을 늘리거나 서버를 확인하세요. |
| *Cannot connect to the provider.* | 서버가 실행 중이 아니거나 Marginalia에서 접속할 수 없거나, URL에 오타가 있습니다. |
| *The provider rejected the request.* | 그 밖의 거부입니다. **Additional Parameters**에 지원하지 않는 필드가 있거나, 모델이 지원하지 않는 추론을 사용한 경우가 많습니다. |

<a id="warning-before-sending"></a>

## 전송 전 경고

Marginalia는 **Max Context Size**에서 **Max Response Tokens**를 뺀 크기까지만 컨텍스트를 채웁니다. 완성된 프롬프트가 그래도 이보다 크면(예를 들어 확장 기능이 텍스트를 추가했거나 토큰 수 계산이 빗나간 경우), 요청을 보내기 전에 예상 크기를 보여 주는 경고가 나타납니다. 요청은 그래도 전송되며, API가 요청을 거부하거나 프롬프트를 잘라 낼 수 있습니다.

![프롬프트가 들어가지 않을 수 있다는 경고](../images/context-warning.png)

<a id="reasoning-models"></a>

## 추론 모델

추론 모델은 답하기 전에 먼저 생각합니다. **Enable Reasoning**을 선택하면 Marginalia는 선택한 **Reasoning Effort**(*None*, *Low*, *Medium* 또는 *High*)를 `reasoning_effort`(으)로 API에 보냅니다. 노력 수준이 높을수록 대개 더 잘 구상된 글이 나오지만, 응답이 느려지고 비용도 늘어납니다. 모든 API가 이 매개변수를 지원하는 것은 아닙니다. 추론을 켠 상태에서 요청이 실패하면 끄세요.

어떤 모델은 다른 값을 받습니다. 로컬 모델의 채팅 템플릿은 `xhigh` 또는 `off`을(를) 원하고 `medium`은(는) 거부할 수 있습니다. 이럴 때는 *Custom*을 고르고 **Custom Reasoning Effort**에 값을 입력하세요. 입력한 그대로 전송됩니다(필드가 비어 있으면 아무것도 보내지 않습니다). 확장 기능의 제공자(Anthropic, Google Gen AI, Grok)는 이 텍스트를 사용하지 않으며, 모델이 기본 설정대로 생각하게 둡니다.

모델이 추론 내용을 돌려주면(서버에 따라 `reasoning_content` 또는 `reasoning`), 생성된 부분 위의 **View Reasoning**에 표시됩니다. 추론 내용은 이야기의 일부가 아니며, 아래의 **Send the thinking back**을 설정하지 않는 한 모델에 다시 보내지 않습니다.

<a id="send-the-thinking-back"></a>

### 생각을 다시 보내기

**Send the thinking back**(OpenAI 호환 제공자의 *Per Type Settings*에 있음)은 다음 요청에서 모델의 생각을 이전 메시지의 `reasoning_content`(으)로 모델에 다시 보낼지 정합니다.

| 값 | |
|---|---|
| **None**(기본값) | 보내지 않습니다. 대부분의 모델과 서버, 그리고 알 수 없는 필드를 거부하는 API에 알맞습니다. |
| **Between tool calls** | 하나의 답변에서 도구 호출이 이어지는 동안에만 보냅니다. 도구를 호출한 모델은 결과와 함께 자신의 생각을 돌려받습니다. 여러분이 새 메시지를 보내면 이전 생각 없이 시작합니다. Google이 Gemma 4에 요구하는 방식이 이것입니다(*함수 호출 사이에는 생각을 제거해서는 안 되지만*, 대화 차례 사이에는 제거합니다). |
| **Always** | 채팅이 생각을 보관하는 경우(Arc Outline의 플롯 마법사가 그렇습니다), 생각이 있는 이전 답변에도 함께 보냅니다. Gemma 4의 템플릿처럼 오래된 생각을 스스로 버리는 템플릿을 쓰는 서버는 이를 무시합니다. |

이 설정은 도구 반복 과정(플롯 마법사, 도구를 사용하는 생성기)과 에이전트에 적용됩니다. 에이전트는 한 차례의 도구 호출이 이어지는 동안 이전 라운드의 생각을 돌려받습니다(생각은 저장된 메시지가 아니라 콘솔의 메시지와 함께 보관됩니다). 서버가 이 필드를 받아들여야 합니다. llama.cpp는 받아들이며(`reasoning`이(가) 아니라 `reasoning_content`을(를) 읽습니다), LiteLLM 뒤에 있어도 마찬가지입니다. 알 수 없는 메시지 필드를 거부하는 제공자에서는 요청이 실패하므로, 그런 경우에는 *None*으로 두세요.

![생성된 부분의 추론 내용](../images/reasoning-view.png)

추론도 응답 길이에 포함됩니다. 추론 모델에는 **Max Response Tokens**를 더 크게 지정하세요. 그러지 않으면 추론이 길어진 뒤 글이 중간에 끊길 수 있습니다.

<a id="token-counting"></a>

## 토큰 수 계산

Marginalia는 이야기를 프롬프트에 얼마나 넣을 수 있는지 정하기 위해 토큰 수를 셉니다. 가능하면 제공자에게 물어보며, 다음 방법을 순서대로 시도합니다.

1. OpenAI 토큰 계산 엔드포인트(`/v1/responses/input_tokens`),
2. llama.cpp의 `/tokenize` 엔드포인트,
3. LiteLLM의 `/tokenize` 엔드포인트,
4. LiteLLM의 `/v1/messages/count_tokens` 엔드포인트(Anthropic 모델용),
5. OpenAI 토크나이저를 이용한 로컬 추정.

처음으로 성공한 방법이 그 뒤로 계속 사용됩니다. 로컬 추정은 대부분의 모델에서 실제와 가깝지만 정확하지는 않습니다. **Max Context Size**를 실제 한도보다 조금 낮게 두어야 하는 또 하나의 이유입니다. *Extension* 유형의 제공자는 해당 확장 기능이 정한 방식으로 셉니다. [Google Gemini](extensions/google-genai.md)와 [Anthropic Claude](extensions/anthropic.md) 확장 기능은 제공자에게 계산을 요청합니다.

<a id="prompt-cache"></a>

## 프롬프트 캐시

Marginalia가 어떤 종류의 작업(새 부분, 주석, 다시 쓰기, 요약 등)을 위해 보내는 모든 요청에는 `X-Session-ID` 헤더가 붙습니다. 이 값은 같은 사용자와 같은 작업 종류라면 항상 동일한 해시입니다. 프롬프트 캐시를 유지하는 서버나 프록시는 이 값을 이용해 같은 종류의 이전 요청에 대한 캐시를 찾을 수 있습니다. 이 헤더를 모르는 서버는 무시합니다. [프롬프트 캐시와 세션 ID](prompt-cache.md)를 참고하세요. llama.cpp의 슬롯 하나를 디스크에 보관하는 예시도 있습니다.

<a id="shared-providers"></a>

## 공유 제공자

사용자가 여러 명인 설치 환경에서는 관리자가 제공자를 **공유**할 수 있습니다. 제공자의 대화 상자에서 **Shared with all users**를 선택하세요(이 확인란은 관리자에게만 보입니다). 그러면 모든 사용자가 자신의 책의 **Model** 목록과 **Inference Providers** 탭에서 이 제공자를 볼 수 있으며, *Shared* **Yes**로 표시됩니다. 사용자는 이 제공자를 사용할 수는 있지만 열거나, 주소나 API 키를 보거나, 변경하거나, 삭제할 수는 없습니다. 이는 소유자만 할 수 있습니다. 공유 제공자를 참조하는 책, 백업, 복원은 그 제공자를 볼 수 있는 모든 사람에게 계속 정상적으로 작동합니다.

![일반 사용자의 Inference Providers 탭에 표시된 공유 제공자](../images/provider-shared-user.png)

제공자를 공유하면 다른 사용자가 소유자의 서비스 할당량을 쓸 수 있게 됩니다. 사용자가 자신의 제공자를 추가하지 못하게 해서 공유 제공자만 사용하도록 하려면 [사용자와 제공자](administration/users.md#users-and-providers)를 참고하세요.
<a id="limits-of-shared-providers"></a>

## 공유 제공자의 제한

관리자는 각 사용자가 공유 제공자로 할 수 있는 일을 제한할 수 있습니다. **Inference Providers** 탭에서 공유 제공자를 소유한 관리자에게는 해당 행에 **Limits** 버튼(자물쇠가 있는 사용자 모양)이 표시됩니다. 이 버튼을 누르면 설정된 제한을 보여 주는 표가 열립니다. **Add limit**으로 새 제한을 만듭니다. 사용자와 제한 유형을 선택하세요.

![공유 제공자의 제한](../images/provider-limits.png)

| 제한 유형 | 의미 |
|---|---|
| Unlimited | 제한 없음(제한을 설정하지 않은 것과 같습니다). |
| Token limit | 사용자는 기간마다 지정된 토큰 수까지 사용할 수 있습니다. |
| Not available | 사용자는 이 제공자를 사용할 수 없습니다. 이 제공자에 요청을 보내는 작업은 모두 실패합니다. |

**token limit**에는 **reset**(매일, 월요일부터 시작하는 매주, 또는 매월. 서버의 시간대를 기준으로 한 달력상의 기간)과 세 가지 제한이 있으며, 각 제한은 비워 두면 제한이 없습니다. **sent**(보낸) 토큰, **generated**(생성된) 토큰, 그리고 둘을 합한 값(**in total**)입니다. 어느 것이든 먼저 도달하면 다음 초기화까지 사용자는 더 이상 사용할 수 없습니다. 세 가지를 모두 설정하는 경우, sent 제한과 generated 제한의 합이 total보다 작으면 안 됩니다(그러면 total에는 결코 도달할 수 없기 때문입니다). 그런 경우에는 대화 상자가 저장을 거부합니다. 예를 들어 total 100,000에 sent 100,000, generated 20,000은 괜찮지만, total 100,000에 sent 20,000, generated 10,000은 안 됩니다.

![제한 추가하기](../images/provider-limit-edit.png)

타이머로 초기화되는 것은 없습니다. 새 기간에 사용자가 처음으로 제공자를 사용하거나(또는 자신의 제한을 확인할 때) 사용한 토큰이 0부터 다시 시작합니다. 요청의 크기는 보내기 전에 알 수 있으므로, 프롬프트 때문에 **sent** 또는 **in total** 제한을 넘게 되는 요청은 거부됩니다(프롬프트는 Marginalia의 자체 추정치로 측정하며, 서비스가 세는 값과 약간 다를 수 있습니다). **generated** 토큰은 미리 알 수 없습니다. 요청이 끝날 때 계산되므로, 사용자는 제한에 도달한 뒤에야 차단되며 마지막 응답은 제한을 넘을 수 있습니다. 표에 제한이 없는 사용자는 제한을 받지 않습니다.

생성 토큰이 제한을 넘지 않게 하려면 **Hard limit**을 선택하세요(생성 토큰 제한이 있을 때만 사용할 수 있습니다). 요청은 허용하는 가장 큰 응답을 위한 공간(제공자의 **Max Response Size**, 또는 프로토콜의 값이 더 낮으면 그 값)을 미리 확보합니다. 하드 제한이 있으면 이 확보분이 생성 제한의 남은 양에 들어가지 않을 때 요청이 거부됩니다. 따라서 하드 제한이 제공자의 응답 크기보다 낮으면 모든 요청이 거부됩니다. 이런 제한은 표와 사용자의 정보에 *hard*라고 표시됩니다. 하드 제한은 생성 토큰에만 적용되며, **in total** 제한은 여전히 마지막 응답 때문에 초과될 수 있습니다.

모든 사용자의 탭에는 공유 제공자가 읽기 전용 행으로 표시됩니다. 공유 제공자의 **info** 버튼(*i*가 들어 있는 원)을 누르면 자신의 제한을 볼 수 있습니다. 이번 기간에 사용한 양, 제한, 초기화 시점이 표시됩니다. 제한에 도달하면 스토리 편집기, 요약, 확장 기능은 요청을 보내는 대신 오류를 표시합니다.

![이번 기간의 사용량과 함께 사용자에게 표시되는 제한](../images/provider-limit-info.png)

<a id="usage"></a>

## 사용량

**Inference Providers** 탭에는 제공자별로 여러분이 사용한 **Tokens sent**(프롬프트, "프리필")와 **Tokens generated**(응답, 추론 포함)가 표시되며, 모든 책, 요약, 확장 기능에서 사용한 양을 합산한 값입니다. 공유 제공자는 사용자마다 따로 집계하므로 여러분의 몫만 보입니다.

관리자의 탭에는 **Usage per user** 버튼도 있습니다. 이 버튼을 누르면 모든 사용자가 각 제공자를 얼마나 사용했는지(보낸 토큰, 생성된 토큰, 요청 수, 마지막 요청 시각) 보여 주는 표가 열립니다.

![사용자별 사용량](../images/provider-usage.png)

이 숫자는 서비스가 보고하는 값입니다. 서비스가 값을 보고하지 않는 경우(또는 중간에 중지한 요청)는 [토큰 계산](#token-counting)에 설명된 로컬 추정치로 계산하므로, 이런 숫자는 대략적인 값입니다. 텍스트가 도착하기 전에 실패한 요청은 계산하지 않습니다. 관리자가 공유 제공자에 대해 여러분에게 [제한](#limits-of-shared-providers)을 설정하지 않았다면, 이 집계는 참고용일 뿐입니다.

!!!
Marginalia는 서비스에 토큰 수를 보고해 달라고 요청합니다(`stream_options` 및 `include_usage`). 특정 제공자에서 이를 바꾸려면 해당 제공자의 **Additional Parameters**에 직접 `stream_options`를 넣으세요. 예를 들어
`{"stream_options": {"include_usage": false}}`처럼 입력하면 Marginalia가 보내는 값을 대체하며, 로컬 추정치가 사용됩니다.
!!!

<a id="using-a-provider-in-a-book"></a>

## 책에서 제공자 사용하기

각 책의 모델은 **About** 탭의 **Model** 필드에 지정합니다. 모든 새 책에 특정 제공자를 사용하려면 **Settings** 탭에서 **Default Model**로 선택하세요. 책의 제공자를 바꾸면 다음에 생성되는 부분부터 적용되며, 이전에 작성된 부분은 그대로 유지됩니다.

<a id="troubleshooting"></a>

## 문제 해결

| 문제 | 확인할 사항 |
|---|---|
| *Failed to download model list* | URL이 `/v1`로 끝나는지, API 키, 서버가 실행 중이고 Marginalia에서 접속할 수 있는지 확인하세요. 서비스에 모델 목록이 없으면 모델 ID를 직접 입력하세요. |
| *The provider did not answer in time.* | 제공자의 **Timeout (seconds)** 값을 늘리세요. 추론 모델은 몇 분이 걸릴 수 있습니다. |
| *The provider is limiting requests.* | 잠시 기다리거나 **Retries** 값을 늘리세요. |
| *Book is missing model.* | 책에 제공자가 없습니다. **About → Model**에서 선택하세요. |
| *Contextual limit not sufficient.* | 스토리를 하나도 넣지 않은 프롬프트조차 컨텍스트에서 응답 토큰을 뺀 크기에 들어가지 않습니다. **Max Context Size**(또는 프로토콜의 **Max Context Tokens**)를 늘리거나, **Max Response Tokens**를 줄이거나, 템플릿과 로어북 항목을 줄이세요. |
| 텍스트가 중간에 끊김 | **Max Response Tokens**(또는 프로토콜의 **Max Reply Tokens**)가 너무 낮습니다. 특히 추론 모델에서 그렇습니다. |
| 추론을 켜면 API에서 오류 발생 | API가 `reasoning_effort`를 지원하지 않습니다. **Enable Reasoning**을 끄세요. |
