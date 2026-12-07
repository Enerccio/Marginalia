---
label: Annotations
order: 95
---

# Annotations

Une **annotation** est une note qui vous est destinée à propos d'un passage d'une partie : *scène faible*, *chronologie fausse*, *à revoir*. Elle fonctionne comme un commentaire dans un traitement de texte : le texte de l'histoire reste propre, le passage est seulement marqué, et la note vit à côté de lui. Les notes peuvent aussi venir d'un modèle ou d'une [extension](../extensions/index.md) qui vérifie l'histoire.

Une annotation est **pour l'auteur**. Elle n'est pas envoyée au modèle, sauf si vous le demandez pour cette note ; voir [Transmettre une note au modèle](#giving-a-note-to-the-model).

<a id="what-an-annotation-is"></a>

## Ce qu'est une annotation

| | |
|---|---|
| **Passage** | Les mots sur lesquels porte la note, ou la **partie entière**. |
| **Note** | Ce dont vous voulez vous souvenir. |
| **Type** | Un mot facultatif de votre choix (*continuité*, *style*, *rythme*...). |
| **Source** | Qui l'a écrite : vous, un modèle (*AI*), un *agent* ou une *extension*. La marque dans le texte a une couleur différente pour chacun. |
| **Statut** | *Open*, *Resolved*, *Dismissed* ou *Orphaned*. Seules les notes ouvertes sont marquées dans le texte. |

Une partie peut avoir autant d'annotations que vous voulez, y compris sur des passages qui se chevauchent.

<a id="making-an-annotation"></a>

## Créer une annotation

**Sur un passage.** Sélectionnez les mots dans le texte de la partie (ils peuvent être mis en forme, et la sélection n'a pas besoin d'être exacte), puis faites un **clic droit** dessus (un appui long sur un téléphone) et choisissez **Annotate selection**, ou appuyez sur sa [touche](story-editor.md#keyboard-shortcuts) (`a`). La fenêtre affiche le passage ; écrivez la note, un type facultatif, indiquez si le modèle reçoit la note, puis **Save**. Le menu (☰) de la partie n'a pas cette entrée : l'ouvrir fait disparaître la sélection. Le menu du clic droit propose **Annotate selection**, [**Redraft selection**](story-editor.md#redrafting-only-a-passage) et **Copy** ; comme il remplace celui du navigateur sur le texte d'une partie, il contient aussi **Copy**. Pendant que la partie est en cours de modification, c'est la sélection dans l'éditeur qui est utilisée : la modification est d'abord enregistrée.

**Sur la partie entière.** Choisissez **Annotate part** dans le menu de la partie.

**Avec un modèle.** Choisissez **Annotate with AI**, voir [ci-dessous](#letting-a-model-annotate).

**Depuis la ligne de commande** (et pour les extensions) : [`/create-annotation`](../commands/index.md#annotations).

![Le menu du clic droit sur le texte d'une partie](../../images/story-text-menu.png)

![La fenêtre d'une nouvelle annotation](../../images/annotation-dialog.png)

<a id="reading-the-annotations"></a>

## Lire les annotations

Un passage qui porte une note ouverte est souligné d'une **ligne ondulée**, dont la couleur indique qui a écrit la note (bleu pour vous, orange pour un modèle, vert pour un agent, rouge pour une extension). Une note située à l'intérieur d'une autre est soulignée plus bas, pour que les deux restent visibles.

![La note d'un passage souligné, ouverte à l'endroit de la marque](../../images/annotation-popover.png)

- **Cliquez sur le texte souligné** pour voir les notes qui couvrent cet endroit (toutes, là où des passages se chevauchent). Elles s'ouvrent à côté du texte ; sur un téléphone, touchez le passage.
- Une **bulle de dialogue avec un nombre**, dans l'en-tête d'une partie, compte les notes de la partie qui demandent votre attention. Cliquez dessus pour les voir toutes, y compris celles qui portent sur la partie entière et celles qui ont perdu leur passage.
- Dans la **marge** (le menu aux engrenages de l'histoire, **Annotations in the margin** ; sur ordinateur uniquement, et ce choix est mémorisé pour vous), les notes de chaque partie se placent dans une colonne à gauche de son texte, dans l'ordre de leurs passages, au lieu de s'afficher dans la fenêtre contextuelle. La note sous le pointeur et son passage souligné s'illuminent ensemble, et un clic sur un passage amène sa note à l'écran. Ce sont les mêmes notes (résoudre, modifier...) ; les notes résolues et écartées n'y apparaissent pas, puisqu'elles ne sont pas soulignées.
- L'onglet **Annotations** liste les notes du livre entier, regroupées par partie dans l'ordre de l'histoire, avec un filtre (*Need a look*, *Closed*, *All*). **Show in story** (ou le numéro de la partie) vous amène à la partie.

![Les notes dans la marge d'une partie](../../images/annotations-margin.png)

![L'onglet Annotations](../../images/annotations-tab.png)

Chaque note indique qui l'a écrite, son type, son statut, le passage, la note elle-même et les actions suivantes :

| | |
|---|---|
| ✓ **Resolve** | Le problème est réglé. La note quitte le texte et reste dans la liste. |
| ✗ **Dismiss** | La note ne vaut pas la peine qu'on s'en occupe. Même effet. |
| ↶ **Reopen** | Fait revenir une note fermée. |
| ✎ **Edit** | Modifie la note et le type. |
| 🗑 **Delete** | Supprime la note ; elle peut être restaurée depuis la [corbeille](../trash.md). |
| **Give to the model with the part** | Voir ci-dessous. |
| **Attach to selection** | Pour une note sans passage : sélectionnez du texte dans la partie, puis cliquez dessus. |

<a id="annotations-follow-the-text"></a>

## Les annotations suivent le texte

Vous n'avez pas à vous soucier de l'emplacement des notes quand vous modifiez le texte. Marginalia garde le passage de chaque note avec les mots sur lesquels elle portait :

- du texte ajouté ou supprimé **avant** le passage le déplace ;
- une modification **à l'intérieur** du passage l'allonge ou le raccourcit ;
- les mots que vous tapez **juste au début ou à la fin** du passage restent en dehors ;
- corriger une faute de frappe dans un passage d'un seul mot laisse la note sur ce mot.

Quand le passage est **supprimé** ou réécrit au point d'être introuvable, la note devient **Orphaned**. Elle est conservée : rattachez-la à un autre passage (**Attach to selection**), écartez-la ou supprimez-la. Si vous faites revenir les mots (annulation), la note retrouve son passage.

Quand une partie est **générée à nouveau**, le texte est neuf : les notes retrouvent donc leurs passages grâce aux mots qu'elles citaient ; celles dont les mots ont disparu deviennent orphelines. Quand deux parties sont [fusionnées](story-editor.md#merging-a-part-into-the-previous-one), les notes de la seconde passent dans la partie fusionnée. Une **branche** d'une partie copie ses notes. Les notes sont incluses dans les [sauvegardes](backups.md), les copies d'un livre et les exports d'une sauvegarde.
<a id="letting-a-model-annotate"></a>

## Laisser un modèle annoter

**Annotate with AI**, dans le menu d'une partie, demande à un modèle de la relire. Vous indiquez ce qu'il faut chercher (*signaler les erreurs de continuité*,
*les dialogues faibles*, *ce qui contredit le lore* ; si le champ est vide, c'est ce que le livre, son dossier ou vos paramètres
ont [défini une fois pour toutes](prompts.md#annotate-prompt) qui est utilisé, sinon la tâche du prompt), vous choisissez le modèle, puis **Annotate**.

Le modèle lit la partie comme le fait la [réécriture](story-editor.md#redrafting-a-part) : la partie, l'histoire qui la précède (le plus ancien
sous forme de [résumés](summaries.md)), autant de l'histoire qui la suit que la place le permet, le lore et le style du livre, ainsi que les
notes que la partie porte déjà, pour ne pas les répéter. Il ne donne jamais de positions : il **cite** le passage, et Marginalia
retrouve la citation dans le texte. Une citation introuvable n'est pas perdue : la note est proposée comme une note sur la partie entière,
avec la mention *not found in the text*.

**Rien n'est ajouté au livre tant que vous n'avez pas accepté.** Les notes proposées par le modèle sont listées, chacune avec une case à cocher (toutes
cochées) ; décochez celles dont vous ne voulez pas et choisissez **Add the selected annotations**.

Sur un ordinateur, la fenêtre ne bloque pas l'histoire, et vous pouvez la replier dans un coin de la page pendant que le modèle travaille, voir
[Travailler à côté de la fenêtre](story-editor.md#working-beside-the-redraft-and-annotation-windows).

| Option | |
|---|---|
| **Model** | Le modèle qui relit. S'il est vide, c'est le **Default model for annotating** de vos [paramètres](../account.md#general-settings), sinon le modèle du livre. La relecture est un travail d'analyse, ce n'est donc souvent pas le modèle qui écrit la prose. |
| **Answer format** | *Automatic* (structuré, quand le modèle sait répondre en JSON), *Structured (JSON)*, *Text blocks* (pour les modèles qui ne respectent pas un format) ou *Free critique, then extraction* (le modèle rédige une critique libre, puis un second modèle, généralement moins cher, la transforme en notes : choisissez-le sous **Model that extracts the notes**). |

![Les notes qu'un modèle propose pour une partie](../../images/annotate-ai-proposals.png)

**Une plage de parties (en série).** **Annotate with AI**, dans le menu d'une partie, ne relit que cette partie. Pour en relire plusieurs, ouvrez le
menu des paramètres (⚙) de l'histoire et choisissez **Annotate a range of parts with AI** (sur téléphone aussi). C'est la même fenêtre, avec en plus
**From part** et **To part** à choisir (les deux sont obligatoires, **Annotate** les attend ; peu importe laquelle
vient en premier ; seules les parties qui ont un texte sont listées). **Annotate** relit alors les parties de la plage l'une après l'autre, avec les mêmes instructions, le même format
de réponse et le même modèle, chacune lue avec l'histoire qui l'entoure, comme une partie seule. Les propositions sont listées sous le numéro de
leur partie, toutes cochées, et **Add the selected annotations** ajoute chacune à sa propre partie. **Stop** arrête la partie en cours
et n'en commence aucune autre ; ce qui a été trouvé jusque-là reste dans la liste. Une partie dont la réponse est illisible ou qui ne
tient pas dans le contexte du modèle est sautée (la fenêtre indique laquelle) et le traitement continue ; une défaillance du modèle y met fin.
Chaque partie représente une requête au modèle : une longue plage coûte donc autant de requêtes (et de tokens).

![Annoter une plage de parties : les propositions sont listées sous le numéro de leur partie](../../images/annotate-ai-batch.png)

**Les faits fournis par les extensions.** Une [extension](../extensions/index.md) qui en sait plus sur l'histoire que ce que dit son texte peut le transmettre au
relecteur, qui signale alors comme erreurs de continuité les passages qui le contredisent. Le [Knowledge Tracker](../extensions/knowledge-tracker.md#annotating-with-what-the-characters-know)
le fait : il indique au modèle ce que chaque personnage suivi dans la partie savait au début de celle-ci, si bien qu'un personnage qui emploie un nom qu'il n'a jamais
entendu est signalé. Ces faits figurent dans le [prompt d'annotation](prompts.md#annotate-prompt) intégré (un prompt de votre cru doit utiliser
`{%{{{facts}}}%}`) ; sans une telle extension, le prompt reste tel qu'il était.

Si une réponse est illisible, Marginalia explique au modèle ce qui ne va pas et redemande, autant de fois que l'indique le réglage
**Retries** de l'IA (2, sauf si vous l'avez modifié, voir [les modèles](../inference-providers.md)) ; si elle reste illisible, la
réponse du modèle est affichée pour que le travail ne soit pas perdu. Le prompt utilisé est le [prompt d'annotation](prompts.md#annotate-prompt).

<a id="annotating-every-new-part-automatically"></a>

### Annoter automatiquement chaque nouvelle partie

Le menu des paramètres (⚙) de l'histoire contient **Automatic annotation** (sur téléphone aussi ; une coche indique qu'elle est activée). Avec elle, le
livre relit chaque partie juste après sa génération et, si vous le souhaitez, la réécrit. Les réglages sont enregistrés avec le livre :

| Option | |
|---|---|
| **Model**, **Protocol** | Le modèle qui relit. S'il est vide, c'est le modèle du livre (et non le **Default model for annotating** de vos paramètres, avec lequel démarre la fenêtre que vous ouvrez vous-même). |
| **What to look for** | Les instructions, comme dans **Annotate with AI**. Si le champ est vide, c'est ce dont le livre hérite qui est utilisé (voir [Prompt d'annotation](prompts.md#annotate-prompt)), sinon la tâche du prompt ; si vous démarrez avec un champ vide, il affiche ensuite le texte qui a été utilisé. |
| **Annotate every generated part automatically** | Active la fonction. Une fois une partie générée (une nouvelle partie, un swipe ou une régénération ; pas une génération arrêtée ou en échec), le modèle la relit **aussitôt**, sans fenêtre : le [panneau des exécutions](story-editor.md#the-panel-of-the-runs) l'affiche comme une étape de [ce qui suit la partie](story-editor.md#what-follows-a-generated-part). |
| **Add the annotations without asking** | Quand le modèle a terminé, les notes qu'il a trouvées sont ajoutées. Sans cette option, la fenêtre d'annotation s'ouvre avec les propositions (dans la page où vous avez lancé la génération ; depuis **Review** dans le panneau, sur n'importe quelle page) et attend que vous les choisissiez, comme lorsque vous la lancez vous-même. |
| **Then redraft the part to address the annotations** | Uniquement avec l'option précédente. Après l'ajout des notes, le modèle [réécrit](story-editor.md#redrafting-a-part) la partie, avec les annotations ouvertes de cette partie et sans instructions propres. Il écrit avec le modèle du livre et ne touche pas aux résumés : la partie est nouvelle, aucun résumé ne la décrit. Un modèle qui n'a rien trouvé n'a rien à réécrire. |
| **Apply the redraft without asking** | Uniquement avec la réécriture. Quand le modèle a terminé, la réécriture remplace le texte de la partie et les notes qu'elle a traitées sont marquées comme résolues. Sans cette option, ou si vous avez modifié la partie pendant que le modèle écrivait, la fenêtre de réécriture s'ouvre avec le résultat et vous attend. |

La fenêtre de réécriture qui vous attend comporte deux onglets : **Redrafted text** (le texte, son raisonnement et les différences avec la partie) et **Original text with annotations** (la partie telle qu'elle était, avec les passages des notes ouvertes marqués comme dans l'histoire, et les notes en dessous ; cliquez sur une marque pour aller à sa note, ou survolez l'une ou l'autre pour mettre les deux en évidence). Regardez l'original pour voir ce que le modèle devait traiter, modifiez le texte ou appliquez-le.

![Les réglages de l'annotation automatique](../../images/annotate-auto.png)

**Fermer une fenêtre qui vous attend, ou cliquer sur Stop dans le panneau, met fin à ce qui suit la partie.** Plus rien n'est ajouté ni appliqué, et
les étapes suivantes (une traduction, l'audio) ne sont pas exécutées ; le message du panneau les nomme, pour que vous puissiez les faire à la main. Ce qui a déjà été
ajouté ou appliqué reste. Pendant la réécriture, il est impossible de générer une nouvelle partie (elle prendrait la suite de l'ancien texte) ; pendant la création
des notes, c'est possible.

Chaque partie générée coûte au moins une requête de plus au modèle (deux avec la réécriture). Si vous générez avec un serveur local qui ne garde qu'un seul prompt dans son cache,
la relecture y remplace l'histoire et la génération suivante doit relire l'histoire : choisissez un autre **Model** pour la relecture, ou
un second serveur.
<a id="watching-for-phrases"></a>

## Surveiller des expressions

Une **liste de surveillance d'expressions** recense les mots dont vous ne voulez pas dans la prose : les clichés (*un frisson lui parcourut l'échine*, *tapisserie*), les tics d'un modèle, un nom que vous avez abandonné. Une partie est vérifiée **sans modèle**, et chaque endroit où une expression est trouvée devient une annotation de ce passage (sa source est *Phrase watch list*, et l'entrée correspondante est indiquée avec elle). À partir de là, c'est une note comme une autre : laissez la [réécriture](#redrafting-to-address-the-notes) s'en charger, ou utilisez **Dismiss** pour écarter une occurrence qui convient (dans un dialogue, par exemple).

![La liste de surveillance d'expressions d'un livre](../../images/phrase-watch-dialog.png)

Les expressions ne sont pas interdites dans le texte produit par le modèle. Une interdiction ne bloquerait une expression qu'une fois celle-ci commencée et pousserait le modèle vers le synonyme le plus proche ; une note sur le texte terminé permet de réécrire le passage dans son ensemble.

**Où se trouvent les listes.** Vos paramètres comportent un onglet **Phrase watch list** avec votre liste, utilisée par tous les livres ; un [dossier](folders.md#folder-settings) ajoute une liste pour les livres qu'il contient et les dossiers situés en dessous, et un livre ajoute la sienne, dans **Phrase watch list** du menu des paramètres (⚙) de l'histoire. Les listes s'additionnent. Une entrée contenant la même expression qu'une entrée héritée la remplace (pour lui donner un autre modèle d'annotation, par exemple), et une entrée marquée **Off here** la retire pour ce dossier ou ce livre ; les expressions héritées sont listées sous les vôtres, chacune avec **Switch off here**.

**Comment une expression est trouvée.** Sans tenir compte de la casse et uniquement en mots entiers (*tapisserie* n'est pas trouvé dans *tapisseries*) ; toute espace ou tout saut de ligne correspond à n'importe quel autre, et les guillemets et apostrophes droits et courbes sont équivalents. Cochez **Regular expression** pour écrire plutôt une [expression régulière](../regular-expressions.md), elle aussi sans tenir compte de la casse. Une expression inutilisable est refusée au moment de l'enregistrement. Au maximum 100 notes sont créées dans une partie.

**Modèles d'annotation.** Le contenu d'une note est défini par un **modèle d'annotation** de vos paramètres (le même onglet) : un nom, la **Note**, où `{%{{{match}}}%}` représente les mots trouvés et `{%{{{phrase}}}%}` l'entrée de la liste, un **Type** (la couleur du marquage) et **Give to the model with the part** (voir [Transmettre une note au modèle](#giving-a-note-to-the-model)). Chaque entrée d'une liste en choisit un ; une entrée qui n'en a pas reçoit une note intégrée (*Watched phrase: "…"*), sans type et non transmise au modèle.

**Quand les parties sont vérifiées.** Dans **Phrase watch list** du livre :

| Option | |
|---|---|
| **Annotate the watched phrases in every generated part** | Après la génération d'une partie, celle-ci est vérifiée juste après l'[annotation automatique](#annotating-every-new-part-automatically) (une étape de [ce qui suit la partie](story-editor.md#what-follows-a-generated-part), que l'annotation automatique soit activée ou non). Lorsque le livre effectue aussi des réécritures automatiques (**Add the annotations without asking** et **Then redraft the part…** de l'annotation automatique), la réécriture traite également ces notes ; une réécriture appliquée sans confirmation est vérifiée à nouveau, et si elle a réintroduit une expression, la partie est réécrite encore, trois fois au maximum (les occurrences de la dernière restent sous forme de notes pour vous). Les parties écrites par un [agent](../agents.md) sont vérifiées elles aussi. |
| **Save and scan the story** | Enregistre la liste et vérifie immédiatement les parties de la branche active, pour un livre déjà écrit : toutes, ou celles allant de **From part** à **To part** (les numéros des parties sur la branche). La commande `/scan-phrases [from to]` fait la même chose. |

Un endroit qui porte déjà une note de la liste pour la même expression n'en reçoit pas une seconde, même si vous l'avez écartée : l'histoire peut donc être analysée à nouveau après avoir changé. Une note résolue ne compte pas : si l'expression est toujours là (une réécriture l'a réintroduite), elle reçoit une nouvelle note. Les modèles d'annotation font partie de vos paramètres : un livre exporté avec ce dont il hérite emporte les expressions, et sur une autre installation leurs notes sont la note intégrée.

<a id="giving-a-note-to-the-model"></a>

## Transmettre une note au modèle

Cochez **Give to the model with the part** sur une note et elle devient aussi une note adressée au modèle : les notes des parties présentes dans le prompt sont insérées dans le modèle principal sous la forme `{%{{{annotations}}}%}` (le modèle intégré comporte un bloc *Author's notes on the story* ; un modèle de votre cru doit utiliser la variable). Seules les notes **ouvertes** dont cette case est cochée sont transmises, et uniquement pour les parties qui tiennent dans le prompt. Utilisez cette option pour ce que le modèle doit garder à l'esprit en poursuivant l'histoire (*ce personnage cache la lettre*), pas pour des remarques de correction.

<a id="redrafting-to-address-the-notes"></a>

## Réécrire pour tenir compte des notes

Lorsqu'une partie a des notes ouvertes, la fenêtre de [réécriture](story-editor.md#redrafting-a-part) propose une case à cocher **Deal with the open annotations of the part**. Si elle est cochée, le modèle reçoit les notes (le passage et la note) avec vos instructions et réécrit la partie pour en tenir compte ; lorsque vous appliquez la réécriture avec **Apply**, ces notes sont marquées comme résolues. Dans la [réécriture d'une sélection](story-editor.md#redrafting-only-a-passage), seules les notes dont le passage chevauche la sélection sont transmises.

<a id="commands"></a>

## Commandes

[`/list-annotations`](../commands/index.md#annotations), `/get-annotation`, `/create-annotation`, `/update-annotation`, `/resolve-annotation`, `/reattach-annotation` et `/delete-annotation` permettent de travailler avec les notes depuis la ligne de commande. Les extensions peuvent utiliser les mêmes commandes. [`/generate-annotation <part>`](../commands/index.md#annotations) correspond à **Annotate with AI** sous forme de commande : le modèle relit la partie avec le modèle du livre (un agent utilise son propre modèle lorsque *Write the book with the model of the agent* est activé ; `profile` choisit un autre profil de modèle de l'agent), avec les instructions, le format de réponse et le prompt du livre, et chaque note trouvée est ajoutée immédiatement, puisqu'il n'y a personne pour les trier. Il s'agit d'une requête au modèle : elle s'exécute donc seule et consomme des tokens.

<a id="annotations-and-agents"></a>

## Annotations et agents

Un [agent](../agents.md) lit et écrit des annotations avec les mêmes commandes : il peut annoter un livre entier (*cohérence*, *style*...), résoudre les notes qu'il a traitées, les modifier ou les supprimer. Il travaille sur une copie du livre : rien n'atteint donc vos notes tant que vous n'avez pas [examiné le résultat](../agents.md#reviewing-the-result) :

- Une note créée par l'agent apparaît comme une ligne **Annotation - Added**, une note qu'il a résolue, écartée ou réécrite est **Changed** (avec la note, le type, le statut et *give to the model* comme champs, chacun avec sa propre case **Take this change**), une note qu'il a supprimée est **Deleted**. Les notes d'une partie supprimée par l'agent disparaissent avec la partie et n'ont pas de ligne.
- La ligne indique dans quelle partie se trouve la note (`3: ` et le début de la note) ; **Show in the copy** ouvre la partie dans la copie de l'agent. Une note portant sur une partie écrite par l'agent a besoin de cette partie : cocher la note coche aussi la partie.
- **Only annotations**, au-dessus de la liste, coche uniquement les notes. Le passage d'une note reprise reste le même lorsque le texte de la partie est identique ; lorsque vous reprenez le nouveau texte de la partie écrit par l'agent, ou que votre propre texte diffère, la note recherche ses mots dans le texte de votre livre et, si elle ne les retrouve pas, devient une note portant sur la partie entière.
- Une note que vous avez écrite pendant que l'agent était en pause arrive dans sa copie à la reprise (et une note que vous avez résolue y est résolue), pour qu'il en ait connaissance ; une note que vous et l'agent avez tous deux modifiée constitue un conflit comme un autre.
