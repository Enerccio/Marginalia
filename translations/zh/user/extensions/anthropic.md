---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

将 Anthropic 的 Claude 模型添加为一种[推理提供方](../inference-providers.md)，使用 Anthropic 自己的 API，而不是兼容 OpenAI 的接口。

通过 OpenRouter 之类的聚合平台，用普通的 *OpenAI Compatible* 提供方也能访问 Claude。本扩展则直接与 Claude API 通信（使用 Anthropic SDK），因此能提供兼容接口所没有的功能：以推理内容形式显示的**模型思考摘要**、Claude 4.6 及更新模型的 effort（投入程度）设置，以及由 Anthropic 报告和计算的精确 token 数。

!!!warning 你的故事文本会发送给 Anthropic
使用此提供方的 AI 所发出的每一个请求——包含故事、设定集条目和摘要的提示词、模型的回答、代理或命令发送的文件和图片——都会发送到 Anthropic 的服务器（`api.anthropic.com`，或你设置的代理）。这些内容在那里如何处理，由 Anthropic 针对 API 的服务条款和隐私政策决定（数据保留、可能拒绝请求的安全防护机制）。其他提供方则把内容发送到你所选的服务器，那可能就是你自己的服务器。如果某些文本你无权发送给 Anthropic，请不要对它使用此提供方。在与其他用户共用的服务器上，如果管理员共享了使用此提供方的 AI，那么所有使用它的人的故事文本都会发送给 Anthropic。
!!!

<a id="installing"></a>

## 安装

按照[管理扩展](../administration/extensions.md)中的说明，在 *Admin → Extensions* 中加载该扩展。
JAR 文件较大（约 36 MB）：其中包含 Anthropic 的 SDK 以及只有该 SDK 才需要的库。Marginalia 的其他部分不会用到它们。

加载之后，推理提供方对话框的 **Type** 列表中会多出一项 **Extension**，*Per Type Settings* 标签页顶部的 **Provider** 列表中会提供 **Anthropic Claude**（当它是唯一选项时会自动为你选中）。
如果没有加载任何提供 AI 的扩展，就不会出现 **Extension** 选项。

<a id="adding-a-claude-provider"></a>

## 添加 Claude 提供方

