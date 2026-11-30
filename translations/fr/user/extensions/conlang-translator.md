---
label: Traducteur de conlang
order: 17
---

# Traducteur de conlang

Permet aux personnages de votre histoire de parler une langue construite. Vous décrivez la langue (ses règles et ses mots) et le modèle
écrit le **discours direct** des personnages qui la parlent dans cette langue, tandis que l'histoire conserve l'anglais qui se trouve derrière.

!!!
Le texte de l'histoire contient le **conlang**. Tout ce qui lit l'histoire à destination d'un modèle (la génération suivante, les résumés,
l'analyse du lorebook, les annotations, les autres extensions) lit l'**anglais** à partir duquel le discours a été traduit, si bien que le modèle n'a jamais
besoin de comprendre votre langue pour poursuivre l'histoire. Un clic sur un discours traduit affiche l'anglais.
!!!

!!!warning Travail en cours
L'extension fonctionne pour une personne qui utilise les écrans décrits ici et, au moyen de [commandes](#commands), pour un agent. Le téléphone n'en propose qu'une partie, voir
[Limites](#limits).
!!!

<a id="the-idea"></a>

## Le principe

1. Une **langue**, ce sont deux choses : des **règles** (un texte, rédigé pour le modèle comme un livre de grammaire) et un **lexique** (les mots, écrits
   pour la plupart par le modèle et jugés par vous). Les langues sont conservées dans vos paramètres, en un seul exemplaire, et autant de livres que voulu les utilisent.
2. Un **livre** (ou un dossier de livres) choisit sa langue. Une partie est traduite **à la main** depuis son menu, **d'elle-même** lorsqu'elle
   est finale, ou bien **toute une plage à la fois**.
3. Une seule requête au modèle par partie classe chaque discours direct (est-il prononcé dans la langue, ou dans la langue commune de
   l'histoire, par ce personnage, compris de celui qui écoute ?) et traduit le discours qui l'est. Un mot qui manque à la langue est inventé
   d'après les règles, **signalé avec la raison**, et ajouté au lexique comme **nouveau**, pour que vous l'acceptiez, le modifiiez, le verrouilliez ou le jetiez.
4. L'anglais est conservé (dans les données du livre, comme *source* du discours) et lu par tous les modèles. Le conlang est l'original :
   ce que vous y changez à la main reste, et une partie que vous modifiez n'est jamais écrasée à votre insu.
<a id="languages"></a>

## Langues

Une langue se modifie dans **Settings → Extension Settings → Conlang Translator**, le panneau qui liste vos langues.

![Les langues dans les réglages](../../images/plugin-conlang-settings.png)

| Bouton | |
|---|---|
| **New language** | Une langue vide. |
| **Design a language** | Un [assistant](#the-designer) dans lequel le modèle propose chaque partie d'une nouvelle langue, que vous modifiez et acceptez. |
| **Edit** | L'[éditeur](#the-editor) de la langue sélectionnée. |
| **Duplicate** | Une copie indépendante avec un nouveau nom, mots compris. Servez-vous-en pour essayer un changement (une copie est aussi le seul moyen d'avoir une langue *pour un seul livre* : un livre qui choisit une langue la partage avec tous les autres livres qui la choisissent). |
| **Compare** | Apporte les changements d'une autre langue dans la langue sélectionnée, après une [relecture](#comparing-and-merging). |
| **Export**, **Import** | Une langue sous forme de document (JSON) : les règles et le lexique, sans les liens avec un livre. L'importation d'une langue dont vous avez déjà le nom propose la relecture des différences ou une nouvelle langue. |
| **Delete** | Après une question. |

En haut se trouvent le **modèle et le protocole du concepteur**. Sous la liste figurent les choix que les livres et les dossiers **héritent** de vous : la langue, si une partie est traduite d'elle-même,
ainsi que le modèle et le protocole de la traduction. Un livre ou un dossier peut définir les siens, voir [Choisir la langue d'un
livre](#choosing-the-language-of-a-book). Utilisez **Save** sur l'écran Settings pour conserver vos changements (les mots qu'une traduction a ajoutés entre-temps
ne sont pas perdus : une langue à laquelle vous n'avez pas touché est relue lorsque l'écran est enregistré).

<a id="the-editor"></a>

### L'éditeur

L'éditeur est une fenêtre à cinq onglets ; il travaille sur une copie jusqu'à **Save**, et peut être redimensionné, déplacé et agrandi.

| Onglet | |
|---|---|
| **Overview** | Le nom, une description à votre usage, l'option **A hyphen is a part of a word** (désactivée : `thal-orun` et `thalorun` sont le même mot ; activée, le trait d'union appartient à la forme), ainsi que le **livre d'exemple** et le **lorebook d'exemple** que lit le concepteur. |
| **Rules** | Les règles en **sections** (sons et orthographe, grammaire, formation des mots...). Chaque section indique **qui la lit** : *le traducteur* (envoyée à chaque requête), *seulement le concepteur* (l'histoire de la langue, des notes pour créer des mots) ou *personne* (vos propres notes). Le plugin n'analyse pas les règles : c'est du texte destiné au modèle. |
| **Categories** | Des groupes de mots (*People & Social*, *Nature*, *Particles*...). Le lexique est affiché et envoyé au modèle sous ces titres. Une catégorie **toujours envoyée** (particules, pronoms, nombres) figure dans chaque requête, même quand le lexique est trop gros pour être envoyé en entier. |
| **Registers** | Les styles de parole (*formel*, *doux*, *vulgaire*, *archaïque*...) avec une note. Un concept peut avoir une forme pour chaque registre ; le modèle choisit selon qui parle et à qui. |
| **Lexicon** | Les mots, voir ci-dessous. |

![Les règles d'une langue](../../images/plugin-conlang-rules.png)

<a id="the-lexicon"></a>

### Le lexique

![Le lexique d'une langue](../../images/plugin-conlang-lexicon.png)

La grille offre une **recherche** (par mot ou par sens), des filtres par **category** et par **status**, et les actions **Add**, **Edit**, **Accept**,
**Lock**, **Retire**, **Delete** et **Accept all new**. Un mot possède :

- la **forme** (la façon dont l'histoire l'écrit), éventuellement la forme dans une **écriture**, une **category** et un **type** (racine, composé, particule,
  nom, nombre, expression) ;
- un ou plusieurs **sens** (un homophone en a plusieurs, chacun avec sa classe grammaticale et une note) et les **autres formes du concept**
  (le mot formel, doux et vulgaire pour la même chose, affichés et envoyés ensemble) ;
- la **justification** : pourquoi le modèle a choisi ce mot (la règle ou les racines). Vous la lisez pour juger le mot, et elle revient dans les requêtes ultérieures
  afin que l'invention suivante suive la même logique ;
- une **origine** : la vôtre, ou celle du modèle (avec la partie pour laquelle il a été inventé, le modèle et l'heure). Un mot du modèle que vous modifiez devient le vôtre ;
- un **status** : **New** (le modèle l'a créé et vous ne l'avez pas encore regardé), **Accepted**, **Locked** (le modèle peut l'employer mais jamais le redéfinir) ou **Retired**
  (conservé, non proposé au modèle : pour un mot qui a été remplacé).

Un mot dont le modèle a besoin mais qui manque au lexique n'est **jamais écarté parce qu'il est nouveau** : il est ajouté aussitôt, de sorte que la partie suivante dit la même chose de la même
façon, et il attend en tant que *New* (un onglet *Words* du livre déjà ouvert l'affiche immédiatement). Une traduction qui emploie des mots absents du lexique et que le modèle n'a **pas** signalés est marquée, car
personne ne peut dire si le mot est une erreur.

<a id="names-for-the-name-generator"></a>

### Des noms pour le Name generator

L'onglet **Names** de l'éditeur met la langue à la disposition du [Name generator](name-generator.md) : les noms qu'il donne sonnent comme la langue. Ajoutez une **catégorie de noms**
(par exemple *Lieux* ou *Personnes*), puis cochez les mots du lexique dont elle est faite. La **recherche** et le **filtre de catégorie** restreignent la liste, **Check all shown** et **Uncheck all shown**
agissent sur les mots affichés, et **Preview names** crée 20 noms à partir des mots cochés à ce moment-là, avant que vous n'enregistriez quoi que ce soit. Le Name generator entraîne une chaîne de Markov sur les mots
cochés ; une catégorie a donc besoin de quelques mots (une douzaine ou plus donne de meilleurs noms).

Seul votre choix est conservé, pas les mots : un mot que vous modifiez est lu tel qu'il est maintenant, et un mot que vous supprimez ou retirez est laissé de côté lorsque les noms sont créés. Une fois les réglages enregistrés, la
catégorie est proposée dans le Name generator (la boîte de dialogue **Tools** du générateur de lore et du plan d'arc, la commande `generate-names`, l'exécution d'un agent) sous la forme *Conlang - langue - catégorie*.
Elle vous est propre : un autre utilisateur de l'installation ne voit que ses catégories.

![L'onglet Names : une catégorie de noms, les mots dont elle est faite et vingt noms qui en sont tirés](../../images/plugin-conlang-names.png)

<a id="the-designer"></a>

### Le concepteur

Le menu **Design with AI** de l'éditeur demande de l'aide au modèle, toujours avec la langue **telle qu'elle est** (ses règles, ses registres, ses catégories, son lexique et le lorebook d'exemple), et
toujours sous forme de **proposition** : rien n'est écrit avant que vous l'ayez relu.

![Le menu du concepteur](../../images/plugin-conlang-designer-menu.png)

| Action | |
|---|---|
| **Generate words...** | Des mots pour une catégorie, en nombre choisi, avec une note (« la cuisine d'un camp de siège »). |
| **Add a section with AI...** | Une nouvelle section des règles pour ce qui leur manque (nombres, couleurs, politesse) et les mots dont elle a besoin. |
| **Rewrite a section...** | Le modèle réécrit une section selon votre demande. Il renvoie la **section entière**, si bien qu'une section très longue est lente et coûteuse : gardez des sections courtes, un sujet par section. |
| **Review the language** | Une liste des contradictions, des lacunes et des mots qui enfreignent le système phonétique, chacun avec une section et une correction. Rien n'est modifié. |
| **Ask the designer...** | Une conversation ; une réponse contenant des mots ou des sections peut être relue sous forme de changements. |

**Design a language**, dans le panneau, est un assistant en sept étapes (le cahier des charges, les sons, l'écriture, la grammaire, la formation des mots, les premiers mots par catégorie et un test avec
des phrases). Chaque étape est une section que le modèle propose et que vous modifiez, affinez avec une note et acceptez ; la langue n'existe que dans la fenêtre jusqu'à **Finish**.

![L'assistant qui conçoit une langue](../../images/plugin-conlang-wizard.png)

<a id="comparing-and-merging"></a>

### Comparer et fusionner

**Compare** (ainsi que l'importation d'une langue que vous avez déjà) ouvre une fenêtre présentant les différences entre deux langues, chacune sur une ligne avec une case à cocher : ce qui a été ajouté,
modifié, supprimé ou déplacé parmi les champs de la langue, les règles, les catégories, les registres, les mots et les catégories de noms. Un changement que les deux côtés ont fait différemment est un **conflit** :
votre valeur est conservée jusqu'à ce que vous choisissiez la leur ou que vous écriviez la vôtre. Ce que vous retenez est écrit dans la langue à l'écran, et enregistré lorsque vous sauvegardez l'écran Settings. La
même fenêtre montre ce que propose le concepteur.

![La relecture des différences entre deux langues](../../images/plugin-conlang-review.png)
<a id="choosing-the-language-of-a-book"></a>

## Choisir la langue d'un livre

L'onglet **Prompts** de la fenêtre du livre, sous *Extension Settings*, contient les champs de l'extension ; la fenêtre du dossier propose les mêmes. Un champ vide signifie *hériter* : du dossier
parent, puis des réglages de votre compte utilisateur.

![Les champs d'un livre](../../images/plugin-conlang-book.png)

| Champ | |
|---|---|
| **Language of the speech** | La langue dans laquelle le livre est traduit. Vide : le livre n'est pas traduit. |
| **Translate a new part by itself** | Une partie est traduite quand elle est définitive : après une génération, après l'annotation et la réécriture automatiques si le livre en a, comme l'une des étapes de [ce qui suit la partie](../books/story-editor.md#what-follows-a-generated-part) (le panneau des exécutions l'affiche, et son bouton **Stop** l'arrête). |
| **Model of the translation**, **Protocol of the translation** | Vide : le modèle et le protocole du livre, sinon vos valeurs par défaut. |
| **Readers of the published book see** | Ce que montre la [visionneuse](#the-viewer). |

<a id="the-conlang-tab-of-the-book"></a>

## L'onglet Conlang du livre

La fenêtre de l'histoire possède un onglet **Conlang** (dans le même dock que les chapitres et le lorebook ; faites-le glisser où vous voulez) consacré à la langue de *ce* livre. Il a lui-même
quatre onglets, et **Refresh** relit la langue après que vous l'avez modifiée dans la fenêtre du livre. Un livre qui a [plus d'une langue](#more-than-one-language-in-a-book) présente à côté de **Refresh**
un champ qui permet de choisir celle que concernent les onglets *Words*, *Speakers* et *Quick translate*.

### Words

Le lexique de la langue du livre, avec la recherche, les filtres et les actions de l'[éditeur](#the-lexicon) : cherchez un mot pendant que vous écrivez, modifiez-le, acceptez les mots que le
modèle a inventés, verrouillez-en un ou mettez-le au rebut. La modification est aussitôt enregistrée dans votre bibliothèque (les mots qu'une traduction a ajoutés entre-temps ne sont pas perdus).

### Speakers

Qui parle la langue **dans ce livre**. Les locuteurs appartiennent au livre, et non à la langue : la même langue est parlée par d'autres personnes dans une autre histoire, si bien qu'une langue
que vous dupliquez, exportez ou comparez n'emporte aucun personnage.

Par défaut, **tout le monde parle la langue sauf les personnages indiqués** (ou, à l'inverse, seuls ceux qui sont indiqués). Ce n'est que la règle par défaut : le
texte l'emporte sur elle (« dit-elle dans la langue commune », « le garde ne comprit pas un mot ») et le modèle décide pour chaque réplique. Pour chaque personnage,
vous pouvez noter le **genre** (une langue qui marque le genre se trompe quand la partie dit seulement « elle ») et la **voix** (« formelle, sèche, grossière »), que
le modèle fait correspondre aux registres de la langue. Les modifications sont aussitôt enregistrées dans le livre.

Chaque personnage peut aussi avoir un niveau de **compréhension** : *understands nothing*, *knows a few words*, *follows most of it* ou *follows everything*. Laissez-le vide (ou sur *follows everything*) et
rien n'est dit aux modèles. Servez-vous-en pour les gens qui entendent la langue sans la parler : *Tomáš : understands nothing*, *Les autres villageois : follows most of it* (le nom n'est que du texte, un groupe convient donc aussi). Les niveaux sont
**fixes pour tout le livre** et sont transmis aux modèles à titre d'information ; ce qu'un personnage en fait est laissé au modèle, et vous pouvez toujours en dire plus dans les instructions (« Tomáš ne comprend pas ce qu'ils disent »).
Ils parviennent aux modèles de deux façons : le **modèle qui écrit l'histoire** reçoit un court message indiquant les niveaux (inséré dans le prompt comme l'Author's Note ; la case à cocher au-dessus de la liste le désactive et le nombre indique à combien de
messages de la fin il se place), et le modèle qui **relit une partie** (*Annotate with AI*) les reçoit dans une section des faits, ce qui lui permet de signaler un personnage qui réagit à des mots qu'il ne peut pas suivre. Si vous préférez
placer le texte vous-même, désactivez l'insertion et utilisez la [macro](../templates/macros.md#commands) {%{`{{command::conlang-understanding}}`}%} dans un modèle de prompt ; elle accepte une liste facultative de personnages à conserver.

![L'onglet Conlang : les locuteurs, et deux personnages qui ne suivent pas la langue](../../images/plugin-conlang-tab.png)

### Languages

Les autres langues du livre, en plus de celle que désigne son champ **Language of the speech** : voir [Plus d'une langue dans un livre](#more-than-one-language-in-a-book).

### Quick translate

Écrivez un texte en anglais (une expression, un nom, une réplique que vous n'avez pas encore écrite), indiquez si vous le souhaitez qui le dit et à qui, puis appuyez sur **Translate** : le modèle le traduit dans la
langue du livre en s'appuyant sur les règles, les registres et le lexique, ainsi que sur les notes des personnages nommés dans le texte. Rien n'est écrit dans l'histoire. Le résultat comprend la
traduction, une note sur les choix effectués et les **mots dont la traduction avait besoin** et qui manquaient au lexique, chacun avec son sens et sa raison d'être ; sélectionnez ceux que vous voulez et **Import the selected words** :
ils entrent dans le lexique comme *new*, de la même façon que les mots d'une partie traduite. Les mots de la traduction qui ne sont ni dans le lexique ni signalés sont listés en guise d'avertissement.

<a id="more-than-one-language-in-a-book"></a>

## Plus d'une langue dans un livre

Une épopée peut avoir une langue pour les elfes, une autre pour les nains et une troisième pour les orques. Un livre désigne **d'abord une langue** (le champ ci-dessus, qu'un dossier ou vos réglages peuvent aussi fournir),
et l'onglet **Languages** de l'onglet **Conlang** ajoute **d'autres langues** de votre bibliothèque, une par une, et permet de les retirer.

- **Chaque langue a ses propres locuteurs.** L'onglet *Speakers* concerne la langue choisie dans le champ du haut. La première langue est parlée par tout le monde sauf les personnages que vous indiquez, comme auparavant ;
  **une langue que vous ajoutez commence en mode « seuls les personnages indiqués la parlent », sans personne d'indiqué**, de sorte que rien n'est demandé pour elle tant que vous n'avez pas indiqué qui la parle. Inscrivez un personnage comme exception de la première
  langue quand une autre langue est la sienne, sans quoi la première langue est demandée aussi pour ses répliques (une réplique que deux langues revendiquent reste à celle qui est demandée en premier). Un personnage peut parler plus d'une langue
  (inscrivez-le dans les deux ; le texte de la partie indique au modèle dans laquelle est dite une réplique).
- **Une requête par langue.** Une requête contient les règles et le lexique d'une seule langue, et uniquement les répliques de ses locuteurs ; une partie qui comporte des répliques en deux langues demande deux requêtes, l'une après
  l'autre. La seconde lit la partie avec l'anglais des répliques de la première et laisse ces répliques traduites. Une partie dont le point de vue et les personnages présents sont tous étrangers aux locuteurs d'une
  langue n'est pas demandée pour cette langue (une partie qui ne nomme aucun personnage est demandée pour chaque langue qui a des locuteurs).
- **Un passage connaît sa langue.** La fenêtre contextuelle, l'exportation et la visionneuse fonctionnent comme auparavant ; relancer **Translate dialogs (constructed language)** pour une langue laisse intactes les répliques des autres, et **Put the English back**
  peut porter sur une seule langue ou sur toutes.
- **Les menus demandent quelle langue** quand le livre en a plus d'une : le menu d'une partie (*Translate dialogs (constructed language)* : l'une des langues ou *All languages*) et le clic droit sur une phrase sélectionnée (une seule langue).
  **Translate parts (constructed language)** possède un champ *Language* (toutes les langues par défaut) ; *the parts that are not translated* signifie « non traduites dans cette langue ».
- **L'exécution automatique** traduit une nouvelle partie dans chaque langue dont des locuteurs peuvent s'y trouver.
<a id="translating"></a>

## Traduire

- **À la main :** le menu d'une partie comporte le sous-menu **Translate** (le clic droit sur le texte aussi), et on y trouve **Translate dialogs (constructed language)** (ces entrées et **Translate parts** n'apparaissent que dans un livre qui possède une langue de ce plugin). Une partie déjà traduite est retraduite **à partir de son anglais** : c'est donc aussi de cette façon que l'on retraduit une
  partie après une modification des règles ou du lexique. Un livre qui a plusieurs langues demande d'abord [laquelle](#more-than-one-language-in-a-book).
- **Automatiquement :** avec **Translate a new part by itself**, une partie générée est traduite dès qu'elle est définitive. Un *regenerate* d'une partie lui donne un nouvel anglais et supprime l'ancienne traduction.
- **Les répliques que le modèle a oubliées :** une traduction laisse parfois une réplique en anglais. **Translate → Translate missing dialogs (constructed language)**, dans le menu d'une partie, traduit uniquement les répliques encore en anglais et laisse les répliques traduites telles quelles ; avec du texte sélectionné, le clic droit **Translate → Translate missing dialogs in selection (constructed language)** fait de même pour les répliques que touche la sélection. Le modèle reçoit la partie telle qu'elle est, avec les répliques traduites, et on ne lui demande que les répliques encore en anglais ; l'opération coûte donc moins cher qu'une traduction de la partie entière. Seules les répliques sont écrites : ce n'est donc pas un moyen de traduire une phrase que le modèle ne considère pas comme une réplique. Utilisez pour cela *Translate selected text*.
- **Une phrase que vous avez écrite :** sélectionnez-la dans le texte d'une partie, faites un clic droit et choisissez **Translate → Translate selected text (constructed language)**. Le modèle traduit le texte sélectionné
  (les espaces et les guillemets qui l'entourent sont laissés de côté) en tenant compte de la langue, des notes sur les personnages et du récit environnant ; le texte est remplacé par la traduction et
  l'anglais est conservé comme source de la réplique, si bien qu'un clic dessus affiche l'anglais, comme pour toute réplique traduite. Les mots que le modèle a dû inventer sont ajoutés au lexique avec la mention
  *new*, comme pour une partie traduite. Une sélection qui contient une réplique déjà traduite est refusée (remettez d'abord l'anglais), de même qu'une sélection faite dans une partie qui a changé entre-temps.
- **Une plage de parties :** **Translate parts (constructed language)**, dans le menu des outils du récit, ouvre une fenêtre qui reste ouverte à côté du récit.

  ![Traduire des parties](../../images/plugin-conlang-range.png)

  Choisissez **From part** et **To part** (les parties qui ont du texte, comptées à partir de 1 comme dans l'export) et l'opération à effectuer : *Translate the parts that are not translated*, *Translate the translated
  parts again* (après une modification des règles ou du lexique) ou *Put the English back*, après une demande de confirmation. La fenêtre indique combien de parties contient la plage et sur combien d'entre elles porte le choix
  effectué, affiche *Part n of m*, ainsi qu'un bouton **Stop** qui prend effet une fois terminée la partie en cours (une requête déjà envoyée au modèle ne peut pas être annulée). Une partie qui échoue est
  comptabilisée et le traitement continue ; l'absence de langue ou de modèle y met fin. Le récit est réaffiché à la fin du traitement. Si vous modifiez une partie pendant le traitement, seule cette partie échoue, pas l'ensemble.

Une traduction est enregistrée comme toute modification du texte : l'historique de la partie reçoit une version, la partie **n'est pas marquée comme modifiée**, et l'anglais est conservé. **Une réplique que vous avez modifiée à la main
est laissée telle quelle** lorsque la partie est retraduite ou remise en anglais, car elle contient vos mots.

!!!
Une traduction prend autant de temps qu'il en faut au modèle pour la partie : plusieurs minutes avec un modèle local qui réfléchit. L'extension demande au modèle de réfléchir (le rendu du genre, du nombre et
du registre est ainsi bien meilleur), accordez donc au modèle une limite de sortie généreuse.
!!!

<a id="what-the-reader-sees"></a>

## Ce que voit le lecteur

<a id="in-the-story"></a>

### Dans le récit

Une réplique traduite porte un **soulignement en pointillés**. Un clic dessus affiche l'anglais dans une bulle : qui a parlé, et *(not understood by the listener)* lorsque l'interlocuteur ne comprend pas la
langue ; une note en rouge signale que vous avez modifié le texte en langue construite après la traduction, et que l'anglais ne correspond donc peut-être plus à ce qu'il dit désormais.

**Edit the source** (un bouton de la bulle, présent uniquement dans vos propres vues ; les lecteurs d'un livre publié ne l'ont pas) ouvre une petite fenêtre contenant la traduction telle qu'elle figure dans le récit et l'anglais
que lisent les modèles. Utilisez-le lorsqu'un locuteur natif a corrigé la traduction à la main et que l'anglais dit désormais autre chose, ou lorsque le modèle s'est trompé sur l'anglais. L'enregistrement donne à la réplique son nouvel
anglais, considère la traduction actuelle comme celle à laquelle correspond cet anglais (la note en rouge disparaît), et les modèles lisent dès lors le nouvel anglais à sa place. Le texte de la partie n'est pas
modifié, et un nouveau *Translate dialogs (constructed language)* remplace les deux. `conlang-edit-source` fait la même chose en ligne de commande.

![La fenêtre qui modifie la source d'une réplique](../../images/plugin-conlang-source.png)

**Search and replace in the sources** (le bouton avec les flèches, en haut de l'onglet Conlang) ouvre la fenêtre de recherche et remplacement de l'application sur les sources anglaises des répliques traduites de la
branche active (texte simple ou expression régulière, en respectant ou non la casse ; le tableau liste les répliques qui contiennent une correspondance, par numéro de partie et de réplique). Servez-vous-en pour un nom orthographié de deux façons dans l'anglais.
Seules les sources changent ; pour modifier les mots de la traduction elle-même, utilisez la recherche et le remplacement du livre. Une réplique dont la source a été modifiée après la recherche est laissée telle quelle et comptabilisée.

![Recherche et remplacement dans les sources anglaises des répliques](../../images/plugin-conlang-search-replace.png)

![L'anglais derrière une réplique traduite](../../images/plugin-conlang-story.png)

<a id="the-viewer"></a>

### La visionneuse

La visionneuse d'un [livre publié](../books/publishing.md) présente les répliques traduites de la manière que demande le livre, au moyen du champ **Readers of the published book see** (un choix propre au livre ou à ses dossiers ; vos réglages par défaut personnels ne
décident jamais de ce que voit un lecteur) :

| | |
|---|---|
| **The conlang, the English on a click** | Le réglage par défaut. Un clic (un appui sur un téléphone) ouvre la bulle contenant l'anglais. |
| **The conlang only** | L'anglais n'est jamais envoyé au navigateur du lecteur. |
| **The English only** | Le livre comme s'il n'avait jamais été traduit. |

Dans le mode avec clic, la page ne contient que la langue construite ; l'anglais d'une réplique est demandé au serveur lorsque le lecteur clique dessus.

![L'anglais derrière une réplique traduite, dans la visionneuse](../../images/plugin-conlang-viewer.png)

<a id="exporting"></a>

## Exporter

Lorsque le livre contient des répliques traduites, la boîte de dialogue d'[export](../books/export.md) comporte le champ **Translated speech** :

![La boîte de dialogue d'export](../../images/plugin-conlang-export.png)

| | |
|---|---|
| **The conlang, as it is** | Le réglage par défaut : le texte tel qu'il est enregistré. |
| **The English only** | La réplique est remplacée par son anglais. |
| **The conlang, the English in footnotes** | Chaque réplique traduite reçoit une note de bas de page avec l'anglais (et le nom du locuteur). |
| **The English, the conlang in footnotes** | L'inverse. |

Les notes de bas de page sont les [notes de bas de page de l'export](../books/export.md#footnotes) : des notes liées en HTML et en EPUB, des notes de fin après chaque partie en texte simple, de véritables notes en bas de page en Word et en PDF. Une réplique que vous avez modifiée après
sa traduction reste telle quelle et n'a pas de note. Un export ne modifie jamais le texte enregistré du livre.
<a id="commands"></a>

## Commandes

Tout ce que font les écrans existe aussi sous forme de commande, pour la [ligne de commande](../commands/index.md) et pour les [agents](../agents.md) : un agent peut créer une langue, la développer, traduire un livre et vérifier le résultat sans personne devant les boîtes de dialogue. Une langue est désignée par son **nom** (la casse n'a pas d'importance) ou son identifiant ; une section de règles par son titre ou son numéro dans `conlang-list-rules` ; une catégorie par son nom ou son numéro ; un mot par sa forme (l'identifiant de `conlang-list-words` ne sert qu'à distinguer les homophones) ; un passage comme dans les autres commandes de l'application, par son identifiant court (handle) ou sa position sur la branche active (le premier passage est le 1). La ligne de commande prend tous les arguments d'une commande ; un agent peut omettre les arguments facultatifs.

| Commande | |
|---|---|
| `conlang-list`, `conlang-get`, `conlang-create`, `conlang-duplicate`, `conlang-update`, `conlang-delete`, `conlang-export`, `conlang-import`, `conlang-set-references` | La bibliothèque. `conlang-delete` demande confirmation et n'est pas accessible à un agent. |
| `conlang-list-name-categories`, `conlang-add-name-category`, `conlang-update-name-category`, `conlang-delete-name-category`, `conlang-preview-names` | Les catégories de noms pour le [Name generator](name-generator.md) (l'onglet **Names**). L'ajout et la mise à jour prennent les mots du lexique (séparés par `;`) ou une catégorie entière du lexique ; la suppression demande confirmation à l'utilisateur ; l'aperçu nécessite le Name generator. Les commandes `list-name-categories` et `generate-names` du générateur lui-même listent et créent les noms. |
| `conlang-set-book-language` | La langue du livre ouvert (le champ **Language of the speech** de ses *Extension Settings*). |
| `conlang-add-book-language`, `conlang-remove-book-language` | Les autres langues du livre ouvert. Le retrait demande confirmation à l'utilisateur et n'est pas accessible à un agent. |
| `conlang-list-rules`, `conlang-get-rules`, `conlang-add-rules`, `conlang-update-rules`, `conlang-delete-rules`, `conlang-move-rules` | Les sections des règles. |
| `conlang-list-categories`, `conlang-add-category`, `conlang-update-category`, `conlang-move-category`, `conlang-delete-category` | Les catégories des mots. |
| `conlang-list-registers`, `conlang-add-register`, `conlang-update-register`, `conlang-delete-register` | Les registres. |
| `conlang-list-words` | Le lexique, paginé, avec des filtres : catégorie, état (*new*, accepté, verrouillé, retiré) et un texte. |
| `conlang-get-word`, `conlang-add-word`, `conlang-update-word`, `conlang-delete-word` | Un mot. Un mot qu'un agent ajoute ou modifie est attribué au modèle et marqué **new** ; un mot verrouillé ne peut être ni modifié ni supprimé. |
| `conlang-lock-word`, `conlang-unlock-word`, `conlang-retire-word`, `conlang-restore-word`, `conlang-accept-words` | L'état des mots. |
| `conlang-check-lexicon` | Les sens répétés, les mots sans catégorie, les composés dont des éléments ne sont pas dans le lexique et les homophones (pour information). Aucun modèle. |
| `conlang-status` | La langue du livre et les passages qui sont traduits. |
| `conlang-translate-part`, `conlang-translate-range`, `conlang-translate-sentence`, `conlang-translate-text`, `conlang-revert-to-source` | Traduire : un passage (`missingOnly` ne traduit que les répliques encore en anglais, `within` cite un extrait pour s'y limiter), une plage (`mode` *new* ou *again*), une phrase d'un passage, un texte qui est seulement renvoyé, et le retour à l'anglais. Pour une plage, *again* demande confirmation à l'utilisateur ; le retour à l'anglais aussi. Avec le `language` facultatif, ces commandes portent sur une seule langue du livre (par défaut toutes, ou la première pour une phrase ou un texte). |
| `conlang-edit-source` | Définit la source anglaise d'une réplique traduite (`part`, `speech` selon la numérotation de `conlang-list-passages`, `source`) ; la traduction dans son état actuel est considérée comme celle qui lui correspond. Remplace l'ancienne source. |
| `conlang-check-translation`, `conlang-get-source`, `conlang-list-passages` | Lire : les mots d'une réplique traduite que le lexique ne contient pas, le texte d'un passage tel que les modèles le lisent (l'anglais) et les répliques traduites d'un passage avec leur anglais. |
| `conlang-speakers`, `conlang-set-speakers-mode`, `conlang-set-speaker`, `conlang-remove-speaker` | Qui parle la langue dans le livre ouvert (`language` désigne l'une des langues du livre, la première par défaut) ; `conlang-set-speaker` définit aussi le niveau de `understands`. |
| `conlang-set-understanding-prompt` | Si les niveaux de compréhension sont insérés d'eux-mêmes dans le prompt de l'histoire, et à combien de messages de la fin. |
| `conlang-design-words`, `conlang-design-rules`, `conlang-rewrite-rules`, `conlang-design-stage`, `conlang-ask-designer`, `conlang-try-sentences` | Le concepteur. Avec `ask true`, une commande renvoie la proposition sous forme de liste numérotée de changements et la garde en attente ; rien n'est modifié. |
| `conlang-review` | La relecture de la langue par le concepteur : des constats uniquement. |
| `conlang-apply-changes` | Applique les changements en attente, tous ou seulement les numéros indiqués (comme **Apply** dans la révision). |
| `conlang-pending-changes`, `conlang-take-pending-changes`, `conlang-discard-pending-changes` | Ce qu'une exécution d'agent a laissé dans le livre, voir [ci-dessous](#agent-runs). |
| `conlang-understanding` | Qui ne comprend pas quelle langue, sous forme de texte, pour la macro {%{`{{command::conlang-understanding::<characters>}}`}%} (les personnages sont facultatifs). |
| `conlang-lexicon`, `conlang-rules` | Le lexique et les règles qu'envoie une demande de traduction, sous forme de texte, pour les [macros](../templates/macros.md#commands) {%{`{{command::conlang-lexicon::<language>}}`}%} et {%{`{{command::conlang-rules::<language>}}`}%}. |

<a id="agent-runs"></a>

### Exécutions d'agent

Un agent travaille sur une **copie du livre**, et les langues ne font pas partie du livre : un agent ne peut donc pas modifier votre bibliothèque à votre insu. La première fois qu'une exécution **modifie** une langue (un mot, une règle ou les mots qu'une traduction invente), cette langue est copiée dans la copie du livre, avec la version à partir de laquelle elle a été copiée ; à partir de là, l'exécution lit et écrit sa propre copie. Une exécution qui ne fait que lire, ou qui ne fait que traduire avec les mots dont elle dispose, ne copie jamais rien. La copie suit la copie du livre partout : les points de contrôle et leur restauration, la révision de l'exécution et sa suppression.

Lorsque vous **appliquez** le résultat de l'exécution, la langue arrive dans le livre, **pas dans votre bibliothèque**. L'onglet **Conlang** du livre affiche alors *An agent run changed the language ...* avec **Review** et **Drop**. La révision compare trois versions, la langue au moment où l'exécution l'a copiée, la version de l'exécution et votre bibliothèque dans son état actuel : ce que vous avez modifié entre-temps dans la bibliothèque est ainsi conservé, et ce que vous avez modifié tous les deux est un conflit qu'il vous revient de trancher. La même chose depuis les commandes : `conlang-pending-changes` liste les changements numérotés et `conlang-take-pending-changes` les reprend (elle vous demande confirmation). Une langue créée par l'exécution est ajoutée en entier après votre confirmation.

L'exécution lit la bibliothèque jusqu'à ce qu'elle modifie une langue pour la première fois, puis sa propre copie : ce que vous modifiez dans une langue pendant que l'exécution travaille n'est pas vu par elle, mais n'est pas perdu non plus.

<a id="limits"></a>

## Limites

- **La qualité est celle du modèle.** L'extension vérifie ce qu'elle peut gratuitement (que la réplique citée se trouve bien dans le passage, la langue, les mots par rapport au lexique et à ses règles de composition et d'affixation) et signale le reste ; elle ne vérifie pas votre grammaire. Essayez une langue sur quelques passages avant une longue exécution, et utilisez **Review the language** du concepteur lorsqu'une erreur se répète.
- **Une langue est partagée par les livres qui l'utilisent.** Un mot que vous modifiez, ou un mot qu'une traduction ajoute, la modifie pour tous les livres de la série. C'est voulu (un seul monde), et **Duplicate** permet de garder une langue à part.
- **Les changements de langue d'un agent attendent dans le livre.** C'est vous qui les intégrez à la bibliothèque, après l'application de l'exécution ; une langue n'est pas verrouillée pendant qu'une exécution travaille.
- **Les commandes ne remplacent pas un mot dans l'histoire** et une retraduction ne peut pas conserver les traductions dont l'anglais n'a pas changé (chaque passage de la plage est redemandé).
- **Sur un téléphone**, on dispose du panneau, de l'éditeur, de la révision et de l'assistant, mais la grille du lexique défile horizontalement ; toucher une réplique dans la visionneuse fonctionne ; le côté histoire (le menu d'un passage, la fenêtre de plage, le clic dans l'histoire) n'y a pas été essayé.
