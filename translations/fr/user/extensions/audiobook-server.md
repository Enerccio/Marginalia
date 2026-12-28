---
label: Configurer le serveur de synthèse vocale
order: 28
---

# Configurer le serveur de synthèse vocale pour l'Audiobook

L'extension [Audiobook](audiobook.md) a besoin d'un **Chatterbox-TTS-Server** ([devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server),
FastAPI, licence MIT) qu'elle puisse joindre en HTTP. Cette page traite du côté serveur. Ce qui y figure a été essayé sur une seule machine (une AMD Radeon AI PRO R9700
de 32 Go, LiteLLM devant le tout, `llama-server` en mode routeur) ; votre matériel et votre proxy peuvent demander d'autres valeurs.

<a id="which-setup-is-yours"></a>

## Quelle configuration est la vôtre ?

| Votre situation | Que faire |
|---|---|
| Le serveur de synthèse vocale tourne sur **une autre machine**, sur le processeur, ou sur une carte qui a de la place **à côté du modèle de langage** | Lancez le serveur, indiquez son adresse dans un backend, **ne choisissez aucun verrou GPU**. Rien d'autre n'est nécessaire. |
| Le serveur de synthèse vocale et le modèle de langage **se partagent une seule carte** et ne tiennent pas ensemble | Il vous faut un [verrou GPU](../administration/gpus.md) : ses étapes d'**acquisition** libèrent la carte et démarrent le serveur de synthèse vocale, ses étapes de **libération** l'arrêtent. Le reste de cette page. |
| Le modèle de langage est un modèle dans le cloud | Rien à libérer : lancez le serveur de synthèse vocale où vous voulez et ne choisissez aucun verrou GPU. |

Donc : **oui, les requêtes préalables et postérieures ne sont nécessaires que lorsque les deux modèles se relaient sur un seul GPU.** Ce sont elles qui organisent ce relais : le plugin les envoie
une fois autour d'un *lot* (tout ce que vous avez lancé d'un seul clic), et non autour de chaque partie.

<a id="1-the-speech-server"></a>

## 1. Le serveur de synthèse vocale

Lancez Chatterbox-TTS-Server dans un conteneur (ou depuis les sources) pour que `GET /api/model-info` réponde. Les points qui comptent :

- **Le modèle.** Turbo (`chatterbox-turbo`) est le choix par défaut de l'extension et celui qui sonne le mieux lors des essais ; le modèle multilingue n'est nécessaire que pour un texte dans une autre langue que celle du livre. Le modèle se règle dans le `config.yaml` du serveur
  (ou avec `POST /save_settings` et `POST /restart_server`). Le *Modèle de synthèse vocale* du backend doit correspondre au modèle que le serveur a chargé après les étapes d'acquisition de son verrou GPU.
