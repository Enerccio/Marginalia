---
label: Administration
order: 910
icon: tools
---

# Administration

Administrators manage the Marginalia installation: user accounts, database backups, cleanup of deleted data,
updates and extensions. The first account, created on the [first start](../getting-started/first-start.md), is an administrator;
it can make other users administrators too.

Administrators are also normal users with their own books - they don't see other users' books, lorebooks or settings, only the lorebooks and protocols those users share with everybody.

## The Admin page

Administrators have an **Admin** button at the bottom of the workspace. In the [phone layout](../phone.md#administration) (a window
narrower than 768 pixels) it is the tab **Admin** of the drawer. It opens the admin page with these tabs:

| Tab | |
|---|---|
| **Users** | Creating, editing and deleting accounts, and giving users [permissions](permissions.md). See [Users](users.md). |
| **Database Backups** | Backups of the whole database, on demand or on a schedule, and restoring them. See [Database backups](database-backups.md). |
| **Cleanup** | Permanently removing deleted data. See [Cleanup](cleanup.md). |
| **Resource Files** | Finding the files of resources that nothing uses any more, downloading them as a ZIP and deleting them from the disk. See [Resource Files](resource-files.md). |
| **Storage locations** | Folders outside the data folder for big files such as videos, and who may use them. See [Storage locations](storage-locations.md). |
| **Help assistant** | The chat that answers questions from the manual: the model, the prompts and who pays for it. See [Help assistant](help-assistant.md). |
| **Agents** | The system prompt and the compaction prompt that agents follow when neither they nor their user have one of their own. Empty is the built-in prompt; the info icon has **Insert Default Template**, which fills it in so you can edit a copy. What users may do with agents is their [permission](permissions.md). Also **Agents may send messages to the webhooks of users**: the server calls the address a user typed in their settings when an agent needs them and they have the application closed ([When you are not there](../agents.md#when-you-are-not-there)); turn it off where that is not acceptable. |
| **Agent commands** | Which commands each kind of agent can be given: a tab for **Book agents** (every command by default) and one for **Lorebook agents** (by default the commands of the lorebooks and of the extensions that work on lorebooks). Check a command to offer it to that kind of agent, for example a name generator to the lorebook agents, or uncheck it to keep it from them; commands that only work together (a list of name categories and the name generator) are checked and unchecked together; an agent still gets only the commands its own list allows. What you check or uncheck stays so, also when the extension of the command is installed again or updated; the reset button gives the command its default back. |
| **Statistics** | Whether the [writing statistics](../books/statistics.md) are recorded at all, how long they are kept, and clearing the statistics of a user or of everybody. See [Statistics](statistics.md). |
| **Jobs** | The log of everything that was asked of an external AI (who, when, which calls, how they ended), a filter that deletes old entries by hand, and the page `/jobs` with the jobs that run now. See [Jobs](jobs.md). |
| **GPUs** | One graphics card shared by the language model and the image and speech servers: the GPUs, the GPU locks (how each model is loaded and the card freed of it) and the steps they run, what each GPU holds now and **Unload now**. See [GPUs](gpus.md). |
| **Update** | On a Docker server: the running version, the newest version of the branch the server follows, and the button that updates and restarts Marginalia. See [Updates](updates.md). |
| **API access** | How programs may sign in to the [HTTP API](../account.md#api-keys): **API keys**, the **Device login (OAuth)** (off by default) and whether **Every user may use the API** (off: only administrators and users with the permission *API access*), and how long the tokens of devices live (**Access token lifetime**, **Refresh token lifetime**). Turning a way off stops its keys or devices at once; turning it on again brings them back. |
| **Extensions** | Installing and removing extensions. See [Managing extensions](extensions.md). |

![The Agents tab of the Admin page](../../images/admin-agents.png)

![The Agent commands tab: the name generator checked for the lorebook agents](../../images/admin-agent-commands.png)

![The API access tab of the Admin page with the device login turned on](../../images/admin-api-access.png)

## The data folder

Everything Marginalia stores is in the `.marginalia` folder in the home directory of the user that runs it (`./data`
on the host with the [Docker setup](../getting-started/docker-server.md)):

| Path | |
|---|---|
| `marginalia.sqlite` (with `-wal`, `-shm`) | The database: users, books, lorebooks, settings, everything. |
| `secret.key` | Key that encrypts the API keys in the database. Created on the first start, readable by its owner only (on Linux and macOS); without it, saved API keys can't be read. If it is readable by other users of the computer, the log says so: `chmod 600 secret.key`. |
| `db-backups/` | [Database backups](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Book backups](../books/backups.md) of each user. |
| `extensions/` | Installed [extension](extensions.md) JARs. |
| `update/` | The files Marginalia and the [update watcher](updates.md#setting-up-the-watcher) of a Docker server talk through: the status, the log of the last update, the request. |
| `agent-workspaces/<agent id>/` | The files of an [agent](../agents.md#the-working-copy) (its notes and reports, which it keeps between runs). |
| `agent-runs/<run id>/` | What a run of an agent keeps: the start of the book (to show you the changes, removed with the working copy), the checkpoints and the findings (removed when the run is purged by the cleanup). |
| `desktop/logs/` | Logs of the [desktop app](../getting-started/desktop-app.md). |

To back up a whole installation, stop Marginalia and copy this folder (including `secret.key`). While it runs, use
[database backups](database-backups.md) for the database; book backups and extensions are plain files and can be
copied at any time.
