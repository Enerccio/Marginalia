---
label: Lore Updater
order: 31
---

# Lore Updater

Les entrées de lore décrivent le monde tel qu'il était quand vous les avez écrites. Quand l'histoire le change - le roi meurt, la ville tombe,
un secret est découvert - l'entrée est périmée, mais la modifier changerait tous les autres livres qui utilisent le même
lorebook. Le Lore Updater garde plutôt des **versions** d'une entrée dans un seul livre : les tours du livre utilisent la version qui
vaut à leur place dans l'histoire, et l'entrée elle-même reste telle quelle jusqu'à ce que vous décidiez d'y écrire une version.

<a id="how-versions-hold"></a>

## Comment les versions valent

Une version appartient à la partie après laquelle elle vaut. Un tour utilise la version la plus récente de la dernière partie qui le précède, de sorte qu'une
version faite à la partie 12 est utilisée à partir de la partie 13, et qu'un tour écrit après la partie 8 utilise encore l'ancien texte. Une version
peut aussi valoir dès le début du livre.

Les versions suivent les [branches](../books/branches-and-story-tree.md) de l'histoire : une version faite à une partie d'une autre
branche ou d'un autre swipe est conservée, mais ne vaut que tant que cette partie est sur la branche active. Une régénération ou un swipe utilise
les versions des parties qui précèdent la partie qu'il remplace. Une entrée sans version utilise son propre texte.

Seul le texte de l'entrée a des versions. Le fait qu'une entrée soit utilisée (son filtre, ses tags, la plage de parties) suit toujours
les réglages propres de l'entrée, et une recherche dans le contenu des entrées utilisées pour d'autres entrées lit le texte propre de l'entrée.

<a id="in-the-lore-tab-of-the-book"></a>

## Dans l'onglet Lore du livre

L'[onglet Lore](../lorebooks/entries.md#entry-details) d'un livre montre, au-dessus du texte d'une entrée ouverte, si le livre
en garde des versions :

- Pour une entrée avec des versions, le champ de texte montre la version qui vaut à la fin de la branche active. La modifier
  change la version du livre, pas l'entrée : la modification devient une version de la dernière partie de la branche (ou change la
  version que cette partie a déjà). **Modifier l'entrée elle-même** fait passer le champ au texte propre de l'entrée, que tous les livres
  utilisent ; **Modifier la version du livre** revient en arrière.
- Pour toute autre entrée, **Garder des versions dans ce livre** commence à en garder des versions. Tant que vous ne modifiez pas son texte dans ce
  livre, les tours utilisent toujours le texte propre de l'entrée.

La page Lorebooks de l'espace de travail modifie toujours les entrées elles-mêmes.

![Une entrée avec une version dans l'onglet Lore du livre](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## L'onglet Lore updates

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Mises à jour du lore** (dans le tiroir de l'histoire
sur un téléphone). Il liste les entrées dont le livre garde des versions. En ouvrir une montre le texte propre de l'entrée et ses versions
sur la branche active, les plus récentes d'abord ; celle que les tours utilisent maintenant est en gras. Chaque version indique sa partie, si c'est
vous ou le modèle qui l'avez écrite, et la raison du modèle.

| Bouton | |
|---|---|
| **Afficher** | Le texte entier de la version (ou de l'entrée). |
| **Différence avec la version précédente** | Ce qui a changé par rapport à la version qui la précède sur cette branche (ou au texte propre de l'entrée pour la première), mot par mot. |
| **Différence avec le texte propre de l'entrée** | Ce qui a changé par rapport à l'entrée elle-même. |
| **Modifier** | Change le texte de la version. |
| **Écrire dans l'entrée** | Fait de la version le texte propre de l'entrée, pour tous les livres qui utilisent l'entrée ; ce livre cesse d'en garder des versions. Avec l'extension [Lorebook VCS](lorebook-vcs.md) installée, le texte précédent est conservé dans l'historique de l'entrée. |
| **Supprimer** | Supprime la version. |
| **Nouvelle version ici** | Une nouvelle version qui vaut après la dernière partie de la branche active, à partir du texte qui vaut maintenant. |
| **Ne plus garder de versions** | Supprime les versions de l'entrée dans ce livre ; les tours utilisent de nouveau le texte propre de l'entrée. |

Les versions faites sur d'autres branches se trouvent sous **On other branches**. La boîte en haut de l'onglet choisit une entrée du
lorebook du livre (et de ses sous-lorebooks) dont garder des versions.

![L'onglet Lore updates avec les versions d'une entrée](../../images/plugin-loreupdater.png)

![La différence d'une version avec le texte propre de l'entrée](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Lire l'histoire

**Lire l'histoire** permet à un modèle de lire les parties qu'il n'a pas encore lues, avec les entrées de lore que ces parties ont utilisées, et de proposer
de nouvelles versions des entrées que l'histoire a changées. Il écrit le nouveau texte complet d'une entrée dans le style propre de l'entrée et garde
ce qui est toujours vrai ; les scènes qui ne changent rien de durable (vêtements, humeurs, où se tient quelqu'un) ne changent aucune entrée. L'onglet
montre combien de parties de la branche active ont été lues et la réponse à mesure qu'elle s'écrit ; **Arrêter** l'annule.

Les propositions s'ouvrent pour relecture : chacune montre la différence avec le texte qui valait avant, la raison du modèle et la partie.
Vous pouvez modifier un texte avant de l'appliquer, et décocher ce que vous ne voulez pas. **Appliquer** enregistre les textes cochés comme versions
de leurs parties. Les parties comptent comme lues dans les deux cas, de sorte que la lecture suivante continue après elles ; quand l'histoire est longue, une
lecture prend autant de parties que le modèle peut en lire d'un coup, et l'onglet dit combien il en reste.

![La relecture des nouvelles versions qu'une lecture propose](../../images/plugin-loreupdater-review.png)

Seules les entrées utilisées par les générations des parties sont lues : les parties que vous avez écrites vous-même, ou écrites avant que le livre n'enregistre son
utilisation du lore, n'apportent aucune entrée.

**Paramètres** dans l'onglet choisit le modèle et le protocole de la lecture (vide : ceux du livre) et contient **Read from
the start**, qui fait recommencer la prochaine lecture à la première partie. Les instructions que suit le modèle sont le
**Prompt de mise à jour du lore** des paramètres d'extension d'un livre ou d'un [dossier](../books/folders.md#where-the-settings-of-a-book-come-from)
(l'onglet Prompts du livre) ; vide, il utilise celui qui est intégré.

<a id="taking-changes-back"></a>

## Revenir en arrière

Chaque modification des versions - une que vous avez faite, une que le modèle a faite, une version écrite dans l'entrée - est listée dans le
**change log** en bas de l'onglet, et **Revert** l'annule tant que le texte est encore tel que la modification l'a laissé.
Chaque lecture laisse aussi un **checkpoint** : y revenir rend toutes les versions du livre à ce qu'elles étaient avant
cette lecture (ce qu'elles sont maintenant est conservé aussi comme checkpoint).

<a id="storage"></a>

## Stockage

Les versions, le journal et l'avancement de la lecture du modèle sont conservés avec le livre (et vont dans ses sauvegardes) ; les checkpoints
sont des fichiers du livre.
