---
label: Google Gemini
order: 14
---

# Google Gemini

Google の Gemini モデルを[推論プロバイダー](../inference-providers.md)として追加します。OpenAI 互換の API ではなく、Google 独自の API を使います。

Google は OpenAI 互換のエンドポイントも提供しており、通常の *OpenAI Compatible* プロバイダーで利用できます。この拡張機能は Gemini API と直接通信する（Google Gen AI SDK を使う）ため、互換エンドポイントにはない機能が使えます。推論として表示される**モデルの思考の要約**、Gemini 3 の思考レベル、それ以前のモデルの思考バジェット、安全フィルター、そして Google が報告する正確なトークン数です。

!!!warning あなたの物語の本文は Google に送られます
このプロバイダーを使う AI へのリクエストはすべて、Google のサーバー（`generativelanguage.googleapis.com`、または設定したプロキシ）に送信されます。物語、ロアブックの項目、要約を含むプロンプト、モデルの回答、エージェントやコマンドが送るファイルや画像がその対象です。送られた内容がどう扱われるか（保存期間や、モデルの改善に使われるかどうか。これは API キーのプランによって異なります）は、Gemini API に関する Google の利用規約とプライバシーポリシーで定められています。他のプロバイダーは、あなたが選んだサーバー（自分のサーバーの場合もあります）に送信します。Google に送ってはならない文章には、このプロバイダーを使わないでください。他のユーザーと共有しているサーバーで、管理者がこのプロバイダーの AI を共有すると、その AI を使う全員の物語の本文が Google に送られます。
!!!

<a id="installing"></a>

## インストール

[拡張機能の管理](../administration/extensions.md)で説明されているとおり、*Admin → Extensions* で拡張機能を読み込みます。
JAR ファイルは大きめ（約 14 MB）です。Google の SDK と、その SDK だけが必要とするライブラリが含まれているためです。Marginalia の他の部分はこれらを使いません。

読み込むと、推論プロバイダーのダイアログの **Type** 一覧に **Extension** という項目が追加され、*Per Type Settings* タブの上部にある **Provider** 一覧で **Google Gemini** を選べるようになります（選択肢がこれだけの間は、自動的に選ばれます）。
AI を提供する拡張機能が読み込まれていない場合、**Extension** は表示されません。

<a id="adding-a-gemini-provider"></a>

## Gemini プロバイダーの追加

