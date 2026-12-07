---
label: xAI Grok
order: 26
---

# xAI Grok

xAI의 자체 API를 통해 xAI의 Grok 모델을 [추론 제공자](../inference-providers.md)로 추가합니다.

Grok은 일반 *OpenAI Compatible* 제공자와 URL `https://api.x.ai/v1`을 사용해도 연결할 수 있습니다. 이 확장 기능은 xAI API와 직접 통신하므로, 추론 내용이 추론으로 구분되어 표시되고, xAI가 알려 주는 정확한 토큰 수(추론 토큰 포함)가 집계되며, 이 서비스에 맞춘 모델 목록과 연결 테스트를 사용할 수 있습니다.

!!!warning 이야기 본문이 xAI로 전송됩니다
이 제공자를 사용하는 AI의 모든 요청(이야기, 로어북 항목, 요약이 담긴 프롬프트, 모델의 응답, 에이전트나 명령이 보내는 그림)은 xAI의 서버(`api.x.ai` 또는 직접 설정한 프록시)로 전송됩니다. 전송된 내용이 그곳에서 어떻게 처리되는지는 xAI의 API 이용 약관과 개인정보 처리방침에 따라 결정됩니다. 다른 제공자는 여러분이 선택한 서버로 보내며, 그 서버는 여러분 자신의 것일 수도 있습니다. xAI로 보내서는 안 되는 글에는 이 제공자를 사용하지 마세요. 다른 사용자와 함께 쓰는 서버에서 관리자가 이 제공자의 AI를 공유하면, 그 AI를 사용하는 모든 사람의 이야기 본문이 xAI로 전송됩니다.
!!!

<a id="installing"></a>

## 설치하기

[확장 기능 관리](../administration/extensions.md)에 설명된 대로 *Admin → Extensions*에서 확장 기능을 불러옵니다. 불러오고 나면 추론 제공자 대화 상자의 **Type** 목록에 **Extension** 항목이 생기고, *Per Type Settings* 탭 상단의 **Provider** 목록에서 **xAI Grok**을 선택할 수 있습니다.

<a id="adding-a-grok-provider"></a>

## Grok 제공자 추가하기

1. [xAI Console](https://console.x.ai)에서 API 키를 발급받습니다.
2. **Inference Providers** 탭에서 **Add Inference Provider**를 클릭하고, **Name**을 입력한 다음, 유형은 **Extension**, 제공자는 **xAI Grok**을 선택합니다.
3. *General Settings*(컨텍스트 크기, 응답 크기, [추론](#reasoning))와 *Per Type Settings* 탭의 제공자 설정을 입력한 다음 **Test Connection**을 클릭합니다.

![Grok 제공자](../../images/plugin-grok.png)

![목록에 표시된 Grok 제공자](../../images/plugin-grok-list.png)

| 필드 | |
|---|---|
| **Api Key** | xAI Console의 키입니다. 암호화되어 저장되며 다시 표시되지 않습니다. 제공자를 편집할 때 다른 키를 입력하려면 **Reset**을 클릭하세요. |
| **Model** | 사용할 모델입니다(예: `grok-4` 또는 `grok-3-mini`). **Refresh**를 누르면 여러분의 키로 사용할 수 있는 모델이 나열됩니다. 목록에 없는 이름을 직접 입력할 수도 있습니다. |
| **URL** | 선택 사항입니다. 비워 두면 xAI의 API(`https://api.x.ai/v1`)를 사용합니다. 프록시를 거쳐 요청을 보내려면 여기에 설정하세요. |
| **Timeout (seconds)** | xAI의 응답을 기다리는 시간이며, 글을 쓰기 시작한 뒤 다음 텍스트를 기다리는 시간이기도 합니다. 기본값은 300입니다. |
| **Retries** | xAI가 요청 한도 초과(429)나 서버 오류(5xx)로 응답하거나 연결할 수 없을 때 요청을 다시 시도하는 횟수입니다. 기본값은 2이며, 0이면 재시도하지 않습니다. |
| **Send the reasoning effort** | *Automatic*은 추론 강도를 `grok-3-mini`에만 보내고, *Always*는 모든 모델에 보내며, *Never*는 어느 모델에도 보내지 않습니다. *Custom* 추론 강도는 절대 전송되지 않습니다. |

**Test Connection**은 대화 상자에 입력된 값으로(저장하기 전에도) 모델 목록을 가져오고, 선택한 모델에 토큰 몇 개를 요청합니다.

<a id="reasoning"></a>

## 추론

추론 설정은 다른 제공자와 마찬가지로 제공자의 일반 설정에 있는 것을 사용합니다. 추론을 켜면 모델이 보여 주는 추론 내용이 이야기 파트의 추론으로 들어옵니다. 추론 강도는 이를 받아들이는 모델에만 전송됩니다(`grok-3-mini`: *low*, 또는 medium과 high의 경우 *high*). 다른 Grok 모델은 기본 방식대로 생각하며 이 매개변수를 거부합니다.

<a id="what-works"></a>

## 지원하는 기능

스트리밍, 생성 중지, JSON 스키마, 모델이 호출할 수 있는 함수, 첨부 파일로서의 그림(JPEG, PNG)과 텍스트 파일, 공유 AI의 한도, 사용량 집계는 OpenAI 호환 제공자와 똑같이 작동합니다. 사용량은 xAI가 알려 주는 값이며, 추론 토큰은 생성 토큰으로 계산됩니다. [프로토콜](../protocols.md)의 temperature, top p, 페널티는 활성화한 경우에 전송됩니다. 일부 추론 모델은 페널티를 거부합니다. 지원하지 않는 기능은 xAI의 서버 측 도구(실시간 검색, 코드 실행)와 이미지 및 동영상 생성입니다.
