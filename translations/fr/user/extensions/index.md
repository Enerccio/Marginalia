---
label: Extensions
order: 930
icon: plug
---

# Extensions

Les extensions ajoutent des fonctionnalités à Marginalia sans modifier l'application elle-même. Trente extensions sont fournies avec Marginalia :

| Extension | Ce qu'elle ajoute |
|---|---|
| [xAI Grok](grok.md) | Les modèles Grok de xAI comme fournisseur d'inférence, via l'API propre de xAI, avec le raisonnement affiché séparément de la réponse. |
| [Arc Outline](arc-outline.md) | Les arcs du livre et leurs chapitres, avec leur état, dans la barre latérale ; le modèle peut écrire un arc pour vous. |
| [Anthropic Claude](anthropic.md) | Les modèles Claude d'Anthropic comme fournisseur d'inférence, via l'API propre d'Anthropic, avec les résumés de réflexion affichés comme raisonnement. |
| [Audiobook](audiobook.md) | Transforme un livre en livre audio grâce à un serveur de synthèse vocale : une voix pour le narrateur et pour chaque personnage, un studio pour la version finale, export en mp3 avec marques de chapitres. [Installer le serveur de synthèse vocale](audiobook-server.md). |
| [Author's Note](authors-note.md) | Une note adressée au modèle, insérée dans chaque génération du livre. |
| [Beta Readers](beta-readers.md) | Des lecteurs que vous inventez (des personas) et une discussion avec eux sur le livre, en tête à tête ou en groupe. |
| [Book Description Generator](book-description-generator.md) | Écrit avec le modèle le nom et la description du livre à partir d'un passage de son histoire, grâce au bouton de l'onglet About. |
| [Chapter Marker](chapter-marker.md) | Des titres de chapitres dans le plan de l'histoire, à partir des titres Markdown placés dans les parties. |
| [Character Tracker](character-tracker.md) | Les personnages du livre et leurs relations, qu'un modèle peut mettre à jour à partir de l'histoire, ainsi qu'une carte de ces relations. |
| [Conlang Translator](conlang-translator.md) | Les paroles de vos personnages dans une langue construite que vous décrivez, avec l'anglais conservé en arrière-plan pour les modèles et un clic pour le lecteur. |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | Fait fonctionner l'appel de fonctions avec d'anciens modèles Gemma 4 dont l'API attend un autre rôle pour les résultats d'outils ; inutile avec un modèle de chat (chat template) actuel. |
| [Google Gemini](google-genai.md) | Les modèles Gemini de Google comme fournisseur d'inférence, via l'API propre de Google, avec les résumés de réflexion affichés comme raisonnement. |
| [Image Generator](image-generator.md) | Crée une image pour une partie de l'histoire : le modèle rédige le prompt, ComfyUI ou une API d'images de type OpenAI la dessine, vous la retentez et l'acceptez. |
| [Prompt History](prompt-history.md) | Conserve les 20 dernières requêtes envoyées aux modèles pendant votre session (et par exécution d'agent), avec les réponses et le raisonnement, pour déboguer les plugins et vérifier les prompts ; s'ouvre depuis Paramètres → Extension Settings ou depuis la console d'un agent. |
| [Prompt Inspector](prompt-inspector.md) | Affiche le prompt d'une génération et demande confirmation avant de l'envoyer au modèle ; s'active et se désactive dans le menu des paramètres de l'histoire. |
| [Instruction Exporter](instruction-exporter.md) | Copie dans le presse-papiers les instructions, les réglages de scène et les personnages de l'histoire. |
| [Knowledge Tracker](knowledge-tracker.md) | Ce que chaque personnage suivi sait et ne sait pas, placé dans le prompt pour que le modèle cesse de donner aux personnages des connaissances qu'ils ne peuvent pas avoir. |
| [Lore Generator](lore-generator.md) | Écrit avec le modèle le contenu d'une entrée de lorebook, à partir du lore que vous avez déjà. |
| [Lore Updater](lore-updater.md) | Des versions des entrées de lore dans un livre, au fil des changements que l'histoire y apporte : les tours utilisent la version valable à leur partie, l'onglet Lore la modifie, un modèle peut lire l'histoire et proposer de nouvelles versions, et une version peut être écrite dans l'entrée. |
| [Lorebook VCS](lorebook-vcs.md) | Historique des révisions des entrées de lorebook. |
| [Manga Generator](manga-generator.md) | Transforme des parties de l'histoire en un scénario de manga en pages et en cases, et en balises de génération d'images. |
| [Tools for the model](tools.md) | Le bouton **Outils** des générateurs : quelles suites d'outils (noms, lieux) le modèle peut utiliser, et lesquelles de leurs catégories. |
| [Name generator](name-generator.md) | Des noms que le modèle utilise au lieu de les inventer : environ 1270 listes de noms, sous forme de chaînes de Markov. |
| [Name provider](name-provider.md) | De vrais noms parmi lesquels le modèle choisit : prénoms et noms de famille d'une centaine de pays, avec l'orthographe d'origine. |
| [Place provider](place-provider.md) | De vrais lieux que le modèle peut consulter : villes, mers, baies, fleuves, montagnes et bien d'autres, avec coordonnées et pays, ce qui entoure un lieu et la distance entre deux lieux. |
| [Real Language Translator](real-language-translator.md) | Les paroles de vos personnages dans une langue réelle (le japonais pour une histoire située au Japon), avec l'anglais conservé en arrière-plan pour les modèles et un clic pour le lecteur. |
| [Reviewer](reviewer.md) | Des critiques de parties de l'histoire rédigées par le modèle : réactions de lecteurs, analyse critique. |
| [Side Query](side-query.md) | Une discussion avec le modèle sur votre livre, à côté de l'histoire. |
| [Converter](sillytavern-converter.md) | Une conversation SillyTavern à côté de l'histoire et des détails de tours que le modèle prépare à partir d'elle, pour réécrire la conversation sous forme d'histoire ; ou les parties d'un ancien livre (issues d'une sauvegarde ou du livre lui-même) avec leurs instructions, pour le réécrire. |
| [State Tracker](state-tracker.md) | L'état actuel des personnages suivis (vêtements, objets portés, arme à portée de main, blessures, humeur, ou vos propres catégories), placé dans le prompt pour que le modèle le respecte. |
| [Story Notes](story-notes.md) | Un petit wiki de vos propres pages (étiquettes, liens entre elles) dans la barre latérale, pour les intrigues, les idées et les règles du monde ; l'assistant d'intrigue et les agents peuvent lire et modifier les pages que vous autorisez. |
| [Storyboard](storyboard.md) | Transforme des scènes de l'histoire en scénario et en courts clips avec des prompts pour un modèle vidéo, et lit les vidéos terminées dans l'ordre. |
| [Temporary NPCs](temporary-npcs.md) | Des personnages secondaires sous forme d'un nom et d'un texte, conservés pour tous vos livres, pour un dossier ou pour un seul livre, avec une case à cocher qui les place dans le prompt des tours du livre ; le Lore Generator peut les écrire. |
| [Read Aloud](tts-reader.md) | Lit à voix haute un livre publié dans le lecteur, avec la voix de votre appareil. |
| [Chinese localization](chinese-localization.md) | Le chinois simplifié comme langue de l'interface utilisateur. |

<a id="installing"></a>

## Installation

Les extensions sont installées par un **administrateur** pour l'ensemble de l'installation de Marginalia, dans *Admin → Extensions* :
ce sont des fichiers JAR, téléversés avec **Charger une extension (.jar)**. Voir [Gérer les extensions](../administration/extensions.md)
pour les détails.

Une fois installée, une extension est disponible pour tous les utilisateurs. Une extension chargée pendant que Marginalia fonctionne apparaît dans
les fenêtres ouvertes ensuite : fermez et rouvrez un livre (ou rechargez la page) pour la voir.

!!!warning Utiliser des versions compatibles
Les extensions s'accrochent à l'interface utilisateur d'une version précise de Marginalia. Une extension conçue pour une autre version peut cesser de
fonctionner ou perturber certaines parties de l'application. Utilisez les extensions fournies avec votre version de Marginalia.
!!!

Les extensions ci-dessus font partie du code source de Marginalia (`marginalia/plugins`) et sont compilées séparément ;
voir le [README des plugins](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md).

<a id="extensions-on-a-phone"></a>

## Les extensions sur téléphone

La [disposition pour téléphone](../phone.md) a ses propres classes, une extension doit donc la prendre en charge. Arc Outline, Author's Note, Beta Readers, Chapter Marker,
Character Tracker, Instruction Exporter et Reviewer la prennent en charge ; Side Query, Lore Generator et Lorebook VCS n'ajoutent rien sur téléphone (voir [Utiliser Marginalia sur un téléphone](../phone.md#extensions)). Name generator, Name provider, Place provider, Gemma 4 tools fix et Google Gemini n'ont pas d'écrans propres (Google Gemini ajoute seulement un fournisseur à la boîte de dialogue des modèles, que le téléphone possède aussi), et Chinese localization se trouve dans le sélecteur de langue du menu du téléphone. Les extensions s'installent depuis la page Admin,
que le téléphone n'a pas.

<a id="extension-settings"></a>

## Paramètres des extensions

Les extensions qui ont des réglages ajoutent une section à **Paramètres → Extension Settings** (le troisième onglet de la page *Paramètres*).
Ces réglages appartiennent à votre compte, comme le reste de *Paramètres*, et sont enregistrés avec son bouton **Enregistrer**.

<a id="where-extension-data-is-kept"></a>

## Où sont conservées les données des extensions

Les extensions conservent leurs données avec les données auxquelles elles se rattachent (les critiques avec la partie de l'histoire, les conversations avec le
livre, les révisions avec le lorebook), si bien qu'elles sont incluses dans les [sauvegardes de la base de données](../administration/database-backups.md).
La page de chaque extension indique si elles font aussi partie des [sauvegardes de livres](../books/backups.md) et des exports.

Désinstaller une extension ne supprime pas ses données : la réinstaller les rétablit.
