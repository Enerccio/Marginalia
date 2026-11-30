---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Anthropic の Claude モデルを[推論プロバイダー](../inference-providers.md)として追加します。OpenAI 互換の API ではなく、Anthropic 独自の API を使います。

Claude は、通常の *OpenAI Compatible* プロバイダーを使い、OpenRouter などのアグリゲーター経由でも利用できます。この拡張機能は Claude API と直接通信するため（Anthropic SDK を使用）、互換エンドポイントでは得られない機能が使えます。推論として表示される**モデルの思考の要約**、Claude 4.6 以降のモデルの effort、そして Anthropic が報告・計測する正確なトークン数です。

!!!warning あなたの物語の文章は Anthropic に送信されます
このプロバイダーを使う AI のリクエストは、すべて Anthropic のサーバー（`api.anthropic.com`、または設定したプロキシ）に送信されます。物語、ロアブックの項目、要約を含むプロンプト、モデルの回答、エージェントやコマンドが送るファイルや画像が対象です。送信先でのデータの扱い（保持期間や、リクエストを拒否することがある安全対策）は、Anthropic の API の利用規約とプライバシーポリシーによって決まります。ほかのプロバイダーは、あなたが選んだサーバー（自分のサーバーの場合もあります）に送信します。
Anthropic に送ってはいけない文章には、このプロバイダーを使わないでください。ほかのユーザーと共有しているサーバーで、管理者がこのプロバイダーの AI を共有すると、それを使うすべての人の物語の文章が Anthropic に送信されます。
!!!

<a id="installing"></a>

## インストール

[拡張機能の管理](../administration/extensions.md)の説明に従って、*Admin → Extensions* で拡張機能を読み込みます。
JAR は大きめです（約 36 MB）。Anthropic の SDK と、SDK だけが必要とするライブラリが含まれています。Marginalia のほかの部分では使われません。

読み込むと、推論プロバイダーのダイアログの **Type** の一覧に **Extension** という項目が加わり、*Per Type Settings* タブ上部の **Provider** の一覧で **Anthropic Claude** を選べるようになります（これしかない場合は自動的に選択されます）。
AI を提供する拡張機能が読み込まれていないと、**Extension** は表示されません。

<a id="adding-a-claude-provider"></a>

## Claude プロバイダーを追加する

