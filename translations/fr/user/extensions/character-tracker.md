---
label: Suivi des personnages
order: 19
---

# Suivi des personnages

La distribution de votre livre dans la barre latérale : une liste de personnages avec une accroche, une note, une icône et une couleur, les relations qui les unissent et une carte de ces relations.

<a id="the-characters-tab"></a>

## L'onglet Characters

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Characters** à côté de *Outline*. Au-dessus de la liste se trouve une ligne de boutons : **Add** (un nouveau personnage), un menu pour l'importation d'entrées du lorebook, la **Relationship map** et un bouton en forme de bulle pour le prompt (survolez-les pour voir leurs noms).

Le bouton en forme de bulle ouvre une petite fenêtre avec **In prompt**, **Depth** et un rôle, comme pour la [Note de l'auteur](authors-note.md) ; le bouton est vert tant que les personnages sont dans le prompt. Lorsque *In prompt* est coché, chaque génération reçoit les personnages sous forme de message : une ligne avec le nom, l'accroche entre parenthèses et la note de chaque personnage, puis une liste des relations (`Mara -> Tomas: employs`, `<->` quand la relation va dans les deux sens). *Depth* est le nombre de messages qui le suivent (`0` tout à la fin, après vos instructions, `1` juste avant elles) et le rôle est *System*, *Assistant* ou *User*. Les tokens de ce texte sont pris sur la place réservée à l'histoire. Rien n'est inséré tant que le livre n'a aucun personnage. Les réglages sont enregistrés avec le livre.

Le bouton en forme de baguette magique, placé entre les deux, propose les éléments de menu **Import lore entries as characters** et **Import characters from lore with AI**, voir [ci-dessous](#importing-characters-from-the-lorebook).

La liste est triée par nom. Chaque personnage est affiché sur sa propre couleur, avec son **nom** et, en dessous, son **accroche** en plus petits caractères (deux lignes au maximum). Les boutons d'un personnage :

| Bouton | |
|---|---|
| chevron | Déplie le personnage pour afficher son **icône** et sa **note**. |
| stylo | Ouvre le personnage dans la boîte de dialogue. |
| corbeille | Supprime le personnage et toutes ses relations, après confirmation. |

Les personnages sont enregistrés avec le livre dès que vous les modifiez ; ils sont donc inclus dans ses sauvegardes.

![L'onglet Characters](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Choisir les personnages d'un tour

Le formulaire du [nouveau tour](../books/story-editor.md) comporte les champs **POV character** et **Present characters**. Ils restent en texte libre, mais chacun se termine par un bouton avec une icône de personne qui affiche la liste des personnages du livre, triés par nom. Un nom choisi dans la liste de **POV character** remplace le contenu du champ ; un nom choisi dans la liste de **Present characters** est ajouté à la fin, après une virgule, sauf s'il y figure déjà. La liste est lue au moment où vous l'ouvrez : un personnage que vous venez d'ajouter s'y trouve donc. Vous pouvez toujours saisir n'importe quel nom, et un nom présent dans le champ n'a pas besoin d'être un personnage du livre.

<a id="the-character-dialog"></a>

## La boîte de dialogue du personnage

**Add** (le bouton avec le signe plus ; son infobulle indique *Add new character*) et le stylo ouvrent la même boîte de dialogue :

| Champ | |
|---|---|
| **Name** | Obligatoire. |
| **Tagline** | Quelques mots sur le personnage, affichés dans la liste et sur la carte. |
| **Note** | Tout ce dont vous voulez vous souvenir. |
| **Icon** | Téléversez une image PNG, JPEG ou GIF. Elle est réduite à 200 x 200 pixels au maximum, en conservant ses proportions. |
| **Color** | Couleur de fond du personnage dans la liste et sur la carte. |

Les champs sont appliqués avec **Save**.

![Un personnage et ses relations](../../images/plugin-charactertracker-dialog.png)

Si vous appuyez sur **Cancel** (ou Esc) alors que des modifications ne sont pas enregistrées, y compris une relation que vous avez remplie sans l'avoir encore ajoutée, l'application vous demande si vous voulez les abandonner.

![La question posée lorsqu'on annule un personnage dont les modifications ne sont pas enregistrées](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Relations

Lorsque vous ouvrez un personnage existant, la boîte de dialogue affiche aussi ses relations : celles qui partent du personnage (`→`), celles qui pointent vers lui (`←`) et celles à sens unique (`↔`), chacune avec un nom et une accroche. Le bouton en forme de corbeille supprime une relation.

Pour en ajouter une, recherchez l'autre personnage, choisissez la **Direction** (*this character → other*, *other → this character* ou *both ways*), saisissez un **Name** (par exemple *emploie*, *amis*) et éventuellement une **Tagline**, puis appuyez sur **Add relationship** (le bouton se trouve au-dessus de ces champs). Les relations sont enregistrées immédiatement. Un nouveau personnage peut recevoir des relations une fois qu'il a été enregistré.

<a id="importing-characters-from-the-lorebook"></a>

## Importer des personnages depuis le lorebook

Si vos personnages figurent déjà dans le lorebook, le menu de la baguette magique les crée pour vous. **Import lore entries as characters** ouvre une boîte de dialogue avec les entrées du lorebook du livre et de tous ses sous-lorebooks, triées selon leur *order*. Chacune affiche son nom et une case à cocher, ainsi qu'une icône **i** qui montre le contenu de l'entrée dans une petite fenêtre, pour un coup d'œil rapide avant de vous décider ; la case située dans l'en-tête de la liste les coche ou les décoche toutes. **Import** crée un personnage portant le nom de chaque entrée cochée (l'accroche, la note, l'icône et la couleur restent vides, à vous de les remplir), **Close** ferme sans rien importer.

Les entrées ne sont pas comparées aux personnages que vous avez déjà : importer deux fois la même entrée crée deux personnages.

![Importation de personnages depuis le lorebook](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Avec un modèle

**Import characters from lore with AI** confie à un modèle la lecture du lorebook et la rédaction des personnages à votre place : leur nom, leur accroche, leur note et une couleur qui leur convient, ainsi que, si vous le souhaitez, les relations qui les unissent. Il lit toutes les entrées du lorebook du livre et de ses sous-lorebooks, y compris celles qui portent sur des lieux ou des événements, car un personnage peut n'être mentionné que dans l'entrée consacrée à autre chose.

| Champ | |
|---|---|
| model | Le modèle et le protocole à utiliser ; au départ, le modèle du livre (votre modèle par défaut si le livre n'en a pas). |
| **Also import the relationships between the characters** | Le modèle rédige aussi les relations qu'il trouve dans le lore (*père de*, *emploie*, *amis*...). La boîte de dialogue mémorise votre choix. |
| **Extra instructions** | Ajoutées au prompt pour cette importation uniquement, par exemple *seulement les personnages principaux* ou *rédige les notes en anglais*. |

**Read the lore** (ou <kbd>Ctrl/Cmd+Enter</kbd> dans *Extra instructions*) lance l'opération. Un lorebook volumineux est envoyé en plusieurs requêtes, avec à chaque fois autant de contenu que le modèle peut en recevoir ; chaque requête reçoit aussi la liste des personnages que vous avez et de ceux trouvés jusque-là, pour que le modèle utilise les mêmes noms et ne liste pas deux fois un personnage. La boîte de dialogue indique la requête en cours et le nombre de personnages que le modèle a rédigés ; le bouton devient **Stop**, qui met fin à l'importation et conserve ce qui a été trouvé jusque-là. Une requête qui échoue, ou dont la réponse est illisible, est signalée sous le bouton.

La boîte de dialogue affiche ensuite ce qu'elle a trouvé, tout étant coché :

- **Characters** : les nouveaux personnages (*New*) et ceux que vous avez déjà dont l'accroche ou la note est encore vide, ou dont la couleur est celle par défaut (*Fills empty fields*). Un personnage est reconnu à son nom, sans tenir compte de la casse ni des espaces. Seuls les champs vides de vos personnages sont remplis ; une accroche ou une note que vous avez écrite n'est jamais modifiée. Les personnages déjà présents dans le suivi et auxquels il n'y a rien à ajouter ne sont pas listés ; la ligne située au-dessus de la liste en donne le nombre. Survolez une note pour la lire en entier.
- **Relationships** (si vous les avez demandées) : les relations que le livre n'a pas encore, chacune avec ses personnages (`→` de l'un vers l'autre, `↔` dans les deux sens), son nom et son accroche.

![L'importation depuis le lore : les personnages trouvés par le modèle, les nouveaux et ceux qu'il complète](../../images/plugin-charactertracker-lore-import.png)

Décochez ce dont vous ne voulez pas et appuyez sur **Import**. Une relation concernant un nouveau personnage que vous avez décoché n'est pas importée. Relancer l'importation plus tard n'ajoute que les nouveautés.

Le prompt correspond à **Prompt of the import from lore** dans *Settings → Extension Settings → Character Tracker* ; laissez-le vide pour utiliser le prompt intégré (affiché dans le champ). Il indique au modèle ce qu'il doit chercher ; le plugin ajoute ensuite le format de la réponse, votre prompt n'a donc pas besoin de décrire le JSON. Le modèle répond en JSON selon un schéma ; un modèle dont le fournisseur n'accepte pas de schéma ne connaît le format que par le prompt.

**Tokens of lore per request**, juste à côté, limite la quantité de lorebook placée dans une requête. S'il est vide, on envoie autant que le contexte du modèle le permet (sa taille et celle de sa réponse sont tirées des réglages de l'IA ; quand l'IA n'a pas de taille de contexte, environ 8000 tokens). Un nombre plus petit produit davantage de requêtes avec des réponses plus courtes, ce qui aide un modèle qui perd le fil d'une longue liste.
<a id="the-relationship-map"></a>

## La carte des relations

**Relationship map** affiche toutes les relations du livre sous forme de graphe. Chaque personnage qui a une relation est
un cercle portant son icône (ou un rectangle s'il n'en a pas) sur sa couleur, avec son nom et son accroche ; chaque relation est une flèche
entre deux personnages, avec son nom et son accroche. Une flèche pointe vers la cible ; une relation unidirectionnelle a une
flèche aux deux extrémités. Les personnages sans relation ne figurent pas sur la carte.

![La carte des relations](../../images/plugin-charactertracker-map.png)

Les personnages sont disposés en anneaux autour d'un personnage, qui est au départ celui qui a le plus de relations : les
personnages auxquels il est lié sont sur le premier anneau, les leurs sur le deuxième, et ainsi de suite. **Double-cliquez sur un personnage** pour
réorganiser la carte autour de lui. Vous pouvez aussi faire glisser les personnages, déplacer la carte et zoomer avec la molette de la souris.

<a id="commands"></a>

## Commandes

Les personnages sont aussi accessibles par des [commandes](../commands/index.md), pour la ligne de commande et pour les [agents](../agents.md). Elles agissent sur
le livre ouvert (pour un agent : sur sa copie de travail), et un onglet Characters ouvert affiche aussitôt la modification. Un personnage est
désigné par son **nom** (la casse n'a pas d'importance), ou par son **numéro** dans `/list-characters` (l'ordre des noms) lorsque deux
personnages portent le même nom. Une relation est désignée par son numéro dans `/list-character-relations`. Une commande qui modifie un
personnage ne change que les champs que vous lui donnez ; un texte vide efface une accroche ou une note. L'icône ne peut être définie que dans la
boîte de dialogue.

| Commande | Ce qu'elle fait |
|---|---|
| `/list-characters` | Les personnages classés par nom : accroche, couleur, présence d'une note, nombre de relations. Lecture seule. |
| `/get-character character` | Un personnage avec sa note et ses relations. Lecture seule. |
| `/create-character name [tagline [note [color]]]` | Ajoute un personnage. `color` est `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Modifie un personnage. |
| `/delete-character character` | Supprime un personnage et ses relations, après confirmation. |
| `/list-character-relations [character]` | Les relations, ou celles d'un seul personnage. Lecture seule. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Ajoute une relation de `source` vers `target` (*emploie*), ou avec `bidirectional` `true` une relation dans laquelle ils sont sur un pied d'égalité (*amis*). |
| `/update-character-relation relationship [name [tagline]]` | Modifie le nom ou l'accroche d'une relation. |
| `/delete-character-relation relationship` | Supprime une relation, après confirmation. |
| `/character-tracker-map` | Les personnages et leurs relations sous la forme du texte que reçoit le prompt. Lecture seule. |

`character-tracker-map` est conçue pour la [macro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands) : placez-la dans le
modèle principal, le prompt utilisateur ou une entrée de lorebook pour mettre les personnages à l'endroit voulu dans le prompt, à la place (ou
en plus) de l'insertion automatique de l'onglet Characters. Elle correspond toujours à l'état actuel des personnages, que
l'insertion soit activée ou non.

Ajouter et modifier ne détruit rien ; seules les commandes `delete` sont destructrices, et un agent peut être réglé pour vous demander votre accord avant de les utiliser.

L'[assistant d'intrigue](arc-outline.md) de l'Arc Outline utilise les mêmes commandes lorsque vous cochez ses outils **Characters**, ce qui vous permet de développer la distribution tout en discutant de l'intrigue.

<a id="phone"></a>

## Téléphone

L'onglet se trouve dans le tiroir de l'histoire, à côté du plan, comme l'[Author's Note](authors-note.md). Les boutons pour le
personnage point de vue (POV) et les personnages présents figurent aussi dans le formulaire de nouveau tour sur téléphone.
