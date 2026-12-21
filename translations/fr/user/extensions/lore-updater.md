---
label: Mise à jour du lore
order: 31
---

# Mise à jour du lore

Les entrées de lore décrivent le monde tel qu'il était quand vous les avez écrites. Quand l'histoire le fait changer - le roi meurt, la ville tombe,
un secret est révélé - l'entrée est dépassée, mais la modifier changerait aussi tous les autres livres qui utilisent le même
lorebook. La mise à jour du lore garde plutôt des **versions** d'une entrée dans un seul livre : les tours de ce livre utilisent la version qui
vaut à leur place dans l'histoire, et l'entrée elle-même reste telle quelle tant que vous ne décidez pas d'y écrire une version.

<a id="how-versions-hold"></a>

## Quand une version s'applique

Une version se rattache à la partie après laquelle elle s'applique. Un tour utilise la version la plus récente de la dernière partie qui le précède : une
version créée à la partie 12 sert donc à partir de la partie 13, et un tour écrit après la partie 8 utilise encore le texte plus ancien. Une version
peut aussi s'appliquer dès le début du livre.

Les versions suivent les [branches](../books/branches-and-story-tree.md) de l'histoire : une version créée à une partie d'une autre
branche ou d'un autre swipe est conservée, mais ne s'applique que lorsque cette partie se trouve sur la branche active. Une régénération ou un swipe utilise
les versions des parties qui précèdent la partie remplacée. Une entrée sans version utilise son propre texte.

Seul le texte de l'entrée a des versions : pour une entrée à [sections](../lorebooks/entries.md#sections), c'est le texte de sa première
section. L'utilisation d'une entrée (son filtre, ses tags, l'intervalle de parties) dépend toujours
des paramètres de l'entrée elle-même, et une recherche d'autres entrées dans le contenu des entrées utilisées lit le texte propre
de l'entrée.

<a id="in-the-lore-tab-of-the-book"></a>

## Dans l'onglet Lore du livre

L'[onglet Lore](../lorebooks/entries.md#entry-details) d'un livre indique, au-dessus du texte d'une entrée ouverte, si le livre
en garde des versions (avec des sections, tant que la première section est ouverte) :

- Pour une entrée qui a des versions, le champ de texte affiche la version qui vaut à la fin de la branche active. La modifier
  change la version du livre, pas l'entrée : la modification devient une version de la dernière partie de la branche (ou modifie la
  version que cette partie a déjà). **Modifier l'entrée elle-même** fait passer le champ au texte propre de l'entrée, celui que tous les livres
  utilisent ; **Modifier la version du livre** permet de revenir.
- Pour toute autre entrée, **Garder des versions dans ce livre** commence à en garder des versions. Tant que vous ne modifiez pas son texte dans ce
  livre, les tours utilisent toujours le texte propre de l'entrée.

La page Lorebooks de l'espace de travail modifie toujours les entrées elles-mêmes.

![Une entrée avec une version dans l'onglet Lore du livre](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## L'onglet Mises à jour du lore

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Mises à jour du lore** (dans le tiroir de l'histoire
sur un téléphone). Il liste les entrées dont le livre garde des versions. Quand vous en ouvrez une, il affiche le texte propre de l'entrée et ses versions
sur la branche active, la plus récente en premier ; celle que les tours utilisent actuellement est en gras. Chaque version indique sa partie, si c'est vous
ou le modèle qui l'avez écrite, et la raison donnée par le modèle.

| Bouton | |
|---|---|
| **Afficher** | Le texte entier de la version (ou de l'entrée). |
| **Différence avec la version précédente** | Ce qui a changé par rapport à la version qui la précède sur cette branche (ou au texte propre de l'entrée pour la première), mot par mot. |
| **Différence avec le texte propre de l'entrée** | Ce qui a changé par rapport à l'entrée elle-même. |
| **Modifier** | Modifie le texte de la version. |
| **Écrire dans l'entrée** | Fait de la version le texte propre de l'entrée, pour tous les livres qui utilisent l'entrée ; ce livre cesse d'en garder des versions. Si l'extension [Lorebook VCS](lorebook-vcs.md) est installée, le texte précédent est conservé dans l'historique de l'entrée. |
| **Supprimer** | Supprime la version. |
| **Nouvelle version ici** | Une nouvelle version qui s'applique après la dernière partie de la branche active, à partir du texte qui vaut actuellement. |
| **Ne plus garder de versions** | Supprime les versions de l'entrée dans ce livre ; les tours utilisent de nouveau le texte propre de l'entrée. |

Les versions créées sur d'autres branches se trouvent sous **On other branches**. La liste en haut de l'onglet permet de choisir une entrée du
lorebook du livre (et de ses sous-lorebooks) dont garder des versions.

![L'onglet Mises à jour du lore avec les versions d'une entrée](../../images/plugin-loreupdater.png)

![La différence entre une version et le texte propre de l'entrée](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Lire l'histoire

**Lire l'histoire** fait lire à un modèle les parties qu'il n'a pas encore lues, avec les entrées de lore que ces parties ont utilisées, et lui fait proposer
de nouvelles versions des entrées que l'histoire a fait changer. Il écrit le nouveau texte complet d'une entrée dans le style de celle-ci et garde
ce qui est toujours vrai ; les scènes qui ne changent rien de durable (vêtements, humeurs, position d'un personnage) ne modifient aucune entrée. L'onglet
indique combien de parties de la branche active ont été lues et affiche la réponse pendant qu'elle s'écrit ; **Arrêter** l'annule.

Les propositions s'ouvrent pour relecture : chacune montre la différence avec le texte qui valait auparavant, la raison donnée par le modèle et la partie.
Vous pouvez modifier un texte avant de l'appliquer et décocher ce que vous ne voulez pas. **Appliquer** enregistre les textes cochés comme versions
de leurs parties. Les parties comptent comme lues dans les deux cas, de sorte que la lecture suivante reprend après elles ; quand l'histoire est longue, une
lecture prend autant de parties que le modèle peut en lire à la fois, et l'onglet indique combien il en reste.

![La relecture des nouvelles versions proposées par une lecture](../../images/plugin-loreupdater-review.png)

Seules les entrées que les générations des parties ont utilisées sont lues : les parties que vous avez écrites vous-même, ou écrites avant que le livre n'enregistre son
utilisation du lore, n'apportent aucune entrée.

**Paramètres**, dans l'onglet, permet de choisir le modèle et le protocole de la lecture (vide : ceux du livre) et propose **Read from
the start**, qui fait recommencer la lecture suivante à la première partie. Les instructions que suit le modèle sont le
**Prompt de mise à jour du lore** des paramètres d'extension d'un livre ou d'un [dossier](../books/folders.md#where-the-settings-of-a-book-come-from)
(l'onglet Prompts du livre) ; s'il est vide, le modèle utilise le prompt intégré.

<a id="taking-changes-back"></a>

## Annuler des modifications

Chaque modification des versions - faite par vous, faite par le modèle, ou une version écrite dans l'entrée - figure dans le
**journal des modifications** en bas de l'onglet, et **Revert** l'annule tant que le texte est encore tel que la modification l'a laissé.
Chaque lecture laisse aussi un **point de contrôle** : y revenir ramène toutes les versions du livre à ce qu'elles étaient avant
cette lecture (leur état actuel est lui aussi conservé comme point de contrôle).

<a id="storage"></a>

## Stockage

Les versions, le journal et la progression de la lecture du modèle sont conservés avec le livre (et inclus dans ses sauvegardes) ; les points de contrôle
sont des fichiers du livre.
