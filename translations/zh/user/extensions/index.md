---
label: 扩展
order: 930
icon: plug
---

# 扩展

扩展可以在不改动应用本身的前提下为 Marginalia 增加功能。Marginalia 自带三十个扩展：

| 扩展 | 它增加什么 |
|---|---|
| [xAI Grok](grok.md) | 把 xAI 的 Grok 模型作为推理提供方，通过 xAI 自己的 API 调用，推理过程与回答分开显示。 |
| [Arc Outline](arc-outline.md) | 在侧边栏中显示书的故事弧及其章节和状态；模型可以为你写一条故事弧。 |
| [Anthropic Claude](anthropic.md) | 把 Anthropic 的 Claude 模型作为推理提供方，通过 Anthropic 自己的 API 调用，思考摘要作为推理过程显示。 |
| [Audiobook](audiobook.md) | 借助语音服务器把一本书变成有声书：旁白和每个角色各有一个声音，有用于最终版本的录音工作室，可导出带章节标记的 mp3。[设置语音服务器](audiobook-server.md)。 |
| [Author's Note](authors-note.md) | 给模型的一条备注，插入到这本书的每一次生成中。 |
| [Beta Readers](beta-readers.md) | 你虚构的读者（人设），以及与他们就这本书进行的对话，可以单独聊，也可以群聊。 |
| [Book Description Generator](book-description-generator.md) | 用模型根据故事的某个范围写出书的名称和简介，通过 About 标签页的按钮使用。 |
| [Chapter Marker](chapter-marker.md) | 根据各部分中的 Markdown 标题，在故事大纲中显示章节标题。 |
| [Character Tracker](character-tracker.md) | 书中的角色及其关系，以及一张关系图。 |
| [Conlang Translator](conlang-translator.md) | 你的角色用你所描述的人造语言说话，英文保留在背后供模型使用，读者点一下即可查看。 |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | 让函数调用在旧版 Gemma 4 模型上正常工作，这些模型的 API 要求工具结果使用另一种角色；使用当前的聊天模板时不需要它。 |
| [Google Gemini](google-genai.md) | 把 Google 的 Gemini 模型作为推理提供方，通过 Google 自己的 API 调用，思考摘要作为推理过程显示。 |
| [Image Generator](image-generator.md) | 为故事的某个部分生成一张图像：由模型写提示词，ComfyUI 或 OpenAI 风格的图像 API 负责绘制，你可以重新生成并采用。 |
| [Prompt History](prompt-history.md) | 在你的会话中（以及每次智能体运行中）保留最近发送给模型的 20 个请求，连同回答和推理过程，用于调试插件和检查提示词；从 Settings → Extension Settings 或智能体的控制台打开。 |
| [Prompt Inspector](prompt-inspector.md) | 显示一次生成的提示词，并在发送给模型之前先询问；在故事的设置菜单中开关。 |
| [Instruction Exporter](instruction-exporter.md) | 把故事的指令、场景设置和角色复制到剪贴板。 |
| [Knowledge Tracker](knowledge-tracker.md) | 每个被追踪的角色知道什么、不知道什么，并放入提示词，让模型不再赋予角色他们不可能拥有的知识。 |
| [Lore Generator](lore-generator.md) | 用模型根据你已有的世界设定写出世界设定条目的内容。 |
| [Lore Updater](lore-updater.md) | 在一本书中保存世界设定条目的各个版本，随故事的改变而更新：各回合使用在其所在部分生效的版本，由世界设定标签页编辑，模型可以阅读故事并提出新版本，版本还可以写入条目。 |
| [Lorebook VCS](lorebook-vcs.md) | 世界设定条目的修订历史。 |
| [Manga Generator](manga-generator.md) | 把故事的各个部分变成含页面和分格的漫画脚本，以及图像生成标签。 |
| [Tools for the model](tools.md) | 各生成器的 **Tools** 按钮：模型可以使用哪些工具套件（名字、地点），以及它们的哪些类别。 |
| [Name generator](name-generator.md) | 供模型使用的名字，免去它自己编造：约 1270 份名字列表，以马尔可夫链的形式提供。 |
| [Name provider](name-provider.md) | 供模型挑选的真实名字：约 100 个国家的名和姓，附原文拼写。 |
| [Place provider](place-provider.md) | 供模型查询的真实地点：城市、海、海湾、河流、山脉等，带有坐标和所属国家，可以查询某地周围有什么以及两地之间的距离。 |
| [Real Language Translator](real-language-translator.md) | 你的角色用真实的语言说话（以日本为背景的故事就说日语），英文保留在背后供模型使用，读者点一下即可查看。 |
| [Reviewer](reviewer.md) | 由模型撰写的对故事各部分的评价——读者反应、批评意见。 |
| [Side Query](side-query.md) | 在故事旁边与模型就你的书进行的对话。 |
| [Converter](sillytavern-converter.md) | 在故事旁边放一段 SillyTavern 聊天，以及模型据此准备的回合细节，用来把聊天改写成故事；或者放一本旧书的各个部分（来自备份或这本书本身）及其指令，用来重新起草。 |
| [State Tracker](state-tracker.md) | 被追踪角色的当前状态（衣着、携带的物品、手边的武器、伤势、心情，或你自己的类别），放入提示词，让模型保持一致。 |
| [Story Notes](story-notes.md) | 侧边栏中一个由你自己的页面组成的小型维基（带标签和页面之间的链接），用于情节、想法和世界的规则；情节向导和智能体可以读取并修改你允许的页面。 |
| [Temporary NPCs](temporary-npcs.md) | 次要角色，由名字和一段文本组成，可保存为适用于你所有的书、某个文件夹或某一本书，并有一个复选框决定是否把它们放入这本书各回合的提示词；Lore Generator 可以写出它们。 |
| [Read Aloud](tts-reader.md) | 在阅读器中用你设备的声音朗读已发布的书。 |
| [Chinese localization](chinese-localization.md) | 把简体中文作为用户界面的一种语言。 |

<a id="installing"></a>

## 安装

扩展由**管理员**为整个 Marginalia 安装，在 *Admin → Extensions* 中完成：它们是 JAR 文件，通过 **Load Extension (.jar)** 上传。详情见[管理扩展](../administration/extensions.md)。

安装之后，每位用户都可以使用该扩展。在 Marginalia 运行期间加载的扩展会出现在之后打开的窗口中：关闭并重新打开书（或重新加载页面）即可看到它。

!!!warning 使用匹配的版本
扩展挂接到某一个 Marginalia 版本的用户界面上。为不同版本构建的扩展可能无法工作，或者破坏应用的某些部分。请使用与你的 Marginalia 版本一起提供的扩展。
!!!

上面的扩展是 Marginalia 源代码（`marginalia/plugins`）的一部分，需要单独构建；见[插件 README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)。

<a id="extensions-on-a-phone"></a>

## 手机上的扩展

[手机布局](../phone.md)有自己的一套类，所以扩展必须支持它。Arc Outline、Author's Note、Beta Readers、Chapter Marker、Character Tracker、Instruction Exporter 和 Reviewer 支持；Side Query、Lore Generator 和 Lorebook VCS 在手机上不增加任何内容（见[在手机上使用 Marginalia](../phone.md#extensions)）。Name generator、Name provider、Place provider、Gemma 4 tools fix 和 Google Gemini 没有自己的界面（Google Gemini 只是在模型对话框中增加一个提供方，手机上也有这个对话框），Chinese localization 则出现在手机菜单的语言选择器中。扩展通过 Admin 页面安装，而手机没有该页面。

<a id="extension-settings"></a>

## 扩展设置

带有设置的扩展会在 **Settings → Extension Settings**（*Settings* 页面的第三个标签页）中增加一个部分。这些设置属于你的账户，与 *Settings* 的其余内容一样，用它的 **Save** 按钮保存。

<a id="where-extension-data-is-kept"></a>

## 扩展数据保存在哪里

扩展把数据和它所属的数据放在一起——评价与故事的部分在一起，对话与书在一起，修订与世界设定书在一起——所以它包含在[数据库备份](../administration/database-backups.md)中。它是否也属于[书籍备份](../books/backups.md)和导出，请见各扩展自己的页面。

卸载扩展并不会删除它的数据：重新安装后数据会恢复。
