---
label: Prompt templates
order: 100
---

# プロンプトテンプレート

テンプレートは [Handlebars](https://handlebarsjs.com/guide/) の構文を使い、SillyTavern の[マクロ](macros.md)で拡張されています。このページでは、各テンプレートが受け取る変数と、構文のうち Handlebars の部分を説明します。

{%{

<a id="variables"></a>

## 変数

二重の波括弧で囲んだ変数は、その値に置き換えられます。`{{instructions}}` は、そのパートのために書いた指示になります。値が空の場合は何も出力されません。

<a id="variables-of-each-template"></a>

### 各テンプレートの変数

| テンプレート | 変数 |
|---|---|
| **Master Template** | `{{backgroundLore}}` 有効になったロアブックエントリー(*In Lore Block*)、`{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}`、`{{summaries}}` ブランチのすべての要約、`{{annotations}}` プロンプトに含まれるパートについて、モデルに渡すようマークした[ノート](../books/annotations.md#giving-a-note-to-the-model) |
| **User Prompt** | `{{sceneSetting}}`、`{{povCharacter}}`、`{{presentCharacters}}`、`{{instructions}}` - ターンの指示 |
| **Summary Prompt** | `{{text}}` 要約するパート、`{{backgroundLore}}` 要約するパートが書かれた時点で有効だったロア |
| **Meta Summary Prompt** | `{{summaryBlocks}}` 統合する要約(古いものから順)、`{{backgroundLore}}` メタ要約のパートが書かれた時点で有効だったロア |
| **Lorebook entry** | `{{sceneSetting}}`、`{{povCharacter}}`、`{{presentCharacters}}`、`{{instructions}}`、`{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}` |

<a id="variables-available-everywhere"></a>

### どこでも使える変数

どのテンプレートも、それ自身の変数に加えて、次の変数を使えます。

| 変数 | |
|---|---|
| `{{povCharacter}}`、`{{sceneSetting}}`、`{{presentCharacters}}`、`{{instructions}}` | 書かれるパートのターンの指示(要約の場合は、要約されるパートのもの)。 |
| `{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}` | ブックの語りの設定。 |
| `{{manuscriptName}}`、`{{manuscriptDescription}}` | ブックの名前と説明。 |
| `{{temporary-npcs}}` | [Temporary NPCs](../extensions/temporary-npcs.md)拡張機能がインストールされている場合の、ブックのチェック済み NPC。他の拡張機能が変数を追加することもあります。ヒントに一覧されます。 |

各テンプレート欄のヒントポップオーバー(ⓘ)にも、これらが一覧されます。

<a id="typos"></a>

### タイプミス

存在しない変数は、単語 **`Error`** として出力されます。`{{instruction}}`(*s* が抜けている)は、プロンプトに *Error* を入れてしまいます。テンプレート欄(ブックの *Prompts*、*Settings*、ロアブックエントリー)では、そのような名前が、欄の下に *Unknown names (sent to the model as "Error")* として一覧されます。これは警告にすぎず、テンプレートはそのまま保存されますが、一覧された名前は修正してください。変数とセクションは、出力されない `{{#if}}` の分岐の中も含め、すべての場所で検査されます。条件としてだけ使われている名前は *Error* を出力しないので、報告されません。`{{#if name}}` では未知の名前は偽になり、SillyTavern の `{{if name}}` ではただのテキストとして扱われ、真になります。

<a id="sections"></a>

## セクション

セクションは、変数に値がある場合にだけ内容を出力します。内側では、`{{.}}` がその値です。

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

*Scene Setting* が空の場合、行全体が消えます。デフォルトのテンプレートはすべてこの方法を使っているので、プロンプトに空の見出しが残りません。

**反転セクション**は、変数が空の場合にだけ内容を出力します。

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

<a id="conditions"></a>

## 条件

`{{#if}}` と、省略可能な `{{else}}`:

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}` は `{{#if x}}` の反対です。SillyTavern の形式 `{{if x}}...{{/if}}` も使え、こちらはオプションが多く(否定、変数、比較)、[Conditionals](macros.md#conditionals)で説明されています。

引数のないマクロは、セクションや条件の中で変数と同じように使えます。

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## コメントとエスケープ

| 構文 | 結果 |
|---|---|
| `{{!-- a comment --}}`、`{{! short comment }}` | 出力から取り除かれます。テンプレートの中のメモに使います。 |
| `\{{instructions}}` | 値の代わりに `{{instructions}}` をそのまま出力します。 |
| `{{{instructions}}}` | `{{instructions}}` と同じです。Marginalia では HTML エスケープは一切行われないので、`<`、`&`、引用符はそのまま出力されます。 |

SillyTavern のコメント `{{// ...}}` とエスケープ `\{\{...\}\}` も使えます。[Utility](macros.md#utility)を参照してください。

<a id="order-of-evaluation"></a>

## 評価の順序

生成される1つのパートについて、テンプレートは次の順序で処理されます。

1. **user prompt**
2. 有効になった **lorebook entries**(その順序で)
3. **master template**

これらはすべて、1組の[変数](macros.md#variables)を共有します。user prompt で `{{setvar}}` によって設定された値は、ロアブックエントリーと master template で読めます。ロアブックエントリーで設定された値は、後のエントリーと master template からは見えますが、すでに処理済みの user prompt からは見えません。

ロアブックのフィルターは処理済みの user prompt を見るので、user prompt のマクロが、エントリーを有効にするテキストを生み出すこともできます。

<a id="what-is-kept-between-parts"></a>

## パート間で保持されるもの

| | |
|---|---|
| **ローカル変数**(`{{setvar}}`、`{{.name}}`) | 生成されたパートとともに保存されます。次のパートは、アクティブなブランチの最後のパートの値から始まるので、ブランチごとに独自の値を持ちます。*Regenerate* は、その前のパートの値からやり直します。 |
| **グローバル変数**(`{{setglobalvar}}`、`{{$name}}`) | ブックとともに保存され、すべてのブランチで共有されます。*Regenerate* やパートの削除では元に戻りません。 |
| **要約** | 変数を読めますが、その変更は破棄されます。 |

`{{pick}}` は、同じブックなら毎回同じ結果を返し、`{{random}}` は毎回新しい結果を返します。

<a id="writing-your-own-templates"></a>

## 自分のテンプレートを書く

デフォルトから始めます。ヒントポップオーバーを開いて **Insert Default Template** をクリックし、それを変更してください。残しておくべきもの:

- master template の `{{#backgroundLore}}` ブロック。これがないと、ロアブックは使われません(*Before User Prompt* のエントリーだけは、それでもモデルに届きます)。
- master template の `{{#summaries}}` ブロック。これがないと、要約が失われます。
- user prompt の `{{instructions}}`。これがないと、モデルは何が起こるべきかを見られません。
- summary prompt の `{{text}}`。これがないと、要約するものがありません。

}%}
