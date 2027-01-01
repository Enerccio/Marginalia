---
label: Appellations
order: 33
---

# Appellations

La façon dont les personnages d'un livre s'appellent entre eux : prénom, nom de famille, surnom, *Professeur*, *Sensei*, *-san*. Vous la renseignez une seule fois, pour chaque paire de personnages, et le modèle la reçoit à chaque génération. Ainsi, un personnage ne dit pas *Tom* dans un chapitre et *M. Hale* dans le suivant.

<a id="the-forms-of-address-tab"></a>

## L'onglet Appellations

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) comporte un onglet **Appellations** à côté de *Plan*. Les modifications sont enregistrées dans le livre à mesure que vous les faites et utilisées à la génération suivante.

![L'onglet Appellations](../../images/plugin-formsofaddress.png)

1. Ajoutez les personnages : **Importer des personnages** propose ceux du [Character Tracker](character-tracker.md) et les entrées des [lorebooks](../lorebooks/index.md) du livre, vous cochez ceux que vous voulez. **Ajouter un personnage** en ajoute un par son nom.
2. Remplissez la matrice. Une **ligne** correspond au personnage qui parle, une **colonne** à celui à qui l'on s'adresse, si bien que les deux sens d'une paire forment deux champs : Mizuki dit *Hájek-san*, Tomáš dit *Mizuki*.

Écrivez dans un champ ce que dit le personnage qui parle. Plusieurs formes se séparent par des virgules, et vous pouvez préciser quand chacune s'emploie : `Captain, in private Rin`. Pendant que vous tapez, le champ propose les noms que les autres donnent à ce personnage ainsi que les différentes parties de son nom. Laissez un champ vide quand cela n'a pas d'importance : seuls les champs remplis sont envoyés au modèle.

Un clic sur un nom permet de renommer le personnage (les formes sont conservées) ou de le supprimer avec toutes ses formes.

!!!
Un double clic sur l'onglet l'affiche seul dans tout l'éditeur, ce qui est utile avec une distribution nombreuse. Un nouveau double clic fait réapparaître l'histoire.
!!!

<a id="importing-characters"></a>

## Importer des personnages

![Importer des personnages](../../images/plugin-formsofaddress-import.png)

Un lorebook contient aussi des lieux et des objets, c'est pourquoi rien n'est coché au départ ; l'infobulle d'un nom affiche le texte de son entrée. L'importation ne copie que les noms. Les personnages qui figurent déjà dans la matrice ne sont pas proposés, vous pouvez donc importer à nouveau lorsque le livre en compte de nouveaux.

<a id="where-it-goes-in-the-prompt"></a>

## Où elles se placent dans le prompt

| Champ | |
|---|---|
| **Insérer dans le prompt** | Active ou désactive l'insertion sans supprimer les formes. |
| **Profondeur d'insertion** | L'endroit où vont les formes, compté en messages à partir de la fin du prompt : `0` - après les instructions du tour (le tout dernier message), `1` - juste avant elles, `2` - avant la dernière partie de l'histoire, et ainsi de suite. Une grande profondeur les place juste après le prompt système. |
| **Rôle** | Indique si elles sont envoyées comme message *Système*, *Utilisateur* ou *Assistant*. |

Sous les champs figure une estimation de la taille en tokens, lesquels sont pris sur la place réservée à l'histoire. Toutes les paires remplies sont envoyées, une grande matrice en consomme donc davantage.

<a id="the-forms-as-a-macro"></a>

## Les formes sous forme de macro

Au lieu de l'insertion automatique, vous pouvez placer les formes vous-même à l'aide d'une [macro](../templates/macros.md#commands), dans le modèle principal, le prompt utilisateur ou une entrée de lorebook :

| Macro | Résultat |
|---|---|
| {%{`{{command::forms-of-address}}`}%} | Les formes de tous les personnages. |
| {%{`{{command::forms-of-address::{{presentCharacters}}}}`}%} | Seulement celles échangées entre les **Personnages présents** du tour. Vous pouvez aussi écrire des noms, séparés par des virgules. |

Une partie d'un nom suffit : *Rin* trouve *Rin Kobayashi*. La macro fonctionne que **Insérer dans le prompt** soit activé ou non : désactivez donc cette option quand vous utilisez la macro, sans quoi le modèle reçoit les formes deux fois.

Les [agents](../agents.md) peuvent lire les formes avec la même commande, `forms-of-address`.

<a id="storage"></a>

## Stockage

Les formes sont enregistrées avec le livre, elles font donc partie des [sauvegardes de livre](../books/backups.md) et des copies.