1. [Google AI Studio](https://aistudio.google.com/apikey) で API キーを取得します。
2. **Inference Providers** タブで **Add Inference Provider** をクリックし、**Name** を入力して、タイプに **Extension**、プロバイダーに **Google Gemini** を選びます。
3. *General Settings*（コンテキストサイズ、応答サイズ、[推論](#reasoning)）と、*Per Type Settings* タブにあるプロバイダーの設定を入力してから、**Test Connection** をクリックします。

![Extension タイプのプロバイダーの一般設定](../../images/plugin-googlegenai-general.png)

![Google Gemini プロバイダーの Per Type Settings](../../images/plugin-googlegenai.png)

これで、このプロバイダーは他のプロバイダーと同じように一覧に表示され、*Type* 列にはプロバイダー名が表示されます。

![Google Gemini プロバイダーが表示された Inference Providers の一覧](../../images/plugin-googlegenai-list.png)

| 項目 | |
|---|---|
| **Api Key** | Google AI Studio のキーです。暗号化して保存され、再び表示されることはありません。プロバイダーの編集時に別のキーを入力するには、**Reset** をクリックします。 |
| **Model** | 使用するモデルです（例: `gemini-2.5-flash` や `gemini-3-pro-preview`）。**Refresh** をクリックすると、あなたのキーで文章の執筆に使えるモデルが一覧表示されます。一覧にない名前を直接入力することもできます。 |
| **URL** | 省略可能です。空欄の場合は Google の API（`generativelanguage.googleapis.com`）を使います。プロキシ経由でリクエストを送る場合に設定します。 |
| **Timeout (seconds)** | Google からの応答を待つ時間、および書き始めた後に続きの文章を待つ時間です。既定値は 300 です。 |
| **Retries** | Google がレート制限（429）やサーバーエラー（5xx）を返した場合や、接続できない場合に、リクエストを再試行する回数です。既定値は 2 で、0 にすると再試行しません。 |
| **Turn off the safety filters** | 調整可能な安全カテゴリ（嫌がらせ、ヘイトスピーチ、性的に露骨な表現、危険なコンテンツ）に対して `BLOCK_NONE` を送信します。フィクションはこれらのフィルターに引っかかることがよくあります。ただし、何を送っても Google がブロックするコンテンツもあります。 |

**Test Connection** は、ダイアログに入力されている値を使って（保存する前の状態で）モデルの一覧を取得し、選んだモデルに数トークン分の応答を求めます。

<a id="reasoning"></a>

## 推論

推論の設定は、他のプロバイダーと同じく、プロバイダーの一般設定にあるものを使います。

- **Enabled Reasoning** がオフの場合、モデルは既定どおりに思考し、その思考は表示されません。
- オンの場合、モデルは思考の要約を送り、それが物語のパートの推論として表示されます。**Reasoning Effort** では、どの程度思考させるかを設定します。Gemini 3 のモデルでは思考レベル（低、中、高）になり、それ以前のモデルでは 1 024、8 192、24 576 思考トークンのバジェットになります。**None** はオフと同じです。**Custom** の場合、モデルは既定と同じ量だけ思考します。

思考トークンは生成トークンとして数えられ、設定した応答サイズの中から消費されます。モデルが応答サイズをすべて思考に使うと、物語のパートは空で返され、応答サイズを使い切ったというエラーが表示されます。**Max Response Tokens** を増やすか、思考の度合いを下げてください。

<a id="what-works"></a>

## 使える機能

物語に必要な機能は、すべて OpenAI 互換のプロバイダーと同じように使えます。ストリーミング、生成の停止、要約、[モデルを呼び出す拡張機能](index.md)、モデルが呼び出せる関数（[名前ジェネレーター](name-generator.md)がいくつか提供しています）、メッセージに添付する画像やファイルです。ユーザーが使ったトークンは、Google が報告する数値をもとに **Tokens sent** と **Tokens generated** の列に集計され、共有プロバイダーの[制限](../inference-providers.md#limits-of-shared-providers)も適用されます。

物語内に表示されるトークン数（パートやプロンプトのサイズ）は、Google が数えます（モデルの `countTokens` リクエストを使います）。これは文章ごとに一度だけで、結果は記憶されます。Google に問い合わせできない場合（キーがない、ネットワークがない、エラーが起きた）は、Marginalia が 1 分間は自分で数を推定し、その後あらためて Google に問い合わせます。別の保存処理が行われている間に保存または編集された文章も、推定値になります。推定値は、Google が課金する数とは少し異なります。プロンプトと一緒に送られるロアの画像も、同じ方法で Google が数えます。

<a id="when-the-extension-is-not-loaded"></a>

## 拡張機能が読み込まれていない場合

拡張機能をアンロードしても、作成したプロバイダーは *Extension: google-genai* というタイプで一覧に残り、拡張機能を読み込めば再び使えるようになります。読み込まれていない間は、そのプロバイダーを使う本では生成ができません。エラーメッセージで、拡張機能を読み込むか別のプロバイダーを選ぶよう案内されます。プロバイダーを開いて一般設定を変更することは引き続き可能です。Gemini の設定は拡張機能が読み込まれているときにだけ表示され、それ以外のときに変更されることはありません。

<a id="not-supported"></a>

## 対応していないもの

- **Vertex AI**（プロジェクトと認証情報を使う Google Cloud）。対応しているのは Gemini API の API キーのみです。
- 画像生成や、Gemini のその他の出力形式。書き出されるのはテキストのみです。
