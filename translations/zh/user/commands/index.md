---
label: 命令
order: 945
icon: terminal
---

# 命令

命令是通过键入来运行的小动作，不必在菜单里一层层点击：在故事或设定集里查找内容、搜索并替换、做一次备份。[扩展](../extensions/index.md)会添加它们自己的命令，例如生成一条设定条目，或者随机起名字。[智能体](../agents.md)使用的也是这些命令，所以每个命令只做一件明确的事，并且会说明它做了什么：你在键入时就能读到。

**命令行**是[故事编辑器](../books/story-editor.md)中故事下方、菜单旁边的输入框。

<a id="running-a-command"></a>

## 运行命令

1. 点击命令行并输入 `/`。列表会显示所有命令，每条都带有名称和简短说明。继续输入会缩小列表范围：筛选会查看命令的名称、标题和说明。
2. 用鼠标选择命令，或用方向键和 **Enter** 选择。不需要任何参数的命令会立即运行；需要参数的命令，输入框中会写入 `/name `，你接着输入参数即可。
![通过输入斜杠打开的命令列表](../../images/command-list.png)

3. 输入参数后按 **Enter**，或点击输入框旁边的播放按钮来运行。命令一开始运行，输入框就会清空；不是命令的文本则会保留，方便你修改。

不以 `/` 开头的文本不是命令，不会运行任何东西。点击输入框以外的地方或按 **Esc** 都不会运行任何命令，所以你不会误触发命令。

<a id="the-help"></a>

## 帮助

输入时，输入框上方会弹出一个小窗口。它会盖住一部分故事，但不会移动任何内容；离开输入框或运行命令后，它就会关闭。它会显示：

