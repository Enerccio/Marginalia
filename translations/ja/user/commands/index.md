---
label: コマンド
order: 945
icon: terminal
---

# コマンド

コマンドは、メニューをたどる代わりに文字を入力して実行する小さな操作です。たとえば、ストーリーやロアブックの中を調べる、検索して置換する、バックアップを取る、といったことができます。[拡張機能](../extensions/index.md)も独自のコマンドを追加します。ロアエントリーを生成したり、名前を考え出したりするコマンドがその例です。[エージェント](../agents.md)が使うのも同じコマンドです。そのため、1つのコマンドは明確に1つのことだけを行い、何をするのかがわかるようになっています。入力しながら内容を読み取れます。

**コマンドライン**は、[ストーリーエディター](../books/story-editor.md)のストーリーの下にある、メニューの隣のフィールドです。

<a id="running-a-command"></a>

## コマンドを実行する

1. コマンドラインをクリックして `/` を入力します。一覧にすべてのコマンドが、名前と短い説明つきで表示されます。さらに入力すると一覧が絞り込まれます。絞り込みでは、コマンドの名前、タイトル、説明が対象になります。
2. マウス、または矢印キーと **Enter** でコマンドを選びます。何も必要としないコマンドはすぐに実行されます。引数を取るコマンドでは、`/name ` がフィールドに書き込まれるので、続けて引数を入力します。
![スラッシュを入力すると開くコマンドの一覧](../../images/command-list.png)

3. 引数を入力して **Enter** を押すか、フィールドの隣の再生ボタンをクリックすると、実行されます。コマンドが始まった時点でフィールドは空になります。コマンドではないテキストは残るので、修正できます。

`/` で始まらないテキストはコマンドではなく、何も実行されません。フィールドの外をクリックしたり **Esc** を押したりしても何も実行されないので、うっかりコマンドを始めてしまうことはありません。

<a id="the-help"></a>

## ヘルプ

入力している間、フィールドの上に小さなウィンドウが開きます。ストーリーの一部に重なりますが、何も動かすことはなく、フィールドから離れるかコマンドを実行すると閉じます。次の内容が表示されます。

