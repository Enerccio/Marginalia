---
label: Compte et paramètres
order: 920
icon: person
---

# Compte et paramètres

Tout ce que vous créez dans Marginalia appartient à votre compte : livres, lorebooks, étiquettes, fournisseurs d'inférence, protocoles
et paramètres. Les autres utilisateurs ne les voient pas (sauf les livres que vous [publiez](books/publishing.md)), et vous ne voyez pas les leurs.

<a id="your-account"></a>

## Votre compte

Les boutons en bas de l'espace de travail :

| Bouton | |
|---|---|
| **Language** | La langue de l'interface, voir [Langue](#language). |
| bouton soleil / lune | À côté de la langue : bascule entre le thème sombre et le thème clair, voir [Thème](#theme). |
| **Change Password** | Modifie votre mot de passe, votre nom d'utilisateur et votre nom complet, voir ci-dessous. |
| **Logout** | Vous déconnecte sur cet appareil. |
| **Admin** | Réservé aux administrateurs, voir [Administration](administration/index.md). |

<a id="changing-the-password"></a>

### Changer le mot de passe

**Change Password** ouvre une boîte de dialogue avec les champs **Username**, **Full Name**, **Current Password**, **Password** et
**Repeat password** :

- saisissez votre **mot de passe actuel** pour toute modification (laissez le champ vide si votre compte n'a pas de mot de passe) ;
- pour changer de mot de passe, saisissez le nouveau dans les deux champs de mot de passe ;
- laissez les deux champs de mot de passe vides pour ne modifier que le nom et conserver le mot de passe ;
- cochez **Log out everywhere else (other browsers and all saved logins)** pour déconnecter votre compte de tous les autres appareils
  sans changer le mot de passe, voir ci-dessous ;
- le nom d'utilisateur ne doit pas être utilisé par un autre compte, même avec des majuscules différentes, et il ne peut pas contenir
  `/ \ : * ? " < > |`, commencer ou finir par un point, ni se terminer par `-deleted`. Le modifier déplace vos fichiers avec lui et déconnecte
  votre compte de vos autres appareils.

Cliquez sur **OK** pour enregistrer. Si le mot de passe actuel est erroné, rien n'est enregistré.

Changer le mot de passe met fin à toutes les connexions mémorisées (*Save login*), sur tous les appareils, y compris celui-ci : il faut
s'y reconnecter avec le nouveau mot de passe. Vos autres sessions ouvertes en ce moment (un navigateur sur un autre appareil qui affiche
encore l'espace de travail) sont également fermées ; seule celle dans laquelle vous travaillez continue. Si vous avez perdu un appareil ou si votre mot de passe a fuité,
changer le mot de passe déconnecte cet appareil.

**Log out everywhere else** fait la même chose sans nouveau mot de passe : toutes les connexions mémorisées de votre compte sont oubliées et
toutes les autres sessions ouvertes sont fermées. Utilisez cette option si vous êtes resté connecté quelque part, par exemple sur un ordinateur qui
n'est pas le vôtre. Elle exige votre mot de passe actuel, comme toute autre modification dans cette boîte de dialogue. La session dans laquelle vous vous trouvez reste ouverte, mais
sa connexion mémorisée est elle aussi oubliée : ce navigateur vous demandera donc également le mot de passe la prochaine fois.

Une génération lancée par une session qui prend fin (y compris par une déconnexion) s'arrête avec elle ; les agents continuent de travailler et vous trouvez
leurs résultats à votre retour.

<a id="language"></a>

### Langue

Le sélecteur **Language** au-dessus des boutons fait passer l'interface dans une autre langue. Ce choix est enregistré dans
votre compte : la page se recharge dans la nouvelle langue, de même que toutes les autres pages que vous avez ouvertes (sur un autre appareil
aussi), et il est repris à votre prochaine connexion. L'écran de connexion lui-même est toujours dans la langue par défaut.

La liste ne contient que les langues installées. L'anglais, le japonais, le français, l'espagnol, l'allemand, le coréen et l'italien sont fournis avec Marginalia ; un administrateur
peut en ajouter d'autres en chargeant une [extension](extensions/index.md), par exemple la
[localisation chinoise](extensions/chinese-localization.md). Les textes qu'une langue ne traduit pas sont affichés en anglais. Les extensions fournies apportent leurs propres textes en japonais, chinois, français, espagnol, allemand, coréen et italien (les textes chinois apparaissent lorsque la localisation chinoise est chargée).
Les dates sont écrites selon les usages de la langue. Vos livres et leurs textes ne sont pas traduits, seulement l'interface.

![Le sélecteur Language](../images/language-selector.png)

![L'espace de travail en japonais](../images/ui-japanese.png)

<a id="theme"></a>

### Thème

Le bouton à côté du sélecteur **Language** fait basculer l'interface entre le thème sombre (par défaut) et le
thème clair. Ce choix est enregistré dans votre compte et repris à votre prochaine connexion, sur n'importe quel appareil ; une page
déjà ouverte dans un autre onglet change lorsqu'elle est rechargée. Les graphiques et la carte des relations prennent les couleurs du thème
à leur ouverture.

![L'espace de travail avec le thème clair](../images/theme-light.png)

<a id="logging-in"></a>

### Se connecter

**Save login**, sur l'écran de connexion, vous garde connecté sur cet appareil pendant 30 jours (sur un serveur, cela nécessite HTTPS, voir
[Serveur (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Logout** y met fin.

Un compte peut avoir un mot de passe vide ; vous vous connectez alors avec le seul nom d'utilisateur. Si un administrateur a effacé votre
mot de passe oublié, connectez-vous de cette façon et définissez tout de suite un nouveau mot de passe avec **Change Password**. C'est pratique pour l'application de bureau sur
votre propre ordinateur, mais ne le faites jamais sur un serveur accessible à d'autres.

<a id="settings"></a>

## Paramètres

L'onglet **Settings** regroupe vos valeurs par défaut pour tous vos livres.

![L'onglet Settings](../images/settings-defaults.png)

En haut se trouvent trois boutons :

- **Import Backup as New Book** - crée un livre à partir d'un fichier de sauvegarde, voir
  [Sauvegardes de livres](books/backups.md#importing-a-backup-as-a-new-book) ;
- **Discard Changes** - abandonne les modifications non enregistrées et recharge les paramètres enregistrés ;
- **Save** - enregistre les paramètres.

!!!info Modifications non enregistrées
Les paramètres ne sont pas enregistrés automatiquement. Dès que vous modifiez un champ (y compris les paramètres des extensions), *Unsaved changes*
apparaît en haut, et les autres onglets, **Admin** et **Logout** sont verrouillés. Cliquez sur **Save** ou sur **Discard Changes** pour
les déverrouiller.
!!!

<a id="general-settings"></a>

### Paramètres généraux

| Champ | |
|---|---|
| **Default Model** | Le [fournisseur d'inférence](inference-providers.md) avec lequel démarrent les nouveaux livres. |
| **Default Protocol** | Le [protocole](protocols.md) avec lequel démarrent les nouveaux livres. |
| **Default model for annotating**, **Default protocol for annotating** | Le modèle qui [annote une partie](books/annotations.md#letting-a-model-annotate) quand vous n'en choisissez pas un autre pour l'exécution. Un champ vide désigne le modèle du livre. |
| **Backup Strategy** | Les [sauvegardes de livres](books/backups.md#automatic-backups) automatiques pour les livres sans stratégie propre : *No Backups*, *After N Messages* ou *After N Minutes*, avec le nombre à côté. |
| **Versions kept per part** | Le nombre de versions antérieures du texte d'une partie que l'[historique](books/version-history.md#how-many-versions-are-kept) conserve pour tous vos livres, sauf si un dossier, un livre ou l'administrateur le limite davantage. Un champ vide ne fixe aucune limite ici ; **0** ne conserve aucun historique. |
| **Parts loaded at once in the story** | Le nombre de parties d'un livre que l'[histoire](books/story-editor.md) et la [visionneuse](books/publishing.md) gardent chargées. L'histoire commence par les dernières parties, la visionneuse là où vous avez arrêté de lire (ou par les premières parties) ; les parties précédentes et suivantes sont chargées au fil du défilement, et celles qui sont loin de vous sont de nouveau déchargées. Un champ vide charge toutes les parties d'un coup. |
| **Minutes a paused run waits** | La durée pendant laquelle une exécution que vous avez mise en pause dans le [panneau des exécutions](books/story-editor.md#the-panel-of-the-runs) ([ce qui suit une partie générée](books/story-editor.md#what-follows-a-generated-part), l'option **Write automatically** du planificateur) attend avant son étape suivante si vous n'appuyez pas sur **Resume**. 15 par défaut ; **0** attend jusqu'à ce que vous la repreniez. |
| **Daily goal: words written**, **Daily goal: minutes of editing** | L'objectif d'une journée pour le calendrier des [statistiques d'écriture](books/statistics.md#the-daily-goal) : les mots que vous écrivez vous-même et les minutes que vous passez à réviser, tous livres confondus. Un champ vide signifie aucun objectif. |
| **Record writing statistics**, **Keep statistics for (months)** | Indique si vos [statistiques d'écriture](books/statistics.md#privacy-clearing-not-recording-keeping-less) sont comptabilisées, et pendant combien de mois elles sont conservées (vide ou 0 : toutes). Un administrateur peut désactiver l'enregistrement pour tout le monde et fixer une durée plus courte. |

*Default Model* et *Default Protocol* ne servent qu'à la création d'un livre ; les modifier ne change pas les livres
existants. L'extension [Lore Generator](extensions/lore-generator.md) n'a pas de livre et génère avec ces valeurs. La stratégie de sauvegarde s'applique à tous les livres sans *Per manuscript override*, à partir de leur prochaine partie générée.
<a id="templates"></a>

### Modèles

Les valeurs par défaut des [prompts de livre](books/prompts.md) :

| Champ | |
|---|---|
| **Prompt language** | La langue des prompts intégrés : anglais (par défaut), japonais, français, espagnol, allemand, italien, coréen, ou chinois lorsque la [localisation chinoise](extensions/chinese-localization.md) est chargée. Voir [Langue des prompts](#prompt-language) ci-dessous. |
| **Master Template** | La structure du prompt, voir [Modèle principal](books/prompts.md#master-template). |
| **Point of View (POV)**, **Tense** | La voix narrative et le temps du récit. |
| **Style** | Les consignes de style et de ton. |
| **Default User Prompt** | La demande pour chaque partie, voir [Prompt utilisateur](books/prompts.md#user-prompt). |
| **Default Summary Prompt** | La demande d'un [résumé](books/summaries.md#the-summary-prompt). |
| **Default Meta Summary Prompt** | La demande d'un [méta-résumé](books/summaries.md#the-meta-summary-prompt), qui fusionne des résumés. |
| **Redraft System Prompt**, **Redraft Prompt** | Le message système et le dernier message d'une [réécriture](books/story-editor.md#redrafting-a-part) d'une partie, voir [Prompt de réécriture](books/prompts.md#redraft-prompt). |
| **Annotate System Prompt**, **Annotate Prompt** | Le message système et le dernier message de la demande faite à un modèle d'[annoter](books/annotations.md#letting-a-model-annotate) une partie, voir [Prompt d'annotation](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Ce que le modèle recherche quand il annote, pour les livres et les dossiers qui ne définissent rien, voir [Prompt d'annotation](books/prompts.md#annotate-prompt). |
| **Impersonate Prompt** | La demande faite à un modèle de [rédiger les instructions](books/story-editor.md#drafting-the-instructions) du prochain tour à votre place, voir [Prompt d'incarnation](books/prompts.md#impersonate-prompt). |
| **Compaction prompt of agents** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Ce qui est demandé à vos agents quand vous les [`/compact`](agents.md#running-a-command-yourself), si leur propre prompt de compaction est vide ; s'il est vide ici, c'est celui défini par votre administrateur qui s'applique, sinon celui intégré. |
| **Instructions of agents (agents.md)** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Vos instructions pour les agents qui n'en ont pas de propres, ajoutées à leur prompt à chaque exécution. Vide signifie aucune. |
| **Message to a URL when an agent needs you**, **Format of the message**, **Also when the application is open**, **Send a test message** | Uniquement pour les utilisateurs disposant de la permission [*Notifications*](administration/permissions.md) (et pas seulement ceux qui utilisent des [agents](agents.md)), dans l'onglet *General*, et seulement si votre administrateur l'autorise. L'adresse à laquelle envoyer un court message quand un agent pose une question, vous attend, termine ou échoue alors que l'application est fermée : voir [Quand vous n'êtes pas là](agents.md#when-you-are-not-there). |
| **System prompt of agents** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Ce que vos agents sont censés être, tel qu'on le leur indique, quand leur propre prompt système est vide ; s'il est vide ici, c'est celui défini par votre administrateur qui s'applique, sinon celui intégré. Du texte brut, pas un modèle. |

![L'onglet Templates](../images/settings-templates.png)

Plus bas, pour un utilisateur autorisé à utiliser les agents, se trouvent les prompts des agents :

![Les prompts des agents dans l'onglet Templates](../images/settings-templates-agents.png)

Chaque champ affiche en gris la valeur par défaut intégrée tant qu'il est vide, et dispose de la fenêtre d'aide avec
**Insert Default Template** et les [variables et macros](templates/index.md) disponibles.

<a id="prompt-language"></a>

#### Langue des prompts

**Prompt language** choisit la langue des prompts intégrés : ce que représente un champ vide (le texte gris change dès que
vous choisissez une autre langue), et donc ce qui est envoyé au modèle pour la génération, les résumés, la réécriture, les
annotations et l'incarnation. Les prompts des plugins qui ont les leurs (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) et ceux des agents la suivent aussi.
Elle est indépendante de la langue de l'interface : vous pouvez utiliser l'application en anglais et envoyer des prompts en japonais.
Un modèle suit mieux les instructions dans la langue de l'histoire, choisissez donc celle dans laquelle vos livres sont écrits. Seuls les
prompts intégrés changent : un prompt que vous avez écrit vous-même, ici ou dans un livre ou un dossier, reste tel quel. Un [agent](agents.md)
lit ses prompts et ses notifications dans sa propre langue (*Language* dans les réglages de l'agent), et non dans celle-ci.

Ces valeurs par défaut s'appliquent à **tous les livres dont le champ correspondant est vide**, immédiatement, et pas seulement aux nouveaux livres. Un livre qui
définit sa propre valeur dans son onglet *Prompts* la conserve. Ainsi :

- définissez ici ce que tous vos livres ont en commun ;
- définissez ce qui est propre à un livre dans son onglet *Prompts* ;
- videz le champ d'un livre pour le ramener à la valeur par défaut de *Settings*.

### Styles

Les styles de texte de vos livres : l'apparence du texte des parties dans l'histoire et dans le lecteur. L'onglet liste les styles **Normal**
et **Book**, fournis par l'application et non modifiables (ils sont marqués *built in*), ainsi que les vôtres.
Sélectionnez un style pour le modifier à droite ; les boutons sous la liste sont les suivants :

- **Duplicate** - crée un style personnel à partir de celui sélectionné (y compris à partir d'un style intégré : c'est ainsi que l'on commence), nommé
  *... (copy)*, que vous pouvez ensuite renommer et modifier ;
- **Delete** - supprime l'un de vos styles ; un style intégré ne peut pas être supprimé ;
- **Set as default** - fait de ce style celui qu'utilisent les livres, sauf s'ils en [choisissent un autre](books/story-editor.md#text-styles) dans le
  menu des réglages de l'histoire. Le style par défaut est marqué *default* dans la liste.
- **Export** et **Import** - enregistrent le style sélectionné dans un fichier `.style.json`, et ajoutent aux vôtres les styles d'un tel fichier (ils ne sont pas
  conservés tant que vous n'enregistrez pas les réglages). Voir [Partager un style](books/styling-guide.md#share-a-style-export-and-import).

Le [guide des styles](books/styling-guide.md) passe en revue toutes les options et propose un exemple de style à télécharger.

![L'onglet Styles, avec le style d'horreur du guide des styles sélectionné](../images/settings-styles.png)

Pour un style personnel, le formulaire de droite comporte un **Name**, la case **For exports (not offered for books)** et deux onglets. Un style est
destiné soit aux livres, soit aux exports : un style d'export est proposé dans la [boîte de dialogue d'export](books/export.md#print-styles) (l'application en fournit
quatre, les apparences des exports HTML, EPUB, PDF et Word) et ne peut pas être le style par défaut des livres, tandis qu'un style pour les livres n'est pas proposé
dans la boîte de dialogue d'export. La liste les marque *(export)*.

- **Options** - réparties en groupes : *Text* (police, taille, interligne, espacement des lettres et des mots, couleur, alignement, césure, espace
  entre les paragraphes, **retrait de première ligne** des paragraphes et **lettrine** après les titres), *Page* (la largeur de la colonne
  de texte, centrée, et la **couleur de fond**, qui remplit toute la zone derrière le texte), *Emphasis, links and code* (les couleurs du texte en italique et en gras et des liens, la
  police du code), *Quotes*, *Headings* (police, taille du premier niveau, couleur, alignement, petites capitales), ainsi que le symbole et la
  couleur du *Scene break* (`---`). Une case accepte n'importe quelle valeur CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`) ; une case vide
  conserve l'apparence de l'application. Les cases de police proposent des familles de polices courantes et acceptent les vôtres.
- **Custom CSS** - votre propre CSS, ajouté après les options et appliqué à l'intérieur du style, de sorte qu'une règle que vous écrivez ne concerne que le
  texte portant ce style : `.chat-message-markdown p { text-indent: 1.5em !important; }` met les paragraphes en retrait, et les déclarations simples
  (`font-size: 1.2rem;`) s'appliquent à tout le texte. En dessous, **Generated CSS** affiche la feuille de style produite par les options (en lecture seule).
  Les accolades `{ }` doivent correspondre, sinon le style n'est pas enregistré.

![L'onglet Custom CSS d'un style](../images/settings-styles-css.png)

Sous le formulaire, **Preview** montre un exemple de texte dans le style et suit chaque modification au fil de votre saisie.

Comme les autres onglets, l'onglet Styles est enregistré avec le bouton **Save** des réglages, et **Discard Changes** annule aussi ses
modifications : dupliquer, modifier, supprimer et définir le style par défaut ne changent que la copie de travail, et *Unsaved changes* (ainsi que
le cadenas) apparaît dès que vous faites l'une de ces actions. Un style sans nom, ou un CSS personnalisé dont les accolades ne correspondent pas, est
refusé à l'enregistrement.
### Exports

Les réglages d'exportation de chaque format de fichier : l'onglet a une section pour chaque format qui comporte quelque chose à régler (**Plain text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown with front matter**, **Obsidian vault** ; cliquez sur son nom pour l'ouvrir).

- **Print style** (HTML, Word, PDF et EPUB, les formats avec polices et couleurs) - le style que la [boîte de dialogue d'exportation](books/export.md) présélectionne
  pour le format. Au départ, il s'agit de l'apparence que l'application fournit pour ce format (**HTML page**, **PDF book**...) ; la liste contient les
  [styles pour les exportations](#styles), ceux qui sont intégrés et les vôtres. Choisissez-en un autre pour exporter ce format avec lui à chaque fois, jusqu'à ce que vous changiez
  le choix dans la boîte de dialogue pour une exportation donnée.
- **Front matter** (Markdown avec front matter et coffre Obsidian) - le bloc YAML qui ouvre le fichier, avec `{{title}}`, `{{author}}`,
  `{{language}}` et `{{exportDate}}`. S'il est vide, le bloc par défaut est utilisé.
- **Title page** (tous les formats sauf ceux destinés à d'autres outils ; le coffre Obsidian la place dans la note du livre) - le modèle de la page de titre, un modèle Handlebars qui produit du Markdown, avec `{{title}}` et
  `{{author}}` (l'icône d'information du champ les énumère). S'il est vide, le modèle par défaut est utilisé : le titre en intertitre et l'auteur en italique en dessous.
  **Fill default**, dans la bulle d'information, vous permet de partir du modèle par défaut.
- **Authorship statement** (tous les formats sauf la conversation SillyTavern) - le texte que la case à cocher *Include authorship statement* de l'exportation
  ajoute à la fin : `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` et `{{models}}` (les modèles séparés par des virgules, vide s'il n'y en a aucun). S'il est vide, le texte par défaut est utilisé.

Ce sont vos versions : un livre ou un dossier peut avoir les siennes, voir [Modèle de page de titre](books/export.md#title-page-template). L'onglet est enregistré avec le bouton **Save** des paramètres, et **Discard Changes** abandonne ses modifications, comme pour les autres. Un modèle non valide
est refusé à l'enregistrement. Un style que vous créez dans l'onglet Styles peut être choisi ici après l'enregistrement.

![L'onglet Exports, avec la section HTML ouverte](../images/settings-exports.png)

<a id="tags"></a>

### Étiquettes

Un tableau de toutes vos étiquettes (celles que vous attribuez aux livres, aux lorebooks et aux entrées de lorebook) avec le nombre d'objets auxquels chaque
étiquette est liée. Cliquez sur l'en-tête d'une colonne pour trier selon celle-ci. Contrairement aux autres onglets, celui-ci agit immédiatement : il ne fait pas partie des
modifications non enregistrées et il n'y a rien à enregistrer.

![L'onglet Tags](../images/settings-tags.png)

| Bouton | |
|---|---|
| **Rename** (crayon) | Demande le nouveau nom de l'étiquette ; chaque objet conserve l'étiquette sous son nouveau nom. |
| **Delete** (corbeille) | Demande une confirmation, puis supprime l'étiquette et la retire de tous les objets qui la portent. |

Si le nouveau nom est celui d'une autre étiquette (la comparaison des noms ignore la casse), le renommage rendrait les deux étiquettes
identiques : on vous demande donc s'il faut les **fusionner**. Merge déplace vers l'étiquette existante tout ce qui portait l'étiquette renommée,
puis supprime cette dernière ; un objet qui avait les deux se retrouve avec l'étiquette existante une seule fois. Avec Cancel, rien
ne change et l'étiquette garde son ancien nom.

![Demande de confirmation pour fusionner deux étiquettes](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Raccourcis clavier

Les touches des [raccourcis de l'éditeur d'histoire](books/story-editor.md#keyboard-shortcuts) (ils fonctionnent dans l'éditeur
d'histoire sur un ordinateur, la [mise en page pour téléphone](phone.md) n'en a aucun).
Le tableau répertorie toutes les actions, y compris celles qu'apportent les [extensions](extensions/index.md), avec leur touche, ainsi que les touches des boutons de la fenêtre [Organiser](books/folders.md#organise) de la liste des livres. Chaque élément du menu des paramètres de l'histoire, du menu d'une partie et du menu du clic droit sur son texte est une action ici (la plupart n'ont pas de touche tant que vous ne leur en donnez pas une), et les menus affichent la touche à côté de l'élément.

| Bouton | |
|---|---|
| **Record** | Appuyez sur la nouvelle combinaison de touches (les touches de modification d'abord ou en même temps, p. ex. `Ctrl+Shift+K`) ; un clic n'importe où ailleurs annule. |
| **Reset to default** | Rend à l'action sa touche par défaut. |
| **Clear** | L'action n'a plus de touche. |

Une note en rouge signale une touche partagée par deux actions, une touche que le navigateur se réserve (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` et similaires,
la page ne les reçoit jamais) et `Alt` avec une lettre (qui saisit un caractère sur certains claviers, p. ex. sous macOS). Une touche sans
`Ctrl`, `Alt` ni `Meta` ne fonctionne que lorsqu'aucun champ de texte n'a le focus. Les touches sont enregistrées avec **Save**, comme les autres
paramètres, et s'appliquent immédiatement dans les histoires ouvertes.

![Paramètres, raccourcis clavier](../images/settings-shortcuts.png)

### Notifications

Une notification de bureau du navigateur lorsqu'un modèle a terminé, pour que vous puissiez quitter l'onglet pendant qu'il travaille. L'onglet comporte une case à cocher
**Use desktop notifications**, les boutons décrits plus bas et une liste de ce qui déclenche une notification :

- **Story generation**, **Annotate with AI**, **Annotate with AI (automatic)**, **Redraft**, **Redraft (automatic)**, **Draft Instructions**,
  **Summary**, **Resummarize all summaries** et **Help assistant**, ainsi que ce qu'ajoutent les [extensions](extensions/index.md), sous le nom de l'extension
  (*Reviewer: generate a review*, *Lore Generator: generate lore*, *Image Generator: generate the image*, *Arc Outline: generate chapters*...).
  Les entrées de *Manga Generator* marquées *(automatic)* correspondent à son mode continu.
- Les entrées marquées *(automatic)* sont les exécutions que le livre lance de lui-même : l'[annotation automatique](books/story-editor.md) après une génération
  et la réécriture qui la suit. Elles se choisissent séparément de la boîte de dialogue que vous ouvrez vous-même : si **Annotate with AI** est coché mais pas
  **Annotate with AI (automatic)**, l'annotation automatique reste silencieuse ; si seule l'entrée automatique est cochée, seule l'annotation
  automatique envoie une notification.
- Une exécution qui se termine par une erreur envoie aussi une notification (*… failed*), mais pas celle que vous arrêtez vous-même.

La case à cocher active les notifications pour votre compte et rend deux boutons disponibles. **Register this browser** demande l'autorisation
au navigateur (à partir de ce clic) ; la ligne sous les boutons indique la réponse de ce navigateur : autorisé, bloqué (autorisez-les dans les paramètres de site
du navigateur) ou pas encore demandé. L'autorisation appartient au navigateur, et non à votre compte : chaque navigateur ou appareil sur lequel vous voulez
des notifications doit être enregistré une fois, tandis que la case à cocher et la liste sont les mêmes partout. **Send a test notification** en affiche une
immédiatement, même quand la page est au premier plan.

Le champ **Filter** restreint la liste par nom ; **Check shown** et **Uncheck shown** agissent sur les entrées affichées et laissent les autres
telles quelles. Une notification n'apparaît que lorsque vous ne regardez pas la page (autre onglet, ou fenêtre qui n'est pas au premier plan) ; un clic dessus
vous ramène à la page.

Les notifications nécessitent une adresse `https://` ou `localhost` : sur une simple adresse `http://` d'un serveur de votre réseau, le navigateur ne les
propose pas, et l'onglet le signale. Un onglet que le navigateur a mis en veille (généralement sur un téléphone) ne peut pas non plus les afficher. L'onglet est enregistré avec le bouton
**Save** des paramètres, comme les autres.

<a id="phrase-watch-list"></a>

### Liste des expressions surveillées

Votre [liste des expressions surveillées](books/annotations.md#watching-for-phrases), qu'utilisent tous les livres (les dossiers et les livres y ajoutent les leurs), et les
**modèles d'annotation** parmi lesquels choisissent ses entrées et celles des dossiers et des livres : ce que dit la note d'une expression trouvée,
son type et si elle est transmise au modèle. Le tout est enregistré avec le bouton **Save** des paramètres, comme les autres onglets.

![La liste des expressions surveillées dans les paramètres](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Clés d'API

Ce sont des clés destinées aux programmes et aux scripts qui utilisent Marginalia par son API HTTP (`/api/v1`) : un programme envoie la clé dans l'en-tête
`Authorization: Bearer <key>` et peut faire, dans vos livres, ce que vous pourriez y faire. Elles sont réservées aux administrateurs et aux utilisateurs qui ont la permission
[*API access*](administration/permissions.md), ou ouvertes à tout le monde lorsque l'administrateur a ouvert l'API à tous les utilisateurs ; sans cette permission, l'onglet
vous le signale. L'administrateur peut aussi désactiver les clés d'API (**Admin → API access**) ; l'onglet l'indique alors.

![L'onglet des clés d'API](../images/settings-api-keys.png)

![Une nouvelle clé, affichée une seule fois](../images/api-key-created.png)

**New API key** vous demande un **Name** (ce qui utilise la clé, pour savoir laquelle révoquer), l'**Access** et le moment où elle expire, dans **Expires** (après un certain nombre de jours, ou jamais si le champ est vide). L'accès est une combinaison quelconque des éléments suivants :

| Accès | |
|---|---|
| **Read** | Vos livres et dossiers, ainsi que les commandes qui ne font que lire. |
| **Write** | Toutes les commandes, y compris celles qui modifient ou suppriment ; comprend *Read*. |
| **Update the installation** | Réservé aux administrateurs : la [mise à jour](administration/updates.md) de l'installation (son état, son journal, son lancement). |
| **Manage the extensions** | Réservé aux administrateurs : installer, mettre à jour, arrêter et supprimer des [extensions](administration/extensions.md). |

Toute clé peut lire la version de Marginalia. Ne donnez à une clé que ce dont son programme a besoin : un script qui installe des plugins n'a besoin que de
*Manage the extensions*, et une telle clé ne peut pas toucher à vos livres. La mise à jour et les extensions cessent de fonctionner pour une clé dès que son propriétaire n'est plus administrateur ; ses autres
accès sont conservés.

La clé n'est affichée qu'une fois, juste après sa création : copiez-la à ce moment-là, car Marginalia n'en conserve qu'une empreinte et ne peut plus l'afficher. La
liste présente vos clés avec le début de chacune, sa date de création, sa date d'expiration et sa dernière utilisation ; le bouton en forme de corbeille
**révoque** une clé, et les programmes qui l'utilisent perdent aussitôt leur accès. Le bouton en forme de stylo **modifie** une clé : son nom, son accès et
le nombre de jours avant son expiration (vide : jamais ; les jours restants sont préremplis, et une clé expirée conserve son expiration tant que vous n'indiquez pas
un nouveau nombre de jours). La clé elle-même reste la même, de sorte que les programmes qui l'utilisent continuent avec le nouvel accès. Une clé cesse aussi de fonctionner lorsqu'elle
expire et lorsqu'un administrateur retire la permission. Les clés sont enregistrées quand vous les créez, les modifiez ou les révoquez, et non par le bouton
**Save** des paramètres.

<a id="devices"></a>

#### Appareils

Lorsque l'administrateur propose la **connexion par appareil** (**Admin → API access**), un programme ou un appareil peut se connecter sans clé :

1. Il affiche un code du type `WDJB-MJHT` et un lien vers ce Marginalia.
2. Ouvrez le lien (connectez-vous d'abord si on vous le demande), ou appuyez sur **Connect a device** dans cet onglet et saisissez le code.
3. Vérifiez le nom de l'appareil, puis appuyez sur **Approve** (ou **Deny**).

**Pair a device** affiche à la place un code QR : un appareil muni d'une caméra le scanne et est approuvé automatiquement, sans code à saisir. Gardez la
fenêtre ouverte jusqu'à ce qu'elle indique que l'appareil est connecté. Si l'adresse qui y figure est `localhost`, remplacez-la par celle que l'appareil peut atteindre
(l'adresse de cet ordinateur sur votre réseau, ou l'adresse publique du serveur). Le code ne fonctionne qu'une fois, et seulement tant que la fenêtre est ouverte.

![Pair a device : l'adresse que l'appareil peut atteindre et le code QR à scanner](../images/api-pair-device.png)

Un appareil peut lire et écrire, mais jamais mettre à jour l'installation ni gérer les extensions. Il figure dans la liste avec vos clés et se révoque de la
même façon ; il reste connecté (il renouvelle lui-même ses jetons) jusqu'à ce que vous le révoquiez, que l'administrateur désactive la connexion par appareil, ou qu'il
reste inutilisé pendant la durée fixée par l'administrateur.

**La page de l'API** : ouvrez `/api/v1/` de votre Marginalia dans un navigateur (par exemple `https://marginalia.example.org/api/v1/`) pour voir tous les
appels, leurs arguments et leurs réponses. Collez une clé dans **API key** en haut : la page affiche alors aussi toutes les commandes que cette clé peut
exécuter, chacune avec ses arguments, et **Try it out** → **Execute** envoie l'appel avec cette clé et montre la réponse. Les appels sont
réels : une commande modifie votre livre, une mise à jour redémarre le serveur. La page ne conserve la clé que tant que l'onglet est ouvert, jamais sur le disque.

La liste de vos livres indique le [dossier](books/folders.md) dans lequel se trouve chaque livre (son nom et son chemin), et la liste de vos dossiers
montre comment ils s'imbriquent et quels livres chacun contient. Un livre dont la case **Only in the extended API** est cochée dans son
[onglet About](books/managing-books.md#the-about-tab) est absent des deux listes, sauf si le programme demande tous les livres (`?all`) ; un
programme peut tout de même travailler dessus à partir de son uuid.

Pour les développeurs, les appels sont décrits dans le [manuel du développeur](../developer/api.md).

<a id="extension-settings"></a>

### Paramètres des extensions

Les paramètres des [extensions](extensions/index.md) installées, avec une section par extension (par exemple *Reviewer Settings*
et *SideQuery Settings*). Ils sont enregistrés avec le même bouton **Save**. L'onglet est vide lorsqu'aucune extension dotée de
paramètres n'est installée.

![L'onglet Extension Settings avec les paramètres de Lore Generator](../images/settings-extensions.png)
