---
label: Tâches
order: 86
---

# Tâches

Tout ce que l'application demande à une **IA externe** est une *tâche* : une génération, un résumé, une annotation, une exécution d'agent, un chapitre
converti en audio, une image. Chaque tâche est consignée avec l'utilisateur pour lequel elle a tourné, le moment où elle a commencé et celui où elle s'est terminée, la façon dont elle s'est terminée, et chaque *appel*
qu'elle a fait à un modèle ou à un serveur de synthèse vocale ou d'images, là encore avec son propre début et sa propre fin. L'onglet **Jobs** de la page Admin affiche le journal ;
la page `/jobs` montre ce qui tourne en ce moment.

Seules les métadonnées sont conservées : qui, quand, combien de temps, quelle IA ou quel serveur (le nom de l'IA, ou l'hôte du serveur de synthèse vocale ou d'images ; jamais
le chemin de l'adresse ni la requête), le modèle, la façon dont cela s'est terminé et le court message d'erreur d'un échec. **Aucun prompt, aucune réponse, aucun texte** n'est
jamais enregistré.

<a id="what-is-one-job"></a>

## Ce qu'est une tâche

- Une **demande que rien ne regroupe** (une génération, une annotation, une réécriture, une incarnation, le résumé d'une partie, une question à l'assistant d'aide, une demande d'un plugin comme la traduction d'une partie ou une entrée de lorebook) est une tâche à elle seule avec un appel. Son genre est le genre de travail (`generation`, `annotate`, `summary`...).
- Une **réécriture des résumés** est une tâche (`summary`) avec un appel par résumé écrit.
- Une **session de travail d'une exécution d'agent** est une tâche (`agent`) avec un appel par tour de l'agent ; une exécution mise en pause puis reprise a une tâche pour chaque session, et les demandes d'un sous-agent sont des tâches à part.
- Une **conversion en audio** est une tâche (`audiobook`) par lot de parties, avec comme appels les demandes au modèle d'étiquetage et chaque morceau prononcé.
- Une image créée par l'**Image Generator** est une tâche à part (`image-generator`) avec un appel d'image.

<a id="what-runs-now-jobs"></a>

## Ce qui tourne en ce moment : `/jobs`

![La page /jobs avec une génération en cours](../../images/jobs-live.png)

Ouvrez `/jobs` à l'adresse de votre Marginalia (par exemple `http://localhost:8080/jobs` ; le lien **Open the live view** de l'onglet
le fait pour vous). La page demande la connexion comme toutes les autres et ne montre rien aux utilisateurs qui ne sont pas administrateurs. La liste s'actualise toutes les
deux secondes et affiche, pour chaque tâche en cours, l'utilisateur, le genre, depuis combien de temps elle tourne, combien de ses appels sont terminés et ce qui est
en cours à cet instant (l'IA ou le serveur et depuis combien de temps l'appel attend), ainsi que le livre de l'exécution pour laquelle la tâche travaille, avec son bouton **Stop**. C'est le coup d'œil rapide quand le serveur semble occupé : une longue liste d'appels qui attendent
un même modèle vous dit pourquoi tout est lent.

Sous les tâches, **Runs** liste ce qui travaille en ce moment sur un livre et empêche que certaines de ses parties soient supprimées ou modifiées en cours de route
(voir le [panneau des exécutions](../books/story-editor.md#the-panel-of-the-runs), qui montre la même chose à chaque utilisateur pour ses propres
livres) : l'utilisateur, le livre, ce que fait l'exécution, où elle en est (ce que dit le panneau : *Waiting for the model*, *The model is thinking/writing...*, *Working*, *Waits
for you*, et pour une génération son étape, comme *INFERENCE* pendant qu'elle écrit sa partie ; la fenêtre d'un livre ouvert n'y affiche rien), depuis quand, et combien d'objets elle retient (le livre, les parties). La fenêtre d'un livre ouvert est elle aussi une exécution. **Stop**
arrête l'exécution comme le ferait son utilisateur. **End**, après une question, met fin à une exécution sans arrêter son travail : ce qu'elle retient est rendu
aussitôt. Ne l'utilisez que pour une exécution qui ne se termine jamais ; son travail peut encore écrire quand il se réveille. La plupart de ces exécutions se terminent d'elles-mêmes : une exécution
pour laquelle rien n'a travaillé depuis une heure, et qui n'attend ni vous ni son modèle, est terminée par le serveur, tout comme la fenêtre d'une page
qui a été fermée.

<a id="the-log-the-jobs-tab"></a>

## Le journal : l'onglet Jobs

![L'onglet Jobs de la page Admin](../../images/admin-jobs.png)

| | |
|---|---|
| **User, Kind, Status** | Des filtres. Le *genre* est ce qu'est la tâche (`generation`, `summary`, `annotate`, `agent`, `audiobook`, `image-generator`...) ; une demande faite par du code qui n'a pas nommé son travail est `untagged`. |
| **Older than (days)** | Seulement les tâches qui ont commencé il y a ce nombre de jours ou avant. |
| **Refresh** | Relit le journal. |
| **Delete these jobs** | Supprime définitivement les tâches affichées par le filtre ainsi que leurs appels, après une question qui indique combien il y en a. Sans aucun filtre, tout le journal est supprimé. |
| **Open the live view** | Ouvre `/jobs` dans un nouvel onglet. |

Cliquez sur une ligne pour voir les appels de la tâche : le type (modèle de langage, audio, image), l'IA ou le serveur, le modèle, le début, la fin, la durée,
le statut et l'erreur d'un appel en échec. Une tâche affichée comme en échec a fait un appel qui a échoué, ou a été terminée comme telle par le code qui l'exécutait ;
un appel annulé est un appel que vous avez arrêté (ou qui tournait encore quand sa tâche s'est terminée).

![Les appels d'une conversion en livre audio](../../images/admin-jobs-calls.png)

Une tâche en échec montre quel appel a échoué et pourquoi :

![Une conversion en échec avec l'erreur de son appel de synthèse vocale](../../images/admin-jobs-failed.png)

**Rien n'est supprimé tout seul.** Le journal grossit à chaque demande, videz-le donc de temps en temps : réglez *Older than (days)*
(par exemple 30), regardez ce qui est listé et supprimez. Le [nettoyage](cleanup.md) supprime les tâches d'un utilisateur en même temps que l'utilisateur.

![Les tâches de plus de 30 jours, et la question avant leur suppression](../../images/admin-jobs-old.png)

![La question avant la suppression des tâches](../../images/admin-jobs-delete.png)

Une tâche est écrite dans le journal quand elle se termine ; une tâche encore en cours n'apparaît que sur `/jobs`. Si l'application s'arrête, les tâches qui
tournaient sont perdues (elles n'ont jamais été terminées). Une tâche que personne n'a terminée et qui ne fait aucun appel pendant une demi-heure est terminée comme achevée.
