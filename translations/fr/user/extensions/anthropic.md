---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Ajoute les modèles Claude d'Anthropic comme [fournisseur d'inférence](../inference-providers.md), via la propre API d'Anthropic au lieu d'une
API compatible OpenAI.

Claude est également accessible par des agrégateurs tels qu'OpenRouter avec le fournisseur habituel *OpenAI Compatible*. Cette extension
dialogue directement avec l'API Claude (le SDK Anthropic), ce qui apporte ce qu'un point d'accès compatible n'offre pas : les **résumés
de la réflexion du modèle** affichés comme raisonnement, le niveau d'effort des modèles Claude 4.6 et ultérieurs, et les nombres exacts de tokens qu'Anthropic
rapporte et compte.

!!!warning Le texte de votre histoire est envoyé à Anthropic
Chaque requête d'une IA qui utilise ce fournisseur (le prompt avec l'histoire, les entrées du lorebook et les résumés, les
réponses du modèle, les fichiers et les images envoyés par un agent ou une commande) est transmise aux serveurs d'Anthropic
(`api.anthropic.com`, ou le proxy que vous avez défini). Les conditions d'utilisation et la politique de confidentialité d'Anthropic pour l'API déterminent ce qu'il advient de ces données là-bas
(conservation, mécanismes de protection pouvant refuser une requête). Les autres fournisseurs envoient les données au serveur que vous avez choisi, qui peut être le vôtre.
N'utilisez pas ce fournisseur pour un texte que vous n'avez pas le droit d'envoyer à Anthropic. Sur un serveur partagé avec d'autres utilisateurs, un administrateur qui
partage une IA de ce fournisseur envoie à Anthropic le texte des histoires de toutes les personnes qui l'utilisent.
!!!

<a id="installing"></a>

## Installation

Chargez l'extension dans *Admin → Extensions*, comme décrit dans [Gérer les extensions](../administration/extensions.md).
Le fichier JAR est volumineux (environ 36 Mo) : il contient le SDK d'Anthropic et les bibliothèques dont seul ce SDK a besoin. Rien d'autre dans
Marginalia ne les utilise.

Une fois l'extension chargée, la liste **Type** de la boîte de dialogue du fournisseur d'inférence comporte une nouvelle entrée, **Extension**, et la liste **Provider**
en haut de l'onglet *Per Type Settings* propose **Anthropic Claude** (il est sélectionné automatiquement tant qu'il est le seul).
Si aucune extension fournissant des IA n'est chargée, **Extension** n'est pas proposé.

<a id="adding-a-claude-provider"></a>

## Ajouter un fournisseur Claude

1. Obtenez une clé d'API dans la [Claude Console](https://platform.claude.com).
2. Dans l'onglet **Inference Providers**, cliquez sur **Add Inference Provider**, saisissez un **Name**, choisissez le type **Extension** et
   le fournisseur **Anthropic Claude**.
