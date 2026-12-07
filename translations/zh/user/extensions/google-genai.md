---
label: Google Gemini
order: 14
---

# Google Gemini

将 Google 的 Gemini 模型添加为[推理提供商](../inference-providers.md)，使用的是 Google 自己的 API，而不是兼容 OpenAI 的接口。

Google 也提供了一个兼容 OpenAI 的端点，可以配合普通的 *OpenAI Compatible* 提供商使用。本扩展则直接与 Gemini API 通信（通过 Google Gen AI SDK），从而提供兼容端点所没有的功能：以推理内容形式显示的**模型思考摘要**、Gemini 3 的思考级别和更早模型的思考预算、安全过滤器，以及 Google 报告的精确 token 数量。

!!!warning 你的故事文本会发送给 Google
使用此提供商的 AI 所发出的每一个请求——包含故事、设定集条目和摘要的提示词，模型的回答，以及代理或命令发送的文件和图片——都会发送到 Google 的服务器（`generativelanguage.googleapis.com`，或你设置的代理）。这些内容在那里会如何处理，由 Google 针对 Gemini API 的服务条款和隐私政策决定（保留期限、是否用于改进模型；这取决于你的 API 密钥所属的套餐）。其他提供商则把内容发送到你选择的服务器，那可能是你自己的服务器。如果某些文本你无权发送给 Google，请不要对它使用此提供商。在与其他用户共享的服务器上，如果管理员共享了一个使用此提供商的 AI，那么所有使用它的人的故事文本都会发送给 Google。
!!!

<a id="installing"></a>

## 安装

按照[管理扩展](../administration/extensions.md)中的说明，在 *Admin → Extensions* 中加载本扩展。JAR 文件较大（约 14 MB）：它包含 Google 的 SDK 以及只有该 SDK 才需要的库。Marginalia 的其他部分不会用到它们。

加载之后，推理提供商对话框的 **Type** 列表中会多出一项 **Extension**，*Per Type Settings* 选项卡顶部的 **Provider** 列表中会提供 **Google Gemini**（当它是唯一选项时会自动为你选中）。如果没有加载任何提供 AI 的扩展，则不会出现 **Extension** 选项。

<a id="adding-a-gemini-provider"></a>

## 添加 Gemini 提供商

1. 在 [Google AI Studio](https://aistudio.google.com/apikey) 中获取 API 密钥。
2. 在 **Inference Providers** 选项卡上点击 **Add Inference Provider**，输入 **Name**，类型选择 **Extension**，提供商选择 **Google Gemini**。
3. 填写 *General Settings*（上下文大小、回复大小、[推理](#reasoning)），以及 *Per Type Settings* 选项卡上该提供商的设置，然后点击 **Test Connection**。

![Extension 类型提供商的常规设置](../../images/plugin-googlegenai-general.png)

![Google Gemini 提供商的 Per Type Settings](../../images/plugin-googlegenai.png)

之后，该提供商就会像其他提供商一样出现在列表中，*Type* 列显示提供商的名称：

![包含一个 Google Gemini 提供商的 Inference Providers 列表](../../images/plugin-googlegenai-list.png)

| 字段 | |
|---|---|
| **Api Key** | Google AI Studio 的密钥。它会加密存储，之后不再显示；编辑提供商时，点击 **Reset** 可以输入另一个密钥。 |
| **Model** | 要使用的模型，例如 `gemini-2.5-flash` 或 `gemini-3-pro-preview`。**Refresh** 会列出你的密钥可用于撰写文本的模型；你也可以手动输入列表中没有的名称。 |
| **URL** | 可选。留空则使用 Google 的 API（`generativelanguage.googleapis.com`）；如果要通过代理发送请求，请在此设置。 |
| **Timeout (seconds)** | 等待 Google 回应的时长，以及开始写作后等待后续文本的时长。默认值为 300。 |
| **Retries** | 当 Google 返回速率限制（429）或服务器错误（5xx），或者无法连接时，请求重试的次数。默认值为 2，设为 0 则关闭重试。 |
| **Turn off the safety filters** | 对可调整的安全类别（骚扰、仇恨言论、露骨色情、危险内容）发送 `BLOCK_NONE`。小说创作经常会触发这些过滤器。无论发送什么设置，Google 仍然会拦截某些内容。 |

**Test Connection** 会使用对话框中当前的值（即使尚未保存）列出模型，并向所选模型请求少量 token。

<a id="reasoning"></a>

## 推理

推理设置就是提供商常规设置中的那些选项，与其他任何提供商相同：

- 关闭 **Enabled Reasoning** 时，模型按其默认方式思考，且不显示思考内容。
- 开启后，模型会发送其思考摘要，并作为该故事段落的推理内容显示。**Reasoning Effort** 决定模型思考的多少：对于 Gemini 3 模型，它对应思考级别（低、中、高）；对于更早的模型，则对应 1 024、8 192 或 24 576 个思考 token 的预算。**None** 等同于关闭；选择 **Custom** 时，模型按其默认的思考量进行思考。

思考 token 计入生成的 token，并且占用你设置的回复大小：如果模型把它全部用在了思考上，返回的故事段落就会是空的，错误信息会提示回复大小已用尽。请调高 **Max Response Tokens** 或降低思考力度。

<a id="what-works"></a>

## 支持的功能

故事创作所需的一切功能都和使用兼容 OpenAI 的提供商时一样可用：流式输出、停止生成、摘要、[调用模型的扩展](index.md)、模型可以调用的函数（[名称生成器](name-generator.md)就提供了一些），以及随消息附带的图片和文件。用户使用的 token 会根据 Google 报告的数字计入 **Tokens sent** 和 **Tokens generated** 列，共享提供商的[限额](../inference-providers.md#limits-of-shared-providers)同样适用。

故事中显示的 token 数量（段落大小、提示词大小）由 Google 计算（通过模型的 `countTokens` 请求），每段文本只计算一次：结果会被记住。当无法向 Google 查询时（没有密钥、没有网络、出现错误），Marginalia 会在一分钟内自行估算数量，之后再尝试向 Google 查询；如果某段文本在另一次保存正在进行时被保存或编辑，也会采用估算值。估算值与 Google 的计费数量略有差异。随提示词一起发送的设定图片，也以同样的方式由 Google 计数。

<a id="when-the-extension-is-not-loaded"></a>

## 未加载扩展时

卸载扩展后，你创建的提供商仍会保留在列表中，类型显示为 *Extension: google-genai*，重新加载扩展后即可恢复使用。在扩展未加载期间，使用此类提供商的书籍无法生成内容：错误信息会提示你加载扩展或选择其他提供商。你仍然可以打开该提供商并修改其常规设置；Gemini 设置只有在扩展加载时才会显示，并且不会被改动。

<a id="not-supported"></a>

## 不支持的功能

- **Vertex AI**（使用项目和凭据的 Google Cloud）。仅支持 Gemini API 的 API 密钥。
- 图像生成以及 Gemini 的其他输出类型：只能生成文本。
