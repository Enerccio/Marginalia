---
label: 提示词缓存与会话 ID
order: 975
icon: database
---

# 提示词缓存与会话 ID

模型服务器会保留它刚刚读过的提示词（即*提示词缓存*），这样下一个以相同文本开头的请求就不必再重新读一遍。对于一部长篇故事来说，这就是只等几秒钟与要等上几分钟的差别。只有当新的提示词与旧的提示词开头一致时，缓存才能起作用（参见[缓存为什么可能没有帮助](#why-a-cache-may-not-help)）。Marginalia 还可以告诉服务器**一个请求属于哪一类工作**，这样服务器，或者放在它前面的代理，就能为每一类工作各保留一份缓存。

<a id="what-is-sent"></a>

## 发送的内容

Marginalia 为某一类工作发出的每个请求都会带上 HTTP 请求头

```
X-Session-ID: 3f9a0c1d5b7e4a2c8d6f1e0b9a7c5d3e
```

对于同一位用户所做的同一类工作，这个值是相同的，与具体是哪本书无关；不同的用户、不同的类别，值则各不相同：

| 类别 | 请求 |
|---|---|
| generation（生成） | 新的段落、*重新生成*和*滑动切换*：它们的提示词共享同一个故事，因此共享同一个值。 |
| impersonate（代笔） | *Impersonate*。 |
| annotate（批注） | *用 AI 添加批注*和自动批注；两阶段模式中的第二个模型有它自己的值。 |
| redraft（重写） | *重写*以及自动批注中的重写。 |
| summary（摘要） | 摘要。 |
| agent（代理） | [代理](agents.md)的请求；每次运行都有自己的值，因为每次运行都会形成各自的对话。 |
| help（帮助） | 帮助助手。 |
| plugins（插件） | 每个插件各有一个值：*Reviewer*、*侧边查询*（它的标签页标题另有一个值）、*世界书生成器*、*故事弧大纲*、*转换器*、*漫画生成器*（脚本、标签和翻译各一个）以及*分镜*（脚本、角色阵容、片段和片段修改各一个）。 |

不属于任何类别的请求（列出模型、测试连接、统计 token）不会发送这个请求头。

这个值是由用户和类别经过带密钥的哈希得到的（密钥来自[数据文件夹](administration/index.md#the-data-folder)中的 `secret.key`）。它既不会泄露用户，也不会泄露书籍，任何人都无法推算出它属于谁，而且同一位用户在另一个安装实例上会得到不同的值。每位用户、每个类别只有一个值，而不是每本书一个，因此服务器需要保留的缓存数量不会超过这个数目。

所有提供方都会发送它：兼容 OpenAI 的提供方，以及 [Anthropic Claude](extensions/anthropic.md) 和 [Google Gemini](extensions/google-genai.md) 提供方。不使用这个请求头的服务器会直接忽略它。没有可以关闭它的设置。

<a id="why-a-cache-may-not-help"></a>

## 缓存为什么可能没有帮助

服务器只会复用缓存中新提示词与旧提示词**从第一个 token 起**完全一致的那一部分；第一处不同就会让复用到此为止，在它之后的所有内容都要重新读取，无论其中有多少没有改动。请看请求开始时打印的 `llama-server` 这一行：

```
selected slot by LCP similarity, sim_best = 0.163, f_keep = 0.151
```

`f_keep` 表示新请求保留了缓存提示词的多大比例。接近 1 说明缓存被用上了；这里只用上了 15 %，说明新的提示词很早就与缓存中的提示词不同了，不管这份缓存是从磁盘恢复的，还是一直留在槽位中。

采用**滑动窗口**的模型（例如 Gemma）以及混合模型无法丢弃缓存的末尾，再从中间接着继续。就 `llama.cpp` 的源代码所能看出的而言，只有当新的提示词恰好是缓存提示词的延伸，或者在两者出现差异的位置或更靠前的位置存在一个**上下文检查点**时，`llama-server` 才能从缓存的提示词继续。它只会在用户消息的开头（相互间隔至少 8192 个 token）以及提示词结束前不久创建检查点，并把它们保存在槽位文件中（INFO 日志行 `appended N context checkpoint(s)` 和 `restored N context checkpoint(s)` 会说明何时保存）。没有可用的检查点时，无论 `f_keep` 怎么说，它都会把整个提示词重新读一遍，而且只在 trace 级别才会报告这一点（`-lv 4`：`forcing full prompt re-processing due to lack of cache data`）。这就是为什么生成、批注和重写所用的故事都是以一连串消息的形式发送的，每个段落都是模型在用户的一条消息之后给出的回答：用户的最后一条消息会被设为检查点，下一次请求正是从这里开始出现差异，而新增的段落只会在末尾追加消息。从日志中判断一次冷预填充：第一条 `prompt processing, n_tokens = 4096` 行在这里约 7 秒后才出现；如果复用了前缀，它会在一两秒后出现。

[提示词](books/prompts.md#how-the-prompt-is-put-together)以**系统消息**开头，故事跟在它后面，所以系统消息中的内容必须在各次请求之间保持不变。在默认的主模板中，系统消息依次包含世界书块、摘要和作者备注（批注）。当其中任何一项在两次请求之间发生变化时（这很常见：新的文本激活了其他世界书条目，新增了摘要，新增或解决了一条备注），缓存只在这一点之前有效，它后面的整个故事都要重新读取。当故事放不下时，最早的段落会最先从提示词中移出，这会使故事的起点每一轮都向后移动一个段落。以下做法有帮助：

- 把每个段落间都会变化的条目的插入方式设为**在用户提示词之前**（[顺序与插入](lorebooks/entries.md#order-and-insertion)）：它们会被放到提示词的末尾、故事之后，不会干扰缓存。始终成立的内容则保留在世界书块中。
- 对于带有[简短版本](lorebooks/entries.md#short-versions)的条目，即使过滤条件匹配也发送简短版本：这样世界书块在每个请求中都是同样的几行，而模型要打开的内容则放在末尾。
- 把你不用的块从主模板中去掉（例如，如果你不向模型提供备注，就去掉作者备注），这样系统消息就能保持不变。
- 在段落菜单中打开**比较提示词**，查看缓存在哪里中断：它会把该段落的提示词与更早一个段落的提示词进行比较（默认是最近的一个；列表框中列出它之前的段落及其滑动切换版本），并标出第一条不同的消息。参见[比较提示词](#compare-prompt)。

<a id="compare-prompt"></a>

### 比较提示词

段落菜单中的**比较提示词**（桌面端和手机端）用来回答*为什么这个段落没有用上缓存？*它会列出两个提示词中的各条消息（系统消息，然后每个段落一条用户消息和一条模型回答，最后是本轮的用户消息），并为每条消息给出状态：相同、已更改、已添加或已删除。第一条不同的消息会被高亮显示，其后的消息则标为*重新读取*，因为服务器会把第一处差异之后的所有内容都重新读一遍。表格上方显示：

- 第一处差异的位置（哪条消息、第几个字符），以及从开头起有多少提示词是相同的，以字符数和大约的 token 数表示；
- 对差异的解读：**系统消息**不同（越狱提示、模板、世界书、摘要或备注在两次请求之间发生了变化：最常见的原因）；**故事中间**的某个段落不同（它被编辑、重新生成，或被摘要取代）；**故事的起点移动了**（最早的段落被省略或被概括）；或者差异只在**较早那个提示词的最后一条消息**，也就是那一轮的用户消息，而故事中并不会重复它。最后这种情况是下一个段落或一次滑动切换所能复用的最大范围；如果服务器仍然没有用上缓存，那么原因不在提示词（请检查槽位、模型和会话 ID）。

选中一条消息，就会并排显示两段文本，从第一处差异稍前的位置开始。只比较消息：模型、请求所带的工具以及服务器槽位都不属于已保存提示词的一部分。该段落需要有已保存的提示词（由作者亲自输入的段落，以及在系统开始保存提示词之前生成的段落都没有）。

下面这些请求类别，关系到在你切换它们时会保留哪些内容；而提示词则决定其中有多少能被用上。
<a id="using-it-one-slot-on-disk-with-llamacpp"></a>

## 使用方法：用 llama.cpp 在磁盘上保存单个槽位

如果服务器的内存不够放缓存，这个值就适合你。本地的 `llama-server` 若有足够内存容纳多个槽位，就可以为每一类工作各保留一份缓存，不需要其他设置。如果内存只够 **一个** 槽位，其他每一类工作都会把故事的缓存冲掉：某一部分的注释、随后的重写，以及下一次生成，每次都要重新读取各自的提示词。

解决办法是把每一类工作的缓存保存在磁盘上，当这一类请求到来时，再把对应缓存换入这唯一的槽位。`llama-server` 可以把槽位保存到文件并恢复；位于它前面的代理可以根据请求头得知请求属于哪一类。下面的示例是用于 [LiteLLM](https://docs.litellm.ai/) 的钩子。

**要求：** `llama-server` 需为 2026-10-08 或更新的版本（llama.cpp PR #26004，*preserve context checkpoints across slot save/restore*）。更旧的版本会写入并恢复槽位的内存，但不包括它的[上下文检查点](#why-a-cache-may-not-help)，因此使用滑动窗口的模型（例如 Gemma）或混合模型，每次恢复后都会把整个提示词重新读一遍，即使其中大部分没有变化。请用 `llama-server --version` 检查你的版本；使用浮动标签的容器镜像（`full`、`server`……）不会自动更新，需要你自己拉取。

用一个槽位和一个存放文件的文件夹启动 `llama-server`：

```sh
llama-server -m model.gguf -c 65536 -np 1 --slot-save-path /var/cache/llama-slots
```

把下面的内容保存为 `slot_cache.py`，放在 LiteLLM 配置文件旁边：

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

然后在 LiteLLM 的 `config.yaml` 中启用它：加入回调，并在通往 `llama-server` 的路由的 `model_info` 中加入 `slot_cache`。只需一个通配符条目，不必在 LiteLLM 中列出任何模型（服务器认识它们，客户端会指明想用哪一个）：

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

钩子不需要单独的地址：它使用请求所走路由的 `api_base` 和 `api_key`（槽位接口位于服务器根路径，所以末尾的 `/v1` 会被去掉）。只有带 `slot_cache` 的路由会受影响；其他模型（例如云端模型）的请求即使带有该请求头，也会直接放行。多台服务器可以并行工作，各自拥有自己的槽位。使用通配符时，路由就是客户端所请求的模型，因此文件按模型分别保存（`qwen3-32b`），如果某些模型需要其他设置，你仍然可以在通配符之外按名称单独列出它们。LiteLLM 会把模型名中 `/` 之前的部分当作提供商，所以对于名称中含有该符号的模型（`org/model`，比如路由器预设），请使用路由 `model_name: "openai/*"`，并在 Marginalia 中把模型写成 `openai/org/model`：钩子会去掉 `openai/`，文件和槽位调用使用的都是服务器认识的名称。路由及其 `model_info` 来自 `model_list`：不带该文件启动的代理（只有 `litellm --model ...`）既没有路由也没有这些设置，钩子在那里什么也不做。这一个通配符条目就是替代办法。

**路由器模式下的 `llama-server`**（一个地址后面有多个模型，按需加载）同样可用：每个模型都是拥有自己槽位的独立实例，因此钩子按服务器、模型和槽位分别记录状态，并在槽位调用的请求体中写明模型名（即客户端使用的名称，不带 LiteLLM 的 `openai/`；对于名称并不等于模型的路由，可以用设置 `model` 指定另一个名称）。这需要 2026 年 2 月或更新的 llama.cpp，它会把 `/slots` 转发给对应实例（此前它会返回 `400 Invalid action`）。

当路由器只能同时保留一部分模型时（`--models-max`，默认为 4），请求另一个模型会让它卸载最久未用的那个模型，该模型的槽位以及其中的缓存也随之消失。钩子遵循同样的顺序（把 `slot_cache` 或 `LLAMA_MODELS_MAX` 中的 `models_max` 设为与 `--models-max` 相同的数字；0 表示不限制），并在导致路由器卸载它的那个请求 **之前** 保存该槽位。为此，代理必须是路由器唯一的客户端：以其他方式到达路由器的请求，钩子是看不到的。保存操作绝不会去加载路由器已经卸载的模型。它的做法是：一个会话的缓存会在 **槽位要让给另一个会话时** 写入磁盘（另一类请求、另一个模型，或路由器卸载了该模型），而不是在每次请求之后写入：每次生成后都写 3 GB 只会拖慢服务器。所以文件要在第一次切换之后才会出现，例如生成、注释、生成：注释会先把生成的缓存保存下来。如果在 `slot_cache`（或 `LLAMA_SAVE_IDLE_SECONDS`）中设置 `save_idle_seconds`，那么在这么长时间内没有请求时缓存也会被写入，这样你停止工作不久，文件夹里就已经有了它；新的请求会让等待重新计时，已经在磁盘上的缓存在下一次切换时不会重复写入。只有在槽位空闲时，钩子才会发送保存、恢复或清除（它会查询 `GET /slots`、`is_processing`；如果没有这个接口，就立即发送）：`llama-server` 会在有请求运行时把这类调用暂时挂起，并且每有一个请求结束才放行一个被挂起的调用，所以排在它后面到达的其他客户端的请求可能会在那里一直等下去。保存写入期间，服务器不会做别的事。

细节如下：当来自另一个会话（而非槽位中当前会话）的请求到达时，钩子会以原先在槽位中的会话的名称保存槽位，恢复新会话的文件（如果还没有文件，就清空槽位），然后让请求继续。文件按 **路由** 分别保存（`model_name`）：保存的状态只适用于写出它的那个模型，所以文件以路由和会话命名，两条路由绝不会共用一个文件，即使它们使用同一台服务器和同一个文件夹。之后服务器只需读取与已恢复的提示词不同的部分。缓存无法恢复、文件已不存在或服务器没有响应，都只意味着要重新读取提示词；请求本身绝不会因为钩子而失败。

需要了解的事项：

- **大小。** 一个文件包含槽位的内存 **以及它的上下文检查点**，所以大小是两者之和：对于长篇故事和大型模型，从几百 MB 到几 GB 不等。一个实测例子：31 B 模型、18,000 个 token 的提示词，生成的文件为 1.3 到 11 GB，最大的那个除了约 1.5 GB 的缓存外，还有约 18 个检查点，每个约 450 MB。服务器默认最多保留 32 个检查点，每次换入换出都要写入和读取全部检查点。`llama-server` 的 `--ctx-checkpoints N` 可以限制这个数量，使文件更小、切换更快，但只有当下一个提示词与已缓存的提示词首次出现差异的位置恰好在检查点处或稍后时，检查点才有用。新的一部分或一次 swipe，差异出现在最后一条用户消息的开头（最新的检查点），而注释或重写可能改动前面好几部分之前的某一部分，所以检查点要保留得与故事回溯的范围一样多（看看钩子的 `prompt:` 行，它们会告诉你每个请求在哪里出现差异）。每条路由、每个用户、每一类工作各有一个文件，而且每个文件都是原地覆盖，所以文件夹只会保持在这个大小。
- **速度。** 请确认换入换出比重新读取提示词更快（钩子会记录每次保存和恢复的大小与耗时）。上面的示例在 NVMe 磁盘和 AMD Radeon AI PRO R9700 上：保存 11 GB 用了 6 秒，为 20,000 个 token 恢复 7.6 GB 用了 8 秒，一次切换约 14 秒；而重新读取同样长度的提示词，以每秒 440 个 token 计，约需 45 秒，并且预填充的耗时会随提示词变长而增加。没有检查点时，同样的文件约为 1 GB，一次切换用时 5 秒。
- **内存。** 槽位的检查点保存在服务器的 **系统内存** 中（而不是 GPU 的显存），最多 `--ctx-checkpoints` 个（默认 32 个，大型模型每个数百 MB），每次保存或恢复都要读取或写入全部检查点。`llama-server` 还会把它放弃的槽位的提示词保存在自己的内存缓存中（`--cache-ram`，默认 8 GiB）；钩子的文件起到同样的作用，所以在内存紧张的机器上可以把它设为 0。当机器开始使用交换空间时，保存和恢复会慢好几倍，因为检查点要先从交换空间读回来：请先查看 `free -h`，再去查磁盘。
- **限制。** 没有限制时，文件夹会随路由、用户和工作类别的数量增长。你可以在路由的 `slot_cache` 中设置 `max_files`（文件数量）和/或 `max_gib`（总大小）（或者在代理的环境变量中设置 `LLAMA_CACHE_MAX_FILES` 和 `LLAMA_CACHE_MAX_GIB`，对所有路由生效），这样每次保存之后，钩子都会删除 **该路由** 中 **最久未被使用** 的缓存：恢复一个缓存也算使用。它绝不会删除刚刚保存的缓存或即将恢复的缓存（所以轮流使用两个会话的路由，无论限制多少，至少会保留两个文件），而且它只处理该路由的文件，因此其他路由和文件夹中的其他文件是安全的。单个比 `max_gib` 还大的缓存会被保留（并在日志中给出警告）。删除需要知道文件夹位置：把 `save_path`（或 `LLAMA_SLOT_SAVE_PATH`）设为代理所看到的 `--slot-save-path` 文件夹；如果 `llama-server` 运行在容器中，那就是两个容器都挂载的卷。没有这个设置，就不会删除任何东西。被删除的缓存只意味着它的会话要重新读取一次提示词。这些限制是可选的：如果你不需要限制大小，宿主机上的 cron 任务同样可以胜任，例如 `find /srv/ai/slots -name '*.bin' -mtime +2 -delete`（正在使用的缓存，每当它的会话被换出时都会重新保存，所以它的存在时间会不断重新开始计算）。从外部删除文件对钩子没有影响；缺失的文件只算一次未命中。
- **更改路由的模型之后**，请删除文件夹中它的文件（文件名以该路由开头）：由其他权重保存的状态不适用于新模型。
- **每次切换都要花一次保存和一次恢复的时间。** 开启[自动注释](books/annotations.md)后，一个部分之后会跟着一次注释和一次重写，所以一个回合可能要切换三四次。在依赖它之前，请先测量一个回合的耗时。
- **代理重启** 会忘记槽位中是哪个会话；重启后的第一个请求会把它的文件恢复到槽位上，槽位中原有的内容会丢失。
- **路由器卸载了模型而钩子并不知道**（`models_max` 错误，或来自其他客户端）时，槽位是空的，而钩子仍然以为最近的会话在其中。同一会话的请求只会重新读取提示词；另一个会话的请求会先把空槽位保存到该会话的文件上，这样它的缓存也丢失了。两种情况都只多花一次预填充。
- **`llama-server` 不会记录普通的保存或恢复**（它记录追加或恢复的上下文检查点，以及错误）。它做了什么，可以在它的响应中看到，也可以在代理的日志（配合 `LITELLM_LOG=INFO`）中看到，钩子发出的每次调用都有一行，例如 `slot_cache: https://… restore <file> (openai/model): ok (21920 tokens, 2580 MB,
  3.1 s)`、`… save <file> …: ok (…)` 或 `… restore … miss (400)`；某个会话的第一个请求出现未命中是正常的（llama-server 会记录为 "Unable to restore slot, no available space in KV cache or invalid slot save file"）。真正的问题会以警告出现：证书与地址不匹配、API 密钥被拒绝、服务器没有响应。
- **提示词在哪里不同。** 对于一个会话中第一个请求之后的每个请求，日志中都有一行说明提示词与该会话上一个提示词相同的范围有多远，例如 `slot_cache: <route>_<session> prompt: 14 messages, the last
  one had 12: the first 11 are the same, message 12 (user) is the same for its first 2150 of 9031 characters`。服务器最多只能重用到那里为止的缓存（一条消息大约每个 token 对应三四个字符），所以当第二个请求几乎全部重新读取时，要看的就是这一行：它点出的那条消息，就是开头发生了变化的那条。这一行还会比较两个提示词的最后一条消息，其中包含会变化的内容（设定、部分、任务）：当故事多了一部分时，旧的最后一条消息已经不在原来的位置，两条最后消息共有的字符数，就是（比如）设定在两者中相同的范围。
- **如果什么都没发生**，请查看代理的日志（`docker logs litellm-proxy 2>&1 | grep slot_cache`）：钩子在工作时，每次调用都有一行记录；而 Marginalia 对一条没有 `slot_cache` 的路由发出的请求只会报告一次（`not used for <route>: no model_info.slot_cache`）。如果完全没有 `slot_cache` 行，说明钩子没有运行：容器里仍然是旧的文件或配置。挂载到容器中的单个文件（`./slot_cache.py:/app/slot_cache.py`），如果编辑器替换了该文件，就会一直显示容器创建时的那个版本；`docker compose up -d
  --force-recreate` 会载入新文件（普通重启不会）。`docker exec litellm-proxy grep -c save_idle_seconds
  /app/slot_cache.py` 对于过旧的文件会输出 0。
- **在 Docker 中**，代理和 `llama-server` 是两个容器，所以 `--slot-save-path` 的文件夹是两者都挂载的宿主机目录（代理需要在那里写入：它会删除旧文件，并更新被使用文件的时间），钩子文件放在 LiteLLM 配置旁边，`api_base` 是代理可以访问的地址；如果服务器使用 TLS，就要使用证书上的主机名：

  ```yaml
  # llama-server                              # litellm
  volumes:                                    volumes:
    - /srv/ai/slots:/slots                      - ./litellm_config.yml:/app/config.yml:ro
  command: >                                    - ./slot_cache.py:/app/slot_cache.py:ro
    ... -np 1 --models-max 1                    - /srv/ai/slots:/slots
    --slot-save-path /slots
  ```

  并在路由的 `slot_cache` 中设置 `save_path: /slots` 和 `models_max: 1`。
- 钩子使用 `CustomLogger.async_pre_call_deployment_hook`，LiteLLM 在选定部署之后、发送请求之前调用它（1.106.5 版本已用真实的路由器和一个模拟服务器检查过）；请对照你所运行的版本检查。通过重启单个服务器来在一个地址后切换模型的代理（llama-swap）不受支持：槽位调用会落到当前加载的任何模型上。以上内容都没有在真实的 `llama-server` 路由器上运行过；测试使用的是一个模拟服务器，用来检查钩子发出的调用。
<a id="freeing-the-gpu-for-another-model"></a>

## 为另一个模型腾出 GPU

装着语言模型的 GPU，没有多余空间再放下图像模型或语音模型。当 `llama-server` 处于 router 模式时，可以用第二个钩子按需卸载模型：[GPU 锁](administration/gpus.md)的某个步骤（即图像或语音服务器的锁，在启动该服务器之前）通过向代理发送请求来触发卸载，所用的密钥与其他请求相同：

```sh
curl http://litellm:4000/v1/chat/completions \
  -H "Authorization: Bearer $LITELLM_KEY" \
  -H "X-Llama-Unload: all" \
  -H "Content-Type: application/json" \
  -d '{"model": "qwen3-32b", "messages": [{"role": "user", "content": "unload"}]}'
```

带有 `X-Llama-Unload` 标头的请求由钩子自行应答（HTTP 200，文本为 `unloaded: <names>`），不会到达任何模型。钩子会列出 router 的模型（`GET /models`），卸载已加载的模型（`POST /models/unload`，附上模型名称），然后等待 router 报告内存中已没有任何模型（`loaded`、`loading` 和 `unloading` 记录内存情况），最长等待 `LLAMA_UNLOAD_WAIT_SECONDS`（120）。如果无法连接服务器、服务器返回错误，或等待结束后模型仍在，应答就是错误（HTTP 502），因此，若某个锁的第一个获取步骤就是这个请求，它就不会在 GPU 已满的情况下启动另一个模型。模型会自行回来：下一个普通请求会让 router 重新加载它，所以对于语言模型，插件的*之后*请求可以留空。请求体中的模型名称只需是某条路由接受的名称即可（对于路由 `openai/*`，名称以 `openai/` 开头，例如 `openai/unload`）；真正起作用的是标头。如果名称不被任何路由接受，应答会是 400，而且这发生在模型*已被卸载之后*，因为钩子在 LiteLLM 检查名称之前就已运行。卸载会发往每一个路由带有 `unload` 的服务器，而不是只针对某一个模型。

这个钩子是一个独立的脚本 `gpu_unload.py`，与 `slot_cache.py` 放在一起，并与它串联使用。两者相互独立：`gpu_unload.py` 不需要缓存钩子也能工作。两者串联时，`gpu_unload.py` 会在 LiteLLM 的回调中找到缓存钩子并调用它的 `release_server`，这会**先保存每个槽位的缓存，并清除对其内容的记录**，这样下一个请求就会把它所属会话的缓存恢复到重新加载的模型中。（如果没有这次调用，缓存钩子仍会以为会话还在槽位里，因而不会恢复任何内容：每次切换之后，整个提示词都得重新读取一遍。）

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

在 Docker 中，这个文件必须像 `slot_cache.py` 一样位于容器内：把 `- ./gpu_unload.py:/app/gpu_unload.py:ro` 添加到代理的 `volumes` 中，放在 `slot_cache.py` 那一行旁边。如果文件不在，启动时会显示 `ImportError: Could not import proxy_handler_instance from gpu_unload`（真正的原因，即 `FileNotFoundError` 或脚本本身的错误，就在日志中它上面几行）。

在 `litellm_config.yml` 中把两者串联起来，并用 `unload` 标记路由：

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

把它做成一个 [GPU 步骤](administration/gpus.md)，让它 `POST` 上面的地址，带上标头 `Authorization: Bearer <key>` 和 `X-Llama-Unload: all` 以及示例中的请求体（标头是加密存储的），并把它放在图像和语音服务器的锁的获取步骤中的第一个。

另一个模型的服务器可以通过同一个代理来控制。LiteLLM 会把某个路径转发到另一个地址（`general_settings: pass_through_endpoints`、`path`、`target` 和 `include_subpath: true`；代理的密钥会被检查，而客户端的 `Authorization` 标头**不会**被转发，所以目标服务要在 `headers` 中使用自己的密钥）。在语音或图像服务器旁边放一个负责停止和启动其容器的小服务，就是这样一个目标：[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control)（当其中的服务就绪时 `POST /<container>/start` 会应答，当它已退出时 `stop` 会应答；它的 README 里有 compose 示例，以及语音服务器的 LiteLLM 路由，`/v1/audio/speech`）。它还可以卸载 router 上**除了**指定模型之外的所有模型（`POST /llama/unload` 搭配 `{"keep": ["my-model"]}`），这样 Marginalia 和同一个 router 上的另一个程序就各自只保留自己的模型，彼此无需知道对方的存在；这个调用不会像钩子那样保存槽位缓存。

```yaml
general_settings:
  pass_through_endpoints:
    - path: "/gpu"
      target: "http://gpu-control:8000"
      include_subpath: true
      headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
```

已验证的情况：使用 LiteLLM 1.108.3，配合一个会报告 `loaded`、`unloading` 和 `unloaded` 的模拟 router（等待会一直扣住应答，直到状态变为 `unloaded`；服务器宕机时返回 502；两个钩子串联时，槽位在卸载之前被保存，并由下一个请求恢复；只有 `gpu_unload.py` 时不会调用其他任何东西；透传请求到达了目标，用自己的 `headers` 值替换了客户端发来的值，并拒绝了没有密钥的请求）。我们还在 LiteLLM 后面的真实 `llama-server` router 上运行过（一个 31B 模型）：请求在 1 到 2 秒后返回 `unloaded: <model>`，router 记录了 `stopping model instance` 和 `exited with status 0`（进程已消失，因此内存已释放），在什么都没加载时再发一次请求会立即返回 `unloaded: nothing`，而下一个普通请求用了大约一分钟，因为 router 要重新加载模型。如果你的 `GET /models` 对状态的命名不同，请修改脚本中的 `IN_MEMORY`。
