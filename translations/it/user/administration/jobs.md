---
label: Attività
order: 86
---

# Attività

Tutto ciò che l'applicazione chiede a un'**IA esterna** è un'*attività*: una generazione, un riassunto, un'annotazione, un'esecuzione di un agente, un capitolo
convertito in audio, un'immagine. Ogni attività viene registrata con l'utente per cui è stata eseguita, quando è iniziata e finita, come è terminata e ogni *chiamata*
fatta a un modello o a un backend vocale o di immagini, anch'essa con il proprio inizio e la propria fine. La scheda **Jobs** della pagina Admin mostra il registro;
la pagina `/jobs` mostra ciò che è in esecuzione in questo momento.

Vengono conservati solo i metadati: chi, quando, per quanto tempo, quale IA o server (il nome dell'IA, oppure l'host del server vocale o di immagini; mai
il percorso dell'indirizzo né la query), il modello, come è terminata e il breve messaggio di errore di un fallimento. **Nessun prompt, nessuna risposta, nessun testo** viene
mai memorizzato.

<a id="what-is-one-job"></a>

## Che cos'è una singola attività

- Una **richiesta che nulla raggruppa** (una generazione, un'annotazione, una riscrittura, un'impersonificazione, il riassunto di una parte, una domanda all'assistente di aiuto, una richiesta di un plugin come la traduzione di una parte o una voce del lorebook) è un'attività a sé con una sola chiamata. Il suo tipo è il tipo di lavoro (`generation`, `annotate`, `summary`...).
- Una **riscrittura dei riassunti** è un'unica attività (`summary`) con una chiamata per ogni riassunto scritto.
- Una **sessione di lavoro di un'esecuzione di un agente** è un'unica attività (`agent`) con una chiamata per ogni giro dell'agente; un'esecuzione messa in pausa e poi ripresa ha un'attività per ogni sessione, e le richieste di un sotto-agente sono attività a sé.
- Una **conversione in audio** è un'unica attività (`audiobook`) per ogni gruppo di parti, con le richieste del modello di etichettatura e ogni brano pronunciato come sue chiamate.
- Un'immagine creata dall'**Image Generator** è un'attività a sé (`image-generator`) con una chiamata di immagine.

<a id="what-runs-now-jobs"></a>

## Cosa è in esecuzione adesso: `/jobs`

![La pagina /jobs con una generazione in corso](../../images/jobs-live.png)

Apri `/jobs` all'indirizzo del tuo Marginalia (per esempio `http://localhost:8080/jobs`; lo fa il link **Open the live view** della scheda).
Richiede l'accesso come ogni altra pagina e non mostra nulla agli utenti che non sono amministratori. L'elenco si aggiorna ogni
due secondi e mostra, per ogni attività in esecuzione, l'utente, il tipo, da quanto tempo è in esecuzione, quante delle sue chiamate sono completate e cosa è
in corso in questo momento (l'IA o il server e da quanto la chiamata è in attesa), e il libro dell'esecuzione per cui l'attività lavora, con il suo **Stop**. È il modo rapido per dare un'occhiata quando il server sembra impegnato: un lungo elenco di chiamate in attesa
di un solo modello ti dice perché è tutto lento.

Sotto le attività, **Runs** elenca ciò che sta lavorando a un libro in questo momento e impedisce che le sue parti vengano eliminate o modificate nel frattempo
(vedi il [pannello delle esecuzioni](../books/story-editor.md#the-panel-of-the-runs), che mostra la stessa cosa a ciascun utente per i propri
libri): l'utente, il libro, cosa fa, a che punto è (ciò che dice il pannello: *Waiting for the model*, *The model is thinking/writing...*, *Working*, *Waits
for you*, e per una generazione la sua fase, come *INFERENCE* mentre scrive la sua parte; la finestra di un libro aperto lì non mostra nulla), da quando, e quanti oggetti tiene occupati (il libro, le parti). Anche la finestra di un libro aperto è un'esecuzione. **Stop**
ferma l'esecuzione come farebbe il suo utente. **End**, dopo una domanda, chiude un'esecuzione senza fermarne il lavoro: ciò che tiene occupato viene restituito
subito. Usalo solo per un'esecuzione che non finisce mai; il suo lavoro può ancora scrivere quando si risveglia. La maggior parte di queste esecuzioni finisce da sé: un'esecuzione
per cui nulla ha lavorato per un'ora, e che non è in attesa di te né del suo modello, viene chiusa dal server, e lo stesso vale per la finestra di una pagina
che è stata chiusa.

<a id="the-log-the-jobs-tab"></a>

## Il registro: la scheda Jobs

![La scheda Jobs della pagina Admin](../../images/admin-jobs.png)

| | |
|---|---|
| **User, Kind, Status** | Filtri. Il *tipo* è ciò che l'attività è (`generation`, `summary`, `annotate`, `agent`, `audiobook`, `image-generator`...); una richiesta fatta da codice che non ha dato un nome al proprio lavoro è `untagged`. |
| **Older than (days)** | Solo le attività iniziate quel numero di giorni fa o prima. |
| **Refresh** | Rilegge il registro. |
| **Delete these jobs** | Elimina definitivamente le attività mostrate dal filtro e le loro chiamate, dopo una domanda che dice quante sono. Senza alcun filtro impostato elimina l'intero registro. |
| **Open the live view** | Apre `/jobs` in una nuova scheda. |

Fai clic su una riga per vedere le chiamate dell'attività: il tipo (modello linguistico, audio, immagine), l'IA o il server, il modello, inizio, fine, durata,
stato e l'errore di una chiamata fallita. Un'attività mostrata come fallita ha fatto una chiamata che è fallita, oppure è stata chiusa come fallita dal codice che
l'ha eseguita; una chiamata annullata è una che hai fermato tu (o una che era ancora in corso quando la sua attività è terminata).

![Le chiamate di una conversione in audiolibro](../../images/admin-jobs-calls.png)

Un'attività fallita mostra quale chiamata è fallita e perché:

![Una conversione fallita con l'errore della sua chiamata vocale](../../images/admin-jobs-failed.png)

**Nulla viene eliminato da sé.** Il registro cresce a ogni richiesta, quindi svuotalo di tanto in tanto: imposta *Older than (days)*
(per esempio 30), guarda cosa viene elencato ed elimina. La [pulizia](cleanup.md) rimuove le attività di un utente insieme all'utente.

![Le attività più vecchie di 30 giorni e la domanda prima che vengano eliminate](../../images/admin-jobs-old.png)

![La domanda prima che le attività vengano eliminate](../../images/admin-jobs-delete.png)

Un'attività viene scritta nel registro quando termina; un'attività ancora in esecuzione si trova solo in `/jobs`. Se l'applicazione si arresta, le attività che erano
in esecuzione vanno perse (non sono mai state completate). Un'attività che nessuno ha chiuso e che non fa chiamate per mezz'ora viene chiusa come completata.
