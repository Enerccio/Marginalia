---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Anthropic의 Claude 모델을 [추론 제공자](../inference-providers.md)로 추가합니다. OpenAI 호환 API가 아니라 Anthropic 자체 API를 사용합니다.

Claude는 OpenRouter 같은 중개 서비스를 통해 일반 *OpenAI Compatible* 제공자로도 사용할 수 있습니다. 이 확장 기능은 Claude API와 직접 통신하므로(Anthropic SDK), 호환 엔드포인트에서는 얻을 수 없는 것들을 제공합니다. 추론 내용으로 표시되는 **모델의 사고 과정 요약**, Claude 4.6 이상 모델의 effort(추론 강도) 설정, 그리고 Anthropic이 직접 세어 알려 주는 정확한 토큰 수가 그것입니다.

!!!warning 이야기 본문이 Anthropic으로 전송됩니다
이 제공자를 사용하는 AI의 모든 요청(이야기, 로어북 항목, 요약이 담긴 프롬프트, 모델의 답변, 에이전트나 명령이 보내는 파일과 그림)은 Anthropic의 서버(`api.anthropic.com` 또는 직접 설정한 프록시)로 전송됩니다. 그곳에서 데이터가 어떻게 처리되는지는 Anthropic의 API 이용 약관과 개인정보 처리방침에 따릅니다(보관 기간, 요청을 거절할 수 있는 안전장치 등). 다른 제공자는 여러분이 선택한 서버로 데이터를 보내며, 그 서버는 여러분 자신의 것일 수도 있습니다. Anthropic에 보내서는 안 되는 글에는 이 제공자를 사용하지 마세요. 다른 사용자와 함께 쓰는 서버에서 관리자가 이 제공자의 AI를 공유하면, 그 AI를 사용하는 모든 사람의 이야기 본문이 Anthropic으로 전송됩니다.
!!!

<a id="installing"></a>

## 설치

[확장 기능 관리하기](../administration/extensions.md)에 설명된 대로 *Admin → Extensions*에서 확장 기능을 불러옵니다.
JAR 파일은 용량이 큽니다(약 36 MB). Anthropic의 SDK와 SDK에만 필요한 라이브러리가 들어 있기 때문입니다. Marginalia의 다른 부분은 이를 사용하지 않습니다.

불러오고 나면 추론 제공자 대화 상자의 **Type** 목록에 **Extension** 항목이 새로 생기고, *Per Type Settings* 탭 상단의 **Provider** 목록에서 **Anthropic Claude**를 선택할 수 있습니다(선택지가 이것뿐이면 자동으로 선택됩니다).
AI를 제공하는 확장 기능이 불러와져 있지 않으면 **Extension**은 표시되지 않습니다.

<a id="adding-a-claude-provider"></a>

## Claude 제공자 추가하기

