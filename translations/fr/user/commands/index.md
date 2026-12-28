---
label: Commandes
order: 945
icon: terminal
---

# Commandes

Les commandes sont de petites actions que l'on lance en les tapant, au lieu de passer par les menus : chercher quelque chose dans l'histoire ou
dans les lorebooks, rechercher et remplacer, faire une sauvegarde. Les [extensions](../extensions/index.md) ajoutent leurs propres commandes, par
exemple pour générer une entrée de lore ou inventer des noms. Ce sont les mêmes commandes qu'utilise un [agent](../agents.md) : une
commande fait donc une chose précise et dit ce qu'elle fait, de sorte que vous pouvez le lire pendant que vous tapez.

La **ligne de commande** est le champ situé à côté du menu, sous l'histoire, dans l'[éditeur d'histoire](../books/story-editor.md).

<a id="running-a-command"></a>

## Lancer une commande

1. Cliquez dans la ligne de commande et tapez `/`. La liste affiche toutes les commandes, chacune avec son nom et une courte
   description. Plus vous tapez, plus la liste se réduit : le filtre porte sur le nom de la commande, son titre et sa description.
2. Choisissez la commande à la souris, ou avec les touches fléchées et **Enter**. Une commande qui n'a besoin de rien se lance aussitôt ; pour
   une commande qui prend des arguments, `/name ` s'écrit dans le champ et vous continuez avec les arguments.
![La liste des commandes, ouverte en tapant une barre oblique](../../images/command-list.png)

3. Tapez les arguments et appuyez sur **Enter**, ou cliquez sur le bouton de lecture à côté du champ, pour la lancer. Le champ est vidé
   dès que la commande démarre ; un texte qui n'est pas une commande reste en place, ce qui vous permet de le corriger.

Un texte qui ne commence pas par `/` n'est pas une commande, et rien n'est lancé. Cliquer en dehors du champ ou appuyer sur **Esc**
ne lance jamais rien : vous ne pouvez donc pas déclencher une commande par accident.

<a id="the-help"></a>

## L'aide

Pendant que vous tapez, une petite fenêtre s'ouvre au-dessus du champ. Elle recouvre une partie de l'histoire sans rien déplacer, et se ferme quand
vous quittez le champ ou lancez la commande. Elle montre :

- ce que fait la commande,
- les formes de la commande (voir [Formes](#forms-of-a-command)) qui correspondent à ce que vous avez tapé jusqu'ici, avec l'argument que vous
  êtes en train de taper mis en évidence et sa description,
- ce que la commande renvoie,
- une indication quand vous avez tapé plus d'arguments que la commande n'en prend, ou quand aucune commande ne porte ce nom.

![L'aide de /search-replace-lore-entries pendant la saisie de son deuxième argument](../../images/command-help.png)

Tant que vous tapez encore le nom, c'est la liste des commandes qui fait office d'aide.

## Arguments

Les arguments sont séparés par des espaces, et plusieurs espaces de suite comptent pour un seul. Pour mettre une espace *à l'intérieur* d'un argument, vous avez
trois possibilités :

| Vous tapez                   | La commande reçoit              | Pourquoi                                   |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | un seul argument, `two words`   | `\ ` (barre oblique inverse, espace) est une espace |
| `/search-parts "two words"`  | un seul argument, `two words`   | les guillemets doubles gardent tout ensemble à l'intérieur |
| `/search-parts say\ "hi"`    | un seul argument, `say hi`      | les guillemets peuvent commencer au milieu d'un argument |

Les autres caractères spéciaux :

| Vous tapez                    | Vous obtenez               |
|-------------------------------|----------------------------|
| `\\`                          | une barre oblique inverse  |
| `\"`                          | un guillemet double, avec ou sans guillemets autour : `"say \"hi\""` donne `say "hi"` |
| `""`                          | un argument vide           |

Une barre oblique inverse devant tout autre caractère reste telle quelle : `C:\books\story` est donc transmis sans changement. Si vous ouvrez des guillemets et
ne les fermez jamais, tout ce qui suit jusqu'à la fin de la ligne appartient à cet argument.

Les arguments sont du texte. Une commande qui attend un nombre, un oui/non ou l'une de quelques options convertit elle-même le texte ; si le texte
ne convient pas, la commande n'est pas lancée et une notification vous le signale.

<a id="forms-of-a-command"></a>

## Formes d'une commande

Une même commande peut prendre des arguments différents : `/list-parts` sans rien, et `/list-parts 2` avec un argument
sont deux **formes** de la même commande. Marginalia choisit la forme d'après le nombre d'arguments que vous avez tapés et d'après leur
aspect. Si aucune forme ne convient, une notification indique que la commande ne prend pas ces arguments, et l'aide affiche les
formes qui existent.

<a id="the-result"></a>

## Le résultat

Quand une commande renvoie quelque chose, le résultat s'affiche dans une fenêtre au-dessus de la ligne de commande. Fermez-la avec la croix, avec **Esc**,
ou continuez simplement : elle disparaît quand vous tapez autre chose ou lancez une autre commande. Une commande qui ne renvoie rien n'affiche
aucune fenêtre.

![Le résultat de /take-backup au-dessus de la ligne de commande](../../images/command-result.png)

Si une commande échoue, ou si la commande n'existe pas, une notification vous en donne la raison.

<a id="commands-that-take-time"></a>

## Commandes qui prennent du temps

La plupart des commandes répondent aussitôt. Une commande qui a besoin de temps affiche une fenêtre avec une barre animée et un bouton **Arrêter**. La
fenêtre se place sur le côté et la page reste utilisable ; son ⌄ la replie dans le
[panneau des exécutions](../books/story-editor.md#the-panel-of-the-runs), où la commande est listée avec ce qu'écrit le modèle, sur
toutes vos pages. Sous la barre, la commande peut indiquer ce qu'elle fait en ce moment et, en plus petit,
le détail de l'étape. **Arrêter** annule la commande ; elle devrait s'arrêter immédiatement. Les commandes qui font écrire au modèle
un résumé ou des notes, comme `/generate-annotation`, sont de ce type.

`/next`, `/swipe` et `/regenerate` tapées dans la barre de commande de l'histoire n'ont pas une telle fenêtre : la nouvelle partie s'écrit au fur et à mesure dans
l'histoire comme lorsque vous appuyez sur le bouton rond, le bouton rond l'arrête, et l'histoire n'est bloquée que comme pour toute génération (vous pouvez continuer à
travailler dans le lore, les autres parties et les onglets latéraux). Le résultat de la commande apparaît au-dessus de la barre quand la partie est terminée. D'ici
là, la barre refuse une seconde commande de ce type (vous gardez le texte et pouvez la lancer plus tard) ; les autres commandes fonctionnent.

![La fenêtre d'une commande en cours d'exécution](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## Commandes qui modifient des données

Chaque commande indique ce qu'elle fait aux données déjà existantes, et la barre de commande l'affiche sous forme de petite étiquette à côté de
la commande, dans la liste et dans l'aide :

- **Destructrice** (rouge) - la commande modifie ou supprime des données existantes, comme les commandes de recherche et remplacement qui
  réécrivent le livre. Placez le pointeur sur l'étiquette pour voir l'explication.
- **Non destructrice** (verte) - la commande se contente de lire des données ou d'en ajouter de nouvelles, comme `/take-backup`, qui ajoute une sauvegarde et
  ne change rien d'autre.

L'étiquette est une information pour vous ; elle n'empêche pas la commande de s'exécuter quand vous la lancez. Un [agent](../agents.md) s'y fie : on ne
lui donne pas de commande destructrice, ou il doit d'abord vous demander, ou il la lance, selon le réglage de cet agent. Une commande qui demande
elle-même une confirmation est décrite ci-dessous.

<a id="commands-that-ask-first"></a>

## Commandes qui demandent d'abord

Une commande qui change beaucoup de choses peut demander avant d'agir. Les commandes de recherche et remplacement n'ont pas d'aperçu : après la
recherche, elles indiquent combien de correspondances elles ont trouvées dans combien d'éléments et ce qui serait remplacé par quoi, et seul **Oui**
modifie le livre ; **Non** laisse tout comme avant. La question reste affichée tant que vous n'avez pas répondu.

![La question de /search-replace-parts](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Commandes fournies avec Marginalia

| Commande                             | Ce qu'elle fait                                                                    |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | Recherche et remplace dans l'histoire du livre ouvert, comme la fenêtre **Rechercher et remplacer** de l'onglet de l'histoire. Les options sont `true`/`false`, dans cet ordre, et chacune que vous omettez prend la valeur par défaut de cette fenêtre ([regex](../regular-expressions.md) non, sensible à la casse oui, résumés oui, toutes les branches non, revalidation oui) ; pour en définir une, indiquez aussi celles qui la précèdent. `maxHits` refuse un remplacement qui trouve plus de correspondances que ce nombre, et avec `dryRun` `true` rien n'est modifié : la réponse compte les correspondances et en montre quelques-unes, ce qui permet à un agent de regarder avant de remplacer. Il n'y a pas d'aperçu : après la recherche, on vous demande si vous voulez remplacer le nombre de correspondances trouvées, et seul **Oui** modifie le livre. Le remplacement ne peut pas être interrompu. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | La même chose pour les entrées (nom, texte et commentaire) du lorebook du livre ouvert. |
| `/take-backup`                       | Crée une sauvegarde du livre ouvert ; elle apparaît dans l'onglet **Sauvegardes** du livre. Indique qu'aucun livre n'est ouvert lorsque c'est le cas. |
| `/get-book-info` | Le nom, les réglages, le modèle, les totaux (parties, mots, tokens) et les étiquettes du livre ouvert. |
| `/list-parts [branch] [offset] [limit]` | Les parties d'une branche : identifiant, position, taille, swipes, état du résumé et court aperçu. |
| `/get-part <part> [branch] [offset] [length] [field]` | Le texte d'une partie par tranches (ou son `instructions`, `scene`, `pov`, `present` ou `reasoning`) et ce qui a servi à le produire. |
| `/list-swipes <part> [branch]` | Les alternatives (swipes) d'une partie, avec le numéro de la branche qui montre chacune d'elles. |
| `/list-branches [offset] [limit]` | Les branches du livre, numérotées, avec l'endroit où chacune se sépare des autres. |
| `/get-part-metrics <part> [branch]` | Les tokens, les durées, le modèle et le protocole d'une partie. |
| `/show-prompt <part> [branch] [offset] [length]` | Le prompt à partir duquel une partie générée a été produite, tel qu'il a été enregistré. |
| `/search-parts <query> [limit]` | Recherche en texte intégral dans les parties de toutes les branches, avec des extraits. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | La fréquence et les endroits où apparaissent des noms ou des mots (par défaut : sans regex, sans distinction de casse, parties uniquement, branche active). |
| `/compare-parts <a> <b> [branchA] [branchB]` | Les phrases qui diffèrent entre deux parties ; `0` comme `b` compare la partie `a` avec le texte que le modèle a produit en premier. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | Les tokens (avec le tokenizer du modèle du livre), les mots et les caractères d'un texte, ou d'une partie lorsque le texte est son identifiant. |
| `/list-summaries [branch]` | Les résumés d'une branche, les parties qu'ils couvrent et s'ils sont toujours valides. |
| `/get-summary <part> [branch]` | Le résumé d'une partie. |
| `/check-summaries [branch]` | Les résumés périmés et les parties modifiées qui les ont rendus tels. |
| `/get-template-variables <scope> [part] [branch]` | Les variables de modèle du livre (`global`) ou d'une partie (`part`). |
| `/list-lorebooks` | Les lorebooks du livre ouvert (la racine et ses sous-livres) avec leurs numéros, leur nombre d'entrées, leurs étiquettes et leurs sous-livres. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | Les entrées d'un lorebook avec leurs réglages et un aperçu ; le filtre garde les entrées dont le nom ou une étiquette le contient. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | Une entrée : réglages, clés, activation (récursion, contexte, plage de parties, condition), étiquettes, commentaire, sa classification de contenu, ses sections (nom, classification, longueur) et son texte par tranches. |
| `/search-lore <query> [regex] [limit]` | Les entrées de tous les lorebooks du livre dont le nom, le texte ou le commentaire contiennent la requête, avec des extraits. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | Les entrées qu'une génération utiliserait pour un texte, ou pour un tour comme celui qui a produit une partie, et pourquoi (pas de filtre, filtre trouvé - dans le texte, ou dans le contenu d'une autre entrée lorsque le lorebook a une [profondeur d'analyse](../lorebooks/entries.md#entries-brought-in-by-other-entries) - ou non utilisée parce qu'elle est désactivée, qu'une étiquette du livre en décide, ou que le filtre n'est pas dans le texte), avec le texte du lore et ses tokens. Le texte peut être l'identifiant d'une partie. |
| `/list-annotations [status [part [offset [limit]]]]` | Les [annotations](../books/annotations.md) du livre ou d'une partie : les annotations ouvertes, sauf si `status` indique `resolved`, `dismissed`, `orphaned` ou `all`. |
| `/get-annotation <annotation>` | Une annotation en entier, avec le texte autour de son passage. |
| `/get-book-statistics [range] [side]` | Ce qui a été fait dans le livre ouvert jour après jour (tokens, mots, parties, modifications, temps, taille) : voir [Statistiques d'écriture](../books/statistics.md#commands). |
| `/get-statistics [range] [by] [side]` | La même chose pour tous vos livres, par jour ou par livre. Ne nécessite aucun livre ouvert. |

<a id="reading-the-story"></a>

### Lire l'histoire

Les commandes ci-dessus qui lisent le livre (de `/get-book-info` à `/get-template-variables`) ne changent rien ; elles répondent en texte JSON,
si bien qu'un agent peut aussi les utiliser. Chaque ligne d'une réponse comporte un **`handle`** : l'identifiant de la partie (ou du lorebook, ou de l'entrée), qui
ne change pas lorsque des parties sont ajoutées, déplacées ou supprimées. Une partie est désignée par son identifiant, ou par sa **position** sur une branche, la première
partie de l'histoire étant `1` ; une branche, par l'identifiant d'une quelconque de ses parties, ou par son **numéro** à partir de `/list-branches` (les numéros suivent
la création des extrémités des branches, ils changent donc lorsqu'une branche est ajoutée ou supprimée). Les positions et les numéros sont plus faciles à saisir,
mais ce sont les identifiants qu'un agent doit utiliser, et les commandes qui modifient l'histoire n'acceptent que des identifiants. Sans branche indiquée, les commandes travaillent sur
la branche active. Les listes sont paginées avec `offset` et `limit`, les textes longs sont découpés en tranches (`offset`, `length`) et la réponse indique
la longueur totale. Comme pour les autres commandes, les options sont positionnelles : pour en définir une, indiquez aussi celles qui la précèdent.

Les commandes qui lisent les lorebooks (de `/list-lorebooks` à `/preview-lore-activation`) fonctionnent de la même manière et n'atteignent que les lorebooks du livre
ouvert : le lorebook racine et ses sous-livres. Un lorebook est désigné par son **identifiant** ou son **numéro** à partir de `/list-lorebooks` (la racine est `1`), une entrée par son
**identifiant** ou son **numéro dans le lorebook**, dans l'ordre du lorebook (la première entrée est `1`) ; les numéros changent lorsque des entrées ou des sous-livres sont
ajoutés ou supprimés. Sans lorebook indiqué, le lorebook racine est utilisé.
<a id="changing-the-story-and-the-lore"></a>

### Modifier l'histoire et le lore

Ces commandes modifient le livre ouvert (ou la copie de travail d'un agent, là où vont les changements d'un agent). Une partie, un lorebook ou une
entrée est toujours désigné par son **identifiant**, jamais par une position ou un numéro : ceux-ci bougent quand on ajoute ou supprime quelque chose, et une
position qui était juste au moment de la lecture peut désigner une autre partie au moment de l'écriture. Les options sont positionnelles, comme avant. Une
commande qui supprime du texte ou des données est `DESTRUCTIVE` et demande une confirmation (un agent est couvert par son mode destructif à la place) ;
ajouter et modifier ne le sont pas. Une modification de l'histoire peut rendre des résumés obsolètes (un résumé porte le hash de l'histoire
qu'il décrit) : la réponse les énumère et indique quoi faire, `/revalidate-summaries` s'ils sont toujours justes, `/regenerate-summary` sinon.

| Commande | Ce qu'elle fait |
|----------|-----------------|
| `/edit-part <part> <old> <new> [field]` | Remplace `old` par `new` dans le texte d'une partie ; `old` doit être trouvé exactement une fois, sinon rien ne change et l'erreur indique combien de fois il a été trouvé. `field` modifie plutôt les `instructions`, `scene`, `pov` ou `present` caractères du tour. |
| `/replace-part-text <part> <text> [field]` | Remplace tout le texte d'une partie. Demande confirmation. |
| `/append-to-part <part> <text> [separator]` | Ajoute du texte à la fin d'une partie, après une ligne vide, sauf si `separator` indique autre chose. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | Modifie ce dont une partie a été faite, ce qu'une nouvelle génération de cette partie réutilise ; un texte vide efface un champ, un champ que vous omettez reste tel quel. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | Écrit une nouvelle partie après la dernière partie de la branche active, ou après `parent` (une nouvelle branche) ; elle devient la fin de la branche active. |
| `/insert-part <text> <part> [before]` | Insère une nouvelle partie dans l'histoire juste après `part` (ou juste avant quand `before` vaut `true`). Tout ce qui suivait cet endroit, toutes branches comprises, suit désormais la nouvelle partie ; rien n'est supprimé ni refait, donc les autres parties gardent leurs résumés et leurs données et descendent d'une position. Les résumés qui couvraient cet endroit deviennent obsolètes (la réponse dit lesquels). À la fin de la branche, c'est la même chose que `/create-part`. |
| `/branch-part <part>` | Copie une partie (et son résumé) à côté d'elle, un nouveau swipe qui commence une branche, et fait de la copie la fin active. |
| `/delete-part <part>` | Supprime une partie et son résumé ; les parties qui la suivaient restent. Demande confirmation. |
| `/switch-branch <part>` | Fait de la branche passant par une partie la branche active. |
| `/set-summary <part> <text>` | Remplace le texte du résumé d'une partie. |
| `/remove-summary <part> [unwind]` | Retire le résumé d'une partie (`unwind` rétablit ce qu'un méta-résumé avait remplacé). Demande confirmation. |
| `/revalidate-summaries [part]` | Indique que les résumés obsolètes décrivent toujours l'histoire (tous ceux de la branche active, ou seulement ceux de cette partie). À n'utiliser qu'après vérification. |
| `/regenerate-summary <part>` | Fait refaire par le modèle le résumé d'une partie. Lent, consomme des jetons. |
| `/create-meta-summary <from> <to>` | Fait fusionner par le modèle en un seul les résumés de la partie `from` (la plus récente) jusqu'à `to`. Lent, consomme des jetons. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | Fait écrire par le modèle la partie suivante, comme le bouton **New turn**. Lent, consomme des jetons ; une seule génération par livre à la fois, les autres attendent. `profile` désigne l'un des profils de modèle d'un agent. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | Fait écrire par le modèle une autre version de la dernière partie d'une branche. Ce que vous omettez est repris de la partie. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | Fait réécrire par le modèle la dernière partie d'une branche, en remplaçant son texte. Demande confirmation. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | Fait réécrire par le modèle n'importe quelle partie à partir de vos instructions (voir [Redrafting a part](../books/story-editor.md#redrafting-a-part)) et remplace son texte. `prompt` est un prompt de réécriture à utiliser à la place de celui du livre, `profile` un profil de modèle d'un agent, `apply` `false` ne fait que renvoyer le texte. `DESTRUCTIVE` ; demande confirmation. Lent, consomme des jetons. |
| `/impersonate [instructions] [outline] [prompt]` | Fait rédiger par le modèle, à votre place, les instructions du tour suivant (voir [Drafting the instructions](../books/story-editor.md#drafting-the-instructions)) et renvoie le texte ; rien n'est modifié. `instructions` est le sujet de la partie (vide, l'histoire continue là où elle mène), `outline` un plan de l'histoire pour le modèle, `prompt` un prompt d'incarnation à utiliser à la place de celui du livre. Réservé à vous, dans la barre de commande : un [agent](../agents.md) ne l'a pas à sa disposition. Lent, consomme des jetons. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | Modifie les réglages descriptifs du livre ; seulement les valeurs que vous indiquez. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | Remplace les modèles de prompt du livre. Chacun est vérifié au préalable. `DESTRUCTIVE` : un mauvais modèle gâche toutes les générations suivantes. |
| `/set-book-tags [add] [remove]` | Ajoute et retire des étiquettes du livre (séparées par des virgules). |
| `/set-book-history-limit [maxVersions]` | Définit combien de versions d'une partie l'[historique](../books/version-history.md#how-many-versions-are-kept) du livre conserve (`0` n'en conserve aucune à partir de maintenant) ; sans nombre, le livre ne fixe aucune limite. Les limites des dossiers, de l'utilisateur et de l'administrateur continuent de s'appliquer. Ne supprime aucune version. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | Ajoute une entrée à un lorebook (la racine si aucun n'est indiqué ; un livre sans lorebook en reçoit un, du nom du livre). `keys` est une liste de mots-clés séparés par des virgules ; `filteringMode` est `KEYWORDS_OR` (par défaut), `KEYWORDS_AND`, `TEXT` ou `REGEX`. Un problème de modèle ou d'expression régulière est enregistré et signalé. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | Modifie les champs que vous indiquez. |
| `/delete-lore-entry <entry>` | Supprime une entrée. Demande confirmation. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | Définit le texte (et la note) d'une [section](../lorebooks/entries.md#sections) de l'entrée, une nouvelle section s'il n'y en a pas de ce nom (à `position`, en comptant à partir de 1 ; à la fin si elle est omise). |
| `/rename-lore-section <entry> <section> <name>` | Renomme une section. |
| `/delete-lore-section <entry> <section>` | Supprime une section. Demande confirmation. |
| `/move-lore-entry <entry> <lorebook>` | Déplace une entrée vers un autre lorebook du livre. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | Modifie les étiquettes et les étiquettes négatives d'une entrée (séparées par des virgules). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | Modifie le moment où une entrée est utilisée : `preventRecursion`, `recursionOnly` et `activationSummaries` (`true` / `false`), `activationContext` (`INSTRUCTIONS` ou `INCLUDE_PARTS`) avec `activationParts`, la plage de parties `fromMessage` / `toMessage` (0 supprime une limite) et le modèle `condition` (un texte vide le supprime). Une valeur donnée sous forme de texte vide reste telle quelle (sauf `condition`). |
| `/set-lore-short-version <entry> <text> [onMatch]` | Définit la [version courte](../lorebooks/entries.md#short-versions) d'une entrée ; un texte vide la désactive. `onMatch` : ce qui est envoyé quand le filtre correspond, `FULL` ou `SHORT`. |
| `/create-lorebook <name> [parent]` | Crée un lorebook qui est un sous-livre de `parent` (la racine si aucun n'est indiqué ; un livre sans lorebook en reçoit d'abord un). |
| `/set-lorebook <lorebook> [name] [enabled]` | Renomme un lorebook ou l'active ou le désactive. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | Modifie les lorebooks qu'un lorebook contient ; un lorebook ne peut pas se contenir lui-même. Pour un [agent](../agents.md), `/add-subbook` rétablit aussi un lorebook qu'il avait supprimé ou retiré de son parent auparavant (il le désigne par l'identifiant qu'il avait), avec ses entrées. |
| `/delete-lorebook <lorebook>` | Supprime un lorebook avec ses entrées (pas la racine). Demande confirmation. |
| `/copy-lore-entry <entry> [lorebook] [name]` | Fait une copie d'une entrée avec ses champs, ses étiquettes et les données des extensions, dans `lorebook` (le lorebook de l'entrée si aucun n'est indiqué) et sous le nom `name` (le même nom si aucun n'est indiqué). |
| `/merge-lore-entries <entry> <from> [payload]` | Fusionne l'entrée `from` dans `entry` et supprime `from` : `entry` garde son nom et ses réglages et reçoit les clés et les étiquettes des deux, ainsi que le texte `payload` (si aucun n'est indiqué, les deux textes l'un après l'autre). Les sections sont fusionnées par nom : une section de `from` qui manque à `entry` est ajoutée, le texte d'une section que les deux ont est joint (ou `payload`, pour la section *Unnamed*). Demande confirmation. |
| `/copy-lorebook <lorebook> [name] [parent]` | Crée un nouveau lorebook avec une copie de chaque entrée de `lorebook`, comme sous-livre de `parent` (la racine si aucun n'est indiqué). Les sous-livres de l'original deviennent des sous-livres de la copie, ils ne sont pas copiés. |
| `/merge-lorebooks <lorebook> <from>` | Déplace chaque entrée et chaque sous-livre de `from` dans `lorebook` et supprime `from` (pas la racine). Les entrées restent telles quelles ; fusionnez les doublons avec `/merge-lore-entries`. Demande confirmation. |
### Annotations

Les commandes qui lisent les [annotations](../books/annotations.md) (`/list-annotations`, `/get-annotation`) répondent en JSON, comme les autres commandes de lecture ;
une annotation est désignée par son **handle**, et une partie par son handle pour les commandes qui modifient quelque chose. Ces commandes ne modifient que les notes,
jamais l'histoire ; seule la suppression demande donc une confirmation. Un agent peut toutes les utiliser ; ses notes arrivent dans votre livre quand vous [relisez le résultat](../books/annotations.md#annotations-and-agents).

| Commande | Ce qu'elle fait |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | Ajoute une note à une partie. `quote` correspond aux mots du passage, copiés depuis la partie : la note se place sur ce passage et le suit quand le texte est modifié. Sans citation, ou avec une citation qui ne figure pas dans le texte, la note porte sur toute la partie (la réponse le précise). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | Modifie la note, le type ou le fait que le modèle reçoive la note ; un texte ou un type vide reste tel quel. |
| `/resolve-annotation <annotation> [status]` | Définit le statut : `resolved` (par défaut), `dismissed` ou `open`. |
| `/reattach-annotation <annotation> [quote]` | Déplace une note vers le passage que la citation trouve dans sa partie ; sans citation, la note porte sur toute la partie. |
| `/delete-annotation <annotation>` | Supprime une note (elle peut être restaurée depuis la corbeille). Demande confirmation d'abord. |
| `/scan-phrases [from to]` | Vérifie les parties de la branche active par rapport à la [liste de surveillance des expressions](../books/annotations.md) du livre et ajoute une note pour chaque nouvelle occurrence (sans modèle). Sans arguments, toute la branche ; avec deux parties, les parties de l'une à l'autre. Indique combien de notes ont été créées. |
| `/generate-annotation <part> [profile]` | Fait relire la partie par le modèle comme [Annoter avec l'IA](../books/annotations.md#letting-a-model-annotate) et ajoute tout ce qu'il trouve sous forme de notes (source *AI* ; une citation qui ne figure pas dans le texte donne une note portant sur toute la partie). Rien n'est demandé : les notes sont le seul changement, et elles peuvent être résolues, modifiées ou supprimées. La relecture se fait avec le modèle du livre ; un agent utilise son propre modèle quand *Écrire le livre avec le modèle de l'agent* est activé (comme pour les commandes du Lore Generator), `profile` étant un profil de modèle d'un agent. S'exécute seule, prend du temps, consomme des jetons. |

<a id="the-planner"></a>

### Le planificateur

Les commandes du [planificateur](../books/story-editor.md#the-planner-tab) du livre. Une scène est désignée par son **numéro** dans la liste (à partir de 1, `/get-planned-scenes`
les affiche) ; les numéros changent quand une scène est déplacée ou supprimée, relisez donc la liste après l'avoir modifiée. Elles ne modifient que le planificateur, jamais l'histoire. L'ajout,
le déplacement et le marquage d'une scène comme terminée ne demandent pas de confirmation ; modifier le texte d'une scène et en supprimer une sont des actions destructrices (on demande confirmation à un [agent](../agents.md) comme pour les autres
commandes destructrices).

| Commande | Ce qu'elle fait |
|---------|--------------|
| `/get-planned-scenes` | Les scènes avec leur numéro, titre, cadre de la scène, personnage POV, personnages présents, instructions et indication de leur achèvement. |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Ajoute une scène à la fin de la liste. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Modifie le titre et les détails fournis ; ce qui est omis reste tel quel, un texte vide l'efface. |
| `/set-planned-scene-done <scene> [done]` | Marque la scène comme écrite (`done` vaut `true` par défaut) ou non écrite. |
| `/move-planned-scene <scene> <to>` | Déplace la scène à la place `to` (1 est la première ; la dernière place si le nombre est trop grand). |
| `/delete-planned-scene <scene>` | Supprime la scène. |

Les commandes qui font écrire ou relire le modèle prennent du temps : `/generate-annotation` et les deux résumés affichent la fenêtre **Arrêter**,
`/next`, `/swipe` et `/regenerate` s'écrivent en flux continu dans l'histoire (voir [Les commandes qui prennent du temps](#commands-that-take-time)).

<a id="commands-that-come-with-extensions"></a>

## Commandes fournies par les extensions

Vous les voyez dans la liste tant que l'extension est chargée ; chacune est décrite dans la documentation de son extension.

| Commande | Extension | Ce qu'elle fait |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | Vos prompts de génération enregistrés, ou le texte de l'un d'eux. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | Génère le texte d'une entrée de lore avec le lore du lorebook, le compacte (sauf si `compact` vaut `false`) et le renvoie. Ne stocke rien. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | Compacte un texte généré en un texte d'entrée de lore dense et le renvoie. Ne stocke rien. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | Les catégories de noms inventés, et les noms de l'une d'elles. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | Les listes de noms réels, et des noms tirés de l'une d'elles. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | Les types de lieux réels, une recherche par nom, type et pays, les lieux autour d'un point, et la distance entre deux lieux. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | Les arcs et les chapitres du plan. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | Ajoutent, modifient, déplacent et suppriment un arc (`<arc>` est son numéro). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | La même chose pour les chapitres d'un arc. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | Les générateurs de l'onglet Arcs. Ils renvoient le résultat et ne l'ajoutent au plan qu'avec `save`. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | Les personnages du livre, et l'un d'eux avec sa note et ses relations. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | Ajoutent, modifient et suppriment un personnage. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | Les relations entre personnages. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | Les pages de notes du livre (sauf celles cachées aux assistants), l'une d'elles avec son texte et ses liens, et une recherche. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | Ajoutent, complètent, modifient, éditent et suppriment une page ; `note-text` est conçu pour la macro {%{`{{command::note-text::Title}}`}%}. |

Les commandes du Lore Generator, du Name generator, du Name provider et du Place provider ne font que lire : celles qui génèrent renvoient du texte et
vous laissent, ou laissent à l'agent qui les a appelées, le soin de le placer dans une entrée. Les commandes de l'Arc Outline et du
Character Tracker modifient aussi le plan et les personnages du livre ouvert ; seules leurs commandes `delete` sont destructrices. Les Story Notes
modifient aussi les pages du livre ouvert ; là, `update-note` et `edit-note` sont également destructrices, puisqu'elles remplacent du texte existant.

<a id="limits"></a>

## Limites

- La ligne de commande se trouve dans l'onglet de l'histoire de la disposition pour ordinateur. La [vue téléphone](../phone.md) ne l'a pas encore.
- Une commande s'exécute en tant que vous, dans votre session, et travaille avec le livre que vous avez ouvert.
