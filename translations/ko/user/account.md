---
label: 계정 및 설정
order: 920
icon: person
---

# 계정 및 설정

Marginalia에서 만드는 모든 것은 내 계정에 속합니다. 책, 로어북, 태그, 추론 제공자, 프로토콜, 설정이 모두 그렇습니다.
다른 사용자는 이것들을 볼 수 없고([게시](books/publishing.md)한 책은 예외), 나도 다른 사용자의 것을 볼 수 없습니다.

<a id="your-account"></a>

## 내 계정

작업 공간 아래쪽에 있는 버튼들입니다.

| 버튼 | |
|---|---|
| **Language** | 사용자 인터페이스의 언어입니다. [언어](#language)를 참고하세요. |
| 해 / 달 버튼 | 언어 옆에 있으며, 어두운 테마와 밝은 테마를 전환합니다. [테마](#theme)를 참고하세요. |
| **Change Password** | 비밀번호, 사용자 이름, 성명을 바꿉니다. 아래를 참고하세요. |
| **Logout** | 이 기기에서 로그아웃합니다. |
| **Admin** | 관리자에게만 보입니다. [관리](administration/index.md)를 참고하세요. |

<a id="changing-the-password"></a>

### 비밀번호 바꾸기

**Change Password**를 누르면 **Username**, **Full Name**, **Current Password**, **Password**,
**Repeat password** 항목이 있는 대화 상자가 열립니다.

- 무엇을 바꾸든 **현재 비밀번호**를 입력해야 합니다(계정에 비밀번호가 없으면 비워 두세요).
- 비밀번호를 바꾸려면 두 비밀번호 칸에 새 비밀번호를 입력하세요.
- 비밀번호는 그대로 두고 이름만 바꾸려면 두 비밀번호 칸을 비워 두세요.
- 비밀번호를 바꾸지 않고 다른 모든 기기에서 계정을 로그아웃하려면
  **Log out everywhere else (other browsers and all saved logins)**에 체크하세요. 아래를 참고하세요.
- 사용자 이름은 다른 계정이 쓰고 있으면 안 되며(대소문자만 다른 경우도 마찬가지), `/ \ : * ? " < > |`을(를) 포함할 수 없고,
  점으로 시작하거나 끝날 수 없으며, `-deleted`(으)로 끝날 수 없습니다. 사용자 이름을 바꾸면 파일도 함께 옮겨지고,
  다른 기기에서는 계정이 로그아웃됩니다.

**OK**를 누르면 저장됩니다. 현재 비밀번호가 틀리면 아무것도 저장되지 않습니다.

비밀번호를 바꾸면 이 기기를 포함한 모든 기기의 저장된 로그인(*Save login*)이 모두 해제되므로, 새 비밀번호로
다시 로그인해야 합니다. 지금 열려 있는 다른 세션(다른 기기의 브라우저에 아직 작업 공간이 떠 있는 경우 등)도
종료되며, 지금 작업 중인 세션만 계속됩니다. 기기를 잃어버렸거나 비밀번호가 유출되었다면, 비밀번호를 바꿔
해당 기기를 로그아웃시킬 수 있습니다.

**Log out everywhere else**는 새 비밀번호 없이 같은 일을 합니다. 계정의 저장된 로그인이 모두 삭제되고, 열려 있는
다른 세션이 모두 종료됩니다. 예를 들어 내 것이 아닌 컴퓨터처럼 어딘가에 로그인한 채로 두고 왔을 때 사용하세요.
이 대화 상자의 다른 변경과 마찬가지로 현재 비밀번호가 필요합니다. 지금 사용 중인 세션은 유지되지만 저장된
로그인은 함께 삭제되므로, 이 브라우저도 다음번에는 비밀번호를 묻습니다.

종료된 세션에서 시작한 생성은 세션과 함께 중단됩니다(로그아웃한 경우도 마찬가지). 에이전트는 계속 작업하며,
돌아오면 그 결과를 확인할 수 있습니다.

<a id="language"></a>

### 언어

버튼들 위에 있는 **Language** 선택 상자로 사용자 인터페이스를 다른 언어로 바꿀 수 있습니다. 선택한 언어는
계정에 저장됩니다. 페이지가 새 언어로 다시 로드되고, 열어 둔 다른 페이지들(다른 기기의 페이지 포함)도 마찬가지이며,
다음에 로그인할 때에도 그대로 적용됩니다. 단, 로그인 화면은 항상 기본 언어로 표시됩니다.

목록에는 설치된 언어만 나타납니다. 영어, 일본어, 프랑스어, 스페인어, 독일어, 한국어, 이탈리아어는 Marginalia에
기본으로 포함되어 있습니다. 관리자는 [확장](extensions/index.md)을 불러와 언어를 더 추가할 수 있습니다. 예를 들면
[중국어 현지화](extensions/chinese-localization.md)가 있습니다. 해당 언어에 번역되지 않은 문구는 영어로 표시됩니다. 함께 제공되는 확장들은 일본어, 중국어, 프랑스어, 스페인어, 독일어, 한국어, 이탈리아어 문구를 자체적으로 갖추고 있습니다(중국어 문구는 중국어 현지화를 불러온 경우에 표시됩니다).
날짜는 해당 언어의 방식대로 표기됩니다. 번역되는 것은 인터페이스뿐이며, 책과 그 본문은 번역되지 않습니다.

![Language 선택 상자](../images/language-selector.png)

![일본어로 표시한 작업 공간](../images/ui-japanese.png)

<a id="theme"></a>

### 테마

**Language** 선택 상자 옆의 버튼은 사용자 인터페이스를 어두운 테마(기본값)와 밝은 테마 사이에서 전환합니다.
선택한 테마는 계정에 저장되어, 어느 기기에서든 다음에 로그인할 때에도 적용됩니다. 다른 탭에 이미 열려 있는
페이지는 다시 로드할 때 바뀝니다. 차트와 관계도는 열 때의 테마 색상을 따릅니다.

![밝은 테마의 작업 공간](../images/theme-light.png)

<a id="logging-in"></a>

### 로그인

로그인 화면의 **Save login**을 선택하면 이 기기에서 30일 동안 로그인 상태가 유지됩니다(서버에서는 HTTPS가
필요합니다. [서버(Docker)](getting-started/docker-server.md#https-and-reverse-proxy)를 참고하세요). **Logout**을 누르면 해제됩니다.

계정의 비밀번호는 비워 둘 수 있으며, 이 경우 사용자 이름만으로 로그인합니다. 비밀번호를 잊어버려 관리자가
지워 주었다면, 이 방법으로 로그인한 뒤 곧바로 **Change Password**에서 새 비밀번호를 설정하세요. 비밀번호 없는
계정은 내 컴퓨터의 데스크톱 앱에서는 편리하지만, 다른 사람이 접속할 수 있는 서버에서는 절대 그렇게 하지 마세요.

<a id="settings"></a>

## 설정

**Settings** 탭에는 내 모든 책에 적용되는 기본값이 있습니다.

![Settings 탭](../images/settings-defaults.png)

위쪽에는 버튼 세 개가 있습니다.

- **Import Backup as New Book** - 백업 파일로 책을 만듭니다.
  [책 백업](books/backups.md#importing-a-backup-as-a-new-book)을 참고하세요.
- **Discard Changes** - 저장하지 않은 변경 사항을 버리고 저장된 설정을 다시 불러옵니다.
- **Save** - 설정을 저장합니다.

!!!info 저장하지 않은 변경 사항
설정은 자동으로 저장되지 않습니다. 항목을 하나라도 바꾸면(확장 설정 포함) 위쪽에 *Unsaved changes*가
나타나고, 다른 탭과 **Admin**, **Logout**이 잠깁니다. **Save** 또는 **Discard Changes**를 누르면 잠금이
풀립니다.
!!!

<a id="general-settings"></a>

### 일반 설정

| 항목 | |
|---|---|
| **Default Model** | 새 책이 처음에 사용하는 [추론 제공자](inference-providers.md)입니다. |
| **Default Protocol** | 새 책이 처음에 사용하는 [프로토콜](protocols.md)입니다. |
| **Default model for annotating**, **Default protocol for annotating** | 실행할 때 다른 것을 고르지 않으면 [부분에 주석을 다는](books/annotations.md#letting-a-model-annotate) 데 쓰는 모델입니다. 비워 두면 책의 모델을 사용합니다. |
| **Backup Strategy** | 자체 전략이 없는 책의 자동 [책 백업](books/backups.md#automatic-backups) 방식입니다. *No Backups*, *After N Messages*, *After N Minutes* 중에서 고르고, 옆에 숫자를 입력합니다. |
| **Versions kept per part** | 내 모든 책에서 [기록](books/version-history.md#how-many-versions-are-kept)이 부분 본문의 이전 버전을 몇 개까지 보관할지 정합니다. 폴더, 책 또는 관리자가 더 엄격하게 제한하면 그에 따릅니다. 비워 두면 여기서는 제한하지 않으며, **0**이면 기록을 남기지 않습니다. |
| **Parts loaded at once in the story** | [이야기](books/story-editor.md)와 [뷰어](books/publishing.md)가 책의 부분을 몇 개까지 불러온 상태로 둘지 정합니다. 이야기는 마지막 부분들에서 시작하고, 뷰어는 읽기를 멈춘 곳(또는 첫 부분들)에서 시작합니다. 앞뒤의 부분은 스크롤할 때 불러오고, 멀어진 부분은 다시 내려놓습니다. 비워 두면 모든 부분을 한꺼번에 불러옵니다. |
| **Minutes a paused run waits** | [실행 패널](books/story-editor.md#the-panel-of-the-runs)에서 일시 중지한 실행([생성된 부분 뒤에 이어지는 작업](books/story-editor.md#what-follows-a-generated-part), 플래너의 **Write automatically**)이 **Resume**을 누르지 않았을 때 다음 단계로 넘어가기 전까지 기다리는 시간입니다. 기본값은 15이며, **0**이면 직접 재개할 때까지 기다립니다. |
| **Daily goal: words written**, **Daily goal: minutes of editing** | [집필 통계](books/statistics.md#the-daily-goal) 달력에 쓰는 하루 목표입니다. 모든 책을 합쳐, 직접 쓴 단어 수와 편집한 시간(분)을 기준으로 합니다. 비워 두면 목표가 없습니다. |
| **Record writing statistics**, **Keep statistics for (months)** | [집필 통계](books/statistics.md#privacy-clearing-not-recording-keeping-less)를 집계할지, 몇 개월 치를 보관할지 정합니다(비워 두거나 0이면 전부 보관). 관리자는 모든 사용자의 기록을 끄거나 보관 기간을 더 짧게 설정할 수 있습니다. |

*Default Model*과 *Default Protocol*은 책을 만들 때만 사용되므로, 바꿔도 기존 책은 달라지지 않습니다. [Lore Generator](extensions/lore-generator.md) 확장은 책이 없으므로 이 설정으로 생성합니다. 백업 전략은 *Per manuscript override*가 없는 모든 책에, 다음에 생성되는 부분부터 적용됩니다.
### Templates

[책 프롬프트](books/prompts.md)의 기본값입니다.

| 필드 | |
|---|---|
| **Prompt language** | 내장 프롬프트의 언어입니다. 영어(기본값), 일본어, 프랑스어, 스페인어, 독일어, 이탈리아어, 한국어를 고를 수 있으며, [중국어 현지화](extensions/chinese-localization.md)가 로드되어 있으면 중국어도 고를 수 있습니다. 아래의 [프롬프트 언어](#prompt-language)를 참고하세요. |
| **Master Template** | 프롬프트의 틀입니다. [마스터 템플릿](books/prompts.md#master-template)을 참고하세요. |
| **Point of View (POV)**, **Tense** | 서술 시점과 시제입니다. |
| **Style** | 문체와 어조에 대한 지침입니다. |
| **Default User Prompt** | 각 파트를 요청하는 글입니다. [사용자 프롬프트](books/prompts.md#user-prompt)를 참고하세요. |
| **Default Summary Prompt** | [요약](books/summaries.md#the-summary-prompt)을 요청하는 글입니다. |
| **Default Meta Summary Prompt** | 요약들을 하나로 합치는 [메타 요약](books/summaries.md#the-meta-summary-prompt)을 요청하는 글입니다. |
| **Redraft System Prompt**, **Redraft Prompt** | 파트를 [다시 쓸](books/story-editor.md#redrafting-a-part) 때의 시스템 메시지와 마지막 메시지입니다. [다시 쓰기 프롬프트](books/prompts.md#redraft-prompt)를 참고하세요. |
| **Annotate System Prompt**, **Annotate Prompt** | 모델에게 파트에 [주석을 달아](books/annotations.md#letting-a-model-annotate) 달라고 요청할 때의 시스템 메시지와 마지막 메시지입니다. [주석 프롬프트](books/prompts.md#annotate-prompt)를 참고하세요. |
| **Annotate Instructions** | 모델이 주석을 달 때 무엇을 살펴볼지 정합니다. 따로 설정하지 않은 책과 폴더에 적용됩니다. [주석 프롬프트](books/prompts.md#annotate-prompt)를 참고하세요. |
| **Impersonate Prompt** | 모델에게 여러분 대신 다음 차례의 [지시문 초안을 써](books/story-editor.md#drafting-the-instructions) 달라고 요청하는 글입니다. [대리 작성 프롬프트](books/prompts.md#impersonate-prompt)를 참고하세요. |
| **Compaction prompt of agents** | [에이전트](agents.md)를 사용할 수 있는 사용자에게만 해당합니다. 에이전트를 [`/compact`](agents.md#running-a-command-yourself)할 때, 해당 에이전트의 압축 프롬프트가 비어 있으면 이 요청이 전달됩니다. 여기도 비어 있으면 관리자가 설정한 프롬프트가, 그것도 없으면 내장 프롬프트가 쓰입니다. |
| **Instructions of agents (agents.md)** | [에이전트](agents.md)를 사용할 수 있는 사용자에게만 해당합니다. 자체 지시문이 없는 에이전트에게 주는 여러분의 지시문으로, 실행할 때마다 프롬프트에 추가됩니다. 비워 두면 지시문이 없습니다. |
| **Message to a URL when an agent needs you**, **Format of the message**, **Also when the application is open**, **Send a test message** | [*Notifications*](administration/permissions.md) 권한이 있는 사용자에게만 해당하며([에이전트](agents.md)를 사용하는 사용자로 한정되지는 않습니다), *General* 탭에 있고, 관리자가 허용한 경우에만 나타납니다. 애플리케이션을 닫아 둔 동안 에이전트가 무언가를 묻거나, 여러분을 기다리거나, 작업을 마치거나, 실패했을 때 짧은 메시지를 보낼 곳을 지정합니다. [자리에 없을 때](agents.md#when-you-are-not-there)를 참고하세요. |
| **System prompt of agents** | [에이전트](agents.md)를 사용할 수 있는 사용자에게만 해당합니다. 에이전트의 시스템 프롬프트가 비어 있을 때 에이전트에게 어떤 역할을 해야 하는지 알려 주는 글입니다. 여기도 비어 있으면 관리자가 설정한 프롬프트가, 그것도 없으면 내장 프롬프트가 쓰입니다. 템플릿이 아닌 일반 텍스트입니다. |

![Templates 탭](../images/settings-templates.png)

에이전트를 사용할 수 있는 사용자에게는 더 아래쪽에 에이전트의 프롬프트가 있습니다.

![Templates 탭의 에이전트 프롬프트](../images/settings-templates-agents.png)

각 필드는 비어 있는 동안 내장 기본값을 회색으로 보여 주며, **Insert Default Template** 버튼과
사용할 수 있는 [변수와 매크로](templates/index.md)가 담긴 힌트 팝오버가 있습니다.

<a id="prompt-language"></a>

#### 프롬프트 언어

**Prompt language** 항목에서는 내장 프롬프트의 언어를 고릅니다. 즉 빈 필드가 무엇을 뜻하는지(다른 언어를 고르면
회색 글자가 바로 바뀝니다), 따라서 생성, 요약, 다시 쓰기, 주석, 대리 작성 때 모델에게 무엇이 전달되는지가
정해집니다. 자체 프롬프트가 있는 플러그인(Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook)과 에이전트의 프롬프트도 이 설정을 따릅니다.
이 설정은 인터페이스 언어와는 별개이므로, 애플리케이션은 영어로 사용하면서 일본어 프롬프트를 보낼 수도 있습니다.
모델은 지시가 이야기와 같은 언어로 되어 있을 때 가장 잘 따르므로, 책을 쓰는 언어를 고르세요. 바뀌는 것은
내장 프롬프트뿐입니다. 여기나 책, 폴더에서 직접 작성한 프롬프트는 그대로 유지됩니다. [에이전트](agents.md)는
이 설정이 아니라 자신의 언어(에이전트 설정의 *Language*)로 프롬프트와 알림을 읽습니다.

이 기본값은 새 책뿐 아니라 **해당 필드가 비어 있는 모든 책**에 즉시 적용됩니다. *Prompts* 탭에서
자체 값을 설정한 책은 그 값을 유지합니다. 따라서 다음과 같이 하면 됩니다.

- 모든 책에 공통되는 내용은 여기에서 설정합니다.
- 한 책에만 해당하는 내용은 그 책의 *Prompts* 탭에서 설정합니다.
- 책의 필드를 비우면 *Settings*의 기본값으로 되돌아갑니다.

### Styles

책의 텍스트 스타일, 즉 파트의 본문이 이야기 화면과 리더에서 어떻게 보이는지를 정합니다. 이 탭에는 애플리케이션이 기본 제공하며
변경할 수 없는 **Normal** 및 **Book** 스타일(*built in* 표시가 붙습니다)과 여러분이 만든 스타일이 나열됩니다.
스타일을 선택하면 오른쪽에서 편집할 수 있습니다. 목록 아래의 버튼은 다음과 같습니다.

- **Duplicate** - 선택한 스타일을 바탕으로 나만의 스타일을 만듭니다(기본 제공 스타일에서도 만들 수 있으며, 처음에는 이렇게 시작합니다).
  이름은 *... (copy)* 형식이 되고, 이후 이름을 바꾸고 내용을 수정할 수 있습니다.
- **Delete** - 내가 만든 스타일을 삭제합니다. 기본 제공 스타일은 삭제할 수 없습니다.
- **Set as default** - 책이 이야기의 설정 메뉴에서 [다른 스타일을 고르지](books/story-editor.md#text-styles) 않는 한 이 스타일을
  쓰도록 지정합니다. 기본 스타일은 목록에 *default* 표시가 붙습니다.
- **Export** 및 **Import** - 선택한 스타일을 `.style.json` 파일로 저장하고, 그런 파일에 담긴 스타일을 내 스타일에 추가합니다(설정을 저장하기
  전까지는 보관되지 않습니다). [스타일 공유하기](books/styling-guide.md#share-a-style-export-and-import)를 참고하세요.

[스타일 가이드](books/styling-guide.md)에서는 모든 옵션을 하나씩 설명하며, 내려받을 수 있는 예제 스타일도 제공합니다.

![스타일 가이드의 공포 스타일을 선택한 Styles 탭](../images/settings-styles.png)

내가 만든 스타일의 경우 오른쪽 양식에 **Name**, **For exports (not offered for books)** 체크 상자, 그리고 두 개의 탭이 있습니다. 스타일은
책용이거나 내보내기용 중 하나입니다. 내보내기용 스타일은 [내보내기 대화 상자](books/export.md#print-styles)에서 선택할 수 있고(애플리케이션은
HTML, EPUB, PDF, Word 내보내기의 모양인 네 가지를 기본 제공합니다) 책의 기본 스타일로는 지정할 수 없으며, 책용 스타일은
내보내기 대화 상자에 나타나지 않습니다. 목록에서 내보내기용 스타일에는 *(export)* 표시가 붙습니다.

- **Options** - 그룹별로 나뉩니다. *Text*(글꼴, 크기, 줄 높이, 글자 간격과 단어 간격, 색, 정렬, 하이픈 넣기, 문단
  사이 여백, 문단의 **첫 줄 들여쓰기**, 제목 뒤의 **드롭 캡**), *Page*(가운데에 놓이는 본문
  열의 너비, 그리고 본문 뒤 영역 전체를 채우는 **배경색**), *Emphasis, links and code*(기울임꼴과 굵은 글씨 및 링크의 색,
  코드의 글꼴), *Quotes*, *Headings*(글꼴, 첫 번째 수준의 크기, 색, 정렬, 작은 대문자), 그리고
  *Scene break*(`---`)의 기호와 색입니다. 각 입력란에는 어떤 CSS 값이든 넣을 수 있으며(`1.1rem`, `#336699`, `var(--lumo-body-text-color)`), 비워 두면
  애플리케이션의 모양이 유지됩니다. 글꼴 입력란은 흔히 쓰는 글꼴 묶음을 제안하며, 원하는 글꼴을 직접 입력할 수도 있습니다.
- **Custom CSS** - 직접 작성하는 CSS입니다. 옵션 뒤에 추가되고 스타일 안에서만 적용되므로, 여기에 쓴 규칙은 이 스타일을
  사용하는 본문에만 영향을 줍니다. `.chat-message-markdown p { text-indent: 1.5em !important; }`처럼 쓰면 문단이 들여쓰기되고, 선언만 쓰면
  (`font-size: 1.2rem;`) 본문 전체에 적용됩니다. 그 아래의 **Generated CSS**에는 옵션으로 만들어진 스타일시트가 표시됩니다(읽기 전용).
  중괄호 `{ }`의 짝이 맞아야 하며, 그렇지 않으면 스타일이 저장되지 않습니다.

![스타일의 Custom CSS 탭](../images/settings-styles-css.png)

양식 아래의 **Preview**는 예문을 해당 스타일로 보여 주며, 입력하는 대로 모든 변경 사항이 반영됩니다.

다른 탭과 마찬가지로 Styles 탭은 설정의 **Save** 버튼으로 저장하며, **Discard Changes** 버튼을 누르면 이 탭의 변경 사항도
버려집니다. 복제, 편집, 삭제, 기본값 지정은 작업 중인 사본만 바꾸며, 이 중 하나라도 하면 바로 *Unsaved changes* 표시(및
잠금)가 나타납니다. 이름이 없는 스타일이나 중괄호의 짝이 맞지 않는 사용자 CSS는 저장할 때
거부됩니다.
<a id="exports"></a>

### 내보내기

각 파일 형식을 무엇으로 내보낼지 정합니다. 이 탭에는 설정할 항목이 있는 형식마다 섹션이 하나씩 있습니다(**Plain text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown with front matter**, **Obsidian vault**. 이름을 클릭하면 열립니다).

- **Print style**(글꼴과 색이 있는 형식인 HTML, Word, PDF, EPUB) - [내보내기 대화 상자](books/export.md)가 해당 형식에 대해 미리 선택해 두는
  스타일입니다. 처음에는 애플리케이션이 그 형식에 기본으로 제공하는 모양(**HTML page**, **PDF book** 등)으로 되어 있습니다. 목록에는
  [내보내기용 스타일](#styles)이 기본 제공 스타일과 직접 만든 스타일 모두 들어 있습니다. 다른 스타일을 고르면, 한 번의 내보내기를 위해
  대화 상자에서 선택을 바꾸지 않는 한 그 형식은 항상 그 스타일로 내보내집니다.
- **Front matter**(Markdown with front matter와 Obsidian vault) - 파일 맨 앞에 오는 YAML 블록으로, `{{title}}`, `{{author}}`,
  `{{language}}`, `{{exportDate}}`를 쓸 수 있습니다. 비워 두면 기본 블록이 사용됩니다.
- **Title page**(다른 도구용 형식을 제외한 모든 형식. Obsidian vault에서는 책의 노트에 들어갑니다) - 표지 페이지의 템플릿으로, Markdown을 작성하는 Handlebars 템플릿입니다. `{{title}}`와
  `{{author}}`를 쓸 수 있습니다(필드의 정보 아이콘을 누르면 목록이 나옵니다). 비워 두면 기본 템플릿이 사용됩니다. 제목이 머리글로 오고 그 아래에 저자 이름이 기울임꼴로 표시됩니다.
  정보 팝오버의 **Fill default**를 누르면 기본 템플릿에서 시작할 수 있습니다.
- **Authorship statement**(SillyTavern 채팅을 제외한 모든 형식) - 내보내기의 *Include authorship statement* 체크 상자를 선택하면
  끝에 덧붙는 글입니다. `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}`, `{{models}}`(모델 이름을 쉼표로 구분한 것이며, 모델이 없으면 비어 있음)를 쓸 수 있습니다. 비워 두면 기본 글이 사용됩니다.

여기서 정한 것은 사용자 본인의 버전입니다. 책이나 폴더는 자체 버전을 가질 수 있습니다. [표지 페이지 템플릿](books/export.md#title-page-template)을 참고하세요. 이 탭은 다른 탭과 마찬가지로 설정의 **Save**로 저장되며, **Discard Changes**를 누르면 변경 사항이 버려집니다. 올바르지 않은 템플릿은
저장할 때 거부됩니다. Styles 탭에서 만든 스타일은 저장한 뒤에 여기서 선택할 수 있습니다.

![HTML 섹션을 펼친 Exports 탭](../images/settings-exports.png)

<a id="tags"></a>

### 태그

모든 태그(책, 로어북, 로어북 항목에 붙이는 태그)를 각 태그가 연결된 대상의 수와 함께 보여 주는 표입니다.
열 머리글을 클릭하면 그 열을 기준으로 정렬됩니다. 다른 탭과 달리 여기서 한 작업은 즉시 적용됩니다. 저장되지 않은
변경 사항에 포함되지 않으며 따로 저장할 것도 없습니다.

![Tags 탭](../images/settings-tags.png)

| 버튼 | |
|---|---|
| **Rename**(연필) | 태그의 새 이름을 묻습니다. 모든 대상은 새 이름의 태그를 그대로 유지합니다. |
| **Delete**(휴지통) | 확인을 요청한 다음 태그를 삭제하고, 이 태그가 붙은 모든 대상에서 제거합니다. |

새 이름이 다른 태그의 이름과 같으면(이름은 대소문자를 구분하지 않고 비교합니다) 이름을 바꿀 때 두 태그가 같아지므로,
두 태그를 **병합**할지 묻습니다. 병합하면 이름을 바꾸려던 태그가 붙은 모든 것이 기존 태그로 옮겨지고
이름을 바꾸려던 태그는 삭제됩니다. 두 태그가 모두 붙어 있던 대상에는 기존 태그가 하나만 남습니다. 취소하면 아무것도
바뀌지 않고 태그는 원래 이름을 유지합니다.

![두 태그를 병합할지 묻는 화면](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### 키보드 단축키

[스토리 편집기 단축키](books/story-editor.md#keyboard-shortcuts)의 키를 설정합니다(컴퓨터의 스토리
편집기에서 작동하며, [휴대전화 레이아웃](phone.md)에는 단축키가 없습니다).
표에는 [확장 기능](extensions/index.md)이 추가하는 것까지 포함한 모든 동작과 그 키, 그리고 책 목록의 [Organise](books/folders.md#organise) 창에 있는 버튼들의 키가 나옵니다. 스토리의 설정 메뉴, 파트의 메뉴, 파트 본문의 마우스 오른쪽 클릭 메뉴에 있는 모든 항목이 여기서는 하나의 동작이며(대부분은 직접 지정하기 전까지 키가 없습니다), 메뉴에는 항목 옆에 키가 표시됩니다.

| 버튼 | |
|---|---|
| **Record** | 새 키 조합을 누릅니다(보조 키를 먼저 누르거나 함께 누릅니다. 예: `Ctrl+Shift+K`). 다른 곳을 클릭하면 취소됩니다. |
| **Reset to default** | 동작의 키를 기본값으로 되돌립니다. |
| **Clear** | 동작에 키를 지정하지 않습니다. |

빨간색 안내문은 두 동작이 함께 쓰는 키, 브라우저가 자체적으로 사용하는 키(`Ctrl+N`, `Ctrl+T`, `Ctrl+W` 등으로,
페이지에는 전달되지 않습니다), 그리고 `Alt`와 글자의 조합(macOS처럼 일부 키보드에서는 문자가 입력됩니다)을 알려 줍니다.
`Ctrl`, `Alt`, `Meta`가 없는 키는 어떤 텍스트 필드에도 포커스가 없을 때만 작동합니다. 키는 다른 설정과 마찬가지로 **Save**로
저장되며, 열려 있는 스토리에 즉시 적용됩니다.

![설정의 Keyboard shortcuts](../images/settings-shortcuts.png)

<a id="notifications"></a>

### 알림

모델의 작업이 끝나면 브라우저가 데스크톱 알림을 보내므로, 작업하는 동안 탭을 벗어나 있어도 됩니다. 이 탭에는
**Use desktop notifications** 체크 상자, 아래에서 설명하는 버튼들, 그리고 알림을 보내는 작업의 목록이 있습니다.

- **Story generation**, **Annotate with AI**, **Annotate with AI (automatic)**, **Redraft**, **Redraft (automatic)**, **Draft Instructions**,
  **Summary**, **Resummarize all summaries**, **Help assistant**, 그리고 [확장 기능](extensions/index.md)이 추가하는 항목들이 있으며, 확장 기능의 항목에는 확장 기능 이름이 붙습니다
  (*Reviewer: generate a review*, *Lore Generator: generate lore*, *Image Generator: generate the image*, *Arc Outline: generate chapters* 등).
  *(automatic)* 표시가 있는 *Manga Generator* 항목은 연속 모드에 해당합니다.
- *(automatic)* 표시가 있는 항목은 책이 스스로 시작하는 작업, 즉 생성 후의 [자동 주석](books/story-editor.md)과
  그 뒤에 이어지는 다시 쓰기입니다. 이 항목들은 직접 여는 대화 상자와 별도로 선택합니다. **Annotate with AI**는 선택하고
  **Annotate with AI (automatic)**는 선택하지 않으면 자동 주석은 알림을 보내지 않습니다. 자동 항목만 선택하면 자동
  주석만 알림을 보냅니다.
- 오류로 끝난 작업도 알림을 보내지만(*… failed*), 직접 중지한 작업은 보내지 않습니다.

체크 상자를 선택하면 계정의 알림이 켜지고 두 개의 버튼이 활성화됩니다. **Register this browser**는 (그 클릭을 계기로) 브라우저에
권한을 요청합니다. 버튼 아래의 줄에는 현재 브라우저의 상태가 표시됩니다. 허용됨, 차단됨(브라우저의 사이트 설정에서
허용하세요), 또는 아직 묻지 않음입니다. 권한은 계정이 아니라 브라우저에 속합니다. 따라서 알림을 받으려는 브라우저나 기기마다
한 번씩 등록해야 하며, 체크 상자와 목록은 어디서나 동일합니다. **Send a test notification**을 누르면 페이지가 앞에 있어도
즉시 알림 하나가 표시됩니다.

**Filter** 필드는 이름으로 목록을 좁혀 줍니다. **Check shown**과 **Uncheck shown**은 현재 표시된 항목에만 적용되고 나머지는
그대로 둡니다. 알림은 페이지를 보고 있지 않을 때(다른 탭에 있거나 창이 앞에 있지 않을 때)만 표시되며, 알림을 클릭하면
페이지로 돌아옵니다.

알림을 사용하려면 `https://` 주소나 `localhost`가 필요합니다. 네트워크 안에 있는 서버의 일반 `http://` 주소에서는 브라우저가 알림을
제공하지 않으며, 탭에도 그렇게 안내됩니다. 브라우저가 절전 상태로 전환한 탭(주로 휴대전화에서)도 알림을 표시할 수 없습니다. 이 탭은
다른 탭과 마찬가지로 설정의 **Save**로 저장됩니다.

<a id="phrase-watch-list"></a>

### 문구 감시 목록

모든 책이 사용하는 [문구 감시 목록](books/annotations.md#watching-for-phrases)(폴더와 책은 각자의 항목을 추가합니다)과, 이 목록의 항목 및 폴더와 책의 항목이
골라 쓰는 **주석 템플릿**을 관리합니다. 주석 템플릿은 발견된 문구에 달리는 메모의 내용, 메모의 유형, 그리고 모델에게
전달할지 여부를 정합니다. 다른 탭과 마찬가지로 설정의 **Save**로 저장됩니다.

![설정의 문구 감시 목록](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### API 키

HTTP API(`/api/v1`)를 통해 Marginalia를 사용하는 프로그램과 스크립트를 위한 키입니다. 프로그램은 `Authorization: Bearer <key>` 헤더에 키를 담아 보내며, 여러분의 책에서 여러분이 할 수 있는 일을 할 수 있습니다. 관리자와 [*API access*](administration/permissions.md) 권한이 있는 사용자만 쓸 수 있으며, 관리자가 모든 사용자에게 API를 개방한 경우에는 누구나 쓸 수 있습니다. 권한이 없으면 탭에 그렇게 표시됩니다. 관리자는 API 키를 끌 수도 있으며(**Admin → API access**), 이 경우에도 탭에 그렇게 표시됩니다.

![API 키 탭](../images/settings-api-keys.png)

![한 번만 표시되는 새 키](../images/api-key-created.png)

**New API key**를 누르면 **Name**(키를 무엇이 사용하는지 적어 두면 어떤 키를 폐기해야 할지 알 수 있습니다), **Access**, **Expires**(만료 시점: 며칠 후로 지정하거나, 비워 두면 만료되지 않음)를 묻습니다. 접근 권한은 다음 항목을 자유롭게 조합할 수 있습니다.

| 접근 권한 | |
|---|---|
| **Read** | 여러분의 책과 폴더, 그리고 읽기만 하는 명령. |
| **Write** | 변경하거나 삭제하는 명령을 포함한 모든 명령. *Read*를 포함합니다. |
| **Update the installation** | 관리자 전용: 설치본의 [업데이트](administration/updates.md)(상태 확인, 로그 확인, 업데이트 시작). |
| **Manage the extensions** | 관리자 전용: [확장 기능](administration/extensions.md)의 설치, 업데이트, 중지, 제거. |

모든 키는 Marginalia의 버전을 읽을 수 있습니다. 키에는 해당 프로그램에 필요한 권한만 주세요. 플러그인을 설치하는 스크립트에는 *Manage the extensions*만 있으면 되며, 이런 키는 여러분의 책을 건드릴 수 없습니다. 키 소유자가 더 이상 관리자가 아니게 되면 그 키로는 업데이트와 확장 기능 관리를 할 수 없게 되지만, 나머지 권한은 그대로 유지됩니다.

키는 만든 직후에 한 번만 표시됩니다. 이때 복사해 두세요. Marginalia는 키의 지문(fingerprint)만 보관하므로 다시 보여 줄 수 없습니다. 목록에는 여러분의 키가 각 키의 앞부분, 만든 시점, 만료 시점, 마지막 사용 시점과 함께 표시됩니다. 휴지통 버튼은 키를 **폐기**하며, 그 키를 사용하는 프로그램은 즉시 접근할 수 없게 됩니다. 펜 버튼은 키를 **편집**합니다. 이름, 접근 권한, 만료까지 남은 일수를 바꿀 수 있습니다(비워 두면 만료되지 않음. 남은 일수가 미리 채워지며, 이미 만료된 키는 새 일수를 입력하지 않으면 만료 상태가 유지됩니다). 키 자체는 바뀌지 않으므로, 그 키를 사용하는 프로그램은 새 접근 권한으로 계속 동작합니다. 키는 만료되었을 때와 관리자가 권한을 회수했을 때에도 작동을 멈춥니다. 키는 만들거나 편집하거나 폐기할 때 바로 저장되며, 설정의 **Save**로 저장되는 것이 아닙니다.

<a id="devices"></a>

#### 기기

관리자가 **device login**(**Admin → API access**)을 제공하는 경우, 프로그램이나 기기가 키 없이 로그인할 수 있습니다.

1. 기기에 `WDJB-MJHT` 같은 코드와 이 Marginalia로 연결되는 링크가 표시됩니다.
2. 링크를 열거나(로그인을 요청하면 먼저 로그인하세요), 이 탭에서 **Connect a device**를 누르고 코드를 입력합니다.
3. 기기 이름을 확인한 다음 **Approve**(또는 **Deny**)를 누릅니다.

**Pair a device**는 대신 QR 코드를 보여 줍니다. 카메라가 있는 기기로 스캔하면 코드를 입력할 필요 없이 자동으로 승인됩니다. 기기가 연결되었다는 메시지가 나올 때까지 창을 열어 두세요. QR 코드에 담긴 주소가 `localhost`이라면 기기에서 접속할 수 있는 주소(네트워크상의 이 컴퓨터 주소 또는 서버의 공개 주소)로 바꾸세요. 코드는 한 번만, 그리고 창이 열려 있는 동안에만 작동합니다.

![Pair a device: 기기에서 접속할 수 있는 주소와 스캔할 QR 코드](../images/api-pair-device.png)

기기는 읽고 쓸 수 있지만, 설치본을 업데이트하거나 확장 기능을 관리할 수는 없습니다. 기기는 여러분의 키와 함께 목록에 표시되며 같은 방법으로 폐기합니다. 여러분이 폐기하거나, 관리자가 device login을 끄거나, 관리자가 정한 기간 동안 사용되지 않기 전까지는 로그인 상태가 유지됩니다(토큰은 기기가 알아서 갱신합니다).

**API 페이지**: 브라우저에서 여러분의 Marginalia의 `/api/v1/` 주소를 열면(예: `https://marginalia.example.org/api/v1/`) 모든 호출과 그 인수, 응답을 볼 수 있습니다. 맨 위의 **API key**에 키를 붙여 넣으면 그 키로 실행할 수 있는 모든 명령과 각 명령의 인수도 함께 표시되며, **Try it out** → **Execute**를 누르면 그 키로 호출을 보내고 응답을 보여 줍니다. 이 호출은 실제로 실행됩니다. 명령은 여러분의 책을 변경하고, 업데이트는 서버를 다시 시작합니다. 페이지는 탭이 열려 있는 동안에만 키를 보관하며, 디스크에는 절대 저장하지 않습니다.

책 목록은 각 책이 들어 있는 [폴더](books/folders.md)(이름과 경로)를 알려 주고, 폴더 목록은 폴더가 어떻게 중첩되어 있고 각 폴더에 어떤 책이 있는지 보여 줍니다. [About 탭](books/managing-books.md#the-about-tab)에서 **Only in the extended API**를 체크한 책은 프로그램이 모든 책을 요청하지 않는 한(`?all`) 두 목록 모두에서 제외됩니다. 그래도 프로그램은 uuid를 사용해 그 책을 작업할 수 있습니다.

개발자를 위한 호출 설명은 [개발자 설명서](../developer/api.md)에 있습니다.

<a id="extension-settings"></a>

### 확장 기능 설정

설치된 [확장 기능](extensions/index.md)의 설정으로, 확장 기능마다 하나의 섹션이 있습니다(예: *Reviewer Settings*와 *SideQuery Settings*). 이 설정은 같은 **Save** 버튼으로 저장됩니다. 설정이 있는 확장 기능이 설치되어 있지 않으면 탭은 비어 있습니다.

![Lore Generator 설정이 표시된 Extension Settings 탭](../images/settings-extensions.png)
