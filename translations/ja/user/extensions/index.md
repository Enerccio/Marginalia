---
label: Extensions
order: 930
icon: plug
---

# Extensions

拡張機能は、アプリケーション本体を変更せずに Marginalia に機能を追加します。Marginalia には30個の拡張機能が付属しています。

| 拡張機能 | 追加される機能 |
|---|---|
| [xAI Grok](grok.md) | xAI の Grok モデルを、xAI 独自の API を通じた推論プロバイダーとして追加します。推論は回答とは別に表示されます。 |
| [Arc Outline](arc-outline.md) | ブックのアークとそのチャプターを、状態とともにサイドバーに表示します。モデルがアークを書くこともできます。 |
| [Anthropic Claude](anthropic.md) | Anthropic の Claude モデルを、Anthropic 独自の API を通じた推論プロバイダーとして追加します。思考の要約は推論として表示されます。 |
| [Audiobook](audiobook.md) | 音声サーバーを使ってブックをオーディオブックにします。語り手と各キャラクターの声、完成版を作るスタジオ、チャプターマーク付きの mp3 としてのエクスポートがあります。[音声サーバーのセットアップ](audiobook-server.md)。 |
| [Author's Note](authors-note.md) | モデルへのメモを、ブックのすべての生成に挿入します。 |
| [Beta Readers](beta-readers.md) | あなたが考えた読者（ペルソナ）と、ブックについてのチャットを、1人でもグループでも行えます。 |
| [Book Description Generator](book-description-generator.md) | About タブのボタンから、ストーリーの範囲をもとに、モデルでブックの名前と説明を書きます。 |
| [Chapter Marker](chapter-marker.md) | パート内の Markdown の見出しから、ストーリーのアウトラインにチャプタータイトルを作ります。 |
| [Character Tracker](character-tracker.md) | ブックのキャラクターとその関係、そしてその相関図を表示します。 |
| [Conlang Translator](conlang-translator.md) | あなたが記述した人工言語でキャラクターの台詞を表現します。モデルのために英語を裏に残し、読者はクリックで確認できます。 |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | ツール結果に別のロールを要求する古い Gemma 4 モデルで、関数呼び出しが動くようにします。現行のチャットテンプレートでは不要です。 |
| [Google Gemini](google-genai.md) | Google の Gemini モデルを、Google 独自の API を通じた推論プロバイダーとして追加します。思考の要約は推論として表示されます。 |
| [Image Generator](image-generator.md) | ストーリーのパートの画像を作ります。モデルがプロンプトを書き、ComfyUI または OpenAI 形式の画像 API が描き、やり直しと採用はあなたが行います。 |
| [Prompt History](prompt-history.md) | モデルに送られた直近20件のリクエストを、回答と推論とともにセッション内（およびエージェントの実行ごと）に保持します。プラグインのデバッグやプロンプトの確認に使います。設定 → Extension Settings、またはエージェントのコンソールから開きます。 |
| [Prompt Inspector](prompt-inspector.md) | 生成のプロンプトを表示し、モデルに送る前に確認します。ストーリーの設定メニューでオン・オフを切り替えます。 |
| [Instruction Exporter](instruction-exporter.md) | ストーリーの指示、場面設定、キャラクターをクリップボードにコピーします。 |
| [Knowledge Tracker](knowledge-tracker.md) | 追跡対象の各キャラクターが知っていること、知らないことをプロンプトに入れ、モデルがキャラクターに持ちえない知識を与えないようにします。 |
| [Lore Generator](lore-generator.md) | すでにあるロアをもとに、モデルでロアブックのエントリの内容を書きます。 |
| [Lore Updater](lore-updater.md) | ストーリーによる変化に合わせて、1つのブック内でロアエントリのバージョンを管理します。ターンは、そのパートで有効なバージョンを使います。Lore タブでそれを編集でき、モデルはストーリーを読んで新しいバージョンを提案でき、バージョンをエントリに書き込むこともできます。 |
| [Lorebook VCS](lorebook-vcs.md) | ロアブックのエントリのリビジョン履歴です。 |
| [Manga Generator](manga-generator.md) | ストーリーのパートを、ページとコマからなる漫画のスクリプトと、画像生成用のタグに変換します。 |
| [Tools for the model](tools.md) | ジェネレーターの**ツール**ボタンです。モデルが使えるツールスイート（名前、場所）と、そのカテゴリを選びます。 |
| [Name generator](name-generator.md) | モデルが名前を考え出す代わりに使う名前です。マルコフ連鎖による約1270の名前リストがあります。 |
| [Name provider](name-provider.md) | モデルが選べる実在の名前です。約100か国の名と姓を、原語の綴りで収録しています。 |
| [Place provider](place-provider.md) | モデルが調べられる実在の場所です。都市、海、湾、川、山などを座標と国とともに収録し、場所の周辺にあるものや2地点の距離も調べられます。 |
| [Real Language Translator](real-language-translator.md) | 実在の言語（日本が舞台のストーリーなら日本語）でキャラクターの台詞を表現します。モデルのために英語を裏に残し、読者はクリックで確認できます。 |
| [Reviewer](reviewer.md) | モデルが書くストーリーのパートのレビューです。読者の反応や批評を含みます。 |
| [Side Query](side-query.md) | ストーリーの隣で、ブックについてモデルとチャットします。 |
| [Converter](sillytavern-converter.md) | ストーリーの隣に SillyTavern のチャットを表示し、モデルがそこから用意するターンの詳細で、チャットをストーリーとして書き直します。または、古いブック（バックアップまたはブック自体から）のパートをその指示とともに表示し、書き直しに使います。 |
| [State Tracker](state-tracker.md) | 追跡対象のキャラクターの現在の状態（服装、持ち物、手元の武器、怪我、気分、または独自のカテゴリ）をプロンプトに入れ、モデルがそれを守るようにします。 |
| [Story Notes](story-notes.md) | プロット、アイデア、世界のルールのための、独自のページ（タグとページ間のリンク付き）からなる小さな wiki をサイドバーに表示します。プロットウィザードとエージェントは、許可したページを読み、変更できます。 |
| [Temporary NPCs](temporary-npcs.md) | 脇役を、名前とテキストとして、すべてのブック、フォルダー、または1冊のブック向けに保持します。チェックボックスで、そのブックのターンのプロンプトに入れられます。Lore Generator で書かせることもできます。 |
| [Read Aloud](tts-reader.md) | 公開されたブックを、ビューアーでお使いのデバイスの音声で読み上げます。 |
| [Chinese localization](chinese-localization.md) | 簡体字中国語をユーザーインターフェースの言語として追加します。 |

<a id="installing"></a>

## インストール

拡張機能は、Marginalia のインストール全体のために**管理者**が、*Admin → Extensions* でインストールします。拡張機能は JAR ファイルで、**拡張機能を読み込む（.jar）**でアップロードします。詳しくは[拡張機能の管理](../administration/extensions.md)を参照してください。

インストールされた拡張機能は、すべてのユーザーが使えます。Marginalia の実行中に読み込まれた拡張機能は、その後に開いたウィンドウに表示されます。ブックを閉じて開き直す（またはページを再読み込みする）と表示されます。

!!!warning バージョンを一致させる
拡張機能は、Marginalia の特定のバージョンのユーザーインターフェースに組み込まれます。別のバージョン用に作られた拡張機能は、動作しなくなったり、アプリケーションの一部を壊したりすることがあります。お使いの Marginalia のバージョンに付属する拡張機能を使ってください。
!!!

上記の拡張機能は Marginalia のソースコード（`marginalia/plugins`）の一部で、別途ビルドされます。[プラグインの README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)を参照してください。

<a id="extensions-on-a-phone"></a>

## スマートフォンでの拡張機能

[スマートフォン向けレイアウト](../phone.md)には専用のクラスがあるため、拡張機能が対応している必要があります。Arc Outline、Author's Note、Beta Readers、Chapter Marker、Character Tracker、Instruction Exporter、Reviewer は対応しています。Side Query、Lore Generator、Lorebook VCS は、スマートフォンでは何も追加しません（[スマートフォンで Marginalia を使う](../phone.md#extensions)を参照）。Name generator、Name provider、Place provider、Gemma 4 tools fix、Google Gemini には専用の画面がありません（Google Gemini はモデルダイアログにプロバイダーを追加するだけで、これはスマートフォンにもあります）。また、Chinese localization は、スマートフォンのメニューの言語セレクターにあります。拡張機能のインストールは Admin ページから行いますが、スマートフォンにはそのページがありません。

<a id="extension-settings"></a>

## 拡張機能の設定

設定を持つ拡張機能は、**設定 → Extension Settings**（*設定*ページの3番目のタブ）にセクションを追加します。これらの設定は、*設定*のほかの項目と同様にあなたのアカウントに属し、その**保存**ボタンで保存されます。

<a id="where-extension-data-is-kept"></a>

## 拡張機能のデータの保存場所

拡張機能は、データを、そのデータが属するものと一緒に保持します。レビューはストーリーのパートと、会話はブックと、リビジョンはロアブックと一緒です。そのため、[データベースのバックアップ](../administration/database-backups.md)に含まれます。[ブックのバックアップ](../books/backups.md)やエクスポートにも含まれるかどうかは、各拡張機能のページに説明があります。

拡張機能をアンインストールしても、そのデータは削除されません。再びインストールすると、元に戻ります。
