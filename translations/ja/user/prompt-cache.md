---
label: プロンプトキャッシュとセッション ID
order: 975
icon: database
---

# プロンプトキャッシュとセッション ID

モデルサーバーは、直前に読み込んだプロンプト（*プロンプトキャッシュ*）を保持しており、同じテキストで始まる次のリクエストでは、それをもう一度読み込まずに済みます。長いストーリーでは、これが数秒の待ち時間と数分の待ち時間の違いになります。キャッシュが役に立つのは、新しいプロンプトの出だしが古いプロンプトと同じである範囲だけです（[キャッシュが効かないことがある理由](#why-a-cache-may-not-help)を参照）。Marginalia は、リクエストが**どの種類の作業か**をサーバーに伝えることもできます。これにより、サーバーやその手前にあるプロキシが、作業の種類ごとにキャッシュを保持できます。

<a id="what-is-sent"></a>

## 送信される内容

Marginalia が作業の種類ごとに行うすべてのリクエストには、次の HTTP ヘッダーが付きます。

```
X-Session-ID: 3f9a0c1d5b7e4a2c8d6f1e0b9a7c5d3e
```

この値は、同じユーザーが同じ種類の作業をしている限り、どのブックについての作業であっても同じです。ユーザーが異なる場合や種類が異なる場合は、値も異なります。

| 種類 | リクエスト |
|---|---|
| generation | 新しいパート、**再生成**、**スワイプ**：これらのプロンプトはストーリーを共有しているため、値も共有されます。 |
| impersonate | *Impersonate*。 |
| annotate | **AI で注釈を付ける**と自動注釈。2 段階モードの 2 つ目のモデルには専用の値があります。 |
| redraft | **書き直し**と、自動注釈での書き直し。 |
| summary | 要約。 |
| agent | [エージェント](agents.md)のリクエスト。実行のたびに独自の会話が積み重なるため、実行ごとに専用の値があります。 |
| help | ヘルプアシスタント。 |
| plugins | プラグインごとに専用の値があります。*Reviewer*、**サイドクエリ**（そのタブタイトルには別の値）、**ロアジェネレーター**、**アークアウトライン**、**コンバーター**、**マンガジェネレーター**（スクリプト、タグ、翻訳にそれぞれ 1 つ）、**ストーリーボード**（スクリプト、キャスト、クリップ、クリップの変更にそれぞれ 1 つ）。 |

どの種類にも属さないリクエスト（モデルの一覧取得、接続テスト、トークン数のカウント）では、ヘッダーは送信されません。

この値は、ユーザーと種類から作られるキー付きハッシュです（キーは[データフォルダー](administration/index.md#the-data-folder)の `secret.key` から取られます）。ユーザーもブックも特定できず、誰の値なのかを割り出すこともできません。また、別のインストールでは、同じユーザーでも別の値になります。値はブックごとではなく、ユーザーと種類ごとに 1 つなので、サーバーが保持するキャッシュがそれ以上に増えることはありません。

すべてのプロバイダーがこのヘッダーを送信します。OpenAI 互換のプロバイダー、[Anthropic Claude](extensions/anthropic.md) プロバイダー、[Google Gemini](extensions/google-genai.md) プロバイダーのいずれも同様です。ヘッダーを使わないサーバーは、単に無視します。ヘッダーをオフにする設定はありません。

<a id="why-a-cache-may-not-help"></a>

## キャッシュが効かないことがある理由

サーバーがキャッシュを再利用できるのは、新しいプロンプトが古いプロンプトと**最初のトークンから**同じである部分だけです。最初の違いがあった時点でそこまでとなり、それ以降は、変わっていない部分も含めてすべて読み込み直されます。リクエストの開始時に出力される `llama-server` の行を見てみましょう。

```
selected slot by LCP similarity, sim_best = 0.163, f_keep = 0.151
```

`f_keep` は、新しいリクエストがキャッシュ済みプロンプトのどれだけを引き継いでいるかを示す割合です。1 に近ければキャッシュが使われています。ここでは 15 % しか使われていないので、キャッシュがディスクから復元されたものであっても、スロットから一度も外れなかったものであっても、プロンプトが早い段階でキャッシュ済みのものと食い違っていることになります。

**スライディングウィンドウ**を持つモデル（たとえば Gemma）やハイブリッドモデルは、キャッシュの末尾だけを捨てて途中から続けることができません。`llama.cpp` のソースコードから読み取れる範囲では、`llama-server` がキャッシュ済みプロンプトから続けられるのは、新しいプロンプトがそれを完全に延長している場合か、両者が食い違う位置以前に**コンテキストチェックポイント**がある場合だけです。チェックポイントが作られるのは、ユーザーメッセージの先頭（8192 トークン以上の間隔を空けて）と、プロンプトの終わりの少し手前だけで、スロットファイルに保存されます（作られたときは INFO 行の `appended N context checkpoint(s)` と `restored N context checkpoint(s)` で分かります）。使えるチェックポイントがなければ、`f_keep` の値にかかわらずプロンプト全体を読み直し、そのことはトレースレベル（`-lv 4`：`forcing full prompt re-processing due to lack of cache data`）でしか報告されません。ストーリーを、生成、注釈、書き直しのいずれでもメッセージの連なりとして送るのはこのためです。各パートは、ユーザーのメッセージの後に続くモデルの返答として並べられます。ユーザーの最後のメッセージにチェックポイントが置かれ、次のリクエストはそこから食い違い始めます。新しいパートは末尾にメッセージを足すだけです。ログからコールドプリフィルを見分けるには、最初の `prompt processing, n_tokens = 4096` の行に注目してください。ここでは約 7 秒後に出ていますが、プレフィックスが再利用されていれば 1、2 秒後に出ます。

[プロンプト](books/prompts.md#how-the-prompt-is-put-together)は**システムメッセージ**で始まり、ストーリーはその後に続きます。そのため、システムメッセージの内容は、リクエストごとに変わらないようにしておく必要があります。デフォルトのマスターテンプレートでは、システムメッセージには、ロアブロック、要約、作者のメモ（注釈）がこの順序で入ります。これらのどれかが 2 つのリクエストの間で変わると（よくあることです。新しいテキストによって別のロアエントリーが有効になる、要約が追加される、メモが追加または解決される、など）、キャッシュはその位置までしか有効でなくなり、その後ろのストーリー全体が読み直されます。また、ストーリーが収まらなくなると古いパートから順にプロンプトから外れるため、ストーリーの開始位置が、ターンごとに 1 パートずつ動いていきます。対策は次のとおりです。

- パートごとに変わるエントリーには、挿入モード**ユーザープロンプトの前**を指定します（[順序と挿入](lorebooks/entries.md#order-and-insertion)）。こうしたエントリーはストーリーの後ろ、プロンプトの末尾に置かれ、キャッシュを乱しません。常に成り立つ内容は、ロアブロックに残しておきます。
- [短縮版](lorebooks/entries.md#short-versions)を持つエントリーは、フィルターに一致したときにも短縮版が送信されます。ロアブロックはどのリクエストでも同じ数行になり、モデルが新たに開く内容は末尾に来ます。
- 使わないブロックはマスターテンプレートから外します（たとえば、モデルにメモを渡さないなら作者のメモ）。そうすれば、システムメッセージが変わらずに済みます。
- パートのメニューから**プロンプトを比較**を開くと、キャッシュがどこで途切れるかが分かります。このパートのプロンプトを、以前のパートのプロンプトと比較し（デフォルトでは直近のもの。ボックスには、それより前のパートとそのスワイプが一覧表示されます）、最初に食い違うメッセージに印を付けます。[プロンプトを比較](#compare-prompt)を参照してください。

<a id="compare-prompt"></a>

### プロンプトを比較

パートのメニュー（デスクトップとスマートフォン）にある**プロンプトを比較**は、「このパートでなぜキャッシュが使われなかったのか」に答えます。2 つのプロンプトのメッセージ（システムメッセージ、続いてパートごとのユーザーメッセージとモデルの返答、最後にそのターンのユーザーメッセージ）を一覧にし、それぞれに状態（同じ、変更、追加、削除）を表示します。最初に食い違うメッセージは強調表示され、それ以降のメッセージには*再読み込み*と表示されます。サーバーは最初の違いより後ろをすべて読み直すからです。表の上には次の内容が表示されます。

- 最初の違いがどこにあるか（メッセージと文字位置）と、先頭から同じである範囲がプロンプトのどれだけか（文字数と、おおよそのトークン数）。
- 違いの読み取り。**システムメッセージ**が異なる（ジェイルブレイク、テンプレート、ロア、要約、メモが 2 つのリクエストの間で変わった。最もよくある原因）、**ストーリーの途中**のパートが異なる（編集、再生成、または要約への置き換えがあった）、**ストーリーの開始位置が動いた**（最も古いパートが除外された、または要約された）、あるいは違いが**以前のプロンプトの最後のメッセージ**、つまりそのターンのユーザーメッセージだけである（ストーリーはそれを繰り返さない）、のいずれかです。最後のケースは、次のパートやスワイプが再利用できる最大の範囲です。それでもサーバーがキャッシュを使わなかった場合、原因はプロンプトではありません（スロット、モデル、セッション ID を確認してください）。

メッセージを選ぶと、最初の違いの少し手前から 2 つのテキストが並べて表示されます。比較されるのはメッセージだけです。モデル、リクエストのツール、サーバーのスロットは、保存されるプロンプトには含まれません。パートには保存されたプロンプトが必要です（作者が入力したパートや、プロンプトが保存されるようになる前に生成されたパートには、保存されたプロンプトがありません）。

以下のリクエストの種類は、切り替えたときに何が保持されるかに関わります。そのうちどれだけが使われるかは、プロンプトで決まります。
<a id="using-it-one-slot-on-disk-with-llamacpp"></a>

## 使い方：llama.cpp でディスク上の1スロットを使う

この設定が役立つのは、サーバーのメモリがキャッシュに足りない場合です。複数のスロットを置けるだけのメモリがある、ローカルの `llama-server` なら、作業の種類ごとにキャッシュを持てるので、これ以上のことは要りません。メモリが**1スロット**分しかないと、ほかの種類の作業が入るたびに物語のキャッシュが捨てられます。パートの注釈、その後の書き直し、次の生成が、そのたびにプロンプトを最初から読み直すことになります。

対処法は、種類ごとのキャッシュをディスクに保存しておき、その種類のリクエストが来たときに唯一のスロットへ入れ替えることです。`llama-server` にはスロットをファイルに保存して復元する機能があります。手前に置いたプロキシは、ヘッダーからリクエストの種類を判別できます。以下の例は [LiteLLM](https://docs.litellm.ai/) 用のフックです。

**要件：** 2026-10-08 以降の `llama-server`（llama.cpp PR #26004、*preserve context checkpoints across slot save/restore*）が必要です。それより古いものは、スロットのメモリは書き出して復元しますが、[コンテキストチェックポイント](#why-a-cache-may-not-help)は保存しません。そのため、スライディングウィンドウを使うモデル（たとえば Gemma）やハイブリッドモデルでは、プロンプトの大部分が変わっていなくても、復元のたびに全体を読み直すことになります。ビルドは `llama-server --version` で確認してください。タグが動くコンテナイメージ（`full`、`server` など）は、pull しない限り更新されません。

`llama-server` を1スロットで、ファイル用のフォルダーを指定して起動します。

```sh
llama-server -m model.gguf -c 65536 -np 1 --slot-save-path /var/cache/llama-slots
```

これを `slot_cache.py` という名前で、LiteLLM の設定ファイルと同じ場所に保存します。

```python
"""LiteLLM hook: keeps the prompt cache of llama-server on disk, one file per X-Session-ID.

llama-server runs with ONE slot (-np 1) and --slot-save-path. Marginalia sends the header X-Session-ID, a hash of the
user and the kind of work (generation, annotate, redraft...). When a request for another session arrives, the hook saves
the slot under the name of the session that was in it and restores the file of the new one (or empties the slot when
there is none yet), so every kind of work finds its own cache and only one is in memory.

A saved state fits only the model that wrote it, so the files are kept per route: the name is the route (the model_name
of the LiteLLM config) and the session, and the limits below count the files of one route. Routes never share a file,
also when they point at the same server or share a folder. After you change the model behind a route, delete its files.

The server is the one the request is going to (its api_base and api_key in the LiteLLM config); only deployments that
ask for it are touched, with `model_info` in config.yaml. One wildcard entry covers a llama-server in router mode, no
model has to be listed (the route is then the model the client asked for):

    model_list:
      - model_name: "*"
        litellm_params: {model: "openai/*", api_base: "http://llama-server:8080/v1", api_key: none}
        model_info:
          slot_cache: true              # or the settings below, each one optional:
          # slot_cache: {slot: 0, save_path: /var/cache/llama-slots, max_files: 8, max_gib: 20, model: qwen}

In router mode every model is an instance of its own with its own slots: the slot calls name the model (the model of the
request without the `openai/` of LiteLLM, or `model` of the settings), so the state is kept per server, model and slot.
This needs a llama.cpp that routes /slots (PR 19854, 2026-02).

  slot        the slot to use, default 0 (environment LLAMA_SLOT)
  model       the model the router knows, when it is not the one in the request
  save_idle_seconds
              also save the cache of the session in the slot when no request came for this long (default 0: only
              when the slot is needed for another session or model; environment LLAMA_SAVE_IDLE_SECONDS). A save
              is sent when the slot is idle, and the server does nothing else while it writes.
  models_max  the --models-max of the router, default 4 (environment LLAMA_MODELS_MAX), 0 for no limit. The router
              unloads the model used longest ago when a request needs more than that; its slot is gone with it. The hook
              follows the same order and saves that slot BEFORE the request that makes the router unload it. Requests
              that reach the router without this proxy are not seen, so it must be the only client of the router.
  save_path   the folder of --slot-save-path as THIS process sees it; without it the files are never deleted
              (environment LLAMA_SLOT_SAVE_PATH)
  max_files   keep at most this many saved caches of the route, default no limit (environment LLAMA_CACHE_MAX_FILES)
  max_gib     keep at most this many GiB of saved caches of the route, default no limit (environment LLAMA_CACHE_MAX_GIB)
When a limit is passed, the caches that were used the longest ago are deleted first.

A save, restore or erase is only sent when the slot is idle (GET /slots, is_processing): llama-server parks such a call
while a request runs, and only one parked call is released each time a request ends, so a request of another client that
arrived behind it could wait there indefinitely. Without /slots the calls are sent at once. The question and the save carry
autoload=false: the list of loaded models the hook keeps may be out of date (a GPU switch by another program unloads them
without the hook seeing it), and asking about or saving a model the router has unloaded must not load it again.
"""
import asyncio
import collections
import hashlib
import logging
import os
import re

import httpx
from litellm.integrations.custom_logger import CustomLogger

try:
    # the logger of the proxy: its INFO lines show with LITELLM_LOG=INFO
    from litellm._logging import verbose_proxy_logger as log
except ImportError:
    log = logging.getLogger("slot_cache")

SLOT = int(os.environ.get("LLAMA_SLOT", "0"))
SAVE_PATH = os.environ.get("LLAMA_SLOT_SAVE_PATH")
MAX_FILES = int(os.environ.get("LLAMA_CACHE_MAX_FILES", "0"))
MAX_GIB = float(os.environ.get("LLAMA_CACHE_MAX_GIB", "0"))
# --models-max of llama-server in router mode (its default is 4, 0 is no limit)
MODELS_MAX = int(os.environ.get("LLAMA_MODELS_MAX", "4"))
SAVE_IDLE_SECONDS = float(os.environ.get("LLAMA_SAVE_IDLE_SECONDS", "0"))
IDLE_POLL_SECONDS = 1.0         # how often a busy slot is looked at ...
IDLE_WAIT_MAX_SECONDS = 3600    # ... and for how long at most
# the header is client input and becomes a file name: only what Marginalia sends is accepted
SESSION_ID = re.compile(r"^[0-9a-f]{32}$")


def route_tag(route):
    """The part of a file name that is the route: readable, safe as a file name, and told apart by a hash of the name."""
    return re.sub(r"[^A-Za-z0-9_-]", "_", route)[:40] + "-" + hashlib.sha256(route.encode()).hexdigest()[:8]


class CacheFolder:
    """The saved caches of one route in the folder of llama-server; deletes the least recently used ones beyond the
    limits (0 is no limit). The files of other routes are not touched and not counted."""

    def __init__(self, path, max_files=0, max_bytes=0, tag=""):
        self.path = path
        self.max_files = max_files
        self.max_bytes = max_bytes
        self.files = re.compile("^" + re.escape(tag) + r"_[0-9a-f]{32}\.bin$")

    def has(self, session):
        return bool(self.path) and os.path.exists(os.path.join(self.path, session + ".bin"))

    def touch(self, session):
        """A cache that was restored was just used: it is the last one to go."""
        if self.path:
            try:
                os.utime(os.path.join(self.path, session + ".bin"))
            except OSError:
                pass

    def evict(self, keep=()):
        """Deletes the oldest caches until the limits hold, never those of the sessions in `keep`."""
        if not self.path or not (self.max_files or self.max_bytes):
            return []
        try:
            entries = []
            for name in os.listdir(self.path):
                if self.files.match(name):
                    stat = os.stat(os.path.join(self.path, name))
                    entries.append((stat.st_mtime, name, stat.st_size))
        except OSError as e:
            log.warning("Cannot list %s: %s", self.path, e)
            return []
        entries.sort()
        count = len(entries)
        size = sum(entry[2] for entry in entries)
        removed = []
        for _, name, length in entries:
            if (not self.max_files or count <= self.max_files) and (not self.max_bytes or size <= self.max_bytes):
                break
            if name[:-len(".bin")] in keep:
                continue
            try:
                os.remove(os.path.join(self.path, name))
            except OSError as e:
                log.warning("Cannot delete %s: %s", name, e)
                continue
            count -= 1
            size -= length
            removed.append(name)
        if self.max_bytes and size > self.max_bytes:
            log.warning("The cache of one session alone is over the limit of %d bytes", self.max_bytes)
        return removed


class SlotSwitcher:
    """One slot of one llama-server and the cache (route and session) that is in it."""

    def __init__(self, base_url, slot=SLOT, client=None, model=None):
        self.base_url = base_url.rstrip("/")
        self.slot = slot
        # a router sends the call to the instance of this model (the body is read by the router)
        self.model = model
        # a swap waits for the slot to be idle, which can be as long as a generation takes
        self.client = client or httpx.AsyncClient(timeout=None)
        self.headers = {}
        self.current = None
        self.folder = None
        self.version = 0            # counts the requests: what the slot holds changed since the last save
        self.saved_version = 0
        self._idle = None
        self._lock = asyncio.Lock()

    async def _busy(self):
        """Whether the slot is processing a request. False when the server does not tell (or the model is not loaded)."""
        try:
            # autoload=false: asking about a model the router has unloaded must not load it (over the model in use)
            response = await self.client.get(f"{self.base_url}/slots", headers=self.headers, timeout=15,
                                             params={"model": self.model, "autoload": "false"} if self.model else None)
            slots = response.json() if response.is_success else None
            return isinstance(slots, list) and any(
                slot.get("is_processing") for slot in slots
                if isinstance(slot, dict) and slot.get("id", self.slot) == self.slot)
        except (httpx.HTTPError, ValueError):
            return False

    async def _wait_idle(self):
        deadline = asyncio.get_running_loop().time() + IDLE_WAIT_MAX_SECONDS
        while await self._busy() and asyncio.get_running_loop().time() < deadline:
            await asyncio.sleep(IDLE_POLL_SECONDS)

    async def _action(self, action, key=None):
        body = {}
        if self.model:
            body["model"] = self.model
        if key:
            body["filename"] = key + ".bin"
        # nothing to save in a model the router has unloaded: it must not be loaded for that
        query = f"action={action}" + ("&autoload=false" if action == "save" else "")
        try:
            response = await self.client.post(f"{self.base_url}/slots/{self.slot}?{query}", json=body or None,
                                              headers=self.headers)
            if response.status_code in (401, 403):
                log.warning("slot_cache: %s %s: the server refused the api key (%d)", self.base_url, action,
                            response.status_code)
            detail = ""
            if response.is_success:
                try:
                    detail = describe(response.json())
                except ValueError:
                    pass
            log.info("slot_cache: %s %s %s (%s%s): %s", self.base_url, action, key or "", self.model or "-",
                     "" if self.slot == 0 else f", slot {self.slot}",
                     "ok" + detail if response.is_success else
                     (f"miss ({response.status_code})" if action == "restore" else f"failed ({response.status_code})"))
            return response.is_success
        except httpx.HTTPError as e:
            # a cache that is not there is only slower, never an error of the request
            log.warning("slot_cache: %s %s %s: %s %r", self.base_url, action, key or "", type(e).__name__, e)
            return False

    async def switch(self, key, api_key=None, folder=None, idle=SAVE_IDLE_SECONDS):
        """Puts the cache `key` (the file name without .bin) in the slot; `folder` has the limits of its route.
        With `idle` the cache is saved when no request came for that many seconds."""
        folder = folder or CacheFolder(SAVE_PATH, MAX_FILES, int(MAX_GIB * 1024 ** 3))
        await self._switch(key, api_key, folder)
        self.version += 1
        if idle:
            if self._idle and not self._idle.done():
                self._idle.cancel()
            self._idle = asyncio.create_task(self._save_when_idle(idle))

    async def _save_when_idle(self, seconds):
        await asyncio.sleep(seconds)
        version = self.version
        await self._wait_idle()         # a new request cancels this task, also while it waits
        async with self._lock:
            if self.current is None or version == self.saved_version:
                return
            if await self._action("save", self.current):
                self.saved_version = version
                if self.folder:
                    await asyncio.to_thread(self.folder.evict, {self.current})

    async def _switch(self, key, api_key, folder):
        async with self._lock:
            if key == self.current:
                return
            # the key of the deployment that asks now (a placeholder is not a key)
            self.headers = {"Authorization": "Bearer " + api_key} if api_key and api_key != "none" else {}
            self.folder = folder
            await self._wait_idle()
            # a cache that was saved after its last request (the idle save) is on disk already
            unchanged = self.saved_version == self.version and self.current is not None and folder.has(self.current)
            if self.current is not None and (unchanged or await self._action("save", self.current)):
                # not the cache that was just saved, and not the one that is about to be restored
                await asyncio.to_thread(folder.evict, {self.current, key})
                self.saved_version = self.version
            if await self._action("restore", key):
                await asyncio.to_thread(folder.touch, key)
            else:
                await self._action("erase")
            self.current = key

    async def release(self, api_key=None):
        """The model is about to be unloaded by the router: its slot goes, so the cache in it is saved first."""
        async with self._lock:
            if self.current is None:
                return
            self.headers = {"Authorization": "Bearer " + api_key} if api_key and api_key != "none" else {}
            await self._wait_idle()
            if await self._action("save", self.current) and self.folder:
                await asyncio.to_thread(self.folder.evict, {self.current})
            if self._idle and not self._idle.done():
                self._idle.cancel()
            self.current = None


def describe(body):
    """What llama-server says about a slot call that worked: it logs nothing itself, the numbers are in the answer."""
    if not isinstance(body, dict):
        return ""
    timings = body.get("timings") if isinstance(body.get("timings"), dict) else {}
    try:
        if "n_restored" in body:
            return f" ({body['n_restored']} tokens, {body.get('n_read', 0) / 1e6:.0f} MB, {timings.get('restore_ms', 0) / 1000:.1f} s)"
        if "n_saved" in body:
            return f" ({body['n_saved']} tokens, {body.get('n_written', 0) / 1e6:.0f} MB, {timings.get('save_ms', 0) / 1000:.1f} s)"
        if "n_erased" in body:
            return f" ({body['n_erased']} tokens dropped)"
    except (TypeError, ValueError):
        pass
    return ""


def text_of(message):
    """The text of a chat message: a string, or the text parts of a list."""
    content = message.get("content") if isinstance(message, dict) else None
    if isinstance(content, str):
        return content
    if isinstance(content, list):
        return "".join(part.get("text", "") for part in content if isinstance(part, dict))
    return ""


def compare(previous, messages):
    """Says where a prompt first differs from the last one of its session: a server can reuse its cache up to there, and not
    after it, however much of the rest is the same. `previous` and `messages` are lists of (role, text). The last message is
    compared with the last one of the other prompt as well: it holds what changes, and when a story grew by a message it is not
    at the same place."""
    shared = 0
    while shared < min(len(previous), len(messages)) and previous[shared] == messages[shared]:
        shared += 1
    if shared == len(previous) == len(messages):
        return f"the same as the last one ({len(messages)} messages)"
    if shared == len(previous) or shared == len(messages):
        said = (f"{len(messages)} messages, the last one had {len(previous)}: the first {shared} are the same, "
                f"{'new messages follow' if shared == len(previous) else 'the end is cut'}")
    else:
        role, text = messages[shared]
        same = len(os.path.commonprefix([previous[shared][1], text]))
        said = (f"{len(messages)} messages, the last one had {len(previous)}: the first {shared} are the same, message {shared + 1} "
                f"({role}) is the same for its first {same} of {len(text)} characters (the last one: {len(previous[shared][1])})")
    last_now, last_before = messages[-1][1], previous[-1][1]
    return (said + f"; the last message is the same as the last one's last message for its first "
            f"{len(os.path.commonprefix([last_before, last_now]))} of {len(last_now)} characters (the last one: {len(last_before)})")


def upstream_model(model):
    """The name the server knows the model by: LiteLLM's name is `openai/<name>`."""
    return model[len("openai/"):] if model and model.startswith("openai/") else model


def server_root(api_base):
    """The slots are at the root of llama-server, the API address of the model ends in /v1."""
    base = api_base.rstrip("/")
    return base[:-len("/v1")] if base.endswith("/v1") else base


class SlotCacheHook(CustomLogger):
    def __init__(self):
        super().__init__()
        self.switchers = {}
        self.loaded = {}            # per server: the models the router has loaded, the one used longest ago first
        self.skipped = set()        # the routes that were reported as not used
        self.last = {}              # the messages of the last prompt of each session, to say where the next one differs
        self.client = httpx.AsyncClient(timeout=None)

    def explain(self, key, messages):
        if not isinstance(messages, list):
            return
        current = [(m.get("role"), text_of(m)) for m in messages if isinstance(m, dict)]
        previous = self.last.get(key)
        self.last[key] = current
        if previous is not None:
            log.info("slot_cache: %s prompt: %s", key, compare(previous, current))

    async def make_room(self, root, model, models_max, api_key):
        """Follows the models the router has loaded; the ones it unloads for `model` get their slot saved first."""
        if not models_max or not model:
            return
        loaded = self.loaded.setdefault(root, collections.OrderedDict())
        loaded[model] = None
        loaded.move_to_end(model)
        while len(loaded) > models_max:
            gone, _ = loaded.popitem(last=False)
            for (r, m, _slot), switcher in list(self.switchers.items()):
                if r == root and m == gone:
                    await switcher.release(api_key)

    async def release_server(self, root, api_key=None):
        """For another hook that is about to unload the models of the server at `root` (see gpu_unload.py): saves the cache
        of every slot kept for it and forgets what was in them, so the next request restores its cache into the reloaded model."""
        for (r, _model, _slot), switcher in list(self.switchers.items()):
            if r == root:
                await switcher.release(api_key)
        self.loaded.pop(root, None)

    # runs after the router chose the deployment (so its api_base is known) and before the request is sent
    async def async_pre_call_deployment_hook(self, kwargs, call_type):
        headers = (kwargs.get("proxy_server_request") or {}).get("headers") or {}
        session = headers.get("x-session-id")
        options = (kwargs.get("model_info") or {}).get("slot_cache")
        api_base = kwargs.get("api_base")
        # the route the client asked for; without one the files of the models could not be told apart
        route = (kwargs.get("metadata") or {}).get("model_group") or kwargs.get("model")
        if not (session and SESSION_ID.match(session)):
            return None
        if not (options and api_base and route):
            # a request of Marginalia that is passed through: say why, once per route
            why = "no model_info.slot_cache" if not options else "no api_base" if not api_base else "no route"
            if (route, why) not in self.skipped:
                self.skipped.add((route, why))
                log.info("slot_cache: not used for %s: %s", route, why)
            return None
        options = options if isinstance(options, dict) else {}
        tag = route_tag(route)
        folder = CacheFolder(options.get("save_path", SAVE_PATH), int(options.get("max_files", MAX_FILES)),
                             int(float(options.get("max_gib", MAX_GIB)) * 1024 ** 3), tag)
        slot = int(options.get("slot", SLOT))
        model = options.get("model") or upstream_model(kwargs.get("model"))
        where = (server_root(api_base), model, slot)
        self.explain(f"{tag}_{session}", kwargs.get("messages"))
        await self.make_room(where[0], model, int(options.get("models_max", MODELS_MAX)), kwargs.get("api_key"))
        if where not in self.switchers:
            self.switchers[where] = SlotSwitcher(where[0], slot, self.client, model)
        await self.switchers[where].switch(f"{tag}_{session}", kwargs.get("api_key"), folder,
                                           float(options.get("save_idle_seconds", SAVE_IDLE_SECONDS)))
        return None


proxy_handler_instance = SlotCacheHook()
```

そして LiteLLM の `config.yaml` で有効にします。コールバックを設定し、`llama-server` へ向かうルートの `model_info` に `slot_cache` を加えます。ワイルドカードのエントリーが1つあれば十分で、LiteLLM にモデルを列挙する必要はありません（サーバーがモデルを把握しており、クライアントが使いたいモデルを指定します）。

```yaml
model_list:
  - model_name: "*"
    litellm_params:
      model: "openai/*"
      api_base: http://llama-server:8080/v1
      api_key: none
    model_info:
      slot_cache: true
      # or, each one optional:
      # slot_cache: {slot: 0, save_path: /var/cache/llama-slots, max_files: 8, max_gib: 20, models_max: 1, save_idle_seconds: 120}

litellm_settings:
  callbacks: slot_cache.proxy_handler_instance
```

フックには専用のアドレスは要りません。リクエストが向かうルートの `api_base` と `api_key` を使います（スロットのエンドポイントはサーバーのルートにあるので、末尾の `/v1` は取り除かれます）。対象になるのは `slot_cache` を持つルートだけです。それ以外のモデル、たとえばクラウドのモデルへのリクエストは、ヘッダーが付いていてもそのまま通ります。複数のサーバーを並べて使うこともでき、それぞれが自分のスロットを持ちます。ワイルドカードの場合、ルートはクライアントが要求したモデルになるので、ファイルはモデルごとに保存されます（`qwen3-32b`）。別の設定が必要なモデルは、ワイルドカードとは別に名前を挙げて並べられます。LiteLLM はモデル名の `/` より前の部分をプロバイダとして読みます。そのため、これを含む名前（`org/model`、ルーターのプリセットなど）には、ルート `model_name: "openai/*"` を使い、Marginalia にはモデルを `openai/org/model` と指定してください。フックが `openai/` を取り除くので、ファイルとスロットの呼び出しにはサーバーが知っている名前が使われます。ルートとその `model_info` は `model_list` から読み込まれます。設定ファイルなしで起動したプロキシ（`litellm --model ...` のみ）にはどちらもなく、フックは何もしません。その代わりになるのが、ワイルドカードのエントリー1つです。

**ルーターモードの `llama-server`**（1つのアドレスの後ろに多数のモデルがあり、必要に応じて読み込まれる構成）にも対応しています。各モデルが自分のスロットを持つ独立したインスタンスなので、フックは状態をサーバー、モデル、スロットごとに管理し、スロット呼び出しの本文にモデル名を入れます（クライアントが使った名前から LiteLLM の `openai/` を除いたもの。ルート名がモデル名と異なる場合は、設定 `model` で別の名前を指定できます）。必要なのは 2026年2月以降の llama.cpp で、これは `/slots` をインスタンスへ転送します（それ以前は `400 Invalid action` を返していました）。

ルーターが保持できるモデルが一部だけの場合（`--models-max`、既定は 4）、別のモデルを要求すると、最も長く使われていないモデルがアンロードされ、そのモデルのスロットとキャッシュは失われます。フックも同じ順序で追跡し（`slot_cache` または `LLAMA_MODELS_MAX` の `models_max` を `--models-max` と同じ数に設定します。0 なら無制限）、ルーターがアンロードする原因となるリクエストの**前に**、そのスロットを保存します。そのためには、プロキシがルーターの唯一のクライアントである必要があります。ほかの経路で届いたリクエストはフックには見えません。保存のために、ルーターがアンロードしたモデルを読み込み直すことはありません。動作は次のとおりです。セッションのキャッシュは、リクエストのたびにではなく、**そのスロットがほかのセッションに必要になったとき**（別の種類のリクエスト、別のモデル、ルーターによるアンロード）にディスクへ書き出されます。生成のたびに 3 GB を書き込むと、サーバーが遅くなるだけだからです。そのため、ファイルは最初の切り替えの後、たとえば生成、注釈、生成の順に進んだときに現れます。注釈が先に生成のキャッシュを保存するからです。`slot_cache`（または `LLAMA_SAVE_IDLE_SECONDS`）に `save_idle_seconds` を設定すると、その時間だけリクエストが来なかった場合にもキャッシュが書き出されるので、作業を止めてからしばらくすればフォルダーに保存されます。リクエストが来ると待ち時間は最初からになり、すでにディスクにあるキャッシュは、次の切り替えで書き直されません。フックが保存、復元、消去を送るのは、スロットが空いているときだけです（`GET /slots`、`is_processing` で確認します。このエンドポイントがない場合は、すぐに送ります）。`llama-server` は、リクエストの実行中はこうした呼び出しを保留し、リクエストが終わるたびに保留中の呼び出しを1つだけ解放します。そのため、その後ろに届いた別のクライアントのリクエストが、いつまでも待たされることがあります。保存の書き込み中、サーバーはほかの処理をしません。

詳細は次のとおりです。スロットに入っているのとは別のセッションからリクエストが届くと、フックは、スロットに入っていたセッションの名前でスロットを保存し、新しいセッションのファイルを復元し（まだファイルがなければスロットを空にし）、リクエストをそのまま進めます。ファイルは**ルートごと**（`model_name`）に保存されます。保存された状態は、それを書き出したモデルにしか合わないため、ファイル名はルートとセッションから付けられ、同じサーバーとフォルダーを使っていても、2つのルートがファイルを共有することはありません。その後サーバーが読み込むのは、復元されたプロンプトと違う部分だけです。キャッシュを復元できない、ファイルがなくなっている、サーバーが応答しない、といった場合も、プロンプトを読み直すだけです。フックが原因でリクエスト自体が失敗することはありません。

知っておくべきこと：

- **サイズ。** ファイルにはスロットのメモリ**とコンテキストチェックポイント**の両方が入るので、その合計の大きさになります。長い物語と大きなモデルでは、数百メガバイトから数ギガバイトです。実測の例では、31 B のモデルで 18,000 トークンのプロンプトを使ったところ、ファイルは 1.3 〜 11 GB になりました。最大のものは、約 1.5 GB のキャッシュのほかに、約 450 MB のチェックポイントが約 18 個ありました。サーバーは既定で最大 32 個のチェックポイントを保持し、切り替えのたびにそのすべてを書き込み、読み込みます。`llama-server` の `--ctx-checkpoints N` で上限を設ければ、ファイルが小さくなり切り替えも短くなりますが、チェックポイントが役立つのは、次のプロンプトが、キャッシュされたものと最初に違う位置がそのチェックポイントの位置かその直後のときだけです。新しいパートやスワイプは、最後のユーザーメッセージの先頭で異なります（最新のチェックポイント）。一方、注釈や書き直しでは、数パート前のパートが変わることがあります。そのため、チェックポイントは物語がさかのぼる範囲の分だけ残してください（フックのログの `prompt:` 行を見れば、各リクエストがどこで異なるかが分かります）。ファイルはルート、ユーザー、種類ごとに1つで、それぞれ上書きされるので、フォルダーはその分の大きさにとどまります。
- **速度。** 切り替えがプロンプトの読み直しより速いことを確認してください（フックは保存と復元のたびにサイズと時間をログに出します）。上の例では、NVMe ディスクと AMD Radeon AI PRO R9700 の環境で、11 GB の保存に 6 秒、20,000 トークン分 7.6 GB の復元に 8 秒かかり、切り替えは約 14 秒でした。一方、同じ長さのプロンプトを読み直すと、毎秒 440 トークンで約 45 秒かかり、プロンプトが長くなるほどプリフィルも長くなります。チェックポイントなしの場合、同じファイルは約 1 GB で、切り替えは 5 秒でした。
- **メモリ。** スロットのチェックポイントは、サーバーの**システムメモリ**（GPU のメモリではありません）に保持されます。その数は最大 `--ctx-checkpoints` 個（既定は 32、大きなモデルでは1個あたり数百メガバイト）で、保存と復元ではそのすべてを読み書きします。`llama-server` は、手放したスロットのプロンプトを独自のメモリキャッシュにも保持します（`--cache-ram`、既定は 8 GiB）。フックのファイルが同じ役割を果たすので、メモリが足りないマシンでは 0 にしてかまいません。マシンがスワップを始めると、チェックポイントをまずスワップから読み戻さなければならないため、保存と復元が数倍遅くなります。ディスクを疑う前に、`free -h` を確認してください。
- **上限。** 上限がないと、フォルダーはルート、ユーザー、種類の数に応じて増え続けます。ルートの `slot_cache` に `max_files`（ファイル数）または `max_gib`（合計サイズ）、あるいはその両方を設定する（すべてのルートに適用するなら、プロキシの環境に `LLAMA_CACHE_MAX_FILES` と `LLAMA_CACHE_MAX_GIB` を設定する）と、フックは保存のたびに、**そのルートの**キャッシュのうち**使われた**のが最も古いものから削除します。キャッシュの復元も使用として数えられます。保存したばかりのキャッシュと、これから復元するキャッシュは決して削除しません（そのため、2つのセッションが交互に使うルートは、上限がどうであれ少なくとも2ファイルを保持します）。また、触れるのはそのルートのファイルだけなので、ほかのルートやフォルダー内のほかのファイルは安全です。`max_gib` より大きいキャッシュが1つだけある場合は、そのまま残ります（ログには警告が出ます）。削除にはフォルダーの場所が必要です。プロキシから見える `--slot-save-path` フォルダーを `save_path`（または `LLAMA_SLOT_SAVE_PATH`）に設定してください。`llama-server` をコンテナで動かす場合は、両方のコンテナがマウントするボリュームを指します。設定しなければ何も削除されません。キャッシュが削除されても、そのセッションがプロンプトを一度読み直すだけです。上限は任意です。サイズの上限が要らないなら、ホストの cron ジョブでも同じことができます。たとえば `find /srv/ai/slots -name '*.bin' -mtime +2 -delete` です（使用中のキャッシュは、そのセッションが切り替えで外されるたびに保存し直されるので、その古さは何度でも最初から数え直されます）。外部から削除されたファイルがあってもフックには影響せず、ないファイルはミス扱いになります。
- **ルートのモデルを変更したら**、フォルダー内のそのルートのファイル（名前がルート名で始まります）を削除してください。別の重みで保存された状態は、新しいモデルには合いません。
- **切り替えのたびに保存と復元が必要です。** [自動注釈](books/annotations.md)をオンにしていると、パートの後に注釈と書き直しが続くので、1ターンで3〜4回切り替わることがあります。頼りにする前に、1ターンの所要時間を測ってください。
- **プロキシを再起動すると**、どのセッションがスロットに入っているかを忘れます。再起動後の最初のリクエストは、そのファイルをスロットに上書きして復元するので、スロットに入っていた内容は失われます。
- **フックが知らないうちにルーターがアンロードしたモデル**（誤った `models_max`、ほかのクライアントなど）は、スロットが空なのに、フックは最後のセッションがまだ入っていると思っています。同じセッションのリクエストなら、プロンプトを読み直すだけです。別のセッションのリクエストでは、まずその空のスロットがそのセッションのファイルの上に保存されるため、そのキャッシュも失われます。どちらもプリフィルのコストだけで済みます。
- **`llama-server` は、通常の保存や復元をログに出しません**（出すのは、追加または復元したコンテキストチェックポイントとエラーです）。何が行われたかは応答に入っており、プロキシのログ（`LITELLM_LOG=INFO` 付き）には、フックが行う呼び出しごとに1行が記録されます。たとえば `slot_cache: https://… restore <file> (openai/model): ok (21920 tokens, 2580 MB,
  3.1 s)`、`… save <file> …: ok (…)`、`… restore … miss (400)` です。セッションの最初のリクエストのミスは正常です（llama-server は "Unable to restore slot, no available space in KV cache or invalid slot save file" とログに出します）。本当の問題は警告として出ます。アドレスに合わない証明書、拒否された API キー、応答しないサーバーなどです。
- **プロンプトが異なる位置。** セッションの2回目以降のリクエストには、プロンプトがそのセッションの前回のものとどこまで同じかを示す行がログに出ます。たとえば `slot_cache: <route>_<session> prompt: 14 messages, the last
  one had 12: the first 11 are the same, message 12 (user) is the same for its first 2150 of 9031 characters` です。サーバーがキャッシュを再利用できるのはそこまでです（1メッセージはおよそ1トークンあたり3〜4文字）。そのため、2回目のリクエストでほとんどすべてが読み直されるときは、この行を読んでください。そこに挙がっているメッセージが、先頭が変わったメッセージです。この行は、2つのプロンプトの最後のメッセージ（変化する内容、つまりロア、パート、タスクを含むもの）も比較します。物語にパートが1つ増えると、以前の最後のメッセージは同じ位置にはなくなり、2つの最後のメッセージが共有する文字数が、たとえばロアが両者でどこまで同じかを表します。
- **何も起きないときは**、プロキシのログ（`docker logs litellm-proxy 2>&1 | grep slot_cache`）を見てください。フックが動いていれば、呼び出しごとに1行が出ます。また、`slot_cache` のないルートへの Marginalia のリクエストは、一度だけ報告されます（`not used for <route>: no model_info.slot_cache`）。`slot_cache` の行がまったくないなら、フックが実行されていません。コンテナがまだ古いファイルか設定を使っています。コンテナに単一のファイルをマウントしている場合（`./slot_cache.py:/app/slot_cache.py`）、エディターがファイルを置き換えると、コンテナ作成時のバージョンが表示され続けます。`docker compose up -d
  --force-recreate` なら新しいファイルが反映されます（通常の再起動では反映されません）。`docker exec litellm-proxy grep -c save_idle_seconds
  /app/slot_cache.py` は、ファイルが古すぎる場合に 0 を出力します。
- **Docker では**、プロキシと `llama-server` が2つのコンテナになります。そのため `--slot-save-path` のフォルダーは両方がマウントするホスト上のディレクトリにします（プロキシはそこに書き込む必要があります。古いファイルを削除し、使用したファイルの日時を更新するためです）。フックのファイルは LiteLLM の設定ファイルの隣に置き、`api_base` にはプロキシから到達できるアドレスを指定します。サーバーが TLS を使う場合は、証明書のホスト名を使ってください。

  ```yaml
  # llama-server                              # litellm
  volumes:                                    volumes:
    - /srv/ai/slots:/slots                      - ./litellm_config.yml:/app/config.yml:ro
  command: >                                    - ./slot_cache.py:/app/slot_cache.py:ro
    ... -np 1 --models-max 1                    - /srv/ai/slots:/slots
    --slot-save-path /slots
  ```

  ルートの `slot_cache` には `save_path: /slots` と `models_max: 1` を設定します。
- このフックは `CustomLogger.async_pre_call_deployment_hook` を使います。これは LiteLLM が、デプロイメントを選んだ後、リクエストを送る前に呼び出すものです（バージョン 1.106.5 を、実際のルーターと代用のサーバーで確認しました）。お使いのバージョンで確認してください。1つのサーバーを再起動してモデルを入れ替える形で、1つのアドレスの後ろにモデルを切り替えるプロキシ（llama-swap）には対応していません。スロットの呼び出しが、そのとき読み込まれているモデルに届いてしまうからです。ここまでの内容は、実際の `llama-server` ルーターに対して実行したものではありません。テストでは、フックが行う呼び出しを検証する代用サーバーを使っています。
<a id="freeing-the-gpu-for-another-model"></a>

## 別のモデルのためにGPUを空ける

言語モデルを載せているGPUには、画像モデルや音声モデルを並べて載せる余裕がありません。`llama-server`をルーターモードで使う場合は、2つ目のフックを使って、要求に応じてモデルをアンロードできます。[GPUロック](administration/gpus.md)(画像サーバーや音声サーバーのロックで、そのサーバーを起動する前に実行されるもの)のステップが、他のすべてのリクエストと同じキーを使ってプロキシにリクエストを送り、アンロードを求めます。

```sh
curl http://litellm:4000/v1/chat/completions \
  -H "Authorization: Bearer $LITELLM_KEY" \
  -H "X-Llama-Unload: all" \
  -H "Content-Type: application/json" \
  -d '{"model": "qwen3-32b", "messages": [{"role": "user", "content": "unload"}]}'
```

ヘッダー`X-Llama-Unload`付きのリクエストにはフック自身が応答し(HTTP 200、テキスト`unloaded: <names>`)、モデルには届きません。フックはルーターのモデルを一覧し(`GET /models`)、ロードされているものをアンロードし(名前を指定した`POST /models/unload`)、メモリ上にモデルが1つも残っていないとルーターが報告するまで(`loaded`、`loading`、`unloading`がメモリを保持します)、最長で`LLAMA_UNLOAD_WAIT_SECONDS`(120)待ちます。サーバーに接続できない場合、サーバーがエラーを返した場合、または待機後もモデルが残っている場合、応答はエラー(HTTP 502)になります。そのため、最初の取得ステップがこのリクエストであるロックは、GPUがいっぱいの状態で別のモデルを起動することはありません。モデルは自動的に戻ります。次の通常のリクエストでルーターがモデルをロードするので、プラグインの*after*リクエストは、言語モデルについては空のままで構いません。ボディに入れるモデル名は、いずれかのルートが受け付ける名前であればよく(ルート`openai/*`では`openai/`で始まる名前、たとえば`openai/unload`)、重要なのはヘッダーです。どのルートも受け付けない名前を指定すると、モデルがアンロードされた*後*に400が返されます。フックはLiteLLMが名前を確認する前に実行されるためです。アンロードは、ルートに`unload`があるすべてのサーバーに対して行われ、特定の1つのモデルだけが対象になるわけではありません。

フックは独立したスクリプト`gpu_unload.py`で、`slot_cache.py`の隣に置かれ、それと連結されます。両者は互いに独立しており、`gpu_unload.py`はキャッシュフックがなくても動作します。両方を連結した場合、`gpu_unload.py`はLiteLLMのコールバックの中からキャッシュフックを見つけて`release_server`を呼び出します。これは**まずすべてのスロットのキャッシュを保存し、その中身を忘れる**ので、次のリクエストでは、そのセッションのキャッシュがリロードされたモデルに復元されます。(この呼び出しがないと、キャッシュフックはセッションがまだスロットにあると思い込んだままで、何も復元しません。入れ替えのたびにプロンプト全体が読み直されることになります。)

```python
"""LiteLLM hook: frees the GPU on request, so that another model (images, speech) can use it.

A request with the header `X-Llama-Unload: all` (any chat completion body; the model only has to be a route) is answered
by this hook with HTTP 200 and never reaches a model. The hook unloads every model that a `llama-server` in router mode
reports as loaded and returns when the router says none is in memory any more (at most LLAMA_UNLOAD_WAIT_SECONDS, default
120; then the answer is an error, so that what follows does not start on a full GPU). The next ordinary request makes the
router load the model again.

It is independent of slot_cache.py. When that hook is chained too, this one asks it to save the caches of the slots first and
to forget them (its `release_server`), so the cache of a session is restored into the reloaded model; without it nothing is saved.

Switch it on for the servers to be unloaded with `unload` in the `model_info` of their route (one wildcard entry covers a
router), and chain it with the other hooks:

    model_list:
      - model_name: "*"
        litellm_params: {model: "openai/*", api_base: "http://llama-server:8080/v1", api_key: none}
        model_info:
          unload: true
    litellm_settings:
      callbacks: [slot_cache.proxy_handler_instance, gpu_unload.proxy_handler_instance]
"""
import asyncio
import logging
import os

import httpx
import litellm
from litellm.integrations.custom_logger import CustomLogger

try:
    from litellm._logging import verbose_proxy_logger as log
except ImportError:
    log = logging.getLogger("gpu_unload")

UNLOAD_HEADER = "x-llama-unload"
WAIT_SECONDS = float(os.environ.get("LLAMA_UNLOAD_WAIT_SECONDS", "120"))
# the states of a model in the router's /models that still hold its memory
IN_MEMORY = ("loaded", "loading", "unloading")


def server_root(api_base):
    """The router's own endpoints are at the root of llama-server, the API address of the model ends in /v1."""
    base = api_base.rstrip("/")
    return base[:-len("/v1")] if base.endswith("/v1") else base


def status_of(model):
    """The state a router reports for a model: `{"status": {"value": "loaded"}}` (or a plain string); "unknown" without one."""
    raw = model.get("status") if isinstance(model, dict) else None
    return str(raw.get("value", "unknown") if isinstance(raw, dict) else raw or "unknown")


def servers():
    """(server root, api key) of every deployment of the config that has `unload` in its model_info, once per server."""
    try:
        from litellm.proxy.proxy_server import llm_router
    except ImportError:
        return {}
    found = {}
    for deployment in (llm_router.model_list if llm_router else []):
        params = deployment.get("litellm_params") or {}
        if (deployment.get("model_info") or {}).get("unload") and params.get("api_base"):
            key = params.get("api_key")
            if isinstance(key, str) and key.startswith("os.environ/"):
                key = os.environ.get(key[len("os.environ/"):])
            found.setdefault(server_root(params["api_base"]), key)
    return found


class GpuUnloadHook(CustomLogger):
    def __init__(self):
        super().__init__()
        self.client = httpx.AsyncClient(timeout=None)

    async def models(self, root, headers):
        response = await self.client.get(f"{root}/models", headers=headers, timeout=15)
        response.raise_for_status()
        body = response.json()
        listed = body.get("data", []) if isinstance(body, dict) else body
        return [m for m in listed if isinstance(m, dict) and m.get("id")]

    async def release_caches(self, root, api_key):
        """Lets the hooks that keep a cache of the slots (slot_cache.py) save it: they are found among the callbacks of LiteLLM."""
        for callback in litellm.callbacks:
            release = getattr(callback, "release_server", None)
            if callable(release):
                await release(root, api_key)

    async def unload_all(self, root, api_key):
        """Unloads every model of the router at `root` that is in memory and waits for the memory. Returns their names."""
        headers = {"Authorization": "Bearer " + api_key} if api_key and api_key != "none" else {}
        await self.release_caches(root, api_key)
        names = [m["id"] for m in await self.models(root, headers) if status_of(m) in ("loaded", "loading", "unknown")]
        for name in names:
            response = await self.client.post(f"{root}/models/unload", json={"model": name}, headers=headers, timeout=WAIT_SECONDS)
            response.raise_for_status()
        deadline = asyncio.get_running_loop().time() + WAIT_SECONDS
        while any(status_of(m) in IN_MEMORY for m in await self.models(root, headers)):
            if asyncio.get_running_loop().time() > deadline:
                raise RuntimeError(f"{root}: still in memory after {WAIT_SECONDS:.0f} s")
            await asyncio.sleep(1)
        return names

    # runs before the router looks at the request
    async def async_pre_call_hook(self, user_api_key_dict, cache, data, call_type):
        headers = (data.get("proxy_server_request") or {}).get("headers") or {}
        if not any(str(name).lower() == UNLOAD_HEADER for name in headers):
            return None
        from fastapi import HTTPException
        found = servers()
        if not found:
            raise HTTPException(status_code=404, detail="gpu_unload: no deployment with model_info.unload")
        unloaded = []
        try:
            for root, key in found.items():
                unloaded += await self.unload_all(root, key)
        except Exception as e:
            log.warning("gpu_unload: failed: %s", e)
            raise HTTPException(status_code=502, detail=f"gpu_unload: {e}")
        log.info("gpu_unload: unloaded %s", ", ".join(unloaded) or "nothing")
        # a mock answer: LiteLLM answers the request itself (HTTP 200) and never calls a model, which would load one again
        data["mock_response"] = "unloaded: " + (", ".join(unloaded) or "nothing")
        return data


proxy_handler_instance = GpuUnloadHook()
```

Dockerでは、ファイルを`slot_cache.py`と同じようにコンテナ内に置く必要があります。プロキシの`volumes`に、`slot_cache.py`の行の隣へ`- ./gpu_unload.py:/app/gpu_unload.py:ro`を追加してください。ファイルがないと、起動時に`ImportError: Could not import proxy_handler_instance from gpu_unload`と表示されます(本当の理由である`FileNotFoundError`やスクリプト自体のエラーは、ログのそのすぐ数行上にあります)。

`litellm_config.yml`で2つを連結し、ルートに`unload`を付けます。

```yaml
model_list:
  - model_name: "*"
    litellm_params: {model: "openai/*", api_base: "http://llama-server:8080/v1", api_key: none}
    model_info:
      slot_cache: true
      unload: true

litellm_settings:
  callbacks: [slot_cache.proxy_handler_instance, gpu_unload.proxy_handler_instance]
```

これを[GPUステップ](administration/gpus.md)にして、上記のアドレスに、ヘッダー`Authorization: Bearer <key>`と`X-Llama-Unload: all`、および例のボディを付けて`POST`し(ヘッダーは暗号化されて保存されます)、画像サーバーと音声サーバーのロックの取得ステップの先頭に置いてください。

もう一方のモデルのサーバーも、同じプロキシ経由で制御できます。LiteLLMは、あるパスを別のアドレスに中継します(`general_settings: pass_through_endpoints`、`path`、`target`、`include_subpath: true`。プロキシのキーは検証され、クライアントの`Authorization`ヘッダーは転送**されません**。そのため、転送先には`headers`に独自のシークレットを設定します)。音声サーバーや画像サーバーの隣で、そのコンテナを停止・起動する小さなサービスが、このような転送先にあたります。[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control)がそれです(`POST /<container>/start`はその中のサービスの準備ができると応答し、`stop`は終了すると応答します。READMEに、compose の例と、音声サーバー用のLiteLLMルート`/v1/audio/speech`があります)。また、名前を挙げたモデル**以外**のルーターのモデルをアンロードすることもできます(`POST /llama/unload`と`{"keep": ["my-model"]}`)。これにより、Marginaliaと同じルーター上の別のプログラムが、互いを知らなくても、それぞれ自分のモデルだけを保持できます。この呼び出しは、フックのようにスロットのキャッシュを保存することはありません。

```yaml
general_settings:
  pass_through_endpoints:
    - path: "/gpu"
      target: "http://gpu-control:8000"
      include_subpath: true
      headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
```

確認した内容:`loaded`、`unloading`、`unloaded`を報告する代用ルーターを使ったLiteLLM 1.108.3(状態が`unloaded`になるまで待機が応答を保留したこと、サーバーが停止していると502になったこと、両方のフックを連結するとアンロードの前にスロットが保存され、次のリクエストで復元されたこと、`gpu_unload.py`だけの場合は他に何も呼び出されなかったこと、パススルーが転送先に届き、クライアントが送った値の代わりに独自の`headers`の値を追加し、キーのないリクエストを拒否したこと)。また、LiteLLMの背後にある実際の`llama-server`ルーター(31Bモデル1つ)でも実行しました。リクエストは1〜2秒後に`unloaded: <model>`を返し、ルーターは`stopping model instance`と`exited with status 0`をログに記録し(プロセスが終了しているので、メモリは解放されています)、何もロードされていない状態での2回目のリクエストは即座に`unloaded: nothing`を返し、次の通常のリクエストはルーターがモデルを再びロードしたため約1分かかりました。お使いの`GET /models`で状態の名前が異なる場合は、スクリプトの`IN_MEMORY`を変更してください。
