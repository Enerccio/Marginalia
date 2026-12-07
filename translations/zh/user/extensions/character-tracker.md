---
label: 角色追踪器
order: 19
---

# 角色追踪器

在侧边栏中查看你书里的全部角色：一份角色列表，每个角色带有标语、备注、图标和颜色，另外还有角色之间的关系，以及一张关系图。

<a id="the-characters-tab"></a>

## Characters 标签页

[故事编辑器](../books/story-editor.md)的左侧边栏中，*Outline* 旁边会多出一个 **Characters** 标签页。列表上方是一排按钮：**Add**（新建角色）、一个包含导入世界书条目功能的菜单、**Relationship map**，以及一个用于提示词设置的对话气泡按钮（将鼠标悬停在按钮上可查看名称）。

对话气泡按钮会打开一个弹出框，其中有 **In prompt**、**Depth** 和角色身份选项，与[作者注释](authors-note.md)类似；当角色信息包含在提示词中时，该按钮显示为绿色。勾选 *In prompt* 后，每次生成都会将角色信息作为一条消息发送给模型：每个角色占一行，包含名字、括号中的标语和备注，另附一份关系列表（`Mara -> Tomas: employs`，双向关系则为 `<->`）。*Depth* 是排在这条消息之后的消息数量（`0` 表示放在最末尾，位于你的指示之后；`1` 表示紧挨在指示之前），角色身份可选 *System*、*Assistant* 或 *User*。这段文字占用的 token 会从留给故事的空间中扣除。如果书中还没有任何角色，则不会插入任何内容。这些设置随书一起保存。

