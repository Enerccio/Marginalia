---
label: 문제 해결 & FAQ
order: 900
icon: question
---

# 문제 해결 & FAQ

<a id="where-are-the-logs"></a>

## 로그는 어디에 있나요?

대부분의 문제는 로그에 흔적을 남깁니다.

| 설치 방식 | 로그 |
|---|---|
| 데스크톱 앱 | `~/.marginalia/desktop/logs/marginalia.log` (Windows에서는 `%USERPROFILE%\.marginalia\desktop\logs`); 이전 실행 기록은 `marginalia.log.1`에 있습니다 |
| Docker | `docker compose logs -f marginalia` |

애플리케이션의 오류 대화상자(*내부 서버 오류*)에도 오류가 표시되지만, 자세한 내용은 로그에 모두 남아 있습니다.

문제를 보고할 때는 페이지 왼쪽 아래 모서리에 있는 버전 텍스트를 함께 알려 주세요(예:
`Marginalia 1.5.0 (93ec118)` - 빌드의 버전과 Git 커밋입니다).

<a id="installing-and-starting"></a>

## 설치와 시작

**macOS에서 앱이 "손상되었습니다" 또는 "열 수 없습니다"라고 표시됩니다.**
이 앱은 아직 서명되어 있지 않습니다. 앱을 마우스 오른쪽 버튼으로 클릭한 뒤 *Open*을 선택하거나
`xattr -dr com.apple.quarantine /Applications/Marginalia.app`를 실행하세요. [데스크톱 앱](getting-started/desktop-app.md)을 참고하세요.

**Windows SmartScreen이 앱을 차단합니다.**
*추가 정보* → *실행*을 클릭하세요.

**브라우저가 8765가 아닌 다른 포트를 엽니다.**
8765번 포트가 이미 사용 중이어서 데스크톱 앱이 비어 있는 포트를 골랐습니다. 트레이 메뉴의 **Open Marginalia**를 사용하거나,
`--port`로 시작해 포트를 고정하세요.

