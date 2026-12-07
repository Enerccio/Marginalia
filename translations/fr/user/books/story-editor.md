---
label: Éditeur d'histoire
order: 90
---

# Éditeur d'histoire

L'onglet **Story** d'un livre est l'endroit où vous écrivez. Il affiche les parties de la [branche active](branches-and-story-tree.md)
du début à la fin.

![L'éditeur d'histoire](../../images/hero-story-editor.png)

Cette page décrit la disposition sur ordinateur. Sur un téléphone, l'histoire tient sur une seule colonne et le plan se trouve dans un tiroir, voir
[Utiliser Marginalia sur un téléphone](../phone.md#the-story).

| Zone | |
|---|---|
| **Outline** (à gauche) | Une entrée par partie, `#1`, `#2`... avec l'identifiant de la partie dans la base de données. Cliquez sur une entrée pour faire défiler jusqu'à la partie (les parties qui la précèdent sont d'abord chargées si elle ne l'est pas encore). L'en-tête indique le nombre de parties de la branche. Une partie qui a un [résumé](summaries.md) porte une petite icône de document après son entrée. L'extension [Chapter Marker](../extensions/chapter-marker.md) affiche ici les titres de chapitres. |
| **Lorebook** (à gauche, à côté d'Outline) | Un aperçu du lore du livre, avec un champ de recherche et une modification rapide du texte d'une entrée, voir [L'onglet du lorebook](#the-lorebook-tab). |
| **Annotations** (à gauche, à côté d'Outline) | Les [notes](annotations.md) sur des passages de l'histoire, pour le livre entier. |
| **Planner** (à gauche, à côté d'Outline) | Les scènes que vous prévoyez d'écrire, une liste que vous remplissez à la main, voir [L'onglet du planificateur](#the-planner-tab). |
| **Story** (au centre) | Le texte de chaque partie, avec son menu (☰) et ses métadonnées à droite, et en dessous la barre du bas. |
| **Barre du bas** | Le bouton **Summaries** (icône de liste) et le menu des réglages (⚙) à gauche, la ligne de commande, et le bouton **+** à droite. |

Voilà à quoi ressemble un nouveau livre. Tous ces éléments sont des onglets que vous pouvez disposer comme vous le souhaitez, l'histoire comprise, voir
[Organiser les onglets](#arranging-the-tabs). La séparation entre le panneau latéral et l'histoire peut être déplacée à la souris ; Marginalia
se souvient de l'endroit où vous l'avez laissée (il est enregistré avec le livre) et la remet là quand vous rouvrez le livre.

L'histoire s'ouvre toujours en bas, sur la partie la plus récente. Un long livre n'est pas affiché d'un seul coup : seules les dernières parties sont
chargées, et les précédentes sont ajoutées au-dessus à mesure que vous remontez, sans déplacer la partie que vous lisez. Les parties à
l'autre extrémité sont alors retirées, de sorte qu'il n'en reste jamais plus de chargées que ce qu'indique le réglage **Parts loaded at once in the story** de votre
[compte](../account.md) (s'il est vide, toutes sont chargées). Si vous faites défiler plus vite que les parties n'arrivent, une mention *Loading
earlier parts* (ou *later parts*) au bord signale qu'il y a encore du texte. Cliquer sur une partie dans le plan, ou en trouver une
avec la recherche, charge les parties qui l'entourent, et commencer une nouvelle partie vous ramène à la fin de l'histoire.

<a id="searching-the-story"></a>

### Rechercher dans l'histoire

Au-dessus du plan se trouve un champ de recherche pour le texte de la **branche sur laquelle vous êtes** (la recherche de l'arbre de l'histoire
porte sur toutes les branches). Comme un long livre n'est pas chargé d'un seul coup, la recherche du navigateur (Ctrl+F) ne peut pas trouver
de texte dans les parties qui ne sont pas chargées ; celle-ci le peut.

- Tapez ce que vous cherchez ; la recherche démarre quand vous arrêtez de taper. Si vous saisissez plusieurs mots, ils doivent tous figurer dans la même partie, une expression
  se met entre guillemets doubles (`"old key"`) et `*` remplace n'importe quels caractères (`light*house`). Les majuscules et minuscules ne sont pas distinguées.
- Chaque endroit où apparaît un mot est un résultat, et les résultats sont numérotés sur toute la branche. Sous le champ, vous voyez
  *Match 3 of 27, in part #5* et une barre indiquant où vous en êtes. L'histoire défile jusqu'au résultat et charge les parties qui l'entourent
  si elles ne le sont pas.
- Les boutons **haut** et **bas** mènent au résultat précédent et au suivant (après le dernier, on revient au premier).
  **Enter** dans le champ fait la même chose que le bouton bas, **Shift+Enter** que le bouton haut.
- Tous les résultats des parties chargées sont surlignés dans le texte, celui où vous êtes dans une couleur plus soutenue. Videz le
  champ pour retirer le surlignage.

Sur téléphone, la recherche se trouve dans le tiroir du plan ; le tiroir se ferme lorsqu'il affiche un résultat, rouvrez-le pour passer au suivant.

<a id="the-lorebook-tab"></a>

### L'onglet du lorebook

L'onglet **Lorebook** du panneau latéral affiche le lore du lorebook du livre sans quitter l'histoire : vous n'avez donc pas à
changer d'onglet pour vérifier ce que dit une entrée, ou pour y corriger un mot. Il est relu chaque fois que vous revenez à l'onglet *Story*, si bien que
les modifications faites dans l'onglet *Lorebook* du livre apparaissent aussitôt.

- Le **champ de recherche** en haut n'affiche que les entrées qui contiennent le texte dans leur nom, leur contenu, leur note ou leur filtre (les majuscules et minuscules ne sont pas distinguées).
- Le **crayon** d'une entrée ouvre une petite fenêtre avec son nom, l'indication de son utilisation ou non, le filtre et la façon dont il est recherché, le contenu
  et la note ; **Save** les enregistre (les étiquettes, l'ordre et les réglages d'activation se modifient dans l'onglet *Lorebook* du livre). Rien
  ne peut être modifié pendant qu'un agent travaille sur le lorebook.
- Le **bouton d'agrandissement** (⤢) ouvre l'[éditeur de lorebook en plein écran](../lorebooks/lorebooks.md#editing-in-full-screen) (sur ordinateur uniquement) : celui qui est
  à côté du champ de recherche l'ouvre sur le lorebook, celui d'une entrée sur cette entrée, celui d'un sous-lorebook (avec *Include sub lorebooks*) sur
  ce lorebook. L'onglet est rechargé quand vous fermez l'éditeur.

- Chaque entrée est une ligne avec son nom et le crayon ; la flèche l'ouvre pour montrer son **contenu** (mis en forme en Markdown) et le **texte qui l'active** (le
  *Filtering Text/Pattern*, avec une mention quand il s'agit d'une expression régulière).
- **Include sub lorebooks** affiche le lorebook et chacun de ses sous-lorebooks (ainsi que les leurs, quelle que soit la profondeur) comme des lignes à part, avec leurs entrées
  en dessous ; cliquez sur la flèche d'un lorebook pour masquer ses entrées. Sans cette option, seules les entrées du lorebook du livre sont listées.
- Les entrées et les lorebooks désactivés (qui ne sont pas utilisés pour l'histoire) apparaissent estompés.
- Un livre sans lorebook affiche une note à la place.

![L'onglet Lorebook avec deux entrées ouvertes](../../images/story-lorebook-tab.png)

Comme tout onglet de l'éditeur, il peut être détaché dans un panneau à part, voir ci-dessous.
<a id="the-planner-tab"></a>

### L'onglet du planificateur

L'onglet **Planner** est la liste des scènes par lesquelles vous voulez faire passer l'histoire, dans l'ordre que vous souhaitez. Chaque scène correspond aux détails d'un tour qui
l'écrit : un **titre** pour la liste, le **cadre de la scène**, le **personnage point de vue**, les **personnages présents** et les **instructions**, soit les quatre mêmes
champs que dans le formulaire de nouveau tour.

![L'onglet Planner avec quatre scènes, la première étant écrite](../../images/planner-tab.png)

- **Add scene** ouvre un formulaire pour une nouvelle scène ; elle va à la fin de la liste. Le stylo modifie une scène, les flèches la montent ou la descendent, la corbeille la supprime.
- Le **+** sur la ligne d'une scène **insère une nouvelle scène** juste en dessous, entre cette scène et la suivante.
- Le bouton de fusion d'une scène **la fusionne avec la suivante** : un formulaire s'ouvre avec les détails des deux déjà réunis (les deux titres, les cadres de scène
  et les instructions les uns sous les autres, les personnages présents des deux, le personnage point de vue de la première ; quand la seconde scène en a un autre, le formulaire
  indique lequel). Modifiez ce qui ne convient pas et appuyez sur **Merge** (ou <kbd>Ctrl/Cmd+Enter</kbd>) : les deux scènes n'en font plus qu'une, à la place de la première. Celle-ci n'est
  marquée comme faite que si les deux l'étaient.
- **Import from the branch** ajoute une scène pour chaque partie de la branche sur laquelle se trouve le livre (de la première partie à la plus récente) qui possède des détails de tour : son
  cadre de scène, son personnage point de vue, ses personnages présents et ses instructions, avec la première ligne des instructions comme titre. Les parties sans détails de tour
  sont laissées de côté, et les scènes se placent après celles que vous avez déjà, sans être marquées comme faites. Servez-vous-en pour préparer la réécriture d'une histoire que vous avez écrite : importez, fusionnez les tours
  qui vont ensemble, insérez ce qui manque, puis écrivez les scènes sur une nouvelle branche ou dans une copie du livre.
- La case devant une scène indique qu'elle est **faite** (écrite) : le titre est barré et la scène est estompée. Rien ne la coche à votre place, faites-le
  quand vous avez écrit la scène. La ligne au-dessus de la liste compte combien de scènes sont faites.
- **Cliquez sur une scène** pour placer ses détails dans le **formulaire de nouveau tour** (le formulaire s'ouvre, avec le cadre, le point de vue, les personnages présents et les instructions de la
  scène ; ce qui s'y trouvait est remplacé), puis appuyez sur **Generate** quand le résultat vous convient. Sur téléphone, le tiroir se ferme d'abord.
- **Write automatically** écrit les prochaines scènes qui ne sont pas faites, l'une après l'autre, dans leur ordre, sans que vous ayez
  à cliquer. Choisissez combien (toutes par défaut). Chaque scène suit le cycle complet d'une partie que vous générez : la partie est
  générée à partir des détails de la scène, puis [ce qui suit une partie générée](#what-follows-a-generated-part) s'exécute (l'annotation et la
  réécriture automatiques, les traducteurs, les suivis, l'audio, selon la configuration du livre), la scène est cochée comme faite, et la
  suivante commence.
  - **Summarize while writing** (activé par défaut) évite que l'invite ne perde les scènes les plus anciennes : après une scène, lorsque les parties
    sans [résumé](summaries.md) dépassent au total **Summarize when the text without a summary is over**, elles sont
    résumées, mais au moins **Keep the newest text without a summary** reste tel quel. Les résumés s'arrêtent toujours à la fin d'une
    partie. La fusion des anciens résumés en [méta-résumés](summaries.md#meta-summaries) reste à votre charge.
  - **Pause**, sur son entrée dans le [panneau des exécutions](#the-panel-of-the-runs), laisse le travail en cours se terminer (la scène, ou l'étape
    qui suit sa partie), puis attend avant l'étape ou la scène suivante ; **Resume** reprend. La pause retient aussi ce qui suit la partie de la scène : mettez en pause
    pendant l'écriture d'une scène pour la relire avant son annotation, ou pendant l'annotation pour corriger les notes avant la réécriture.
    Un **Resume** sur l'une ou l'autre entrée relance les deux.
  - L'écriture automatique ne démarre pas si une étape suivant une partie devait vous attendre : l'annotation automatique qui demande avant d'ajouter ses notes,
    ou une réécriture qui demande avant d'être appliquée. Autorisez d'abord le livre à les accepter sans demander (ou désactivez-les) ; le message nomme
    les étapes concernées.
  - L'exécution forme une seule entrée du [panneau des exécutions](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, et son bouton **Stop** l'arrête
    là où elle en est : les scènes déjà écrites restent cochées, la scène en cours ne l'est pas (sa partie reste dans l'histoire). Fermer la
    page l'arrête aussi, tout comme une étape qui échoue ; un message indique combien de scènes ont été écrites.

  ![Write automatically : le nombre de scènes, et les résumés en cours de route](../../images/planner-write-automatically.png)
- Les scènes sont enregistrées avec le livre, elles figurent donc dans ses sauvegardes et ses copies. Un modèle peut lui aussi ajouter des scènes : l'[assistant d'intrigue](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  de l'extension Arc Outline et un [agent](../agents.md) peuvent lire et modifier le planificateur à l'aide de [commandes](../commands/index.md#the-planner) ; la liste
  affiche aussitôt ce qu'ils ont ajouté.

![Le formulaire d'une nouvelle scène](../../images/planner-scene-dialog.png)

![Un clic sur une scène remplit le formulaire de nouveau tour avec ses détails](../../images/planner-new-turn.png)

Comme tous les onglets de l'éditeur, il peut être détaché dans un panneau à part, voir ci-dessous.

<a id="arranging-the-tabs"></a>

### Organiser les onglets

L'éditeur est un ensemble d'onglets : **Story**, l'histoire elle-même (les parties et la barre inférieure en dessous), **Outline**, **Lorebook**, et les
onglets que les [extensions](../extensions/index.md) ajoutent (Characters, Arcs, Side Query...). Faites glisser un onglet par son en-tête pour les
réorganiser (sur ordinateur uniquement, le téléphone conserve une seule colonne avec le plan dans un tiroir). Un nouveau livre a les onglets Outline et Lorebook dans un panneau
à gauche, et l'onglet Story dans une colonne à part à droite ; vous pouvez placer l'histoire où vous voulez, par exemple au milieu avec le
plan d'un côté et le lore de l'autre, ou au-dessus du plan :

- Déposez-le sur l'une des bandes en pointillés qui apparaissent au-dessus, entre et sous les panneaux d'une colonne pour le **détacher** dans un
  panneau à part dans cette colonne ; les panneaux d'une colonne sont empilés les uns sous les autres.
- Déposez-le sur l'une des bandes hautes à gauche, à droite ou entre les colonnes pour le **détacher sur le côté** : il obtient une
  colonne à lui, à côté des autres. Élargissez l'éditeur à l'aide des séparateurs pour faire de la place à davantage de colonnes.

Les panneaux et les colonnes sont séparés par des séparateurs mobiles : faites-les glisser pour donner à chaque panneau la place dont vous avez besoin. Les tailles sont enregistrées
avec la disposition.

![La barre latérale avec Characters dans une colonne à part et Side Query en dessous](../../images/story-editor-tabs.png)

- Déposez-le sur l'en-tête d'onglet ou sur le corps d'un autre panneau pour qu'il **rejoigne** ce panneau (le déposer sur un onglet le place avant cet
  onglet, le déposer sur le corps le place en dernier). Un panneau qui perd son dernier onglet disparaît, de même qu'une colonne sans panneaux.

La disposition et les tailles sont enregistrées avec le livre, si bien que vous les retrouvez à la prochaine ouverture et dans tous les navigateurs, tout comme l'onglet que chaque
panneau affiche. Un onglet d'une extension qui n'est pas chargée garde sa place en attendant le
retour de l'extension.

L'histoire est toujours quelque part : son onglet ne peut pas être fermé, et un onglet qui partage un panneau avec d'autres onglets est masqué
tant qu'un autre est sélectionné. Tout ce qui affiche une partie fait revenir l'histoire : cliquer sur une entrée du plan ou sur un résultat de la
recherche, choisir une branche dans l'[arbre de l'histoire](branches-and-story-tree.md) et lancer une génération sélectionnent d'abord l'onglet
**Story**. Pendant qu'une génération prépare son invite (en général quelques secondes), les autres onglets sont désactivés ; dès que le modèle écrit, ils sont
de nouveau utilisables, voir [ci-dessous](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Réduire des onglets

Chaque onglet, sauf l'histoire, a un petit bouton **⌄** (chevron) à côté de son nom. Il **réduit** l'onglet : celui-ci quitte son panneau (un panneau
dont tous les onglets sont réduits disparaît pour le moment) et son icône ronde, un cercle coloré avec un dessin (une liste pour
le plan, un livre pour le lorebook, une bulle de dialogue pour les annotations, une loupe pour Side Query, et ainsi de suite ; un onglet d'une
extension qui n'a pas de dessin reçoit une ou deux lettres), apparaît dans une barre au
bord de l'éditeur. Survolez l'icône pour voir de quel onglet il s'agit. Rien n'est fermé, l'onglet conserve ce qu'il affichait. Cliquez sur
l'icône et l'onglet revient dans le panneau et à la place parmi les onglets où il se trouvait, et il est affiché.

La barre est présente tant qu'un onglet est réduit. Le bouton en haut de celle-ci (les flèches en cercle) envoie la barre vers le côté suivant de
l'éditeur, dans le sens des aiguilles d'une montre : gauche, haut, droite, bas. L'histoire ne peut pas être réduite, il y a donc toujours quelque chose à l'écran.

![Onglets réduits dans la barre au bord de l'éditeur](../../images/story-minimized-tabs.png)

Les icônes sont rangées dans l'ordre alphabétique des noms des onglets tant que vous ne le changez pas : faites glisser une icône sur une autre et elle prend
la place de celle-ci. Les onglets réduits, l'emplacement de la barre et l'ordre des icônes sont enregistrés avec le livre, tout comme la disposition et les tailles.

<a id="maximizing-a-tab"></a>

### Agrandir un onglet

**Double-cliquez** sur le nom d'un onglet et il occupe seul tout l'éditeur : les autres onglets, les autres panneaux et la barre des onglets
réduits sont masqués pour le moment. Double-cliquez de nouveau dessus et tout revient comme avant, avec les mêmes panneaux, tailles et
onglets affichés. Ouvrir un autre onglet (depuis le menu ou avec un raccourci clavier) fait aussi tout réapparaître. L'agrandissement n'est pas enregistré
avec le livre : un livre rouvert affiche tous ses panneaux.

<a id="the-default-arrangement"></a>

### La disposition par défaut

Un nouveau livre s'ouvre avec la disposition standard (le plan, le lorebook et les annotations à gauche, l'histoire à
droite). Pour faire de votre propre disposition la disposition standard, placez les onglets comme vous les aimez (panneaux, tailles, onglets réduits, côté de
la barre) et choisissez **Save layout as my default** dans le menu des réglages (⚙) de l'histoire. Chaque livre qui n'a pas de disposition
propre (un livre que vous n'avez pas réorganisé) s'ouvre alors avec celle-ci ; un livre que vous avez organisé garde sa disposition. La disposition par défaut est
conservée dans vos réglages d'utilisateur.

Pour revenir à la disposition par défaut, choisissez **Restore default layout** dans le menu des réglages (⚙) de l'histoire et confirmez. Il s'agit de
celle que vous avez enregistrée, ou de la disposition standard si vous n'en avez enregistré aucune. Cela ne fait que replacer les onglets (et oublie les tailles et ce qui est
réduit) : vos textes, l'onglet que chaque panneau affiche et les onglets des extensions restent, ces derniers dans le premier panneau.

<a id="writing-the-next-part"></a>

## Écrire la partie suivante

1. Cliquez sur **+** dans le coin inférieur droit. Le panneau *New Turn Instructions* s'ouvre.
2. Remplissez les champs. Ils sont tous facultatifs, mais le modèle a besoin d'au moins quelques indications :

   | Champ | |
   |---|---|
   | **Scene Setting** | Où et quand se déroule la partie, par exemple *Le phare, une nuit de tempête à la fin de l'automne*. |
   | **POV Character** | Le personnage du point de vue duquel la partie est écrite. |
   | **Present Characters** | Qui est présent dans la scène, et dans quel état. |
   | **Instructions** | Ce qui doit se passer dans cette partie. |

   *Scene Setting*, *POV Character* et *Present Characters* sont remplis à partir de la dernière partie, vous ne modifiez donc
   que ce qui est différent. *Instructions* est vide à chaque fois.
3. Cliquez sur **Generate**.

![Le panneau New Turn Instructions](../../images/new-turn-instructions.png)

La nouvelle partie apparaît à la fin et se remplit à mesure que le modèle l'écrit. Pour les [modèles à raisonnement](../inference-providers.md#reasoning-models),
le raisonnement apparaît d'abord sous **View Reasoning**.

Pendant qu'une partie est générée, le bouton **+** se transforme en un bouton **Stop** rouge. L'arrêt conserve comme partie le texte écrit
jusque-là.

<a id="while-a-part-is-generated"></a>

### Pendant la génération d'une partie

Durant les premières secondes, pendant que le prompt est assemblé à partir du livre, toute la fenêtre du livre attend. Dès que le modèle commence
à écrire, seules la nouvelle partie et les parties qui la précèdent sont bloquées :

- **La nouvelle partie** ne peut pas être touchée tant qu'elle n'est pas terminée : ni modification, ni menu.
- **Les parties qui la précèdent** restent où elles sont : vous pouvez les modifier, les annoter et les retravailler, mais pas les supprimer, les fusionner ni créer des branches à partir d'elles, et
  l'histoire reste sur sa branche (pas de swipe, pas de changement de branche). Une modification d'une partie antérieure, ou du lore, n'atteint pas la
  partie en cours d'écriture : son prompt a déjà été assemblé. Elle compte pour ce qui vient après.
- **Tout le reste est libre** : le lore, les réglages et le prompt du livre, les onglets de la barre de gauche (side query, arc outline, notes...),
  la barre de commandes. Une requête au modèle attend qu'une connexion du modèle se libère si la génération occupe la seule.
- **En attente** : un deuxième tour, la recherche et le remplacement, une importation dans le livre et la suppression en masse. Les onglets de l'arbre et des sauvegardes attendent aussi.

Ce que la fenêtre grise est également refusé lorsqu'une commande, un agent ou une extension le demande : Marginalia nomme ce qui fait obstacle
(*This is in use: …*).

**Quitter le livre arrête la génération.** Le bouton de sortie demande d'abord confirmation ; *Yes* revient à **Stop** : ce qui est arrivé est conservé. Fermer
l'onglet du navigateur a le même effet, et le navigateur demande confirmation avant de fermer ou de recharger l'onglet pendant qu'une partie est générée. Une brève coupure
du réseau, ou un ordinateur portable refermé pendant une minute, ne compte pas comme un départ : la page revient et affiche ce qui est arrivé entre-temps.

Lorsque le modèle renvoie une erreur (serveur inaccessible, mauvaise clé d'API, contexte trop long...), l'erreur est affichée.
Si aucun texte n'est encore arrivé, l'histoire reste telle qu'elle était : une nouvelle partie ou un nouveau swipe est supprimé et une partie régénérée retrouve son
texte précédent. Le texte déjà arrivé avant l'erreur est conservé, comme avec **Stop**. Corrigez le problème et
relancez la génération.

La façon dont les champs sont insérés dans le prompt est définie par le [User Prompt](prompts.md#user-prompt) du livre. Avec le user
prompt par défaut, le modèle les reçoit sous les noms *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* et *Plot Specifications for the Next Part*.

!!!
Le texte est écrit en Markdown : `*italics*`, `**bold**`, `# Heading` et ainsi de suite sont affichés avec leur mise en forme. Une partie avec un
titre `#` est un chapitre pour l'extension [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Faire rédiger les instructions

Vous ne savez pas ce qui doit se passer ensuite ? **Draft Instructions**, sous le champ *Instructions* du panneau, permet au modèle d'écrire
les instructions à votre place, comme vous le feriez. Une fenêtre s'ouvre avec :

| | |
|---|---|
| **Guidance** | Ce dont la partie doit traiter : une idée approximative, une direction (« elle l'interroge au sujet de la lettre »), ou rien du tout, et le modèle poursuit l'histoire là où elle mène. Ce champ contient au départ ce que vous avez déjà saisi dans *Instructions*. |
| **Plan of the Story** | Uniquement quand quelque chose en fournit un. L'[Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) le fait, avec les données du chapitre en cours. En lecture seule ; le modèle le suit. |

**Draft Instructions** lance le modèle et affiche la réponse au fil de son arrivée dans **Drafted Instructions**, que vous pouvez modifier ou vider
avant de continuer ; **Draft Again** fait un nouvel essai, **Stop** conserve ce qui est arrivé. Rien n'est changé tant que vous n'avez pas cliqué sur
**Use as Instructions** : le texte remplace alors les *Instructions* du panneau (les autres champs ne sont pas touchés) et le panneau s'ouvre
de nouveau, prêt pour **Generate**.

Le modèle reçoit l'histoire jusqu'ici (la partie ancienne sous forme de [résumés](summaries.md), comme lors d'une génération), le cadre de la scène, le point de vue et
les personnages présents qui figurent dans le panneau, le lore de la dernière partie, vos dernières instructions comme exemples de votre façon de les écrire, vos
indications et le plan. Il ne voit pas les entrées de votre lorebook qu'un nouveau tour activerait. La requête est le
[prompt « impersonate »](prompts.md#impersonate-prompt). Le modèle est celui du livre ; la rédaction coûte des tokens comme toute requête.

![Rédaction des instructions du prochain tour](../../images/impersonate-dialog.png)

La commande [`/impersonate`](../commands/index.md) fait la même chose et renvoie le texte. Les [agents](../agents.md) n'y ont pas accès, ils écrivent
l'histoire avec leurs propres instructions.
<a id="the-settings-menu"></a>

## Le menu des réglages

Le menu des réglages (⚙) dans la barre du bas regroupe ce qui agit sur l'ensemble de l'histoire. **Search and replace** se trouve en haut ; le reste est rangé dans des sous-menus
(sur téléphone aussi, à l'exception des éléments réservés à l'ordinateur) :

| Sous-menu | Éléments |
|---|---|
| **Appearance** | **Change Styles For Text**, **Highlight Generated Text** et **Annotations in the margin** (sur ordinateur uniquement, pour le dernier) |
| **Analysis** | **Annotate a range of parts with AI**, **Create summaries**, **Take lore notes with an agent**, **Automatic annotation**, **Phrase watch list**, **Branch Tokens**, **Lore Usage**, **Statistics** |
| **Import & export** | **Import**, **Export story** (ainsi que les éléments des extensions qui importent ou exportent, comme **Export instructions**) |
| **Cleanup** | **Clear history of the book**, **Empty trash of the history**, **Mass delete** |
| **Layout** (sur ordinateur uniquement) | **Save layout as my default**, **Restore default layout** |

Les éléments apportés par les [extensions](../extensions/index.md) se trouvent dans le sous-menu qui leur convient, ou à la fin du menu. Les touches associées aux éléments sont indiquées dans
*Settings → Keyboard shortcuts*, où chaque élément est nommé avec son sous-menu (*Analysis › Statistics*). Les sections ci-dessous indiquent où se trouve chaque élément.

<a id="the-part-menu"></a>

## Le menu d'une partie

Chaque partie possède un menu (☰) dans son coin supérieur droit. **Edit**, **Discard Changes**, **Regenerate**, **Swipe**, **Redraft**, **History** et **Images** figurent dans le
menu lui-même, **Delete** en est le dernier élément, et le reste se trouve dans quatre sous-menus : **Annotations** (*Annotate part*, *Annotate with AI*), **Summary**
(*Generate summary* / *View summary*, *Delete summary*), **Inspect** (*Show Prompt*, *Compare Prompt*, *Token Usage*, *Lore Usage*) et **Branch & merge** (*Branch Story*,
*Merge into previous part*). Un sous-menu qui ne contient rien pour la partie n'est pas affiché. Le Reviewer ajoute son sous-menu **Review** après *Summary*. Les éléments :

| Élément | |
|---|---|
| **Edit** | Transforme le texte en un champ modifiable. **Save** (le même élément du menu) l'enregistre. Lancer une génération ou quitter l'onglet enregistre aussi les modifications en cours. |
| **Discard Changes** | Uniquement pendant la modification du texte : ferme le champ sans enregistrer, la partie conserve le texte de son dernier enregistrement. Si vous avez modifié le texte, une confirmation vous est d'abord demandée. |
| **Regenerate** | Réécrit la dernière partie en remplaçant son texte. Uniquement sur la dernière partie. |
| **Swipe** | Écrit une autre version de la dernière partie et conserve l'ancienne dans une branche distincte. Uniquement sur la dernière partie. Voir [Branches et arbre de l'histoire](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Redraft** | Fait réécrire cette partie par le modèle à partir de vos instructions, sur n'importe quelle partie, voir [ci-dessous](#redrafting-a-part). Pas pendant la modification du texte. |
| **History (n)** | Les [versions du texte](version-history.md) de la partie, avec le nombre de versions : comparez-les, rétablissez-en une, donnez-lui un nom. Pas pendant la modification du texte. |
| **Annotate part** | Crée une [note](annotations.md#making-an-annotation) sur la partie entière. Pour annoter des mots, sélectionnez-les et faites un clic droit (**Annotate selection**). |
| **Annotate with AI** | Fait [relire la partie](annotations.md#letting-a-model-annotate) par un modèle, qui propose des notes. Pas pendant la modification du texte. Pour plusieurs parties à la fois, utilisez **Annotate a range of parts with AI** dans le menu des réglages (⚙), et pour chaque nouvelle partie **Automatic annotation** (voir [Annotations](annotations.md#annotating-every-new-part-automatically)). |
| **Branch Story** | Démarre une nouvelle branche à partir de cette partie, voir [Branches et arbre de l'histoire](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Merge into previous part** | Ajoute le texte de cette partie à celle qui la précède, voir [ci-dessous](#merging-a-part-into-the-previous-one). Pas sur la première partie. |
| **Show Prompt** | Affiche le prompt exact qui a été envoyé au modèle pour cette partie, dans les onglets *YAML*, *JSON* et *Raw*. |
| **Token Usage** | Montre comment le contexte du modèle a été utilisé pour cette partie : un graphique des sections du prompt (instructions du modèle, lore, images du lore, résumés, histoire jusqu'ici, vos instructions, place réservée à la réponse) et la taille de chaque message envoyé au modèle. Si une partie de l'histoire n'a pas pu tenir, le nombre de parties laissées de côté est indiqué. Les parties écrites avant que ces données soient enregistrées n'ont pas de graphique. |
| **Lore Usage** | Liste les entrées du [lorebook](../lorebooks/index.md) qui sont entrées dans le prompt de cette partie, avec le nombre de tokens que chacune a coûté et ce qui l'a trouvée (le prompt, ou le contenu d'une autre entrée quand le lorebook effectue une recherche plus profonde). Pour les parties tapées à la main, écrites avant que ces données soient enregistrées, ou écrites pour un livre sans lorebook, il est indiqué que rien n'a été enregistré. Pour le livre entier, utilisez **Lore Usage** dans le menu des réglages (⚙), voir [ci-dessous](#which-lore-entries-were-used). |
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
| **Words** | Le nombre de mots de la partie. |
| **Turn Details** | Les instructions à partir desquelles la partie a été écrite. |

<a id="turn-details"></a>

### Détails du tour

**Turn Details** ouvre les champs *Scene Setting*, *POV Character*, *Present Characters* et *Instructions* à partir desquels la partie a été
écrite. Pour la dernière partie, vous pouvez les modifier (les changements sont enregistrés immédiatement), et ils sont utilisés par *Regenerate* et
*Swipe*. Pour les parties précédentes, ils sont en lecture seule.

![Détails du tour d'une partie](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Modifier le texte

Le texte généré vous appartient : vous pouvez le changer. Choisissez **Edit** dans le menu de la partie, modifiez le texte, puis choisissez **Save**. Les parties
modifiées sont envoyées au modèle telles que vous les avez modifiées.

Modifier une partie couverte par un [résumé](summaries.md) rend ce résumé obsolète ; Marginalia s'en aperçoit à la génération
suivante et abandonne le résumé. Pour que cela n'arrive pas à votre insu, **Save** vérifie d'abord le nouveau texte : s'il
doit rendre des résumés obsolètes, une fenêtre indique combien et propose **Back to editing** (rien n'est enregistré, l'éditeur reste
ouvert avec votre texte), **Save anyway** (les résumés deviennent obsolètes) et **Save and revalidate summaries** (le texte est
enregistré et les résumés restent valides, pour un changement qui ne modifie pas ce qu'ils disent, comme une coquille). La vérification a lieu pour
**Save** (le menu, le raccourci et le bouton de l'éditeur) ; les enregistrements automatiques, par exemple quand vous lancez une génération
alors que l'éditeur est ouvert, ne vous demandent rien.

<a id="keyboard-shortcuts"></a>

## Raccourcis clavier

Sur ordinateur (la [disposition pour téléphone](../phone.md) n'en a pas), toute la boucle d'écriture fonctionne au clavier :

| Touche | |
|---|---|
| `+` | Ouvre le panneau *New Turn Instructions* avec le curseur dans *Instructions*. |
| `Ctrl+Enter` | Lance la génération depuis le panneau ouvert. `Esc` le ferme ; le clavier revient à l'histoire. |
| `Ctrl+.` | Arrête la génération en cours. |
| `s` / `r` | **Swipe** / **Regenerate** la dernière partie. |
| `e` | Ouvre l'éditeur de la partie la plus visible à l'écran (la dernière partie si aucune ne l'est). |
| `Ctrl+S` | Enregistre la partie en cours de modification (même quand le curseur est dans son texte). |
| `/` | Place le curseur dans la barre de commandes (l'onglet de l'histoire est d'abord affiché). |
| `Ctrl+Shift+F` | Ouvre l'onglet *Outline* et place le curseur dans la recherche de la branche (`Enter` / `Shift+Enter` vont à l'occurrence suivante / précédente). |
| `Ctrl+Shift+H` | Ouvre la fenêtre *Search and replace* du livre. |
| `a` | **Annotate selection** : crée une note sur le texte sélectionné dans une partie. |
| `Alt+PageDown` / `Alt+PageUp` | Affiche l'onglet suivant / précédent, en parcourant les onglets de tous les panneaux dans l'ordre de la disposition, puis en recommençant. |

Une touche sans `Ctrl`, `Alt` ni `Meta` (comme `+`, `s`, `r`, `e`, `a`, `/`) ne fonctionne que lorsqu'aucun champ de texte n'a le focus, de sorte qu'elle
ne vous gêne jamais pendant la saisie. Les raccourcis fonctionnent dans l'onglet de l'histoire du livre ouvert, et pas tant qu'une autre fenêtre est
ouverte par-dessus. Les boutons indiquent leur touche dans l'infobulle, et le menu de la dernière partie l'affiche après *Edit*, *Regenerate* et *Swipe*. Sur Mac, `Cmd` fonctionne là où une touche indique `Ctrl` (sauf si vous avez attribué cette touche `Cmd` à une autre action). Vous pouvez changer chaque touche dans
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Supprimer une partie

**Delete** retire la partie de l'histoire. Les parties qui la suivaient restent et s'enchaînent à la partie qui la précédait : supprimer une partie au milieu de l'histoire ne fait donc que l'enlever. Si vous supprimez la dernière partie, celle qui la précède devient la nouvelle fin de la branche.

<a id="deleting-many-parts-at-once"></a>

### Supprimer plusieurs parties à la fois

Le menu des réglages (⚙) propose **Mass delete**. Une fois activé, il place une case à cocher à gauche de chaque partie et affiche sous l'histoire une barre avec le nombre de parties cochées et un bouton **Delete**. Cochez les parties dont vous voulez vous débarrasser (les coches sont conservées pendant que vous faites défiler, l'histoire ne chargeant qu'une fenêtre de parties à la fois) ; **Shift + clic** sur une case coche (ou décoche) toutes les parties situées entre celle-ci et celle sur laquelle vous avez cliqué auparavant ; une partie cochée est teintée de rouge. Appuyez ensuite sur **Delete** : après confirmation, les parties sont supprimées une à une derrière une barre de progression qu'on ne peut pas arrêter. Elles sont supprimées comme une partie seule : les parties qui suivaient une partie supprimée s'enchaînent à la partie qui la précédait, et les parties supprimées vont à la corbeille. L'histoire est alors de nouveau affichée et la suppression en masse est désactivée. **Cancel** dans la barre, ou un nouveau choix de **Mass delete**, la désactive sans rien supprimer. Lancer une génération la désactive aussi. Une partie cochée sur laquelle travaille une fenêtre ou une traduction reste dans l'histoire, et Marginalia indique ce qui l'occupe.

![La suppression en masse avec quelques parties cochées](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Retravailler une partie

**Regenerate** et **Swipe** ne fonctionnent que sur la dernière partie et la réécrivent de zéro. **Redraft** fonctionne sur n'importe quelle partie, même ancienne et située au milieu de l'histoire, et conserve ce que vous ne demandez pas de changer. Choisissez **Redraft** dans le menu de la partie :

1. Écrivez ce qui doit changer dans **Instructions for the redraft** : *ajoute plus de dialogue entre les deux*, *rends le combat plus long*, *supprime l'explication de la carte*, *garde la fin telle quelle*. Sans instructions, la partie est réécrite avec les mêmes événements.
2. Choisissez **Length** si la partie doit devenir **Shorter** ou **Longer** (la valeur par défaut est **Same length**) : une phrase qui le demande est ajoutée après vos instructions (voir [Redraft Shorter Prompt et Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Choisissez **Redraft**. Le texte s'écrit au fur et à mesure dans **Redrafted text** ; **Stop** l'interrompt avant la fin. Choisissez **Redraft again** pour un nouvel essai, avec d'autres instructions si vous le souhaitez. **Differences** montre, mot à mot, ce qui a changé par rapport à la partie.
   Quand la partie a des [annotations](annotations.md) ouvertes, **Deal with the open annotations of the part** (cochée au départ) les transmet aussi au modèle, et **Apply** les marque comme résolues.
3. Le texte retravaillé est un champ que vous pouvez encore modifier (l'icône dans son coin l'agrandit pour afficher tout le texte), et **Differences** suit vos modifications. **Apply** remplace le texte de la partie par celui-ci ; **Close** le jette. Rien ne change dans le livre avant **Apply**.

![La fenêtre de réécriture : les instructions, le nouveau texte et les différences](../../images/redraft-dialog.png)

Le modèle reçoit les [prompts de réécriture](prompts.md#redraft-prompt) : la partie, vos instructions, l'histoire qui précède la partie (le début de l'histoire sous forme de [résumés](summaries.md) là où il en existe de valides, le reste en texte intégral, la partie la plus récente en priorité quand tout ne tient pas), autant de l'histoire qui suit la partie qu'il y a de place (jusqu'à un quart de l'espace disponible), le lore que les lorebooks donnent maintenant à cette partie (recalculé pour le tour de la partie, de sorte qu'une modification d'une entrée se répercute sur la réécriture ; le lore avec lequel la partie a été écrite n'est utilisé que si le livre n'a pas de lorebook), le point de vue, le temps et le style du livre, ainsi que le cadre de la scène, le personnage point de vue, les personnages présents et les instructions du tour dont la partie est issue. L'histoire qui suit la partie est fournie pour que le nouveau texte y mène toujours : les événements sur lesquels s'appuient les parties suivantes devraient être conservés.

La partie garde sa place, son résumé, ses images et la manière dont elle a été générée ; son texte, ses mots et ses tokens sont remplacés et la partie compte comme modifiée. Appliquer la réécriture est une modification au même titre que **Save** dans l'éditeur : les [résumés](summaries.md) qui décrivent l'ancien texte deviennent donc obsolètes, et Marginalia indique combien. Un résumé placé sur la partie elle-même en fait partie.

Quand un résumé décrit la partie (la partie en a un, ou une partie plus récente de la branche), la fenêtre propose la case à cocher **Revalidate the summaries this redraft makes outdated**, décochée au départ. Cochez-la quand les résumés disent toujours juste (la réécriture a changé la formulation, pas ce qui se passe) : **Apply** recalcule alors leur empreinte et ils restent valides. Laissez-la décochée quand les événements ont changé, et refaites les résumés.

La fenêtre ne bloque pas l'histoire, voir [Travailler à côté de la fenêtre](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Travailler à côté des fenêtres de réécriture et d'annotation

Sur un ordinateur, les fenêtres **Redraft** et **Annotate with AI** se placent à droite de l'histoire et la laissent utilisable : vous pouvez lire, faire défiler et modifier l'histoire pendant que le modèle écrit. Faites glisser une fenêtre par son titre pour la déplacer, ou par son bord pour la redimensionner. La flèche (⌄) dans le titre replie une fenêtre dans le [panneau des exécutions](#the-panel-of-the-runs) en bas à gauche de la page : le modèle continue, **Open** (ou un clic sur l'entrée) fait revenir la fenêtre et **Stop** arrête le modèle (une fois qu'il a terminé, **Close** ferme la fenêtre). Sur un téléphone, les fenêtres couvrent toujours l'histoire, mais elles se replient de la même façon.

![La fenêtre de réécriture à côté de l'histoire pendant que le modèle écrit, et l'exécution dans le panneau en bas à gauche](../../images/redraft-beside-story.png)

**Close et Stop sont deux choses différentes.** Le bouton **Stop** de la fenêtre arrête le modèle et la fenêtre reste avec ce qui est arrivé. **Close** pendant que le modèle travaille ne l'arrête pas : la fenêtre se replie dans le panneau et le modèle continue dans sa file d'attente ; sa réponse se trouve dans la fenêtre quand vous la rouvrez. Fermez une fenêtre dont le modèle a terminé, ou faites **Close** dans le panneau, et elle disparaît ; fermer le livre ou l'onglet du navigateur arrête aussi une fenêtre repliée. Il en va de même pour les autres fenêtres qui attendent un modèle : un **résumé** (ainsi que *Create summaries*, *Rewrite all summaries*), le [Reviewer](../extensions/reviewer.md), la description du livre, les générateurs de lore et de plan, les générateurs d'images et de manga, et le rédacteur de personas de Beta Readers. Les fenêtres *Studio* et *Convert* du livre audio ne bloquent pas non plus la page ; les fermer n'a jamais arrêté la conversion.

Tant qu'une fenêtre est ouverte (ou repliée) sur une partie, la partie indique à côté de son menu ce que fait cette fenêtre (*Redrafting · The book*), et **Regenerate**, **Swipe**, **Redraft**, **Annotate with AI**, **Merge into previous** et **Delete** sont désactivés pour cette partie, afin que la fenêtre ne perde pas sa partie. Modifier la partie reste possible. Fermer le livre ferme ses fenêtres et arrête leurs modèles. Une partie sur laquelle travaille un [traducteur](../extensions/real-language-translator.md) affiche de la même façon *Translating the speech of the part...*, et deux traducteurs ne travaillent jamais en même temps sur une même partie : le second signale que la partie est en cours d'utilisation.

- Quand vous faites **Apply** sur une réécriture de la partie entière et que la partie a été changée après l'ouverture de la fenêtre (vous l'avez modifiée entre-temps), Marginalia vous demande d'abord confirmation : **Differences** compare alors la partie telle qu'elle est maintenant avec la réécriture, pour que vous voyiez ce que l'application remplacerait ; choisissez **Apply anyway** ou **Cancel**. Une réécriture qui [s'applique d'elle-même](annotations.md#annotating-every-new-part-automatically) ne le fait pas quand la partie a été changée : la fenêtre vous attend à la place.
- Quand la partie a été supprimée avant que vous fassiez **Apply** sur la réécriture ou que vous ajoutiez les annotations, la fenêtre le signale, n'écrit rien et se ferme.
<a id="the-panel-of-the-runs"></a>

### Le panneau des exécutions

Tout ce qui travaille en ce moment sur vos livres avec un modèle est listé en bas à gauche de chaque page : une génération, une
réécriture ou une annotation, une traduction par le traducteur [Real Language](../extensions/real-language-translator.md) ou
[Conlang](../extensions/conlang-translator.md), une réécriture des résumés, le Knowledge Tracker qui lit l'histoire, une conversion [Audiobook](../extensions/audiobook.md), une commande de
la barre de commandes qui prend un certain temps (*Draft instructions*, un résumé... : sa fenêtre se tient sur le côté et se replie comme les autres), un
[agent](../agents.md) au travail. Les
fenêtres dans lesquelles vous attendez une réponse sont listées elles aussi pendant que le modèle répond : **Impersonate**, l'assistant d'aide, une traduction
rapide, le concepteur Conlang, une discussion de Side Query (et le nommage de son onglet), de Beta Readers ou de l'assistant d'intrigue. Il liste vos
exécutions de **toutes vos pages ouvertes** (un autre onglet, le téléphone), et pas seulement celles lancées sur cette page. Si rien ne tourne, rien ne s'affiche.
La fenêtre des Knowledge et State Trackers est elle aussi une entrée du panneau : fermée pendant que le modèle travaille, elle s'y replie.

![Le panneau des exécutions ouvert : la réécriture qui y est repliée, avec la fin du texte du modèle, Open et Stop](../../images/runs-panel.png)

- **Fermé**, c'est une petite barre : la première exécution, le nombre des autres (*Translating the speech of the part... · 2 more*) et une barre animée
  pendant qu'un modèle travaille. Cliquez dessus pour ouvrir la liste ; elle s'ouvre d'elle-même quand vous y repliez une fenêtre.
- **Ouvert**, chaque exécution montre ce qu'elle fait, le livre, depuis combien de temps elle tourne, ce qu'elle attend et la fin de ce que le modèle écrit :
  - *Waiting for the model: 2 requests before this one* quand le modèle est occupé par d'autres requêtes (voir
    *Connections* dans [Fournisseurs d'inférence](../inference-providers.md)) ;
  - *The model is thinking...* ou *The model is writing...*, avec la fin de sa réflexion ou de sa réponse en dessous ;
  - *Waits for you* quand l'exécution attend une décision de votre part (une réécriture à appliquer, une proposition du Knowledge Tracker à examiner,
    la question du Prompt Inspector avant une génération, une commande de l'assistant d'intrigue à autoriser).
- **Pause** (sur [ce qui suit une partie générée](#what-follows-a-generated-part) et sur le **Write automatically** du planificateur) laisse
  l'étape en cours se terminer, puis retient l'exécution avant l'étape suivante : *Pauses after this step* pendant que l'étape travaille, puis
  *Paused, goes on at ...* (ou *Paused until you resume it*). **Resume** la laisse continuer.

  ![Une exécution de Write automatically en pause dans le panneau des exécutions, avec Resume et Stop](../../images/runs-panel-paused.png)
- **Stop** arrête l'exécution, où qu'elle ait été lancée. **Open**, ou un clic sur l'entrée, affiche de nouveau une fenêtre repliée (uniquement sur la
  page où elle a été ouverte) ou l'exécution elle-même ; le bouton devient **Review** quand l'exécution vous attend. Une exécution du Knowledge Tracker ouvre son
  livre sur cette page (si aucun autre livre n'y est ouvert ; sinon, on vous demande d'abord de fermer celui-là), passe à l'onglet Knowledge
  et affiche l'examen. Le **Stop** d'un agent le met en pause. **Close** ferme définitivement une fenêtre (et arrête son modèle).
- **Ce qui est terminé** reste dans la liste pendant deux heures, sous ce qui tourne, avec son résultat (*Completed*, *Failed*) et le temps que cela a pris : une
  traduction, des résumés, ce qui a suivi une partie, la session d'un agent, une importation, un travail qui s'est poursuivi après que vous avez quitté sa page. **Close**
  le retire de la liste. Une génération de l'histoire et les exécutions que vous avez arrêtées ne sont pas conservées.
- Sur un ordinateur, vous pouvez déplacer le panneau par sa poignée (⋮ à sa gauche) ; il reste là où vous le laissez dans ce navigateur. Dans la moitié inférieure de
  la page, il grandit vers le haut quand vous l'ouvrez, comme dans son coin, et il est toujours maintenu à l'intérieur de la page. Quand il se trouve là où est le bouton
  rond de l'[assistant d'aide](../administration/help-assistant.md) (sur un livre, les deux sont dans le coin inférieur gauche), le bouton s'écarte
  et revient quand la place est libre.

Quand une exécution que vous avez lancée se termine après la fermeture de sa page, une autre de vos pages ouvertes envoie sa [notification](../account.md#notifications)
(pour les exécutions qui en ont une, comme la réécriture des résumés).

**Ce qui est refusé pendant que quelque chose tourne.** La partie suivante n'est pas générée tant qu'une fenêtre de [réécriture](#redrafting-a-part) du livre est
ouverte (fermez-la, ou appliquez-la, d'abord) ou tant qu'une commande de la barre de commandes est sur le point de générer. Une partie n'est pas fusionnée avec la partie
précédente tant qu'une fenêtre ou une traduction travaille sur celle-ci, et la fonction rechercher et remplacer laisse de côté la partie qu'une génération est en train d'écrire (elle est
comptée comme ignorée). Un [agent](../agents.md) ne démarre pas sur un livre qui est ouvert dans une fenêtre ou sur lequel autre chose travaille. Quand
plusieurs exécutions attendent le même modèle, votre prochaine génération passe avant l'annotation, la traduction ou l'audio de la partie précédente.

<a id="redrafting-only-a-passage"></a>

### Réécrire seulement un passage

Pour réécrire quelques phrases sans toucher au reste de la partie, sélectionnez-les dans le texte de la partie et faites un **clic droit** (un
appui long sur un téléphone) : le menu contient **Redraft selection**. (Le menu ☰ de la partie ne le propose pas, car l'ouvrir peut
faire perdre la sélection dans certains navigateurs.) La fenêtre fonctionne comme ci-dessus, avec deux différences : elle affiche le **Selected text**, et la
réécriture n'est que le texte qui le remplace. Le modèle reçoit la partie entière avec la sélection marquée, ainsi que l'histoire et le lore
qui l'entourent, afin que le nouveau passage se raccorde aux phrases qui le précèdent et le suivent. **Differences** compare la sélection avec le
texte réécrit ; **Apply** met le texte réécrit à la place de la sélection et conserve le reste de la partie, y compris
l'espace ou le saut de ligne aux bords de la sélection. S'il y a des [annotations](annotations.md) ouvertes, la case à cocher ne propose que celles
dont le passage chevauche la sélection. Si la partie a été modifiée après que vous avez sélectionné le texte (dans une autre fenêtre), **Apply** refuse
et vous devez le sélectionner de nouveau. Pendant que la partie est en cours de modification, c'est la sélection dans l'éditeur qui est utilisée, et la modification est d'abord enregistrée.


<a id="what-follows-a-generated-part"></a>

### Ce qui suit une partie générée

Quand une partie que vous avez générée (depuis la page ou la barre de commandes) est terminée, le livre peut en faire davantage de lui-même, dans cet ordre :

1. **Annotate** : l'[annotation automatique](annotations.md#annotating-every-new-part-automatically) relit la partie.
2. **Mark phrases** : la [liste de surveillance des expressions](annotations.md#watching-for-phrases) annote les expressions qu'elle trouve (sans modèle).
3. **Redraft** : la partie est écrite de nouveau pour tenir compte des notes.
4. **Translate** : les traducteurs [Real language](../extensions/real-language-translator.md) et [Conlang](../extensions/conlang-translator.md) traduisent ses répliques.
5. **Knowledge** et **State** : le [Knowledge Tracker](../extensions/knowledge-tracker.md) et le [State Tracker](../extensions/state-tracker.md) la lisent, tous les deux en même temps.
6. **Audio** : [Audiobook](../extensions/audiobook.md) la convertit en audio.

Seules les étapes activées dans le livre sont exécutées. Elles tournent sur le serveur, vous pouvez donc fermer la page, et elles forment une seule entrée dans le
[panneau des exécutions](#the-panel-of-the-runs) : *After part 14: Annotate ✓ · Redraft … · Translate*, avec le texte du modèle et un seul
**Stop**. Ce qui modifie le texte passe en premier, de sorte que le tracker et l'audio reçoivent le texte final. Une étape qui vous attend (des notes ou une réécriture
à choisir) ouvre sa fenêtre, et l'entrée propose **Review** pour l'ouvrir sur une autre page.

- **Pause** sur l'entrée laisse l'étape en cours se terminer et retient la suivante, par exemple pour corriger ou ajouter des notes après
  l'annotation, avant que la réécriture ne démarre. L'entrée indique *Paused, goes on at ...* ; **Resume** la laisse continuer immédiatement. Au bout du
  nombre de minutes indiqué dans **Minutes a paused run waits** dans [vos paramètres](../account.md#general-settings) (15, sauf si vous le changez), elle reprend
  d'elle-même ; avec 0, elle attend que vous appuyiez sur **Resume**. **Stop** fonctionne pendant la pause, et celle-ci se maintient sur le serveur comme le reste :
  fermer la page n'y change rien.
- **Stop**, la fermeture d'une fenêtre qui vous attend ou l'échec d'une étape met fin à la suite à cet endroit : ce qui a été fait est conservé, le reste n'est pas exécuté, et un
  message indique ce qu'il reste à faire à la main (chaque étape a sa propre action sur la partie).
- Pendant que la **réécriture** tourne, la partie suivante ne peut pas être générée (on vous dirait quelle exécution l'empêche) ; pendant que les autres étapes tournent, elle peut l'être.
- La partie ne peut pas être supprimée tant que son texte n'est pas définitif ; la générer de nouveau met fin à ce qui suivait sa version précédente.
- Un [agent](../agents.md) effectue ces étapes avec ses propres commandes : rien ne suit une partie générée par un agent.
<a id="merging-a-part-into-the-previous-one"></a>

## Fusionner une partie avec la précédente

Quand un modèle s'est arrêté au milieu d'une phrase (limite de réponse, connexion coupée), on ne peut pas compter sur lui pour « continuer » le même texte. Écrivez plutôt la partie suivante (*continue from where the last part stopped*) et réunissez les deux avec **Merge into previous part** dans le menu de la seconde. Une fenêtre de vérification s'ouvre :

- **Join the texts with** : une ligne vide, un saut de ligne, une espace ou rien. Le choix est présélectionné d'après la fin du texte précédent : un nouveau paragraphe après un texte qui terminait une phrase, une espace après un texte coupé.
- Le **décor de la scène**, le **personnage point de vue**, les **personnages présents** et les **instructions** des deux tours, réunis dans des champs que vous pouvez modifier. Ce que les deux tours ont en commun au début n'est conservé qu'une fois (« Write the duel. Keep it short » et « Write the duel. Add rain » donnent le premier, puis « Add rain » à la ligne suivante).
- **Data** : ce que les deux parties conservent, valeur par valeur (par exemple les [variables](../templates/macros.md) de l'histoire et les données des extensions), en indiquant si la valeur est identique, différente ou présente sur une seule des parties. La partie fusionnée garde la valeur de la **partie la plus récente** (c'est là que l'histoire en est maintenant), sauf si vous choisissez pour elle la valeur de la partie précédente ou si vous écartez la valeur. Les valeurs identiques sont masquées tant que vous ne demandez pas à les voir.

![La vérification avant la fusion d'une partie avec la précédente](../../images/part-merge-dialog.png)

La partie précédente garde sa place, son résumé et les informations sur sa génération (prompt, modèle, durées) ; elle reçoit le texte réuni, ainsi que les raisonnements et les images réunis, et ses mots et ses tokens sont recomptés. La partie que vous avez fusionnée est supprimée (elle se trouve dans la [Trash](../trash.md)) et ce qui la suivait continue à partir de la partie précédente. Les résumés qui couvrent les deux parties deviennent obsolètes, comme après une modification. L'[historique](version-history.md#backups-copies-and-the-trash) de la partie fusionnée est supprimé, et la partie conservée a le texte réuni comme version **Merged**. La fusion est impossible s'il s'agit de la première partie du livre, ou si la partie qui la précède a d'autres suites (des swipes de la partie) : supprimez-les ou transformez-les d'abord en branche.

## Images

Une partie peut avoir des images : une carte, le portrait d'un personnage, une illustration. Choisissez **Images** dans le menu de la partie pour ouvrir la liste de ses images.

![La boîte de dialogue Images d'une partie](../../images/images-dialog.png)

- **Add image** (ou le glisser-déposer d'un fichier dessus) envoie une image PNG, JPEG, GIF ou WebP de 10 MB au maximum. Les images WebP sont converties en PNG lors de l'envoi, car les fichiers Word et PDF ne peuvent pas contenir de WebP.
- **Caption** est la légende affichée sous l'image. Elle peut rester vide.
- **Position in the part** est une grille 3x3. La colonne correspond au côté du texte (gauche, centre, droite), la ligne à l'emplacement dans celui-ci : en haut, l'image est avant le texte ; au milieu, au milieu de celui-ci ; en bas, après lui. Cliquez sur une case pour choisir.
- **Text flows around the image** permet au texte d'habiller l'image au lieu de se placer au-dessus et en dessous. À gauche ou à droite, le texte court à côté de l'image. Dans la colonne du milieu, le texte est des deux côtés : quelques blocs du texte (environ 400 caractères, au moins deux blocs) à la hauteur de cette ligne sont mis sur deux colonnes, la première moitié à gauche de l'image et le reste à droite, de sorte que le texte se lit de haut en bas dans la colonne de gauche et se poursuit dans celle de droite. Deux images au même emplacement sont placées l'une au-dessus de l'autre entre les colonnes. Quand le texte n'a pas la place pour deux colonnes (un seul paragraphe, ou des blocs déjà pris par la bande au-dessus), l'image forme un bloc à part, centré.
- **Width** est la largeur de l'image en pourcentage de la largeur du texte. **Automatic** conserve la taille de l'image (jamais plus large que le texte ; une image avec du texte des deux côtés fait 30 %). Une image à côté de laquelle court le texte fait au maximum 60 %, et une image avec du texte des deux côtés au maximum 40 %, afin que le texte garde un peu de place. La hauteur suit les proportions de l'image.
- Le bouton en forme de corbeille retire l'image de la partie.

![La position d'une image : au milieu, avec le texte qui l'habille](../../images/images-position.png)

**Preview as in the viewer** (un bouton de la boîte de dialogue, et la même entrée dans le menu de la partie quand celle-ci a des images) montre la partie telle que la [visionneuse](publishing.md) l'affiche, avec le style de texte du livre : les images là où vous les avez placées, et un commutateur pour un écran large ou étroit (téléphone). L'aperçu utilise le texte de l'éditeur tel qu'il est à cet instant, enregistré ou non.

![L'aperçu : le texte sur deux colonnes avec l'image entre elles](../../images/images-preview.png)

L'éditeur de l'histoire, lui, ne tient pas compte de la position : il affiche les images sous le texte de la partie, sous forme de liste. La position est utilisée par la visionneuse et par les [exports](export.md#images).

L'endroit du texte où se place une image ne dépend pas de numéros enregistrés avec elle : le texte est coupé entre ses blocs (les paragraphes, les listes, les citations et les blocs de code ne sont jamais coupés), si bien que les images restent à leur place quand vous modifiez le texte. Le milieu est la séparation entre blocs la plus proche du milieu du texte ; une image habillée par le texte et placée en bas est mise avant le dernier bloc, pour qu'au moins ce bloc coure à côté d'elle. Les images au même emplacement restent dans l'ordre de la liste ; celles qui se suivent au même emplacement (et ne sont pas habillées par le texte) s'alignent côte à côte quand la place le permet. Les fichiers PDF et Word le font pour les images qui ont une largeur définie.

Les images **ne font pas partie du texte**. Le modèle ne les voit jamais, elles ne sont pas dans le prompt, elles ne comptent pas comme des tokens et elles ne modifient pas les [résumés](summaries.md). Ce ne sont pas non plus des images Markdown : un lien `![](...)` écrit dans le texte n'est pas une image de la partie, utilisez plutôt **Images**.

Bon à savoir :

- **Regenerate** conserve les images de la partie, même quand la génération échoue. **Swipe** écrit une nouvelle partie (une nouvelle version à côté de l'ancienne), qui commence sans images. **Branch Story** copie les images dans la nouvelle partie.
- Les images appartiennent à votre compte. Dans la [visionneuse](publishing.md), les lecteurs d'un livre publié les voient aussi, sauf si vous décochez **Show the images to readers** dans l'onglet *About* du livre.
- Une [sauvegarde](backups.md) retient quelles images possède une partie, mais pas les fichiers des images. La restauration d'une sauvegarde dans un autre compte ou une autre installation donne des parties sans leurs images.
- Retirer une image d'une partie ne fait que la détacher de celle-ci. Le fichier reste et figure toujours dans [Resources](../resources.md), où vous pouvez le télécharger, le remplacer ou le supprimer. Le supprimer à cet endroit le retire de toutes les parties qui l'utilisent. Le fichier lui-même reste dans le dossier de données.

<a id="summaries"></a>

## Résumés

Le bouton **Summaries** de la barre du bas (à gauche du menu des réglages ⚙) ouvre la vue d'ensemble des résumés de la branche, où vous pouvez les modifier, les supprimer et les fusionner en méta-résumés. L'infobulle du bouton indique combien de tokens les résumés utilisés occupent dans le prompt. Voir [Résumés](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## La place que l'histoire occupe dans le contexte

Le menu des réglages (⚙) propose **Branch Tokens**. Il montre, avant même que vous ne génériez quoi que ce soit, la place que l'histoire de la branche active occupe dans le prompt : une barre pour l'histoire **sans résumés** (toutes les parties) et **avec résumés** (les résumés et les parties postérieures au plus récent), ainsi qu'un tableau avec les parties, les tokens et la part du **budget du prompt** (le contexte du modèle du livre moins la place réservée à la réponse). Seuls comptent les résumés qui décrivent encore l'histoire ; ceux qui ne correspondent plus sont signalés, et ils sont écartés lorsqu'une partie est générée. Le lore, le modèle système et les instructions du tour prennent de la place sur le même budget. Sans un modèle ayant une taille de contexte, le tableau n'affiche pas de parts.

![Branch Tokens](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Quelles entrées du lorebook ont été utilisées

**Lore Usage**, dans le menu des paramètres (⚙, **Analysis**), indique quelles entrées du lorebook du livre les générations ont utilisées et lesquelles ne l'ont jamais été,
ce qui permet d'élaguer un lorebook d'après ce qu'il fait réellement, et non au jugé. Chaque génération enregistre les entrées intégrées à son prompt
(et les tokens de chacune) ; la fenêtre en fait le total sur les parties :

- **Parts** choisit ce qui est compté : l'**Active branch**, ou **All branches**, c'est-à-dire toutes les branches et tous les swipes du livre.
- **From part** et **To part** limitent l'intervalle, avec la même numérotation que dans le plan (la première partie d'une branche est la 1 ; avec toutes les branches, le numéro indique la
  profondeur de la partie dans l'arbre) ; laissez-les vides pour aller du début à la fin.
- **Show** ne garde que les entrées **Never used**, **Sometimes used** ou **Always used** dans les parties comptées.

![La fenêtre Lore Usage](../../images/lore-usage.png)

Le tableau comporte une ligne pour chaque entrée des lorebooks du livre, les plus utilisées en premier : son lorebook, si elle n'a jamais, parfois ou toujours été
utilisée, dans combien de parties (parmi celles qui ont un enregistrement, avec le pourcentage), les tokens qu'elle a coûtés au total et par utilisation, ainsi que la première et la
dernière partie qui l'ont utilisée. Cliquez sur un en-tête pour trier. Une entrée utilisée auparavant mais qui ne figure plus dans les lorebooks du livre (supprimée, déplacée, ou
dont le lorebook est désactivé ou n'est plus rattaché au livre) reste dans la liste avec la mention *not in the lorebook now* ; une entrée supprimée n'a pas de nom.

Seules les parties qui ont un enregistrement sont comptées : une partie tapée à la main, écrite avant que Marginalia ne conserve cet enregistrement, ou écrite quand le livre n'avait pas de
lorebook n'en a pas, et la fenêtre indique combien sont dans ce cas. Les entrées *Always used* pourraient être des entrées constantes, les entrées *never used* sont candidates à la suppression ou
à un meilleur filtre ; [**Preview activation**](../lorebooks/entries.md#preview-activation), dans l'éditeur de lorebook, montre pourquoi une entrée ne se déclenche pas actuellement.

<a id="text-styles"></a>

## Styles de texte

Le menu des paramètres (⚙), dans la barre du bas, propose **Appearance → Change Styles For Text**, un menu avec une entrée par style, triées par nom.
Pour savoir comment créer un style, consultez le [guide des styles](styling-guide.md).
Un style détermine l'apparence du texte des parties : police, taille, couleurs, alignement, titres... L'application fournit deux
styles non modifiables : **Normal** (l'apparence de l'application) et **Book** (un style de lecture proche d'un livre, celui
qu'utilise la [visionneuse](publishing.md)), et vous pouvez créer les vôtres dans [Settings → Styles](../account.md#styles).

- La première entrée, **Default (...)**, suit votre *style par défaut* (celui marqué dans *Settings → Styles*, ou Normal si vous
  n'en avez choisi aucun). Un nouveau livre n'a pas de style propre et affiche celui-là.
- Choisir une autre entrée enregistre le style **dans le livre** : il remplace alors le style par défaut pour ce livre uniquement ; l'entrée cochée est
  celle que le livre utilise actuellement. **Default** annule ce choix.
- Si vous supprimez un style, les livres qui l'utilisaient reviennent à votre style par défaut.

![Appearance, Change Styles For Text : les styles au choix](../../images/story-style-menu.png)

Dans le style **Book**, les paragraphes sont justifiés et les mots longs sont coupés automatiquement, à l'aide du dictionnaire de la
**Language** du livre (définie dans l'[onglet About](managing-books.md#the-about-tab)). La césure est effectuée par le navigateur ;
pour quelques langues rares, il n'a pas de dictionnaire et le texte n'est simplement pas coupé.

Les livres pour lesquels l'ancien interrupteur *Change Styles For Text* était activé continuent d'afficher le style Book jusqu'à ce que vous choisissiez une autre entrée.

<a id="highlighting-generated-text"></a>

## Surligner le texte généré

Le menu des paramètres (⚙) contient aussi l'option à cocher **Highlight Generated Text**. Tant qu'elle est activée, les mots écrits par un modèle sont
surlignés dans toutes les parties, de sorte que ce que vous avez ajouté ou réécrit ressort. Marginalia suit le texte à travers les
[versions de la partie](version-history.md) : chaque version est superposée à la précédente, et les mots qu'elles ont en commun restent attribués
à leur auteur ; ainsi, une phrase que vous avez tapée dans un texte généré reste la vôtre, quel que soit le nombre de fois où le modèle réécrit le reste. Une partie
que vous n'avez jamais modifiée est surlignée en entier ; dans une partie que vous avez écrite vous-même, rien n'est surligné. Ce qu'un agent a écrit compte comme
écrit par le modèle. Ce réglage n'est pas enregistré : il est de nouveau désactivé à la réouverture de la page.

Une partie dont l'[historique est désactivé](version-history.md) n'a pas de versions à suivre : elle est comparée au texte que le modèle a généré
en premier. Le surlignage fonctionne aussi sur le [téléphone](../phone.md).

Le même décompte donne la proportion : l'onglet **Info** du livre propose **Authorship of the branch** avec un bouton **Calculate**, qui indique
quel pourcentage des mots de la branche active vous avez écrit et quel pourcentage un modèle a généré, et
[l'export](export.md) peut terminer le fichier par une mention de cette répartition.

![Texte généré surligné et menu des paramètres](../../images/highlight-generated.png)

<a id="commands"></a>

## Commandes

À côté du menu situé sous l'histoire se trouve une **ligne de commande** : tapez `/` pour voir les commandes, choisissez-en une et appuyez sur **Enter**
(ou sur le bouton de lecture) pour l'exécuter. Ce que renvoie une commande s'affiche dans une petite fenêtre au-dessus de la ligne. Consultez
[Commandes](../commands/index.md) pour savoir comment écrire les arguments, ce qu'affiche l'aide et comment arrêter une commande qui prend du
temps. Pour l'instant, la ligne de commande n'existe que dans l'onglet de l'histoire de la présentation pour ordinateur.
<a id="search-and-replace"></a>

## Rechercher et remplacer

Le menu des paramètres (⚙) propose aussi **Clear history of the book** et **Empty trash of the history**, voir [Historique des versions](version-history.md#deleting-versions).

Le menu des paramètres (⚙) propose également **Search and replace**, qui modifie d'un seul coup un mot, un nom ou une expression dans toute l'histoire. La fenêtre comporte un champ **Search for** et un champ **Replace with**, ainsi que les options suivantes :

![Le menu des paramètres avec Search and replace](../../images/story-settings-menu.png)

![La fenêtre Search and replace avec une recherche saisie](../../images/search-replace-dialog.png)

| Option | Par défaut | Signification |
|---|---|---|
| **Search by regex** | désactivée | Le texte recherché est une [expression régulière](../regular-expressions.md) et le texte de remplacement peut utiliser ses groupes (`$1`). Sinon, le texte est recherché tel qu'il est saisi. |
| **Case sensitive** | activée | Un texte n'est trouvé que dans la casse où vous l'avez saisi (*John* ne trouve pas *john*). Désactivée : la casse n'a pas d'importance. Verrouillée tant que **Search by regex** est activée. |
| **Search in summaries** | activée | Les [résumés](summaries.md) sont eux aussi parcourus et modifiés. |
| **Search in all branches** | désactivée | Toutes les [branches](branches-and-story-tree.md) sont parcourues, sinon seulement la branche active. |
| **Revalidate all summaries** | activée | Après le remplacement, tous les [résumés](summaries.md) du livre sont de nouveau valides, voir ci-dessous. |

Avec une expression régulière, la casse est toujours prise telle qu'elle est saisie ; commencez l'expression par `(?i)` pour l'ignorer. Appuyez sur **Search** (le bouton à droite des champs ; sur téléphone, en dessous). La barre de progression indique l'avancement, et le bouton **Stop** à côté permet d'interrompre la recherche. Une recherche ne modifie rien.

Le tableau énumère chaque partie de l'histoire et chaque résumé contenant une correspondance, avec son type et son identifiant. Ouvrez une ligne pour voir les correspondances qu'elle contient : le texte autour de la correspondance tel qu'il est et tel qu'il sera après le remplacement. Une correspondance ou un remplacement trop long pour être affiché est noté *[searched text]* ou *[replace text]*.

![Les correspondances d'une recherche, la première partie ouverte](../../images/search-replace-found.png)

Appuyer sur **Enter** dans le champ **Search for** ou **Replace with** revient à appuyer sur **Search**.

Une fois la recherche terminée, les champs et les options sont verrouillés et le bouton **Replace** est activé. **Search again** oublie ce qui a été trouvé et déverrouille la fenêtre, pour que vous puissiez modifier la recherche. **Replace** modifie l'histoire : la fenêtre est entièrement figée (même **Stop** ne fonctionne pas) jusqu'à la fin de l'opération, puis elle est de nouveau vide. Les parties où un remplacement a eu lieu sont marquées comme modifiées, comme si vous les aviez modifiées vous-même.

Un remplacement dans le texte que décrit un [résumé](summaries.md#when-summaries-become-outdated) rendrait ce résumé obsolète. Lorsque **Revalidate all summaries** est activée, Marginalia recalcule la valeur de contrôle de tous les résumés du livre (y compris ceux de toutes les branches, ceux que le remplacement n'a pas touchés et ceux qui étaient déjà obsolètes), de sorte qu'ils sont tous valides ensuite. Un résumé obsolète redevient donc valide sans que son texte ait été examiné : utilisez cette option quand vous savez que les résumés disent toujours ce qu'il faut.

Lorsque l'option est désactivée, seuls les résumés couverts par la recherche sont mis à jour. Ceux qu'elle ne couvre pas (les résumés des branches non parcourues, qui partagent leurs premières parties avec la branche active ; ou tous les résumés quand ils ne sont pas inclus dans la recherche) deviennent obsolètes. S'il existe de tels résumés, Marginalia vous indique combien et vous demande si vous voulez continuer. Un résumé qui était déjà obsolète le reste.

![L'avertissement concernant les résumés qui deviendraient obsolètes](../../images/search-replace-warning.png)

Dans la [présentation pour téléphone](../phone.md), la même fenêtre place les champs et les boutons les uns sous les autres, et le tableau n'a qu'une colonne, qui affiche le type et l'identifiant puis, en dessous, la correspondance et le remplacement.

La [vue d'ensemble des résumés](summaries.md#search-and-replace-in-the-summaries) propose la même fenêtre, pour les résumés uniquement.

La même opération de recherche et remplacement peut être lancée depuis la [ligne de commande](../commands/index.md#commands-that-come-with-marginalia) avec `/search-replace-parts` ; une confirmation est demandée avant le remplacement.

<a id="importing-into-the-book"></a>

## Importer dans le livre

Le menu des paramètres (⚙) propose **Import** (sous **Import & export**). C'est la fenêtre de l'onglet Books qui crée un nouveau livre à partir d'un fichier (voir [Gérer les livres](managing-books.md#creating-a-book)), appliquée au livre dans lequel vous vous trouvez : les parties sont alors **ajoutées à l'histoire**. La **Source** peut être une archive zip de fichiers `.md`, un document (Word, LibreOffice, RTF, Markdown, texte brut, EPUB), le zip d'un coffre Obsidian ou le zip d'un projet Scrivener ; chacune présente le même texte et les mêmes options que là-bas (le nombre de mots par partie et le niveau de titre des chapitres), et une ligne indique ce que l'importation va produire. Les conversations de SillyTavern et de LM Studio ne sont pas proposées : elles forment un arbre de branches, qui n'a pas sa place au milieu d'une histoire.

**Put the parts** indique où les placer :

- **At the end of the story** : après la dernière partie de la branche active (comme première partie d'un livre vide).
- **Before a part** ou **After a part** : choisissez la partie dans la liste (les numéros sont les positions dans la branche active, accompagnés du début du texte). Les parties sont insérées entre deux parties : tout ce qui suivait cet endroit, avec toutes ses branches, suit les nouvelles parties, et aucune partie n'est modifiée ni recréée. La fin de l'histoire reste où elle était (l'histoire est simplement plus longue d'autant de parties). Les résumés qui couvrent cet endroit sont obsolètes, puisqu'ils décrivent l'histoire sans les nouvelles parties : la fenêtre des [résumés](summaries.md) les signale et les génère à nouveau.

![La fenêtre d'importation d'un livre](../images/book-import-into.png)

Les parties d'une archive sont les fichiers dans l'ordre de leurs noms, les nombres contenus dans les noms étant comparés en tant que nombres (`2.md` avant `10.md`), y compris dans les dossiers de l'archive. Les dossiers, les fichiers cachés (`.name`), le dossier `__MACOSX` et les fichiers qui ne sont pas des `.md` sont ignorés. Le contenu du fichier devient tel quel le texte de la partie : il n'est ni envoyé au modèle ni modifié ; toutes les parties sont considérées comme écrites par vous.

L'importation affiche une barre de progression avec le nombre de parties traitées. **Stop** y met fin après la partie en cours d'enregistrement : les parties déjà ajoutées restent dans l'histoire (l'importation n'est pas annulée), et un message indique combien ont été importées.

<a id="after-an-import"></a>

### Après une importation

Une fois les parties dans le livre, une fenêtre **Import finished** propose les deux choses qui facilitent la poursuite d'une longue histoire (un livre qui vient d'être importé comme nouveau livre est d'abord ouvert, et la fenêtre s'affiche devant lui). Les deux se trouvent aussi dans le menu des paramètres (⚙, **Analysis**), pour que vous puissiez les lancer plus tard ou les relancer :

- **Create summaries...** rédige les résumés de ce qui a été importé, voir [Créer des résumés](summaries.md#create-summaries). Commencez par là : un agent verrouille le livre pendant qu'il travaille.
- **Take lore notes with an agent...** lance un [agent](../agents.md) qui lit l'histoire et consigne les personnages, les lieux, les objets et les termes qu'il trouve sous forme d'entrées dans le lorebook du livre, voir [Notes de lore](../agents.md#lore-notes-of-an-imported-book).

**Not now** ferme la fenêtre sans faire ni l'un ni l'autre.

![La fenêtre affichée après une importation](../../images/import-finished.png)

La même importation dans un lorebook est décrite dans [Importation et exportation](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Exporter l'histoire

Le menu des paramètres (⚙) propose aussi **Export story**, qui enregistre la branche active sous forme de fichier texte, Markdown, HTML, Word, PDF ou EPUB. Voir [Exporter un livre](export.md).

<a id="what-the-model-gets"></a>

## Ce que reçoit le modèle

Pour chaque nouvelle partie, Marginalia envoie :

1. Le **master template** comme message système : rôle, entrées du [lorebook](../lorebooks/index.md), point de vue, temps de narration, style et [résumés](summaries.md). Le prompt de jailbreak du [fournisseur d'inférence](../inference-providers.md#general-settings), s'il est activé, vient en premier.
2. Les parties précédentes de la branche active, présentées comme les réponses antérieures du modèle lui-même - autant que la [limite de contexte](../protocols.md#limits) le permet, les plus récentes d'abord. Les parties plus anciennes qui ne tiennent pas sont laissées de côté (sauf si un [résumé](summaries.md) les couvre).
3. Le **user prompt**, avec les instructions pour la nouvelle partie.

*Show Prompt*, sur n'importe quelle partie, montre exactement ce qui a été envoyé. Voir [Prompts du livre](prompts.md) pour les modèles de prompt.
