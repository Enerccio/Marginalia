---
label: Notes d'histoire
order: 27
---

# Notes d'histoire

Un petit wiki pour votre livre, dans la barre latérale : des pages pour l'intrigue que vous préparez, une idée que vous n'êtes pas encore prêt à utiliser, les
règles d'un système de magie, ce que le méchant veut vraiment. Ce sont vos propres réflexions, dans vos propres mots, avec des étiquettes et
des liens entre les pages. Contrairement à la [note de l'auteur](authors-note.md), qui est un texte unique envoyé à chaque génération, les
notes ne sont pas envoyées au modèle d'elles-mêmes. L'[assistant d'intrigue](arc-outline.md#developing-the-plot-in-a-conversation) et
les agents peuvent les lire, et les modifier si vous les y autorisez.

<a id="the-notes-tab"></a>

## L'onglet Notes

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Notes** à côté de *Plan*. Il affiche les pages
du livre de la même façon que vos [notes globales](../notes.md) : une page à lire avec ses `[[links]]` à suivre, les pages qui
pointent vers elle, et les onglets **Modifier**, **Toutes les pages** et **Rechercher**. La première page est la page **Notes** du livre. Tout ce qui concerne
la lecture, l'écriture et les liens entre les pages se trouve sur la page [Notes](../notes.md) ; un lien d'une page du livre vers vos notes globales s'écrit
`[[global:Title]]`.

Une page affiche ses étiquettes sous le titre, ainsi qu'une ligne lorsque la dernière modification vient d'une commande, et non de vous. Cette ligne disparaît quand
vous enregistrez la page vous-même. **Visible par les assistants** se trouve dans l'onglet *Modifier* (voir ci-dessous).

Les pages sont stockées avec votre compte dans l'espace de noms du livre, elles figurent donc dans les sauvegardes et les copies du livre. Un livre dont les
notes ont été écrites avec une version plus ancienne de l'extension les reçoit sous forme de pages à sa première ouverture.

<a id="what-assistants-can-see"></a>

## Ce que les assistants peuvent voir

Les « assistants » sont les commandes apportées par les notes, qu'utilisent les agents, les macros et l'assistant d'intrigue. Une page dont **Visible par les
assistants** est désactivé n'existe pas pour eux : elle n'est ni listée, ni trouvée, ni lue, ni modifiée, et un titre qu'elle est seule à porter est
refusé lorsqu'ils essaient de le créer. Désactivez l'option pour ce que vous seul devez voir. Les pages ainsi désactivées restent présentes dans
vos sauvegardes.

Les commandes (pour la barre de commandes et pour les agents ; le titre est l'adresse d'une page) :

| Commande | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | Les pages, une page avec son texte, ses liens et les pages qui pointent vers elle, et une recherche. |
| `/create-note <title> [<content> [<tags>]]` | Ajoute une page. |
| `/append-to-note <note> <text>` | Ajoute un paragraphe à la fin d'une page. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Modifient une page, ou remplacent un morceau de son texte : `find` doit figurer dans la page exactement tel qu'il est écrit (la casse compte) et, sauf si `all` vaut `true`, une seule fois ; avec `all`, chaque occurrence est remplacée, pour un nom ou un terme présent dans toute la page. La réponse indique combien de morceaux ont été remplacés. Ces commandes changent un texte existant, elles sont donc *destructrices* : un agent réglé pour demander vous demande d'abord. |
| `/delete-note <note>` | Supprime une page, après confirmation. |
| `/note-text <note>` | Le texte d'une page, conçu pour les macros : {%{`{{command::note-text::Magic}}`}%} l'insère dans un modèle. Vide pour une page qui n'existe pas ou qui est masquée. |

Une page modifiée par une commande est marquée d'une baguette magique jusqu'à ce que vous l'enregistriez vous-même.

<a id="with-the-plot-wizard"></a>

## Avec l'assistant d'intrigue

Lorsque cette extension est installée, l'[assistant d'intrigue](arc-outline.md#developing-the-plot-in-a-conversation) du plan d'arc propose
une option **Envoyer les notes** (les titres avec leurs premières lignes, le texte intégral, ou rien) et un groupe d'outils **Notes** :
le modèle peut chercher et lire les pages, suivre leurs liens, ajouter une page ou compléter une page quand vous lui demandez de garder quelque chose, et
modifier du texte dans une page. La modification du texte d'une page fait d'abord l'objet d'une demande tant que *Me demander avant de modifier ou supprimer quoi que ce soit* est
activé ; l'assistant ne peut pas supprimer de page. Voir l'option et le groupe dans le tableau de l'assistant.

![L'assistant d'intrigue avec les outils Notes : il a lu une page et y a ajouté la question en suspens](../../images/plugin-storynotes-wizard.png)

<a id="other-extensions"></a>

## Autres extensions

L'extension propose deux sources de texte aux autres extensions (la [requête annexe](side-query.md) peut les joindre depuis son bouton
en forme de prise) : **Story notes (titles)** et **Story notes (all)**. Les deux laissent de côté les pages masquées.