**"Marginalia did not start in time".**
데스크톱 앱이 서버를 시작하지 못했습니다. 이유는 로그에 나와 있으며, 다른 프로그램이 파일을 점유하고 있거나 확장 기능에 문제가 있는 경우가 많습니다([아래](#extensions) 참고).

**Docker: 8080번 포트가 이미 사용 중입니다.**
`docker-compose.yml`에서 포트 매핑의 왼쪽 값을 바꾸고(예: `"8081:8080"`) 8081번 포트를 여세요.

**Marginalia가 느리거나 "OutOfMemoryError"와 함께 멈춥니다.**
메모리를 늘리세요. `docker-compose.yml`의 `JAVA_TOOL_OPTIONS`에 `-Xmx2g`(또는 그 이상)를 지정합니다.

<a id="logging-in"></a>

## 로그인

**"Save login"을 선택해도 로그인 상태가 유지되지 않습니다.**
로그인 저장은 서버에서 HTTPS를 사용할 때만 동작합니다. Marginalia를 HTTPS가 적용된 리버스 프록시 뒤에 두세요.
[서버(Docker)](getting-started/docker-server.md#https-and-reverse-proxy)를 참고하세요.

**비밀번호를 잊어버렸습니다.**
관리자가 새 비밀번호를 설정해 주거나, 비밀번호를 지워 빈 비밀번호로 로그인한 뒤 직접 새 비밀번호를 설정할 수 있습니다.
*Admin → Users*에서 할 수 있습니다([잊어버린 비밀번호 재설정](administration/users.md#resetting-a-forgotten-password) 참고).
이메일로 비밀번호를 재설정하는 기능은 없습니다.

**더 이상 관리자로 로그인할 수 있는 사람이 없습니다.**
관리자가 없으면 비밀번호는 데이터베이스에서만 재설정할 수 있습니다.

1. Marginalia를 중지하고 [데이터 폴더](administration/index.md#the-data-folder)에서 `marginalia.sqlite`를 백업용으로 복사해 두세요.
2. `sqlite3` 도구로 관리자의 비밀번호를 제거합니다.
   ```sh
   sqlite3 marginalia.sqlite "UPDATE users SET passwordHash = NULL WHERE login = 'admin';"
   ```
   (올바른 사용자 이름을 사용하세요).
3. Marginalia를 시작하고 해당 사용자 이름과 **빈** 비밀번호로 로그인한 다음, 바로 **비밀번호 변경**에서 새 비밀번호를 설정하세요.

**"Server connection lost"가 표시되거나 페이지가 계속 새로 고쳐집니다.**
리버스 프록시 뒤에서는 프록시가 WebSocket을 전달하고 오래 걸리는 요청을 허용해야 합니다. [서버(Docker)](getting-started/docker-server.md#https-and-reverse-proxy)의 nginx 예시를 참고하세요. 데스크톱 앱이라면 앱이 종료되었을 가능성이 큽니다. 다시 시작하세요.

**작업 공간을 열 때 브라우저가 멈춥니다.**
Marginalia는 마지막에 열어 두었던 상태를 다시 열기 때문에, 아주 긴 책(예: 아카이브에서 가져온 책)은 아무것도 바꾸기 전에 페이지를 멈추게 할 수 있습니다. Marginalia 주소(예: `https://marginalia.example.com/reset`)에 `/reset`를 열고 로그인하세요. 저장된 작업 공간 상태(열린 책, 선택한 탭, 필터)가 초기화되어 빈 작업 공간으로 시작합니다. 그런 다음 책을 다시 열기 전에 [계정](account.md)에서 **이야기에서 한 번에 불러오는 파트 수**를 설정하세요.

<a id="models-and-generation"></a>

## 모델과 생성

**"Failed to download model list".**
URL이 `/v1`로 끝나는지, API 키가 올바른지, 모델 서버가 실행 중인지 확인하세요. 일부 서비스는 모델 목록을 제공하지 않으므로 이 경우 모델 ID를 직접 입력하세요. [추론 제공자](inference-providers.md#per-type-settings)를 참고하세요.

**Docker: 같은 컴퓨터에 있는 모델 서버에 연결할 수 없습니다.**
컨테이너 안에서 `localhost`는 컨테이너 자신을 가리킵니다. `http://host.docker.internal:<port>/v1`를 사용하고, 모델 서버가 모든 주소에서 연결을 받도록 설정하세요. [같은 컴퓨터의 모델](getting-started/docker-server.md#models-on-the-same-machine)을 참고하세요.

**"Book is missing model." / "Book is missing protocol."**
책의 *정보* 탭에서 모델과 프로토콜을 선택하세요. *설정*에서 *기본 모델*과 *기본 프로토콜*을 지정하면 새 책에 자동으로 적용됩니다.

**"Contextual limit not sufficient."**
이야기를 제외한 프롬프트만으로도 컨텍스트에서 응답 몫을 뺀 나머지 공간보다 큽니다. 제공자의 *최대 컨텍스트 크기*(또는 프로토콜의 *최대 컨텍스트 토큰*)를 늘리거나, *최대 응답 토큰*을 낮추거나, 템플릿, 로어북 항목, 요약을 줄이세요. [제한](protocols.md#limits)을 참고하세요.

**모델이 컨텍스트가 너무 길다고 알려 줍니다.**
일부 모델에서는 Marginalia의 토큰 수 계산이 조금 어긋납니다. *최대 컨텍스트 크기*를 몇백 토큰 정도 낮추세요. 프롬프트가 이미 너무 커 보이면 요청 전에 예상 크기를 알려 주는 경고가 표시됩니다.

**"The provider did not answer in time", "The provider is limiting requests", "The provider rejected the API key"...**
Marginalia는 모델 API의 실패를 쉬운 말로 설명해 줍니다. [오류 메시지](inference-providers.md#error-messages)를 참고하세요. 제공자 대화상자의 *연결 테스트*는 책 없이도 URL, 키, 모델을 확인해 줍니다. 타임아웃과 재시도 횟수는 제공자마다 설정합니다.

**문장 중간에서 텍스트가 멈춥니다.**
응답 제한에 도달한 것입니다. *최대 응답 토큰*(또는 프로토콜의 *최대 응답 토큰*)을 늘리세요. 추론 모델은 추론 과정도 토큰에 포함되므로 훨씬 더 많이 필요합니다.

**추론을 사용하면 요청이 실패합니다.**
해당 API가 `reasoning_effort`를 지원하지 않습니다. 제공자에서 *추론(Reasoning) 사용*을 끄세요.

**"The summaries of the messages with IDs ... are outdated ... Continue generation and delete them?"**
요약이 다루는 파트가 수정되었거나 삭제되었습니다. 오래된 요약을 삭제하고 계속하려면 *예*를 선택한 다음 새 요약을 생성하세요. 중단하고 요약을 그대로 두려면 *아니요*를 선택하세요. 해당 요약은 요약 개요에 표시되며, 여전히 내용이 맞는 요약은 거기서 다시 검증할 수 있습니다. [요약이 오래된 것이 되는 경우](books/summaries.md#when-summaries-become-outdated)를 참고하세요.

**프롬프트에 "Error"라는 단어가 들어 있습니다.**
템플릿이 존재하지 않는 변수나 매크로를 사용하고 있습니다. `instructions` 대신 `instruction`처럼 오타인 경우가 많습니다. 템플릿 필드 아래에 이런 이름이 나열됩니다. [오타](templates/templates.md#typos)를 참고하세요.

<a id="lorebooks"></a>

## 로어북

**항목이 사용되지 않습니다.** [활성화](lorebooks/entries.md#activation)의 조건을 하나씩 확인하세요.

- 항목이 활성화되어 있나요? 해당 로어북이 활성화되어 있나요? 그 항목까지 이어지는 모든 하위 로어북도 활성화되어 있나요?
- 항목에 태그가 있나요? 그렇다면 책에 그중 하나가 있어야 합니다(책의 태그는 *정보* 탭에 있습니다). 부정 태그는 항목을 제외시킵니다.
- 로어북 자체에 **태그**가 있나요? 이 태그는 모든 항목에 적용됩니다.
- 필터가 있나요? 필터는 이전 이야기가 아니라 **지금 쓰고 있는 파트의 지시문**만 봅니다. *등장인물* 또는 지시문에 해당 인물을 언급하세요.
- 필터가 정규 표현식인가요? 올바르지 않은 정규 표현식은 절대 일치하지 않습니다.

생성된 파트의 **프롬프트 보기**에서는 어떤 로어가 전송되었는지 확인할 수 있습니다.

**항목이 있는데도 모델이 인물의 세부 사항을 틀리게 씁니다.** [짧은 버전](lorebooks/entries.md#short-versions)이 있는 항목은 짧은 버전만 전달되었고 모델이 항목을 열지 않았을 수 있습니다. 파트의 **로어 사용 현황**에서 두 경우를 모두 확인할 수 있습니다. 틀리면 안 되는 내용은 짧은 버전에 넣거나, 항목에 필터를 지정해 해당 장면에서는 전체 텍스트가 전달되게 하거나, 항목을 스스로 열지 않는 모델에서는 짧은 버전을 끄세요.

<a id="prompts-and-settings"></a>

## 프롬프트와 설정

**다른 탭으로 전환할 수 없습니다.**
*설정* 탭에 저장되지 않은 변경 사항이 있습니다. **저장** 또는 **변경 사항 취소**를 클릭하세요.

**내 요약 프롬프트가 사용되지 않습니다.**
책 자체의 요약 프롬프트(*프롬프트* 탭)가 *설정*의 *기본 요약 프롬프트*보다 우선합니다. 기본값을 사용하려면 책의 해당 필드를 비우세요. 메타 요약에는 별도의 프롬프트인 *기본 메타 요약 프롬프트*가 있습니다.

**문체, 시점, 시제에서 매크로가 동작하지 않습니다.**
이 필드는 일반 텍스트이며, 매크로는 템플릿에서만 처리됩니다. 매크로는 마스터 템플릿이나 사용자 프롬프트에 넣으세요.

<a id="backups"></a>

## 백업

**데이터베이스 백업을 복원했는데 아무것도 바뀌지 않았습니다.**
복원은 다음 시작 때 적용됩니다. Marginalia를 다시 시작하세요. [복원](administration/database-backups.md#restoring)을 참고하세요.

**다른 컴퓨터로 옮긴 뒤 책 백업이 없습니다.**
책 백업은 데이터베이스에 포함되지 않는 별도의 파일입니다. `data` 폴더도 함께 복사하세요. [데이터 폴더](administration/index.md#the-data-folder)를 참고하세요.

<a id="extensions"></a>

## 확장 기능

**설치한 확장 기능이 표시되지 않습니다.**
책을 닫았다가 다시 열거나 페이지를 새로 고치세요.

**확장 기능이 로드되지 않고 Admin → Extensions에도 나타나지 않습니다.**
Marginalia를 중지하고 `extensions` 폴더에서 해당 JAR 파일을 삭제한 뒤 다시 시작하세요. [확장 기능이 실패할 때](administration/extensions.md#when-an-extension-fails)를 참고하세요.

**Marginalia를 업데이트한 후 확장 기능이 거부되거나 동작하지 않습니다.**
확장 기능은 특정 버전의 Marginalia에 맞게 만들어지며 로드할 때 확인됩니다. 보고서(Admin → Extensions → *검증*)를 열고 사용 중인 Marginalia에 맞는 버전의 확장 기능을 로드하세요. [확장 기능이 실패할 때](administration/extensions.md#when-an-extension-fails)를 참고하세요.

**확장 기능을 업데이트했는데 이전 버전이 계속 실행됩니다.**
먼저 이전 버전을 언로드한 다음 새 버전을 로드하거나, Marginalia를 다시 시작하세요.
<a id="faq"></a>

## 자주 묻는 질문

**내가 쓴 글이 어딘가로 전송되나요?**
설정해 둔 추론 제공자에게만 전송됩니다. 각 부분의 프롬프트(그리고 토큰 계산 요청)가 해당 제공자의 API로 전달됩니다. 내 컴퓨터에서 실행하는 모델을 쓰면 아무것도 외부로 나가지 않습니다. Marginalia에는 원격 측정(텔레메트리)이 없습니다.

**어떤 모델을 쓰는 것이 좋을까요?**
좋은 소설을 쓰고 컨텍스트가 충분히 큰 모델이라면 무엇이든 괜찮습니다. 긴 책을 쓰려면 32 000 토큰 이상의 컨텍스트가 넉넉합니다. 같은 책으로 여러 모델을 써 보세요. 제공자를 바꾸는 것은 *정보* 탭에서 클릭 한 번이면 됩니다.

**여러 사람이 한 권의 책을 함께 작업할 수 있나요?**
아니요. 모든 책은 한 명의 사용자에게 속합니다. 다른 사용자는 책이 [공개](books/publishing.md)되었을 때 읽을 수 있습니다.

**Marginalia를 오프라인으로 사용할 수 있나요?**
네, 내 컴퓨터에서 실행하는 모델(llama.cpp, LM Studio, Ollama 등)을 쓰면 가능합니다. Marginalia 자체는 인터넷 연결이 필요하지 않습니다.

**Marginalia에서 내 책을 어떻게 꺼낼 수 있나요?**
*이야기* 탭의 설정 메뉴(⚙)에서 [이야기를 내보내면](books/export.md) 텍스트, HTML, Word, PDF, EPUB 형식으로 받을 수 있습니다.
모든 분기를 포함해 전부 보관하려면 [책 백업을 내보내세요](books/backups.md#exporting-and-importing) (JSON).
[뷰어](books/publishing.md)에서 읽을 수도 있습니다.

**휴대전화에서도 작동하나요?**
[뷰어](books/publishing.md)는 휴대전화에 맞게 만들어져 있고, Marginalia를 앱처럼 홈 화면에 추가할 수 있습니다
(브라우저 메뉴의 *Install app* / *Add to Home Screen*). 브라우저 창 너비가 768픽셀보다 좁으면 편집기에 [휴대전화 레이아웃](phone.md)이 적용됩니다. 이 레이아웃에는 Admin 페이지가 없고, 로어북 편집기는 간소화되어 있으며, 일부 확장 기능은 사용할 수 없습니다. 그래서 글을 쓰고 읽는 데 가장 적합하고, 설정과 관리는 더 큰 화면에서 하는 편이 쉽습니다.

**라이트 테마나 다른 언어를 쓸 수 있나요?**
둘 다 가능합니다. 언어 선택기 옆의 해/달 버튼으로 테마를 바꿀 수 있고(기본값은 다크), 언어 선택기에서는 일본어와 확장 기능이 제공하는 언어를 고를 수 있습니다([계정](account.md#theme) 참조).
