---
label: 音声サーバーのセットアップ
order: 28
---

# オーディオブック用の音声サーバーをセットアップする

[オーディオブック](audiobook.md)拡張機能には、HTTP で接続できる **Chatterbox-TTS-Server**（[devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server)、FastAPI、MIT ライセンス）が必要です。このページはサーバー側の説明です。ここに書かれている内容は 1 台のマシン（32 GB の AMD Radeon AI PRO R9700、前段に LiteLLM、`llama-server` はルーターモード）で試したものです。お使いのハードウェアやプロキシによっては、別の値が必要になることがあります。

<a id="which-setup-is-yours"></a>

## どの構成にあてはまりますか？

| あなたの状況 | すること |
|---|---|
| 音声サーバーが**別のマシン**、CPU 上、または**言語モデルと並べて**置ける余裕のあるカード上で動く | サーバーを起動し、そのアドレスをバックエンドに入力し、**GPU ロックは選びません**。ほかに必要なことはありません。 |
| 音声サーバーと言語モデルが**1 枚のカードを共有**していて、両方は収まらない | [GPU ロック](../administration/gpus.md)が必要です。その**取得**の手順でカードを空けて音声サーバーを起動し、**解放**の手順で音声サーバーを停止します。このページの残りの部分が該当します。 |
| 言語モデルがクラウドモデルである | 空けるものはありません。音声サーバーは好きな場所で動かし、GPU ロックは選びません。 |

つまり、**事前リクエストと事後リクエストが必要になるのは、2 つのモデルが 1 枚の GPU を交代で使う場合だけです。**交代を実現するのがこれらのリクエストで、プラグインは各パートごとではなく、*バッチ*（1 回のクリックで開始したものすべて）の前後に 1 回ずつ送ります。

<a id="1-the-speech-server"></a>

## 1. 音声サーバー

`GET /api/model-info` が応答するように、Chatterbox-TTS-Server をコンテナ（またはソースから）で実行してください。重要な点は次のとおりです。

- **モデル。**Turbo（`chatterbox-turbo`）が拡張機能の既定で、テストでも最も良い音でした。多言語モデルが必要なのは、本の言語とは別の言語のテキストを読む場合だけです。モデルはサーバーの `config.yaml`（または `POST /save_settings` と `POST /restart_server`）で設定します。バックエンドの*音声モデル*は、GPU ロックの取得手順のあとにサーバーが読み込んでいるモデルと同じでなければなりません。
- **日本語にはイメージに `pykakasi` が必要です。**これがないと、サーバーは *pykakasi not available - Japanese text processing skipped* とログに出力し、漢字を誤って読みます。Dockerfile に `RUN python3 -m pip install --no-cache-dir pykakasi` を追加してください（`COPY . .` の前に）。ヘブライ語、ロシア語、中国語のパッケージにも、同じように何も知らせずに処理を飛ばす仕組みがあります。
- **声**は、サーバーの `reference_audio/` フォルダにあるファイルです（消えないようにマウントしてください）。拡張機能は、バッチの前に、キャストのクリップをクリップのハッシュから作った名前で自動的にアップロードします（`POST /upload_reference`）。サーバーには削除の呼び出しがないため、クリップはそこに溜まっていきます。
- サーバーには**認証がありません**。ポートを公開しないでください。プライベートネットワークにない場合は、前段にプロキシを置いてください。
- `restart: "no"` は、ほかの何かがオンデマンドで起動するコンテナ向けです。`restart: unless-stopped` は起動時に立ち上げて、何もしないままカードを占有します。

バックエンド（*Settings → Extension Settings → Audiobook Settings*）にアドレスを入力し、該当する場合は*サーバーはこのマシンまたはローカルネットワークにあります*にチェックを入れ、**接続をテスト**を押します。*the server answers, the model is loaded* と表示されれば成功です。
拡張機能は `/tts`（声、言語、誇張、CFG ウェイト、温度、速度、シードという全パラメーター）と、`GET /api/model-info`、`/get_predefined_voices`、`/get_reference_files`、`/upload_reference` を使ってサーバーと通信します。プロキシがサーバーとの間にある場合は、これらすべてを通す必要があります。

