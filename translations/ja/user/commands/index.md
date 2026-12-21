---
label: コマンド
order: 945
icon: terminal
---

# コマンド

コマンドは、メニューをたどってクリックする代わりに、文字を入力して実行する小さな操作です。物語やロアブックの中を調べる、検索して置換する、バックアップを取る、といったことができます。[拡張機能](../extensions/index.md)は独自のコマンドを追加します。たとえば、ロアのエントリーを生成したり、名前を考えたりするコマンドです。[エージェント](../agents.md)が作業に使うのも同じコマンドです。そのため、1つのコマンドは1つのことを明確に行い、何をするかも示します。入力しながら説明を読めます。

**コマンドライン**は、[ストーリーエディター](../books/story-editor.md)で物語の下にあるメニューの隣の入力欄です。

<a id="running-a-command"></a>

## コマンドを実行する

1. コマンドラインをクリックして `/` を入力します。すべてのコマンドが、それぞれの名前と短い説明とともに一覧表示されます。続けて入力すると一覧が絞り込まれます。絞り込みの対象は、コマンドの名前、タイトル、説明です。
2. マウスか、矢印キーと **Enter** でコマンドを選びます。何も指定する必要のないコマンドはすぐに実行されます。引数を取るコマンドの場合は、`/name ` が入力欄に書き込まれるので、続けて引数を入力します。
![スラッシュを入力して開いたコマンドの一覧](../../images/command-list.png)

3. 引数を入力して **Enter** を押すか、入力欄の隣の再生ボタンをクリックすると実行されます。コマンドが開始するとすぐに入力欄は空になります。コマンドではない文字列はそのまま残るので、直すことができます。

`/` で始まらない文字列はコマンドではないため、何も実行されません。入力欄の外をクリックしたり **Esc** を押したりしても何も実行されないので、誤ってコマンドを開始することはありません。

<a id="the-help"></a>

## ヘルプ

入力している間は、入力欄の上に小さなウィンドウが開きます。物語の一部に重なりますが、何も移動させません。入力欄から離れるか、コマンドを実行すると閉じます。表示されるのは次の内容です。

