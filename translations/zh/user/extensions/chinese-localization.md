---
label: 中文本地化
order: 18
---

# 中文本地化

为用户界面的语言增加简体中文（中文（简体））。

中文由两个扩展组成：**chinese-localization**（语言本身，以及登录、用户、模型、设置和管理部分的文本）和 **chineselocalization**（Marginalia 的其余部分及其内置提示词）。
管理员需要同时加载这两个扩展。

<a id="using-it"></a>

## 使用方法

管理员加载扩展之后（参见[管理扩展](../administration/extensions.md)），工作区底部的 **Language** 选择器中（在[手机](../phone.md)上则在菜单中）就会出现 *中文（简体）*，与英语和日语并列。选择它，页面会以中文重新加载；这个选择保存在你的账户中，因此你在任何设备上登录都会使用它。每个用户各自选择自己的语言。

![中文界面的故事编辑器](../../images/plugin-chineselocalization.png)

界面会被翻译：菜单、按钮、提示消息，以及模板变量和宏的说明。尚无中文译文的文本以英语显示。

第二个扩展还会在设置的 **Prompt language** 中增加中文（*Settings → Templates*，参见[提示词语言](../account.md#prompt-language)）：此后，应用和插件的内置提示词会以中文发送。这是一项独立的选择，与界面语言无关。你的书籍、设定集以及你自己编写的提示词不会被改动。

<a id="removing-it"></a>

## 移除

卸载 chinese-localization 会移除界面语言中的中文；卸载 chineselocalization 会移除中文提示词，并以英语显示 Marginalia 自身的文本。此前选择了中文的用户，在选择其他语言之前，看到和发送的都是英语；他们的选择会被保留，扩展重新加载后再次生效。

<a id="for-developers"></a>

## 面向开发者

这两个扩展是添加语言的示例：参见[示例插件 → 中文本地化](../../developer/plugins/example.md#walkthrough-chinese-localization)。
