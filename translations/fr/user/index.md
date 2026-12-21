---
label: Guide d'utilisation
icon: person
expanded: true
order: 900
---

# Guide d'utilisation

Cette partie du manuel s'adresse aux personnes qui écrivent avec Marginalia et à celles qui l'administrent pour d'autres. Elle explique
chaque écran et chaque réglage, depuis l'installation de Marginalia et la connexion d'un modèle jusqu'aux embranchements d'une histoire, à la construction d'un
lorebook et à la sauvegarde de la base de données. Aucune connaissance en programmation n'est nécessaire ; quelques pages sur les modèles de prompts
vont plus loin, pour les personnes qui souhaitent ajuster finement ce qui est envoyé au modèle.

Si vous débutez, commencez par [Premiers pas](getting-started/index.md) : vous y serez guidé de l'installation à la première
partie générée d'un livre en quelques minutes.

<a id="how-marginalia-works"></a>

## Comment fonctionne Marginalia

Vous écrivez une histoire avec un grand modèle de langage. Pour chaque **partie** de l'histoire, vous dites ce qui doit se passer -
la scène, le point de vue adopté, les personnes présentes, quelques phrases d'instructions - et le modèle rédige la prose.
Avant chaque partie, Marginalia construit le prompt destiné au modèle à partir de :

```mermaid
flowchart LR
    instr["Your instructions<br/>for the next part"] --> prompt
    story["The story so far<br/>(active branch)"] --> prompt
    sum["Summaries<br/>of older parts"] --> prompt
    lore["Lorebook entries<br/>relevant now"] --> prompt
    \style["Book prompts<br/>POV, tense, style"] --> prompt
    prompt["Prompt<br/>(templates)"] --> model["Model<br/>(inference provider + protocol)"]
    model --> part["New part"]
```

Tout ce qui figure sur ce schéma peut être ajusté, et le guide d'utilisation est organisé autour de lui.

<a id="core-concepts"></a>

## Notions essentielles

