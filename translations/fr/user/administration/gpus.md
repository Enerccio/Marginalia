---
label: GPU
order: 84
---

# GPU

Une carte graphique ne contient souvent qu'un seul modèle à la fois : le modèle de langage, ou le modèle d'images, ou le modèle de parole. L'onglet **GPUs** de la page Admin permet aux modèles et aux serveurs d'une même carte de l'utiliser à tour de rôle, afin qu'une image ou un livre audio ne démarre pas pendant que le modèle de langage remplit la carte, et que le modèle de langage revienne quand on a besoin de lui.

Vous le configurez une seule fois, en tant qu'administrateur ; chaque utilisateur choisit ensuite un verrou pour son IA ou ses backends.

<a id="what-it-is-made-of"></a>

## De quoi il se compose

| | |
|---|---|
| **GPU** | Une carte (ou toute machine qui ne contient qu'un modèle à la fois) : son nom, **Also used outside Marginalia** (voir [ci-dessous](#a-gpu-that-others-use-too)), et le **card arbiter** (l'arbitre de la carte) avec son jeton, quand d'autres programmes partagent la carte via gpu-control (voir [Partager la carte avec d'autres programmes](#sharing-the-card-with-other-programs)). |
| **GPU lock** | Une façon d'utiliser un GPU : ce qui est chargé dessus. Par exemple *Modèle de langage*, *ComfyUI* et *Parole* sur le même GPU. Un verrou a deux listes ordonnées d'étapes : les **acquire steps** le chargent (démarrer un conteneur, charger un modèle, décharger d'abord ce qui doit partir), les **release steps** en libèrent la carte (arrêter le conteneur, décharger le modèle). Une troisième liste, les **steps before every job**, s'exécute avant chaque tâche du verrou, que le GPU le détienne ou non (avant les étapes d'acquisition s'il ne le détient pas) : elle sert à ce qu'il faut vérifier à chaque fois, parce qu'autre chose a pu utiliser la carte. **Jobs at once** limite le nombre de tâches du verrou qui s'exécutent en même temps (un serveur d'images qui produit une image à la fois : 1 ; 0 pour aucune limite). Sur un GPU doté d'un arbitre de carte, **Models on the card** et **Containers on the card** indiquent ce que la carte doit contenir pour le verrou. |
| **GPU step** | Une requête HTTP : une adresse, une méthode, des en-têtes (`Name: value`, un par ligne, stockés chiffrés, de sorte qu'une clé bearer peut y être écrite), un corps, un délai d'expiration (vide : 60 secondes) et une attente après la réponse. Une étape peut servir à plusieurs verrous, par exemple une seule étape *décharger le modèle de langage* que le verrou d'images et le verrou de parole exécutent tous deux en premier. **Test** lance la requête immédiatement. |

![La fenêtre d'un verrou](../../images/gpu-lock-dialog.png)

Choisissez le verrou dans :

- les [réglages d'une IA](../inference-providers.md) (**GPU lock** dans les réglages généraux), pour le modèle de langage ;
- un backend du [générateur d'images](../extensions/image-generator.md#one-gpu-for-the-model-and-the-images) ;
- un backend du [livre audio](../extensions/audiobook-server.md#one-gpu-for-the-model-and-the-speech).

La case **GPU lock** n'apparaît que s'il existe au moins un verrou.

<a id="variables-in-the-steps"></a>

## Les variables dans les étapes

Une étape peut désigner ce à quoi sert la tâche, de sorte qu'une seule étape convient à plusieurs modèles et que les verrous n'ont pas à être modifiés quand vous en essayez un autre. Dans l'adresse, les en-têtes et le corps :

| Variable | Correspond à |
|---|---|
| `{{model}}` | le modèle qu'utilise la tâche : l'identifiant de modèle de l'IA (tel qu'il figure dans les réglages de l'IA, par exemple `openai/big-32b` via LiteLLM), le modèle d'un backend de livre audio (`higgs-audio-v3`, `chatterbox-turbo`), de la reconnaissance vocale ou du backend d'images ; vide pour une tâche qui n'en a pas (le nettoyage des extraits) |
| `{{lock}}` | le nom du verrou |
| `{{text_model}}` | uniquement pour une tâche de génération de texte : l'identifiant de modèle de son IA (le même que `{{model}}`) ; vide pour les tâches de parole et d'images |
| `{{last_text_model}}` | toute tâche : le modèle de la dernière génération de texte sur ce verrou, mémorisé dès le démarrage de cette tâche (une tâche de texte voit donc le sien) ; vide avant la première génération de texte et après un redémarrage de Marginalia |

Des filtres modifient la valeur : `{{model | strip:openai/}}` retire le préfixe quand la valeur commence par lui (le nom de route de LiteLLM, que le serveur situé derrière ne connaît pas), `{{model | last}}` garde ce qui suit le dernier `/`, `{{model | json}}` l'échappe pour une chaîne JSON et `{{model | url}}` l'encode pour une adresse ; ils peuvent être enchaînés (`{{model | last | json}}`). Les étapes d'acquisition et les étapes exécutées avant chaque tâche reçoivent les valeurs de la tâche ; les étapes de libération reçoivent celles de la dernière tâche du verrou chargé (le modèle qui doit être déchargé). **Test** exécute une étape avec les variables vides.

<a id="how-the-turns-work"></a>

## Comment fonctionne le tour de rôle

- Chaque requête à un modèle, chaque image et chaque lot ou échantillon de livre audio prend le verrou de son IA ou de son backend **pour sa propre durée**.
- Quand le GPU est déjà chargé avec ce verrou, la tâche démarre immédiatement et aucune étape ne s'exécute, à l'exception des **steps before every job** du verrou.
- Quand il est chargé avec un autre verrou, la tâche attend que les tâches de ce verrou soient terminées. Les **release steps** de ce verrou s'exécutent alors (toutes, même si l'une échoue), puis les étapes exécutées avant chaque tâche et les **acquire steps** du nouveau verrou (dans l'ordre ; le premier échec les arrête et la tâche échoue avec le message de l'étape).
- Quand une étape de libération échoue, le nouveau verrou n'est pas chargé du tout (la carte est peut-être encore pleine) : la tâche échoue avec l'erreur et le GPU reste avec le verrou qu'il avait. La prochaine tâche d'un autre verrou essaie à nouveau de le libérer.
- Après une tâche, le GPU **reste chargé** avec son verrou. Rien n'est déchargé au bout d'un délai : une fenêtre d'images laissée ouverte, repliée ou fermée ne retient aucun GPU, et le modèle d'images reste chargé jusqu'à ce que le modèle de langage (ou un autre verrou) ait besoin de la carte.
- Les tâches attendent dans leur ordre d'arrivée. Dès qu'une tâche attend un autre verrou, les nouvelles tâches du verrou chargé attendent derrière elle : un modèle de langage très sollicité ne peut donc pas faire attendre une image indéfiniment.
- Une IA ou un backend sans verrou, ou avec un verrou qui a été supprimé, n'attend rien.

Ce que contient un GPU n'est connu que pendant que l'application tourne : après un redémarrage, rien n'est considéré comme chargé, et la première tâche n'exécute que ses étapes d'acquisition.

<a id="a-gpu-that-others-use-too"></a>

## Un GPU que d'autres utilisent aussi

Les verrous n'ordonnent que les tâches de Marginalia. Ce qu'il sait du contenu de la carte vient de ses propres tâches : après un redémarrage de Marginalia, ou quand un autre programme, un script ou une personne charge un modèle sur la carte (une requête au routeur qui réveille le modèle de langage, un workflow mis en file d'attente dans la propre page de ComfyUI), ce que Marginalia croit chargé est faux, et une tâche peut démarrer sur une carte pleine.

- **Also used outside Marginalia** sur le GPU fait que Marginalia cesse de se fier à ce qu'il sait : les **étapes d'acquisition s'exécutent avant chaque tâche**, et pas seulement quand le GPU change de verrou (les étapes de libération, elles, ne s'exécutent toujours que lors d'un changement). Les étapes d'acquisition de chaque verrou doivent alors faire de la place par elles-mêmes (décharger les autres modèles, arrêter l'autre serveur) et pouvoir être répétées sans risque : le démarrage d'un serveur qui tourne déjà, le déchargement d'un modèle qui n'est pas chargé et l'arrêt d'un conteneur déjà arrêté doivent répondre par un succès, sinon chaque tâche échoue. Cela coûte ces requêtes à chaque tâche.
- Les **Steps before every job** font la même chose pour un seul verrou, sans toucher aux autres : seules les étapes à vérifier à chaque fois (décharger les modèles de l'autre programme, s'assurer qu'un serveur répond) s'exécutent avant chaque tâche, le reste uniquement lors d'un changement.
- L'endroit sûr pour cela est la machine du GPU elle-même, par laquelle passent tous les utilisateurs : un proxy dont la commande *démarrer ComfyUI* décharge d'abord le modèle de langage, un hook de routeur qui arrête ComfyUI avant de charger le modèle de langage. Ainsi, personne ne peut remplir la carte deux fois, quel que soit le programme qui le demande.
<a id="sharing-the-card-with-other-programs"></a>

## Partager la carte avec d'autres programmes

Les étapes ci-dessus permettent aux tâches de Marginalia de passer chacune à leur tour, et *Also used outside Marginalia* lui fait vérifier la carte avant chaque tâche. Cela ne suffit pas lorsqu'un autre programme, qui utilise lui aussi la carte à tour de rôle, tourne en même temps (un assistant avec son propre modèle et son serveur vocal sur le même routeur `llama-server`) : chaque programme ne vérifie la carte qu'au démarrage de sa tâche, rien ne la réserve pendant que la tâche s'exécute, si bien que le déchargement lancé par un programme peut éjecter le modèle de l'autre **au beau milieu d'une réponse**.

[`tools/gpu-control`](https://github.com/Enerccio/Marginalia/tree/master/tools/gpu-control) peut servir d'**arbitre de la carte** : c'est lui qui décide qui dispose de la carte. Un programme s'y connecte et détient un **bail** tant qu'il utilise la carte ; les autres attendent dans l'ordre de leurs demandes. gpu-control bascule lui-même la carte : il décharge les modèles et arrête les conteneurs dont le détenteur suivant n'a pas besoin, démarre et charge ceux qu'il a demandés, et ne lui donne la carte qu'ensuite. Comme il est le seul à modifier la carte, il sait toujours ce qu'elle contient.

Pour l'utiliser :

1. Sur le GPU, renseignez dans **Card arbiter** l'adresse du bail de gpu-control (`wss://gpu-server:8000/gpu/lease`, ou simplement la racine de gpu-control, `http://gpu-control:8000`) et son **jeton** (`GPU_CONTROL_TOKEN`). gpu-control doit être joint directement, et non à travers LiteLLM, qui ne transmet pas la connexion.
2. Sur chaque verrou du GPU, indiquez ce que la carte doit contenir pour lui : **Models on the card** (les identifiants de modèles du routeur, séparés par des virgules, variables autorisées : `{{model | strip:openai/}}` pour le modèle qu'utilise l'IA, quel qu'il soit) et **Containers on the card** (`chatterbox`, `comfyui-amd`, les noms que gpu-control connaît). Un verrou qui fait tourner un modèle vocal à côté du modèle de langage mentionne les deux.
3. Supprimez les étapes qui déchargent ou arrêtent quelque chose (*Décharger le modèle de langage*, *Arrêter ComfyUI*, `/llama/unload` avec `keep`) : c'est désormais gpu-control qui s'en charge, et un déchargement lancé par Marginalia éjecterait le modèle du programme qui détient la carte. Les étapes qui font autre chose (un préchauffage, le vidage d'un cache) peuvent rester ; elles s'exécutent comme avant.

Son comportement :

- Marginalia conserve le bail **entre ses tâches** (le modèle reste chaud, comme avec un verrou chargé sans arbitre). Lorsqu'un autre programme demande la carte, les tâches en cours se terminent, aucune nouvelle tâche ne démarre, et Marginalia rend la carte. Sa tâche suivante fait la queue et récupère la carte quand son tour arrive.
- Une tâche d'un verrou qui a besoin d'autres modèles que ceux pour lesquels la carte a été accordée (une autre IA sur le même verrou) redemande la carte.
- Lorsque Marginalia s'arrête ou perd le réseau, la connexion se ferme et la carte est aussitôt libre ; lorsque gpu-control redémarre, Marginalia se reconnecte à la tâche suivante.
- Une tâche qui attend la carte peut être arrêtée comme d'habitude. Pendant qu'elle attend, l'onglet indique qui détient la carte (*Waiting for the card (joi holds it)*).
- **Le coût :** lorsque deux programmes alternent rapidement, chaque réponse attend la fin de la tâche en cours de l'autre, puis la bascule (environ 20 secondes pour recharger un modèle 12B). Un agent qui appelle des fonctions rend la carte entre ses appels lorsque quelqu'un attend.
- Avec un arbitre de la carte, *Also used outside Marginalia* n'est pas nécessaire : le bail dit ce que la carte contient.

L'autre programme doit lui aussi utiliser le bail (Joi le fait) ; un programme qui charge des modèles de son propre chef continue de remplir la carte à l'insu de son détenteur.

<a id="the-tab"></a>

## L'onglet

L'onglet affiche la liste des GPU avec le verrou actuellement chargé sur chacun (*Unknown* si rien n'a encore tourné ou s'il a été déchargé) et le nombre de tâches en cours et en attente, puis les verrous et les étapes, chacun avec des boutons pour ajouter, modifier et supprimer. **Refresh** relit ce que contiennent les GPU.

![L'onglet des GPU avec un GPU, un verrou et les étapes](../../images/admin-gpus.png)

**Unload now** libère un GPU à la main, par exemple pour utiliser la carte à autre chose en dehors de Marginalia : il attend les tâches en cours, exécute les étapes de libération du verrou chargé et laisse le GPU dans un état inconnu (y compris si une étape a échoué ; le message indique laquelle). La tâche suivante recharge son verrou.

Supprimer un GPU supprime ses verrous ; supprimer une étape la retire des verrous qui l'exécutent. Les IA et les moteurs qui désignaient un verrou supprimé fonctionnent sans verrou.

<a id="an-example-one-card-several-models"></a>

## Un exemple : une carte, plusieurs modèles

Avec `llama-server` derrière LiteLLM et un proxy du type [`tools/gpu-control`](../extensions/audiobook-server.md#what-answers-those-addresses) qui démarre et arrête des conteneurs :

| Étape | Requête |
|---|---|
| Décharger le modèle de langage | `POST http://litellm:4000/v1/chat/completions` avec l'en-tête `X-Llama-Unload: all` (voir [Libérer le GPU pour un autre modèle](../prompt-cache.md#freeing-the-gpu-for-another-model)) |
| Démarrer ComfyUI / Arrêter ComfyUI | `POST http://litellm:4000/gpu/comfy/start` / `.../stop` |

Si seul Marginalia l'utilise, chaque verrou libère la carte de ce qu'il y a mis, et rien de plus :

| Verrou | Étapes d'acquisition | Étapes de libération | Tâches simultanées |
|---|---|---|---|
| Modèle de langage | (aucune : le routeur le charge à la requête suivante) | Décharger le modèle de langage | 1 |
| Images ComfyUI | Démarrer ComfyUI | Arrêter ComfyUI | 1 |
| Voix ComfyUI | Démarrer ComfyUI | Arrêter ComfyUI | 1 |
| Reconnaissance vocale ComfyUI | Démarrer ComfyUI | Arrêter ComfyUI | 1 |
| Nettoyage des clips | Démarrer ComfyUI | Arrêter ComfyUI | 1 |

Un lot de synthèse vocale après une discussion exécute *Décharger le modèle de langage* (la libération du modèle de langage) puis *Démarrer ComfyUI* ; le message de discussion suivant exécute d'abord *Arrêter ComfyUI*. Les verrous ComfyUI sont distincts à dessein : passer de l'un à l'autre arrête puis redémarre ComfyUI, ce qui libère la mémoire qu'un modèle conserve après son déchargement (Higgs en fp32 conserve environ 16 Go de la mémoire du serveur), si bien que le modèle d'images, Higgs, la reconnaissance et les modèles de nettoyage ne s'y trouvent jamais ensemble.

Avec **Also used outside Marginalia**, chaque acquisition doit au contraire faire elle-même de la place : *Modèle de langage* s'acquiert avec *Arrêter ComfyUI*, et chaque verrou ComfyUI avec *Décharger le modèle de langage, Démarrer ComfyUI*.

Lorsqu'un autre programme utilise **le même routeur `llama-server`** avec son propre modèle (par exemple un petit modèle à côté de son modèle vocal), *Décharger le modèle de langage* éjecterait aussi son modèle, et son propre déchargement éjecterait celui de Marginalia. `tools/gpu-control` dispose d'un appel qui décharge tous les modèles du routeur **sauf** ceux qui sont nommés : une étape `POST http://litellm:4000/gpu/llama/unload` avec le corps `{"keep": ["{{model | strip:openai/}}"]}` (son README décrit le pass-through). Faites-en une **étape avant chaque tâche** de *Modèle de langage* : chaque IA sur ce verrou conserve son propre modèle, quelle que soit celle que vous choisissez ; l'autre programme fait de même avec son propre modèle avant chacune de ses tâches. Lorsque le modèle à conserver est le seul chargé, l'appel ne fait rien et répond aussitôt, de sorte qu'aucun des deux programmes n'a besoin de connaître l'autre.

Lorsqu'**un seul verrou sert le modèle de langage et le modèle vocal** (tous deux tournent côte à côte sur la carte), `{{model}}` dans cette étape désigne le modèle vocal pendant une tâche vocale, auquel aucun modèle du routeur ne correspond, et le modèle de langage serait déchargé juste après chaque réponse. Conservez plutôt `{{last_text_model}}`, `{"keep": ["{{last_text_model | strip:openai/}}"]}` : chaque tâche du verrou conserve le modèle de la dernière génération de texte, quel que soit le type de tâche. Avant la première génération de texte, rien n'est conservé, et la première charge son modèle.

Pour ComfyUI, le même genre d'étape est `POST http://litellm:4000/gpu/comfy/ensure` : elle ne fait rien quand ComfyUI répond, démarre le conteneur quand il est arrêté, et le redémarre quand il tourne mais que ComfyUI ne répond pas (planté à l'intérieur, figé), puis attend qu'il soit prêt. Placée comme étape avant chaque tâche des verrous ComfyUI, elle garantit que ComfyUI est bien en vie, quel que soit celui qui l'a arrêté.

L'IA du modèle de langage choisit *Modèle de langage*, le moteur d'images *Images ComfyUI*, le moteur vocal *Voix ComfyUI*, la [reconnaissance vocale](../extensions/audiobook.md#speech-recognition) et le [nettoyage des clips](../extensions/audiobook.md#cleanup-of-clips) du livre audio leurs propres verrous.
