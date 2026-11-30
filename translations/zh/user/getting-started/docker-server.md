---
label: 服务器（Docker）
order: 90
---

# 服务器（Docker）

当多人使用 Marginalia，或者你想从其他设备打开它时，请将它作为服务器运行。每个用户都有自己的书籍、设定集、推理提供方和协议。

<a id="requirements"></a>

## 要求

- 带 Docker Compose 的 [Docker](https://docs.docker.com/get-docker/)
- Marginalia 需要约 1 GB 内存
- 若要通过互联网访问：一个域名和一个启用 HTTPS 的反向代理（见[下文](#https-and-reverse-proxy)）

<a id="install"></a>

## 安装

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
docker compose up -d
```

第一次执行 `docker compose up` 时会从源代码构建镜像，需要几分钟。之后 Marginalia 在端口 **8080** 上监听。打开 `http://<server>:8080` 并创建管理员账户（见[首次启动](first-start.md)）。

<a id="prebuilt-image"></a>

### 预构建镜像

除了从源代码构建，你也可以使用随每个版本发布的镜像（`linux/amd64` 和 `linux/arm64`）。在 `docker-compose.yml` 中，将 `build:` 部分替换为 `image:`：

```yaml
services:
  marginalia:
    image: ghcr.io/enerccio/marginalia:latest
```

`latest` 是最新发布版本，`edge` 是开发版本，`1.1.0`（或 `1.1`）用于固定某个版本。文件的其余部分保持不变。

<a id="configuration"></a>

## 配置

所有设置都在 `docker-compose.yml` 中：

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

| 设置 | 作用 |
|---|---|
| `ports` | `"8080:8080"` 将 Marginalia 发布到主机的 8080 端口。如果只应由同一主机上的反向代理访问它，请使用 `"127.0.0.1:8080:8080"`。 |
| `volumes` | `./data` 保存数据库、备份和扩展。请保留它，并将其纳入服务器备份。如果它不存在，会在首次启动时创建；启动时，容器会将其所有者设为 Marginalia 在容器内运行所用的用户（`jetty`），因此其中的文件在主机上属于该用户 ID。 |
| `-Xmx1g` | 最大内存。用户很多或书籍非常大时请调高（例如 `-Xmx2g`）。 |

修改文件后，用 `docker compose up -d` 使其生效。

<a id="environment-variables"></a>

### 环境变量

Marginalia 自身的设置是该服务的环境变量，写在 `JAVA_TOOL_OPTIONS` 旁边：

```yaml
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g
      - MARGINALIA_DEFAULT_LANGUAGE=ja
      - MARGINALIA_PERSISTENT_LOGIN_TTL=604800
      - MARGINALIA_TRUSTED_PROXIES=172.16.0.0/12
```

| 变量 | 默认值 | 作用 |
|---|---|---|
| `MARGINALIA_DATA` | `~/.marginalia`（镜像中为 `/var/marginalia/.marginalia`） | 存放数据库、备份、扩展以及用于加密 API 密钥的密钥的文件夹。只有在同时配置了匹配的卷（`./data:/your/folder`）时才可更改；容器会在启动时修正该文件夹的所有者。 |
| `MARGINALIA_DEFAULT_LANGUAGE` | `en` | 登录页面以及尚未选择语言的用户所用的语言（`en` 或 `ja`；此处不能使用扩展提供的语言）。 |
| `MARGINALIA_ALLOW_PERSISTENT_LOGIN` | `true` | `false` 会隐藏 *Save login*。 |
| `MARGINALIA_PERSISTENT_LOGIN_TTL` | `2592000` | 已保存登录的有效时长，以秒为单位（30 天）。 |
| `MARGINALIA_TRUSTED_PROXIES` | 空 | 其 `X-Forwarded-For` 标头会被信任的反向代理，见[下文](#https-and-reverse-proxy)。会替换 `-DtrustedProxies`。 |
| `MARGINALIA_COOKIE_NAMESPACE` | 空 | 加在 *Save login* Cookie 名称前面的名字，见[一台主机上运行多个应用](#several-applications-on-one-host)。设置它会使所有保存过登录的用户退出登录。 |
| `MARGINALIA_SESSION_COOKIE` | 镜像中为 `JSESSIONID_MARGINALIA`（镜像外为 `JSESSIONID`） | 会话 Cookie 的名称，见[一台主机上运行多个应用](#several-applications-on-one-host)。 |

同样的设置也可以通过 Java 选项 `-Dmarginalia.default-language=ja` 给出，其优先级高于环境变量。不合适的值（例如在秒数处填写文字，或填写未知语言）会使 Marginalia 无法启动；原因会记录在日志中。

<a id="https-and-reverse-proxy"></a>

## HTTPS 与反向代理

!!!danger 不要在互联网上使用明文 HTTP
密码和登录 Cookie 会随每个请求发送。使用明文 HTTP 时，传输途中的任何人都能读取它们。
请将 Marginalia 放在启用 HTTPS 的反向代理之后。
!!!

登录界面上的 *Save login* 选项同样需要 HTTPS：它的 Cookie 被标记为安全 Cookie，因此浏览器只在 HTTPS 连接上保留它们。

Marginalia 通过 WebSocket 连接更新页面，因此代理必须转发 WebSocket 升级请求。以下是 `marginalia.example.com` 的配置示例：

+++ Caddy
Caddy 会自动获取证书并转发 WebSocket。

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

登录失败会按用户和客户端地址进行限制（同一地址失败 30 次后，来自该地址的登录会被拒绝，拒绝时间逐渐增长，最长 15 分钟）。Marginalia 只信任你指定的代理发送的 `X-Forwarded-For` 标头：如果不指定，所有用户看起来都来自代理的地址，任何人累计 30 次失败都会让所有人暂时无法登录。请在代理配置中保留该标头（如上所示），并在 `docker-compose.yml` 的 `environment` 中设置 `MARGINALIA_TRUSTED_PROXIES=<address or range of the proxy>`。位于 Docker 主机上的代理是从 Docker 网络访问容器的，通常为 `172.16.0.0/12`；多个条目用逗号分隔。限制记录保存在内存中，重启 Marginalia 即可清除。

<a id="several-applications-on-one-host"></a>

### 一台主机上运行多个应用

浏览器按主机名保存 Cookie，**而不是按端口**：位于 `localhost:8080` 的 Marginalia 和位于 `localhost:8090` 的另一个程序（或同一域名下、同一代理之后的两个程序）会共享 `localhost` 的 Cookie。如果另一个程序也是 Java Web 应用（基于 Marginalia 平台构建的其他应用，或第二个 Marginalia），两者都会使用会话 Cookie `JSESSIONID`，每次访问其中一个都会使你从另一个退出登录。因此镜像将它的会话 Cookie 命名为 `JSESSIONID_MARGINALIA`。当你在一台主机上运行两个 Marginalia 容器时，请给第二个使用其他名称：`MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA2` 和 `MARGINALIA_COOKIE_NAMESPACE=second`（*Save login* Cookie）。为每个应用使用单独的主机名（`marginalia.example.com`、`other.example.com`）则无需任何设置即可避免此问题。

<a id="models-on-the-same-machine"></a>

## 同一台机器上的模型

在容器内部，`localhost` 指的是容器本身，而不是服务器。要使用运行在 Docker 主机上的模型服务器（llama.cpp、Ollama、LM Studio……），请在[推理提供方](../inference-providers.md)中使用地址 `http://host.docker.internal:<port>/v1`。在 Linux 上，请在 `docker-compose.yml` 的服务中添加以下内容：

```yaml
    extra_hosts:
      - "host.docker.internal:host-gateway"
```

模型服务器还必须监听容器能够访问到的地址，而不能只监听 `127.0.0.1`。

<a id="updating"></a>

## 更新

```sh
git pull
docker compose up -d --build
```

使用[预构建镜像](#prebuilt-image)时，请改用 `docker compose pull` 和 `docker compose up -d`。

新版本启动时会自动升级数据库。Marginalia 在更改数据库结构之前会保存一份[数据库副本](../administration/database-backups.md#copy-before-an-upgrade)，但你也应该先自己做一次[数据库备份](../administration/database-backups.md)。

<a id="automatic-updates"></a>

### 自动更新

仓库根目录下的 `rebuild.sh`（Linux、macOS）和 `rebuild.bat`（Windows）可以替你完成更新；你可以手动运行它们，也可以通过 cron 任务或计划任务运行。它们会拉取当前检出所在分支（无论是哪个分支）的远程内容，没有新内容时什么也不做（`--force` 则无论如何都会重新构建并重启，例如在修改 `docker-compose.yml` 之后使用）。否则，它们会执行 `git pull`，**在 Marginalia 继续运行的同时**构建[内置插件](#plugins)和镜像，然后停止容器，将插件 JAR 复制到 `data/extensions`（替换已安装的插件），并启动新版本。如果任何步骤失败，脚本会停止并显示消息；如果失败发生在拉取或构建阶段，旧版本仍在运行，下次运行时会重新构建。

`--stop-first` 会在构建之前先停止容器，适用于内存不足以同时运行应用和进行构建的服务器；这样在整个构建期间 Marginalia 都处于停止状态。

在 Linux 上完全不必手动运行这些脚本：安装了更新监视器后，管理员只需点一个按钮即可更新服务器，见[更新](../administration/updates.md)。

<a id="plugins"></a>

## 插件

Docker 镜像不包含[扩展](../extensions/index.md)，而扩展必须与应用从同一份源代码构建。为此你不需要安装 Java 或 Maven：`marginalia/plugins/docker-compose.yml` 会在容器中构建全部扩展，它先构建应用，再构建每个插件，并将 JAR 复制到 `marginalia/plugins/build`：

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

第一次构建需要几分钟（它会下载应用的依赖项）。然后将 JAR 复制到 `data/extensions` 并重启 Marginalia，或者在 *Admin → Extensions* 中加载它们（见[扩展](../administration/extensions.md)）。`rebuild.sh` / `rebuild.bat` 会替你完成复制，因此在使用这些脚本的服务器上，插件总是与应用一起更新。
<a id="health"></a>

## 健康检查

镜像带有 Docker 健康检查：`docker ps` 在 Marginalia 启动期间（最长两分钟）显示 `(health: starting)`，之后显示 `(healthy)`。当 `http://localhost:8080/health` 不再返回 `200` 时，状态为 `unhealthy`。Docker 不会自行重启不健康的容器；请把这个状态用于你的监控或自动修复工具。

`/health` 无需登录，因此监控工具或负载均衡器也可以使用它（经由代理时：`https://marginalia.example.com/health`）。当 Marginalia 正在运行且其数据库有响应时，它返回 `200` 和 `{"status":"UP"}`；在启动过程中或出现问题时，它返回 `503` 和 `{"status":"DOWN",...}`。除此之外它不显示任何内容（没有版本号，也没有详细信息）；原因请查看日志。

<a id="logs"></a>

## 日志

```sh
docker compose logs -f marginalia
```
