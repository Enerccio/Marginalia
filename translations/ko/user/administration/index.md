---
label: 관리
order: 910
icon: tools
---

# 관리

관리자는 Marginalia 설치 환경을 관리합니다. 사용자 계정, 데이터베이스 백업, 삭제된 데이터 정리, 업데이트, 확장 기능이 여기에 해당합니다. [처음 시작할 때](../getting-started/first-start.md) 만든 첫 번째 계정은 관리자이며, 다른 사용자도 관리자로 지정할 수 있습니다.

관리자 역시 자기 책을 가진 일반 사용자입니다. 다른 사용자의 책, 로어북, 설정은 볼 수 없고, 그 사용자들이 모두에게 공유한 로어북과 프로토콜만 볼 수 있습니다.

<a id="the-admin-page"></a>

## Admin 페이지

관리자에게는 작업 공간 아래쪽에 **Admin** 버튼이 있습니다. [휴대전화 레이아웃](../phone.md#administration)(너비가 768픽셀보다 좁은 창)에서는 서랍 메뉴의 **Admin** 탭입니다. 이 버튼은 다음 탭들이 있는 관리 페이지를 엽니다.

| 탭 | |
|---|---|
| **Users** | 계정을 만들고, 편집하고, 삭제하며, 사용자에게 [권한](permissions.md)을 부여합니다. [사용자](users.md)를 참고하세요. |
| **Database Backups** | 데이터베이스 전체를 필요할 때 또는 일정에 따라 백업하고 복원합니다. [데이터베이스 백업](database-backups.md)을 참고하세요. |
| **Cleanup** | 삭제된 데이터를 영구적으로 제거합니다. [정리](cleanup.md)를 참고하세요. |
| **Resource Files** | 더 이상 아무 곳에서도 쓰지 않는 리소스 파일을 찾아 ZIP으로 내려받고 디스크에서 삭제합니다. [리소스 파일](resource-files.md)을 참고하세요. |
| **Help assistant** | 매뉴얼을 바탕으로 질문에 답하는 채팅입니다. 모델, 프롬프트, 비용을 누가 부담할지를 정합니다. [도움말 도우미](help-assistant.md)를 참고하세요. |
| **Agents** | 에이전트나 그 사용자에게 자체 프롬프트가 없을 때 에이전트가 따르는 시스템 프롬프트와 압축 프롬프트입니다. 비워 두면 내장 프롬프트가 사용됩니다. 정보 아이콘에 있는 **Insert Default Template**은 내장 프롬프트를 채워 넣어 주므로 사본을 편집할 수 있습니다. 사용자가 에이전트로 무엇을 할 수 있는지는 각자의 [권한](permissions.md)에 따릅니다. **Agents may send messages to the webhooks of users** 항목도 있습니다. 에이전트가 사용자를 필요로 하는데 사용자가 애플리케이션을 닫아 둔 경우, 서버가 사용자가 설정에 입력한 주소를 호출합니다([자리에 없을 때](../agents.md#when-you-are-not-there)). 이런 동작이 허용되지 않는 환경에서는 끄세요. |
| **Statistics** | [글쓰기 통계](../books/statistics.md)를 아예 기록할지, 얼마나 오래 보관할지를 정하고, 특정 사용자 또는 모든 사용자의 통계를 지웁니다. [통계](statistics.md)를 참고하세요. |
| **Jobs** | 외부 AI에 요청한 모든 작업의 기록(누가, 언제, 어떤 호출을 했고, 어떻게 끝났는지), 오래된 항목을 직접 삭제하는 필터, 그리고 지금 실행 중인 작업을 보여 주는 `/jobs` 페이지입니다. [작업](jobs.md)을 참고하세요. |
| **GPUs** | 언어 모델과 이미지 서버, 음성 서버가 그래픽 카드 한 장을 함께 쓰는 경우를 위한 탭입니다. GPU, GPU 잠금(각 모델을 어떻게 불러오고 카드에서 어떻게 비우는지)과 잠금이 실행하는 단계, 각 GPU가 지금 보유하고 있는 것, 그리고 **Unload now**가 있습니다. [GPU](gpus.md)를 참고하세요. |
| **Update** | Docker 서버에서 실행 중인 버전, 서버가 따라가는 브랜치의 최신 버전, 그리고 Marginalia를 업데이트하고 다시 시작하는 버튼을 보여 줍니다. [업데이트](updates.md)를 참고하세요. |
| **API access** | 프로그램이 [HTTP API](../account.md#api-keys)에 로그인하는 방법을 정합니다. **API keys**, **Device login (OAuth)**(기본값은 꺼짐), **Every user may use the API** 여부(끄면 관리자와 *API access* 권한이 있는 사용자만 가능), 그리고 기기 토큰의 유효 기간(**Access token lifetime**, **Refresh token lifetime**)이 있습니다. 어떤 방식을 끄면 해당 키나 기기가 즉시 작동을 멈추고, 다시 켜면 되살아납니다. |
| **Extensions** | 확장 기능을 설치하고 제거합니다. [확장 기능 관리](extensions.md)를 참고하세요. |

![Admin 페이지의 Agents 탭](../../images/admin-agents.png)

![기기 로그인을 켠 상태의 Admin 페이지 API access 탭](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## 데이터 폴더

Marginalia가 저장하는 모든 것은 Marginalia를 실행하는 사용자의 홈 디렉터리에 있는 `.marginalia` 폴더에 들어 있습니다([Docker 구성](../getting-started/docker-server.md)에서는 호스트의 `./data`).

| 경로 | |
|---|---|
| `marginalia.sqlite`(`-wal`, `-shm` 포함) | 데이터베이스입니다. 사용자, 책, 로어북, 설정 등 모든 것이 들어 있습니다. |
| `secret.key` | 데이터베이스에 있는 API 키를 암호화하는 키입니다. 처음 시작할 때 만들어지며 소유자만 읽을 수 있습니다(Linux와 macOS). 이 키가 없으면 저장된 API 키를 읽을 수 없습니다. 컴퓨터의 다른 사용자가 읽을 수 있는 상태라면 로그에 `chmod 600 secret.key`라고 표시됩니다. |
| `db-backups/` | [데이터베이스 백업](database-backups.md)입니다. |
| `data/<login>/backups/manuscripts/<book id>/` | 각 사용자의 [책 백업](../books/backups.md)입니다. |
| `extensions/` | 설치된 [확장 기능](extensions.md)의 JAR 파일입니다. |
| `update/` | Marginalia와 Docker 서버의 [업데이트 감시기](updates.md#setting-up-the-watcher)가 서로 주고받는 데 쓰는 파일입니다. 상태, 마지막 업데이트의 로그, 요청이 들어 있습니다. |
| `agent-workspaces/<agent id>/` | [에이전트](../agents.md#the-working-copy)의 파일입니다(실행과 실행 사이에 에이전트가 보관하는 메모와 보고서). |
| `agent-runs/<run id>/` | 에이전트 실행이 보관하는 것들입니다. 책의 시작 상태(변경 사항을 보여 주기 위한 것으로, 작업 사본과 함께 제거됨), 체크포인트, 발견 사항(정리 작업에서 해당 실행이 완전히 삭제될 때 제거됨)이 있습니다. |
| `desktop/logs/` | [데스크톱 앱](../getting-started/desktop-app.md)의 로그입니다. |

설치 환경 전체를 백업하려면 Marginalia를 중지하고 이 폴더를 복사하세요(`secret.key` 포함). 실행 중일 때는 데이터베이스에는 [데이터베이스 백업](database-backups.md)을 사용하세요. 책 백업과 확장 기능은 일반 파일이므로 언제든지 복사할 수 있습니다.