| Notion                 | Ce que c'est                                                                                                                                                           | En savoir plus                                            |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------|
| **Livre**              | Une histoire avec tout ce qui lui appartient : parties, prompts, lorebook, résumés, sauvegardes.                                                                       | [Livres](books/index.md)                                   |
| **Partie**             | Un morceau de l'histoire, normalement une réponse du modèle. Vous pouvez la modifier, la régénérer ou la supprimer.                                                    | [Éditeur d'histoire](books/story-editor.md)                     |
| **Branche**            | Les parties forment un arbre : vous pouvez écrire une autre version d'une partie ou poursuivre différemment à partir de n'importe quelle partie antérieure. La *branche active* est ce que vous voyez et ce que lit le modèle. | [Branches et arbre de l'histoire](books/branches-and-story-tree.md) |
| **Lorebook**           | Des notes sur le monde et les personnages. Chaque **entrée** n'est placée dans le prompt que lorsqu'elle est pertinente, par exemple quand le nom d'un personnage apparaît. | [Lorebooks](lorebooks/index.md)                           |
| **Résumé**             | Une version condensée des parties les plus anciennes, pour qu'un long livre tienne encore dans ce que le modèle peut lire d'un seul coup.                              | [Résumés](books/summaries.md)                           |
| **Méta-résumé**        | Un résumé de résumés : plusieurs résumés fusionnés en un texte plus court, pour libérer le contexte.                                                                   | [Résumés](books/summaries.md#meta-summaries)            |
| **Modèle de prompt**   | Le texte, avec des emplacements réservés et des macros, à partir duquel le prompt est construit. Chaque livre a ses propres prompts, avec des valeurs par défaut dans *Paramètres*. | [Modèles de prompts et macros](templates/index.md)                  |
| **Fournisseur d'inférence** | La connexion à un modèle : adresse de l'API, clé d'API, modèle et ses limites.                                                                                    | [Fournisseurs d'inférence](inference-providers.md)             |
| **Protocole**          | Les réglages de génération : température, top P, pénalités et limites facultatives. Le fournisseur indique *quel* modèle écrit, le protocole *comment*.                | [Protocoles](protocols.md)                                 |
| **Dossier**            | Un emplacement pour les livres, imbriqué aussi profondément que vous le souhaitez. Il peut aussi contenir des paramètres (langue, style, prompts) dont héritent les livres qu'il renferme. | [Dossiers](books/folders.md)                               |
| **Mot-clé**            | Une étiquette sur les livres et les lorebooks ; les mots-clés déterminent aussi quelles entrées de lorebook un livre utilise.                                          | [Gérer les livres](books/managing-books.md)                 |
| **Extension**          | Un plugin qui ajoute des fonctionnalités, comme des marqueurs de chapitre ou des relectures par l'IA.                                                                  | [Extensions](extensions/index.md)                         |
| **Commande**           | Une petite action que vous lancez en tapant `/name` dans la ligne de commande à côté du menu de l'histoire ; les extensions ajoutent les leurs.                           | [Commandes](commands/index.md)                             |
| **Agent**              | Un LLM qui travaille seul sur un livre, au moyen des commandes, sur une copie du livre ; vous examinez ce qu'il a fait, puis vous le reprenez ou le jetez.             | [Agents](agents.md)                                       |

Tout ce que vous créez appartient à votre compte. Les autres utilisateurs du même Marginalia ne voient pas vos livres, lorebooks,
fournisseurs ni paramètres - seulement les livres que vous choisissez de [publier](books/publishing.md), ainsi que les lorebooks et les protocoles que vous choisissez de
[partager](lorebooks/lorebooks.md#sharing-a-lorebook) (d'autres peuvent en importer une copie, pour les [protocoles](protocols.md#sharing-a-protocol) aussi).

<a id="the-workspace"></a>

## L'espace de travail

Après vous être connecté, vous voyez l'espace de travail. Les onglets à gauche sont les principales zones de Marginalia, chacune signalée par une petite icône :

![L'espace de travail](../images/workspace.png)

| Onglet                  |                                                                                                             |
|-------------------------|-------------------------------------------------------------------------------------------------------------|
| **Livres**              | Vos livres. Ouvrez-en un pour écrire. Voir [Livres](books/index.md).                                                 |
| **Lorebooks**           | Tous vos lorebooks et leurs entrées. Voir [Lorebooks](lorebooks/index.md).                                  |
| **Paramètres**          | Vos valeurs par défaut : modèle, protocole et prompts par défaut des nouveaux livres. Voir [Compte et paramètres](account.md). |
| **Protocoles**          | Les réglages de génération. Voir [Protocoles](protocols.md).                                                         |
| **Fournisseurs d'inférence** | Les connexions aux modèles. Voir [Fournisseurs d'inférence](inference-providers.md).                                   |
| **Ressources**          | Les fichiers que vous avez téléversés, comme les images des parties. Voir [Ressources](resources.md).                           |
| **Corbeille**           | Ce que vous avez supprimé, jusqu'à ce qu'un administrateur fasse le ménage. Restaurez-le depuis cet onglet. Voir [Corbeille](trash.md).            |
| **Agents de livres**, **Agents de lorebooks** | (Expérimental) Vos agents de livres et de lorebooks, leurs exécutions et les résultats à examiner. Réservé aux utilisateurs autorisés à utiliser les agents. Voir [Agents](agents.md). |

En bas se trouvent **Changer le mot de passe**, **Déconnexion** et, pour les administrateurs, **Administration**. Les extensions peuvent ajouter d'autres onglets
et boutons.

Sur un écran étroit (moins de 768 pixels), vous obtenez à la place une [disposition pour téléphone](phone.md) plus simple : les onglets sont dans un tiroir (Administration
comprise) et les fenêtres tiennent sur une seule colonne. La disposition est choisie au chargement de la page : après avoir tourné un appareil ou redimensionné la fenêtre,
rechargez la page pour obtenir l'autre.

<a id="sections-of-this-guide"></a>

## Les sections de ce guide

| Section                                       | Contenu                                                                                                                                                                                                              |
|-----------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [Premiers pas](getting-started/index.md)   | Installer l'[application de bureau](getting-started/desktop-app.md) ou un [serveur](getting-started/docker-server.md), le [premier démarrage](getting-started/first-start.md) et un [démarrage rapide](getting-started/quick-start.md). |
| [Fournisseurs d'inférence](inference-providers.md) | Connecter des modèles dans le cloud ou en local, limites de contexte, modèles de raisonnement.                                                                                                                       |
| [Ressources](resources.md)                     | Les fichiers que vous avez téléversés : les télécharger, les remplacer et les supprimer.                                                                                                                             |
| [Notes](notes.md) | Vos notes globales, un wiki que vous pouvez ouvrir à côté de n'importe quoi : lire, écrire et rechercher des pages, les liens entre elles et vers les pages des livres. |
| [Corbeille](trash.md)                             | Les livres, lorebooks et autres objets supprimés, et comment les restaurer.                                                                                     |
| [Protocoles](protocols.md)                     | Température, top P, pénalités et limites propres à chaque protocole.                                                                                                                                                 |
| [Livres](books/index.md)                       | Gérer les livres (cloner, mots-clés, importer depuis une archive), l'éditeur d'histoire (rechercher et remplacer), les branches, les prompts du livre, les résumés, les sauvegardes et la publication.               |
| [Lorebooks](lorebooks/index.md)               | Créer des lorebooks, les entrées et la manière dont elles sont activées, l'importation et l'exportation (y compris SillyTavern).                                                                                     |
| [Modèles de prompts et macros](templates/index.md)      | Ce qui est envoyé au modèle et comment le modifier ; la référence des macros.                                                                                                                                        |
| [Extensions](extensions/index.md)             | Les extensions fournies : Author's Note, Chapter Marker, Gemma 4 tools fix, Google Gemini, Instruction Exporter, Lore Generator, Lorebook VCS, Name generator, Name provider, Place provider, Reviewer, Side Query, Arc Outline, Character Tracker et la localisation chinoise.                                                  |
| [Agents](agents.md) | (Expérimental) Laisser un modèle travailler seul sur un livre : les agents, la console, l'examen et l'application du résultat, les limites. |
| [Commandes](commands/index.md) | La ligne de commande à côté du menu de l'histoire : lancer des commandes, écrire les arguments, arrêter une commande longue. |
| [Expressions régulières](regular-expressions.md) | Les expressions régulières de la recherche et du remplacement et des filtres, et la limite de temps. |
| [Compte et paramètres](account.md)              | Votre mot de passe, votre nom d'utilisateur et les paramètres par défaut.                                                                                                                                            |
| [Administration](administration/index.md)     | Pour les administrateurs : les utilisateurs et leurs autorisations, les sauvegardes de la base de données, le nettoyage, l'installation d'extensions, l'assistant d'aide et les agents.                              |
| [Utiliser Marginalia sur un téléphone](phone.md)       | La disposition pour téléphone : en quoi elle diffère de la version de bureau, ce qui manque, quelles extensions fonctionnent.                                                                                        |
| [Dépannage et FAQ](troubleshooting.md)   | Journaux, problèmes courants et leurs solutions.                                                                                                                                                                     |

## Conventions

- Les noms des onglets, des boutons et des champs sont en **gras** ou en *italique*, écrits tels qu'ils apparaissent dans Marginalia, par exemple
  *Administration → Users*.
- `~/.marginalia` est le dossier de données dans votre répertoire personnel (`%USERPROFILE%\.marginalia` sous Windows) ; sur un serveur
  Docker, c'est le dossier `./data` à côté de `docker-compose.yml`.
- La plupart des modifications sont enregistrées dès que vous les faites. L'exception est l'onglet *Paramètres*, qui a un bouton **Enregistrer**.
