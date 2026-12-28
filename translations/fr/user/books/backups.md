---
label: Sauvegardes de livre
order: 50
---

# Sauvegardes de livre

Une sauvegarde de livre est un instantané d'un livre : ses paramètres et ses prompts, toutes les parties de toutes les branches, les résumés, les étiquettes et le lorebook. Les sauvegardes servent à revenir à un état antérieur de l'histoire, à faire une copie d'un livre, ou à déplacer un livre vers une autre installation de Marginalia ou vers un autre utilisateur.

Les sauvegardes de livre sont distinctes des [sauvegardes de la base de données](../administration/database-backups.md) que les administrateurs font pour l'ensemble de l'installation.

![L'onglet Sauvegardes d'un livre](../../images/book-backups.png)

<a id="taking-a-backup"></a>

## Faire une sauvegarde

Dans l'onglet **Sauvegardes** du livre, cliquez sur **Faire une sauvegarde**. La sauvegarde apparaît en haut de la liste avec sa **Date**, le nombre de **Messages** (parties) qu'elle contient et le nombre d'**Images** (les [images des parties](story-editor.md#images)) utilisées par ses parties.

Les sauvegardes peuvent aussi être faites automatiquement, voir [plus bas](#automatic-backups).

Une sauvegarde contient tout l'arbre de l'histoire, les résumés et les [annotations](annotations.md) des parties ; la restaurer, copier un livre et importer une sauvegarde rendent aussi les notes.

<a id="the-history-of-the-parts"></a>

## L'historique des parties

Une sauvegarde ne contient pas l'[historique des versions](version-history.md) des parties, sauf si vous le demandez : cochez **Inclure l'historique des versions** à côté de **Faire une sauvegarde** (la case est décochée au départ, car l'historique peut être plusieurs fois plus volumineux que l'histoire elle-même). Restaurer une telle sauvegarde, comme livre ou comme copie, rend les versions avec leurs noms, le raisonnement de celles qui ont été générées et la corbeille de l'historique ; les versions sont ramenées à la limite du livre qui les reçoit. Les sauvegardes automatiques n'ont jamais l'historique. Restaurer une sauvegarde sans historique donne à chaque partie une première version, comme pour un livre antérieur à l'historique.

<a id="backups-and-folders"></a>

## Sauvegardes et dossiers

Une sauvegarde garde en mémoire les [dossiers](folders.md) dans lesquels se trouvait son livre, du plus haut jusqu'au plus bas, chacun avec son nom, sa description, sa langue et les paramètres de texte qu'il définit. **Restore as new book** et **Cloner la sauvegarde** placent le nouveau livre dans le dossier que nomme la sauvegarde si vous l'avez encore ; sinon, dans les dossiers de mêmes noms (un dossier que vous avez est utilisé tel quel, un dossier manquant est créé avec les paramètres qu'il avait). Une sauvegarde sans dossier, ou dont les dossiers ne peuvent pas être créés, est restaurée au niveau supérieur. **Restaurer** sur un livre (complète ou messages seulement) laisse le livre dans son dossier. Les étiquettes d'un dossier ne sont pas dans la sauvegarde. Les anciennes sauvegardes se restaurent comme avant.

<a id="pictures-in-a-backup"></a>

## Les images dans une sauvegarde

