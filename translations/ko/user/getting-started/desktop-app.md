---
label: 데스크톱 앱
order: 100
---

# 데스크톱 앱

데스크톱 앱은 컴퓨터 한 대에서 쓰는 독립 실행형 Marginalia입니다. 자체 Java 런타임과 서버를 갖추고 있고, 내 컴퓨터에서만 접속을 받으며, 기본 브라우저에서 열립니다.

<a id="download"></a>

## 다운로드

[릴리스 페이지](https://github.com/Enerccio/Marginalia/releases)에서 사용 중인 시스템에 맞는 설치 프로그램이나 압축 파일을 내려받으세요. 시스템마다 네 가지 버전이 배포됩니다.

| 파일 | 내용 |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | 설치 프로그램: Linux(Debian, Ubuntu 및 파생 배포판)는 `.deb`, macOS는 `.dmg`, Windows는 `.msi` |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | **모든 기본 제공 [플러그인](../extensions/index.md)**이 미리 설치된 같은 설치 프로그램(아래 참조) |
| `marginalia-<version>-<os>-<arch>-app` | 앱: macOS는 `Marginalia.app`, Windows는 `Marginalia.exe`, Linux는 `bin/Marginalia` |
| `marginalia-<version>-<os>-<arch>` | 스크립트로 실행하는 포터블 폴더. 명령줄 [옵션](#options) 지원 |

Windows x64, macOS(Apple Silicon 및 Intel), Linux(x64 및 arm64)용 빌드가 제공됩니다. 파일 이름의 `<arch>` 부분은 64비트 Intel·AMD 프로세서(Windows, Intel macOS, Linux)용이면 `x86_64`, ARM(Apple Silicon, Linux arm64)용이면 `aarch64`입니다.

**다운로드 확인하기(선택 사항).** 모든 파일은 GitHub의 증명(attestation)을 받습니다. 이는 Marginalia 저장소의 자체 빌드가 어느 커밋에서 그 파일을 만들었는지를 담은 서명된 기록입니다. [GitHub 명령줄 도구](https://cli.github.com/)를 사용해 확인할 수 있습니다.

```sh
gh attestation verify marginalia-1.11.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

빌드가 만든 것과 정확히 같은 파일이면 *Verification succeeded*라고 표시되고, 변경된 파일이면 실패합니다.

<a id="install-and-start"></a>

## 설치하고 시작하기

+++ macOS
설치 프로그램을 쓰는 경우: `.dmg` 파일을 열고 *Marginalia*를 *Applications*로 끌어다 놓습니다. 압축 파일을 쓰는 경우:

1. 압축을 풀고 `Marginalia.app` 항목을 *Applications*로 옮깁니다.
2. 앱을 엽니다. 이 앱은 개발자의 서명이 되어 있습니다. 릴리스가 Apple의 공증까지 받은 경우에는 `.dmg` 파일이 아무것도 묻지 않고 열립니다. 그렇지 않은 경우(이전 릴리스이거나 공증을 받지 않은 릴리스)에는 macOS가 처음 실행할 때 열기를 거부합니다. *System Settings → Privacy & Security*를 열고 Marginalia에 관한 메시지까지 아래로 스크롤한 다음 *Open Anyway*를 클릭하거나, 다음 명령을 실행하세요.

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
설치 프로그램을 쓰는 경우: `.msi` 파일을 실행합니다. 현재 사용자용으로 설치되며(관리자 권한 불필요), 시작 메뉴와 바탕 화면에 Marginalia가 추가됩니다. 더 새로운 `.msi` 파일을 실행하면 설치된 버전이 업그레이드됩니다(데이터는 `.marginalia`에 그대로 남습니다). 압축 파일을 쓰는 경우:

1. 압축을 풉니다.
2. `Marginalia\Marginalia.exe` 파일을 실행합니다.
3. SmartScreen이 알 수 없는 게시자라고 경고할 수 있습니다. *More info* → *Run anyway*를 클릭하세요.
+++ Linux
`.deb` 파일을 쓰는 경우(Debian, Ubuntu 및 파생 배포판):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

`/opt/marginalia`에 설치되고 애플리케이션 메뉴에 *Marginalia*가 추가됩니다. 제거하려면 `sudo apt remove marginalia` 명령을 사용합니다(`~/.marginalia`의 데이터는 남습니다). 압축 파일을 쓰는 경우:

1. 압축을 풉니다.
2. `Marginalia/bin/Marginalia` 파일을 실행합니다.
+++ 포터블 폴더
1. 압축을 풉니다.
2. `bin/marginalia` 파일을 실행합니다(Windows에서는 `bin\marginalia.bat`).
+++

시작하는 데 몇 초 정도 걸립니다. 그러면 브라우저의 `http://127.0.0.1:8765` 주소에서 Marginalia가 열리고 [첫 실행](first-start.md) 대화 상자가 표시됩니다.

<a id="installer-with-the-plugins"></a>

### 플러그인이 포함된 설치 프로그램

**full** 설치 프로그램(파일 이름에 `-full` 포함)은 같은 앱이며, Marginalia에 속한 모든 플러그인(Anthropic 및 Google 제공자, Reviewer, Beta Readers, Side Query, Arc Outline, 생성기 등)을 함께 제공합니다. Marginalia를 처음 시작하면 플러그인이 `~/.marginalia/extensions`에 복사되고 *Admin → Extensions*에 나타납니다. 일반 설치 프로그램을 쓰면 그곳에서 직접 하나씩 설치해야 합니다.

- 플러그인은 한 번만 설치됩니다. *Admin → Extensions*에서 제거하면 Marginalia를 새 버전으로 업데이트한 뒤에도 제거된 상태가 유지됩니다(새 버전은 더 새로운 플러그인을 가져와 기존 플러그인 옆에 두며, Marginalia는 가장 새로운 것을 사용하고 이전 JAR 파일은 `extensions/old-versions`에 보관합니다). 업데이트에서 새로 추가된 플러그인은 설치됩니다.
- 일반 버전 위에 full 설치 프로그램을 설치해도(또는 그 반대로 해도) 데이터와 설정은 유지되며, 모든 업데이트에서도 마찬가지입니다.
- 일반 설치 프로그램은 플러그인을 제거하지 않습니다. 직접 설치한 플러그인은 절대 건드리지 않습니다.

<a id="tray-icon"></a>

## 트레이 아이콘

Marginalia는 실행 중인 동안 시스템 트레이(macOS에서는 메뉴 막대)에 아이콘(여백에 작은 분기 트리가 있는 원고 페이지)을 표시합니다. 아이콘 메뉴에는 두 가지 항목이 있습니다.

- **Open Marginalia** - 예를 들어 탭을 닫은 뒤에 브라우저에서 Marginalia를 다시 엽니다.
- **Quit Marginalia** - 서버를 중지합니다. 브라우저 탭을 닫는 것만으로는 Marginalia가 중지되지 않습니다.

앱이 이미 실행 중일 때 다시 시작하면 브라우저에서 열기만 합니다.

![트레이 아이콘과 메뉴](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## 데이터가 저장되는 위치

| 항목 | 위치 |
|---|---|
| 데이터베이스, 백업, 확장 | `~/.marginalia` (Windows에서는 `%USERPROFILE%\.marginalia`) |
| 로그 | `~/.marginalia/desktop/logs/marginalia.log` (이전 실행의 로그는 `marginalia.log.1`로 보관) |

Marginalia를 다른 컴퓨터로 옮기려면 종료한 뒤 `.marginalia` 폴더를 복사하세요(저장된 API 키를 복호화하는 `secret.key` 파일도 함께). 큰 변경을 하기 전에는 [데이터베이스 백업](../administration/database-backups.md)을 만들어 두세요.

<a id="options"></a>

## 옵션

포터블 실행 스크립트는 다음 옵션을 지원합니다.

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning 다른 주소
`--host 0.0.0.0`(또는 다른 주소)를 사용하면 네트워크에서 암호화되지 않은 HTTP로 Marginalia에 접속할 수 있게 됩니다. 다른 기기에서 접속하려면 대신 HTTPS 뒤에 둔 [서버](docker-server.md)를 사용하세요.
!!!

<a id="updating"></a>

## 업데이트

Marginalia를 종료하고 앱(또는 포터블 폴더)을 새 버전으로 교체한 다음 다시 시작하세요. 데이터는 `.marginalia`에 남아 있으며 처음 시작할 때 자동으로 업그레이드됩니다. 데이터베이스 구조가 바뀌기 전에 Marginalia는 `db-backups`에 [데이터베이스 사본](../administration/database-backups.md#copy-before-an-upgrade)을 저장합니다. 확장은 특정 Marginalia 버전에 맞춰 빌드되므로 함께 업데이트하세요([확장 관리](../administration/extensions.md) 참조).

<a id="uninstalling"></a>

## 제거

앱 또는 폴더를 삭제하세요. 데이터까지 지우려면 `.marginalia` 폴더도 삭제하세요.
