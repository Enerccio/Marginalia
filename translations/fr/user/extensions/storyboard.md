---
label: Storyboard
order: 32
---

# Storyboard

Transformez des scènes de votre histoire en plans vidéo. Le modèle écrit un scénario à partir des parties que vous choisissez, puis le divise en plans d'environ cinq secondes au maximum, chacun avec un prompt destiné à un modèle vidéo. Storyboard ne fabrique pas les vidéos : vous emportez les prompts vers le programme qui s'en charge (ComfyUI, un service en ligne), puis vous rapportez les vidéos terminées pour voir la scène dans l'ordre.

Choisissez **Storyboard** dans le menu des réglages (⚙) de l'[éditeur d'histoire](../books/story-editor.md). Le storyboard est conservé avec le livre : il fait donc partie des [sauvegardes](../books/backups.md) et des copies du livre.

En haut, vous choisissez le modèle de langage et le protocole qui écrivent les textes, ainsi que le **Modèle vidéo** qui fabriquera les vidéos : les prompts sont écrits dans le style qu'il comprend. *Tout public* convient à la plupart des modèles ; *LTX-2* et *Wan 2.2* ont chacun leur propre style et leur propre nombre d'images.

<a id="scenes-and-the-script"></a>

## Scènes et scénario

1. **Nouvelle scène** ajoute une scène. Donnez-lui un titre, ainsi que la première et la dernière partie de l'histoire qu'elle montre.
2. **Contexte avant** et **Contexte après** sont d'autres parties que le modèle lit comme arrière-plan, mais qu'il ne montre pas.
3. Décrivez la scène si vous le souhaitez : ce qu'il faut montrer, l'ambiance, le rythme, ce qu'il faut laisser de côté. La description peut ne retenir qu'un passage de ces parties.
4. **Écrire le scénario** produit le scénario au fil de l'eau : le décor, les personnages présents et des séquences numérotées, chacune avec son action, ses dialogues et sa durée en secondes (de 0,5 à 5). Une séquence devient en général un plan de cette durée. Modifiez le scénario à votre guise : tout ce qui suit en est tiré.

