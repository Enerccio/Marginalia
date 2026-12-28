---
label: 拡張機能
order: 930
icon: plug
---

# 拡張機能

拡張機能を使うと、アプリケーション本体を変更せずに Marginalia に機能を追加できます。Marginalia には 30 個の拡張機能が付属しています。

| 拡張機能 | 追加される機能 |
|---|---|
| [xAI Grok](grok.md) | xAI の Grok モデルを、xAI 独自の API 経由で推論プロバイダーとして利用できます。推論過程は回答とは別に表示されます。 |
| [Arc Outline](arc-outline.md) | 本のアーク（物語の大きな流れ）とその章を、状態とともにサイドバーに表示します。モデルにアークを書いてもらうこともできます。 |
| [Anthropic Claude](anthropic.md) | Anthropic の Claude モデルを、Anthropic 独自の API 経由で推論プロバイダーとして利用できます。思考の要約は推論として表示されます。 |
| [Audiobook](audiobook.md) | 音声サーバーを使って本をオーディオブックにします。ナレーターと各登場人物に声を割り当て、最終版を仕上げるスタジオがあり、章のマーク付きの mp3 として書き出せます。[音声サーバーの設定](audiobook-server.md)。 |
| [Author's Note](authors-note.md) | モデルへのメモを、その本のすべての生成に挿入します。 |
| [Beta Readers](beta-readers.md) | 自分で作り出した読者（ペルソナ）と、本について一人で、またはグループでチャットできます。 |
| [Book Description Generator](book-description-generator.md) | 物語の一部の範囲をもとに、本の名前と説明をモデルに書かせます。「About」タブのボタンから使います。 |
| [Chapter Marker](chapter-marker.md) | パート内の Markdown の見出しから、ストーリーのアウトラインに章タイトルを作ります。 |
| [Character Tracker](character-tracker.md) | 本の登場人物とその関係を管理します。関係はモデルが物語から更新でき、相関図も表示されます。 |
| [Conlang Translator](conlang-translator.md) | 登場人物のセリフを、あなたが設定した人工言語で表します。モデル向けには背後に英語が保持され、読者はクリックで確認できます。 |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | ツールの結果に別のロールを要求する古い Gemma 4 モデルでも、関数呼び出しが動くようにします。現行のチャットテンプレートでは不要です。 |
| [Google Gemini](google-genai.md) | Google の Gemini モデルを、Google 独自の API 経由で推論プロバイダーとして利用できます。思考の要約は推論として表示されます。 |
| [Image Generator](image-generator.md) | 物語のパートに合わせた画像を作ります。プロンプトはモデルが書き、ComfyUI または OpenAI 方式の画像 API が描画します。やり直しや採用もできます。 |
| [Prompt History](prompt-history.md) | モデルに送られた直近 20 件のリクエストを、回答や推論とともにセッション単位（およびエージェントの実行ごと）で保持します。プラグインのデバッグやプロンプトの確認に役立ちます。設定 → Extension Settings、またはエージェントのコンソールから開きます。 |
| [Prompt Inspector](prompt-inspector.md) | 生成のプロンプトを表示し、モデルに送る前に確認を求めます。ストーリーの設定メニューでオン・オフを切り替えます。 |
| [Instruction Exporter](instruction-exporter.md) | ストーリーの指示、シーン設定、登場人物をクリップボードにコピーします。 |
| [Knowledge Tracker](knowledge-tracker.md) | 追跡対象の各登場人物が何を知っていて何を知らないかをプロンプトに入れ、持ち得ない知識をモデルが登場人物に与えてしまうのを防ぎます。 |
| [Lore Generator](lore-generator.md) | すでにあるロアをもとに、ロアブックのエントリーの内容をモデルに書かせます。 |
| [Lore Updater](lore-updater.md) | 物語の進行に伴うロアエントリーの変化を、1 冊の本の中でバージョンとして管理します。各ターンではそのパートの時点で有効なバージョンが使われ、「Lore」タブで編集できます。モデルが物語を読んで新しいバージョンを提案することもでき、バージョンの内容をエントリーに書き込むこともできます。 |
| [Lorebook VCS](lorebook-vcs.md) | ロアブックのエントリーの変更履歴を管理します。 |
| [Manga Generator](manga-generator.md) | 物語のパートを、ページとコマからなる漫画の脚本と、画像生成用のタグに変換します。 |
| [Tools for the model](tools.md) | 生成機能の**ツール**ボタンです。モデルが使ってよいツールスイート（名前、場所）と、そのカテゴリーを選びます。 |
| [Name generator](name-generator.md) | モデルが名前を考え出す代わりに使う名前を提供します。マルコフ連鎖による約 1270 の名前リストがあります。 |
| [Name provider](name-provider.md) | モデルが選べる実在の名前を提供します。約 100 か国の名と姓を、原語の綴りで収録しています。 |
| [Place provider](place-provider.md) | モデルが調べられる実在の場所を提供します。都市、海、湾、川、山などを座標と国つきで収録し、ある場所の周辺や 2 地点間の距離も分かります。 |
| [Real Language Translator](real-language-translator.md) | 登場人物のセリフを実在の言語で表します（日本が舞台の物語なら日本語など）。モデル向けには背後に英語が保持され、読者はクリックで確認できます。 |
| [Reviewer](reviewer.md) | モデルが書く、物語のパートへのレビュー（読者の反応や批評）です。 |
| [Side Query](side-query.md) | ストーリーの横で、本についてモデルとチャットできます。 |
| [Converter](sillytavern-converter.md) | ストーリーの横に SillyTavern のチャットを表示し、そこからモデルが用意したターンの詳細をもとに、チャットを物語として書き直します。あるいは、古い本のパート（バックアップまたは本そのものから）とその指示を使って、書き直します。 |
| [State Tracker](state-tracker.md) | 追跡対象の登場人物の現在の状態（服装、持ち物、手元の武器、けが、気分、または独自のカテゴリー）をプロンプトに入れ、モデルがそれに沿って書くようにします。 |
| [Story Notes](story-notes.md) | プロット、アイデア、世界のルールのために、サイドバーに置ける自分用の小さなウィキ（タグやページ間のリンク付き）です。プロットウィザードやエージェントは、許可したページを読み、変更できます。 |
| [Storyboard](storyboard.md) | 物語のシーンを脚本と、動画モデル用のプロンプト付きの短いクリップに変換し、完成した動画を順番に再生します。 |
| [Temporary NPCs](temporary-npcs.md) | 脇役を名前とテキストで管理します。すべての本、フォルダー、または 1 冊の本を対象に保存でき、チェックボックスでその本のターンのプロンプトに入れられます。Lore Generator で書かせることもできます。 |
| [Read Aloud](tts-reader.md) | 公開された本を、お使いの端末の音声でビューアー上で読み上げます。 |
| [Chinese localization](chinese-localization.md) | 簡体字中国語をユーザーインターフェースの言語として追加します。 |

<a id="installing"></a>

## インストール

拡張機能は、**管理者**が Marginalia 全体に対して *Admin → Extensions* でインストールします。
拡張機能は JAR ファイルで、**拡張機能を読み込む（.jar）**からアップロードします。詳しくは
[拡張機能の管理](../administration/extensions.md)をご覧ください。

インストールされた拡張機能は、すべてのユーザーが使えるようになります。Marginalia の実行中に読み込んだ拡張機能は、
その後に開いたウィンドウに表示されます。本を閉じて開き直す（またはページを再読み込みする）と反映されます。

!!!warning バージョンを合わせる
拡張機能は、特定の Marginalia バージョンのユーザーインターフェースに組み込まれます。別のバージョン用に作られた拡張機能は、
動作しなくなったり、アプリケーションの一部を壊したりすることがあります。お使いの Marginalia のバージョンに付属する拡張機能を使ってください。
!!!

ここに挙げた拡張機能は Marginalia のソースコード（`marginalia/plugins`）に含まれており、別々にビルドされます。
[プラグインの README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)をご覧ください。

<a id="extensions-on-a-phone"></a>

## スマートフォンでの拡張機能

[スマートフォン向けレイアウト](../phone.md)には専用のクラスがあるため、拡張機能の側で対応している必要があります。Arc Outline、Author's Note、Beta Readers、Chapter Marker、
Character Tracker、Instruction Exporter、Reviewer は対応しています。Side Query、Lore Generator、Lorebook VCS はスマートフォンでは何も追加しません（[スマートフォンで Marginalia を使う](../phone.md#extensions)を参照）。Name generator、Name provider、Place provider、Gemma 4 tools fix、Google Gemini には専用の画面がありません（Google Gemini はモデルのダイアログにプロバイダーを追加するだけで、これはスマートフォンにもあります）。Chinese localization は、スマートフォンのメニューの言語セレクターにあります。拡張機能のインストールは Admin ページから行いますが、スマートフォンにはこのページがありません。

<a id="extension-settings"></a>

## 拡張機能の設定

設定を持つ拡張機能は、**設定 → Extension Settings**（*設定*ページの 3 番目のタブ）にセクションを追加します。
これらの設定は、*設定*の他の項目と同じくあなたのアカウントに属し、**保存**ボタンで保存されます。

<a id="where-extension-data-is-kept"></a>

## 拡張機能のデータの保存場所

拡張機能は、そのデータが属するものと一緒にデータを保存します。たとえばレビューはストーリーのパートと、会話は本と、
リビジョンはロアブックと一緒です。そのため、[データベースのバックアップ](../administration/database-backups.md)に含まれます。
[本のバックアップ](../books/backups.md)やエクスポートにも含まれるかどうかは、各拡張機能のページで説明しています。

拡張機能をアンインストールしてもデータは削除されません。再びインストールすれば元に戻ります。
