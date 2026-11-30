---
label: 真实语言翻译器
order: 3
---

# 真实语言翻译器

让故事中的角色说一种**真实语言**：以日本为背景的故事，可以由你和模型用英语写作，而角色的直接引语会变成
地道的日语（假名和汉字，或罗马字），背后保留着英语。它是面向现实存在的语言的 [Conlang Translator](conlang-translator.md)：同样的思路、同样的
界面，只是没有词库。

!!!
故事正文里保存的是**译文**。凡是把故事读给模型的环节（下一次生成、摘要、lorebook 扫描、批注、其他扩展），
读到的都是引语翻译前的**英语**，所以你仍然用英语写作和引导故事。点击翻译过的引语即可显示英语原文。
!!!

!!!warning 开发中
段落、范围和句子的翻译、设置、书籍的标签页、查看器、导出和[命令](#commands)都已具备。尚未提供的有：润色译文的第二遍处理、
一本书里使用多种真实语言、按角色指定语言，见[限制](#limits)。
!!!

<a id="the-idea"></a>

## 基本思路

1. 一种**语言**就是给翻译器的一小套规则：**文字**（假名和汉字、仅假名、罗马字）、是否写出人名的**敬称后缀**、如何根据说话人与听话人的关系选择
   **语体等级**、**人名**怎么写，以及其他任何你希望遵守的要求。模型本身就懂这门语言，所以
   不需要词库。语言在你的设置里保存一次，任意数量的书都可以使用。
2. 一本**书**（或一个书籍文件夹）选择自己的语言。段落可以从它的菜单里**手动**翻译、在定稿时**自动**翻译，或者**一次翻译一个范围**。
3. 每个段落向模型发送一次请求，对每一句直接引语进行判断（这个角色是用该语言说的还是用英语说的，听话人是否听得懂），并翻译其中用该语言说的引语，
   语气和语体等级依照角色和人物关系的要求。
4. 英语会被保留下来（在书的数据中，作为引语的*原文*），所有模型读到的都是它。译文就是正本：你手动改过的内容会保留，你编辑过的段落
   绝不会在你不知情时被覆盖。

扩展会检查那些不花成本就能检查的内容：引号内的引语必须在段落中，语言必须是本书的语言，译文必须使用你要求的**文字**（含有汉字的罗马字
译文，或含有汉字的仅假名译文，会被保留并*报告*）。它无法检查日语本身：开始大批量运行之前，请先读几个段落。

<a id="languages"></a>

## 语言

语言在 **Settings → Extension Settings → Real Language Translator** 中编辑。

| 按钮 | |
|---|---|
| **Add** | 新建语言。它以某个**预设**为起点（假名加汉字的日语、仅假名的日语、罗马字日语，或其他语言），预设会填好各个字段；按需修改即可。 |
| **Edit**、**Delete**、**Move up**、**Move down** | 针对选中的语言。删除前会询问确认。 |
| **Duplicate** | 以新名称生成一个独立副本。选择某种语言的书，会与所有选择它的其他书共用它；想让某种语言只用于一本书，就复制一份。 |

编辑器包含以下字段：

![设置中的语言列表](../../images/plugin-reallang-settings.png)

| 字段 | |
|---|---|
| **Name** | 你对它的称呼（“日语，小说用罗马字”）。 |
| **The language as the model names it** | 模型在标记某句引语使用该语言时回答的词（“Japanese”）；留空则使用名称。 |
| **Script** | *Kana and kanji*、*Kana only*、*Romaji (Latin letters)*，或 *Another script (not checked)*。 |
| **Write the honorific suffixes of names** | san、sama、kun…… |
| **Also write how it is read (romaji)** | 模型同时写出译文的读音；弹出框会把它显示在英语上方。 |
| **Politeness and speech level**、**Names of people and places**、**Other rules** | 给翻译器的简短说明。日语预设为前两项提供了文字（亲近的平辈之间用简体，对陌生人用敬体，对上级用敬语；外国名字用片假名）。 |

![语言编辑器](../../images/plugin-reallang-editor.png)

列表下方是书和文件夹从你这里**继承**的选项：语言、段落是否自动翻译，以及翻译所用的模型和协议。请在设置界面点 **Save** 保存更改。

<a id="choosing-the-language-of-a-book"></a>

## 为书选择语言

书籍窗口的 **Prompts** 标签页中，*Extension Settings* 下面是本扩展的字段；文件夹窗口里也一样。留空表示*继承*：先取上层文件夹，再取你的设置。

| 字段 | |
|---|---|
| **Language of the speech** | 本书要翻译成的语言。留空：本书不翻译。 |
| **Translate a new part by itself** | 段落定稿时自动翻译：在生成之后、在自动批注和重写之后（如果本书启用了它们），作为[段落完成后的后续处理](../books/story-editor.md#what-follows-a-generated-part)中的一步（运行面板会显示它，面板的 **Stop** 可以停止它）。 |
| **Model of the translation**、**Protocol of the translation** | 留空：使用本书的模型和协议，否则使用你的默认值。 |
| **Readers of the published book see** | [查看器](#what-the-reader-sees)显示的内容。 |

![书籍的字段](../../images/plugin-reallang-book.png)

<a id="the-real-language-tab-of-the-book"></a>

## 书的 Real language 标签页

故事窗口中有一个 **Real language** 标签页（与章节和 lorebook 位于同一停靠栏），用于设置*本书*的语言，点 **Refresh** 可重新读取。

![故事的 Real language 标签页，包含说话人及其理解程度](../../images/plugin-reallang-tab.png)

**Speakers。** **本书中**谁说这门语言（[使用多种语言](#more-than-one-language-in-a-book)的书，每种语言各有一个 *Speakers* 标签页）。默认情况下，除了列出的角色之外人人都说它（也可以设为只有列出的角色说）。正文的描述优先于这一设置（“她用英语说”、
“守卫一个字也听不懂”）。请为每个角色注明**性别**和**说话风格**：语体等级以此为依据。在这里写下年龄、身份以及该角色对他人说话的方式
（“一名年轻军官，对长辈上级彬彬有礼，对朋友直来直去”）：翻译器正是靠它在简体和敬语之间做选择。说话人设置属于本书。

每个角色还可以设置**理解程度**：*understands nothing*、*knows a few words*、*follows most of it* 或 *follows everything*。留空（或选 *follows everything*）时，
不会告诉模型任何信息。它适用于听得到这门语言却不会说的人：*Tomáš: understands nothing (Japanese)*、*Other villagers: follows most of it*（名称只是一段文字，所以写一个群体也可以）。这些程度
**对整本书固定不变**，作为信息交给模型；角色据此做什么由模型决定，你也随时可以在指令中补充（“Tomáš 听不懂他们在说什么”）。
它们通过两种途径传给模型：**故事模型**会收到一条列出各人理解程度的简短消息（像作者注（Author's Note）一样插入提示词；列表上方的复选框可以关闭它，数字表示插在
距末尾多少条消息处）；**审阅段落**的模型（*Annotate with AI*）则会在事实部分中单独收到一节，从而能指出某个角色对自己听不懂的话做出了反应。如果你更愿意
自己安排这段文字的位置，请关闭插入功能，在模板中使用 {%{`{{command::reallang-understanding}}`}%} [宏](../templates/macros.md#commands)；它可以带一个可选的角色列表，只保留这些角色。

**Languages。** 本书的其他语言，即 **Language of the speech** 字段所指定语言之外的语言：见[下文](#more-than-one-language-in-a-book)。

**Quick translate。** 输入一段英语，可选填说话人和听话人，然后按 **Translate**：模型会按该语言的规则翻译（有多种语言时，
请选择其中一种）。不会向故事中写入任何内容；译文由你自行复制。

**Glossary。** 故事中的名字和特殊词语在该语言中如何书写（见[下面的小节](#the-glossary-of-names-and-special-words)）；本书的每种语言各有一个 *Glossary* 标签页。
<a id="the-glossary-of-names-and-special-words"></a>

## 名称与特殊词语的术语表

没有术语表时，模型在每个部分都会重新决定一个名称怎么写：`Saellen` 在某一部分写成 `サエレン`，在下一部分又保留拉丁字母；`Tomáš` 变成 `トマーシュ` 或 `トマシュ`。术语表把这个选择一次定下来。每个条目包含：

- **词语**，即故事中的写法（`Saellen`、`witch`），它是条目的键，不区分大小写；
- 它在该语言中的**写法**（`サエレン`、`魔女`）；对于不翻译的标题、地名或自造术语，则选 *keep it as it is*；
- 它的**读音**（可选，用于有读音标注的语言：`魔女` 读作 `ウィッチ`），以及给译者的**备注**（该角色使用的敬称、姓与名的顺序）；
- 它是否**生效**。

**三个层级，合并使用。** 一种语言的术语表分布在三个层级：**语言**（在语言编辑器中，位于 *Settings → Extension Settings*：该语言下所有书籍通用的名称和术语）、书籍所在的**文件夹**（一个系列可以定义其各本书共用的名称；文件夹可以嵌套）以及**书籍**（它自己的术语表，也是最常用的）。模型拿到的是三者的*并集*；同一个词以**最近的层级为准**，因此一本书可以用与所在文件夹不同的方式书写某个名称。*Real language* 标签页里的 *Glossary* 标签页会列出全部条目及各自来自哪个层级，修改时会直接改在条目所在之处。如果某个更高层级的词语不应在这本书中使用，可以**为这本书停用**它（即书籍中一个处于关闭状态的条目；用同样的方式可以重新开启，或者删除该条目以恢复更高层级的词语）。如果书籍中的某个条目后来发现是通用的，可以把它**上移**到文件夹或语言层级。文件夹和书籍的术语表是**按书中的每种语言**分别保存的，因为同一个名称在每种语言中的写法不同。

**翻译时如何使用它。** 术语表是请求的一部分，因此模型会按所列写法书写这些词语。不超过 100 个条目的术语表会在每次请求中完整发送（支持提示词缓存的服务器只需读取一次）；更大的术语表则只发送该部分涉及的条目。收到回复后，插件会进行**检查**：如果某句台词的英文中含有术语表里的词，但译文没有按术语表的写法书写，这句台词会保留下来并**被报告**（由作者决定如何处理）。如果模型**不得不自行决定**某个术语表中未列出的名称的写法，该名称会作为**提议**添加到书籍的术语表中（*Status* 列显示 *Proposed*；已打开的 *Glossary* 标签页会立即显示它）：模型从此就会使用它，*Accept* 表示你已经看过，*Edit* 则可以修改它。任何层级中已经存在的词（即使已停用）都不会再次被提议。

![书籍的术语表：来自三个层级的条目，其中一个模型提议的名称正等待接受](../../images/plugin-reallang-glossary.png)

![术语表中的一个条目](../../images/plugin-reallang-glossary-entry.png)

![语言编辑器末尾的术语表](../../images/plugin-reallang-editor-glossary.png)

相关命令见下表。在术语表出现之前就已翻译过的部分会保留原有译文；要使用术语表，请重新翻译它。

<a id="extracting-the-words-by-model"></a>

## 用模型提取词语

对一本长篇作品来说，手工编写术语表很慢。**Word extraction** 标签页（位于 *Real language* 标签页中术语表各标签页旁边）让模型阅读**一个范围内的各部分**，列出它发现的名称和特殊词语，以及它们在该语言中的写法。凡是它找到而术语表中尚未收录的内容，都会作为**提议**添加到书籍的术语表中：模型从下一次请求起就会使用它们，你可以在 *Glossary* 标签页中接受、编辑或删除它们。故事内容不会有任何改动。

![运行一次之后的 Word extraction 标签页：模型找到的术语已作为提议进入术语表](../../images/plugin-reallang-extraction.png)

- **Language。** 当书中不止一种语言时，指术语表所针对的语言。
- **Prompt。** 给模型的指示：要查找什么，以及每类词语在该语言中如何书写。可以从库中选择一条，或选 *None: only my specification*。插件自带一条针对日语的提示词（现实世界的地名和机构名用通行的日语形式，虚构的外国名字用片假名，日本人名用汉字并附读音，作品世界中的自造术语用汉字并以片假名标注读音，即 *gikun*）；它带有 *built-in* 标记，始终可用。
- **Specification。** 针对*这本*书的自由文本，会添加在提示词之后：哪些内容略去（次要角色）、某类词语在这里怎么写、你想要的某种拼写。如果没有提示词，模型得到的就只有这段文字。
- **From part / To part**，然后点击 **Extract the words**。各部分会依次读取（在速度慢的模型上，一个部分要花好几分钟），标签页显示 *Part 3 of 12*，**Stop** 会在当前正在读取的部分完成后停止。失败的部分会计数，运行继续进行；如果书籍没有语言、没有模型，或者既没有提示词也没有说明，运行会直接结束。

术语表中已有的词语（任何层级，即使已停用）会告知模型，不会再次提议，因此对同一范围运行第二次只会添加新的内容。模型为术语归入的*类别*（“Fictional coined term / gikun”）会写入条目的备注。你不需要描述输出格式：无论提示词怎么写，插件都会要求固定的格式。

**提示词库。** *Settings → Extension Settings → Real Language Translator* 中有 **Extraction prompts** 列表：你自己的提示词，每条包含名称和指示，可以添加、编辑、删除和重新排序。**Copy a built-in prompt** 会把内置提示词的一份副本放进你的列表中供你修改。提示词属于你，而不属于某本书；书籍会记住它选择了哪一条以及它的说明。

![设置中的提取提示词库](../../images/plugin-reallang-prompts.png)

<a id="more-than-one-language-in-a-book"></a>

## 一本书中的多种语言

一个既有日语使用者又有韩语使用者的故事，两种语言都需要。书籍先指定**第一种语言**（上面的字段，也可能由文件夹或你的设置给出），**Languages** 标签页则可以从你的库中逐一添加**其他语言**，
也可以将它们移除。

- **每种语言有自己的使用者**，各在单独的标签页中设置。第一种语言和以前一样，除你列出的角色外所有人都使用；**你添加的语言起初是“只有列出的角色
  使用它”，且没有列出任何人**，因此在你列出使用者之前，不会为它发出任何请求。如果某个角色使用的是另一种语言，请在第一种语言中把该角色列为例外，否则第一种语言
  也会被要求翻译其台词（两种语言都认领的台词，归先被请求的那种语言）。一个角色可以使用多种语言（在两种语言中都列出他们；部分的文本会告诉模型某句
  台词用的是哪一种）。
- **每种语言一次请求**：只包含该语言的规则和备注，以及其使用者的台词。含有两种语言台词的部分需要两次请求，依次进行；第二次
  读取该部分时，第一种语言的台词以英文呈现，并保持这些台词已翻译的状态不变。如果某一部分的视角角色和在场角色全都不是某语言的使用者，就不会为该语言
  发出请求（没有指明任何角色的部分，会为每种有使用者的语言发出请求）。
- **段落知道自己的语言。** 针对一种语言再次执行 **Translate dialogs (real language)** 时，不会影响其他语言的台词；**Put the English back** 可以针对一种语言，也可以针对全部语言。
- 当书籍有多种语言时，**菜单会询问是哪种语言**：部分的菜单（某一种语言或 *All languages*）以及选中句子后的右键菜单（一种语言）。
  **Translate parts** 有一个 *Language* 字段（默认为全部语言）；*the parts that are not translated* 的意思是“尚未翻译成该语言的部分”。
- **自动运行**会把新的部分翻译成所有其使用者可能出现在其中的语言。
<a id="translating"></a>

## 翻译

- **手动：** 段落的菜单里有 **Translate** 子菜单（在正文上右击也会出现），其中有 **Translate dialogs (real language)**（这些项目以及 **Translate parts (real language)** 只在设有本插件语言的书中显示）。已经翻译过的段落会**从它的英文**重新翻译。设有多种语言的书会先询问[翻译成哪一种](#more-than-one-language-in-a-book)。
- **自动：** 开启 **Translate a new part by itself** 后，生成的段落一旦定稿就会立即翻译。对某个段落执行 *regenerate* 会给它换上新的英文，并移除旧的译文。
- **跟踪翻译进度。** 单个段落的翻译（手动、选中内容或自动）不会锁住页面：它列在左下角的[运行面板](../books/story-editor.md#the-panel-of-the-runs)中，附有模型的 **reasoning** 或 **answer** 随到随显的末尾部分，以及一个 **Stop** 按钮。在此期间，该段落显示 *Translating the speech of the part...*，其他操作无法翻译它。**Stop** 会立即取消当前请求，并且不再发起新的请求；如果有多种语言，在停止之前已经写好的语言仍保持已翻译状态。[范围](#translating)翻译有自己的窗口，该窗口会一直开在故事旁边。
- **模型漏掉的对话：** 翻译有时会让某句对话仍是英文。段落菜单中的 **Translate → Translate missing dialogs (real language)** 只翻译仍是英文的对话，已翻译的保持原样；选中文字后，右击菜单中的 **Translate → Translate missing dialogs in selection (real language)** 对选区涉及的对话做同样的处理。发送给模型的是段落的现状（包含已翻译的对话），并且只要求它翻译仍是英文的对话，因此这样运行比翻译整个段落更省钱。除了对话之外不会写入任何内容，所以这种方式无法翻译模型不认为是对话的句子：这种情况请用 *Translate selected text*。
- **你自己写的句子：** 在段落正文中选中它，右击并选择 **Translate → Translate selected text (real language)**。模型会结合周围的故事内容来翻译；英文会作为原文保留。如果选区中包含已翻译的对话，操作会被拒绝。
- **范围：** 故事工具菜单中的 **Translate parts (real language)** 会打开一个一直开在故事旁边的窗口：可从某个段落到某个段落执行 *Translate the parts that are not translated*、*Translate the
  translated parts again* 或 *Put the English back*，并带有 **Stop** 按钮。

![翻译一段范围内段落的窗口](../../images/plugin-reallang-range.png)

译文的保存方式与正文的任何改动一样：段落的历史记录会新增一个版本，该段落**不会被标记为已编辑**，英文也会保留。当段落被重新翻译或恢复为英文时，**你手动修改过的对话会保持原样**，因为其中是你自己的文字。

<a id="what-the-reader-sees"></a>

## 读者看到的内容

已翻译的对话带有**点状下划线**；点击它会在弹出框中显示英文：读音（当该语言要求时）、说话者以及听者是否听不懂；如果你在翻译完成后又编辑过译文，还会显示一条红色提示。

**Edit the source**（弹出框中的按钮，只在你自己的视图中出现）会打开一个窗口，显示故事中现有的译文和模型读取的英文。当母语者手工修正了日语、而英文现在表达的是另一个意思，或者模型把英文弄错时，就可以使用它。保存后，这句对话会获得新的英文，并把现在的译文视为该英文所对应的版本（红色提示随之消失），模型也会改为读取新的英文。段落的正文不会改变。`reallang-edit-source` 可以从命令行完成同样的操作。

**Search and replace in the sources**（*Real language* 标签页顶部带箭头的按钮）会打开应用的搜索和替换窗口，范围是当前分支中已翻译对话的英文原文（支持纯文本或正则表达式）。只有原文会改变；译文本身的词句要用本书的搜索和替换功能来替换。

![编辑对话原文的窗口](../../images/plugin-reallang-source.png)

![对各句对话的英文原文进行搜索和替换](../../images/plugin-reallang-search-replace.png)

![一句已翻译的对话及其弹出框中的英文](../../images/plugin-reallang-story.png)

[已发布的书](../books/publishing.md)按照本书的设置来显示，由 **Readers of the published book see** 决定：*the translation, the English on click*（默认）、*the translation
only*（英文永远不会发送到读者的浏览器）或 *the English only*。

<a id="exporting"></a>

## 导出

当书中有已翻译的对话时，[导出](../books/export.md)对话框中会有 **Translated speech (real language)** 字段：*the translation as it is*、*the English only*、*the translation with
the English in footnotes* 或 *the English with the translation in footnotes*。导出永远不会改变书中存储的正文。

![包含已翻译对话选项的导出对话框](../../images/plugin-reallang-export.png)

<a id="together-with-the-conlang-translator"></a>

## 与 Conlang Translator 配合使用

一本书可以同时包含两者：精灵使用的人造语言和城镇居民使用的日语。每个插件有各自的说话者、各自的语言设置和各自的段落标记内容，两者的内容互不干扰。每个模型读到的英文中，两者的原文都会还原。[导出](../books/export.md)会把两者的脚注合并为一套编号，阅读器也会在同一页面中绘制两者的对话。请为两者的 **Readers of the published book see** 设置相同的值：一个页面只绘制一次，由先处理到它的插件完成。
<a id="commands"></a>

## 命令

界面上能做的一切，也都可以作为命令来执行，供[命令行](../commands/index.md)和[代理](../agents.md)使用。语言用它的**名称**（不区分大小写）或 ID 来指定；部分则用它的短标识或它在当前分支上的位置来指定（第一部分为 1）。

| 命令 | |
|---|---|
| `reallang-list`, `reallang-create`, `reallang-update`, `reallang-delete` | 语言库。`reallang-create` 接受一个 `preset`（`ja-kana-kanji`、`ja-kana`、`ja-romaji`、`other`）。`reallang-delete` 会先询问。 |
| `reallang-set-book-language` | 当前打开的书的语言（其 *Extension Settings* 中的 **Language of the speech** 字段）。 |
| `reallang-add-book-language`, `reallang-remove-book-language` | 当前打开的书的其他语言。移除时会询问用户。 |
| `reallang-status` | 本书的语言，以及哪些部分已翻译。 |
| `reallang-translate-part`, `reallang-translate-range`, `reallang-translate-sentence`, `reallang-translate-text`, `reallang-revert-to-source` | 翻译：单个部分（`missingOnly` 只翻译仍是英语的台词，`within` 引用一段文字，将范围限定于此）、一个范围（`mode` 取 *new* 或 *again*）、某个部分中的一个句子、一段只返回结果的文本，以及回译出的英语。加上可选的 `language` 时，它们只针对本书的某一种语言（默认针对全部语言；句子或文本则默认针对第一种语言）。 |
| `reallang-glossary`, `reallang-glossary-set`, `reallang-glossary-remove`, `reallang-glossary-accept`, `reallang-glossary-switch`, `reallang-glossary-move` | 当前打开的书在某种语言下的[术语表](#the-glossary-of-names-and-special-words)：读取合并后的条目及其所在层级；在某个 `level` 添加或修改条目（`language`、带 `folder` 名称的 `folder`、`book`）；删除条目（会询问）；接受建议条目；为本书停用或启用较高层级的某个词；将本书的某个条目上移。 |
| `reallang-extract-terms`, `reallang-extraction-set` | [词语提取](#extracting-the-words-by-model)：`reallang-extraction-set` 为当前打开的书选择 `prompt` 并写入 `specification`（未给出的内容保持不变），`reallang-extract-terms` 阅读从 from 到 to 的各个部分，并向本书的术语表提出术语建议（`language` 用于指定语言）。 |
| `reallang-extraction-prompts`, `reallang-extraction-prompt-set`, `reallang-extraction-prompt-remove` | 提取提示词库：列出内置的和你自己的提示词；添加或修改一条（指定内置提示词时会生成副本）；删除一条（会询问）。 |
| `reallang-edit-source` | 设置某句已翻译台词的英语原文（`part`、按 `reallang-list-passages` 编号的 `speech`、`source`）；当前的译文即视为与该原文对应。会替换旧原文。 |
| `reallang-get-source`, `reallang-list-passages` | 读取：某个部分中模型所读到的文本（英语），以及某个部分中已翻译的台词及其读音和英语。 |
| `reallang-speakers`, `reallang-set-speakers-mode`, `reallang-set-speaker`, `reallang-remove-speaker` | 在当前打开的书中谁说这种语言（`language` 指定本书的某一种语言，默认为第一种）；`reallang-set-speaker` 还会设置 `understands` 的理解程度。 |
| `reallang-set-understanding-prompt` | 是否将理解程度自动插入故事的提示词，以及插在距末尾多少条消息处。 |
| `reallang-understanding` | 以文本形式给出谁听不懂哪种语言，供 {%{`{{command::reallang-understanding::<characters>}}`}%} [宏](../templates/macros.md#commands)使用（角色参数可省略）。 |

一种语言就是几行规则，在代理运行时没有工作副本（Conlang Translator 会连同词库一起复制语言）：代理创建或修改语言时，会立即改动你的语言库。说话者、本书的设置和段落则属于这本书，随本次运行的书籍副本一起保存。

<a id="limits"></a>

## 限制

- **质量取决于模型。** 敬语是日语的难点；规则和角色备注会对此加以引导，至于是否足够，要靠人工阅读几个部分来判断。
- **说话者决定请求哪些语言**，依据是某个部分的视角和在场角色。对于列出了说话者的语言，如果某个角色没有被该部分提及，其台词可能会被漏掉；在一次请求内部，则以该部分的文本为准。
- **没有第二遍处理**来改写译文使其更自然，目前也还没有回译检查。
- **没有振假名。** 读音只是弹出框中的一行文字，而不是页面上的注音文字。
- **由另一个翻译插件翻译过的部分**，本模型读到的是带有该译文的文本（而非其英语原文）；它只会被告知那里的台词是另一种语言。
- **手机上**可以使用面板和编辑器；故事一侧的功能（菜单、范围窗口、在故事中点击）尚未在手机上试过。
