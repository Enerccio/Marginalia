---
label: 데스크톱 앱
order: 100
---

# 데스크톱 앱

데스크톱 앱은 컴퓨터 한 대에서 쓰도록 만든 독립 실행형 Marginalia입니다. 자체 Java 런타임과 서버가 함께 들어 있고, 사용자의 컴퓨터에서만 접속을 받으며, 기본 브라우저에서 열립니다.

<a id="download"></a>

## 다운로드

[릴리스 페이지](https://github.com/Enerccio/Marginalia/releases)에서 사용하는 시스템에 맞는 설치 프로그램이나 압축 파일을 내려받으세요. 시스템마다 네 가지 형태로 배포됩니다.

| 파일 | 내용 |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | 설치 프로그램: Linux(Debian, Ubuntu 및 파생 배포판)는 `.deb`, macOS는 `.dmg`, Windows는 `.msi` |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | 같은 설치 프로그램에 **내장된 [플러그인](../extensions/index.md)을 모두** 미리 설치한 것(아래 참고) |
| `marginalia-<version>-<os>-<arch>-app` | 앱: macOS는 `Marginalia.app`, Windows는 `Marginalia.exe`, Linux는 `bin/Marginalia` |
| `marginalia-<version>-<os>-<arch>` | 스크립트로 실행하는 휴대용 폴더이며, 명령줄 [옵션](#options)을 쓸 수 있습니다 |

빌드는 Windows x64, macOS(Apple Silicon 및 Intel), Linux(x64 및 arm64)용으로 제공됩니다. 파일 이름의 `<arch>`는 64비트 Intel 및 AMD 프로세서(Windows, macOS Intel, Linux)에서는 `x86_64`, ARM(Apple Silicon, Linux arm64)에서는 `aarch64`입니다.

**다운로드 확인(선택).** 모든 파일은 GitHub의 증명(attestation)을 받습니다. 이는 Marginalia 저장소 자체의 빌드가 어느 커밋에서 그 파일을 만들었는지 보여 주는 서명된 기록입니다. [GitHub 명령줄 도구](https://cli.github.com/)로 확인합니다.

```sh
gh attestation verify marginalia-1.12.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

빌드가 만든 그대로의 파일이면 *Verification succeeded*가 표시되고, 변경된 파일이면 실패합니다.

<a id="install-and-start"></a>

## 설치와 시작

+++ macOS
설치 프로그램을 쓰는 경우: `.dmg`을 열고 *Marginalia*를 *Applications*로 끌어다 놓습니다. 압축 파일을 쓰는 경우:

1. 압축 파일을 풀고 `Marginalia.app`을 *Applications*로 옮깁니다.
2. 앱을 엽니다. 앱은 개발자가 서명한 것입니다. 릴리스가 Apple의 공증(notarization)까지 받았다면 `.dmg`은 아무 질문 없이 열립니다. 그렇지 않은 경우(이전 릴리스이거나 공증을 받지 않은 릴리스) macOS가 처음에는 열기를 거부합니다. *System Settings → Privacy & Security*를 열고 아래로 스크롤해 Marginalia에 관한 메시지를 찾아 *Open Anyway*를 클릭하거나, 다음 명령을 실행하세요.

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
설치 프로그램을 쓰는 경우: `.msi`을 실행합니다. 현재 사용자용으로 설치되므로(관리자 권한이 필요 없습니다) 시작 메뉴와 바탕 화면에 Marginalia가 추가되고, 더 새로운 `.msi`을 실행하면 설치된 버전이 업그레이드됩니다(데이터는 `.marginalia`에 그대로 남습니다). 압축 파일을 쓰는 경우:

1. 압축 파일을 풉니다.
2. `Marginalia\Marginalia.exe`을 실행합니다.
3. SmartScreen이 알 수 없는 게시자라고 경고할 수 있습니다. *More info* → *Run anyway*를 클릭하세요.
+++ Linux
`.deb`을 쓰는 경우(Debian, Ubuntu 및 파생 배포판):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

`/opt/marginalia`에 설치되고 애플리케이션 메뉴에 *Marginalia*가 추가됩니다. `sudo apt remove marginalia`으로 제거할 수 있습니다(`~/.marginalia`의 데이터는 남습니다). 압축 파일을 쓰는 경우:

1. 압축 파일을 풉니다.
2. `Marginalia/bin/Marginalia`을 실행합니다.
+++ Portable folder
1. 압축 파일을 풉니다.
2. `bin/marginalia`을 실행합니다(Windows에서는 `bin\marginalia.bat`).
+++

시작하는 데 몇 초가 걸립니다. 그러면 Marginalia가 브라우저에서 `http://127.0.0.1:8765` 주소로 열리고 [첫 시작](first-start.md) 대화상자가 나타납니다.

<a id="installer-with-the-plugins"></a>

### 플러그인이 포함된 설치 프로그램

**전체** 설치 프로그램(파일 이름의 `-full`)은 같은 앱이며, Marginalia에 포함된 모든 플러그인(Anthropic 및 Google 제공자, Reviewer, Beta Readers, Side Query, Arc Outline, 각종 생성기 등)이 함께 들어 있습니다. Marginalia를 처음 시작할 때 플러그인이 `~/.marginalia/extensions`에 복사되고 *Admin → Extensions*에 나타납니다. 일반 설치 프로그램에서는 그곳에서 플러그인을 하나씩 직접 설치해야 합니다.

- 플러그인은 한 번만 설치됩니다. *Admin → Extensions*에서 제거하면 Marginalia를 새 버전으로 업데이트한 뒤에도 제거된 상태로 유지됩니다(업데이트하면 더 새로운 플러그인이 함께 들어와 기존 플러그인 옆에 놓이며, Marginalia는 가장 새로운 것을 사용하고 이전 JAR는 `extensions/old-versions`에 남겨 둡니다). 업데이트에서 새로 추가된 플러그인은 설치됩니다.
- 일반 설치 프로그램 위에 전체 설치 프로그램을 설치하거나(또는 그 반대로 설치해도) 데이터와 설정은 그대로 유지되며, 모든 업데이트도 마찬가지입니다.
- 일반 설치 프로그램은 플러그인을 제거하지 않습니다. 직접 설치한 플러그인은 절대 건드리지 않습니다.

<a id="tray-icon"></a>

## 트레이 아이콘

Marginalia가 실행되는 동안 시스템 트레이(macOS에서는 메뉴 막대)에 아이콘(여백에 작은 분기 트리가 있는 원고 페이지)이 표시됩니다. 아이콘 메뉴에는 두 가지 항목이 있습니다.

- **Open Marginalia** - 예를 들어 탭을 닫은 뒤에 Marginalia를 브라우저에서 다시 엽니다.
- **Quit Marginalia** - 서버를 중지합니다. 브라우저 탭을 닫아도 Marginalia는 중지되지 않습니다.

앱이 이미 실행 중일 때 다시 시작하면 브라우저에서 열기만 합니다.

![트레이 아이콘과 메뉴](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## 데이터 위치

| 항목 | 위치 |
|---|---|
| 데이터베이스, 백업, 확장 기능 | `~/.marginalia`(Windows에서는 `%USERPROFILE%\.marginalia`) |
| 로그 | `~/.marginalia/desktop/logs/marginalia.log`(이전 실행의 로그는 `marginalia.log.1`로 보관됩니다) |

Marginalia를 다른 컴퓨터로 옮기려면 Marginalia를 종료하고 `.marginalia` 폴더를 `secret.key`(저장된 API 키를 복호화하는 파일)와 함께 복사하세요. 큰 변경을 하기 전에는 [데이터베이스 백업](../administration/database-backups.md)을 만들어 두세요.

<a id="options"></a>

## 옵션

휴대용 실행 파일은 다음 옵션을 받습니다.

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning 다른 주소
`--host 0.0.0.0`(또는 다른 주소)를 쓰면 Marginalia가 일반 HTTP로 네트워크에서 접근 가능해집니다. 다른 기기에서 접속하려면 HTTPS 뒤에서 동작하는 [서버](docker-server.md) 방식을 쓰세요.
!!!

<a id="updating"></a>

## 업데이트

Marginalia를 종료하고, 앱(또는 휴대용 폴더)을 새 버전으로 교체한 다음 다시 시작하세요. 데이터는 `.marginalia`에 그대로 남아 있으며 첫 시작 때 자동으로 업그레이드됩니다. 데이터베이스 구조가 바뀌기 전에 Marginalia는 [사본](../administration/database-backups.md#copy-before-an-upgrade)을 `db-backups`에 저장합니다. 확장 기능은 특정 Marginalia 버전용으로 만들어지므로 함께 업데이트하세요([확장 기능 관리](../administration/extensions.md) 참고).

<a id="uninstalling"></a>

## 제거

앱 또는 폴더를 삭제하세요. 데이터까지 지우려면 `.marginalia` 폴더도 삭제하세요.
