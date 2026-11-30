---
label: Suivi d'état
order: 29
---

# Suivi d'état

Garde la trace de l'**état** actuel de vos personnages : ce qu'ils portent sur eux, ce qu'ils transportent, l'arme qu'ils ont à portée de main, leurs blessures,
leur humeur, ou tout autre élément que vous définissez. Il inscrit dans le prompt l'état des personnages présents dans la scène. Un modèle oublie
facilement que l'épée a été perdue deux chapitres plus tôt ou que la cape est trempée. Avec le State Tracker, le prompt indique, pour
chaque personnage suivi présent dans la scène, ce qui est vrai à son sujet à ce moment-là.

!!!
C'est vous qui choisissez qui est suivi et ce qui est suivi à son sujet. Seuls les personnages que vous ajoutez à l'onglet sont décrits au modèle,
et uniquement lorsqu'ils figurent parmi les *present characters* de la partie en cours d'écriture. Vous pouvez tenir l'état à jour vous-même, ou laisser un
modèle lire l'histoire et proposer les changements (voir [Suivre l'histoire](#following-the-story)).
!!!

<a id="categories"></a>

## Catégories

Une **catégorie** est un élément que l'on peut suivre au sujet d'un personnage. Chaque catégorie comporte :

- un **nom**, qui est aussi la façon dont le prompt la désigne (*Wearing*, *Weapon at hand*, *Carrying*) ;
- un **type** :
  - **Single value** : une seule valeur courte, qu'une nouvelle valeur remplace (l'arme à portée de main, le lieu).
  - **List** : des entrées ajoutées et retirées une par une (ce qui est transporté, les blessures).
  - **Description** : un texte unique, réécrit dans son ensemble (les vêtements, l'humeur).
- une **instruction for the model** : ce qui relève de la catégorie et ce qui n'en relève pas. Le modèle la lit lorsqu'il suit
  l'histoire.
- **Only what the text says** : si l'option est activée, la valeur ne change que lorsque le texte le dit ; sinon, elle change aussi à la suite de conséquences évidentes (mouillé
  après une baignade).
- **Say "none" when empty** : le prompt indique *none* lorsque le personnage n'a aucune valeur (une arme perdue) au lieu d'omettre la
  catégorie.

<a id="my-categories"></a>

### Mes catégories

Vos propres catégories se trouvent dans **Settings → Extension Settings → State Tracker**. Les livres y copient leurs catégories. Tant que
vous ne les avez pas modifiées, vous disposez de cinq catégories intégrées : *Wearing*, *Weapon at hand*, *Carrying*, *Injuries* et *Mood*. Ajoutez, modifiez et
supprimez des catégories à cet endroit, puis appuyez sur **Save** dans l'écran Settings. **Reset to the built-in categories** rétablit les
cinq catégories intégrées.

<a id="the-categories-of-a-book"></a>

### Les catégories d'un livre

Un livre conserve sa **propre copie** de chaque catégorie qu'il utilise : une sauvegarde ou une exportation du livre contient donc tout, et la suppression
d'une de vos catégories n'abîme jamais un livre. Le bouton **Categories of this book** de l'onglet State en donne la liste :

- **Add from my categories** copie une de vos catégories dans le livre.
- **New category for this book** crée une catégorie qui n'existe que dans ce livre (la cargaison d'un navire, une affinité magique). Une telle
  catégorie porte la mention *Only in this book*. **Save to my categories** l'ajoute à vos catégories, pour que d'autres livres puissent aussi l'utiliser.
- Une copie qui n'est plus identique à votre catégorie porte la mention *Differs from your category*. **Update from my categories**
  reprend votre version. Rien n'est mis à jour sans vous, car une instruction modifiée change ce que fait le modèle.
- La modification d'une catégorie ne la change que dans ce livre. Son type ne peut pas être changé tant que des personnages ont des valeurs pour elle.
- La suppression d'une catégorie du livre supprime les valeurs de tous les personnages pour celle-ci.

<a id="the-state-tab"></a>

## L'onglet State

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **State**. Tout est enregistré dans le livre à mesure que vous
faites des modifications.

