---
label: Name provider
order: 6
---

# Name provider

Fournit au modèle de vrais noms parmi lesquels choisir au lieu d'en inventer : les prénoms et noms de famille les plus courants de nombreux pays. Là où le [Name generator](name-generator.md) fabrique de nouveaux noms qui ne font que sonner comme une catégorie, cette extension distribue des noms qui existent, chacun avec sa graphie originale à côté de la forme romanisée : `Satō` et `佐藤`.

L'extension n'a pas d'écran propre ni rien à configurer. D'autres extensions proposent ses fonctions au modèle : le [Lore Generator](lore-generator.md#tools) et l'[Arc Outline](arc-outline.md), où vous choisissez les listes que le modèle peut utiliser. Sa suite est *Name provider* dans la [fenêtre des outils](tools.md), à côté de celle de *Name generator*, et vous pouvez cocher des listes des deux, d'une seule ou d'aucune.

<a id="what-the-model-can-do"></a>

## Ce que le modèle peut faire

| Fonction | Ce qu'elle fait |
|---|---|
| `list_real_name_lists` | Énumère les listes de noms ; avec un `filter`, seulement celles dont le nom contient ses mots. |
| `pick_real_names` | Tire au hasard jusqu'à 100 noms différents d'une liste. Chaque nom est une paire : le nom romanisé et le nom original. |

Une liste qui contient moins de noms que demandé les renvoie tous. Le modèle est invité (voir l'indication de la suite *Name provider* dans la [fenêtre des outils](tools.md#choosing-the-tools)) à choisir un nom parmi ceux qu'il reçoit et à l'écrire tel qu'il a été renvoyé, avec l'original à côté lorsque cela convient à l'univers ; il peut associer un prénom à un nom de famille du même pays.

<a id="commands"></a>

## Commandes

Les mêmes noms sont disponibles sous forme de [commandes](../commands/index.md), pour la ligne de commande et pour les [agents](../agents.md), qui peuvent les utiliser dans leurs propres prompts (par exemple pour `/generate-lore-entry` du [Lore Generator](lore-generator.md)) :

| Commande | Ce qu'elle fait |
|---|---|
| `/list-real-name-lists [<filter>]` | Énumère les listes sous forme de tableau JSON ; avec un filtre, seulement celles dont le nom contient tous ses mots (chacun au début d'un mot, dans n'importe quel ordre, sans tenir compte de la casse). |
| `/pick-real-names list count` | Tire au hasard jusqu'à 100 noms de la liste et les renvoie sous forme de tableau JSON de paires : le nom romanisé et le nom original. |

Les deux ne font que lire.

<a id="lists"></a>

## Listes

Il existe environ 180 listes, nommées `<Country> - Surnames` et `<Country> - Forenames` : les noms de famille de 75 pays et les prénoms de 106 (`Japan - Surnames`, `Czechia - Forenames`, `Kosovo - Surnames`). Les prénoms des deux genres sont réunis dans une même liste. Une liste compte de 5 à environ 150 noms, les plus courants du pays. Les noms ne sont pas créés de toutes pièces : un nom que vous obtenez est un nom que des gens portent.

Quelques dizaines d'entrées sont des **groupes** de listes par langue : `<Language> - Forenames` et `<Language> - Surnames` pour l'espagnol (18 pays), le portugais, le français, l'allemand, l'anglais, l'arabe, le slave occidental, oriental et méridional, le germanique septentrional, le nordique, l'ouralien, le balte, le turcique, le persan, le chinois, l'Asie du Sud, l'Asie du Sud-Est, le Caucase, l'albanais et le roumain (là où de telles listes existent). Ils sont énumérés comme n'importe quelle liste et comptent pour un seul élément dans la [fenêtre des outils](tools.md). Chaque nom d'un groupe est tiré de l'une de ses listes choisie au hasard, chaque pays ayant la même chance ; ainsi, une demande de 20 noms en donne de plusieurs pays, jamais deux fois le même. Les pays où l'on parle plusieurs langues (Belgique, Luxembourg, Malte, Andorre) ne figurent dans aucun groupe. Un groupe tient en une ligne dans `name-groups.json`, voir le [README du plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-provider/README.md#groups).

Les données proviennent du [jeu de données des noms populaires par pays](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0), qui les tire des listes de Wikipédia des noms de famille les plus courants et des prénoms les plus donnés. Les noms écrits dans des écritures non latines (chinois, japonais, coréen, arabe, cyrillique...) ont une romanisation, soit issue de la source, soit produite par traduction automatique ; vérifiez donc la graphie lorsqu'elle compte.

<a id="usage"></a>

## Utilisation

Chargez l'extension dans *Admin → Extensions*. Elle s'applique à la génération suivante, y compris lorsqu'elle est installée après les extensions qui l'utilisent, ou déchargée puis réinstallée. Sans elle et sans les autres suites, il n'y a pas de bouton *Tools*.