- **Le japonais exige `pykakasi` dans l'image.** Sans lui, le serveur écrit dans ses journaux *pykakasi not available - Japanese text processing skipped* et lit mal les kanji. Ajoutez `RUN python3 -m pip install --no-cache-dir pykakasi` à son Dockerfile (avant `COPY . .`). Le même abandon silencieux existe pour les paquets de l'hébreu, du russe et du chinois.
- **Les voix** sont des fichiers dans le dossier `reference_audio/` du serveur (montez-le comme volume, pour qu'elles survivent). L'extension envoie elle-même les extraits de vos acteurs (`POST /upload_reference`) avant un lot, sous un nom construit à partir de l'empreinte de l'extrait. Le serveur n'a pas d'appel de suppression : les extraits s'y accumulent.
- Le serveur n'a **aucune authentification**. Ne publiez pas son port ; placez un proxy devant lui s'il n'est pas sur un réseau privé.
- `restart: "no"` pour un conteneur que quelque chose d'autre démarre à la demande. `restart: unless-stopped` le démarre au boot et occupe la carte pour rien.

Dans le backend (*Settings → Extension Settings → Audiobook Settings*), indiquez son adresse, cochez *Le serveur est sur cette machine ou sur mon réseau* si c'est le cas, puis appuyez sur **Tester la connexion** : *the server answers, the model is loaded* est ce que vous voulez voir.
L'extension s'adresse à `/tts` (l'ensemble complet des paramètres : voix, langue, exagération, poids CFG, température, vitesse, graine) et à `GET /api/model-info`, `/get_predefined_voices`, `/get_reference_files`, `/upload_reference`. Si un proxy se trouve entre vous et le serveur, il doit laisser passer tout cela.

<a id="higgs-audio-v3-in-comfyui"></a>

## Higgs Audio v3 dans ComfyUI

Un backend dont le modèle de synthèse vocale est **Higgs Audio v3 in ComfyUI** s'adresse à un [ComfyUI](https://github.com/comfyanonymous/ComfyUI) muni des nœuds de la
[TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite), et non à Chatterbox-TTS-Server. Son adresse est celle de ComfyUI (par exemple
`http://gpu-server:8188`). Cette configuration a été mise en place sur la même AMD R9700, dans l'image `yanwk/comfyui-boot:rocm`.

1. **Installez la suite** dans le dossier `custom_nodes` de ComfyUI (`git clone https://github.com/diodiogod/TTS-Audio-Suite`). Ses paquets Python vont dans le
   conteneur. Pour les conserver quand le conteneur est recréé, donnez à pip un dossier situé sur un volume : ajoutez `PIP_USER=true` à l'environnement du conteneur et montez
   `./storage/local:/root/.local`.
2. **Ne laissez jamais pip remplacer le torch de l'image** (une version CUDA remplacerait celle de ROCm). Écrivez les versions installées dans un fichier et installez avec ce fichier comme
   contrainte :
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   N'exécutez pas le `install.py` de la suite en entier : il risque de réinstaller torch. `librosa` ne figure pas dans son `requirements.txt` et la suite ne se charge pas sans lui.
3. **Le modèle** : `hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b` (environ 8 Go), ou laissez la
   suite le télécharger la première fois. Il occupe environ 8 Go de la carte graphique.
4. **Tester la connexion** dans le backend répond *the server answers* avec le modèle du nœud lorsque ComfyUI et le nœud sont bien là.

Ce que fait l'extension avec lui : elle envoie les extraits de la distribution dans le dossier d'entrée de ComfyUI (`POST /upload/image`, sous un nom construit à partir de l'extrait), dresse la liste
des voix de la suite et des extraits avec `GET /object_info`, envoie un workflow qui lui est propre à `/prompt` pour chaque morceau, attend sur `/history` et récupère l'audio
depuis `/view` (le workflow transmet aussi les informations de génération du nœud TTS au nœud `PreviewAny` du cœur : la suite répond à une erreur par une seconde de silence et une exécution réussie, et seules ces informations indiquent que le morceau a échoué ; il échoue alors avec la raison au lieu d'être conservé) : avec ffmpeg côté Marginalia, en flac, qu'elle coupe après le dernier mot, termine par un fondu et enregistre en mp3 ou en wav ; sans ffmpeg, en mp3 de ComfyUI, non coupé (l'enregistrement en wav ne fonctionne alors pas). **Après chaque morceau, elle appelle `POST /free` avec
`{"free_memory": true}`** : sur la R9700, le troisième morceau d'affilée sur le modèle chargé a fait planter la carte graphique (`HSA_STATUS_ERROR_EXCEPTION`, ComfyUI se ferme) ;
vider la mémoire entre les morceaux garde le modèle chargé et évite ce plantage, pour environ 3 secondes par morceau. ComfyUI est démarré et arrêté autour d'un lot avec le
même genre de requêtes que le serveur de synthèse vocale ([les étapes](#the-steps)).

**Utilisez fp32 sur une carte AMD.** Avec la précision `auto` (bf16 sur la R9700 avec ROCm 7.2), de nombreux morceaux sont sortis en charabia, en bruitages (une phrase sur
des coups frappés est devenue onze coups) ou avec une mauvaise voix, et changer la graine n'a fait que déplacer la chance. Les mêmes morceaux en fp32 étaient parfaits mot pour mot. La
**Précision** du backend est fp32 par défaut ; elle demande environ 16 Go de la carte. La reconnaissance vocale Granite de la suite a le même problème en bf16 (du charabia à partir de
la deuxième reconnaissance), c'est pourquoi l'extension la fait aussi tourner en float32.

**Le nettoyage des extraits** ([Nettoyage des extraits](audiobook.md#cleanup-of-clips)) utilise deux autres nœuds de la même suite, `VocalRemovalNode` (modèles de séparation)
et `VoiceFixerNode`, avec `LoadAudio` et `SaveAudio` de ComfyUI ; aucun autre pack de nœuds n'est nécessaire. La suite télécharge un modèle la première fois qu'il est
utilisé (les modèles MelBand Roformer pèsent environ 900 Mo chacun). Sur la R9700, les modèles MelBand (voix, réduction du bruit) et le correcteur de voix ont fonctionné, environ 25 secondes
pour un extrait de 16 secondes. Les modèles UVR, eux, n'ont d'abord pas fonctionné :

- `UVR-DeEcho-DeReverb` (utilisé par *Remove echo* et *Film or game clip*) a échoué avec `module 'samplerate' has no attribute 'resample'`. Le conteneur
  avait `samplerate` 0.1.0, une surcouche qui a besoin de la bibliothèque système `libsamplerate`, absente de l'image. Le paquet actuel apporte la sienne ; installez-le
  avec la contrainte sur torch, puis redémarrez ComfyUI :
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  Ensuite, la suppression de la réverbération a pris environ 5 secondes pour un extrait de 16 secondes.
- `UVR-DeNoise` n'a pas pu être téléchargé (l'adresse de la suite répondait 404) ; placez le fichier dans `models/TTS/UVR/` à la main pour l'utiliser. Le modèle de réduction du bruit MelBand
  n'a pas besoin d'une telle étape et c'est celui des nettoyages par défaut.

Le moteur **Fish Audio S2 Pro** de la suite n'a pas fonctionné sur cette carte : son audio sortait sous forme de nombres invalides (NaN). Les poids de Higgs Audio v3 sont sous une
licence de recherche, non commerciale.
<a id="dramabox-in-comfyui"></a>

## DramaBox dans ComfyUI

Un backend avec le modèle vocal **DramaBox dans ComfyUI** utilise le même ComfyUI et la même [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite) que Higgs
(étapes 1 et 2 ci-dessus). Ce qui change :

- **Le modèle** est téléchargé par la suite lors de sa première utilisation (environ 16 Go) et occupe environ 24 Go de la carte graphique : il ne tient donc pas à côté de
  Higgs sur une carte de 32 Go. Il faut une carte avec CUDA ou ROCm.
- **Tester la connexion** indique *le serveur répond* avec le modèle quand ComfyUI dispose du nœud `DramaBoxEngineNode`.
- L'extension envoie son propre prompt avec les réglages par défaut du nœud (`duration_multiplier` 1.1, `memory_mode` fast, `precision` auto) et libère la mémoire
  après chaque génération, comme pour Higgs.
- **Higgs et DramaBox sur un seul ComfyUI** : quand le moteur change, l'extension demande à ComfyUI de décharger d'abord les modèles. Donnez à chaque backend un
  [verrou GPU](../administration/gpus.md) qui lui est propre, dont la libération arrête ComfyUI, comme décrit [ci-dessous](#one-gpu-for-the-model-and-the-speech) : ComfyUI peut conserver
  un modèle déchargé dans la mémoire du serveur.
- Le modèle est sous la **LTX-2 Community License**, voir [DramaBox](audiobook.md#dramabox-acted-emotions).

<a id="one-gpu-for-the-model-and-the-speech"></a>

## Un seul GPU pour le modèle et la voix

Une carte qui contient le modèle de langage n'a plus de place pour le modèle vocal. L'administrateur met en place l'échange une fois, sous
[Admin → GPUs](../administration/gpus.md), avec un GPU et un verrou pour chaque élément qui peut y être chargé, puis choisit le verrou dans l'IA du
modèle de langage et dans le backend vocal. Le schéma est le même pour n'importe quel proxy :

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

Un lot (ou un échantillon) du backend vocal exécute les étapes d'acquisition du verrou vocal quand le GPU contient le modèle de langage, puis tous les
morceaux ; ensuite, le GPU reste occupé par le serveur vocal. La requête suivante au modèle de langage attend la fin du lot, exécute l'étape de libération
du verrou vocal (arrêt du serveur) et poursuit. Plusieurs lots et échantillons à la suite ne paient l'échange qu'une seule fois.

**L'ordre n'est pas négociable.** Lors du test, démarrer le conteneur vocal alors que le modèle de langage occupait la carte a rempli la mémoire de l'hôte
(30 Go de RAM, puis le swap, puis l'OOM killer a fermé d'autres services) : le déchargement **doit venir en premier**. La première étape d'acquisition qui échoue met fin à la
liste, de sorte que rien ne démarre sur une carte pleine ; et quand une étape de libération échoue, le verrou suivant n'est pas chargé du tout (le GPU est peut-être encore plein) et la
tâche échoue avec l'erreur. Les étapes de libération s'exécutent toutes, quoi qu'il arrive à l'une d'entre elles.

**Higgs, DramaBox, la reconnaissance vocale et le nettoyage des extraits sur un seul ComfyUI** reçoivent chacun un verrou qui leur est propre, tous avec les mêmes étapes (décharger le
modèle de langage, démarrer ComfyUI ; libération : arrêter ComfyUI). ComfyUI conserve un modèle qu'il a déchargé dans la mémoire du serveur (Higgs en fp32 occupe environ 16 Go), et charger
la reconnaissance vocale à côté a épuisé la mémoire du serveur lors du test ; avec un verrou pour chacun, chaque changement redémarre ComfyUI, si bien qu'un seul d'entre eux est chargé à la fois.

Pourquoi *arrêter* le conteneur plutôt que décharger le modèle dans le serveur : un déchargement dans le serveur a laissé environ 1 Go de la carte occupé après
de nombreux échanges de modèles ; arrêter le conteneur libère tout.

<a id="the-steps"></a>

### Les étapes

Chaque étape comprend une méthode, une adresse, des en-têtes, un corps, un délai maximal et une attente ensuite (en secondes) ; les en-têtes sont stockés chiffrés, de sorte que la clé du
proxy peut y être écrite (`Authorization: Bearer ...`). Avec un LiteLLM placé devant tout le reste, les étapes du verrou vocal sont les suivantes (*Before 1*
à *3* sont ses étapes d'acquisition, *After 1* son étape de libération) :

| | Méthode et adresse | En-têtes | Corps | Effet |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`, `Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | Décharge le modèle de langage ; la réponse vient du hook lui-même, 1 à 2 s. |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | Démarre le conteneur vocal et répond quand le serveur est prêt (environ 13 s). |
| Before 3 (seulement si le serveur démarre sans modèle) | `POST http://litellm:4000/gpu/tts/load` | | | Charge le modèle (8 à 14 s, 50 s la première fois, lors du téléchargement). |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | Arrête le conteneur (moins d'une seconde). |

Pour un backend **Higgs**, *Before 2* est `POST http://litellm:4000/gpu/comfy/start` (il répond quand ComfyUI est prêt, environ 15 s ; le modèle est chargé avec le premier
morceau), il n'y a pas de *Before 3*, et *After 1* est `POST http://litellm:4000/gpu/comfy/stop`. Les deux pass-through figurent dans le README de `tools/gpu-control`.

Le modèle de langage revient de lui-même : la requête ordinaire suivante fait charger le modèle par le routeur (environ une minute pour un gros modèle ; avec le
[hook de cache de prompt](../prompt-cache.md), le cache de votre session est restauré), si bien qu'aucune requête après le lot n'est nécessaire pour cela.

Sans LiteLLM, les mêmes requêtes vont vers ce qui démarre et arrête vos conteneurs ; la seule règle est l'ordre indiqué ci-dessus.

<a id="what-answers-those-addresses"></a>

### Ce qui répond à ces adresses

- **`X-Llama-Unload`** reçoit sa réponse du hook `gpu_unload.py` de LiteLLM, décrit avec son code dans
  [Libérer le GPU pour un autre modèle](../prompt-cache.md#freeing-the-gpu-for-another-model) (il fonctionne sans le hook de cache). Avec une route `openai/*`, le nom du modèle dans le corps doit commencer par `openai/` : tout autre nom reçoit la réponse 400 *après* le déchargement des modèles.
- **`/gpu/tts/start`, `/stop`, `/load`** sont des **pass-through endpoints** de LiteLLM vers le petit contrôleur `tools/gpu-control` du dépôt, qui démarre et arrête des conteneurs par leur nom. Son
  README contient le fichier compose avec le **Docker socket proxy** (pour que le contrôleur puisse démarrer et arrêter des conteneurs sans rien faire d'autre ; le socket lui-même équivaut à root sur l'hôte) et les réglages faciles à se tromper : `POST=1`, `ALLOW_START=1`, `ALLOW_STOP=1`, **`CONTAINERS=0`**. Dans LiteLLM :

  ```yaml
  general_settings:
    pass_through_endpoints:
      - path: "/gpu/tts/start"
        target: "http://gpu-control:8000/chatterbox/start"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/stop"
        target: "http://gpu-control:8000/chatterbox/stop"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/load"
        target: "http://chatterbox:8004/restart_server"
  ```

  (le conteneur s'appelle `chatterbox` et `GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info` indique au contrôleur ce qu'il doit attendre ; le jeton du contrôleur reste dans son `.env` et dans l'environnement de LiteLLM, Marginalia n'a jamais que la clé de LiteLLM).
- **Tous les conteneurs et LiteLLM partagent un réseau Docker** (`docker network create ai`, une seule fois). Placez `networks: [default, ai]` et le réseau externe `ai` dans chaque fichier compose : un `docker network connect` fait à la main est perdu quand un conteneur est recréé.

<a id="checking-it"></a>

## Vérification

1. `curl http://<speech server>/api/model-info` répond (`loaded` true après un démarrage).
2. *Tester la connexion* dans le backend indique que le modèle est chargé. Si le verrou GPU est la seule chose qui démarre le serveur, testez avec le verrou choisi : *le serveur répond, aucun modèle n'est chargé* est la réponse d'un serveur arrêté puis redémarré qui doit encore charger son modèle.
3. Convertissez une courte partie avec **Convertir en audio**. La fenêtre montre les morceaux en cours de production ; ensuite, le conteneur vocal doit être arrêté et `nvidia-smi` / `nvtop` / `rocm-smi` montrent que la carte est de nouveau libre.
4. Si le premier appel après un chargement du modèle est long, c'est le moteur qui chauffe (une seule fois, 28 s lors du premier essai, jamais revu depuis).
<a id="troubleshooting"></a>

## Dépannage

| Symptôme | Cause |
|---|---|
| *No model is loaded* / 503 « TTS engine model is not currently loaded » | Le serveur a démarré à vide (un script de démarrage qui décharge une fois le modèle) : ajoutez l'étape **Before 3** aux étapes d'acquisition du verrou. |
| Les premiers morceaux sont produits, puis le serveur indique *Model not loaded* et son journal affiche `Request received for /api/unload` | Quelque chose d'autre que Marginalia décharge le modèle (l'extension n'appelle jamais `/api/unload`) : typiquement un script de démarrage dans le conteneur qui attend que le serveur réponde, puis décharge le modèle « pour que le démarrage reste léger ». Son attente peut ne se terminer qu'après le premier morceau, parce que le serveur, qui n'exécute qu'une tâche à la fois, était occupé ; le déchargement tombe alors au milieu du lot (une trace d'erreur de délai dépassé `urllib` dans le journal du conteneur indique que ce script attendait). Le motif à chercher dans le fichier compose est `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"`. Remplacez-le par `command: ["python3", "server.py"]` : un simple démarrage donne un Turbo chargé, et le déchargement ne servait qu'à garder la carte libre après un démarrage, ce dont un conteneur que le contrôleur démarre et arrête n'a pas besoin. Pour savoir qui l'a envoyé, lisez le journal de l'extension (*Admin → Extensions → Log*) : il liste chaque requête avant et après un lot avec son adresse et l'heure de sa réponse, ainsi que le début et la fin des morceaux ; les étapes du verrou GPU se trouvent dans le journal de l'application. Un déchargement qui survient alors que le journal indique que le lot est en cours, ou qui vient d'une adresse absente de la liste, n'est pas celui de l'extension. |
| Le lot s'arrête au milieu (le journal de l'extension indique *Cannot reach*, ou le journal du serveur s'interrompt simplement) et un redémarrage à la main fonctionne | Le serveur est mort, typiquement tué par le système parce qu'il prenait toute la mémoire (`dmesg \| grep -i oom` sur l'hôte : un processus `python3` de plusieurs Go). L'extension le redémarre alors elle-même (les requêtes après le lot, les étapes de libération et d'acquisition du verrou GPU, puis les requêtes avant le lot) et refait le morceau une fois ; quand le serveur ne peut pas être relancé, ou qu'il disparaît de nouveau aussitôt, le reste du lot échoue immédiatement et le journal en donne la raison. Pour éviter qu'un serveur qui fuit n'en arrive là, réglez **Redémarrer le serveur après (morceaux)** dans le backend (par exemple 100), et ajoutez un `mem_limit` sur le conteneur afin que le système ne tue que lui. |
| Higgs sur ComfyUI : après une quinzaine de morceaux, chaque morceau échoue avec *Higgs failed on the server: CUDA out of memory* (`Tried to allocate 1.45 GiB`), jusqu'au redémarrage de ComfyUI | Le codec audio de Higgs n'est jamais libéré : transformers 5.15.1 conserve dans un cache chaque codec qu'il a chargé (`@lru_cache` sur une méthode de `HiggsAudioV2TokenizerModel`), soit environ 770 Mo de la carte en fp32 à chaque rechargement du modèle, et la suite le recharge à chaque morceau dès que ComfyUI l'a déchargé. Réglez **Redémarrer le serveur après (morceaux)** dans le backend sur 10, ou videz ce cache quand la suite abandonne le modèle (`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`) en attendant que transformers corrige le problème. |
| La conversion échoue aussitôt avec la réponse du proxy | La première étape d'acquisition du verrou GPU a échoué (une clé erronée, la route de déchargement introuvable) ; la liste s'arrête là volontairement. |
| L'hôte manque de mémoire au démarrage du lot | Le modèle de langage était encore sur la carte : l'étape de déchargement est absente du verrou de la synthèse vocale ou n'est pas la première, ou l'IA du modèle de langage n'a pas de verrou du même GPU. |
| Le japonais est lu comme du charabia | `pykakasi` manque dans l'image du serveur ; le backend doit aussi être le backend multilingue pour ce morceau. |
| L'envoi d'un extrait échoue derrière un proxy | Le proxy doit transmettre tel quel un corps multipart (`/upload_reference`). Non testé via le pass-through de LiteLLM ; utilisez un fichier de voix du serveur (`predefined:Name.wav`) en attendant que cela fonctionne. |
| Le lot d'un autre utilisateur décharge le modèle sous le vôtre | Chaque backend et chaque IA sur une même carte doivent nommer un verrou du même [GPU](../administration/gpus.md) : c'est la seule façon pour qu'ils passent chacun à leur tour. Un backend sans verrou n'attend personne. Deux installations de Marginalia sur une même carte ne partagent pas un GPU. |
