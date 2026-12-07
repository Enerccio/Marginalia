---
label: Administration
order: 910
icon: tools
---

# Administration

Les administrateurs gèrent l'installation de Marginalia : les comptes utilisateurs, les sauvegardes de la base de données, le nettoyage des données supprimées, les mises à jour et les extensions. Le premier compte, créé au [premier démarrage](../getting-started/first-start.md), est un administrateur ;
il peut aussi donner ce rôle à d'autres utilisateurs.

Les administrateurs sont aussi des utilisateurs ordinaires, avec leurs propres livres : ils ne voient pas les livres, les lorebooks ni les réglages des autres utilisateurs, seulement les lorebooks et les protocoles que ces utilisateurs partagent avec tout le monde.

<a id="the-admin-page"></a>

## La page Admin

Les administrateurs disposent d'un bouton **Admin** en bas de l'espace de travail. Dans la [disposition pour téléphone](../phone.md#administration) (une fenêtre de moins de 768 pixels de large), c'est l'onglet **Admin** du tiroir. Il ouvre la page d'administration, qui comporte les onglets suivants :

| Onglet | |
|---|---|
| **Users** | Créer, modifier et supprimer des comptes, et accorder des [permissions](permissions.md) aux utilisateurs. Voir [Utilisateurs](users.md). |
| **Database Backups** | Sauvegardes de toute la base de données, à la demande ou selon un calendrier, et leur restauration. Voir [Sauvegardes de la base de données](database-backups.md). |
| **Cleanup** | Suppression définitive des données supprimées. Voir [Nettoyage](cleanup.md). |
| **Resource Files** | Trouver les fichiers de ressources que plus rien n'utilise, les télécharger dans une archive ZIP et les effacer du disque. Voir [Fichiers de ressources](resource-files.md). |
| **Help assistant** | Le chat qui répond aux questions à partir du manuel : le modèle, les prompts et qui paie. Voir [Assistant d'aide](help-assistant.md). |
| **Agents** | Le prompt système et le prompt de compaction que suivent les agents lorsque ni eux ni leur utilisateur n'en ont un à eux. Un champ vide correspond au prompt intégré ; l'icône d'information propose **Insert Default Template**, qui le remplit pour que vous puissiez en modifier une copie. Ce que les utilisateurs peuvent faire avec les agents dépend de leur [permission](permissions.md). Il y a aussi **Agents may send messages to the webhooks of users** : le serveur appelle l'adresse qu'un utilisateur a saisie dans ses réglages lorsqu'un agent a besoin de lui et que l'application est fermée de son côté ([Quand vous n'êtes pas là](../agents.md#when-you-are-not-there)) ; désactivez cette option là où cela n'est pas acceptable. |
| **Statistics** | Si les [statistiques d'écriture](../books/statistics.md) sont enregistrées ou non, combien de temps elles sont conservées, et l'effacement des statistiques d'un utilisateur ou de tout le monde. Voir [Statistiques](statistics.md). |
| **Jobs** | Le journal de tout ce qui a été demandé à une IA externe (qui, quand, quels appels, comment ils se sont terminés), un filtre pour supprimer à la main les anciennes entrées, et la page `/jobs` avec les tâches en cours. Voir [Tâches](jobs.md). |
| **GPUs** | Une seule carte graphique partagée entre le modèle de langage et les serveurs d'images et de voix : les GPU, les verrous GPU (comment chaque modèle est chargé et comment la carte en est libérée) et les étapes qu'ils exécutent, ce que chaque GPU contient en ce moment et **Unload now**. Voir [GPU](gpus.md). |
| **Update** | Sur un serveur Docker : la version en cours d'exécution, la version la plus récente de la branche que suit le serveur, et le bouton qui met à jour et redémarre Marginalia. Voir [Mises à jour](updates.md). |
| **API access** | La façon dont les programmes peuvent se connecter à l'[API HTTP](../account.md#api-keys) : **API keys**, **Device login (OAuth)** (désactivé par défaut), l'option **Every user may use the API** (désactivée : seuls les administrateurs et les utilisateurs ayant la permission *API access* y ont droit), et la durée de vie des jetons des appareils (**Access token lifetime**, **Refresh token lifetime**). Désactiver un mode de connexion bloque aussitôt ses clés ou ses appareils ; le réactiver les rétablit. |
| **Extensions** | Installer et retirer des extensions. Voir [Gérer les extensions](extensions.md). |

![L'onglet Agents de la page Admin](../../images/admin-agents.png)

![L'onglet API access de la page Admin avec la connexion des appareils activée](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## Le dossier de données

Tout ce que Marginalia enregistre se trouve dans le dossier `.marginalia`, situé dans le répertoire personnel de l'utilisateur qui l'exécute (`./data`
sur la machine hôte avec l'[installation Docker](../getting-started/docker-server.md)) :

| Chemin | |
|---|---|
| `marginalia.sqlite` (avec `-wal`, `-shm`) | La base de données : utilisateurs, livres, lorebooks, réglages, tout. |
| `secret.key` | Clé qui chiffre les clés d'API dans la base de données. Créée au premier démarrage, lisible uniquement par son propriétaire (sous Linux et macOS) ; sans elle, les clés d'API enregistrées ne peuvent pas être lues. Si d'autres utilisateurs de l'ordinateur peuvent la lire, le journal le signale : `chmod 600 secret.key`. |
| `db-backups/` | [Sauvegardes de la base de données](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Sauvegardes des livres](../books/backups.md) de chaque utilisateur. |
| `extensions/` | Fichiers JAR des [extensions](extensions.md) installées. |
| `update/` | Les fichiers par lesquels Marginalia et le [surveillant de mises à jour](updates.md#setting-up-the-watcher) d'un serveur Docker communiquent : l'état, le journal de la dernière mise à jour, la demande. |
| `agent-workspaces/<agent id>/` | Les fichiers d'un [agent](../agents.md#the-working-copy) (ses notes et ses rapports, qu'il conserve d'une exécution à l'autre). |
| `agent-runs/<run id>/` | Ce que conserve une exécution d'un agent : l'état initial du livre (pour vous montrer les changements, supprimé avec la copie de travail), les points de contrôle et les constats (supprimés lorsque le nettoyage purge l'exécution). |
| `desktop/logs/` | Journaux de l'[application de bureau](../getting-started/desktop-app.md). |

Pour sauvegarder une installation complète, arrêtez Marginalia et copiez ce dossier (y compris `secret.key`). Pendant que l'application fonctionne, utilisez les
[sauvegardes de la base de données](database-backups.md) pour la base de données ; les sauvegardes des livres et les extensions sont de simples fichiers et peuvent être
copiées à tout moment.
