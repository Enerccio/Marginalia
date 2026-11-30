---
label: Serveur (Docker)
order: 90
---

# Serveur (Docker)

Faites tourner Marginalia en tant que serveur quand plusieurs personnes l'utilisent, ou quand vous voulez l'ouvrir depuis d'autres appareils. Chaque utilisateur
dispose de ses propres livres, lorebooks, fournisseurs d'inférence et protocoles.

<a id="requirements"></a>

## Prérequis

- [Docker](https://docs.docker.com/get-docker/) avec Docker Compose
- Environ 1 Go de mémoire pour Marginalia
- Pour un accès par Internet : un domaine et un proxy inverse avec HTTPS (voir [ci-dessous](#https-and-reverse-proxy))

<a id="install"></a>

## Installation

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
docker compose up -d
```

Le premier `docker compose up` construit l'image à partir des sources, ce qui prend quelques minutes. Marginalia écoute ensuite sur le port
**8080**. Ouvrez `http://<server>:8080` et créez le compte administrateur (voir [Premier démarrage](first-start.md)).

<a id="prebuilt-image"></a>

### Image préconstruite

Au lieu de construire à partir des sources, vous pouvez utiliser l'image publiée avec chaque version (`linux/amd64` et `linux/arm64`).
Dans `docker-compose.yml`, remplacez le bloc `build:` par `image:` :

```yaml
services:
  marginalia:
    image: ghcr.io/enerccio/marginalia:latest
```

`latest` désigne la version la plus récente, `edge` la version de développement, et `1.1.0` (ou `1.1`) fige une version précise. Le reste
du fichier ne change pas.

## Configuration

Tout se règle dans `docker-compose.yml` :

```yaml
services:
  marginalia:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: marginalia-app
    restart: unless-stopped
    ports:
      - "8080:8080"
    volumes:
      - ./data:/var/marginalia/.marginalia
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/var/marginalia/.marginalia/heapdump.hprof
```

| Réglage | Rôle |
|---|---|
| `ports` | `"8080:8080"` publie Marginalia sur le port 8080 de l'hôte. Utilisez `"127.0.0.1:8080:8080"` quand seul un proxy inverse situé sur le même hôte doit pouvoir l'atteindre. |
| `volumes` | `./data` contient la base de données, les sauvegardes et les extensions. Conservez-le et incluez-le dans les sauvegardes de votre serveur. Il est créé au premier démarrage s'il n'existe pas ; au démarrage, le conteneur l'attribue à l'utilisateur sous lequel Marginalia s'exécute à l'intérieur du conteneur (`jetty`), si bien que les fichiers qu'il contient appartiennent à l'identifiant de cet utilisateur sur l'hôte. |
| `-Xmx1g` | Mémoire maximale. Augmentez-la (par exemple `-Xmx2g`) pour de nombreux utilisateurs ou de très gros livres. |

Après avoir modifié le fichier, appliquez les changements avec `docker compose up -d`.

<a id="environment-variables"></a>

### Variables d'environnement

Les réglages propres à Marginalia sont des variables d'environnement du service, à côté de `JAVA_TOOL_OPTIONS` :

```yaml
    environment:
      - JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia -Xms256m -Xmx1g
      - MARGINALIA_DEFAULT_LANGUAGE=ja
      - MARGINALIA_PERSISTENT_LOGIN_TTL=604800
      - MARGINALIA_TRUSTED_PROXIES=172.16.0.0/12
```

| Variable | Valeur par défaut | Rôle |
|---|---|---|
| `MARGINALIA_DATA` | `~/.marginalia` (`/var/marginalia/.marginalia` dans l'image) | Dossier de la base de données, des sauvegardes, des extensions et de la clé qui chiffre les clés d'API. Ne le changez qu'avec un volume correspondant (`./data:/your/folder`) ; le conteneur corrige le propriétaire de ce dossier au démarrage. |
| `MARGINALIA_DEFAULT_LANGUAGE` | `en` | Langue de la page de connexion et des utilisateurs qui n'en ont pas choisi (`en` ou `ja` ; la langue d'une extension ne peut pas être utilisée ici). |
| `MARGINALIA_ALLOW_PERSISTENT_LOGIN` | `true` | `false` masque *Save login*. |
| `MARGINALIA_PERSISTENT_LOGIN_TTL` | `2592000` | Durée de conservation d'une connexion enregistrée, en secondes (30 jours). |
| `MARGINALIA_TRUSTED_PROXIES` | vide | Proxys inverses dont l'en-tête `X-Forwarded-For` est pris en compte, voir [ci-dessous](#https-and-reverse-proxy). Remplace `-DtrustedProxies`. |
| `MARGINALIA_COOKIE_NAMESPACE` | vide | Un nom placé devant les noms des cookies de *Save login*, voir [Plusieurs applications sur un même hôte](#several-applications-on-one-host). Le définir déconnecte tous ceux qui avaient enregistré leur connexion. |
| `MARGINALIA_SESSION_COOKIE` | `JSESSIONID_MARGINALIA` dans l'image (`JSESSIONID` en dehors) | Nom du cookie de session, voir [Plusieurs applications sur un même hôte](#several-applications-on-one-host). |

Les mêmes réglages peuvent être passés comme options Java, `-Dmarginalia.default-language=ja`, qui ont priorité sur les
variables. Une valeur qui ne convient pas (du texte à la place du nombre de secondes, une langue inconnue) empêche Marginalia de
démarrer ; la raison figure dans le journal.

<a id="https-and-reverse-proxy"></a>

## HTTPS et proxy inverse

!!!danger N'utilisez pas HTTP en clair sur Internet
Les mots de passe et les cookies de connexion sont envoyés avec chaque requête. En HTTP en clair, n'importe qui sur le trajet peut les lire.
Placez Marginalia derrière un proxy inverse avec HTTPS.
!!!

L'option *Save login* de l'écran de connexion nécessite elle aussi HTTPS : ses cookies sont marqués comme sécurisés, les navigateurs ne les conservent donc
que sur des connexions HTTPS.

Marginalia met la page à jour par une connexion WebSocket, le proxy doit donc transmettre les passages en WebSocket. Exemples
pour `marginalia.example.com` :

+++ Caddy
Caddy obtient le certificat et transmet automatiquement les WebSockets.

```
marginalia.example.com {
    reverse_proxy localhost:8080
}
```
+++ nginx
```nginx
server {
    listen 443 ssl;
    server_name marginalia.example.com;

    ssl_certificate     /etc/letsencrypt/live/marginalia.example.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/marginalia.example.com/privkey.pem;

    client_max_body_size 100m;   # uploads of backups and extensions

    location / {
        proxy_pass http://127.0.0.1:8080;
        proxy_http_version 1.1;
        proxy_set_header Upgrade $http_upgrade;
        proxy_set_header Connection "upgrade";
        proxy_set_header Host $host;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        proxy_read_timeout 1h;   # long generations keep the connection open
    }
}
```
+++

Les échecs de connexion sont limités par utilisateur et par adresse de client (après 30 échecs depuis une même adresse, les connexions depuis celle-ci sont
refusées pendant une durée croissante, jusqu'à 15 minutes). Marginalia ne se fie à l'en-tête `X-Forwarded-For` que s'il provient d'un proxy que vous
avez désigné : sans cela, tous les utilisateurs semblent venir de l'adresse du proxy, et 30 échecs de n'importe qui bloquent tout le monde pendant un
moment. Conservez l'en-tête dans la configuration du proxy (comme ci-dessus) et définissez `MARGINALIA_TRUSTED_PROXIES=<address or range of the proxy>`
dans la section `environment` de `docker-compose.yml`. Un proxy sur l'hôte Docker atteint le conteneur depuis le réseau
Docker, normalement `172.16.0.0/12` ; plusieurs entrées se séparent par des virgules. La limitation est gardée en mémoire,
redémarrer Marginalia la remet à zéro.

<a id="several-applications-on-one-host"></a>

### Plusieurs applications sur un même hôte

Les navigateurs conservent les cookies par nom d'hôte, **et non par port** : Marginalia sur `localhost:8080` et un autre programme sur
`localhost:8090` (ou deux programmes sur un même domaine derrière un même proxy) partagent les cookies de `localhost`. Quand l'autre programme
est lui aussi une application web Java (une autre application bâtie sur la plateforme de Marginalia, un second Marginalia), les deux utilisent le
cookie de session `JSESSIONID` et chaque visite de l'un vous déconnecte de l'autre. C'est pourquoi l'image nomme son cookie de
session `JSESSIONID_MARGINALIA`. Quand vous faites tourner deux conteneurs Marginalia sur un même hôte, donnez d'autres noms au second :
`MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA2` et `MARGINALIA_COOKIE_NAMESPACE=second` (les cookies de *Save login*). Un
nom d'hôte distinct pour chacun (`marginalia.example.com`, `other.example.com`) évite le problème sans aucun réglage.

<a id="models-on-the-same-machine"></a>

## Modèles sur la même machine

À l'intérieur du conteneur, `localhost` désigne le conteneur lui-même, et non le serveur. Pour utiliser un serveur de modèles qui tourne sur
l'hôte Docker (llama.cpp, Ollama, LM Studio...), utilisez l'adresse `http://host.docker.internal:<port>/v1` dans le
[fournisseur d'inférence](../inference-providers.md). Sous Linux, ajoutez ceci au service dans `docker-compose.yml` :

```yaml
    extra_hosts:
      - "host.docker.internal:host-gateway"
```

Le serveur de modèles doit également écouter sur une adresse que le conteneur peut atteindre, et pas seulement sur `127.0.0.1`.

<a id="updating"></a>

## Mise à jour

```sh
git pull
docker compose up -d --build
```

Avec l'[image préconstruite](#prebuilt-image), utilisez plutôt `docker compose pull` et `docker compose up -d`.

La base de données est mise à niveau automatiquement au démarrage de la nouvelle version. Marginalia enregistre une
[copie de la base de données](../administration/database-backups.md#copy-before-an-upgrade) avant d'en modifier la structure,
mais faites d'abord aussi une [sauvegarde de la base de données](../administration/database-backups.md) de votre côté.

<a id="automatic-updates"></a>

### Mises à jour automatiques

`rebuild.sh` (Linux, macOS) et `rebuild.bat` (Windows), à la racine du dépôt, font la mise à jour pour vous ; lancez-les à
la main, depuis une tâche cron ou depuis une tâche planifiée. Ils récupèrent le dépôt distant de la branche sur laquelle se trouve la copie de travail (quelle qu'elle soit)
et ne font rien s'il n'y a rien de nouveau (`--force` reconstruit et redémarre quand même, par exemple après une modification de
`docker-compose.yml`). Sinon, ils exécutent `git pull`, construisent les [plugins fournis](#plugins) et l'image **pendant que
Marginalia continue de tourner**, puis arrêtent le conteneur, copient les JAR des plugins dans `data/extensions` (en remplaçant ceux
qui sont installés) et démarrent la nouvelle version. Si une étape échoue, le script s'arrête avec un message ; quand il s'agit du pull
ou d'une construction, l'ancienne version tourne toujours, et l'exécution suivante reconstruit.

`--stop-first` arrête le conteneur avant la construction, pour un serveur qui n'a pas assez de mémoire pour l'application
et la construction en même temps ; Marginalia est alors indisponible pendant toute la construction.

Sous Linux, il n'est pas du tout nécessaire de lancer les scripts à la main : une fois le surveillant de mise à jour installé, un administrateur met à jour le
serveur à l'aide d'un bouton, voir [Mises à jour](../administration/updates.md).

## Plugins

L'image Docker ne contient pas les [extensions](../extensions/index.md), et celles-ci doivent être construites à partir des mêmes
sources que l'application. Vous n'avez besoin ni de Java ni de Maven pour cela : `marginalia/plugins/docker-compose.yml` les construit
toutes dans un conteneur, qui construit d'abord l'application puis chaque plugin, et copie les JAR dans
`marginalia/plugins/build` :

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

La première construction prend plusieurs minutes (elle télécharge les dépendances de l'application). Copiez ensuite les JAR dans
`data/extensions` et redémarrez Marginalia, ou chargez-les dans *Admin → Extensions* (voir
[Extensions](../administration/extensions.md)). `rebuild.sh` / `rebuild.bat` font la copie pour vous : sur un serveur
qui les utilise, les plugins sont donc toujours mis à jour en même temps que l'application.
<a id="health"></a>

## État de santé

L'image dispose d'une vérification d'état Docker : `docker ps` affiche `(health: starting)` pendant le démarrage de Marginalia (jusqu'à deux
minutes), puis `(healthy)`. L'état est `unhealthy` lorsque `http://localhost:8080/health` cesse de répondre avec `200`. Docker
ne redémarre pas de lui-même un conteneur défaillant ; utilisez cet état pour votre surveillance ou un outil de réparation automatique.

`/health` ne demande aucune connexion, un outil de surveillance ou un répartiteur de charge peut donc l'utiliser aussi (à travers le proxy :
`https://marginalia.example.com/health`). Il répond `200` et `{"status":"UP"}` lorsque Marginalia fonctionne et que sa base de données
répond, et `503` avec `{"status":"DOWN",...}` pendant le démarrage ou en cas de problème. Il n'affiche rien d'autre
(ni version ni détails) ; le journal en donne la raison.

<a id="logs"></a>

## Journaux

```sh
docker compose logs -f marginalia
```