![L'onglet State avec un personnage suivi](../../images/plugin-statetracker.png)

![L'historique d'une valeur](../../images/plugin-statetracker-history.png)

**Track a character** demande un **name**, éventuellement des **aliases** (les autres noms sous lesquels le personnage est écrit dans le
champ *Present Characters* d'une partie, séparés par des virgules), et les **tracked categories**. La liste propose les catégories du
livre et les vôtres ; choisir l'une des vôtres la copie dans le livre. Un cheval peut ne suivre que *Injuries* tandis que l'héroïne
suit tout.

**Import from the Character Tracker** (l'icône de personne à côté de **Track a character**) commence à suivre des personnages du
[Character Tracker](character-tracker.md) du même livre. La fenêtre liste les personnages que le livre ne suit pas encore (ni comme nom
ni comme alias) avec leurs accroches, tous cochés ; décochez ceux que vous voulez laisser de côté, vérifiez les **tracked categories** que reçoit chaque
personnage importé (celles du livre et les vôtres, comme ci-dessus) et appuyez sur **Import**. Seuls les noms sont repris ; un personnage peut
recevoir d'autres catégories par la suite avec le crayon.

Chaque personnage suivi a une fiche, fermée au départ : ouvrez-la avec la flèche de la fiche pour voir ses catégories, chacune avec
sa ou ses valeurs actuelles :

- **+** définit la valeur d'une catégorie à valeur unique ou de description (la valeur actuelle passe dans l'historique) ou ajoute une entrée à une liste.
- Le crayon modifie une valeur, la croix la **retire** : elle n'est plus vraie, elle passe donc dans l'historique et n'est pas envoyée au modèle.
- Le cadenas marque une valeur comme **locked** (une cicatrice, l'épée de famille). Le [rangement](#tidying-the-state) ne touche pas aux valeurs verrouillées ;
  l'histoire peut toujours les changer.
- **History** affiche les anciennes valeurs de la catégorie avec la raison pour laquelle elles ont pris fin (*replaced*, *removed* ou *tidied*) et, lorsque c'est le modèle
  qui y a mis fin, la partie dans laquelle il l'a lu. **Restore** rend à nouveau actuelle une ancienne
  valeur (pour une catégorie à valeur unique ou de description, la valeur actuelle passe à sa place dans l'historique). Delete supprime une
  valeur définitivement.

Le crayon du personnage modifie son nom, ses alias et ses catégories. Décocher une catégorie la masque mais conserve ses valeurs ; la cocher
à nouveau les fait réapparaître. La corbeille arrête le suivi du personnage et supprime tout son état.
<a id="following-the-story"></a>

## Suivre l'histoire

Le panneau **Processing**, en haut de l'onglet State, permet à un modèle de lire l'histoire et de déterminer ce qui a changé : une cape trempée
dans la rivière, une lanterne confiée à quelqu'un d'autre, une épée dégainée, une lettre perdue. Il lit dans l'ordre les parties de la branche active,
à partir du **Start point** (par défaut le début du livre ; les parties qui le précèdent ne sont jamais lues), et retient jusqu'où il est allé.

![Les réglages du traitement](../../images/plugin-statetracker-settings.png)

![La relecture des changements proposés](../../images/plugin-statetracker-review.png)

- **Process now** lit les parties qui n'ont pas encore été traitées, **Process next part** seulement la suivante. Pour une longue série, l'application indique
  d'abord combien de requêtes seront nécessaires et demande confirmation. Lorsque vous faites défiler la liste des personnages au-delà de ces boutons, **Process now**,
  **Process next part** et **Tidy the state** sont aussi proposés dans la barre en haut de l'onglet.
- Le modèle reçoit les personnages suivis qui sont présents dans les parties, avec leurs catégories, la consigne de chacune et les
  valeurs actuelles, et répond avec les changements. Chaque changement doit s'appuyer sur une citation de la partie. Les changements qui ne conviennent pas (une catégorie que le
  personnage ne suit pas, une valeur qu'il a déjà, une citation tirée d'une partie qui n'existe pas) sont écartés.
- Un panneau montre la progression et ce que le modèle écrit au fur et à mesure ; vous pouvez continuer à lire et à écrire. Avec **Ask before
  applying** activé (par défaut), le traitement vous attend : **Review changes** montre les changements par personnage, avec la valeur qui prend fin
  barrée et la nouvelle valeur, que vous pouvez corriger, ainsi que la citation. Décochez ce qui est faux et appuyez sur **Apply** ; **Cancel**
  laisse tout en l'état, et les mêmes parties seront à nouveau proposées la prochaine fois.
- Une valeur lue par le modèle indique la partie dont elle provient. **Processed parts** liste les parties qui ont été lues ; **Reprocess from
  here** annule tout ce qui a été lu à partir de cette partie et des suivantes (les valeurs que vous avez écrites ou corrigées restent) et les relit.
  Faites-le après avoir réécrit une partie antérieure. Une partie régénérée, un swipe ou une autre branche annulent d'eux-mêmes ce qui provenait des parties qui
  ne sont plus là.

<a id="the-story-clock"></a>

### L'horloge de l'histoire

Avec **Story clock** activé (dans les réglages, désactivé par défaut), le modèle suit aussi le temps de l'histoire. Dans la même requête
que pour l'état, il rapporte pour chaque partie ce qu'elle dit du temps : *le lendemain matin*, *trois jours plus tard*, *cette nuit-là*,
*le quarantième jour depuis ton réveil*, *le vingt avril*, un vague *les semaines se confondaient* (signalé comme approximatif), ou
bien un retour en arrière, un souvenir ou un rêve du passé, qui ne fait pas avancer l'horloge et ne change rien à l'état. Le modèle ne
compte pas : c'est le plugin qui additionne les jours.

![L'horloge de l'histoire dans les réglages du traitement](../../images/plugin-statetracker-clock.png)

![Corriger à la main le temps d'une partie](../../images/plugin-statetracker-clock-dialog.png)

- **Day 1 is the day of** nomme l'événement à partir duquel les jours sont comptés (*the awakening*) : le temps s'affiche alors *Day 14 after the
  awakening, evening*. **Day at the start point**, **Time of day** et **Date at the start point** donnent le temps qui précède la première
  partie lue ; avec une date, l'horloge compte aussi les dates (*20 April 1453*).
- Le panneau Processing montre maintenant le **story time**, et chaque partie traitée montre le temps qu'il est après elle. Un jour ou une date énoncés
  remplacent une estimation antérieure. Une partie qui ne fait que ramener le moment de la journée à un moment plus tôt (du soir à *elle s'éveilla aux
  premières lueurs*) fait passer l'horloge au jour suivant.
- Le bouton d'horloge d'une partie (ou de la ligne du temps de l'histoire, pour la dernière partie) **règle le temps à la main** : un point fixe (jour, moment
  de la journée, date) qu'une nouvelle lecture de la partie ne remplace pas et à partir duquel l'horloge continue de compter. **Remove the fixed point**, dans la
  même boîte de dialogue, permet à la lecture du modèle de compter à nouveau.
- Lors de la relecture, le temps vient en premier, sous **Story time**, avec la citation de chaque partie ; décochez ce qui est faux.
- Le bloc du prompt commence par le temps (*Story time: day 14 after the awakening, evening.*), même quand aucun personnage suivi n'est
  dans la scène.
- Une valeur retient le jour de l'histoire où elle a été définie (*day 4*). Le rangement voit depuis combien de temps (*une tasse de thé, définie il y a 9 jours*)
  et abandonne ce qui a eu le temps de s'estomper.
- Avec l'horloge activée, chaque partie est envoyée au modèle, y compris celles sans personnage suivi, car n'importe quelle partie peut faire avancer le temps.
- Un retraitement, une régénération ou une autre branche annulent ce qui a été lu dans les parties disparues, comme pour l'état ; les points fixes
  que vous avez définis restent.

<a id="the-log-of-automatic-changes"></a>

### Le journal des changements automatiques

Ce qui est appliqué sans relecture (un traitement avec **Ask before applying** désactivé, le rangement automatique, une commande sans `ask`) est
inscrit dans **Applied automatically**, dans le panneau Processing : qui, quelle catégorie, à partir de quelle partie (ou *tidied*) et ce qui
a changé (*+ lanterne*, *− corde*, *épée courte → hache*). Rien dans le journal n'est modifiable, mais chaque ligne dispose d'un bouton **Revert**.
Il agit comme si vous aviez décoché le changement lors de la relecture : la valeur créée par le changement est supprimée et la valeur à laquelle il avait mis fin redevient
actuelle. Une ligne est laissée telle quelle lorsque vous avez depuis modifié la valeur à la main (modifiée, retirée, restaurée ou supprimée, ou donné une autre valeur à une
catégorie à valeur unique). Le journal conserve les 200 derniers changements.

![Le journal des changements automatiques](../../images/plugin-statetracker-log.png)

<a id="returning-to-an-earlier-point"></a>

### Revenir à un point antérieur

Avant chaque traitement qui applique des changements (un traitement depuis l'onglet avec ou sans relecture, la lecture automatique des nouvelles parties, les
commandes, un rangement), le suivi prend un **point de contrôle** : l'état complet de ses personnages tel que le traitement l'a trouvé, avec l'horloge
de l'histoire et l'endroit jusqu'où il avait lu (*Start of the book* avant le premier traitement). **Checkpoints**, dans le panneau Processing, les
liste, les plus récents en premier : la partie jusqu'où le suivi avait lu, l'heure, le type de traitement qui a suivi et le nombre de changements qu'il a appliqués.
Seuls les points de contrôle dont la partie se trouve sur la branche active sont listés.

![Un changement annulé](../../images/plugin-statetracker-reverted.png)

**Return to this point**, sur une ligne, annule ce traitement et tout ce qui l'a suivi : les valeurs des personnages (actuelles et passées),
les repères de l'horloge de l'histoire, les parties traitées et le journal des changements automatiques redeviennent ceux du point de contrôle, et le traitement suivant
relit les parties situées après la sienne, y compris celles du traitement annulé. Ce que le suivi contenait est conservé comme point de contrôle
(*before a return to a checkpoint*), de sorte que vous pouvez y revenir. Vos réglages, le point de départ, les réglages de l'horloge et les catégories du livre restent
tels qu'ils sont maintenant (une catégorie que vous avez supprimée depuis réapparaît lorsque les valeurs du point de contrôle l'utilisent). Une confirmation est demandée, car
tout ce qui a été lu après le point de contrôle est annulé, y compris les changements que vous avez faits à la main depuis. Utilisez cette fonction lorsqu'une série de traitements a mal
tourné, ou après avoir restauré une sauvegarde plus ancienne du livre, quand vous voulez que le suivi rattrape son retard à partir d'un point en lequel vous avez confiance.

Le suivi conserve les 20 derniers points de contrôle d'un livre, et toujours celui qui précède le dernier traitement, quel que soit le nombre de requêtes que ce
traitement a demandées (un long traitement prend un point de contrôle avant chacune de ses requêtes) : cette ligne indique *the latest run starts here*, de sorte que le traitement entier
peut être annulé même quand ses autres points de contrôle ont chassé les plus anciens. Ils sont conservés parmi vos fichiers (*Resources*, regroupés par livre), et non dans le
livre : les sauvegardes et les copies du livre ne les incluent donc pas.

<a id="tidying-the-state"></a>

### Mettre de l'ordre dans l'état

Certains états s'estompent sans que l'histoire le dise : une humeur, des vêtements mouillés, un essoufflement, une tasse encore tenue longtemps après le repas.
**Tidy the state**, dans le panneau Processing, interroge le modèle à leur sujet. Il lit les dernières parties traitées avec les valeurs actuelles
des personnages suivis présents dans ces parties, et pour chaque valeur il peut :

![La relecture d'un rangement](../../images/plugin-statetracker-tidy-review.png)

- l'**abandonner** : elle n'est plus vraie ou ne vaut plus la peine d'être conservée ;
- la **mettre à jour** : les parties montrent qu'elle a évolué (la colère s'est changée en soulagement) ;
- **fusionner** les entrées d'une liste qui désignent la même chose (*corde* et *rouleau de corde*).

Les valeurs qu'il ne mentionne pas restent telles quelles, tout comme les valeurs verrouillées. Chaque changement est accompagné d'une raison. Une valeur écrite par le rangement (mise à jour ou fusion) porte la mention *by the tidy* avec la dernière partie qu'il a lue, puisque l'histoire ne l'a pas énoncée ; si vous la modifiez, elle devient la vôtre. Vous le relisez comme n'importe quel
autre traitement (ou il est appliqué immédiatement lorsque **Ask before applying** est désactivé). Une valeur à laquelle le rangement met fin passe dans l'historique avec la mention
*tidied*, et **Reprocess from here** sur la dernière partie lue avant le rangement l'annule. Les personnages absents des
dernières parties ne sont pas touchés : une corde portée par quelqu'un qui n'est pas apparu depuis vingt chapitres reste donc.

Avec **Tidy automatically** activé (par défaut), le rangement se lance aussi de lui-même à la fin d'un traitement qui applique ses changements sans
demander, dès que **Tidy after this many parts** parties (10 par défaut) ont été lues depuis le dernier rangement. Un traitement que vous relisez ne
déclenche jamais de rangement, pour qu'une seconde relecture ne vous soit pas imposée.

Dans les réglages (l'engrenage) :

- **Process new parts automatically** : lorsqu'une partie est définitive, le modèle la lit (au plus tard avant la génération suivante).
  Avec **Ask before applying** activé, elle n'est lue que lorsque vous appuyez sur **Process now** : une relecture ne vous est jamais imposée au beau milieu
  de l'écriture.
- **Ask before applying** : désactivé, les changements sont appliqués immédiatement et inscrits dans le journal (voir ci-dessous).
- **Parts per run** : le nombre de parties lues par une requête.
- **Tidy automatically** et **Tidy after this many parts** : voir [Mettre de l'ordre dans l'état](#tidying-the-state). Le rangement lit aussi
  ce même nombre de dernières parties traitées.
- **Lorebook for the model** : les entrées que les parties activent (par défaut), le lorebook entier, ou aucune.
- **Model for the extraction** et **Protocol for the extraction** : vide signifie le modèle du livre.
- **Use these settings for new books** enregistre les réglages de ce livre (modèle et protocole compris, les séparateurs
  restent avec le livre) comme ceux avec lesquels démarre un livre où le State Tracker n'a jamais été utilisé. **Forget the settings for new
  books** revient aux réglages intégrés. Les livres qui utilisent déjà le suivi gardent leurs propres réglages.
## Prompts

Le message système de la lecture (**State extraction prompt**) et celui du rangement (**State tidy prompt**) sont des
[réglages hérités](../books/prompts.md#inherited-settings) : un livre utilise le sien, sinon celui du dossier le plus proche au-dessus de lui qui en définit un,
sinon le vôtre, sinon le texte intégré dans la langue de vos prompts (la version anglaise a été testée avec un vrai modèle).

Définissez-les dans l'onglet *Prompts* du livre, sous *Extension Settings*, dans la boîte de dialogue d'un dossier, ou pour tous vos livres dans
*Settings → Extension Settings → State Tracker* (un champ vide affiche le texte intégré en gris). Conservez le format de réponse JSON du
texte intégré : c'est grâce à lui que le plugin lit la réponse. Les règles de l'[horloge de l'histoire](#the-story-clock) sont ajoutées par le plugin après
le prompt d'extraction lorsque le livre suit le temps ; votre prompt n'a donc pas besoin de les contenir.

<a id="in-the-prompt"></a>

## Dans le prompt

Le bouton en forme d'engrenage contient les réglages du livre :

- **In prompt** insère l'état des personnages suivis de la scène dans le prompt de chaque génération (l'engrenage devient
  vert tant que cette option est activée).
- **Depth** et **Role** indiquent où il se place, comme pour la note de l'auteur : *Depth* est le nombre de messages qui le suivent (0 après les
  instructions du tour, 1 juste avant elles).
- **Name separators** indique comment le champ *Present Characters* est découpé (par défaut `,` `;` `/` `|` et les sauts de ligne). Les notes entre
  crochets ou parenthèses sont ignorées, de sorte que `Mara (asleep), Fiora` trouve les deux.

Le prompt reçoit les personnages de la scène qui ont quelque chose à dire :

```
The current state of the characters of this scene. Keep to it; it changes only when the story changes it:

Fiora:
- Wearing: torn green cloak, leather boots
- Weapon at hand: none
- Carrying: rope; lantern
```

Vous pouvez placer le même texte n'importe où dans un modèle avec la macro
{%{`{{command::state-tracker-block::{{presentCharacters}}}}`}%} (toute liste de noms convient comme argument). La macro affiche
l'état, que **In prompt** soit activé ou non ; désactivez donc cette option quand vous utilisez la macro, sinon le modèle reçoit l'état deux fois.

<a id="commands"></a>

## Commandes

Pour la barre de commandes et pour les agents :

| Commande | Ce qu'elle fait |
|---|---|
| `state-status` | Les réglages, les catégories du livre et celles des vôtres dont il n'a pas de copie. |
| `list-state-characters` | Les personnages suivis avec leurs catégories. |
| `track-state-character` | Commence à suivre un personnage : nom, alias, catégories désignées par leur nom. |
| `stop-tracking-state-character` | Cesse de suivre un personnage et supprime son état (demande d'abord confirmation). |
| `list-character-state` | Les valeurs d'un personnage, actuelles et passées, numérotées. |
| `set-character-state` | Définit une valeur : personnage, catégorie, texte. |
| `remove-character-state` | Retire une valeur d'après son numéro : elle passe dans l'historique. |
| `state-tracker-block` | Le texte destiné au prompt pour une liste de personnages (la macro). |
| `state-process` | Laisse le modèle lire les parties suivantes et applique les changements ; avec `ask true`, il les renvoie numérotés à la place. |
| `apply-state-changes` | Applique les changements renvoyés par `state-process` ou `state-tidy`, tous ou ceux dont les numéros sont indiqués. |
| `set-story-time` | Définit à la main le moment de l'histoire après une partie traitée (jour, moment de la journée, date) ; sans aucun d'eux, retire le point fixe. |
| `state-tidy` | Laisse le modèle abandonner, mettre à jour ou fusionner les valeurs qui se sont estompées ; avec `ask true`, il renvoie les changements numérotés à la place. |
| `state-reprocess` | Annule ce qui a été lu à partir d'une partie, ainsi que des suivantes (demande d'abord confirmation). |
| `state-set-start` | Définit la partie où commence la lecture. |
