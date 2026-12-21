---
label: Éditeur d'histoire
order: 90
---

# Éditeur d'histoire

L'onglet **Histoire** d'un livre est l'endroit où vous écrivez. Il affiche les parties de la [branche active](branches-and-story-tree.md)
du début à la fin.

![L'éditeur d'histoire](../../images/hero-story-editor.png)

Cette page décrit la disposition sur ordinateur. Sur un téléphone, l'histoire tient en une seule colonne, avec le plan dans un tiroir ; voir
[Utiliser Marginalia sur un téléphone](../phone.md#the-story).

| Zone | |
|---|---|
| **Plan** (à gauche) | Une entrée par partie, `#1`, `#2`... avec l'identifiant de la partie dans la base de données. Cliquez sur une entrée pour faire défiler jusqu'à la partie (les parties qui la précèdent sont chargées d'abord lorsqu'elle n'est pas encore chargée). L'en-tête indique combien de parties compte la branche. Une partie qui a un [résumé](summaries.md) porte une petite icône de document après son entrée. L'extension [Chapter Marker](../extensions/chapter-marker.md) affiche ici les titres des chapitres. |
| **Lorebook** (à gauche, à côté du Plan) | Un aperçu du lore du livre, avec un champ de recherche et une modification rapide du texte d'une entrée ; voir [L'onglet lorebook](#the-lorebook-tab). |
| **Annotations** (à gauche, à côté du Plan) | Les [notes](annotations.md) sur des passages de l'histoire, pour l'ensemble du livre. |
| **Planificateur** (à gauche, à côté du Plan) | Les scènes que vous prévoyez d'écrire, une liste que vous remplissez à la main ; voir [L'onglet planificateur](#the-planner-tab). |
| **Histoire** (au centre) | Le texte de chaque partie, avec son menu (☰) et ses métadonnées à droite, et en dessous la barre inférieure. |
| **Barre inférieure** | Le bouton **Résumés** (icône de liste) et le menu des réglages (⚙) à gauche, la ligne de commande, et le bouton **+** à droite. |

Voici à quoi ressemble un nouveau livre. Tous ces éléments sont des onglets que vous pouvez disposer à votre guise, l'histoire comprise ; voir
[Disposer les onglets](#arranging-the-tabs). Le séparateur entre le panneau latéral et l'histoire peut être déplacé, et Marginalia
se souvient de l'endroit où vous l'avez laissé (il est enregistré avec le livre) et l'y replace quand vous rouvrez le livre.

L'histoire s'ouvre toujours en bas, sur la partie la plus récente. Un long livre n'est pas affiché d'un seul coup : seules les dernières parties sont
chargées, et les précédentes s'ajoutent au-dessus à mesure que vous remontez, sans déplacer la partie que vous lisez. Les parties à
l'autre extrémité sont de nouveau retirées, de sorte qu'il n'en reste pas plus de chargées que ne le prévoit le réglage **Parties chargées à la fois dans l'histoire** de votre
[compte](../account.md) (un champ vide les charge toutes). Si vous faites défiler plus vite que les parties n'arrivent, une mention *Loading
earlier parts* (ou *later parts*) au bord indique qu'il y en a d'autres. Cliquer sur une partie dans le plan, ou en trouver une
avec la recherche, charge les parties qui l'entourent, et commencer une nouvelle partie vous ramène à la fin de l'histoire.

<a id="searching-the-story"></a>

### Rechercher dans l'histoire

Au-dessus du plan se trouve un champ de recherche portant sur le texte de la **branche sur laquelle vous êtes** (la recherche de l'arbre de l'histoire
parcourt toutes les branches). Comme un long livre n'est pas chargé d'un seul coup, la recherche du navigateur (Ctrl+F) ne peut pas trouver
de texte dans les parties qui ne sont pas chargées ; celle-ci le peut.

- Tapez ce que vous cherchez ; la recherche démarre quand vous cessez de taper. Plusieurs mots doivent tous se trouver dans la même partie, une expression
  se met entre guillemets (`"old key"`) et `*` représente n'importe quels caractères (`light*house`). La casse n'a pas d'importance.
- Chaque endroit où figure un mot est une correspondance, et elles sont numérotées sur toute la branche. Sous le champ, vous voyez
  *Match 3 of 27, in part #5* et une barre qui montre où vous en êtes. L'histoire défile jusqu'à la correspondance et charge les parties qui l'entourent
  lorsqu'elles ne sont pas chargées.
- Les boutons **haut** et **bas** mènent à la correspondance précédente et à la suivante (après la dernière, on revient à la première).
  **Enter** dans le champ fait la même chose que le bouton bas, **Shift+Enter** la même chose que le bouton haut.
- Toutes les correspondances des parties chargées sont surlignées dans le texte, celle où vous vous trouvez d'une couleur plus soutenue. Videz le
  champ pour retirer le surlignage.

Sur le téléphone, la recherche se trouve dans le tiroir du plan ; le tiroir se ferme quand il affiche une correspondance, rouvrez-le pour passer à la suivante.

<a id="the-lorebook-tab"></a>

### L'onglet lorebook

L'onglet **Lorebook** du panneau latéral montre le lore du lorebook du livre sans quitter l'histoire : vous n'avez donc pas à
changer d'onglet pour vérifier ce que dit une entrée, ou pour y corriger un mot. Il est relu à chaque fois que vous revenez à l'onglet *Histoire*, si bien que
les modifications faites dans l'onglet *Lorebook* du livre apparaissent aussitôt.

- Le **champ de recherche** en haut n'affiche que les entrées dont le nom, le contenu, la note ou le filtre contient le texte (la casse n'a pas d'importance).
- Le **crayon** d'une entrée ouvre une petite fenêtre avec son nom, son utilisation ou non, le filtre et la façon dont il est recherché, la classification
  de son contenu, le contenu (avec ses [sections](../lorebooks/entries.md#sections), une à la fois) et la note ; **Enregistrer** les écrit (les étiquettes, l'ordre et les réglages d'activation se modifient dans l'onglet *Lorebook* du livre). Rien
  ne peut être modifié pendant qu'un agent travaille sur le lorebook.
- Le **bouton d'agrandissement** (⤢) ouvre l'[éditeur de lorebook en plein écran](../lorebooks/lorebooks.md#editing-in-full-screen) (sur ordinateur uniquement) : celui
  à côté du champ de recherche l'ouvre sur le lorebook, celui d'une entrée sur cette entrée, celui d'un sous-lorebook (avec *Inclure les sous-lorebooks*) sur
  ce lorebook. L'onglet est rechargé quand vous fermez l'éditeur.

- Chaque entrée est une ligne avec son nom et le crayon ; la flèche l'ouvre pour montrer son **contenu** (affiché en Markdown) et le **texte qui l'active** (le
  *Texte/motif de filtrage*, avec une mention quand c'est une expression régulière). Une entrée avec des
  [sections](../lorebooks/entries.md#sections) affiche chacune d'elles sous son nom et sa classification du contenu, et une entrée classée affiche sa
  **Classification du contenu**.
- **Inclure les sous-lorebooks** affiche le lorebook et chacun de ses sous-lorebooks (et les leurs, quelle que soit la profondeur) sur des lignes distinctes, avec leurs entrées
  en dessous ; cliquez sur la flèche d'un lorebook pour masquer ses entrées. Sans cette option, seules les entrées du lorebook du livre sont listées.
- Les entrées et les lorebooks désactivés (ils ne sont pas utilisés pour l'histoire) sont grisés.
- Un livre sans lorebook affiche à la place une mention.

![L'onglet Lorebook avec deux entrées ouvertes](../../images/story-lorebook-tab.png)

![Une entrée avec deux sections dans l'onglet Lorebook : Unnamed et Diary, classée Mature](../../images/lorebook-tab-sections.png)

Comme tous les onglets de l'éditeur, il peut être détaché dans un panneau à part, voir ci-dessous.
<a id="the-planner-tab"></a>

### L'onglet Planificateur

L'onglet **Planificateur** est la liste des scènes par lesquelles vous voulez que l'histoire passe, dans l'ordre que vous voulez. Chaque scène correspond aux détails d'un tour qui l'écrit : un **titre** pour la liste, le **décor de la scène**, le **personnage du point de vue**, les **personnages présents** et les **instructions**, soit les quatre mêmes champs que le formulaire de nouveau tour.

![L'onglet Planificateur avec quatre scènes, dont la première est écrite](../../images/planner-tab.png)

- **Ajouter une scène** ouvre un formulaire pour une nouvelle scène ; elle se place à la fin de la liste. Le crayon modifie une scène, les flèches la déplacent vers le haut ou le bas, la corbeille la supprime.
- Le **+** sur la ligne d'une scène **insère une nouvelle scène** juste en dessous, entre cette scène et la suivante.
- Le bouton de fusion d'une scène la **fusionne avec la suivante** : un formulaire s'ouvre avec les détails des deux scènes déjà réunis (les deux titres, les décors et les instructions les uns sous les autres, les personnages présents des deux, le personnage du point de vue de la première ; quand la seconde scène en a un autre, le formulaire indique lequel). Modifiez ce qui ne convient pas et appuyez sur **Fusionner** (ou <kbd>Ctrl/Cmd+Enter</kbd>) : les deux scènes n'en font plus qu'une, à la place de la première. Elle n'est marquée comme faite que si les deux l'étaient.
- **Importer depuis la branche** ajoute une scène pour chaque partie de la branche sur laquelle se trouve le livre (de la première partie à la plus récente) qui possède des détails de tour : son décor de scène, son personnage du point de vue, ses personnages présents et ses instructions, avec la première ligne des instructions en guise de titre. Les parties sans détails de tour sont laissées de côté, et les scènes se placent après celles que vous avez déjà, sans être marquées comme faites. Servez-vous-en pour préparer la réécriture d'une histoire déjà écrite : importez, fusionnez les tours qui vont ensemble, insérez ce qui manque, puis écrivez les scènes sur une nouvelle branche ou dans une copie du livre.
- La case devant une scène indique qu'elle est **faite** (écrite) : le titre est barré et la scène est grisée. Rien ne la coche à votre place, cochez-la quand vous avez écrit la scène. La ligne au-dessus de la liste compte les scènes faites.
- **Cliquez sur une scène** pour placer ses détails dans le **formulaire de nouveau tour** (le formulaire s'ouvre, avec le décor, le point de vue, les personnages présents et les instructions de la scène ; ce qui s'y trouvait est remplacé), puis appuyez sur **Générer** quand le résultat vous convient. Sur téléphone, le tiroir se ferme d'abord.
- **Écrire automatiquement** écrit les prochaines scènes qui ne sont pas faites, l'une après l'autre, dans leur ordre, sans que vous ayez à cliquer. Choisissez leur nombre (toutes par défaut). Chaque scène suit le cycle complet d'une partie que vous générez : la partie est générée à partir des détails de la scène, puis [ce qui suit une partie générée](#what-follows-a-generated-part) s'exécute (l'annotation et la révision automatiques, les traducteurs, les suivis, l'audio, selon la configuration du livre), la scène est cochée comme faite, et la suivante commence.
  - **Résumer pendant l'écriture** (activé par défaut) évite que le prompt ne perde les scènes les plus anciennes : après une scène, quand les parties sans [résumé](summaries.md) dépassent au total la valeur de **Summarize when the text without a summary is over**, elles sont résumées, mais au moins la quantité indiquée par **Keep the newest text without a summary** reste telle quelle. Les résumés se terminent toujours à la fin d'une partie. La fusion d'anciens résumés en [méta-résumés](summaries.md#meta-summaries) reste à votre charge.
  - **Pause**, sur son entrée dans le [panneau des exécutions](#the-panel-of-the-runs), laisse le travail en cours se terminer (la scène, ou l'étape qui suit sa partie), puis attend avant l'étape ou la scène suivante ; **Reprendre** fait continuer. La pause retient aussi ce qui suit la partie de la scène : mettez en pause pendant l'écriture d'une scène pour la relire avant son annotation, ou pendant l'annotation pour corriger les notes avant la révision. Un **Reprendre** sur l'une ou l'autre des entrées relance les deux.
  - L'écriture automatique ne démarre pas tant qu'une étape suivant une partie attendrait votre intervention : l'annotation automatique qui demande avant d'ajouter ses notes, ou une révision qui demande avant d'être appliquée. Laissez d'abord le livre les accepter sans demander (ou désactivez-les) ; le message nomme les étapes concernées.
  - L'exécution forme une seule entrée du [panneau des exécutions](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, et son bouton **Arrêter** l'interrompt là où elle en est : les scènes déjà écrites restent cochées, la scène en cours ne l'est pas (sa partie reste dans l'histoire). La fermeture de la page l'arrête aussi, tout comme une étape qui échoue ; un message indique combien de scènes ont été écrites.

  ![Écrire automatiquement : le nombre de scènes, et les résumés en cours de route](../../images/planner-write-automatically.png)
- Les scènes sont enregistrées avec le livre, elles figurent donc dans ses sauvegardes et ses copies. Un modèle peut aussi ajouter des scènes : l'[assistant d'intrigue](../extensions/arc-outline.md#developing-the-plot-in-a-conversation) de l'extension Arc Outline et un [agent](../agents.md) peuvent lire et modifier le planificateur à l'aide de [commandes](../commands/index.md#the-planner) ; la liste affiche immédiatement ce qu'ils ont ajouté.

![Le formulaire d'une nouvelle scène](../../images/planner-scene-dialog.png)

![Un clic sur une scène remplit le formulaire de nouveau tour avec ses détails](../../images/planner-new-turn.png)

Comme tous les onglets de l'éditeur, il peut être glissé hors de son panneau pour en former un à lui seul, voir ci-dessous.

<a id="arranging-the-tabs"></a>

### Organiser les onglets

L'éditeur est un ensemble d'onglets : l'**Histoire** elle-même (les parties et la barre inférieure située sous elles), le **Plan**, le **Lorebook**, et les onglets qu'ajoutent les [extensions](../extensions/index.md) (Characters, Arcs, Side Query...). Faites glisser un onglet par son en-tête pour les réorganiser (sur ordinateur uniquement, le téléphone conserve une seule colonne avec le plan dans un tiroir). Un nouveau livre place le Plan et le Lorebook dans un panneau à gauche et l'Histoire dans sa propre colonne à droite ; vous pouvez mettre l'histoire n'importe où, par exemple au milieu avec le plan d'un côté et le lore de l'autre, ou au-dessus du plan :

- Déposez-le sur l'une des bandes en pointillés qui apparaissent au-dessus, entre et sous les panneaux d'une colonne pour le **détacher** dans un panneau à lui seul au sein de cette colonne ; les panneaux d'une colonne sont empilés les uns sous les autres.
- Déposez-le sur l'une des hautes bandes à gauche, à droite ou entre les colonnes pour le **détacher sur le côté** : il obtient sa propre colonne, à côté des autres. Élargissez l'éditeur à l'aide des séparateurs pour faire de la place à d'autres colonnes.

Les panneaux et les colonnes sont séparés par des séparateurs : faites-les glisser pour donner à chaque panneau la place dont vous avez besoin. Les tailles sont enregistrées avec la disposition.

![La barre latérale avec Characters dans sa propre colonne et Side Query en dessous](../../images/story-editor-tabs.png)

- Déposez-le sur l'en-tête d'onglets ou sur le corps d'un autre panneau pour **rejoindre** ce panneau (un dépôt sur un onglet le place avant cet onglet, un dépôt sur le corps le place en dernier). Un panneau qui perd son dernier onglet disparaît, de même qu'une colonne sans panneaux.

La disposition et les tailles sont enregistrées avec le livre : elles sont donc identiques à la prochaine ouverture et dans tous les navigateurs, tout comme l'onglet affiché par chaque panneau. L'onglet d'une extension qui n'est pas chargée garde sa place pour le retour de l'extension.

L'histoire est toujours quelque part : son onglet ne peut pas être fermé, et un onglet qui partage un panneau avec d'autres est masqué quand un autre est sélectionné. Tout ce qui affiche une partie ramène l'histoire au premier plan : cliquer sur une entrée du plan, sur un résultat de recherche, choisir une branche dans l'[arbre de l'histoire](branches-and-story-tree.md) ou lancer une génération sélectionne d'abord l'onglet **Histoire**. Pendant qu'une génération prépare son prompt (en général quelques secondes), les autres onglets sont désactivés ; dès que le modèle écrit, ils sont à nouveau utilisables, voir [ci-dessous](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Réduire des onglets

Tous les onglets, sauf celui de l'histoire, ont un petit bouton **⌄** (chevron) à côté de leur nom. Il **réduit** l'onglet : celui-ci quitte son panneau (un panneau
dont tous les onglets sont réduits disparaît pour le moment) et une icône ronde le représentant, un cercle coloré avec un dessin (une liste pour
le plan, un livre pour le lorebook, une bulle pour les annotations, une loupe pour Side Query, et ainsi de suite ; un onglet d'une
extension qui n'a pas de dessin reçoit une ou deux lettres), apparaît dans une barre au
bord de l'éditeur. Survolez l'icône pour voir de quel onglet il s'agit. Rien n'est fermé, l'onglet conserve ce qu'il affichait. Cliquez sur
l'icône et l'onglet revient dans le panneau et à la place parmi les onglets où il se trouvait, puis il s'affiche.

La barre est présente tant qu'un onglet est réduit. Le bouton situé en haut (les flèches en cercle) envoie la barre sur le côté suivant de
l'éditeur, dans le sens des aiguilles d'une montre : gauche, haut, droite, bas. L'histoire ne peut pas être réduite, il y a donc toujours quelque chose à l'écran.

![Onglets réduits dans la barre au bord de l'éditeur](../../images/story-minimized-tabs.png)

Les icônes sont rangées dans l'ordre alphabétique des noms des onglets tant que vous ne le modifiez pas : faites glisser une icône sur une autre et elle prend
la place de celle-ci. Les onglets réduits, la position de la barre et l'ordre des icônes sont enregistrés avec le livre, de même que la disposition et les tailles.

<a id="maximizing-a-tab"></a>

### Agrandir un onglet

**Double-cliquez** sur le nom d'un onglet et il occupe à lui seul tout l'éditeur : les autres onglets, les autres panneaux et la barre des onglets
réduits sont masqués pour le moment. Double-cliquez à nouveau dessus et tout revient comme avant, avec les mêmes panneaux, les mêmes tailles et
les mêmes onglets affichés. L'ouverture d'un autre onglet (depuis le menu ou avec un raccourci clavier) fait aussi tout réapparaître. L'agrandissement n'est pas enregistré
avec le livre : un livre rouvert affiche tous ses panneaux.

<a id="the-default-arrangement"></a>

### La disposition par défaut

Un nouveau livre s'ouvre avec la disposition standard (le plan, le lorebook et les annotations à gauche, l'histoire à
droite). Pour faire de votre propre disposition la disposition standard, placez les onglets comme vous le souhaitez (panneaux, tailles, onglets réduits, côté de
la barre) et choisissez **Enregistrer la disposition comme ma disposition par défaut** dans le menu des réglages (⚙) de l'histoire. Tout livre qui n'a pas de disposition
propre (un livre que vous n'avez pas réorganisé) s'ouvre alors avec elle ; un livre que vous avez organisé garde sa disposition. La disposition par défaut est
conservée dans vos réglages d'utilisateur.

Pour revenir à la disposition par défaut, choisissez **Rétablir la disposition par défaut** dans le menu des réglages (⚙) de l'histoire et confirmez. Il s'agit
de celle que vous avez enregistrée, ou de la disposition standard si vous n'en avez enregistré aucune. Cela ne fait que replacer les onglets (et oublie les tailles et ce qui est
réduit) : vos textes, l'onglet affiché par chaque panneau et les onglets des extensions restent, ces derniers dans le premier panneau.

<a id="writing-the-next-part"></a>

## Écrire la partie suivante

1. Cliquez sur **+** dans le coin inférieur droit. Le panneau *Instructions du nouveau tour* s'ouvre.
2. Remplissez les champs. Ils sont tous facultatifs, mais le modèle a besoin d'au moins quelques indications :

   | Champ | |
   |---|---|
   | **Cadre de la scène** | Où et quand se déroule la partie, par exemple *Le phare, une nuit d'orage à la fin de l'automne*. |
   | **Personnage du point de vue** | Le personnage à travers les yeux duquel la partie est écrite. |
   | **Personnages présents** | Qui est dans la scène, et dans quel état. |
   | **Instructions** | Ce qui doit se passer dans cette partie. |

   *Cadre de la scène*, *Personnage du point de vue* et *Personnages présents* sont repris de la dernière partie, vous ne modifiez donc
   que ce qui change. *Instructions* est vide à chaque fois.
3. Cliquez sur **Générer**.

![Le panneau Instructions du nouveau tour](../../images/new-turn-instructions.png)

La nouvelle partie apparaît à la fin et se remplit à mesure que le modèle l'écrit. Pour les [modèles à raisonnement](../inference-providers.md#reasoning-models),
le raisonnement apparaît d'abord sous **Voir le raisonnement**.

Pendant la génération d'une partie, le bouton **+** se transforme en un bouton rouge **Arrêter**. L'arrêt conserve comme partie le texte écrit
jusque-là.

<a id="while-a-part-is-generated"></a>

### Pendant la génération d'une partie

Pendant les premières secondes, le temps que le prompt soit assemblé à partir du livre, toute la fenêtre du livre attend. Dès que le modèle commence
à écrire, seules la nouvelle partie et les parties qui la précèdent sont bloquées :

- **La nouvelle partie** ne peut pas être touchée tant qu'elle n'est pas terminée : ni modification, ni menu.
- **Les parties précédentes** restent où elles sont : vous pouvez les modifier, les annoter et les réécrire, mais pas les supprimer, les fusionner ou créer une branche à partir d'elles, et
  l'histoire reste sur sa branche (pas de swipe, pas de changement de branche). Une modification d'une partie antérieure, ou du lore, n'atteint pas
  la partie en cours d'écriture : son prompt a déjà été assemblé. Elle compte pour ce qui vient ensuite.
- **Tout le reste est libre** : le lore, les réglages et le prompt du livre, les onglets de la barre de gauche (side query, plan d'arc, notes...),
  la barre de commandes. Une requête au modèle attend une connexion libre du modèle si la génération occupe la seule disponible.
- **En attente** : un second tour, la recherche et le remplacement, une importation dans le livre et la suppression en masse. Les onglets de l'arbre et des sauvegardes attendent aussi.

Ce que la fenêtre grise est également refusé lorsqu'une commande, un agent ou une extension le demande : Marginalia indique ce qui fait obstacle
(*This is in use: …*).

**Quitter le livre arrête la génération.** Le bouton de sortie demande d'abord une confirmation ; *Oui* équivaut à **Arrêter** : ce qui est arrivé est conservé. Fermer
l'onglet du navigateur produit le même effet, et le navigateur demande confirmation avant que l'onglet soit fermé ou rechargé pendant la génération d'une partie. Une brève coupure
du réseau, ou un ordinateur portable refermé pendant une minute, ne revient pas à quitter le livre : la page revient et affiche ce qui est arrivé entre-temps.

Lorsque le modèle renvoie une erreur (serveur injoignable, mauvaise clé d'API, contexte trop long...), l'erreur est affichée.
Si aucun texte n'est encore arrivé, l'histoire reste telle qu'elle était : une nouvelle partie ou un nouveau swipe est retiré et une partie régénérée retrouve son
texte précédent. Le texte arrivé avant l'erreur est conservé, comme avec **Arrêter**. Corrigez le problème et
relancez la génération.

La façon dont les champs sont insérés dans le prompt est définie par le [User Prompt](prompts.md#user-prompt) du livre. Avec le prompt utilisateur
par défaut, le modèle les reçoit sous les noms *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* et *Plot Specifications for the Next Part*.

!!!
Le texte est écrit en Markdown : `*italics*`, `**bold**`, `# Heading`, etc. sont affichés mis en forme. Une partie avec un
titre `#` est un chapitre pour l'extension [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Rédiger les instructions

Vous ne savez pas ce qui devrait se passer ensuite ? **Rédiger des instructions**, sous le champ *Instructions* du panneau, permet au modèle d'écrire
les instructions à votre place, comme vous le feriez. Une fenêtre s'ouvre avec :

| | |
|---|---|
| **Orientation** | Le sujet de la partie : une idée vague, une direction (« elle le confronte au sujet de la lettre »), ou rien du tout, et le modèle poursuit l'histoire là où elle mène. Ce champ contient au départ ce que vous avez déjà saisi dans *Instructions*. |
| **Plan de l'histoire** | Seulement quand quelque chose en fournit un. L'[Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) le fait, avec les données du chapitre en cours. En lecture seule ; le modèle le suit. |

**Rédiger des instructions** lance le modèle et affiche la réponse au fur et à mesure dans **Instructions rédigées**, que vous pouvez modifier ou vider
avant de continuer ; **Rédiger à nouveau** fait un nouvel essai, **Arrêter** conserve ce qui est arrivé. Rien n'est modifié tant que vous n'avez pas cliqué sur
**Utiliser comme instructions** : le texte remplace alors les *Instructions* du panneau (les autres champs ne sont pas touchés) et le panneau s'ouvre
à nouveau, prêt pour **Générer**.

Le modèle reçoit l'histoire jusqu'ici (les passages les plus anciens sous forme de [résumés](summaries.md), comme lors d'une génération), le cadre de la scène, le point de vue et
les personnages présents indiqués dans le panneau, le lore de la dernière partie, vos dernières instructions comme exemples de votre façon de les écrire, votre
orientation et le plan. Il ne voit pas les entrées de votre lorebook qu'un nouveau tour activerait. La requête est le
[prompt d'impersonation](prompts.md#impersonate-prompt). Le modèle est celui du livre ; rédiger coûte des tokens comme toute requête.

![Rédaction des instructions du tour suivant](../../images/impersonate-dialog.png)

La même fonction existe sous la forme de la commande [`/impersonate`](../commands/index.md), qui renvoie le texte. Les [agents](../agents.md) n'y ont pas accès, ils écrivent
l'histoire avec leurs propres instructions.
<a id="the-settings-menu"></a>

## Le menu des réglages

Le menu des réglages (⚙) dans la barre du bas regroupe ce qui agit sur l'histoire entière. **Rechercher et remplacer** est en haut ; le reste se trouve dans des sous-menus
(sur téléphone aussi, à l'exception des éléments réservés à l'ordinateur) :

| Sous-menu | Éléments |
|---|---|
| **Apparence** | **Changer les styles du texte**, **Surligner le texte généré** et **Annotations dans la marge** (sur ordinateur uniquement, pour ce dernier) |
| **Analyse** | **Annoter une plage de parties avec l'IA**, **Créer des résumés**, **Prendre des notes de lore avec un agent**, **Annotation automatique**, **Liste de phrases à surveiller**, **Jetons de la branche**, **Utilisation du lore**, **Statistiques** |
| **Import et export** | **Importer**, **Exporter l'histoire** (et les éléments des extensions qui importent ou exportent, comme **Exporter les instructions**) |
| **Nettoyage** | **Effacer l'historique du livre**, **Vider la corbeille de l'historique**, **Suppression en masse** |
| **Disposition** (sur ordinateur uniquement) | **Enregistrer la disposition comme ma disposition par défaut**, **Rétablir la disposition par défaut** |

Les éléments apportés par les [extensions](../extensions/index.md) se trouvent dans le sous-menu qui leur convient, ou à la fin du menu. Les touches des éléments sont indiquées dans
*Settings → Keyboard shortcuts*, où chaque élément est nommé avec son sous-menu (*Analyse › Statistiques*). Les sections ci-dessous indiquent où se trouve chaque élément.

<a id="the-part-menu"></a>

## Le menu d'une partie

Chaque partie a un menu (☰) dans son coin supérieur droit. **Modifier**, **Abandonner les modifications**, **Régénérer**, **Variante**, **Réécrire**, **Historique** et **Images** sont dans le
menu lui-même, **Supprimer** en est le dernier élément, et le reste se trouve dans quatre sous-menus : **Annotations** (*Annoter la partie*, *Annoter avec l'IA*), **Résumé**
(*Générer un résumé* / *Voir le résumé*, *Supprimer le résumé*), **Inspecter** (*Afficher le prompt*, *Comparer le prompt*, *Utilisation des jetons*, *Utilisation du lore*) et **Branches et fusion** (*Créer une branche*,
*Fusionner avec la partie précédente*). Un sous-menu qui n'a rien à proposer pour la partie n'est pas affiché. Le Reviewer ajoute son sous-menu **Examiner** après *Résumé*. Les éléments :

| Élément | |
|---|---|
| **Modifier** | Transforme le texte en champ modifiable. **Enregistrer** (le même élément du menu) l'enregistre. Lancer une génération ou quitter l'onglet enregistre aussi les modifications en cours. |
| **Abandonner les modifications** | Uniquement pendant la modification du texte : ferme le champ sans enregistrer, la partie garde le texte de son dernier enregistrement. Si vous avez changé le texte, une confirmation vous est d'abord demandée. |
| **Régénérer** | Écrit à nouveau la dernière partie et remplace son texte. Uniquement sur la dernière partie. |
| **Variante** | Écrit une autre version de la dernière partie et conserve l'ancienne dans une branche distincte. Uniquement sur la dernière partie. Voir [Branches et arbre de l'histoire](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Réécrire** | Laisse le modèle écrire à nouveau cette partie à partir de vos instructions, sur n'importe quelle partie, voir [ci-dessous](#redrafting-a-part). Pas pendant la modification du texte. |
| **Historique (n)** | Les [versions du texte](version-history.md) de la partie, avec leur nombre : comparez-les, restaurez-en une, donnez-lui un nom. Pas pendant la modification du texte. |
| **Annoter la partie** | Crée une [note](annotations.md#making-an-annotation) sur la partie entière. Pour annoter des mots, sélectionnez-les et faites un clic droit (**Annoter la sélection**). |
| **Annoter avec l'IA** | Laisse un modèle [examiner la partie](annotations.md#letting-a-model-annotate) et proposer des notes. Pas pendant la modification du texte. Pour plusieurs parties à la fois, utilisez **Annoter une plage de parties avec l'IA** dans le menu des réglages (⚙), et pour chaque nouvelle partie **Annotation automatique** (voir [Annotations](annotations.md#annotating-every-new-part-automatically)). |
| **Créer une branche** | Commence une nouvelle branche à partir de cette partie, voir [Branches et arbre de l'histoire](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Fusionner avec la partie précédente** | Ajoute le texte de cette partie à la partie qui la précède, voir [ci-dessous](#merging-a-part-into-the-previous-one). Pas sur la première partie. |
| **Afficher le prompt** | Affiche le prompt exact envoyé au modèle pour cette partie, dans les onglets *YAML*, *JSON* et *Brut*. |
| **Utilisation des jetons** | Montre comment le contexte du modèle a été utilisé pour cette partie : un graphique des sections du prompt (instructions du modèle, lore, images du lore, résumés, histoire jusqu'ici, vos instructions, place réservée à la réponse) et la taille de chaque message envoyé au modèle. Si une partie de l'histoire ne tenait pas, il indique combien de parties ont été laissées de côté. Les parties écrites avant que ces données ne soient enregistrées n'ont pas de graphique. |
| **Utilisation du lore** | Liste les entrées du [lorebook](../lorebooks/index.md) incluses dans le prompt de cette partie, avec le nombre de jetons de chacune et ce qui l'a trouvée (le prompt, ou le contenu d'une autre entrée quand le lorebook analyse plus en profondeur). Les parties tapées à la main, écrites avant que ces données ne soient enregistrées, ou écrites pour un livre sans lorebook indiquent que rien n'a été enregistré. Pour le livre entier, utilisez **Utilisation du lore** dans le menu des réglages (⚙), voir [ci-dessous](#which-lore-entries-were-used). |
| **Images** | Joint des images à la partie, voir [Images](#images). |
| **Générer un résumé** / **Voir le résumé** | Résume l'histoire jusqu'à cette partie, ou affiche le résumé, voir [Résumés](summaries.md). |
| **Supprimer le résumé** | Retire le résumé de cette partie. Pour un [méta-résumé](summaries.md#meta-summaries), il vous est demandé s'il faut le défaire ou le supprimer complètement. |
| **Supprimer** | Supprime la partie, voir [ci-dessous](#deleting-a-part). |

*Régénérer* et *Variante* utilisent les détails du tour de la dernière partie (voir [ci-dessous](#turn-details)). Pour changer ce qui doit
se passer, modifiez-les d'abord.

![Le menu d'une partie, avec le sous-menu Inspecter ouvert](../../images/story-part-menu.png)

![Utilisation des jetons d'une partie](../../images/token-usage.png)

<a id="part-metadata"></a>

## Les métadonnées d'une partie

À côté de chaque partie :

| | |
|---|---|
| **Order #n \| DB ID: m** | La position de la partie dans la branche, et son identifiant dans la base de données. |
| **Modèle** | Le fournisseur d'inférence qui a écrit la partie. |
| **Tokens: x (y)** | `x` jetons de texte dans la partie, `y` jetons dans le prompt qui l'a produite. |
| **Mots** | Les mots de la partie. |
| **Détails du tour** | Les instructions à partir desquelles la partie a été écrite. |

<a id="turn-details"></a>

### Les détails du tour

**Détails du tour** ouvre le *Cadre de la scène*, le *Personnage du point de vue*, les *Personnages présents* et les *Instructions* à partir desquels la partie a été
écrite. Pour la dernière partie, ils peuvent être changés (les changements sont enregistrés immédiatement) et sont utilisés par *Régénérer* et
*Variante*. Pour les parties précédentes, ils sont en lecture seule.

![Les détails du tour d'une partie](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Modifier le texte

Le texte généré est à vous : changez-le comme vous voulez. Choisissez **Modifier** dans le menu de la partie, changez le texte, puis choisissez **Enregistrer**. Les parties
modifiées sont envoyées au modèle telles que vous les avez modifiées.

Modifier une partie couverte par un [résumé](summaries.md) rend ce résumé obsolète ; Marginalia le remarque à la génération
suivante et abandonne le résumé. Pour que cela n'arrive pas par surprise, **Enregistrer** vérifie d'abord le nouveau texte : si l'enregistrement
devait rendre des résumés obsolètes, une fenêtre indique combien et propose **Retour à l'édition** (rien n'est enregistré, l'éditeur reste
ouvert avec votre texte), **Enregistrer quand même** (les résumés deviennent obsolètes) et **Enregistrer et revalider les résumés** (le texte est
enregistré et les résumés restent valides, pour un changement qui ne modifie pas ce qu'ils disent, comme une coquille). La vérification a lieu pour
**Enregistrer** (le menu, le raccourci et le bouton de l'éditeur) ; les enregistrements automatiques, par exemple quand vous lancez une génération
avec l'éditeur ouvert, ne demandent rien.

<a id="keyboard-shortcuts"></a>

## Les raccourcis clavier

Sur un ordinateur (la [disposition pour téléphone](../phone.md) n'en a aucun), la boucle d'écriture fonctionne au clavier :

| Touche | |
|---|---|
| `+` | Ouvre le panneau *Instructions du nouveau tour* avec le curseur dans *Instructions*. |
| `Ctrl+Enter` | Génère à partir du panneau ouvert. `Esc` le ferme ; le clavier revient à l'histoire. |
| `Ctrl+.` | Arrête la génération en cours. |
| `s` / `r` | **Variante** / **Régénérer** la dernière partie. |
| `e` | Ouvre l'éditeur de la partie la plus visible à l'écran (la dernière partie si aucune ne l'est). |
| `Ctrl+S` | Enregistre la partie en cours de modification (même quand le curseur est dans son texte). |
| `/` | Place le curseur dans la barre de commande (l'onglet de l'histoire est d'abord affiché). |
| `Ctrl+Shift+F` | Ouvre l'onglet *Plan* et place le curseur dans la recherche de la branche (`Enter` / `Shift+Enter` vont à la correspondance suivante / précédente). |
| `Ctrl+Shift+H` | Ouvre la fenêtre *Rechercher et remplacer* du livre. |
| `a` | **Annoter la sélection** : crée une note sur le texte sélectionné dans une partie. |
| `Alt+PageDown` / `Alt+PageUp` | Affiche l'onglet suivant / précédent, en parcourant les onglets de tous les volets dans l'ordre de la disposition, puis en recommençant. |

Une touche sans `Ctrl`, `Alt` ni `Meta` (comme `+`, `s`, `r`, `e`, `a`, `/`) ne fonctionne que lorsqu'aucun champ de texte n'a le focus, de sorte qu'elle
ne gêne jamais la saisie. Les raccourcis fonctionnent dans l'onglet de l'histoire du livre ouvert, et pas tant qu'une autre fenêtre est
ouverte par-dessus. Les boutons affichent leur touche dans l'infobulle, et le menu de la dernière partie l'indique après *Modifier*, *Régénérer* et *Variante*. Sur un Mac, `Cmd` fonctionne là où une touche indique `Ctrl` (sauf si vous avez attribué cette touche `Cmd` à une autre action). Vous pouvez changer chaque touche dans
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Supprimer une partie

**Supprimer** retire la partie de l'histoire. Les parties qui la suivaient restent et s'enchaînent à la partie qui la précédait : supprimer une partie au milieu de l'histoire ne fait donc que l'enlever. Si vous supprimez la dernière partie, celle qui la précède devient la nouvelle fin de la branche.

<a id="deleting-many-parts-at-once"></a>

### Supprimer plusieurs parties à la fois

Le menu des réglages (⚙) contient **Suppression en masse**. Quand vous l'activez, une case à cocher apparaît à gauche de chaque partie, ainsi qu'une barre sous l'histoire avec le nombre de parties cochées et un bouton **Supprimer**. Cochez les parties dont vous voulez vous débarrasser (les coches sont conservées pendant que vous faites défiler, l'histoire ne chargeant qu'une fenêtre de parties) ; **Shift + clic** sur une case coche (ou décoche) toutes les parties entre celle-ci et celle sur laquelle vous aviez cliqué auparavant ; une partie cochée est teintée de rouge. Appuyez ensuite sur **Supprimer** : après une confirmation, les parties sont supprimées une à une derrière une barre de progression qu'on ne peut pas arrêter. Elles sont supprimées comme une partie seule : les parties qui suivaient une partie supprimée s'enchaînent à la partie qui la précédait, et les parties supprimées vont à la corbeille. L'histoire est ensuite affichée à nouveau et la suppression en masse est désactivée. **Annuler** dans la barre, ou un nouveau choix de **Suppression en masse**, la désactive sans rien supprimer. Lancer une génération la désactive aussi. Une partie cochée sur laquelle travaille une fenêtre ou une traduction est laissée dans l'histoire, et Marginalia indique ce qui l'occupe.

![La suppression en masse avec quelques parties cochées](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Réécrire une partie

**Régénérer** et **Variante** ne portent que sur la dernière partie et l'écrivent à partir de zéro. **Réécrire** fonctionne sur n'importe quelle partie, même ancienne et au milieu de l'histoire, et conserve ce que vous ne demandez pas de changer. Choisissez **Réécrire** dans le menu de la partie :

1. Écrivez ce qui doit changer dans **Instructions pour la réécriture** : *ajoute plus de dialogue entre les deux*, *fais durer le combat plus longtemps*, *retire l'explication de la carte*, *garde la fin telle quelle*. Des instructions vides font écrire la partie à nouveau avec les mêmes événements.
2. Choisissez **Longueur / Durée** si la partie doit devenir **Plus court** ou **Plus long** (par défaut, c'est **Même longueur**) : une phrase qui le demande est ajoutée après vos instructions (voir [Redraft Shorter Prompt et Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Choisissez **Réécrire**. Le texte arrive au fil de l'eau dans **Texte réécrit** ; **Arrêter** y met fin plus tôt. Choisissez **Réécrire à nouveau** pour un autre essai, avec d'autres instructions si vous le souhaitez. **Différences** montre ce qui a changé par rapport à la partie, mot par mot.
   Quand la partie a des [annotations](annotations.md) ouvertes, **Deal with the open annotations of the part** (coché au départ) les transmet aussi au modèle, et **Appliquer** les marque comme résolues.
3. Le texte réécrit est un champ que vous pouvez encore modifier (l'icône dans son coin l'agrandit pour qu'il contienne tout le texte), et **Différences** suit vos modifications. **Appliquer** remplace le texte de la partie par celui-ci ; **Fermer** l'abandonne. Rien ne change dans le livre avant **Appliquer**.

![La fenêtre de réécriture : les instructions, le nouveau texte et les différences](../../images/redraft-dialog.png)

Le modèle reçoit les [prompts de réécriture](prompts.md#redraft-prompt) : la partie, vos instructions, l'histoire qui précède la partie (l'histoire plus ancienne sous forme de [résumés](summaries.md) là où il en existe de valides, le reste sous forme de texte, la partie la plus récente d'abord quand tout ne tient pas), autant de l'histoire qui suit la partie qu'il est possible d'en faire tenir (jusqu'à un quart de la place), le lore que les lorebooks donnent maintenant à cette partie (recalculé pour le tour de la partie, si bien que la modification d'une entrée atteint la réécriture ; le lore avec lequel la partie a été écrite n'est utilisé que lorsque le livre n'a pas de lorebook), le point de vue, le temps verbal et le style du livre, ainsi que le cadre de la scène, le personnage point de vue, les personnages présents et les instructions du tour dont la partie est issue. L'histoire qui suit la partie est là pour que le nouveau texte continue d'y mener : les événements sur lesquels reposent les parties suivantes devraient être conservés.

La partie garde sa place, son résumé, ses images et la façon dont elle a été générée ; le texte, son nombre de mots et de tokens sont remplacés et la partie est considérée comme modifiée. Appliquer la réécriture est une modification comme **Enregistrer** dans l'éditeur : les [résumés](summaries.md) qui décrivent l'ancien texte deviennent donc périmés, et Marginalia indique combien. Un résumé placé sur la partie elle-même en fait partie.

Quand un résumé décrit la partie (la partie en a un, ou une partie plus récente de la branche), la fenêtre comporte la case à cocher **Revalidate the summaries this redraft makes outdated**, décochée au départ. Cochez-la quand les résumés disent toujours juste (la réécriture a changé la formulation, pas ce qui se passe) : **Appliquer** recalcule alors leur empreinte et ils restent valides. Laissez-la décochée quand les événements ont changé, et refaites les résumés.

La fenêtre ne bloque pas l'histoire, voir [Travailler à côté de la fenêtre](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Travailler à côté des fenêtres de réécriture et d'annotation

Sur un ordinateur, les fenêtres **Réécrire** et **Annoter avec l'IA** se placent à droite de l'histoire et la laissent utilisable : vous pouvez lire, faire défiler et modifier l'histoire pendant que le modèle écrit. Faites glisser une fenêtre par son titre pour la déplacer, ou par son bord pour la redimensionner. La flèche (⌄) dans le titre replie une fenêtre dans le [panneau des exécutions](#the-panel-of-the-runs) en bas à gauche de la page : le modèle continue, **Ouvrir / Ouverte** (ou un clic sur l'entrée) ramène la fenêtre et **Arrêter** arrête le modèle (une fois qu'il a terminé, **Fermer** ferme la fenêtre). Sur un téléphone, les fenêtres recouvrent toujours l'histoire, mais elles se replient de la même façon.

![La fenêtre de réécriture à côté de l'histoire pendant que le modèle écrit, et l'exécution dans le panneau en bas à gauche](../../images/redraft-beside-story.png)

**Fermer et Arrêter sont deux choses différentes.** Le bouton **Arrêter** de la fenêtre arrête le modèle et la fenêtre reste avec ce qui est arrivé. **Fermer** pendant que le modèle travaille ne l'arrête pas : la fenêtre se replie dans le panneau et le modèle continue dans sa file d'attente ; sa réponse se trouve dans la fenêtre quand vous la rouvrez. Fermez une fenêtre dont le modèle a terminé, ou faites **Fermer** dans le panneau, et elle disparaît ; fermer le livre ou l'onglet du navigateur arrête aussi une fenêtre repliée. Il en va de même pour les autres fenêtres qui attendent un modèle : un **résumé** (et *Créer des résumés*, *Rewrite all summaries*), le [Reviewer](../extensions/reviewer.md), la description du livre, les générateurs de lore et de plan, les générateurs d'images et de manga, et le rédacteur de personas de Beta Readers. Les fenêtres *Studio* et *Convert* du livre audio ne bloquent pas non plus la page ; les fermer n'a jamais arrêté la conversion.

Tant qu'une fenêtre est ouverte (ou repliée) sur une partie, la partie indique à côté de son menu ce qu'elle est en train de faire (*Redrafting · The book*), et **Régénérer**, **Variante**, **Réécrire**, **Annoter avec l'IA**, **Merge into previous** et **Supprimer** sont désactivés pour cette partie, afin que la fenêtre ne perde pas sa partie. Modifier la partie reste possible. Fermer le livre ferme ses fenêtres et arrête leurs modèles. Une partie sur laquelle travaille un [traducteur](../extensions/real-language-translator.md) affiche *Traduction des répliques de la partie...* de la même manière, et deux traducteurs ne travaillent jamais sur une même partie à la fois : le second indique que la partie est en cours d'utilisation.

- Quand vous faites **Appliquer** sur une réécriture de la partie entière et que la partie a été modifiée après l'ouverture de la fenêtre (vous l'avez modifiée entre-temps), Marginalia demande d'abord confirmation : **Différences** compare alors la partie telle qu'elle est maintenant avec la réécriture, pour que vous voyiez ce que l'application remplacerait ; choisissez **Appliquer quand même** ou **Annuler**. Une réécriture qui [s'applique d'elle-même](annotations.md#annotating-every-new-part-automatically) ne le fait pas quand la partie a été modifiée : la fenêtre vous attend à la place.
- Quand la partie a été supprimée avant que vous fassiez **Appliquer** sur la réécriture ou que vous ajoutiez les annotations, la fenêtre le signale, n'écrit rien et se ferme.
<a id="the-panel-of-the-runs"></a>

### Le panneau des exécutions

Tout ce qui travaille en ce moment sur vos livres avec un modèle est listé en bas à gauche de chaque page : une génération, une
réécriture ou une annotation, une traduction par le traducteur [Real Language](../extensions/real-language-translator.md) ou
[Conlang](../extensions/conlang-translator.md), une réécriture des résumés, le Knowledge Tracker qui lit l'histoire, une conversion par l'[Audiobook](../extensions/audiobook.md), une commande de
la barre de commandes qui prend un certain temps (*Rédiger des instructions*, un résumé... : sa fenêtre se tient sur le côté et se replie comme les autres), un
[agent](../agents.md) au travail. Les
fenêtres dans lesquelles vous attendez une réponse sont aussi listées pendant que le modèle répond : **Impersonate**, l'assistant d'aide, une traduction
rapide, le concepteur Conlang, une discussion de Side Query (et le nommage de son onglet), Beta Readers ou l'assistant d'intrigue. Le panneau liste vos
exécutions de **toutes vos pages ouvertes** (un autre onglet, le téléphone), pas seulement celles lancées sur cette page. Si rien ne tourne, rien n'est affiché.
La fenêtre des Knowledge Tracker et State Tracker est aussi une entrée du panneau : fermée pendant que le modèle travaille, elle s'y replie.

![Le panneau des exécutions ouvert : la réécriture repliée dedans, avec la fin du texte du modèle, Ouvrir et Arrêter](../../images/runs-panel.png)

- **Fermé**, c'est une petite barre : la première exécution, combien d'autres (*Translating the speech of the part... · 2 more*) et une barre animée
  pendant qu'un modèle travaille. Cliquez dessus pour ouvrir la liste ; elle s'ouvre d'elle-même lorsque vous y repliez une fenêtre.
- **Ouvert**, chaque exécution montre ce qu'elle fait, le livre, depuis combien de temps elle tourne, ce qu'elle attend et la fin de ce que le modèle écrit :
  - *Waiting for the model: 2 requests before this one* lorsque le modèle est occupé par d'autres requêtes (voir
    *Connexions* dans [Fournisseurs d'inférence](../inference-providers.md)) ;
  - *Le modèle réfléchit...* ou *Le modèle écrit...*, avec en dessous la fin de sa réflexion ou de sa réponse ;
  - *Vous attend* lorsque l'exécution attend une décision de votre part (une réécriture à appliquer, une proposition du Knowledge Tracker à examiner,
    la question du Prompt Inspector avant une génération, une commande de l'assistant d'intrigue à autoriser).
- **Pause** (sur [ce qui suit une partie générée](#what-follows-a-generated-part) et sur **Écrire automatiquement** du planificateur) laisse
  l'étape en cours se terminer, puis retient l'exécution avant l'étape suivante : *Pause après cette étape* pendant que l'étape travaille, puis
  *Paused, goes on at ...* (ou *En pause jusqu'à ce que vous repreniez*). **Reprendre** la laisse continuer.

  ![Une exécution en pause d'Écrire automatiquement dans le panneau des exécutions, avec Reprendre et Arrêter](../../images/runs-panel-paused.png)
- **Arrêter** arrête l'exécution, où qu'elle ait été lancée. **Ouvrir**, ou un clic sur l'entrée, affiche de nouveau une fenêtre repliée (uniquement sur la
  page où elle a été ouverte) ou l'exécution elle-même ; le bouton devient **Examiner** lorsque l'exécution vous attend. Une exécution du Knowledge Tracker ouvre son
  livre sur cette page (lorsqu'aucun autre livre n'y est ouvert ; sinon, il vous est demandé de fermer d'abord celui-là), passe à l'onglet Connaissances
  et affiche la révision. Le bouton **Arrêter** d'un agent le met en pause. **Fermer** ferme une fenêtre pour de bon (et arrête son modèle).
- **Ce qui est terminé** reste dans la liste pendant deux heures, sous ce qui tourne, avec la façon dont cela s'est passé (*Terminée*, *Échec*) et le temps que cela a pris : une
  traduction, des résumés, ce qui a suivi une partie, la session d'un agent, une importation, un travail qui s'est poursuivi après que vous avez quitté sa page. **Fermer**
  le retire de la liste. Une génération de l'histoire et les exécutions que vous avez arrêtées ne sont pas conservées.
- Sur un ordinateur, vous pouvez déplacer le panneau par sa poignée (⋮ à sa gauche) ; il reste là où vous le laissez dans ce navigateur. Dans la moitié inférieure de
  la page, il s'agrandit vers le haut lorsque vous l'ouvrez, comme dans son coin, et il est toujours maintenu à l'intérieur de la page. Lorsqu'il se trouve là où est le bouton
  rond de l'[assistant d'aide](../administration/help-assistant.md) (au-dessus d'un livre, tous deux sont dans le coin inférieur gauche), le bouton se décale
  et revient quand la place est libre.

Lorsqu'une exécution que vous avez lancée se termine après la fermeture de sa page, une autre de vos pages ouvertes envoie sa [notification](../account.md#notifications)
(pour les exécutions qui en ont une, comme la réécriture des résumés).

**Ce qui est refusé pendant que quelque chose tourne.** La partie suivante n'est pas générée tant qu'une fenêtre de [réécriture](#redrafting-a-part) du livre est
ouverte (fermez-la, ou appliquez-la, d'abord) ni pendant qu'une commande de la barre de commandes s'apprête à générer. Une partie n'est pas fusionnée avec la partie
qui la précède tant qu'une fenêtre ou une traduction travaille sur celle-ci, et la fonction rechercher et remplacer laisse de côté la partie qu'une génération est en train d'écrire (elle est
comptée comme ignorée). Un [agent](../agents.md) ne démarre pas sur un livre qui est ouvert dans une fenêtre ou sur lequel autre chose travaille. Lorsque
plusieurs exécutions attendent un même modèle, votre prochaine génération passe avant l'annotation, la traduction ou l'audio de la partie qui la précède.

<a id="redrafting-only-a-passage"></a>

### Réécrire seulement un passage

Pour réécrire quelques phrases et laisser le reste de la partie tel quel, sélectionnez-les dans le texte de la partie et faites un **clic droit** (un
appui long sur un téléphone) : le menu contient **Réécrire la sélection**. (Le menu ☰ de la partie ne le propose pas, car son ouverture peut
faire perdre la sélection dans certains navigateurs.) La fenêtre fonctionne comme ci-dessus, à deux différences près : elle affiche le **Texte sélectionné**, et la
réécriture se limite au texte qui le remplace. Le modèle reçoit la partie entière avec la sélection marquée, ainsi que l'histoire et le lore
qui l'entourent, afin que le nouveau passage s'enchaîne avec les phrases qui le précèdent et le suivent. **Différences** compare la sélection avec le
texte réécrit ; **Appliquer** met le texte réécrit à la place de la sélection et conserve le reste de la partie, y compris
l'espace ou le saut de ligne aux bords de la sélection. Avec des [annotations](annotations.md) ouvertes, la case à cocher ne propose que celles
dont le passage chevauche la sélection. Si la partie a été modifiée après que vous avez sélectionné le texte (dans une autre fenêtre), **Appliquer** refuse
et vous devez le sélectionner à nouveau. Pendant que la partie est en cours de modification, c'est la sélection dans l'éditeur qui est utilisée, et la modification est d'abord enregistrée.


<a id="what-follows-a-generated-part"></a>

### Ce qui suit une partie générée

Lorsqu'une partie que vous avez générée (depuis la page ou la barre de commandes) est terminée, le livre peut en faire davantage de lui-même, dans cet ordre :

1. **Annoter** : l'[annotation automatique](annotations.md#annotating-every-new-part-automatically) examine la partie.
2. **Marquer les phrases** : la [liste de surveillance d'expressions](annotations.md#watching-for-phrases) annote les expressions qu'elle trouve (sans modèle).
3. **Réécrire** : la partie est écrite à nouveau pour tenir compte des notes.
4. **Traduire** : les traducteurs [Real language](../extensions/real-language-translator.md) et [Conlang](../extensions/conlang-translator.md) traduisent ses répliques.
5. **Connaissances** et **État** : le [Knowledge Tracker](../extensions/knowledge-tracker.md) et le [State Tracker](../extensions/state-tracker.md) la lisent, tous deux en même temps.
6. **Audio** : l'[Audiobook](../extensions/audiobook.md) la transforme en audio.

Seules les étapes que le livre a activées sont exécutées. Elles s'exécutent sur le serveur, la page peut donc être fermée, et elles forment une seule entrée dans le
[panneau des exécutions](#the-panel-of-the-runs) : *After part 14: Annotate ✓ · Redraft … · Translate*, avec le texte du modèle et un seul
bouton **Arrêter**. Ce qui modifie le texte passe en premier, afin que le tracker et l'audio reçoivent le texte final. Une étape qui vous attend (des notes ou une réécriture
à choisir) ouvre sa fenêtre, et l'entrée propose **Examiner** pour l'ouvrir dans une autre page.

- **Pause** sur l'entrée laisse l'étape en cours se terminer et retient la suivante, par exemple pour corriger ou ajouter des notes après
  l'annotation avant que la réécriture ne s'exécute. L'entrée indique *Paused, goes on at ...* ; **Reprendre** la laisse continuer immédiatement. Après le
  nombre de minutes défini dans **Minutes d'attente d'une exécution en pause** dans [vos paramètres](../account.md#general-settings) (15, sauf si vous le modifiez), elle continue
  d'elle-même ; avec 0, elle attend que vous appuyiez sur **Reprendre**. **Arrêter** fonctionne pendant la pause, et celle-ci est maintenue sur le serveur comme le reste :
  fermer la page ne change rien.
- **Arrêter**, la fermeture d'une fenêtre qui vous attend ou l'échec d'une étape y met fin : ce qui a été fait reste, le reste n'est pas exécuté, et un
  message indique ce qui reste à faire à la main (chaque étape a sa propre action sur la partie).
- Pendant que la **réécriture** s'exécute, la partie suivante ne peut pas être générée (l'exécution responsable vous serait indiquée) ; pendant que les autres étapes s'exécutent, c'est possible.
- La partie ne peut pas être supprimée tant que son texte n'est pas définitif ; la générer à nouveau met fin à ce qui suivait sa version précédente.
- Un [agent](../agents.md) effectue ces étapes par ses propres commandes : rien ne suit une partie générée par un agent.
<a id="merging-a-part-into-the-previous-one"></a>

## Fusionner une partie avec la précédente

On ne peut pas demander de manière fiable à un modèle qui s'est arrêté au milieu d'une phrase (limite de la réponse, connexion coupée) de « continuer » le même texte. Écrivez plutôt la partie suivante (*continuer là où la dernière partie s'est arrêtée*), puis réunissez les deux avec **Fusionner avec la partie précédente** dans le menu de la seconde. Une fenêtre de relecture s'ouvre :

- **Joindre les textes avec** : une ligne vide, un saut de ligne, une espace ou rien. Le choix est présélectionné d'après la fin du texte précédent : un paragraphe après un texte qui terminait une phrase, une espace après un texte coupé.
- La **mise en scène**, le **Personnage du point de vue**, les **personnages présents** et les **instructions** des deux tours, combinés dans des champs que vous pouvez modifier. Ce que les deux tours ont en commun au début n'est conservé qu'une fois (« Écris le duel. Reste bref » et « Écris le duel. Ajoute de la pluie » donnent le premier, puis « Ajoute de la pluie » à la ligne suivante).
- **Données** : ce que les deux parties conservent, valeur par valeur (par exemple les [variables](../templates/macros.md) de l'histoire et les données des extensions), en indiquant si la valeur est identique, différente ou présente sur une seule des parties. La partie fusionnée garde la valeur de la **partie la plus récente** (c'est là qu'en est l'histoire), sauf si vous choisissez pour elle la valeur de la partie précédente ou si vous écartez la valeur. Les valeurs identiques sont masquées, à moins que vous ne demandiez à les voir.

![La relecture avant qu'une partie soit fusionnée avec la précédente](../../images/part-merge-dialog.png)

La partie précédente garde sa place, son résumé et les informations sur sa génération (prompt, modèle, durées) ; elle reçoit le texte réuni, le raisonnement et les images réunis, et ses mots et ses jetons sont recomptés. La partie que vous avez fusionnée est supprimée (elle se trouve dans la [corbeille](../trash.md)) et ce qui la suivait continue à partir de la partie précédente. Les résumés qui couvrent les deux parties deviennent obsolètes, comme après une modification. L'[historique](version-history.md#backups-copies-and-the-trash) de la partie fusionnée est supprimé, et la partie restante a le texte réuni comme version **Fusionnée**. La partie ne peut pas être fusionnée lorsqu'elle est la première du livre, ou lorsque la partie qui la précède a d'autres suites (des variantes de la partie) : supprimez-les ou faites-en d'abord une branche.

## Images

Une partie peut avoir des images : une carte, le portrait d'un personnage, une illustration. Choisissez **Images** dans le menu de la partie pour ouvrir la liste de ses images.

![La boîte de dialogue Images d'une partie](../../images/images-dialog.png)

- **Ajouter une image** (ou déposez-y un fichier) envoie une image PNG, JPEG, GIF ou WebP de 10 MB au maximum. Les images WebP sont converties en PNG à l'envoi, car les fichiers Word et PDF ne peuvent pas contenir de WebP.
- La **Légende** s'affiche sous l'image. Elle peut rester vide.
- **Position dans la partie** est une grille de 3x3. La colonne correspond au côté du texte (gauche, centre, droite), la ligne à l'emplacement dans le texte : en haut, l'image est avant le texte ; au milieu, elle est au milieu de celui-ci ; en bas, elle est après. Cliquez sur une case pour choisir.
- **Le texte entoure l'image** laisse le texte courir autour de l'image au lieu de se placer au-dessus et en dessous. À gauche ou à droite, le texte longe l'image. Dans la colonne du milieu, le texte est des deux côtés : quelques blocs du texte (environ 400 caractères, deux blocs au moins) à cette hauteur forment deux colonnes, la première moitié à gauche de l'image et le reste à droite, de sorte que la lecture descend la colonne de gauche puis se poursuit dans celle de droite. Deux images au même endroit sont l'une au-dessus de l'autre entre les colonnes. Quand le texte n'a pas la place pour deux colonnes (un seul paragraphe, ou des blocs déjà pris par la bande du dessus), l'image forme un bloc à part, centré.
- **Largeur** est la largeur de l'image en pourcentage de la largeur du texte. **Automatique** conserve la taille de l'image (jamais plus large que le texte ; une image avec du texte des deux côtés fait 30 %). Une image que le texte longe fait au plus 60 %, et une image avec du texte des deux côtés au plus 40 %, pour que le texte garde de la place. La hauteur suit les proportions de l'image.
- Le bouton en forme de corbeille retire l'image de la partie.

![La position d'une image : au milieu, avec le texte qui l'entoure](../../images/images-position.png)

**Aperçu comme dans le lecteur** (un bouton de la boîte de dialogue, et la même entrée dans le menu de la partie quand celle-ci a des images) montre la partie telle que le [lecteur](publishing.md) l'affiche, avec le style de texte du livre : les images là où vous les avez placées, et un sélecteur pour un écran large ou étroit (téléphone). L'aperçu utilise le texte tel qu'il est actuellement dans l'éditeur, enregistré ou non.

![L'aperçu : le texte sur deux colonnes avec l'image entre elles](../../images/images-preview.png)

L'éditeur d'histoire lui-même ne tient pas compte de la position : il affiche les images sous le texte de la partie, sous forme de liste. La position est utilisée par le lecteur et par les [exports](export.md#images).

L'endroit du texte où se place une image ne dépend pas de nombres enregistrés avec elle : le texte est coupé entre ses blocs (les paragraphes, les listes, les citations et les blocs de code ne sont jamais coupés), si bien que les images restent à leur place lorsque vous modifiez le texte. Le milieu est la limite entre deux blocs la plus proche du milieu du texte ; une image en bas que le texte entoure est placée avant le dernier bloc, pour qu'au moins ce bloc la longe. Les images situées au même endroit restent dans l'ordre de la liste ; celles qui se suivent au même endroit (et ne laissent pas le texte les entourer) s'alignent sur une rangée quand elles y tiennent. Les fichiers PDF et Word font de même pour les images qui ont une largeur.

Les images **ne font pas partie du texte**. Le modèle ne les voit jamais, elles ne sont pas dans le prompt, elles ne comptent pas comme des jetons et elles ne changent pas les [résumés](summaries.md). Elles ne sont pas non plus du Markdown : un lien `![](...)` écrit dans le texte n'est pas une image de la partie, utilisez plutôt **Images**.

Bon à savoir :

- **Régénérer** conserve les images de la partie, même quand la génération échoue. **Variante** écrit une nouvelle partie (une nouvelle version à côté de l'ancienne), qui commence sans images. **Créer une branche** copie les images dans la nouvelle partie.
- Les images appartiennent à votre compte. Dans le [lecteur](publishing.md), les lecteurs d'un livre publié les voient aussi, sauf si vous décochez **Montrer les images aux lecteurs** dans l'onglet *À propos* du livre.
- Une [sauvegarde](backups.md) retient quelles images une partie possède, mais pas les fichiers d'image. Restaurer une sauvegarde dans un autre compte ou une autre installation donne des parties sans leurs images.
- Retirer une image d'une partie ne fait que la détacher de la partie. Le fichier reste et figure toujours dans les [ressources](../resources.md), où vous pouvez le télécharger, le remplacer ou le supprimer. Le supprimer à cet endroit le retire de toutes les parties qui l'utilisent. Le fichier lui-même reste dans le dossier de données.

<a id="summaries"></a>

## Résumés

Le bouton **Résumés** de la barre du bas (à gauche du menu des réglages ⚙) ouvre la vue d'ensemble des résumés de la branche, où l'on peut les modifier, les supprimer et les fusionner en méta-résumés. L'infobulle du bouton indique combien de jetons les résumés utilisés occupent dans le prompt. Voir [Résumés](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## La part du contexte occupée par l'histoire

Le menu des réglages (⚙) contient **Jetons de la branche**. Il montre, avant toute génération, ce que l'histoire de la branche active occupe dans le prompt : une barre pour l'histoire **sans résumés** (toutes les parties) et **avec résumés** (les résumés et les parties postérieures au plus récent), ainsi qu'un tableau avec les parties, les jetons et la part du **budget du prompt** (le contexte du modèle du livre moins la place réservée à la réponse). Seuls les résumés qui décrivent encore l'histoire sont comptés ; ceux qui ne correspondent plus sont nommés, et ils sont abandonnés lorsqu'une partie est générée. Le lore, le modèle système et les instructions du tour prennent de la place sur le même budget. Sans modèle ayant une taille de contexte, le tableau n'affiche pas de parts.

![Jetons de la branche](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Quelles entrées du lore ont été utilisées

**Utilisation du lore** dans le menu des réglages (⚙, **Analyse**) indique quelles entrées du lorebook du livre ont servi aux générations et lesquelles n'ont jamais servi,
pour que l'on puisse élaguer un lorebook d'après ce qu'il fait réellement et non au jugé. Chaque génération enregistre les entrées qui sont entrées dans son prompt
(et les tokens de chacune) ; la fenêtre additionne le tout sur l'ensemble des parties :

- **Parties** choisit ce qui est compté : la **Branche active**, ou **Toutes les branches**, c'est-à-dire chaque branche et chaque swipe du livre.
- **Depuis la partie** et **Jusqu'à la partie** limitent la plage, avec la numérotation du plan (la première partie d'une branche est la 1 ; dans toutes les branches, le numéro indique à quelle
  profondeur se trouve la partie dans l'arbre) ; laissez-les vides pour aller du début à la fin.
- **Afficher** conserve les entrées qui ont été **Jamais utilisée**, **Parfois utilisée** ou **Toujours utilisée** dans les parties comptées.

![La fenêtre Utilisation du lore](../../images/lore-usage.png)

Le tableau comporte une ligne pour chaque entrée des lorebooks du livre, les plus utilisées en premier : son lorebook, si elle a été jamais, parfois ou toujours
utilisée, dans combien de parties (parmi celles qui ont un enregistrement, avec le pourcentage), les tokens qu'elle a coûtés au total et par utilisation, et la première et la
dernière partie qui l'ont utilisée. Cliquez sur un en-tête pour trier. Une entrée utilisée auparavant mais absente des lorebooks actuels du livre (supprimée, déplacée, ou
dont le lorebook est désactivé ou n'appartient plus au livre) reste dans la liste avec la mention *n'est plus dans le lorebook* ; une entrée supprimée n'a pas de nom.

Seules les parties qui ont un enregistrement sont comptées : une partie tapée à la main, écrite avant que Marginalia ne conserve cet enregistrement, ou écrite quand le livre n'avait aucun
lorebook n'en a pas, et la fenêtre indique combien il y en a. Les entrées *Toujours utilisée* sont peut-être des entrées constantes ; les entrées *Jamais utilisée* sont candidates à la suppression ou
à un meilleur filtre ; [**Aperçu de l'activation**](../lorebooks/entries.md#preview-activation) dans l'éditeur de lorebook montre pourquoi une entrée ne se déclenche pas en ce moment.

<a id="text-styles"></a>

## Styles de texte

Le menu des réglages (⚙) de la barre du bas contient **Appearance → Changer les styles du texte**, un menu avec une entrée par style, triées par nom.
Pour savoir comment créer un style, consultez le [guide des styles](styling-guide.md).
Un style détermine l'apparence du texte des parties : police, taille, couleurs, alignement, titres... L'application fournit deux
styles non modifiables : **Normal** (l'apparence de l'application) et **Book** (un style de lecture proche d'un livre, celui qu'utilise la
[visionneuse](publishing.md)), et vous pouvez créer les vôtres dans [Settings → Styles](../account.md#styles).

- La première entrée, **Par défaut (...)**, suit votre *style par défaut* (celui qui est marqué dans *Settings → Styles*, Normal si vous
  n'en avez choisi aucun). Un nouveau livre n'a pas de style propre et affiche celui-là.
- Choisir une autre entrée enregistre le style **dans le livre** : il remplace alors le style par défaut pour ce livre uniquement ; l'entrée cochée est
  celle que le livre a actuellement. **Par défaut** annule ce choix.
- Si vous supprimez un style, les livres qui l'utilisaient reviennent à votre style par défaut.

![Appearance, Changer les styles du texte : les styles parmi lesquels choisir](../../images/story-style-menu.png)

Dans le style **Book**, les paragraphes sont justifiés et les mots longs sont coupés automatiquement en fin de ligne, à l'aide du dictionnaire correspondant à la
**Langue** du livre (définie dans l'[onglet About](managing-books.md#the-about-tab)). La césure est effectuée par le navigateur ;
pour quelques langues rares, il n'a pas de dictionnaire et le texte n'est tout simplement pas coupé.

Les livres pour lesquels l'ancien interrupteur *Changer les styles du texte* était activé continuent d'afficher le style Book jusqu'à ce que vous choisissiez une autre entrée.

<a id="highlighting-generated-text"></a>

## Surligner le texte généré

Le menu des réglages (⚙) propose aussi l'option à cocher **Surligner le texte généré**. Tant qu'elle est activée, les mots écrits par un modèle sont
surlignés dans toutes les parties, ce qui fait ressortir ce que vous avez ajouté ou réécrit. Marginalia suit le texte à travers les
[versions de la partie](version-history.md) : chaque version est superposée à la précédente, et les mots qu'elles ont en commun gardent
leur auteur d'origine ; une phrase que vous avez tapée dans un texte généré reste donc la vôtre, quel que soit le nombre de fois où le modèle réécrit le reste. Une partie
que vous n'avez jamais modifiée est surlignée en entier ; une partie que vous avez écrite vous-même n'a rien de surligné. Ce qu'un agent a écrit compte comme venant du
modèle. L'option n'est pas enregistrée : elle est de nouveau désactivée lorsque la page est rouverte.

Une partie dont l'[historique est désactivé](version-history.md) n'a pas de versions à suivre : elle est comparée au texte que le modèle a généré
en premier. Le surlignage fonctionne aussi sur le [téléphone](../phone.md).

Le même décompte donne la proportion : l'onglet **Info** du livre contient **Paternité de la branche** avec un bouton **Calculer**, qui indique
quel pourcentage des mots de la branche active vous avez écrit et quel pourcentage un modèle a généré, et
[l'exportation](export.md) peut terminer le fichier par une mention à ce sujet.

![Texte généré surligné et menu des réglages](../../images/highlight-generated.png)

<a id="commands"></a>

## Commandes

À côté du menu situé sous l'histoire se trouve une **ligne de commande** : tapez `/` pour voir les commandes, choisissez-en une et appuyez sur **Enter**
(ou sur le bouton de lecture) pour l'exécuter. Ce que renvoie une commande s'affiche dans une petite fenêtre au-dessus de la ligne. Consultez
[Commandes](../commands/index.md) pour savoir comment écrire les arguments, ce qu'affiche l'aide et comment arrêter une commande qui prend du
temps. Pour l'instant, la ligne de commande n'existe que dans l'onglet de l'histoire de la version pour ordinateur.
<a id="search-and-replace"></a>

## Rechercher et remplacer

Le menu des paramètres (⚙) contient aussi **Effacer l'historique du livre** et **Vider la corbeille de l'historique**, voir [Historique des versions](version-history.md#deleting-versions).

Le menu des paramètres (⚙) contient également **Rechercher et remplacer**, qui change un mot, un nom ou une expression dans toute l'histoire en une
seule fois. La fenêtre comporte un champ **Rechercher** et un champ **Remplacer par**, ainsi que ces options :

![Le menu des paramètres avec Rechercher et remplacer](../../images/story-settings-menu.png)

![La fenêtre Rechercher et remplacer avec une recherche saisie](../../images/search-replace-dialog.png)

| Option | Par défaut | Signification |
|---|---|---|
| **Rechercher par expression régulière** | désactivée | Le texte recherché est une [expression régulière](../regular-expressions.md) et le remplacement peut utiliser ses groupes (`$1`). Sinon, le texte est recherché tel qu'il est saisi. |
| **Respecter la casse** | activée | Un texte n'est trouvé que dans la casse saisie (*John* ne trouve pas *john*). Désactivée : la casse n'a pas d'importance. Verrouillée tant que **Rechercher par expression régulière** est activée. |
| **Rechercher dans les résumés** | activée | Les [résumés](summaries.md) sont eux aussi parcourus et modifiés. |
| **Rechercher dans toutes les branches** | désactivée | Toutes les [branches](branches-and-story-tree.md) sont parcourues, sinon seulement la branche active. |
| **Revalider tous les résumés** | activée | Après le remplacement, chaque [résumé](summaries.md) du livre est de nouveau valide, voir ci-dessous. |

Avec une expression régulière, la casse est toujours prise telle qu'elle est saisie ; commencez l'expression par `(?i)` pour l'ignorer. Appuyez sur **Rechercher**
(le bouton à droite des champs ; sur téléphone, en dessous). La barre de progression montre où en est la recherche et **Arrêter**,
à côté, l'interrompt. Une recherche ne modifie rien.

Le tableau liste chaque partie de l'histoire et chaque résumé qui contient une correspondance, avec son type et son identifiant. Ouvrez une ligne pour voir les
correspondances qu'elle contient : le texte autour de la correspondance, tel qu'il est et tel qu'il sera après le remplacement. Une correspondance ou un remplacement
trop long pour être affiché est indiqué par *[texte recherché]* ou *[texte de remplacement]*.

![Les correspondances d'une recherche, la première partie ouverte](../../images/search-replace-found.png)

Appuyer sur **Enter** dans le champ **Rechercher** ou **Remplacer par** revient à appuyer sur **Rechercher**.

Une fois la recherche terminée, les champs et les options sont verrouillés et le bouton **Remplacer** est activé. **Rechercher à nouveau** oublie
ce qui a été trouvé et déverrouille la fenêtre, pour que vous puissiez modifier la recherche. **Remplacer** modifie l'histoire : la fenêtre est entièrement
figée (même **Arrêter** ne fonctionne pas) jusqu'à la fin de l'opération, puis elle est de nouveau vide. Les parties remplacées sont marquées comme
modifiées, comme si vous les aviez modifiées vous-même.

Un remplacement dans le texte que décrit un [résumé](summaries.md#when-summaries-become-outdated) rendrait ce résumé obsolète.
Avec **Revalider tous les résumés** activée, Marginalia recalcule la valeur de contrôle de chaque résumé du livre (ceux de
toutes les branches aussi, ceux que le remplacement n'a pas touchés et ceux qui étaient déjà obsolètes), de sorte qu'ils sont tous valides
ensuite. Cela rend également valide un résumé obsolète sans que son texte soit examiné : utilisez donc cette option quand vous savez que les
résumés disent toujours ce qu'il faut.

Avec l'option désactivée, seuls les résumés couverts par la recherche sont mis à jour. Ceux qu'elle ne couvre pas (les résumés des
branches non parcourues, qui partagent leurs premières parties avec la branche active ; ou tous les résumés quand ils ne sont
pas parcourus) deviennent obsolètes. S'il existe de tels résumés, Marginalia vous indique combien et vous demande s'il faut continuer. Un
résumé qui était déjà obsolète le reste.

![L'avertissement sur les résumés qui deviendraient obsolètes](../../images/search-replace-warning.png)

Dans la [présentation pour téléphone](../phone.md), la même fenêtre présente les champs et les boutons les uns sous les autres, et le tableau a une
seule colonne qui montre le type et l'identifiant, puis, en dessous, la correspondance et le remplacement.

La [vue d'ensemble des résumés](summaries.md#search-and-replace-in-the-summaries) propose la même fenêtre pour les résumés uniquement.

La même opération de recherche et remplacement peut être lancée depuis la [ligne de commande](../commands/index.md#commands-that-come-with-marginalia)
avec `/search-replace-parts` ; une confirmation est demandée avant de remplacer.

<a id="importing-into-the-book"></a>

## Importer dans le livre

Le menu des paramètres (⚙) contient **Importer** (sous **Import et export**). C'est la fenêtre de l'onglet Books qui crée un nouveau livre à partir
d'un fichier (voir [Gérer les livres](managing-books.md#creating-a-book)), mais pour le livre dans lequel vous êtes : les parties sont **ajoutées à
l'histoire**. La **Source** est au choix l'archive zip de fichiers `.md`, un document (Word, LibreOffice, RTF, Markdown, texte
brut, EPUB), le zip d'un coffre Obsidian ou le zip d'un projet Scrivener ; chacune a le même texte et les mêmes options que là-bas
(le nombre de mots par partie et le niveau de titre des chapitres), et une ligne indique ce que l'import va produire. Les discussions de SillyTavern
et de LM Studio ne sont pas proposées : elles forment un arbre de branches, qui n'a pas sa place au milieu d'une histoire.

**Placer les parties** indique où elles vont :

- **À la fin de l'histoire** : après la dernière partie de la branche active (la première partie d'un livre vide).
- **Avant une partie** ou **Après une partie** : choisissez la partie dans la liste (les numéros sont les positions dans la branche active, avec le
  début du texte). Les parties sont placées entre deux parties : tout ce qui suivait cet endroit, avec toutes ses branches, vient après les nouvelles
  parties, et aucune partie n'est modifiée ni recréée. La fin de l'histoire reste où elle était (l'histoire est plus longue d'autant de parties).
  Les résumés qui couvrent cet endroit sont obsolètes, car ils décrivent l'histoire sans les nouvelles parties : la
  fenêtre des [résumés](summaries.md) les montre et les recrée.

![La fenêtre d'import d'un livre](../images/book-import-into.png)

Les parties d'une archive sont les fichiers dans l'ordre de leurs noms, les nombres à l'intérieur des noms étant comparés en tant que nombres (`2.md`
avant `10.md`), y compris dans les dossiers de l'archive. Les dossiers, les fichiers cachés (`.name`), le dossier `__MACOSX` et les fichiers qui ne sont pas
des `.md` sont ignorés. Le fichier constitue le texte de la partie tel quel, il n'est ni envoyé au modèle ni modifié ; toutes les parties comptent
comme écrites par vous.

L'import affiche une barre de progression avec le nombre de parties traitées. **Arrêter** y met fin après la partie en cours d'enregistrement : les parties
déjà ajoutées restent dans l'histoire (l'import n'est pas annulé), et un message indique combien ont été importées.

<a id="after-an-import"></a>

### Après un import

Quand les parties sont dans le livre, une fenêtre **Import terminé** propose les deux choses qui facilitent l'écriture d'une longue histoire (un livre qui
vient d'être importé comme nouveau livre est d'abord ouvert, et la fenêtre s'affiche par-dessus). Les deux se trouvent aussi dans le menu des paramètres (⚙, **Analyse**), pour
pouvoir être faites plus tard ou de nouveau :

- **Create summaries...** rédige les résumés de ce qui a été importé, voir [Créer des résumés](summaries.md#create-summaries). Faites-le en premier : un agent
  verrouille le livre pendant qu'il travaille.
- **Take lore notes with an agent...** lance un [agent](../agents.md) qui lit l'histoire et inscrit les personnages, les lieux, les objets et les
  termes qu'il trouve comme entrées du lorebook du livre, voir [Notes de lore](../agents.md#lore-notes-of-an-imported-book).

**Pas maintenant** ferme la fenêtre sans faire ni l'un ni l'autre.

![La fenêtre après un import](../../images/import-finished.png)

Le même import dans un lorebook est décrit dans [Import et export](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Exporter l'histoire

Le menu des paramètres (⚙) contient aussi **Exporter l'histoire**, qui enregistre la branche active dans un fichier texte, Markdown, HTML, Word, PDF ou
EPUB. Voir [Exporter un livre](export.md).

<a id="what-the-model-gets"></a>

## Ce que reçoit le modèle

Pour chaque nouvelle partie, Marginalia envoie :

1. Le **modèle principal** comme message système : rôle, entrées du [lorebook](../lorebooks/index.md), point de vue,
   temps, style et [résumés](summaries.md). Le prompt de jailbreak du
   [fournisseur d'inférence](../inference-providers.md#general-settings), s'il est activé, vient en premier.
2. Les parties précédentes de la branche active comme les réponses antérieures du modèle lui-même - autant qu'il en tient dans la
   [limite de contexte](../protocols.md#limits), les plus récentes en premier. Les parties plus anciennes qui ne tiennent pas sont omises (sauf si un
   [résumé](summaries.md) les couvre).
3. Le **prompt utilisateur** avec les instructions pour la nouvelle partie.

*Afficher le prompt* sur n'importe quelle partie montre exactement ce qui a été envoyé. Voir [Prompts du livre](prompts.md) pour les modèles.
