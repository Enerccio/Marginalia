---
label: Desktop app
order: 100
---

# デスクトップアプリ

デスクトップアプリは、1台のコンピューターで使うための、自己完結した Marginalia です。独自の Java ランタイムとサーバーを内蔵し、お使いのコンピューターでのみ待ち受け、デフォルトのブラウザーで開きます。

<a id="download"></a>

## ダウンロード

お使いのシステム用のインストーラーまたはアーカイブを、[リリースページ](https://github.com/Enerccio/Marginalia/releases)からダウンロードしてください。各システムごとに4種類が公開されています。

| ファイル | 内容 |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | インストーラー: Linux(Debian、Ubuntu とその派生)では `.deb`、macOS では `.dmg`、Windows では `.msi` |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | 同じインストーラーで、**組み込みの[プラグイン](../extensions/index.md)がすべて**インストール済みのもの(下記参照) |
| `marginalia-<version>-<os>-<arch>-app` | アプリ: macOS では `Marginalia.app`、Windows では `Marginalia.exe`、Linux では `bin/Marginalia` |
| `marginalia-<version>-<os>-<arch>` | スクリプトで起動する、持ち運び用のフォルダー。コマンドラインの[オプション](#options)を使えます |

ビルドは、Windows x64、macOS(Apple Silicon と Intel)、Linux(x64 と arm64)向けに用意されています。ファイル名の `<arch>` は、64 ビットの Intel および AMD プロセッサー(Windows、macOS Intel、Linux)では `x86_64`、ARM(Apple Silicon、Linux arm64)では `aarch64` です。

**ダウンロードの確認(任意)。** すべてのファイルは GitHub によって証明されています。これは、Marginalia リポジトリ自身のビルドが、どのコミットからそれを作ったかを示す署名付きの記録です。[GitHub コマンドラインツール](https://cli.github.com/)を使うと:

```sh
gh attestation verify marginalia-1.12.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

ビルドが作ったそのままのファイルなら *Verification succeeded* と表示され、変更されたファイルでは失敗します。

<a id="install-and-start"></a>

## インストールと起動

+++ macOS
インストーラーを使う場合: `.dmg` を開き、*Marginalia* を *Applications* にドラッグします。アーカイブを使う場合:

1. アーカイブを展開し、`Marginalia.app` を *Applications* に移動します。
2. 開きます。アプリは開発者によって署名されています。リリースが Apple によって公証(notarize)されている場合、その `.dmg` は確認なしで開きます。そうでない場合(古いリリース、または公証されていないもの)、macOS は最初の起動時に開くことを拒否します。*System Settings → Privacy & Security* を開き、下にスクロールして Marginalia についてのメッセージを探し、*Open Anyway* をクリックするか、次を実行してください。

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
インストーラーを使う場合: `.msi` を実行します。ユーザー単位でインストールされ(管理者権限は不要)、スタートメニューとデスクトップに Marginalia が追加されます。新しい `.msi` は、インストール済みのバージョンをアップグレードします(データは `.marginalia` に残ります)。アーカイブを使う場合:

1. アーカイブを展開します。
2. `Marginalia\Marginalia.exe` を実行します。
3. SmartScreen が、不明な発行元について警告することがあります。*More info* → *Run anyway* をクリックしてください。
+++ Linux
`.deb` を使う場合(Debian、Ubuntu とその派生):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

`/opt/marginalia` にインストールされ、アプリケーションメニューに *Marginalia* が追加されます。`sudo apt remove marginalia` で削除できます(`~/.marginalia` のデータは残ります)。アーカイブを使う場合:

1. アーカイブを展開します。
2. `Marginalia/bin/Marginalia` を実行します。
+++ Portable folder
1. アーカイブを展開します。
2. `bin/marginalia`(Windows では `bin\marginalia.bat`)を実行します。
+++

起動には数秒かかります。その後、Marginalia がブラウザーの `http://127.0.0.1:8765` で開き、[初回起動](first-start.md)のダイアログが表示されます。

<a id="installer-with-the-plugins"></a>

### プラグイン付きのインストーラー

**フル**インストーラー(ファイル名に `-full` が付くもの)は、同じアプリに、Marginalia に含まれるすべてのプラグイン(Anthropic と Google のプロバイダー、Reviewer、Beta Readers、Side Query、Arc Outline、各ジェネレーターなど)を加えたものです。Marginalia の初回起動時に、プラグインが `~/.marginalia/extensions` にコピーされ、*Admin → Extensions* に表示されます。通常のインストーラーでは、そこで自分で1つずつインストールします。

- プラグインがインストールされるのは1回だけです。*Admin → Extensions* で削除した場合は、Marginalia を新しいバージョンに更新した後も削除されたままです(新しいバージョンには新しいプラグインが付属し、古いものの隣に置かれます。Marginalia は最新のものを使い、古い JAR は `extensions/old-versions` に残します)。更新で新しく加わったプラグインはインストールされます。
- 通常のインストーラーの上にフルインストーラーをインストールしても(またはその逆でも)、データと設定は保持されます。更新でも同様です。
- 通常のインストーラーは、プラグインを削除しません。自分でインストールしたプラグインには一切手を触れません。

<a id="tray-icon"></a>

## トレイアイコン

実行中、Marginalia はそのアイコン(余白に小さな分岐する木がある原稿のページ)をシステムトレイ(macOS ではメニューバー)に表示します。メニューには2つの項目があります。

- **Open Marginalia** - たとえばタブを閉じた後などに、Marginalia をもう一度ブラウザーで開きます。
- **Quit Marginalia** - サーバーを停止します。ブラウザーのタブを閉じても Marginalia は停止しません。

アプリがすでに実行中のときに2回目の起動をすると、ブラウザーで開くだけです。

![トレイアイコンとそのメニュー](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## データの場所

| 内容 | 場所 |
|---|---|
| データベース、バックアップ、拡張機能 | `~/.marginalia`(Windows では `%USERPROFILE%\.marginalia`) |
| ログ | `~/.marginalia/desktop/logs/marginalia.log`(前回の実行分は `marginalia.log.1` として残ります) |

Marginalia を別のコンピューターに移すには、終了してから `.marginalia` フォルダーをコピーします(保存された API キーを復号する `secret.key` も含めてください)。大きな変更の前には、[データベースバックアップ](../administration/database-backups.md)を作成してください。

<a id="options"></a>

## オプション

ポータブルランチャーは、次のオプションを受け付けます。

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning 他のアドレス
`--host 0.0.0.0`(または別のアドレス)を指定すると、Marginalia はネットワークから平文の HTTP で到達できるようになります。他のデバイスからアクセスするには、代わりに HTTPS の背後にある[サーバー](docker-server.md)を使ってください。
!!!

<a id="updating"></a>

## 更新

Marginalia を終了し、アプリ(またはポータブルフォルダー)を新しいバージョンに置き換えて、もう一度起動します。データは `.marginalia` に残り、最初の起動時に自動的にアップグレードされます。データベースの構造が変わる前に、Marginalia は[そのコピー](../administration/database-backups.md#copy-before-an-upgrade)を `db-backups` に保存します。拡張機能は1つの Marginalia バージョン用に作られているので、同時に更新してください([拡張機能の管理](../administration/extensions.md)を参照)。

<a id="uninstalling"></a>

## アンインストール

アプリまたはフォルダーを削除します。データも削除するには、`.marginalia` フォルダーを削除してください。
