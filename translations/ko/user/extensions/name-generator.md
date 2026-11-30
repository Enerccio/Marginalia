---
label: 이름 생성기
order: 7
---

# 이름 생성기

모델이 이름을 직접 지어내는 대신 요청할 수 있게 해 줍니다. 이름은 여러 나라의 이름과 성, 지명, 신, 괴물, 약품, 회사, 음식 등 실제 이름 목록에서 나오며, 마르코프 연쇄(Markov chain)로 새로 만들어집니다. 그래서 해당 범주처럼 들리지만 원래 이름을 그대로 베낀 것은 아닙니다.

이 확장 기능은 자체 화면이 없고 설정할 것도 없습니다. 다른 확장 기능이 이 기능의 함수를 모델에게 제공합니다. 현재는 [Lore Generator](lore-generator.md#tools)와 [Arc Outline](arc-outline.md)이 그렇게 하며, 거기에서 모델이 사용할 수 있는 범주를 선택합니다([모델용 도구](tools.md) 참고). 이 기능의 도구 모음은 *Name generator*이며, 지어낸 이름 대신 실제 이름을 건네주는 [Name provider](name-provider.md)의 *Name provider* 옆에 있습니다.

![Lore Generator의 도구 창에서 이름 범주 선택하기](../../images/tools-dialog.png)

<a id="what-the-model-can-do"></a>

## 모델이 할 수 있는 일

| 함수 | 하는 일 |
|---|---|
| `list_name_categories` | 이름 범주를 나열합니다. `filter`를 지정하면 이름에 그 단어가 들어 있는 범주만 나열합니다. |
| `generate_names` | 한 범주의 새 이름을 최대 100개까지 만듭니다. 원하면 최소 길이와 최대 길이를 지정할 수 있습니다. |

길이를 지정하지 않으면 이름은 그 범주의 이름이 보통 갖는 길이가 됩니다(긴 회사 이름 범주에서는 긴 이름이, 짧은 이름(forename) 범주에서는 짧은 이름이 나옵니다). 모델은 2자에서 30자 사이의 다른 길이를 요청할 수 있습니다. 작은 범주는 요청한 것보다 적은 이름을 돌려줄 수 있는데, 연쇄가 만들 수 있는 서로 다른 이름이 바닥나기 때문입니다. 모델은 이름 중 하나를 고르거나, 바꾸거나, 두 개를 합쳐도 됩니다. [도구 창](tools.md#choosing-the-tools)에 있는 *Name generator* 도구 모음의 안내 문구를 참고하세요.

<a id="commands"></a>

## 명령

같은 이름들은 [명령](../commands/index.md)으로도 사용할 수 있습니다. 명령줄에서, 그리고 [에이전트](../agents.md)가 자신의 프롬프트에서 사용할 수 있습니다(예를 들어 [Lore Generator](lore-generator.md)의 `/generate-lore-entry`에 활용).

| 명령 | 하는 일 |
|---|---|
| `/list-name-categories [<filter>]` | 범주를 JSON 배열로 나열합니다. 필터를 지정하면 이름에 필터의 모든 단어가 들어 있는 범주만 나열합니다(각 단어는 낱말의 시작 부분에서 일치해야 하며, 순서와 대소문자는 상관없습니다. `chad male`는 *Africa - Central Africa - Chad - Male*은 찾지만 *…Female*은 찾지 않습니다). |
| `/generate-names category count [min_length [max_length]]` | 해당 범주의 이름을 최대 100개까지 만들어 JSON 배열로 돌려줍니다. 매번 다른 이름이 나옵니다. |

두 명령 모두 읽기만 합니다.

<a id="categories"></a>

## 범주

범주는 약 1270개가 있습니다. 범주 이름을 보면 내용을 알 수 있습니다.

- **세계의 이름과 성**, Kate Monk의 Onomastikon에서 가져온 것: `Europe Western - France - Surnames`, `Ancient World - Egypt - Male`, `India - Hindu Gods - Goddesses`. 수백 개에 이릅니다.
- **75개국의 성**, [popular names by country dataset](https://github.com/sigpwned/popular-names-by-country-dataset)(CC0)의 로마자 표기 성: `Armenia - Surnames`, `Japan - Surnames`, `Kosovo - Surnames`. 목록이 작아서(이름 6개에서 약 150개) 연쇄가 짧게 유지되고 새 이름은 실제 이름과 비슷합니다. 실제 이름 자체가 필요하면 [Name provider](name-provider.md)를 사용하세요.
- **다른 모음에서 가져온 목록**: 신, 천사, 악마, 고대 도시와 국가, 황제, 행성(fantasygen), Corpora(동물, 타로, 톨킨의 이름, 왕좌의 게임 가문, 약품, 병원, 직물, 보석, 프로그래밍 언어 등)와 markov-namegen-lib(포켓몬, 드래곤, 칵테일, 은행, 로마 지명 등).

<a id="groups"></a>

### 그룹

약 170개 항목은 범주의 **그룹**입니다. 한 언어에 속한 여러 작은 목록을 하나로 묶은 것이므로, *Germany - Germanic - Male*, *Germany - Biblical - Male*, *Austria - First names - Male* 등에서 하나를 고르는 대신 `German - Male`를 요청하면 됩니다. 그룹은 다른 범주처럼 목록에 나타나며, [도구 창](tools.md)에서 그룹 하나는 항목 하나입니다. 그룹은 다음과 같습니다.

- **언어별**, 해당 목록이 있는 경우 각각 `- Male`, `- Female`, `- Surnames` 형태: 독일어, 프랑스어, 스페인어(성에는 라틴아메리카가 포함됩니다), 이탈리아어, 포르투갈어, 네덜란드어, 스칸디나비아, 핀계, 발트, 아일랜드, 스코틀랜드, 웨일스, 켈트(전체), 서슬라브, 동슬라브, 남슬라브, 그리스어, 헝가리어, 루마니아어, 알바니아어, 캅카스, 튀르크계, 페르시아어, 아랍어, 유대인, 힌두(알파벳순 남성 이름 목록 네 개를 하나로 묶음), 남아시아, 동남아시아, 말레이·인도네시아, 폴리네시아, 그리고 아프리카 지역(서부, 동부, 남부, 북부, 중부). `Chinese`, `Japanese`, `Korean`, `Vietnamese`에는 `- Surnames`가 있습니다.
- **성별 무관**: `<Language> - Forenames`(`German - Forenames`, `Spanish - Forenames`, `Celtic - Forenames` 등)는 해당 언어의 남성 목록과 여성 목록, 그리고 남녀 공용 이름 목록을 함께 사용하므로, 한 번 호출하면 남성 이름과 여성 이름이 섞여 나옵니다(비율은 목록 크기를 따르며, 대개 남성이 절반에서 4분의 3 사이입니다). 중국어, 일본어, 한국어, 베트남어에도 있습니다. 섞으면 한쪽으로 치우치는 언어(튀르크계, 남아시아, 서아프리카와 남아프리카, 말레이·인도네시아)에는 남성 그룹과 여성 그룹만 있습니다.
- **과거의 이름**: 앵글로색슨, 중세 게르만, 중세 영어, 고대 근동.
- **아메리카 원주민**: `Native American - Male`, `- Female`, `- Surnames`(Onomastikon의 북아메리카 범주: 아파치, 수, 이로쿼이, 체로키, 이누이트 등), 그리고 중남아메리카에 대한 같은 구성(아즈텍, 마야, 잉카, 아마존).
- **기타**: `English - Surnames`(부칭, 직업, 지명 등), `Saints`, `Deities`, `Fantasy Creatures`, `Game of Thrones Houses`.

확장 기능은 이름 하나마다 먼저 그룹의 범주 중 하나를 무작위로 고른 다음, 그 범주의 연쇄로(그 범주의 일반적인 길이에 맞춰) 이름을 만듭니다. 따라서 이름은 모든 범주를 뒤섞은 소리가 아니라 하나의 민족과 언어처럼 들리며, 한 번의 호출로 여러 범주의 이름이 나옵니다. 출신이나 글자별로 나뉜 국가 목록은 크기에 비례해 선택됩니다(이름 600개짜리 목록이 10개짜리 목록보다 자주 선택됩니다). 언어와 국가 전체를 묶은 그룹(튀르크계, 캅카스, 발트, 폴리네시아, 아프리카 지역, 아메리카 원주민 등)에서는 모든 구성원이 선택될 확률이 같습니다. 일부 그룹의 원자료는 분량이 적고 일부는 영어 번역(*Calf-Woman*)이어서 이름이 거칠게 나옵니다.
그룹은 `name-groups.json`의 한 줄입니다(구성원과 선택 방식). [플러그인 README](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md#groups)를 참고하세요.

각 범주에는 그 범주에 가장 잘 맞는 길이의 연쇄(짧은 목록에는 원본을 덜 반복하는 짧은 연쇄)와 그 범주의 이름이 보통 갖는 길이가 있습니다. 목록 자체는 Marginalia에 포함되지 않습니다. 확률만 포함되므로 확장 기능에서 원래 이름을 읽어 낼 수는 없습니다. 일부 원자료에는 자체 라이선스가 있으니 [플러그인 README](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md)를 참고하세요.

<a id="usage"></a>

## 사용법

*Admin → Extensions*에서 확장 기능을 불러옵니다. 다음 생성부터 적용됩니다. 이 기능을 사용하는 확장 기능은 이 기능이 불러와져 있으면 찾아내며, 그 확장 기능보다 나중에 설치했거나 언로드했다가 다시 설치한 경우에도 마찬가지입니다. Lore Generator를 다시 시작할 필요는 없습니다. 이 기능과 다른 도구 모음이 없으면 Lore Generator에는 *Tools* 버튼이 없습니다.
