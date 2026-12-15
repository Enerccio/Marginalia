---
label: 提示词模板
order: 100
---

# 提示词模板

模板使用 [Handlebars](https://handlebarsjs.com/guide/) 语法，并扩展了 SillyTavern 的[宏](macros.md)。本页介绍每个模板可用的变量，以及语法中属于 Handlebars 的部分。

{%{

<a id="variables"></a>

## 变量

双花括号中的变量会被替换为它的值：`{{instructions}}` 会变成你为这一部分写的指令。空值不输出任何内容。

<a id="variables-of-each-template"></a>

### 各模板的变量

| 模板 | 变量 |
|---|---|
| **Master Template** | `{{backgroundLore}}` 已激活的世界设定条目（*In Lore Block*），`{{narrativePov}}`，`{{narrativeTense}}`，`{{style}}`，`{{summaries}}` 该分支的所有摘要，`{{annotations}}` 你标记为要提供给模型的[备注](../books/annotations.md#giving-a-note-to-the-model)，针对提示词中包含的各部分 |
| **User Prompt** | `{{sceneSetting}}`，`{{povCharacter}}`，`{{presentCharacters}}`，`{{instructions}}` - 回合指令 |
| **Summary Prompt** | `{{text}}` 要摘要的各部分，`{{backgroundLore}}` 被摘要部分写成时生效的世界设定 |
| **Meta Summary Prompt** | `{{summaryBlocks}}` 要合并的摘要，最旧的在前，`{{backgroundLore}}` 元摘要所对应部分写成时生效的世界设定 |
| **Lorebook entry** | `{{sceneSetting}}`，`{{povCharacter}}`，`{{presentCharacters}}`，`{{instructions}}`，`{{narrativePov}}`，`{{narrativeTense}}`，`{{style}}` |

<a id="variables-available-everywhere"></a>

### 随处可用的变量

除了各自的变量之外，每个模板还可以使用：

| 变量 | |
|---|---|
| `{{povCharacter}}`，`{{sceneSetting}}`，`{{presentCharacters}}`，`{{instructions}}` | 正在写的这一部分的回合指令（对摘要来说：被摘要部分的回合指令）。 |
| `{{narrativePov}}`，`{{narrativeTense}}`，`{{style}}` | 书的叙事设置。 |
| `{{manuscriptName}}`，`{{manuscriptDescription}}` | 书的名称和简介。 |
| `{{temporary-npcs}}` | 这本书中已勾选的 NPC，前提是安装了 [Temporary NPCs](../extensions/temporary-npcs.md) 扩展。其他扩展也可以添加变量；提示会把它们列出来。 |

每个模板字段的提示弹出框（ⓘ）也会列出它们。

<a id="typos"></a>

### 拼写错误

不存在的变量会被输出为单词 **`Error`**：`{{instruction}}`（少了 *s*）会把 *Error* 放进提示词。模板字段（书的 *Prompts*、*Settings*、世界设定条目）会在字段下方把这类名称列为 *Unknown names (sent to the model as "Error")*。这只是一个警告——模板仍然会被保存——所以请修正它所列出的名称。变量和区块在所有地方都会被检查，包括不会被输出的 `{{#if}}` 分支内部。仅用作条件的名称不会被报告，因为它们不会输出 *Error*：在 `{{#if name}}` 中，未知名称为假；在 SillyTavern 的 `{{if name}}` 中，它被当作纯文本，结果为真。

<a id="sections"></a>

## 区块

区块只有在变量有值时才输出其内容。在区块内部，`{{.}}` 就是那个值：

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

当 *Scene Setting* 为空时，整行都会消失——默认模板在所有地方都这样使用，所以提示词中没有空的标题。

**反向区块**只有在变量为空时才输出其内容：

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

`{{#unless x}}...{{/unless}}` 与 `{{#if x}}` 相反。SillyTavern 的形式 `{{if x}}...{{/if}}` 同样可用，并且有更多选项（取反、变量、比较），见[条件](macros.md#conditionals)。

不带参数的宏可以像变量一样用在区块和条件中：

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## 注释与转义

| 语法 | 结果 |
|---|---|
| `{{!-- a comment --}}`，`{{! short comment }}` | 从输出中移除。可以用它们在模板中写备注。 |
| `\{{instructions}}` | 原样输出 `{{instructions}}`，而不是它的值。 |
| `{{{instructions}}}` | 与 `{{instructions}}` 相同。Marginalia 中不做任何 HTML 转义，所以 `<`、`&` 和引号都会原样输出。 |

SillyTavern 的注释 `{{// ...}}` 和转义 `\{\{...\}\}` 同样可用，见[实用工具](macros.md#utility)。

<a id="order-of-evaluation"></a>

## 求值顺序

对于生成的某一个部分，模板按以下顺序处理：

1. **用户提示词**；
2. 已被激活的**世界设定条目**，按它们的顺序；
3. **主模板**。

它们共用同一套[变量](macros.md#variables)：在用户提示词中用 `{{setvar}}` 设置的值可以在世界设定条目和主模板中读取；在某个世界设定条目中设置的值对之后的条目和主模板可见，但对用户提示词不可见，因为用户提示词已经处理完了。

世界设定过滤器看到的是处理之后的用户提示词，所以用户提示词中的宏可以产生激活条目的文本。

<a id="what-is-kept-between-parts"></a>

## 部分之间保留什么

| | |
|---|---|
| **Local variables**（`{{setvar}}`，`{{.name}}`） | 与生成的部分一起保存。下一个部分从当前活动分支最后一个部分的值开始，所以每个分支有自己的值。*Regenerate* 从之前那个部分的值重新开始。 |
| **Global variables**（`{{setglobalvar}}`，`{{$name}}`） | 与书一起保存，所有分支共享。*Regenerate* 或删除某个部分不会撤销它们。 |
| **Summaries** | 可以读取变量，但它们所做的更改会被丢弃。 |

`{{pick}}` 对同一本书每次给出相同的结果，`{{random}}` 每次给出新的结果。

<a id="writing-your-own-templates"></a>

## 编写你自己的模板

从默认模板开始：打开提示弹出框，点击 **Insert Default Template**，然后加以修改。需要保留的内容：

- 主模板中的 `{{#backgroundLore}}` 块——没有它，世界设定书就不会被使用（只有 *Before User Prompt* 的条目仍会到达模型）；
- 主模板中的 `{{#summaries}}` 块——没有它，摘要就会丢失；
- 用户提示词中的 `{{instructions}}`——没有它，模型就看不到应该发生什么；
- 摘要提示词中的 `{{text}}`——没有它，就没有可摘要的内容。

}%}
