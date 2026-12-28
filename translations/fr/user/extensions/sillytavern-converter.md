---
label: Convertisseur
order: 16
---

# Convertisseur

!!!
Cette extension s'appelait *SillyTavern Converter* avant la version 1.6.0. Seul le nom a changé ; ses fichiers, les données enregistrées avec vos livres et les mises en page sauvegardées sont les mêmes.
!!!

Réécrivez une discussion de jeu de rôle [SillyTavern](https://github.com/SillyTavern/SillyTavern) sous forme d'histoire, tour par tour : chargez la
discussion (ou une conversation [LM Studio](https://lmstudio.ai)) dans un livre, laissez le modèle la découper en *détails de tour* à partir de la discussion et du lore du livre, puis placez chaque tour
dans le nouveau formulaire de tour de l'histoire en un clic.

La source n'a pas besoin d'être une discussion : le convertisseur peut aussi prendre les parties d'un autre de vos livres (depuis un fichier de sauvegarde ou
le livre lui-même) et vous donner leurs instructions une par une, pour [réécrire un livre](#redrafting-a-book).

Pour créer directement un livre à partir d'une discussion (chaque message, ou chaque paire utilisateur-assistant, une partie), voyez
[Importer depuis SillyTavern](../books/managing-books.md#importing-from-sillytavern). Le convertisseur sert à l'inverse : vous gardez la
discussion à côté de vous et vous réécrivez l'histoire, avec le modèle, à partir d'instructions tirées de la discussion.

!!!
Le Convertisseur fonctionne aussi dans la [mise en page pour téléphone](../phone.md#extensions), voir [Sur un téléphone](#on-a-phone).
!!!

<a id="the-converter-tab"></a>

## L'onglet Convertisseur

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Convertisseur** (en petits caractères, et l'onglet défile
quand la barre latérale est basse). Au-dessus de ses deux listes se trouve la section **Convertir en détails de tour**, fermée tant que vous ne l'ouvrez pas, afin que
les listes aient la place. Elle contient :

| | |
|---|---|
| **Modèle** et **Protocole** | Ce avec quoi la baguette fonctionne. Ils commencent par le modèle et le protocole du livre ; le choix est conservé avec le livre. |
| **De**, **À** | La plage de messages sur laquelle travaille la baguette. Saisissez les numéros, cliquez dans la discussion, ou utilisez **Tout**. |
| Nombre de tokens | Combien de tokens la requête représente : les messages de la plage plus le prompt et le lore (comptés une seule fois). Servez-vous-en pour garder la plage dans le contexte du modèle. |
| **Convertir la plage** | La baguette : demande au modèle les détails de tour de la plage. Elle devient **Arrêter** pendant que le modèle travaille. |
| Bouton crayon | Modifie le prompt de la baguette (variables `{{backgroundLore}}`, `{{chat}}`, `{{firstMessage}}`, `{{lastMessage}}`, `{{previousTurn}}`), avec un bouton **Par défaut**. |
| **Aligner sur les tours** | Déplace la plage sur les limites des tours, voir ci-dessous. Conservé avec le livre. |
| **Mode automatique** | Affiche les commandes qui convertissent toute la plage par lots, voir ci-dessous. |

<a id="align-to-turns"></a>

### Aligner sur les tours

Un tour de l'histoire est constitué des messages de l'utilisateur (les instructions) suivis du message du personnage. Quand **Aligner sur les
tours** est coché, chaque plage que vous choisissez (en cliquant, en saisissant les numéros ou avec **Tout**) est déplacée sur les limites des tours :
le début recule jusqu'au premier message de son tour, et la fin recule jusqu'au dernier message du personnage qui la précède,
de sorte que la plage ne se termine jamais sur un message de l'utilisateur appartenant au tour suivant. La fin de la discussion reste où elle est. Une
plage située entièrement dans les messages de l'utilisateur avant une réponse est étendue vers l'avant jusqu'à cette réponse.

<a id="auto-mode"></a>

### Mode automatique

Le **Mode automatique** affiche une ligne avec **Messages par lot**, le bouton **Convertir par lots** et le nombre de requêtes que cela représente,
avec les tokens qu'elles demandent en tout. Le bouton découpe la plage actuelle en lots de ce nombre de messages et les envoie
au modèle l'un après l'autre (après confirmation), comme le fait la baguette pour une seule plage. Avec **Aligner sur les tours**, chaque
lot se termine à la fin d'un tour (le dernier message du personnage dans la limite de taille, ou la fin du tour quand celui-ci est plus long
que cette taille), de sorte qu'aucun tour n'est coupé en deux ; sans cette option, les lots sont coupés exactement au nombre indiqué, et un tour situé à la limite
peut être scindé en deux.

Pendant l'exécution, la discussion montre le lot en cours, la ligne d'état indique quel lot sur combien, et le bouton devient
**Arrêter**. Les détails de tour de chaque lot sont enregistrés dès qu'il est terminé, comme avec la baguette (les tours qui touchent la plage
et que vous n'avez pas cochés sont remplacés). Quand tous les lots sont terminés, la plage est comme vous l'aviez laissée et l'onglet **Détails de tour**
s'ouvre. Un lot dont la réponse est inutilisable (vide, ou ne correspondant pas à ce qui était demandé) est renvoyé, jusqu'à trois essais au total. Quand vous arrêtez, ou qu'un lot échoue encore, la notification en donne la raison et la plage correspond à ce qui reste, ce qui vous permet de poursuivre à partir de là.

<a id="what-a-range-continues-from"></a>

### Ce que poursuit une plage

Le prompt indique au modèle les détails du dernier tour qui se termine avant la plage (le décor de la scène, le personnage de point de vue, les personnages présents
et les instructions, dans `{{previousTurn}}`), de sorte que les tours de la plage restent dans la même scène jusqu'à
ce que la discussion la change. Le personnage de point de vue est choisi pour chaque tour d'après ses messages : celui dont ils racontent les pensées. C'est ainsi qu'un lot du mode automatique prolonge celui qui le précède : les détails de tour d'un
lot sont enregistrés avant l'envoi du suivant. Quand aucun tour ne précède la plage, cette partie du prompt est omise.

<a id="the-chat"></a>

## La discussion

Téléversez le fichier `.jsonl` d'une discussion (dans SillyTavern, il se trouve dans `data/<user>/chats/<character>/`, ou exportez-le depuis la
discussion), ou une conversation de LM Studio (`<number>.conversation.json` dans le dossier `.lmstudio/conversations` de votre dossier personnel). Les
deux se distinguent à ce que contient le fichier. La discussion ne doit pas avoir de branches : pour chaque message, c'est le swipe qui était affiché qui est lu (dans LM Studio, la version
qui était affichée), et les messages système masqués ainsi que les messages vides sont écartés ; le prompt système d'une conversation LM Studio, sa réflexion
et les appels d'outils ne sont pas des messages de la discussion. Si votre discussion a des branches, importez d'abord celle que vous voulez réécrire (voir
[Importer depuis SillyTavern](../books/managing-books.md#importing-from-sillytavern) pour réunir des branches en un arbre).

L'onglet **Discussion** est un tableau des messages : une case à cocher, le numéro et le message, avec le nom de celui qui parle en gras au-dessus du
texte (les messages de l'utilisateur sont marqués par `»`).

- Cochez la case d'un message que vous avez traité, pour voir ce qu'il reste. Le bouton à double flèche
  au-dessus du tableau fait défiler jusqu'au prochain message non coché (après celui que vous avez coché ou cliqué en dernier, en repartant du
  haut à la fin).
- **Cliquez** sur un message pour en faire la plage, **Maj+clic** sur un autre pour étendre la plage jusqu'à lui. La plage est
  mise en évidence et le nombre de tokens suit.
- **Renommer des noms** donne d'autres noms aux personnages, voir ci-dessous.
- Le bouton avec la croix au-dessus du tableau retire la discussion et les détails de tour du livre (après confirmation).

![L'onglet Convertisseur avec une discussion et la plage choisie](../../images/plugin-stconverter-chat.png)

<a id="rename-names"></a>

### Renommer des noms

Quand les personnages ont dans votre histoire d'autres noms que dans la discussion (par exemple parce que vous les avez changés en
[important le lore](../lorebooks/import-export.md#renaming-characters)), appuyez sur **Renommer des noms** au-dessus des messages. Chaque ligne comporte un ancien nom,
choisi dans la liste (qui parle dans la discussion, et les personnages des détails de tour) ou saisi, et son nouveau nom. **Enregistrer** change les noms
immédiatement dans les messages et dans les détails de tour que vous avez, y compris ceux qui sont cochés, et le modèle reçoit les messages avec les nouveaux noms ; rien
n'a besoin d'être téléversé ou converti de nouveau.

- Un ancien nom est remplacé partout où il figure comme mot entier, quelle que soit la casse. Ajoutez une ligne pour chaque forme utilisée par la discussion (*Alice Liddell* et *Alice*).
- **Ajouter les renommages du lorebook** ajoute les renommages faits lors de l'import du lore du livre. Le bouton est présent quand le lorebook du
  livre (ou l'un de ses sous-lorebooks) contient les entrées que l'import crée avec **Informer le modèle des renommages**.
- Les anciens noms sont toujours ceux du fichier, qui reste tel quel : modifiez une ligne pour donner à un personnage un autre nom, supprimez-la pour retrouver
  l'ancien nom.

Les renommages sont conservés avec le livre, y compris pour la prochaine discussion que vous chargerez. Ils fonctionnent de la même façon pour les parties d'un livre.
<a id="turn-details"></a>

## Détails de tour

Utilisez la baguette et l'onglet **Détails de tour** s'ouvre avec ce que le modèle a préparé, dans l'ordre de la discussion. Une ligne est un tour :
les messages dont il est fait et, dans un seul élément, le cadre de la scène, le personnage point de vue, les personnages présents et
les instructions, chacun sous une ligne en gras portant son nom.
Le modèle a pour consigne de couvrir chaque message de la plage exactement une fois ; les numéros en dehors de la plage sont ramenés à celle-ci.

- **Cliquez sur une ligne** pour ouvrir le formulaire de *nouveau tour* de l'histoire et y copier les quatre champs du tour. Modifiez ce que
  vous voulez et lancez la génération. (La case à cocher d'une ligne et son bouton de suppression n'ouvrent pas le formulaire.)
- Cochez la case d'un tour que vous avez utilisé ; la double flèche mène au tour suivant non coché.
- Le bouton de fusion d'un tour **le fusionne avec le suivant** : un formulaire s'ouvre avec les détails des deux déjà réunis (les cadres
  de scène et les instructions l'un sous l'autre, les personnages présents des deux, le personnage point de vue du premier ; quand
  le second tour en a un autre, le formulaire l'indique). Modifiez ce qui ne convient pas et appuyez sur **Fusionner**
  (ou sur <kbd>Ctrl/Cmd+Enter</kbd>) : les deux lignes n'en font plus qu'une, qui couvre les messages des deux, cochée seulement si les deux l'étaient.
- Les flèches d'un tour **le montent ou le descendent** dans la liste, pour écrire les tours dans un autre ordre que celui de la discussion (un tour
  garde les messages qu'il couvre). Les tours issus des parties d'un livre ne peuvent pas être déplacés : leur ordre est celui des parties.
- Relancer la baguette sur une plage **remplace** les tours précédents qui touchent cette plage, sauf les tours cochés ; les nouveaux
  tours se placent dans l'ordre de la discussion et l'ordre que vous avez créé en déplaçant des tours est conservé.
- **Recommencer** supprime tous les détails de tour, y compris ceux qui sont cochés (après confirmation), et choisit toute la discussion comme plage, pour la convertir
  à nouveau, par exemple avec un autre prompt ou un autre modèle. La discussion avec ses cases cochées, les renommages, le prompt et le modèle sont conservés.

![Les détails de tour préparés par le modèle](../../images/plugin-stconverter-turns.png)

<a id="redrafting-a-book"></a>

## Réécrire un livre

Pour réécrire un livre, partie par partie, chargez l'ancien comme source. L'onglet affiche **Téléverser une discussion**, **Charger une sauvegarde** et
**Choisir un livre** tant qu'il n'a pas de source :

- **Choisir un livre** ouvre la liste de vos livres (sauf celui dans lequel vous êtes). Les parties de la branche sur laquelle se trouve le livre sont chargées,
  de la première partie jusqu'à celle où en est le livre maintenant.
- **Charger une sauvegarde** prend un fichier de sauvegarde d'un livre : le JSON, le `.zip` avec les images, ou un fichier que vous avez téléchargé depuis les
  [sauvegardes](../books/backups.md) d'un livre. La sauvegarde est seulement lue, rien n'est restauré. La branche est celle sur laquelle le livre
  se trouvait au moment de la sauvegarde.

De chaque partie, le convertisseur ne garde que les instructions, le cadre de la scène, le personnage point de vue, les personnages présents et le texte de la partie,
et rien d'autre (ni résumés, ni lorebook, ni raisonnement, ni images, ni autres branches, ni réglages), si bien qu'un long livre reste léger.
Un livre sans parties ne charge rien, et une sauvegarde dont les parties ne remontent pas jusqu'à la première partie est refusée comme endommagée.

L'onglet a alors deux listes, comme avec une discussion mais sans la baguette (le livre a déjà ses instructions, la section **Convert
to turn details** n'est donc pas là) :

- **Parties** est le texte de chaque partie, avec la même case à cocher et la flèche vers la partie suivante non cochée. Lisez l'ancien texte à côté
  de l'histoire que vous écrivez.
- **Détails de tour** a une ligne par partie, avec son cadre de scène, son personnage point de vue, ses personnages présents et ses instructions.
  **Cliquez sur une ligne** pour les placer dans le formulaire de nouveau tour de l'histoire, comme avec une discussion, et générer la nouvelle partie. Cochez les
  tours que vous avez faits. Deux tours peuvent être **fusionnés** comme avec une discussion (le bouton de fusion du premier), pour écrire deux parties
  de l'ancien livre en une seule ; les tours fusionnés sont conservés avec le livre.

Une seule source est conservée avec un livre. Pour en charger une autre, retirez la source actuelle avec la croix (après confirmation) ; cela
fait aussi oublier les cases cochées sur elle.

<a id="on-a-phone"></a>

## Sur un téléphone

Dans la disposition pour téléphone, l'onglet **Convertisseur** se trouve dans le tiroir de l'histoire, à côté du plan et des autres onglets d'extensions (ouvrez le
tiroir avec le bouton en haut à gauche de l'histoire). Tout ce qui précède fonctionne de la même façon, avec ces différences :

- Il n'y a pas de touche Maj, donc la **plage se choisit en deux touchers** : touchez un message pour commencer la plage, touchez-en un autre pour la terminer (la plage va
  de l'un à l'autre, dans n'importe quel ordre) ; le toucher suivant commence une nouvelle plage. Vous pouvez aussi saisir **Du** et **Au**, ou utiliser **Toutes**.
- Les détails de tour n'ont pas de colonne pour les numéros des messages : ils forment la première ligne de chaque tour (**Msgs**).
- **Touchez un tour** : le tiroir se ferme et le formulaire de nouveau tour de l'histoire s'ouvre avec les quatre champs remplis.
- L'onglet est plus facile à utiliser en mode paysage ; les boîtes de dialogue (le prompt de la baguette, le choix d'un livre) s'adaptent à l'écran.

<a id="storage"></a>

## Stockage

Le fichier téléversé est stocké comme une [ressource](../resources.md) à vous (une discussion SillyTavern peut peser plusieurs mégaoctets, avec tout
ce que SillyTavern ajoute aux messages), liée au livre. Les parties d'un livre sont stockées de la même façon, sous la forme d'un petit fichier JSON
(`<book name>.redraft.json`) contenant les instructions et le texte ; le livre ne garde que les cases cochées. Les cases cochées, les détails de tour, les renommages, le modèle et le prompt sont stockés dans
les attributs du livre, ils se trouvent donc dans les [sauvegardes du livre](../books/backups.md) et dans ses copies.

!!!warning
Le fichier de la discussion ne figure pas dans les sauvegardes du livre, et une copie d'un livre pointe vers le même fichier. Après une restauration, les cases cochées et les détails de
tour sont là, mais le convertisseur redemande la discussion (téléversez le même fichier ; cela remplace les détails de tour
et les cases cochées). Il en va de même pour les parties d'un livre : chargez de nouveau le livre ou la sauvegarde et cochez à nouveau. Retirer la source
avec la croix supprime la ressource.
!!!
