---
label: Dépannage et FAQ
order: 900
icon: question
---

# Dépannage et FAQ

<a id="where-are-the-logs"></a>

## Où se trouvent les journaux ?

La plupart des problèmes laissent une trace dans le journal :

| Installation | Journal |
|---|---|
| Application de bureau | `~/.marginalia/desktop/logs/marginalia.log` (`%USERPROFILE%\.marginalia\desktop\logs` sous Windows) ; l'exécution précédente se trouve dans `marginalia.log.1` |
| Docker | `docker compose logs -f marginalia` |

Les boîtes de dialogue d'erreur de l'application (*Erreur interne du serveur*) affichent aussi l'erreur ; le journal en donne tous les détails.

Quand vous signalez un problème, indiquez le texte de version affiché dans le coin inférieur gauche de la page (par exemple
`Marginalia 1.5.0 (93ec118)` : la version et le commit Git de la compilation).

<a id="installing-and-starting"></a>

## Installation et démarrage

**macOS indique que l'app « est endommagée » ou « ne peut pas être ouverte ».**
L'app n'est pas encore signée. Faites un clic droit dessus et choisissez *Ouvrir*, ou exécutez
`xattr -dr com.apple.quarantine /Applications/Marginalia.app`. Voir [Application de bureau](getting-started/desktop-app.md).

**Windows SmartScreen bloque l'application.**
Cliquez sur *Informations complémentaires* → *Exécuter quand même*.

**Le navigateur ouvre un autre port que 8765.**
Le port 8765 était occupé, l'application de bureau en a donc choisi un libre. Utilisez **Open Marginalia** dans le menu de la barre d'état, ou lancez-la avec
`--port` pour fixer le port.

