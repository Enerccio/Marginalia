---
label: Gérer les livres
order: 100
---

# Gérer les livres
<a id="the-book-list"></a>

## La liste des livres

L'onglet **Books** affiche la liste de vos livres. Ceux des autres utilisateurs n'y figurent pas. La liste montre un [dossier](folders.md) à la fois, avec les dossiers du dossier courant au-dessus de ses livres ; au niveau supérieur, si aucun dossier n'a été créé, il s'agit simplement de tous vos livres.

![L'onglet Books](../../images/books.png)

| Colonne | |
|---|---|
| **Name** | Le nom du livre. |
| **Tags** | Les étiquettes du livre. |
| **Created** | La date de création du livre. |
| **Last Modified** | La date de la dernière modification du livre. |

La liste est triée selon *Last Modified*, du plus récent au plus ancien. Cliquez sur l'en-tête d'une colonne pour trier selon celle-ci ; quand plusieurs colonnes sont triées, la liste suit l'ensemble de ces tris, dans l'ordre.

La ligne située sous les en-têtes filtre la liste :

- **Name** - les livres dont le nom *commence* par le texte saisi. Utilisez `*` comme caractère générique : `*dragon` trouve tous les livres dont le nom contient « dragon », à n'importe quel endroit.
- **Tags** - les livres qui portent *toutes* les étiquettes sélectionnées.

Le bouton d'actualisation, au bout de la ligne de filtre, recharge la liste.

Chaque ligne comporte des boutons : l'étoile fait du livre un [favori](folders.md#favorites), le stylo l'ouvre, **Move to folder** le range dans un [dossier](folders.md), le bouton de clonage en fait une copie et la corbeille le supprime. L'en-tête propose **New folder**, le menu **Manage** (**Organise**, la fenêtre qui permet de [déplacer et copier](folders.md#organise) des livres et des dossiers, **Tag books**, **Statistics** et le sous-menu **Mass changes**) ainsi que **Import**, qui crée un livre à partir de fichiers que vous possédez (voir [Importer un livre](#importing-a-book)).

<a id="a-book-is-open-in-one-window"></a>

### Un livre n'est ouvert que dans une seule fenêtre

Un livre ne peut être ouvert que dans une fenêtre à la fois, y compris entre les onglets de votre navigateur, d'autres navigateurs et votre téléphone. Quand vous ouvrez un livre déjà ouvert ailleurs, Marginalia indique depuis quand et propose **Open here** : le livre s'ouvre alors ici et sa fenêtre à l'autre endroit se ferme, en indiquant pourquoi (si une partie est en cours de génération là-bas, la question le signale et **Open here** arrête la génération ; ce qui a déjà été écrit est conservé). **Cancel** le laisse là où il est. Quand vous vous connectez et que Marginalia rouvre le dernier livre que vous aviez ouvert, il ne le retire pas à une autre fenêtre : il le laisse fermé et vous indique où il se trouve. Une fenêtre située dans un onglet fermé ou sur un appareil éteint ne retient pas le livre : **Open here** le reprend immédiatement.

<a id="advanced-search"></a>

### Recherche avancée

**Search** (dans l'en-tête, à côté de **Manage** ; la loupe dans l'en-tête sur un téléphone) ouvre une fenêtre qui permet de trouver des livres selon davantage de critères que la ligne de filtre. Remplissez ce que vous voulez vérifier, laissez le reste vide, puis appuyez sur **Search** (ou sur Enter dans un champ de texte) :

| Champ | Trouve les livres... |
| ----- | -------------- |
| **Name** | dont le nom contient le texte (`*` est un caractère générique). |
| **Tags to include** | qui portent les étiquettes : *All of the tags* (toutes) ou *Any of the tags* (au moins une), selon votre choix à côté du champ. |
| **Tags to exclude** | qui ne portent pas les étiquettes : avec *Any of the tags*, un livre qui en porte au moins une est écarté ; avec *All of the tags*, seul un livre qui les porte toutes l'est. |
| **Created from / to**, **Modified from / to** | créés ou modifiés pour la dernière fois dans l'intervalle ; le jour d'une date *to* est inclus. |
| **Number of parts from / to** | qui comptent ce nombre de parties, toutes branches confondues (les parties à la corbeille ne sont pas comptées). |
| **Text** | dont une partie contient tous les mots du texte. Les mots, `"phrases"` et `*` fonctionnent comme dans [la recherche dans l'histoire](story-editor.md#searching-the-story). |
| **Include versions** | désactivé (par défaut) : seul le texte actuel des parties est examiné ; activé : un livre est aussi trouvé quand une version antérieure d'une de ses parties contient les mots, voir [Historique des versions](version-history.md#searching-the-old-text). |
| **Search in all branches** | désactivé (par défaut) : le texte n'est cherché que dans la branche où se trouve le livre (l'histoire telle que vous la voyez en ouvrant le livre) ; activé : dans les parties de toutes les branches. |

Un livre doit satisfaire à tous les critères que vous avez remplis. Les livres trouvés sont listés en dessous avec leurs étiquettes, le dernier modifié en premier ; un clic sur l'en-tête d'une colonne les trie. Le bouton en forme de dossier ouvre un livre (dans sa fenêtre, au-dessus de la recherche : en fermant le livre, vous revenez donc aux résultats). **Clear** vide les champs.

![La recherche avancée de livres](../../images/book-search-advanced.png)

<a id="cloning-a-book"></a>

### Cloner un livre

Le bouton de clonage demande le **Name** du nouveau livre (par défaut, le nom de l'original suivi de *(Copy)*) et propose la case à cocher **Only current branch**, cochée par défaut. Le nouveau livre est un livre distinct qui reçoit :

![Cloner un livre](../../images/book-clone.png)

- les réglages du livre (description, langue, prompts, point de vue, temps, style, réglages de sauvegarde), les données que les extensions conservent dans le livre, et les étiquettes ;
- le même **Model**, le même **Protocol** et le même **lorebook**. Le lorebook est *lié*, et non copié : une modification de celui-ci apparaît dans les deux livres ;
- l'histoire, avec sa propre copie des parties, de leurs résumés et de leurs images. Avec **Only current branch**, seules les parties allant du début à la fin de la [branche active](branches-and-story-tree.md) sont copiées ; sans cette option, toutes les branches le sont.

Le clone commence son propre [historique des versions](version-history.md#backups-copies-and-the-trash) (une version par partie) ; l'historique de l'original n'est pas copié.

Le clone n'est pas publié, même si l'original l'est. L'original n'est pas modifié. Le clone est placé dans le même [dossier](folders.md) que l'original.

<a id="tagging-many-books-at-once"></a>

### Étiqueter plusieurs livres à la fois

**Tag books** (dans le menu **Manage** de l'en-tête) ouvre une fenêtre qui permet d'ajouter une étiquette à de nombreux livres, ou de la leur retirer, sans ouvrir chacun d'eux. Choisissez le **Tag** (ou saisissez-en un nouveau et appuyez sur Enter) : la liste affiche alors tous les livres avec leurs étiquettes ; ceux qui portent l'étiquette choisie viennent en premier et la montrent en surbrillance. Chaque ligne comporte un bouton **+** qui applique l'étiquette à ce livre et un bouton **-** qui la retire. Pour faire de même avec plusieurs livres, cochez leurs cases (la case de l'en-tête les coche tous) et utilisez **Apply the tag to the checked** ou **Remove the tag from the checked** en bas de la fenêtre. Un livre sur lequel travaille un agent est grisé : il est verrouillé, et ne peut donc être ni coché ni modifié tant que l'exécution n'est pas mise en pause ou arrêtée. La même fenêtre permet d'étiqueter les [lorebooks et leurs entrées](../lorebooks/lorebooks.md#tagging-many-at-once).

![Étiqueter des livres](../../images/multi-tag-books.png)

<a id="changing-the-model-and-protocol-of-many-books"></a>

### Changer le modèle et le protocole de plusieurs livres

Le sous-menu **Mass changes** du menu **Manage** contient l'élément **Mass Change Model/Protocol**. Il ouvre une fenêtre qui permet d'attribuer un **Model** et/ou un **Protocol** à de nombreux livres sans ouvrir chacun d'eux. Laissez une zone vide (elle affiche *Do not replace*) et cet aspect des livres reste inchangé : choisissez seulement un modèle pour changer les modèles et conserver les protocoles. Le tableau liste par nom les livres du [dossier](folders.md) courant, avec leur modèle et leur protocole actuels ; **Include subfolders** ajoute les livres situés dans ses sous-dossiers. Saisissez du texte dans le filtre situé sous **Name** pour réduire la liste, cochez les livres à modifier (la case de l'en-tête coche tous les livres affichés) et appuyez sur **Replace and exit**. Les livres masqués par le filtre sont décochés : seul ce que vous voyez est donc modifié. Un livre sur lequel travaille un agent est grisé : il est verrouillé, et ne peut donc être ni coché ni modifié tant que l'exécution n'est pas mise en pause ou arrêtée.

![Changer le modèle et le protocole de plusieurs livres](../../images/mass-change-model-protocol.png)

L'élément **Mass Change Language** du même menu fonctionne de la même manière pour la **Language** des livres : choisissez la langue, filtrez et cochez les livres, puis appuyez sur **Replace and exit**. Le tableau montre la langue actuelle de chaque livre, y compris celle qu'il hérite de ses dossiers (voir [Langue](folders.md#language)).

![Changer la langue de plusieurs livres](../../images/mass-change-language.png)

L'élément **Mass Change Only in the Extended API** règle la case [Only in the extended API](#the-about-tab) sur de nombreux livres : cochez-la pour que les livres n'apparaissent pas dans la liste des livres de l'[API HTTP](../account.md#api-keys), décochez-la pour qu'ils y figurent de nouveau, puis filtrez et cochez les livres et appuyez sur **Replace and exit**. Le tableau montre le réglage actuel de chaque livre.

<a id="renaming-many-books"></a>

### Renommer plusieurs livres

L'élément **Mass Rename** renomme en une seule fois les livres cochés. Choisissez la méthode :

| Méthode | Effet |
|---|---|
| **Add prefix** | Place le **Text to add** avant le nom. |
| **Add postfix** | Place le **Text to add** après le nom. |
| **Find and replace** | Remplace chaque occurrence de **Find** dans le nom par **Replace with** (un champ vide la supprime). Le texte est pris tel quel, et non comme un motif ; **Case sensitive** est désactivé par défaut. |
| **Number the books** | Numérote les livres : le **Name pattern** est le nouveau nom, avec `{name}` pour le nom actuel et `{n}` pour le numéro, par exemple `{name} {n}`, `{n}. {name}` ou `Chapter {n}`. Le premier livre coché reçoit la valeur de **Start at**, chacun des suivants la valeur précédente augmentée de **Step**, et **Digits** complète le numéro avec des zéros (`007`). |

![Numéroter les livres de tous les dossiers](../../images/mass-rename.png)

La colonne **New name** montre, pendant que vous tapez, ce que deviendrait le nom de chaque livre coché : vérifiez-la avant d'appuyer sur **Rename**. La numérotation compte les livres cochés dans l'ordre de la liste (par nom). Les espaces au début et à la fin du nouveau nom sont supprimées. Rien n'est renommé, et la fenêtre reste ouverte, s'il manque un texte, si le motif ne contient pas `{n}`, si aucun nom ne changeait ou si un nom se retrouvait vide. Le filtrage, **Include subfolders** et les livres verrouillés fonctionnent comme pour les autres modifications en masse.

**Tag books** et l'élément **Tag folders** agissent de la même manière sur les livres, ou sur les dossiers, du dossier courant.
<a id="creating-a-book"></a>

## Créer un livre

1. Cliquez sur **Add Book**.
2. Saisissez le nom et confirmez.

Le nouveau livre est placé dans le [dossier](folders.md) affiché par la liste, tout comme les livres que vous importez. Il s'ouvre aussitôt. Il démarre avec votre **Default Model** et votre **Default Protocol** de l'onglet *Settings*
(voir [Compte et réglages](../account.md)), si vous les avez définis ; sinon, choisissez-les dans l'onglet *About* avant
de lancer une génération.

<a id="importing-a-book"></a>

### Importer un livre

**Import**, dans l'en-tête de la liste (le bouton en forme de fichier sur un téléphone), ouvre une fenêtre unique pour tout ce qui peut servir à créer un nouveau livre.
Choisissez la **Source** ; le texte, les fichiers acceptés et les options sous le nom s'adaptent à ce choix :

| Source | Fichier à envoyer | Options |
|---|---|---|
| **Import from archive** | un `.zip` de fichiers `.md`, une partie par fichier, voir [Importer dans le livre](story-editor.md#importing-into-the-book) | aucune |
| **Import from SillyTavern** | un ou plusieurs chats `.jsonl`, voir [ci-dessous](#importing-from-sillytavern) | fusionner les messages de l'utilisateur et de l'assistant |
| **Import from LM Studio** | une ou plusieurs conversations, voir [ci-dessous](#importing-from-lm-studio) | fusionner les messages de l'utilisateur et de l'assistant |
| **Import from a document** | un manuscrit en un seul fichier (Word, LibreOffice, RTF, Markdown, texte brut, EPUB), voir [ci-dessous](#importing-a-finished-manuscript) | mots par partie, niveau de titre des chapitres |
| **Import from an Obsidian vault** | le `.zip` d'un coffre, voir [ci-dessous](#from-an-obsidian-vault-or-a-scrivener-project) | les mêmes |
| **Import from a Scrivener project** | le `.zip` d'un projet `.scriv`, voir [ci-dessous](#from-an-obsidian-vault-or-a-scrivener-project) | les mêmes |

Envoyez le fichier, donnez un nom au livre (il est rempli à partir du fichier, du titre d'un document ou du personnage d'un chat ; le livre est
nommé *New book* si vous laissez le champ vide) et cliquez sur **Import**. Une fenêtre de progression avec **Stop** montre les parties en cours d'enregistrement ;
si vous arrêtez, ce qui a déjà été enregistré est conservé. Un fichier que la source ne peut pas lire est refusé avec un avertissement, les autres fichiers envoyés restent.

La même fenêtre, ouverte depuis le menu des réglages (⚙) d'un livre, ajoute les parties à ce livre à l'endroit que vous choisissez, voir
[Importer dans le livre](story-editor.md#importing-into-the-book).

![Les sources de la fenêtre d'importation](../../images/import-source.png)

![Importation d'un zip de fichiers texte comme nouveau livre](../../images/archive-upload.png)

<a id="importing-a-finished-manuscript"></a>

### Importer un manuscrit terminé

Pour un brouillon qui existe déjà, choisissez **Import from a document** et envoyez le fichier : un `.docx` (Word), `.odt` (LibreOffice,
OpenOffice), `.rtf` (Rich Text, issu de WordPad, TextEdit ou de tout autre programme), `.md` (un seul fichier Markdown), `.txt` (texte brut) ou `.epub` (un livre numérique). Le texte devient les parties d'un nouveau livre, entièrement marqué comme écrit par vous (l'importation n'est pas comptée comme de l'écriture dans les
[statistiques](statistics.md) et l'historique d'une partie indique *Import from a document*).

- **Chapitres.** Un paragraphe en style *Heading* (un titre `#` dans un fichier Markdown) commence un chapitre, et chaque chapitre débute par son titre (le premier
  titre d'une partie est son titre de chapitre, comme dans l'[exportation](export.md)). **Chapters start at heading level** indique de quels titres
  il s'agit : le niveau que vous choisissez et ceux au-dessus (le niveau le plus élevé présent dans le document est choisi au départ) ; les titres
  plus profonds restent dans le texte comme titres de moindre importance. Un document sans titres forme un seul chapitre. Le *Title* du document n'est pas
  importé comme texte, il donne son nom au livre (dans un fichier Markdown, le `title:` d'un en-tête au début, ou un unique titre `#` placé avant
  des chapitres `##`). Un fichier de texte brut n'a pas de titres : une ligne isolée qui dit `Chapter 12`, `Part IV: The Return`,
  `Book two` ou `Prologue` (ou encore `Epilogue`, `Interlude`, `Preface`, `Foreword`, `Afterword`) commence donc un chapitre ; le choix du niveau
  de titre est alors inutile.
- **Words per part.** Le texte est découpé entre les paragraphes en parties d'environ ce nombre de mots (1000 au départ), à la limite de
  paragraphe la plus proche de ce nombre. Une partie ne contient jamais la fin d'un chapitre et le début du suivant, et un chapitre n'est pas découpé
  pour rien : ce qui resterait à la fin d'un chapitre, s'il y a moins de la moitié de ce nombre, reste avec la partie précédente,
  si bien qu'un chapitre allant jusqu'à une fois et demie ce nombre forme une seule partie. Un paragraphe plus long que ce nombre n'est pas coupé.
- Une ligne sous le nom indique combien de chapitres, de mots et de parties l'importation produira ; elle change à mesure que vous modifiez les options.
- **Paragraphes d'un fichier texte.** Les lignes vides séparent les paragraphes et les lignes d'un même paragraphe sont réunies (un texte renvoyé à la ligne à une
  certaine colonne devient un seul paragraphe) ; un fichier sans lignes vides a un paragraphe par ligne. Un fichier Markdown est conservé tel qu'il est
  écrit, découpé aux lignes vides, aux titres et aux blocs de code ; un texte en Windows-1252 au lieu d'UTF-8 est lu également.
- **Mise en forme.** L'italique et le gras sont conservés (en Markdown `*italic*`, `**bold**`) ; le reste de la mise en forme (polices, tailles,
  alignement), les images, les en-têtes et pieds de page, les notes de bas de page, les commentaires et le texte supprimé du suivi des modifications ne sont pas importés. Les tableaux sont
  lus cellule par cellule.

![Importation d'un document Word, découpé en parties d'environ 500 mots](../../images/document-import.png)

Un ancien fichier `.doc` doit d'abord être enregistré au format `.docx`, `.odt` ou `.rtf`.

**Un EPUB** est lu page par page, dans son ordre de lecture. Les titres des pages (`h1` à `h6`) sont les chapitres ; une page sans
titre que la table des matières du livre numérique nomme reçoit ce nom comme titre. La couverture, la table des matières, les notes de bas de page et
les lectures du texte ruby sont laissées de côté, et le titre du livre numérique donne son nom au livre. Un livre protégé par DRM ne peut pas être lu.

<a id="from-an-obsidian-vault-or-a-scrivener-project"></a>

#### Depuis un coffre Obsidian ou un projet Scrivener

Les deux sont des dossiers : compressez donc d'abord le dossier en zip (sur un Mac, **Compresser** dans le Finder ; le `.scriv` de Scrivener est lui aussi un dossier) et envoyez le `.zip`. Les options sont les
mêmes que pour un document.

- **Coffre Obsidian.** Chaque note (`.md`) est un chapitre qui porte le nom de la note (ou le `title:` de son en-tête), dans l'ordre des chemins, les nombres étant
  comptés comme des nombres (`Chapter 2` avant `Chapter 10`). Un dossier est une partie placée au-dessus de ses notes, et les titres à l'intérieur d'une note sont sous celui
  de la note. Les liens `[[Note|text]]` deviennent leur texte ; les contenus intégrés (`[[file]]` précédé d'un `!`), les commentaires `%%...%%`, les identifiants de blocs et le marqueur d'un encadré (callout) sont retirés ; un
  surlignage `==text==` devient du texte simple. Les dossiers cachés (`.obsidian`, `.trash`), les pièces jointes et les notes sans texte sont ignorés. Si le
  coffre contient des notes qui ne font pas partie de l'histoire, supprimez-les avant de le compresser.
- **Projet Scrivener.** C'est le manuscrit (le dossier *Draft* du classeur, Scrivener 2 et 3) qui est importé, pas les recherches, la corbeille ni les documents
  qui ne sont pas *included in compile*. Un dossier, ou un document qui contient d'autres documents, est un titre (sa profondeur dans le classeur est son
  niveau, son intitulé le texte) ; les documents qui constituent tout le contenu d'un dossier sont ses scènes, l'une après l'autre avec une séparation de scène
  entre elles (leurs intitulés ne sont pas utilisés). Un document placé directement dans le manuscrit ou dans un dossier d'autres dossiers est un chapitre avec son intitulé. Le
  nom du projet donne son nom au livre.

Quelle que soit la source, le nouveau livre s'ouvre une fois l'importation terminée (même si vous l'avez arrêtée), et la fenêtre [**Import finished**](story-editor.md#after-an-import) propose de rédiger
les résumés des parties et de laisser un agent prendre les notes de lore.

<a id="importing-from-sillytavern"></a>

### Importer depuis SillyTavern

Pour poursuivre un jeu de rôle ou une histoire commencés dans [SillyTavern](https://github.com/SillyTavern/SillyTavern), utilisez
**Import → Import from SillyTavern**. Dans SillyTavern, exportez le chat
(*Manage chat files*, ou prenez les fichiers `.jsonl` dans `data/<user>/chats/<character>/`), puis :

1. Envoyez **un ou plusieurs** chats `.jsonl`. Un fichier qui n'est pas un chat SillyTavern est refusé, les autres restent.
2. Donnez un nom au livre (il est rempli à partir du personnage du premier chat).
3. Cochez **Merge user and assistant messages into one part** si vous voulez une partie par tour : le message de l'utilisateur
   (plusieurs messages à la suite sont réunis avec une ligne vide) devient les *instructions* de la partie et la réponse qui le suit
   son texte. Sans cette option, chaque message est une partie à lui seul, avec son texte comme texte de la partie, et le livre se lit comme
   le chat.
4. Cliquez sur **Import**. Une fenêtre de progression avec **Stop** montre les parties en cours d'enregistrement ; si vous arrêtez, ce qui a déjà été enregistré est conservé.

![Importation d'un chat SillyTavern](../../images/sillytavern-import.png)

SillyTavern copie le chat quand vous créez une *branch* ou un *checkpoint* : les chats d'une même histoire ont donc le même
début. Envoyez-les ensemble et Marginalia repère les messages communs et les enregistre une seule fois : les chats deviennent les
branches d'un seul arbre, que vous pouvez parcourir dans la [vue en arbre](story-editor.md). Les *swipes* (réponses alternatives) d'un message deviennent des parties sœurs, et le livre s'ouvre à la fin du chat écrit en dernier (d'après la date de son
dernier message). Les chats qui ne commencent pas par le même message deviennent des premières parties distinctes. Les messages masqués (système) sont
ignorés, de même que les swipes vides. Le raisonnement et le nom du modèle d'une réponse sont conservés avec la partie.

<a id="importing-from-lm-studio"></a>

### Importer depuis LM Studio

Pour poursuivre une conversation que vous avez eue dans [LM Studio](https://lmstudio.ai), utilisez **Import → Import from LM Studio**.
LM Studio conserve chaque conversation dans un fichier `<number>.conversation.json` du dossier `.lmstudio/conversations` de votre dossier personnel (sous Windows,
`%USERPROFILE%\.lmstudio\conversations`). Cela fonctionne comme [Importer depuis SillyTavern](#importing-from-sillytavern) :

1. Envoyez **une ou plusieurs** conversations. Un fichier qui n'est pas une conversation de LM Studio est refusé, les autres restent.
2. Donnez un nom au livre (il est rempli avec le nom de la conversation, ou avec le nom du fichier si elle n'en a pas).
3. Cochez **Merge user and assistant messages into one part** pour obtenir une partie par tour (votre message constitue les *instructions* de la partie), ou laissez
   l'option décochée pour que chaque message soit une partie à lui seul.
4. Cliquez sur **Import**.

![La fenêtre d'importation depuis LM Studio avec une conversation envoyée](../../images/lmstudio-import.png)

Les versions d'un message que LM Studio conserve (les réponses que vous avez régénérées, le texte que vous avez modifié) deviennent des parties sœurs, et la version qui était
affichée est celle sur laquelle le livre s'ouvre ; les conversations qui ont le même début sont réunies en un seul arbre. La réflexion d'un modèle de raisonnement est conservée
comme raisonnement de la partie, avec le nom du modèle. Le prompt système de la conversation, les appels d'outils et les fichiers joints ne sont pas
importés.

Pour créer un livre à partir d'un fichier de sauvegarde, utilisez **Import Backup as New Book** dans l'onglet *Settings*, voir
[Sauvegardes de livres](backups.md#importing-a-backup-as-a-new-book).
<a id="the-about-tab"></a>

## L'onglet À propos

![L'onglet À propos d'un livre](../../images/book-about.png)

| Champ | |
|---|---|
| **Nom** | Le nom du livre. |
| **Tags** | Des tags pour trier vos livres et pour l'activation des [lorebooks](../lorebooks/entries.md). Tapez pour choisir un tag existant ou en créer un nouveau. |
| **Description** | Le sujet du livre. Disponible pour les modèles de prompt en tant que description du livre. |
| **Langue** | La langue dans laquelle le livre est écrit. Elle sert à la césure automatique du texte dans le style de lecture « livre » et dans la [visionneuse](publishing.md) ; elle ne change pas ce que le modèle écrit. Un champ vide signifie *hériter* : la langue du [dossier](folders.md#language) le plus proche au-dessus du livre qui en définit une, sinon l'anglais ; la case indique alors laquelle et d'où elle vient. |
| **Model** | Le [fournisseur d'inférence](../inference-providers.md) qui écrit ce livre. |
| **Protocols** | Le [protocole](../protocols.md) avec les paramètres de génération. |
| **Versions conservées par partie** | Le nombre de versions antérieures du texte d'une partie que conserve l'[historique](version-history.md). Un champ vide signifie *hériter* : le nombre grisé dans la case est la limite qui s'applique, et la ligne en dessous indique quel dossier, vos réglages ou l'administrateur la définit. **0** ne conserve aucun historique. |
| **Publié** | Permet aux autres utilisateurs de lire le livre, voir [Publication et visionneuse](publishing.md). Une fois la case cochée, le lien de lecture du livre (`<address of Marginalia>/view/<book ID>`) s'affiche sous celle-ci ; copiez-le et envoyez-le aux lecteurs. |
| **Montrer les images aux lecteurs** | Coché par défaut. Les lecteurs d'un livre publié voient les images de ses parties ; décochez la case pour ne leur montrer que le texte. Vous voyez toujours vos propres images. |
| **Uniquement dans l'API étendue** | Décoché par défaut. Les programmes qui utilisent l'[API HTTP](../account.md#api-keys) ne voient le livre dans leur liste de livres que lorsqu'ils demandent tous les livres ; ils peuvent tout de même travailler dessus à partir de son uuid. Pour les livres qu'un script ne devrait pas prendre par défaut, comme des brouillons ou des livres archivés. |

Les modifications sont enregistrées au fil de la saisie.

Vous trouverez ci-dessous des compteurs en lecture seule :

| | |
|---|---|
| **Nombre total de mots**, **Nombre total de tokens** | Toutes les parties du livre, dans toutes les branches. |
| **Mots de la branche active**, **Tokens de la branche active** | Uniquement les parties de la [branche active](branches-and-story-tree.md). |
| **Paternité de la branche** | Appuyez sur **Calculer** : quel pourcentage des mots de la branche active vous avez écrit et quel pourcentage un modèle a généré, ainsi que le nombre de mots. Le calcul se fait à partir de l'[historique des versions](version-history.md) de chaque partie ; il prend donc un certain temps sur un long livre, et une partie dont l'historique est désactivé est comparée au texte que le modèle a généré en premier. Voir [Mise en évidence du texte généré](story-editor.md#highlighting-generated-text). |

Un livre a besoin d'un modèle et d'un protocole pour générer. Sans eux, la génération s'arrête avec le message *Book is missing model.* ou
*Book is missing protocol.*

<a id="deleting-a-book"></a>

## Supprimer un livre

Cliquez sur le bouton de la corbeille dans la liste des livres et confirmez. Le livre disparaît de votre liste.

Un livre n'est pas supprimé tant que quelque chose travaille dessus : une partie en cours de génération, un lot de résumés, une traduction, une fenêtre de réécriture ou
d'annotation, ou le livre ouvert dans une autre fenêtre. Marginalia indique alors ce qui bloque (*This is in use: ...*) ; attendez que ce soit terminé ou
arrêtez-le, puis supprimez à nouveau. Il en va de même pour la restauration d'une [sauvegarde](backups.md) dans le livre pendant qu'une autre fenêtre ou une exécution travaille dessus.

Les livres supprimés ne sont pas retirés immédiatement de la base de données. Tant qu'un administrateur ne les a pas retirés, avec toutes leurs parties,
à l'aide du [Nettoyage](../administration/cleanup.md), vous pouvez récupérer le livre depuis l'onglet [Corbeille](../trash.md). Jusque-là, les données se trouvent encore dans les
[sauvegardes de la base de données](../administration/database-backups.md). Les [sauvegardes](backups.md) propres au livre sont des fichiers et restent
là où elles sont.
