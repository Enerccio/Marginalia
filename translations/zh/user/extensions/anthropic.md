---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

通过 Anthropic 自家的 API（而不是兼容 OpenAI 的 API），将 Anthropic 的 Claude 模型添加为一种[推理提供方](../inference-providers.md)。

借助 OpenRouter 这类聚合服务，用普通的 *OpenAI Compatible* 提供方也能使用 Claude。本扩展则直接与 Claude API 通信（通过 Anthropic SDK），从而提供兼容端点给不了的东西：作为推理内容显示的**模型思考摘要**、Claude 4.6 及更新模型的思考力度，以及由 Anthropic 报告和计算的精确 token 数。

!!!warning 你的故事文本会发送给 Anthropic
使用本提供方的 AI 发出的每一个请求——包含故事、设定集条目和摘要的提示词，模型的回答，代理或命令发送的文件和图片——都会发送到 Anthropic 的服务器（`api.anthropic.com`，或你设置的代理）。这些内容在那里如何处理，由 Anthropic 的 API 条款和隐私政策决定（数据保留，以及可能拒绝请求的安全防护措施）。其他提供方则把内容发送到你选择的服务器，那可能是你自己的服务器。如果某些文本不允许发送给 Anthropic，请不要对它使用本提供方。在与其他用户共享的服务器上，如果管理员共享了使用本提供方的 AI，那么所有使用它的人的故事文本都会被发送给 Anthropic。
!!!

<a id="installing"></a>

## 安装

按照[管理扩展](../administration/extensions.md)中的说明，在 *Admin → Extensions* 中加载本扩展。这个 JAR 文件很大（约 36 MB）：它包含 Anthropic 的 SDK 以及只有该 SDK 才需要的库。Marginalia 的其他部分都不使用它们。

加载之后，推理提供方对话框的 **Type** 列表会多出一项 **Extension**，*Per Type Settings* 标签页顶部的 **Provider** 列表则提供 **Anthropic Claude**（当它是唯一选项时会自动为你选中）。如果没有加载任何提供 AI 的扩展，则不会出现 **Extension** 选项。

<a id="adding-a-claude-provider"></a>

## 添加 Claude 提供方

1. 在 [Claude Console](https://platform.claude.com) 中获取 API 密钥。
2. 在 **Inference Providers** 标签页点击 **Add Inference Provider**，输入 **Name**，类型选择 **Extension**，提供方选择 **Anthropic Claude**。
3. 填写 *General Settings*（上下文大小、回复大小、[推理](#reasoning)）以及 *Per Type Settings* 标签页上该提供方的设置，然后点击 **Test Connection**。

| 字段 | |
|---|---|
| **Api Key** | Claude Console 的密钥。它会加密存储，之后不再显示；编辑提供方时，点击 **Reset** 可输入另一个密钥。 |
| **Model** | 要使用的模型，例如 `claude-opus-5-5` 或 `claude-sonnet-5-5`。**Refresh** 会列出你的密钥可以使用的模型；你也可以直接输入列表中没有的名称。 |
| **URL** | 可选。留空时使用 Anthropic 的 API（`api.anthropic.com`）；如需通过代理发送请求，请在此填写。 |
| **Timeout (seconds)** | 等待 Anthropic 响应的时长，以及开始写作后等待后续文本的时长。默认值为 300。 |
| **Retries** | 当 Anthropic 返回速率限制（429）或服务器错误（5xx，包括 529 *overloaded*），或者无法连接时，请求重试的次数。默认值为 2，设为 0 则关闭重试。 |

**Test Connection** 会列出模型，并用对话框中当前的值向所选模型请求几个 token（无需先保存）。

![Anthropic Claude 提供方的 Per Type Settings](../../images/plugin-anthropic.png)

![包含一个 Claude 提供方的 Inference Providers 列表](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## 推理

推理设置就是提供方常规设置中的那些，与其他提供方一样：

- 当 **Enabled Reasoning** 关闭时，不会发送任何与思考有关的内容。默认就会思考的模型（Opus 5.5 无法被要求不思考）仍会思考，但思考内容不会显示；其他模型则不思考。
- 开启后，模型会发送其思考的摘要，并显示为该故事片段的推理内容。对于 Claude 4.6 及更新版本，**Reasoning Effort** 就是模型的思考力度（low、medium、high），采用自适应思考：由模型决定思考多少。对于更早的模型（Claude 4.5 及之前的版本，包括 Haiku 4.5），它表示 1 024、8 192 或 24 576 个思考 token 的预算。**None** 等同于关闭。

思考 token 计入生成的 token，并且从你设置的回复大小中扣除：如果模型把额度全部用于思考，返回的故事片段将是空的，错误信息会说明回复大小已用尽。请调高 **Max Response Tokens** 或降低思考力度。Claude 的每个请求都需要指定回复大小：如果提供方和协议都没有设置，则使用 16 000。

<a id="what-works"></a>

## 可用功能

故事所需的一切功能都和使用兼容 OpenAI 的提供方时一样：流式输出、停止生成、摘要、[调用模型的扩展](index.md)、模型可以调用的函数（[名称生成器](name-generator.md)就提供了一些），以及附加到消息中的图片（JPEG、PNG、GIF、WebP）、PDF 和文本文件。用户使用的 token 会根据 Anthropic 报告的数字计入 **Tokens sent** 和 **Tokens generated** 两列（从缓存读取和写入缓存的 token 计为已发送），共享提供方的[限额](../inference-providers.md#limits-of-shared-providers)同样适用。

故事中显示的 token 数（片段的大小、提示词）由 Anthropic 计算（使用该模型的 `count_tokens` 请求），每段文本只计算一次：结果会被记住。当无法向 Anthropic 查询时（没有密钥、没有网络、出现错误），Marginalia 会在一分钟内自行估算数量，之后再次尝试；如果某段文本在另一次保存正在进行时被保存或编辑，同样采用估算值。随提示词一起发送的设定图片也以同样方式由 Anthropic 计算。

有两点与其他提供方不同：

- **协议中的 temperature、top p 和各项惩罚参数不会发送。** 当前的 Claude API 会拒绝这些参数；模型使用自身的设置进行采样。协议中的回复大小仍会使用。
- 对话必须以用户的消息开头和结尾，并且 Claude 不会续写某个回答。书籍的提示词总是满足这一点；如果扩展发出的请求不满足，则会被拒绝并返回“bad request”错误。

<a id="when-the-extension-is-not-loaded"></a>

## 扩展未加载时

卸载扩展后，你创建的提供方仍保留在列表中，类型显示为 *Extension: anthropic*，重新加载扩展后即可继续使用。在扩展未加载期间，使用此类提供方的书籍无法生成内容：错误信息会提示你加载扩展或选择其他提供方。该提供方仍然可以打开并修改其常规设置；Claude 专属设置只在扩展加载时显示，并且不会被改动。

<a id="not-supported"></a>

## 不支持的功能

- **Amazon Bedrock、Google Vertex AI 和 Microsoft Foundry。** 仅支持 Claude API 的 API 密钥。
- 提示词缓存，以及在 Anthropic 服务器上运行的工具（网页搜索、代码执行）。
