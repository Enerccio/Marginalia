---
label: Compte et paramètres
order: 920
icon: person
---

# Compte et paramètres

Tout ce que vous créez dans Marginalia appartient à votre compte : livres, lorebooks, étiquettes, fournisseurs d'inférence, protocoles
et paramètres. Les autres utilisateurs ne les voient pas (à l'exception des livres que vous [publiez](books/publishing.md)), et vous ne voyez pas les leurs.

<a id="your-account"></a>

## Votre compte

Les boutons en bas de l'espace de travail :

| Bouton | |
|---|---|
| **Langue** | La langue de l'interface, voir [Langue](#language). |
| bouton soleil / lune | À côté de la langue : bascule entre le thème sombre et le thème clair, voir [Thème](#theme). |
| **Changer le mot de passe** | Modifie votre mot de passe, votre nom d'utilisateur et votre nom complet, voir ci-dessous. |
| **Déconnexion** | Vous déconnecte sur cet appareil. |
| **Administration** | Réservé aux administrateurs, voir [Administration](administration/index.md). |

<a id="changing-the-password"></a>

### Changer le mot de passe

**Changer le mot de passe** ouvre une boîte de dialogue avec votre **Nom d'utilisateur**, votre **Nom complet**, le **Mot de passe actuel**, le **Mot de passe** et
**Répéter le mot de passe** :

- saisissez votre **mot de passe actuel** pour toute modification (laissez le champ vide si votre compte n'a pas de mot de passe) ;
- pour changer le mot de passe, saisissez le nouveau dans les deux champs de mot de passe ;
- laissez les deux champs de mot de passe vides pour ne changer que le nom et conserver le mot de passe ;
- cochez **Log out everywhere else (other browsers and all saved logins)** pour déconnecter votre compte de tous les autres appareils
  sans changer de mot de passe, voir ci-dessous ;
- le nom d'utilisateur ne doit pas être utilisé par un autre compte, même avec des majuscules différentes, et il ne peut ni contenir
  `/ \ : * ? " < > |`, ni commencer ou finir par un point, ni se terminer par `-deleted`. Le modifier déplace vos fichiers avec lui et déconnecte
  votre compte sur vos autres appareils.

Cliquez sur **OK** pour enregistrer. Si le mot de passe actuel est erroné, rien n'est enregistré.

Changer le mot de passe met fin à toutes les connexions enregistrées (*Rester connecté*), sur tous les appareils, y compris celui-ci : il faudra se
reconnecter avec le nouveau mot de passe. Vos autres sessions ouvertes à ce moment-là (un navigateur sur un autre appareil qui affiche encore
l'espace de travail) sont également fermées ; seule celle dans laquelle vous travaillez continue. Si un appareil a été perdu ou si votre mot de passe a fuité,
changer le mot de passe déconnecte cet appareil.

**Log out everywhere else** fait la même chose sans nouveau mot de passe : toutes les connexions enregistrées de votre compte sont oubliées et
toutes les autres sessions ouvertes sont fermées. Utilisez cette option si vous êtes resté connecté quelque part, par exemple sur un ordinateur qui
n'est pas le vôtre. Elle exige votre mot de passe actuel, comme toute autre modification dans cette boîte de dialogue. La session dans laquelle vous êtes reste ouverte, mais
sa connexion enregistrée est oubliée elle aussi : ce navigateur vous demandera donc également le mot de passe la prochaine fois.

Une génération lancée par une session qui a été fermée (y compris par une déconnexion) s'arrête avec elle ; les agents continuent de travailler et vous retrouvez
leurs résultats à votre retour.

<a id="language"></a>

### Langue

Le sélecteur **Langue** au-dessus des boutons fait passer l'interface dans une autre langue. Le choix est enregistré dans
votre compte : la page se recharge dans la nouvelle langue, de même que toutes les autres pages que vous avez ouvertes (sur un autre appareil
aussi), et il est réutilisé à votre prochaine connexion. L'écran de connexion s'affiche dans la langue demandée par votre navigateur, si
l'application en dispose (sinon dans la langue par défaut) ; tant que vous n'avez pas choisi de langue, l'application reste dans celle-là après
la connexion également.

La liste ne contient que les langues installées. L'anglais, le japonais, le français, l'espagnol, l'allemand, le coréen et l'italien sont fournis avec Marginalia ; un administrateur
peut en ajouter d'autres en chargeant une [extension](extensions/index.md), par exemple la
[localisation chinoise](extensions/chinese-localization.md). Les textes qu'une langue ne traduit pas sont affichés en anglais. Les extensions intégrées apportent leurs propres textes en japonais, en chinois, en français, en espagnol, en allemand, en coréen et en italien (les textes chinois apparaissent quand la localisation chinoise est chargée).
Les dates sont écrites selon l'usage de la langue choisie. Vos livres et leurs textes ne sont pas traduits, seule l'interface l'est.

![Le sélecteur de langue](../images/language-selector.png)

![L'espace de travail en japonais](../images/ui-japanese.png)

<a id="theme"></a>

### Thème

Le bouton à côté du sélecteur **Langue** fait basculer l'interface entre le thème sombre (par défaut) et le
thème clair. Le choix est enregistré dans votre compte et réutilisé à votre prochaine connexion, sur n'importe quel appareil ; une page
déjà ouverte dans un autre onglet change lorsqu'elle est rechargée. Les graphiques et la carte des relations prennent les couleurs du thème
au moment de leur ouverture.

![L'espace de travail avec le thème clair](../images/theme-light.png)

<a id="logging-in"></a>

### Se connecter

**Rester connecté**, sur l'écran de connexion, vous garde connecté sur cet appareil pendant 30 jours (sur un serveur, HTTPS est nécessaire, voir
[Serveur (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Déconnexion** y met fin.

Un compte peut avoir un mot de passe vide ; vous vous connectez alors avec le seul nom d'utilisateur. Si un administrateur a effacé votre
mot de passe oublié, connectez-vous de cette façon et définissez aussitôt un nouveau mot de passe avec **Changer le mot de passe**. C'est pratique pour l'application de bureau sur
votre propre ordinateur, mais ne le faites jamais sur un serveur accessible à d'autres.

<a id="settings"></a>

## Paramètres

L'onglet **Paramètres** contient vos réglages par défaut pour tous vos livres.

![L'onglet Paramètres](../images/settings-defaults.png)

En haut se trouvent trois boutons :

- **Importer la sauvegarde comme nouveau livre** : crée un livre à partir d'un fichier de sauvegarde, voir
  [Sauvegardes des livres](books/backups.md#importing-a-backup-as-a-new-book) ;
- **Abandonner les modifications** : annule les changements non enregistrés et recharge les paramètres enregistrés ;
- **Enregistrer** : enregistre les paramètres.

!!!info Modifications non enregistrées
Les paramètres ne sont pas enregistrés automatiquement. Dès que vous modifiez un champ (paramètres des extensions compris), *Unsaved changes*
apparaît en haut et les autres onglets, **Administration** et **Déconnexion** sont verrouillés. Cliquez sur **Enregistrer** ou sur **Abandonner les modifications** pour
les déverrouiller.
!!!

<a id="general-settings"></a>

### Paramètres généraux

| Champ | |
|---|---|
| **Modèle par défaut** | Le [fournisseur d'inférence](inference-providers.md) avec lequel démarrent les nouveaux livres. |
| **Protocole par défaut** | Le [protocole](protocols.md) avec lequel démarrent les nouveaux livres. |
| **Modèle par défaut pour l'annotation**, **Protocole par défaut pour l'annotation** | Le modèle qui [annote une partie](books/annotations.md#letting-a-model-annotate) quand vous n'en choisissez pas un autre pour l'exécution. Si le champ est vide, c'est le modèle du livre. |
| **Stratégie de sauvegarde** | [Sauvegardes automatiques des livres](books/backups.md#automatic-backups) pour les livres sans stratégie propre : *Aucune sauvegarde*, *Après N messages* ou *Après N minutes*, avec le nombre à côté. |
| **Versions conservées par partie** | Le nombre de versions antérieures du texte d'une partie que l'[historique](books/version-history.md#how-many-versions-are-kept) conserve pour tous vos livres, sauf si un dossier, un livre ou l'administrateur le limite davantage. Vide, aucune limite n'est fixée ici ; **0** ne conserve aucun historique. |
| **Parties chargées à la fois dans l'histoire** | Le nombre de parties d'un livre que l'[histoire](books/story-editor.md) et la [visionneuse](books/publishing.md) gardent chargées. L'histoire commence par les dernières parties, la visionneuse là où vous avez arrêté de lire (ou par les premières parties) ; les parties précédentes et suivantes se chargent au fil du défilement et celles qui sont loin de vous sont de nouveau déchargées. Vide, toutes les parties sont chargées à la fois. |
| **Minutes d'attente d'une exécution en pause** | La durée pendant laquelle une exécution que vous avez mise en pause dans le [panneau des exécutions](books/story-editor.md#the-panel-of-the-runs) ([ce qui suit une partie générée](books/story-editor.md#what-follows-a-generated-part), l'option **Écrire automatiquement** du planificateur) attend avant son étape suivante si vous n'appuyez pas sur **Reprendre**. 15 par défaut ; avec **0**, elle attend que vous la repreniez. |
| **Objectif quotidien : mots écrits**, **Objectif quotidien : minutes d'édition** | L'objectif d'une journée pour le calendrier des [statistiques d'écriture](books/statistics.md#the-daily-goal) : les mots que vous écrivez vous-même et les minutes passées à éditer, tous livres confondus. Vide, il n'y a pas d'objectif. |
| **Enregistrer les statistiques d'écriture**, **Keep statistics for (months)** | Indique si vos [statistiques d'écriture](books/statistics.md#privacy-clearing-not-recording-keeping-less) sont comptabilisées et combien de mois sont conservés (vide ou 0 : tous). Un administrateur peut désactiver l'enregistrement pour tout le monde et fixer une durée plus courte. |

*Modèle par défaut* et *Protocole par défaut* ne servent qu'à la création d'un livre ; les modifier ne change pas les livres
existants. L'extension [Lore Generator](extensions/lore-generator.md) n'a pas de livre et génère avec eux. La stratégie de sauvegarde s'applique à tous les livres sans *Réglage propre au manuscrit*, à partir de leur prochaine partie générée.
<a id="templates"></a>

### Modèles

Les valeurs par défaut des [prompts du livre](books/prompts.md) :

| Champ | |
|---|---|
| **Langue des prompts** | La langue des prompts intégrés : anglais (par défaut), japonais, français, espagnol, allemand, italien, coréen, ou chinois lorsque la [localisation chinoise](extensions/chinese-localization.md) est chargée. Voir [Langue des prompts](#prompt-language) ci-dessous. |
| **Modèle principal** | Le cadre du prompt, voir [Modèle principal](books/prompts.md#master-template). |
| **Point de vue (POV)**, **Temps** | La voix narrative et le temps du récit. |
| **Style** | Les consignes de style et de ton. |
| **Prompt utilisateur par défaut** | La demande faite pour chaque partie, voir [Prompt utilisateur](books/prompts.md#user-prompt). |
| **Prompt de résumé par défaut** | La demande d'un [résumé](books/summaries.md#the-summary-prompt). |
| **Prompt de méta-résumé par défaut** | La demande d'un [méta-résumé](books/summaries.md#the-meta-summary-prompt), qui fusionne des résumés. |
| **Prompt système de réécriture**, **Prompt de réécriture** | Le message système et le dernier message d'une [réécriture](books/story-editor.md#redrafting-a-part) d'une partie, voir [Prompt de réécriture](books/prompts.md#redraft-prompt). |
| **Prompt système d'annotation**, **Prompt d'annotation** | Le message système et le dernier message de la requête demandant à un modèle d'[annoter](books/annotations.md#letting-a-model-annotate) une partie, voir [Prompt d'annotation](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Ce que le modèle recherche quand il annote, pour les livres et les dossiers qui ne définissent rien, voir [Prompt d'annotation](books/prompts.md#annotate-prompt). |
| **Prompt de rédaction des instructions** | La demande faite à un modèle de [rédiger les instructions](books/story-editor.md#drafting-the-instructions) du tour suivant à votre place, voir [Prompt de rédaction des instructions](books/prompts.md#impersonate-prompt). |
| **Prompt de compactage des agents** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Ce qui est demandé à vos agents quand vous utilisez [`/compact`](agents.md#running-a-command-yourself) sur eux, si leur propre prompt de compactage est vide ; s'il est vide ici, c'est celui défini par votre administrateur qui s'applique, sinon celui intégré. |
| **Instructions des agents (agents.md)** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Vos instructions pour les agents qui n'en ont pas en propre, ajoutées à leur prompt à chaque exécution. Si le champ est vide, il n'y en a aucune. |
| **Message à une URL quand un agent a besoin de vous**, **Format du message**, **Aussi quand l'application est ouverte**, **Envoyer un message de test** | Uniquement pour les utilisateurs disposant de la permission [*Notifications*](administration/permissions.md) (et pas seulement ceux qui utilisent les [agents](agents.md)), dans l'onglet *Tout public*, et seulement si votre administrateur l'autorise. L'adresse où envoyer un court message quand un agent pose une question, vous attend, termine ou échoue alors que l'application est fermée : voir [Quand vous n'êtes pas là](agents.md#when-you-are-not-there). |
| **Prompt système des agents** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Ce que vos agents sont censés être quand leur propre prompt système est vide ; s'il est vide ici, c'est celui défini par votre administrateur qui s'applique, sinon celui intégré. Du texte brut, et non un modèle. |

![L'onglet Modèles](../images/settings-templates.png)

Plus bas, pour un utilisateur autorisé à utiliser les agents, se trouvent les prompts des agents :

![Les prompts des agents dans l'onglet Modèles](../images/settings-templates-agents.png)

Chaque champ affiche en gris la valeur par défaut intégrée tant qu'il est vide, et dispose de la bulle d'aide avec
**Insérer le modèle par défaut** et les [variables et macros](templates/index.md) disponibles.

<a id="prompt-language"></a>

#### Langue des prompts

**Langue des prompts** détermine la langue des prompts intégrés : ce que représente un champ vide (le texte gris change
dès que vous choisissez une autre langue), et donc ce qui est envoyé au modèle pour la génération, les résumés, la réécriture, les annotations
et la rédaction des instructions. Les prompts des plugins qui ont les leurs (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) et ceux des agents la suivent également.
Elle est indépendante de la langue de l'interface : vous pouvez utiliser l'application en anglais et envoyer des prompts en japonais.
Un modèle suit mieux les instructions dans la langue de l'histoire ; choisissez donc celle dans laquelle vos livres sont écrits. Seuls les
prompts intégrés changent : un prompt que vous avez écrit vous-même, ici ou dans un livre ou un dossier, reste tel quel. Un [agent](agents.md)
lit ses prompts et ses notifications dans sa propre langue (*Langue* dans les paramètres de l'agent), et non dans celle-ci.

Ces valeurs par défaut s'appliquent immédiatement à **tous les livres dont le champ correspondant est vide**, et pas seulement aux nouveaux livres. Un livre qui
définit sa propre valeur dans son onglet *Prompts* la conserve. Ainsi :

- définissez ici ce que tous vos livres ont en commun ;
- définissez ce qui est propre à un livre dans son onglet *Prompts* ;
- videz le champ d'un livre pour qu'il reprenne la valeur par défaut des *Paramètres*.

### Styles

Les styles de texte de vos livres : l'apparence du texte des parties dans l'histoire et dans le lecteur. L'onglet liste les styles **Normal**
et **Livre**, fournis par l'application et non modifiables (ils portent la mention *intégré*), ainsi que les vôtres.
Sélectionnez un style pour le modifier à droite ; les boutons sous la liste sont les suivants :

- **Dupliquer** - crée un style à vous à partir de celui sélectionné (y compris un style intégré : c'est ainsi que l'on commence), nommé
  *... (copy)*, que vous pouvez ensuite renommer et modifier ;
- **Supprimer** - supprime l'un de vos styles ; un style intégré ne peut pas être supprimé ;
- **Définir par défaut** - fait de ce style celui qu'utilisent les livres, sauf s'ils en [choisissent un autre](books/story-editor.md#text-styles) dans le
  menu des paramètres de l'histoire. Le style par défaut porte la mention *par défaut* dans la liste.
- **Exporter** et **Importer** - enregistrent le style sélectionné dans un fichier `.style.json`, et ajoutent les styles d'un tel fichier aux vôtres (ils ne sont
  conservés que lorsque vous enregistrez les paramètres). Voir [Partager un style](books/styling-guide.md#share-a-style-export-and-import).

Le [guide des styles](books/styling-guide.md) passe en revue toutes les options et propose un exemple de style à télécharger.

![L'onglet Styles, avec le style d'horreur du guide des styles sélectionné](../images/settings-styles.png)

Pour l'un de vos styles, le formulaire de droite comporte un **Nom**, la case **Pour les exports (non proposé pour les livres)** et deux onglets. Un style est
destiné soit aux livres, soit aux exports : un style pour les exports est proposé dans la [boîte de dialogue d'export](books/export.md#print-styles) (l'application en fournit
quatre, les apparences des exports HTML, EPUB, PDF et Word) et ne peut pas être le style par défaut des livres, et un style pour les livres n'est pas proposé
dans la boîte de dialogue d'export. La liste les signale par *(export)*.

- **Options** - réparties en groupes : *Texte* (police, taille, hauteur de ligne, espacement des lettres et des mots, couleur, alignement, césure, espace
  entre les paragraphes, **retrait de première ligne** des paragraphes et **lettrine** après les titres), *Page* (la largeur de la colonne
  de texte, centrée, et la **couleur d'arrière-plan**, qui remplit toute la zone derrière le texte), *Emphase, liens et code* (les couleurs du texte en italique et en gras et des liens, la
  police du code), *Citations*, *Titres* (police, taille du premier niveau, couleur, alignement, petites capitales) et le symbole et
  la couleur du *Changement de scène* (`---`). Une case accepte n'importe quelle valeur CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`) ; une case vide
  conserve l'apparence de l'application. Les cases de police proposent des piles de polices courantes et acceptent les vôtres.
- **CSS personnalisé** - votre propre CSS, ajouté après les options et appliqué à l'intérieur du style, de sorte qu'une règle que vous écrivez ne vaut que pour le
  texte portant ce style : `.chat-message-markdown p { text-indent: 1.5em !important; }` met les paragraphes en retrait, et des déclarations seules
  (`font-size: 1.2rem;`) s'appliquent à tout le texte. En dessous, **CSS généré** montre la feuille de style produite par les options (en lecture seule).
  Les accolades `{ }` doivent être appariées, sans quoi le style n'est pas enregistré.

![L'onglet CSS personnalisé d'un style](../images/settings-styles-css.png)

Sous le formulaire, l'**Aperçu** montre un exemple de texte dans ce style et suit chaque modification au fil de votre saisie.

Comme les autres onglets, l'onglet Styles est enregistré avec le bouton **Enregistrer** des paramètres, et **Abandonner les modifications** annule aussi
les siennes : dupliquer, modifier, supprimer et définir par défaut ne changent que la copie de travail, et *Unsaved changes* (ainsi que
le cadenas) apparaît dès que vous faites l'une de ces actions. Un style sans nom, ou un CSS personnalisé dont les accolades ne sont pas appariées, est
refusé à l'enregistrement.
### Exports

Avec quoi chaque format de fichier est exporté : l'onglet a une section pour chaque format qui a quelque chose à régler (**Texte brut**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown avec en-tête (front matter)**, **Coffre Obsidian** ; cliquez sur son nom pour l'ouvrir).

- **Style d'impression** (HTML, Word, PDF et EPUB, les formats avec polices et couleurs) - le style que la [boîte de dialogue d'exportation](books/export.md) présélectionne
  pour le format. Au départ, c'est l'apparence que l'application propose pour le format (**Page HTML**, **Livre PDF**...) ; la liste contient les
  [styles d'exportation](#styles), les styles intégrés et les vôtres. Choisissez-en un autre pour exporter ce format avec lui à chaque fois, jusqu'à ce que vous changiez le
  choix dans la boîte de dialogue pour une exportation donnée.
- **En-tête (front matter)** (Markdown avec en-tête et le coffre Obsidian) - le bloc YAML qui commence le fichier, avec `{{title}}`, `{{author}}`,
  `{{language}}` et `{{exportDate}}`. S'il est vide, c'est le bloc par défaut.
- **Page de titre** (tous les formats sauf ceux destinés à d'autres outils ; le coffre Obsidian la place dans la note du livre) - le modèle de la page de titre, un modèle Handlebars qui écrit du Markdown, avec `{{title}}` et
  `{{author}}` (l'icône d'information dans le champ les énumère). S'il est vide, c'est le modèle par défaut : le titre en intertitre et l'auteur en italique en dessous.
  **Fill default**, dans la bulle d'information, vous fait partir du modèle par défaut.
- **Déclaration d'auteur** (tous les formats sauf la discussion SillyTavern) - le texte que la case à cocher *Inclure une déclaration d'auteur* de l'exportation
  ajoute à la fin : `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` et `{{models}}` (les modèles séparés par des virgules, vide s'il n'y en a aucun). S'il est vide, c'est le texte par défaut.

Il s'agit de vos versions : un livre ou un dossier peut avoir la sienne, voir [Modèle de page de titre](books/export.md#title-page-template). L'onglet est enregistré avec le bouton **Enregistrer** des paramètres et **Abandonner les modifications** annule ses changements, comme pour les autres. Un modèle non valide
est refusé à l'enregistrement. Un style que vous créez dans l'onglet Styles peut être choisi ici une fois que vous avez enregistré.

![L'onglet Exports, avec la section HTML ouverte](../images/settings-exports.png)

### Tags

Un tableau de tous vos tags (ceux que vous donnez aux livres, aux lorebooks et aux entrées de lorebook) avec le nombre d'objets auxquels
chaque tag est lié. Cliquez sur l'en-tête d'une colonne pour trier selon celle-ci. Contrairement aux autres onglets, il agit immédiatement : il ne fait pas partie des
modifications non enregistrées et n'a rien à enregistrer.

![L'onglet Tags](../images/settings-tags.png)

| Bouton | |
|---|---|
| **Renommer** (crayon) | Demande le nouveau nom du tag ; chaque objet conserve le tag sous son nouveau nom. |
| **Supprimer** (corbeille) | Demande une confirmation, puis supprime le tag et le retire de tous les objets qui l'ont. |

Si le nouveau nom est celui d'un autre tag (les noms sont comparés sans tenir compte de la casse), le renommage rendrait les deux tags
identiques ; on vous demande donc s'il faut les **fusionner**. La fusion déplace tout ce qui porte le tag renommé vers le tag
existant et supprime le tag renommé ; un objet qui avait les deux se retrouve avec le tag existant une seule fois. Si vous annulez, rien ne
change et le tag garde son ancien nom.

![Demande de fusion de deux tags](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Raccourcis clavier

Les touches des [raccourcis de l'éditeur d'histoire](books/story-editor.md#keyboard-shortcuts) (ils fonctionnent dans l'éditeur
d'histoire sur un ordinateur, la [disposition pour téléphone](phone.md) n'en a pas).
Le tableau énumère toutes les actions, y compris celles qu'apportent les [extensions](extensions/index.md), avec leur touche, ainsi que les touches des boutons de la fenêtre [Organise](books/folders.md#organise) de la liste des livres. Chaque élément du menu des paramètres de l'histoire, du menu d'une partie et du menu du clic droit de son texte est une action ici (la plupart n'ont pas de touche tant que vous ne leur en donnez pas une), et les menus affichent la touche à côté de l'élément.

| Bouton | |
|---|---|
| **Enregistrer** | Appuyez sur la nouvelle combinaison de touches (les modificateurs d'abord ou en même temps, par exemple `Ctrl+Shift+K`) ; un clic ailleurs annule. |
| **Rétablir la valeur par défaut** | Redonne à l'action sa touche par défaut. |
| **Effacer** | L'action n'a pas de touche. |

Une note en rouge signale une touche partagée par deux actions, une touche que le navigateur se réserve (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` et autres,
la page ne les reçoit jamais) et `Alt` avec une lettre (qui tape un caractère sur certains claviers, par exemple sous macOS). Une touche sans
`Ctrl`, `Alt` ni `Meta` ne fonctionne que lorsqu'aucun champ de texte n'a le focus. Les touches sont enregistrées avec **Enregistrer** comme les autres
paramètres et s'appliquent immédiatement dans les histoires ouvertes.

![Paramètres, Raccourcis clavier](../images/settings-shortcuts.png)

### Notifications

Une notification de bureau du navigateur lorsqu'un modèle a terminé, pour que vous puissiez quitter l'onglet pendant qu'il travaille. L'onglet comporte une case à cocher
**Utiliser les notifications du bureau**, les boutons ci-dessous et une liste de ce qui envoie des notifications :

- **Génération de l'histoire**, **Annoter avec l'IA**, **Annoter avec l'IA (automatic)**, **Réécrire**, **Redraft (automatic)**, **Rédiger des instructions**,
  **Résumé**, **Refaire tous les résumés** et **Assistant d'aide**, ainsi que ce qu'ajoutent les [extensions](extensions/index.md), nommé d'après l'extension
  (*Critique : générer une critique*, *Générateur de lore : générer du lore*, *Générateur d'images : générer l'image*, *Plan des arcs : générer des chapitres*...).
  Les entrées *Générateur de manga* marquées *(automatic)* correspondent à son mode continu.
- Les entrées marquées *(automatic)* sont les exécutions que le livre lance de lui-même : l'[annotation automatique](books/story-editor.md) après une génération
  et la réécriture qui la suit. Elles se choisissent séparément de la boîte de dialogue que vous ouvrez vous-même : si **Annoter avec l'IA** est coché et
  **Annoter avec l'IA (automatic)** ne l'est pas, l'annotation automatique est silencieuse ; si seule l'entrée automatique est cochée, seule l'annotation
  automatique envoie une notification.
- Une exécution qui se termine par une erreur envoie aussi une notification (*… failed*), pas celle que vous arrêtez vous-même.

La case à cocher active les notifications pour votre compte et rend disponibles deux boutons. **Enregistrer ce navigateur** demande l'autorisation
au navigateur (à partir de ce clic) ; la ligne sous les boutons indique ce que dit ce navigateur : autorisé, bloqué (autorisez-le dans les paramètres
de site du navigateur) ou pas encore demandé. L'autorisation appartient au navigateur, pas à votre compte : chaque navigateur ou appareil sur lequel vous voulez
des notifications doit être enregistré une fois, la case à cocher et la liste sont les mêmes partout. **Envoyer une notification de test** en affiche une
immédiatement, même lorsque la page est au premier plan.

Le champ **Filtrer** restreint la liste selon le nom ; **Cocher ceux affichés** et **Décocher ceux affichés** agissent sur les entrées qu'il affiche et laissent les autres
en l'état. Une notification n'est affichée que lorsque vous ne regardez pas la page (autre onglet, ou fenêtre qui n'est pas au premier plan) ; un clic dessus
ramène la page.

Les notifications nécessitent une adresse `https://` ou `localhost` : sur une simple adresse `http://` d'un serveur de votre réseau, le navigateur ne les
propose pas, et l'onglet le signale. Un onglet que le navigateur a mis en veille (généralement sur un téléphone) ne peut pas non plus les afficher. L'onglet est enregistré avec le bouton
**Enregistrer** des paramètres, comme les autres.

<a id="phrase-watch-list"></a>

### Liste de surveillance des expressions

Votre [liste de surveillance des expressions](books/annotations.md#watching-for-phrases), que tous les livres utilisent (les dossiers et les livres y ajoutent les leurs), et les
**annotation templates** parmi lesquels choisissent ses entrées ainsi que les entrées des dossiers et des livres : ce que dit la note d'une expression trouvée,
son type et le fait qu'elle soit transmise ou non au modèle. Elle est enregistrée avec le bouton **Enregistrer** des paramètres, comme les autres onglets.

![La liste de surveillance des expressions dans les paramètres](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Clés d'API

Des clés pour les programmes et les scripts qui utilisent Marginalia par son API HTTP (`/api/v1`) : un programme envoie la clé dans l'en-tête
`Authorization: Bearer <key>` et fait ce que vous pourriez faire, dans vos livres. Réservé aux administrateurs et aux utilisateurs disposant de l'autorisation
[*Accès à l'API*](administration/permissions.md), ou ouvert à tout le monde si l'administrateur a ouvert l'API à tous les utilisateurs ; sans elle, l'onglet
l'indique. L'administrateur peut aussi désactiver les clés d'API (**Admin → Accès à l'API**) ; l'onglet l'indique alors.

![L'onglet des clés d'API](../images/settings-api-keys.png)

![Une nouvelle clé, affichée une seule fois](../images/api-key-created.png)

**Nouvelle clé d'API** demande un **Nom** (ce qui utilise la clé, pour que vous sachiez laquelle révoquer), l'**Accès** et la date à laquelle elle
**Expire** (après un nombre de jours, ou jamais si le champ est vide). L'accès peut combiner librement :

| Accès | |
|---|---|
| **Lire** | Vos livres et vos dossiers, et les commandes qui ne font que lire. |
| **Write** | Toutes les commandes, y compris celles qui modifient ou suppriment ; inclut *Lire*. |
| **Mettre à jour l'installation** | Réservé aux administrateurs : la [mise à jour](administration/updates.md) de l'installation (son état, son journal, son lancement). |
| **Gérer les extensions** | Réservé aux administrateurs : installer, mettre à jour, arrêter et supprimer des [extensions](administration/extensions.md). |

Toute clé peut lire la version de Marginalia. Ne donnez à une clé que ce dont son programme a besoin : un script qui installe des plugins n'a besoin que de
*Gérer les extensions*, et une telle clé ne peut pas toucher à vos livres. La mise à jour et les extensions cessent de fonctionner pour une clé quand son propriétaire n'est plus administrateur ; ses autres
accès sont conservés.

La clé n'est affichée qu'une fois, juste après sa création : copiez-la à ce moment-là, car Marginalia n'en conserve qu'une empreinte et ne peut plus la montrer. La
liste affiche vos clés avec le début de chacune, la date de sa création, celle de son expiration et celle de sa dernière utilisation ; le bouton en forme de corbeille
**révoque** une clé, et les programmes qui l'utilisent perdent aussitôt l'accès. Le bouton en forme de stylo **modifie** une clé : son nom, son accès et
le nombre de jours avant son expiration (vide : jamais ; les jours restants sont préremplis, et une clé expirée conserve son expiration sauf si vous saisissez
un nouveau nombre de jours). La clé elle-même reste la même, si bien que les programmes qui l'utilisent continuent avec le nouvel accès. Une clé cesse aussi de fonctionner quand elle
expire et quand un administrateur retire l'autorisation. Les clés sont enregistrées lorsque vous les créez, les modifiez ou les révoquez, et non par le bouton
**Enregistrer** des paramètres.

<a id="devices"></a>

#### Appareils

Quand l'administrateur propose la **device login** (**Admin → Accès à l'API**), un programme ou un appareil peut se connecter sans clé :

1. Il affiche un code tel que `WDJB-MJHT` et un lien vers ce Marginalia.
2. Ouvrez le lien (connectez-vous d'abord si on vous le demande), ou appuyez sur **Connecter un appareil** dans cet onglet et saisissez le code.
3. Vérifiez le nom de l'appareil, puis appuyez sur **Approuver** (ou **Refuser**).

**Associer un appareil** affiche à la place un code QR : un appareil muni d'une caméra le scanne et se trouve approuvé de lui-même, sans code à saisir. Gardez la
fenêtre ouverte jusqu'à ce qu'elle indique que l'appareil est connecté. Si l'adresse qu'il contient est `localhost`, remplacez-la par celle que l'appareil peut atteindre
(l'adresse de cet ordinateur sur votre réseau, ou l'adresse publique du serveur). Le code ne fonctionne qu'une fois, et seulement tant que la fenêtre est ouverte.

![Associer un appareil : l'adresse que l'appareil peut atteindre et le code QR à scanner](../images/api-pair-device.png)

Un appareil lit et écrit, mais ne met jamais à jour l'installation et ne gère jamais les extensions. Il figure dans la liste avec vos clés et se révoque de la
même façon ; il reste connecté (il renouvelle ses jetons de lui-même) jusqu'à ce que vous le révoquiez, que l'administrateur désactive la device login, ou qu'il
reste inutilisé aussi longtemps que la durée fixée par l'administrateur.

**La page de l'API** : ouvrez `/api/v1/` de votre Marginalia dans un navigateur (par exemple `https://marginalia.example.org/api/v1/`) pour voir tous
les appels, leurs arguments et leurs réponses. Collez une clé dans **Clé d'API** en haut : la page liste alors aussi toutes les commandes que cette clé peut
exécuter, chacune avec ses arguments, et **Try it out** → **Execute** envoie l'appel avec cette clé et affiche la réponse. Les appels sont
réels : une commande modifie votre livre, une mise à jour redémarre le serveur. La page ne conserve la clé que tant que l'onglet est ouvert, jamais sur le disque.

La liste de vos livres indique le [dossier](books/folders.md) dans lequel se trouve chaque livre (son nom et son chemin), et la liste de vos dossiers
montre comment ils s'imbriquent et quels livres chacun contient. Un livre dont la case **Seulement dans l'API étendue** est cochée dans son
[onglet About](books/managing-books.md#the-about-tab) est exclu des deux listes, sauf si le programme demande tous les livres (`?all`) ; un
programme peut tout de même travailler dessus à partir de son uuid.

Pour les développeurs, les appels sont décrits dans le [manuel du développeur](../developer/api.md).

### Extension Settings

Les paramètres des [extensions](extensions/index.md) installées, avec une section par extension (par exemple *Paramètres du critique*
et *Paramètres de SideQuery*). Ils sont enregistrés avec le même bouton **Enregistrer**. L'onglet est vide quand aucune extension dotée de
paramètres n'est installée.

![L'onglet Extension Settings avec les paramètres du Lore Generator](../images/settings-extensions.png)
