---
label: Traducteur de langue réelle
order: 3
---

# Traducteur de langue réelle

Permet aux personnages de votre histoire de parler une **langue réelle** : une histoire qui se déroule au Japon peut être écrite en anglais par vous et le modèle, et le discours direct des personnages devient
du japonais authentique (kana et kanji, ou romaji), l'anglais étant conservé derrière. C'est le [Conlang Translator](conlang-translator.md) pour une langue qui existe : la même idée et les mêmes
écrans, sans lexique.

!!!
Le texte de l'histoire contient la **traduction**. Tout ce qui lit l'histoire pour un modèle (la génération suivante, les résumés, l'analyse du lorebook, les annotations, les autres extensions)
lit l'**anglais** à partir duquel le discours a été traduit, de sorte que vous écrivez et dirigez l'histoire en anglais. Un clic sur un discours traduit affiche l'anglais.
!!!

!!!warning Travail en cours
La traduction de parties, de plages et de phrases, les réglages, l'onglet du livre, la visionneuse, l'exportation et les [commandes](#commands) sont là. Une seconde passe qui peaufine la traduction,
plusieurs langues réelles dans un même livre et une langue par personnage n'y sont pas, voir [Limites](#limits).
!!!

<a id="the-idea"></a>

## L'idée

1. Une **langue** est un court ensemble de règles pour le traducteur : l'**écriture** (kana et kanji, kana seuls, romaji), si les **suffixes honorifiques** des noms sont écrits, comment le
   **niveau de langue** est choisi d'après la relation entre le locuteur et son interlocuteur, comment les **noms** sont écrits, et tout ce que vous voulez voir respecté. Le modèle connaît la langue lui-même, il
   n'y a donc pas de lexique. Les langues sont conservées dans vos réglages, une seule fois, et un nombre quelconque de livres les utilisent.
2. Un **livre** (ou un dossier de livres) choisit sa langue. Une partie est traduite **à la main** depuis son menu, **d'elle-même** lorsqu'elle est définitive, ou **une plage à la fois**.
3. Une seule requête au modèle par partie classe chaque discours direct (est-il dit dans la langue, ou en anglais, par ce personnage, compris par l'interlocuteur ?) et traduit le discours qui
   l'est, avec la voix et le niveau de langue qu'exigent le personnage et la relation.
4. L'anglais est conservé (dans les données du livre, comme *source* du discours) et lu par tous les modèles. La traduction est l'original : ce que vous y modifiez à la main reste, et une partie que vous
   modifiez n'est jamais écrasée à votre insu.

L'extension vérifie ce qu'elle peut sans rien coûter : le discours entre guillemets doit se trouver dans la partie, la langue doit être celle du livre, et la traduction doit être dans l'**écriture** que vous avez demandée (une traduction
en romaji contenant des kanji, ou en kana seuls contenant des kanji, est conservée et *signalée*). Elle ne peut pas vérifier le japonais lui-même : lisez quelques parties avant un long traitement.

<a id="languages"></a>

## Langues

Une langue se modifie dans **Settings → Extension Settings → Real Language Translator**.

| Bouton | |
|---|---|
| **Add** | Une nouvelle langue. Elle part de l'un des **préréglages** (japonais en kana et kanji, en kana seuls, en romaji, ou une autre langue) qui remplit les champs ; modifiez ce que vous voulez. |
| **Edit**, **Delete**, **Move up**, **Move down** | La langue sélectionnée. Une suppression demande confirmation. |
| **Duplicate** | Une copie indépendante avec un nouveau nom. Un livre qui choisit une langue la partage avec tous les autres livres qui la choisissent ; une copie permet de réserver une langue à un seul livre. |

L'éditeur comporte ces champs :

![Les langues dans les réglages](../../images/plugin-reallang-settings.png)

| Champ | |
|---|---|
| **Name** | Le nom que vous lui donnez (« Japonais, romaji pour le roman »). |
| **The language as the model names it** | Le mot par lequel le modèle désigne un discours dans la langue (« Japanese ») ; vide : le nom. |
| **Script** | *Kana and kanji*, *Kana only*, *Romaji (Latin letters)*, ou *Another script (not checked)*. |
| **Write the honorific suffixes of names** | san, sama, kun... |
| **Also write how it is read (romaji)** | Le modèle écrit aussi la lecture de la traduction ; la fenêtre contextuelle l'affiche au-dessus de l'anglais. |
| **Politeness and speech level**, **Names of people and places**, **Other rules** | De courts textes pour le traducteur. Les préréglages japonais fournissent un texte pour les deux premiers (forme neutre entre égaux proches, forme polie avec les inconnus, keigo envers les supérieurs ; un nom étranger en katakana). |

![L'éditeur d'une langue](../../images/plugin-reallang-editor.png)

Sous la liste se trouvent les choix que les livres et les dossiers **héritent** de vous : la langue, si une partie est traduite d'elle-même, ainsi que le modèle et le protocole de la traduction. **Save** sur
l'écran Settings pour conserver vos changements.

<a id="choosing-the-language-of-a-book"></a>

## Choisir la langue d'un livre

L'onglet **Prompts** de la fenêtre du livre, sous *Extension Settings*, contient les champs de l'extension ; la fenêtre du dossier a les mêmes. Vide signifie *hériter* : du dossier supérieur, puis de vos réglages.

| Champ | |
|---|---|
| **Language of the speech** | La langue dans laquelle le livre est traduit. Vide : le livre n'est pas traduit. |
| **Translate a new part by itself** | Une partie est traduite lorsqu'elle est définitive : après une génération, après l'annotation et la réécriture automatiques si le livre en a, comme étape de [ce qui suit la partie](../books/story-editor.md#what-follows-a-generated-part) (le panneau des traitements l'affiche, son **Stop** l'arrête). |
| **Model of the translation**, **Protocol of the translation** | Vide : le modèle et le protocole du livre, sinon vos valeurs par défaut. |
| **Readers of the published book see** | Ce que montre la [visionneuse](#what-the-reader-sees). |

![Les champs d'un livre](../../images/plugin-reallang-book.png)

<a id="the-real-language-tab-of-the-book"></a>

## L'onglet Real language du livre

La fenêtre de l'histoire a un onglet **Real language** (dans le même panneau que les chapitres et le lorebook) pour la langue de *ce* livre, avec **Refresh** pour la relire.

![L'onglet Real language de l'histoire, avec les locuteurs et leur compréhension](../../images/plugin-reallang-tab.png)

**Speakers.** Qui parle la langue **dans ce livre** (un livre avec [plus d'une langue](#more-than-one-language-in-a-book) a un onglet *Speakers* pour chacune). Par défaut, tout le monde la parle sauf les personnages listés (ou seulement les personnages listés). Le texte prime sur ce réglage (« she said in English »,
« the guard could not understand a word »). Pour chaque personnage, notez le **genre** et la **voix** : le niveau de langue en découle. Écrivez ici l'âge, le rang et la façon dont le personnage parle aux
autres (« a young officer, polite to her seniors, blunt with friends ») : c'est ce qui permet au traducteur de choisir entre la forme neutre et le keigo. Les locuteurs appartiennent au livre.

Chaque personnage peut aussi avoir un niveau de **compréhension** : *understands nothing*, *knows a few words*, *follows most of it* ou *follows everything*. Laissez-le vide (ou *follows everything*) et
rien n'est dit aux modèles. Servez-vous-en pour les personnes qui entendent la langue sans la parler : *Tomáš: understands nothing (Japanese)*, *Other villagers: follows most of it* (le nom n'est que du texte, un groupe fonctionne donc). Les niveaux sont
**fixes pour tout le livre** et transmis aux modèles à titre d'information ; ce qu'un personnage en fait dépend du modèle, et vous pouvez toujours en dire plus dans les instructions (« Tomáš does not understand what they say »).
Ils parviennent aux modèles de deux façons : le **modèle de l'histoire** reçoit un court message avec les niveaux (inséré dans le prompt comme la note de l'auteur ; la case à cocher au-dessus de la liste le désactive et le nombre indique à combien de
messages de la fin il est placé), et le modèle qui **relit une partie** (*Annotate with AI*) les reçoit comme une section des faits, ce qui lui permet de signaler un personnage qui réagit à des mots qu'il ne peut pas suivre. Si vous préférez
placer le texte vous-même, désactivez l'insertion et utilisez la [macro](../templates/macros.md#commands) {%{`{{command::reallang-understanding}}`}%} dans un modèle ; elle accepte une liste facultative de personnages à conserver.

**Languages.** Les autres langues du livre, en plus de celle que nomme son champ **Language of the speech** : voir [ci-dessous](#more-than-one-language-in-a-book).

**Quick translate.** Écrivez un texte en anglais, éventuellement qui le dit et à qui, et appuyez sur **Translate** : le modèle le traduit avec les règles de la langue (avec plusieurs langues, choisissez
laquelle). Rien n'est écrit dans l'histoire ; vous copiez la traduction.

**Glossary.** Comment les noms et les mots particuliers de l'histoire s'écrivent dans la langue (une [section ci-dessous](#the-glossary-of-names-and-special-words)) ; un onglet *Glossary* pour chaque langue du livre.
<a id="the-glossary-of-names-and-special-words"></a>

## Le glossaire des noms et des mots particuliers

Sans glossaire, le modèle choisit de nouveau, à chaque partie, la façon d'écrire un nom : `Saellen` s'écrit `サエレン` dans une partie et reste en lettres latines dans la suivante, `Tomáš` devient `トマーシュ` ou `トマシュ`. Le glossaire fixe ce choix une fois pour toutes. Une entrée comporte

- le **mot** tel que l'histoire l'écrit (`Saellen`, `witch`), qui est la clé de l'entrée, la casse n'ayant pas d'importance ;
- **la façon dont il s'écrit** dans la langue (`サエレン`, `魔女`), ou *keep it as it is* pour un titre, un lieu ou un terme inventé qui ne se traduit pas ;
- **la façon dont il se lit** (facultatif, pour une langue qui a une lecture : `魔女` lu `ウィッチ`), et une **note** pour le traducteur (le titre honorifique que reçoit le personnage, l'ordre du nom de famille) ;
- si elle **s'applique**.

**Trois niveaux, fusionnés.** Le glossaire d'une langue existe à trois niveaux : la **langue** (dans son éditeur, dans *Settings → Extension Settings* : les noms et les termes de tous les livres dans cette langue), les **dossiers** dans lesquels se trouve le livre (une série définit les noms que ses livres ont en commun ; les dossiers s'imbriquent) et le **livre** (le sien propre, le plus utilisé). Le modèle reçoit leur *réunion* ; pour un même mot, c'est le **niveau le plus proche qui l'emporte**, de sorte qu'un livre peut écrire un nom autrement que son dossier. L'onglet *Glossary* de l'onglet *Real language* les affiche tous avec le niveau d'où vient chaque entrée, et modifie une entrée là où elle se trouve. Un mot d'un niveau supérieur que ce livre ne doit pas utiliser est **désactivé pour ce livre** (une entrée du livre qui est désactivée ; réactivez-la de la même manière, ou supprimez-la pour retrouver le mot du niveau supérieur). Une entrée du livre peut être **remontée** vers un dossier ou vers la langue lorsqu'elle s'avère être commune. Le glossaire d'un dossier et d'un livre est conservé **pour chaque langue** du livre, parce qu'un nom s'écrit différemment dans chaque langue.

**Ce que la traduction en fait.** Le glossaire fait partie de la requête, si bien que le modèle écrit les mots tels qu'ils y figurent. Un glossaire de 100 entrées au maximum est envoyé en entier dans chaque requête (un serveur qui met le prompt en cache ne le lit qu'une fois) ; un glossaire plus grand est envoyé avec les entrées présentes dans la partie. Après la réponse, le plugin la **vérifie** : une réplique dont l'anglais contient un mot du glossaire mais dont la traduction ne l'écrit pas comme l'indique le glossaire est conservée et **signalée** (c'est l'auteur qui décide). Un nom dont le modèle **a dû choisir** la forme écrite, et que le glossaire ne répertorie pas, est ajouté au glossaire du livre comme **proposition** (la colonne *Status* indique *Proposed* ; un onglet *Glossary* ouvert l'affiche aussitôt) : le modèle l'utilise dès lors, et *Accept* indique que vous l'avez examiné, tandis que *Edit* permet de le modifier. Un mot qu'un niveau possède déjà (même désactivé) n'est jamais proposé de nouveau.

![Le glossaire du livre : les entrées des trois niveaux, un nom proposé par le modèle attend d'être accepté](../../images/plugin-reallang-glossary.png)

![Une entrée du glossaire](../../images/plugin-reallang-glossary-entry.png)

![Le glossaire à la fin de l'éditeur d'une langue](../../images/plugin-reallang-editor-glossary.png)

Les commandes correspondantes figurent dans le tableau ci-dessous. Une partie qu'un livre a traduite avant l'existence du glossaire conserve sa traduction ; traduisez-la de nouveau pour utiliser le glossaire.

<a id="extracting-the-words-by-model"></a>

## Extraire les mots avec le modèle

Écrire le glossaire à la main est long pour un gros livre. L'onglet **Word extraction** (à côté des onglets de glossaire de l'onglet *Real language*) fait lire au modèle une **plage de parties** et lui fait dresser la liste des noms et des mots particuliers qu'il y trouve, avec la forme que chacun prend dans la langue. Tout ce qu'il trouve et que le glossaire ne contient pas encore est ajouté au glossaire du livre comme **proposition** : le modèle l'utilise à partir de la requête suivante, et vous l'acceptez, la modifiez ou la supprimez dans l'onglet *Glossary*. Rien ne change dans l'histoire.

![L'onglet Word extraction après une exécution : les termes trouvés par le modèle sont dans le glossaire en tant que propositions](../../images/plugin-reallang-extraction.png)

- **Language.** Lorsque le livre contient plus d'une langue, la langue à laquelle le glossaire est destiné.
- **Prompt.** Les instructions données au modèle : ce qu'il faut chercher et comment chaque sorte de mot s'écrit dans la langue. Choisissez-en un dans la bibliothèque, ou *None: only my specification*. Le plugin est livré avec un prompt pour le japonais (les lieux et organisations du monde réel sous leur forme japonaise habituelle, les noms étrangers inventés en katakana, les noms japonais en kanji avec la lecture, les termes forgés pour l'univers en kanji avec une lecture en katakana, *gikun*) ; il porte la mention *built-in* et est toujours disponible.
- **Specification.** Un texte libre propre à *ce* livre, ajouté après le prompt : ce qu'il faut laisser de côté (les personnages secondaires), comment écrire ici une sorte de mot, une orthographe que vous souhaitez. Sans prompt, c'est tout ce qui est dit au modèle.
- **From part / To part**, puis **Extract the words**. Les parties sont lues l'une après l'autre (une partie représente des minutes de travail pour un modèle lent), l'onglet affiche *Part 3 of 12*, et **Stop** arrête l'opération après la partie en cours de lecture. Une partie qui échoue est comptabilisée et l'exécution continue ; un livre sans langue, sans modèle, ou sans prompt ni spécification met fin à l'exécution.

Les mots que le glossaire contient déjà (à n'importe quel niveau, même désactivés) sont indiqués au modèle et ne sont pas proposés de nouveau, si bien qu'une deuxième exécution sur la même plage n'ajoute que ce qui est nouveau. La *catégorie* dans laquelle le modèle a rangé un terme (« Fictional coined term / gikun ») est inscrite dans la note de l'entrée. Vous n'avez pas à décrire le format de sortie : le plugin demande un format fixe, quoi que dise le prompt.

**La bibliothèque de prompts.** *Settings → Extension Settings → Real Language Translator* contient la liste **Extraction prompts** : vos propres prompts, avec un nom et les instructions, que vous pouvez ajouter, modifier, supprimer et réordonner. **Copy a built-in prompt** place dans votre liste une copie du prompt intégré, que vous pouvez modifier. Les prompts vous appartiennent, et non à un livre ; un livre retient celui qu'il a choisi ainsi que sa spécification.

![La bibliothèque de prompts d'extraction dans les paramètres](../../images/plugin-reallang-prompts.png)

<a id="more-than-one-language-in-a-book"></a>

## Plus d'une langue dans un livre

Une histoire dont des personnages parlent japonais et d'autres coréen a besoin des deux. Un livre désigne **d'abord une langue** (le champ ci-dessus, qu'un dossier ou vos paramètres peuvent aussi fournir), et l'onglet **Languages** ajoute d'**autres langues**
de votre bibliothèque, une à une, et permet de les retirer.

- **Chaque langue a ses propres locuteurs**, dans un onglet à part. La première langue est parlée par tout le monde sauf les personnages que vous répertoriez, comme auparavant ; **une langue que vous ajoutez commence avec le réglage « seuls les personnages répertoriés
  la parlent » et personne dans la liste**, de sorte que rien ne lui est demandé tant que vous n'avez pas indiqué qui la parle. Répertoriez un personnage comme exception de la première langue lorsqu'une autre langue est la sienne, sans quoi sa réplique
  est aussi demandée pour la première langue (une réplique que deux langues revendiquent reste à celle qui est demandée en premier). Un personnage peut parler plus d'une langue (répertoriez-le dans les deux ; le texte de la partie indique au modèle dans laquelle
  se trouve une réplique).
- **Une requête par langue** : les règles et les notes d'une seule langue, et uniquement les répliques de ses locuteurs. Une partie contenant des répliques en deux langues demande deux requêtes, l'une après l'autre ; la seconde
  lit la partie avec l'anglais des répliques de la première et laisse ces répliques traduites. Une partie dont le point de vue et les personnages présents sont tous étrangers aux locuteurs d'une langue n'est pas demandée pour
  cette langue (une partie qui ne nomme aucun personnage est demandée pour toutes les langues qui ont des locuteurs).
- **Un passage connaît sa langue.** Relancer **Translate dialogs (real language)** pour une langue ne touche pas aux répliques des autres, et **Put the English back** peut porter sur une seule langue ou sur toutes.
- **Les menus demandent quelle langue** lorsque le livre en a plus d'une : le menu d'une partie (l'une des langues ou *All languages*) et le clic droit sur une phrase sélectionnée (une seule langue).
  **Translate parts** dispose d'un champ *Language* (toutes les langues par défaut) ; *the parts that are not translated* signifie « non traduites dans cette langue ».
- **L'exécution automatique** traduit une nouvelle partie dans toutes les langues dont des locuteurs peuvent s'y trouver.
<a id="translating"></a>

## Traduire

- **À la main :** le menu d'un passage contient le sous-menu **Translate** (le clic droit sur le texte en a un aussi), et dans celui-ci **Translate dialogs (real language)** (ces éléments et **Translate parts (real language)** ne sont affichés que dans un livre qui possède une langue de ce plugin). Un passage déjà traduit est traduit à nouveau **à partir de son anglais**. Un livre qui a plusieurs langues demande d'abord [laquelle](#more-than-one-language-in-a-book).
- **Automatiquement :** avec **Translate a new part by itself**, un passage généré est traduit dès qu'il est définitif. Un *regenerate* d'un passage lui donne un nouvel anglais et supprime l'ancienne traduction.
- **Suivre une traduction.** La traduction d'un seul passage (à la main, d'une sélection, ou automatique) ne bloque pas la page : elle figure dans le [panneau des exécutions](../books/story-editor.md#the-panel-of-the-runs) en bas à gauche, avec la fin du **reasoning** du modèle ou de son **answer** à mesure qu'ils arrivent, et un bouton **Stop**. Pendant ce temps, le passage affiche *Translating the speech of the part...*, et rien d'autre ne peut le traduire. **Stop** annule la requête immédiatement et n'en lance aucune autre ; avec plusieurs langues, celles qui ont été écrites avant restent traduites. La traduction d'une [plage](#translating) a sa propre fenêtre, qui reste ouverte à côté de l'histoire.
- **Répliques oubliées par le modèle :** une traduction laisse parfois une réplique en anglais. **Translate → Translate missing dialogs (real language)** dans le menu d'un passage traduit uniquement les répliques encore en anglais et laisse les répliques traduites telles quelles ; lorsque du texte est sélectionné, le clic droit **Translate → Translate missing dialogs in selection (real language)** fait de même pour les répliques que touche la sélection. Le modèle reçoit le passage tel qu'il est, répliques traduites comprises, et on ne lui demande que les répliques encore en anglais : l'opération coûte donc moins cher qu'une traduction du passage entier. Seules des répliques sont écrites, ce n'est donc pas un moyen de traduire une phrase que le modèle ne considère pas comme une réplique : utilisez *Translate selected text* pour cela.
- **Une phrase que vous avez écrite :** sélectionnez-la dans le texte d'un passage, faites un clic droit et choisissez **Translate → Translate selected text (real language)**. Le modèle la traduit en tenant compte de l'histoire qui l'entoure ; l'anglais est
  conservé comme source. Une sélection qui contient une réplique traduite est refusée.
- **Une plage :** **Translate parts (real language)** dans le menu des outils de l'histoire ouvre une fenêtre qui reste ouverte à côté de l'histoire : *Translate the parts that are not translated*, *Translate the
  translated parts again* ou *Put the English back*, d'un passage à un autre, avec un bouton **Stop**.

![La fenêtre qui traduit une plage de passages](../../images/plugin-reallang-range.png)

Une traduction est enregistrée comme toute modification du texte : l'historique du passage reçoit une version, le passage **n'est pas marqué comme modifié**, et l'anglais est conservé. **Une réplique que vous avez changée à la main est
laissée telle quelle** quand le passage est traduit à nouveau ou remis en anglais, car elle contient vos mots.

<a id="what-the-reader-sees"></a>

## Ce que voit le lecteur

Une réplique traduite est soulignée d'une **ligne en pointillés** ; un clic dessus affiche l'anglais dans une bulle : la lecture (quand la langue la demande), qui l'a dite et si l'interlocuteur ne la comprend pas, ainsi qu'une
note en rouge quand vous avez modifié la traduction après sa création.

**Edit the source** (un bouton dans la bulle, uniquement dans vos propres vues) ouvre une fenêtre contenant la traduction telle qu'elle figure dans l'histoire et l'anglais que lisent les modèles. Utilisez-le quand un locuteur natif a corrigé le
japonais à la main et que l'anglais dit désormais autre chose, ou quand le modèle s'est trompé sur l'anglais. L'enregistrement donne à la réplique son nouvel anglais, considère la traduction telle qu'elle est maintenant comme celle à laquelle l'anglais correspond
(la note rouge disparaît), et les modèles lisent le nouvel anglais à sa place. Le texte du passage n'est pas modifié. `reallang-edit-source` fait la même chose depuis la ligne de commande.

**Search and replace in the sources** (le bouton avec les flèches en haut de l'onglet *Real language*) ouvre la fenêtre de recherche et remplacement de l'application sur les sources anglaises des répliques traduites
de la branche active (texte brut ou expression régulière). Seules les sources changent ; les mots de la traduction elle-même se remplacent avec la recherche et le remplacement du livre.

![La fenêtre qui modifie la source d'une réplique](../../images/plugin-reallang-source.png)

![Recherche et remplacement dans les sources anglaises des répliques](../../images/plugin-reallang-search-replace.png)

![Une réplique traduite avec l'anglais dans une bulle](../../images/plugin-reallang-story.png)

Le [livre publié](../books/publishing.md) l'affiche comme le livre le demande, avec **Readers of the published book see** : *the translation, the English on click* (par défaut), *the translation
only* (l'anglais n'est jamais envoyé au navigateur du lecteur) ou *the English only*.

<a id="exporting"></a>

## Exporter

Quand le livre contient des répliques traduites, la boîte de dialogue d'[export](../books/export.md) comporte le champ **Translated speech (real language)** : *the translation as it is*, *the English only*, *the translation with
the English in footnotes* ou *the English with the translation in footnotes*. Le texte enregistré du livre n'est jamais modifié par un export.

![La boîte de dialogue d'export avec les répliques traduites](../../images/plugin-reallang-export.png)

<a id="together-with-the-conlang-translator"></a>

## Avec le Conlang Translator

Un livre peut contenir les deux : une langue inventée pour les elfes et le japonais pour la ville. Chaque plugin a ses propres locuteurs, son propre réglage de langue et ses propres extraits, et les extraits de l'un et de l'autre
n'interfèrent pas. L'anglais que lit chaque modèle retrouve les deux. L'[export](../books/export.md) réunit les notes de bas de page des deux en une seule numérotation, et la visionneuse affiche les répliques des deux dans la même page. Donnez
la même valeur à **Readers of the published book see** pour les deux : une page n'est dessinée qu'une fois, par le plugin qui y arrive le premier.
<a id="commands"></a>

## Commandes

Tout ce que font les écrans est aussi une commande, pour la [ligne de commande](../commands/index.md) et pour les [agents](../agents.md). Une langue est désignée par son **nom** (la casse ne compte pas) ou par son identifiant ; une partie par son nom court ou
sa position sur la branche active (la première partie est 1).

| Commande | |
|---|---|
| `reallang-list`, `reallang-create`, `reallang-update`, `reallang-delete` | La bibliothèque. `reallang-create` prend un `preset` (`ja-kana-kanji`, `ja-kana`, `ja-romaji`, `other`). `reallang-delete` demande confirmation. |
| `reallang-set-book-language` | La langue du livre ouvert (le champ **Language of the speech** de ses *Extension Settings*). |
| `reallang-add-book-language`, `reallang-remove-book-language` | Les autres langues du livre ouvert. Le retrait demande confirmation à l'utilisateur. |
| `reallang-status` | La langue du livre et les parties qui sont traduites. |
| `reallang-translate-part`, `reallang-translate-range`, `reallang-translate-sentence`, `reallang-translate-text`, `reallang-revert-to-source` | Traduire : une partie (`missingOnly` ne traduit que les répliques encore en anglais, `within` cite un passage pour s'y limiter), un intervalle (`mode` *new* ou *again*), une phrase d'une partie, un texte qui est seulement renvoyé, et le retour en anglais. Avec le `language` facultatif, elles portent sur une seule langue du livre (toutes par défaut, la première pour une phrase ou un texte). |
| `reallang-glossary`, `reallang-glossary-set`, `reallang-glossary-remove`, `reallang-glossary-accept`, `reallang-glossary-switch`, `reallang-glossary-move` | Le [glossaire](#the-glossary-of-names-and-special-words) du livre ouvert dans une langue : lire les entrées fusionnées avec leur niveau, ajouter ou modifier une entrée à un `level` (`language`, `folder` avec le nom `folder`, `book`), en retirer une (demande confirmation), accepter les propositions, désactiver ou réactiver pour le livre un mot d'un niveau supérieur, remonter une entrée du livre. |
| `reallang-extract-terms`, `reallang-extraction-set` | L'[extraction de mots](#extracting-the-words-by-model) : `reallang-extraction-set` choisit le `prompt` et écrit le `specification` du livre ouvert (ce qui est omis reste), `reallang-extract-terms` lit les parties from..to et propose les termes au glossaire du livre (`language` pour la langue). |
| `reallang-extraction-prompts`, `reallang-extraction-prompt-set`, `reallang-extraction-prompt-remove` | La bibliothèque des prompts d'extraction : lister les prompts intégrés et les vôtres, en ajouter ou en modifier un (nommer un prompt intégré en crée une copie), en retirer un (demande confirmation). |
| `reallang-edit-source` | Définit la source anglaise d'une réplique traduite (`part`, `speech` tel que `reallang-list-passages` le numérote, `source`) ; la traduction telle qu'elle est maintenant compte comme celle qui lui correspond. Remplace l'ancienne source. |
| `reallang-get-source`, `reallang-list-passages` | Lecture : le texte d'une partie tel que les modèles le lisent (l'anglais), et les répliques traduites d'une partie avec leur lecture et leur anglais. |
| `reallang-speakers`, `reallang-set-speakers-mode`, `reallang-set-speaker`, `reallang-remove-speaker` | Qui parle la langue dans le livre ouvert (`language` nomme l'une des langues du livre, la première par défaut) ; `reallang-set-speaker` définit aussi le niveau de `understands`. |
| `reallang-set-understanding-prompt` | Indique si les niveaux de compréhension sont insérés d'eux-mêmes dans le prompt de l'histoire, et à combien de messages de la fin. |
| `reallang-understanding` | Qui ne comprend pas quelle langue, sous forme de texte, pour la [macro](../templates/macros.md#commands) {%{`{{command::reallang-understanding::<characters>}}`}%} (les personnages sont facultatifs). |

Une langue se résume à quelques lignes de règles et n'a pas de copie de travail pour une exécution d'agent (le Conlang Translator copie une langue avec son lexique) : un agent qui crée ou modifie une langue modifie immédiatement votre bibliothèque. Les locuteurs,
les réglages du livre et les passages appartiennent au livre, et la copie du livre utilisée par l'exécution les emporte.

<a id="limits"></a>

## Limites

- **La qualité est celle du modèle.** La politesse est la partie difficile du japonais ; les règles et les notes sur les personnages la guident, et seules quelques parties relues par une personne permettent de juger si elles suffisent.
- **Les locuteurs déterminent quelles langues sont demandées**, à partir du point de vue et des personnages présents d'une partie. Une réplique d'un personnage que la partie ne nomme pas peut échapper à une langue dont les locuteurs sont
indiqués ; à l'intérieur d'une requête, c'est le texte de la partie qui décide.
- **Pas de seconde passe** qui réécrirait une traduction pour la rendre plus naturelle, et pas encore de vérification par rétrotraduction.
- **Pas de furigana.** La lecture est une ligne dans la fenêtre contextuelle, et non du texte ruby dans la page.
- **Une partie traduite par l'autre plugin de traduction** est lue par ce modèle avec cette traduction dans le texte (et non son anglais) ; on lui dit seulement que la réplique à cet endroit est dans une autre langue.
- **Un téléphone** dispose du panneau et de l'éditeur ; le côté histoire (menus, fenêtre d'intervalle, clic dans l'histoire) n'y a pas été essayé.
