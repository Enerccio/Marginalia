---
label: Exporter un livre
order: 55
---

# Exporter un livre

L'exportation transforme l'histoire en un fichier que vous pouvez lire, imprimer, envoyer ou publier ailleurs. Contrairement à une
[sauvegarde](backups.md), il ne contient que le texte, sous la forme d'un livre terminé.

Seule la [branche active](branches-and-story-tree.md) est exportée : les mêmes parties que celles affichées dans l'éditeur d'histoire. Pour exporter
une autre version de l'histoire, passez d'abord à cette branche.

<a id="exporting"></a>

## Comment exporter

1. Ouvrez le livre et allez dans l'onglet **Histoire**.
2. Ouvrez le menu des paramètres (⚙) dans la barre du bas et choisissez **Exporter l'histoire**.
3. Remplissez la boîte de dialogue et choisissez **Exporter**.
4. Marginalia rassemble les parties de la branche et écrit le fichier, ce qui prend un moment pour un long livre. Une barre
   de progression indique où en est l'opération.
5. Quand le fichier est prêt, une boîte de dialogue le propose au téléchargement. Choisissez le bouton **Télécharger** pour l'enregistrer.

![La boîte de dialogue Exporter l'histoire](../../images/export-dialog.png)

| Champ | |
|---|---|
| **Format** | Le type de fichier, voir ci-dessous. |
| **Style d'impression** | Seulement pour les formats qui ont des polices et des couleurs (HTML, Word, PDF, EPUB). L'apparence du texte, choisie parmi les styles *pour les exports* : l'application en fournit un pour chacun de ces formats, **Page HTML**, **Livre électronique (EPUB)**, **Livre PDF** et **Document Word**, qui correspondent à l'apparence que les exports ont toujours eue et sont sélectionnés automatiquement quand vous choisissez le format ; vous pouvez aussi créer les vôtres, voir [Styles d'impression](#print-styles). Le style que vous avez choisi pour le format dans [Settings → Exports](../account.md#exports) est celui qui est présélectionné. |
| **Nom du fichier** | Nom du fichier téléchargé, sans l'extension, que Marginalia ajoute. Reprend au départ le nom du livre. |
| **Titre du livre** | Le titre inscrit dans le fichier (page de titre et propriétés du fichier). Reprend au départ le nom du livre ; le modifier ne renomme pas le livre. |
| **Auteur** | Reprend au départ le nom complet de votre [compte](../account.md). Vide signifie aucun auteur. |
| **Depuis le message**, **Jusqu'au message** | Les parties à exporter. Les parties sont numérotées à partir de 1 dans l'ordre de l'histoire, les parties sans texte ne sont pas comptées. Laissez **Jusqu'au message** vide pour exporter jusqu'à la fin. |
| **Inclure une page de titre** | Fait commencer le fichier par une première page portant le titre et l'auteur. |
| **Inclure une déclaration d'auteur** | Termine le fichier par une courte déclaration indiquant qui a écrit les mots : combien de mots vous avez écrits et combien un modèle en a générés, en mots et en pourcentage, avec les modèles. Certains éditeurs et concours la demandent. Elle est calculée à partir de l'[historique des versions](version-history.md) des parties exportées (voir [Mise en évidence du texte généré](story-editor.md#highlighting-generated-text)). Elle n'est pas proposée pour la discussion SillyTavern. La formulation est un modèle dans [Settings → Exports](../account.md#exports). |

![L'exportation terminée, prête à être téléchargée](../../images/export-download.png)

<a id="formats"></a>

## Les formats

| Format | |
|---|---|
| **Texte brut** (`.txt`) | Uniquement le texte, en UTF-8. La mise en forme comme l'*italique* est supprimée, les paragraphes sont séparés par une ligne vide. |
| **Markdown** (`.md`) | Le texte tel qu'il est écrit dans l'histoire, pour des éditeurs comme Obsidian ou Typora, un site statique ou un dépôt. Les mises en relief, les titres, les citations, les listes, les blocs de code et les séparations de scène restent en Markdown. Le HTML brut présent dans le texte est conservé tel que saisi, c'est le lecteur Markdown qui décide de l'afficher ou non. |
| **HTML** (`.html`) | Une seule page avec un style de livre intégré, qui a donc la même apparence dans tous les navigateurs. Elle peut être imprimée et n'a aucun fichier externe. |
| **Document Word** (`.docx`) | S'ouvre dans Word, LibreOffice et les programmes similaires. Texte justifié, avec le titre et l'auteur renseignés dans les propriétés du fichier. |
| **PDF** (`.pdf`) | Des pages A5 avec des polices intégrées qui couvrent les textes latins, grecs et cyrilliques, ainsi qu'une police japonaise fournie (Noto Sans JP) pour les kana, les kanji et la ponctuation japonaise. Un texte dans une autre écriture (caractères propres au chinois, coréen, arabe) n'est pas dessiné : le PDF n'a pas de police pour lui. |
| **EPUB** (`.epub`) | Un livre électronique pour les liseuses et les applications de lecture. Les longs livres sont découpés en plusieurs fichiers à l'intérieur de l'EPUB pour que les liseuses restent rapides. |
| **HTML pour Archive of Our Own** (`.html`) | Pour publier sur AO3, voir [ci-dessous](#for-other-tools). |
| **Markdown avec en-tête (front matter)** (`.md`) | Pour les générateurs de sites statiques, voir [ci-dessous](#for-other-tools). |
| **Discussion SillyTavern** (`.jsonl`) | L'histoire sous forme de discussion, voir [ci-dessous](#for-other-tools). |
| **Coffre Obsidian** (`.zip`) | Les chapitres et le lorebook sous forme de notes liées, voir [ci-dessous](#for-other-tools). |
| **LaTeX** (`.zip`) | Un projet LaTeX du livre (`main.tex` et les images), voir [ci-dessous](#for-other-tools). |

Le texte des parties est en Markdown. Les mises en relief, les titres, les citations, les listes, les blocs de code et les séparations de scène (`---`) sont conservés dans
tous les formats capables de les afficher. Le HTML brut présent dans le texte est affiché comme du texte, jamais exécuté.

<a id="footnotes"></a>

## Les notes de bas de page

Une note de bas de page s'écrit dans le texte d'une partie avec `[^1]` à l'endroit de l'appel de note et `[^1]: the note` sur une ligne à part (l'étiquette peut être n'importe quel mot). Tous les formats les gèrent : **Markdown** conserve la syntaxe, **HTML**, **EPUB** et **HTML pour Archive of Our Own** placent un petit numéro en exposant qui renvoie aux notes situées sous le texte de la partie (AO3 reçoit le balisage simple que son éditeur conserve), le **texte brut** écrit l'appel de note sous la forme `[1]` et les notes sous forme de lignes commençant par `[1]` après le texte de la partie, ce qui correspond à l'apparence d'une note de fin. **Word** et **PDF** ont de véritables notes de bas de page : l'appel est un petit numéro en exposant, et la note se trouve au bas de la même page, en plus petits caractères (dans le PDF, sous un court filet, et les pages sont mises en page jusqu'à ce que chacune ait la place nécessaire à ses notes ; Word numérote et place lui-même les notes, elles suivent donc si vous modifiez le document). Les extensions peuvent aussi les utiliser : l'extension Conlang Translator écrit la version anglaise de chaque réplique en note de bas de page.

<a id="images"></a>

## Les images

Les [images](story-editor.md#images) des parties sont placées là où leur position l'indique (après le texte, sauf si vous avez choisi un autre
emplacement), avec leurs légendes, dans la largeur que vous leur avez donnée (un pourcentage de la largeur du texte ; sans largeur, l'image conserve
sa taille, réduite pour tenir dans la page). Tous les formats ne permettent pas de placer du texte à côté d'une image :

| Format | |
|---|---|
| **HTML**, **EPUB** | Intégrées (dans la page, ou comme fichiers du livre). Le texte contourne les images placées à gauche ou à droite ; une image au milieu se trouve entre deux colonnes de texte. Sur un écran étroit, elles passent au-dessus du texte, et un lecteur sans colonnes (certaines liseuses) affiche le premier texte, l'image puis le reste, les uns sous les autres. Les images voisines à un même emplacement sont alignées côte à côte. |
| **Document Word** | L'image contournée par le texte se trouve dans un petit tableau que Word place sur le côté ou au milieu, et Word dispose le texte autour (des deux côtés pour le milieu, ligne par ligne) ; la légende est sous l'image. Les images ayant une largeur et pouvant tenir côte à côte forment une ligne d'un tableau. |
| **PDF** | Le texte contourne les images placées sur le côté, la légende est dessinée sous l'image. Une image au milieu se trouve entre deux colonnes de texte aligné à gauche (un bloc qui ne tient pas à la fin d'une page commence sur la suivante). Les images ayant une largeur et pouvant tenir côte à côte forment une rangée. Une image trop haute pour le reste de la page passe à la page suivante. |
| **Markdown** | Intégrées dans le fichier sous forme d'images `![caption](data:...)` avec la légende en italique en dessous, il s'agit donc toujours d'un seul fichier. La position dans le texte est conservée ; la largeur et l'habillage par le texte ne le sont pas. Tous les lecteurs n'affichent pas les images intégrées (GitHub ne le fait pas), et un livre avec beaucoup d'images comporte des lignes très longues : ne joignez donc des images aux parties que si vous les voulez dans une exportation Markdown. |
| **Texte brut** | Signalées par `[Image]` ou `[Image: caption]` à leur place dans le texte. |
| **HTML pour Archive of Our Own** | Signalées par `[Image: caption]` : AO3 n'accepte les images que depuis des liens. |
| **Coffre Obsidian** | Enregistrées dans le dossier `Attachments` du coffre et intégrées à la note de leur chapitre, à leur place, avec la légende en italique. |
| **LaTeX** | Enregistrées dans le dossier `images` du projet et incluses dans le texte à leur place (une figure à la largeur de l'image, jamais plus large que le texte), avec la légende en dessous. Le texte ne les contourne pas. |
| **Discussion SillyTavern** | Omises, une discussion ne contient que du texte. |
<a id="for-other-tools"></a>

## Pour d'autres outils

Ces formats sont faits pour un outil qui les lit, pas pour la lecture. Ils n'ont pas le choix **Style d'impression**.

**HTML for Archive of Our Own.** AO3 demande le titre, l'auteur et les titres de chapitres dans des champs qui lui sont propres et supprime ce qu'il ne
connaît pas (les blocs de style, la page qui entoure le texte, les images qui ne sont pas des liens) : le fichier n'a donc pas de page de titre. Ouvrez-le dans un navigateur pour voir l'œuvre
telle qu'elle apparaîtra une fois collée. Chaque chapitre (une partie qui commence par un titre, avec les parties qui la suivent jusqu'au titre suivant) a son titre au-dessus de deux
commentaires, `BEGIN chapter N` et `END chapter N` : copiez ce qui se trouve entre eux dans l'éditeur HTML du chapitre sur AO3, et le titre dans son
champ de titre. Le texte est du HTML propre, sans retours à la ligne entre les balises, car AO3 transforme chaque retour à la ligne en un `<br>`.

**Markdown with front matter.** Le même Markdown que le format *Markdown*, mais le fichier commence par un bloc YAML (`title`, `author`, `lang`,
`date` de l'exportation) que lisent Jekyll, Hugo, Eleventy et les générateurs du même genre, à la place d'une page de titre ; **Inclure une page de titre** n'a aucun effet
sur lui. Le bloc est un modèle que vous pouvez modifier dans [Settings → Exports](../account.md#exports) (`{{title}}`, `{{author}}`, `{{language}}`,
`{{exportDate}}` ; le titre et l'auteur sont déjà échappés pour être placés entre guillemets doubles).

**SillyTavern chat.** Un fichier JSON Lines que lit l'importation de discussions de SillyTavern : le personnage porte le nom du livre et vous en êtes
l'auteur. Chaque partie de l'histoire est un message du personnage (le texte), et lorsque la partie a été écrite à partir d'instructions, celles-ci le précèdent sous la forme de
votre message. Le raisonnement du modèle, si la partie en a un, est conservé comme raisonnement du message. La page de titre ne s'applique pas.

**Obsidian vault.** Un ZIP contenant un dossier au nom du livre ; décompressez-le et ouvrez le dossier comme coffre. Il contient une note au nom du livre (le
front matter, la page de titre et les listes des chapitres et du lore), une note pour chaque chapitre dans `Chapters` (avec des liens vers les chapitres précédent et
suivant), une note pour chaque entrée activée du [lorebook](../lorebooks/index.md) du livre et de ses sous-lorebooks dans `Lore/<lorebook>` (les étiquettes
de l'entrée sont les étiquettes de la note, son commentaire est un encadré), et les images dans `Attachments`. Dans chaque note, la première mention du nom d'une
entrée (un nom d'au moins trois caractères, en mots entiers, tel qu'il est orthographié) est un lien vers sa note, de sorte que la vue graphique montre quelle entrée figure dans quel
chapitre. Une partie avec un titre commence un chapitre ; les parties qui précèdent le premier titre forment la note **Début** (ou **Histoire** quand le livre n'a aucun titre).
Le front matter et la page de titre sont des modèles que vous pouvez modifier dans [Settings → Exports](../account.md#exports).

**LaTeX.** Un ZIP contenant un dossier au nom du livre. `main.tex` est un `book` qui se compile avec `pdflatex`, `xelatex` ou `lualatex`, et les images des parties sont dans `images`. La page de titre est une `titlepage` construite à partir du
[modèle de page de titre](../account.md#exports). Le titre de plus haut niveau de l'histoire est un chapitre, le niveau suivant une section, et ainsi de suite ; ils ne sont pas
numérotés (c'est l'histoire qui nomme ses chapitres) mais ils figurent dans une table des matières. La mise en relief, les citations, les listes, les blocs de code et les séparations de scènes
deviennent ce qu'ils sont en LaTeX, les notes de bas de page sont de vraies notes de bas de page, les caractères qui ont un sens pour LaTeX sont écrits comme du texte, et la langue
du livre détermine la césure (`babel`) lorsqu'il s'agit d'une langue courante. Un livre contenant du texte japonais, chinois ou coréen a besoin de `xelatex` ou de `lualatex` (`pdflatex` s'arrête avec un message) : le fichier charge alors `xeCJK` ou
`luatexja`, et avec `xelatex` vous définissez une police qui possède vos caractères (la ligne à modifier est indiquée dans le commentaire au-dessus, par exemple
`\setCJKmainfont{Noto Serif CJK JP}`), sinon seule la police chinoise fournie avec `xeCJK` est utilisée. Envoyez le ZIP sur [Overleaf](https://www.overleaf.com) ou décompressez-le
et lancez `pdflatex main.tex` (deux fois, pour la table des matières). Le style d'impression ne s'applique pas : l'apparence est celle de la classe, modifiez-la dans le
préambule de `main.tex`.

<a id="print-styles"></a>

## Styles d'impression

L'exportation utilise les styles de texte de [Settings → Styles](../account.md#styles) marqués **For exports**. Les styles sont destinés soit aux livres
(l'histoire et le lecteur), soit aux exportations : le menu **Changer les styles du texte** et le lecteur n'affichent que les premiers, la fenêtre d'exportation que les
seconds. Les quatre styles intégrés correspondent à l'apparence des formats ; utilisez **Dupliquer** sur l'un d'eux (ou sur un style de livre, en cochant **For exports**) pour créer le vôtre, par
exemple le style Book sur papier. Le style est adapté au papier : les couleurs qui dépendent du thème de l'application (le texte clair du thème
sombre) deviennent les couleurs foncées prévues pour une page blanche.

| Format | Ce qu'apporte le style |
|---|---|
| **HTML** | Toute la feuille de style du style, y compris le **CSS personnalisé**, les **lettrines**, la largeur du texte et le fond ; la page de titre et la table des matières gardent l'apparence du format. |
| **EPUB** | La feuille de style du style, sans le CSS personnalisé (les liseuses ne le comprennent pas toutes ; certaines imposent aussi leurs propres polices et tailles). |
| **PDF** | La famille de police (avec empattements, sans empattements ou à chasse fixe parmi les polices incorporées, choisie d'après la liste de polices), la taille, l'interligne, l'alignement, l'espace entre les paragraphes, l'alinéa de première ligne, la **couleur de fond** de la page (la page entière, page de titre comprise), les couleurs du texte, de l'italique, du gras, des citations, des titres et de la séparation de scènes, l'alignement et la taille des titres, et le symbole de séparation de scènes. |
| **Document Word** | Comme pour le PDF, avec la police nommée dans le style (Word affiche la sienne quand elle manque sur l'ordinateur) au lieu des polices incorporées. Le fond est la couleur de la page : Word l'affiche à l'écran, mais ne l'imprime que si *Print background colors and images* est activé dans ses options d'impression. |

Les lettrines, le CSS personnalisé (PDF, Word, EPUB), les petites capitales des titres et la largeur du texte ne sont pas reproduits dans les fichiers PDF
et Word.

<a id="title-page-template"></a>

## Modèle de page de titre

La page de titre est écrite à partir d'un modèle, le même pour tous les formats. Modifiez-le dans [Settings → Exports](../account.md#exports) : le modèle est du Markdown
avec `{{title}}` (le titre du livre indiqué dans la fenêtre) et `{{author}}`, par exemple `## {{title}}` et une ligne `written by {{author}}`. Par défaut, on a le
titre sous forme de titre et l'auteur en italique.

Les mêmes modèles (la page de titre, le front matter, la déclaration sur la paternité de l'œuvre) peuvent être modifiés **pour un seul livre ou pour un dossier** : dans l'onglet *Prompts* du livre et dans la
fenêtre du dossier, **Paramètres des extensions** propose un panneau pour chaque format d'exportation, avec un champ pour chacun de ses modèles. La version propre au livre est utilisée en priorité, sinon celle du
dossier le plus proche au-dessus, sinon la vôtre dans *Settings → Exports*, sinon celle par défaut : une série peut ainsi avoir sa propre page de titre. Un champ vide est hérité, et indique d'où.
<a id="table-of-contents"></a>

## Table des matières

Lorsque le texte contient des chapitres, le fichier reçoit une table des matières après la page de titre. Un chapitre est une partie de
l'histoire qui contient un titre Markdown (une ligne commençant par `#`, par exemple `# Chapter 3: The Harbour`) : c'est la même règle que celle qu'utilise le
plugin [Chapter Marker](../extensions/chapter-marker.md) dans la barre latérale de l'histoire. Le premier titre d'une partie est son intitulé, et les parties
sans titre appartiennent au chapitre qui les précède. Une histoire sans aucun titre n'a pas de table des matières.

Les mots que l'export ajoute de lui-même, comme le titre de la table des matières, sont dans la langue du livre (définie dans
les paramètres du livre), et non dans la langue de l'interface ; pour une langue dans laquelle l'application n'a pas de textes, ils sont en anglais.

![La page de titre et la table des matières d'un PDF exporté](../../images/export-result.png)

En PDF, Word et EPUB, chaque chapitre commence sur une nouvelle page. La page de titre et la table des matières occupent elles aussi
leurs propres pages.

Les entrées sont des liens vers les chapitres :

| Format | |
|---|---|
| **HTML** | Des liens vers les chapitres de la page. |
| **PDF** | Des entrées cliquables avec la page du chapitre ; les chapitres figurent aussi dans le plan (les signets) que votre lecteur PDF affiche à côté des pages. |
| **EPUB** | La table des matières de la liseuse, qui est aussi une page du livre après la page de titre. |
| **Document Word** (`.docx`) | Des entrées cliquables avec la page du chapitre. Word demande de mettre à jour les champs à l'ouverture du fichier : répondez **Oui** pour remplir les numéros de page (LibreOffice les remplit de lui-même). Il s'agit d'une liste de liens et non d'un champ de table des matières de Word. |
| **Markdown** | Pas de table des matières. Les titres des chapitres restent dans le texte, et la plupart des éditeurs Markdown en tirent un plan. |
| **Texte brut** | Pas de table des matières. |

<a id="page-numbers"></a>

## Numéros de page

Les fichiers PDF et Word portent le numéro de page en pied de chaque page, sauf sur la page de titre. Ce numéro correspond à la
position de la page dans le fichier : la page de titre est donc la page 1, et la première page qui la suit est la page 2. Les autres formats
n'ont pas de pages à proprement parler.

<a id="the-title-page"></a>

## La page de titre

Avec **Inclure une page de titre**, le fichier commence par le titre du livre et le nom de l'auteur sur une page à part. Cette page est
créée à partir d'un modèle intégré (`DEFAULT_EXPORT_HEADER_TEMPLATE`), qui n'est pas encore modifiable dans l'application.

<a id="good-to-know"></a>

## Bon à savoir

- L'export est un instantané de la branche au moment où vous choisissez **Exporter**. Les parties générées ou modifiées ensuite ne sont pas dans
  le fichier.
- Le fichier exporté n'est conservé que jusqu'à la fermeture de la boîte de dialogue de téléchargement. Exportez de nouveau si vous en avez besoin plus tard.
- Les résumés, les lorebooks, les instructions et le raisonnement du modèle ne sont pas exportés, seulement le texte et les images des parties. Pour tout
  enregistrer, faites une [sauvegarde](backups.md).
