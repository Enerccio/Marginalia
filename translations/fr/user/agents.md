---
label: Agents (Experimental)
order: 958
icon: cpu
---

# Agents (Expérimental)

!!!warning Expérimental
Les agents sont nouveaux dans la version 1.4.0 et ont été peu utilisés avec de vrais modèles. Attendez-vous à des aspérités : des appels d'outils qu'un modèle faible rate,
des exécutions qui coûtent plus de tokens que prévu, un écran d'examen qui demande plus de travail qu'il ne devrait, et un comportement qui change
d'une version à l'autre. Votre livre est protégé (l'agent travaille sur une copie, le résultat est examiné et une sauvegarde est faite avant qu'il ne soit
appliqué), mais **gardez votre propre sauvegarde d'un livre avant de reprendre le résultat d'un agent**, fixez un budget de tokens et surveillez les
premières exécutions dans la [console](#the-console). Les signalements de ce qui s'est mal passé sont les bienvenus.
!!!

Un **agent** est un modèle qui travaille seul sur l'un de vos livres, pendant longtemps, en appelant comme outils les [commandes](commands/index.md)
que vous lui autorisez : il peut lire l'histoire, la vérifier par rapport au lorebook et vous faire un rapport. L'onglet **Agents de livres** est
l'endroit où vous les créez, définissez ce que chacun peut faire, démarrez et arrêtez leurs exécutions, leur parlez dans la [console](#the-console) et les clonez.
L'onglet **Agents de lorebooks** est le même, pour les agents qui travaillent sur un lorebook plutôt que sur un livre ; voir [Agents de lorebooks](#lorebook-agents).

**Démarrer** lance l'agent : il travaille en arrière-plan, un tour à la fois, en appelant les commandes que vous avez autorisées et ses propres outils de fichiers, jusqu'à ce qu'il
termine, vous pose une question, atteigne une limite ou que vous le mettiez en pause ou l'arrêtiez (voir [Une exécution](#a-run)). Il travaille sur une [copie](#the-working-copy) cachée du
livre, si bien que votre livre n'est jamais touché pendant qu'il travaille (le livre lui-même est [verrouillé](#the-book-is-locked)) ; quand il a fini, vous
[examinez son résultat](#reviewing-the-result) et reprenez ce que vous voulez.

Les onglets ne sont là que si un administrateur vous a donné la [permission](administration/permissions.md) **Agents** (les administrateurs l'ont
toujours, mais les limites sont les mêmes que pour tout le monde : les valeurs par défaut, sauf s'ils remplissent les réglages de leur propre permission ; un administrateur qui a besoin de plus d'agents, d'exécutions ou de place dans l'espace de travail le règle donc à cet endroit ; une limite modifiée s'applique à une exécution en cours quand celle-ci est mise en pause puis reprise). Sur un téléphone, chaque agent est une carte avec les mêmes boutons ; voir [Sur un téléphone](#on-a-phone).

<a id="the-table"></a>

## Le tableau

| Colonne | |
|---|---|
| **ID de l'agent** | L'identifiant de l'agent. |
| **Nom** | Le nom que vous lui avez donné. |
| **Livre** | Le livre sur lequel l'agent travaille. |
| **Statut** | Ce que fait son exécution : *En cours*, *Vous attend*, *En attente d'approbation*, *Mise en pause*, *En pause*, *Arrêt en cours*, *Arrêtée, résultat gardé*, *Terminée, attend l'examen*, *Appliquée*. Un agent sans exécution indique *À l'arrêt*, ou *Désactivé* quand il est désactivé. |
| **Dernière exécution** | Le moment où la plus récente exécution de l'agent a démarré, *jamais* pour un agent sans exécution. |

![L'onglet Agents](../images/agents-tab.png)

Au-dessus du tableau, deux champs restreignent la liste : **Nom** et **Livre** n'affichent que les agents dont le nom, ou le nom du livre, contient tous les mots que vous tapez, dans n'importe quel ordre et sans tenir compte de la casse. Les en-têtes **Nom**, **Livre**, **Statut** et **Dernière exécution** trient le tableau (appuyez de nouveau pour inverser ; les agents qui n'ont jamais été exécutés viennent en premier quand la dernière exécution est en ordre croissant). Sur un téléphone, un sélecteur **Trier par** au-dessus des cartes les classe par nom, par statut ou par exécution la plus récente en premier.

Les boutons au bout d'une ligne dépendent de l'exécution :

| Bouton | |
|---|---|
| **Démarrer** | Ouvre un menu. **Démarrer immédiatement** : l'agent travaille seul sur sa tâche (ses instructions) et vous avez de ses nouvelles quand il pose une question ou termine. **Démarrer dans la console** : ouvre la [console](#the-console) et demande à l'agent de ne pas encore travailler, mais de vous demander tout de suite ce que vous voulez qu'il fasse ; l'exécution est alors une [conversation](#a-run) qui continue jusqu'à ce que vous appuyiez sur **Terminer**. |
| **Reprendre** | Poursuit une exécution en pause ou arrêtée (affiché à la place de **Démarrer**). Une note facultative à l'intention de l'agent vous est demandée ; voir [Reprendre une exécution](#resuming-a-run). |
| **Pause** | Met en pause une exécution qui travaille ou qui vous attend. |
| **Mettre en pause maintenant** | Affiché pendant que l'agent travaille : le met en pause sans attendre la fin du tour ; voir [Pause et Arrêter](#a-run). |
| **Console** | Ouvre la [console](#the-console) de l'agent. |
| **Arrêter** | Demande s'il faut **garder le résultat** (l'exécution pourra être reprise plus tard) ou **l'abandonner**. |
| **Modifier** | Ouvre l'agent. |
| **Clone** | Copie l'agent ; voir [Clonage](#cloning). |
| **Supprimer** | Déplace l'agent, avec ses exécutions, vers la [corbeille](trash.md). |

Le démarrage est refusé, avec la raison, quand l'agent est désactivé, qu'il n'a pas de modèle ou que vous avez déjà toutes les exécutions que vous pouvez faire travailler en même temps.

![Le menu du bouton Démarrer](../images/agent-start-menu.png)

Un agent a au plus une exécution qui n'est pas finie, et un livre a au plus un agent.
<a id="a-run"></a>

## Une exécution

Une exécution est le travail de l'agent. Il se déroule en tours : le modèle est interrogé une fois, il répond par du texte et/ou des appels à ses outils, les résultats lui sont renvoyés, et ainsi de suite.
Chaque tour est enregistré, ce qui permet de mettre une exécution en pause et de la poursuivre plus tard, même après un redémarrage du serveur. L'agent dispose des commandes que vous avez autorisées et
des outils suivants, qui lui sont propres :

| Outil | |
|---|---|
| Fichiers | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` dans son propre espace de travail (des notes qu'il conserve d'une exécution à l'autre). À côté de l'espace de travail, il voit le fichier en lecture seule `/AGENTS.md`, qui contient vos instructions telles qu'elles étaient au début de l'exécution ; il peut le relire quand il veut, mais jamais le modifier. `list_files` et `grep_files` acceptent un motif de nom (`glob`, par exemple `*.md` ou `chapters/*.md`), `copy_file` copie un dossier avec tout son contenu (un moyen rapide de garder une version des notes), `merge_files` réunit plusieurs fichiers en un seul sans que le texte passe par le modèle (le dernier nom d'un chemin peut être un motif tel que `/chapters/*.md`), `unzip_file` décompresse un [fichier zip](#unpacking-a-zip-file) de l'espace de travail dans un nouveau dossier. `replace_in_file` et `regex_replace_in_file` acceptent aussi un **dossier** comme chemin : ils modifient chaque occurrence dans tous les fichiers texte qu'il contient (uniquement les fichiers dont le nom correspond à `glob`, lorsqu'il est indiqué) et signalent `path: n replacements` pour chaque fichier. Il s'agit d'un **essai à blanc** (rien n'est écrit, le rapport indique ce qui changerait), sauf si l'agent passe `dry_run` à false ; c'est tout ou rien (quand un fichier ne peut pas être écrit, aucun n'est modifié) et l'opération est refusée, sans rien changer, quand plus de `max_files` fichiers (100, sauf si l'agent en indique davantage) seraient modifiés. Un fichier seul peut aussi faire l'objet d'un essai à blanc. `list_command_results` et `save_command_result` conservent le long résultat d'une commande sans que l'agent ait à le réécrire : les dix derniers résultats sont gardés en entier (l'agent voit les longs résultats tronqués), et l'un d'eux est enregistré dans un fichier à partir de son numéro, le plus récent si aucun n'est indiqué ; l'agent transmet ensuite le fichier sous la forme `@file:/path`. |
| `@file:/path` | Ce n'est pas un outil, mais une façon d'en appeler un : un argument texte d'une commande qui est exactement `@file:/notes/chapter.md` est remplacé par le contenu de ce fichier de l'espace de travail de l'agent. L'agent peut ainsi écrire un long texte une seule fois dans un fichier, le vérifier, puis le transmettre à une commande (le résultat montre la référence courte dans l'appel, la commande reçoit le texte). `write_file` et `append_file` l'acceptent aussi comme contenu, ce qui permet de copier un fichier ou de l'ajouter à un autre : un long fichier peut être écrit en plusieurs parties, chacune tenant dans la réponse la plus longue du modèle, puis assemblé de cette façon. |
| `@result` | Comme `@file:`, pour le résultat d'une commande : un argument texte qui est exactement `@result` est remplacé par le résultat entier de la dernière commande appelée par l'agent, `@result:3` par le résultat portant ce numéro (`list_command_results` affiche les numéros). Un texte généré passe d'une commande à la suivante, ou dans `write_file` et `append_file`, sans que l'agent ait à le réécrire. |
| `search_manual`, `read_manual_page` | Cherchent quelque chose dans le manuel utilisateur de Marginalia (les mêmes pages que lit l'assistant d'aide) : le fonctionnement d'un modèle de prompt ou d'une macro, l'effet d'un réglage de lorebook. En lecture seule ; tous les agents en disposent. |
| `view_image` | Regarde un fichier image de son espace de travail (PNG, JPEG, GIF ou WebP) : l'image est montrée au modèle dans le message suivant. Seul un agent dont le modèle est indiqué comme voyant les images (**Le modèle voit les images** dans l'agent) en dispose. Une grande image est réduite avant d'être envoyée, un GIF montre sa première image, et seules les quatre images les plus récentes restent devant le modèle (une plus ancienne devient une note, et l'agent peut la regarder de nouveau). Les images viennent de vous (**Téléverser un fichier**, ou [jointes à un message](#the-console)) ; l'agent ne peut pas en créer. |
| Images pour les commandes | Une commande qui envoie des images à son propre modèle, comme [`generate-lore-entry`](extensions/lore-generator.md#commands), accepte un paramètre `images` : une liste de chemins de fichiers image de l'espace de travail (8 au maximum). C'est le modèle de la commande, et non celui de l'agent, qui doit les voir ; l'agent peut donc transmettre des images même lorsque son propre modèle ne les voit pas. |
| `update_plan` | Sa liste de tâches. |
| `report` | Un constat à votre intention (ce qu'il a trouvé, où, et avec quelle gravité : *Note*, *Avertissement* ou *Problème*). L'agent continue ensuite ; vous lisez les constats dans la [console](#the-console) et dans la [relecture](#reviewing-the-result), séparément de son rapport final. Un constat par appel, 200 au maximum par exécution. |
| `get_run_status` | Le nombre de tours et de tokens utilisés, la quantité de contexte et la longueur de la plus longue réponse qu'il peut écrire ; son plan ; et ses sous-agents : une ligne pour chacun avec son état, son tour, ses tokens, sa dernière action et sa tâche. Ces limites de son modèle sont aussi indiquées à l'agent dans son prompt, il écrit donc un long texte en plusieurs parties. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | Ses [points de contrôle](#checkpoints) : enregistre un point de restauration de la copie de travail et de son espace de travail (avec un libellé), les liste, montre ce qui a changé depuis l'un d'eux (les réglages, les parties, les lorebooks et les entrées du livre qui ont été ajoutés, modifiés ou supprimés, ainsi que les fichiers de l'espace de travail ; avec un chemin, seulement ce fichier ou ce dossier, et pour un fichier texte les phrases qui diffèrent), revient à l'un d'eux (à la fin du tour) et en supprime un dont il n'a plus besoin. |
| `get_sync_report` | Seulement après une reprise qui a intégré des modifications de votre part : liste de nouveau ce que vous avez modifié dans le livre pendant que l'exécution était en pause et ce qui en a été reporté dans la copie de l'agent, voir [Reprendre une exécution](#resuming-a-run). |
| `request_compaction` | Compacte son propre contexte : à la fin du tour, il rédige le résumé de son travail antérieur, comme avec `/compact`. Il lui est demandé d'enregistrer d'abord ses notes dans un fichier. Voir [Quand le contexte se remplit](#running-a-command-yourself). |
| `ask_user` | Une question pour vous. L'exécution attend (*Vous attend*). |
| `finish` | Son rapport : l'exécution est *Terminée*. Le rapport est affiché comme motif de l'état. |

Comment une exécution termine une phase de travail :

- **Vous attend :** l'agent a répondu sans appeler d'outil, ou vous a demandé quelque chose. Répondez-lui dans la [console](#the-console).
- **Terminée :** l'agent a appelé `finish` (dans une exécution que vous avez lancée *immédiatement*). Une exécution que vous avez lancée *dans la console* est une conversation : le rapport de l'agent vous parvient comme une question, l'exécution attend votre prochain message, et seul **Terminer** dans la console (ou **Arrêter**) y met fin. Le résultat d'une exécution *Terminée* attend votre [relecture](#reviewing-the-result).
- **En pause**, avec le motif : la limite de tours, le budget de tokens ou la limite de contexte est atteint, le modèle n'a pas pu être interrogé (une erreur du
  fournisseur, votre limite sur l'IA), ou le serveur a été redémarré. **Reprendre** repart du dernier tour complet, voir [Quand le serveur s'arrête](#when-the-server-stops).
- **Failed :** le moteur d'exécution lui-même a échoué ; le motif indique pourquoi.

**Pause** prend effet entre deux tours : la requête au modèle et les appels en cours se terminent d'abord. Cela peut prendre
du temps (un modèle lent, une longue génération), c'est pourquoi il existe **Mettre en pause maintenant** : ce bouton annule la requête au modèle, dont la réponse est jetée, ainsi que l'appel
en cours, répond aux appels du tour qui n'ont pas été effectués en les signalant comme tels, et l'exécution passe *En pause* en un instant. Ce qu'aurait coûté la requête
abandonnée est perdu ; reprenez comme d'habitude. **Arrêter** fait de même : il n'attend pas la requête ou l'appel en cours, ils sont annulés et l'exécution se termine aussitôt
(conservée ou abandonnée selon votre choix).

![La question posée à l'arrêt d'une exécution](../images/agent-stop.png)

Une commande en cours reçoit l'ordre de s'arrêter, et une commande conçue pour pouvoir être arrêtée (celles qui écrivent avec un modèle, la recherche et le remplacement) se termine aussitôt et laisse ce qu'elle avait
fait jusque-là. Une commande qui ne peut pas être arrêtée peut encore aller jusqu'au bout ; dans les deux cas, l'agent est informé qu'on ne sait pas si l'appel a été effectué et, quand il reprend, il vérifie l'état avec une commande
de lecture. Les commandes des sous-agents sont annulées de la même façon quand l'exécution est mise en pause, arrêtée ou reçoit un message à traiter immédiatement.

Pendant que l'agent attend qu'une place se libère auprès de son modèle (voir [Un modèle, plusieurs agents](#one-model-several-agents)), il est *En cours* ; **Pause** ou **Arrêter** met fin aussitôt à cette attente.
<a id="the-console"></a>

## La console

**Console** ouvre une fenêtre sur la dernière exécution de l'agent, avec huit onglets : **Exécution**, **Exécutions**, **Espace de travail**, **Points de contrôle**, **Contexte**, **Copie du livre**, **Sous-agents** et **Diagnostics**.

![Une exécution lancée dans la console : l'agent demande quoi faire](../images/agent-console-start.png)

**Exécution** affiche la *transcription* : ce que vous avez dit à l'agent, ce qu'il a répondu (les deux en [Markdown](https://commonmark.org/help/), si bien que les listes, les titres et l'emphase apparaissent comme tels), et chaque commande ou outil de fichier qu'il a appelé, replié sur une ligne avec les
arguments (cliquez dessus pour les voir ainsi que le résultat, affiché en texte brut). Quand le modèle envoie son **raisonnement** (ce qu'il a pensé avant de répondre), un bloc *Raisonnement* replié le montre avant la réponse, et le fichier téléchargé le contient. Que vous en receviez ou non dépend du modèle et du serveur : celui-ci doit le transmettre, et le raisonnement doit être activé sur votre IA. Pendant qu'une requête est en cours, la console affiche ce que le modèle a écrit jusque-là (son raisonnement, déplié pour que vous puissiez le suivre, et son texte) dans un bloc marqué *Au travail...* à la fin de la transcription, au-dessus des messages en attente ; il est remplacé par les vrais blocs quand le tour est terminé. Tant qu'il est affiché, la console lit l'exécution deux fois par seconde, sinon toutes les deux secondes. Seul l'agent lui-même est montré ainsi, pas ses sous-agents, et ce que le modèle écrit à l'intérieur d'un appel (un long fichier, par exemple) n'apparaît que lorsque le tour est terminé. Chaque message porte, à droite de sa première ligne, l'heure à laquelle il a été écrit (l'heure du jour, avec la date s'il s'agit d'un autre jour ; survolez-la pour voir l'horodatage complet), ce qui vous permet de savoir combien de temps l'agent a travaillé et quand il s'est arrêté. L'état de l'exécution, le **contexte** (le nombre de tokens utilisés par la dernière requête par rapport à la limite du modèle, pour voir à quel point l'exécution est proche d'une pause), les tours et les tokens consommés (ainsi que le budget de tokens, s'il y
en a un) restent au-dessus, et la zone où écrire votre message en dessous, pendant que la transcription défile. Ce que l'agent attend figure dans la transcription à l'endroit où il l'a écrit, dans une bulle à part qui y reste quand l'exécution continue :

![La console pendant que l'agent travaille : un message de l'auteur attend dans la file](../images/agent-console-run.png)

- une **Question de l'agent**, quand l'exécution est à l'état *Vous attend* ; écrivez la réponse dans la zone et appuyez sur **Envoyer** (ou **Ctrl+Enter**), et l'agent poursuit ;
- un **Rapport de l'agent**, quand il a appelé `finish`.

![La question d'un agent, avec les réponses qu'il suggère](../images/agent-console-question.png)

![Le rapport de l'agent à la fin d'une conversation](../images/agent-console-report.png)

![La question d'un agent, avec les réponses qu'il suggère](../images/agent-console-question.png)

![Le rapport de l'agent à la fin d'une conversation](../images/agent-console-report.png)

La ligne au-dessus de la transcription indique l'état de l'exécution et ses chiffres : les tours, la taille du contexte par rapport à son plafond, la **Limite de réponse** (le nombre maximal de tokens que le modèle de l'agent peut écrire en une réponse ; un appel qui en demande davantage est coupé, c'est pourquoi l'agent écrit les longs textes en plusieurs parties) et le total des tokens. Quand l'agent a établi un plan (`update_plan`), un bouton **Plan** indiquant les étapes faites sur le total (**Plan 2/5**) y apparaît ; il ouvre les étapes dans une fenêtre contextuelle, chacune marquée *Terminée*, *En cours* ou *À faire*. Quand il a signalé des constats (`report`), un bouton **Constats** avec leur nombre (**Constats 3**) les ouvre de la même façon, chacun avec sa gravité. Les constats sont conservés avec l'exécution : ils sont donc toujours là après une pause, un redémarrage, et quand vous consultez une exécution plus ancienne dans l'historique ; le fichier Markdown d'une exécution (**Télécharger**) les contient dans une section **Constats**.

![Le plan de l'agent](../images/agent-console-plan.png)

![Les constats de l'agent](../images/agent-console-findings.png)

Dans une conversation, vous pouvez aussi écrire pendant que l'agent **travaille**. Le message est **mis en file d'attente** : il apparaît sous forme de bulle en pointillés à la fin de la transcription, et l'agent
le lit dès que le tour en cours est terminé : la requête déjà partie vers le modèle et les appels qu'il a faits s'achèvent d'abord, et la requête suivante contient déjà
votre message (plusieurs messages en attente sont transmis ensemble, en un seul). Quand il ne doit même pas attendre cela, appuyez sur le
petit bouton **Envoyer maintenant** (éclair) de la bulle : l'agent abandonne le tour en cours (la requête au modèle est annulée, une commande qui attendait votre approbation
est refusée, les appels non effectués sont marqués comme ignorés) et lit ensuite votre message. Le bouton **corbeille** à côté retire le message tant que l'agent ne
l'a pas encore lu (de même pour une commande en attente). Les commandes déjà exécutées restent acquises. Les messages et les commandes en attente sont conservés après un redémarrage du serveur (ils sont lus quand vous reprenez l'exécution), et
une exécution qui n'est pas une conversation (lancée *immédiatement*) n'accepte pas de messages pendant qu'elle travaille.
<a id="running-a-command-yourself"></a>

### Exécuter une commande vous-même

Sous la transcription se trouve la ligne de commande de l'application (celle de l'onglet du récit : tapez `/`, la liste et l'aide de la commande apparaissent au-dessus) avec ce que vous pouvez exécuter sur l'agent : `/compact`, `/clear-workspace` et les
[commandes que l'agent peut appeler](#allowed-commands) qui ne font que lire ou ajouter des données (une commande qui modifie ou supprime des données n'est pas proposée, elle vous demanderait de confirmer
dans une fenêtre du livre, dont une exécution ne dispose pas). C'est vous qui exécutez la commande, pas l'agent : il est informé, dans un message de votre part, que vous l'avez exécutée et de ce qu'elle a répondu
(et que ce qu'il a lu auparavant est peut-être périmé si la commande a modifié la copie de travail), de sorte qu'il ne croit jamais avoir fait un appel qu'il n'a pas fait. Elle fonctionne comme un message :
là où l'exécution attend (*Vous attend*) ou est *En pause*, la commande s'exécute immédiatement et l'exécution reste en l'état ; là où une [conversation](#the-console) travaille, elle est
mise en file d'attente, sous la forme d'une bulle en pointillés marquée *Commande*, et s'exécute à la fin du tour de l'agent, là où l'agent aurait attendu (l'agent ne poursuit pas pour autant).
Le petit bouton **Exécuter maintenant** sur la bulle abandonne la série en cours de l'agent, exécute la commande et laisse l'agent reprendre à partir de là. Une commande qui prend du temps
bloque la zone de saisie : attendez qu'elle se termine avant d'écrire à l'agent.

![Une commande de l'auteur dans la console : /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** libère le contexte. On demande à l'agent de lire tout ce qui précède et d'écrire un résumé (ce que vous avez demandé, ce qui est fait, ce qu'il a trouvé,
ses notes et son plan, ce qu'il s'apprêtait à faire) ; ce résumé remplace tout ce qui le précède dans ce que le modèle lit. Dans la transcription, vous continuez à voir l'ensemble,
et le résumé sous la forme d'un bloc replié, **Résumé du travail précédent** ; l'export le conserve aussi. Le texte placé après la commande, le cas échéant, indique ce sur quoi le résumé doit insister.
La requête est celle de l'agent lui-même et ses jetons sont comptés dans l'exécution. La question posée à l'agent est son **Prompt de compactage** : celui de l'agent, sinon votre
prompt par défaut dans les [Settings](account.md#templates), sinon celui de l'administrateur, sinon celui qui est intégré. Si le contexte est déjà si plein que la requête ne
tient pas, les messages les plus anciens en sont exclus (le résumé indique combien). Faites-le avant que le contexte soit plein, la ligne de consommation montre à quel point il s'en approche. Juste après le compactage, le contexte affiché est une estimation de ce que contiendra la requête suivante (le résumé, le prompt système et les définitions des outils) ; la première réponse du modèle ensuite la remplace par le nombre réel.

**Le contexte qui se remplit.** Dès que le contexte du modèle dépasse 75 % de son plafond, l'agent reçoit un avis après chaque série (un message de l'exécution, que vous voyez dans la
transcription) : à quel point il est plein, et qu'il doit enregistrer ce qu'il ne doit pas perdre dans un fichier de son espace de travail, mettre à jour son plan et appeler `request_compaction`. Au-delà de 90 %, l'avis indique que l'exécution
s'arrête quand le contexte est plein. Si l'agent ne compacte pas avant que le contexte dépasse le seuil **Compact at** de sa définition (90 % sauf indication contraire de votre part), l'exécution le fait d'elle-même : c'est le même compactage, le résumé commence par « compacted automatically » et l'agent ne reçoit pas d'avertissement en plus. Un compactage qui échoue ne change rien, l'agent en est informé, et l'exécution ne réessaie que quelques séries plus tard. Le compactage que demande l'agent est le même que le vôtre (son **Prompt de compactage**, voir [Creating and editing an agent](#creating-and-editing-an-agent), ses jetons sont comptés dans l'exécution) ; s'il échoue, rien n'est modifié et l'agent en est informé.
Les avis nécessitent un plafond de contexte : le plus bas entre le plafond de l'agent et les limites de son modèle.

**Un appel que le serveur du modèle n'a pas pu lire.** Lorsqu'un modèle écrit un long texte à l'intérieur d'un appel, sa réponse peut s'arrêter au milieu du texte (la limite d'*une réponse*, les **reply tokens** du protocole ou les **max completion tokens** de l'IA, est atteinte, une valeur par défaut du serveur s'applique quand aucun des deux n'est défini, ou bien le modèle s'arrête tout simplement ; le contexte, aussi plein soit-il, est une autre limite), et le serveur refuse l'appel incomplet (« Failed to parse tool call arguments as JSON »). Redemander avec la même conversation produirait la même erreur, l'exécution ne se contente donc pas de se mettre en pause : l'agent est informé dans la transcription que sa dernière réponse n'a pas pu être utilisée et que rien n'a été fait, et qu'il doit écrire les longs textes dans un fichier de son espace de travail en plusieurs étapes plus petites ; puis on l'interroge de nouveau, jusqu'à trois fois de suite. S'il continue d'échouer, l'exécution se met en pause, et ce qui lui a été dit reste dans la transcription, de sorte qu'un clic sur **Reprendre** pose une question différente de celle qui a échoué. Il en va de même pour un sous-agent.

Un appel qui a été coupé mais qui est parvenu à l'application (le résultat de l'appel indique « not valid JSON ... cut off in the middle ») reste dans la transcription tel que le modèle l'a écrit, ce qui vous permet de le lire, mais il est renvoyé au modèle avec des arguments vides : sinon, un serveur qui relit les appels précédents refuserait toutes les requêtes suivantes, et l'exécution ne pourrait pas continuer sans revenir en arrière.

**Appels qui s'emballent.** Un modèle peut tomber dans une boucle et écrire le même appel des centaines de fois dans une seule réponse ; les résultats rempliraient le contexte avant la requête suivante. L'exécution effectue au plus 32 appels d'une réponse, et la répétition d'un appel qui ne fait que lire (le même outil avec les mêmes arguments, dans la même réponse) n'est effectuée qu'une fois. Les appels laissés de côté ne figurent pas dans la transcription, et l'agent reçoit un avis qui le signale.

**Tourner en rond.** Un modèle peut aussi se répéter au fil de nombreuses réponses : la même consultation (lister des fichiers, lister des lorebooks...) avec le même résultat, série après série, sans aboutir nulle part. L'exécution surveille ce comportement. Quand l'agent enchaîne des séries qui ne font que consulter, ne changent rien et sont identiques à des séries antérieures (mêmes appels, mêmes résultats), il est informé à la troisième que rien n'a changé. S'il continue, à la cinquième ses outils lui sont retirés pour une requête : il doit répondre en texte simple ce qu'il était en train de faire et ce qui le bloque, et l'exécution **se met en pause** avec cette réponse comme dernier message, afin que vous voyiez pourquoi il était bloqué au lieu de payer pour cent séries de plus. **Reprendre** (ou lui écrire) lui rend ses outils et remet le compte à zéro. Une série au cours de laquelle quelque chose a changé, ou pendant que des sous-agents travaillent, n'est pas comptée. Un sous-agent qui se répète est arrêté de la même façon, et ce qu'il a dit constitue sa réponse à l'agent qui l'a lancé.

**`/clear-workspace [what to keep]`** supprime les fichiers et tous les dossiers de l'[espace de travail](#the-working-copy) de l'exécution (après votre confirmation, comme avec le bouton de l'espace de travail). Indiquez à la suite ce
qu'il faut conserver, séparé par des espaces : des fichiers, des dossiers (avec tout ce qu'ils contiennent) ou des motifs tels que `*.md` ou `chapters/*.md`, un chemin contenant des espaces entre guillemets
(`/clear-workspace /notes.md "/my drafts" *.png`). Les dossiers situés au-dessus d'un fichier conservé restent. Si un élément nommé n'existe pas, rien n'est supprimé. `/AGENTS.md` et les points de contrôle ne font
pas partie de l'espace de travail et ne sont jamais touchés. L'agent est informé de ce qui a été supprimé et de ce qui a été conservé. Dans la transcription, une commande que vous avez exécutée est une bulle contenant la commande et ce qu'elle a répondu.

Quand le modèle de l'agent voit les images (voir [Creating and editing an agent](#creating-and-editing-an-agent)), **Joindre une image** se trouve à côté d'**Envoyer** : choisissez un fichier PNG, JPEG, GIF ou WebP, ou collez une image depuis le presse-papiers
dans la zone de message (**Ctrl+V**), et elle attend au-dessus de la zone (la croix la retire) jusqu'à l'envoi. Un message peut être accompagné de huit images au maximum ; le texte peut être vide.
Les images sont enregistrées dans le dossier **uploads** de l'espace de travail (un nom déjà pris reçoit un numéro : `map-2.png`), dans le respect des limites et des règles de l'espace de travail,
et le modèle les voit avec votre message. Supprimez-les dans l'onglet **Espace de travail** quand vous n'en avez plus besoin.

Les boutons du bas sont **Pause**, **Reprendre** et **Arrêter**, qui font ce qu'ils font dans le tableau, et **Terminer**, qui met fin à une exécution qui vous attend (son travail est fini, *Terminée*).

La fenêtre consulte l'exécution toutes les deux secondes tant qu'elle est ouverte ; **Actualiser** le fait immédiatement. L'onglet **Exécution** montre la dernière exécution qui n'a pas été abandonnée, de sorte qu'une exécution terminée ou en échec peut encore y être lue jusqu'à ce que l'agent en démarre une nouvelle ; les exécutions plus anciennes sont dans **Exécutions**.

**Exécutions** est l'historique de l'agent : toutes les exécutions qu'il a eues, la plus récente en premier, avec sa date, son statut, ses séries, ses jetons et son résultat. Utilisez l'œil pour **ouvrir** une
exécution dans l'onglet **Exécution** et relire ses étapes et son rapport (l'exécution que vous ouvrez y reste jusqu'à ce que vous en ouvriez une autre), la flèche pour
**télécharger** sa transcription sous forme de fichier Markdown (ce qui a été dit et quand, chaque commande avec ses arguments et son résultat, le rapport, les conversations des sous-agents), et la corbeille pour la **supprimer**.
Une exécution supprimée va dans la [corbeille](trash.md). Une exécution en cours ne peut pas être supprimée, arrêtez-la d'abord. Les exécutions que vous avez arrêtées et **abandonnées** sont elles aussi
dans la liste, vous pouvez donc lire ce qu'elles ont fait ou les supprimer ; l'onglet **Exécution** ne les montre que lorsque vous les ouvrez.

![L'onglet Exécutions](../images/agent-runs.png)

**Espace de travail** montre les fichiers de l'agent : ses notes et ses rapports, qu'il conserve d'une exécution à l'autre. Cliquez sur un dossier pour y entrer (**Haut** permet de remonter), cliquez sur un
fichier texte pour le lire, utilisez les flèches pour télécharger un fichier ou la corbeille pour le supprimer, et **Vider** supprime tout (des notes périmées induisent en erreur une nouvelle exécution).
**Nouveau dossier** crée un dossier dans celui qui est ouvert et **Téléverser un fichier** y place un fichier de votre ordinateur, ce qui vous permet de remettre à l'agent
un cahier des charges, un guide de style ou un brouillon. Les mêmes règles s'appliquent que pour les fichiers de l'agent : les noms ne peuvent pas contenir `\ < > : " | ? *`, se terminer par un point
ou une espace, ni être trop longs ou trop profonds, les limites de taille des fichiers et de nombre de fichiers s'appliquent, et un fichier téléversé doit être un texte (UTF-8),
car l'agent ne sait lire que du texte, une image (PNG, JPEG, GIF ou WebP, reconnue d'après le contenu du fichier et non d'après son nom ;
jusqu'à 5 Mo, et elle compte dans le total et dans le nombre de fichiers comme n'importe quel fichier) ou un fichier zip (jusqu'à 10 Mo, conservé tel quel ; l'agent le décompresse, voir [ci-dessous](#unpacking-a-zip-file)). Un téléversement ne remplace jamais un fichier : supprimez d'abord l'ancien.
Les fichiers ne peuvent pas être modifiés pendant que l'agent travaille, mettez-le d'abord en pause. L'espace de travail a des limites de taille totale, de taille par fichier et de nombre de fichiers, que votre administrateur peut définir dans votre [autorisation](administration/permissions.md#settings-of-a-permission) ; la ligne
sous le tableau indique la quantité utilisée. Le nom `AGENTS.md` à la racine est pris par vos instructions, que l'agent voit à cet endroit (le fichier ne peut être ni écrit ni supprimé).

![L'onglet Espace de travail](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Décompresser un fichier zip

Téléversez un fichier zip dans l'onglet **Espace de travail** (**Téléverser un fichier**) quand l'agent doit travailler sur de nombreux fichiers à la fois, par exemple les chapitres d'un brouillon, et demandez-lui de le décompresser : l'agent dispose de l'outil `unzip_file`, qui décompresse `/uploads/draft.zip` dans le nouveau dossier
`/uploads/draft` (ou dans un dossier qu'on lui indique ; ce dossier ne doit pas encore exister). La décompression se fait en entier ou pas du tout, et une archive n'est jamais considérée comme fiable :

- Seuls les fichiers texte (UTF-8), les images (PNG, JPEG, GIF, WebP) et les fichiers zip sont conservés. Les autres entrées sont laissées de côté et nommées dans la réponse faite à
  l'agent. Un fichier zip contenu dans l'archive est enregistré, jamais décompressé de lui-même.
- Les fichiers doivent tenir dans la place disponible dans l'espace de travail (taille totale, taille par fichier, nombre de fichiers), sinon rien n'est décompressé.
- Une archive contenant une entrée qui remonte au-dessus du dossier (`../x`) ou qui commence par `/` est refusée en entier, tout comme une archive contenant deux fois le même nom (y compris
  avec une simple différence de majuscules), un nom désignant à la fois un fichier et un dossier, plus de 5 000 entrées, ou une archive chiffrée ou endommagée.
- Une bombe zip est refusée : une archive qui, une fois décompressée, dépasse ce que l'espace de travail peut contenir, ou plus de 100 fois sa propre taille.

<a id="sub-agents"></a>

## Sous-agents

Un agent peut confier un travail à un **sous-agent** : un assistant doté de sa propre conversation, qui accomplit une tâche et répond par un texte. Il dispose des commandes et des fichiers de l'agent (ou du modèle sur lequel il tourne, voir [ci-dessous](#models-for-sub-agents)) et travaille sur la même copie de travail et le même espace de travail (ce qu'il modifie dans le livre reste), mais il ne connaît pas la conversation de l'agent, qui doit donc tout dire dans la tâche. L'intérêt est que ce que le sous-agent lit et essaie reste hors du contexte de l'agent : vérifier un chapitre, passer les noms en revue, rédiger un passage.

Réglez **Nombre maximal de sous-agents** dans l'[agent](#creating-and-editing-an-agent) pour indiquer combien peuvent travailler en même temps. Zéro (la valeur par défaut) signifie aucun : l'agent n'est même pas informé de leur existence.

- Avec **un seul**, l'agent lance un sous-agent et attend (il est *en pause*) que celui-ci ait terminé ; l'appel renvoie sa réponse.
- Avec **plusieurs**, le lancement d'un sous-agent rend la main aussitôt et l'agent peut continuer, en lancer d'autres, les consulter (`agent_status`), attendre une réponse (`await_agent`) ou en arrêter un (`cancel_agent`). L'appel qui atteint la limite attend que l'un d'eux ait fini et renvoie ce qui s'est terminé.

Règles valables dans les deux cas :

- Un sous-agent **lit tout l'espace de travail mais n'écrit que dans son propre dossier**, `/tmp/sub1`, `/tmp/sub2`... (ce dossier est créé au démarrage du sous-agent, et ce qu'une exécution précédente avait laissé dans un dossier du même nom est supprimé). Sa réponse y est enregistrée sous `result.md` : quand une longue réponse est affichée tronquée, l'agent la lit en entier dans ce fichier. Vous trouvez les fichiers dans l'onglet **Espace de travail** ; ils comptent dans le quota de l'espace de travail et restent jusqu'à ce que vous le vidiez.
- Un sous-agent tourne sur le modèle principal de l'agent, sauf si l'agent en demande un autre, voir [Modèles des sous-agents](#models-for-sub-agents).
- Une commande d'un sous-agent qui modifie des données suit le réglage **Commandes destructrices** de l'agent : avec *Demander d'abord*, la même [fenêtre](#asking-you) vous interroge, et ce sous-agent attend votre réponse (mettre l'exécution en pause revient à la refuser).
- Un sous-agent ne peut **pas lancer de sous-agents**, terminer l'exécution, vous poser de question ni créer de points de contrôle ; il termine en répondant par un texte.
- Tout est compté dans l'**unique budget de l'exécution** : tours, tokens, limites du modèle. Un sous-agent qui atteint une limite échoue et le signale ; l'agent se heurte alors à la même limite.
- Le nombre de requêtes envoyées simultanément au modèle correspond à la valeur **Requests to the model at once** que vous a attribuée votre administrateur (une si rien n'est défini) : avec une seule, l'agent et son sous-agent parlent au modèle à tour de rôle.
- Les appels qui modifient le livre ou l'espace de travail sont exécutés un par un, quel qu'en soit l'auteur, si bien que deux sous-agents n'écrivent jamais au même instant. Évitez tout de même de demander à deux d'entre eux de modifier la même partie.
- **Mettre l'exécution en pause met aussi les sous-agents en pause.** Ils s'arrêtent à leur prochain point stable (entre deux requêtes ou deux appels, immédiatement si vous demandez une pause immédiate), et ce qu'ils ont dit et fait est conservé avec l'exécution ; **Reprendre** repart donc exactement de là où tout en était : les sous-agents poursuivent leur conversation, et un appel de l'agent qui en attendait un (`await_agent`, ou `spawn_agent` avec une limite d'un) attend de nouveau, comme si de rien n'était. Un sous-agent qui avait terminé avant la pause est toujours là pour que l'agent puisse l'interroger. Arrêter une exécution en la conservant a le même effet ; l'abandonner, restaurer un point de contrôle (le livre dans lequel travaillaient les sous-agents est remplacé), ou encore le fait que l'agent termine ou vous pose une question, met fin à leur travail pour de bon. Un agent qui termine son tour alors que des sous-agents travaillent encore en est averti une fois ; s'il recommence, ils sont arrêtés.
- Leurs conversations ne figurent pas dans l'onglet **Exécution**. L'onglet **Sous-agents** de la console les affiche : choisissez-en un en haut pour lire ce que l'agent lui a dit, ce qu'il a dit, les commandes qu'il a appelées avec leurs résultats et la façon dont il a terminé (la réponse qu'il a donnée, ou la raison de son échec ou de son annulation), dans les mêmes blocs que la transcription. L'onglet suit l'exécution pendant qu'elle travaille, et il montre aussi les sous-agents d'une exécution plus ancienne (choisissez d'abord cette exécution dans l'onglet **Exécutions**). Un appel `spawn_agent` dans l'onglet **Exécution** comporte un bouton **Sous-agent** qui ouvre sa conversation. Une conversation sur laquelle l'agent est revenu en arrière (un retour en arrière) est grisée et marquée *oublié par l'agent*. Le **téléchargement** de l'exécution (dans l'onglet **Exécutions**) comporte une section pour chaque sous-agent, avec sa tâche, son état et tous les messages et appels.

![L'onglet Sous-agents](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modèles des sous-agents

L'agent a un **modèle principal**, choisi en haut de la boîte de dialogue. Sous **Modèles des sous-agents**, vous pouvez en ajouter d'autres, par exemple un modèle bon marché qui se contente de lire ou un modèle à la plume fluide qui rédige. Chacun a un **rôle** (son nom), une **description** (quand l'utiliser : l'agent la lit pour choisir), son IA et son protocole, une **limite de contexte** facultative, et ce qu'il a le droit d'utiliser :

![Un modèle pour les sous-agents](../images/agent-models.png)

- **Can use commands and tools.** Désactivé, un sous-agent sur ce modèle répond seulement par du texte : il ne reçoit ni commandes ni outils.
- **Limit the commands.** Désactivé, un sous-agent sur ce modèle dispose des commandes de l'agent. Activé, il n'a que celles que vous cochez, et parmi celles-ci uniquement celles auxquelles l'agent a droit (les commandes autorisées de l'agent restent la limite supérieure). Les outils pour les fichiers ne sont pas des commandes, chaque sous-agent les possède donc. Le modèle principal a le même réglage, pour les sous-agents qui tournent sur lui (le bouton **Modifier** de sa ligne).

L'agent connaît les rôles, les descriptions et les commandes de chaque modèle, et lance un sous-agent sur l'un d'eux avec le `profile` de `spawn_agent` ; ne pas l'indiquer revient à choisir son propre modèle. La case à cocher **Les sous-agents peuvent tourner sur le modèle principal** (cochée par défaut) permet, une fois décochée, de supprimer ce dernier choix : l'agent doit alors nommer un autre modèle, et s'il n'y en a aucun, il ne reçoit aucun outil pour les sous-agents. Un sous-agent a les limites de son propre modèle (la quantité qu'il peut lire et la longueur maximale de sa réponse), et l'onglet **Sous-agents** ainsi que les diagnostics indiquent sur quel modèle chacun a tourné.

<a id="one-model-several-agents"></a>

## Un modèle, plusieurs agents

Un serveur local n'a souvent qu'un seul emplacement (un seul GPU) : demandez-lui deux réponses à la fois et les deux avancent au ralenti ou dépassent le délai d'attente. Le réglage **Connexions** du [modèle](inference-providers.md#general-settings) (1, sauf si vous en définissez davantage) fait passer toutes les requêtes à tour de rôle, dans leur ordre d'arrivée : les requêtes de vos agents, celles des agents d'autres utilisateurs et votre propre écriture dans la fenêtre de l'histoire. Une exécution qui attend reste *En cours*, et une **Pause** ou **Arrêter** met fin à l'attente immédiatement. Entre deux réponses du modèle, un agent n'occupe aucune connexion, votre génération peut donc s'intercaler.
<a id="when-you-are-not-there"></a>

## Quand vous n'êtes pas là

Un agent qui a besoin de vous, qui a terminé ou qui a échoué le signale aux écrans ouverts de l'application (la pastille sur l'onglet, une notification). Quand aucun de vos écrans n'est ouvert, il peut aussi envoyer un court message à une adresse que vous indiquez dans les [Réglages](account.md), si un administrateur vous a accordé la [permission *Notifications*](administration/permissions.md) (les administrateurs l'ont) (« Message to a URL when an agent needs you ») : votre sujet **ntfy** (l'application ntfy sur le téléphone l'affiche aussitôt), une URL de message **Gotify** ou un webhook **Discord** ; choisissez le **Format** que le service attend. **Envoyer un message de test** l'essaie avec ce qui se trouve dans les champs. Le message nomme l'agent et dit ce qu'il veut (« vous attend », « a terminé », « demande l'approbation de la commande ... », « a échoué », « a été mis en pause : raison ») dans votre langue. **Aussi quand l'application est ouverte** l'envoie dans tous les cas.

C'est le serveur qui appelle l'adresse : un administrateur peut donc désactiver cette fonction pour tout le monde (Admin, *Agents*), et seules les adresses sur Internet sont appelées, sauf si l'administrateur a aussi coché **Autoriser les adresses de cette machine et des réseaux privés** dans votre permission : pour un ntfy ou un Gotify sur la même machine ou sur votre propre réseau, demandez-le. Le message de test indique quand l'adresse est refusée. Traitez l'adresse comme un mot de passe lorsqu'elle contient un secret : quiconque la connaît peut lire ce qui est envoyé. Le serveur ne l'écrit jamais dans son journal, les redirections ne sont pas suivies, et seuls `http` et `https` sont appelés.

<a id="asking-you"></a>

## Quand l'agent vous sollicite

Quand l'agent a besoin de vous, vous en êtes averti où que vous soyez dans l'application :

- un **nombre sur l'onglet Agents** compte les agents qui vous attendent, et le bouton **Console** d'un tel agent est mis en évidence ;
- une **notification** apparaît avec un bouton **Ouvrir** qui ouvre la console de cet agent.

L'agent a besoin de vous quand il *vous demande quelque chose ou attend votre prochain message*, vous demande d'**approuver une commande**, a *terminé*, a *échoué*, ou
s'est *mis en pause de lui-même* (une limite est atteinte, le modèle n'a pas pu être interrogé, le serveur a été redémarré). Une pause que vous avez demandée ne compte pas.

Les agents travaillent pendant votre absence : cela ne dépend donc pas de l'ouverture de l'application. Le nombre est là quand vous vous reconnectez, et chaque fenêtre
de navigateur que vous avez ouverte reçoit la notification. Ouvrir la console de l'agent l'efface (les autres fenêtres se mettent à jour).

Quand l'agent est réglé sur **Demander d'abord** et veut exécuter une commande qui modifie ou supprime des données, l'exécution s'arrête sur *En attente d'approbation* et une fenêtre
s'affiche par-dessus la console avec la commande et ses arguments. **Approuver** la laisse s'exécuter, **Refuser** indique à l'agent que vous avez refusé, et il continue.
Mettre en pause ou arrêter l'exécution (ou arrêter le serveur) ne compte pas comme un refus : rien n'est dit à l'agent, et quand vous cliquez sur **Reprendre**, la fenêtre revient pour la même commande. La commande agit toujours sur la [copie](#the-working-copy) du livre. Si la console est
fermée, la fenêtre est là dès que vous l'ouvrez.

![La fenêtre qui demande l'approbation d'une commande](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Quand le serveur s'arrête

L'arrêt du serveur met d'abord en pause les exécutions en cours, comme le fait **Mettre en pause maintenant** (cela donne quelques secondes au serveur) : la requête et l'appel en cours sont abandonnés, l'exécution est *En pause* avec la raison « The server was stopped », et un **Reprendre** la relance. Si le serveur est tué ou plante, le démarrage suivant met en pause les exécutions qu'il trouve en cours (« Interrupted by a restart of the server »). Tout ce que l'exécution a fait est conservé : les tours enregistrés, la copie, l'espace de travail, ainsi que les messages et les commandes que vous aviez mis en file d'attente. Ce qui est perdu, c'est le tour qui n'était pas terminé. La reprise traite l'appel dans lequel se trouvait l'exécution :

- Un appel qui **n'avait pas commencé** (il attendait votre approbation, ou son tour après un autre appel) est refait : une commande qui nécessite votre approbation vous la redemande. Un appel qui ne fait que lire est lui aussi refait.
- Un appel qui **avait commencé à modifier quelque chose** a pu être exécuté en partie : l'agent est informé que son résultat est inconnu et le vérifie avec un outil de lecture avant de le répéter ; les appels suivants sont marqués comme non effectués.
- Une commande de votre part qui était en cours à l'arrêt du serveur se poursuit quand l'exécution reprend. `/compact` et `/clear-workspace` sont relancées ; toute autre commande qui avait commencé n'est **pas** relancée (elle a pu être exécutée en partie) : l'agent en est informé et vérifie. Les messages et les commandes arrivés après elle sont transmis comme d'habitude.
- Le plan de l'agent et les résultats de ses commandes (`list_command_results`, `@result`) sont également conservés, si bien que l'agent les retrouve après le redémarrage.
- Les appels d'un sous-agent qui étaient en suspens sont traités comme ceux de l'agent : ceux qui n'avaient pas commencé sont effectués, celui qui avait commencé lui est signalé comme « outcome unknown », et un sous-agent qui attendait votre approbation la redemande.
- Si le serveur est **tué** (`kill -9`, une coupure de courant) pendant qu'une commande est en cours, la commande meurt avec lui ; ce qu'elle a fait correspond à la description ci-dessus.

<a id="the-working-copy"></a>

## La copie de travail

Chaque exécution travaille sur une **copie de votre livre** et de ses lorebooks, que l'application crée au lancement de l'exécution : les messages, les résumés, les tags et les réglages
tels qu'ils sont à ce moment-là, ainsi que le lorebook avec ses sous-lorebooks. La copie est masquée : elle ne figure pas dans les listes de livres et de lorebooks. Tout ce que
fait l'agent, il le fait sur la copie ; votre livre reste tel qu'il était.

Quand l'option **Écrire le livre avec le modèle de l'agent** de l'agent est activée (par défaut), la copie reçoit aussi le **modèle de l'agent** (l'IA et le protocole de son profil de modèle principal) à la place de l'IA et du protocole de votre livre, à chaque lancement
ou reprise de l'exécution. Ainsi, les commandes qui écrivent avec un modèle (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, les résumés) et les commandes de modèle des extensions (le Lore Generator, l'Arc Outline) utilisent le modèle de l'agent même lorsque votre livre est réglé sur un autre modèle, ou sur aucun ;
un `profile` nommé dans l'appel reste prioritaire. Quand le réglage est désactivé, elles utilisent le modèle du livre. Il ne s'agit pas d'une modification de votre livre : la relecture ne la liste pas, et l'application du résultat laisse l'IA et le protocole de votre livre tels qu'ils sont.

La copie est placée dans le [dossier](books/folders.md) de votre livre, de sorte que l'agent écrit avec les réglages que définissent les dossiers (langue,
modèles de prompt, point de vue, temps, style et prompts), comme le fait le livre. La copie ne fait pas partie du contenu du dossier : elle n'y est pas
comptée et le travail effectué dessus ne change pas la date de *dernière modification* du dossier. La copie suit le livre si vous le déplacez pendant que l'exécution est en pause.
L'application du résultat ne déplace jamais votre livre.

Une exécution en pause conserve sa copie et y retravaille quand vous la reprenez. Une exécution *Terminée*, ou que vous avez arrêtée et conservée, la garde jusqu'à ce que vous
[repreniez son résultat ou l'abandonniez](#reviewing-the-result). Quand l'exécution est *Échouée*, que vous abandonnez son résultat, ou que ses modifications sont appliquées, la copie est définitivement supprimée, et l'exécution suivante
en crée une nouvelle à partir du livre tel qu'il est alors.
<a id="resuming-a-run"></a>

## Reprendre une exécution

Une exécution en pause ou conservée ne verrouille pas votre livre : vous pouvez donc le modifier entre-temps. Quand vous cliquez sur **Reprendre** pour l'exécution, sa copie de travail rattrape ce que vous avez fait :

- Ce que vous avez modifié et que l'agent n'a pas touché (une partie, une entrée de lorebook, un réglage, une étiquette...) est reporté dans la copie. Une partie que vous avez ajoutée y entre aussi, et l'agent peut s'appuyer dessus ; ce que vous avez supprimé est supprimé de la copie.
- Ce que vous et l'agent avez tous deux changé, chacun en un texte différent, **reste tel que l'agent l'a** : rien de ce que l'agent a fait n'est perdu. C'est un [conflit](#reviewing-the-result) que vous résolvez quand vous examinez le résultat, avec les deux textes sous les yeux.
- Ce que vous avez modifié et que l'agent a supprimé reste supprimé, et ce que vous avez supprimé et que l'agent a modifié reste dans la copie ; l'examen montre les deux.

Aucun clic n'est nécessaire : la synchronisation fait partie de la reprise, et elle prend un instant (quelques secondes quand vous avez modifié des centaines d'éléments). L'état de la copie avant celle-ci est enregistré sous forme de [point de contrôle](#checkpoints) automatique. L'agent est informé de ce qui s'est passé, avec les noms sous lesquels il connaît les éléments, par un message au moment où il poursuit (« While the run was paused the user changed the book... »), et il peut redemander avec `get_sync_report`.

**Un conflit ne disparaît pas tout seul.** Chaque reprise compare de nouveau la copie avec le livre ; le conflit est donc signalé à nouveau, et l'agent en est de nouveau informé, à chaque reprise, jusqu'à ce que vous le résolviez : en modifiant votre côté du livre (pour adopter le texte de l'agent, ou revenir à ce qu'il était), ou lors de l'examen.

**Une note à la reprise.** **Reprendre** ouvre une petite fenêtre avec un champ *Note pour l'agent (facultative)*. Ce que vous y écrivez est la première chose que l'agent lit quand il poursuit, après le compte rendu des modifications que vous avez apportées au livre. Ce champ sert à changer de direction (« ne touche pas au lorebook », « commence par le chapitre 3 ») et, contrairement à un message dans une conversation, il fonctionne pour toutes les exécutions, y compris celles qui n'attendent pas vos messages. Laissez-le vide pour reprendre comme avant.

![Reprendre une exécution avec une note](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Examiner le résultat

Quand une exécution est *Terminée* (ou que vous l'avez arrêtée avec **Arrêter et garder le résultat**), la ligne de l'agent et la console comportent un bouton **Examiner les modifications**. Il ouvre une fenêtre avec tout ce que l'agent a modifié, comparé avec votre livre **tel qu'il est maintenant**, à raison d'une ligne chacun. Quand l'agent a fait des constats, ils sont énumérés au-dessus des modifications (**Findings (3)**), de sorte qu'un audit qui n'a rien modifié a tout de même quelque chose à montrer :

![Examiner le résultat d'une exécution](../images/agent-review.png)

- **Book :** son nom, sa description, sa langue, son point de vue, son temps de narration, son style, ses modèles, le nombre de versions conservées par partie, ses étiquettes et les données qu'une extension conserve dans le livre (un plan d'arc narratif, le suivi des personnages).
- **Part :** une partie dont l'agent a modifié le texte, les instructions, le décor de la scène, le personnage de point de vue, les personnages présents ou le résumé, une partie qu'il a écrite, une partie qu'il a supprimée. Les variables qu'une génération conserve avec une partie (et les données des extensions) sont reprises avec elle, sous la forme du champ **Données**.
- **Lorebook** et **Entry :** un lorebook ou une entrée que l'agent a créé, modifié (y compris déplacé, renommé, ou avec d'autres étiquettes ou d'autres sous-livres) ou supprimé.
- **Annotation :** une [note](books/annotations.md#annotations-and-agents) sur un passage d'une partie que l'agent a créée, modifiée (la note, le type, le statut) ou supprimée.

Cochez les lignes voulues, puis **Appliquer les modifications choisies**. Les boutons au-dessus de la liste cochent **all** (toutes), **aucun**, **only new parts** (la nouvelle branche écrite par l'agent, rien d'autre), **only annotations** ou tout ce qui est **without conflicts**. Une ligne qui en nécessite une autre (une nouvelle partie a besoin de la partie qu'elle suit si celle-ci est nouvelle aussi) l'entraîne avec elle quand vous la cochez, et perd celles qui la suivent quand vous la décochez. Cliquez sur une ligne pour la voir à droite : le texte actuel de votre livre et le texte qui sera écrit, **que vous pouvez modifier** avant d'appliquer. Si vous n'écrivez rien, c'est le texte de l'agent qui est appliqué.

Votre livre a pu changer depuis le début de l'exécution (vous pouvez le modifier dès que l'exécution n'est plus en train de travailler). Ce que vous seul avez modifié ne figure pas dans la liste et reste en place. Ce que vous avez tous les deux changé de la même façon ne constitue pas un changement. Ce que vous avez tous les deux changé en des textes **différents** est un **conflit** : il est d'abord décoché, et quand vous le cochez, le texte que vous voyez à droite remplace le texte du livre. **Utiliser celle du livre** place le texte du livre dans la zone (la ligne ne change alors rien pour ce champ), **Utiliser celle de l'agent** remet celui de l'agent ; vous pouvez aussi écrire le résultat vous-même. Une ligne qui ne peut pas être reprise (la partie qu'elle suit, ou le lorebook dans lequel elle se trouve, a été supprimé de votre livre) l'indique et ne peut pas être cochée.

![Un conflit lors de l'examen](../images/agent-review-conflict.png)

Sous les textes, **Différences** montre ce qui change **mot à mot** : ce qui n'est que dans le livre actuel est barré en rouge, ce qui n'est que dans le texte à appliquer est en vert (l'affichage suit ce que vous écrivez dans la zone). Pour un conflit, on voit aussi ce que l'agent a modifié et ce que vous avez modifié depuis le début de l'exécution, chacun par rapport au livre tel qu'il était alors, ce qui permet de savoir qui a fait quoi. Une ligne où l'agent a modifié plus d'une chose (une partie dont le texte et le décor de la scène ont changé, une entrée avec un nouveau contenu et une nouvelle note) comporte une case **Prendre cette modification** à côté de chacune d'elles : décochez-en une pour appliquer la ligne sans elle, le livre conserve alors sa propre valeur pour ce champ. La place d'une partie dans l'histoire va avec la partie et n'a pas de case, et ce que l'agent a créé ou supprimé est pris ou laissé dans son ensemble. **Afficher dans la copie** (sur une ligne que l'agent a créée ou modifiée) ouvre la [copie du livre](#the-copy-of-the-book) à cette partie ou à cette entrée, pour la lire à sa place.

![Les différences d'un conflit, mot à mot](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Les données que les extensions conservent (JSON)

Les extensions conservent leurs propres données dans un livre, dans ses parties, ses lorebooks et ses entrées (le plan d'un arc, le suivi des personnages, les variables d'une génération). Ce sont des données JSON, et la révision les affiche **mises en forme** avec la ligne
**Fusionner les données JSON** à côté du texte qui sera appliqué. Les données ne sont pas reprises d'un seul bloc : ce que seul l'agent a modifié est pris chez l'agent, ce que seul votre livre a modifié reste, et ce que les deux ont modifié à des
**endroits différents** est assemblé endroit par endroit. Il n'y a conflit que lorsque les deux ont donné des valeurs différentes au **même** endroit (l'ordre des clés ne compte pas) ; tant que vous n'avez pas décidé, c'est la version de l'agent qui y est utilisée.

**Fusionner les données JSON** ouvre une fenêtre avec les données des trois versions superposées sous forme d'arbre : *Au début de l'exécution*, *Dans le livre actuellement*, l'*Agent* et le *Résultat*, chacun dans une colonne, avec une marque indiquant ce qui a changé
et où (l'agent, le livre, les deux, un conflit). Seuls les endroits modifiés sont affichés (décochez **Seulement ce qui a changé** pour les voir tous) ; un endroit n'est ouvert que lorsque vous l'ouvrez, si bien qu'un gros document ne pose aucun problème.

![Les données d'une extension superposées](../images/agent-json-merge.png)

- Sélectionnez un endroit et prenez ses données dans une version (**Utiliser celle de l'agent**, **Utiliser celle du livre**, **Utiliser celle du début de l'exécution**), choisissez **Omettre** (la clé ou l'élément ne figure pas dans le résultat), ou **Put together from
  inside** (les endroits qu'il contient décident, chacun pour soi). Une clé ou un élément qu'une seule version possède est copié dans le résultat en le prenant dans cette version. Prendre un objet ou une liste entière dans une version l'emporte sur ce que vous aviez choisi
  à l'intérieur, mais pas définitivement : reconstituez-le à partir de l'intérieur et vos choix reviennent.
- Les éléments d'une **liste** n'ont pas de nom, ils sont donc mis en correspondance d'après ce qu'ils sont : d'abord les données identiques, puis le même `uuid`, `id` ou `name`, puis ceux qui se ressemblent le plus, et ce qui reste, en même nombre et
  du même type, est considéré comme modifié. Quand la supposition est fausse, utilisez **Séparer** pour scinder un élément en ceux de chaque version, ou **Associer à…** pour le relier à un autre élément avec lequel le premier n'a aucune version en commun.
- **Ouvrir** (ou un double clic) permet de travailler sur un seul endroit : le chemin au-dessus de l'arbre vous ramène en arrière.
- L'onglet **Texte** affiche sous forme de texte les données de l'endroit ouvert : vous pouvez **edit** les données de l'agent, les autres sont en lecture seule (le livre, le début de l'exécution, le résultat), et **Afficher la différence avec** marque ce qui diffère mot
  par mot. Ce que vous écrivez est vérifié en tant que JSON lorsque vous revenez à l'arbre, changez ce qui est affiché, ouvrez un autre endroit ou prenez le résultat ; si ce n'est pas du JSON valide, vous restez où vous êtes, on vous indique ce qui ne va pas, et rien n'est
  modifié. Un texte valide remplace les données de l'agent à cet endroit et tout ce qu'il contient est comparé à nouveau.
- **Recommencer** oublie ce que vous avez décidé et écrit ; **Prendre le résultat** transmet le résultat à la révision, où il devient le texte à appliquer (la ligne reste telle que vous l'avez laissée tant que la révision est ouverte).

La révision propose aussi **Utiliser celle de l'agent** et **Utiliser celle du livre** pour un tel champ, pour prendre l'une des deux telle quelle, et **Recommencer** pour revenir aux données assemblées.

![Les données du plan d'arc dans la révision, avec Fusionner les données JSON](../images/agent-review-json.png)

Un lorebook utilisé par d'autres livres est marqué **Partagé** : la modification porte sur le lorebook lui-même, les autres livres la reçoivent donc aussi. Il est décoché au départ.

L'application se fait sur le livre **directement** : les parties conservent leurs adresses, les autres livres conservent leurs liens vers un lorebook, et ce que l'agent a supprimé va à la corbeille. Une **sauvegarde du livre tel qu'il était** est d'abord effectuée
(elle figure parmi les sauvegardes du livre, avec ses lorebooks), et les modifications sont faites toutes ensemble ou pas du tout. **Afficher la branche où l'agent s'est arrêté** fait aussi passer le livre sur la branche où se trouvait l'agent, lorsqu'elle fait
partie de ce que vous avez appliqué. Les résumés des parties modifiées sont périmés, comme après une modification à la main ; les résumés de l'agent sont repris tels quels.

Une fois les modifications appliquées, l'exécution est *Appliquée* et sa copie ainsi que ses points de contrôle sont supprimés. **Abandonner le résultat** jette la copie et laisse le livre tel quel. Tant que vous n'avez pas fait l'un des deux, l'agent a une exécution inachevée et
ne peut pas en démarrer une autre.

<a id="the-copy-of-the-book"></a>

### La copie du livre

L'onglet **Copie du livre** affiche le livre sur lequel l'agent travaille, en lecture : l'**histoire**, une branche à la fois (choisissez la branche en haut ; chaque partie avec son numéro, de quel swipe il s'agit parmi ceux qui suivent la même partie, son nombre de mots, la mise en place de la scène,
le point de vue et, repliés, ses instructions et son résumé), et les **lorebooks** avec leurs entrées (choisissez-en une pour voir son contenu, sa note, ses étiquettes et ses réglages). Ce n'est pas une fenêtre de votre livre : rien ne peut y être modifié, aucune sauvegarde n'est
faite de la copie et aucune extension ne voit de livre ouvert. La copie est lue quand vous ouvrez l'onglet et quand vous appuyez sur **Actualiser**, y compris pendant que l'agent travaille, elle montre donc ce que l'agent a écrit jusque-là. Elle est disponible tant que l'exécution dispose de sa copie
(pas après que le résultat a été appliqué ou abandonné).

![L'onglet Copie du livre](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnostic

L'onglet **Diagnostics** dénombre ce que l'exécution a fait à partir de sa transcription, pour découvrir ce qu'il faut à un agent de la part de ses outils et de son prompt. Il fonctionne pour n'importe quelle exécution, même ancienne (choisissez-la d'abord dans **Exécutions**), et il est établi quand vous ouvrez l'onglet et quand vous appuyez sur **Actualiser**.

![L'onglet Diagnostics](../images/agent-diagnostics.png)

- **Vue d'ensemble** : les tours et les appels, le nombre d'appels qui ont échoué, le temps du modèle, des appels et des pauses (un intervalle de 30 minutes ou plus entre deux étapes est une pause, pas du travail), le contexte à son maximum et à la fin, les tokens, les compactages, vos messages et les avis que l'exécuteur a donnés à l'agent (un appel illisible, trop d'appels, un contexte plein).
- **Outils** : pour chaque outil, les appels, les erreurs, les résultats qui ont été tronqués, la fréquence à laquelle il a été le seul appel d'un tour, les caractères écrits par l'agent, combien d'appels ont passé un texte sous la forme `@file:` ou `@result`, combien ont écrit en toutes lettres un texte long (300 caractères ou plus) et combien d'entre eux l'ont copié d'un résultat que l'agent venait de recevoir, les tokens de ses résultats (approximativement, d'après les caractères), la part dans l'ensemble des résultats, le résultat le plus long et le temps.
- **What the requests reported** : enregistré pendant que l'exécution travaille, donc uniquement pour les exécutions faites après l'ajout de cette fonction (une exécution plus ancienne indique qu'elle n'en a pas) : combien de temps les requêtes ont attendu le premier mot (le serveur lisant le prompt, un temps court signifie donc que son cache était chaud), combien de temps les réponses ont mis à s'écrire et à combien de tokens par seconde, quelle part du prompt le serveur n'a pas relue (le cache ; llama.cpp et OpenAI l'indiquent), quelle part des réponses était du raisonnement, pourquoi les réponses se sont terminées (`length` signifie que la limite d'une réponse l'a coupée), les appels écrits par le modèle qui n'ont pas été effectués (répétitions, limites, règles de traitement par lots), le temps que les requêtes ont attendu une place, les résumés écrits et ce qu'ils ont coûté, et la même chose pour chaque bloc de 25 tours.
- **What the model wrote** : les caractères des arguments, du texte à côté des appels et du raisonnement, au total et pour chaque bloc de 25 tours avec le temps du modèle, pour voir où va sa sortie et s'il a cessé d'utiliser `@file` à un moment donné. **Longest arguments** affiche le début des plus gros appels, avec le chemin dans le cas d'un outil de fichiers.
- **Rounds lost to a pattern** : le même outil appelé tour après tour (trois fois ou plus), marqué quand une recherche l'a immédiatement précédé ; et les appels refaits avec les mêmes arguments. Cela montre où un outil qui accepte plusieurs éléments, ou davantage d'appels dans une seule réponse, économiserait des tours.
- Les **Errors** avec les arguments du premier appel qui a reçu chaque message (pour voir ce que le modèle a envoyé quand un appel a échoué), les **biggest results**, les **slowest rounds**, les **compactions** et les **sub-agents** avec les outils que chacun a appelés.

**Télécharger** donne le rapport en Markdown, **Télécharger le JSON** en JSON, **Copier** place le Markdown dans le presse-papiers. Les temps sont les intervalles entre les lignes enregistrées, ils sont donc approximatifs : le temps d'une réponse inclut l'attente d'une place libre auprès du modèle.
<a id="the-context"></a>

### Le contexte

L'onglet **Contexte** montre ce que le modèle lit avec sa **prochaine requête**, décomposé, pour que vous puissiez voir où passent les tokens et comprendre pourquoi un agent se comporte bizarrement. Il est établi quand vous ouvrez l'onglet et quand vous appuyez sur **Actualiser** (et non pendant que l'exécution travaille : il compte les tokens de chaque partie).

- Trois graphiques : les **types de parties** par rapport à la limite du contexte (le prompt de l'agent, vos instructions, les notes du runner, les définitions des outils, le résumé d'une compaction, vos messages, les réponses de l'agent, les résultats de ses appels, et ce qui reste libre), **chaque partie dans l'ordre où elle est envoyée** (une barre pour chacune, de la couleur de son type : un outil dont la description est énorme ou un résultat qui remplit le contexte saute aux yeux), et le **contexte à chaque réponse du modèle** : une barre empilée de ce dont il était composé (les mêmes types, estimés), la taille que le modèle a **déclarée** sous forme de ligne et la limite sous forme de ligne pointillée. Là où la ligne est au-dessus des barres, le modèle a compté plus que l'estimation (images, format du fournisseur) ; une barre qui redescend correspond à une compaction ou à un retour en arrière.
- Un **tableau des parties** avec le type, le nom, les tokens et la part du contexte. Choisissez une ligne pour lire **exactement le texte envoyé au modèle** pour cette partie : une section du message système, la description et les paramètres d'un outil, un message, les arguments d'un appel ou son résultat.
- **Télécharger** donne le contexte entier dans un seul fichier Markdown (le message système avec ses sections, chaque outil avec sa description et son schéma, la conversation message par message, chaque texte dans un bloc de code), **Copier** place le même texte dans le presse-papiers.

![L'onglet Contexte](../images/agent-context.png)

Les tailles des parties sont des estimations ; le nombre déclaré par le modèle est le nombre réel (la requête et sa réponse). Dans le graphique des réponses, le prompt, les instructions et les outils sont tels qu'ils sont maintenant (une réponse plus ancienne a pu en avoir d'autres si vous les avez modifiés), la conversation est telle qu'elle était à ce moment-là : un résumé a remplacé ce qui le précédait, et ce qu'un retour en arrière a annulé a disparu des réponses qui suivent (une compaction elle-même annulée par un retour en arrière n'est pas rétablie, les barres qui la suivent sont un peu trop petites). Le message système et les outils sont ceux que la prochaine requête utiliserait, si bien qu'une modification du prompt, des instructions ou des commandes autorisées apparaît immédiatement. Les messages sont la transcription telle qu'elle est enregistrée, sans ce qu'une reprise ajoute (un « continue », les réponses aux appels qu'une interruption a laissés en suspens). Le raisonnement ne fait pas partie du contexte (il n'est pas renvoyé au modèle) et les images apparaissent sous leur nom de fichier. Ce qu'une compaction a remplacé n'est pas non plus dans le contexte ; l'onglet **Exécution** et le téléchargement depuis **Exécutions** le contiennent toujours.

<a id="checkpoints"></a>

## Points de contrôle

Un **point de contrôle** est un point de restauration de la copie de travail de l'exécution (les parties, les résumés, les lorebooks et les données des extensions, avec les identifiants donnés à l'agent) et de
l'espace de travail de l'agent, pour qu'un travail qui a mal tourné puisse être annulé : l'agent revient en arrière avec `checkpoint_restore`, ou vous le faites dans l'onglet **Points de contrôle** de la console. Qui les crée :

- **Début de l'exécution**, créé quand l'exécution commence. Il n'est jamais supprimé par rotation.
- **Automatique**, créé par le runner avant un tour dans lequel l'agent appelle quelque chose qui peut modifier le livre ou l'espace de travail (une commande qui n'est pas une simple lecture, ou un outil de fichiers qui écrit), et seulement si quelque chose
  a changé depuis le dernier point de contrôle. Les cinq derniers sont conservés ; le plus ancien disparaît quand un nouveau est créé.
- **Fait exprès**, par l'agent avec `checkpoint` (il a pour consigne d'en créer un avant une étape risquée) ou par vous avec **Enregistrer un point de contrôle**. Ils restent jusqu'à leur suppression.

![L'onglet Points de contrôle](../images/agent-checkpoints.png)

Tous les points de contrôle d'une exécution se partagent un **quota** que l'administrateur définit dans la [permission](administration/permissions.md#settings-of-a-permission) (100 MB si le champ est vide). Une partie en est réservée aux points automatiques, pour que
l'agent ne puisse pas tout consommer ; un point de contrôle fait exprès qui ne rentre pas est **refusé**, rien n'est supprimé à l'insu de celui qui l'a demandé. L'agent reçoit alors la liste et supprime ce dont il n'a pas besoin
(pas le point de contrôle du début, ni le plus récent) ; vous pouvez supprimer n'importe lequel dans l'onglet. Chacun est une archive (un ZIP contenant le livre en JSON, les paires et les fichiers de l'espace de travail) que vous pouvez **télécharger**.

**Restaurer** recrée la copie de travail à partir du point de contrôle : c'est une nouvelle copie, l'ancienne est supprimée, l'espace de travail est celui qui a été enregistré (les fichiers écrits après disparaissent) et les identifiants dont dispose l'agent pour les éléments
qui existaient alors fonctionnent toujours. L'état précédent est d'abord enregistré comme point de contrôle automatique, s'il y a de la place, afin qu'une restauration puisse être annulée. Une restauration prend à peu près autant de temps que le début d'une exécution (une demi-minute pour un livre
de deux mille parties). Vous pouvez restaurer pendant que l'agent ne travaille pas ; l'agent, lui, restaure entre deux tours et on lui indique ce qui est revenu. Les points de contrôle disparaissent quand l'exécution abandonne sa copie.

**Revenir en arrière** est une restauration qui ramène aussi la *conversation* en arrière. Une restauration seule laisse à l'agent le souvenir d'un travail qui n'est plus dans le livre, donc une exécution que vous voulez envoyer dans une autre direction nécessite un retour en arrière : la copie de travail et l'espace de travail reviennent au point de contrôle, les messages postérieurs à l'endroit où le point de contrôle a été créé sont grisés dans la transcription (vous pouvez toujours les lire, et l'export les contient) et l'agent ne les lit plus, et un avis indique à l'agent ce qui s'est passé, pour qu'il refasse le travail s'il est toujours nécessaire. L'exécution doit être en pause ou arrêtée (mettez d'abord en pause un agent qui vous attend) ; vous cliquez ensuite sur **Reprendre** et elle continue à partir de l'avis. On ne peut revenir à un point de contrôle que tant que sa place dans la conversation en fait encore partie : après un retour à un point de contrôle antérieur, les points ultérieurs (ceux de la conversation annulée) peuvent seulement être restaurés. Un point de contrôle créé avant l'existence du retour en arrière ne connaît pas sa place et peut seulement être restauré. Ce qu'une compaction a fait après le point de contrôle est annulé avec le retour en arrière ; l'agent lit de nouveau les messages que la compaction avait remplacés.

**Revenir à un message.** Vous n'êtes pas obligé de choisir un point de contrôle : chaque message que vous avez écrit à l'agent a un bouton **Revenir en arrière** en dessous, dans la transcription de l'onglet **Exécution**. Il ramène la conversation avant ce message : l'agent oublie le message et tout ce qui le suit, et la copie de travail et l'espace de travail reviennent au point de contrôle le plus récent créé avant ce message (le runner en crée un avant chaque tour qui modifie quelque chose, il se trouve donc généralement juste au niveau du message). L'état d'une exécution n'est connu qu'à ses points de contrôle ; quand le plus proche est plus ancien que le message, les messages entre ce point de contrôle et le vôtre sont donc oubliés eux aussi ; la confirmation indique de quel point de contrôle il s'agit et combien de messages disparaissent. Les messages oubliés restent dans la transcription, grisés. Le bouton fonctionne quand l'agent vous attend (il est alors mis en pause), est en pause, ou a été arrêté et conservé ; pendant que l'agent travaille, il est désactivé. Vous cliquez ensuite sur **Reprendre**, et l'exécution continue à partir de l'avis.
<a id="creating-and-editing-an-agent"></a>

## Créer et modifier un agent

**Nouvel agent** ouvre la même fenêtre que **Modifier** :

![La fenêtre d'un nouvel agent](../images/agent-dialog.png)

| Champ | |
|---|---|
| **Nom** | Obligatoire. |
| **Activé** | Un agent désactivé ne peut pas être lancé ; ses exécutions existantes ne sont pas touchées. |
| **Livre** | Le livre sur lequel l'agent travaille, obligatoire. Seuls les livres qui n'ont pas d'agent sont proposés, et le livre d'un agent ne peut pas être changé ensuite. Un [agent de lorebook](#lorebook-agents) a ici **Lorebook** à la place, avec les mêmes règles. |
| **Modèle**, **Protocoles** | Le modèle et le protocole avec lesquels l'agent dialogue. Les deux, ou aucun ; un agent qui n'en a pas ne peut pas être lancé. |
| **Écrire le livre avec le modèle de l'agent** | Activé (par défaut) : les commandes qui font écrire quelque chose à un modèle - le tour suivant, les swipes, les résumés et les commandes d'extensions comme le Lore Generator et l'Arc Outline - utilisent le modèle ci-dessus, quel que soit celui de votre livre. Désactivé : elles utilisent le modèle de votre livre (une commande d'extension se rabat sur votre modèle par défaut des [Settings](account.md) quand le livre n'en a pas). C'est ainsi que vous mélangez les modèles : un modèle puissant qui réfléchit et un autre, moins cher ou à la plume plus fluide, qui écrit. Une commande peut toujours désigner un autre profil de modèle de l'agent. |
| **Appels dans une réponse** | Combien des appels que l'agent écrit dans une même réponse sont effectués. *Toutes ensemble, ignorer les règles de lot* : tous les appels (le plus rapide). *Ensemble, les commandes marquées Seule à part* (par défaut) : les appels sont effectués ensemble, mais une commande dont la colonne **Lot** indique *Seule*, comme une commande qui fait un appel à un modèle, est effectuée dans une réponse à part, et l'agent en est informé. *Un appel par réponse* : seul le premier appel est effectué et l'agent écrit le suivant après avoir lu le résultat ; c'est plus lent (chaque appel constitue un tour à lui seul, avec la réflexion du modèle), mais l'agent peut réagir à chaque résultat. Une **erreur met toujours fin à la réponse**, dans tous les modes : les appels qui suivent celui qui a échoué ne sont pas effectués (ils reçoivent la réponse « not made because an earlier call failed ») et l'agent lit d'abord l'erreur. |
| **Le modèle voit les images** | Cochez cette case quand le modèle accepte les images (l'API du modèle ne l'indique pas, c'est donc à vous de le faire). L'agent dispose alors de `view_image` et vous pouvez joindre des images à vos messages ; sans cela, il ne reçoit jamais d'image. |
| **Langue** | La langue de tout ce que l'agent lit : les descriptions de ses commandes, leurs résultats et leurs erreurs, ainsi que les textes intégrés de l'exécution (son prompt système par défaut, les avis de l'exécution, le prompt de compactage) lorsqu'ils existent dans cette langue (anglais, japonais, chinois) ; la [langue des prompts](account.md#prompt-language) de vos réglages ne s'applique pas aux agents. L'anglais est la valeur par défaut et le choix le plus sûr, car les commandes et leurs paramètres sont en anglais quelle que soit la langue (les descriptions dans une autre langue mélangent les deux), et les modèles, surtout les petits, utilisent les outils de façon plus fiable ainsi. La liste contient les langues installées dans l'application (une extension peut en ajouter une, comme la localisation chinoise). Cela n'a **rien à voir avec la langue du livre** : on demande à l'agent d'écrire le texte du livre dans la langue du livre, qu'il peut lire avec `get-book-info`. Une exécution conserve la langue avec laquelle elle a été lancée ; un changement s'applique à l'exécution suivante. |
| **Commandes destructrices** | Ce qui se passe quand l'agent veut utiliser une commande qui modifie ou supprime des données : *Les exécuter*, *Demander d'abord* (une [fenêtre](#asking-you) vous demande de l'approuver) ou *Les refuser*. |
| **Nombre maximal de tours**, **Budget de jetons d'une exécution**, **Context limit** | Limites facultatives d'une exécution. La limite que votre administrateur vous a fixée s'applique dans tous les cas. |
| **Nombre maximal de sous-agents** | Combien de [sous-agents](#sub-agents) l'agent peut avoir au travail en même temps, de 0 à 10. Vide ou zéro signifie aucun. |
| **Modèles des sous-agents** | Les [modèles](#models-for-sub-agents) sur lesquels un sous-agent peut s'exécuter, et s'il peut s'exécuter sur le modèle principal. |
| **Compact at (% of context)** | Quand le contexte du modèle dépasse cette part de sa limite et que l'agent n'a pas [compacté son travail](#running-a-command-yourself) lui-même, l'exécution le fait : l'agent écrit le résumé de son travail antérieur, qui le remplace. Vide vaut 90, zéro signifie jamais (l'exécution s'arrête alors quand le contexte est plein), sinon de 50 à 99. |
| **Prompt système** | Ce que l'on demande à l'agent d'être. Laissez-le vide et l'agent suit la valeur par défaut - la vôtre dans les [Settings](account.md#templates), sinon celle de votre administrateur, sinon celle intégrée - qui est affichée en gris. L'icône d'information propose **Insérer le modèle par défaut**, qui recopie la valeur par défaut dans le champ pour que vous puissiez en modifier une copie ; videz de nouveau le champ pour suivre la valeur par défaut. |
| **Prompt de compactage** | Ce que l'on demande à l'agent quand vous le [`/compact`](#running-a-command-yourself) : écrire le résumé qui remplace son travail antérieur. Vide, il suit la valeur par défaut, comme le prompt système, avec la même icône d'information. |
| **Instructions (agents.md)** | Vos instructions à l'agent, ajoutées à son prompt à chaque exécution. L'agent peut les lire, jamais les modifier. Vide, le champ suit votre valeur par défaut des [Settings](account.md#templates), si vous en avez une (elle est affichée en gris), sinon il n'y en a pas. L'icône d'information propose **Insérer le modèle par défaut**, qui recopie votre valeur par défaut dans le champ pour que vous puissiez en modifier une copie. En dessous, une ligne indique ce que pèsent le prompt, les instructions et les commandes cochées dans **chaque requête**, en jetons (une estimation, à laquelle s'ajoutent les outils pour les fichiers et pour l'exécution ainsi que les notes du moteur d'exécution). |
| **Commandes autorisées** | Voir ci-dessous. |

![Les prompts de l'agent et les indications du modèle par défaut](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Commandes autorisées

L'agent ne se voit proposer que les commandes que vous cochez. Le tableau liste chaque commande avec son effet (*Destructrice* modifie ou supprime
des données, *Non destructrice* ne fait que lire ou ajouter). La liste **Sélection** en coche plusieurs d'un coup : **Toutes**, **Aucune** ou **Toutes les non destructrices**
(la valeur par défaut d'un nouvel agent), ou un rôle ; cocher vous-même une commande fait passer la sélection à *Personnalisée*. Le champ **Rechercher des commandes**, au-dessus du tableau, n'affiche que les commandes qui contiennent tous les mots que vous tapez (dans n'importe quel ordre, dans le nom ou la description) ; la sélection s'applique toujours à toutes les commandes, y compris les commandes masquées. Les commandes apportées par une extension restent autorisées
quand l'extension n'est pas chargée, vous ne les voyez simplement pas. La colonne **Lot** indique si la commande s'utilise *Ensemble* avec d'autres appels dans une même réponse ou *Seule* (une commande qui fait un appel à un modèle, comme `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` ou le compactage, est seule ; voir **Appels dans une réponse** ci-dessous). Toutes les colonnes peuvent être redimensionnées. La colonne **Jetons** indique ce que la définition de la commande (son nom, sa description et ses paramètres) ajoute à chaque requête de l'agent, et
la ligne sous les instructions fait le total des commandes cochées : l'ensemble complet représente environ 20 000 jetons, si bien qu'une sélection plus réduite (un rôle) laisse plus de place au travail dans le contexte.

![Les commandes autorisées, avec les rôles de la liste Sélection](../images/agent-commands.png)

Les rôles sont des ensembles de commandes adaptés à une tâche. Tous peuvent lire le livre et les lorebooks (toutes les commandes qui ne font que lire, y compris celles des extensions), et aucun ne peut supprimer de données :

| Rôle | En plus de la lecture |
|---|---|
| **Auditor** | Rien : vérifications de la continuité, contrôle des noms et des termes, rapports. |
| **Gardien du lore** | Crée et met à jour les entrées de lorebook et les lorebooks, leurs tags et leurs sous-lorebooks. |
| **Éditeur** | Modifie les parties et y ajoute du texte, renseigne leurs champs, tient à jour les résumés (et les fait aussi réécrire par le modèle) ainsi que les informations et les tags du livre. |
| **Rédacteur** | Ajoute des parties et des branches, modifie et complète le texte, laisse le modèle écrire le tour suivant (`/next`, `/swipe`), tient à jour les résumés, crée et met à jour des entrées de lorebook pour ce qu'il invente. |

Chaque commande cochée ajoute sa définition à chaque requête ; un rôle est donc aussi le moyen le plus économique d'obtenir un petit prompt pour un modèle peu puissant.
<a id="on-a-phone"></a>

## Sur téléphone

La disposition pour téléphone comporte un onglet **Agents** dans le tiroir, pour les utilisateurs qui ont le droit d'utiliser des agents, avec à côté de son nom le nombre d'agents qui ont besoin de vous. Chaque agent est une carte avec son nom, son état et les boutons du tableau (ils passent à la ligne). Les fenêtres (la console, la révision, les réglages de l'agent) occupent tout l'écran, et la révision affiche le tableau au-dessus du détail de l'élément. Tout fonctionne comme sur ordinateur, en plus petit. La console est agencée pour le pouce :

![L'onglet Agents sur un téléphone](../images/phone-agents.png)

![La console sur un téléphone](../images/phone-agent-console.png)

![L'onglet Agents sur un téléphone](../images/phone-agents.png)

![La console sur un téléphone](../images/phone-agent-console.png)

- **Les onglets sont des icônes** (exécution, exécutions, espace de travail, points de contrôle, contexte, copie du livre, sous-agents, diagnostics) ; le titre de la fenêtre indique celui qui est ouvert.
- **Pause, Pause now, Resume, Finish et Stop sont des boutons à icône en bas, et seuls ceux utilisables à ce moment-là sont affichés** ; **Review changes** garde son libellé, car c'est ce qu'attend une exécution terminée. **Refresh** et **Close** sont des icônes dans l'en-tête.
- **La zone de message tient sur une ligne**, avec les icônes **Envoyer** et **Joindre une image** à côté. La **ligne de commande** (l'icône de terminal) reste masquée tant que vous ne l'ouvrez pas, pour que le clavier ne recouvre pas inutilement la transcription. Les messages de la transcription occupent toute la largeur.
- **Les tableaux deviennent des listes de cartes** : une exécution, un point de contrôle, une commande des réglages de l'agent ou un élément de la révision affichent chacun leur nom et leur état, avec les détails en dessous et leurs boutons au bas, au lieu de colonnes. Les fichiers de l'espace de travail affichent leur taille sous le nom, et la barre d'outils de l'espace de travail est faite d'icônes. Le tableau du contexte conserve le numéro, le nom et les jetons ; le type et la part d'un élément se trouvent sous le texte de l'élément que vous choisissez.

- **La barre supérieure indique qui vous attend.** Lorsque le tiroir est fermé, un nombre rouge dans la barre supérieure (à côté du titre de la partie ouverte) compte les agents qui ont besoin de vous, comme le fait la pastille de l'onglet **Agents** dans le tiroir ; touchez-le pour aller à l'onglet **Agents**. Il est masqué quand personne n'attend, quand le tiroir est ouvert et dans l'onglet Agents lui-même.
- **Balayez pour passer d'une partie à l'autre.** Un balayage horizontal sur le contenu mène à la partie suivante du tiroir (vers la gauche) ou à la précédente (vers la droite). Il ne fait rien quand le tiroir est ouvert ou quand l'application verrouille la navigation, et un toucher qui commence dans un champ de texte, un tableau ou tout élément à défilement horizontal lui est laissé.

Pour un long travail sur la transcription ou la révision, un écran plus grand reste plus confortable.

<a id="cloning"></a>

## Clonage

**Clone** demande un nom et un livre qui n'a pas d'agent (un lorebook qui n'en a pas, pour un agent de lorebook), puis copie la définition de
l'agent et ses fichiers (pas ses exécutions) dans un nouvel agent de ce livre. Vous pouvez avoir autant d'agents, clones compris, que votre administrateur l'autorise (cinq, sauf s'il fixe un autre nombre) ;
une fois la limite atteinte, **Nouvel agent** et **Clone** sont désactivés et indiquent pourquoi.

![Cloner un agent](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Agents de lorebooks

Un **agent de lorebook** travaille sur l'un de vos lorebooks et ses sous-lorebooks, et non sur un livre : il met de l'ordre dans le lore, fusionne les entrées qui traitent du
même sujet, sépare celles qui mélangent plusieurs sujets, complète ce qui manque à partir de ce que vous lui dites, copie un lorebook pour commencer une variante, et ainsi
de suite. Vous le créez et le lancez dans l'onglet **Agents de lorebooks**, et tout le reste fonctionne comme pour un agent de livre : l'exécution, la
[console](#the-console), les [points de contrôle](#checkpoints), la [révision](#reviewing-the-result) et le [verrou](#the-book-is-locked).

- **Son lorebook.** Un lorebook a au plus un agent, et le lorebook d'un agent ne peut pas être changé par la suite. Il peut s'agir du lorebook d'un livre,
  d'un sous-lorebook de celui-ci, ou d'un lorebook qu'aucun livre n'utilise ; l'agent travaille sur lui et sur tous ses sous-lorebooks. Un agent d'un livre qui utilise
  le lorebook et l'agent du lorebook ne peuvent pas s'exécuter en même temps : le second est refusé tant que le premier le verrouille.
- **Sa copie.** L'exécution travaille sur une copie cachée du lorebook et de ses sous-lorebooks. Elle ne contient aucune histoire : l'onglet
  **Copie du lorebook** de la console n'affiche que les lorebooks.
- **Ses commandes.** Seules les commandes des lorebooks lui sont proposées : lister, lire, rechercher, créer, mettre à jour, déplacer, copier,
  fusionner et supprimer des entrées et des lorebooks, leurs étiquettes et sous-lorebooks, et les commandes de lorebook des extensions (comme celles du
  Lore Generator). La liste **Commandes autorisées** de sa fenêtre ne contient que celles-là.
- **Son prompt.** Un prompt système vide suit un prompt intégré écrit pour les lorebooks (les prompts par défaut de vos réglages et de
  l'administrateur sont destinés aux agents de livres, ils ne s'appliquent donc pas) ; vos instructions par défaut ne s'appliquent pas non plus. Il rédige les entrées dans la
  langue des entrées existantes.
- **Reprendre le résultat.** La révision liste les lorebooks et les entrées qu'il a modifiés, ajoutés et supprimés, et vous reprenez ce que vous
  voulez dans le lorebook. Aucune sauvegarde de livre n'est faite : une entrée ou un lorebook supprimé va à la corbeille.
- **Supprimer le lorebook** supprime son agent.

<a id="content-ratings"></a>

## Classifications du contenu

Un agent ne reçoit que le lore que tous les modèles auxquels il peut s'adresser ont le droit de recevoir : ses modèles (le principal et ceux de
ses [sous-agents](#sub-agents)), ainsi que le modèle du livre quand il n'utilise pas le sien. La
**Limite de classification du contenu** la plus stricte parmi eux l'emporte (voir [Classifications du contenu](lorebooks/lorebooks.md#content-ratings)). Les
lorebooks dont la classification dépasse cette limite restent tels quels dans la copie de travail, mais l'agent ne les voit pas : il ne peut ni les lister, ni les lire,
ni y faire de recherche, ni les modifier, ni les supprimer, et la révision n'en montre aucune modification. Un agent dont les modèles n'ont pas de limite voit
tout.

Il en va de même pour les entrées et les [sections](lorebooks/entries.md#sections) dont la classification dépasse la limite : l'agent ne lit et
ne modifie que les sections qu'il voit (`set-lore-section`, `rename-lore-section`, `delete-lore-section` ; avec une seule section
visible, également `update-lore-entry`), les autres restent telles quelles, et il ne peut pas supprimer une entrée qui contient des sections qu'il ne
voit pas. Lorsque vous reprenez les modifications, chaque section d'une entrée modifiée est un champ à part (son texte et sa
classification), de sorte que vous pouvez reprendre certaines sections et laisser les autres.

<a id="lore-notes-of-an-imported-book"></a>

## Notes de lore d'un livre importé

Après que vous avez [importé](books/story-editor.md#after-an-import) un manuscrit, l'application propose un agent qui relève le lore du livre :
**Take lore notes with an agent...** (le même élément se trouve dans le menu des réglages ⚙ d'une histoire, **Analyse**). Il demande d'abord confirmation :

![La question posée avant le démarrage de l'agent](../images/lore-notes-confirm.png)

Ensuite, il crée pour le livre un agent
appelé **Lore notes**, avec le modèle et le protocole du livre, et le démarre (sa console s'ouvre).

- Il lit l'histoire de la première partie à la dernière, quelques parties à la fois, et garde ses notes dans les fichiers de son espace de travail
  (personnages, lieux, objets, termes) afin de pouvoir reprendre après une pause. Les résumés l'aident à s'y retrouver, les parties sont sa source.
- Il rédige ensuite, dans le lorebook du livre, une entrée pour chaque personnage, lieu, objet, groupe ou terme (un lorebook est créé pour le livre
  s'il n'en a pas), avec les noms employés dans l'histoire comme filtre, dans la langue du livre. Il ajoute des faits à une entrée existante et n'écrit
  pas deux fois la même chose.
- Il peut lire l'histoire et les lorebooks et écrire des entrées ; il ne peut pas modifier l'histoire et ne peut rien supprimer.

C'est un agent comme un autre : le livre est [verrouillé](#the-book-is-locked) pendant qu'il travaille, il travaille sur une [copie](#the-working-copy), et ce
qu'il a écrit n'est à vous qu'après que vous l'avez [révisé](#reviewing-the-result) et repris. Lisez les entrées avant de le faire : il ne sait que ce que dit le
texte, et un long livre coûte de nombreuses requêtes. Les instructions sont celles de l'agent (**Modifier** les affiche, vous pouvez les changer avant de le relancer).
Sa création est refusée quand vous n'avez pas le droit d'utiliser des agents, quand le livre n'a pas de modèle et quand le livre a déjà un agent (un livre n'en a qu'un).
<a id="the-book-is-locked"></a>

## Le livre est verrouillé

Pendant qu'une exécution d'un agent travaille ou attend votre réponse, **son livre est verrouillé** : vous pouvez le lire, mais rien ne le modifie, de sorte que l'agent ne
travaille jamais sur un texte qui change sous lui. La liste des livres n'ouvre pas un livre verrouillé, elle vous indique quel agent le détient, et
la génération, l'édition, le rechercher-remplacer, les résumés et la suppression du livre sont refusés. **Pause** ou **Arrêter** l'exécution pour pouvoir de nouveau modifier le livre ;
une exécution en pause, arrêtée ou terminée ne le verrouille pas.

![Un livre sur lequel travaille un agent, dans la liste des livres](../images/agent-locked-book.png)

Les **lorebooks du livre** sont verrouillés avec lui : le lorebook que le livre utilise et ses sous-lorebooks. Dans l'onglet Lorebooks, un tel lorebook est
affiché comme sur un téléphone, en texte brut et sans aucune possibilité de modification, avec une note indiquant quel agent le détient ; **Actualiser** l'affiche de nouveau
en mode modification après que vous avez mis l'exécution en pause ou l'avez arrêtée. Les autres lorebooks ne sont pas concernés. Une exécution d'un [agent de lorebook](#lorebook-agents) verrouille de la même façon son lorebook et les sous-lorebooks de celui-ci.

<a id="agents-and-folders"></a>

### Agents et dossiers

Un livre situé dans un [dossier](books/folders.md) et sur lequel travaille un agent conserve sa place et ses réglages : déplacer ou supprimer un dossier situé au-dessus de lui, ou
modifier un réglage qu'un tel dossier transmet (langue, modèles, point de vue, temps, style, prompts), est refusé avec le nom du livre
et de l'agent. Renommer un dossier ou modifier sa description n'est pas refusé. Une exécution en pause, arrêtée ou terminée libère le livre.

![Le lorebook d'un livre sur lequel travaille un agent](../images/agent-locked-lorebook.png)
