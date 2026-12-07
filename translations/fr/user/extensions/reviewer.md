---
label: Relecteur
order: 2
---

# Relecteur

Permet au modèle de faire la critique de ce que vous avez écrit : réactions de lecteurs, avis d'un éditeur, vérification de la cohérence, bref, tout ce que vous lui demandez. Les critiques sont conservées avec la partie, à côté de l'histoire, et n'entrent jamais dans le livre.

![Une critique d'une partie de l'histoire](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Faire la critique d'une partie

Le menu (☰) de chaque partie dans l'[éditeur d'histoire](../books/story-editor.md) comporte un sous-menu **Review** :

| Élément | |
|---|---|
| **View / Generate Review** | Ouvre la fenêtre de critique. Si la partie n'a pas encore de critique, une est générée immédiatement. |
| **Advanced Options** | Ouvre les [options avancées](#advanced-options), puis génère une critique avec celles-ci. |
| **Delete Review** | Supprime toutes les critiques de la partie. |
| **View / Generate Thread** | Ouvre le [fil de critique](#review-threads) de la partie. Si la partie n'en a pas encore, un fil est écrit immédiatement. |
| **Thread: Advanced Options** | Les [options avancées](#advanced-options) d'un fil, puis écrit un nouveau fil avec celles-ci. |
| **Delete Threads** | Supprime tous les fils de la partie. |

Dans la fenêtre de critique :

- **‹** / **›** permettent de parcourir les critiques de la partie ; **›** sur la dernière critique en génère une nouvelle ;
- **Stop generating** interrompt la critique en cours d'écriture ;
- cliquez sur le texte d'une critique pour le modifier ; il est enregistré lorsque vous cliquez en dehors du champ ;
- *Thinking Process* affiche le raisonnement des [modèles à raisonnement](../inference-providers.md#reasoning-models) ;
- **Close** ferme la fenêtre.

<a id="review-threads"></a>

## Les fils de critique

Un fil de critique présente la critique sous la forme d'une discussion de forum, mise en page comme telle : le message de l'auteur qui demande des avis, puis les commentaires des lecteurs, les réponses étant imbriquées sous les commentaires auxquels elles répondent, avec pseudos, scores et étiquettes. Le modèle n'écrit que les noms, les scores, les étiquettes et les textes ; les avatars, les heures et les boutons sont inventés par le plugin (seuls le bouton **−** et la ligne à gauche d'un commentaire ont un effet : ils replient le commentaire et ses réponses).

![Un fil de critique : le message de l'auteur et les commentaires imbriqués des lecteurs](../../images/plugin-reviewer-thread.png)

Un nouveau fil est écrit par requêtes de quelques commentaires (*Comments per request*) jusqu'à atteindre le nombre fixé par *Comments in a new thread* ; la fenêtre affiche les commentaires au fur et à mesure qu'ils sont écrits. Ensuite :

- **Generate more** lance une requête supplémentaire : le modèle reçoit le fil tel qu'il est et écrit de nouveaux commentaires sur le message, ou des réponses à n'importe quel commentaire, y compris au fond d'une discussion. Les commentaires ajoutés sont marqués **new** jusqu'à la requête suivante ;
- **‹** / **›** permettent de parcourir les fils de la partie ; **›** sur le dernier écrit un nouveau fil ;
- **Stop generating** arrête la requête ; ce qu'elle était en train d'écrire est abandonné et le fil reste tel qu'il était.

Le fil utilise le même modèle, le même protocole et le même contexte d'histoire qu'une critique (voir ci-dessous), avec le **Thread Prompt** du profil comme demande. Le plugin ajoute le format de la réponse (le message et les commentaires en JSON) après le prompt ; le prompt n'a donc qu'à dire de quoi parle le fil : les lecteurs, leur humeur, ce dont ils discutent. Le modèle doit être capable d'écrire du JSON ; à un fournisseur qui accepte un schéma JSON, il est demandé de le respecter.

<a id="what-the-model-gets"></a>

## Ce que reçoit le modèle

Par défaut, la critique utilise le **même prompt que celui à partir duquel la partie a été écrite** (*Use standard prompt info*) : le prompt système avec le lore et les résumés, les parties précédentes, puis la partie elle-même, et enfin le prompt de critique. Le modèle fait la critique de la partie avec tout le contexte de l'histoire.

Le **pré-prompt** du profil, s'il est défini, vient en premier sous forme de message système.

<a id="advanced-options"></a>

## Options avancées

| Option | |
|---|---|
| **Prompt Override** | Un prompt de critique différent pour cette critique. Il contient au départ le prompt du profil. |
| **Use standard prompt info** | Activée : le prompt à partir duquel la partie a été écrite, comme ci-dessus. Désactivée : seulement les parties de l'histoire, avec les options ci-dessous. |
| **Include Lorebook** | (désactivée uniquement) Ajoute le lore qui était actif quand la partie a été écrite. |
| **With summaries** | (désactivée uniquement) Envoie d'abord les [résumés](../books/summaries.md) de l'histoire, puis les parties postérieures au résumé le plus récent, comme le fait une génération : la partie qui porte le résumé le plus récent et tout ce qui la précède sont représentés par les résumés. Les résumés prennent en premier leur place dans la limite de tokens, les parties reçoivent le reste, les plus récentes d'abord. Un résumé dont l'histoire a été modifiée après sa création n'est pas envoyé (la critique ne le supprime pas). Option décochée : aucun résumé, et autant de parties parmi les dernières qu'il en tient. |
| **Send original text** | Affichée seulement quand un traducteur ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)) est chargé. Désactivée : la critique lit l'anglais qui se trouve derrière les dialogues traduits, comme le fait tout modèle. Activée : la partie critiquée (et, si *Use standard prompt info* est désactivée, les parties précédentes) est envoyée telle qu'elle est enregistrée, avec les dialogues traduits. Le prompt à partir duquel la partie a été écrite (*Use standard prompt info* activée) a été construit à partir de l'anglais et le reste. |
| **Token Limit** | (désactivée uniquement) Le nombre de tokens d'histoire à envoyer : les parties jusqu'à celle qui est critiquée, incluse, les plus récentes d'abord, autant qu'il en tient. La valeur de départ est la place disponible pour le prompt du modèle. |
| **Comments in a new thread**, **Comments per request** | (fils uniquement) Comme dans le [profil](#profiles), pour ce fil. |

Quand *Use standard prompt info* est désactivée, la fenêtre affiche la taille de la requête (*Total tokens*). **Generate** ouvre la fenêtre de critique avec ces options ; les critiques suivantes générées dans cette fenêtre les utilisent aussi. Pour un fil, le prompt de remplacement se substitue au prompt de fil et *Generate* écrit un nouveau fil.

![Options avancées de critique](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Profils

Les réglages du Relecteur se trouvent dans **Settings → Extension Settings → Reviewer Settings**. Ils sont organisés en **profils** :

![Les réglages du Relecteur](../../images/plugin-reviewer-settings.png)

| Champ | |
|---|---|
| **Profile** | Le profil à modifier, qui est aussi celui utilisé pour toutes les critiques. |
| **New**, **Rename**, **Delete** | Gèrent les profils. Le profil *_Default* ne peut être ni renommé ni supprimé. |
| **Reviewer Model** | Le [fournisseur d'inférence](../inference-providers.md) qui écrit les critiques. Vide : le modèle du livre. |
| **Reviewer Protocol** | Le [protocole](../protocols.md). Vide : le protocole du livre. |
| **Review Pre-Prompt (System)** | Un message système envoyé en premier, par exemple *Tu es un éditeur de fiction exigeant.* |
| **Review Post-Prompt (User)** | La demande de critique, envoyée en dernier. |
| **Thread Prompt (User)** | La demande d'un [fil de critique](#review-threads) ; le format de la réponse est ajouté à la suite. |
| **Comments in a new thread** | Le nombre de commentaires d'un nouveau fil (30 par défaut). |
| **Comments per request** | Le nombre de commentaires demandés par requête (10 par défaut), et le nombre qu'ajoute **Generate more**. |

Cliquez sur **Save** en haut de la page *Settings* pour conserver les modifications.

Le post-prompt par défaut simule une discussion sur un forum d'histoires : un fil inventé avec trente réponses de différents lecteurs, positives et négatives. D'autres idées :

- *Dresse la liste des erreurs de continuité de la dernière partie par rapport au reste de l'histoire. Cite les passages.*
- *En tant que correcteur de style, signale les clichés, les répétitions et les verbes faibles de la dernière partie, avec des suggestions.*
- *Décris ce que ressentirait une personne qui lit pour la première fois à la fin de cette partie, et ce qu'elle attend pour la suite.*

Créez un profil pour chaque type de critique et sélectionnez celui que vous voulez avant de lancer la critique. Un modèle moins cher pour les critiques permet de réduire les coûts : définissez-le comme *Reviewer Model* du profil.

<a id="storage"></a>

## Stockage

Les critiques et les fils sont enregistrés avec la partie de l'histoire ; ils sont donc inclus dans les [sauvegardes de livres](../books/backups.md) et les copies. [Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) ne les copie pas. Les profils sont enregistrés dans vos réglages utilisateur.
