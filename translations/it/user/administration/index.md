---
label: Amministrazione
order: 910
icon: tools
---

# Amministrazione

Gli amministratori gestiscono l'installazione di Marginalia: gli account utente, i backup del database, la pulizia dei dati eliminati,
gli aggiornamenti e le estensioni. Il primo account, creato al [primo avvio](../getting-started/first-start.md), è un amministratore;
può rendere amministratori anche altri utenti.

Gli amministratori sono anche utenti normali con i propri libri: non vedono i libri, i lorebook o le impostazioni degli altri utenti, ma solo i lorebook e i protocolli che quegli utenti condividono con tutti.

<a id="the-admin-page"></a>

## La pagina Admin

Gli amministratori hanno un pulsante **Admin** in fondo all'area di lavoro. Nel [layout per telefono](../phone.md#administration) (una finestra
più stretta di 768 pixel) è la scheda **Admin** del pannello laterale. Apre la pagina di amministrazione con queste schede:

| Scheda | |
|---|---|
| **Users** | Creare, modificare ed eliminare gli account e assegnare agli utenti i [permessi](permissions.md). Vedi [Utenti](users.md). |
| **Database Backups** | Backup dell'intero database, su richiesta o programmati, e il loro ripristino. Vedi [Backup del database](database-backups.md). |
| **Cleanup** | Rimozione definitiva dei dati eliminati. Vedi [Pulizia](cleanup.md). |
| **Resource Files** | Trovare i file delle risorse che niente usa più, scaricarli come ZIP ed eliminarli dal disco. Vedi [File delle risorse](resource-files.md). |
| **Help assistant** | La chat che risponde alle domande in base al manuale: il modello, i prompt e chi ne paga l'uso. Vedi [Assistente di aiuto](help-assistant.md). |
| **Agents** | Il prompt di sistema e il prompt di compattazione che gli agenti seguono quando né loro né il loro utente ne hanno uno proprio. Se il campo è vuoto si usa il prompt integrato; l'icona delle informazioni ha **Insert Default Template**, che lo inserisce nel campo così puoi modificarne una copia. Che cosa gli utenti possono fare con gli agenti dipende dal loro [permesso](permissions.md). C'è anche **Agents may send messages to the webhooks of users**: il server chiama l'indirizzo che un utente ha digitato nelle proprie impostazioni quando un agente ha bisogno di lui e l'applicazione è chiusa ([Quando non ci sei](../agents.md#when-you-are-not-there)); disattivalo dove questo non è accettabile. |
| **Statistics** | Se le [statistiche di scrittura](../books/statistics.md) vengono registrate, per quanto tempo vengono conservate, e la cancellazione delle statistiche di un utente o di tutti. Vedi [Statistiche](statistics.md). |
| **Jobs** | Il registro di tutto ciò che è stato chiesto a un'IA esterna (chi, quando, quali chiamate, come sono finite), un filtro che elimina a mano le voci vecchie e la pagina `/jobs` con i processi in esecuzione in questo momento. Vedi [Processi](jobs.md). |
| **GPUs** | Una sola scheda grafica condivisa tra il modello linguistico e i server di immagini e voce: le GPU, i blocchi GPU (come viene caricato ciascun modello e come la scheda ne viene liberata) e i passaggi che eseguono, che cosa contiene ora ogni GPU e **Unload now**. Vedi [GPU](gpus.md). |
| **Update** | Su un server Docker: la versione in esecuzione, la versione più recente del ramo seguito dal server e il pulsante che aggiorna e riavvia Marginalia. Vedi [Aggiornamenti](updates.md). |
| **API access** | Come i programmi possono accedere all'[API HTTP](../account.md#api-keys): **API keys**, il **Device login (OAuth)** (disattivato per impostazione predefinita) e se **Every user may use the API** (disattivato: solo gli amministratori e gli utenti con il permesso *API access*), e quanto durano i token dei dispositivi (**Access token lifetime**, **Refresh token lifetime**). Disattivare una modalità blocca subito le relative chiavi o i relativi dispositivi; riattivandola tornano a funzionare. |
| **Extensions** | Installare e rimuovere le estensioni. Vedi [Gestire le estensioni](extensions.md). |

![La scheda Agents della pagina Admin](../../images/admin-agents.png)

![La scheda API access della pagina Admin con l'accesso da dispositivo attivato](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## La cartella dei dati

Tutto ciò che Marginalia memorizza si trova nella cartella `.marginalia` nella home dell'utente che lo esegue (`./data`
sull'host con la [configurazione Docker](../getting-started/docker-server.md)):

| Percorso | |
|---|---|
| `marginalia.sqlite` (con `-wal`, `-shm`) | Il database: utenti, libri, lorebook, impostazioni, tutto. |
| `secret.key` | La chiave che cifra le chiavi API nel database. Viene creata al primo avvio ed è leggibile solo dal suo proprietario (su Linux e macOS); senza di essa le chiavi API salvate non si possono leggere. Se è leggibile da altri utenti del computer, il registro lo segnala: `chmod 600 secret.key`. |
| `db-backups/` | [Backup del database](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Backup dei libri](../books/backups.md) di ciascun utente. |
| `extensions/` | I file JAR delle [estensioni](extensions.md) installate. |
| `update/` | I file attraverso cui comunicano Marginalia e l'[osservatore degli aggiornamenti](updates.md#setting-up-the-watcher) di un server Docker: lo stato, il registro dell'ultimo aggiornamento, la richiesta. |
| `agent-workspaces/<agent id>/` | I file di un [agente](../agents.md#the-working-copy) (le sue note e i suoi rapporti, che conserva tra un'esecuzione e l'altra). |
| `agent-runs/<run id>/` | Ciò che un'esecuzione di un agente conserva: lo stato iniziale del libro (per mostrarti le modifiche, rimosso insieme alla copia di lavoro), i checkpoint e le segnalazioni (rimossi quando l'esecuzione viene eliminata definitivamente dalla pulizia). |
| `desktop/logs/` | I registri dell'[applicazione desktop](../getting-started/desktop-app.md). |

Per fare il backup di un'intera installazione, arresta Marginalia e copia questa cartella (compreso `secret.key`). Mentre è in esecuzione, usa
i [backup del database](database-backups.md) per il database; i backup dei libri e le estensioni sono semplici file e si possono
copiare in qualsiasi momento.
