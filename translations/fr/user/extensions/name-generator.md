---
label: Générateur de noms
order: 7
---

# Générateur de noms

Donne au modèle un moyen de demander des noms au lieu de les inventer. Les noms proviennent de listes de noms réels — prénoms et noms de famille de nombreux pays, lieux, divinités, monstres, médicaments, entreprises, aliments, et bien d'autres — et sont recréés par une chaîne de Markov, de sorte qu'ils sonnent comme ceux de leur catégorie sans en être des copies.

L'extension n'a pas d'écran propre et rien à configurer. D'autres extensions proposent ses fonctions au modèle ; pour l'instant, il s'agit du [Lore Generator](lore-generator.md#tools) et de l'[Arc Outline](arc-outline.md), où vous choisissez les catégories que le modèle peut utiliser (voir [Outils pour le modèle](tools.md)) ; sa suite est *Name generator*, à côté du *Name provider* du [Name provider](name-provider.md), qui distribue des noms réels au lieu de noms inventés.

![Choix des catégories de noms dans la fenêtre Tools du Lore Generator](../../images/tools-dialog.png)

<a id="what-the-model-can-do"></a>

## Ce que le modèle peut faire

| Fonction | Ce qu'elle fait |
|---|---|
| `list_name_categories` | Liste les catégories de noms ; avec un `filter`, seulement celles dont le nom contient ses mots. |
| `generate_names` | Crée jusqu'à 100 nouveaux noms d'une catégorie. En option, avec une longueur minimale et maximale. |

Sans longueur indiquée, les noms ont la longueur habituelle des noms de cette catégorie (une catégorie de longs noms d'entreprises donne de longs noms, une catégorie de prénoms courts en donne des courts). Le modèle peut demander d'autres longueurs, entre 2 et 30 lettres. Une petite catégorie peut renvoyer moins de noms que demandé, parce que la chaîne finit par ne plus en trouver de différents. Le modèle est libre de choisir l'un des noms, de le modifier ou d'en combiner deux ; voir l'indication de la suite *Name generator* dans la [fenêtre des outils](tools.md#choosing-the-tools).

<a id="commands"></a>

## Commandes

Les mêmes noms sont disponibles sous forme de [commandes](../commands/index.md), pour la ligne de commande et pour les [agents](../agents.md), qui peuvent les utiliser dans leurs propres prompts (par exemple pour `/generate-lore-entry` du [Lore Generator](lore-generator.md)) :

| Commande | Ce qu'elle fait |
|---|---|
| `/list-name-categories [<filter>]` | Liste les catégories sous forme de tableau JSON ; avec un filtre, seulement celles dont le nom contient tous ses mots (chacun au début d'un mot, dans n'importe quel ordre, sans tenir compte de la casse : `chad male` trouve *Africa - Central Africa - Chad - Male* mais pas *…Female*). |
| `/generate-names category count [min_length [max_length]]` | Crée jusqu'à 100 noms de la catégorie et les renvoie sous forme de tableau JSON. Des noms différents à chaque fois. |

Les deux ne font que lire.

<a id="categories"></a>

## Catégories

Il y a environ 1270 catégories. Leurs noms disent ce qu'elles sont :

- **Prénoms et noms de famille du monde**, tirés de l'Onomastikon de Kate Monk : `Europe Western - France - Surnames`, `Ancient World - Egypt - Male`, `India - Hindu Gods - Goddesses`. Il y en a plusieurs centaines.
- **Noms de famille de 75 pays**, les noms de famille romanisés du [jeu de données des noms populaires par pays](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0) : `Armenia - Surnames`, `Japan - Surnames`, `Kosovo - Surnames`. Ce sont de petites listes (de 6 à environ 150 noms), les chaînes restent donc courtes et les nouveaux noms sont proches des vrais ; pour les vrais noms eux-mêmes, utilisez le [Name provider](name-provider.md).
- **Listes issues d'autres collections** : dieux, anges, démons, cités et États antiques, empereurs, planètes (fantasygen), Corpora (animaux, tarot, noms de Tolkien, maisons de Game of Thrones, médicaments, hôpitaux, tissus, pierres précieuses, langages de programmation...) et markov-namegen-lib (Pokemon, dragons, cocktails, banques, noms de lieux romains...).

<a id="groups"></a>

### Groupes

Environ 170 entrées sont des **groupes** de catégories. Ils réunissent les nombreuses petites listes d'une langue, si bien que vous demandez `German - Male` au lieu de choisir entre *Germany - Germanic - Male*, *Germany - Biblical - Male*, *Austria - First names - Male* et les autres. Ils sont listés comme n'importe quelle catégorie, et un groupe compte pour un seul élément dans la [fenêtre des outils](tools.md). Les groupes :

- **Par langue**, chacun sous la forme `- Male`, `- Female` et `- Surnames` là où de telles listes existent : allemand, français, espagnol (les noms de famille incluent l'Amérique latine), italien, portugais, néerlandais, scandinave, fennique, balte, irlandais, écossais, gallois, celtique (tous ceux-là réunis), slave occidental, oriental et méridional, grec, hongrois, roumain, albanais, caucasien, turcique, persan, arabe, juif, hindou (les quatre listes alphabétiques de noms masculins réunies en une seule), sud-asiatique, sud-est asiatique, malais-indonésien, polynésien et les régions africaines (Ouest, Est, Sud, Nord, Centre). `Chinese`, `Japanese`, `Korean` et `Vietnamese` ont `- Surnames`.
- **Tous genres** : `<Language> - Forenames` (`German - Forenames`, `Spanish - Forenames`, `Celtic - Forenames`...) prend les listes masculines et féminines de la langue ainsi que ses listes de noms valables pour les deux genres, de sorte qu'un appel renvoie un mélange de noms d'hommes et de femmes (les proportions suivent la taille des listes, le plus souvent entre la moitié et les trois quarts d'hommes). Le chinois, le japonais, le coréen et le vietnamien l'ont aussi. Les langues où le mélange serait déséquilibré (turcique, sud-asiatique, afrique de l'Ouest et australe, malais-indonésien) n'ont que les groupes masculin et féminin.
- **Du passé** : anglo-saxon, germanique médiéval, anglais médiéval, Proche-Orient ancien.
- **Amérindiens** : `Native American - Male`, `- Female` et `- Surnames` (les catégories d'Amérique du Nord de l'Onomastikon : Apache, Sioux, Iroquois, Cherokee, Inuit...) et de même pour l'Amérique centrale et du Sud (aztèque, maya, inca, amazonien).
- **Autres** : `English - Surnames` (patronymes, métiers, lieux...), `Saints`, `Deities`, `Fantasy Creatures`, `Game of Thrones Houses`.

Pour chaque nom, l'extension choisit d'abord au hasard l'une des catégories du groupe, puis crée le nom avec la chaîne de cette catégorie (avec ses longueurs habituelles). Un nom sonne ainsi comme issu d'un seul peuple et d'une seule langue au lieu d'être un mélange de tous, et un même appel renvoie des noms de plusieurs d'entre eux. Les listes des pays, qui sont divisées par origine ou par lettre, sont choisies selon leur taille (une liste de 600 noms est choisie plus souvent qu'une de 10) ; dans les groupes de langues et de pays entiers (turcique, caucasien, balte, polynésien, les régions africaines, amérindiens...), chaque membre a la même chance. Les sources de certains groupes sont courtes et en partie des traductions anglaises (*Calf-Woman*), les noms sont donc grossiers.
Un groupe est une ligne dans `name-groups.json` (les membres et la façon dont ils sont choisis), voir le [README du plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md#groups).

Chaque catégorie a une chaîne de la longueur qui lui convenait le mieux (les listes courtes ont des chaînes courtes, qui répètent moins les originaux) et les longueurs habituelles de ses noms. Les listes elles-mêmes ne font pas partie de Marginalia : seules les probabilités en font partie, les noms originaux ne peuvent donc pas être extraits de l'extension. Certaines des sources ont leurs propres licences, voir le [README du plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md).

<a id="usage"></a>

## Utilisation

Chargez l'extension dans *Admin → Extensions*. Elle s'applique à la génération suivante ; les extensions qui l'utilisent la trouvent dès qu'elle est chargée, même si elle est installée après elles ou déchargée puis réinstallée — il n'est pas nécessaire de redémarrer le Lore Generator. Sans elle et sans les autres suites, le Lore Generator n'a pas de bouton *Tools*.
