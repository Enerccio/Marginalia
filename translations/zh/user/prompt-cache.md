---
label: 提示词缓存与会话 ID
order: 975
icon: database
---

# 提示词缓存与会话 ID

模型服务器会保留刚刚读过的提示词（即*提示词缓存*），这样，下一个以相同文字开头的请求就不必重新读一遍。对于长篇故事来说，这就是等几秒钟和等几分钟的区别。只有当新提示词的开头与旧提示词一致时，缓存才能发挥作用，一致到哪里，就能用到哪里（参见[缓存为何可能不起作用](#why-a-cache-may-not-help)）。Marginalia 还可以告诉服务器**一个请求属于哪一类工作**，这样服务器或它前面的代理就可以为每一类工作分别保留缓存。

<a id="what-is-sent"></a>

## 发送的内容

Marginalia 为某一类工作发出的每个请求，都带有以下 HTTP 请求头

```
X-Session-ID: 3f9a0c1d5b7e4a2c8d6f1e0b9a7c5d3e
```

同一用户做同一类工作时，无论针对哪本书，这个值都相同；不同用户之间、不同类别之间，这个值则不同：

| 类别 | 请求 |
|---|---|
| 生成 | 新段落、*Regenerate* 和 *Swipe*：它们的提示词共用同一个故事，所以也共用同一个值。 |
| 代入扮演 | *Impersonate*。 |
| 批注 | *Annotate with AI* 和自动批注；两阶段模式中的第二个模型有自己单独的值。 |
| 改稿 | *Redraft* 以及自动批注中的改稿。 |
| 摘要 | 摘要。 |
| 智能体 | [智能体](agents.md)的请求；每次运行都有自己单独的值，因为它会逐步积累自己的对话。 |
| 帮助 | 帮助助手。 |
| 插件 | 每个插件都有自己的值：*Reviewer*、*Side Query*（它的标签页标题另有一个值）、*Lore Generator*、*Arc Outline*、*Converter* 和 *Manga Generator*（脚本、标签和翻译各有一个）。 |

不属于任何类别的请求（列出模型、测试连接、统计 token 数）不发送这个请求头。

这个值是对用户和类别做的带密钥哈希（密钥来自[数据文件夹](administration/index.md#the-data-folder)中的 `secret.key`）。它既不会透露用户，也不会透露书籍，没有人能推算出它属于谁；换一个安装实例，同一用户得到的值也会不同。每个用户的每个类别只有一个值，而不是每本书一个，所以服务器需要保留的缓存数量不会超出这个范围。

所有提供方都会发送它：包括兼容 OpenAI 的提供方，以及 [Anthropic Claude](extensions/anthropic.md) 和 [Google Gemini](extensions/google-genai.md) 提供方。不使用这个请求头的服务器会直接忽略它。没有关闭它的设置项。

<a id="why-a-cache-may-not-help"></a>

## 缓存为何可能不起作用

服务器只能复用缓存中这样一部分：新提示词**从第一个 token 起**就与旧提示词相同的部分。一旦出现第一处差异，复用就到此为止，其后的所有内容都要重新读取，哪怕其中大部分根本没变。请看请求开始时打印的 `llama-server` 这一行：

```
selected slot by LCP similarity, sim_best = 0.163, f_keep = 0.151
```

`f_keep` 表示新请求保留了缓存提示词中多大的比例。接近 1 说明缓存得到了利用；而这里只有 15 %，说明提示词很早就与缓存的内容出现了差异，无论缓存是从磁盘恢复的，还是一直留在槽位（slot）里。

使用**滑动窗口**的模型（例如 Gemma）以及混合模型，无法丢掉缓存的末尾部分、再从中间接着往下处理。就 `llama.cpp` 的源代码来看，只有当新提示词是在缓存提示词的基础上原样延长，或者在两者出现差异的位置或之前存在一个**上下文检查点**时，`llama-server` 才能从缓存的提示词继续。它只在用户消息的开头（彼此至少间隔 8192 个 token）和提示词末尾之前不远处创建检查点，并把它们保存在槽位文件中（INFO 级别的 `appended N context checkpoint(s)` 和 `restored N context checkpoint(s)` 日志行会告诉你它何时这样做）。如果没有可用的检查点，无论 `f_keep` 显示多少，它都会把整个提示词重新读一遍，而且只在 trace 级别报告这件事（`-lv 4`：`forcing full prompt re-processing due to lack of cache data`）。正因如此，生成、批注和改稿时，故事是以一连串消息的形式发送的，每个段落都作为模型对某条用户消息的回答：最后一条用户消息处会建立检查点，而下一个请求正是从这里开始出现差异，新增的段落也只是在末尾追加消息。如何从日志中看出是冷启动预填充：在这里，第一条 `prompt processing, n_tokens = 4096` 日志行大约在 7 秒后出现；如果复用了前缀，一两秒后就会出现。

[提示词](books/prompts.md#how-the-prompt-is-put-together)以**系统消息**开头，故事排在它之后，所以系统消息里的内容必须在各次请求之间保持不变。在默认的主模板中，系统消息依次包含设定（lore）区块、摘要和作者笔记（批注）。只要其中任何一项在两次请求之间发生变化（这很常见：新的文字激活了其他设定条目、增加了一条摘要、添加或解决了一条笔记），缓存就只在变化处之前有效，其后的整个故事都要重新读取。当故事长到放不下时，最早的段落会最先从提示词中移出，这样每一轮故事的起点都会向后移动一个段落。以下做法会有帮助：

- 把随段落不断变化的条目的插入模式设为 **Before User Prompt**（[顺序与插入](lorebooks/entries.md#order-and-insertion)）：它们会放到提示词的末尾、故事之后，不会打乱缓存。始终成立的内容则保留在设定区块中。
- 把用不到的区块从主模板中去掉（例如，如果你不向模型提供笔记，就去掉作者笔记），让系统消息保持不变。
- 在段落的菜单中打开 **Compare Prompt**，查看缓存到哪里为止：它会把该段落的提示词与某个较早段落的提示词进行比较（默认是最近的那个；下拉框会列出它之前的段落以及它的各个 swipe），并标出第一条不同的消息。参见 [Compare Prompt](#compare-prompt)。

### Compare Prompt

段落菜单（桌面端和手机端）中的 **Compare Prompt** 回答的是这个问题：*为什么这个段落没有用上缓存？* 它列出两份提示词中的消息（先是系统消息，然后每个段落各有一条用户消息和一条模型回答，最后是本轮的用户消息），并为每条消息标明状态：相同、已更改、新增或已删除。第一条不同的消息会高亮显示，其后的消息则标记为 *Read again*，因为服务器会把第一处差异之后的所有内容重新读一遍。表格上方显示：

- 第一处差异的位置（第几条消息、第几个字符），以及从开头起有多少提示词是相同的（以字符计，并给出大约的 token 数）；
- 对差异的解读：**系统消息**不同（越狱提示词、模板、设定、摘要或笔记在两次请求之间发生了变化：这是最常见的原因）；**故事中间**的某个段落不同（它被编辑过、重新生成过，或被摘要替换了）；**故事的起点移动了**（最早的段落被省略或做成了摘要）；或者差异仅在于**较早提示词的最后一条消息**，也就是那一轮的用户消息，故事中并不会重复它。最后这种情况下，下一个段落或 swipe 能复用的内容已经达到上限；如果服务器仍然没有使用缓存，那么原因不在提示词上（请检查槽位、模型和会话 ID）。

选中一条消息，会从第一处差异稍前的位置开始，并排显示两段文字。比较的只有消息本身：模型、请求中的工具和服务器槽位并不属于所存储的提示词。该段落需要有已存储的提示词（作者手动输入的段落，以及在开始保存提示词之前生成的段落都没有）。

下面这些请求类别，关系到你在它们之间切换时哪些缓存会被保留；至于其中能用上多少，则由提示词决定。
<a id="using-it-one-slot-on-disk-with-llamacpp"></a>

## 用法：在 llama.cpp 上用磁盘配合单个槽位

如果服务器没有足够内存存放缓存，这个值就是为你准备的。内存足够开多个槽位的本地 `llama-server` 可以为每种工作各保留一份缓存，无需任何额外操作。如果内存只够**一个**槽位，其他任何一种工作都会把故事的缓存冲掉：给段落做批注、之后的重写、再到下一次生成，每次都要重新读取自己的提示词。

解决办法是把每种工作的缓存都存到磁盘上，当某种工作的请求到来时，再把它换入那唯一的槽位。`llama-server` 可以把槽位保存为文件并恢复；放在它前面的代理则能从请求头得知请求属于哪一种。下面的示例是一个用于 [LiteLLM](https://docs.litellm.ai/) 的钩子。

**要求：** `llama-server` 的版本为 2026-10-08 或更新（llama.cpp PR #26004，*preserve context checkpoints across slot save/restore*）。更旧的版本会写入和恢复槽位的内存，但不包括它的[上下文检查点](#why-a-cache-may-not-help)，因此使用滑动窗口的模型（例如 Gemma）或混合模型在每次恢复后都会重新读取整个提示词，无论其中有多少内容没有变化。用 `llama-server --version` 检查构建版本；使用浮动标签的容器镜像（`full`、`server`……）在你拉取之前是不会更新的。

启动 `llama-server` 时只开一个槽位，并指定一个存放文件的文件夹：

```sh
llama-server -m model.gguf -c 65536 -np 1 --slot-save-path /var/cache/llama-slots
```

将以下内容保存为 `slot_cache.py`，放在 LiteLLM 配置文件旁边：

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

然后在 LiteLLM 的 `config.yaml` 中启用它：添加回调，并在通往 `llama-server` 的路由的 `model_info` 中加入 `slot_cache`。一条通配符条目就够了，不需要在 LiteLLM 里列出任何模型（服务器知道有哪些模型，客户端会指明自己要哪一个）：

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

钩子不需要单独的地址：它使用请求所走路由的 `api_base` 和 `api_key`（槽位接口位于服务器根路径，所以末尾的 `/v1` 会被去掉）。只有带 `slot_cache` 的路由会被处理；请求其他任何模型（例如云端模型）时，即使带有该请求头，也会原样通过。多台服务器可以并行工作，各自拥有自己的槽位。使用通配符时，路由就是客户端所请求的模型，因此文件按模型分别保存（`qwen3-32b`）；如果某些模型需要不同的设置，仍然可以在旁边按名称单独列出。LiteLLM 会把模型名中 `/` 之前的部分当作提供商，所以对于包含它的名称（`org/model`，例如路由器预设中的名称），请使用路由 `model_name: "openai/*"`，并在 Marginalia 中把模型填为 `openai/org/model`：钩子会去掉 `openai/`，文件和槽位调用使用服务器所认识的名称。路由及其 `model_info` 来自 `model_list`：不带它启动的代理（只用 `litellm --model ...`）两者都没有，钩子在那种情况下什么也不做。这时就用那一条通配符条目来替代。

**路由器模式下的 `llama-server`**（一个地址后面有许多模型，按需加载）也能正常工作：每个模型都是一个独立实例，有自己的槽位，因此钩子按服务器、模型和槽位分别记录状态，并在槽位调用的请求体中指明模型（即客户端使用的名称，不带 LiteLLM 的 `openai/`；如果路由名称并不是模型名，可以用设置项 `model` 指定另一个名称）。这需要 2026 年 2 月或之后的 llama.cpp，它会把 `/slots` 转发给对应实例（在那之前它返回 `400 Invalid action`）。

当路由器只能同时容纳部分模型时（`--models-max`，默认为 4），请求另一个模型会让它卸载最久未使用的模型，该模型的槽位连同其中的缓存也就没有了。钩子遵循同样的顺序（在 `slot_cache` 中设置 `models_max`，或设置 `LLAMA_MODELS_MAX`，使其与 `--models-max` 的数值相同；0 表示不限制），并在那个会导致路由器卸载模型的请求**之前**保存该槽位。为此，代理必须是路由器的唯一客户端：通过其他途径到达路由器的请求，钩子是看不到的。保存操作绝不会加载已被路由器卸载的模型。
它的行为是：某个会话的缓存只在**槽位需要让给别的会话时**（另一种工作的请求、另一个模型，或路由器要卸载该模型）才写入磁盘，而不是在每次请求之后：每次生成后都写入 3 GB，只会拖慢服务器。所以文件会在第一次切换之后才出现，例如依次执行生成、批注、生成：批注会先把生成的缓存保存下来。如果在 `slot_cache` 中设置了 `save_idle_seconds`（或设置了 `LLAMA_SAVE_IDLE_SECONDS`），当超过这么长时间没有请求时，缓存也会被写入，这样你停下工作后不久，文件夹里就有它了；新请求会让等待重新计时，已经在磁盘上的缓存在下次切换时不会再写一遍。钩子只在槽位空闲时发送保存、恢复或清除指令（它会查询 `GET /slots`、`is_processing`；如果没有这个端点，则立即发送）：当有请求在运行时，`llama-server` 会把这类调用挂起，而且每当一个请求结束时只放行一个挂起的调用，因此排在它后面的其他客户端请求可能会永远等下去。保存正在写入时，服务器不会做任何其他事情。

具体过程：当到来的请求所属会话与槽位中的会话不同时，钩子会以槽位中原会话的名称保存槽位，恢复新会话的文件（如果还没有文件，则清空槽位），然后让请求继续。文件**按路由**分别保存（即 `model_name`）：保存下来的状态只适用于写出它的模型，所以文件以路由和会话命名，两条路由永远不会共用同一个文件，即使它们使用同一台服务器和同一个文件夹。之后服务器只需读取与恢复出的提示词不同的部分。缓存无法恢复、文件已不存在或服务器没有响应，都只意味着提示词要重新读取；请求本身绝不会因为钩子而失败。

注意事项：

- **大小。** 一个文件包含槽位的内存**以及它的上下文检查点**，所以大小是两者之和：对于长篇故事和大模型，从几百兆字节到数吉字节不等。一个实测例子：一个 31 B 模型、18,000 个 token 的提示词，生成的文件为 1.3 到 11 GB，其中最大的除约 1.5 GB 缓存外，还有约 18 个检查点，每个约 450 MB。服务器默认最多保留 32 个检查点，每次换入换出都要全部写入和读取。`llama-server` 的 `--ctx-checkpoints N` 可以限制数量，使文件更小、切换更快，但只有当下一个提示词与缓存提示词的第一处差异位于某个检查点处或紧随其后时，该检查点才有用。新段落或一次 swipe 的差异出现在最后一条用户消息的开头（最新的检查点），而批注或重写可能改动往前好几个段落之处，所以要保留足够多的检查点，覆盖故事需要回溯的范围（查看钩子的 `prompt:` 行，它们会指出每个请求从哪里开始不同）。每个路由、用户和工作种类各对应一个文件，且都原地覆盖，因此文件夹的大小也就仅此而已。
- **速度。** 要确认换入换出确实比重新读取提示词快（钩子会记录每次保存和恢复的大小与耗时）。上面的例子在配备 AMD Radeon AI PRO R9700 和 NVMe 硬盘的机器上：保存 11 GB 用了 6 秒，恢复 20,000 个 token 对应的 7.6 GB 用了 8 秒，一次切换约 14 秒；而以每秒 440 个 token 的速度重新读取这样长度的提示词约需 45 秒，并且预填充时间随提示词增长。不带检查点时，同样的文件约为 1 GB，切换耗时 5 秒。
- **内存。** 槽位的检查点保存在服务器的**系统内存**中（而不是 GPU 显存），最多 `--ctx-checkpoints` 个（默认 32 个，大模型每个几百兆字节），保存或恢复时要全部读出或写入。`llama-server` 还会把它让出的槽位的提示词保存在自己的内存缓存中（`--cache-ram`，默认 8 GiB）；钩子的文件起着同样的作用，所以内存紧张的机器上可以把它设为 0。一旦机器开始使用交换空间，保存和恢复会慢上好几倍，因为检查点得先从交换空间读回来：在怀疑磁盘之前，先看看 `free -h`。
- **上限。** 不设上限时，文件夹会随路由、用户和工作种类的数量而增长。在某条路由的 `slot_cache` 中设置 `max_files`（文件数量）和/或 `max_gib`（总大小），或者在代理的环境变量中设置 `LLAMA_CACHE_MAX_FILES` 和 `LLAMA_CACHE_MAX_GIB` 以作用于所有路由，钩子就会在每次保存后删除**该路由**中**最久未使用**的缓存：恢复一个缓存也算使用它。它绝不会删除刚保存的缓存或即将恢复的缓存（因此轮流使用两个会话的路由，无论上限是多少都至少保留两个文件），而且只处理本路由的文件，所以其他路由以及文件夹中的其他文件都是安全的。单个缓存即使超过 `max_gib` 也会保留（日志中会有警告）。删除操作需要能访问文件夹：把 `save_path`（或 `LLAMA_SLOT_SAVE_PATH`）设为代理所看到的 `--slot-save-path` 文件夹路径；如果在容器中运行 `llama-server`，那就是两个容器都挂载的卷。不设置它就什么也不会删除。缓存被删除只意味着对应会话要重新读取一次提示词。这些上限是可选的：如果不需要限制总大小，在宿主机上用 cron 任务也同样可行，例如 `find /srv/ai/slots -name '*.bin' -mtime +2 -delete`（正在使用的缓存每当其会话被换出时都会重新保存，所以它的“年龄”会不断重新计算）。从外部删除文件对钩子无害；缺失的文件只算一次未命中。
- **更换某条路由的模型后**，删除文件夹中属于它的文件（文件名以路由名开头）：用其他权重保存的状态与新模型不匹配。
- **每次切换都要付出一次保存和一次恢复的代价。** 开启[自动批注](books/annotations.md)时，每个段落之后会跟着一次批注和一次重写，因此一个回合可能切换三到四次。在依赖这套方案之前，先实测一个回合。
- **重启代理**后，它会忘记槽位中是哪个会话；重启后的第一个请求会用自己的文件覆盖槽位，槽位里原有的内容就丢失了。
- **路由器在钩子不知情的情况下卸载了模型**（`models_max` 设置错误，或有其他客户端）时，槽位是空的，而钩子仍以为上一个会话还在其中。同一会话的请求只会重新读取提示词；另一个会话的请求则会先把空槽位保存到前一个会话的文件上，使它的缓存也丢失。两种情况的代价都只是一次预填充。
- **`llama-server` 不会记录普通的保存或恢复**（它记录追加或恢复的上下文检查点，以及错误）。它做了什么写在它的响应里，代理的日志（配合 `LITELLM_LOG=INFO`）中也有，钩子的每次调用都占一行，例如 `slot_cache: https://… restore <file> (openai/model): ok (21920 tokens, 2580 MB,
  3.1 s)`、`… save <file> …: ok (…)` 或 `… restore … miss (400)`；会话第一个请求的未命中是正常的（llama-server 会记录为 "Unable to restore slot, no available space in KV cache or invalid slot save file"）。真正的问题会以警告形式出现：证书与地址不匹配、API 密钥被拒绝、服务器没有响应。
- **提示词从哪里开始不同。** 对于一个会话中第一个请求之后的每个请求，日志里都有一行说明提示词与该会话上一个提示词相同到哪里，例如 `slot_cache: <route>_<session> prompt: 14 messages, the last
  one had 12: the first 11 are the same, message 12 (user) is the same for its first 2150 of 9031 characters`。服务器只能复用到那个位置为止的缓存（一条消息大约每个 token 对应三到四个字符），所以当第二个请求几乎把所有内容又读了一遍时，就该看这一行：它指出的那条消息，就是开头发生变化的消息。这一行还会比较两个提示词的最后一条消息，其中包含会变化的内容（设定、段落、任务）：当故事增加了一个段落时，旧的最后一条消息已不在原来的位置，而两条最后消息共有的字符数，就说明了例如设定在两者中相同到什么程度。
- **如果什么都没发生**，查看代理的日志（`docker logs litellm-proxy 2>&1 | grep slot_cache`）：钩子正常工作时，每次调用都有一行，而 Marginalia 对不带 `slot_cache` 的路由发出的请求会报告一次（`not used for <route>: no model_info.slot_cache`）。如果一行 `slot_cache` 都没有，说明钩子没有运行：容器里仍是旧的文件或配置。单独挂载进容器的文件（`./slot_cache.py:/app/slot_cache.py`），如果编辑器是用替换的方式保存它，容器看到的仍是创建容器时的版本；`docker compose up -d
  --force-recreate` 才能读到新版本（单纯重启不行）。对于过旧的文件，`docker exec litellm-proxy grep -c save_idle_seconds
  /app/slot_cache.py` 会输出 0。
- **在 Docker 中**，代理和 `llama-server` 是两个容器，因此 `--slot-save-path` 的文件夹应是宿主机上一个由两者共同挂载的目录（代理需要对它有写权限：它要删除旧文件，并刷新已使用文件的时间），钩子文件放在 LiteLLM 配置旁边，`api_base` 则是代理能够访问到的地址；如果服务器使用 TLS，要用证书上的主机名：

  ```yaml
  # llama-server                              # litellm
  volumes:                                    volumes:
    - /srv/ai/slots:/slots                      - ./litellm_config.yml:/app/config.yml:ro
  command: >                                    - ./slot_cache.py:/app/slot_cache.py:ro
    ... -np 1 --models-max 1                    - /srv/ai/slots:/slots
    --slot-save-path /slots
  ```

  并在路由的 `slot_cache` 中设置 `save_path: /slots` 和 `models_max: 1`。
- 钩子使用 `CustomLogger.async_pre_call_deployment_hook`，LiteLLM 在选定部署之后、发送请求之前调用它（已用真实的路由器和一个替身服务器验证过 1.106.5 版本）；请对照你实际运行的版本进行检查。不支持通过重启单一服务器、在一个地址后面切换模型的代理（llama-swap）：槽位调用会打到当前恰好加载的那个模型上。以上内容均未在真实的 `llama-server` 路由器上运行过；测试使用的是一个替身，用来检查钩子发出的调用。
<a id="freeing-the-gpu-for-another-model"></a>

## 为其他模型腾出 GPU

一块装着语言模型的 GPU，没有余地再同时放下图像模型或语音模型。当 `llama-server` 处于路由模式时，可以用第二个钩子按需卸载模型：[GPU 锁](administration/gpus.md)中的某个步骤（图像或语音服务器的锁，在启动该服务器之前）向代理发送一个请求即可触发，使用的密钥与它做其他事情时所用的相同：

```sh
curl http://litellm:4000/v1/chat/completions \
  -H "Authorization: Bearer $LITELLM_KEY" \
  -H "X-Llama-Unload: all" \
  -H "Content-Type: application/json" \
  -d '{"model": "qwen3-32b", "messages": [{"role": "user", "content": "unload"}]}'
```

带有 `X-Llama-Unload` 请求头的请求由钩子自行应答（HTTP 200，文本为 `unloaded: <names>`），永远不会到达模型。钩子会列出路由器中的模型（`GET /models`），卸载已加载的模型（`POST /models/unload` 加上模型名称），然后等待路由器报告内存中已经没有任何模型（`loaded`、`loading` 和 `unloading` 这几种状态会占用内存），最长等待 `LLAMA_UNLOAD_WAIT_SECONDS`（120）。如果无法连接服务器、服务器返回错误，或者等待结束后模型仍然存在，应答就是一个错误（HTTP 502），因此，以这个请求作为第一个获取步骤的锁，不会在已满的 GPU 上启动另一个模型。模型会自行回来：下一个普通请求会让路由器重新加载它，所以对语言模型来说，插件的 *after* 请求可以留空。请求体中的模型名称只需是某条路由能接受的名称即可（对于路由 `openai/*`，它以 `openai/` 开头，例如 `openai/unload`）；真正起作用的是请求头。如果没有任何路由接受该名称，则会在模型卸载*之后*返回 400，因为钩子在 LiteLLM 查看名称之前就运行了。卸载操作针对的是所有路由带有 `unload` 的服务器，而不是某一个模型。

这个钩子是一个独立的脚本 `gpu_unload.py`，与 `slot_cache.py` 放在一起并与之串联。两者互不依赖：没有缓存钩子，`gpu_unload.py` 也能工作。当两者串联时，`gpu_unload.py` 会在 LiteLLM 的回调中找到缓存钩子，并调用它的 `release_server`，后者**会先保存每个插槽的缓存，并忘记其中原有的内容**，这样下一个请求就会把其会话的缓存恢复到重新加载的模型中。（如果没有这次调用，缓存钩子仍会以为会话还在插槽里，从而什么都不恢复：每次切换之后，整个提示词都要重新读取一遍。）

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

在 Docker 中，这个文件必须像 `slot_cache.py` 一样出现在容器内：在代理的 `volumes` 中，紧挨着 `slot_cache.py` 那一行添加 `- ./gpu_unload.py:/app/gpu_unload.py:ro`。如果文件不存在，启动时会显示 `ImportError: Could not import proxy_handler_instance from gpu_unload`（真正的原因，即 `FileNotFoundError` 或脚本本身的错误，在日志中往上几行处）。

在 `litellm_config.yml` 中串联这两个钩子，并用 `unload` 标记路由：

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

把它做成一个 [GPU 步骤](administration/gpus.md)，让它携带请求头 `Authorization: Bearer <key>` 和 `X-Llama-Unload: all` 以及示例中的请求体，向上面的地址发送 `POST` 请求（请求头会加密存储），并将它放在图像和语音服务器的锁的获取步骤中的第一位。

另一个模型的服务器也可以通过同一个代理来控制。LiteLLM 会把某个路径转发到另一个地址（`general_settings: pass_through_endpoints`、`path`、`target` 和 `include_subpath: true`；代理的密钥会被检查，而客户端的 `Authorization` 请求头**不会**被传递下去，因此目标端在 `headers` 中有它自己的密钥）。在语音或图像服务器旁边运行一个能停止和启动其容器的小服务，就是这样一个目标：[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control)（当其中的服务就绪时 `POST /<container>/start` 才应答，当容器已退出时 `stop` 才应答；它的 README 中有针对语音服务器 `/v1/audio/speech` 的 compose 示例和 LiteLLM 路由）。它还可以卸载路由器中**除**指定模型**以外**的所有模型（带 `{"keep": ["my-model"]}` 的 `POST /llama/unload`），这样 Marginalia 和同一路由器上的另一个程序就能各自只保留自己的模型，而无需知道对方的存在；这个调用不会像钩子那样保存插槽缓存。

```yaml
general_settings:
  pass_through_endpoints:
    - path: "/gpu"
      target: "http://gpu-control:8000"
      include_subpath: true
      headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
```

已经验证过的内容：使用 LiteLLM 1.108.3 和一个会报告 `loaded`、`unloading` 和 `unloaded` 的模拟路由器（等待机制一直扣住应答，直到状态变为 `unloaded`；服务器宕机时返回 502；两个钩子串联时，插槽在卸载前被保存，并由下一个请求恢复；只使用 `gpu_unload.py` 时没有调用其他任何东西；透传请求到达了目标，用它自己的 `headers` 值替换了客户端发送的值，并拒绝了不带密钥的请求）。此外还在 LiteLLM 后面接一个真实的 `llama-server` 路由器运行过（一个 31B 模型）：请求在 1 到 2 秒后返回 `unloaded: <model>`，路由器记录了 `stopping model instance` 和 `exited with status 0`（进程已经消失，因此内存已释放）；在没有任何模型加载时发出的第二个请求立即返回 `unloaded: nothing`；而下一个普通请求耗时约一分钟，因为路由器重新加载了模型。如果你的 `GET /models` 对状态的命名不同，请修改脚本中的 `IN_MEMORY`。
