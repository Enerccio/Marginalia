---
label: 명령
order: 945
icon: terminal
---

# 명령

명령은 메뉴를 하나하나 클릭하는 대신 직접 입력해서 실행하는 작은 동작입니다. 이야기나 로어북에서 무언가를 찾거나, 찾아 바꾸기를 하거나, 백업을 만드는 일이 여기에 해당합니다. [확장 기능](../extensions/index.md)은 자체 명령을 추가합니다. 예를 들어 로어 항목을 생성하거나 이름을 지어 내는 명령이 있습니다. [에이전트](../agents.md)가 사용하는 것도 같은 명령입니다. 그래서 명령 하나는 분명한 한 가지 일만 하고, 그 일이 무엇인지 스스로 알려 줍니다. 입력하면서 그 내용을 읽을 수 있습니다.

**명령줄**은 [이야기 편집기](../books/story-editor.md)에서 이야기 아래쪽 메뉴 옆에 있는 입력란입니다.

<a id="running-a-command"></a>

## 명령 실행하기

1. 명령줄을 클릭하고 `/`를 입력합니다. 목록에 모든 명령이 이름과 짧은 설명과 함께 나타납니다. 더 입력하면 목록이 좁혀집니다. 필터는 명령의 이름, 제목, 설명을 살펴봅니다.
2. 마우스로 명령을 고르거나, 화살표 키와 **Enter**로 고릅니다. 아무것도 필요 없는 명령은 바로 실행됩니다. 인수를 받는 명령은 입력란에 `/name `가 적히고, 이어서 인수를 입력하면 됩니다.
![슬래시를 입력하면 열리는 명령 목록](../../images/command-list.png)

3. 인수를 입력한 뒤 **Enter**를 누르거나 입력란 옆의 재생 버튼을 클릭하면 실행됩니다. 명령이 시작되는 즉시 입력란은 비워집니다. 명령이 아닌 텍스트는 그대로 남아 있으므로 고칠 수 있습니다.

`/`로 시작하지 않는 텍스트는 명령이 아니며, 아무것도 실행되지 않습니다. 입력란 밖을 클릭하거나 **Esc**를 눌러도 아무것도 실행되지 않으므로, 실수로 명령을 시작할 일은 없습니다.

<a id="the-help"></a>

## 도움말

입력하는 동안 입력란 위에 작은 창이 열립니다. 이 창은 이야기의 일부를 가리지만 아무것도 밀어내지 않으며, 입력란을 벗어나거나 명령을 실행하면 닫힙니다. 창에는 다음 내용이 표시됩니다.

