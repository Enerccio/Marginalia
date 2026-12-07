---
label: Google Gemini
order: 14
---

# Google Gemini

OpenAI 호환 API 대신 Google 자체 API를 통해 Google의 Gemini 모델을 [추론 제공자](../inference-providers.md)로 추가합니다.

Google은 OpenAI 호환 엔드포인트도 제공하며, 이는 일반 *OpenAI Compatible* 제공자로 사용할 수 있습니다. 이 확장 기능은 Gemini API(Google Gen AI SDK)와 직접 통신하므로 호환 엔드포인트에는 없는 기능을 제공합니다. 추론으로 표시되는 **모델의 사고 요약**, Gemini 3의 사고 수준과 이전 모델의 사고 예산, 안전 필터, 그리고 Google이 알려 주는 정확한 토큰 수입니다.

!!!warning 이야기 본문이 Google로 전송됩니다
이 제공자를 사용하는 AI의 모든 요청(이야기, 로어북 항목, 요약이 담긴 프롬프트, 모델의 답변, 에이전트나 명령이 보내는 파일과 그림)은 Google 서버(`generativelanguage.googleapis.com` 또는 직접 설정한 프록시)로 전송됩니다. 그곳에서 데이터가 어떻게 처리되는지는 Gemini API에 대한 Google의 약관과 개인정보처리방침에 따라 결정됩니다(보관 여부, 모델 개선에 사용되는지 여부 등이며, 이는 API 키의 요금제에 따라 다릅니다). 다른 제공자는 여러분이 선택한 서버로 전송하며, 그 서버는 여러분 소유일 수도 있습니다. Google에 보내서는 안 되는 글에는 이 제공자를 사용하지 마세요. 다른 사용자와 함께 쓰는 서버에서 관리자가 이 제공자의 AI를 공유하면, 그 AI를 사용하는 모든 사람의 이야기 본문이 Google로 전송됩니다.
!!!

<a id="installing"></a>

## 설치

[확장 기능 관리](../administration/extensions.md)에 설명된 대로 *Admin → Extensions*에서 확장 기능을 불러옵니다.
JAR 파일은 용량이 큽니다(약 14 MB). Google의 SDK와 SDK에만 필요한 라이브러리가 들어 있기 때문입니다. Marginalia의 다른 부분은 이를 사용하지 않습니다.

불러오고 나면 추론 제공자 대화 상자의 **Type** 목록에 **Extension**이라는 새 항목이 생기고, *Per Type Settings* 탭 상단의 **Provider** 목록에서 **Google Gemini**를 선택할 수 있습니다(이것 하나뿐이면 자동으로 선택됩니다).
AI를 제공하는 확장 기능을 불러오지 않으면 **Extension**은 표시되지 않습니다.

<a id="adding-a-gemini-provider"></a>

## Gemini 제공자 추가하기

