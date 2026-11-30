---
label: Dossiers
order: 98
---

# Dossiers

Les dossiers classent vos livres comme les dossiers d'un disque classent des fichiers. Un dossier contient des livres et d'autres dossiers, sur autant de niveaux que vous le souhaitez,
et la liste des livres affiche un dossier à la fois. Un dossier peut aussi porter des **réglages** (langue, point de vue, temps, style,
modèles et prompts) : les livres qu'il contient, ainsi que ceux des dossiers situés en dessous, écrivent avec ces réglages, sauf s'ils ont les leurs.
C'est la principale raison d'utiliser des dossiers : définissez le style d'une série une seule fois, et chaque livre de la série en bénéficie.

![L'onglet Books avec des dossiers](../../images/books-folders.png)

<a id="moving-around"></a>

## Se déplacer

Au-dessus des livres, la liste affiche les dossiers du dossier courant, dans l'ordre des colonnes triées. Cliquez sur le **nom** d'un
dossier pour l'ouvrir. Le chemin de boutons au-dessus de la liste (`Books / Sci-fi / Expanse`) indique où vous vous trouvez ; cliquez sur l'une de ses parties
pour y revenir.

La case à cocher **Include subfolders** affiche tous les livres situés sous le dossier courant, à n'importe quelle profondeur (au niveau supérieur, il s'agit de
tous vos livres), et ajoute une colonne **Folder** indiquant l'emplacement de chacun. Le dossier courant et la case à cocher sont
mémorisés, même lorsque vous rechargez la page.

