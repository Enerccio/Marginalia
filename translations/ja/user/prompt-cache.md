---
label: プロンプトキャッシュとセッションID
order: 975
icon: database
---

# プロンプトキャッシュとセッションID

モデルサーバーは直前に読み込んだプロンプトを保持しています（*プロンプトキャッシュ*）。そのため、次のリクエストが同じ文章で始まれば、その部分を読み直す必要がありません。長い物語では、これが数秒待つだけで済むか、何分も待つことになるかの違いになります。キャッシュが役立つのは、新しいプロンプトの出だしが前のプロンプトと一致している範囲だけです（[キャッシュが効かない理由](#why-a-cache-may-not-help)を参照）。また Marginalia は、**リクエストがどの種類の作業なのか**をサーバーに伝えることもできます。これにより、サーバーやその手前にあるプロキシは、種類ごとにキャッシュを保持できます。

<a id="what-is-sent"></a>

## 送信される内容

Marginalia が何らかの種類の作業のために行うリクエストには、すべて次の HTTP ヘッダーが付きます。

```
X-Session-ID: 3f9a0c1d5b7e4a2c8d6f1e0b9a7c5d3e
```

同じユーザーが同じ種類の作業をしている限り、どの本についての作業であっても値は同じです。ユーザーが違う場合や種類が違う場合は、値も異なります。

| 種類 | リクエスト |
|---|---|
| 生成 | 新しいパート、*Regenerate*、*Swipe*。これらのプロンプトは物語を共有するため、値も共通です。 |
| なりすまし | *Impersonate*。 |
| 注釈 | *Annotate with AI* と自動注釈。2段階モードの2番目のモデルには、専用の値があります。 |
| 書き直し | *Redraft* と、自動注釈の書き直し。 |
| 要約 | 要約。 |
| エージェント | [エージェント](agents.md)のリクエスト。実行ごとにそれぞれの会話が伸びていくため、実行ごとに専用の値があります。 |
| ヘルプ | ヘルプアシスタント。 |
| プラグイン | プラグインごとに専用の値があります：*Reviewer*、*Side Query*（タブのタイトルには別の値）、*Lore Generator*、*Arc Outline*、*Converter*、*Manga Generator*（脚本、タグ、翻訳にそれぞれ1つ）。 |

どの種類にも属さないリクエスト（モデルの一覧取得、接続テスト、トークン数の計測）には、このヘッダーは付きません。

値は、ユーザーと種類から作る鍵付きハッシュです（鍵は[データフォルダー](administration/index.md#the-data-folder)内の `secret.key` に由来します）。値からはユーザーも本もわからず、誰のものかを割り出すこともできません。また、別のインストール環境では、同じユーザーでも別の値になります。値は本ごとではなく、ユーザーと種類の組み合わせごとに1つなので、サーバーがそれ以上の数のキャッシュを保持する必要はありません。

このヘッダーは、すべてのプロバイダーが送信します。OpenAI 互換のプロバイダーも、[Anthropic Claude](extensions/anthropic.md) と [Google Gemini](extensions/google-genai.md) のプロバイダーも同様です。このヘッダーを使わないサーバーは、単に無視します。送信をオフにする設定はありません。

<a id="why-a-cache-may-not-help"></a>

## キャッシュが効かない理由

サーバーがキャッシュを再利用できるのは、新しいプロンプトが**先頭の最初のトークンから**前のプロンプトと同じである部分だけです。最初に違いが現れた時点で再利用は終わり、それ以降はどれだけ変わっていない部分があっても、すべて読み直されます。リクエストの開始時に出力される `llama-server` の行を確認してください。

```
selected slot by LCP similarity, sim_best = 0.163, f_keep = 0.151
```

`f_keep` は、キャッシュされたプロンプトのうち、新しいリクエストで引き継がれる割合です。1に近ければキャッシュが活用されています。この例では15 %しか使われていません。つまり、キャッシュがディスクから復元されたものか、ずっとスロットに残っていたものかにかかわらず、プロンプトがキャッシュと早い段階で食い違っています。

**スライディングウィンドウ**を持つモデル（たとえば Gemma）やハイブリッドモデルは、キャッシュの末尾を捨てて途中から続けることができません。`llama.cpp` のソースコードから読み取れる限りでは、`llama-server` がキャッシュされたプロンプトの続きから処理できるのは、新しいプロンプトがそれをそのまま延長したものである場合か、両者が食い違う位置かそれより前に**コンテキストチェックポイント**がある場合だけです。チェックポイントが作られるのは、ユーザーメッセージの開始位置（少なくとも8192トークンの間隔を空けて）と、プロンプトの末尾の少し手前だけで、スロットファイルに保存されます（作成されると、INFO 行の `appended N context checkpoint(s)` と `restored N context checkpoint(s)` でわかります）。使えるチェックポイントがなければ、`f_keep` の値がどうであれプロンプト全体が読み直され、そのことはトレースレベルでしか報告されません（`-lv 4`：`forcing full prompt re-processing due to lack of cache data`）。生成、注釈、書き直しで物語がメッセージの連なりとして送られ、各パートがユーザーのメッセージに続くモデルの回答になっているのは、このためです。最後のユーザーメッセージにチェックポイントが作られ、そこが次のリクエストで違いが現れ始める位置になります。そして新しいパートは、末尾にメッセージを追加するだけです。キャッシュなしで読み込まれた（コールドプリフィル）かどうかは、ログから読み取れます。この例では、最初の `prompt processing, n_tokens = 4096` の行が約7秒後に現れています。先頭部分が再利用されていれば、1、2秒で現れるはずです。

[プロンプト](books/prompts.md#how-the-prompt-is-put-together)は**システムメッセージ**で始まり、物語はその後に続きます。そのため、システムメッセージの内容は、リクエストをまたいで変わらないようにする必要があります。デフォルトのマスターテンプレートでは、システムメッセージにロアブロック、要約、作者メモ（注釈）がこの順で入っています。2つのリクエストの間でどれかが変わると（新しい文章で別のロア項目が有効になる、要約が追加される、メモが追加または解決される、など、よくあることです）、キャッシュはその位置までしか有効でなくなり、後ろにある物語はすべて読み直されます。また、物語が収まりきらなくなると、古いパートから順にプロンプトから外れるため、ターンのたびに物語の開始位置が1パートずつずれます。次の対策が役立ちます。

- パートごとに変わる項目は、挿入モードを **Before User Prompt** にします（[順序と挿入](lorebooks/entries.md#order-and-insertion)）。こうした項目は物語の後ろ、プロンプトの末尾に置かれるので、キャッシュを乱しません。常に変わらない設定はロアブロックに残しておきます。
- 使わないブロックはマスターテンプレートから外し（たとえば、モデルにメモを渡さないなら作者メモ）、システムメッセージが変わらないようにします。
- パートのメニューで **Compare Prompt** を開くと、キャッシュがどこで途切れるかを確認できます。そのパートのプロンプトを以前のパートのプロンプトと比較し（デフォルトでは直近のもの。選択ボックスには、それより前のパートとそのパートのスワイプが並びます）、最初に違いのあるメッセージを示します。[Compare Prompt](#compare-prompt) を参照してください。

### Compare Prompt

パートのメニューにある **Compare Prompt**（デスクトップとスマートフォンの両方）は、*なぜこのパートではキャッシュが使われなかったのか？* という疑問に答えます。2つのプロンプトのメッセージ（システムメッセージ、続いてパートごとのユーザーメッセージとモデルの回答、最後にそのターンのユーザーメッセージ）を一覧にし、それぞれに「同じ」「変更」「追加」「削除」の状態を表示します。最初に違いのあるメッセージは強調表示され、それ以降のメッセージには *Read again* の印が付きます。サーバーは、最初の違いより後ろをすべて読み直すためです。表の上には次の情報が表示されます。

- 最初の違いがある位置（メッセージと文字位置）と、プロンプトの先頭から同じ内容がどれだけ続いているか（文字数と、おおよそのトークン数）。
- 違いの解釈：**システムメッセージ**が違う（2つのリクエストの間で、ジェイルブレイク、テンプレート、ロア、要約、メモのいずれかが変わった。最もよくある原因です）、**物語の途中**のパートが違う（編集、再生成、または要約への置き換えがあった）、**物語の開始位置がずれた**（古いパートが除外または要約された）、あるいは違いが**以前のプロンプトの最後のメッセージ**だけである（そのターンのユーザーメッセージで、物語の中では繰り返されないもの）。この最後のケースは、次のパートやスワイプで再利用できる最大限の状態です。それでもサーバーがキャッシュを使わなかった場合、原因はプロンプトではありません（スロット、モデル、セッションIDを確認してください）。

メッセージを選択すると、2つの文章が、最初の違いの少し手前から左右に並んで表示されます。比較されるのはメッセージだけです。モデル、リクエストのツール、サーバーのスロットは、保存されるプロンプトに含まれません。比較するには、パートに保存済みのプロンプトが必要です（作者が自分で入力したパートや、プロンプトが保存されるようになる前に生成されたパートにはありません）。

下記のリクエストの種類は、種類を切り替えたときに何が保持されるかを左右します。そのうちどれだけが使われるかは、プロンプトによって決まります。
<a id="using-it-one-slot-on-disk-with-llamacpp"></a>

## 使い方：llama.cpp でディスク上のスロットを 1 つ使う

サーバーのキャッシュ用メモリが足りない場合に役立つ値です。複数のスロットを保持できるだけのメモリを持つローカルの `llama-server` なら、作業の種類ごとにキャッシュを保持できるので、それ以上は何も必要ありません。メモリが **1 つ** のスロット分しかない場合、別の種類の作業をするたびに物語のキャッシュが捨てられます。パートの注釈、その後の書き直し、次の生成は、毎回プロンプトを最初から読み直すことになります。

解決策は、すべての種類のキャッシュをディスクに保存しておき、その種類のリクエストが届いたときに 1 つのスロットへ入れ替えることです。`llama-server` はスロットをファイルに保存して復元できます。その前段に置くプロキシは、リクエストがどの種類かをヘッダーから判別します。下の例は [LiteLLM](https://docs.litellm.ai/) 用のフックです。

**必要条件：** 2026-10-08 以降の `llama-server`（llama.cpp PR #26004、*preserve context checkpoints across slot save/restore*）。これより古いものは、スロットのメモリは書き出して復元しますが、[コンテキストチェックポイント](#why-a-cache-may-not-help)は扱いません。そのため、スライディングウィンドウを持つモデル（たとえば Gemma）やハイブリッドモデルは、変わっていない部分がどれだけあっても、復元のたびにプロンプト全体を読み直します。ビルドは `llama-server --version` で確認してください。移動するタグ（`full`、`server` など）を使ったコンテナイメージは、pull するまで更新されません。

`llama-server` を、スロット 1 つとファイル用のフォルダーを指定して起動します。

```sh
llama-server -m model.gguf -c 65536 -np 1 --slot-save-path /var/cache/llama-slots
```

次の内容を `slot_cache.py` という名前で、LiteLLM の設定ファイルの隣に保存します。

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

そして LiteLLM の `config.yaml` で有効にします。コールバックを指定し、`llama-server` へ向かうルートの `model_info` に `slot_cache` を指定します。ワイルドカードのエントリが 1 つあれば十分で、LiteLLM にモデルを列挙する必要はありません（モデルはサーバーが知っていて、使いたいものはクライアントが指定します）。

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

フックには専用のアドレスは必要ありません。リクエストの送り先ルートの `api_base` と `api_key` を使います（スロットはサーバーのルート直下にあるので、末尾の `/v1` は取り除かれます）。処理の対象になるのは `slot_cache` を持つルートだけです。それ以外のモデル（たとえばクラウドのモデル）へのリクエストは、ヘッダーが付いていてもそのまま通過します。複数のサーバーを並行して使うこともでき、それぞれが自分のスロットを持ちます。ワイルドカードの場合、ルートはクライアントが要求したモデルになるので、ファイルはモデルごとに保存されます（`qwen3-32b`）。別の設定が必要なモデルがあれば、ワイルドカードと並べて名前で列挙することもできます。LiteLLM はモデル名の `/` より前の部分をプロバイダーとして読み取ります。そのため、それを含む名前（ルーターのプリセットのような `org/model`）の場合は、ルート `model_name: "openai/*"` を使い、Marginalia にはモデル名を `openai/org/model` として指定してください。フックが `openai/` を取り除くので、ファイルとスロットの呼び出しにはサーバーが知っている名前が使われます。ルートとその `model_info` は `model_list` から読み込まれます。設定ファイルなしで起動したプロキシ（`litellm --model ...` のみ）にはどちらもないため、フックは何もしません。その代わりになるのが、ワイルドカードのエントリ 1 つです。

**ルーターモードの `llama-server`**（1 つのアドレスの背後に多数のモデルがあり、必要に応じて読み込まれる）でも動作します。各モデルは独自のスロットを持つ別々のインスタンスなので、フックはサーバー、モデル、スロットごとに状態を保持し、スロット呼び出しの本文にモデル名を指定します（クライアントが使った名前から LiteLLM の `openai/` を除いたもの。ルート名がモデル名と異なる場合は、設定 `model` で別の名前を指定できます）。必要なのは 2026 年 2 月以降の llama.cpp で、これは `/slots` をインスタンスに転送します（それ以前は `400 Invalid action` と応答していました）。

ルーターが一部のモデルしか保持できない場合（`--models-max`、既定は 4）、別のモデルを要求すると、最も長く使われていないモデルがアンロードされ、そのモデルのスロットはキャッシュごと失われます。フックは同じ順序を追跡し（`slot_cache` の `models_max`、または `LLAMA_MODELS_MAX` を、`--models-max` と同じ数にします。制限なしは 0）、ルーターがそのモデルをアンロードする原因になるリクエストの **前に** そのスロットを保存します。そのためには、プロキシがルーターの唯一のクライアントでなければなりません。別の経路でルーターに届くリクエストは把握できません。保存のために、ルーターがアンロードしたモデルが読み込まれることはありません。
動作はこうです。セッションのキャッシュは、毎回のリクエストの後ではなく、**そのスロットが別の用途に必要になったとき**（別の種類のリクエスト、別のモデル、またはルーターによるモデルのアンロード）にディスクへ書き込まれます。生成のたびに 3 GB を書き込んでいては、サーバーが遅くなるだけです。そのため、ファイルは最初の切り替えの後に現れます。たとえば「生成、注釈、生成」の順なら、注釈の前にまず生成のキャッシュが保存されます。`slot_cache` の `save_idle_seconds`（または `LLAMA_SAVE_IDLE_SECONDS`）を指定すると、その時間リクエストがなかった場合にもキャッシュが書き込まれるので、作業をやめて間もなくフォルダーに保存されます。リクエストが来ると待ち時間は最初からになり、すでにディスクにあるキャッシュは次の切り替えで再び書き込まれることはありません。フックは、スロットが空いているときにだけ保存・復元・消去を送ります（`GET /slots`、`is_processing` に問い合わせます。そのエンドポイントがなければすぐに送ります）。`llama-server` はリクエストの実行中、こうした呼び出しを保留し、リクエストが 1 つ終わるたびに保留中の呼び出しを 1 つだけ解放します。そのため、その後ろに届いた別のクライアントのリクエストが、いつまでも待たされる可能性があるからです。保存の書き込み中、サーバーは他に何もしません。

詳しくは次のとおりです。スロットにあるセッションとは別のセッションからリクエストが届くと、フックはスロットに入っていたセッションの名前でスロットを保存し、新しいセッションのファイルを復元して（まだファイルがなければスロットを空にして）から、リクエストを先へ進めます。ファイルは **ルートごと**（`model_name`）に保存されます。保存した状態は、それを書き出したモデルにしか合わないため、ファイル名はルートとセッションから付けられ、同じサーバーとフォルダーを使っていても 2 つのルートが同じファイルを共有することはありません。その後サーバーは、復元されたプロンプトと異なる部分だけを読みます。キャッシュを復元できない、ファイルがなくなっている、サーバーが応答しない、といった場合も、プロンプトが読み直されるだけです。フックが原因でリクエスト自体が失敗することはありません。

知っておくべきこと：

- **サイズ。** ファイルにはスロットのメモリ **とそのコンテキストチェックポイント** が入るため、両方を合わせた大きさになります。長い物語と大きなモデルなら、数百メガバイトから数ギガバイトです。実測例：31 B のモデルで 18,000 トークンのプロンプトの場合、ファイルは 1.3～11 GB で、最大のものは約 1.5 GB のキャッシュに加えて、約 450 MB のチェックポイントが約 18 個ありました。サーバーは既定で最大 32 個のチェックポイントを保持し、入れ替えのたびにそのすべてを書き込み、読み込みます。`llama-server` の `--ctx-checkpoints N` で上限を設けると、ファイルが小さくなり入れ替えも短くなります。ただし、チェックポイントが役立つのは、次のプロンプトがキャッシュ済みのものと最初に異なる位置が、そのチェックポイントの位置か直後である場合だけです。新しいパートやスワイプでは、最後のユーザーメッセージの先頭（最新のチェックポイント）で違いが生じますが、注釈や書き直しでは数パート前のパートが変わることがあるので、物語がさかのぼる分だけチェックポイントを残してください（フックの `prompt:` の行を見れば、各リクエストがどこで異なるかが分かります）。ファイルはルート、ユーザー、種類ごとに 1 つで、それぞれ同じ場所に上書きされるため、フォルダーはその数以上には大きくなりません。
- **速度。** 入れ替えがプロンプトの読み直しより速いことを確認してください（フックは保存と復元のたびにサイズと時間をログに記録します）。上の例を、NVMe ディスクと AMD Radeon AI PRO R9700 で動かした場合、11 GB の保存に 6 秒、20,000 トークン分の 7.6 GB の復元に 8 秒で、1 回の入れ替えは約 14 秒でした。一方、その長さのプロンプトを毎秒 440 トークンで読み直すと約 45 秒かかり、プレフィルの時間はプロンプトが長くなるほど増えます。チェックポイントなしでは、同じファイルは約 1 GB で、入れ替えは 5 秒でした。
- **メモリ。** スロットのチェックポイントは、サーバーの **システムメモリ**（GPU のメモリではありません）に保持され、最大 `--ctx-checkpoints` 個（既定は 32 個、大きなモデルでは 1 つ数百メガバイト）です。保存や復元では、そのすべてを読み書きします。`llama-server` は、手放したスロットのプロンプトも独自のメモリキャッシュ（`--cache-ram`、既定は 8 GiB）に保持します。フックのファイルが同じ役割を果たすので、メモリが足りないマシンでは 0 に設定してかまいません。マシンがスワップを始めると、チェックポイントをまずスワップから読み戻す必要があるため、保存と復元が数倍遅くなります。ディスクを調べる前に `free -h` を確認してください。
- **上限。** 上限がないと、フォルダーはルート、ユーザー、種類の数に応じて大きくなります。ルートの `slot_cache` に `max_files`（ファイル数）や `max_gib`（合計サイズ）を設定すると（全ルートに適用する場合は、プロキシの環境変数 `LLAMA_CACHE_MAX_FILES` と `LLAMA_CACHE_MAX_GIB`）、フックは保存のたびに、**そのルートの** キャッシュのうち **使われて** から最も時間が経ったものを削除します。キャッシュの復元も使用とみなされます。保存したばかりのキャッシュや、これから復元するキャッシュは削除しません（そのため、2 つのセッションが交互に使うルートは、上限にかかわらず少なくとも 2 つのファイルを保持します）。また、そのルートのファイルにしか触れないので、他のルートやフォルダー内の他のファイルは安全です。`max_gib` より大きいキャッシュが 1 つだけの場合は残ります（ログに警告が出ます）。削除するにはフォルダーが必要です。`save_path`（または `LLAMA_SLOT_SAVE_PATH`）に、プロキシから見た `--slot-save-path` フォルダーを設定してください。コンテナ内の `llama-server` を使う場合は、両方のコンテナがマウントするボリュームになります。設定しなければ何も削除されません。削除されたキャッシュは、そのセッションが一度プロンプトを読み直すことになるだけです。上限は任意です。サイズの上限が不要なら、ホストの cron ジョブでも同じことができます。たとえば `find /srv/ai/slots -name '*.bin' -mtime +2 -delete` です（使用中のキャッシュは、セッションが入れ替えで追い出されるたびに保存し直されるので、経過時間は毎回ゼロに戻ります）。外部からファイルを削除してもフックに害はなく、ないファイルはキャッシュミスになるだけです。
- **ルートのモデルを変えた後は**、フォルダー内のそのルートのファイル（名前がルート名で始まります）を削除してください。別の重みで保存された状態は、新しいモデルには合いません。
- **切り替えのたびに保存と復元のコストがかかります。** [自動注釈](books/annotations.md)をオンにすると、パートの後に注釈と書き直しが続くため、1 ターンで 3～4 回入れ替わることがあります。頼りにする前に、1 ターンの時間を測ってください。
- **プロキシを再起動すると**、どのセッションがスロットにあるかが忘れられます。再起動後の最初のリクエストは自分のファイルをスロットに上書きで復元し、スロットの内容は失われます。
- **フックが知らないうちにルーターがモデルをアンロードした場合**（`models_max` の設定違いや、別のクライアント）、スロットは空なのに、フックは最後のセッションがまだ入っていると考えます。同じセッションへのリクエストは、単にプロンプトを読み直します。別のセッションへのリクエストは、まず空のスロットをそのセッションのファイルに上書き保存するので、そのキャッシュも失われます。どちらも代償はプレフィル 1 回分だけです。
- **`llama-server` は単純な保存や復元をログに記録しません**（追加または復元したコンテキストチェックポイントと、エラーは記録します）。実行内容はその応答に含まれており、プロキシのログ（`LITELLM_LOG=INFO` を指定した場合）に、フックが行う呼び出しごとの行として記録されます。たとえば `slot_cache: https://… restore <file> (openai/model): ok (21920 tokens, 2580 MB,
  3.1 s)`、`… save <file> …: ok (…)`、`… restore … miss (400)` です。セッションの最初のリクエストがキャッシュミスになるのは正常です（llama-server は「Unable to restore slot, no available space in KV cache or invalid slot save file」と記録します）。本当の問題は警告として出ます。アドレスと一致しない証明書、拒否された API キー、応答しないサーバーなどです。
- **プロンプトのどこが異なるか。** セッションの 2 回目以降のリクエストごとに、そのセッションの直前のプロンプトとどこまで同じかを示す行がログに出ます。たとえば `slot_cache: <route>_<session> prompt: 14 messages, the last
  one had 12: the first 11 are the same, message 12 (user) is the same for its first 2150 of 9031 characters` です。サーバーがキャッシュを再利用できるのはそこまでです（メッセージは 1 トークンあたり約 3～4 文字です）。したがって、2 回目のリクエストがほぼすべてを読み直している場合は、この行を読んでください。そこに示されたメッセージが、冒頭が変わったメッセージです。この行は、2 つのプロンプトの最後のメッセージも比較します。そこには変化する内容（ロア、パート、タスク）が入っています。物語がパート 1 つ分伸びると、以前の最後のメッセージはもう同じ位置にはありません。2 つの最後のメッセージで共通する文字数が、たとえばロアがどこまで同じかを表します。
- **何も起こらない場合は**、プロキシのログ（`docker logs litellm-proxy 2>&1 | grep slot_cache`）を確認してください。フックが動いていれば呼び出しごとに行が出ます。`slot_cache` のないルートへの Marginalia からのリクエストは、一度だけ報告されます（`not used for <route>: no model_info.slot_cache`）。`slot_cache` の行がまったくなければ、フックは実行されていません。コンテナに古いファイルや設定が残っています。コンテナにマウントした単一のファイル（`./slot_cache.py:/app/slot_cache.py`）は、エディターがファイルを置き換えた場合、コンテナ作成時のバージョンを表示し続けます。`docker compose up -d
  --force-recreate` を実行すれば新しいものが読み込まれます（単なる再起動では読み込まれません）。ファイルが古すぎる場合、`docker exec litellm-proxy grep -c save_idle_seconds
  /app/slot_cache.py` は 0 を出力します。
- **Docker では**、プロキシと `llama-server` は 2 つのコンテナになります。そのため `--slot-save-path` のフォルダーは、両方がマウントするホスト上のディレクトリにします（プロキシにはそこへの書き込み権限が必要です。古いファイルを削除し、使用したファイルの日時を更新するためです）。フックのファイルは LiteLLM の設定の隣に置き、`api_base` はプロキシから到達できるアドレスにします。サーバーが TLS を使う場合は、証明書のホスト名を使います。

  ```yaml
  # llama-server                              # litellm
  volumes:                                    volumes:
    - /srv/ai/slots:/slots                      - ./litellm_config.yml:/app/config.yml:ro
  command: >                                    - ./slot_cache.py:/app/slot_cache.py:ro
    ... -np 1 --models-max 1                    - /srv/ai/slots:/slots
    --slot-save-path /slots
  ```

  ルートの `slot_cache` には `save_path: /slots` と `models_max: 1` を指定します。
- フックは `CustomLogger.async_pre_call_deployment_hook` を使います。これは、LiteLLM がデプロイメントを選んだ後、リクエストを送る前に呼び出すものです（バージョン 1.106.5 は、実際のルーターと代役のサーバーで確認しました）。お使いのバージョンで確認してください。1 つのサーバーを再起動して 1 つのアドレスの背後でモデルを入れ替えるプロキシ（llama-swap）には対応していません。スロットの呼び出しが、そのとき読み込まれているモデルに届いてしまうためです。これらはいずれも実際の `llama-server` ルーターに対しては実行していません。テストでは、フックが行う呼び出しを確認する代役を使っています。
<a id="freeing-the-gpu-for-another-model"></a>

## 別のモデルのために GPU を空ける

言語モデルを載せている GPU には、その隣に画像モデルや音声モデルを置く余地はありません。`llama-server` をルーターモードで使っている場合は、2 つ目のフックによって、要求に応じてモデルをアンロードできます。[GPU ロック](administration/gpus.md)のステップ（画像サーバーや音声サーバーのロックが、そのサーバーを起動する前に実行するもの）から、プロキシへのリクエストで依頼します。キーは、ほかのすべての操作で使っているものと同じです。

```sh
curl http://litellm:4000/v1/chat/completions \
  -H "Authorization: Bearer $LITELLM_KEY" \
  -H "X-Llama-Unload: all" \
  -H "Content-Type: application/json" \
  -d '{"model": "qwen3-32b", "messages": [{"role": "user", "content": "unload"}]}'
```

ヘッダー `X-Llama-Unload` の付いたリクエストには、フック自身が応答し（HTTP 200、本文は `unloaded: <names>`）、モデルに届くことはありません。フックはルーターのモデル一覧を取得し（`GET /models`）、ロードされているものをアンロードして（`POST /models/unload` にモデル名を指定）、どれもメモリに残っていないとルーターが報告するまで待ちます（`loaded`、`loading`、`unloading` の状態はメモリを保持しています）。待つ時間は最大で `LLAMA_UNLOAD_WAIT_SECONDS`（120）です。サーバーに接続できない場合、エラーが返された場合、または待ったあともモデルが残っている場合は、エラー（HTTP 502）が返ります。そのため、このリクエストを最初の取得ステップにしているロックが、GPU がいっぱいのまま別のモデルを起動することはありません。モデルは自動的に戻ります。次の通常のリクエストでルーターが再びロードするので、言語モデルについては、プラグインの *after* リクエストは空のままでかまいません。本文のモデル名は、いずれかのルートが受け付けるものであれば何でもかまいません（ルート `openai/*` の場合は `openai/` で始まる名前、たとえば `openai/unload`）。意味を持つのはヘッダーのほうです。どのルートも受け付けない名前を指定すると、モデルがアンロードされた*あとで* 400 が返ります。LiteLLM が名前を調べる前にフックが実行されるためです。アンロードの対象は 1 つのモデルではなく、ルートに `unload` があるすべてのサーバーです。

このフックは `gpu_unload.py` という独立したスクリプトで、`slot_cache.py` の隣に置き、それと連結して使います。両者は互いに依存していないので、`gpu_unload.py` はキャッシュフックがなくても動作します。両方を連結している場合、`gpu_unload.py` は LiteLLM のコールバックの中からキャッシュフックを見つけて、その `release_server` を呼び出します。これは**まず各スロットのキャッシュを保存し、そこに何が入っていたかを忘れます**。そのため、次のリクエストでは、そのセッションのキャッシュが再ロードされたモデルに復元されます。（この呼び出しがないと、キャッシュフックはセッションがまだスロットにあると思い込んで何も復元せず、モデルを入れ替えるたびにプロンプト全体が読み直されることになります。）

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

Docker では、このファイルも `slot_cache.py` と同じようにコンテナ内にある必要があります。プロキシの `volumes` に、`slot_cache.py` の行と並べて `- ./gpu_unload.py:/app/gpu_unload.py:ro` を追加してください。ファイルがない場合は、起動時に `ImportError: Could not import proxy_handler_instance from gpu_unload` と表示されます（本当の原因である `FileNotFoundError` やスクリプト自体のエラーは、ログの数行上に出ています）。

`litellm_config.yml` で 2 つを連結し、ルートに `unload` を指定します。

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

これを [GPU ステップ](administration/gpus.md)にします。上記のアドレスに、ヘッダー `Authorization: Bearer <key>` と `X-Llama-Unload: all`、そして例の本文を付けて `POST` するステップです（ヘッダーは暗号化して保存されます）。そして、画像サーバーと音声サーバーのロックの取得ステップの先頭に置いてください。

もう一方のモデルのサーバーも、同じプロキシを通して制御できます。LiteLLM は、あるパスを別のアドレスへ中継できます（`general_settings: pass_through_endpoints`、`path`、`target`、`include_subpath: true`。プロキシのキーは確認されますが、クライアントの `Authorization` ヘッダーは中継先に**渡されない**ため、中継先には `headers` で専用のシークレットを設定します）。音声サーバーや画像サーバーの隣に置いて、そのコンテナを停止・起動する小さなサービスは、こうした中継先の一例です。[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control) がそれにあたります（`POST /<container>/start` はコンテナ内のサービスの準備ができた時点で応答し、`stop` はコンテナが終了した時点で応答します。README には compose の例と、音声サーバー向けの LiteLLM ルート `/v1/audio/speech` が載っています）。また、指定したモデル**以外**のルーターのモデルをアンロードすることもできます（`POST /llama/unload` に `{"keep": ["my-model"]}` を指定）。これにより、Marginalia と、同じルーターを使う別のプログラムは、互いのことを知らなくても、それぞれ自分のモデルだけを残せます。ただし、この呼び出しは、フックのようにスロットキャッシュを保存しません。

```yaml
general_settings:
  pass_through_endpoints:
    - path: "/gpu"
      target: "http://gpu-control:8000"
      include_subpath: true
      headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
```

確認した内容は次のとおりです。LiteLLM 1.108.3 と、`loaded`、`unloading`、`unloaded` を報告する代役のルーターを使って試しました（状態が `unloaded` になるまで応答は保留されました。停止しているサーバーに対しては 502 が返りました。両方のフックを連結した場合は、アンロードの前にスロットが保存され、次のリクエストで復元されました。`gpu_unload.py` だけの場合は、ほかには何も呼び出されませんでした。パススルーは中継先に届き、クライアントが送った値の代わりに独自の `headers` の値を付加し、キーのないリクエストは拒否しました）。また、LiteLLM の背後にある実際の `llama-server` ルーター（31B のモデル 1 つ）に対しても実行しました。リクエストは 1～2 秒後に `unloaded: <model>` を返し、ルーターのログには `stopping model instance` と `exited with status 0` が記録されました（プロセスがなくなったので、メモリは解放されています）。何もロードされていない状態で 2 回目のリクエストを送ると、すぐに `unloaded: nothing` が返りました。次の通常のリクエストは、ルーターがモデルを再びロードしたため、約 1 分かかりました。お使いの `GET /models` で状態の名前が異なる場合は、スクリプト内の `IN_MEMORY` を変更してください。
