---
label: Suivi des personnages
order: 19
---

# Suivi des personnages

La distribution de votre livre dans la barre latérale : une liste de personnages avec une accroche, une note, une icône et une couleur, les relations entre eux, et une carte de ces relations. Un modèle peut tenir les relations à jour à partir du texte de l'histoire.

<a id="the-characters-tab"></a>

## L'onglet Personnages

La barre latérale gauche de l'[éditeur d'histoire](../books/story-editor.md) reçoit un onglet **Personnages** à côté de *Plan*. Au-dessus de la liste se trouve une ligne de boutons : **Ajouter** (un nouveau personnage), un menu pour l'import d'entrées de lore, la **Carte des relations**, un bouton en forme de bulle de dialogue pour le prompt et un engrenage pour les réglages du [suivi de l'histoire](#following-the-story) (passez la souris dessus pour voir les noms). En dessous, **Relations tirées de l'histoire** indique jusqu'où l'histoire a été lue pour établir les relations ; cliquez dessus pour ouvrir le panneau. Il apparaît dès que le livre compte au moins deux personnages.

Le bouton en forme de bulle de dialogue ouvre une fenêtre contextuelle avec **Dans le prompt**, **Profondeur** et un rôle, comme la [Note de l'auteur](authors-note.md) ; le bouton est vert tant que les personnages sont dans le prompt. Lorsque *Dans le prompt* est coché, chaque génération reçoit les personnages sous forme de message : une ligne avec le nom, l'accroche entre parenthèses et la note de chaque personnage, puis une liste des relations (`Mara -> Tomas: employs`, `<->` lorsqu'elle va dans les deux sens). La *Profondeur* est le nombre de messages qui suivent celui-ci (`0` tout à la fin, après vos instructions, `1` juste avant elles) et le rôle est *Système*, *Assistant* ou *Utilisateur*. Le texte puise ses tokens dans la place réservée à l'histoire. Rien n'est inséré tant que le livre n'a pas de personnages. Les réglages sont enregistrés avec le livre.

Le bouton en forme de baguette entre les deux propose les entrées de menu **Importer des entrées de lore comme personnages** et **Import characters from lore with AI**, voir [ci-dessous](#importing-characters-from-the-lorebook).

La liste est classée par nom. Chaque personnage a sa propre couleur et affiche son **nom** avec l'**accroche** en dessous, en plus petits caractères (deux lignes au maximum). Les boutons d'un personnage :

| Bouton | |
|---|---|
| chevron | Déploie le personnage pour afficher son **icône** et sa **note**. |
| crayon | Ouvre le personnage dans la boîte de dialogue. |
| corbeille | Supprime le personnage et toutes ses relations, après confirmation. |

Les personnages sont enregistrés avec le livre dès que vous les modifiez ; ils sont donc inclus dans ses sauvegardes.

![L'onglet Personnages](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Choisir les personnages d'un tour

Le formulaire de [nouveau tour](../books/story-editor.md) comporte les champs **Personnage du point de vue** et **Personnages présents**. Ils restent en texte libre, mais chacun a, à son extrémité, un bouton avec une icône de personne qui liste les personnages du livre, classés par nom. Un nom choisi dans la liste du **Personnage du point de vue** remplace le contenu du champ ; un nom choisi dans la liste des **Personnages présents** est ajouté à la fin, après une virgule, sauf s'il y figure déjà. La liste est lue à l'ouverture : un personnage ajouté à l'instant y figure donc. Vous pouvez toujours saisir n'importe quel nom, et un nom présent dans le champ n'a pas besoin d'être un personnage du livre.

<a id="the-character-dialog"></a>

## La boîte de dialogue du personnage

**Ajouter** (le bouton avec le plus ; son infobulle indique *Ajouter un nouveau personnage*) et le crayon ouvrent la même boîte de dialogue :

| Champ | |
|---|---|
| **Nom** | Obligatoire. |
| **Accroche** | Quelques mots sur le personnage, affichés dans la liste et dans la carte. |
| **Note** | Tout ce dont vous voulez vous souvenir. |
| **Icône** | Importez un fichier PNG, JPEG ou GIF. Il est réduit à 200 x 200 pixels au maximum, en conservant les proportions. |
| **Couleur** | Arrière-plan du personnage dans la liste et dans la carte. |

Les champs sont appliqués avec **Enregistrer**.

![Un personnage avec ses relations](../../images/plugin-charactertracker-dialog.png)

Si vous appuyez sur **Annuler** (ou sur Esc) alors que des modifications ne sont pas enregistrées, y compris une relation renseignée mais pas encore ajoutée, on vous demande si vous voulez les abandonner.

![La question posée lorsqu'on annule un personnage dont les modifications ne sont pas enregistrées](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Relations

Lorsque vous ouvrez un personnage existant, la boîte de dialogue liste aussi ses relations : celles vers lesquelles le personnage pointe (`→`), celles qui pointent vers lui (`←`) et les relations unidirectionnelles (`↔`), chacune avec un nom et une accroche. Une relation que le modèle a lue dans l'histoire affiche aussi le passage dont elle provient.

| Bouton | |
|---|---|
| cadenas | Verrouille la relation : le [nettoyage](#tidying-the-relationships) n'y touche pas. |
| crayon | Corrige le nom, l'accroche ou le sens. Ce que vous corrigez vous appartient : relire le passage ne le reprend pas. |
| × | N'est plus vraie : la relation passe dans l'historique, hors de la carte et du prompt. |

L'**Historique** liste les relations qui ont été remplacées, supprimées ou nettoyées, avec le passage de l'histoire où elles ont pris fin. La flèche en rend une de nouveau active, la corbeille la supprime définitivement.

Pour en ajouter une, recherchez l'autre personnage, choisissez le **Sens** (*ce personnage → autre*, *autre → ce personnage* ou *dans les deux sens*), saisissez un **Nom** (par ex. *emploie*, *amis*) et, si vous le souhaitez, une **Accroche**, puis appuyez sur **Add relationship** (le bouton se trouve au-dessus de ces champs). Les relations sont enregistrées immédiatement. Un nouveau personnage peut recevoir des relations une fois qu'il a été enregistré.
<a id="following-the-story"></a>

## Suivre l'histoire

Le panneau **Relations tirées de l'histoire** permet à un modèle de lire l'histoire et de déterminer ce qui a changé entre les personnages :
des inconnus devenus amis, des fiançailles rompues, un nouvel employeur, une confiance devenue soupçon. Il lit les parties
de la branche active dans l'ordre, à partir du **Start point** (le début du livre par défaut ; les parties qui le précèdent ne sont jamais lues), et
retient jusqu'où il est allé.

- **Process now** lit les parties qui ne sont pas encore traitées, **Process next part** seulement la suivante. Pour une longue série, il demande d'abord combien de
  requêtes seront nécessaires. **Mettre à jour depuis l'histoire** dans la [carte des relations](#the-relationship-map) fait la même chose que *Process now*, et
  la carte montre les changements au fur et à mesure qu'ils sont appliqués.
- Le modèle reçoit tous les personnages du livre avec leurs accroches, les relations actuelles et les parties, et répond en indiquant ce qu'il faut ajouter,
  modifier ou terminer. Seuls les personnages de la liste ont des relations : ajoutez d'abord un personnage lorsque l'histoire en introduit un nouveau. Chaque modification exige
  une citation de la partie. Les modifications qui ne conviennent pas (un personnage inconnu, une relation qui existe déjà) sont écartées. Les parties où
  aucun personnage de la liste n'est mentionné ne sont pas envoyées.
- Il cherche ce qui dure (famille, amour, amitié, inimitié, travail, rang, dettes, promesses, confiance), pas une dispute ni une humeur.
- Un panneau montre la progression et ce que le modèle écrit au fur et à mesure ; vous pouvez continuer à lire et à écrire. Avec **Ask before applying** activé (le
  réglage par défaut), l'exécution vous attend : **Examiner les modifications** affiche les changements pour chaque paire de personnages, avec la relation qui prend fin barrée, le nouveau nom et la nouvelle accroche, que vous pouvez corriger, ainsi que la citation.
  Décochez ce qui est faux et appuyez sur **Appliquer** ; **Annuler** laisse tout
  comme avant, et les mêmes parties sont proposées de nouveau la fois suivante.
- Une relation qui change n'est pas écrasée : l'ancienne, même si c'est vous qui l'aviez écrite, va dans l'**Historique** de la boîte de dialogue de ses personnages,
  où vous pouvez la restaurer.
- **Processed parts** liste les parties qui ont été lues ; **Reprocess from here** annule tout ce qui a été lu à partir de cette partie et dans les suivantes
  (les relations que vous avez écrites ou corrigées restent) et les relit. Faites-le après avoir réécrit une partie antérieure. Une partie régénérée, un swipe ou
  une autre branche reprennent d'eux-mêmes ce qui venait des parties qui n'existent plus, et rétablissent ce que ces parties avaient terminé.

<a id="the-log-of-automatic-changes"></a>

### Le journal des modifications automatiques

Ce qui est appliqué sans examen (une exécution avec **Ask before applying** désactivé, le rangement automatique, une commande sans `ask`) est écrit dans
**Applied automatically** dans le panneau : quels personnages, à partir de quelle partie (ou *rangé*) et ce qui a changé (*amis → rivaux*). **Revert**
annule une modification comme si vous l'aviez décochée lors de l'examen. Une ligne est laissée telle quelle si vous avez modifié la relation à la main depuis.

<a id="returning-to-an-earlier-point"></a>

### Revenir à un point antérieur

Avant chaque exécution qui applique des modifications, le plugin prend un **point de contrôle** des relations et de l'endroit jusqu'où il avait lu.
**Points de contrôle** dans le panneau liste ceux de la branche active, du plus récent au plus ancien. **Return to this point** annule cette exécution et tout ce qui la suit,
y compris les modifications que vous avez faites à la main aux relations depuis ; ce que vous aviez est conservé comme point de contrôle. Les personnages eux-mêmes et les
réglages restent tels qu'ils sont maintenant. Les 20 derniers points de contrôle d'un livre sont conservés parmi vos fichiers (*Ressources*), pas dans le livre, si bien que les sauvegardes et les
copies du livre ne les incluent pas.

<a id="tidying-the-relationships"></a>

### Ranger les relations

La carte se remplit partie après partie : elle peut donc dire deux fois la même chose ou garder ce que l'histoire a dépassé. **Ranger les relations** interroge le
modèle sur les relations des personnages mentionnés dans les dernières parties traitées. Il peut **supprimer** une relation qui est terminée ou qui n'a jamais été une
relation, **mettre à jour** une relation qui a évolué ou dont la formulation est mauvaise, et **fusionner** celles des deux mêmes personnages qui disent la même chose. Chaque
modification est accompagnée d'une raison et fait l'objet d'un examen comme toutes les autres. Les relations verrouillées restent, de même que celles des personnages qui ne figurent pas dans les dernières
parties. Ce que le rangement termine va dans l'historique avec la mention *rangé* ; une relation qu'il écrit est marquée *par le rangement*.

<a id="settings"></a>

### Réglages

L'engrenage donne accès aux réglages du livre :

- **Process new parts automatically** (désactivé par défaut) : lorsqu'une partie est définitive, le modèle la lit (au plus tard avant la génération suivante), comme
  une étape de [ce qui suit la partie](../books/story-editor.md#what-follows-a-generated-part). Avec **Ask before applying** activé, l'histoire n'est lue
  que lorsque vous appuyez sur **Process now** : un examen ne vous est jamais imposé en plein milieu de l'écriture. Désactivez donc *Ask before applying* pour que
  la carte se tienne à jour toute seule.
- **Ask before applying** : désactivé, les modifications sont appliquées immédiatement et inscrites dans le journal.
- **Parts per run** : le nombre de parties lues par une requête.
- **Tidy automatically** et **Tidy after this many parts** : le rangement s'exécute aussi tout seul à la fin d'une exécution qui applique ses modifications sans
  demander, une fois qu'autant de parties ont été lues depuis le dernier. Il lit ce même nombre des dernières parties.
- **Lorebook for the model** : les entrées que les parties activent (par défaut), le lorebook entier, ou aucun.
- **Model for the extraction** et **Protocol for the extraction** : vide signifie le modèle du livre.
- **Use these settings for new books** les enregistre comme ceux avec lesquels démarre un livre où le Character Tracker n'a jamais été utilisé ; **Forget the
  settings for new books** revient à ceux d'origine. Les livres qui ont des personnages gardent leurs propres réglages.

### Prompts

Les messages système de la lecture (**Prompt des relations**) et du rangement (**Prompt du rangement des relations**) sont des
[réglages hérités](../books/prompts.md#inherited-settings) : un livre utilise le sien, sinon celui du dossier le plus proche au-dessus de lui qui en définit un, sinon le vôtre,
sinon le texte d'origine dans la langue de vos prompts. Définissez-les dans l'onglet *Prompts* du livre, sous *Paramètres des extensions*, dans la boîte de dialogue d'un dossier,
ou pour tous vos livres dans *Settings → Paramètres des extensions → Character Tracker*. Conservez le format de réponse JSON du texte d'origine : le plugin lit
la réponse d'après ce format.
<a id="importing-characters-from-the-lorebook"></a>

## Importer des personnages depuis le lorebook

Si vos personnages sont déjà dans le lorebook, le menu baguette les crée pour vous. **Import lore entries as
characters** ouvre une boîte de dialogue avec les entrées du lorebook du livre et de tous ses sous-lorebooks, triées selon leur
*ordre*. Chacune affiche son nom et une case à cocher, ainsi qu'une icône **i** qui montre le contenu de l'entrée dans une fenêtre contextuelle, pour un coup d'œil rapide
avant de décider ; la case à cocher de l'en-tête de la liste les coche ou les décoche toutes. **Importer** crée un personnage
avec le nom de chaque entrée cochée (la accroche, la note, l'icône et la couleur restent vides pour que vous les remplissiez), **Fermer** quitte
sans rien importer.

Les entrées ne sont pas comparées aux personnages que vous avez déjà : importer deux fois la même entrée crée deux personnages.

![Importer des personnages depuis le lorebook](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Avec un modèle

**Importer les personnages du lore avec l'IA** permet à un modèle de lire le lorebook et d'écrire les personnages à votre place : leur nom,
leur accroche, leur note et une couleur qui leur convient, et, si vous le souhaitez, les relations entre eux. Il lit chaque entrée du lorebook
du livre et de ses sous-lorebooks, y compris les entrées sur des lieux ou des événements, car un personnage peut n'être mentionné
que dans l'entrée d'autre chose.

| Champ | |
|---|---|
| modèle | Le modèle et le protocole à utiliser ; au départ, celui du livre (votre modèle par défaut quand le livre n'en a pas). |
| **Importer aussi les relations entre les personnages** | Le modèle écrit aussi les relations qu'il trouve dans le lore (*père de*, *emploie*, *amis*...). La boîte de dialogue retient votre choix. |
| **Instructions supplémentaires** | Ajoutées au prompt pour cet import uniquement, par exemple *uniquement les personnages principaux* ou *écris les notes en anglais*. |

**Lire le lore** (ou <kbd>Ctrl/Cmd+Enter</kbd> dans *Instructions supplémentaires*) le lance. Un grand lorebook est envoyé en plusieurs
requêtes, avec à chaque fois autant de contenu que le modèle peut en accepter ; chaque requête reçoit aussi la liste des personnages que vous avez et de
ceux trouvés jusque-là, afin que le modèle utilise les mêmes noms et ne mentionne pas un personnage deux fois. La boîte de dialogue indique quelle requête
est en cours et combien de personnages le modèle a écrits ; le bouton se transforme en **Arrêter**, qui met fin à l'import et conserve
ce qui a été trouvé jusque-là. Une requête qui échoue ou dont la réponse est illisible est signalée sous le bouton.

La boîte de dialogue liste ensuite ce qu'elle a trouvé, le tout coché :

- **Personnages** : les nouveaux (*Nouveau*) et ceux que vous avez déjà dont l'accroche ou la note est encore vide, ou dont la couleur
  est celle par défaut (*Complète les champs vides*). Un personnage est reconnu par son nom, la casse et les espaces n'ont pas d'importance. Seuls les
  champs vides de vos personnages sont complétés : une accroche ou une note que vous avez écrite n'est jamais modifiée. Les personnages qui sont dans le
  tracker sans rien à ajouter ne sont pas listés ; la ligne au-dessus de la liste les compte. Survolez une note pour la lire en entier.
- **Relations** (si vous les avez demandées) : les relations que le livre n'a pas encore, chacune avec ses personnages
  (`→` de l'un vers l'autre, `↔` dans les deux sens), son nom et son accroche.

![L'import depuis le lore : les personnages trouvés par le modèle, nouveaux ou à compléter](../../images/plugin-charactertracker-lore-import.png)

Décochez ce que vous ne voulez pas et appuyez sur **Importer**. Une relation d'un nouveau personnage que vous avez décoché n'est pas importée. Relancer
l'import plus tard n'ajoute que ce qui est nouveau.

Le prompt s'appelle **Prompt de l'import depuis le lore** dans *Settings → Extension Settings → Character Tracker* ; laissez-le vide
pour utiliser celui intégré (affiché dans le champ). Il indique au modèle ce qu'il doit chercher ; le plugin ajoute ensuite le format de la réponse
, de sorte que votre prompt n'a pas à décrire le JSON. Le modèle répond en JSON selon un schéma ; un modèle dont
le fournisseur n'accepte pas de schéma reçoit le format uniquement par le prompt.

**Tokens de lore par requête**, à côté, limite la quantité de lorebook placée dans une requête. Vide, il envoie autant que le contexte du
modèle en accepte (sa taille et celle de sa réponse viennent des réglages de l'IA ; quand l'IA n'a pas de taille de contexte, environ 8000
tokens). Un nombre plus petit produit plus de requêtes avec des réponses plus courtes, ce qui aide un modèle qui perd le fil d'une longue liste.

<a id="the-relationship-map"></a>

## La carte des relations

**Carte des relations** affiche toutes les relations du livre sous forme de graphe. Chaque personnage qui a une relation est un
cercle avec son icône (ou un rectangle sans icône) sur sa couleur, avec son nom et son accroche ; chaque relation est une flèche
entre deux personnages avec son nom et son accroche. Une flèche pointe vers la cible ; une relation unidirectionnelle a une
flèche aux deux extrémités. Les personnages sans relation ne figurent pas sur la carte. **Mettre à jour depuis l'histoire** lit les parties qui ne sont pas encore traitées
pour y chercher des changements, voir [Suivre l'histoire](#following-the-story).

![La carte des relations](../../images/plugin-charactertracker-map.png)

Les personnages sont disposés en anneaux autour d'un personnage - au départ celui qui a le plus de relations : les
personnages auxquels il est lié sont sur le premier anneau, les leurs sur le deuxième, et ainsi de suite. **Double-cliquez sur un personnage** pour
disposer la carte autour de lui. Vous pouvez aussi faire glisser les personnages, déplacer la carte et zoomer avec la molette de la souris.

<a id="commands"></a>

## Commandes

Les personnages sont aussi des [commandes](../commands/index.md), pour la ligne de commande et pour les [agents](../agents.md). Elles agissent sur
le livre ouvert (pour un agent : sur sa copie de travail), et un onglet Personnages ouvert affiche aussitôt le changement. Un personnage est désigné par son **nom** (la casse n'a pas d'importance), ou par son **numéro** dans `/list-characters` (l'ordre des noms) quand deux
personnages portent le même nom. Une relation est désignée par son numéro dans `/list-character-relations`. Une commande qui modifie un
personnage ne prend que les champs que vous lui donnez ; un texte vide efface une accroche ou une note. L'icône ne peut être définie que dans la
boîte de dialogue.

| Commande | Ce qu'elle fait |
|---|---|
| `/list-characters` | Les personnages classés par nom : accroche, couleur, présence éventuelle d'une note, nombre de relations. Lecture seule. |
| `/get-character character` | Un personnage avec sa note et ses relations. Lecture seule. |
| `/create-character name [tagline [note [color]]]` | Ajoute un personnage. `color` est `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Modifie un personnage. |
| `/delete-character character` | Supprime un personnage avec ses relations, après confirmation. |
| `/list-character-relations [character]` | Les relations, ou celles d'un personnage. Lecture seule. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Ajoute une relation de `source` vers `target` (*emploie*), ou, avec `bidirectional` `true`, une relation où ils sont égaux (*amis*). |
| `/update-character-relation relationship [name [tagline]]` | Modifie le nom ou l'accroche d'une relation. |
| `/delete-character-relation relationship` | Supprime une relation, après confirmation. |
| `/character-relations-status` | Comment les relations suivent l'histoire : les réglages, jusqu'où elle a été lue. Lecture seule. |
| `/character-relations-process [parts [ask]]` | Lit les parties qui ne sont pas encore traitées (au plus `parts`) et applique ce qui a changé. Avec `ask` `true`, elle renvoie plutôt les changements sous forme de liste numérotée. |
| `/apply-character-relation-changes [changes]` | Applique les changements en attente de relecture, tous ou les numéros que vous donnez (`1,3`). |
| `/character-relations-tidy [ask]` | [Range](#tidying-the-relationships) les relations. |
| `/character-relations-reprocess part` | Annule ce qui a été lu à partir de la partie et des suivantes, après confirmation. |
| `/character-relations-set-start [part]` | Définit le point de départ ; sans partie, le début du livre. |
| `/character-tracker-map` | Les personnages et leurs relations sous forme de texte, tel que le prompt les reçoit. Lecture seule. |

`character-tracker-map` est conçu pour la [macro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands) : placez-la dans le
modèle principal, le prompt utilisateur ou une entrée de lorebook pour positionner les personnages où vous voulez dans le prompt, à la place de (ou
en plus de) l'insertion automatique de l'onglet Personnages. Elle reflète toujours l'état actuel des personnages, que l'insertion soit activée ou non.

Ajouter et modifier ne détruit rien ; seules les commandes `delete` et le retraitement le font, et un agent peut être réglé pour vous demander confirmation.

L'[assistant d'intrigue](arc-outline.md) de l'Arc Outline utilise les mêmes commandes quand vous cochez ses outils **Personnages**, ce qui vous permet de développer la distribution tout en parlant de l'intrigue.

<a id="phone"></a>

## Téléphone

L'onglet se trouve dans le tiroir de l'histoire, à côté du plan, comme la [Note de l'auteur](authors-note.md). Les boutons pour le
POV et les personnages présents figurent aussi dans le formulaire de nouveau tour du téléphone.