- 명령이 하는 일,
- 지금까지 입력한 내용에 맞는 명령의 형태([형태](#forms-of-a-command) 참조). 지금 입력 중인 인수가 강조 표시되고 그 설명이 함께 나타납니다.
- 명령이 반환하는 것,
- 명령이 받는 것보다 인수를 많이 입력했거나, 그런 이름의 명령이 없을 때 나타나는 안내.

![두 번째 인수를 입력하는 동안의 /search-replace-lore-entries 도움말](../../images/command-help.png)

아직 이름을 입력하는 중이라면 명령 목록이 곧 도움말입니다.

<a id="arguments"></a>

## 인수

인수는 공백으로 구분하며, 공백이 여러 개 이어져도 하나로 취급합니다. 인수 *안에* 공백을 넣는 방법은 세 가지입니다.

| 입력 | 명령이 받는 것 | 이유 |
|------|----------------|------|
| `/search-parts two\ words`   | 인수 하나, `two words`       | `\ `(백슬래시와 공백)는 공백을 뜻합니다 |
| `/search-parts "two words"`  | 인수 하나, `two words`       | 큰따옴표는 안의 내용을 하나로 묶어 줍니다 |
| `/search-parts say\ "hi"`    | 인수 하나, `say hi`          | 따옴표는 인수 중간에서 시작할 수도 있습니다 |

그 밖의 특수 문자는 다음과 같습니다.

| 입력 | 결과 |
|------|------|
| `\\`                          | 백슬래시                |
| `\"`                          | 큰따옴표. 따옴표로 감싸도 되고 감싸지 않아도 됩니다: `"say \"hi\""`은 `say "hi"`입니다 |
| `""`                          | 빈 인수          |

다른 문자 앞에 있는 백슬래시는 그대로 남으므로 `C:\books\story`는 바뀌지 않고 전달됩니다. 따옴표를 열고 닫지 않으면 줄 끝까지의 모든 내용이 그 인수에 속합니다.

인수는 텍스트입니다. 숫자, 예/아니요, 또는 몇 가지 선택지 중 하나를 요구하는 명령은 텍스트를 스스로 변환합니다. 텍스트가 맞지 않으면 명령은 실행되지 않고 알림으로 알려 줍니다.

<a id="forms-of-a-command"></a>

## 명령의 형태

하나의 명령이 서로 다른 인수를 받을 수 있습니다. 인수 없이 쓰는 `/list-parts`과 인수 하나를 쓰는 `/list-parts 2`은 같은 명령의 두 가지 **형태**입니다. Marginalia는 입력한 인수의 개수와 모양을 보고 형태를 고릅니다. 맞는 형태가 없으면 이 명령은 이런 인수를 받지 않는다는 알림이 나타나고, 도움말에는 그 명령이 가진 형태가 표시됩니다.

<a id="the-result"></a>

## 결과

명령이 무언가를 반환하면 명령줄 위의 창에 표시됩니다. 닫기 표시(×)나 **Esc**로 닫을 수 있고, 그냥 계속 작업해도 됩니다. 새로 입력하거나 다른 명령을 실행하면 창은 사라집니다. 아무것도 반환하지 않는 명령은 창을 표시하지 않습니다.

![명령줄 위에 표시된 /take-backup의 결과](../../images/command-result.png)

명령이 실패하거나 그런 명령이 없으면 이유가 담긴 알림이 나타납니다.

<a id="commands-that-take-time"></a>

## 시간이 걸리는 명령

대부분의 명령은 즉시 응답합니다. 시간이 필요한 명령은 움직이는 막대와 **중지** 버튼이 있는 창을 표시합니다. 이 창은 한쪽에 놓이며 페이지는 계속 사용할 수 있습니다. 창의 ⌄를 누르면 [실행 패널](../books/story-editor.md#the-panel-of-the-runs)로 접히고, 거기에는 모델이 쓰는 내용과 함께 이 명령이 모든 페이지에 걸쳐 표시됩니다. 막대 아래에는 명령이 지금 하고 있는 일이, 더 작은 글자로는 그 단계의 세부 내용이 나올 수 있습니다. **중지**를 누르면 명령이 취소되며, 즉시 반환되어야 합니다. 모델이 요약이나 메모를 쓰게 하는 명령, 예를 들어 `/generate-annotation` 같은 것이 이런 종류입니다.

이야기의 명령줄에 입력한 `/next`, `/swipe`, `/regenerate`에는 이런 창이 없습니다. 둥근 버튼을 눌렀을 때처럼 새 부분이 이야기에 스트리밍되고, 둥근 버튼을 누르면 중단되며, 이야기는 다른 생성 때와 마찬가지로만 잠깁니다(로어, 다른 부분, 옆 탭에서는 계속 작업할 수 있습니다). 명령의 결과는 부분이 완성되면 명령줄 위에 나타납니다. 그때까지는 이런 종류의 명령을 하나 더 실행하려 해도 거부됩니다(텍스트는 남아 있으므로 나중에 실행할 수 있습니다). 다른 명령은 정상적으로 동작합니다.

![실행 중인 명령의 창](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## 데이터를 바꾸는 명령

모든 명령은 이미 존재하는 데이터에 무엇을 하는지 밝히며, 명령줄은 목록과 도움말에서 명령 옆에 작은 라벨로 이를 표시합니다.

- **파괴적**(빨강) - 책을 다시 쓰는 찾아 바꾸기 명령처럼, 이미 존재하는 데이터를 바꾸거나 삭제하는 명령입니다. 라벨에 마우스를 올리면 설명이 나타납니다.
- **비파괴적**(초록) - 데이터를 읽기만 하거나 새 데이터를 추가하기만 하는 명령입니다. 백업을 추가할 뿐 다른 것은 바꾸지 않는 `/take-backup`가 그 예입니다.

이 라벨은 사용자를 위한 정보이며, 실행할 때 명령을 막지는 않습니다. [에이전트](../agents.md)는 이 라벨을 따릅니다. 해당 에이전트의 설정에 따라 파괴적인 명령을 아예 받지 못하거나, 먼저 사용자에게 물어야 하거나, 그냥 실행합니다. 스스로 확인을 요청하는 명령은 아래에서 설명합니다.

<a id="commands-that-ask-first"></a>

## 먼저 묻는 명령

많은 것을 바꾸는 명령은 실행하기 전에 물어볼 수 있습니다. 찾아 바꾸기 명령에는 미리 보기가 없으므로, 검색을 마친 뒤 몇 개의 항목에서 몇 건이 일치했는지, 무엇이 무엇으로 바뀌는지를 보여 줍니다. **예**를 눌러야만 책이 바뀌며, **아니요**를 누르면 모든 것이 그대로 유지됩니다. 질문은 답할 때까지 남아 있습니다.

![/search-replace-parts의 질문](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Marginalia에 기본으로 들어 있는 명령

| 명령                                 | 기능                                                                               |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | 열려 있는 책의 이야기에서 찾기 및 바꾸기를 합니다. 이야기 탭의 **찾기 및 바꾸기** 창과 같습니다. 옵션은 `true`/`false` 순서이며, 생략한 옵션에는 그 창의 기본값이 적용됩니다([정규식](../regular-expressions.md) 아니요, 대소문자 구분 예, 요약 포함 예, 모든 분기 아니요, 다시 검증 예). 옵션 하나를 지정하려면 그 앞의 옵션도 모두 지정해야 합니다. `maxHits`은 그보다 많은 일치 항목을 찾은 바꾸기를 거부하며, `dryRun` `true`를 지정하면 아무것도 바뀌지 않습니다. 대신 일치 항목의 수를 세어 몇 개를 보여 주는데, 에이전트는 바꾸기 전에 이렇게 살펴봅니다. 미리 보기는 없습니다. 검색 후에 찾은 일치 항목의 수만큼 바꿀지 묻는 질문이 나오며, **예**를 선택해야만 책이 바뀝니다. 바꾸기는 중간에 멈출 수 없습니다. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | 열려 있는 책의 로어북 항목(이름, 본문, 코멘트)에 대해 같은 일을 합니다. |
| `/take-backup`                       | 열려 있는 책의 백업을 만듭니다. 백업은 책의 **백업** 탭에 나타납니다. 열려 있는 책이 없으면 열린 책이 없다고 알려 줍니다. |
| `/get-book-info` | 열려 있는 책의 이름, 설정, 모델, 합계(파트, 단어, 토큰), 태그를 보여 줍니다. |
| `/list-parts [branch] [offset] [limit]` | 분기의 파트들을 보여 줍니다: 핸들, 위치, 크기, 스와이프, 요약 상태, 짧은 미리 보기. |
| `/get-part <part> [branch] [offset] [length] [field]` | 파트의 텍스트(또는 `instructions`, `scene`, `pov`, `present`, `reasoning`)를 조각으로 나누어 보여 주고, 그 파트가 무엇으로 만들어졌는지도 알려 줍니다. |
| `/list-swipes <part> [branch]` | 파트의 대안(스와이프)과 각각을 보여 주는 분기 번호를 보여 줍니다. |
| `/list-branches [offset] [limit]` | 책의 분기를 번호와 함께 보여 주며, 각 분기가 다른 분기들에서 어디서 갈라지는지 알려 줍니다. |
| `/get-part-metrics <part> [branch]` | 파트의 토큰, 소요 시간, 모델, 프로토콜을 보여 줍니다. |
| `/show-prompt <part> [branch] [offset] [length]` | 생성된 파트가 만들어질 때 쓰인 프롬프트를 저장된 그대로 보여 줍니다. |
| `/search-parts <query> [limit]` | 모든 분기의 파트에서 전문 검색을 하고 발췌문을 보여 줍니다. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | 이름이나 단어가 얼마나 자주, 어디에 나오는지 보여 줍니다(기본값: 정규식 아니요, 대소문자 구분 안 함, 파트만, 활성 분기). |
| `/compare-parts <a> <b> [branchA] [branchB]` | 두 파트 사이에서 서로 다른 문장을 보여 줍니다. `0`을 `b`로 쓰면 파트 `a`를 모델이 처음 생성한 텍스트와 비교합니다. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | 텍스트의 토큰(책 모델의 토크나이저 기준), 단어, 글자 수를 보여 줍니다. 텍스트가 파트의 핸들이면 그 파트를 대상으로 합니다. |
| `/list-summaries [branch]` | 분기의 요약, 각 요약이 다루는 파트, 요약이 아직 유효한지를 보여 줍니다. |
| `/get-summary <part> [branch]` | 파트의 요약을 보여 줍니다. |
| `/check-summaries [branch]` | 오래된 요약과, 그렇게 되도록 만든 수정된 파트를 보여 줍니다. |
| `/get-template-variables <scope> [part] [branch]` | 책(`global`) 또는 파트(`part`)의 템플릿 변수를 보여 줍니다. |
| `/list-lorebooks` | 열려 있는 책의 로어북(루트와 그 하위 북)을 번호, 항목 수, 태그, 하위 북과 함께 보여 줍니다. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | 로어북의 항목을 설정과 미리 보기와 함께 보여 줍니다. 필터는 이름이나 태그에 그 문자열이 들어 있는 항목만 남깁니다. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | 항목 하나를 보여 줍니다: 설정, 키, 활성화(재귀, 컨텍스트, 파트 범위, 조건), 태그, 코멘트, 콘텐츠 등급, 섹션(이름, 등급, 길이), 그리고 조각으로 나눈 텍스트. |
| `/search-lore <query> [regex] [limit]` | 책의 모든 로어북에서 이름, 본문 또는 코멘트에 검색어가 들어 있는 항목을 발췌문과 함께 보여 줍니다. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | 어떤 텍스트에 대해, 또는 어떤 파트를 만든 것과 같은 차례에 대해 생성 시 어떤 항목이 쓰일지와 그 이유를 보여 줍니다(필터 없음, 필터가 텍스트에서 발견됨 - 또는 로어북에 [스캔 깊이](../lorebooks/entries.md#entries-brought-in-by-other-entries)가 있으면 다른 항목의 내용에서 발견됨 - 또는 꺼져 있거나, 책의 태그가 결정하거나, 필터가 텍스트에 없어서 쓰이지 않음). 로어 텍스트와 그 토큰도 함께 보여 줍니다. 텍스트 자리에는 파트의 핸들을 넣을 수 있습니다. |
| `/list-annotations [status [part [offset [limit]]]]` | 책 또는 파트의 [주석](../books/annotations.md)을 보여 줍니다. `status`이 `resolved`, `dismissed`, `orphaned` 또는 `all`를 지정하지 않으면 열려 있는 주석만 보여 줍니다. |
| `/get-annotation <annotation>` | 주석 하나를 해당 구절 주변의 텍스트와 함께 전부 보여 줍니다. |
| `/get-book-statistics [range] [side]` | 열려 있는 책에서 날마다 한 작업(토큰, 단어, 파트, 수정, 시간, 크기)을 보여 줍니다. [집필 통계](../books/statistics.md#commands)를 참조하세요. |
| `/get-statistics [range] [by] [side]` | 모든 책에 대해 같은 정보를 날짜별 또는 책별로 보여 줍니다. 열려 있는 책이 필요 없습니다. |

<a id="reading-the-story"></a>

### 이야기 읽기

책을 읽는 위의 명령(`/get-book-info`부터 `/get-template-variables`까지)은 아무것도 바꾸지 않습니다. 답은 JSON 텍스트로 나오므로
에이전트도 쓸 수 있습니다. 답의 모든 행에는 **`handle`**가 있습니다. 파트(또는 로어북, 항목)의 식별자이며,
파트를 추가, 이동, 삭제해도 바뀌지 않습니다. 파트는 핸들로 지정하거나 분기에서의 **위치**로 지정하며, 이야기의 첫
파트는 `1`입니다. 분기는 그 분기에 속한 아무 파트의 핸들로 지정하거나 `/list-branches`부터 시작하는 **번호**로 지정합니다(번호는
분기 끝이 만들어진 순서를 따르므로 분기를 추가하거나 삭제하면 바뀝니다). 위치와 번호는 입력하기 쉽고,
에이전트는 핸들을 써야 하며, 이야기를 바꾸는 명령은 핸들만 받습니다. 분기를 지정하지 않으면 명령은
활성 분기에서 작동합니다. 목록은 `offset`와 `limit`로 나누어 보고, 긴 텍스트는 조각(`offset`, `length`)으로 잘라 보여 주며, 답에는
전체 길이가 나옵니다. 다른 명령과 마찬가지로 옵션은 위치로 지정합니다. 옵션 하나를 지정하려면 그 앞의 옵션도 모두 지정해야 합니다.

로어북을 읽는 명령(`/list-lorebooks`부터 `/preview-lore-activation`까지)도 같은 방식으로 작동하며, 열려 있는 책의 로어북, 즉
루트 로어북과 그 하위 북에만 접근합니다. 로어북은 **핸들** 또는 `/list-lorebooks`부터 시작하는 **번호**로 지정합니다(루트는 `1`). 항목은
**핸들** 또는 로어북 안에서의 **번호**로 지정하며, 번호는 로어북의 순서를 따릅니다(첫 항목은 `1`). 항목이나 하위 북을
추가하거나 제거하면 번호가 바뀝니다. 로어북을 지정하지 않으면 루트 로어북을 사용합니다.
<a id="changing-the-story-and-the-lore"></a>

### 이야기와 로어 변경하기

이 명령들은 열려 있는 책(또는 에이전트의 작업 사본, 에이전트가 하는 변경은 여기에 반영됩니다)을 변경합니다. 파트, 로어북, 항목은 항상 위치나 번호가 아니라 **핸들**로 지정합니다. 위치나 번호는 무언가를 추가하거나 삭제하면 바뀌기 때문에, 읽을 때는 맞았던 위치가 쓰는 시점에는 다른 파트를 가리킬 수 있습니다. 옵션은 이전과 같이 위치 기반입니다. 텍스트나 데이터를 지우는 명령은 `DESTRUCTIVE`이며 확인을 요청합니다(에이전트는 대신 파괴 모드의 적용을 받습니다). 추가와 변경은 확인을 요청하지 않습니다. 이야기를 편집하면 요약이 오래된 상태가 될 수 있습니다(요약에는 그것이 설명하는 이야기의 해시가 들어 있습니다). 이 경우 응답에 해당 요약이 나열되고 할 일이 안내됩니다. 요약이 여전히 맞다면 `/revalidate-summaries`, 그렇지 않다면 `/regenerate-summary`를 사용하세요.

| 명령 | 기능 |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | 파트의 텍스트에서 `old`을(를) `new`(으)로 바꿉니다. `old`은(는) 정확히 한 번만 발견되어야 하며, 그렇지 않으면 아무것도 바뀌지 않고 오류 메시지에 발견된 횟수가 표시됩니다. `field`은(는) 대신 해당 턴의 `instructions`, `scene`, `pov` 또는 `present` 글자를 편집합니다. |
| `/replace-part-text <part> <text> [field]` | 파트의 텍스트 전체를 바꿉니다. 먼저 확인을 요청합니다. |
| `/append-to-part <part> <text> [separator]` | 파트의 끝에 텍스트를 추가합니다. `separator`에서 달리 지정하지 않으면 빈 줄 뒤에 추가됩니다. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | 파트가 만들어진 재료를 변경하며, 이후 해당 파트를 새로 생성할 때 이 재료가 다시 쓰입니다. 빈 텍스트는 그 필드를 비우고, 생략한 필드는 그대로 유지됩니다. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | 활성 브랜치의 마지막 파트 뒤, 또는 `parent` 뒤(새 브랜치)에 새 파트를 씁니다. 새 파트가 활성 브랜치의 끝이 됩니다. |
| `/insert-part <text> <part> [before]` | `part` 바로 뒤(`before`이(가) `true`이면 바로 앞)에 새 파트를 이야기에 끼워 넣습니다. 그 자리 뒤에 이어지던 모든 것은 모든 브랜치를 포함해 이제 새 파트 뒤에 이어집니다. 아무것도 삭제되거나 다시 만들어지지 않으므로 다른 파트들은 요약과 데이터를 그대로 유지한 채 한 칸씩 뒤로 밀립니다. 그 자리를 포괄하던 요약은 오래된 상태가 됩니다(응답에 어떤 요약인지 표시됩니다). 브랜치의 끝에서는 `/create-part`과(와) 같습니다. |
| `/branch-part <part>` | 파트(와 그 요약)를 바로 옆에 복사해 브랜치를 시작하는 새 스와이프를 만들고, 복사본을 활성 끝으로 지정합니다. |
| `/delete-part <part>` | 파트와 그 요약을 삭제합니다. 뒤따르던 파트는 그대로 남습니다. 먼저 확인을 요청합니다. |
| `/switch-branch <part>` | 파트를 지나는 브랜치를 활성 브랜치로 지정합니다. |
| `/set-summary <part> <text>` | 파트에 붙은 요약의 텍스트를 바꿉니다. |
| `/remove-summary <part> [unwind]` | 파트의 요약을 제거합니다(`unwind`은(는) 메타 요약이 대체했던 내용을 되살립니다). 먼저 확인을 요청합니다. |
| `/revalidate-summaries [part]` | 오래된 요약이 여전히 이야기를 올바르게 설명한다고 표시합니다(활성 브랜치 전체 또는 해당 파트만). 직접 확인한 경우에만 사용하세요. |
| `/regenerate-summary <part>` | 모델이 파트의 요약을 다시 만들게 합니다. 느리고 토큰이 소모됩니다. |
| `/create-meta-summary <from> <to>` | 모델이 `from`(가장 최신) 파트부터 `to` 파트까지의 요약을 하나로 병합하게 합니다. 느리고 토큰이 소모됩니다. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | **New turn** 버튼처럼 모델이 다음 파트를 쓰게 합니다. 느리고 토큰이 소모됩니다. 한 책에서는 한 번에 하나의 생성만 실행되며 나머지는 대기합니다. `profile`은(는) 에이전트의 모델 프로필 중 하나를 지정합니다. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | 모델이 브랜치의 마지막 파트의 다른 버전을 쓰게 합니다. 생략한 항목은 해당 파트에서 가져옵니다. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | 모델이 브랜치의 마지막 파트를 다시 쓰게 하고 그 텍스트를 대체합니다. 먼저 확인을 요청합니다. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | 모델이 여러분의 지시에 따라 임의의 파트를 다시 쓰게 하고([파트 다시 쓰기](../books/story-editor.md#redrafting-a-part) 참조) 그 텍스트를 대체합니다. `prompt`은(는) 책의 프롬프트 대신 사용할 재작성 프롬프트, `profile`은(는) 에이전트의 모델 프로필, `apply` `false`은(는) 텍스트만 반환합니다. `DESTRUCTIVE`. 먼저 확인을 요청합니다. 느리고 토큰이 소모됩니다. |
| `/impersonate [instructions] [outline] [prompt]` | 모델이 여러분 대신 다음 턴의 지시문을 작성하게 하고([지시문 초안 작성하기](../books/story-editor.md#drafting-the-instructions) 참조) 그 텍스트를 반환합니다. 아무것도 변경되지 않습니다. `instructions`은(는) 파트가 다룰 내용입니다(비워 두면 이야기가 흘러가는 대로 이어 갑니다). `outline`은(는) 모델에게 전달할 이야기 계획, `prompt`은(는) 책의 프롬프트 대신 사용할 impersonate 프롬프트입니다. 명령 바에서 여러분만 사용할 수 있으며, [에이전트](../agents.md)에는 제공되지 않습니다. 느리고 토큰이 소모됩니다. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | 책의 설명 설정을 변경합니다. 지정한 값만 바뀝니다. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | 책의 프롬프트 템플릿을 교체합니다. 각 템플릿은 먼저 검사됩니다. `DESTRUCTIVE`: 잘못된 템플릿은 이후의 모든 생성을 망칩니다. |
| `/set-book-tags [add] [remove]` | 책의 태그를 추가하거나 제거합니다(쉼표로 구분). |
| `/set-book-history-limit [maxVersions]` | 책의 [기록](../books/version-history.md#how-many-versions-are-kept)이 파트의 버전을 몇 개까지 보관할지 설정합니다(`0`은(는) 지금부터 아무것도 보관하지 않음). 숫자를 생략하면 책에는 제한이 없습니다. 폴더, 사용자, 관리자의 제한은 여전히 적용됩니다. 어떤 버전도 삭제하지 않습니다. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | 로어북에 항목을 추가합니다(지정하지 않으면 루트. 로어북이 없는 책은 책과 같은 이름의 로어북이 생깁니다). `keys`은(는) 쉼표로 구분한 키워드 목록이며, `filteringMode`은(는) `KEYWORDS_OR`(기본값), `KEYWORDS_AND`, `TEXT` 또는 `REGEX`입니다. 템플릿이나 정규 표현식에 문제가 있으면 저장된 뒤 알려 줍니다. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | 지정한 필드를 변경합니다. |
| `/delete-lore-entry <entry>` | 항목을 삭제합니다. 먼저 확인을 요청합니다. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | 항목의 [섹션](../lorebooks/entries.md#sections)의 텍스트(와 평점)를 설정합니다. 해당 이름의 섹션이 없으면 새 섹션이 만들어집니다(`position` 위치, 1부터 셈. 지정하지 않으면 끝에 추가). |
| `/rename-lore-section <entry> <section> <name>` | 섹션의 이름을 바꿉니다. |
| `/delete-lore-section <entry> <section>` | 섹션을 삭제합니다. 먼저 확인을 요청합니다. |
| `/move-lore-entry <entry> <lorebook>` | 항목을 같은 책의 다른 로어북으로 옮깁니다. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | 항목의 태그와 네거티브 태그를 변경합니다(쉼표로 구분). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | 항목이 사용되는 조건을 변경합니다. `preventRecursion`, `recursionOnly`, `activationSummaries`(`true` / `false`), `activationContext`(`INSTRUCTIONS` 또는 `INCLUDE_PARTS`)과 `activationParts`, 파트 범위 `fromMessage` / `toMessage`(0은 제한 해제), `condition` 템플릿(빈 텍스트는 제거)이 해당합니다. 빈 텍스트로 지정한 값은 그대로 둡니다(`condition` 제외). |
| `/set-lore-short-version <entry> <text> [onMatch]` | 항목의 [짧은 버전](../lorebooks/entries.md#short-versions)을 설정합니다. 빈 텍스트는 이 기능을 끕니다. `onMatch`: 필터가 일치할 때 전송되는 내용, `FULL` 또는 `SHORT`. |
| `/create-lorebook <name> [parent]` | `parent`의 하위 로어북인 로어북을 만듭니다(지정하지 않으면 루트. 로어북이 없는 책은 먼저 로어북이 하나 생깁니다). |
| `/set-lorebook <lorebook> [name] [enabled]` | 로어북의 이름을 바꾸거나 켜고 끕니다. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | 로어북이 포함하는 로어북을 변경합니다. 로어북은 자기 자신을 포함할 수 없습니다. [에이전트](../agents.md)의 경우 `/add-subbook`은(는) 이전에 삭제했거나 상위 로어북에서 뺀 로어북도 (당시의 핸들로 지정하여) 항목과 함께 되살립니다. |
| `/delete-lorebook <lorebook>` | 로어북을 항목과 함께 삭제합니다(루트는 제외). 먼저 확인을 요청합니다. |
| `/copy-lore-entry <entry> [lorebook] [name]` | 항목을 필드, 태그, 확장 기능의 데이터와 함께 `lorebook`(지정하지 않으면 항목이 있던 로어북)에 `name`(지정하지 않으면 같은 이름)라는 이름으로 복사합니다. |
| `/merge-lore-entries <entry> <from> [payload]` | 항목 `from`을(를) `entry`에 병합하고 `from`을(를) 삭제합니다. `entry`은(는) 이름과 설정을 유지하고 두 항목의 키와 태그를 모두 가지며, 텍스트는 `payload`이(가) 됩니다(지정하지 않으면 두 텍스트를 차례로 이어 붙임). 섹션은 이름별로 병합됩니다. `from`에만 있고 `entry`에 없는 섹션은 추가되고, 양쪽에 있는 섹션의 텍스트는 이어 붙여집니다(*Unnamed* 섹션은 `payload`). 먼저 확인을 요청합니다. |
| `/copy-lorebook <lorebook> [name] [parent]` | `lorebook`의 모든 항목을 복사해 담은 새 로어북을 `parent`의 하위 로어북으로 만듭니다(지정하지 않으면 루트). 원본의 하위 로어북은 복사되지 않고 복사본의 하위 로어북이 됩니다. |
| `/merge-lorebooks <lorebook> <from>` | `from`의 모든 항목과 하위 로어북을 `lorebook`(으)로 옮기고 `from`을(를) 삭제합니다(루트는 제외). 항목은 그대로 유지되므로 중복된 항목은 `/merge-lore-entries`(으)로 병합하세요. 먼저 확인을 요청합니다. |
<a id="annotations"></a>

### 주석

[주석](../books/annotations.md)을 읽는 명령(`/list-annotations`, `/get-annotation`)은 다른 읽기 명령처럼 JSON으로 답합니다.
주석은 **핸들**로 지정하고, 무언가를 바꾸는 명령에서는 부분을 그 핸들로 지정합니다. 이 명령들은 메모만 바꾸고
이야기는 절대 바꾸지 않으므로, 삭제할 때만 먼저 확인을 요청합니다. 에이전트는 이 명령을 모두 사용할 수 있으며, 에이전트가 남긴 메모는 [결과를 검토](../books/annotations.md#annotations-and-agents)할 때 당신의 책에 반영됩니다.

| 명령 | 하는 일 |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | 부분에 메모를 추가합니다. `quote`은 부분에서 그대로 복사한 구절의 문장입니다. 메모는 그 구절에 붙고, 텍스트를 편집해도 구절을 따라갑니다. 인용문이 없거나 텍스트에 없는 인용문이면 메모는 부분 전체에 대한 것이 됩니다(답변에 그렇게 표시됩니다). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | 메모, 유형, 또는 모델에게 메모를 전달할지 여부를 바꿉니다. 텍스트나 유형을 비워 두면 그대로 유지됩니다. |
| `/resolve-annotation <annotation> [status]` | 상태를 설정합니다: `resolved`(기본값), `dismissed` 또는 `open`. |
| `/reattach-annotation <annotation> [quote]` | 부분 안에서 인용문이 찾아낸 구절로 메모를 옮깁니다. 인용문이 없으면 메모는 부분 전체에 대한 것이 됩니다. |
| `/delete-annotation <annotation>` | 메모를 삭제합니다(휴지통에서 복원할 수 있습니다). 먼저 확인을 요청합니다. |
| `/scan-phrases [from to]` | 활성 분기의 부분들에서 책의 [문구 감시 목록](../books/annotations.md)에 해당하는 것을 찾아, 새로 발견될 때마다 메모를 추가합니다(모델 없이 동작). 인수가 없으면 분기 전체를, 부분 두 개를 주면 한쪽에서 다른 쪽까지의 부분을 검사합니다. 만든 메모의 개수를 답합니다. |
| `/generate-annotation <part> [profile]` | [AI로 주석 달기](../books/annotations.md#letting-a-model-annotate)처럼 모델이 부분을 검토하게 하고, 찾아낸 것을 모두 메모로 추가합니다(출처는 *AI*이며, 텍스트에 없는 인용문은 부분 전체에 대한 메모가 됩니다). 확인은 요청하지 않습니다. 바뀌는 것은 메모뿐이며, 메모는 해결 처리하거나 편집하거나 삭제할 수 있습니다. 검토는 책의 모델로 하며, *에이전트의 모델로 책 쓰기*가 켜져 있으면 에이전트가 자신의 모델을 사용합니다(Lore Generator 명령과 같습니다). `profile`은 에이전트의 모델 프로필입니다. 혼자 실행되고, 시간이 걸리며, 토큰이 듭니다. |

<a id="the-planner"></a>

### 플래너

책의 [플래너](../books/story-editor.md#the-planner-tab)를 위한 명령입니다. 장면은 목록에서의 **번호**(1부터 시작하며, `/get-planned-scenes`로 볼 수 있습니다)로 지정합니다. 장면을 옮기거나 삭제하면 번호가 바뀌므로, 바꾼 뒤에는 목록을 다시 읽으세요. 이 명령들은 플래너만 바꾸고 이야기는 절대 바꾸지 않습니다. 장면을 추가하거나 옮기거나 완료로 표시할 때는 확인하지 않습니다. 장면의 텍스트를 바꾸거나 장면을 삭제하는 것은 되돌리기 어려운 작업이므로, [에이전트](../agents.md)는 다른 파괴적인 명령과 마찬가지로 확인을 받습니다.

| 명령 | 하는 일 |
|---------|--------------|
| `/get-planned-scenes` | 장면을 번호, 제목, 장면 배경, 시점 인물, 등장인물, 지시 사항, 완료 여부와 함께 보여 줍니다. |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 목록 끝에 장면을 추가합니다. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 제목과 지정한 세부 항목을 바꿉니다. 빠뜨린 항목은 그대로 남고, 빈 텍스트를 주면 해당 항목이 지워집니다. |
| `/set-planned-scene-done <scene> [done]` | 장면을 작성함(`done`는 기본값이 `true`입니다) 또는 작성하지 않음으로 표시합니다. |
| `/move-planned-scene <scene> <to>` | 장면을 `to` 위치로 옮깁니다(1이 첫 번째이며, 너무 크면 맨 마지막 위치가 됩니다). |
| `/delete-planned-scene <scene>` | 장면을 삭제합니다. |

모델이 쓰거나 검토하는 명령은 시간이 걸립니다. `/generate-annotation`와 두 가지 요약은 **중지** 창을 보여 주고,
`/next`, `/swipe`, `/regenerate`은 이야기에 실시간으로 출력됩니다([시간이 걸리는 명령](#commands-that-take-time) 참고).

<a id="commands-that-come-with-extensions"></a>

## 확장 기능과 함께 제공되는 명령

확장 기능이 불러와져 있는 동안에는 이 명령들이 목록에 나타납니다. 각 명령은 해당 확장 기능의 문서에 설명되어 있습니다.

| 명령 | 확장 기능 | 하는 일 |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | 저장해 둔 생성 프롬프트, 또는 그중 하나의 텍스트. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | 로어북의 로어를 사용해 로어 항목의 텍스트를 생성하고, 압축한 뒤(`compact`이 `false`인 경우는 제외) 돌려줍니다. 아무것도 저장하지 않습니다. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | 생성된 텍스트를 밀도 높은 로어 항목 텍스트로 압축해 돌려줍니다. 아무것도 저장하지 않습니다. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | 지어낸 이름의 범주, 그리고 그중 한 범주의 이름들. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | 실존하는 이름의 목록, 그리고 그중 한 목록에서 뽑은 이름들. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | 실존하는 장소의 유형, 이름·유형·국가로 하는 검색, 한 지점 주변의 장소, 두 장소 사이의 거리. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | 개요의 아크와 챕터. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | 아크를 추가, 변경, 이동, 삭제합니다(`<arc>`은 아크의 번호). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | 아크의 챕터에 대해 같은 작업을 합니다. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Arcs 탭의 생성기. 결과를 돌려주며, `save`를 쓸 때만 개요에 추가합니다. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | 책의 인물들, 그리고 메모와 관계가 포함된 인물 한 명. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | 인물을 추가, 변경, 삭제합니다. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | 인물 사이의 관계. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | 책의 노트 페이지(어시스턴트에게 숨겨진 것은 제외), 텍스트와 링크가 포함된 페이지 하나, 그리고 검색. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | 페이지를 추가, 덧붙이기, 변경, 편집, 삭제합니다. `note-text`은 {%{`{{command::note-text::Title}}`}%} 매크로를 위해 만들어진 것입니다. |

Lore Generator, Name generator, Name provider, Place provider의 명령은 읽기만 합니다. 생성하는 명령은 텍스트를 돌려줄 뿐이며,
그 텍스트를 항목에 넣는 일은 당신이나 명령을 호출한 에이전트에게 맡깁니다. Arc Outline과
Character Tracker의 명령은 열려 있는 책의 개요와 인물도 바꿉니다. 그중 `delete` 명령만 되돌리기 어려운 작업입니다. Story Notes도
열려 있는 책의 페이지를 바꿉니다. 여기서는 `update-note`와 `edit-note`도 이미 있는 텍스트를 대체하므로 되돌리기 어려운 작업입니다.

<a id="limits"></a>

## 제한 사항

- 명령줄은 데스크톱 레이아웃의 이야기 탭에 있습니다. [휴대폰 보기](../phone.md)에는 아직 없습니다.
- 명령은 당신의 세션에서 당신으로서 실행되며, 현재 열려 있는 책을 대상으로 동작합니다.