1. [Google AI Studio](https://aistudio.google.com/apikey)에서 API 키를 발급받습니다.
2. **Inference Providers** 탭에서 **Add Inference Provider**를 클릭하고 **Name**을 입력한 다음, 유형으로 **Extension**을, 제공자로 **Google Gemini**를 선택합니다.
3. *General Settings*(컨텍스트 크기, 응답 크기, [추론](#reasoning))와 *Per Type Settings* 탭의 제공자 설정을 입력한 뒤 **Test Connection**을 클릭합니다.

![Extension 유형 제공자의 일반 설정](../../images/plugin-googlegenai-general.png)

![Google Gemini 제공자의 Per Type Settings](../../images/plugin-googlegenai.png)

그러면 제공자가 다른 제공자와 마찬가지로 목록에 나타나며, *Type* 열에는 제공자 이름이 표시됩니다.

![Google Gemini 제공자가 있는 Inference Providers 목록](../../images/plugin-googlegenai-list.png)

| Field | |
|---|---|
| **Api Key** | Google AI Studio의 키입니다. 암호화되어 저장되며 다시 표시되지 않습니다. 제공자를 편집할 때 다른 키를 입력하려면 **Reset**을 클릭하세요. |
| **Model** | 사용할 모델입니다(예: `gemini-2.5-flash` 또는 `gemini-3-pro-preview`). **Refresh**를 누르면 여러분의 키로 글쓰기에 사용할 수 있는 모델 목록이 표시됩니다. 목록에 없는 이름을 직접 입력할 수도 있습니다. |
| **URL** | 선택 사항입니다. 비워 두면 Google의 API(`generativelanguage.googleapis.com`)를 사용하며, 프록시를 거쳐 요청을 보내려면 여기에 설정합니다. |
| **Timeout (seconds)** | Google의 응답을 기다리는 시간이자, 글을 쓰기 시작한 뒤 다음 텍스트를 기다리는 시간입니다. 기본값은 300입니다. |
| **Retries** | Google이 속도 제한(429)이나 서버 오류(5xx)로 응답하거나 연결할 수 없을 때 요청을 다시 시도하는 횟수입니다. 기본값은 2이며, 0이면 재시도하지 않습니다. |
| **Turn off the safety filters** | 조정 가능한 안전 범주(괴롭힘, 증오심 표현, 성적으로 노골적인 콘텐츠, 위험한 콘텐츠)에 대해 `BLOCK_NONE`를 보냅니다. 소설은 필터에 자주 걸립니다. 무엇을 보내든 Google이 여전히 차단하는 콘텐츠도 있습니다. |

**Test Connection**은 대화 상자에 입력된 값으로(저장하기 전에) 모델 목록을 가져오고, 선택한 모델에 토큰 몇 개를 요청합니다.

<a id="reasoning"></a>

## 추론

추론 설정은 다른 제공자와 마찬가지로 제공자의 일반 설정에 있는 항목을 따릅니다.

- **Enabled Reasoning**이 꺼져 있으면 모델은 기본 방식대로 사고하며, 사고 과정은 표시되지 않습니다.
- 켜져 있으면 모델이 사고 요약을 보내고, 이는 이야기 파트의 추론으로 표시됩니다. **Reasoning Effort**는 모델이 얼마나 많이 사고할지를 정합니다. Gemini 3 모델에서는 사고 수준(low, medium, high)이고, 이전 모델에서는 1 024, 8 192 또는 24 576 사고 토큰의 예산입니다. **None**은 끈 것과 같고, **Custom**을 선택하면 모델은 기본값만큼 사고합니다.

사고 토큰은 생성 토큰으로 계산되며, 설정한 응답 크기에서 차감됩니다. 모델이 응답 크기를 모두 사고에 써 버리면 이야기 파트가 빈 채로 돌아오고, 응답 크기를 모두 소진했다는 오류가 표시됩니다. 이때는 **Max Response Tokens**를 늘리거나 사고 강도를 낮추세요.

<a id="what-works"></a>

## 지원되는 기능

이야기에 필요한 모든 기능은 OpenAI 호환 제공자와 똑같이 작동합니다. 스트리밍, 생성 중지, 요약, [모델을 호출하는 확장 기능](index.md), 모델이 호출할 수 있는 함수([Name generator](name-generator.md)가 몇 가지를 제공합니다), 메시지에 첨부한 이미지와 파일이 모두 지원됩니다. 사용자가 쓴 토큰은 Google이 알려 주는 수치를 바탕으로 **Tokens sent**와 **Tokens generated** 열에 집계되며, 공유 제공자의 [제한](../inference-providers.md#limits-of-shared-providers)도 적용됩니다.

이야기에 표시되는 토큰 수(파트 크기, 프롬프트)는 Google이 계산하며(모델의 `countTokens` 요청), 각 텍스트마다 한 번만 계산하고 그 결과를 기억해 둡니다. Google에 요청할 수 없는 경우(키가 없거나, 네트워크가 없거나, 오류가 발생한 경우)에는 Marginalia가 1분 동안 직접 토큰 수를 추정한 뒤 다시 Google에 요청합니다. 다른 저장 작업이 진행되는 동안 저장되거나 편집된 텍스트도 추정값을 사용합니다. 추정값은 Google이 청구하는 수치와 약간 다릅니다. 프롬프트와 함께 전송되는 로어의 이미지도 같은 방식으로 Google이 계산합니다.

<a id="when-the-extension-is-not-loaded"></a>

## 확장 기능을 불러오지 않았을 때

확장 기능을 내려도 여러분이 만든 제공자는 *Extension: google-genai* 유형으로 목록에 남아 있으며, 확장 기능을 불러오면 다시 작동합니다. 불러오지 않은 동안에는 이런 제공자를 사용하는 책에서 생성할 수 없습니다. 오류 메시지가 확장 기능을 불러오거나 다른 제공자를 선택하라고 알려 줍니다. 제공자를 열어 일반 설정을 변경하는 것은 여전히 가능합니다. Gemini 설정은 확장 기능을 불러온 경우에만 표시되며, 그대로 유지됩니다.

<a id="not-supported"></a>

## 지원되지 않는 기능

- **Vertex AI**(프로젝트와 자격 증명을 사용하는 Google Cloud). Gemini API의 API 키만 지원됩니다.
- 이미지 생성 및 Gemini의 기타 출력 유형: 텍스트만 작성됩니다.
