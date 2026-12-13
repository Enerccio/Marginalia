---
label: Mise à jour du lore
order: 31
---

# Mise à jour du lore

Les entrées de lore décrivent le monde tel qu'il était au moment où vous les avez écrites. Quand l'histoire le change (le roi meurt, la ville tombe, un secret est révélé), l'entrée n'est plus à jour, mais la modifier changerait aussi tous les autres livres qui utilisent le même lorebook. La mise à jour du lore (Lore Updater) conserve plutôt des **versions** d'une entrée dans un seul livre : les tours du livre utilisent la version valable à leur place dans l'histoire, et l'entrée elle-même reste telle quelle jusqu'à ce que vous décidiez d'y écrire une version.

<a id="how-versions-hold"></a>

## Comment les versions s'appliquent

Une version appartient à la partie après laquelle elle s'applique. Un tour utilise la version la plus récente de la dernière partie qui le précède : une version créée à la partie 12 est donc utilisée à partir de la partie 13, et un tour écrit après la partie 8 utilise toujours l'ancien texte. Une version peut aussi s'appliquer dès le début du livre.

Les versions suivent les [branches](../books/branches-and-story-tree.md) de l'histoire : une version créée à une partie d'une autre branche ou d'un autre swipe est conservée, mais ne s'applique que tant que cette partie se trouve sur la branche active. Une régénération ou un swipe utilise les versions des parties qui précèdent celle qu'il remplace. Une entrée sans version utilise son propre texte.

Seul le texte de l'entrée a des versions. Le fait qu'une entrée soit utilisée ou non (son filtre, ses étiquettes, la plage de parties) dépend toujours des réglages propres à l'entrée, et une recherche d'autres entrées dans le contenu des entrées utilisées lit le texte propre de l'entrée.

<a id="in-the-lore-tab-of-the-book"></a>

## Dans l'onglet Lore du livre

L'[onglet Lore](../lorebooks/entries.md#entry-details) d'un livre indique, au-dessus du texte d'une entrée ouverte, si le livre en conserve des versions :

- Pour une entrée qui a des versions, le champ de texte affiche la version qui s'applique à la fin de la branche active. La modifier change la version du livre, pas l'entrée : la modification devient une version de la dernière partie de la branche (ou change la version que cette partie possède déjà). **Modifier l'entrée elle-même** fait passer le champ au texte propre de l'entrée, que tous les livres utilisent ; **Modifier la version du livre** revient en arrière.
- Pour toute autre entrée, **Conserver les versions dans ce livre** commence à en conserver des versions. Tant que vous ne modifiez pas son texte dans ce livre, les tours continuent d'utiliser le texte propre de l'entrée.

La page Lorebooks de l'espace de travail modifie toujours les entrées elles-mêmes.

<a id="the-lore-updates-tab"></a>

## L'onglet Mises à jour du lore

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) gagne un onglet **Mises à jour du lore** (dans le tiroir de l'histoire sur un téléphone). Il liste les entrées dont le livre conserve des versions. En ouvrir une affiche le texte propre de l'entrée et ses versions sur la branche active, de la plus récente à la plus ancienne ; celle que les tours utilisent actuellement est en gras. Chaque version indique sa partie, si c'est vous ou le modèle qui l'avez écrite, et la raison donnée par le modèle.

| Bouton | |
|---|---|
| **Afficher** | Le texte complet de la version (ou de l'entrée). |
| **Différence avec la version précédente** | Ce qui a changé par rapport à la version qui la précède sur cette branche (ou par rapport au texte propre de l'entrée pour la première), mot à mot. |
| **Différence avec le texte propre de l'entrée** | Ce qui a changé par rapport à l'entrée elle-même. |
| **Modifier** | Change le texte de la version. |
| **Écrire dans l'entrée** | Fait de la version le texte propre de l'entrée, pour tous les livres qui l'utilisent ; ce livre cesse d'en conserver des versions. Si l'extension [Lorebook VCS](lorebook-vcs.md) est installée, le texte précédent est conservé dans l'historique de l'entrée. |
| **Supprimer** | Supprime la version. |
| **Nouvelle version ici** | Une nouvelle version qui s'applique après la dernière partie de la branche active, à partir du texte qui s'applique actuellement. |
| **Arrêter de conserver les versions** | Supprime les versions de l'entrée dans ce livre ; les tours utilisent de nouveau le texte propre de l'entrée. |

Les versions créées sur d'autres branches se trouvent sous **Sur d'autres branches**. La zone en haut de l'onglet permet de choisir une entrée du lorebook du livre (et de ses sous-lorebooks) dont conserver des versions.

<a id="reading-the-story"></a>

## Lire l'histoire

**Lire l'histoire** permet à un modèle de lire les parties qu'il n'a pas encore lues, avec les entrées de lore que ces parties ont utilisées, et de proposer de nouvelles versions des entrées que l'histoire a changées. Il écrit le nouveau texte complet d'une entrée dans le style propre à l'entrée et garde ce qui reste vrai ; les scènes qui ne changent rien de durable (vêtements, humeurs, position de quelqu'un) ne modifient aucune entrée. L'onglet indique combien de parties de la branche active ont été lues, ainsi que la réponse pendant qu'elle s'écrit ; **Arrêter** l'annule.

Les propositions s'ouvrent pour relecture : chacune montre la différence avec le texte qui s'appliquait auparavant, la raison donnée par le modèle et la partie. Vous pouvez modifier un texte avant de l'appliquer, et décocher ce que vous ne voulez pas. **Appliquer** enregistre les textes cochés comme versions de leurs parties. Les parties comptent comme lues dans les deux cas, de sorte que la lecture suivante reprend après elles ; quand l'histoire est longue, une lecture prend autant de parties que le modèle peut en lire d'un coup, et l'onglet indique combien il en reste.

Seules les entrées utilisées par les générations des parties sont lues : les parties que vous avez écrites vous-même, ou écrites avant que le livre n'enregistre son utilisation du lore, n'apportent aucune entrée.

**Réglages** dans l'onglet permet de choisir le modèle et le protocole de la lecture (vide : ceux du livre) et propose **Relire depuis le début**, qui fait recommencer la prochaine lecture à la première partie. Les instructions que suit le modèle sont celles du **Lore update prompt** dans les réglages d'extension d'un livre ou d'un [dossier](../books/folders.md#where-the-settings-of-a-book-come-from) (l'onglet Prompts du livre) ; si ce champ est vide, l'instruction intégrée est utilisée.

<a id="taking-changes-back"></a>

## Revenir en arrière

Chaque changement des versions (un changement de votre part, du modèle, ou une version écrite dans l'entrée) figure dans le **journal des modifications** au bas de l'onglet, et **Annuler** le défait tant que le texte est encore tel que ce changement l'a laissé. Chaque lecture laisse aussi un **point de contrôle** : y revenir ramène toutes les versions du livre à ce qu'elles étaient avant cette lecture (ce qu'elles sont actuellement est également conservé comme point de contrôle).

<a id="storage"></a>

## Stockage

Les versions, le journal et l'avancement de la lecture du modèle sont conservés avec le livre (et font partie de ses sauvegardes) ; les points de contrôle sont des fichiers du livre.