- 命令的作用，
- 与你目前已输入内容相符的命令形式（参见[形式](#forms-of-a-command)），其中你正在输入的参数会高亮显示，并附有说明，
- 命令的返回内容，
- 提示：当你输入的参数多于命令所需，或没有任何命令叫这个名字时。

![输入第二个参数时 /search-replace-lore-entries 的帮助](../../images/command-help.png)

在你还在输入命令名称时，命令列表就是帮助。

<a id="arguments"></a>

## 参数

参数之间用空格分隔，连续的多个空格算作一个。要在参数*内部*放入空格，有三种方法：

| 你输入                       | 命令得到                        | 原因                                       |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | 一个参数，`two words`       | `\ `（反斜杠加空格）表示一个空格         |
| `/search-parts "two words"`  | 一个参数，`two words`       | 双引号会把里面的内容保持在一起 |
| `/search-parts say\ "hi"`    | 一个参数，`say hi`          | 引号可以从参数中间开始 |

其他特殊字符：

| 你输入                        | 你得到                     |
|-------------------------------|----------------------------|
| `\\`                          | 一个反斜杠                |
| `\"`                          | 一个双引号，无论外面有没有引号：`"say \"hi\""` 就是 `say "hi"` |
| `""`                          | 一个空参数          |

反斜杠后面如果跟的是其他字符，则保持原样，所以 `C:\books\story` 会原封不动地传递。如果你打开了引号却一直没有关闭，那么直到行尾的所有内容都属于这个参数。

参数都是文本。需要数字、是/否或几个选项之一的命令，会自行转换文本；如果文本不符合要求，命令不会运行，并会弹出通知说明。

<a id="forms-of-a-command"></a>

## 命令的形式

同一个命令可以接受不同的参数：不带参数的 `/list-parts` 和带一个参数的 `/list-parts 2` 是同一个命令的两种**形式**。Marginalia 会根据你输入的参数数量和它们的样子来选择形式。如果没有任何形式符合，会弹出通知说明该命令不接受这些参数，帮助中则会显示它有的各种形式。

<a id="the-result"></a>

## 结果

命令返回内容时，会显示在命令行上方的窗口中。你可以点击叉号或按 **Esc** 关闭它，也可以直接继续操作：当你输入新内容或运行另一个命令时，它会自动消失。没有返回内容的命令不会显示窗口。

![命令行上方显示的 /take-backup 的结果](../../images/command-result.png)

如果命令失败，或者不存在这个命令，你会收到一条说明原因的通知。

<a id="commands-that-take-time"></a>

## 需要时间的命令

大多数命令会立即给出答复。需要时间的命令会显示一个带动画进度条和 **停止** 按钮的窗口。该窗口停靠在一侧，页面仍可正常使用；点击其中的 ⌄ 可将它折叠进[运行面板](../books/story-editor.md#the-panel-of-the-runs)，命令会与模型正在写的内容一起列在那里，在你所有的页面上都能看到。进度条下方，命令可以说明它现在正在做什么，并用更小的字显示该步骤的详情。**停止** 会取消命令，它应当立即返回。让模型撰写摘要或笔记的命令（如 `/generate-annotation`）就属于这一类。

在故事的命令栏中输入 `/next`、`/swipe` 和 `/regenerate` 时没有这样的窗口：新的部分会像你按下圆形按钮时一样流式写入故事，再按圆形按钮即可停止，而故事只会像任何一次生成那样被占用（你仍可继续处理设定集、其他部分和侧边标签页）。部分完成后，命令的结果会显示在命令栏上方。在此之前，命令栏会拒绝再运行第二个这类命令（文本会保留，你可以稍后再运行）；其他命令则可正常运行。

![正在运行的命令的窗口](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## 会更改数据的命令

每个命令都会说明它对已有数据做什么，命令栏会在命令旁边用一个小标签显示出来，列表和帮助中都有：

- **破坏性**（红色）：命令会更改或删除已有数据，比如会改写全书的搜索并替换命令。将鼠标指向该标签可查看说明。
- **非破坏性**（绿色）：命令只读取数据或添加新数据，比如 `/take-backup`，它只添加一份备份，不会更改其他任何内容。

这个标签是给你看的信息；你运行命令时它不会阻止命令。[智能体](../agents.md)则会依据它行事：根据对该智能体的设置，它要么不会获得破坏性命令，要么需要先询问你，要么直接运行。下面介绍会自行请求确认的命令。

<a id="commands-that-ask-first"></a>

## 先询问的命令

改动很大的命令可以在执行前先询问。搜索并替换命令没有预览，所以在搜索之后，它们会显示在多少个条目中找到了多少处匹配，以及将把什么替换成什么，只有选择 **是** 才会更改全书；选择 **否** 则一切保持原样。这个提问会一直保留，直到你作出回答。

![/search-replace-parts 的提问](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Marginalia 自带的命令

| 命令                                 | 作用                                                                               |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | 在已打开书籍的故事中搜索和替换,与故事标签页的**搜索和替换**窗口相同。选项依次为 `true`/`false`,省略的选项使用该窗口的默认值([正则表达式](../regular-expressions.md)否,区分大小写是,摘要是,所有分支否,重新验证是);若要设置某个选项,必须同时给出它前面的所有选项。`maxHits` 会拒绝匹配数超过该值的替换;使用 `dryRun` `true` 时不会更改任何内容:返回结果会统计匹配数并列出几处示例,智能体正是借此在替换之前先查看。没有预览:搜索之后,系统会询问是否替换所找到的匹配项,只有选择**是**才会更改书籍。替换一旦开始便无法中止。 |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | 对已打开书籍的设定集条目(名称、文本和备注)执行同样的操作。 |
| `/take-backup`                       | 为当前打开的书籍创建一份备份;备份会出现在该书的**备份**标签页中。如果没有打开的书籍,则提示没有打开的书。 |
| `/get-book-info` | 已打开书籍的名称、设置、模型、总计(段落数、字数、token 数)和标签。 |
| `/list-parts [branch] [offset] [limit]` | 某个分支的各个段落:句柄、位置、大小、swipe、摘要状态和简短预览。 |
| `/get-part <part> [branch] [offset] [length] [field]` | 某个段落的文本(分片显示,或其 `instructions`、`scene`、`pov`、`present` 或 `reasoning`),以及它的生成来源。 |
| `/list-swipes <part> [branch]` | 某个段落的备选版本(swipe),并标明哪个分支显示的是哪一个。 |
| `/list-branches [offset] [limit]` | 书中的各个分支(带编号),以及各分支彼此从何处分叉。 |
| `/get-part-metrics <part> [branch]` | 某个段落的 token、耗时、模型和协议。 |
| `/show-prompt <part> [branch] [offset] [length]` | 生成某个段落时所用的提示词,按存储时的原样显示。 |
| `/search-parts <query> [limit]` | 在所有分支的段落中进行全文搜索,并显示片段。 |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | 名称或词语出现的频率和位置(默认:不用正则表达式,不区分大小写,仅搜索段落,当前活动分支)。 |
| `/compare-parts <a> <b> [branchA] [branchB]` | 两个段落之间不同的句子;`0` 以 `b` 的形式,会将段落 `a` 与模型最初生成的文本进行比较。 |
| `/count-tokens <text>`、`/count-tokens <part> <branch>` | 某段文本的 token(使用该书所用模型的分词器)、字数和字符数;如果文本是某个段落的句柄,则统计该段落。 |
| `/list-summaries [branch]` | 某个分支的摘要、它们所覆盖的段落,以及它们是否仍然有效。 |
| `/get-summary <part> [branch]` | 某个段落的摘要。 |
| `/check-summaries [branch]` | 已过时的摘要,以及导致其过时的被编辑段落。 |
| `/get-template-variables <scope> [part] [branch]` | 书籍(`global`)或某个段落(`part`)的模板变量。 |
| `/list-lorebooks` | 已打开书籍的设定集(根设定集及其子设定集),含编号、条目数、标签和子设定集。 |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | 某个设定集的条目,含其设置和预览;过滤器会保留名称或标签中包含该内容的条目。 |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | 单个条目:设置、关键词、激活方式(递归、上下文、段落范围、条件)、标签、备注、内容分级、各个部分(名称、分级、长度)及其文本(分片显示)。 |
| `/search-lore <query> [regex] [limit]` | 书中所有设定集里,名称、文本或备注包含查询内容的条目,并显示片段。 |
| `/preview-lore-activation <text> [limit]`、`/preview-lore-activation <part> <branch> <limit>` | 一次生成会为某段文本,或为与生成某个段落时类似的一轮,使用哪些条目及其原因(无过滤器;找到过滤器——在文本中,或者当设定集设有[扫描深度](../lorebooks/entries.md#entries-brought-in-by-other-entries)时在另一条目的内容中;或者因被关闭、由书籍的某个标签决定,或过滤器不在文本中而未被使用),并附上设定文本及其 token 数。文本可以是某个段落的句柄。 |
| `/list-annotations [status [part [offset [limit]]]]` | 书籍或某个段落的[批注](../books/annotations.md):除非 `status` 指定为 `resolved`、`dismissed`、`orphaned` 或 `all`,否则显示未关闭的批注。 |
| `/get-annotation <annotation>` | 单条批注的完整内容,以及其所标注段落周围的文本。 |
| `/get-book-statistics [range] [side]` | 按天统计的已打开书籍的操作记录(token、字数、段落、编辑、时间、大小):参见[写作统计](../books/statistics.md#commands)。 |
| `/get-statistics [range] [by] [side]` | 同样的内容,但针对你所有的书籍,按天或按书统计。无需打开书籍。 |

<a id="reading-the-story"></a>

### 读取故事

上面读取书籍的命令(`/get-book-info` 到 `/get-template-variables`)不会更改任何内容;它们以 JSON 文本作答,
因此智能体也可以使用。返回结果的每一行都有一个 **`handle`**:即段落(或设定集、条目)的标识符,
在添加、移动或删除段落时不会改变。段落可以用它的句柄指定,也可以用它在某个分支上的**位置**指定,故事的第一个
段落为 `1`;分支可以用其中任意一个段落的句柄指定,也可以用从 `/list-branches` 开始的**编号**指定(编号按分支末端的创建顺序排列,
因此添加或删除分支时编号会变化)。位置和编号更便于键入,
而智能体应当使用句柄,更改故事的命令则只接受句柄。不指定分支时,命令作用于
活动分支。列表用 `offset` 和 `limit` 分页,长文本被切成分片(`offset`、`length`),返回结果会给出
总长度。与其他命令一样,选项是按位置传递的:若要设置某个选项,必须同时给出它前面的所有选项。

读取设定集的命令(`/list-lorebooks` 到 `/preview-lore-activation`)用法相同,并且只能访问已打开
书籍的设定集:根设定集及其子设定集。设定集用它的**句柄**或从 `/list-lorebooks` 开始的**编号**指定(根设定集为 `1`),条目则用它的
**句柄**或它在设定集中的**编号**指定,按设定集中的顺序排列(第一个条目为 `1`);添加或移除条目或子设定集时,编号会变化。
不指定设定集时,使用根设定集。
<a id="changing-the-story-and-the-lore"></a>

### 修改故事与设定

这些命令会修改当前打开的书（或智能体的工作副本，智能体的修改都会写入其中）。部分、设定集或条目一律通过它的**句柄**来指定，而不是通过位置或编号：添加或删除内容时，位置和编号都会变动，读取时正确的位置，到写入时可能已经是另一个部分了。各选项仍按位置给出。会删除文字或数据的命令是 `DESTRUCTIVE`，并会请你确认（智能体则由它的破坏性模式来管控）；添加和修改则不需要确认。修改故事可能会让摘要过时（摘要带有它所描述的故事的哈希值）：回复中会列出这些摘要，并说明该怎么做，如果摘要仍然准确就用 `/revalidate-summaries`，否则用 `/regenerate-summary`。

| 命令 | 作用 |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | 把某个部分文本中的 `old` 替换为 `new`；`old` 必须恰好出现一次，否则不会做任何修改，错误信息会告诉你它出现了多少次。`field` 则改为编辑该回合的 `instructions`、`scene`、`pov` 或 `present` 字符。 |
| `/replace-part-text <part> <text> [field]` | 替换某个部分的全部文本。会先询问确认。 |
| `/append-to-part <part> <text> [separator]` | 在某个部分的末尾添加文字，前面空一行，除非 `separator` 另有说明。 |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | 修改某个部分的生成依据，重新生成该部分时会沿用这些内容；空文本会清空该字段，省略的字段保持不变。 |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | 在当前分支的最后一个部分之后，或在 `parent` 之后（形成新分支）写入一个新部分；它会成为当前分支的末端。 |
| `/insert-part <text> <part> [before]` | 在 `part` 之后（当 `before` 为 `true` 时则在它之前）向故事中插入一个新部分。原本跟在那个位置之后的所有内容（包括所有分支）现在都接在新部分之后；不会删除或重做任何内容，所以其他部分会保留各自的摘要和数据，只是位置后移一位。覆盖该位置的摘要会过时（回复中会说明是哪些）。在分支末尾时，效果与 `/create-part` 相同。 |
| `/branch-part <part>` | 复制一个部分（连同它的摘要）放在它旁边，作为开启新分支的新备选，并让这个副本成为当前末端。 |
| `/delete-part <part>` | 删除一个部分及其摘要；跟在它后面的部分会保留。会先询问确认。 |
| `/switch-branch <part>` | 让经过某个部分的分支成为当前分支。 |
| `/set-summary <part> <text>` | 替换某个部分上的摘要文本。 |
| `/remove-summary <part> [unwind]` | 移除某个部分的摘要（`unwind` 会恢复被元摘要取代的内容）。会先询问确认。 |
| `/revalidate-summaries [part]` | 声明已过时的摘要仍然符合故事内容（针对当前分支的全部摘要，或仅针对该部分的摘要）。请只在你核对过之后使用。 |
| `/regenerate-summary <part>` | 让模型重新生成某个部分上的摘要。速度较慢，会消耗 token。 |
| `/create-meta-summary <from> <to>` | 让模型把从 `from`（最新的）部分一直回溯到 `to` 的摘要合并为一条。速度较慢，会消耗 token。 |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | 让模型写出下一个部分，作用与 **New turn** 按钮相同。速度较慢，会消耗 token；同一本书一次只运行一个生成任务，其余的需要等待。`profile` 指定智能体的某个模型配置。 |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | 让模型为某个分支的最后一个部分写另一个版本。你省略的内容会取自该部分。 |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | 让模型重新写某个分支的最后一个部分，并替换它的文本。会先询问确认。 |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | 让模型根据你的指示重新写任意一个部分（参见[重写某个部分](../books/story-editor.md#redrafting-a-part)），并替换其文本。`prompt` 是用来代替本书默认提示的重写提示，`profile` 是智能体的某个模型配置，`apply` `false` 只返回文本。`DESTRUCTIVE`；会先询问确认。速度较慢，会消耗 token。 |
| `/impersonate [instructions] [outline] [prompt]` | 让模型代你起草下一回合的指示（参见[起草指示](../books/story-editor.md#drafting-the-instructions)）并返回文本；不会修改任何内容。`instructions` 是这个部分要写的内容（留空则顺着故事的走向继续），`outline` 是给模型看的故事计划，`prompt` 是用来代替本书默认提示的代入提示。仅供你在命令栏中使用：[智能体](../agents.md)无法使用它。速度较慢，会消耗 token。 |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | 修改本书的描述性设置；只修改你给出的值。 |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | 替换本书的提示模板。每个模板都会先经过检查。`DESTRUCTIVE`：有问题的模板会破坏之后的每一次生成。 |
| `/set-book-tags [add] [remove]` | 为本书添加和移除标签（以逗号分隔）。 |
| `/set-book-history-limit [maxVersions]` | 设置本书的[历史记录](../books/version-history.md#how-many-versions-are-kept)保留某个部分的多少个版本（`0` 表示从现在起不再保留）；不带数字则表示本书不设上限。文件夹、用户和管理员设定的上限仍然有效。不会删除任何版本。 |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | 向某个设定集添加一个条目（未指定时为根设定集；没有设定集的书会先得到一个，名称与书相同）。`keys` 是以逗号分隔的关键词列表；`filteringMode` 为 `KEYWORDS_OR`（默认）、`KEYWORDS_AND`、`TEXT` 或 `REGEX`。模板或正则表达式的问题会被保存并报告出来。 |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | 修改你给出的字段。 |
| `/delete-lore-entry <entry>` | 删除一个条目。会先询问确认。 |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | 设置条目某个[小节](../lorebooks/entries.md#sections)的文本（和评分）；如果没有该名称的小节，则新建一个（位于 `position`，从 1 开始计数；不指定则放在末尾）。 |
| `/rename-lore-section <entry> <section> <name>` | 重命名一个小节。 |
| `/delete-lore-section <entry> <section>` | 删除一个小节。会先询问确认。 |
| `/move-lore-entry <entry> <lorebook>` | 把条目移到本书的另一个设定集。 |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | 修改条目的标签和负面标签（以逗号分隔）。 |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | 修改条目的启用条件：`preventRecursion`、`recursionOnly` 和 `activationSummaries`（`true` / `false`）、带有 `activationParts` 的 `activationContext`（`INSTRUCTIONS` 或 `INCLUDE_PARTS`）、部分范围 `fromMessage` / `toMessage`（0 表示取消限制）以及 `condition` 模板（空文本表示移除它）。以空文本给出的值保持不变（`condition` 除外）。 |
| `/set-lore-short-version <entry> <text> [onMatch]` | 设置条目的[简短版本](../lorebooks/entries.md#short-versions)；空文本表示关闭它。`onMatch`：筛选条件匹配时发送的内容，`FULL` 或 `SHORT`。 |
| `/create-lorebook <name> [parent]` | 创建一个作为 `parent` 子设定集的设定集（未指定时为根设定集；没有设定集的书会先得到一个）。 |
| `/set-lorebook <lorebook> [name] [enabled]` | 重命名设定集，或将其启用或停用。 |
| `/add-subbook <lorebook> <subbook>`、`/remove-subbook <lorebook> <subbook>` | 修改某个设定集包含哪些设定集；设定集不能包含它自己。对于[智能体](../agents.md)，`/add-subbook` 还能恢复它之前删除的、或从其父设定集中移出的设定集（用它原来的句柄指定），连同其中的条目。 |
| `/delete-lorebook <lorebook>` | 删除一个设定集及其所有条目（根设定集除外）。会先询问确认。 |
| `/copy-lore-entry <entry> [lorebook] [name]` | 复制一个条目，连同它的字段、标签和扩展数据，放入 `lorebook`（未指定时为该条目所在的设定集），并命名为 `name`（未指定时沿用原名）。 |
| `/merge-lore-entries <entry> <from> [payload]` | 把条目 `from` 合并到 `entry` 中，并删除 `from`：`entry` 保留自己的名称和设置，并获得两者的关键词和标签，文本为 `payload`（未指定时，把两段文本依次连接起来）。小节按名称合并：`from` 中有而 `entry` 没有的小节会被添加，两者都有的小节，其文本会被连接起来（对于名为 *Unnamed* 的小节，则为 `payload`）。会先询问确认。 |
| `/copy-lorebook <lorebook> [name] [parent]` | 新建一个设定集，其中包含 `lorebook` 每个条目的副本，作为 `parent` 的子设定集（未指定时为根设定集）。原设定集的子设定集会成为副本的子设定集，而不会被复制。 |
| `/merge-lorebooks <lorebook> <from>` | 把 `from` 的所有条目和子设定集移入 `lorebook`，并删除 `from`（根设定集除外）。条目保持原样；用 `/merge-lore-entries` 合并重复的条目。会先询问确认。 |
<a id="annotations"></a>

### 批注

读取[批注](../books/annotations.md)的命令（`/list-annotations`、`/get-annotation`）和其他读取类命令一样，以 JSON 作答；
批注用它的**句柄**来指定，而对于会修改内容的命令，则用所在部分的句柄来指定部分。这些命令只改动批注，
绝不会改动故事，所以只有删除命令会先征求确认。智能体可以使用全部这些命令；当你[审阅结果](../books/annotations.md#annotations-and-agents)时，它写下的批注会进入你的书中。

| 命令 | 作用 |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | 为某个部分添加一条批注。`quote` 是从该部分中复制的段落原文：批注会附着在这段文字上，文本被编辑时也会跟着移动。如果没有引文，或者引文不在文本中，批注就针对整个部分（回复中会说明这一点）。 |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | 修改批注的内容、类型，或者模型是否能看到这条批注；文本或类型留空则保持不变。 |
| `/resolve-annotation <annotation> [status]` | 设置状态：`resolved`（默认）、`dismissed` 或 `open`。 |
| `/reattach-annotation <annotation> [quote]` | 把批注移到引文在其所在部分中找到的段落；没有引文时，批注针对整个部分。 |
| `/delete-annotation <annotation>` | 删除一条批注（可以从回收站恢复）。会先征求确认。 |
| `/scan-phrases [from to]` | 按本书的[词句监视列表](../books/annotations.md)检查当前分支的各个部分，并为每个新命中的内容添加一条批注（不使用模型）。不带参数时检查整个分支；给出两个部分时，检查从前一个到后一个之间的各部分。回复中会说明添加了多少条批注。 |
| `/generate-annotation <part> [profile]` | 让模型像[用 AI 批注](../books/annotations.md#letting-a-model-annotate)那样审阅该部分，并把发现的所有内容都添加为批注（来源为 *AI*；如果引文不在文本中，则生成针对整个部分的批注）。不会征求确认：批注是唯一的改动，而且可以标记为已解决、编辑或删除。它使用本书的模型进行审阅；当开启 *使用智能体的模型撰写书籍* 时，智能体使用它自己的模型（与 Lore Generator 命令相同），`profile` 是智能体的一个模型配置。单独运行，耗时较长，并会消耗 token。 |

<a id="the-planner"></a>

### 规划器

用于本书[规划器](../books/story-editor.md#the-planner-tab)的命令。场景用它在列表中的**序号**来指定（从 1 开始，`/get-planned-scenes`
会显示这些序号）；移动或删除场景后序号会变化，所以修改之后请重新读取列表。这些命令只改动规划器，绝不会改动故事。添加、
移动场景以及将场景标记为已完成都不会征求确认；修改场景文本和删除场景属于破坏性操作（与其他破坏性命令一样，会先询问[智能体](../agents.md)）。

| 命令 | 作用 |
|---------|--------------|
| `/get-planned-scenes` | 列出各个场景，包括序号、标题、场景设定、视角人物、在场人物、指示，以及是否已完成。 |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 在列表末尾添加一个场景。 |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 修改标题和所给出的详细信息；省略的内容保持不变，空文本则会清除该项。 |
| `/set-planned-scene-done <scene> [done]` | 将场景标记为已写完（`done` 默认为 `true`）或未写完。 |
| `/move-planned-scene <scene> <to>` | 把场景移到 `to` 指定的位置（1 为第一位，数字过大时则移到最后一位）。 |
| `/delete-planned-scene <scene>` | 删除场景。 |

需要模型来撰写或审阅的命令耗时较长：`/generate-annotation` 和两种摘要命令会显示**停止**窗口，
`/next`、`/swipe` 和 `/regenerate` 则会以流式方式写入故事（参见[耗时较长的命令](#commands-that-take-time)）。

<a id="commands-that-come-with-extensions"></a>

## 随扩展提供的命令

只要扩展已加载，你就会在列表中看到这些命令；每条命令都在其扩展的文档中有详细说明。

| 命令 | 扩展 | 作用 |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | 你保存的生成提示词，或其中某一条的文本。 |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | 结合设定集中的设定生成一条设定条目的文本，将其精简（除非 `compact` 为 `false`）并返回。不会存储任何内容。 |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | 把生成的文本精简为紧凑的设定条目文本并返回。不会存储任何内容。 |
| `/list-name-categories [<filter>]`、`/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | 虚构名字的类别，以及其中某一类别的名字。 |
| `/list-real-name-lists`、`/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | 真实名字的列表，以及从其中某一列表中挑选的名字。 |
| `/list-place-types`、`/search-places <query> [...]`、`/places-near <place> <radius_km> [...]`、`/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | 真实地点的类型、按名称、类型和国家进行的搜索、某一点周围的地点，以及两个地点之间的距离。 |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | 大纲中的故事弧和章节。 |
| `/add-arc`、`/update-arc`、`/move-arc`、`/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | 添加、修改、移动和删除故事弧（`<arc>` 是它的序号）。 |
| `/add-outline-chapter`、`/update-outline-chapter`、`/move-outline-chapter`、`/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | 对某个故事弧中的章节执行同样的操作。 |
| `/generate-arc`、`/generate-outline-chapters <arc>`、`/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Arcs 标签页的各个生成器。它们会返回结果，只有带上 `save` 才会把结果添加到大纲中。 |
| `/list-characters`、`/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | 本书的人物，以及某个人物及其备注和关系。 |
| `/create-character`、`/update-character`、`/delete-character` | [Character Tracker](../extensions/character-tracker.md) | 添加、修改和删除人物。 |
| `/list-character-relations`、`/add-character-relation`、`/update-character-relation`、`/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | 人物之间的关系。 |
| `/list-notes`、`/get-note <note>`、`/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | 本书笔记的页面（不含对助手隐藏的页面）、某一页及其文本和链接，以及搜索。 |
| `/create-note`、`/append-to-note`、`/update-note`、`/edit-note`、`/delete-note`、`/note-text <note>` | [Story Notes](../extensions/story-notes.md) | 添加页面、向页面追加内容、修改、编辑和删除页面；`note-text` 是为 {%{`{{command::note-text::Title}}`}%} 宏准备的。 |

Lore Generator、Name generator、Name provider 和 Place provider 的命令只读取：负责生成的命令会返回文本，
由你或调用它们的智能体把文本放进条目中。Arc Outline 和
Character Tracker 的命令也会改动当前打开的书的大纲和人物；只有其中的 `delete` 命令属于破坏性操作。Story Notes
同样会改动当前打开的书的页面；其中 `update-note` 和 `edit-note` 也属于破坏性操作，因为它们会替换已有的文本。

<a id="limits"></a>

## 限制

- 命令行位于桌面布局的故事标签页中。[手机视图](../phone.md)目前还没有命令行。
- 命令以你的身份在你的会话中运行，并且作用于你当前打开的书。
