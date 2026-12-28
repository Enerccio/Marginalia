---
label: Emplacements de stockage
order: 84
---

# Emplacements de stockage

Marginalia conserve les fichiers de ses utilisateurs dans son [dossier de données](index.md#the-data-folder). Les fichiers volumineux, surtout les vidéos, sont parfois mieux placés sur un autre disque. Un **emplacement de stockage** est un dossier situé en dehors du dossier de données que vous ouvrez à des utilisateurs choisis. Les [extensions](extensions.md) qui travaillent avec de gros fichiers proposent les emplacements qu'un utilisateur peut utiliser ; les fichiers apparaissent dans les [ressources](../resources.md) de l'utilisateur sous la forme *Fichier externe*.

<a id="adding-a-location"></a>

## Ajouter un emplacement

1. Ouvrez l'onglet **Emplacements de stockage** de la page d'administration et cliquez sur **Ajouter un emplacement**.
2. Saisissez un **Nom propre**, que les utilisateurs voient, et le **Dossier sur le serveur**, c'est-à-dire son chemin complet. Le dossier doit exister.
3. Choisissez l'**Utilisation des fichiers**. Elle ne peut pas être modifiée par la suite.

    | | |
    |---|---|
    | **Géré** | Les fichiers que les utilisateurs téléversent sont écrits ici, dans un dossier par utilisateur. Un utilisateur ne peut utiliser que ses propres fichiers. L'onglet [Fichiers de ressources](resource-files.md) repère et supprime ceux dont plus rien ne se sert. |
    | **Lié** | Le dossier contient déjà des fichiers, par exemple une collection de vidéos. Les utilisateurs peuvent les parcourir et les utiliser. Marginalia les lit seulement : il n'écrit, ne déplace et ne supprime jamais rien ici. |

4. Choisissez les **Utilisateurs autorisés**. Cela vaut aussi pour les administrateurs : ajoutez-vous si vous voulez utiliser l'emplacement.
5. **Tester** vérifie que le dossier existe et qu'il peut être lu, et, pour un emplacement géré, que Marginalia peut y écrire. **Enregistrer** effectue les mêmes vérifications.

![Ajout d'un emplacement de stockage](../../images/admin-storage-locations.png)

!!!warning
Chaque utilisateur d'un emplacement lié peut voir et utiliser **tous les fichiers du dossier et de ses sous-dossiers**, à l'exception des fichiers cachés (dont le nom commence par un point). Les liens qui mènent hors du dossier ne sont pas suivis.
!!!

Le dossier ne peut être ni le dossier de données de Marginalia, ni se trouver à l'intérieur, ni le contenir. Un dossier géré ne doit pas empiéter sur le dossier d'un autre emplacement, et deux installations ne peuvent pas en partager un.

<a id="with-docker"></a>

## Avec Docker

Le conteneur ne voit que les dossiers que vous y montez. Ajoutez chacun comme volume dans `docker-compose.yml`, `:ro` (lecture seule) pour un emplacement lié :

```yaml
    volumes:
      - ./data:/var/marginalia/.marginalia
      - /mnt/disk2/marginalia-videos:/media/managed
      - /mnt/disk2/film-archive:/media/archive:ro
```

Redémarrez le conteneur et saisissez comme dossier le chemin **dans le conteneur** : `/media/managed`, `/media/archive`.

Un dossier géré doit être accessible en écriture pour l'utilisateur `jetty` du conteneur. Marginalia ne change pas le propriétaire de ces dossiers ; faites-le une fois :

```sh
docker compose exec -u root marginalia chown jetty:jetty /media/managed
```

<a id="when-the-disk-is-not-there"></a>

## Quand le disque est absent

Les fichiers d'un emplacement qui n'est pas monté sont **indisponibles**, et non perdus : les livres et les ressources continuent de pointer vers eux, et ils fonctionnent de nouveau dès que le disque est revenu. *Fichiers de ressources* ignore l'emplacement dans l'intervalle.

Marginalia place un petit fichier nommé `.storage-location` dans un dossier géré. S'il manque, le disque est considéré comme non monté et rien n'est écrit, de sorte que les téléversements n'atterrissent jamais dans un point de montage vide. Laissez ce fichier où il est, et déplacez-le avec le dossier si vous le déplacez.

<a id="changing-and-removing-a-location"></a>

## Modifier et supprimer un emplacement

- **Déplacer le dossier** : déplacez-le avec tout son contenu, puis modifiez l'emplacement et saisissez le nouveau dossier. Les fichiers y sont retrouvés.
- **Retirer un utilisateur de la liste** : les fichiers qu'il utilise depuis l'emplacement deviennent indisponibles pour lui, ainsi que pour les lecteurs de ses livres publiés, jusqu'à ce que vous le rajoutiez.
- **Supprimer un emplacement** ne supprime aucun fichier. Le message indique combien de ses fichiers sont utilisés ; ils deviennent indisponibles. Ajoutez un emplacement avec le même dossier et la même utilisation des fichiers pour les récupérer.

<a id="backups"></a>

## Sauvegardes

Les fichiers externes ne figurent dans aucune sauvegarde faite par Marginalia : ni dans une [sauvegarde de livre](../books/backups.md#external-files), ni dans une [sauvegarde de la base de données](database-backups.md). Sauvegardez vous-même ces dossiers.
