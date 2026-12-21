---
label: Importation et exportation
order: 80
---

# Importation et exportation

<a id="exporting"></a>

## Exportation

Sélectionnez le lorebook dans l'éditeur et cliquez sur le bouton d'**exportation** (icône de fichier, *Exporter le lorebook*). Le navigateur télécharge
`<lorebook name>.json` avec :

- le lorebook et **tous ses sous-lorebooks** (à tous les niveaux), avec leurs noms, leur description, leur état d'activation et leurs tags ;
- chaque entrée avec son contenu, sa note, son ordre, son filtre, son mode d'insertion, ses tags et ses tags négatifs.

Utilisez-le pour conserver une copie, pour partager un univers avec d'autres utilisateurs ou pour le déplacer vers une autre installation. Les données que les
[extensions](../extensions/index.md) conservent dans un lorebook ou une entrée figurent aussi dans le fichier, et sont restaurées par l'importation.
Les révisions d'entrées de l'extension [Lorebook VCS](../extensions/lorebook-vcs.md) appartiennent aux anciennes entrées et n'apparaissent pas
sur les entrées créées par l'importation ; l'extension dispose de sa propre exportation pour elles.

<a id="exporting-for-sillytavern"></a>

### Exporter pour SillyTavern

Le bouton d'**exportation** ouvre un menu à deux éléments : **Exporter le lorebook** (le fichier ci-dessus) et **Exporter vers SillyTavern**,
qui télécharge le lorebook sous la forme d'un fichier world info que SillyTavern peut importer. C'est l'opération inverse de
[l'importation](#importing-sillytavern-world-info) :

| Marginalia | SillyTavern |
|---|---|
| *Nom de l'entrée* | Titre / mémo (`comment`) |
| *Contenu*, *Ordre*, *Activé* | Contenu, ordre, désactivé |
| Aucun filtre | Entrée constante (🔵) |
| Filtre *Texte* | Une clé primaire |
| *Mots-clés (n'importe lequel)* | Une clé primaire pour chaque mot-clé |
| *Mots-clés (tous)* | Le premier mot-clé est la clé primaire, les autres sont des clés secondaires avec la logique *AND ALL* |
| *Expression régulière* | Une clé écrite sous la forme `/pattern/flags` |
| *Dans le bloc de lore* | Position *before character definitions* |
| *Avant le prompt utilisateur* | Position *at depth* 1 |
| Tags | Filtre de personnages (par nom) ; les tags négatifs seulement quand l'entrée n'a pas de tags (*exclude*) |

Les **sous-lorebooks sont fusionnés** : le fichier contient d'abord les entrées du lorebook, puis celles de ses sous-lorebooks, car
SillyTavern n'a pas de lorebooks à l'intérieur d'autres lorebooks. Ce qui n'a pas d'équivalent dans SillyTavern est laissé de côté : la *Note* d'une
entrée, les tags négatifs combinés à des tags, les données des extensions. SillyTavern recherche les clés dans la conversation récente ; voir
[ce qui fonctionne différemment](#what-works-differently) pour l'autre sens.

!!! warning
Une expression régulière est écrite dans la syntaxe Java. SillyTavern utilise JavaScript : les expressions simples fonctionnent donc, mais
ce qui est propre à Java (quantificateurs possessifs, classes `\p{...}`) ne trouve aucune correspondance là-bas.
!!!

<a id="importing-a-marginalia-lorebook"></a>

## Importer un lorebook Marginalia

1. Cliquez sur le bouton d'**importation** (icône de fichier) et choisissez **Importer un lorebook Marginalia**.
2. Envoyez un fichier exporté depuis Marginalia.

L'importation crée toujours de **nouveaux** lorebooks (le lorebook et ses sous-lorebooks, avec la même structure), même si
vous avez déjà des lorebooks portant les mêmes noms. Le lorebook importé est sélectionné dans l'éditeur. Les tags sont associés par
leur nom à vos tags existants, ou créés.

Les fichiers d'anciennes versions de Marginalia (un seul lorebook sans sous-lorebooks) peuvent aussi être importés.

!!!
Les lorebooks voyagent aussi à l'intérieur des [sauvegardes de livres](../books/backups.md). La restauration ou le clonage d'une sauvegarde peut créer un lien vers des lorebooks
que vous avez déjà au lieu d'en créer des copies ; voir [Restaurer une sauvegarde](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Importer un lorebook partagé par un autre utilisateur

**Importer d'un autre utilisateur**, dans le menu d'importation, dresse la liste des lorebooks que d'autres utilisateurs [partagent](lorebooks.md#sharing-a-lorebook), avec
leur nom, leur auteur et leur description ; ouvrez une ligne pour lire les entrées, cliquez sur **Importer** pour obtenir une copie privée. Seuls les sous-lorebooks
que l'auteur partage sont inclus. Contrairement à l'importation d'un fichier, il n'y a rien à exporter ni à envoyer : il suffit que l'auteur
coche **Partager avec d'autres utilisateurs**.

<a id="importing-an-archive-of-text-files"></a>

## Importer une archive de fichiers texte

1. Cliquez sur le bouton d'**importation** et choisissez **Importer depuis une archive**.
2. Envoyez un fichier `.zip` contenant des fichiers `.md` (Markdown).
3. Vérifiez les **noms des entrées** dans le tableau et modifiez-les si vous le souhaitez, puis cliquez sur **Importer**.

![La fenêtre d'envoi de l'archive](../../images/archive-lorebook-upload.png)

![Les noms des entrées avant l'importation](../../images/archive-entry-names.png)

Marginalia crée un nouveau lorebook qui porte le nom du fichier (sans `.zip`), avec **une entrée pour chaque fichier `.md`**. Les
fichiers sont pris dans l'ordre de leurs noms, les nombres contenus dans les noms étant comparés en tant que nombres (`2.md` vient avant
`10.md`), y compris dans les dossiers de l'archive ; les entrées reçoivent l'*Ordre* 1, 2, 3... dans cette séquence. Le fichier entier constitue le
*Contenu*. Les autres fichiers, les dossiers, les fichiers cachés (`.name`) et le dossier `__MACOSX` des archives créées sur un Mac sont ignorés.

Les **noms des entrées** sont remplis à partir des éléments suivants, dans cet ordre :

1. un fichier `names.txt` à la racine de l'archive : un nom par ligne, la première ligne pour le premier fichier `.md` dans
   l'ordre ci-dessus, et ainsi de suite (une ligne vide laisse ce fichier à la règle suivante ; les lignes en trop sont ignorées). Utilisez-le pour nommer
   de nombreux fichiers d'un coup, par exemple à partir d'un script ;
2. le premier titre du fichier (`# Chapter 1` donne *Chapter 1*) ;
3. le nom du fichier sans `.md`.

Le tableau de la fenêtre de dialogue montre le résultat, et vous pouvez remplacer n'importe quel nom en tapant par-dessus.

L'importation affiche ensuite sa progression. **Arrêter** y met fin après l'entrée en cours d'enregistrement : le lorebook conserve les entrées
déjà importées (l'importation n'est pas annulée), et un message indique combien de fichiers ont été importés.

Les entrées sont importées **désactivées** : elles n'ont pas de filtre, donc, une fois activées, elles seraient envoyées avec chaque requête, ce qui,
pour un livre entier de chapitres, n'est guère souhaitable. Activez celles dont vous avez besoin, avec un filtre ou des [tags](entries.md#tags) ;
la **Modification en masse** est le moyen rapide de le faire pour de nombreuses entrées.

Pour placer plutôt les mêmes fichiers dans une histoire sous forme de parties, voir [Importer dans le livre](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## Importer les informations de monde (world info) de SillyTavern

1. Cliquez sur le bouton **Importer** et choisissez **Importer depuis SillyTavern**.
2. Téléversez le fichier d'informations de monde (`.json`) exporté depuis SillyTavern.
3. Dans **Renommer des noms**, ajoutez les noms que vous voulez changer, le cas échéant (voir ci-dessous), puis cliquez sur **Importer**.

Marginalia crée un nouveau lorebook, nommé d'après les informations de monde (ou d'après le fichier), et convertit chaque entrée :

| SillyTavern | Marginalia |
|---|---|
| Titre / mémo (`comment`) | *Nom de l'entrée* (la première clé quand il n'y a pas de titre) |
| Contenu | *Contenu* - les macros comme `{%{{{user}}}%}` et `{%{{{char}}}%}` continuent de fonctionner, voir les [macros](../templates/macros.md) |
| Ordre | *Ordre* |
| Désactivée | *Activé* décoché |
| Constante (🔵), ou aucune clé | toujours active (aucun filtre) |
| Clés primaires, clés secondaires facultatives avec leur logique | un filtre, voir ci-dessous |
| Sensible à la casse, mots entiers uniquement | intégré au filtre |
| Position *before / after character definitions*, *example messages* | *Dans le bloc de lore* |
| Position *author's note* (top / bottom), *at depth* | *Avant le prompt utilisateur* |
| Filtre de personnages | tags (ou tags négatifs pour *exclude*), par nom de personnage et par tag |

**Les clés deviennent des filtres.** Une seule clé simple devient un filtre *Texte* (`dragon`). Tout le reste - plusieurs clés,
des clés secondaires (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), des clés écrites sous la forme `/regex/`, la sensibilité à la casse ou la recherche
de mots entiers - devient un unique filtre *Expression régulière* qui fait la même chose. Par exemple, les clés `dragon`, `wyrm` avec la clé secondaire
`fire` (*AND ANY*) deviennent :

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

Vous n'avez pas besoin de lire ces expressions ; ne les modifiez que si vous connaissez les expressions régulières.

<a id="renaming-characters"></a>

### Renommer des personnages

Des informations de monde écrites pour l'histoire de quelqu'un d'autre contiennent souvent les bons personnages sous les mauvais noms. La fenêtre **Renommer des noms**
qui s'ouvre après le téléversement les change pendant l'importation. Chaque ligne associe un ancien nom à son nouveau nom : choisissez
l'ancien nom dans la liste (les titres, les clés et les noms de personnages trouvés dans le fichier) ou saisissez-le, puis saisissez le nouveau nom.
**Ajouter un renommage** ajoute une ligne, la croix en retire une. <kbd>Enter</kbd> dans un champ lance l'importation.

Un ancien nom est remplacé partout où il apparaît en tant que mot entier, quelle que soit la casse : `Alice`, `alice` et `Alice's` deviennent le nouveau
nom, `Malice` reste tel quel, et `ALICE` devient le nouveau nom en majuscules. Les renommages modifient le nom du lorebook ainsi que les
noms, les clés (y compris à l'intérieur des clés `/regex/`), les contenus et les filtres de personnages des entrées. Tous les renommages sont effectués en même temps,
de sorte que deux personnages peuvent échanger leurs noms.

Quand **Informer le modèle des renommages** est coché (par défaut), le lorebook reçoit une entrée de plus pour chaque renommage, nommée
sur le modèle de `Alice → Beatrice`, qui indique que Beatrice s'appelait auparavant Alice et qu'une mention d'Alice désigne Beatrice. Son
filtre est constitué des deux noms (*Mots-clés (n'importe lequel)*) : elle est donc incluse dès que l'un des deux noms figure dans la requête, par exemple quand
des parties plus anciennes de l'histoire utilisent encore l'ancien nom ou quand le modèle connaît le personnage par l'œuvre d'origine. Supprimez ces
entrées une fois que plus rien n'utilise l'ancien nom.

Laissez la liste vide pour importer le fichier tel quel.

<a id="what-works-differently"></a>

### Ce qui fonctionne différemment

Les réglages de SillyTavern sans équivalent dans Marginalia sont énumérés dans la **Note** de l'entrée, par exemple
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Il s'agit des suivants :

- la probabilité, les groupes d'inclusion, la persistance (sticky), le temps de recharge (cooldown) et le délai - l'entrée est simplement active chaque fois qu'elle correspond ;
- l'insertion *at depth* - l'entrée est placée avant le prompt utilisateur à la place.

La plus grande différence tient à **ce à quoi les clés sont comparées**. SillyTavern analyse la conversation récente. Marginalia les compare
à la [requête pour la partie en cours d'écriture](entries.md#filters) - sa scène, ses personnages et ses instructions - et une entrée
importée commence exactement par là (son **Activation Context** est *Instructions*). Ainsi, une entrée que SillyTavern activait parce
qu'un nom était apparu dans les derniers messages n'est activée dans Marginalia que lorsque vous mentionnez ce nom dans le tour. Pour obtenir le même
comportement que dans SillyTavern, réglez l'**Activation Context** de l'entrée sur *Instructions et parties de l'histoire* et **Parties** sur
le nombre de parties les plus récentes à examiner, voir [Chercher dans l'histoire](entries.md#looking-into-the-story). L'activation récursive (des entrées qui activent d'autres entrées)
n'est pas non plus réglée par l'importation : activez-la avec la **scan depth** du lorebook, voir
[Les entrées amenées par d'autres entrées](entries.md#entries-brought-in-by-other-entries).

Après l'importation, parcourez les entrées et décidez lesquelles doivent être toujours actives, lesquelles gardent leurs filtres, et
lesquelles seraient mieux gérées avec des [tags](entries.md#tags).
