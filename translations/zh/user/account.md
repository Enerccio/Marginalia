---
label: 账户与设置
order: 920
icon: person
---

# 账户与设置

你在 Marginalia 中创建的一切都属于你的账户：书籍、设定集、标签、推理服务提供方、协议和设置。其他用户看不到它们（你[发布](books/publishing.md)的书除外），你也看不到他们的。

<a id="your-account"></a>

## 你的账户

工作区底部的按钮：

| 按钮 | |
|---|---|
| **Language** | 用户界面的语言，参见[语言](#language)。 |
| 太阳 / 月亮按钮 | 位于语言旁边：在深色主题和浅色主题之间切换，参见[主题](#theme)。 |
| **Change Password** | 修改你的密码、用户名和全名，见下文。 |
| **Logout** | 在此设备上退出登录。 |
| **Admin** | 仅管理员可见，参见[管理](administration/index.md)。 |

<a id="changing-the-password"></a>

### 修改密码

**Change Password** 会打开一个对话框，其中有你的 **Username**、**Full Name**、**Current Password**、**Password** 和 **Repeat password**：

- 任何修改都需要输入你的**当前密码**（如果你的账户没有密码，则留空）；
- 要修改密码，请在两个密码栏中输入新密码；
- 两个密码栏都留空，则只修改名称，保留原密码；
- 勾选 **Log out everywhere else (other browsers and all saved logins)**，可以在不修改密码的情况下让你的账户在其他所有设备上退出登录，见下文；
- 用户名不能与其他账户重复，仅大小写不同也不行；不能包含 `/ \ : * ? " < > |`，不能以点开头或结尾，也不能以 `-deleted` 结尾。修改用户名时，你的文件会随之迁移，你的账户也会在其他设备上退出登录。

点击 **OK** 保存。如果当前密码错误，则不会保存任何内容。

修改密码会使所有已保存的登录（*Save login*）失效，包括此设备在内的每台设备都需要用新密码重新登录。你此刻打开着的其他会话（例如另一台设备上仍显示着工作区的浏览器）也会被结束，只有你当前正在使用的会话会继续。如果某台设备丢失或密码泄露，修改密码即可让那台设备退出登录。

**Log out everywhere else** 的作用相同，但不需要设置新密码：你账户的所有已保存登录都会被清除，所有其他打开的会话都会结束。当你在某处忘了退出登录时（例如在不属于你的电脑上），可以使用它。和此对话框中的其他修改一样，它需要你的当前密码。你当前所在的会话会保留，但它的已保存登录也会被清除，因此这个浏览器下次同样会要求输入密码。

由被结束的会话启动的生成（退出登录也算结束会话）会随之停止；代理则会继续工作，你回来时就能看到它们的成果。

<a id="language"></a>

### 语言

按钮上方的 **Language** 选择框可以把用户界面切换为其他语言。你的选择会保存在账户中：页面会以新语言重新加载，你打开的其他页面（包括其他设备上的）也一样，下次登录时仍会沿用。登录界面本身始终使用默认语言。

列表中只包含已安装的语言。Marginalia 自带英语、日语、法语、西班牙语、德语、韩语和意大利语；管理员可以通过加载[扩展](extensions/index.md)添加更多语言，例如[中文本地化](extensions/chinese-localization.md)。某种语言未翻译的文字会以英语显示。随附的扩展自带日语、中文、法语、西班牙语、德语、韩语和意大利语的文字（中文文字在加载中文本地化后显示）。日期会按照该语言的习惯书写。你的书籍及其文字不会被翻译，翻译的只是界面。

![Language 选择框](../images/language-selector.png)

![日语界面的工作区](../images/ui-japanese.png)

<a id="theme"></a>

### 主题

**Language** 选择框旁边的按钮可以在深色主题（默认）和浅色主题之间切换用户界面。你的选择会保存在账户中，下次在任何设备上登录时都会沿用；已在其他标签页中打开的页面，重新加载后才会改变。图表和关系图在打开时会采用当前主题的配色。

![浅色主题下的工作区](../images/theme-light.png)

<a id="logging-in"></a>

### 登录

登录界面上的 **Save login** 会让你在此设备上保持登录 30 天（在服务器上使用时需要 HTTPS，参见[服务器（Docker）](getting-started/docker-server.md#https-and-reverse-proxy)）。**Logout** 会结束这一登录状态。

账户可以使用空密码，此时只需用户名即可登录。如果管理员清除了你忘记的密码，请用这种方式登录，并立即通过 **Change Password** 设置新密码。空密码对于你自己电脑上的桌面应用很方便，但千万不要在其他人能访问的服务器上这样做。

<a id="settings"></a>

## 设置

**Settings** 标签页中是适用于你所有书籍的默认设置。

![Settings 标签页](../images/settings-defaults.png)

顶部有三个按钮：

- **Import Backup as New Book** - 从备份文件创建一本书，参见[书籍备份](books/backups.md#importing-a-backup-as-a-new-book)；
- **Discard Changes** - 丢弃未保存的更改，重新载入已保存的设置；
- **Save** - 保存设置。

!!!info 未保存的更改
设置不会自动保存。只要你改动了任一字段（包括扩展的设置），顶部就会出现 *Unsaved changes*，同时其他标签页、**Admin** 和 **Logout** 会被锁定。点击 **Save** 或 **Discard Changes** 即可解锁。
!!!

<a id="general-settings"></a>

### 常规设置

| 字段 | |
|---|---|
| **Default Model** | 新书初始使用的[推理服务提供方](inference-providers.md)。 |
| **Default Protocol** | 新书初始使用的[协议](protocols.md)。 |
| **Default model for annotating**、**Default protocol for annotating** | 当你没有为某次运行另选模型时，用来[为段落添加批注](books/annotations.md#letting-a-model-annotate)的模型。留空则使用该书的模型。 |
| **Backup Strategy** | 为没有单独备份策略的书籍自动进行[书籍备份](books/backups.md#automatic-backups)：*No Backups*、*After N Messages* 或 *After N Minutes*，旁边填写数值。 |
| **Versions kept per part** | 对于你的所有书籍，[历史记录](books/version-history.md#how-many-versions-are-kept)为每个段落的文字保留多少个早期版本；文件夹、书籍或管理员设有更严格的限制时除外。留空表示此处不设限制；**0** 表示不保留历史记录。 |
| **Parts loaded at once in the story** | [故事](books/story-editor.md)和[阅读器](books/publishing.md)同时保持载入的段落数量。故事从最后几个段落开始，阅读器从你上次读到的位置（或最前面的段落）开始；前后的段落会在你滚动时载入，离你较远的段落则会重新卸载。留空表示一次载入所有段落。 |
| **Minutes a paused run waits** | 你在[运行面板](books/story-editor.md#the-panel-of-the-runs)中暂停的运行（[生成段落后的后续操作](books/story-editor.md#what-follows-a-generated-part)、规划器的 **Write automatically**），如果你没有按 **Resume**，它在执行下一步之前会等待多久。默认为 15；**0** 表示一直等到你恢复运行。 |
| **Daily goal: words written**、**Daily goal: minutes of editing** | [写作统计](books/statistics.md#the-daily-goal)日历中的每日目标：你亲手写下的字数和编辑的分钟数，按你的所有书籍合计。留空表示不设目标。 |
| **Record writing statistics**、**Keep statistics for (months)** | 是否统计你的[写作统计](books/statistics.md#privacy-clearing-not-recording-keeping-less)数据，以及保留多少个月（留空或 0：全部保留）。管理员可以为所有人关闭记录，也可以设定更短的保留时间。 |

*Default Model* 和 *Default Protocol* 仅在创建书籍时使用；修改它们不会改变已有的书籍。[Lore Generator](extensions/lore-generator.md) 扩展没有所属的书籍，使用这两项进行生成。备份策略适用于所有未启用 *Per manuscript override* 的书籍，从它们下一次生成段落时起生效。
<a id="templates"></a>

### 模板

[书籍提示词](books/prompts.md)的默认值：

| 字段 | |
|---|---|
| **Prompt language** | 内置提示词所用的语言：英语（默认）、日语、法语、西班牙语、德语、意大利语、韩语，以及在加载了[中文本地化](extensions/chinese-localization.md)时的中文。参见下文的[提示词语言](#prompt-language)。 |
| **Master Template** | 提示词的整体框架，参见[主模板](books/prompts.md#master-template)。 |
| **Point of View (POV)**、**Tense** | 叙事视角和时态。 |
| **Style** | 关于文风和语气的指引。 |
| **Default User Prompt** | 生成每个部分时发出的请求，参见[用户提示词](books/prompts.md#user-prompt)。 |
| **Default Summary Prompt** | 生成[摘要](books/summaries.md#the-summary-prompt)时发出的请求。 |
| **Default Meta Summary Prompt** | 生成[元摘要](books/summaries.md#the-meta-summary-prompt)（即合并多个摘要）时发出的请求。 |
| **Redraft System Prompt**、**Redraft Prompt** | 对某个部分进行[重新起草](books/story-editor.md#redrafting-a-part)时的系统消息和最后一条消息，参见[重新起草提示词](books/prompts.md#redraft-prompt)。 |
| **Annotate System Prompt**、**Annotate Prompt** | 请模型为某个部分[添加批注](books/annotations.md#letting-a-model-annotate)时的系统消息和最后一条消息，参见[批注提示词](books/prompts.md#annotate-prompt)。 |
| **Annotate Instructions** | 模型在添加批注时要留意什么，适用于未作任何设置的书籍和文件夹，参见[批注提示词](books/prompts.md#annotate-prompt)。 |
| **Impersonate Prompt** | 请模型代替你为下一回合[起草指令](books/story-editor.md#drafting-the-instructions)时发出的请求，参见[代拟提示词](books/prompts.md#impersonate-prompt)。 |
| **Compaction prompt of agents** | 仅对可以使用[智能体](agents.md)的用户显示。当你对智能体执行 [`/compact`](agents.md#running-a-command-yourself) 时，如果它自己的压缩提示词为空，就用这里的内容向它提出要求；此处留空则使用管理员设置的提示词，管理员也未设置时使用内置提示词。 |
| **Instructions of agents (agents.md)** | 仅对可以使用[智能体](agents.md)的用户显示。这是你给那些没有自带指令的智能体的指令，每次运行时都会添加到它们的提示词中。留空即表示没有。 |
| **Message to a URL when an agent needs you**、**Format of the message**、**Also when the application is open**、**Send a test message** | 仅对拥有 [*Notifications*](administration/permissions.md) 权限的用户显示（并非只要能使用[智能体](agents.md)就可以），位于 *General* 标签页中，且须经管理员允许。用于设定当智能体提出问题、等你回应、完成任务或运行失败，而你又没有打开应用时，将简短消息发送到哪里：参见[当你不在时](agents.md#when-you-are-not-there)。 |
| **System prompt of agents** | 仅对可以使用[智能体](agents.md)的用户显示。当智能体自己的系统提示词为空时，用这里的内容告诉它应当扮演什么角色；此处留空则使用管理员设置的提示词，管理员也未设置时使用内置提示词。这是纯文本，不是模板。 |

![Templates 标签页](../images/settings-templates.png)

对于可以使用智能体的用户，再往下是智能体的提示词：

![Templates 标签页中的智能体提示词](../images/settings-templates-agents.png)

每个字段在留空时会以灰色显示内置的默认内容，并带有提示弹窗，其中提供
**Insert Default Template** 以及可用的[变量和宏](templates/index.md)。

<a id="prompt-language"></a>

#### 提示词语言

**Prompt language** 用于选择内置提示词的语言，也就是空字段所代表的内容（一旦选择另一种语言，灰色文字会立即随之改变），
因而也决定了在生成正文、摘要、重新起草、批注和代拟时发送给模型的内容。自带提示词的插件（Arc Outline、Beta Readers、Book Description Generator、
Lore Generator、Manga Generator、SillyTavern Converter、Knowledge Tracker、Audiobook）以及智能体的提示词也同样跟随这一设置。
它与界面语言相互独立：你可以用英文界面使用应用，同时发送日语提示词。
当指令使用与故事相同的语言时，模型遵循得最好，所以请选择你写书所用的语言。改变的只有内置提示词：
你自己写的提示词，无论写在这里还是某本书或某个文件夹中，都保持原样。[智能体](agents.md)
则用它自己的语言（智能体设置中的 *Language*）来读取提示词和通知，而不是这里选择的语言。

这些默认值会立即应用于**所有对应字段为空的书籍**，而不仅仅是新书。如果某本书在它的 *Prompts* 标签页中
设置了自己的值，则保留该值。因此：

- 所有书籍共用的内容，在这里设置；
- 某本书特有的内容，在这本书的 *Prompts* 标签页中设置；
- 清空书中的某个字段，即可让它恢复使用 *Settings* 中的默认值。

<a id="styles"></a>

### 样式

书籍的文本样式，决定各部分的文字在故事视图和阅读器中呈现的外观。该标签页列出了应用自带且不可修改的
**Normal** 和 **Book** 样式（标有 *built in*），以及你自己的样式。
选中一个样式即可在右侧编辑；列表下方的按钮有：

- **Duplicate** - 以所选样式为基础创建一个你自己的样式（内置样式也可以，这正是入门的方法），名称为
  *... (copy)*，之后你可以重命名和修改它；
- **Delete** - 删除你自己的样式；内置样式无法删除；
- **Set as default** - 将该样式设为书籍默认使用的样式，除非某本书在故事的设置菜单中[另选了样式](books/story-editor.md#text-styles)。
  默认样式在列表中标有 *default*。
- **Export** 和 **Import** - 将所选样式保存为 `.style.json` 文件，或将此类文件中的样式添加到你自己的样式中（保存设置之前
  不会存储）。参见[分享样式](books/styling-guide.md#share-a-style-export-and-import)。

[样式指南](books/styling-guide.md)逐一讲解了每个选项，并提供一个可下载的示例样式。

![Styles 标签页，其中选中了样式指南中的恐怖风格样式](../images/settings-styles.png)

对于你自己的样式，右侧的表单包含 **Name**、复选框 **For exports (not offered for books)** 和两个标签页。一个样式
要么用于书籍，要么用于导出：用于导出的样式会出现在[导出对话框](books/export.md#print-styles)中（应用自带
四个，分别是 HTML、EPUB、PDF 和 Word 导出的外观），且不能设为书籍的默认样式；而用于书籍的样式不会出现在
导出对话框中。列表中用 *(export)* 标记导出样式。

- **Options** - 分组排列：*Text*（字体、字号、行高、字间距和词间距、颜色、对齐方式、断字、段落间距、
  段落的**首行缩进**以及标题后的**首字下沉**），*Page*（居中的文本栏宽度，以及填满文字背后整个区域的
  **背景颜色**），*Emphasis, links and code*（斜体、粗体文字和链接的颜色，代码的字体），
  *Quotes*，*Headings*（字体、一级标题的字号、颜色、对齐方式、小型大写字母），以及 *Scene break*（`---`）的
  符号和颜色。输入框可以填写任意 CSS 值（`1.1rem`、`#336699`、`var(--lumo-body-text-color)`）；留空则
  沿用应用的外观。字体输入框提供常见的字体组合，也接受你自己填写的内容。
- **Custom CSS** - 你自己编写的 CSS，添加在各选项之后，并限定在该样式内部生效，因此你写的规则只作用于
  使用此样式的文字：`.chat-message-markdown p { text-indent: 1.5em !important; }` 会让段落缩进，单纯的声明
  （`font-size: 1.2rem;`）则应用于全部文字。下方的 **Generated CSS** 显示由各选项生成的样式表（只读）。
  花括号 `{ }` 必须成对匹配，否则样式无法保存。

![某个样式的 Custom CSS 标签页](../images/settings-styles-css.png)

表单下方的 **Preview** 以该样式显示一段示例文字，并随你的输入实时更新。

与其他标签页一样，Styles 标签页通过设置中的 **Save** 保存，**Discard Changes** 也会一并丢弃其中的改动：
复制、编辑、删除和设为默认都只是改动工作副本，只要执行其中任何一项操作，就会出现 *Unsaved changes*（以及
锁定状态）。保存时，没有名称的样式，或花括号不匹配的自定义 CSS，都会被拒绝。
<a id="exports"></a>

### 导出

各种文件格式导出时使用的设置：凡是有内容可设置的格式，在此标签页中都有一个对应的分区（**Plain text**、**Markdown**、**HTML**、
**Word**、**PDF**、**EPUB**、**Markdown with front matter**、**Obsidian vault**；点击名称即可展开）。

- **Print style**（HTML、Word、PDF 和 EPUB，即带有字体和颜色的格式）——[导出对话框](books/export.md)为该格式预先选中的样式。初始值是应用为该格式自带的外观（**HTML page**、**PDF book**……）；列表中包含[导出样式](#styles)，既有内置的，也有你自己的。选择另一个样式后，该格式每次都会用它导出，除非你在对话框中为某一次导出更改选择。
- **Front matter**（Markdown with front matter 和 Obsidian vault）——位于文件开头的 YAML 块，可使用 `{{title}}`、`{{author}}`、
  `{{language}}` 和 `{{exportDate}}`。留空则使用默认的块。
- **Title page**（除面向其他工具的格式以外的所有格式；Obsidian vault 将它放在书籍的笔记中）——扉页的模板，是一个生成 Markdown 的 Handlebars 模板，可使用 `{{title}}` 和
  `{{author}}`（字段中的信息图标会列出它们）。留空则使用默认模板：书名作为标题，下方是斜体的作者名。
  信息弹出框中的 **Fill default** 可让你从默认模板开始修改。
- **Authorship statement**（除 SillyTavern 聊天以外的所有格式）——勾选导出中的复选框 *Include authorship statement* 时添加在末尾的文字：`{{title}}`、`{{author}}`、`{{totalWords}}`、`{{writtenWords}}`、`{{generatedWords}}`、`{{writtenPercent}}`、
  `{{generatedPercent}}` 和 `{{models}}`（以逗号分隔的模型列表，没有模型时为空）。留空则使用默认文字。

这些是你个人的版本：书籍或文件夹可以有自己的版本，参见[扉页模板](books/export.md#title-page-template)。此标签页通过设置中的 **Save** 保存，**Discard Changes** 会丢弃其中的更改，与其他标签页一样。无效的模板在保存时会被拒绝。你在 Styles 标签页中创建的样式，保存之后即可在这里选择。

![Exports 标签页，HTML 分区已展开](../images/settings-exports.png)

<a id="tags"></a>

### 标签

列出你所有标签（你给书籍、设定集和设定集条目添加的那些）的表格，并显示每个标签关联的对象数量。点击列标题可按该列排序。与其他标签页不同，这里的操作立即生效：它不属于未保存的更改，也没有什么需要保存。

![Tags 标签页](../images/settings-tags.png)

| 按钮 | |
|---|---|
| **Rename**（铅笔） | 询问标签的新名称；所有对象都会保留该标签，并使用新名称。 |
| **Delete**（垃圾桶） | 请求确认后删除该标签，并从所有带有它的对象上移除。 |

如果新名称与另一个标签的名称相同（比较名称时不区分大小写），重命名会使两个标签变成同一个，因此系统会询问你是否要**合并**它们。合并会把带有被重命名标签的所有内容转到已有标签上，并删除被重命名的标签；同时带有两者的对象，最终只保留一个已有标签。如果取消，则什么都不会改变，标签保留原来的名称。

![询问是否合并两个标签](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### 键盘快捷键

[故事编辑器快捷键](books/story-editor.md#keyboard-shortcuts)所用的按键（它们在电脑上的故事编辑器中有效，[手机布局](phone.md)没有快捷键）。
表格列出了每个操作及其按键，包括[扩展](extensions/index.md)带来的操作，以及书籍列表的 [Organise](books/folders.md#organise) 窗口中各按钮的按键。故事设置菜单、段落菜单及其正文右键菜单中的每一项，在这里都是一个操作（大多数在你为其指定之前没有按键），菜单会在对应项旁边显示按键。

| 按钮 | |
|---|---|
| **Record** | 按下新的组合键（先按修饰键或同时按下，例如 `Ctrl+Shift+K`）；点击其他任意位置即取消。 |
| **Reset to default** | 将该操作恢复为默认按键。 |
| **Clear** | 该操作不设按键。 |

红色提示会指出以下几种情况：两个操作共用的按键；浏览器保留给自己使用的按键（`Ctrl+N`、`Ctrl+T`、`Ctrl+W` 等，页面永远收不到它们）；以及 `Alt` 加字母（在某些键盘上会输入字符，例如 macOS）。不含
`Ctrl`、`Alt` 或 `Meta` 的按键，只有在没有任何文本框获得焦点时才起作用。按键与其他设置一样通过 **Save** 保存，并立即在已打开的故事中生效。

![设置中的 Keyboard shortcuts](../images/settings-shortcuts.png)

<a id="notifications"></a>

### 通知

当模型完成工作时，浏览器会发出桌面通知，这样你就可以在它工作时离开该浏览器标签页。此标签页包含复选框
**Use desktop notifications**、下文所述的按钮，以及一份会发出通知的项目列表：

- **Story generation**、**Annotate with AI**、**Annotate with AI (automatic)**、**Redraft**、**Redraft (automatic)**、**Draft Instructions**、
  **Summary**、**Resummarize all summaries** 和 **Help assistant**，以及[扩展](extensions/index.md)添加的项目，这些项目以扩展命名
  （*Reviewer: generate a review*、*Lore Generator: generate lore*、*Image Generator: generate the image*、*Arc Outline: generate chapters*……）。
  标有 *(automatic)* 的 *Manga Generator* 项目是它的连续模式。
- 标有 *(automatic)* 的项目是书籍自行启动的任务，即生成之后的[自动批注](books/story-editor.md)以及随后的重写。它们与你自己打开对话框执行的操作分开选择：如果勾选了 **Annotate with AI** 而未勾选
  **Annotate with AI (automatic)**，自动批注不会发出通知；如果只勾选了自动项目，则只有自动批注会发出通知。
- 以错误结束的任务同样会发出通知（*… failed*），你自己停止的任务则不会。

该复选框为你的账户开启通知，并启用两个按钮。**Register this browser** 会向浏览器请求权限（由这次点击触发）；按钮下方的一行文字显示此浏览器的状态：已允许、已阻止（请在浏览器的网站设置中允许），或尚未询问。权限属于浏览器，而不属于你的账户：你希望接收通知的每个浏览器或设备都需要注册一次，而复选框和列表在所有地方都是相同的。**Send a test notification** 会立即显示一条通知，即使页面正处于前台。

**Filter** 字段按名称筛选列表，**Check shown** 和 **Uncheck shown** 只作用于当前显示的项目，其他项目保持原样。只有当你没有在看该页面时（停留在另一个标签页，或窗口不在前台），才会显示通知；点击通知即可回到页面。

通知需要 `https://` 地址或 `localhost`：对于你网络中某台服务器的普通 `http://` 地址，浏览器不提供通知功能，此标签页也会说明这一点。被浏览器置于休眠状态的标签页（通常发生在手机上）也无法显示通知。此标签页与其他标签页一样，通过设置中的
**Save** 保存。

<a id="phrase-watch-list"></a>

### 短语监视列表

你的[短语监视列表](books/annotations.md#watching-for-phrases)，所有书籍都会使用它（文件夹和书籍可以添加各自的条目）；以及供其条目和文件夹、书籍的条目选用的**批注模板**：它决定找到某个短语时批注写什么内容、属于什么类型，以及是否提供给模型。与其他标签页一样，通过设置中的 **Save** 保存。

![设置中的短语监视列表](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### API 密钥

供程序和脚本通过 HTTP API（`/api/v1`）使用 Marginalia 的密钥：程序在请求头 `Authorization: Bearer <key>` 中发送密钥，就能在你的书中做你能做的事。仅限管理员和拥有 [*API access*](administration/permissions.md) 权限的用户使用；如果管理员向所有用户开放了 API，则人人可用。没有权限时，该标签页会给出提示。管理员也可以关闭 API 密钥功能（**Admin → API access**），此时标签页同样会给出提示。

![API 密钥标签页](../images/settings-api-keys.png)

![新密钥，只显示一次](../images/api-key-created.png)

**New API key** 会要求你填写 **Name**（什么程序在用这个密钥，方便你知道该撤销哪一个）、**Access**（访问权限），以及密钥何时 **Expires**（过期：填写天数，留空则永不过期）。访问权限可以任意组合以下几项：

| 访问权限 | |
|---|---|
| **Read** | 你的书和文件夹，以及只做读取的命令。 |
| **Write** | 所有命令，包括会修改或删除内容的命令；包含 *Read*。 |
| **Update the installation** | 仅限管理员：本安装的[更新](administration/updates.md)（查看状态、查看日志、启动更新）。 |
| **Manage the extensions** | 仅限管理员：安装、更新、停用和移除[扩展](administration/extensions.md)。 |

每个密钥都可以读取 Marginalia 的版本号。只给密钥授予其程序所需的权限：安装插件的脚本只需要 *Manage the extensions*，这样的密钥无法触碰你的书。当密钥的所有者不再是管理员时，该密钥的更新和扩展权限随即失效；其他访问权限保持不变。

密钥只在创建后立即显示一次：请当场复制，Marginalia 只保存它的指纹，无法再次显示。列表会显示你的密钥，包括每个密钥的开头部分、创建时间、过期时间和上次使用时间；垃圾桶按钮用于**撤销**密钥，使用它的程序会立即失去访问权限。笔形按钮用于**编辑**密钥：名称、访问权限和距过期的天数（留空表示永不过期；剩余天数会预先填好，已过期的密钥会保持原来的过期状态，除非你输入新的天数）。密钥本身不变，因此使用它的程序会直接按新的访问权限继续工作。密钥过期或管理员收回权限时，它也会失效。密钥在你创建、编辑或撤销时即已保存，无需点击设置中的 **Save**。

<a id="devices"></a>

#### 设备

当管理员提供**设备登录**功能时（**Admin → API access**），程序或设备无需密钥即可登录：

1. 它会显示一个类似 `WDJB-MJHT` 的代码，以及一个指向本 Marginalia 的链接。
2. 打开该链接（如有要求，请先登录），或在此标签页中点击 **Connect a device** 并输入代码。
3. 核对设备名称，然后点击 **Approve**（或 **Deny**）。

**Pair a device** 则改为显示一个二维码：带摄像头的设备扫描后会自动获得批准，无需输入任何代码。请保持窗口打开，直到它提示设备已连接。如果其中的地址是 `localhost`，请将其改为设备能够访问到的地址（本机在你网络中的地址，或服务器的公网地址）。该二维码只能使用一次，且仅在窗口打开期间有效。

![配对设备：设备可访问的地址和供扫描的二维码](../images/api-pair-device.png)

设备可以读取和写入，但永远不能更新本安装或管理扩展。它会和你的密钥列在一起，撤销方式也相同；它会一直保持登录状态（自行续期令牌），直到你将其撤销、管理员关闭设备登录功能，或者它闲置的时间达到管理员设定的期限。

**API 页面**：在浏览器中打开你的 Marginalia 的 `/api/v1/`（例如 `https://marginalia.example.org/api/v1/`），即可查看所有调用及其参数和返回结果。将密钥粘贴到页面顶部的 **API key** 中，页面还会列出该密钥可以运行的所有命令及各自的参数；点击 **Try it out** → **Execute** 会用该密钥发送调用并显示返回结果。这些调用是真实执行的：命令会修改你的书，更新会重启服务器。页面仅在标签页打开期间保留密钥，绝不写入磁盘。

书籍列表会注明每本书所在的[文件夹](books/folders.md)（名称和路径），文件夹列表则显示它们的嵌套关系以及各自包含哪些书。如果某本书在其 [About 标签页](books/managing-books.md#the-about-tab)上勾选了 **Only in the extended API**，那么两个列表都不会包含它，除非程序要求列出所有书籍（`?all`）；程序仍然可以通过它的 uuid 对其进行操作。

面向开发者的调用说明见[开发者手册](../developer/api.md)。

<a id="extension-settings"></a>

### 扩展设置

已安装[扩展](extensions/index.md)的设置，每个扩展占一个部分（例如 *Reviewer Settings* 和 *SideQuery Settings*）。它们同样用 **Save** 按钮保存。如果没有安装任何带设置项的扩展，该标签页为空。

![扩展设置标签页，显示 Lore Generator 的设置](../images/settings-extensions.png)
