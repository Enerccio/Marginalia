---
label: 管理
order: 910
icon: tools
---

# 管理

管理员负责管理 Marginalia 的安装：用户账户、数据库备份、已删除数据的清理、更新和扩展。[首次启动](../getting-started/first-start.md)时创建的第一个账户就是管理员；它也可以把其他用户设为管理员。

管理员同时也是普通用户，拥有自己的书籍。他们看不到其他用户的书籍、设定集或设置，只能看到这些用户与所有人共享的设定集和协议。

<a id="the-admin-page"></a>

## Admin 页面

管理员在工作区底部有一个 **Admin** 按钮。在[手机布局](../phone.md#administration)下（窗口宽度小于 768 像素），它是抽屉菜单中的 **Admin** 标签页。点击它会打开管理页面，其中包含以下标签页：

| 标签页 | |
|---|---|
| **Users** | 创建、编辑和删除账户，以及授予用户[权限](permissions.md)。参见[用户](users.md)。 |
| **Database Backups** | 整个数据库的备份（可手动执行或按计划执行）及其恢复。参见[数据库备份](database-backups.md)。 |
| **Cleanup** | 永久移除已删除的数据。参见[清理](cleanup.md)。 |
| **Resource Files** | 查找已经没有任何内容在使用的资源文件，将它们下载为 ZIP，并从磁盘上删除。参见[资源文件](resource-files.md)。 |
| **Help assistant** | 根据手册回答问题的聊天功能：所用模型、提示词以及由谁承担费用。参见[帮助助手](help-assistant.md)。 |
| **Agents** | 当代理本身及其用户都没有自己的系统提示词和压缩提示词时，代理所遵循的系统提示词和压缩提示词。留空即使用内置提示词；信息图标中有 **Insert Default Template**，可将内置内容填入，方便你在副本上编辑。用户能用代理做什么，取决于他们的[权限](permissions.md)。此外还有 **Agents may send messages to the webhooks of users**：当代理需要用户而用户又关闭了应用时，服务器会调用用户在其设置中填写的地址（[当你不在时](../agents.md#when-you-are-not-there)）；如果这种做法在你这里不可接受，请将其关闭。 |
| **Statistics** | 是否记录[写作统计](../books/statistics.md)、统计数据保留多久，以及清除某个用户或所有人的统计数据。参见[统计](statistics.md)。 |
| **Jobs** | 向外部 AI 发出的所有请求的日志（谁、何时、哪些调用、结果如何）、用于手动删除旧条目的筛选器，以及显示当前正在运行的任务的页面 `/jobs`。参见[任务](jobs.md)。 |
| **GPUs** | 由语言模型与图像、语音服务器共享的一块显卡：GPU、GPU 锁（每个模型如何加载、如何从显卡上释放）及其执行的步骤、每个 GPU 当前承载的内容，以及 **Unload now**。参见 [GPU](gpus.md)。 |
| **Update** | 在 Docker 服务器上：当前运行的版本、服务器所跟踪分支的最新版本，以及用于更新并重启 Marginalia 的按钮。参见[更新](updates.md)。 |
| **API access** | 程序可以用哪些方式登录 [HTTP API](../account.md#api-keys)：**API keys**、**Device login (OAuth)**（默认关闭），以及是否启用 **Every user may use the API**（关闭时：只有管理员和拥有 *API access* 权限的用户可以使用），还有设备令牌的有效期（**Access token lifetime**、**Refresh token lifetime**）。关闭某种登录方式会立即使其密钥或设备失效；重新开启后它们会恢复可用。 |
| **Extensions** | 安装和移除扩展。参见[管理扩展](extensions.md)。 |

![Admin 页面的 Agents 标签页](../../images/admin-agents.png)

![Admin 页面的 API access 标签页，设备登录已开启](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## 数据文件夹

Marginalia 存储的所有内容都位于运行它的用户主目录下的 `.marginalia` 文件夹中（使用 [Docker 部署](../getting-started/docker-server.md)时，则是宿主机上的 `./data`）：

| 路径 | |
|---|---|
| `marginalia.sqlite`（以及 `-wal`、`-shm`） | 数据库：用户、书籍、设定集、设置，一切内容。 |
| `secret.key` | 用于加密数据库中 API 密钥的密钥。首次启动时创建，仅其所有者可读（在 Linux 和 macOS 上）；没有它，就无法读取已保存的 API 密钥。如果计算机上的其他用户也能读取它，日志中会给出提示：`chmod 600 secret.key`。 |
| `db-backups/` | [数据库备份](database-backups.md)。 |
| `data/<login>/backups/manuscripts/<book id>/` | 每个用户的[书籍备份](../books/backups.md)。 |
| `extensions/` | 已安装的[扩展](extensions.md) JAR 文件。 |
| `update/` | Marginalia 与 Docker 服务器的[更新监视程序](updates.md#setting-up-the-watcher)之间用来通信的文件：状态、上次更新的日志、更新请求。 |
| `agent-workspaces/<agent id>/` | [代理](../agents.md#the-working-copy)的文件（它的笔记和报告，在多次运行之间保留）。 |
| `agent-runs/<run id>/` | 代理的一次运行所保留的内容：书籍的起始状态（用于向你展示改动，随工作副本一起移除）、检查点和发现的问题（在清理功能彻底清除该次运行时移除）。 |
| `desktop/logs/` | [桌面应用](../getting-started/desktop-app.md)的日志。 |

要备份整个安装，请停止 Marginalia 并复制此文件夹（包括 `secret.key`）。在它运行期间，数据库请使用[数据库备份](database-backups.md)；书籍备份和扩展是普通文件，可以随时复制。
