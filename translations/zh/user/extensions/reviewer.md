---
label: 审阅器
order: 2
---

# 审阅器

让模型审阅你写下的内容：读者反应、编辑点评、连贯性检查——提示词里要求什么，它就做什么。审阅结果与对应的段落保存在一起，放在故事旁边，永远不会成为书的一部分。

![对一个故事段落的审阅](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## 审阅一个段落

[故事编辑器](../books/story-editor.md)中每个段落的菜单（☰）都会多出一个 **Review** 子菜单：

| 菜单项 | |
|---|---|
| **View / Generate Review** | 打开审阅对话框。如果该段落还没有审阅，会立即生成一篇。 |
| **Advanced Options** | 打开[高级选项](#advanced-options)，然后按这些选项生成审阅。 |
| **Delete Review** | 删除该段落的所有审阅。 |
| **View / Generate Thread** | 打开该段落的[审阅讨论帖](#review-threads)。如果该段落还没有讨论帖，会立即写一个。 |
| **Thread: Advanced Options** | 讨论帖的[高级选项](#advanced-options)，然后按这些选项写一个新的讨论帖。 |
| **Delete Threads** | 删除该段落的所有讨论帖。 |

在审阅对话框中：

- **‹** / **›** 在该段落的各篇审阅之间翻页；在最后一篇审阅上点 **›** 会生成一篇新的；
- **Stop generating** 中断正在撰写的审阅；
- 点击审阅的文字即可编辑；点击输入框以外的地方时会保存；
- *Thinking Process* 显示[推理模型](../inference-providers.md#reasoning-models)的推理过程；
- **Close** 关闭对话框。

<a id="review-threads"></a>

## 审阅讨论帖

审阅讨论帖是以论坛讨论形式呈现的审阅，界面也画得像论坛：先是作者征求反馈的主帖，然后是读者的评论，回复嵌套在所回应的评论之下，带有用户名、得分和身份标签。模型只撰写名字、得分、身份标签和文字内容；头像、时间和按钮都是插件虚构的（只有 **−** 按钮和评论左侧的竖线有实际作用：它们会折叠该评论及其回复）。

![一个审阅讨论帖：作者的主帖和读者的嵌套评论](../../images/plugin-reviewer-thread.png)

新讨论帖会分多次请求撰写，每次几条评论（*Comments per request*），直到达到 *Comments in a new thread* 设定的数量；对话框会在评论写出时实时显示。之后：

- **Generate more** 再发起一次请求：模型会收到目前为止的整个讨论帖，然后针对主帖写新评论，或回复任意一条评论，包括讨论深处的评论。它新增的评论会标记为 **new**，直到下一次请求为止；
- **‹** / **›** 在该段落的各个讨论帖之间翻页；在最后一个上点 **›** 会写一个新的讨论帖；
- **Stop generating** 停止当前请求；正在撰写的内容会被丢弃，讨论帖保持原样。

讨论帖使用与审阅相同的模型、协议和故事上下文（见下文），请求内容则是配置档案中的 **Thread Prompt**。插件会在提示词之后附上回答的格式要求（包含主帖和评论的 JSON），因此提示词只需说明讨论帖的内容：有哪些读者、他们的情绪、他们讨论什么。模型必须能够输出 JSON；如果服务商支持 JSON schema，插件会要求按该 schema 输出。

<a id="what-the-model-gets"></a>

## 模型会收到什么

默认情况下，审阅使用**撰写该段落时所用的同一份提示词**（*Use standard prompt info*）：包含设定资料和摘要的系统提示词、之前的各个段落，然后是该段落本身，最后是审阅提示词。模型是在掌握故事完整上下文的情况下审阅该段落的。

如果配置档案设置了**前置提示词**，它会作为系统消息放在最前面。

<a id="advanced-options"></a>

## 高级选项

| 选项 | |
|---|---|
| **Prompt Override** | 为本次审阅使用不同的审阅提示词。初始内容为配置档案中的提示词。 |
| **Use standard prompt info** | 开启：使用撰写该段落时所用的提示词，如上所述。关闭：只发送故事段落，并按下面的选项处理。 |
| **Include Lorebook** | （仅在关闭时）加入撰写该段落时处于激活状态的设定资料。 |
| **With summaries** | （仅在关闭时）先发送故事的[摘要](../books/summaries.md)，再发送最新摘要之后的段落，方式与生成时相同：带有最新摘要的段落及其之前的所有内容都由摘要来代表。摘要优先占用 token 上限中的空间，其余空间留给段落，从最新的开始。如果某条摘要生成之后，它所概括的故事又被修改过，这条摘要不会被发送（审阅不会删除它）。关闭：不发送摘要，只发送放得下的尽可能多的最新段落。 |
| **Send original text** | 仅在加载了翻译插件（[Real Language Translator](real-language-translator.md)、[Conlang Translator](conlang-translator.md)）时显示。关闭：审阅读到的是译文对话背后的英文原文，和所有模型一样。开启：被审阅的段落（以及在 *Use standard prompt info* 关闭时的之前段落）按存储的原样发送，对话保留为译文。撰写该段落时所用的提示词（*Use standard prompt info* 开启时）是用英文构建的，仍保持英文。 |
| **Token Limit** | （仅在关闭时）发送多少 token 的故事内容：截至并包括被审阅段落的各个段落，从最新的开始，放得下多少发多少。初始值为模型可留给提示词的空间。 |
| **Comments in a new thread**、**Comments per request** | （仅限讨论帖）含义与[配置档案](#profiles)中相同，仅对本次讨论帖生效。 |

当 *Use standard prompt info* 关闭时，对话框会显示请求的大小（*Total tokens*）。**Generate** 会按这些选项打开审阅对话框；之后在该对话框中生成的审阅也使用这些选项。对于讨论帖，提示词覆盖项替换的是讨论帖提示词，*Generate* 会写一个新的讨论帖。

![审阅的高级选项](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## 配置档案

Reviewer 的设置位于 **Settings → Extension Settings → Reviewer Settings**。这些设置按**配置档案**组织：

![Reviewer 设置](../../images/plugin-reviewer-settings.png)

| 字段 | |
|---|---|
| **Profile** | 要编辑的配置档案——同时也是所有审阅使用的档案。 |
| **New**、**Rename**、**Delete** | 管理配置档案。*_Default* 档案不能重命名或删除。 |
| **Reviewer Model** | 撰写审阅的[推理服务商](../inference-providers.md)。留空：使用该书的模型。 |
| **Reviewer Protocol** | 所用的[协议](../protocols.md)。留空：使用该书的协议。 |
| **Review Pre-Prompt (System)** | 最先发送的系统消息，例如*你是一位要求严苛的小说编辑。* |
| **Review Post-Prompt (User)** | 请求审阅的内容，最后发送。 |
| **Thread Prompt (User)** | 请求生成[审阅讨论帖](#review-threads)的内容；回答的格式要求会附在其后。 |
| **Comments in a new thread** | 一个新讨论帖包含多少条评论（默认 30）。 |
| **Comments per request** | 每次请求要求多少条评论（默认 10），也是 **Generate more** 每次新增的数量。 |

点击 *Settings* 页面顶部的 **Save** 保存更改。

默认的后置提示词会模拟一个故事论坛上的讨论：一个虚构的帖子，带有来自不同读者的三十条回复，有好评也有差评。其他思路：

- *对照之前的故事内容，列出最后一个段落中的连贯性错误，并引用相关原文。*
- *以文字编辑的身份，指出最后一个段落中的陈词滥调、重复和无力的动词，并给出修改建议。*
- *描述一位初次阅读的读者在读完这一段时会有什么感受，以及他对接下来的期待。*

为每种审阅创建一个配置档案，审阅前选好要用的那个。用较便宜的模型做审阅可以节省费用：把它设为配置档案的 *Reviewer Model*。

<a id="storage"></a>

## 存储

审阅和讨论帖与故事段落一起存储，因此会包含在[书籍备份](../books/backups.md)和副本中。[Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) 不会复制它们。配置档案存储在你的用户设置中。
