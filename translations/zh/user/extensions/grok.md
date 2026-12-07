---
label: xAI Grok
order: 26
---

# xAI Grok

通过 xAI 自己的 API，将 xAI 的 Grok 模型添加为一个[推理提供方](../inference-providers.md)。

使用普通的 *OpenAI Compatible* 提供方并填写 URL `https://api.x.ai/v1`，同样可以访问 Grok。而本扩展直接与 xAI API 通信，因此能够把推理内容作为推理单独显示，获得 xAI 报告的准确 token 数（包括推理 token）并据此计数，还提供专为该服务设计的模型列表和连接测试。

!!!warning 你的故事文本会发送给 xAI
使用此提供方的 AI 所发出的每个请求——包含故事、设定集条目和摘要的提示词，模型的回答，以及代理或命令发送的图片——都会发送到 xAI 的服务器（`api.x.ai`，或你设置的代理）。这些内容在那里如何处理，由 xAI 针对该 API 的条款和隐私政策决定。其他提供方会把内容发送到你选择的服务器，那可能就是你自己的服务器。如果某些文本不允许发送给 xAI，请不要对其使用此提供方。在与其他用户共享的服务器上，如果管理员共享了使用此提供方的 AI，那么所有使用它的人的故事文本都会发送给 xAI。
!!!

<a id="installing"></a>

## 安装

按照[管理扩展](../administration/extensions.md)中的说明，在 *Admin → Extensions* 中加载该扩展。加载之后，推理提供方对话框的 **Type** 列表中会出现 **Extension** 条目，*Per Type Settings* 选项卡顶部的 **Provider** 列表中则会提供 **xAI Grok**。

<a id="adding-a-grok-provider"></a>

## 添加 Grok 提供方

1. 在 [xAI Console](https://console.x.ai) 中获取 API 密钥。
2. 在 **Inference Providers** 选项卡上点击 **Add Inference Provider**，输入 **Name**，类型选择 **Extension**，提供方选择 **xAI Grok**。
3. 填写 *General Settings*（上下文大小、回复大小、[推理](#reasoning)）以及 *Per Type Settings* 选项卡上该提供方的设置，然后点击 **Test Connection**。

![一个 Grok 提供方](../../images/plugin-grok.png)

![列表中的 Grok 提供方](../../images/plugin-grok-list.png)

| 字段 | |
|---|---|
| **Api Key** | xAI Console 的密钥。它会加密存储，且不会再次显示；编辑提供方时，点击 **Reset** 即可输入另一个密钥。 |
| **Model** | 要使用的模型，例如 `grok-4` 或 `grok-3-mini`。**Refresh** 会列出你的密钥可以使用的模型；你也可以输入列表中没有的名称。 |
| **URL** | 可选。留空则使用 xAI 的 API（`https://api.x.ai/v1`）；如果要通过代理发送请求，请在此设置。 |
| **Timeout (seconds)** | 等待 xAI 作答的时长，以及它开始写作后等待后续文本的时长。默认值为 300。 |
| **Retries** | 当 xAI 返回速率限制 (429) 或服务器错误 (5xx)，或者无法连接时，请求重试的次数。默认值为 2，设为 0 则关闭重试。 |
| **Send the reasoning effort** | *Automatic* 只向 `grok-3-mini` 发送推理强度，*Always* 向所有模型发送，*Never* 不向任何模型发送。*Custom* 强度永远不会发送。 |

**Test Connection** 会使用对话框中当前的值（在你保存之前）列出模型，并向所选模型请求少量 token。

<a id="reasoning"></a>

## 推理

推理设置就是提供方常规设置中的那些选项，与其他任何提供方一样。开启推理后，模型展示的推理内容会作为故事段落的推理内容传回。推理强度只会发送给接受它的模型（`grok-3-mini`：*low*，中和高则发送 *high*）；其他 Grok 模型按默认方式思考，并会拒绝该参数。

<a id="what-works"></a>

## 支持的功能

流式输出、停止生成、JSON schema、模型可调用的函数、作为附件的图片（JPEG、PNG）和文本文件、共享 AI 的限额以及用量统计，都与 OpenAI 兼容提供方的工作方式相同。用量以 xAI 报告的数值为准；推理 token 计入生成的 token。[协议](../protocols.md)中的 temperature、top p 和各项惩罚参数在启用时会发送；部分推理模型会拒绝惩罚参数。不支持：xAI 的服务器端工具（实时搜索、代码执行）以及图像或视频生成。
