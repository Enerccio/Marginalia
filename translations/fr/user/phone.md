---
label: Utiliser Marginalia sur un téléphone
order: 985
icon: device-mobile
---

# Utiliser Marginalia sur un téléphone

Marginalia propose une disposition conçue pour les téléphones. Depuis le navigateur de votre téléphone, vous pouvez écrire, modifier et régénérer des parties, éditer des lorebooks, gérer vos modèles et (en tant qu'administrateur) l'installation. La disposition pour téléphone **n'est pas une copie de celle du bureau** : les mêmes éléments sont rangés dans une seule colonne, quelques fenêtres sont plus simples et toutes les extensions n'y fonctionnent pas. Cette page énumère les différences.

Pour lire un livre sur un téléphone, il existe aussi le [lecteur](books/publishing.md), qui est fait pour cela.

<a id="when-the-phone-layout-is-used"></a>

## Quand la disposition pour téléphone est utilisée

Marginalia regarde la largeur de la fenêtre du navigateur **au chargement de la page**. En dessous de 768 pixels, vous obtenez la disposition pour téléphone ; au-delà, l'[espace de travail](index.md#the-workspace) habituel.

- Les tablettes et les téléphones en mode paysage dépassent généralement 768 pixels de large et reçoivent la disposition pour ordinateur.
- La disposition n'est **pas changée pendant que vous travaillez**. Si vous tournez le téléphone ou la tablette sur le côté, ou si vous redimensionnez la fenêtre, la disposition reste celle de départ jusqu'à ce que vous **rechargiez la page**. Pour obtenir la grande disposition pour ordinateur sur une tablette ou un téléphone tourné, tournez-le puis rechargez ; pour revenir à la disposition pour téléphone, remettez-le dans l'autre sens et rechargez à nouveau.
- Une fenêtre de navigateur étroite sur ordinateur reçoit aussi la disposition pour téléphone, ce qui est pratique pour l'essayer.

Comme sur ordinateur, la disposition pour téléphone peut être ajoutée à l'écran d'accueil comme une application (*Installer l'application* / *Ajouter à l'écran d'accueil* dans le menu du navigateur).

<a id="the-workspace"></a>

## L'espace de travail

Les onglets de gauche sont remplacés par un **tiroir**. Touchez le bouton de menu de la barre supérieure pour l'ouvrir, puis touchez un onglet pour y passer. L'onglet affiché occupe tout l'écran et son nom apparaît dans la barre supérieure.

![L'espace de travail sur téléphone avec le tiroir ouvert](../images/phone-workspace-drawer.png)

Le tiroir contient les mêmes onglets que sur ordinateur - *Livres*, *Lorebooks*, *Paramètres*, *Protocoles*, *Fournisseurs d'inférence*, *Agents de livres* et *Agents de lorebooks* (uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md#on-a-phone)), *Ressources* et *Corbeille* - et, pour un administrateur, *Administration* (le bouton du bureau est ici un onglet). En bas se trouvent le sélecteur de **Langue**, **Changer le mot de passe** et **Déconnexion**. Les extensions peuvent ajouter des boutons, mais seulement aux endroits qu'elles connaissent sur téléphone, voir [Extensions](#extensions).

Tant que l'onglet *Paramètres* contient des modifications non enregistrées, le tiroir est verrouillé, comme sur ordinateur : enregistrez ou abandonnez d'abord.

<a id="books"></a>

### Livres

La liste des livres tient dans une seule colonne. Au-dessus se trouvent le filtre par nom, le filtre par étiquette et les boutons de tri (*Dernière modification*, *Créé*, *Nom* ; touchez à nouveau le bouton actif pour inverser l'ordre), puis **Ajouter un livre**, la loupe (la [recherche avancée](books/managing-books.md#advanced-search) : étiquettes à inclure et à exclure, dates, nombre de parties et texte) et l'actualisation. Chaque livre a des boutons : l'étoile en fait un favori, **Déplacer vers le dossier** le range dans un [dossier](books/folders.md), le crayon l'ouvre et la corbeille le supprime (vers la [Corbeille](trash.md)).

![La liste des livres sur téléphone](../images/phone-book-list.png)

La liste montre un [dossier](books/folders.md) à la fois, comme sur ordinateur : le chemin du dossier où vous êtes sous forme de boutons pour revenir en arrière, la case **Inclure les sous-dossiers**, puis les dossiers au-dessus des livres (touchez-en un pour y entrer ; il indique combien de livres il contient) et, au niveau supérieur, le dossier virtuel **Favoris**. Les filtres par nom et par étiquette cherchent dans le dossier courant, ou dans tout ce qu'il contient avec *Inclure les sous-dossiers*. **Ajouter un livre** et les importations placent le nouveau livre dans le dossier où vous vous trouvez. Le dossier où vous êtes est mémorisé.

![Les dossiers sur téléphone](../images/phone-folders.png)

![Le menu de la liste des livres](../images/phone-books-menu.png)

Un dossier se crée avec le bouton **Nouveau dossier** de l'en-tête, et se renomme, se configure (description, étiquettes, langue, modèle et protocole pour ses livres) ou se supprime depuis le bouton **⋮** de sa ligne. Le bouton **⋮** de l'en-tête donne accès aux fenêtres qui agissent sur de nombreux livres : **Organiser** (les deux panneaux de dossiers sont superposés sur téléphone, et il n'y a pas d'indication de raccourci clavier), **Étiqueter des livres**, **Étiqueter des dossiers** et les modifications en masse des [dossiers](books/folders.md) (modèle et protocole, langue, renommage). La langue d'un livre peut aussi être héritée d'un dossier ici, et l'onglet *Prompts* indique d'où vient chaque valeur.

### Lorebooks

Le téléphone offre **tout l'éditeur de lorebooks** du bureau, rangé dans une seule colonne. Le lorebook se choisit dans une liste déroulante ; le bouton **⋮** à côté ouvre le menu du lorebook : **Ajouter un lorebook**, **Clone**, **Supprimer**, **Importer** (un fichier de lorebook, un fichier SillyTavern, une archive zip de fichiers Markdown, un lorebook partagé par un autre utilisateur), **Exporter** (le lorebook ou le format SillyTavern), **Étiqueter des lorebooks** et **Modifier la description**. Sous la case *Activé*, le compteur de tokens et les boutons **Rechercher et remplacer** et **aperçu de l'activation**, la section **Paramètres** donne accès au nom, aux sous-lorebooks, aux étiquettes, à la profondeur d'analyse et à *Partager avec d'autres utilisateurs* du lorebook. Voir [Lorebooks](lorebooks/index.md).

Plus bas se trouvent **Ajouter une entrée** (et le **⋮** avec la modification en masse et les étiquettes de plusieurs entrées), la zone de recherche et les entrées. Une entrée fermée montre sur une ligne sa case d'activation et son nom ; ouverte, elle présente un formulaire : nom, ordre, étiquettes, mode de filtrage et texte, mode d'insertion, étiquettes négatives, le contexte d'activation et sa portée, *Chercher aussi dans les résumés*, *Prevent recursion*, *Seulement via d'autres entrées*, le contenu, la note et **Delete entry**. Tout ce qui est modifié est enregistré aussitôt, comme sur ordinateur. Sous la zone de recherche se trouvent les cases d'étiquettes et de statut qui limitent la liste ; **Sélectionner des entrées** dans le menu **⋮** place une case à cocher devant chaque entrée et affiche **Supprimer la sélection** pour celles qui sont cochées. Ce qui manque ici : la case *Seulement les lorebooks racines*.

L'onglet **Lorebook** du tiroir de l'histoire montre le lore du livre comme l'onglet du bureau : une zone de recherche, les entrées qui s'ouvrent sur leur contenu, et le stylo qui modifie le texte d'une entrée.

Le même éditeur est utilisé dans l'onglet *Lorebook* d'un livre. Lorsque le lorebook du livre a des sous-lorebooks, la liste **Lorebook affiché** placée en dessous fait passer l'onglet de l'un à l'autre, et inversement, sans changer le lorebook du livre. Pendant qu'un [agent](agents.md) travaille sur un livre qui utilise le lorebook, celui-ci est affiché sous forme de texte et rien ne peut y être modifié.

![Un lorebook sur téléphone](../images/phone-lorebook.png)

![Le menu du lorebook](../images/phone-lorebook-menu.png)

![Les paramètres du lorebook](../images/phone-lorebook-settings.png)

![Une entrée ouverte sur son formulaire, avec les révisions du Lorebook VCS au-dessus](../images/phone-lorebook-entry.png)

Le bouton à côté de la case *Activé* ouvre **Rechercher et remplacer** pour les entrées du lorebook, voir [Entrées](lorebooks/entries.md#search-and-replace).

![Rechercher et remplacer dans un lorebook sur téléphone](../images/phone-lorebook-search-replace.png)

<a id="settings-protocols-providers-resources-trash"></a>

### Paramètres, protocoles, fournisseurs, ressources, corbeille

- **Paramètres** : identiques à ceux du bureau, rangés dans une colonne étroite ; **Importer la sauvegarde comme nouveau livre** est le bouton situé au-dessus de *Abandonner les modifications*.
- **Protocoles** et **Fournisseurs d'inférence** présentent chaque élément sous forme de texte avec les boutons à côté (en dessous pour les fournisseurs, qui en ont davantage). Les boîtes de dialogue d'édition sont celles du bureau : un protocole peut donc être [partagé](protocols.md#sharing-a-protocol) depuis le téléphone, et le bouton **Importer d'un autre utilisateur** au-dessus de la liste importe un protocole qu'un autre utilisateur partage.
- **Ressources** regroupe les fichiers selon l'objet qui les utilise (ouvrez un groupe avec sa flèche) ; chaque fichier est une carte (une image, le nom, le type, la taille, la date et les boutons pour télécharger, remplacer et supprimer), avec une case à cocher pour *Supprimer la sélection* ; cocher un groupe supprime tous ses fichiers.
- **Corbeille** montre chaque objet supprimé sous forme de carte (nom, type, date de suppression). L'explication de la corbeille se trouve derrière le bouton *i* ; les boutons des filtres passent à la ligne. La restauration fonctionne comme décrit dans [Corbeille](trash.md).

![Les ressources sur téléphone](../images/phone-resources.png)

![Les fournisseurs d'inférence sur téléphone, avec le bouton d'information d'un fournisseur partagé](../images/phone-providers.png)

![La corbeille sur téléphone](../images/phone-trash.png)
<a id="the-book-window"></a>

## La fenêtre du livre

L'ouverture d'un livre l'affiche en **plein écran**. Le bouton de fermeture est le **✕** dans le coin supérieur, et les onglets - *À propos*,
*Prompts*, *Lorebook*, *Histoire*, *Vue des branches*, *Sauvegardes* - forment une seule rangée que l'on fait défiler latéralement. Ils font la même chose que sur
l'ordinateur (voir [Livres](books/index.md)), avec leurs champs disposés en une seule colonne.

<a id="the-story"></a>

### L'histoire

L'onglet de l'histoire est une colonne de parties. Les différences par rapport à l'[éditeur d'histoire](books/story-editor.md) :

![L'histoire d'un livre sur un téléphone](../images/phone-book-story.png)

- Le **plan** (et les onglets que les extensions ajoutent à côté, comme la [Note de l'auteur](extensions/authors-note.md))
  se trouve dans un **tiroir**. Ouvrez-le avec le bouton en haut à gauche.
- Le bouton **Résumés** et le menu des réglages (⚙, avec *Changer les styles du texte*, *Rechercher et remplacer*, *Importer*, *Suppression en masse* et *Exporter l'histoire*) sont dans la barre du haut, et non
  en bas.
- Le bouton **+** pour une nouvelle partie est en bas.
- La fenêtre **Résumés** a sa barre de menus (*Rechercher et remplacer*, *Create summaries...*, *Refaire tous les résumés*, *Exporter les résumés*, *Importer des résumés*) sur une rangée à part ;
  sur un écran étroit, les éléments se trouvent derrière le bouton **⋯**. [Importer des résumés](books/summaries.md#export-and-import-of-the-summaries)
  utilise la même fenêtre que sur l'ordinateur, adaptée à la largeur de l'écran.

![Importer des résumés sur un téléphone](../images/phone-summaries-import.png)
- [Annotations](books/annotations.md) : l'onglet **Annotations** se trouve dans le tiroir à côté du plan ; un appui sur un passage souligné
  ouvre sa note ; **Annoter la partie** et **Annoter avec l'IA** sont dans le menu de la partie, **Annoter la sélection** dans le menu qui s'ouvre par un appui long sur le texte sélectionné.
- **Rechercher et remplacer** ouvre la même fenêtre que sur l'ordinateur, avec les champs et les boutons les uns sous les autres :

  ![Rechercher et remplacer dans l'histoire sur un téléphone](../images/phone-search-replace.png)

- Une partie se réduit à son texte, sous une petite ligne comportant deux icônes. La première est le **menu** de la partie (modifier, régénérer,
  swiper, créer une branche, historique, afficher le prompt, images, résumé, supprimer) ; la seconde ouvre une **fenêtre contextuelle** avec ce que l'ordinateur affiche dans la
  colonne à droite d'une partie : les identifiants, le modèle, le protocole, les tokens, les mots et le détail du tour.
- **Historique** dans le menu d'une partie ouvre l'[historique des versions](books/version-history.md) sur une page en plein écran : les versions sont
  des cartes au-dessus de la version sélectionnée, avec les mêmes actions que sur l'ordinateur.

  ![L'historique des versions d'une partie sur un téléphone](../images/phone-history.png)

- **Statistiques** se trouve dans le menu des réglages de l'histoire (les statistiques du livre) et sous forme de bouton dans l'en-tête de la liste des livres
  (tous les livres). La fenêtre est une page en plein écran ; son calendrier montre les 16 dernières semaines (une année sur l'ordinateur), voir
  [Statistiques d'écriture](books/statistics.md).

  ![Les statistiques de tous les livres sur un téléphone](../images/phone-statistics.png)

- Le tableau d'ensemble des [résumés](books/summaries.md) garde une largeur fixe et défile latéralement.

## Administration

Un administrateur dispose de l'onglet **Administration** dans le tiroir, avec les mêmes onglets que la [page de l'ordinateur](administration/index.md) sur une rangée que l'on fait défiler latéralement :
*Utilisateurs*, *Sauvegardes de la base de données*, *Nettoyage*, *Fichiers de ressources*, *Assistant d'aide*, *Agents*, *Commandes des agents*, *Mettre à jour* et *Extensions*. Les listes (utilisateurs, sauvegardes, extensions) sont
des cartes dont les boutons se trouvent sous le texte, et les barres d'outils passent sur une seconde ligne. L'installation d'une extension (*Load Extension*) et l'envoi d'une sauvegarde de la base de données ouvrent le sélecteur de fichiers du téléphone. Les autres utilisateurs n'ont pas cet onglet.

![Les utilisateurs de l'onglet Administration sur un téléphone](../images/phone-admin-users.png)

![Les sauvegardes de la base de données sur un téléphone](../images/phone-admin-backups.png)

<a id="what-is-missing"></a>

## Ce qui manque

Le téléphone fait ce que fait l'ordinateur, avec les différences suivantes :

| Manquant ou différent sur le téléphone | Où le faire |
|---|---|
| La case à cocher *Seulement les lorebooks racines* et la sélection de nombreuses entrées de lorebook à supprimer d'un coup | Disposition pour ordinateur. |
| La barre de commandes, les raccourcis clavier, la vue des différences d'une partie régénérée et les notes dans la marge | Disposition pour ordinateur, ils demandent un clavier ou un grand écran. |
| Les fenêtres avec beaucoup de colonnes ou deux volets (le tableau d'ensemble des [résumés](books/summaries.md), la conversation des Beta Readers, le Générateur de manga) sont petites | Elles fonctionnent : le mode paysage est plus confortable. |

Tout ce qui ne figure pas dans cette liste fonctionne comme sur l'ordinateur : générer, modifier, régénérer, swiper et créer des branches
de parties, résumés et méta-résumés, prompts du livre, arbre des branches, sauvegardes du livre, export, ressources, corbeille, lorebooks et administration.

## Extensions

La disposition pour téléphone a ses propres classes, donc une extension doit la prendre en charge explicitement. Les extensions fournies avec
Marginalia :

| Extension | Sur le téléphone |
|---|---|
| [Arc Outline](extensions/arc-outline.md) | Fonctionne. L'onglet Arcs se trouve dans le tiroir du plan. |
| [Author's Note](extensions/authors-note.md) | Fonctionne. La note se trouve dans le tiroir du plan de l'histoire. |
| [Beta Readers](extensions/beta-readers.md) | Fonctionne. L'onglet Beta Readers se trouve dans le tiroir du plan ; la place pour la conversation est réduite, le mode paysage est plus confortable. |
| [Book Description Generator](extensions/book-description-generator.md) | Fonctionne. Le bouton se trouve à la fin de l'onglet À propos ; la boîte de dialogue affiche les options au-dessus du résultat. |
| [Chapter Marker](extensions/chapter-marker.md) | Fonctionne. Les titres de chapitres se trouvent dans le tiroir du plan. |
| [Character Tracker](extensions/character-tracker.md) | Fonctionne. L'onglet Characters se trouve dans le tiroir du plan. |
| [Story Notes](extensions/story-notes.md) | Fonctionne. L'onglet Notes se trouve dans le tiroir du plan ; la boîte de dialogue de la page s'adapte à l'écran, une longue page est plus facile à écrire en mode paysage. |
| [Conlang Translator](extensions/conlang-translator.md) | En partie. Le panneau dans *Settings → Extension Settings*, l'éditeur, la relecture et l'assistant fonctionnent (la grille du lexique défile latéralement), tout comme l'appui sur une réplique traduite dans la visionneuse ; le côté histoire (**Translate dialogs**, **Traduire des parties (langue construite)**, le clic dans l'histoire) n'a pas été essayé sur un téléphone, voir [Limites](extensions/conlang-translator.md#limits). |
| [Converter](extensions/sillytavern-converter.md) | Fonctionne. L'onglet Converter se trouve dans le tiroir du plan ; la plage de la conversation se choisit en deux appuis, voir [Sur un téléphone](extensions/sillytavern-converter.md#on-a-phone). |
| [Instruction Exporter](extensions/instruction-exporter.md) | Fonctionne. **Exporter les instructions** se trouve dans le menu des réglages de l'histoire. |
| [Manga Generator](extensions/manga-generator.md) | Fonctionne. **Générateur de manga** se trouve dans le menu des réglages de l'histoire ; sa fenêtre est grande, le mode paysage est donc plus confortable. |
| [Reviewer](extensions/reviewer.md) | Fonctionne. Ses éléments se trouvent dans le menu d'une partie, ses réglages dans *Settings → Extension Settings*. |
| [Side Query](extensions/side-query.md) | Fonctionne. L'onglet Side Query se trouve dans le tiroir du plan. |
| [Lore Generator](extensions/lore-generator.md) | Fonctionne. Le bouton en forme de baguette se trouve sur la ligne de chaque entrée du lorebook ; sa fenêtre affiche le prompt au-dessus du résultat. |
| [Lorebook VCS](extensions/lorebook-vcs.md) | Fonctionne. Le panneau du lorebook se trouve sous sa ligne *Activé*, les révisions d'une entrée sont en haut de son formulaire. |
| [Image Generator](extensions/image-generator.md) | Fonctionne. **Générer une image** se trouve dans le menu d'une partie. |

Les extensions d'autres sources peuvent se comporter différemment ou ne rien ajouter du tout sur le téléphone ; elles apparaissent là où leur
auteur les a fait fonctionner. Si une extension semble manquer, vérifiez-la dans la disposition pour ordinateur. La manière dont une extension
prend en charge le téléphone est décrite dans le [manuel du développeur](../developer/plugins/extendable.md#the-phone-twins).

<a id="tips"></a>

## Conseils

- Écrire un long texte sur un téléphone est plus facile en mode paysage. La disposition reste celle du téléphone après la rotation, jusqu'à ce que vous
  rechargiez la page.
- Si vous avez besoin de quelque chose qui manque sur le téléphone, tournez le téléphone sur le côté et rechargez, ou ouvrez Marginalia dans une
  fenêtre plus large ; vos livres et vos réglages sont les mêmes partout.
- Pour accéder à Marginalia depuis un téléphone, il doit fonctionner comme un [serveur](getting-started/docker-server.md) : l'
  [application de bureau](getting-started/desktop-app.md) n'écoute que sur votre ordinateur.
