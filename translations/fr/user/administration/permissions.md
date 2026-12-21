---
label: Autorisations
order: 95
---

# Autorisations

Une autorisation permet à un utilisateur précis de faire quelque chose qui n'est pas ouvert à tout le monde. Les administrateurs accordent les autorisations aux utilisateurs un par un ;
un utilisateur qui n'en a aucune peut faire tout le reste dans Marginalia comme d'habitude (écrire des livres, construire des lorebooks, utiliser les modèles que
les administrateurs [partagent](../inference-providers.md#shared-providers)).

| Autorisation | Ce qu'elle permet | Paramètres |
|---|---|---|
| **Créer ses propres modèles** | Ajouter des [fournisseurs d'inférence](../inference-providers.md) : sans elle, l'utilisateur ne peut utiliser que les fournisseurs partagés par les administrateurs ; ceux qu'il a déjà continuent de fonctionner et peuvent toujours être modifiés. | |
| **Assistant d'aide** | Interroger l'[assistant d'aide](help-assistant.md), le chat qui répond à partir du manuel. | **Appliquer les limites** et **Autoriser la navigation dans l'interface**, voir [Paramètres d'une autorisation](#settings-of-a-permission). |
| **Agents** | (Expérimental, voir [Agents](../agents.md)) Les onglets **Agents de livres** et **Agents de lorebooks** : créer des [agents](../agents.md), les cloner et les exécuter sur un livre ou un lorebook. | **Nombre maximal d'agents**, **Exécutions simultanées**, **Requêtes simultanées au modèle**, **Budget de jetons d'une exécution** et les quotas de copies et de fichiers, voir [Paramètres d'une autorisation](#settings-of-a-permission). |
| **Historique des versions** | Le nombre maximal de [versions d'une partie](../books/version-history.md#how-many-versions-are-kept) que conserve l'historique des livres de l'utilisateur. Chaque utilisateur l'a avec la valeur 50 (y compris un utilisateur sans cette ligne) ; une autorisation qui n'est pas accordée signifie aucun historique pour cet utilisateur. | **Versions conservées par partie**, un plafond que les dossiers, les livres et l'utilisateur ne peuvent pas relever. Un nombre vide ne fixe ici aucune limite. Une autorisation que vous ajoutez commence à 50. |
| **Accès à l'API** | Les clés de l'[API HTTP](../account.md#api-keys) : des programmes qui agissent au nom de l'utilisateur dans ses livres. Retirer l'autorisation bloque les clés de l'utilisateur. Les administrateurs n'ont besoin d'aucune autorisation, et eux seuls peuvent donner à une clé l'accès à la mise à jour ou aux extensions. | |
| **Notifications** | Le [message vers une URL](../agents.md#when-you-are-not-there) que le serveur envoie quand un agent a besoin de l'utilisateur et qu'aucun écran n'est ouvert. Le serveur appelle une adresse saisie par l'utilisateur, c'est donc une autorisation à part : sans elle, les champs n'apparaissent pas dans les paramètres de l'utilisateur et rien n'est envoyé. | **Autoriser les adresses de cette machine et des réseaux privés**, voir [Paramètres d'une autorisation](#settings-of-a-permission). |

Les administrateurs ont toujours toutes les autorisations, ils n'en ont besoin d'aucune, il n'y a donc rien à leur accorder (les boutons et les sections
d'un administrateur ne dépendent jamais d'une autorisation). Les nouveaux utilisateurs n'ont aucune autorisation : donnez-leur ce dont ils ont besoin juste après
les avoir [ajoutés](users.md#adding-a-user).

<a id="giving-and-taking-permissions"></a>

## Accorder et retirer des autorisations

Le bouton en forme de clé dans **Admin → Users**, sur la ligne de l'utilisateur, ouvre les autorisations de cet utilisateur :

![Les autorisations d'un utilisateur](../../images/permissions-dialog.png)

La fenêtre est un tableau des autorisations de l'utilisateur, avec trois colonnes :

| Colonne | |
|---|---|
| **Nom** | L'autorisation. Une autorisation qui a des paramètres est précédée d'une flèche, voir [Paramètres d'une autorisation](#settings-of-a-permission). |
| **Accordée** | Indique si l'autorisation est active. Une autorisation qui n'est pas accordée équivaut à aucune, mais elle est conservée avec ses paramètres, ce qui permet de la désactiver un moment puis de la réactiver. |
| Le bouton corbeille | Supprime définitivement l'autorisation (et ses paramètres). |

Pour accorder une autorisation, cliquez sur **Ajouter une autorisation** au-dessus du tableau et choisissez l'une des autorisations que l'utilisateur n'a pas encore ;
elle est ajoutée au tableau, accordée. Rien n'est enregistré tant que vous n'avez pas cliqué sur **Enregistrer** :

![Choix d'une autorisation à ajouter](../../images/permissions-add.png)

- **Enregistrer** est désactivé tant qu'il n'y a rien à enregistrer.
- **Quitter** ferme la fenêtre ; s'il y a des modifications non enregistrées, une confirmation vous est d'abord demandée, pour qu'aucune modification ne soit perdue par
  accident.
- Une autorisation que vous supprimez reste dans le tableau jusqu'à l'enregistrement, et n'est supprimée définitivement qu'à ce moment-là. Avant cela, vous pouvez la
  récupérer en fermant la fenêtre avec **Quitter** sans enregistrer.

Après l'enregistrement, la page de l'utilisateur est rechargée s'il est connecté, de sorte que les boutons et les sections qui dépendent des
autorisations apparaissent ou disparaissent aussitôt. Votre propre page n'est pas rechargée, même si vous modifiez vos propres autorisations.

<a id="settings-of-a-permission"></a>

## Paramètres d'une autorisation

Certaines autorisations ont des paramètres propres à l'utilisateur, et non à l'ensemble de l'installation. La ligne d'une telle autorisation
commence par une flèche : cliquez dessus pour déplier les paramètres (ils sont repliés à l'ouverture de la fenêtre, et une autorisation que vous
venez d'ajouter est dépliée), cliquez à nouveau pour les replier. Le repliage sert uniquement à garder une longue liste lisible ; il ne change
rien et ne compte pas comme une modification non enregistrée.

![Les paramètres de l'autorisation Assistant d'aide](../../images/permissions-settings.png)

**Assistant d'aide**, **Agents** et **Notifications** en ont. Ceux de l'assistant d'aide :

| Paramètre | |
|---|---|
| **Appliquer les limites** | Pour un modèle partagé, indique si les questions de l'utilisateur sont décomptées de sa limite et de son utilisation comme toute autre requête, voir [Qui paie](help-assistant.md#who-pays). Désactivé par défaut. |
| **Autoriser la navigation dans l'interface** | Permet à l'assistant d'ouvrir une section, de sélectionner un onglet ou d'ouvrir la boîte de dialogue d'ajout quand l'utilisateur lui demande de lui montrer le chemin, voir [Montrer le chemin](help-assistant.md#showing-the-way). Désactivé par défaut. |

Ceux des agents ; un champ vide correspond à la valeur par défaut :

| Paramètre | |
|---|---|
| **Nombre maximal d'agents** | Le nombre d'agents que l'utilisateur peut avoir, clones compris. Cinq si le champ est vide. Zéro permet à l'utilisateur de conserver et d'exécuter ses agents, mais pas d'en créer ou d'en cloner un autre. Un agent supprimé libère sa place. |
| **Exécutions simultanées** | Le nombre d'exécutions de l'utilisateur qui peuvent fonctionner en même temps. Une seule si le champ est vide. |
| **Requêtes simultanées au modèle (par exécution)** | Le nombre de requêtes au modèle qu'une exécution peut avoir en cours en même temps, l'agent et ses [sous-agents](../agents.md#sub-agents) réunis. Une seule si le champ est vide : pendant qu'un sous-agent interroge le modèle, l'agent attend, et inversement. Une valeur plus élevée permet aux sous-agents de travailler en parallèle avec l'agent (le modèle de l'agent peut aussi avoir son propre [plafond de requêtes](../inference-providers.md#general-settings), qui s'applique également). |
| **Budget de jetons d'une exécution** | Le nombre maximal de jetons (envoyés et générés) qu'une exécution de l'utilisateur peut dépenser. Vide ou zéro signifie aucune limite. |
| **Copies de travail** | Le nombre de copies de travail de livres que les exécutions de l'utilisateur conservent en même temps. Une exécution non terminée garde sa copie, même en pause, et la rend lorsqu'elle est terminée, arrêtée ou supprimée. Vide ou zéro signifie aucune limite hormis le nombre d'agents. |
| **Fichier le plus grand (Ko)** | La taille maximale d'un fichier qu'un agent de l'utilisateur peut écrire dans son espace de travail. 1024 (1 Mo) si le champ est vide. |
| **Taille de l'espace de travail (Mo)** | La place que peut occuper l'ensemble des fichiers dans l'espace de travail d'un agent de l'utilisateur. 20 si le champ est vide. |
| **Fichiers dans un espace de travail** | Le nombre de fichiers que peut contenir l'espace de travail d'un agent de l'utilisateur, les dossiers ne comptent pas. 500 si le champ est vide. |
| **Points de contrôle d'une exécution (Mo)** | La place que peuvent occuper tous les [points de contrôle](../agents.md#checkpoints) d'une exécution (points de restauration de la copie de travail et de son espace de travail) ; une partie est réservée aux points automatiques. 100 si le champ est vide. |

![Les paramètres de l'autorisation Agents](../../images/permissions-settings-agents.png)

Celui des notifications :

| Paramètre | |
|---|---|
| **Autoriser les adresses de cette machine et des réseaux privés** | Une sous-autorisation : la case ne peut être cochée que lorsque **Notifications** est accordée (elle est grisée sinon, et retirer l'autorisation la décoche). Sans elle, seules les adresses sur Internet sont appelées : ni `localhost`, ni un réseau privé (`10.x.x.x`, `172.16-31.x.x`, `192.168.x.x`), ni une adresse lien-local ou partagée (`169.254.x.x`, où les hébergeurs cloud placent leur service de métadonnées, `100.64-127.x.x`), ni les adresses locales uniques d'IPv6. Cochez-la pour un utilisateur dont le ntfy ou le Gotify tourne sur la même machine ou sur votre propre réseau. Désactivée par défaut. Un nom est vérifié d'après les adresses vers lesquelles il est résolu : un nom qui pointe vers une adresse privée est donc refusé aussi, de même qu'un nom introuvable. |

Les administrateurs n'ont besoin ni de l'autorisation ni de la sous-autorisation : ils reçoivent les messages et peuvent utiliser des adresses locales. Sur un
serveur partagé avec des personnes en qui vous n'avez pas entièrement confiance, laissez la sous-autorisation désactivée : sinon le serveur enverrait des requêtes à
tout ce que l'utilisateur saisit, à l'intérieur de votre réseau.

<a id="when-permissions-were-introduced"></a>

## Quand les autorisations ont été introduites

Avant les autorisations, **Les utilisateurs peuvent créer leurs propres modèles** et l'interrupteur **Activé** de l'assistant d'aide (avec
**Appliquer les limites** et **Autoriser la navigation dans l'interface**) étaient des paramètres de l'ensemble de l'installation. Marginalia les a transformés
en autorisations lors de sa mise à jour : chaque utilisateur qui existait alors a reçu **Créer ses propres modèles** si tout le monde pouvait créer
des modèles (ce qui était le cas par défaut), et **Assistant d'aide** avec les deux mêmes paramètres si l'assistant était activé. Rien
ne change pour eux tant que vous ne le modifiez pas ; les utilisateurs que vous ajoutez désormais commencent sans aucune autorisation.
