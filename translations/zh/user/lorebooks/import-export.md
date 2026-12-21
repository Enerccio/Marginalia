---
label: 导入与导出
order: 80
---

# 导入与导出

<a id="exporting"></a>

## 导出

在编辑器中选中世界书，点击 **导出** 按钮（文件图标，*导出世界书*）。浏览器会下载
`<lorebook name>.json`，其中包含：

- 这本世界书及其 **所有子世界书**（每一层级），连同它们的名称、描述、启用状态和标签；
- 每个条目的内容、备注、顺序、过滤条件、插入模式、标签和否定标签。

你可以用它保存副本、与其他用户分享一个世界观，或把它迁移到另一套安装环境。[扩展](../extensions/index.md) 保存在世界书或条目中的数据也在这个文件里，导入时会一并恢复。
[Lorebook VCS](../extensions/lorebook-vcs.md) 扩展的条目修订记录属于原来的条目，不会显示在导入后新建的条目上；该扩展为这些记录提供了单独的导出功能。

<a id="exporting-for-sillytavern"></a>

### 导出给 SillyTavern

**导出** 按钮会打开一个包含两项的菜单：**导出世界书**（即上面的文件）和 **导出到 SillyTavern**，后者会把世界书下载为 SillyTavern 可以导入的 world info 文件。它是[导入](#importing-sillytavern-world-info)的反向操作：

| Marginalia | SillyTavern |
|---|---|
| *条目名称* | 标题 / 备忘（`comment`） |
| *内容*、*顺序*、*已启用* | 内容、顺序、禁用 |
| 无过滤条件 | 常驻条目（🔵） |
| *文本 / 内容* 过滤条件 | 一个主关键词 |
| *关键词（任一）* | 每个关键词对应一个主关键词 |
| *关键词（全部）* | 第一个关键词为主关键词，其余为次要关键词，逻辑为 *AND ALL* |
| *正则表达式* | 一个写成 `/pattern/flags` 形式的关键词 |
| *在世界书区块中* | 位置为 *before character definitions* |
| *在用户提示词之前* | 位置为 *at depth* 1 |
| 标签 | 角色过滤器（按名称）；只有当条目没有标签时，否定标签才会导出（*exclude*） |

**子世界书会被合并**：由于 SillyTavern 不支持世界书嵌套，文件中先是这本世界书的条目，然后是其子世界书的条目。SillyTavern 中没有对应功能的内容会被略去：条目的 *备注*、与标签同时存在的否定标签，以及扩展的数据。SillyTavern 会在最近的聊天记录中匹配关键词，反方向的情况请参见[有哪些运作方式不同](#what-works-differently)。

!!! warning
正则表达式是按 Java 语法编写的。SillyTavern 使用 JavaScript，因此简单的表达式可以正常工作，但 Java 独有的写法（占有型量词、`\p{...}` 字符类）在那里无法匹配。
!!!

<a id="importing-a-marginalia-lorebook"></a>

## 导入 Marginalia 世界书

1. 点击 **导入** 按钮（文件图标），选择 **导入 Marginalia 世界书**。
2. 上传从 Marginalia 导出的文件。

导入总是创建 **新的** 世界书——即这本世界书及其子世界书，结构保持不变——即使你已经有同名的世界书也是如此。导入的世界书会在编辑器中被选中。标签会按名称与你现有的标签匹配，没有匹配的则新建。

旧版 Marginalia 导出的文件（不带子世界书的单本世界书）也可以导入。

!!!
世界书也会随[书籍备份](../books/backups.md)一起迁移。恢复或克隆备份时，可以链接到你已有的世界书，而不是创建副本；参见[恢复备份](../books/backups.md#restoring-a-backup)。
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## 导入其他用户共享的世界书

导入菜单中的 **从其他用户导入** 会列出其他用户[共享](lorebooks.md#sharing-a-lorebook)的世界书，并显示名称、作者和描述；展开某一行可以阅读其中的条目，点击 **导入** 即可获得一份私人副本。只有作者共享的子世界书才会包含在内。与文件导入不同，这种方式无需导出和发送任何东西：作者只需勾选 **与其他用户共享**。

<a id="importing-an-archive-of-text-files"></a>

## 从压缩包导入文本文件

1. 点击 **导入** 按钮，选择 **从压缩包导入**。
2. 上传一个包含 `.md`（Markdown）文件的 `.zip` 文件。
3. 在表格中检查 **条目名称**，需要的话可以修改，然后点击 **导入**。

![上传压缩包的窗口](../../images/archive-lorebook-upload.png)

![导入前的条目名称](../../images/archive-entry-names.png)

Marginalia 会新建一本以该文件命名（不含 `.zip`）的世界书，**每个 `.md` 文件对应一个条目**。文件按名称顺序读取，名称中的数字按数值大小比较（`2.md` 排在 `10.md` 之前），压缩包内文件夹中的文件也是如此；条目按此次序获得 *顺序* 1、2、3……整个文件的内容即为 *内容*。其他文件、文件夹、隐藏文件（`.name`）以及在 Mac 上制作的压缩包中的 `__MACOSX` 文件夹都会被跳过。

**条目名称** 按以下优先顺序自动填写：

1. 压缩包根目录下的 `names.txt` 文件：每行一个名称，第一行对应按上述顺序排列的第一个 `.md` 文件，依此类推（空行表示该文件交由下一条规则处理；多余的行会被忽略）。可以用它一次为许多文件命名，例如用脚本生成；
2. 文件中的第一个标题（`# Chapter 1` 得到 *Chapter 1*）；
3. 去掉 `.md` 的文件名。

对话框中的表格会显示结果，你可以直接改写任何名称。

随后会显示导入进度。点击 **停止** 会在当前条目存储完毕后结束导入：世界书会保留已导入的条目（导入不会撤销），并有消息告知已导入了多少个文件。

导入的条目处于 **禁用** 状态：它们没有过滤条件，一旦启用就会随每次请求发送，而对于一整本书的章节来说，这通常并不是你想要的。请为需要的条目设置过滤条件或[标签](entries.md#tags)后再启用它们——处理大量条目时，**批量编辑** 是最快的方法。

如果想把这些文件作为段落导入到故事中，请参见[导入到书中](../books/story-editor.md#importing-into-the-book)。
<a id="importing-sillytavern-world-info"></a>

## 导入 SillyTavern 的世界信息

1. 点击**导入**按钮，选择**从 SillyTavern 导入**。
2. 上传从 SillyTavern 导出的世界信息文件（`.json`）。
3. 在**重命名名称**中添加你想修改的名称（如果有的话，见下文），然后点击**导入**。

Marginalia 会新建一本世界书，以世界信息（或文件）的名称命名，并逐条转换其中的条目：

| SillyTavern | Marginalia |
|---|---|
| 标题 / 备忘（`comment`） | *条目名称*（没有标题时取第一个关键词） |
| Content | *内容* - `{%{{{user}}}%}` 和 `{%{{{char}}}%}` 之类的宏照常有效，见[宏](../templates/macros.md) |
| Order | *顺序* |
| Disabled | *已启用*取消勾选 |
| Constant (🔵)，或没有关键词 | 始终激活（不设过滤器） |
| 主要关键词，以及可选的次要关键词及其逻辑 | 一个过滤器，见下文 |
| Case-sensitive、match whole words | 内置到过滤器中 |
| 位置 *before / after character definitions*、*example messages* | *在世界书区块中* |
| 位置 *author's note*（顶部 / 底部）、*at depth* | *在用户提示词之前* |
| Character filter | 标签（*exclude* 则为反向标签），按角色名称和标签 |

**关键词会变成过滤器。** 单个普通关键词会变成*文本*过滤器（`dragon`）。其他情况（多个关键词、次要关键词（*AND ANY*、*AND ALL*、*NOT ANY*、*NOT ALL*）、写成 `/regex/` 形式的关键词、区分大小写或全词匹配）都会变成一个效果相同的*正则表达式*过滤器。例如，关键词 `dragon`、`wyrm` 加上次要关键词 `fire`（*AND ANY*）会变成：

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

你不必读懂这些表达式；只有在懂正则表达式的情况下才去编辑它们。

<a id="renaming-characters"></a>

### 重命名角色

为别人的故事编写的世界信息，常常角色是对的，名字却不对。上传后打开的**重命名名称**窗口可以在导入过程中修改这些名字。每一行包含一个旧名称和它的新名称：从列表中挑选旧名称（即文件中找到的标题、关键词和角色名称）或手动输入，然后输入新名称。**添加重命名**会增加一行，叉号则删除一行。在输入框中按 <kbd>Enter</kbd> 即开始导入。

旧名称只要作为完整的单词出现，无论大小写都会被替换：`Alice`、`alice` 和 `Alice's` 会变成新名称，`Malice` 保持不变，`ALICE` 会变成全大写的新名称。重命名会修改世界书的名称，以及各条目的名称、关键词（包括 `/regex/` 形式的关键词）、内容和角色过滤器。所有重命名同时进行，因此两个角色可以互换名字。

勾选**告知模型重命名**（默认勾选）时，世界书会为每个重命名多出一个条目，名称类似 `Alice → Beatrice`，内容是说明 Beatrice 以前叫 Alice，提到 Alice 指的就是 Beatrice。它的过滤器是这两个名字（*关键词（任一）*），因此只要请求中出现任意一个名字，它就会被带入，例如故事的较早部分仍在使用旧名称，或者模型从原作中认识这个角色时。等到再没有任何地方使用旧名称后，就可以删除这些条目。

如果想原样导入文件，请让列表保持为空。

<a id="what-works-differently"></a>

### 有哪些不同之处

在 Marginalia 中没有对应功能的 SillyTavern 设置会列在条目的**备注**中，例如 *Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* 这些设置包括：

- probability、inclusion groups、sticky、cooldown 和 delay：只要匹配，条目就直接激活；
- *at depth* 插入：条目改为放在用户提示词之前。

最大的区别在于**关键词与什么内容进行匹配**。SillyTavern 扫描最近的聊天记录。Marginalia 匹配的是[正在撰写的段落的请求](entries.md#filters)（它的场景、角色和指令），而导入的条目正是从这里开始（它的 **Activation Context** 是*指令*）。因此，在 SillyTavern 中因为某个名字出现在最近几条消息里而激活的条目，在 Marginalia 中只有当你在本轮里提到这个名字时才会激活。要获得与 SillyTavern 相同的效果，请把条目的 **Activation Context** 设为*指令和故事段落*，并把**段落**设为要查看的最新段落数，见[在故事中查找](entries.md#looking-into-the-story)。导入时也不会设置递归激活（条目激活其他条目）：请通过世界书的 **scan depth** 开启，见[由其他条目带入的条目](entries.md#entries-brought-in-by-other-entries)。

导入之后，请浏览一遍各个条目，决定哪些应当始终激活，哪些保留过滤器，哪些更适合用[标签](entries.md#tags)来处理。
