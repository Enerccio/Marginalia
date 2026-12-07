---
label: 管理
order: 910
icon: tools
---

# 管理

管理者は、Marginalia のインストール全体を管理します。ユーザーアカウント、データベースのバックアップ、削除済みデータのクリーンアップ、更新、拡張機能などです。[初回起動](../getting-started/first-start.md)時に作成される最初のアカウントは管理者です。管理者は、ほかのユーザーを管理者にすることもできます。

管理者も、自分の本を持つ普通のユーザーです。ほかのユーザーの本、ロアブック、設定は見えません。見えるのは、そのユーザーが全員に共有しているロアブックとプロトコルだけです。

<a id="the-admin-page"></a>

## Admin ページ

管理者には、ワークスペースの下部に **Admin** ボタンが表示されます。[スマートフォン向けレイアウト](../phone.md#administration)（幅が 768 ピクセル未満のウィンドウ）では、ドロワーの **Admin** タブになります。ここから、次のタブがある管理ページを開きます。

| タブ | |
|---|---|
| **Users** | アカウントの作成、編集、削除と、ユーザーへの[権限](permissions.md)の付与。[ユーザー](users.md)を参照してください。 |
| **Database Backups** | データベース全体のバックアップ（手動またはスケジュール実行）と、その復元。[データベースのバックアップ](database-backups.md)を参照してください。 |
| **Cleanup** | 削除したデータの完全な消去。[クリーンアップ](cleanup.md)を参照してください。 |
| **Resource Files** | どこからも使われなくなったリソースのファイルを探し、ZIP としてダウンロードして、ディスクから削除します。[Resource Files](resource-files.md)を参照してください。 |
| **Help assistant** | マニュアルをもとに質問に答えるチャットの設定です。モデル、プロンプト、費用を誰が負担するかを決めます。[ヘルプアシスタント](help-assistant.md)を参照してください。 |
| **Agents** | エージェント自身にもそのユーザーにも独自のプロンプトがない場合に、エージェントが従うシステムプロンプトと圧縮用プロンプトです。空欄の場合は組み込みのプロンプトが使われます。情報アイコンには **Insert Default Template** があり、組み込みのプロンプトを入力欄に挿入して、そのコピーを編集できます。ユーザーがエージェントで何をできるかは、そのユーザーの[権限](permissions.md)で決まります。ここには **Agents may send messages to the webhooks of users** もあります。エージェントがユーザーの対応を必要としていて、そのユーザーがアプリケーションを閉じている場合に、ユーザーが設定に入力したアドレスをサーバーが呼び出します（[席を外しているとき](../agents.md#when-you-are-not-there)）。それが許されない環境では、オフにしてください。 |
| **Statistics** | [執筆の統計](../books/statistics.md)をそもそも記録するかどうか、どのくらいの期間保存するか、そして特定のユーザーまたは全員の統計の消去。[統計](statistics.md)を参照してください。 |
| **Jobs** | 外部の AI に依頼したすべての処理のログ（誰が、いつ、どの呼び出しを行い、どう終わったか）、古い項目を手動で削除するためのフィルター、現在実行中のジョブを表示するページ `/jobs` があります。[ジョブ](jobs.md)を参照してください。 |
| **GPUs** | 言語モデルと画像・音声サーバーで 1 枚のグラフィックカードを共有するための設定です。GPU、GPU ロック（各モデルをどう読み込み、どうカードから解放するか）とそれが実行するステップ、各 GPU が現在保持しているもの、そして **Unload now** があります。[GPU](gpus.md)を参照してください。 |
| **Update** | Docker サーバーの場合：実行中のバージョン、サーバーが追従しているブランチの最新バージョン、Marginalia を更新して再起動するボタンが表示されます。[更新](updates.md)を参照してください。 |
| **API access** | プログラムが [HTTP API](../account.md#api-keys) にサインインする方法を設定します。**API keys**、**Device login (OAuth)**（初期状態はオフ）、**Every user may use the API** かどうか（オフの場合は、管理者と *API access* 権限を持つユーザーのみ）、そしてデバイスのトークンの有効期間（**Access token lifetime**、**Refresh token lifetime**）があります。ある方法をオフにすると、そのキーやデバイスはただちに使えなくなります。再びオンにすると、また使えるようになります。 |
| **Extensions** | 拡張機能のインストールと削除。[拡張機能の管理](extensions.md)を参照してください。 |

![Admin ページの Agents タブ](../../images/admin-agents.png)

![デバイスログインをオンにした、Admin ページの API access タブ](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## データフォルダー

Marginalia が保存するものはすべて、Marginalia を実行しているユーザーのホームディレクトリにある `.marginalia` フォルダーに入っています（[Docker セットアップ](../getting-started/docker-server.md)では、ホスト側の `./data`）。

| パス | |
|---|---|
| `marginalia.sqlite`（`-wal`、`-shm` を含む） | データベース：ユーザー、本、ロアブック、設定など、すべてが入っています。 |
| `secret.key` | データベース内の API キーを暗号化する鍵です。初回起動時に作成され、所有者だけが読み取れます（Linux と macOS の場合）。この鍵がないと、保存した API キーは読み取れません。コンピューターのほかのユーザーが読み取れる状態になっていると、ログに `chmod 600 secret.key` と記録されます。 |
| `db-backups/` | [データベースのバックアップ](database-backups.md)。 |
| `data/<login>/backups/manuscripts/<book id>/` | 各ユーザーの[本のバックアップ](../books/backups.md)。 |
| `extensions/` | インストールされた[拡張機能](extensions.md)の JAR ファイル。 |
| `update/` | Marginalia と Docker サーバーの[更新ウォッチャー](updates.md#setting-up-the-watcher)がやり取りするためのファイル：状態、前回の更新のログ、更新のリクエスト。 |
| `agent-workspaces/<agent id>/` | [エージェント](../agents.md#the-working-copy)のファイル（実行をまたいで保持するメモやレポート）。 |
| `agent-runs/<run id>/` | エージェントの 1 回の実行が保持するもの：開始時点の本（変更点を表示するためのもので、作業コピーとともに削除されます）、チェックポイントと指摘事項（クリーンアップでその実行が完全に消去されるときに削除されます）。 |
| `desktop/logs/` | [デスクトップアプリ](../getting-started/desktop-app.md)のログ。 |

インストール全体をバックアップするには、Marginalia を停止して、このフォルダーをコピーします（`secret.key` も含めてください）。実行中にデータベースをバックアップする場合は、[データベースのバックアップ](database-backups.md)を使ってください。本のバックアップと拡張機能は普通のファイルなので、いつでもコピーできます。
