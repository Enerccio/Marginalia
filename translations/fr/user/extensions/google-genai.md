---
label: Google Gemini
order: 14
---

# Google Gemini

Ajoute les modèles Gemini de Google comme [fournisseur d'inférence](../inference-providers.md), via l'API propre à Google plutôt qu'une API
compatible OpenAI.

Google propose aussi un point d'accès compatible OpenAI, qui fonctionne avec le fournisseur habituel *OpenAI Compatible*.
Cette extension communique directement avec l'API Gemini (le Google Gen AI SDK), ce qui apporte ce que le point d'accès
compatible n'offre pas : les **résumés de la réflexion du modèle** affichés comme raisonnement, le niveau de réflexion
de Gemini 3 et le budget de réflexion des modèles antérieurs, les filtres de sécurité, et le décompte exact des tokens
communiqué par Google.

!!!warning Le texte de votre histoire est envoyé à Google
Chaque requête d'une IA qui utilise ce fournisseur - le prompt avec l'histoire, les entrées du lorebook et les résumés,
les réponses du modèle, les fichiers et les images qu'un agent ou une commande envoie - est transmise aux serveurs de
Google (`generativelanguage.googleapis.com`, ou le proxy que vous avez défini). Les conditions d'utilisation et la politique de confidentialité de
Google pour l'API Gemini déterminent ce qu'il advient de ces données (durée de conservation, utilisation ou non pour
améliorer les modèles ; cela dépend de la formule de votre clé d'API). Les autres fournisseurs envoient les données au
serveur que vous avez choisi, qui peut être le vôtre. N'utilisez pas ce fournisseur pour un texte que vous n'avez pas le
droit d'envoyer à Google. Sur un serveur partagé avec d'autres utilisateurs, un administrateur qui partage une IA de ce
fournisseur envoie à Google le texte des histoires de tous ceux qui l'utilisent.
!!!

<a id="installing"></a>

## Installation

Chargez l'extension dans *Admin → Extensions*, comme décrit dans [Gérer les extensions](../administration/extensions.md).
Le fichier JAR est volumineux (environ 14 Mo) : il contient le SDK de Google et les bibliothèques dont seul le SDK a
besoin. Rien d'autre dans Marginalia ne les utilise.

Une fois l'extension chargée, la liste **Type** de la boîte de dialogue du fournisseur d'inférence comporte une nouvelle
entrée, **Extension**, et la liste **Provider** en haut de l'onglet *Per Type Settings* propose **Google Gemini** (il est
sélectionné automatiquement tant qu'il est le seul). Si aucune extension fournissant des IA n'est chargée, **Extension**
n'est pas proposé.

<a id="adding-a-gemini-provider"></a>

## Ajouter un fournisseur Gemini

1. Obtenez une clé d'API dans [Google AI Studio](https://aistudio.google.com/apikey).
2. Dans l'onglet **Inference Providers**, cliquez sur **Add Inference Provider**, saisissez un **Name**, choisissez le
   type **Extension** et le fournisseur **Google Gemini**.
3. Remplissez les *General Settings* (taille du contexte, taille de la réponse, [raisonnement](#reasoning)) et les réglages
   du fournisseur dans l'onglet *Per Type Settings*, puis cliquez sur **Test Connection**.

![Les réglages généraux d'un fournisseur de type Extension](../../images/plugin-googlegenai-general.png)

![L'onglet Per Type Settings du fournisseur Google Gemini](../../images/plugin-googlegenai.png)

Le fournisseur figure ensuite dans la liste comme les autres, avec le nom du fournisseur dans la colonne *Type* :

![La liste Inference Providers avec un fournisseur Google Gemini](../../images/plugin-googlegenai-list.png)

| Champ | |
|---|---|
| **Api Key** | La clé de Google AI Studio. Elle est stockée chiffrée et n'est plus affichée ; lorsque vous modifiez le fournisseur, cliquez sur **Reset** pour en saisir une autre. |
| **Model** | Le modèle à utiliser, par exemple `gemini-2.5-flash` ou `gemini-3-pro-preview`. **Refresh** affiche la liste des modèles que votre clé permet d'utiliser pour écrire du texte ; vous pouvez saisir un nom qui ne figure pas dans la liste. |
| **URL** | Facultatif. Si le champ est vide, l'API de Google est utilisée (`generativelanguage.googleapis.com`) ; renseignez-le pour faire passer les requêtes par un proxy. |
| **Timeout (seconds)** | Le temps d'attente maximal pour que Google réponde, puis pour recevoir la suite du texte une fois qu'il a commencé à écrire. La valeur par défaut est 300. |
| **Retries** | Le nombre de fois qu'une requête est répétée lorsque Google répond par une limite de débit (429) ou une erreur serveur (5xx), ou qu'il est injoignable. La valeur par défaut est 2, 0 désactive les nouvelles tentatives. |
| **Turn off the safety filters** | Envoie `BLOCK_NONE` pour les catégories de sécurité réglables (harcèlement, discours haineux, contenu sexuellement explicite, contenu dangereux). La fiction se heurte souvent à ces filtres. Google bloque tout de même certains contenus, quoi que l'on envoie. |

**Test Connection** récupère la liste des modèles et demande quelques tokens au modèle choisi, avec les valeurs de la
boîte de dialogue (avant que vous ne les enregistriez).

<a id="reasoning"></a>

## Raisonnement

Les réglages du raisonnement sont ceux des réglages généraux du fournisseur, comme pour tout fournisseur :

- Lorsque **Enabled Reasoning** est désactivé, le modèle réfléchit comme il le fait par défaut et sa réflexion n'est pas
  affichée.
- Lorsqu'il est activé, le modèle envoie les résumés de sa réflexion, qui sont affichés comme raisonnement de la partie
  de l'histoire. Le **Reasoning Effort** détermine l'intensité de la réflexion : pour les modèles Gemini 3, il s'agit du
  niveau de réflexion (low, medium, high) ; pour les modèles antérieurs, d'un budget de 1 024, 8 192 ou 24 576 tokens de
  réflexion. **None** équivaut à la désactivation ; avec **Custom**, le modèle réfléchit autant qu'il le fait par défaut.

Les tokens de réflexion comptent comme des tokens générés, et ils sont pris sur la taille de réponse que vous avez
définie : si le modèle l'utilise entièrement pour réfléchir, la partie de l'histoire revient vide et l'erreur indique que
la taille de réponse a été épuisée. Augmentez **Max Response Tokens** ou réduisez l'effort.

<a id="what-works"></a>

## Ce qui fonctionne

Tout ce dont une histoire a besoin fonctionne comme avec un fournisseur compatible OpenAI : l'affichage en continu,
l'arrêt d'une génération, les résumés, les [extensions qui appellent le modèle](index.md), les fonctions que le modèle peut
appeler (le [Générateur de noms](name-generator.md) en propose quelques-unes), ainsi que les images et les fichiers joints à un
message. Les tokens consommés par un utilisateur sont comptabilisés dans les colonnes **Tokens sent** et
**Tokens generated** à partir des chiffres communiqués par Google, et les [limites](../inference-providers.md#limits-of-shared-providers) d'un fournisseur partagé
s'appliquent.

Les nombres de tokens affichés dans l'histoire (la taille d'une partie, le prompt) sont calculés par Google (la requête
`countTokens` du modèle), une seule fois pour chaque texte : les réponses sont mémorisées. Lorsque Google ne peut pas être
interrogé (pas de clé, pas de réseau, une erreur), Marginalia estime lui-même le nombre pendant une minute, puis essaie
de nouveau auprès de Google ; un texte enregistré ou modifié pendant qu'un autre enregistrement est en cours est estimé
lui aussi. L'estimation diffère un peu de ce que Google facture. Les images du lore qui accompagnent un prompt sont
comptées par Google de la même façon.

<a id="when-the-extension-is-not-loaded"></a>

## Lorsque l'extension n'est pas chargée

Les fournisseurs que vous avez créés restent dans la liste lorsque l'extension est déchargée, avec le type
*Extension: google-genai*, et fonctionnent de nouveau lorsque l'extension est chargée. Tant qu'elle ne l'est pas, un
livre qui utilise un tel fournisseur ne peut rien générer : l'erreur vous invite à charger l'extension ou à choisir un
autre fournisseur. Le fournisseur peut toujours être ouvert et ses réglages généraux modifiés ; les réglages Gemini ne
sont affichés que lorsque l'extension est chargée, et ils restent intacts.

<a id="not-supported"></a>

## Non pris en charge

- **Vertex AI** (Google Cloud avec un projet et des identifiants). Seules les clés d'API de l'API Gemini sont prises en
  charge.
- La génération d'images et les autres types de sortie de Gemini : seul du texte est écrit.
