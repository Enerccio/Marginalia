---
label: Google Gemini
order: 14
---

# Google Gemini

通过 Google 自己的 API（而不是兼容 OpenAI 的 API），把 Google 的 Gemini 模型添加为一种[推理提供方](../inference-providers.md)。

Google 也提供兼容 OpenAI 的接口，它可以配合常规的 *OpenAI Compatible* 提供方使用。本扩展则直接与 Gemini API 通信（使用 Google Gen AI SDK），因此能提供兼容接口所没有的功能：以推理内容形式显示的**模型思考摘要**、Gemini 3 的思考级别和早期模型的思考预算、安全过滤器，以及 Google 报告的精确 token 数。

!!!warning 你的故事文本会发送给 Google
使用此提供方的 AI 发出的每一个请求——包含故事、设定集条目和摘要的提示词，模型的回答，智能体或命令发送的文件和图片——都会发送到 Google 的服务器（`generativelanguage.googleapis.com`，或你设置的代理）。这些内容在那里如何处理，由 Google 针对 Gemini API 的条款和隐私政策决定（保留期限、是否用于改进模型；这取决于你的 API 密钥所属的方案）。其他提供方则把内容发送到你选择的服务器，它可能就是你自己的服务器。如果某些文本不允许发送给 Google，请不要对它使用此提供方。在与其他用户共用的服务器上，如果管理员共享了使用此提供方的 AI，那么所有使用该 AI 的人的故事文本都会发送给 Google。
!!!

<a id="installing"></a>

## 安装

按照[管理扩展](../administration/extensions.md)中的说明，在 *Admin → Extensions* 中加载该扩展。
这个 JAR 文件较大（约 14 MB）：它包含 Google 的 SDK 以及只有该 SDK 才需要的库。Marginalia 的其他部分都不使用它们。

加载之后，推理提供方对话框的 **Type** 列表中会多出一个条目 **Extension**，*Per Type Settings* 标签页顶部的 **Provider** 列表中会提供 **Google Gemini**（当它是唯一选项时会自动选中）。如果没有加载任何提供 AI 的扩展，就不会出现 **Extension** 选项。

<a id="adding-a-gemini-provider"></a>

## 添加 Gemini 提供方

1. 在 [Google AI Studio](https://aistudio.google.com/apikey) 中获取 API 密钥。
2. 在 **Inference Providers** 标签页中点击 **Add Inference Provider**，输入 **Name**，类型选择 **Extension**，提供方选择 **Google Gemini**。
3. 填写 *General Settings*（上下文大小、回复大小、[推理](#reasoning)）以及 *Per Type Settings* 标签页中该提供方的设置，然后点击 **Test Connection**。

![Extension 类型提供方的常规设置](../../images/plugin-googlegenai-general.png)

![Google Gemini 提供方的 Per Type Settings](../../images/plugin-googlegenai.png)

之后，该提供方会像其他提供方一样出现在列表中，*Type* 列显示提供方的名称：

![包含一个 Google Gemini 提供方的 Inference Providers 列表](../../images/plugin-googlegenai-list.png)

| 字段 | |
|---|---|
| **Api Key** | Google AI Studio 的密钥。它以加密方式存储，之后不会再显示；编辑提供方时，点击 **Reset** 可以输入另一个密钥。 |
| **Model** | 要使用的模型，例如 `gemini-2.5-flash` 或 `gemini-3-pro-preview`。**Refresh** 会列出你的密钥可用于写作文本的模型；你也可以输入列表中没有的名称。 |
| **URL** | 可选。留空则使用 Google 的 API（`generativelanguage.googleapis.com`）；如需通过代理发送请求，请填写此项。 |
| **Timeout (seconds)** | 等待 Google 回应的时长，以及它开始写作后等待后续文本的时长。默认为 300。 |
| **Retries** | 当 Google 返回速率限制（429）或服务器错误（5xx），或者无法连接时，请求重复尝试的次数。默认为 2，设为 0 表示关闭重试。 |
| **Turn off the safety filters** | 针对可调整的安全类别（骚扰、仇恨言论、露骨色情内容、危险内容）发送 `BLOCK_NONE`。小说创作经常会触发这些过滤器。无论发送什么设置，Google 仍会拦截某些内容。 |

**Test Connection** 会使用对话框中当前的值（在保存之前）列出模型，并向所选模型请求少量 token。

<a id="reasoning"></a>

## 推理

推理设置就是提供方常规设置中的那些设置，与其他任何提供方一样：

- 关闭 **Enabled Reasoning** 时，模型按其默认方式思考，且不显示思考内容。
- 开启时，模型会发送其思考摘要，这些摘要显示为故事段落的推理内容。**Reasoning Effort** 决定它思考多少：对 Gemini 3 模型而言，它是思考级别（low、medium、high）；对早期模型而言，它是 1 024、8 192 或 24 576 个思考 token 的预算。**None** 等同于关闭。

思考 token 计为生成的 token，并且从你设置的回复大小中扣除：如果模型把它全部用于思考，返回的故事段落会是空的，错误信息会说明回复大小已用完。请提高 **Max Response Tokens** 或降低推理强度。

<a id="what-works"></a>

## 可用功能

故事所需的一切功能都与使用兼容 OpenAI 的提供方时一样可用：流式输出、停止生成、摘要、[调用模型的扩展](index.md)、模型可以调用的函数（[名字生成器](name-generator.md)就提供了一些），以及附加到消息中的图片和文件。用户使用的 token 会根据 Google 报告的数字计入 **Tokens sent** 和 **Tokens generated** 列，共享提供方的[限额](../inference-providers.md#limits-of-shared-providers)同样适用。

故事中显示的 token 数（段落的大小、提示词）由 Google 计算（通过模型的 `countTokens` 请求），每段文本计算一次：结果会被记住。当无法向 Google 查询时（没有密钥、没有网络、发生错误），Marginalia 会在一分钟内自行估算数量，然后再次尝试向 Google 查询；如果在另一个保存操作进行期间又保存或编辑了某段文本，该文本的数量也会采用估算值。估算值与 Google 计费的数量略有差异。随提示词一起发送的设定图片，也以同样的方式由 Google 计数。

<a id="when-the-extension-is-not-loaded"></a>

## 扩展未加载时

卸载扩展后，你创建的提供方仍保留在列表中，类型显示为 *Extension: google-genai*，重新加载扩展后即可恢复使用。在扩展未加载期间，使用此类提供方的书籍无法生成内容：错误信息会提示你加载扩展或选择其他提供方。你仍然可以打开该提供方并更改其常规设置；Gemini 设置只有在扩展加载时才显示，并且不会被改动。

<a id="not-supported"></a>

## 不支持的功能

- **Vertex AI**（需要项目和凭据的 Google Cloud）。仅支持 Gemini API 的 API 密钥。
- Gemini 的图像生成及其他输出类型：只能写作文本。