Une sauvegarde garde en mémoire **quelles images** les parties ont (et leurs légendes), mais **pas les fichiers d'images**. Cela garde les sauvegardes, notamment les automatiques, légères. Les images restent dans vos [Ressources](../resources.md). Pour emporter les images avec une sauvegarde, vous les incluez lorsque vous l'[exportez](#exporting-and-importing).

<a id="restoring-a-backup"></a>

## Restaurer une sauvegarde

Cliquez sur **Restaurer** à côté de la sauvegarde et choisissez :

| Option | Ce qui est restauré |
|---|---|
| **Restauration complète** | Tout : nom, description, publication, prompts et autres paramètres du livre, étiquettes, modèle, protocole, lorebook et toutes les parties. |
| **Restaurer les messages seulement** | Uniquement les parties (toutes les branches) et les résumés. Les paramètres, les prompts et le lorebook actuels du livre restent tels quels. |

!!!warning
La restauration remplace **toutes les parties** du livre par celles de la sauvegarde. Les parties écrites après la sauvegarde disparaissent. Faites d'abord une sauvegarde de l'état actuel si vous pensez pouvoir en avoir besoin.
!!!

La fenêtre du livre se ferme puis se rouvre avec le livre restauré.

Les images des parties restaurées, ainsi que tout autre fichier vers lequel pointent les parties (l'audio d'un [livre audio](../extensions/audiobook.md), par exemple), sont ceux que la sauvegarde indique, tant que vous les avez encore dans les [Ressources](../resources.md). Une ressource que vous avez supprimée depuis a disparu de la partie. La restauration ne ramène pas les fichiers supprimés, sauf si la sauvegarde provient d'un export avec les ressources que vous avez [importé](#importing-a-backup).

Le **modèle et le protocole** sont recherchés parmi vos fournisseurs d'inférence et vos protocoles : d'abord celui qui figure exactement dans la sauvegarde, puis un autre de même nom. Si aucun n'existe, le livre garde son modèle ou son protocole actuel.

Les **lorebooks** de la sauvegarde sont comparés aux vôtres. Lorsqu'il existe un lorebook de même nom mais d'identité différente, Marginalia demande pour chacun s'il faut **Lier à l'existant** ou **Créer un nouveau** à partir de la sauvegarde. Les lorebooks que vous n'avez pas du tout peuvent être importés (**Importer**) ou laissés de côté (**Ne pas importer**).

![Choisir que faire des lorebooks](../../images/lorebook-import.png)

<a id="copying-a-book"></a>

## Copier un livre

**Cloner la sauvegarde** crée un nouveau livre à partir de la sauvegarde, sous le nom que vous saisissez. Le livre d'origine n'est pas modifié. Servez-vous-en pour tenter quelque chose de radical sur une copie du livre, ou pour commencer un nouveau livre à partir du même début.

Si la sauvegarde pointe vers des ressources (images, audio d'un livre audio, autres fichiers), Marginalia demande **Avec les ressources** ou **Sans les ressources** :

- *Avec les ressources* donne au nouveau livre **ses propres copies** de celles-ci (les mêmes fichiers, de nouvelles entrées dans les [Ressources](../resources.md)), de sorte que supprimer ou remplacer une image dans un livre ne touche pas l'autre. Les ressources supprimées depuis la sauvegarde sont laissées de côté.
- *Sans les ressources* clone uniquement le texte.

![Cloner avec ou sans les ressources](../../images/backup-clone-images.png)
<a id="exporting-and-importing"></a>

## Exporter et importer

**Exporter** télécharge la sauvegarde sous la forme d'un fichier JSON (`<book name>_backup.json`). Gardez-le comme copie supplémentaire, ou emportez-le vers une autre installation.

Si la sauvegarde renvoie à des ressources, Marginalia demande s'il faut les inclure (les images des parties et tous les autres fichiers que leurs données nomment, comme l'audio d'un livre audio) :

![Export d'une sauvegarde qui contient des images](../../images/backup-export-images.png)

- **Sans les ressources** télécharge tout de suite le JSON, comme ci-dessus. Les ressources n'y sont que mentionnées.
- **Avec les ressources** regroupe la sauvegarde et toutes ses ressources dans un **fichier ZIP** (`<book name>_backup.zip`). Une barre de progression indique combien sont terminées ; le fichier est construit sur le disque, un fichier à la fois, de sorte qu'un livre contenant beaucoup de gros fichiers n'utilise pas beaucoup de mémoire. Le livre audio d'un long livre pèse des centaines de mégaoctets : ne l'incluez que si vous en avez besoin. Quand le fichier est prêt, cliquez sur **Télécharger**. Le fichier n'est conservé que jusqu'à la fermeture de cette boîte de dialogue.

Si une ressource ne peut pas être incluse parce que vous l'avez supprimée ou que son fichier est introuvable, la boîte de dialogue indique combien ont été laissées de côté.

La case **Inclure les paramètres hérités dans l'export** (cochée par défaut, à côté des boutons d'export) détermine ce que le fichier indique sur les paramètres que le livre reçoit de ses [dossiers](folders.md#where-the-settings-of-a-book-come-from). Si elle est cochée, la langue, le modèle principal, le point de vue, le temps, le style et les prompts que le livre ne définit pas lui-même sont écrits dans le fichier comme ses propres valeurs, prises dans les dossiers où il se trouvait au moment de la sauvegarde (le plus proche en premier), puis dans vos paramètres, de sorte que le livre se lise de la même façon dans une installation ou un compte qui n'a ni ces dossiers ni ces paramètres ; les valeurs par défaut intégrées ne sont pas écrites. Si elle est décochée, le fichier ne contient que ce que le livre définit lui-même. Le fichier n'indique jamais dans quel dossier se trouve le livre : le rangement d'un livre est un choix local. (L'export de l'histoire, [Exporter un livre](export.md), n'écrit que le texte et ne contient aucun paramètre.)

Le ZIP contient `backup.json` (le même JSON), `resources.json` (la liste des ressources) et les fichiers. Vous n'avez pas besoin de le décompresser : les deux façons de rapatrier une sauvegarde acceptent le `.zip` comme le `.json`.

Il y a deux façons de rapatrier un fichier de sauvegarde :

- **Importer une sauvegarde** dans l'onglet *Sauvegardes* ajoute le fichier à la liste des sauvegardes de **ce livre**. Rien ne change tant que vous ne l'avez pas *Restaurer*ée.
- **Importer la sauvegarde comme nouveau livre** dans l'onglet *Paramètres* crée un **nouveau livre** à partir du fichier.

Les deux acceptent un fichier `.json` ou `.zip`. Le fichier est envoyé au serveur et lu à partir de là, donc une grosse sauvegarde ne pose aucun problème.

<a id="external-files"></a>

### Fichiers externes

Les fichiers situés dans un [emplacement de stockage](../administration/storage-locations.md) de l'administrateur, comme les vidéos, ne sont pas inclus dans le ZIP. Celui-ci n'en contient que les références, et Marginalia vous indique combien il y en a. Si la sauvegarde est restaurée sur la même installation par le même utilisateur, le livre retrouve ces fichiers. Partout ailleurs où le livre est restauré, ces fichiers sont indisponibles.

<a id="importing-a-backup"></a>

### Importer une sauvegarde

Lorsque le fichier est un ZIP contenant des images, les images sont d'abord ajoutées à vos [Ressources](../resources.md), puis la sauvegarde les utilise. Une image que vous possédez déjà (le même fichier) n'est pas stockée une seconde fois : l'image existante est utilisée, de sorte qu'importer votre propre export n'ajoute rien. Un fichier JSON sans images est importé tel quel.

Importer **comme nouveau livre** donne au nouveau livre **ses propres entrées** dans les Ressources, même si vous avez déjà les mêmes images : ces entrées pointent vers les mêmes fichiers, donc aucun espace disque n'est utilisé deux fois. Si le fichier ne contient pas d'images (un simple JSON), le nouveau livre reçoit des copies de celles que le fichier énumère et que vous possédez encore ; celles que vous n'avez pas sont laissées de côté. Tout ce que le fichier contient qui n'est pas une image utilisable (ni PNG, JPEG, GIF ou WebP, ou trop volumineux) est ignoré.

<a id="importing-a-backup-as-a-new-book"></a>

### Importer une sauvegarde comme nouveau livre

1. Ouvrez l'onglet **Paramètres** et cliquez sur **Importer la sauvegarde comme nouveau livre**.
2. Saisissez le **Nom du nouveau livre** - l'envoi du fichier n'est activé qu'une fois le nom renseigné.
3. Envoyez le fichier de sauvegarde.
4. Décidez ce qu'il advient des lorebooks, si la question est posée.

Le nouveau livre apparaît dans l'onglet *Livres*.

<a id="deleting-backups"></a>

## Supprimer des sauvegardes

Le bouton corbeille supprime définitivement une sauvegarde. Les sauvegardes automatiques ne sont pas renouvelées en rotation : elles restent jusqu'à ce que vous les supprimiez.

<a id="automatic-backups"></a>

## Sauvegardes automatiques

Marginalia peut effectuer une sauvegarde de lui-même pendant que vous écrivez. Définissez la valeur par défaut pour tous les livres dans **Paramètres → General Settings → Backup Strategy** :

| Stratégie | |
|---|---|
| **Aucune sauvegarde** | Aucune sauvegarde automatique. |
| **Après N messages** | Une sauvegarde après chaque série de *N* parties générées. |
| **Après N minutes** | Une sauvegarde après la génération d'une partie, lorsqu'au moins *N* minutes se sont écoulées depuis la dernière sauvegarde automatique. |

Pour utiliser une stratégie différente pour un livre, cochez **Réglage propre au manuscrit** dans son onglet *Sauvegardes* et choisissez-y la stratégie et le nombre. En la décochant, le livre revient à la valeur par défaut des *Paramètres*.

Les sauvegardes automatiques ne sont effectuées qu'après la génération d'une partie : un livre que vous ne faites que lire ne reçoit donc pas de nouvelles sauvegardes.

<a id="where-backups-are-stored"></a>

## Où sont stockées les sauvegardes

Chaque sauvegarde est un fichier JSON dans le dossier de données de Marginalia :

```
~/.marginalia/data/<your login>/backups/manuscripts/<book id>/
```

Avec la [version Docker](../getting-started/docker-server.md), il s'agit de `./data/data/<login>/...` sur l'hôte. Les fichiers ne sont pas dans la base de données, donc une [sauvegarde de la base de données](../administration/database-backups.md) ne les contient pas. Incluez le dossier `.marginalia` entier dans vos propres sauvegardes.

Les fichiers d'images ne sont pas non plus dans les sauvegardes : ils se trouvent dans le dossier `data/<your login>/images`, à côté de `backups`. Ils ne figurent pas non plus dans une [sauvegarde de la base de données](../administration/database-backups.md), voir à cet endroit.
