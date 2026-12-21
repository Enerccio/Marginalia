---
label: 用户指南
icon: person
expanded: true
order: 900
---

# 用户指南

手册的这一部分面向使用 Marginalia 写作的人，以及为他人运行 Marginalia 的人。它讲解每一个界面和每一项设置，从安装 Marginalia、连接模型，到为故事创建分支、构建世界书和备份数据库。你不需要任何编程知识；有几页关于模板的内容会讲得更深一些，供想要精细调整发送给模型内容的人参考。

如果你是新手，请从[快速入门](getting-started/index.md)开始——几分钟之内，它就能带你从安装一路走到为一本书生成第一个段落。

<a id="how-marginalia-works"></a>

## Marginalia 的工作方式

你和一个大语言模型一起写故事。对于故事的每一个**段落**，你说明应该发生什么——场景、从谁的视角讲述、谁在场、几句指示——然后由模型写出正文。在每个段落之前，Marginalia 会用以下内容为模型构建提示词：

```mermaid
flowchart LR
    instr["Your instructions<br/>for the next part"] --> prompt
    story["The story so far<br/>(active branch)"] --> prompt
    sum["Summaries<br/>of older parts"] --> prompt
    lore["Lorebook entries<br/>relevant now"] --> prompt
    \style["Book prompts<br/>POV, tense, style"] --> prompt
    prompt["Prompt<br/>(templates)"] --> model["Model<br/>(inference provider + protocol)"]
    model --> part["New part"]
```

这张图中的一切都可以调整，用户指南也正是围绕它来组织的。

<a id="core-concepts"></a>

## 核心概念

