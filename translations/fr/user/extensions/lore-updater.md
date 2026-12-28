---
label: Mise à jour du lore
order: 31
---

# Mise à jour du lore

Les entrées de lore décrivent le monde tel qu'il était au moment où vous les avez écrites. Quand l'histoire le change (le roi meurt, la ville tombe, un secret est révélé), l'entrée n'est plus à jour, mais la modifier changerait aussi tous les autres livres qui utilisent le même lorebook. La mise à jour du lore garde plutôt des **versions** d'une entrée dans un seul livre : les tours du livre utilisent la version valable à leur place dans l'histoire, et l'entrée elle-même reste telle quelle jusqu'à ce que vous décidiez d'écrire une version dedans.

<a id="how-versions-hold"></a>

## Comment les versions s'appliquent

Une version appartient à la partie après laquelle elle s'applique. Un tour utilise la version la plus récente de la dernière partie qui le précède : une version créée à la partie 12 est donc utilisée à partir de la partie 13, et un tour écrit après la partie 8 utilise toujours l'ancien texte. Une version peut aussi s'appliquer dès le début du livre.

Les versions suivent les [branches](../books/branches-and-story-tree.md) de l'histoire : une version créée à une partie d'une autre branche ou d'un autre swipe est conservée, mais ne s'applique que tant que cette partie se trouve sur la branche active. Une régénération ou un swipe utilise les versions des parties qui précèdent la partie qu'il remplace. Une entrée sans version utilise son propre texte.

