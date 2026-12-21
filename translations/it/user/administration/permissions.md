---
label: Permessi
order: 95
---

# Permessi

Un permesso consente a un singolo utente di fare qualcosa che non è per tutti. Gli amministratori assegnano i permessi agli utenti uno per uno;
un utente che non ne ha nessuno può fare tutto il resto in Marginalia come al solito (scrivere libri, costruire lorebook, usare i modelli che
gli amministratori [condividono](../inference-providers.md#shared-providers)).

| Permesso | Che cosa consente | Impostazioni |
|---|---|---|
| **Crea modelli propri** | Aggiungere [provider di inferenza](../inference-providers.md): senza di esso l'utente può usare solo i provider condivisi dagli amministratori; i provider che ha già continuano a funzionare e si possono ancora modificare. | |
| **Assistente di aiuto** | Fare domande all'[assistente di aiuto](help-assistant.md), la chat che risponde in base al manuale. | **Applica i limiti** e **Consenti di navigare nell'interfaccia**, vedi [Impostazioni di un permesso](#settings-of-a-permission). |
| **Agenti** | (Sperimentale, vedi [Agenti](../agents.md)) Le schede **Agenti dei libri** e **Agenti dei lorebook**: creare [agenti](../agents.md), clonarli ed eseguirli su un libro o un lorebook. | **Numero massimo di agenti**, **Esecuzioni simultanee**, **Richieste simultanee al modello**, **Budget di token di un'esecuzione** e le quote di copie e file, vedi [Impostazioni di un permesso](#settings-of-a-permission). |
| **Cronologia delle versioni** | Il numero massimo di [versioni di una parte](../books/version-history.md#how-many-versions-are-kept) che la cronologia dei libri dell'utente conserva. Ogni utente ha questo permesso con 50 (anche un utente senza la riga); un permesso non concesso significa nessuna cronologia per quell'utente. | **Versioni conservate per parte**, un tetto che le cartelle, i libri e l'utente non possono alzare. Un numero vuoto non pone alcun limite qui. Un permesso che aggiungi parte da 50. |
| **Accesso API** | Chiavi dell'[API HTTP](../account.md#api-keys): programmi che agiscono come l'utente nei suoi libri. Togliere il permesso blocca le chiavi dell'utente. Gli amministratori non hanno bisogno di alcun permesso, e solo loro possono dare a una chiave l'accesso all'aggiornamento o alle estensioni. | |
| **Notifiche** | Il [messaggio a un URL](../agents.md#when-you-are-not-there) che il server invia quando un agente ha bisogno dell'utente e nessuna schermata è aperta. Il server chiama un indirizzo digitato dall'utente, perciò è un permesso a sé: senza di esso i campi non compaiono nelle impostazioni dell'utente e non viene inviato nulla. | **Consenti indirizzi su questa macchina e nelle reti private**, vedi [Impostazioni di un permesso](#settings-of-a-permission). |

Gli amministratori hanno sempre tutti i permessi, non ne hanno bisogno, quindi non c'è nulla da assegnare loro (i pulsanti e le sezioni
di un amministratore non dipendono mai da un permesso). I nuovi utenti non hanno alcun permesso: assegna loro ciò che serve subito dopo
averli [aggiunti](users.md#adding-a-user).

<a id="giving-and-taking-permissions"></a>

## Assegnare e togliere i permessi

Il pulsante con la chiave in **Admin → Users**, nella riga dell'utente, apre i permessi di quell'utente:

![I permessi di un utente](../../images/permissions-dialog.png)

La finestra è una tabella dei permessi che l'utente ha, con tre colonne:

| Colonna | |
|---|---|
| **Nome** | Il permesso. Un permesso che ha delle impostazioni ha una freccia davanti al nome, vedi [Impostazioni di un permesso](#settings-of-a-permission). |
| **Concesso** | Indica se il permesso è in funzione. Un permesso non concesso equivale a nessun permesso, ma viene conservato con le sue impostazioni, così puoi disattivarlo per un periodo e poi riattivarlo. |
| Il pulsante con il cestino | Elimina definitivamente il permesso (e le sue impostazioni). |

Per assegnare un permesso, fai clic su **Aggiungi permesso** sopra la tabella e scegli uno dei permessi che l'utente non ha ancora;
viene aggiunto alla tabella, già concesso. Nulla viene memorizzato finché non fai clic su **Salva**:

![La scelta di un permesso da aggiungere](../../images/permissions-add.png)

- **Salva** è disattivato quando non c'è nulla da salvare.
- **Esci** chiude la finestra; se ci sono modifiche non salvate, prima chiede conferma, così una modifica non viene mai scartata per
  sbaglio.
- Un permesso che elimini resta nella tabella finché non salvi, e al salvataggio viene eliminato definitivamente. Prima di allora, puoi
  recuperarlo chiudendo la finestra con **Esci** senza salvare.

Dopo il salvataggio, la pagina dell'utente viene ricaricata se l'utente ha effettuato l'accesso, così i pulsanti e le sezioni che dipendono dai
permessi compaiono o spariscono subito. La tua pagina non viene ricaricata, nemmeno quando cambi i tuoi permessi.

<a id="settings-of-a-permission"></a>

## Impostazioni di un permesso

Alcuni permessi hanno impostazioni che appartengono all'utente, non all'intera installazione. La riga di un permesso di questo tipo
inizia con una freccia: fai clic su di essa per aprire le impostazioni (sono chiuse quando si apre la finestra, mentre un permesso che hai
appena aggiunto è aperto), fai clic di nuovo per chiuderle. Chiuderle serve solo a tenere corto un elenco lungo; non cambia
nulla e non conta come modifica non salvata.

![Le impostazioni del permesso Assistente di aiuto](../../images/permissions-settings.png)

**Assistente di aiuto**, **Agenti** e **Notifiche** ne hanno. Quelle dell'assistente di aiuto:

| Impostazione | |
|---|---|
| **Applica i limiti** | Per un modello condiviso, stabilisce se le domande dell'utente contano ai fini del suo limite e del suo utilizzo come qualsiasi altra richiesta, vedi [Chi paga](help-assistant.md#who-pays). Disattivata per impostazione predefinita. |
| **Consenti di navigare nell'interfaccia** | Permette all'assistente di aprire una sezione, selezionare una scheda o aprire la finestra di dialogo per aggiungere qualcosa quando l'utente gli chiede di mostrargli la strada, vedi [Mostrare la strada](help-assistant.md#showing-the-way). Disattivata per impostazione predefinita. |

Quelle degli agenti; un campo vuoto indica il valore predefinito:

| Impostazione | |
|---|---|
| **Numero massimo di agenti** | Quanti agenti può avere l'utente, compresi i cloni di un agente. Cinque se vuoto. Zero permette all'utente di conservare ed eseguire i suoi agenti, ma non di crearne o clonarne un altro. Un agente eliminato libera il suo posto. |
| **Esecuzioni simultanee** | Quante esecuzioni dell'utente possono lavorare contemporaneamente. Una se vuoto. |
| **Richieste simultanee al modello (per esecuzione)** | Quante richieste al modello un'esecuzione può avere in corso contemporaneamente, tra l'agente e i suoi [sotto-agenti](../agents.md#sub-agents). Una se vuoto: mentre un sotto-agente interroga il modello l'agente aspetta, e viceversa. Un numero più alto permette ai sotto-agenti di lavorare in parallelo con l'agente (anche il modello dell'agente può avere un proprio [limite di richieste](../inference-providers.md#general-settings), che si applica ugualmente). |
| **Budget di token di un'esecuzione** | Il numero massimo di token (inviati e generati) che un'esecuzione dell'utente può spendere. Vuoto o zero significa nessun limite. |
| **Copie di lavoro** | Quante copie di lavoro dei libri le esecuzioni dell'utente conservano contemporaneamente. Un'esecuzione non terminata conserva la sua copia, anche se è in pausa, e la restituisce quando viene terminata, interrotta o eliminata. Vuoto o zero significa nessun limite oltre al numero di agenti. |
| **File più grande (KB)** | Il file più grande che un agente dell'utente può scrivere nel suo spazio di lavoro. 1024 (1 MB) se vuoto. |
| **Dimensione dello spazio di lavoro (MB)** | Quanto possono occupare tutti i file nello spazio di lavoro di un agente dell'utente. 20 se vuoto. |
| **File in uno spazio di lavoro** | Quanti file può contenere lo spazio di lavoro di un agente dell'utente; le cartelle non contano. 500 se vuoto. |
| **Checkpoint di un'esecuzione (MB)** | Quanto possono occupare tutti i [checkpoint](../agents.md#checkpoints) di un'esecuzione (punti di ripristino della copia di lavoro e del suo spazio di lavoro); una parte è riservata a quelli automatici. 100 se vuoto. |

![Le impostazioni del permesso Agenti](../../images/permissions-settings-agents.png)

Quella delle notifiche:

| Impostazione | |
|---|---|
| **Consenti indirizzi su questa macchina e nelle reti private** | Un sotto-permesso: la casella si può spuntare solo mentre **Notifiche** è concesso (altrimenti è in grigio, e togliendo il permesso viene svuotata). Senza di esso vengono chiamati solo indirizzi su internet: non `localhost`, non una rete privata (`10.x.x.x`, `172.16-31.x.x`, `192.168.x.x`), non un indirizzo link-local o condiviso (`169.254.x.x`, che è dove gli host cloud tengono il loro servizio di metadati, `100.64-127.x.x`), non gli indirizzi locali univoci di IPv6. Spuntala per un utente il cui ntfy o Gotify gira sulla stessa macchina o sulla tua rete. Disattivata per impostazione predefinita. Un nome viene controllato in base agli indirizzi in cui si risolve, quindi viene rifiutato anche un nome che punta a un indirizzo privato, così come uno che non si riesce a trovare. |

Gli amministratori non hanno bisogno né del permesso né del sotto-permesso: ricevono i messaggi e possono usare indirizzi locali. Su un
server condiviso con persone di cui non ti fidi del tutto, lascia disattivato il sotto-permesso: altrimenti il server farebbe richieste a
qualunque cosa l'utente digiti, all'interno della tua rete.

<a id="when-permissions-were-introduced"></a>

## Quando sono stati introdotti i permessi

Prima dei permessi, **Gli utenti possono creare i propri modelli** e l'interruttore **Attivata** dell'assistente di aiuto (con
**Applica i limiti** e **Consenti di navigare nell'interfaccia**) erano impostazioni dell'intera installazione. Marginalia le ha trasformate
in permessi durante l'aggiornamento: ogni utente esistente in quel momento ha ricevuto **Crea modelli propri** se tutti potevano creare
modelli (che era l'impostazione predefinita), e **Assistente di aiuto** con le stesse due impostazioni se l'assistente era attivato. Per loro
non cambia nulla finché non sei tu a cambiarlo; gli utenti che aggiungi d'ora in poi partono senza alcun permesso.
