---
label: Lore Generator
order: 10
---

# Lore Generator

让模型为你写出[世界设定条目](../lorebooks/entries.md)的内容。它会读取你已有的世界设定，使新条目与这个世界相契合，并把结果压缩成简短而紧凑的形式，这正是世界设定条目效果最好的形式。

!!!
Lore Generator 可在[手机布局](../phone.md#extensions)中使用：魔杖按钮位于条目所在的行，窗口中提示词在结果的上方。
!!!

<a id="opening-the-generator"></a>

## 打开生成器

安装了该扩展后，世界设定书编辑器的每一行都会多出一个魔杖按钮（**Generate lore entry**），它会为该条目打开生成器。如果条目已经有内容，对话框顶部会提示这一点：把结果复制到条目会替换原有内容。

其他扩展也可以为它们自己的文本打开同一个窗口：[临时 NPC](temporary-npcs.md) 的对话框中的 **Write with the Lore Generator**。这时模型能看到这本书的全部世界设定，而 **Use the text** 取代了 **Copy to Lore Entry**：它把压缩后的文本交还给那个对话框并关闭窗口。不会有任何内容与世界设定条目一起被记住。

[全屏编辑器](../lorebooks/lorebooks.md#editing-in-full-screen)里也有魔杖：位于条目列表的每一行，以及条目标签页名称行中的 **Generate lore entry**。你复制到条目的内容会立刻显示在它的标签页中。从一本书中打开时（它的 *Lorebook* 标签页，或故事的世界设定书标签页），编辑器知道是哪本书，因此由这本书为模型付费，与世界设定书页面相同。

生成器启动时使用你在 *Settings* 中设置的 **Default Model** 和 **Default Protocol**，见[账户与设置](../account.md)。对话框标题下方的 **Model** 和 **Protocols** 列表可以让你为这一次生成使用另一个模型或协议（该选择不会被保存）；协议是可选的。没有模型时，它只会显示一个警告。

![世界设定生成器](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## 模型看到什么

对话框顶部的两个选项决定哪些世界设定会进入请求：

| 选项 | |
|---|---|
| **Current Lorebook**（默认）/ **All Lore** | 只包含该条目所在世界设定书的条目，忽略它的[子世界设定书](../lorebooks/lorebooks.md)；或者包含那本世界设定书及其所有子世界设定书的条目。 |
| **Only up to position (n)**（默认）/ **All entries** | *n* 是条目的顺序号。只显示排在它前面的条目（顺序号更小，或顺序号相同但创建更早），这样模型是在已有内容的基础上继续写，而不会得到写在该条目之后的世界设定。*All entries* 显示所有条目。 |

正在生成的条目本身永远不会被包含，无论它有没有内容。其他条目或世界设定书是否启用、它们的标签和过滤器以及它们的插入方式都会被忽略：你在这里选的就是发送的内容，顺序与条目被插入提示词时的顺序相同。条目的模板照常处理。

<a id="prompts"></a>

## 提示词

生成提示词就是你要求模型去写的内容。提示词列在选项旁边的下拉框中，位于同一个顶部行；所选提示词的文本显示在左侧的文本区域中，你可以为单次生成修改它而不保存。对话框的两半由一条可以拖动的分隔条隔开。

| 按钮 | |
|---|---|
| **Save** | 以所选名称保存文本。 |
| **Save as** | 询问名称，并把文本保存为新的提示词（如果已有同名提示词，则在询问后替换它）。 |
| **Delete** | 删除所选提示词。删除最后一个之后，内置的 `DEFAULT` 提示词会恢复。 |

内置提示词中有用括号括起来的占位符（主题、要包含的细节、长度、结构）：运行之前请先填写它们。提示词属于你的账户，下次打开对话框时会再次选中你上次使用的那个。

<a id="managing-the-prompts-in-the-settings"></a>

### 在设置中管理提示词

*Settings → Extension Settings → Lore Generator* 列出你所有的生成提示词，每个提示词显示第一行。选中一个，即可在列表下方编辑它的文本。**New** 以你给出的名称添加一个空提示词，**Rename** 更改名称（提示词保持原来的位置，如果它是上次使用的，仍然是上次使用的那个），**Duplicate** 把所选提示词复制到它的正下方，名称为 *name (copy)*，**Delete** 在询问后将其删除；删除最后一个之后，内置的 `DEFAULT` 提示词会恢复。和其他设置一样，更改在你点击设置页面的 **Save** 时才会保存。

<a id="generation-and-compaction"></a>

## 生成与压缩

右侧有两个标签页。

**Generation** - **Run Generation** 发送世界设定，后面跟着生成提示词。回答会随着写出而逐步显示，模型的推理过程（如果它给出的话）显示在它上方的 *Thinking Process* 部分。**Stop**（取代 *Run Generation*）可以提前结束；已写出的部分会保留。

**Compaction** - 有了生成结果之后才可用。**Run Compaction** 发送同样的世界设定，后面跟着压缩提示词，其中带有生成的文本，模型把它浓缩成一个紧凑的条目。压缩提示词在 *Settings → Extension Settings → Lore Generator* 中设置；为空时使用内置的那个（它会去掉行文，保留事实）。再次运行生成会丢弃压缩结果。

![对一个生成条目的压缩](../../images/plugin-loregenerator-compaction.png)

模型工作时，除 **Stop** 外所有控件都会冻结；对话框也无法关闭。

<a id="remembered-per-entry"></a>

### 按条目记住的内容

当你 **Copy to Lore Entry** 时，这次生成的选项会与条目一起保存：提示词文本、它来自哪个已保存的提示词、世界设定和条目的选择，以及勾选的名字类别。再次为该条目打开生成器时会恢复这些内容，优先于你上次使用的提示词和你保存的名字类别。从未生成过内容的条目则以通常的默认值打开。这些选项属于条目，因此会随世界设定书的备份和导出一起带走。

### Tools

当安装了[给模型的工具](tools.md)套件时（名字来自 [Name generator](name-generator.md) 或 [Name provider](name-provider.md)，地点来自 [Place provider](place-provider.md)），顶部行会有一个 **Tools** 按钮。它会打开一个窗口，让你选择模型可以使用哪些套件，以及对有类别的套件来说，可以使用哪些类别；其工作方式见[给模型的工具](tools.md)。只要有勾选的项目，模型就可以在生成期间调用这些工具（压缩期间不行），并且它所得到的每个套件的提示会添加到生成提示词的末尾。这个选择会保存在你的账户和条目中。

<a id="attachments"></a>

### 附件

在提示词下方可以添加供模型查看的文件：参考图像、地图、角色卡。把它们拖到上传区域，或者选择文件，或者用 Ctrl+V 粘贴到提示词中（截图或复制的文件会成为附件；粘贴的文本照常插入）。每个最大 20 MB。它们会连同名称、类型和大小一起列出，用垃圾桶按钮可以移除一个。它们随生成发送，不随压缩发送，并且只有在没有生成进行时才能添加和删除。

模型能否使用它们取决于模型和[推理提供方](../inference-providers.md)：图像作为图像发送，音频仅限 WAV 或 MP3，其他文件作为文件发送。当提供方拒绝某个附件时，你会收到一条消息，并且不会生成任何内容。

<a id="copying-the-result"></a>

## 复制结果

当压缩有了结果时，**Copy to Lore Entry** 才可用。压缩后的文本会成为条目的**内容**，压缩之前生成的文本则进入它的**备注**。两者都会被替换。如果压缩结果是一个代码块（内置提示词要求这样做，以便于复制文本），则会去掉外面的代码块。世界设定书会被刷新，对话框保持打开；**Exit** 将其关闭。
## Commands

生成器不用对话框也能工作，它以三个[命令](../commands/index.md)的形式提供，可用于命令行和[智能体](../agents.md)。它们执行与对话框相同的两个步骤，并且和对话框一样不存储任何内容：它们只返回文本，把文本放入条目（也就是 **Copy to Lore Entry** 所做的事）由调用方负责，所以这三个命令都只读。世界设定书和条目按编号给出，与 `/list-lorebooks` 和 `/list-lore-entries` 中一样；所用的模型是你的默认模型和协议。

| 命令 | 它做什么 |
|---|---|
| `/list-lore-templates [template]` | 列出你已保存的生成提示词（名称、长度、文本开头）以及上次使用的那个。给出名称时，返回该提示词的完整文本。 |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | 用该世界设定书的世界设定生成一段文本，将其压缩（与 `/compact-lore-entry` 相同），并返回压缩后的文本；带上 `compact` `false` 时，则原样返回生成的文本。发送的文本是一个模板，后面跟着调用方的提示词（见下文）。带上 `images` 时，模型还会查看图片，就像对话框的附件那样。 |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | 用同样的世界设定压缩文本，并返回结果，不带外面的代码块。 |

文本所服务的条目决定模型看到哪些世界设定。把它的句柄或编号作为 `entry` 给出（给出编号时，还要用句柄或编号给出它所在的 `lorebook`），这样世界设定就与对话框中相同：使用 `limit` `UP_TO_POSITION`（默认）时是排在它前面的条目，永远不包括条目本身。尚不存在的条目没有编号：改为给出它将得到的 `order`（`/list-lore-entries` 的 `order`，数值小的排在前面），模型会看到排在该顺序之前的条目；两者都不给时，文本是为排在所有其他条目之后的新条目而写的。`scope` 是 `CURRENT_LOREBOOK`（默认）或 `ALL_LORE`，`limit` 是 `UP_TO_POSITION` 或 `ALL_ENTRIES`，与对话框中相同。

生成的好坏取决于它的提示词，所以命令总是从你保存的某个生成提示词出发（见[提示词](#prompts)）：即 `template` 中指定的那个，没有指定时则是上次使用的那个。调用方的 `prompt` 以 *Task for this entry* 为标题跟在它后面，主题、事实、长度和各部分都应写在这里，这正是模板所要求的。`template` `none` 只发送提示词本身，供自己写好了整个提示词的调用方使用，例如从 `/list-lore-templates` 取得模板文本并编辑之后。以模板而没有提示词调用的命令只发送模板。

`/generate-lore-entry` 的 `images` 是对话框会附加到生成中的图像。[智能体](../agents.md)传入的是其工作区中图像文件的路径列表（`/refs/map.png`；最多 8 个，PNG、JPEG、GIF 或 WebP，过大时会缩小），你可以用 Workspace 标签页中的 **Upload file** 把它们放进去。命令栏无法指定图像，所以 `images` 是给智能体用的。查看图片的是你的默认模型：如果它不接受图像，命令会失败并说明原因。和对话框一样，只有生成接受图像；压缩只处理文本。

`/generate-lore-entry` 的 `compact` 参数默认为 `true`：命令在一次调用中完成生成和压缩，所以[智能体](../agents.md)只需要一个命令，也不会忘记第二步。传入 `compact` `false` 可以得到较长的生成文本（例如用于审阅或编辑），之后再对它运行 `/compact-lore-entry`。

模型在这里没有工具。需要名字的调用方先用 [Name generator](name-generator.md) 的 `/generate-names` 或 [Name provider](name-provider.md) 的 `/pick-real-names` 来索取，再把它喜欢的名字写进提示词。智能体也可以从 `/list-lore-templates` 取得模板的文本，修改后把结果作为提示词传入。

<a id="storage"></a>

## 存储

提示词和压缩提示词与你的设置一起保存，所以[数据库备份](../administration/database-backups.md)包含它们。世界设定书中不保存任何内容；生成的文本只在对话框中存在，直到你把它复制走为止。
