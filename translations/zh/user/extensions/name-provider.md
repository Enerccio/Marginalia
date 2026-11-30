---
label: 名称提供器
order: 6
---

# 名称提供器

让模型从真实的名字中挑选，而不是自行编造：收录了许多国家最常见的名字和姓氏。[名称生成器](name-generator.md)编出的是听起来像某一类别的新名字，而这个扩展给出的是现实中存在的名字，每个名字都在罗马字写法旁附有原文写法：`Satō` 和 `佐藤`。

这个扩展没有自己的界面，也无需任何配置。由其他扩展把它的功能提供给模型：[Lore Generator](lore-generator.md#tools) 和 [Arc Outline](arc-outline.md)，你可以在其中选择模型可以使用哪些列表。它的套件是[工具窗口](tools.md)中的 *Name provider*，与 *Name generator* 套件并列，你可以勾选两者的列表、只勾选其中一者的列表，或者一个都不勾选。

<a id="what-the-model-can-do"></a>

## 模型能做什么

| 功能 | 作用 |
|---|---|
| `list_real_name_lists` | 列出各个名字列表；带 `filter` 时，只列出名称中含有其中词语的列表。 |
| `pick_real_names` | 从一个列表中随机挑选最多 100 个不同的名字。每个名字是一对：罗马字写法和原文写法。 |

如果列表中的名字少于请求的数量，则返回全部名字。模型会被告知（参见[工具窗口](tools.md#choosing-the-tools)中 *Name provider* 套件的提示）从拿到的结果中挑选名字，并按返回的样子书写，在适合故事设定时在旁边附上原文；它可以把同一国家的名字和姓氏组合起来。

<a id="commands"></a>

## 命令

同样的名字也可以通过[命令](../commands/index.md)获取，供命令行和[智能体](../agents.md)使用；智能体可以在自己的提示词中使用这些命令（例如用于 [Lore Generator](lore-generator.md) 的 `/generate-lore-entry`）：

| 命令 | 作用 |
|---|---|
| `/list-real-name-lists [<filter>]` | 以 JSON 数组的形式列出各个列表；带筛选条件时，只列出名称中包含筛选条件全部词语的列表（每个词语匹配某个单词的开头，顺序不限，不区分大小写）。 |
| `/pick-real-names list count` | 从列表中随机挑选最多 100 个名字，并以 JSON 数组的形式返回，其中每一项是一对：罗马字写法和原文写法。 |

两者都只做读取。

<a id="lists"></a>

## 列表

共有大约 180 个列表，名为 `<Country> - Surnames` 和 `<Country> - Forenames`：75 个国家的姓氏和 106 个国家的名字（`Japan - Surnames`、`Czechia - Forenames`、`Kosovo - Surnames`）。男女的名字放在同一个列表中。每个列表有 5 到约 150 个名字，都是该国最常见的。这些名字不是新造的：你得到的名字是现实中有人在用的名字。

另有几十个条目是按语言划分的列表**组**：`<Language> - Forenames` 和 `<Language> - Surnames` 对应西班牙语（18 个国家），此外还有葡萄牙语、法语、德语、英语、阿拉伯语、西斯拉夫语、东斯拉夫语和南斯拉夫语、北日耳曼语、北欧、乌拉尔语、波罗的语、突厥语、波斯语、汉语、南亚、东南亚、高加索、阿尔巴尼亚语和罗马尼亚语（在有相应列表的情况下）。它们和普通列表一样列出，在[工具窗口](tools.md)中算作一项。组中的每个名字都从随机选中的一个所属列表里挑选，各国被选中的机会相同，因此请求 20 个名字会得到来自多个国家的名字，同一个名字绝不会出现两次。使用多种语言的国家（比利时、卢森堡、马耳他、安道尔）不属于任何组。一个组就是 `name-groups.json` 中的一行，参见[插件 README](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-provider/README.md#groups)。

数据来自 [popular names by country 数据集](https://github.com/sigpwned/popular-names-by-country-dataset)（CC0），该数据集取自维基百科上最常见姓氏和最流行名字的列表。用非拉丁文字书写的名字（中文、日文、韩文、阿拉伯文、西里尔文等）带有罗马字写法，有的来自原始资料，有的由机器翻译生成，因此在拼写很重要时请自行核对。

<a id="usage"></a>

## 使用方法

在 *Admin → Extensions* 中加载这个扩展。它从下一次生成起生效，即使它是在使用它的扩展之后安装的，或者卸载后又重新安装，也同样如此。如果没有它和其他套件，就不会出现 *Tools* 按钮。
