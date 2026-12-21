---
label: Relecteur
order: 2
---

# Relecteur

Permet au modèle de critiquer ce que vous avez écrit : réactions de lecteurs, avis d'un éditeur, contrôle de cohérence - selon ce que vous lui
demandez. Les critiques sont conservées avec la partie, à côté de l'histoire, et ne font jamais partie du livre.

![Une critique d'une partie de l'histoire](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Examiner une partie

Le menu (☰) de chaque partie dans l'[éditeur d'histoire](../books/story-editor.md) reçoit un sous-menu **Examiner** :

| Élément | |
|---|---|
| **Voir / générer la critique** | Ouvre la boîte de dialogue de la critique. Si la partie n'en a pas encore, une critique est générée aussitôt. |
| **Options avancées** | Ouvre les [options avancées](#advanced-options), puis génère une critique avec celles-ci. |
| **Supprimer la critique** | Supprime toutes les critiques de la partie. |
| **Voir / générer le fil** | Ouvre le [fil de critique](#review-threads) de la partie. Si la partie n'en a pas encore, un fil est écrit aussitôt. |
| **Fil : options avancées** | Les [options avancées](#advanced-options) d'un fil, puis écrit un nouveau fil avec celles-ci. |
| **Supprimer les fils** | Supprime tous les fils de la partie. |

Dans la boîte de dialogue de la critique :

- **‹** / **›** font défiler les critiques de la partie ; **›** sur la dernière critique en génère une nouvelle ;
- **Arrêter la génération** interrompt la critique en cours d'écriture ;
- cliquez sur le texte d'une critique pour le modifier ; il est enregistré quand vous cliquez en dehors du champ ;
- *Réflexion* montre le raisonnement des [modèles de raisonnement](../inference-providers.md#reasoning-models) ;
- **Fermer** ferme la boîte de dialogue.

<a id="review-threads"></a>

## Fils de critique

Un fil de critique est la critique sous forme de discussion de forum, présentée comme telle : le message de l'auteur qui demande des avis, puis les
commentaires des lecteurs, les réponses étant imbriquées sous les commentaires auxquels elles répondent, avec des pseudos, des scores et des étiquettes d'utilisateur. Le modèle
n'écrit que les noms, les scores, les étiquettes et les textes ; les avatars, les heures et les boutons sont inventés par le plugin (seuls
le bouton **−** et la ligne à gauche d'un commentaire font quelque chose : ils replient le commentaire et ses réponses).

![Un fil de critique : le message de l'auteur et les commentaires imbriqués des lecteurs](../../images/plugin-reviewer-thread.png)

Un nouveau fil est écrit en plusieurs requêtes de quelques commentaires (*Commentaires par requête*) jusqu'à atteindre le nombre fixé par *Commentaires d'un nouveau fil* ;
la boîte de dialogue affiche les commentaires au fur et à mesure qu'ils sont écrits. Ensuite :

- **Générer plus** demande une requête de plus : le modèle reçoit le fil tel qu'il est et écrit de nouveaux commentaires sur le message ou
  des réponses à n'importe quel commentaire, y compris au fond d'une discussion. Les commentaires ajoutés sont marqués comme **nouveau** jusqu'à la requête suivante ;
- **‹** / **›** font défiler les fils de la partie ; **›** sur le dernier écrit un nouveau fil ;
- **Arrêter la génération** arrête la requête ; ce qu'elle était en train d'écrire est abandonné et le fil reste tel qu'il était.

Le fil utilise le même modèle, le même protocole et le même contexte d'histoire qu'une critique (voir ci-dessous), avec le **Prompt du fil (utilisateur)** du profil
comme demande. Le plugin ajoute le format de la réponse (le JSON du message et des commentaires) après le prompt, de sorte que le
prompt dit seulement de quoi parle le fil : les lecteurs, leur humeur, ce dont ils discutent. Le modèle doit être capable d'écrire
du JSON ; un fournisseur qui accepte un schéma JSON est invité à le suivre.

<a id="what-the-model-gets"></a>

## Ce que reçoit le modèle

Par défaut, la critique utilise le **même prompt que celui à partir duquel la partie a été écrite** (*Utiliser les informations du prompt standard*) : le prompt
système avec le lore et les résumés, les parties précédentes, puis la partie elle-même, et enfin le prompt de critique. Le modèle
examine la partie avec tout le contexte de l'histoire.

Le **pré-prompt** du profil, s'il est défini, vient en premier sous forme de message système.

<a id="advanced-options"></a>

## Options avancées

| Option | |
|---|---|
| **Prompt de remplacement** | Un prompt de critique différent pour cette critique. Reprend au départ le prompt du profil. |
| **Utiliser les informations du prompt standard** | Activé : le prompt à partir duquel la partie a été écrite, comme ci-dessus. Désactivé : seulement les parties de l'histoire, avec les options ci-dessous. Quand le modèle de la critique a une [limite de classification du contenu](../lorebooks/lorebooks.md#content-ratings) inférieure à celle de certains lorebooks du livre, le prompt stocké n'est pas envoyé (il peut contenir leur lore) : désactivez cette option, et la critique ne reçoit que le lore que le modèle a le droit de recevoir. |
| **Inclure le lorebook** | (désactivé seulement) Ajoute le lore qui était actif quand la partie a été écrite. |
| **Avec les résumés** | (désactivé seulement) Envoie d'abord les [résumés](../books/summaries.md) de l'histoire, puis les parties qui suivent le résumé le plus récent, comme le fait une génération : la partie qui porte le résumé le plus récent et tout ce qui la précède sont représentés par les résumés. Les résumés prennent d'abord leur place dans la limite de jetons, les parties reçoivent le reste, les plus récentes en premier. Un résumé dont l'histoire a été modifiée après sa création n'est pas envoyé (la critique ne le supprime pas). Désactivé : aucun résumé, autant de parties parmi les dernières qu'il en tient. |
| **Envoyer le texte original** | Affiché seulement quand un traducteur ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)) est chargé. Désactivé : la critique lit l'anglais qui se cache derrière les dialogues traduits, comme le fait chaque modèle. Activé : la partie examinée (et, quand *Utiliser les informations du prompt standard* est désactivé, les parties précédentes) est envoyée telle qu'elle est stockée, avec les dialogues dans la traduction. Le prompt à partir duquel la partie a été écrite (*Utiliser les informations du prompt standard* activé) a été construit à partir de l'anglais et le reste. |
| **Limite de jetons** | (désactivé seulement) Nombre de jetons d'histoire à envoyer : les parties jusqu'à la partie examinée incluse, les plus récentes en premier, autant qu'il en tient. Reprend au départ la place disponible pour le prompt du modèle. |
| **Commentaires d'un nouveau fil**, **Commentaires par requête** | (fils seulement) Comme dans le [profil](#profiles), pour ce fil. |

Quand *Utiliser les informations du prompt standard* est désactivé, la boîte de dialogue affiche la taille de la requête (*Total tokens*). **Générer** ouvre la
boîte de dialogue de la critique avec ces options ; les critiques générées ensuite dans cette boîte de dialogue les utilisent aussi. Pour un fil, le prompt
de remplacement remplace le prompt du fil et *Générer* écrit un nouveau fil.

![Options avancées de la critique](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Profils

Les paramètres du relecteur se trouvent dans **Paramètres → Extension Settings → Reviewer Settings**. Ils sont organisés en **profils** :

![Les paramètres du relecteur](../../images/plugin-reviewer-settings.png)

| Champ | |
|---|---|
| **Profil** | Le profil à modifier - et celui qui est utilisé pour toutes les critiques. |
| **Nouveau**, **Renommer**, **Supprimer** | Gèrent les profils. Le profil *_Default* ne peut être ni renommé ni supprimé. |
| **Reviewer Model** | Le [fournisseur d'inférence](../inference-providers.md) qui écrit les critiques. Vide : le modèle du livre. |
| **Reviewer Protocol** | Le [protocole](../protocols.md). Vide : le protocole du livre. |
| **Pré-prompt de critique (système)** | Un message système envoyé en premier, par exemple *You are a demanding fiction editor.* |
| **Post-prompt de critique (utilisateur)** | La demande de critique, envoyée en dernier. |
| **Prompt du fil (utilisateur)** | La demande pour un [fil de critique](#review-threads) ; le format de la réponse est ajouté après. |
| **Commentaires d'un nouveau fil** | Nombre de commentaires d'un nouveau fil (30 par défaut). |
| **Commentaires par requête** | Nombre de commentaires demandés par une requête (10 par défaut), et nombre que **Générer plus** ajoute. |

Cliquez sur **Enregistrer** en haut de la page *Paramètres* pour conserver les changements.

Le post-prompt par défaut simule une discussion sur un forum d'histoires : un fil inventé avec trente réponses de différents
lecteurs, positives et négatives. D'autres idées :

- *List continuity errors in the last part compared to the earlier story. Quote the passages.*
- *As a line editor, point out clichés, repetitions and weak verbs in the last part, with suggestions.*
- *Describe how a first-time reader would feel at the end of this part, and what they expect next.*

Créez un profil pour chaque type de critique et sélectionnez celui que vous voulez avant de lancer la critique. Un modèle moins cher pour les critiques
permet d'économiser : définissez-le comme *Reviewer Model* du profil.

<a id="storage"></a>

## Stockage

Les critiques et les fils sont stockés avec la partie de l'histoire, ils font donc partie des [sauvegardes du livre](../books/backups.md) et des copies.
[Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) ne les copie pas. Les profils sont
stockés dans vos paramètres utilisateur.
