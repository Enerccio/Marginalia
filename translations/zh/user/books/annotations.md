---
label: 批注
order: 95
---

# 批注

**批注**是你针对某个部分中某段文字写给自己的备注：*这场戏太弱*、*时间线不对*、*回头再看*。它的用法类似文字处理软件里的评论：故事正文保持干净，相应段落只做标记，备注则放在它旁边。备注也可以来自模型，或来自检查故事的[扩展](../extensions/index.md)。

批注是**写给作者看的**。除非你为某条备注特别指定，否则它不会发送给模型，参见[把备注交给模型](#giving-a-note-to-the-model)。

<a id="what-an-annotation-is"></a>

## 批注包含什么

| | |
|---|---|
| **段落** | 备注所针对的文字，或**整个部分**。 |
| **备注** | 你想记住的内容。 |
| **类型** | 由你自定的一个可选词语（*连贯性*、*文风*、*节奏*……）。 |
| **来源** | 由谁写下：你、模型（*AI*）、*agent* 或 *extension*。正文中的标记按来源显示不同颜色。 |
| **状态** | *Open*、*Resolved*、*Dismissed* 或 *Orphaned*。只有处于 Open 状态的备注会在正文中标出。 |

一个部分可以有任意数量的批注，批注的段落之间也可以重叠。

<a id="making-an-annotation"></a>

## 创建批注

**针对一段文字。**在该部分的正文中选中文字（文字可以带格式，选区也不必十分精确），然后在上面**点击右键**（手机上为长按）并选择 **Annotate selection**，或按它的[快捷键](story-editor.md#keyboard-shortcuts)（`a`）。弹出的窗口会显示所选段落；写下备注、可选的类型，并决定是否把备注交给模型，然后点击 **Save**。该部分的菜单（☰）里没有这一项，因为打开菜单会使选区消失。右键菜单包含 **Annotate selection**、[**Redraft selection**](story-editor.md#redrafting-only-a-passage) 和 **Copy**；在部分的正文上，它会取代浏览器自带的右键菜单，因此也提供了 **Copy**。如果该部分正在编辑中，则使用编辑器里的选区：编辑内容会先保存。

**针对整个部分。**在该部分的菜单中选择 **Annotate part**。

**借助模型。**选择 **Annotate with AI**，参见[下文](#letting-a-model-annotate)。

**通过命令行**（扩展也用这种方式）：[`/create-annotation`](../commands/index.md#annotations)。

![部分正文上的右键菜单](../../images/story-text-menu.png)

![新建批注的窗口](../../images/annotation-dialog.png)

<a id="reading-the-annotations"></a>

## 阅读批注

带有未关闭备注的段落会用**波浪线**标出，颜色表示备注的作者（蓝色是你，橙色是模型，绿色是 agent，红色是扩展）。嵌套在另一条备注内的备注，波浪线位置更低，因此两条都能看到。

![在标记处打开的下划线段落备注](../../images/annotation-popover.png)

- **点击带下划线的文字**，即可查看覆盖该处的备注（段落重叠时会全部显示）。备注在正文旁边打开；在手机上请轻触该段落。
- 部分标题栏中**带数字的对话气泡**表示该部分中需要查看的备注数量。点击它可以查看全部备注，包括针对整个部分的备注和丢失了段落的备注。
- 开启**页边**显示后（故事的齿轮菜单中的 **Annotations in the margin**；仅限桌面端，且会记住你的选择），每个部分的备注会按其段落的先后顺序排列在正文左侧的一栏中，而不是显示在弹出框里。鼠标指针所指的备注和它对应的下划线段落会一起高亮，点击某个段落则会让它的备注滚动到可见位置。这些备注与弹出框中的相同（可以解决、编辑……）；已解决和已忽略的备注不会显示在这里，就像它们在正文中也没有下划线一样。
- **Annotations** 标签页列出整本书的备注，按故事顺序以部分分组，并提供筛选器（*Need a look*、*Closed*、*All*）。点击 **Show in story**（或部分的编号）可跳转到该部分。

![部分页边的备注](../../images/annotations-margin.png)

![Annotations 标签页](../../images/annotations-tab.png)

每条备注都会显示作者、类型、状态、段落、备注内容以及以下操作：

| | |
|---|---|
| ✓ **Resolve** | 问题已经处理。备注从正文中消失，但仍保留在列表里。 |
| ✗ **Dismiss** | 这条备注不值得处理。效果同上。 |
| ↶ **Reopen** | 重新打开已关闭的备注。 |
| ✎ **Edit** | 修改备注和类型。 |
| 🗑 **Delete** | 删除备注；可以从[回收站](../trash.md)中恢复。 |
| **Give to the model with the part** | 见下文。 |
| **Attach to selection** | 用于没有对应段落的备注：先在该部分中选中文字，再点击它。 |

<a id="annotations-follow-the-text"></a>

## 批注会跟随文字

编辑时你不必操心备注的位置。Marginalia 会让每条备注的段落始终跟着它原本针对的文字：

- 在段落**之前**增删文字，段落会随之移动；
- 在段落**内部**编辑，段落会相应变长或变短；
- **紧挨着段落开头或结尾**输入的文字不算在段落之内；
- 如果段落只有一个词，修正其中的拼写错误后，备注仍然留在这个词上。

当段落被**删除**，或被改写到无法找到时，备注会变为 **Orphaned**。它仍会保留：你可以把它附加到另一段文字上（**Attach to selection**）、忽略它，或删除它。如果你让原来的文字恢复（撤销），备注会重新找到它的段落。

当某个部分被**重新生成**时，正文是全新的，备注会根据它们引用过的文字重新寻找段落；原文字已经不存在的备注会变为 Orphaned。当两个部分[合并](story-editor.md#merging-a-part-into-the-previous-one)时，后一部分的备注会移到合并后的部分。为某个部分创建**分支**时，会复制它的备注。备注也包含在[备份](backups.md)、书籍副本和备份导出之中。
<a id="letting-a-model-annotate"></a>

## 让模型来批注

片段菜单中的 **Annotate with AI** 会请模型审阅该片段。你说明要找什么（*指出前后矛盾之处*、*薄弱的对话*、*与设定相冲突*；留空则使用本书、其所在文件夹或你的设置中[一次性设定好](prompts.md#annotate-prompt)的内容，如果都没有，就使用提示词自带的任务），选择模型，然后点击 **Annotate**。

模型阅读片段的方式与[重写](story-editor.md#redrafting-a-part)相同：该片段本身、它之前的故事（较早的故事以[摘要](summaries.md)呈现）、在容量允许范围内尽可能多的后续故事、本书的设定和文风，以及该片段已有的批注，以免重复。模型从不给出位置：它会**引用**那段原文，再由 Marginalia 在正文中查找这段引文。找不到的引文也不会丢失：该批注会作为针对整个片段的批注提出，并标记为 *not found in the text*。

**在你接受之前，不会有任何内容添加到书中。** 模型建议的批注会逐条列出，每条带一个复选框（默认全部勾选）；取消勾选不想要的，然后选择 **Add the selected annotations**。

在电脑上，这个窗口不会挡住你操作故事，模型工作时还可以把它收起到页面角落，参见[在窗口旁继续工作](story-editor.md#working-beside-the-redraft-and-annotation-windows)。

| 选项 | |
|---|---|
| **Model** | 负责审阅的模型。留空则使用[设置](../account.md#general-settings)中的 **Default model for annotating**，如果没有设置，就使用本书的模型。审阅属于分析工作，所以它往往不是写正文的那个模型。 |
| **Answer format** | *Automatic*（当模型能用 JSON 作答时采用结构化格式）、*Structured (JSON)*、*Text blocks*（用于不能严格遵守格式的模型）或 *Free critique, then extraction*（模型先写一篇自由形式的评论，再由第二个模型（通常更便宜）把它整理成批注：在 **Model that extracts the notes** 中选择这个模型）。 |

![模型为某个片段建议的批注](../../images/annotate-ai-proposals.png)

**一段范围内的多个片段（批量）。** 片段菜单中的 **Annotate with AI** 只审阅那一个片段。要审阅多个片段，请打开故事的设置菜单（⚙），选择 **Annotate a range of parts with AI**（手机上也可以）。打开的是同一个窗口，另外需要选择 **From part** 和 **To part**（两者都必填，选好之后 **Annotate** 才可用；哪个在前哪个在后都没关系；列表中只有带正文的片段）。随后 **Annotate** 会逐一审阅范围内的片段，使用相同的指示、回答格式和模型，每个片段都像单独审阅时那样连同前后的故事一起阅读。建议的批注按所属片段的编号分组列出，默认全部勾选，**Add the selected annotations** 会把每条批注添加到它自己的片段上。**Stop** 会停止正在处理的片段，并且不再开始新的片段；在此之前找到的内容仍保留在列表中。如果某个片段的回答无法读取，或者该片段超出了模型的上下文容量，就会被跳过（窗口会说明是哪一个），运行继续进行；如果模型本身出错，整个运行就会结束。每个片段都是向模型发出的一次请求，所以范围越长，花费的请求（和 token）就越多。

![批注一段范围内的片段：建议的批注按所属片段的编号分组列出](../../images/annotate-ai-batch.png)

**来自扩展的事实。** 如果某个[扩展](../extensions/index.md)对故事的了解多于正文所写的内容，它可以把这些信息提供给审阅者，审阅者随后会把与之矛盾的段落标记为前后矛盾错误。[Knowledge Tracker](../extensions/knowledge-tracker.md#annotating-with-what-the-characters-know) 就是这样做的：它告诉模型，在该片段开始时，每个被追踪的角色知道些什么，因此如果某个角色说出了自己从未听过的名字，就会被批注出来。这些事实包含在内置的[批注提示词](prompts.md#annotate-prompt)中（你自己编写的提示词需要使用 `{%{{{facts}}}%}`）；如果没有这类扩展，提示词则保持原样。

如果某个回答无法读取，Marginalia 会告诉模型哪里出了问题并要求重新回答，重试次数等于该 AI 的 **Retries** 值（除非你改过，否则为 2，参见[模型](../inference-providers.md)）；如果仍然无法读取，就会直接显示模型的回答，使它的工作成果不致丢失。所用的提示词是[批注提示词](prompts.md#annotate-prompt)。

<a id="annotating-every-new-part-automatically"></a>

### 自动批注每个新片段

故事的设置菜单（⚙）中有 **Automatic annotation**（手机上也有；带勾号表示已开启）。开启后，每个片段生成完毕，本书就会立即审阅它，并可选择接着重写。这些设置随本书一起保存：

| 选项 | |
|---|---|
| **Model**、**Protocol** | 负责审阅的模型。留空则使用本书的模型（而不是你设置中的 **Default model for annotating**，后者是你自己打开窗口时的初始选项）。 |
| **What to look for** | 指示内容，与 **Annotate with AI** 中的相同。留空则使用本书继承的内容（参见[批注提示词](prompts.md#annotate-prompt)），如果没有，就使用提示词自带的任务；如果你在留空的状态下开始运行，该字段随后会显示实际使用的文字。 |
| **Annotate every generated part automatically** | 开启此功能。片段生成后（新片段、滑动换稿（swipe）或重新生成；被中止或失败的不算），模型会**立即**审阅它，不弹出窗口：[运行面板](story-editor.md#the-panel-of-the-runs)会把它显示为[片段生成后的后续步骤](story-editor.md#what-follows-a-generated-part)之一。 |
| **Add the annotations without asking** | 模型完成后，直接添加它找到的批注。如果不开启，批注窗口会带着建议内容打开（在你进行生成的那个页面中自动打开；在其他任何页面中则可通过面板里的 **Review** 打开），等待你挑选，就像你自己启动批注时一样。 |
| **Then redraft the part to address the annotations** | 仅在开启上一项时可用。批注添加后，模型会根据该片段中未解决的批注[重写](story-editor.md#redrafting-a-part)该片段，不附带额外的指示。它使用本书的模型写作，且不会改动摘要：这个片段是新的，还没有任何摘要涉及它。如果模型什么问题都没找到，也就没有需要重写的内容。 |
| **Apply the redraft without asking** | 仅在开启重写时可用。模型完成后，重写稿会替换该片段的正文，它处理过的批注会被标记为已解决。如果不开启此项，或者在模型写作期间你修改了该片段，重写窗口就会带着结果打开，等待你处理。 |

等待你处理的重写窗口有两个标签页：**Redrafted text**（重写后的文字、它的推理过程，以及与原片段的差异）和 **Original text with annotations**（原来的片段，其中未解决批注所指的段落像在故事中一样标出，批注列在下方；点击某个标记可跳转到对应的批注，将指针停在任意一方上，两者会同时高亮）。查看原文可以了解模型被要求处理哪些问题，然后你可以修改重写稿或直接应用。

![自动批注的设置](../../images/annotate-auto.png)

**关闭正在等待你处理的窗口，或在面板中点击 Stop，都会终止片段的后续步骤。** 不会再添加或应用任何内容，之后的步骤（翻译、音频）也不会执行；面板的提示信息会列出这些步骤，方便你手动完成。已经添加或应用的内容会保留。重写进行期间无法生成新片段（否则它会接着旧文本往下写）；生成批注期间则可以。

每生成一个片段，至少要多向模型发出一次请求（开启重写则是两次）。如果你用的是缓存中只能保留一个提示词的本地服务器进行生成，审阅会把缓存中的故事替换掉，下一次生成时就得重新读取整个故事：请为审阅选择另一个 **Model**，或者使用第二台服务器。
<a id="watching-for-phrases"></a>

## 监视特定短语

**短语监视列表**列出你不希望出现在文字中的词句：陈词滥调（*a shiver ran down her spine*、*tapestry*）、模型的口头禅、你已经弃用的名字。检查某个段落有没有这些短语**不需要模型**，每找到一处，就会为那段文字生成一条批注（其来源为 *Phrase watch list*，并注明匹配到的条目）。之后它就和其他批注一样：可以交给[重写](#redrafting-to-address-the-notes)处理，也可以对没有问题的命中项点 **Dismiss**（比如出现在对话里的）。

![一本书的短语监视列表](../../images/phrase-watch-dialog.png)

这些短语并不会被禁止出现在模型的输出中。禁令只能在短语已经开了头之后把它拦下，还会把模型推向最接近的同义词；而在写完的文本上加批注，可以让整段文字重新改写。

**列表在哪里。** 你的设置中有一个 **Phrase watch list** 标签页，里面是你的列表，所有书都会使用它；[文件夹](folders.md#folder-settings)可以为其中及其下级文件夹中的书添加一个列表，每本书也可以有自己的列表，位于故事设置菜单（⚙）的 **Phrase watch list** 中。这些列表会叠加。与继承来的条目短语相同的条目会替换它（比如为它指定另一个模板），标记为 **Off here** 的条目则会在该文件夹或书中将它去掉；继承来的短语列在你自己的短语下方，每条都带有 **Switch off here**。

**如何查找短语。** 不区分大小写，且只匹配完整的单词（在 *tapestries* 中找不到 *tapestry*）；任何空格或换行都可以互相匹配，直引号与弯引号、直撇号与弯撇号也可以互相匹配。勾选 **Regular expression** 则可以改为编写[正则表达式](../regular-expressions.md)，同样不区分大小写。无法使用的表达式会在保存时被拒绝。一个段落中最多生成 100 条批注。

**批注模板。** 批注的内容由你设置中的**批注模板**决定（在同一标签页）：包括名称、**Note**（其中 `{%{{{match}}}%}` 代表找到的词句，`{%{{{phrase}}}%}` 代表列表中的条目）、**Type**（标记的颜色），以及 **Give to the model with the part**（参见[把批注交给模型](#giving-a-note-to-the-model)）。列表中的每个条目可以选用一个模板；没有选用模板的条目会得到内置批注（*Watched phrase: "…"*），不带类型，也不交给模型。

**何时检查段落。** 在书的 **Phrase watch list** 中：

| 选项 | |
|---|---|
| **Annotate the watched phrases in every generated part** | 段落生成后，紧接在[自动批注](#annotating-every-new-part-automatically)之后进行检查（这是[段落生成后的后续步骤](story-editor.md#what-follows-a-generated-part)之一，无论自动批注是否开启）。如果这本书还会自动重写（自动批注中的 **Add the annotations without asking** 和 **Then redraft the part…**），重写时也会处理这些批注；未经询问直接应用的重写结果会再次检查，如果它又把某个短语写了回来，就会再重写一次，最多三次（最后一次的命中项会作为批注留给你处理）。[代理](../agents.md)写的段落同样会被检查。 |
| **Save and scan the story** | 保存列表，并立即检查当前分支上的段落，适用于已经写好的书：可以检查全部段落，也可以只检查从 **From part** 到 **To part** 的段落（即分支上段落的编号）。命令 `/scan-phrases [from to]` 的作用相同。 |

某处如果已经有一条针对同一短语的列表批注，就不会再添加第二条，即使你已经忽略了它，因此故事改动后可以放心地重新扫描。已解决的批注不算在内：如果短语仍然在那里（重写又把它写了回来），就会得到一条新批注。批注模板属于你的设置：连同继承内容一起导出的书会带上这些短语，而在另一套安装环境中，它们的批注会使用内置批注。

<a id="giving-a-note-to-the-model"></a>

## 把批注交给模型

在批注上勾选 **Give to the model with the part**，它就同时成为写给模型的批注：提示词中所包含段落的批注会以 `{%{{{annotations}}}%}` 的形式进入主模板（内置模板中有一个 *Author's notes on the story* 区块；你自己的模板则需要使用这个变量）。只有勾选了此项且处于 **open** 状态的批注才会交给模型，并且仅限放得进提示词的那些段落。它适合记录模型在续写时应当记住的事情（*这个角色正藏着那封信*），而不是修改意见。

<a id="redrafting-to-address-the-notes"></a>

## 针对批注进行重写

当某个段落有未处理的批注时，[重写](story-editor.md#redrafting-a-part)窗口中会有一个复选框 **Deal with the open annotations of the part**。勾选后，模型会连同你的指示一起收到这些批注（原文片段和批注内容），并重写该段落来处理它们；当你对重写结果点 **Apply** 时，这些批注会被标记为已解决。在[对选中内容进行重写](story-editor.md#redrafting-only-a-passage)时，只有原文片段与选中内容有重叠的批注才会交给模型。

<a id="commands"></a>

## 命令

[`/list-annotations`](../commands/index.md#annotations)、`/get-annotation`、`/create-annotation`、`/update-annotation`、`/resolve-annotation`、`/reattach-annotation` 和 `/delete-annotation` 用于在命令行中处理批注。扩展也可以使用同样的命令。[`/generate-annotation <part>`](../commands/index.md#annotations) 是 **Annotate with AI** 的命令版本：模型使用这本书的模型审阅段落（当 *Write the book with the model of the agent* 开启时，代理使用自己的模型；`profile` 可以选择代理的另一个模型配置），并采用这本书的指示、回答格式和提示词，找到的每条批注都会立即添加，因为没有人来挑选它们。它会向模型发出一次请求，因此单独运行，并消耗 token。

<a id="annotations-and-agents"></a>

## 批注与代理

[代理](../agents.md)使用同样的命令读写批注：它可以为整本书添加批注（*连贯性*、*文风*……），解决它已经处理过的批注，编辑或删除批注。它是在书的副本上工作的，所以在你[审阅结果](../agents.md#reviewing-the-result)之前，任何内容都不会影响到你的批注：

- 代理新建的批注显示为一行 **Annotation - Added**；它解决、忽略或改写过的批注显示为 **Changed**（字段包括批注内容、类型、状态和 *give to the model*，每个字段都有自己的 **Take this change** 复选框）；它删除的批注显示为 **Deleted**。代理删除的段落，其批注随段落一起删除，不单独列行。
- 该行会说明批注位于哪个段落（`3: ` 以及批注的开头部分）；**Show in the copy** 会在代理的副本中打开该段落。位于代理所写段落上的批注依赖于那个段落：勾选批注时，段落也会一并勾选。
- 列表上方的 **Only annotations** 只勾选批注。如果段落文本相同，采纳的批注所标记的原文片段也保持不变；如果你采纳了代理为该段落写的新文本，或者你自己的文本有所不同，批注会在你书中的文本里重新查找它对应的词句，找不到时就变为针对整个段落的批注。
- 你在代理暂停期间写的批注，会在它恢复运行时进入它的副本（你解决的批注在副本中也会变为已解决），这样它就能知道；你和代理都改动过的批注，则和其他情况一样视为冲突。
