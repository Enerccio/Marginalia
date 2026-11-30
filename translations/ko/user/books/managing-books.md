---
label: 책 관리
order: 100
---

# 책 관리
<a id="the-book-list"></a>

## 책 목록

**Books** 탭에는 내 책이 나열됩니다. 다른 사용자의 책은 표시되지 않습니다. 목록은 한 번에 [폴더](folders.md) 하나를 보여 주며, 현재 폴더의 하위 폴더가 책 위에 놓입니다. 최상위에서 만든 폴더가 하나도 없다면 그냥 내 책 전체가 보입니다.

![Books 탭](../../images/books.png)

| 열 | |
|---|---|
| **Name** | 책의 이름입니다. |
| **Tags** | 책의 태그입니다. |
| **Created** | 책을 만든 때입니다. |
| **Last Modified** | 책을 마지막으로 변경한 때입니다. |

목록은 *Last Modified* 기준으로 최신순 정렬됩니다. 열 머리글을 클릭하면 그 열로 정렬됩니다. 여러 열을 정렬하면 목록은 그 열들을 모두 순서대로 적용해 정렬됩니다.

머리글 아래의 행으로 목록을 필터링합니다.

- **Name** - 이름이 입력한 글자로 *시작하는* 책을 찾습니다. `*` 기호를 와일드카드로 사용할 수 있습니다. `*dragon` 검색어는 이름 어디에든 "dragon"이 들어 있는 모든 책을 찾습니다.
- **Tags** - 선택한 태그를 *모두* 가진 책을 찾습니다.

필터 행 끝의 새로 고침 버튼은 목록을 다시 불러옵니다.

