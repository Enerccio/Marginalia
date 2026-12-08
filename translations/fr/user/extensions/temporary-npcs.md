---
label: PNJ temporaires
order: 30
---

# PNJ temporaires

Des personnages secondaires pour les prochaines scènes (un aubergiste, un garde, le capitaine d'un navire), consignés sous la forme d'un nom et d'un texte,
comme de petites entrées de lorebook. Vous cochez ceux que le modèle doit connaître en ce moment ; les PNJ cochés sont placés dans le prompt de chaque
tour du livre jusqu'à ce que vous les décochiez, sans mots-clés de lorebook ni règles d'activation.

<a id="the-temporary-npcs-tab"></a>

## L'onglet Temporary NPCs

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **PNJ temporaires** (dans le tiroir de l'histoire
sur un téléphone). Il répertorie tous les PNJ que le livre peut utiliser :

- les PNJ de **tous mes livres**, partagés par tous les livres que vous écrivez,
- les PNJ de chaque **dossier** dans lequel se trouve le livre (et des dossiers parents), partagés par les livres de ce dossier,
- les PNJ de **ce livre**.

Chaque ligne indique le nom, le début du texte et l'endroit où le PNJ est conservé. La case à cocher placée devant lui ajoute le PNJ
au prompt des tours de ce livre. La coche est enregistrée livre par livre : un PNJ de tous mes livres peut être coché dans un livre et pas
dans un autre.

| Commande | |
|---|---|
| **Insertion** | L'endroit du prompt où vont les PNJ cochés, voir [ci-dessous](#where-they-go). Enregistré pour chaque livre. |
| **Rechercher** | Affiche uniquement les PNJ dont le nom ou le texte contient tous les mots que vous saisissez. |
| **Ajouter** | Un nouveau PNJ. Choisissez où il est conservé (**Conservé pour**), puis donnez-lui un nom et un texte. |
| **Modifier** | Modifie le PNJ sélectionné (ou double-cliquez dessus). Changer **Conservé pour** le déplace vers ce niveau. |
| **Supprimer** | Supprime le PNJ sélectionné. Un PNJ de tous mes livres ou d'un dossier disparaît aussi pour les autres livres. |
| **Déplacer vers** | Déplace le PNJ sélectionné vers tous mes livres, vers l'un des dossiers du livre ou vers ce livre. Il reste coché. |
| **Tout décocher** | Retire tous les PNJ du prompt de ce livre. |

Sous **Insertion**, l'onglet indique combien de PNJ sont cochés et environ combien de tokens ils occupent.

<a id="writing-an-npc-with-the-lore-generator"></a>

## Rédiger un PNJ avec le Lore Generator

Lorsque le [Lore Generator](lore-generator.md) est installé, la boîte de dialogue du PNJ comporte un bouton **Écrire avec le générateur de lore**. Il
ouvre la fenêtre du Lore Generator pour le PNJ, avec tout ce qu'elle propose pour une entrée de lore : vos prompts de génération enregistrés, les
outils, le modèle, la génération et le compactage. Le modèle lit tout le lore du livre. **Utiliser le texte**, en bas
de la fenêtre, place le texte compacté dans le champ **Texte** du PNJ et ferme la fenêtre ; cliquez sur **Enregistrer** dans le PNJ pour le conserver. Le
livre doit pour cela avoir un lorebook.

<a id="where-they-go"></a>

## Où ils sont insérés

Les PNJ cochés sont écrits les uns après les autres, chacun avec son nom sur une ligne à part (`### Name`), suivi de son texte.

| Insertion | |
|---|---|
| **Avec le lore** | Ajoutés après les entrées de lorebook activées, ils font donc partie de {%{`{{backgroundLore}}`}%} du modèle principal. C'est le réglage par défaut. |
| **Avant les instructions du tour** | Placés devant le prompt utilisateur, comme une entrée de lorebook insérée en *Before User Prompt*. |
| **Only where a template has {%{`{{temporary-npcs}}`}%}** | Ils ne sont pas insérés d'eux-mêmes : c'est vous qui les placez avec la variable de modèle. |

La variable {%{`{{temporary-npcs}}`}%} affiche les PNJ cochés du livre dans n'importe quel [modèle](../templates/templates.md)
(le modèle principal, le prompt utilisateur, une entrée de lorebook, les prompts de résumé), quel que soit le choix fait pour **Insertion**. Si vous
l'utilisez avec *With the lore* ou *Before the instructions*, le modèle reçoit les PNJ deux fois : choisissez donc dans ce cas *Only where a template
has it*. Les PNJ non cochés ne sont jamais envoyés.

<a id="storage"></a>

## Stockage

Les PNJ de tous mes livres sont conservés dans vos paramètres utilisateur, ceux d'un dossier avec le dossier, ceux d'un livre (avec les
coches et le mode d'insertion) avec le livre : chacun est ainsi inclus dans les sauvegardes de son propre niveau.
