---
label: 桌面应用
order: 100
---

# 桌面应用

桌面应用是供单台电脑使用的独立版 Marginalia。它自带 Java 运行时和服务器，只在你的电脑上监听，并在默认浏览器中打开。

<a id="download"></a>

## 下载

从[发布页面](https://github.com/Enerccio/Marginalia/releases)下载适合你系统的安装程序或压缩包。每个系统都发布四种版本：

| 文件 | 内容 |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | 安装程序：Linux（Debian、Ubuntu 及其衍生版）为 `.deb`，macOS 为 `.dmg`，Windows 为 `.msi` |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | 同样的安装程序，但**已装好所有内置[插件](../extensions/index.md)**（见下文） |
| `marginalia-<version>-<os>-<arch>-app` | 应用本体：macOS 为 `Marginalia.app`，Windows 为 `Marginalia.exe`，Linux 为 `bin/Marginalia` |
| `marginalia-<version>-<os>-<arch>` | 便携文件夹，用脚本启动，支持命令行[选项](#options) |

提供适用于 Windows x64、macOS（Apple Silicon 和 Intel）以及 Linux（x64 和 arm64）的版本。文件名中的 `<arch>`，对于 64 位 Intel 和 AMD 处理器（Windows、macOS Intel、Linux）是 `x86_64`，对于 ARM（Apple Silicon、Linux arm64）是 `aarch64`。

**校验下载文件（可选）。** 每个文件都带有 GitHub 的来源证明：一份经过签名的记录，表明该文件由 Marginalia 仓库自身的构建流程生成，以及基于哪个提交。使用 [GitHub 命令行工具](https://cli.github.com/)：

```sh
gh attestation verify marginalia-1.11.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

如果文件与构建生成的完全一致，它会显示 *Verification succeeded*；如果文件被改动过，校验就会失败。

<a id="install-and-start"></a>

## 安装和启动

+++ macOS
使用安装程序：打开 `.dmg`，把 *Marginalia* 拖到 *Applications* 中。使用压缩包：

1. 解压压缩包，把 `Marginalia.app` 移到 *Applications* 中。
2. 打开它。该应用带有开发者签名。如果某个发布版本还经过了 Apple 公证，它的 `.dmg` 会直接打开，不会询问。否则（较旧的版本，或未经公证的版本），macOS 第一次会拒绝打开：请打开 *System Settings → Privacy & Security*，向下滚动到关于 Marginalia 的提示，点击 *Open Anyway*，或者运行：

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
使用安装程序：运行 `.msi`。它只为当前用户安装（不需要管理员权限），把 Marginalia 添加到开始菜单和桌面；运行更新版本的 `.msi` 会升级已安装的版本（你的数据仍保留在 `.marginalia` 中）。使用压缩包：

1. 解压压缩包。
2. 运行 `Marginalia\Marginalia.exe`。
3. SmartScreen 可能会提示发布者未知。点击 *More info* → *Run anyway*。
+++ Linux
使用 `.deb`（Debian、Ubuntu 及其衍生版）：

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

它会安装到 `/opt/marginalia`，并把 *Marginalia* 添加到应用程序菜单；`sudo apt remove marginalia` 可将其卸载（你在 `~/.marginalia` 中的数据会保留）。使用压缩包：

1. 解压压缩包。
2. 运行 `Marginalia/bin/Marginalia`。
+++ 便携文件夹
1. 解压压缩包。
2. 运行 `bin/marginalia`（Windows 上为 `bin\marginalia.bat`）。
+++

启动需要几秒钟。随后 Marginalia 会在浏览器中打开 `http://127.0.0.1:8765`，并显示[首次启动](first-start.md)对话框。

<a id="installer-with-the-plugins"></a>

### 带插件的安装程序

**完整版**安装程序（文件名中带 `-full`）是同一个应用，并附带 Marginalia 自带的所有插件（Anthropic 和 Google 提供方、Reviewer、Beta Readers、Side Query、Arc Outline、各种生成器等等）。Marginalia 首次启动时，这些插件会被复制到 `~/.marginalia/extensions`，并显示在 *Admin → Extensions* 中；如果使用普通安装程序，则需要你自己在那里逐个安装。

- 每个插件只安装一次。如果你在 *Admin → Extensions* 中移除了某个插件，它就会一直保持移除状态，即使你之后更新到更新版本的 Marginalia 也是如此（新版本会带来更新的插件，并与旧插件放在一起；Marginalia 使用最新的版本，旧的 JAR 文件保留在 `extensions/old-versions` 中）。更新中新增的插件则会被安装。
- 在普通版之上安装完整版（或反过来）会保留你的数据和设置，每次更新也同样如此。
- 普通安装程序不会移除插件。你自己安装的插件永远不会被改动。

<a id="tray-icon"></a>

## 托盘图标

运行时，Marginalia 会在系统托盘（macOS 上是菜单栏）中显示它的图标（一页手稿，页边有一棵分叉的小树）。图标菜单有两项：

- **Open Marginalia** - 再次在浏览器中打开 Marginalia，例如在你关闭了标签页之后。
- **Quit Marginalia** - 停止服务器。关闭浏览器标签页并不会停止 Marginalia。

如果应用已在运行，再次启动它只会在浏览器中打开它。

![托盘图标及其菜单](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## 数据存放位置

| 内容 | 位置 |
|---|---|
| 数据库、备份、扩展 | `~/.marginalia`（Windows 上为 `%USERPROFILE%\.marginalia`） |
| 日志 | `~/.marginalia/desktop/logs/marginalia.log`（上一次运行的日志保存为 `marginalia.log.1`） |

要把 Marginalia 迁移到另一台电脑，请先退出它，然后复制 `.marginalia` 文件夹（连同 `secret.key`，它用于解密已保存的 API 密钥）。在做较大的改动之前，请先做一次[数据库备份](../administration/database-backups.md)。

<a id="options"></a>

## 选项

便携版启动脚本接受以下选项：

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning 其他地址
使用 `--host 0.0.0.0`（或其他地址）时，网络中的其他设备可以通过未加密的 HTTP 访问 Marginalia。如果要从其他设备访问，请改用部署在 HTTPS 之后的[服务器版](docker-server.md)。
!!!

<a id="updating"></a>

## 更新

退出 Marginalia，用新版本替换应用（或便携文件夹），然后重新启动。你的数据仍保留在 `.marginalia` 中，并会在首次启动时自动升级；在数据库结构发生变化之前，Marginalia 会在 `db-backups` 中保存一份[数据库副本](../administration/database-backups.md#copy-before-an-upgrade)。扩展是针对特定的 Marginalia 版本构建的，所以请同时更新它们（参见[管理扩展](../administration/extensions.md)）。

<a id="uninstalling"></a>

## 卸载

删除应用或文件夹即可。如果还想删除你的数据，请删除 `.marginalia` 文件夹。
