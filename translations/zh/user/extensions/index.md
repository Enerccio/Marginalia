---
label: 扩展
order: 930
icon: plug
---

# 扩展

扩展可以在不改动应用本身的情况下，为 Marginalia 增加功能。Marginalia 自带三十个扩展：

| 扩展 | 它添加了什么 |
|---|---|
| [xAI Grok](grok.md) | 把 xAI 的 Grok 模型作为推理提供方，通过 xAI 自己的 API 使用，推理过程与答案分开显示。 |
| [Arc Outline](arc-outline.md) | 在侧边栏中显示本书的故事弧及其章节和状态；模型可以为你撰写一条故事弧。 |
| [Anthropic Claude](anthropic.md) | 把 Anthropic 的 Claude 模型作为推理提供方，通过 Anthropic 自己的 API 使用，思考摘要显示为推理过程。 |
| [Audiobook](audiobook.md) | 借助语音服务器把一本书做成有声书：旁白和每个角色各有一个声音，有一个用于制作最终版本的工作室，可导出带章节标记的 mp3。[设置语音服务器](audiobook-server.md)。 |
| [Author's Note](authors-note.md) | 一条给模型的备注，会插入本书的每一次生成中。 |
| [Beta Readers](beta-readers.md) | 你虚构的读者（人设），以及与他们就这本书进行的聊天，可以单独聊，也可以群聊。 |
| [Book Description Generator](book-description-generator.md) | 用模型根据故事的某个范围写出本书的名称和简介，通过“关于”标签页的按钮使用。 |
| [Chapter Marker](chapter-marker.md) | 在故事大纲中显示章节标题，来自各部分中的 Markdown 标题。 |
| [Character Tracker](character-tracker.md) | 本书的角色及其关系，还有一张关系图。 |
| [Conlang Translator](conlang-translator.md) | 角色的话语用你描述的人造语言呈现，英文保留在背后供模型使用，读者点击即可查看。 |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | 让函数调用在旧版 Gemma 4 模型上正常工作，这些模型的 API 要求工具结果使用另一种角色；使用当前的聊天模板时不需要它。 |
| [Google Gemini](google-genai.md) | 把 Google 的 Gemini 模型作为推理提供方，通过 Google 自己的 API 使用，思考摘要显示为推理过程。 |
| [Image Generator](image-generator.md) | 为故事的某个部分生成图片：由模型写提示词，ComfyUI 或 OpenAI 风格的图片 API 负责绘制，你可以重新抽取并接受。 |
| [Prompt History](prompt-history.md) | 在你的会话中（以及每次智能体运行中）保存最近发送给模型的 20 个请求，连同答案和推理过程，用于调试插件和检查提示词；从“设置 → Extension Settings”或智能体的控制台打开。 |
| [Prompt Inspector](prompt-inspector.md) | 显示一次生成的提示词，并在发送给模型之前先询问；在故事的设置菜单中开启和关闭。 |
| [Instruction Exporter](instruction-exporter.md) | 把故事的指令、场景设置和角色复制到剪贴板。 |
| [Knowledge Tracker](knowledge-tracker.md) | 每个被追踪的角色知道什么、不知道什么，并写入提示词，使模型不再赋予角色不可能拥有的知识。 |
| [Lore Generator](lore-generator.md) | 用模型根据你已有的设定，写出世界书条目的内容。 |
| [Lore Updater](lore-updater.md) | 在一本书中，随着故事改变设定而为设定条目保存版本：各回合使用在其所处部分生效的版本，设定标签页可以编辑它，模型可以阅读故事并提出新版本，版本也可以写入条目。 |
| [Lorebook VCS](lorebook-vcs.md) | 世界书条目的修订历史。 |
| [Manga Generator](manga-generator.md) | 把故事的各个部分变成含页面和分格的漫画脚本，以及图片生成标签。 |
| [Tools for the model](tools.md) | 生成器的**工具**按钮：模型可以使用哪些工具套件（名称、地点），以及它们的哪些类别。 |
| [Name generator](name-generator.md) | 让模型使用现成的名称而不是自己编造：约 1270 个名称列表，以马尔可夫链的形式提供。 |
| [Name provider](name-provider.md) | 供模型挑选的真实名称：约 100 个国家的名和姓，带有原文拼写。 |
| [Place provider](place-provider.md) | 供模型查询的真实地点：城市、海、海湾、河流、山脉等，附有坐标和国家，可查询某地周围有什么以及两地之间的距离。 |
| [Real Language Translator](real-language-translator.md) | 角色的话语用真实的语言呈现（以日本为背景的故事用日语），英文保留在背后供模型使用，读者点击即可查看。 |
| [Reviewer](reviewer.md) | 由模型撰写的故事部分评论——读者反应、批评意见。 |
| [Side Query](side-query.md) | 在故事旁边，与模型就你的书进行聊天。 |
| [Converter](sillytavern-converter.md) | 在故事旁边放一个 SillyTavern 聊天，以及模型据此准备的回合细节，用于把聊天改写成故事；或者放一本旧书的各个部分（来自备份或书本身）及其指令，用于重新起草。 |
| [State Tracker](state-tracker.md) | 被追踪角色的当前状态（衣着、随身物品、手边的武器、伤势、情绪，或你自己的类别），写入提示词，使模型保持一致。 |
| [Story Notes](story-notes.md) | 侧边栏中由你自己的页面组成的小型维基（带标签，页面之间可以链接），用于情节、想法和世界规则；情节向导和智能体可以读取并修改你允许的页面。 |
| [Temporary NPCs](temporary-npcs.md) | 次要角色，由名称和一段文本组成，可用于你所有的书、某个文件夹或某一本书，并带有一个复选框，可把他们放进该书各回合的提示词；Lore Generator 可以撰写他们。 |
| [Read Aloud](tts-reader.md) | 在查看器中，用你设备的语音朗读已发布的书。 |
| [Chinese localization](chinese-localization.md) | 简体中文，作为用户界面的一种语言。 |

<a id="installing"></a>

## 安装

扩展由**管理员**为整个 Marginalia 安装，在 *Admin → Extensions* 中进行：它们是 JAR 文件，用**加载扩展（.jar）**上传。详情参见[管理扩展](../administration/extensions.md)。

安装之后，每个用户都可以使用该扩展。在 Marginalia 运行期间加载的扩展，会出现在之后打开的窗口中：关闭并重新打开一本书（或重新加载页面）即可看到它。

!!!warning 使用匹配的版本
扩展会挂接到某一个 Marginalia 版本的用户界面。为不同版本构建的扩展可能无法工作，或破坏应用的某些部分。请使用与你的 Marginalia 版本一同提供的扩展。
!!!

上面这些扩展属于 Marginalia 源代码的一部分（`marginalia/plugins`），需要单独构建；参见[插件 README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)。

<a id="extensions-on-a-phone"></a>

## 手机上的扩展

[手机布局](../phone.md)有自己的一套类，所以扩展必须支持它。Arc Outline、Author's Note、Beta Readers、Chapter Marker、Character Tracker、Instruction Exporter 和 Reviewer 支持；Side Query、Lore Generator 和 Lorebook VCS 在手机上不添加任何内容（参见[在手机上使用 Marginalia](../phone.md#extensions)）。Name generator、Name provider、Place provider、Gemma 4 tools fix 和 Google Gemini 没有自己的界面（Google Gemini 只是在模型对话框中增加一个提供方，手机上同样有这个对话框），而 Chinese localization 位于手机菜单的语言选择器中。扩展要从管理页面安装，手机上没有这个页面。

<a id="extension-settings"></a>

## 扩展设置

带有设置的扩展会在 **设置 → Extension Settings** 中添加一个部分（*设置*页面的第三个标签页）。这些设置属于你的账户，和*设置*的其余部分一样，用它的**保存**按钮保存。

<a id="where-extension-data-is-kept"></a>

## 扩展数据存放在哪里

扩展会把数据和它所属的数据放在一起——评论跟随故事部分，对话跟随书，修订跟随世界书——因此它们包含在[数据库备份](../administration/database-backups.md)中。是否也包含在[书籍备份](../books/backups.md)和导出中，请见各个扩展自己的页面。

卸载扩展不会删除它的数据：重新安装后数据就会回来。
