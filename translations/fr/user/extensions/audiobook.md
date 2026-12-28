---
label: Livre audio
order: 27
---

# Livre audio

Transforme un livre en livre audio, partie par partie, grâce à un serveur de synthèse vocale : une voix pour le narrateur et une pour chaque personnage, conservées
avec les parties du livre et lues dans le lecteur. Vous pouvez le laisser tourner seul (le modèle indique qui parle et comment, le serveur
de synthèse vocale lit) pour obtenir un brouillon, ou bien travailler les parties une à une dans le **Studio du livre audio**, en regardant exactement ce qui est envoyé au
serveur de synthèse vocale et en le modifiant à la main, puis exporter le résultat en fichiers mp3 avec des marques de chapitres.

L'extension ne produit pas la voix elle-même : elle s'adresse à un **Chatterbox-TTS-Server** que vous faites tourner vous-même (voir
[Mise en place du serveur de synthèse vocale](audiobook-server.md)). Le texte du livre n'est jamais modifié et n'est jamais envoyé à personne d'autre qu'aux serveurs
que vous avez indiqués ; l'audio est stocké dans votre propre installation, sous forme de ressources liées aux parties.

<a id="what-you-need"></a>

## Ce qu'il vous faut

- Un serveur de synthèse vocale et, s'il partage la carte graphique avec votre modèle de langage, les requêtes qui lui font de la place puis l'arrêtent à nouveau
  ([Mise en place du serveur de synthèse vocale](audiobook-server.md)).
