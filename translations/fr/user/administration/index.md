---
label: Administration
order: 910
icon: tools
---

# Administration

Les administrateurs gèrent l'installation de Marginalia : comptes des utilisateurs, sauvegardes de la base de données, nettoyage des données supprimées, mises à jour et extensions. Le premier compte, créé lors du [premier démarrage](../getting-started/first-start.md), est un administrateur ; il peut aussi donner le rôle d'administrateur à d'autres utilisateurs.

Les administrateurs sont aussi des utilisateurs normaux, avec leurs propres livres : ils ne voient ni les livres, ni les lorebooks, ni les réglages des autres utilisateurs, seulement les lorebooks et les protocoles que ces utilisateurs partagent avec tout le monde.

<a id="the-admin-page"></a>

## La page Administration

Les administrateurs disposent d'un bouton **Administration** en bas de l'espace de travail. Dans la [disposition pour téléphone](../phone.md#administration) (une fenêtre de moins de 768 pixels de large), c'est l'onglet **Administration** du tiroir. Il ouvre la page d'administration, avec les onglets suivants :

| Onglet | |
|---|---|
| **Utilisateurs** | Créer, modifier et supprimer des comptes, et accorder des [permissions](permissions.md) aux utilisateurs. Voir [Utilisateurs](users.md). |
| **Sauvegardes de la base de données** | Sauvegardes de toute la base de données, à la demande ou selon un calendrier, et leur restauration. Voir [Sauvegardes de la base de données](database-backups.md). |
| **Nettoyage** | Suppression définitive des données supprimées. Voir [Nettoyage](cleanup.md). |
| **Fichiers de ressources** | Repérer les fichiers de ressources que plus rien n'utilise, les télécharger dans un ZIP et les supprimer du disque. Voir [Fichiers de ressources](resource-files.md). |
| **Emplacements de stockage** | Dossiers situés en dehors du dossier de données, destinés aux gros fichiers comme les vidéos, et les personnes autorisées à les utiliser. Voir [Emplacements de stockage](storage-locations.md). |
| **Assistant d'aide** | Le chat qui répond aux questions à partir du manuel : le modèle, les prompts et qui paie. Voir [Assistant d'aide](help-assistant.md). |
| **Agents** | Le prompt système et le prompt de compactage que suivent les agents lorsque ni eux ni leur utilisateur n'en ont un en propre. Vide, c'est le prompt intégré ; l'icône d'information propose **Insérer le modèle par défaut**, qui le remplit pour que vous puissiez modifier une copie. Ce que les utilisateurs peuvent faire avec les agents relève de leur [permission](permissions.md). Il y a aussi **Les agents peuvent envoyer des messages aux webhooks des utilisateurs** : le serveur appelle l'adresse que l'utilisateur a saisie dans ses réglages lorsqu'un agent a besoin de lui et que l'application est fermée ([Quand vous n'êtes pas là](../agents.md#when-you-are-not-there)) ; désactivez cette option là où ce n'est pas acceptable. |
| **Commandes des agents** | Les commandes que l'on peut donner à chaque type d'agent : un onglet **Agents de livres** (toutes les commandes par défaut) et un onglet **Agents de lorebooks** (par défaut, les commandes des lorebooks et des extensions qui travaillent sur les lorebooks). Cochez une commande pour la proposer à ce type d'agent, par exemple un générateur de noms aux agents de lorebooks, ou décochez-la pour la leur retirer ; les commandes qui ne fonctionnent qu'ensemble (une liste de catégories de noms et le générateur de noms) sont cochées et décochées ensemble ; un agent n'obtient toujours que les commandes que sa propre liste autorise. Ce que vous cochez ou décochez reste tel quel, même lorsque l'extension de la commande est réinstallée ou mise à jour ; le bouton de réinitialisation rend à la commande sa valeur par défaut. |
| **Statistiques** | Si les [statistiques d'écriture](../books/statistics.md) sont enregistrées ou non, combien de temps elles sont conservées, et l'effacement des statistiques d'un utilisateur ou de tout le monde. Voir [Statistiques](statistics.md). |
| **Tâches** | Le journal de tout ce qui a été demandé à une IA externe (qui, quand, quels appels, comment ils se sont terminés), un filtre qui supprime à la main les anciennes entrées, et la page `/jobs` avec les tâches en cours. Voir [Tâches](jobs.md). |
| **GPU** | Une carte graphique partagée entre le modèle de langage et les serveurs d'images et de voix : les GPU, les verrous de GPU (la manière dont chaque modèle est chargé et dont la carte en est libérée) et les étapes qu'ils exécutent, ce que contient chaque GPU en ce moment et **Décharger maintenant**. Voir [GPU](gpus.md). |
| **Mettre à jour** | Sur un serveur Docker : la version en cours d'exécution, la version la plus récente de la branche que suit le serveur, et le bouton qui met à jour et redémarre Marginalia. Voir [Mises à jour](updates.md). |
| **Accès à l'API** | Comment les programmes peuvent se connecter à l'[API HTTP](../account.md#api-keys) : les **Clés d'API**, la **Connexion des appareils (OAuth)** (désactivée par défaut) et le réglage **Tous les utilisateurs peuvent utiliser l'API** (désactivé : seulement les administrateurs et les utilisateurs ayant la permission *Accès à l'API*), ainsi que la durée de vie des jetons des appareils (**Access token lifetime**, **Refresh token lifetime**). Désactiver un mode d'accès arrête aussitôt ses clés ou ses appareils ; le réactiver les remet en service. |
| **Extensions** | Installer et supprimer des extensions. Voir [Gérer les extensions](extensions.md). |

![L'onglet Agents de la page Administration](../../images/admin-agents.png)

![L'onglet Commandes des agents : le générateur de noms coché pour les agents de lorebooks](../../images/admin-agent-commands.png)

![L'onglet Accès à l'API de la page Administration, avec la connexion des appareils activée](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## Le dossier de données

Tout ce que stocke Marginalia se trouve dans le dossier `.marginalia`, dans le répertoire personnel de l'utilisateur qui l'exécute (`./data` sur l'hôte avec la [configuration Docker](../getting-started/docker-server.md)) :

| Chemin | |
|---|---|
| `marginalia.sqlite` (avec `-wal`, `-shm`) | La base de données : utilisateurs, livres, lorebooks, réglages, tout. |
| `secret.key` | Clé qui chiffre les clés d'API dans la base de données. Créée au premier démarrage, lisible uniquement par son propriétaire (sous Linux et macOS) ; sans elle, les clés d'API enregistrées sont illisibles. Si elle est lisible par d'autres utilisateurs de l'ordinateur, le journal le signale : `chmod 600 secret.key`. |
| `db-backups/` | [Sauvegardes de la base de données](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Sauvegardes de livres](../books/backups.md) de chaque utilisateur. |
| `extensions/` | Fichiers JAR des [extensions](extensions.md) installées. |
| `update/` | Les fichiers par lesquels Marginalia et l'[outil de surveillance des mises à jour](updates.md#setting-up-the-watcher) d'un serveur Docker communiquent : l'état, le journal de la dernière mise à jour, la demande. |
| `agent-workspaces/<agent id>/` | Les fichiers d'un [agent](../agents.md#the-working-copy) (ses notes et ses rapports, qu'il conserve d'une exécution à l'autre). |
| `agent-runs/<run id>/` | Ce que conserve une exécution d'un agent : le début du livre (pour vous montrer les changements, supprimé avec la copie de travail), les points de contrôle et les constats (supprimés lorsque l'exécution est purgée par le nettoyage). |
| `desktop/logs/` | Journaux de l'[application de bureau](../getting-started/desktop-app.md). |

Pour sauvegarder toute une installation, arrêtez Marginalia et copiez ce dossier (y compris `secret.key`). Pendant son fonctionnement, utilisez les [sauvegardes de la base de données](database-backups.md) pour la base ; les sauvegardes de livres et les extensions sont de simples fichiers et peuvent être copiés à tout moment.
