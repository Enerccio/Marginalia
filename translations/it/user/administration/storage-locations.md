---
label: Posizioni di archiviazione
order: 84
---

# Posizioni di archiviazione

Marginalia conserva i file dei suoi utenti nella propria [cartella dei dati](index.md#the-data-folder). I file di grandi dimensioni, soprattutto i video, possono stare meglio su un altro disco. Una **posizione di archiviazione** è una cartella esterna alla cartella dei dati che si apre a utenti scelti. Le [estensioni](extensions.md) che lavorano con file di grandi dimensioni offrono le posizioni che un utente può usare; i file compaiono nelle [Risorse](../resources.md) dell'utente come *File esterno*.

<a id="adding-a-location"></a>

## Aggiungere una posizione

1. Apri la scheda **Posizioni di archiviazione** della pagina di amministrazione e fai clic su **Aggiungi posizione**.
2. Inserisci un **Nome**, che gli utenti vedranno, e la **Cartella sul server**, cioè il suo percorso completo. La cartella deve esistere.
3. Scegli l'**Uso dei file**. Non può essere cambiato in seguito.

    | | |
    |---|---|
    | **Gestita** | I file caricati dagli utenti vengono scritti qui, in una cartella per ciascun utente. Un utente può usare solo i propri file. La scheda [File di risorse](resource-files.md) trova ed elimina quelli che non sono più usati da nulla. |
    | **Collegata** | La cartella contiene già dei file, per esempio una raccolta di video. Gli utenti possono sfogliarli e usarli. Marginalia si limita a leggerli: qui non scrive, non sposta e non elimina mai nulla. |

4. Scegli gli **Utenti che possono usarla**. Questo vale anche per gli amministratori: aggiungi te stesso se vuoi usare la posizione.
5. **Prova** verifica che la cartella esista e possa essere letta e, per una posizione gestita, che Marginalia possa scriverci. **Salva** esegue le stesse verifiche.

![Aggiunta di una posizione di archiviazione](../../images/admin-storage-locations.png)

!!!warning
Ogni utente di una posizione collegata può vedere e usare **tutti i file della cartella e delle sue sottocartelle**, tranne quelli nascosti (il cui nome inizia con un punto). I collegamenti che portano fuori dalla cartella non vengono seguiti.
!!!

La cartella non può essere la cartella dei dati di Marginalia, trovarsi al suo interno né contenerla. Una cartella gestita non deve sovrapporsi alla cartella di un'altra posizione, e due installazioni non possono condividerne una.

<a id="with-docker"></a>

## Con Docker

Il container vede solo le cartelle che vi monti. Aggiungi ciascuna come volume in `docker-compose.yml`, `:ro` (sola lettura) per una posizione collegata:

```yaml
    volumes:
      - ./data:/var/marginalia/.marginalia
      - /mnt/disk2/marginalia-videos:/media/managed
      - /mnt/disk2/film-archive:/media/archive:ro
```

Riavvia il container e inserisci come cartella il percorso **nel container**: `/media/managed`, `/media/archive`.

Una cartella gestita deve essere scrivibile per l'utente `jetty` del container. Marginalia non cambia il proprietario di queste cartelle; fallo una volta sola:

```sh
docker compose exec -u root marginalia chown jetty:jetty /media/managed
```

<a id="when-the-disk-is-not-there"></a>

## Quando il disco non c'è

I file di una posizione non montata sono **non disponibili**, non persi: libri e risorse continuano a puntare a essi e funzionano di nuovo non appena il disco torna. Nel frattempo *File di risorse* salta la posizione.

Marginalia inserisce un piccolo file chiamato `.storage-location` in una cartella gestita. Se manca, il disco viene considerato non montato e non viene scritto nulla, così i caricamenti non finiscono mai in un punto di montaggio vuoto. Lascia il file dove si trova e spostalo insieme alla cartella quando la sposti.

<a id="changing-and-removing-a-location"></a>

## Modificare e rimuovere una posizione

- **Spostare la cartella**: spostala con tutto il suo contenuto, poi modifica la posizione e inserisci la nuova cartella. I file vengono ritrovati lì.
- **Togliere un utente dall'elenco**: i file che usa dalla posizione diventano non disponibili per lui, e per i lettori dei suoi libri pubblicati, finché non lo aggiungi di nuovo.
- **Rimuovere una posizione** non elimina alcun file. Il messaggio indica quanti dei suoi file sono in uso; diventano non disponibili. Aggiungi una posizione con la stessa cartella e lo stesso uso dei file per recuperarli.

<a id="backups"></a>

## Backup

I file esterni non sono inclusi in nessun backup creato da Marginalia: né in un [backup di un libro](../books/backups.md#external-files) né in un [backup del database](database-backups.md). Esegui tu stesso il backup delle cartelle.
