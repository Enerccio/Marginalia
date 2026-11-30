---
label: Créer des lorebooks
order: 100
---

# Créer des lorebooks

<a id="the-lorebook-editor"></a>

## L'éditeur de lorebooks

Ouvrez l'onglet **Lorebooks**. L'éditeur affiche un seul lorebook à la fois ; choisissez-le dans le champ **Lorebook**, en haut.
Les lorebooks sont rattachés à votre compte : les autres utilisateurs ne les voient pas, sauf si vous en [partagez](#sharing-a-lorebook) un.

La barre d'outils comporte deux rangées, qui se répartissent sur davantage de lignes dans une fenêtre étroite : la première concerne les lorebooks (de **Lorebook** à **Tag lorebooks**), la seconde les entrées du lorebook sélectionné (de **Add Entry** à **Refresh**).

| Bouton | |
|---|---|
| **Lorebook** | Sélectionne le lorebook à modifier. |
| **Only root lorebooks** | N'affiche que les lorebooks qui ne sont pas le sous-lorebook d'un autre (le lorebook sélectionné reste dans la liste). |
| **Add Lorebook** | Crée un lorebook nommé *New Lorebook* et le sélectionne. |
| Cloner (icône à deux feuilles) | Fait une copie du lorebook sélectionné : demande le nom (celui de l'original suivi de *(Copy)*) et sélectionne la copie. La copie a les mêmes entrées (avec leurs réglages, tags et tags négatifs), les mêmes tags, la même description et les mêmes données d'extensions. Les sous-lorebooks ne sont pas copiés, la copie utilise les mêmes. L'original n'est pas modifié. |
| **Delete Lorebook** | Supprime le lorebook sélectionné (après confirmation). |
| Importer (icône de fichier) | **Import Marginalia Lorebook**, **Import from SillyTavern**, **Import from archive** (un zip de fichiers `.md`) ou **Import from other user** (un lorebook qu'un autre utilisateur [partage](#sharing-a-lorebook)), voir [Import et export](import-export.md). |
| Exporter (icône de fichier) | Télécharge le lorebook avec ses sous-lorebooks, voir [Import et export](import-export.md#exporting). |
| Tags (icône d'étiquettes) | **Tag lorebooks** : pose un tag sur plusieurs lorebooks à la fois, voir [ci-dessous](#tagging-many-at-once). N'apparaît pas pour un lorebook ouvert dans un livre. |
| Description (icône de lignes, dernière de la première rangée) | **Edit description** : ouvre une fenêtre pour écrire de quoi parle le lorebook, voir [ci-dessous](#description). |
| **Add Entry** | Ajoute une entrée au lorebook, voir [Entrées et activation](entries.md). |
| **Full-screen editor** | Ouvre les entrées du lorebook dans une fenêtre en plein écran avec des onglets, voir [Modifier en plein écran](#editing-in-full-screen). Sur ordinateur uniquement. |
| **Search and replace** | Modifie un texte dans le nom, le texte et le commentaire des entrées du lorebook, voir [Rechercher et remplacer](entries.md#search-and-replace). |
| **Mass edit** | Ouvre toutes les entrées du lorebook et de ses sous-lorebooks dans un seul tableau, voir [Modification en masse](#mass-edit). |
| Tags (icône d'étiquettes, à droite de **Search and replace**, seconde rangée) | **Tag entries** : pose un tag sur plusieurs entrées du lorebook sélectionné à la fois, voir [ci-dessous](#tagging-many-at-once). |
| **Preview activation** | Montre quelles entrées seraient utilisées par un tour avec un texte que vous saisissez, et pourquoi, voir [Prévisualiser l'activation](entries.md#preview-activation). |
| **Refresh** | Recharge les entrées. |
| Zone de recherche | N'affiche que les entrées qui contiennent le texte saisi, voir [Rechercher et supprimer plusieurs entrées](entries.md#searching-and-deleting-many-entries). |
| **Delete selected** | Apparaît quand des entrées sont sélectionnées dans la liste ; les supprime après confirmation. |

Sous la barre d'outils se trouvent les réglages du lorebook sélectionné :

| Champ | |
|---|---|
| **Name** | Le nom du lorebook, affiché quand vous le choisissez pour un livre ou comme sous-lorebook. |
| **Sub Lorebooks** | D'autres lorebooks dont les entrées sont incluses avec celui-ci, voir [ci-dessous](#sub-lorebooks). Cliquez sur le nom d'un sous-lorebook sélectionné pour l'ouvrir. |
| **Tags** | Les tags du lorebook entier ; ils comptent comme des tags de chacune de ses entrées, voir [Tags](entries.md#tags). |
| **Scan depth** | De `0` à `5` : le nombre de fois où le contenu des entrées utilisées est parcouru à la recherche des filtres des autres entrées, voir [Entrées amenées par d'autres entrées](entries.md#entries-brought-in-by-other-entries). Cette valeur vaut pour les entrées du lorebook qu'un livre utilise et pour celles de ses sous-lorebooks, sauf si un sous-lorebook a sa propre profondeur (ligne suivante). |
| **Scan depth as a sub lorebook** | Vide, ou de `0` à `5` : la profondeur d'analyse des entrées de ce lorebook lorsqu'il est un sous-lorebook de celui qu'un livre utilise. Vide signifie la profondeur d'analyse de ce lorebook-là, `0` que les entrées de ce lorebook ne sont jamais trouvées grâce au contenu d'autres entrées. |
| **Enabled** | Quand la case est décochée, le lorebook n'apporte rien : ni ses entrées, ni celles de ses sous-lorebooks. |
| **Share with other users** | Quand la case est cochée, les autres utilisateurs peuvent consulter le lorebook et en importer une copie, voir [ci-dessous](#sharing-a-lorebook). Décochée pour un nouveau lorebook. |

Sous les réglages figure la [description](#description) du lorebook, s'il en a une.

Le reste de l'éditeur est occupé par la liste des [entrées](entries.md). Toutes les modifications sont enregistrées au fur et à mesure.

### Description

La description tient en quelques mots (ou quelques lignes) sur le lorebook : de quel univers il s'agit, à quoi il sert, quel livre l'utilise. Cliquez sur l'icône de lignes dans la première rangée de la barre d'outils, écrivez la description dans la fenêtre et confirmez ; un texte vide la supprime. Un lorebook qui a une description l'affiche sur une seule ligne sous ses réglages, coupée par des points de suspension quand elle ne tient pas ; laissez le pointeur de la souris sur la ligne pour la lire en entier. La description est copiée avec le lorebook (clonage, export, import, sauvegardes) et c'est le texte que les autres utilisateurs voient à côté de son nom quand vous le partagez.

![La fenêtre de la description d'un lorebook](../../images/lorebook-description.png)

<a id="sharing-a-lorebook"></a>

### Partager un lorebook

Cochez **Share with other users** et tous les autres utilisateurs de cette installation voient le lorebook dans **Import from other user** (le bouton d'import de la première rangée de la barre d'outils), avec son nom, son auteur (votre nom complet, ou votre identifiant si vous n'en avez pas) et sa description. Ils peuvent ouvrir une ligne pour lire les entrées (et les entrées des sous-lorebooks) et importer une copie. Décochez la case et le lorebook disparaît de leur liste ; les copies qu'ils ont déjà faites restent les leurs.

* Le partage se limite à la lecture. Personne d'autre ne peut modifier, supprimer ou utiliser votre lorebook dans un livre ; votre lorebook reste le vôtre et vous le voyez comme avant.
* Un import crée **de nouveaux lorebooks appartenant à l'autre utilisateur** : le lorebook et ses sous-lorebooks **partagés**, quelle que soit leur profondeur, avec leurs entrées, tags et description, reliés comme le sont les vôtres. Les copies sont privées (non partagées), ce que vous faites ensuite de votre lorebook ne les atteint pas, et ce que l'autre utilisateur y change n'atteint pas le vôtre.
* **Seuls les sous-lorebooks eux-mêmes partagés sont montrés et copiés.** Un sous-lorebook non partagé est laissé de côté avec tout ce qui se trouve sous lui, y compris un lorebook partagé placé plus bas. Quand vous cochez **Share with other users** sur un lorebook qui a des sous-lorebooks non partagés, une question vous demande s'il faut les partager aussi : **Yes** partage le lorebook et tous ces sous-lorebooks (quelle que soit leur profondeur), **No** ne partage que le lorebook, **Cancel** ne partage rien et laisse la case décochée. Un sous-lorebook que vous ajoutez plus tard n'est pas partagé tant que vous ne le partagez pas.
* Décocher la case n'arrête le partage que de ce lorebook ; ses sous-lorebooks restent partagés (et apparaissent seuls dans la liste des autres) tant que vous ne les avez pas décochés eux aussi.
* Les lorebooks supprimés, les copies de travail des agents et vos propres lorebooks ne sont pas listés, et rien n'est listé pour un utilisateur qui a été supprimé.

Sous les réglages s'affiche l'estimation du nombre de tokens des entrées activées du lorebook. Le lien **Count with subbooks** à côté additionne
les tokens des entrées activées du lorebook et de tous ses sous-lorebooks, quelle que soit leur profondeur, et affiche le total à côté. Comme lors de
l'écriture d'une histoire, un sous-lorebook désactivé est laissé de côté avec les lorebooks placés sous lui, et un lorebook qui est sous-lorebook à plusieurs endroits n'est compté qu'une fois.
Le total est un décompte fait au moment où vous cliquez : modifiez une entrée et il disparaît, cliquez de nouveau pour recompter.

Un lorebook d'un livre sur lequel travaille un agent est affiché en lecture seule (voir [Agents](../agents.md)), sans **Add Entry**, **Search and replace**, **Mass edit**, **Delete Lorebook** ni les réglages ; **Add Lorebook**, l'import, l'export et **Refresh** restent disponibles, vous pouvez donc toujours commencer un autre lorebook.
## Mass edit

**Mass edit** ouvre une fenêtre présentant dans un seul tableau toutes les entrées du lorebook sélectionné **et de ses sous-lorebooks** (quelle que soit leur profondeur), triées selon l'**Order** des entrées (les entrées de même ordre sont classées par lorebook, puis par nom). Elle sert à mettre de l'ordre dans un gros lorebook :

- Modifiez directement, comme dans l'éditeur, la case *enabled*, l'**Entry Name**, l'**Order**, les **Tags**, le **Filtering Mode**, le **Filtering**, l'**Insertion Mode**, les
  **Negative Tags**, l'**Activation Context** avec ses **Parts**, l'intervalle des parties (**From message** et **To message**, vide : aucune limite) et
  la **Note** d'une entrée. Chaque entrée tient sur une ligne ; le tableau défile vers le bas (et sur le côté lorsque la
  fenêtre est étroite). La ligne se déplace à sa nouvelle position quand vous changez l'ordre. Le texte d'une entrée est abrégé dans le tableau ; ouvrez l'entrée dans
  le lorebook pour le lire ou le modifier en entier.
- La case **Lorebook** d'une ligne indique dans quel lorebook se trouve l'entrée. Choisissez-en un autre (le lorebook lui-même ou n'importe lequel de ses sous-lorebooks) pour y déplacer l'entrée.
- Pour déplacer plusieurs entrées, cochez-les (la case de l'en-tête les coche toutes), choisissez **Move to lorebook** en bas et appuyez sur **Move checked**.
- Pour supprimer plusieurs entrées, cochez-les et appuyez sur **Delete checked** ; une seule confirmation est demandée, puis elles sont placées dans la [corbeille](../trash.md).
- Un lorebook sur lequel travaille un agent est verrouillé : ses entrées sont grisées et ne peuvent être ni modifiées ni déplacées, et rien ne peut y être
  déplacé. La vérification se fait pour chaque lorebook : un lorebook peut donc être libre alors que l'un de ses sous-lorebooks est verrouillé (parce qu'il est utilisé par un autre livre).
  **Refresh** relit le contenu de la fenêtre pour voir si un verrou a disparu.

Le lorebook ouvert dans l'éditeur est actualisé à la fermeture de la fenêtre si une modification a été faite.

![Mass edit d'un lorebook et de ses sous-lorebooks](../../images/lorebook-mass-edit.png)
<a id="editing-in-full-screen"></a>

## Modifier en plein écran

**Full-screen editor** (deuxième ligne de la barre d'outils) ouvre le lorebook sélectionné dans une fenêtre qui remplit l'écran, pour travailler
sur de longues entrées (le bouton d'agrandissement sur la ligne d'une entrée ouvre la fenêtre sur cette entrée) ; l'onglet *Lorebook* de la fenêtre d'un livre possède le même bouton, pour le lorebook qui y est affiché. La fenêtre porte comme titre le nom du lorebook. C'est un ensemble d'onglets semblables à ceux de l'[éditeur d'histoire](../books/story-editor.md) : faites glisser un onglet pour le placer à côté ou
en dessous d'un autre, et faites glisser les séparateurs qui se trouvent entre eux.

![L'éditeur de lorebook en plein écran : la liste des entrées et deux entrées ouvertes dans des onglets](../../images/lorebook-fullscreen.png)

- L'onglet **Entries** dresse la liste des entrées, avec le champ de recherche et les filtres par étiquette et par état de la page du lorebook,
  **Add Entry**, **Mass edit**, **Tag entries**, **Preview activation** et **Refresh** (la modification en masse et les étiquettes répercutent aussi leurs
  changements dans les onglets ouverts). Avec **Include sub lorebooks**, il liste aussi les entrées des
  [sous-lorebooks](#sub-lorebooks), chacune avec le nom de son lorebook ; **Add Entry** ajoute alors l'entrée au lorebook
  choisi à côté, et l'onglet d'une telle entrée indique le nom de son lorebook. Cet onglet ne peut pas être fermé. Chaque ligne comporte trois boutons :
  - **Open** (icône de stylo, ou encore un double-clic sur la ligne) affiche l'entrée dans le dernier onglet d'entrée que vous avez utilisé ou, s'il n'y en a aucun,
    en ouvre un dans une colonne à droite de la liste ;
  - **Open in new tab** (icône de flèche) ajoute un onglet pour l'entrée, à côté du dernier onglet d'entrée que vous avez utilisé ;
  - **Delete** (icône de corbeille) supprime l'entrée après confirmation, et ferme son onglet.

  Une entrée est ouverte dans un seul onglet au maximum : l'ouvrir à nouveau affiche l'onglet qu'elle possède déjà.
- Un **onglet d'entrée** présente, de haut en bas : le **Name**, l'**Order** et **Enabled** ; **Settings**, un panneau repliable,
  avec le reste des réglages de l'entrée (mode de filtrage et filtre, mode d'insertion, contexte et parties d'activation,
  étiquettes et étiquettes négatives, intervalle de parties, cases à cocher de récursion et condition, voir
  [Entrées et activation](entries.md)) ; puis le **contenu** dans un éditeur Markdown (chaque onglet retient s'il affiche le texte, le
  texte et l'aperçu, ou l'aperçu, même lorsque la fenêtre est rouverte), et la **note** à côté lorsque
  **Show note** est coché. L'œil ouvre l'[aperçu d'activation](entries.md#preview-activation) pour cette entrée. La ligne du bas indique le nombre estimé de tokens du contenu et, en rouge, ce qui ne va pas dans son
  modèle (elle est enregistrée malgré tout). Fermez un onglet avec son **×**.
- **Images dans les entrées.** Collez une image dans le contenu, déposez-en une dessus ou choisissez-en une avec le bouton d'image de la barre d'outils
  (PNG, JPEG, GIF ou WebP, jusqu'à 10 MB). Elle est stockée avec vos fichiers (l'onglet *Resources*) et le contenu reçoit une
  ligne comme `![Map](resource:…)` à l'emplacement du curseur ; l'aperçu montre l'image, et le texte entre crochets est sa légende.
  Supprimez la ligne pour retirer l'image de l'entrée. Le modèle lit l'entrée sans ces lignes. Les images
  elles-mêmes ne sont envoyées que si les réglages du modèle indiquent *Multimodal (accepts images)* (voir [Fournisseurs d'inférence](../inference-providers.md)).
  Les images voyagent avec le lorebook : un clone, une copie d'un lorebook partagé, un fichier de lorebook exporté et une sauvegarde de livre
  avec ses fichiers les emportent, et la copie reçoit ses propres images. L'export SillyTavern et les exports de livres les
  laissent de côté. L'onglet *Lorebook* de l'histoire les montre sous le texte de l'entrée. Lorsque les images sont envoyées, une génération les compte
  dans la place disponible dans le prompt (l'histoire écrite jusque-là dispose de moins de place), dans le *Token Usage* de la partie et dans les tokens de
  l'entrée dans *Lore Usage* : Anthropic et Google les comptent exactement ; pour les autres modèles, Marginalia estime à environ un token
  par tranche de 750 pixels de l'image telle qu'elle est envoyée (une grande image est d'abord réduite à 1568 pixels sur son plus grand côté). Les
  estimations de l'éditeur de lorebook, de la vue du lorebook et de l'aperçu d'activation comptent les images de la même façon (comme si le
  modèle les prenait) et le texte sans les lignes d'image.
- **Passer d'une entrée à l'autre.** Faites Ctrl+clic (Cmd+clic sur un Mac) sur le nom ou un mot-clé d'une autre entrée dans le contenu, dans
  le texte ou dans l'aperçu, pour ouvrir cette entrée dans le dernier onglet que vous avez utilisé ; avec Shift en plus, elle s'ouvre dans un nouvel onglet. La
  ligne du bas énumère aussi, après **Mentioned in:**, les entrées dont le contenu nomme celle-ci ; cliquez sur l'une d'elles pour l'ouvrir,
  Shift+clic pour un nouvel onglet. Une entrée est désignée par son nom et par les mots de son filtre (chaque mot-clé, le texte entier d'un
  filtre *Text*, ce à quoi correspond une expression régulière), en tant que mots entiers, en majuscules comme en minuscules. C'est proche de ce que
  suit la [récursion](entries.md), mais pas identique : la récursion trouve aussi un mot-clé à l'intérieur d'un mot plus long, exige tous les
  mots-clés d'un filtre *AND* et vérifie les étiquettes et la condition.
- L'éditeur Markdown dispose d'une barre d'outils (gras, italique, barré, ligne, titres, citation, code, bloc de code, tableau et les
  trois sortes de listes) et, à droite, des vues *edit*, *edit with preview* (par défaut) et *preview*. Les raccourcis
  habituels fonctionnent (Ctrl+B, Ctrl+I...) ; Tab passe au champ suivant au lieu d'indenter. Ce que vous tapez est enregistré lorsque vous cessez
  de taper un instant et lorsque vous quittez l'éditeur.
- L'en-tête affiche le nombre estimé de tokens des entrées activées, **Count with subbooks** et **Search and
  replace**, qui montre également le texte remplacé dans les onglets ouverts.

Toutes les modifications sont enregistrées au fur et à mesure, si bien que **Close** ne fait rien perdre. La fenêtre se souvient de l'état dans lequel vous l'avez laissée, pour chaque lorebook :
la fois suivante, elle s'ouvre avec les mêmes entrées dans les mêmes onglets, disposés de la même manière (les entrées supprimées entre-temps sont omises). La page du lorebook affiche de nouveau les entrées lorsque la
fenêtre est fermée.

**Modifications faites ailleurs.** Une modification dans un onglet est enregistrée dans l'entrée telle qu'elle est stockée à ce moment-là ; ce qui a été changé
ailleurs (la page du lorebook, la modification en masse, une autre fenêtre) dans les *autres* champs de l'entrée est donc conservé, et l'onglet l'affiche.
Si le **contenu** ou la **note** a été modifié ailleurs depuis que l'onglet l'a affiché, votre texte n'est pas enregistré par-dessus : la ligne
du bas le signale, avec **Keep my text** (enregistrer tout de même le vôtre) et **Load the saved text** (abandonner le vôtre). Une entrée supprimée ailleurs
voit son onglet se fermer.
La fenêtre suit aussi ce qui est enregistré pendant qu'elle est ouverte : lorsqu'un agent ou une autre fenêtre (un autre onglet du navigateur,
l'onglet lorebook de l'histoire) enregistre ou supprime une entrée, la liste est rechargée et l'onglet de cette entrée la montre telle qu'elle est
désormais (l'onglet d'une entrée supprimée se ferme). Un onglet dont le texte attend **Keep my text** ou **Load the saved text** reste
tel quel jusqu'à ce que vous répondiez. Une modification enregistrée dans la seconde même où vous tapez peut encore se croiser avec la vôtre : la ligne du bas pose alors la question comme ci-dessus.

**Agents.** La fenêtre n'est pas proposée tant qu'un agent travaille sur un livre qui utilise le lorebook. Si une exécution démarre pendant que la
fenêtre est ouverte, la fenêtre passe en lecture seule à votre prochaine modification ou lorsque vous changez d'onglet : un bandeau nomme l'agent (et indique
quand votre dernière modification n'a pas pu être enregistrée). Mettez l'exécution en pause ou arrêtez-la, puis cliquez sur **Check again** : les entrées sont chargées telles que
l'exécution les a laissées et vous pouvez de nouveau les modifier.

Les extensions [Lore Generator](../extensions/lore-generator.md) et [Lorebook VCS](../extensions/lorebook-vcs.md) fonctionnent ici
aussi : la baguette se trouve sur les lignes de la liste et sur la ligne du nom d'un onglet d'entrée, le panneau des révisions est au-dessus de la liste et
la barre de révision d'une entrée est dans son onglet.

<a id="tagging-many-at-once"></a>

## Étiqueter plusieurs éléments à la fois

Les deux boutons d'étiquettes de la barre d'outils ouvrent une même fenêtre qui pose une étiquette sur de nombreux éléments, ou la leur retire : **Tag lorebooks** liste
vos lorebooks, **Tag entries** les entrées du lorebook sélectionné. Choisissez le **Tag** (ou tapez-en un nouveau et appuyez sur Enter) ;
la liste montre chaque élément avec ses étiquettes, et les éléments qui ont l'étiquette choisie viennent en premier, avec l'étiquette mise en évidence. Les boutons
**+** et **-** d'une ligne appliquent ou retirent l'étiquette pour cet élément ; cochez plusieurs éléments (la case de l'en-tête les coche tous) et
utilisez **Apply the tag to the checked** ou **Remove the tag from the checked** en bas pour le faire sur tous à la fois. Un élément
sur lequel travaille un agent (un lorebook d'un livre avec un agent en cours d'exécution, et donc toutes ses entrées) est grisé et ne peut pas être modifié
tant que l'exécution n'est pas mise en pause ou arrêtée. La fenêtre permet aussi d'étiqueter des [livres](../books/managing-books.md#tagging-many-books-at-once).
Les étiquettes qu'elle pose sur les entrées sont les étiquettes ordinaires, voir [Étiquettes](entries.md#tags) ; les étiquettes négatives se règlent sur l'entrée elle-même.

![Étiquetage des entrées d'un lorebook](../../images/multi-tag-entries.png)
<a id="using-a-lorebook-in-a-book"></a>

## Utiliser un lorebook dans un livre

Ouvrez le livre et son onglet **Lorebook**, puis choisissez le lorebook dans le champ **Lorebook**. L'éditeur situé en dessous affiche le lorebook : vous pouvez ainsi ajouter et modifier des entrées tout en écrivant. Videz le champ pour écrire sans lorebook.

Un livre utilise un seul lorebook. Pour en utiliser plusieurs, créez un lorebook qui les inclut comme sous-lorebooks, et utilisez celui-là.

Un même lorebook peut servir à autant de livres que vous le souhaitez. Les modifications que vous y apportez s'appliquent à tous ces livres à partir de la prochaine partie générée ; les parties déjà écrites conservent le lore avec lequel elles ont été écrites.

<a id="sub-lorebooks"></a>

## Sous-lorebooks

**Sub Lorebooks** inclut dans ce lorebook les entrées d'autres lorebooks. Voici une organisation typique :

```
"Saga" (used by the books of the series)
 ├─ "World"       places, history, rules of magic
 ├─ "Characters"  the main cast
 └─ "Book 2 notes"
```

- Les sous-lorebooks peuvent avoir leurs propres sous-lorebooks ; tous les niveaux sont inclus.
- Un lorebook peut être le sous-lorebook de plusieurs lorebooks. Lorsqu'il est atteint plus d'une fois, ses entrées ne sont tout de même utilisées qu'une seule fois.
- Un lorebook ne peut pas s'inclure lui-même, ni directement ni par l'intermédiaire d'autres lorebooks : un tel choix est refusé avec le message *Cannot select sub lorebook: cycle detected.*
- Un sous-lorebook désactivé est écarté, avec tout ce qu'il inclut.

![Un lorebook avec deux sous-lorebooks : les tokens avec et sans eux](../../images/lorebook-sub-lorebooks.png)

Les entrées de tous les lorebooks inclus sont réunies et triées selon leur [ordre](entries.md#order-and-insertion), quel que soit le lorebook dont elles proviennent.

<a id="disabling-and-deleting"></a>

## Désactivation et suppression

Décochez **Enabled** pour désactiver un lorebook pendant un temps, par exemple pour voir ce que donne un livre sans lui. Les livres continuent de l'utiliser, et il fonctionne de nouveau dès que vous le recochez.

**Delete Lorebook** retire le lorebook de vos listes. Les livres qui l'utilisaient ne reçoivent plus ses entrées, et les lorebooks qui l'incluaient comme sous-lorebook l'ignorent. Les données restent dans la base de données jusqu'à ce qu'un administrateur lance le [nettoyage](../administration/cleanup.md), et d'ici là vous pouvez restaurer le lorebook depuis la [corbeille](../trash.md) ; les copies présentes dans les [sauvegardes de livres](../books/backups.md) et les fichiers exportés ne sont pas concernés.
