---
label: Application de bureau
order: 100
---

# Application de bureau

L'application de bureau est une version autonome de Marginalia pour un seul ordinateur. Elle apporte son propre environnement Java et son propre
serveur, n'écoute que sur votre ordinateur et s'ouvre dans votre navigateur par défaut.

<a id="download"></a>

## Téléchargement

Téléchargez l'installateur ou l'archive pour votre système depuis la
[page des versions](https://github.com/Enerccio/Marginalia/releases). Quatre variantes sont publiées pour chaque système :

| Fichier | Contenu |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | L'installateur : `.deb` sous Linux (Debian, Ubuntu et dérivés), `.dmg` sous macOS, `.msi` sous Windows |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | Le même installateur **avec tous les [plugins](../extensions/index.md) intégrés** déjà installés (voir plus bas) |
| `marginalia-<version>-<os>-<arch>-app` | L'application : `Marginalia.app` sous macOS, `Marginalia.exe` sous Windows, `bin/Marginalia` sous Linux |
| `marginalia-<version>-<os>-<arch>` | Un dossier portable lancé par un script, avec des [options](#options) de ligne de commande |

Des versions existent pour Windows x64, macOS (Apple Silicon et Intel) et Linux (x64 et arm64). `<arch>` dans le nom du
fichier vaut `x86_64` pour les processeurs Intel et AMD 64 bits (Windows, macOS Intel, Linux) et `aarch64` pour ARM
(Apple Silicon, Linux arm64).

**Vérifier un téléchargement (facultatif).** Chaque fichier est attesté par GitHub : un enregistrement signé qui prouve que la
compilation propre au dépôt de Marginalia l'a produit, à partir de quel commit. Avec l'[outil en ligne de commande de GitHub](https://cli.github.com/) :

```sh
gh attestation verify marginalia-1.12.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

Il affiche *Verification succeeded* pour un fichier qui est exactement ce que la compilation a produit, et échoue pour un fichier modifié.

<a id="install-and-start"></a>

## Installer et démarrer

+++ macOS
Avec l'installateur : ouvrez le `.dmg` et faites glisser *Marginalia* dans *Applications*. Avec l'archive :

1. Extrayez l'archive et déplacez `Marginalia.app` dans *Applications*.
2. Ouvrez-la. L'application est signée par son développeur. Quand une version est aussi notarisée par Apple, son `.dmg` s'ouvre sans
   question. Sinon (une version plus ancienne, ou non notarisée), macOS refuse de l'ouvrir la première fois : ouvrez
   *System Settings → Privacy & Security*, descendez jusqu'au message concernant Marginalia et cliquez sur *Open Anyway*, ou
   exécutez :

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
Avec l'installateur : lancez le `.msi`. Il s'installe pour votre utilisateur (aucun droit d'administrateur n'est nécessaire), ajoute Marginalia au menu Démarrer et au bureau, et un `.msi` plus récent met à niveau la version installée (vos données restent dans `.marginalia`). Avec l'archive :

1. Extrayez l'archive.
2. Lancez `Marginalia\Marginalia.exe`.
3. SmartScreen peut avertir d'un éditeur inconnu. Cliquez sur *More info* → *Run anyway*.
+++ Linux
Avec le `.deb` (Debian, Ubuntu et dérivés) :

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

Il s'installe dans `/opt/marginalia` et ajoute *Marginalia* au menu des applications ; `sudo apt remove marginalia` le supprime (vos données dans `~/.marginalia` restent). Avec l'archive :

1. Extrayez l'archive.
2. Lancez `Marginalia/bin/Marginalia`.
+++ Dossier portable
1. Extrayez l'archive.
2. Lancez `bin/marginalia` (`bin\marginalia.bat` sous Windows).
+++

Le démarrage prend quelques secondes. Marginalia s'ouvre ensuite dans votre navigateur à l'adresse `http://127.0.0.1:8765` et affiche la boîte de dialogue de
[premier démarrage](first-start.md).

<a id="installer-with-the-plugins"></a>

### Installateur avec les plugins

L'installateur **complet** (`-full` dans le nom du fichier) est la même application et apporte tous les plugins qui font partie de Marginalia
(les fournisseurs Anthropic et Google, Reviewer, Beta Readers, Side Query, Arc Outline, les générateurs et le reste). Au
premier démarrage de Marginalia, les plugins sont copiés dans `~/.marginalia/extensions` et apparaissent dans *Admin → Extensions* ;
avec l'installateur simple, vous les y installez vous-même, un par un.

- Un plugin n'est installé qu'une fois. Si vous le retirez dans *Admin → Extensions*, il reste retiré, y compris après une mise à jour vers une
  version plus récente de Marginalia (qui apporte les plugins plus récents et les place à côté des anciens ; Marginalia utilise le
  plus récent et conserve les anciens JAR dans `extensions/old-versions`). Un plugin nouveau dans une mise à jour est installé.
- Installer l'installateur complet par-dessus le simple (ou l'inverse) conserve vos données et vos réglages, comme
  toute mise à jour.
- L'installateur simple ne supprime pas de plugins. Les plugins que vous avez installés vous-même ne sont jamais touchés.

<a id="tray-icon"></a>

## Icône de la zone de notification

Pendant qu'elle tourne, Marginalia affiche son icône (une page de manuscrit avec un petit arbre ramifié dans la marge) dans la zone de notification du système (dans la barre des menus sous macOS). Son menu comporte deux
éléments :

- **Open Marginalia** - rouvre Marginalia dans le navigateur, par exemple après que vous avez fermé l'onglet.
- **Quit Marginalia** - arrête le serveur. Fermer l'onglet du navigateur n'arrête pas Marginalia.

Lancer l'application une seconde fois alors qu'elle tourne déjà ne fait que l'ouvrir dans le navigateur.

![L'icône de la zone de notification et son menu](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## Où se trouvent vos données

| Quoi | Où |
|---|---|
| Base de données, sauvegardes, extensions | `~/.marginalia` (`%USERPROFILE%\.marginalia` sous Windows) |
| Journaux | `~/.marginalia/desktop/logs/marginalia.log` (l'exécution précédente est conservée sous `marginalia.log.1`) |

Pour déplacer Marginalia vers un autre ordinateur, quittez-la et copiez le dossier `.marginalia` (avec `secret.key`, qui
déchiffre les clés d'API enregistrées). Avant des changements importants, faites une
[sauvegarde de la base de données](../administration/database-backups.md).

## Options

Le lanceur portable accepte ces options :

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning Autres adresses
Avec `--host 0.0.0.0` (ou une autre adresse), Marginalia est accessible depuis votre réseau en HTTP simple. Pour un accès depuis
d'autres appareils, utilisez plutôt le [serveur](docker-server.md) derrière HTTPS.
!!!

<a id="updating"></a>

## Mise à jour

Quittez Marginalia, remplacez l'application (ou le dossier portable) par la nouvelle version et relancez-la. Vos données restent dans
`.marginalia` et sont mises à niveau automatiquement au premier démarrage ; avant que la structure de la base de données ne change,
Marginalia en enregistre une [copie](../administration/database-backups.md#copy-before-an-upgrade) dans `db-backups`. Les extensions sont conçues pour une version de Marginalia, il faut donc
les mettre à jour en même temps (voir [Gérer les extensions](../administration/extensions.md)).

<a id="uninstalling"></a>

## Désinstallation

Supprimez l'application ou le dossier. Pour supprimer aussi vos données, supprimez le dossier `.marginalia`.