- Des voix : un court **extrait de référence** (de 12 à 30 secondes d'une seule personne, sans musique) pour chaque voix que vous voulez cloner, ou l'un des fichiers de voix
  du serveur. Un narrateur a besoin d'une voix de lecture calme et régulière.
- Pour un livre à plusieurs voix, un modèle de langage capable d'étiqueter le texte. Par défaut, c'est le modèle du livre.
- **ffmpeg** est facultatif. Sans lui, tout fonctionne avec le mp3. Avec lui sur le serveur (il est présent dans l'image Docker, et sur un poste de bureau il est trouvé dans le `PATH` ou dans les
  dossiers habituels comme `/opt/homebrew/bin` ; la variable `MARGINALIA_FFMPEG` le désigne lorsqu'il se trouve ailleurs), l'export dispose du format **m4b**, et un administrateur peut stocker l'audio en wav.

<a id="the-settings"></a>

## Les paramètres

*Settings → Extension Settings → Audiobook Settings* est le panneau de votre compte ; enregistrez la page *Paramètres* après l'avoir modifié.

![Le panneau avec un backend et les acteurs](../../images/plugin-audiobook-settings.png)

### Backends

Un backend est un serveur de synthèse vocale et le modèle avec lequel il parle. Ajoutez-en un avec **+**. **Duplicate** copie celui qui est sélectionné (adresse, clés, verrou GPU,
voix, valeurs par défaut et requêtes avant et après un lot) sous un nouveau nom : c'est le moyen rapide d'obtenir un backend d'un autre modèle sur la même machine,
par exemple Higgs à côté de Chatterbox, où vous changez ensuite le modèle, l'adresse et les requêtes de démarrage et d'arrêt.

| Réglage | Ce qu'il fait |
|---|---|
| Name | Le nom affiché dans la boîte de dialogue Convert. |
| Address | L'adresse de base du serveur de synthèse vocale, ou de ce qui lui transmet les requêtes, par exemple `http://localhost:8004`. |
| Clé d'API | Envoyée comme jeton « bearer » si le serveur (ou votre proxy) en demande une. Elle est stockée chiffrée et n'est plus affichée ; saisissez-en une nouvelle pour la remplacer, ou **Retirer la clé**. |
| Speech model | **Chatterbox Turbo** (anglais, avec des balises sonores comme `[sigh]`, le plus rapide et le modèle par défaut), **Chatterbox** (anglais, avec une *exaggeration* de l'interprétation), **Chatterbox Multilingual** (23 langues), **DramaBox in ComfyUI** (anglais, émotions fortes ; voir [ci-dessous](#dramabox-acted-emotions)) ou **Higgs Audio v3 in ComfyUI** (nombreuses langues, rend l'humeur d'une réplique et des sons tels que pleurs, halètements ou gémissements ; voir [ci-dessous](#higgs-audio-v3-emotions-and-sounds)). Le [verrou GPU](../administration/gpus.md) du backend (ou les requêtes avant un lot) doit laisser ce modèle chargé. Un livre qui a besoin d'un autre modèle utilise un autre backend. |
| GPU lock | Le [verrou GPU](../administration/gpus.md) du GPU sur lequel tourne le serveur, lorsqu'il le partage avec le modèle de langage ou d'autres serveurs (ceux du [Image Generator](image-generator.md) aussi) : chaque lot et chaque échantillon passe à son tour sur le GPU et le verrou charge d'abord le serveur de synthèse vocale. Affiché seulement si l'administrateur a configuré des verrous GPU. |
| The server is on this machine or on my network | Autorise les adresses du réseau local. Laissez-le désactivé pour un serveur dans le cloud : on ne peut alors pas lui faire appeler votre propre machine. |
| Timeout of a request | Le temps d'attente pour un morceau de parole. |
| Restart the server after (pieces) | Pour un serveur de synthèse vocale qui fuit de la mémoire et qui est tué par le système lors d'un long lot : après ce nombre de morceaux, les requêtes après le lot puis les requêtes avant le lot sont refaites au milieu du lot (arrêt, démarrage, chargement), et le travail se poursuit avec un serveur tout neuf. 0 (la valeur par défaut) ne le fait jamais. Un serveur qui meurt est redémarré quoi que vous réglez ici, voir [Dépannage](audiobook-server.md#troubleshooting). |
| Key of the requests around a batch | La clé que portent, sous la forme `Authorization: Bearer`, les requêtes avant et après un lot. Elle est stockée chiffrée et n'est plus affichée (**Retirer la clé** l'efface), si bien qu'il n'est pas nécessaire de l'écrire dans les en-têtes de chaque requête, où elle serait lisible. Vide : la *Clé d'API* ci-dessus est utilisée, ce que vous voulez lorsqu'un seul proxy comme LiteLLM sert tout. Une requête qui a son propre en-tête `Authorization` le conserve. |
| Narrator voice | Le narrateur d'un livre qui n'a pas de distribution. Un fichier de voix du serveur s'écrit `predefined:Henry.wav`. |
| Precision | Higgs uniquement : la précision dans laquelle le modèle calcule. **fp32** (la valeur par défaut) est le choix sûr : sur une carte AMD, **bf16** transformait des morceaux en charabia, en effets sonores et en mauvaises voix. bf16 demande environ moitié moins de mémoire graphique (environ 8 Go au lieu de 16) et est plus rapide là où il fonctionne. |
| Send the text of the clip to Higgs | Higgs uniquement, expérimental : le [texte de l'extrait](#voices-and-clips) l'accompagne. Laissez-le désactivé : lors des essais, il changeait la voix. |
| Check the length of the pieces | Activé par défaut. Un morceau bien plus long que son texte (4 s plus 0,6 s par mot : le modèle a continué à parler, ou a produit un son à la place des mots) est refait avec la graine suivante, jusqu'à **Nouvelles tentatives** fois ; la première prise de bonne durée est conservée, sinon la plus courte. |
| Check the words with speech recognition | Désactivé par défaut, activé pour DramaBox ; nécessite la [reconnaissance vocale](#speech-recognition). Après chaque lot, chaque morceau est transcrit et comparé à son texte. Un morceau qui s'écarte de plus de **Max. word errors (%)** de ses mots est refait avec la graine suivante puis vérifié à nouveau, jusqu'à **Nouvelles tentatives** tours ; la prise comportant le moins de mots erronés est conservée. La conversion indique combien de morceaux ont été refaits et combien diffèrent encore. |
| Defaults of a segment | Température, poids CFG, vitesse et taille des blocs avec lesquels démarre un morceau (le studio peut les modifier pour un seul morceau). Higgs n'utilise que la température, DramaBox aucun d'entre eux. |
| Before a batch, After a batch | Requêtes faites autour de chaque lot de parties (et de chaque échantillon), à l'intérieur du verrou GPU. Libérer la carte graphique et démarrer le serveur de synthèse vocale est le travail du verrou GPU ; voir [Un seul GPU pour le modèle et la voix](audiobook-server.md#one-gpu-for-the-model-and-the-speech). Vide : ne fait rien. |

**Tester la connexion** fait ce que fait un lot : il prend le verrou GPU (de sorte qu'un serveur de synthèse vocale arrêté est démarré), fait les requêtes avant un lot, demande au serveur s'il est présent et s'il a un modèle chargé,
puis fait les requêtes après le lot. Sans verrou ni requêtes, il se contente de poser la question.

Un livre qui comporte des morceaux dans une autre écriture (du japonais dans un livre anglais) les envoie au modèle multilingue, si vous avez un backend
pour cela, avec leur langue ; ils restent sur le modèle du livre si vous n'en avez pas (DramaBox ne parle qu'anglais et les lit mal). Un livre Higgs les garde : Higgs les lit lui-même, avec la même voix.
<a id="higgs-audio-v3-emotions-and-sounds"></a>

### Higgs Audio v3 : émotions et sons

Avec un moteur **Higgs Audio v3 in ComfyUI**, les étiquettes du modèle de langage sont rendues à l'oreille. L'adresse du moteur est celle de votre ComfyUI
(avec les nœuds TTS Audio Suite, voir [Mettre en place le serveur vocal](audiobook-server.md#higgs-audio-v3-in-comfyui)).

- Le **ton** d'une réplique est interprété : triste, en colère, joyeux, amusé, tendu, effrayé, surpris, tendre, sarcastique, suppliant, désespéré,
  dégoûté, excité, chuchoté ou crié. Un ton marqué (intensité de 0,8 et plus) est plus expressif, un ton faible (inférieur à 0,2) est lu sans relief.
  Le narrateur lit sans relief.
- Le modèle de langage peut glisser davantage de **sons** dans les répliques que pour Chatterbox Turbo : rire, petit rire, gloussement, soupir, souffle coupé, toux, raclement de gorge,
  reniflement, éternuement, grognement, pleurs, sanglot, cri, halètement, gémissement, fredonnement et chuintement.
- Le programme lit aussi la **narration autour de chaque réplique** (en anglais) et donne à la réplique le son qu'elle nomme, lorsque le modèle n'en a mis aucun :
  *"You look funny," she giggled.* donne un gloussement, *She burst out laughing. "Careful!"* un rire, *a soft moan escaped her lips. "Yes..."* un gémissement,
  *panting* ou *out of breath* un halètement, *cried quietly* ou *burst into tears* des pleurs. Il ignore ce qui ressemble seulement à un son : *"Stop!" she cried.*
  (une exclamation), *moaned about the weather*, *the wind moaned*, *the floorboards groaned*, *stifled a giggle*, *didn't laugh*, ainsi qu'un son que la narration
  attribue à un autre personnage nommé. *"You look funny," he mocked her.* donne un ton sarcastique ou amusé, mais aucun son. La narration elle-même est lue telle qu'elle est écrite.
- **Le narrateur est toujours lu sans relief** : ni sons ni humeur, y compris pour une réplique que le modèle a laissée au narrateur.
- Higgs n'a pas besoin d'un extrait par humeur : un seul extrait d'une voix suffit. Il reproduit l'enregistrement de l'extrait, si bien qu'un extrait propre compte davantage
  qu'avec Chatterbox ([Un bon extrait](#a-good-clip)).
- Chaque morceau est produit par ComfyUI, dont la mémoire est vidée ensuite (quelques secondes par morceau), ce qui évite à certaines cartes graphiques de planter.
- Higgs poursuit souvent après le dernier mot d'un morceau (une respiration, le début d'un autre son) et l'extrait s'arrête en plein milieu, ce qui s'entend comme
  un bref « whoosh » avant la pause. Avec **ffmpeg**, l'extension coupe cette fin et fait un fondu de sortie sur chaque morceau ; sans lui, les morceaux restent tels que Higgs les a produits.
- Le modèle Higgs Audio v3 est soumis à une **licence de recherche non commerciale** : un livre audio que vous vendez nécessite une licence de Boson AI.

<a id="dramabox-acted-emotions"></a>

### DramaBox : émotions jouées

**DramaBox in ComfyUI** joue une réplique avec plus de force que les autres modèles : un cri, un sanglot dans la voix, un chuchotement tremblant. Il parle **uniquement anglais**, et
son adresse est celle de votre ComfyUI avec les nœuds TTS Audio Suite, comme pour Higgs (voir [Mettre en place le serveur vocal](audiobook-server.md#dramabox-in-comfyui)).

- On indique à DramaBox en mots comment parler. L'extension écrit une courte indication avant chaque morceau et met le texte entre guillemets :
  `A woman says angrily, "Get out."` Seul ce qui est entre guillemets est prononcé. L'indication tient compte du locuteur, du ton et de l'intensité (en dessous de 0,2 : simplement
  *says*) ; vous la voyez dans le texte prononcé du morceau dans le studio et vous pouvez y écrire la vôtre, qui reste alors telle que vous l'avez écrite.
- *A man*, *A woman* ou *A person* vient du **Genre** de l'[acteur](#actors) que l'on entend, ou de ce que l'étiquetage dit d'un locuteur sans nom. Renseignez-le
  pour vos acteurs. Le narrateur est toujours lu sur un ton égal.
- Il n'y a **aucun son** : une balise de son, comme un rire, est ignorée.
- Il faut des voix créées à partir d'un **extrait**, dont il utilise les 10 premières secondes, ou une voix de la suite.
- Il lui arrive de dire quelque chose qui n'est pas dans le texte, surtout avant le premier mot. **Vérifier les mots par reconnaissance vocale** est donc activé pour un moteur DramaBox
  et refait un tel morceau ; configurez la [reconnaissance vocale](#speech-recognition), sans quoi rien n'est vérifié.
- Ses extraits commencent et finissent par du silence, un souffle ou des respirations. Avec **ffmpeg**, l'extension les coupe ; sans lui, ils restent.
- Une longue réplique est produite en plusieurs morceaux plus courts, avec la même indication, puis assemblée.
- **Licence :** la LTX-2 Community License. Une entreprise dont le chiffre d'affaires annuel atteint 10 millions de dollars américains ou plus a besoin d'une licence payante, ce que vous publiez doit
  indiquer que cela a été généré par une machine, et vous ne devez pas imiter une personne sans son consentement. Lisez la licence avant de publier un livre audio réalisé avec lui.

<a id="dramabox-for-the-emotional-lines-only"></a>

#### DramaBox pour les seules répliques chargées d'émotion

Un livre peut utiliser deux moteurs. Lorsque vous avez un moteur DramaBox et qu'un autre moteur est utilisé, choisissez celui de DramaBox dans **Moteur pour les répliques chargées d'émotion** sous
*Moteur utilisé*. DramaBox prononce alors une réplique lorsque toutes ces conditions sont réunies ; le moteur utilisé lit tout le reste :

- c'est un personnage qui la prononce, et non le narrateur ;
- elle a un ton autre que neutre ou calme, avec une intensité de 0,4 ou plus, la partie doit donc avoir été étiquetée ;
- elle est en alphabet latin et ne contient aucun son ;
- la voix du locuteur est un extrait.

Ne l'utilisez pas pour un livre dans une autre langue que l'anglais. Une conversion produit d'abord tous les morceaux d'un moteur, puis ceux de l'autre, de sorte que la carte graphique change
de modèle une seule fois par lot, et non à chaque réplique. Les parties déjà annotées conservent leurs moteurs jusqu'à ce que vous les annotiez de nouveau.

<a id="speech-recognition"></a>

### Reconnaissance vocale

La **Reconnaissance vocale** transcrit ce que dit une réplique. Elle vérifie les morceaux d'un lot (lorsqu'un moteur a **Vérifier les mots par reconnaissance vocale**) et reconnaît le [texte d'un extrait de voix](#voices-and-clips). Choisissez où elle s'exécute :

| Réglage | Ce qu'il fait |
|---|---|
| Reconnaissance vocale | **ComfyUI (Granite ASR)** : le modèle vocal Granite du TTS Audio Suite dans votre ComfyUI (l'adresse est celle de ComfyUI). **Compatible OpenAI (whisper)** : tout serveur avec `/v1/audio/transcriptions`, comme un serveur whisper (faster-whisper, speaches) ou l'API OpenAI. |
| Address, Api key | L'adresse de ComfyUI, ou la base de l'API (avec ou sans `/v1`) ; la clé est stockée chiffrée. Adresse vide : pas de reconnaissance vocale. |
| GPU lock | Le [GPU lock](../administration/gpus.md) que prend la reconnaissance. Sur une seule carte avec Higgs en fp32, donnez-lui un verrou à part dont les étapes redémarrent ComfyUI : ComfyUI garde le modèle vocal dans la mémoire du serveur, et charger la reconnaissance à côté a épuisé la mémoire du serveur. |
| Model of the recognition | Vide : `granite-speech-4.1-2b` pour ComfyUI, `whisper-1` pour le serveur compatible OpenAI. |
| Timeout, The server is on this machine or on my network | Comme pour un moteur. |

**Tester la connexion** vérifie que ComfyUI possède les nœuds, ou que le serveur répond. Les morceaux d'un lot sont vérifiés après le lot, lorsque le serveur vocal
est rendu, de sorte que la reconnaissance et le modèle vocal n'ont jamais besoin de la carte en même temps.
<a id="cleanup-of-clips"></a>

### Nettoyage des extraits

**Nettoyage des extraits** nettoie un extrait de référence sur un ComfyUI équipé de la [TTS Audio Suite](audiobook-server.md#higgs-audio-v3-in-comfyui) (la même
que celle qui fait fonctionner Higgs). Le résultat est une nouvelle **version** de l'extrait dans [Voix et extraits](#voices-and-clips) ; l'extrait lui-même reste en place.

| Réglage | Ce qu'il fait |
|---|---|
| Address, Api key | L'adresse de ComfyUI ; la clé est stockée chiffrée. Adresse vide : pas de nettoyage. |
| GPU lock | Le [verrou GPU](../administration/gpus.md) que prend le nettoyage. Donnez-lui un verrou à lui, et non celui de la synthèse vocale ou de la reconnaissance vocale, dont les étapes redémarrent ComfyUI, afin que les modèles de nettoyage ne soient jamais chargés à côté du modèle de synthèse vocale. |
| Timeout, The server is on this machine or on my network | Comme pour un moteur (le délai concerne un seul nettoyage, 10 minutes par défaut : ComfyUI télécharge un modèle la première fois qu'il est utilisé). |
| Cleanup | Les nettoyages (préréglages) proposés dans Voix et extraits, par nom. Chacun est une liste d'étapes exécutées l'une après l'autre. **Nettoyages par défaut** rétablit ceux qui sont fournis d'origine. |

Une étape est de l'un des types suivants :

- **Modèle de séparation** : un modèle de la suite qui sépare l'audio en deux, la partie *extraite* et la partie *restante*, et en garde une. La partie
  qui contient la voix dépend du modèle : un modèle de voix (`MelBandRoformer`) extrait la voix, un modèle de réduction du bruit ou de la réverbération extrait le bruit ou la
  pièce, il faut donc garder la partie restante. **Aggressiveness** (de 0 à 20) décide de l'importance de ce qui est retiré.
- **Voice fixer** : restaure une voix dégradée (un téléphone, un vieil enregistrement). Il modifie davantage le son de la voix qu'une séparation.
- **ffmpeg (ici)** : le filtre de **Nettoyer avec ffmpeg**, exécuté par l'application entre les étapes sur ComfyUI.
- **Normaliser le volume (ici)** : relève (ou abaisse) le niveau de l'extrait jusqu'au volume que vous indiquez (-18 LUFS, comme pour le livre audio, par défaut), avec
  ffmpeg dans l'application. Seul le niveau change, les pics restent sous le seuil de saturation. Placez-la en dernier, après les étapes qui retirent quelque chose (elles
  rendent la voix plus faible). Un nettoyage composé uniquement de cette étape (et du filtre ffmpeg) n'utilise ni ComfyUI ni son verrou GPU.

Les nettoyages fournis d'origine : *Voice from music* (la voix extraite d'un film ou d'une chanson), *Remove noise*, *Remove echo* (la pièce et l'écho),
*Raise a quiet voice* (l'étape de volume seule), *Restore the voice* et *Film or game clip* (la voix séparée de la musique, puis la pièce, puis le bruit : retirer d'abord le bruit faisait ressortir la pièce
d'un extrait de film). *Remove echo* nécessite un correctif dans certaines configurations de ComfyUI, voir [le serveur de synthèse vocale](audiobook-server.md#higgs-audio-v3-in-comfyui). **Tester la connexion** vérifie que ComfyUI dispose des nœuds et remplit la liste des modèles avec ceux de votre
serveur. Les modèles sont téléchargés par ComfyUI la première fois qu'un nettoyage les utilise.

<a id="shared-speech-servers"></a>

### Serveurs de synthèse vocale partagés

Sur une installation à plusieurs utilisateurs, l'administrateur peut garder des serveurs de synthèse vocale pour tout le monde, afin qu'une machine GPU soit configurée une seule fois et que personne n'ait besoin d'une adresse ou d'une clé. L'administrateur le fait dans le même panneau (les dernières sections, visibles uniquement des administrateurs) : **Serveurs de synthèse vocale partagés** ouvre une fenêtre avec les mêmes champs qu'un moteur personnel, plus la définition de ceux qui peuvent l'utiliser : **tous les utilisateurs**, ou les utilisateurs choisis dans la liste. Un interrupteur, **Les utilisateurs peuvent ajouter leurs propres serveurs de synthèse vocale**, détermine si les moteurs ci-dessous sont toujours autorisés.

Ce que vous obtenez :

- **Moteur utilisé**, en haut du panneau, liste les serveurs partagés que vous pouvez utiliser (marqués *(shared)*) et les vôtres. La fenêtre *Convert to audio* et le studio utilisent celui que vous choisissez ; les commandes l'utilisent aussi.
- Vous ne voyez que le nom d'un serveur partagé, jamais son adresse, ses clés ni ses requêtes. Les lots de tous les utilisateurs sur une même adresse de serveur s'attendent les uns les autres, de sorte que deux utilisateurs ne peuvent pas lancer deux fois le même GPU.
- Lorsque l'administrateur vous retire un serveur, une tâche qui le nomme encore est refusée ; choisissez-en un autre.
- Lorsque l'administrateur désactive vos propres serveurs, le panneau l'indique. Ceux que vous avez ajoutés sont conservés et sont de nouveau utilisés si l'interrupteur est réactivé.
- La *Voix du narrateur* d'un serveur partagé devrait être un fichier de voix du serveur (`predefined:Henry.wav`) : un extrait de référence est une ressource d'un seul utilisateur et ne peut pas être lu par les autres. Les voix de vos acteurs fonctionnent comme d'habitude.

<a id="actors"></a>

### Acteurs

Un **acteur** est une voix à vous : un extrait de référence (l'une de vos [ressources](../resources.md) audio, ou une nouvelle ressource téléversée ici) ou un
fichier de voix du serveur, avec des voix propres pour une **humeur** (un murmure, un cri) ou une **langue** (un extrait qui parle
japonais). La langue l'emporte sur l'humeur, et sans voix pour elles, c'est la voix de l'acteur qui lit. Vos acteurs sont conservés dans
votre compte ; n'importe quel livre peut attribuer un acteur à son narrateur et à ses personnages.

Un acteur peut avoir une **accroche**, une courte note de votre cru : le personnage qu'il joue, un livre, *grave et âgé*, toute étiquette qui aide à
choisir le bon. Les sélecteurs d'acteur (les réglages, la distribution) l'affichent sous le nom, et *Voix et extraits* sous le nom dans
la liste des acteurs. Dans la distribution, saisissez du texte dans une zone d'acteur pour trouver un acteur par une partie de son nom ou de son accroche.

**Genre** indique si la voix est celle d'un homme ou d'une femme. [DramaBox](#dramabox-acted-emotions) en est informé à chaque réplique ; les autres modèles n'en ont pas besoin.

**Aperçu**, à côté d'une voix (dans l'acteur, les réglages et la distribution), fait prononcer quelques phrases avec cette voix (une phrase courte dans la langue de la voix pour une langue) et les lit ; lorsque le GPU contient autre chose, le verrou GPU charge d'abord le serveur de synthèse vocale. La flèche à côté propose d'autres échantillons : **avec sons** (un soupir, un rire, un halètement) pour les modèles qui les prononcent (Chatterbox Turbo, Higgs Audio v3), et pour Higgs et DramaBox chaque **humeur** de l'étiquetage (triste, chuchoté, sarcastique...). Lorsque la voix est un extrait, le bouton avec le fichier audio lit
l'**extrait de référence** lui-même tel qu'il est stocké, immédiatement (sans serveur de synthèse vocale, sans GPU). Les acteurs sont classés par nom.

Chaque échantillon ne prend le GPU que pour lui. Le GPU reste chargé avec le serveur de synthèse vocale après un échantillon, de sorte que les échantillons suivants arrivent aussitôt, jusqu'à ce qu'une requête du modèle de langage (ou d'un autre serveur) ait besoin du GPU.

![Un acteur avec une voix pour une humeur](../../images/plugin-audiobook-actor.png)
<a id="voices-and-clips"></a>

### Voix et extraits

**Voix et extraits** (à côté des comédiens) est une seule fenêtre pour vos comédiens et les extraits dont leurs voix sont clonées. Elle comporte trois onglets, côte à côte au départ : **Comédiens**, **Extraits** et **Plan**. Faites glisser un onglet pour le placer à côté, sous ou avec un autre ; la fenêtre se rouvre telle que vous l'avez laissée.

- **Comédiens** : chacun avec sa voix, le nombre d'autres voix (humeurs, langues) qu'il possède et la pire qualité de ses extraits ; ajoutez, modifiez ou supprimez-en un. Le viseur d'un comédien dont la voix est un extrait sélectionne cet extrait dans **Extraits**, en ouvrant les dossiers qui le contiennent.
- **Extraits** : vos extraits rangés dans des **dossiers** (par exemple un par personnage), avec en dessous les **versions** faites à partir d'un extrait, chacune avec sa durée, sa **qualité** et ses usages (comédiens, avec l'humeur ou la langue, et narrateurs de vos backends). **Ajouter un extrait** en téléverse un.
  Les dossiers sont fermés au départ ; ce que vous ouvrez reste ouvert tant que la fenêtre est ouverte, y compris après la modification d'un extrait.
  - Cochez des extraits (les dossiers n'ont pas de case) pour travailler sur plusieurs à la fois. **Fusionner** crée un nouvel extrait à partir des extraits cochés placés les uns après les autres, dans l'ordre de la liste, sans pause entre eux : une référence plus longue à partir de courtes prises d'une voix. Il porte un nom construit à partir des leurs, se place dans leur dossier quand ils en partagent un et reprend leurs textes quand chacun en a un ; les extraits cochés restent. Les extraits wav d'un même format sont assemblés tels quels ; les extraits mp3, ou les wav de formats différents, nécessitent ffmpeg. **Supprimer les éléments cochés** supprime les extraits cochés après confirmation ; un extrait encore utilisé reste en place, et le message le nomme.
- **Plan** : l'extrait sélectionné.
  - **Nom** et **Dossier** : renommez l'extrait (le fichier garde son nom) et rangez-le dans un dossier, un nouveau en tapant son nom. Une version reste dans le dossier de l'extrait dont elle est issue, et indique de quoi et comment elle a été faite.
  - Sa **forme d'onde** : cliquez pour y placer la tête de lecture et **Lire**, ou faites glisser dessus pour sélectionner une plage (les champs **Du** et **Au** suivent, au centième de seconde, et la sélection les suit à son tour). La loupe zoome sur la sélection pour régler précisément un bord, l'autre loupe réaffiche l'extrait entier. **Écouter la sélection** lit la plage, **Écouter autour de la coupe** lit la seconde et demie de chaque côté de la plage, sans elle : ce que donnerait l'extrait une fois la plage coupée.
  - **Télécharger** l'extrait (nommé d'après l'extrait et sa version), lisez ce qui ne va pas, **Remplacer...** le, ou **Supprimer** le (seulement quand rien ne l'utilise ; ses versions remontent à l'extrait dont il est issu).
  - **Nettoyer avec ffmpeg** crée une version avec moins de souffle et de ronflement réguliers. Cela ne retire ni la musique, ni les effets, ni les autres voix.
  - **Nettoyer par IA** crée une version avec le [nettoyage](#cleanup-of-clips) choisi sur ComfyUI. Il s'exécute en arrière-plan : vous pouvez continuer à travailler, et un message indique quand la version est prête.
  - **Couper** crée une version avec seulement la plage sélectionnée de l'extrait (**Garder ce passage**) ou sans elle (**Couper ce passage**), pour un son qu'aucun nettoyage ne retire : un animal, une toux, une porte. Les raccords sont fondus pour ne pas claquer. Un extrait wav est coupé sans ffmpeg, un mp3 en a besoin.
  - **Utiliser cette version** place une version partout où l'extrait dont elle est issue est utilisé. Les parties sont refaites avec la nouvelle voix, et l'ancien extrait reste jusqu'à ce que vous le supprimiez.
  - **Essayer la voix** : tapez un texte et **Faire parler** : le backend utilisé le dit avec cet extrait exactement comme tapé (sans balisage, sans sons ajoutés), avec la **Graine** que vous indiquez (vide : 42, celle des conversions), et le lit. Le ⓘ liste les balises que lit le modèle du backend, dans sa propre syntaxe (`[cough]` pour Chatterbox Turbo, `<|sfx:cough|>` ou `<|emotion:sadness|>` pour Higgs) ; un clic en place une dans le texte. Cela prend le verrou GPU du backend et apparaît dans les tâches comme une conversion. Le nettoyage et la reconnaissance d'un extrait sont aussi des tâches.
  - **Texte de l'extrait** : les mots prononcés dans l'extrait. Tapez-les, ou appuyez sur **Reconnaître** pour que la [reconnaissance vocale](#speech-recognition) les écrive, corrigez-les puis **Enregistrer**. La boîte de dialogue du comédien affiche le même champ pour l'extrait de la voix du comédien. Une version et un remplacement reprennent le texte. Higgs ne le reçoit que lorsque le backend l'envoie (désactivé par défaut).
- **Remplacer...** place un autre extrait, un des vôtres ou un que vous téléversez, partout où l'extrait est utilisé.

Les sélecteurs de voix (le comédien, le narrateur d'un backend) affichent un extrait sous la forme *dossier / extrait › version*.

<a id="a-good-clip"></a>

#### Un bon extrait

Un modèle de voix copie l'**enregistrement**, pas seulement la voix : la pièce, un souffle, la musique sous une scène de film reviennent dans chaque ligne, souvent sous la forme d'un léger « whoosh » sous les mots qu'aucun filtre du résultat ne retire. Donc :

- Utilisez un enregistrement propre d'une seule personne avec de vraies pauses (un échantillon de comédien de doublage, une lecture faite chez soi dans une pièce calme), de 12 à 30 secondes. Un extrait tiré d'un film ou d'une série est le pire cas.
- Les notes de qualité sont mesurées à partir de l'extrait : **Propre** (les pauses sont au moins 45 dB sous la parole), **Correct** (35 à 45 dB, ou plus de 30 s, ce que Chatterbox coupe), **Médiocre** (son de fond, moins de 35 dB ; distordu ; plus court que 8 s). Un extrait qui n'est pas propre est signalé lorsque vous l'ajoutez.
- Un modèle de séparation garde ce qui ressemble à une voix : le hululement d'un hibou ou le chant d'un oiseau reste (dans le test avec plusieurs modèles). Retirez un tel son avec **Couper**.
- Nettoyez un extrait par IA ([Nettoyage des extraits](#cleanup-of-clips)) : dans le test, le nettoyage *Film or game clip* a fait passer un extrait avec souffle, ronflement et écho de *Médiocre* à *Propre* (les pauses sont passées de 38 à 89 dB sous la parole). Écoutez la version avant de l'utiliser : un modèle de séparation peut aussi retirer une respiration ou la fin d'un mot doux. Le nettoyage ffmpeg ne fait qu'abaisser un bruit régulier : sur un extrait de film, il a gagné environ 3 dB et l'extrait est resté *Médiocre*.
- Sans ComfyUI, nettoyez un extrait à la main : la réduction de bruit d'[Audacity](https://www.audacityteam.org/) avec un profil de bruit pris dans une pause de l'extrait, ou un suppresseur de voix comme [Ultimate Vocal Remover](https://github.com/Anjok07/ultimatevocalremovergui) pour un extrait avec de la musique.

<a id="converting-new-parts-by-itself"></a>

### Convertir automatiquement les nouvelles parties

*Convertir automatiquement les nouvelles parties en audio* est le réglage par défaut pour tous vos livres ; voir [Conversion automatique](#automatic-conversion).
<a id="the-cast-and-the-pronunciation-of-a-book"></a>

## La distribution et la prononciation d'un livre

Les deux sont conservées avec le livre (elles voyagent dans sa sauvegarde) et se modifient depuis la boîte de dialogue **Convertir en audio**.

La **Distribution** indique qui lit : un acteur pour le **narrateur**, un pour les **autres locuteurs** (tous ceux que le modèle nomme et que la distribution ne contient pas ; s'il est vide, c'est le narrateur qui lit) et un pour chaque **personnage**. Un personnage a un nom et d'autres noms que le texte peut employer pour le désigner (*Tom* pour *Tomáš Novák*), séparés par des virgules ; une réplique est attribuée au personnage lorsque son nom, l'un des autres noms, ou un mot de son nom qu'aucun autre personnage ne partage, correspond, sans tenir compte des majuscules ni des accents. **Ajouter les personnages du livre** remplit la liste à partir du personnage de point de vue et des personnages présents dans les parties.

![La distribution d'un livre](../../images/plugin-audiobook-cast.png)

Les **Locuteurs sans nom** (le garde, l'aubergiste, la fille à la fenêtre) peuvent chacun obtenir une voix bien à eux à partir d'un ou deux enregistrements. Donnez à la distribution des acteurs de base : **Autres hommes**, **Autres femmes** et, si vous le souhaitez, **Enfants** (s'il est vide : la voix des femmes, rendue plus aiguë). L'étiquetage indique alors aussi le genre et l'âge de chaque locuteur que la distribution ne nomme pas, et chacun d'eux parle avec une *variation* de l'extrait de base de son type : un peu plus aiguë ou plus grave, d'autres formants, plus rapide ou plus lente, plus sombre ou plus claire. Un adolescent reçoit la voix des hommes, une adolescente et un enfant celle des femmes, un locuteur âgé une voix plus grave et plus lente. La variation est déterminée par le nom du locuteur et par le livre : un même locuteur sonne donc de la même façon dans tous les chapitres et à chaque exécution. Si vous laissez les trois vides, chaque locuteur sans nom est lu par **Autres locuteurs**, comme auparavant.

Les locuteurs rencontrés jusqu'ici sont listés sous les voix de base, avec le genre et l'âge qui leur ont été attribués en premier (une partie ultérieure ne les modifie pas). Vous pouvez corriger le genre ou l'âge, écouter le locuteur, lui donner **une autre variation** (le dé), ou le retirer de la liste. Un locuteur modifié est refait à la prochaine conversion des parties.

Une variation nécessite **ffmpeg** avec le filtre *rubberband* sur le serveur (les paquets Debian et Ubuntu, que l'image Docker installe, sont normalement compilés avec ; `ffmpeg -filters | grep rubberband` montre si c'est le cas de la vôtre). Chaque variation est créée une seule fois, lorsqu'on en a besoin pour la première fois, et conservée sous forme de copie cachée de son extrait, si bien qu'elle voyage avec vos sauvegardes. Sans ffmpeg, la distribution le signale : les locuteurs sans nom partagent la voix de base de leur type, et les variations déjà créées continuent d'être utilisées. Une variation ne modifie qu'un extrait qui vous appartient ; un acteur dont la voix est une voix du serveur de synthèse vocale est utilisé tel quel.

La **Prononciation** détermine comment le texte est orthographié *pour la voix* ; le livre lui-même n'est jamais modifié. Le **dictionnaire** remplace des mots entiers (la casse compte) par ce qui doit être dit à leur place : une réécriture phonétique pour un nom ou un mot que vous avez inventé, ou une lecture en kana pour le japonais. Pour un livre en anglais, les règles lisent aussi à voix haute d'autres éléments : nombres, ordinaux, années, heures, sommes d'argent et abréviations en toutes lettres, un titre qui n'est qu'un nombre comme *Chapter four. The Arch* (le mot placé avant le nombre est de vous), les marques markdown telles que `*` sont supprimées, et un saut de scène (`***`, `---`) n'est pas lu mais devient une pause plus longue. Désactivez les règles pour un livre dans une autre langue ; le dictionnaire continue de s'appliquer. **Essayer un texte** montre comment un morceau de texte sera lu. Un passage dont le texte prononcé change est refait, les autres sont conservés.

![La prononciation d'un livre](../../images/plugin-audiobook-pronunciation.png)
<a id="converting-a-book"></a>

## Convertir un livre

*Menu Outils de l'éditeur d'histoire (le bouton en forme de rouages) → **Convertir en audio***.

![La boîte de dialogue avant le démarrage](../../images/plugin-audiobook-convert.png)

1. Choisissez le **moteur** et appuyez sur **Charger** : les parties contenant du texte de la branche active sont listées (la première porte le numéro 1), avec l'état de chacune :
   *Non générée*, *Étiquetée* (les étiquettes du modèle sont enregistrées, pas encore d'audio), *Générée* (avec un bouton de lecture et un téléchargement) ou
   *Générée (le texte a changé)* (l'audio a été fait à partir d'un texte plus ancien et sera refait) ; *(définitive)* est ajouté à une partie que le studio a marquée comme définitive.
2. Laissez **Étiqueter les parties avec un modèle de langage** désactivé pour la version simple : le narrateur lit chaque paragraphe. Activez-le pour que
   le modèle décide qui prononce chaque réplique, comment (calme, chuchoté, crié...) et à quel endroit une balise sonore convient, et la distribution fournit les
   voix. Le modèle du livre est sélectionné ; choisissez-en un autre si vous le souhaitez. Les parties sont d'abord étiquetées, puis lues. Une partie qui possède déjà des étiquettes pour son texte est lue
   avec celles-ci même quand la case est décochée (le modèle n'est pas sollicité) : relancer un livre étiqueté sans la case ne transforme donc pas ses dialogues en simple narration ; **Retirer les étiquettes** est le moyen de demander une narration simple ou de nouvelles étiquettes.
3. Cochez les parties (la case de l'en-tête les coche toutes) et **planifiez** ce qu'il faut en faire ; la colonne **Plan** l'indique et rien n'est encore exécuté :
   **Générer** (produit ce qui manque ; une partie à jour n'est pas refaite), **Régénérer** (supprime l'audio, retire les étiquettes, génère),
   **Supprimer l'audio** (les morceaux et l'audio assemblé de la partie ; les étiquettes restent), **Retirer les étiquettes** (le modèle sera de nouveau sollicité la prochaine fois que la partie sera produite),
   **Vider le plan**. Les étapes s'additionnent sur une partie (Supprimer l'audio et Retirer les étiquettes sans Générer ne font que nettoyer) ; une partie marquée définitive est exclue de tout plan.
4. **Démarrer** exécute le plan. Quand il retire de l'audio ou des étiquettes, il demande d'abord confirmation. Ce qui doit être généré est placé dans votre file d'attente, qui continue quand vous fermez la fenêtre
   et quand vous quittez la page ; une partie qui attend ou s'exécute dans la file est exclue d'un plan. L'état, les morceaux produits jusqu'ici et le message de la tâche s'affichent sur la ligne de la partie.
   Pendant que le modèle étiquette une partie, sa ligne indique *Labelling pieces 17-32 of 120* (le modèle est interrogé sur environ 16 morceaux à la fois) ; **cliquez sur l'état** d'une partie en cours d'étiquetage pour lire, pour chaque requête, le
   raisonnement du modèle et sa réponse, au fur et à mesure qu'ils arrivent. Quand l'étiquetage de la partie se termine (aussi s'il échoue ou est arrêté), tout est conservé avec la partie, chaque exécution après les précédentes ;
   relisez-le, ou supprimez-le, avec **Raisonnement** dans le studio. De nouvelles étiquettes et un nouvel audio n'y touchent pas, et il figure dans les sauvegardes et les exports du livre avec l'audio.

![La file d'attente : les morceaux produits jusqu'ici, et un téléchargement quand une partie est terminée](../../images/plugin-audiobook-queue.png)

Comment une partie est produite, pour savoir à quoi vous attendre :

- Le texte est **découpé par le programme**, jamais par le modèle, en morceaux de narration et en morceaux de discours direct (entre guillemets doubles droits ou
  courbes, ou entre crochets d'angle japonais ; un titre est de la narration). Le modèle ne fait qu'**étiqueter** les morceaux numérotés. Un texte
  avec des balises sonores n'est utilisé que s'il s'agit du morceau avec les balises ajoutées et rien d'autre de modifié, de sorte que le modèle ne peut jamais changer votre livre.
- **Qui prononce un morceau est la décision du modèle pour les répliques ; la narration revient au narrateur.** Une lettre, un mot, un message ou les pensées d'un personnage n'ont pas de guillemets, si bien que le
  programme les considère comme de la narration. Un tel morceau n'est lu par le personnage (la voix de la distribution) que s'il **commence en italique** (`*...*` ou `_..._`) et que le modèle nomme le
  personnage, d'après le contexte (une signature, « l'écriture était indubitablement la sienne »). La narration à la troisième personne, même racontée du point de vue d'un personnage (« Elle regarda
  Percy traverser la pièce »), est toujours celle du narrateur : le programme ignore un personnage que le modèle attribue à un morceau sans italique. Les italiques d'emphase, de sons ou de mots étrangers sont
  aussi de la narration. Les mots restent toujours les vôtres.
- **L'instruction donnée au modèle est un modèle de texte que vous pouvez modifier.** *Settings → Extension Settings → Audiobook Settings → Labelling prompt* est votre valeur par défaut ; un livre (onglet *Prompts* →
  *Extension Settings* → *Audiobook*) ou un dossier peut avoir la sienne. Vide signifie celle du dossier au-dessus, puis la vôtre, puis celle intégrée. Elle s'écrit comme les autres
  [prompts](../books/prompts.md) : les variables sont `{{characters}}`, `{{deliveries}}`, `{{tags}}` et `{{wordsPerTag}}`, et la bulle d'aide propose **Insérer le modèle par défaut**. Une
  instruction modifiée fait redemander les étiquettes des parties la prochaine fois qu'elles sont produites.
- **Le volume sonore des parties est égalisé** quand le programme ffmpeg est installé (le même que celui qui produit le `.m4b`) : l'audio assemblé de chaque partie est ramené à un même volume
  (EBU R128, linéaire, donc la dynamique est préservée ; **-18 LUFS** sauf si vous le changez dans *Settings → Extension Settings → Audiobook Settings*, où vous pouvez aussi le désactiver). Les morceaux
  sont conservés tels que le serveur les a produits, seule la partie assemblée est égalisée, de sorte qu'un livre audio ne change pas de niveau d'une partie à l'autre. **Les parties produites auparavant** ne sont pas modifiées tant que
  vous ne les convertissez pas de nouveau : cela les assemble de nouveau à partir des morceaux conservés et les égalise, et ne demande rien au serveur de synthèse vocale (pas de déchargement du modèle de langage non plus). Désactiver
  l'égalisation laisse telles quelles les parties qui ont été égalisées. Si ffmpeg échoue pour une partie, elle garde son audio tel qu'il était et le résultat l'indique.
- Toutes les parties d'un même clic sont produites en **un seul lot par modèle vocal** : les requêtes qui précèdent le lot s'exécutent une fois, puis tous les morceaux
  sont lus, puis les requêtes qui suivent le lot s'exécutent une fois. C'est ce qui évite à la carte graphique de changer de modèle pour chaque partie.
- Chaque morceau est **conservé selon son contenu** (texte, voix, modèle, langue, réglages, graine). Une partie déjà à jour ne coûte
  rien, un paragraphe modifié est le seul morceau refait, et une partie qui a échoué conserve les morceaux déjà produits quand vous appuyez sur
  **Réessayer**.
- Les morceaux sont assemblés avec des pauses qui dépendent de leur position (après un titre, entre des paragraphes, avant *dit-il*) en un seul mp3 par
  partie, conservé avec la partie.
- Pendant qu'une de vos générations s'exécute, la synthèse vocale attend, de sorte que le modèle de langage n'est pas déchargé en cours de route.
- Une partie que vous avez marquée **définitive** dans le studio est laissée de côté, et la boîte de dialogue indique combien l'ont été.
- **Tout le livre audio** assemble toutes les parties dont l'audio est à jour en un seul mp3 avec un repère de chapitre pour chaque partie et affiche un lien de téléchargement sous la liste (les parties exclues sont nommées). Le même fichier est le format d'export *un seul mp3 avec repères de chapitre*.
- **Tout arrêter** annule les parties en attente et arrête sur-le-champ celle en cours : la requête au modèle de langage (l'étiquetage) ou au serveur de synthèse vocale (le morceau en cours de lecture) est abandonnée, sans attendre. Un lot arrêté avant d'avoir commencé n'envoie pas les requêtes qui le précèdent, si bien que le modèle de langage reste chargé. Une partie dont tous les morceaux ont été produits avant l'arrêt reçoit tout de même son audio (il n'est qu'assemblé) ; les autres gardent les morceaux qu'elles ont, et l'exécution suivante ne produit que ceux qui manquent. **Télécharger** donne le mp3 d'une partie terminée.
<a id="the-audiobook-studio"></a>

## Le Studio du livre audio

*Menu Outils → **Studio du livre audio*** (la voix de la pièce sélectionnée, avec un aperçu, se trouve à côté de son intervenant) est l'endroit où se fabrique le livre audio final, une partie à la fois : vous voyez le script, vous le modifiez, vous écoutez un
morceau et vous fabriquez la partie.

![Le studio avec une réplique sélectionnée](../../images/plugin-audiobook-studio.png)

- Pendant que la partie est annotée ou fabriquée, une barre montre qu'un travail est en cours et les boutons qui lanceraient un travail supplémentaire attendent.
- **Annoter** produit le script de la partie (avec le modèle de langage si vous le demandez, sinon avec le narrateur) et montre les morceaux dans un
  tableau : intervenant, diction, intensité, texte prononcé et une marque pour un morceau que vous avez modifié. Pendant l'exécution, un bouton **Arrêter** apparaît à côté et met fin à la requête envoyée au modèle de langage.
- **Raisonnement** montre ce que le modèle de langage a répondu chaque fois qu'il a étiqueté la partie (la date de l'exécution et les morceaux de chaque requête, son raisonnement et sa réponse), pour que vous puissiez voir pourquoi une réplique a été attribuée à un intervenant ou a reçu une diction. **Supprimer le raisonnement** l'efface ; les étiquettes et l'audio restent.
- Sélectionnez un morceau pour modifier son **intervenant**, le **texte prononcé**, la **diction**, l'**intensité** (l'exagération de la voix, pour les modèles
  qui en ont une ; avec Higgs, la diction et l'intensité sont les marques comme `<|emotion:sadness|>` au début du texte prononcé, avec DramaBox la direction placée avant la parole entre guillemets, qui les suivent lorsque vous les changez), la **langue**, la **graine**, la **pause après** lui. **Appliquer** conserve la modification et **verrouille** le morceau : une nouvelle annotation laisse tel quel un morceau verrouillé.
  **Déverrouiller** le rend à l'annotation. *La requête que reçoit le serveur de synthèse vocale* montre la requête exacte.
- **Écouter** produit l'audio d'un morceau (de ce morceau seulement, le serveur de synthèse vocale est démarré pour lui) ; **Une autre prise** le refait avec une nouvelle
  graine, et les **prises** sont conservées pour que vous puissiez choisir celle que vous préférez (*Utiliser cette prise et l'écouter*). Une bonne voix est souvent une question de
  graine.
- **Fabriquer la partie à partir de ce script** assemble les morceaux tels quels, sans nouvelle annotation.
- Le **statut** de la partie est *brouillon*, *relue* ou *définitive*. Une partie définitive n'est plus annotée ni convertie à nouveau, et l'export peut être
  limité aux parties définitives.

<a id="exporting"></a>

## Exporter

Le livre audio est un format de l'*Exporter l'histoire* du livre : **Livre audio (un mp3 par chapitre, dans un zip)**, **Livre audio (un seul mp3 avec des marques de chapitre)** et, lorsque ffmpeg est installé, **Livre audio (un seul m4b avec des chapitres)**. Ils sont composés de l'audio des parties qui
sont à jour : une partie sans audio, ou dont l'audio est plus ancien que son texte ou que son script dans le studio, est laissée de côté et la fenêtre
vous dit lesquelles. Les fichiers mp3 portent des balises ID3 (le titre du livre, le chapitre, le numéro de piste), et le fichier unique contient
des marques de chapitre que des lecteurs comme VLC et la plupart des applications de livres audio affichent ; le zip contient une liste de lecture. La case à cocher **Livre audio : seulement les parties marquées définitives**
limite l'export aux parties que vous avez terminées dans le studio.

Le **m4b** est le format que veulent Apple Books et la plupart des applications de livres audio pour téléphone : de l'audio AAC (64 kbit/s, suffisant pour la parole) dans un conteneur MP4 avec les chapitres, le titre, l'auteur et le genre. C'est ffmpeg qui le fabrique, le format n'est donc
proposé que sur un serveur où ffmpeg est installé. L'audio stocké en mp3 est encodé une seconde fois pour cela ; l'audio stocké en wav n'est encodé qu'une fois.

<a id="how-the-audio-is-stored"></a>

### Comment l'audio est stocké

Un administrateur le choisit pour toute l'installation dans *Settings → Extension Settings → Audiobook Settings* (la dernière section, visible uniquement par les administrateurs) :

- **mp3** (par défaut) : léger, assemblé sans décodeur, sans besoin de ffmpeg. Le m4b est une seconde étape avec perte.
- **wav** : sans perte, environ dix fois plus volumineux (une heure de parole représente environ 170 Mo), ffmpeg est nécessaire. Les morceaux sont demandés au serveur de synthèse vocale en wav et assemblés en wav ; le navigateur le lit tel quel ;
  les exports mp3 et zip sont encodés par ffmpeg (96 kbit/s) et le m4b est encodé une seule fois.

Le choix s'applique à ce qui est fabriqué à partir de ce moment. Les parties faites avant gardent leur audio et sont comprises telles quelles ; une partie des deux types (un morceau verrouillé du studio datant d'avant) est assemblée en wav, et un export de
parties des deux types fonctionne, mais nécessite ffmpeg.

Un export du livre entier est fabriqué à partir des fichiers enregistrés des parties dans des fichiers temporaires du serveur et téléchargé depuis là ; sa
longueur n'est donc pas limitée par la mémoire de l'application, mais le dossier temporaire a besoin d'environ deux fois la place de l'audio du livre (avec le wav,
environ 350 Mo par heure) pendant la fabrication.

![La boîte de dialogue d'export avec les formats de livre audio](../../images/plugin-audiobook-export.png)

<a id="automatic-conversion"></a>

## Conversion automatique

Un livre peut fabriquer de lui-même l'audio d'une nouvelle partie, dès que la partie est définitive : après l'annotation automatique, la réécriture et les
traductions si le livre en a, comme dernière étape de [ce qui suit la partie](../books/story-editor.md#what-follows-a-generated-part)
(dans le panneau des exécutions jusqu'à ce que l'audio soit fabriqué ; son bouton **Arrêter** retire la partie de la file d'attente). Elle est **désactivée** par défaut. Choisissez-la dans l'onglet *Prompts* du livre sous les réglages
des extensions, pour un dossier de livres, ou pour tous vos livres dans les réglages du livre audio ; le réglage le plus proche l'emporte :

- **Non**,
- **Oui : le narrateur lit la partie**,
- **Yes: labelled by the model of the book, the cast gives the voices** ; un livre sans modèle reçoit la narration simple, et vous en êtes averti.

![Le réglage dans un livre](../../images/plugin-audiobook-auto.png)

La partie entre dans votre file d'attente, avec la distribution et la prononciation du livre. Une notification vous dit qu'elle est en file d'attente et une autre que son
audio est prêt ou a échoué ; elles ne s'affichent que dans la page qui a lancé la génération, la tâche se trouve de toute façon dans la fenêtre *Convertir en audio*.

<a id="listening"></a>

## Écouter

Un livre publié (ou le lecteur) qui a des parties avec audio reçoit une barre de lecture : lecture, pause, arrêt, la vitesse, la partie écoutée repérée dans le texte. Elle démarre à partir de la sélection ou
de la première partie visible, lit les parties dans l'ordre et charge la suivante pendant que la courante est lue, et les commandes multimédias de l'appareil connaissent le livre. L'audio fabriqué à partir d'un ancien texte d'une partie n'est
pas proposé. L'audio est servi au propriétaire du livre et, tant que le livre est publié, à toute personne qui peut l'ouvrir ; un livre retiré de la publication cesse aussitôt d'être servi (à la prochaine partie que charge le lecteur).

![Le lecteur dans le lecteur](../../images/plugin-audiobook-player.png)

<a id="a-part-without-audio"></a>

### Une partie sans audio

Le lecteur s'arrête devant une partie qui n'a pas d'audio, pour qu'une partie de l'histoire ne soit pas sautée, et le dit. Lorsque l'extension [Read Aloud](tts-reader.md) est installée, la barre affiche aussi un bouton en forme de haut-parleur, **Read this part (and the next ones without audio) with the voice of the browser**. Rien n'est lu avec une voix de machine à moins que vous n'appuyiez dessus. Il lit alors cette partie et les suivantes qui n'ont pas d'audio avec la voix de votre appareil, et quand il arrive à une partie qui a de l'audio, le lecteur reprend la main. Les parties suivantes sans audio dans la même écoute sont lues de la même façon sans redemander ; **Arrêter** le fait taire, et relancer le lecteur redemande. La voix, la vitesse et la hauteur sont celles de Read Aloud.
<a id="commands"></a>

## Commandes

Les mêmes opérations sont disponibles sous forme de [commandes](../commands/index.md) (la ligne de commande de l'éditeur d'histoire, la macro `command` d'un modèle, un agent). Les parties sont numérotées comme le fait la boîte de dialogue Convertir, ou désignées par leur identifiant.

| Commande | Ce qu'elle fait |
|---|---|
| `/audiobook-status [from [to]]` | Le serveur vocal utilisé, la manière dont le livre se convertit de lui-même, le nombre de parties qui ont de l'audio (aucune, prêt, plus ancien que le texte, plus ancien que le script), l'état de chaque partie listée dans le studio, et la file d'attente. Lente seulement quand le livre est long. |
| `/audiobook-convert [from [to [labelling [what [wait]]]]]` | Place les parties dans la file d'attente (tout le livre sans argument, une seule partie quand seul `from` est indiqué). `labelling` `true` utilise le modèle du livre ; `what` vaut `audio` ou `script` (seulement le script pour le studio, rien n'est prononcé). Avec `wait` `true`, la commande reste active jusqu'à la fin des tâches, indique leur avancement et précise comment chacune s'est terminée ; l'interrompre annule les tâches qui n'ont pas démarré. |
| `/audiobook-stop` | Annule les parties en attente ; celle qui est en cours s'arrête après son extrait. |
| `/audiobook-set-part-status part status` | `draft`, `reviewed` ou `final` dans le studio ; la partie doit avoir un script. |
| `/audiobook-cast` | Le narrateur, le repli et les personnages de la distribution avec leurs acteurs, les acteurs de base des locuteurs sans nom et les locuteurs sans nom rencontrés jusqu'ici (genre, âge, variation). |

![Le résultat d'une commande](../../images/plugin-audiobook-command.png)

L'audio est produit pour **votre** livre, pas pour la copie de travail cachée d'un [agent](../agents.md) : un agent peut lire la distribution, mais les autres commandes lui opposent un refus lui indiquant que c'est à vous de les lancer. Lancez-les depuis la ligne de commande, ou confiez à un agent la tâche de préparer le livre (annoter, relire) et effectuez vous-même la conversion.

## Notifications

Quand un lot de conversions est terminé, le navigateur peut vous prévenir ([notifications](../account.md#notifications), pour que vous puissiez quitter l'onglet pendant que le serveur vocal travaille). Dans la liste des notifications de la page *Paramètres*, vous trouverez deux lignes : **Convertir en audio** (les lots que vous lancez depuis la boîte de dialogue ou avec la commande) et **Convert to audio (automatic)** (une nouvelle partie qui a été convertie en audio automatiquement). Un lot que vous avez interrompu n'envoie pas de notification ; un lot dont une partie a échoué indique qu'il a échoué.

![La liste des notifications](../../images/plugin-audiobook-notifications.png)

<a id="what-it-does-not-do-yet"></a>

## Ce qu'il ne fait pas (encore)

- Mp3 et wav uniquement (pas d'opus) ; le volume sonore des extraits est celui que donnent les voix.
- Pas d'effets sonores ni d'ambiance.
- Trois moteurs vocaux : Chatterbox, ainsi que Higgs Audio v3 et DramaBox dans ComfyUI.
- L'écoute d'une voix en dehors d'un segment.
- La distribution ne fait pas partie de la sauvegarde d'un livre pour vos *acteurs* : un livre restauré conserve sa distribution, mais elle désigne des acteurs qui doivent exister dans votre compte.