| 概念                   | 它是什么                                                                                                                                                             | 了解更多                                                 |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------|
| **书籍**               | 一个故事以及属于它的一切：段落、提示词、世界书、摘要、备份。                                                                            | [书籍](books/index.md)                                   |
| **段落**               | 故事的一个片段，通常是模型的一次回答。你可以编辑、重新生成或删除它。                                                                       | [故事编辑器](books/story-editor.md)                     |
| **分支**               | 段落构成一棵树：你可以为某个段落写另一个版本，或从任意一个较早的段落出发走向不同的发展。*当前分支*就是你看到的内容，也是模型读到的内容。 | [分支与故事树](books/branches-and-story-tree.md) |
| **世界书**             | 关于世界和角色的笔记。每个**条目**只在相关时才会放入提示词，例如当某个角色的名字出现时。                            | [世界书](lorebooks/index.md)                           |
| **摘要**               | 较早段落的浓缩版本，让一本很长的书仍能装进模型一次可读取的范围。                                                                    | [摘要](books/summaries.md)                           |
| **元摘要**             | 摘要的摘要：把多个摘要合并成一段更短的文字，以腾出上下文空间。                                                                        | [摘要](books/summaries.md#meta-summaries)            |
| **模板**               | 带有占位符和宏的文本，提示词就由它构建而成。每本书都有自己的提示词，默认值在*设置*中。                                     | [模板与宏](templates/index.md)                  |
| **推理提供方**         | 与模型的连接：API 地址、API 密钥、模型及其限制。                                                                                                 | [推理提供方](inference-providers.md)             |
| **协议**               | 生成设置：temperature、top P、惩罚项以及可选的限制。提供方决定由*哪个*模型来写，协议决定*怎么*写。                                    | [协议](protocols.md)                                 |
| **文件夹**             | 存放书籍的地方，可以任意层级嵌套。它还可以保存设置（语言、风格、提示词），供其中的书籍继承。                                       | [文件夹](books/folders.md)                               |
| **标签**               | 书籍和世界书上的标记；标签还决定一本书使用哪些世界书条目。                                                                                   | [管理书籍](books/managing-books.md)                 |
| **扩展**               | 添加功能的插件，例如章节标记或 AI 审阅。                                                                                                    | [扩展](extensions/index.md)                         |
| **命令**               | 一个小操作，在故事菜单旁的命令行中输入 `/name` 即可运行；扩展会添加自己的命令。                                                         | [命令](commands/index.md)                             |
| **智能体**             | 一个通过命令、在某本书的副本上独立工作的 LLM；你可以查看它做了什么，然后采纳或丢弃。                       | [智能体](agents.md)                                       |

你创建的一切都属于你的账户。同一个 Marginalia 上的其他用户看不到你的书籍、世界书、提供方或设置——只能看到你选择[发布](books/publishing.md)的书籍，以及你选择[分享](lorebooks/lorebooks.md#sharing-a-lorebook)的世界书和协议（其他人可以导入一份副本，[协议](protocols.md#sharing-a-protocol)也是如此）。

<a id="the-workspace"></a>

## 工作区

登录后，你会看到工作区。左侧的标签页是 Marginalia 的主要区域，每个都带有一个小图标：

![工作区](../images/workspace.png)

| 标签页                  |                                                                                                             |
|-------------------------|-------------------------------------------------------------------------------------------------------------|
| **书籍**                | 你的书籍。打开一本即可写作。参见[书籍](books/index.md)。                                                 |
| **世界书**              | 你的所有世界书及其条目。参见[世界书](lorebooks/index.md)。                                  |
| **设置**                | 你的默认值：模型、协议以及新书的默认提示词。参见[账户与设置](account.md)。 |
| **协议**                | 生成设置。参见[协议](protocols.md)。                                                         |
| **推理提供方**          | 与模型的连接。参见[推理提供方](inference-providers.md)。                                   |
| **资源**                | 你上传的文件，例如段落的图片。参见[资源](resources.md)。                           |
| **回收站**              | 你删除的内容，保留到管理员清理为止。可以在这里恢复。参见[回收站](trash.md)。            |
| **书的智能体**、**世界书的智能体** | （实验性）你的书籍智能体和世界书智能体、它们的运行记录以及待审阅的结果。仅供有权使用智能体的用户。参见[智能体](agents.md)。 |

底部是**修改密码**、**退出登录**，以及管理员可见的**管理**。扩展可能会添加更多标签页和按钮。

在窄屏上（小于 768 像素），你会看到更简单的[手机布局](phone.md)：标签页收在抽屉里（包括管理），窗口为单列。布局在页面加载时确定：旋转设备或调整窗口大小后，请重新加载页面以切换到另一种布局。

<a id="sections-of-this-guide"></a>

## 本指南的章节

| 章节                                          | 内容                                                                                                                                                                                                                  |
|-----------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [快速入门](getting-started/index.md)   | 安装[桌面应用](getting-started/desktop-app.md)或[服务器](getting-started/docker-server.md)、[首次启动](getting-started/first-start.md)以及[快速上手](getting-started/quick-start.md)。 |
| [推理提供方](inference-providers.md) | 连接云端和本地模型、上下文限制、推理模型。                                                                                                                                                 |
| [资源](resources.md)                     | 你上传的文件：下载、替换和删除它们。                                                                                                                                                           |
| [笔记](notes.md) | 你的全局笔记，一个可以在任何界面旁打开的 wiki：阅读、撰写和搜索页面，页面之间的链接以及指向书籍页面的链接。 |
| [回收站](trash.md)                             | 已删除的书籍、世界书和其他对象，以及如何恢复它们。                                                                                     |
| [协议](protocols.md)                     | temperature、top P、惩罚项以及各协议的限制。                                                                                                                                                               |
| [书籍](books/index.md)                       | 管理书籍（克隆、标签、从归档导入）、故事编辑器（搜索和替换）、分支、书籍提示词、摘要、备份和发布。                                                                                                                         |
| [世界书](lorebooks/index.md)               | 创建世界书、条目及其激活方式、导入和导出（包括 SillyTavern）。                                                                                                                   |
| [模板与宏](templates/index.md)      | 发送给模型的内容以及如何修改它；宏参考。                                                                                                                                                 |
| [扩展](extensions/index.md)             | 内置扩展：Author's Note、Chapter Marker、Gemma 4 tools fix、Google Gemini、Instruction Exporter、Lore Generator、Lorebook VCS、Name generator、Name provider、Place provider、Reviewer、Side Query、Arc Outline、Character Tracker 以及中文本地化。                                                                                                                                          |
| [智能体](agents.md) | （实验性）让模型独立处理一本书：智能体、控制台、审阅并应用结果、限制。 |
| [命令](commands/index.md) | 故事菜单旁的命令行：运行命令、编写参数、停止耗时较长的命令。 |
| [正则表达式](regular-expressions.md) | 搜索和替换以及过滤器中使用的正则表达式，以及时间限制。 |
| [账户与设置](account.md)              | 你的密码、用户名和默认设置。                                                                                                                                                                       |
| [管理](administration/index.md)     | 面向管理员：用户及其权限、数据库备份、清理、安装扩展、帮助助手和智能体。                                                                                                                                         |
| [在手机上使用 Marginalia](phone.md)       | 手机布局：它与桌面版有何不同、缺少什么、哪些扩展可用。                                                                                                                           |
| [故障排除与常见问题](troubleshooting.md)   | 日志、常见问题及其解决办法。                                                                                                                                                                           |

<a id="conventions"></a>

## 约定

- 标签页、按钮和字段的名称用**粗体**或*斜体*表示，写法与 Marginalia 中显示的一致，例如 *管理 → Users*。
- `~/.marginalia` 是你主目录中的数据文件夹（Windows 上为 `%USERPROFILE%\.marginalia`）；在 Docker 服务器上，它是 `docker-compose.yml` 旁边的 `./data` 文件夹。
- 大多数更改会在你做出后立即保存。例外是*设置*标签页，它有一个**保存**按钮。
