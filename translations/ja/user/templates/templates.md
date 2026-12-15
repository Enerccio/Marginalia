---
label: Prompt templates
order: 100
---

# Prompt templates

テンプレートは [Handlebars](https://handlebarsjs.com/guide/) の構文を使い、SillyTavern の[マクロ](macros.md)で拡張されています。このページでは、各テンプレートで使える変数と、構文のうち Handlebars の部分を説明します。

{%{

<a id="variables"></a>

## 変数

二重の波かっこで囲んだ変数は、その値に置き換えられます。`{{instructions}}`は、そのパートのために書いた指示になります。値が空の場合は、何も出力されません。

<a id="variables-of-each-template"></a>

### 各テンプレートの変数

| テンプレート | 変数 |
|---|---|
| **マスターテンプレート** | `{{backgroundLore}}` 有効になったロアブックのエントリ（*ロアブロック内*）、`{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}`、`{{summaries}}` ブランチのすべての要約、`{{annotations}}` モデルに渡すようにマークした[ノート](../books/annotations.md#giving-a-note-to-the-model)（プロンプト内のパート用） |
| **User Prompt** | `{{sceneSetting}}`、`{{povCharacter}}`、`{{presentCharacters}}`、`{{instructions}}` - ターンの指示 |
| **Summary Prompt** | `{{text}}` 要約するパート、`{{backgroundLore}}` 要約するパートが書かれたときに有効だったロア |
| **Meta Summary Prompt** | `{{summaryBlocks}}` まとめる要約（古いものから）、`{{backgroundLore}}` メタ要約のパートが書かれたときに有効だったロア |
| **Lorebook entry** | `{{sceneSetting}}`、`{{povCharacter}}`、`{{presentCharacters}}`、`{{instructions}}`、`{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}` |

<a id="variables-available-everywhere"></a>

### どこでも使える変数

どのテンプレートでも、それぞれ固有の変数のほかに、次の変数を使えます。

| 変数 | |
|---|---|
| `{{povCharacter}}`、`{{sceneSetting}}`、`{{presentCharacters}}`、`{{instructions}}` | 書かれているパートのターンの指示（要約の場合は、要約されるパートのもの）。 |
| `{{narrativePov}}`、`{{narrativeTense}}`、`{{style}}` | ブックのナラティブ設定。 |
| `{{manuscriptName}}`、`{{manuscriptDescription}}` | ブックの名前と説明。 |
| `{{temporary-npcs}}` | [Temporary NPCs](../extensions/temporary-npcs.md) 拡張機能がインストールされている場合の、ブックでチェックされた NPC。ほかの拡張機能も変数を追加できます。ヒントに一覧が表示されます。 |

どのテンプレートフィールドのヒントポップオーバー（ⓘ）にも、これらの一覧が表示されます。

<a id="typos"></a>

### タイプミス

存在しない変数は、単語 **`Error`** として出力されます。`{{instruction}}`（*s* が抜けています）と書くと、プロンプトに *Error* が入ります。テンプレートフィールド（ブックの*プロンプト*、*設定*、ロアブックのエントリ）では、そのような名前がフィールドの下に *Unknown names (sent to the model as "Error")* として一覧表示されます。これは警告にすぎず、テンプレートは保存されます。表示された名前を修正してください。変数とセクションは、出力されない`{{#if}}`ブランチの中も含め、すべての場所でチェックされます。条件としてだけ使われている名前は、*Error* を出力しないので報告されません。`{{#if name}}`では未知の名前は偽になり、SillyTavern の`{{if name}}`ではプレーンテキストとして扱われ、真になります。

<a id="sections"></a>

## セクション

セクションは、変数に値があるときだけ内容を出力します。内側では、`{{.}}`がその値です。

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

*場面設定*が空のときは、その行全体が消えます。既定のテンプレートはどこでもこれを使っているので、プロンプトに空の見出しが残りません。

**反転セクション**は、変数が空のときだけ内容を出力します。

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

<a id="conditions"></a>

## 条件

`{{#if}}`と、省略可能な`{{else}}`です。

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}`は`{{#if x}}`の反対です。SillyTavern の形式`{{if x}}...{{/if}}`も使え、より多くのオプション（否定、変数、比較）があります。[Conditionals](macros.md#conditionals)を参照してください。

引数のないマクロは、セクションや条件の中で変数のように使えます。

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## コメントとエスケープ

| 構文 | 結果 |
|---|---|
| `{{!-- a comment --}}`、`{{! short comment }}` | 出力から取り除かれます。テンプレートのメモに使います。 |
| `\{{instructions}}` | 値ではなく、`{{instructions}}`をそのまま出力します。 |
| `{{{instructions}}}` | `{{instructions}}`と同じです。Marginalia では HTML エスケープは一切行われないため、`<`、`&`、引用符はそのまま出力されます。 |

SillyTavern のコメント`{{// ...}}`とエスケープ`\{\{...\}\}`も使えます。[Utility](macros.md#utility)を参照してください。

<a id="order-of-evaluation"></a>

## 評価の順序

生成される1つのパートについて、テンプレートは次の順序で処理されます。

1. **ユーザープロンプト**
2. 有効になった**ロアブックのエントリ**（その順序で）
3. **マスターテンプレート**

これらはすべて、1組の[変数](macros.md#variables)を共有します。ユーザープロンプトで`{{setvar}}`によって設定した値は、ロアブックのエントリとマスターテンプレートで読み取れます。ロアブックのエントリで設定した値は、後続のエントリとマスターテンプレートからは見えますが、すでに処理済みのユーザープロンプトからは見えません。

ロアブックのフィルターには、処理後のユーザープロンプトが見えるので、ユーザープロンプト内のマクロがエントリを有効にするテキストを生み出すこともあります。

<a id="what-is-kept-between-parts"></a>

## パート間で保持されるもの

| | |
|---|---|
| **ローカル変数**（`{{setvar}}`、`{{.name}}`） | 生成されたパートとともに保存されます。次のパートは、有効なブランチの最後のパートの値から始まるので、ブランチごとに独自の値を持ちます。*再生成*は、その前のパートの値からやり直します。 |
| **グローバル変数**（`{{setglobalvar}}`、`{{$name}}`） | ブックとともに保存され、すべてのブランチで共有されます。*再生成*やパートの削除では元に戻りません。 |
| **要約** | 変数を読み取れますが、その変更は破棄されます。 |

`{{pick}}`は、同じブックなら毎回同じ結果になり、`{{random}}`は毎回新しい結果になります。

<a id="writing-your-own-templates"></a>

## 独自のテンプレートを書く

既定のテンプレートから始めましょう。ヒントポップオーバーを開いて**既定のテンプレートを挿入**をクリックし、それを変更します。残しておくべきものは次のとおりです。

- マスターテンプレートの`{{#backgroundLore}}`ブロック - これがないと、ロアブックが使われません（*ユーザープロンプトの前*のエントリだけは、それでもモデルに届きます）。
- マスターテンプレートの`{{#summaries}}`ブロック - これがないと、要約が失われます。
- ユーザープロンプトの`{{instructions}}` - これがないと、モデルは何が起こるべきかを見られません。
- Summary Prompt の`{{text}}` - これがないと、要約するものがありません。

}%}
