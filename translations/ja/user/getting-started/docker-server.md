---
label: サーバー（Docker）
order: 90
---

# サーバー（Docker）

複数の人が使う場合や、他の端末から開きたい場合は、Marginalia をサーバーとして動かします。ユーザーごとに、それぞれ専用の本、ロアブック、推論プロバイダー、プロトコルが用意されます。

<a id="requirements"></a>

## 必要なもの

- [Docker](https://docs.docker.com/get-docker/) と Docker Compose
- Marginalia 用に約 1 GB のメモリ
- インターネット経由でアクセスする場合：ドメインと、HTTPS に対応したリバースプロキシ（[下記](#https-and-reverse-proxy)を参照）

<a id="install"></a>

## インストール

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
docker compose up -d
```

初回の `docker compose up` ではソースからイメージをビルドするため、数分かかります。その後、Marginalia はポート **8080** で待ち受けます。`http://<server>:8080` を開き、管理者アカウントを作成してください（[初回起動](first-start.md)を参照）。

<a id="prebuilt-image"></a>

### ビルド済みイメージ

ソースからビルドする代わりに、各リリースで公開されるイメージ（`linux/amd64` と `linux/arm64`）を使うこともできます。`docker-compose.yml` で、`build:` ブロックを `image:` に置き換えてください。

```yaml
services:
  marginalia:
    image: ghcr.io/enerccio/marginalia:latest
```

`latest` は最新のリリース、`edge` は開発版で、`1.1.0`（または `1.1`）は特定のリリースに固定します。ファイルのそれ以外の部分はそのままです。

<a id="configuration"></a>

## 設定

すべての設定は `docker-compose.yml` で行います。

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

| 設定 | 役割 |
|---|---|
| `ports` | `"8080:8080"` は、Marginalia をホストのポート 8080 で公開します。同じホスト上のリバースプロキシからだけアクセスできるようにする場合は、`"127.0.0.1:8080:8080"` を使います。 |
| `volumes` | `./data` には、データベース、バックアップ、拡張機能が保存されます。削除せずに残し、サーバーのバックアップ対象に含めてください。存在しない場合は初回起動時に作成されます。起動時にコンテナは、このフォルダーの所有者を、コンテナ内で Marginalia を実行するユーザー（`jetty`）に変更します。そのため、中のファイルはホスト上ではそのユーザー ID の所有になります。 |
| `-Xmx1g` | メモリの上限です。ユーザーが多い場合や非常に大きな本を扱う場合は、引き上げてください（例：`-Xmx2g`）。 |

ファイルを変更したら、`docker compose up -d` で反映します。

<a id="environment-variables"></a>

### 環境変数

Marginalia 自体の設定は、サービスの環境変数として、`JAVA_TOOL_OPTIONS` と並べて指定します。

```yaml
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g
      - MARGINALIA_DEFAULT_LANGUAGE=ja
      - MARGINALIA_PERSISTENT_LOGIN_TTL=604800
      - MARGINALIA_TRUSTED_PROXIES=172.16.0.0/12
```

| 変数 | 既定値 | 役割 |
|---|---|---|
| `MARGINALIA_DATA` | `~/.marginalia`（イメージでは `/var/marginalia/.marginalia`） | データベース、バックアップ、拡張機能、API キーを暗号化する鍵を保存するフォルダーです。変更する場合は、対応するボリューム（`./data:/your/folder`）も必ず合わせてください。このフォルダーの所有者は、起動時にコンテナが修正します。 |
| `MARGINALIA_DEFAULT_LANGUAGE` | `en` | ログインページと、言語を選んでいないユーザーに使う言語です（`en` または `ja`。拡張機能が提供する言語はここでは指定できません）。 |
| `MARGINALIA_ALLOW_PERSISTENT_LOGIN` | `true` | `false` にすると *Save login* が非表示になります。 |
| `MARGINALIA_PERSISTENT_LOGIN_TTL` | `2592000` | 保存したログインが有効な期間を秒数で指定します（30 日）。 |
| `MARGINALIA_TRUSTED_PROXIES` | 空 | `X-Forwarded-For` ヘッダーを信頼するリバースプロキシです。[下記](#https-and-reverse-proxy)を参照してください。`-DtrustedProxies` の代わりになります。 |
| `MARGINALIA_COOKIE_NAMESPACE` | 空 | *Save login* の Cookie の名前の前に付ける名前です。[1 台のホストで複数のアプリケーションを動かす](#several-applications-on-one-host)を参照してください。これを設定すると、ログインを保存していた全員がログアウトされます。 |
| `MARGINALIA_SESSION_COOKIE` | イメージでは `JSESSIONID_MARGINALIA`（イメージ外では `JSESSIONID`） | セッション Cookie の名前です。[1 台のホストで複数のアプリケーションを動かす](#several-applications-on-one-host)を参照してください。 |

同じ設定は Java のオプション `-Dmarginalia.default-language=ja` としても指定でき、その場合は環境変数より優先されます。不適切な値（秒数に文字列を指定する、未知の言語を指定するなど）があると、Marginalia は起動しません。理由はログに記録されます。

<a id="https-and-reverse-proxy"></a>

## HTTPS とリバースプロキシ

!!!danger インターネット経由で平文の HTTP を使わないでください
パスワードとログイン用の Cookie は、リクエストのたびに送信されます。平文の HTTP では、通信経路上の誰にでも読み取られてしまいます。
Marginalia は HTTPS に対応したリバースプロキシの背後に置いてください。
!!!

ログイン画面の *Save login* オプションにも HTTPS が必要です。この Cookie には secure 属性が付くため、ブラウザーは HTTPS 接続でしか保持しません。

Marginalia は WebSocket 接続を通じてページを更新するため、プロキシは WebSocket へのアップグレードを転送する必要があります。`marginalia.example.com` の設定例を示します。

+++ Caddy
Caddy は証明書の取得と WebSocket の転送を自動で行います。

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

ログインの失敗は、ユーザーごと、およびクライアントのアドレスごとに制限されます（同じアドレスから 30 回失敗すると、そのアドレスからのログインは一定時間拒否され、その時間は最長 15 分まで長くなっていきます）。Marginalia が `X-Forwarded-For` ヘッダーを信頼するのは、指定したプロキシからのものだけです。指定しないと、すべてのユーザーがプロキシのアドレスからアクセスしているように見え、誰かの失敗が合わせて 30 回になると、しばらく全員がブロックされます。プロキシの設定にはこのヘッダーを（上の例のように）残し、`docker-compose.yml` の `environment` に `MARGINALIA_TRUSTED_PROXIES=<address or range of the proxy>` を設定してください。Docker ホスト上のプロキシは Docker ネットワークからコンテナに接続し、そのアドレスは通常 `172.16.0.0/12` です。複数指定する場合はカンマで区切ります。この制限の記録はメモリ上に保持されるため、Marginalia を再起動すると解除されます。

<a id="several-applications-on-one-host"></a>

### 1 台のホストで複数のアプリケーションを動かす

ブラウザーは Cookie を**ポートごとではなく**ホスト名ごとに管理します。そのため、`localhost:8080` の Marginalia と `localhost:8090` の別のプログラム（または、1 つのプロキシの背後で同じドメインを使う 2 つのプログラム）は、`localhost` の Cookie を共有します。相手のプログラムも Java の Web アプリケーションである場合（Marginalia の基盤を利用して作られた別のアプリケーションや、2 つ目の Marginalia）、どちらもセッション Cookie `JSESSIONID` を使うため、一方にアクセスするたびにもう一方からログアウトされます。そのため、イメージではセッション Cookie の名前を `JSESSIONID_MARGINALIA` にしています。1 台のホストで Marginalia のコンテナを 2 つ動かす場合は、2 つ目には別の名前を指定してください。`MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA2` と `MARGINALIA_COOKIE_NAMESPACE=second`（*Save login* の Cookie）です。それぞれに別のホスト名（`marginalia.example.com`、`other.example.com`）を割り当てれば、設定なしでこの問題を避けられます。

<a id="models-on-the-same-machine"></a>

## 同じマシン上のモデル

コンテナの中では、`localhost` はサーバーではなくコンテナ自身を指します。Docker ホスト上で動くモデルサーバー（llama.cpp、Ollama、LM Studio など）を使うには、[推論プロバイダー](../inference-providers.md)でアドレス `http://host.docker.internal:<port>/v1` を指定します。Linux では、`docker-compose.yml` のサービスに次の内容を追加してください。

```yaml
    extra_hosts:
      - "host.docker.internal:host-gateway"
```

また、モデルサーバーは `127.0.0.1` だけでなく、コンテナから到達できるアドレスでも待ち受ける必要があります。

<a id="updating"></a>

## 更新

```sh
git pull
docker compose up -d --build
```

[ビルド済みイメージ](#prebuilt-image)を使っている場合は、代わりに `docker compose pull` と `docker compose up -d` を実行します。

新しいバージョンが起動すると、データベースは自動的にアップグレードされます。Marginalia は構造を変更する前に[データベースのコピー](../administration/database-backups.md#copy-before-an-upgrade)を保存しますが、その前にご自身でも[データベースのバックアップ](../administration/database-backups.md)を取っておいてください。

<a id="automatic-updates"></a>

### 自動更新

リポジトリのルートにある `rebuild.sh`（Linux、macOS）と `rebuild.bat`（Windows）は、更新作業を代わりに行います。手動で実行するか、cron ジョブやタスクスケジューラのタスクから実行してください。これらのスクリプトは、チェックアウト中のブランチ（どのブランチでも）のリモートを取得し、新しいものがなければ何もしません（`--force` を指定すると、新しいものがなくても再ビルドと再起動を行います。たとえば `docker-compose.yml` を変更した後に使います）。新しいものがある場合は、`git pull` を実行し、**Marginalia を動かしたまま**[同梱プラグイン](#plugins)とイメージをビルドします。その後コンテナを停止し、プラグインの JAR ファイルを `data/extensions` にコピーして（インストール済みのものは置き換えられます）、新しいバージョンを起動します。いずれかの手順が失敗すると、スクリプトはメッセージを表示して停止します。失敗したのが pull やビルドの場合は、古いバージョンが動き続け、次の実行時にもう一度ビルドします。

`--stop-first` を指定すると、ビルドの前にコンテナを停止します。アプリケーションの実行とビルドを同時に行うだけのメモリがないサーバー向けです。この場合、ビルドが終わるまで Marginalia は停止します。

Linux では、スクリプトを手動で実行する必要すらありません。更新ウォッチャーをインストールしておけば、管理者はボタン操作でサーバーを更新できます。[更新](../administration/updates.md)を参照してください。

<a id="plugins"></a>

## プラグイン

Docker イメージには[拡張機能](../extensions/index.md)は含まれていません。また、拡張機能はアプリケーションと同じソースからビルドする必要があります。そのために Java や Maven を用意する必要はありません。`marginalia/plugins/docker-compose.yml` は、コンテナ内ですべての拡張機能をビルドします。まずアプリケーションをビルドし、次に各プラグインをビルドして、JAR ファイルを `marginalia/plugins/build` にコピーします。

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

初回のビルドは数分かかります（アプリケーションの依存ライブラリをダウンロードするためです）。ビルドが終わったら、JAR ファイルを `data/extensions` にコピーして Marginalia を再起動するか、*Admin → Extensions* で読み込みます（[拡張機能](../administration/extensions.md)を参照）。`rebuild.sh` / `rebuild.bat` はこのコピーも行うため、これらを使っているサーバーでは、プラグインは常にアプリケーションと一緒に更新されます。
<a id="health"></a>

## 稼働状態

イメージには Docker のヘルスチェックがあります。`docker ps` には、Marginalia の起動中（最長 2 分）は `(health: starting)`、その後は `(healthy)` と表示されます。`http://localhost:8080/health` が `200` を返さなくなると `unhealthy` になります。Docker は異常な状態のコンテナを自動では再起動しません。この状態は、監視や自動復旧ツールに利用してください。

`/health` はログイン不要なので、監視ツールやロードバランサーからも利用できます（プロキシ経由の場合は `https://marginalia.example.com/health`）。Marginalia が動作していてデータベースが応答していれば、`200` と `{"status":"UP"}` を返します。起動中や何か問題があるときは、`503` と `{"status":"DOWN",...}` を返します。それ以外の情報（バージョンや詳細）は一切表示しません。原因はログで確認できます。

<a id="logs"></a>

## ログ

```sh
docker compose logs -f marginalia
```
