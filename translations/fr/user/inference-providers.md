---
label: Fournisseurs d'inférence
order: 980
icon: server
---

# Fournisseurs d'inférence

Un fournisseur d'inférence est une connexion à un modèle : l'adresse de l'API, la clé d'API, le modèle et ses limites. Chaque livre utilise un fournisseur. Vous pouvez en avoir autant que vous le souhaitez, par exemple un grand modèle dans le cloud pour le récit et un petit modèle local pour vos essais, et faire passer un livre de l'un à l'autre à tout moment.

Les fournisseurs sont rattachés à votre compte. Les autres utilisateurs ne voient ni vos fournisseurs ni leurs clés d'API. Les clés d'API sont enregistrées sous forme chiffrée (voir [Le dossier de données](administration/index.md#the-data-folder)).

Pour ajouter un fournisseur, il faut la permission **Créer ses propres modèles**, qu'un administrateur vous accorde (les administrateurs l'ont toujours, voir [Permissions](administration/permissions.md)). Sans elle, vous ne pouvez utiliser que les fournisseurs que les administrateurs [partagent](#shared-providers) avec vous ; le bouton **Ajouter un fournisseur d'inférence** n'est pas affiché.

![L'onglet Inference Providers](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## API prises en charge

Marginalia fonctionne avec toute API qui implémente l'interface **OpenAI Chat Completions** (`/v1/chat/completions`, avec diffusion en continu). C'est le cas de la plupart des services et des serveurs locaux :

| Service | URL OpenAI |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM proxy | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

Les ports indiqués sont ceux par défaut de chaque serveur ; utilisez ceux sur lesquels votre serveur fonctionne réellement.

!!!warning Port 8080
La version Docker de Marginalia utilise elle aussi le port 8080. Si vous exécutez llama.cpp sur la même machine, démarrez-le sur un autre port (`llama-server --port 8081`).
!!!

!!!
Avec la [version Docker](getting-started/docker-server.md), `localhost` désigne le conteneur de Marginalia. Utilisez `http://host.docker.internal:<port>/v1` pour un serveur de modèles situé sur la même machine, voir [Modèles sur la même machine](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Ajouter un fournisseur

Ouvrez l'onglet **Fournisseurs d'inférence** et cliquez sur **Ajouter un fournisseur d'inférence**. Les fournisseurs existants se modifient avec le bouton en forme de crayon et se suppriment avec le bouton en forme de corbeille. Le bouton de clonage (deux feuilles) crée une copie d'un fournisseur sous un nom que vous
confirmez (celui de l'original suivi de *(Copy)*) : la copie a la même adresse, le même modèle, la même **Clé d'API** (ou les mêmes réglages de
l'extension), le même raisonnement, les mêmes limites de jetons et les mêmes paramètres ; ajouter un second modèle du même service ne demande donc qu'un nom et un clic.
La copie n'est pas partagée et n'a ni limites ni consommation propres. Vous ne pouvez cloner que vos propres fournisseurs (pas un fournisseur partagé par
un administrateur, dont vous ne devez pas voir la clé), et seulement si vous avez le droit de créer des fournisseurs.

En haut de la boîte de dialogue :

| Champ | |
|---|---|
| **Nom** | Le nom que vous donnez au fournisseur, affiché lorsque vous choisissez un modèle pour un livre. Indiquez-y le modèle, par exemple `OpenRouter - Claude Sonnet`. |
| **Type** | Le genre d'API : **Compatible OpenAI**, ou **Extension** pour un fournisseur apporté par une [extension](extensions/index.md) (ce type n'est proposé que lorsqu'une telle extension est chargée, par exemple [Google Gemini](extensions/google-genai.md) ou [Anthropic Claude](extensions/anthropic.md)). Le type ne peut plus être changé une fois le fournisseur créé. |
| **Fournisseur** | Uniquement pour le type **Extension** : l'extension dont provient ce fournisseur. Ses propres réglages remplissent l'onglet *Paramètres par type*. |
| **Limite de classification du contenu** | Vide (aucune limite), **Tout public**, **Adulte** ou **Explicite** : les lorebooks classés au-dessus, ainsi que leurs sous-lorebooks, ne sont jamais envoyés à ce modèle, pas plus que les entrées et les sections d'entrées classées au-dessus. Voir [Classifications de contenu](lorebooks/lorebooks.md#content-ratings). Un clone conserve la limite. |

<a id="per-type-settings"></a>

### Paramètres par type

![Paramètres par type avec la liste des modèles chargée](../images/inference-provider.png)

L'onglet est plus haut que la boîte de dialogue et défile. Les champs du bas :

![Délai d'attente, nouvelles tentatives, paramètres supplémentaires et Tester la connexion](../images/inference-provider-2.png)

| Champ | |
|---|---|
| **URL OpenAI (se termine par /v1)** | L'adresse de base de l'API, voir [le tableau ci-dessus](#supported-apis). Sans `/chat/completions`. |
| **Clé d'API** | La clé du service. En général, un serveur local ne la vérifie pas : laissez le champ vide et Marginalia envoie la valeur de remplacement `none`. |
| **Modèle** | Le modèle à utiliser. Cliquez sur **Actualiser** pour charger la liste des modèles depuis l'API, ou saisissez vous-même l'identifiant du modèle (par exemple `anthropic/claude-sonnet-4.5` sur OpenRouter). |
| **Délai d'attente (secondes)** | Combien de temps attendre que l'API réponde, puis qu'elle envoie la suite du texte une fois qu'elle a commencé à écrire. La valeur par défaut est 300. Les modèles de raisonnement peuvent avoir besoin de plusieurs minutes avant le premier texte ; une requête qui ne reçoit rien pendant cette durée échoue avec un message de dépassement du délai (la réflexion d'un modèle compte comme du texte, un modèle qui continue de réfléchir n'est donc pas coupé). Une modification s'applique dès la requête suivante, y compris pour un agent en cours de travail. |
| **Nouvelles tentatives** | Combien de fois une requête est répétée lorsque l'API répond par une limite de débit (429) ou une erreur du serveur (5xx), ou qu'elle est injoignable. L'attente entre les tentatives s'allonge, et un en-tête `Retry-After` de l'API est respecté. La valeur par défaut est 2, 0 désactive les nouvelles tentatives. Seul le début d'une requête est retenté, un texte déjà arrivé n'est jamais écrit deux fois. Les [annotations](books/annotations.md), le [Knowledge Tracker](extensions/knowledge-tracker.md) et le [State Tracker](extensions/state-tracker.md) redemandent aussi, autant de fois, lorsque la réponse du modèle est arrivée mais est illisible (un JSON mal formé). |
| **Tokeniseur** | La façon dont Marginalia compte les jetons des textes pour ce fournisseur. **Automatique** (par défaut) essaie l'un après l'autre les points d'accès de tokenisation du serveur (OpenAI, llama.cpp, LiteLLM), utilise le premier qui répond, et recourt à une estimation locale quand aucun ne répond. Choisissez-en un pour n'utiliser que celui-là, ou **LOCAL_TOKKIT** pour l'estimation locale, qui n'appelle jamais le serveur (utile quand le comptage obligerait le serveur à charger un autre modèle). Un modèle doté d'un **Verrou GPU** est compté de lui-même avec l'estimation locale tant que le GPU est occupé par autre chose : le comptage ne le charge donc jamais en dehors de son tour sur le GPU. Un tokeniseur fourni par un plugin figure aussi dans cette liste ; il reçoit l'adresse, le modèle et le texte, jamais la clé d'API, et seulement si vous le choisissez. **Tester le tokeniseur** compte un texte d'exemple avec ce que le fournisseur essaierait et affiche la réponse de chacun. Lorsque vous créez un fournisseur, un tokeniseur de plugin qui convient à l'adresse est présélectionné tant que vous n'en choisissez pas un vous-même. |
| **Renvoyer la réflexion** | Indique si le modèle reçoit à nouveau sa propre réflexion dans la requête suivante, voir [Renvoyer la réflexion](#send-the-thinking-back). Uniquement pour les fournisseurs compatibles OpenAI : les fournisseurs Anthropic et Google envoient d'eux-mêmes ce dont leurs API ont besoin. |
| **Paramètres supplémentaires** | Un objet JSON contenant des champs en plus pour chaque requête envoyée à ce fournisseur, par exemple `{"top_k": 40, "min_p": 0.05}` pour un serveur local, ou `{"provider": {"order": ["anthropic"]}}` pour OpenRouter. Un champ défini ici l'emporte sur le même réglage venant du [protocole](protocols.md) (par exemple `temperature`) ou de la limite de réponse (`max_completion_tokens`). Doit être un objet JSON valide ou rester vide. |

Lorsque vous modifiez un fournisseur existant, la clé d'API n'est plus affichée. Elle est conservée telle quelle, sauf si vous cliquez sur
**Réinitialiser la clé d'API** et en saisissez une nouvelle.

**Actualiser** demande à l'API sa liste de modèles (`/v1/models`) avec l'URL et la clé du formulaire. En cas d'échec avec le message
*Failed to download model list*, vérifiez l'URL (elle doit se terminer par `/v1`), la clé, et que le serveur est en marche.
Certains services ne fournissent pas la liste des modèles ; saisissez alors l'identifiant du modèle.

**Tester la connexion** vérifie les valeurs du formulaire sans les enregistrer : ce bouton demande à l'API sa liste de modèles, puis une
réponse d'un seul jeton au **Modèle** sélectionné, sans nouvelles tentatives. Un message de réussite signifie que l'URL, la clé et le modèle fonctionnent
ensemble. Un échec en indique la cause (voir [Messages d'erreur](#error-messages)). Certains services n'ont pas de liste de modèles ; le
test n'a alors besoin que de la réponse d'un seul jeton.

<a id="general-settings"></a>

### Paramètres généraux

![Paramètres généraux d'un fournisseur d'inférence](../images/inference-provider-general.png)

| Champ | |
|---|---|
| **Taille maximale du contexte** | Obligatoire. Le nombre total de jetons que le modèle accepte, prompt et réponse réunis. |
| **Nombre maximal de jetons de réponse** | Obligatoire. La réponse la plus longue que le modèle peut écrire. Envoyé à l'API sous la forme `max_completion_tokens`, et cette part du contexte est réservée à la réponse. Doit être inférieur à la *Taille maximale du contexte*. |
| **Connexions** | Combien de requêtes peuvent être en cours vers ce modèle en même temps : toutes, de tous les utilisateurs et de toute nature (votre génération, une requête annexe, une traduction, une annotation, les [agents](agents.md#one-model-several-agents), les plugins). Les autres attendent leur tour, dans l'ordre d'arrivée ; une génération qui doit attendre affiche *Waiting for the model: N requests before this one*, et **Arrêter** la retire de la file. **1** (par défaut) pour un serveur local à un seul emplacement (un GPU) ; un modèle dans le cloud qui répond à plusieurs requêtes à la fois peut en avoir davantage, ce qui permet à une requête annexe de s'exécuter à côté d'une génération. |
| **Verrou GPU** | Uniquement si l'administrateur a configuré des [GPU](administration/gpus.md) : le verrou du GPU sur lequel tourne ce modèle, lorsque la carte est partagée avec d'autres modèles ou avec des serveurs d'images et de voix. Chaque requête attend alors son tour sur le GPU (compté avec les requêtes qui la précèdent) et, quand le GPU est occupé par autre chose, le libère et charge d'abord ce modèle selon les étapes du verrou. Vide : aucun verrou. |
| **Multimodal (accepte les images)** | Le modèle comprend les images : les [images des entrées de lorebook](lorebooks/lorebooks.md#editing-in-full-screen) utilisées par un tour sont donc envoyées avec leur texte. Désactivé par défaut : ne l'activez que pour un modèle qui accepte les images ; un modèle sans vision refuse la requête et le tour échoue. Les images des entrées du bloc de lore sont placées dans un message à part, juste après le prompt système (avec une courte réponse du modèle), les autres avec votre prompt. |
| **Placement des images** | (avec *Multimodal*) L'endroit où vont les images. *Dans le message système* (compatible OpenAI uniquement) : les images du bloc de lore vont dans le message système lui-même, à côté du texte du lore ; uniquement pour un serveur et un modèle de conversation (chat template) qui acceptent les images à cet endroit, la plupart ne le font pas et la requête échoue. *Avant le texte du message de l'utilisateur* : chaque image précède le texte de son message, comme le veut Gemma 4. *Après le texte du message de l'utilisateur* (par défaut) : après ce texte. L'audio et les fichiers suivent toujours le texte. |
| **Définitions des fonctions** | L'endroit où le modèle lit les fonctions qu'il peut appeler (dans les [agents](agents.md), les requêtes annexes et les plugins qui proposent des fonctions). *Dans le message système* (par défaut) : uniquement comme outils de la requête, que le modèle de conversation (chat template) place dans le tour système. *Avant* / *Après le texte du message de l'utilisateur* : elles sont en plus écrites en toutes lettres au début ou à la fin du dernier message de l'utilisateur. Les outils sont toujours envoyés eux aussi, le serveur en a besoin pour reconnaître un appel. |
| **Règle des appels de fonction**, **Placement de la règle** | Une règle ajoutée à chaque requête qui propose des fonctions, pour les modèles qui écrivent un appel sous forme de texte dans leur réponse au lieu de le faire, ou qui cessent d'appeler les fonctions. Par exemple : *You act only through function calls. Never write a call as text in your reply; to use a function, call it.* Le placement indique où elle va : dans le message système, ou au début ou à la fin du dernier message de l'utilisateur (par défaut) ; Gemma 4 la suit bien mieux dans le message de l'utilisateur. Vide : aucune règle. |
| **Fusionner les rôles consécutifs** | Avant l'envoi d'une requête, les messages consécutifs de même rôle (utilisateur, utilisateur, utilisateur) sont réunis en un seul message, séparés par une ligne vide. Utilisez cette option avec un serveur llama.cpp et un modèle à attention par fenêtre glissante (Gemma) lorsqu'un plugin insère un bloc sous forme de message de l'utilisateur juste avant votre dernier message (par exemple le Knowledge Tracker ou le State Tracker) : le bloc devient alors le début du dernier message de l'utilisateur, là où llama.cpp garde un point de contrôle du prompt, si bien que l'histoire qui le précède reste en cache et que seule la fin est relue. Les appels de fonction et leurs résultats ne sont jamais réunis, pas plus que deux messages qui contiennent tous deux des images. |
| **Nécessite un jailbreak**, **Prompt de jailbreak** | Un prompt supplémentaire pour les modèles qui refusent d'écrire certains contenus. Lorsque la case est cochée, le prompt de jailbreak est placé tout au début du prompt. |
| **Activer le raisonnement**, **Effort de raisonnement** | Pour les modèles de raisonnement (« thinking »), voir [Modèles de raisonnement](#reasoning-models). |

Marginalia réserve à la réponse la part du contexte indiquée par **Nombre maximal de jetons de réponse** et remplit le reste avec le prompt :
les modèles de prompt, les entrées de [lorebook](lorebooks/index.md) et les [résumés](books/summaries.md) sont pris en compte, et les parties
les plus anciennes de l'histoire qui ne tiennent pas sont laissées de côté. Avec un contexte de 32 000 jetons et des réponses d'au plus 2 000 jetons,
le prompt dispose de 30 000 jetons.

Reprenez la **Taille maximale du contexte** dans la documentation du service, et réglez-la un peu plus bas : les comptages de jetons ne sont pas
toujours exacts, et une requête qui dépasse la limite réelle échoue. Un [protocole](protocols.md) peut abaisser les deux limites
pour certains livres, mais pas les relever.
<a id="error-messages"></a>

## Messages d'erreur

Lorsque l'API refuse une requête, Marginalia indique ce qu'il faut corriger au lieu d'afficher une erreur interne, puis reproduit ce que
l'API a elle-même répondu :

![Une erreur du fournisseur affichée à l'utilisateur](../images/error-dialog.png)

| Message | Cause |
|---|---|
| *The provider rejected the API key.* | **Clé d'API** erronée, expirée ou absente. |
| *La clé d'API n'est pas autorisée à utiliser ce modèle ou ce point d'accès.* | La clé est valide, mais n'a pas accès au modèle. |
| *The provider does not know the configured model.* | **Modèle** erroné ; utilisez **Actualiser** pour voir les noms que l'API connaît. |
| *Nothing was found at the configured URL.* | **OpenAI URL** erronée ; elle se termine généralement par `/v1`. |
| *The prompt does not fit into the context of the model.* | La **Taille maximale du contexte** dépasse ce que le modèle accepte réellement. Réduisez-la. |
| *The provider is limiting requests.* | Limite de débit atteinte ou quota épuisé, même après les nouvelles tentatives. |
| *The provider failed to process the request.* | Le service rencontre un problème (5xx), même après les nouvelles tentatives. |
| *The provider did not answer in time.* | Augmentez le **Délai d'attente (secondes)** ou vérifiez le serveur. |
| *Cannot connect to the provider.* | Le serveur n'est pas lancé ou n'est pas joignable depuis Marginalia, ou l'URL contient une faute de frappe. |
| *The provider rejected the request.* | Un autre refus, souvent dû à un champ non pris en charge dans les **Paramètres supplémentaires** ou à un raisonnement que le modèle ne gère pas. |

<a id="warning-before-sending"></a>

## Avertissement avant l'envoi

Marginalia ne remplit le contexte qu'à hauteur de la **Taille maximale du contexte** moins le **Nombre maximal de jetons de réponse**. Si le prompt terminé
dépasse tout de même cette limite (par exemple parce qu'une extension a ajouté du texte, ou parce que le décompte des jetons était faux), un avertissement affiche
les tailles estimées avant l'envoi de la requête. La requête est envoyée malgré tout ; l'API peut la refuser ou tronquer le prompt.

![L'avertissement concernant un prompt qui risque de ne pas tenir](../images/context-warning.png)

<a id="reasoning-models"></a>

## Modèles à raisonnement

Les modèles à raisonnement réfléchissent avant de répondre. Lorsque **Activer le raisonnement** est coché, Marginalia envoie à l'API
l'**Effort de raisonnement** choisi (*Aucun*, *Faible*, *Moyen* ou *Élevé*) sous la forme `reasoning_effort`. Un effort plus important donne généralement
un texte mieux construit, mais des réponses plus lentes et plus coûteuses. Toutes les API ne prennent pas ce paramètre en charge ; si les requêtes
échouent lorsque le raisonnement est activé, désactivez-le.

Certains modèles attendent d'autres valeurs : le modèle de conversation (chat template) d'un modèle local peut demander `xhigh` ou `off`, et refuser `medium`. Choisissez
*Personnalisé* et saisissez la valeur dans **Effort de raisonnement personnalisé** ; elle est envoyée exactement telle que vous l'écrivez (rien n'est envoyé tant que
le champ est vide). Les fournisseurs des extensions (Anthropic, Google Gen AI, Grok) n'utilisent pas ce texte et laissent le modèle
réfléchir selon son réglage par défaut.

Lorsque le modèle renvoie son raisonnement (sous la forme `reasoning_content` ou `reasoning`, selon le serveur), celui-ci est affiché
au-dessus de la partie générée, sous **Voir le raisonnement**. Le raisonnement ne fait pas partie de l'histoire et n'est pas renvoyé au
modèle, sauf si vous réglez **Renvoyer la réflexion** (ci-dessous).

<a id="send-the-thinking-back"></a>

### Renvoyer la réflexion

**Renvoyer la réflexion** (dans les *Paramètres par type* d'un fournisseur compatible OpenAI) détermine si la réflexion du modèle lui est retournée, en tant que `reasoning_content` de son
message précédent, dans la requête suivante :

| Valeur | |
|---|---|
| **Jamais** (par défaut) | La réflexion n'est jamais renvoyée. C'est le bon choix pour la plupart des modèles et des serveurs, ainsi que pour les API qui refusent un champ inconnu. |
| **Entre les appels d'outils** | Uniquement tant que les appels d'outils d'une même réponse se poursuivent : le modèle qui a appelé un outil récupère sa propre réflexion avec le résultat. Un nouveau message de votre part repart sans l'ancienne réflexion. C'est ce que Google demande pour Gemma 4 (*les réflexions ne doivent pas être retirées entre les appels de fonction*, mais retirées entre les tours). |
| **Toujours** | Également avec les réponses antérieures qui comportent une réflexion, là où la conversation la conserve (c'est le cas de l'assistant d'intrigue de l'Arc Outline). Un serveur dont le modèle de conversation supprime de lui-même l'ancienne réflexion, comme celui de Gemma 4, l'ignore. |

Ce réglage s'applique à la boucle d'outils (l'assistant d'intrigue, les générateurs qui utilisent des outils) et aux agents : un agent récupère la réflexion de
ses passes précédentes tant que les appels d'outils d'un même tour se poursuivent (la réflexion est conservée avec le message dans la
console, pas dans le message enregistré). Le serveur doit accepter ce champ : c'est le cas de llama.cpp (il lit
`reasoning_content`, et non `reasoning`), y compris derrière LiteLLM ; un fournisseur qui rejette les champs de message inconnus renvoie une erreur,
laissez alors le réglage sur *Jamais*.

![Raisonnement d'une partie générée](../images/reasoning-view.png)

Le raisonnement est décompté de la réponse : accordez aux modèles à raisonnement un **Nombre maximal de jetons de réponse** plus élevé, faute de quoi le texte risque d'être
tronqué après un long raisonnement.

<a id="token-counting"></a>

## Décompte des jetons

Marginalia compte les jetons pour déterminer quelle part de l'histoire peut tenir dans le prompt. Il interroge le fournisseur quand c'est possible,
et essaie les méthodes suivantes dans l'ordre :

1. le point d'accès de décompte des jetons d'OpenAI (`/v1/responses/input_tokens`),
2. le point d'accès `/tokenize` de llama.cpp,
3. le point d'accès `/tokenize` de LiteLLM,
4. le point d'accès `/v1/messages/count_tokens` de LiteLLM (pour les modèles Anthropic),
5. une estimation locale avec le tokeniseur d'OpenAI.

La première méthode qui fonctionne est ensuite conservée. L'estimation locale est proche de la réalité pour la plupart des modèles, mais pas exacte, ce qui
est une raison de plus pour maintenir la **Taille maximale du contexte** un peu en dessous de la limite réelle. Les fournisseurs de type *Extension* comptent
comme le prévoit leur extension ; ceux de [Google Gemini](extensions/google-genai.md) et d'[Anthropic Claude](extensions/anthropic.md) demandent au fournisseur de faire le décompte.

<a id="prompt-cache"></a>

## Cache de prompt

Chaque requête que Marginalia effectue pour un type de travail (une nouvelle partie, une annotation, une réécriture, un résumé...) porte l'en-tête
`X-Session-ID`, une empreinte (hash) identique pour un même utilisateur et un même type. Un serveur ou un proxy qui conserve un cache de prompt peut s'en servir
pour retrouver le cache de la requête précédente de ce type. Un serveur qui ne connaît pas cet en-tête l'ignore. Consultez
[Cache de prompt et identifiant de session](prompt-cache.md), avec un exemple pour un slot de llama.cpp conservé sur disque.

<a id="shared-providers"></a>

## Fournisseurs partagés

Sur une installation à plusieurs utilisateurs, un administrateur peut **partager** un fournisseur : cochez **Partagé avec tous les utilisateurs** dans
la boîte de dialogue du fournisseur (la case n'est visible que par les administrateurs). Chaque utilisateur le trouve alors dans la liste **Modèle**
de ses livres et dans son onglet **Fournisseurs d'inférence**, avec la mention *Partagé* **Oui**. Les utilisateurs peuvent s'en servir, mais ils ne peuvent ni
l'ouvrir, ni voir son adresse ou sa clé d'API, ni le modifier ou le supprimer ; seul son propriétaire le peut. Les livres, les sauvegardes et les restaurations qui font référence à
un fournisseur partagé continuent de fonctionner pour toutes les personnes qui peuvent le voir.

![Un fournisseur partagé dans l'onglet Fournisseurs d'inférence d'un utilisateur ordinaire](../images/provider-shared-user.png)

Partager un fournisseur permet aux autres utilisateurs de consommer le quota que son propriétaire a auprès du service. Pour empêcher les utilisateurs d'ajouter leurs propres
fournisseurs, afin qu'ils ne puissent utiliser que les fournisseurs partagés, consultez
[Utilisateurs et fournisseurs](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Limites des fournisseurs partagés

Un administrateur peut limiter ce que chaque utilisateur est autorisé à faire avec un fournisseur partagé. Dans l'onglet **Fournisseurs d'inférence**, l'administrateur propriétaire d'un fournisseur partagé dispose d'un bouton **Limites** (un utilisateur avec un cadenas) sur la ligne de ce fournisseur, qui ouvre un tableau des limites définies. **Ajouter une limite** en crée une nouvelle : choisissez l'utilisateur et un type de limite.

![Les limites d'un fournisseur partagé](../images/provider-limits.png)

| Type de limite | Signification |
|---|---|
| Unlimited | Aucune limite (comme si aucune n'était définie). |
| Token limit | L'utilisateur peut utiliser jusqu'au nombre de jetons indiqué par période. |
| Not available | L'utilisateur ne peut pas utiliser le fournisseur ; tout ce qui lui enverrait une requête échoue. |

Une **limite de jetons** comporte une **réinitialisation** (quotidienne, hebdomadaire à partir du lundi, ou mensuelle ; périodes calendaires dans le fuseau horaire du serveur) et trois limites, chacune pouvant être laissée vide pour ne rien limiter : les jetons **envoyés**, les jetons **générés** et les deux réunis (**au total**). La première atteinte bloque l'utilisateur jusqu'à la réinitialisation suivante. Si les trois sont renseignées, la somme des limites des jetons envoyés et générés ne doit pas être inférieure au total (le total ne pourrait alors jamais être atteint), sans quoi la boîte de dialogue refuse d'enregistrer. Par exemple, un total de 100,000 avec 100,000 envoyés et 20,000 générés convient, mais pas un total de 100,000 avec 20,000 envoyés et 10,000 générés.

![Ajout d'une limite](../images/provider-limit-edit.png)

Rien n'est réinitialisé par une minuterie : le compte des jetons utilisés repart de zéro lorsque l'utilisateur se sert du fournisseur (ou consulte ses limites) pour la première fois au cours d'une nouvelle période. La taille d'une requête est connue avant son envoi ; une requête dont le prompt ferait dépasser à l'utilisateur la limite des jetons **envoyés** ou la limite **au total** est donc refusée (le prompt est mesuré avec la propre estimation de Marginalia, qui peut différer un peu du compte du service). Les jetons **générés** ne sont pas connus à l'avance : ils sont comptés à la fin de la requête, si bien que l'utilisateur n'est bloqué qu'une fois la limite atteinte, et que la dernière réponse peut la dépasser. Les utilisateurs qui n'ont pas de limite dans le tableau ne sont pas limités.

Pour empêcher les jetons générés de dépasser la limite, cochez **Hard limit** (disponible uniquement avec une limite des jetons générés). Une requête réserve la place nécessaire à la plus grande réponse qu'elle autorise (le **Max Response Size** du fournisseur, ou celui du protocole s'il est plus bas) et, avec une limite stricte, elle est refusée lorsque cette réserve ne tient pas dans ce qui reste de la limite des jetons générés. Une limite stricte inférieure à la taille de réponse du fournisseur refuse donc toutes les requêtes ; le tableau et les informations de l'utilisateur affichent *stricte* à côté d'une telle limite. La limite stricte ne porte que sur les jetons générés : la limite **au total** peut encore être dépassée par la dernière réponse.

Chaque utilisateur voit les fournisseurs partagés dans son onglet sous forme de lignes en lecture seule. Le bouton **info** (le cercle avec un *i*) d'un fournisseur partagé affiche sa propre limite : ce qu'il a utilisé au cours de la période, les limites et la date de leur réinitialisation. Lorsqu'une limite est atteinte, l'éditeur d'histoire, les résumés et les extensions affichent une erreur au lieu d'envoyer la requête.

![Les limites que voit un utilisateur, avec ce qui a été utilisé pendant la période](../images/provider-limit-info.png)

<a id="usage"></a>

## Utilisation

L'onglet **Fournisseurs d'inférence** indique, pour chaque fournisseur, les **Jetons envoyés** (le prompt, « prefill ») et les **Jetons générés** (la réponse, raisonnement compris) que vous avez utilisés avec lui, cumulés sur l'ensemble de vos livres, résumés et extensions. Un fournisseur partagé tient un compte distinct pour chaque utilisateur : vous ne voyez donc que votre part.

Les administrateurs disposent en outre, dans cet onglet, d'un bouton **Utilisation par utilisateur**, qui ouvre un tableau de ce que chaque utilisateur a consommé chez chaque fournisseur (jetons envoyés, jetons générés, requêtes et date de la dernière).

![Utilisation par utilisateur](../images/provider-usage.png)

Les chiffres sont ceux que communique le service. Lorsqu'un service ne les communique pas (ou que vous interrompez une requête en cours), le compte est établi avec l'estimation locale décrite dans [Comptage des jetons](#token-counting) ; ces chiffres sont alors approximatifs. Une requête qui échoue avant l'arrivée du moindre texte n'est pas comptée. À moins qu'un administrateur n'ait défini pour vous une [limite](#limits-of-shared-providers) sur un fournisseur partagé, ces comptes sont purement informatifs.

!!!
Marginalia demande au service de communiquer le nombre de jetons (`stream_options` avec `include_usage`). Pour modifier cela pour un fournisseur, placez votre propre `stream_options` dans ses **Paramètres supplémentaires**, par exemple `{"stream_options": {"include_usage": false}}` : cela remplace ce qu'envoie Marginalia, et l'estimation locale est utilisée.
!!!

<a id="using-a-provider-in-a-book"></a>

## Utiliser un fournisseur dans un livre

Chaque livre a son modèle dans le champ **Modèle** de son onglet **À propos**. Pour utiliser un fournisseur pour tous les nouveaux livres, sélectionnez-le comme **Modèle par défaut** dans l'onglet **Paramètres**. Le changement de fournisseur d'un livre prend effet à la prochaine partie générée ; les parties écrites auparavant restent telles quelles.

<a id="troubleshooting"></a>

## Dépannage

| Problème | Points à vérifier |
|---|---|
| *Failed to download model list* | L'URL se termine par `/v1`, la clé d'API, le serveur est en marche et accessible depuis Marginalia. Saisissez l'identifiant du modèle si le service n'a pas de liste de modèles. |
| *The provider did not answer in time.* | Augmentez le **Délai d'attente (secondes)** du fournisseur ; les modèles de raisonnement peuvent avoir besoin de plusieurs minutes. |
| *The provider is limiting requests.* | Patientez, ou augmentez les **Nouvelles tentatives**. |
| *Le livre n'a pas de modèle.* | Le livre n'a pas de fournisseur. Sélectionnez-en un dans **À propos → Modèle**. |
| *La limite de contexte est insuffisante.* | Le prompt sans aucun texte de l'histoire ne tient pas dans le contexte diminué des jetons de réponse. Augmentez la **Taille maximale du contexte** (ou le **Nombre maximal de jetons de contexte** du protocole), réduisez le **Nombre maximal de jetons de réponse**, ou raccourcissez les modèles de prompt et les entrées du lorebook. |
| Le texte s'arrête au milieu | Le **Nombre maximal de jetons de réponse** (ou le **Nombre maximal de jetons de réponse** du protocole) est trop bas, en particulier pour les modèles de raisonnement. |
| Erreurs de l'API avec le raisonnement activé | L'API ne prend pas en charge `reasoning_effort`. Désactivez **Activer le raisonnement**. |
