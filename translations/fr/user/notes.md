---
label: Notes
order: 950
icon: note
---

# Notes

Vos notes forment un petit wiki personnel : des pages avec un titre, des étiquettes et du texte en Markdown, reliées entre elles comme les pages de Wikipédia. Les **notes globales** vous appartiennent, et non à un livre, et peuvent être ouvertes depuis n'importe où dans l'application. Un livre peut aussi avoir ses propres pages (l'extension [Story Notes](extensions/story-notes.md) les affiche dans l'éditeur d'histoire) ; les unes comme les autres se parcourent et s'écrivent de la même manière, et un lien peut mener des unes aux autres.

<a id="opening-the-global-notes"></a>

## Ouvrir les notes globales

Le bouton rond représentant un pense-bête ouvre vos notes globales à côté de ce que vous êtes en train de faire : la liste des livres, l'éditeur d'histoire, une boîte de dialogue de réglages. La page et ses boîtes de dialogue leur font de la place, ce qui vous permet de lire une note et d'écrire en même temps. Le même bouton les referme. Faites glisser le bord des notes pour les élargir ou les rétrécir ; la largeur est conservée dans votre navigateur. Sur un téléphone, les notes remontent depuis le bas de l'écran, et le bouton est masqué tant que le tiroir contenant les onglets est ouvert.

La première fois que vous les ouvrez, vous voyez la **Page d'accueil**, créée vide pour vous : un bon endroit pour placer des liens vers les pages que vous utilisez le plus.

<a id="reading-and-browsing"></a>

## Lire et parcourir

Une page s'affiche comme vous la liriez : son titre, ses étiquettes et son texte. Chaque `[[link]]` du texte est cliquable et ouvre la page qu'il désigne ; un lien vers une page qui n'existe pas encore ouvre une page provisoire avec **Créer**, qui permet de commencer cette page. Sous le texte figurent les pages qui **renvoient ici**.

Les boutons situés à côté des onglets permettent de **revenir** à la page précédente, d'aller à la **page d'accueil** et de commencer une **nouvelle page**.

| Onglet | |
|---|---|
| **Lire** | La page telle qu'elle est décrite ci-dessus. |
| **Modifier** | Le titre, les étiquettes (séparées par des virgules), le texte en Markdown et *Visible par les assistants*. **Enregistrer** le sauvegarde, **Annuler** revient à la lecture, **Supprimer la page** la supprime (la page d'accueil ne peut pas être supprimée). Quitter une page modifiée demande confirmation avant d'abandonner les modifications. |
| **Toutes les pages** | Toutes les pages de ces notes classées par titre, avec la première ligne du texte et les étiquettes ; d'autres se chargent au fil du défilement. Cliquez sur l'une d'elles pour la lire. |
| **Rechercher** | Recherche dans les titres, les étiquettes et le texte de **toutes** vos pages, les pages globales comme celles de chaque livre ; un résultat provenant d'ailleurs indique où il se trouve. Tous les mots de la requête doivent figurer dans une page ; `"two words"` cherche les mots ensemble et `drag*` les mots qui commencent par *drag*. |

Un titre est unique parmi les pages d'un même ensemble de notes (la casse n'a pas d'importance) et ne peut contenir ni crochets, ni barre verticale (`|`), ni saut de ligne : un lien ne pourrait pas le désigner. Renommer une page modifie les liens qui y mènent dans vos autres pages.

<a id="links"></a>

## Liens

| Écrit | Mène à |
|---|---|
| `[[Title]]` | La page *Titre* des mêmes notes (les notes globales, ou le même livre). |
| `[[Title\|other words]]` | La même page, en affichant *d'autres mots*. |
| `[[global:Title]]` | La page *Titre* de vos notes globales, depuis les notes d'un livre. |
| `[[<book uuid>:Title]]` | La page *Titre* des notes d'un livre. |

**Images.** Dans **Modifier**, **Ajouter une image** téléverse une image sur la page (ou déposez-la dessus). Les images de la page sont listées sous son texte : cliquez sur l'une d'elles pour l'insérer dans le texte à l'emplacement du curseur (sous la forme `![name](resource:…)`), et la croix la retire de la page lorsque vous enregistrez. Le bouton de copie place l'image dans le presse-papiers, pour la coller dans un autre programme (les navigateurs ne l'autorisent que sur une page servie en HTTPS ou depuis votre propre ordinateur). Une image que le texte affiche encore est conservée. Les images suivent le livre lorsqu'il est copié ou sauvegardé.

Inutile de retenir des titres ou des identifiants : pendant que vous tapez `[[` dans le texte, une liste placée dessous propose ce qui correspond à ce que vous avez saisi jusque-là : les pages de ces notes, vos **notes globales** et vos **livres** (avec les dossiers dans lesquels ils se trouvent). Cliquez sur un élément, ou choisissez-le avec les touches fléchées puis Enter. Une page termine le lien. Les notes globales ou un livre insèrent leur préfixe (`global:`, l'uuid du livre), et la liste affiche alors leurs pages. Esc masque la liste jusqu'à ce que vous continuiez à taper.

Une page d'un autre livre ou des notes globales s'ouvre au même endroit, avec une ligne indiquant à qui appartient la page.

<a id="where-they-are-kept"></a>

## Où elles sont conservées

Les pages sont stockées dans la base de données avec votre compte ; les autres utilisateurs ne les voient jamais. Les pages d'un livre figurent dans ses [sauvegardes](books/backups.md) et ses copies, et reviennent avec elles ; elles sont supprimées définitivement lorsque le livre est supprimé définitivement. Les notes globales sont conservées avec le reste de vos données dans les sauvegardes de la base de données faites par l'administrateur.
