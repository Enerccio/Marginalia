---
label: 管理书籍
order: 100
---

# 管理书籍
<a id="the-book-list"></a>

## 书籍列表

**Books** 标签页列出你的书。其他用户的书不会显示。列表一次只显示一个[文件夹](folders.md)，当前文件夹的子文件夹排在其中的书上方；在顶层，如果还没有建立任何文件夹，它就是你所有书的列表。

![Books 标签页](../../images/books.png)

| 列 | |
|---|---|
| **Name** | 书名。 |
| **Tags** | 书的标签。 |
| **Created** | 书的创建时间。 |
| **Last Modified** | 书最后一次修改的时间。 |

列表按 *Last Modified* 排序，最新的在前。点击列标题可按该列排序；如果对多列排序，列表会按这些列依次排序。

标题下面的那一行用于筛选列表：

- **Name** - 书名以输入文字*开头*的书。用 `*` 作通配符：`*dragon` 会找出书名中任意位置含有“dragon”的所有书。
- **Tags** - 带有*全部*所选标签的书。

筛选行末尾的刷新按钮会重新载入列表。

每一行都有几个按钮：星标把书设为[收藏](folders.md#favorites)，钢笔打开书，**Move to folder** 把书放进[文件夹](folders.md)，克隆按钮为书制作副本，垃圾桶按钮删除书。页眉上有 **New folder**、**Manage** 菜单（**Organise**，即用来[移动和复制](folders.md#organise)书与文件夹的窗口，以及 **Tag books**、**Statistics** 和 **Mass changes** 子菜单），还有 **Import**，它用你手头的文件创建一本新书（见[导入书籍](#importing-a-book)）。

<a id="a-book-is-open-in-one-window"></a>

### 一本书只在一个窗口中打开

一本书同一时间只能在一个窗口中打开，浏览器的不同标签页、其他浏览器和手机也都算在内。当你打开一本已经在别处打开的书时，Marginalia 会说明它从什么时候起就开着，并询问是否 **Open here**：选择后，书在这里打开，另一处的窗口随即关闭，并说明原因（如果那边正在生成某个部分，询问中会指明这一点，**Open here** 会停止生成；已经写出的内容会保留）。**Cancel** 则让书留在原处。当你登录、Marginalia 打开你上次打开的书时，它不会从别的窗口把书抢过来：它会让书保持关闭，并告诉你书在哪里。已关闭的标签页或已关机的设备上的窗口不会一直占着书：**Open here** 会立即接管。

<a id="advanced-search"></a>

### 高级搜索

**Search**（位于页眉中 **Manage** 旁边；在手机上是页眉中的放大镜）会打开一个窗口，能按比筛选行更多的条件查找书。填写你想检查的项目，其余留空，然后按 **Search**（或在文本框中按 Enter）：

| 字段 | 查找……的书 |
| ----- | -------------- |
| **Name** | 书名包含该文字（`*` 是通配符）。 |
| **Tags to include** | 带有这些标签：*All of the tags*（全部标签）或 *Any of the tags*（任一标签），在字段旁选择。 |
| **Tags to exclude** | 不带这些标签：选 *Any of the tags* 时，只要带有其中至少一个标签的书就会被排除；选 *All of the tags* 时，只有带齐全部标签的书才会被排除。 |
| **Created from / to**、**Modified from / to** | 创建时间或最后修改时间在该范围内；*to* 日期当天也包括在内。 |
| **Number of parts from / to** | 所有分支中的部分总数在该范围内（回收站中的部分不计）。 |
| **Text** | 有某个部分包含该文本中的每一个词。词语、`"phrases"` 和 `*` 的用法与[故事内搜索](story-editor.md#searching-the-story)相同。 |
| **Include versions** | 关闭（默认）：只搜索各部分的当前文本；开启：某个部分的早期版本含有这些词时，这本书也会被找到，见[版本历史](version-history.md#searching-the-old-text)。 |
| **Search in all branches** | 关闭（默认）：只在书当前所在的分支中搜索文本（即打开书时看到的故事）；开启：在所有分支的部分中搜索。 |

书必须通过你填写的每一项检查。找到的书连同标签列在下方，最近修改的在前；点击列标题可对它们排序。文件夹按钮会打开一本书（书的窗口叠在搜索窗口之上，因此关闭书就回到搜索结果）。**Clear** 清空各字段。

![书籍的高级搜索](../../images/book-search-advanced.png)

<a id="cloning-a-book"></a>

### 克隆书籍

克隆按钮会询问新书的 **Name**（默认是原书名加上 *(Copy)*），并带有复选框 **Only current branch**，默认勾选。新书是一本独立的书，它会得到：

![克隆书籍](../../images/book-clone.png)

- 书的设置（简介、语言、提示词、视角、时态、风格、备份设置）、扩展保存在书中的数据，以及标签；
- 相同的 **Model**、**Protocol** 和 **lorebook**。lorebook 是*链接*过来的，而不是复制的：对它的修改在两本书中都会体现；
- 故事，其中的部分及其摘要和图片都是自己的副本。勾选 **Only current branch** 时，只复制从开头到[活动分支](branches-and-story-tree.md)末尾的部分；不勾选时复制所有分支。

克隆出的书开始自己的[版本历史](version-history.md#backups-copies-and-the-trash)（每个部分一个版本）；原书的历史不会复制。

即使原书已经发布，克隆出的书也是未发布的。原书保持不变。克隆出的书放在与原书相同的[文件夹](folders.md)中。

<a id="tagging-many-books-at-once"></a>

### 一次给多本书加标签

**Tag books**（在页眉的 **Manage** 菜单中）打开一个窗口，无需逐一打开书，就能给多本书加上某个标签，或从它们上面去掉。选择 **Tag**（或输入一个新标签后按 Enter），列表会显示每本书及其标签；带有所选标签的书排在前面，并高亮显示该标签。每一行有一个 **+** 按钮，把标签加到该书上；还有一个 **-** 按钮，把标签去掉。要对多本书做同样的操作，勾选它们的复选框（标题行中的框会全选），然后使用底部的 **Apply the tag to the checked** 或 **Remove the tag from the checked**。代理正在处理的书会变灰：它处于锁定状态，在运行暂停或停止之前无法勾选或更改。同一个窗口还可以给[知识书及其条目](../lorebooks/lorebooks.md#tagging-many-at-once)加标签。

![给书加标签](../../images/multi-tag-books.png)

<a id="changing-the-model-and-protocol-of-many-books"></a>

### 批量更改多本书的模型和协议

**Manage** 菜单的 **Mass changes** 子菜单中有 **Mass Change Model/Protocol** 一项。它打开一个窗口，无需逐一打开书，就能为多本书设置同一个 **Model** 和/或同一个 **Protocol**。某个框留空时（显示 *Do not replace*），书的这一项保持不变：只选模型，就只更改模型而保留协议。表格按书名列出当前[文件夹](folders.md)中的书，以及它们现在的模型和协议；**Include subfolders** 会加上其下各级文件夹中的书。在 **Name** 下的筛选框中输入文字可缩小列表范围，勾选要更改的书（标题行中的框会勾选所有显示出来的书），然后按 **Replace and exit**。被筛选条件隐藏的书会取消勾选，因此只有你看得到的书会被更改。代理正在处理的书会变灰：它处于锁定状态，在运行暂停或停止之前无法勾选或更改。

![批量更改多本书的模型和协议](../../images/mass-change-model-protocol.png)

同一菜单中的 **Mass Change Language** 以同样的方式处理书的 **Language**：选择语言，筛选并勾选书，按 **Replace and exit**。表格显示每本书现在的语言，包括它从所在文件夹继承的语言（见[语言](folders.md#language)）。

![批量更改多本书的语言](../../images/mass-change-language.png)

**Mass Change Only in the Extended API** 一项为多本书设置[仅在扩展 API 中](#the-about-tab)这个复选框：勾选它，书就不会出现在 [HTTP API](../account.md#api-keys) 的书籍列表中；取消勾选则重新列出。然后筛选并勾选书，按 **Replace and exit**。表格显示每本书现在的设置。

<a id="renaming-many-books"></a>

### 批量重命名多本书

**Mass Rename** 一项一次性重命名勾选的书。先选择方式：

| 方式 | 作用 |
|---|---|
| **Add prefix** | 把 **Text to add** 加在书名前面。 |
| **Add postfix** | 把 **Text to add** 加在书名后面。 |
| **Find and replace** | 把书名中每一处 **Find** 的内容替换为 **Replace with**（留空则删除）。输入的文字按原样匹配，而不是当作模式；**Case sensitive** 默认关闭。 |
| **Number the books** | 给书编号：**Name pattern** 就是新书名，其中 `{name}` 代表当前书名，`{n}` 代表编号，例如 `{name} {n}`、`{n}. {name}` 或 `Chapter {n}`。第一本勾选的书使用 **Start at** 的值，之后每一本增加一个 **Step**，**Digits** 用零把编号补足位数（`007`）。 |

![给所有文件夹中的书编号](../../images/mass-rename.png)

在你输入时，**New name** 列会显示每本勾选的书将得到的名称，所以请先核对，再按 **Rename**。编号按列表中的顺序（按书名）依次计算勾选的书。新书名开头和结尾的空格会被去掉。在以下情况下不会重命名任何书，窗口也保持打开：缺少某项文字、模式中没有 `{n}`、没有任何书名会改变，或某个书名最终会变为空。筛选、**Include subfolders** 和锁定的书的处理方式与其他批量更改相同。

**Tag books** 和 **Tag folders** 一项以同样的方式处理当前文件夹中的书或文件夹。
<a id="creating-a-book"></a>

## 创建书籍

1. 点击 **Add Book**。
2. 输入名称并确认。

新书会放入列表当前显示的[文件夹](folders.md)，导入的书籍也是如此。它会立即打开。如果你在 *Settings* 选项卡中设置过 **Default Model** 和 **Default Protocol**（见[账户与设置](../account.md)），新书会以它们作为初始值；否则请在生成之前到 *About* 选项卡中选择。

<a id="importing-a-book"></a>

### 导入书籍

列表顶部的 **Import**（在手机上是文件按钮）会打开一个窗口，凡是可以用来创建新书的内容都在这里导入。
选择 **Source**；名称下方的说明文字、可接受的文件和选项会随之变化：

| Source | 上传内容 | 选项 |
|---|---|---|
| **Import from archive** | 一个由 `.md` 文件组成的 `.zip`，每个文件对应一个段落部分，见[导入到书中](story-editor.md#importing-into-the-book) | 无 |
| **Import from SillyTavern** | 一个或多个 `.jsonl` 聊天记录，见[下文](#importing-from-sillytavern) | 合并用户和助手的消息 |
| **Import from LM Studio** | 一个或多个对话，见[下文](#importing-from-lm-studio) | 合并用户和助手的消息 |
| **Import from a document** | 单个文件形式的手稿（Word、LibreOffice、RTF、Markdown、纯文本、EPUB），见[下文](#importing-a-finished-manuscript) | 每部分字数、章节的标题级别 |
| **Import from an Obsidian vault** | 一个库（vault）的 `.zip`，见[下文](#from-an-obsidian-vault-or-a-scrivener-project) | 同上 |
| **Import from a Scrivener project** | 一个 `.scriv` 项目的 `.zip`，见[下文](#from-an-obsidian-vault-or-a-scrivener-project) | 同上 |

上传文件，给书起个名字（名称会根据文件名、文档标题或聊天中的角色自动填入；如果留空，书会命名为 *New book*），然后点击 **Import**。带有 **Stop** 按钮的进度窗口会显示正在保存的各个部分；中途停止时，已经保存的内容会保留。所选来源无法读取的文件会被拒绝并显示警告，其他已上传的文件不受影响。

在某本书的设置菜单（⚙）中也能打开同一个窗口，它会把这些部分添加到该书中你指定的位置，见[导入到书中](story-editor.md#importing-into-the-book)。

![导入窗口中的各种来源](../../images/import-source.png)

![将一个文本文件压缩包导入为新书](../../images/archive-upload.png)

<a id="importing-a-finished-manuscript"></a>

### 导入已完成的手稿

如果你已经有一份现成的草稿，请选择 **Import from a document** 并上传文件：`.docx`（Word）、`.odt`（LibreOffice、OpenOffice）、`.rtf`（富文本，来自写字板、文本编辑或其他任何程序）、`.md`（单个 Markdown 文件）、`.txt`（纯文本）或 `.epub`（电子书）。文本会成为新书的各个部分，并全部标记为由你撰写（导入内容在[统计](statistics.md)中不计为写作量，部分的历史记录中会显示 *Import from a document*）。

- **章节。** 使用 *Heading*（标题）样式的段落（在 Markdown 文件中是 `#` 标题）会开始一个新章节，每一章都以它的标题开头（一个部分中的第一个标题就是它的章节标题，与[导出](export.md)时一致）。**Chapters start at heading level** 用来指定哪些标题算作章节标题：即你所选的级别以及更高的级别（默认选中文档中最高的那一级）；更低级别的标题会作为小标题保留在正文中。没有任何标题的文档视为一章。文档的 *Title*（标题样式）不会作为正文导入，而是用作书名（在 Markdown 文件中，则是顶部文件头里的 `title:`，或位于各个 `##` 章节之前的唯一一个 `#` 标题）。纯文本文件没有标题样式，因此单独成行且内容为 `Chapter 12`、`Part IV: The Return`、`Book two` 或 `Prologue`（也包括 `Epilogue`、`Interlude`、`Preface`、`Foreword`、`Afterword`）的行会开始一个章节；这种情况下无需选择标题级别。
- **Words per part。** 文本会在段落之间切分成大约这么多字的部分（默认为 1000），切分点选在最接近该数字的段落边界上。一个部分绝不会同时包含上一章的结尾和下一章的开头，章节也不会被无谓地切开：如果章节末尾剩下的内容不足该数字的一半，就会并入前一部分，因此长度不超过该数字一倍半的章节会作为一个部分。比该数字更长的段落不会被切开。
- 名称下方有一行文字，告诉你这次导入会生成多少章节、字数和部分；更改选项时它会随之更新。
- **文本文件的段落。** 段落之间以空行分隔，段落内的各行会连接起来（按固定列宽换行的文本会合并为一个段落）；如果文件中没有空行，则每一行就是一个段落。Markdown 文件会按原样保留，在空行、标题和代码块处切分；使用 Windows-1252 而非 UTF-8 编码的文本也能读取。
- **格式。** 斜体和粗体会保留（转为 Markdown 的 `*italic*`、`**bold**`）；其余格式（字体、字号、对齐方式）、图片、页眉和页脚、脚注、批注以及修订记录中已删除的文字都不会导入。表格按单元格逐个读取。

![导入一个 Word 文档，切分为每部分约 500 字](../../images/document-import.png)

旧版的 `.doc` 文件需要先另存为 `.docx`、`.odt` 或 `.rtf`。

**EPUB** 会按照它的阅读顺序逐页读取。页面中的标题（`h1` 到 `h6`）即为章节；没有标题但在电子书目录中有名称的页面，会以该名称作为标题。封面、目录、脚注以及注音文字（ruby）的读音会被略去，电子书的标题用作书名。受 DRM 保护的书无法读取。

<a id="from-an-obsidian-vault-or-a-scrivener-project"></a>

#### 从 Obsidian 库或 Scrivener 项目导入

两者都是文件夹，所以请先把文件夹压缩成 zip（在 Mac 上使用访达中的 **Compress**；Scrivener 的 `.scriv` 也是一个文件夹），然后上传 `.zip`。选项与导入文档时相同。

- **Obsidian 库。** 每篇笔记（`.md`）都是一章，以笔记名（或其文件头中的 `title:`）命名，按路径顺序排列，其中的数字按数值大小比较（`Chapter 2` 排在 `Chapter 10` 之前）。文件夹是位于其笔记之上的一级，笔记内部的标题则低于笔记自身的标题。链接 `[[Note|text]]` 会变成其文字；嵌入内容（前面带有 `!` 的 `[[file]]`）、注释 `%%...%%`、块 ID 以及标注块（callout）的标记会被移除；高亮 `==text==` 变为普通文本。隐藏文件夹（`.obsidian`、`.trash`）、附件和没有文字的笔记会被跳过。如果库中有不属于故事的笔记，请在压缩之前删除它们。
- **Scrivener 项目。** 导入的是手稿（装订栏中的 *Draft* 文件夹，支持 Scrivener 2 和 3），而不是资料、废纸篓或未设为 *included in compile*（包含在编译中）的文档。文件夹，或下面还有子文档的文档，会成为一个标题（它在装订栏中的深度就是标题级别，它的名称就是标题文字）；如果一个文件夹里只有文档，这些文档就是它的各个场景，依次排列，彼此之间以场景分隔符隔开（它们的名称不会使用）。直接位于手稿根目录下，或位于包含其他文件夹的文件夹中的文档，则是带有自身标题的一章。项目名称用作书名。

无论使用哪种来源，导入完成后（即使是你中途停止的）新书都会打开，并且 [**Import finished**](story-editor.md#after-an-import) 窗口会提供两项操作：为各部分撰写摘要，以及让代理整理设定笔记。

<a id="importing-from-sillytavern"></a>

### 从 SillyTavern 导入

要继续你在 [SillyTavern](https://github.com/SillyTavern/SillyTavern) 中开始的角色扮演或故事，请使用 **Import → Import from SillyTavern**。在 SillyTavern 中导出聊天记录（*Manage chat files*，或直接从 `data/<user>/chats/<character>/` 中取出 `.jsonl` 文件），然后：

1. 上传**一个或多个** `.jsonl` 聊天记录。不是 SillyTavern 聊天记录的文件会被拒绝，其他文件保留。
2. 给书起个名字（会根据第一个聊天记录中的角色自动填入）。
3. 如果希望每一轮对话成为一个部分，请勾选 **Merge user and assistant messages into one part**：用户的消息（连续的多条消息会以一个空行连接）成为该部分的 *instructions*，其后的回答成为它的正文。如果不勾选，每条消息都单独成为一个部分，消息内容就是该部分的正文，这样书读起来和原来的聊天一样。
4. 点击 **Import**。带有 **Stop** 按钮的进度窗口会显示正在保存的各个部分；中途停止时，已经保存的内容会保留。

![导入 SillyTavern 聊天记录](../../images/sillytavern-import.png)

当你在 SillyTavern 中创建*分支（branch）*或*检查点（checkpoint）*时，它会复制聊天记录，因此同一个故事的多个聊天记录有着相同的开头。把它们一起上传，Marginalia 会找出共同的消息并只保存一份：这些聊天记录会成为同一棵树上的不同分支，你可以在[树状视图](story-editor.md)中浏览。一条消息的各个 *swipes*（备选回答）会成为同级部分，书打开时定位在最后写入的那个聊天记录的末尾（以其最后一条消息的日期为准）。开头第一条消息不同的聊天记录，会成为彼此独立的起始部分。隐藏（系统）消息会被跳过，空的 swipes 也是如此。回答的推理内容和模型名称会随该部分一起保存。

<a id="importing-from-lm-studio"></a>

### 从 LM Studio 导入

要继续你在 [LM Studio](https://lmstudio.ai) 中进行过的对话，请使用 **Import → Import from LM Studio**。
LM Studio 将每个对话保存为一个 `<number>.conversation.json` 文件，位于你的用户主目录下的 `.lmstudio/conversations` 文件夹中（在 Windows 上是 `%USERPROFILE%\.lmstudio\conversations`）。操作方式与[从 SillyTavern 导入](#importing-from-sillytavern)类似：

1. 上传**一个或多个**对话。不是 LM Studio 对话的文件会被拒绝，其他文件保留。
2. 给书起个名字（会自动填入对话名称；如果对话没有名称，则填入文件名）。
3. 勾选 **Merge user and assistant messages into one part** 可让每一轮对话成为一个部分（你的消息是该部分的 *instructions*）；不勾选则每条消息单独成为一个部分。
4. 点击 **Import**。

![从 LM Studio 导入的窗口，已上传一个对话](../../images/lmstudio-import.png)

LM Studio 为一条消息保留的各个版本（你重新生成过的回答、你编辑过的文字）会成为同级部分，书打开时定位在当时显示的那个版本上；开头相同的多个对话会合并成一棵树。推理模型的思考内容会作为该部分的推理内容保存，同时保存模型名称。对话的系统提示词、工具调用和附件不会导入。

要从备份文件创建一本书，请使用 *Settings* 选项卡中的 **Import Backup as New Book**，见[书籍备份](backups.md#importing-a-backup-as-a-new-book)。
<a id="the-about-tab"></a>

## “关于”选项卡

![书籍的“关于”选项卡](../../images/book-about.png)

| 字段 | |
|---|---|
| **Name** | 书籍的名称。 |
| **Tags** | 用于对书籍分类以及触发[设定集](../lorebooks/entries.md)的标签。输入文字即可选择已有标签或创建新标签。 |
| **Description** | 这本书讲的是什么。可在提示词模板中作为书籍简介使用。 |
| **Language** | 书籍写作所用的语言。用于在书籍阅读样式和[查看器](publishing.md)中对正文自动断词；它不会改变模型写出的内容。留空表示*继承*：采用该书上层最近一个设置了语言的[文件夹](folders.md#language)的语言，若没有则为英语；此时框中会显示是哪种语言以及来自何处。 |
| **Model** | 撰写这本书的[推理服务提供方](../inference-providers.md)。 |
| **Protocols** | 包含生成设置的[协议](../protocols.md)。 |
| **Versions kept per part** | [历史记录](version-history.md)为每个段落的正文保留多少个早期版本。留空表示*继承*：框中的灰色数字就是实际生效的上限，下方一行说明它由哪个文件夹、您的设置还是管理员设定。**0** 表示不保留历史记录。 |
| **Published** | 允许其他用户阅读这本书，参见[发布与查看器](publishing.md)。勾选后，复选框下方会显示这本书的读者链接（`<address of Marginalia>/view/<book ID>`）；复制它并发送给读者即可。 |
| **Show the images to readers** | 默认勾选。已发布书籍的读者可以看到各段落的图片；取消勾选则只向他们显示文字。您自己始终能看到自己的图片。 |
| **Only in the extended API** | 默认不勾选。使用 [HTTP API](../account.md#api-keys) 的程序只有在请求全部书籍时，才会在书籍列表中看到这本书；它们仍可凭其 uuid 对它进行操作。适用于不希望脚本默认选取的书籍，例如草稿或已归档的书籍。 |

更改会在您输入时自动保存。

下面是只读的统计数字：

| | |
|---|---|
| **Total Word Count**、**Total Token Count** | 书中所有分支的全部段落。 |
| **Active Branch Word Count**、**Active Branch Token Count** | 仅[当前分支](branches-and-story-tree.md)中的段落。 |
| **Authorship of the branch** | 点击 **Calculate**：显示当前分支的字词中有百分之多少是您写的、百分之多少是模型生成的，以及字词数量。该结果根据每个段落的[版本历史](version-history.md)计算得出，因此长篇书籍需要一些时间；历史记录已关闭的段落，则与模型最初生成的文本进行比较。参见[高亮显示生成的文本](story-editor.md#highlighting-generated-text)。 |

书籍需要有模型和协议才能生成内容。缺少它们时，生成会停止，并提示 *Book is missing model.* 或
*Book is missing protocol.*

<a id="deleting-a-book"></a>

## 删除书籍

点击书籍列表中的回收站按钮并确认。这本书就会从您的列表中消失。

当有任务正在处理某本书时，它不会被删除：正在生成某个段落、正在进行批量摘要、翻译、重写或批注
窗口处于打开状态，或者这本书在另一个窗口中打开着。此时 Marginalia 会说明是什么造成了阻碍（*This is in use: ...*）；请等它完成或
将其停止，然后再次删除。当另一个窗口或某个运行中的任务正在处理这本书时，向书中恢复[备份](backups.md)也同样如此。

已删除的书籍不会立即从数据库中移除。在管理员使用[清理](../administration/cleanup.md)功能将它们连同所有段落
一并移除之前，您可以从[回收站](../trash.md)选项卡中找回书籍。在那之后，数据仍保留在
[数据库备份](../administration/database-backups.md)中。书籍自身的[备份](backups.md)是文件，会保留在
原处。
