---
label: 推理提供方
order: 980
icon: server
---

# 推理提供方

推理提供方是与模型的一个连接：API 地址、API 密钥、模型及其限制。每本书使用一个提供方。提供方的数量不限，例如用一个大型云端模型写故事，再用一个小型本地模型做实验，并可随时为一本书在它们之间切换。

提供方属于你的账户。其他用户看不到它们，也看不到其中的 API 密钥。API 密钥以加密方式存储（参见[数据文件夹](administration/index.md#the-data-folder)）。

添加提供方需要 **Create own models** 权限，该权限由管理员授予（管理员始终拥有此权限，参见[权限](administration/permissions.md)）。没有该权限时，你只能使用管理员与你[共享](#shared-providers)的提供方，**Add Inference Provider** 按钮也不会显示。

![Inference Providers 标签页](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## 支持的 API

Marginalia 可以使用任何实现了 **OpenAI Chat Completions** 接口（`/v1/chat/completions`，支持流式传输）的 API。大多数服务和本地服务器都实现了该接口：

| 服务 | OpenAI URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM proxy | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

表中的端口是各服务器的默认端口；请使用你的服务器实际运行的端口。

!!!warning 端口 8080
Marginalia 的 Docker 版本同样使用端口 8080。如果你在同一台机器上运行 llama.cpp，请让它在另一个端口上启动（`llama-server --port 8081`）。
!!!

!!!
使用 [Docker 版本](getting-started/docker-server.md)时，`localhost` 指的是 Marginalia 容器。要访问同一台机器上的模型服务器，请使用 `http://host.docker.internal:<port>/v1`，参见[同一台机器上的模型](getting-started/docker-server.md#models-on-the-same-machine)。
!!!
<a id="adding-a-provider"></a>

## 添加提供商

打开 **Inference Providers** 标签页，点击 **Add Inference Provider**。已有的提供商用铅笔按钮编辑，用垃圾桶按钮删除。克隆按钮（两张纸的图标）会按你确认的名称（默认是原名称加 *(Copy)*）复制一个提供商：副本具有相同的地址、模型、**API key**（或扩展的设置）、推理设置、令牌上限和参数，因此要在同一服务上添加第二个模型，只需起个名字、点一下即可。副本不会被共享，也没有自己的限额或用量记录。你只能克隆自己的提供商（不能克隆管理员共享的提供商，因为你不应看到它的密钥），并且仅当你有权创建提供商时才能克隆。

在对话框顶部：

| 字段 | |
|---|---|
| **Name** | 你给提供商起的名称，在为书选择模型时显示。请把模型名写进去，例如 `OpenRouter - Claude Sonnet`。 |
| **Type** | API 的种类：**OpenAI Compatible**，或用于由[扩展](extensions/index.md)带来的提供商的 **Extension**（仅在加载了此类扩展时才提供该选项，例如 [Google Gemini](extensions/google-genai.md) 或 [Anthropic Claude](extensions/anthropic.md)）。提供商创建后，类型无法更改。 |
| **Provider** | 仅用于 **Extension** 类型：指明这是哪个扩展的提供商。它自身的设置会填入 *Per Type Settings* 标签页。 |

### Per Type Settings

![已加载模型列表的 Per Type Settings](../images/inference-provider.png)

这个标签页比对话框高，需要滚动。下方的字段：

![超时、重试、附加参数和 Test Connection](../images/inference-provider-2.png)

| 字段 | |
|---|---|
| **OpenAI URL (ends with /v1)** | API 的基础地址，参见[上面的表格](#supported-apis)。不要包含 `/chat/completions`。 |
| **Api Key** | 该服务的密钥。本地服务器通常不会检查它：将此字段留空即可，Marginalia 会发送占位值 `none`。 |
| **Model** | 要使用的模型。点击 **Refresh** 从 API 加载模型列表，或自行输入模型 ID（例如在 OpenRouter 上输入 `anthropic/claude-sonnet-4.5`）。 |
| **Timeout (seconds)** | 等待 API 回应的时长，以及它开始写作后等待后续文本的时长。默认值为 300。推理模型可能需要几分钟才给出第一段文字；如果请求在这么长时间内没有收到任何内容，就会失败并显示超时消息（模型的思考内容也算作文本，因此持续思考的模型不会被中断）。修改后的值从下一个请求起生效，正在工作的智能体发出的请求也是如此。 |
| **Retries** | 当 API 返回速率限制（429）或服务器错误（5xx），或者无法连接时，请求重复尝试的次数。两次尝试之间的等待时间会逐渐变长，并且会遵循 API 的 `Retry-After` 标头。默认值为 2，设为 0 则关闭重试。只有请求的开头阶段会重试，已经到达的文本绝不会被写两遍。 |
| **Tokenizer** | Marginalia 如何为该提供商计算文本的令牌数。**Automatic**（默认）会依次尝试服务器的分词器端点（OpenAI、llama.cpp、LiteLLM），使用第一个给出回应的端点；如果都没有回应，则使用本地估算。选择某一项则只使用那一项；选择 **LOCAL_TOKKIT** 则使用本地估算，它从不调用服务器（当计数会导致服务器加载另一个模型时很有用）。插件提供的分词器也会列在这里；它会获得地址、模型和文本，绝不会获得 API 密钥，而且只有在你选择它时才会如此。**Test tokenizer** 会用该提供商将要尝试的方式对一段示例文本计数，并显示每种方式的回应。创建提供商时，与地址匹配的插件分词器会被预先选中，直到你自己做出选择。 |
| **Send the thinking back** | 模型是否在下一个请求中收回它自己的思考内容，参见 [Send the thinking back](#send-the-thinking-back)。仅适用于 OpenAI 兼容的提供商：Anthropic 和 Google 的提供商会自行发送其 API 所需的内容。 |
| **Additional Parameters** | 一个 JSON 对象，为发往该提供商的每个请求附加额外字段，例如本地服务器可用 `{"top_k": 40, "min_p": 0.05}`，OpenRouter 可用 `{"provider": {"order": ["anthropic"]}}`。这里设置的字段优先于[协议](protocols.md)中的同一设置（例如 `temperature`），也优先于回复长度上限（`max_completion_tokens`）。必须是有效的 JSON 对象，或者留空。 |

编辑已有的提供商时，API 密钥不会再次显示。除非你点击 **Reset Api Key** 并输入新密钥，否则原密钥保持不变。

**Refresh** 使用表单中的 URL 和密钥向 API 请求模型列表（`/v1/models`）。如果失败并显示 *Failed to download model list*，请检查 URL（必须以 `/v1` 结尾）、密钥，以及服务器是否正在运行。有些服务不提供模型列表，这时请直接输入模型 ID。

**Test Connection** 在不保存的情况下检查表单中的值：它先向 API 请求模型列表，然后向所选的 **Model** 请求一个只有一个令牌的回答，且不重试。出现成功消息表示 URL、密钥和模型可以协同工作。失败时会指出原因（参见[错误消息](#error-messages)）。有些服务没有模型列表；这种情况下测试只需要那个单令牌回答。

### General Settings

![推理提供商的 General Settings](../images/inference-provider-general.png)

| 字段 | |
|---|---|
| **Max Context Size** | 必填。模型总共能接受的令牌数，提示词和回复合计。 |
| **Max Response Tokens** | 必填。模型可写出的最长回复。以 `max_completion_tokens` 的形式发送给 API，并且上下文中会为回复预留这么多空间。必须小于 *Max Context Size*。 |
| **Connections** | 同一时间可以有多少个发往该模型的请求在处理中：包括所有用户的、所有种类的全部请求（你的生成、旁支查询、翻译、批注、[智能体](agents.md#one-model-several-agents)、插件）。其余请求按到达顺序排队等待；需要等待的生成会显示 *Waiting for the model: N requests before this one*，点击 **Stop** 可将它移出队列。**1**（默认）适用于只有一个槽位（一块 GPU）的本地服务器；能同时回答多个请求的云端模型可以设得更大，这样旁支查询就能与生成同时运行。 |
| **GPU lock** | 仅当管理员设置了 [GPU](administration/gpus.md) 时出现：当显卡与其他模型或图像、语音服务器共用时，该模型所在 GPU 的锁。这样每个请求都会在 GPU 上排队等候（与排在它前面的请求一起计数）；如果 GPU 上装着别的东西，会先按锁中设定的步骤将其释放并加载本模型。留空：不加锁。 |
| **Multimodal (accepts images)** | 模型能理解图像，因此一个回合用到的[设定集条目的图像](lorebooks/lorebooks.md#editing-in-full-screen)会随其文本一起发送。默认关闭：仅对接受图像的模型开启，没有视觉能力的模型会拒绝请求，导致该回合失败。设定块中条目的图像会放在紧跟系统提示词之后的一条单独消息中（并附带模型的一个简短回答），其他图像则随你的提示词一起发送。 |
| **Image placement** | （配合 *Multimodal*）图像放在哪里。*In the system message*（仅 OpenAI 兼容）：设定块的图像放进系统消息本身，紧挨着设定文本；仅适用于在该位置接受图像的服务器和聊天模板，大多数并不接受，请求会失败。*Before the text of the user message*：每张图像放在其所属消息的文本之前，这是 Gemma 4 所要求的方式。*After the text of the user message*（默认）：放在文本之后。音频和文件始终跟在文本后面。 |
| **Function definitions** | 模型从哪里读取它可以调用的函数（用于[智能体](agents.md)、旁支查询以及提供函数的插件）。*In the system message*（默认）：仅作为请求的工具发送，由模型的聊天模板将其放入系统回合。*Before* / *After the text of the user message*：同时在最新一条用户消息的开头或末尾写出。工具总是会一并发送，服务器需要它们来识别调用。 |
| **Function call rule**, **Rule placement** | 添加到每个提供函数的请求中的一条规则，用于那些在回答里把调用写成文字而不实际调用、或者停止调用的模型。例如：*You act only through function calls. Never write a call as text in your reply; to use a function, call it.* 放置位置决定它放在哪里：系统消息，或最新一条用户消息的开头或末尾（默认）；放在用户消息中时，Gemma 4 的遵从效果要好得多。留空：不添加规则。 |
| **Merge subsequent roles** | 发送请求之前，相同角色的连续消息（user、user、user）会合并为一条消息，之间以一个空行分隔。当插件在你最新一条消息之前以用户消息形式插入一个内容块时（例如 Knowledge Tracker 或 State Tracker），请在使用 llama.cpp 服务器和带滑动窗口注意力的模型（Gemma）时启用它：这样该内容块就成为最新用户消息的开头，llama.cpp 会在那里保留一个提示词检查点，因此它之前的故事保持缓存，只需重新读取末尾部分。函数调用及其结果绝不会合并，两条都带图像的消息也不会合并。 |
| **Needs Jailbreak**, **Jailbreak Prompt** | 针对拒绝写某些内容的模型的额外提示词。勾选后，越狱提示词会放在整个提示词的最开头。 |
| **Enable Reasoning**, **Reasoning Effort** | 用于推理（“思考”）模型，参见[推理模型](#reasoning-models)。 |

Marginalia 会在上下文中为回复预留 **Max Response Tokens** 的空间，其余部分用提示词填充：模板、[设定集](lorebooks/index.md)条目和[摘要](books/summaries.md)都计算在内，故事中放不下的最早部分会被省略。如果上下文为 32 000 个令牌，回复最多 2 000 个令牌，那么提示词可用 30 000 个令牌。

**Max Context Size** 请参照服务的文档填写，并设得稍低一些：令牌计数并不总是精确的，超出实际上限的请求会失败。[协议](protocols.md)可以为某些书调低这两个上限，但不能调高。
<a id="error-messages"></a>

## 错误信息

当 API 拒绝请求时，Marginalia 不会显示内部错误，而是告诉你需要修正什么，并附上 API 本身返回的内容：

![向用户显示的提供方错误](../images/error-dialog.png)

| 提示信息 | 原因 |
|---|---|
| *The provider rejected the API key.* | **Api Key** 错误、已过期或未填写。 |
| *The API key is not allowed to use this model or endpoint.* | 密钥有效，但无权使用该模型。 |
| *The provider does not know the configured model.* | **Model** 填写错误；使用 **Refresh** 查看 API 认识的模型名称。 |
| *Nothing was found at the configured URL.* | **OpenAI URL** 错误；它通常以 `/v1` 结尾。 |
| *The prompt does not fit into the context of the model.* | **Max Context Size** 超过了模型实际能接受的大小。请调低它。 |
| *The provider is limiting requests.* | 触发了速率限制或配额已用尽，重试后仍然如此。 |
| *The provider failed to process the request.* | 服务出现问题（5xx），重试后仍然如此。 |
| *The provider did not answer in time.* | 调高 **Timeout (seconds)**，或检查服务器。 |
| *Cannot connect to the provider.* | 服务器未运行或 Marginalia 无法访问它，或者 URL 有拼写错误。 |
| *The provider rejected the request.* | 其他拒绝原因，常见的是 **Additional Parameters** 中有不受支持的字段，或模型不支持推理。 |

<a id="warning-before-sending"></a>

## 发送前的警告

Marginalia 填充上下文时，最多只填到 **Max Context Size** 减去 **Max Response Tokens**。如果最终生成的提示词仍然超出这个大小（例如某个扩展添加了文本，或 token 计数有偏差），发送请求之前会显示一条警告，列出估算的大小。请求照样会发出；API 可能会拒绝它，或截断提示词。

![提示词可能放不下的警告](../images/context-warning.png)

<a id="reasoning-models"></a>

## 推理模型

推理模型会先思考再回答。勾选 **Enable Reasoning** 后，Marginalia 会把所选的 **Reasoning Effort**（*None*、*Low*、*Medium* 或 *High*）作为 `reasoning_effort` 发送给 API。推理强度越高，通常文本构思得越周密，但响应更慢、费用更高。并非所有 API 都支持这个参数；如果启用推理后请求失败，请把它关掉。

当模型返回推理内容时（根据服务器不同，为 `reasoning_content` 或 `reasoning`），它会显示在生成部分的上方，位于 **View Reasoning** 之下。推理内容不属于故事，也不会发回给模型，除非你设置了 **Send the thinking back**（见下文）。

<a id="send-the-thinking-back"></a>

### 回传思考内容

**Send the thinking back**（位于 OpenAI 兼容提供方的 *Per Type Settings* 中）决定模型的思考内容是否在下一次请求中回传给它，作为它先前消息的 `reasoning_content`：

| 取值 | |
|---|---|
| **None**（默认） | 从不回传。适合大多数模型和服务器，也适合会拒绝未知字段的 API。 |
| **Between tool calls** | 仅在同一个回答的工具调用持续进行时回传：调用了工具的模型会连同结果一起拿回自己的思考内容。你发送的新消息则从不带旧思考内容的状态开始。这正是 Google 对 Gemma 4 的要求（*在函数调用之间不得移除思考内容*，但在轮次之间要移除）。 |
| **Always** | 在聊天保留了思考内容的情况下，先前带有思考内容的回答也一并回传（Arc Outline 的情节向导就是如此）。如果服务器的模板会自行丢弃旧思考内容（例如 Gemma 4 的模板），它会忽略这些内容。 |

此设置适用于工具循环（情节向导、使用工具的生成器）以及智能体：只要一个轮次的工具调用还在进行，智能体就能拿回之前各回合的思考内容（思考内容随控制台中的消息一起保留，而不是保存在存储的消息里）。服务器必须接受这个字段：llama.cpp 接受（它读取的是 `reasoning_content`，而不是 `reasoning`），经由 LiteLLM 时也一样；如果某个提供方会拒绝未知的消息字段，请求就会失败，这时请保持为 *None*。

![某个生成部分的推理内容](../images/reasoning-view.png)

推理内容计入响应长度：请给推理模型设置更大的 **Max Response Tokens**，否则在长时间推理之后，文本可能会被截断。

<a id="token-counting"></a>

## Token 计数

Marginalia 通过计算 token 数来决定提示词能容纳多少故事内容。它会尽可能向提供方查询，并按顺序尝试以下方法：

1. OpenAI 的 token 计数端点（`/v1/responses/input_tokens`），
2. llama.cpp 的 `/tokenize` 端点，
3. LiteLLM 的 `/tokenize` 端点，
4. LiteLLM 的 `/v1/messages/count_tokens` 端点（用于 Anthropic 模型），
5. 使用 OpenAI 分词器进行本地估算。

此后一直使用第一个可用的方法。本地估算对大多数模型来说相当接近，但并不精确，这也是应当让 **Max Context Size** 略低于实际上限的另一个原因。类型为 *Extension* 的提供方按照其扩展规定的方式计数；[Google Gemini](extensions/google-genai.md) 和 [Anthropic Claude](extensions/anthropic.md) 扩展会请提供方来计数。

<a id="prompt-cache"></a>

## 提示词缓存

Marginalia 为某一类工作（新的部分、批注、重写、摘要……）发出的每个请求都带有请求头 `X-Session-ID`，它是一个哈希值，对同一用户和同一类工作保持不变。保留提示词缓存的服务器或代理可以用它找到该类工作上一次请求的缓存。不认识它的服务器会直接忽略。参见[提示词缓存与会话 ID](prompt-cache.md)，其中有一个示例：将 llama.cpp 的一个槽位保存在磁盘上。

<a id="shared-providers"></a>

## 共享提供方

在有多个用户的安装环境中，管理员可以**共享**某个提供方：在该提供方的对话框中勾选 **Shared with all users**（只有管理员能看到这个复选框）。之后每个用户都能在自己书籍的 **Model** 列表和自己的 **Inference Providers** 标签页中找到它，其中 *Shared* 一栏标为 **Yes**。他们可以使用它，但无法打开它、查看其地址或 API 密钥、修改或删除它；只有所有者可以这样做。引用了共享提供方的书籍、备份和恢复，对所有能看到该提供方的人都照常工作。

![普通用户的 Inference Providers 标签页中的共享提供方](../images/provider-shared-user.png)

共享提供方意味着允许其他用户消耗所有者在该服务上的配额。若要禁止用户添加自己的提供方，让他们只能使用共享的提供方，请参见[用户与提供方](administration/users.md#users-and-providers)。
<a id="limits-of-shared-providers"></a>

## 共享提供商的限制

管理员可以限制每个用户能用共享提供商做什么。在 **Inference Providers** 标签页中，拥有某个共享提供商的管理员会在该提供商所在行看到 **Limits** 按钮（一个带锁的用户图标），点击后会打开一个列出已设置限制的表格。**Add limit** 用于新建限制：选择用户和限制类型。

![共享提供商的限制](../images/provider-limits.png)

| 限制类型 | 含义 |
|---|---|
| Unlimited | 不限制（与没有设置限制相同）。 |
| Token limit | 用户在每个周期内最多可使用指定数量的 token。 |
| Not available | 用户无法使用该提供商；任何需要向它发送请求的操作都会失败。 |

**token limit** 有一个 **reset**（重置周期：每天、每周（从周一起）或每月；按服务器所在时区的日历周期计算），以及三项限额，每项都可以留空表示不限：**发送**的 token、**生成**的 token，以及两者合计（**in total**）。无论哪一项先达到上限，用户都会被停止使用，直到下次重置。如果三项都设置了，发送限额与生成限额之和不得低于合计限额（否则合计限额永远无法达到），不然对话框会拒绝保存。例如，合计 100,000、发送 100,000、生成 20,000 是可以的；而合计 100,000、发送 20,000、生成 10,000 则不行。

![添加限制](../images/provider-limit-edit.png)

重置并不是由定时器触发的：当用户在新周期内第一次使用该提供商（或查看自己的限制）时，已用 token 才从零开始计算。请求的大小在发送前就已知道，因此如果某个请求的提示词会使用户超出 **发送** 或 **in total** 限额，该请求会被拒绝（提示词的大小由 Marginalia 自己估算，可能与服务端的计数略有出入）。**生成**的 token 数量无法事先知道：它们在请求结束时才计入，所以用户只有在达到限额之后才会被停止，最后一次回复可能超出限额。表格中没有设置限制的用户不受限制。

如果想避免生成的 token 超出限额，请勾选 **Hard limit**（只有设置了生成 token 限额时才可用）。每个请求会按它允许的最大回复长度预留额度（即提供商的 **Max Response Size**，或协议中更小的那个值）；启用硬性限制后，如果预留的额度超过了生成限额的剩余部分，请求就会被拒绝。因此，如果硬性限制低于提供商的回复长度，所有请求都会被拒绝；表格和用户的信息窗口会在这类限制旁显示 *hard*。硬性限制只涵盖生成的 token，**in total** 限额仍可能被最后一次回复超出。

每个用户都能在自己的标签页中看到共享提供商，但这些行是只读的。共享提供商的 **info** 按钮（带 *i* 的圆圈）会显示用户自己的限制：本周期已用量、各项限额以及重置时间。当达到某项限额时，故事编辑器、摘要和扩展会显示错误，而不会发送请求。

![用户看到的限制，以及本周期的已用量](../images/provider-limit-info.png)

<a id="usage"></a>

## 用量

**Inference Providers** 标签页会按提供商显示你使用它所消耗的 **Tokens sent**（发送的 token，即提示词，“prefill”）和 **Tokens generated**（生成的 token，即回复，包括推理内容），数值是你所有书籍、摘要和扩展的累计。共享提供商会为每个用户分别计数，因此你只能看到自己的那部分。

管理员在该标签页上还有一个 **Usage per user** 按钮，点击后会打开一个表格，列出每个用户在每个提供商上的用量（发送的 token、生成的 token、请求次数以及最后一次请求的时间）。

![各用户的用量](../images/provider-usage.png)

这些数字以服务端报告的为准。如果服务不报告用量（或你中途停止了请求），则改用[Token 计数](#token-counting)中介绍的本地估算，因此这些数字只是近似值。在收到任何文本之前就失败的请求不计入。除非管理员在某个共享提供商上为你设置了[限制](#limits-of-shared-providers)，否则这些计数仅供参考。

!!!
Marginalia 会要求服务报告 token 数量（`stream_options`，附带 `include_usage`）。如果要为某个提供商更改这一行为，请在它的 **Additional Parameters** 中填入你自己的 `stream_options`，例如 `{"stream_options": {"include_usage": false}}`：它会替换 Marginalia 发送的内容，并改用本地估算。
!!!

<a id="using-a-provider-in-a-book"></a>

## 在书中使用提供商

每本书的模型在其 **About** 标签页的 **Model** 字段中设置。如果想让所有新书都使用某个提供商，请在 **Settings** 标签页中将它选为 **Default Model**。更改某本书的提供商后，从下一个生成的部分起生效；之前写好的部分保持原样。

<a id="troubleshooting"></a>

## 故障排除

| 问题 | 检查事项 |
|---|---|
| *Failed to download model list* | URL 以 `/v1` 结尾、API 密钥、服务器正在运行且 Marginalia 能够访问。如果服务没有模型列表，请手动输入模型 ID。 |
| *The provider did not answer in time.* | 调高提供商的 **Timeout (seconds)**；推理模型可能需要几分钟。 |
| *The provider is limiting requests.* | 稍等片刻，或调高 **Retries**。 |
| *Book is missing model.* | 这本书没有设置提供商。请在 **About → Model** 中选择一个。 |
| *Contextual limit not sufficient.* | 即使不包含任何故事内容，提示词也无法放进上下文减去回复 token 后的空间。请调高 **Max Context Size**（或协议的 **Max Context Tokens**）、调低 **Max Response Tokens**，或缩短模板和 lorebook 条目。 |
| 文本中途停止 | **Max Response Tokens**（或协议的 **Max Reply Tokens**）过低，推理模型尤其容易出现这种情况。 |
| 开启推理后 API 报错 | 该 API 不支持 `reasoning_effort`。请关闭 **Enable Reasoning**。 |
