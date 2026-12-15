---
label: 프롬프트 템플릿
order: 100
---

# 프롬프트 템플릿

템플릿은 [Handlebars](https://handlebarsjs.com/guide/) 문법을 쓰며, SillyTavern [매크로](macros.md)로 확장되어 있습니다. 이 페이지에서는 각 템플릿이 받는 변수와 Handlebars 문법 부분을 다룹니다.

{%{

<a id="variables"></a>

## 변수

이중 중괄호로 감싼 변수는 그 값으로 바뀝니다. `{{instructions}}`은 해당 부분에 대해 작성한 지시문이 됩니다. 값이 비어 있으면 아무것도 출력되지 않습니다.

<a id="variables-of-each-template"></a>

### 템플릿별 변수

| 템플릿 | 변수 |
|---|---|
| **Master Template** | `{{backgroundLore}}` 활성화된 로어북 항목(*In Lore Block*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` 분기의 모든 요약, `{{annotations}}` 모델에 전달하도록 표시한 [노트](../books/annotations.md#giving-a-note-to-the-model)(프롬프트에 들어가는 부분용) |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - 턴 지시문 |
| **Summary Prompt** | `{{text}}` 요약할 부분, `{{backgroundLore}}` 요약 대상 부분이 작성될 때 활성화되어 있던 로어 |
| **Meta Summary Prompt** | `{{summaryBlocks}}` 병합할 요약(오래된 것부터), `{{backgroundLore}}` 메타 요약 대상 부분이 작성될 때 활성화되어 있던 로어 |
| **Lorebook entry** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### 어디서나 쓸 수 있는 변수

모든 템플릿은 자기 변수 외에 다음 변수도 쓸 수 있습니다.

| 변수 | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | 작성 중인 부분의 턴 지시문(요약의 경우 요약 대상 부분의 지시문). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | 책의 서사 설정. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | 책의 이름과 설명. |
| `{{temporary-npcs}}` | [Temporary NPCs](../extensions/temporary-npcs.md) 확장 기능이 설치되어 있을 때 책에서 체크된 NPC. 다른 확장 기능도 변수를 추가할 수 있으며, 힌트에 목록이 표시됩니다. |

각 템플릿 필드의 힌트 팝오버(ⓘ)에도 이 변수들이 나열됩니다.

<a id="typos"></a>

### 오타

존재하지 않는 변수는 **`Error`**라는 단어로 출력됩니다. 예를 들어 `{{instruction}}`(*s*가 빠짐)는 프롬프트에 *Error*를 넣습니다. 템플릿 필드(책의 *Prompts*, *Settings*, 로어북 항목)는 이런 이름을 필드 아래에 *Unknown names (sent to the model as "Error")*로 나열합니다. 이는 경고일 뿐이며 템플릿은 그대로 저장되므로, 나열된 이름을 고치세요. 변수와 섹션은 출력되지 않는 `{{#if}}` 분기 안에서도 모두 검사됩니다. 조건으로만 쓰인 이름은 *Error*를 출력하지 않으므로 보고되지 않습니다. `{{#if name}}`에서는 알 수 없는 이름이 거짓이고, SillyTavern `{{if name}}`에서는 일반 텍스트로 취급되어 참이 됩니다.

<a id="sections"></a>

## 섹션

섹션은 변수에 값이 있을 때만 내용을 출력합니다. 섹션 안에서 `{{.}}`은 그 값입니다.

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

*Scene Setting*이 비어 있으면 줄 전체가 사라집니다. 기본 템플릿은 모든 곳에서 이 방식을 쓰므로 프롬프트에 빈 제목이 남지 않습니다.

**반전 섹션(inverted section)**은 변수가 비어 있을 때만 내용을 출력합니다.

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

<a id="conditions"></a>

## 조건

`{{#if}}`과, 선택 사항인 `{{else}}`:

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}`은 `{{#if x}}`의 반대입니다. SillyTavern 형식 `{{if x}}...{{/if}}`도 사용할 수 있으며 더 많은 옵션(부정, 변수, 비교)이 있습니다. [Conditionals](macros.md#conditionals)를 참고하세요.

인수가 없는 매크로는 섹션과 조건에서 변수처럼 쓸 수 있습니다.

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## 주석과 이스케이프

| 문법 | 결과 |
|---|---|
| `{{!-- a comment --}}`, `{{! short comment }}` | 출력에서 제거됩니다. 템플릿에 메모를 남길 때 쓰세요. |
| `\{{instructions}}` | 값 대신 `{{instructions}}`을 그대로 출력합니다. |
| `{{{instructions}}}` | `{{instructions}}`과 같습니다. Marginalia에서는 아무것도 HTML 이스케이프되지 않으므로 `<`, `&`와 따옴표가 그대로 출력됩니다. |

SillyTavern 주석 `{{// ...}}`과 이스케이프 `\{\{...\}\}`도 사용할 수 있습니다. [Utility](macros.md#utility)를 참고하세요.

<a id="order-of-evaluation"></a>

## 평가 순서

생성되는 한 부분에 대해 템플릿은 다음 순서로 처리됩니다.

1. **user prompt**
2. 활성화된 **로어북 항목**(항목의 순서대로)
3. **master template**

모두 하나의 [변수](macros.md#variables) 집합을 공유합니다. user prompt에서 `{{setvar}}`으로 설정한 값은 로어북 항목과 master template에서 읽을 수 있습니다. 로어북 항목에서 설정한 값은 이후 항목과 master template에는 보이지만, 이미 처리가 끝난 user prompt에는 보이지 않습니다.

로어북 필터는 처리된 user prompt를 보므로, user prompt의 매크로가 항목을 활성화하는 텍스트를 만들어 낼 수 있습니다.

<a id="what-is-kept-between-parts"></a>

## 부분 사이에 유지되는 것

| | |
|---|---|
| **로컬 변수**(`{{setvar}}`, `{{.name}}`) | 생성된 부분과 함께 저장됩니다. 다음 부분은 활성 분기의 마지막 부분의 값으로 시작하므로 분기마다 고유한 값을 가집니다. *Regenerate*는 그 앞 부분의 값에서 다시 시작합니다. |
| **글로벌 변수**(`{{setglobalvar}}`, `{{$name}}`) | 책과 함께 저장되며 모든 분기가 공유합니다. *Regenerate*나 부분 삭제로 되돌려지지 않습니다. |
| **요약** | 변수를 읽을 수는 있지만, 변경한 내용은 버려집니다. |

`{{pick}}`은 같은 책에 대해 매번 같은 결과를 내고, `{{random}}`은 매번 새로운 결과를 냅니다.

<a id="writing-your-own-templates"></a>

## 나만의 템플릿 작성하기

기본 템플릿에서 시작하세요. 힌트 팝오버를 열고 **Insert Default Template**을 클릭한 다음 수정합니다. 유지해야 할 것들:

- master template의 `{{#backgroundLore}}` 블록 - 없으면 로어북이 사용되지 않습니다(*Before User Prompt*가 지정된 항목만 모델에 전달됩니다).
- master template의 `{{#summaries}}` 블록 - 없으면 요약이 사라집니다.
- user prompt의 `{{instructions}}` - 없으면 모델이 무엇이 일어나야 하는지 알 수 없습니다.
- summary prompt의 `{{text}}` - 없으면 요약할 대상이 없습니다.

}%}