**« Marginalia did not start in time ».**
L'application de bureau n'a pas réussi à démarrer son serveur. Le journal en donne la raison : souvent un autre programme qui retient les fichiers, ou une extension défectueuse (voir [ci-dessous](#extensions)).

**Docker : le port 8080 est déjà utilisé.**
Modifiez la partie gauche de la correspondance de ports dans `docker-compose.yml`, par exemple `"8081:8080"`, et ouvrez le port 8081.

**Marginalia est lent ou s'arrête avec « OutOfMemoryError ».**
Augmentez la mémoire : `-Xmx2g` (ou plus) dans `JAVA_TOOL_OPTIONS` de `docker-compose.yml`.

<a id="logging-in"></a>

## Connexion

**« Save login » ne me garde pas connecté.**
Les connexions enregistrées nécessitent HTTPS sur un serveur. Placez Marginalia derrière un proxy inverse avec HTTPS, voir
[Serveur (Docker)](getting-started/docker-server.md#https-and-reverse-proxy).

**J'ai oublié mon mot de passe.**
Un administrateur peut en définir un nouveau, ou l'effacer afin que vous puissiez vous connecter avec un mot de passe vide et en définir un nouveau vous-même,
dans *Admin → Users* (voir [Réinitialiser un mot de passe oublié](administration/users.md#resetting-a-forgotten-password)).
Il n'existe pas de réinitialisation du mot de passe par e-mail.

**Plus personne ne peut se connecter en tant qu'administrateur.**
Sans administrateur, le mot de passe ne peut être réinitialisé que dans la base de données :

1. Arrêtez Marginalia et copiez `marginalia.sqlite` depuis le [dossier de données](administration/index.md#the-data-folder) comme
   sauvegarde.
2. Supprimez le mot de passe de l'administrateur avec l'outil `sqlite3` :
   ```sh
   sqlite3 marginalia.sqlite "UPDATE users SET passwordHash = NULL WHERE login = 'admin';"
   ```
   (utilisez le bon nom d'utilisateur).
3. Démarrez Marginalia, connectez-vous avec ce nom d'utilisateur et un mot de passe **vide**, puis définissez immédiatement un nouveau mot de passe avec
   **Changer le mot de passe**.

**« Server connection lost » ou la page ne cesse de se recharger.**
Derrière un proxy inverse, le proxy doit transmettre les WebSockets et autoriser les requêtes longues - voir l'exemple nginx dans
[Serveur (Docker)](getting-started/docker-server.md#https-and-reverse-proxy). Avec l'application de bureau, celle-ci a probablement été
fermée ; relancez-la.

**L'espace de travail fige le navigateur à l'ouverture.**
Marginalia rouvre ce que vous aviez ouvert en partant ; un livre très long (par exemple importé depuis une
archive) peut donc figer la page avant que vous puissiez changer quoi que ce soit. Ouvrez `/reset` sur l'adresse de votre Marginalia (par exemple
`https://marginalia.example.com/reset`) et connectez-vous : l'état enregistré de l'espace de travail (livres ouverts, onglets sélectionnés,
filtres) est oublié et vous arrivez dans un espace de travail vide. Réglez ensuite **Parties chargées à la fois dans l'histoire** dans votre
[compte](account.md) avant de rouvrir le livre.

<a id="models-and-generation"></a>

## Modèles et génération

**« Failed to download model list ».**
Vérifiez que l'URL se termine par `/v1`, que la clé d'API est correcte et que le serveur de modèles fonctionne. Certains services ne listent pas
leurs modèles : saisissez alors l'identifiant du modèle. Voir [Fournisseurs d'inférence](inference-providers.md#per-type-settings).

**Docker : impossible d'atteindre un serveur de modèles situé sur la même machine.**
À l'intérieur du conteneur, `localhost` désigne le conteneur lui-même. Utilisez `http://host.docker.internal:<port>/v1` et faites en sorte que le serveur de modèles
écoute sur toutes les adresses, voir [Modèles sur la même machine](getting-started/docker-server.md#models-on-the-same-machine).

**« Book is missing model. » / « Book is missing protocol. »**
Sélectionnez-les dans l'onglet *À propos* du livre. Définissez *Modèle par défaut* et *Protocole par défaut* dans *Paramètres* pour que les nouveaux livres les reçoivent.

**« Contextual limit not sufficient. »**
Le prompt sans aucune histoire est déjà plus gros que la place que le contexte laisse après la réponse. Augmentez
*Taille maximale du contexte* du fournisseur (ou *Nombre maximal de jetons de contexte* du protocole), diminuez *Nombre maximal de jetons de réponse*, ou raccourcissez
les modèles, les entrées de lorebook et les résumés. Voir [Limites](protocols.md#limits).

**Le modèle indique que le contexte est trop long.**
Le comptage de jetons de Marginalia est légèrement imprécis pour certains modèles. Diminuez *Taille maximale du contexte* de quelques centaines de jetons. Un avertissement
avant la requête indique les tailles estimées lorsque le prompt semble déjà trop gros.

**« The provider did not answer in time », « The provider is limiting requests », « The provider rejected the API key »...**
Marginalia explique en termes simples les échecs de l'API du modèle, voir
[Messages d'erreur](inference-providers.md#error-messages). *Tester la connexion* dans la boîte de dialogue du fournisseur vérifie l'URL, la clé et le
modèle sans passer par un livre. Le délai d'attente et les nouvelles tentatives se règlent par fournisseur.

**Le texte s'arrête au milieu d'une phrase.**
La limite de réponse a été atteinte. Augmentez *Nombre maximal de jetons de réponse* (ou *Nombre maximal de jetons de réponse* du protocole) - les modèles de raisonnement
en demandent beaucoup plus, car le raisonnement compte aussi.

**Les requêtes échouent lorsque le raisonnement est activé.**
L'API ne prend pas en charge `reasoning_effort`. Désactivez *Activer le raisonnement* sur le fournisseur.

**« The summaries of the messages with IDs ... are outdated ... Continue generation and delete them? »**
Une partie couverte par un résumé a été modifiée ou supprimée. Répondez *Oui* pour supprimer les résumés obsolètes et continuer, puis
générez-en de nouveaux. Répondez *Non* pour arrêter et les conserver : ils sont signalés dans la vue d'ensemble des résumés, où vous pouvez revalider
ceux qui restent justes. Voir [Quand les résumés deviennent obsolètes](books/summaries.md#when-summaries-become-outdated).

**Le prompt contient le mot « Error ».**
Un modèle utilise une variable ou une macro qui n'existe pas, souvent une faute de frappe comme `instruction` au lieu de `instructions`.
Le champ du modèle liste ces noms en dessous. Voir [Fautes de frappe](templates/templates.md#typos).

## Lorebooks

**Une entrée n'est pas utilisée.** Passez en revue les conditions décrites dans [Activation](lorebooks/entries.md#activation) :

- L'entrée est-elle activée ? Son lorebook est-il activé - ainsi que chaque sous-lorebook sur le chemin qui y mène ?
- A-t-elle des mots-clés ? Dans ce cas, le livre doit en avoir un (les mots-clés du livre se trouvent dans l'onglet *À propos*). Les mots-clés négatifs l'excluent.
- Le lorebook lui-même a-t-il des **Mots-clés** ? Ils s'appliquent à toutes ses entrées.
- A-t-elle un filtre ? Les filtres ne voient que les **instructions de la partie en cours d'écriture**, pas l'histoire précédente -
  mentionnez le personnage dans *Personnages présents* ou dans les instructions.
- Le filtre est-il une expression régulière ? Une expression invalide ne correspond jamais.

**Afficher le prompt** sur une partie générée montre quel lore a été envoyé.

**Le modèle se trompe sur les détails d'un personnage alors que l'entrée existe.** Une entrée avec une
[version courte](lorebooks/entries.md#short-versions) a peut-être été envoyée en version courte sans que le modèle l'ouvre : **Utilisation du lore** de la partie montre les deux. Mettez ce qui ne doit
pas être faux dans la version courte, donnez à l'entrée un filtre pour que ses scènes reçoivent le texte complet, ou désactivez la version courte pour un modèle
qui n'ouvre pas les entrées de lui-même.

<a id="prompts-and-settings"></a>

## Prompts et paramètres

**Je ne peux pas passer à un autre onglet.**
L'onglet *Paramètres* contient des modifications non enregistrées. Cliquez sur **Enregistrer** ou sur **Abandonner les modifications**.

**Mon prompt de résumé n'est pas utilisé.**
Le prompt de résumé propre à un livre (onglet *Prompts*) l'emporte sur le *Prompt de résumé par défaut* dans *Paramètres* ; videz le champ du livre
pour utiliser celui par défaut. Les méta-résumés ont leur propre prompt, le *Prompt de méta-résumé par défaut*.

**Les macros dans Style, Point de vue ou Temps ne fonctionnent pas.**
Ces champs sont du texte brut ; seuls les modèles traitent les macros. Placez la macro dans le modèle principal ou dans le prompt utilisateur.

<a id="backups"></a>

## Sauvegardes

**J'ai restauré une sauvegarde de la base de données, mais rien n'a changé.**
Une restauration est appliquée au prochain démarrage. Redémarrez Marginalia. Voir [Restauration](administration/database-backups.md#restoring).

**Les sauvegardes de livres manquent après le passage à un autre ordinateur.**
Les sauvegardes de livres sont des fichiers, qui ne font pas partie de la base de données. Copiez aussi le dossier `data`, voir
[Le dossier de données](administration/index.md#the-data-folder).

## Extensions

**Une extension installée n'apparaît pas.**
Fermez puis rouvrez le livre, ou rechargez la page.

**Une extension ne se charge pas et ne figure pas dans Admin → Extensions.**
Arrêtez Marginalia, supprimez son JAR du dossier `extensions`, puis redémarrez. Voir
[Quand une extension échoue](administration/extensions.md#when-an-extension-fails).

**Une extension a été refusée ou a cessé de fonctionner après une mise à jour de Marginalia.**
Les extensions sont conçues pour une version de Marginalia et sont vérifiées au chargement. Ouvrez le rapport
(Admin → Extensions → *Vérification*) et chargez la version de l'extension qui correspond à votre Marginalia. Voir
[Quand une extension échoue](administration/extensions.md#when-an-extension-fails).

**Après la mise à jour d'une extension, l'ancienne version est toujours active.**
Déchargez d'abord l'ancienne version, puis chargez la nouvelle - ou redémarrez Marginalia.
## FAQ

**Mes textes sont-ils envoyés quelque part ?**
Uniquement aux fournisseurs d'inférence que vous avez configurés : le prompt de chaque partie (et les requêtes de comptage de tokens) est envoyé à l'API de ce fournisseur. Avec un modèle qui tourne sur votre propre ordinateur, rien ne sort de celui-ci. Marginalia n'a aucune télémétrie.

**Quel modèle dois-je utiliser ?**
N'importe quel modèle qui écrit de la bonne fiction et dispose d'un contexte assez large ; un contexte de 32 000 tokens ou plus est confortable pour les longs livres. Essayez-en plusieurs avec le même livre : changer de fournisseur se fait en un clic dans l'onglet *À propos*.

**Plusieurs personnes peuvent-elles travailler sur un même livre ?**
Non. Chaque livre appartient à un seul utilisateur. Les autres utilisateurs peuvent le lire lorsqu'il est [publié](books/publishing.md).

**Puis-je utiliser Marginalia hors ligne ?**
Oui, avec un modèle qui tourne en local (llama.cpp, LM Studio, Ollama...). Marginalia lui-même n'a besoin d'aucune connexion à internet.

**Comment sortir mon livre de Marginalia ?**
[Exportez l'histoire](books/export.md) en texte, HTML, Word, PDF ou EPUB depuis le menu des réglages (⚙) de l'onglet *Histoire*.
Pour tout conserver, y compris toutes les branches, [exportez une sauvegarde du livre](books/backups.md#exporting-and-importing) (JSON).
Vous pouvez aussi le lire dans la [visionneuse](books/publishing.md).

**Est-ce que cela fonctionne sur un téléphone ?**
La [visionneuse](books/publishing.md) est conçue pour les téléphones, et Marginalia peut être ajouté à l'écran d'accueil comme une application (*Install app* / *Add to Home Screen* dans le menu du navigateur). L'éditeur propose une [disposition pour téléphone](phone.md) lorsque la fenêtre du navigateur fait moins de 768 pixels de large. Il n'a pas de page Admin, son éditeur de lorebook est réduit et toutes les extensions n'y sont pas disponibles : il convient donc surtout à l'écriture et à la lecture ; la configuration et l'administration sont plus faciles sur un écran plus grand.

**Existe-t-il un thème clair ou une autre langue ?**
Oui aux deux : le bouton soleil / lune à côté du sélecteur de langue change le thème (sombre par défaut), et le sélecteur de langue propose le japonais ainsi que les langues apportées par les extensions (voir [Compte](account.md#theme)).
