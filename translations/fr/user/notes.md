---
label: Notes
order: 950
icon: note
---

# Notes

Vos notes forment un petit wiki personnel : des pages avec un titre, des étiquettes et un texte en Markdown, reliées entre elles comme les pages de
Wikipedia. Les **notes globales** vous appartiennent, et non à un livre ; on peut les ouvrir depuis n'importe où dans l'application. Un livre peut aussi
avoir ses propres pages (l'extension [Story Notes](extensions/story-notes.md) les affiche dans l'éditeur de récit) ; les deux se parcourent et s'écrivent de la même façon,
et un lien peut mener de l'une à l'autre.

<a id="opening-the-global-notes"></a>

## Ouvrir les notes globales

Le bouton rond avec la note adhésive ouvre vos notes globales à côté de ce que vous faites : la liste des livres, l'éditeur de récit, une boîte de
réglages. La page et ses boîtes de dialogue se décalent pour leur faire place, si bien que vous pouvez lire une note et écrire en même temps. Le même
bouton les referme. Faites glisser le bord des notes pour les élargir ou les rétrécir ; la largeur est mémorisée dans votre navigateur. Sur téléphone,
les notes remontent depuis le bas de l'écran.

La première fois que vous les ouvrez, vous voyez la **Page d'accueil**, créée vide pour vous : un bon endroit pour des liens vers les pages que vous
utilisez le plus.

<a id="reading-and-browsing"></a>

## Lecture et navigation

Une page s'affiche comme on la lirait : son titre, ses étiquettes et son texte. Chaque `[[link]]` du texte peut être cliqué et ouvre la page qu'il désigne ; un
lien vers une page qui n'existe pas encore ouvre un espace réservé avec **Créer**, qui crée cette page. Sous le texte figurent les pages qui **renvoient
ici**.

Les boutons à côté des onglets permettent de revenir à la page d'où vous venez (**back**), d'aller à la **Page d'accueil**, et de commencer une
**new page**.

| Onglet | |
|---|---|
| **Lire** | La page telle que décrite ci-dessus. |
| **Modifier** | Le titre, les étiquettes (séparées par des virgules), le texte en Markdown et *Visible par les assistants*. **Enregistrer** l'enregistre, **Annuler** revient à la lecture, **Supprimer la page** la supprime (la page d'accueil ne peut pas être supprimée). Quitter une page modifiée demande confirmation avant d'abandonner les changements. |
| **Toutes les pages** | Toutes les pages de ces notes, par titre, avec la première ligne du texte et les étiquettes ; d'autres se chargent au fil du défilement. Cliquez sur une pour la lire. |
| **Rechercher** | Cherche dans les titres, les étiquettes et le texte de **toutes** vos pages, les globales comme celles de chaque livre ; un résultat venant d'ailleurs indique où il se trouve. Les mots de la requête doivent tous figurer dans une page ; `"two words"` cherche les mots ensemble et `drag*` les mots qui commencent par *drag*. |

Un titre est unique parmi les pages d'un même jeu de notes (la casse n'a pas d'importance) et ne peut contenir de crochets, de barre verticale (`|`)
ni de saut de ligne : un lien ne pourrait pas le désigner. Renommer une page modifie les liens qui pointent vers elle dans vos autres pages.

<a id="links"></a>

## Liens

| Écrit | Mène à |
|---|---|
| `[[Title]]` | La page *Titre* des mêmes notes (les globales, ou celles du même livre). |
| `[[Title\|other words]]` | La même page, affichée avec *d'autres mots*. |
| `[[global:Title]]` | La page *Titre* de vos notes globales, depuis les notes d'un livre. |
| `[[<book uuid>:Title]]` | La page *Titre* des notes d'un livre. |

**Images.** Dans Modifier, **Ajouter une image** envoie une image sur la page (ou la déposer dessus). Les images de la page sont listées sous son texte :
cliquez sur l'une d'elles pour l'insérer dans le texte à l'endroit du curseur (sous la forme `![name](resource:…)`), et la croix la retire de la page lorsque vous
enregistrez. Le bouton de copie copie l'image dans le presse-papiers, pour la coller dans un autre logiciel (les navigateurs ne l'autorisent que sur une
page servie en HTTPS ou depuis votre propre ordinateur). Une image que le texte affiche encore reste. Les images suivent lorsque le livre est copié ou
sauvegardé.

Vous n'avez pas besoin de vous souvenir des titres ni des identifiants : pendant que vous tapez `[[` dans le texte, une liste sous celui-ci propose ce
qui correspond à ce que vous avez tapé jusqu'ici : les pages de ces notes, vos **notes globales** et vos **livres** (avec les dossiers où ils se
trouvent). Cliquez sur l'une, ou choisissez-la avec les flèches et Enter. Une page complète le lien. Les notes globales ou un livre ajoutent leur préfixe
(`global:`, l'uuid du livre), et la liste affiche alors leurs pages. Escape masque la liste jusqu'à ce que vous retapiez.

Une page d'un autre livre ou des notes globales s'ouvre au même endroit, avec une ligne indiquant à qui appartient la page.

<a id="where-they-are-kept"></a>

## Où elles sont conservées

Les pages sont stockées dans la base de données avec votre compte ; les autres utilisateurs ne les voient jamais. Les pages d'un livre figurent dans ses
[sauvegardes](books/backups.md) et ses copies et reviennent avec elles ; elles sont supprimées définitivement lorsque le livre l'est. Les notes globales sont
conservées avec le reste de vos données dans les sauvegardes de la base de données de l'administrateur.
