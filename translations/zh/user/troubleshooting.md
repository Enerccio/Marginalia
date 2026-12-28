---
label: 故障排除与常见问题
order: 900
icon: question
---

# 故障排除与常见问题

<a id="where-are-the-logs"></a>

## 日志在哪里？

大多数问题都会在日志中留下痕迹：

| 安装方式 | 日志 |
|---|---|
| 桌面应用 | `~/.marginalia/desktop/logs/marginalia.log`（Windows 上为 `%USERPROFILE%\.marginalia\desktop\logs`）；上一次运行的日志在 `marginalia.log.1` |
| Docker | `docker compose logs -f marginalia` |

应用中的错误对话框（*内部服务器错误*）也会显示错误信息；完整的详细信息请查看日志。

报告问题时，请附上页面左下角的版本文字（例如
`Marginalia 1.5.0 (93ec118)`：构建的版本号和 Git 提交）。

<a id="installing-and-starting"></a>

## 安装与启动

**macOS 提示应用“已损坏”或“无法打开”。**
该应用尚未签名。请右键点击它并选择*打开*，或运行
`xattr -dr com.apple.quarantine /Applications/Marginalia.app`。参见[桌面应用](getting-started/desktop-app.md)。

**Windows SmartScreen 阻止了应用。**
点击*更多信息* → *仍要运行*。

**浏览器打开的不是 8765 端口。**
8765 端口已被占用，所以桌面应用选用了一个空闲端口。请使用托盘菜单中的 **Open Marginalia**，或用
`--port` 启动以固定端口。

