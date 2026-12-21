---
label: 명령어
order: 945
icon: terminal
---

# 명령어

명령어는 메뉴를 클릭해 들어가는 대신 직접 입력해서 실행하는 작은 동작입니다. 이야기나 로어북에서 무언가를 찾아보고, 검색해서 바꾸고, 백업을 만드는 일 같은 것들입니다. [확장 기능](../extensions/index.md)은 자체 명령어를 추가하기도 하는데, 예를 들면 로어 항목을 생성하거나 이름을 지어 주는 명령어가 있습니다. [에이전트](../agents.md)가 작업할 때 사용하는 것도 바로 이 명령어들입니다. 그래서 명령어 하나는 한 가지 일을 분명하게 하고, 무엇을 하는지 알려 줍니다. 입력하는 동안 그 설명을 읽을 수 있습니다.

**명령 입력줄**은 [이야기 편집기](../books/story-editor.md)에서 이야기 아래, 메뉴 옆에 있는 입력란입니다.

<a id="running-a-command"></a>

## 명령어 실행하기

1. 명령 입력줄을 클릭하고 `/`를 입력합니다. 모든 명령어가 이름과 짧은 설명과 함께 목록으로 나타납니다. 더 입력하면 목록이 좁혀집니다. 필터는 명령어의 이름, 제목, 설명을 살펴봅니다.
2. 마우스로, 또는 화살표 키와 **Enter**로 명령어를 고릅니다. 아무것도 필요 없는 명령어는 바로 실행됩니다. 인수를 받는 명령어는 `/name `가 입력란에 채워지므로 이어서 인수를 입력하면 됩니다.
![슬래시를 입력해 연 명령어 목록](../../images/command-list.png)

3. 인수를 입력하고 **Enter**를 누르거나 입력란 옆의 재생 버튼을 클릭하면 실행됩니다. 명령어가 시작되는 즉시 입력란은 비워집니다. 명령어가 아닌 텍스트는 그대로 남으므로 고칠 수 있습니다.

`/`로 시작하지 않는 텍스트는 명령어가 아니며 아무것도 실행되지 않습니다. 입력란 바깥을 클릭하거나 **Esc**를 눌러도 아무것도 실행되지 않으므로, 실수로 명령어를 실행할 일은 없습니다.

<a id="the-help"></a>

## 도움말

입력하는 동안에는 입력란 위에 작은 창이 열립니다. 이 창은 이야기 일부를 가리지만 아무것도 밀어내지 않으며, 입력란을 벗어나거나 명령어를 실행하면 닫힙니다. 창에는 다음 내용이 표시됩니다.

