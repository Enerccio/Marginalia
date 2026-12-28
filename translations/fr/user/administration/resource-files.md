---
label: Fichiers de ressources
order: 85
---

# Fichiers de ressources

Les fichiers des [ressources](../resources.md) (les images que les utilisateurs joignent aux parties d'une histoire, les fichiers téléversés) sont stockés dans le
dossier de données de chaque utilisateur, dans `data/<login>/images` et `data/<login>/resources`. Supprimer une ressource, ou remplacer son
contenu, ne modifie que la base de données : le fichier reste sur le disque, et ni le [nettoyage](cleanup.md) ni aucune autre opération
ne le supprime. **Fichiers de ressources** retrouve les fichiers que plus rien n'utilise, vous permet de les télécharger et les supprime du
disque pour récupérer l'espace.

<a id="cleaning-up-the-files"></a>

## Nettoyer les fichiers

1. Ouvrez l'onglet **Resource Files** de la page d'administration et cliquez sur **Analyser les fichiers**. Une barre de progression indique les dossiers en cours de lecture.
   Rien n'est modifié.
2. Le tableau liste les fichiers **vers lesquels aucune ressource ne pointe** : le chemin (`<user folder>/images/<file>`), la taille et la date de leur
   dernière modification. Tous sont cochés. Décochez ceux que vous voulez conserver ; **Tout sélectionner** et **Ne rien sélectionner** modifient
   tout d'un coup, et la flèche dans l'en-tête de la première colonne fait de même. Une ligne au-dessus du tableau indique combien de fichiers
   sont inutilisés, leur taille, et combien sont cochés.
3. Si vous le souhaitez, cliquez sur **Télécharger en ZIP** pour obtenir les fichiers cochés dans une seule archive (les entrées portent le nom de leur chemin), ou sur la
   flèche d'une ligne pour un seul fichier. C'est la sauvegarde à conserver avant de supprimer.
4. **Supprimer la sélection** supprime les fichiers cochés du disque après confirmation. **Fermer** vide le tableau sans
   rien supprimer.

![L'onglet Resource Files après une analyse](../../images/admin-resource-files.png)

!!!warning
Les fichiers supprimés ne peuvent pas être récupérés. Téléchargez-les d'abord en ZIP en cas de doute.
!!!

<a id="what-counts-as-used"></a>

## Ce qui compte comme utilisé

Un fichier est utilisé lorsque **une ressource de n'importe quel utilisateur pointe vers lui**, y compris une ressource supprimée : une ressource dans la
[Corbeille](../trash.md) peut être restaurée, et son image doit alors fonctionner de nouveau. Les fichiers des ressources supprimées ne sont donc listés
qu'une fois que le [nettoyage](cleanup.md) a retiré ces ressources de la base de données, tout comme les fichiers des contenus qui ont été
remplacés (l'ancien fichier reste en place) et les fichiers laissés par des téléversements ayant échoué.

Les fichiers sont comparés par leur nom (un identifiant aléatoire), dans les dossiers de tous les utilisateurs, y compris les dossiers `<login>-deleted` des
utilisateurs supprimés : leurs fichiers restent *utilisés* jusqu'à ce que le nettoyage purge l'utilisateur et ses ressources.

Les fichiers que Marginalia a stockés dans les [emplacements de stockage](storage-locations.md) gérés sont analysés eux aussi ; le tableau affiche le nom de
l'emplacement devant le chemin. Un fichier n'y est listé qu'à partir du moment où il a une heure, de sorte qu'un téléversement encore en cours ne risque rien. Les emplacements
liés, et ceux dont le disque est absent, ne sont jamais touchés.

Pour le reste, seuls les dossiers `images` et `resources` des dossiers situés dans le dossier de données sont lus, rien d'autre (les sauvegardes de la base de données,
les espaces de travail des agents, etc. ne sont pas touchés).

Un fichier qu'un utilisateur téléverse après l'analyse n'est pas supprimé : **Supprimer la sélection** relit la base de données et conserve les fichiers vers lesquels
des ressources pointent à ce moment-là (le message indique combien de fichiers ont été conservés).

L'analyse lit le dossier de données, ce qui peut prendre du temps s'il contient beaucoup de fichiers ; **Arrêter** sur la barre de progression l'annule.
