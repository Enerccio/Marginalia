---
label: 提示词模板
order: 100
---

# 提示词模板

模板使用 [Handlebars](https://handlebarsjs.com/guide/) 语法，并扩展了 SillyTavern 的[宏](macros.md)。本页介绍每个模板可用的变量，以及语法中属于 Handlebars 的部分。

{%{

<a id="variables"></a>

## 变量

双花括号中的变量会被替换为它的值：`{{instructions}}` 会变成你为该部分写下的指令。值为空时，什么也不输出。

<a id="variables-of-each-template"></a>

### 各模板的变量

| 模板 | 变量 |
|---|---|
| **主模板** | `{{backgroundLore}}` 已激活的世界书条目（*在世界书区块中*），`{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}`、`{{summaries}}` 该分支的全部摘要，`{{annotations}}` 你标记为提供给模型的[笔记](../books/annotations.md#giving-a-note-to-the-model)，用于提示词中的各个部分 |
| **User Prompt** | `{{sceneSetting}}`、`{{povCharacter}}`、`{{presentCharacters}}`、`{{instructions}}` - 本回合的指令 |
| **Summary Prompt** | `{{text}}` 要做摘要的部分，`{{backgroundLore}}` 被摘要的部分写成时处于激活状态的设定 |
| **Meta Summary Prompt** | `{{summaryBlocks}}` 要合并的摘要，最早的在前，`{{backgroundLore}}` 元摘要所对应的部分写成时处于激活状态的设定 |
| **Lorebook entry** | `{{sceneSetting}}`、`{{povCharacter}}`、`{{presentCharacters}}`、`{{instructions}}`、`{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}` |

<a id="variables-available-everywhere"></a>

### 随处可用的变量

除了各自的变量外，每个模板还可以使用：

| 变量 | |
|---|---|
| `{{povCharacter}}`、`{{sceneSetting}}`、`{{presentCharacters}}`、`{{instructions}}` | 正在撰写的部分的回合指令（对于摘要：被摘要部分的回合指令）。 |
| `{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}` | 本书的叙事设置。 |
| `{{manuscriptName}}`、`{{manuscriptDescription}}` | 本书的名称和简介。 |
| `{{temporary-npcs}}` | 本书中已勾选的 NPC，需安装 [Temporary NPCs](../extensions/temporary-npcs.md) 扩展。其他扩展也可以添加变量，提示中会列出它们。 |

每个模板字段的提示弹出框（ⓘ）中也列出了这些变量。

<a id="typos"></a>

### 拼写错误

不存在的变量会被输出为单词 **`Error`**：`{{instruction}}`（少了一个 *s*）会把 *Error* 写进提示词。模板字段（本书的*提示词*、*设置*、世界书条目）会在字段下方把这类名称列为*未知名称（以“Error”发送给模型）*。这只是警告，模板仍会保存，所以请修正它列出的名称。变量和区块在任何地方都会被检查，包括不会被输出的 `{{#if}}` 分支内部。只作为条件使用的名称不会被报告，因为它们不会输出 *Error*：在 `{{#if name}}` 中，未知名称为假；在 SillyTavern 的 `{{if name}}` 中，它被当作普通文本，因此为真。

<a id="sections"></a>

## 区块

只有当变量有值时，区块才会输出其内容。在区块内部，`{{.}}` 就是该变量的值：

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

如果*场景设定*为空，整行都会消失——默认模板到处都这样使用，因此提示词里不会出现空的标题。

**反向区块**只在变量为空时输出其内容：

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

<a id="conditions"></a>

## 条件

`{{#if}}`，可带一个可选的 `{{else}}`：

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}` 与 `{{#if x}}` 相反。SillyTavern 的形式 `{{if x}}...{{/if}}` 同样可用，并且选项更多（取反、变量、比较），参见[条件语句](macros.md#conditionals)。

不带参数的宏可以像变量一样用在区块和条件中：

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## 注释与转义

| 语法 | 结果 |
|---|---|
| `{{!-- a comment --}}`、`{{! short comment }}` | 从输出中移除。可用来在模板里写笔记。 |
| `\{{instructions}}` | 按字面输出 `{{instructions}}`，而不是它的值。 |
| `{{{instructions}}}` | 与 `{{instructions}}` 相同。Marginalia 中不做任何 HTML 转义，所以 `<`、`&` 和引号都会原样输出。 |

SillyTavern 的注释 `{{// ...}}` 和转义 `\{\{...\}\}` 同样可用，参见[实用工具](macros.md#utility)。

<a id="order-of-evaluation"></a>

## 求值顺序

对于生成的某一个部分，模板按以下顺序处理：

1. **用户提示词**；
2. 已激活的**世界书条目**，按它们的顺序；
3. **主模板**。

它们共用一组[变量](macros.md#variables)：在用户提示词中用 `{{setvar}}` 设置的值，可以在世界书条目和主模板中读取；在世界书条目中设置的值，对之后的条目和主模板可见，但对用户提示词不可见，因为它已经处理完了。

世界书过滤器看到的是处理后的用户提示词，因此用户提示词中的宏可以产生能激活条目的文本。

<a id="what-is-kept-between-parts"></a>

## 在各部分之间保留什么

| | |
|---|---|
| **局部变量**（`{{setvar}}`、`{{.name}}`） | 随生成的部分一起保存。下一个部分以当前分支最后一个部分的值开始，因此每个分支都有自己的值。*重新生成*会从前一个部分的值重新开始。 |
| **全局变量**（`{{setglobalvar}}`、`{{$name}}`） | 随书保存，所有分支共享。*重新生成*或删除某个部分都不会撤销它们。 |
| **摘要** | 可以读取变量，但它们所做的更改会被丢弃。 |

`{{pick}}` 对同一本书每次给出相同的结果，`{{random}}` 每次都给出新的结果。

<a id="writing-your-own-templates"></a>

## 编写你自己的模板

从默认模板开始：打开提示弹出框并点击**插入默认模板**，然后再修改。需要保留的内容：

- 主模板中的 `{{#backgroundLore}}` 区块——没有它，世界书就不会被使用（只有设为*在用户提示词之前*的条目仍会到达模型）；
- 主模板中的 `{{#summaries}}` 区块——没有它，摘要就会丢失；
- 用户提示词中的 `{{instructions}}`——没有它，模型就看不到接下来应该发生什么；
- 摘要提示词中的 `{{text}}`——没有它，就没有可以做摘要的内容。

}%}