- コマンドが何をするか
- ここまでに入力した内容に合うコマンドの形（[形式](#forms-of-a-command)を参照）。今入力している引数が強調表示され、その説明も表示されます
- コマンドが何を返すか
- コマンドが取る数より多くの引数を入力した場合や、その名前のコマンドがない場合のヒント

![/search-replace-lore-entries の2番目の引数を入力しているときのヘルプ](../../images/command-help.png)

名前を入力している途中は、コマンドの一覧がヘルプの役目を果たします。

<a id="arguments"></a>

## 引数

引数はスペースで区切ります。連続したスペースは1つとして扱われます。引数の*中に*スペースを入れるには、3つの方法があります。

| 入力 | コマンドが受け取るもの | 理由 |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | 1つの引数 `two words`       | `\ `（バックスラッシュとスペース）はスペースを表します |
| `/search-parts "two words"`  | 1つの引数 `two words`       | 二重引用符で囲むと、中身がひとまとまりになります |
| `/search-parts say\ "hi"`    | 1つの引数 `say hi`          | 引用符は引数の途中から始めることもできます |

そのほかの特殊文字は次のとおりです。

| 入力 | 得られるもの |
|-------------------------------|----------------------------|
| `\\`                          | バックスラッシュ                |
| `\"`                          | 二重引用符。前後を引用符で囲んでも囲まなくてもかまいません：`"say \"hi\""` は `say "hi"` になります |
| `""`                          | 空の引数                  |

上記以外の文字の前にあるバックスラッシュはそのまま残るため、`C:\books\story` は変更されずに渡されます。引用符を開いたまま閉じないと、行末までのすべてがその引数に含まれます。

引数はテキストです。数値、はい／いいえ、いくつかの選択肢のいずれかを必要とするコマンドは、テキストを自分で変換します。テキストが合わない場合、コマンドは実行されず、通知でその旨が知らされます。

<a id="forms-of-a-command"></a>

## コマンドの形式

1つのコマンドが、異なる引数を取ることがあります。引数なしの `/list-parts` と、引数を1つ取る `/list-parts 2` は、同じコマンドの2つの**形式**です。Marginalia は、入力された引数の数と見た目から形式を選びます。合う形式がない場合は、そのコマンドはこれらの引数を取らないという通知が表示され、ヘルプにそのコマンドが持つ形式が表示されます。

<a id="the-result"></a>

## 結果

コマンドが何かを返すと、コマンドラインの上のウィンドウに表示されます。閉じるには、×印をクリックするか、**Esc** を押します。そのまま作業を続けてもかまいません。新しく何かを入力したり別のコマンドを実行したりすると、自然に消えます。何も返さないコマンドでは、ウィンドウは表示されません。

![コマンドラインの上に表示された /take-backup の結果](../../images/command-result.png)

コマンドが失敗した場合や、そのようなコマンドがない場合は、理由を記した通知が表示されます。

<a id="commands-that-take-time"></a>

## 時間のかかるコマンド

ほとんどのコマンドはすぐに応答します。時間のかかるコマンドでは、動くバーと **停止** ボタンのあるウィンドウが表示されます。ウィンドウは画面の端に置かれ、ページはそのまま使えます。ウィンドウの ⌄ を押すと、[実行パネル](../books/story-editor.md#the-panel-of-the-runs)に折りたたまれます。そこには、すべてのページにわたって、モデルが書いている内容とともにコマンドが一覧表示されます。バーの下には、コマンドが今していることと、小さな文字でそのステップの詳細が表示されることがあります。**停止** はコマンドを取り消します。すぐに戻るはずです。`/generate-annotation` のように、モデルに要約やノートを書かせるコマンドは、この種類に当たります。

ストーリーのコマンドバーに入力した `/next`、`/swipe`、`/regenerate` には、このようなウィンドウはありません。丸いボタンを押したときと同じように新しい部分がストーリーに流れ込み、丸いボタンで止められ、ストーリーは通常の生成のときと同じようにしか固定されません（ロア、ほかの部分、サイドタブでの作業は続けられます）。コマンドの結果は、その部分が完成するとバーの上に表示されます。それまでの間、バーはこれらのコマンドをもう1つ実行することを受け付けません（テキストは残るので、あとで実行できます）。ほかのコマンドは使えます。

![実行中のコマンドのウィンドウ](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## データを変更するコマンド

すべてのコマンドは、すでにあるデータに対して何をするかを示します。コマンドバーは、それを一覧とヘルプの中のコマンドの隣に小さなラベルとして表示します。

- **破壊的**（赤）- 本を書き換える検索・置換コマンドのように、すでにあるデータを変更または削除するコマンドです。ラベルにポインターを合わせると説明が表示されます。
- **非破壊的**（緑）- データを読み取るだけ、または新しいデータを追加するだけのコマンドです。たとえば `/take-backup` は、バックアップを追加するだけで、ほかには何も変更しません。

ラベルはあなたへの情報であり、コマンドを実行するときに止めるものではありません。[エージェント](../agents.md)はこれに従います。そのエージェントの設定に応じて、破壊的なコマンドは与えられないか、先にあなたに確認を求めるか、そのまま実行されます。それ自体で確認を求めるコマンドについては、次に説明します。

<a id="commands-that-ask-first"></a>

## 先に確認するコマンド

大きな変更を行うコマンドは、実行する前に確認を求めることがあります。検索・置換コマンドにはプレビューがないため、検索のあとで、いくつの項目の中でいくつの一致が見つかったか、何を何に置き換えるのかを表示し、**はい** を選んだときにだけ本が変更されます。**いいえ** を選ぶと、すべてそのままになります。質問は、答えるまで表示されたままです。

![/search-replace-parts の確認](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Marginalia に付属するコマンド

| コマンド                              | 内容                                                                       |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | 開いているブックのストーリー内で検索と置換を行います。ストーリータブの**検索と置換**ウィンドウと同じ働きです。オプションは `true`/`false` の順で、省略したオプションにはそのウィンドウの既定値が使われます([正規表現](../regular-expressions.md)なし、大文字と小文字を区別する、要約を含む、すべてのブランチは対象外、再検証する)。いずれかを指定するときは、それより前のオプションもすべて指定してください。`maxHits` は、それを超える数の一致が見つかった場合の置換を拒否します。`dryRun` `true` を付けると何も変更されず、一致の件数と数件の例が返されます。エージェントが置換の前に確認するときは、この方法を使います。プレビューはありません。検索のあとで、見つかった件数を置換するかどうかを尋ねられ、**はい**を選んだときだけブックが変更されます。置換は途中で止められません。 |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | 開いているブックのロアブックの項目(名前、テキスト、コメント)に対して、同じことを行います。 |
| `/take-backup`                       | 開いているブックのバックアップを作成します。バックアップはブックの**バックアップ**タブに表示されます。ブックが開いていない場合は、ブックが開いていないと答えます。 |
| `/get-book-info` | 開いているブックの名前、設定、モデル、合計(パート数、単語数、トークン数)、タグを返します。 |
| `/list-parts [branch] [offset] [limit]` | ブランチのパートについて、ハンドル、位置、サイズ、スワイプ、要約の状態、短いプレビューを返します。 |
| `/get-part <part> [branch] [offset] [length] [field]` | パートのテキストを分割して返します(または `instructions`、`scene`、`pov`、`present`、`reasoning` のいずれか)。あわせて、そのパートが何から作られたかも返します。 |
| `/list-swipes <part> [branch]` | パートの別案(スワイプ)と、それぞれを表示しているブランチの番号を返します。 |
| `/list-branches [offset] [limit]` | ブックのブランチを番号付きで返し、各ブランチがほかのブランチとどこで分かれているかを示します。 |
| `/get-part-metrics <part> [branch]` | パートのトークン数、所要時間、モデル、プロトコルを返します。 |
| `/show-prompt <part> [branch] [offset] [length]` | 生成されたパートが作られたときのプロンプトを、保存されたとおりに返します。 |
| `/search-parts <query> [limit]` | すべてのブランチのパートを対象に全文検索を行い、スニペットを返します。 |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | 名前や単語がどのくらいの頻度で、どこに出現するかを返します(既定値:正規表現なし、大文字と小文字を区別しない、パートのみ、アクティブなブランチ)。 |
| `/compare-parts <a> <b> [branchA] [branchB]` | 2つのパートの間で異なる文を返します。`0` を `b` として使うと、パート `a` をモデルが最初に生成したテキストと比較します。 |
| `/count-tokens <text>`、`/count-tokens <part> <branch>` | テキストのトークン数(ブックのモデルのトークナイザーによる)、単語数、文字数を返します。テキストとしてハンドルを指定した場合は、そのパートについて返します。 |
| `/list-summaries [branch]` | ブランチの要約と、それがカバーするパート、そして要約がまだ有効かどうかを返します。 |
| `/get-summary <part> [branch]` | パートの要約を返します。 |
| `/check-summaries [branch]` | 古くなった要約と、その原因となった編集済みのパートを返します。 |
| `/get-template-variables <scope> [part] [branch]` | ブック(`global`)またはパート(`part`)のテンプレート変数を返します。 |
| `/list-lorebooks` | 開いているブックのロアブック(ルートとそのサブブック)を、番号、項目数、タグ、サブブックとともに返します。 |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | ロアブックの項目を、設定とプレビューとともに返します。フィルターは、名前またはタグにその文字列を含む項目だけを残します。 |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | 1つの項目について、設定、キー、有効化の条件(再帰、コンテキスト、パートの範囲、条件)、タグ、コメント、コンテンツレーティング、セクション(名前、レーティング、長さ)、そしてテキストを分割して返します。 |
| `/search-lore <query> [regex] [limit]` | ブックのすべてのロアブックから、名前、テキスト、コメントにクエリを含む項目を、スニペットとともに返します。 |
| `/preview-lore-activation <text> [limit]`、`/preview-lore-activation <part> <branch> <limit>` | あるテキスト、またはパートを作ったときと同様のターンについて、生成時にどの項目が使われるか、そしてその理由を返します(フィルターなし、フィルターが見つかった場合 - テキスト内、またはロアブックに[スキャン深度](../lorebooks/entries.md#entries-brought-in-by-other-entries)があるときは別の項目の内容内 - あるいはオフになっている、ブックのタグで決まる、フィルターがテキストにない、といった理由で使われない場合)。ロアのテキストとそのトークン数も返します。テキストにはパートのハンドルを指定できます。 |
| `/list-annotations [status [part [offset [limit]]]]` | ブックまたはパートの[注釈](../books/annotations.md)を返します。`status` が `resolved`、`dismissed`、`orphaned`、`all` のいずれかでない限り、未解決のものが対象です。 |
| `/get-annotation <annotation>` | 1つの注釈を、その箇所の前後のテキストとともに全文で返します。 |
| `/get-book-statistics [range] [side]` | 開いているブックに対して日ごとに行われた作業(トークン、単語、パート、編集、時間、サイズ)を返します。[執筆統計](../books/statistics.md#commands)も参照してください。 |
| `/get-statistics [range] [by] [side]` | すべてのブックについて、日別またはブック別に同じ内容を返します。開いているブックは必要ありません。 |

<a id="reading-the-story"></a>

### ストーリーを読む

ブックを読み取る上記のコマンド(`/get-book-info` から `/get-template-variables`)は何も変更しません。回答は JSON テキストで返されるので、
エージェントも使えます。回答の各行には **`handle`** が付いています。これはパート(またはロアブック、項目)の識別子で、
パートが追加、移動、削除されても変わりません。パートはハンドルで指定するか、ブランチ上の**位置**で指定します。ストーリーの最初の
パートは `1` です。ブランチは、そのパートのいずれかのハンドルで指定するか、`/list-branches` からの**番号**で指定します(番号はブランチの末端が作られた順につくので、
ブランチを追加または削除すると変わります)。位置と番号は入力しやすく、
エージェントにはハンドルを使わせるのが適切です。ストーリーを変更するコマンドはハンドルしか受け付けません。ブランチを指定しない場合、コマンドは
アクティブなブランチに対して働きます。一覧は `offset` と `limit` でページ分けされ、長いテキストは分割され(`offset`、`length`)、回答には
全体の長さが示されます。ほかのコマンドと同様に、オプションは位置で指定します。いずれかを指定するときは、それより前のオプションもすべて指定してください。

ロアブックを読み取るコマンド(`/list-lorebooks` から `/preview-lore-activation`)も同じように働き、開いているブックのロアブック、
つまりルートのロアブックとそのサブブックだけが対象です。ロアブックは**ハンドル**か、`/list-lorebooks` からの**番号**で指定します(ルートは `1`)。項目は**ハンドル**か、
ロアブック内の**項目番号**(ロアブックでの並び順。最初の項目は `1`)で指定します。項目やサブブックが追加または削除されると、番号は変わります。
ロアブックを指定しない場合は、ルートのロアブックが使われます。
<a id="changing-the-story-and-the-lore"></a>

### ストーリーとロアの変更

これらのコマンドは、開いている本(またはエージェントの作業コピー。エージェントの変更はそこに入ります)を変更します。パート、ロアブック、エントリーは、位置や番号ではなく、必ず**ハンドル**で指定します。位置や番号は、何かを追加・削除すると動いてしまうため、読み取った時点で正しかった位置が、書き込む時には別のパートになっていることがあるからです。オプションは、これまでどおり位置で指定します。テキストやデータを削除するコマンドは `DESTRUCTIVE` で、確認を求められます(エージェントの場合は、代わりに破壊モードが適用されます)。追加と変更では確認されません。ストーリーを編集すると、要約が古くなることがあります(要約は、それが説明しているストーリーのハッシュを持っています)。その場合は、該当する要約が回答に一覧で表示され、対処方法も示されます。要約がまだ正しければ `/revalidate-summaries`、そうでなければ `/regenerate-summary` を使います。

| コマンド | 内容 |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | パートのテキスト中の `old` を `new` に置き換えます。`old` はちょうど1か所だけ見つかる必要があり、そうでない場合は何も変更されず、エラーで見つかった回数が示されます。`field` を指定すると、代わりにそのターンの `instructions`、`scene`、`pov`、`present` の文字を編集します。 |
| `/replace-part-text <part> <text> [field]` | パートのテキスト全体を置き換えます。先に確認があります。 |
| `/append-to-part <part> <text> [separator]` | パートの末尾にテキストを追加します。`separator` で別の指定をしない限り、空行を挟んで追加されます。 |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | パートの作成元を変更します。そのパートを新たに生成するとき、この内容が再利用されます。空のテキストを指定するとそのフィールドが消去され、指定しなかったフィールドはそのまま残ります。 |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | アクティブなブランチの最後のパートの後ろ、または `parent` の後ろ(新しいブランチ)に、新しいパートを書き込みます。そのパートがアクティブなブランチの末尾になります。 |
| `/insert-part <text> <part> [before]` | `part` の直後(`before` が `true` の場合は直前)に、新しいパートをストーリーへ挿入します。その場所以降に続いていたもの(すべてのブランチを含む)は、新しいパートの後ろに続くことになります。何も削除されず、作り直されることもないため、ほかのパートは要約とデータを保ったまま、1つ後ろにずれます。その場所を対象としていた要約は古くなります(どの要約かは回答に示されます)。ブランチの末尾に挿入する場合は `/create-part` と同じです。 |
| `/branch-part <part>` | パート(とその要約)を隣にコピーします。ブランチを始める新しいスワイプとなり、そのコピーがアクティブな末尾になります。 |
| `/delete-part <part>` | パートとその要約を削除します。後に続いていたパートは残ります。先に確認があります。 |
| `/switch-branch <part>` | 指定したパートを通るブランチをアクティブにします。 |
| `/set-summary <part> <text>` | パートの要約のテキストを置き換えます。 |
| `/remove-summary <part> [unwind]` | パートの要約を削除します(`unwind` を指定すると、メタ要約に置き換えられていたものが元に戻ります)。先に確認があります。 |
| `/revalidate-summaries [part]` | 古くなった要約が、いまもストーリーを正しく説明していると宣言します(アクティブなブランチ全体、またはそのパートのみが対象)。確認したうえで使ってください。 |
| `/regenerate-summary <part>` | モデルに、パートの要約を作り直させます。時間がかかり、トークンを消費します。 |
| `/create-meta-summary <from> <to>` | モデルに、`from`(最新)から `to` までのパートの要約を1つにまとめさせます。時間がかかり、トークンを消費します。 |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | **New turn** ボタンと同様に、モデルに次のパートを書かせます。時間がかかり、トークンを消費します。1冊の本で同時に実行できる生成は1つで、ほかは待機します。`profile` には、エージェントのモデルプロファイルのいずれかを指定します。 |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | モデルに、ブランチの最後のパートの別バージョンを書かせます。省略した項目は、そのパートから引き継がれます。 |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | モデルに、ブランチの最後のパートを書き直させ、そのテキストを置き換えます。先に確認があります。 |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | モデルに、あなたの指示に基づいて任意のパートを書き直させ([パートの書き直し](../books/story-editor.md#redrafting-a-part)を参照)、そのテキストを置き換えます。`prompt` は本のものの代わりに使う書き直しプロンプト、`profile` はエージェントのモデルプロファイル、`apply` `false` はテキストを返すだけです。`DESTRUCTIVE`。先に確認があります。時間がかかり、トークンを消費します。 |
| `/impersonate [instructions] [outline] [prompt]` | モデルに、次のターンの指示をあなたの代わりに下書きさせ([指示の下書き](../books/story-editor.md#drafting-the-instructions)を参照)、そのテキストを返します。何も変更されません。`instructions` はそのパートで扱う内容(空にすると、ストーリーの流れのまま続けます)、`outline` はモデルに渡すストーリーの構想、`prompt` は本のものの代わりに使うなりきりプロンプトです。コマンドバーでのあなた専用で、[エージェント](../agents.md)には提供されません。時間がかかり、トークンを消費します。 |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | 本の説明的な設定を変更します。指定した値のみが変わります。 |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | 本のプロンプトテンプレートを置き換えます。それぞれ事前に検証されます。`DESTRUCTIVE`: 不適切なテンプレートは、以降のすべての生成を損ないます。 |
| `/set-book-tags [add] [remove]` | 本のタグを追加・削除します(カンマ区切り)。 |
| `/set-book-history-limit [maxVersions]` | 本の[履歴](../books/version-history.md#how-many-versions-are-kept)が、パートごとに何バージョンまで保持するかを設定します(`0` を指定すると、以降は何も保持しません)。数を指定しない場合、本としては上限を設けません。フォルダー、ユーザー、管理者の上限は引き続き適用されます。バージョンは削除されません。 |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | ロアブックにエントリーを追加します(指定がなければルート。ロアブックのない本には、本と同じ名前のロアブックが作られます)。`keys` はカンマ区切りのキーワードのリスト、`filteringMode` は `KEYWORDS_OR`(デフォルト)、`KEYWORDS_AND`、`TEXT`、`REGEX` のいずれかです。テンプレートや正規表現に問題があっても保存され、その旨が報告されます。 |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | 指定したフィールドを変更します。 |
| `/delete-lore-entry <entry>` | エントリーを削除します。先に確認があります。 |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | エントリーの[セクション](../lorebooks/entries.md#sections)のテキスト(と評価)を設定します。その名前のセクションがなければ新しく作られます(`position` の位置に、1から数えて挿入。指定しない場合は末尾)。 |
| `/rename-lore-section <entry> <section> <name>` | セクションの名前を変更します。 |
| `/delete-lore-section <entry> <section>` | セクションを削除します。先に確認があります。 |
| `/move-lore-entry <entry> <lorebook>` | エントリーを、本の別のロアブックへ移動します。 |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | エントリーのタグとネガティブタグを変更します(カンマ区切り)。 |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | エントリーが使われる条件を変更します。`preventRecursion`、`recursionOnly`、`activationSummaries`(`true` / `false`)、`activationParts` を伴う `activationContext`(`INSTRUCTIONS` または `INCLUDE_PARTS`)、パートの範囲 `fromMessage` / `toMessage`(0で上限・下限を解除)、そして `condition` テンプレート(空のテキストで解除)です。空のテキストで指定した値は、そのまま変更されません(`condition` を除く)。 |
| `/set-lore-short-version <entry> <text> [onMatch]` | エントリーの[短縮版](../lorebooks/entries.md#short-versions)を設定します。空のテキストを指定すると無効になります。`onMatch`: フィルターに一致したときに送られる内容、`FULL` または `SHORT`。 |
| `/create-lorebook <name> [parent]` | `parent`(指定がなければルート。ロアブックのない本では、先にロアブックが作られます)のサブブックとなるロアブックを作ります。 |
| `/set-lorebook <lorebook> [name] [enabled]` | ロアブックの名前を変更する、またはオンとオフを切り替えます。 |
| `/add-subbook <lorebook> <subbook>`、`/remove-subbook <lorebook> <subbook>` | ロアブックに含まれるロアブックを変更します。ロアブックが自分自身を含むことはできません。[エージェント](../agents.md)の場合、`/add-subbook` は、以前に削除した、または親から外したロアブックを、そのエントリーとともに元に戻すこともできます(そのロアブックが持っていたハンドルで指定します)。 |
| `/delete-lorebook <lorebook>` | ロアブックをそのエントリーとともに削除します(ルートは削除できません)。先に確認があります。 |
| `/copy-lore-entry <entry> [lorebook] [name]` | エントリーを、そのフィールド、タグ、拡張機能のデータとともにコピーします。コピー先は `lorebook`(指定がなければエントリーのあるロアブック)、名前は `name`(指定がなければ同じ名前)です。 |
| `/merge-lore-entries <entry> <from> [payload]` | エントリー `from` を `entry` にマージし、`from` を削除します。`entry` は名前と設定を保ち、両方のキーとタグを引き継ぎます。テキストは `payload` になります(指定がなければ、2つのテキストを続けたもの)。セクションは名前ごとにマージされます。`from` にあって `entry` にないセクションは追加され、両方にあるセクションのテキストは連結されます(*Unnamed* セクションの場合は `payload`)。先に確認があります。 |
| `/copy-lorebook <lorebook> [name] [parent]` | `lorebook` のすべてのエントリーのコピーを持つ新しいロアブックを、`parent`(指定がなければルート)のサブブックとして作ります。元のロアブックのサブブックは、コピーのサブブックとなり、コピーはされません。 |
| `/merge-lorebooks <lorebook> <from>` | `from` のすべてのエントリーとサブブックを `lorebook` に移し、`from` を削除します(ルートは削除できません)。エントリーはそのまま残るため、重複したものは `/merge-lore-entries` でマージしてください。先に確認があります。 |
<a id="annotations"></a>

### 注釈

[注釈](../books/annotations.md)を読み取るコマンド(`/list-annotations`、`/get-annotation`)は、ほかの読み取り用コマンドと同じようにJSONで答えます。
注釈は**ハンドル**で指定します。何かを変更するコマンドでは、パートもそのハンドルで指定します。これらのコマンドが変更するのはメモだけで、
物語そのものは変更しないため、確認を求められるのは削除だけです。エージェントはこれらすべてを使えます。エージェントが付けたメモは、[結果をレビュー](../books/annotations.md#annotations-and-agents)するときにあなたの書籍へ反映されます。

| コマンド | 内容 |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | パートにメモを追加します。`quote` は、パートからコピーした該当箇所の文章です。メモはその箇所に付き、テキストを編集しても箇所に追従します。引用を指定しない場合や、引用がテキストに見つからない場合は、メモはパート全体に対するものになります(その旨が応答に示されます)。 |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | メモの内容、種類、またはモデルにメモを渡すかどうかを変更します。テキストまたは種類を空にした場合は、そのまま変わりません。 |
| `/resolve-annotation <annotation> [status]` | ステータスを設定します。`resolved`(デフォルト)、`dismissed`、`open`のいずれかです。 |
| `/reattach-annotation <annotation> [quote]` | 引用がパート内で見つかった箇所へメモを移動します。引用がない場合、メモはパート全体に対するものになります。 |
| `/delete-annotation <annotation>` | メモを削除します(ゴミ箱から復元できます)。事前に確認を求められます。 |
| `/scan-phrases [from to]` | アクティブなブランチのパートを、書籍の[フレーズ監視リスト](../books/annotations.md)に照らして調べ、新たに見つかった箇所ごとにメモを追加します(モデルは使いません)。引数なしではブランチ全体が対象で、パートを2つ指定すると、一方からもう一方までのパートが対象になります。作成したメモの数を応答します。 |
| `/generate-annotation <part> [profile]` | [AIで注釈を付ける](../books/annotations.md#letting-a-model-annotate)と同じように、モデルにパートをレビューさせ、見つかったものをすべてメモとして追加します(ソースは *AI*。引用がテキストにない場合は、パート全体に対するメモになります)。確認は求められません。変更されるのはメモだけで、解決済みにしたり、編集したり、削除したりできます。レビューには書籍のモデルを使います。*エージェントのモデルで書籍を書く* がオンのときは、エージェント自身のモデルを使います(Lore Generator のコマンドと同様です)。`profile` はエージェントのモデルプロファイルです。単独で実行され、時間がかかり、トークンを消費します。 |

<a id="the-planner"></a>

### プランナー

書籍の[プランナー](../books/story-editor.md#the-planner-tab)用のコマンドです。シーンはリスト内の**番号**(1から。`/get-planned-scenes`で確認できます)で指定します。シーンを移動または削除すると番号が変わるため、変更したあとはリストを読み直してください。これらのコマンドが変更するのはプランナーだけで、物語そのものは変更しません。シーンの追加、移動、完了のマークは確認されません。シーンのテキストの変更と削除は破壊的な操作です(他の破壊的なコマンドと同様に、[エージェント](../agents.md)は確認を求められます)。

| コマンド | 内容 |
|---------|--------------|
| `/get-planned-scenes` | シーンを、番号、タイトル、シーンの設定、視点人物、登場人物、指示、完了したかどうかとともに表示します。 |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | リストの末尾にシーンを追加します。 |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | タイトルと、指定した詳細を変更します。省略したものはそのまま残り、空のテキストを指定するとクリアされます。 |
| `/set-planned-scene-done <scene> [done]` | シーンを執筆済み(`done`はデフォルトで`true`)または未執筆としてマークします。 |
| `/move-planned-scene <scene> <to>` | シーンを`to`の位置へ移動します(1が先頭で、大きすぎる場合は末尾になります)。 |
| `/delete-planned-scene <scene>` | シーンを削除します。 |

モデルに執筆やレビューをさせるコマンドは時間がかかります。`/generate-annotation`と2つの要約では**停止**ウィンドウが表示され、
`/next`、`/swipe`、`/regenerate`は物語にストリーミングで書き込まれます([時間のかかるコマンド](#commands-that-take-time)を参照)。

<a id="commands-that-come-with-extensions"></a>

## 拡張機能に付属するコマンド

これらは、拡張機能が読み込まれている間だけ一覧に表示されます。それぞれの説明は、各拡張機能のドキュメントにあります。

| コマンド | 拡張機能 | 内容 |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | 保存済みの生成プロンプト、またはそのうち1つのテキストです。 |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | ロアブックのロアを使ってロアエントリのテキストを生成し、圧縮して(`compact`が`false`の場合を除く)返します。何も保存しません。 |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | 生成されたテキストを、密度の高いロアエントリのテキストに圧縮して返します。何も保存しません。 |
| `/list-name-categories [<filter>]`、`/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | 架空の名前のカテゴリと、そのうち1つの名前です。 |
| `/list-real-name-lists`、`/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | 実在の名前のリストと、そのうち1つから選んだ名前です。 |
| `/list-place-types`、`/search-places <query> [...]`、`/places-near <place> <radius_km> [...]`、`/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | 実在の場所の種類、名前・種類・国による検索、ある地点の周辺にある場所、そして2つの場所の距離です。 |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | アウトラインのアークとチャプターです。 |
| `/add-arc`、`/update-arc`、`/move-arc`、`/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | アークの追加、変更、移動、削除です(`<arc>`はその番号)。 |
| `/add-outline-chapter`、`/update-outline-chapter`、`/move-outline-chapter`、`/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | アークのチャプターに対する同様のコマンドです。 |
| `/generate-arc`、`/generate-outline-chapters <arc>`、`/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Arcs タブのジェネレーターです。結果を返し、`save`を指定した場合にだけアウトラインに追加します。 |
| `/list-characters`、`/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | 書籍の登場人物と、メモや関係を含む1人の人物です。 |
| `/create-character`、`/update-character`、`/delete-character` | [Character Tracker](../extensions/character-tracker.md) | 登場人物の追加、変更、削除です。 |
| `/list-character-relations`、`/add-character-relation`、`/update-character-relation`、`/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | 登場人物どうしの関係です。 |
| `/list-notes`、`/get-note <note>`、`/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | 書籍のノートのページ(アシスタントから隠されているものを除く)、テキストとリンクを含む1ページ、そして検索です。 |
| `/create-note`、`/append-to-note`、`/update-note`、`/edit-note`、`/delete-note`、`/note-text <note>` | [Story Notes](../extensions/story-notes.md) | ページの追加、追記、変更、編集、削除です。`note-text`は{%{`{{command::note-text::Title}}`}%}マクロ用に作られています。 |

Lore Generator、Name generator、Name provider、Place provider のコマンドは読み取り専用です。生成を行うコマンドはテキストを返すだけで、
それをエントリに入れるのはあなた、または呼び出したエージェントに任されます。Arc Outline と
Character Tracker のコマンドは、開いている書籍のアウトラインや登場人物を変更します。破壊的なのは、それぞれの`delete`コマンドだけです。Story Notes も
開いている書籍のページを変更します。こちらでは、既存のテキストを置き換えるため、`update-note`と`edit-note`も破壊的です。

<a id="limits"></a>

## 制限

- コマンドラインは、デスクトップレイアウトのストーリータブにあります。[スマートフォン表示](../phone.md)にはまだありません。
- コマンドはあなたとして、あなたのセッションで実行され、開いている書籍に対して動作します。