1. [Claude Console](https://platform.claude.com)에서 API 키를 발급받습니다.
2. **Inference Providers** 탭에서 **Add Inference Provider**를 클릭하고, **Name**을 입력한 뒤 유형으로 **Extension**, 제공자로 **Anthropic Claude**를 선택합니다.
3. *General Settings*(컨텍스트 크기, 응답 크기, [추론](#reasoning))와 *Per Type Settings* 탭의 제공자 설정을 입력한 다음 **Test Connection**을 클릭합니다.

| 항목 | |
|---|---|
| **Api Key** | Claude Console에서 받은 키입니다. 암호화되어 저장되며 다시 표시되지 않습니다. 제공자를 편집할 때 다른 키를 입력하려면 **Reset**을 클릭하세요. |
| **Model** | 사용할 모델입니다(예: `claude-opus-5-5` 또는 `claude-sonnet-5-5`). **Refresh**를 누르면 여러분의 키로 사용할 수 있는 모델 목록이 표시됩니다. 목록에 없는 이름도 직접 입력할 수 있습니다. |
| **URL** | 선택 사항입니다. 비워 두면 Anthropic의 API(`api.anthropic.com`)를 사용합니다. 프록시를 거쳐 요청을 보내려면 여기에 설정하세요. |
| **Timeout (seconds)** | Anthropic의 응답을 기다리는 시간이며, 글을 쓰기 시작한 뒤에는 다음 글이 올 때까지 기다리는 시간입니다. 기본값은 300입니다. |
| **Retries** | Anthropic이 요청 한도 초과(429)나 서버 오류(5xx, 529 *overloaded* 포함)로 응답하거나 연결할 수 없을 때 요청을 다시 시도하는 횟수입니다. 기본값은 2이며, 0으로 하면 다시 시도하지 않습니다. |
| **Prompt caching** | Anthropic이 읽은 프롬프트를 보관하는 시간입니다. 같은 내용으로 시작하는 다음 요청은 그 부분을 캐시에서 읽습니다. **5 minutes**(기본값), **1 hour**, **Off** 중에서 선택합니다. [프롬프트 캐싱](#prompt-caching)을 참고하세요. |

**Test Connection**은 대화 상자에 입력된 값으로(저장하기 전에도) 모델 목록을 가져오고, 선택한 모델에 토큰 몇 개를 요청합니다.

![Anthropic Claude 제공자의 Per Type Settings](../../images/plugin-anthropic.png)

![Claude 제공자가 있는 Inference Providers 목록](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## 추론

추론 설정은 다른 제공자와 마찬가지로 제공자의 일반 설정에 있는 것을 사용합니다.

- **Enabled Reasoning**을 끄면 사고에 관한 내용은 아무것도 전송되지 않습니다. 기본적으로 사고하는 모델은 그대로 사고하지만(Opus 5.5는 사고하지 않도록 지시할 수 없습니다) 그 내용은 표시되지 않으며, 그 밖의 모델은 사고하지 않습니다.
- 켜면 모델이 사고 과정의 요약을 보내며, 이는 해당 이야기 부분의 추론 내용으로 표시됩니다. Claude 4.6 이상에서는 **Reasoning Effort**가 적응형 사고(adaptive thinking)를 사용하는 모델의 effort(low, medium, high)가 됩니다. 얼마나 사고할지는 모델이 결정합니다. 이전 모델(Haiku 4.5를 포함한 Claude 4.5 이하)에서는 사고 토큰 예산이 되며, 각각 1 024, 8 192, 24 576개입니다. **None**은 끈 것과 같습니다. **Custom**은 이전 모델에는 8 192 토큰을 주고, 최신 모델의 effort는 모델에 맡깁니다.

사고 토큰은 생성된 토큰으로 계산되며, 여러분이 설정한 응답 크기에서 차감됩니다. 모델이 응답 크기를 모두 사고에 써 버리면 이야기 부분이 빈 채로 돌아오고, 응답 크기를 모두 사용했다는 오류가 표시됩니다. 이럴 때는 **Max Response Tokens**를 늘리거나 effort를 낮추세요. Claude는 모든 요청에 응답 크기가 필요합니다. 제공자와 프로토콜 어느 쪽에도 설정되어 있지 않으면 16 000이 사용됩니다.

<a id="what-works"></a>

## 지원되는 기능

이야기에 필요한 모든 기능이 OpenAI 호환 제공자와 똑같이 작동합니다. 스트리밍, 생성 중지, 요약, [모델을 호출하는 확장 기능](index.md), 모델이 호출할 수 있는 함수([이름 생성기](name-generator.md)가 몇 가지를 제공합니다), 그리고 메시지에 첨부한 그림(JPEG, PNG, GIF, WebP), PDF, 텍스트 파일을 모두 지원합니다. 사용자가 쓴 토큰은 Anthropic이 알려 주는 수치를 바탕으로 **Tokens sent**와 **Tokens generated** 열에 집계되며(캐시에서 읽은 토큰과 캐시에 쓴 토큰은 보낸 토큰으로 계산됩니다), 공유 제공자의 [사용 한도](../inference-providers.md#limits-of-shared-providers)도 적용됩니다.

이야기에 표시되는 토큰 수(부분의 크기, 프롬프트)는 Anthropic이 세며(모델의 `count_tokens` 요청), 글마다 한 번씩만 셉니다. 결과는 기억해 둡니다. Anthropic에 요청할 수 없을 때(키가 없거나, 네트워크가 끊겼거나, 오류가 난 경우)는 Marginalia가 1분 동안 직접 토큰 수를 추정한 뒤 다시 시도합니다. 다른 저장 작업이 진행되는 동안 저장하거나 편집한 글도 추정치를 사용합니다. 프롬프트와 함께 보내는 로어의 이미지도 같은 방식으로 Anthropic이 셉니다.

다른 제공자와 다른 점이 두 가지 있습니다.

- **프로토콜의 temperature, top p, 페널티 값은 전송되지 않습니다.** 현재 Claude API는 이 값들을 거부하므로, 모델은 자체 설정으로 샘플링합니다. 프로토콜의 응답 크기는 사용됩니다.
- 대화는 사용자의 메시지로 시작하고 끝나야 하며, Claude는 답변을 이어 쓰지 않습니다. 책의 프롬프트는 항상 이 조건을 만족합니다. 이 조건을 만족하지 않는 확장 기능의 요청은 "bad request" 오류와 함께 거부됩니다.

<a id="prompt-caching"></a>

## 프롬프트 캐싱

새 부분을 만들 때마다 지시문, 로어북 항목, 요약, 지금까지의 이야기를 담은 프롬프트 전체가 다시 전송됩니다.
**Prompt caching**을 켜면 Anthropic이 읽은 내용을 보관해 두고, 다음 요청에서 같은 내용으로 시작하는 부분은 캐시에서 읽습니다. 캐시에서 읽는 것은 프롬프트를 새로 읽는 것보다 훨씬 저렴하고 답변도 더 빨리 시작됩니다. 캐시에 쓰는 것은 일반 입력보다 비용이 조금 더 듭니다(**5 minutes**보다 **1 hour**가 더 비쌉니다). 보관 시간은 캐시를 사용하는 요청이 있을 때마다 새로 시작되므로, 꾸준한 속도로 쓸 때는 **5 minutes**가, 부분과 부분 사이에 오래 쉴 때는 **1 hour**가 알맞습니다.

캐시는 새 프롬프트의 앞부분이 이전 프롬프트와 같은 데까지만 도움이 됩니다([캐시가 도움이 되지 않을 수 있는 이유](../prompt-cache.md#why-a-cache-may-not-help) 참고). 프롬프트 앞쪽에서 로어북 항목이 하나 추가되거나 빠지면 그 뒤의 내용은 모두 새것이 됩니다. 짧은 프롬프트는 아예 캐시되지 않습니다(최소 길이는 모델에 따라 다릅니다). 캐시에서 읽은 토큰 수는 Anthropic이 알려 주는 사용량에 포함됩니다. 이 설정을 거부하는 프록시를 사용한다면 **Off**로 설정하세요.

<a id="when-the-extension-is-not-loaded"></a>

## 확장 기능이 불러와져 있지 않을 때

확장 기능을 내려도 여러분이 만든 제공자는 *Extension: anthropic* 유형으로 목록에 남아 있으며, 확장 기능을 다시 불러오면 정상적으로 작동합니다. 확장 기능이 불러와져 있지 않은 동안에는 이런 제공자를 사용하는 책에서 글을 생성할 수 없습니다. 이때 확장 기능을 불러오거나 다른 제공자를 선택하라는 오류가 표시됩니다. 제공자를 열어 일반 설정을 바꾸는 것은 여전히 가능합니다. Claude 설정은 확장 기능이 불러와져 있을 때만 표시되며, 설정값은 그대로 유지됩니다.

<a id="not-supported"></a>

## 지원되지 않는 기능

- **Amazon Bedrock, Google Vertex AI, Microsoft Foundry.** Claude API의 API 키만 지원됩니다.
- Anthropic 서버에서 실행되는 도구(웹 검색, 코드 실행).
