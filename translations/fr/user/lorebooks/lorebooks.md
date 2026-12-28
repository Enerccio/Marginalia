---
label: Création de lorebooks
order: 100
---

# Création de lorebooks

<a id="the-lorebook-editor"></a>

## L'éditeur de lorebooks

Ouvrez l'onglet **Lorebooks**. L'éditeur affiche un seul lorebook à la fois ; choisissez-le dans le champ **Lorebook** en haut.
Les lorebooks appartiennent à votre compte : les autres utilisateurs ne les voient pas, sauf si vous en [partagez](#sharing-a-lorebook) un.

La barre d'outils comporte deux rangées, qui passent sur plusieurs lignes dans une fenêtre étroite : la première pour les lorebooks (de **Lorebook** à **Tag lorebooks**), la seconde pour les entrées du lorebook sélectionné (de **Add Entry** à **Refresh**).

| Bouton | |
|---|---|
| **Lorebook** | Sélectionne le lorebook à modifier. |
| **Seulement les lorebooks racines** | Affiche uniquement les lorebooks qui ne sont pas un sous-lorebook d'un autre (le lorebook sélectionné reste dans la liste). |
| **Ajouter un lorebook** | Crée un nouveau lorebook nommé *Nouveau lorebook* et le sélectionne. |
| Cloner (icône de deux feuilles) | Fait une copie du lorebook sélectionné : demande le nom (celui de l'original suivi de *(Copy)*) et sélectionne la copie. La copie a les mêmes entrées (avec leurs réglages, leurs mots-clés et leurs mots-clés négatifs), les mêmes mots-clés, la même description et les mêmes données d'extensions. Ses sous-lorebooks ne sont pas copiés : la copie utilise les mêmes. L'original n'est pas modifié. |
| **Supprimer le lorebook** | Supprime le lorebook sélectionné (après confirmation). |
| Importer (icône de fichier) | **Importer un lorebook Marginalia**, **Importer depuis SillyTavern**, **Importer depuis une archive** (un zip de fichiers `.md`) ou **Importer d'un autre utilisateur** (un lorebook qu'un autre utilisateur [partage](#sharing-a-lorebook)), voir [Import et export](import-export.md). |
| Exporter (icône de fichier) | Télécharge le lorebook avec ses sous-lorebooks, voir [Import et export](import-export.md#exporting). |
| Mots-clés (icône d'étiquettes) | **Étiqueter des lorebooks** : place un mot-clé sur plusieurs lorebooks à la fois, voir [ci-dessous](#tagging-many-at-once). Non affiché pour un lorebook ouvert dans un livre. |
| Description (icône de lignes, dernière de la première rangée) | **Modifier la description** : ouvre une fenêtre pour écrire de quoi parle le lorebook, voir [ci-dessous](#description). |
| **Ajouter une entrée** | Ajoute une entrée au lorebook, voir [Entrées et activation](entries.md). |
| **Éditeur plein écran** | Ouvre les entrées du lorebook dans une fenêtre plein écran avec des onglets, voir [Modifier en plein écran](#editing-in-full-screen). Ordinateur uniquement. |
| **Rechercher et remplacer** | Modifie un texte dans le nom, le texte et le commentaire des entrées du lorebook, voir [Rechercher et remplacer](entries.md#search-and-replace). |
| **Modification en masse** | Ouvre toutes les entrées du lorebook et de ses sous-lorebooks dans un seul tableau, voir [Modification en masse](#mass-edit). |
| Mots-clés (icône d'étiquettes, à droite de **Rechercher et remplacer**, seconde rangée) | **Étiqueter des entrées** : place un mot-clé sur plusieurs entrées du lorebook sélectionné à la fois, voir [ci-dessous](#tagging-many-at-once). |
| **Aperçu de l'activation** | Montre quelles entrées un tour avec un texte que vous saisissez utiliserait, et pourquoi, voir [Aperçu de l'activation](entries.md#preview-activation). |
| **Actualiser** | Recharge les entrées. |
| Champ de recherche | N'affiche que les entrées qui contiennent le texte, voir [Rechercher et supprimer de nombreuses entrées](entries.md#searching-and-deleting-many-entries). |
| **Supprimer la sélection** | Apparaît lorsque des entrées sont sélectionnées dans la liste ; les supprime après confirmation. |

Sous la barre d'outils se trouvent les réglages du lorebook sélectionné :

| Champ | |
|---|---|
| **Nom** | Le nom du lorebook, affiché lorsque vous le choisissez pour un livre ou comme sous-lorebook. |
| **Sous-lorebooks** | D'autres lorebooks dont les entrées sont incluses avec celui-ci, voir [ci-dessous](#sub-lorebooks). Cliquez sur le nom d'un sous-lorebook sélectionné pour l'ouvrir. |
| **Mots-clés** | Mots-clés du lorebook entier ; ils comptent comme des mots-clés de chacune de ses entrées, voir [Mots-clés](entries.md#tags). |
| **Profondeur d'analyse** | `0` à `5` : combien de fois le contenu des entrées utilisées est examiné pour les filtres des autres entrées, voir [Entrées amenées par d'autres entrées](entries.md#entries-brought-in-by-other-entries). Elle s'applique aux entrées du lorebook qu'un livre utilise et à celles de ses sous-lorebooks, sauf si un sous-lorebook a sa propre profondeur (rangée suivante). |
| **Profondeur d'analyse comme sous-lorebook** | Vide, ou de `0` à `5` : la profondeur d'analyse des entrées de ce lorebook lorsqu'il est un sous-lorebook de celui qu'un livre utilise. Vide signifie la profondeur d'analyse de ce lorebook-là ; `0` signifie que les entrées de ce lorebook ne sont jamais trouvées par le contenu des autres. |
| **Classification du contenu** | **Tout public** (**Général**), **Adulte** ou **Explicite** : le degré d'explicitation du lorebook. Un modèle dont la limite de classification du contenu est plus basse ne reçoit jamais ce lorebook ni ses sous-lorebooks, voir [Classifications du contenu](#content-ratings). |
| **Activé** | Lorsqu'il est décoché, le lorebook ne contribue à rien - ni ses entrées ni celles de ses sous-lorebooks. |
| **Partager avec d'autres utilisateurs** | Lorsqu'il est coché, les autres utilisateurs peuvent consulter le lorebook et en importer une copie, voir [ci-dessous](#sharing-a-lorebook). Décoché pour un nouveau lorebook. |

Sous les réglages se trouve la [description](#description) du lorebook, s'il en a une.

Le reste de l'éditeur est la liste des [entrées](entries.md). Toutes les modifications sont enregistrées au fur et à mesure.

### Description

La description tient en quelques mots (ou lignes) sur le lorebook : quel monde il décrit, à quoi il sert, quel livre l'utilise. Cliquez sur l'icône de lignes dans la première rangée de la barre d'outils, écrivez-la dans la fenêtre et confirmez ; un texte vide la supprime. Un lorebook qui a une description l'affiche sur une ligne sous ses réglages, coupée par une ellipse là où elle ne tient pas ; laissez le pointeur de la souris sur la ligne pour la lire en entier. La description est copiée avec le lorebook (clonage, export, import, sauvegardes) et c'est le texte que les autres utilisateurs voient à côté de son nom lorsque vous le partagez.

![La fenêtre de la description d'un lorebook](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Partager un lorebook

Cochez **Partager avec d'autres utilisateurs** et tous les autres utilisateurs de cette installation voient le lorebook dans **Importer d'un autre utilisateur** (le bouton d'import de la première rangée de la barre d'outils), avec son nom, son auteur (votre nom complet, ou votre identifiant si vous n'en avez pas) et sa description. Ils peuvent ouvrir une ligne pour lire les entrées (et celles des sous-lorebooks) et en importer une copie. Décochez la case et le lorebook disparaît de leur liste ; les copies qu'ils ont déjà faites leur restent.

* Le partage est en lecture seule. Personne d'autre ne peut modifier ni supprimer votre lorebook, ni l'utiliser dans un livre ; votre lorebook reste le vôtre et vous le voyez comme avant.
* Un import crée de **nouveaux lorebooks pour l'autre utilisateur** : le lorebook et ses sous-lorebooks **partagés**, à n'importe quelle profondeur, avec leurs entrées, leurs mots-clés et leur description, reliés comme les vôtres. Les copies sont privées (non partagées) ; ce que vous faites ensuite de votre lorebook ne les touche pas, et ce qu'ils y changent ne touche pas le vôtre.
* **Seuls les sous-lorebooks eux-mêmes partagés sont affichés et copiés.** Un sous-lorebook qui n'est pas partagé est laissé de côté avec tout ce qui se trouve en dessous, y compris un lorebook partagé situé plus bas. Lorsque vous cochez **Partager avec d'autres utilisateurs** sur un lorebook dont certains sous-lorebooks ne sont pas partagés, une question demande s'il faut aussi les partager : **Oui** partage le lorebook et tous ses sous-lorebooks (à n'importe quelle profondeur), **Non** partage uniquement le lorebook, **Annuler** ne partage rien et laisse la case décochée. Un sous-lorebook que vous ajoutez plus tard n'est pas partagé tant que vous ne le partagez pas.
* Décocher la case n'arrête que le partage de ce lorebook ; ses sous-lorebooks restent partagés (et apparaissent d'eux-mêmes dans la liste des autres) jusqu'à ce que vous les décochiez aussi.
* Les lorebooks supprimés, les copies de travail des agents et vos propres lorebooks ne sont pas listés, et rien n'est listé pour un utilisateur qui a été supprimé.

Sous les réglages s'affiche l'estimation des jetons des entrées activées du lorebook. Le lien **Compter avec les sous-livres** à côté additionne
les jetons des entrées activées du lorebook et de tous ses sous-lorebooks, à n'importe quelle profondeur, et affiche le total à côté. Comme lors de l'écriture
d'une histoire, un sous-lorebook désactivé est laissé de côté avec les lorebooks qui se trouvent en dessous, et un lorebook qui est sous-lorebook à plusieurs endroits n'est compté qu'une fois.
Le total est un décompte au moment du clic : modifiez une entrée et il disparaît ; cliquez à nouveau pour recompter.

Un lorebook d'un livre sur lequel travaille un agent est affiché en lecture seule (voir [Agents](../agents.md)), sans **Ajouter une entrée**, **Rechercher et remplacer**, **Modification en masse**, **Supprimer le lorebook** ni les réglages ; **Ajouter un lorebook**, l'import, l'export et **Actualiser** restent disponibles, de sorte que vous pouvez toujours commencer un autre lorebook.
<a id="mass-edit"></a>

## Modification en masse

**Modification en masse** ouvre une fenêtre qui affiche toutes les entrées du lorebook sélectionné **et de ses sous-lorebooks** (quelle que soit leur profondeur) dans un seul tableau,
classées selon l'**Ordre** des entrées (les entrées ayant le même ordre sont classées par lorebook, puis par nom). Elle sert à mettre de l'ordre dans un gros lorebook :

- Modifiez sur place la case *activée*, le **Nom de l'entrée**, l'**Ordre**, les **Mots-clés**, le **Mode de filtrage**, le **Filtering**, le **Mode d'insertion**, les
  **Negative Tags**, le **Activation Context** avec ses **Parties**, la plage de parties (**Depuis le message** et **Jusqu'au message**, vide : aucune limite) et
  la **Note** d'une entrée, comme dans l'éditeur. Chaque entrée occupe une ligne ; le tableau défile vers le bas (et sur le côté quand la
  fenêtre est étroite). La ligne se déplace à sa nouvelle place lorsque vous changez l'ordre. Le texte d'une entrée est raccourci dans le tableau ; ouvrez l'entrée dans
  le lorebook pour le lire ou le modifier en entier.
- La case **Lorebook** d'une ligne indique dans quel lorebook se trouve l'entrée. Choisissez-en un autre (le lorebook lui-même ou l'un de ses sous-lorebooks) pour y déplacer l'entrée.
- Pour déplacer de nombreuses entrées, cochez-les (la case de l'en-tête les coche toutes), choisissez **Déplacer vers le lorebook** en bas, puis appuyez sur **Déplacer les éléments cochés**.
- Pour supprimer de nombreuses entrées, cochez-les et appuyez sur **Supprimer les éléments cochés** ; une confirmation est demandée une seule fois, puis les entrées sont déplacées dans la [corbeille](../trash.md).
- Un lorebook sur lequel travaille un agent est verrouillé : ses entrées sont grisées et ne peuvent être ni modifiées ni déplacées, et rien ne peut y être déplacé.
  Cette vérification se fait lorebook par lorebook : un lorebook peut donc être libre alors que l'un de ses sous-lorebooks est verrouillé (parce qu'il est utilisé par un autre livre).
  **Actualiser** relit la fenêtre pour voir si un verrou a disparu.

Le lorebook affiché dans l'éditeur est actualisé à la fermeture de la fenêtre, si des modifications ont été faites.

![Modification en masse d'un lorebook et de ses sous-lorebooks](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Édition en plein écran

**Éditeur plein écran** (deuxième rangée de la barre d'outils) ouvre le lorebook sélectionné dans une fenêtre qui occupe tout l'écran, pour travailler
sur de longues entrées (le bouton d'agrandissement dans la ligne d'une entrée ouvre la fenêtre sur cette entrée) ; l'onglet *Lorebook* de la fenêtre d'un livre a le même bouton, pour le lorebook qui y est affiché. La fenêtre porte le nom du lorebook comme titre. C'est un ensemble d'onglets, comme dans l'[éditeur d'histoire](../books/story-editor.md) : faites glisser un onglet pour le placer à côté d'un autre ou en dessous, et faites glisser les séparateurs entre eux.

![L'éditeur plein écran du lorebook : la liste des entrées et deux entrées ouvertes dans des onglets](../../images/lorebook-fullscreen.png)

- L'onglet **Entrées** liste les entrées, avec la zone de recherche et les filtres de tags et de statut de la page du lorebook,
  **Ajouter une entrée**, **Modification en masse**, **Étiqueter des entrées**, **Aperçu de l'activation** et **Actualiser** (la modification en masse et les tags affichent
  leurs changements aussi dans les onglets ouverts). Avec **Inclure les sous-lorebooks**, il liste aussi les entrées des
  [sous-lorebooks](#sub-lorebooks), chacune avec le nom de son lorebook ; **Ajouter une entrée** ajoute alors l'entrée au lorebook
  choisi à côté, et l'onglet d'une telle entrée indique le nom de son lorebook. Cet onglet ne peut pas être fermé. Chaque ligne a trois boutons :
  - **Ouvrir** (icône de crayon, ou double-clic sur la ligne) affiche l'entrée dans l'onglet d'entrée que vous avez utilisé en dernier ou, s'il n'y en a pas,
    en ouvre un dans une colonne à droite de la liste ;
  - **Ouvrir dans un nouvel onglet** (icône de flèche) ajoute un onglet pour l'entrée, à côté de l'onglet d'entrée que vous avez utilisé en dernier ;
  - **Supprimer** (icône de corbeille) supprime l'entrée après confirmation, et ferme son onglet.

  Une entrée n'est ouverte que dans un onglet au plus : l'ouvrir de nouveau affiche l'onglet qu'elle a déjà.
- Un **onglet d'entrée** comporte, en partant du haut : le **Nom**, l'**Ordre**, la **Classification du contenu** et **Activé** ; **Paramètres**, un panneau repliable,
  avec le reste des réglages de l'entrée (mode de filtrage et filtre, mode d'insertion, contexte d'activation et parties,
  tags et tags négatifs, plage de parties, cases à cocher de récursion et condition, voir
  [Entrées et activation](entries.md)) ; puis les [sections](entries.md#sections) du contenu (les onglets et **Ajouter une section**) et le
  **contenu** de la section ouverte dans un éditeur Markdown (chaque onglet retient s'il affiche le texte, le
  texte et l'aperçu, ou l'aperçu, y compris à la réouverture de la fenêtre), et la **note** à côté lorsque
  **Afficher la note** est cochée. L'œil ouvre l'[aperçu de l'activation](entries.md#preview-activation) pour cette entrée. La ligne du bas indique le nombre estimé de jetons du contenu et, en rouge, ce qui ne va pas dans son
  modèle (il est enregistré malgré tout). Fermez un onglet avec son **×**.

  ![Un onglet d'entrée avec deux sections : la seconde, Journal, classée Mature, est ouverte](../../images/lorebook-fullscreen-sections.png)

- **Images dans les entrées.** Collez une image dans le contenu, déposez-en une dessus ou choisissez-en une avec le bouton image de la barre d'outils
  (PNG, JPEG, GIF ou WebP, jusqu'à 10 Mo). Elle est stockée avec vos fichiers (l'onglet *Ressources*) et le contenu reçoit une
  ligne comme `![Map](resource:…)` à l'emplacement du curseur ; l'aperçu affiche l'image, et le texte entre crochets en est la légende.
  Supprimez la ligne pour retirer l'image de l'entrée. Le modèle lit l'entrée sans ces lignes. Les images
  elles-mêmes ne sont envoyées que si les paramètres du modèle indiquent *Multimodal (accepte les images)* (voir [Fournisseurs d'inférence](../inference-providers.md)).
  Les images voyagent avec le lorebook : un clone, une copie d'un lorebook partagé, un fichier de lorebook exporté et une sauvegarde de livre
  avec ses fichiers les emportent, et la copie reçoit ses propres images. L'export SillyTavern et les exports de livre les omettent.
  L'onglet *Lorebook* de l'histoire les affiche sous le texte de l'entrée. Lorsque les images sont envoyées, une génération les compte
  dans la place du prompt (l'histoire jusqu'ici dispose de moins de place), dans l'*Utilisation des jetons* de la partie et dans les jetons de
  l'entrée dans *Utilisation du lore* : Anthropic et Google les comptent exactement ; pour les autres modèles, Marginalia estime environ un jeton
  pour 750 pixels de l'image telle qu'elle est envoyée (une grande image est d'abord réduite à 1568 pixels sur son plus grand côté). Les
  estimations de l'éditeur de lorebook, de la vue du lorebook et de l'aperçu de l'activation comptent les images de la même façon (comme si le
  modèle les prenait) et le texte sans les lignes d'image.
- **Passer d'une entrée à l'autre.** Ctrl+clic (Cmd+clic sur Mac) sur le nom ou un mot-clé d'une autre entrée dans le contenu, dans
  le texte ou dans l'aperçu, pour ouvrir cette entrée dans l'onglet que vous avez utilisé en dernier ; avec Maj aussi, elle s'ouvre dans un nouvel onglet. La
  ligne du bas liste aussi, après **Mentionné dans :**, les entrées dont le contenu nomme celle-ci ; cliquez sur l'une pour l'ouvrir,
  Maj+clic pour un nouvel onglet. Une entrée est nommée par son nom et par les mots de son filtre (chaque mot-clé, le texte entier d'un
  filtre *Texte*, ce que correspond une expression régulière), en tant que mots entiers, sans distinction de majuscules ou minuscules. C'est proche de ce que suit la
  [récursion](entries.md), mais ce n'est pas identique : la récursion trouve aussi un mot-clé à l'intérieur d'un mot plus long, exige tous les
  mots-clés d'un filtre *AND* et vérifie les tags et la condition.
- L'aperçu affiche chaque ligne du texte sur sa propre ligne ; les deux espaces en fin de ligne que demande Markdown ne sont pas nécessaires.
- L'éditeur Markdown a une barre d'outils (gras, italique, barré, un trait, titres, citation, code, bloc de code, tableau et les
  trois sortes de listes) et, à droite, les vues *édition*, *édition avec aperçu* (par défaut) et *aperçu*. Les raccourcis
  habituels fonctionnent (Ctrl+B, Ctrl+I...) ; Tab passe au champ suivant au lieu d'indenter. Ce que vous saisissez est enregistré lorsque vous cessez
  de taper un instant et lorsque vous quittez l'éditeur.
- L'en-tête affiche le nombre estimé de jetons des entrées activées, **Compter avec les sous-livres** et **Search and
  replace**, qui affiche aussi le texte remplacé dans les onglets ouverts.

Toutes les modifications sont enregistrées au fur et à mesure, donc **Fermer** ne fait rien perdre. La fenêtre se souvient de la manière dont vous l'avez laissée, pour chaque lorebook :
à la prochaine ouverture, elle présente les mêmes entrées dans les mêmes onglets, disposés de la même façon (les entrées supprimées entre-temps sont omises). La page du lorebook affiche de nouveau les entrées lorsque la
fenêtre est fermée.

**Modifications faites ailleurs.** Une modification dans un onglet est enregistrée dans l'entrée telle qu'elle est stockée à ce moment-là ; ce qui a été modifié
ailleurs (la page du lorebook, la modification en masse, une autre fenêtre) dans les *autres* champs de l'entrée est donc conservé, et l'onglet l'affiche.
Si le **contenu** ou la **note** a été modifié ailleurs depuis que l'onglet l'a affiché, votre texte n'est pas enregistré par-dessus : la ligne
du bas le signale, avec **Garder mon texte** (enregistrer le vôtre malgré tout) et **Charger le texte enregistré** (abandonner le vôtre). Une entrée supprimée ailleurs
ferme son onglet.
La fenêtre suit aussi ce qui est enregistré pendant qu'elle est ouverte : lorsqu'un agent ou une autre fenêtre (un autre onglet du navigateur, l'onglet lorebook de
l'histoire) enregistre ou supprime une entrée, la liste est rechargée et l'onglet de cette entrée l'affiche tel qu'il est
maintenant (l'onglet d'une entrée supprimée se ferme). Un onglet dont le texte attend **Garder mon texte** ou **Charger le texte enregistré** reste
tel quel jusqu'à ce que vous répondiez. Une modification enregistrée dans la même seconde que votre saisie peut encore se croiser : la ligne du bas pose alors la question comme ci-dessus.

**Agents.** La fenêtre n'est pas proposée tant qu'un agent travaille sur un livre qui utilise le lorebook. Si une exécution démarre alors que la
fenêtre est ouverte, celle-ci passe en lecture seule à votre prochaine modification ou lorsque vous changez d'onglet : une barre nomme l'agent (et indique
quand votre dernière modification n'a pas pu être enregistrée). Mettez l'exécution en pause ou arrêtez-la, puis cliquez sur **Vérifier à nouveau** : les entrées sont chargées telles que
l'exécution les a laissées et vous pouvez de nouveau modifier.

Les extensions [Lore Generator](../extensions/lore-generator.md) et [Lorebook VCS](../extensions/lorebook-vcs.md) fonctionnent aussi ici :
la baguette se trouve dans les lignes de la liste et dans la ligne du nom d'un onglet d'entrée, le panneau des révisions est au-dessus de la liste et
la barre de révision d'une entrée est dans son onglet.
<a id="tagging-many-at-once"></a>

## Étiqueter en masse

Les deux boutons de mots-clés de la barre d'outils ouvrent une même fenêtre qui permet de poser un mot-clé sur de nombreux éléments, ou de le leur retirer : **Étiqueter des lorebooks** liste vos lorebooks, **Étiqueter des entrées** les entrées du lorebook sélectionné. Choisissez le **Mot-clé** (ou saisissez-en un nouveau et appuyez sur Enter) ; la liste affiche chaque élément avec ses mots-clés, et les éléments qui portent le mot-clé choisi apparaissent en premier, avec le mot-clé mis en évidence. Les boutons **+** et **-** d'une ligne appliquent ou retirent le mot-clé pour cet élément ; cochez plusieurs éléments (la case de l'en-tête les coche tous) et utilisez **Appliquer le mot-clé aux éléments cochés** ou **Retirer le mot-clé des éléments cochés** en bas de la fenêtre pour le faire pour tous à la fois. Un élément sur lequel travaille un agent (un lorebook d'un livre dont un agent est en cours d'exécution, et donc toutes ses entrées) est grisé et ne peut pas être modifié tant que l'exécution n'est pas suspendue ou arrêtée. La fenêtre permet aussi d'étiqueter des [livres](../books/managing-books.md#tagging-many-books-at-once).
Les mots-clés qu'elle pose sur les entrées sont les mots-clés ordinaires, voir [Mots-clés](entries.md#tags) ; les mots-clés négatifs se définissent sur l'entrée elle-même.

![Étiquetage des entrées d'un lorebook](../../images/multi-tag-entries.png)

<a id="using-a-lorebook-in-a-book"></a>

## Utiliser un lorebook dans un livre

Ouvrez le livre et son onglet **Lorebook**, puis choisissez le lorebook dans le champ **Lorebook**. L'éditeur situé en dessous affiche le lorebook, ce qui vous permet d'ajouter et de modifier des entrées pendant que vous écrivez. Videz le champ pour écrire sans lorebook.

Un livre utilise un seul lorebook. Pour en utiliser plusieurs, créez un lorebook qui les inclut comme sous-lorebooks, et utilisez celui-ci.

Un même lorebook peut être utilisé par un nombre quelconque de livres. Les modifications qui lui sont apportées touchent tous ces livres à partir de la prochaine partie générée ; les parties déjà écrites gardent le lore avec lequel elles ont été écrites.

<a id="sub-lorebooks"></a>

## Sous-lorebooks

**Sous-lorebooks** inclut dans celui-ci les entrées d'autres lorebooks. Un exemple d'organisation typique :

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- Les sous-lorebooks peuvent avoir leurs propres sous-lorebooks ; tous les niveaux sont inclus.
- Un lorebook peut être le sous-lorebook de plusieurs lorebooks. Lorsqu'il est atteint plusieurs fois, ses entrées ne sont utilisées qu'une seule fois.
- Un lorebook ne peut pas s'inclure lui-même, directement ou par l'intermédiaire d'autres lorebooks : un tel choix est refusé avec le message *Impossible de sélectionner le sous-lorebook : cycle détecté.*
- Un sous-lorebook désactivé est écarté, avec tout ce qu'il inclut.

![Un lorebook avec deux sous-lorebooks : les tokens avec et sans eux](../../images/lorebook-sub-lorebooks.png)

Les entrées de tous les lorebooks inclus sont rassemblées et triées selon leur [ordre](entries.md#order-and-insertion), quel que soit le lorebook dont elles proviennent.

<a id="content-ratings"></a>

## Classifications du contenu

Certains fournisseurs refusent le contenu explicite, ou vous ne souhaitez pas le leur envoyer, alors qu'un modèle sur votre propre serveur peut tout recevoir. Les classifications du contenu permettent à un même lorebook de servir dans les deux cas : gardez les parties explicites dans leurs propres sous-lorebooks, classifiez-les, et fixez une limite pour les modèles.

- Chaque lorebook a une **Classification du contenu** dans l'[éditeur](#the-lorebook-editor) : **Tout public / Général** (par défaut), **Adulte** ou **Explicite**.
- Chaque modèle a une **Limite de classification du contenu** dans ses [paramètres](../inference-providers.md#adding-a-provider) ; vide, elle signifie qu'il n'y a pas de limite.
- Un modèle ne reçoit jamais un lorebook classé au-dessus de sa limite, ni rien de ce qui se trouve en dessous. Cela vaut pour chaque sous-lorebook situé en dessous, quelle que soit la profondeur, y compris celui qui est aussi le sous-lorebook d'un lorebook que le modèle peut voir.

Un exemple d'organisation typique :

```
"Saga"                     General
 ├─ "Characters"           General    what everyone may read
 │   └─ "Characters (18+)" Explicit   the explicit side of the same people
 └─ "Places"               General
```

Un modèle dans le cloud dont la limite est **Tout public / Général** écrit avec *Saga*, *Characters* et *Places* ; un modèle local sans limite reçoit aussi *Characters (18+)*.

La limite s'applique partout où du lore est envoyé à un modèle : la [génération](../books/story-editor.md), les résumés, les annotations et les réécritures, les modèles de prompt qui exécutent une commande, les [agents](../agents.md#content-ratings), et les extensions qui envoient du lore (le plan d'arc, les générateurs d'images et de mangas, les outils de suivi, le générateur de lore, les requêtes annexes, le relecteur, le convertisseur SillyTavern, le concepteur de langues construites). Une extension qui n'enverrait que du lore que le modèle n'a pas le droit de recevoir le signale au lieu de l'envoyer. Un agent ne voit que ce que tous ses modèles peuvent recevoir : les lorebooks situés au-dessus de la limite ne figurent pas dans ses listes, ses recherches ou ses remplacements, et il ne peut pas les ouvrir par leur identifiant. Il ne peut pas non plus supprimer ou fusionner un lorebook qui a de tels sous-lorebooks.

Le lore ne passe jamais dans un lorebook de classification inférieure à celle de son origine : déplacer, copier ou fusionner une entrée ou un lorebook dans un lorebook de classification inférieure est refusé ; modifiez donc d'abord la classification si c'est bien ce que vous voulez. Un lorebook copié par un agent reçoit la classification que son original avait à l'endroit où il se trouvait (y compris lorsqu'il provenait d'un lorebook situé au-dessus). La classification suit les clones, les exportations, les importations, les sauvegardes et les copies de travail des agents.

<a id="ratings-of-entries-and-sections"></a>

### Classification des entrées et des sections

Une entrée peut avoir sa propre classification du contenu (la **Classification du contenu** de l'entrée), et son contenu peut être découpé en [sections](entries.md#sections), chacune avec une classification. Ainsi, un personnage peut avoir une description tout public et une section explicite dans la même entrée :

- Un modèle ne reçoit jamais une entrée classée au-dessus de sa limite.
- Des autres entrées, il ne reçoit que les sections qu'il a le droit de recevoir : une section compte avec la plus élevée de sa propre classification et de celle de l'entrée. Une entrée dont toutes les sections sont au-dessus de la limite n'est pas envoyée du tout (pas même comme entrée vide).
- La classification du lorebook passe toujours en premier : une entrée d'un lorebook que le modèle ne reçoit pas n'est jamais envoyée, quelle que soit sa propre classification.

<a id="disabling-and-deleting"></a>

## Désactiver et supprimer

Décochez **Activé** pour désactiver un lorebook pendant un moment, par exemple pour voir comment un livre se lit sans lui. Les livres continuent de l'utiliser, et il fonctionne de nouveau lorsque vous le cochez.

**Supprimer le lorebook** retire le lorebook de vos listes. Les livres qui l'utilisaient ne reçoivent plus ses entrées, et les lorebooks qui l'incluaient comme sous-lorebook l'ignorent. Les données restent dans la base de données jusqu'à ce qu'un administrateur lance le [nettoyage](../administration/cleanup.md), et d'ici là vous pouvez restaurer le lorebook depuis la [corbeille](../trash.md) ; les copies présentes dans les [sauvegardes de livres](../books/backups.md) et les fichiers exportés ne sont pas affectées.