**“Marginalia did not start in time”。**
桌面应用无法启动其服务器。日志中会说明原因，通常是其他程序占用了文件，或某个扩展损坏（见[下文](#extensions)）。

**Docker：8080 端口已被占用。**
修改 `docker-compose.yml` 中端口映射的左侧，例如 `"8081:8080"`，然后打开 8081 端口。

**Marginalia 运行缓慢，或因“OutOfMemoryError”而停止。**
请增加内存：在 `docker-compose.yml` 的 `JAVA_TOOL_OPTIONS` 中设置 `-Xmx2g`（或更大）。

<a id="logging-in"></a>

## 登录

**“Save login”没有让我保持登录状态。**
保存登录需要服务器使用 HTTPS。请将 Marginalia 置于带 HTTPS 的反向代理之后，参见
[服务器（Docker）](getting-started/docker-server.md#https-and-reverse-proxy)。

**我忘记了密码。**
管理员可以为你设置新密码，或清除密码，这样你就可以用空密码登录并自行设置新密码，
操作位于 *Admin → Users*（参见[重置忘记的密码](administration/users.md#resetting-a-forgotten-password)）。
不支持通过电子邮件重置密码。

**再也没有人能以管理员身份登录了。**
没有管理员时，只能在数据库中重置密码：

1. 停止 Marginalia，并从[数据文件夹](administration/index.md#the-data-folder)中复制 `marginalia.sqlite` 作为
   备份。
2. 用 `sqlite3` 工具移除管理员的密码：
   ```sh
   sqlite3 marginalia.sqlite "UPDATE users SET passwordHash = NULL WHERE login = 'admin';"
   ```
   （请使用正确的用户名）。
3. 启动 Marginalia，用该用户名和**空**密码登录，然后立即通过
   **修改密码**设置新密码。

**“Server connection lost”，或页面不断重新加载。**
在反向代理之后，代理必须转发 WebSocket 并允许长时间的请求，参见
[服务器（Docker）](getting-started/docker-server.md#https-and-reverse-proxy)中的 nginx 示例。使用桌面应用时，可能是应用
已退出；请重新启动它。

**打开工作区时浏览器卡死。**
Marginalia 会重新打开你上次离开时打开的内容，因此一本非常长的书（例如从
归档导入的书）可能在你来得及做任何更改之前就让页面卡死。请在你的 Marginalia 地址（例如
`https://marginalia.example.com/reset`）后面加上 `/reset` 并打开，然后登录：工作区保存的状态（打开的书、选中的标签页、
筛选条件）会被清除，你将进入一个空的工作区。然后在你的
[账户](account.md)中设置**故事中一次加载的段落数**，再重新打开这本书。

<a id="models-and-generation"></a>

## 模型与生成

**“Failed to download model list”。**
请检查 URL 是否以 `/v1` 结尾、API 密钥是否正确，以及模型服务器是否正在运行。有些服务不提供
模型列表，此时请直接输入模型 ID。参见[推理服务提供方](inference-providers.md#per-type-settings)。

**Docker：无法连接同一台机器上的模型服务器。**
在容器内部，`localhost` 指的是容器本身。请使用 `http://host.docker.internal:<port>/v1`，并让模型
服务器监听所有地址，参见[同一台机器上的模型](getting-started/docker-server.md#models-on-the-same-machine)。

**“Book is missing model.” / “Book is missing protocol.”**
请在书的*简介*标签页中选择它们。在*设置*中设置*默认模型*和*默认协议*，这样新书就会自动使用它们。

**“Contextual limit not sufficient.”**
不含任何故事内容的提示词，就已经超出了上下文在预留回复空间之后剩下的空间。请提高提供方的
*最大上下文大小*（或协议的*最大上下文 Token 数*），降低*最大响应 Token 数*，或精简
模板、设定集条目和摘要。参见[限制](protocols.md#limits)。

**模型提示上下文过长。**
对某些模型来说，Marginalia 的 Token 计数略有偏差。请将*最大上下文大小*降低几百个 Token。当提示词看起来已经过大时，
请求发出前的警告会给出估算的大小。

**“The provider did not answer in time”、“The provider is limiting requests”、“The provider rejected the API key”……**
Marginalia 会用通俗的语言解释模型 API 的失败原因，参见
[错误信息](inference-providers.md#error-messages)。提供方对话框中的*测试连接*无需打开书籍，即可检查 URL、密钥和
模型。超时和重试次数按提供方分别设置。

**文字在句子中间停住了。**
达到了响应上限。请提高*最大响应 Token 数*（或协议的*最大回复 Token 数*）；推理模型
需要多得多的 Token，因为推理过程也会计入。

**启用推理后请求失败。**
该 API 不支持 `reasoning_effort`。请在提供方上关闭*启用推理*。

**“The summaries of the messages with IDs ... are outdated ... Continue generation and delete them?”**
被摘要覆盖的某个段落被编辑或删除了。选择*是*会删除过时的摘要并继续，之后请
重新生成摘要。选择*否*则会停止并保留它们：它们会在摘要总览中被标记出来，你可以在那里重新确认
内容仍然正确的摘要。参见[摘要过时的情况](books/summaries.md#when-summaries-become-outdated)。

**提示词中出现了“Error”一词。**
某个模板使用了不存在的变量或宏，通常是把 `instructions` 拼错成了 `instruction` 之类的笔误。
模板字段下方会列出这些名称。参见[笔误](templates/templates.md#typos)。

<a id="lorebooks"></a>

## 设定集

**某个条目没有被使用。** 请逐一检查[激活](lorebooks/entries.md#activation)中的条件：

- 条目是否已启用？它所在的设定集是否已启用，以及通向它的每一级子设定集是否都已启用？
- 它是否带有标签？如果有，书就需要拥有其中之一（书的标签在*简介*标签页中）。负面标签会将其排除。
- 设定集本身是否有**标签**？这些标签适用于其所有条目。
- 它是否有筛选条件？筛选条件只会查看**正在撰写的段落的指示**，而不会查看之前的故事，
  请在*在场角色*或指示中提到该角色。
- 筛选条件是否是正则表达式？无效的正则表达式永远不会匹配。

已生成段落上的**显示提示词**会显示发送了哪些设定。

**条目明明存在，模型却把角色的细节弄错了。** 带有
[简短版本](lorebooks/entries.md#short-versions)的条目可能是以简短形式发送的，而模型没有展开它：该段落的**设定集使用情况**会同时显示两者。请把
绝不能出错的内容放进简短版本，给条目设置筛选条件，让相关场景获得完整文本，或者对不会
自行展开条目的模型关闭简短版本。

<a id="prompts-and-settings"></a>

## 提示词与设置

**我无法切换到其他标签页。**
*设置*标签页中有未保存的更改。请点击**保存**或**放弃更改**。

**我的摘要提示词没有被使用。**
书自己的摘要提示词（*提示词*标签页）优先于*设置*中的*默认摘要提示词*；清空书中的该字段
即可使用默认值。元摘要有自己的提示词，即*默认元摘要提示词*。

**文风、视角或时态中的宏不起作用。**
这些字段是纯文本；只有模板才会处理宏。请把宏放进主模板或用户提示词中。

<a id="backups"></a>

## 备份

**我恢复了数据库备份，但什么都没变。**
恢复会在下次启动时生效。请重新启动 Marginalia。参见[恢复](administration/database-backups.md#restoring)。

**换到另一台电脑后，书籍备份不见了。**
书籍备份是文件，不属于数据库。请同时复制 `data` 文件夹，参见
[数据文件夹](administration/index.md#the-data-folder)。

<a id="extensions"></a>

## 扩展

**已安装的扩展没有出现。**
请关闭并重新打开这本书，或重新加载页面。

**某个扩展加载失败，也没有列在 Admin → Extensions 中。**
停止 Marginalia，从 `extensions` 文件夹中删除它的 JAR 文件，然后重新启动。参见
[扩展加载失败时](administration/extensions.md#when-an-extension-fails)。

**更新 Marginalia 后，某个扩展被拒绝或不再工作。**
扩展是针对某一个 Marginalia 版本构建的，并会在加载时接受检查。请打开报告
（Admin → Extensions → *验证*），并加载与你的 Marginalia 相匹配的扩展版本。参见
[扩展加载失败时](administration/extensions.md#when-an-extension-fails)。

**更新扩展后，运行的仍是旧版本。**
请先卸载旧版本，再加载新版本，或者重新启动 Marginalia。
<a id="faq"></a>

## 常见问题

**我写的内容会被发送到别处吗？**
只会发送到你自己配置的推理服务提供商：每一部分的提示词（以及 token 计数请求）都会发往该提供商的 API。如果使用运行在你自己电脑上的模型，数据不会离开本机。Marginalia 没有任何遥测。

**我应该用哪个模型？**
任何能写出好小说、上下文足够大的模型都可以；对于长篇作品，32 000 个 token 或以上的上下文会比较宽裕。你可以用同一本书多试几个模型——在*简介*标签页中切换提供商只需点一下。

**可以多人一起写同一本书吗？**
不可以。每本书只属于一位用户。其他用户可以在这本书[发布](books/publishing.md)后阅读它。

**可以离线使用 Marginalia 吗？**
可以，只要使用本地运行的模型（llama.cpp、LM Studio、Ollama 等）。Marginalia 本身不需要联网。

**怎样把我的书从 Marginalia 中导出？**
在*故事*标签页的设置菜单（⚙）中，可以将[故事导出](books/export.md)为文本、HTML、Word、PDF 或 EPUB。
如果想保留包括所有分支在内的全部内容，请[导出书籍备份](books/backups.md#exporting-and-importing)（JSON）。
你也可以在[阅读器](books/publishing.md)中阅读。

**可以在手机上使用吗？**
[阅读器](books/publishing.md)就是为手机设计的，而且 Marginalia 可以像应用一样添加到主屏幕（在浏览器菜单中选择 *Install app* / *Add to Home Screen*）。当浏览器窗口宽度小于 768 像素时，编辑器会切换为[手机布局](phone.md)。手机布局没有管理页面，世界书编辑器功能有所精简，也不支持全部扩展，因此更适合写作和阅读；设置和管理工作在较大的屏幕上会更方便。

**有浅色主题或其他语言吗？**
都有：语言选择器旁边的太阳 / 月亮按钮可以切换主题（默认为深色），语言选择器提供日语以及扩展带来的各种语言（参见[账户](account.md#theme)）。