1. [Claude Console](https://platform.claude.com) で API キーを取得します。
2. **Inference Providers** タブで **Add Inference Provider** をクリックし、**Name** を入力して、タイプに **Extension**、プロバイダーに **Anthropic Claude** を選びます。
3. *General Settings*（コンテキストサイズ、応答サイズ、[推論](#reasoning)）と、*Per Type Settings* タブのプロバイダー設定を入力してから、**Test Connection** をクリックします。

| 項目 | |
|---|---|
| **Api Key** | Claude Console のキーです。暗号化して保存され、再び表示されることはありません。プロバイダーを編集するときに別のキーを入力するには、**Reset** をクリックします。 |
| **Model** | 使うモデルです（例: `claude-opus-5-5` や `claude-sonnet-5-5`）。**Refresh** をクリックすると、あなたのキーで使えるモデルが一覧表示されます。一覧にない名前を入力することもできます。 |
| **URL** | 省略できます。空欄の場合は Anthropic の API（`api.anthropic.com`）を使います。プロキシ経由でリクエストを送る場合に設定します。 |
| **Timeout (seconds)** | Anthropic の応答を待つ時間と、書き始めた後に続きの文章を待つ時間です。デフォルトは 300 です。 |
| **Retries** | Anthropic がレート制限（429）やサーバーエラー（5xx。529 *overloaded* も含みます）を返したとき、または接続できないときに、リクエストをやり直す回数です。デフォルトは 2 で、0 にすると再試行しません。 |

**Test Connection** は、ダイアログに入力されている値（保存前の値）を使って、モデルの一覧を取得し、選んだモデルに数トークンの生成を依頼します。

![Anthropic Claude プロバイダーの Per Type Settings](../../images/plugin-anthropic.png)

![Claude プロバイダーを含む Inference Providers の一覧](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## 推論

推論の設定は、ほかのプロバイダーと同じく、プロバイダーの一般設定にあるものを使います。

- **Enabled Reasoning** がオフの場合、思考に関する指定は何も送られません。デフォルトで思考するモデル（Opus 5.5 には思考しないよう指示できません）は思考しますが、その内容は表示されません。それ以外のモデルは思考しません。
- オンの場合、モデルは思考の要約を送り、物語のパートの推論として表示されます。Claude 4.6 以降では、**Reasoning Effort** はアダプティブ思考におけるモデルの effort（low、medium、high）で、どれだけ考えるかはモデルが決めます。それより前のモデル（Claude 4.5 以前。Haiku 4.5 も含みます）では、1 024、8 192、24 576 の思考トークンの予算になります。**None** はオフと同じです。

思考トークンは生成トークンに数えられ、設定した応答サイズから差し引かれます。モデルが応答サイズをすべて思考に使い切ると、物語のパートは空で返され、応答サイズを使い切ったというエラーが表示されます。**Max Response Tokens** を増やすか、effort を下げてください。Claude では、すべてのリクエストに応答サイズが必要です。プロバイダーにもプロトコルにも設定されていない場合は、16 000 が使われます。

<a id="what-works"></a>

## できること

物語に必要な機能は、OpenAI 互換プロバイダーと同じようにすべて使えます。ストリーミング、生成の停止、要約、[モデルを呼び出す拡張機能](index.md)、モデルが呼び出せる関数（[名前ジェネレーター](name-generator.md)がいくつか提供しています）、そしてメッセージに添付した画像（JPEG、PNG、GIF、WebP）、PDF、テキストファイルです。
ユーザーが使ったトークンは、Anthropic が報告する数値をもとに **Tokens sent** 列と **Tokens generated** 列に集計されます（キャッシュから読み込んだトークンと書き込んだトークンは、送信分として数えます）。共有プロバイダーの[上限](../inference-providers.md#limits-of-shared-providers)も適用されます。

物語に表示されるトークン数（パートのサイズ、プロンプト）は、Anthropic が数えたものです（モデルの `count_tokens` リクエストを使います）。数えるのは文章ごとに一度だけで、結果は記憶されます。Anthropic に問い合わせできない場合（キーがない、ネットワークがない、エラーが起きた）は、Marginalia が 1 分間は自分でトークン数を見積もり、その後もう一度試します。別の保存の処理中に保存または編集された文章も、見積もりになります。プロンプトと一緒に送られるロアの画像も、同じように Anthropic が数えます。

ほかのプロバイダーと異なる点が 2 つあります。

- **プロトコルの temperature、top p、ペナルティは送信されません。** 現在の Claude API はこれらを受け付けないため、モデルは独自の設定でサンプリングします。プロトコルの応答サイズは使われます。
- 会話はユーザーのメッセージで始まり、ユーザーのメッセージで終わる必要があります。また、Claude は回答の続きを書きません。本のプロンプトは常にこの条件を満たしています。条件を満たさない拡張機能からのリクエストは、「bad request」エラーで拒否されます。

<a id="when-the-extension-is-not-loaded"></a>

## 拡張機能が読み込まれていない場合

拡張機能をアンロードしても、作成したプロバイダーは *Extension: anthropic* というタイプで一覧に残り、拡張機能を読み込むとまた使えるようになります。読み込まれていない間は、そのプロバイダーを使う本では生成できません。エラーには、拡張機能を読み込むか、別のプロバイダーを選ぶよう表示されます。プロバイダーを開いて一般設定を変更することは引き続きできます。Claude の設定は拡張機能が読み込まれているときだけ表示され、変更されずに保たれます。

<a id="not-supported"></a>

## 対応していないもの

- **Amazon Bedrock、Google Vertex AI、Microsoft Foundry。** 対応しているのは Claude API の API キーのみです。
- プロンプトキャッシュと、Anthropic のサーバー上で実行されるツール（ウェブ検索、コード実行）。
