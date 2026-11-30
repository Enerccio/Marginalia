---
label: 人造语言翻译器
order: 17
---

# 人造语言翻译器

让故事中的角色说一种人造语言。你负责描述这门语言（它的规则和词汇），模型则把会说这门语言的角色的**直接引语**用它写出来，而故事会保留其背后的英语原意。

!!!
故事正文中保存的是**人造语言**。所有把故事读给模型的环节（下一次生成、摘要、世界书扫描、批注、其他扩展）读到的都是这段话翻译之前的**英语**，因此模型无需理解你的语言就能继续写故事。点击已翻译的引语即可看到英语。
!!!

!!!warning 开发中
目前，使用这里所述界面的人可以使用本扩展，代理（agent）也可以通过[命令](#commands)使用它。手机端只支持其中一部分功能，见[限制](#limits)。
!!!

<a id="the-idea"></a>

## 基本思路

1. 一门**语言**由两部分组成：**规则**（像语法书一样写给模型看的文字）和**词库**（词汇，主要由模型编写，由你评判）。语言保存在你的设置中，只需保存一份，任意多本书都可以使用。
2. 一本**书**（或一个存放书的文件夹）选定自己的语言。某个段落的翻译可以从它的菜单中**手动**进行，可以在它定稿时**自动**进行，也可以**一次翻译一个范围**。
3. 每个段落向模型发出一次请求：模型对每一处直接引语进行归类（它是用这门语言说的，还是用故事的通用语说的？是这个角色说的吗？听者能听懂吗？），并翻译需要翻译的引语。语言中缺少的词会按照规则造出来，**连同理由一起报告**，并作为**新**词加入词库，由你决定接受、修改、锁定还是丢弃。
4. 英语会被保留下来（作为引语的*原文*存放在书的数据中），所有模型读到的都是它。人造语言文本才是正本：你手动做的改动会保留下来，你编辑过的段落绝不会在你不知情的情况下被覆盖。
<a id="languages"></a>

## 语言

语言在 **Settings → Extension Settings → Conlang Translator** 中编辑，这个面板会列出你的语言。

![设置中的语言](../../images/plugin-conlang-settings.png)

| 按钮 | |
|---|---|
| **New language** | 一门空白的语言。 |
| **Design a language** | 一个[向导](#the-designer)，模型在其中提出新语言的各个部分，由你编辑并接受。 |
| **Edit** | 所选语言的[编辑器](#the-editor)。 |
| **Duplicate** | 一个使用新名称的独立副本，词汇等内容全部照搬。可以用它来试验某项改动（要让一门语言只用于*某一本书*，复制也是唯一的办法：选用了某门语言的书，与所有选用它的其他书共享这门语言）。 |
| **Compare** | 经过[审阅](#comparing-and-merging)后，把另一门语言的改动带入所选语言。 |
| **Export**, **Import** | 把语言作为文档（JSON）导出或导入：包含规则和词库，不包含与书的关联。如果导入的语言与你已有的某门语言同名，可以选择审阅两者的差异，或者新建一门语言。 |
| **Delete** | 确认后删除。 |

顶部是**设计器的模型和协议**。列表下方是书和文件夹从你这里**继承**的选项：使用哪门语言、某个部分是否自动翻译，
以及翻译所用的模型和协议。书或文件夹可以设置自己的选项，参见[为书选择
语言](#choosing-the-language-of-a-book)。请对 Settings 页面点击 **Save** 以保留你的改动（翻译在此期间新增的词不会丢失：
你没有改动过的语言，会在保存页面时重新读取）。

<a id="the-editor"></a>

### 编辑器

编辑器是一个带有五个标签页的窗口；在点击 **Save** 之前，它操作的是一个副本。窗口可以调整大小、拖动和最大化。

| 标签页 | |
|---|---|
| **Overview** | 名称、供你自己看的描述、选项 **A hyphen is a part of a word**（关闭时：`thal-orun` 和 `thalorun` 是同一个词；开启时，连字符是词形的一部分），以及设计器会阅读的**示例书**和**示例设定集**。 |
| **Rules** | 分**章节**编写的规则（语音与拼写、语法、构词法……）。每个章节都注明**谁会读到它**：*翻译器*（每次请求都发送）、*仅设计器*（语言的历史、造词用的笔记）或*无人*（你自己的笔记）。插件不会解析这些规则：它们只是给模型看的文字。 |
| **Categories** | 词的分组（*People & Social*、*Nature*、*Particles*……）。词库按这些标题展示并发送给模型。设为**始终发送**的类别（小品词、代词、数词）会进入每一次请求，即使词库太大、无法整体发送也是如此。 |
| **Registers** | 说话的语体（*formal*、*soft*、*vulgar*、*archaic*……），附带一条说明。一个概念可以在每种语体中各有一个词形；模型根据说话人和听话人来选择。 |
| **Lexicon** | 词汇，见下文。 |

![一门语言的规则](../../images/plugin-conlang-rules.png)

<a id="the-lexicon"></a>

### 词库

![一门语言的词库](../../images/plugin-conlang-lexicon.png)

表格提供**搜索**（按词或释义）、按**类别**和**状态**筛选，以及以下操作：**Add**、**Edit**、**Accept**、
**Lock**、**Retire**、**Delete** 和 **Accept all new**。一个词包含：

- **词形**（故事中的写法），还可选填用某种**文字**书写的形式、一个**类别**和一个**种类**（词根、复合词、小品词、
  名称、数词、短语）；
- 一个或多个**释义**（同形同音词有多个释义，每个都带词性和说明），以及**同一概念的其他词形**
  （指同一事物的正式、委婉和粗俗说法，它们会一起显示、一起发送）；
- **理据**：模型为什么选这个词（依据的规则或词根）。你可以据此判断这个词的好坏，它也会随之后的请求一起发回，
  使下一次造词遵循同样的逻辑；
- **来源**：来自你，或来自模型（附带它是为哪个部分造的、所用模型和时间）。模型造的词一经你编辑，就归为你的词；
- **状态**：**New**（模型造的，你还没有看过）、**Accepted**、**Locked**（模型可以使用，但绝不能重新定义）或 **Retired**
  （保留但不提供给模型：用于已被替换的词）。

模型需要而词库里没有的词，**绝不会因为它是新词而被丢弃**：它会立即加入词库，这样下一个部分能用同样的方式
表达同样的意思，同时它以 *New* 状态等待你处理（书中已打开的 *Words* 标签页会立即显示它）。如果译文使用了词库里没有、而模型又**没有**报告的词，该译文会被标记出来，
因为无从判断这个词是不是错误。

<a id="names-for-the-name-generator"></a>

### 供名称生成器使用的名称

编辑器的 **Names** 标签页可以让这门语言供[名称生成器](name-generator.md)使用：它生成的名称听起来就像这门语言。添加一个**名称类别**
（例如 *Places* 或 *People*），然后勾选用来构成它的词库词汇。**搜索**和**类别筛选**可以缩小列表范围，**Check all shown** 和 **Uncheck all shown**
作用于当前显示的词，**Preview names** 则用当前勾选的词生成 20 个名称，无需先保存任何内容。名称生成器用勾选的
词训练一个马尔可夫链，因此一个类别需要有若干个词（十二个或更多时，生成的名称更好）。

保存下来的只是你的选择，而不是词本身：你改过的词会按它现在的样子读取；删除或停用的词，在生成名称时会被略过。保存设置之后，
该类别会以 *Conlang - language - category* 的名义出现在名称生成器中（设定生成器和故事弧大纲的 **Tools** 对话框、`generate-names` 命令、代理的运行中）。
它只属于你：同一安装实例的其他用户只能看到他们自己的类别。

![Names 标签页：一个名称类别、构成它的词以及由这些词生成的二十个名称](../../images/plugin-conlang-names.png)

<a id="the-designer"></a>

### 设计器

编辑器的 **Design with AI** 菜单用于向模型求助，每次都会附上语言的**当前状态**（它的规则、语体、类别、词库和示例设定集），
而结果总是以**提议**的形式给出：在你审阅之前，什么都不会写入。

![设计器的菜单](../../images/plugin-conlang-designer-menu.png)

| 操作 | |
|---|---|
| **Generate words...** | 为某个类别生成指定数量的词，可附带说明（“攻城营地的厨房”）。 |
| **Add a section with AI...** | 针对现有规则遗漏的内容（数词、颜色、礼貌用语）新增一个规则章节，以及它所需的词。 |
| **Rewrite a section...** | 模型按你的要求重写某个章节。模型会返回**整个章节**，因此很长的章节既慢又费钱：请保持章节简短，每节只讲一个主题。 |
| **Review the language** | 列出矛盾、缺漏和破坏语音系统的词，每一条都指明所在章节并给出修正建议。不会改动任何内容。 |
| **Ask the designer...** | 一段对话；如果回答中包含词汇或章节，可以将其作为改动来审阅。 |

面板中的 **Design a language** 是一个分为七步的向导（设计纲要、语音、书写、语法、构词法、按类别划分的首批词汇，以及用
句子进行的测试）。每一步都是一个章节，由模型提出，你可以编辑它、附上说明让模型改进，然后接受；在点击 **Finish** 之前，这门语言只存在于该窗口中。

![设计语言的向导](../../images/plugin-conlang-wizard.png)

<a id="comparing-and-merging"></a>

### 比较与合并

**Compare**（以及导入一门你已有的语言时）会打开一个窗口，列出两门语言之间的差异，每条差异占一行并带有复选框：语言的各个字段、规则、类别、语体、词汇和名称类别中，
哪些内容被添加、修改、删除或移动。双方以不同方式做出的改动属于**冲突**：
在你选择采用对方的值或自行编写之前，保留你的值。你选中的内容会写入屏幕上的语言，并在保存 Settings 页面时存储下来。
设计器的提议也在同一个窗口中展示。

![审阅两门语言之间的差异](../../images/plugin-conlang-review.png)
<a id="choosing-the-language-of-a-book"></a>

## 选择书籍的语言

书籍窗口的 **Prompts** 选项卡中，*Extension Settings* 下面是本扩展的各个字段；文件夹窗口中也有同样的内容。留空表示*继承*：先取上层文件夹的值，再取你的用户设置。

![书籍的字段](../../images/plugin-conlang-book.png)

| 字段 | |
|---|---|
| **Language of the speech** | 书籍要翻译成的语言。留空：不翻译本书。 |
| **Translate a new part by itself** | 段落在定稿后翻译：在生成之后，如果本书启用了自动批注和重写，则在它们之后，作为[段落后续处理](../books/story-editor.md#what-follows-a-generated-part)中的一个步骤（运行面板会显示它，面板中的 **Stop** 可以中止它）。 |
| **Model of the translation**, **Protocol of the translation** | 留空：使用本书的模型和协议，否则使用你的默认设置。 |
| **Readers of the published book see** | [阅读器](#the-viewer)显示的内容。 |

<a id="the-conlang-tab-of-the-book"></a>

## 书籍的 Conlang 选项卡

故事窗口中有一个 **Conlang** 选项卡（与章节和设定集位于同一个停靠区；可以拖到任意位置），用于管理*本书*的语言。它自身又有四个选项卡；如果你在书籍窗口中修改过语言，按 **Refresh** 即可重新读取。对于[使用多种语言](#more-than-one-language-in-a-book)的书籍，**Refresh** 旁边会有一个字段，用来选择 *Words*、*Speakers* 和 *Quick translate* 选项卡针对哪一种语言。

### Words

本书语言的词库，带有[编辑器](#the-lexicon)中的搜索、筛选和操作功能：可以在写作时查词、编辑词条、接受模型创造的词，锁定或停用某个词。改动会立即保存到你的资料库中（期间翻译过程新增的词不会丢失）。

### Speakers

**在本书中**谁会说这种语言。说话者属于书籍，而不属于语言：同一种语言在另一个故事里由另一批人来说，因此你复制、导出或比较语言时，不会带上任何角色。

默认情况下，**除列出的角色外，所有人都说这种语言**（也可以反过来，只有列出的角色会说）。这只是默认设置：正文内容优先于它（“她用通用语说道”“守卫一个字也听不懂”），每一句话由模型判断。你可以为每个角色注明**性别**（对于区分性别的语言，如果段落里只写了“她”以外没有别的线索，容易出错）和**语气**（“正式、简短、粗俗”），模型会据此匹配该语言的语体。改动会立即保存到书籍中。

每个角色还可以设置一个**理解程度**：*完全听不懂*（*understands nothing*）、*认识几个词*（*knows a few words*）、*能听懂大部分*（*follows most of it*）或*全部听得懂*（*follows everything*）。留空（或选 *follows everything*）时，不会向模型提供任何相关信息。它适用于那些听得到这种语言但不会说的人：*Tomáš: understands nothing*、*Other villagers: follows most of it*（名字只是文本，所以填一个群体也可以）。这些程度**对整本书固定不变**，并作为信息交给模型；角色听到后如何反应由模型决定，你也随时可以在指示中补充说明（“Tomáš 听不懂他们在说什么”）。
它们通过两种方式传给模型：**写故事的模型**会收到一条列出各人理解程度的简短消息（像作者注释一样插入提示词；列表上方的复选框可以关闭此功能，旁边的数字表示插在距末尾第几条消息处）；而**审阅段落**的模型（*Annotate with AI*）会把它们作为事实部分中的一节接收，从而能指出某个角色对自己听不懂的话作出了反应。如果你想自己决定放置位置，请关闭自动插入，并在模板中使用 {%{`{{command::conlang-understanding}}`}%} [宏](../templates/macros.md#commands)；它接受一个可选的参数，列出要保留的角色。

![Conlang 选项卡：说话者，以及两个听不懂该语言的角色](../../images/plugin-conlang-tab.png)

### Languages

除 **Language of the speech** 字段指定的语言外，本书使用的其他语言：参见[一本书中使用多种语言](#more-than-one-language-in-a-book)。

### Quick translate

用英语写一段文字（一个短语、一个名字、一句还没写进故事的台词），可选填写是谁说的、对谁说的，然后按 **Translate**：模型会依据规则、语体和词库，以及文字中提到的角色的备注，把它翻译成本书的语言。不会向故事中写入任何内容。结果包括译文、一段关于翻译取舍的说明，以及词库中缺少而**翻译时需要用到的词**，每个词都附有含义和理由；勾选你想要的词，按 **Import the selected words**：它们会以*新词*状态进入词库，与已翻译段落中的词相同。译文中既不在词库里、也未被报告的词会作为警告列出。

<a id="more-than-one-language-in-a-book"></a>

## 一本书中使用多种语言

一部史诗可能有精灵语、矮人语，还有第三种兽人语。一本书**首先指定一种语言**（即上面的字段，也可以由文件夹或你的设置给出），然后在 **Conlang** 选项卡的 **Languages** 选项卡中，从资料库里逐一添加**其他语言**，也可以再移除它们。

- **每种语言有各自的说话者。** *Speakers* 选项卡针对顶部字段所选的语言。第一种语言和以前一样，除你列出的角色外所有人都会说；**你添加的语言一开始是“只有列出的角色会说”，且没有列出任何人**，因此在你列出谁会说之前，不会请求翻译任何内容。如果某个角色说的是另一种语言，请把该角色列为第一种语言的例外，否则他的话也会按第一种语言请求翻译（被两种语言同时认领的话语，归先被请求的那一种）。一个角色可以会说不止一种语言（在两种语言中都列出他；段落正文会告诉模型某句话用的是哪一种）。
- **每种语言单独请求一次。** 一次请求只包含一种语言的规则和词库，且只涉及其说话者的话语；包含两种语言话语的段落需要依次发出两次请求。第二次请求读取段落时，第一次处理过的话语以其英语原文呈现，并保留这些话语已有的译文。如果某个段落的视角角色和在场角色全都不在某种语言的说话者之列，则不会为该语言发出请求（未提及任何角色的段落，会为每一种有说话者的语言发出请求）。
- **每段译文都知道自己的语言。** 弹出框、导出和阅读器的工作方式与以前相同；对某一种语言再次执行 **Translate dialogs (constructed language)** 不会改动其他语言的话语，**Put the English back** 可以针对一种语言，也可以针对全部语言。
- 当书籍使用多种语言时，**菜单会询问用哪种语言**：段落菜单（*Translate dialogs (constructed language)*：选择其中一种语言或 *All languages*）以及选中句子后的右键菜单（只能选一种语言）。**Translate parts (constructed language)** 有一个 *Language* 字段（默认为全部语言）；*尚未翻译的段落*指“尚未翻译成该语言”的段落。
- **自动运行**会把新段落翻译成说话者可能出现在其中的每一种语言。
<a id="translating"></a>

## 翻译

- **手动翻译：**段落部分（part）的菜单里有 **Translate** 子菜单（在正文上右键单击也有一个），其中是 **Translate dialogs (constructed language)**（这些菜单项和 **Translate parts** 只在拥有本插件某种语言的书中显示）。已经翻译过的部分会**根据它的英文原文**重新翻译，所以在规则或词库改动之后，也是用这个方法重新翻译。拥有多种语言的书会先询问[用哪一种](#more-than-one-language-in-a-book)。
- **自动翻译：**启用 **Translate a new part by itself** 后，生成的部分一旦定稿就会立即翻译。对某个部分执行 *regenerate* 会得到新的英文，并移除旧译文。
- **模型漏掉的台词：**翻译有时会把某句台词留成英文。部分菜单中的 **Translate → Translate missing dialogs (constructed language)** 只翻译仍是英文的台词，已翻译的保持原样；选中了文本时，右键菜单里的 **Translate → Translate missing dialogs in selection (constructed language)** 对选区触及的台词做同样的处理。发给模型的是该部分的现状（包括其中已翻译的台词），并且只要求它翻译仍是英文的台词，因此这样运行比翻译整个部分更省。它只会写入台词，所以无法用来翻译模型不认为是台词的句子：那种情况请使用 *Translate selected text*。
- **你自己写的句子：**在某个部分的正文中选中它，右键单击并选择 **Translate → Translate selected text (constructed language)**。模型会结合语言、角色备注以及前后的故事来翻译选中的文本（选区首尾的空格和一对引号不计在内）；原文本被译文替换，英文则作为这句台词的原文保存下来，因此单击它就能像其他已翻译的台词一样看到英文。模型不得不新造的词会以 *new* 状态加入词库，和翻译整个部分时一样。选区中如果含有已翻译的台词，会被拒绝（请先放回英文）；在此期间发生过改动的部分中所做的选区也一样。
- **一段范围：**故事工具菜单中的 **Translate parts (constructed language)** 会打开一个窗口，它停留在故事旁边。

  ![翻译部分](../../images/plugin-conlang-range.png)

  选择 **From part** 和 **To part**（指有正文的部分，和导出时一样从 1 开始计数）以及要做什么：*Translate the parts that are not translated*、*Translate the translated
  parts again*（在规则或词库改动之后），或者 *Put the English back*（会先询问确认）。窗口会显示该范围包含多少个部分、当前选择会处理其中多少个，运行时显示 *Part n of m*，还有一个 **Stop**，它在当前正在处理的部分完成后生效（已经发给模型的请求无法收回）。失败的部分会计数，运行继续进行；缺少语言或模型则会终止运行。运行结束后故事会重新绘制。如果你在运行期间编辑了某个部分，只有那一个部分会失败，整个运行不受影响。

译文的保存方式和任何文本改动一样：该部分的历史记录会增加一个版本，该部分**不会被标记为已编辑**，英文也会保留。当该部分重新翻译或放回英文时，**你手动改过的台词会保持原样**，因为里面是你自己的文字。

!!!
翻译所需的时间取决于模型处理该部分要多久：在会思考的本地模型上要几分钟。扩展会要求模型进行思考（这样性别、数和语域的翻译会好得多），所以请给模型设置宽裕的输出上限。
!!!

<a id="what-the-reader-sees"></a>

## 读者看到什么

<a id="in-the-story"></a>

### 在故事中

已翻译的台词带有**点状下划线**。单击它会在弹出框中显示英文：是谁说的，以及在听者不懂这种语言时显示 *(not understood by the listener)*；如果出现红色提示，说明你在翻译之后编辑过架空语言的文本，因此英文可能已经和现在的内容对不上了。

**Edit the source**（弹出框中的一个按钮，只在你自己的视图中出现；已发布书籍的读者看不到它）会打开一个小窗口，里面是故事中现有的译文和模型所读到的英文。当母语者手动修正过译文、英文现在说的是另一回事时，或者模型把英文弄错时，就用它。保存后，这句台词会获得新的英文，当前的译文会被视为该英文对应的版本（红色提示随之消失），此后模型读到的是替换后的新英文。该部分的正文不会改变，再次执行 *Translate dialogs (constructed language)* 则会把两者都替换掉。`conlang-edit-source` 可以在命令行中完成同样的操作。

![编辑台词原文的窗口](../../images/plugin-conlang-source.png)

**Search and replace in the sources**（Conlang 标签页顶部带箭头的按钮）会针对当前活动分支中已翻译台词的英文原文，打开应用的查找替换窗口（支持纯文本或正则表达式，区分大小写与否均可；表格按部分和台词编号列出有匹配项的台词）。当一个名字在英文里有两种拼法时可以用它。只有原文会改变；要修改译文本身的词语，请使用整本书的查找替换。如果某句台词的原文在查找之后又被改过，它会保持原样并计入统计。

![在台词的英文原文中查找替换](../../images/plugin-conlang-search-replace.png)

![已翻译台词背后的英文](../../images/plugin-conlang-story.png)

<a id="the-viewer"></a>

### 阅读器

[已发布书籍](../books/publishing.md)的阅读器按照该书的要求显示已翻译的台词，由字段 **Readers of the published book see** 决定（这是书或其所在文件夹的设置；你自己的默认设置永远不会决定读者看到什么）：

| | |
|---|---|
| **The conlang, the English on a click** | 默认选项。单击（手机上为轻触）打开显示英文的弹出框。 |
| **The conlang only** | 英文永远不会发送到读者的浏览器。 |
| **The English only** | 这本书就像从未翻译过一样。 |

在单击模式下，页面只包含架空语言；某句台词的英文要等读者单击时才从服务器获取。

![阅读器中已翻译台词背后的英文](../../images/plugin-conlang-viewer.png)

<a id="exporting"></a>

## 导出

当书中有已翻译的台词时，[导出](../books/export.md)对话框会出现字段 **Translated speech**：

![导出对话框](../../images/plugin-conlang-export.png)

| | |
|---|---|
| **The conlang, as it is** | 默认选项：按存储的文本原样导出。 |
| **The English only** | 台词被替换为它的英文。 |
| **The conlang, the English in footnotes** | 每句已翻译的台词都附一条脚注，给出英文（以及说话人）。 |
| **The English, the conlang in footnotes** | 反过来。 |

这些脚注就是[导出的脚注](../books/export.md#footnotes)：在 HTML 和 EPUB 中是带链接的注释，在纯文本中是每个部分之后的尾注，在 Word 和 PDF 中是页面底部真正的脚注。翻译之后又经过你编辑的台词保持原样，没有脚注。导出永远不会改变书中存储的文本。
<a id="commands"></a>

## 命令

界面上能做的所有事情，同时也是一条命令，可供[命令行](../commands/index.md)和[代理](../agents.md)使用：代理可以创建一门语言、扩充它、翻译一本书并检查结果，全程无需有人操作对话框。语言通过它的**名称**（不区分大小写）或 id 来指定；规则章节通过标题或它在 `conlang-list-rules` 中的编号指定；分类通过名称或编号指定；单词通过词形指定（只有区分同音词时才需要 `conlang-list-words` 的 id）；段落则与应用中的其他命令一样，通过它的句柄或它在当前分支上的位置指定（第一段为 1）。命令行要求给出命令的每一个参数；代理可以省略可选参数。

| 命令 | |
|---|---|
| `conlang-list`, `conlang-get`, `conlang-create`, `conlang-duplicate`, `conlang-update`, `conlang-delete`, `conlang-export`, `conlang-import`, `conlang-set-references` | 语言库。`conlang-delete` 会询问用户，代理无法使用。 |
| `conlang-list-name-categories`, `conlang-add-name-category`, `conlang-update-name-category`, `conlang-delete-name-category`, `conlang-preview-names` | 供[名称生成器](name-generator.md)使用的名称分类（**Names** 标签页）。添加和更新时接受词库中的单词（用 `;` 分隔）或词库的一整个分类；删除会询问用户；预览需要名称生成器。名称的列出和生成由生成器自带的 `list-name-categories` 和 `generate-names` 完成。 |
| `conlang-set-book-language` | 当前打开的书的语言（其 *Extension Settings* 中的 **Language of the speech** 字段）。 |
| `conlang-add-book-language`, `conlang-remove-book-language` | 当前打开的书的其他语言。移除会询问用户，代理无法使用。 |
| `conlang-list-rules`, `conlang-get-rules`, `conlang-add-rules`, `conlang-update-rules`, `conlang-delete-rules`, `conlang-move-rules` | 规则的各个章节。 |
| `conlang-list-categories`, `conlang-add-category`, `conlang-update-category`, `conlang-move-category`, `conlang-delete-category` | 单词的分类。 |
| `conlang-list-registers`, `conlang-add-register`, `conlang-update-register`, `conlang-delete-register` | 语体。 |
| `conlang-list-words` | 词库，分页显示，可按分类、状态（*new*、accepted、locked、retired）和一段文字筛选。 |
| `conlang-get-word`, `conlang-add-word`, `conlang-update-word`, `conlang-delete-word` | 单个单词。代理添加或修改的单词算作模型的单词，状态为 **new**；锁定的单词不能修改或删除。 |
| `conlang-lock-word`, `conlang-unlock-word`, `conlang-retire-word`, `conlang-restore-word`, `conlang-accept-words` | 单词的状态。 |
| `conlang-check-lexicon` | 重复的词义、没有分类的单词、组成部分不在词库中的复合词，以及同音词（仅供参考）。不使用模型。 |
| `conlang-status` | 本书的语言，以及哪些段落已经翻译。 |
| `conlang-translate-part`, `conlang-translate-range`, `conlang-translate-sentence`, `conlang-translate-text`, `conlang-revert-to-source` | 翻译：单个段落（`missingOnly` 只翻译仍为英文的对白，`within` 引用一段原文，把范围限制在其中）、一个范围（`mode` 为 *new* 或 *again*）、段落中的一个句子、只返回结果的一段文本，以及回显的英文。对范围使用 *again* 时会询问用户；回显英文也是如此。加上可选的 `language` 后，这些命令只针对本书的某一门语言（默认针对全部；对句子或文本则默认针对第一门）。 |
| `conlang-edit-source` | 设置某一句已翻译对白的英文原文（`part`、按 `conlang-list-passages` 的编号给出的 `speech`、`source`）；当前的译文即视为与该原文对应。会替换旧的原文。 |
| `conlang-check-translation`, `conlang-get-source`, `conlang-list-passages` | 读取：已翻译对白中词库里没有的单词、模型读到的段落文本（英文），以及段落中已翻译的对白及其英文。 |
| `conlang-speakers`, `conlang-set-speakers-mode`, `conlang-set-speaker`, `conlang-remove-speaker` | 在当前打开的书中谁会说这门语言（`language` 指定本书的某一门语言，默认为第一门）；`conlang-set-speaker` 还会设置 `understands` 的水平。 |
| `conlang-set-understanding-prompt` | 是否自动把理解水平插入到故事的提示词中，以及插在距末尾多少条消息处。 |
| `conlang-design-words`, `conlang-design-rules`, `conlang-rewrite-rules`, `conlang-design-stage`, `conlang-ask-designer`, `conlang-try-sentences` | 设计器。使用 `ask true` 时，命令会以带编号的改动列表返回提案并暂存；不会修改任何内容。 |
| `conlang-review` | 设计器对语言的审查：只给出发现的问题。 |
| `conlang-apply-changes` | 应用暂存的改动，可以全部应用，也可以只应用指定编号的改动（等同于审查界面中的 **Apply**）。 |
| `conlang-pending-changes`, `conlang-take-pending-changes`, `conlang-discard-pending-changes` | 代理运行在书中留下的内容，见[下文](#agent-runs)。 |
| `conlang-understanding` | 以文本形式给出谁听不懂哪门语言，供 {%{`{{command::conlang-understanding::<characters>}}`}%} 宏使用（角色参数可选）。 |
| `conlang-lexicon`, `conlang-rules` | 以文本形式给出翻译请求所发送的词库和规则，供 {%{`{{command::conlang-lexicon::<language>}}`}%} 和 {%{`{{command::conlang-rules::<language>}}`}%} [宏](../templates/macros.md#commands)使用。 |

<a id="agent-runs"></a>

### 代理运行

代理在**书的副本**上工作，而语言并不属于书的一部分，因此代理无法背着你改动你的语言库。当一次运行第一次**修改**某门语言时（一个单词、一条规则，或翻译时新造的单词），该语言会连同复制时所依据的版本一起复制到书的副本中；从那以后，这次运行读写的都是它自己的副本。只做读取、或只用现有单词进行翻译的运行，不会复制任何东西。书的副本去到哪里，语言副本就跟到哪里：检查点及其恢复、运行结果的审查，以及运行的删除。

当你**应用**运行结果时，语言会进入书中，**而不是你的语言库**。此时书的 **Conlang** 标签页会显示 *An agent run changed the language ...*，并提供 **Review** 和 **Drop**。Review 会比较三个版本：运行复制时的语言、运行得到的版本，以及你语言库中现在的版本。因此，你在此期间对语言库所做的修改会保留下来，而双方都改过的地方则成为冲突，由你决定。用命令也可以做到同样的事：`conlang-pending-changes` 以编号列出改动，`conlang-take-pending-changes` 采纳它们（会询问你）。由运行新建的语言，经你确认后会整门添加。

在第一次修改某门语言之前，运行读取的是语言库，之后读取的是它自己的副本：运行进行期间你对某门语言所做的修改，运行看不到，但也不会丢失。

<a id="limits"></a>

## 限制

- **质量取决于模型。** 扩展会检查它能免费检查的内容（引用的对白确实在段落中、语言、单词是否符合词库及其复合词和词缀规则），并报告其余问题；它不会检查你的语法。在进行大批量运行之前，先在几个段落上试一试这门语言；当某个错误反复出现时，使用设计器的 **Review the language**。
- **一门语言由使用它的所有书共享。** 你修改一个单词，或翻译时添加一个单词，系列中的每一本书都会随之改变。这是有意为之（同一个世界），如果想让某门语言保持独立，请使用 **Duplicate**。
- **代理对语言的修改会留在书中等待处理。** 在应用运行结果之后，由你把这些修改纳入语言库；运行进行期间，语言不会被锁定。
- **命令不能替换故事中的单词**，重新翻译时也无法保留英文原文未变的那些译文（范围内的每个段落都会重新请求翻译）。
- **手机**上有面板、编辑器、审查界面和向导，但词库表格需要横向滚动；在查看器中点按对白可以正常使用；故事一侧的功能（段落菜单、范围窗口、在故事中点击）尚未在手机上测试过。