1. 在 [Claude Console](https://platform.claude.com) 中获取 API 密钥。
2. 在 **Inference Providers** 标签页中点击 **Add Inference Provider**，输入 **Name**，类型选择 **Extension**，提供方选择 **Anthropic Claude**。
3. 填写 *General Settings*（上下文大小、回复大小、[推理](#reasoning)）以及 *Per Type Settings* 标签页上该提供方的设置，然后点击 **Test Connection**。

| 字段 | |
|---|---|
| **Api Key** | Claude Console 的密钥。它以加密形式存储，之后不再显示；编辑提供方时，点击 **Reset** 可以输入另一个密钥。 |
| **Model** | 要使用的模型，例如 `claude-opus-5-5` 或 `claude-sonnet-5-5`。**Refresh** 会列出你的密钥可以使用的模型；你也可以手动输入列表中没有的名称。 |
| **URL** | 可选。留空则使用 Anthropic 的 API（`api.anthropic.com`）；如果想让请求经由代理发送，请在此填写。 |
| **Timeout (seconds)** | 等待 Anthropic 回应的时长，以及它开始写作后等待后续文本的时长。默认值为 300。 |
| **Retries** | 当 Anthropic 返回速率限制（429）或服务器错误（5xx，也包括 529 *overloaded*），或者无法连接时，请求重试的次数。默认值为 2，设为 0 则关闭重试。 |
| **Prompt caching** | Anthropic 将读过的提示词保留多长时间，以便下一个开头相同的请求从缓存中读取这部分内容：**5 minutes**（默认）、**1 hour** 或 **Off**。参见[提示词缓存](#prompt-caching)。 |

**Test Connection** 会使用对话框中的当前值（在保存之前）列出模型，并向所选模型请求几个 token。

![Anthropic Claude 提供方的 Per Type Settings](../../images/plugin-anthropic.png)

![包含一个 Claude 提供方的 Inference Providers 列表](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## 推理

推理设置就是提供方常规设置中的那些，与其他任何提供方一样：

- 关闭 **Enabled Reasoning** 时，不会发送任何与思考有关的内容。默认就会思考的模型仍然会思考（Opus 5.5 无法被要求不思考），但其思考内容不会显示；其他模型则不思考。
- 开启时，模型会发送其思考的摘要，并作为该故事段落的推理内容显示。对于 Claude 4.6 及更新的模型，**Reasoning Effort** 就是模型的 effort（low、medium、high），并采用自适应思考：由模型决定思考多少。对于较早的模型（Claude 4.5 及更早版本，包括 Haiku 4.5），它则是 1 024、8 192 或 24 576 个思考 token 的预算。**None** 等同于关闭；**Custom** 会给较早的模型 8 192 个 token，而较新模型的 effort 则交由模型自行决定。

思考 token 计入生成的 token，并且从你设置的回复大小中扣除：如果模型把额度全部用在思考上，返回的故事段落就是空的，错误信息会提示回复大小已用完。请调高 **Max Response Tokens** 或降低 effort。Claude 的每个请求都必须指定回复大小：当提供方和协议都没有设置时，使用 16 000。

<a id="what-works"></a>

## 支持的功能

写故事所需的一切功能都与兼容 OpenAI 的提供方一样可用：流式输出、停止生成、摘要、[调用模型的扩展](index.md)、模型可以调用的函数（[名字生成器](name-generator.md)就提供了一些），以及随消息附加的图片（JPEG、PNG、GIF、WebP）、PDF 和文本文件。用户使用的 token 会根据 Anthropic 报告的数字计入 **Tokens sent** 和 **Tokens generated** 两列（从缓存读取和写入缓存的 token 计为已发送），共享提供方的[限额](../inference-providers.md#limits-of-shared-providers)同样适用。

故事中显示的 token 数（某一段落的大小、提示词的大小）由 Anthropic 计算（通过模型的 `count_tokens` 请求），每段文本只计算一次：结果会被记住。当无法向 Anthropic 查询时（没有密钥、没有网络、出错），Marginalia 会在一分钟内自行估算，之后再尝试查询；如果某段文本是在另一个保存操作进行期间被保存或编辑的，其数量同样是估算值。随提示词一起发送的设定图片，也以同样的方式由 Anthropic 计算。

有两点与其他提供方不同：

- **协议中的 temperature、top p 和各项惩罚参数不会发送。** 当前的 Claude API 会拒绝这些参数；模型按自己的设置进行采样。协议中的回复大小仍会使用。
- 对话必须以用户的消息开头和结尾，而且 Claude 不会续写某个回答。书籍的提示词总是满足这一要求；扩展发出的请求如果不满足，会以“bad request”错误被拒绝。

<a id="prompt-caching"></a>

## 提示词缓存

每写一个新段落，都要重新发送整个提示词：指令、设定集条目、摘要以及到目前为止的故事。
开启 **Prompt caching** 后，Anthropic 会保留它读过的内容，下一个请求中开头相同的部分将直接从缓存读取。从缓存读取比重新读取提示词便宜得多，回答也开始得更快；写入缓存则比普通输入稍贵一些（**1 hour** 比 **5 minutes** 更贵）。每当有请求用到缓存，计时就会重新开始，因此 **5 minutes** 适合节奏稳定的写作，**1 hour** 适合段落之间停顿较长的情况。

缓存只对新提示词与旧提示词开头相同的部分起作用（参见[为什么缓存可能不起作用](../prompt-cache.md#why-a-cache-may-not-help)）：如果提示词靠前的位置新增或移除了某个设定集条目，那么其后的内容都算作新内容。过短的提示词根本不会被缓存（最低长度取决于模型）。有多少 token 来自缓存，包含在 Anthropic 报告的用量中。如果你使用的代理拒绝这项设置，请将它设为 **Off**。

<a id="when-the-extension-is-not-loaded"></a>

## 扩展未加载时

卸载扩展后，你创建的提供方仍保留在列表中，类型显示为 *Extension: anthropic*，重新加载扩展后即可恢复工作。在扩展未加载期间，使用这类提供方的书籍无法生成内容：错误信息会提示你加载扩展或选择其他提供方。该提供方仍然可以打开并修改其常规设置；Claude 的专属设置只在扩展已加载时显示，并且不会被改动。

<a id="not-supported"></a>

## 不支持的功能

- **Amazon Bedrock、Google Vertex AI 和 Microsoft Foundry。** 仅支持 Claude API 的 API 密钥。
- 在 Anthropic 服务器上运行的工具（网页搜索、代码执行）。
