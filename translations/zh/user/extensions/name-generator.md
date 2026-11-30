---
label: 名称生成器
order: 7
---

# 名称生成器

让模型可以去查询名称，而不是自己编造。这些名称源自真实名称的列表（许多国家的名字和姓氏、地点、神祇、怪物、药物、公司、食物等等），再由马尔可夫链生成全新的名称，因此听起来像那个类别，又不是照抄原有的名称。

该扩展没有自己的界面，也无需任何配置。它的功能由其他扩展提供给模型使用；目前有 [Lore Generator](lore-generator.md#tools) 和 [Arc Outline](arc-outline.md)，你可以在其中选择模型能使用哪些类别（见[供模型使用的工具](tools.md)）；它的工具套件是 *Name generator*，与 [Name provider](name-provider.md) 的 *Name provider* 并列，后者给出的是真实名称，而不是编造的名称。

![在 Lore Generator 的工具窗口中选择名称类别](../../images/tools-dialog.png)

<a id="what-the-model-can-do"></a>

## 模型能做什么

| 函数 | 作用 |
|---|---|
| `list_name_categories` | 列出名称类别；带 `filter` 时，只列出名称中包含其中词语的类别。 |
| `generate_names` | 为一个类别生成最多 100 个新名称。可以选择指定最短和最长长度。 |

如果不指定长度，生成的名称长度与该类别中名称的通常长度一致（长公司名的类别给出长名称，短名字的类别给出短名称）。模型也可以要求 2 到 30 个字母之间的其他长度。较小的类别返回的名称可能少于所要求的数量，因为链已经生成不出更多不同的名称了。模型可以自由地从中挑选一个、加以修改，或把两个组合起来；参见[工具窗口](tools.md#choosing-the-tools)中 *Name generator* 套件的提示。

<a id="commands"></a>

## 命令

同样的名称也能以[命令](../commands/index.md)的形式获取，可用于命令行和[智能体](../agents.md)，智能体可以在自己的提示词中使用它们（例如用于 [Lore Generator](lore-generator.md) 的 `/generate-lore-entry`）：

| 命令 | 作用 |
|---|---|
| `/list-name-categories [<filter>]` | 以 JSON 数组形式列出类别；带筛选条件时，只列出名称中包含其全部词语的类别（每个词匹配某个单词的开头，顺序不限，不区分大小写：`chad male` 能找到 *Africa - Central Africa - Chad - Male*，但找不到 *…Female*）。 |
| `/generate-names category count [min_length [max_length]]` | 为该类别生成最多 100 个名称，并以 JSON 数组形式返回。每次得到的名称都不同。 |

两者都只读取数据。

<a id="categories"></a>

## 类别

大约有 1270 个类别。类别名称说明了它们是什么：

- **世界各地的名字和姓氏**，来自 Kate Monk 的 Onomastikon：`Europe Western - France - Surnames`、`Ancient World - Egypt - Male`、`India - Hindu Gods - Goddesses`。这类有数百个。
- **75 个国家的姓氏**，即 [popular names by country dataset](https://github.com/sigpwned/popular-names-by-country-dataset)（CC0）中经罗马字转写的姓氏：`Armenia - Surnames`、`Japan - Surnames`、`Kosovo - Surnames`。这些列表很小（6 到约 150 个名称），因此链保持得很短，新名称与真实名称很接近；如果需要真实名称本身，请使用 [Name provider](name-provider.md)。
- **来自其他合集的列表**：神祇、天使、恶魔、古代城市和国家、皇帝、行星（fantasygen），Corpora（动物、塔罗牌、托尔金作品中的名称、《权力的游戏》中的家族、药物、医院、织物、宝石、编程语言……）以及 markov-namegen-lib（宝可梦、龙、鸡尾酒、银行、罗马地名……）。

<a id="groups"></a>

### 类别组

约有 170 个条目是类别的**组**。它们把一种语言的众多小列表合在一起，因此你只需请求 `German - Male`，而不必在 *Germany - Germanic - Male*、*Germany - Biblical - Male*、*Austria - First names - Male* 等之间挑选。组和其他类别一样会被列出，在[工具窗口](tools.md)中一个组算作一项。这些组包括：

- **按语言**，在有相应列表的情况下分别为 `- Male`、`- Female` 和 `- Surnames`：德语、法语、西班牙语（姓氏包括拉丁美洲）、意大利语、葡萄牙语、荷兰语、斯堪的纳维亚语、芬兰语族、波罗的语、爱尔兰、苏格兰、威尔士、凯尔特（以上全部）、西斯拉夫、东斯拉夫和南斯拉夫、希腊语、匈牙利语、罗马尼亚语、阿尔巴尼亚语、高加索、突厥语、波斯语、阿拉伯语、犹太、印度教（四个按字母排列的男性名字列表合为一个）、南亚、东南亚、马来—印尼、波利尼西亚以及非洲各地区（西部、东部、南部、北部、中部）。`Chinese`、`Japanese`、`Korean` 和 `Vietnamese` 有 `- Surnames`。
- **不限性别**：`<Language> - Forenames`（`German - Forenames`、`Spanish - Forenames`、`Celtic - Forenames`……）取该语言的男性和女性列表，以及其中性名字列表，因此一次调用返回的是男女混合的名字（比例取决于各列表的大小，男性大多占一半到四分之三）。中文、日语、韩语和越南语也有这种组。混合后会严重失衡的语言（突厥语、南亚、西非和南部非洲、马来—印尼）只有男性组和女性组。
- **历史时期**：盎格鲁-撒克逊、中世纪日耳曼、中世纪英格兰、古代近东。
- **美洲原住民**：`Native American - Male`、`- Female` 和 `- Surnames`（Onomastikon 中北美洲的类别：阿帕奇、苏族、易洛魁、切罗基、因纽特……），中美洲和南美洲也同样有（阿兹特克、玛雅、印加、亚马孙）。
- **其他**：`English - Surnames`（父名、职业、地点……）、`Saints`、`Deities`、`Fantasy Creatures`、`Game of Thrones Houses`。

对于每一个名称，扩展会先从组内随机挑选一个类别，然后用该类别的链生成名称（采用它通常的长度）。这样一个名称听起来属于某一个民族和语言，而不是所有成员的大杂烩，而一次调用会返回来自多个类别的名称。按来源或按字母拆分的国家列表，按其大小决定被选中的机会（含 600 个名称的列表比只有 10 个的列表更常被选中）；在整个语言和国家的组中（突厥语、高加索、波罗的语、波利尼西亚、非洲各地区、美洲原住民……），每个成员的机会相同。某些组的来源很短，而且部分是英语译名（*Calf-Woman*），因此生成的名称比较粗糙。
一个组就是 `name-groups.json` 中的一行（列出成员以及挑选方式），参见[插件 README](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md#groups)。

每个类别都有一条长度最适合它的链（短列表使用短链，这样较少重复原名称），以及其名称通常具有的长度。列表本身并不包含在 Marginalia 中：包含的只是概率，因此无法从扩展中读出原始名称。部分来源有自己的许可协议，参见[插件 README](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md)。

<a id="usage"></a>

## 使用方法

在 *Admin → Extensions* 中加载该扩展。它从下一次生成起生效；使用它的扩展在它加载后就能找到它，即使它是在那些扩展之后安装的，或者卸载后又重新安装，也是如此——无需重启 Lore Generator。如果没有它以及其他工具套件，Lore Generator 就不会显示 *Tools* 按钮。
