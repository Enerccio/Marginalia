---
label: 故事编辑器
order: 90
---

# 故事编辑器

书籍的 **Story** 标签页是你写作的地方。它从头到尾显示[当前分支](branches-and-story-tree.md)中的各个段落。

![故事编辑器](../../images/hero-story-editor.png)

本页介绍的是桌面端布局。在手机上，故事只占一栏，大纲收在抽屉里，参见[在手机上使用 Marginalia](../phone.md#the-story)。

| 区域 | |
|---|---|
| **Outline**（左侧） | 每个段落对应一个条目，即 `#1`、`#2`……并附有该段落的数据库 ID。点击条目即可滚动到对应段落（如果该段落尚未加载，会先加载它前面的段落）。顶部显示当前分支共有多少个段落。带有[摘要](summaries.md)的段落，其条目后面会有一个小文档图标。[Chapter Marker](../extensions/chapter-marker.md) 扩展会在这里显示章节标题。 |
| **Lorebook**（左侧，位于 Outline 旁） | 用来查看本书的设定内容，带有搜索框，还可以快速编辑条目的文字，参见[设定集标签页](#the-lorebook-tab)。 |
| **Annotations**（左侧，位于 Outline 旁） | 故事段落上的[批注](annotations.md)，涵盖整本书。 |
| **Planner**（左侧，位于 Outline 旁） | 你打算写的场景，是一份手动填写的列表，参见[规划标签页](#the-planner-tab)。 |
| **Story**（中间） | 每个段落的正文，右侧是它的菜单（☰）和元数据，正文下方是底部栏。 |
| **底部栏** | 左侧是 **Summaries** 按钮（列表图标）和设置菜单（⚙），中间是命令行，右侧是 **+** 按钮。 |

新书看起来就是这样。这些全都是可以随意排布的标签页，故事本身也不例外，参见[排列标签页](#arranging-the-tabs)。侧边栏和故事之间的分隔线可以拖动，Marginalia 会记住你放置的位置（随书保存），下次打开这本书时恢复原样。

故事打开时总是停在底部，也就是最新的段落处。篇幅长的书不会一次性全部显示：只加载最后几个段落，向上滚动时再在上方添加更早的段落，而你正在阅读的段落不会移位。另一端的段落则会被卸下，因此保持加载的段落数不会超过你[账户](../account.md)中 **Parts loaded at once in the story** 设置的值（留空则全部加载）。如果你滚动得比段落加载还快，边缘处会出现 *Loading earlier parts*（或 *later parts*）标记，表示还有更多内容。在大纲中点击某个段落，或通过搜索找到它，会加载它周围的段落；开始写一个新段落则会带你回到故事末尾。

<a id="searching-the-story"></a>

### 搜索故事

大纲上方有一个搜索框，用于搜索**你当前所在分支**的文字（故事树的搜索则会搜索所有分支）。由于长篇书籍不会一次性全部加载，浏览器自带的搜索（Ctrl+F）找不到未加载段落中的文字，而这个搜索框可以。

- 输入要查找的内容，停止输入后搜索就会开始。输入多个词时，它们必须全部出现在同一个段落中；短语要放在双引号里（`"old key"`）；`*` 代表任意字符（`light*house`）。不区分大小写。
- 词语出现的每一处都算一个匹配项，并在整个分支中统一编号。搜索框下方会显示 *Match 3 of 27, in part #5*，以及一条表示当前进度的进度条。故事会滚动到该匹配项，如果周围的段落尚未加载，则会一并加载。
- **向上**和**向下**按钮分别跳到上一个和下一个匹配项（到达最后一个之后会绕回第一个）。在搜索框中按 **Enter** 等同于向下按钮，按 **Shift+Enter** 等同于向上按钮。
- 已加载段落中的所有匹配项都会在正文中高亮显示，当前所在的匹配项颜色更深。清空搜索框即可取消高亮。

在手机上，搜索框位于大纲抽屉中；显示匹配项时抽屉会关闭，要查看下一个，请重新打开它。

<a id="the-lorebook-tab"></a>

### 设定集标签页

侧边栏的 **Lorebook** 标签页让你不用离开故事就能查看本书设定集中的设定，因此想核对某个条目的内容，或改正其中一个词时，不必来回切换标签页。每次回到 *Story* 标签页时它都会重新读取，所以你在书籍的 *Lorebook* 标签页中所做的修改会立即显示出来。

- 顶部的**搜索框**只显示名称、内容、备注或过滤条件中包含所输入文字的条目（不区分大小写）。
- 条目的**钢笔图标**会打开一个小窗口，其中有它的名称、是否启用、过滤条件及其匹配方式、内容和备注；点击 **Save** 即可写入（标签、顺序和激活设置需要在书籍的 *Lorebook* 标签页中修改）。当代理正在处理设定集时，任何内容都无法修改。
- **展开按钮**（⤢）会打开[全屏设定集编辑器](../lorebooks/lorebooks.md#editing-in-full-screen)（仅限桌面端）：搜索框旁的按钮打开该设定集，某个条目上的按钮打开该条目，某个子设定集上的按钮（启用 *Include sub lorebooks* 时）打开该子设定集。关闭编辑器后，此标签页会重新加载。

- 每个条目占一行，显示名称和钢笔图标；点击箭头展开后，可以看到它的**内容**（按 Markdown 渲染）和**激活它的文字**（即 *Filtering Text/Pattern*，如果是正则表达式会附带说明）。
- **Include sub lorebooks** 会把设定集和它的每个子设定集（以及子设定集的子设定集，无论嵌套多深）分别显示为单独的行，各自的条目列在其下；点击某个设定集的箭头可以隐藏它的条目。不启用时，只列出本书设定集中的条目。
- 已关闭的条目和设定集（不会用于故事）会以暗淡样式显示。
- 如果书籍没有设定集，则只显示一条说明。

![展开了两个条目的 Lorebook 标签页](../../images/story-lorebook-tab.png)

和编辑器中的每个标签页一样，它也可以拖出来单独成为一个面板，见下文。
### The planner tab

**Planner** 标签页是一份场景列表，按你希望的顺序列出故事要经历的场景。每个场景就是写出它的那个回合的详情：用于列表显示的**标题**、**场景设定**、**视角角色**、**在场角色**和**指示**，后面这四项与新回合表单中的四个字段相同。

![Planner 标签页中的四个场景，第一个已写完](../../images/planner-tab.png)

- **Add scene** 打开一个新场景的表单；新场景会排在列表末尾。笔形按钮用于编辑场景，箭头用于上移或下移，垃圾桶用于删除。
- 场景所在行的 **+** 会在它正下方**插入一个新场景**，位于该场景与下一个场景之间。
- 场景的合并按钮会**将它与下一个场景合并**：打开的表单中，两个场景的详情已经拼接好（两个标题、场景设定和指示依次上下排列，在场角色取两者的全部，视角角色取第一个场景的；如果第二个场景的视角角色不同，表单会指出是哪一个）。改掉不合适的地方，然后按 **Merge**（或 <kbd>Ctrl/Cmd+Enter</kbd>）：两个场景就合为一个，位于第一个场景原来的位置。只有当两个场景都已完成时，合并后的场景才算完成。
- **Import from the branch** 会为书当前所在分支上（从第一个段落到最新的段落）每个带有回合详情的段落添加一个场景：包括它的场景设定、视角角色、在场角色和指示，并以指示的第一行作为标题。没有回合详情的段落会被略过；导入的场景排在已有场景之后，且标记为未完成。你可以用它来规划已写故事的重写：先导入，合并本应在一起的回合，插入缺少的内容，然后在新分支或书的副本中写出这些场景。
- 场景前面的方框表示它**已完成**（已写出）：标题会加上删除线，场景会变暗。程序不会替你检查，写完场景后请自己勾选。列表上方的一行会统计已完成的场景数。
- **点击某个场景**，可将它的详情填入**新回合表单**（表单会打开，其中填好了该场景的场景设定、视角角色、在场角色和指示；原有内容会被替换），确认满意后按 **Generate**。在手机上，抽屉会先关闭。
- **Write automatically** 会按顺序一个接一个地写出接下来尚未完成的场景，无需你点击任何东西。你可以选择写几个（默认全部）。每个场景都会走完你生成一个段落时的完整流程：先根据场景详情生成段落，然后执行[生成段落之后的步骤](#what-follows-a-generated-part)（自动批注和重写、翻译器、追踪器、音频，视书的设置而定），接着场景被勾选为已完成，再开始下一个。
  - **Summarize while writing**（默认开启）可避免提示词丢失较早的场景：每写完一个场景，如果没有[摘要](summaries.md)的段落累计超过 **Summarize when the text without a summary is over**，就会为它们生成摘要，但至少会有 **Keep the newest text without a summary** 的内容保持原样。摘要总是在某个段落的末尾处结束。将旧摘要合并为[元摘要](summaries.md#meta-summaries)仍需你自己操作。
  - 在[运行面板](#the-panel-of-the-runs)中它的条目上按 **Pause**，会让手头的工作（当前场景，或其段落之后的步骤）先完成，然后在下一个步骤或场景之前停住；按 **Resume** 继续。它也会暂停场景段落之后的步骤：在场景写作过程中暂停，可以在批注之前先看看它；在批注过程中暂停，可以在重写之前修改批注。在任一条目上按 **Resume**，两者都会继续。
  - 如果段落之后的某个步骤需要等你确认，它就不会启动：例如在添加批注前会先询问的自动批注，或应用前会先询问的重写。请先让书不经询问直接采用它们（或将其关闭）；提示消息会指出是哪些步骤。
  - 整个运行在[运行面板](#the-panel-of-the-runs)中是一个条目 *Planned scene 2 of 5: …*，按它的 **Stop** 会就地停止：已经写完的场景保持勾选，手头的场景不会勾选（它的段落仍保留在故事中）。关闭页面也会使它停止，某个步骤失败时同样如此；届时会有消息告诉你写了多少个场景。

  ![Write automatically：写几个场景，以及途中的摘要](../../images/planner-write-automatically.png)
- 场景随书一起保存，因此会包含在书的备份和副本中。模型也可以添加场景：Arc Outline 扩展的[情节向导](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)和[代理](../agents.md)可以通过[命令](../commands/index.md#the-planner)读取和修改规划器；它们添加的内容会立即显示在列表中。

![新场景的表单](../../images/planner-scene-dialog.png)

![点击场景后，新回合表单会填入它的详情](../../images/planner-new-turn.png)

与编辑器中的其他标签页一样，它也可以拖出来单独成为一个面板，见下文。

### Arranging the tabs

编辑器由一组标签页组成：**Story** 本身（各个段落及其下方的底栏）、**Outline**、**Lorebook**，以及[扩展](../extensions/index.md)添加的标签页（Characters、Arcs、Side Query……）。拖动标签页的标题即可重新排列它们（仅限桌面端，手机上保持单栏布局，大纲放在抽屉里）。新书的 Outline 和 Lorebook 位于左侧的一个面板中，Story 单独占据右侧的一栏；你可以把故事放在任何位置，例如放在中间，两边分别是大纲和设定，或者放在大纲上方：

- 将标签页放到某一栏中面板上方、之间或下方出现的虚线条上，即可将它**分离**为该栏中一个独立的面板；同一栏中的面板上下堆叠。
- 将它放到左侧、右侧或各栏之间的竖长条上，即可**将它分离到侧边**：它会独占一栏，与其他栏并排。用分隔条加宽编辑器，可以为更多的栏腾出空间。

面板和栏之间由分隔条隔开：拖动它们，给每个面板留出所需的空间。各部分的大小会随布局一起保存。

![侧边栏中 Characters 单独占一栏，Side Query 位于其下方](../../images/story-editor-tabs.png)

- 将它放到另一个面板的标签页标题或主体上，即可**加入**该面板（放在某个标签页上会排到它前面，放在主体上则排到最后）。失去最后一个标签页的面板会消失，没有面板的栏也一样。

布局和大小随书一起保存，因此下次打开时以及在任何浏览器中都保持一致，每个面板当前显示的标签页也同样会保存。尚未加载的扩展的标签页会保留其位置，等扩展恢复后使用。

故事总会在某个地方：它的标签页无法关闭；与其他标签页同处一个面板的标签页，在选中其他标签页时会被隐藏。任何需要显示某个段落的操作都会把故事带回来：点击大纲条目、点击搜索结果、在[故事树](branches-and-story-tree.md)中选择分支，以及开始生成时，都会先选中 **Story** 标签页。生成过程在准备提示词时（通常只需几秒），其他标签页会被禁用；一旦模型开始写作，它们就又可以使用了，见[下文](#while-a-part-is-generated)。
<a id="minimizing-tabs"></a>

### 最小化标签页

除故事以外，每个标签页的名称旁都有一个小小的 **⌄**（V 形箭头）按钮。它用于**最小化**标签页：该标签页会离开所在面板（如果某个面板的标签页全部被最小化，该面板会暂时消失），它的圆形图标则出现在编辑器边缘的一条栏中。这个图标是一个带图案的彩色圆圈（大纲是列表，设定集是书本，批注是对话气泡，Side Query 是放大镜，等等；没有图案的扩展标签页则显示一两个字母）。将鼠标悬停在图标上即可看到它是哪个标签页。没有任何内容被关闭，标签页仍保留原先显示的内容。点击图标，标签页就会回到原来的面板和标签页中原来的位置，并显示出来。

只要有标签页处于最小化状态，这条栏就会一直存在。它顶部的按钮（旋转箭头）可以将栏按顺时针方向移到编辑器的下一条边：左、上、右、下。故事无法最小化，所以屏幕上总会有内容。

![编辑器边缘栏中的已最小化标签页](../../images/story-minimized-tabs.png)

在你调整之前，图标按标签页名称的字母顺序排列：把一个图标拖到另一个图标上，它就会占据那个图标的位置。哪些标签页被最小化、栏的位置以及图标的顺序，都会与布局和尺寸一起随书籍保存。

<a id="maximizing-a-tab"></a>

### 最大化标签页

**双击**某个标签页的名称，它就会单独占满整个编辑器：其他标签页、其他面板和最小化标签页栏都会暂时隐藏。再次双击，一切恢复原状，面板、尺寸和所显示的标签页都与之前相同。打开另一个标签页（通过菜单或键盘快捷键）也会让一切恢复。最大化状态不会随书籍保存：重新打开书籍时，会显示它的所有面板。

<a id="the-default-arrangement"></a>

### 默认布局

新书以标准布局打开（大纲、设定集和批注在左侧，故事在右侧）。如果想把自己的布局设为标准布局，请按喜好摆放标签页（面板、尺寸、最小化的标签页、栏所在的边），然后在故事的设置菜单（⚙）中选择 **Save layout as my default**。此后，所有没有自定义布局的书籍（即你没有重新排布过的书）都会以该布局打开；你排布过的书则保留自己的布局。默认布局保存在你的用户设置中。

要回到默认布局，请在故事的设置菜单（⚙）中选择 **Restore default layout** 并确认。恢复的是你保存过的布局；如果从未保存过，则是标准布局。它只会把标签页移回原位（并清除尺寸和最小化状态）：你的文字、各面板当前显示的标签页以及扩展的标签页都会保留，其中扩展的标签页会放在第一个面板中。

<a id="writing-the-next-part"></a>

## 撰写下一部分

1. 点击右下角的 **+**。*New Turn Instructions* 面板会打开。
2. 填写各个字段。它们全部为选填项，但模型至少需要一些指引：

   | 字段 | |
   |---|---|
   | **Scene Setting** | 这一部分发生的地点和时间，例如*灯塔，深秋的一个暴风雨之夜*。 |
   | **POV Character** | 这一部分从谁的视角来写。 |
   | **Present Characters** | 场景中有哪些人，他们处于什么状态。 |
   | **Instructions** | 这一部分应该发生什么。 |

   *Scene Setting*、*POV Character* 和 *Present Characters* 会沿用上一部分的内容，你只需修改有变化的地方。*Instructions* 每次都是空白的。
3. 点击 **Generate**。

![New Turn Instructions 面板](../../images/new-turn-instructions.png)

新的部分会出现在末尾，并随着模型的写作逐步填充内容。对于[推理模型](../inference-providers.md#reasoning-models)，推理过程会先显示在 **View Reasoning** 下。

在生成某一部分时，**+** 按钮会变成红色的 **Stop** 按钮。停止生成后，已经写出的文字会保留为这一部分。

<a id="while-a-part-is-generated"></a>

### 生成过程中

最初几秒内，Marginalia 正在根据书籍内容组装提示词，整个书籍窗口会处于等待状态。一旦模型开始写作，就只有新的部分及其之前的部分受到限制：

- **新的部分**在完成之前无法操作：不能编辑，也没有菜单。
- **它之前的部分**保持原位：你可以编辑、批注和改写它们，但不能删除、合并或从中分支，故事也会停留在当前分支上（不能滑动切换版本，也不能切换分支）。对前面部分或设定的修改不会影响正在写作的部分：它的提示词已经组装好了。这些修改会对之后生成的内容生效。
- **其他一切都可以自由操作**：设定、书籍的设置和提示词、左侧栏的标签页（侧边提问、故事弧大纲、笔记……）以及命令栏。如果生成任务占用了模型唯一的连接，其他发给模型的请求会等到有空闲连接时再执行。
- **需要等待的操作**：第二个回合、查找和替换、向书中导入内容以及批量删除。树状图和备份标签页同样需要等待。

窗口中呈灰色的操作，即使是由命令、代理或扩展发起的，也同样会被拒绝：Marginalia 会指出是什么在妨碍操作（*This is in use: …*）。

**离开书籍会停止生成。**退出按钮会先询问你；选择 *Yes* 与点击 **Stop** 效果相同：已经收到的内容会保留。关闭浏览器标签页也是如此，而且在生成过程中关闭或重新加载标签页之前，浏览器会先询问你。网络短暂中断，或笔记本电脑合上一分钟，并不算离开：页面恢复后会显示这期间收到的内容。

当模型返回错误时（服务器无法访问、API 密钥错误、上下文过长……），错误信息会显示出来。如果还没有收到任何文字，故事会保持原样：新的部分或新的滑动版本会被移除，重新生成的部分则恢复原来的文字。出错前已经收到的文字会保留，和点击 **Stop** 时一样。解决问题后再生成一次即可。

这些字段以何种方式进入提示词，由书籍的[用户提示词](prompts.md#user-prompt)决定。使用默认用户提示词时，模型收到的名称分别是 *Current Location & Time*、*Point of View Character*、*Characters Currently Present / State* 和 *Plot Specifications for the Next Part*。

!!!
正文使用 Markdown 书写：`*italics*`、`**bold**`、`# Heading` 等会按格式显示。带有 `#` 标题的部分会被 [Chapter Marker](../extensions/chapter-marker.md) 扩展视为一个章节。
!!!

<a id="drafting-the-instructions"></a>

### 起草指令

不知道接下来该发生什么？面板中 *Instructions* 字段下方的 **Draft Instructions** 可以让模型代替你、按你的方式来写指令。点击后会打开一个窗口，包含：

| | |
|---|---|
| **Guidance** | 这一部分应该写什么：一个粗略的想法、一个方向（“她就那封信质问他”），或者什么都不写，让模型顺着故事自然发展下去。它的初始内容是你已经在 *Instructions* 中输入的文字。 |
| **Plan of the Story** | 仅当有功能提供故事规划时才显示。[故事弧大纲](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter)就会提供，并附带当前章节的数据。只读；模型会遵循它。 |

**Draft Instructions** 会启动模型，并将回答流式写入 **Drafted Instructions**，你可以在继续之前修改或清空其中内容；**Draft Again** 会再试一次，**Stop** 会保留已经收到的内容。在你点击 **Use as Instructions** 之前，什么都不会改变：点击后，这段文字会替换面板中的 *Instructions*（其他字段保持不变），面板会重新打开，可以直接点击 **Generate**。

模型会收到目前为止的故事（和生成时一样，较早的故事以[摘要](summaries.md)形式提供）、面板中的场景设定、视角和在场角色、上一部分的设定、作为你写指令方式示例的最近几条指令、你的指引以及故事规划。它看不到新回合会激活的那些设定集条目。这个请求使用的是[代写提示词](prompts.md#impersonate-prompt)。使用的模型是本书的模型；起草指令和其他请求一样会消耗 token。

![起草下一回合的指令](../../images/impersonate-dialog.png)

命令 [`/impersonate`](../commands/index.md) 的功能与此相同，它会返回起草出的文字。[代理](../agents.md)不能使用该命令，它们用自己的指令来写故事。
<a id="the-settings-menu"></a>

## 设置菜单

底部栏中的设置菜单（⚙）汇集了作用于整个故事的操作。**Search and replace** 位于最上方，其余各项收在子菜单中
（手机上也是如此，仅限桌面端的项目除外）：

| 子菜单 | 项目 |
|---|---|
| **Appearance** | **Change Styles For Text**、**Highlight Generated Text** 和 **Annotations in the margin**（最后一项仅限桌面端） |
| **Analysis** | **Annotate a range of parts with AI**、**Create summaries**、**Take lore notes with an agent**、**Automatic annotation**、**Phrase watch list**、**Branch Tokens**、**Lore Usage**、**Statistics** |
| **Import & export** | **Import**、**Export story**（以及用于导入或导出的扩展所提供的项目，例如 **Export instructions**） |
| **Cleanup** | **Clear history of the book**、**Empty trash of the history**、**Mass delete** |
| **Layout**（仅限桌面端） | **Save layout as my default**、**Restore default layout** |

[扩展](../extensions/index.md)带来的项目会放在与之相符的子菜单中，或放在菜单末尾。各项目的快捷键可在
*Settings → Keyboard shortcuts* 中查看，那里的项目名称会带上所属子菜单（*Analysis › Statistics*）。下面的各节会说明每个项目在哪里。

<a id="the-part-menu"></a>

## 段落菜单

每个段落的右上角都有一个菜单（☰）。**Edit**、**Discard Changes**、**Regenerate**、**Swipe**、**Redraft**、**History** 和 **Images**
直接位于菜单中，**Delete** 是最后一项，其余的分在四个子菜单里：**Annotations**（*Annotate part*、*Annotate with AI*）、**Summary**
（*Generate summary* / *View summary*、*Delete summary*）、**Inspect**（*Show Prompt*、*Compare Prompt*、*Token Usage*、*Lore Usage*）以及 **Branch & merge**（*Branch Story*、
*Merge into previous part*）。如果某个子菜单对当前段落没有任何可用项目，它就不会显示。Reviewer 会在 *Summary* 之后添加自己的 **Review** 子菜单。各项目如下：

| 项目 | |
|---|---|
| **Edit** | 将文本变为可编辑的输入框。**Save**（同一个菜单项）用于保存。开始生成或离开标签页时，尚未保存的编辑也会被保存。 |
| **Discard Changes** | 仅在编辑文本时出现：关闭输入框而不保存，段落保留上次保存的文本。如果你改动过文本，会先征求你的确认。 |
| **Regenerate** | 重新撰写最后一段，替换原有文本。仅适用于最后一段。 |
| **Swipe** | 为最后一段再写一个版本，并将旧版本保留为单独的分支。仅适用于最后一段。参见[分支与故事树](branches-and-story-tree.md#trying-another-version-of-the-last-part)。 |
| **Redraft** | 让模型按照你的指示重写这一段，适用于任何段落，参见[下文](#redrafting-a-part)。编辑文本时不可用。 |
| **History (n)** | 该段落的[文本版本](version-history.md)，并显示版本数量：可以比较版本、恢复某个版本、给版本命名。编辑文本时不可用。 |
| **Annotate part** | 为整个段落添加一条[批注](annotations.md#making-an-annotation)。若要批注某些词句，请选中它们后点击右键（**Annotate selection**）。 |
| **Annotate with AI** | 让模型[审阅该段落](annotations.md#letting-a-model-annotate)并提出批注建议。编辑文本时不可用。若要一次处理多个段落，请使用设置菜单（⚙）中的 **Annotate a range of parts with AI**；若要处理每个新段落，请使用 **Automatic annotation**（参见[批注](annotations.md#annotating-every-new-part-automatically)）。 |
| **Branch Story** | 从该段落开始一个新分支，参见[分支与故事树](branches-and-story-tree.md#branching-from-an-earlier-part)。 |
| **Merge into previous part** | 将该段落的文本并入前一段，参见[下文](#merging-a-part-into-the-previous-one)。第一段不可用。 |
| **Show Prompt** | 显示为生成该段落而发送给模型的确切提示词，分为 *YAML*、*JSON* 和 *Raw* 三个标签页。 |
| **Token Usage** | 显示生成该段落时模型上下文的使用情况：一张图表展示提示词的各个部分（给模型的指令、设定、设定中的图片、摘要、此前的故事、你的指示、为回复预留的空间），以及发送给模型的每条消息的大小。如果故事有一部分放不下，会说明有多少个段落被略去。在开始记录这项数据之前写成的段落没有图表。 |
| **Lore Usage** | 列出进入该段落提示词的[设定集](../lorebooks/index.md)条目，以及每个条目耗费的 token 数和它是如何被找到的（由提示词触发，或在设定集进行更深层扫描时由另一个条目的内容触发）。手动输入的段落、在开始记录这项数据之前写成的段落，或为没有设定集的书写成的段落，会提示没有任何记录。若要查看整本书的情况，请使用设置菜单（⚙）中的 **Lore Usage**，参见[下文](#which-lore-entries-were-used)。 |
| **Images** | 为段落附加图片，参见[图片](#images)。 |
| **Generate summary** / **View summary** | 总结截至该段落的故事，或显示已有摘要，参见[摘要](summaries.md)。 |
| **Delete summary** | 删除该段落的摘要。对于[元摘要](summaries.md#meta-summaries)，会询问你是将其展开还原还是彻底删除。 |
| **Delete** | 删除该段落，参见[下文](#deleting-a-part)。 |

*Regenerate* 和 *Swipe* 使用最后一段的回合详情（参见[下文](#turn-details)）。如果想改变接下来要发生的事，请先修改回合详情。

![段落菜单，其中 Inspect 子菜单已展开](../../images/story-part-menu.png)

![某个段落的 Token Usage](../../images/token-usage.png)

<a id="part-metadata"></a>

## 段落元数据

每个段落旁边显示：

| | |
|---|---|
| **Order #n \| DB ID: m** | 段落在分支中的位置，以及它在数据库中的 ID。 |
| **Model** | 撰写该段落的推理服务提供方。 |
| **Tokens: x (y)** | `x` 是段落文本的 token 数，`y` 是生成它的提示词的 token 数。 |
| **Words** | 段落的字词数。 |
| **Turn Details** | 撰写该段落时所依据的指示。 |

<a id="turn-details"></a>

### 回合详情

**Turn Details** 会打开撰写该段落时所依据的 *Scene Setting*、*POV Character*、*Present Characters* 和 *Instructions*。
对于最后一段，这些内容可以修改（改动会立即保存），并供 *Regenerate* 和 *Swipe* 使用。对于更早的段落，它们是只读的。

![某个段落的回合详情](../../images/turn-details.png)

<a id="editing-the-text"></a>

## 编辑文本

生成的文本完全由你修改。在段落菜单中选择 **Edit**，改好文本后选择 **Save**。编辑过的段落会按你修改后的样子发送给模型。

编辑被某个[摘要](summaries.md)涵盖的段落，会使该摘要过时；Marginalia 会在下一次生成时发现这一点并丢弃该摘要。为了避免这种情况在你不知情时发生，
**Save** 会先检查新文本：如果它会使摘要过时，就会弹出一个窗口说明有多少个摘要受影响，并提供 **Back to editing**（不保存任何内容，
编辑器保持打开，你的文本仍在其中）、**Save anyway**（摘要变为过时）和 **Save and revalidate summaries**（保存文本，摘要依然有效，
适用于不影响摘要内容的改动，例如改正错别字）三个选项。只有 **Save**（菜单、快捷键和编辑器按钮）会做这项检查；
自动保存（例如在编辑器打开时开始生成）不会询问。

<a id="keyboard-shortcuts"></a>

## 键盘快捷键

在电脑上（[手机布局](../phone.md)没有快捷键），整个写作流程都可以用键盘完成：

| 按键 | |
|---|---|
| `+` | 打开 *New Turn Instructions* 面板，光标位于 *Instructions* 中。 |
| `Ctrl+Enter` | 按打开的面板进行生成。`Esc` 关闭面板，键盘焦点回到故事。 |
| `Ctrl+.` | 停止正在进行的生成。 |
| `s` / `r` | 对最后一段执行 **Swipe** / **Regenerate**。 |
| `e` | 打开屏幕上可见部分最多的那个段落的编辑器（如果没有可见段落，则打开最后一段）。 |
| `Ctrl+S` | 保存正在编辑的段落（光标位于其文本中时同样有效）。 |
| `/` | 将光标移到命令栏（会先显示故事标签页）。 |
| `Ctrl+Shift+F` | 打开 *Outline* 标签页，并将光标移到分支搜索框中（`Enter` / `Shift+Enter` 跳到下一个 / 上一个匹配项）。 |
| `Ctrl+Shift+H` | 打开本书的 *Search and replace* 窗口。 |
| `a` | **Annotate selection**：为段落中选中的文本添加批注。 |
| `Alt+PageDown` / `Alt+PageUp` | 显示下一个 / 上一个标签页，按布局顺序遍历所有面板中的标签页，到头后从头循环。 |

不带 `Ctrl`、`Alt` 或 `Meta` 的按键（例如 `+`、`s`、`r`、`e`、`a`、`/`）只在没有任何文本框获得焦点时生效，
因此绝不会妨碍打字。这些快捷键在打开的书的故事标签页中生效，当上面还打开着其他窗口时不生效。各按钮的工具提示中会显示对应按键，最后一段的菜单也会在 *Edit*、*Regenerate* 和 *Swipe* 后面显示按键。在 Mac 上，凡是写着 `Ctrl` 的按键，用 `Cmd` 同样有效（除非你已把那个 `Cmd` 按键指定给了其他操作）。每个按键都可以在
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts) 中更改。
<a id="deleting-a-part"></a>

## 删除段落

**Delete** 会把段落从故事中移除。它后面的段落会保留下来，并接在它前面的段落之后，所以删除故事中间的一个段落，只是把它抽掉而已。删除最后一个段落时，它前面的段落会成为该分支新的结尾。

<a id="deleting-many-parts-at-once"></a>

### 一次删除多个段落

设置菜单（⚙）中有 **Mass delete**。打开它后，每个段落左侧会出现一个复选框，故事下方会出现一个工具栏，显示已勾选段落的数量和一个 **Delete** 按钮。勾选你想去掉的段落（滚动时勾选状态会保留，因为故事每次只加载一部分段落）；在复选框上 **Shift + click**，会勾选（或取消勾选）它与你上一次点击的复选框之间的所有段落；已勾选的段落会染上红色。然后按 **Delete**：确认之后，段落会逐个删除，期间显示一个无法中止的进度条。删除方式与删除单个段落相同：被删段落后面的段落会接在它前面的段落之后，被删的段落进入回收站。之后故事会重新显示，批量删除模式随之关闭。点击工具栏中的 **Cancel**，或再次选择 **Mass delete**，会关闭该模式而不删除任何内容。开始一次生成也会关闭它。如果某个已勾选的段落正被某个窗口或翻译任务处理，它会保留在故事中，Marginalia 会告诉你是什么占用了它。

![批量删除模式，已勾选若干段落](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## 改写段落

**Regenerate** 和 **Swipe** 只对最后一个段落起作用，而且是从头重写。**Redraft** 可用于任何段落，包括故事中间的旧段落，并且会保留你没有要求修改的内容。在段落菜单中选择 **Redraft**：

1. 在 **Instructions for the redraft** 中写明要改什么：*增加两人之间的对话*、*把打斗写得更长*、*删掉对地图的解释*、*结尾保持原样*。如果指示留空，则会按相同的情节把该段落重写一遍。
2. 如果希望段落变得 **Shorter**（更短）或 **Longer**（更长），请选择 **Length**（默认是 **Same length**，即长度不变）：相应的要求会以一句话附加在你的指示之后（参见 [Redraft Shorter Prompt 和 Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)）。
   选择 **Redraft**。文字会以流式方式出现在 **Redrafted text** 中；**Stop** 可提前结束。想再试一次就选择 **Redraft again**，也可以换一套指示。**Differences** 会逐词显示与原段落相比有哪些改动。
   如果该段落有未解决的[批注](annotations.md)，**Deal with the open annotations of the part**（默认勾选）会把它们一并交给模型，**Apply** 时会将它们标记为已解决。
3. 改写后的文字位于一个仍可编辑的文本框中（点击其角落的图标，可让它扩展到容纳全部文字），**Differences** 会随你的编辑而更新。**Apply** 用它替换段落原文；**Close** 则将它丢弃。在 **Apply** 之前，书中的任何内容都不会改变。

![改写窗口：指示、新文字和差异对比](../../images/redraft-dialog.png)

模型会收到[改写提示词](prompts.md#redraft-prompt)，其中包括：该段落；你的指示；该段落之前的故事（较早的内容在有有效[摘要](summaries.md)时以摘要形式提供，其余为原文；放不下全部内容时，优先放入最新的段落）；该段落之后的故事，能放多少放多少（最多占可用空间的四分之一）；设定集目前为该段落提供的设定（会按该段落所在的回合重新计算，因此对条目的修改也能反映到改写中；只有当书中没有设定集时，才使用写作该段落时用到的设定）；本书的叙事视角、时态和文风；以及产生该段落的那个回合的场景设定、视角角色、在场角色和指示。提供该段落之后的故事，是为了让新文字依然能衔接上后文：后续段落所依赖的事件应当保留。

段落的位置、摘要、图片以及生成信息都会保留；被替换的是文字、字数和 token 数，该段落会算作已编辑。应用改写与在编辑器中按 **Save** 一样，都是一次编辑，因此描述旧文字的[摘要](summaries.md)会过时，Marginalia 会告诉你有多少个。该段落自身的摘要也是其中之一。

当有摘要描述该段落时（该段落自身带有摘要，或该分支中更新的某个段落带有摘要），窗口中会出现复选框 **Revalidate the summaries this redraft makes outdated**，默认不勾选。如果这些摘要的内容依然正确（改写只改了措辞，没有改变发生的事情），就勾选它：**Apply** 时会重新计算它们的哈希值，使其保持有效。如果情节有变化，请不要勾选，并重新生成摘要。

该窗口不会挡住你操作故事，参见[在窗口旁继续工作](#working-beside-the-redraft-and-annotation-windows)。

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### 在改写窗口和批注窗口旁继续工作

在电脑上，**Redraft** 和 **Annotate with AI** 窗口位于故事右侧，故事仍可正常使用：模型写作时，你可以阅读、滚动和编辑故事。拖动窗口标题可移动它，拖动边缘可调整大小。标题栏中的箭头（⌄）会把窗口收进页面左下角的[运行任务面板](#the-panel-of-the-runs)：模型继续工作，**Open**（或点击该条目）可把窗口调回来，**Stop** 则停止模型（模型完成后，**Close** 会关闭窗口）。在手机上，这些窗口仍会盖住故事，但收起方式相同。

![模型写作时位于故事旁的改写窗口，以及左下角面板中的运行任务](../../images/redraft-beside-story.png)

**Close 和 Stop 是两回事。** 窗口自身的 **Stop** 会停止模型，窗口保留已经收到的内容。模型工作时点 **Close** 并不会停止它：窗口会收进面板，模型继续在队列中运行；等你再次打开窗口，它的回答就在里面。关闭一个模型已经完成的窗口，或在面板中对它点 **Close**，窗口就彻底消失了；关闭书籍或浏览器标签页也会让已收起的窗口停止运行。其他需要等待模型的窗口也是如此：**摘要**（以及 *Create summaries*、*Rewrite all summaries*）、[Reviewer](../extensions/reviewer.md)、书籍简介、设定和大纲生成器、图片和漫画生成器，以及 Beta Readers 的角色画像撰写器。有声书的 *Studio* 和 *Convert* 窗口同样不会阻塞页面；关闭它们从来不会中止转换。

当某个段落上有打开（或收起）的窗口时，段落菜单旁会显示它正在做什么（*Redrafting · The book*），并且该段落的 **Regenerate**、**Swipe**、**Redraft**、**Annotate with AI**、**Merge into previous** 和 **Delete** 会停用，以免窗口丢失它所对应的段落。段落仍然可以编辑。关闭书籍会关闭它的窗口并停止相应的模型。[翻译器](../extensions/real-language-translator.md)正在处理的段落同样会显示 *Translating the speech of the part...*，而且两个翻译器绝不会同时处理同一个段落：第二个会提示该段落正在使用中。

- 当你对整段改写点 **Apply**，而该段落在窗口打开之后被改动过（你在此期间编辑了它），Marginalia 会先询问你：此时 **Differences** 会把段落的当前内容与改写结果进行比较，让你看清应用后会替换掉什么；请选择 **Apply anyway** 或 **Cancel**。如果段落已被改动，设为[自动应用](annotations.md#annotating-every-new-part-automatically)的改写不会自动应用，窗口会等你来处理。
- 如果在你对改写点 **Apply** 或添加批注之前，该段落已被删除，窗口会告知你，不写入任何内容，然后关闭。
<a id="the-panel-of-the-runs"></a>

### 运行面板

此刻所有正在用模型处理你书籍的任务，都列在每个页面的左下角：生成、改稿或批注，[Real Language](../extensions/real-language-translator.md) 或 [Conlang](../extensions/conlang-translator.md) 翻译器的翻译，摘要重写，Knowledge Tracker 阅读故事，[Audiobook](../extensions/audiobook.md) 转换，命令栏中耗时较长的命令（*Draft instructions*、摘要等：它的窗口停在侧边，可以像其他窗口一样收起），以及正在工作的[智能体](../agents.md)。那些需要你等待回答的窗口，在模型回答期间也会列出：**Impersonate**、帮助助手、快速翻译、Conlang 设计器，以及 Side Query（及其标签页命名）、Beta Readers 或情节向导的对话。面板列出的是你在**所有已打开页面**（另一个标签页、手机）上的任务，而不只是在当前页面启动的任务。没有任务在运行时，面板不显示。
Knowledge Tracker 和 State Tracker 的窗口也是面板中的一个条目：在模型工作时关闭它，它就会收进面板。

![展开的运行面板：改稿已收进其中，显示模型文本的末尾以及 Open 和 Stop](../../images/runs-panel.png)

- **收起时**，它是一个小条：显示第一个任务、另外还有几个（*Translating the speech of the part... · 2 more*），模型工作时还有一个移动的进度条。点击即可展开列表；当你把某个窗口收进面板时，它会自动展开。
- **展开时**，每个任务会显示它在做什么、属于哪本书、已运行多久、在等什么，以及模型所写内容的末尾：
  - 当模型正忙于其他请求时，显示 *Waiting for the model: 2 requests before this one*（参见[推理提供商](../inference-providers.md)中的 *Connections*）；
  - *The model is thinking...* 或 *The model is writing...*，下方显示其思考或回答的末尾；
  - 当任务在等你做决定时，显示 *Waits for you*（待应用的改稿、待审阅的 Knowledge Tracker 建议、生成前 Prompt Inspector 的询问、待你允许的情节向导命令）。
- **Pause**（用于[生成段落之后的后续步骤](#what-follows-a-generated-part)和规划器的 **Write automatically**）会让正在进行的步骤完成，然后在下一步之前暂停任务：步骤仍在进行时显示 *Pauses after this step*，之后显示 *Paused, goes on at ...*（或 *Paused until you resume it*）。**Resume** 让它继续。

  ![运行面板中一个已暂停的 Write automatically 任务，带有 Resume 和 Stop](../../images/runs-panel-paused.png)
- **Stop** 停止任务，无论它是在哪里启动的。**Open**（或点击条目）会重新显示已收起的窗口（仅限在打开它的那个页面上）或任务本身；当任务在等你时，这个按钮是 **Review**。Knowledge Tracker 的任务会在当前页面打开它所属的书（前提是这里没有打开别的书；否则会先请你关闭那本书），切换到 Knowledge 标签页并显示审阅内容。智能体的 **Stop** 会将其暂停。**Close** 会彻底关闭窗口（并停止它的模型）。
- **已结束的任务**会在列表中保留两小时，排在运行中的任务下方，并显示结果（*Completed*、*Failed*）和耗时：翻译、摘要、某个段落的后续步骤、智能体会话、导入，以及在你离开页面后仍继续进行的工作。**Close** 将其从列表中移除。故事的生成以及你停止的任务不会保留。
- 在电脑上，你可以拖住面板左侧的手柄（⋮）移动它；在这个浏览器中，它会停在你放置的位置。当它位于页面下半部分时，展开时会向上延伸，就像在原来的角落一样，并且始终保持在页面范围内。当它挡住[帮助助手](../administration/help-assistant.md)的圆形按钮时（打开书籍时两者都在左下角），按钮会让到一旁，等位置空出后再回来。

如果你启动的任务在其页面关闭后才结束，你打开着的另一个页面会发出它的[通知](../account.md#notifications)（仅限带通知的任务，例如摘要重写）。

**任务运行期间会被拒绝的操作。** 当书中有[改稿](#redrafting-a-part)窗口打开时（请先关闭或应用它），或命令栏中的某个命令即将进行生成时，不会生成下一个段落。当某个窗口或翻译正在处理前一个段落时，无法把段落合并进它；搜索替换会跳过生成过程正在写入的段落（计为已跳过）。如果一本书正在某个窗口中打开，或有其他任务在处理它，[智能体](../agents.md)就不会在这本书上启动。当多个任务排队等待同一个模型时，你的下一次生成会排在前一段落的批注、翻译或音频之前。

<a id="redrafting-only-a-passage"></a>

### 只改写某一处文字

如果只想改写几句话、保留段落的其余部分，请在段落正文中选中它们，然后**右键单击**（手机上长按）：菜单中有 **Redraft selection**。（段落的 ☰ 菜单不提供此功能，因为在某些浏览器中打开它可能会丢失选区。）窗口的用法与上文相同，但有两点区别：它会显示 **Selected text**，并且改稿结果只是用来替换选区的那部分文字。模型会拿到标记了选区的整个段落，以及周围的故事和设定，因此新文字能与前后的句子衔接。**Differences** 将选区与改写后的文字进行对比；**Apply** 用改写后的文字替换选区，段落的其余部分保持不变，选区两端的空格或换行也会保留。如果有未解决的[批注](annotations.md)，复选框只提供所标文字与选区重叠的那些批注。如果在你选中文字之后，段落又（在另一个窗口中）被修改过，**Apply** 会拒绝执行，需要你重新选择。当段落处于编辑状态时，使用的是编辑器中的选区，并且会先保存编辑内容。


<a id="what-follows-a-generated-part"></a>

### 生成段落之后的后续步骤

当你（通过页面或命令栏）生成的段落完成后，书籍可能会自动对它做进一步处理，顺序如下：

1. **Annotate**：[自动批注](annotations.md#annotating-every-new-part-automatically)审阅该段落。
2. **Mark phrases**：[短语监视列表](annotations.md#watching-for-phrases)为找到的短语添加批注（不使用模型）。
3. **Redraft**：根据批注重新撰写该段落。
4. **Translate**：[Real language](../extensions/real-language-translator.md) 和 [Conlang](../extensions/conlang-translator.md) 翻译器翻译其中的对白。
5. **Knowledge** 和 **State**：[Knowledge Tracker](../extensions/knowledge-tracker.md) 和 [State Tracker](../extensions/state-tracker.md) 同时阅读该段落。
6. **Audio**：[Audiobook](../extensions/audiobook.md) 将其制作成音频。

只有书中已开启的步骤才会运行。它们在服务器上运行，因此可以关闭页面；这些步骤在[运行面板](#the-panel-of-the-runs)中合为一个条目：*After part 14: Annotate ✓ · Redraft … · Translate*，附带模型的文本和一个 **Stop**。会改动正文的步骤排在前面，这样追踪器和音频拿到的就是最终文本。需要等你处理的步骤（要挑选的批注或改稿）会打开自己的窗口，条目上还有 **Review**，可在另一个页面中打开它。

- 条目上的 **Pause** 会让正在进行的步骤完成，并暂缓下一步，例如让你在批注之后、改稿运行之前修改或添加批注。条目显示 *Paused, goes on at ...*；**Resume** 让它立即继续。超过[你的设置](../account.md#general-settings)中 **Minutes a paused run waits** 指定的分钟数后（除非你修改过，否则为 15），它会自动继续；设为 0 则一直等到你按下 **Resume**。暂停期间 **Stop** 仍然有效；暂停状态和其他部分一样保存在服务器上：关闭页面不会有任何影响。
- 按下 **Stop**、关闭正在等你处理的窗口，或某个步骤失败，都会让流程就此结束：已完成的内容保留，其余步骤不再运行，并会有一条消息列出剩下的步骤，供你手动完成（每个步骤在段落上都有对应的操作）。
- **改稿**运行期间，无法生成下一个段落（系统会告诉你是被哪个任务阻止的）；其他步骤运行期间则可以。
- 在段落的文本定稿之前，无法删除它；重新生成该段落会终止其旧版本的后续步骤。
- [智能体](../agents.md)通过自己的命令执行这些步骤：由智能体生成的段落不会触发任何后续步骤。
<a id="merging-a-part-into-the-previous-one"></a>

## 将段落合并到上一段

如果模型在一句话中间停了下来（达到回复长度上限，或连接中断），让它“继续”写同一段文字往往并不可靠。更好的做法是写下一段（*从上一段停下的地方接着写*），然后在第二段的菜单中用 **Merge into previous part** 把两段接起来。随后会打开一个确认界面：

- **Join the texts with**：空行、换行、空格或不加任何内容。程序会根据上一段文字的结尾预先选好：如果上一段以完整的句子结束，就另起一段；如果是被截断的，就用空格连接。
- 两个回合的**场景设定**、**视角角色**、**在场角色**和**指令**会合并到可编辑的字段中。两个回合开头相同的内容只保留一次（例如“Write the duel. Keep it short”和“Write the duel. Add rain”合并后得到前者，下一行是“Add rain”）。
- **Data**：逐项列出两个段落所保存的值（例如故事的[变量](../templates/macros.md)和扩展的数据），并标明该值是相同、不同，还是只有其中一段才有。合并后的段落会保留**较后一段**的值（因为那是故事当前所处的状态），除非你为某一项选择上一段的值，或将该值舍弃。相同的值默认隐藏，需要时可以显示出来。

![将段落合并到上一段之前的确认界面](../../images/part-merge-dialog.png)

上一段会保留它的位置、摘要以及生成方式（提示词、模型、时间）；它会得到拼接后的正文、拼接后的推理内容和图片，字数和 token 数会重新计算。被合并的段落会被删除（可以在[回收站](../trash.md)中找到），原本接在它后面的内容则改为接在上一段之后。涵盖这两段的摘要会像编辑之后一样变为过期。被合并段落的[历史记录](version-history.md#backups-copies-and-the-trash)会被移除，保留下来的段落会将拼接后的正文记为一个 **Merged** 版本。如果该段落是全书的第一段，或者它的前一段还有其他续写（该段落的 swipe），就无法合并：请先删除它们，或将它们变成分支。

<a id="images"></a>

## 图片

段落可以附带图片：地图、角色肖像、插图等。在段落菜单中选择 **Images**，即可打开该段落的图片列表。

![段落的 Images 对话框](../../images/images-dialog.png)

- **Add image**（或将文件拖放到上面）用于上传不超过 10 MB 的 PNG、JPEG、GIF 或 WebP 图片。由于 Word 和 PDF 文件无法包含 WebP，WebP 图片在上传时会被转换为 PNG。
- **Caption** 显示在图片下方，可以留空。
- **Position in the part** 是一个 3x3 的网格。列表示图片在正文的哪一侧（左、中、右），行表示它在正文中的位置：上排在正文之前，中排在正文中间，下排在正文之后。点击某个方格即可选定。
- **Text flows around the image** 让文字环绕图片，而不是只排在图片的上方和下方。图片靠左或靠右时，文字排在图片旁边。图片位于中间列时，文字分布在它的两侧：该行位置上的几个文本块（约 400 个字符，至少两个文本块）会分成两栏，前一部分在图片左侧，其余在右侧，因此阅读时先从上到下读左栏，再接着读右栏。同一位置的两张图片会在两栏之间上下排列。如果正文没有足够的内容分成两栏（只有一个段落，或这些文本块已经被上方的版块占用），图片就会单独成块并居中显示。
- **Width** 是图片宽度占正文宽度的百分比。**Automatic** 保持图片原有尺寸（但不会宽过正文；两侧都有文字的图片为 30 %）。文字在旁边环绕的图片最宽为 60 %，两侧都有文字的图片最宽为 40 %，以便给文字留出空间。图片高度按原有比例缩放。
- 垃圾桶按钮用于从段落中移除图片。

![图片的位置：位于中间，文字环绕](../../images/images-position.png)

**Preview as in the viewer**（对话框中的一个按钮；当段落带有图片时，段落菜单中也有同名条目）按照[阅读器](publishing.md)的显示方式呈现该段落，并采用本书的文字样式：图片出现在你放置的位置，还可以在宽屏和窄屏（手机）之间切换。预览使用的是编辑器中当前的文字，无论是否已经保存。

![预览：正文分为两栏，图片位于两栏之间](../../images/images-preview.png)

故事编辑器本身并不使用图片位置：它把图片以列表形式显示在段落正文下方。图片位置由阅读器和[导出功能](export.md#images)使用。

图片插在正文的什么地方，并不依赖随图片保存的数字：正文只会在文本块之间断开（段落、列表、引用和代码块永远不会被切开），因此即使你编辑了文字，图片仍会留在应在的位置。“中间”指最接近正文中点的那个文本块间隙；位于下排且设置了文字环绕的图片，会放在最后一个文本块之前，这样至少有这一块文字排在它旁边。同一位置的图片保持列表中的顺序；位于同一位置且彼此相邻（并且没有设置文字环绕）的图片，如果宽度放得下，会并排成一行。在 PDF 和 Word 中，设置了宽度的图片也会这样排列。

图片**不属于正文**。模型永远看不到它们，它们不会进入提示词，不计入 token，也不会影响[摘要](summaries.md)。它们也不是 Markdown：写在正文里的 `![](...)` 链接并不是段落的图片，请改用 **Images**。

须知：

- **Regenerate** 会保留段落的图片，即使生成失败也一样。**Swipe** 会写出一个新段落（与旧版本并列的新版本），新段落起初没有图片。**Branch Story** 会把图片复制到新段落。
- 图片归属于你的账户。在[阅读器](publishing.md)中，已发布书籍的读者也能看到它们，除非你在本书的 *About* 标签页中取消勾选 **Show the images to readers**。
- [备份](backups.md)会记录段落有哪些图片，但不包含图片文件。将备份恢复到另一个账户或另一套安装环境时，得到的段落不会带有图片。
- 从段落中移除图片，只是将它从该段落上取下。文件依然存在，并仍列在[资源](../resources.md)中，你可以在那里下载、替换或删除它。在那里删除图片，会将它从所有使用它的段落中移除。文件本身仍保留在数据文件夹中。

<a id="summaries"></a>

## 摘要

底部栏中的 **Summaries** 按钮（位于设置菜单 ⚙ 左侧）用于打开当前分支的摘要总览，可以在其中编辑、删除摘要，或将它们合并为元摘要。按钮的工具提示会显示正在使用的摘要在提示词中占用多少 token。参见[摘要](summaries.md#the-summaries-overview)。

<a id="how-much-of-the-context-the-story-takes"></a>

## 故事占用了多少上下文

设置菜单（⚙）中有 **Branch Tokens**。它能让你在生成任何内容之前，就看到当前分支的故事在提示词中占多大分量：一条表示**不使用摘要**时的故事（所有段落），一条表示**使用摘要**时的故事（摘要加上最新摘要之后的段落）；另有一张表格，列出段落数、token 数以及占**提示词预算**（本书所用模型的上下文减去为回复预留的空间）的比例。只有仍然与故事内容相符的摘要才会计入；不再相符的摘要会单独列出名称，它们在生成段落时会被舍弃。设定资料、系统模板和本回合的指令也占用同一份预算。如果模型没有设定上下文大小，表格中就不会显示比例。

![Branch Tokens](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## 哪些设定条目被用过

设置菜单（⚙，**Analysis**）中的 **Lore Usage** 会告诉你，书的设定集里哪些条目在生成时被用到过，哪些从未用到，
这样你就可以根据条目的实际作用来精简设定集，而不必靠猜。每次生成都会记录有哪些条目进入了提示词
（以及每个条目占用的 token 数）；这个窗口把各个部分的记录汇总起来：

- **Parts** 选择统计范围：**Active branch**（当前分支），或 **All branches**，即书中的所有分支和所有备选版本（swipe）。
- **From part** 和 **To part** 限定部分的范围，编号与大纲一致（分支的第一个部分是 1；统计所有分支时，编号表示该部分
  在树中的深度）；留空则表示从开头、到结尾。
- **Show** 只保留在所统计的部分中 **Never used**（从未使用）、**Sometimes used**（有时使用）或 **Always used**（总是使用）的条目。

![Lore Usage 窗口](../../images/lore-usage.png)

表格中，书的各个设定集里的每个条目占一行，使用最多的排在最前面：条目所属的设定集，它是从未、有时还是总是被使用，
在多少个部分中用过（相对于有记录的部分，并附百分比），在这些部分中总共消耗的 token 数和每次使用消耗的 token 数，以及
最早和最后用到它的部分。点击表头即可排序。如果某个条目以前用过，但现在已不在书的设定集中（被删除、被移走，或者
它所在的设定集已停用、不再属于这本书），它仍会留在列表里，并标记为 *not in the lorebook now*；已删除的条目没有名称。

只有带记录的部分才会计入统计：手动输入的部分、在 Marginalia 开始保存这项记录之前写成的部分，或者在书还没有设定集时
写成的部分，都没有记录，窗口会告诉你这样的部分有多少。*Always used* 的条目可以考虑设为常驻条目，*never used* 的条目
则可以考虑删除，或者改进它的过滤条件；设定集编辑器中的 [**Preview activation**](../lorebooks/entries.md#preview-activation) 会显示某个条目现在为什么没有被触发。

<a id="text-styles"></a>

## 文本样式

底部栏的设置菜单（⚙）中有 **Appearance → Change Styles For Text**，这个子菜单按名称排序，每种样式对应一项。
如何制作样式，请参阅[样式指南](styling-guide.md)。
样式决定各部分文字的外观：字体、字号、颜色、对齐方式、标题等等。应用自带两种
不可修改的样式：**Normal**（应用本身的外观）和 **Book**（类似书籍的阅读样式，
[阅读器](publishing.md)用的就是它），你也可以在 [Settings → Styles](../account.md#styles) 中制作自己的样式。

- 第一项 **Default (...)** 跟随你的*默认样式*（即在 *Settings → Styles* 中标记的那个；如果你没有选择，
  则为 Normal）。新书没有自己的样式，显示的就是它。
- 选择其他项会把该样式保存**在这本书里**，因此它只对这本书覆盖默认样式；打勾的那一项就是
  这本书当前使用的样式。选 **Default** 可以撤销这个选择。
- 如果你删除了某个样式，用过它的书会改回你的默认样式。

![Appearance 中的 Change Styles For Text：可供选择的样式](../../images/story-style-menu.png)

在 **Book** 样式中，段落两端对齐，长单词会按照书的 **Language**（在 [About 标签页](managing-books.md#the-about-tab)中设置）
所对应的词典自动断词换行。断词由浏览器完成；
对于少数罕见语言，浏览器没有相应词典，文字就不会断词。

此前打开过旧版 *Change Styles For Text* 开关的书，会继续以 Book 样式显示，直到你选择其他项为止。

<a id="highlighting-generated-text"></a>

## 高亮生成的文字

设置菜单（⚙）中还有一个可勾选的 **Highlight Generated Text**。开启后，每个部分中由模型写出的文字
都会高亮显示，你添加或改写的内容就能一眼看出来。Marginalia 会顺着
[部分的各个版本](version-history.md)追踪文字：每个版本都与前一个版本比对，两者共有的文字仍然归
原来的作者，所以你在生成文本中键入的句子，无论模型把其余内容重写多少次，都依然算你的。
你从未编辑过的部分会整段高亮；完全由你自己写的部分则没有任何高亮。智能体（agent）写的内容算作
模型的。这个开关不会保存：重新打开页面时，它又回到关闭状态。

[关闭了历史记录](version-history.md)的部分没有版本可以追踪：它会与模型最初生成的文本
进行比较。高亮功能在[手机](../phone.md)上同样可用。

同样的统计还能算出比例：书的 **Info** 标签页中有 **Authorship of the branch** 和 **Calculate** 按钮，它会告诉你
当前分支的文字中有百分之多少是你写的、百分之多少是模型生成的，
[导出](export.md)时还可以在文件末尾附上一段相关声明。

![高亮显示的生成文字和设置菜单](../../images/highlight-generated.png)

<a id="commands"></a>

## 命令

故事下方的菜单旁边有一个**命令行**：输入 `/` 即可查看命令，选择一个后按 **Enter**
（或播放按钮）运行。命令返回的内容会显示在命令行上方的小窗口中。如何填写参数、
帮助里显示些什么，以及如何停止耗时较长的命令，请参阅
[命令](../commands/index.md)。目前命令行只出现在桌面布局的故事标签页中。
<a id="search-and-replace"></a>

## 搜索和替换

设置菜单（⚙）中还有 **Clear history of the book** 和 **Empty trash of the history**，请参阅[版本历史](version-history.md#deleting-versions)。

设置菜单（⚙）中还有 **Search and replace**，它可以一次性修改整个故事中的某个词、名字或短语。窗口中有 **Search for** 和 **Replace with** 两个输入框，以及以下选项：

![包含 Search and replace 的设置菜单](../../images/story-settings-menu.png)

![已输入搜索内容的 Search and replace 窗口](../../images/search-replace-dialog.png)

| 选项 | 默认值 | 含义 |
|---|---|---|
| **Search by regex** | 关 | 搜索文本是一个[正则表达式](../regular-expressions.md)，替换内容可以引用其中的分组（`$1`）。否则按输入的原样搜索文本。 |
| **Case sensitive** | 开 | 只查找与您输入的大小写一致的文本（*John* 找不到 *john*）。关闭时不区分大小写。开启 **Search by regex** 时此项被锁定。 |
| **Search in summaries** | 开 | 同时搜索并修改[摘要](summaries.md)。 |
| **Search in all branches** | 关 | 搜索所有[分支](branches-and-story-tree.md)，否则只搜索当前分支。 |
| **Revalidate all summaries** | 开 | 替换完成后，本书的每一条[摘要](summaries.md)都重新变为有效，详见下文。 |

使用正则表达式时，始终按输入的大小写匹配；如需忽略大小写，请在表达式开头加上 `(?i)`。按下 **Search**（位于输入框右侧的按钮；在手机上位于输入框下方）。进度条显示搜索进度，旁边的 **Stop** 可以中断搜索。搜索不会修改任何内容。

表格列出所有包含匹配项的故事片段和摘要，并标明其类型和 id。展开某一行即可查看其中的匹配项：匹配处前后的文本现在是什么样，替换后又会是什么样。如果匹配内容或替换内容太长而无法显示，则写作 *[searched text]* 或 *[replace text]*。

![一次搜索的匹配结果，第一个片段已展开](../../images/search-replace-found.png)

在 **Search for** 或 **Replace with** 输入框中按 **Enter**，效果与按 **Search** 相同。

搜索完成后，输入框和选项会被锁定，**Replace** 按钮变为可用。**Search again** 会丢弃已找到的结果并解锁窗口，让您可以修改搜索条件。**Replace** 会修改故事：在完成之前窗口完全冻结（连 **Stop** 也不起作用），完成后窗口重新清空。被替换过的片段会标记为已编辑，就像您亲手编辑过一样。

如果替换改动了某条[摘要](summaries.md#when-summaries-become-outdated)所描述的文本，该摘要本来会因此过时。开启 **Revalidate all summaries** 时，Marginalia 会重新计算本书每一条摘要的校验值（包括所有分支的摘要、替换没有触及的摘要，以及原本就已过时的摘要），因此之后它们全部有效。这也意味着过时的摘要会在没有人检查其内容的情况下变为有效，所以请在确知摘要的内容仍然正确时使用此选项。

关闭此选项时，只有搜索范围内的摘要会更新为最新状态。不在搜索范围内的摘要（未被搜索的分支的摘要，这些分支与当前分支共享前面的片段；如果不搜索摘要，则是全部摘要）会变为过时。如果存在这样的摘要，Marginalia 会告诉您有多少条，并询问是否继续。原本就已过时的摘要仍然保持过时。

![关于摘要将会过时的警告](../../images/search-replace-warning.png)

在[手机布局](../phone.md)中，同一窗口的输入框和按钮上下排列，表格只有一列，显示类型和 id，其下方是匹配内容和替换内容。

[摘要总览](summaries.md#search-and-replace-in-the-summaries)中也有同样的窗口，但只针对摘要。

同样的搜索和替换也可以在[命令行](../commands/index.md#commands-that-come-with-marginalia)中用 `/search-replace-parts` 执行；它在替换前会先询问确认。

<a id="importing-into-the-book"></a>

## 导入到书中

设置菜单（⚙）中有 **Import**（位于 **Import & export** 下）。它与 Books 标签页中用文件创建新书的窗口相同（参阅[管理书籍](managing-books.md#creating-a-book)），只是针对您当前所在的书：导入的片段会**添加到故事中**。**Source** 可以是以下之一：由 `.md` 文件组成的 zip 压缩包、文档（Word、LibreOffice、RTF、Markdown、纯文本、EPUB）、Obsidian 仓库的 zip 包，或 Scrivener 项目的 zip 包；每一种的说明文字和选项都与那边相同（每个片段的字数，以及章节的标题级别），并有一行文字说明导入后会生成什么。这里不提供 SillyTavern 和 LM Studio 的聊天记录：它们是由分支构成的树，无法放进故事中间。

**Put the parts** 指定片段放在哪里：

- **At the end of the story**：放在当前分支最后一个片段之后（对于空书，则作为第一个片段）。
- **Before a part** 或 **After a part**：从列表中选择一个片段（编号是它在当前分支中的位置，并附有文本开头）。新片段会插入到两个片段之间：原先位于该位置之后的所有内容（包括其全部分支）都接在新片段后面，没有任何片段会被修改或重新生成。故事的结尾仍在原处（故事只是相应地多了这些片段）。
  涵盖该位置的摘要会变为过时，因为它们描述的是没有新片段时的故事：[摘要](summaries.md)窗口会显示这些摘要，并可重新生成它们。

![书籍的导入窗口](../images/book-import-into.png)

压缩包中的片段按文件名顺序排列，文件名中的数字按数值大小比较（`2.md` 排在 `10.md` 之前），压缩包内文件夹中的文件也是如此。文件夹、隐藏文件（`.name`）、`__MACOSX` 文件夹以及不是 `.md` 的文件会被跳过。文件内容原样作为片段的文本，不会发送给模型，也不会被修改；所有片段都算作由您撰写。

导入时会显示进度条和已完成的片段数。**Stop** 会在当前正在保存的片段完成后结束导入：已经添加的片段会保留在故事中（导入不会撤销），并有一条消息告诉您导入了多少个片段。

<a id="after-an-import"></a>

### 导入之后

当片段进入书中后，会出现一个 **Import finished** 窗口，提供两项能让长篇故事更容易续写的操作（如果是刚刚作为新书导入的，会先打开这本书，窗口显示在它前面）。这两项操作也可以在设置菜单（⚙，**Analysis**）中找到，因此可以以后再做或重新做一次：

- **Create summaries...** 为导入的内容撰写摘要，参阅[创建摘要](summaries.md#create-summaries)。请先做这一项：代理在工作时会锁定这本书。
- **Take lore notes with an agent...** 启动一个[代理](../agents.md)，让它阅读故事，并把发现的人物、地点、事物和术语写成本书设定集中的条目，参阅[设定笔记](../agents.md#lore-notes-of-an-imported-book)。

**Not now** 会关闭窗口，两项都不执行。

![导入后的窗口](../../images/import-finished.png)

导入到设定集的同类操作，请参阅[导入与导出](../lorebooks/import-export.md#importing-an-archive-of-text-files)。

<a id="exporting-the-story"></a>

## 导出故事

设置菜单（⚙）中还有 **Export story**，可将当前分支保存为纯文本、Markdown、HTML、Word、PDF 或 EPUB 文件。参阅[导出书籍](export.md)。

<a id="what-the-model-gets"></a>

## 模型会收到什么

每生成一个新片段，Marginalia 会发送：

1. 作为系统消息的**主模板**：角色、[设定集](../lorebooks/index.md)条目、叙事视角、时态、文风和[摘要](summaries.md)。如果启用了[推理服务提供商](../inference-providers.md#general-settings)的越狱提示词，它会排在最前面。
2. 当前分支中之前的片段，作为模型自己先前的回答——在[上下文上限](../protocols.md#limits)内能放多少就放多少，从最新的开始。放不下的较早片段会被略去（除非有[摘要](summaries.md)涵盖它们）。
3. 带有新片段写作指示的**用户提示词**。

任意片段上的 *Show Prompt* 都能准确显示发送了什么内容。模板的相关说明请参阅[书籍提示词](prompts.md)。
