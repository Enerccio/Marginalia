---
label: Knowledge Tracker
order: 11
---

# Knowledge Tracker

Il garde la trace de ce que savent les personnages de votre histoire, et de ce qu'ils ne savent **pas**, puis l'inscrit dans le prompt. Un modèle
a tendance à laisser un personnage savoir des choses sur des gens qu'il n'a jamais rencontrés (leur nom, leur métier, leur visage), sauf si les
instructions l'en empêchent ; avec le Knowledge Tracker, le prompt indique, pour chaque personnage suivi présent dans la scène,
ce que ce personnage sait, et précise qu'il ne sait rien d'autre.

!!!
C'est vous qui choisissez qui est suivi. Seuls les personnages que vous ajoutez à l'onglet sont décrits au modèle, et seulement tant qu'ils font
partie des *personnages présents* de la partie en cours d'écriture. Rien n'est deviné à partir du texte de l'histoire.
!!!

<a id="the-knowledge-tab"></a>

## L'onglet Knowledge

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Knowledge** à côté d'*Outline*. Tout est enregistré dans le livre à mesure que vous le modifiez.

![L'onglet Knowledge](../../images/plugin-knowledgetracker.png)

**Track a character** demande un **name** (nom) et, si vous le souhaitez, des **aliases** : les autres noms sous lesquels le personnage est écrit dans le
champ *Present Characters* d'une partie, séparés par des virgules. Un nom ou un alias ne peut appartenir qu'à un seul personnage suivi.

**Import from the Character Tracker** (l'icône de personne à côté de **Track a character**) permet de commencer à suivre des personnages du
[Character Tracker](character-tracker.md) du même livre. La fenêtre liste les personnages que le livre ne suit pas encore (sous un nom
ou un alias) avec leurs accroches, tous cochés ; décochez ceux à laisser de côté et appuyez sur **Import**. Seuls les noms sont
repris : l'accroche et la note décrivent un personnage, ce ne sont pas des choses qu'il sait. Avec **Their relationships count as
meetings**, un personnage importé a rencontré les personnes auxquelles il est lié dans le Character Tracker (elles sont inscrites dans sa
liste **Has met** comme si vous les aviez écrites vous-même, et le traitement les conserve donc).

**Who has met whom** (l'icône de poignée de main, à côté de l'importation) définit d'un coup les rencontres entre personnages suivis, sans
avoir à écrire de noms. Choisissez un personnage à gauche ; à droite, chacun des autres personnages suivis a une case à cocher, cochée lorsque le
personnage choisi l'a rencontré. Cochez pour ajouter la rencontre, décochez pour la retirer ; chaque changement est enregistré aussitôt et les fiches l'affichent
quand vous fermez la fenêtre. Une rencontre ne vaut que dans un sens : cocher Thomas pour Fiora ne coche pas Fiora pour Thomas, sauf si **Mutual** est coché : chaque case cochée
ou décochée s'applique alors des deux côtés à la fois, ce qui est plus rapide quand les deux se connaissent déjà (cela vaut pour les changements que vous
faites tant que l'option est cochée, pas pour les rencontres déjà définies). Une rencontre cochée
compte comme venant de vous (le traitement la conserve) ; une rencontre que vous décochez alors que l'histoire la montre revient si cette partie est relue. Il faut
au moins deux personnages suivis.

Ouvrez un personnage avec la flèche de sa fiche pour voir ce qu'il sait :

| | |
|---|---|
| **Knows** (vert) / **Does not know** (rouge) | Une courte phrase sur n'importe quel sujet : une personne, un lieu, un secret, un événement (*Peter est au courant du complot contre le duc*, *Fiora ignore que Thomas est son père*). Écrivez explicitement ce qu'un personnage ne sait **pas**, c'est ce que le modèle respecte. |
| L'ordre et **#12** | La connaissance la plus récente est en haut (dans les anciennes aussi). Un élément appris par le modèle se termine par le petit numéro de la partie où il a été appris (**#12**) : un clic fait défiler l'histoire jusqu'à cette partie et la fait clignoter (sur un téléphone, le volet se ferme d'abord). Les éléments que vous avez écrits n'ont pas de numéro, pas plus que ceux dont la partie ne se trouve pas sur la branche active (une autre branche, ou une partie supprimée). |
| **Add knowledge** | Ajoute un élément, actif immédiatement. Limitez-le à **une seule idée** : un élément qui dit deux choses (*ne sait pas qui est Thomas, ne l'a jamais rencontré*) est retiré dès que l'une d'elles cesse d'être vraie. Le bouton **edit** modifie le texte et le type. |
| **Retract** (le cercle barré) | L'élément n'est plus vrai (*n'a pas rencontré Thomas* après leur rencontre). Il n'est pas supprimé : il rejoint les *anciennes connaissances* et n'est plus envoyé au modèle. |
| **Lock** (le cadenas, sur les éléments appris par le modèle) | La [passe de rangement](#tidying-the-knowledge) ne voit jamais un élément verrouillé : utilisez le verrou pour ce qui doit rester, une trahison, un secret. L'histoire peut tout de même contredire un élément verrouillé (un personnage qui perd la mémoire) : la lecture de l'histoire le retire comme d'habitude. |
| **Delete** | Supprime définitivement un élément, après une question. Retract le conserve, préférez-le donc en cas de doute. |
| **Select items** (à côté d'**Add knowledge**) | Pour supprimer rapidement de nombreux éléments : chaque élément du personnage, anciens compris, reçoit une case à cocher. **Select all** / **Deselect all** les coche ou les décoche, **Delete selected (n)** supprime définitivement les éléments cochés après une seule question, **Cancel** quitte la sélection. |
| **Has met** | Les personnes que le personnage a rencontrées, notées par le [traitement](#processing). Le traitement peut noter un nom qui n'est pas une personne (une remarque dans le champ des personnages présents) : ouvrez **Edit** et modifiez la liste **Has met**, un nom après l'autre, séparés par des virgules. Les noms que vous écrivez restent quand l'histoire est relue ; un nom que vous retirez ne revient que si la partie où il a été vu est relue. |
| **Old knowledge (n)** | Replié par défaut. Chaque ancien élément indique pourquoi il est ancien : *retracted* (avec le numéro de la partie dont la lecture l'a retiré, quand c'est le modèle qui l'a fait), *declined* lors d'une révision, ou *tidied*. Il peut être **copied**, **edited**, **restored** (il redevient actif, à partir de maintenant) ou supprimé. |

<a id="mass-changes"></a>

### Modifications en masse

Le bouton **Mass changes** (l'icône de liste à côté de **Track a character**) ouvre une fenêtre réunissant tous les personnages suivis et
tous leurs éléments, anciens compris, dans une grille à cases à cocher : le type, le texte, l'état (*Active*, ou ancien : *retracted*,
*declined in a review*, *tidied*), la provenance (*Initial state*, *Written by hand*, *Learned from the story*) et
la partie où l'élément a été appris. Cochez des éléments dans autant de grilles que vous voulez (la case dans l'en-tête d'une grille coche tous ses éléments,
**Select all** / **Deselect all** dans la barre du bas tous les éléments de tous les personnages), puis :

| | |
|---|---|
| **Retract selected (n)** | Les éléments actifs cochés deviennent d'anciennes connaissances, comme avec **Retract** pour un seul. |
| **Restore selected (n)** | Les anciens éléments cochés redeviennent actifs, à partir de maintenant. |
| **Delete selected (n)** | Supprime définitivement les éléments cochés, après une seule question. |
| **Copy selected (n)** | Copie les éléments cochés, tous personnages confondus, pour les coller chez un autre personnage. |
| **Paste (n)** (dans l'en-tête de chaque personnage) | Ajoute les éléments copiés à ce personnage. Un élément collé compte comme écrit à la main (un élément initial reste initial) et conserve son type, son verrou et son caractère ancien ou non ; un élément que le personnage possède déjà (même type et même texte) est ignoré. Les éléments copiés sont conservés jusqu'à la copie suivante, même après la fermeture de la fenêtre, et peuvent donc être collés chez plusieurs personnages. |

Les nombres sur les boutons indiquent combien d'éléments cochés chacun d'eux modifie. Les cases restent cochées après une modification, ce qui permet de
supprimer ensuite les éléments retirés.

**Export to JSON** (en haut de la fenêtre) télécharge dans un fichier les personnages suivis du livre (noms, alias, éléments avec leur
type, leur état, leur provenance et leur verrou, les personnes qu'ils ont rencontrées) ; rien du traitement n'y figure, le fichier convient donc à n'importe quel livre.
**Import from JSON** lit un tel fichier dans le livre et ne fait qu'ajouter : un personnage dont le livre suit déjà le nom (comme
nom ou comme alias) reçoit les alias, les éléments et les personnes rencontrées qu'il n'a pas encore (un élément ayant le même type et le même texte est
ignoré), les autres deviennent de nouveaux personnages suivis ; un alias qu'un autre personnage possède déjà est laissé de côté. Un élément importé
n'a derrière lui aucune partie de ce livre, un retraitement ne le supprime donc jamais : un élément appris par le modèle compte comme écrit à la main, un ancien
élément reste ancien. Le message affiché après l'importation indique combien de personnages ont été ajoutés ou mis à jour et combien d'éléments ont été ajoutés
ou étaient déjà là.
<a id="what-goes-into-the-prompt"></a>

## Ce qui entre dans le prompt

Pour chaque personnage suivi qui figure parmi les personnages présents, le prompt reçoit un bloc comme celui-ci :

```
What the characters of this scene know. A character acts only on the knowledge listed for it:

Fiora knows: Mara, a courier of the Guild of Lamps and the sister of her friend Nell; she owes the Guild of Lamps forty crowns.
Fiora does not know: that her father is alive, or that Thomas is her father.
Fiora has met: Mara.
Fiora is currently with: Mara, Thomas.
Fiora has never met or heard of anyone else in this story and knows nothing else of its secrets, plans or events.
```

Seuls les éléments actifs sont envoyés. La dernière ligne (la ligne du **monde clos**) est ce qui empêche le modèle de prêter au personnage des connaissances qu'il ne peut pas avoir ; elle porte sur ce que l'histoire raconte (les gens, les lieux, les secrets, les projets, les événements), et non sur ce qu'une personne de ce monde sait de toute façon : un personnage connaît donc toujours sa propre ville. Vous pouvez désactiver cette ligne dans les réglages. Un personnage suivi qui n'est pas présent ne reçoit rien du tout, pas même une ligne disant qu'il ne sait pas.

<a id="who-is-present"></a>

### Qui est présent

Le bloc est construit à partir du champ **Present Characters** de la partie. Ce champ est en texte libre, il est donc lu avec souplesse :

- le texte entre parenthèses ou crochets est ignoré : `Tomáš (tired), Mizuki` désigne Tomáš et Mizuki ;
- les noms sont découpés aux **séparateurs** (par défaut : `,` `;` un saut de ligne, `/`, `|`, `、` `，` `；`) ;
- ce qui suit ` - ` ou `:` est une note et est écarté (`Mara - wounded`) ;
- les majuscules et minuscules, les accents et un *the* initial n'ont pas d'importance ;
- un nom doit correspondre **dans son entier** : *Mara's brother* n'est pas *Mara*. Utilisez les alias quand un personnage est écrit de plusieurs façons. L'idée est qu'une correspondance manquée coûte un bloc, alors qu'une fausse correspondance décrirait un personnage qui n'est pas dans la scène.

Le champ *Point of View* n'est pas lu à part : inscrivez donc aussi le personnage point de vue parmi les personnages présents.

<a id="processing"></a>

## Traitement

Le plugin suit l'histoire. Le **traitement** lit dans l'ordre les parties de la branche active, à partir du **point de départ**, et conserve un **curseur** (la dernière partie qu'il a lue). Sans le modèle, il note qui a rencontré qui : un personnage suivi a rencontré tous les noms qui figurent avec lui dans le champ des personnages présents, et le bloc les énumère. Avec le modèle, il trouve aussi ce que les personnages ont **appris** (voir [Lire ce que les personnages apprennent](#reading-what-the-characters-learn)).

![Le panneau de traitement](../../images/plugin-knowledgetracker-processing.png)

Le panneau en haut de l'onglet indique où en est le traitement. Il se recharge de lui-même quand une nouvelle partie est définitive (après l'annotation et la réécriture automatiques, si le livre en a) ; si vous ajoutez, modifiez ou supprimez des parties d'une autre façon, appuyez sur le bouton **Refresh** (les flèches à côté de la roue dentée) pour relire l'histoire. Il propose :

- **Process now** : lit les parties qui ne sont pas encore traitées.
- **Process next part** : lit uniquement la première partie qui n'est pas encore traitée, une étape à la fois (avec le modèle : une seule requête pour cette partie, quoi qu'indique *Parts per run*). Servez-vous-en pour essayer les réglages ou pour voir ce que le modèle trouve pour une seule partie. La commande `knowledge-process` avec `parts` réglé sur 1 fait de même.
- **Start point** : la partie à laquelle le traitement commence (*Start of the book* par défaut). Les parties qui la précèdent ne sont jamais lues. Le reculer fait relire les parties à partir du nouveau départ, l'avancer laisse en place ce qui a été lu.
- **Processed parts** : les dernières parties lues. Une partie dont le texte **a changé depuis son traitement** (vous l'avez modifiée ou réécrite) est signalée ; rien n'est retraité de lui-même pour autant. Le bouton d'une ligne, **Reprocess from here**, retire ce qui venait de cette partie et des suivantes (les éléments et les rétractations que vous avez écrits à la main restent) et les relit.

Quand vous faites défiler la liste des personnages au-delà de ces boutons, **Process now**, **Process next part** et **Tidy knowledge** sont aussi proposés dans la barre en haut de l'onglet, ce qui vous permet de lancer le traitement sans remonter.

Ce que le plugin fait de lui-même, quand **Process new parts automatically** est activé (il est désactivé par défaut) :

- Avant le début d'une génération, les parties écrites depuis la dernière fois sont traitées, afin que le prompt sache qui a rencontré qui. Une partie en cours de remplacement par un *Regenerate* ou un swipe est laissée de côté. Avec le modèle, la lecture ne fait appel à lui que lorsque **Ask before applying** est désactivé (voir ci-dessous) ; sinon, le plugin note seulement qui a rencontré qui, et la recherche par le modèle se lance depuis l'onglet, car une relecture ne vous est jamais imposée au milieu d'une génération.
- Quand une partie est **régénérée** et que le nouveau texte arrive, ce qui avait été appris de l'ancien texte est retiré.
- Quand vous faites un **swipe** ou passez à une autre branche, le curseur revient à la dernière partie commune aux deux branches.
<a id="reading-what-the-characters-learn"></a>

## Lire ce que les personnages apprennent

Cochez **Read what the characters learn with the model** dans les réglages. **Process now** demande alors au modèle, pour les parties
suivantes de l'histoire, ce que chaque personnage suivi qui y figure a **appris** : ce qu'il a vu, entendu, lu ou ce qu'on lui a dit. Le modèle
indique aussi quels éléments l'histoire **contredit** (*n'a jamais rencontré Thomas* après leur rencontre). La requête contient les parties (avec leur
point de vue et les personnages présents), ce que chaque personnage suivi sait à présent et, selon votre choix, le lorebook ; le modèle
a pour consigne de laisser de côté ce que toute personne de ce monde sait de toute façon (qui est le roi) et ce qui découle du personnage lui-même
(une succube sait qu'elle a une queue), et de ne rien signaler dont il n'est pas sûr. Un personnage suivi qui n'est présent dans
aucune des parties ne fait l'objet d'aucune question.

Chaque passage correspond à une requête envoyée au modèle. Lorsque **Process now** en nécessiterait plus de trois (un long pan de l'histoire
qui n'a pas encore été traité, ou **Parts per run** réglé à une valeur basse), il vous indique d'abord combien de parties et de requêtes cela représente, ainsi que
la quantité approximative de texte qui passe par le modèle, et ne démarre qu'après votre confirmation. Chaque requête contient aussi les
instructions, le lorebook et les connaissances des personnages : le coût réel est donc supérieur à celui du texte seul.

Lorsque **Ask before applying** est désactivé, les changements sont appliqués immédiatement, et chacun est inscrit dans le journal **Applied
automatically** de la section Processing de l'onglet : qui a gagné ou perdu quoi, et à partir de quelle partie. Rien dans le journal n'est
modifiable, mais chaque ligne comporte un bouton **Revert** : un élément ajouté est refusé (il reste sous *Old knowledge*, comme un ajout
refusé lors de la relecture), un élément retiré redevient actif. Une ligne dont vous avez depuis modifié, supprimé ou retiré l'élément
à la main n'est pas touchée. Le journal conserve les 200 derniers changements.

<a id="returning-to-an-earlier-point"></a>

### Revenir à un point antérieur

Avant chaque passage qui modifie les connaissances (un passage lancé depuis l'onglet, avec ou sans relecture, la lecture automatique des nouvelles parties, les
commandes `knowledge-process` et `knowledge-tidy`, un rangement, et une lecture sans le modèle), le suivi crée un **point de contrôle** : l'état
complet de ses personnages tel que le passage l'a trouvé, avec l'endroit jusqu'où il avait lu (*Start of the book* avant le premier passage).
**Checkpoints**, dans le panneau Processing, les énumère, du plus récent au plus ancien : la partie jusqu'à laquelle le suivi avait lu, l'heure, le type de passage
qui a suivi, et combien d'éléments il a ajoutés et retirés. Seuls les points de contrôle dont la partie se trouve sur la branche active sont affichés.

**Return to this point**, sur une ligne, annule ce passage et tout ce qui l'a suivi : les personnages et leurs connaissances, les parties
traitées et le journal des changements automatiques redeviennent ceux du point de contrôle, et le passage suivant relit les parties situées après la sienne, y compris
celles du passage annulé. Vos réglages et le point de départ restent tels qu'ils sont maintenant. Une confirmation vous est d'abord demandée, car tout ce qui a été appris
après le point de contrôle est annulé, ainsi que les changements que vous avez faits à la main depuis ; ce que le suivi contenait est conservé sous forme de point de contrôle
(*before a return to a checkpoint*), vous pouvez donc y revenir. Utilisez cette fonction quand un passage ou une série de passages a mal tourné, ou après avoir
restauré une sauvegarde plus ancienne du livre, si vous voulez que le suivi rattrape son retard à partir d'un point auquel vous vous fiez.

Le suivi conserve les 20 derniers points de contrôle d'un livre, et toujours celui qui précède le passage le plus récent, quel que soit le nombre de requêtes que ce passage
a demandées (un long passage crée un point de contrôle avant chacune de ses requêtes) : cette ligne porte la mention *the latest run starts here*, si bien que le passage entier
peut être annulé même lorsque ses autres points de contrôle ont évincé les plus anciens. Ils sont conservés parmi vos fichiers (*Resources*, regroupés par livre), et non dans le
livre : les sauvegardes et les copies du livre ne les incluent donc pas.

Avec **Ask before applying** désactivé, la nouvelle partie est lue dès qu'elle est définitive : quand la génération est terminée ou, si
l'annotation automatique (et la réécriture) ou une traduction est activée pour le livre, quand celle-ci est achevée, afin que le modèle lise le texte que vous gardez et travaille
pendant que vous le lisez. C'est une étape de [ce qui suit la partie](../books/story-editor.md#what-follows-a-generated-part). La génération suivante trouve alors les connaissances à jour et n'attend pas. Ce qui reste (un passage que vous
avez interrompu, une fenêtre que vous avez fermée) est lu avant la génération suivante, comme auparavant.

Pendant que le modèle travaille, un petit **panneau de progression** flotte au-dessus de la page. Il n'est **pas modal** : vous pouvez continuer à lire et
à modifier l'histoire, et vous pouvez le **faire glisser** par son titre. Le fermer le masque, mais le travail continue (**Cancel** l'arrête).

![Le panneau de progression](../../images/plugin-knowledgetracker-progress.png)

Pendant que le modèle répond, le panneau affiche **What the model is writing** au fur et à mesure : d'abord son raisonnement, puis la réponse, de sorte qu'une
longue attente avec un modèle lent ne se résume pas à une barre vide. Une fois la requête terminée, le même texte reste disponible sous **What the model thought** (un
bloc pour chaque requête du passage, avec ce qu'elle a répondu), même lorsque le modèle n'a **rien** proposé et qu'aucune relecture ne s'ouvre : l'onglet conserve un
bouton **Last run: what the model thought** qui rouvre le panneau, pour que vous puissiez voir pourquoi rien n'a été ajouté.

Quand le modèle a répondu, le panneau le signale et affiche **Review changes** ; le même bouton se trouve dans le panneau de traitement
de l'onglet (*3 changes to review*). **La relecture ne s'ouvre jamais d'elle-même.** Il s'agit d'un tableau des changements, regroupés par
personnage :

![La relecture des changements](../../images/plugin-knowledgetracker-review.png)

Sous le tableau, **What the model thought** (replié au départ) contient le raisonnement que le modèle a tenu avant sa réponse, lorsque le modèle le
transmet : il montre pourquoi un changement a été proposé, ou pourquoi un changement que vous attendiez est absent, ce qui vous permet de juger le changement avant de l'appliquer. Un modèle qui
ne raisonne pas n'y affiche rien.

| | |
|---|---|
| La case à cocher | Indique si le changement est appliqué. Toutes sont cochées au départ ; chaque personnage dispose de **Check all** / **Uncheck all**. |
| **Retract** / **Add** | Un retrait rend un élément ancien (il est conservé, voir [l'onglet](#the-knowledge-tab)). Un ajout est un nouvel élément, *Knows* ou *Does not know*. Le texte et le type d'un ajout peuvent être **modifiés** avant qu'il soit appliqué. |
| La citation | Les mots de la partie qui le montrent, et la partie où ils se trouvent. Une citation introuvable dans cette partie est signalée : le modèle l'a peut-être inventée, vérifiez-la avant d'accepter. |

**Apply** applique les changements cochés et passe à la suite. **Cancel** arrête toute la série et ne change rien : les mêmes parties seront
de nouveau proposées la prochaine fois. Un ajout que vous décochez est **conservé comme connaissance ancienne** avec sa citation (vous pouvez le restaurer) ;
un retrait décoché laisse l'élément tel qu'il est. Ce que le modèle a dit et qui n'a pas pu être utilisé (un personnage sur lequel il n'était pas
interrogé, un élément qui n'existe pas, un changement sans citation, quelque chose que le personnage sait déjà) est énuméré sous *Left out*.
Ce qui a été appliqué reste rattaché à sa partie, de sorte que **Reprocess from here** l'annule à nouveau. Si l'histoire a changé pendant que vous
relisiez (une autre branche, une partie supprimée), les changements ne sont pas appliqués et vous relancez le traitement.

Les parties sont lues par **passages** de **Parts per run** (1 par défaut) ; une partie qui ne tient pas dans le contexte du modèle est
réduite à ce qui y tient. Une série se poursuit, passage après passage, jusqu'à la dernière partie stabilisée ; dans une série qui vous demande votre avis, un passage où
le modèle n'a rien trouvé est sauté sans rien vous demander. Avec **Ask before applying** désactivé, les changements sont appliqués immédiatement et le
panneau tient un journal avec une ligne par passage.

!!!
Le prompt a été testé avec un modèle sur quelques scènes, pas à grande échelle : il empêche les personnages d'apprendre ce qu'ils n'ont pas
perçu, mais vérifiez ce qui est proposé, surtout pour les personnages présents dans une longue scène. La requête est envoyée au modèle
que vous choisissez ci-dessous, avec le coût et les conditions de confidentialité habituels de ce service.
!!!
<a id="tidying-the-knowledge"></a>

## Faire le ménage dans les connaissances

Le modèle note ce que chaque personnage apprend, et sur une longue histoire la liste s'allonge, avec plus de petites choses que vous n'avez envie d'en envoyer au modèle à chaque requête. **Tidy knowledge** (à côté de **Process now**, nécessite le réglage du modèle) demande au modèle de relire ce que sait un personnage, avec les dernières parties traitées de l'histoire comme contexte, puis de

- **abandonner** un élément qui ne vaut pas la peine d'être gardé : une anecdote, un détail d'une scène que tous les présents ont vu (l'histoire le conserve), une chose que des événements ultérieurs ont dépassée, une chose qui dit la même chose qu'un autre élément ;
- **fusionner** plusieurs éléments sur un même sujet en un seul qui garde tous les faits.

Un élément abandonné ou fusionné n'est pas supprimé : il devient *Old knowledge* et peut être restauré. Les changements sont soumis à votre relecture, comme ceux d'une lecture (**Ask before applying** en décide), ou appliqués immédiatement et inscrits au journal avec un bouton **Revert**.

La passe ne peut toucher qu'à ce que le modèle a appris et que vous n'avez pas verrouillé (**lock**). Les éléments initiaux, ceux que vous avez ajoutés ou modifiés à la main, les éléments verrouillés et les anciens ne sont jamais changés (les deux premières sortes et les éléments verrouillés sont montrés au modèle pour qu'il puisse voir ce avec quoi un élément ferait doublon). Un secret qu'aucune partie n'a mentionné depuis longtemps n'est pas une raison de l'abandonner, et le prompt le précise ; en cas de doute, le modèle garde l'élément. Un personnage qui a moins de **Tidy: from this many items** (8) éléments appris par le modèle n'est pas concerné par le ménage, et **Tidy: parts of context** (10) indique combien des dernières parties traitées sont lues.

**Tidy automatically** (un réglage désactivé par défaut) lance le ménage de lui-même à la fin d'une exécution dont les changements sont appliqués sans demander (**Ask before applying** désactivé, donc aussi la lecture automatique des nouvelles parties), une fois que le modèle a lu **Tidy after this many parts** (10) parties depuis le dernier ménage. Ce qu'il change est appliqué et inscrit au journal avec un bouton **Revert**, et le journal de l'exécution le signale. Une exécution que vous relisez ne déclenche jamais de ménage d'elle-même, et un personnage qui a trop peu d'éléments est ignoré sans que le modèle soit sollicité.

La même chose depuis la barre de commandes : `knowledge-tidy` (`ask true` pour obtenir les changements sous forme de liste ; l'onglet ouvert affiche alors le bouton de relecture), et `lock-knowledge` / `unlock-knowledge` avec le personnage et le numéro de l'élément.

<a id="settings"></a>

## Réglages

L'engrenage à côté de *Track a character* :

| Réglage | |
|---|---|
| **In prompt** | Insère le bloc dans le prompt de chaque génération. Le bouton devient vert tant que l'option est active. |
| **Depth** | L'endroit où il est placé, compté en messages depuis la fin du prompt : `0` après les instructions du tour, `1` juste avant elles. Il n'est jamais placé avant le prompt système. |
| **Role** | Détermine s'il est envoyé comme message *System*, *Assistant* ou *User*. |
| **Say that nothing else is known** | La ligne du monde clos. |
| **Give what the characters know to the annotation** | Activé (par défaut) : [Annotate with AI](#annotating-with-what-the-characters-know) reçoit ce que les personnages suivis de la partie savaient au début de celle-ci. |
| **Process new parts automatically** | Voir [Traitement](#processing). |
| **Read what the characters learn with the model** | Le traitement demande au modèle ce que chaque personnage suivi a appris et le propose. Désactivé (par défaut) : le traitement note seulement qui a rencontré qui, ce qui ne coûte rien. |
| **Ask before applying** | Activé (par défaut) : chaque proposition est présentée pour relecture. Désactivé : elle est appliquée immédiatement et inscrite au journal. |
| **Let the model read earlier parts** | Pendant qu'il lit les nouvelles parties, le modèle peut lire la partie dans laquelle un élément a été appris (les éléments indiquent « learned in part 12 »), pour voir si ce qu'il lit le confirme, le répète ou le contredit : un ouï-dire que l'on voit maintenant de ses propres yeux, par exemple. Au maximum 5 lectures d'une partie chacune par requête, le texte d'une longue partie est coupé à ce qui tient dans le contexte, et la relecture montre quelles parties il a lues. Chaque lecture représente un aller-retour de plus avec le modèle, l'option est donc désactivée par défaut. Un modèle qui ne peut pas appeler de fonctions lit la requête comme auparavant. |
| **Parts per run** | Le nombre de parties lues par une requête. Un nombre plus grand coûte moins cher, mais donne une réponse plus longue et une relecture plus difficile. |
| **Tidy automatically**, **Tidy after this many parts** | La passe de ménage se lance d'elle-même à la fin d'une exécution qui applique ses changements sans demander, toutes les tant de parties (10). Désactivé par défaut. |
| **Tidy: parts of context** | Le nombre de dernières parties traitées que lit la passe de ménage (10). |
| **Tidy: from this many items** | Un personnage qui a moins d'éléments appris par le modèle (et non verrouillés) n'est pas concerné par le ménage (8). |
| **Lorebook for the model** | *Entries the parts activate* (par défaut : les entrées qu'une génération utiliserait pour ces parties), *The whole lorebook* (toutes les entrées ; quand cela ne tient pas dans le contexte, les entrées activées sont envoyées et la note le signale) ou *No lorebook*. |
| **Model / Protocol for the extraction** | Vide : le modèle du livre. Un modèle moins cher suffit pour cette tâche, et sur un serveur qui ne conserve qu'un seul cache de prompt, un modèle distinct évite que ce cache soit remplacé. |
| **Separators of this book** | La manière dont le champ des personnages présents est découpé en noms, un séparateur par ligne (un saut de ligne s'écrit `\n`). Un mot tel que `and` sépare entre des espaces, donc *Jack and Jill* reste un seul nom tant que vous ne l'ajoutez pas. |
| **My separators (all books)** | La même chose pour tous vos livres. Les séparateurs propres au livre l'emportent ; en l'absence des uns et des autres, les séparateurs intégrés sont utilisés. |

**Use these settings for new books** (sous les réglages du modèle) enregistre les réglages de ce livre, y compris la lecture avec le modèle, le modèle et le protocole, comme ceux avec lesquels démarre un livre là où le Knowledge Tracker n'a jamais été utilisé ; un nouveau livre lit ainsi avec votre modèle dès sa première exécution. Les séparateurs du livre restent avec lui. **Forget the settings for new books** revient aux réglages intégrés. Les livres qui utilisent déjà le suivi conservent leurs propres réglages.

## Prompts

Le message système de la lecture (**Knowledge extraction prompt**) et celui de la passe de ménage (**Knowledge tidy prompt**) sont des [réglages hérités](../books/prompts.md#inherited-settings) : un livre utilise le sien, sinon celui du dossier le plus proche au-dessus de lui qui en définit un, sinon le vôtre, sinon le texte intégré, qui a été testé avec un vrai modèle.

Définissez-les dans l'onglet *Prompts* du livre, sous *Extension Settings*, dans la boîte de dialogue d'un dossier, ou pour tous vos livres dans *Settings → Extension Settings → Knowledge Tracker* (un champ vide affiche le texte intégré en gris). Conservez le format de réponse JSON du texte intégré : le plugin lit la réponse en s'appuyant dessus. Les instructions pour `read_part` sont ajoutées par le plugin lorsque le modèle peut lire des parties antérieures, votre prompt n'a donc pas besoin de les contenir.
<a id="annotating-with-what-the-characters-know"></a>

## Annoter à partir de ce que savent les personnages

Le bloc ci-dessus empêche le modèle de rendre un personnage omniscient *pendant qu'il écrit*. Les mêmes données aident aussi à repérer les erreurs
qui se sont tout de même glissées dans le texte. Quand un modèle [annote une partie](../books/annotations.md#letting-a-model-annotate) (**Annotate with AI**, une plage de parties,
l'annotation automatique, `/generate-annotation`), le suivi lui indique ce que les personnages suivis de cette partie savaient **au début de la partie**,
et l'éditeur signale un personnage qui dit, pense ou fait ce qu'il ne peut pas savoir : *Fiora salue Thomas par son nom ; d'après les données, elle ne
l'a jamais rencontré.* La note nomme le fait concerné.

- **Les faits sont ceux de la partie, pas de la fin du livre.** Ce qu'un personnage a appris dans une partie ultérieure n'est pas encore connu ; un élément
  qu'une partie ultérieure invalide était encore vrai. Ce que la partie elle-même apporte (ce qui y est appris, qui y est rencontré, ce qui cesse d'y être vrai) est présenté
  à part, afin que la première moitié de la partie ne soit pas vérifiée à l'aune de la seconde.
- **Quels personnages.** Les personnages suivis qui figurent dans les *Present Characters* de la partie, qui en sont le point de vue ou qui sont nommés dans son texte
  (mot entier, majuscules ou minuscules, alias compris).
- **Les éléments qui ne sont des faits à aucun moment** sont écartés : ceux que vous avez invalidés à la main, ceux que le passage de nettoyage a supprimés, ceux que vous avez refusés
  lors d'une révision.
- **Uniquement ce qui est enregistré.** Le modèle est informé que ce que les données ne disent pas n'est pas un fait : il ne signale donc pas un personnage pour une chose dont le
  suivi n'a tout simplement jamais entendu parler. *Say that nothing else is known* ajoute aussi « (nobody else) » à la liste des personnes qu'un personnage a rencontrées.
- Si une partie antérieure à la partie examinée n'a pas été lue par le suivi, les faits le signalent : ce que les personnages y ont appris manque, et
  lancer d'abord **Process now** donne une meilleure révision.
- Les faits coûtent des tokens dans la requête d'annotation, uniquement pour les parties qui comptent un personnage suivi. Vous pouvez les désactiver avec **Give what
  the characters know to the annotation**.

<a id="the-block-as-a-macro"></a>

## Le bloc sous forme de macro

À la place (ou en plus) de l'insertion automatique, vous pouvez placer le bloc vous-même avec la
[macro {%{`{{command::knowledge-tracker-block::<characters>}}`}%}](../templates/macros.md#commands). L'argument est la liste
des personnages de la scène, de sorte qu'un modèle de prompt peut transmettre le champ de la partie :

```
{%{{{command::knowledge-tracker-block::{{presentCharacters}}}}}%}
```

La macro affiche le bloc, que **In prompt** soit activé ou non : désactivez donc cette option quand vous utilisez la macro, sinon le modèle le reçoit
deux fois. La profondeur et le rôle ne s'appliquent pas à la macro (le bloc fait partie du message qui la contient). Elle n'affiche rien quand
aucun des personnages de la liste n'est suivi. La réponse d'une macro de commande est conservée avec la partie à la suite de laquelle la nouvelle partie est écrite :
une deuxième génération à partir de la même partie ne voit donc pas une modification faite entre-temps ; une régénération et un swipe interrogent à nouveau la commande.

<a id="commands"></a>

## Commandes

Pour la [ligne de commande](../commands/index.md) et pour les agents :

| Commande | |
|---|---|
| `knowledge-status` | Les réglages et l'état d'avancement du traitement. |
| `list-tracked-characters`, `add-tracked-character`, `update-tracked-character`, `delete-tracked-character` | Les personnages suivis, désignés par leur nom, un alias ou un numéro. |
| `list-knowledge`, `add-knowledge`, `retract-knowledge`, `restore-knowledge`, `delete-knowledge` | Les éléments d'un personnage, désignés par leur numéro dans `list-knowledge`. |
| `knowledge-process` | Lance le traitement maintenant (`parts` : au maximum ce nombre). Quand le modèle est activé, `ask true` renvoie ce que le modèle a trouvé sous forme de modifications numérotées et les met en attente : rien n'est encore modifié. L'onglet Knowledge, s'il est ouvert, affiche un bouton **changes found by a command** qui ouvre la révision habituelle (Apply / Cancel) ; un agent les applique avec `apply-knowledge-changes`. |
| `apply-knowledge-changes` | Applique les modifications en attente, toutes ou celles dont les numéros sont indiqués (comme **Apply** dans la révision de l'onglet). |
| `knowledge-tidy` | Le passage de nettoyage. Avec `ask true`, il renvoie les modifications sous forme de liste numérotée et les met en attente (l'onglet affiche un bouton pour les réviser ; `apply-knowledge-changes` les applique). |
| `lock-knowledge`, `unlock-knowledge` | Verrouille un élément (personnage, numéro de l'élément) pour que le passage de nettoyage n'y touche pas, ou le déverrouille. |
| `knowledge-reprocess` | Retraite à partir d'une partie (son identifiant ou sa position) ; demande d'abord confirmation. Quand le modèle est activé, la commande ne fait que revenir à l'état antérieur, et `knowledge-process` relit les parties. |
| `knowledge-set-start` | Définit le point de départ ; sans partie indiquée, le début du livre. |
| `knowledge-tracker-block` | Le bloc sous forme de texte, pour la macro. |

La ligne de commande découpe ses arguments aux espaces : mettez une liste de personnages entre guillemets (`/knowledge-tracker-block "Fiora, Mara"`).

<a id="storage"></a>

## Stockage

Tout est enregistré avec le livre (dans ses attributs) et fait donc partie des [sauvegardes du livre](../books/backups.md) et de ses copies. Les
[points de contrôle](#returning-to-an-earlier-point), eux, n'en font pas partie : ce sont des fichiers à vous, liés au livre.
