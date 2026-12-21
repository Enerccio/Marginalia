---
label: 命令
order: 945
icon: terminal
---

# 命令

命令是一些小操作，通过输入来执行，而不必在菜单里点来点去：在故事或设定集中查找内容、搜索和替换、创建备份。[扩展](../extensions/index.md)会添加它们自己的命令，例如生成一个设定条目，或者编造名字。[智能体](../agents.md)干活时用的也是这些命令，所以每个命令只做一件明确的事，并说明自己做什么：你可以一边输入一边阅读说明。

**命令行**是[故事编辑器](../books/story-editor.md)中故事下方菜单旁边的输入框。

<a id="running-a-command"></a>

## 运行命令

1. 点击命令行，输入 `/`。列表会显示所有命令，每个都带有名称和简短说明。继续输入可以缩小列表范围：过滤时会匹配命令的名称、标题和说明。
2. 用鼠标选择命令，或用方向键和 **Enter**。不需要任何参数的命令会立即运行；对于需要参数的命令，输入框中会写入 `/name `，接着输入参数即可。
![输入斜杠后打开的命令列表](../../images/command-list.png)

3. 输入参数后按 **Enter**，或点击输入框旁边的播放按钮来运行。命令一开始运行，输入框就会清空；如果输入的文字不是命令，它会保留在框中，方便你改正。

不以 `/` 开头的文字不是命令，不会运行任何东西。点击输入框以外的地方或按 **Esc** 绝不会运行任何东西，所以你不会误触发命令。

<a id="the-help"></a>

## 帮助

输入时，输入框上方会弹出一个小窗口。它会遮住故事的一部分，但不会移动任何内容；当你离开输入框或运行命令时，它就会关闭。窗口中显示：

