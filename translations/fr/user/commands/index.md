---
label: Commandes
order: 945
icon: terminal
---

# Commandes

Les commandes sont de petites actions que vous lancez en les tapant, au lieu de parcourir des menus : chercher quelque chose dans le récit ou
dans les lorebooks, rechercher et remplacer, faire une sauvegarde. Les [extensions](../extensions/index.md) ajoutent leurs propres commandes, par
exemple pour générer une entrée de lore ou inventer des noms. Ces mêmes commandes sont aussi celles avec lesquelles travaille un [agent](../agents.md) : une
commande fait donc une seule chose bien définie et dit ce qu'elle fait, ce que vous pouvez lire pendant que vous la tapez.

La **ligne de commande** est le champ situé à côté du menu, sous le récit, dans l'[éditeur de récit](../books/story-editor.md).

<a id="running-a-command"></a>

## Lancer une commande

1. Cliquez dans la ligne de commande et tapez `/`. La liste affiche toutes les commandes, chacune avec son nom et une brève
   description. Continuez à taper pour réduire la liste : le filtre porte sur le nom de la commande, son titre et sa description.
2. Choisissez la commande à la souris, ou avec les flèches et **Enter**. Une commande qui n'a besoin de rien s'exécute aussitôt ; pour
   une commande qui attend des arguments, `/name ` est écrit dans le champ et vous poursuivez avec les arguments.
![La liste des commandes, ouverte en tapant une barre oblique](../../images/command-list.png)

3. Tapez les arguments et appuyez sur **Enter**, ou cliquez sur le bouton de lecture à côté du champ, pour lancer la commande. Le champ est vidé
   dès que la commande démarre ; un texte qui n'est pas une commande reste en place, pour que vous puissiez le corriger.

Un texte qui ne commence pas par `/` n'est pas une commande, et rien n'est lancé. Cliquer en dehors du champ ou appuyer sur **Esc**
ne lance jamais rien : vous ne pouvez donc pas démarrer une commande par accident.

<a id="the-help"></a>

## L'aide

Pendant que vous tapez, une petite fenêtre s'ouvre au-dessus du champ. Elle recouvre une partie du récit mais ne déplace rien, et se ferme quand
vous quittez le champ ou lancez la commande. Elle affiche :