- コマンドが何をするか
- そのコマンドの形式（[形式](#forms-of-a-command)を参照）のうち、ここまでの入力に合うもの。いま入力している引数は強調表示され、その説明も表示されます
- コマンドが返すもの
- コマンドが受け付ける数より多くの引数を入力した場合や、その名前のコマンドがない場合のヒント

![2番目の引数を入力中の /search-replace-lore-entries のヘルプ](../../images/command-help.png)

まだ名前を入力している段階では、コマンドの一覧がヘルプになります。

<a id="arguments"></a>

## 引数

引数はスペースで区切ります。スペースが続いていても1つとして扱われます。引数の*中に*スペースを入れる方法は3つあります。

| 入力する内容                     | コマンドが受け取る内容                | 理由                                        |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | 1つの引数 `two words`       | `\ `（バックスラッシュとスペース）はスペースになる         |
| `/search-parts "two words"`  | 1つの引数 `two words`       | 二重引用符で囲んだ中身はすべてひとまとまりになる |
| `/search-parts say\ "hi"`    | 1つの引数 `say hi`          | 引用符は引数の途中から始めてもよい |

そのほかの特殊文字は次のとおりです。

| 入力する内容                      | 得られる内容                    |
|-------------------------------|----------------------------|
| `\\`                          | バックスラッシュ                |
| `\"`                          | 二重引用符。引用符で囲んでいても囲んでいなくても同じで、`"say \"hi\""` は `say "hi"` になる |
| `""`                          | 空の引数          |

それ以外の文字の前にあるバックスラッシュはそのまま残るので、`C:\books\story` は変化せずに渡されます。引用符を開いたまま閉じなかった場合は、行の終わりまでがすべてその引数になります。

引数は文字列です。数値、はい／いいえ、いくつかの選択肢のいずれかを必要とするコマンドは、文字列を自分で変換します。文字列が当てはまらない場合、コマンドは実行されず、通知でそのことが知らされます。

<a id="forms-of-a-command"></a>

## コマンドの形式

1つのコマンドが、異なる引数を受け付けることがあります。何も付けない `/list-parts` と、引数を1つ付けた `/list-parts 2` は、同じコマンドの2つの**形式**です。Marginalia は、入力された引数の数と見た目から形式を選びます。どの形式にも合わない場合は、そのコマンドはその引数を受け付けないという通知が表示され、ヘルプにはコマンドが持つ形式が表示されます。

<a id="the-result"></a>

## 結果

コマンドが何かを返すと、コマンドラインの上のウィンドウに表示されます。×印か **Esc** で閉じるか、そのまま作業を続けてください。新しく何かを入力するか、別のコマンドを実行すると消えます。何も返さないコマンドでは、ウィンドウは表示されません。

![コマンドラインの上に表示された /take-backup の結果](../../images/command-result.png)

コマンドが失敗した場合や、そのようなコマンドがない場合は、理由を示す通知が表示されます。

<a id="commands-that-take-time"></a>

## 時間のかかるコマンド

ほとんどのコマンドはすぐに応答します。時間が必要なコマンドでは、動くバーと **停止** ボタンのあるウィンドウが表示されます。ウィンドウは画面の脇に表示され、ページはそのまま使えます。⌄ を押すと[実行中の処理のパネル](../books/story-editor.md#the-panel-of-the-runs)に折りたたまれます。このパネルには、開いているすべてのページの分について、コマンドがモデルの書いている内容とともに一覧表示されます。バーの下には、コマンドがいま行っていることと、小さめの文字でその手順の詳細が表示されることがあります。**停止** はコマンドをキャンセルします。コマンドはすぐに終了するはずです。`/generate-annotation` のように、モデルに要約やメモを書かせるコマンドがこの種類です。

物語のコマンドバーに入力した `/next`、`/swipe`、`/regenerate` では、このようなウィンドウは表示されません。丸いボタンを押したときと同じように、新しいパートが物語に少しずつ書き込まれます。丸いボタンで停止でき、物語が操作できなくなる範囲も通常の生成と同じです（ロア、ほかのパート、サイドタブでの作業は続けられます）。コマンドの結果は、パートが完成するとバーの上に表示されます。それまでの間、バーはこれらのコマンドをもう1つ実行することは受け付けません（入力した文字列は残るので、後で実行できます）。ほかのコマンドは使えます。

![実行中のコマンドのウィンドウ](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## データを変更するコマンド

どのコマンドにも、すでにあるデータに対して何をするかが示されています。コマンドバーでは、一覧とヘルプのコマンドの横に小さなラベルとして表示されます。

- **破壊的**（赤） - 本を書き換える検索置換コマンドのように、すでにあるデータを変更または削除します。ラベルにマウスポインターを合わせると説明が表示されます。
- **非破壊的**（緑） - `/take-backup` のように、データを読み取るか、新しいデータを追加するだけです。このコマンドはバックアップを追加し、ほかは何も変更しません。

このラベルはあなたへの情報であり、あなたがコマンドを実行するのを止めることはありません。[エージェント](../agents.md)はこのラベルに従います。エージェントごとの設定に応じて、破壊的なコマンドは与えられないか、実行前にあなたに確認を求めるか、そのまま実行します。自分から確認を求めるコマンドについては、次に説明します。

<a id="commands-that-ask-first"></a>

## 先に確認するコマンド

多くのものを変更するコマンドは、実行前に確認を求めることがあります。検索置換コマンドにはプレビューがないため、検索の後に、何件の項目で何か所の一致が見つかったか、何が何に置き換えられるかを表示します。**はい** を選んだ場合にだけ本が変更され、**いいえ** を選ぶとすべてそのまま残ります。確認の表示は、答えるまで消えません。

![/search-replace-parts の確認](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Marginalia に付属するコマンド

| コマンド                              | 内容                                                                       |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | 開いている本のストーリーを検索して置き換えます。ストーリータブの**検索と置換**ウィンドウと同じ働きです。オプションはこの順で `true`/`false` で、省略したものはそのウィンドウの既定値になります([regex](../regular-expressions.md) はオフ、大文字と小文字の区別はオン、要約はオン、全ブランチはオフ、再検証はオン)。あるオプションを指定するには、それより前のものも指定してください。`maxHits` を指定すると、その数より多く一致する置換は拒否されます。また `dryRun` `true` を指定すると何も変更されず、一致した件数といくつかの例が返されます。エージェントは置換の前にこうして確認します。プレビューはありません。検索の後、見つかった件数を置き換えるかどうかを尋ねられ、**はい**を選んだ場合にのみ本が変更されます。置換は途中で止められません。 |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | 開いている本のロアブックのエントリー(名前、本文、コメント)に対して同じことを行います。 |
| `/take-backup`                       | 開いている本のバックアップを作成します。本の**バックアップ**タブに表示されます。開いている本がない場合は、その旨を伝えます。 |
| `/get-book-info` | 開いている本の名前、設定、モデル、合計(パート数、単語数、トークン数)、タグを表示します。 |
| `/list-parts [branch] [offset] [limit]` | ブランチのパートを一覧にします。ハンドル、位置、サイズ、スワイプ、要約の状態、短いプレビューが表示されます。 |
| `/get-part <part> [branch] [offset] [length] [field]` | パートの本文を分割して表示し(または `instructions`、`scene`、`pov`、`present`、`reasoning` を表示し)、何から作られたかを示します。 |
| `/list-swipes <part> [branch]` | パートの代替案(スワイプ)と、それぞれを表示するブランチ番号を示します。 |
| `/list-branches [offset] [limit]` | 本のブランチに番号を付けて一覧にし、それぞれが他のブランチとどこで分岐するかを示します。 |
| `/get-part-metrics <part> [branch]` | パートのトークン数、所要時間、モデル、プロトコルを表示します。 |
| `/show-prompt <part> [branch] [offset] [length]` | 生成されたパートの元になったプロンプトを、保存されたとおりに表示します。 |
| `/search-parts <query> [limit]` | 全ブランチのパートを全文検索し、該当箇所の抜粋を表示します。 |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | 名前や単語が何回、どこに現れるかを調べます(既定値:正規表現なし、大文字と小文字を区別しない、パートのみ、現在のブランチ)。 |
| `/compare-parts <a> <b> [branchA] [branchB]` | 2 つのパートで異なる文を表示します。`0` を `b` として指定すると、パート `a` とモデルが最初に生成した本文を比較します。 |
| `/count-tokens <text>`、`/count-tokens <part> <branch>` | テキストのトークン数(本のモデルのトークナイザーを使用)、単語数、文字数を表示します。テキストにパートのハンドルを指定すると、そのパートが対象になります。 |
| `/list-summaries [branch]` | ブランチの要約、各要約がカバーするパート、まだ有効かどうかを表示します。 |
| `/get-summary <part> [branch]` | パートの要約を表示します。 |
| `/check-summaries [branch]` | 古くなった要約と、その原因となった編集済みパートを表示します。 |
| `/get-template-variables <scope> [part] [branch]` | 本(`global`)またはパート(`part`)のテンプレート変数を表示します。 |
| `/list-lorebooks` | 開いている本のロアブック(ルートとそのサブブック)を、番号、エントリー数、タグ、サブブックとともに表示します。 |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | ロアブックのエントリーを、設定とプレビューとともに表示します。フィルターを指定すると、名前またはタグにその文字列を含むエントリーだけが残ります。 |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | 1 つのエントリーを表示します。設定、キー、有効化(再帰、コンテキスト、パートの範囲、条件)、タグ、コメント、コンテンツのレーティング、セクション(名前、レーティング、長さ)、分割された本文が含まれます。 |
| `/search-lore <query> [regex] [limit]` | 本のすべてのロアブックから、名前、本文、コメントに検索語を含むエントリーを探し、抜粋とともに表示します。 |
| `/preview-lore-activation <text> [limit]`、`/preview-lore-activation <part> <branch> <limit>` | あるテキストに対して、またはあるパートを作ったのと同様のターンに対して、生成でどのエントリーが使われるかとその理由を表示します(フィルターなし、フィルターが見つかった - テキスト内、またはロアブックに[スキャン深度](../lorebooks/entries.md#entries-brought-in-by-other-entries)がある場合は別のエントリーの内容内 - あるいは、オフになっている、本のタグで決まる、フィルターがテキストにない、といった理由で使われない)。ロアの本文とそのトークン数も表示します。テキストにはパートのハンドルも指定できます。 |
| `/list-annotations [status [part [offset [limit]]]]` | 本またはパートの[注釈](../books/annotations.md)を表示します。`status` で `resolved`、`dismissed`、`orphaned`、`all` のいずれかを指定しない限り、未解決のものが対象です。 |
| `/get-annotation <annotation>` | 1 件の注釈の全文を、対象箇所の前後の本文とともに表示します。 |
| `/get-book-statistics [range] [side]` | 開いている本に対して行われた作業を日ごとに表示します(トークン数、単語数、パート数、編集数、時間、サイズ)。[執筆の統計](../books/statistics.md#commands)を参照してください。 |
| `/get-statistics [range] [by] [side]` | すべての本について同じ内容を、日ごとまたは本ごとに表示します。本を開いていなくても使えます。 |

<a id="reading-the-story"></a>

### ストーリーを読む

上の表のうち本を読み取るコマンド(`/get-book-info` から `/get-template-variables` まで)は何も変更しません。結果は JSON テキストで返されるため、
エージェントも利用できます。結果の各行には **`handle`** があります。これはパート(またはロアブック、エントリー)の識別子で、
パートが追加、移動、削除されても変わりません。パートは、ハンドルか、ブランチ上の**位置**で指定します。ストーリーの
最初のパートは `1` です。ブランチは、そのブランチ内のいずれかのパートのハンドルか、`/list-branches` の**番号**で指定します(番号は
ブランチの末端が作成された順に付くため、ブランチを追加または削除すると変わります)。位置と番号は入力しやすいものですが、
エージェントはハンドルを使うべきです。また、ストーリーを変更するコマンドはハンドルしか受け付けません。ブランチを指定しない場合、コマンドは
現在のブランチを対象にします。一覧は `offset` と `limit` でページ分けされ、長いテキストは分割され(`offset`、`length`)、結果には
全体の長さが示されます。他のコマンドと同様に、オプションは指定順が決まっています。あるオプションを指定するには、それより前のものも指定してください。

ロアブックを読み取るコマンド(`/list-lorebooks` から `/preview-lore-activation` まで)も同じように働き、開いている本のロアブックだけが
対象です。つまり、ルートロアブックとそのサブブックです。ロアブックは**ハンドル**か `/list-lorebooks` の**番号**で指定し(ルートは `1` です)、エントリーは
**ハンドル**か、ロアブック内の並び順による**ロアブック内の番号**で指定します(最初のエントリーは `1` です)。番号は、エントリーやサブブックを
追加または削除すると変わります。ロアブックを指定しない場合は、ルートロアブックが使われます。
<a id="changing-the-story-and-the-lore"></a>

### ストーリーとロアの変更

これらのコマンドは、開いている本（またはエージェントの作業コピー。エージェントによる変更はそこに反映されます）を変更します。パート、ロアブック、エントリは、常に**ハンドル**で指定します。位置や番号では指定しません。位置や番号は何かが追加・削除されるとずれてしまい、読み取った時点では正しかった位置が、書き込む時点では別のパートになっていることがあるためです。オプションは、これまでと同様に位置で指定します。テキストやデータを削除するコマンドは `DESTRUCTIVE` で、確認を求めます（エージェントの場合は、代わりに破壊的モードが適用されます）。追加や変更のコマンドは確認を求めません。ストーリーを編集すると、要約が古くなることがあります（要約は、その要約が説明しているストーリーのハッシュを保持しています）。その場合は、実行結果に該当する要約が一覧表示され、対処方法が示されます。要約がまだ正しければ `/revalidate-summaries`、そうでなければ `/regenerate-summary` です。

| コマンド | 動作 |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | パートのテキスト内の `old` を `new` に置き換えます。`old` はちょうど1回だけ見つかる必要があります。そうでなければ何も変更されず、何回見つかったかがエラーで示されます。`field` を指定すると、代わりにそのターンの `instructions`、`scene`、`pov`、`present` の文字列を編集します。 |
| `/replace-part-text <part> <text> [field]` | パートのテキスト全体を置き換えます。事前に確認を求めます。 |
| `/append-to-part <part> <text> [separator]` | パートの末尾にテキストを追加します。`separator` で指定しない限り、空行を挟んで追加されます。 |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | パートの生成元となった内容を変更します。この内容は、そのパートを新たに生成するときに再利用されます。空のテキストを指定するとその項目は消去され、省略した項目はそのまま残ります。 |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | アクティブなブランチの最後のパートの後、または `parent` の後（新しいブランチ）に、新しいパートを書き込みます。そのパートがアクティブなブランチの末尾になります。 |
| `/insert-part <text> <part> [before]` | `part` の直後（`before` が `true` の場合は直前）に、新しいパートをストーリーへ挿入します。その位置より後にあったものは、すべてのブランチを含め、新しいパートの後に続くようになります。削除や作り直しは行われないため、ほかのパートは要約やデータを保ったまま、位置が1つ後ろにずれます。その位置を対象としていた要約は古くなります（どれが該当するかは実行結果に示されます）。ブランチの末尾に挿入する場合は、`/create-part` と同じです。 |
| `/branch-part <part>` | パート（とその要約）を隣にコピーします。コピーはブランチの起点となる新しいスワイプで、アクティブな末尾になります。 |
| `/delete-part <part>` | パートとその要約を削除します。後に続いていたパートは残ります。事前に確認を求めます。 |
| `/switch-branch <part>` | 指定したパートを通るブランチを、アクティブなブランチにします。 |
| `/set-summary <part> <text>` | パートに付いている要約のテキストを置き換えます。 |
| `/remove-summary <part> [unwind]` | パートの要約を削除します（`unwind` を指定すると、メタ要約が置き換えた内容が元に戻ります）。事前に確認を求めます。 |
| `/revalidate-summaries [part]` | 古くなった要約が今もストーリーを正しく説明していると指定します（アクティブなブランチ全体、または指定したパートの要約のみ）。内容を確認した場合にのみ使ってください。 |
| `/regenerate-summary <part>` | パートの要約をモデルに作り直させます。時間がかかり、トークンを消費します。 |
| `/create-meta-summary <from> <to>` | パート `from`（最も新しいもの）から `to` までさかのぼる範囲の要約を、モデルに1つにまとめさせます。時間がかかり、トークンを消費します。 |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | **New turn** ボタンと同じように、モデルに次のパートを書かせます。時間がかかり、トークンを消費します。1冊の本で実行される生成は一度に1つだけで、ほかは順番を待ちます。`profile` には、エージェントのモデルプロファイルの1つを指定します。 |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | ブランチの最後のパートの別バージョンをモデルに書かせます。指定を省略した項目は、そのパートから引き継がれます。 |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | ブランチの最後のパートをモデルに書き直させ、テキストを置き換えます。事前に確認を求めます。 |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | 任意のパートを、あなたの指示に基づいてモデルに書き直させ（[パートの書き直し](../books/story-editor.md#redrafting-a-part)を参照）、テキストを置き換えます。`prompt` は本の設定の代わりに使う書き直し用プロンプト、`profile` はエージェントのモデルプロファイルです。`apply` `false` はテキストを返すだけです。`DESTRUCTIVE`。事前に確認を求めます。時間がかかり、トークンを消費します。 |
| `/impersonate [instructions] [outline] [prompt]` | 次のターンの指示を、あなたの代わりにモデルに下書きさせ（[指示の下書き](../books/story-editor.md#drafting-the-instructions)を参照）、そのテキストを返します。何も変更されません。`instructions` はそのパートで扱う内容（空の場合は、ストーリーの流れに沿って続きを書きます）、`outline` はモデルに渡すストーリーの構想、`prompt` は本の設定の代わりに使うなりすましプロンプトです。コマンドバーからあなたが使う場合にのみ利用でき、[エージェント](../agents.md)には提供されません。時間がかかり、トークンを消費します。 |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | 本の説明に関する設定を変更します。指定した値だけが変わります。 |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | 本のプロンプトテンプレートを置き換えます。各テンプレートは事前にチェックされます。`DESTRUCTIVE`：テンプレートに問題があると、以降のすべての生成が台無しになります。 |
| `/set-book-tags [add] [remove]` | 本のタグを追加・削除します（カンマ区切り）。 |
| `/set-book-history-limit [maxVersions]` | 本の[履歴](../books/version-history.md#how-many-versions-are-kept)に保持する、1つのパートあたりのバージョン数を設定します（`0` を指定すると、以降は保持しません）。数値を指定しない場合、本としての上限はなくなります。フォルダー、ユーザー、管理者の上限は引き続き適用されます。バージョンは削除されません。 |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | ロアブックにエントリを追加します（指定がなければルート。ロアブックがない本には、本と同じ名前のロアブックが作成されます）。`keys` はカンマで区切ったキーワードの一覧です。`filteringMode` は `KEYWORDS_OR`（デフォルト）、`KEYWORDS_AND`、`TEXT`、`REGEX` のいずれかです。テンプレートや正規表現に問題がある場合は、保存したうえで問題が報告されます。 |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | 指定した項目を変更します。 |
| `/delete-lore-entry <entry>` | エントリを削除します。事前に確認を求めます。 |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | エントリの[セクション](../lorebooks/entries.md#sections)のテキスト（とレーティング）を設定します。同じ名前のセクションがない場合は、新しいセクションが作成されます（位置は `position` で、1から数えます。指定がなければ末尾です）。 |
| `/rename-lore-section <entry> <section> <name>` | セクションの名前を変更します。 |
| `/delete-lore-section <entry> <section>` | セクションを削除します。事前に確認を求めます。 |
| `/move-lore-entry <entry> <lorebook>` | エントリを、本の別のロアブックに移動します。 |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | エントリのタグとネガティブタグを変更します（カンマ区切り）。 |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | エントリが使われる条件を変更します。`preventRecursion`、`recursionOnly`、`activationSummaries`（`true` / `false`）、`activationContext`（`INSTRUCTIONS` または `INCLUDE_PARTS`）と `activationParts`、パートの範囲 `fromMessage` / `toMessage`（0を指定すると制限がなくなります）、および `condition` テンプレート（空のテキストを指定すると削除されます）です。空のテキストを指定した値は、そのまま残ります（`condition` を除く）。 |
| `/create-lorebook <name> [parent]` | `parent` のサブブックとなるロアブックを作成します（指定がなければルート。ロアブックがない本には、先にロアブックが作成されます）。 |
| `/set-lorebook <lorebook> [name] [enabled]` | ロアブックの名前を変更するか、有効・無効を切り替えます。 |
| `/add-subbook <lorebook> <subbook>`、`/remove-subbook <lorebook> <subbook>` | ロアブックに含まれるロアブックを変更します。ロアブックは自分自身を含むことはできません。[エージェント](../agents.md)の場合、`/add-subbook` は、以前に削除した、または親から外したロアブックを、エントリも含めて元に戻すこともできます（そのロアブックは、以前のハンドルで指定します）。 |
| `/delete-lorebook <lorebook>` | ロアブックをエントリごと削除します（ルートは削除できません）。事前に確認を求めます。 |
| `/copy-lore-entry <entry> [lorebook] [name]` | エントリのコピーを、項目、タグ、拡張機能のデータも含めて作成します。作成先は `lorebook`（指定がなければ元のエントリのロアブック）、名前は `name`（指定がなければ同じ名前）です。 |
| `/merge-lore-entries <entry> <from> [payload]` | エントリ `from` を `entry` に統合し、`from` を削除します。`entry` は名前と設定を保ち、両方のキーとタグを持ち、テキストは `payload` になります（指定がなければ、2つのテキストを順に並べたものになります）。セクションは名前ごとに統合されます。`from` のセクションのうち `entry` にないものは追加され、両方にあるセクションのテキストは連結されます（*Unnamed* セクションの場合は `payload` になります）。事前に確認を求めます。 |
| `/copy-lorebook <lorebook> [name] [parent]` | `lorebook` のすべてのエントリのコピーを持つ新しいロアブックを、`parent` のサブブックとして作成します（指定がなければルート）。元のサブブックは、コピーされるのではなく、コピー先のサブブックになります。 |
| `/merge-lorebooks <lorebook> <from>` | `from` のすべてのエントリとサブブックを `lorebook` に移動し、`from` を削除します（ルートは削除できません）。エントリはそのまま移されます。重複するエントリは `/merge-lore-entries` で統合してください。事前に確認を求めます。 |
<a id="annotations"></a>

### アノテーション

[アノテーション](../books/annotations.md)を読み取るコマンド（`/list-annotations`、`/get-annotation`）は、ほかの読み取りコマンドと同じく JSON で応答します。
何かを変更するコマンドでは、アノテーションは **ハンドル** で、パートもそのハンドルで指定します。これらのコマンドが変更するのはノートだけで、
物語は一切変更しません。そのため、確認を求めるのは削除だけです。エージェントはこれらすべてを使えます。エージェントのノートは、[結果を確認する](../books/annotations.md#annotations-and-agents)ときに書籍に反映されます。

| コマンド | 動作 |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | パートにノートを追加します。`quote` は該当箇所の文言をパートからコピーしたものです。ノートはその箇所に付き、本文が編集されても追従します。引用がない場合や、本文にない引用を指定した場合、ノートはパート全体に対するものになります（応答にその旨が示されます）。 |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | ノート、種類、またはモデルにノートを渡すかどうかを変更します。テキストや種類を空にした場合は、そのまま変わりません。 |
| `/resolve-annotation <annotation> [status]` | ステータスを設定します：`resolved`（デフォルト）、`dismissed`、`open` のいずれかです。 |
| `/reattach-annotation <annotation> [quote]` | 引用がパート内で見つける箇所へノートを移動します。引用がない場合、ノートはパート全体に対するものになります。 |
| `/delete-annotation <annotation>` | ノートを削除します（ゴミ箱から復元できます）。先に確認を求めます。 |
| `/scan-phrases [from to]` | アクティブなブランチのパートを書籍の[語句ウォッチリスト](../books/annotations.md)と照合し、新しく見つかった箇所ごとにノートを追加します（モデルは使いません）。引数がなければブランチ全体が対象です。パートを 2 つ指定すると、一方からもう一方までのパートが対象になります。作成したノートの数が応答されます。 |
| `/generate-annotation <part> [profile]` | [AI で注釈を付ける](../books/annotations.md#letting-a-model-annotate)と同じようにモデルにパートをレビューさせ、見つかった内容をすべてノートとして追加します（ソースは *AI*。本文にない引用は、パート全体に対するノートになります）。確認は一切求めません。変更されるのはノートだけで、ノートは解決、編集、削除ができるためです。レビューには書籍のモデルを使います。*エージェントのモデルで書籍を書く* がオンの場合、エージェントは自分のモデルを使います（Lore Generator のコマンドと同様）。`profile` はエージェントのモデルプロファイルです。単独で実行され、時間がかかり、トークンを消費します。 |

<a id="the-planner"></a>

### プランナー

書籍の[プランナー](../books/story-editor.md#the-planner-tab)用のコマンドです。シーンは一覧内の**番号**で指定します（1 から始まり、`/get-planned-scenes`
で表示されます）。シーンを移動または削除すると番号が変わるため、変更した後は一覧を読み直してください。これらのコマンドが変更するのはプランナーだけで、物語は変更しません。シーンの追加、
移動、完了の印付けは確認を求めません。シーンの本文の変更とシーンの削除は破壊的な操作です（[エージェント](../agents.md)は、ほかの
破壊的なコマンドと同様に確認を求められます）。

| コマンド | 動作 |
|---------|--------------|
| `/get-planned-scenes` | シーンを、番号、タイトル、場面設定、POV キャラクター、登場キャラクター、指示、完了したかどうかとともに表示します。 |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | 一覧の末尾にシーンを追加します。 |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | タイトルと指定した詳細を変更します。省略した項目はそのまま残り、空のテキストを指定した項目は消去されます。 |
| `/set-planned-scene-done <scene> [done]` | シーンを執筆済み（`done` はデフォルトで `true`）または未執筆にします。 |
| `/move-planned-scene <scene> <to>` | シーンを `to` の位置へ移動します（1 が先頭で、大きすぎる値を指定すると末尾になります）。 |
| `/delete-planned-scene <scene>` | シーンを削除します。 |

モデルに書かせたりレビューさせたりするコマンドには時間がかかります。`/generate-annotation` と 2 つの要約コマンドは **停止** ウィンドウを表示し、
`/next`、`/swipe`、`/regenerate` は物語へストリーミングします（[時間のかかるコマンド](#commands-that-take-time)を参照）。

<a id="commands-that-come-with-extensions"></a>

## 拡張機能に付属するコマンド

以下のコマンドは、拡張機能が読み込まれている間は一覧に表示されます。それぞれの詳細は、各拡張機能のドキュメントで説明されています。

| コマンド | 拡張機能 | 動作 |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | 保存した生成プロンプトの一覧、またはそのうち 1 つの本文を表示します。 |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | ロアブックのロアを使ってロアエントリの本文を生成し、圧縮して（`compact` が `false` の場合を除く）返します。何も保存しません。 |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | 生成されたテキストを密度の高いロアエントリの本文に圧縮して返します。何も保存しません。 |
| `/list-name-categories [<filter>]`、`/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | 架空の名前のカテゴリと、そのうち 1 つのカテゴリの名前を表示します。 |
| `/list-real-name-lists`、`/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | 実在の名前のリストと、そのうち 1 つのリストから選んだ名前を表示します。 |
| `/list-place-types`、`/search-places <query> [...]`、`/places-near <place> <radius_km> [...]`、`/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | 実在の場所の種類、名前・種類・国による検索、ある地点の周辺の場所、2 つの場所の距離を調べます。 |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | アウトラインのアークと章を表示します。 |
| `/add-arc`、`/update-arc`、`/move-arc`、`/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | アークの追加、変更、移動、削除を行います（`<arc>` はアークの番号です）。 |
| `/add-outline-chapter`、`/update-outline-chapter`、`/move-outline-chapter`、`/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | アークの章に対して同じ操作を行います。 |
| `/generate-arc`、`/generate-outline-chapters <arc>`、`/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Arcs タブの生成機能です。結果を返し、`save` を指定した場合にのみアウトラインに追加します。 |
| `/list-characters`、`/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | 書籍のキャラクターの一覧と、ノートと人間関係を含む 1 人分の情報を表示します。 |
| `/create-character`、`/update-character`、`/delete-character` | [Character Tracker](../extensions/character-tracker.md) | キャラクターの追加、変更、削除を行います。 |
| `/list-character-relations`、`/add-character-relation`、`/update-character-relation`、`/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | キャラクター間の人間関係を扱います。 |
| `/list-notes`、`/get-note <note>`、`/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | 書籍のノートのページ一覧（アシスタントに非表示のものを除く）、本文とリンクを含む 1 ページ、および検索です。 |
| `/create-note`、`/append-to-note`、`/update-note`、`/edit-note`、`/delete-note`、`/note-text <note>` | [Story Notes](../extensions/story-notes.md) | ページの追加、追記、変更、編集、削除を行います。`note-text` は {%{`{{command::note-text::Title}}`}%} マクロ用に作られます。 |

Lore Generator、Name generator、Name provider、Place provider のコマンドは読み取り専用です。生成するコマンドはテキストを返すだけで、
それをエントリに入れるかどうかは、あなた、または呼び出したエージェントに任されます。Arc Outline と
Character Tracker のコマンドは、開いている書籍のアウトラインやキャラクターも変更します。破壊的なのは `delete` コマンドだけです。Story Notes は
開いている書籍のページも変更します。こちらでは `update-note` と `edit-note` も、既存のテキストを置き換えるため破壊的な操作です。

<a id="limits"></a>

## 制限事項

- コマンドラインは、デスクトップレイアウトの物語タブにあります。[スマートフォン表示](../phone.md)にはまだありません。
- コマンドは、あなた自身のセッションであなたとして実行され、開いている書籍に対して動作します。
