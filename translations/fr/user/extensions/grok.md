---
label: xAI Grok
order: 26
---

# xAI Grok

Ajoute les modèles Grok de xAI en tant que [fournisseur d'inférence](../inference-providers.md), via l'API propre à xAI.

Grok est aussi accessible avec le fournisseur ordinaire *OpenAI Compatible* et l'URL `https://api.x.ai/v1`. Cette extension communique
directement avec l'API de xAI, ce qui permet d'afficher le raisonnement en tant que tel, d'obtenir les nombres de tokens exacts que xAI indique (tokens de raisonnement
compris) et de les décompter, et de disposer d'une liste de modèles et d'un test de connexion conçus pour ce service.

!!!warning Le texte de votre histoire est envoyé à xAI
Chaque requête d'une IA qui utilise ce fournisseur - le prompt avec l'histoire, les entrées du lorebook et les résumés, les
réponses du modèle, les images qu'un agent ou une commande envoie - est transmise aux serveurs de xAI (`api.x.ai`, ou le proxy que vous avez défini).
Ce sont les conditions d'utilisation et la politique de confidentialité de xAI pour l'API qui déterminent ce qu'il en advient là-bas. Les autres fournisseurs envoient les données au serveur que vous avez choisi,
qui peut être le vôtre. N'utilisez pas ce fournisseur pour un texte que vous n'avez pas le droit d'envoyer à xAI. Sur un serveur partagé avec d'autres utilisateurs, un
administrateur qui partage une IA de ce fournisseur envoie à xAI le texte des histoires de toutes les personnes qui l'utilisent.
!!!

<a id="installing"></a>

## Installation

Chargez l'extension dans *Admin → Extensions*, comme décrit dans [Gérer les extensions](../administration/extensions.md). Une fois qu'elle est
chargée, la liste **Type** de la boîte de dialogue du fournisseur d'inférence contient l'entrée **Extension**, et la liste **Provider** en haut de
l'onglet *Paramètres par type* propose **xAI Grok**.

<a id="adding-a-grok-provider"></a>

## Ajouter un fournisseur Grok

1. Obtenez une clé d'API dans la [console xAI](https://console.x.ai).
2. Dans l'onglet **Fournisseurs d'inférence**, cliquez sur **Ajouter un fournisseur d'inférence**, saisissez un **Nom**, choisissez le type **Extension** et le
   fournisseur **xAI Grok**.
3. Remplissez les *Paramètres généraux* (taille du contexte, taille de la réponse, [raisonnement](#reasoning)) et les paramètres du fournisseur dans
   l'onglet *Paramètres par type*, puis cliquez sur **Tester la connexion**.

![Un fournisseur Grok](../../images/plugin-grok.png)

![Le fournisseur Grok dans la liste](../../images/plugin-grok-list.png)

| Champ | |
|---|---|
| **Api Key** | La clé de la console xAI. Elle est stockée chiffrée et n'est plus affichée ensuite ; lorsque vous modifiez le fournisseur, cliquez sur **Réinitialiser** pour en saisir une autre. |
| **Modèle** | Le modèle à utiliser, par exemple `grok-4` ou `grok-3-mini`. **Actualiser** liste les modèles que votre clé permet d'utiliser ; vous pouvez saisir un nom qui ne figure pas dans la liste. |
| **URL** | Facultatif. Laissé vide, c'est l'API de xAI qui est utilisée (`https://api.x.ai/v1`) ; renseignez-le pour faire passer les requêtes par un proxy. |
| **Timeout (seconds)** | La durée pendant laquelle attendre la réponse de xAI, puis la suite du texte une fois qu'il a commencé à écrire. La valeur par défaut est 300. |
| **Retries** | Le nombre de fois qu'une requête est répétée lorsque xAI répond par une limite de débit (429) ou une erreur serveur (5xx), ou est injoignable. La valeur par défaut est 2 ; 0 désactive les nouvelles tentatives. |
| **Send the reasoning effort** | *Automatic* envoie l'effort à `grok-3-mini` uniquement, *Always* à tous les modèles, *Never* à aucun. Un effort *Custom* n'est jamais envoyé. |

**Tester la connexion** liste les modèles et demande quelques tokens à celui qui est choisi, avec les valeurs de la boîte de dialogue (avant même que vous les enregistriez).

<a id="reasoning"></a>

## Raisonnement

Les réglages du raisonnement sont ceux des paramètres généraux du fournisseur, comme pour tout fournisseur. Lorsque le raisonnement est activé, le
raisonnement que montre un modèle arrive comme raisonnement du passage de l'histoire. L'effort n'est envoyé qu'aux modèles qui l'acceptent
(`grok-3-mini` : *low*, ou *high* pour moyen et élevé) ; les autres modèles Grok réfléchissent comme ils le font par défaut et refusent ce paramètre.

<a id="what-works"></a>

## Ce qui fonctionne

Le streaming, l'arrêt, les schémas JSON, les fonctions que le modèle peut appeler, les images (JPEG, PNG) et les fichiers texte en pièces jointes, les limites
des IA partagées et le décompte de l'utilisation fonctionnent comme avec le fournisseur compatible OpenAI. L'utilisation est celle que xAI indique ; les tokens de
raisonnement comptent comme des tokens générés. La température, le top p et les pénalités du [protocole](../protocols.md) sont envoyés lorsqu'ils sont
activés ; certains modèles de raisonnement refusent les pénalités. Non pris en charge : les outils côté serveur de xAI (recherche en direct, exécution de code)
et la génération d'images ou de vidéos.
