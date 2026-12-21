---
label: デスクトップアプリ
order: 100
---

# デスクトップアプリ

デスクトップアプリは、1台のコンピューターで使える、単体で完結した Marginalia です。Java ランタイムとサーバーを内蔵しており、お使いのコンピューター上だけで待ち受け、既定のブラウザーで開きます。

<a id="download"></a>

## ダウンロード

お使いのシステム向けのインストーラーまたはアーカイブを、[リリースページ](https://github.com/Enerccio/Marginalia/releases)からダウンロードしてください。システムごとに4種類が公開されています。

| ファイル | 内容 |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | インストーラー: Linux(Debian、Ubuntu とその派生)では `.deb`、macOS では `.dmg`、Windows では `.msi` |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | 同じインストーラーに、**組み込みの[プラグイン](../extensions/index.md)をすべて**インストール済みの状態で同梱したもの(下記参照) |
| `marginalia-<version>-<os>-<arch>-app` | アプリ本体: macOS では `Marginalia.app`、Windows では `Marginalia.exe`、Linux では `bin/Marginalia` |
| `marginalia-<version>-<os>-<arch>` | スクリプトで起動するポータブルフォルダー。コマンドラインの[オプション](#options)が使えます |

ビルドは Windows x64、macOS(Apple Silicon と Intel)、Linux(x64 と arm64)向けに用意されています。ファイル名の `<arch>` は、64ビットの Intel および AMD プロセッサー(Windows、Intel の macOS、Linux)では `x86_64`、ARM(Apple Silicon、Linux arm64)では `aarch64` です。

**ダウンロードの確認(任意)。** すべてのファイルには GitHub による証明が付いています。これは、そのファイルが Marginalia リポジトリ自身のビルドで、どのコミットから作られたかを示す署名付きの記録です。[GitHub コマンドラインツール](https://cli.github.com/)を使って確認できます。

```sh
gh attestation verify marginalia-1.13.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

ビルドで作られたままのファイルであれば *Verification succeeded* と表示され、変更されたファイルでは失敗します。

<a id="install-and-start"></a>

## インストールと起動

+++ macOS
インストーラーを使う場合: `.dmg` を開き、*Marginalia* を *Applications* にドラッグします。アーカイブを使う場合:

1. アーカイブを展開し、`Marginalia.app` を *Applications* に移動します。
2. アプリを開きます。アプリは開発者によって署名されています。リリースが Apple の公証も受けている場合は、`.dmg` が確認なしで開きます。そうでない場合(古いリリースや、公証を受けていないリリース)は、初回に macOS が開くのを拒否します。*System Settings → Privacy & Security* を開き、下へスクロールして Marginalia に関するメッセージを探し、*Open Anyway* をクリックするか、次のコマンドを実行してください。

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
インストーラーを使う場合: `.msi` を実行します。お使いのユーザー向けにインストールされ(管理者権限は不要です)、スタートメニューとデスクトップに Marginalia が追加されます。より新しい `.msi` を実行すると、インストール済みのバージョンが更新されます(データは `.marginalia` に残ります)。アーカイブを使う場合:

1. アーカイブを展開します。
2. `Marginalia\Marginalia.exe` を実行します。
3. SmartScreen が不明な発行元として警告することがあります。*More info* → *Run anyway* をクリックしてください。
+++ Linux
`.deb`(Debian、Ubuntu とその派生)を使う場合:

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

`/opt/marginalia` にインストールされ、アプリケーションメニューに *Marginalia* が追加されます。`sudo apt remove marginalia` で削除できます(`~/.marginalia` のデータは残ります)。アーカイブを使う場合:

1. アーカイブを展開します。
2. `Marginalia/bin/Marginalia` を実行します。
+++ ポータブルフォルダー
1. アーカイブを展開します。
2. `bin/marginalia` を実行します(Windows では `bin\marginalia.bat`)。
+++

起動には数秒かかります。その後、Marginalia がブラウザーの `http://127.0.0.1:8765` で開き、[初回起動](first-start.md)のダイアログが表示されます。

<a id="installer-with-the-plugins"></a>

### プラグイン入りのインストーラー

**フル**インストーラー(ファイル名に `-full` が付いているもの)は、同じアプリに、Marginalia に含まれるすべてのプラグイン(Anthropic と Google のプロバイダー、Reviewer、Beta Readers、Side Query、Arc Outline、各種ジェネレーターなど)を同梱したものです。Marginalia を初めて起動したときに、プラグインが `~/.marginalia/extensions` にコピーされ、*Admin → Extensions* に表示されます。通常のインストーラーでは、同じ場所でプラグインを1つずつ自分でインストールします。

- プラグインのインストールは1回だけ行われます。*Admin → Extensions* で削除したプラグインは、Marginalia を新しいバージョンに更新したあとも削除されたままです(更新には新しいバージョンのプラグインが含まれ、古いものと並べて置かれます。Marginalia は最新のものを使い、古い JAR は `extensions/old-versions` に残します)。更新で新たに加わったプラグインはインストールされます。
- 通常のインストーラーの上にフルインストーラーをインストールしても(その逆でも)、データと設定はそのまま残ります。更新の場合も同様です。
- 通常のインストーラーは、プラグインを削除しません。ご自身でインストールしたプラグインには一切手を加えません。

<a id="tray-icon"></a>

## トレイアイコン

Marginalia は起動中、システムトレイ(macOS ではメニューバー)にアイコン(余白に小さな分岐ツリーが描かれた原稿のページ)を表示します。メニューには2つの項目があります。

- **Open Marginalia** - Marginalia をブラウザーでもう一度開きます。たとえば、タブを閉じてしまったときに使います。
- **Quit Marginalia** - サーバーを停止します。ブラウザーのタブを閉じても、Marginalia は停止しません。

すでに起動しているときにアプリをもう一度起動すると、ブラウザーで開くだけです。

![トレイアイコンとそのメニュー](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## データの保存場所

| 内容 | 場所 |
|---|---|
| データベース、バックアップ、拡張機能 | `~/.marginalia`(Windows では `%USERPROFILE%\.marginalia`) |
| ログ | `~/.marginalia/desktop/logs/marginalia.log`(前回の実行分は `marginalia.log.1` として残ります) |

Marginalia を別のコンピューターに移すには、Marginalia を終了し、`.marginalia` フォルダーを(保存済みの API キーを復号する `secret.key` も含めて)コピーしてください。大きな変更を行う前には、[データベースのバックアップ](../administration/database-backups.md)を作成してください。

<a id="options"></a>

## オプション

ポータブルランチャーでは、次のオプションが使えます。

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning 他のアドレス
`--host 0.0.0.0`(または別のアドレス)を指定すると、Marginalia はネットワークから通常の HTTP で接続できる状態になります。他のデバイスからアクセスする場合は、代わりに HTTPS の背後に置いた[サーバー](docker-server.md)を使ってください。
!!!

<a id="updating"></a>

## 更新

Marginalia を終了し、アプリ(またはポータブルフォルダー)を新しいバージョンに置き換えて、もう一度起動します。データは `.marginalia` に残り、初回起動時に自動的にアップグレードされます。データベースの構造が変わる前に、Marginalia は[そのコピー](../administration/database-backups.md#copy-before-an-upgrade)を `db-backups` に保存します。拡張機能は特定の Marginalia バージョン向けに作られているため、同時に更新してください([拡張機能の管理](../administration/extensions.md)を参照)。

<a id="uninstalling"></a>

## アンインストール

アプリまたはフォルダーを削除します。データも削除する場合は、`.marginalia` フォルダーを削除してください。
