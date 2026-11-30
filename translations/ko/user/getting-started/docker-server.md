---
label: 서버(Docker)
order: 90
---

# 서버(Docker)

여러 사람이 함께 쓰거나 다른 기기에서도 열고 싶다면 Marginalia를 서버로 실행하세요. 사용자마다 자신의 책, 로어북, 추론 제공자, 프로토콜을 따로 갖습니다.

<a id="requirements"></a>

## 요구 사항

- Docker Compose가 포함된 [Docker](https://docs.docker.com/get-docker/)
- Marginalia용 메모리 약 1 GB
- 인터넷을 통해 접속하려면: 도메인과 HTTPS를 지원하는 리버스 프록시([아래](#https-and-reverse-proxy) 참고)

<a id="install"></a>

## 설치

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
docker compose up -d
```

처음 `docker compose up`를 실행하면 소스에서 이미지를 빌드하므로 몇 분 정도 걸립니다. 그러면 Marginalia가 **8080** 포트에서 접속을 기다립니다. `http://<server>:8080`를 열고 관리자 계정을 만드세요([처음 시작하기](first-start.md) 참고).

<a id="prebuilt-image"></a>

### 미리 빌드된 이미지

소스에서 빌드하는 대신 릴리스마다 함께 게시되는 이미지(`linux/amd64` 및 `linux/arm64`)를 사용할 수 있습니다.
`docker-compose.yml`에서 `build:` 블록을 `image:`로 바꾸세요.

```yaml
services:
  marginalia:
    image: ghcr.io/enerccio/marginalia:latest
```

`latest`는 가장 최신 릴리스, `edge`는 개발 버전이며, `1.1.0`(또는 `1.1`)는 특정 릴리스에 고정합니다. 파일의 나머지 부분은 그대로 둡니다.

<a id="configuration"></a>

## 설정

모든 설정은 `docker-compose.yml`에서 합니다.

```yaml
services:
  marginalia:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: marginalia-app
    restart: unless-stopped
    ports:
      - "8080:8080"
    volumes:
      - ./data:/var/marginalia/.marginalia
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/var/marginalia/.marginalia/heapdump.hprof
```

| 설정 | 하는 일 |
|---|---|
| `ports` | `"8080:8080"`은 Marginalia를 호스트의 8080 포트에 공개합니다. 같은 호스트의 리버스 프록시만 접속하게 하려면 `"127.0.0.1:8080:8080"`을 사용하세요. |
| `volumes` | `./data`에는 데이터베이스, 백업, 확장 기능이 들어 있습니다. 이 폴더는 잘 보관하고 서버 백업에도 포함하세요. 폴더가 없으면 처음 시작할 때 만들어집니다. 컨테이너는 시작할 때 이 폴더의 소유자를 컨테이너 안에서 Marginalia를 실행하는 사용자(`jetty`)로 바꾸므로, 그 안의 파일은 호스트에서 해당 사용자 ID의 소유가 됩니다. |
| `-Xmx1g` | 최대 메모리입니다. 사용자가 많거나 책이 아주 크면 늘리세요(예: `-Xmx2g`). |

파일을 수정한 뒤에는 `docker compose up -d`로 적용하세요.

<a id="environment-variables"></a>

### 환경 변수

Marginalia 자체의 설정은 서비스의 환경 변수이며, `JAVA_TOOL_OPTIONS` 옆에 적습니다.

```yaml
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g
      - MARGINALIA_DEFAULT_LANGUAGE=ja
      - MARGINALIA_PERSISTENT_LOGIN_TTL=604800
      - MARGINALIA_TRUSTED_PROXIES=172.16.0.0/12
```

| 변수 | 기본값 | 하는 일 |
|---|---|---|
| `MARGINALIA_DATA` | `~/.marginalia`(이미지에서는 `/var/marginalia/.marginalia`) | 데이터베이스, 백업, 확장 기능, 그리고 API 키를 암호화하는 키가 있는 폴더입니다. 그에 맞는 볼륨(`./data:/your/folder`)을 함께 지정할 때만 바꾸세요. 컨테이너는 시작할 때 이 폴더의 소유자를 바로잡습니다. |
| `MARGINALIA_DEFAULT_LANGUAGE` | `en` | 로그인 페이지와, 언어를 선택하지 않은 사용자에게 적용되는 언어입니다(`en` 또는 `ja`. 확장 기능이 제공하는 언어는 여기에 쓸 수 없습니다). |
| `MARGINALIA_ALLOW_PERSISTENT_LOGIN` | `true` | `false`로 지정하면 *Save login*이 숨겨집니다. |
| `MARGINALIA_PERSISTENT_LOGIN_TTL` | `2592000` | 저장한 로그인이 유지되는 기간이며 초 단위입니다(30일). |
| `MARGINALIA_TRUSTED_PROXIES` | 비어 있음 | `X-Forwarded-For` 헤더를 신뢰할 리버스 프록시입니다. [아래](#https-and-reverse-proxy)를 참고하세요. `-DtrustedProxies`를 대신합니다. |
| `MARGINALIA_COOKIE_NAMESPACE` | 비어 있음 | *Save login* 쿠키 이름 앞에 붙일 이름입니다. [한 호스트에서 여러 애플리케이션 실행](#several-applications-on-one-host)을 참고하세요. 이 값을 설정하면 로그인을 저장했던 모든 사용자가 로그아웃됩니다. |
| `MARGINALIA_SESSION_COOKIE` | 이미지에서는 `JSESSIONID_MARGINALIA`(이미지 밖에서는 `JSESSIONID`) | 세션 쿠키의 이름입니다. [한 호스트에서 여러 애플리케이션 실행](#several-applications-on-one-host)을 참고하세요. |

같은 설정을 Java 옵션 `-Dmarginalia.default-language=ja`로도 지정할 수 있으며, 이 옵션이 환경 변수보다 우선합니다. 맞지 않는 값(초를 적을 자리에 글자를 넣거나 알 수 없는 언어를 지정하는 등)이 있으면 Marginalia가 시작되지 않으며, 그 이유는 로그에 남습니다.

<a id="https-and-reverse-proxy"></a>

## HTTPS와 리버스 프록시

!!!danger 인터넷에서 일반 HTTP를 사용하지 마세요
비밀번호와 로그인 쿠키는 요청할 때마다 함께 전송됩니다. 일반 HTTP를 쓰면 중간 경로에 있는 누구나 이를 읽을 수 있습니다.
Marginalia는 HTTPS를 지원하는 리버스 프록시 뒤에 두세요.
!!!

로그인 화면의 *Save login* 옵션에도 HTTPS가 필요합니다. 이 쿠키는 보안(secure) 쿠키로 표시되므로 브라우저는 HTTPS 연결에서만 보관합니다.

Marginalia는 WebSocket 연결로 페이지를 갱신하므로, 프록시가 WebSocket 업그레이드를 전달해야 합니다. 다음은 `marginalia.example.com`에 대한 예시입니다.

+++ Caddy
Caddy는 인증서를 알아서 발급받고 WebSocket도 자동으로 전달합니다.

```
marginalia.example.com {
    reverse_proxy localhost:8080
}
```
+++ nginx
```nginx
server {
    listen 443 ssl;
    server_name marginalia.example.com;

    ssl_certificate     /etc/letsencrypt/live/marginalia.example.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/marginalia.example.com/privkey.pem;

    client_max_body_size 100m;   # uploads of backups and extensions

    location / {
        proxy_pass http://127.0.0.1:8080;
        proxy_http_version 1.1;
        proxy_set_header Upgrade $http_upgrade;
        proxy_set_header Connection "upgrade";
        proxy_set_header Host $host;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        proxy_read_timeout 1h;   # long generations keep the connection open
    }
}
```
+++

로그인에 실패하면 사용자별, 클라이언트 주소별로 시도가 제한됩니다(한 주소에서 30번 실패하면 그 주소의 로그인이 점점 더 긴 시간 동안, 최대 15분까지 거부됩니다). Marginalia는 직접 지정한 프록시의 `X-Forwarded-For` 헤더만 신뢰합니다. 지정하지 않으면 모든 사용자가 프록시 주소에서 접속하는 것처럼 보이므로, 누구든 30번 실패하면 한동안 모두가 차단됩니다. 프록시 설정에 위와 같이 이 헤더를 유지하고, `docker-compose.yml`의 `environment`에 `MARGINALIA_TRUSTED_PROXIES=<address or range of the proxy>`를 설정하세요. Docker 호스트에 있는 프록시는 Docker 네트워크를 거쳐 컨테이너에 접속하며, 보통 `172.16.0.0/12`입니다. 항목이 여러 개면 쉼표로 구분합니다. 시도 제한 기록은 메모리에 보관되므로 Marginalia를 다시 시작하면 지워집니다.

<a id="several-applications-on-one-host"></a>

### 한 호스트에서 여러 애플리케이션 실행

브라우저는 쿠키를 **포트별이 아니라** 호스트 이름별로 보관합니다. 따라서 `localhost:8080`의 Marginalia와 `localhost:8090`의 다른 프로그램(또는 한 프록시 뒤에서 같은 도메인을 쓰는 두 프로그램)은 `localhost`의 쿠키를 공유합니다. 다른 프로그램도 Java 웹 애플리케이션이라면(Marginalia의 플랫폼으로 만든 다른 애플리케이션이나 두 번째 Marginalia), 둘 다 세션 쿠키 `JSESSIONID`를 사용하게 되어 한쪽에 접속할 때마다 다른 쪽에서 로그아웃됩니다. 그래서 이미지는 세션 쿠키 이름을 `JSESSIONID_MARGINALIA`로 지정합니다. 한 호스트에서 Marginalia 컨테이너 두 개를 실행할 때는 두 번째 컨테이너에 다른 이름을 지정하세요. `MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA2`와 `MARGINALIA_COOKIE_NAMESPACE=second`(*Save login* 쿠키)입니다. 각각 별도의 호스트 이름(`marginalia.example.com`, `other.example.com`)을 쓰면 별다른 설정 없이도 이 문제를 피할 수 있습니다.

<a id="models-on-the-same-machine"></a>

## 같은 컴퓨터의 모델

컨테이너 안에서 `localhost`는 서버가 아니라 컨테이너 자신입니다. Docker 호스트에서 실행 중인 모델 서버(llama.cpp, Ollama, LM Studio 등)를 사용하려면 [추론 제공자](../inference-providers.md)에 `http://host.docker.internal:<port>/v1` 주소를 입력하세요. Linux에서는 `docker-compose.yml`의 서비스에 다음을 추가하세요.

```yaml
    extra_hosts:
      - "host.docker.internal:host-gateway"
```

모델 서버도 `127.0.0.1`뿐 아니라 컨테이너가 접속할 수 있는 주소에서 접속을 받아야 합니다.

<a id="updating"></a>

## 업데이트

```sh
git pull
docker compose up -d --build
```

[미리 빌드된 이미지](#prebuilt-image)를 사용한다면 대신 `docker compose pull`와 `docker compose up -d`를 실행하세요.

새 버전이 시작될 때 데이터베이스는 자동으로 업그레이드됩니다. Marginalia는 데이터베이스 구조를 바꾸기 전에 [데이터베이스 사본](../administration/database-backups.md#copy-before-an-upgrade)을 저장하지만, 그래도 먼저 직접 [데이터베이스 백업](../administration/database-backups.md)을 만들어 두세요.

<a id="automatic-updates"></a>

### 자동 업데이트

저장소 루트에 있는 `rebuild.sh`(Linux, macOS)와 `rebuild.bat`(Windows)가 업데이트를 대신 해 줍니다. 직접 실행하거나 cron 작업 또는 예약된 작업으로 실행하세요. 이 스크립트는 체크아웃이 현재 있는 브랜치(어느 브랜치든)의 원격 저장소를 가져오며, 새로운 내용이 없으면 아무것도 하지 않습니다(`--force`는 그래도 다시 빌드하고 다시 시작합니다. 예를 들어 `docker-compose.yml`를 수정한 뒤에 사용합니다). 새로운 내용이 있으면 `git pull`를 실행하고, **Marginalia가 계속 실행되는 동안** [번들 플러그인](#plugins)과 이미지를 빌드한 다음, 컨테이너를 중지하고, 플러그인 JAR 파일을 `data/extensions`에 복사해(설치된 파일을 대체합니다) 새 버전을 시작합니다. 어느 단계든 실패하면 스크립트는 메시지를 표시하고 멈춥니다. 실패한 단계가 pull이나 빌드라면 이전 버전이 계속 실행 중이며, 다음에 스크립트를 실행할 때 다시 빌드합니다.

`--stop-first`는 빌드 전에 컨테이너를 중지합니다. 애플리케이션 실행과 빌드를 동시에 감당할 메모리가 없는 서버를 위한 것이며, 이 경우 빌드하는 내내 Marginalia를 사용할 수 없습니다.

Linux에서는 스크립트를 직접 실행하지 않아도 됩니다. 업데이트 감시 프로그램(update watcher)을 설치해 두면 관리자가 버튼 하나로 서버를 업데이트할 수 있습니다. [업데이트](../administration/updates.md)를 참고하세요.

<a id="plugins"></a>

## 플러그인

Docker 이미지에는 [확장 기능](../extensions/index.md)이 들어 있지 않으며, 확장 기능은 애플리케이션과 같은 소스에서 빌드해야 합니다. 이를 위해 Java나 Maven을 설치할 필요는 없습니다. `marginalia/plugins/docker-compose.yml`가 컨테이너 안에서 모든 확장 기능을 빌드합니다. 먼저 애플리케이션을 빌드한 다음 모든 플러그인을 빌드하고, JAR 파일을 `marginalia/plugins/build`에 복사합니다.

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

첫 빌드는 애플리케이션의 의존성을 내려받기 때문에 몇 분 걸립니다. 그런 다음 JAR 파일을 `data/extensions`에 복사하고 Marginalia를 다시 시작하거나, *Admin → Extensions*에서 불러오세요([확장 기능](../administration/extensions.md) 참고). `rebuild.sh` / `rebuild.bat`가 이 복사를 대신 해 주므로, 이 스크립트를 사용하는 서버에서는 플러그인이 항상 애플리케이션과 함께 업데이트됩니다.
<a id="health"></a>

## 상태 확인

이미지에는 Docker 상태 확인(health check)이 들어 있습니다. `docker ps`은(는) Marginalia가 시작되는 동안(최대 2분) `(health: starting)`을(를) 표시하고, 그 뒤에는 `(healthy)`을(를) 표시합니다. `http://localhost:8080/health`이(가) `200`(으)로 응답하지 않게 되면 `unhealthy` 상태가 됩니다. Docker는 비정상(unhealthy) 컨테이너를 스스로 다시 시작하지 않으므로, 이 상태는 모니터링이나 자동 복구 도구에 활용하세요.

`/health`은(는) 로그인이 필요 없으므로 모니터링 도구나 로드 밸런서에서도 사용할 수 있습니다(프록시를 거치는 경우: `https://marginalia.example.com/health`). Marginalia가 실행 중이고 데이터베이스가 응답하면 `200`과(와) `{"status":"UP"}`(으)로 응답하고, 시작 중이거나 문제가 있으면 `503`과(와) `{"status":"DOWN",...}`(으)로 응답합니다. 그 밖의 정보(버전이나 세부 사항)는 보여 주지 않으며, 원인은 로그에 남습니다.

<a id="logs"></a>

## 로그

```sh
docker compose logs -f marginalia
```
