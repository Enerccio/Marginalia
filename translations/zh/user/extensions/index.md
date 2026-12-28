---
label: 扩展
order: 930
icon: plug
---

# 扩展

扩展可以在不改动应用本身的情况下，为 Marginalia 增添功能。Marginalia 自带三十个扩展：

| 扩展 | 功能 |
|---|---|
| [xAI Grok](grok.md) | 通过 xAI 自己的 API，将 xAI 的 Grok 模型作为推理提供方，并将推理过程与回答分开显示。 |
| [Arc Outline](arc-outline.md) | 在侧边栏中显示全书的故事弧及其章节和状态；模型可以为你写一条故事弧。 |
| [Anthropic Claude](anthropic.md) | 通过 Anthropic 自己的 API，将 Anthropic 的 Claude 模型作为推理提供方，并将思考摘要作为推理过程显示。 |
| [Audiobook](audiobook.md) | 借助语音服务器把一本书变成有声书：为旁白和每个角色各配一种声音，用工作室制作最终版本，并导出带章节标记的 mp3。[设置语音服务器](audiobook-server.md)。 |
| [Author's Note](authors-note.md) | 给模型的一条备注，会插入到这本书的每一次生成中。 |
| [Beta Readers](beta-readers.md) | 由你虚构的读者（人设），以及与他们就这本书展开的对话，可单独聊，也可群聊。 |
| [Book Description Generator](book-description-generator.md) | 用模型根据故事的某个范围写出书名和简介，通过“关于”标签页中的按钮使用。 |
| [Chapter Marker](chapter-marker.md) | 根据各部分中的 Markdown 标题，在故事大纲中显示章节标题。 |
| [Character Tracker](character-tracker.md) | 记录书中的角色及其关系，模型可以根据故事更新这些内容，并提供角色关系图。 |
| [Conlang Translator](conlang-translator.md) | 让角色的话语以你所描述的人造语言呈现，背后保留英文供模型使用，读者点击即可查看。 |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | 让函数调用在旧版 Gemma 4 模型上正常工作（这些模型的 API 要求工具结果使用另一种角色）；使用新版聊天模板时无需此扩展。 |
| [Google Gemini](google-genai.md) | 通过 Google 自己的 API，将 Google 的 Gemini 模型作为推理提供方，并将思考摘要作为推理过程显示。 |
| [Image Generator](image-generator.md) | 为故事的某个部分生成图像：由模型写提示词，ComfyUI 或 OpenAI 风格的图像 API 负责绘制，你可以重新生成并采纳。 |
| [Prompt History](prompt-history.md) | 在你的会话中（以及每次智能体运行中）保留最近发送给模型的 20 次请求，连同回答和推理过程，用于调试插件和检查提示词；可从“设置”→ Extension Settings 或智能体的控制台打开。 |
| [Prompt Inspector](prompt-inspector.md) | 显示一次生成所用的提示词，并在发送给模型之前先征求你的确认；可在故事的设置菜单中开启或关闭。 |
| [Instruction Exporter](instruction-exporter.md) | 将故事的指令、场景设定和角色复制到剪贴板。 |
| [Knowledge Tracker](knowledge-tracker.md) | 记录每个受追踪角色知道什么、不知道什么，并写入提示词，避免模型让角色拥有不该有的知识。 |
| [Lore Generator](lore-generator.md) | 用模型根据你已有的设定，写出设定集条目的内容。 |
| [Lore Updater](lore-updater.md) | 在一本书中管理设定条目的各个版本，随故事的变化而更新：各回合使用在其所在部分有效的版本，Lore 标签页可编辑该版本，模型可以阅读故事并提出新版本，也可以把某个版本写入条目。 |
| [Lorebook VCS](lorebook-vcs.md) | 设定集条目的修订历史。 |
| [Manga Generator](manga-generator.md) | 将故事的若干部分转换为包含页面和分格的漫画脚本，以及图像生成标签。 |
| [Tools for the model](tools.md) | 各生成器中的**工具**按钮：决定模型可以使用哪些工具套件（人名、地点），以及其中的哪些类别。 |
| [Name generator](name-generator.md) | 供模型直接使用、免去自己编造的名字：约 1270 份名字列表，以马尔可夫链的形式提供。 |
| [Name provider](name-provider.md) | 供模型挑选的真实姓名：约 100 个国家的名和姓，附原文拼写。 |
| [Place provider](place-provider.md) | 供模型查询的真实地点：城市、海、海湾、河流、山脉等，附坐标和所属国家，还能查询某地周边有什么以及两地之间的距离。 |
| [Real Language Translator](real-language-translator.md) | 让角色的话语以真实语言呈现（例如故事发生在日本时使用日语），背后保留英文供模型使用，读者点击即可查看。 |
| [Reviewer](reviewer.md) | 由模型撰写的故事各部分的评论，包括读者反应和批评意见。 |
| [Side Query](side-query.md) | 在故事旁边与模型就你的书展开对话。 |
| [Converter](sillytavern-converter.md) | 在故事旁显示一段 SillyTavern 聊天，以及模型据此准备的回合细节，用于把聊天改写成故事；或者显示旧书的各个部分（来自备份或这本书本身）及其指令，用于重新改写。 |
| [State Tracker](state-tracker.md) | 受追踪角色的当前状态（衣着、随身物品、手边的武器、伤势、情绪，或你自己定义的类别），写入提示词，让模型保持一致。 |
| [Story Notes](story-notes.md) | 侧边栏中由你自己的页面组成的小型维基（带标签和页面间的链接），用于记录情节、灵感和世界规则；情节向导和智能体可以读取并修改你允许的页面。 |
| [Storyboard](storyboard.md) | 将故事中的场景转换为脚本和短片段，并附上给视频模型的提示词，还可按顺序播放制作完成的视频。 |
| [Temporary NPCs](temporary-npcs.md) | 以名字加一段文字记录的次要角色，可对你所有的书、某个文件夹或某一本书保存，并带有一个复选框，用来把他们写入这本书各回合的提示词；Lore Generator 可以为你写出这些角色。 |
| [Read Aloud](tts-reader.md) | 在阅读器中用你设备的声音朗读已发布的书。 |
| [Chinese localization](chinese-localization.md) | 将简体中文作为用户界面的语言。 |

<a id="installing"></a>

## 安装

扩展由**管理员**为整个 Marginalia 安装统一安装，位置在 *Admin → Extensions*：
扩展是 JAR 文件，通过**加载扩展（.jar）**上传。详情请参见[管理扩展](../administration/extensions.md)。

安装完成后，每位用户都可以使用该扩展。在 Marginalia 运行期间加载的扩展，会出现在之后打开的窗口中：请关闭并重新打开书（或刷新页面）来查看。

!!!warning 使用匹配的版本
扩展与某一个 Marginalia 版本的用户界面相衔接。为其他版本构建的扩展可能无法工作，或破坏应用的部分功能。请使用与你的 Marginalia 版本一同提供的扩展。
!!!

上述扩展是 Marginalia 源代码（`marginalia/plugins`）的一部分，需要单独构建；
请参见[插件 README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)。

<a id="extensions-on-a-phone"></a>

## 手机上的扩展

[手机布局](../phone.md)有自己的一套类，因此扩展必须专门支持它。Arc Outline、Author's Note、Beta Readers、Chapter Marker、Character Tracker、Instruction Exporter 和 Reviewer 支持手机；Side Query、Lore Generator 和 Lorebook VCS 在手机上不会增加任何内容（参见[在手机上使用 Marginalia](../phone.md#extensions)）。Name generator、Name provider、Place provider、Gemma 4 tools fix 和 Google Gemini 没有自己的界面（Google Gemini 只是在模型对话框中增加一个提供方，手机上同样有该对话框），而 Chinese localization 位于手机菜单的语言选择器中。扩展要在管理页面中安装，
而手机上没有这个页面。

<a id="extension-settings"></a>

## 扩展设置

带有设置项的扩展，会在**设置 → Extension Settings**（*设置*页面的第三个标签页）中增加一个区块。
这些设置属于你的账户，与*设置*中的其他内容一样，通过其**保存**按钮保存。

<a id="where-extension-data-is-kept"></a>

## 扩展数据的存放位置

扩展会把数据与其所属的数据放在一起——评论跟随故事部分，对话跟随书，修订跟随设定集——因此这些数据会包含在[数据库备份](../administration/database-backups.md)中。
它们是否也包含在[书籍备份](../books/backups.md)和导出中，请参见各个扩展自己的页面。

卸载扩展不会删除它的数据：重新安装后数据会恢复。
