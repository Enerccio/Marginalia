---
label: Agents (expérimental)
order: 958
icon: cpu
---

# Agents (expérimental)

!!!warning Expérimental
Les agents sont apparus dans la version 1.4.0 et ont été très peu utilisés avec de vrais modèles. Attendez-vous à des aspérités : appels d'outils ratés par un modèle peu performant,
exécutions qui consomment plus de jetons que prévu, un écran d'examen plus laborieux qu'il ne devrait l'être, et un comportement qui change
d'une version à l'autre. Votre livre est protégé (l'agent travaille sur une copie, le résultat est examiné et une sauvegarde est faite avant qu'il ne soit
appliqué), mais **faites votre propre sauvegarde d'un livre avant de reprendre le résultat d'un agent**, fixez un budget de jetons et surveillez les
premières exécutions dans la [console](#the-console). Les signalements de ce qui a mal tourné sont les bienvenus.
!!!

Un **agent** est un modèle qui travaille seul sur l'un de vos livres, pendant longtemps, en appelant comme outils les [commandes](commands/index.md)
que vous lui autorisez : il peut lire l'histoire, la confronter au lorebook et vous faire son rapport. L'onglet **Agents de livres** est
l'endroit où vous les créez, réglez ce que chacun a le droit de faire, démarrez et arrêtez leurs exécutions, discutez avec eux dans la [console](#the-console) et les clonez.
L'onglet **Agents de lorebooks** fonctionne de la même façon pour les agents qui travaillent sur un lorebook plutôt que sur un livre, voir [Agents de lorebooks](#lorebook-agents).

**Démarrer** lance l'agent : il travaille en arrière-plan, un tour après l'autre, en appelant les commandes que vous avez autorisées et ses propres outils de fichiers, jusqu'à ce qu'il termine, vous pose une question, atteigne une limite ou que vous le mettiez en pause ou l'arrêtiez (voir [Une exécution](#a-run)). Il travaille sur une [copie](#the-working-copy) cachée du
livre, de sorte que votre livre n'est jamais touché pendant son travail (le livre lui-même est [verrouillé](#the-book-is-locked)) ; lorsqu'il a fini, vous
[examinez son résultat](#reviewing-the-result) et reprenez ce que vous voulez.

Les onglets n'apparaissent que si un administrateur vous a accordé la [permission](administration/permissions.md) **Agents** (les administrateurs l'ont toujours, mais les limites sont les mêmes que pour tout le monde : les valeurs par défaut, sauf s'ils renseignent les réglages de leur propre permission ; un administrateur qui a besoin de plus d'agents, d'exécutions ou d'espace de travail les règle donc là ; une limite modifiée atteint une exécution en cours de travail lorsqu'elle est mise en pause puis reprise). Sur un téléphone, chaque agent est une carte avec les mêmes boutons, voir [Sur un téléphone](#on-a-phone).

<a id="the-table"></a>

## Le tableau

| Colonne | |
|---|---|
| **ID de l'agent** | L'identifiant de l'agent. |
| **Nom** | Le nom que vous lui avez donné. |
| **Livre** | Le livre sur lequel l'agent travaille. |
| **Statut** | Ce que fait son exécution : *En cours*, *Vous attend*, *En attente d'approbation*, *Mise en pause*, *En pause*, *Arrêt en cours*, *Arrêtée, résultat gardé*, *Terminée, attend l'examen*, *Appliquée*. Un agent sans exécution indique *À l'arrêt*, ou *Désactivé* lorsqu'il est éteint. |
| **Dernière exécution** | Le moment où la plus récente exécution de l'agent a démarré, *jamais* pour un agent sans exécution. |

![L'onglet Agents](../images/agents-tab.png)

Au-dessus du tableau, deux champs permettent de restreindre la liste : **Nom** et **Livre** n'affichent que les agents dont le nom, ou le nom du livre, contient tous les mots que vous saisissez, dans n'importe quel ordre et quelle que soit la casse. Les en-têtes **Nom**, **Livre**, **Statut** et **Dernière exécution** trient le tableau (appuyez à nouveau pour inverser l'ordre ; les agents qui n'ont jamais été exécutés viennent en premier lorsque la dernière exécution est en ordre croissant). Sur un téléphone, un sélecteur **Trier par** au-dessus des cartes les ordonne par nom, par statut ou par exécution la plus récente en premier.

Les boutons à la fin d'une ligne dépendent de l'exécution :

| Bouton | |
|---|---|
| **Démarrer** | Ouvre un menu. **Démarrer immédiatement** : l'agent travaille seul sur sa tâche (ses instructions) et vous n'en entendez parler que lorsqu'il vous interroge ou qu'il termine. **Démarrer dans la console** : ouvre la [console](#the-console) et dit à l'agent de ne pas travailler tout de suite mais de vous demander aussitôt ce que vous voulez qu'il fasse ; l'exécution devient alors une [conversation](#a-run) qui se poursuit jusqu'à ce que vous appuyiez sur **Terminer**. |
| **Reprendre** | Poursuit une exécution en pause ou arrêtée (affiché à la place de **Démarrer**). Il propose une note facultative à l'attention de l'agent, voir [Reprendre une exécution](#resuming-a-run). |
| **Pause** | Met en pause une exécution qui travaille ou qui vous attend. |
| **Mettre en pause maintenant** | Affiché pendant que l'agent travaille : le met en pause sans attendre la fin du tour, voir [Pause et arrêt](#a-run). |
| **Console** | Ouvre la [console](#the-console) de l'agent. |
| **Arrêter** | Demande s'il faut **garder le résultat** (l'exécution pourra être reprise plus tard) ou l'**abandonner**. |
| **Modifier** | Ouvre l'agent. |
| **Clone** | Copie l'agent, voir [Clonage](#cloning). |
| **Supprimer** | Déplace l'agent, avec ses exécutions, dans la [corbeille](trash.md). |

Le démarrage est refusé, avec la raison, lorsque l'agent est désactivé, n'a pas de modèle, ou lorsque vous avez déjà atteint le nombre d'exécutions que vous pouvez faire travailler en même temps.

![Le menu du bouton Démarrer](../images/agent-start-menu.png)

Un agent a au plus une exécution qui n'est pas terminée, et un livre a au plus un agent.
<a id="a-run"></a>

## Une exécution

Une exécution est le travail de l'agent. Elle se déroule par tours : on interroge le modèle une fois, il répond par du texte et/ou des appels à ses outils, les résultats lui sont renvoyés, et ainsi de suite.
Chaque tour est enregistré : une exécution peut donc être mise en pause puis reprise plus tard, même après un redémarrage du serveur. L'agent dispose des commandes que vous avez autorisées et de celles-ci, qui lui sont propres :

| Outil | |
|---|---|
| Fichiers | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` dans son propre espace de travail (des notes qu'il conserve d'une exécution à l'autre). À côté de l'espace de travail, il voit le fichier en lecture seule `/AGENTS.md`, vos instructions telles qu'elles étaient au démarrage de l'exécution, qu'il peut relire quand il veut et jamais modifier. `list_files` et `grep_files` acceptent un motif de nom (`glob`, par exemple `*.md` ou `chapters/*.md`), `copy_file` copie un dossier avec tout son contenu (un moyen rapide de garder une version des notes), `merge_files` réunit plusieurs fichiers en un seul sans que le texte passe par le modèle (le dernier nom d'un chemin peut être un motif tel que `/chapters/*.md`), `unzip_file` décompresse un [fichier zip](#unpacking-a-zip-file) de l'espace de travail dans un nouveau dossier. `replace_in_file` et `regex_replace_in_file` acceptent aussi un **dossier** comme chemin : ils modifient toutes les occurrences dans tous les fichiers texte qu'il contient (seulement ceux dont le nom correspond à `glob`, s'il est indiqué) et indiquent `path: n replacements` pour chaque fichier. Il s'agit d'un **essai à blanc** (rien n'est écrit, le rapport dit ce qui changerait), sauf si l'agent passe `dry_run` à false ; c'est tout ou rien (si un seul fichier ne peut pas être écrit, aucun n'est modifié), et l'opération est refusée, sans rien changer, lorsque plus de `max_files` fichiers (100 sauf si l'agent en indique davantage) seraient modifiés. Un fichier seul peut aussi faire l'objet d'un essai à blanc. `list_command_results` et `save_command_result` conservent le long résultat d'une commande sans que l'agent ait à le réécrire : les dix derniers résultats sont gardés en entier (l'agent en voit un long tronqué), et l'un d'eux est enregistré dans un fichier grâce à son numéro, le plus récent si aucun n'est donné ; l'agent transmet ensuite le fichier sous la forme `@file:/path`. |
| `@file:/path` | Ce n'est pas un outil mais une manière d'en appeler un : un argument texte d'une commande qui est exactement `@file:/notes/chapter.md` est remplacé par le contenu de ce fichier de l'espace de travail de l'agent. Celui-ci peut ainsi écrire une fois un long texte dans un fichier, le vérifier, puis le passer à une commande (le résultat affiche la référence courte dans l'appel, la commande reçoit le texte). `write_file` et `append_file` l'acceptent aussi comme contenu, ce qui permet de copier un fichier ou de l'ajouter à un autre : un long fichier peut être écrit en plusieurs parties, chacune dans la limite de la plus longue réponse du modèle, puis assemblé ainsi. |
| `@result` | Comme `@file:`, mais pour le résultat d'une commande : un argument texte qui est exactement `@result` est remplacé par le résultat complet de la dernière commande appelée par l'agent, `@result:3` par le résultat portant ce numéro (`list_command_results` affiche les numéros). Un texte généré passe ainsi d'une commande à la suivante, ou dans `write_file` et `append_file`, sans que l'agent ait à l'écrire. |
| `search_manual`, `read_manual_page` | Consultent le manuel d'utilisation de Marginalia (les mêmes pages que lit l'assistant d'aide) : comment fonctionne un modèle de prompt ou une macro, ce que fait un réglage de lorebook. En lecture seule ; tous les agents en disposent. |
| `view_image` | Regarde un fichier image de son espace de travail (PNG, JPEG, GIF ou WebP) : l'image est montrée au modèle dans le message suivant. Seul un agent dont le modèle est indiqué comme voyant les images (**Le modèle voit les images** dans l'agent) y a accès. Une grande image est réduite avant l'envoi, un GIF montre sa première image, et seules les quatre images les plus récentes restent devant le modèle (une image plus ancienne devient une note, et l'agent peut la regarder de nouveau). Les images viennent de vous (**Téléverser un fichier**, ou [jointes à un message](#the-console)) ; l'agent ne peut pas en créer. |
| Images pour les commandes | Une commande qui envoie des images à un modèle qui lui est propre, comme [`generate-lore-entry`](extensions/lore-generator.md#commands), accepte un paramètre `images` : une liste de chemins de fichiers image de l'espace de travail (8 au maximum). C'est le modèle de la commande, et non celui de l'agent, qui doit les voir : l'agent peut donc passer des images même si son propre modèle ne voit pas les images. |
| `update_plan` | Sa liste de tâches. |
| `report` | Un constat pour vous (ce qu'il a trouvé, où, et avec quelle gravité : *Note*, *Avertissement* ou *Problème*). L'agent poursuit ensuite son travail ; vous lisez les constats dans la [console](#the-console) et dans la [revue](#reviewing-the-result), séparément de son rapport final. Un constat par appel, 200 au plus par exécution. |
| `get_run_status` | Le nombre de tours et de jetons utilisés, la taille du contexte utilisée, et la plus longue réponse qu'il peut écrire ; son plan ; et ses sous-agents : une ligne pour chacun avec son état, son tour, ses jetons, sa dernière action et sa tâche. L'agent est aussi informé de ces limites de son modèle dans son prompt, afin d'écrire un long texte en plusieurs parties. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | Ses [points de contrôle](#checkpoints) : enregistre un point de restauration de la copie de travail et de son espace de travail (avec une étiquette), les liste, montre ce qui a changé depuis l'un d'eux (les réglages, parties, lorebooks et entrées du livre qui ont été ajoutés, modifiés ou supprimés, et les fichiers de l'espace de travail ; avec un chemin, seulement ce fichier ou ce dossier, et pour un fichier texte les phrases qui diffèrent), revient à l'un d'eux (à la fin du tour) et en supprime un dont il n'a pas besoin. |
| `get_sync_report` | Uniquement après une reprise qui a pris en compte des changements de votre part : liste de nouveau ce que vous avez modifié dans le livre pendant que l'exécution était en pause et ce qui en est entré dans la copie de l'agent, voir [Reprendre une exécution](#resuming-a-run). |
| `request_compaction` | Compacte son propre contexte : à la fin du tour, il écrit le résumé de son travail précédent, comme avec `/compact`. On lui demande d'abord d'enregistrer ses notes dans un fichier. Voir [Quand le contexte se remplit](#running-a-command-yourself). |
| `ask_user` | Une question pour vous. L'exécution attend (*Vous attend*). |
| `finish` | Son rapport : l'exécution est *Terminée*. Le rapport est affiché comme motif du statut. |

Comment une exécution met fin à une période de travail :

- **Vous attend :** l'agent a répondu sans appeler d'outil, ou vous a posé une question. Répondez-lui dans la [console](#the-console).
- **Terminée :** l'agent a appelé `finish` (dans une exécution que vous avez lancée *immédiatement*). Une exécution lancée *dans la console* est une conversation : le rapport de l'agent vous parvient comme une question, l'exécution attend votre message suivant, et seul **Terminer** dans la console (ou **Arrêter**) y met fin. Le résultat d'une exécution *Terminée* attend votre [revue](#reviewing-the-result).
- **En pause**, avec le motif : la limite de tours, le budget de jetons ou la limite de contexte est atteint, le modèle n'a pas pu être interrogé (une erreur du fournisseur, votre limite sur l'IA), ou le serveur a été redémarré. **Reprendre** repart du dernier tour complet, voir [Quand le serveur s'arrête](#when-the-server-stops).
- **Échec :** le moteur d'exécution lui-même est tombé en panne ; le motif en indique la cause.

**Pause** prend effet entre deux tours : la requête au modèle et les appels en cours se terminent d'abord. Cela peut être
long (un modèle lent, une longue génération) ; c'est pourquoi il existe **Mettre en pause maintenant** : il annule la requête au modèle, dont la réponse est jetée, ainsi que l'appel
en cours, répond comme tels aux appels du tour qui n'ont pas été effectués, et l'exécution est *En pause* en un instant. Ce qu'aurait coûté la requête jetée
est perdu ; reprenez comme d'habitude. **Arrêter** fait de même : il n'attend ni la requête ni l'appel en cours, ils sont annulés et l'exécution se termine aussitôt
(conservée ou abandonnée selon votre choix).

![La question posée lorsqu'une exécution est arrêtée](../images/agent-stop.png)

Une commande en cours reçoit l'ordre de s'arrêter, et une commande conçue pour pouvoir être interrompue (celles qui écrivent avec un modèle, la recherche et le remplacement) se termine aussitôt et laisse ce qu'elle avait
déjà fait. Une commande qui ne peut pas être interrompue peut quand même aller à son terme ; dans les deux cas, l'agent est informé qu'on ne sait pas si l'appel a abouti et vérifie l'état avec une commande de
lecture lorsqu'il reprend. Les commandes des sous-agents sont annulées de la même façon lorsque l'exécution est mise en pause, arrêtée ou qu'on lui envoie un message immédiatement.

Tant que l'agent attend une place libre auprès de son modèle (voir [Un modèle, plusieurs agents](#one-model-several-agents)), il est *En cours* ; un clic sur **Pause** ou **Arrêter** met fin à cette attente aussitôt.
<a id="the-console"></a>

## La console

**Console** ouvre une fenêtre pour la dernière exécution de l'agent, avec huit onglets : **Exécution**, **Exécutions**, **Espace de travail**, **Points de contrôle**, **Contexte**, **Copie du livre**, **Sous-agents** et **Diagnostics**.

![Une exécution lancée dans la console : l'agent demande ce qu'il doit faire](../images/agent-console-start.png)

**Exécution** affiche la *transcription* : ce que vous avez dit à l'agent, ce qu'il a répondu (les deux en [Markdown](https://commonmark.org/help/), de sorte que les listes, les titres et les mises en forme s'affichent comme tels), et chaque commande ou outil de fichier qu'il a appelé, réduit à une ligne avec les arguments (cliquez dessus pour voir les arguments et le résultat, affichés en texte brut). Lorsque le modèle envoie son **raisonnement** (ce qu'il a pensé avant de répondre), un bloc *Raisonnement* replié l'affiche avant la réponse, et le fichier téléchargé le contient. Que vous en obteniez ou non dépend du modèle et du serveur : il faut que celui-ci le transmette, et que le raisonnement soit activé sur votre IA. Pendant qu'une requête est en cours, la console affiche ce que le modèle a écrit jusque-là (son raisonnement, ouvert pour que vous puissiez le suivre, et son texte) dans un bloc intitulé *Au travail...* à la fin de la transcription, au-dessus des messages en attente ; il est remplacé par les vrais blocs quand le tour est terminé. Tant qu'il est affiché, la console relit l'exécution deux fois par seconde, sinon toutes les deux secondes. Seul l'agent lui-même est affiché ainsi, pas ses sous-agents, et ce que le modèle écrit à l'intérieur d'un appel (un long fichier, par exemple) n'apparaît qu'à la fin du tour. Chaque message porte l'heure à laquelle il a été écrit, à droite de sa première ligne (l'heure de la journée, avec la date lorsqu'il s'agissait d'un autre jour ; survolez-la pour voir l'heure complète), ce qui vous permet de savoir combien de temps l'agent a travaillé et quand il s'est arrêté. L'état de l'exécution, le **contexte** (combien de tokens la dernière requête a utilisés sur la limite du modèle, pour voir à quel point l'exécution est proche d'une pause), les tours et les tokens utilisés (et le budget de tokens, s'il y en a un) restent au-dessus, et la zone de saisie de votre message en dessous, pendant que la transcription défile. Ce que l'agent attend figure dans la transcription à l'endroit où cela a été écrit, sous la forme d'une bulle à part qui y reste quand l'exécution continue :

![La console pendant que l'agent travaille : un message de l'auteur attend dans la file](../images/agent-console-run.png)

- une **Question de l'agent**, lorsque l'exécution **Vous attend** ; écrivez la réponse dans la zone de saisie et appuyez sur **Envoyer** (ou sur **Ctrl+Enter**), et l'agent poursuit ;
- un **Rapport de l'agent**, lorsqu'il a appelé `finish`.

![La question d'un agent, avec les réponses qu'il suggère](../images/agent-console-question.png)

![Le rapport de l'agent à la fin d'une conversation](../images/agent-console-report.png)

![La question d'un agent, avec les réponses qu'il suggère](../images/agent-console-question.png)

![Le rapport de l'agent à la fin d'une conversation](../images/agent-console-report.png)

La ligne au-dessus de la transcription indique l'état de l'exécution et ses chiffres : les tours, la taille du contexte par rapport à sa limite, la **Limite de réponse** (le nombre maximal de tokens que le modèle de l'agent peut écrire en une seule réponse ; un appel qui en demande davantage est coupé, c'est pourquoi l'agent écrit les longs textes en plusieurs parties) et le total des tokens. Lorsque l'agent a établi un plan (`update_plan`), un bouton **Plan** indiquant les étapes accomplies sur l'ensemble (**Plan 2/5**) y apparaît ; il ouvre les étapes dans une fenêtre flottante, chacune avec une marque *Terminée*, *En cours* ou *À faire*. Lorsqu'il a signalé des constats (`report`), un bouton **Constats** avec leur nombre (**Constats 3**) les ouvre de la même façon, chacun avec sa gravité. Les constats sont conservés avec l'exécution : ils sont donc toujours là après une pause, un redémarrage, et quand vous consultez une exécution plus ancienne dans l'historique ; le fichier Markdown d'une exécution (**Télécharger**) les contient dans une section **Constats**.

![Le plan de l'agent](../images/agent-console-plan.png)

![Les constats de l'agent](../images/agent-console-findings.png)

Dans une conversation, vous pouvez aussi écrire pendant que l'agent **travaille**. Le message est **mis en file d'attente** : il apparaît sous la forme d'une bulle en pointillés à la fin de la transcription, et l'agent le lit dès que le tour en cours est terminé : la requête au modèle déjà partie et les appels qu'il a faits se terminent d'abord, et la requête suivante contient déjà votre message (plusieurs messages en attente partent ensemble, en un seul). Quand il ne faut pas attendre même cela, appuyez sur le petit bouton **Envoyer maintenant** (l'éclair) de la bulle : l'agent abandonne le tour en cours (la requête au modèle est annulée, une commande qui attendait votre approbation est refusée, les appels qui n'ont pas été faits sont marqués comme ignorés) et lit ensuite votre message. Le bouton **corbeille** à côté reprend le message tant que l'agent ne l'a pas encore lu (de même pour une commande en attente). Les commandes déjà exécutées restent faites. Les messages et les commandes en attente sont conservés lors d'un redémarrage du serveur (ils sont lus à la reprise), et une exécution qui n'est pas une conversation (lancée *immédiatement*) n'accepte pas de messages pendant qu'elle travaille.
<a id="running-a-command-yourself"></a>

### Exécuter soi-même une commande

Sous la transcription se trouve la ligne de commande de l'application (celle de l'onglet de l'histoire : tapez `/`, la liste et l'aide de la commande apparaissent au-dessus) avec ce que vous pouvez exécuter sur l'agent : `/compact`, `/clear-workspace` et les
[commandes que l'agent peut appeler](#allowed-commands) qui se contentent de lire ou d'ajouter des données (une commande qui modifie ou supprime des données n'est pas proposée : elle demanderait une confirmation
dans une fenêtre du livre, ce qu'une exécution n'a pas). C'est vous qui exécutez la commande, pas l'agent : on lui indique, dans un message de votre part, que vous l'avez exécutée et ce qu'elle a répondu
(et que ce qu'il a lu auparavant peut être périmé si la commande a modifié la copie de travail), de sorte qu'il ne croit jamais avoir fait un appel qu'il n'a pas fait. Elle fonctionne comme un message :
lorsque l'exécution attend (*Vous attend*) ou est *En pause*, la commande s'exécute aussitôt et l'exécution reste en l'état ; lorsqu'une [conversation](#the-console) est en cours, elle est
mise en file d'attente, sous la forme d'une bulle en pointillés marquée *Commande*, et s'exécute à la fin du tour de l'agent, là où l'agent aurait attendu (l'agent ne poursuit pas à cause d'elle).
Le petit bouton **Exécuter maintenant** sur la bulle abandonne le tour en cours de l'agent, exécute la commande et laisse l'agent reprendre à partir de là. Une commande longue
bloque la zone de saisie : attendez qu'elle se termine avant d'écrire à l'agent.

![Une commande de l'auteur dans la console : /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** libère le contexte. On demande à l'agent de tout relire jusque-là et de rédiger un résumé (ce que vous avez demandé, ce qui est fait, ce qu'il a trouvé,
ses notes et son plan, ce qu'il était sur le point de faire) ; ce résumé remplace tout ce qui le précède dans ce que lit le modèle. Dans la transcription, vous voyez toujours tout,
et le résumé apparaît sous la forme d'un bloc replié, **Résumé du travail précédent** ; l'export le conserve aussi. Le texte placé après la commande, s'il y en a un, indique ce sur quoi le résumé doit insister.
La demande est celle de l'agent lui-même et ses jetons sont décomptés de l'exécution. La question posée à l'agent est son **Prompt de compactage** : celui de l'agent, sinon votre
valeur par défaut dans les [réglages](account.md#templates), sinon celui de l'administrateur, sinon celui intégré. Si le contexte est déjà si plein que la demande ne
tient pas, les messages les plus anciens en sont écartés (le résumé indique combien). Faites-le avant que le contexte ne soit plein : la ligne d'utilisation montre à quel point il s'en approche. Juste après le compactage, le contexte affiché est une estimation de ce que contiendra la prochaine requête (le résumé, le prompt système et les définitions des outils) ; la première réponse du modèle qui suit la remplace par le nombre réel.

**Contexte qui se remplit.** Dès que le contexte du modèle dépasse 75 % de son plafond, l'agent reçoit un avis après chaque tour (un message de l'exécution, que vous voyez dans la
transcription) : il lui indique à quel point le contexte est plein, et qu'il doit sauvegarder ce qu'il ne doit pas perdre dans un fichier de son espace de travail, mettre à jour son plan et appeler `request_compaction`. Au-delà de 90 %, l'avis précise que l'exécution
s'arrête lorsque le contexte est plein. Si l'agent ne compacte pas avant que le contexte ne dépasse la part **Compact at** de sa définition (90 % sauf indication contraire de votre part), l'exécution s'en charge elle-même : c'est le même compactage, le résumé commence par « compacted automatically » et l'agent n'est pas averti en plus. Un compactage qui échoue ne change rien, l'agent en est informé, et l'exécution ne réessaie que quelques tours plus tard. Le compactage que demande l'agent est le même que le vôtre (son **Prompt de compactage**, voir [Créer et modifier un agent](#creating-and-editing-an-agent), ses jetons sont décomptés de l'exécution) ; s'il échoue, rien n'est modifié et l'agent en est informé.
Les avis nécessitent un plafond de contexte : le plus bas entre le plafond de l'agent et les limites de son modèle.

**Un appel que le serveur du modèle n'a pas pu lire.** Lorsqu'un modèle écrit un long texte à l'intérieur d'un appel, sa réponse peut s'interrompre au milieu du texte (la limite d'*une réponse*, les **reply tokens** du protocole ou les **max completion tokens** de l'IA, est atteinte, une valeur par défaut du serveur s'applique quand aucune n'est définie, ou le modèle s'arrête simplement ; le contexte, même plein, est une autre limite), et le serveur refuse l'appel incomplet (« Failed to parse tool call arguments as JSON »). Redemander avec la même conversation reproduirait la même erreur ; l'exécution ne se met donc pas simplement en pause : on indique à l'agent dans la transcription que sa dernière réponse n'a pas pu être utilisée et que rien n'a été fait, et qu'il doit écrire les longs textes dans un fichier de son espace de travail en plusieurs étapes plus petites ; puis on le sollicite à nouveau, jusqu'à trois fois de suite. S'il échoue encore, l'exécution se met en pause, et ce qu'on lui a dit reste dans la transcription : un **Reprendre** pose donc une question différente de celle qui a échoué. Il en va de même pour un sous-agent.

Un appel qui a été coupé mais qui est parvenu à l'application (le résultat de l'appel indique « not valid JSON ... cut off in the middle ») reste dans la transcription tel que le modèle l'a écrit, de sorte que vous pouvez le lire, mais il est renvoyé au modèle avec des arguments vides : un serveur qui relirait les appels précédents refuserait sinon toutes les requêtes suivantes, et l'exécution ne pourrait pas continuer sans retour en arrière.

**Appels incontrôlés.** Un modèle peut tomber dans une boucle et écrire le même appel des centaines de fois dans une seule réponse ; les résultats rempliraient le contexte avant la requête suivante. L'exécution effectue au plus 32 appels par réponse, et la répétition d'un appel qui ne fait que lire (le même outil avec les mêmes arguments, dans la même réponse) n'est effectuée qu'une fois. Les appels écartés ne figurent pas dans la transcription, et l'agent reçoit un avis qui le lui indique.

**Tourner en rond.** Un modèle peut aussi se répéter sur de nombreuses réponses : la même consultation (lister des fichiers, lister des lorebooks…) avec le même résultat, tour après tour, sans avancer. L'exécution y veille. Lorsque l'agent enchaîne des tours qui se contentent de regarder, ne changent rien et sont identiques à des tours précédents (mêmes appels, mêmes résultats), on lui signale au troisième que rien n'a changé. S'il continue, au cinquième on lui retire ses outils pour une requête : il doit répondre en texte simple ce qu'il faisait et ce qui le bloque, et l'exécution se **met en pause** avec cette réponse comme dernier message, de sorte que vous voyez pourquoi il était bloqué au lieu de payer cent tours de plus. **Reprendre** (ou lui écrire) lui rend ses outils et repart de zéro pour le décompte. Un tour où quelque chose a changé, ou pendant lequel des sous-agents travaillent, n'est pas compté. Un sous-agent qui se répète est arrêté de la même façon, et ce qu'il a dit constitue sa réponse à l'agent qui l'a lancé.

**`/clear-workspace [what to keep]`** supprime les fichiers et tous les dossiers de l'[espace de travail](#the-working-copy) de l'exécution (après votre confirmation, comme avec le bouton de l'espace de travail). Indiquez après la commande ce
qu'il faut conserver, séparé par des espaces : des fichiers, des dossiers (avec tout leur contenu) ou des motifs tels que `*.md` ou `chapters/*.md`, un chemin contenant des espaces entre guillemets doubles
(`/clear-workspace /notes.md "/my drafts" *.png`). Les dossiers situés au-dessus d'un fichier conservé restent. Si un élément nommé n'existe pas, rien n'est supprimé. `/AGENTS.md` et les points de contrôle ne font pas
partie de l'espace de travail et ne sont jamais touchés. L'agent est informé de ce qui a été supprimé et de ce qui a été conservé. Dans la transcription, une commande que vous avez exécutée apparaît sous la forme d'une bulle contenant la commande et sa réponse.

Lorsque le modèle de l'agent voit les images (voir [Créer et modifier un agent](#creating-and-editing-an-agent)), **Joindre une image** se trouve à côté de **Envoyer** : choisissez un fichier PNG, JPEG, GIF ou WebP, ou collez une image du presse-papiers
dans la zone de message (**Ctrl+V**), et elle attend au-dessus de la zone (la croix la retire) jusqu'à l'envoi. Jusqu'à huit images accompagnent un message ; le texte peut être vide.
Les images sont enregistrées dans le dossier **uploads** de l'espace de travail (un nom déjà pris reçoit un numéro : `map-2.png`), dans les limites et selon les règles de l'espace de travail,
et elles sont montrées au modèle avec votre message. Supprimez-les dans l'onglet **Espace de travail** quand vous n'en avez plus besoin.

Les boutons en bas sont **Pause**, **Reprendre** et **Arrêter**, qui font ce qu'indique le tableau, et **Terminer**, qui met fin à une exécution qui vous attend (son travail est terminé, *Terminée*).

La fenêtre consulte l'exécution toutes les deux secondes tant qu'elle est ouverte ; **Actualiser** le fait immédiatement. L'onglet **Exécution** affiche la dernière exécution qui n'a pas été écartée : une exécution terminée ou échouée peut donc encore y être lue jusqu'à ce que l'agent en démarre une nouvelle ; les exécutions plus anciennes se trouvent dans **Exécutions**.

**Exécutions** est l'historique de l'agent : toutes ses exécutions, la plus récente en premier, avec leur date, leur statut, leurs tours, leurs jetons et leur résultat. Utilisez l'œil pour **ouvrir** une
exécution dans l'onglet **Exécution** et relire ses étapes et son rapport (l'exécution que vous ouvrez y reste jusqu'à ce que vous en ouvriez une autre), la flèche pour
**télécharger** sa transcription sous forme de fichier Markdown (ce qui a été dit et quand, chaque commande avec ses arguments et son résultat, le rapport, les conversations des sous-agents), et la corbeille pour la **supprimer**.
Une exécution supprimée va à la [corbeille](trash.md). Une exécution en cours ne peut pas être supprimée : arrêtez-la d'abord. Les exécutions que vous avez arrêtées et **écartées** figurent aussi dans la liste,
de sorte que vous pouvez lire ce qu'elles ont fait ou les supprimer ; l'onglet **Exécution** ne les affiche que lorsque vous les ouvrez.

![L'onglet Exécutions](../images/agent-runs.png)

**Espace de travail** montre les fichiers de l'agent : ses notes et ses rapports, qu'il conserve d'une exécution à l'autre. Cliquez sur un dossier pour y entrer (**Haut** permet de remonter), cliquez sur un
fichier texte pour le lire, utilisez les flèches pour télécharger un fichier ou la corbeille pour le supprimer, et **Vider** supprime tout (des notes périmées induisent en erreur une nouvelle exécution).
**Nouveau dossier** crée un dossier dans celui qui est ouvert et **Téléverser un fichier** y dépose un fichier depuis votre ordinateur, afin que vous puissiez remettre à l'agent
une note d'intention, un guide de style ou un brouillon. Les mêmes règles s'appliquent que pour les fichiers propres à l'agent : les noms ne peuvent pas contenir `\ < > : " | ? *`, finir par un point
ou une espace, ni être trop longs ou trop profondément imbriqués ; les limites de taille de fichier et de nombre de fichiers s'appliquent, et un fichier téléversé doit être du texte (UTF-8),
car l'agent ne sait lire que du texte, une image (PNG, JPEG, GIF ou WebP, reconnue d'après le contenu du fichier et non d'après son nom ;
jusqu'à 5 Mo, comptée dans le total et dans le nombre de fichiers comme n'importe quel fichier) ou un fichier zip (jusqu'à 10 Mo, conservé tel quel ; l'agent le décompresse, voir [ci-dessous](#unpacking-a-zip-file)). Un fichier n'est jamais remplacé par un téléversement : supprimez d'abord l'ancien.
Les fichiers ne peuvent pas être modifiés pendant que l'agent travaille : mettez-le d'abord en pause. L'espace de travail a une limite de taille, de taille de fichier et de nombre de fichiers, que votre administrateur peut fixer dans votre [permission](administration/permissions.md#settings-of-a-permission) ; la ligne
sous le tableau indique la part utilisée. Le nom `AGENTS.md` en haut est pris par vos instructions, que l'agent voit à cet endroit (le fichier ne peut pas être écrit ni supprimé).

![L'onglet Espace de travail](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Décompresser un fichier zip

Téléversez un fichier zip dans l'onglet **Espace de travail** (**Téléverser un fichier**) quand l'agent doit travailler sur de nombreux fichiers à la fois, par exemple les chapitres d'un brouillon, et demandez-lui de le décompresser : l'agent dispose de l'outil `unzip_file`, qui décompresse `/uploads/draft.zip` dans le nouveau dossier `/uploads/draft` (ou dans un dossier qu'on lui indique ; ce dossier ne doit pas encore exister). La décompression est tout ou rien, et une archive n'est jamais considérée comme digne de confiance :

- Seuls les fichiers texte (UTF-8), les images (PNG, JPEG, GIF, WebP) et les fichiers zip sont conservés. Les autres entrées sont laissées de côté et nommées dans la réponse faite à l'agent. Un fichier zip contenu dans l'archive est stocké, jamais décompressé de lui-même.
- Les fichiers doivent tenir dans ce que l'espace de travail peut accueillir (taille, taille d'un fichier, nombre de fichiers), sinon rien n'est décompressé.
- Une archive contenant une entrée qui remonte au-dessus du dossier (`../x`) ou qui commence par `/` est refusée en entier, de même qu'une archive contenant deux fois le même nom (même s'ils ne diffèrent que par la casse), un nom qui est à la fois un fichier et un dossier, plus de 5 000 entrées, ou une archive chiffrée ou endommagée.
- Une bombe de décompression est refusée : une archive qui se décompresserait en plus que ce que l'espace de travail peut contenir, ou en plus de 100 fois sa propre taille.

<a id="sub-agents"></a>

## Sous-agents

Un agent peut confier une tâche à un **sous-agent** : un assistant doté de sa propre conversation, qui accomplit une tâche et répond par un texte. Il dispose des commandes et des fichiers de l'agent (ou du modèle sur lequel il tourne, voir [ci-dessous](#models-for-sub-agents)) et travaille dans la même copie de travail et le même espace de travail (ce qu'il modifie dans le livre reste modifié), mais il ne connaît pas la conversation de l'agent : l'agent doit donc tout dire dans la tâche. L'intérêt est que ce que le sous-agent lit et essaie reste hors du contexte de l'agent : vérifier un chapitre, passer en revue les noms, rédiger une partie.

Réglez **Nombre maximal de sous-agents** dans l'[agent](#creating-and-editing-an-agent) sur le nombre de sous-agents qui peuvent travailler en même temps. Zéro (la valeur par défaut) signifie aucun : l'agent n'est même pas informé de leur existence.

- Avec **un seul**, l'agent lance un sous-agent et attend (il est *en pause d'attente*) que le sous-agent ait terminé ; l'appel renvoie sa réponse.
- Avec **plusieurs**, le lancement d'un sous-agent rend la main aussitôt et l'agent peut continuer, en lancer d'autres, les consulter (`agent_status`), attendre une réponse (`await_agent`) ou en arrêter un (`cancel_agent`). L'appel qui atteint la limite attend qu'un des sous-agents ait fini et renvoie ce qui s'est terminé.

Règles valables dans les deux cas :

- Un sous-agent **lit tout l'espace de travail mais n'écrit que dans un dossier qui lui est propre**, `/tmp/sub1`, `/tmp/sub2`… (il est créé au lancement du sous-agent, et ce qu'une exécution précédente a laissé dans un dossier du même nom est supprimé). Sa réponse y est enregistrée sous `result.md` : quand une longue réponse s'affiche tronquée, l'agent la lit donc en entier dans ce fichier. Vous retrouvez ces fichiers dans l'onglet **Espace de travail** ; ils comptent dans le quota de l'espace de travail et restent jusqu'à ce que vous le vidiez.
- Un sous-agent tourne sur le modèle principal de l'agent, sauf si l'agent en demande un autre, voir [Modèles des sous-agents](#models-for-sub-agents).
- Une commande d'un sous-agent qui modifie des données suit le réglage **Commandes destructrices** de l'agent : avec *Demander d'abord*, la même [fenêtre](#asking-you) vous pose la question, et ce sous-agent attend votre réponse (mettre l'exécution en pause la refuse).
- Un sous-agent **ne peut pas lancer de sous-agents**, terminer l'exécution, vous poser de question ni créer de points de contrôle ; il termine en répondant par un texte.
- Tout compte dans le **budget unique de l'exécution** : tours, jetons, limites du modèle. Un sous-agent qui atteint une limite échoue et le signale ; l'agent atteint alors la même limite.
- Le nombre de requêtes en route vers le modèle en même temps est la valeur **Requests to the model at once** que votre administrateur vous a attribuée (une seule si elle n'est pas définie) : avec une seule, l'agent et son sous-agent passent chacun leur tour.
- Les appels qui modifient le livre ou l'espace de travail sont exécutés un par un, quel que soit celui qui les fait : deux sous-agents n'écrivent donc jamais au même instant. Évitez malgré tout de demander à deux d'entre eux de modifier la même partie.
- **Mettre l'exécution en pause met aussi les sous-agents en pause.** Ils s'arrêtent à leur prochain point stable (entre deux requêtes ou deux appels, immédiatement si vous mettez en pause immédiatement) et ce qu'ils ont dit et fait est conservé avec l'exécution : un clic sur **Reprendre** repart donc là où tout s'était arrêté. Les sous-agents poursuivent leur conversation, et un appel de l'agent qui attendait l'un d'eux (`await_agent`, ou `spawn_agent` avec une limite de un) se remet en attente, comme si de rien n'était. Un sous-agent qui avait terminé avant la pause reste disponible pour que l'agent l'interroge. Arrêter une exécution en la conservant produit le même effet ; en revanche, l'abandonner, restaurer un point de contrôle (le livre dans lequel les sous-agents travaillaient est remplacé), ou le fait que l'agent termine ou vous pose une question y mettent fin définitivement. Un agent qui termine son tour alors que des sous-agents travaillent encore en est averti une fois ; s'il recommence, ils sont arrêtés.
- Leurs conversations ne figurent pas dans l'onglet **Exécution**. L'onglet **Sous-agents** de la console les affiche : choisissez-en un en haut pour lire ce que l'agent lui a dit, ce qu'il a répondu, les commandes qu'il a appelées avec leurs résultats et comment il a fini (la réponse qu'il a donnée, ou la raison de son échec ou de son annulation), dans les mêmes blocs que la transcription. Il suit l'exécution pendant qu'elle se déroule, et il affiche aussi les sous-agents d'une exécution plus ancienne (choisissez d'abord cette exécution dans l'onglet **Exécutions**). Un appel `spawn_agent` dans l'onglet **Exécution** comporte un bouton **Sous-agent** qui ouvre sa conversation. Une conversation que l'agent a reprise en arrière (un retour en arrière) est grisée et marquée *oublié par l'agent*. Le **téléchargement** de l'exécution (dans l'onglet **Exécutions**) comporte une section pour chaque sous-agent, avec sa tâche, son état et chacun de ses messages et appels.

![L'onglet Sous-agents](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modèles des sous-agents

L'agent a un **modèle principal**, choisi en haut de la boîte de dialogue. Sous **Modèles des sous-agents**, vous pouvez en ajouter d'autres, par exemple un modèle économique qui ne fait que lire, ou un modèle à l'écriture fluide qui rédige. Chacun a un **rôle** (son nom), une **description** (quand l'utiliser : l'agent la lit pour choisir), son IA et son protocole, une **limite de contexte** facultative, et ce qu'il peut utiliser :

![Un modèle pour les sous-agents](../images/agent-models.png)

- **Can use commands and tools.** Désactivé, un sous-agent sur ce modèle répond uniquement par du texte : il n'a ni commandes ni outils.
- **Limit the commands.** Désactivé, un sous-agent sur ce modèle dispose des commandes de l'agent. Activé, seulement de celles que vous cochez, et parmi elles seulement de celles que l'agent est autorisé à utiliser (les commandes autorisées de l'agent restent la limite supérieure). Les outils pour les fichiers ne sont pas des commandes : tous les sous-agents les ont donc. Le modèle principal a le même réglage, pour les sous-agents qui tournent dessus (le bouton **Modifier** de sa ligne).

L'agent est informé des rôles, des descriptions et des commandes de chaque modèle, et lance un sous-agent sur l'un d'eux avec le `profile` de `spawn_agent` ; s'il l'omet, c'est son propre modèle qui est utilisé. La case à cocher **Les sous-agents peuvent tourner sur le modèle principal** (activée par défaut) désactive ce dernier choix : l'agent doit alors nommer un autre modèle, et s'il n'y en a aucun, il ne reçoit aucun outil pour les sous-agents. Un sous-agent a les limites de son propre modèle (ce qu'il peut lire et la longueur de sa réponse), et l'onglet **Sous-agents** ainsi que les diagnostics indiquent sur quel modèle chacun a tourné.

<a id="one-model-several-agents"></a>

## Un modèle, plusieurs agents

Un serveur local n'a souvent qu'un seul emplacement (un seul GPU) : si vous lui demandez deux réponses à la fois, toutes deux ralentissent ou expirent. Les **Connexions** du [modèle](inference-providers.md#general-settings) (1 sauf si vous en indiquez davantage) font passer chaque requête à tour de rôle, dans l'ordre d'arrivée : les requêtes de vos agents, celles des agents d'autres utilisateurs et votre propre écriture dans la fenêtre de l'histoire. Une exécution qui attend reste *En cours*, et un clic sur **Pause** ou **Arrêter** met fin à l'attente aussitôt. Entre deux réponses du modèle, un agent ne garde aucune connexion : votre génération peut donc s'intercaler.
<a id="when-you-are-not-there"></a>

## Quand vous n'êtes pas là

Un agent qui a besoin de vous, qui termine ou qui échoue le signale aux écrans ouverts de l'application (le badge sur l'onglet, une notification). Lorsqu'aucun de vos écrans n'est ouvert, il peut aussi envoyer un court message à une adresse que vous indiquez dans les [Réglages](account.md), si un administrateur vous a accordé la [permission *Notifications*](administration/permissions.md) (les administrateurs l'ont) (« Message à une URL quand un agent a besoin de vous ») : votre sujet **ntfy** (l'application ntfy sur le téléphone l'affiche tout de suite), une URL de message **Gotify** ou un webhook **Discord** ; choisissez le **Format** que le service attend. **Envoyer un message de test** l'essaie avec ce qui se trouve dans les champs. Le message nomme l'agent et dit ce qu'il veut (« vous attend », « a terminé », « demande l'approbation de la commande ... », « a échoué », « a été mis en pause : raison ») dans votre langue. **Aussi quand l'application est ouverte** l'envoie dans tous les cas.

Le serveur appelle l'adresse, c'est pourquoi un administrateur peut désactiver cette fonction pour tout le monde (Admin, *Agents*), et seules les adresses d'internet sont appelées, sauf si l'administrateur a aussi coché **Autoriser les adresses de cette machine et des réseaux privés** dans votre permission : pour un ntfy ou un Gotify situé sur la même machine ou sur votre propre réseau, demandez-le. Le message de test indique quand l'adresse est refusée. Traitez l'adresse comme un mot de passe lorsqu'elle contient un secret : quiconque la connaît peut lire ce qui est envoyé ; le serveur ne l'écrit jamais dans son journal, les redirections ne sont pas suivies, et seuls `http` et `https` sont appelés.

<a id="asking-you"></a>

## Vous solliciter

Lorsque l'agent a besoin de vous, vous en êtes informé où que vous soyez dans l'application :

- un **nombre sur l'onglet Agents** compte les agents qui vous attendent, et le bouton **Console** d'un tel agent est mis en évidence ;
- une **notification** apparaît avec un bouton **Ouvrir** qui ouvre la console de cet agent.

L'agent a besoin de vous lorsqu'il *vous pose une question ou attend votre prochain message*, vous demande d'**approuver une commande**, *a terminé*, *a échoué*, ou
a été *mis en pause de lui-même* (une limite est atteinte, le modèle n'a pas pu être interrogé, le serveur a été redémarré). Une pause que vous avez demandée n'est pas comptée.

Les agents travaillent pendant votre absence, donc cela ne dépend pas de l'ouverture de l'application : le nombre est là quand vous vous reconnectez, et chaque fenêtre de navigateur ouverte reçoit la notification. Ouvrir la console de l'agent l'efface (les autres fenêtres se mettent à jour).

Lorsque l'agent est réglé sur **Demander d'abord** et veut exécuter une commande qui modifie ou supprime des données, l'exécution s'arrête sur *En attente d'approbation* et une fenêtre
s'affiche par-dessus la console avec la commande et ses arguments. **Approuver** la laisse s'exécuter, **Refuser** indique à l'agent que vous avez refusé et il poursuit son travail.
Mettre en pause ou arrêter l'exécution (ou arrêter le serveur) ne compte pas comme un refus : l'agent n'est informé de rien, et quand vous cliquez sur **Reprendre**, la fenêtre revient pour la même commande. La commande agit toujours sur la [copie](#the-working-copy) du livre. Si la console est
fermée, la fenêtre est là dès que vous l'ouvrez.

![La fenêtre qui demande l'approbation d'une commande](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Quand le serveur s'arrête

L'arrêt du serveur met d'abord en pause les exécutions en cours, comme le fait **Mettre en pause maintenant** (il laisse au serveur quelques secondes) : la requête et l'appel en cours sont abandonnés, l'exécution est *En pause* avec la raison « The server was stopped », et un clic sur **Reprendre** la poursuit. Si le serveur est tué ou plante, le démarrage suivant met en pause les exécutions qu'il trouve en cours (« Interrupted by a restart of the server »). Tout ce que l'exécution a fait est conservé : les tours enregistrés, la copie, l'espace de travail, ainsi que les messages et les commandes que vous aviez mis en file d'attente. Ce qui est perdu, c'est le tour qui n'était pas terminé. La reprise traite l'appel dans lequel l'exécution se trouvait :

- Un appel qui **n'avait pas commencé** (il attendait votre approbation, ou son tour après un autre appel) est refait, de sorte qu'une commande qui nécessite votre approbation vous la redemande. Un appel qui ne fait que lire est refait lui aussi.
- Un appel qui **avait commencé à modifier quelque chose** peut avoir été exécuté en partie : l'agent est informé que son résultat est inconnu et le vérifie avec un outil de lecture avant de le répéter ; les appels qui le suivent sont marqués comme non effectués.
- Une commande de vous qui s'exécutait quand le serveur s'est arrêté se poursuit quand l'exécution reprend. `/compact` et `/clear-workspace` sont relancées ; toute autre commande qui avait commencé n'est **pas** relancée (elle peut avoir été exécutée en partie) : l'agent en est informé et vérifie. Les messages et les commandes arrivés après elle sont remis comme d'habitude.
- Le plan de l'agent et les résultats de ses commandes (`list_command_results`, `@result`) sont conservés eux aussi, si bien que l'agent les retrouve après le redémarrage.
- Les appels d'un sous-agent qui étaient en suspens sont traités comme ceux de l'agent : ceux qui n'avaient pas commencé sont refaits, celui qui avait commencé lui est signalé comme « outcome unknown », et un sous-agent qui attendait votre approbation la redemande.
- Si le serveur est **tué** (`kill -9`, une coupure de courant) pendant qu'une commande s'exécute, la commande meurt avec lui ; ce qu'elle a fait est décrit ci-dessus.

<a id="the-working-copy"></a>

## La copie de travail

Chaque exécution travaille sur une **copie de votre livre** et de ses lorebooks, que l'application crée au démarrage de l'exécution : les messages, les résumés, les étiquettes et les réglages
tels qu'ils sont à ce moment-là, ainsi que le lorebook avec ses sous-lorebooks. La copie est cachée : elle ne figure pas dans les listes de livres ni de lorebooks. Tout ce que
l'agent fait, il le fait sur la copie ; votre livre reste tel qu'il était.

Lorsque l'option **Écrire le livre avec le modèle de l'agent** est activée (c'est le cas par défaut), la copie reçoit aussi le **modèle de l'agent** (l'IA et le protocole de son profil de modèle principal) à la place de l'IA et du protocole de votre livre, à chaque démarrage ou
reprise de l'exécution. Ainsi, les commandes qui écrivent avec un modèle (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, les résumés) et les commandes de modèle des extensions (le Lore Generator, l'Arc Outline) utilisent le modèle de l'agent même si votre livre est réglé sur un autre, ou sur aucun ;
un `profile` nommé dans l'appel l'emporte toujours. Lorsque l'option est désactivée, elles utilisent le modèle du livre. Ce n'est pas une modification de votre livre : la revue ne la liste pas et l'application du résultat laisse l'IA et le protocole de votre livre tels qu'ils sont.

La copie est placée dans le [dossier](books/folders.md) de votre livre, de sorte que l'agent écrit avec les réglages que les dossiers définissent (langue,
modèles, point de vue, temps, style et prompts), comme le fait le livre. La copie ne fait pas partie du contenu du dossier : elle n'y est pas comptée
et le travail qui s'y fait ne modifie pas la *dernière modification* du dossier. La copie suit le livre si vous le déplacez pendant que l'exécution est en pause.
L'application du résultat ne déplace jamais votre livre.

Une exécution en pause conserve sa copie et retravaille dessus quand vous la reprenez. Une exécution *Terminée*, ou que vous avez arrêtée en la conservant, la garde jusqu'à ce que vous
[repreniez son résultat ou l'abandonniez](#reviewing-the-result). Lorsque l'exécution est *Échouée*, que vous abandonnez son résultat ou que ses modifications sont appliquées, la copie est supprimée définitivement, et l'exécution suivante
en crée une nouvelle à partir du livre tel qu'il est alors.
<a id="resuming-a-run"></a>

## Reprendre une exécution

Une exécution en pause ou conservée ne détient pas le verrou sur votre livre : vous pouvez donc modifier le livre entre-temps. Lorsque vous cliquez sur **Reprendre**, sa copie de travail se met à jour avec ce que vous avez fait :

- Ce que vous avez modifié et que l'agent n'a pas touché (une partie, une entrée de lorebook, un réglage, une étiquette...) est repris dans la copie. Une partie que vous avez ajoutée y entre aussi et l'agent peut s'appuyer dessus ; ce que vous avez supprimé est supprimé de la copie.
- Ce que vous et l'agent avez tous deux modifié, avec des textes différents, **reste tel que l'agent l'a laissé** : rien de ce que l'agent a fait n'est perdu. C'est un [conflit](#reviewing-the-result) que vous résolvez en examinant le résultat, avec les deux textes sous les yeux.
- Ce que vous avez modifié et que l'agent a supprimé reste supprimé, et ce que vous avez supprimé et que l'agent a modifié reste dans la copie ; l'examen montre les deux cas.

Rien ne demande de clic : la synchronisation fait partie de la reprise, et elle prend un instant (quelques secondes si vous avez modifié des centaines d'éléments). L'état de la copie avant la synchronisation est enregistré comme [point de contrôle](#checkpoints) automatique. L'agent est informé de ce qui s'est passé, avec les noms sous lesquels il connaît les éléments, dans un message à sa reprise (« While the run was paused the user changed the book... »), et peut le redemander avec `get_sync_report`.

**Un conflit ne disparaît pas tout seul.** Chaque reprise compare de nouveau la copie avec le livre : un conflit est donc signalé de nouveau, et l'agent en est informé de nouveau, à chaque reprise, jusqu'à ce que vous le résolviez : en modifiant votre côté du livre (pour y mettre le texte de l'agent, ou pour revenir à ce qu'il était), ou dans l'examen.

**Une note avec la reprise.** **Reprendre** ouvre une petite fenêtre avec un champ *Note pour l'agent (facultative)*. Ce que vous y écrivez est la première chose que l'agent lit à sa reprise, après le compte rendu des modifications que vous avez faites dans le livre. Elle sert à indiquer un changement de cap (« ne touche pas au lorebook », « commence par le chapitre 3 ») et, contrairement à un message dans une conversation, elle fonctionne pour toutes les exécutions, y compris celles qui n'attendent pas vos messages. Laissez-la vide pour reprendre comme avant.

![Reprise d'une exécution avec une note](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Examiner le résultat

Lorsqu'une exécution est *Terminée* (ou que vous l'avez arrêtée avec **Arrêter et garder le résultat**), la ligne de l'agent et la console affichent un bouton **Examiner les modifications**. Il ouvre une fenêtre qui présente tout ce que l'agent a modifié, comparé à votre livre **tel qu'il est maintenant**, à raison d'une ligne par élément. Quand l'agent a signalé des constats, ils sont listés au-dessus des modifications (**Findings (3)**), de sorte qu'un audit qui n'a rien changé a quand même quelque chose à montrer :

![Examen du résultat d'une exécution](../images/agent-review.png)

- **Book :** son nom, sa description, sa langue, son point de vue, son temps, son style, ses modèles, le nombre de versions conservées par partie, ses étiquettes, et les données qu'une extension conserve dans le livre (un plan d'arcs, le suivi des personnages).
- **Part :** une partie dont l'agent a modifié le texte, les instructions, le cadre de la scène, le personnage au point de vue, les personnages présents ou le résumé, une partie qu'il a écrite, une partie qu'il a supprimée. Les variables qu'une génération conserve avec une partie (et les données des extensions) sont reprises avec elle, dans le champ **Données**.
- **Lorebook** et **Entry :** un lorebook ou une entrée que l'agent a créé, modifié (y compris déplacé, renommé, ou avec d'autres étiquettes, ou d'autres sous-livres) ou supprimé.
- **Annotation :** une [note](books/annotations.md#annotations-and-agents) sur un passage d'une partie que l'agent a créée, modifiée (la note, le type, le statut) ou supprimée.

Cochez les lignes que vous voulez, puis cliquez sur **Appliquer les modifications choisies**. Les boutons au-dessus de la liste cochent **toutes** les lignes, **aucune**, **seulement les nouvelles parties** (la nouvelle branche que l'agent a écrite, rien d'autre), **seulement les annotations** ou tout ce qui est **sans conflit**. Une ligne qui en demande une autre (une nouvelle partie demande la partie qu'elle suit, si celle-ci est nouvelle aussi) l'entraîne quand vous la cochez, et perd ses suivantes quand vous la décochez. Cliquez sur une ligne pour la voir à droite : le texte de votre livre actuel et le texte qui sera écrit, **que vous pouvez modifier** avant d'appliquer. Si vous n'écrivez rien, c'est le texte de l'agent qui est appliqué.

Votre livre a peut-être changé depuis le début de l'exécution (vous pouvez le modifier dès que l'exécution ne travaille pas). Ce que vous seul avez modifié n'est pas dans la liste et reste en place. Ce que vous avez tous deux changé de la même façon n'est pas une modification. Ce que vous avez tous deux changé avec des textes **différents** est un **conflit** : la ligne n'est pas cochée au départ, et quand vous la cochez, le texte que vous voyez à droite remplace le texte du livre. **Utiliser celle du livre** remet le texte du livre dans la zone (la ligne ne change alors rien pour ce champ), **Utiliser celle de l'agent** remet celui de l'agent ; vous pouvez aussi écrire vous-même le résultat. Une ligne qui ne peut pas être reprise (la partie qu'elle suit, ou le lorebook où elle se trouve, a été supprimé de votre livre) l'indique et ne peut pas être cochée.

![Un conflit dans l'examen](../images/agent-review-conflict.png)

Sous les textes, **Différences** montre ce qui change **mot à mot** : ce qui n'est que dans le livre actuel est barré en rouge, ce qui n'est que dans le texte à appliquer est en vert (il suit ce que vous écrivez dans la zone). Pour un conflit, il montre aussi ce que l'agent a changé et ce que vous avez changé depuis le début de l'exécution, chacun à partir du livre tel qu'il était alors, pour que vous voyiez qui a fait quoi. Une ligne que l'agent a modifiée sur plusieurs points (une partie dont le texte et le cadre de la scène ont changé, une entrée avec un nouveau contenu et une nouvelle note) a une case **Prendre cette modification** à côté de chacun : décochez-en une pour appliquer la ligne sans elle, le livre garde sa propre valeur pour ce champ. La place d'une partie dans l'histoire suit la partie et n'a pas de case, et ce que l'agent a créé ou supprimé est pris ou laissé en bloc. **Afficher dans la copie** (sur une ligne que l'agent a créée ou modifiée) ouvre la [copie du livre](#the-copy-of-the-book) à cette partie ou à cette entrée, pour la lire à sa place.

![Les différences d'un conflit, mot à mot](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Données que les extensions conservent (JSON)

Les extensions conservent leurs propres données dans un livre, dans ses parties, ses lorebooks et ses entrées (un plan d'arc, le suivi des personnages, les variables d'une génération). Ce sont des données JSON, et la revue les affiche **mises en forme** avec la ligne
**Fusionner les données JSON** à côté du texte qui sera appliqué. Les données ne sont pas reprises en bloc : ce que seul l'agent a modifié est pris chez l'agent, ce que seul votre livre a modifié reste, et ce que les deux ont modifié à des **endroits différents** est assemblé endroit par endroit. Il n'y a conflit que lorsque les deux ont modifié le **même** endroit avec des valeurs différentes (l'ordre des clés n'a pas d'importance) ; tant que vous n'avez pas décidé, la version de l'agent est utilisée à cet endroit.

**Fusionner les données JSON** ouvre une fenêtre qui superpose les données des trois versions sous forme d'arbre : *Au début de l'exécution*, *Dans le livre actuellement*, l'*Agent* et le *Résultat*, chacun dans une colonne, avec une marque indiquant ce qui a changé et où (l'agent, le livre, les deux, un conflit). Seuls les endroits modifiés sont affichés (décochez **Seulement ce qui a changé** pour les voir tous) ; un endroit n'est déplié que lorsque vous l'ouvrez, si bien qu'un gros document ne pose aucun problème.

![Les données d'une extension superposées](../images/agent-json-merge.png)

- Sélectionnez un endroit et prenez ses données dans l'une des versions (**Utiliser celle de l'agent**, **Utiliser celle du livre**, **Utiliser celle du début de l'exécution**), **Omettre** (la clé ou l'élément n'est pas dans le résultat), ou **Put together from inside** (les endroits à l'intérieur décident, chacun pour soi). Une clé ou un élément que seule une version possède est copié dans le résultat en le prenant dans cette version. Prendre un objet ou une liste entière dans une version l'emporte sur ce que vous avez choisi à l'intérieur, mais pas définitivement : assemblez-le de nouveau à partir de l'intérieur et vos choix reviennent.
- Les éléments d'une **liste** n'ont pas de nom, ils sont donc appariés d'après ce qu'ils sont : d'abord les mêmes données, puis le même `uuid`, `id` ou `name`, puis ceux qui se ressemblent le plus, et ce qui reste en nombre égal et de même nature est considéré comme modifié. Quand la supposition est mauvaise, **Séparer** un élément en ceux de chaque version, ou **Associer à…** un autre élément avec lequel le premier n'a aucune version en commun.
- **Ouvrir** (ou un double clic) permet de travailler sur un seul endroit : le chemin au-dessus de l'arbre vous ramène en arrière.
- L'onglet **Texte** affiche les données de l'endroit ouvert sous forme de texte : celles de l'agent peuvent être **modifiées**, les autres sont en lecture seule (le livre, le début de l'exécution, le résultat), et **Afficher la différence avec** marque ce qui diffère mot à mot. Ce que vous écrivez est vérifié comme du JSON quand vous retournez à l'arbre, changez ce qui est affiché, ouvrez un autre endroit ou prenez le résultat ; si ce n'est pas du JSON valide, vous restez où vous êtes, on vous indique ce qui ne va pas, et rien n'est modifié. Un texte valide remplace les données de l'agent à cet endroit et tout ce qu'il contient est comparé de nouveau.
- **Recommencer** oublie ce que vous avez décidé et écrit ; **Prendre le résultat** transmet le résultat à la revue, où il devient le texte à appliquer (la ligne reste telle que vous l'avez laissée tant que la revue est ouverte).

La revue propose aussi **Utiliser celle de l'agent** et **Utiliser celle du livre** pour un tel champ, afin de prendre l'une des deux telle quelle, et **Recommencer** pour revenir aux données assemblées.

![Les données du plan d'arc dans la revue, avec Fusionner les données JSON](../images/agent-review-json.png)

Un lorebook utilisé par d'autres livres est marqué **Partagé** : la modification va au lorebook lui-même, et les autres livres la reçoivent donc aussi. Il est décoché au départ.

L'application se fait sur le livre **à même son contenu** : les parties gardent leurs adresses, les autres livres conservent leurs liens vers un lorebook, et ce que l'agent a supprimé va à la corbeille. Une **sauvegarde du livre tel qu'il était** est faite d'abord (elle se trouve parmi les sauvegardes du livre, avec ses lorebooks), et les modifications sont faites toutes ensemble ou pas du tout. **Afficher la branche où l'agent s'est arrêté** bascule aussi le livre sur la branche où se trouvait l'agent, lorsqu'elle fait partie de ce que vous avez appliqué. Les résumés des parties modifiées sont périmés, comme après une modification à la main ; les résumés de l'agent sont repris tels quels.

Lorsque les modifications sont appliquées, l'exécution est *Appliquée* et sa copie ainsi que ses points de contrôle sont supprimés. **Abandonner le résultat** jette la copie et laisse le livre tel qu'il est. Tant que vous n'avez pas fait l'un ou l'autre, l'agent a une exécution inachevée et
ne peut pas en lancer une autre.

<a id="the-copy-of-the-book"></a>

### La copie du livre

L'onglet **Copie du livre** affiche le livre sur lequel travaille l'agent, en lecture seule : l'**histoire**, une branche à la fois (choisissez la branche au-dessus ; chaque partie avec son numéro, le swipe qu'elle est parmi les autres après la même partie, ses mots, le cadre de la scène, le point de vue et, repliés, ses instructions et son résumé), et les **lorebooks** avec leurs entrées (choisissez-en une pour voir son contenu, sa note, ses étiquettes et ses réglages). Ce n'est pas une fenêtre sur votre livre : rien n'y peut être modifié, aucune sauvegarde n'est faite de la copie et aucune extension ne voit de livre ouvert. Elle est lue quand vous ouvrez l'onglet et quand vous appuyez sur **Actualiser**, y compris pendant que l'agent travaille, de sorte qu'elle montre ce que l'agent a écrit jusqu'ici. Elle existe tant que l'exécution a sa copie (pas après que le résultat a été appliqué ou abandonné).

![L'onglet Copie du livre](../images/agent-book-copy.png)

### Diagnostics

L'onglet **Diagnostics** compte ce que l'exécution a fait à partir de sa transcription, pour savoir ce dont un agent a besoin côté outils et côté prompt. Il fonctionne pour toute exécution, même ancienne (choisissez-la d'abord dans **Exécutions**), et il est établi quand vous ouvrez l'onglet et quand vous appuyez sur **Actualiser**.

![L'onglet Diagnostics](../images/agent-diagnostics.png)

- **Vue d'ensemble** : les tours et les appels, combien d'appels ont échoué, le temps du modèle, des appels et des pauses (un écart de 30 minutes ou plus entre deux étapes est une pause, pas du travail), le contexte à son maximum et à la fin, les jetons, les compactages, vos messages et les avis que l'exécuteur a donnés à l'agent (un appel illisible, trop d'appels, un contexte plein).
- **Outils** : pour chaque outil, les appels, les erreurs, les résultats qui ont été coupés, combien de fois il a été le seul appel d'un tour, les caractères que l'agent a écrits, combien d'appels ont passé un texte par `@file:` ou `@result`, combien ont écrit un long texte (300 caractères ou plus) et combien de ceux-ci l'ont recopié d'un résultat que l'agent venait de recevoir, les jetons de ses résultats (approximatifs, d'après les caractères), la part de tous les résultats, le plus long résultat et le temps.
- **Ce que les requêtes ont signalé** : enregistré pendant que l'exécution tourne, donc seulement pour les exécutions faites après l'ajout de cette fonction (une exécution plus ancienne indique qu'elle n'en a pas) : combien de temps les requêtes ont attendu le premier mot (le serveur qui lit le prompt, donc un temps court signifie que son cache était chaud), combien de temps les réponses ont mis à s'écrire et combien de jetons par seconde, quelle part du prompt le serveur n'a pas relue (le cache ; llama.cpp et OpenAI le signalent), quelle part des réponses était du raisonnement, pourquoi les réponses se sont arrêtées (`length` signifie que la limite d'une réponse l'a coupée), les appels que le modèle a écrits mais qui n'ont pas été faits (répétitions, limites, règles de regroupement), le temps que les requêtes ont attendu une place, les résumés écrits et ce qu'ils ont coûté, et la même chose pour chaque bloc de 25 tours.
- **Ce que le modèle a écrit** : les caractères des arguments, du texte à côté des appels et du raisonnement, au total et pour chaque bloc de 25 tours avec le temps du modèle, pour voir où va sa production et s'il a cessé d'utiliser `@file` à un moment. **Arguments les plus longs** montre le début des plus gros appels, avec le chemin d'un outil de fichier.
- **Tours perdus à cause d'un schéma répétitif** : le même outil appelé tour après tour (trois fois ou plus), marqué lorsqu'une recherche venait juste avant ; et les appels refaits avec les mêmes arguments. Cela montre où un outil acceptant de nombreux éléments, ou davantage d'appels dans une même réponse, ferait gagner des tours.
- **Erreurs** avec les arguments du premier appel ayant reçu chaque message (pour voir ce que le modèle a envoyé quand un appel a échoué), les **plus gros résultats**, les **tours les plus lents**, les **compactages** et les **sous-agents** avec les outils appelés par chacun.

**Télécharger** donne le rapport en Markdown, **Télécharger le JSON** en JSON, **Copier** place le Markdown dans le presse-papiers. Les temps sont les écarts entre les lignes enregistrées, ils sont donc approximatifs : le temps d'une réponse comprend l'attente d'une place libre chez le modèle.
<a id="the-context"></a>

### Le contexte

L'onglet **Contexte** montre, décomposé, ce que le modèle lit avec sa **prochaine requête**, afin que vous voyiez où passent les tokens et que vous puissiez déboguer un agent au comportement étrange. Il est établi à l'ouverture de l'onglet et lorsque vous appuyez sur **Actualiser** (pas pendant que l'exécution travaille : il compte les tokens de chaque partie).

- Trois graphiques : les **types de parties** par rapport à la limite du contexte (le prompt de l'agent, vos instructions, les notes de l'exécuteur, les définitions des outils, le résumé d'une compaction, vos messages, les réponses de l'agent, les résultats de ses appels, et ce qui est libre), **chaque partie dans l'ordre où elle est envoyée** (une barre pour chacune, dans la couleur de son type : un outil dont la description est énorme ou un résultat qui remplit le contexte ressort nettement), et le **contexte à chaque réponse du modèle** : une barre empilée de ce qui le composait (les mêmes types, estimés), la taille que le modèle a **déclarée** sous forme de ligne et la limite sous forme de ligne en pointillés. Là où la ligne est au-dessus des barres, le modèle a compté plus que l'estimation (images, format du fournisseur) ; une barre qui chute correspond à une compaction ou à un retour en arrière.
- Un **tableau des parties** avec le type, le nom, les tokens et la part du contexte. Choisissez une ligne pour lire **exactement le texte envoyé au modèle** pour cette partie : une section du message système, la description et les paramètres d'un outil, un message, les arguments d'un appel ou le résultat d'un appel.
- **Télécharger** donne tout le contexte dans un seul fichier Markdown (le message système avec ses sections, chaque outil avec sa description et son schéma, la conversation message par message, chaque texte dans un bloc de code), **Copier** place le même texte dans le presse-papiers.

![L'onglet Contexte](../images/agent-context.png)

Les tailles des parties sont des estimations ; le nombre déclaré par le modèle est le nombre réel (la requête et sa réponse). Dans le graphique des réponses, le prompt, les instructions et les outils sont tels qu'ils sont maintenant (une réponse plus ancienne a pu en avoir d'autres si vous les avez modifiés), la conversation est telle qu'elle était alors : un résumé a remplacé ce qui le précédait, et ce qu'un retour en arrière a effacé ne figure plus dans les réponses qui le suivent (une compaction qui a elle-même été annulée n'est pas rétablie, les barres qui la suivent sont un peu trop petites). Le message système et les outils sont ceux que la prochaine requête utiliserait, de sorte qu'un changement du prompt, des instructions ou des commandes autorisées se voit immédiatement. Les messages sont la transcription telle qu'elle est enregistrée, sans ce qu'ajoute une reprise (un « continue », les réponses aux appels qu'une interruption a laissés ouverts). Le raisonnement ne fait pas partie du contexte (il n'est pas renvoyé au modèle) et les images apparaissent sous forme de noms de fichiers. Ce qu'une compaction a remplacé ne figure pas non plus dans le contexte ; l'onglet **Exécution** et le téléchargement des **Exécutions** l'ont encore.

<a id="checkpoints"></a>

## Points de contrôle

Un **point de contrôle** est un point de restauration de la copie de travail de l'exécution (les parties, les résumés, les lorebooks et les données des extensions, avec les identifiants donnés à l'agent) et de l'espace de travail de l'agent, afin qu'un travail qui a mal tourné puisse être annulé : l'agent revient en arrière avec `checkpoint_restore`, ou vous le faites dans l'onglet **Points de contrôle** de la console. Qui les crée :

- **Début de l'exécution**, créé au démarrage de l'exécution. Il n'est jamais supprimé au fil des remplacements.
- **Automatique**, créé par l'exécution avant un tour où l'agent appelle quelque chose qui peut modifier le livre ou l'espace de travail (une commande qui n'est pas une simple lecture, ou un outil de fichiers qui écrit), et seulement si quelque chose a changé depuis le dernier point de contrôle. Les cinq derniers sont conservés ; le plus ancien disparaît quand un nouveau est créé.
- **Fait exprès**, par l'agent avec `checkpoint` (on lui dit d'en faire un avant une étape risquée) ou par vous avec **Enregistrer un point de contrôle**. Ils restent jusqu'à ce qu'on les supprime.

![L'onglet Points de contrôle](../images/agent-checkpoints.png)

Tous les points de contrôle d'une exécution se partagent un **quota** que l'administrateur définit dans la [permission](administration/permissions.md#settings-of-a-permission) (100 Mo si rien n'est indiqué). Une partie en est réservée aux points automatiques, afin que l'agent ne puisse pas tout consommer ; un point de contrôle fait exprès qui ne tient pas est **refusé**, et rien n'est supprimé dans le dos de celui qui l'a demandé. L'agent reçoit alors la liste et supprime ce dont il n'a pas besoin (pas le point du début, ni le plus récent) ; vous pouvez en supprimer n'importe lequel dans l'onglet. Chacun est une archive (un ZIP du livre en JSON, les paires et les fichiers de l'espace de travail) que vous pouvez **télécharger**.

**Restaurer** refait la copie de travail à partir du point de contrôle : c'est une nouvelle copie, l'ancienne est supprimée, l'espace de travail est celui qui avait été enregistré (les fichiers écrits après disparaissent) et les identifiants de l'agent pour les éléments qui existaient alors fonctionnent toujours. L'état précédent est d'abord enregistré comme point de contrôle automatique, s'il y a de la place, de sorte qu'une restauration peut être annulée. Une restauration dure à peu près aussi longtemps que le démarrage d'une exécution (une demi-minute pour un livre de deux mille parties). Vous pouvez restaurer quand l'agent ne travaille pas ; l'agent se restaure lui-même entre deux tours et est informé de ce qui est revenu. Les points de contrôle disparaissent quand l'exécution libère sa copie.

**Revenir en arrière** est une restauration qui ramène aussi la *conversation* en arrière. Une restauration seule laisse l'agent se souvenir d'un travail qui n'est plus dans le livre ; une exécution que vous voulez envoyer dans une autre direction a donc besoin d'un retour en arrière : la copie de travail et l'espace de travail reviennent au point de contrôle, les messages postérieurs à l'endroit où le point de contrôle a été créé sont grisés dans la transcription (vous pouvez toujours les lire, et l'export les contient) et l'agent ne les lit plus, et un avis dit à l'agent ce qui s'est passé, afin qu'il refasse le travail s'il est encore nécessaire. L'exécution doit être en pause ou arrêtée (mettez d'abord en pause un agent qui vous attend) ; vous la **Reprendre** ensuite et elle repart de l'avis. On ne peut revenir en arrière jusqu'à un point de contrôle que tant que sa place dans la conversation en fait encore partie : après un retour en arrière jusqu'à un point de contrôle plus ancien, les suivants (de la conversation annulée) ne peuvent plus qu'être restaurés. Un point de contrôle créé avant l'existence du retour en arrière ne connaît pas sa place et ne peut qu'être restauré. Ce qu'une compaction a fait après le point de contrôle est annulé par le retour en arrière ; l'agent relit les messages que la compaction avait remplacés.

**Revenir à un message.** Vous n'avez pas à choisir un point de contrôle : chaque message que vous avez écrit à l'agent a un bouton **Revenir en arrière** sous lui dans la transcription de l'onglet **Exécution**. Il ramène la conversation à avant ce message : l'agent oublie le message et tout ce qui suit, et la copie de travail et l'espace de travail reviennent au point de contrôle le plus récent créé avant lui (l'exécuteur en crée un avant chaque tour qui change quelque chose, ce qui tombe donc généralement juste au niveau du message). L'état d'une exécution n'est connu qu'à ses points de contrôle ; quand le plus proche est plus ancien que le message, les messages entre ce point de contrôle et le vôtre sont donc oubliés aussi ; la confirmation indique de quel point de contrôle il s'agit et combien de messages disparaissent. Les messages oubliés restent dans la transcription, grisés. Le bouton fonctionne quand l'agent vous attend (il est mis en pause pour cela), est en pause, ou a été arrêté et conservé ; il est désactivé pendant que l'agent travaille. Vous **Reprendre** ensuite l'exécution, et elle repart de l'avis.
<a id="creating-and-editing-an-agent"></a>

## Créer et modifier un agent

**Nouvel agent** ouvre la même fenêtre que **Modifier** :

![La fenêtre d'un nouvel agent](../images/agent-dialog.png)

| Champ | |
|---|---|
| **Nom** | Obligatoire. |
| **Activé** | Un agent désactivé ne peut pas être démarré ; les exécutions qui existent déjà ne sont pas touchées. |
| **Livre** | Le livre sur lequel travaille l'agent, obligatoire. Seuls les livres qui n'ont pas encore d'agent sont proposés, et le livre d'un agent ne peut pas être changé par la suite. Un [agent de lorebook](#lorebook-agents) a ici **Lorebook** à la place, avec les mêmes règles. |
| **Modèle**, **Protocoles** | Le modèle et le protocole avec lesquels l'agent communique. Les deux ensemble, ou aucun des deux ; un agent qui n'en a pas ne peut pas être démarré. |
| **Écrire le livre avec le modèle de l'agent** | Activé (par défaut) : les commandes qui font écrire un modèle (le tour suivant, les swipes, les résumés, ainsi que les commandes d'extensions comme le Lore Generator et l'Arc Outline) utilisent le modèle ci-dessus, quel que soit le modèle de votre livre. Désactivé : elles utilisent le modèle de votre livre (une commande d'extension se rabat sur votre modèle par défaut des [paramètres](account.md) quand le livre n'en a pas). C'est ainsi que vous pouvez combiner des modèles : un modèle puissant qui réfléchit et un autre, moins cher ou plus fluide, qui écrit. Une commande peut toujours désigner un autre profil de modèle de l'agent. |
| **Appels dans une réponse** | Combien des appels que l'agent écrit dans une même réponse sont effectués. *Toutes ensemble, ignorer les règles de lot* : tous les appels sont effectués (le plus rapide). *Ensemble, les commandes marquées Seule à part* (par défaut) : les appels sont effectués ensemble, mais une commande dont la colonne **Lot** indique *Seule*, comme celle qui fait appel à un modèle, est effectuée dans une réponse à part, et l'agent en est informé. *Un appel par réponse* : seul le premier appel est effectué, et l'agent écrit le suivant après avoir lu le résultat ; c'est plus lent (chaque appel est un tour à part entière, avec la réflexion du modèle), mais l'agent peut réagir à chaque résultat. **Une erreur met toujours fin à la réponse**, dans tous les modes : les appels qui suivent celui qui a échoué ne sont pas effectués (on leur répond « non effectué parce qu'un appel précédent a échoué ») et l'agent lit d'abord l'erreur. |
| **Le modèle voit les images** | Cochez cette case quand le modèle accepte les images (l'API du modèle ne l'indique pas, c'est donc à vous de le faire). L'agent dispose alors de `view_image` et vous pouvez joindre des images à vos messages ; sans cette option, il ne reçoit jamais d'image. |
| **Langue** | La langue de tout ce que l'agent lit : les descriptions de ses commandes, leurs résultats et leurs erreurs, ainsi que les textes intégrés de l'exécution (son prompt système par défaut, les avis de l'exécution, le prompt de compactage) lorsqu'ils existent dans cette langue (anglais, japonais, chinois) ; la [langue des prompts](account.md#prompt-language) de vos paramètres ne s'applique pas aux agents. L'anglais est le choix par défaut et le plus sûr, car les commandes et leurs paramètres sont en anglais quelle que soit la langue (les descriptions dans une autre langue mélangent les deux), et les modèles, surtout les petits, utilisent les outils de façon plus fiable ainsi. La liste contient les langues installées dans l'application (une extension peut en ajouter une, comme la localisation chinoise). Elle n'a **rien à voir avec la langue du livre** : l'agent reçoit pour consigne d'écrire le texte du livre dans la langue du livre, qu'il peut lire avec `get-book-info`. Une exécution garde la langue avec laquelle elle a été démarrée ; un changement s'applique à l'exécution suivante. |
| **Commandes destructrices** | Ce qui se passe quand l'agent veut une commande qui modifie ou supprime des données : *Les exécuter*, *Demander d'abord* (une [fenêtre](#asking-you) vous demande de l'approuver) ou *Les refuser*. |
| **Nombre maximal de tours**, **Budget de jetons d'une exécution**, **Context limit** | Limites facultatives d'une exécution. La limite que votre administrateur vous a donnée s'applique dans tous les cas. |
| **Nombre maximal de sous-agents** | Combien de [sous-agents](#sub-agents) l'agent peut faire travailler en même temps, de 0 à 10. Vide ou zéro signifie aucun. |
| **Modèles des sous-agents** | Les [modèles](#models-for-sub-agents) sur lesquels un sous-agent peut tourner, et s'il peut tourner sur le modèle principal. |
| **Compact at (% of context)** | Lorsque le contexte du modèle dépasse cette part de sa limite et que l'agent n'a pas [compacté son travail](#running-a-command-yourself) lui-même, l'exécution le fait : l'agent rédige le résumé de son travail antérieur, qui le remplace. Vide vaut 90, zéro signifie jamais (l'exécution s'arrête alors quand le contexte est plein), sinon de 50 à 99. |
| **Prompt système** | Ce qu'on dit à l'agent d'être. Laissez-le vide et l'agent suit le prompt par défaut (le vôtre dans les [paramètres](account.md#templates), sinon celui de votre administrateur, sinon celui qui est intégré), affiché en gris. L'icône d'information propose **Insérer le modèle par défaut**, qui remplit le champ avec le prompt par défaut pour que vous puissiez en modifier une copie ; videz de nouveau le champ pour suivre le prompt par défaut. |
| **Prompt de compactage** | Ce qu'on demande à l'agent lorsque vous le [`/compact`](#running-a-command-yourself) : rédiger le résumé qui remplace son travail antérieur. Vide, il suit le prompt par défaut, comme le prompt système, avec la même icône d'information. |
| **Instructions (agents.md)** | Vos instructions à l'agent, ajoutées à son prompt à chaque exécution. L'agent peut les lire, jamais les modifier. Vides, elles suivent votre valeur par défaut des [paramètres](account.md#templates), si vous en avez une (elle est affichée en grisé), sinon il n'y en a pas. L'icône d'information propose **Insérer le modèle par défaut**, qui remplit le champ avec votre valeur par défaut pour que vous puissiez en modifier une copie. En dessous, une ligne indique ce que pèsent le prompt, les instructions et les commandes cochées dans **chaque requête**, en jetons (une estimation, à laquelle s'ajoutent les outils pour les fichiers et pour l'exécution, ainsi que les notes du runner). |
| **Commandes autorisées** | Voir ci-dessous. |

![Les prompts de l'agent et les indications du modèle par défaut](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Commandes autorisées

L'agent ne se voit proposer que les commandes que vous cochez. Le tableau liste chaque commande avec son effet (*Destructrice* modifie ou supprime des données, *Non destructrice* ne fait que lire ou ajouter). La case **Sélection** en coche plusieurs d'un coup : **Toutes**, **Aucune** ou **Toutes les non destructrices** (la valeur par défaut d'un nouvel agent), ou un rôle ; si vous cochez vous-même une commande, la sélection devient *Personnalisée*. Le champ **Rechercher des commandes** au-dessus du tableau n'affiche que les commandes qui contiennent tous les mots que vous tapez (dans n'importe quel ordre, dans le nom ou la description) ; la sélection continue de s'appliquer à toutes les commandes, y compris celles qui sont masquées. Les commandes qu'apporte une extension restent autorisées quand l'extension n'est pas chargée, vous ne les voyez simplement pas. La colonne **Lot** indique si la commande est utilisée *Ensemble* avec d'autres appels dans une réponse ou *Seule* (une commande qui fait appel à un modèle, comme `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` ou le compactage, est seule ; voir **Appels dans une réponse** ci-dessus). Toutes les colonnes peuvent être redimensionnées. La colonne **Jetons** indique ce que la définition de la commande (son nom, sa description et ses paramètres) ajoute à chaque requête de l'agent, et la ligne sous les instructions additionne celles des commandes cochées : l'ensemble complet pèse environ 20 000 jetons, une sélection plus petite (un rôle) laisse donc plus de place dans le contexte pour le travail.

![Les commandes autorisées, avec les rôles de la case Sélection](../images/agent-commands.png)

Les rôles sont des ensembles de commandes pour une tâche. Tous peuvent lire le livre et les lorebooks (toutes les commandes qui ne font que lire, celles des extensions comprises), et aucun ne peut supprimer de données :

| Rôle | En plus de la lecture |
|---|---|
| **Auditor** | Rien d'autre : vérifications de cohérence, audits des noms et des termes, rapports. |
| **Gardien du lore** | Crée et met à jour des entrées de lorebook et des lorebooks, leurs étiquettes et leurs sous-lorebooks. |
| **Éditeur** | Modifie des parties et y ajoute du texte, définit leurs champs, tient à jour les résumés (et fait aussi réécrire les résumés par le modèle) ainsi que les informations et les étiquettes du livre. |
| **Rédacteur** | Ajoute des parties et des branches, modifie et ajoute du texte, laisse le modèle écrire le tour suivant (`/next`, `/swipe`), tient à jour les résumés, crée et met à jour des entrées de lorebook pour ce qu'il invente. |

Chaque commande cochée ajoute sa définition à chaque requête ; un rôle est donc aussi le moyen le plus économique d'obtenir un petit prompt pour un modèle peu performant.
<a id="on-a-phone"></a>

## Sur un téléphone

La disposition pour téléphone place les onglets **Agents de livres** et **Agents de lorebooks** dans le tiroir, pour les utilisateurs qui ont le droit d'utiliser des agents, avec à côté de leur nom le nombre d'agents qui ont besoin de vous. Chaque agent est une carte avec son nom, son état et les boutons du tableau (ils passent sur plusieurs lignes). Les fenêtres - la console, la revue, les réglages de l'agent - occupent tout l'écran, et la revue affiche le tableau au-dessus du détail de l'élément. Tout fonctionne comme sur ordinateur, en plus petit. La console est conçue pour le pouce :

![L'onglet Agents sur un téléphone](../images/phone-agents.png)

![La console sur un téléphone](../images/phone-agent-console.png)

![L'onglet Agents sur un téléphone](../images/phone-agents.png)

![La console sur un téléphone](../images/phone-agent-console.png)

- **Les onglets sont des icônes** (exécution, exécutions, espace de travail, points de contrôle, contexte, copie du livre, sous-agents, diagnostics) ; le titre de la fenêtre indique celui qui est ouvert.
- **Pause, Pause now, Resume, Finish et Stop sont des boutons-icônes en bas, et seuls ceux qui peuvent être utilisés à ce moment sont affichés** ; **Review changes** garde ses mots, c'est ce qu'attend une exécution terminée. **Refresh** et **Close** sont des icônes dans l'en-tête.
- **La zone de message tient sur une ligne**, avec les icônes **Envoyer** et **Joindre une image** à côté. La **ligne de commande** (l'icône de terminal) reste masquée jusqu'à ce que vous l'ouvriez, afin que le clavier ne cache pas inutilement la transcription. Les messages de la transcription occupent toute la largeur.
- **Les tableaux deviennent des listes de cartes** : une exécution, un point de contrôle, une commande des réglages de l'agent, un élément de la revue affichent chacun leur nom et leur état, avec les détails dessous et leurs boutons en dessous, à la place des colonnes. Les fichiers de l'espace de travail affichent leur taille sous le nom, et la barre d'outils de l'espace de travail est faite d'icônes. Le tableau du contexte garde le numéro, le nom et les jetons ; le type et la part d'une partie se trouvent sous le texte de la partie que vous choisissez.

- **La barre du haut montre qui vous attend.** Tant que le tiroir est fermé, un nombre rouge dans la barre du haut (à côté du titre de la partie ouverte) compte les agents qui ont besoin de vous, comme le font les pastilles sur les onglets **Agents de livres** et **Agents de lorebooks** dans le tiroir ; touchez-le pour aller à l'onglet des agents qui attendent (les agents de livres d'abord). Il est masqué quand personne n'attend, quand le tiroir est ouvert et dans les deux onglets eux-mêmes.
- **Balayez pour passer d'une partie à l'autre.** Un balayage latéral sur le contenu va à la partie suivante du tiroir (balayage vers la gauche) ou à la précédente (vers la droite). Il ne fait rien quand le tiroir est ouvert ou pendant que l'application verrouille la navigation, et un geste qui commence dans un champ de texte, un tableau ou tout ce qui défile latéralement est laissé à cet élément.

Pour un long travail sur la transcription ou la revue, un écran plus grand reste plus confortable.

<a id="cloning"></a>

## Clonage

**Clone** demande un nom et un livre qui n'a pas d'agent (un lorebook qui n'en a pas, pour un agent de lorebook), et copie la définition de l'agent et ses fichiers (pas ses exécutions) vers un nouvel agent de ce livre. Vous pouvez avoir autant d'agents, clones compris, que votre administrateur l'autorise (cinq, sauf s'il fixe un autre nombre) ; à la limite, **Nouvel agent** et **Clone** sont désactivés et en indiquent la raison.

![Cloner un agent](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Agents de lorebooks

Un **agent de lorebook** travaille sur l'un de vos lorebooks et ses sous-lorebooks, et non sur un livre : il range le lore, fusionne les entrées qui parlent du même sujet, sépare celles qui mélangent plusieurs sujets, complète ce qui manque d'après ce que vous lui dites, copie un lorebook pour commencer une variante, et ainsi de suite. Vous le créez et le lancez dans l'onglet **Agents de lorebooks**, et tout le reste est comme pour un agent de livre : l'exécution, la [console](#the-console), les [points de contrôle](#checkpoints), la [revue](#reviewing-the-result) et le [verrou](#the-book-is-locked).

- **Son lorebook.** Un lorebook a au plus un agent, et le lorebook d'un agent ne peut pas être changé par la suite. Ce peut être le lorebook d'un livre, un sous-lorebook de celui-ci, ou un lorebook qu'aucun livre n'utilise ; l'agent travaille sur lui et sur tous ses sous-lorebooks. Un agent de livre d'un livre qui utilise ce lorebook et l'agent de lorebook ne peuvent pas s'exécuter en même temps : le second est refusé tant que le premier le verrouille.
- **Sa copie.** L'exécution travaille sur une copie cachée du lorebook et de ses sous-lorebooks. Il n'y a pas d'histoire dedans : l'onglet **Copie du lorebook** de la console ne montre que les lorebooks.
- **Ses commandes.** On lui propose les commandes des agents de lorebooks : par défaut celles des lorebooks (lister, lire, chercher, créer, mettre à jour, déplacer, copier, fusionner et supprimer des entrées et des lorebooks, leurs étiquettes et leurs sous-lorebooks) et les commandes de lorebook des extensions (comme celles du Lore Generator). Un administrateur peut en ajouter d'autres qui fonctionnent sans histoire, comme les générateurs de noms, dans Admin → [Agent commands](administration/index.md). La liste des **Commandes autorisées** dans sa fenêtre ne contient que celles-ci.
- **Son prompt.** Un prompt système vide suit un prompt intégré écrit pour les lorebooks (les prompts par défaut de vos réglages et de l'administrateur sont destinés aux agents de livres, ils ne s'appliquent donc pas) ; vos instructions par défaut ne s'appliquent pas non plus. Il écrit les entrées dans la langue des entrées déjà présentes.
- **Reprise du résultat.** La revue liste les lorebooks et les entrées qu'il a modifiés, ajoutés et supprimés, et vous reprenez dans le lorebook ce que vous voulez. Aucune sauvegarde de livre n'est faite : une entrée ou un lorebook supprimé va dans la corbeille.
- **Supprimer le lorebook** supprime son agent.

<a id="content-ratings"></a>

## Classifications du contenu

Un agent ne reçoit que le lore que tous les modèles avec lesquels il peut communiquer ont le droit de recevoir : ses modèles (le principal et ceux de ses [sous-agents](#sub-agents)), et le modèle du livre quand celui-ci n'utilise pas le sien. La **Limite de classification du contenu** la plus stricte parmi eux décide (voir [Classifications du contenu](lorebooks/lorebooks.md#content-ratings)). Les lorebooks classés au-dessus de cette limite restent tels quels dans la copie de travail, mais l'agent ne les voit pas : il ne peut ni les lister, ni les lire, ni les chercher, ni les modifier, ni les supprimer, et la revue n'affiche aucune modification les concernant. Un agent dont les modèles n'ont aucune limite voit tout.

Il en va de même pour les entrées et les [sections](lorebooks/entries.md#sections) classées au-dessus de la limite : l'agent ne lit et ne modifie que les sections qu'il voit (`set-lore-section`, `rename-lore-section`, `delete-lore-section` ; avec une seule section visible, également `update-lore-entry`), les autres restent telles quelles, et il ne peut pas supprimer une entrée qui a des sections qu'il ne voit pas. Quand vous reprenez les modifications, chaque section d'une entrée modifiée est un champ à part (son texte et sa classification), ce qui vous permet de reprendre certaines sections et d'en laisser d'autres.

<a id="lore-notes-of-an-imported-book"></a>

## Notes de lore d'un livre importé

Après avoir [importé](books/story-editor.md#after-an-import) un manuscrit, l'application propose un agent qui relève le lore du livre : **Take lore notes with an agent...** (le même élément se trouve dans le menu des réglages ⚙ d'une histoire, **Analyse**). Elle commence par poser une question :

![La question avant le démarrage de l'agent](../images/lore-notes-confirm.png)

Elle crée ensuite un agent nommé **Lore notes** pour le livre, avec le modèle et le protocole du livre, et le lance (sa console s'ouvre).

- Il lit l'histoire de la première partie à la dernière, quelques parties à la fois, et garde ses notes dans les fichiers de son espace de travail (personnages, lieux, objets, termes) afin de pouvoir continuer après une pause. Les résumés l'aident à s'orienter, les parties sont sa source.
- Il écrit ensuite une entrée pour chaque personnage, lieu, objet, groupe ou terme dans le lorebook du livre (un lorebook est créé pour le livre s'il n'en a pas), avec comme filtre les noms utilisés dans l'histoire, dans la langue du livre. Il ajoute des faits à une entrée existante et n'écrit pas deux fois la même chose.
- Il peut lire l'histoire et les lorebooks et écrire des entrées ; il ne peut pas modifier l'histoire ni rien supprimer.

C'est un agent comme les autres : le livre est [verrouillé](#the-book-is-locked) pendant qu'il travaille, il travaille sur une [copie](#the-working-copy), et ce qu'il a écrit ne vous appartient qu'après que vous l'avez [relu](#reviewing-the-result) et repris. Relisez les entrées avant de le faire : il ne connaît que ce que dit le texte, et un long livre coûte beaucoup de requêtes. Les instructions sont celles de l'agent (**Modifier** les affiche, vous pouvez les changer avant de le relancer). L'agent est refusé quand vous n'avez pas le droit d'utiliser des agents, quand le livre n'a pas de modèle, et quand le livre a déjà un agent (un livre en a un seul).
<a id="the-book-is-locked"></a>

## Le livre est verrouillé

Tant qu'un run d'un agent travaille ou attend votre réponse, **son livre est verrouillé** : vous pouvez le lire, mais rien ne le modifie, de sorte que l'agent ne travaille jamais sur un texte qui bouge sous ses pieds. La liste des livres n'ouvre pas un livre verrouillé, elle vous indique quel agent le détient, et
la génération, la modification, la recherche et le remplacement, les résumés et la suppression du livre sont refusés. Mettez le run en **Pause** ou **Arrêter** pour pouvoir modifier à nouveau le livre ;
un run en pause, arrêté ou terminé ne verrouille pas le livre.

![Un livre sur lequel un agent travaille dans la liste des livres](../images/agent-locked-book.png)

Les **lorebooks du livre** sont verrouillés avec lui : le lorebook utilisé par le livre et ses sous-lorebooks. Dans l'onglet Lorebooks, un tel lorebook est
affiché comme sur un téléphone, en texte brut et sans aucune possibilité de modification, avec une note qui indique quel agent le détient ; **Actualiser** l'affiche de nouveau
en modification après que vous avez mis le run en pause ou l'avez arrêté. Les autres lorebooks ne sont pas concernés. Un run d'un [agent de lorebook](#lorebook-agents) verrouille de la même manière son lorebook et les sous-lorebooks de celui-ci.

<a id="agents-and-folders"></a>

### Agents et dossiers

Un livre rangé dans un [dossier](books/folders.md) sur lequel un agent travaille garde sa place et ses réglages : déplacer ou supprimer un dossier qui le contient, et
modifier un réglage que ce dossier transmet (langue, modèles, point de vue, temps, style, prompts), est refusé, avec le nom du livre
et celui de l'agent. Renommer un dossier ou modifier sa description n'est pas refusé. Un run en pause, arrêté ou terminé relâche le verrou.

![Le lorebook d'un livre sur lequel un agent travaille](../images/agent-locked-lorebook.png)
