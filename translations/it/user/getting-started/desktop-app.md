---
label: App desktop
order: 100
---

# App desktop

L'app desktop è una versione autonoma di Marginalia pensata per un solo computer. Include il proprio runtime Java e il proprio server, resta in ascolto solo sul tuo computer e si apre nel browser predefinito.

## Download

Scarica l'installer o l'archivio per il tuo sistema dalla [pagina delle release](https://github.com/Enerccio/Marginalia/releases). Per ogni sistema vengono pubblicate quattro varianti:

| File | Contenuto |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | L'installer: `.deb` su Linux (Debian, Ubuntu e derivate), `.dmg` su macOS, `.msi` su Windows |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | Lo stesso installer **con tutti i [plugin](../extensions/index.md) integrati** già installati (vedi sotto) |
| `marginalia-<version>-<os>-<arch>-app` | L'app: `Marginalia.app` su macOS, `Marginalia.exe` su Windows, `bin/Marginalia` su Linux |
| `marginalia-<version>-<os>-<arch>` | Una cartella portatile avviata con uno script, con [opzioni](#options) da riga di comando |

Sono disponibili build per Windows x64, macOS (Apple Silicon e Intel) e Linux (x64 e arm64). `<arch>` nel nome del file è `x86_64` per i processori Intel e AMD a 64 bit (Windows, macOS Intel, Linux) e `aarch64` per ARM (Apple Silicon, Linux arm64).

**Verificare un download (facoltativo).** Ogni file è attestato da GitHub: un record firmato che certifica che è stato prodotto dalla build del repository di Marginalia, e da quale commit. Con lo [strumento da riga di comando di GitHub](https://cli.github.com/):

```sh
gh attestation verify marginalia-1.13.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

Per un file identico a quello prodotto dalla build compare *Verification succeeded*; per un file modificato la verifica fallisce.

<a id="install-and-start"></a>

## Installazione e avvio

+++ macOS
Con l'installer: apri il file `.dmg` e trascina *Marginalia* in *Applicazioni*. Con l'archivio:

1. Estrai l'archivio e sposta `Marginalia.app` in *Applicazioni*.
2. Aprila. L'app è firmata dal suo sviluppatore. Quando una release è anche notarizzata da Apple, il suo `.dmg` si apre senza alcuna domanda. Altrimenti (una release precedente, o non notarizzata) macOS si rifiuta di aprirla la prima volta: apri *Impostazioni di Sistema → Privacy e sicurezza*, scorri fino al messaggio su Marginalia e fai clic su *Apri comunque*, oppure esegui:

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
Con l'installer: esegui il file `.msi`. Si installa per il tuo utente (non servono diritti di amministratore), aggiunge Marginalia al menu Start e al desktop, e un `.msi` più recente aggiorna la versione installata (i tuoi dati restano in `.marginalia`). Con l'archivio:

1. Estrai l'archivio.
2. Esegui `Marginalia\Marginalia.exe`.
3. SmartScreen potrebbe segnalare un editore sconosciuto. Fai clic su *Ulteriori informazioni* → *Esegui comunque*.
+++ Linux
Con il file `.deb` (Debian, Ubuntu e derivate):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

Si installa in `/opt/marginalia` e aggiunge *Marginalia* al menu delle applicazioni; `sudo apt remove marginalia` lo rimuove (i tuoi dati in `~/.marginalia` restano). Con l'archivio:

1. Estrai l'archivio.
2. Esegui `Marginalia/bin/Marginalia`.
+++ Cartella portatile
1. Estrai l'archivio.
2. Esegui `bin/marginalia` (`bin\marginalia.bat` su Windows).
+++

L'avvio richiede qualche secondo. Poi Marginalia si apre nel browser all'indirizzo `http://127.0.0.1:8765` e mostra la finestra di [primo avvio](first-start.md).

<a id="installer-with-the-plugins"></a>

### Installer con i plugin

L'installer **completo** (`-full` nel nome del file) è la stessa app e include ogni plugin che fa parte di Marginalia (i provider Anthropic e Google, Reviewer, Beta Readers, Side Query, Arc Outline, i generatori e così via). La prima volta che Marginalia si avvia, i plugin vengono copiati in `~/.marginalia/extensions` e compaiono in *Admin → Extensions*; con l'installer semplice devi installarli tu da lì, uno per uno.

- Un plugin viene installato una sola volta. Se lo rimuovi in *Admin → Extensions*, resta rimosso, anche dopo l'aggiornamento a una versione più recente di Marginalia (che porta i plugin più recenti e li affianca a quelli vecchi; Marginalia usa i più recenti e conserva i JAR più vecchi in `extensions/old-versions`). Un plugin nuovo in un aggiornamento viene installato.
- Installare l'installer completo sopra quello semplice (o viceversa) conserva i tuoi dati e le tue impostazioni, così come ogni aggiornamento.
- L'installer semplice non rimuove i plugin. I plugin che hai installato tu non vengono mai toccati.

<a id="tray-icon"></a>

## Icona nella barra di sistema

Mentre è in esecuzione, Marginalia mostra la sua icona (una pagina di manoscritto con un piccolo albero ramificato nel margine) nell'area di notifica della barra di sistema (nella barra dei menu su macOS). Il suo menu ha due voci:

- **Open Marginalia** - apre di nuovo Marginalia nel browser, ad esempio dopo che hai chiuso la scheda.
- **Quit Marginalia** - arresta il server. Chiudere la scheda del browser non arresta Marginalia.

Se avvii l'app una seconda volta mentre è già in esecuzione, viene solo aperta nel browser.

![L'icona nella barra di sistema e il suo menu](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## Dove si trovano i tuoi dati

| Cosa | Dove |
|---|---|
| Database, backup, estensioni | `~/.marginalia` (`%USERPROFILE%\.marginalia` su Windows) |
| Log | `~/.marginalia/desktop/logs/marginalia.log` (l'esecuzione precedente viene conservata come `marginalia.log.1`) |

Per spostare Marginalia su un altro computer, chiudilo e copia la cartella `.marginalia` (insieme a `secret.key`, che decifra le chiavi API salvate). Prima di modifiche importanti, fai un [backup del database](../administration/database-backups.md).

<a id="options"></a>

## Opzioni

Il launcher portatile accetta queste opzioni:

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning Altri indirizzi
Con `--host 0.0.0.0` (o un altro indirizzo) Marginalia è raggiungibile dalla tua rete tramite semplice HTTP. Per accedere da altri dispositivi usa invece il [server](docker-server.md) dietro HTTPS.
!!!

<a id="updating"></a>

## Aggiornamento

Chiudi Marginalia, sostituisci l'app (o la cartella portatile) con la nuova versione e avviala di nuovo. I tuoi dati restano in `.marginalia` e vengono aggiornati automaticamente al primo avvio; prima che la struttura del database cambi, Marginalia ne salva una [copia](../administration/database-backups.md#copy-before-an-upgrade) in `db-backups`. Le estensioni sono costruite per una specifica versione di Marginalia, quindi aggiornale contemporaneamente (vedi [Gestire le estensioni](../administration/extensions.md)).

<a id="uninstalling"></a>

## Disinstallazione

Elimina l'app o la cartella. Per rimuovere anche i tuoi dati, elimina la cartella `.marginalia`.
