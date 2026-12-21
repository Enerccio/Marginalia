---
label: Entrées et activation
order: 90
---

# Entrées et activation

<a id="the-entry-list"></a>

## La liste des entrées

Chaque ligne de l'éditeur de lorebook correspond à une entrée :

| Colonne | |
|---|---|
| case à cocher | **Activé**. Les entrées désactivées ne sont jamais utilisées. |
| **Nom de l'entrée** | Le nom que vous donnez à l'entrée. Il n'est pas envoyé au modèle. |
| **Ordre** | Position de l'entrée dans le prompt, voir [Ordre et insertion](#order-and-insertion). Les nouvelles entrées reçoivent `100`. |
| **Mots-clés** | Les mots-clés qui activent l'entrée, voir [Mots-clés](#tags). |
| ⌄ | Affiche les détails de l'entrée. |
| agrandir | Ouvre l'entrée dans l'[éditeur plein écran](lorebooks.md#editing-in-full-screen) (sur ordinateur). |
| corbeille | Supprime l'entrée (après confirmation). |

**Ajouter une entrée**, dans la barre d'outils, ajoute une entrée d'ordre `100`. Les modifications sont enregistrées au fil de la saisie.

<a id="searching-and-deleting-many-entries"></a>

### Rechercher et supprimer plusieurs entrées

La zone de saisie avec la loupe, à côté des boutons, n'affiche que les entrées qui contiennent le texte dans leur nom, leur contenu, leur note ou
leur filtre (la casse n'a pas d'importance) ; videz-la pour les revoir toutes. Elle ne porte que sur les entrées du lorebook
sélectionné, pas sur les sous-lorebooks. Sur téléphone, la zone de saisie se trouve au-dessus de la liste.

À côté de cette zone, deux autres champs permettent de restreindre la liste. **Mots-clés** affiche les entrées qui ont le mot-clé choisi (il propose les mots-clés
qu'au moins une entrée du lorebook possède ; les mots-clés *négatifs* ne sont pas pris en compte). **Statut** affiche **Toutes**, **Activé**,
**Désactivées** ou **Constantes (sans clés)** : les entrées activées qui n'ont pas de filtre, et sont donc utilisées pour chaque partie.
La recherche, le mot-clé et le statut se combinent : une entrée doit satisfaire les trois. Sur téléphone, les deux champs se trouvent sous la
zone de recherche.

La colonne de cases à cocher, à gauche, sert à sélectionner des entrées (celle de l'en-tête sélectionne toutes les entrées affichées : une recherche suivie
d'un clic sur la case d'en-tête sélectionne donc les résultats). Dès qu'une sélection existe, **Supprimer la sélection** apparaît dans la barre d'outils avec le nombre
d'entrées ; une confirmation est demandée une seule fois, puis les entrées sont placées dans la [corbeille](../trash.md). La [modification en masse](lorebooks.md#mass-edit) a elle aussi un
bouton **Supprimer les éléments cochés**. Sur téléphone, le menu **⋮** des entrées propose **Select entries** : des cases à cocher apparaissent
devant les entrées, ainsi que **Supprimer la sélection** avec le nombre d'entrées cochées (chaque entrée y a également son propre bouton **Delete
entry**).


<a id="search-and-replace"></a>

## Rechercher et remplacer

**Rechercher et remplacer** (à droite de **Ajouter une entrée**) modifie d'un seul coup un mot, un nom ou une expression dans le nom, le texte et le commentaire de
toutes les entrées du lorebook. La fonction marche comme la [recherche et le remplacement dans l'histoire](../books/story-editor.md#search-and-replace),
sans les options propres aux résumés et aux branches : **Rechercher** dresse la liste des entrées contenant des occurrences (le tableau indique leur nom) et
montre ces occurrences telles qu'elles sont et telles qu'elles seront, **Remplacer** modifie les entrées. Elle propose les options **Rechercher par expression régulière** (voir [Expressions régulières](../regular-expressions.md)) et **Respecter la casse** (activée par défaut ; verrouillée tant que l'expression régulière est activée, celle-ci
pouvant utiliser `(?i)` pour ignorer la casse). Les entrées désactivées sont elles aussi examinées. Sur téléphone, le bouton (une icône à côté de la
case à cocher *Activé*) ouvre la même fenêtre, avec la disposition propre au téléphone.

![La fenêtre Rechercher et remplacer d'un lorebook, avec les occurrences d'une entrée dépliées](../../images/lorebook-search-replace.png)

La ligne de commande de l'éditeur d'histoire propose `/search-replace-lore-entries` pour le lorebook du livre ouvert, voir
[Commandes](../commands/index.md#commands-that-come-with-marginalia).

<a id="entry-details"></a>

## Détails d'une entrée

Le bouton ⌄ ouvre les détails :

![Une entrée avec ses détails](../../images/lorebook-entry.png)

| Champ | |
|---|---|
| **Contenu** | Le texte qui est placé dans le prompt. C'est un [modèle](#templates-in-entries) : il peut utiliser des variables et des macros. Il peut être divisé en [sections](#sections). |
| **Mode de filtrage** | **Mots-clés (n'importe lequel)**, **Mots-clés (tous)**, **Texte** ou **Expression régulière** : la façon dont *Texte/motif de filtrage* est comparé. |
| **Texte/motif de filtrage** | Le filtre, voir [Filtres](#filters). S'il est vide, il n'y a pas de filtre. |
| **Mode d'insertion** | **Dans le bloc de lore** ou **Avant le prompt utilisateur**, voir [Ordre et insertion](#order-and-insertion). |
| **Classification du contenu** | **Tout public**, **Adulte** ou **Explicite** : le degré d'explicitation de l'entrée dans son ensemble. Un modèle dont la limite est inférieure ne reçoit jamais l'entrée, voir [Classification des entrées et des sections](lorebooks.md#ratings-of-entries-and-sections). |
| **Activation Context** | L'endroit où le filtre est recherché : **Instructions** (la demande pour la partie, par défaut) ou **Instructions et parties de l'histoire**, voir [Chercher dans l'histoire](#looking-into-the-story). |
| **Parties** | Avec *Instructions et parties de l'histoire* : le nombre de parties les plus récentes de l'histoire examinées en même temps que la demande, 1 au minimum. |
| **Depuis le message** | L'entrée n'est utilisée qu'à partir de la partie portant ce numéro, voir [Limiter une entrée à certaines parties](#limiting-an-entry-to-some-parts). Vide : dès le début. |
| **Jusqu'au message** | L'entrée n'est utilisée que jusqu'à la partie portant ce numéro. Vide : jusqu'à la fin. |
| **Condition** | Un modèle qui doit donner une valeur vraie pour que l'entrée soit utilisée, voir [Une condition pour une entrée](#a-condition-for-an-entry). Vide : aucune condition. |
| **Mots-clés négatifs (exclusion)** | Les mots-clés qui désactivent l'entrée, voir [Mots-clés](#tags). |
| **Chercher aussi dans les résumés** | Si la case est cochée, le filtre est également recherché dans les [résumés](../books/summaries.md) de l'histoire jusqu'ici, ceux que la prochaine demande enverrait (un résumé qui ne correspond plus à son histoire est laissé de côté). Nécessite un filtre. |
| **Ne pas chercher d'autres entrées dans son contenu** | Si la case est cochée, les mots du contenu de cette entrée ne font jamais intervenir d'autres entrées, voir [Entrées appelées par d'autres entrées](#entries-brought-in-by-other-entries). |
| **Seulement via d'autres entrées** | Si la case est cochée, l'entrée n'est jamais utilisée à cause de la demande ou de l'histoire elle-même, mais seulement lorsque son filtre est trouvé dans le contenu d'une autre entrée utilisée, voir [Entrées appelées par d'autres entrées](#entries-brought-in-by-other-entries). |
| **Note** | Vos notes. Elles ne sont pas envoyées au modèle. Les entrées importées de SillyTavern y indiquent les réglages qui n'ont pas pu être importés. |

Rédigez le contenu tel que vous voulez que le modèle le lise : une description courte et factuelle donne les meilleurs résultats :

> **Capitaine Varro** - commandant de la garde du port d'Ostra, la cinquantaine, une cicatrice à la main gauche. Loyal au duc, se méfie
> de la guilde des mages. Parle par phrases courtes et sèches.

## Sections

Le contenu d'une entrée peut être divisé en **sections** nommées, chacune avec sa propre classification du contenu, par exemple *Unnamed*
(la description générale) et *Intime* (classée Explicite). Un modèle reçoit les sections que sa
[limite de classification du contenu](lorebooks.md#ratings-of-entries-and-sections) autorise, les unes à la suite des autres dans leur ordre, séparées par une ligne
vide ; le filtre de l'entrée et tout le reste s'appliquent au texte des sections que le modèle reçoit.

- **Ajouter une section**, au-dessus du contenu, divise celui-ci : le texte que vous aviez devient la section *Unnamed* et la nouvelle
  section s'ouvre.
- Lorsqu'il y a des sections, un onglet pour chacune figure au-dessus du contenu : cliquez sur l'un d'eux pour modifier son texte. À côté des onglets se trouvent son nom, sa
  **Classification du contenu** (vide : celle de l'entrée) et des boutons pour la déplacer vers l'avant ou vers l'arrière et pour la supprimer.
- Sans sections, une entrée a une seule section sans nom : son contenu ; supprimez des sections jusqu'à n'en garder qu'une et l'entrée redevient
  une entrée simple.

Les sections et la classification de l'entrée se modifient dans les détails de l'entrée dans la liste, dans l'
[éditeur plein écran](lorebooks.md#editing-in-full-screen) et dans la petite fenêtre de modification de
l'[onglet Lorebook de l'éditeur d'histoire](../books/story-editor.md), qui montre aussi chaque section sous son nom et sa classification.

![Les détails d'une entrée à deux sections : la seconde, Diary, classée Adulte, est ouverte](../../images/lorebook-entry-inline-sections.png)

![Une entrée avec une deuxième section, classée Adulte, dans la boîte de dialogue de modification de l'éditeur d'histoire](../../images/lorebook-entry-sections.png)
## Activation

Avant chaque partie générée, Marginalia passe en revue les entrées du lorebook du livre et de ses
[sous-lorebooks](lorebooks.md#sub-lorebooks). Une entrée est **activée** lorsque :

1. l'entrée est activée, et son lorebook aussi ;
2. la partie en cours d'écriture se trouve dans sa plage de parties, si elle en a une (**Depuis le message**, **Jusqu'au message**) ;
3. aucun de ses **negative tags** n'est un mot-clé du livre ;
4. elle n'a aucun **mot-clé**, ou au moins l'un d'eux est un mot-clé du livre ;
5. sa **condition**, si elle en a une, est vraie, voir [Une condition pour une entrée](#a-condition-for-an-entry) ;
6. elle n'a pas de **filtre**, ou le filtre correspond aux instructions de la partie (ou, avec **Activation Context** *Instructions et parties de l'histoire*, aux instructions et aux parties les plus récentes de l'histoire).

Toutes les conditions doivent être remplies. Une entrée sans mots-clés ni filtre est toujours active.

<a id="tags"></a>

### Mots-clés

Les mots-clés relient les entrées aux **mots-clés du livre** (définis dans l'onglet [About](../books/managing-books.md#the-about-tab) du livre).
Utilisez-les pour partager un même lorebook entre des livres qui ont besoin de parties différentes de celui-ci :

| Mots-clés de l'entrée | Negative tags | Active dans un livre ayant les mots-clés... |
|---|---|---|
| - | - | toujours |
| `winter` | - | `winter` |
| `winter`, `book-2` | - | `winter` **ou** `book-2` |
| - | `book-1` | tout sauf `book-1` |
| `winter` | `book-1` | `winter`, sauf s'il a aussi `book-1` |

Les mots-clés doivent correspondre exactement. Un negative tag l'emporte toujours sur un mot-clé.

Des mots-clés peuvent aussi être attribués à un lorebook entier (le champ **Mots-clés** du [lorebook](lorebooks.md) ; les lorebooks importés
depuis des fichiers peuvent en contenir). Ils comptent alors comme mots-clés de chacune de ses entrées.

<a id="filters"></a>

### Filtres

Un filtre n'active l'entrée que lorsque la **requête pour la partie** le mentionne. Il est comparé au
[prompt utilisateur](../books/prompts.md#user-prompt) de la partie tel qu'il est envoyé : le *Cadre de la scène*, le *Personnage du point de vue*,
les *Personnages présents* et les *Instructions* que vous avez saisis, insérés dans la formulation du modèle de prompt utilisateur.

| Mode | Correspond lorsque |
|---|---|
| **Mots-clés (n'importe lequel)** | Le filtre est une liste de mots-clés séparés par des virgules (`Varro, Ostra`) ; la requête en contient au moins un, sans tenir compte de la casse. Les espaces autour d'un mot-clé sont ignorés. |
| **Mots-clés (tous)** | La même liste, mais la requête doit contenir tous les mots-clés. |
| **Texte** | Le texte apparaît n'importe où dans la requête, sans tenir compte des majuscules et des minuscules. `varro` correspond à *Captain Varro*. |
| **Expression régulière** | L'[expression régulière](../regular-expressions.md#in-a-lorebook-entry-filter) correspond n'importe où dans la requête, sans tenir compte de la casse, même sur plusieurs lignes. |

Par exemple, l'expression régulière `\b(varro|captain)\b` correspond au mot entier *Varro* ou *Captain*, et
`varro.*(harbor|docks)` ne correspond que si Varro et le port ou les quais sont tous deux mentionnés, dans cet ordre.

!!!warning Par défaut, le filtre voit la requête, pas l'histoire
À moins que l'entrée ne cherche dans l'histoire (voir [Chercher dans l'histoire](#looking-into-the-story)), un filtre ne vérifie que les instructions de
la nouvelle partie, pas le texte des parties précédentes. Une entrée sur Varro est
activée lorsque Varro est mentionné dans la scène, les personnages ou les instructions de la partie que vous écrivez : ajoutez-le
aux *Personnages présents* lorsqu'il est dans la scène.

La requête contient aussi le texte du modèle de prompt utilisateur lui-même. Un filtre portant sur un mot que le modèle utilise
(le modèle par défaut mentionne *characters*, *plot*, *tone*...) est toujours actif.
!!!

Une expression régulière non valide ne correspond jamais ; l'entrée reste inactive.

Combinez des mots-clés et un filtre lorsqu'une entrée ne doit servir que dans certains livres, et seulement quand elle y est pertinente.

<a id="looking-into-the-story"></a>

### Chercher dans l'histoire

Par défaut, le filtre n'est cherché que dans la requête pour la partie : une entrée sur le dragon est donc utilisée quand *vous*
mentionnez le dragon. Lorsque c'est l'histoire qui doit maintenir l'entrée en jeu (le dragon était dans la dernière partie, votre nouvelle instruction
dit seulement « il s'envole »), réglez **Activation Context** de l'entrée sur **Instructions et parties de l'histoire** et **Parties**
sur le nombre de parties les plus récentes à parcourir en plus de la requête (`1` désigne la partie précédant celle en cours d'écriture, `2` les deux
qui la précèdent...).

- Le filtre est cherché dans le texte de ces parties et dans la requête à la fois, les mots-clés de **Mots-clés (tous)** peuvent donc être répartis
  entre elles. La requête compte toujours.
- Seul le texte des parties est parcouru, pas leurs résumés, et uniquement les parties de la branche que vous écrivez (un swipe ou
  une régénération ne parcourt pas la partie qu'il remplace).
- Une histoire plus courte que **Parties** est parcourue en entier. Marginalia ne lit que le nombre de parties dont les entrées activées ont besoin,
  si bien qu'un lorebook sans entrées de ce genre ne touche pas du tout à l'histoire.
- Les entrées amenées par [d'autres entrées](#entries-brought-in-by-other-entries) ne sont pas cherchées dans l'histoire, seulement dans le
  contenu des entrées qui ont été utilisées.

<a id="limiting-an-entry-to-some-parts"></a>

### Limiter une entrée à certaines parties

Certains éléments de l'univers ne sont vrais que pour une portion de l'histoire : le déguisement d'un personnage qui est découvert au chapitre 5, les rumeurs
avant que la guerre n'éclate. Remplissez **Depuis le message** et/ou **Jusqu'au message** avec les numéros des parties, tels que le plan de l'histoire
les numérote (la première partie est `1` ; les deux numéros sont inclus). L'entrée n'est alors utilisée que lorsque la partie en cours d'écriture a
un numéro compris dans la plage, quoi que dise son filtre : une entrée sans filtre n'est constante qu'à l'intérieur de la plage.

- Un champ vide n'impose aucune limite : seul **Depuis le message** `10` signifie « à partir de la partie 10 », seul **Jusqu'au message** `4` signifie « jusqu'à la partie 4 ».
- La partie en cours d'écriture est celle qui suit la dernière partie de la branche (une histoire de 9 parties écrit la partie `10`). Un swipe ou une
  régénération écrit la partie qu'il remplace.
- Les parties sans texte comptent aussi, comme dans le plan. Supprimer ou insérer des parties décale les numéros.
- Si **Depuis le message** est supérieur à **Jusqu'au message**, l'entrée n'est jamais utilisée.
- Une entrée hors de sa plage n'est pas non plus amenée par [d'autres entrées](#entries-brought-in-by-other-entries).
- L'extension [Lorebook VCS](../extensions/index.md) conserve la plage dans les versions d'une entrée ; l'importation, l'exportation et le clonage d'un
  lorebook la conservent.

<a id="a-condition-for-an-entry"></a>

### Une condition pour une entrée

La **Condition** est un modèle, écrit comme le [contenu d'une entrée](#templates-in-entries), que Marginalia évalue avant
chaque partie. L'entrée n'est utilisée que si le résultat est **vrai** : tout sauf un résultat vide, `0`, `false`, `no` et `off`
(quelle que soit la casse). Elle voit les mêmes choses que le contenu : le personnage du point de vue, les personnages présents, la scène, les
instructions du tour, l'histoire jusqu'ici et les variables.

![Une entrée avec une condition : l'entrée n'est utilisée que lorsque Tomáš est le point de vue et que Mizuki est présente](../../images/lorebook-condition.png)

| Condition | L'entrée est utilisée lorsque |
|---|---|
| `{%{{{#if presentCharacters}}yes{{/if}}}%}` | le tour a des personnages présents |
| `{%{{{eval::povCharacter == "Fiora"}}}%}` | le point de vue est Fiora (voir [Expressions](../templates/macros.md#expressions)) |
| `{%{{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}}%}` | Fiora est le point de vue et Mara est présente |
| `{%{{{getvar::revealed}}}%}` | la variable `revealed` a une valeur (définie par une partie précédente, voir [Référence des macros](../templates/macros.md#variables)) |
| `{%{{{command::authors-note}}}%}` | la [commande](../commands/index.md) répond quelque chose (seule une commande conçue pour les macros peut être utilisée) |

Fonctionnement :

- Elle est vérifiée après l'interrupteur d'activation, la plage de parties et les mots-clés, et **avant le filtre** : une entrée dont la condition est
  fausse n'est pas utilisée même si son filtre correspond, et elle n'est pas non plus amenée par [d'autres entrées](#entries-brought-in-by-other-entries).
- Une condition **qu'il est impossible d'évaluer** compte comme fausse, et l'[aperçu](#preview-activation) indique pourquoi : ce n'est pas un modèle valide,
  elle utilise un nom qui n'existe pas (une faute de frappe), une commande qui n'existe pas ou n'est pas conçue pour les macros, ou le temps est écoulé.
  Le champ devient rouge dans les deux premiers cas pendant que vous tapez.
- Elle ne fait que lire. Un `{%{{{setvar}}}%}` dans une condition ne change rien, ni pour le prompt ni pour les autres entrées, et les commandes sont
  celles qui ne font que lire.
- Elle est évaluée une seule fois par entrée et par partie, si bien que `{%{{{random::yes::no}}}%}` ne change pas d'avis entre la première passe et
  les passes de la profondeur d'analyse.
- L'[aperçu](#preview-activation) nomme les entrées dont la condition est fausse : *Non utilisée : la condition est fausse*.

  ![L'aperçu de l'activation : l'entrée de Mizuki n'est pas utilisée parce que sa condition est fausse](../../images/lorebook-condition-preview.png)
- Toutes les conditions d'une partie se partagent **60 secondes**. Lorsqu'elles sont épuisées, les conditions restantes comptent comme fausses
  (*condition failed*, timeout). Une condition en cours d'évaluation n'est pas interrompue, le temps est vérifié avant la suivante.
- L'importation et l'exportation de lorebooks, le clonage et l'extension Lorebook VCS conservent la condition.

<a id="entries-brought-in-by-other-entries"></a>

### Entrées amenées par d'autres entrées

Normalement, seule la requête pour la partie active des entrées. Avec une **profondeur d'analyse** (le champ du
[lorebook](lorebooks.md#the-lorebook-editor) ; `0`, la valeur par défaut, désactive cette fonction), le contenu des entrées qui
ont été activées est parcouru à la recherche des filtres des entrées qui ne l'ont pas été, comme s'il faisait partie de la requête. Une entrée dont
le filtre y est trouvé est activée elle aussi. C'est la **passe 1** ; le contenu des entrées qu'elle a activées est parcouru à la passe 2,
et ainsi de suite, avec autant de passes que l'indique la profondeur d'analyse (5 au maximum).

Par exemple, avec une profondeur d'analyse de `1`, une entrée *Captain Varro* (filtre `varro`) est activée par la requête, et son contenu
dit « ...serves the Duke of Ostra ». Une entrée *Ostra* (filtre `ostra`) est alors activée elle aussi, bien que la requête ne
mentionne jamais la ville. Avec une profondeur d'analyse de `2`, l'entrée *Ostra* amènerait à son tour une entrée sur le port qu'elle mentionne.

- Seuls les **filtres** comptent : une entrée déjà utilisée parce qu'elle n'a pas de filtre n'a besoin de rien, et une entrée
  désactivée, ou exclue par ses mots-clés, n'est pas amenée.
- Le contenu parcouru est le texte de l'entrée tel qu'il est écrit, les modèles qu'il contient ne sont pas exécutés.
- La **profondeur d'analyse** du lorebook que le **livre utilise** vaut pour ses propres entrées et pour les entrées de ses sous-lorebooks. Un
  sous-lorebook peut avoir sa propre profondeur (**Profondeur d'analyse comme sous-lorebook** dans ses paramètres ; vide : celle du lorebook que le livre
  utilise) : ses entrées ne sont alors trouvées par le contenu d'autres entrées que dans les passes allant jusqu'à cette profondeur, `0` signifiant jamais. Le nombre de passes effectuées
  correspond à la plus grande profondeur. Le champ d'un sous-lorebook ne compte que tant qu'il est un sous-lorebook ; lorsqu'un livre l'utilise
  directement, c'est sa **Profondeur d'analyse** normale qui compte.
- Une entrée dont la case **Ne pas chercher d'autres entrées dans son contenu** est cochée peut être activée, mais elle n'en amène aucune.
- Une entrée dont la case **Seulement via d'autres entrées** est cochée n'est jamais trouvée par la requête : elle n'est utilisée que lorsque le contenu d'une entrée
  utilisée contient son filtre. Sans profondeur d'analyse, ou sans filtre, elle n'est jamais utilisée ; l'[aperçu](#preview-activation) indique
  *Non utilisée : utilisée seulement via le contenu d'autres entrées*.
- L'ordre dans le prompt ne dépend pas de la façon dont une entrée a été trouvée, voir [Ordre et insertion](#order-and-insertion).
- Les extensions qui modifient les entrées utilisées (voir [Extensions](../extensions/index.md)) sont également consultées pour les entrées
  amenées par d'autres.
<a id="preview-activation"></a>

## Aperçu de l'activation

**Aperçu de l'activation** (le bouton avec l'œil dans la barre d'outils de l'éditeur de lorebook, et sur téléphone à côté du bouton de recherche et remplacement) répond à la question « quelles entrées seraient utilisées pour ce texte ? » sans rien générer. Saisissez le texte de la demande dans **Texte du tour** (la scène, les personnages et les instructions, tels que vous les saisiriez) et le tableau liste toutes les entrées du lorebook et de ses sous-lorebooks, dans l'ordre où elles sont utilisées :

- une coche verte pour les entrées qui seraient utilisées et une marque grise pour les autres ;
- le lorebook de l'entrée, son **Ordre**, la **Passe** (vide pour les entrées activées par le texte, `1`, `2`... pour les entrées amenées par [d'autres entrées](#entries-brought-in-by-other-entries)) ;
- la **Raison** : aucun filtre, filtre trouvé dans le texte, filtre trouvé dans le contenu d'une autre entrée (avec le filtre et l'entrée), ou pourquoi elle n'est pas utilisée : désactivée, la partie est hors de sa plage, un mot-clé négatif du livre, le livre n'a pas un des mots-clés de l'entrée, la condition est fausse ou n'a pas pu être évaluée, le filtre n'a pas été trouvé.

Les mots-clés comptent aussi : choisissez un livre dans **Mots-clés du livre** pour utiliser les siens (sans livre, aucun mot-clé ne compte). Ce livre fournit également les parties de son histoire aux entrées qui [regardent dans l'histoire](#looking-into-the-story) (sans lui, elles ne cherchent que dans le texte) et le numéro de la prochaine partie aux entrées [limitées à certaines parties](#limiting-an-entry-to-some-parts) (sans lui, leur plage n'est pas vérifiée).
Le texte que vous saisissez tient lieu d'instructions du tour pour les [conditions](#a-condition-for-an-entry) ; avec un livre, ses variables ainsi que le point de vue, les personnages présents et la scène de sa dernière partie sont également utilisés (les commandes d'une condition ne sont pas exécutées dans l'aperçu). Sous le texte, une ligne indique combien d'entrées seraient utilisées et environ combien de tokens de lore cela représente. La profondeur d'analyse du lorebook est appliquée.

Dans l'[éditeur en plein écran](lorebooks.md#editing-in-full-screen), l'œil figure aussi sur la ligne du nom de chaque onglet d'entrée : l'aperçu s'ouvre pour cette entrée, sa ligne est sélectionnée et une ligne au-dessus du tableau indique si elle serait utilisée et pourquoi, ce qui évolue à mesure que vous tapez. Modifiez le filtre dans l'onglet, puis appuyez sur **Actualiser** dans l'aperçu pour voir l'effet.

![Aperçu de l'activation d'un lorebook](../../images/lorebook-preview-activation.png)

**Limite de classification du contenu** montre ce que reçoit un modèle soumis à cette limite : les entrées et les sections qui la dépassent sont écartées, comme lors d'une génération avec ce modèle. Vide : aucune limite.

L'aperçu n'applique que les règles de Marginalia : le texte est celui que vous saisissez (sans le modèle de prompt utilisateur qui l'entoure), et ce qu'une [extension](../extensions/index.md) modifie pendant la génération d'une partie n'en fait pas partie.

<a id="order-and-insertion"></a>

## Ordre et insertion

Les entrées activées sont placées dans le prompt, triées par **Ordre**, de la plus petite valeur à la plus grande. Les entrées de même ordre conservent leur ordre de création. Les entrées de tous les lorebooks inclus sont triées ensemble.

Le **Mode d'insertion** détermine où va une entrée :

| Mode | Emplacement |
|---|---|
| **Dans le bloc de lore** | Dans le bloc `{%{{{backgroundLore}}}%}` du [modèle principal](../books/prompts.md#master-template) - *World & lore context* dans le modèle par défaut, dans le message système. À utiliser pour les connaissances de fond. |
| **Avant le prompt utilisateur** | Juste avant la demande de la partie, à la fin du prompt. C'est là que le modèle y prête le plus attention. À utiliser avec parcimonie, pour ce qui doit influencer précisément cette partie (l'état actuel d'un personnage, une règle pour la scène). |

Les entrées sont séparées par une ligne vide. Le lore compte dans la [limite de contexte](../protocols.md#limits) ; avec beaucoup d'entrées longues, une moins grande partie de l'histoire tient dans le prompt.

<a id="templates-in-entries"></a>

## Modèles dans les entrées

Le contenu d'une entrée est un modèle, comme les [prompts du livre](../books/prompts.md#templates). Il peut utiliser :

| Variable | |
|---|---|
| `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` | Les instructions pour la partie. |
| `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` | Les réglages narratifs du livre. |

et toutes les [macros](../templates/macros.md). Par exemple, une entrée qui s'adapte au personnage dont on adopte le point de vue :

{%{
```handlebars
Varro {{#povCharacter}}is seen through the eyes of {{.}}: {{/povCharacter}}a stern, scarred officer.
```
}%}

Toutes les entrées activées d'une même partie partagent leurs variables dans l'ordre d'activation : une entrée peut, avec `setvar`, définir une valeur que les entrées placées plus loin dans l'ordre (et le modèle principal) lisent avec `getvar`.

Une erreur de syntaxe dans le contenu est signalée sous le champ. L'entrée est tout de même enregistrée ; tant que l'erreur n'est pas corrigée, son contenu est utilisé comme du texte brut, sans traitement du modèle.

<a id="tips"></a>

## Conseils

- Rédigez des entrées courtes et factuelles ; le modèle n'a pas besoin de prose, il a besoin de faits.
- Une entrée par personnage, lieu ou concept, pour que chacune puisse être activée séparément.
- Utilisez des entrées toujours actives pour le cœur de l'univers, des filtres pour les personnages et les lieux, et des mots-clés pour partager un lorebook entre plusieurs livres.
- Vérifiez ce qui a été activé avec **Afficher le prompt** sur une partie générée, ou essayez un texte avant d'écrire avec l'[Aperçu de l'activation](#preview-activation).
- Utilisez la profondeur d'analyse avec parcimonie : une seule passe suffit pour la plupart des livres, et chaque passe peut amener plus de lore que vous ne le souhaitiez.
