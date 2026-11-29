---
label: Chinese localization
order: 18
---

# Chinese localization

Adds Simplified Chinese (中文（简体）) to the languages of the user interface.

Chinese is two extensions: **chinese-localization** (the language and the texts of the login, the users, the models,
the settings and the administration) and **chineselocalization** (the rest of Marginalia and its built-in prompts).
An administrator loads both.

## Using it

After an administrator loads the extensions ([Managing extensions](../administration/extensions.md)), *中文（简体）*
is in the **Language** selector at the bottom of the workspace (in the menu on a [phone](../phone.md)), next to
English and Japanese. Pick it and the page reloads in Chinese; the choice is saved in your account, so it is used on
every device you log in on. Every user picks their own language.

![The story editor in Chinese](../../images/plugin-chineselocalization.png)

The interface is translated: menus, buttons, messages, the descriptions of template variables and macros. A text that
has no Chinese translation yet is shown in English.

The second extension also adds Chinese to the **Prompt language** of the settings (*Settings → Templates*, see
[Prompt language](../account.md#prompt-language)): the built-in prompts of the application and of the plugins are then
sent in Chinese. It is a choice of its own, independent of the language of the interface. Your books, lorebooks and the
prompts you wrote yourself are not changed.

## Removing it

Unloading chinese-localization takes the language of the interface away; unloading chineselocalization takes the
Chinese prompts away and shows Marginalia's own texts in English. Users who had chosen it see, and
send, English until they pick another language; their choice is kept and applies again when the extension is loaded.

## For developers

The extensions are the example for adding a language: see
[Example plugin → Chinese localization](../../developer/plugins/example.md#walkthrough-chinese-localization).
