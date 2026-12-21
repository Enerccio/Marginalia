---
label: Éditeur d'histoire
order: 90
---

# Éditeur d'histoire

L'onglet **Story** d'un livre est l'endroit où vous écrivez. Il affiche les parties de la [branche active](branches-and-story-tree.md)
du début à la fin.

![L'éditeur d'histoire](../../images/hero-story-editor.png)

Cette page décrit la disposition sur ordinateur. Sur téléphone, l'histoire tient en une seule colonne et le plan se trouve dans un tiroir, voir
[Utiliser Marginalia sur téléphone](../phone.md#the-story).

| Zone | |
|---|---|
| **Plan** (à gauche) | Une entrée par partie, `#1`, `#2`... avec l'ID de la partie dans la base de données. Cliquez sur une entrée pour faire défiler jusqu'à la partie (les parties qui la précèdent sont d'abord chargées si elle n'est pas encore chargée). L'en-tête indique combien de parties compte la branche. Une partie qui a un [résumé](summaries.md) porte une petite icône de document après son entrée. L'extension [Chapter Marker](../extensions/chapter-marker.md) affiche ici les titres des chapitres. |
| **Lorebook** (à gauche, à côté du Plan) | Un aperçu du lore du livre, avec un champ de recherche et une modification rapide du texte d'une entrée, voir [L'onglet Lorebook](#the-lorebook-tab). |
| **Annotations** (à gauche, à côté du Plan) | Les [notes](annotations.md) sur des passages de l'histoire, pour l'ensemble du livre. |
| **Planificateur** (à gauche, à côté du Plan) | Les scènes que vous prévoyez d'écrire, une liste que vous remplissez à la main, voir [L'onglet Planificateur](#the-planner-tab). |
| **Histoire** (au centre) | Le texte de chaque partie, avec son menu (☰) et ses métadonnées à droite, et en dessous la barre du bas. |
| **Barre du bas** | Le bouton **Résumés** (icône de liste) et le menu des réglages (⚙) à gauche, la ligne de commande, et le bouton **+** à droite. |

Voici l'aspect d'un nouveau livre. Tous ces éléments sont des onglets que vous pouvez organiser à votre guise, l'histoire comprise, voir
[Organiser les onglets](#arranging-the-tabs). Le séparateur entre la barre latérale et l'histoire peut être déplacé à la souris, et Marginalia
se souvient de l'endroit où vous l'avez laissé (enregistré avec le livre) et le retrouve quand vous rouvrez le livre.

L'histoire s'ouvre toujours en bas, sur la partie la plus récente. Un long livre n'est pas affiché d'un seul coup : seules les dernières parties sont
chargées, et les précédentes sont ajoutées au-dessus à mesure que vous remontez, sans déplacer la partie que vous lisez. Les parties à l'autre
extrémité sont à nouveau retirées, de sorte que le nombre de parties chargées ne dépasse pas le réglage **Parties chargées à la fois dans l'histoire** de votre
[compte](../account.md) (s'il est vide, toutes les parties sont chargées). Si vous faites défiler plus vite que les parties n'arrivent, une mention *Loading
earlier parts* (ou *later parts*) au bord indique qu'il y en a encore. Cliquer sur une partie dans le plan, ou en trouver une
avec la recherche, charge les parties qui l'entourent, et commencer une nouvelle partie vous ramène à la fin de l'histoire.

<a id="searching-the-story"></a>

### Rechercher dans l'histoire

Au-dessus du plan se trouve un champ de recherche pour le texte de la **branche où vous êtes** (la recherche de l'arbre de l'histoire
parcourt toutes les branches). Comme un long livre n'est pas chargé en une fois, la recherche du navigateur (Ctrl+F) ne peut pas trouver
le texte des parties non chargées ; celle-ci le peut.

- Tapez ce que vous cherchez ; la recherche démarre quand vous cessez de taper. Si vous saisissez plusieurs mots, ils doivent tous se trouver dans la même partie, une expression
  se met entre guillemets doubles (`"old key"`) et `*` remplace n'importe quels caractères (`light*house`). La casse n'a pas d'importance.
- Chaque endroit où figure un mot est une occurrence, et elles sont numérotées sur toute la branche. Sous le champ s'affichent
  *Match 3 of 27, in part #5* et une barre indiquant où vous en êtes. L'histoire défile jusqu'à l'occurrence et charge les parties qui l'entourent
  si elles ne sont pas chargées.
- Les boutons **haut** et **bas** passent à l'occurrence précédente et à la suivante (après la dernière, on revient à la première).
  **Enter** dans le champ fait la même chose que le bouton bas, **Shift+Enter** la même chose que le bouton haut.
- Toutes les occurrences des parties chargées sont surlignées dans le texte, celle où vous êtes dans une couleur plus marquée. Videz le
  champ pour retirer le surlignage.

Sur téléphone, la recherche se trouve dans le tiroir du plan ; le tiroir se ferme quand il montre une occurrence, rouvrez-le pour passer à la suivante.

<a id="the-lorebook-tab"></a>

### L'onglet Lorebook

L'onglet **Lorebook** de la barre latérale affiche le lore du lorebook du livre sans quitter l'histoire, ce qui vous évite de
changer d'onglet pour vérifier ce que dit une entrée, ou pour y corriger un mot. Il est relu chaque fois que vous revenez à l'onglet *Story*, de sorte que
les modifications faites dans l'onglet *Lorebook* du livre apparaissent aussitôt.

- Le **champ de recherche** en haut n'affiche que les entrées dont le nom, le contenu, la note ou le filtre contiennent le texte (la casse n'a pas d'importance).
- Le **crayon** d'une entrée ouvre une petite fenêtre avec son nom, son état d'utilisation, le filtre et la façon dont elle est recherchée, sa classification
  du contenu, le contenu (avec ses [sections](../lorebooks/entries.md#sections), une à la fois) et la note ; **Enregistrer** les écrit (les étiquettes, l'ordre et les réglages d'activation se modifient dans l'onglet *Lorebook* du livre). Rien
  ne peut être modifié pendant qu'un agent travaille sur le lorebook.
- Le **bouton d'agrandissement** (⤢) ouvre l'[éditeur de lorebook en plein écran](../lorebooks/lorebooks.md#editing-in-full-screen) (sur ordinateur uniquement) : celui
  à côté du champ de recherche sur le lorebook, celui d'une entrée sur cette entrée, celui d'un sous-lorebook (avec *Inclure les sous-lorebooks*) sur
  ce lorebook. L'onglet est rechargé quand vous fermez l'éditeur.

- Chaque entrée est une ligne avec son nom et le crayon ; la flèche l'ouvre pour afficher son **contenu** (rendu en Markdown) et le **texte qui l'active** (le
  *Texte/motif de filtrage*, avec une note lorsqu'il s'agit d'une expression régulière). Une entrée avec des
  [sections](../lorebooks/entries.md#sections) montre chacune sous son nom et sa classification du contenu, et une entrée classifiée affiche sa
  **Classification du contenu**.
- **Inclure les sous-lorebooks** affiche le lorebook et chacun de ses sous-lorebooks (et les leurs, quelle que soit la profondeur) sous forme de lignes distinctes, avec leurs entrées
  en dessous ; cliquez sur la flèche d'un lorebook pour masquer ses entrées. Sans cette option, seules les entrées du lorebook du livre sont listées.
- Les entrées et les lorebooks désactivés (ils ne sont pas utilisés pour l'histoire) apparaissent estompés.
- Un livre sans lorebook affiche une note à la place.

![L'onglet Lorebook avec deux entrées ouvertes](../../images/story-lorebook-tab.png)

![Une entrée avec deux sections dans l'onglet Lorebook : Unnamed et Diary, classée Mature](../../images/lorebook-tab-sections.png)

Comme tous les onglets de l'éditeur, il peut être déplacé dans un panneau à part, voir plus bas.
<a id="the-planner-tab"></a>

### L'onglet Planificateur

L'onglet **Planificateur** est une liste des scènes que vous voulez voir traverser par l'histoire, dans l'ordre souhaité. Chaque scène correspond aux détails d'un tour qui
l'écrit : un **titre** pour la liste, le **cadre de la scène**, le **personnage du point de vue**, les **personnages présents** et les **instructions**, soit les mêmes quatre
champs que le formulaire de nouveau tour.

![L'onglet Planificateur avec quatre scènes, la première étant écrite](../../images/planner-tab.png)

- **Ajouter une scène** ouvre un formulaire pour une nouvelle scène ; elle est placée à la fin de la liste. Le crayon modifie une scène, les flèches la montent ou la descendent, la corbeille la supprime.
- Le **+** sur la ligne d'une scène **insère une nouvelle scène** juste en dessous, entre cette scène et la suivante.
- Le bouton de fusion d'une scène **la fusionne avec la suivante** : un formulaire s'ouvre avec les détails des deux scènes déjà réunis (les deux titres, les cadres de scène
  et les instructions les uns sous les autres, les personnages présents des deux, le personnage du point de vue de la première ; quand la seconde scène en a un autre, le formulaire
  l'indique). Modifiez ce qui ne convient pas et appuyez sur **Fusionner** (ou sur <kbd>Ctrl/Cmd+Enter</kbd>) : les deux scènes n'en font plus qu'une, à la place de la première. Elle n'est
  marquée comme faite que si les deux l'étaient.
- **Importer depuis la branche** ajoute une scène pour chaque partie de la branche sur laquelle se trouve le livre (de la première partie à la plus récente) qui possède des détails de tour : son
  cadre de scène, son personnage du point de vue, ses personnages présents et ses instructions, avec la première ligne des instructions comme titre. Les parties sans détails de tour
  sont ignorées, et les scènes viennent après celles que vous avez déjà, non faites. Utilisez-le pour préparer la réécriture d'une histoire que vous avez écrite : importez, fusionnez les tours
  qui vont ensemble, insérez ce qui manque, puis écrivez les scènes sur une nouvelle branche ou dans une copie du livre.
- La case devant une scène indique qu'elle est **faite** (écrite) : le titre est barré et la scène est atténuée. Rien ne la coche à votre place ; cochez-la
  quand vous avez écrit la scène. La ligne au-dessus de la liste indique combien de scènes sont faites.
- **Cliquez sur une scène** pour placer ses détails dans le **formulaire de nouveau tour** (le formulaire s'ouvre, avec le cadre de la scène, le point de vue, les personnages présents et les instructions de la
  scène ; ce qui s'y trouvait est remplacé) et appuyez sur **Générer** quand vous en êtes satisfait. Sur téléphone, le tiroir se ferme d'abord.
- **Écrire automatiquement** écrit les scènes suivantes qui ne sont pas faites, l'une après l'autre, dans leur ordre, sans que vous ayez rien à
  cliquer. Choisissez combien (toutes par défaut). Chaque scène passe par le cycle complet d'une partie que vous générez : la partie est
  générée à partir des détails de la scène, puis [ce qui suit une partie générée](#what-follows-a-generated-part) s'exécute (l'annotation et
  la réécriture automatiques, les traducteurs, les suivis, l'audio, selon la configuration du livre), la scène est cochée comme faite, et la suivante
  commence.
  - **Résumer pendant l'écriture** (activé par défaut) évite que le prompt perde les scènes plus anciennes : après une scène, lorsque les parties
    sans [résumé](summaries.md) dépassent **Summarize when the text without a summary is over**, elles sont
    résumées, mais au moins **Keep the newest text without a summary** reste tel quel. Les résumés se terminent toujours à la fin d'une
    partie. Fusionner d'anciens résumés en [méta-résumés](summaries.md#meta-summaries) reste à votre charge.
  - **Pause** sur son entrée dans le [panneau des exécutions](#the-panel-of-the-runs) laisse se terminer le travail en cours (la scène, ou l'étape
    qui suit sa partie), puis attend avant l'étape ou la scène suivante ; **Reprendre** poursuit. Cela retient aussi ce qui suit la partie de la scène : mettez en pause
    pendant qu'une scène s'écrit pour la relire avant son annotation, ou pendant l'annotation pour corriger les notes avant la réécriture.
    Un **Reprendre** sur l'une ou l'autre entrée fait continuer les deux.
  - Elle ne démarre pas tant qu'une étape suivant une partie attendrait votre réponse : l'annotation automatique qui demande avant d'ajouter ses notes,
    ou une réécriture qui demande avant d'être appliquée. Laissez d'abord le livre les accepter sans demander (ou désactivez-les) ; le message nomme
    les étapes.
  - L'exécution forme une seule entrée du [panneau des exécutions](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, et son bouton **Arrêter** l'arrête
    là où elle en est : les scènes écrites jusque-là restent cochées, la scène en cours n'est pas cochée (sa partie reste dans l'histoire). Fermer
    la page l'arrête aussi, tout comme une étape qui échoue ; un message indique combien de scènes ont été écrites.

  ![Écrire automatiquement : combien de scènes, et les résumés en chemin](../../images/planner-write-automatically.png)
- Les scènes sont enregistrées avec le livre, elles figurent donc dans ses sauvegardes et ses copies. Un modèle peut aussi ajouter des scènes : l'[assistant d'intrigue](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  de l'extension Arc Outline et un [agent](../agents.md) peuvent lire et modifier le planificateur avec des [commandes](../commands/index.md#the-planner) ; la liste
  montre aussitôt ce qu'ils ont ajouté.

![Le formulaire d'une nouvelle scène](../../images/planner-scene-dialog.png)

![Un clic sur une scène remplit le formulaire de nouveau tour avec ses détails](../../images/planner-new-turn.png)

Comme chaque onglet de l'éditeur, il peut être glissé hors de sa place pour former un panneau à part, voir ci-dessous.

<a id="arranging-the-tabs"></a>

### Organiser les onglets

L'éditeur est un ensemble d'onglets : l'**Histoire** elle-même (les parties et la barre du bas sous elles), le **Plan**, le **Lorebook** et les
onglets qu'ajoutent les [extensions](../extensions/index.md) (Characters, Arcs, Side Query...). Faites glisser un onglet par son en-tête pour les réorganiser
(sur ordinateur uniquement ; le téléphone garde une seule colonne avec le plan dans un tiroir). Un nouveau livre a le Plan et le Lorebook dans un panneau
à gauche et l'Histoire dans une colonne à part à droite ; vous pouvez placer l'histoire où vous voulez, par exemple au milieu avec le
plan d'un côté et le lore de l'autre, ou au-dessus du plan :

- Déposez-le sur l'une des bandes en pointillés qui apparaissent au-dessus, entre et sous les panneaux d'une colonne pour le **détacher** dans un
  panneau à part dans cette colonne ; les panneaux d'une colonne sont empilés les uns sous les autres.
- Déposez-le sur l'une des bandes hautes à gauche, à droite ou entre les colonnes pour le **détacher sur le côté** : il obtient une
  colonne à lui, à côté des autres. Élargissez l'éditeur avec les séparateurs pour faire de la place à d'autres colonnes.

Les panneaux et les colonnes sont séparés par des séparateurs : faites-les glisser pour donner à chaque panneau la place dont vous avez besoin. Les tailles sont enregistrées
avec la disposition.

![La barre latérale avec Characters dans une colonne à part et Side Query en dessous](../../images/story-editor-tabs.png)

- Déposez-le sur l'en-tête d'onglet ou sur le corps d'un autre panneau pour **rejoindre** ce panneau (le déposer sur un onglet le place avant cet
  onglet, le déposer sur le corps le place en dernier). Un panneau qui perd son dernier onglet disparaît, tout comme une colonne sans panneaux.

La disposition et les tailles sont enregistrées avec le livre : elles sont donc identiques à la prochaine ouverture et dans tous les navigateurs, tout comme l'onglet affiché par chaque
panneau. Un onglet d'extension qui n'est pas chargée garde sa place pour le jour où
l'extension revient.

L'histoire est toujours quelque part : son onglet ne peut pas être fermé, et un onglet qui vit dans un panneau avec d'autres onglets est masqué
tant qu'un autre est sélectionné. Tout ce qui affiche une partie ramène l'histoire : cliquer sur une entrée du plan, un résultat de la
recherche, choisir une branche dans l'[arbre de l'histoire](branches-and-story-tree.md) et lancer une génération sélectionnent d'abord l'onglet **Histoire**.
Pendant qu'une génération prépare son prompt (en général quelques secondes), les autres onglets sont désactivés ; dès que le modèle écrit, ils sont
de nouveau utilisables, voir [ci-dessous](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Réduire des onglets

Chaque onglet, sauf celui de l'histoire, a un petit bouton **⌄** (chevron) à côté de son nom. Il **réduit** l'onglet : l'onglet quitte son panneau (un panneau
dont tous les onglets sont réduits disparaît pour le moment) et une icône ronde le représente, un cercle coloré avec un dessin (une liste pour
le plan, un livre pour le lorebook, une bulle pour les annotations, une loupe pour Side Query, etc. ; un onglet d'extension
sans dessin reçoit une ou deux lettres), apparaît dans une barre au
bord de l'éditeur. Survolez l'icône pour voir de quel onglet il s'agit. Rien n'est fermé, l'onglet garde ce qu'il affichait. Cliquez sur
l'icône et l'onglet revient dans le panneau, à sa place parmi les onglets, et s'affiche.

La barre est présente tant qu'un onglet est réduit. Le bouton tout en haut (les flèches circulaires) envoie la barre sur le côté suivant de
l'éditeur, dans le sens des aiguilles d'une montre : gauche, haut, droite, bas. L'histoire ne peut pas être réduite, il y a donc toujours quelque chose à l'écran.

![Onglets réduits dans la barre au bord de l'éditeur](../../images/story-minimized-tabs.png)

Les icônes suivent l'ordre alphabétique des noms des onglets tant que vous ne le changez pas : faites glisser une icône sur une autre et elle prend
la place de celle-ci. Les onglets réduits, la position de la barre et l'ordre des icônes sont enregistrés avec le livre, en même temps que la disposition et les tailles.

<a id="maximizing-a-tab"></a>

### Agrandir un onglet

**Double-cliquez** sur le nom d'un onglet et il occupe seul tout l'éditeur : les autres onglets, les autres panneaux et la barre des onglets
réduits sont masqués pour le moment. Double-cliquez à nouveau et tout revient comme avant, avec les mêmes panneaux, les mêmes tailles et les mêmes
onglets affichés. Ouvrir un autre onglet (depuis le menu ou avec un raccourci clavier) remet aussi tout en place. L'agrandissement n'est pas enregistré
avec le livre : un livre rouvert affiche tous ses panneaux.

<a id="the-default-arrangement"></a>

### La disposition par défaut

Un nouveau livre s'ouvre avec la disposition standard (le plan, le lorebook et les annotations à gauche, l'histoire à
droite). Pour faire de votre propre disposition la disposition standard, réglez les onglets à votre goût (panneaux, tailles, onglets réduits, côté de
la barre) et choisissez **Enregistrer la disposition comme ma disposition par défaut** dans le menu des réglages (⚙) de l'histoire. Tous les livres qui n'ont pas de disposition
propre (un livre que vous n'avez pas réorganisé) s'ouvrent alors avec elle ; un livre que vous avez organisé garde sa disposition. La disposition par défaut est
conservée dans vos réglages d'utilisateur.

Pour revenir à la disposition par défaut, choisissez **Rétablir la disposition par défaut** dans le menu des réglages (⚙) de l'histoire et confirmez. Il s'agit de
celle que vous avez enregistrée, ou de la disposition standard si vous n'en avez enregistré aucune. Cela ne fait que remettre les onglets en place (et oublier les tailles et ce qui est
réduit) : vos textes, l'onglet affiché par chaque panneau et les onglets des extensions restent, ces derniers dans le premier panneau.

<a id="writing-the-next-part"></a>

## Écrire la partie suivante

1. Cliquez sur **+** dans le coin inférieur droit. Le panneau *Instructions du nouveau tour* s'ouvre.
2. Remplissez les champs. Tous sont facultatifs, mais le modèle a besoin d'au moins quelques indications :

   | Champ | |
   |---|---|
   | **Cadre de la scène** | Où et quand se déroule la partie, par exemple *Le phare, une nuit d'orage à la fin de l'automne*. |
   | **Personnage du point de vue** | Du point de vue de qui la partie est écrite. |
   | **Personnages présents** | Qui est dans la scène, et dans quel état. |
   | **Instructions** | Ce qui doit se passer dans cette partie. |

   *Cadre de la scène*, *Personnage du point de vue* et *Personnages présents* sont remplis à partir de la dernière partie : vous ne changez donc que
   ce qui est différent. *Instructions* est vide à chaque fois.
3. Cliquez sur **Générer**.

![Le panneau Instructions du nouveau tour](../../images/new-turn-instructions.png)

La nouvelle partie apparaît à la fin et se remplit au fur et à mesure que le modèle l'écrit. Pour les [modèles de raisonnement](../inference-providers.md#reasoning-models),
le raisonnement apparaît d'abord sous **Voir le raisonnement**.

Pendant la génération d'une partie, le bouton **+** devient un bouton rouge **Arrêter**. Si vous arrêtez, le texte écrit jusque-là
est conservé comme partie.

<a id="while-a-part-is-generated"></a>

### Pendant la génération d'une partie

Pendant les premières secondes, le temps que le prompt soit assemblé à partir du livre, toute la fenêtre du livre attend. Dès que le modèle commence à
écrire, seuls la nouvelle partie et celles qui la précèdent sont verrouillées :

- **La nouvelle partie** ne peut pas être touchée tant qu'elle n'est pas terminée : ni modification, ni menu.
- **Les parties précédentes** restent où elles sont : vous pouvez les modifier, les annoter et les réécrire, mais pas les supprimer, les fusionner ni créer une branche à partir d'elles, et l'histoire
  reste sur sa branche (pas de swipe, pas de changement de branche). Une modification d'une partie antérieure, ou du lore, n'atteint pas la
  partie en cours d'écriture : son prompt est déjà assemblé. Elle compte pour ce qui vient après.
- **Tout le reste est libre** : le lore, les réglages et le prompt du livre, les onglets de la barre de gauche (requête latérale, plan d'arc, notes...),
  la barre de commandes. Une requête au modèle attend qu'une connexion au modèle se libère si la génération n'en a qu'une seule.
- **En attente** : un deuxième tour, la recherche et remplacement, un import dans le livre et la suppression en masse. Les onglets de l'arbre et des sauvegardes attendent aussi.

Ce que la fenêtre grise est aussi refusé lorsqu'une commande, un agent ou une extension le demande : Marginalia indique ce qui gêne
(*Ceci est en cours d'utilisation : …*).

**Quitter le livre arrête la génération.** Le bouton de sortie demande d'abord confirmation ; *Oui* revient à **Arrêter** : ce qui est arrivé est conservé. Fermer
l'onglet du navigateur produit le même effet, et le navigateur demande confirmation avant que l'onglet soit fermé ou rechargé pendant la génération d'une partie. Une brève perte
de réseau, ou un ordinateur portable refermé une minute, ne compte pas comme une sortie : la page revient et affiche ce qui est arrivé entre-temps.

Lorsque le modèle renvoie une erreur (serveur injoignable, mauvaise clé d'API, contexte trop long...), l'erreur s'affiche.
Si aucun texte n'est encore arrivé, l'histoire reste comme elle était : une nouvelle partie ou un swipe est supprimé et une partie régénérée retrouve
son texte précédent. Le texte déjà arrivé avant l'erreur est conservé, comme avec **Arrêter**. Corrigez le problème et
générez à nouveau.

La façon dont les champs entrent dans le prompt est définie par le [prompt utilisateur](prompts.md#user-prompt) du livre. Avec le prompt utilisateur
par défaut, le modèle les reçoit sous les intitulés *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* et *Plot Specifications for the Next Part*.

!!!
Le texte est écrit en Markdown : `*italics*`, `**bold**`, `# Heading` et ainsi de suite s'affichent mis en forme. Une partie avec un titre
`#` est un chapitre pour l'extension [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Rédiger les instructions

Vous ne savez pas ce qui doit se passer ensuite ? **Rédiger des instructions**, sous le champ *Instructions* du panneau, permet au modèle d'écrire
les instructions à votre place, comme vous le feriez. Une fenêtre s'ouvre avec :

| | |
|---|---|
| **Orientation** | Le sujet de la partie : une idée vague, une direction (« elle lui demande des comptes au sujet de la lettre »), ou rien du tout, et le modèle poursuit l'histoire là où elle mène. Le champ commence par ce que vous avez déjà saisi dans *Instructions*. |
| **Plan de l'histoire** | Seulement lorsque quelque chose en fournit un. L'[Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) le fait, avec les données du chapitre en cours. En lecture seule ; le modèle le suit. |

**Rédiger des instructions** lance le modèle et diffuse la réponse dans **Instructions rédigées**, que vous pouvez modifier ou vider
avant de continuer ; **Rédiger à nouveau** essaie une fois de plus, **Arrêter** conserve ce qui est arrivé. Rien n'est modifié tant que vous n'avez pas cliqué sur
**Utiliser comme instructions** : le texte remplace alors les *Instructions* du panneau (les autres champs ne sont pas touchés) et le panneau s'ouvre
à nouveau, prêt pour **Générer**.

Le modèle reçoit l'histoire jusque-là (l'histoire plus ancienne sous forme de [résumés](summaries.md), comme lors d'une génération), le cadre de la scène, le point de vue et
les personnages présents qui figurent dans le panneau, le lore de la dernière partie, vos dernières instructions comme exemples de la façon dont vous les écrivez, votre
orientation et le plan. Il ne voit pas les entrées de votre lorebook qu'un nouveau tour activerait. La requête est le
[prompt d'usurpation](prompts.md#impersonate-prompt). Le modèle est celui du livre ; la rédaction consomme des jetons comme n'importe quelle requête.

![Rédiger les instructions du tour suivant](../../images/impersonate-dialog.png)

La commande [`/impersonate`](../commands/index.md) fait la même chose et renvoie le texte. Les [agents](../agents.md) n'y ont pas accès : ils écrivent
l'histoire avec leurs propres instructions.
<a id="the-settings-menu"></a>

## Le menu des réglages

Le menu des réglages (⚙) de la barre du bas regroupe ce qui agit sur l'ensemble de l'histoire. **Rechercher et remplacer** se trouve en haut ; le reste est dans des sous-menus
(sur téléphone aussi, sauf les éléments réservés au bureau) :

| Sous-menu | Éléments |
|---|---|
| **Apparence** | **Changer les styles du texte**, **Surligner le texte généré** et **Annotations dans la marge** (ordinateur uniquement, pour ce dernier) |
| **Analyse** | **Annoter une plage de parties avec l'IA**, **Créer des résumés**, **Prendre des notes de lore avec un agent**, **Annotation automatique**, **Liste de phrases à surveiller**, **Jetons de la branche**, **Utilisation du lore**, **Statistiques** |
| **Import et export** | **Importer**, **Exporter l'histoire** (et les éléments des extensions qui importent ou exportent, comme **Exporter les instructions**) |
| **Nettoyage** | **Effacer l'historique du livre**, **Vider la corbeille de l'historique**, **Suppression en masse** |
| **Disposition** (ordinateur uniquement) | **Enregistrer la disposition comme ma disposition par défaut**, **Rétablir la disposition par défaut** |

Les éléments qu'apportent les [extensions](../extensions/index.md) se trouvent dans le sous-menu qui leur convient, ou à la fin du menu. Les touches des éléments sont dans
*Settings → Keyboard shortcuts*, où un élément est nommé avec son sous-menu (*Analyse › Statistiques*). Les sections ci-dessous indiquent où se trouve chaque élément.

<a id="the-part-menu"></a>

## Le menu d'une partie

Chaque partie a un menu (☰) dans son coin supérieur droit. **Modifier**, **Abandonner les modifications**, **Régénérer**, **Variante**, **Réécrire**, **Historique** et **Images** sont dans le
menu lui-même, **Supprimer** en est le dernier élément, et le reste se trouve dans quatre sous-menus : **Annotations** (*Annoter la partie*, *Annoter avec l'IA*), **Résumé**
(*Générer un résumé* / *Voir le résumé*, *Supprimer le résumé*), **Inspecter** (*Afficher le prompt*, *Comparer le prompt*, *Utilisation des jetons*, *Utilisation du lore*) et **Branches et fusion** (*Créer une branche*,
*Fusionner avec la partie précédente*). Un sous-menu qui ne contient rien pour la partie n'est pas affiché. Le relecteur ajoute son sous-menu **Critique** après *Résumé*. Les éléments :

| Élément | |
|---|---|
| **Modifier** | Transforme le texte en champ modifiable. **Enregistrer** (le même élément de menu) l'enregistre. Lancer une génération ou quitter l'onglet enregistre aussi les modifications en cours. |
| **Abandonner les modifications** | Uniquement pendant la modification du texte : ferme le champ sans enregistrer, la partie garde le texte de son dernier enregistrement. Si vous avez changé le texte, une confirmation vous est demandée. |
| **Régénérer** | Réécrit la dernière partie en remplaçant son texte. Uniquement sur la dernière partie. |
| **Variante** | Écrit une autre version de la dernière partie et conserve l'ancienne comme branche séparée. Uniquement sur la dernière partie. Voir [Branches et arbre de l'histoire](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Réécrire** | Permet au modèle de réécrire cette partie à partir de vos instructions, sur n'importe quelle partie, voir [ci-dessous](#redrafting-a-part). Pas pendant la modification du texte. |
| **Historique (n)** | Les [versions du texte](version-history.md) de la partie, avec leur nombre : comparez-les, rétablissez-en une, donnez un nom à l'une d'elles. Pas pendant la modification du texte. |
| **Annoter la partie** | Crée une [note](annotations.md#making-an-annotation) sur toute la partie. Pour annoter des mots, sélectionnez-les et faites un clic droit (**Annoter la sélection**). |
| **Annoter avec l'IA** | Demande à un modèle de [relire la partie](annotations.md#letting-a-model-annotate) et de proposer des notes. Pas pendant la modification du texte. Pour plusieurs parties à la fois, utilisez **Annoter une plage de parties avec l'IA** dans le menu des réglages (⚙), et pour chaque nouvelle partie **Annotation automatique** (voir [Annotations](annotations.md#annotating-every-new-part-automatically)). |
| **Créer une branche** | Démarre une nouvelle branche à partir de cette partie, voir [Branches et arbre de l'histoire](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Fusionner avec la partie précédente** | Ajoute le texte de cette partie à la partie qui la précède, voir [ci-dessous](#merging-a-part-into-the-previous-one). Pas sur la première partie. |
| **Afficher le prompt** | Affiche le prompt exact qui a été envoyé au modèle pour cette partie, dans les onglets *YAML*, *JSON* et *Brut*. |
| **Utilisation des jetons** | Montre comment le contexte du modèle a été utilisé pour cette partie : un graphique des sections du prompt (instructions du modèle, lore, images du lore, résumés, histoire jusqu'ici, vos instructions, place réservée à la réponse) et la taille de chaque message envoyé au modèle. Si une partie de l'histoire n'a pas tenu, il indique combien de parties ont été laissées de côté. Les parties écrites avant que cela soit enregistré n'ont pas de graphique. |
| **Utilisation du lore** | Liste les entrées du [lorebook](../lorebooks/index.md) qui sont entrées dans le prompt de cette partie, avec les jetons que chacune a coûtés et ce qui l'a fait trouver (le prompt, ou le contenu d'une autre entrée lorsque le lorebook analyse plus en profondeur). Les parties saisies à la main, écrites avant que cela soit enregistré, ou écrites pour un livre sans lorebook indiquent que rien n'a été enregistré. Pour tout le livre, utilisez **Utilisation du lore** dans le menu des réglages (⚙), voir [ci-dessous](#which-lore-entries-were-used). |
| **Images** | Joint des images à la partie, voir [Images](#images). |
| **Générer un résumé** / **Voir le résumé** | Résume l'histoire jusqu'à cette partie, ou affiche le résumé, voir [Résumés](summaries.md). |
| **Supprimer le résumé** | Retire le résumé de cette partie. Pour un [méta-résumé](summaries.md#meta-summaries), il demande s'il faut le défaire ou le supprimer complètement. |
| **Supprimer** | Supprime la partie, voir [ci-dessous](#deleting-a-part). |

*Régénérer* et *Variante* utilisent les détails du tour de la dernière partie (voir [ci-dessous](#turn-details)). Pour changer ce qui doit
se passer, modifiez-les d'abord.

![Le menu d'une partie, avec le sous-menu Inspecter ouvert](../../images/story-part-menu.png)

![Utilisation des jetons d'une partie](../../images/token-usage.png)

<a id="part-metadata"></a>

## Métadonnées d'une partie

À côté de chaque partie :

| | |
|---|---|
| **Order #n \| DB ID: m** | La position de la partie dans la branche, et son ID dans la base de données. |
| **Modèle** | Le fournisseur d'inférence qui a écrit la partie. |
| **Tokens: x (y)** | `x` jetons de texte dans la partie, `y` jetons dans le prompt qui l'a produite. |
| **Mots** | Les mots de la partie. |
| **Détails du tour** | Les instructions à partir desquelles la partie a été écrite. |

<a id="turn-details"></a>

### Détails du tour

**Détails du tour** ouvre le *Cadre de la scène*, le *Personnage du point de vue*, les *Personnages présents* et les *Instructions* à partir desquels la partie a été
écrite. Pour la dernière partie, ils peuvent être modifiés (les changements sont enregistrés immédiatement) et sont utilisés par *Régénérer* et
*Variante*. Pour les parties précédentes, ils sont en lecture seule.

![Détails du tour d'une partie](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Modifier le texte

Le texte généré est à vous de le changer. Choisissez **Modifier** dans le menu de la partie, changez le texte, puis choisissez **Enregistrer**. Les parties
modifiées sont envoyées au modèle telles que vous les avez modifiées.

Modifier une partie couverte par un [résumé](summaries.md) rend ce résumé obsolète ; Marginalia le remarque à la génération suivante et abandonne le résumé. Pour que cela n'arrive pas par surprise, **Enregistrer** vérifie d'abord le nouveau texte : lorsqu'il
rendrait des résumés obsolètes, une fenêtre indique combien et propose **Retour à l'édition** (rien n'est enregistré, l'éditeur reste
ouvert avec votre texte), **Enregistrer quand même** (les résumés deviennent obsolètes) et **Enregistrer et revalider les résumés** (le texte est
enregistré et les résumés restent valides, pour un changement qui n'altère pas ce qu'ils disent, comme une faute de frappe). La vérification est faite pour
**Enregistrer** (le menu, le raccourci et le bouton de l'éditeur) ; les enregistrements automatiques, par exemple lorsque vous lancez une génération
avec l'éditeur ouvert, ne demandent rien.

<a id="keyboard-shortcuts"></a>

## Raccourcis clavier

Sur ordinateur (la [disposition pour téléphone](../phone.md) n'en a pas), la boucle d'écriture fonctionne au clavier :

| Touche | |
|---|---|
| `+` | Ouvre le panneau *Instructions du nouveau tour* avec le curseur dans *Instructions*. |
| `Ctrl+Enter` | Génère à partir du panneau ouvert. `Esc` le ferme ; le clavier revient à l'histoire. |
| `Ctrl+.` | Arrête la génération en cours. |
| `s` / `r` | **Variante** / **Régénérer** la dernière partie. |
| `e` | Ouvre l'éditeur de la partie la plus visible à l'écran (la dernière partie si aucune ne l'est). |
| `Ctrl+S` | Enregistre la partie en cours de modification (aussi quand le curseur est dans son texte). |
| `/` | Place le curseur dans la barre de commande (l'onglet de l'histoire est d'abord affiché). |
| `Ctrl+Shift+F` | Ouvre l'onglet *Plan* et place le curseur dans la recherche de la branche (`Enter` / `Shift+Enter` vont à la correspondance suivante / précédente). |
| `Ctrl+Shift+H` | Ouvre la fenêtre *Rechercher et remplacer* du livre. |
| `a` | **Annoter la sélection** : crée une note sur le texte sélectionné dans une partie. |
| `Alt+PageDown` / `Alt+PageUp` | Affiche l'onglet suivant / précédent, en parcourant les onglets de toutes les feuilles dans l'ordre de la disposition, puis en recommençant. |

Une touche sans `Ctrl`, `Alt` ni `Meta` (comme `+`, `s`, `r`, `e`, `a`, `/`) ne fonctionne que lorsqu'aucun champ de texte n'a le focus, afin de
ne jamais gêner la saisie. Les raccourcis fonctionnent dans l'onglet de l'histoire du livre ouvert, et pas lorsqu'une autre fenêtre est
ouverte par-dessus. Les boutons indiquent leur touche dans l'infobulle, et le menu de la dernière partie l'indique après *Modifier*, *Régénérer* et *Variante*. Sur Mac, `Cmd` fonctionne là où une touche indique `Ctrl` (sauf si vous avez donné cette touche `Cmd` à une autre action). Vous pouvez changer chaque touche dans
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Supprimer une partie

**Supprimer** retire la partie de l'histoire. Les parties qui la suivaient restent et reprennent à partir de la partie qui la précédait : supprimer une partie au milieu de l'histoire revient donc simplement à l'enlever. Supprimer la dernière partie fait de la partie précédente la nouvelle fin de la branche.

<a id="deleting-many-parts-at-once"></a>

### Supprimer plusieurs parties à la fois

Le menu des réglages (⚙) propose **Suppression en masse**. Lorsque vous l'activez, une case à cocher apparaît à gauche de chaque partie et une barre s'affiche sous l'histoire, avec le nombre de parties cochées et un bouton **Supprimer**. Cochez les parties dont vous voulez vous débarrasser (les coches sont conservées pendant que vous faites défiler, car l'histoire ne charge qu'une fenêtre de parties) ; **Shift + clic** sur une case coche (ou décoche) toutes les parties situées entre celle-ci et celle sur laquelle vous avez cliqué auparavant ; une partie cochée est teintée de rouge. Appuyez ensuite sur **Supprimer** : après une confirmation, les parties sont supprimées une à une derrière une barre de progression qu'il n'est pas possible d'arrêter. Elles sont supprimées comme l'est une partie seule : les parties qui suivaient une partie supprimée reprennent à partir de la partie qui la précédait, et les parties supprimées vont dans la corbeille. L'histoire est ensuite affichée de nouveau et la suppression en masse est désactivée. **Annuler** dans la barre, ou un nouveau choix de **Suppression en masse**, la désactive sans rien supprimer. Lancer une génération la désactive aussi. Une partie cochée sur laquelle travaille une fenêtre ou une traduction est laissée dans l'histoire, et Marginalia indique ce qui l'utilise.

![Suppression en masse avec quelques parties cochées](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Réécrire une partie

**Régénérer** et **Variante** ne fonctionnent que sur la dernière partie et l'écrivent entièrement à nouveau. **Réécrire** fonctionne sur n'importe quelle partie, y compris une ancienne au milieu de l'histoire, et conserve ce que vous ne demandez pas de changer. Choisissez **Réécrire** dans le menu de la partie :

1. Écrivez ce qui doit changer dans **Instructions pour la réécriture** : *ajouter plus de dialogue entre les deux*, *rallonger le combat*, *supprimer l'explication de la carte*, *garder la fin telle quelle*. Si les instructions sont vides, la partie est réécrite avec les mêmes événements.
2. Choisissez **Longueur** si la partie doit devenir **Plus court** ou **Plus long** (par défaut, **Même longueur**) : une phrase qui le demande est ajoutée après vos instructions (voir [Redraft Shorter Prompt et Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Choisissez **Réécrire**. Le texte s'affiche au fur et à mesure dans **Texte réécrit** ; **Arrêter** l'interrompt avant la fin. Choisissez **Réécrire à nouveau** pour un autre essai, avec d'autres instructions si vous le souhaitez. **Différences** montre ce qui a changé par rapport à la partie, mot à mot.
   Lorsque la partie a des [annotations](annotations.md) ouvertes, **Deal with the open annotations of the part** (cochée au départ) les transmet aussi au modèle, et **Appliquer** les marque comme résolues.
3. Le texte réécrit est un champ que vous pouvez encore modifier (l'icône dans son coin l'agrandit pour qu'il affiche tout le texte), et **Différences** suit vos modifications. **Appliquer** remplace le texte de la partie par celui-ci ; **Fermer** le jette. Rien ne change dans le livre avant **Appliquer**.

![La fenêtre de réécriture : les instructions, le nouveau texte et les différences](../../images/redraft-dialog.png)

Le modèle reçoit les [prompts de réécriture](prompts.md#redraft-prompt) : la partie, vos instructions, l'histoire qui précède la partie (l'histoire plus ancienne sous forme de [résumés](summaries.md) là où il en existe de valides, le reste sous forme de texte, la partie la plus récente en premier lorsque tout ne tient pas), autant de l'histoire qui suit la partie que la place le permet (jusqu'à un quart de l'espace disponible), le lore que les lorebooks fournissent à cette partie à présent (recalculé pour le tour de la partie, de sorte qu'une modification d'une entrée parvienne à la réécriture ; le lore avec lequel la partie a été écrite n'est utilisé que si le livre n'a aucun lorebook), le point de vue, le temps et le style du livre, ainsi que le cadre de la scène, le personnage de point de vue, les personnages présents et les instructions du tour dont la partie est issue. L'histoire qui suit la partie est là pour que le nouveau texte y mène toujours : les événements sur lesquels s'appuient les parties suivantes doivent rester.

La partie conserve sa place, son résumé, ses images et la manière dont elle a été générée ; le texte, ses mots et ses tokens sont remplacés et la partie compte comme modifiée. Appliquer la réécriture est une modification, comme **Enregistrer** dans l'éditeur : les [résumés](summaries.md) qui décrivent l'ancien texte deviennent donc obsolètes, et Marginalia indique combien. Le résumé de la partie elle-même en fait partie.

Lorsqu'un résumé décrit la partie (la partie en a un, ou une partie plus récente de la branche en a un), la fenêtre propose la case **Revalidate the summaries this redraft makes outdated**, décochée au départ. Cochez-la lorsque les résumés disent encore la bonne chose (la réécriture a changé la formulation, pas ce qui se passe) : **Appliquer** recalcule alors leur hash et ils restent valides. Laissez-la décochée lorsque les événements ont changé, et refaites les résumés.

La fenêtre ne bloque pas l'histoire, voir [Travailler à côté de la fenêtre](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Travailler à côté des fenêtres de réécriture et d'annotation

Sur ordinateur, les fenêtres **Réécrire** et **Annoter avec l'IA** se placent à droite de l'histoire et la laissent utilisable : vous pouvez lire, faire défiler et modifier l'histoire pendant que le modèle écrit. Faites glisser une fenêtre par son titre pour la déplacer, ou par son bord pour la redimensionner. La flèche (⌄) dans le titre réduit une fenêtre dans le [panneau des exécutions](#the-panel-of-the-runs) en bas à gauche de la page : le modèle continue, **Ouvrir** (ou un clic sur l'entrée) ramène la fenêtre et **Arrêter** arrête le modèle (une fois qu'il a terminé, **Fermer** ferme la fenêtre). Sur téléphone, les fenêtres recouvrent toujours l'histoire, mais elles se réduisent de la même façon.

![La fenêtre de réécriture à côté de l'histoire pendant que le modèle écrit, et l'exécution dans le panneau en bas à gauche](../../images/redraft-beside-story.png)

**Fermer et Arrêter sont deux choses différentes.** Le bouton **Arrêter** de la fenêtre arrête le modèle et la fenêtre reste avec ce qui est arrivé. **Fermer** pendant que le modèle travaille ne l'arrête pas : la fenêtre se réduit dans le panneau et le modèle continue dans sa file d'attente ; sa réponse se trouve dans la fenêtre lorsque vous la rouvrez. Fermez une fenêtre dont le modèle a terminé, ou utilisez **Fermer** dans le panneau, et elle disparaît ; fermer le livre ou l'onglet du navigateur arrête aussi une fenêtre réduite. Il en va de même pour les autres fenêtres qui attendent un modèle : un **résumé** (et *Créer des résumés*, *Rewrite all summaries*), le [Reviewer](../extensions/reviewer.md), le générateur de description du livre, les générateurs de lore et de plan, les générateurs d'images et de manga, et le rédacteur de personas des Beta Readers. Les fenêtres *Studio* et *Convert* du livre audio ne bloquent pas non plus la page ; les fermer n'a jamais interrompu la conversion.

Tant qu'une fenêtre est ouverte (ou réduite) sur une partie, celle-ci indique ce qu'elle fait à côté de son menu (*Redrafting · The book*), et **Régénérer**, **Variante**, **Réécrire**, **Annoter avec l'IA**, **Merge into previous** et **Supprimer** sont désactivés pour cette partie, afin que la fenêtre ne perde pas sa partie. Modifier la partie reste possible. Fermer le livre ferme ses fenêtres et arrête leurs modèles. Une partie sur laquelle travaille un [traducteur](../extensions/real-language-translator.md) affiche de la même façon *Traduction des répliques de la partie...*, et deux traducteurs ne travaillent jamais en même temps sur une même partie : le second indique que la partie est utilisée.

- Lorsque vous **Appliquer** une réécriture de la partie entière et que la partie a été modifiée après l'ouverture de la fenêtre (vous l'avez modifiée entre-temps), Marginalia demande d'abord confirmation : **Différences** compare alors la partie telle qu'elle est maintenant avec la réécriture, afin que vous voyiez ce que l'application remplacerait ; choisissez **Appliquer quand même** ou **Annuler**. Une réécriture qui [s'applique d'elle-même](annotations.md#annotating-every-new-part-automatically) ne le fait pas lorsque la partie a été modifiée : la fenêtre vous attend à la place.
- Lorsque la partie a été supprimée avant que vous ne choisissiez **Appliquer** pour la réécriture ou l'ajout des annotations, la fenêtre l'indique, n'écrit rien et se ferme.
<a id="the-panel-of-the-runs"></a>

### Le panneau des exécutions

Tout ce qui travaille sur vos livres avec un modèle en ce moment est listé en bas à gauche de chaque page : une génération, une réécriture ou une annotation, une traduction par le traducteur de [langue réelle](../extensions/real-language-translator.md) ou de [langue construite](../extensions/conlang-translator.md), une réécriture des résumés, le Knowledge Tracker qui lit l'histoire, une conversion en [livre audio](../extensions/audiobook.md), une commande de la barre de commandes qui prend du temps (*Rédiger des instructions*, un résumé...: sa fenêtre se place sur le côté et se replie comme les autres), un [agent](../agents.md) au travail. Les fenêtres dans lesquelles vous attendez une réponse sont aussi listées pendant que le modèle répond : **Impersonate**, l'assistant d'aide, une traduction rapide, le concepteur de langue construite, un chat de Side Query (et le nom donné à son onglet), Beta Readers ou l'assistant d'intrigue. Il liste vos exécutions de **toutes vos pages ouvertes** (un autre onglet, le téléphone), pas seulement celles lancées depuis cette page. Rien en cours, rien d'affiché.
La fenêtre des Knowledge et State Trackers est aussi une entrée du panneau : fermée pendant que le modèle travaille, elle s'y replie.

![Le panneau des exécutions ouvert : la réécriture repliée dedans, avec la fin du texte du modèle, Ouvrir et Arrêter](../../images/runs-panel.png)

- **Fermées**, il s'agit d'une petite barre : la première exécution, le nombre des autres (*Translating the speech of the part... · 2 more*) et une barre animée pendant qu'un modèle travaille. Cliquez dessus pour ouvrir la liste ; elle s'ouvre d'elle-même quand vous y repliez une fenêtre. Lorsque certaines exécutions sont terminées, son **×** (*Effacer*) les ferme toutes d'un coup, sans ouvrir la liste.
- **Ouverte**, chaque exécution indique ce qu'elle fait, le livre, depuis combien de temps elle tourne, ce qu'elle attend et la fin de ce que le modèle écrit :
  - *Waiting for the model: 2 requests before this one* quand le modèle est occupé par d'autres requêtes (voir *Connexions* dans [Fournisseurs d'inférence](../inference-providers.md)) ;
  - *Le modèle réfléchit...* ou *Le modèle écrit...*, avec la fin de sa réflexion ou de sa réponse en dessous ;
  - *Vous attend* quand l'exécution attend une décision de votre part (une réécriture à appliquer, une proposition du Knowledge Tracker à examiner, la question du Prompt Inspector avant une génération, une commande de l'assistant d'intrigue à autoriser).
- **Pause** (sur [ce qui suit une partie générée](#what-follows-a-generated-part) et sur **Écrire automatiquement** du planificateur) laisse l'étape en cours se terminer, puis retient l'exécution avant l'étape suivante : *Pause après cette étape* pendant que l'étape travaille, puis *Paused, goes on at ...* (ou *En pause jusqu'à ce que vous repreniez*). **Reprendre** la laisse continuer.

  ![Une exécution en pause d'Écrire automatiquement dans le panneau des exécutions, avec Reprendre et Arrêter](../../images/runs-panel-paused.png)
- **Arrêter** arrête l'exécution, où qu'elle ait été lancée. **Ouvrir**, ou un clic sur l'entrée, affiche de nouveau une fenêtre repliée (uniquement sur la page où elle a été ouverte) ou l'exécution elle-même ; le bouton devient **Critique** quand l'exécution vous attend. Une exécution du Knowledge Tracker ouvre son livre sur cette page (quand aucun autre livre n'y est ouvert ; sinon on vous demande d'abord de fermer celui-ci), passe à l'onglet Connaissances et affiche l'examen. Le bouton **Arrêter** d'un agent le met en pause. **Fermer** ferme définitivement une fenêtre (et arrête son modèle).
- **Ce qui est terminé** reste dans la liste pendant deux heures, sous ce qui tourne, avec son déroulement (*Terminée*, *Échec*) et sa durée : une traduction, des résumés, ce qui a suivi une partie, la session d'un agent, un import, un travail qui s'est poursuivi après que vous avez quitté sa page. **Fermer** le retire de la liste. Une génération de l'histoire et les exécutions que vous avez arrêtées ne sont pas conservées.
- Sur un ordinateur, vous pouvez déplacer le panneau par sa poignée (⋮ à sa gauche) ; il reste où vous l'avez laissé dans ce navigateur. Dans la moitié basse de la page, il s'agrandit vers le haut quand vous l'ouvrez, comme dans son coin, et il reste toujours à l'intérieur de la page. Lorsqu'il se trouve à l'endroit où est le bouton rond des [notes globales](../notes.md) ou de l'[assistant d'aide](../administration/help-assistant.md) (sur un livre, tous sont dans le coin inférieur gauche), les boutons s'écartent et reviennent quand la place est libre.

Quand une exécution que vous avez lancée se termine après la fermeture de sa page, une autre de vos pages ouvertes envoie sa [notification](../account.md#notifications) (pour les exécutions qui en ont une, comme la réécriture des résumés).

**Ce qui est refusé pendant qu'une exécution tourne.** La partie suivante n'est pas générée tant qu'une fenêtre de [réécriture](#redrafting-a-part) du livre est ouverte (fermez-la, ou appliquez-la, d'abord) ou qu'une commande de la barre de commandes est sur le point de générer. Une partie n'est pas fusionnée dans la précédente tant qu'une fenêtre ou une traduction travaille sur celle-ci, et la recherche et remplacement laisse de côté la partie qu'une génération est en train d'écrire (elle est comptée comme ignorée). Un [agent](../agents.md) ne démarre pas sur un livre ouvert dans une fenêtre ou sur lequel autre chose travaille. Quand plusieurs exécutions attendent un même modèle, votre prochaine génération passe avant l'annotation, la traduction ou l'audio de la partie précédente.

<a id="redrafting-only-a-passage"></a>

### Réécrire seulement un passage

Pour réécrire quelques phrases et laisser le reste de la partie intact, sélectionnez-les dans le texte de la partie et faites un **clic droit** (un appui long sur un téléphone) : le menu propose **Réécrire la sélection**. (Le menu ☰ de la partie n'est pas proposé pour cela, car l'ouvrir peut faire perdre la sélection dans certains navigateurs.) La fenêtre fonctionne comme ci-dessus, avec deux différences : elle affiche le **Texte sélectionné**, et la réécriture est uniquement le texte qui le remplace. Le modèle reçoit toute la partie avec la sélection marquée, ainsi que l'histoire et le lore autour, de sorte que le nouveau passage s'enchaîne avec les phrases qui le précèdent et le suivent. **Différences** compare la sélection avec le texte réécrit ; **Appliquer** met le texte réécrit à la place de la sélection et conserve le reste de la partie, y compris l'espace ou le saut de ligne aux bords de la sélection. Avec des [annotations](annotations.md) ouvertes, la case à cocher ne propose que celles dont le passage chevauche la sélection. Si la partie a été modifiée après votre sélection (dans une autre fenêtre), **Appliquer** refuse et vous devez sélectionner de nouveau. Pendant que la partie est en cours de modification, c'est la sélection de l'éditeur qui est utilisée, et la modification est d'abord enregistrée.

<a id="what-follows-a-generated-part"></a>

### Ce qui suit une partie générée

Quand une partie que vous avez générée (depuis la page ou la barre de commandes) est terminée, le livre peut en faire davantage par lui-même, dans cet ordre :

1. **Annoter** : l'[annotation automatique](annotations.md#annotating-every-new-part-automatically) examine la partie.
2. **Marquer les phrases** : la [liste de surveillance des phrases](annotations.md#watching-for-phrases) annote les phrases qu'elle trouve (sans modèle).
3. **Réécrire** : la partie est réécrite pour répondre aux notes.
4. **Traduire** : les traducteurs de [langue réelle](../extensions/real-language-translator.md) et de [langue construite](../extensions/conlang-translator.md) traduisent ses dialogues.
5. **Connaissances** et **État** : le [Knowledge Tracker](../extensions/knowledge-tracker.md) et le [State Tracker](../extensions/state-tracker.md) la lisent, tous deux en même temps.
6. **Audio** : le [livre audio](../extensions/audiobook.md) la transforme en audio.

Seules les étapes que le livre a activées s'exécutent. Elles tournent sur le serveur, donc la page peut être fermée, et elles forment une seule entrée dans le [panneau des exécutions](#the-panel-of-the-runs) : *After part 14: Annotate ✓ · Redraft … · Translate*, avec le texte du modèle et un seul bouton **Arrêter**. Ce qui modifie le texte passe en premier, de sorte que le tracker et l'audio reçoivent le texte final. Une étape qui vous attend (des notes ou une réécriture à choisir) ouvre sa fenêtre, et l'entrée propose **Critique** pour l'ouvrir dans une autre page.

- **Pause** sur l'entrée laisse l'étape en cours se terminer et retient la suivante, par exemple pour corriger ou ajouter des notes après l'annotation avant que la réécriture ne s'exécute. L'entrée indique *Paused, goes on at ...* ; **Reprendre** la laisse continuer aussitôt. Après le nombre de minutes de **Minutes d'attente d'une exécution en pause** dans [vos réglages](../account.md#general-settings) (15 sauf modification), elle continue d'elle-même ; avec 0, elle attend que vous appuyiez sur **Reprendre**. **Arrêter** fonctionne pendant la pause, et cela se tient sur le serveur comme le reste : fermer la page ne change rien.
- **Arrêter**, la fermeture d'une fenêtre qui vous attend, ou une étape qui échoue y met fin : ce qui a été fait reste, le reste n'est pas exécuté, et un message nomme ce qui reste à faire à la main (chaque étape a sa propre action sur la partie).
- Pendant que la **réécriture** s'exécute, la partie suivante ne peut pas être générée (on vous indique par quelle exécution) ; pendant que les autres étapes s'exécutent, elle le peut.
- La partie ne peut pas être supprimée tant que son texte n'est pas final ; la générer de nouveau met fin à ce qui suivait sa version précédente.
- Un [agent](../agents.md) accomplit ces étapes par ses propres commandes : rien ne suit une partie générée par un agent.
<a id="merging-a-part-into-the-previous-one"></a>

## Fusionner une partie avec la précédente

Un modèle qui s'est arrêté au milieu d'une phrase (limite de réponse, connexion coupée) ne peut pas recevoir de manière fiable la consigne de « continuer » le même texte. Écrivez plutôt la partie suivante (*continuer là où la dernière partie s'est arrêtée*) et joignez les deux avec
**Fusionner avec la partie précédente** dans le menu de la seconde. Une fenêtre de vérification s'ouvre :

- **Joindre les textes avec** : une ligne vide, un saut de ligne, une espace ou rien. Le choix est présélectionné d'après la fin du texte précédent : un paragraphe après un texte qui se terminait par une phrase complète, une espace après un texte qui a été coupé.
- Le **scene setting**, le **Personnage du point de vue**, les **personnages présents** et les **instructions** des deux tours, combinés dans des champs que vous pouvez modifier. Ce que les deux tours ont en commun au début n'est conservé qu'une fois (« Écris le duel. Reste bref » et « Écris le duel. Ajoute de la pluie » donnent la première phrase, puis « Ajoute de la pluie » à la ligne suivante).
- **Données** : ce que conservent les deux parties, valeur par valeur (par exemple les [variables](../templates/macros.md) de l'histoire et les données des extensions), avec l'indication que la valeur est identique, différente ou présente sur une seule des parties. La partie fusionnée garde la valeur de la **partie la plus récente** (c'est là où en est l'histoire maintenant), sauf si vous choisissez pour elle la valeur de la partie précédente, ou si vous laissez la valeur de côté. Les valeurs identiques sont masquées, sauf si vous demandez à les voir.

![La fenêtre de vérification avant la fusion d'une partie avec la précédente](../../images/part-merge-dialog.png)

La partie précédente garde sa place, son résumé et la manière dont elle a été générée (prompt, modèle, durées) ; elle reçoit le texte joint, le raisonnement et les images joints, et ses mots et ses jetons sont recomptés. La partie que vous avez fusionnée est supprimée (elle se trouve dans la [corbeille](../trash.md)) et ce qui la suivait continue à partir de la partie précédente. Les résumés qui couvrent les deux parties deviennent obsolètes, comme après une modification. L'[historique](version-history.md#backups-copies-and-the-trash) de la partie fusionnée est supprimé, et la partie conservée reçoit le texte joint comme version **Fusionnée**. Une partie ne peut pas être fusionnée lorsqu'elle est la première partie du livre, ni lorsque la partie qui la précède a d'autres suites (des variantes de la partie) : supprimez-les ou transformez-les d'abord en branche.

## Images

Une partie peut contenir des images : une carte, un portrait de personnage, une illustration. Choisissez **Images** dans le menu de la partie pour ouvrir la liste des images de la partie.

![La boîte de dialogue Images d'une partie](../../images/images-dialog.png)

- **Ajouter une image** (ou déposez un fichier dessus) envoie une image PNG, JPEG, GIF ou WebP de 10 Mo au maximum. Les images WebP sont converties en PNG lors de l'envoi, car les fichiers Word et PDF ne peuvent pas contenir de WebP.
- **Légende** s'affiche sous l'image. Elle peut rester vide.
- **Position dans la partie** est une grille de 3 x 3. La colonne indique le côté du texte (gauche, centre, droite), la ligne indique l'endroit : le haut est avant le texte, le milieu est au milieu du texte, le bas est après le texte. Cliquez sur une case pour choisir.
- **Le texte entoure l'image** permet au texte de courir autour de l'image au lieu de se placer au-dessus et en dessous. À gauche ou à droite, le texte se place à côté de l'image. Dans la colonne du milieu, le texte se trouve des deux côtés : quelques blocs de texte (environ 400 caractères, deux blocs au minimum) à cette ligne forment deux colonnes, la première partie à gauche de l'image et le reste à droite, de sorte que le texte se lit en descendant la colonne de gauche puis continue dans celle de droite. Deux images au même endroit sont l'une au-dessus de l'autre entre les colonnes. Lorsque le texte n'a pas la place pour deux colonnes (un seul paragraphe, ou blocs déjà pris par la bande du dessus), l'image forme un bloc à part, centré.
- **Largeur** est la largeur de l'image en pourcentage de la largeur du texte. **Automatique** garde la taille de l'image (jamais plus large que le texte ; une image avec du texte des deux côtés fait 30 %). Une image que le texte longe fait 60 % au plus, et une image avec du texte des deux côtés 40 % au plus, afin que le texte garde de la place. La hauteur suit les proportions de l'image.
- Le bouton corbeille retire l'image de la partie.

![La position d'une image : au milieu, avec le texte qui l'entoure](../../images/images-position.png)

**Aperçu comme dans le lecteur** (un bouton de la boîte de dialogue, et la même entrée dans le menu de la partie lorsque la partie contient des images) montre la partie comme le [lecteur](publishing.md) l'affiche, avec le style de texte du livre : les images là où vous les avez placées, et un commutateur pour un écran large ou étroit (téléphone). Il utilise le texte de l'éditeur tel qu'il est maintenant, enregistré ou non.

![L'aperçu : le texte en deux colonnes avec l'image entre elles](../../images/images-preview.png)

L'éditeur d'histoire lui-même n'utilise pas la position : il affiche les images sous le texte de la partie, sous forme de liste. La position est utilisée par le lecteur et par les [exports](export.md#images).

L'endroit où une image se place dans le texte ne dépend pas de nombres enregistrés avec elle : le texte est coupé entre ses blocs (les paragraphes, les listes, les citations et les blocs de code ne sont jamais coupés), si bien que les images restent à leur place quand vous modifiez le texte. Le milieu est l'endroit entre deux blocs le plus proche du milieu du texte ; une image que le texte entoure, placée en bas, est mise avant le dernier bloc, afin qu'au moins ce bloc coure à côté d'elle. Les images au même endroit restent dans l'ordre de la liste ; celles qui sont côte à côte au même endroit (et que le texte n'entoure pas) se placent sur une ligne lorsqu'elles tiennent. PDF et Word font de même pour les images qui ont une largeur.

Les images **ne font pas partie du texte**. Le modèle ne les voit jamais, elles ne sont pas dans le prompt, elles ne comptent pas comme des jetons et elles ne changent pas les [résumés](summaries.md). Ce n'est pas non plus du Markdown : un lien `![](...)` écrit dans le texte n'est pas une image de la partie, utilisez plutôt **Images**.

Bon à savoir :

- **Régénérer** garde les images de la partie, même lorsque la génération échoue. **Variante** écrit une nouvelle partie (une nouvelle version à côté de l'ancienne), qui commence sans image. **Créer une branche** copie les images dans la nouvelle partie.
- Les images appartiennent à votre compte. Dans le [lecteur](publishing.md), les lecteurs d'un livre publié les voient aussi, sauf si vous décochez **Montrer les images aux lecteurs** dans l'onglet *À propos* du livre.
- Une [sauvegarde](backups.md) retient quelles images une partie contient, mais pas les fichiers d'images. Restaurer une sauvegarde dans un autre compte ou une autre installation donne des parties sans leurs images.
- Retirer une image d'une partie ne fait que l'enlever de la partie. Le fichier reste et figure toujours dans les [Ressources](../resources.md), où vous pouvez le télécharger, le remplacer ou le supprimer. Le supprimer là le retire de toutes les parties qui l'utilisent. Le fichier lui-même reste dans le dossier de données.

<a id="summaries"></a>

## Résumés

Le bouton **Résumés** de la barre du bas (à gauche du menu des paramètres ⚙) ouvre la vue d'ensemble des résumés de la branche, où ils peuvent être modifiés, supprimés et fusionnés en méta-résumés. L'info-bulle du bouton indique combien de jetons les résumés utilisés occupent dans le prompt. Voir [Résumés](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Quelle part du contexte l'histoire occupe

Le menu des paramètres (⚙) contient **Jetons de la branche**. Il montre, avant que vous génériez quoi que ce soit, ce que l'histoire de la branche active occupe du prompt : une barre pour l'histoire **sans résumés** (toutes les parties) et **avec résumés** (les résumés et les parties après le plus récent), et un tableau avec les parties, les jetons et la part du **budget du prompt** (le contexte du modèle du livre moins la place réservée à la réponse). Seuls les résumés qui décrivent encore l'histoire sont comptés ; ceux qui ne correspondent plus sont nommés, et ils sont écartés lorsqu'une partie est générée. Le lore, le modèle système et les instructions du tour prennent de la place dans le même budget. Sans modèle dont la taille de contexte est connue, le tableau n'affiche pas de parts.

![Jetons de la branche](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Quelles entrées du lore ont été utilisées

**Utilisation du lore** dans le menu des paramètres (⚙, **Analyse**) indique quelles entrées du lorebook du livre ont servi aux générations et lesquelles n'ont jamais servi,
afin que l'on puisse élaguer un lorebook d'après ce qu'il fait réellement et non au jugé. Chaque génération enregistre les entrées qui sont entrées dans son prompt
(et les tokens de chacune) ; la fenêtre additionne ces données sur l'ensemble des parties :

- **Parties** choisit ce qui est compté : la **Branche active**, ou **Toutes les branches**, c'est-à-dire chaque branche et chaque swipe du livre.
- **Depuis la partie** et **Jusqu'à la partie** limitent la plage, numérotée comme dans le plan (la première partie d'une branche porte le numéro 1 ; dans toutes les branches, le numéro correspond à la profondeur de la partie dans l'arbre) ; laissez-les vides pour aller du début à la fin.
- **Afficher** conserve les entrées qui n'ont **Jamais été utilisées**, qui ont été **Parfois utilisées** ou **Toujours utilisées** dans les parties comptées.

![La fenêtre Utilisation du lore](../../images/lore-usage.png)

Le tableau comporte une ligne pour chaque entrée des lorebooks du livre, les plus utilisées en premier : son lorebook, si elle a été jamais, parfois ou toujours
utilisée, dans combien de parties (parmi celles qui ont un enregistrement, avec le pourcentage), les tokens qu'elle a coûtés au total et par utilisation, ainsi que la première et
la dernière partie qui l'ont utilisée. Cliquez sur un en-tête pour trier. Une entrée qui a été utilisée auparavant mais qui n'est plus dans les lorebooks du livre (supprimée, déplacée, ou
dont le lorebook est désactivé ou n'appartient plus au livre) reste dans la liste, marquée *n'est plus dans le lorebook* ; une entrée supprimée n'a pas de nom.

Seules les parties qui ont un enregistrement sont comptées : une partie saisie à la main, écrite avant que Marginalia ne tienne cet enregistrement, ou écrite alors que le livre n'avait pas de
lorebook n'en a pas, et la fenêtre indique combien de parties sont dans ce cas. Les entrées *toujours utilisées* peuvent être des entrées constantes, celles *jamais utilisées* sont des candidates à la suppression ou à
un meilleur filtre ; [**Aperçu de l'activation**](../lorebooks/entries.md#preview-activation) dans l'éditeur de lorebook montre pourquoi une entrée ne se déclenche pas actuellement.

<a id="text-styles"></a>

## Styles du texte

Le menu des paramètres (⚙) de la barre du bas contient **Apparence → Changer les styles du texte**, un menu avec une entrée par style, triées par nom.
Pour savoir comment créer un style, consultez le [guide des styles](styling-guide.md).
Un style décide de l'apparence du texte des parties : police, taille, couleurs, alignement, titres... L'application fournit deux
styles qui ne peuvent pas être modifiés : **Normal** (l'apparence de l'application) et **Book** (un style de lecture proche d'un livre, celui qu'utilise le
[lecteur](publishing.md)), et vous pouvez créer les vôtres dans [Paramètres → Styles](../account.md#styles).

- La première entrée, **Par défaut (...)**, suit votre *style par défaut* (celui qui est marqué dans *Paramètres → Styles*, Normal si vous n'en
  avez choisi aucun). Un nouveau livre n'a pas de style propre et affiche celui-ci.
- Choisir une autre entrée enregistre le style **dans le livre** : il remplace alors le style par défaut pour ce livre seulement ; l'entrée cochée est
  celle que le livre utilise actuellement. **Par défaut** annule ce choix.
- Un style que vous supprimez est remplacé par votre style par défaut dans les livres qui l'utilisaient.

![Apparence, Changer les styles du texte : les styles au choix](../../images/story-style-menu.png)

Dans le style **Book**, les paragraphes sont justifiés et les mots longs sont coupés automatiquement, à l'aide du dictionnaire de la
**Langue** du livre (définie dans l'[onglet À propos](managing-books.md#the-about-tab)). La césure est effectuée par le navigateur ;
pour quelques langues rares, il n'a pas de dictionnaire et le texte n'est tout simplement pas coupé.

Les livres pour lesquels l'ancien commutateur *Change Styles For Text* était activé continuent d'afficher le style Book jusqu'à ce que vous choisissiez une autre entrée.

<a id="highlighting-generated-text"></a>

## Surligner le texte généré

Le menu des paramètres (⚙) propose aussi l'option à cocher **Surligner le texte généré**. Tant qu'elle est activée, les mots écrits par un modèle sont
surlignés dans toutes les parties, de sorte que ce que vous avez ajouté ou réécrit ressort. Marginalia suit le texte à travers les
[versions de la partie](version-history.md) : chaque version est superposée à la précédente, et les mots qu'elles ont en commun conservent
leur auteur, si bien qu'une phrase que vous avez saisie dans un texte généré reste la vôtre, quel que soit le nombre de fois où le modèle réécrit le reste. Une partie
que vous n'avez jamais modifiée est surlignée en entier ; une partie que vous avez écrite vous-même n'a rien de surligné. Ce qu'un agent a écrit compte comme
écrit par le modèle. Ce réglage n'est pas enregistré : il est de nouveau désactivé à la prochaine ouverture de la page.

Une partie dont l'[historique est désactivé](version-history.md) n'a pas de versions à suivre : elle est comparée au texte que le modèle a généré
en premier. Le surlignage fonctionne aussi sur [téléphone](../phone.md).

Le même décompte donne la proportion : l'onglet **Info** du livre propose **Paternité de la branche** avec un bouton **Calculer**, qui indique
quel pourcentage des mots de la branche active vous avez écrit et combien un modèle en a généré, et
[l'export](export.md) peut terminer le fichier par une déclaration à ce sujet.

![Texte généré surligné et menu des paramètres](../../images/highlight-generated.png)

<a id="commands"></a>

## Commandes

À côté du menu situé sous l'histoire se trouve une **ligne de commande** : saisissez `/` pour voir les commandes, choisissez-en une et appuyez sur **Enter**
(ou sur le bouton de lecture) pour l'exécuter. Ce qu'une commande renvoie s'affiche dans une petite fenêtre au-dessus de la ligne. Voir
[Commandes](../commands/index.md) pour savoir comment écrire les arguments, ce qu'affiche l'aide et comment arrêter une commande qui prend un
certain temps. Pour l'instant, la ligne de commande n'existe que dans l'onglet histoire de la disposition pour ordinateur.
<a id="search-and-replace"></a>

## Rechercher et remplacer

Le menu des paramètres (⚙) propose aussi **Effacer l'historique du livre** et **Vider la corbeille de l'historique**, voir [Historique des versions](version-history.md#deleting-versions).

Le menu des paramètres (⚙) propose également **Rechercher et remplacer**, qui change un mot, un nom ou une phrase dans toute l'histoire en une seule fois. La fenêtre comporte un champ **Rechercher** et un champ **Remplacer par**, ainsi que ces options :

![Le menu des paramètres avec Rechercher et remplacer](../../images/story-settings-menu.png)

![La fenêtre Rechercher et remplacer avec un texte saisi](../../images/search-replace-dialog.png)

| Option | Par défaut | Signification |
|---|---|---|
| **Rechercher par expression régulière** | désactivée | Le texte recherché est une [expression régulière](../regular-expressions.md) et le remplacement peut utiliser ses groupes (`$1`). Sinon, le texte est recherché tel qu'il a été saisi. |
| **Respecter la casse** | activée | Un texte n'est trouvé que dans la casse où vous l'avez saisi (*John* ne trouve pas *john*). Désactivée : la casse n'a pas d'importance. Verrouillée tant que **Rechercher par expression régulière** est activée. |
| **Rechercher dans les résumés** | activée | Les [résumés](summaries.md) sont eux aussi recherchés et modifiés. |
| **Rechercher dans toutes les branches** | désactivée | Toutes les [branches](branches-and-story-tree.md) sont parcourues ; sinon, seule la branche active l'est. |
| **Revalider tous les résumés** | activée | Après le remplacement, chaque [résumé](summaries.md) du livre est de nouveau valide, voir ci-dessous. |

Avec une expression régulière, la casse est toujours prise telle qu'elle est saisie ; commencez-la par `(?i)` pour l'ignorer. Appuyez sur **Rechercher** (le bouton à droite des champs ; sur téléphone, en dessous). La barre de progression montre l'avancement et **Arrêter**, à côté, interrompt la recherche. Une recherche ne modifie rien.

Le tableau liste chaque partie de l'histoire et chaque résumé qui contient une occurrence, avec son type et son identifiant. Ouvrez une ligne pour voir les occurrences qu'elle contient : le texte autour de l'occurrence tel qu'il est, et tel qu'il sera après le remplacement. Une occurrence ou un remplacement trop long pour être affiché est écrit *[texte recherché]* ou *[texte de remplacement]*.

![Les occurrences d'une recherche, la première partie étant ouverte](../../images/search-replace-found.png)

Appuyer sur **Enter** dans le champ **Rechercher** ou **Remplacer par** revient à appuyer sur **Rechercher**.

Quand la recherche est terminée, les champs et les options sont verrouillés et le bouton **Remplacer** est activé. **Rechercher à nouveau** oublie ce qui a été trouvé et déverrouille la fenêtre, ce qui vous permet de modifier la recherche. **Remplacer** modifie l'histoire : la fenêtre est entièrement figée (même **Arrêter** ne fonctionne plus) jusqu'à la fin de l'opération, puis elle est de nouveau vide. Les parties remplacées sont marquées comme modifiées, comme si vous les aviez modifiées vous-même.

Un remplacement dans le texte que décrit un [résumé](summaries.md#when-summaries-become-outdated) rendrait ce résumé obsolète. Lorsque **Revalider tous les résumés** est activée, Marginalia recalcule la valeur de contrôle de chaque résumé du livre (y compris ceux de toutes les branches, ceux que le remplacement n'a pas touchés et ceux qui étaient déjà obsolètes), si bien que tous sont valides ensuite. Cela rend aussi valide un résumé obsolète sans que son texte soit examiné ; utilisez donc cette option quand vous savez que les résumés disent toujours la bonne chose.

Quand l'option est désactivée, seuls les résumés couverts par la recherche sont mis à jour. Ceux qu'elle ne couvre pas (les résumés des branches non parcourues, qui partagent leurs premières parties avec la branche active, ou bien tous les résumés lorsque les résumés ne sont pas recherchés) deviennent obsolètes. S'il y en a, Marginalia vous indique combien et vous demande si vous voulez continuer. Un résumé déjà obsolète le reste.

![L'avertissement sur les résumés qui deviendraient obsolètes](../../images/search-replace-warning.png)

Dans la [présentation pour téléphone](../phone.md), la même fenêtre place les champs et les boutons les uns sous les autres, et le tableau n'a plus qu'une colonne qui montre le type et l'identifiant, puis, en dessous, l'occurrence et le remplacement.

L'[aperçu des résumés](summaries.md#search-and-replace-in-the-summaries) propose la même fenêtre, pour les résumés uniquement.

La même recherche et le même remplacement peuvent être lancés depuis la [ligne de commande](../commands/index.md#commands-that-come-with-marginalia) avec `/search-replace-parts` ; elle demande confirmation avant de remplacer.

<a id="importing-into-the-book"></a>

## Importer dans le livre

Le menu des paramètres (⚙) propose **Importer** (sous **Import et export**). C'est la fenêtre de l'onglet Books qui crée un nouveau livre à partir d'un fichier (voir [Gérer les livres](managing-books.md#creating-a-book)), mais pour le livre dans lequel vous vous trouvez : les parties sont **ajoutées à l'histoire** au lieu de cela. La **Source** est l'une des suivantes : l'archive zip de fichiers `.md`, un document (Word, LibreOffice, RTF, Markdown, texte brut, EPUB), le zip d'un coffre Obsidian ou le zip d'un projet Scrivener ; chacune a le même texte et les mêmes options que dans cette fenêtre (le nombre de mots par partie et le niveau de titre des chapitres), et une ligne indique ce que l'import va produire. Les conversations de SillyTavern et de LM Studio ne sont pas proposées : ce sont des arbres de branches, qui n'ont pas leur place au milieu d'une histoire.

**Placer les parties** indique où elles vont :

- **À la fin de l'histoire** : après la dernière partie de la branche active (la première partie d'un livre vide).
- **Avant une partie** ou **Après une partie** : choisissez la partie dans la liste (les numéros sont les places dans la branche active, avec le début du texte). Les parties sont placées entre deux parties : tout ce qui suivait cet emplacement, avec toutes ses branches, suit les nouvelles parties, et aucune partie n'est modifiée ni recréée. La fin de l'histoire reste où elle était (l'histoire est simplement plus longue d'autant de parties). Les résumés qui couvrent cet emplacement deviennent obsolètes, puisqu'ils décrivent l'histoire sans les nouvelles parties : la fenêtre des [résumés](summaries.md) les affiche et permet de les refaire.

![La fenêtre d'import d'un livre](../images/book-import-into.png)

Les parties d'une archive sont les fichiers classés dans l'ordre de leurs noms, les nombres contenus dans les noms étant comparés comme des nombres (`2.md` avant `10.md`), y compris dans les dossiers de l'archive. Les dossiers, les fichiers cachés (`.name`), le dossier `__MACOSX` et les fichiers qui ne sont pas des `.md` sont ignorés. Le fichier est le texte de la partie tel quel : il n'est pas envoyé au modèle et n'est pas modifié ; toutes les parties comptent comme écrites par vous.

L'import affiche une barre de progression avec le nombre de parties traitées. **Arrêter** y met fin après la partie en cours d'enregistrement : les parties déjà ajoutées restent dans l'histoire (l'import n'est pas annulé), et un message indique combien ont été importées.

<a id="after-an-import"></a>

### Après un import

Quand les parties sont dans le livre, une fenêtre **Import terminé** propose les deux choses qui facilitent l'écriture d'une longue histoire (un livre qui vient d'être importé comme nouveau livre est ouvert d'abord, et la fenêtre s'affiche devant lui). Les deux se trouvent aussi dans le menu des paramètres (⚙, **Analyse**), et peuvent donc être faites plus tard ou de nouveau :

- **Create summaries...** rédige les résumés de ce qui a été importé, voir [Créer des résumés](summaries.md#create-summaries). Faites-le en premier : un agent verrouille le livre pendant son travail.
- **Take lore notes with an agent...** lance un [agent](../agents.md) qui lit l'histoire et inscrit les personnages, les lieux, les objets et les termes qu'il y trouve comme entrées du lorebook du livre, voir [Notes de lore](../agents.md#lore-notes-of-an-imported-book).

**Pas maintenant** ferme la fenêtre sans rien faire de tout cela.

![La fenêtre après un import](../../images/import-finished.png)

Le même import dans un lorebook est décrit dans [Import et export](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Exporter l'histoire

Le menu des paramètres (⚙) propose aussi **Exporter l'histoire**, qui enregistre la branche active dans un fichier texte, Markdown, HTML, Word, PDF ou EPUB. Voir [Exporter un livre](export.md).

<a id="what-the-model-gets"></a>

## Ce que reçoit le modèle

Pour chaque nouvelle partie, Marginalia envoie :

1. Le **master template** comme message système : rôle, entrées du [lorebook](../lorebooks/index.md), point de vue, temps, style et [résumés](summaries.md). Le prompt de jailbreak du [fournisseur d'inférence](../inference-providers.md#general-settings), s'il est activé, vient en premier.
2. Les parties précédentes de la branche active, présentées comme les réponses antérieures du modèle lui-même - autant qu'il en tient dans la [limite de contexte](../protocols.md#limits), en commençant par les plus récentes. Les parties plus anciennes qui ne tiennent pas sont laissées de côté (sauf si un [résumé](summaries.md) les couvre).
3. Le **user prompt** avec les instructions pour la nouvelle partie.

*Afficher le prompt* sur n'importe quelle partie montre exactement ce qui a été envoyé. Voir [Prompts du livre](prompts.md) pour les templates.
