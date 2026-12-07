---
label: Fournisseurs d'inférence
order: 980
icon: server
---

# Fournisseurs d'inférence

Un fournisseur d'inférence est une connexion à un modèle : l'adresse de l'API, la clé d'API, le modèle et ses limites. Chaque
livre utilise un fournisseur. Vous pouvez en avoir autant que vous le souhaitez, par exemple un grand modèle dans le cloud pour l'histoire et un petit
modèle local pour les essais, et faire passer un livre de l'un à l'autre à tout moment.

Les fournisseurs sont rattachés à votre compte. Les autres utilisateurs ne les voient pas, pas plus que leurs clés d'API. Les clés d'API sont enregistrées sous forme chiffrée (voir
[Le dossier de données](administration/index.md#the-data-folder)).

Pour ajouter un fournisseur, il faut l'autorisation **Create own models**, qu'un administrateur vous accorde (les administrateurs l'ont
toujours, voir [Autorisations](administration/permissions.md)). Sans elle, vous ne pouvez utiliser que les fournisseurs que les
administrateurs [partagent](#shared-providers) avec vous ; le bouton **Add Inference Provider** n'est pas affiché.

![L'onglet Inference Providers](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## API prises en charge

Marginalia fonctionne avec toute API qui implémente l'interface **OpenAI Chat Completions** (`/v1/chat/completions`,
avec diffusion en continu). C'est le cas de la plupart des services et des serveurs locaux :

| Service | OpenAI URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| Proxy LiteLLM | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

Les ports indiqués sont ceux par défaut de chaque serveur ; utilisez ceux sur lesquels votre serveur fonctionne réellement.

!!!warning Port 8080
La version Docker de Marginalia utilise elle aussi le port 8080. Si vous exécutez llama.cpp sur la même machine, démarrez-le sur un autre
port (`llama-server --port 8081`).
!!!

!!!
Avec la [version Docker](getting-started/docker-server.md), `localhost` désigne le conteneur Marginalia. Utilisez
`http://host.docker.internal:<port>/v1` pour un serveur de modèles situé sur la même machine, voir
[Modèles sur la même machine](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Ajouter un fournisseur

Ouvrez l'onglet **Inference Providers** et cliquez sur **Add Inference Provider**. Les fournisseurs existants se modifient avec le bouton
en forme de stylo et se suppriment avec le bouton en forme de corbeille. Le bouton de clonage (deux feuilles) crée une copie d'un fournisseur sous un nom que vous
confirmez (celui de l'original suivi de *(Copy)*) : la copie a la même adresse, le même modèle, la même **API key** (ou les réglages de
l'extension), le même raisonnement, les mêmes limites de tokens et les mêmes paramètres. Ajouter un second modèle sur le même service ne demande donc qu'un nom et un clic.
La copie n'est pas partagée et n'a ni limites ni consommation propres. Vous ne pouvez cloner que vos propres fournisseurs (pas un fournisseur partagé par
un administrateur, dont vous ne devez pas voir la clé), et seulement si vous avez le droit de créer des fournisseurs.

En haut de la boîte de dialogue :

| Champ | |
|---|---|
| **Name** | Le nom que vous donnez au fournisseur, affiché lorsque vous choisissez un modèle pour un livre. Mentionnez-y le modèle, par exemple `OpenRouter - Claude Sonnet`. |
| **Type** | Le genre d'API : **OpenAI Compatible**, ou **Extension** pour un fournisseur apporté par une [extension](extensions/index.md) (ce choix n'est proposé que lorsqu'une telle extension est chargée, par exemple [Google Gemini](extensions/google-genai.md) ou [Anthropic Claude](extensions/anthropic.md)). Le type ne peut plus être changé une fois le fournisseur créé. |
| **Provider** | Uniquement pour le type **Extension** : indique de quelle extension vient ce fournisseur. Ses réglages propres remplissent l'onglet *Per Type Settings*. |

### Per Type Settings

![Per Type Settings avec la liste des modèles chargée](../images/inference-provider.png)

L'onglet est plus haut que la boîte de dialogue et se fait défiler. Les champs du bas :

![Délai d'attente, nouvelles tentatives, paramètres supplémentaires et Test Connection](../images/inference-provider-2.png)

| Champ | |
|---|---|
| **OpenAI URL (ends with /v1)** | L'adresse de base de l'API, voir [le tableau ci-dessus](#supported-apis). Sans `/chat/completions`. |
| **Api Key** | La clé du service. Un serveur local ne la vérifie généralement pas : laissez le champ vide et Marginalia envoie la valeur de remplacement `none`. |
| **Model** | Le modèle à utiliser. Cliquez sur **Refresh** pour charger la liste des modèles depuis l'API, ou saisissez vous-même l'identifiant du modèle (par exemple `anthropic/claude-sonnet-4.5` sur OpenRouter). |
| **Timeout (seconds)** | Combien de temps attendre la réponse de l'API, puis la suite du texte une fois qu'elle a commencé à écrire. La valeur par défaut est 300. Les modèles à raisonnement peuvent avoir besoin de plusieurs minutes avant le premier texte ; une requête qui ne reçoit rien pendant cette durée échoue avec un message de dépassement de délai (la réflexion d'un modèle compte comme du texte, un modèle qui continue de réfléchir n'est donc pas interrompu). Un changement s'applique dès la requête suivante, y compris pour un agent au travail. |
| **Retries** | Combien de fois une requête est répétée lorsque l'API répond par une limite de débit (429) ou une erreur du serveur (5xx), ou qu'elle est injoignable. L'attente entre les tentatives s'allonge, et un en-tête `Retry-After` envoyé par l'API est respecté. La valeur par défaut est 2, 0 désactive les nouvelles tentatives. Seul le début d'une requête est retenté : un texte déjà arrivé n'est jamais écrit deux fois. Les [annotations](books/annotations.md), le [Knowledge Tracker](extensions/knowledge-tracker.md) et le [State Tracker](extensions/state-tracker.md) redemandent aussi, autant de fois, lorsque la réponse du modèle est arrivée mais ne peut pas être lue (un JSON cassé). |
| **Tokenizer** | La façon dont Marginalia compte les tokens des textes pour ce fournisseur. **Automatic** (par défaut) essaie l'un après l'autre les points d'accès de tokenisation du serveur (OpenAI, llama.cpp, LiteLLM), utilise le premier qui répond, et recourt à une estimation locale si aucun ne répond. Choisissez-en un pour n'utiliser que celui-là, ou **LOCAL_TOKKIT** pour l'estimation locale, qui n'appelle jamais le serveur (utile quand le comptage obligerait le serveur à charger un autre modèle). Un modèle avec un **GPU lock** est compté d'office avec l'estimation locale tant que le GPU contient autre chose, de sorte que le comptage ne le charge jamais en dehors de son tour sur le GPU. Un tokenizer apporté par un plugin figure aussi dans cette liste ; il reçoit l'adresse, le modèle et le texte, jamais la clé d'API, et seulement si vous le choisissez. **Test tokenizer** compte un texte d'exemple avec ce que le fournisseur essaierait et affiche ce que chacun a répondu. Lorsque vous créez un fournisseur, un tokenizer de plugin qui correspond à l'adresse est présélectionné tant que vous n'en choisissez pas un vous-même. |
| **Send the thinking back** | Détermine si le modèle reçoit sa propre réflexion dans la requête suivante, voir [Send the thinking back](#send-the-thinking-back). Uniquement pour les fournisseurs compatibles OpenAI : les fournisseurs Anthropic et Google envoient d'eux-mêmes ce dont leurs API ont besoin. |
| **Additional Parameters** | Un objet JSON contenant des champs supplémentaires pour chaque requête envoyée à ce fournisseur, par exemple `{"top_k": 40, "min_p": 0.05}` pour un serveur local, ou `{"provider": {"order": ["anthropic"]}}` pour OpenRouter. Un champ défini ici l'emporte sur le même réglage venant du [protocole](protocols.md) (par exemple `temperature`) ou sur la limite de réponse (`max_completion_tokens`). Doit être un objet JSON valide ou rester vide. |

Lorsque vous modifiez un fournisseur existant, la clé d'API n'est plus affichée. Elle est conservée telle quelle, sauf si vous cliquez sur
**Reset Api Key** et en saisissez une nouvelle.

**Refresh** demande à l'API sa liste de modèles (`/v1/models`) avec l'URL et la clé du formulaire. En cas d'échec avec le message
*Failed to download model list*, vérifiez l'URL (elle doit se terminer par `/v1`), la clé, et que le serveur est bien démarré.
Certains services ne listent pas leurs modèles ; saisissez alors l'identifiant du modèle.

**Test Connection** vérifie les valeurs du formulaire sans les enregistrer : il demande à l'API sa liste de modèles, puis une
réponse d'un seul token au **Model** sélectionné, sans nouvelles tentatives. Un message de réussite signifie que l'URL, la clé et le modèle fonctionnent
ensemble. Un échec en indique la cause (voir [Messages d'erreur](#error-messages)). Certains services n'ont pas de liste de modèles ; le
test n'a alors besoin que de la réponse d'un token.

### General Settings

![General Settings d'un fournisseur d'inférence](../images/inference-provider-general.png)

| Champ | |
|---|---|
| **Max Context Size** | Obligatoire. Le nombre total de tokens que le modèle accepte, prompt et réponse réunis. |
| **Max Response Tokens** | Obligatoire. La réponse la plus longue que le modèle peut écrire. Envoyée à l'API sous le nom `max_completion_tokens`, et cette part du contexte est gardée libre pour la réponse. Doit être inférieure à *Max Context Size*. |
| **Connections** | Combien de requêtes peuvent être en cours en même temps vers ce modèle : toutes comptent, quels que soient l'utilisateur et leur nature (votre génération, une requête annexe, une traduction, une annotation, les [agents](agents.md#one-model-several-agents), les plugins). Les autres attendent leur tour, dans l'ordre d'arrivée ; une génération qui doit patienter affiche *Waiting for the model: N requests before this one*, et **Stop** la retire de la file d'attente. **1** (par défaut) pour un serveur local à un seul emplacement (un GPU) ; un modèle dans le cloud qui répond à plusieurs requêtes à la fois peut en avoir davantage, ce qui permet à une requête annexe de s'exécuter à côté d'une génération. |
| **GPU lock** | Uniquement si l'administrateur a configuré des [GPU](administration/gpus.md) : le verrou du GPU sur lequel tourne ce modèle, lorsque la carte est partagée avec d'autres modèles ou avec des serveurs d'images et de parole. Chaque requête attend alors son tour sur le GPU (comptée avec les requêtes qui la précèdent) et, si le GPU contient autre chose, le libère et charge d'abord ce modèle en suivant les étapes du verrou. Vide : pas de verrou. |
| **Multimodal (accepts images)** | Le modèle comprend les images : les [images des entrées de lorebook](lorebooks/lorebooks.md#editing-in-full-screen) utilisées par un tour sont donc envoyées avec leur texte. Désactivé par défaut : ne l'activez que pour un modèle qui accepte les images, car un modèle sans vision refuse la requête et le tour échoue. Les images des entrées du bloc de lore sont placées dans un message à part, juste après le prompt système (avec une courte réponse du modèle), les autres avec votre prompt. |
| **Image placement** | (avec *Multimodal*) L'endroit où vont les images. *In the system message* (compatible OpenAI uniquement) : les images du bloc de lore vont dans le message système lui-même, à côté du texte du lore ; à réserver à un serveur et à un modèle de chat qui y acceptent les images, la plupart ne le font pas et la requête échoue. *Before the text of the user message* : chaque image est placée avant le texte de son message, comme le veut Gemma 4. *After the text of the user message* (par défaut) : après le texte. L'audio et les fichiers suivent toujours le texte. |
| **Function definitions** | L'endroit où le modèle lit les fonctions qu'il peut appeler (dans les [agents](agents.md), les requêtes annexes et les plugins qui proposent des fonctions). *In the system message* (par défaut) : uniquement comme outils de la requête, que le modèle de chat place dans le tour système. *Before* / *After the text of the user message* : elles sont en plus écrites en toutes lettres au début ou à la fin du dernier message utilisateur. Les outils sont toujours envoyés aussi, le serveur en a besoin pour reconnaître un appel. |
| **Function call rule**, **Rule placement** | Une règle ajoutée à chaque requête qui propose des fonctions, pour les modèles qui écrivent un appel sous forme de texte dans leur réponse au lieu de l'effectuer, ou qui cessent d'appeler les fonctions. Par exemple : *Tu agis uniquement au moyen d'appels de fonctions. N'écris jamais un appel sous forme de texte dans ta réponse ; pour utiliser une fonction, appelle-la.* L'emplacement indique où elle va : dans le message système, ou au début ou à la fin du dernier message utilisateur (par défaut) ; Gemma 4 la suit bien mieux dans le message utilisateur. Vide : pas de règle. |
| **Merge subsequent roles** | Avant l'envoi d'une requête, les messages consécutifs de même rôle (utilisateur, utilisateur, utilisateur) sont réunis en un seul message, séparés par une ligne vide. Utilisez cette option avec un serveur llama.cpp et un modèle à attention par fenêtre glissante (Gemma) lorsqu'un plugin insère un bloc sous forme de message utilisateur juste avant votre dernier message (par exemple le Knowledge Tracker ou le State Tracker) : le bloc devient alors le début du dernier message utilisateur, là où llama.cpp conserve un point de contrôle du prompt. L'histoire qui précède reste ainsi en cache et seule la fin est relue. Les appels de fonctions et leurs résultats ne sont jamais réunis, pas plus que deux messages qui contiennent tous deux des images. |
| **Needs Jailbreak**, **Jailbreak Prompt** | Un prompt supplémentaire pour les modèles qui refusent d'écrire certains contenus. Lorsque la case est cochée, le prompt de jailbreak est placé tout au début du prompt. |
| **Enable Reasoning**, **Reasoning Effort** | Pour les modèles à raisonnement (qui « réfléchissent »), voir [Modèles à raisonnement](#reasoning-models). |

Marginalia garde libre dans le contexte la place de **Max Response Tokens** pour la réponse et remplit le reste avec le prompt :
les modèles de prompt, les entrées de [lorebook](lorebooks/index.md) et les [résumés](books/summaries.md) sont pris en compte, et les parties les plus anciennes
de l'histoire qui ne tiennent pas sont laissées de côté. Avec un contexte de 32 000 tokens et des réponses allant jusqu'à 2 000 tokens,
le prompt dispose de 30 000 tokens.

Reprenez la valeur de **Max Context Size** dans la documentation du service, et réglez-la un peu plus bas : les comptages de tokens ne sont pas
toujours exacts, et une requête qui dépasse la limite réelle échoue. Un [protocole](protocols.md) peut abaisser ces deux limites
pour certains livres, mais pas les relever.
<a id="error-messages"></a>

## Messages d'erreur

Lorsque l'API refuse une requête, Marginalia indique ce qu'il faut corriger au lieu d'afficher une erreur interne, suivi de ce que l'API a elle-même répondu :

![Une erreur du fournisseur affichée à l'utilisateur](../images/error-dialog.png)

| Message | Cause |
|---|---|
| *The provider rejected the API key.* | **Api Key** erronée, expirée ou absente. |
| *The API key is not allowed to use this model or endpoint.* | La clé est valide, mais ne donne pas accès au modèle. |
| *The provider does not know the configured model.* | **Model** erroné ; utilisez **Refresh** pour voir les noms que l'API connaît. |
| *Nothing was found at the configured URL.* | **OpenAI URL** erronée ; elle se termine généralement par `/v1`. |
| *The prompt does not fit into the context of the model.* | **Max Context Size** dépasse ce que le modèle accepte réellement. Diminuez-la. |
| *The provider is limiting requests.* | Limite de débit atteinte ou quota épuisé, même après les nouvelles tentatives. |
| *The provider failed to process the request.* | Le service rencontre un problème (5xx), même après les nouvelles tentatives. |
| *The provider did not answer in time.* | Augmentez **Timeout (seconds)**, ou vérifiez le serveur. |
| *Cannot connect to the provider.* | Le serveur n'est pas lancé ou n'est pas accessible depuis Marginalia, ou l'URL contient une faute de frappe. |
| *The provider rejected the request.* | Un autre refus, souvent dû à un champ non pris en charge dans **Additional Parameters** ou à un raisonnement que le modèle ne prend pas en charge. |

<a id="warning-before-sending"></a>

## Avertissement avant l'envoi

Marginalia ne remplit le contexte que jusqu'à **Max Context Size** moins **Max Response Tokens**. Si le prompt terminé reste malgré tout plus grand (par exemple parce qu'une extension a ajouté du texte, ou que le décompte des tokens était inexact), un avertissement affiche les tailles estimées avant l'envoi de la requête. La requête est envoyée quand même ; l'API peut la rejeter ou tronquer le prompt.

![L'avertissement concernant un prompt qui risque de ne pas tenir](../images/context-warning.png)

<a id="reasoning-models"></a>

## Modèles de raisonnement

Les modèles de raisonnement réfléchissent avant de répondre. Lorsque **Enable Reasoning** est cochée, Marginalia envoie à l'API la valeur choisie pour **Reasoning Effort** (*None*, *Low*, *Medium* ou *High*) sous la forme `reasoning_effort`. Un effort plus important donne généralement un texte mieux construit, mais des réponses plus lentes et plus coûteuses. Toutes les API ne prennent pas ce paramètre en charge ; si les requêtes échouent quand le raisonnement est activé, désactivez-le.

Certains modèles acceptent d'autres valeurs : le modèle de conversation (chat template) d'un modèle local peut attendre `xhigh` ou `off`, et refuser `medium`. Choisissez *Custom* et saisissez la valeur dans **Custom Reasoning Effort** ; elle est envoyée exactement telle que vous l'écrivez (rien n'est envoyé tant que le champ est vide). Les fournisseurs des extensions (Anthropic, Google Gen AI, Grok) n'utilisent pas ce texte et laissent le modèle réfléchir avec son réglage par défaut.

Lorsque le modèle renvoie son raisonnement (sous la forme `reasoning_content` ou `reasoning`, selon le serveur), celui-ci est affiché au-dessus de la partie générée, sous **View Reasoning**. Le raisonnement ne fait pas partie de l'histoire et n'est pas renvoyé au modèle, sauf si vous réglez **Send the thinking back** (voir ci-dessous).

<a id="send-the-thinking-back"></a>

### Renvoyer la réflexion

**Send the thinking back** (dans *Per Type Settings* d'un fournisseur compatible OpenAI) détermine si la réflexion du modèle lui est renvoyée, en tant que `reasoning_content` de son message précédent, dans la requête suivante :

| Valeur | |
|---|---|
| **None** (par défaut) | Jamais. Convient à la plupart des modèles et des serveurs, ainsi qu'aux API qui refusent un champ inconnu. |
| **Between tool calls** | Uniquement tant que les appels d'outils d'une même réponse se poursuivent : le modèle qui a appelé un outil récupère sa propre réflexion avec le résultat. Un nouveau message de votre part repart sans l'ancienne réflexion. C'est ce que Google demande pour Gemma 4 (*les réflexions ne doivent pas être supprimées entre les appels de fonctions*, mais supprimées entre les tours de conversation). |
| **Always** | Également avec les réponses précédentes qui comportent une réflexion, là où la conversation la conserve (c'est le cas de l'assistant d'intrigue de l'Arc Outline). Un serveur dont le modèle de conversation supprime de lui-même l'ancienne réflexion, comme celui de Gemma 4, n'en tient pas compte. |

Ce réglage s'applique à la boucle d'outils (l'assistant d'intrigue, les générateurs qui utilisent des outils) et aux agents : un agent récupère la réflexion de ses tours précédents tant que les appels d'outils d'un même tour se poursuivent (la réflexion est conservée avec le message dans la console, et non dans le message enregistré). Le serveur doit accepter ce champ : llama.cpp l'accepte (il lit `reasoning_content`, et non `reasoning`), y compris derrière LiteLLM ; un fournisseur qui rejette les champs de message inconnus échoue, auquel cas laissez le réglage sur *None*.

![Le raisonnement d'une partie générée](../images/reasoning-view.png)

Le raisonnement est compté dans la réponse : accordez aux modèles de raisonnement une valeur **Max Response Tokens** plus élevée, sans quoi le texte risque d'être coupé après un long raisonnement.

<a id="token-counting"></a>

## Décompte des tokens

Marginalia compte les tokens pour déterminer quelle portion de l'histoire tient dans le prompt. Il interroge le fournisseur lorsque c'est possible, et essaie ces méthodes dans l'ordre :

1. le point d'accès de décompte des tokens d'OpenAI (`/v1/responses/input_tokens`),
2. le point d'accès `/tokenize` de llama.cpp,
3. le point d'accès `/tokenize` de LiteLLM,
4. le point d'accès `/v1/messages/count_tokens` de LiteLLM (pour les modèles Anthropic),
5. une estimation locale avec le tokenizer d'OpenAI.

La première méthode qui fonctionne est ensuite utilisée systématiquement. L'estimation locale est proche pour la plupart des modèles, mais pas exacte, ce qui est une raison de plus pour garder **Max Context Size** un peu en dessous de la limite réelle. Les fournisseurs de type *Extension* comptent comme leur extension le prévoit ; ceux de [Google Gemini](extensions/google-genai.md) et d'[Anthropic Claude](extensions/anthropic.md) demandent au fournisseur de faire le décompte.

<a id="prompt-cache"></a>

## Cache de prompt

Chaque requête que Marginalia effectue pour un type de travail (une nouvelle partie, une annotation, une réécriture, un résumé...) porte l'en-tête `X-Session-ID`, une empreinte (hash) identique pour un même utilisateur et un même type. Un serveur ou un proxy qui gère un cache de prompt peut s'en servir pour retrouver le cache de la requête précédente de ce type. Un serveur qui ne le connaît pas l'ignore. Consultez [Cache de prompt et identifiant de session](prompt-cache.md), avec un exemple pour un slot de llama.cpp conservé sur disque.

<a id="shared-providers"></a>

## Fournisseurs partagés

Sur une installation comptant plusieurs utilisateurs, un administrateur peut **partager** un fournisseur : cochez **Shared with all users** dans la boîte de dialogue du fournisseur (la case n'est visible que par les administrateurs). Chaque utilisateur le trouve alors dans la liste **Model** de ses livres et dans son onglet **Inference Providers**, avec la mention *Shared* **Yes**. Il peut l'utiliser, mais ne peut ni l'ouvrir, ni voir son adresse ou sa clé d'API, ni le modifier ou le supprimer ; seul son propriétaire le peut. Les livres, les sauvegardes et les restaurations qui font référence à un fournisseur partagé continuent de fonctionner pour tous ceux qui peuvent le voir.

![Un fournisseur partagé dans l'onglet Inference Providers d'un utilisateur ordinaire](../images/provider-shared-user.png)

Partager un fournisseur permet aux autres utilisateurs de consommer le quota du propriétaire auprès du service. Pour empêcher les utilisateurs d'ajouter leurs propres fournisseurs, de sorte qu'ils ne puissent utiliser que ceux qui sont partagés, consultez [Utilisateurs et fournisseurs](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Limites des fournisseurs partagés

Un administrateur peut limiter ce que chaque utilisateur peut faire avec un fournisseur partagé. Dans l'onglet **Inference Providers**, l'administrateur propriétaire d'un fournisseur partagé dispose d'un bouton **Limits** (un utilisateur avec un cadenas) sur la ligne correspondante, qui ouvre un tableau des limites définies. **Add limit** en crée une nouvelle : choisissez l'utilisateur et un type de limite.

![Les limites d'un fournisseur partagé](../images/provider-limits.png)

| Type de limite | Signification |
|---|---|
| Illimité | Aucune limite (comme s'il n'y en avait pas). |
| Limite de tokens | L'utilisateur peut utiliser jusqu'au nombre de tokens indiqué par période. |
| Non disponible | L'utilisateur ne peut pas utiliser le fournisseur ; tout ce qui lui enverrait une requête échoue. |

Une **limite de tokens** a une **réinitialisation** (quotidienne, hebdomadaire à partir du lundi, ou mensuelle ; des périodes calendaires dans le fuseau horaire du serveur) et trois limites que l'on peut chacune laisser vide pour ne rien limiter : les tokens **envoyés**, les tokens **générés**, et les deux réunis (**au total**). La première atteinte bloque l'utilisateur jusqu'à la prochaine réinitialisation. Si les trois sont définies, la somme des limites d'envoi et de génération ne doit pas être inférieure au total (le total ne pourrait alors jamais être atteint), sinon la boîte de dialogue refuse d'enregistrer. Par exemple, un total de 100,000 avec 100,000 envoyés et 20,000 générés convient, mais pas un total de 100,000 avec 20,000 envoyés et 10,000 générés.

![Ajout d'une limite](../images/provider-limit-edit.png)

Rien n'est réinitialisé par une minuterie : le compte des tokens utilisés repart de zéro lorsque l'utilisateur se sert du fournisseur (ou consulte ses limites) pour la première fois au cours d'une nouvelle période. La taille d'une requête est connue avant son envoi : une requête dont le prompt ferait dépasser à l'utilisateur la limite **d'envoi** ou la limite **au total** est donc refusée (le prompt est mesuré avec la propre estimation de Marginalia, qui peut différer un peu du compte du service). Les tokens **générés**, eux, ne sont pas connus à l'avance : ils sont comptés à la fin de la requête, si bien que l'utilisateur n'est bloqué qu'une fois la limite atteinte, et la dernière réponse peut la dépasser. Les utilisateurs sans limite dans le tableau ne sont pas limités.

Pour empêcher les tokens générés de dépasser la limite, cochez **Hard limit** (disponible uniquement avec une limite sur les tokens générés). Une requête réserve de la place pour la plus grande réponse qu'elle autorise (la valeur **Max Response Size** du fournisseur, ou celle du protocole si elle est plus basse), et avec une limite stricte, elle est refusée lorsque cette réserve ne tient pas dans ce qui reste de la limite de génération. Ainsi, une limite stricte inférieure à la taille de réponse du fournisseur refuse toutes les requêtes ; le tableau et les informations de l'utilisateur affichent *hard* à côté d'une telle limite. La limite stricte ne porte que sur les tokens générés : la limite **au total** peut toujours être dépassée par la dernière réponse.

Chaque utilisateur voit les fournisseurs partagés dans son onglet sous forme de lignes en lecture seule. Le bouton **info** (le cercle avec un *i*) d'un fournisseur partagé affiche sa propre limite : ce qu'il a utilisé pendant la période en cours, les limites et le moment de leur réinitialisation. Lorsqu'une limite est atteinte, l'éditeur d'histoire, les résumés et les extensions affichent une erreur au lieu d'envoyer la requête.

![Les limites vues par un utilisateur, avec ce qui a été utilisé pendant la période en cours](../images/provider-limit-info.png)

<a id="usage"></a>

## Consommation

L'onglet **Inference Providers** affiche, pour chaque fournisseur, les **Tokens sent** (le prompt, « prefill ») et les **Tokens generated** (la réponse, raisonnement compris) que vous avez utilisés avec lui, cumulés sur tous vos livres, résumés et extensions. Un fournisseur partagé tient un compte distinct pour chaque utilisateur : vous ne voyez donc que votre part.

Les administrateurs disposent en outre d'un bouton **Usage per user** dans l'onglet, qui ouvre un tableau de ce que chaque utilisateur a consommé chez chaque fournisseur (tokens envoyés, tokens générés, requêtes et heure de la dernière).

![Consommation par utilisateur](../images/provider-usage.png)

Les chiffres sont ceux que le service communique. Pour un service qui ne les communique pas (ou une requête que vous interrompez en cours de route), le compte est fait avec l'estimation locale décrite dans [Comptage des tokens](#token-counting) : ces chiffres sont donc approximatifs. Une requête qui échoue avant l'arrivée du moindre texte n'est pas comptée. Sauf si un administrateur a défini pour vous une [limite](#limits-of-shared-providers) sur un fournisseur partagé, ces comptes sont purement indicatifs.

!!!
Marginalia demande au service de communiquer le nombre de tokens (`stream_options` avec `include_usage`). Pour changer ce comportement pour un fournisseur, ajoutez votre propre `stream_options` dans ses **Additional Parameters**, par exemple `{"stream_options": {"include_usage": false}}` : il remplace ce que Marginalia envoie, et l'estimation locale est utilisée.
!!!

<a id="using-a-provider-in-a-book"></a>

## Utiliser un fournisseur dans un livre

Chaque livre indique son modèle dans le champ **Model** de son onglet **About**. Pour utiliser un fournisseur pour tous les nouveaux livres, sélectionnez-le comme **Default Model** dans l'onglet **Settings**. Le changement de fournisseur d'un livre prend effet à la prochaine partie générée ; les parties écrites auparavant restent telles quelles.

<a id="troubleshooting"></a>

## Dépannage

| Problème | Points à vérifier |
|---|---|
| *Failed to download model list* | L'URL se termine par `/v1`, la clé d'API est correcte, le serveur est lancé et accessible depuis Marginalia. Saisissez l'identifiant du modèle si le service n'a pas de liste de modèles. |
| *The provider did not answer in time.* | Augmentez **Timeout (seconds)** pour le fournisseur ; les modèles à raisonnement peuvent avoir besoin de plusieurs minutes. |
| *The provider is limiting requests.* | Patientez, ou augmentez **Retries**. |
| *Book is missing model.* | Le livre n'a pas de fournisseur. Sélectionnez-en un dans **About → Model**. |
| *Contextual limit not sufficient.* | Le prompt, même sans aucun texte de l'histoire, ne tient pas dans le contexte une fois retirés les tokens de la réponse. Augmentez **Max Context Size** (ou **Max Context Tokens** du protocole), diminuez **Max Response Tokens**, ou raccourcissez les modèles de prompt et les entrées du lorebook. |
| Le texte s'arrête au beau milieu | **Max Response Tokens** (ou **Max Reply Tokens** du protocole) est trop bas, en particulier pour les modèles à raisonnement. |
| Erreurs de l'API quand le raisonnement est activé | L'API ne prend pas en charge `reasoning_effort`. Désactivez **Enable Reasoning**. |
