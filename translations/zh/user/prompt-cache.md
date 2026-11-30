---
label: 提示词缓存与会话 ID
order: 975
icon: database
---

# 提示词缓存与会话 ID

模型服务器会保留刚刚读过的提示词（即*提示词缓存*），这样下一个以相同文本开头的请求就不必重新读取这部分内容。对于一个长篇故事来说，这意味着等几秒钟和等几分钟的区别。缓存能帮上多少忙，取决于新提示词的开头与旧提示词有多少相同之处（参见[缓存为何可能不起作用](#why-a-cache-may-not-help)）。Marginalia 还可以告诉服务器**一个请求属于哪种工作**，这样服务器或它前面的代理就能为每种工作分别保留缓存。

<a id="what-is-sent"></a>

## 发送的内容

Marginalia 为某一种工作发出的每个请求都带有以下 HTTP 请求头：

```
X-Session-ID: 3f9a0c1d5b7e4a2c8d6f1e0b9a7c5d3e
```

同一用户做同一种工作时，无论涉及哪本书，该值都相同；不同用户之间、不同种类之间，该值则不同：

| 种类 | 请求 |
|---|---|
| generation | 新的段落、*Regenerate* 和 *Swipe*：它们的提示词共享故事内容，因此共享同一个值。 |
| impersonate | *Impersonate*。 |
| annotate | *Annotate with AI* 和自动批注；两阶段模式中的第二个模型有自己单独的值。 |
| redraft | *Redraft* 以及自动批注中的重写。 |
| summary | 摘要。 |
| agent | [智能体](agents.md)的请求；每次运行都有自己的值，因为它会逐步积累自己的对话。 |
| help | 帮助助手。 |
| plugins | 每个插件都有自己的值：*Reviewer*、*Side Query*（其标签页标题另有一个值）、*Lore Generator*、*Arc Outline*、*Converter* 和 *Manga Generator*。 |

不属于任何种类的请求（列出模型、测试连接、计算 token 数）不发送此请求头。

该值是用户与种类的带密钥哈希（密钥来自[数据文件夹](administration/index.md#the-data-folder)中的 `secret.key`）。它既不会泄露用户身份，也不会泄露书籍信息，任何人都无法推断出它属于谁，而且同一用户在另一套安装中会得到不同的值。每个用户的每个种类只有一个值，而不是每本书一个，因此服务器需要保留的缓存数量绝不会超过这个范围。

所有提供商都会发送它：OpenAI 兼容的提供商，以及 [Anthropic Claude](extensions/anthropic.md) 和 [Google Gemini](extensions/google-genai.md) 提供商。不使用该请求头的服务器会忽略它。没有可以将其关闭的设置。

<a id="why-a-cache-may-not-help"></a>

## 缓存为何可能不起作用

服务器只会复用缓存中新提示词与旧提示词**从第一个 token 起**完全相同的部分；一旦出现第一处差异，复用就到此为止，其后的所有内容都要重新读取，不管其中有多少并未改变。请看请求开始时打印的 `llama-server` 这一行：

```
selected slot by LCP similarity, sim_best = 0.163, f_keep = 0.151
```

`f_keep` 是新请求保留的已缓存提示词所占的比例。接近 1 表示缓存得到了利用；而这里只有 15 %，说明提示词在很靠前的位置就与缓存中的不同了，无论缓存是从磁盘恢复的，还是一直留在槽位中。

带有**滑动窗口**的模型（例如 Gemma）和混合模型无法丢弃缓存的末尾部分后从中间接着往下处理。就 `llama.cpp` 的源代码来看，只有当新提示词恰好是缓存提示词的延伸，或者在两者出现差异的位置处或之前存在**上下文检查点**时，`llama-server` 才能从缓存的提示词继续处理。它只在用户消息的开头（彼此间隔至少 8192 个 token）以及提示词末尾之前不远处创建检查点，并将它们保存在槽位文件中（INFO 级别的日志行 `appended N context checkpoint(s)` 和 `restored N context checkpoint(s)` 会告诉你它何时这样做）。如果没有可用的检查点，无论 `f_keep` 显示什么，它都会重新读取整个提示词，而且只在 trace 级别报告这一点（`-lv 4`：`forcing full prompt re-processing due to lack of cache data`）。正因如此，生成、批注和重写时的故事内容是以一串消息的形式发送的，每个段落都作为模型对某条用户消息的回答：最后一条用户消息会被设置检查点，而下一个请求正是从这里开始出现差异，新的段落只是在末尾追加消息。从日志中识别冷启动预填充：这里第一条 `prompt processing, n_tokens = 4096` 行大约在 7 秒后出现；如果复用了某个前缀，它在一两秒后就会出现。

[提示词](books/prompts.md#how-the-prompt-is-put-together)以**系统消息**开头，故事内容排在其后，因此系统消息中的内容必须在各次请求之间保持不变。在默认的主模板中，系统消息依次包含设定块、摘要和作者的笔记（批注）。只要其中任何一项在两次请求之间发生变化——这很常见（新文本激活了其他设定条目、添加了摘要、添加或解决了笔记）——缓存就只在变化处之前有效，其后的整个故事都要重新读取。当故事放不下时，最早的段落会首先从提示词中移出，这使得故事的起点每一轮都向后移动一个段落。以下做法会有帮助：

- 将随段落不同而变化的条目的插入模式设为 **Before User Prompt**（[顺序与插入](lorebooks/entries.md#order-and-insertion)）：它们会放到提示词末尾、故事之后，不会干扰缓存。始终成立的内容则保留在设定块中。
- 将你不使用的块从主模板中去掉（例如，如果你不把笔记提供给模型，就去掉作者的笔记），使系统消息保持不变。
- 在段落菜单中打开 **Compare Prompt**，查看缓存在哪里终止：它会将该段落的提示词与某个较早段落的提示词进行比较（默认是最近的一个；下拉框会列出它之前的段落以及它的各个 swipe），并标出第一条不同的消息。参见 [Compare Prompt](#compare-prompt)。

### Compare Prompt

段落菜单中的 **Compare Prompt**（桌面端和手机端均有）回答的问题是*这个段落为什么没有用上缓存？*它列出两个提示词的消息（先是系统消息，然后每个段落各有一条用户消息和一条模型回答，最后是本轮的用户消息），并为每条消息标注状态：相同、已更改、已添加或已删除。第一条不同的消息会高亮显示，其后的消息标记为 *Read again*，因为服务器会重新读取第一处差异之后的所有内容。表格上方显示：

- 第一处差异的位置（消息和字符），以及从开头起有多少提示词内容是相同的（以字符数表示，并给出大致的 token 数）；
- 对差异的解读：**系统消息**不同（两次请求之间越狱提示、模板、设定、摘要或笔记发生了变化：这是最常见的原因）、**故事中间**的某个段落不同（它被编辑过、重新生成过，或被摘要替换了）、**故事的起点移动了**（最早的段落被省略或被摘要了），或者差异仅在于**较早提示词的最后一条消息**，即那一轮的用户消息，而故事内容中不会重复它。最后这种情况已经是下一个段落或一次 swipe 所能复用的最大限度；如果服务器仍然没有使用缓存，那么原因不在提示词（请检查槽位、模型和会话 ID）。

选中一条消息会并排显示两段文本，从第一处差异之前一点的位置开始。比较的只是消息：模型、请求中的工具和服务器槽位不属于所存储的提示词。该段落需要有已存储的提示词（由作者手动输入的段落，以及在开始保留提示词之前生成的段落，都没有存储的提示词）。

下面这些请求种类关系到你在它们之间切换时哪些内容得以保留；而其中有多少能被用上，则由提示词决定。
<a id="using-it-one-slot-on-disk-with-llamacpp"></a>

## 用法：用 llama.cpp 在磁盘上保存单个槽位

当服务器放不下太多缓存时，这个功能就对你有用。本地的 `llama-server` 如果内存足够容纳多个槽位，就可以为每类工作各保留一份缓存，不需要别的东西。如果内存只够**一个**槽位，那么每执行另一类工作，故事的缓存就会被丢掉：给某一部分做批注、之后的重写以及下一次生成，每次都要重新读取各自的提示词。

解决办法是把每一类工作的缓存都保存在磁盘上，当该类请求到来时，再换入唯一的槽位。`llama-server` 可以把槽位保存到文件并恢复；它前面的代理能从请求头知道请求属于哪一类。下面的示例是一个用于 [LiteLLM](https://docs.litellm.ai/) 的钩子。

**要求：** `llama-server` 需为 2026-10-08 或之后的版本（llama.cpp PR #26004，*preserve context checkpoints across slot save/restore*）。旧版本会写入和恢复槽位的内存，却不包括它的[上下文检查点](#why-a-cache-may-not-help)，因此带滑动窗口的模型（例如 Gemma）或混合型模型在每次恢复后都要重新读取整个提示词，无论其中有多少内容没有变化。用 `llama-server --version` 查看构建版本；使用浮动标签（`full`、`server`……）的容器镜像，在你拉取之前是不会更新的。

启动 `llama-server` 时设置一个槽位，并指定一个存放文件的文件夹：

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
arrived behind it could wait there indefinitely. Without /slots the calls are sent at once.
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
        """Whether the slot is processing a request. False when the server does not tell."""
        try:
            response = await self.client.get(f"{self.base_url}/slots", headers=self.headers, timeout=15,
                                             params={"model": self.model} if self.model else None)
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

然后在 LiteLLM 的 `config.yaml` 中启用它：添加回调，并在指向 `llama-server` 的路由的 `model_info` 中加入 `slot_cache`。一条通配符条目就够了，不需要在 LiteLLM 中逐一列出模型（服务器知道有哪些模型，客户端会指明它要哪一个）：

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

钩子不需要单独配置地址：它使用请求所走路由的 `api_base` 和 `api_key`（槽位接口位于服务器根路径，所以末尾的 `/v1` 会被去掉）。只有带 `slot_cache` 的路由会被处理；对其他任何模型的请求（比如云端模型）即使带有该请求头，也会原样通过。多台服务器可以并行工作，各有自己的槽位。使用通配符时，路由就是客户端所请求的模型，因此文件按模型分别保存（`qwen3-32b`）；如果某些模型需要不同的设置，仍然可以在通配符旁边按名称单独列出它们。LiteLLM 会把模型名称中 `/` 之前的部分当作提供商，因此对于包含它的名称（`org/model`，例如路由器预设中的名称），请使用路由 `model_name: "openai/*"`，并在 Marginalia 中把模型填成 `openai/org/model`：钩子会去掉 `openai/`，文件和槽位调用使用服务器所知道的名称。这些路由及其 `model_info` 来自 `model_list`：不带它启动的代理（只有 `litellm --model ...`）两者都没有，钩子在那里什么也不会做。用上面那条通配符条目即可替代这种启动方式。

**路由器模式下的 `llama-server`**（一个地址后面有多个模型，按需加载）可以使用：每个模型都是一个独立实例，有自己的槽位，因此钩子按服务器、模型和槽位分别记录状态，并在槽位调用的请求体中指明模型（使用客户端所用的名称，去掉 LiteLLM 的 `openai/`；对于名称并非模型名的路由，可用设置项 `model` 指定另一个名称）。它需要 2026 年 2 月或之后的 llama.cpp，这样的版本会把 `/slots` 转发给实例（在此之前它回应 `400 Invalid action`）。

当路由器只能同时容纳部分模型时（`--models-max`，默认为 4），请求另一个模型会让它卸载最久未使用的模型，该模型的槽位连同其中的缓存也随之消失。钩子遵循同样的顺序（把 `slot_cache` 中的 `models_max` 或 `LLAMA_MODELS_MAX` 设为与 `--models-max` 相同的数值；0 表示不限制），并在让路由器卸载模型的那个请求**之前**保存该槽位。为此，代理必须是路由器唯一的客户端：经其他途径到达路由器的请求，代理是看不到的。保存操作绝不会加载路由器已经卸载的模型。
它的行为是：会话的缓存在**槽位需要让给别的内容时**（另一类请求、另一个模型，或路由器卸载该模型）才写入磁盘，而不是每次请求之后：每次生成后都写入 3 GB 只会拖慢服务器。因此文件要在第一次切换之后才会出现，例如依次执行生成、批注、生成：批注会先保存生成的缓存。如果在 `slot_cache` 中设置了 `save_idle_seconds`（或设置了 `LLAMA_SAVE_IDLE_SECONDS`），当这么长时间没有请求时缓存也会写入磁盘，这样你停止工作后不久，文件夹里就有它了；任何请求都会让等待重新计时，而已经在磁盘上的缓存在下次切换时不会重复写入。钩子只在槽位空闲时发送保存、恢复或清除操作（它会查询 `GET /slots`、`is_processing`；如果没有该端点，就立即发送）：当有请求正在运行时，`llama-server` 会把这类调用挂起，而且每当一个请求结束只放行一个挂起的调用，因此如果另一个客户端的请求排在它后面到达，它可能会永远卡在那里。保存写盘期间，服务器不做任何其他事情。

具体细节：当请求来自与槽位中不同的会话时，钩子会以原会话的名称保存槽位，恢复新会话的文件（如果还没有文件，就清空槽位），然后放行请求。文件**按路由分别保存**（`model_name`）：保存的状态只适用于写出它的模型，因此文件以路由和会话命名，两个路由永远不会共用同一个文件，即使它们使用同一台服务器和同一个文件夹。之后服务器只需读取与恢复出的提示词不同的部分。无法恢复缓存、文件丢失或服务器无响应，都只意味着提示词要重新读取一遍；请求本身绝不会因为钩子而失败。

需要了解的事项：

- **大小。** 一个文件包含槽位的内存**及其上下文检查点**，因此大小等于两者之和：对于长篇故事和大模型，会有几百兆字节到几吉字节。一个实测例子：一个 31 B 模型，提示词为 18,000 个 token，生成的文件大小为 1.3 到 11 GB，最大的那个包含约 18 个检查点（每个约 450 MB），另有约 1.5 GB 的缓存。服务器默认最多保留 32 个检查点，每次换入换出都要写入和读取全部检查点。
  `llama-server` 的 `--ctx-checkpoints N` 可以限制这个数量，使文件更小、切换更快，但只有当下一个提示词与缓存的提示词首次出现差异的位置正好在某个检查点处或紧随其后时，该检查点才有用。新的部分或 swipe 的差异出现在最后一条用户消息的开头（最新的检查点），而批注或重写可能改动往前好几个部分的内容，所以应保留足够多的检查点，覆盖故事需要回溯的范围（查看钩子的 `prompt:` 日志行，它们会指出每个请求从哪里开始不同）。每个路由、用户和类别只有一个文件，且每次都原地覆盖，因此文件夹的大小也就仅限于此。
- **速度。** 确认换入换出确实比重新读取提示词快（钩子会记录每次保存和恢复的大小与耗时）。上面的例子在 NVMe 磁盘和 AMD Radeon AI PRO R9700 上的结果是：保存 11 GB 用时 6 s，恢复 20,000 个 token 对应的 7.6 GB 用时 8 s，一次换入换出约 14 s；而以每秒 440 个 token 重新读取这么长的提示词约需 45 s，并且预填充耗时会随提示词增长。不带检查点时，同样的文件约为 1 GB，一次换入换出用时 5 s。
- **内存。** 槽位的检查点保存在服务器的**系统内存**中（而不是 GPU 的显存中），最多 `--ctx-checkpoints` 个（默认 32 个，对大模型而言每个几百兆字节），保存或恢复时会读取或写入全部检查点。`llama-server` 还会把被它放弃的槽位的提示词保留在自己的内存缓存中（`--cache-ram`，默认 8 GiB）；钩子的文件起着同样的作用，因此在内存紧张的机器上可以把它设为 0。当机器开始使用交换分区时，保存和恢复会慢好几倍，因为必须先把检查点从交换分区读回来：在怀疑磁盘之前，先查看 `free -h`。
- **限制。** 如果不设限制，文件夹会随路由、用户和类别的数量增长。在路由的 `slot_cache` 中设置 `max_files`（文件数量）和/或 `max_gib`（文件总大小）（或者在代理的环境变量中设置 `LLAMA_CACHE_MAX_FILES` 和 `LLAMA_CACHE_MAX_GIB`，对所有路由生效），钩子会在每次保存后删除**该路由**中最久没有**使用**过的缓存：恢复缓存也算使用。它绝不会删除刚保存的缓存，也不会删除即将恢复的缓存（因此轮流使用两个会话的路由，无论限制是多少，都至少保留两个文件）；而且它只处理该路由的文件，所以文件夹中其他路由的文件和其他文件都是安全的。单个缓存如果大于 `max_gib`，仍会保留（日志中会有一条警告）。
  删除操作需要能访问该文件夹：把 `save_path`（或 `LLAMA_SLOT_SAVE_PATH`）设为代理所看到的 `--slot-save-path` 文件夹路径；如果在容器中使用 `llama-server`，它应是两个容器都挂载的卷。不设置它就不会删除任何东西。缓存被删除只意味着对应会话要重新读取一次提示词。这些限制是可选的：如果不需要限制总大小，在宿主机上用一个 cron 任务也可以，例如 `find /srv/ai/slots -name '*.bin' -mtime +2 -delete`
  （正在使用的缓存每当其会话被换出时都会重新保存，因此它的文件时间会不断重新计算）。从外部删除文件对钩子无害；缺失的文件只算一次未命中。
- **更换某个路由的模型之后**，请删除文件夹中属于它的文件（文件名以路由开头）：用其他权重保存的状态不适用于新模型。
- **每次切换都要付出一次保存和一次恢复的代价。** 开启[自动批注](books/annotations.md)后，一个部分之后会接着一次批注和一次重写，因此一轮可能换入换出三四次。在依赖它之前，先实测一轮的耗时。
- **代理重启**后会忘记槽位中是哪个会话；重启后的第一个请求会把自己的文件恢复到槽位上，槽位原来的内容就丢失了。
- **在钩子不知情的情况下被路由器卸载的模型**（`models_max` 设置错误，或有其他客户端），其槽位是空的，而钩子仍以为上一个会话还在里面。同一会话的请求只是重新读取它的提示词；另一个会话的请求则会先把空槽位保存到那个会话的文件上，因此它的缓存也丢失了。两种情况的代价都只是一次预填充。
- **`llama-server` 不会为普通的保存或恢复记录日志**（它只记录追加或恢复的上下文检查点以及错误）。它做了什么写在它的响应里，代理的日志（开启 `LITELLM_LOG=INFO` 时）中也有记录，钩子的每次调用都有一行，例如 `slot_cache: https://… restore <file> (openai/model): ok (21920 tokens, 2580 MB,
  3.1 s)`、`… save <file> …: ok (…)` 或 `… restore … miss (400)`；会话第一个请求出现未命中是正常的（llama-server 会记录为 "Unable to restore slot, no available space in KV cache or invalid slot save file"）。真正的问题会以警告形式出现：与地址不匹配的证书、被拒绝的 api key、无响应的服务器。
- **提示词从哪里开始不同。** 对于一个会话中第一个请求之后的每个请求，日志中都有一行说明它与该会话上一个提示词相同到什么位置，例如 `slot_cache: <route>_<session> prompt: 14 messages, the last
  one had 12: the first 11 are the same, message 12 (user) is the same for its first 2150 of 9031 characters`。服务器最多只能复用到这里为止的缓存（一条消息中大约三到四个字符对应一个 token），所以当第二个请求几乎把所有内容重新读了一遍时，就该看这一行：它指出的那条消息就是开头发生变化的那条。这一行还会比较两个提示词的最后一条消息，其中包含会变化的内容（设定集内容、部分、任务）：当故事增加了一个部分时，原来的最后一条消息已经不在同一位置，而两条最后消息共有的字符数则表明例如设定集内容在两者中相同到什么程度。
- **如果什么都没发生**，请查看代理的日志（`docker logs litellm-proxy 2>&1 | grep slot_cache`）：钩子正常工作时，每次调用都有一行记录；Marginalia 发往不带 `slot_cache` 的路由的请求会报告一次（`not used for <route>: no model_info.slot_cache`）。如果完全没有 `slot_cache` 行，说明钩子没有运行：容器里仍是旧的文件或配置。挂载到容器中的单个文件（`./slot_cache.py:/app/slot_cache.py`），如果被编辑器替换过，容器中看到的仍是创建容器时的版本；`docker compose up -d
  --force-recreate` 会载入新版本（单纯重启不会）。对于过旧的文件，`docker exec litellm-proxy grep -c save_idle_seconds
  /app/slot_cache.py` 会输出 0。
- **在 Docker 中**，代理和 `llama-server` 是两个容器，因此 `--slot-save-path` 的文件夹应是宿主机上两者都挂载的目录（代理需要写入权限：它要删除旧文件，并刷新已使用文件的时间），钩子文件放在 LiteLLM 配置旁边，`api_base` 应是代理能够访问的地址；当服务器使用 TLS 时，要用证书上的主机名：

  ```yaml
  # llama-server                              # litellm
  volumes:                                    volumes:
    - /srv/ai/slots:/slots                      - ./litellm_config.yml:/app/config.yml:ro
  command: >                                    - ./slot_cache.py:/app/slot_cache.py:ro
    ... -np 1 --models-max 1                    - /srv/ai/slots:/slots
    --slot-save-path /slots
  ```

  并在路由的 `slot_cache` 中设置 `save_path: /slots` 和 `models_max: 1`。
- 钩子使用 `CustomLogger.async_pre_call_deployment_hook`，LiteLLM 在选定部署之后、发送请求之前调用它（已用真实的路由器和一个替身服务器在 1.106.5 版本上验证过）；请对照你实际运行的版本进行检查。通过重启单个服务器在同一地址后切换模型的代理（llama-swap）不受支持：槽位调用会发给当时恰好加载着的任意模型。以上内容均未在真实的 `llama-server` 路由器上运行过；测试使用的是一个替身，用来检查钩子发出的调用。
<a id="freeing-the-gpu-for-another-model"></a>

## 为另一个模型腾出 GPU

放着语言模型的 GPU 上，没有空间再并排放一个图像模型或语音模型。当 `llama-server` 处于路由模式时，第二个钩子可以按请求卸载模型：[GPU 锁](administration/gpus.md)（图像或语音服务器的锁，在启动该服务器之前）中的一个步骤，向代理发出一个请求来要求卸载，使用的密钥与它做其他事情时所用的相同：

```sh
curl http://litellm:4000/v1/chat/completions \
  -H "Authorization: Bearer $LITELLM_KEY" \
  -H "X-Llama-Unload: all" \
  -H "Content-Type: application/json" \
  -d '{"model": "qwen3-32b", "messages": [{"role": "user", "content": "unload"}]}'
```

带有 `X-Llama-Unload` 标头的请求由钩子自己应答（HTTP 200，文本为 `unloaded: <names>`），永远不会到达模型。钩子会列出路由器的模型（`GET /models`），卸载其中已加载的模型（`POST /models/unload`，附带名称），然后一直等到路由器报告内存中已经没有任何模型（`loaded`、`loading` 和 `unloading` 这几种状态表示占用着内存），最多等待 `LLAMA_UNLOAD_WAIT_SECONDS`（120）。如果服务器无法访问、返回错误，或者等待结束后模型仍然在，应答就是一个错误（HTTP 502），因此以此请求作为第一个获取步骤的锁，不会在已经占满的 GPU 上启动另一个模型。模型会自行回来：下一个普通请求会让路由器加载它，所以对语言模型来说，插件的 *after* 请求可以留空。请求体中的模型名称只需是某条路由接受的名称即可（对于路由 `openai/*`，它以 `openai/` 开头，例如 `openai/unload`）；起作用的是标头。如果名称不被任何路由接受，则会在模型卸载*之后*返回 400，因为钩子在 LiteLLM 检查名称之前就运行了。卸载会发送给其路由带有 `unload` 的每一台服务器，而不是针对单个模型。

这个钩子是一个独立的脚本 `gpu_unload.py`，放在 `slot_cache.py` 旁边，并与它串联。两者相互独立：`gpu_unload.py` 没有缓存钩子也能工作。当两者串联时，`gpu_unload.py` 会在 LiteLLM 的回调中找到缓存钩子，并调用它的 `release_server`，后者会**先保存每个槽位的缓存，并忘掉槽位里原有的内容**，这样下一个请求就会把它所属会话的缓存恢复到重新加载的模型中。（如果没有这次调用，缓存钩子仍会以为会话还在槽位里，于是什么也不恢复：每次切换之后，整个提示词都要重新读取一遍。）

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

在 Docker 中，这个文件必须像 `slot_cache.py` 一样放进容器里：在代理的 `volumes` 中添加 `- ./gpu_unload.py:/app/gpu_unload.py:ro`，紧挨着 `slot_cache.py` 的那一行。如果文件不在，启动时会显示 `ImportError: Could not import proxy_handler_instance from gpu_unload`（真正的原因，即 `FileNotFoundError` 或脚本本身的错误，在日志中往上几行）。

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

把它做成一个 [GPU 步骤](administration/gpus.md)，让它用 `Authorization: Bearer <key>` 和 `X-Llama-Unload: all` 标头以及示例中的请求体，对上面的地址执行 `POST`（标头会加密存储），并把它放在图像服务器和语音服务器的锁的获取步骤中的第一个。

另一个模型的服务器也可以通过同一个代理来控制。LiteLLM 可以把某个路径转发到另一个地址（`general_settings: pass_through_endpoints`、`path`、`target` 和 `include_subpath: true`；代理的密钥会被检查，而客户端的 `Authorization` 标头**不会**被转发，所以目标在 `headers` 中有自己的密钥）。一个放在语音或图像服务器旁边、负责停止和启动其容器的小型服务，就是这样一个目标：[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control)（`POST /<container>/start` 在其中的服务就绪时应答，`stop` 在它退出后应答；它的 README 里有 compose 示例以及语音服务器的 LiteLLM 路由 `/v1/audio/speech`）。它还可以卸载路由器中**除**指定模型**之外**的模型（`POST /llama/unload` 配合 `{"keep": ["my-model"]}`），这样 Marginalia 和使用同一路由器的另一个程序就能各自只保留自己的模型，而无需知道对方的存在；该调用不会像钩子那样保存槽位缓存。

```yaml
general_settings:
  pass_through_endpoints:
    - path: "/gpu"
      target: "http://gpu-control:8000"
      include_subpath: true
      headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
```

已经验证的内容：使用 LiteLLM 1.108.3 和一个会报告 `loaded`、`unloading` 和 `unloaded` 的替身路由器（等待机制会一直扣住应答，直到状态变为 `unloaded`；服务器宕机时返回 502；两个钩子串联时，槽位在卸载前被保存，并由下一个请求恢复；只有 `gpu_unload.py` 时不会调用任何其他东西；透传到达了目标，用自己的 `headers` 值替换了客户端发送的值，并拒绝了没有密钥的请求）。它还在 LiteLLM 后面的一个真实的 `llama-server` 路由器上运行过（一个 31B 模型）：请求在 1 到 2 秒后返回 `unloaded: <model>`，路由器记录了 `stopping model instance` 和 `exited with status 0`（进程已经结束，所以内存已释放），在没有任何模型加载时发出的第二个请求立即返回 `unloaded: nothing`，而下一个普通请求花了大约一分钟，因为路由器要重新加载模型。如果你的 `GET /models` 对状态的命名不同，请修改脚本中的 `IN_MEMORY`。
