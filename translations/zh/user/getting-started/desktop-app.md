---
label: 桌面应用
order: 100
---

# 桌面应用

桌面应用是 Marginalia 的独立版本，适用于单台电脑。它自带 Java 运行环境和服务器，只在你的电脑上监听，并在默认浏览器中打开。

<a id="download"></a>

## 下载

请从[发布页面](https://github.com/Enerccio/Marginalia/releases)下载适用于你系统的安装程序或压缩包。每个系统都提供四种版本：

| 文件 | 内容 |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | 安装程序：Linux（Debian、Ubuntu 及其衍生版）使用 `.deb`，macOS 使用 `.dmg`，Windows 使用 `.msi` |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | 同样的安装程序，但**已预装全部内置[插件](../extensions/index.md)**（见下文） |
| `marginalia-<version>-<os>-<arch>-app` | 应用本体：macOS 使用 `Marginalia.app`，Windows 使用 `Marginalia.exe`，Linux 使用 `bin/Marginalia` |
| `marginalia-<version>-<os>-<arch>` | 便携文件夹，通过脚本启动，支持命令行[选项](#options) |

提供适用于 Windows x64、macOS（Apple Silicon 和 Intel）以及 Linux（x64 和 arm64）的版本。文件名中的 `<arch>` 对于 64 位 Intel 和 AMD 处理器（Windows、macOS Intel、Linux）为 `x86_64`，对于 ARM（Apple Silicon、Linux arm64）为 `aarch64`。

**检查下载的文件（可选）。** 每个文件都由 GitHub 出具证明：这是一份带签名的记录，说明该文件确由 Marginalia 代码仓库自己的构建流程生成，以及对应的提交。使用 [GitHub 命令行工具](https://cli.github.com/)：

```sh
gh attestation verify marginalia-1.13.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

如果文件与构建生成的完全一致，会显示 *Verification succeeded*；如果文件被修改过，则验证失败。

<a id="install-and-start"></a>

## 安装与启动

+++ macOS
使用安装程序：打开 `.dmg`，将 *Marginalia* 拖到 *Applications*。使用压缩包：

1. 解压压缩包，将 `Marginalia.app` 移到 *Applications*。
2. 打开它。该应用由其开发者签名。如果某个版本还经过了 Apple 公证，它的 `.dmg` 会直接打开，不会有任何提示。否则（较早的版本，或未经公证的版本），macOS 在第一次打开时会拒绝：请打开 *System Settings → Privacy & Security*，向下滚动到关于 Marginalia 的提示，点击 *Open Anyway*，或者运行：

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
使用安装程序：运行 `.msi`。它只为当前用户安装（无需管理员权限），会在开始菜单和桌面添加 Marginalia；更新的 `.msi` 会升级已安装的版本（你的数据保留在 `.marginalia`）。使用压缩包：

1. 解压压缩包。
2. 运行 `Marginalia\Marginalia.exe`。
3. SmartScreen 可能会提示发布者未知。点击 *More info* → *Run anyway*。
+++ Linux
使用 `.deb`（Debian、Ubuntu 及其衍生版）：

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

它会安装到 `/opt/marginalia`，并在应用程序菜单中添加 *Marginalia*；`sudo apt remove marginalia` 会将其卸载（你在 `~/.marginalia` 中的数据会保留）。使用压缩包：

1. 解压压缩包。
2. 运行 `Marginalia/bin/Marginalia`。
+++ 便携文件夹
1. 解压压缩包。
2. 运行 `bin/marginalia`（Windows 上为 `bin\marginalia.bat`）。
+++

启动需要几秒钟。随后 Marginalia 会在浏览器中打开 `http://127.0.0.1:8765`，并显示[首次启动](first-start.md)对话框。

<a id="installer-with-the-plugins"></a>

### 带插件的安装程序

**完整版**安装程序（文件名中带 `-full`）是同一个应用，并附带 Marginalia 自带的全部插件（Anthropic 和 Google 提供方、Reviewer、Beta Readers、Side Query、Arc Outline、各类生成器等）。Marginalia 首次启动时，这些插件会被复制到 `~/.marginalia/extensions`，并显示在 *Admin → Extensions* 中；使用普通安装程序时，则需要你在那里逐个自行安装。

- 插件只安装一次。如果你在 *Admin → Extensions* 中移除了某个插件，它会一直保持移除状态，即使你更新到较新版本的 Marginalia 也一样（新版本会带来较新的插件，并将其放在旧插件旁边；Marginalia 使用最新的版本，并把较旧的 JAR 保留在 `extensions/old-versions`）。更新中新增的插件会被安装。
- 用完整版安装程序覆盖安装普通版（或反过来）会保留你的数据和设置，每次更新同样如此。
- 普通安装程序不会移除插件。你自己安装的插件绝不会被改动。

<a id="tray-icon"></a>

## 托盘图标

运行期间，Marginalia 会在系统托盘（macOS 上为菜单栏）中显示它的图标（一页手稿，页边带有一棵小小的分叉树）。它的菜单有两项：

- **Open Marginalia** - 在浏览器中重新打开 Marginalia，例如在你关闭了标签页之后。
- **Quit Marginalia** - 停止服务器。关闭浏览器标签页不会停止 Marginalia。

在应用已经运行时再次启动它，只会在浏览器中打开它。

![托盘图标及其菜单](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## 你的数据存放在哪里

| 内容 | 位置 |
|---|---|
| 数据库、备份、扩展 | `~/.marginalia`（Windows 上为 `%USERPROFILE%\.marginalia`） |
| 日志 | `~/.marginalia/desktop/logs/marginalia.log`（上一次运行的日志保存为 `marginalia.log.1`） |

若要把 Marginalia 迁移到另一台电脑，请先退出它，然后复制 `.marginalia` 文件夹（连同 `secret.key`，它用于解密已保存的 API 密钥）。在进行较大的改动之前，请先做一次[数据库备份](../administration/database-backups.md)。

<a id="options"></a>

## 选项

便携启动器支持以下选项：

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning 其他地址
如果使用 `--host 0.0.0.0`（或其他地址），你的网络内的设备可以通过普通 HTTP 访问 Marginalia。若要从其他设备访问，请改用置于 HTTPS 之后的[服务器版](docker-server.md)。
!!!

<a id="updating"></a>

## 更新

退出 Marginalia，用新版本替换应用（或便携文件夹），然后重新启动。你的数据保留在 `.marginalia` 中，并会在第一次启动时自动升级；在数据库结构改变之前，Marginalia 会在 `db-backups` 中保存一份[副本](../administration/database-backups.md#copy-before-an-upgrade)。扩展是针对某一个 Marginalia 版本构建的，因此请同时更新它们（见[管理扩展](../administration/extensions.md)）。

<a id="uninstalling"></a>

## 卸载

删除应用或文件夹即可。如果还想删除你的数据，请删除 `.marginalia` 文件夹。
