---
label: Google Gemini
order: 14
---

# Google Gemini

Google의 Gemini 모델을 [추론 제공자](../inference-providers.md)로 추가합니다. OpenAI 호환 API가 아니라 Google 자체 API를 사용합니다.

Google은 OpenAI 호환 엔드포인트도 제공하며, 이는 일반 *OpenAI Compatible* 제공자로 사용할 수 있습니다. 이 확장 기능은 Gemini API와 직접 통신하므로(Google Gen AI SDK), 호환 엔드포인트에는 없는 기능을 쓸 수 있습니다. 추론으로 표시되는 **모델의 사고 요약**, Gemini 3의 사고 수준과 이전 모델의 사고 예산, 안전 필터, 그리고 Google이 알려 주는 정확한 토큰 수가 그것입니다.

!!!warning 여러분의 이야기 텍스트는 Google로 전송됩니다
이 제공자를 사용하는 AI의 모든 요청, 즉 이야기와 로어북 항목과 요약이 담긴 프롬프트, 모델의 답변, 에이전트나 명령이 보내는 파일과 그림은 Google 서버(`generativelanguage.googleapis.com`, 또는 직접 설정한 프록시)로 전송됩니다. 그곳에서 데이터가 어떻게 처리되는지(보관 여부, 모델 개선에 사용되는지 여부)는 Gemini API에 대한 Google의 약관과 개인정보처리방침에 따르며, API 키의 요금제에 따라 달라집니다. 다른 제공자는 여러분이 선택한 서버로 데이터를 보내며, 그 서버는 여러분 자신의 것일 수도 있습니다. Google에 보내서는 안 되는 텍스트에는 이 제공자를 사용하지 마세요. 다른 사용자와 함께 쓰는 서버에서 관리자가 이 제공자의 AI를 공유하면, 그 AI를 사용하는 모든 사람의 이야기 텍스트가 Google로 전송됩니다.
!!!

<a id="installing"></a>

## 설치하기

[확장 기능 관리하기](../administration/extensions.md)에 설명된 대로 *Admin → Extensions*에서 확장 기능을 불러옵니다.
JAR 파일은 큽니다(약 14 MB). Google의 SDK와 이 SDK에만 필요한 라이브러리가 들어 있기 때문입니다. Marginalia의 다른 어떤 부분도 이것들을 사용하지 않습니다.

불러오고 나면 추론 제공자 대화 상자의 **Type** 목록에 **Extension**이라는 새 항목이 생기고, *Per Type Settings* 탭 맨 위의 **Provider** 목록에서 **Google Gemini**를 고를 수 있습니다(선택지가 이것뿐인 동안에는 자동으로 선택됩니다).
AI를 제공하는 확장 기능을 불러오지 않았다면 **Extension**은 선택지에 나타나지 않습니다.

<a id="adding-a-gemini-provider"></a>

## Gemini 제공자 추가하기

