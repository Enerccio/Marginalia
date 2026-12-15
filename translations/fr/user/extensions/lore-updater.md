---
label: Lore Updater
order: 31
---

# Lore Updater

Les entrées de lore décrivent le monde tel qu'il était quand vous les avez écrites. Quand l'histoire le change - le roi meurt, la ville tombe,
un secret est révélé - l'entrée est périmée, mais la modifier changerait tous les autres livres qui utilisent le même
lorebook. Le Lore Updater conserve à la place des **versions** d'une entrée dans un seul livre : les tours du livre utilisent la version qui
est valable à leur place dans l'histoire, et l'entrée elle-même reste telle quelle jusqu'à ce que vous décidiez d'y écrire une version.

<a id="how-versions-hold"></a>

## Comment les versions s'appliquent

Une version appartient à la partie après laquelle elle est valable. Un tour utilise la version la plus récente de la dernière partie qui le précède : une
version créée à la partie 12 est donc utilisée à partir de la partie 13, et un tour écrit après la partie 8 utilise encore l'ancien texte. Une version
peut aussi être valable dès le début du livre.

Les versions suivent les [branches](../books/branches-and-story-tree.md) de l'histoire : une version créée à une partie d'une autre
branche ou d'un autre swipe est conservée, mais n'est valable que tant que cette partie est sur la branche active. Une régénération ou un swipe utilise
les versions des parties qui précèdent la partie qu'il remplace. Une entrée sans version utilise son propre texte.

Seul le texte de l'entrée a des versions. Que l'entrée soit utilisée ou non (son filtre, ses tags, la plage de parties) dépend toujours des réglages propres à l'entrée, et une recherche, dans le contenu des entrées utilisées, d'autres entrées lit le texte propre de l'entrée.

<a id="in-the-lore-tab-of-the-book"></a>

## Dans l'onglet Lore du livre

L'[onglet Lore](../lorebooks/entries.md#entry-details) d'un livre indique, au-dessus du texte d'une entrée ouverte, si le livre
en conserve des versions :

- Pour une entrée avec des versions, le champ de texte montre la version valable à la fin de la branche active. La modifier
  change la version du livre, pas l'entrée : la modification devient une version de la dernière partie de la branche (ou change la
  version que cette partie a déjà). **Edit the entry itself** fait passer le champ au texte propre de l'entrée, que tous les livres
  utilisent ; **Edit the book's version** revient en arrière.
- Pour toute autre entrée, **Keep versions in this book** commence à en conserver des versions. Tant que vous ne changez pas son texte dans ce
  livre, les tours utilisent toujours le texte propre de l'entrée.

La page Lorebooks de l'espace de travail modifie toujours les entrées elles-mêmes.

![Une entrée avec une version dans l'onglet Lore du livre](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## L'onglet Lore updates

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Lore updates** (dans le tiroir de l'histoire
sur un téléphone). Il liste les entrées dont le livre conserve des versions. En ouvrir une montre le texte propre de l'entrée et ses versions
sur la branche active, la plus récente d'abord ; celle que les tours utilisent actuellement est en gras. Chaque version indique sa partie, si c'est
vous ou le modèle qui l'avez écrite, et la raison donnée par le modèle.

| Bouton | |
|---|---|
| **Show** | Le texte complet de la version (ou de l'entrée). |
| **Difference from the previous version** | Ce qui a changé par rapport à la version précédente sur cette branche (ou au texte propre de l'entrée pour la première), mot à mot. |
| **Difference from the entry's own text** | Ce qui a changé par rapport à l'entrée elle-même. |
| **Edit** | Modifie le texte de la version. |
| **Write into the entry** | Fait de la version le texte propre de l'entrée, pour tous les livres qui l'utilisent ; ce livre cesse d'en conserver des versions. Avec l'extension [Lorebook VCS](lorebook-vcs.md) installée, le texte précédent est conservé dans l'historique de l'entrée. |
| **Delete** | Supprime la version. |
| **New version here** | Une nouvelle version, valable après la dernière partie de la branche active, à partir du texte actuellement valable. |
| **Stop keeping versions** | Supprime les versions de l'entrée dans ce livre ; les tours utilisent de nouveau le texte propre de l'entrée. |

Les versions créées sur d'autres branches se trouvent sous **On other branches**. La boîte en haut de l'onglet choisit une entrée du
lorebook du livre (et de ses sous-lorebooks) dont conserver des versions.

![L'onglet Lore updates avec les versions d'une entrée](../../images/plugin-loreupdater.png)

![La différence entre une version et le texte propre de l'entrée](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Lire l'histoire

**Read the story** permet à un modèle de lire les parties qu'il n'a pas encore lues, avec les entrées de lore que ces parties ont utilisées, et de proposer
de nouvelles versions des entrées que l'histoire a changées. Il écrit le nouveau texte complet d'une entrée dans le style propre de l'entrée et conserve
ce qui reste vrai ; les scènes qui ne changent rien de durable (vêtements, humeurs, où se tient quelqu'un) ne changent aucune entrée. L'onglet
indique combien de parties de la branche active ont été lues et affiche la réponse pendant son écriture ; **Stop** l'annule.

Les propositions s'ouvrent pour relecture : chacune montre la différence avec le texte qui était valable auparavant, la raison du modèle et la partie.
Vous pouvez modifier un texte avant de l'appliquer, et décocher ce que vous ne voulez pas. **Apply** enregistre les textes cochés comme versions
de leurs parties. Les parties comptent comme lues dans les deux cas, de sorte que la lecture suivante continue après elles ; quand l'histoire est longue, une
lecture prend autant de parties que le modèle peut en lire d'un coup, et l'onglet indique combien il en reste.

![La relecture des nouvelles versions proposées par une lecture](../../images/plugin-loreupdater-review.png)

Seules les entrées utilisées par les générations des parties sont lues : les parties que vous avez écrites vous-même, ou écrites avant que le livre n'enregistre
son utilisation du lore, n'apportent aucune entrée.

**Settings** dans l'onglet choisit le modèle et le protocole de la lecture (vide : ceux du livre) et contient **Read from
the start**, qui fait redémarrer la prochaine lecture à la première partie. Les instructions que suit le modèle sont le
**Lore update prompt** des réglages d'extension d'un livre ou d'un [dossier](../books/folders.md#where-the-settings-of-a-book-come-from)
(l'onglet Prompts du livre) ; vide, le prompt intégré est utilisé.

<a id="taking-changes-back"></a>

## Annuler des changements

Chaque changement des versions - un que vous avez fait, un que le modèle a fait, une version écrite dans l'entrée - est listé dans le
**change log** en bas de l'onglet, et **Revert** l'annule tant que le texte est encore tel que le changement l'a laissé.
Chaque lecture laisse aussi un **checkpoint** : y revenir rétablit toutes les versions du livre dans l'état où elles étaient avant
cette lecture (leur état actuel est aussi conservé comme checkpoint).

<a id="storage"></a>

## Stockage

Les versions, le journal et l'avancement de la lecture du modèle sont conservés avec le livre (et vont dans ses sauvegardes) ; les checkpoints
sont des fichiers du livre.
