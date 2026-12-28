---
label: Amministrazione
order: 910
icon: tools
---

# Amministrazione

Gli amministratori gestiscono l'installazione di Marginalia: gli account degli utenti, i backup del database, la pulizia dei dati eliminati,
gli aggiornamenti e le estensioni. Il primo account, creato al [primo avvio](../getting-started/first-start.md), è un amministratore;
può rendere amministratori anche altri utenti.

Gli amministratori sono anche utenti normali con i propri libri: non vedono i libri, i lorebook o le impostazioni degli altri utenti, ma soltanto i lorebook e i protocolli che quegli utenti condividono con tutti.

<a id="the-admin-page"></a>

## La pagina Amministratore

Gli amministratori hanno un pulsante **Amministratore** in fondo all'area di lavoro. Nel [layout per telefono](../phone.md#administration) (una finestra
più stretta di 768 pixel) è la scheda **Amministratore** del pannello laterale. Apre la pagina di amministrazione con queste schede:

| Scheda | |
|---|---|
| **Utenti** | Creare, modificare ed eliminare account, e assegnare agli utenti i [permessi](permissions.md). Vedi [Utenti](users.md). |
| **Backup del database** | Backup dell'intero database, su richiesta o pianificati, e il loro ripristino. Vedi [Backup del database](database-backups.md). |
| **Pulizia** | Rimuovere definitivamente i dati eliminati. Vedi [Pulizia](cleanup.md). |
| **File di risorse** | Trovare i file delle risorse che non sono più usate da nulla, scaricarli come ZIP ed eliminarli dal disco. Vedi [File di risorse](resource-files.md). |
| **Posizioni di archiviazione** | Cartelle esterne alla cartella dei dati per file di grandi dimensioni, come i video, e chi può usarle. Vedi [Posizioni di archiviazione](storage-locations.md). |
| **Assistente di aiuto** | La chat che risponde alle domande a partire dal manuale: il modello, i prompt e chi ne sostiene il costo. Vedi [Assistente di aiuto](help-assistant.md). |
| **Agenti** | Il prompt di sistema e il prompt di compattazione che gli agenti seguono quando né loro né il loro utente ne hanno uno proprio. Vuoto significa il prompt integrato; l'icona di informazioni ha **Inserisci il template predefinito**, che lo compila in modo che tu possa modificarne una copia. Ciò che gli utenti possono fare con gli agenti è un loro [permesso](permissions.md). C'è anche **Gli agenti possono inviare messaggi ai webhook degli utenti**: il server chiama l'indirizzo che un utente ha scritto nelle proprie impostazioni quando un agente ha bisogno di lui e l'applicazione è chiusa ([Quando non ci sei](../agents.md#when-you-are-not-there)); disattivalo dove questo non è accettabile. |
| **Comandi degli agenti** | Quali comandi si possono assegnare a ciascun tipo di agente: una scheda per gli **Agenti dei libri** (per impostazione predefinita tutti i comandi) e una per gli **Agenti dei lorebook** (per impostazione predefinita i comandi dei lorebook e delle estensioni che lavorano sui lorebook). Seleziona un comando per offrirlo a quel tipo di agente, per esempio un generatore di nomi agli agenti dei lorebook, oppure deselezionalo per non darglielo; i comandi che funzionano solo insieme (un elenco di categorie di nomi e il generatore di nomi) vengono selezionati e deselezionati insieme; un agente riceve comunque solo i comandi che il suo elenco consente. Ciò che selezioni o deselezioni resta tale anche quando l'estensione del comando viene installata di nuovo o aggiornata; il pulsante di ripristino riporta il comando al suo valore predefinito. |
| **Statistiche** | Se le [statistiche di scrittura](../books/statistics.md) vengono registrate o meno, per quanto tempo vengono conservate, e la cancellazione delle statistiche di un utente o di tutti. Vedi [Statistiche](statistics.md). |
| **Processi** | Il registro di tutto ciò che è stato chiesto a un'IA esterna (chi, quando, quali chiamate, come sono finite), un filtro che elimina a mano le voci vecchie, e la pagina `/jobs` con i processi in esecuzione adesso. Vedi [Processi](jobs.md). |
| **GPU** | Una sola scheda grafica condivisa dal modello linguistico e dai server di immagini e voce: le GPU, i blocchi GPU (come ogni modello viene caricato e la scheda liberata da esso) e i passaggi che eseguono, che cosa contiene ora ciascuna GPU e **Scarica ora**. Vedi [GPU](gpus.md). |
| **Aggiorna** | Su un server Docker: la versione in esecuzione, la versione più recente del ramo che il server segue, e il pulsante che aggiorna e riavvia Marginalia. Vedi [Aggiornamenti](updates.md). |
| **Accesso API** | Come i programmi possono accedere all'[API HTTP](../account.md#api-keys): le **Chiavi API**, l'**Accesso dei dispositivi (OAuth)** (disattivato per impostazione predefinita) e se **Tutti gli utenti possono usare l'API** (disattivato: solo gli amministratori e gli utenti con il permesso *Accesso API*), e quanto durano i token dei dispositivi (**Access token lifetime**, **Refresh token lifetime**). Disattivare una modalità blocca subito le sue chiavi o i suoi dispositivi; riattivandola tornano a funzionare. |
| **Estensioni** | Installare e rimuovere le estensioni. Vedi [Gestione delle estensioni](extensions.md). |

![La scheda Agenti della pagina Amministratore](../../images/admin-agents.png)

![La scheda Comandi degli agenti: il generatore di nomi selezionato per gli agenti dei lorebook](../../images/admin-agent-commands.png)

![La scheda Accesso API della pagina Amministratore con l'accesso dei dispositivi attivato](../../images/admin-api-access.png)

<a id="the-data-folder"></a>

## La cartella dei dati

Tutto ciò che Marginalia memorizza si trova nella cartella `.marginalia` nella home dell'utente che lo esegue (`./data`
sull'host con la [configurazione Docker](../getting-started/docker-server.md)):

| Percorso | |
|---|---|
| `marginalia.sqlite` (con `-wal`, `-shm`) | Il database: utenti, libri, lorebook, impostazioni, tutto. |
| `secret.key` | Chiave che cifra le chiavi API nel database. Viene creata al primo avvio ed è leggibile solo dal suo proprietario (su Linux e macOS); senza di essa le chiavi API salvate non si possono leggere. Se è leggibile da altri utenti del computer, il log lo segnala: `chmod 600 secret.key`. |
| `db-backups/` | [Backup del database](database-backups.md). |
| `data/<login>/backups/manuscripts/<book id>/` | [Backup dei libri](../books/backups.md) di ciascun utente. |
| `extensions/` | I JAR delle [estensioni](extensions.md) installate. |
| `update/` | I file attraverso cui Marginalia e l'[update watcher](updates.md#setting-up-the-watcher) di un server Docker comunicano: lo stato, il log dell'ultimo aggiornamento, la richiesta. |
| `agent-workspaces/<agent id>/` | I file di un [agente](../agents.md#the-working-copy) (le sue note e i suoi rapporti, che conserva tra un'esecuzione e l'altra). |
| `agent-runs/<run id>/` | Ciò che un'esecuzione di un agente conserva: l'inizio del libro (per mostrarti le modifiche, rimosso insieme alla copia di lavoro), i checkpoint e i risultati (rimossi quando l'esecuzione viene eliminata dalla pulizia). |
| `desktop/logs/` | Log dell'[app desktop](../getting-started/desktop-app.md). |

Per fare il backup di un'intera installazione, ferma Marginalia e copia questa cartella (compreso `secret.key`). Mentre è in esecuzione, usa i
[backup del database](database-backups.md) per il database; i backup dei libri e le estensioni sono semplici file e si possono
copiare in qualsiasi momento.