- 这个命令做什么，
- 命令中与你目前输入内容相符的形式（见[形式](#forms-of-a-command)），其中你正在输入的参数会高亮显示，并附有说明，
- 命令返回什么，
- 当你输入的参数多于命令所接受的数量，或没有该名称的命令时，给出的提示。

![输入第二个参数时 /search-replace-lore-entries 的帮助](../../images/command-help.png)

在你还在输入名称时，命令列表本身就是帮助。

<a id="arguments"></a>

## 参数

参数之间用空格分隔，连续多个空格算作一个。如果想在某个参数*内部*放一个空格，有三种办法：

| 你输入的内容                     | 命令接收到的内容                | 原因                                        |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | 一个参数，`two words`       | `\ `（反斜杠加空格）表示一个空格         |
| `/search-parts "two words"`  | 一个参数，`two words`       | 双引号会让其中的所有内容保持为一体 |
| `/search-parts say\ "hi"`    | 一个参数，`say hi`          | 引号可以从参数中间开始 |

其他特殊字符：

| 你输入的内容                      | 你得到的内容                    |
|-------------------------------|----------------------------|
| `\\`                          | 一个反斜杠                |
| `\"`                          | 一个双引号，无论外面有没有引号：`"say \"hi\""` 就是 `say "hi"` |
| `""`                          | 一个空参数          |

反斜杠后面跟着其他任何字符时，会原样保留，因此 `C:\books\story` 会不加改动地传给命令。如果你打开了引号却没有闭合，直到行尾的所有内容都属于这个参数。

参数都是文本。需要数字、是/否或若干选项之一的命令会自行转换文本；如果文本不符合要求，命令不会运行，并弹出通知告诉你。

<a id="forms-of-a-command"></a>

## 命令的形式

同一个命令可以接受不同的参数：不带参数的 `/list-parts` 和带一个参数的 `/list-parts 2` 是同一命令的两种**形式**。Marginalia 根据你输入的参数个数和参数的样子来选择形式。如果没有任何形式匹配，会弹出通知说明该命令不接受这些参数，帮助窗口则会显示它实际支持的形式。

<a id="the-result"></a>

## 结果

当命令有返回内容时，结果会显示在命令行上方的窗口中。可以点叉号或按 **Esc** 关闭它，也可以直接继续操作：当你输入新内容或运行另一个命令时，它就会消失。没有返回内容的命令不会显示窗口。

![命令行上方显示的 /take-backup 结果](../../images/command-result.png)

如果命令执行失败，或者根本没有这个命令，你会收到说明原因的通知。

<a id="commands-that-take-time"></a>

## 耗时的命令

大多数命令会立即给出结果。需要花时间的命令会显示一个带动画进度条和 **停止** 按钮的窗口。这个窗口位于侧边，页面依然可以正常使用；点它的 ⌄ 可以把它收进[运行面板](../books/story-editor.md#the-panel-of-the-runs)，在你的所有页面上，那里都会列出该命令以及模型正在写的内容。命令可以在进度条下方说明当前正在做什么，并用较小的字号显示这一步的细节。**停止** 会取消命令；命令应当立即返回。让模型撰写摘要或笔记的命令（例如 `/generate-annotation`）就属于这一类。

在故事的命令栏中输入 `/next`、`/swipe` 和 `/regenerate` 时，不会出现这样的窗口：新内容会像按下圆形按钮时一样，以流式方式写入故事，用圆形按钮可以停止它，故事也只是像任何一次生成那样被锁定（你可以继续处理设定、其他部分和侧边标签页）。这部分写完后，命令的结果会显示在命令栏上方。在此之前，命令栏会拒绝再运行这几个命令中的任何一个（输入的文字会保留，可以稍后运行）；其他命令照常可用。

![正在运行的命令的窗口](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## 修改数据的命令

每个命令都会说明它对现有数据做什么，命令栏会在列表和帮助中，在命令旁边以小标签的形式显示出来：

- **破坏性**（红色）- 该命令会修改或删除现有数据，例如会改写整本书的搜索和替换命令。把鼠标指向标签可查看解释。
- **非破坏性**（绿色）- 该命令只读取数据或添加新数据，例如 `/take-backup`，它只添加一个备份，不改动任何其他内容。

这个标签只是给你的提示，不会阻止你运行命令。[智能体](../agents.md)则会依据它行事：根据为该智能体所做的设置，破坏性命令要么不提供给它，要么它必须先征求你的同意，要么它直接运行。会自行要求确认的命令见下文。

<a id="commands-that-ask-first"></a>

## 先询问的命令

会做大量改动的命令可以在动手前先询问。搜索和替换命令没有预览，所以在搜索之后，它们会显示在多少个条目中找到了多少处匹配，以及什么将被替换成什么；只有选 **是** 才会改动整本书；选 **否** 则一切保持原样。这个询问会一直停留，直到你作出回答。

![/search-replace-parts 的确认询问](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Marginalia 自带的命令

| 命令                              | 作用                                                                       |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | 在当前打开的书的故事中搜索和替换，与故事标签页的**搜索和替换**窗口相同。选项依次为 `true`/`false`，省略的每一项都取该窗口的默认值（[regex](../regular-expressions.md) 否，区分大小写 是，摘要 是，所有分支 否，重新验证 是）；要设置某一项，必须同时给出它前面的各项。`maxHits` 会在匹配数超过该值时拒绝替换；使用 `dryRun` `true` 时不做任何改动：回答会给出匹配数量并展示其中几处，智能体就是这样在替换之前先查看的。没有预览：搜索完成后会询问你是否替换找到的这些匹配，只有选**是**才会修改书。替换过程无法中止。 |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | 对当前打开的书的设定集条目（名称、正文和备注）执行同样的操作。 |
| `/take-backup`                       | 为当前打开的书创建一份备份；它会出现在该书的**备份**标签页中。如果没有打开任何书，会提示没有打开的书。 |
| `/get-book-info` | 当前打开的书的名称、设置、模型、总量（部分、字数、token）和标签。 |
| `/list-parts [branch] [offset] [limit]` | 某一分支的各个部分：句柄、位置、大小、swipe、摘要状态和简短预览。 |
| `/get-part <part> [branch] [offset] [length] [field]` | 以分段形式给出某一部分的正文（或它的 `instructions`、`scene`、`pov`、`present` 或 `reasoning`），以及它是由什么生成的。 |
| `/list-swipes <part> [branch]` | 某一部分的备选版本（swipe），以及显示每个版本的分支编号。 |
| `/list-branches [offset] [limit]` | 书中的各个分支（带编号），以及每个分支从何处与其他分支分开。 |
| `/get-part-metrics <part> [branch]` | 某一部分的 token、耗时、模型和协议。 |
| `/show-prompt <part> [branch] [offset] [length]` | 生成某一部分时所用的提示词，按当时保存的内容给出。 |
| `/search-parts <query> [limit]` | 在所有分支的各部分中做全文搜索，并附带片段。 |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | 名称或词语出现的频率和位置（默认：不用 regex，不区分大小写，仅部分，当前分支）。 |
| `/compare-parts <a> <b> [branchA] [branchB]` | 两个部分之间不同的句子；`0` 以 `b` 的形式使用时，会把部分 `a` 与模型最初生成的文本进行比较。 |
| `/count-tokens <text>`、`/count-tokens <part> <branch>` | 一段文本的 token 数（使用该书模型的分词器）、字数和字符数；如果给出的文本是某一部分的句柄，则统计该部分。 |
| `/list-summaries [branch]` | 某一分支的摘要、它们涵盖的部分，以及它们是否仍然有效。 |
| `/get-summary <part> [branch]` | 某一部分的摘要。 |
| `/check-summaries [branch]` | 过时的摘要，以及导致它们过时的、被编辑过的部分。 |
| `/get-template-variables <scope> [part] [branch]` | 书（`global`）或某一部分（`part`）的模板变量。 |
| `/list-lorebooks` | 当前打开的书的设定集（根设定集及其子设定集），附带编号、条目数、标签和子设定集。 |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | 某个设定集的条目，附带其设置和预览；过滤条件会保留名称或标签中包含它的条目。 |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | 单个条目：设置、关键词、激活方式（递归、上下文、部分范围、条件）、标签、备注、内容分级、各小节（名称、分级、长度），以及分段给出的正文。 |
| `/search-lore <query> [regex] [limit]` | 书中所有设定集里名称、正文或备注包含查询内容的条目，并附带片段。 |
| `/preview-lore-activation <text> [limit]`、`/preview-lore-activation <part> <branch> <limit>` | 对于一段文本，或与生成某一部分时类似的一轮生成，会使用哪些条目以及原因（无过滤词；找到过滤词——在文本中，或在设定集设有[扫描深度](../lorebooks/entries.md#entries-brought-in-by-other-entries)时在另一个条目的内容中；或因为条目已关闭、书中某个标签决定不用、过滤词不在文本中而未使用），并给出设定内容及其 token 数。文本可以是某一部分的句柄。 |
| `/list-annotations [status [part [offset [limit]]]]` | 书或某一部分的[批注](../books/annotations.md)：默认只列出未解决的，除非 `status` 指定了 `resolved`、`dismissed`、`orphaned` 或 `all`。 |
| `/get-annotation <annotation>` | 一条批注的完整内容，以及其所标段落周围的文本。 |
| `/get-book-statistics [range] [side]` | 当前打开的书每天发生的变化（token、字数、部分、编辑、时间、大小）：参见[写作统计](../books/statistics.md#commands)。 |
| `/get-statistics [range] [by] [side]` | 对你所有的书做同样的统计，按天或按书。不需要打开任何书。 |

<a id="reading-the-story"></a>

### 读取故事

上面那些读取书的命令（从 `/get-book-info` 到 `/get-template-variables`）不会做任何改动；它们以 JSON 文本作答，
因此智能体也可以使用。回答中的每一行都带有 **`handle`**：即该部分（或设定集、条目）的标识符，
在添加、移动或删除部分时保持不变。指定某一部分时，可以用它的句柄，或用它在某一分支上的**位置**，故事的第一个
部分为 `1`；指定某一分支时，可以用其中任一部分的句柄，或用它在 `/list-branches` 中的**编号**（编号按照
各分支末端的创建顺序排列，因此在添加或删除分支时会改变）。位置和编号更便于输入，
智能体则应使用句柄，而修改故事的命令只接受句柄。不指定分支时，命令作用于
当前分支。列表用 `offset` 和 `limit` 分页，长文本会切成分段（`offset`、`length`），回答中会给出
总长度。与其他命令一样，选项按位置传递：要设置某一项，必须同时给出它前面的各项。

读取设定集的命令（从 `/list-lorebooks` 到 `/preview-lore-activation`）用法相同，只能访问当前打开的
书的设定集：根设定集及其子设定集。指定设定集时用它的**句柄**或它在 `/list-lorebooks` 中的**编号**（根设定集为 `1`），指定条目时用它的
**句柄**或它在**设定集中的编号**，按设定集中的顺序排列（第一个条目为 `1`）；添加或删除条目或子设定集时，
编号会改变。不指定设定集时，使用根设定集。
<a id="changing-the-story-and-the-lore"></a>

### 修改故事和设定

这些命令修改打开的书（或某个代理的工作副本，代理的修改就写入那里）。段落、设定集或条目总是用它的**句柄**来指定，绝不用位置或编号：添加或删除内容时它们会移动，读取时正确的位置，到写入时可能已经是另一段了。选项和以前一样按位置给出。删除文字或数据的命令属于 `DESTRUCTIVE`，会要求你确认（代理则由其破坏性操作模式来管控）；添加和修改则不需要。对故事的编辑可能使摘要过时（摘要带有它所描述的故事的哈希值）：回复中会列出这些摘要并说明该怎么做，如果它们仍然正确就用 `/revalidate-summaries`，否则用 `/regenerate-summary`。

| 命令 | 作用 |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | 在某段的文字中把 `old` 替换为 `new`；`old` 必须恰好出现一次，否则什么都不会改变，错误信息会说明它出现了几次。`field` 改为编辑该回合的 `instructions`、`scene`、`pov` 或 `present` 字符。 |
| `/replace-part-text <part> <text> [field]` | 替换某段的全部文字。会先询问。 |
| `/append-to-part <part> <text> [separator]` | 在某段末尾添加文字，除非 `separator` 另有指定，否则先空一行。 |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | 修改生成某段时所依据的内容，重新生成该段时会沿用这些内容；空文本会清空字段，未给出的字段保持不变。 |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | 在当前分支的最后一段之后，或在 `parent` 之后（开出新分支），写入一个新段落；它成为当前分支的末尾。 |
| `/insert-part <text> <part> [before]` | 把一个新段落插入到故事中 `part` 的紧后面（当 `before` 为 `true` 时则是紧前面）。原先接在该位置之后的所有内容（包括所有分支）现在都接在新段落之后；没有任何内容被删除或重新生成，因此其他段落保留各自的摘要和数据，并向下移动一个位置。覆盖该位置的摘要会变为过时（回复中会说明是哪些）。在分支末尾使用时，它与 `/create-part` 相同。 |
| `/branch-part <part>` | 在某段旁边复制出它（及其摘要）的副本，即开启一个分支的新版本，并把副本设为当前末尾。 |
| `/delete-part <part>` | 删除某段及其摘要；接在它后面的段落保留。会先询问。 |
| `/switch-branch <part>` | 把经过某段的分支设为当前分支。 |
| `/set-summary <part> <text>` | 替换某段上摘要的文字。 |
| `/remove-summary <part> [unwind]` | 移除某段的摘要（`unwind` 会恢复被元摘要取代的内容）。会先询问。 |
| `/revalidate-summaries [part]` | 表示过时的摘要仍然能描述故事（整个当前分支上的，或仅该段的）。只有在你确认过之后才使用。 |
| `/regenerate-summary <part>` | 让模型重新生成某段上的摘要。速度慢，消耗 token。 |
| `/create-meta-summary <from> <to>` | 让模型把从段落 `from`（最新）往回到 `to` 的摘要合并为一个。速度慢，消耗 token。 |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | 让模型写下一段，和 **New turn** 按钮一样。速度慢，消耗 token；一本书同一时间只运行一个生成任务，其他任务排队等待。`profile` 指定代理的某个模型配置。 |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | 让模型为某分支的最后一段另写一个版本。未给出的内容沿用该段原有的。 |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | 让模型重写某分支的最后一段，替换它的文字。会先询问。 |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | 让模型按照你的指示重写任意一段（参见[重新起草段落](../books/story-editor.md#redrafting-a-part)）并替换其文字。`prompt` 是代替书中设置使用的重新起草提示词，`profile` 是代理的模型配置，`apply` `false` 只返回文字。`DESTRUCTIVE`；会先询问。速度慢，消耗 token。 |
| `/impersonate [instructions] [outline] [prompt]` | 让模型代你起草下一回合的指示（参见[起草指示](../books/story-editor.md#drafting-the-instructions)）并返回文字；不做任何修改。`instructions` 是这一段应当写什么（留空则顺着故事的走向续写），`outline` 是给模型的故事大纲，`prompt` 是代替书中设置使用的代写提示词。仅供你在命令栏中使用：不会提供给[代理](../agents.md)。速度慢，消耗 token。 |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | 修改书的描述性设置；只修改你给出的值。 |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | 替换书的提示词模板。每个模板都会先经过检查。`DESTRUCTIVE`：有问题的模板会破坏之后的每一次生成。 |
| `/set-book-tags [add] [remove]` | 为书添加和移除标签（以逗号分隔）。 |
| `/set-book-history-limit [maxVersions]` | 设置书的[历史记录](../books/version-history.md#how-many-versions-are-kept)为每个段落保留多少个版本（`0` 表示从现在起一个也不保留）；不给数字则书不设上限。文件夹、用户和管理员的限制仍然有效。不会删除任何版本。 |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | 向设定集添加一个条目（未指定时为根设定集；没有设定集的书会新建一个，名称与书相同）。`keys` 是以逗号分隔的关键词列表；`filteringMode` 为 `KEYWORDS_OR`（默认）、`KEYWORDS_AND`、`TEXT` 或 `REGEX`。模板或正则表达式有问题时，仍会保存并报告问题。 |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | 修改你给出的字段。 |
| `/delete-lore-entry <entry>` | 删除一个条目。会先询问。 |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | 设置条目中某个[小节](../lorebooks/entries.md#sections)的文字（及分级），没有同名小节时新建一个（位于 `position`，从 1 开始计数；不指定则放在末尾）。 |
| `/rename-lore-section <entry> <section> <name>` | 重命名小节。 |
| `/delete-lore-section <entry> <section>` | 删除小节。会先询问。 |
| `/move-lore-entry <entry> <lorebook>` | 把条目移到书中的另一个设定集。 |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | 修改条目的标签和排除标签（以逗号分隔）。 |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | 修改条目的启用时机：`preventRecursion`、`recursionOnly` 和 `activationSummaries`（`true` / `false`）、`activationContext`（`INSTRUCTIONS` 或 `INCLUDE_PARTS`）配合 `activationParts`、段落范围 `fromMessage` / `toMessage`（0 表示取消限制）以及 `condition` 模板（空文本表示移除）。以空文本给出的值保持不变（`condition` 除外）。 |
| `/create-lorebook <name> [parent]` | 新建一个设定集，作为 `parent` 的子设定集（未指定时为根设定集；没有设定集的书会先新建一个）。 |
| `/set-lorebook <lorebook> [name] [enabled]` | 重命名设定集，或将其启用或停用。 |
| `/add-subbook <lorebook> <subbook>`、`/remove-subbook <lorebook> <subbook>` | 修改某个设定集包含哪些设定集；设定集不能包含自身。对于[代理](../agents.md)，`/add-subbook` 还能找回它先前删除或从父设定集中移出的设定集（用该设定集原来的句柄指定），连同其条目。 |
| `/delete-lorebook <lorebook>` | 删除一个设定集及其条目（根设定集除外）。会先询问。 |
| `/copy-lore-entry <entry> [lorebook] [name]` | 复制条目及其字段、标签和扩展数据，放到 `lorebook` 中（未指定时为原条目所在的设定集），并命名为 `name`（未指定时沿用原名）。 |
| `/merge-lore-entries <entry> <from> [payload]` | 把条目 `from` 合并到 `entry` 中，并删除 `from`：`entry` 保留自己的名称和设置，获得两者的关键词和标签，以及文字 `payload`（未给出时，把两段文字先后接在一起）。小节按名称合并：`from` 中有而 `entry` 中没有的小节会被添加进来，两者都有的小节文字会连接起来（对小节 *Unnamed*，也可以用 `payload`）。会先询问。 |
| `/copy-lorebook <lorebook> [name] [parent]` | 新建一个设定集，其中包含 `lorebook` 每个条目的副本，作为 `parent` 的子设定集（未指定时为根设定集）。原设定集的子设定集会成为副本的子设定集，但它们本身不会被复制。 |
| `/merge-lorebooks <lorebook> <from>` | 把 `from` 的所有条目和子设定集移入 `lorebook`，并删除 `from`（根设定集除外）。条目保持原样；重复条目请用 `/merge-lore-entries` 合并。会先询问。 |
<a id="annotations"></a>

### 批注

读取[批注](../books/annotations.md)的命令（`/list-annotations`、`/get-annotation`）和其他读取命令一样，以 JSON 作答；
批注用它的**句柄**指定，修改类命令则用句柄指定节点。这些命令只改动笔记，
从不改动故事，所以只有删除会先询问。智能体可以使用全部命令；它做的笔记会在你[审阅结果](../books/annotations.md#annotations-and-agents)时进入你的书。

| 命令 | 作用 |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | 给某个节点添加一条笔记。`quote` 是从该节点中复制的段落原文：笔记会附在那段文字上，并在正文被编辑时跟着它移动。如果没有给出引文，或引文不在正文中，这条笔记就针对整个节点（回答中会说明）。 |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | 修改笔记内容、类型，或模型是否会收到这条笔记；文本或类型留空则保持原样。 |
| `/resolve-annotation <annotation> [status]` | 设置状态：`resolved`（默认）、`dismissed` 或 `open`。 |
| `/reattach-annotation <annotation> [quote]` | 把笔记移到引文在其节点中找到的段落上；不给引文时，笔记针对整个节点。 |
| `/delete-annotation <annotation>` | 删除一条笔记（可从回收站恢复）。会先询问。 |
| `/scan-phrases [from to]` | 按本书的[短语监视列表](../books/annotations.md)检查当前分支的节点，并为每个新的命中添加一条笔记（不使用模型）。不带参数时检查整个分支；给出两个节点时，检查从前者到后者之间的节点。回答中会说明添加了多少条笔记。 |
| `/generate-annotation <part> [profile]` | 让模型像 [Annotate with AI](../books/annotations.md#letting-a-model-annotate) 那样审阅该节点，并把发现的所有内容添加为笔记（来源为 *AI*；引文不在正文中时，生成针对整个节点的笔记）。不会询问任何事：唯一的改动就是这些笔记，它们可以被标记为已解决、编辑或删除。审阅使用本书的模型；当 *使用智能体的模型撰写书籍* 开启时，智能体使用它自己的模型（与 Lore Generator 的命令一样），`profile` 是某个智能体的模型配置。单独运行，需要时间，消耗 token。 |

<a id="the-planner"></a>

### 规划器

本书[规划器](../books/story-editor.md#the-planner-tab)的相关命令。场景用它在列表中的**编号**指定（从 1 开始，`/get-planned-scenes`
会显示编号）；场景被移动或删除后编号会改变，所以改动之后请重新读取列表。这些命令只改动规划器，从不改动故事。添加、
移动场景和将场景标记为完成不会询问；修改场景文本和删除场景属于破坏性操作（[智能体](../agents.md)执行时会像其他
破坏性命令一样先征求同意）。

| 命令 | 作用 |
|---------|--------------|
| `/get-planned-scenes` | 列出各场景的编号、标题、场景设定、视角角色、在场角色、指示以及是否已完成。 |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 在列表末尾添加一个场景。 |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 修改标题和给出的细节；未给出的保持不变，给出空文本则清除该项。 |
| `/set-planned-scene-done <scene> [done]` | 将场景标记为已写（`done` 默认为 `true`）或未写。 |
| `/move-planned-scene <scene> <to>` | 将场景移到 `to` 位置（1 为第一个，数值过大时移到最后）。 |
| `/delete-planned-scene <scene>` | 删除该场景。 |

让模型写作或审阅的命令需要时间：`/generate-annotation` 和两个摘要命令会显示 **停止** 窗口，
`/next`、`/swipe` 和 `/regenerate` 则以流式方式写入故事（见[耗时的命令](#commands-that-take-time)）。

<a id="commands-that-come-with-extensions"></a>

## 扩展带来的命令

只要扩展已加载，你就能在列表中看到这些命令；每个命令都在其扩展的文档中有说明。

| 命令 | 扩展 | 作用 |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | 你保存的生成提示词，或其中某一条的文本。 |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | 结合 lorebook 中的设定生成一条设定条目的文本，将其压缩（除非 `compact` 为 `false`）后返回。不保存任何内容。 |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | 把生成的文本压缩成精炼的设定条目文本并返回。不保存任何内容。 |
| `/list-name-categories [<filter>]`、`/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | 虚构名字的类别，以及某一类别中的名字。 |
| `/list-real-name-lists`、`/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | 真实姓名的列表，以及从某个列表中挑选的名字。 |
| `/list-place-types`、`/search-places <query> [...]`、`/places-near <place> <radius_km> [...]`、`/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | 真实地点的类型，按名称、类型和国家搜索，某一点周围的地点，以及两个地点之间的距离。 |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | 大纲中的故事弧和章节。 |
| `/add-arc`、`/update-arc`、`/move-arc`、`/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | 添加、修改、移动和删除故事弧（`<arc>` 是它的编号）。 |
| `/add-outline-chapter`、`/update-outline-chapter`、`/move-outline-chapter`、`/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | 对故事弧中的章节执行同样的操作。 |
| `/generate-arc`、`/generate-outline-chapters <arc>`、`/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Arcs 标签页的生成器。它们返回结果，只有带上 `save` 时才会添加到大纲中。 |
| `/list-characters`、`/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | 本书的角色，以及某一角色及其备注和关系。 |
| `/create-character`、`/update-character`、`/delete-character` | [Character Tracker](../extensions/character-tracker.md) | 添加、修改和删除角色。 |
| `/list-character-relations`、`/add-character-relation`、`/update-character-relation`、`/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | 角色之间的关系。 |
| `/list-notes`、`/get-note <note>`、`/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | 本书笔记的页面（不含对助手隐藏的页面）、某一页面及其文本和链接，以及搜索。 |
| `/create-note`、`/append-to-note`、`/update-note`、`/edit-note`、`/delete-note`、`/note-text <note>` | [Story Notes](../extensions/story-notes.md) | 添加页面、向页面追加内容、修改、编辑和删除页面；`note-text` 是为 {%{`{{command::note-text::Title}}`}%} 宏准备的。 |

Lore Generator、Name generator、Name provider 和 Place provider 的命令只做读取：生成类命令返回文本，
由你或调用它们的智能体决定是否放进某个条目。Arc Outline 和
Character Tracker 的命令还会改动当前打开的书的大纲和角色；其中只有 `delete` 类命令是破坏性的。Story Notes
也会改动当前打开的书的页面；其中 `update-note` 和 `edit-note` 同样是破坏性的，因为它们会替换已有的文本。

<a id="limits"></a>

## 限制

- 命令行位于桌面布局的故事标签页中。[手机视图](../phone.md)目前还没有命令行。
- 命令以你的身份、在你的会话中运行，并作用于你当前打开的书。
