---
label: Import et export
order: 80
---

# Import et export

<a id="exporting"></a>

## Exporter

Sélectionnez le lorebook dans l'éditeur et cliquez sur le bouton **export** (icône de fichier, *Exporter le lorebook*). Le navigateur télécharge
`<lorebook name>.json` avec :

- le lorebook et **tous ses sous-lorebooks** (à tous les niveaux), avec leurs noms, description, état d'activation et tags ;
- chaque entrée avec son contenu, sa [version courte](entries.md#short-versions), sa note, son ordre, son filtre, son mode d'insertion, ses tags et ses tags négatifs.

Servez-vous-en pour conserver une copie, partager un univers avec d'autres utilisateurs ou le déplacer vers une autre installation. Les données que
les [extensions](../extensions/index.md) conservent dans un lorebook ou une entrée figurent aussi dans le fichier et sont restaurées par l'import.
Les révisions d'entrées de l'extension [Lorebook VCS](../extensions/lorebook-vcs.md) appartiennent aux anciennes entrées et n'apparaissent pas
sur les entrées que crée l'import ; l'extension dispose de son propre export pour elles.

<a id="exporting-for-sillytavern"></a>

### Exporter vers SillyTavern

Le bouton **export** ouvre un menu : **Exporter le lorebook** (le fichier ci-dessus), **Exporter en Markdown**
([un fichier à lire](#exporting-as-markdown)) et **Exporter vers SillyTavern**, qui télécharge le lorebook sous forme de fichier world info SillyTavern que SillyTavern peut importer. C'est l'inverse de
l'[import](#importing-sillytavern-world-info) :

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
| Tags | Filtre de personnage (par nom) ; les tags négatifs seulement quand l'entrée n'a pas de tags (*exclude*) |

Les **sous-lorebooks sont fusionnés** : le fichier contient d'abord les entrées du lorebook, puis celles de ses sous-lorebooks, car
SillyTavern n'a pas de lorebooks dans les lorebooks. Ce qui n'a pas d'équivalent dans SillyTavern est laissé de côté : la *Note* d'une
entrée, les tags négatifs combinés à des tags, les données des extensions. SillyTavern recherche les clés dans la conversation récente ; voir
[ce qui fonctionne différemment](#what-works-differently) pour l'autre sens.

!!! warning
Une expression régulière s'écrit dans la syntaxe Java. SillyTavern utilise JavaScript : les expressions simples fonctionnent donc, mais
ce qui est propre à Java (quantificateurs possessifs, classes `\p{...}`) n'y correspondra pas.
!!!

<a id="exporting-as-markdown"></a>

### Exporter en Markdown

**Exporter en Markdown** dans le menu du bouton **export** produit un seul fichier texte, `<lorebook name>.md`, à lire, à imprimer ou à donner à
quelqu'un qui n'a pas Marginalia. Il ne peut pas être réimporté comme un lorebook avec ses réglages ; utilisez **Exporter le lorebook** pour cela.
Une fenêtre demande :

- **Limite de classification du contenu** : la [classification du contenu](lorebooks.md#content-ratings) la plus élevée qui figure dans le fichier. Vide signifie que
  tout est exporté.
- **Inclure les sous-lorebooks** : indique si les sous-lorebooks, à tous les niveaux, suivent le lorebook dans le fichier (affiché lorsqu'il en a).

Le fichier contient un titre pour le lorebook, un pour chaque entrée dans leur ordre, et un pour chaque section nommée d'une entrée. Sous
le titre d'une entrée se trouvent son filtre, ses tags et tags négatifs, sa note, et son contenu tel que vous l'avez écrit, avec les
[macros](../templates/macros.md) inchangées. Les titres à l'intérieur d'un contenu sont abaissés d'un niveau pour rester sous le titre de leur
entrée. Les lorebooks et entrées désactivés figurent dans le fichier, marqués *Désactivé*. Les images sont omises.

Avec une limite, tout ce qui est classé au-dessus disparaît du fichier sans laisser de trace :

- un sous-lorebook au-dessus de la limite, avec ses entrées et tous les sous-lorebooks qui en dépendent (y compris un sous-lorebook qu'un autre lorebook inclut aussi) ;
- une entrée au-dessus de la limite, ou dont toutes les sections sont au-dessus ;
- une section au-dessus de la limite. Le filtre, les tags et la note de son entrée sont omis eux aussi, car ils peuvent indiquer de quoi parle la section.

Les noms et descriptions de ce qui reste sont exportés tels quels ; vérifiez donc qu'ils ne mentionnent pas ce que vous voulez écarter. Un
lorebook dont la classification dépasse lui-même la limite ne peut pas être exporté avec elle.

<a id="importing-a-marginalia-lorebook"></a>

## Importer un lorebook Marginalia

1. Cliquez sur le bouton **import** (icône de fichier) et choisissez **Importer un lorebook Marginalia**.
2. Téléversez un fichier exporté depuis Marginalia.

L'import crée toujours de **nouveaux** lorebooks - le lorebook et ses sous-lorebooks, avec la même structure - même si
vous avez déjà des lorebooks portant les mêmes noms. Le lorebook importé est sélectionné dans l'éditeur. Les tags sont associés par
nom à vos tags existants, ou créés.

Les fichiers issus d'anciennes versions de Marginalia (un seul lorebook sans sous-lorebooks) peuvent aussi être importés.

!!!
Les lorebooks voyagent aussi dans les [sauvegardes de livres](../books/backups.md). La restauration ou le clonage d'une sauvegarde peut créer des liens vers des lorebooks
que vous possédez déjà au lieu de créer des copies ; voir [Restaurer une sauvegarde](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Importer un lorebook partagé par un autre utilisateur

**Importer d'un autre utilisateur** dans le menu d'import liste les lorebooks que d'autres utilisateurs [partagent](lorebooks.md#sharing-a-lorebook) avec
leur nom, leur auteur et leur description ; ouvrez une ligne pour lire les entrées, cliquez sur **Importer** pour obtenir une copie privée. Seuls les sous-lorebooks
que l'auteur partage sont inclus. Contrairement à l'import d'un fichier, rien n'a besoin d'être exporté puis envoyé : l'auteur n'a
qu'à cocher **Partager avec d'autres utilisateurs**.

<a id="importing-an-archive-of-text-files"></a>

## Importer une archive de fichiers texte

1. Cliquez sur le bouton **import** et choisissez **Importer depuis une archive**.
2. Téléversez un fichier `.zip` contenant des fichiers `.md` (Markdown).
3. Vérifiez les **noms des entrées** dans le tableau et modifiez-les si vous le souhaitez, puis cliquez sur **Importer**.

![La fenêtre de téléversement de l'archive](../../images/archive-lorebook-upload.png)

![Les noms des entrées avant l'import](../../images/archive-entry-names.png)

Marginalia crée un nouveau lorebook portant le nom du fichier (sans `.zip`) avec **une entrée par fichier `.md`**. Les
fichiers sont pris dans l'ordre de leurs noms, les nombres à l'intérieur des noms étant comparés comme des nombres (`2.md` vient avant
`10.md`), y compris dans les dossiers de l'archive ; les entrées reçoivent l'*Ordre* 1, 2, 3... dans cette séquence. Le fichier entier devient le
*Contenu*. Les autres fichiers, les dossiers, les fichiers cachés (`.name`) et le dossier `__MACOSX` des archives créées sur un Mac sont ignorés.

Les **noms des entrées** sont renseignés à partir de, dans cet ordre :

1. un fichier `names.txt` à la racine de l'archive : un nom par ligne, la première ligne pour le premier fichier `.md` dans
   l'ordre ci-dessus, et ainsi de suite (une ligne vide laisse ce fichier à la règle suivante ; les lignes en trop sont ignorées). Servez-vous-en pour nommer
   de nombreux fichiers d'un coup, par exemple à partir d'un script ;
2. le premier titre du fichier (`# Chapter 1` donne *Chapter 1*) ;
3. le nom du fichier sans `.md`.

Le tableau de la fenêtre montre le résultat, et vous pouvez remplacer n'importe quel nom en tapant dessus.

L'import affiche ensuite sa progression. **Arrêter** l'interrompt après l'entrée en cours d'enregistrement : le lorebook conserve les entrées déjà
importées (l'import n'est pas annulé), et un message indique combien de fichiers ont été importés.

Les entrées sont importées **désactivées** : elles n'ont pas de filtre, donc activées elles seraient envoyées avec chaque requête, ce qui,
pour un livre entier de chapitres, n'est guère souhaitable. Activez celles dont vous avez besoin, avec un filtre ou des [tags](entries.md#tags) -
**Modification en masse** est le moyen rapide de le faire pour de nombreuses entrées.

Pour placer les mêmes fichiers dans une histoire sous forme de parties, voir [Importer dans le livre](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## Importer un world info SillyTavern

1. Cliquez sur le bouton **importer** et choisissez **Importer depuis SillyTavern**.
2. Téléversez le fichier de world info (`.json`) exporté depuis SillyTavern.
3. Dans **Renommer des noms**, ajoutez les noms que vous souhaitez changer, le cas échéant (voir ci-dessous), puis cliquez sur **Importer**.

Marginalia crée un nouveau lorebook nommé d'après le world info (ou d'après le fichier) et convertit chaque entrée :

| SillyTavern | Marginalia |
|---|---|
| Titre / mémo (`comment`) | *Nom de l'entrée* (la première clé quand il n'y a pas de titre) |
| Contenu | *Contenu* - les macros comme `{%{{{user}}}%}` et `{%{{{char}}}%}` continuent de fonctionner, voir [macros](../templates/macros.md) |
| Ordre | *Ordre* |
| Désactivé | *Activé* décoché |
| Constante (🔵), ou pas de clés | toujours active (aucun filtre) |
| Clés principales, clés secondaires facultatives avec leur logique | un filtre, voir ci-dessous |
| Sensible à la casse, mots entiers uniquement | intégré au filtre |
| Position *avant / après la définition du personnage*, *exemples de messages* | *Dans le bloc de lore* |
| Position *note de l'auteur* (haut / bas), *à la profondeur* | *Avant le prompt utilisateur* |
| Filtre de personnage | tags (ou tags négatifs pour *exclure*), par nom de personnage et par tag |

**Les clés deviennent des filtres.** Une clé simple et ordinaire devient un filtre *Texte* (`dragon`). Tout le reste - plusieurs clés,
clés secondaires (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), clés écrites sous la forme `/regex/`, correspondance sensible à la casse ou sur mots entiers -
devient un seul filtre *Expression régulière* qui fait la même chose. Par exemple, les clés `dragon`, `wyrm` avec la clé secondaire
`fire` (*AND ANY*) deviennent :

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

Vous n'avez pas besoin de lire ces expressions ; ne les modifiez que si vous connaissez les expressions régulières.

<a id="renaming-characters"></a>

### Renommer des personnages

Un world info écrit pour l'histoire de quelqu'un d'autre met souvent les bons personnages sous les mauvais noms. La fenêtre **Renommer des noms**
qui s'ouvre après le téléversement les change pendant l'import. Chaque ligne contient un ancien nom et son nouveau nom : choisissez l'ancien
nom dans la liste (les titres, les clés et les noms de personnages trouvés dans le fichier) ou saisissez-le, puis saisissez le nouveau nom.
**Ajouter un renommage** ajoute une ligne, la croix en supprime une. <kbd>Enter</kbd> dans un champ lance l'import.

Un ancien nom est remplacé partout où il apparaît comme mot entier, quelle que soit la casse : `Alice`, `alice` et `Alice's` deviennent le nouveau
nom, `Malice` reste inchangé, et `ALICE` devient le nouveau nom en majuscules. Les renommages modifient le nom du lorebook ainsi que les
noms, les clés (y compris à l'intérieur des clés `/regex/`), les contenus et les filtres de personnage des entrées. Tous les renommages sont effectués en une seule fois,
de sorte que deux personnages peuvent échanger leurs noms.

Quand **Informer le modèle des renommages** est coché (par défaut), le lorebook reçoit une entrée supplémentaire pour chaque renommage, nommée
comme `Alice → Beatrice`, qui indique que Beatrice s'appelait Alice auparavant et que la mention d'Alice désigne Beatrice. Son
filtre est constitué des deux noms (*Mots-clés (n'importe lequel)*), si bien qu'elle intervient dès que l'un des deux noms figure dans la requête, par exemple quand
des parties plus anciennes de l'histoire utilisent encore l'ancien nom ou que le modèle connaît le personnage à partir de l'original. Supprimez ces
entrées dès que plus rien n'utilise l'ancien nom.

Laissez la liste vide pour importer le fichier tel quel.

<a id="what-works-differently"></a>

### Ce qui fonctionne différemment

Les paramètres de SillyTavern qui n'ont pas d'équivalent dans Marginalia sont listés dans la **Note** de l'entrée, par exemple
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Il s'agit de :

- la probabilité, les groupes d'inclusion, sticky, cooldown et delay - l'entrée est simplement active chaque fois qu'elle correspond ;
- l'insertion *à la profondeur* - l'entrée est placée avant le prompt utilisateur à la place.

La plus grande différence tient à **ce à quoi les clés sont comparées**. SillyTavern analyse la conversation récente. Marginalia compare les clés à
la [requête pour la partie en cours d'écriture](entries.md#filters) - sa scène, ses personnages et ses instructions - et une entrée importée
commence exactement ainsi (son **Activation Context** est *Instructions*) : une entrée que SillyTavern activait parce
qu'un nom était apparu dans les derniers messages n'est donc activée dans Marginalia que si vous mentionnez ce nom dans le tour. Pour obtenir ce que
fait SillyTavern, réglez l'**Activation Context** de l'entrée sur *Instructions et parties de l'histoire* et **Parties** sur
le nombre des parties les plus récentes à examiner, voir [Examiner l'histoire](entries.md#looking-into-the-story). L'activation récursive (des entrées qui en activent d'autres)
n'est pas non plus configurée par l'import : activez-la avec la **scan depth** du lorebook, voir
[Entrées amenées par d'autres entrées](entries.md#entries-brought-in-by-other-entries).

Après l'import, passez les entrées en revue et décidez lesquelles doivent être toujours actives, lesquelles gardent leurs filtres, et
lesquelles sont mieux gérées avec des [tags](entries.md#tags).
