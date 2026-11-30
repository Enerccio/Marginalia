---
label: Google Gemini
order: 14
---

# Google Gemini

Google の Gemini モデルを[推論プロバイダー](../inference-providers.md)として追加します。OpenAI 互換 API ではなく、Google 独自の API を使います。

Google は OpenAI 互換のエンドポイントも提供しており、こちらは通常の *OpenAI Compatible* プロバイダーで利用できます。この拡張機能は Gemini API（Google Gen AI SDK）と直接通信するため、互換エンドポイントでは得られない機能が使えます。推論として表示される**モデルの思考の要約**、Gemini 3 の思考レベルとそれ以前のモデルの思考バジェット、安全フィルター、そして Google が報告する正確なトークン数です。

!!!warning あなたの物語の文章は Google に送られます
このプロバイダーを使う AI のリクエストはすべて、Google のサーバー（`generativelanguage.googleapis.com`、または設定したプロキシ）に送られます。物語、ロアブックの項目、要約を含むプロンプト、モデルの回答、エージェントやコマンドが送るファイルや画像が対象です。送られた先でどう扱われるか（保持期間や、モデルの改善に使われるかどうか。これは API キーのプランによって異なります）は、Gemini API に関する Google の利用規約とプライバシーポリシーで定められています。他のプロバイダーはあなたが選んだサーバーに送信し、それは自分のサーバーであることもあります。Google に送ってはいけない文章には、このプロバイダーを使わないでください。他のユーザーと共有しているサーバーでは、管理者がこのプロバイダーの AI を共有すると、それを使う全員の物語の文章が Google に送られます。
!!!

<a id="installing"></a>

## インストール

[拡張機能の管理](../administration/extensions.md)の説明に従って、*Admin → Extensions* で拡張機能を読み込みます。
JAR は大きめ（約 14 MB）です。Google の SDK と、その SDK だけが必要とするライブラリが含まれています。Marginalia の他の部分はこれらを使いません。

読み込むと、推論プロバイダーのダイアログの **Type** の一覧に **Extension** という項目が追加され、*Per Type Settings* タブの上部にある **Provider** の一覧で **Google Gemini** を選べるようになります（これしかない間は自動的に選択されます）。AI を提供する拡張機能が読み込まれていないと、**Extension** は表示されません。

<a id="adding-a-gemini-provider"></a>

## Gemini プロバイダーの追加

1. [Google AI Studio](https://aistudio.google.com/apikey) で API キーを取得します。
2. **Inference Providers** タブで **Add Inference Provider** をクリックし、**Name** を入力して、タイプに **Extension**、プロバイダーに **Google Gemini** を選びます。
3. *General Settings*（コンテキストサイズ、応答サイズ、[推論](#reasoning)）と、*Per Type Settings* タブにあるプロバイダーの設定を入力してから、**Test Connection** をクリックします。

![タイプが Extension のプロバイダーの一般設定](../../images/plugin-googlegenai-general.png)

![Google Gemini プロバイダーの Per Type Settings](../../images/plugin-googlegenai.png)

これでプロバイダーは他のものと同じように一覧に表示され、*Type* 列にはプロバイダー名が示されます。

![Google Gemini プロバイダーがある Inference Providers の一覧](../../images/plugin-googlegenai-list.png)

| 項目 | |
|---|---|
| **Api Key** | Google AI Studio のキーです。暗号化して保存され、再び表示されることはありません。プロバイダーの編集時に別のキーを入力するには、**Reset** をクリックします。 |
| **Model** | 使用するモデルです。例: `gemini-2.5-flash` や `gemini-3-pro-preview`。**Refresh** を押すと、あなたのキーで文章の生成に使えるモデルが一覧表示されます。一覧にない名前を入力することもできます。 |
| **URL** | 省略可能です。空欄の場合は Google の API（`generativelanguage.googleapis.com`）を使います。プロキシ経由でリクエストを送る場合に設定します。 |
| **Timeout (seconds)** | Google が応答するまで、また文章を書き始めた後に続きが届くまで待つ時間です。デフォルトは 300 です。 |
| **Retries** | Google がレート制限（429）やサーバーエラー（5xx）を返した場合、または接続できない場合に、リクエストを繰り返す回数です。デフォルトは 2 で、0 にすると再試行しません。 |
| **Turn off the safety filters** | 調整可能な安全カテゴリ（ハラスメント、ヘイトスピーチ、露骨な性的表現、危険なコンテンツ）に対して `BLOCK_NONE` を送ります。フィクションはこれらのフィルターに引っかかることがよくあります。それでも Google は、何を送っても一部のコンテンツをブロックします。 |

**Test Connection** は、ダイアログに入力されている値を使って（保存する前に）、モデルの一覧を取得し、選んだモデルに数トークン分の応答を求めます。

<a id="reasoning"></a>

## 推論

推論の設定は、他のプロバイダーと同じく、プロバイダーの一般設定にあるものです。

- **Enabled Reasoning** がオフの場合、モデルはデフォルトの方法で思考し、その思考は表示されません。
- オンの場合、モデルは思考の要約を送り、それが物語のパートの推論として表示されます。**Reasoning Effort** でどれだけ思考するかを設定します。Gemini 3 のモデルでは思考レベル（low、medium、high）、それ以前のモデルでは 1 024、8 192、24 576 の思考トークンのバジェットになります。**None** はオフと同じです。

思考トークンは生成トークンとして数えられ、設定した応答サイズから差し引かれます。モデルが思考で使い切ると、物語のパートは空で返され、応答サイズを使い切ったというエラーが表示されます。**Max Response Tokens** を増やすか、思考の度合いを下げてください。

<a id="what-works"></a>

## 使える機能

物語に必要な機能は、OpenAI 互換プロバイダーと同じようにすべて使えます。ストリーミング、生成の停止、要約、[モデルを呼び出す拡張機能](index.md)、モデルが呼び出せる関数（[名前ジェネレーター](name-generator.md)がいくつか提供しています）、メッセージに添付する画像やファイルです。ユーザーが使ったトークンは、Google が報告する数値をもとに **Tokens sent** と **Tokens generated** の列に集計され、共有プロバイダーの[制限](../inference-providers.md#limits-of-shared-providers)も適用されます。

物語内に表示されるトークン数（パートやプロンプトのサイズ）は、Google が数えます（モデルの `countTokens` リクエスト）。文章ごとに一度だけで、結果は記憶されます。Google に問い合わせできない場合（キーがない、ネットワークがない、エラーが起きた）、Marginalia は 1 分間は自分で数を推定し、その後もう一度 Google に問い合わせます。別の保存が進行している最中に保存や編集をした文章も、推定になります。推定値は Google の請求対象の数と少し異なります。プロンプトと一緒に送られるロアの画像も、同じように Google が数えます。

<a id="when-the-extension-is-not-loaded"></a>

## 拡張機能が読み込まれていない場合

拡張機能をアンロードしても、作成したプロバイダーは *Extension: google-genai* というタイプで一覧に残り、拡張機能を読み込むと再び使えるようになります。読み込まれていない間は、そのようなプロバイダーを使う本では生成できません。拡張機能を読み込むか、別のプロバイダーを選ぶよう促すエラーが表示されます。プロバイダーを開いて一般設定を変更することはできます。Gemini の設定は拡張機能が読み込まれているときだけ表示され、変更されずに保たれます。

<a id="not-supported"></a>

## 対応していないもの

- **Vertex AI**（プロジェクトと認証情報を使う Google Cloud）。対応しているのは Gemini API の API キーだけです。
- 画像生成や、Gemini のその他の出力形式。書き出せるのは文章だけです。
