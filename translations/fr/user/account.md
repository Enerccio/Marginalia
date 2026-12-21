---
label: Compte et paramètres
order: 920
icon: person
---

# Compte et paramètres

Tout ce que vous créez dans Marginalia appartient à votre compte : livres, lorebooks, étiquettes, fournisseurs d'inférence, protocoles et paramètres. Les autres utilisateurs ne les voient pas (sauf les livres que vous [publiez](books/publishing.md)), et vous ne voyez pas les leurs.

<a id="your-account"></a>

## Votre compte

Les boutons en bas de l'espace de travail :

| Bouton | |
|---|---|
| **Langue** | La langue de l'interface utilisateur, voir [Langue](#language). |
| bouton soleil / lune | À côté de la langue : bascule entre le thème sombre et le thème clair, voir [Thème](#theme). |
| **Changer le mot de passe** | Modifie votre mot de passe, votre nom d'utilisateur et votre nom complet, voir ci-dessous. |
| **Déconnexion** | Vous déconnecte sur cet appareil. |
| **Administration** | Uniquement pour les administrateurs, voir [Administration](administration/index.md). |

<a id="changing-the-password"></a>

### Changer le mot de passe

**Changer le mot de passe** ouvre une boîte de dialogue avec votre **Nom d'utilisateur**, votre **Nom complet**, le **Mot de passe actuel**, le **Mot de passe** et **Répéter le mot de passe** :

- saisissez votre **mot de passe actuel** pour chaque modification (laissez le champ vide si votre compte n'a pas de mot de passe) ;
- pour changer le mot de passe, saisissez le nouveau dans les deux champs de mot de passe ;
- laissez les deux champs de mot de passe vides pour ne modifier que le nom et conserver le mot de passe ;
- cochez **Log out everywhere else (other browsers and all saved logins)** pour déconnecter votre compte de tous les autres appareils sans changer le mot de passe, voir ci-dessous ;
- le nom d'utilisateur ne doit pas être utilisé par un autre compte, même avec des majuscules différentes, et il ne peut pas contenir `/ \ : * ? " < > |`, commencer ou finir par un point, ni finir par `-deleted`. Le modifier déplace vos fichiers avec lui et déconnecte votre compte sur vos autres appareils.

Cliquez sur **OK** pour enregistrer. Avec un mot de passe actuel erroné, rien n'est enregistré.

Changer le mot de passe met fin à toutes les connexions mémorisées (*Rester connecté*), sur tous les appareils, y compris celui-ci : elles doivent se reconnecter avec le nouveau mot de passe. Vos autres sessions actuellement ouvertes (un navigateur sur un autre appareil qui affiche encore l'espace de travail) sont également terminées ; seule celle dans laquelle vous travaillez continue. Si un appareil a été perdu ou si votre mot de passe a fuité, changer le mot de passe déconnecte cet appareil.

**Log out everywhere else** fait la même chose sans nouveau mot de passe : toutes les connexions mémorisées de votre compte sont oubliées et toutes les autres sessions ouvertes sont terminées. Utilisez-le lorsque vous êtes resté connecté quelque part, par exemple sur un ordinateur qui n'est pas le vôtre. Il demande votre mot de passe actuel, comme toute autre modification dans cette boîte de dialogue. La session dans laquelle vous êtes reste ouverte, mais sa connexion mémorisée est oubliée elle aussi : ce navigateur demandera donc aussi le mot de passe la prochaine fois.

Une génération lancée par une session terminée (y compris en vous déconnectant) s'arrête avec elle ; les agents continuent de travailler et vous retrouvez leurs résultats à votre retour.

<a id="language"></a>

### Langue

Le sélecteur **Langue** au-dessus des boutons fait passer l'interface utilisateur dans une autre langue. Le choix est enregistré dans votre compte : la page se recharge dans la nouvelle langue, de même que toutes les autres pages que vous avez ouvertes (sur un autre appareil aussi), et il est réutilisé à votre prochaine connexion. L'écran de connexion s'affiche dans la langue demandée par votre navigateur, quand l'application la propose (sinon dans la langue par défaut) ; tant que vous n'avez pas choisi de langue, l'application reste dans celle-ci après la connexion également.

La liste ne contient que les langues installées. L'anglais, le japonais, le français, l'espagnol, l'allemand, le coréen et l'italien sont fournis avec Marginalia ; un administrateur peut en ajouter d'autres en chargeant une [extension](extensions/index.md), par exemple la [localisation chinoise](extensions/chinese-localization.md). Les textes qu'une langue ne traduit pas sont affichés en anglais. Les extensions fournies apportent leurs propres textes en japonais, chinois, français, espagnol, allemand, coréen et italien (les textes chinois s'affichent lorsque la localisation chinoise est chargée). Les dates sont écrites selon les usages de cette langue. Vos livres et leurs textes ne sont pas traduits, seulement l'interface.

![Le sélecteur de langue](../images/language-selector.png)

![L'espace de travail en japonais](../images/ui-japanese.png)

<a id="theme"></a>

### Thème

Le bouton à côté du sélecteur **Langue** fait passer l'interface utilisateur entre le thème sombre (par défaut) et le thème clair. Le choix est enregistré dans votre compte et réutilisé à votre prochaine connexion, sur n'importe quel appareil ; une page déjà ouverte dans un autre onglet change lorsqu'elle est rechargée. Les graphiques et la carte des relations prennent les couleurs du thème à leur ouverture.

![L'espace de travail avec le thème clair](../images/theme-light.png)

<a id="logging-in"></a>

### Connexion

**Rester connecté** sur l'écran de connexion vous garde connecté sur cet appareil pendant 30 jours (cela nécessite HTTPS sur un serveur, voir [Serveur (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Déconnexion** y met fin.

Un compte peut avoir un mot de passe vide ; vous vous connectez alors avec le seul nom d'utilisateur. Si un administrateur a effacé votre mot de passe oublié, connectez-vous ainsi et définissez aussitôt un nouveau mot de passe avec **Changer le mot de passe**. C'est pratique pour l'application de bureau sur votre propre ordinateur, mais ne le faites jamais sur un serveur accessible à d'autres personnes.

<a id="settings"></a>

## Paramètres

L'onglet **Paramètres** contient vos réglages par défaut pour tous vos livres.

![L'onglet Paramètres](../images/settings-defaults.png)

En haut se trouvent trois boutons :

- **Importer la sauvegarde comme nouveau livre** - crée un livre à partir d'un fichier de sauvegarde, voir [Sauvegardes de livres](books/backups.md#importing-a-backup-as-a-new-book) ;
- **Abandonner les modifications** - jette les modifications non enregistrées et recharge les paramètres enregistrés ;
- **Enregistrer** - enregistre les paramètres.

!!!info Modifications non enregistrées
Les paramètres ne sont pas enregistrés automatiquement. Dès que vous modifiez un champ (y compris les paramètres des extensions), *Unsaved changes* apparaît en haut, et les autres onglets, **Administration** et **Déconnexion** sont verrouillés. Cliquez sur **Enregistrer** ou **Abandonner les modifications** pour les déverrouiller.
!!!

<a id="general-settings"></a>

### Paramètres généraux

| Champ | |
|---|---|
| **Modèle par défaut** | Le [fournisseur d'inférence](inference-providers.md) avec lequel démarrent les nouveaux livres. |
| **Protocole par défaut** | Le [protocole](protocols.md) avec lequel démarrent les nouveaux livres. |
| **Modèle par défaut pour l'annotation**, **Protocole par défaut pour l'annotation** | Le modèle qui [annote une partie](books/annotations.md#letting-a-model-annotate) lorsque vous n'en choisissez pas un autre pour l'exécution. Vide : le modèle du livre. |
| **Stratégie de sauvegarde** | [Sauvegardes de livres](books/backups.md#automatic-backups) automatiques pour les livres sans stratégie propre : *Aucune sauvegarde*, *Après N messages* ou *Après N minutes*, avec le nombre à côté. |
| **Versions conservées par partie** | Le nombre de versions antérieures du texte d'une partie que l'[historique](books/version-history.md#how-many-versions-are-kept) conserve pour tous vos livres, sauf si un dossier, un livre ou l'administrateur impose une limite plus basse. Vide : aucune limite ici ; **0** : aucun historique conservé. |
| **Parties chargées à la fois dans l'histoire** | Le nombre de parties d'un livre que l'[histoire](books/story-editor.md) et la [visionneuse](books/publishing.md) gardent chargées. L'histoire commence par les dernières parties, la visionneuse là où vous vous êtes arrêté de lire (ou par les premières parties) ; les parties situées avant et après sont chargées au fil du défilement et celles qui sont loin de vous sont de nouveau déchargées. Vide : toutes les parties sont chargées d'un coup. |
| **Minutes d'attente d'une exécution en pause** | Le temps qu'une exécution que vous avez mise en pause dans le [panneau des exécutions](books/story-editor.md#the-panel-of-the-runs) ([ce qui suit une partie générée](books/story-editor.md#what-follows-a-generated-part), l'option **Écrire automatiquement** du planificateur) attend avant son étape suivante si vous n'appuyez pas sur **Reprendre**. 15 par défaut ; **0** attend jusqu'à ce que vous la repreniez. |
| **Objectif quotidien : mots écrits**, **Objectif quotidien : minutes d'édition** | L'objectif d'une journée pour le calendrier des [statistiques d'écriture](books/statistics.md#the-daily-goal) : les mots que vous écrivez vous-même et les minutes que vous passez à éditer, sur l'ensemble de vos livres. Vide : pas d'objectif. |
| **Enregistrer les statistiques d'écriture**, **Keep statistics for (months)** | Indique si vos [statistiques d'écriture](books/statistics.md#privacy-clearing-not-recording-keeping-less) sont comptabilisées, et combien de mois elles sont conservées (vide ou 0 : tout). Un administrateur peut désactiver l'enregistrement pour tout le monde et fixer une durée plus courte. |

*Modèle par défaut* et *Protocole par défaut* ne sont utilisés qu'à la création d'un livre ; les modifier ne change pas les livres existants. L'extension [Lore Generator](extensions/lore-generator.md) n'a pas de livre et génère avec eux. La stratégie de sauvegarde s'applique à tous les livres sans *Réglage propre au manuscrit*, à partir de leur prochaine partie générée.
<a id="templates"></a>

### Modèles

Les valeurs par défaut des [prompts des livres](books/prompts.md) :

| Champ | |
|---|---|
| **Langue des prompts** | La langue des prompts intégrés : anglais (par défaut), japonais, français, espagnol, allemand, italien, coréen, ou chinois lorsque la [localisation chinoise](extensions/chinese-localization.md) est chargée. Voir [Langue des prompts](#prompt-language) ci-dessous. |
| **Modèle principal** | Le cadre du prompt, voir [Modèle principal](books/prompts.md#master-template). |
| **Point de vue (POV)**, **Temps** | La voix narrative et le temps du récit. |
| **Style** | Consignes de style et de ton. |
| **Prompt utilisateur par défaut** | La demande pour chaque partie, voir [Prompt utilisateur](books/prompts.md#user-prompt). |
| **Prompt de résumé par défaut** | La demande pour un [résumé](books/summaries.md#the-summary-prompt). |
| **Prompt de méta-résumé par défaut** | La demande pour un [méta-résumé](books/summaries.md#the-meta-summary-prompt), qui fusionne des résumés. |
| **Prompt système de réécriture**, **Prompt de réécriture** | Le message système et le dernier message d'une [réécriture](books/story-editor.md#redrafting-a-part) d'une partie, voir [Prompt de réécriture](books/prompts.md#redraft-prompt). |
| **Prompt système d'annotation**, **Prompt d'annotation** | Le message système et le dernier message de la demande faite à un modèle d'[annoter](books/annotations.md#letting-a-model-annotate) une partie, voir [Prompt d'annotation](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Ce que le modèle recherche lorsqu'il annote, pour les livres et les dossiers qui ne définissent rien, voir [Prompt d'annotation](books/prompts.md#annotate-prompt). |
| **Prompt de rédaction des instructions** | La demande faite à un modèle de [rédiger les instructions](books/story-editor.md#drafting-the-instructions) du prochain tour à votre place, voir [Prompt de rédaction des instructions](books/prompts.md#impersonate-prompt). |
| **Prompt de compactage des agents** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Ce que l'on demande à vos agents lorsque vous les [`/compact`](agents.md#running-a-command-yourself), si leur propre prompt de compactage est vide ; vide ici, c'est celui défini par votre administrateur, sinon celui qui est intégré. |
| **Instructions des agents (agents.md)** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Vos instructions pour les agents qui n'en ont pas en propre, ajoutées à leur prompt à chaque exécution. Vide, c'est aucune. |
| **Message à une URL quand un agent a besoin de vous**, **Format du message**, **Aussi quand l'application est ouverte**, **Envoyer un message de test** | Uniquement pour les utilisateurs disposant de la permission [*Notifications*](administration/permissions.md) (et pas seulement ceux qui utilisent les [agents](agents.md)), dans l'onglet *Tout public*, et seulement si votre administrateur l'autorise. Où envoyer un court message lorsqu'un agent pose une question, vous attend, termine ou échoue et que l'application est fermée : voir [Quand vous n'êtes pas là](agents.md#when-you-are-not-there). |
| **Prompt système des agents** | Uniquement pour les utilisateurs autorisés à utiliser les [agents](agents.md). Ce que l'on dit à vos agents d'être lorsque leur propre prompt système est vide ; vide ici, c'est celui défini par votre administrateur, sinon celui qui est intégré. Du texte brut, pas un modèle. |

![L'onglet Modèles](../images/settings-templates.png)

Plus bas, pour un utilisateur autorisé à utiliser les agents, se trouvent les prompts des agents :

![Les prompts des agents dans l'onglet Modèles](../images/settings-templates-agents.png)

Chaque champ affiche en gris la valeur par défaut intégrée tant qu'il est vide, et dispose de la bulle d'aide avec
**Insérer le modèle par défaut** et les [variables et macros](templates/index.md) disponibles.

<a id="prompt-language"></a>

#### Langue des prompts

**Langue des prompts** choisit la langue des prompts intégrés : ce que représente un champ vide (le texte gris change
dès que vous choisissez une autre langue), et donc ce qui est envoyé au modèle pour la génération, les résumés, la réécriture, les annotations
et la rédaction des instructions. Les prompts des plugins qui ont les leurs (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) et ceux des agents la suivent aussi.
Elle est indépendante de la langue de l'interface : vous pouvez utiliser l'application en anglais et envoyer des prompts en japonais.
Un modèle suit au mieux les instructions dans la langue de l'histoire, choisissez donc celle dans laquelle vos livres sont écrits. Seuls les
prompts intégrés changent : un prompt que vous avez écrit vous-même, ici ou dans un livre ou un dossier, reste tel quel. Un [agent](agents.md)
lit ses prompts et ses avis dans sa propre langue (*Langue* dans les paramètres de l'agent), et non dans celle-ci.

Ces valeurs par défaut s'appliquent à **tous les livres dont le champ est vide**, immédiatement, et pas seulement aux nouveaux livres. Un livre
qui définit sa propre valeur dans son onglet *Prompts* la conserve. Ainsi :

- définissez ici ce que tous vos livres partagent ;
- définissez dans l'onglet *Prompts* ce qui est propre à un livre ;
- videz le champ d'un livre pour le ramener à la valeur par défaut des *Paramètres*.

### Styles

Les styles de texte de vos livres : l'apparence du texte des parties dans l'histoire et dans le lecteur. L'onglet liste les styles **Normal**
et **Livre**, que l'application fournit et qui ne peuvent pas être modifiés (ils sont marqués *intégré*), ainsi que les vôtres.
Sélectionnez un style pour le modifier à droite ; les boutons sous la liste :

- **Dupliquer** : crée un style à vous à partir du style sélectionné (y compris à partir d'un style intégré : c'est ainsi que l'on commence), nommé
  *... (copie)*, que vous pouvez ensuite renommer et modifier ;
- **Supprimer** : supprime un style à vous ; un style intégré ne peut pas être supprimé ;
- **Définir par défaut** : fait de ce style celui qu'utilisent les livres, à moins qu'ils n'en [choisissent un autre](books/story-editor.md#text-styles) dans le
  menu des paramètres de l'histoire. Le style par défaut est marqué *par défaut* dans la liste.
- **Exporter** et **Importer** : enregistrent le style sélectionné dans un fichier `.style.json`, et ajoutent à vos styles ceux d'un tel fichier (ils ne sont pas conservés
  tant que vous n'enregistrez pas les paramètres). Voir [Partager un style](books/styling-guide.md#share-a-style-export-and-import).

Le [guide de stylisation](books/styling-guide.md) passe en revue chaque option et propose un exemple de style à télécharger.

![L'onglet Styles, avec le style d'horreur du guide de stylisation sélectionné](../images/settings-styles.png)

Pour un style à vous, le formulaire à droite comporte un **Nom**, la case **Pour les exports (non proposé pour les livres)** et deux onglets. Un style est
soit pour les livres, soit pour les exports : un style pour les exports est proposé dans la [boîte de dialogue d'export](books/export.md#print-styles) (l'application en fournit
quatre, les apparences des exports HTML, EPUB, PDF et Word) et ne peut pas être le style par défaut des livres, et un style pour les livres n'est pas proposé
dans la boîte de dialogue d'export. La liste les marque *(export)*.

- **Options** : en groupes : *Texte* (police, taille, hauteur de ligne, espacement des lettres et des mots, couleur, alignement, césure, espace
  entre les paragraphes, **retrait de première ligne** des paragraphes et **lettrine** après les titres), *Page* (la largeur de la colonne de texte,
  centrée, et la **couleur d'arrière-plan**, qui remplit toute la zone derrière le texte), *Emphase, liens et code* (les couleurs du texte en italique et en gras et des liens, la
  police du code), *Citations*, *Titres* (police, taille du premier niveau, couleur, alignement, petites capitales) et le symbole et la
  couleur du *Changement de scène* (`---`). Une case accepte n'importe quelle valeur CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`) ; une case vide
  conserve l'apparence de l'application. Les cases de police proposent des familles de polices courantes, et acceptent les vôtres.
- **CSS personnalisé** : votre propre CSS, ajouté après les options et appliqué à l'intérieur du style, de sorte qu'une règle que vous écrivez ne concerne que le
  texte ayant ce style : `.chat-message-markdown p { text-indent: 1.5em !important; }` met les paragraphes en retrait, les déclarations simples
  (`font-size: 1.2rem;`) s'appliquent à tout le texte. En dessous, **CSS généré** affiche la feuille de style produite par les options (en lecture seule).
  Les accolades `{ }` doivent correspondre, sinon le style n'est pas enregistré.

![L'onglet CSS personnalisé d'un style](../images/settings-styles-css.png)

Sous le formulaire, l'**Aperçu** affiche un exemple de texte dans le style, et suit chaque modification au fil de la frappe.

Comme les autres onglets, l'onglet Styles est enregistré avec **Enregistrer** des paramètres, et **Abandonner les modifications** annule aussi ses modifications :
dupliquer, modifier, supprimer et définir par défaut ne changent que la copie de travail, et *Unsaved changes* (et
le cadenas) apparaît dès que vous faites l'une de ces actions. Un style sans nom, ou un CSS personnalisé dont les accolades ne correspondent pas, est
refusé à l'enregistrement.
### Exports

Avec quoi chaque format de fichier est exporté : l'onglet comporte une section pour chaque format qui a quelque chose à régler (**Texte brut**, **Markdown**, **HTML**,
**Mot**, **PDF**, **EPUB**, **Markdown avec en-tête (front matter)**, **Coffre Obsidian** ; cliquez sur son nom pour l'ouvrir).

- **Style d'impression** (HTML, Word, PDF et EPUB, les formats avec des polices et des couleurs) - le style que la [boîte de dialogue d'export](books/export.md) présélectionne
  pour le format. Au départ, c'est l'apparence que l'application fournit pour le format (**Page HTML**, **Livre PDF**...) ; la liste contient les
  [styles pour les exports](#styles), ceux qui sont intégrés et les vôtres. Choisissez-en un autre pour exporter ce format avec lui à chaque fois, jusqu'à ce que vous changiez le
  choix dans la boîte de dialogue pour un seul export.
- **En-tête (front matter)** (Markdown avec en-tête (front matter) et le coffre Obsidian) - le bloc YAML qui ouvre le fichier, avec `{{title}}`, `{{author}}`,
  `{{language}}` et `{{exportDate}}`. Vide, c'est le bloc par défaut.
- **Page de titre** (tous les formats sauf ceux destinés à d'autres outils ; le coffre Obsidian l'a dans la note du livre) - le modèle de la page de titre, un modèle Handlebars qui écrit du Markdown, avec `{{title}}` et
  `{{author}}` (l'icône d'information dans le champ les énumère). Vide, c'est le modèle par défaut : le titre en en-tête et l'auteur en italique en dessous.
  **Fill default** dans la fenêtre d'information vous fait partir du modèle par défaut.
- **Déclaration d'auteur** (tous les formats sauf le chat SillyTavern) - le texte que la case à cocher *Inclure une déclaration d'auteur* de l'export
  ajoute à la fin : `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` et `{{models}}` (les modèles séparés par des virgules, vide quand il n'y en a pas). Vide, c'est le texte par défaut.

Ce sont vos versions : un livre ou un dossier peut avoir la sienne, voir [Modèle de page de titre](books/export.md#title-page-template). L'onglet est enregistré avec le bouton **Enregistrer** des réglages et **Abandonner les modifications** annule ses changements, comme les autres. Un modèle qui n'est pas valide
est refusé à l'enregistrement. Un style que vous créez dans l'onglet Styles peut être choisi ici après l'enregistrement.

![L'onglet Exports, avec la section HTML ouverte](../images/settings-exports.png)

<a id="tags"></a>

### Étiquettes

Un tableau de toutes vos étiquettes (celles que vous donnez aux livres, aux lorebooks et aux entrées de lorebook) avec le nombre d'objets auxquels chaque
étiquette est liée. Cliquez sur l'en-tête d'une colonne pour trier selon elle. Contrairement aux autres onglets, il agit immédiatement : il ne fait pas partie des
modifications non enregistrées et il n'y a rien à enregistrer.

![L'onglet Étiquettes](../images/settings-tags.png)

| Bouton | |
|---|---|
| **Renommer** (crayon) | Demande le nouveau nom de l'étiquette ; chaque objet garde l'étiquette sous son nouveau nom. |
| **Supprimer** (corbeille) | Demande une confirmation, puis supprime l'étiquette et la retire de tous les objets qui l'ont. |

Si le nouveau nom est celui d'une autre étiquette (les noms sont comparés sans tenir compte de la casse), le renommage rendrait les deux étiquettes
identiques ; on vous demande donc si vous voulez les **fusionner**. La fusion déplace tout ce qui porte l'étiquette renommée vers l'étiquette
existante et supprime celle qui a été renommée ; un objet qui a les deux se retrouve avec l'étiquette existante une seule fois. Annulez et rien
ne change : l'étiquette garde son ancien nom.

![Demande de fusion de deux étiquettes](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Raccourcis clavier

Les touches des [raccourcis de l'éditeur d'histoire](books/story-editor.md#keyboard-shortcuts) (elles fonctionnent dans l'éditeur
d'histoire sur un ordinateur ; la [disposition pour téléphone](phone.md) n'en a pas).
Le tableau énumère chaque action avec sa touche, d'abord les actions de l'éditeur d'histoire, puis celles des menus et celles qu'apportent les [extensions](extensions/index.md), et enfin les touches des boutons de la fenêtre [Organiser](books/folders.md#organise) de la liste des livres. Chaque élément du menu des réglages de l'histoire, du menu d'une partie et du menu du clic droit de son texte est une action ici (la plupart n'ont pas de touche tant que vous ne leur en donnez pas une), et les menus affichent la touche à côté de l'élément.

| Bouton | |
|---|---|
| **Enregistrer** | Appuyez sur la nouvelle combinaison de touches (les modificateurs d'abord ou en même temps, par ex. `Ctrl+Shift+K`) ; un clic ailleurs annule. |
| **Rétablir la valeur par défaut** | Redonne à l'action sa touche par défaut. |
| **Effacer** | L'action n'a pas de touche. |

Une note rouge signale une touche partagée par deux actions, une touche que le navigateur garde pour lui (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` et les autres,
la page ne les reçoit jamais) et `Alt` avec une lettre (qui tape un caractère sur certains claviers, par ex. macOS). Une touche sans
`Ctrl`, `Alt` ni `Meta` ne fonctionne que lorsqu'aucun champ de texte n'a le focus. Les touches sont enregistrées avec **Enregistrer** comme les autres
réglages et s'appliquent immédiatement dans les histoires ouvertes.

![Réglages, Raccourcis clavier](../images/settings-shortcuts.png)

### Notifications

Une notification du bureau envoyée par le navigateur lorsqu'un modèle a terminé, pour que vous puissiez quitter l'onglet pendant qu'il travaille. L'onglet comporte une case à cocher
**Utiliser les notifications du bureau**, les boutons en dessous et une liste de ce qui notifie :

- **Génération de l'histoire**, **Annoter avec l'IA**, **Annoter avec l'IA (automatic)**, **Réécrire**, **Réécrire (automatic)**, **Rédiger des instructions**,
  **Résumé**, **Refaire tous les résumés** et **Assistant d'aide**, ainsi que ce qu'ajoutent les [extensions](extensions/index.md), nommé d'après l'extension
  (*Critique : générer une critique*, *Générateur de lore : générer du lore*, *Générateur d'images : générer l'image*, *Plan des arcs : générer des chapitres*...).
  Les entrées du *Générateur de manga* marquées *(automatic)* correspondent à son mode continu.
- Les entrées marquées *(automatic)* sont les exécutions que le livre lance de lui-même, l'[annotation automatique](books/story-editor.md) après une génération
  et la réécriture qui la suit. Elles se choisissent à part de la boîte de dialogue que vous ouvrez vous-même : avec **Annoter avec l'IA** cochée et
  **Annoter avec l'IA (automatic)** non cochée, l'annotation automatique est silencieuse ; avec seulement l'entrée automatique cochée, seule l'annotation
  automatique notifie.
- Une exécution qui se termine par une erreur notifie aussi (*… failed*) ; celle que vous arrêtez vous-même, non.

La case à cocher active les notifications pour votre compte et rend deux boutons disponibles. **Enregistrer ce navigateur** demande au navigateur
l'autorisation (à partir de ce clic) ; la ligne sous les boutons indique ce que dit ce navigateur : autorisées, bloquées (autorisez-les dans les réglages du site
du navigateur), ou pas encore demandées. L'autorisation appartient au navigateur, pas à votre compte : chaque navigateur ou appareil sur lequel vous voulez
des notifications doit être enregistré une fois, la case à cocher et la liste sont les mêmes partout. **Envoyer une notification de test** en affiche une
immédiatement, même quand la page est au premier plan.

Le champ **Filtrer** restreint la liste par nom, **Cocher ceux affichés** et **Décocher ceux affichés** agissent sur les entrées qu'il montre et laissent les autres
telles quelles. Une notification n'est affichée que lorsque vous ne regardez pas la page (un autre onglet, ou la fenêtre n'est pas au premier plan) ; un clic dessus
ramène la page.

Les notifications exigent une adresse `https://` ou `localhost` : sur une simple adresse `http://` d'un serveur de votre réseau, le navigateur ne
les propose pas, et l'onglet le signale. Un onglet que le navigateur a mis en veille (souvent sur un téléphone) ne peut pas non plus les afficher. L'onglet est enregistré avec le bouton
**Enregistrer** des réglages, comme les autres.

<a id="phrase-watch-list"></a>

### Liste de surveillance des expressions

Votre [liste de surveillance des expressions](books/annotations.md#watching-for-phrases), que chaque livre utilise (les dossiers et les livres ajoutent la leur), et les
**modèles d'annotation** que ses entrées et celles des dossiers et des livres sélectionnent : ce que dit la note d'une expression trouvée,
son type et si elle est transmise au modèle. Enregistrée avec le bouton **Enregistrer** des réglages, comme les autres onglets.

![La liste de surveillance des expressions dans les réglages](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Clés d'API

Des clés pour les programmes et les scripts qui utilisent Marginalia via son API HTTP (`/api/v1`) : un programme envoie la clé dans l'en-tête
`Authorization: Bearer <key>` et fait ce que vous pourriez faire, dans vos livres. Réservé aux administrateurs et aux utilisateurs ayant la permission
[*Accès à l'API*](administration/permissions.md), ou à tout le monde lorsque l'administrateur a ouvert l'API à tous les utilisateurs ; sans cela, l'onglet
l'indique. L'administrateur peut aussi désactiver les clés d'API (**Admin → Accès à l'API**) ; l'onglet l'indique alors.

![L'onglet Clés d'API](../images/settings-api-keys.png)

![Une nouvelle clé, affichée une seule fois](../images/api-key-created.png)

**Nouvelle clé d'API** demande un **Nom** (ce qui utilise la clé, pour savoir laquelle révoquer), l'**Accès** et la date d'**Expire**
(après un certain nombre de jours, ou jamais si le champ est vide). L'accès est une combinaison quelconque de :

| Accès | |
|---|---|
| **Lire** | Vos livres et vos dossiers, ainsi que les commandes qui ne font que lire. |
| **Write** | Toutes les commandes, y compris celles qui modifient ou suppriment ; inclut *Lire*. |
| **Mettre à jour l'installation** | Uniquement pour les administrateurs : la [mise à jour](administration/updates.md) de l'installation (son état, son journal, son lancement). |
| **Gérer les extensions** | Uniquement pour les administrateurs : installer, mettre à jour, arrêter et supprimer des [extensions](administration/extensions.md). |

Toute clé peut lire la version de Marginalia. Ne donnez à une clé que ce dont son programme a besoin : un script qui installe des plugins n'a besoin que de
*Gérer les extensions*, et une telle clé ne peut pas toucher à vos livres. La mise à jour et les extensions cessent de fonctionner pour une clé lorsque son propriétaire cesse d'être administrateur ; ses autres
accès restent.

La clé n'est affichée qu'une fois, juste après sa création : copiez-la à ce moment-là, car Marginalia n'en conserve qu'une empreinte et ne peut plus la montrer. La
liste présente vos clés avec le début de chacune, sa date de création, sa date d'expiration et sa dernière utilisation ; le bouton corbeille
**révoque** une clé, et les programmes qui l'utilisent perdent aussitôt l'accès. Le bouton crayon **modifie** une clé : son nom, son accès et
le nombre de jours avant son expiration (vide : jamais ; les jours restants sont préremplis, et une clé expirée garde son expiration à moins que vous n'indiquiez
de nouveaux jours). La clé elle-même ne change pas, si bien que les programmes qui l'utilisent continuent avec le nouvel accès. Une clé cesse aussi de fonctionner lorsqu'elle
expire et lorsqu'un administrateur retire la permission. Les clés sont enregistrées lorsque vous les créez, les modifiez ou les révoquez, et non par le bouton
**Enregistrer** des paramètres.

<a id="devices"></a>

#### Appareils

Lorsque l'administrateur propose la **connexion d'appareil** (**Admin → Accès à l'API**), un programme ou un appareil peut se connecter sans clé :

1. Il affiche un code comme `WDJB-MJHT` et un lien vers ce Marginalia.
2. Ouvrez le lien (connectez-vous d'abord si on vous le demande), ou appuyez sur **Connecter un appareil** dans cet onglet et saisissez le code.
3. Vérifiez le nom de l'appareil, puis appuyez sur **Approuver** (ou **Refuser**).

**Associer un appareil** affiche plutôt un code QR : un appareil muni d'une caméra le scanne et est approuvé automatiquement, sans code à saisir. Gardez la
fenêtre ouverte jusqu'à ce qu'elle indique que l'appareil est connecté. Si l'adresse qui s'y trouve est `localhost`, remplacez-la par celle que l'appareil peut atteindre
(l'adresse de cet ordinateur sur votre réseau, ou l'adresse publique du serveur). Le code ne fonctionne qu'une fois, et seulement tant que la fenêtre est ouverte.

![Associer un appareil : l'adresse que l'appareil atteint et le code QR à scanner](../images/api-pair-device.png)

Un appareil lit et écrit, mais ne met jamais à jour l'installation et ne gère jamais les extensions. Il figure dans la liste avec vos clés et se révoque de la
même manière ; il reste connecté (il renouvelle ses jetons tout seul) jusqu'à ce que vous le révoquiez, que l'administrateur désactive la connexion d'appareil, ou qu'il
ne soit plus utilisé pendant la durée fixée par l'administrateur.

**La page de l'API** : ouvrez `/api/v1/` de votre Marginalia dans un navigateur (par exemple `https://marginalia.example.org/api/v1/`) pour voir chaque
appel, ses arguments et ses réponses. Collez une clé dans **Clé d'API** en haut : la page liste alors aussi chaque commande que cette clé peut
exécuter, avec ses arguments, et **Try it out** → **Execute** envoie l'appel avec cette clé et affiche la réponse. Les appels sont
réels : une commande modifie votre livre, une mise à jour redémarre le serveur. La page ne garde la clé que tant que l'onglet est ouvert, jamais sur le disque.

La liste de vos livres indique le [dossier](books/folders.md) dans lequel se trouve chaque livre (son nom et son chemin), et la liste de vos dossiers
montre comment ils sont imbriqués et quels livres chacun contient. Un livre dont la case **Seulement dans l'API étendue** est cochée dans son
[onglet À propos](books/managing-books.md#the-about-tab) est exclu des deux listes, sauf si le programme demande tous les livres (`?all`) ; un
programme peut tout de même travailler dessus grâce à son uuid.

Pour les développeurs, les appels sont décrits dans le [manuel du développeur](../developer/api.md).

<a id="extension-settings"></a>

### Paramètres des extensions

Les paramètres des [extensions](extensions/index.md) installées, une section par extension (par exemple *Paramètres du critique*
et *Paramètres de SideQuery*). Ils sont enregistrés avec le même bouton **Enregistrer**. L'onglet est vide lorsqu'aucune extension dotée de
paramètres n'est installée.

![L'onglet Extension Settings avec les paramètres du Lore Generator](../images/settings-extensions.png)
