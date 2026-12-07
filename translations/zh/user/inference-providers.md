---
label: 推理提供方
order: 980
icon: server
---

# 推理提供方

推理提供方是与模型的连接：包括 API 地址、API 密钥、模型及其限制。每本书使用一个提供方。你可以根据需要添加任意多个提供方，例如用一个大型云端模型来写故事，用一个小型本地模型做实验，并且随时可以为某本书切换提供方。

提供方归属于你的账户。其他用户看不到它们，也看不到其中的 API 密钥。API 密钥以加密方式存储（见[数据文件夹](administration/index.md#the-data-folder)）。

添加提供方需要 **Create own models** 权限，该权限由管理员授予（管理员始终拥有此权限，见[权限](administration/permissions.md)）。没有此权限时，你只能使用管理员[共享](#shared-providers)给你的提供方；**Add Inference Provider** 按钮不会显示。

![Inference Providers 标签页](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## 支持的 API

Marginalia 可与任何实现了 **OpenAI Chat Completions** 接口（`/v1/chat/completions`，支持流式传输）的 API 配合使用。大多数服务和本地服务器都支持：

| 服务 | OpenAI URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM 代理 | `http://localhost:4000/v1` |
| llama.cpp（`llama-server`） | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

表中的端口是各服务器的默认端口；请使用你的服务器实际运行的端口。

!!!warning 端口 8080
Marginalia 的 Docker 版本同样使用端口 8080。如果你在同一台机器上运行 llama.cpp，请让它在另一个端口上启动（`llama-server --port 8081`）。
!!!

!!!
在 [Docker 版本](getting-started/docker-server.md)中，`localhost` 指的是 Marginalia 容器本身。要连接同一台机器上的模型服务器，请使用 `http://host.docker.internal:<port>/v1`，见[同一台机器上的模型](getting-started/docker-server.md#models-on-the-same-machine)。
!!!
<a id="adding-a-provider"></a>

## 添加提供方

打开 **Inference Providers** 选项卡，点击 **Add Inference Provider**。已有的提供方可以用铅笔按钮编辑，用垃圾桶按钮删除。克隆按钮（两张纸的图标）会复制一个提供方，名称由您确认（默认是原名称加上 *(Copy)*）：副本的地址、模型、**API key**（或扩展的设置）、推理设置、token 限制和参数都与原件相同，因此要在同一服务上添加第二个模型，只需起个名字、点一下即可。副本不会被共享，也不带自己的限额或用量记录。您只能克隆自己的提供方（不能克隆管理员共享的提供方，因为您不应看到它的密钥），并且只有在您有权创建提供方时才能克隆。

对话框顶部的字段：

| 字段 | |
|---|---|
| **Name** | 您给提供方起的名称，在为书籍选择模型时显示。建议带上模型名，例如 `OpenRouter - Claude Sonnet`。 |
| **Type** | API 的种类：**OpenAI Compatible**，或者 **Extension**，即由某个[扩展](extensions/index.md)带来的提供方（只有在加载了这类扩展时才会出现此选项，例如 [Google Gemini](extensions/google-genai.md) 或 [Anthropic Claude](extensions/anthropic.md)）。提供方创建之后，类型无法更改。 |
| **Provider** | 仅用于 **Extension** 类型：指定这是哪个扩展的提供方。该扩展自己的设置会显示在 *Per Type Settings* 选项卡中。 |

### Per Type Settings

![已加载模型列表的 Per Type Settings](../images/inference-provider.png)

这个选项卡比对话框高，需要滚动查看。下半部分的字段：

![超时、重试、附加参数和 Test Connection](../images/inference-provider-2.png)

| 字段 | |
|---|---|
| **OpenAI URL (ends with /v1)** | API 的基础地址，参见[上面的表格](#supported-apis)。不要带 `/chat/completions`。 |
| **Api Key** | 该服务的密钥。本地服务器通常不检查密钥：将此字段留空，Marginalia 会发送占位值 `none`。 |
| **Model** | 要使用的模型。点击 **Refresh** 从 API 加载模型列表，或者自行输入模型 ID（例如在 OpenRouter 上输入 `anthropic/claude-sonnet-4.5`）。 |
| **Timeout (seconds)** | 等待 API 回应的时长，以及它开始写作后等待后续文本的时长。默认值为 300。推理模型在输出第一段文本之前可能需要几分钟；如果请求在这么长时间内没有收到任何内容，就会以超时消息失败（模型的思考内容也算作文本，因此持续思考的模型不会被中断）。修改后从下一个请求开始生效，正在工作的代理的请求也一样。 |
| **Retries** | 当 API 返回速率限制（429）或服务器错误（5xx），或者无法连接时，请求重复尝试的次数。每次尝试之间的等待时间逐渐加长，并会遵从 API 返回的 `Retry-After` 头。默认值为 2，设为 0 则关闭重试。只有请求的开头会重试，已经收到的文本绝不会重复写入。当模型的回答已经收到但无法解读（JSON 损坏）时，[批注](books/annotations.md)、[Knowledge Tracker](extensions/knowledge-tracker.md) 和 [State Tracker](extensions/state-tracker.md) 也会重新询问，次数相同。 |
| **Tokenizer** | Marginalia 如何为此提供方计算文本的 token 数。**Automatic**（默认）会依次尝试服务器的各个分词器接口（OpenAI、llama.cpp、LiteLLM），使用第一个有回应的接口；如果都没有回应，则使用本地估算。您可以选定某一个，只用它；或者选择 **LOCAL_TOKKIT**，即从不调用服务器的本地估算（当计数会导致服务器加载另一个模型时很有用）。设置了 **GPU lock** 的模型，在 GPU 正被其他内容占用时会自动改用本地估算计数，因此计数绝不会在轮到它使用 GPU 之前加载它。插件提供的分词器也会列在这里；它只会得到地址、模型和文本，绝不会得到 API 密钥，而且只有在您选择它时才会使用。**Test tokenizer** 会用该提供方将要尝试的方式对一段示例文本计数，并显示每种方式的回应。创建提供方时，如果某个插件分词器适用于该地址，它会被预先选中，直到您自行选择为止。 |
| **Send the thinking back** | 是否在下一个请求中把模型自己的思考内容发回给它，参见 [Send the thinking back](#send-the-thinking-back)。仅适用于 OpenAI 兼容的提供方：Anthropic 和 Google 提供方会自行发送其 API 所需的内容。 |
| **Additional Parameters** | 一个 JSON 对象，包含要附加到发给此提供方的每个请求中的额外字段，例如用于本地服务器的 `{"top_k": 40, "min_p": 0.05}`，或用于 OpenRouter 的 `{"provider": {"order": ["anthropic"]}}`。在这里设置的字段优先于[协议](protocols.md)中的同一设置（例如 `temperature`）或回复长度上限（`max_completion_tokens`）。必须是有效的 JSON 对象，或者留空。 |

编辑已有的提供方时，API 密钥不会再次显示。除非您点击 **Reset Api Key** 并输入新密钥，否则它保持不变。

**Refresh** 会使用表单中的 URL 和密钥向 API 请求模型列表（`/v1/models`）。如果失败并显示 *Failed to download model list*，请检查 URL（必须以 `/v1` 结尾）和密钥，并确认服务器正在运行。有些服务不提供模型列表；这时请直接输入模型 ID。

**Test Connection** 会检查表单中的值而不保存：它先向 API 请求模型列表，再让所选的 **Model** 给出一个 token 的回答，且不做重试。显示成功消息表示 URL、密钥和模型可以配合工作。失败时会指出原因（参见[错误消息](#error-messages)）。有些服务没有模型列表；这种情况下，测试只要求得到那一个 token 的回答。

### General Settings

![推理提供方的 General Settings](../images/inference-provider-general.png)

| 字段 | |
|---|---|
| **Max Context Size** | 必填。模型总共能接受多少 token，提示词和回复合计。 |
| **Max Response Tokens** | 必填。模型可以写出的最长回复。它以 `max_completion_tokens` 的形式发送给 API，并且会在上下文中为回复预留这么多空间。必须小于 *Max Context Size*。 |
| **Connections** | 同时可以有多少个请求发往这个模型：所有请求都计算在内，不分用户、不分种类（您的生成、旁路查询、翻译、批注、[代理](agents.md#one-model-several-agents)、插件）。其余请求按到达顺序排队等候；需要等待的生成会显示 *Waiting for the model: N requests before this one*，点击 **Stop** 可将它移出队列。只有一个槽位（一块 GPU）的本地服务器设为 **1**（默认）；能同时回答多个请求的云端模型可以设得更高，这样旁路查询就能与生成同时进行。 |
| **GPU lock** | 仅当管理员设置了 [GPU](administration/gpus.md) 时可用：此模型所在 GPU 的锁，适用于显卡与其他模型或图像、语音服务器共用的情况。此时每个请求都要等候轮到自己使用 GPU（与排在它前面的请求一起计算）；如果 GPU 正被其他内容占用，会先按照该锁的步骤释放 GPU 并加载此模型。留空：不加锁。 |
| **Multimodal (accepts images)** | 模型能理解图像，因此某一轮用到的[设定集条目中的图像](lorebooks/lorebooks.md#editing-in-full-screen)会随文本一起发送。默认关闭：仅为接受图像的模型开启，不具备视觉能力的模型会拒绝请求，导致该轮失败。设定块中条目的图像会放在紧接系统提示词之后的一条单独消息中（并附带一条模型的简短回答），其他图像则随您的提示词发送。 |
| **Image placement** | （配合 *Multimodal*）图像放在哪里。*In the system message*（仅限 OpenAI 兼容）：设定块的图像直接放进系统消息，与设定文本放在一起；仅适用于允许在此处放图像的服务器和聊天模板，大多数并不支持，请求会失败。*Before the text of the user message*：每张图像放在其所属消息的文本之前，Gemma 4 需要这种方式。*After the text of the user message*（默认）：放在文本之后。音频和文件总是跟在文本后面。 |
| **Function definitions** | 模型从哪里读到它可以调用的函数（用于[代理](agents.md)、旁路查询以及提供函数的插件）。*In the system message*（默认）：仅作为请求的工具发送，由模型的聊天模板放入系统轮次。*Before* / *After the text of the user message*：另外在最新一条用户消息的开头或结尾把函数写出来。工具本身也总会一并发送，因为服务器需要它们才能识别调用。 |
| **Function call rule**、**Rule placement** | 添加到每个提供函数的请求中的一条规则，用于那些把调用当作文字写在回答里而不真正调用的模型，或者不再调用函数的模型。例如：*你只能通过函数调用来行动。绝不要在回复中把调用写成文字；要使用某个函数，就调用它。* 放置位置决定规则放在哪里：系统消息，或最新一条用户消息的开头或结尾（默认）；放在用户消息中时，Gemma 4 遵守得好得多。留空：不添加规则。 |
| **Merge subsequent roles** | 发送请求之前，将同一角色的连续消息（用户、用户、用户）合并为一条消息，之间用空行分隔。当您使用 llama.cpp 服务器和带滑动窗口注意力的模型（Gemma），并且有插件在您最新的消息之前插入一个用户消息形式的内容块（例如 Knowledge Tracker 或 State Tracker）时，请启用它：该内容块会成为最新用户消息的开头，而 llama.cpp 正是在这里保留提示词的检查点，因此它之前的故事仍留在缓存中，只需重新读取末尾部分。函数调用及其结果绝不会合并，两条都带图像的消息也不会合并。 |
| **Needs Jailbreak**、**Jailbreak Prompt** | 为拒绝写某些内容的模型准备的额外提示词。勾选后，越狱提示词会放在整个提示词的最前面。 |
| **Enable Reasoning**、**Reasoning Effort** | 用于推理（“思考”）模型，参见[推理模型](#reasoning-models)。 |

Marginalia 会在上下文中为回复预留 **Max Response Tokens** 的空间，其余部分用提示词填充：模板、[设定集](lorebooks/index.md)条目和[摘要](books/summaries.md)都计算在内，故事中放不下的最早部分会被略去。如果上下文为 32 000 token，回复最长 2 000 token，那么提示词可用 30 000 token。

**Max Context Size** 请参照服务的文档来填，并设得略低一些：token 计数并不总是精确，而超出实际上限的请求会失败。[协议](protocols.md)可以为某些书籍调低这两个上限，但不能调高。
<a id="error-messages"></a>

## 错误信息

当 API 拒绝请求时，Marginalia 不会显示内部错误，而是告诉您需要修正什么，并附上 API 本身返回的内容：

![向用户显示的服务商错误](../images/error-dialog.png)

| 信息 | 原因 |
|---|---|
| *服务商拒绝了 API 密钥。* | **Api Key** 错误、已过期或缺失。 |
| *该 API 密钥无权使用此模型或端点。* | 密钥有效，但无权访问该模型。 |
| *服务商不认识所配置的模型。* | **Model** 错误；请使用 **Refresh** 查看 API 认识的模型名称。 |
| *在配置的 URL 上找不到任何内容。* | **OpenAI URL** 错误；它通常以 `/v1` 结尾。 |
| *提示词超出了模型的上下文容量。* | **Max Context Size** 高于模型实际能接受的大小。请调低它。 |
| *服务商正在限制请求。* | 触发了速率限制或配额已用尽，重试之后仍然如此。 |
| *服务商未能处理请求。* | 服务出现问题（5xx），重试之后仍然如此。 |
| *服务商未及时响应。* | 调高 **Timeout (seconds)**，或检查服务器。 |
| *无法连接到服务商。* | 服务器未运行、Marginalia 无法访问它，或者 URL 有拼写错误。 |
| *服务商拒绝了请求。* | 其他原因的拒绝，常见的是 **Additional Parameters** 中有不受支持的字段，或模型不支持推理。 |

<a id="warning-before-sending"></a>

## 发送前的警告

Marginalia 填充上下文时，最多只填到 **Max Context Size** 减去 **Max Response Tokens**。如果最终生成的提示词仍然超过这个大小（例如某个扩展添加了文本，或者 token 计数有偏差），在发送请求之前会显示一条警告，列出估算的大小。请求仍然会照常发送；API 可能会拒绝它，或截断提示词。

![关于提示词可能放不下的警告](../images/context-warning.png)

<a id="reasoning-models"></a>

## 推理模型

推理模型会先思考再回答。勾选 **Enable Reasoning** 后，Marginalia 会把所选的 **Reasoning Effort**（*None*、*Low*、*Medium* 或 *High*）作为 `reasoning_effort` 发送给 API。投入越多，文本通常规划得越好，但响应也更慢、更贵。并非所有 API 都支持这个参数；如果启用推理后请求失败，请将其关闭。

有些模型接受其他取值：本地模型的聊天模板可能需要 `xhigh` 或 `off`，并拒绝 `medium`。这时请选择 *Custom*，并在 **Custom Reasoning Effort** 中输入取值；它会完全按照您输入的内容发送（该字段为空时不发送任何内容）。扩展提供的服务商（Anthropic、Google Gen AI、Grok）不使用这段文字，而是让模型按默认方式思考。

当模型返回推理内容时（根据服务器不同，字段为 `reasoning_content` 或 `reasoning`），它会显示在生成部分的上方，位于 **View Reasoning** 之下。推理内容不属于故事的一部分，也不会发回给模型，除非您设置了 **Send the thinking back**（见下文）。

<a id="send-the-thinking-back"></a>

### 回传思考内容

**Send the thinking back**（位于 OpenAI 兼容服务商的 *Per Type Settings* 中）决定在下一次请求中，是否把模型的思考内容作为其先前消息的 `reasoning_content` 发回给它：

| 取值 | |
|---|---|
| **None**（默认） | 从不发回。适用于大多数模型和服务器，也适用于会拒绝未知字段的 API。 |
| **Between tool calls** | 仅在同一个回答的工具调用持续进行时发回：调用了工具的模型，会连同结果一起拿回自己的思考内容。您发出新消息后，则不再带上旧的思考内容。这正是 Google 对 Gemma 4 的要求（*在函数调用之间不得移除思考内容*，但在轮次之间要移除）。 |
| **Always** | 对于带有思考内容的早先回答也一并发回，前提是该对话保留了这些内容（Arc Outline 的情节向导就会保留）。如果服务器的模板会自行丢弃旧的思考内容（例如 Gemma 4 的模板），它会忽略这些内容。 |

此设置适用于工具循环（情节向导、使用工具的生成器）和智能体：只要同一轮次中的工具调用仍在继续，智能体就会拿回它此前各回合的思考内容（思考内容与控制台中的消息一起保存，而不保存在存储的消息里）。服务器必须能接受这个字段：llama.cpp 可以（它读取的是 `reasoning_content`，而不是 `reasoning`），在 LiteLLM 之后也同样可以；如果服务商拒绝未知的消息字段，请求就会失败，这时请保持为 *None*。

![某个生成部分的推理内容](../images/reasoning-view.png)

推理内容计入响应长度：请给推理模型设置更大的 **Max Response Tokens**，否则在长时间推理之后，正文可能会被截断。

<a id="token-counting"></a>

## Token 计数

Marginalia 通过统计 token 数来决定提示词中能放下多少故事内容。只要可以，它就会向服务商查询，并依次尝试以下方法：

1. OpenAI 的 token 计数端点（`/v1/responses/input_tokens`），
2. llama.cpp 的 `/tokenize` 端点，
3. LiteLLM 的 `/tokenize` 端点，
4. LiteLLM 的 `/v1/messages/count_tokens` 端点（用于 Anthropic 模型），
5. 使用 OpenAI 分词器进行本地估算。

此后会一直使用第一个可行的方法。本地估算对大多数模型来说比较接近，但并不精确，这也是建议把 **Max Context Size** 设得比实际上限略低一些的另一个原因。*Extension* 类型的服务商按其扩展规定的方式计数；[Google Gemini](extensions/google-genai.md) 和 [Anthropic Claude](extensions/anthropic.md) 扩展会请服务商来计数。

<a id="prompt-cache"></a>

## 提示词缓存

Marginalia 为某一类工作（新的部分、批注、重写、摘要……）发出的每个请求都带有请求头 `X-Session-ID`，它是一个哈希值，对同一用户和同一类工作保持不变。保留提示词缓存的服务器或代理可以用它找到该类工作上一次请求的缓存。不认识它的服务器会直接忽略。参见[提示词缓存与会话 ID](prompt-cache.md)，其中有一个把 llama.cpp 的某个槽位保存到磁盘的示例。

<a id="shared-providers"></a>

## 共享服务商

在有多个用户的安装中，管理员可以**共享**某个服务商：在该服务商的对话框中勾选 **Shared with all users**（只有管理员能看到这个复选框）。之后，每个用户都能在自己书籍的 **Model** 列表和 **Inference Providers** 标签页中找到它，其 *Shared* 一栏标为 **Yes**。他们可以使用它，但无法打开它、查看其地址或 API 密钥、修改或删除它；只有所有者可以。引用了共享服务商的书籍、备份和恢复，对所有能看到该服务商的用户都照常有效。

![普通用户的 Inference Providers 标签页中的一个共享服务商](../images/provider-shared-user.png)

共享服务商意味着其他用户可以消耗所有者在该服务上的配额。如果要禁止用户添加自己的服务商，使他们只能使用共享的服务商，请参见[用户与服务商](administration/users.md#users-and-providers)。
<a id="limits-of-shared-providers"></a>

## 共享提供商的限额

管理员可以限制每个用户对共享提供商的使用。在 **Inference Providers** 标签页中，拥有某个共享提供商的管理员会在它所在的行看到一个 **Limits** 按钮（图标是一个带锁的用户），点击后会打开一张表格，列出已设置的限额。**Add limit** 用于新建限额：选择用户和限额类型即可。

![共享提供商的限额](../images/provider-limits.png)

| 限额类型 | 含义 |
|---|---|
| 无限制 | 不设限额（等同于没有任何限额）。 |
| Token 限额 | 用户在每个周期内最多可使用指定数量的 token。 |
| 不可用 | 用户无法使用该提供商；任何需要向它发送请求的操作都会失败。 |

**Token 限额**有一个**重置**周期（每天、每周一起算的每周，或每月；按服务器所在时区的自然周期计算）和三项限额，每一项都可以留空表示不限：**发送**的 token、**生成**的 token，以及两者之和（**总计**）。无论哪一项先达到上限，用户都会被停用，直到下次重置。如果三项都已设置，发送限额与生成限额之和不得低于总计限额（否则总计限额永远不可能达到），对话框会拒绝保存。例如，总计 100,000、发送 100,000、生成 20,000 是可以的；总计 100,000、发送 20,000、生成 10,000 则不行。

![添加限额](../images/provider-limit-edit.png)

重置并不是靠定时器完成的：当用户在新周期中第一次使用该提供商（或查看自己的限额）时，已用 token 数才从零开始计算。请求的大小在发送前就已知道，因此如果某个请求的提示词会让用户超出**发送**或**总计**限额，它会被拒绝（提示词按 Marginalia 自己的估算来计量，可能与服务方的计数略有出入）。**生成**的 token 数则无法事先得知：它们在请求结束时才计入，所以用户要到达到限额后才会被停用，最后一次回复可能会超出限额。表格中没有设置限额的用户不受限制。

如果不希望生成的 token 超出限额，请勾选 **Hard limit**（仅在设置了生成 token 限额时可用）。每个请求会按它允许的最大回复预留空间（即提供商的 **Max Response Size**，或协议中更低的那个值）；启用硬性限额后，如果生成限额的剩余部分容不下这份预留，请求就会被拒绝。因此，低于提供商回复大小的硬性限额会拒绝所有请求；表格和用户的信息窗口会在这类限额旁显示 *hard*。硬性限额只管生成的 token，**总计**限额仍可能被最后一次回复超出。

每个用户都会在自己的标签页中看到共享提供商，以只读行的形式显示。点击共享提供商的 **info** 按钮（带 *i* 的圆圈）可以查看自己的限额：本周期已用量、各项限额以及重置时间。达到限额后，故事编辑器、摘要和扩展会显示错误，而不会发送请求。

![用户看到的限额，以及本周期的已用量](../images/provider-limit-info.png)

<a id="usage"></a>

## 用量

**Inference Providers** 标签页按提供商显示你使用过的 **Tokens sent**（提示词，即“prefill”）和 **Tokens generated**（回复，包括推理内容），是你所有书籍、摘要和扩展的累计总和。共享提供商会为每个用户单独计数，因此你只能看到自己的那部分。

管理员在该标签页上还有一个 **Usage per user** 按钮，点击后会打开一张表格，列出每个用户对每个提供商的使用情况（发送的 token、生成的 token、请求次数以及最后一次请求的时间）。

![各用户的用量](../images/provider-usage.png)

这些数字以服务方报告的为准。如果服务不报告这些数字（或者你在请求进行中途将其停止），则按 [Token 计数](#token-counting)中介绍的本地估算来计数，因此这些数字只是近似值。在收到任何文字之前就失败的请求不计入。除非管理员在某个共享提供商上为你设置了[限额](#limits-of-shared-providers)，否则这些计数仅供参考。

!!!
Marginalia 会要求服务报告 token 数量（带 `include_usage` 的 `stream_options`）。如果要针对某个提供商改变这一行为，请在它的 **Additional Parameters** 中填入你自己的 `stream_options`，例如 `{"stream_options": {"include_usage": false}}`：它会替换 Marginalia 发送的内容，此时将使用本地估算。
!!!

<a id="using-a-provider-in-a-book"></a>

## 在书籍中使用提供商

每本书使用的模型在其 **About** 标签页的 **Model** 字段中设置。如果想让所有新书都使用某个提供商，请在 **Settings** 标签页中将它选为 **Default Model**。更换书籍的提供商会从下一个生成的部分开始生效；此前写好的部分保持原样。

<a id="troubleshooting"></a>

## 故障排除

| 问题 | 检查事项 |
|---|---|
| *Failed to download model list* | URL 是否以 `/v1` 结尾、API 密钥是否正确、服务器是否正在运行且 Marginalia 能够访问。如果服务不提供模型列表，请手动输入模型 ID。 |
| *The provider did not answer in time.* | 调高提供商的 **Timeout (seconds)**；推理模型可能需要几分钟。 |
| *The provider is limiting requests.* | 稍等片刻，或调高 **Retries**。 |
| *Book is missing model.* | 这本书没有设置提供商。请在 **About → Model** 中选择一个。 |
| *Contextual limit not sufficient.* | 即使不含任何故事内容，提示词也放不进上下文减去回复 token 后的空间。请调高 **Max Context Size**（或协议的 **Max Context Tokens**）、调低 **Max Response Tokens**，或缩短模板和设定集条目。 |
| 文字写到一半就停了 | **Max Response Tokens**（或协议的 **Max Reply Tokens**）设得太低，推理模型尤其容易出现这种情况。 |
| 开启推理后 API 报错 | 该 API 不支持 `reasoning_effort`。请关闭 **Enable Reasoning**。 |
