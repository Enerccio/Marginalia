---
label: デスクトップアプリ
order: 100
---

# デスクトップアプリ

デスクトップアプリは、1台のコンピューターで使うための、それだけで完結する Marginalia です。専用の Java ランタイムとサーバーが同梱されていて、お使いのコンピューターからの接続だけを受け付け、既定のブラウザーで開きます。

<a id="download"></a>

## ダウンロード

お使いのシステム向けのインストーラーまたはアーカイブを、
[リリースページ](https://github.com/Enerccio/Marginalia/releases)からダウンロードしてください。どのシステム向けにも、次の4種類が公開されています。

| ファイル | 内容 |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | インストーラー：Linux（Debian、Ubuntu とその派生）は `.deb`、macOS は `.dmg`、Windows は `.msi` |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | 同じインストーラーに、**すべての組み込み[プラグイン](../extensions/index.md)**をインストール済みにしたもの（下記参照） |
| `marginalia-<version>-<os>-<arch>-app` | アプリ本体：macOS は `Marginalia.app`、Windows は `Marginalia.exe`、Linux は `bin/Marginalia` |
| `marginalia-<version>-<os>-<arch>` | スクリプトで起動するポータブルフォルダー。コマンドラインの[オプション](#options)が使えます |

Windows x64、macOS（Apple Silicon と Intel）、Linux（x64 と arm64）向けのビルドがあります。ファイル名の `<arch>` は、64ビットの Intel および AMD プロセッサー（Windows、Intel 版 macOS、Linux）では `x86_64`、ARM（Apple Silicon、Linux arm64）では `aarch64` です。

**ダウンロードの確認（任意）。** すべてのファイルには GitHub による証明（アテステーション）が付いています。これは、Marginalia リポジトリ自身のビルドがそのファイルを作成したことと、どのコミットから作ったかを示す署名付きの記録です。[GitHub のコマンドラインツール](https://cli.github.com/)を使って確認できます。

```sh
gh attestation verify marginalia-1.11.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

ファイルがビルドで作られたものと完全に同じであれば *Verification succeeded* と表示され、変更されていれば失敗します。

<a id="install-and-start"></a>

## インストールと起動

+++ macOS
インストーラーを使う場合：`.dmg` を開き、*Marginalia* を *Applications* にドラッグします。アーカイブを使う場合：

1. アーカイブを展開し、`Marginalia.app` を *Applications* に移動します。
2. アプリを開きます。このアプリには開発者の署名があります。リリースが Apple の公証も受けている場合、その `.dmg` は確認なしで開きます。そうでない場合（古いリリースや公証を受けていないもの）、macOS は初回の起動を拒否します。*System Settings → Privacy & Security* を開き、下にスクロールして Marginalia についてのメッセージを探し、*Open Anyway* をクリックするか、次のコマンドを実行してください。

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
インストーラーを使う場合：`.msi` を実行します。現在のユーザー向けにインストールされ（管理者権限は不要です）、スタートメニューとデスクトップに Marginalia が追加されます。新しい `.msi` を実行すると、インストール済みのバージョンがアップグレードされます（データは `.marginalia` に残ります）。アーカイブを使う場合：

1. アーカイブを展開します。
2. `Marginalia\Marginalia.exe` を実行します。
3. SmartScreen が、発行元が不明であると警告することがあります。*More info* → *Run anyway* の順にクリックしてください。
+++ Linux
`.deb` を使う場合（Debian、Ubuntu とその派生）：

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

`/opt/marginalia` にインストールされ、アプリケーションメニューに *Marginalia* が追加されます。削除するには `sudo apt remove marginalia` を使います（`~/.marginalia` にあるデータは残ります）。アーカイブを使う場合：

1. アーカイブを展開します。
2. `Marginalia/bin/Marginalia` を実行します。
+++ Portable folder
1. アーカイブを展開します。
2. `bin/marginalia` を実行します（Windows では `bin\marginalia.bat`）。
+++

起動には数秒かかります。その後、ブラウザーで `http://127.0.0.1:8765` の Marginalia が開き、[初回起動](first-start.md)のダイアログが表示されます。

<a id="installer-with-the-plugins"></a>

### プラグイン付きインストーラー

**フル**インストーラー（ファイル名に `-full` が含まれます）は、アプリ自体は同じで、Marginalia に含まれるすべてのプラグイン（Anthropic と Google のプロバイダー、Reviewer、Beta Readers、Side Query、Arc Outline、各種ジェネレーターなど）が付属します。Marginalia を初めて起動すると、プラグインは `~/.marginalia/extensions` にコピーされ、*Admin → Extensions* に表示されます。通常のインストーラーの場合は、そこで自分で1つずつインストールします。

- プラグインがインストールされるのは一度だけです。*Admin → Extensions* で削除したプラグインは、Marginalia を新しいバージョンに更新しても削除されたままです（新しいバージョンには新しいプラグインが付属し、古いものと並べて置かれます。Marginalia は最新のものを使い、古い JAR は `extensions/old-versions` に保管します）。更新で新しく追加されたプラグインはインストールされます。
- 通常のインストーラーで入れた上にフルインストーラーでインストールしても（その逆でも）、データと設定は保たれます。更新のたびにも同様に保たれます。
- 通常のインストーラーがプラグインを削除することはありません。自分でインストールしたプラグインに手が加えられることもありません。

<a id="tray-icon"></a>

## トレイアイコン

実行中、Marginalia はシステムトレイ（macOS ではメニューバー）にアイコン（余白に小さな分岐の木がある原稿のページ）を表示します。アイコンのメニューには2つの項目があります。

- **Open Marginalia** - ブラウザーで Marginalia をもう一度開きます。タブを閉じてしまった場合などに使います。
- **Quit Marginalia** - サーバーを停止します。ブラウザーのタブを閉じても、Marginalia は停止しません。

すでに実行中のときにアプリをもう一度起動すると、ブラウザーで開くだけになります。

![トレイアイコンとそのメニュー](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## データの保存場所

| 内容 | 場所 |
|---|---|
| データベース、バックアップ、拡張機能 | `~/.marginalia`（Windows では `%USERPROFILE%\.marginalia`） |
| ログ | `~/.marginalia/desktop/logs/marginalia.log`（前回の実行分は `marginalia.log.1` として残ります） |

Marginalia を別のコンピューターに移すには、Marginalia を終了して、`.marginalia` フォルダーをコピーします（保存した API キーを復号する `secret.key` も含めてください）。大きな変更を行う前には、[データベースのバックアップ](../administration/database-backups.md)を作成してください。

<a id="options"></a>

## オプション

ポータブル版のランチャーでは、次のオプションが使えます。

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning ほかのアドレス
`--host 0.0.0.0`（またはほかのアドレス）を指定すると、暗号化されていない HTTP で、ネットワーク上のほかの機器から Marginalia に接続できるようになります。ほかの端末から利用する場合は、代わりに HTTPS の背後で[サーバー版](docker-server.md)を使ってください。
!!!

<a id="updating"></a>

## 更新

Marginalia を終了し、アプリ（またはポータブルフォルダー）を新しいバージョンに置き換えて、もう一度起動します。データは `.marginalia` に残り、初回起動時に自動でアップグレードされます。データベースの構造が変わる前には、Marginalia が[データベースのコピー](../administration/database-backups.md#copy-before-an-upgrade)を `db-backups` に保存します。拡張機能は特定の Marginalia のバージョン向けに作られているため、同時に更新してください（[拡張機能の管理](../administration/extensions.md)を参照）。

<a id="uninstalling"></a>

## アンインストール

アプリまたはフォルダーを削除します。データも削除する場合は、`.marginalia` フォルダーを削除してください。
