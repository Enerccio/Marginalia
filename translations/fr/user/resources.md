---
label: Ressources
order: 960
icon: image
---

# Ressources

L'onglet **Ressources** liste les fichiers que vous avez téléversés dans Marginalia : les
[images des parties](books/story-editor.md#images) de vos livres et l'audio que des extensions comme
[Audiobook](extensions/audiobook.md) stockent avec elles. Cet onglet sert à retrouver un fichier, à écouter un audio,
à le télécharger, à le remplacer par un meilleur sans toucher aux livres qui l'utilisent, et à jeter ce dont vous
n'avez plus besoin.

![L'onglet Ressources](../images/resources-tab.png)

Les fichiers sont regroupés selon ce qui les utilise : chaque ligne du tableau est un objet (par exemple une partie
d'un livre, `ChatMessage #123`) avec le nombre de ses fichiers, leur taille totale et la date du plus récent. Cliquez sur la flèche
de la ligne pour ouvrir l'objet et voir ses fichiers. Le tableau se charge au fil du défilement et de l'ouverture des
groupes, il reste donc rapide même avec des milliers de fichiers. Cliquez sur l'en-tête d'une colonne pour trier selon
celle-ci, les groupes et les fichiers qu'ils contiennent suivent ; les plus récents sont en premier par défaut.

| Ligne / colonne | |
|---|---|
| **Utilisé par** | L'objet auquel les fichiers ont été ajoutés. *rien* regroupe les fichiers qui ne sont utilisés par rien. *(gone)* derrière le nom signifie que l'objet a été supprimé ou n'existe plus, les fichiers ne sont probablement plus nécessaires : le [nettoyage](administration/cleanup.md) de l'administrateur les supprime dès que plus rien d'autre ne les utilise. Dans un groupe : un petit aperçu d'une image et le nom du fichier tel qu'il a été téléversé. |
| **Type** | Le type du fichier, par ex. `image/png`. *Fichier externe* indique un fichier qui n'est pas dans le dossier de données mais dans un [emplacement de stockage](administration/storage-locations.md) de l'administrateur ; il ne peut pas être ouvert tant que ce disque n'est pas présent. |
| **Taille** | La taille du fichier, pour un groupe la somme de ses fichiers. |
| **Créé** | La date de téléversement du fichier, pour un groupe celle du fichier le plus récent. |

Retenez ceci : une image continue de fonctionner après la disparition de la partie à laquelle elle a été ajoutée, et la même image peut
être utilisée par plusieurs parties (par exemple après avoir [créé une branche](books/branches-and-story-tree.md)
de l'histoire, la branche a les mêmes images que la partie dont elle est issue) ; le nettoyage conserve un fichier tant qu'une partie
l'utilise encore.

<a id="play"></a>

## Lire

Un fichier de type audio (`audio/mpeg`, `audio/wav`...) a un bouton **Lire** (triangle) devant les autres boutons.
Il lit le fichier dans la page ; le bouton devient **Pause** pendant la lecture et redevient Lire lorsque vous l'arrêtez ou
que l'audio se termine. Un seul fichier est lu à la fois : en lancer un autre arrête celui qui était en cours.

<a id="download"></a>

## Télécharger

Le bouton de téléchargement (flèche vers le bas) de la ligne enregistre le fichier sur votre ordinateur.

<a id="replace-the-content"></a>

## Remplacer le contenu

Le bouton de téléversement de la ligne ouvre une boîte de dialogue où vous choisissez un nouveau fichier. Le nouveau contenu est enregistré comme un nouveau fichier et
l'entrée pointe désormais vers lui, de sorte que **tout ce qui utilise l'entrée affiche le nouveau contenu** ; vous n'avez pas à modifier
les parties. Servez-vous-en pour remplacer une image par une meilleure version ou pour corriger un mauvais téléversement.

- Une image ne peut être remplacée que par une image (PNG, JPEG, GIF ou WebP, jusqu'à 10 Mo, comme pour
  [l'ajout d'images](books/story-editor.md#images)).
- Le nom de l'entrée devient le nom du nouveau fichier.
- Le fichier précédent n'est pas supprimé du dossier de données, voir [ci-dessous](#what-delete-does).
- Le nouveau fichier remplaçant un fichier externe est stocké dans le dossier de données ; le fichier externe reste tel quel.

![Remplacement du contenu d'une ressource](../images/resources-replace.png)

<a id="deleting"></a>

## Suppression

Le bouton corbeille de la ligne supprime un fichier. Pour en supprimer plusieurs, cochez-les dans la première colonne et choisissez
**Supprimer la sélection** au-dessus du tableau. Cocher un groupe (une ligne d'objet) supprime tous ses fichiers. La case à cocher de l'en-tête sélectionne tous les groupes. Marginalia demande une confirmation avant de supprimer.

<a id="what-delete-does"></a>

### Ce que fait la suppression

- Le fichier disparaît du tableau et des parties qui l'utilisent : une partie n'affiche simplement plus d'image. Le texte,
  les résumés et les exports de la partie ne sont pas modifiés.
- L'entrée est seulement **marquée comme supprimée**. Le [nettoyage](administration/cleanup.md) dans l'administration la supprime
  définitivement de la base de données.
- **Le fichier reste dans le dossier de données** (`data/<your login>/images`), y compris après le nettoyage. Supprimer une ressource
  ne libère pas d'espace disque en soi : un administrateur supprime les fichiers que plus rien n'utilise dans l'onglet
  [Resource Files](administration/resource-files.md) de l'administration.
- Tant que le nettoyage n'a pas supprimé l'entrée, vous pouvez la récupérer depuis la [Corbeille](trash.md) : le fichier est toujours dans le dossier de données,
  l'image fonctionne donc de nouveau. Après le nettoyage, seule une [sauvegarde de toute la base de données](administration/database-backups.md)
  faite auparavant contient l'entrée ; le fichier lui-même est toujours dans le dossier.
