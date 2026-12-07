---
label: Application de bureau
order: 100
---

# Application de bureau

L'application de bureau est une version autonome de Marginalia destinée à un seul ordinateur. Elle embarque son propre environnement Java et son propre serveur, n'écoute que sur votre ordinateur et s'ouvre dans votre navigateur par défaut.

<a id="download"></a>

## Téléchargement

Téléchargez l'installateur ou l'archive correspondant à votre système depuis la
[page des versions](https://github.com/Enerccio/Marginalia/releases). Quatre variantes sont publiées pour chaque système :

| Fichier | Contenu |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | L'installateur : `.deb` sous Linux (Debian, Ubuntu et dérivés), `.dmg` sous macOS, `.msi` sous Windows |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | Le même installateur **avec tous les [plugins](../extensions/index.md) intégrés** déjà installés (voir ci-dessous) |
| `marginalia-<version>-<os>-<arch>-app` | L'application : `Marginalia.app` sous macOS, `Marginalia.exe` sous Windows, `bin/Marginalia` sous Linux |
| `marginalia-<version>-<os>-<arch>` | Un dossier portable lancé par un script, avec des [options](#options) en ligne de commande |

Des versions sont disponibles pour Windows x64, macOS (Apple Silicon et Intel) et Linux (x64 et arm64). Dans le nom du fichier, `<arch>` vaut `x86_64` pour les processeurs Intel et AMD 64 bits (Windows, macOS Intel, Linux) et `aarch64` pour ARM
(Apple Silicon, Linux arm64).

**Vérifier un téléchargement (facultatif).** Chaque fichier est attesté par GitHub : il s'agit d'un enregistrement signé certifiant que c'est bien le processus de construction du dépôt Marginalia qui l'a produit, et à partir de quel commit. Avec l'[outil en ligne de commande de GitHub](https://cli.github.com/) :

```sh
gh attestation verify marginalia-1.11.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

Il affiche *Verification succeeded* pour un fichier exactement identique à celui produit par la construction, et échoue pour un fichier qui a été modifié.

<a id="install-and-start"></a>

## Installation et démarrage

+++ macOS
Avec l'installateur : ouvrez le `.dmg` et faites glisser *Marginalia* dans *Applications*. Avec l'archive :

1. Extrayez l'archive et déplacez `Marginalia.app` dans *Applications*.
2. Ouvrez-la. L'application est signée par son développeur. Lorsqu'une version est également notariée par Apple, son `.dmg` s'ouvre sans
   poser de question. Sinon (version ancienne, ou non notariée), macOS refuse de l'ouvrir la première fois : ouvrez
   *Réglages Système → Confidentialité et sécurité*, faites défiler jusqu'au message concernant Marginalia et cliquez sur *Ouvrir quand même*, ou
   exécutez :

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
Avec l'installateur : exécutez le `.msi`. Il installe l'application pour votre utilisateur (aucun droit d'administrateur n'est nécessaire), ajoute Marginalia au menu Démarrer et au bureau, et un `.msi` plus récent met à niveau la version installée (vos données restent dans `.marginalia`). Avec l'archive :

1. Extrayez l'archive.
2. Exécutez `Marginalia\Marginalia.exe`.
3. SmartScreen peut vous avertir que l'éditeur est inconnu. Cliquez sur *Informations complémentaires* → *Exécuter quand même*.
+++ Linux
Avec le `.deb` (Debian, Ubuntu et dérivés) :

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

Il installe l'application dans `/opt/marginalia` et ajoute *Marginalia* au menu des applications ; `sudo apt remove marginalia` la supprime (vos données dans `~/.marginalia` sont conservées). Avec l'archive :

1. Extrayez l'archive.
2. Exécutez `Marginalia/bin/Marginalia`.
+++ Dossier portable
1. Extrayez l'archive.
2. Exécutez `bin/marginalia` (`bin\marginalia.bat` sous Windows).
+++

Le démarrage prend quelques secondes. Marginalia s'ouvre ensuite dans votre navigateur à l'adresse `http://127.0.0.1:8765` et affiche la boîte de dialogue du
[premier démarrage](first-start.md).

<a id="installer-with-the-plugins"></a>

### Installateur avec les plugins

L'installateur **complet** (`-full` dans le nom du fichier) contient la même application, accompagnée de tous les plugins qui font partie de Marginalia
(les fournisseurs Anthropic et Google, Reviewer, Beta Readers, Side Query, Arc Outline, les générateurs et les autres). Au
premier démarrage de Marginalia, les plugins sont copiés dans `~/.marginalia/extensions` et apparaissent dans *Admin → Extensions* ;
avec l'installateur simple, vous les installez vous-même à cet endroit, un par un.

- Un plugin n'est installé qu'une fois. Si vous le supprimez dans *Admin → Extensions*, il reste supprimé, même après une mise à jour vers une
  version plus récente de Marginalia (qui apporte les plugins plus récents et les place à côté des anciens ; Marginalia utilise le
  plus récent et conserve les anciens JAR dans `extensions/old-versions`). Un plugin apparu avec une mise à jour est installé.
- Installer l'installateur complet par-dessus le simple (ou l'inverse) conserve vos données et vos réglages, tout comme
  chaque mise à jour.
- L'installateur simple ne supprime aucun plugin. Les plugins que vous avez installés vous-même ne sont jamais touchés.

<a id="tray-icon"></a>

## Icône de la zone de notification

Pendant son exécution, Marginalia affiche son icône (une page de manuscrit avec un petit arbre à embranchements dans la marge) dans la zone de notification (dans la barre des menus sous macOS). Son menu comporte deux
entrées :

- **Open Marginalia** - rouvre Marginalia dans le navigateur, par exemple après la fermeture de l'onglet.
- **Quit Marginalia** - arrête le serveur. Fermer l'onglet du navigateur n'arrête pas Marginalia.

Lancer l'application une seconde fois alors qu'elle est déjà en cours d'exécution ne fait que l'ouvrir dans le navigateur.

![L'icône de la zone de notification et son menu](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## Où se trouvent vos données

| Quoi | Où |
|---|---|
| Base de données, sauvegardes, extensions | `~/.marginalia` (`%USERPROFILE%\.marginalia` sous Windows) |
| Journaux | `~/.marginalia/desktop/logs/marginalia.log` (celui de l'exécution précédente est conservé sous le nom `marginalia.log.1`) |

Pour transférer Marginalia sur un autre ordinateur, quittez l'application et copiez le dossier `.marginalia` (avec `secret.key`, qui
permet de déchiffrer les clés d'API enregistrées). Avant des changements importants, faites une
[sauvegarde de la base de données](../administration/database-backups.md).

## Options

Le lanceur portable accepte les options suivantes :

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning Autres adresses
Avec `--host 0.0.0.0` (ou une autre adresse), Marginalia est accessible depuis votre réseau en HTTP non chiffré. Pour un accès depuis
d'autres appareils, utilisez plutôt le [serveur](docker-server.md) derrière HTTPS.
!!!

<a id="updating"></a>

## Mise à jour

Quittez Marginalia, remplacez l'application (ou le dossier portable) par la nouvelle version, puis relancez-la. Vos données restent dans
`.marginalia` et sont mises à niveau automatiquement au premier démarrage ; avant toute modification de la structure de la base de données,
Marginalia en enregistre une [copie](../administration/database-backups.md#copy-before-an-upgrade) dans `db-backups`. Les extensions sont conçues pour une version précise de Marginalia :
mettez-les donc à jour en même temps (voir [Gérer les extensions](../administration/extensions.md)).

<a id="uninstalling"></a>

## Désinstallation

Supprimez l'application ou le dossier. Pour supprimer également vos données, supprimez le dossier `.marginalia`.
