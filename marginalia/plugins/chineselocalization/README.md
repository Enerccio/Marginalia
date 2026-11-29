# Chinese localization

Adds Simplified Chinese (中文（简体）) to the languages of the Marginalia user interface and of its built-in prompts.

![The story editor in Chinese](../../../manual/images/plugin-chineselocalization.png)

## Usage

Chinese comes in two JARs: this one (Marginalia's own texts and its built-in prompts) and **chinese-localization** of
[llm-vaadin-commons-extensions](https://github.com/Enerccio/llm-vaadin-commons-extensions) (the language itself: the
texts of the platform, the login and administration pages, the formats). Load both in *Admin → Extensions*, in any
order. Without the second one Chinese is not offered; with it alone Marginalia's own texts stay in English.
*中文（简体）* then appears in the *Language* selector at the bottom of the sidebar (the menu on a phone); each user picks
their own language, and the page reloads with it.

Unloading chinese-localization removes the language; users who had it see the default language (English) until they
pick another one. Unloading this plugin leaves the language with Marginalia's texts in English and removes the Chinese
prompts.

## How it works

The plugin has no user interface code. Its extension implements `ExtensionHasLocalization` and returns, from
`getTextBundles()`, `MarginaliaLocalizationBundleZH` (the Chinese text of every key of `M_L`; the keys of the platform's
`L` and the language are in `chinese-localization`), and, from `getPromptDefaults()`,
`DefaultsZH`, the built-in prompts in Chinese (a subclass of `Defaults`; `DefaultsZHTest` checks that it translates every
text and keeps the Handlebars tags and placeholders). Marginalia registers both when the extension is loaded, so Chinese is
offered as a *Prompt language* too (the prompts do not need the other JAR), and removes them when it is unloaded. It is the example for localization in the developer
manual (*Plugin development → Example plugin*), copy it to add another language.