3. Remplissez les *General Settings* (taille du contexte, taille de la réponse, [raisonnement](#reasoning)) et les réglages du
   fournisseur dans l'onglet *Per Type Settings*, puis cliquez sur **Test Connection**.

| Champ | |
|---|---|
| **Api Key** | La clé de la Claude Console. Elle est stockée chiffrée et n'est plus affichée ; lorsque vous modifiez le fournisseur, cliquez sur **Reset** pour en saisir une autre. |
| **Model** | Le modèle à utiliser, par exemple `claude-opus-5-5` ou `claude-sonnet-5-5`. **Refresh** liste les modèles que votre clé permet d'utiliser ; vous pouvez saisir un nom qui ne figure pas dans la liste. |
| **URL** | Facultatif. Vide, l'API d'Anthropic est utilisée (`api.anthropic.com`) ; renseignez ce champ pour faire passer les requêtes par un proxy. |
| **Timeout (seconds)** | Durée d'attente d'une réponse d'Anthropic, puis de la suite du texte une fois que la rédaction a commencé. La valeur par défaut est 300. |
| **Retries** | Nombre de fois qu'une requête est répétée quand Anthropic répond par une limite de débit (429) ou une erreur du serveur (5xx, dont 529 *overloaded*), ou ne peut pas être joint. La valeur par défaut est 2 ; 0 désactive les nouvelles tentatives. |

**Test Connection** liste les modèles et demande quelques tokens au modèle choisi, avec les valeurs de la boîte de dialogue (avant que vous
les enregistriez).

![Les Per Type Settings du fournisseur Anthropic Claude](../../images/plugin-anthropic.png)

![La liste Inference Providers avec un fournisseur Claude](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## Raisonnement

Les réglages du raisonnement sont ceux des réglages généraux du fournisseur, comme pour tout fournisseur :

- Quand **Enabled Reasoning** est désactivé, rien n'est envoyé concernant la réflexion. Les modèles qui réfléchissent par défaut (on ne peut pas demander à Opus 5.5
  de ne pas le faire) réfléchissent quand même, et leur réflexion n'est pas affichée ; les autres ne réfléchissent pas.
- Quand il est activé, le modèle envoie des résumés de sa réflexion, affichés comme raisonnement du passage de l'histoire. Pour Claude 4.6
  et les versions ultérieures, le **Reasoning Effort** correspond au niveau d'effort du modèle (low, medium, high) avec la réflexion adaptative : le modèle décide
  de la quantité de réflexion. Pour les modèles antérieurs (Claude 4.5 et avant, dont Haiku 4.5), il s'agit d'un budget de 1 024, 8 192 ou
  24 576 tokens de réflexion. **None** équivaut à la désactivation.

Les tokens de réflexion comptent comme des tokens générés et sont pris sur la taille de réponse que vous avez définie : si le modèle l'utilise entièrement pour
réfléchir, le passage de l'histoire revient vide et l'erreur indique que la taille de réponse a été épuisée. Augmentez **Max Response Tokens**
ou diminuez le niveau d'effort. Claude exige une taille de réponse pour chaque requête : si ni le fournisseur ni le protocole n'en définit une,
la valeur 16 000 est utilisée.

<a id="what-works"></a>

## Ce qui fonctionne

Tout ce dont une histoire a besoin fonctionne comme avec un fournisseur compatible OpenAI : l'affichage en continu, l'arrêt d'une génération, les résumés,
les [extensions qui appellent le modèle](index.md), les fonctions que le modèle peut appeler (le
[générateur de noms](name-generator.md) en propose), ainsi que les images (JPEG, PNG, GIF, WebP), les fichiers PDF et les fichiers texte joints à un
message. Les tokens consommés par un utilisateur sont comptés dans les colonnes **Tokens sent** et **Tokens generated** à partir des nombres
rapportés par Anthropic (les tokens lus dans le cache et ceux qui y sont écrits comptent comme envoyés), et les
[limites](../inference-providers.md#limits-of-shared-providers) d'un fournisseur partagé s'appliquent.

Les nombres de tokens affichés dans l'histoire (la taille d'un passage, le prompt) sont comptés par Anthropic (la requête `count_tokens`
du modèle), une fois pour chaque texte : les réponses sont mémorisées. Quand Anthropic ne peut pas être interrogé (pas de clé, pas de réseau, une erreur),
Marginalia estime lui-même le nombre pendant une minute, puis réessaie ; un texte enregistré ou modifié pendant qu'un autre enregistrement est
en cours est également estimé. Les images du lore qui accompagnent un prompt sont comptées par Anthropic de la même manière.

Deux choses diffèrent des autres fournisseurs :

- **La température, le top p et les pénalités du protocole ne sont pas envoyés.** L'API Claude actuelle les refuse ; le modèle
  échantillonne avec ses propres réglages. La taille de réponse du protocole est utilisée.
- Une conversation doit commencer et se terminer par un message de l'utilisateur, et Claude ne poursuit pas une réponse. Le prompt d'un
  livre respecte toujours cette règle ; une requête d'une extension qui ne la respecte pas est refusée avec une erreur « bad request ».

<a id="when-the-extension-is-not-loaded"></a>

## Quand l'extension n'est pas chargée

Les fournisseurs que vous avez créés restent dans la liste quand l'extension est déchargée, avec le type *Extension: anthropic*, et
fonctionnent de nouveau quand l'extension est chargée. Tant qu'elle ne l'est pas, un livre qui utilise un tel fournisseur ne peut rien générer : l'erreur
vous invite à charger l'extension ou à choisir un autre fournisseur. Le fournisseur peut toujours être ouvert et ses réglages généraux
modifiés ; les réglages propres à Claude ne sont affichés que lorsque l'extension est chargée, et ils restent intacts.

<a id="not-supported"></a>

## Non pris en charge

- **Amazon Bedrock, Google Vertex AI et Microsoft Foundry.** Seules les clés d'API de l'API Claude sont prises en charge.
- La mise en cache des prompts et les outils qui s'exécutent sur les serveurs d'Anthropic (recherche web, exécution de code).
