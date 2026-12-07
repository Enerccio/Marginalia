---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Ajoute les modèles Claude d'Anthropic comme [fournisseur d'inférence](../inference-providers.md), en passant par la propre API d'Anthropic et non par une API compatible OpenAI.

Claude est aussi accessible par des agrégateurs tels qu'OpenRouter, avec le fournisseur habituel *OpenAI Compatible*. Cette extension communique directement avec l'API Claude (le SDK Anthropic), ce qui apporte ce qu'un point d'accès compatible n'offre pas : les **résumés de la réflexion du modèle** affichés comme raisonnement, le niveau d'effort des modèles Claude 4.6 et ultérieurs, et les nombres exacts de tokens qu'Anthropic communique et compte.

!!!warning Le texte de votre histoire est envoyé à Anthropic
Chaque requête d'une IA qui utilise ce fournisseur - le prompt avec l'histoire, les entrées de lorebook et les résumés, les réponses du modèle, les fichiers et les images qu'un agent ou une commande envoie - est transmise aux serveurs d'Anthropic (`api.anthropic.com`, ou le proxy que vous avez défini). Les conditions d'utilisation et la politique de confidentialité d'Anthropic pour l'API déterminent ce qu'il en advient sur place (durée de conservation, garde-fous pouvant refuser une requête). Les autres fournisseurs envoient les données au serveur que vous avez choisi, qui peut être le vôtre. N'utilisez pas ce fournisseur pour du texte que vous n'avez pas le droit d'envoyer à Anthropic. Sur un serveur partagé avec d'autres utilisateurs, un administrateur qui partage une IA de ce fournisseur envoie à Anthropic le texte des histoires de toutes les personnes qui l'utilisent.
!!!

<a id="installing"></a>

## Installation

Chargez l'extension dans *Admin → Extensions*, comme décrit dans [Gérer les extensions](../administration/extensions.md). Le fichier JAR est volumineux (environ 36 Mo) : il contient le SDK d'Anthropic et les bibliothèques dont seul ce SDK a besoin. Rien d'autre dans Marginalia ne les utilise.

Une fois l'extension chargée, la liste **Type** de la boîte de dialogue du fournisseur d'inférence comporte une nouvelle entrée, **Extension**, et la liste **Provider** en haut de l'onglet *Per Type Settings* propose **Anthropic Claude** (il est sélectionné d'office tant qu'il est le seul). Si aucune extension fournissant des IA n'est chargée, **Extension** n'est pas proposé.

<a id="adding-a-claude-provider"></a>

## Ajouter un fournisseur Claude