<a id="higgs-audio-v3-in-comfyui"></a>

## ComfyUI の Higgs Audio v3

音声モデルが **Higgs Audio v3 in ComfyUI** のバックエンドは、Chatterbox-TTS-Server ではなく、[TTS Audio Suite](https://github.com/comfyanonymous/ComfyUI) のノードを備えた [ComfyUI](https://github.com/diodiogod/TTS-Audio-Suite) と通信します。アドレスは ComfyUI のもの（例: `http://gpu-server:8188`）です。同じ AMD R9700 上の `yanwk/comfyui-boot:rocm` イメージでセットアップしました。

1. **スイートをインストールします。**ComfyUI の `custom_nodes` フォルダ（`git clone https://github.com/diodiogod/TTS-Audio-Suite`）に入れます。Python パッケージはコンテナ内に入ります。コンテナを作り直しても残るようにするには、pip にボリューム上のフォルダを指定します。コンテナの環境に `PIP_USER=true` を追加し、`./storage/local:/root/.local` をマウントしてください。
2. **pip にイメージの torch を置き換えさせないでください**（CUDA ビルドが ROCm ビルドを置き換えてしまいます）。インストール済みのバージョンをファイルに書き出し、それを制約としてインストールします。
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   スイートの `install.py` を丸ごと実行しないでください。torch が再インストールされることがあります。`librosa` は `requirements.txt` に含まれておらず、これがないとスイートは読み込まれません。
3. **モデル**: `hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b`（約 8 GB）を用意するか、初回にスイートにダウンロードさせます。グラフィックスカードのメモリを約 8 GB 使います。
4. ComfyUI とノードが揃っていれば、バックエンドの**接続をテスト**で、ノードのモデルとともに *the server answers* と表示されます。

拡張機能が行うことは次のとおりです。キャストのクリップを ComfyUI の入力フォルダにアップロードし（`POST /upload/image`、クリップから作った名前で）、スイートの声とクリップを `GET /object_info` で一覧にし、パートごとに独自のワークフローを `/prompt` に送信し、`/history` で待機し、`/view` から音声を取得します（このワークフローは、TTS ノードの生成情報をコアの `PreviewAny` ノードにも渡します。スイートはエラー時に 1 秒の無音と成功扱いの実行を返すため、パートが失敗したことは生成情報だけでわかり、その場合はパートを保持せず、理由とともに失敗させます）。Marginalia 側に ffmpeg があれば flac で受け取り、最後の単語の後ろを切り詰め、フェードアウトさせて mp3 または wav として保存します。ffmpeg がなければ ComfyUI の mp3 をそのまま、切り詰めずに使います（その場合、wav での保存は動作しません）。**パートごとに、`{"free_memory": true}` を付けて `POST /free` を呼び出します。**R9700 では、読み込み済みのモデルで 3 パート連続すると、グラフィックスカードがクラッシュしました（`HSA_STATUS_ERROR_EXCEPTION`、ComfyUI が終了）。パートの合間にメモリを空にすると、モデルを読み込んだまま、これを避けられます。1 パートあたり約 3 秒かかります。ComfyUI の起動と停止は、音声サーバーと同じ種類のリクエストでバッチの前後に行います（[手順](#the-steps)）。

**AMD カードでは fp32 を使ってください。**精度が `auto`（R9700 の ROCm 7.2 では bf16）だと、多くのパートが意味不明の音声になったり、効果音（「叩く」という一文が 11 回のノック音になりました）や別人の声になったりしました。シードを変えても運が変わるだけでした。同じパートを fp32 にすると、一語一句正確でした。バックエンドの**精度**は既定で fp32 で、カードのメモリを約 16 GB 使います。スイートの Granite 音声認識にも bf16 で同じ問題があり（2 回目の認識から意味不明になります）、拡張機能はこちらも float32 で実行します。

**クリップのクリーンアップ**（[クリップのクリーンアップ](audiobook.md#cleanup-of-clips)）では、同じスイートのノードをさらに 2 つ、`VocalRemovalNode`（分離モデル）と `VoiceFixerNode` を、ComfyUI の `LoadAudio` と `SaveAudio` とともに使います。ほかのノードパックは必要ありません。スイートはモデルを初回使用時にダウンロードします（MelBand Roformer モデルは各約 900 MB）。R9700 では、MelBand モデル（ボーカル、ノイズ除去）とボイスフィクサーが動作し、16 秒のクリップで約 25 秒でした。UVR モデルは最初は動きませんでした。

- `UVR-DeEcho-DeReverb`（*Remove echo* と *Film or game clip* が使用）は `module 'samplerate' has no attribute 'resample'` で失敗しました。コンテナには `samplerate` 0.1.0 が入っていましたが、これはシステムライブラリ `libsamplerate` を必要とするラッパーで、イメージにはそれがありません。現行のパッケージは自前で持っているので、torch の固定を付けてインストールし、ComfyUI を再起動してください。
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  そのあと、残響除去は 16 秒のクリップで約 5 秒でした。
- `UVR-DeNoise` はダウンロードに失敗しました（スイートのアドレスが 404 を返しました）。使うには、ファイルを `models/TTS/UVR/` に手作業で置いてください。MelBand のノイズ除去モデルにはこの手順は不要で、既定のクリーンアップで使われるのもこちらです。

スイートの **Fish Audio S2 Pro** エンジンは、このカードでは動作しませんでした。音声が無効な数値（NaN）になりました。Higgs Audio v3 の重みは、研究用・非商用のライセンスのもとにあります。
<a id="dramabox-in-comfyui"></a>

## ComfyUI の DramaBox

音声モデル **ComfyUI の DramaBox** のバックエンドは、Higgs と同じ ComfyUI と同じ [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite) を使います(上記の手順 1 と 2)。違いは次のとおりです。

- **モデル**は、初めて使うときにスイートがダウンロードします(約 16 GB)。グラフィックスカードのメモリを約 24 GB 使うため、32 GB のカードでは Higgs と一緒に載せることはできません。CUDA または ROCm に対応したカードが必要です。
- ComfyUI にノード `DramaBoxEngineNode` があると、**接続をテスト**は、モデルについて*サーバーが応答しています*と表示します。
- 拡張機能は、ノードの既定の設定(`duration_multiplier` 1.1、`memory_mode` fast、`precision` auto)で独自のプロンプトを送り、Higgs の場合と同様に、生成のたびにメモリを解放します。
- **1 つの ComfyUI で Higgs と DramaBox を使う場合**: エンジンが切り替わるとき、拡張機能はまず ComfyUI にモデルをアンロードさせます。バックエンドごとに専用の [GPU ロック](../administration/gpus.md)を用意し、その解放時に、[後述](#one-gpu-for-the-model-and-the-speech)のとおり ComfyUI を停止するようにしてください。ComfyUI は、アンロードしたモデルをサーバーのメモリに残すことがあるためです。
- モデルは **LTX-2 Community License** の下で提供されています。[DramaBox](audiobook.md#dramabox-acted-emotions)を参照してください。

<a id="one-gpu-for-the-model-and-the-speech"></a>

## モデルと音声で 1 つの GPU を使う

言語モデルを載せているカードには、音声モデルを載せる余裕がありません。管理者は [Admin → GPUs](../administration/gpus.md) で入れ替えの設定を一度だけ行います。そこで、GPU と、その GPU に載せられるものごとのロックを用意し、言語モデルの AI と音声バックエンドでそれぞれのロックを選びます。どのプロキシでも手順は同じです。

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

音声バックエンドのバッチ(またはサンプル)は、GPU に言語モデルが載っているときに音声ロックの取得ステップを実行し、そのあと全部のピースを処理します。その後も GPU には音声サーバーが載ったままになります。言語モデルへの次のリクエストはバッチの完了を待ち、音声ロックの解放ステップ(サーバーの停止)を実行してから先へ進みます。バッチやサンプルが続けて実行されても、入れ替えのコストは一度しかかかりません。

**順序は変更できません。** テストでは、言語モデルがカードを使っている間に音声コンテナを起動したところ、ホストのメモリが埋まりました(RAM 30 GB、スワップ、そして OOM キラーが他のサービスを停止させました)。アンロードは**必ず先に**行ってください。取得ステップのうち最初に失敗したものでリストが終了するため、カードがいっぱいの状態で何かが起動することはありません。また、解放ステップが失敗した場合は、次のロックはまったくロードされず(GPU がまだ埋まっている可能性があるため)、ジョブはエラーで失敗します。解放ステップは、どれかがどうなっても、すべて実行されます。

**1 つの ComfyUI で動かす Higgs、DramaBox、音声認識、クリップのクリーンアップ**には、それぞれ専用のロックを用意し、すべて同じステップにします(取得: 言語モデルをアンロードして ComfyUI を起動、解放: ComfyUI を停止)。ComfyUI はアンロードしたモデルをサーバーのメモリに残します(fp32 の Higgs で約 16 GB)。テストでは、その隣で音声認識をロードしたところサーバーのメモリが足りなくなりました。ロックをそれぞれに用意すれば、切り替えのたびに ComfyUI が再起動され、ロードされるのは常に 1 つだけになります。

サーバー内でモデルをアンロードするのではなくコンテナを*停止*する理由: サーバー内でのアンロードでは、モデルの入れ替えを何度も繰り返したあとにカードの約 1 GB が占有されたままになりました。コンテナを停止すればすべて解放されます。

<a id="the-steps"></a>

### ステップ

各ステップは、メソッド、アドレス、ヘッダー、本文、タイムアウト、実行後の待機時間(秒)で構成されます。ヘッダーは暗号化されて保存されるため、プロキシのキーを書き込めます(`Authorization: Bearer ...`)。すべての前段に LiteLLM を置く場合、音声ロックのステップは次のとおりです(*Before 1* から *3* が取得ステップ、*After 1* が解放ステップです)。

| | メソッドとアドレス | ヘッダー | 本文 | 動作 |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`、`Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | 言語モデルをアンロードします。フック自身が応答し、1〜2 秒かかります。 |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | 音声コンテナを起動し、サーバーの準備ができたら応答します(約 13 秒)。 |
| Before 3(サーバーがモデルなしで起動する場合のみ) | `POST http://litellm:4000/gpu/tts/load` | | | モデルをロードします(8〜14 秒、初めてダウンロードするときは 50 秒)。 |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | コンテナを停止します(1 秒未満)。 |

**Higgs** のバックエンドでは、*Before 2* は `POST http://litellm:4000/gpu/comfy/start` です(ComfyUI が起動すると応答し、約 15 秒かかります。モデルは最初のピースでロードされます)。*Before 3* はなく、*After 1* は `POST http://litellm:4000/gpu/comfy/stop` です。2 つのパススルーは `tools/gpu-control` の README に記載されています。

言語モデルは自動的に戻ります。次の通常のリクエストでルーターがロードします(大きなモデルでは約 1 分かかります。[プロンプトキャッシュフック](../prompt-cache.md)を使っていれば、セッションのキャッシュが復元されます)。そのため、バッチのあとに言語モデルのためのリクエストを送る必要はありません。

LiteLLM を使わない場合は、同じリクエストを、コンテナの起動と停止を行うものに送ります。守るべき決まりは上記の順序だけです。

<a id="what-answers-those-addresses"></a>

### これらのアドレスに応答するもの

- **`X-Llama-Unload`** には、LiteLLM のフック `gpu_unload.py` が応答します。コードを含む説明は[別のモデルのために GPU を解放する](../prompt-cache.md#freeing-the-gpu-for-another-model)にあります(キャッシュフックがなくても動作します)。ルート `openai/*` では、本文のモデル名が `openai/` で始まっている必要があります。別の名前の場合は、モデルがアンロードされた*あとに* 400 が返されます。
- **`/gpu/tts/start`、`/stop`、`/load`** は、リポジトリにある小さなコントローラー `tools/gpu-control` への LiteLLM の**パススルーエンドポイント**です。コントローラーは名前を指定してコンテナを起動・停止します。その README には、**Docker ソケットプロキシ**を使った compose ファイル(コントローラーがコンテナの起動と停止だけを行えるようにするためのものです。ソケット自体はホストの root 権限に相当します)と、間違えやすい設定である `POST=1`、`ALLOW_START=1`、`ALLOW_STOP=1`、**`CONTAINERS=0`** が記載されています。LiteLLM では次のようにします。

  ```yaml
  general_settings:
    pass_through_endpoints:
      - path: "/gpu/tts/start"
        target: "http://gpu-control:8000/chatterbox/start"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/stop"
        target: "http://gpu-control:8000/chatterbox/stop"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/load"
        target: "http://chatterbox:8004/restart_server"
  ```

  (コンテナの名前は `chatterbox` で、`GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info` はコントローラーに何を待つかを伝えます。コントローラーのトークンはその `.env` と LiteLLM の環境にだけ置かれ、Marginalia が持つのは LiteLLM のキーだけです)。
- **すべてのコンテナと LiteLLM は Docker ネットワークを共有します**(`docker network create ai`、一度だけ実行します)。各 compose ファイルに `networks: [default, ai]` と外部ネットワーク `ai` を書いてください。手作業で行った `docker network connect` は、コンテナが再作成されると失われます。

<a id="checking-it"></a>

## 動作の確認

1. `curl http://<speech server>/api/model-info` が応答します(起動後は `loaded` が true になります)。
2. バックエンドの*接続をテスト*で、モデルがロードされていると表示されます。サーバーを起動するのが GPU ロックだけの場合は、ロックを選んだ状態でテストしてください。*サーバーは応答していますが、モデルはロードされていません*と表示されるのは、停止してから起動した直後で、まだロードが必要な状態です。
3. **音声に変換**で短いパートを 1 つ変換します。ウィンドウにピースが作られていく様子が表示されます。終わったあとは、音声コンテナが停止し、`nvidia-smi` / `nvtop` / `rocm-smi` でカードが再び空いていることが確認できるはずです。
4. モデルのロード後の最初の呼び出しに時間がかかる場合は、エンジンのウォームアップです(一度だけで、最初の実行では 28 秒かかりましたが、その後は見られませんでした)。
<a id="troubleshooting"></a>

## トラブルシューティング

| 症状 | 原因 |
|---|---|
| *No model is loaded* / 503 "TTS engine model is not currently loaded" | サーバーがモデルを読み込まない状態で起動しています(モデルを一度アンロードする起動ラッパーなど)。ロックの取得ステップに、ステップ **Before 3** を追加してください。 |
| 最初のいくつかのピースは作られるが、その後サーバーが *Model not loaded* と答え、ログに `Request received for /api/unload` が出る | Marginalia 以外の何かがモデルをアンロードしています(拡張機能が `/api/unload` を呼ぶことはありません)。典型的なのは、コンテナ内の起動ラッパーが、サーバーが応答するのを待ってから「起動を軽くするため」にモデルをアンロードしている場合です。シングルスレッドのサーバーが処理中だったため、このラッパーの待機が最初のピースのあとにしか終わらず、アンロードがバッチの途中で割り込むことがあります(コンテナのログに `urllib` のタイムアウトのトレースバックがあれば、それはこのラッパーが待機している跡です)。compose ファイルで探すべきパターンは `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"` です。これを `command: ["python3", "server.py"]` に置き換えてください。起動だけでロード済みの Turbo が得られ、アンロードは起動後にカードを空けておくためだけのものでしたが、コントローラーが起動と停止を行うコンテナにはそれは不要です。誰が送ったのかを確かめるには、拡張機能のログ(*Admin → Extensions → Log*)を読んでください。バッチの前後のすべてのリクエストについて、宛先アドレスと応答があった時刻、そしてピースの開始と終了が記録されています。GPU ロックのステップはアプリケーションのログにあります。ログがバッチの実行中と示している間に届いたアンロード、またはリストにないアドレスから届いたアンロードは、拡張機能によるものではありません。 |
| バッチが途中で止まり(拡張機能のログに *Cannot reach* と出るか、サーバーのログが途中で途切れている)、手動で再起動すると動く | サーバーが停止しています。典型的には、メモリをすべて使い切ったためにシステムに強制終了されたケースです(ホストの `dmesg \| grep -i oom` に、数 GB に及ぶ `python3` プロセスが見つかります)。その場合、拡張機能が自分でサーバーを再起動し(バッチ後のリクエスト、GPU ロックの解放と取得のステップ、そのあとバッチ前のリクエストの順)、そのピースを一度だけ作り直します。サーバーを復旧できない場合や、すぐにまた落ちてしまう場合は、バッチの残りがすべてただちに失敗し、ログに理由が記録されます。メモリをリークするサーバーがここまで至らないようにするには、バックエンドの **サーバーを再起動するまでのピース数** を設定し(たとえば 100)、コンテナには `mem_limit` を付けて、システムがそのコンテナだけを強制終了するようにしてください。 |
| ComfyUI 上の Higgs:約 15 ピースを過ぎると、ComfyUI を再起動するまで、すべてのピースが *Higgs failed on the server: CUDA out of memory* (`Tried to allocate 1.45 GiB`)で失敗する | Higgs のオーディオコーデックが解放されません。transformers 5.15.1 は、読み込んだすべてのコーデックをキャッシュに保持しており(`HiggsAudioV2TokenizerModel` のメソッドに対する `@lru_cache`)、モデルを再読み込みするたびに fp32 でカードの約 770 MB を消費します。ComfyUI がモデルをアンロードしたあとは、スイートがピースごとに再読み込みを行います。バックエンドの **サーバーを再起動するまでのピース数** を 10 に設定するか、transformers が修正されるまで、スイートがモデルを破棄するとき(`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`)にそのキャッシュをクリアしてください。 |
| 変換がプロキシの応答とともにただちに失敗する | GPU ロックの最初の取得ステップが失敗しました(キーの誤り、アンロード用ルートが見つからないなど)。リストはここで意図的に止まります。 |
| バッチを開始するとホストのメモリが足りなくなる | 言語モデルがまだカード上に残っていました。音声ロックにアンロードのステップがないか、それが先頭にないか、または言語モデルの AI に同じ GPU のロックが設定されていません。 |
| 日本語が意味不明な音声で読み上げられる | サーバーのイメージに `pykakasi` がありません。また、そのピースにはバックエンドも多言語対応のものを使う必要があります。 |
| プロキシ越しでクリップのアップロードが失敗する | プロキシはマルチパートのボディ(`/upload_reference`)をそのまま通す必要があります。LiteLLM のパススルー経由では未検証です。動作するようになるまでは、サーバーの音声ファイル(`predefined:Name.wav`)を使ってください。 |
| 他のユーザーのバッチが、あなたのバッチの最中にモデルをアンロードする | 1 枚のカードを使うすべてのバックエンドと AI が、同じ [GPU](../administration/gpus.md) のロックを指定する必要があります。そうして初めて順番に処理されます。ロックのないバックエンドは誰も待ちません。同じカードを使う 2 つの Marginalia インストールは、GPU を共有しません。 |