![Le scénario d'une scène](../../images/plugin-storyboard-script.png)

Le lore du livre que la scène active est lui aussi transmis au modèle. Le bouton en forme d'œil affiche la requête complète.

Lorsque vous modifiez ensuite une partie de l'histoire, la scène vous indique quelles parties ont changé depuis l'écriture du scénario. Rien n'est réécrit de lui-même : écrivez de nouveau le scénario, ou cliquez sur **Elle convient toujours**.

<a id="cast-and-look"></a>

## Personnages et apparence

Un modèle vidéo ne connaît pas vos personnages, et chaque plan est fabriqué séparément. **Personnages et apparence** conserve l'aspect de chaque personnage et de chaque lieu, pour l'ensemble du livre. **Ébaucher d'après la scène** laisse le modèle décrire ceux du scénario qui ne figurent pas encore dans la liste ; vous pouvez les modifier et ajouter les vôtres.

![Personnages et apparence](../../images/plugin-storyboard-cast.png)

Un prompt les nomme entre crochets, par exemple `[Mizuki] opens the door`. Le modèle vidéo reçoit l'**Apparence** à la place du nom, et la **Désignation courte** lorsque le nom revient dans le même prompt. Ainsi, un changement d'apparence se répercute d'un seul coup sur tous les prompts. Une **Image de référence** est destinée aux modèles vidéo qui en acceptent une ; elle figure dans le ZIP de l'export.

<a id="clips"></a>

## Plans

**Créer les plans** divise le scénario en plans. Ils apparaissent un par un pendant que le modèle écrit. Sélectionnez-en un pour le modifier : sa durée, son cadrage, la caméra, l'action, la lumière, les personnages, le lieu, les dialogues et le son, la façon dont il se termine, et le prompt. Sous le prompt figure ce que reçoit le modèle vidéo.

![Les plans d'une scène, l'un d'eux ouvert](../../images/plugin-storyboard-clips.png)

| Action | Effet |
|---|---|
| **Réécrire** | Le modèle réécrit le plan selon votre consigne (« plus près », « elle ne sourit pas »). |
| **Séparer** | Fait de un plan deux plans. |
| **Fusionner avec le suivant** | Fait de deux plans un seul. Les vidéos des deux sont conservées. |
| **Insérer après** | Écrit un nouveau plan entre celui-ci et le suivant. |
| **Réécrire le prompt** | Réécrit le prompt à partir des champs, qui restent tels quels. |
| **Annuler la modification** | Annule la dernière modification faite par le modèle ou la dernière suppression. Un second clic la rétablit. |

Faites glisser les plans, ou utilisez les flèches, pour changer leur ordre. Un plan **Verrouillé** n'est pas modifié par le modèle et reste en place lorsque vous créez de nouveau les plans.

La liste signale ce qui ne concorde plus : le scénario a changé après la création du plan, un champ a changé après l'écriture du prompt, un plan prolonge un autre plan qui ne se trouve plus avant lui, le dialogue est trop long pour le plan, ou la vidéo a été fabriquée à partir d'un autre prompt.

<a id="clips-that-continue-each-other"></a>

### Plans qui se prolongent

Un plan peut poursuivre la dernière image du plan précédent. Lorsque ce plan a une vidéo, **Dernière image du plan précédent** en fait l'**Image de départ** de celui-ci, pour un modèle vidéo qui part d'une image. Vous pouvez aussi envoyer vous-même une image de départ.

<a id="taking-the-prompts-out"></a>

## Récupérer les prompts

**Copier le prompt** copie le prompt d'un plan. **Exporter** les fournit tous, pour la scène ouverte ou pour toutes les scènes : dans le presse-papiers, sous forme de découpage technique à lire (Markdown), en JSON pour vos scripts et vos flux de travail, ou en ZIP contenant les deux ainsi que les images.

Chaque plan possède un court **code**, par exemple `k7f3`. Conservez-le dans le nom du fichier vidéo : la vidéo retrouve alors son plan. L'export propose un nom de fichier contenant le code.

<a id="bringing-the-videos-back"></a>

## Rapporter les vidéos

Déposez les vidéos sur l'onglet **Extraits**, ou cliquez sur **Ajouter des vidéos** (MP4, MOV, WebM ou MKV). Une vidéo dont le nom contient le code d'un plan est rattachée à ce plan ; pour les autres, vous choisissez le plan. Un plan peut avoir plusieurs vidéos : choisissez celle qui est utilisée, et supprimez les autres si vous n'en avez plus besoin.

Storyboard conserve un petit aperçu de chaque vidéo. **Lire la scène** lit les plans dans l'ordre ; un plan sans vidéo affiche son texte pendant toute sa durée. Un clic passe au plan suivant.

Si votre administrateur a défini un emplacement pour les vidéos complètes, l'original est conservé lui aussi et **Lire l'original** l'affiche. Avec un dossier lié, **Chercher de nouvelles vidéos** intègre les vidéos qui y sont apparues avec le code d'un plan dans leur nom.

<a id="settings"></a>

## Réglages

*Settings → Extension Settings → Storyboard Settings* propose :

- un texte placé avant chaque requête,
- la langue des prompts : l'anglais par défaut, que la plupart des modèles vidéo comprennent le mieux. Les dialogues restent dans la langue de l'histoire,
- les prompts du scénario, des personnages, des plans et des modifications d'un plan,
- pour chaque modèle vidéo, sa cadence d'images, le nombre d'images qu'il peut produire, la taille, s'il produit du son, et la façon dont il veut son prompt.

<a id="for-administrators"></a>

### Pour les administrateurs

La même page contient le stockage des vidéos, commun à tous les utilisateurs de l'installation. Ajoutez d'abord les [emplacements de stockage](../administration/storage-locations.md), avec les utilisateurs autorisés à s'en servir.

| Réglage | |
|---|---|
| **Stocker les vidéos envoyées dans** | Un emplacement géré pour les vidéos complètes. Sans lui, seul l'aperçu est conservé. |
| **Chercher les nouvelles vidéos dans** | Un emplacement lié, par exemple le dossier de sortie de ComfyUI, et éventuellement un dossier à l'intérieur. |

Les aperçus nécessitent le programme **ffmpeg** sur le serveur, dans le `PATH` ou indiqué par la variable d'environnement `MARGINALIA_FFMPEG`. Sans lui, il n'y a ni petits aperçus ni dernières images ; une vidéo est alors conservée telle quelle lorsqu'un emplacement de stockage est défini, ou lorsqu'elle ne dépasse pas 10 Mo.