1. Obtenez une clé d'API dans la [Claude Console](https://platform.claude.com).
2. Dans l'onglet **Inference Providers**, cliquez sur **Add Inference Provider**, saisissez un **Name**, choisissez le type **Extension** et le fournisseur **Anthropic Claude**.
3. Remplissez les *General Settings* (taille du contexte, taille de la réponse, [raisonnement](#reasoning)) et les réglages du fournisseur dans l'onglet *Per Type Settings*, puis cliquez sur **Test Connection**.

| Champ | |
|---|---|
| **Api Key** | La clé de la Claude Console. Elle est enregistrée sous forme chiffrée et n'est plus affichée ; lorsque vous modifiez le fournisseur, cliquez sur **Reset** pour en saisir une autre. |
| **Model** | Le modèle à utiliser, par exemple `claude-opus-5-5` ou `claude-sonnet-5-5`. **Refresh** affiche la liste des modèles auxquels votre clé donne accès ; vous pouvez saisir un nom qui ne figure pas dans la liste. |
| **URL** | Facultatif. S'il est vide, l'API d'Anthropic est utilisée (`api.anthropic.com`) ; renseignez-le pour faire passer les requêtes par un proxy. |
| **Timeout (seconds)** | Le temps d'attente d'une réponse d'Anthropic, puis de la suite du texte une fois la rédaction commencée. La valeur par défaut est 300. |
| **Retries** | Le nombre de fois qu'une requête est répétée quand Anthropic répond par une limite de débit (429) ou une erreur du serveur (5xx, y compris 529 *overloaded*), ou quand il est injoignable. La valeur par défaut est 2 ; 0 désactive les nouvelles tentatives. |
| **Prompt caching** | La durée pendant laquelle Anthropic conserve le prompt qu'il a lu, pour que la requête suivante qui commence de la même façon lise cette partie dans le cache : **5 minutes** (par défaut), **1 hour** ou **Off**. Voir [Mise en cache des prompts](#prompt-caching). |

**Test Connection** affiche la liste des modèles et demande quelques tokens au modèle choisi, avec les valeurs de la boîte de dialogue (avant que vous ne les enregistriez).

![Les Per Type Settings du fournisseur Anthropic Claude](../../images/plugin-anthropic.png)

![La liste Inference Providers avec un fournisseur Claude](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## Raisonnement

Les réglages de raisonnement sont ceux des réglages généraux du fournisseur, comme pour tout fournisseur :

- Quand **Enabled Reasoning** est désactivé, rien n'est envoyé au sujet de la réflexion. Les modèles qui réfléchissent par défaut (on ne peut pas demander à Opus 5.5 de ne pas le faire) le font, et leur réflexion n'est pas affichée ; les autres ne réfléchissent pas.
- Quand il est activé, le modèle envoie des résumés de sa réflexion, affichés comme raisonnement de la partie de l'histoire. Pour Claude 4.6 et les versions ultérieures, le **Reasoning Effort** correspond au niveau d'effort du modèle (low, medium, high) avec la réflexion adaptative : le modèle décide de la quantité de réflexion. Pour les modèles antérieurs (Claude 4.5 et avant, dont Haiku 4.5), il s'agit d'un budget de 1 024, 8 192 ou 24 576 tokens de réflexion. **None** équivaut à la désactivation ; **Custom** accorde 8 192 tokens aux anciens modèles et laisse les plus récents choisir leur niveau d'effort.

Les tokens de réflexion comptent comme des tokens générés et sont prélevés sur la taille de réponse que vous avez définie : si le modèle l'utilise entièrement pour réfléchir, la partie de l'histoire revient vide et l'erreur indique que la taille de réponse a été épuisée. Augmentez **Max Response Tokens** ou réduisez le niveau d'effort. Claude exige une taille de réponse à chaque requête : quand ni le fournisseur ni le protocole n'en définissent une, la valeur 16 000 est utilisée.

<a id="what-works"></a>

## Ce qui fonctionne

Tout ce dont une histoire a besoin fonctionne comme avec un fournisseur compatible OpenAI : l'affichage en continu, l'arrêt d'une génération, les résumés, les [extensions qui appellent le modèle](index.md), les fonctions que le modèle peut appeler (le [générateur de noms](name-generator.md) en propose quelques-unes), ainsi que les images (JPEG, PNG, GIF, WebP), les fichiers PDF et les fichiers texte joints à un message. Les tokens consommés par un utilisateur sont comptés dans les colonnes **Tokens sent** et **Tokens generated** à partir des chiffres communiqués par Anthropic (les tokens lus dans le cache ou écrits dans celui-ci comptent comme envoyés), et les [limites](../inference-providers.md#limits-of-shared-providers) d'un fournisseur partagé s'appliquent.

Les nombres de tokens affichés dans l'histoire (la taille d'une partie, le prompt) sont comptés par Anthropic (la requête `count_tokens` du modèle), une fois pour chaque texte : les réponses sont mémorisées. Quand il est impossible d'interroger Anthropic (pas de clé, pas de réseau, une erreur), Marginalia estime lui-même le nombre pendant une minute, puis réessaie ; un texte enregistré ou modifié pendant qu'un autre enregistrement est en cours fait lui aussi l'objet d'une estimation. Les images du lore qui accompagnent un prompt sont comptées par Anthropic de la même manière.

Deux choses diffèrent des autres fournisseurs :

- **La température, le top p et les pénalités du protocole ne sont pas envoyés.** L'API Claude actuelle les refuse ; le modèle échantillonne avec ses propres réglages. La taille de réponse du protocole est utilisée.
- Une conversation doit commencer et se terminer par un message de l'utilisateur, et Claude ne poursuit pas une réponse. Le prompt d'un livre respecte toujours cette règle ; une requête d'une extension qui ne la respecte pas est refusée avec une erreur « bad request ».

<a id="prompt-caching"></a>

## Mise en cache des prompts

Chaque nouvelle partie renvoie le prompt en entier : les instructions, les entrées de lorebook, les résumés et l'histoire jusqu'à ce point. Quand **Prompt caching** est activé, Anthropic conserve ce qu'il a lu, et la requête suivante lit dans le cache la partie qui commence de la même façon. La lecture dans le cache coûte bien moins cher que la lecture du prompt et fait démarrer la réponse plus tôt ; l'écriture dans le cache coûte un peu plus cher qu'une entrée normale (davantage pour **1 hour** que pour **5 minutes**). Le délai repart à zéro à chaque requête qui utilise le cache : **5 minutes** convient donc à une écriture à un rythme régulier, et **1 hour** à de longues pauses entre les parties.

Le cache n'est utile que dans la mesure où le nouveau prompt commence comme l'ancien (voir [Pourquoi un cache peut ne pas aider](../prompt-cache.md#why-a-cache-may-not-help)) : une entrée de lorebook qui apparaît ou disparaît près du début du prompt rend tout le reste nouveau. Un prompt court n'est pas du tout mis en cache (le minimum dépend du modèle). Le nombre de tokens provenant du cache fait partie des données de consommation communiquées par Anthropic. Réglez cette option sur **Off** pour un proxy qui refuse ce réglage.

<a id="when-the-extension-is-not-loaded"></a>

## Quand l'extension n'est pas chargée

Les fournisseurs que vous avez créés restent dans la liste quand l'extension est déchargée, avec le type *Extension: anthropic*, et fonctionnent de nouveau quand l'extension est chargée. Tant qu'elle ne l'est pas, un livre qui utilise un tel fournisseur ne peut rien générer : l'erreur vous invite à charger l'extension ou à choisir un autre fournisseur. Vous pouvez toujours ouvrir le fournisseur et modifier ses réglages généraux ; les réglages propres à Claude ne sont affichés que lorsque l'extension est chargée, et ils restent intacts.

<a id="not-supported"></a>

## Non pris en charge

- **Amazon Bedrock, Google Vertex AI et Microsoft Foundry.** Seules les clés d'API de l'API Claude sont prises en charge.
- Les outils qui s'exécutent sur les serveurs d'Anthropic (recherche sur le web, exécution de code).