1. [Google AI Studio](https://aistudio.google.com/apikey)에서 API 키를 발급받습니다.
2. **Inference Providers** 탭에서 **Add Inference Provider**를 클릭하고, **Name**을 입력한 다음 유형으로 **Extension**을, 제공자로 **Google Gemini**를 선택합니다.
3. *General Settings*(컨텍스트 크기, 응답 크기, [추론](#reasoning))와 *Per Type Settings* 탭의 제공자 설정을 입력한 다음 **Test Connection**을 클릭합니다.

![Extension 유형 제공자의 일반 설정](../../images/plugin-googlegenai-general.png)

![Google Gemini 제공자의 Per Type Settings](../../images/plugin-googlegenai.png)

그러면 이 제공자는 다른 제공자와 똑같이 목록에 나타나며, *Type* 열에는 제공자의 이름이 표시됩니다.

![Google Gemini 제공자가 있는 Inference Providers 목록](../../images/plugin-googlegenai-list.png)

| 필드 | |
|---|---|
| **Api Key** | Google AI Studio의 키입니다. 암호화하여 저장되며 다시 표시되지 않습니다. 제공자를 편집할 때 다른 키를 입력하려면 **Reset**을 클릭하세요. |
| **Model** | 사용할 모델입니다. 예: `gemini-2.5-flash` 또는 `gemini-3-pro-preview`. **Refresh**를 누르면 여러분의 키로 글쓰기에 사용할 수 있는 모델 목록을 가져옵니다. 목록에 없는 이름을 직접 입력할 수도 있습니다. |
| **URL** | 선택 사항입니다. 비워 두면 Google의 API(`generativelanguage.googleapis.com`)를 사용하며, 프록시를 통해 요청을 보내려면 설정하세요. |
| **Timeout (seconds)** | Google의 응답을 기다리는 시간, 그리고 글을 쓰기 시작한 뒤 다음 텍스트를 기다리는 시간입니다. 기본값은 300입니다. |
| **Retries** | Google이 속도 제한(429)이나 서버 오류(5xx)로 응답하거나 연결할 수 없을 때 요청을 반복하는 횟수입니다. 기본값은 2이며, 0이면 재시도하지 않습니다. |
| **Turn off the safety filters** | 조정 가능한 안전 범주(괴롭힘, 증오 발언, 성적으로 노골적인 내용, 위험한 콘텐츠)에 `BLOCK_NONE`를 보냅니다. 소설은 이 필터에 자주 걸립니다. 무엇을 보내든 Google이 여전히 차단하는 콘텐츠도 있습니다. |

**Test Connection**은 대화 상자에 입력한 값으로(저장하기 전에) 모델 목록을 가져오고, 선택한 모델에 토큰 몇 개를 요청합니다.

<a id="reasoning"></a>

## 추론

추론 설정은 다른 모든 제공자와 마찬가지로 제공자의 일반 설정에 있는 것을 사용합니다.

- **Enabled Reasoning**을 끄면 모델은 기본 방식대로 사고하며, 사고 내용은 표시되지 않습니다.
- 켜면 모델이 사고 요약을 보내고, 이것이 해당 이야기 부분의 추론으로 표시됩니다. **Reasoning Effort**는 얼마나 많이 사고할지를 정합니다. Gemini 3 모델에서는 사고 수준(low, medium, high)이고, 이전 모델에서는 1 024, 8 192 또는 24 576 사고 토큰의 예산입니다. **None**은 끈 것과 같습니다.

사고 토큰은 생성된 토큰으로 계산되며, 여러분이 설정한 응답 크기에서 차감됩니다. 모델이 이를 모두 사고에 써 버리면 이야기 부분이 빈 채로 돌아오고, 오류 메시지에 응답 크기를 모두 사용했다고 표시됩니다. **Max Response Tokens**를 늘리거나 추론 강도를 낮추세요.

<a id="what-works"></a>

## 작동하는 기능

이야기에 필요한 모든 기능이 OpenAI 호환 제공자와 똑같이 작동합니다. 스트리밍, 생성 중지, 요약, [모델을 호출하는 확장 기능](index.md), 모델이 호출할 수 있는 함수([이름 생성기](name-generator.md)가 몇 가지를 제공합니다), 메시지에 첨부한 이미지와 파일이 모두 지원됩니다. 사용자가 쓴 토큰은 Google이 알려 주는 수치를 바탕으로 **Tokens sent**와 **Tokens generated** 열에 집계되며, 공유 제공자의 [한도](../inference-providers.md#limits-of-shared-providers)도 적용됩니다.

이야기에 표시되는 토큰 수(부분의 크기, 프롬프트)는 Google이 계산하며(모델의 `countTokens` 요청), 텍스트마다 한 번씩 계산하고 그 결과는 기억해 둡니다. Google에 물어볼 수 없을 때(키 없음, 네트워크 없음, 오류)는 Marginalia가 1분 동안 직접 수를 추정한 뒤 Google에 다시 시도합니다. 다른 저장 작업이 진행되는 동안 저장하거나 편집한 텍스트도 추정치로 계산됩니다. 추정치는 Google이 청구하는 수치와 약간 다릅니다. 프롬프트와 함께 전달되는 로어의 이미지도 같은 방식으로 Google이 계산합니다.

<a id="when-the-extension-is-not-loaded"></a>

## 확장 기능을 불러오지 않았을 때

확장 기능을 언로드해도 여러분이 만든 제공자는 *Extension: google-genai* 유형으로 목록에 남아 있으며, 확장 기능을 다시 불러오면 다시 작동합니다. 불러오지 않은 동안에는 이런 제공자를 사용하는 책에서 생성할 수 없습니다. 오류 메시지가 확장 기능을 불러오거나 다른 제공자를 선택하라고 알려 줍니다. 제공자를 열어 일반 설정을 바꾸는 것은 여전히 가능합니다. Gemini 설정은 확장 기능을 불러온 경우에만 표시되며, 그 값은 변경되지 않고 유지됩니다.

<a id="not-supported"></a>

## 지원하지 않는 기능

- **Vertex AI**(프로젝트와 자격 증명을 사용하는 Google Cloud). Gemini API의 API 키만 지원합니다.
- 이미지 생성 및 Gemini의 기타 출력 유형: 텍스트만 작성합니다.