- 명령어가 하는 일,
- 지금까지 입력한 내용에 맞는 명령어의 형식([형식](#forms-of-a-command) 참고). 지금 입력 중인 인수는 강조되고 설명이 함께 나옵니다.
- 명령어가 반환하는 것,
- 명령어가 받는 것보다 많은 인수를 입력했거나 그 이름의 명령어가 없을 때의 안내.

![두 번째 인수를 입력하는 중인 /search-replace-lore-entries의 도움말](../../images/command-help.png)

아직 이름을 입력하는 중에는 명령어 목록이 도움말 역할을 합니다.

<a id="arguments"></a>

## 인수

인수는 공백으로 구분하며, 공백이 여러 개 이어져도 하나로 칩니다. 인수 *안에* 공백을 넣는 방법은 세 가지입니다.

| 입력하는 것 | 명령어가 받는 것 | 이유 |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | 인수 하나, `two words`       | `\ `(백슬래시, 공백)는 공백입니다         |
| `/search-parts "two words"`  | 인수 하나, `two words`       | 큰따옴표는 안에 있는 모든 것을 하나로 묶습니다 |
| `/search-parts say\ "hi"`    | 인수 하나, `say hi`          | 따옴표는 인수 중간에서 시작해도 됩니다 |

그 밖의 특수 문자는 다음과 같습니다.

| 입력하는 것 | 얻는 것 |
|-------------------------------|----------------------------|
| `\\`                          | 백슬래시                |
| `\"`                          | 큰따옴표. 바깥을 따옴표로 감싸든 안 감싸든 같습니다. `"say \"hi\""`는 `say "hi"`입니다 |
| `""`                          | 빈 인수          |

그 밖의 문자 앞에 있는 백슬래시는 그대로 남으므로, `C:\books\story`는 바뀌지 않고 전달됩니다. 따옴표를 열고 닫지 않으면 줄 끝까지의 모든 내용이 그 인수에 속합니다.

인수는 텍스트입니다. 숫자나 예/아니요, 또는 몇 가지 선택지 중 하나를 원하는 명령어는 텍스트를 직접 변환합니다. 텍스트가 맞지 않으면 명령어는 실행되지 않고 알림으로 알려 줍니다.

<a id="forms-of-a-command"></a>

## 명령어의 형식

한 명령어가 서로 다른 인수를 받을 수 있습니다. 아무것도 붙이지 않은 `/list-parts`와 인수 하나를 붙인 `/list-parts 2`는 같은 명령어의 두 가지 **형식**입니다. Marginalia는 입력한 인수의 개수와 생김새를 보고 형식을 고릅니다. 맞는 형식이 없으면 명령어가 이 인수를 받지 않는다는 알림이 뜨고, 도움말에는 그 명령어가 가진 형식이 표시됩니다.

<a id="the-result"></a>

## 결과

명령어가 무언가를 반환하면 명령 입력줄 위의 창에 표시됩니다. 창은 X 표시나 **Esc**로 닫을 수 있고, 그냥 하던 일을 계속해도 됩니다. 새로 무언가를 입력하거나 다른 명령어를 실행하면 사라집니다. 아무것도 반환하지 않는 명령어는 창을 띄우지 않습니다.

![명령 입력줄 위에 표시된 /take-backup의 결과](../../images/command-result.png)

명령어가 실패하거나 그런 명령어가 없으면 이유가 담긴 알림이 표시됩니다.

<a id="commands-that-take-time"></a>

## 시간이 걸리는 명령어

대부분의 명령어는 바로 응답합니다. 시간이 필요한 명령어는 움직이는 막대와 **중지** 버튼이 있는 창을 보여 줍니다. 이 창은 옆쪽에 자리 잡으며 페이지는 계속 사용할 수 있습니다. ⌄를 누르면 창이 [실행 패널](../books/story-editor.md#the-panel-of-the-runs)로 접힙니다. 이 패널에는 모든 페이지의 명령어가 모델이 쓰는 내용과 함께 나열됩니다. 막대 아래에는 명령어가 지금 하는 일을 알려 줄 수 있고, 더 작은 글씨로 그 단계의 세부 내용도 보여 줄 수 있습니다. **중지**는 명령어를 취소하며, 명령어는 곧바로 끝나야 합니다. `/generate-annotation`처럼 모델에게 요약이나 메모를 쓰게 하는 명령어가 이런 종류입니다.

이야기의 명령 입력줄에 입력한 `/next`, `/swipe`, `/regenerate`에는 이런 창이 없습니다. 둥근 버튼을 눌렀을 때처럼 새 파트가 이야기에 실시간으로 채워지고, 둥근 버튼으로 중지하며, 이야기는 일반적인 생성 때와 똑같이만 잠깁니다(로어, 다른 파트, 측면 탭에서는 계속 작업할 수 있습니다). 파트가 완성되면 명령어의 결과가 입력줄 위에 나타납니다. 그때까지 입력줄은 이 명령어들 중 두 번째 명령어를 받지 않으며(텍스트는 남아 있으므로 나중에 실행할 수 있습니다), 다른 명령어는 작동합니다.

![실행 중인 명령어의 창](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## 데이터를 변경하는 명령어

모든 명령어는 기존 데이터에 무엇을 하는지 알려 주며, 명령 입력줄은 목록과 도움말에서 이를 명령어 옆의 작은 라벨로 보여 줍니다.

- **파괴적**(빨간색) - 책을 다시 쓰는 검색·바꾸기 명령어처럼 기존 데이터를 변경하거나 삭제하는 명령어입니다. 라벨에 마우스를 올리면 설명을 볼 수 있습니다.
- **비파괴적**(녹색) - 데이터를 읽기만 하거나 새 데이터를 추가하기만 하는 명령어입니다. 예를 들어 `/take-backup`는 백업을 하나 추가할 뿐 다른 것은 바꾸지 않습니다.

이 라벨은 사용자를 위한 정보이며, 직접 실행할 때 명령어를 막지는 않습니다. [에이전트](../agents.md)는 이 라벨을 따릅니다. 해당 에이전트의 설정에 따라 파괴적 명령어를 아예 받지 못하거나, 먼저 물어봐야 하거나, 그냥 실행합니다. 스스로 확인을 요청하는 명령어는 아래에서 설명합니다.

<a id="commands-that-ask-first"></a>

## 먼저 물어보는 명령어

많은 것을 바꾸는 명령어는 실행 전에 물어볼 수 있습니다. 검색·바꾸기 명령어에는 미리 보기가 없으므로, 검색을 마친 뒤 몇 개의 항목에서 몇 건이 일치했는지, 무엇이 무엇으로 바뀌는지를 보여 줍니다. **예**를 눌러야만 책이 바뀌며, **아니요**를 누르면 모든 것이 그대로 남습니다. 질문은 답할 때까지 유지됩니다.

![/search-replace-parts의 질문](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Marginalia에 포함된 명령

| 명령                              | 기능                                                                       |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | 열려 있는 책의 이야기에서 찾아 바꾸며, 이야기 탭의 **찾기 및 바꾸기** 창과 같습니다. 옵션은 `true`/`false`이며 이 순서를 따릅니다. 생략한 옵션에는 해당 창의 기본값이 적용됩니다([regex](../regular-expressions.md) 아니요, 대소문자 구분 예, 요약 예, 모든 분기 아니요, 재검증 예). 옵션 하나를 지정하려면 그 앞의 옵션도 함께 지정해야 합니다. `maxHits`은 일치 항목이 그보다 많으면 바꾸기를 거부하며, `dryRun` `true`을 사용하면 아무것도 변경하지 않습니다. 결과에는 일치 항목 수와 그중 몇 개가 표시되므로, 에이전트는 바꾸기 전에 이렇게 확인합니다. 미리보기는 없습니다. 검색이 끝나면 찾은 수만큼의 일치 항목을 바꿀지 묻고, **예**를 선택해야만 책이 변경됩니다. 바꾸기는 중간에 멈출 수 없습니다. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | 열려 있는 책의 로어북 항목(이름, 본문, 메모)에 대해 같은 작업을 합니다. |
| `/take-backup`                       | 열려 있는 책을 백업합니다. 백업은 책의 **백업** 탭에 나타납니다. 열려 있는 책이 없으면 없다고 알려 줍니다. |
| `/get-book-info` | 열려 있는 책의 이름, 설정, 모델, 합계(파트, 단어, 토큰), 태그입니다. |
| `/list-parts [branch] [offset] [limit]` | 분기의 파트 목록입니다. 핸들, 위치, 크기, 스와이프, 요약 상태, 짧은 미리보기를 보여 줍니다. |
| `/get-part <part> [branch] [offset] [length] [field]` | 파트의 본문(또는 그 `instructions`, `scene`, `pov`, `present`, `reasoning`)을 조각으로 나누어 보여 주고, 무엇으로부터 만들어졌는지도 알려 줍니다. |
| `/list-swipes <part> [branch]` | 파트의 대안(스와이프)을 보여 주며, 각 대안을 표시하는 분기 번호도 함께 알려 줍니다. |
| `/list-branches [offset] [limit]` | 책의 분기에 번호를 매겨 나열하고, 각 분기가 다른 분기와 어디에서 갈라지는지 보여 줍니다. |
| `/get-part-metrics <part> [branch]` | 파트의 토큰, 소요 시간, 모델, 프로토콜입니다. |
| `/show-prompt <part> [branch] [offset] [length]` | 생성된 파트를 만드는 데 쓰인 프롬프트를 저장된 그대로 보여 줍니다. |
| `/search-parts <query> [limit]` | 모든 분기의 파트를 전문 검색하고 발췌문을 보여 줍니다. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | 이름이나 단어가 얼마나 자주, 어디에 나오는지 알려 줍니다(기본값: regex 미사용, 대소문자 구분 안 함, 파트만, 활성 분기). |
| `/compare-parts <a> <b> [branchA] [branchB]` | 두 파트에서 서로 다른 문장을 보여 줍니다. `b` 형태의 `0`은 파트 `a`를 모델이 처음 생성한 텍스트와 비교합니다. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | 텍스트의 토큰(책 모델의 토크나이저 기준), 단어, 글자 수를 셉니다. 텍스트가 파트의 핸들이면 해당 파트를 셉니다. |
| `/list-summaries [branch]` | 분기의 요약, 각 요약이 다루는 파트, 아직 유효한지 여부를 보여 줍니다. |
| `/get-summary <part> [branch]` | 파트의 요약입니다. |
| `/check-summaries [branch]` | 오래된 요약과, 그 요약을 오래된 상태로 만든 수정된 파트를 보여 줍니다. |
| `/get-template-variables <scope> [part] [branch]` | 책(`global`) 또는 파트(`part`)의 템플릿 변수입니다. |
| `/list-lorebooks` | 열려 있는 책의 로어북(루트와 그 하위 로어북)을 번호, 항목 수, 태그, 하위 로어북과 함께 보여 줍니다. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | 로어북의 항목을 설정 및 미리보기와 함께 보여 줍니다. 필터를 지정하면 이름이나 태그에 그 값이 들어 있는 항목만 남깁니다. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | 항목 하나를 보여 줍니다. 설정, 키, 활성화(재귀, 컨텍스트, 파트 범위, 조건), 태그, 메모, 콘텐츠 등급, 섹션(이름, 등급, 길이), 조각으로 나눈 본문이 포함됩니다. |
| `/search-lore <query> [regex] [limit]` | 책의 모든 로어북에서 이름, 본문, 메모에 검색어가 들어 있는 항목을 발췌문과 함께 보여 줍니다. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | 어떤 텍스트에 대해, 또는 어떤 파트를 만든 것과 같은 턴에 대해 생성 시 어떤 항목이 쓰일지와 그 이유를 알려 줍니다(필터 없음, 필터 발견 - 본문에서, 또는 로어북에 [스캔 깊이](../lorebooks/entries.md#entries-brought-in-by-other-entries)가 있으면 다른 항목의 내용에서 - 혹은 꺼져 있거나, 책의 태그에 따라 결정되거나, 필터가 본문에 없어 사용되지 않음). 로어 본문과 토큰 수도 함께 보여 줍니다. 텍스트 자리에는 파트의 핸들을 넣을 수 있습니다. |
| `/list-annotations [status [part [offset [limit]]]]` | 책 또는 파트의 [주석](../books/annotations.md)입니다. `status`에서 `resolved`, `dismissed`, `orphaned`, `all` 중 하나를 지정하지 않으면 열려 있는 주석을 보여 줍니다. |
| `/get-annotation <annotation>` | 주석 하나의 전체 내용을 해당 구절 주변의 본문과 함께 보여 줍니다. |
| `/get-book-statistics [range] [side]` | 열려 있는 책에서 날짜별로 한 작업(토큰, 단어, 파트, 수정, 시간, 크기)을 보여 줍니다. [집필 통계](../books/statistics.md#commands)를 참고하세요. |
| `/get-statistics [range] [by] [side]` | 내 모든 책에 대해 날짜별 또는 책별로 같은 내용을 보여 줍니다. 책이 열려 있지 않아도 됩니다. |

<a id="reading-the-story"></a>

### 이야기 읽기

위의 명령 중 책을 읽는 명령(`/get-book-info`부터 `/get-template-variables`까지)은 아무것도 변경하지 않으며 JSON 텍스트로 답하므로,
에이전트도 사용할 수 있습니다. 결과의 모든 행에는 **`handle`**이 있습니다. 이는 파트(또는 로어북, 항목)의 식별자이며,
파트를 추가, 이동, 삭제해도 바뀌지 않습니다. 파트는 핸들로 지정하거나 분기에서의 **위치**로 지정하며, 이야기의
첫 파트는 `1`입니다. 분기는 그 안의 아무 파트의 핸들로 지정하거나 `/list-branches`에서 확인한 **번호**로 지정합니다(번호는
분기 끝이 생성된 순서를 따르므로 분기를 추가하거나 삭제하면 바뀝니다). 위치와 번호는 입력하기 쉽고,
핸들은 에이전트가 사용해야 하는 방식이며, 이야기를 변경하는 명령은 핸들만 받습니다. 분기를 지정하지 않으면 명령은
활성 분기에 적용됩니다. 목록은 `offset`와 `limit`로 페이지를 나누고, 긴 텍스트는 조각으로 잘리며(`offset`, `length`) 결과에
전체 길이가 표시됩니다. 다른 명령과 마찬가지로 옵션은 위치로 구분되므로, 하나를 지정하려면 그 앞의 옵션도 함께 지정해야 합니다.

로어북을 읽는 명령(`/list-lorebooks`부터 `/preview-lore-activation`까지)도 같은 방식으로 동작하며, 열려 있는 책의
로어북, 즉 루트 로어북과 그 하위 로어북에만 접근합니다. 로어북은 **핸들** 또는 `/list-lorebooks`에서 확인한 **번호**로 지정하고(루트는 `1`), 항목은
**핸들** 또는 **로어북 안에서의 번호**로 지정합니다. 이 번호는 로어북의 순서를 따르며(첫 항목은 `1`), 항목이나 하위 로어북을
추가하거나 제거하면 바뀝니다. 로어북을 지정하지 않으면 루트 로어북을 사용합니다.
<a id="changing-the-story-and-the-lore"></a>

### 이야기와 설정 바꾸기

다음 명령은 열려 있는 책(또는 에이전트의 작업 사본. 에이전트의 변경 내용은 여기에 반영됩니다)을 바꿉니다. 파트, 로어북, 항목은 언제나 **핸들**로 지정하며, 위치나 번호로는 지정하지 않습니다. 위치와 번호는 무언가를 추가하거나 삭제하면 바뀌기 때문에, 읽을 때는 맞았던 위치가 쓸 때는 다른 파트를 가리킬 수 있습니다. 옵션은 이전과 마찬가지로 순서에 따라 지정합니다. 텍스트나 데이터를 제거하는 명령은 `DESTRUCTIVE`이며 실행 전에 확인을 요청합니다(에이전트에는 대신 파괴적 작업 모드가 적용됩니다). 추가하거나 변경하는 명령은 그렇지 않습니다. 이야기를 편집하면 요약이 오래된 상태가 될 수 있습니다(요약에는 그 요약이 설명하는 이야기의 해시가 담겨 있습니다). 이 경우 응답에 해당 요약이 나열되고 어떻게 해야 하는지 안내됩니다. 요약이 여전히 맞다면 `/revalidate-summaries`, 그렇지 않다면 `/regenerate-summary` 명령을 사용하세요.

| 명령 | 하는 일 |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | 파트의 텍스트에서 `old` 부분을 `new` 내용으로 바꿉니다. `old` 값은 정확히 한 번만 발견되어야 합니다. 그렇지 않으면 아무것도 바뀌지 않으며, 몇 번 발견되었는지 오류 메시지에 표시됩니다. `field` 옵션을 쓰면 대신 턴의 `instructions`, `scene`, `pov` 또는 `present` 글자를 편집합니다. |
| `/replace-part-text <part> <text> [field]` | 파트의 전체 텍스트를 바꿉니다. 먼저 확인을 요청합니다. |
| `/append-to-part <part> <text> [separator]` | 파트 끝에 텍스트를 추가합니다. `separator` 옵션으로 달리 지정하지 않으면 빈 줄 하나를 두고 추가합니다. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | 파트를 만들 때 사용한 내용을 바꿉니다. 이 내용은 파트를 새로 생성할 때 다시 사용됩니다. 빈 텍스트를 지정하면 해당 필드가 지워지고, 지정하지 않은 필드는 그대로 유지됩니다. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | 활성 분기의 마지막 파트 뒤, 또는 `parent` 뒤에 새 파트를 씁니다(새 분기). 이 파트가 활성 분기의 끝이 됩니다. |
| `/insert-part <text> <part> [before]` | 이야기에서 `part` 바로 뒤에 새 파트를 삽입합니다(`before` 값이 `true`이면 바로 앞에 삽입합니다). 그 위치 뒤에 있던 모든 내용은 모든 분기를 포함해 이제 새 파트 뒤에 이어집니다. 삭제되거나 다시 만들어지는 것은 없으므로, 다른 파트는 요약과 데이터를 유지한 채 한 칸씩 뒤로 밀립니다. 그 위치를 다루던 요약은 오래된 상태가 됩니다(어떤 요약인지는 응답에 표시됩니다). 분기 끝에서는 `/create-part` 명령과 같습니다. |
| `/branch-part <part>` | 파트(와 그 요약)를 옆에 복사합니다. 복사본은 새 분기를 시작하는 새 스와이프이며, 활성 분기의 끝이 됩니다. |
| `/delete-part <part>` | 파트와 그 요약을 삭제합니다. 뒤에 이어지던 파트는 남습니다. 먼저 확인을 요청합니다. |
| `/switch-branch <part>` | 해당 파트를 지나는 분기를 활성 분기로 만듭니다. |
| `/set-summary <part> <text>` | 파트에 있는 요약의 텍스트를 바꿉니다. |
| `/remove-summary <part> [unwind]` | 파트의 요약을 제거합니다(`unwind` 옵션은 메타 요약이 대체했던 요약을 되살립니다). 먼저 확인을 요청합니다. |
| `/revalidate-summaries [part]` | 오래된 상태의 요약이 여전히 이야기를 올바르게 설명한다고 표시합니다(활성 분기 전체, 또는 해당 파트의 요약만). 직접 확인한 경우에만 사용하세요. |
| `/regenerate-summary <part>` | 모델이 파트의 요약을 다시 만들게 합니다. 느리고 토큰이 소모됩니다. |
| `/create-meta-summary <from> <to>` | 모델이 `from` 파트(가장 최신)부터 `to` 파트까지 거슬러 올라가며 요약들을 하나로 합치게 합니다. 느리고 토큰이 소모됩니다. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | **New turn** 버튼처럼 모델이 다음 파트를 쓰게 합니다. 느리고 토큰이 소모됩니다. 한 책에서는 한 번에 하나의 생성만 실행되며, 나머지는 대기합니다. `profile` 옵션은 에이전트의 모델 프로필 중 하나를 지정합니다. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | 모델이 분기 마지막 파트의 다른 버전을 쓰게 합니다. 지정하지 않은 값은 해당 파트에서 가져옵니다. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | 모델이 분기의 마지막 파트를 다시 써서 텍스트를 교체하게 합니다. 먼저 확인을 요청합니다. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | 모델이 사용자의 지시에 따라 원하는 파트를 다시 쓰고([파트 다시 쓰기](../books/story-editor.md#redrafting-a-part) 참고) 텍스트를 교체하게 합니다. `prompt` 값은 책의 다시 쓰기 프롬프트 대신 사용할 프롬프트, `profile` 값은 에이전트의 모델 프로필이며, `apply` `false` 옵션은 텍스트를 반환하기만 합니다. `DESTRUCTIVE`; 먼저 확인을 요청합니다. 느리고 토큰이 소모됩니다. |
| `/impersonate [instructions] [outline] [prompt]` | 모델이 사용자를 대신해 다음 턴의 지시문 초안을 작성하고([지시문 초안 작성](../books/story-editor.md#drafting-the-instructions) 참고) 텍스트를 반환하게 합니다. 아무것도 바뀌지 않습니다. `instructions` 값은 파트에서 다룰 내용이고(비워 두면 이야기가 흘러가는 대로 이어 갑니다), `outline` 값은 모델에게 알려 줄 이야기의 계획이며, `prompt` 값은 책의 대리 작성(impersonate) 프롬프트 대신 사용할 프롬프트입니다. 명령 표시줄에서 사용자가 직접 쓸 때만 사용할 수 있으며, [에이전트](../agents.md)에게는 제공되지 않습니다. 느리고 토큰이 소모됩니다. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | 책의 설명 관련 설정을 바꿉니다. 지정한 값만 바뀝니다. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | 책의 프롬프트 템플릿을 교체합니다. 각 템플릿은 먼저 검사됩니다. `DESTRUCTIVE`: 잘못된 템플릿은 이후의 모든 생성을 망칩니다. |
| `/set-book-tags [add] [remove]` | 책의 태그를 추가하고 제거합니다(쉼표로 구분). |
| `/set-book-history-limit [maxVersions]` | 책의 [기록](../books/version-history.md#how-many-versions-are-kept)에 파트의 버전을 몇 개까지 보관할지 설정합니다(`0` 값은 앞으로 하나도 보관하지 않습니다). 숫자를 지정하지 않으면 책에는 제한이 없습니다. 폴더, 사용자, 관리자의 제한은 그대로 적용됩니다. 어떤 버전도 삭제하지 않습니다. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | 로어북에 항목을 추가합니다(지정하지 않으면 루트. 로어북이 없는 책에는 책과 같은 이름의 로어북이 만들어집니다). `keys` 값은 쉼표로 구분한 키워드 목록이고, `filteringMode` 값은 `KEYWORDS_OR`(기본값), `KEYWORDS_AND`, `TEXT` 또는 `REGEX`입니다. 템플릿이나 정규 표현식에 문제가 있어도 저장되며, 문제가 보고됩니다. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | 지정한 필드를 바꿉니다. |
| `/delete-lore-entry <entry>` | 항목을 삭제합니다. 먼저 확인을 요청합니다. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | 항목의 [섹션](../lorebooks/entries.md#sections) 텍스트(와 등급)를 설정합니다. 해당 이름의 섹션이 없으면 새 섹션을 만듭니다(1부터 센 `position` 위치에, 지정하지 않으면 끝에). |
| `/rename-lore-section <entry> <section> <name>` | 섹션 이름을 바꿉니다. |
| `/delete-lore-section <entry> <section>` | 섹션을 삭제합니다. 먼저 확인을 요청합니다. |
| `/move-lore-entry <entry> <lorebook>` | 항목을 책의 다른 로어북으로 옮깁니다. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | 항목의 태그와 제외 태그를 바꿉니다(쉼표로 구분). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | 항목이 사용되는 조건을 바꿉니다. `preventRecursion`, `recursionOnly`, `activationSummaries`(`true` / `false`), `activationParts` 값과 함께 쓰는 `activationContext`(`INSTRUCTIONS` 또는 `INCLUDE_PARTS`), 파트 범위 `fromMessage` / `toMessage`(0은 제한을 없앱니다), `condition` 템플릿(빈 텍스트를 지정하면 제거됩니다)을 지정할 수 있습니다. 빈 텍스트로 지정한 값은 그대로 유지됩니다(`condition` 제외). |
| `/create-lorebook <name> [parent]` | `parent`의 하위 북이 되는 로어북을 만듭니다(지정하지 않으면 루트. 로어북이 없는 책에는 먼저 하나가 만들어집니다). |
| `/set-lorebook <lorebook> [name] [enabled]` | 로어북의 이름을 바꾸거나 켜고 끕니다. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | 로어북이 어떤 로어북을 포함할지 바꿉니다. 로어북은 자기 자신을 포함할 수 없습니다. [에이전트](../agents.md)의 경우, `/add-subbook` 명령으로 이전에 삭제했거나 상위 로어북에서 빼낸 로어북을 항목과 함께 되살릴 수도 있습니다(당시의 핸들로 지정합니다). |
| `/delete-lorebook <lorebook>` | 로어북을 그 항목과 함께 삭제합니다(루트는 제외). 먼저 확인을 요청합니다. |
| `/copy-lore-entry <entry> [lorebook] [name]` | 항목의 필드, 태그, 확장 기능 데이터를 포함한 복사본을 `lorebook` 위치에(지정하지 않으면 원래 항목의 로어북) `name` 이름으로(지정하지 않으면 같은 이름) 만듭니다. |
| `/merge-lore-entries <entry> <from> [payload]` | `from` 항목을 `entry` 항목에 병합하고 `from` 항목을 삭제합니다. `entry` 항목은 이름과 설정을 유지하고 두 항목의 키와 태그를 모두 가지며, 텍스트는 `payload` 값이 됩니다(지정하지 않으면 두 텍스트를 차례로 이어 붙입니다). 섹션은 이름을 기준으로 병합됩니다. `entry` 항목에 없는 `from` 항목의 섹션은 추가되고, 둘 다 가진 섹션의 텍스트는 이어 붙입니다(*Unnamed* 섹션의 경우에는 `payload` 값을 사용합니다). 먼저 확인을 요청합니다. |
| `/copy-lorebook <lorebook> [name] [parent]` | `lorebook`의 모든 항목을 복사한 새 로어북을 `parent`의 하위 북으로 만듭니다(지정하지 않으면 루트). 원본의 하위 북은 복사되지 않고 복사본의 하위 북이 됩니다. |
| `/merge-lorebooks <lorebook> <from>` | `from`의 모든 항목과 하위 북을 `lorebook` 로어북으로 옮기고 `from` 로어북을 삭제합니다(루트는 제외). 항목은 그대로 유지됩니다. 중복 항목은 `/merge-lore-entries` 명령으로 병합하세요. 먼저 확인을 요청합니다. |
<a id="annotations"></a>

### 주석

[주석](../books/annotations.md)을 읽는 명령(`/list-annotations`, `/get-annotation`)은 다른 읽기 명령처럼 JSON으로 응답합니다.
주석은 **핸들**로 지정하고, 무언가를 바꾸는 명령에서는 파트를 핸들로 지정합니다. 이 명령들은 노트만 바꾸고
스토리는 절대 바꾸지 않으므로, 삭제할 때만 먼저 확인을 요청합니다. 에이전트는 이 명령을 모두 사용할 수 있으며, 에이전트가 남긴 노트는 [결과를 검토할](../books/annotations.md#annotations-and-agents) 때 책에 반영됩니다.

| 명령 | 하는 일 |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | 파트에 노트를 추가합니다. `quote`은 파트에서 그대로 복사한 구절의 단어들입니다. 노트는 그 구절에 붙고, 본문을 편집해도 구절을 따라갑니다. 인용문이 없거나 인용문이 본문에 없으면 노트는 파트 전체에 대한 것이 됩니다(응답에 그렇게 표시됩니다). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | 노트 내용, 유형, 또는 모델에 노트를 전달할지 여부를 바꿉니다. 빈 텍스트나 빈 유형은 기존 값을 그대로 둡니다. |
| `/resolve-annotation <annotation> [status]` | 상태를 설정합니다: `resolved`(기본값), `dismissed` 또는 `open`. |
| `/reattach-annotation <annotation> [quote]` | 인용문이 해당 파트에서 찾아내는 구절로 노트를 옮깁니다. 인용문이 없으면 노트는 파트 전체에 대한 것이 됩니다. |
| `/delete-annotation <annotation>` | 노트를 삭제합니다(휴지통에서 복원할 수 있습니다). 먼저 확인을 요청합니다. |
| `/scan-phrases [from to]` | 활성 브랜치의 파트에서 책의 [문구 감시 목록](../books/annotations.md)을 검사하고, 새로 발견되는 항목마다 노트를 추가합니다(모델을 사용하지 않음). 인수가 없으면 브랜치 전체를, 파트 두 개를 지정하면 한 파트에서 다른 파트까지를 검사합니다. 만든 노트의 개수를 응답합니다. |
| `/generate-annotation <part> [profile]` | 모델이 [AI로 주석 달기](../books/annotations.md#letting-a-model-annotate)처럼 파트를 검토하고, 찾아낸 모든 것을 노트로 추가합니다(출처 *AI*. 본문에 없는 인용문은 파트 전체에 대한 노트가 됩니다). 아무것도 확인하지 않습니다. 바뀌는 것은 노트뿐이며, 노트는 해결 처리하거나 편집하거나 삭제할 수 있습니다. 책의 모델로 검토합니다. *에이전트의 모델로 책 쓰기*가 켜져 있으면 에이전트는 자신의 모델을 사용합니다(Lore Generator 명령과 마찬가지입니다). `profile`은 에이전트의 모델 프로필입니다. 단독으로 실행되고, 시간이 걸리며, 토큰 비용이 듭니다. |

<a id="the-planner"></a>

### 플래너

책의 [플래너](../books/story-editor.md#the-planner-tab)를 다루는 명령입니다. 장면은 목록의 **번호**로 지정합니다(1부터 시작하며, `/get-planned-scenes`로
확인할 수 있습니다). 장면을 옮기거나 삭제하면 번호가 바뀌므로, 바꾼 뒤에는 목록을 다시 읽으세요. 이 명령들은 플래너만 바꾸고 스토리는 절대 바꾸지 않습니다. 장면을 추가하고,
옮기고, 완료로 표시할 때는 확인을 요청하지 않습니다. 장면의 텍스트를 바꾸거나 장면을 삭제하는 것은 파괴적인 작업입니다([에이전트](../agents.md)에게는 다른
파괴적인 명령과 마찬가지로 확인을 요청합니다).

| 명령 | 하는 일 |
|---------|--------------|
| `/get-planned-scenes` | 장면의 번호, 제목, 장면 배경, 시점 인물, 등장인물, 지시 사항, 완료 여부를 보여 줍니다. |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 목록 끝에 장면을 추가합니다. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 지정한 제목과 세부 사항을 바꿉니다. 지정하지 않은 항목은 그대로 두고, 빈 텍스트는 해당 항목을 지웁니다. |
| `/set-planned-scene-done <scene> [done]` | 장면을 작성 완료(`done`의 기본값은 `true`) 또는 미작성으로 표시합니다. |
| `/move-planned-scene <scene> <to>` | 장면을 `to` 위치로 옮깁니다(1이 첫 번째이고, 값이 너무 크면 마지막 위치가 됩니다). |
| `/delete-planned-scene <scene>` | 장면을 삭제합니다. |

모델에게 쓰기나 검토를 시키는 명령은 시간이 걸립니다. `/generate-annotation`와 두 가지 요약 명령은 **중지** 창을 표시하고,
`/next`, `/swipe`, `/regenerate`은 스토리에 스트리밍으로 출력합니다([시간이 걸리는 명령](#commands-that-take-time) 참고).

<a id="commands-that-come-with-extensions"></a>

## 확장 기능에 포함된 명령

확장 기능이 로드되어 있는 동안 목록에서 볼 수 있습니다. 각 명령은 해당 확장 기능의 문서에 설명되어 있습니다.

| 명령 | 확장 기능 | 하는 일 |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | 저장한 생성 프롬프트 목록 또는 그중 하나의 텍스트입니다. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | 로어북의 로어를 바탕으로 로어 항목의 텍스트를 생성하고, 압축한 다음(`compact`가 `false`이 아닌 경우) 반환합니다. 아무것도 저장하지 않습니다. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | 생성한 텍스트를 밀도 높은 로어 항목 텍스트로 압축해 반환합니다. 아무것도 저장하지 않습니다. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | 지어낸 이름의 분류 목록과, 그중 한 분류의 이름들입니다. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | 실제 이름의 목록들과, 그중 한 목록에서 고른 이름들입니다. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | 실제 장소의 유형, 이름·유형·국가별 검색, 특정 지점 주변의 장소, 두 장소 사이의 거리입니다. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | 아웃라인의 아크와 챕터입니다. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | 아크를 추가, 변경, 이동, 삭제합니다(`<arc>`은 아크 번호입니다). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | 아크의 챕터에 대해 같은 작업을 합니다. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Arcs 탭의 생성기입니다. 결과를 반환하며, `save`를 지정한 경우에만 아웃라인에 추가합니다. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | 책의 등장인물 목록과, 노트 및 관계를 포함한 한 인물의 정보입니다. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | 인물을 추가, 변경, 삭제합니다. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | 인물 사이의 관계를 다룹니다. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | 책 노트의 페이지 목록(어시스턴트에게 숨긴 페이지는 제외), 본문과 링크를 포함한 한 페이지, 그리고 검색입니다. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | 페이지를 추가, 내용 덧붙이기, 변경, 편집, 삭제합니다. `note-text`은 {%{`{{command::note-text::Title}}`}%} 매크로를 위해 만들어졌습니다. |

Lore Generator, Name generator, Name provider, Place provider의 명령은 읽기만 합니다. 생성 명령은 텍스트를 반환할 뿐이며,
그것을 항목에 넣는 일은 사용자나 명령을 호출한 에이전트의 몫입니다. Arc Outline과 Character Tracker의 명령은
열려 있는 책의 아웃라인과 등장인물도 바꿉니다. 이 중 `delete` 명령만 파괴적입니다. Story Notes도
열려 있는 책의 페이지를 바꿉니다. 여기서는 `update-note`과 `edit-note`도 기존 텍스트를 대체하므로 파괴적인 작업입니다.

<a id="limits"></a>

## 제한 사항

- 명령줄은 데스크톱 레이아웃의 스토리 탭에 있습니다. [휴대전화 화면](../phone.md)에는 아직 없습니다.
- 명령은 사용자 본인의 자격으로, 사용자의 세션에서 실행되며, 열어 둔 책을 대상으로 작동합니다.