La [version courte](../lorebooks/entries.md#short-versions) d'une entrée est propre à l'entrée et n'a pas de versions ; quand le modèle ouvre l'entrée, il reçoit la version du livre.

Seul le texte de l'entrée a des versions : pour une entrée avec des [sections](../lorebooks/entries.md#sections), c'est le texte de sa première section. Le fait qu'une entrée soit utilisée ou non (son filtre, ses tags, la plage de parties) dépend toujours des paramètres propres de l'entrée, et une recherche d'autres entrées dans le contenu des entrées utilisées lit le texte propre de l'entrée.

<a id="in-the-lore-tab-of-the-book"></a>

## Dans l'onglet Lore du livre

L'[onglet Lore](../lorebooks/entries.md#entry-details) d'un livre indique, au-dessus du texte d'une entrée ouverte, si le livre en garde des versions (pour une entrée avec des sections, tant que la première section est ouverte) :

- Pour une entrée avec des versions, le champ de texte affiche la version valable à la fin de la branche active. Le modifier change la version du livre, pas l'entrée : la modification devient une version de la dernière partie de la branche (ou change la version que cette partie possède déjà). **Modifier l'entrée elle-même** fait passer le champ au texte propre de l'entrée, que tous les livres utilisent ; **Modifier la version du livre** revient en arrière.
- Pour toute autre entrée, **Garder des versions dans ce livre** commence à en garder des versions. Tant que vous ne changez pas son texte dans ce livre, les tours utilisent toujours le texte propre de l'entrée.

La page Lorebooks de l'espace de travail modifie toujours les entrées elles-mêmes.

![Une entrée avec une version dans l'onglet Lore du livre](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## L'onglet Mises à jour du lore

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Mises à jour du lore** (dans le tiroir de l'histoire sur un téléphone). Il liste les entrées dont le livre garde des versions. En ouvrir une affiche le texte propre de l'entrée et ses versions sur la branche active, la plus récente en premier ; celle que les tours utilisent actuellement est en gras. Chaque version indique sa partie, si c'est vous ou le modèle qui l'avez écrite, et la raison donnée par le modèle.

| Bouton | |
|---|---|
| **Afficher** | Le texte complet de la version (ou de l'entrée). |
| **Différence avec la version précédente** | Ce qui a changé par rapport à la version qui la précède sur cette branche (ou par rapport au texte propre de l'entrée pour la première), mot par mot. |
| **Différence avec le texte propre de l'entrée** | Ce qui a changé par rapport à l'entrée elle-même. |
| **Modifier** | Change le texte de la version. |
| **Écrire dans l'entrée** | Fait de la version le texte propre de l'entrée, pour tous les livres qui l'utilisent ; ce livre cesse d'en garder des versions. Avec l'extension [Lorebook VCS](lorebook-vcs.md) installée, le texte précédent est conservé dans l'historique de l'entrée. |
| **Supprimer** | Supprime la version. |
| **Nouvelle version ici** | Une nouvelle version qui s'applique après la dernière partie de la branche active, à partir du texte actuellement en vigueur. |
| **Ne plus garder de versions** | Supprime les versions de l'entrée dans ce livre ; les tours utilisent de nouveau le texte propre de l'entrée. |

Les versions créées sur d'autres branches se trouvent sous **On other branches**. La zone en haut de l'onglet permet de choisir une entrée du lorebook du livre (et de ses sous-lorebooks) dont on veut garder des versions.

![L'onglet Mises à jour du lore avec les versions d'une entrée](../../images/plugin-loreupdater.png)

![La différence entre une version et le texte propre de l'entrée](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Lire l'histoire

**Lire l'histoire** permet à un modèle de lire les parties qu'il n'a pas encore lues, avec les entrées de lore que ces parties ont utilisées, et de proposer de nouvelles versions des entrées que l'histoire a changées. Il écrit le nouveau texte complet d'une entrée dans le style propre de l'entrée et conserve ce qui reste vrai ; les scènes qui ne changent rien de durable (les vêtements, les humeurs, l'endroit où se tient quelqu'un) ne modifient aucune entrée. L'onglet indique combien de parties de la branche active ont été lues, ainsi que la réponse au fur et à mesure de son écriture ; **Arrêter** l'annule.

Les propositions s'ouvrent pour relecture : chacune montre la différence avec le texte qui s'appliquait auparavant, la raison donnée par le modèle et la partie. Vous pouvez modifier un texte avant de l'appliquer, et décocher ce que vous ne voulez pas. **Appliquer** enregistre les textes cochés comme versions de leurs parties. Les parties comptent comme lues dans les deux cas, de sorte que la lecture suivante continue après elles ; quand l'histoire est longue, une lecture prend autant de parties que le modèle peut en lire d'un coup, et l'onglet indique combien il en reste.

![La relecture des nouvelles versions proposées par une lecture](../../images/plugin-loreupdater-review.png)

Seules les entrées utilisées par les générations des parties sont lues : les parties que vous avez écrites vous-même, ou écrites avant que le livre n'enregistre son utilisation du lore, n'apportent aucune entrée.

**Paramètres** dans l'onglet permet de choisir le modèle et le protocole de la lecture (vide : ceux du livre) et propose **Read from the start**, qui fait repartir la prochaine lecture de la première partie. Les instructions que suit le modèle sont le **Prompt de mise à jour du lore** des paramètres de l'extension d'un livre ou d'un [dossier](../books/folders.md#where-the-settings-of-a-book-come-from) (l'onglet Prompts du livre) ; s'il est vide, c'est le prompt intégré qui est utilisé.

<a id="taking-changes-back"></a>

## Annuler des changements

Chaque changement des versions (celui que vous avez fait, celui du modèle, une version écrite dans l'entrée) est listé dans le **change log** au bas de l'onglet, et **Revert** l'annule tant que le texte est encore tel que le changement l'a laissé. Chaque lecture laisse aussi un **checkpoint** : y revenir rétablit toutes les versions du livre dans l'état où elles étaient avant cette lecture (leur état actuel est lui aussi conservé comme checkpoint).

<a id="storage"></a>

## Stockage

Les versions, le journal et l'avancement de la lecture du modèle sont conservés avec le livre (et font partie de ses sauvegardes) ; les checkpoints sont des fichiers du livre.
