---
label: Extensions
order: 930
icon: plug
---

# 拡張機能

拡張機能は、アプリケーション本体を変更せずに Marginalia に機能を追加します。Marginalia には30個の拡張機能が付属しています。

| 拡張機能 | 追加される機能 |
|---|---|
| [xAI Grok](grok.md) | xAI の Grok モデルを、xAI 独自の API 経由で推論プロバイダーとして使えるようにします。推論(reasoning)は回答とは別に表示されます。 |
| [Arc Outline](arc-outline.md) | ブックのアークとその章を、状態とともにサイドバーに表示します。モデルにアークを書かせることもできます。 |
| [Anthropic Claude](anthropic.md) | Anthropic の Claude モデルを、Anthropic 独自の API 経由で推論プロバイダーとして使えるようにします。思考の要約は reasoning として表示されます。 |
| [Audiobook](audiobook.md) | 音声サーバーを使ってブックをオーディオブックにします。語り手と各キャラクターにそれぞれの声を割り当て、最終版を作るスタジオがあり、章マーク付きの mp3 として書き出せます。[音声サーバーのセットアップ](audiobook-server.md)。 |
| [Author's Note](authors-note.md) | ブックのすべての生成に挿入される、モデルへのメモ。 |
| [Beta Readers](beta-readers.md) | 自分で作り出した読者(ペルソナ)と、ブックについてのチャット。1人でもグループでも行えます。 |
| [Book Description Generator](book-description-generator.md) | About タブのボタンで、物語の一部の範囲から、ブックの名前と説明をモデルに書かせます。 |
| [Chapter Marker](chapter-marker.md) | パート内の Markdown 見出しから、ストーリーアウトラインに章タイトルを付けます。 |
| [Character Tracker](character-tracker.md) | ブックのキャラクターとその関係、およびその相関図。 |
| [Conlang Translator](conlang-translator.md) | あなたが説明した人工言語でキャラクターの台詞を表示します。モデル用に英語が裏に保持され、読者はクリックで確認できます。 |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | ツールの結果に別のロールを要求する古い Gemma 4 モデルで、function calling が動くようにします。現行のチャットテンプレートでは不要です。 |
| [Google Gemini](google-genai.md) | Google の Gemini モデルを、Google 独自の API 経由で推論プロバイダーとして使えるようにします。思考の要約は reasoning として表示されます。 |
| [Image Generator](image-generator.md) | 物語のパートの画像を作ります。モデルがプロンプトを書き、ComfyUI または OpenAI 方式の画像 API が描き、やり直しや採用はあなたが行います。 |
| [Prompt History](prompt-history.md) | セッションで(およびエージェントの実行ごとに)モデルに送られた直近20件のリクエストを、回答や reasoning とともに保持します。プラグインのデバッグやプロンプトの確認に使います。Settings → Extension Settings かエージェントのコンソールから開きます。 |
| [Prompt Inspector](prompt-inspector.md) | 生成のプロンプトを表示し、モデルに送る前に確認を求めます。ストーリーの設定メニューでオン・オフを切り替えます。 |
| [Instruction Exporter](instruction-exporter.md) | ストーリーの指示、シーン設定、キャラクターをクリップボードにコピーします。 |
| [Knowledge Tracker](knowledge-tracker.md) | 追跡対象の各キャラクターが知っていること、知らないことをプロンプトに入れ、モデルがキャラクターに持ちえない知識を与えないようにします。 |
| [Lore Generator](lore-generator.md) | すでにあるロアをもとに、ロアブックエントリーの内容をモデルに書かせます。 |
| [Lore Updater](lore-updater.md) | 物語がロアエントリーを変えていくのに合わせて、1冊のブックの中でエントリーのバージョンを保持します。ターンはそのパートで有効なバージョンを使い、Lore タブで編集でき、モデルに物語を読ませて新しいバージョンを提案させることもでき、バージョンはエントリーに書き込めます。 |
| [Lorebook VCS](lorebook-vcs.md) | ロアブックエントリーのリビジョン履歴。 |
| [Manga Generator](manga-generator.md) | 物語のパートを、ページとコマからなるマンガのスクリプトと、画像生成用のタグに変換します。 |
| [Tools for the model](tools.md) | ジェネレーターの **Tools** ボタン。モデルが使ってよいツールスイート(名前、場所)と、そのカテゴリーを選びます。 |
| [Name generator](name-generator.md) | モデルが名前を考え出す代わりに使う名前。マルコフ連鎖による約1270の名前リストです。 |
| [Name provider](name-provider.md) | モデルが選べる実在の名前。約100か国の名と姓を、原語の綴りとともに提供します。 |
| [Place provider](place-provider.md) | モデルが調べられる実在の場所。都市、海、湾、川、山などを、座標と国とともに提供し、場所の周辺や2地点間の距離も分かります。 |
| [Real Language Translator](real-language-translator.md) | 実在の言語(日本が舞台の物語なら日本語)でキャラクターの台詞を表示します。モデル用に英語が裏に保持され、読者はクリックで確認できます。 |
| [Reviewer](reviewer.md) | モデルが書く、物語のパートへのレビュー(読者の反応、批評)。 |
| [Side Query](side-query.md) | 物語の横で、ブックについてモデルと行うチャット。 |
| [Converter](sillytavern-converter.md) | 物語の横に表示される SillyTavern のチャットと、そこからモデルが用意するターンの詳細。チャットを物語として書き直すためのものです。また、古いブック(バックアップまたはブック自体から)のパートとその指示を使って、書き直すこともできます。 |
| [State Tracker](state-tracker.md) | 追跡対象のキャラクターの現在の状態(服装、持ち物、手元の武器、負傷、気分、または自分で決めたカテゴリー)をプロンプトに入れ、モデルがそれを守るようにします。 |
| [Story Notes](story-notes.md) | プロット、アイデア、世界のルールのための、自分のページ(タグ、ページ間のリンク)からなる小さな wiki をサイドバーに表示します。プロットウィザードとエージェントは、許可したページを読み、変更できます。 |
| [Temporary NPCs](temporary-npcs.md) | 端役のキャラクターを名前とテキストで保持します。すべてのブック、フォルダー、または1冊のブックを対象にでき、チェックボックスでブックのターンのプロンプトに入れられます。Lore Generator で書かせることもできます。 |
| [Read Aloud](tts-reader.md) | 公開されたブックを、ビューアーでお使いのデバイスの音声で読み上げます。 |
| [Chinese localization](chinese-localization.md) | ユーザーインターフェイスの言語として簡体字中国語を追加します。 |

<a id="installing"></a>

## インストール

拡張機能は **管理者** が Marginalia 全体のために、*Admin → Extensions* でインストールします。拡張機能は JAR ファイルで、**Load Extension (.jar)** でアップロードします。詳細は[拡張機能の管理](../administration/extensions.md)を参照してください。

インストールされた拡張機能は、すべてのユーザーが使えます。Marginalia の実行中に読み込まれた拡張機能は、その後に開くウィンドウに現れます。ブックを閉じてもう一度開くか、ページを再読み込みしてください。

!!!warning 同じバージョンを使う
拡張機能は、特定の Marginalia バージョンのユーザーインターフェイスにフックします。別のバージョン用に作られた拡張機能は、動作しなくなったり、アプリケーションの一部を壊したりすることがあります。お使いの Marginalia のバージョンに付属する拡張機能を使ってください。
!!!

上記の拡張機能は Marginalia のソースコード(`marginalia/plugins`)の一部ですが、別にビルドされます。[plugins README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)を参照してください。

<a id="extensions-on-a-phone"></a>

## スマートフォンでの拡張機能

[スマートフォンレイアウト](../phone.md)には専用のクラスがあるため、拡張機能が対応している必要があります。Arc Outline、Author's Note、Beta Readers、Chapter Marker、Character Tracker、Instruction Exporter、Reviewer は対応しています。Side Query、Lore Generator、Lorebook VCS はスマートフォンでは何も追加しません([スマートフォンでの Marginalia の使い方](../phone.md#extensions)を参照)。Name generator、Name provider、Place provider、Gemma 4 tools fix、Google Gemini には専用の画面がなく(Google Gemini はモデルダイアログにプロバイダーを追加するだけで、これはスマートフォンにもあります)、Chinese localization はスマートフォンのメニューの言語セレクターにあります。拡張機能のインストールは Admin ページから行いますが、スマートフォンにはそのページがありません。

<a id="extension-settings"></a>

## 拡張機能の設定

設定を持つ拡張機能は、**Settings → Extension Settings**(*Settings* ページの3つ目のタブ)にセクションを追加します。
これらの設定は、*Settings* の他の項目と同じくあなたのアカウントに属し、**Save** ボタンで保存されます。

<a id="where-extension-data-is-kept"></a>

## 拡張機能のデータの保存場所

拡張機能は、データを、それが属するデータとともに保存します。レビューはストーリーのパートとともに、会話はブックとともに、リビジョンはロアブックとともに保存されるため、[データベースバックアップ](../administration/database-backups.md)に含まれます。[ブックのバックアップ](../books/backups.md)やエクスポートにも含まれるかどうかは、各拡張機能のページに記載されています。

拡張機能をアンインストールしても、そのデータは削除されません。再びインストールすれば元に戻ります。
