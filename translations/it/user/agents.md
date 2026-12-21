---
label: Agenti (sperimentale)
order: 958
icon: cpu
---

# Agenti (sperimentale)

!!!warning Sperimentale
Gli agenti sono una novità della versione 1.4.0 e sono stati usati poco con modelli reali. Aspettati qualche asperità: chiamate agli strumenti sbagliate da un modello poco capace,
esecuzioni che costano più token del previsto, una schermata di revisione che richiede più lavoro del dovuto e comportamenti che cambiano
da una versione all'altra. Il tuo libro è protetto (l'agente lavora su una copia, il risultato viene revisionato e prima di applicarlo viene fatto un backup), ma **conserva un tuo backup del libro prima di accettare il risultato di un agente**, imposta un budget di token e osserva le
prime esecuzioni nella [console](#the-console). Le segnalazioni su ciò che è andato storto sono benvenute.
!!!

Un **agente** è un modello che lavora in autonomia su uno dei tuoi libri, per molto tempo, richiamando come propri strumenti i [comandi](commands/index.md)
che gli permetti di usare: può leggere la storia, confrontarla con il lorebook e farti un resoconto. La scheda **Agenti dei libri** è
il posto in cui li crei, stabilisci che cosa può fare ciascuno, avvii e fermi le loro esecuzioni, parli con loro nella [console](#the-console) e li cloni.
La scheda **Agenti dei lorebook** funziona allo stesso modo per gli agenti che lavorano su un lorebook invece che su un libro, vedi [Agenti dei lorebook](#lorebook-agents).

**Avvia** esegue l'agente: lavora in background, un giro alla volta, richiamando i comandi che hai consentito e i propri strumenti per i file, finché non termina, ti pone una domanda, raggiunge un limite oppure lo metti in pausa o lo fermi (vedi [Un'esecuzione](#a-run)). Lavora su una [copia](#the-working-copy) nascosta del
libro, perciò il tuo libro non viene mai toccato mentre lavora (il libro stesso è [bloccato](#the-book-is-locked)); quando ha finito
[revisioni il suo risultato](#reviewing-the-result) e accogli ciò che vuoi.

Le schede compaiono solo se un amministratore ti ha concesso il [permesso](administration/permissions.md) **Agenti** (gli amministratori
lo hanno sempre, ma i limiti sono gli stessi di tutti: quelli predefiniti, a meno che non compilino le impostazioni del proprio permesso; quindi un amministratore che ha bisogno di più agenti, esecuzioni o spazio nell'area di lavoro li imposta lì; un limite modificato raggiunge un'esecuzione in corso quando viene messa in pausa e ripresa). Su un telefono ogni agente è una scheda con gli stessi pulsanti, vedi [Su un telefono](#on-a-phone).

<a id="the-table"></a>

## La tabella

| Colonna | |
|---|---|
| **ID dell'agente** | L'identificativo dell'agente. |
| **Nome** | Il nome che gli hai dato. |
| **Libro** | Il libro su cui lavora l'agente. |
| **Stato** | Che cosa sta facendo la sua esecuzione: *In esecuzione*, *In attesa di te*, *In attesa di approvazione*, *In pausa tra poco*, *In pausa*, *Arresto*, *Arrestata, risultato conservato*, *Terminata, in attesa della revisione*, *Applicata*. Un agente senza esecuzione indica *Non in esecuzione*, oppure *Disattivato* quando è spento. |
| **Ultima esecuzione** | Quando è iniziata l'esecuzione più recente dell'agente, *mai* per un agente senza esecuzioni. |

![La scheda Agenti](../images/agents-tab.png)

Sopra la tabella, due campi restringono l'elenco: **Nome** e **Libro** mostrano solo gli agenti il cui nome, o il cui nome del libro, contiene tutte le parole che digiti, in qualsiasi ordine e senza distinzione tra maiuscole e minuscole. Le intestazioni **Nome**, **Libro**, **Stato** e **Ultima esecuzione** ordinano la tabella (premi di nuovo per invertire; gli agenti che non sono mai stati eseguiti vengono per primi quando l'ultima esecuzione è in ordine crescente). Su un telefono, un selettore **Ordina per** sopra le schede le ordina per nome, stato o esecuzione più recente per prima.

I pulsanti alla fine di una riga dipendono dall'esecuzione:

| Pulsante | |
|---|---|
| **Avvia** | Apre un menu. **Avvia subito**: l'agente lavora da solo al proprio compito (le sue istruzioni) e ne vieni a conoscenza quando ti fa una domanda o termina. **Avvia nella console**: apre la [console](#the-console) e dice all'agente di non mettersi ancora al lavoro ma di chiederti subito che cosa vuoi che faccia; l'esecuzione diventa allora una [conversazione](#a-run) che prosegue finché non premi **Termina**. |
| **Riprendi** | Prosegue con un'esecuzione in pausa o arrestata (compare al posto di **Avvia**). Chiede una nota facoltativa per l'agente, vedi [Riprendere un'esecuzione](#resuming-a-run). |
| **Pausa** | Mette in pausa un'esecuzione che sta lavorando o che è in attesa di te. |
| **Metti in pausa ora** | Compare mentre l'agente lavora: lo mette in pausa senza aspettare la fine del giro, vedi [Pausa e Arresto](#a-run). |
| **Console** | Apre la [console](#the-console) dell'agente. |
| **Ferma** | Chiede se **conservare il risultato** (l'esecuzione potrà essere ripresa in seguito) oppure **scartarlo**. |
| **Modifica** | Apre l'agente. |
| **Clone** | Copia l'agente, vedi [Clonare](#cloning). |
| **Elimina** | Sposta l'agente, con le sue esecuzioni, nel [cestino](trash.md). |

L'avvio viene rifiutato, con la motivazione, quando l'agente è disattivato, non ha un modello o hai già tutte le esecuzioni che puoi far lavorare contemporaneamente.

![Il menu del pulsante Avvia](../images/agent-start-menu.png)

Un agente ha al massimo un'esecuzione non conclusa e un libro ha al massimo un agente.
<a id="a-run"></a>

## Una esecuzione

Un'esecuzione è il lavoro dell'agente. Procede per round: al modello viene fatta una richiesta, il modello risponde con testo e/o con chiamate ai suoi strumenti, i risultati tornano indietro, e così via.
Ogni round viene salvato, quindi un'esecuzione può essere messa in pausa e ripresa più tardi, anche dopo il riavvio del server. L'agente dispone dei comandi che hai consentito e
di questi, che sono suoi:

| Strumento | |
|---|---|
| File | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` nel proprio spazio di lavoro (appunti che conserva da un'esecuzione all'altra). Accanto allo spazio di lavoro vede il file di sola lettura `/AGENTS.md`, cioè le tue istruzioni così come l'esecuzione le ha ricevute all'avvio, che può rileggere quando vuole e non può mai modificare. `list_files` e `grep_files` accettano un modello di nome (`glob`, per esempio `*.md` o `chapters/*.md`), `copy_file` copia una cartella con tutto il suo contenuto (un modo rapido per conservare una versione degli appunti), `merge_files` unisce più file in uno solo senza che il testo passi attraverso il modello (l'ultimo nome di un percorso può essere un modello come `/chapters/*.md`), `unzip_file` estrae in una nuova cartella un [file zip](#unpacking-a-zip-file) dello spazio di lavoro. `replace_in_file` e `regex_replace_in_file` accettano come percorso anche una **cartella**: modificano ogni occorrenza in tutti i file di testo al suo interno (solo i file il cui nome corrisponde a `glob`, se indicato) e riportano `path: n replacements` per ogni file. Si tratta di una **prova a vuoto** (non viene scritto nulla, il rapporto dice che cosa cambierebbe) a meno che l'agente non passi `dry_run` false; l'operazione è tutto o niente (se un file non può essere scritto, nessuno viene modificato) e viene rifiutata, senza modificare nulla, quando verrebbero modificati più di `max_files` file (100, a meno che l'agente non indichi un numero maggiore). Anche per un singolo file può trattarsi di una prova a vuoto. `list_command_results` e `save_command_result` conservano il lungo risultato di un comando senza che l'agente debba riscriverlo: gli ultimi dieci risultati vengono conservati per intero (l'agente ne vede uno lungo tagliato), e uno viene salvato in un file tramite il suo numero, il più recente se non ne viene indicato nessuno; l'agente poi passa il file come `@file:/path`. |
| `@file:/path` | Non è uno strumento ma un modo per chiamarne uno: un argomento di testo di un comando che sia esattamente `@file:/notes/chapter.md` viene sostituito dal contenuto di quel file dello spazio di lavoro dell'agente, così l'agente può scrivere una volta un testo lungo in un file, controllarlo e passarlo a un comando (il risultato mostra il breve riferimento nella chiamata, il comando riceve il testo). `write_file` e `append_file` lo accettano come contenuto, il che permette di copiare un file o di aggiungerlo a un altro: un file lungo può essere scritto a parti, ciascuna entro la risposta più lunga del modello, e poi messo insieme in questo modo. |
| `@result` | Come `@file:`, ma per il risultato di un comando: un argomento di testo che sia esattamente `@result` viene sostituito dall'intero risultato dell'ultimo comando chiamato dall'agente, `@result:3` dal risultato con quel numero (`list_command_results` mostra i numeri). Un testo generato passa da un comando al successivo, o in `write_file` e `append_file`, senza che l'agente lo riscriva. |
| `search_manual`, `read_manual_page` | Consultano il manuale utente di Marginalia (le stesse pagine che legge l'assistente di aiuto): come funziona un modello di prompt o una macro, che cosa fa un'impostazione di un lorebook. Sola lettura; ogni agente li ha. |
| `view_image` | Guarda un file immagine del suo spazio di lavoro (PNG, JPEG, GIF o WebP): l'immagine viene mostrata al modello nel messaggio successivo. Ce l'ha solo un agente il cui modello è indicato come capace di vedere le immagini (**Il modello vede le immagini** nell'agente). Un'immagine grande viene ridotta prima dell'invio, di una GIF si vede il primo fotogramma, e davanti al modello restano solo le quattro immagini più recenti (una più vecchia diventa una nota, e l'agente può guardare di nuovo). Le immagini vengono da te (**Carica file**, oppure [allegate a un messaggio](#the-console)); l'agente non può crearne. |
| Immagini per i comandi | Un comando che invia immagini a un modello proprio, come [`generate-lore-entry`](extensions/lore-generator.md#commands), accetta un parametro `images`: un elenco di percorsi di file immagine dello spazio di lavoro (al massimo 8). È il modello del comando, non quello dell'agente, a doverle vedere, quindi l'agente può passare immagini anche quando il suo modello non vede le immagini. |
| `update_plan` | La sua lista di cose da fare. |
| `report` | Una segnalazione per te (che cosa ha trovato, dove e quanto è grave: *Nota*, *Avviso* o *Problema*). L'agente prosegue dopo averla fatta; le segnalazioni le leggi nella [console](#the-console) e nella [revisione](#reviewing-the-result), a parte il suo rapporto finale. Una segnalazione per chiamata, al massimo 200 per esecuzione. |
| `get_run_status` | Quanti round e token ha usato, quanto contesto, e la risposta più lunga che può scrivere; il suo piano; e i suoi sotto-agenti: una riga per ciascuno con stato, round, token, ultima cosa fatta e compito. All'agente vengono comunicati anche questi limiti del suo modello nel prompt, così scrive un testo lungo a parti. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | I suoi [punti di controllo](#checkpoints): salva un punto di ripristino della copia di lavoro e del suo spazio di lavoro (con un'etichetta), li elenca, mostra che cosa è cambiato da uno di essi (le impostazioni, le parti, i lorebook e le voci del libro che sono stati aggiunti, modificati o eliminati, e i file dello spazio di lavoro; con un percorso solo quel file o quella cartella, e per un file di testo le frasi che differiscono), torna a uno di essi (quando il round termina) ed elimina quello che non serve più. |
| `get_sync_report` | Solo dopo una ripresa che ha recepito modifiche tue: elenca di nuovo che cosa hai cambiato nel libro mentre l'esecuzione era in pausa e che cosa di questo è entrato nella copia dell'agente, vedi [Riprendere un'esecuzione](#resuming-a-run). |
| `request_compaction` | Compatta il proprio contesto: quando il round termina scrive il riassunto del lavoro precedente, come con `/compact`. Gli viene detto di salvare prima i suoi appunti in un file. Vedi [Il contesto si riempie](#running-a-command-yourself). |
| `ask_user` | Una domanda per te. L'esecuzione attende (*In attesa di te*). |
| `finish` | Il suo rapporto: l'esecuzione è *Fatto*. Il rapporto viene mostrato come motivo dello stato. |

Come un'esecuzione conclude una fase di lavoro:

- **In attesa di te:** l'agente ha risposto senza chiamare uno strumento, oppure ti ha fatto una domanda. Rispondi nella [console](#the-console).
- **Fatto:** l'agente ha chiamato `finish` (in un'esecuzione avviata *subito*). Un'esecuzione avviata *nella console* è una conversazione: il rapporto dell'agente ti arriva come una domanda, l'esecuzione attende il tuo messaggio successivo, e solo **Termina** nella console (o **Interrompi**) la conclude. Il risultato di un'esecuzione *Fatto* attende la tua [revisione](#reviewing-the-result).
- **In pausa**, con il motivo: è stato raggiunto il limite di round, il budget di token o il limite di contesto, non è stato possibile interrogare il modello (un errore
  del provider, il tuo limite sull'IA), oppure il server è stato riavviato. **Riprendi** prosegue dall'ultimo round completo, vedi [Quando il server si ferma](#when-the-server-stops).
- **Failed:** si è rotto il runner stesso; il motivo dice che cosa è successo.

**Pausa** ha effetto tra due round: la richiesta al modello e le chiamate in corso terminano prima. Può richiedere
molto tempo (un modello lento, una generazione lunga), perciò esiste **Metti in pausa ora**: annulla la richiesta al modello, di cui la risposta viene scartata, e la chiamata
in corso, risponde come non eseguite alle chiamate del round che non sono state fatte, e l'esecuzione è *In pausa* in un attimo. Quello che la richiesta scartata sarebbe
costata va perso; riprendi come al solito. **Interrompi** fa lo stesso: non aspetta la richiesta né la chiamata in corso, vengono annullate e l'esecuzione termina subito
(conservata o scartata, come hai scelto).

![La domanda quando un'esecuzione viene interrotta](../images/agent-stop.png)

Un comando in corso riceve l'ordine di fermarsi, e un comando scritto per poter essere fermato (quelli che scrivono con un modello, cercano e sostituiscono) termina subito e lascia quello che aveva
fatto fino a quel momento. Uno che non può essere fermato può comunque finire; in ogni caso all'agente viene detto che non si sa se la chiamata sia stata eseguita, ed egli controlla lo stato con un comando di
lettura quando riprende. I comandi dei sotto-agenti vengono annullati allo stesso modo quando l'esecuzione viene messa in pausa, interrotta o riceve un messaggio subito.

Mentre l'agente attende un posto libero presso il suo modello (vedi [Un modello, più agenti](#one-model-several-agents)) è *In esecuzione*; **Pausa** o **Interrompi** pongono fine subito a quell'attesa.
<a id="the-console"></a>

## La console

**Console** apre una finestra per l'ultima esecuzione dell'agente, con otto schede: **Esegui**, **Esecuzioni**, **Spazio di lavoro**, **Checkpoint**, **Contesto**, **Copia del libro**, **Sotto-agenti** e **Diagnostica**.

![Un'esecuzione avviata nella console: l'agente chiede che cosa fare](../images/agent-console-start.png)

**Esegui** mostra la *trascrizione*: ciò che hai detto all'agente, ciò che ha risposto (entrambi in [Markdown](https://commonmark.org/help/), così elenchi, titoli ed enfasi appaiono come tali) e ogni comando o strumento per i file che ha chiamato, ridotto a una riga con gli
argomenti (fai clic per vederli insieme al risultato, mostrato come testo semplice). Quando il modello invia il suo **ragionamento** (ciò che ha pensato prima di rispondere), un blocco ripiegato *Ragionamento* lo mostra prima della risposta, e lo si ritrova anche nel file scaricato. Se lo ottieni o meno dipende dal modello e dal server: deve segnalarlo, e la tua AI deve avere il ragionamento attivato. Mentre una richiesta è in corso, la console mostra ciò che il modello ha scritto finora (il ragionamento, aperto così puoi seguirlo, e il testo) in un blocco contrassegnato *Elaborazione in corso...* in fondo alla trascrizione, sopra i messaggi in attesa; viene sostituito dai blocchi veri quando il giro è finito. Finché è visibile, la console legge l'esecuzione due volte al secondo, altrimenti ogni due secondi. Solo l'agente stesso viene mostrato in questo modo, non i suoi sotto-agenti, e ciò che il modello scrive dentro una chiamata (un file lungo, per esempio) compare solo quando il giro è finito. Ogni messaggio ha l'ora in cui è stato scritto a destra della prima riga (l'ora del giorno, con la data se era un altro giorno; passa il mouse per vedere l'ora completa), così puoi capire per quanto tempo l'agente ha lavorato e quando si è fermato. Lo stato dell'esecuzione, il **contesto** (quanti token ha usato l'ultima richiesta rispetto al limite del modello, così vedi quanto manca a una pausa), i giri e i token usati (e il budget di token, quando c'è)
restano sopra, e la casella per il tuo messaggio sotto, mentre la trascrizione scorre. Ciò che l'agente attende si trova nella trascrizione, nel punto in cui è stato scritto, come un fumetto a sé che resta lì quando l'esecuzione prosegue:

![La console mentre l'agente lavora: un messaggio dell'autore attende in coda](../images/agent-console-run.png)

- una **Domanda dell'agente**, quando l'esecuzione è *In attesa di te*; scrivi la risposta nella casella e premi **Invia** (oppure **Ctrl+Enter**), e l'agente prosegue;
- un **Rapporto dell'agente**, quando ha chiamato `finish`.

![La domanda di un agente, con le risposte che suggerisce](../images/agent-console-question.png)

![Il rapporto dell'agente alla fine di una conversazione](../images/agent-console-report.png)

![La domanda di un agente, con le risposte che suggerisce](../images/agent-console-question.png)

![Il rapporto dell'agente alla fine di una conversazione](../images/agent-console-report.png)

La riga sopra la trascrizione mostra lo stato dell'esecuzione e i suoi numeri: i giri, la dimensione del contesto rispetto al suo tetto, il **Limite di risposta** (il massimo di token che il modello dell'agente può scrivere in una risposta; una chiamata che ne richiede di più viene interrotta, perciò l'agente scrive i testi lunghi in più parti) e i token totali. Quando l'agente ha fatto un piano (`update_plan`), compare lì un pulsante **Piano** con i passi completati sul totale (**Piano 2/5**); apre i passi in un popover, ciascuno con un contrassegno per *Fatto*, *In corso* o *Da fare*. Quando ha riportato dei risultati (`report`), un pulsante **Risultati** con il loro numero (**Risultati 3**) li apre allo stesso modo, ciascuno con la sua gravità. I risultati vengono conservati con l'esecuzione, quindi ci sono ancora dopo una pausa, un riavvio e quando guardi un'esecuzione precedente nella cronologia; il file Markdown di un'esecuzione (**Scarica**) li contiene in una sezione **Risultati**.

![Il piano dell'agente](../images/agent-console-plan.png)

![I risultati dell'agente](../images/agent-console-findings.png)

In una conversazione puoi scrivere anche mentre l'agente **lavora**. Il messaggio viene **messo in coda**: appare come un fumetto tratteggiato in fondo alla trascrizione e l'agente
lo legge appena il giro in corso è finito: la richiesta al modello già partita e le chiamate che ha fatto si concludono prima, e la richiesta successiva contiene già
il tuo messaggio (più messaggi in coda vanno insieme come uno solo). Quando non deve aspettare nemmeno questo, premi il
piccolo pulsante **Invia ora** (il fulmine) sul fumetto: l'agente abbandona il giro in corso (la richiesta al modello viene annullata, un comando che attendeva la tua approvazione
viene rifiutato, le chiamate non eseguite vengono contrassegnate come saltate) e legge subito il tuo messaggio. Il pulsante del **cestino** accanto riprende il messaggio finché l'agente
non lo ha ancora letto (lo stesso vale per un comando in coda). I comandi già eseguiti restano eseguiti. I messaggi e i comandi in coda sopravvivono a un riavvio del server (vengono letti quando riprendi), e
un'esecuzione che non è una conversazione (avviata *subito*) non accetta messaggi mentre lavora.
<a id="running-a-command-yourself"></a>

### Eseguire un comando in prima persona

Sotto la trascrizione c'è la riga di comando dell'applicazione (quella della scheda della storia: scrivi `/`, e sopra di essa compaiono l'elenco e la guida dei comandi) con ciò che puoi eseguire sull'agente: `/compact`, `/clear-workspace` e i
[comandi che l'agente può chiamare](#allowed-commands) che si limitano a leggere o ad aggiungere dati (un comando che modifica o rimuove dati non è offerto: chiederebbe di essere confermato
in una finestra del libro, che un'esecuzione non ha). Il comando lo esegui tu, non l'agente: all'agente viene detto, in un tuo messaggio, che l'hai eseguito tu e che cosa ha risposto
(e che ciò che ha letto prima potrebbe non essere più aggiornato se il comando ha modificato la copia di lavoro), così non crede mai di aver fatto una chiamata che non ha fatto. Funziona come un messaggio:
se l'esecuzione è in attesa (*In attesa di te*) o è *In pausa*, il comando viene eseguito subito e l'esecuzione resta com'è; se invece una [conversazione](#the-console) è in corso, il comando viene
messo in coda, in un fumetto tratteggiato con l'etichetta *Comando*, ed eseguito alla fine del turno dell'agente, dove l'agente si sarebbe fermato ad aspettare (l'agente non prosegue a causa sua).
Il piccolo pulsante **Esegui ora** sul fumetto scarta il giro in cui si trova l'agente, esegue il comando e lascia che l'agente prosegua da lì. Un comando che richiede molto tempo
tiene occupata la casella: aspetta che finisca prima di scrivere all'agente.

![Un comando dell'autore nella console: /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** libera il contesto. All'agente viene chiesto di leggere tutto ciò che è stato fatto finora e di scrivere un riassunto (che cosa hai chiesto, che cosa è stato fatto, che cosa ha trovato,
le sue note e il suo piano, che cosa stava per fare); quel riassunto sostituisce tutto ciò che lo precede in ciò che il modello legge. Nella trascrizione continui a vedere tutto,
e il riassunto compare come blocco ripiegato, **Riassunto del lavoro precedente**; anche l'esportazione lo conserva. Il testo dopo il comando, se c'è, indica che cosa il riassunto deve mettere in risalto.
La richiesta è dell'agente stesso e i suoi token vengono conteggiati nell'esecuzione. La domanda posta all'agente è il suo **Prompt di compattazione**: quello dell'agente, altrimenti il tuo
predefinito nelle [Impostazioni](account.md#templates), altrimenti quello dell'amministratore, altrimenti quello integrato. Se il contesto è già così pieno che la richiesta
non ci sta, i messaggi più vecchi vengono lasciati fuori (il riassunto dice quanti). Fallo prima che il contesto sia pieno: la riga dell'utilizzo mostra quanto manca. Subito dopo la compattazione, il contesto mostrato è una stima di ciò che conterrà la richiesta successiva (il riassunto, il prompt di sistema e le definizioni degli strumenti); la prima risposta del modello dopo la compattazione lo sostituisce con il numero reale.

**Contesto che si riempie.** Quando il contesto del modello supera il 75% del suo limite, l'agente riceve un avviso dopo ogni giro (un messaggio dell'esecuzione, che vedi nella
trascrizione): quanto è pieno, e che deve salvare ciò che non deve perdere in un file del suo spazio di lavoro, aggiornare il suo piano e chiamare `request_compaction`. Oltre il 90% l'avviso dice che l'esecuzione
si interrompe quando il contesto è pieno. Se l'agente non compatta prima che il contesto superi la quota **Compact at** della sua definizione (90% se non indichi altro), l'esecuzione lo fa da sé: è la stessa compattazione, il riassunto comincia con "compacted automatically" e l'agente non viene avvisato in aggiunta. Una compattazione che fallisce non cambia nulla, l'agente ne viene informato, e l'esecuzione riprova solo dopo alcuni giri. La compattazione richiesta dall'agente è la stessa della tua (il suo **Prompt di compattazione**, vedi [Creare e modificare un agente](#creating-and-editing-an-agent), i suoi token vengono conteggiati nell'esecuzione); se fallisce, non cambia nulla e l'agente ne viene informato.
Gli avvisi richiedono un limite di contesto: il più basso tra il limite dell'agente e i limiti del suo modello.

**Una chiamata che il server del modello non ha potuto leggere.** Quando un modello scrive un testo lungo dentro una chiamata, la sua risposta può interrompersi a metà del testo (si raggiunge il limite di *una risposta*, i **reply tokens** del protocollo o i **max completion tokens** dell'AI, oppure si applica un valore predefinito del server quando nessuno dei due è impostato, o semplicemente il modello si ferma; il contesto, per quanto pieno, è un limite diverso), e il server rifiuta la chiamata incompleta ("Failed to parse tool call arguments as JSON"). Chiedere di nuovo con la stessa conversazione ripeterebbe lo stesso errore, perciò l'esecuzione non si limita a fermarsi in pausa: all'agente viene detto nella trascrizione che la sua ultima risposta non ha potuto essere usata e che non è stato fatto nulla, e di scrivere i testi lunghi in un file del suo spazio di lavoro in più passaggi più piccoli; poi gli viene chiesto di nuovo, fino a tre volte di fila. Se continua a fallire l'esecuzione va in pausa, e ciò che gli è stato detto resta nella trascrizione, quindi un **Riprendi** pone una domanda diversa da quella che è fallita. Lo stesso vale per un sotto-agente.

Una chiamata che è stata interrotta ma è arrivata all'applicazione (il risultato della chiamata dice "not valid JSON ... cut off in the middle") resta nella trascrizione così come l'ha scritta il modello, così puoi leggerla, ma viene rimandata al modello con argomenti vuoti: un server che rilegge le chiamate precedenti rifiuterebbe altrimenti ogni richiesta successiva, e l'esecuzione non potrebbe proseguire senza un riavvolgimento.

**Chiamate fuori controllo.** Un modello può cadere in un ciclo e scrivere la stessa chiamata centinaia di volte in una sola risposta; i risultati riempirebbero il contesto prima della richiesta successiva. L'esecuzione fa al massimo 32 chiamate per risposta, e la ripetizione di una chiamata che si limita a leggere (lo stesso strumento con gli stessi argomenti, nella stessa risposta) viene eseguita una volta sola. Le chiamate lasciate fuori non compaiono nella trascrizione, e l'agente riceve un avviso che lo dice.

**Girare in tondo.** Un modello può anche ripetersi nel corso di molte risposte: la stessa ricerca (elencare file, elencare lorebook...) con lo stesso risultato, giro dopo giro, senza arrivare da nessuna parte. L'esecuzione lo tiene d'occhio. Quando l'agente fa giri che si limitano a guardare, non cambiano nulla e sono uguali a quelli precedenti (stesse chiamate, stessi risultati), al terzo gli viene detto che nulla è cambiato. Se continua, al quinto i suoi strumenti gli vengono tolti per una richiesta: deve rispondere in testo semplice che cosa stava facendo e che cosa lo blocca, e l'esecuzione va **in pausa** con quella risposta come ultimo messaggio, così vedi perché era bloccato invece di pagare per altri cento giri. **Riprendi** (o scrivergli) restituisce gli strumenti e ricomincia a contare da capo. Un giro in cui qualcosa è cambiato, o mentre i sotto-agenti lavorano, non viene contato. Un sotto-agente che si ripete viene fermato allo stesso modo, e ciò che ha detto è la sua risposta all'agente che lo ha avviato.

**`/clear-workspace [what to keep]`** elimina i file e tutte le cartelle dello [spazio di lavoro](#the-working-copy) dell'esecuzione (dopo la tua conferma, come con il pulsante dello spazio di lavoro). Indica dopo il comando che cosa
conservare, separando con spazi: file, cartelle (con tutto ciò che contengono) o schemi come `*.md` o `chapters/*.md`; un percorso con spazi va tra virgolette doppie
(`/clear-workspace /notes.md "/my drafts" *.png`). Le cartelle sopra un file conservato restano. Se qualcosa di ciò che hai indicato non c'è, non viene eliminato nulla. `/AGENTS.md` e i checkpoint non fanno
parte dello spazio di lavoro e non vengono mai toccati. All'agente viene detto che cosa è stato eliminato e che cosa è stato conservato. Nella trascrizione un comando che hai eseguito è un fumetto con il comando e ciò che ha risposto.

Quando il modello dell'agente vede le immagini (vedi [Creare e modificare un agente](#creating-and-editing-an-agent)), **Allega immagine** si trova accanto a **Invia**: scegli un file PNG, JPEG, GIF o WebP, oppure incolla un'immagine dagli appunti
nella casella del messaggio (**Ctrl+V**), e resta in attesa sopra la casella (la croce la toglie) finché non invii. Con un messaggio possono andare fino a otto immagini; il testo può essere vuoto.
Le immagini vengono salvate nella cartella **uploads** dello spazio di lavoro (un nome già preso riceve un numero: `map-2.png`), entro i limiti e le regole dello spazio di lavoro,
e al modello vengono mostrate insieme al tuo messaggio. Eliminale nella scheda **Spazio di lavoro** quando non ti servono più.

I pulsanti in basso sono **Pausa**, **Riprendi** e **Ferma**, che fanno ciò che fanno nella tabella, e **Termina**, che conclude un'esecuzione in attesa di te (il suo lavoro è finito, *Done*).

La finestra controlla l'esecuzione ogni due secondi finché è aperta; **Aggiorna** lo fa subito. La scheda **Run** mostra l'ultima esecuzione non scartata, quindi un'esecuzione terminata o fallita può essere letta lì finché l'agente non ne avvia una nuova; le esecuzioni più vecchie sono in **Esecuzioni**.

**Esecuzioni** è la cronologia dell'agente: ogni esecuzione che ha avuto, la più recente per prima, con data, stato, giri, token e risultato. Usa l'occhio per **aprire** un'esecuzione
nella scheda **Run** e rileggerne i passaggi e il resoconto (l'esecuzione che apri resta lì finché non ne apri un'altra), la freccia per
**scaricare** la sua trascrizione come file Markdown (che cosa è stato detto e quando, ogni comando con i suoi argomenti e il suo risultato, il resoconto, le conversazioni dei sotto-agenti), e il cestino per **eliminarla**.
Un'esecuzione eliminata va nel [cestino](trash.md). Un'esecuzione in corso non può essere eliminata: fermala prima. Anche le esecuzioni che hai fermato e **scartato** sono nell'elenco,
così puoi leggere che cosa hanno fatto o eliminarle; la scheda **Run** le mostra solo quando le apri.

![La scheda Esecuzioni](../images/agent-runs.png)

**Spazio di lavoro** mostra i file dell'agente: le sue note e i suoi resoconti, che conserva da un'esecuzione all'altra. Fai clic su una cartella per entrarvi (**Su** torna indietro), fai clic su un
file di testo per leggerlo, usa le frecce per scaricare un file o il cestino per eliminarlo, e **Svuota** elimina tutto (note vecchie portano fuori strada un'esecuzione nuova).
**Nuova cartella** crea una cartella in quella aperta e **Carica file** vi mette un file dal tuo computer, così puoi consegnare all'agente
un brief, una guida di stile o una bozza. Valgono le stesse regole dei file dell'agente: i nomi non possono contenere `\ < > : " | ? *`, né terminare con un punto
o uno spazio, né essere troppo lunghi o troppo profondi; si applicano i limiti di dimensione dei file e di numero di file, e un file caricato deve essere testo (UTF-8),
perché l'agente può leggere solo testo, un'immagine (PNG, JPEG, GIF o WebP, riconosciuta da ciò che il file contiene, non dal suo nome;
fino a 5 MB, e conta nel totale e nel numero di file come ogni file) o un file zip (fino a 10 MB, conservato così com'è; l'agente lo decomprime, vedi [sotto](#unpacking-a-zip-file)). Un file non viene mai sostituito da un caricamento: elimina prima quello vecchio.
I file non possono essere modificati mentre l'agente lavora: mettilo prima in pausa. Lo spazio di lavoro ha un limite di dimensione, di dimensione dei file e di numero di file, che il tuo amministratore può impostare nel tuo [permesso](administration/permissions.md#settings-of-a-permission); la riga
sotto la tabella dice quanto ne è usato. Il nome `AGENTS.md` in cima è occupato dalle tue istruzioni, che l'agente vede lì (il file non può essere scritto né eliminato).

![La scheda Spazio di lavoro](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Decomprimere un file zip

Carica un file zip nella scheda **Spazio di lavoro** (**Carica file**) quando l'agente deve lavorare su molti file insieme, per esempio i capitoli di una bozza, e chiedigli di decomprimerlo: l'agente dispone dello strumento `unzip_file`, che decomprime `/uploads/draft.zip` nella nuova cartella
`/uploads/draft` (o in una cartella indicata; la cartella non deve esistere ancora). La decompressione è tutto o niente e un archivio non è mai considerato affidabile:

- Vengono mantenuti solo i file di testo (UTF-8), le immagini (PNG, JPEG, GIF, WebP) e i file zip. Le altre voci vengono escluse e indicate per nome nella risposta all'agente. Un file zip contenuto nell'archivio viene salvato, ma mai decompresso da solo.
- I file devono rientrare in ciò che lo spazio di lavoro può contenere (dimensione, dimensione dei file, numero di file), altrimenti non viene decompresso nulla.
- Un archivio con una voce che porta sopra la cartella (`../x`) o che inizia con `/` viene rifiutato per intero, così come uno con lo stesso nome due volte (anche se differisce solo per maiuscole e minuscole), un nome che è sia un file sia una cartella, più di 5 000 voci, oppure un archivio cifrato o danneggiato.
- Una zip bomb viene rifiutata: un archivio che una volta decompresso supera ciò che lo spazio di lavoro può contenere, o più di 100 volte la sua dimensione.

<a id="sub-agents"></a>

## Sotto-agenti

Un agente può affidare un lavoro a un **sotto-agente**: un aiutante con una conversazione tutta sua che svolge un compito e risponde con un testo. Ha i comandi e i file dell'agente (o del modello su cui gira, vedi [sotto](#models-for-sub-agents)) e lavora nella stessa copia di lavoro e nello stesso spazio di lavoro (ciò che modifica nel libro resta), ma non conosce la conversazione dell'agente, quindi l'agente deve dire tutto nel compito. Il punto è che ciò che il sotto-agente legge e prova resta fuori dal contesto dell'agente: controllare un capitolo, verificare i nomi, scrivere la bozza di una parte.

Imposta **Numero massimo di sotto-agenti** nell'[agente](#creating-and-editing-an-agent) sul numero di quelli che possono lavorare contemporaneamente. Zero (il valore predefinito) significa nessuno: all'agente non viene nemmeno detto che esistono.

- Con **uno**, l'agente avvia un sotto-agente e aspetta (è *parcheggiato*) finché il sotto-agente non ha finito; la chiamata restituisce la sua risposta.
- Con **più di uno**, avviare un sotto-agente restituisce subito il controllo e l'agente può proseguire, avviarne altri, controllarli (`agent_status`), attendere una risposta (`await_agent`) o fermarne uno (`cancel_agent`). La chiamata che raggiunge il limite aspetta che uno di loro sia terminato e restituisce ciò che si è concluso.

Regole valide in entrambi i casi:

- Un sotto-agente **legge tutto lo spazio di lavoro ma scrive solo in una cartella tutta sua**, `/tmp/sub1`, `/tmp/sub2`... (viene creata quando il sotto-agente parte, e ciò che un'esecuzione precedente ha lasciato in una cartella con lo stesso nome viene eliminato). La sua risposta vi è salvata come `result.md`, quindi quando una risposta lunga viene mostrata tagliata, l'agente la legge per intero da quel file. I file si trovano nella scheda **Spazio di lavoro**; occupano una parte della quota dello spazio di lavoro e restano finché non lo svuoti.
- Un sotto-agente usa il modello principale dell'agente, a meno che l'agente non ne richieda un altro, vedi [Modelli per i sotto-agenti](#models-for-sub-agents).
- Un comando di un sotto-agente che modifica dati segue l'impostazione **Comandi distruttivi** dell'agente: con *Chiedi prima* la stessa [finestra](#asking-you) lo chiede a te, e quel sotto-agente attende la tua risposta (mettere in pausa l'esecuzione la rifiuta).
- Un sotto-agente **non può avviare sotto-agenti**, concludere l'esecuzione, farti domande o creare checkpoint; termina rispondendo con un testo.
- Tutto conta nell'**unico budget dell'esecuzione**: turni, token, limiti del modello. Un sotto-agente che raggiunge un limite fallisce e lo dice; l'agente raggiunge poi lo stesso limite.
- Quante richieste sono in viaggio verso il modello contemporaneamente dipende dalle **Requests to the model at once** che il tuo amministratore ti ha assegnato (una se non è impostato): con una, l'agente e il suo sotto-agente si alternano.
- Le chiamate che modificano il libro o lo spazio di lavoro vengono eseguite una alla volta, chiunque le faccia, quindi due sotto-agenti non scrivono mai nello stesso istante. Tuttavia, non dire a due di loro di modificare la stessa parte.
- **Mettere in pausa l'esecuzione mette in pausa anche i sotto-agenti.** Si fermano al loro prossimo punto stabile (tra due richieste o due chiamate, subito se metti in pausa subito) e ciò che hanno detto e fatto viene conservato con l'esecuzione, quindi **Riprendi** prosegue da dove tutto era rimasto: i sotto-agenti continuano la loro conversazione, e una chiamata dell'agente che ne aspettava uno (`await_agent`, oppure `spawn_agent` con un limite di uno) torna ad attendere, come se nulla fosse successo. Un sotto-agente che aveva già finito prima della pausa è ancora lì, e l'agente può interrogarlo. Interrompere un'esecuzione e conservarla fa lo stesso; scartarla, ripristinare un checkpoint (il libro in cui lavoravano i sotto-agenti viene sostituito) e la conclusione dell'agente o una sua domanda a te li terminano definitivamente. Un agente che termina il suo turno mentre dei sotto-agenti lavorano ancora riceve un avviso una sola volta; se lo rifà, i sotto-agenti vengono fermati.
- Le loro conversazioni non compaiono nella scheda **Esecuzioni**. La scheda **Sotto-agenti** della console le mostra: sceglierne una in alto per leggere che cosa le ha detto l'agente, che cosa ha risposto, i comandi che ha chiamato con i loro risultati e come si è conclusa (la risposta data, oppure perché è fallita o è stata annullata), negli stessi blocchi della trascrizione. Segue l'esecuzione mentre lavora e mostra anche i sotto-agenti di un'esecuzione precedente (scegli prima quell'esecuzione nella scheda **Esecuzioni**). Una chiamata `spawn_agent` nella scheda **In esecuzione** ha un pulsante **Sotto-agente** che apre la sua conversazione. Una conversazione che l'agente ha ripercorso (un riavvolgimento) è in grigio e contrassegnata come *dimenticato dall'agente*. Il **download** dell'esecuzione (nella scheda **Esecuzioni**) ha una sezione per ogni sotto-agente, con il suo compito, il suo stato e ogni messaggio e chiamata.

![La scheda Sotto-agenti](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modelli per i sotto-agenti

L'agente ha un **modello principale**, scelto in cima alla finestra di dialogo. Sotto **Modelli per i sotto-agenti** puoi aggiungerne altri, per esempio un modello economico che si limita a leggere o uno fluido che scrive le bozze. Ciascuno ha un **ruolo** (il suo nome), una **descrizione** (quando usarlo: l'agente la legge per scegliere), la sua AI e il suo protocollo, un **limite di contesto** facoltativo e ciò che può usare:

![Un modello per i sotto-agenti](../images/agent-models.png)

- **Can use commands and tools.** Se disattivata, un sotto-agente su questo modello risponde solo con testo: non riceve né comandi né strumenti.
- **Limit the commands.** Se disattivata, un sotto-agente su questo modello ha i comandi dell'agente. Se attivata, solo quelli che selezioni, e tra questi solo quelli che l'agente può usare (i comandi consentiti all'agente restano il limite massimo). Gli strumenti per i file non sono comandi, quindi ogni sotto-agente li ha. Il modello principale ha la stessa impostazione, per i sotto-agenti che girano su di esso (il pulsante **Modifica** della sua riga).

All'agente vengono comunicati i ruoli, le descrizioni e i comandi di ogni modello, e avvia un sotto-agente su uno di essi con `profile` di `spawn_agent`; ometterlo significa usare il proprio modello. La casella **I sotto-agenti possono usare il modello principale** (attiva per impostazione predefinita) disattiva quest'ultima scelta: l'agente deve allora indicare un altro modello e, se non ce n'è nessuno, non riceve affatto gli strumenti per i sotto-agenti. Un sotto-agente ha i limiti del proprio modello (quanto può leggere e quanto può essere lunga la sua risposta), e la scheda **Sotto-agenti** e la diagnostica indicano su quale modello ciascuno ha girato.

<a id="one-model-several-agents"></a>

## Un modello, più agenti

Un server locale ha spesso un solo slot (una sola GPU): se gli chiedi due risposte insieme, entrambe vanno a rilento o scadono. Le **Connessioni** del [modello](inference-providers.md#general-settings) (1 se non ne imposti di più) fanno sì che ogni richiesta si alterni, nell'ordine di arrivo: le richieste dei tuoi agenti, di quelli di altri utenti e la tua scrittura nella finestra della storia. Un'esecuzione in attesa resta *In esecuzione*, e **Pausa** o **Interrompi** pone fine all'attesa subito. Tra una risposta del modello e l'altra un agente non trattiene nessuna connessione, quindi la tua generazione può inserirsi nel mezzo.
<a id="when-you-are-not-there"></a>

## Quando non ci sei

Un agente che ha bisogno di te, che termina o che fallisce lo comunica alle schermate aperte dell'applicazione (il badge sulla scheda, un avviso). Quando nessuna tua schermata è aperta, può anche inviare un breve messaggio a un indirizzo che indichi nelle [Impostazioni](account.md), se un amministratore ti ha dato il [permesso *Notifiche*](administration/permissions.md) (gli amministratori ce l'hanno) ("Message to a URL when an agent needs you"): il tuo topic **ntfy** (l'app ntfy sul telefono lo mostra subito), l'URL di un messaggio **Gotify** o un webhook **Discord**; scegli il **Formato** richiesto dal servizio. **Invia un messaggio di prova** lo prova con quanto c'è nei campi. Il messaggio indica il nome dell'agente e dice che cosa vuole ("ti aspetta", "ha terminato", "chiede l'approvazione del comando ...", "non riuscito", "è stato messo in pausa: motivo") nella tua lingua. **Anche quando l'applicazione è aperta** lo invia comunque.

Il server chiama l'indirizzo, quindi un amministratore può disattivare la funzione per tutti (Admin, *Agenti*), e vengono chiamati solo indirizzi su internet, a meno che l'amministratore non abbia spuntato anche **Consenti indirizzi su questa macchina e nelle reti private** nel tuo permesso: per un ntfy o un Gotify sulla stessa macchina o sulla tua rete chiedilo. Il messaggio di prova dice quando l'indirizzo viene rifiutato. Tratta l'indirizzo come una password quando contiene un segreto: chiunque lo conosca può leggere ciò che viene inviato; il server non lo scrive mai nel proprio log, i reindirizzamenti non vengono seguiti e vengono chiamati solo `http` e `https`.

<a id="asking-you"></a>

## Quando serve il tuo intervento

Quando l'agente ha bisogno di te, ti viene detto ovunque tu sia nell'app:

- un **numero sulla scheda Agenti** conta gli agenti che ti aspettano, e il pulsante **Console** di quell'agente è evidenziato;
- compare un **avviso** con un pulsante **Apri** che apre la console di quell'agente.

L'agente ha bisogno di te quando *ti chiede qualcosa o attende il tuo prossimo messaggio*, ti chiede di **approvare un comando**, *ha terminato*, *non è riuscito*, oppure
è stato *messo in pausa da solo* (si è raggiunto un limite, non è stato possibile interrogare il modello, il server è stato riavviato). Una pausa che hai chiesto tu non conta.

Gli agenti lavorano mentre sei via, quindi questo non dipende dal fatto che l'app sia aperta: il numero c'è quando accedi di nuovo, e ogni finestra del browser
che hai aperto riceve l'avviso. Aprendo la console dell'agente l'avviso scompare (le altre finestre si aggiornano).

Quando l'agente è impostato su **Chiedi prima** e vuole un comando che modifica o rimuove dati, l'esecuzione si ferma in *In attesa di approvazione* e una finestra
compare sopra la console con il comando e i suoi argomenti. **Approva** lo lascia eseguire, **Rifiuta** dice all'agente che hai negato il consenso e questo prosegue.
Mettere in pausa o fermare l'esecuzione (o fermare il server) non conta come un rifiuto: l'agente non riceve nessuna comunicazione e, quando **Riprendi**, la finestra compare di nuovo per lo stesso comando. Il comando agisce comunque sulla [copia](#the-working-copy) del libro. Se la console è
chiusa, la finestra c'è non appena la apri.

![La finestra che chiede l'approvazione di un comando](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Quando il server si ferma

Fermare il server mette prima in pausa le esecuzioni in corso, come fa **Metti in pausa ora** (al server vengono concessi alcuni secondi): la richiesta e la chiamata in corso vengono abbandonate, l'esecuzione passa *In pausa* con il motivo "The server was stopped", e con **Riprendi** si prosegue. Se invece il server viene terminato bruscamente o va in crash, al riavvio successivo le esecuzioni che risultano in corso vengono messe in pausa ("Interrupted by a restart of the server"). Tutto ciò che l'esecuzione ha fatto viene conservato: i turni salvati, la copia, lo spazio di lavoro, e i messaggi e i comandi che avevi messo in coda. Va perso il turno che non era terminato. Alla ripresa, la chiamata in cui si trovava l'esecuzione viene gestita così:

- Una chiamata che **non era ancora iniziata** (attendeva la tua approvazione, o il suo turno dopo un'altra chiamata) viene rifatta, quindi un comando che richiede la tua approvazione te la chiede di nuovo. Viene rifatta anche una chiamata che si limita a leggere.
- Una chiamata che **aveva iniziato a modificare qualcosa** può essere stata eseguita solo in parte: all'agente viene detto che il suo esito è sconosciuto e lui lo verifica con uno strumento di lettura prima di ripeterla; le chiamate successive vengono contrassegnate come non eseguite.
- Un tuo comando che era in esecuzione quando il server si è fermato prosegue quando riprende l'esecuzione. `/compact` e `/clear-workspace` vengono eseguiti di nuovo; qualsiasi altro comando che era iniziato **non** viene rieseguito (potrebbe essere stato eseguito in parte): l'agente ne viene informato e verifica. I messaggi e i comandi arrivati dopo vengono consegnati come di consueto.
- Anche il piano dell'agente e i risultati dei suoi comandi (`list_command_results`, `@result`) vengono conservati, così l'agente li ha dopo il riavvio.
- Le chiamate di un sotto-agente che erano in sospeso vengono trattate come quelle dell'agente: quelle che non erano iniziate vengono eseguite, quella che era iniziata gli viene segnalata come "outcome unknown", e un sotto-agente che attendeva la tua approvazione la chiede di nuovo.
- Se il server viene **terminato bruscamente** (`kill -9`, un'interruzione di corrente) mentre un comando è in esecuzione, il comando muore con lui; ciò che aveva fatto è come descritto sopra.

<a id="the-working-copy"></a>

## La copia di lavoro

Ogni esecuzione lavora su una **copia del tuo libro** e dei suoi lorebook che l'app crea quando l'esecuzione parte: i messaggi, i riassunti, i tag e le impostazioni
così come sono in quel momento, e il lorebook con i suoi sotto-lorebook. La copia è nascosta: non compare negli elenchi dei libri e dei lorebook. Qualunque cosa
faccia l'agente, la fa sulla copia; il tuo libro resta com'era.

Quando l'agente ha attivato **Scrivi il libro con il modello dell'agente** (l'impostazione predefinita), la copia riceve anche il **modello dell'agente** (l'IA e il protocollo del suo profilo di modello principale) al posto dell'IA e del protocollo del tuo libro, ogni volta che l'esecuzione parte o
riprende. Quindi i comandi che scrivono con un modello (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, i riassunti) e i comandi con modello delle estensioni (il Lore Generator, l'Arc Outline) usano il modello dell'agente anche quando il tuo libro è impostato su un altro, o su nessuno;
un `profile` indicato nella chiamata ha comunque la precedenza. Con l'impostazione disattivata usano il modello del libro. Questa non è una modifica del tuo libro: la revisione non la elenca e l'applicazione del risultato lascia invariati l'IA e il protocollo del tuo libro.

La copia viene messa nella [cartella](books/folders.md) del tuo libro, quindi l'agente scrive con le impostazioni che le cartelle definiscono (lingua,
template, punto di vista, tempo verbale, stile e prompt), come fa il libro. La copia non è contenuto della cartella: lì non viene conteggiata
e il lavoro svolto al suo interno non cambia l'*Last modified* della cartella. La copia segue il libro se lo sposti mentre l'esecuzione è in pausa.
L'applicazione del risultato non sposta mai il tuo libro.

Un'esecuzione in pausa conserva la sua copia e ci lavora di nuovo quando la riprendi. Un'esecuzione *Fatto*, o che hai fermato e conservato, la mantiene finché non
[prendi in carico il suo risultato o lo scarti](#reviewing-the-result). Quando l'esecuzione è *Non riuscita*, scarti il suo risultato oppure le sue modifiche vengono applicate, la copia viene eliminata definitivamente, e l'esecuzione successiva
ne crea una nuova dal libro così com'è in quel momento.
<a id="resuming-a-run"></a>

## Riprendere un'esecuzione

Un'esecuzione in pausa o conservata non tiene il blocco sul tuo libro, quindi nel frattempo puoi modificare il libro. Quando **Riprendi** l'esecuzione, la sua copia di lavoro si aggiorna con ciò che hai fatto:

- Ciò che hai cambiato tu e l'agente no (una parte, una voce del lorebook, un'impostazione, un tag...) entra nella copia. Anche una parte che hai aggiunto entra, e l'agente può proseguire a partire da essa; ciò che hai eliminato viene eliminato dalla copia.
- Ciò che tu e l'agente avete cambiato in testi diversi **resta come lo ha l'agente**: niente di ciò che l'agente ha fatto va perso. È un [conflitto](#reviewing-the-result) che risolvi quando rivedi il risultato, con entrambi i testi davanti.
- Ciò che hai cambiato tu e l'agente ha eliminato resta eliminato, e ciò che hai eliminato tu e l'agente ha cambiato resta nella copia; la revisione mostra entrambi i casi.

Non serve alcun clic: la sincronizzazione fa parte della ripresa e richiede un momento (qualche secondo se hai cambiato centinaia di elementi). Lo stato della copia prima della sincronizzazione viene salvato come [checkpoint](#checkpoints) automatico. All'agente viene detto che cosa è successo, con i nomi con cui conosce gli elementi, in un messaggio quando prosegue ("While the run was paused the user changed the book..."), e può chiederlo di nuovo con `get_sync_report`.

**Un conflitto non scompare da solo.** A ogni ripresa la copia viene confrontata di nuovo con il libro, quindi un conflitto viene segnalato di nuovo, e l'agente ne viene informato di nuovo, a ogni ripresa, finché non lo risolvi: cambiando il tuo lato del libro (con il testo dell'agente, o riportandolo a com'era), oppure nella revisione.

**Una nota con la ripresa.** **Riprendi** apre una piccola finestra con un campo *Nota per l'agente (facoltativa)*. Ciò che scrivi lì è la prima cosa che l'agente legge quando prosegue, dopo il resoconto delle modifiche che hai fatto al libro. Serve per un cambio di direzione ("lascia stare il lorebook", "parti dal capitolo 3") e, a differenza di un messaggio in una conversazione, funziona per ogni esecuzione, anche per una che non aspetta i tuoi messaggi. Lascialo vuoto per riprendere come prima.

![Riprendere un'esecuzione con una nota](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Rivedere il risultato

Quando un'esecuzione è *Fatto* (o l'hai fermata con **Interrompi e conserva il risultato**), la riga dell'agente e la console hanno un pulsante **Rivedi le modifiche**. Apre una finestra con tutto ciò che l'agente ha cambiato, confrontato con il tuo libro **così com'è adesso**, una riga per ciascuna modifica. Quando l'agente ha segnalato dei rilievi, questi sono elencati sopra le modifiche (**Findings (3)**), così anche un controllo che non ha cambiato nulla ha comunque qualcosa da mostrare:

![Rivedere il risultato di un'esecuzione](../images/agent-review.png)

- **Libro:** il nome, la descrizione, la lingua, il punto di vista, il tempo verbale, lo stile, i template, il numero di versioni conservate per parte, i tag e i dati che un'estensione conserva nel libro (uno schema degli archi narrativi, il tracker dei personaggi).
- **Parte:** una parte di cui l'agente ha cambiato il testo, le istruzioni, l'ambientazione della scena, il personaggio del punto di vista, i personaggi presenti o il riassunto, una parte che ha scritto, una parte che ha eliminato. Le variabili che una generazione conserva con una parte (e i dati delle estensioni) vengono riprese insieme a essa, nel campo **Dati**.
- **Lorebook** e **Voce:** un lorebook o una voce che l'agente ha creato, modificato (anche spostato, rinominato, o con altri tag, o altri sottolibri) o eliminato.
- **Annotazione:** una [nota](books/annotations.md#annotations-and-agents) su un passaggio di una parte che l'agente ha creato, modificato (la nota, il tipo, lo stato) o eliminato.

Spunta le righe che vuoi, poi **Applica le modifiche scelte**. I pulsanti sopra l'elenco spuntano **tutte** le righe, **nessuna**, **solo le parti nuove** (il nuovo ramo scritto dall'agente, nient'altro), **solo le annotazioni** oppure tutto ciò che è **senza conflitti**. Una riga che ne richiede un'altra (una parte nuova richiede la parte che la precede, se anche questa è nuova) la porta con sé quando la spunti e perde i suoi seguiti quando la togli. Fai clic su una riga per vederla a destra: il testo del tuo libro adesso e il testo che verrà scritto, **che puoi modificare** prima di applicare. Se non scrivi nulla, viene applicato il testo dell'agente.

Il tuo libro può essere cambiato da quando l'esecuzione è iniziata (puoi modificarlo appena l'esecuzione non sta lavorando). Ciò che hai cambiato solo tu non è nell'elenco e resta. Ciò che entrambi avete cambiato nello stesso modo non è una modifica. Ciò che entrambi avete cambiato in testi **diversi** è un **conflitto**: parte non spuntato, e quando lo spunti il testo che vedi a destra sostituisce il testo del libro. **Usa quello del libro** mette il testo del libro nella casella (la riga allora non cambia nulla per quel campo), **Usa quello dell'agente** rimette quello dell'agente; oppure scrivi tu il risultato. Una riga che non può essere ripresa (la parte che la precede, o il lorebook in cui si trova, è stata eliminata dal tuo libro) lo dice e non può essere spuntata.

![Un conflitto nella revisione](../images/agent-review-conflict.png)

Sotto i testi, **Differenze** mostra che cosa cambia **parola per parola**: ciò che è solo nel libro adesso barrato in rosso, ciò che è solo nel testo da applicare in verde (segue ciò che scrivi nella casella). Per un conflitto mostra anche che cosa ha cambiato l'agente e che cosa hai cambiato tu da quando l'esecuzione è iniziata, ciascuno rispetto al libro com'era allora, così puoi vedere chi ha fatto che cosa. Una riga che l'agente ha cambiato in più di un aspetto (una parte di cui sono cambiati il testo e l'ambientazione della scena, una voce con un nuovo contenuto e una nuova nota) ha una casella **Accetta questa modifica** accanto a ciascuno: togli la spunta a uno per applicare la riga senza di esso, e il libro mantiene il proprio valore di quel campo. La posizione di una parte nella storia va con la parte e non ha casella, e ciò che l'agente ha creato o eliminato viene preso o lasciato per intero. **Mostra nella copia** (su una riga che l'agente ha creato o modificato) apre la [copia del libro](#the-copy-of-the-book) a quella parte o voce, per leggerla al suo posto.

![Le differenze di un conflitto, parola per parola](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Dati che le estensioni conservano (JSON)

Le estensioni conservano i propri dati in un libro, nelle sue parti, nei lorebook e nelle voci (uno schema degli archi narrativi, il tracker dei personaggi, le variabili di una generazione). Sono dati JSON, e la revisione li mostra **formattati** con la riga
**Unisci i dati JSON** accanto al testo che verrà applicato. I dati non vengono presi per intero: ciò che ha cambiato solo l'agente viene preso dall'agente, ciò che ha cambiato solo il tuo libro resta, e ciò che entrambi hanno cambiato in **punti diversi** viene messo insieme punto per punto. C'è un conflitto solo dove entrambi hanno cambiato lo **stesso** punto con valori diversi (l'ordine delle chiavi non conta); finché non decidi, lì viene usata la versione dell'agente.

**Unisci i dati JSON** apre una finestra con i dati delle tre versioni sovrapposti come un albero: *All'inizio dell'esecuzione*, *Ora nel libro*, l'*Agente* e il *Risultato*, ciascuno in una colonna, con un segno per ciò che è cambiato e dove (l'agente, il libro, entrambi, un conflitto). Vengono mostrati solo i punti che sono cambiati (deseleziona **Solo ciò che è cambiato** per vederli tutti); un punto si apre solo quando lo apri tu, quindi un documento grande non è un problema.

![I dati di un'estensione sovrapposti](../images/agent-json-merge.png)

- Seleziona un punto e prendi i suoi dati da una delle versioni (**Usa quello dell'agente**, **Usa quello del libro**, **Usa quello dell'inizio dell'esecuzione**), **Escludi** (la chiave o l'elemento non è nel risultato), oppure **Put together from inside** (i punti al suo interno decidono, ciascuno per sé). Una chiave o un elemento che ha solo una versione viene copiato nel risultato prendendolo da quella versione. Prendere un intero oggetto o un'intera lista da una versione prevale su ciò che hai scelto al suo interno, ma non per sempre: rimettilo insieme dall'interno e le tue scelte tornano.
- Gli elementi di una **lista** non hanno nomi, quindi vengono abbinati in base a ciò che sono: prima gli stessi dati, poi lo stesso `uuid`, `id` o `name`, poi quelli che si assomigliano di più, e ciò che resta, nello stesso numero e dello stesso tipo, viene considerato come modificato. Quando l'ipotesi è sbagliata, **Dividi** un elemento in quelli di ciascuna versione, oppure **Abbina a…** un altro elemento con cui il primo non ha nessuna versione in comune.
- **Apri** (o un doppio clic) permette di lavorare su un solo punto: il percorso sopra l'albero ti riporta in alto.
- La scheda **Testo** mostra i dati del punto aperto come testo: quelli dell'agente puoi **modificarli**, gli altri solo leggerli (il libro, l'inizio dell'esecuzione, il risultato), e **Mostra la differenza rispetto a** evidenzia ciò che differisce parola per parola. Ciò che scrivi viene controllato come JSON quando torni all'albero, cambi ciò che viene mostrato, apri un altro punto o accetti il risultato; se non è JSON valido resti dove sei e ti viene detto cosa non va, e nulla viene modificato. Il testo valido sostituisce i dati dell'agente in quel punto e tutto ciò che contiene viene confrontato di nuovo.
- **Ricomincia** dimentica ciò che hai deciso e scritto; **Accetta il risultato** consegna il risultato alla revisione, dove diventa il testo da applicare (la riga resta come l'hai lasciata finché la revisione è aperta).

La revisione ha anche **Usa quello dell'agente** e **Usa quello del libro** per un campo di questo tipo, per prendere uno dei due così com'è, e **Ricomincia** per tornare ai dati messi insieme.

![I dati dello schema degli archi narrativi nella revisione, con Unisci i dati JSON](../images/agent-review-json.png)

Un lorebook usato anche da altri libri è contrassegnato come **Condiviso**: la modifica va al lorebook stesso, quindi la ricevono anche gli altri libri. Parte deselezionato.

L'applicazione avviene sul libro **sul posto**: le parti mantengono i loro indirizzi, gli altri libri mantengono i loro collegamenti a un lorebook, e ciò che l'agente ha eliminato finisce nel cestino. Prima viene fatto un **backup del libro com'era** (si trova tra i backup del libro, con i suoi lorebook), e le modifiche vengono fatte tutte insieme oppure per niente. **Mostra il ramo su cui l'agente ha terminato** porta anche il libro sul ramo su cui si trovava l'agente, quando questo è tra ciò che hai applicato. I riassunti delle parti modificate risultano non aggiornati, come dopo una modifica a mano; i riassunti dell'agente vengono presi così come sono.

Quando le modifiche sono applicate, l'esecuzione risulta *Applicata* e la sua copia e i suoi checkpoint vengono eliminati. **Scarta il risultato** getta via la copia e lascia il libro com'è. Finché non fai una delle due cose, l'agente ha un'esecuzione non conclusa e non può avviarne un'altra.

<a id="the-copy-of-the-book"></a>

### La copia del libro

La scheda **Copia del libro** mostra il libro su cui lavora l'agente, in sola lettura: la **storia**, un ramo alla volta (scegli il ramo qui sopra; ogni parte con il suo numero, lo swipe che è tra gli altri dopo la stessa parte, le sue parole, ambientazione della scena, punto di vista e, richiuse, le sue istruzioni e il suo riassunto), e i **lorebook** con le loro voci (sceglierne una per vedere contenuto, nota, tag e impostazioni). Non è una finestra del tuo libro: nulla al suo interno può essere modificato, della copia non viene fatto alcun backup e nessuna estensione vede un libro aperto. Viene letta quando apri la scheda e quando premi **Aggiorna**, anche mentre l'agente lavora, quindi mostra ciò che l'agente ha scritto finora. C'è finché l'esecuzione ha la sua copia (non dopo che il risultato è stato applicato o scartato).

![La scheda Copia del libro](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnostica

La scheda **Diagnostica** conta ciò che l'esecuzione ha fatto a partire dalla sua trascrizione, per capire di che cosa ha bisogno un agente dai suoi strumenti e dal suo prompt. Funziona per qualsiasi esecuzione, anche una vecchia (scegli prima quella in **Esecuzioni**), e viene creata quando apri la scheda e quando premi **Aggiorna**.

![La scheda Diagnostica](../images/agent-diagnostics.png)

- **Panoramica**: round e chiamate, quante chiamate sono fallite, il tempo del modello, delle chiamate e delle pause (un intervallo di 30 minuti o più tra due passaggi è una pausa, non lavoro), il contesto al massimo e alla fine, i token, le compattazioni, i tuoi messaggi e gli avvisi che il runner ha dato all'agente (una chiamata illeggibile, troppe chiamate, un contesto pieno).
- **Strumenti**: per ogni strumento le chiamate, gli errori, i risultati che sono stati tagliati, quante volte è stato l'unica chiamata di un round, i caratteri che l'agente ha scritto, quante chiamate hanno passato un testo come `@file:` o `@result`, quante hanno scritto un testo lungo (300 caratteri o più) e quante di queste lo hanno copiato da un risultato che l'agente aveva appena ricevuto, i token dei suoi risultati (approssimativi, calcolati dai caratteri), la quota di tutti i risultati, il risultato più lungo e il tempo.
- **Cosa hanno riportato le richieste**: registrato mentre l'esecuzione lavora, quindi solo per le esecuzioni fatte dopo che questa funzione è stata aggiunta (una esecuzione più vecchia dice di non averne): quanto le richieste hanno atteso la prima parola (il server che legge il prompt, quindi un tempo breve significa che la sua cache era calda), quanto hanno impiegato le risposte a essere scritte e quanti token al secondo, quanta parte del prompt il server non ha riletto (la cache; llama.cpp e OpenAI la riportano), quanta parte delle risposte era ragionamento, perché le risposte sono terminate (`length` significa che il limite di una risposta l'ha interrotta), le chiamate che il modello ha scritto e che non sono state eseguite (ripetizioni, i limiti, le politiche dei batch), il tempo che le richieste hanno atteso un posto, i riassunti scritti e ciò che hanno richiesto, e lo stesso per ogni blocco di 25 round.
- **Cosa ha scritto il modello**: i caratteri degli argomenti, del testo accanto alle chiamate e del ragionamento, in totale e per ogni blocco di 25 round con il tempo del modello, per vedere dove va il suo output e se a un certo punto ha smesso di usare `@file`. **Argomenti più lunghi** mostra l'inizio delle chiamate più grandi, con il percorso di uno strumento per i file.
- **Round persi a causa di uno schema**: lo stesso strumento chiamato round dopo round (tre o più), contrassegnato quando una ricerca lo precedeva subito; e le chiamate rifatte con gli stessi argomenti. Questi mostrano dove uno strumento che accetta molti elementi, o più chiamate in una sola risposta, farebbe risparmiare round.
- **Errori** con gli argomenti della prima chiamata che ha ricevuto ciascun messaggio (per vedere che cosa ha inviato il modello quando una chiamata è fallita), i **risultati più grandi**, i **round più lenti**, le **compattazioni** e i **sotto-agenti** con gli strumenti che ciascuno ha chiamato.

**Scarica** fornisce il rapporto come Markdown, **Scarica JSON** come JSON, **Copia** mette il Markdown negli appunti. I tempi sono gli intervalli tra le righe registrate, quindi sono approssimativi: il tempo di una risposta include l'attesa di un posto libero presso il modello.
<a id="the-context"></a>

### Il contesto

La scheda **Contesto** mostra ciò che il modello legge con la sua **prossima richiesta**, scomposto in parti, così puoi vedere dove vanno i token ed eseguire il debug di un agente che si comporta in modo strano. Viene creata quando apri la scheda e quando premi **Aggiorna** (non mentre l'esecuzione è in corso: conta i token di ogni parte).

- Tre grafici: i **tipi di parti** rispetto al limite del contesto (il prompt dell'agente, le tue istruzioni, le note del runner, le definizioni degli strumenti, il riassunto di una compattazione, i tuoi messaggi, le risposte dell'agente, i risultati delle sue chiamate e lo spazio libero), **ogni parte nell'ordine in cui viene inviata** (una barra per ciascuna, del colore del suo tipo: uno strumento con una descrizione enorme o un risultato che riempie il contesto si nota subito) e il **contesto a ogni risposta del modello**: una barra impilata di ciò di cui era composto (gli stessi tipi, stimati), la dimensione che il modello ha **riportato** come linea e il limite come linea tratteggiata. Dove la linea è sopra le barre, il modello ha contato più della stima (immagini, formato del provider); una barra che scende indica una compattazione o un riavvolgimento.
- Una **tabella delle parti** con tipo, nome, token e quota del contesto. Scegli una riga per leggere **esattamente il testo che viene inviato al modello** per quella parte: una sezione del messaggio di sistema, la descrizione e i parametri di uno strumento, un messaggio, gli argomenti di una chiamata o il risultato di una chiamata.
- **Scarica** fornisce l'intero contesto come un unico file Markdown (il messaggio di sistema con le sue sezioni, ogni strumento con la sua descrizione e il suo schema, la conversazione messaggio per messaggio, ogni testo in un blocco di codice), **Copia** mette lo stesso testo negli appunti.

![La scheda Contesto](../images/agent-context.png)

Le dimensioni delle parti sono stime; il numero riportato dal modello è quello reale (la richiesta e la sua risposta). Nel grafico delle risposte il prompt, le istruzioni e gli strumenti sono quelli di adesso (una risposta più vecchia potrebbe averne avuti altri, se li hai modificati), mentre la conversazione è quella di allora: un riassunto ha sostituito ciò che veniva prima, e ciò che un riavvolgimento ha annullato non compare più nelle risposte successive (una compattazione che è stata a sua volta riavvolta non viene ripristinata, quindi le barre successive sono un po' troppo piccole). Il messaggio di sistema e gli strumenti sono quelli che userebbe la prossima richiesta, quindi una modifica del prompt, delle istruzioni o dei comandi consentiti si vede subito. I messaggi sono la trascrizione così come è memorizzata, senza ciò che aggiunge una ripresa (un «vai avanti», le risposte alle chiamate che un'interruzione ha lasciato aperte). Il ragionamento non fa parte del contesto (il modello non lo riceve di nuovo) e le immagini compaiono come nomi di file. Anche ciò che una compattazione ha sostituito non è nel contesto; la scheda **Esegui** e il download di **Esecuzioni** lo conservano ancora.

<a id="checkpoints"></a>

## Checkpoint

Un **checkpoint** è un punto di ripristino della copia di lavoro dell'esecuzione (le parti, i riassunti, i lorebook e i dati delle estensioni, con gli handle che sono stati dati all'agente) e dello
spazio di lavoro dell'agente, così che un lavoro andato storto possa essere annullato: l'agente torna indietro con `checkpoint_restore`, oppure lo fai tu nella scheda **Checkpoint** della console. Chi li crea:

- **Inizio dell'esecuzione**, creato quando l'esecuzione comincia. Non viene mai eliminato per far posto ad altri.
- **Automatico**, creato dall'esecuzione prima di un turno in cui l'agente chiama qualcosa che può modificare il libro o lo spazio di lavoro (un comando che non è una semplice lettura, o uno strumento sui file che scrive), e solo se qualcosa
  è cambiato dall'ultimo checkpoint. Vengono conservati gli ultimi cinque; il più vecchio viene eliminato quando ne viene creato uno nuovo.
- **Creato apposta**, dall'agente con `checkpoint` (gli viene detto di crearne uno prima di un passaggio rischioso) o da te con **Salva un checkpoint**. Restano finché non vengono eliminati.

![La scheda Checkpoint](../images/agent-checkpoints.png)

Tutti i checkpoint di un'esecuzione condividono una **quota** che l'amministratore imposta nel [permesso](administration/permissions.md#settings-of-a-permission) (100 MB se vuota). Una parte è riservata a quelli automatici, in modo che l'
agente non possa esaurirla tutta; un checkpoint creato apposta che non ci sta viene **rifiutato**, e nulla viene eliminato alle spalle di chi l'ha richiesto. L'agente riceve allora l'elenco ed elimina ciò che non gli serve
(non il checkpoint dell'inizio, né il più recente); tu puoi eliminarne qualsiasi nella scheda. Ciascuno è un archivio (uno ZIP del libro in JSON, le coppie e i file dello spazio di lavoro) che puoi **scaricare**.

**Ripristina** ricrea la copia di lavoro a partire dal checkpoint: è una copia nuova, quella vecchia viene eliminata, lo spazio di lavoro è quello salvato (i file scritti dopo non ci sono più) e gli handle dell'agente per gli elementi
che c'erano continuano a funzionare. Lo stato precedente viene prima salvato come checkpoint automatico, se c'è spazio, così un ripristino può essere annullato. Un ripristino richiede più o meno quanto l'avvio di un'esecuzione (mezzo minuto per un libro
di duemila parti). Puoi ripristinare mentre l'agente non lavora; l'agente ripristina da sé tra un turno e l'altro e gli viene detto che cosa è tornato. I checkpoint scompaiono quando l'esecuzione rilascia la propria copia.

**Riavvolgi** è un ripristino che riporta indietro anche la *conversazione*. Un ripristino da solo lascia l'agente con il ricordo di un lavoro che non è più nel libro, quindi un'esecuzione che vuoi indirizzare in un'altra direzione ha bisogno di un riavvolgimento: la copia di lavoro e lo spazio di lavoro tornano al checkpoint, i messaggi successivi al punto in cui il checkpoint è stato creato appaiono in grigio nella trascrizione (puoi ancora leggerli, e l'esportazione li contiene) e l'agente non li legge più, e un avviso racconta all'agente che cosa è successo, così rifà il lavoro se serve ancora. L'esecuzione deve essere in pausa o fermata (metti prima in pausa un agente che ti sta aspettando); poi la **Riprendi** e riparte dall'avviso. Si può riavvolgere a un checkpoint solo finché il suo punto nella conversazione ne fa ancora parte: dopo un riavvolgimento a un checkpoint precedente, quelli successivi (della conversazione annullata) possono solo essere ripristinati. Un checkpoint creato prima che esistesse il riavvolgimento non conosce il proprio punto e può solo essere ripristinato. Ciò che una compattazione ha fatto dopo il checkpoint viene annullato con il riavvolgimento; l'agente rilegge i messaggi che la compattazione aveva sostituito.

**Tornare a un messaggio.** Non devi scegliere un checkpoint: ogni messaggio che hai scritto all'agente ha un pulsante **Riavvolgi** sotto di sé nella trascrizione della scheda **Esegui**. Riporta la conversazione a prima di quel messaggio: l'agente dimentica il messaggio e tutto ciò che segue, e la copia di lavoro e lo spazio di lavoro tornano al checkpoint più recente creato prima di esso (il runner ne crea uno prima di ogni turno che cambia qualcosa, quindi di solito è proprio all'altezza del messaggio). Lo stato di un'esecuzione è noto solo nei suoi checkpoint, perciò, quando il più vicino è più vecchio del messaggio, vengono dimenticati anche i messaggi tra quel checkpoint e il tuo; la conferma indica di quale checkpoint si tratta e quanti messaggi vengono eliminati. I messaggi dimenticati restano nella trascrizione, in grigio. Il pulsante funziona mentre l'agente ti aspetta (viene messo in pausa per l'occasione), è in pausa, o è stato fermato e conservato; mentre l'agente lavora è disabilitato. Poi **Riprendi** l'esecuzione, e riparte dall'avviso.
<a id="creating-and-editing-an-agent"></a>

## Creare e modificare un agente

**New agent** apre la stessa finestra di **Modifica**:

![La finestra di un nuovo agente](../images/agent-dialog.png)

| Campo | |
|---|---|
| **Nome** | Obbligatorio. |
| **Attivata** | Un agente disattivato non può essere avviato; le sue esecuzioni esistenti non vengono toccate. |
| **Libro** | Il libro su cui lavora l'agente, obbligatorio. Vengono proposti solo i libri che non hanno ancora un agente, e il libro di un agente non può essere cambiato in seguito. Un [agente per lorebook](#lorebook-agents) ha qui **Lorebook** al posto di questo campo, con le stesse regole. |
| **Modello**, **Protocolli** | Il modello e il protocollo con cui l'agente comunica. Vanno indicati entrambi o nessuno dei due; un agente che ne è privo non può essere avviato. |
| **Scrivi il libro con il modello dell'agente** | Attivo (impostazione predefinita): i comandi che hanno un modello che scrive qualcosa - il turno successivo, gli swipe, i riassunti e i comandi delle estensioni come il Lore Generator e l'Arc Outline - usano il modello indicato sopra, qualunque sia il modello del tuo libro. Disattivo: usano il modello del tuo libro (un comando di un'estensione ricorre al tuo modello predefinito delle [Impostazioni](account.md) quando il libro non ne ha uno). È così che si mescolano i modelli: uno potente che ragiona e uno più economico o più scorrevole che scrive. Un comando può comunque indicare un altro profilo di modello dell'agente. |
| **Chiamate in una risposta** | Quante delle chiamate che l'agente scrive in una risposta vengono eseguite. *Tutti insieme, ignora le regole dei batch*: ogni chiamata (la più veloce). *Insieme, i comandi contrassegnati Da solo vengono eseguiti da soli* (impostazione predefinita): le chiamate vengono eseguite insieme, ma un comando la cui colonna **Batch** dice *Da solo*, come quelli che fanno una chiamata a un modello, viene eseguito in una risposta a sé, e l'agente ne viene informato. *Una chiamata per risposta*: viene eseguita solo la prima chiamata e l'agente scrive la successiva dopo aver letto il risultato; è più lento (ogni chiamata è un turno a sé, con il ragionamento del modello) ma permette di reagire a ogni risultato. Un **errore chiude sempre la risposta**, in ogni modalità: le chiamate dopo quella fallita non vengono eseguite (ricevono la risposta «non eseguita perché una chiamata precedente è fallita») e l'agente legge prima l'errore. |
| **Il modello vede le immagini** | Spuntalo quando il modello accetta immagini (l'API del modello non lo dichiara, quindi lo indichi tu). L'agente avrà allora `view_image` e potrai allegare immagini ai tuoi messaggi; senza questa opzione non riceve mai un'immagine. |
| **Lingua** | La lingua di tutto ciò che l'agente legge: le descrizioni dei suoi comandi, i loro risultati e i loro errori, e i testi integrati dell'esecuzione (il prompt di sistema predefinito, gli avvisi dell'esecuzione, il prompt di compattazione) quando esistono in quella lingua (inglese, giapponese, cinese); la [lingua dei prompt](account.md#prompt-language) delle tue impostazioni non si applica agli agenti. L'inglese è l'impostazione predefinita e la scelta più sicura, perché i comandi e i loro parametri sono in inglese qualunque sia la lingua (le descrizioni in un'altra lingua mescolano le due) e i modelli, soprattutto quelli piccoli, usano gli strumenti in modo più affidabile così. L'elenco contiene le lingue installate nell'applicazione (un'estensione può aggiungerne una, come la localizzazione cinese). **Non ha nulla a che vedere con la lingua del libro**: all'agente viene detto di scrivere il testo del libro nella lingua del libro, che può leggere con `get-book-info`. Un'esecuzione mantiene la lingua con cui è stata avviata; una modifica vale per l'esecuzione successiva. |
| **Comandi distruttivi** | Che cosa succede quando l'agente vuole un comando che modifica o rimuove dei dati: *Eseguili*, *Chiedi prima* (una [finestra](#asking-you) ti chiede di approvarlo) o *Rifiutali*. |
| **Numero massimo di turni**, **Budget di token di un'esecuzione**, **Context limit** | Limiti facoltativi di una singola esecuzione. Il limite che ti ha assegnato il tuo amministratore vale in ogni caso. |
| **Numero massimo di sotto-agenti** | Quanti [sotto-agenti](#sub-agents) l'agente può far lavorare contemporaneamente, da 0 a 10. Vuoto o zero significa nessuno. |
| **Modelli per i sotto-agenti** | I [modelli](#models-for-sub-agents) su cui può girare un sotto-agente, e se può girare su quello principale. |
| **Compact at (% of context)** | Quando il contesto del modello supera questa percentuale del suo limite e l'agente non ha [compattato il proprio lavoro](#running-a-command-yourself) da solo, ci pensa l'esecuzione: l'agente scrive il riassunto del lavoro svolto in precedenza, che lo sostituisce. Vuoto vale 90, zero non compatta mai (l'esecuzione si ferma allora quando il contesto è pieno), altrimenti da 50 a 99. |
| **Prompt di sistema** | Che cosa viene detto all'agente di essere. Se lo lasci vuoto, l'agente segue quello predefinito - il tuo, dalle [Impostazioni](account.md#templates), altrimenti quello del tuo amministratore, altrimenti quello integrato - che è mostrato in grigio. L'icona info ha **Inserisci il template predefinito**, che inserisce quello predefinito perché tu ne possa modificare una copia; svuota di nuovo il campo per seguire quello predefinito. |
| **Prompt di compattazione** | Che cosa viene chiesto all'agente quando lo [`/compact`](#running-a-command-yourself): scrivere il riassunto che sostituisce il lavoro svolto in precedenza. Vuoto segue quello predefinito, come il prompt di sistema, con la stessa icona info. |
| **Istruzioni (agents.md)** | Le tue istruzioni per l'agente, aggiunte al suo prompt in ogni esecuzione. L'agente può leggerle, ma non modificarle. Se vuoto, segue il tuo valore predefinito dalle [Impostazioni](account.md#templates), se ne hai uno (è mostrato in grigio), altrimenti non ce ne sono. L'icona info ha **Inserisci il template predefinito**, che inserisce il tuo valore predefinito perché tu ne possa modificare una copia. Sotto, una riga indica quanto pesano, in token, il prompt, le istruzioni e i comandi spuntati in **ogni richiesta** (è una stima, a cui si aggiungono gli strumenti per i file e per l'esecuzione e le note del runner). |
| **Comandi consentiti** | Vedi sotto. |

![I prompt dell'agente e i suggerimenti del template predefinito](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Comandi consentiti

All'agente vengono offerti solo i comandi che spunti. La tabella elenca ogni comando con il suo effetto (*Distruttivo* modifica o rimuove
dati, *Non distruttivo* si limita a leggere o ad aggiungere). La casella **Selezione** ne spunta molti in una volta: **Tutti**, **Nessuno** o **Tutti quelli non distruttivi**
(l'impostazione predefinita per un nuovo agente), oppure un ruolo; se spunti tu stesso un comando, la selezione diventa *Personalizzato*. Il campo **Cerca comandi** sopra la tabella mostra solo i comandi che contengono tutte le parole digitate (in qualsiasi ordine, nel nome o nella descrizione); la selezione continua ad applicarsi a tutti i comandi, anche a quelli nascosti. I comandi portati da un'estensione restano consentiti
quando l'estensione non è caricata, semplicemente non li vedi. La colonna **Batch** indica se il comando viene usato *Insieme* ad altre chiamate in una risposta oppure *Da solo* (un comando che fa una chiamata a un modello, come `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` o la compattazione, è da solo; vedi **Chiamate in una risposta** più sotto). Tutte le colonne possono essere ridimensionate. La colonna **Token** è ciò che la definizione del comando (il suo nome, la descrizione e i parametri) aggiunge a ogni richiesta dell'agente, e
la riga sotto le istruzioni somma quelli spuntati: l'insieme completo pesa circa 20 000 token, quindi una selezione più piccola (un ruolo) lascia più spazio nel contesto per il lavoro.

![I comandi consentiti, con i ruoli della casella Selezione](../images/agent-commands.png)

I ruoli sono insiemi di comandi pensati per un lavoro. Tutti possono leggere il libro e i lorebook (ogni comando che si limita a leggere, anche quelli delle estensioni), e nessuno può rimuovere dati:

| Ruolo | Oltre a leggere |
|---|---|
| **Auditor** | Nient'altro: controlli di continuità, verifiche di nomi e termini, rapporti. |
| **Custode del lore** | Crea e aggiorna voci di lorebook e lorebook, i loro tag e i sotto-lorebook. |
| **Editor** | Modifica e aggiunge testo alle parti, imposta i loro campi, tiene aggiornati i riassunti (e fa anche riscrivere i riassunti al modello) e le informazioni e i tag del libro. |
| **Redattore** | Aggiunge parti e rami, modifica e aggiunge testo, fa scrivere al modello il turno successivo (`/next`, `/swipe`), tiene aggiornati i riassunti, crea e aggiorna le voci di lorebook per ciò che inventa. |

Ogni comando spuntato aggiunge la propria definizione a ogni richiesta, quindi un ruolo è anche la via più economica per ottenere un prompt piccolo per un modello debole.
<a id="on-a-phone"></a>

## Su telefono

Il layout per telefono ha le schede **Book agents** e **Lorebook agents** nel pannello laterale, per gli utenti che possono usare gli agenti, con accanto al nome il numero degli agenti che hanno bisogno di te. Ogni agente è una scheda con il suo nome, il suo stato e i pulsanti della tabella (che vanno a capo su più righe). Le finestre - la console, la revisione, le impostazioni dell'agente - occupano tutto lo schermo, e la revisione mostra la tabella sopra il dettaglio dell'elemento. Tutto funziona come sul desktop, solo in formato ridotto. La console è pensata per il pollice:

![L'scheda Agenti su un telefono](../images/phone-agents.png)

![La console su un telefono](../images/phone-agent-console.png)

![La scheda Agenti su un telefono](../images/phone-agents.png)

![La console su un telefono](../images/phone-agent-console.png)

- **Le schede sono icone** (esecuzione, esecuzioni, area di lavoro, checkpoint, contesto, copia del libro, sub-agenti, diagnostica); il titolo della finestra indica quale è aperta.
- **Pause, Pause now, Resume, Finish e Stop sono pulsanti a icona in basso, e sono mostrati solo quelli utilizzabili in quel momento**; **Review changes** mantiene le sue parole, perché è ciò che un'esecuzione conclusa attende. **Refresh** e **Close** sono icone nell'intestazione.
- **La casella dei messaggi è su una sola riga**, con accanto le icone **Invia** e **Allega immagine**. La **riga di comando** (l'icona del terminale) resta nascosta finché non la apri, così la tastiera non copre inutilmente la trascrizione. I messaggi della trascrizione usano tutta la larghezza.
- **Le tabelle sono elenchi di schede**: un'esecuzione, un checkpoint, un comando delle impostazioni dell'agente, un elemento della revisione mostrano ciascuno il proprio nome e stato, con i dettagli sotto e i pulsanti più in basso, al posto delle colonne. I file dell'area di lavoro mostrano la dimensione sotto il nome, e la barra degli strumenti dell'area di lavoro è fatta di icone. La tabella del contesto mantiene numero, nome e token; il tipo e la quota di una parte si trovano sotto il testo della parte che scegli.

- **La barra superiore mostra chi è in attesa di te.** Quando il pannello laterale è chiuso, un numero rosso nella barra superiore (accanto al titolo della sezione aperta) conta gli agenti che hanno bisogno di te, come fanno i badge sulle schede **Book agents** e **Lorebook agents** nel pannello; toccalo per andare alla scheda degli agenti in attesa (prima quelli dei libri). Resta nascosto quando nessuno è in attesa, quando il pannello è aperto e nelle due schede stesse.
- **Scorri da una sezione all'altra.** Uno scorrimento laterale sul contenuto porta alla sezione successiva del pannello (scorrendo verso sinistra) o a quella precedente (verso destra). Non succede nulla con il pannello aperto o mentre l'applicazione blocca la navigazione, e un tocco che parte da un campo di testo, da una tabella o da qualunque elemento che scorre lateralmente viene lasciato a quell'elemento.

Per lavorare a lungo sulla trascrizione o sulla revisione è comunque più comodo uno schermo più grande.

<a id="cloning"></a>

## Clonazione

**Clone** chiede un nome e un libro che non ha alcun agente (un lorebook che non ne ha, per un agente di lorebook), e copia la definizione dell'agente e i suoi file (non le sue esecuzioni) in un nuovo agente di quel libro. Puoi avere tutti gli agenti, cloni compresi, che il tuo amministratore consente (cinque, a meno che non abbia impostato un altro numero); al limite **New agent** e **Clone** sono disattivati e ne indicano il motivo.

![Clonare un agente](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Agenti dei lorebook

Un **agente di lorebook** lavora su uno dei tuoi lorebook e sui suoi sotto-lorebook, non su un libro: mette in ordine il lore, unisce le voci che riguardano lo stesso argomento, divide quelle che mescolano più argomenti, completa ciò che manca in base a ciò che gli dici, copia un lorebook per avviare una variante, e così via. Lo crei e lo avvii nella scheda **Agenti dei lorebook**, e tutto il resto è come per un agente di un libro: l'esecuzione, la [console](#the-console), i [checkpoint](#checkpoints), la [revisione](#reviewing-the-result) e il [blocco](#the-book-is-locked).

- **Il suo lorebook.** Un lorebook ha al massimo un agente, e il lorebook di un agente non può essere cambiato in seguito. Può essere il lorebook di un libro, un sotto-lorebook di uno di essi, o un lorebook che nessun libro usa; l'agente lavora su di esso e su tutti i suoi sotto-lorebook. Un agente di un libro che usa quel lorebook e l'agente del lorebook non possono essere in esecuzione nello stesso momento: il secondo viene rifiutato finché il primo lo tiene bloccato.
- **La sua copia.** L'esecuzione lavora su una copia nascosta del lorebook e dei suoi sotto-lorebook. Non c'è alcuna storia al suo interno: la scheda **Copia del lorebook** della console mostra solo i lorebook.
- **I suoi comandi.** Gli vengono offerti i comandi degli agenti dei lorebook: per impostazione predefinita quelli dei lorebook (elencare, leggere, cercare, creare, aggiornare, spostare, copiare, unire ed eliminare voci e lorebook, i loro tag e i sotto-lorebook) e i comandi per i lorebook delle estensioni (come quelli del Lore Generator). Un amministratore può aggiungerne altri che funzionano senza una storia, come i generatori di nomi, in Admin → [Agent commands](administration/index.md). L'elenco dei **Comandi consentiti** nella sua finestra contiene solo questi.
- **Il suo prompt.** Un prompt di sistema vuoto segue un prompt integrato scritto per i lorebook (i prompt predefiniti delle tue impostazioni e dell'amministratore sono pensati per gli agenti dei libri, quindi non si applicano); nemmeno le tue istruzioni predefinite si applicano. Scrive le voci nella lingua di quelle già presenti.
- **Recuperare il risultato.** La revisione elenca i lorebook e le voci che ha modificato, aggiunto ed eliminato, e tu riprendi nel lorebook ciò che vuoi. Non viene fatto alcun backup di un libro: una voce o un lorebook eliminati finiscono nel cestino.
- **Eliminare il lorebook** elimina il suo agente.

<a id="content-ratings"></a>

## Classificazioni dei contenuti

Un agente riceve solo il lore che ogni modello con cui può parlare è autorizzato a ricevere: i suoi modelli (quello principale e quelli dei suoi [sub-agenti](#sub-agents)) e il modello del libro quando questo non usa il proprio. Decide il **Limite di classificazione dei contenuti** più restrittivo tra questi (vedi [Classificazioni dei contenuti](lorebooks/lorebooks.md#content-ratings)). I lorebook classificati al di sopra del limite restano nella copia di lavoro così come sono, ma l'agente non li vede: non può elencarli, leggerli, cercarli, modificarli o eliminarli, e la revisione non mostra alcuna modifica che li riguardi. Un agente i cui modelli non hanno alcun limite vede tutto.

Lo stesso vale per le voci e le [sezioni](lorebooks/entries.md#sections) classificate al di sopra del limite: l'agente legge e modifica solo le sezioni che vede (`set-lore-section`, `rename-lore-section`, `delete-lore-section`; con una sola sezione visibile anche `update-lore-entry`), le altre restano come sono, e non può eliminare una voce che ha sezioni che non vede. Quando riprendi le modifiche, ogni sezione di una voce modificata è un campo a sé (il suo testo e la sua classificazione), così puoi riprendere alcune sezioni e lasciarne altre.

<a id="lore-notes-of-an-imported-book"></a>

## Note di lore di un libro importato

Dopo aver [importato](books/story-editor.md#after-an-import) un manoscritto, l'applicazione propone un agente che raccoglie il lore del libro: **Take lore notes with an agent...** (la stessa voce si trova nel menu delle impostazioni ⚙ di una storia, **Analisi**). Prima pone una domanda:

![La domanda prima che l'agente si avvii](../images/lore-notes-confirm.png)

Poi crea un agente chiamato **Lore notes** per il libro, con il modello e il protocollo del libro, e lo avvia (si apre la sua console).

- Legge la storia dalla prima all'ultima parte, poche parti alla volta, e conserva i suoi appunti nei file della sua area di lavoro (personaggi, luoghi, oggetti, termini) in modo da poter proseguire dopo una pausa. I riassunti lo aiutano a orientarsi, le parti sono la sua fonte.
- Poi scrive una voce per ogni personaggio, luogo, oggetto, gruppo o termine nel lorebook del libro (se il libro non ne ha uno, ne viene creato uno), con i nomi usati nella storia come filtro, nella lingua del libro. Aggiunge fatti a una voce esistente e non scrive due volte la stessa cosa.
- Può leggere la storia e i lorebook e scrivere voci; non può modificare la storia e non può eliminare nulla.

È un agente come tutti gli altri: il libro è [bloccato](#the-book-is-locked) mentre lavora, lavora su una [copia](#the-working-copy), e ciò che ha scritto diventa tuo solo dopo che lo hai [revisionato](#reviewing-the-result) e ripreso. Leggi le voci prima di farlo: conosce solo ciò che dice il testo, e un libro lungo costa molte richieste. Le istruzioni sono quelle dell'agente (**Modifica** le mostra, e puoi cambiarle prima di avviarlo di nuovo). Viene rifiutato quando non ti è consentito usare gli agenti, quando il libro non ha un modello e quando il libro ha già un agente (un libro ne ha uno).
<a id="the-book-is-locked"></a>

## Il libro è bloccato

Mentre una esecuzione di un agente lavora o aspetta una tua risposta, **il suo libro è bloccato**: puoi leggerlo, ma nulla lo modifica, così l'agente non lavora mai su un testo che cambia sotto i suoi occhi. L'elenco dei libri non apre un libro bloccato, ti dice quale agente lo detiene, e la generazione, la modifica, la ricerca e sostituzione, i riassunti e l'eliminazione del libro vengono rifiutati. Metti in **Pausa** o **Interrompi** l'esecuzione per poter modificare di nuovo il libro; un'esecuzione in pausa, interrotta o terminata non lo blocca.

![Un libro su cui lavora un agente nell'elenco dei libri](../images/agent-locked-book.png)

Anche i **lorebook del libro** vengono bloccati insieme a esso: il lorebook usato dal libro e i suoi sotto-lorebook. Nella scheda Lorebooks un lorebook di questo tipo viene mostrato come su un telefono, in sola lettura e come semplice testo, con una nota che indica quale agente lo detiene; **Aggiorna** lo mostra di nuovo modificabile dopo che hai messo in pausa o interrotto l'esecuzione. Gli altri lorebook non sono interessati. Anche l'esecuzione di un [agente del lorebook](#lorebook-agents) blocca il proprio lorebook e i relativi sotto-lorebook nello stesso modo.

<a id="agents-and-folders"></a>

### Agenti e cartelle

Un libro in una [cartella](books/folders.md) su cui lavora un agente mantiene la propria posizione e le proprie impostazioni: spostare o eliminare una cartella che lo contiene, e cambiare un'impostazione che tale cartella trasmette ai libri (lingua, template, punto di vista, tempo verbale, stile, prompt), viene rifiutato indicando il nome del libro e dell'agente. Rinominare una cartella o cambiarne la descrizione non viene rifiutato. Un'esecuzione in pausa, interrotta o terminata lascia andare il libro.

![Il lorebook di un libro su cui lavora un agente](../images/agent-locked-lorebook.png)