- ce que fait la commande,
- les formes de la commande (voir [Formes](#forms-of-a-command)) qui correspondent à ce que vous avez déjà tapé, avec l'argument que vous
  êtes en train de saisir mis en évidence, accompagné de sa description,
- ce que la commande renvoie,
- une indication quand vous avez tapé plus d'arguments que la commande n'en accepte, ou quand aucune commande ne porte ce nom.

![L'aide de /search-replace-lore-entries pendant la saisie de son deuxième argument](../../images/command-help.png)

Tant que vous tapez encore le nom, c'est la liste des commandes qui sert d'aide.

## Arguments

Les arguments sont séparés par des espaces, et plusieurs espaces à la suite comptent pour un seul. Pour placer un espace *à l'intérieur* d'un argument, vous avez
trois possibilités :

| Vous tapez                   | La commande reçoit              | Pourquoi                                   |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | un argument, `two words`       | `\ ` (barre oblique inverse, espace) est un espace |
| `/search-parts "two words"`  | un argument, `two words`       | les guillemets doubles gardent ensemble tout ce qu'ils entourent |
| `/search-parts say\ "hi"`    | un argument, `say hi`          | les guillemets peuvent commencer au milieu d'un argument |

Les autres caractères spéciaux :

| Vous tapez                    | Vous obtenez               |
|-------------------------------|----------------------------|
| `\\`                          | une barre oblique inverse  |
| `\"`                          | un guillemet double, avec ou sans guillemets autour : `"say \"hi\""` donne `say "hi"` |
| `""`                          | un argument vide           |

Une barre oblique inverse placée devant tout autre caractère reste telle quelle : `C:\books\story` est donc transmis sans changement. Si vous ouvrez des guillemets sans
jamais les fermer, tout ce qui suit jusqu'à la fin de la ligne appartient à cet argument.

Les arguments sont du texte. Une commande qui attend un nombre, un oui/non ou l'une de quelques options convertit elle-même le texte ; si le texte ne
convient pas, la commande n'est pas lancée et une notification le signale.

<a id="forms-of-a-command"></a>

## Formes d'une commande

Une même commande peut accepter des arguments différents : `/list-parts` sans rien et `/list-parts 2` avec un argument
sont deux **formes** de la même commande. Marginalia choisit la forme d'après le nombre d'arguments que vous avez tapés et d'après leur
allure. Si aucune forme ne convient, une notification indique que la commande n'accepte pas ces arguments, et l'aide montre les
formes qu'elle possède.

<a id="the-result"></a>

## Le résultat

Quand une commande renvoie quelque chose, le résultat s'affiche dans une fenêtre au-dessus de la ligne de commande. Fermez-la avec la croix, avec **Esc**,
ou continuez simplement : elle disparaît quand vous tapez autre chose ou lancez une autre commande. Une commande qui ne renvoie rien n'affiche
aucune fenêtre.

![Le résultat de /take-backup au-dessus de la ligne de commande](../../images/command-result.png)

Si une commande échoue, ou si elle n'existe pas, une notification vous en donne la raison.

<a id="commands-that-take-time"></a>

## Les commandes qui prennent du temps

La plupart des commandes répondent immédiatement. Une commande qui a besoin de temps affiche une fenêtre avec une barre animée et un bouton **Arrêter**. La
fenêtre se tient sur le côté et la page reste utilisable ; son ⌄ la replie dans le
[panneau des exécutions](../books/story-editor.md#the-panel-of-the-runs), où la commande figure avec ce qu'écrit le modèle, sur
toutes vos pages. Sous la barre, la commande peut indiquer ce qu'elle est en train de faire et, en plus petits
caractères, le détail de l'étape. **Arrêter** annule la commande, qui doit alors s'interrompre immédiatement. Les commandes qui font rédiger par le modèle
un résumé ou des notes, comme `/generate-annotation`, sont de ce type.

`/next`, `/swipe` et `/regenerate` tapées dans la barre de commande du récit n'ont pas de fenêtre de ce genre : la nouvelle partie s'écrit au fil de l'eau dans le
récit, comme lorsque vous appuyez sur le bouton rond, le bouton rond l'arrête, et le récit n'est bloqué que comme pour n'importe quelle génération (vous pouvez continuer à
travailler dans le lore, les autres parties et les onglets latéraux). Le résultat de la commande apparaît au-dessus de la barre quand la partie est terminée. D'ici
là, la barre refuse une deuxième de ces commandes (vous conservez le texte et pouvez la lancer plus tard) ; les autres commandes fonctionnent.

![La fenêtre d'une commande en cours d'exécution](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## Les commandes qui modifient des données

Chaque commande indique ce qu'elle fait aux données existantes, et la barre de commande l'affiche sous forme d'une petite étiquette à côté de
la commande, dans la liste et dans l'aide :

- **Destructrice** (rouge) - la commande modifie ou supprime des données existantes, comme les commandes de recherche et de remplacement qui
  réécrivent le livre. Placez le pointeur sur l'étiquette pour voir l'explication.
- **Non destructrice** (verte) - la commande se contente de lire des données ou d'en ajouter, comme `/take-backup`, qui ajoute une sauvegarde et
  ne change rien d'autre.

L'étiquette est là pour vous informer ; elle n'arrête pas la commande quand vous la lancez. Un [agent](../agents.md), lui, s'y conforme : selon
ce qui est réglé pour lui, une commande destructrice ne lui est pas donnée, ou il doit d'abord vous demander votre accord, ou il la lance. Les commandes qui demandent
d'elles-mêmes une confirmation sont décrites ci-dessous.

<a id="commands-that-ask-first"></a>

## Les commandes qui demandent d'abord confirmation

Une commande qui modifie beaucoup de choses peut demander confirmation avant d'agir. Les commandes de recherche et de remplacement n'ont pas d'aperçu : après la
recherche, elles indiquent donc combien d'occurrences elles ont trouvées, dans combien d'éléments, et ce qui serait remplacé par quoi, et seul **Oui**
modifie le livre ; **Non** laisse tout en l'état. La question reste affichée jusqu'à ce que vous y répondiez.

![La question de /search-replace-parts](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Commandes fournies avec Marginalia

| Commande                              | Ce qu'elle fait                                                                       |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | Rechercher et remplacer dans le récit du livre ouvert, comme la fenêtre **Rechercher et remplacer** de l'onglet du récit. Les options sont `true`/`false`, dans cet ordre, et chacune de celles que vous omettez prend la valeur par défaut de cette fenêtre ([expression régulière](../regular-expressions.md) non, respect de la casse oui, résumés oui, toutes les branches non, revalidation oui) ; pour en définir une, indiquez aussi celles qui la précèdent. `maxHits` refuse un remplacement qui trouve plus d'occurrences que ce nombre, et avec `dryRun` `true` rien n'est modifié : la réponse compte les occurrences et en montre quelques-unes, ce qui permet à un agent de regarder avant de remplacer. Il n'y a pas d'aperçu : après la recherche, on vous demande s'il faut remplacer le nombre d'occurrences trouvées, et seul **Oui** modifie le livre. Le remplacement ne peut pas être interrompu. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | La même chose pour les entrées (nom, texte et commentaire) du lorebook du livre ouvert. |
| `/take-backup`                       | Effectue une sauvegarde du livre ouvert ; elle apparaît dans l'onglet **Sauvegardes** du livre. Indique qu'aucun livre n'est ouvert s'il n'y en a pas. |
| `/get-book-info` | Le nom, les réglages, le modèle, les totaux (parties, mots, tokens) et les étiquettes du livre ouvert. |
| `/list-parts [branch] [offset] [limit]` | Les parties d'une branche : identifiant, position, taille, swipes, état du résumé et bref aperçu. |
| `/get-part <part> [branch] [offset] [length] [field]` | Le texte d'une partie par tranches (ou son `instructions`, `scene`, `pov`, `present` ou `reasoning`) et ce à partir de quoi elle a été produite. |
| `/list-swipes <part> [branch]` | Les variantes (swipes) d'une partie, avec le numéro de la branche qui montre chacune. |
| `/list-branches [offset] [limit]` | Les branches du livre, numérotées, avec l'endroit où chacune se sépare des autres. |
| `/get-part-metrics <part> [branch]` | Tokens, durées, modèle et protocole d'une partie. |
| `/show-prompt <part> [branch] [offset] [length]` | Le prompt à partir duquel une partie générée a été produite, tel qu'il a été enregistré. |
| `/search-parts <query> [limit]` | Recherche en texte intégral dans les parties de toutes les branches, avec des extraits. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | La fréquence et l'emplacement des noms ou des mots (par défaut : pas d'expression régulière, casse ignorée, parties uniquement, branche active). |
| `/compare-parts <a> <b> [branchA] [branchB]` | Les phrases qui diffèrent entre deux parties ; `0` sous la forme `b` compare la partie `a` avec le texte que le modèle a produit à l'origine. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | Tokens (avec le tokenizer du modèle du livre), mots et caractères d'un texte, ou d'une partie lorsque le texte est son identifiant. |
| `/list-summaries [branch]` | Les résumés d'une branche, les parties qu'ils couvrent et s'ils sont toujours valides. |
| `/get-summary <part> [branch]` | Le résumé d'une partie. |
| `/check-summaries [branch]` | Les résumés périmés et les parties modifiées qui les ont rendus tels. |
| `/get-template-variables <scope> [part] [branch]` | Les variables de modèle du livre (`global`) ou d'une partie (`part`). |
| `/list-lorebooks` | Les lorebooks du livre ouvert (la racine et ses sous-livres) avec leurs numéros, leur nombre d'entrées, leurs étiquettes et leurs sous-livres. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | Les entrées d'un lorebook avec leurs réglages et un aperçu ; le filtre conserve les entrées dont le nom ou l'étiquette le contient. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | Une entrée : réglages, clés, activation (récursivité, contexte, intervalle de parties, condition), étiquettes, commentaire, sa classification de contenu, ses sections (nom, classification, longueur) et son texte par tranches. |
| `/search-lore <query> [regex] [limit]` | Les entrées de tous les lorebooks du livre dont le nom, le texte ou le commentaire contient la requête, avec des extraits. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | Les entrées qu'une génération utiliserait pour un texte, ou pour un tour semblable à celui qui a produit une partie, et pourquoi (pas de filtre, filtre trouvé - dans le texte, ou dans le contenu d'une autre entrée lorsque le lorebook a une [profondeur d'analyse](../lorebooks/entries.md#entries-brought-in-by-other-entries) - ou non utilisée parce qu'elle est désactivée, qu'une étiquette du livre en décide ou que le filtre n'est pas dans le texte), avec le texte du lore et ses tokens. Le texte peut être l'identifiant d'une partie. |
| `/list-annotations [status [part [offset [limit]]]]` | Les [annotations](../books/annotations.md) du livre ou d'une partie : celles qui sont ouvertes, sauf si `status` indique `resolved`, `dismissed`, `orphaned` ou `all`. |
| `/get-annotation <annotation>` | Une annotation en entier, avec le texte qui entoure son passage. |
| `/get-book-statistics [range] [side]` | Ce qui a été fait sur le livre ouvert jour par jour (tokens, mots, parties, modifications, temps, taille) : voir [Statistiques d'écriture](../books/statistics.md#commands). |
| `/get-statistics [range] [by] [side]` | La même chose pour tous vos livres, par jour ou par livre. Ne nécessite aucun livre ouvert. |

<a id="reading-the-story"></a>

### Lire le récit

Les commandes ci-dessus qui lisent le livre (`/get-book-info` à `/get-template-variables`) ne modifient rien ; elles répondent sous forme de texte JSON,
de sorte qu'un agent peut aussi les utiliser. Chaque ligne d'une réponse possède un **`handle`** : l'identifiant de la partie (ou du lorebook, ou de l'entrée), qui
ne change pas lorsque des parties sont ajoutées, déplacées ou supprimées. Une partie est désignée par son identifiant, ou par sa **position** sur une branche, la première
partie du récit étant `1` ; une branche, par l'identifiant de n'importe laquelle de ses parties, ou par son **numéro** issu de `/list-branches` (les numéros suivent
l'ordre de création des extrémités des branches, ils changent donc lorsqu'une branche est ajoutée ou supprimée). Les positions et les numéros sont plus faciles à saisir,
les identifiants sont ce qu'un agent devrait utiliser, et les commandes qui modifient le récit n'acceptent que des identifiants. Sans branche indiquée, les commandes portent sur
la branche active. Les listes sont paginées avec `offset` et `limit`, les textes longs sont découpés en tranches (`offset`, `length`) et la réponse indique
la longueur totale. Comme pour les autres commandes, les options sont positionnelles : pour en définir une, indiquez aussi celles qui la précèdent.

Les commandes qui lisent les lorebooks (`/list-lorebooks` à `/preview-lore-activation`) fonctionnent de la même façon et n'atteignent que les lorebooks du
livre ouvert : le lorebook racine et ses sous-livres. Un lorebook est désigné par son **identifiant** ou son **numéro** issu de `/list-lorebooks` (la racine est `1`), une entrée par son
**identifiant** ou son **numéro dans le lorebook**, selon l'ordre du lorebook (la première entrée est `1`) ; les numéros changent lorsque des entrées ou des sous-livres sont
ajoutés ou retirés. Sans lorebook indiqué, le lorebook racine est utilisé.
<a id="changing-the-story-and-the-lore"></a>

### Modifier l'histoire et le lore

Ces commandes modifient le livre ouvert (ou la copie de travail d'un agent, là où vont les changements d'un agent). Une partie, un lorebook ou
une entrée se désigne toujours par son **identifiant**, jamais par une position ou un numéro : ceux-ci se décalent quand on ajoute ou supprime quelque chose, et une
position exacte au moment de la lecture peut correspondre à une autre partie au moment de l'écriture. Les options restent positionnelles, comme auparavant. Une
commande qui supprime du texte ou des données est `DESTRUCTIVE` et vous demande de confirmer (un agent est, lui, encadré par son mode destructif) ;
les ajouts et les modifications, non. Une modification de l'histoire peut rendre des résumés obsolètes (un résumé conserve l'empreinte de l'histoire qu'il
décrit) : la réponse les énumère et indique quoi faire, `/revalidate-summaries` s'ils sont toujours justes, `/regenerate-summary` sinon.

| Commande | Ce qu'elle fait |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | Remplace `old` par `new` dans le texte d'une partie ; `old` doit être trouvé exactement une fois, sinon rien ne change et l'erreur indique combien de fois il a été trouvé. `field` modifie à la place les caractères `instructions`, `scene`, `pov` ou `present` du tour. |
| `/replace-part-text <part> <text> [field]` | Remplace tout le texte d'une partie. Demande confirmation au préalable. |
| `/append-to-part <part> <text> [separator]` | Ajoute du texte à la fin d'une partie, après une ligne vide, sauf si `separator` en décide autrement. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | Modifie ce à partir de quoi une partie a été produite, et qu'une nouvelle génération de cette partie réutilise ; un texte vide efface un champ, un champ omis reste tel quel. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | Écrit une nouvelle partie après la dernière partie de la branche active, ou après `parent` (une nouvelle branche) ; elle devient la fin de la branche active. |
| `/insert-part <text> <part> [before]` | Insère une nouvelle partie dans l'histoire juste après `part` (ou juste avant quand `before` vaut `true`). Tout ce qui suivait cet emplacement, toutes branches comprises, suit désormais la nouvelle partie ; rien n'est supprimé ni refait, les autres parties conservent donc leurs résumés et leurs données et descendent d'une position. Les résumés qui couvraient cet emplacement deviennent obsolètes (la réponse indique lesquels). À la fin de la branche, c'est la même chose que `/create-part`. |
| `/branch-part <part>` | Copie une partie (et son résumé) à côté d'elle, un nouveau swipe qui démarre une branche, et fait de la copie la fin active. |
| `/delete-part <part>` | Supprime une partie et son résumé ; les parties qui la suivaient restent. Demande confirmation au préalable. |
| `/switch-branch <part>` | Rend active la branche qui passe par une partie. |
| `/set-summary <part> <text>` | Remplace le texte du résumé d'une partie. |
| `/remove-summary <part> [unwind]` | Retire le résumé d'une partie (`unwind` rétablit ce qu'un méta-résumé avait remplacé). Demande confirmation au préalable. |
| `/revalidate-summaries [part]` | Déclare que les résumés obsolètes décrivent toujours l'histoire (ceux de toute la branche active, ou seulement celui de la partie indiquée). Ne l'utilisez qu'après avoir vérifié. |
| `/regenerate-summary <part>` | Demande au modèle de refaire le résumé d'une partie. Lent, consomme des tokens. |
| `/create-meta-summary <from> <to>` | Demande au modèle de fusionner en un seul les résumés allant de la partie `from` (la plus récente) jusqu'à `to`. Lent, consomme des tokens. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | Demande au modèle d'écrire la partie suivante, comme le bouton **New turn**. Lent, consomme des tokens ; une seule génération à la fois s'exécute pour un livre, les autres attendent. `profile` désigne l'un des profils de modèle d'un agent. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | Demande au modèle d'écrire une autre version de la dernière partie d'une branche. Ce que vous omettez est repris de la partie. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | Demande au modèle de réécrire la dernière partie d'une branche, en remplaçant son texte. Demande confirmation au préalable. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | Demande au modèle de réécrire n'importe quelle partie d'après vos instructions (voir [Retravailler une partie](../books/story-editor.md#redrafting-a-part)) et remplace son texte. `prompt` est un prompt de réécriture à utiliser à la place de celui du livre, `profile` un profil de modèle d'un agent, `apply` `false` se contente de renvoyer le texte. `DESTRUCTIVE` ; demande confirmation au préalable. Lent, consomme des tokens. |
| `/impersonate [instructions] [outline] [prompt]` | Demande au modèle de rédiger à votre place les instructions du prochain tour (voir [Rédiger les instructions](../books/story-editor.md#drafting-the-instructions)) et renvoie le texte ; rien n'est modifié. `instructions` est ce sur quoi la partie doit porter (vide, l'histoire se poursuit là où elle mène), `outline` un plan de l'histoire destiné au modèle, `prompt` un prompt d'impersonation à utiliser à la place de celui du livre. Réservé à vous, dans la barre de commandes : elle n'est pas proposée à un [agent](../agents.md). Lent, consomme des tokens. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | Modifie les réglages descriptifs du livre ; uniquement les valeurs que vous indiquez. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | Remplace les modèles de prompt du livre. Chacun est d'abord vérifié. `DESTRUCTIVE` : un mauvais modèle gâche toutes les générations suivantes. |
| `/set-book-tags [add] [remove]` | Ajoute et retire des tags du livre (séparés par des virgules). |
| `/set-book-history-limit [maxVersions]` | Définit combien de versions d'une partie l'[historique](../books/version-history.md#how-many-versions-are-kept) du livre conserve (`0` n'en conserve plus aucune à partir de maintenant) ; sans nombre, le livre ne fixe aucune limite. Les limites des dossiers, de l'utilisateur et de l'administrateur s'appliquent toujours. Ne supprime aucune version. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | Ajoute une entrée à un lorebook (la racine si aucun n'est indiqué ; un livre sans lorebook en reçoit un, nommé comme le livre). `keys` est une liste de mots-clés séparés par des virgules ; `filteringMode` vaut `KEYWORDS_OR` (par défaut), `KEYWORDS_AND`, `TEXT` ou `REGEX`. Un problème dans le modèle ou dans l'expression régulière est enregistré et signalé. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | Modifie les champs que vous indiquez. |
| `/delete-lore-entry <entry>` | Supprime une entrée. Demande confirmation au préalable. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | Définit le texte (et la classification) d'une [section](../lorebooks/entries.md#sections) de l'entrée, une nouvelle section s'il n'en existe aucune de ce nom (à la position `position`, comptée à partir de 1 ; à la fin si elle n'est pas précisée). |
| `/rename-lore-section <entry> <section> <name>` | Renomme une section. |
| `/delete-lore-section <entry> <section>` | Supprime une section. Demande confirmation au préalable. |
| `/move-lore-entry <entry> <lorebook>` | Déplace une entrée vers un autre lorebook du livre. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | Modifie les tags et les tags négatifs d'une entrée (séparés par des virgules). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | Modifie les conditions d'utilisation d'une entrée : `preventRecursion`, `recursionOnly` et `activationSummaries` (`true` / `false`), `activationContext` (`INSTRUCTIONS` ou `INCLUDE_PARTS`) avec `activationParts`, l'intervalle de parties `fromMessage` / `toMessage` (0 supprime une limite) et le modèle `condition` (un texte vide le supprime). Une valeur donnée sous forme de texte vide est laissée telle quelle (sauf `condition`). |
| `/create-lorebook <name> [parent]` | Crée un lorebook qui est un sous-lorebook de `parent` (la racine si aucun n'est indiqué ; un livre sans lorebook en reçoit d'abord un). |
| `/set-lorebook <lorebook> [name] [enabled]` | Renomme un lorebook, ou l'active ou le désactive. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | Modifie la liste des lorebooks qu'un lorebook contient ; un lorebook ne peut pas se contenir lui-même. Pour un [agent](../agents.md), `/add-subbook` rétablit aussi un lorebook qu'il avait supprimé ou retiré de son parent auparavant (il le désigne par l'identifiant qu'il avait), avec ses entrées. |
| `/delete-lorebook <lorebook>` | Supprime un lorebook avec ses entrées (pas la racine). Demande confirmation au préalable. |
| `/copy-lore-entry <entry> [lorebook] [name]` | Fait une copie d'une entrée avec ses champs, ses tags et les données des extensions, dans `lorebook` (le lorebook de l'entrée si aucun n'est indiqué) et sous le nom `name` (le même nom si aucun n'est indiqué). |
| `/merge-lore-entries <entry> <from> [payload]` | Fusionne l'entrée `from` dans `entry` et supprime `from` : `entry` conserve son nom et ses réglages et reçoit les clés et les tags des deux, ainsi que le texte `payload` (si aucun n'est indiqué, les deux textes à la suite). Les sections sont fusionnées par nom : une section de `from` absente de `entry` est ajoutée, le texte d'une section présente dans les deux est réuni (ou `payload`, pour la section *Unnamed*). Demande confirmation au préalable. |
| `/copy-lorebook <lorebook> [name] [parent]` | Crée un nouveau lorebook avec une copie de chaque entrée de `lorebook`, en tant que sous-lorebook de `parent` (la racine si aucun n'est indiqué). Les sous-lorebooks de l'original deviennent des sous-lorebooks de la copie, ils ne sont pas copiés. |
| `/merge-lorebooks <lorebook> <from>` | Déplace toutes les entrées et tous les sous-lorebooks de `from` dans `lorebook` et supprime `from` (pas la racine). Les entrées restent telles quelles ; fusionnez les doublons avec `/merge-lore-entries`. Demande confirmation au préalable. |
### Annotations

Les commandes qui lisent les [annotations](../books/annotations.md) (`/list-annotations`, `/get-annotation`) répondent en JSON, comme les autres commandes de lecture ;
une annotation est désignée par son **identifiant**, et un passage par le sien pour les commandes qui modifient quelque chose. Ces commandes ne modifient que les notes,
jamais l'histoire : seule la suppression demande donc une confirmation. Un agent peut toutes les utiliser ; ses notes arrivent dans votre livre quand vous [examinez le résultat](../books/annotations.md#annotations-and-agents).

| Commande | Ce qu'elle fait |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | Ajoute une note à un passage. `quote` correspond aux mots de l'extrait, copiés depuis le passage : la note s'attache à cet extrait et le suit quand le texte est modifié. Sans citation, ou avec une citation absente du texte, la note porte sur le passage entier (la réponse le précise). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | Modifie la note, son type ou le fait que le modèle la reçoive ; un texte ou un type vide reste inchangé. |
| `/resolve-annotation <annotation> [status]` | Définit l'état : `resolved` (par défaut), `dismissed` ou `open`. |
| `/reattach-annotation <annotation> [quote]` | Déplace une note vers l'extrait que la citation retrouve dans son passage ; sans citation, la note porte sur le passage entier. |
| `/delete-annotation <annotation>` | Supprime une note (elle peut être restaurée depuis la corbeille). Demande d'abord confirmation. |
| `/scan-phrases [from to]` | Vérifie les passages de la branche active par rapport à la [liste des expressions surveillées](../books/annotations.md) du livre et ajoute une note pour chaque nouvelle occurrence (sans modèle). Sans argument, toute la branche est vérifiée ; avec deux passages, ceux qui vont de l'un à l'autre. Répond en indiquant le nombre de notes créées. |
| `/generate-annotation <part> [profile]` | Fait relire le passage par le modèle, comme [Annoter avec l'IA](../books/annotations.md#letting-a-model-annotate), et ajoute tout ce qu'il trouve sous forme de notes (source *IA* ; une citation absente du texte produit une note sur le passage entier). Rien n'est demandé : les notes sont le seul changement, et elles peuvent être résolues, modifiées ou supprimées. La relecture est faite avec le modèle du livre ; un agent utilise son propre modèle quand *Écrire le livre avec le modèle de l'agent* est activé (comme pour les commandes du Lore Generator), `profile` est un profil de modèle d'un agent. S'exécute seule, prend du temps, consomme des tokens. |

<a id="the-planner"></a>

### Le planificateur

Les commandes du [planificateur](../books/story-editor.md#the-planner-tab) du livre. Une scène est désignée par son **numéro** dans la liste (à partir de 1, `/get-planned-scenes`
les affiche) ; les numéros changent quand une scène est déplacée ou supprimée : relisez donc la liste après l'avoir modifiée. Ces commandes ne modifient que le planificateur, jamais l'histoire. L'ajout,
le déplacement et le marquage d'une scène comme terminée ne demandent pas de confirmation ; la modification du texte d'une scène et la suppression d'une scène sont destructives (un [agent](../agents.md) se voit demander confirmation, comme pour les autres
commandes destructives).

| Commande | Ce qu'elle fait |
|---------|--------------|
| `/get-planned-scenes` | Les scènes avec leur numéro, leur titre, leur décor, leur personnage point de vue, les personnages présents, les instructions et leur état (terminée ou non). |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Ajoute une scène à la fin de la liste. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Modifie le titre et les détails indiqués ; ce qui est omis reste, un texte vide l'efface. |
| `/set-planned-scene-done <scene> [done]` | Marque la scène comme écrite (`done` vaut `true` par défaut) ou non écrite. |
| `/move-planned-scene <scene> <to>` | Déplace la scène à la position `to` (1 est la première ; la dernière position si le nombre est trop grand). |
| `/delete-planned-scene <scene>` | Supprime la scène. |

Les commandes qui font écrire ou relire le modèle prennent du temps : `/generate-annotation` et les deux résumés affichent la fenêtre **Arrêter**,
`/next`, `/swipe` et `/regenerate` diffusent le texte au fil de l'écriture dans l'histoire (voir [Les commandes qui prennent du temps](#commands-that-take-time)).

<a id="commands-that-come-with-extensions"></a>

## Les commandes fournies par les extensions

Vous les voyez dans la liste tant que l'extension est chargée ; chacune est décrite dans la documentation de son extension.

| Commande | Extension | Ce qu'elle fait |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | Vos prompts de génération enregistrés, ou le texte de l'un d'eux. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | Génère le texte d'une entrée de lore avec le lore du lorebook, le compacte (sauf si `compact` vaut `false`) et le renvoie. N'enregistre rien. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | Compacte un texte généré en un texte dense d'entrée de lore et le renvoie. N'enregistre rien. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | Les catégories de noms inventés, et des noms de l'une d'elles. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | Les listes de noms réels, et des noms tirés de l'une d'elles. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | Les types de lieux réels, une recherche par nom, type et pays, les lieux autour d'un point et la distance entre deux lieux. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | Les arcs et les chapitres du plan. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | Ajouter, modifier, déplacer et supprimer un arc (`<arc>` est son numéro). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | La même chose pour les chapitres d'un arc. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Les générateurs de l'onglet Arcs. Ils renvoient le résultat et ne l'ajoutent au plan qu'avec `save`. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | Les personnages du livre, et l'un d'eux avec sa note et ses relations. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | Ajouter, modifier et supprimer un personnage. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | Les relations entre les personnages. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | Les pages des notes du livre (sauf celles masquées aux assistants), l'une d'elles avec son texte et ses liens, et une recherche. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | Ajouter une page, lui ajouter du texte, la modifier, la retoucher et la supprimer ; `note-text` est conçu pour la macro {%{`{{command::note-text::Title}}`}%}. |

Les commandes du Lore Generator, du Name generator, du Name provider et du Place provider ne font que lire : celles qui génèrent renvoient du texte et
vous laissent, à vous ou à l'agent qui les a appelées, le soin de le placer dans une entrée. Les commandes d'Arc Outline et de
Character Tracker modifient aussi le plan et les personnages du livre ouvert ; seules leurs commandes `delete` sont destructives. Story Notes
modifie également les pages du livre ouvert ; là, `update-note` et `edit-note` sont elles aussi destructives, puisqu'elles remplacent du texte existant.

<a id="limits"></a>

## Limites

- La ligne de commande se trouve dans l'onglet de l'histoire de la disposition pour ordinateur. La [vue téléphone](../phone.md) ne l'a pas encore.
- Une commande s'exécute en votre nom, dans votre session, et agit sur le livre que vous avez ouvert.
