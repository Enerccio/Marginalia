---
label: Éditeur d'histoire
order: 90
---

# Éditeur d'histoire

L'onglet **Story** d'un livre est l'endroit où vous écrivez. Il montre les parties de la [branche active](branches-and-story-tree.md)
du début à la fin.

![L'éditeur d'histoire](../../images/hero-story-editor.png)

Cette page décrit la disposition sur ordinateur. Sur un téléphone, l'histoire tient en une seule colonne, avec le plan dans un tiroir, voir
[Utiliser Marginalia sur un téléphone](../phone.md#the-story).

| Zone | |
|---|---|
| **Outline** (à gauche) | Une entrée par partie, `#1`, `#2`... avec l'identifiant de la partie dans la base de données. Cliquez sur une entrée pour faire défiler jusqu'à la partie (les parties qui la précèdent sont d'abord chargées si elle ne l'est pas encore). L'en-tête indique le nombre de parties de la branche. Une partie qui a un [résumé](summaries.md) porte une petite icône de document après son entrée. L'extension [Chapter Marker](../extensions/chapter-marker.md) affiche ici les titres des chapitres. |
| **Lorebook** (à gauche, à côté d'Outline) | Un coup d'œil au lore du livre, avec un champ de recherche et une modification rapide du texte d'une entrée, voir [L'onglet lorebook](#the-lorebook-tab). |
| **Annotations** (à gauche, à côté d'Outline) | Les [notes](annotations.md) sur des passages de l'histoire, pour le livre entier. |
| **Planner** (à gauche, à côté d'Outline) | Les scènes que vous prévoyez d'écrire, une liste que vous remplissez à la main, voir [L'onglet planner](#the-planner-tab). |
| **Story** (au centre) | Le texte de chaque partie, avec son menu (☰) et ses métadonnées à droite, et en dessous la barre du bas. |
| **Barre du bas** | Le bouton **Summaries** (icône de liste) et le menu des réglages (⚙) à gauche, la ligne de commande, et le bouton **+** à droite. |

Voici à quoi ressemble un nouveau livre. Tous ces éléments sont des onglets que vous pouvez disposer à votre guise, l'histoire comprise, voir
[Disposer les onglets](#arranging-the-tabs). La séparation entre la barre latérale et l'histoire peut être déplacée à la souris, et Marginalia
se souvient de l'endroit où vous l'avez laissée (enregistré avec le livre) et y revient quand vous rouvrez le livre.

L'histoire s'ouvre toujours en bas, sur la partie la plus récente. Un long livre n'est pas affiché d'un seul coup : seules les dernières parties sont
chargées, et les précédentes s'ajoutent au-dessus à mesure que vous remontez, sans déplacer la partie que vous lisez. Les parties à
l'autre extrémité sont retirées à leur tour, de sorte qu'il ne reste jamais plus de parties chargées que ne l'indique le réglage **Parts loaded at once in the story** de votre
[compte](../account.md) (s'il est vide, toutes sont chargées). Si vous faites défiler plus vite que les parties n'arrivent, une mention *Loading
earlier parts* (ou *later parts*) au bord indique qu'il y en a d'autres. Cliquer sur une partie dans le plan, ou en trouver une
avec la recherche, charge les parties qui l'entourent, et commencer une nouvelle partie vous ramène à la fin de l'histoire.

<a id="searching-the-story"></a>

### Rechercher dans l'histoire

Au-dessus du plan se trouve un champ de recherche pour le texte de la **branche sur laquelle vous êtes** (la recherche de l'arbre de l'histoire
porte sur toutes les branches). Comme un long livre n'est pas chargé d'un seul coup, la recherche du navigateur (Ctrl+F) ne peut pas trouver
le texte des parties non chargées ; celle-ci le peut.

- Tapez ce que vous cherchez ; la recherche démarre quand vous arrêtez de taper. Plusieurs mots doivent tous se trouver dans la même partie, une expression
  se met entre guillemets droits (`"old key"`) et `*` remplace n'importe quels caractères (`light*house`). La casse n'a pas d'importance.
- Chaque endroit où figure un mot est une occurrence, et elles sont numérotées sur toute la branche. Sous le champ, vous voyez
  *Match 3 of 27, in part #5* et une barre indiquant où vous en êtes. L'histoire défile jusqu'à l'occurrence et charge les parties qui l'entourent
  si elles ne le sont pas encore.
- Les boutons **haut** et **bas** mènent à l'occurrence précédente et à la suivante (après la dernière, on revient à la première).
  **Enter** dans le champ a le même effet que le bouton bas, **Shift+Enter** que le bouton haut.
- Toutes les occurrences des parties chargées sont surlignées dans le texte, celle où vous vous trouvez dans une couleur plus soutenue. Videz le
  champ pour retirer le surlignage.

Sur le téléphone, la recherche se trouve dans le tiroir du plan ; le tiroir se ferme quand une occurrence est affichée, rouvrez-le pour la suivante.

<a id="the-lorebook-tab"></a>

### L'onglet lorebook

L'onglet **Lorebook** de la barre latérale montre le lore du lorebook du livre sans quitter l'histoire, ce qui vous évite de
changer d'onglet pour vérifier ce que dit une entrée, ou pour y corriger un mot. Il est relu chaque fois que vous revenez à l'onglet *Story*, si bien que
les changements faits dans l'onglet *Lorebook* du livre apparaissent aussitôt.

- Le **champ de recherche** en haut n'affiche que les entrées qui contiennent le texte dans leur nom, leur contenu, leur note ou leur filtre (la casse n'a pas d'importance).
- Le **crayon** d'une entrée ouvre une petite fenêtre avec son nom, son état d'utilisation, le filtre et la façon dont il est recherché, le contenu
  et la note ; **Save** les enregistre (les étiquettes, l'ordre et les réglages d'activation se modifient dans l'onglet *Lorebook* du livre). Rien
  ne peut être modifié pendant qu'un agent travaille sur le lorebook.
- Le **bouton d'agrandissement** (⤢) ouvre l'[éditeur de lorebook en plein écran](../lorebooks/lorebooks.md#editing-in-full-screen) (sur ordinateur uniquement) : celui
  à côté du champ de recherche sur le lorebook, celui d'une entrée sur cette entrée, celui d'un sous-lorebook (avec *Include sub lorebooks*) sur
  ce lorebook. L'onglet est rechargé quand vous fermez l'éditeur.

- Chaque entrée est une ligne avec son nom et le crayon ; la flèche l'ouvre pour montrer son **contenu** (rendu en Markdown) et le **texte qui l'active** (le
  *Filtering Text/Pattern*, avec une mention quand il s'agit d'une expression régulière).
- **Include sub lorebooks** affiche le lorebook et chacun de ses sous-lorebooks (et les leurs, quelle que soit la profondeur) sur des lignes distinctes, avec leurs entrées
  en dessous ; cliquez sur la flèche d'un lorebook pour masquer ses entrées. Sans cette option, seules les entrées du lorebook du livre sont listées.
- Les entrées et les lorebooks désactivés (ils ne sont pas utilisés pour l'histoire) sont affichés en grisé.
- Un livre sans lorebook affiche une mention à la place.

![L'onglet Lorebook avec deux entrées ouvertes](../../images/story-lorebook-tab.png)

Comme tous les onglets de l'éditeur, il peut être tiré à l'extérieur pour former son propre panneau, voir ci-dessous.
### The planner tab

L'onglet **Planner** est une liste des scènes par lesquelles vous voulez que l'histoire passe, dans l'ordre souhaité. Chaque scène correspond aux détails d'un tour
qui l'écrit : un **title** pour la liste, le **scene setting**, le **POV character**, les **present characters** et les **instructions**, soit les quatre
mêmes champs que dans le formulaire de nouveau tour.

![L'onglet Planner avec quatre scènes, dont la première est écrite](../../images/planner-tab.png)

- **Add scene** ouvre un formulaire pour une nouvelle scène ; elle se place à la fin de la liste. Le crayon modifie une scène, les flèches la montent ou la descendent, la corbeille la supprime.
- Le **+** sur la ligne d'une scène **insère une nouvelle scène** juste en dessous, entre cette scène et la suivante.
- Le bouton de fusion d'une scène **la fusionne avec la suivante** : un formulaire s'ouvre avec les détails des deux déjà réunis (les deux titres, les cadres
  et les instructions les uns sous les autres, les personnages présents des deux, le personnage point de vue de la première ; lorsque la seconde scène en a un autre, le formulaire
  indique lequel). Modifiez ce qui ne convient pas et appuyez sur **Merge** (ou <kbd>Ctrl/Cmd+Enter</kbd>) : les deux scènes n'en font plus qu'une, à la place de la première. Elle n'est
  marquée comme faite que si les deux l'étaient.
- **Import from the branch** ajoute une scène pour chaque partie de la branche sur laquelle se trouve le livre (de la première partie à la plus récente) qui possède des détails de tour : son
  cadre, son personnage point de vue, ses personnages présents et ses instructions, avec la première ligne des instructions comme titre. Les parties sans détails de tour
  sont laissées de côté, et les scènes se placent après celles que vous avez déjà, sans être marquées comme faites. Servez-vous-en pour préparer la réécriture d'une histoire déjà écrite : importez, fusionnez les tours
  qui vont ensemble, insérez ce qui manque, puis écrivez les scènes sur une nouvelle branche ou dans une copie du livre.
- La case devant une scène indique qu'elle est **faite** (écrite) : son titre est barré et la scène est estompée. Rien ne la coche à votre place, cochez-la
  une fois la scène écrite. La ligne au-dessus de la liste compte combien le sont.
- **Cliquez sur une scène** pour placer ses détails dans le **formulaire de nouveau tour** (le formulaire s'ouvre, avec le cadre, le point de vue, les personnages présents et les instructions de la
  scène ; ce qui s'y trouvait est remplacé), puis appuyez sur **Generate** quand le résultat vous convient. Sur téléphone, le tiroir se ferme d'abord.
- Les scènes sont enregistrées avec le livre, elles figurent donc dans ses sauvegardes et ses copies. Un modèle peut aussi ajouter des scènes : l'[assistant d'intrigue](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  de l'extension Arc Outline et un [agent](../agents.md) peuvent lire et modifier le planificateur à l'aide de [commandes](../commands/index.md#the-planner) ; la liste
  affiche aussitôt ce qu'ils ont ajouté.

![Le formulaire d'une nouvelle scène](../../images/planner-scene-dialog.png)

![Un clic sur une scène remplit le formulaire de nouveau tour avec ses détails](../../images/planner-new-turn.png)

Comme tous les onglets de l'éditeur, il peut être glissé hors de son panneau pour en former un à lui seul, voir ci-dessous.

### Arranging the tabs

L'éditeur est un ensemble d'onglets : le **Story** lui-même (les parties et la barre inférieure située en dessous), l'**Outline**, le **Lorebook** et les
onglets ajoutés par les [extensions](../extensions/index.md) (Characters, Arcs, Side Query...). Faites glisser un onglet par son en-tête pour les réorganiser
(sur ordinateur uniquement, le téléphone conserve une seule colonne, avec le plan dans un tiroir). Un nouveau livre présente l'Outline et le Lorebook dans un panneau
à gauche, et le Story dans une colonne à part à droite ; vous pouvez placer l'histoire où vous voulez, par exemple au milieu, avec le
plan d'un côté et le lorebook de l'autre, ou au-dessus du plan :

- Déposez-le sur l'une des bandes en pointillés qui apparaissent au-dessus, entre et sous les panneaux d'une colonne pour le **détacher** dans un
  panneau à lui dans cette colonne ; les panneaux d'une colonne sont empilés les uns sous les autres.
- Déposez-le sur l'une des hautes bandes à gauche, à droite ou entre les colonnes pour le **détacher sur le côté** : il obtient une
  colonne à lui, à côté des autres. Élargissez l'éditeur à l'aide des séparateurs pour faire de la place à d'autres colonnes.

Les panneaux et les colonnes sont délimités par des séparateurs : faites-les glisser pour donner à chaque panneau la place dont vous avez besoin. Les tailles sont enregistrées
avec la disposition.

![La barre latérale avec Characters dans une colonne à part et Side Query en dessous](../../images/story-editor-tabs.png)

- Déposez-le sur l'en-tête d'onglets ou sur le corps d'un autre panneau pour **rejoindre** ce panneau (déposé sur un onglet, il se place avant cet
  onglet ; déposé sur le corps, il se place en dernier). Un panneau qui perd son dernier onglet disparaît, tout comme une colonne sans panneaux.

La disposition et les tailles sont enregistrées avec le livre : vous les retrouvez à la prochaine ouverture et dans tous les navigateurs, de même que l'onglet affiché par chaque
panneau. L'onglet d'une extension qui n'est pas chargée garde sa place pour le
retour de l'extension.

L'histoire est toujours quelque part : son onglet ne peut pas être fermé, et un onglet qui partage un panneau avec d'autres onglets est masqué
tant qu'un autre est sélectionné. Tout ce qui affiche une partie fait revenir l'histoire : cliquer sur une entrée du plan ou sur un résultat de
recherche, choisir une branche dans l'[arbre de l'histoire](branches-and-story-tree.md) et lancer une génération sélectionnent d'abord l'onglet **Story**.
Pendant qu'une génération prépare son prompt (généralement quelques secondes), les autres onglets sont désactivés ; une fois que le modèle écrit, ils sont
de nouveau utilisables, voir [ci-dessous](#while-a-part-is-generated).

### Minimizing tabs

Chaque onglet, sauf l'histoire, possède un petit bouton **⌄** (chevron) à côté de son nom. Il **réduit** l'onglet : l'onglet quitte son panneau (un panneau
dont tous les onglets sont réduits disparaît pour le moment) et une icône ronde le représentant, un cercle coloré orné d'un dessin (une liste pour
le plan, un livre pour le lorebook, une bulle pour les annotations, une loupe pour Side Query, et ainsi de suite ; l'onglet d'une
extension sans dessin reçoit une ou deux lettres), apparaît dans une barre au
bord de l'éditeur. Survolez l'icône pour voir de quel onglet il s'agit. Rien n'est fermé, l'onglet conserve ce qu'il affichait. Cliquez sur
l'icône et l'onglet revient dans le panneau et à la place parmi les onglets où il se trouvait, puis s'affiche.

La barre est présente tant qu'au moins un onglet est réduit. Le bouton en haut de celle-ci (les flèches en cercle) envoie la barre sur le côté suivant de
l'éditeur, dans le sens des aiguilles d'une montre : gauche, haut, droite, bas. L'histoire ne peut pas être réduite, il y a donc toujours quelque chose à l'écran.

![Des onglets réduits dans la barre au bord de l'éditeur](../../images/story-minimized-tabs.png)

Les icônes suivent l'ordre alphabétique des noms d'onglets tant que vous ne le modifiez pas : faites glisser une icône sur une autre et elle prend
la place de celle-ci. Les onglets réduits, l'emplacement de la barre et l'ordre des icônes sont enregistrés avec le livre, avec la disposition et les tailles.

### The default arrangement

Un nouveau livre s'ouvre avec la disposition standard (le plan, le lorebook et les annotations à gauche, l'histoire à
droite). Pour faire de votre propre disposition la disposition standard, placez les onglets comme vous le souhaitez (panneaux, tailles, onglets réduits, côté de
la barre) et choisissez **Save layout as my default** dans le menu des réglages (⚙) de l'histoire. Chaque livre qui n'a pas de disposition à
lui (un livre que vous n'avez pas réorganisé) s'ouvre alors avec elle ; un livre que vous avez arrangé conserve sa disposition. La disposition par défaut est
conservée dans vos réglages utilisateur.

Pour revenir à la disposition par défaut, choisissez **Restore default layout** dans le menu des réglages (⚙) de l'histoire et confirmez. Il s'agit de
celle que vous avez enregistrée, ou de la disposition standard si vous n'en avez enregistré aucune. Cela ne fait que replacer les onglets (et oublier les tailles et ce qui est
réduit) : vos textes, l'onglet affiché par chaque panneau et les onglets des extensions sont conservés, ces derniers dans le premier panneau.
<a id="writing-the-next-part"></a>

## Écrire la partie suivante

1. Cliquez sur **+** dans le coin inférieur droit. Le panneau *New Turn Instructions* s'ouvre.
2. Remplissez les champs. Tous sont facultatifs, mais le modèle a besoin d'au moins quelques indications :

   | Champ | |
   |---|---|
   | **Scene Setting** | Où et quand se déroule la partie, par exemple *Le phare, une nuit de tempête à la fin de l'automne*. |
   | **POV Character** | Le personnage du point de vue duquel la partie est écrite. |
   | **Present Characters** | Qui est dans la scène, et dans quel état. |
   | **Instructions** | Ce qui doit se passer dans cette partie. |

   *Scene Setting*, *POV Character* et *Present Characters* sont préremplis à partir de la dernière partie : vous ne modifiez donc
   que ce qui change. *Instructions* est vide à chaque fois.
3. Cliquez sur **Generate**.

![Le panneau New Turn Instructions](../../images/new-turn-instructions.png)

La nouvelle partie apparaît à la fin et se remplit à mesure que le modèle l'écrit. Pour les [modèles de raisonnement](../inference-providers.md#reasoning-models),
le raisonnement apparaît d'abord sous **View Reasoning**.

Pendant la génération d'une partie, le bouton **+** se transforme en un bouton rouge **Stop**. L'arrêt conserve le texte écrit
jusque-là comme contenu de la partie.

<a id="while-a-part-is-generated"></a>

### Pendant la génération d'une partie

Pendant les premières secondes, le temps que le prompt soit assemblé à partir du livre, toute la fenêtre du livre est en attente. Dès que le modèle commence
à écrire, seules la nouvelle partie et celles qui la précèdent sont retenues :

- **La nouvelle partie** ne peut pas être touchée tant qu'elle n'est pas terminée : ni modification, ni menu.
- **Les parties qui la précèdent** restent où elles sont : vous pouvez les modifier, les annoter et les retravailler, mais pas les supprimer, les fusionner ni créer de branche à partir d'elles, et
  l'histoire reste sur sa branche (pas de swipe, pas de changement de branche). Une modification d'une partie antérieure, ou du lore, n'atteint pas la
  partie en cours d'écriture : son prompt était déjà assemblé. Elle compte pour ce qui vient ensuite.
- **Tout le reste est libre** : le lore, les réglages et le prompt du livre, les onglets de la barre de gauche (question annexe, plan de l'arc, notes...),
  la barre de commandes. Une requête adressée au modèle attend qu'une connexion du modèle se libère si la génération occupe la seule.
- **En attente** : un second tour, la fonction rechercher et remplacer, une importation dans le livre et la suppression en masse. Les onglets de l'arbre et des sauvegardes attendent aussi.

Ce que la fenêtre grise est également refusé lorsqu'une commande, un agent ou une extension le demande : Marginalia indique ce qui fait obstacle
(*This is in use: …*).

**Quitter le livre arrête la génération.** Le bouton de sortie demande d'abord confirmation ; *Yes* équivaut à **Stop** : ce qui est arrivé est conservé. Fermer
l'onglet du navigateur a le même effet, et le navigateur demande confirmation avant que l'onglet soit fermé ou rechargé pendant la génération d'une partie. Une brève coupure
du réseau, ou un ordinateur portable refermé une minute, ne compte pas comme un départ : la page revient et affiche ce qui est arrivé entre-temps.

Lorsque le modèle renvoie une erreur (serveur injoignable, mauvaise clé d'API, contexte trop long...), l'erreur est affichée.
Si aucun texte n'était encore arrivé, l'histoire reste telle qu'elle était : une nouvelle partie ou un nouveau swipe est retiré et une partie régénérée retrouve son
texte précédent. Le texte déjà arrivé avant l'erreur est conservé, comme avec **Stop**. Corrigez le problème et
relancez la génération.

La manière dont les champs sont intégrés au prompt est définie par le [User Prompt](prompts.md#user-prompt) du livre. Avec le prompt utilisateur
par défaut, le modèle les reçoit sous les noms *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* et *Plot Specifications for the Next Part*.

!!!
Le texte est écrit en Markdown : `*italics*`, `**bold**`, `# Heading`, etc. sont affichés avec leur mise en forme. Une partie avec un
titre `#` constitue un chapitre pour l'extension [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Faire rédiger les instructions

Vous ne savez pas ce qui devrait se passer ensuite ? **Draft Instructions**, sous le champ *Instructions* du panneau, permet au modèle de rédiger
les instructions à votre place, comme vous le feriez. Une fenêtre s'ouvre avec :

| | |
|---|---|
| **Guidance** | Ce sur quoi la partie doit porter : une idée vague, une direction (« elle l'interroge sur la lettre »), ou rien du tout, et le modèle poursuit l'histoire là où elle mène. Le champ contient au départ ce que vous aviez déjà saisi dans *Instructions*. |
| **Plan of the Story** | Présent uniquement quand quelque chose en fournit un. C'est le cas de l'[Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter), avec les données du chapitre actuel. En lecture seule ; le modèle le suit. |

**Draft Instructions** lance le modèle et affiche sa réponse au fil de son arrivée dans **Drafted Instructions**, que vous pouvez modifier ou vider
avant de continuer ; **Draft Again** fait une nouvelle tentative, **Stop** conserve ce qui est arrivé. Rien n'est changé tant que vous n'avez pas cliqué sur
**Use as Instructions** : le texte remplace alors les *Instructions* du panneau (les autres champs ne sont pas touchés) et le panneau s'ouvre
de nouveau, prêt pour **Generate**.

Le modèle reçoit l'histoire jusqu'ici (la partie la plus ancienne sous forme de [résumés](summaries.md), comme lors d'une génération), le cadre de la scène, le point de vue et les
personnages présents indiqués dans le panneau, le lore de la dernière partie, vos instructions les plus récentes comme exemples de votre façon de les écrire, vos
indications et le plan. Il ne voit pas les entrées de votre lorebook qu'un nouveau tour activerait. La requête est le
[prompt d'impersonation](prompts.md#impersonate-prompt). Le modèle est celui du livre ; la rédaction consomme des tokens comme toute requête.

![Rédaction des instructions du prochain tour](../../images/impersonate-dialog.png)

La commande [`/impersonate`](../commands/index.md) fait la même chose et renvoie le texte. Les [agents](../agents.md) ne l'ont pas à leur disposition, ils écrivent
l'histoire avec leurs propres instructions.

<a id="the-settings-menu"></a>

## Le menu des réglages

Le menu des réglages (⚙) dans la barre inférieure regroupe ce qui agit sur l'ensemble de l'histoire. **Search and replace** se trouve en haut ; le reste est dans des sous-menus
(sur téléphone aussi, à l'exception des éléments réservés à l'ordinateur) :

| Sous-menu | Éléments |
|---|---|
| **Appearance** | **Change Styles For Text**, **Highlight Generated Text** et **Annotations in the margin** (sur ordinateur uniquement, pour le dernier) |
| **Analysis** | **Annotate a range of parts with AI**, **Create summaries**, **Take lore notes with an agent**, **Automatic annotation**, **Phrase watch list**, **Branch Tokens**, **Lore Usage**, **Statistics** |
| **Import & export** | **Import**, **Export story** (et les éléments des extensions qui importent ou exportent, comme **Export instructions**) |
| **Cleanup** | **Clear history of the book**, **Empty trash of the history**, **Mass delete** |
| **Layout** (sur ordinateur uniquement) | **Save layout as my default**, **Restore default layout** |

Les éléments apportés par les [extensions](../extensions/index.md) se trouvent dans le sous-menu qui leur convient, ou à la fin du menu. Les raccourcis des éléments figurent dans
*Settings → Keyboard shortcuts*, où chaque élément est nommé avec son sous-menu (*Analysis › Statistics*). Les sections ci-dessous indiquent où se trouve chaque élément.
<a id="the-part-menu"></a>

## Le menu d'une partie

Chaque partie a un menu (☰) dans son coin supérieur droit. **Edit**, **Discard Changes**, **Regenerate**, **Swipe**, **Redraft**, **History** et **Images** se trouvent
directement dans le menu, **Delete** en est le dernier élément, et le reste est réparti dans quatre sous-menus : **Annotations** (*Annotate part*, *Annotate with AI*), **Summary**
(*Generate summary* / *View summary*, *Delete summary*), **Inspect** (*Show Prompt*, *Compare Prompt*, *Token Usage*, *Lore Usage*) et **Branch & merge** (*Branch Story*,
*Merge into previous part*). Un sous-menu qui ne contient rien pour la partie n'est pas affiché. Le Reviewer ajoute son sous-menu **Review** après *Summary*. Les éléments :

| Élément | |
|---|---|
| **Edit** | Transforme le texte en champ modifiable. **Save** (le même élément du menu) l'enregistre. Lancer une génération ou quitter l'onglet enregistre aussi les modifications en cours. |
| **Discard Changes** | Uniquement pendant la modification du texte : ferme le champ sans enregistrer, la partie conserve le texte tel qu'il a été enregistré en dernier. Si vous avez modifié le texte, une confirmation vous est d'abord demandée. |
| **Regenerate** | Réécrit la dernière partie, en remplaçant son texte. Uniquement sur la dernière partie. |
| **Swipe** | Écrit une autre version de la dernière partie et conserve l'ancienne dans une branche séparée. Uniquement sur la dernière partie. Voir [Branches et arbre de l'histoire](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Redraft** | Laisse le modèle réécrire cette partie d'après vos instructions, sur n'importe quelle partie, voir [ci-dessous](#redrafting-a-part). Pas pendant la modification du texte. |
| **History (n)** | Les [versions du texte](version-history.md) de la partie, avec leur nombre : comparez-les, rétablissez-en une, donnez-lui un nom. Pas pendant la modification du texte. |
| **Annotate part** | Crée une [note](annotations.md#making-an-annotation) sur la partie entière. Pour annoter des mots, sélectionnez-les et faites un clic droit (**Annotate selection**). |
| **Annotate with AI** | Laisse un modèle [relire la partie](annotations.md#letting-a-model-annotate) et proposer des notes. Pas pendant la modification du texte. Pour plusieurs parties à la fois, utilisez **Annotate a range of parts with AI** dans le menu des paramètres (⚙), et pour chaque nouvelle partie **Automatic annotation** (voir [Annotations](annotations.md#annotating-every-new-part-automatically)). |
| **Branch Story** | Commence une nouvelle branche à partir de cette partie, voir [Branches et arbre de l'histoire](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Merge into previous part** | Ajoute le texte de cette partie à la partie qui la précède, voir [ci-dessous](#merging-a-part-into-the-previous-one). Pas sur la première partie. |
| **Show Prompt** | Affiche le prompt exact qui a été envoyé au modèle pour cette partie, dans les onglets *YAML*, *JSON* et *Raw*. |
| **Token Usage** | Montre comment le contexte du modèle a été utilisé pour cette partie : un graphique des sections du prompt (instructions du modèle, lore, images du lore, résumés, histoire jusqu'ici, vos instructions, place réservée à la réponse) et la taille de chaque message envoyé au modèle. Si une portion de l'histoire ne tenait pas, il indique combien de parties ont été laissées de côté. Les parties écrites avant que ces informations soient enregistrées n'ont pas de graphique. |
| **Lore Usage** | Liste les entrées du [lorebook](../lorebooks/index.md) qui ont été incluses dans le prompt de cette partie, avec les tokens que chacune a coûtés et ce qui l'a trouvée (le prompt, ou le contenu d'une autre entrée quand le lorebook cherche plus en profondeur). Pour les parties tapées à la main, écrites avant que ces informations soient enregistrées, ou écrites pour un livre sans lorebook, il est indiqué que rien n'a été enregistré. Pour le livre entier, utilisez **Lore Usage** dans le menu des paramètres (⚙), voir [ci-dessous](#which-lore-entries-were-used). |
| **Images** | Joint des images à la partie, voir [Images](#images). |
| **Generate summary** / **View summary** | Résume l'histoire jusqu'à cette partie, ou affiche le résumé, voir [Résumés](summaries.md). |
| **Delete summary** | Supprime le résumé de cette partie. Pour un [méta-résumé](summaries.md#meta-summaries), il vous est demandé s'il faut le défaire ou le supprimer complètement. |
| **Delete** | Supprime la partie, voir [ci-dessous](#deleting-a-part). |

*Regenerate* et *Swipe* utilisent les détails du tour de la dernière partie (voir [ci-dessous](#turn-details)). Pour changer ce qui doit
se passer, modifiez-les d'abord.

![Le menu d'une partie, avec le sous-menu Inspect ouvert](../../images/story-part-menu.png)

![Token Usage d'une partie](../../images/token-usage.png)

<a id="part-metadata"></a>

## Métadonnées d'une partie

À côté de chaque partie :

| | |
|---|---|
| **Order #n \| DB ID: m** | La position de la partie dans la branche, et son identifiant dans la base de données. |
| **Model** | Le fournisseur d'inférence qui a écrit la partie. |
| **Tokens: x (y)** | `x` tokens de texte dans la partie, `y` tokens dans le prompt qui l'a produite. |
| **Words** | Nombre de mots de la partie. |
| **Turn Details** | Les instructions à partir desquelles la partie a été écrite. |

<a id="turn-details"></a>

### Détails du tour

**Turn Details** ouvre les champs *Scene Setting*, *POV Character*, *Present Characters* et *Instructions* à partir desquels la partie a été
écrite. Pour la dernière partie, ils peuvent être modifiés (les changements sont enregistrés immédiatement) et sont utilisés par *Regenerate* et
*Swipe*. Pour les parties précédentes, ils sont en lecture seule.

![Détails du tour d'une partie](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Modifier le texte

Le texte généré est à vous, libre à vous de le changer. Choisissez **Edit** dans le menu de la partie, modifiez le texte, puis choisissez **Save**. Les parties
modifiées sont envoyées au modèle telles que vous les avez modifiées.

Modifier une partie couverte par un [résumé](summaries.md) rend ce résumé obsolète ; Marginalia le remarque à la génération
suivante et abandonne le résumé. Pour que cela n'arrive pas par surprise, **Save** vérifie d'abord le nouveau texte : quand
celui-ci rendrait des résumés obsolètes, une fenêtre indique combien et propose **Back to editing** (rien n'est enregistré, l'éditeur reste
ouvert avec votre texte), **Save anyway** (les résumés deviennent obsolètes) et **Save and revalidate summaries** (le texte est
enregistré et les résumés restent valides, pour un changement qui ne modifie pas ce qu'ils disent, comme une coquille). La vérification a lieu pour
**Save** (le menu, le raccourci et le bouton de l'éditeur) ; les enregistrements automatiques, par exemple quand vous lancez une génération
avec l'éditeur ouvert, ne vous demandent rien.

<a id="keyboard-shortcuts"></a>

## Raccourcis clavier

Sur un ordinateur (la [disposition pour téléphone](../phone.md) n'en a pas), la boucle d'écriture fonctionne au clavier :

| Touche | |
|---|---|
| `+` | Ouvre le panneau *New Turn Instructions* avec le curseur dans *Instructions*. |
| `Ctrl+Enter` | Lance la génération depuis le panneau ouvert. `Esc` le ferme ; le clavier revient à l'histoire. |
| `Ctrl+.` | Arrête la génération en cours. |
| `s` / `r` | **Swipe** / **Regenerate** sur la dernière partie. |
| `e` | Ouvre l'éditeur de la partie la plus visible à l'écran (la dernière partie quand aucune ne l'est). |
| `Ctrl+S` | Enregistre la partie en cours de modification (même quand le curseur est dans son texte). |
| `/` | Place le curseur dans la barre de commandes (l'onglet de l'histoire est d'abord affiché). |
| `Ctrl+Shift+F` | Ouvre l'onglet *Outline* et place le curseur dans la recherche de la branche (`Enter` / `Shift+Enter` passent à la correspondance suivante / précédente). |
| `Ctrl+Shift+H` | Ouvre la fenêtre *Search and replace* du livre. |
| `a` | **Annotate selection** : crée une note sur le texte sélectionné dans une partie. |
| `Alt+PageDown` / `Alt+PageUp` | Affiche l'onglet suivant / précédent, en parcourant les onglets de tous les volets dans l'ordre de la disposition, puis en recommençant. |

Une touche sans `Ctrl`, `Alt` ni `Meta` (comme `+`, `s`, `r`, `e`, `a`, `/`) ne fonctionne que lorsqu'aucun champ de texte n'a le focus, de sorte qu'elle
ne gêne jamais la saisie. Les raccourcis fonctionnent dans l'onglet de l'histoire du livre ouvert, et pas tant qu'une autre fenêtre est
ouverte par-dessus. Les boutons indiquent leur touche dans l'info-bulle, et le menu de la dernière partie l'affiche après *Edit*, *Regenerate* et *Swipe*. Sur un Mac, `Cmd` fonctionne là où une touche indique `Ctrl` (sauf si vous avez attribué cette touche `Cmd` à une autre action). Vous pouvez changer chaque touche dans
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Supprimer une partie

**Delete** retire la partie de l'histoire. Les parties qui la suivaient restent et prennent la suite de la partie qui la précédait : supprimer une partie au milieu de l'histoire ne fait donc que l'enlever. Si vous supprimez la dernière partie, celle qui la précède devient la nouvelle fin de la branche.

<a id="deleting-many-parts-at-once"></a>

### Supprimer plusieurs parties à la fois

Le menu des réglages (⚙) propose **Mass delete**. Quand vous l'activez, une case à cocher apparaît à gauche de chaque partie, ainsi qu'une barre sous l'histoire indiquant le nombre de parties cochées et un bouton **Delete**. Cochez les parties dont vous voulez vous débarrasser (les coches sont conservées pendant que vous faites défiler la page, l'histoire ne chargeant qu'une fenêtre de parties à la fois) ; **Shift + clic** sur une case coche (ou décoche) toutes les parties situées entre elle et celle sur laquelle vous aviez cliqué auparavant ; une partie cochée est teintée de rouge. Appuyez ensuite sur **Delete** : après confirmation, les parties sont supprimées une à une, avec une barre de progression qu'on ne peut pas interrompre. Elles sont supprimées comme le serait une partie seule : les parties qui suivaient une partie supprimée prennent la suite de celle qui la précédait, et les parties supprimées vont à la corbeille. L'histoire est alors réaffichée et la suppression groupée est désactivée. **Cancel** dans la barre, ou un nouveau choix de **Mass delete**, la désactive sans rien supprimer. Lancer une génération la désactive aussi. Une partie cochée sur laquelle travaille une fenêtre ou une traduction est laissée dans l'histoire, et Marginalia indique ce qui l'occupe.

![La suppression groupée avec quelques parties cochées](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Retravailler une partie

**Regenerate** et **Swipe** n'agissent que sur la dernière partie et l'écrivent à partir de zéro. **Redraft** fonctionne sur n'importe quelle partie, même ancienne et située au milieu de l'histoire, et conserve ce que vous ne demandez pas de changer. Choisissez **Redraft** dans le menu de la partie :

1. Écrivez ce qui doit changer dans **Instructions for the redraft** : *ajoute des dialogues entre les deux personnages*, *allonge le combat*, *supprime l'explication sur la carte*, *garde la fin telle quelle*. Si les instructions sont vides, la partie est réécrite avec les mêmes événements.
2. Choisissez **Length** si la partie doit devenir **Shorter** ou **Longer** (la valeur par défaut est **Same length**) : une phrase qui le demande est ajoutée après vos instructions (voir [Redraft Shorter Prompt et Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Choisissez **Redraft**. Le texte s'affiche au fur et à mesure dans **Redrafted text** ; **Stop** l'arrête avant la fin. Choisissez **Redraft again** pour un nouvel essai, avec d'autres instructions si vous le souhaitez. **Differences** montre, mot à mot, ce qui a changé par rapport à la partie.
   Quand la partie a des [annotations](annotations.md) ouvertes, **Deal with the open annotations of the part** (cochée au départ) les transmet également au modèle, et **Apply** les marque comme résolues.
3. Le texte retravaillé est un champ que vous pouvez encore modifier (l'icône dans son coin l'agrandit pour afficher tout le texte), et **Differences** tient compte de vos modifications. **Apply** remplace le texte de la partie par celui-ci ; **Close** l'abandonne. Rien ne change dans le livre avant **Apply**.

![La fenêtre de réécriture : les instructions, le nouveau texte et les différences](../../images/redraft-dialog.png)

Le modèle reçoit les [prompts de réécriture](prompts.md#redraft-prompt) : la partie, vos instructions, l'histoire qui précède la partie (l'histoire plus ancienne sous forme de [résumés](summaries.md) là où il en existe de valides, le reste sous forme de texte, en commençant par la partie la plus récente quand tout ne tient pas), autant de l'histoire qui suit la partie qu'il en rentre (jusqu'à un quart de la place disponible), le lore que les lorebooks donnent maintenant à cette partie (recalculé pour le tour de la partie, de sorte qu'une modification d'une entrée se répercute sur la réécriture ; le lore avec lequel la partie a été écrite n'est utilisé que lorsque le livre n'a aucun lorebook), le point de vue, le temps et le style du livre, ainsi que le cadre de la scène, le personnage point de vue, les personnages présents et les instructions du tour dont la partie est issue. L'histoire qui suit la partie est fournie pour que le nouveau texte continue d'y mener : les événements sur lesquels s'appuient les parties suivantes doivent rester.

La partie conserve sa place, son résumé, ses images et la manière dont elle a été générée ; le texte, ses mots et ses tokens sont remplacés, et la partie est considérée comme modifiée. Appliquer la réécriture est une modification au même titre que **Save** dans l'éditeur : les [résumés](summaries.md) qui décrivent l'ancien texte deviennent donc obsolètes, et Marginalia indique combien. Un résumé placé sur la partie elle-même en fait partie.

Quand un résumé décrit la partie (elle en a un, ou une partie plus récente de la branche en a un), la fenêtre propose la case à cocher **Revalidate the summaries this redraft makes outdated**, décochée au départ. Cochez-la quand les résumés disent toujours ce qu'il faut (la réécriture a changé la formulation, pas ce qui se passe) : **Apply** recalcule alors leur empreinte (hash) et ils restent valides. Laissez-la décochée quand les événements ont changé, et refaites les résumés.

La fenêtre ne bloque pas l'histoire, voir [Travailler à côté de la fenêtre](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Travailler à côté des fenêtres de réécriture et d'annotation

Sur un ordinateur, les fenêtres **Redraft** et **Annotate with AI** se placent à droite de l'histoire et la laissent utilisable : vous pouvez lire, faire défiler et modifier l'histoire pendant que le modèle écrit. Faites glisser une fenêtre par son titre pour la déplacer, ou par son bord pour la redimensionner. La flèche (⌄) du titre replie la fenêtre dans le [panneau des exécutions](#the-panel-of-the-runs), en bas à gauche de la page : le modèle continue, **Open** (ou un clic sur l'entrée) fait revenir la fenêtre et **Stop** arrête le modèle (une fois qu'il a terminé, **Close** ferme la fenêtre). Sur un téléphone, les fenêtres recouvrent toujours l'histoire, mais elles se replient de la même façon.

![La fenêtre de réécriture à côté de l'histoire pendant que le modèle écrit, et l'exécution dans le panneau en bas à gauche](../../images/redraft-beside-story.png)

**Close et Stop sont deux choses différentes.** Le bouton **Stop** propre à la fenêtre arrête le modèle, et la fenêtre reste avec ce qui est arrivé. **Close** pendant que le modèle travaille ne l'arrête pas : la fenêtre se replie dans le panneau et le modèle continue dans sa file d'attente ; sa réponse se trouve dans la fenêtre quand vous la rouvrez. Fermez une fenêtre dont le modèle a terminé, ou choisissez **Close** pour elle dans le panneau, et elle disparaît ; fermer le livre ou l'onglet du navigateur arrête aussi une fenêtre repliée. Il en va de même pour les autres fenêtres qui attendent un modèle : un **summary** (ainsi que *Create summaries* et *Rewrite all summaries*), le [Reviewer](../extensions/reviewer.md), la description du livre, les générateurs de lore et de plan, les générateurs d'images et de mangas, et le rédacteur de personas de Beta Readers. Les fenêtres *Studio* et *Convert* du livre audio ne bloquent pas non plus la page ; les fermer n'a jamais arrêté la conversion.

Tant qu'une fenêtre est ouverte (ou repliée) sur une partie, celle-ci indique à côté de son menu ce qu'elle est en train de faire (*Redrafting · The book*), et **Regenerate**, **Swipe**, **Redraft**, **Annotate with AI**, **Merge into previous** et **Delete** sont désactivés pour cette partie, afin que la fenêtre ne perde pas sa partie. Il reste possible de modifier la partie. Fermer le livre ferme ses fenêtres et arrête leurs modèles. Une partie sur laquelle travaille un [traducteur](../extensions/real-language-translator.md) affiche de la même façon *Translating the speech of the part...*, et deux traducteurs ne travaillent jamais en même temps sur une même partie : le second signale que la partie est en cours d'utilisation.

- Quand vous choisissez **Apply** pour une réécriture de la partie entière et que la partie a été modifiée après l'ouverture de la fenêtre (vous l'avez modifiée entre-temps), Marginalia vous interroge d'abord : **Differences** compare alors la partie telle qu'elle est maintenant avec la réécriture, pour que vous voyiez ce que l'application remplacerait ; choisissez **Apply anyway** ou **Cancel**. Une réécriture qui [s'applique d'elle-même](annotations.md#annotating-every-new-part-automatically) ne le fait pas quand la partie a été modifiée : la fenêtre vous attend à la place.
- Quand la partie a été supprimée avant que vous n'appliquiez la réécriture avec **Apply** ou n'ajoutiez les annotations, la fenêtre le signale, n'écrit rien et se ferme.
<a id="the-panel-of-the-runs"></a>

### Le panneau des tâches en cours

Tout ce qui travaille en ce moment sur vos livres avec un modèle est listé en bas à gauche de chaque page : une génération, une
réécriture ou une annotation, une traduction par le traducteur [Real Language](../extensions/real-language-translator.md) ou
[Conlang](../extensions/conlang-translator.md), une réécriture des résumés, le Knowledge Tracker qui lit l'histoire, une conversion [Audiobook](../extensions/audiobook.md), une commande de
la barre de commandes qui prend un moment (*Draft instructions*, un résumé... : sa fenêtre se tient sur le côté et se replie comme les autres), un
[agent](../agents.md) au travail. Les
fenêtres dans lesquelles vous attendez une réponse sont aussi listées pendant que le modèle répond : **Impersonate**, l'assistant d'aide, une traduction
rapide, le concepteur Conlang, une discussion de Side Query (et le nommage de son onglet), Beta Readers ou l'assistant d'intrigue. Le panneau liste vos
tâches depuis **toutes vos pages ouvertes** (un autre onglet, le téléphone), et pas seulement celles lancées sur cette page. Si rien n'est en cours, rien ne s'affiche.
La fenêtre des Knowledge et State Trackers est elle aussi une entrée du panneau : fermée pendant que le modèle travaille, elle s'y replie.

![Le panneau des tâches ouvert : la réécriture qui y est repliée, avec la fin du texte du modèle, Open et Stop](../../images/runs-panel.png)

- **Fermé**, c'est une petite barre : la première tâche, le nombre des autres (*Translating the speech of the part... · 2 more*) et une barre animée
  tant qu'un modèle travaille. Cliquez dessus pour ouvrir la liste ; elle s'ouvre d'elle-même quand vous y repliez une fenêtre.
- **Ouvert**, il montre pour chaque tâche ce qu'elle fait, le livre, depuis combien de temps elle tourne, ce qu'elle attend et la fin de ce que le modèle écrit :
  - *Waiting for the model: 2 requests before this one* quand le modèle est occupé par d'autres requêtes (voir
    *Connections* dans [Fournisseurs d'inférence](../inference-providers.md)) ;
  - *The model is thinking...* ou *The model is writing...*, avec en dessous la fin de sa réflexion ou de sa réponse ;
  - *Waits for you* quand la tâche attend une décision de votre part (une réécriture à appliquer, une proposition du Knowledge Tracker à examiner,
    la question du Prompt Inspector avant une génération, une commande de l'assistant d'intrigue à autoriser).
- **Stop** arrête la tâche, où qu'elle ait été lancée. **Open**, ou un clic sur l'entrée, affiche de nouveau une fenêtre repliée (uniquement sur la
  page où elle a été ouverte) ou la tâche elle-même ; le bouton devient **Review** quand la tâche vous attend. Une tâche du Knowledge Tracker ouvre son
  livre sur cette page (si aucun autre livre n'y est ouvert ; sinon, on vous demande d'abord de fermer celui-ci), passe à l'onglet Knowledge
  et affiche la révision. Le **Stop** d'un agent le met en pause. **Close** ferme une fenêtre pour de bon (et arrête son modèle).
- **Ce qui est terminé** reste dans la liste pendant deux heures, sous ce qui est en cours, avec son issue (*Completed*, *Failed*) et sa durée : une
  traduction, des résumés, ce qui a suivi une partie, la session d'un agent, une importation, un travail qui a continué après que vous avez quitté sa page. **Close**
  le retire de la liste. Une génération de l'histoire et les tâches que vous avez arrêtées ne sont pas conservées.
- Sur un ordinateur, vous pouvez déplacer le panneau par sa poignée (⋮ à sa gauche) ; il reste là où vous le laissez dans ce navigateur. Dans la moitié inférieure de
  la page, il s'étend vers le haut quand vous l'ouvrez, comme dans son coin, et il est toujours maintenu à l'intérieur de la page. Quand il se trouve là où est le bouton
  rond de l'[assistant d'aide](../administration/help-assistant.md) (par-dessus un livre, tous deux sont dans le coin inférieur gauche), le bouton se pousse sur le côté
  et revient quand la place est libre.

Quand une tâche que vous avez lancée se termine après la fermeture de sa page, une autre de vos pages ouvertes envoie sa [notification](../account.md#notifications)
(pour les tâches qui en ont une, comme la réécriture des résumés).

**Ce qui est refusé pendant qu'une tâche tourne.** La partie suivante n'est pas générée tant qu'une fenêtre de [réécriture](#redrafting-a-part) du livre est
ouverte (fermez-la, ou appliquez-la, d'abord) ou tant qu'une commande de la barre de commandes est sur le point de générer. Une partie n'est pas fusionnée avec la partie
précédente tant qu'une fenêtre ou une traduction travaille sur celle-ci, et la fonction de recherche et remplacement laisse de côté la partie qu'une génération est en train d'écrire (elle est
comptée comme ignorée). Un [agent](../agents.md) ne démarre pas sur un livre ouvert dans une fenêtre ou sur lequel autre chose travaille. Quand
plusieurs tâches attendent le même modèle, votre prochaine génération passe avant l'annotation, la traduction ou l'audio de la partie qui la précède.

<a id="redrafting-only-a-passage"></a>

### Réécrire seulement un passage

Pour réécrire quelques phrases et laisser le reste de la partie intact, sélectionnez-les dans le texte de la partie et faites un **clic droit** (un
appui long sur un téléphone) : le menu propose **Redraft selection**. (Le menu ☰ de la partie ne le propose pas, car l'ouvrir peut
faire perdre la sélection dans certains navigateurs.) La fenêtre fonctionne comme ci-dessus, à deux différences près : elle montre le **Selected text**, et la
réécriture ne contient que le texte qui le remplace. Le modèle reçoit la partie entière avec la sélection signalée, ainsi que l'histoire et le lore
qui l'entourent, de sorte que le nouveau passage s'enchaîne avec les phrases qui le précèdent et le suivent. **Differences** compare la sélection avec le
texte réécrit ; **Apply** met le texte réécrit à la place de la sélection et conserve le reste de la partie, y compris l'espace
ou le saut de ligne aux bords de la sélection. S'il y a des [annotations](annotations.md) ouvertes, la case à cocher ne propose que celles
dont le passage chevauche la sélection. Si la partie a été modifiée après votre sélection (dans une autre fenêtre), **Apply** refuse
et vous devez sélectionner de nouveau le texte. Pendant que la partie est en cours de modification, c'est la sélection faite dans l'éditeur qui est utilisée, et la modification est d'abord enregistrée.


<a id="what-follows-a-generated-part"></a>

### Ce qui suit une partie générée

Quand une partie que vous avez générée (depuis la page ou la barre de commandes) est terminée, le livre peut en faire davantage de lui-même, dans cet ordre :

1. **Annotate** : l'[annotation automatique](annotations.md#annotating-every-new-part-automatically) relit la partie.
2. **Mark phrases** : la [liste des expressions à surveiller](annotations.md#watching-for-phrases) annote les expressions qu'elle trouve (sans modèle).
3. **Redraft** : la partie est réécrite pour tenir compte des notes.
4. **Translate** : les traducteurs [Real language](../extensions/real-language-translator.md) et [Conlang](../extensions/conlang-translator.md) traduisent ses répliques.
5. **Knowledge** : le [Knowledge Tracker](../extensions/knowledge-tracker.md) la lit.
6. **Audio** : l'[Audiobook](../extensions/audiobook.md) la convertit en audio.

Seules les étapes que le livre a activées sont exécutées. Elles s'exécutent sur le serveur, la page peut donc être fermée, et elles forment une seule entrée dans le
[panneau des tâches en cours](#the-panel-of-the-runs) : *After part 14: Annotate ✓ · Redraft … · Translate*, avec le texte du modèle et un seul
**Stop**. Ce qui modifie le texte passe en premier, pour que le tracker et l'audio reçoivent le texte final. Une étape qui vous attend (des notes ou une réécriture
à choisir) ouvre sa fenêtre, et l'entrée propose **Review** pour l'ouvrir dans une autre page.

- **Stop**, la fermeture d'une fenêtre qui vous attend ou l'échec d'une étape mettent fin à l'enchaînement à cet endroit : ce qui a été fait est conservé, le reste n'est pas exécuté, et un
  message indique ce qu'il reste à faire à la main (chaque étape a sa propre action sur la partie).
- Pendant que la **réécriture** tourne, la partie suivante ne peut pas être générée (on vous indiquera quelle tâche l'empêche) ; pendant que les autres étapes tournent, elle peut l'être.
- La partie ne peut pas être supprimée tant que son texte n'est pas définitif ; la générer de nouveau met fin à ce qui suivait sa version précédente.
- Un [agent](../agents.md) effectue ces étapes par ses propres commandes : rien ne suit une partie qu'un agent a générée.
<a id="merging-a-part-into-the-previous-one"></a>

## Fusionner une partie avec la précédente

On ne peut pas demander de façon fiable à un modèle qui s'est arrêté au milieu d'une phrase (limite de réponse, connexion coupée) de « continuer » le même texte. Faites plutôt écrire la partie suivante (*continue à partir de l'endroit où la dernière partie s'est arrêtée*), puis réunissez les deux avec **Merge into previous part** dans le menu de la seconde. Un écran de vérification s'ouvre :

- **Join the texts with** : une ligne vide, un saut de ligne, une espace ou rien. Le choix est présélectionné d'après la fin du texte précédent : un nouveau paragraphe après un texte qui terminait une phrase, une espace après un texte coupé.
- Les champs **scene setting**, **POV character**, **present characters** et **instructions** des deux tours, combinés dans des champs que vous pouvez modifier. Ce que les deux tours ont en commun au début n'est conservé qu'une fois (« Écris le duel. Reste bref » et « Écris le duel. Ajoute de la pluie » donnent le premier, suivi de « Ajoute de la pluie » à la ligne).
- **Data** : ce que les deux parties conservent, valeur par valeur (par exemple les [variables](../templates/macros.md) de l'histoire et les données des extensions), en indiquant si la valeur est identique, différente ou présente sur une seule des parties. La partie fusionnée garde la valeur de la **partie la plus récente** (c'est là qu'en est l'histoire), sauf si vous choisissez pour elle la valeur de la partie précédente ou si vous écartez la valeur. Les valeurs identiques sont masquées tant que vous ne demandez pas à les voir.

![L'écran de vérification avant la fusion d'une partie avec la précédente](../../images/part-merge-dialog.png)

La partie précédente conserve sa place, son résumé et les informations sur sa génération (prompt, modèle, durées) ; elle reçoit le texte réuni, le raisonnement et les images réunis, et ses mots et ses tokens sont recomptés. La partie fusionnée est supprimée (elle se trouve dans la [Corbeille](../trash.md)) et ce qui la suivait continue à partir de la partie précédente. Les résumés qui couvrent les deux parties deviennent obsolètes, comme après une modification. L'[historique](version-history.md#backups-copies-and-the-trash) de la partie fusionnée est supprimé, et la partie qui subsiste a le texte réuni comme version **Merged**. La fusion est impossible quand la partie est la première du livre, ou quand la partie qui la précède a d'autres continuations (des swipes de la partie) : supprimez-les ou faites-en d'abord une branche.

## Images

Une partie peut avoir des images : une carte, le portrait d'un personnage, une illustration. Choisissez **Images** dans le menu de la partie pour ouvrir la liste de ses images.

![La boîte de dialogue Images d'une partie](../../images/images-dialog.png)

- **Add image** (ou le dépôt d'un fichier dessus) envoie une image PNG, JPEG, GIF ou WebP de 10 MB au maximum. Les images WebP sont converties en PNG à l'envoi, car les fichiers Word et PDF ne peuvent pas contenir de WebP.
- **Caption** est la légende affichée sous l'image. Elle peut être vide.
- **Position in the part** est une grille 3x3. La colonne correspond au côté du texte (gauche, centre, droite), la ligne à l'emplacement dans celui-ci : le haut est avant le texte, le milieu est au milieu du texte, le bas est après. Cliquez sur une case pour choisir.
- **Text flows around the image** permet au texte de contourner l'image au lieu de passer au-dessus et en dessous. À gauche ou à droite, le texte court à côté de l'image. Dans la colonne du milieu, le texte se trouve des deux côtés : quelques blocs du texte (environ 400 caractères, deux blocs au moins) à la hauteur de cette ligne forment deux colonnes, la première moitié à gauche de l'image et le reste à droite, de sorte que le texte se lit en descendant la colonne de gauche puis se poursuit dans celle de droite. Deux images au même emplacement sont placées l'une au-dessus de l'autre entre les colonnes. Quand le texte ne permet pas de former deux colonnes (un seul paragraphe, ou des blocs déjà pris par la bande du dessus), l'image constitue un bloc à part, centré.
- **Width** est la largeur de l'image, en pourcentage de la largeur du texte. **Automatic** conserve la taille de l'image (jamais plus large que le texte ; une image entourée de texte des deux côtés fait 30 %). Une image à côté de laquelle court le texte occupe au plus 60 %, et une image avec du texte des deux côtés au plus 40 %, afin que le texte garde de la place. La hauteur suit les proportions de l'image.
- Le bouton en forme de corbeille retire l'image de la partie.

![La position d'une image : au milieu, avec le texte qui la contourne](../../images/images-position.png)

**Preview as in the viewer** (un bouton de la boîte de dialogue, et la même entrée dans le menu de la partie quand celle-ci a des images) montre la partie telle que la [visionneuse](publishing.md) l'affiche, avec le style de texte du livre : les images là où vous les avez placées, et un sélecteur pour un écran large ou étroit (téléphone). L'aperçu utilise le texte tel qu'il est actuellement dans l'éditeur, enregistré ou non.

![L'aperçu : le texte sur deux colonnes avec l'image entre elles](../../images/images-preview.png)

L'éditeur d'histoire lui-même n'utilise pas la position : il affiche les images sous le texte de la partie, sous forme de liste. La position est utilisée par la visionneuse et par les [exports](export.md#images).

L'endroit du texte où va une image ne dépend pas de numéros enregistrés avec elle : le texte est coupé entre ses blocs (les paragraphes, les listes, les citations et les blocs de code ne sont jamais coupés), si bien que les images restent à leur place quand vous modifiez le texte. Le milieu est la limite entre deux blocs la plus proche du milieu du texte ; une image placée en bas et contournée par le texte est insérée avant le dernier bloc, pour qu'au moins ce bloc coure à côté d'elle. Les images situées au même emplacement restent dans l'ordre de la liste ; celles qui se suivent au même emplacement (et ne laissent pas le texte les contourner) sont alignées sur une rangée quand elles y tiennent. Le PDF et Word le font pour les images qui ont une largeur définie.

Les images **ne font pas partie du texte**. Le modèle ne les voit jamais, elles ne sont pas dans le prompt, elles ne comptent pas comme des tokens et elles ne changent rien aux [résumés](summaries.md). Ce n'est pas non plus du Markdown : un lien `![](...)` écrit dans le texte n'est pas une image de la partie, utilisez plutôt **Images**.

Bon à savoir :

- **Regenerate** conserve les images de la partie, même quand la génération échoue. **Swipe** écrit une nouvelle partie (une nouvelle version à côté de l'ancienne), qui commence sans images. **Branch Story** copie les images dans la nouvelle partie.
- Les images appartiennent à votre compte. Dans la [visionneuse](publishing.md), les lecteurs d'un livre publié les voient aussi, sauf si vous décochez **Show the images to readers** dans l'onglet *About* du livre.
- Une [sauvegarde](backups.md) retient quelles images possède une partie, mais pas les fichiers des images. La restauration d'une sauvegarde dans un autre compte ou une autre installation donne des parties sans leurs images.
- Retirer une image d'une partie ne fait que la détacher de celle-ci. Le fichier est conservé et reste répertorié dans les [Ressources](../resources.md), où vous pouvez le télécharger, le remplacer ou le supprimer. Le supprimer à cet endroit le retire de toutes les parties qui l'utilisent. Le fichier lui-même reste dans le dossier de données.

<a id="summaries"></a>

## Résumés

Le bouton **Summaries** de la barre inférieure (à gauche du menu des réglages ⚙) ouvre la vue d'ensemble des résumés de la branche, où vous pouvez les modifier, les supprimer et les fusionner en méta-résumés. L'infobulle du bouton indique combien de tokens les résumés utilisés occupent dans le prompt. Voir [Résumés](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## La part du contexte qu'occupe l'histoire

Le menu des réglages (⚙) propose **Branch Tokens**. Cette entrée montre, avant toute génération, ce que l'histoire de la branche active occupe dans le prompt : une barre pour l'histoire **sans les résumés** (toutes les parties) et **avec les résumés** (les résumés et les parties qui suivent le plus récent), ainsi qu'un tableau avec les parties, les tokens et la proportion du **budget du prompt** (le contexte du modèle du livre moins la place réservée à la réponse). Seuls comptent les résumés qui décrivent encore l'histoire ; ceux qui ne correspondent plus sont signalés, et ils sont abandonnés lorsqu'une partie est générée. Le lore, le modèle système et les instructions du tour prennent de la place sur ce même budget. Sans modèle ayant une taille de contexte définie, le tableau n'indique aucune proportion.

![Branch Tokens](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Quelles entrées de lore ont été utilisées

**Lore Usage** dans le menu des réglages (⚙, **Analysis**) indique quelles entrées du lorebook du livre les générations ont utilisées et lesquelles ne l'ont jamais été, ce qui permet d'élaguer un lorebook d'après ce qu'il fait plutôt qu'au jugé. Chaque génération enregistre les entrées qui sont entrées dans son prompt (et les tokens de chacune) ; la fenêtre en fait le total sur l'ensemble des parties :

- **Parts** choisit ce qui est compté : la **Active branch** (branche active), ou **All branches**, toutes les branches et tous les swipes du livre.
- **From part** et **To part** limitent la plage, numérotée comme dans le plan (la première partie d'une branche est 1 ; pour toutes les branches, le numéro indique la profondeur de la partie dans l'arbre) ; laissez-les vides pour aller du début à la fin.
- **Show** conserve les entrées qui ont été **Never used** (jamais utilisées), **Sometimes used** (parfois utilisées) ou **Always used** (toujours utilisées) dans les parties comptées.

![La fenêtre Lore Usage](../../images/lore-usage.png)

Le tableau comporte une ligne pour chaque entrée des lorebooks du livre, les plus utilisées en premier : son lorebook, si elle a été utilisée jamais, parfois ou toujours, dans combien de parties (parmi celles qui ont un enregistrement, avec le pourcentage), les tokens qu'elle a coûtés au total et par utilisation, ainsi que la première et la dernière partie qui l'ont utilisée. Cliquez sur un en-tête pour trier. Une entrée qui a été utilisée auparavant mais qui ne figure plus dans les lorebooks du livre (supprimée, déplacée, ou dont le lorebook est désactivé ou n'est plus celui du livre) reste dans la liste avec la mention *not in the lorebook now* ; une entrée supprimée n'a pas de nom.

Seules les parties qui ont un enregistrement sont comptées : une partie tapée à la main, écrite avant que Marginalia ne conserve cet enregistrement, ou écrite quand le livre n'avait pas de lorebook n'en a aucun, et la fenêtre indique combien il y en a. Les entrées *Always used* pourraient être des entrées constantes, les entrées *never used* sont des candidates à la suppression ou à un meilleur filtre ; [**Preview activation**](../lorebooks/entries.md#preview-activation) dans l'éditeur de lorebook montre pourquoi une entrée ne se déclenche pas actuellement.

<a id="text-styles"></a>

## Styles de texte

Le menu des réglages (⚙) dans la barre du bas contient **Appearance → Change Styles For Text**, un menu avec une entrée par style, triées par nom.
Pour savoir comment créer un style, consultez le [guide des styles](styling-guide.md).
Un style détermine l'aspect du texte des parties : police, taille, couleurs, alignement, titres... L'application fournit deux styles qui ne peuvent pas être modifiés : **Normal** (l'aspect de l'application) et **Book** (un style de lecture proche d'un livre, celui qu'utilise la [visionneuse](publishing.md)), et vous pouvez créer les vôtres dans [Settings → Styles](../account.md#styles).

- La première entrée, **Default (...)**, suit votre *style par défaut* (celui marqué dans *Settings → Styles*, Normal si vous n'en avez choisi aucun). Un nouveau livre n'a pas de style propre et affiche celui-là.
- Choisir une autre entrée enregistre le style **dans le livre**, il remplace donc le style par défaut pour ce livre uniquement ; l'entrée cochée est celle que le livre a actuellement. **Default** annule ce choix.
- Un style que vous supprimez est remplacé par votre style par défaut dans les livres qui l'utilisaient.

![Appearance, Change Styles For Text : les styles au choix](../../images/story-style-menu.png)

Dans le style **Book**, les paragraphes sont justifiés et les mots longs sont coupés automatiquement, à l'aide du dictionnaire de la **Language** du livre (définie dans l'[onglet About](managing-books.md#the-about-tab)). La césure est effectuée par le navigateur ; pour quelques langues rares, il n'a pas de dictionnaire et le texte n'est tout simplement pas coupé.

Les livres sur lesquels l'ancien interrupteur *Change Styles For Text* était activé continuent d'afficher le style Book jusqu'à ce que vous choisissiez une autre entrée.

<a id="highlighting-generated-text"></a>

## Mettre en évidence le texte généré

Le menu des réglages (⚙) contient aussi l'option à cocher **Highlight Generated Text**. Tant qu'elle est activée, les mots écrits par un modèle sont mis en évidence dans chaque partie, si bien que ce que vous avez ajouté ou réécrit ressort. Marginalia suit le texte à travers les [versions de la partie](version-history.md) : chaque version est superposée à la précédente, et les mots qu'elles ont en commun conservent leur auteur ; ainsi, une phrase que vous avez tapée dans un texte généré reste la vôtre, quel que soit le nombre de fois où le modèle réécrit le reste. Une partie que vous n'avez jamais modifiée est mise en évidence en entier ; une partie que vous avez écrite vous-même n'a rien de mis en évidence. Ce qu'un agent a écrit compte comme étant du modèle. L'option n'est pas enregistrée : elle est de nouveau désactivée quand la page est rouverte.

Une partie dont l'[historique est désactivé](version-history.md) n'a pas de versions à suivre : elle est comparée au texte que le modèle a généré en premier. La mise en évidence fonctionne aussi sur le [téléphone](../phone.md).

Le même décompte donne la proportion : l'onglet **Info** du livre comporte **Authorship of the branch** avec un bouton **Calculate**, qui indique quel pourcentage des mots de la branche active vous avez écrit et quel pourcentage un modèle a généré, et [l'export](export.md) peut terminer le fichier par une déclaration à ce sujet.

![Texte généré mis en évidence et menu des réglages](../../images/highlight-generated.png)

<a id="commands"></a>

## Commandes

À côté du menu situé sous l'histoire se trouve une **ligne de commande** : tapez `/` pour voir les commandes, choisissez-en une et appuyez sur **Enter** (ou sur le bouton de lecture) pour l'exécuter. Ce qu'une commande renvoie s'affiche dans une petite fenêtre au-dessus de la ligne. Consultez [Commandes](../commands/index.md) pour savoir comment écrire les arguments, ce que montre l'aide et comment arrêter une commande qui prend du temps. Pour l'instant, la ligne de commande ne se trouve que dans l'onglet de l'histoire de la mise en page pour ordinateur.
<a id="search-and-replace"></a>

## Rechercher et remplacer

Le menu des paramètres (⚙) propose aussi **Clear history of the book** et **Empty trash of the history**, voir [Historique des versions](version-history.md#deleting-versions).

Le menu des paramètres (⚙) propose aussi **Search and replace**, qui change un mot, un nom ou une expression dans toute l'histoire en une seule fois. La fenêtre comporte un champ **Search for**, un champ **Replace with** et les options suivantes :

![Le menu des paramètres avec Search and replace](../../images/story-settings-menu.png)

![La fenêtre Search and replace avec une recherche saisie](../../images/search-replace-dialog.png)

| Option | Par défaut | Signification |
|---|---|---|
| **Search by regex** | désactivée | Le texte recherché est une [expression régulière](../regular-expressions.md) et le remplacement peut utiliser ses groupes (`$1`). Sinon, le texte est recherché tel qu'il est saisi. |
| **Case sensitive** | activée | Un texte n'est trouvé qu'avec la casse que vous avez saisie (*John* ne trouve pas *john*). Désactivée : la casse n'a pas d'importance. Verrouillée tant que **Search by regex** est activée. |
| **Search in summaries** | activée | La recherche et les changements portent aussi sur les [résumés](summaries.md). |
| **Search in all branches** | désactivée | La recherche porte sur toutes les [branches](branches-and-story-tree.md), sinon uniquement sur la branche active. |
| **Revalidate all summaries** | activée | Après le remplacement, tous les [résumés](summaries.md) du livre sont de nouveau valides, voir ci-dessous. |

Avec une expression régulière, la casse est toujours prise telle qu'elle est saisie ; commencez l'expression par `(?i)` pour l'ignorer. Appuyez sur **Search** (le bouton à droite des champs ; sur téléphone, en dessous). La barre de progression indique l'avancement et **Stop**, à côté, interrompt la recherche. Une recherche ne change rien.

Le tableau liste chaque partie de l'histoire et chaque résumé contenant une correspondance, avec son type et son identifiant. Ouvrez une ligne pour voir les correspondances qu'elle contient : le texte autour de la correspondance tel qu'il est et tel qu'il sera après le remplacement. Une correspondance ou un remplacement trop long pour être affiché est noté *[searched text]* ou *[replace text]*.

![Les correspondances d'une recherche, la première partie ouverte](../../images/search-replace-found.png)

Appuyer sur **Enter** dans le champ **Search for** ou **Replace with** a le même effet que **Search**.

Une fois la recherche terminée, les champs et les options sont verrouillés et le bouton **Replace** est activé. **Search again** oublie ce qui a été trouvé et déverrouille la fenêtre, pour que vous puissiez modifier la recherche. **Replace** change l'histoire : la fenêtre est entièrement figée (même **Stop** ne fonctionne pas) jusqu'à la fin de l'opération, après quoi elle est de nouveau vide. Les parties remplacées sont marquées comme modifiées, comme si vous les aviez modifiées vous-même.

Un remplacement dans le texte que décrit un [résumé](summaries.md#when-summaries-become-outdated) rendrait ce résumé obsolète. Quand **Revalidate all summaries** est activée, Marginalia recalcule la valeur de contrôle de chaque résumé du livre (y compris ceux de toutes les branches, ceux que le remplacement n'a pas touchés et ceux qui étaient déjà obsolètes), de sorte qu'ils sont tous valides ensuite. Cela rend aussi valide un résumé obsolète sans que son texte ait été examiné : utilisez donc cette option quand vous savez que les résumés disent toujours ce qu'il faut.

Quand l'option est désactivée, seuls les résumés couverts par la recherche sont mis à jour. Ceux qu'elle ne couvre pas (les résumés des branches non parcourues, qui partagent leurs parties antérieures avec la branche active ; ou tous les résumés quand la recherche ne porte pas sur eux) deviennent obsolètes. S'il existe de tels résumés, Marginalia vous indique leur nombre et vous demande s'il faut continuer. Un résumé qui était déjà obsolète le reste.

![L'avertissement concernant les résumés qui deviendraient obsolètes](../../images/search-replace-warning.png)

Dans la [disposition pour téléphone](../phone.md), la même fenêtre place les champs et les boutons les uns sous les autres, et le tableau a une seule colonne qui affiche le type et l'identifiant, puis en dessous la correspondance et le remplacement.

La [vue d'ensemble des résumés](summaries.md#search-and-replace-in-the-summaries) propose la même fenêtre pour les résumés uniquement.

La même opération de recherche et remplacement peut être lancée depuis la [ligne de commande](../commands/index.md#commands-that-come-with-marginalia) avec `/search-replace-parts` ; elle demande confirmation avant de remplacer.

<a id="importing-into-the-book"></a>

## Importer dans le livre

Le menu des paramètres (⚙) propose **Import** (sous **Import & export**). C'est la fenêtre de l'onglet Books qui crée un nouveau livre à partir d'un fichier (voir [Gérer les livres](managing-books.md#creating-a-book)), mais pour le livre dans lequel vous vous trouvez : les parties sont **ajoutées à l'histoire**. La **Source** peut être l'archive zip de fichiers `.md`, un document (Word, LibreOffice, RTF, Markdown, texte brut, EPUB), le zip d'un coffre Obsidian ou le zip d'un projet Scrivener ; chacune a le même texte et les mêmes options que là-bas (le nombre de mots par partie et le niveau de titre des chapitres), et une ligne indique ce que produira l'importation. Les conversations de SillyTavern et de LM Studio ne sont pas proposées : elles forment un arbre de branches, qui n'a pas sa place au milieu d'une histoire.

**Put the parts** indique où elles vont :

- **At the end of the story** : après la dernière partie de la branche active (la première partie d'un livre vide).
- **Before a part** ou **After a part** : choisissez la partie dans la liste (les numéros sont les positions dans la branche active, avec le début du texte). Les parties sont placées entre deux parties : tout ce qui suivait cet endroit, avec toutes ses branches, suit les nouvelles parties, et aucune partie n'est modifiée ni recréée. La fin de l'histoire reste là où elle était (l'histoire est plus longue d'autant de parties). Les résumés qui couvrent cet endroit deviennent obsolètes, car ils décrivent l'histoire sans les nouvelles parties : la fenêtre des [résumés](summaries.md) les affiche et permet de les refaire.

![La fenêtre d'importation d'un livre](../images/book-import-into.png)

Les parties d'une archive sont les fichiers pris dans l'ordre de leurs noms, les nombres contenus dans les noms étant comparés en tant que nombres (`2.md` avant `10.md`), y compris dans les dossiers de l'archive. Les dossiers, les fichiers cachés (`.name`), le dossier `__MACOSX` et les fichiers qui ne sont pas des `.md` sont ignorés. Le fichier constitue le texte de la partie tel quel : il n'est ni envoyé au modèle ni modifié ; toutes les parties sont considérées comme écrites par vous.

L'importation affiche une barre de progression avec le nombre de parties traitées. **Stop** l'arrête après la partie en cours d'enregistrement : les parties déjà ajoutées restent dans l'histoire (l'importation n'est pas annulée), et un message indique combien ont été importées.

<a id="after-an-import"></a>

### Après une importation

Quand les parties sont dans le livre, une fenêtre **Import finished** propose les deux choses qui facilitent la poursuite d'une longue histoire (un livre qui vient d'être importé comme nouveau livre est d'abord ouvert, et la fenêtre s'affiche par-dessus). Les deux se trouvent aussi dans le menu des paramètres (⚙, **Analysis**), vous pouvez donc les faire plus tard ou les refaire :

- **Create summaries...** rédige les résumés de ce qui a été importé, voir [Créer des résumés](summaries.md#create-summaries). Faites-le en premier : un agent verrouille le livre pendant qu'il travaille.
- **Take lore notes with an agent...** lance un [agent](../agents.md) qui lit l'histoire et consigne les personnages, les lieux, les objets et les termes qu'il trouve sous forme d'entrées du lorebook du livre, voir [Notes de lore](../agents.md#lore-notes-of-an-imported-book).

**Not now** ferme la fenêtre sans faire ni l'un ni l'autre.

![La fenêtre après une importation](../../images/import-finished.png)

La même importation dans un lorebook est décrite dans [Importation et exportation](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Exporter l'histoire

Le menu des paramètres (⚙) propose aussi **Export story**, qui enregistre la branche active sous forme de fichier texte, Markdown, HTML, Word, PDF ou EPUB. Voir [Exporter un livre](export.md).

<a id="what-the-model-gets"></a>

## Ce que reçoit le modèle

Pour chaque nouvelle partie, Marginalia envoie :

1. Le **modèle principal** comme message système : rôle, entrées du [lorebook](../lorebooks/index.md), point de vue, temps du récit, style et [résumés](summaries.md). Le prompt de jailbreak du [fournisseur d'inférence](../inference-providers.md#general-settings), s'il est activé, vient en premier.
2. Les parties précédentes de la branche active, comme s'il s'agissait des réponses antérieures du modèle lui-même - autant que la [limite de contexte](../protocols.md#limits) peut en contenir, les plus récentes d'abord. Les parties plus anciennes qui ne tiennent pas sont laissées de côté (sauf si un [résumé](summaries.md) les couvre).
3. Le **prompt utilisateur** avec les instructions pour la nouvelle partie.

*Show Prompt*, sur n'importe quelle partie, montre exactement ce qui a été envoyé. Voir [Prompts du livre](prompts.md) pour les modèles de prompt.
