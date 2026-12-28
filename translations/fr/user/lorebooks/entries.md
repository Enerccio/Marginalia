---
label: Entrées et activation
order: 90
---

# Entrées et activation

<a id="the-entry-list"></a>

## La liste des entrées

Chaque ligne de l'éditeur de lorebook est une entrée :

| Colonne | |
|---|---|
| case à cocher | **Activé**. Les entrées désactivées ne sont jamais utilisées. |
| **Nom de l'entrée** | Le nom que vous donnez à l'entrée. Il n'est pas envoyé au modèle. |
| **Ordre** | Position de l'entrée dans le prompt, voir [Ordre et insertion](#order-and-insertion). Les nouvelles entrées reçoivent `100`. |
| **Mots-clés** | Les mots-clés qui activent l'entrée, voir [Mots-clés](#tags). |
| ⌄ | Affiche les détails de l'entrée. |
| expand | Ouvre l'entrée dans l'[éditeur plein écran](lorebooks.md#editing-in-full-screen) (ordinateur). |
| trash | Supprime l'entrée (après confirmation). |

**Ajouter une entrée** dans la barre d'outils ajoute une entrée avec l'ordre `100`. Les modifications sont enregistrées au fur et à mesure que vous écrivez.

<a id="searching-and-deleting-many-entries"></a>

### Chercher et supprimer plusieurs entrées à la fois

La zone avec la loupe, à côté des boutons, n'affiche que les entrées dont le nom, le contenu, la note ou le
filtre contiennent le texte saisi (la casse n'a pas d'importance) ; videz-la pour revoir toutes les entrées. Elle ne regarde que les entrées du
lorebook sélectionné, pas celles des sous-lorebooks. Sur téléphone, la zone se trouve au-dessus de la liste.

À côté de cette zone, deux autres zones limitent la liste. **Mots-clés** affiche les entrées qui ont le mot-clé (elle liste les mots-clés que
possède au moins une entrée du lorebook ; les mots-clés *négatifs* ne sont pas pris en compte). **Statut** affiche **Toutes**, **Activé**,
**Désactivées** ou **Constantes (sans clés)** - les entrées activées et sans filtre, qui sont donc utilisées pour chaque partie.
La recherche, le mot-clé et le statut se combinent : une entrée doit satisfaire les trois. Sur téléphone, les deux zones se trouvent sous la
zone de recherche.

La colonne de cases à cocher, à gauche, sert à sélectionner des entrées (celle de l'en-tête sélectionne toutes les entrées affichées : une recherche suivie de
la case de l'en-tête sélectionne donc les résultats). Quand une sélection existe, **Supprimer la sélection** apparaît dans la barre d'outils avec le nombre
d'entrées ; une confirmation est demandée une fois, puis les entrées sont déplacées dans la [corbeille](../trash.md). L'[édition en masse](lorebooks.md#mass-edit) a aussi un
bouton **Supprimer la sélection**. Sur téléphone, le menu **⋮** des entrées propose **Select entries** : des cases à cocher apparaissent devant
les entrées, et **Supprimer la sélection** apparaît avec le nombre d'entrées cochées (chaque entrée y a aussi son propre bouton **Delete
entry**).


<a id="search-and-replace"></a>

## Rechercher et remplacer

**Rechercher et remplacer** (à droite de **Ajouter une entrée**) change un mot, un nom ou une expression dans le nom, le texte et le commentaire de
toutes les entrées du lorebook en une seule fois. Cela fonctionne comme la [recherche et remplacement de l'histoire](../books/story-editor.md#search-and-replace),
sans les options pour les résumés et les branches : **Rechercher** liste les entrées contenant des correspondances (le tableau montre leurs noms) et
les correspondances qu'elles contiennent, telles qu'elles sont et telles qu'elles seront, **Remplacer** modifie les entrées. Les options sont **Rechercher par expression régulière** (voir [Expressions régulières](../regular-expressions.md)) et **Respecter la casse** (activée par défaut ; verrouillée tant que l'expression régulière est activée, qui
peut utiliser `(?i)` pour ignorer la casse). Les entrées désactivées sont aussi parcourues. Sur téléphone, le bouton (une icône à côté de la case
*Activé*) ouvre la même fenêtre dans la présentation pour téléphone.

![La fenêtre Rechercher et remplacer d'un lorebook, avec les correspondances d'une entrée ouvertes](../../images/lorebook-search-replace.png)

La ligne de commande de l'éditeur d'histoire propose `/search-replace-lore-entries` pour le lorebook du livre ouvert, voir
[Commandes](../commands/index.md#commands-that-come-with-marginalia).

<a id="entry-details"></a>

## Détails d'une entrée

Le bouton ⌄ ouvre les détails :

![Une entrée avec ses détails](../../images/lorebook-entry.png)

| Champ | |
|---|---|
| **Contenu** | Le texte qui est placé dans le prompt. C'est un [modèle](#templates-in-entries) : il peut utiliser des variables et des macros. Il peut être découpé en [sections](#sections). |
| **Version courte** | Quelques lignes que le modèle reçoit à la place du contenu tant qu'il n'a pas besoin de l'entrée entière, voir [Versions courtes](#short-versions). |
| **Mode de filtrage** | **Mots-clés (n'importe lequel)**, **Mots-clés (tous)**, **Texte** ou **Expression régulière** : la manière dont *Texte/motif de filtrage* est comparé. |
| **Texte/motif de filtrage** | Le filtre, voir [Filtres](#filters). Vide : pas de filtre. |
| **Mode d'insertion** | **Dans le bloc de lore** ou **Avant le prompt utilisateur**, voir [Ordre et insertion](#order-and-insertion). |
| **Classification du contenu** | **Tout public**, **Adulte** ou **Explicite** : le degré d'explicité de l'entrée entière. Un modèle dont la limite est plus basse ne reçoit jamais l'entrée, voir [Classification des entrées et des sections](lorebooks.md#ratings-of-entries-and-sections). |
| **Activation Context** | L'endroit où le filtre est recherché : **Instructions** (la demande pour la partie, par défaut) ou **Instructions et parties de l'histoire**, voir [Chercher dans l'histoire](#looking-into-the-story). |
| **Parties** | Avec *Instructions et parties de l'histoire* : le nombre des parties les plus récentes de l'histoire qui sont parcourues avec la demande, au moins 1. |
| **Depuis le message** | L'entrée n'est utilisée qu'à partir de la partie portant ce numéro, voir [Limiter une entrée à certaines parties](#limiting-an-entry-to-some-parts). Vide : dès le début. |
| **Jusqu'au message** | L'entrée n'est utilisée que jusqu'à la partie portant ce numéro. Vide : jusqu'à la fin. |
| **Condition** | Un modèle qui doit donner une valeur vraie pour que l'entrée soit utilisée, voir [Une condition pour une entrée](#a-condition-for-an-entry). Vide : pas de condition. |
| **Mots-clés négatifs (exclusion)** | Les mots-clés qui désactivent l'entrée, voir [Mots-clés](#tags). |
| **Chercher aussi dans les résumés** | Si la case est cochée, le filtre est aussi recherché dans les [résumés](../books/summaries.md) de l'histoire jusqu'ici, ceux que la prochaine requête enverrait (un résumé qui ne correspond plus à son histoire est écarté). Nécessite un filtre. |
| **Ne pas chercher d'autres entrées dans son contenu** | Si la case est cochée, les mots du contenu de cette entrée n'appellent jamais d'autres entrées, voir [Entrées appelées par d'autres entrées](#entries-brought-in-by-other-entries). |
| **Seulement via d'autres entrées** | Si la case est cochée, l'entrée n'est jamais utilisée à cause de la demande ou de l'histoire elle-même ; seulement quand son filtre se trouve dans le contenu d'une autre entrée utilisée, voir [Entrées appelées par d'autres entrées](#entries-brought-in-by-other-entries). |
| **Note** | Vos notes. Elles ne sont pas envoyées au modèle. Les entrées importées de SillyTavern y listent les réglages qui n'ont pas pu être importés ici. |

Rédigez le contenu tel que vous voulez que le modèle le lise - une description courte et factuelle fonctionne le mieux :

> **Capitaine Varro** - commandant de la garde du port d'Ostra, la cinquantaine, main gauche balafrée. Loyal envers le duc, se méfie
> de la guilde des mages. Parle par phrases brèves et sèches.

## Sections

Le contenu d'une entrée peut être découpé en **sections** nommées, chacune avec sa propre classification du contenu, par exemple *Unnamed*
(la description générale) et *Intimate* (classée Explicite). Un modèle reçoit les sections que sa
[limite de classification du contenu](lorebooks.md#ratings-of-entries-and-sections) permet, l'une après l'autre dans leur ordre, séparées par une ligne
vide ; le filtre de l'entrée et tout le reste s'appliquent au texte des sections que le modèle reçoit.

- **Ajouter une section** au-dessus du contenu découpe le contenu : le texte que vous aviez devient la section *Unnamed* et la nouvelle
  section est ouverte.
- Avec des sections, un onglet pour chacune se trouve au-dessus du contenu : cliquez sur l'un d'eux pour modifier son texte. À côté des onglets se trouvent son nom, sa
  **Classification du contenu** (vide : la classification de l'entrée), des boutons pour la déplacer plus tôt ou plus tard et pour la supprimer.
- Sans sections, une entrée a une seule section sans nom, son contenu ; supprimez les sections jusqu'à n'en garder qu'une et l'entrée redevient
  simple.

Les sections et la classification de l'entrée se modifient dans les détails de l'entrée dans la liste, dans l'
[éditeur plein écran](lorebooks.md#editing-in-full-screen) et dans la petite fenêtre de modification de l'
[onglet Lorebook de l'éditeur d'histoire](../books/story-editor.md), qui montre aussi chaque section avec son nom et sa classification.

![Les détails d'une entrée avec deux sections : la seconde, Diary, classée Adulte, est ouverte](../../images/lorebook-entry-inline-sections.png)

![Une entrée avec une seconde section, classée Adulte, dans la fenêtre de modification de l'éditeur d'histoire](../../images/lorebook-entry-sections.png)
<a id="short-versions"></a>

## Versions courtes

Un filtre économise des tokens en laissant une entrée de côté, mais le modèle ne sait alors plus du tout que le personnage ou le lieu existe.
Avec une **version courte**, il le sait toujours : il reçoit quelques lignes à la place de l'entrée, et ouvre lui-même l'entrée complète quand
la partie qu'il s'apprête à écrire en a besoin.

Cochez **Version courte** sous le contenu et rédigez une à trois phrases : de qui ou de quoi il s'agit, ce qu'il ne faut pas se tromper (par exemple si un personnage est vivant, qui il est pour les autres), et ce que contient l'entrée complète. Par exemple :

> Mara Venn, 41 ans, pilote du port de Saltmere, sœur d'Osric. Vivante. L'entrée complète décrit son apparence, sa manière de parler et son secret.

- **Écrire avec le modèle** rédige le texte à partir du contenu, avec un modèle que vous choisissez. Relisez-le, modifiez-le, puis appuyez sur **Use this
  text**. Les sections classées au-dessus de l'entrée ne sont pas lues pour cela, car quiconque reçoit l'entrée reçoit la version courte.
- **Quand le filtre correspond** indique ce qui est envoyé dans ce cas : **Envoyer l'entrée complète** (par défaut) ou **Envoyer la version courte**.
- Sous le texte, vous voyez combien de tokens occupent la version courte et combien occupe le contenu.
- Si vous modifiez ensuite le contenu, une note signale que l'entrée a changé depuis la rédaction de la version courte. Réécrivez-la, ou
  appuyez sur **Toujours valable**.

![La version courte d'une entrée dont le contenu a été modifié après coup](../../images/lorebook-short-version.png)

![Une version courte rédigée par le modèle](../../images/lorebook-short-version-dialog.png)

Ce que le prompt d'une partie reçoit d'une entrée dotée d'une version courte :

| L'entrée | Le prompt reçoit |
|---|---|
| Son filtre correspond | L'entrée complète, ou la version courte si vous l'avez choisie |
| Son filtre ne correspond pas | La version courte |
| N'a pas de filtre | La version courte |
| Est désactivée, ou exclue par ses tags, sa condition, sa plage de parties ou sa classification de contenu | Rien |

Le modèle ouvre les entrées au moyen d'une fonction : il lui faut donc un modèle capable d'appeler des fonctions ; les autres écrivent avec les versions courtes. La fonction n'est
proposée que si le prompt contient une entrée en version courte, et une partie du contexte (au plus un dixième) est laissée libre pour ce que le modèle ouvre.
Un petit modèle peut oublier d'ouvrir les entrées dont il a besoin, ou en ouvrir trop : désactivez les versions courtes pour lui.
[**Utilisation du lore**](../books/story-editor.md#which-lore-entries-were-used) montre quelles entrées ont été envoyées en version courte et lesquelles le modèle a ouvertes.

Les versions courtes servent à écrire les parties de l'histoire. L'annotation, la réécriture, les résumés, les agents et les extensions reçoivent le texte complet des
entrées utilisées.
## Activation

Avant chaque partie générée, Marginalia passe en revue les entrées du lorebook du livre et celles de ses
[sous-lorebooks](lorebooks.md#sub-lorebooks). Une entrée est **activée** lorsque :

1. l'entrée est activée, ainsi que son lorebook ;
2. la partie en cours d'écriture se trouve dans sa plage de parties, si elle en a une (**Depuis le message**, **Jusqu'au message**) ;
3. aucun de ses **mots-clés négatifs** n'est un mot-clé du livre ;
4. elle n'a aucun **mot-clé**, ou au moins l'un d'eux est un mot-clé du livre ;
5. sa **condition**, si elle en a une, est vraie, voir [Une condition pour une entrée](#a-condition-for-an-entry) ;
6. elle n'a pas de **filtre**, ou le filtre correspond aux instructions de la partie (ou, avec **Activation Context** *Instructions et parties de l'histoire*, aux instructions et aux dernières parties de l'histoire).

Toutes les conditions doivent être réunies. Une entrée sans mots-clés ni filtre est toujours active.

<a id="tags"></a>

### Mots-clés

Les mots-clés relient les entrées aux **mots-clés du livre** (définis dans l'onglet [About](../books/managing-books.md#the-about-tab) du livre).
Ils permettent de partager un même lorebook entre des livres qui n'ont pas besoin des mêmes parties :

| Mots-clés de l'entrée | Mots-clés négatifs | Active dans un livre dont les mots-clés sont... |
|---|---|---|
| - | - | toujours |
| `winter` | - | `winter` |
| `winter`, `book-2` | - | `winter` **ou** `book-2` |
| - | `book-1` | tout sauf `book-1` |
| `winter` | `book-1` | `winter`, sauf s'il porte aussi `book-1` |

Les mots-clés doivent correspondre exactement. Un mot-clé négatif l'emporte toujours sur un mot-clé.

Des mots-clés peuvent aussi être attribués à un lorebook entier (le champ **Mots-clés** du [lorebook](lorebooks.md) ; les lorebooks importés
depuis des fichiers peuvent en porter). Ils comptent alors comme des mots-clés de chacune de ses entrées.

<a id="filters"></a>

### Filtres

Un filtre n'active l'entrée que si la **demande pour la partie** la mentionne. Il est comparé au
[prompt utilisateur](../books/prompts.md#user-prompt) de la partie tel qu'il est envoyé : le *Cadre de la scène*, le *Personnage du point de vue*, les
*Personnages présents* et les *Instructions* que vous avez saisis, insérés dans la formulation du modèle de prompt utilisateur.

| Mode | Correspond lorsque |
|---|---|
| **Mots-clés (n'importe lequel)** | Le filtre est une liste de mots-clés séparés par des virgules (`Varro, Ostra`) ; la demande contient au moins l'un d'eux, sans tenir compte de la casse. Les espaces autour d'un mot-clé sont ignorés. |
| **Mots-clés (tous)** | La même liste, mais la demande doit contenir tous les mots-clés. |
| **Texte** | Le texte apparaît n'importe où dans la demande, sans tenir compte des majuscules et des minuscules. `varro` correspond à *Captain Varro*. |
| **Expression régulière** | L'[expression régulière](../regular-expressions.md#in-a-lorebook-entry-filter) correspond n'importe où dans la demande, sans tenir compte de la casse, sur plusieurs lignes. |

Par exemple, l'expression régulière `\b(varro|captain)\b` correspond au mot entier *Varro* ou *Captain*, et
`varro.*(harbor|docks)` ne correspond que lorsque Varro et le port ou les docks sont tous deux mentionnés, dans cet ordre.

!!!warning Par défaut, le filtre voit la demande, pas l'histoire
Sauf si l'entrée regarde dans l'histoire (voir [Regarder dans l'histoire](#looking-into-the-story)), un filtre ne vérifie que les instructions de
la nouvelle partie, pas le texte des parties précédentes. Une entrée sur Varro est
activée lorsque Varro est mentionné dans la scène, les personnages ou les instructions de la partie que vous écrivez : placez-le
dans *Personnages présents* lorsqu'il est dans la scène.

La demande contient aussi le texte du modèle de prompt utilisateur lui-même. Un filtre portant sur un mot que le modèle utilise
(celui par défaut mentionne *characters*, *plot*, *tone*...) est toujours actif.
!!!

Une expression régulière invalide ne correspond jamais ; l'entrée reste inactive.

Combinez des mots-clés et un filtre lorsqu'une entrée ne doit servir que dans certains livres, et seulement lorsqu'elle est pertinente.

<a id="looking-into-the-story"></a>

### Regarder dans l'histoire

Par défaut, le filtre est cherché uniquement dans la demande pour la partie, de sorte qu'une entrée sur le dragon est utilisée quand *vous*
mentionnez le dragon. Lorsque l'histoire doit maintenir l'entrée en jeu (le dragon était dans la dernière partie, votre nouvelle instruction
dit seulement « il s'envole »), réglez **Activation Context** de l'entrée sur **Instructions et parties de l'histoire** et **Parties**
sur le nombre des parties les plus récentes à parcourir avec la demande (`1` est la partie qui précède celle en cours d'écriture, `2` les deux
qui la précèdent...).

- Le filtre est cherché dans le texte de ces parties et dans la demande ensemble, si bien que les mots-clés de **Mots-clés (tous)** peuvent être répartis
  entre eux. La demande compte toujours.
- Seul le texte des parties est parcouru, pas leurs résumés, et seulement les parties de la branche que vous écrivez (un swipe ou
  une régénération ne parcourt pas la partie qu'il remplace).
- Une histoire plus courte que **Parties** est parcourue en entier. Marginalia ne lit que le nombre de parties dont les entrées activées ont besoin,
  si bien qu'un lorebook sans de telles entrées ne touche pas du tout à l'histoire.
- Les entrées amenées par [d'autres entrées](#entries-brought-in-by-other-entries) ne sont pas cherchées dans l'histoire, seulement dans le
  contenu des entrées qui ont été utilisées.

<a id="limiting-an-entry-to-some-parts"></a>

### Limiter une entrée à certaines parties

Certains éléments de lore ne sont vrais que pour une partie de l'histoire : le déguisement d'un personnage qui est percé à jour au chapitre 5, les rumeurs
d'avant le début de la guerre. Remplissez **Depuis le message** et/ou **Jusqu'au message** avec les numéros des parties, tels que le plan de l'histoire
les numérote (la première partie est `1` ; les deux numéros sont inclus). L'entrée n'est alors utilisée que si la partie en cours d'écriture a
un numéro dans la plage, quel que soit son filtre : une entrée sans filtre est constante dans la plage seulement.

- Un champ vide signifie aucune limite : **Depuis le message** `10` seul signifie « à partir de la partie 10 », **Jusqu'au message** `4` seul signifie « jusqu'à la partie 4 ».
- La partie en cours d'écriture est celle qui suit la dernière partie de la branche (une histoire de 9 parties écrit la partie `10`). Un swipe ou une
  régénération écrit la partie qu'il remplace.
- Les parties sans texte comptent aussi, comme dans le plan. Supprimer ou insérer des parties décale les numéros.
- Si **Depuis le message** est supérieur à **Jusqu'au message**, l'entrée n'est jamais utilisée.
- Une entrée hors de sa plage n'est pas non plus amenée par [d'autres entrées](#entries-brought-in-by-other-entries).
- L'extension [Lorebook VCS](../extensions/index.md) conserve la plage dans les versions d'une entrée ; l'import, l'export et le clonage d'un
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
| `{%{{{#if presentCharacters}}yes{{/if}}}%}` | le tour compte des personnages présents |
| `{%{{{eval::povCharacter == "Fiora"}}}%}` | le point de vue est celui de Fiora (voir [Expressions](../templates/macros.md#expressions)) |
| `{%{{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}}%}` | Fiora est le point de vue et Mara est présente |
| `{%{{{getvar::revealed}}}%}` | la variable `revealed` a une valeur (définie par une partie précédente, voir [Référence des macros](../templates/macros.md#variables)) |
| `{%{{{command::authors-note}}}%}` | la [commande](../commands/index.md) répond quelque chose (seule une commande prévue pour les macros peut être utilisée) |

Fonctionnement :

- Elle est vérifiée après l'interrupteur d'activation, la plage de parties et les mots-clés, et **avant le filtre** : une entrée dont la condition est
  fausse n'est pas utilisée même si son filtre correspond, et elle n'est pas non plus amenée par [d'autres entrées](#entries-brought-in-by-other-entries).
- Une condition **impossible à décider** compte comme fausse et l'[aperçu](#preview-activation) en donne la raison : ce n'est pas un modèle valide,
  elle utilise un nom qui n'existe pas (une faute de frappe), une commande qui n'existe pas ou qui n'est pas prévue pour les macros, ou le temps est écoulé.
  Le champ devient rouge pour les deux premiers cas pendant que vous tapez.
- Elle ne fait que lire. Un `{%{{{setvar}}}%}` dans une condition ne change rien, ni pour le prompt ni pour les autres entrées, et les commandes sont
  celles qui ne font que lire.
- Elle est évaluée une fois pour chaque entrée et chaque partie, si bien que `{%{{{random::yes::no}}}%}` ne change pas d'avis entre la première passe et
  les passes de la profondeur d'analyse.
- L'[aperçu](#preview-activation) nomme les entrées dont la condition est fausse : *Non utilisée : la condition est fausse*.

  ![L'aperçu de l'activation : l'entrée de Mizuki n'est pas utilisée parce que sa condition est fausse](../../images/lorebook-condition-preview.png)
- Toutes les conditions d'une même partie se partagent **60 secondes**. Lorsque ce temps est épuisé, les conditions restantes comptent comme fausses
  (*condition failed*, timeout). Une condition en cours d'exécution n'est pas interrompue, le temps est vérifié avant la suivante.
- L'import et l'export de lorebooks, le clonage et l'extension Lorebook VCS conservent la condition.

<a id="entries-brought-in-by-other-entries"></a>

### Entrées amenées par d'autres entrées

Normalement, seule la demande pour la partie active des entrées. Avec une **profondeur d'analyse** (le champ du
[lorebook](lorebooks.md#the-lorebook-editor) ; `0`, la valeur par défaut, la désactive), le contenu des entrées qui
ont été activées est parcouru à la recherche des filtres des entrées qui ne l'ont pas été, comme s'il faisait partie de la demande. Une entrée dont le
filtre y est trouvé est activée elle aussi. C'est la **passe 1** ; le contenu des entrées qu'elle a activées est parcouru lors de la passe 2,
et ainsi de suite, autant de passes que l'indique la profondeur d'analyse (5 au maximum).

Par exemple, avec une profondeur d'analyse de `1`, une entrée *Captain Varro* (filtre `varro`) est activée par la demande, et son contenu
dit « ...serves the Duke of Ostra ». Une entrée *Ostra* (filtre `ostra`) est alors activée elle aussi, bien que la demande ne
mentionne jamais la ville. Avec une profondeur d'analyse de `2`, l'entrée *Ostra* amènerait à son tour une entrée sur le port qu'elle mentionne.

- Seuls les **filtres** comptent : une entrée déjà utilisée parce qu'elle n'a pas de filtre n'a besoin de rien, et une entrée
  désactivée, ou exclue par ses mots-clés, n'est pas amenée.
- Le contenu parcouru est le texte de l'entrée tel qu'il est écrit, les modèles qu'il contient ne sont pas exécutés. Pour une entrée utilisée avec sa
  [version courte](#short-versions), c'est la version courte qui est parcourue.
- La **profondeur d'analyse** du lorebook que **le livre utilise** vaut pour ses propres entrées et pour celles de ses sous-lorebooks. Un sous-lorebook
  peut avoir sa propre profondeur (**Profondeur d'analyse comme sous-lorebook** dans ses réglages, vide : celle du lorebook que le livre
  utilise) : ses entrées ne sont alors trouvées par le contenu d'autres entrées que lors des passes jusqu'à cette profondeur, `0` jamais. Le nombre de passes effectuées
  est celui de la plus grande profondeur. Le champ d'un sous-lorebook ne compte que tant qu'il est un sous-lorebook ; lorsqu'un livre l'utilise
  directement, c'est sa **Profondeur d'analyse** normale qui compte.
- Une entrée dont **Ne pas chercher d'autres entrées dans son contenu** est cochée peut être activée, mais elle n'en amène aucune autre.
- Une entrée dont **Seulement via d'autres entrées** est cochée n'est jamais trouvée par la demande : elle n'est utilisée que si le contenu d'une entrée
  utilisée contient son filtre. Sans profondeur d'analyse, ou sans filtre, elle n'est jamais utilisée ; l'
  [aperçu](#preview-activation) indique *Non utilisée : utilisée seulement via le contenu d'autres entrées*.
- L'ordre dans le prompt ne dépend pas de la façon dont une entrée a été trouvée, voir [Ordre et insertion](#order-and-insertion).
- Les extensions qui modifient les entrées utilisées (voir [Extensions](../extensions/index.md)) sont aussi consultées au sujet des entrées
  amenées.
<a id="preview-activation"></a>

## Aperçu de l'activation

**Aperçu de l'activation** (le bouton en forme d'œil dans la barre d'outils de l'éditeur de lorebook, et sur téléphone à côté du bouton de recherche et remplacement) répond à la question « quelles entrées seraient utilisées pour ce texte ? » sans rien générer. Saisissez le texte de la requête dans **Texte du tour** (la scène, les personnages et les instructions, tels que vous les entreriez) et le tableau liste toutes les entrées du lorebook et de ses sous-lorebooks, dans l'ordre où elles sont utilisées :

- une coche verte pour les entrées qui seraient utilisées et une marque grise pour les autres ;
- le lorebook de l'entrée, son **Ordre**, la **Passe** (vide pour les entrées activées par le texte, `1`, `2`... pour les entrées amenées par [d'autres entrées](#entries-brought-in-by-other-entries)) ;
- **Envoyée comme** : l'entrée complète ou sa [version courte](#short-versions) (aussi pour une entrée dont le filtre n'a pas été trouvé) ;
- la **Raison** : aucun filtre, filtre trouvé dans le texte, filtre trouvé dans le contenu d'une autre entrée (avec le filtre et l'entrée), ou bien pourquoi pas : désactivée, la partie est hors de sa plage, un mot-clé négatif du livre, il manque au livre un mot-clé de l'entrée, la condition est fausse ou n'a pas pu être déterminée, le filtre n'a pas été trouvé.

Les mots-clés décident aussi : choisissez donc un livre dans **Mots-clés du livre** pour utiliser ses mots-clés (sans livre, aucun mot-clé ne compte). Ce livre fournit également les parties de son histoire pour les entrées qui [consultent l'histoire](#looking-into-the-story) (sans livre, elles ne cherchent que dans le texte) et le numéro de la prochaine partie pour les entrées [limitées à certaines parties](#limiting-an-entry-to-some-parts) (sans livre, leur plage n'est pas vérifiée). Le texte que vous saisissez sert d'instructions du tour pour les [conditions](#a-condition-for-an-entry) ; avec un livre, ses variables et le point de vue, les personnages présents et la scène de sa dernière partie sont utilisés aussi (les commandes d'une condition ne sont pas exécutées dans l'aperçu). Sous le texte, une ligne indique combien d'entrées seraient utilisées et environ combien de tokens de lore cela représente. La profondeur d'analyse du lorebook est utilisée.

Dans l'[éditeur plein écran](lorebooks.md#editing-in-full-screen), l'œil se trouve aussi dans la ligne du nom de chaque onglet d'entrée : l'aperçu s'ouvre pour cette entrée, sa ligne est sélectionnée et une ligne au-dessus du tableau indique si elle serait utilisée et pourquoi, ce qui change au fil de votre saisie. Modifiez le filtre dans l'onglet, puis appuyez sur **Actualiser** dans l'aperçu pour voir l'effet.

![Aperçu de l'activation d'un lorebook](../../images/lorebook-preview-activation.png)

![L'entrée de Mizuki est insérée avec sa version courte, son filtre n'a pas été trouvé](../../images/lorebook-short-version-preview.png)

**Limite de classification du contenu** permet de prévisualiser ce que reçoit un modèle ayant cette limite : les entrées et les sections au-dessus sont écartées, comme dans une génération avec ce modèle. Vide : pas de limite.

L'aperçu applique uniquement les règles de Marginalia : le texte est celui que vous saisissez (et non le modèle de prompt utilisateur qui l'entoure), et ce qu'une [extension](../extensions/index.md) modifie pendant la génération d'une partie n'en fait pas partie.

<a id="order-and-insertion"></a>

## Ordre et insertion

Les entrées activées sont placées dans le prompt triées par **Ordre**, de la plus petite valeur à la plus grande. Les entrées de même ordre gardent l'ordre dans lequel elles ont été créées. Les entrées de tous les lorebooks inclus sont triées ensemble.

**Mode d'insertion** décide de l'endroit où va une entrée :

| Mode | Où |
|---|---|
| **Dans le bloc de lore** | Dans le bloc `{%{{{backgroundLore}}}%}` du [modèle principal](../books/prompts.md#master-template) - *World & lore context* dans le modèle par défaut, dans le message système. À utiliser pour les connaissances de fond. |
| **Avant le prompt utilisateur** | Juste avant la demande pour la partie, à la fin du prompt. C'est là que le modèle accorde le plus d'attention. À utiliser avec parcimonie, pour ce qui doit influencer précisément cette partie (l'état actuel d'un personnage, une règle pour la scène). |

Les entrées sont séparées par une ligne vide. Le lore compte dans la [limite de contexte](../protocols.md#limits) ; avec beaucoup d'entrées longues, moins d'histoire tient dans le prompt.

<a id="templates-in-entries"></a>

## Modèles dans les entrées

Le contenu d'une entrée est un modèle, comme les [prompts du livre](../books/prompts.md#templates). Il peut utiliser :

| Variable | |
|---|---|
| `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` | Les instructions pour la partie. |
| `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` | Les paramètres narratifs du livre. |

et toutes les [macros](../templates/macros.md). Par exemple, une entrée qui s'adapte au personnage du point de vue :

{%{
```handlebars
Varro {{#povCharacter}}is seen through the eyes of {{.}}: {{/povCharacter}}a stern, scarred officer.
```
}%}

Toutes les entrées activées d'une même partie partagent leurs variables dans l'ordre d'activation : une entrée peut `setvar` une valeur que les entrées suivantes dans l'ordre (et le modèle principal) lisent avec `getvar`.

Une erreur de syntaxe dans le contenu est affichée sous le champ. L'entrée est tout de même enregistrée ; tant qu'elle n'est pas corrigée, son contenu est utilisé comme texte brut, sans traitement du modèle.

<a id="tips"></a>

## Conseils

- Gardez des entrées courtes et factuelles ; le modèle n'a pas besoin de prose, il a besoin de faits.
- Une entrée par personnage, lieu ou concept, pour que chacune puisse être activée séparément.
- Utilisez des entrées toujours actives pour le cœur du monde, des filtres pour la distribution et les lieux, et des mots-clés pour partager un lorebook entre plusieurs livres.
- Donnez aux longues entrées des personnages importants une [version courte](#short-versions), afin que le modèle n'oublie jamais leur existence.
- Vérifiez ce qui a été activé avec **Afficher le prompt** sur une partie générée, ou essayez un texte avant d'écrire avec l'[Aperçu de l'activation](#preview-activation).
- Utilisez la profondeur d'analyse avec parcimonie : une passe suffit pour la plupart des livres, et chaque passe peut amener plus de lore que prévu.