两者之间的魔杖按钮包含 **Import lore entries as characters** 和 **Import characters from lore with AI** 两个菜单项，详见[下文](#importing-characters-from-the-lorebook)。

列表按名字排序。每个角色都有自己的底色，显示其**名字**，下方以较小的字号显示**标语**（最多两行）。每个角色有以下按钮：

| 按钮 | |
|---|---|
| 箭头 | 展开角色，显示其**图标**和**备注**。 |
| 钢笔 | 在对话框中打开该角色。 |
| 垃圾桶 | 经确认后，删除该角色及其所有关系。 |

角色一经修改就会随书保存，因此书的备份中也包含它们。

![Characters 标签页](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## 为某一回合挑选角色

[新回合](../books/story-editor.md)表单中有 **POV character** 和 **Present characters** 两个字段。它们仍然是自由文本框，但每个字段末尾都有一个带人形图标的按钮，点击后会按名字顺序列出书中的角色。
从 **POV character** 的列表中选择名字，会替换字段中原有的内容；从 **Present characters** 的列表中选择名字，则会在末尾以逗号分隔追加，已经存在的名字不会重复添加。列表在你打开时才读取，所以刚刚添加的角色也会出现在其中。你依然可以输入任意名字，字段中的名字不一定非得是书中的角色。

<a id="the-character-dialog"></a>

## 角色对话框

**Add**（带加号的按钮，悬停提示为 *Add new character*）和钢笔按钮打开的是同一个对话框：

| 字段 | |
|---|---|
| **Name** | 必填。 |
| **Tagline** | 关于角色的寥寥数语，显示在列表和关系图中。 |
| **Note** | 任何你想记下的内容。 |
| **Icon** | 上传 PNG、JPEG 或 GIF 图片。图片会按比例缩小到最大 200 x 200 像素。 |
| **Color** | 角色在列表和关系图中的背景色。 |

按 **Save** 后，这些字段才会生效。

![一个角色及其关系](../../images/plugin-charactertracker-dialog.png)

如果在有未保存的更改时按下 **Cancel**（或 Esc），系统会询问你是否放弃这些更改；已经填写但尚未添加的关系也算在内。

![取消编辑有未保存更改的角色时弹出的询问](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### 关系

打开一个已有角色时，对话框还会列出它的关系：由该角色指向他人的（`→`）、由他人指向它的（`←`），以及单向关系（`↔`），每条关系都有名称和标语。垃圾桶按钮用于删除关系。

要添加关系，先搜索另一个角色，选择 **Direction**（*this character → other*、*other → this character* 或 *both ways*），输入 **Name**（例如*雇用*、*朋友*），还可以填写 **Tagline**，然后按 **Add relationship**（该按钮位于这些字段上方）。关系会立即保存。新建的角色要在保存之后才能添加关系。

<a id="importing-characters-from-the-lorebook"></a>

## 从世界书导入角色

如果你的角色已经写在世界书里，可以用魔杖菜单自动创建它们。**Import lore entries as characters** 会打开一个对话框，列出本书世界书及其所有子世界书中的条目，按条目的 *order* 排序。每个条目显示名称和一个复选框，还有一个 **i** 图标，点击后在弹出框中显示条目内容，方便你在决定之前快速看一眼；列表表头的复选框可以全选或全部取消。**Import** 会为每个勾选的条目创建一个同名角色（标语、备注、图标和颜色留空，由你自行填写），**Close** 则直接关闭，不做任何导入。

条目不会与你已有的角色进行比对：同一个条目导入两次，就会创建两个角色。

![从世界书导入角色](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### 借助模型导入

**Import characters from lore with AI** 让模型阅读世界书，替你写出角色：名字、标语、备注和一种适合他们的颜色，如果需要，还包括他们之间的关系。它会读取本书世界书及其子世界书中的每一个条目，包括关于地点或事件的条目，因为有些角色可能只在别的内容的条目里被提到。

| 字段 | |
|---|---|
| 模型 | 要使用的模型和协议；默认为本书的模型（如果本书没有设置模型，则为你的默认模型）。 |
| **Also import the relationships between the characters** | 模型同时写出它在设定资料中发现的关系（*是……的父亲*、*雇用*、*朋友*……）。对话框会记住你的选择。 |
| **Extra instructions** | 仅在本次导入时附加到提示词中，例如*只要主要角色*或*备注用英文写*。 |

按 **Read the lore**（或在 *Extra instructions* 中按 <kbd>Ctrl/Cmd+Enter</kbd>）开始导入。较大的世界书会分成多次请求发送，每次发送模型所能容纳的最大分量；每次请求还会附上你已有的角色和目前已找到的角色的列表，使模型沿用相同的名字，不会把同一个角色列出两次。对话框会显示当前正在执行哪一次请求，以及模型已经写出了多少个角色；按钮会变成 **Stop**，按下后结束导入，并保留此前找到的内容。如果某次请求失败，或其回答无法读取，按钮下方会给出提示。

随后，对话框会列出找到的内容，默认全部勾选：

- **Characters**：新角色（*New*），以及你已有但标语或备注仍为空、或颜色仍为默认色的角色（*Fills empty fields*）。角色按名字匹配，不区分大小写和空格。只会填补你角色中的空字段，你自己写的标语或备注绝不会被改动。追踪器中已有且无需补充任何内容的角色不会列出，列表上方的一行文字会统计它们的数量。将鼠标悬停在备注上可阅读全文。
- **Relationships**（如果你要求导入关系）：书中尚未记录的关系，每条都标明涉及的角色（`→` 表示从一方指向另一方，`↔` 表示双向）、名称和标语。

![从设定资料导入：模型找到的角色，包括新角色和需要补充内容的角色](../../images/plugin-charactertracker-lore-import.png)

取消勾选不需要的项目，然后按 **Import**。如果你取消勾选了某个新角色，与它相关的关系也不会导入。日后再次运行导入，只会添加新的内容。

所用的提示词是 *Settings → Extension Settings → Character Tracker* 中的 **Prompt of the import from lore**；留空则使用内置提示词（显示在该字段中）。它告诉模型要查找什么；插件会在其后附加回答格式的说明，所以你的提示词不必描述 JSON。模型按照给定的结构定义（schema）以 JSON 格式作答；如果模型的服务提供商不支持结构定义，模型就只能从提示词中得知格式。

旁边的 **Tokens of lore per request** 用于限制单次请求中放入多少世界书内容。留空则按模型上下文能容纳的最大量发送（上下文大小和回答长度取自该 AI 的设置；如果该 AI 没有设置上下文大小，则约为 8000 个 token）。数值越小，请求次数越多、每次的回答越短，这对容易在长列表中顾此失彼的模型很有帮助。
<a id="the-relationship-map"></a>

## 关系图

**Relationship map** 以图的形式显示本书中的所有关系。每个有关系的角色都是一个以其颜色为底、带有图标的圆圈（没有图标时则是一个方框），并附有名字和一句话简介；每个关系则是两个角色之间的一个箭头，附有关系名称和一句话简介。箭头指向目标角色；单向关系的两端都有箭头。没有任何关系的角色不会出现在图中。

![关系图](../../images/plugin-charactertracker-map.png)

角色围绕某一个角色排成一圈圈的环形，起初是关系最多的那个角色：与它有关系的角色位于第一环，与这些角色有关系的位于第二环，依此类推。**双击某个角色**，即可围绕它重新排列关系图。你还可以拖动角色、移动整张图，以及用鼠标滚轮缩放。

<a id="commands"></a>

## 命令

角色功能也提供[命令](../commands/index.md)，可用于命令行和[智能体](../agents.md)。这些命令作用于当前打开的书（对智能体而言，是它的工作副本），打开着的 Characters 选项卡会立即显示改动。指定角色时可以用它的**名字**（不区分大小写）；当两个角色重名时，则用它在 `/list-characters` 中的**编号**（按名字排序）。指定关系时用它在 `/list-character-relations` 中的编号。修改角色的命令只会改动你给出的字段；传入空文本会清除一句话简介或备注。图标只能在对话框中设置。

| 命令 | 作用 |
|---|---|
| `/list-characters` | 按名字排序列出角色：一句话简介、颜色、是否有备注、关系数量。仅读取。 |
| `/get-character character` | 显示一个角色及其备注和关系。仅读取。 |
| `/create-character name [tagline [note [color]]]` | 添加一个角色。`color` 为 `#rrggbb`。 |
| `/update-character character [name [tagline [note [color]]]]` | 修改一个角色。 |
| `/delete-character character` | 经确认后，删除一个角色及其关系。 |
| `/list-character-relations [character]` | 列出所有关系，或某个角色的关系。仅读取。 |
| `/add-character-relation source target name [tagline [bidirectional]]` | 添加一个从 `source` 到 `target` 的关系（*雇用*）；加上 `bidirectional` `true` 则添加一个双方对等的关系（*朋友*）。 |
| `/update-character-relation relationship [name [tagline]]` | 修改关系的名称或一句话简介。 |
| `/delete-character-relation relationship` | 经确认后，删除一个关系。 |
| `/character-tracker-map` | 以提示词所接收的文本形式输出角色及其关系。仅读取。 |

`character-tracker-map` 是为 [{%{`{{command::character-tracker-map}}`}%} 宏](../templates/macros.md#commands)准备的：把它放进主模板、用户提示词或某个世界书条目中，就能让角色信息出现在提示词里你想要的位置，用来代替（或补充）Characters 选项卡的自动插入。无论自动插入是否开启，它给出的始终是角色的当前状态。

添加和修改都不具破坏性；只有 `delete` 这类命令具有破坏性，你可以将智能体设置为在执行前先询问你。

当你勾选 Arc Outline 中[情节向导](arc-outline.md)的 **Characters** 工具时，它使用的也是这些命令，因此你可以一边讨论情节，一边充实角色阵容。

<a id="phone"></a>

## 手机

该选项卡位于故事的抽屉栏中，在大纲旁边，与[作者注](authors-note.md)一样。手机上的新回合表单中也有用于设置视角（POV）角色和在场角色的按钮。