각 행에는 버튼이 있습니다. 별은 책을 [즐겨찾기](folders.md#favorites)로 지정하고, 펜은 책을 열며, **Move to folder**는 책을 [폴더](folders.md)에 넣고, 복제 버튼은 책의 사본을 만들고, 휴지통 버튼은 책을 삭제합니다. 머리글에는 **New folder**, **Manage** 메뉴(책과 폴더를 [이동하고 복사하는](folders.md#organise) 창인 **Organise**, **Tag books**, **Statistics**, 그리고 **Mass changes** 하위 메뉴), 그리고 가지고 있는 파일로 새 책을 만드는 **Import**가 있습니다([책 가져오기](#importing-a-book) 참고).

<a id="a-book-is-open-in-one-window"></a>

### 책은 한 창에서만 열립니다

책은 한 번에 한 창에서만 열 수 있으며, 이는 여러 브라우저 탭, 다른 브라우저, 휴대전화에도 똑같이 적용됩니다. 다른 곳에서 이미 열려 있는 책을 열면 Marginalia가 언제부터 열려 있었는지 알려 주고 **Open here**를 제안합니다. 이를 선택하면 책이 여기에서 열리고, 다른 곳의 창은 이유를 알리며 닫힙니다(그곳에서 파트를 생성하는 중이라면 질문에 그 사실이 표시되며, **Open here**를 누르면 생성이 중단됩니다. 그때까지 쓰인 내용은 남습니다). **Cancel**을 누르면 책은 있던 곳에 그대로 남습니다. 로그인할 때 Marginalia가 마지막으로 열었던 책을 여는 경우에는 다른 창에서 책을 가져오지 않습니다. 책을 닫힌 상태로 두고 어디에서 열려 있는지 알려 줍니다. 닫힌 탭의 창이나 전원이 꺼진 기기는 책을 계속 붙잡고 있지 않으므로 **Open here**를 누르면 바로 가져옵니다.

<a id="advanced-search"></a>

### 고급 검색

**Search**(머리글의 **Manage** 옆에 있으며, 휴대전화에서는 머리글의 돋보기)를 누르면 필터 행보다 더 다양한 조건으로 책을 찾는 창이 열립니다. 확인하고 싶은 항목만 채우고 나머지는 비워 둔 다음 **Search**를 누르세요(텍스트 입력란에서 Enter를 눌러도 됩니다).

| 필드 | 찾는 책 |
| ----- | -------------- |
| **Name** | 이름에 입력한 글자가 들어 있는 책입니다(`*` 기호는 와일드카드입니다). |
| **Tags to include** | 지정한 태그를 가진 책입니다. 필드 옆에서 *All of the tags* 또는 *Any of the tags* 중 하나를 고릅니다. |
| **Tags to exclude** | 지정한 태그가 없는 책입니다. *Any of the tags*를 고르면 그 태그 중 하나라도 있는 책이 제외되고, *All of the tags*를 고르면 그 태그를 모두 가진 책만 제외됩니다. |
| **Created from / to**, **Modified from / to** | 해당 기간에 만들었거나 마지막으로 변경한 책입니다. *to* 날짜의 당일도 포함됩니다. |
| **Number of parts from / to** | 모든 분기를 합쳐 파트 수가 해당 범위인 책입니다(휴지통의 파트는 세지 않습니다). |
| **Text** | 입력한 단어가 모두 들어 있는 파트가 있는 책입니다. 단어, `"phrases"`, `*` 사용법은 [이야기 검색](story-editor.md#searching-the-story)과 같습니다. |
| **Include versions** | 끔(기본값): 파트의 현재 텍스트만 검색합니다. 켬: 파트의 이전 버전 중 하나에 단어가 있는 책도 찾습니다. [버전 기록](version-history.md#searching-the-old-text)을 참고하세요. |
| **Search in all branches** | 끔(기본값): 책이 현재 위치한 분기(책을 열었을 때 보이는 이야기)에서만 텍스트를 검색합니다. 켬: 모든 분기의 파트에서 검색합니다. |

책은 채워 넣은 모든 조건을 통과해야 합니다. 찾은 책은 아래에 태그와 함께 나열되며, 마지막으로 변경한 책이 맨 앞에 옵니다. 열 머리글을 클릭하면 그 열로 정렬됩니다. 폴더 버튼은 책을 엽니다(검색 창 위의 별도 창에서 열리므로 책을 닫으면 검색 결과로 돌아옵니다). **Clear**는 필드를 비웁니다.

![책 고급 검색](../../images/book-search-advanced.png)

<a id="cloning-a-book"></a>

### 책 복제하기

복제 버튼을 누르면 새 책의 **Name**을 묻고(기본값은 원본 이름에 *(Copy)* 를 붙인 이름), 기본으로 선택되어 있는 체크 상자 **Only current branch**가 함께 표시됩니다. 새 책은 별개의 책이며 다음을 받습니다.

![책 복제하기](../../images/book-clone.png)

- 책의 설정(설명, 언어, 프롬프트, 시점, 시제, 문체, 백업 설정), 확장 기능이 책에 보관하는 데이터, 그리고 태그
- 같은 **Model**, **Protocol**, **lorebook**. 로어북은 복사되지 않고 *연결*됩니다. 로어북을 변경하면 두 책 모두에 반영됩니다.
- 파트, 요약, 그림을 별도의 사본으로 가진 이야기. **Only current branch**를 선택하면 [활성 분기](branches-and-story-tree.md)의 처음부터 끝까지의 파트만 복사되고, 선택하지 않으면 모든 분기가 복사됩니다.

복제본은 자체 [버전 기록](version-history.md#backups-copies-and-the-trash)을 새로 시작합니다(파트마다 버전 하나). 원본의 기록은 복사되지 않습니다.

원본이 게시되어 있더라도 복제본은 게시되지 않습니다. 원본은 변경되지 않습니다. 복제본은 원본과 같은 [폴더](folders.md)에 들어갑니다.

<a id="tagging-many-books-at-once"></a>

### 여러 책에 한꺼번에 태그 달기

**Tag books**(머리글의 **Manage** 메뉴)를 누르면 책을 하나씩 열지 않고도 태그 하나를 여러 책에 달거나 떼는 창이 열립니다. **Tag**를 고르면(또는 새 태그를 입력하고 Enter를 누르면) 모든 책이 태그와 함께 목록에 표시됩니다. 고른 태그를 가진 책이 먼저 나오며 그 태그가 강조 표시됩니다. 각 행에는 해당 책에 태그를 다는 **+** 버튼과 태그를 떼는 **-** 버튼이 있습니다. 여러 책에 같은 작업을 하려면 체크 상자를 선택한 다음(머리글의 상자는 전체를 선택합니다) 아래쪽의 **Apply the tag to the checked** 또는 **Remove the tag from the checked**를 사용하세요. 에이전트가 작업 중인 책은 회색으로 표시됩니다. 잠겨 있으므로 실행을 일시 정지하거나 중지하기 전에는 선택하거나 변경할 수 없습니다. 같은 창에서 [로어북과 그 항목](../lorebooks/lorebooks.md#tagging-many-at-once)에도 태그를 답니다.

![책에 태그 달기](../../images/multi-tag-books.png)

<a id="changing-the-model-and-protocol-of-many-books"></a>

### 여러 책의 모델과 프로토콜 변경하기

**Manage** 메뉴의 **Mass changes** 하위 메뉴에는 **Mass Change Model/Protocol** 항목이 있습니다. 이 항목은 책을 하나씩 열지 않고도 여러 책에 **Model** 하나, **Protocol** 하나, 또는 둘 다를 지정하는 창을 엽니다. 상자를 비워 두면(*Do not replace*로 표시됩니다) 책의 해당 부분은 그대로 유지됩니다. 모델만 고르면 모델은 바뀌고 프로토콜은 유지됩니다. 표에는 현재 [폴더](folders.md)의 책이 이름순으로, 지금의 모델 및 프로토콜과 함께 나열됩니다. **Include subfolders**를 선택하면 하위 폴더의 책도 추가됩니다. **Name** 아래의 필터에 입력해 목록을 좁히고, 변경할 책을 선택한 다음(머리글의 상자는 표시된 책을 모두 선택합니다) **Replace and exit**를 누르세요. 필터에 가려진 책은 선택이 해제되므로 눈에 보이는 책만 변경됩니다. 에이전트가 작업 중인 책은 회색으로 표시됩니다. 잠겨 있으므로 실행을 일시 정지하거나 중지하기 전에는 선택하거나 변경할 수 없습니다.

![여러 책의 모델과 프로토콜 변경하기](../../images/mass-change-model-protocol.png)

같은 메뉴의 **Mass Change Language** 항목은 책의 **Language**를 같은 방식으로 바꿉니다. 언어를 고르고, 책을 필터링해 선택한 다음 **Replace and exit**를 누르세요. 표에는 각 책의 현재 언어가 폴더에서 상속받은 것까지 포함해 표시됩니다([언어](folders.md#language) 참고).

![여러 책의 언어 변경하기](../../images/mass-change-language.png)

**Mass Change Only in the Extended API** 항목은 여러 책의 [확장 API에서만](#the-about-tab) 상자를 설정합니다. 이 상자를 선택하면 책이 [HTTP API](../account.md#api-keys)의 책 목록에서 빠지고, 선택을 해제하면 다시 목록에 나타납니다. 설정할 값을 정한 뒤 책을 필터링해 선택하고 **Replace and exit**를 누르세요. 표에는 각 책의 현재 설정이 표시됩니다.

<a id="renaming-many-books"></a>

### 여러 책 이름 바꾸기

**Mass Rename** 항목은 선택한 책의 이름을 한꺼번에 바꿉니다. 방식을 고르세요.

| 방식 | 하는 일 |
|---|---|
| **Add prefix** | **Text to add**를 이름 앞에 붙입니다. |
| **Add postfix** | **Text to add**를 이름 뒤에 붙입니다. |
| **Find and replace** | 이름에서 **Find**에 해당하는 부분을 모두 **Replace with**의 내용으로 바꿉니다(비워 두면 삭제합니다). 입력한 텍스트는 패턴이 아니라 있는 그대로 처리됩니다. **Case sensitive**는 기본적으로 꺼져 있습니다. |
| **Number the books** | 책에 번호를 매깁니다. **Name pattern**이 새 이름이 되며, `{name}` 자리에는 현재 이름이, `{n}` 자리에는 번호가 들어갑니다. 예: `{name} {n}`, `{n}. {name}`, `Chapter {n}`. 선택한 첫 번째 책은 **Start at** 값을 받고, 다음 책부터는 **Step**만큼 커지며, **Digits**는 번호 앞을 0으로 채웁니다(`007`). |

![모든 폴더의 책에 번호 매기기](../../images/mass-rename.png)

**New name** 열에는 입력하는 동안 선택한 각 책이 받게 될 이름이 표시되므로, **Rename**을 누르기 전에 확인하세요. 번호는 선택한 책을 목록 순서(이름순)대로 세어 매깁니다. 새 이름의 앞뒤 공백은 제거됩니다. 필요한 텍스트가 빠졌거나, 패턴에 `{n}` 자리가 없거나, 바뀌는 이름이 하나도 없거나, 이름이 빈 상태가 되는 경우에는 아무것도 바뀌지 않고 창이 열린 채로 남습니다. 필터링, **Include subfolders**, 잠긴 책은 다른 일괄 변경에서와 똑같이 작동합니다.

**Tag books**와 **Tag folders** 항목은 같은 방식으로 각각 현재 폴더의 책 또는 폴더를 대상으로 작동합니다.
<a id="creating-a-book"></a>

## 책 만들기

1. **Add Book**을 클릭합니다.
2. 이름을 입력하고 확인합니다.

새 책은 목록에 표시 중인 [폴더](folders.md)에 들어가며, 가져온 책도 마찬가지입니다. 책은 만들자마자 바로 열립니다. *Settings* 탭에서
**Default Model**과 **Default Protocol**을 설정해 두었다면 새 책은 이 값으로 시작합니다
([계정 및 설정](../account.md) 참고). 설정하지 않았다면 생성하기 전에 *About* 탭에서
선택하세요.

<a id="importing-a-book"></a>

### 책 가져오기

목록 머리글의 **Import**(휴대전화에서는 파일 버튼)를 누르면, 새 책의 재료가 될 수 있는 모든 것을 다루는 창 하나가 열립니다.
**Source**를 고르면 안내 문구, 받을 수 있는 파일, 이름 아래의 옵션이 그에 맞게 바뀝니다.

| Source | 업로드 | 옵션 |
|---|---|---|
| **Import from archive** | `.md` 파일들이 든 `.zip`, 파일마다 파트 하나, [책 안으로 가져오기](story-editor.md#importing-into-the-book) 참고 | 없음 |
| **Import from SillyTavern** | `.jsonl` 채팅 하나 이상, [아래](#importing-from-sillytavern) 참고 | 사용자 메시지와 어시스턴트 메시지 합치기 |
| **Import from LM Studio** | 대화 하나 이상, [아래](#importing-from-lm-studio) 참고 | 사용자 메시지와 어시스턴트 메시지 합치기 |
| **Import from a document** | 파일 하나로 된 원고(Word, LibreOffice, RTF, Markdown, 일반 텍스트, EPUB), [아래](#importing-a-finished-manuscript) 참고 | 파트당 단어 수, 챕터의 제목 수준 |
| **Import from an Obsidian vault** | 보관소(vault)의 `.zip`, [아래](#from-an-obsidian-vault-or-a-scrivener-project) 참고 | 위와 같음 |
| **Import from a Scrivener project** | `.scriv` 프로젝트의 `.zip`, [아래](#from-an-obsidian-vault-or-a-scrivener-project) 참고 | 위와 같음 |

파일을 업로드하고 책 이름을 정한 다음(파일, 문서의 제목, 채팅의 캐릭터에서 가져와 자동으로 채워지며, 비워 두면 책 이름은
*New book*이 됩니다) **Import**를 클릭합니다. 파트가 저장되는 동안 **Stop** 버튼이 있는 진행 창이 표시됩니다.
중지해도 이미 저장된 내용은 남습니다. 해당 소스가 읽을 수 없는 파일은 경고와 함께 거부되고, 다른 업로드 파일은 그대로 남습니다.

책의 설정 메뉴(⚙)에서 같은 창을 열면, 직접 고른 위치에 파트를 그 책에 추가할 수 있습니다.
[책 안으로 가져오기](story-editor.md#importing-into-the-book)를 참고하세요.

![가져오기 창의 소스 목록](../../images/import-source.png)

![텍스트 파일을 압축한 zip을 새 책으로 가져오기](../../images/archive-upload.png)

<a id="importing-a-finished-manuscript"></a>

### 완성된 원고 가져오기

이미 써 둔 초고가 있다면 **Import from a document**를 고르고 파일을 업로드하세요. `.docx`(Word), `.odt`(LibreOffice,
OpenOffice), `.rtf`(Rich Text, WordPad·TextEdit 및 그 밖의 모든 프로그램에서 저장 가능), `.md`(Markdown 파일 하나), `.txt`(일반 텍스트), `.epub`(전자책)을 쓸 수 있습니다. 본문은 새 책의 파트가 되며, 전부 직접 쓴 글로 표시됩니다(가져오기는
[통계](statistics.md)에서 집필량으로 계산되지 않고, 파트의 기록에는 *Import from a document*라고 남습니다).

- **챕터.** *Heading* 스타일의 단락(Markdown 파일에서는 `#` 제목)에서 챕터가 시작되며, 각 챕터는 그 제목으로 시작합니다(파트의
  첫 번째 제목이 챕터 제목이 되는 것은 [내보내기](export.md)와 같습니다). 어떤 제목이 챕터가 되는지는 **Chapters start at heading level**에서
  정합니다. 선택한 수준과 그보다 위의 수준이 해당합니다(처음에는 문서에 있는 가장 높은 수준이 선택되어 있습니다). 더 아래
  수준의 제목은 본문 안에 작은 제목으로 남습니다. 제목이 없는 문서는 챕터 하나가 됩니다. 문서의 *Title*은 본문으로
  가져오지 않고 책 이름으로 사용합니다(Markdown 파일에서는 맨 위 헤더의 `title:`, 또는 `##` 챕터들 앞에 하나뿐인 `#` 제목).
  일반 텍스트 파일에는 제목 스타일이 없으므로, 한 줄에 따로 적힌 `Chapter 12`, `Part IV: The Return`,
  `Book two`, `Prologue`(`Epilogue`, `Interlude`, `Preface`, `Foreword`, `Afterword`도 가능)에서 챕터가 시작됩니다. 이때는 제목 수준을
  선택할 필요가 없습니다.
- **Words per part.** 본문은 단락 사이에서 잘려 대략 이 단어 수만큼의 파트로 나뉩니다(처음 값은 1000). 자르는 위치는 이 수에 가장 가까운
  단락 경계입니다. 한 파트에 한 챕터의 끝과 다음 챕터의 시작이 함께 담기는 일은 없으며, 챕터를 괜히 자르지도
  않습니다. 챕터 끝에 남는 분량이 이 수의 절반보다 적으면 앞 파트에 붙이므로,
  이 수의 1.5배까지인 챕터는 파트 하나가 됩니다. 이 수보다 긴 단락은 자르지 않습니다.
- 이름 아래의 한 줄은 가져오기로 만들어질 챕터, 단어, 파트의 수를 알려 주며, 옵션을 바꾸면 함께 바뀝니다.
- **텍스트 파일의 단락.** 빈 줄이 단락을 나누고, 한 단락 안의 줄들은 이어 붙입니다(일정한 열에서 줄 바꿈한
  글은 한 단락이 됩니다). 빈 줄이 없는 파일은 한 줄이 한 단락이 됩니다. Markdown 파일은 빈 줄, 제목, 코드 블록에서
  나누되 작성된 그대로 유지합니다. UTF-8 대신 Windows-1252로 된 텍스트도 읽습니다.
- **서식.** 기울임과 굵게는 유지됩니다(Markdown의 `*italic*`, `**bold**`). 그 밖의 서식(글꼴, 크기,
  정렬), 이미지, 머리글과 바닥글, 각주, 메모, 변경 내용 추적에서 삭제된 텍스트는 가져오지 않습니다. 표는
  셀 단위로 읽습니다.

![Word 문서를 약 500단어짜리 파트로 나누어 가져오기](../../images/document-import.png)

오래된 `.doc` 파일은 먼저 `.docx`, `.odt` 또는 `.rtf` 형식으로 저장해야 합니다.

**EPUB**은 읽는 순서대로 한 페이지씩 읽습니다. 페이지의 제목(`h1`부터 `h6`까지)이 챕터가 됩니다. 제목이 없는 페이지라도
전자책의 목차에 이름이 있으면 그 이름이 제목이 됩니다. 표지, 목차, 각주, 루비 문자의
읽는 법은 제외하며, 전자책의 제목이 책 이름이 됩니다. DRM으로 보호된 책은 읽을 수 없습니다.

<a id="from-an-obsidian-vault-or-a-scrivener-project"></a>

#### Obsidian 보관소나 Scrivener 프로젝트에서 가져오기

둘 다 폴더이므로 먼저 폴더를 zip으로 압축한 다음(Mac에서는 Finder의 **Compress** 사용. Scrivener의 `.scriv`도 폴더입니다) `.zip` 파일을 업로드하세요. 옵션은
문서를 가져올 때와 같습니다.

- **Obsidian 보관소.** 모든 노트(`.md`)는 노트 이름(또는 헤더의 `title:`)을 딴 챕터가 되며, 경로 순서대로 놓이되 숫자는
  수의 크기로 비교합니다(`Chapter 2`이 `Chapter 10`보다 앞). 폴더는 그 안의 노트들보다 위 단계가 되고, 노트 안의 제목은 노트 자체의 제목보다
  아래 단계가 됩니다. 링크 `[[Note|text]]`는 그 글자만 남습니다. 삽입(앞에 `!`가 붙은 `[[file]]`), 주석 `%%...%%`, 블록 ID, 콜아웃 표시는 제거되고,
  하이라이트 `==text==`는 일반 텍스트가 됩니다. 숨김 폴더(`.obsidian`, `.trash`), 첨부 파일, 본문이 없는 노트는 건너뜁니다.
  보관소에 이야기에 속하지 않는 노트가 있다면 압축하기 전에 지우세요.
- **Scrivener 프로젝트.** 원고(바인더의 *Draft* 폴더, Scrivener 2와 3)만 가져오며, 자료 조사, 휴지통, *included in compile*이 아닌
  문서는 가져오지 않습니다. 폴더, 또는 하위 문서가 있는 문서는 제목이 됩니다(바인더에서의 깊이가
  제목 수준, 이름이 제목 글자). 폴더에 문서들만 들어 있으면 그 문서들은 그 폴더의 장면이 되어, 사이에 장면 구분을 두고
  차례로 이어집니다(문서 이름은 사용하지 않습니다). 원고 바로 아래에 있는 문서나, 다른 폴더들을 담은 폴더에 있는 문서는 자기 이름을 제목으로 한 챕터가 됩니다.
  프로젝트 이름이 책 이름이 됩니다.

어떤 소스를 쓰든 가져오기가 끝나면(**Stop**으로 중지한 경우에도) 새 책이 열리고, [**Import finished**](story-editor.md#after-an-import) 창에서 파트의
요약을 작성하거나 에이전트에게 로어 노트 작성을 맡길 수 있습니다.

<a id="importing-from-sillytavern"></a>

### SillyTavern에서 가져오기

[SillyTavern](https://github.com/SillyTavern/SillyTavern)에서 시작한 롤플레이나 이야기를 이어 가려면
**Import → Import from SillyTavern**을 사용하세요. SillyTavern에서 채팅을 내보낸 뒤
(*Manage chat files*를 사용하거나 `data/<user>/chats/<character>/`에서 `.jsonl` 파일을 가져옵니다) 다음과 같이 합니다.

1. `.jsonl` 채팅을 **하나 이상** 업로드합니다. SillyTavern 채팅이 아닌 파일은 거부되고, 나머지는 남습니다.
2. 책 이름을 정합니다(첫 번째 채팅의 캐릭터에서 가져와 자동으로 채워집니다).
3. 한 턴을 파트 하나로 만들려면 **Merge user and assistant messages into one part**를 체크합니다. 사용자의 메시지
   (연속된 여러 메시지는 빈 줄 하나를 두고 합칩니다)는 파트의 *instructions*가 되고, 그 뒤의 답변이
   본문이 됩니다. 체크하지 않으면 모든 메시지가 각각 하나의 파트가 되고 메시지 내용이 파트 본문이 되므로, 책이 채팅과
   똑같이 읽힙니다.
4. **Import**를 클릭합니다. 파트가 저장되는 동안 **Stop** 버튼이 있는 진행 창이 표시되며, 중지해도 이미 저장된 내용은 남습니다.

![SillyTavern 채팅 가져오기](../../images/sillytavern-import.png)

SillyTavern은 *branch*나 *checkpoint*를 만들 때 채팅을 복사하므로, 한 이야기에서 나온 채팅들은
앞부분이 같습니다. 이 채팅들을 함께 업로드하면 Marginalia가 공통된 메시지를 찾아 한 번만 저장합니다. 채팅들은
하나의 트리에서 갈라진 가지가 되며, [트리 보기](story-editor.md)에서 살펴볼 수 있습니다. 메시지의 *swipes*(대체 답변)는 형제 파트가 되고, 책은 가장 마지막에 작성된 채팅의 끝에서 열립니다(마지막 메시지의
날짜 기준). 첫 메시지가 같지 않은 채팅들은 각각 별도의 첫 파트가 됩니다. 숨겨진(시스템) 메시지와
비어 있는 스와이프는 건너뜁니다. 답변의 추론 내용과 모델 이름은 파트에 함께 보관됩니다.

<a id="importing-from-lm-studio"></a>

### LM Studio에서 가져오기

[LM Studio](https://lmstudio.ai)에서 나눈 대화를 이어 가려면 **Import → Import from LM Studio**를 사용하세요.
LM Studio는 각 대화를 홈 폴더의 `.lmstudio/conversations` 폴더에 `<number>.conversation.json` 파일로 보관합니다(Windows에서는
`%USERPROFILE%\.lmstudio\conversations`). 방식은 [SillyTavern에서 가져오기](#importing-from-sillytavern)와 비슷합니다.

1. 대화를 **하나 이상** 업로드합니다. LM Studio의 대화가 아닌 파일은 거부되고, 나머지는 남습니다.
2. 책 이름을 정합니다(대화 이름으로 채워지며, 이름이 없으면 파일 이름으로 채워집니다).
3. 한 턴을 파트 하나로 만들려면 **Merge user and assistant messages into one part**를 체크하고(내 메시지가 파트의 *instructions*가 됩니다),
   모든 메시지를 각각 하나의 파트로 만들려면 체크하지 않습니다.
4. **Import**를 클릭합니다.

![대화 하나를 업로드한 LM Studio 가져오기 창](../../images/lmstudio-import.png)

LM Studio가 보관하는 메시지의 여러 버전(다시 생성한 답변, 수정한 텍스트)은 형제 파트가 되며, 화면에 표시되어 있던
버전에서 책이 열립니다. 앞부분이 같은 대화들은 하나의 트리로 합쳐집니다. 추론 모델의 사고 과정은
모델 이름과 함께 파트의 추론 내용으로 보관됩니다. 대화의 시스템 프롬프트, 도구 호출, 첨부 파일은
가져오지 않습니다.

백업 파일로 새 책을 시작하려면 *Settings* 탭의 **Import Backup as New Book**을 사용하세요.
[책 백업](backups.md#importing-a-backup-as-a-new-book)을 참고하세요.
<a id="the-about-tab"></a>

## 정보 탭

![책의 정보 탭](../../images/book-about.png)

| 필드 | |
|---|---|
| **Name** | 책의 이름입니다. |
| **Tags** | 책을 분류하고 [로어북](../lorebooks/entries.md)을 활성화하는 데 쓰는 태그입니다. 입력해서 기존 태그를 고르거나 새 태그를 만드세요. |
| **Description** | 책의 내용입니다. 프롬프트 템플릿에서 책 설명으로 사용할 수 있습니다. |
| **Language** | 책을 쓰는 언어입니다. 책 읽기 스타일과 [뷰어](publishing.md)에서 본문의 자동 하이픈 처리에 쓰이며, 모델이 쓰는 내용은 바꾸지 않습니다. 비워 두면 *상속*을 뜻합니다. 이 책 위에서 언어를 지정한 가장 가까운 [폴더](folders.md#language)의 언어를 따르고, 그런 폴더가 없으면 영어가 됩니다. 이때 입력란에는 어떤 언어를 어디에서 가져오는지 표시됩니다. |
| **Model** | 이 책을 쓰는 [추론 제공자](../inference-providers.md)입니다. |
| **Protocols** | 생성 설정이 담긴 [프로토콜](../protocols.md)입니다. |
| **Versions kept per part** | 파트 본문의 이전 버전을 [기록](version-history.md)에 몇 개까지 보관할지 정합니다. 비워 두면 *상속*을 뜻합니다. 입력란의 회색 숫자가 적용되는 한도이고, 그 아래 줄에는 어느 폴더, 내 설정, 관리자 중 무엇이 그 값을 정했는지 표시됩니다. **0**이면 기록을 남기지 않습니다. |
| **Published** | 다른 사용자가 책을 읽을 수 있게 합니다. [게시와 뷰어](publishing.md)를 참고하세요. 체크하면 체크박스 아래에 책의 독자용 링크(`<address of Marginalia>/view/<book ID>`)가 표시됩니다. 이 링크를 복사해 독자에게 보내세요. |
| **Show the images to readers** | 기본적으로 체크되어 있습니다. 게시된 책의 독자는 파트의 그림을 볼 수 있습니다. 체크를 해제하면 본문만 보여 줍니다. 자신의 그림은 언제나 볼 수 있습니다. |
| **Only in the extended API** | 기본적으로 체크되어 있지 않습니다. [HTTP API](../account.md#api-keys)를 사용하는 프로그램은 모든 책을 요청할 때에만 책 목록에서 이 책을 볼 수 있습니다. 그래도 uuid로 이 책을 다룰 수는 있습니다. 초안이나 보관한 책처럼 스크립트가 기본으로 가져가지 않아야 할 책에 쓰세요. |

변경 사항은 입력하는 대로 저장됩니다.

아래는 읽기 전용 집계입니다.

| | |
|---|---|
| **Total Word Count**, **Total Token Count** | 모든 분기를 포함한 책의 전체 파트 기준입니다. |
| **Active Branch Word Count**, **Active Branch Token Count** | [활성 분기](branches-and-story-tree.md)의 파트만 셉니다. |
| **Authorship of the branch** | **Calculate**를 누르면 활성 분기의 단어 중 직접 쓴 것과 모델이 생성한 것이 각각 몇 퍼센트인지, 그리고 단어 수가 표시됩니다. 모든 파트의 [버전 기록](version-history.md)을 바탕으로 계산하므로 긴 책에서는 시간이 걸립니다. 기록이 꺼져 있는 파트는 모델이 처음 생성한 본문과 비교합니다. [생성된 본문 강조 표시](story-editor.md#highlighting-generated-text)를 참고하세요. |

책에서 생성하려면 모델과 프로토콜이 필요합니다. 둘 중 하나가 없으면 *Book is missing model.* 또는
*Book is missing protocol.* 메시지와 함께 생성이 중단됩니다.

<a id="deleting-a-book"></a>

## 책 삭제하기

책 목록에서 휴지통 버튼을 클릭하고 확인하세요. 책이 목록에서 사라집니다.

파트를 생성 중이거나, 요약 일괄 작업, 번역, 다시 쓰기 또는 주석 창이 진행 중이거나, 다른 창에서 책이 열려 있는 등 책에 대해
무언가 작업이 이루어지는 동안에는 책이 삭제되지 않습니다. 이때 Marginalia는 무엇이 방해하는지 알려 줍니다(*This is in use: ...*). 작업이 끝날 때까지 기다리거나
중지한 다음 다시 삭제하세요. 다른 창이나 실행 중인 작업이 책을 사용하는 동안 [백업](backups.md)을 책에 복원할 때에도
마찬가지입니다.

삭제한 책은 데이터베이스에서 바로 제거되지 않습니다. 관리자가 [정리](../administration/cleanup.md)를 사용해 모든 파트와 함께 제거하기 전까지는
[휴지통](../trash.md) 탭에서 책을 되살릴 수 있습니다. 그때까지 데이터는 [데이터베이스 백업](../administration/database-backups.md)에도
남아 있습니다. 책 자체의 [백업](backups.md)은 파일이므로 있던 자리에
그대로 남습니다.
