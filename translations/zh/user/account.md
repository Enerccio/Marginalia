---
label: 账户与设置
order: 920
icon: person
---

# 账户与设置

你在 Marginalia 中创建的所有内容都属于你的账户：书、设定集、标签、推理服务提供方、协议和设置。其他用户看不到它们（你[发布](books/publishing.md)的书除外），你也看不到他们的内容。

<a id="your-account"></a>

## 你的账户

工作区底部的按钮：

| 按钮 | |
|---|---|
| **Language** | 用户界面的语言，参见[语言](#language)。 |
| 太阳 / 月亮按钮 | 位于语言选项旁边：在深色主题和浅色主题之间切换，参见[主题](#theme)。 |
| **Change Password** | 修改你的密码、用户名和全名，见下文。 |
| **Logout** | 在本设备上退出登录。 |
| **Admin** | 仅供管理员使用，参见[系统管理](administration/index.md)。 |

<a id="changing-the-password"></a>

### 修改密码

**Change Password** 会打开一个对话框，其中包含 **Username**、**Full Name**、**Current Password**、**Password** 和 **Repeat password**：

- 每次修改都要输入**当前密码**（如果你的账户没有密码，则留空）；
- 要修改密码，请在两个密码字段中都输入新密码；
- 两个密码字段都留空，则只修改名称，密码保持不变；
- 勾选 **Log out everywhere else (other browsers and all saved logins)**，可以在不修改密码的情况下让你的账户在所有其他设备上退出登录，见下文；
- 用户名不能与其他账户的重复（仅大小写不同也不行），并且不能包含 `/ \ : * ? " < > |`，不能以点开头或结尾，也不能以 `-deleted` 结尾。修改用户名会连同你的文件一起迁移，并让你的账户在其他设备上退出登录。

点击 **OK** 保存。如果当前密码错误，则不会保存任何内容。

修改密码会使所有已保存的登录（*Save login*）失效，包括本设备在内的每台设备都是如此：它们必须用新密码重新登录。你此刻打开着的其他会话（另一台设备上仍显示着工作区的浏览器）也会被结束；只有你正在操作的这个会话会继续。如果某台设备丢失或你的密码泄露，修改密码即可让那台设备退出登录。

**Log out everywhere else** 无需设置新密码就能达到同样的效果：你账户的所有已保存登录都会被清除，其他所有打开的会话都会结束。当你在某处忘了退出登录时（例如在一台不属于你的电脑上），可以使用它。与此对话框中的其他修改一样，它需要你的当前密码。你当前所在的会话会保留，但它的已保存登录同样会被清除，因此这个浏览器下次也会要求输入密码。

由被结束的会话启动的生成（退出登录同样如此）会随之停止；代理（agent）会继续工作，你回来时可以看到它们的结果。

<a id="language"></a>

### 语言

按钮上方的 **Language** 选择框可以把用户界面切换为另一种语言。这个选择保存在你的账户中：页面会以新语言重新加载，你打开的其他页面（包括其他设备上的）也一样，下次登录时仍会使用它。登录界面本身始终使用默认语言。

列表中只包含已安装的语言。Marginalia 自带英语、日语、法语、西班牙语、德语、韩语和意大利语；管理员可以通过加载[扩展](extensions/index.md)来添加更多语言，例如[中文本地化](extensions/chinese-localization.md)。某种语言未翻译的文本会以英语显示。内置扩展自带日语、中文、法语、西班牙语、德语、韩语和意大利语的文本（中文文本在加载了中文本地化时显示）。日期按照该语言的习惯书写。翻译的只是界面，你的书及其文本不会被翻译。

![Language 选择框](../images/language-selector.png)

![日语界面的工作区](../images/ui-japanese.png)

<a id="theme"></a>

### 主题

**Language** 选择框旁边的按钮可以在深色主题（默认）和浅色主题之间切换用户界面。这个选择保存在你的账户中，下次在任何设备上登录时都会沿用；已在其他标签页中打开的页面会在重新加载后改变。图表和关系图在打开时采用当前主题的颜色。

![浅色主题下的工作区](../images/theme-light.png)

<a id="logging-in"></a>

### 登录

登录界面上的 **Save login** 可以让你在本设备上保持登录 30 天（在服务器上需要 HTTPS，参见[服务器（Docker）](getting-started/docker-server.md#https-and-reverse-proxy)）。**Logout** 会结束这一状态。

账户的密码可以为空；这样只需用户名即可登录。如果管理员清除了你忘记的密码，请以这种方式登录，并立即通过 **Change Password** 设置新密码。空密码对于在你自己电脑上运行的桌面应用很方便，但千万不要在别人能访问到的服务器上这样做。

<a id="settings"></a>

## 设置

**Settings** 标签页存放适用于你所有书的默认设置。

![Settings 标签页](../images/settings-defaults.png)

顶部有三个按钮：

- **Import Backup as New Book** - 从备份文件创建一本书，参见[书籍备份](books/backups.md#importing-a-backup-as-a-new-book)；
- **Discard Changes** - 丢弃未保存的更改，重新载入已保存的设置；
- **Save** - 保存设置。

!!!info 未保存的更改
设置不会自动保存。一旦你修改了某个字段（包括扩展的设置），顶部就会出现 *Unsaved changes*，其他标签页、**Admin** 和 **Logout** 会被锁定。点击 **Save** 或 **Discard Changes** 即可解锁。
!!!

### General Settings

| 字段 | |
|---|---|
| **Default Model** | 新书初始使用的[推理服务提供方](inference-providers.md)。 |
| **Default Protocol** | 新书初始使用的[协议](protocols.md)。 |
| **Default model for annotating**、**Default protocol for annotating** | 当你没有为某次运行另选模型时，用于[为某个段落添加批注](books/annotations.md#letting-a-model-annotate)的模型。留空则使用书的模型。 |
| **Backup Strategy** | 为没有自定策略的书自动进行[书籍备份](books/backups.md#automatic-backups)：*No Backups*、*After N Messages* 或 *After N Minutes*，数值填在旁边。 |
| **Versions kept per part** | 对你所有的书，[历史记录](books/version-history.md#how-many-versions-are-kept)为每个段落的文本保留多少个早期版本，除非文件夹、书或管理员设定了更严格的限制。留空表示此处不设限制；**0** 表示不保留历史记录。 |
| **Parts loaded at once in the story** | [故事](books/story-editor.md)和[阅读器](books/publishing.md)中同时保持加载的段落数量。故事从最后的段落开始加载，阅读器从你上次读到的位置（或最前面的段落）开始；前后的段落会随着滚动加载，离你较远的段落则会重新卸载。留空表示一次加载所有段落。 |
| **Daily goal: words written**、**Daily goal: minutes of editing** | [写作统计](books/statistics.md#the-daily-goal)日历所用的每日目标：你在所有书中亲自写下的字数和编辑的分钟数。留空表示不设目标。 |
| **Record writing statistics**、**Keep statistics for (months)** | 是否统计你的[写作统计](books/statistics.md#privacy-clearing-not-recording-keeping-less)数据，以及保留多少个月的数据（留空或 0 表示全部保留）。管理员可以为所有人关闭记录，并设定更短的保留时间。 |

*Default Model* 和 *Default Protocol* 仅在创建书时使用；修改它们不会改变已有的书。[Lore Generator](extensions/lore-generator.md) 扩展不隶属于任何书，它使用这两项进行生成。备份策略适用于所有未设置 *Per manuscript override* 的书，从它们下一个生成的段落起生效。
<a id="templates"></a>

### 模板

[书籍提示词](books/prompts.md)的默认值：

| 字段 | |
|---|---|
| **Prompt language** | 内置提示词所用的语言：英语（默认）、日语、法语、西班牙语、德语、意大利语、韩语，加载了[中文本地化](extensions/chinese-localization.md)时还可选中文。见下文的[提示词语言](#prompt-language)。 |
| **Master Template** | 提示词的整体框架，见[主模板](books/prompts.md#master-template)。 |
| **Point of View (POV)**、**Tense** | 叙述视角和时态。 |
| **Style** | 文风和语气的指引。 |
| **Default User Prompt** | 生成每个部分时发出的请求，见[用户提示词](books/prompts.md#user-prompt)。 |
| **Default Summary Prompt** | 生成[摘要](books/summaries.md#the-summary-prompt)时发出的请求。 |
| **Default Meta Summary Prompt** | 生成[元摘要](books/summaries.md#the-meta-summary-prompt)时发出的请求，元摘要用于合并多个摘要。 |
| **Redraft System Prompt**、**Redraft Prompt** | [重写](books/story-editor.md#redrafting-a-part)某个部分时的系统消息和最后一条消息，见[重写提示词](books/prompts.md#redraft-prompt)。 |
| **Annotate System Prompt**、**Annotate Prompt** | 让模型为某个部分[添加批注](books/annotations.md#letting-a-model-annotate)时，请求中的系统消息和最后一条消息，见[批注提示词](books/prompts.md#annotate-prompt)。 |
| **Annotate Instructions** | 模型批注时要留意的内容，适用于未作任何设置的书籍和文件夹，见[批注提示词](books/prompts.md#annotate-prompt)。 |
| **Impersonate Prompt** | 让模型代替你[起草下一轮的指示](books/story-editor.md#drafting-the-instructions)时发出的请求，见[代拟提示词](books/prompts.md#impersonate-prompt)。 |
| **Compaction prompt of agents** | 仅限可以使用[智能体](agents.md)的用户。当你对智能体执行 [`/compact`](agents.md#running-a-command-yourself)，而它们自己的压缩提示词为空时，向它们提出的要求；此处留空则使用管理员设置的提示词，若管理员未设置，则使用内置提示词。 |
| **Instructions of agents (agents.md)** | 仅限可以使用[智能体](agents.md)的用户。你给那些没有自己指示的智能体的指示，每次运行时都会添加到它们的提示词中。留空即没有指示。 |
| **Message to a URL when an agent needs you**、**Format of the message**、**Also when the application is open**、**Send a test message** | 仅限拥有 [*Notifications*](administration/permissions.md) 权限的用户（不限于使用[智能体](agents.md)的用户），位于 *General* 标签页，且须管理员允许。用于设置当你关闭了应用，而智能体提出问题、等待你、完成或失败时，把简短消息发送到哪里：见[当你不在时](agents.md#when-you-are-not-there)。 |
| **System prompt of agents** | 仅限可以使用[智能体](agents.md)的用户。当智能体自己的系统提示词为空时，告诉它们应扮演什么角色；此处留空则使用管理员设置的提示词，若管理员未设置，则使用内置提示词。这是纯文本，不是模板。 |

![Templates 标签页](../images/settings-templates.png)

对于可以使用智能体的用户，页面再往下是智能体的提示词：

![Templates 标签页中的智能体提示词](../images/settings-templates-agents.png)

每个字段在留空时会以灰色显示内置默认值，并带有提示弹窗，其中有 **Insert Default Template** 以及可用的[变量和宏](templates/index.md)。

<a id="prompt-language"></a>

#### 提示词语言

**Prompt language** 用于选择内置提示词的语言，也就是空字段所代表的内容（一旦选择另一种语言，灰色文字就会随之改变），因而也决定了在生成、摘要、重写、批注和代拟时发送给模型的内容。自带提示词的插件（Arc Outline、Beta Readers、Book Description Generator、Lore Generator、Manga Generator、SillyTavern Converter、Knowledge Tracker、Audiobook）以及智能体的提示词也遵循这一设置。它与界面语言相互独立：你可以用英语界面使用应用，同时发送日语提示词。模型在指示与故事使用同一种语言时遵循得最好，所以请选择你写书所用的语言。改变的只有内置提示词：你自己写的提示词，无论是在这里还是在某本书或某个文件夹中，都保持原样。[智能体](agents.md)按它自己的语言（智能体设置中的 *Language*）读取提示词和通知，而不是按这里的语言。

这些默认值会立即应用于**每一本相应字段为空的书**，而不仅仅是新书。如果某本书在其 *Prompts* 标签页中设置了自己的值，则保留该值。因此：

- 所有书共用的内容，在这里设置；
- 某一本书特有的内容，在它的 *Prompts* 标签页中设置；
- 清空某本书的字段，即可让它恢复使用 *Settings* 中的默认值。

<a id="styles"></a>

### 样式

书籍的文字样式，即各部分的文字在故事和阅读器中呈现的外观。此标签页列出应用自带且无法修改（标记为 *built in*）的 **Normal** 和 **Book** 样式，以及你自己的样式。选中一个样式即可在右侧编辑；列表下方的按钮有：

- **Duplicate** - 以所选样式为基础创建一个你自己的样式（内置样式也可以，这正是入门的方法），命名为 *... (copy)*，之后你可以重命名和修改它；
- **Delete** - 删除你自己的某个样式；内置样式无法删除；
- **Set as default** - 将该样式设为各书使用的样式，除非某本书在故事的设置菜单中[另选了样式](books/story-editor.md#text-styles)。默认样式在列表中标记为 *default*。
- **Export** 和 **Import** - 将所选样式保存为 `.style.json` 文件，以及把此类文件中的样式添加到你自己的样式中（保存设置后才会存储）。见[分享样式](books/styling-guide.md#share-a-style-export-and-import)。

[样式指南](books/styling-guide.md)逐一讲解了每个选项，并提供一个可下载的示例样式。

![Styles 标签页，选中了样式指南中的恐怖风格样式](../images/settings-styles.png)

对于你自己的样式，右侧表单包含 **Name**、复选框 **For exports (not offered for books)** 和两个标签页。一个样式要么用于书籍，要么用于导出：用于导出的样式会出现在[导出对话框](books/export.md#print-styles)中（应用自带四个，分别是 HTML、EPUB、PDF 和 Word 导出的外观），且不能设为书籍的默认样式；用于书籍的样式则不会出现在导出对话框中。列表中用 *(export)* 标记导出样式。

- **Options** - 分为几组：*Text*（字体、字号、行高、字母间距和单词间距、颜色、对齐方式、断词、段间距、段落的**首行缩进**以及标题后的**首字下沉**）、*Page*（居中显示的文字栏宽度，以及填充文字后方整个区域的**背景颜色**）、*Emphasis, links and code*（斜体、粗体文字和链接的颜色，代码的字体）、*Quotes*、*Headings*（字体、一级标题的字号、颜色、对齐方式、小型大写字母），以及 *Scene break*（`---`）的符号和颜色。每个输入框都可填任意 CSS 值（`1.1rem`、`#336699`、`var(--lumo-body-text-color)`）；留空则保持应用原有的外观。字体框提供常见的字体组合，也接受你自己填写的内容。
- **Custom CSS** - 你自己的 CSS，添加在上述选项之后，并只在该样式内部生效，因此你写的规则只作用于使用此样式的文字：`.chat-message-markdown p { text-indent: 1.5em !important; }` 会让段落缩进，单独的声明（`font-size: 1.2rem;`）则应用于全部文字。其下方的 **Generated CSS** 显示由各选项生成的样式表（只读）。花括号 `{ }` 必须成对匹配，否则样式不会被保存。

![某个样式的 Custom CSS 标签页](../images/settings-styles-css.png)

表单下方的 **Preview** 以该样式显示一段示例文字，并随你的输入实时反映每一处改动。

与其他标签页一样，Styles 标签页通过设置中的 **Save** 保存，**Discard Changes** 也会丢弃它的改动：复制、编辑、删除和设置默认样式都只改变工作副本，只要执行其中任何一项操作，*Unsaved changes*（以及锁定标志）就会出现。保存时，没有名称的样式或花括号不匹配的自定义 CSS 会被拒绝。
<a id="exports"></a>

### 导出

每种文件格式导出时使用的设置：凡是有内容可设置的格式，在此标签页中都有对应的一节（**Plain text**、**Markdown**、**HTML**、**Word**、**PDF**、**EPUB**、**Markdown with front matter**、**Obsidian vault**；点击名称即可展开）。

- **Print style**（HTML、Word、PDF 和 EPUB，即带有字体和颜色的格式）：[导出对话框](books/export.md)为该格式预先选中的样式。起初是应用为该格式自带的外观（**HTML page**、**PDF book**……）；列表中包含各种[导出样式](#styles)，既有内置的，也有你自己的。选择另一个样式后，该格式每次都会用它导出，除非你在对话框中为某一次导出更改了选择。
- **Front matter**（Markdown with front matter 和 Obsidian vault）：位于文件开头的 YAML 区块，可使用 `{{title}}`、`{{author}}`、`{{language}}` 和 `{{exportDate}}`。留空则使用默认区块。
- **Title page**（除供其他工具使用的格式外的所有格式；Obsidian vault 将它放在书籍的笔记中）：扉页的模板，是一个输出 Markdown 的 Handlebars 模板，可使用 `{{title}}` 和 `{{author}}`（输入框中的信息图标会列出它们）。留空则使用默认模板：书名作为标题，其下以斜体显示作者。信息弹出框中的 **Fill default** 可让你从默认模板开始修改。
- **Authorship statement**（除 SillyTavern 聊天外的所有格式）：导出时勾选复选框 *Include authorship statement* 后添加到末尾的文字，可使用 `{{title}}`、`{{author}}`、`{{totalWords}}`、`{{writtenWords}}`、`{{generatedWords}}`、`{{writtenPercent}}`、`{{generatedPercent}}` 和 `{{models}}`（以逗号分隔的模型列表，没有模型时为空）。留空则使用默认文字。

这些是你个人的版本：书籍或文件夹可以有自己的版本，参见[扉页模板](books/export.md#title-page-template)。此标签页通过设置的 **Save** 保存，**Discard Changes** 则会丢弃其中的更改，与其他标签页相同。无效的模板在保存时会被拒绝。你在 Styles 标签页中创建的样式，保存后即可在这里选择。

![“导出”标签页，已展开 HTML 一节](../images/settings-exports.png)

<a id="tags"></a>

### 标签

此表格列出你的所有标签（即你为书籍、设定集和设定集条目添加的标签），以及每个标签关联的对象数量。点击列标题可按该列排序。与其他标签页不同，这里的操作立即生效：它不属于未保存的更改，也没有需要保存的内容。

![“标签”标签页](../images/settings-tags.png)

| 按钮 | |
|---|---|
| **Rename**（铅笔图标） | 询问标签的新名称；所有对象都会以新名称保留该标签。 |
| **Delete**（垃圾桶图标） | 要求确认，然后删除该标签，并将它从所有带有它的对象上移除。 |

如果新名称是另一个标签的名称（比较名称时不区分大小写），重命名会使两个标签变得相同，因此系统会询问你是否要**合并**它们。Merge 会把带有被重命名标签的所有内容转到已有标签下，并删除被重命名的标签；同时带有两者的对象，最终只保留一个已有标签。若选择 Cancel，则不做任何更改，标签保留原来的名称。

![询问是否合并两个标签](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### 键盘快捷键

这里设置[故事编辑器快捷键](books/story-editor.md#keyboard-shortcuts)所用的按键（它们在电脑上的故事编辑器中有效，[手机布局](phone.md)中没有快捷键）。表格列出每个操作及其按键，也包括[扩展](extensions/index.md)带来的操作，以及书籍列表的 [Organise](books/folders.md#organise) 窗口中各按钮的按键。故事的设置菜单、段落部分的菜单以及其文本右键菜单中的每一项，在这里都是一个操作（大多数在你指定之前没有按键），菜单会在该项旁边显示按键。

| 按钮 | |
|---|---|
| **Record** | 按下新的组合键（先按修饰键或同时按下均可，例如 `Ctrl+Shift+K`）；点击其他任何位置则取消。 |
| **Reset to default** | 将该操作恢复为默认按键。 |
| **Clear** | 该操作不设按键。 |

红色提示会指出以下按键：两个操作共用的按键、浏览器保留给自己使用的按键（`Ctrl+N`、`Ctrl+T`、`Ctrl+W` 等，页面永远收不到它们），以及 `Alt` 加字母的组合（在某些键盘上会输入字符，例如 macOS）。不含 `Ctrl`、`Alt` 或 `Meta` 的按键，只有在没有任何文本框获得焦点时才起作用。按键与其他设置一样通过 **Save** 保存，并立即在已打开的故事中生效。

![设置中的键盘快捷键](../images/settings-shortcuts.png)

<a id="notifications"></a>

### 通知

模型完成工作时由浏览器发出的桌面通知，这样在它工作时你可以离开该浏览器标签页。此标签页包含复选框 **Use desktop notifications**、下述按钮，以及会发出通知的项目列表：

- **Story generation**、**Annotate with AI**、**Annotate with AI (automatic)**、**Redraft**、**Redraft (automatic)**、**Draft Instructions**、**Summary**、**Resummarize all summaries** 和 **Help assistant**，以及[扩展](extensions/index.md)添加的项目，这些项目以扩展名开头（*Reviewer: generate a review*、*Lore Generator: generate lore*、*Image Generator: generate the image*、*Arc Outline: generate chapters*……）。标有 *(automatic)* 的 *Manga Generator* 项目是它的连续模式。
- 标有 *(automatic)* 的项目是书籍自行启动的运行，即生成之后的[自动批注](books/story-editor.md)以及随后的重写。它们与你自己打开的对话框分开选择：如果勾选了 **Annotate with AI** 而未勾选 **Annotate with AI (automatic)**，自动批注就不会发出通知；如果只勾选了自动项目，则只有自动批注会发出通知。
- 以错误结束的运行同样会通知（*… failed*），你自己停止的运行则不会。

该复选框为你的账户开启通知，并启用两个按钮。**Register this browser** 向浏览器请求权限（由这次点击触发）；按钮下方的一行文字说明此浏览器的状态：已允许、已阻止（请在浏览器的网站设置中允许），或尚未询问。权限属于浏览器，而不属于你的账户：每个你想接收通知的浏览器或设备都需要注册一次，而复选框和列表在所有地方都相同。**Send a test notification** 会立即显示一条通知，即使页面正处于前台。

**Filter** 输入框按名称缩小列表范围，**Check shown** 和 **Uncheck shown** 只作用于当前显示的项目，其他项目保持原样。只有当你没有在看该页面时（处于另一个浏览器标签页，或窗口不在前台），才会显示通知；点击通知会回到该页面。

通知需要 `https://` 地址或 `localhost`：对于你网络中某台服务器的普通 `http://` 地址，浏览器不提供通知功能，此标签页会说明这一点。被浏览器置于休眠状态的浏览器标签页（通常发生在手机上）也无法显示通知。此标签页与其他标签页一样，通过设置的 **Save** 保存。

<a id="phrase-watch-list"></a>

### 短语监视列表

你的[短语监视列表](books/annotations.md#watching-for-phrases)，每本书都会使用它（文件夹和书籍会添加各自的列表）；以及**批注模板**，它的条目和文件夹、书籍的条目从这些模板中选用：模板规定了找到某个短语时批注的内容、批注类型，以及是否将批注提供给模型。与其他标签页一样，通过设置的 **Save** 保存。

![设置中的短语监视列表](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### API 密钥

供程序和脚本通过 HTTP API（`/api/v1`）使用 Marginalia 的密钥：程序在请求头 `Authorization: Bearer <key>` 中发送密钥，就能在你的书中做你能做的事。只有管理员和拥有 [*API access*](administration/permissions.md) 权限的用户可用；没有该权限时，此标签页会提示这一点。

![API 密钥标签页](../images/settings-api-keys.png)

![新密钥，仅显示一次](../images/api-key-created.png)

**New API key** 会要求填写 **Name**（说明是什么在使用这个密钥，这样你就知道该撤销哪一个）、**Access** 以及何时 **Expires**（若干天后过期，留空则永不过期）。访问权限可以任意组合：

| 访问权限 | |
|---|---|
| **Read** | 你的书和文件夹，以及只做读取的命令。 |
| **Write** | 所有命令，包括会修改或删除内容的命令；包含 *Read*。 |
| **Update the installation** | 仅限管理员：安装实例的[更新](administration/updates.md)（查看状态、查看日志、启动更新）。 |
| **Manage the extensions** | 仅限管理员：安装、更新、停止和移除[扩展](administration/extensions.md)。 |

每个密钥都可以读取 Marginalia 的版本号。只给密钥授予其程序所需的权限：安装插件的脚本只需要 *Manage the extensions*，这样的密钥无法触碰你的书。当密钥所有者不再是管理员时，该密钥的更新和扩展权限即失效；其他访问权限保持不变。

密钥只在创建后显示一次：请当场复制，Marginalia 只保存它的指纹，无法再次显示。列表中会显示你的密钥，包括每个密钥的开头部分、创建时间、过期时间和最后一次使用时间；垃圾桶按钮会**撤销**密钥，使用它的程序会立即失去访问权限。笔形按钮用于**编辑**密钥：名称、访问权限以及距过期的天数（留空：永不过期；剩余天数会预先填好，已过期的密钥会保持原有的过期状态，除非你输入新的天数）。密钥本身保持不变，因此使用它的程序会以新的访问权限继续工作。密钥过期时，或管理员收回权限时，密钥也会停止工作。密钥在你创建、编辑或撤销时即已保存，而不是通过设置的 **Save** 保存。

**API 页面**：在浏览器中打开你的 Marginalia 的 `/api/v1/`（例如 `https://marginalia.example.org/api/v1/`），即可查看每个调用、它的参数和返回结果。把密钥粘贴到顶部的 **API key** 中：页面随后还会列出该密钥可以运行的所有命令及各自的参数，点击 **Try it out** → **Execute** 即可用该密钥发送调用并显示返回结果。这些调用是真实的：命令会修改你的书，更新会重启服务器。页面只在标签页打开期间保留密钥，绝不写入磁盘。

书的列表会说明每本书位于哪个[文件夹](books/folders.md)（文件夹的名称和路径），文件夹列表则显示它们的嵌套关系以及各自包含哪些书。在 [About 标签页](books/managing-books.md#the-about-tab)上勾选了 **Only in the extended API** 的书，不会出现在这两个列表中，除非程序请求列出全部书（`?all`）；程序仍然可以通过它的 uuid 对其进行操作。

面向开发者的调用说明见[开发者手册](../developer/api.md)。

<a id="extension-settings"></a>

### 扩展设置

已安装[扩展](extensions/index.md)的设置，每个扩展占一节（例如 *Reviewer Settings* 和 *SideQuery Settings*）。它们通过同一个 **Save** 按钮保存。如果没有安装任何带设置项的扩展，此标签页为空。

![显示 Lore Generator 设置的扩展设置标签页](../images/settings-extensions.png)