La ligne d'un dossier indique combien de livres il contient, à n'importe quelle profondeur. La ligne d'un livre indique le nombre de mots et de tokens de sa
[branche active](branches-and-story-tree.md). Les filtres **Name** et **Tags** s'appliquent aux dossiers comme aux livres
(les dossiers ont des tags, voir [Ajouter des tags aux dossiers](#tagging-folders)), dans le dossier courant, ou en dessous de lui avec *Include subfolders*.

La colonne **Last Modified** d'un dossier suit ses livres : lorsqu'un livre qu'il contient, ou qui se trouve dans un dossier en dessous, change (ou que l'une de ses parties
change), le dossier est lui aussi mis à jour. Triez sur cette colonne pour voir où vous avez écrit en dernier. Ouvrir un livre ou le déplacer ne compte pas.

<a id="what-the-buttons-do"></a>

### Ce que font les boutons

| Bouton | |
|---|---|
| **New folder** (en-tête) | Crée un dossier dans le dossier courant. Un nom ne doit pas être vide, dépasser 255 caractères ou contenir un `/`, et ne doit pas être celui d'un autre dossier au même endroit (la casse ne compte pas). |
| la roue dentée d'un dossier | Les [réglages du dossier](#folder-settings). |
| le stylo d'un dossier | Le renomme. |
| la corbeille d'un dossier | Le supprime, voir [Supprimer un dossier](#deleting-a-folder). |
| **Move to folder** (un livre) | Choisit le dossier dans lequel placer le livre. |
| l'étoile d'un livre | En fait un [favori](#favorites). |
| **Add Book**, les importations | Le nouveau livre est placé dans le **dossier courant**. Un [clone](managing-books.md#cloning-a-book) est placé à côté de son original. |

<a id="folder-settings"></a>

## Réglages d'un dossier

La roue dentée d'un dossier ouvre ses réglages (la fenêtre **Organise** a le même bouton, touche `i`) :

![Les réglages d'un dossier](../../images/folder-settings.png)

- **Name**, **Description** et **Tags**.
- **Language**, et les mêmes champs que l'onglet [Prompts](prompts.md) d'un livre : modèle principal, point de vue, temps,
  style et les prompts.
- **Versions kept per part** : le nombre de versions antérieures d'une partie que l'[historique](version-history.md#how-many-versions-are-kept)
  conserve pour les livres du dossier et des dossiers situés en dessous. Parmi toutes les limites situées au-dessus d'un livre, c'est la plus stricte qui s'applique.
- **Extension Settings**, lorsqu'une [extension](../extensions/index.md) chargée a des réglages dont les livres héritent, voir
  [Réglages des extensions](prompts.md#settings-of-extensions).
- **Phrase watch list** : les expressions recherchées dans les livres du dossier, ajoutées à celles de vos réglages et des
  dossiers situés au-dessus, voir [Surveiller des expressions](annotations.md#watching-for-phrases).

Tout est facultatif. Un champ vide est *hérité*, et le signale : le texte grisé dans le champ est la valeur héritée,
et la ligne en dessous indique d'où elle vient. Appuyez sur **Save** pour enregistrer le dossier ; le nom et la description peuvent être
modifiés à tout moment, mais une modification de la langue ou d'un réglage textuel est refusée tant qu'un agent travaille sur un livre du
dossier ou d'un dossier en dessous : le message nomme le livre, [mettez d'abord son exécution en pause ou arrêtez-la](../agents.md).

<a id="where-the-settings-of-a-book-come-from"></a>

### D'où viennent les réglages d'un livre

Pour chacun de ces réglages, un livre utilise la première de ces sources qui n'est pas vide :

1. le **livre** lui-même (ses onglets *About* et *Prompts*),
2. le **dossier** dans lequel se trouve le livre,
3. le dossier au-dessus de celui-ci, et ainsi de suite jusqu'au sommet,
4. vos **réglages utilisateur** (*Settings → Templates*, voir [Compte et réglages](../account.md)),
5. la **valeur par défaut intégrée**.

Un texte blanc compte comme non défini. Cette recherche a lieu au moment où le réglage est nécessaire (quand une partie est générée, un résumé produit, une partie
retravaillée...), rien n'est copié dans le livre quand vous le placez dans un dossier : **déplacer un livre vers un autre dossier change
sa façon d'écrire**, et modifier un réglage d'un dossier change tous les livres situés en dessous qui ne définissent pas le leur.

L'onglet [Prompts](prompts.md#inherited-settings) d'un livre le montre : sous chaque champ est indiquée la provenance de sa valeur
(*Inherited from the folder "Sci-fi"*, *Inherited from your settings* ou *Built-in default*).

<a id="language"></a>

### Langue

La zone **Language** d'un livre (onglet [About](managing-books.md#the-about-tab)) et d'un dossier peut rester vide,
ce qui signifie *hériter* : le livre prend la langue du dossier le plus proche au-dessus de lui qui en définit une, sinon l'anglais. Une zone
vide indique de quelle langue il s'agit et d'où elle vient. La zone a un bouton d'effacement ; l'effacer rétablit l'héritage (auparavant, elle
passait à l'anglais). Tout ce qui affiche ou utilise la langue d'un livre utilise celle qu'il a compte tenu de ses dossiers : la
césure du texte, l'export et le tableau [Mass Change Language](#mass-changes).

<a id="deleting-a-folder"></a>

## Supprimer un dossier

Le bouton corbeille d'un dossier demande quoi faire :

- **un dossier vide** est supprimé après une confirmation ;
- **un dossier contenant des livres ou des dossiers** propose **Move its content to the folder above** (par défaut) ou **Delete
  everything in it as well**. La seconde option demande une nouvelle confirmation, en indiquant le nombre de livres et de dossiers, et envoie les livres dans la
  [corbeille](../trash.md), d'où vous pouvez les récupérer. Le dossier supprimé lui-même n'apparaît pas dans la corbeille.

Si un dossier intérieur porte le même nom qu'un dossier du niveau supérieur, la remontée du contenu est refusée (les noms sont uniques) :
renommez d'abord l'un des deux. Un dossier contenant un livre sur lequel travaille un agent ne peut être ni supprimé ni déplacé, car les réglages de ce
livre changeraient pendant l'exécution.
<a id="organise"></a>

## Organiser

**Organise** (dans le menu **Manage** de l'en-tête de la liste) ouvre une fenêtre à deux volets, affichant chacun un dossier, pour déplacer et copier des livres et des
dossiers de l'un à l'autre sans les ouvrir un par un. À l'ouverture, le volet de gauche montre le dossier dans lequel vous étiez et le volet de
droite celui qu'il affichait la dernière fois.

![La fenêtre Organise](../../images/organise-dialog.png)

| Touche | |
|---|---|
| Left / Right / Tab | L'autre volet. |
| Up / Down | Le curseur. |
| Enter | Ouvre le dossier sous le curseur. |
| Backspace | Remonte d'un niveau. |
| Space ou Insert | Marque l'élément sous le curseur ; Shift + Up / Down marque en se déplaçant. |
| Clic sur une case à cocher | Marque ou démarque l'élément ; **Shift + clic** marque (ou démarque) tous les éléments entre celui-ci et la case cliquée précédemment. |

Une rangée de boutons en bas agit sur ce qui est **marqué** (ou, si rien ne l'est, sur ce qui se trouve sous le curseur), et
indique la touche de chacun entre crochets :

| Bouton | Touche | |
|---|---|---|
| **Copy** | `c` | Copie dans le dossier de l'*autre* volet. |
| **Move** | `m` | Déplace dans le dossier de l'autre volet. |
| **New folder** | `n` | Crée un dossier dans le dossier du volet actif. |
| **Rename** | `Shift+r` | Renomme le dossier ou le livre sous le curseur. |
| **Delete** | `Delete` | Le supprime, comme dans la liste. |
| **Folder settings** | `i` | Les [réglages](#folder-settings) du dossier sous le curseur. |
| **Mass Change Model/Protocol**, **Mass Change Language**, **Mass Rename**, **Tag books** | `p`, `l`, `Shift+n`, `t` | Les [modifications en masse](#mass-changes) pour les livres marqués, ou pour les livres du dossier du volet actif (avec leur propre option *Include subfolders*). Les volets affichent les nouveaux noms après un renommage en masse. |
| **Advanced search** | `f` | La [recherche](managing-books.md#advanced-search) dans le dossier du volet actif, avec en option *Include subfolders*. Un résultat propose **Show in folder**, qui y amène le volet et marque le livre. |
| **Show folder in the list** | `o` | Ferme la fenêtre et ouvre le dossier du volet actif dans la liste des livres. |

Quand vous fermez la fenêtre, la liste des livres est relue : ce que vous avez créé, déplacé, copié, renommé ou supprimé apparaît donc aussitôt (si le dossier
où se trouvait la liste n'existe plus, elle revient au niveau supérieur).

Les touches sont des actions des [raccourcis clavier](../account.md#keyboard-shortcuts) dans *Settings* : c'est là que vous pouvez les modifier ou
les effacer (aucune touche de fonction n'est définie par défaut, car les Mac et les navigateurs se les réservent). Les boutons affichent la touche que vous avez définie.

<a id="copying"></a>

### Copier

La **copie** d'un livre est un [clone](managing-books.md#cloning-a-book) ; la fenêtre demande s'il faut prendre uniquement la branche
actuelle. La copie d'un dossier est un nouveau dossier avec les réglages, la description et les étiquettes de l'original, ainsi que des copies de tous les livres
et dossiers qu'il contient. Une copie pouvant être longue, elle s'effectue derrière une barre de progression qu'on ne peut pas interrompre. Si elle échoue à mi-chemin, les
copies déjà faites sont conservées, chacune complète.

Un **déplacement** est immédiat et peut être annulé en redéplaçant dans l'autre sens. Un dossier ne peut pas être déplacé dans lui-même ni dans l'un de ses sous-dossiers.

<a id="when-a-name-is-taken"></a>

### Quand un nom est déjà pris

Quand la destination contient déjà un dossier du même nom, la fenêtre demande quoi faire de ce dossier, avec **Apply to all**
pour les suivants :

| Choix | |
|---|---|
| **Rename** | Le dossier reçoit un autre nom. |
| **Skip** | Il reste où il est (et n'est pas copié). |
| **Merge** | Son contenu est placé dans le dossier déjà présent ; les dossiers de même nom à l'intérieur fusionnent à leur tour. |

Les livres n'entrent jamais en conflit : leurs noms peuvent se répéter.

<a id="mass-changes"></a>

## Modifications en masse

Le menu **Manage → Mass changes** de la liste (et les boutons d'Organise) modifient de nombreux livres à la fois. **Mass Change
Model/Protocol** attribue un modèle et/ou un protocole aux livres, **Mass Change Language** une langue, **Mass Rename**
ajoute un préfixe ou un suffixe à leurs noms, y remplace un texte ou les numérote, **Mass Change Only in the Extended API**
les exclut de la liste des livres de l'API HTTP ou les y fait de nouveau figurer (dans le menu uniquement), **Tag books**
et **Tag folders** ajoutent ou retirent une étiquette. Voir [Gérer les livres](managing-books.md#tagging-many-books-at-once). Depuis la liste, ces commandes
agissent sur les livres du dossier courant, avec leur propre option **Include subfolders**.

<a id="favorites"></a>

## Favoris

L'étoile sur la ligne d'un livre en fait un **favori**. Tant que vous en avez un, le niveau supérieur affiche le dossier virtuel **Favorites**
(une étoile) avec les livres favoris de tous vos dossiers. Ce n'est qu'une vue : vous ne pouvez pas y créer de livre ni de dossier, et retirer
l'étoile enlève le livre de cette vue, pas de son dossier. Les favoris sont enregistrés dans vos réglages.

<a id="tagging-folders"></a>

## Étiqueter les dossiers

Les dossiers ont des étiquettes, comme les livres. **Manage → Mass changes → Tag folders** étiquette plusieurs dossiers à la fois. Les étiquettes d'un dossier ne
modifient pas les étiquettes de ses livres, et elles ne font pas partie d'une [sauvegarde](backups.md).

<a id="folders-and-other-features"></a>

## Les dossiers et les autres fonctions

- **Sauvegardes.** Une [sauvegarde](backups.md#backups-and-folders) retient les dossiers de son livre, et un fichier exporté peut contenir les
  réglages dont le livre hérite.
- **Agents.** Un [agent](../agents.md#agents-and-folders) écrit avec les réglages des dossiers de son livre.
- **Assistant d'aide.** Si vous l'y autorisez, l'[assistant](../administration/help-assistant.md#your-books) peut consulter vos
  livres et dossiers.
- **Téléphone.** La [présentation pour téléphone](../phone.md#books) affiche les mêmes dossiers sous forme de cartes et permet de les créer, de les renommer, de les configurer et de les supprimer ; Organise et les modifications en masse se trouvent dans le menu **⋮** de son en-tête.
- **Visionneuse.** La [visionneuse](publishing.md#folders-in-the-list) liste elle aussi les dossiers et s'ouvre dans celui que vous avez quitté.
