---
label: Agenti (sperimentale)
order: 958
icon: cpu
---

# Agenti (sperimentale)

!!!warning Sperimentale
Gli agenti sono nuovi nella versione 1.4.0 e sono stati usati poco con modelli reali. Aspettati qualche spigolo: chiamate agli strumenti che un modello debole sbaglia,
esecuzioni che costano più token di quanto pensassi, una schermata di revisione che richiede più lavoro del dovuto e un comportamento che cambia
da una versione all'altra. Il tuo libro è protetto (l'agente lavora su una copia, il risultato viene rivisto e prima di applicarlo viene fatto
un backup), ma **conserva un tuo backup del libro prima di accettare il risultato di un agente**, imposta un budget di token e segui le
prime esecuzioni nella [console](#the-console). Le segnalazioni di ciò che è andato storto sono benvenute.
!!!

Un **agente** è un modello che lavora per conto proprio, a lungo, su uno dei tuoi libri, chiamando come suoi strumenti i [comandi](commands/index.md)
che gli consenti: può leggere la storia, confrontarla con il lorebook e riferirti. Nella scheda **Agenti dei libri**
li crei, imposti che cosa ciascuno può fare, avvii e interrompi le loro esecuzioni, parli con loro nella [console](#the-console) e li cloni.
La scheda **Agenti dei lorebook** è la stessa cosa per gli agenti che lavorano su un lorebook invece che su un libro, vedi [Agenti dei lorebook](#lorebook-agents).

**Avvia** esegue l'agente: lavora in background, un turno alla volta, chiamando i comandi che hai consentito e i suoi strumenti per i file, finché non
termina, ti chiede qualcosa, raggiunge un limite oppure lo metti in pausa o lo interrompi (vedi [Un'esecuzione](#a-run)). Lavora su una [copia](#the-working-copy) nascosta del
libro, quindi il tuo libro non viene mai toccato mentre lavora (il libro stesso è [bloccato](#the-book-is-locked)); quando ha finito,
[rivedi il suo risultato](#reviewing-the-result) e accetti quello che vuoi.

Le schede ci sono solo se un amministratore ti ha dato il [permesso](administration/permissions.md) **Agenti** (gli amministratori ce l'hanno
sempre, ma i limiti sono gli stessi di tutti: quelli predefiniti, a meno che non compilino le impostazioni del proprio permesso, quindi un amministratore che ha bisogno di più agenti, esecuzioni o spazio nell'area di lavoro lo imposta lì; un limite modificato si applica a un'esecuzione in corso quando viene messa in pausa e ripresa). Su un telefono ogni agente è una scheda con gli stessi pulsanti, vedi [Su un telefono](#on-a-phone).

<a id="the-table"></a>

## La tabella

| Colonna | |
|---|---|
| **ID dell'agente** | L'identificativo dell'agente. |
| **Nome** | Il nome che gli hai dato. |
| **Libro** | Il libro su cui lavora l'agente. |
| **Stato** | Che cosa sta facendo la sua esecuzione: *In esecuzione*, *In attesa di te*, *In attesa di approvazione*, *In pausa tra poco*, *In pausa*, *Arresto*, *Arrestata, risultato conservato*, *Terminata, in attesa della revisione*, *Applicata*. Un agente senza esecuzioni riporta *Non in esecuzione*, oppure *Disattivato* quando è spento. |
| **Ultima esecuzione** | Quando è iniziata l'esecuzione più recente dell'agente, *mai* per un agente senza esecuzioni. |

![La scheda Agenti](../images/agents-tab.png)

Sopra la tabella, due campi restringono l'elenco: **Nome** e **Libro** mostrano solo gli agenti il cui nome, o il nome del cui libro, contiene tutte le parole che digiti, in qualsiasi ordine e senza distinzione tra maiuscole e minuscole. Le intestazioni **Nome**, **Libro**, **Stato** e **Ultima esecuzione** ordinano la tabella (premi di nuovo per invertire l'ordine; gli agenti mai eseguiti vengono per primi quando l'ultima esecuzione è in ordine crescente). Su un telefono, un selettore **Ordina per** sopra le schede li ordina per nome, per stato o dall'esecuzione più recente.

I pulsanti in fondo a una riga dipendono dall'esecuzione:

| Pulsante | |
|---|---|
| **Avvia** | Apre un menu. **Avvia subito**: l'agente lavora per conto proprio al suo compito (le sue istruzioni) e hai sue notizie quando ti chiede qualcosa o termina. **Avvia nella console**: apre la [console](#the-console) e dice all'agente di non mettersi ancora al lavoro, ma di chiederti subito che cosa vuoi che faccia; l'esecuzione diventa allora una [conversazione](#a-run) che va avanti finché non premi **Termina**. |
| **Riprendi** | Continua un'esecuzione in pausa o arrestata (compare al posto di **Avvia**). Ti chiede una nota facoltativa per l'agente, vedi [Riprendere un'esecuzione](#resuming-a-run). |
| **Pausa** | Mette in pausa un'esecuzione che sta lavorando o ti sta aspettando. |
| **Metti in pausa ora** | Compare mentre l'agente lavora: lo mette in pausa senza aspettare la fine del turno, vedi [Pausa e interruzione](#a-run). |
| **Console** | Apre la [console](#the-console) dell'agente. |
| **Interrompi** | Ti chiede se **conservare il risultato** (l'esecuzione potrà essere ripresa più tardi) o **scartarlo**. |
| **Modifica** | Apre l'agente. |
| **Clone** | Copia l'agente, vedi [Clonazione](#cloning). |
| **Elimina** | Sposta l'agente, con le sue esecuzioni, nel [cestino](trash.md). |

L'avvio viene rifiutato, con l'indicazione del motivo, quando l'agente è disattivato, non ha un modello o hai già tutte le esecuzioni che possono lavorare contemporaneamente.

![Il menu del pulsante Avvia](../images/agent-start-menu.png)

Un agente ha al massimo un'esecuzione non conclusa, e un libro ha al massimo un agente.
<a id="a-run"></a>

## Un'esecuzione

Un'esecuzione è il lavoro dell'agente. Procede per cicli: il modello viene interrogato una volta, risponde con del testo e/o con chiamate ai suoi strumenti, i risultati tornano indietro, e così via.
Ogni ciclo viene salvato, quindi un'esecuzione può essere messa in pausa e continuare più tardi, anche dopo il riavvio del server. L'agente ha i comandi che hai consentito e
questi propri:

| Strumento | |
|---|---|
| File | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` nel suo spazio di lavoro (le note che conserva tra un'esecuzione e l'altra). Accanto allo spazio di lavoro vede il file di sola lettura `/AGENTS.md`, le tue istruzioni così com'erano all'avvio dell'esecuzione, che può rileggere quando vuole e non può mai modificare. `list_files` e `grep_files` accettano un modello di nome (`glob`, per esempio `*.md` o `chapters/*.md`), `copy_file` copia una cartella con tutto il suo contenuto (un modo rapido per conservare una versione delle note), `merge_files` unisce più file in uno senza che il testo passi attraverso il modello (l'ultimo nome di un percorso può essere un modello come `/chapters/*.md`), `unzip_file` scompatta un [file zip](#unpacking-a-zip-file) dello spazio di lavoro in una nuova cartella. Anche `replace_in_file` e `regex_replace_in_file` accettano una **cartella** come percorso: modificano ogni occorrenza in tutti i file di testo al suo interno (solo nei file il cui nome corrisponde a `glob`, se indicato) e riportano `path: n replacements` per ogni file. Si tratta di una **prova a vuoto** (non viene scritto nulla, il resoconto dice che cosa cambierebbe) a meno che l'agente non passi `dry_run` false; o va tutto a buon fine o non cambia niente (quando un file non può essere scritto, nessuno viene modificato) e l'operazione è rifiutata, senza modifiche, quando cambierebbero più di `max_files` file (100, salvo che l'agente indichi un numero maggiore). Anche per un singolo file si può fare una prova a vuoto. `list_command_results` e `save_command_result` conservano il risultato lungo di un comando senza che l'agente debba riscriverlo: gli ultimi dieci risultati vengono conservati per intero (l'agente vede tagliati quelli lunghi), e uno può essere salvato in un file indicandone il numero, il più recente se non ne viene dato alcuno; l'agente poi passa il file come `@file:/path`. |
| `@file:/path` | Non è uno strumento ma un modo di chiamarne uno: un argomento testuale di un comando che sia esattamente `@file:/notes/chapter.md` viene sostituito dal contenuto di quel file dello spazio di lavoro dell'agente, così l'agente può scrivere una volta un testo lungo in un file, controllarlo e passarlo a un comando (il risultato mostra il riferimento breve nella chiamata, il comando riceve il testo). Anche `write_file` e `append_file` lo accettano come contenuto, il che permette di copiare un file o di aggiungerlo a un altro: un file lungo può essere scritto a parti, ciascuna entro la risposta più lunga del modello, e composto in questo modo. |
| `@result` | Come `@file:`, per il risultato di un comando: un argomento testuale che sia esattamente `@result` viene sostituito dall'intero risultato dell'ultimo comando chiamato dall'agente, `@result:3` dal risultato con quel numero (`list_command_results` mostra i numeri). Un testo generato passa da un comando al successivo, oppure in `write_file` e `append_file`, senza che l'agente debba riscriverlo. |
| `search_manual`, `read_manual_page` | Cercano qualcosa nel manuale utente di Marginalia (le stesse pagine che legge l'assistente di aiuto): come funziona un modello di prompt o una macro, che cosa fa un'impostazione di un lorebook. Sola lettura; li ha ogni agente. |
| `view_image` | Guarda un file immagine del suo spazio di lavoro (PNG, JPEG, GIF o WebP): l'immagine viene mostrata al modello nel messaggio successivo. Lo ha solo un agente il cui modello è contrassegnato come capace di vedere le immagini (**Il modello vede le immagini** nell'agente). Un'immagine grande viene ridimensionata prima di essere inviata, di una GIF viene mostrato il primo fotogramma, e solo le quattro immagini più recenti restano davanti al modello (una più vecchia diventa una nota, e l'agente può guardarla di nuovo). Le immagini vengono da te (**Carica file**, oppure [allegate a un messaggio](#the-console)); l'agente non può crearne. |
| Immagini per i comandi | Un comando che invia immagini a un proprio modello, come [`generate-lore-entry`](extensions/lore-generator.md#commands), accetta un parametro `images`: un elenco di percorsi di file immagine dello spazio di lavoro (al massimo 8). È il modello del comando, non quello dell'agente, a doverle vedere, quindi l'agente può passare immagini anche quando il suo modello non le vede. |
| `update_plan` | Il suo elenco delle cose da fare. |
| `report` | Una segnalazione per te (che cosa ha trovato, dove e quanto è grave: *Nota*, *Avviso* o *Problema*). Dopo averla fatta l'agente prosegue; le segnalazioni si leggono nella [console](#the-console) e nella [revisione](#reviewing-the-result), separate dal resoconto finale. Una segnalazione per chiamata, al massimo 200 per esecuzione. |
| `get_run_status` | Quanti cicli e token ha usato, quanto contesto, e la risposta più lunga che può scrivere; il suo piano; e i suoi sotto-agenti: una riga per ciascuno con stato, ciclo, token, ultima cosa fatta e compito. Questi limiti del suo modello vengono comunicati all'agente anche nel prompt, così scrive un testo lungo a parti. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | I suoi [checkpoint](#checkpoints): salva un punto di ripristino della copia di lavoro e del suo spazio di lavoro (con un'etichetta), li elenca, mostra che cosa è cambiato rispetto a uno di essi (le impostazioni, le parti, i lorebook e le voci del libro aggiunti, modificati o eliminati, e i file dello spazio di lavoro; con un percorso solo quel file o quella cartella, e per un file di testo le frasi che differiscono), torna a uno di essi (al termine del ciclo) ed elimina quello che non gli serve. |
| `get_sync_report` | Solo dopo una ripresa che ha acquisito le tue modifiche: elenca di nuovo che cosa hai cambiato nel libro mentre l'esecuzione era in pausa e che cosa di questo è arrivato nella copia dell'agente, vedi [Riprendere un'esecuzione](#resuming-a-run). |
| `request_compaction` | Compatta il proprio contesto: al termine del ciclo scrive il riassunto del lavoro precedente, come con `/compact`. All'agente viene detto di salvare prima le sue note in un file. Vedi [Quando il contesto si riempie](#running-a-command-yourself). |
| `ask_user` | Una domanda per te. L'esecuzione aspetta (*In attesa di te*). |
| `finish` | Il suo resoconto: l'esecuzione è *Fatto*. Il resoconto viene mostrato come motivo dello stato. |

Come un'esecuzione conclude un tratto di lavoro:

- **In attesa di te:** l'agente ha risposto senza chiamare strumenti, oppure ti ha chiesto qualcosa. Rispondigli nella [console](#the-console).
- **Fatto:** l'agente ha chiamato `finish` (in un'esecuzione avviata *immediatamente*). Un'esecuzione avviata *nella console* è una conversazione: il resoconto dell'agente ti arriva come una domanda, l'esecuzione aspetta il tuo prossimo messaggio, e solo **Termina** nella console (o **Interrompi**) la conclude. Il risultato di un'esecuzione *Fatto* attende la tua [revisione](#reviewing-the-result).
- **In pausa**, con il motivo: è stato raggiunto il limite di cicli, il budget di token o il limite del contesto, non è stato possibile interrogare il modello (un errore del
  fornitore, il tuo limite sull'IA), oppure il server è stato riavviato. **Riprendi** continua dall'ultimo ciclo completo, vedi [Quando il server si ferma](#when-the-server-stops).
- **Failed:** si è guastato il componente stesso che gestisce l'esecuzione; il motivo dice che cosa è successo.

**Pausa** ha effetto tra un ciclo e l'altro: la richiesta al modello e le chiamate in corso terminano prima. Può volerci
molto (un modello lento, una generazione lunga), perciò c'è **Metti in pausa ora**: annulla la richiesta al modello, la cui risposta viene scartata, e la chiamata
in corso, risponde alle chiamate del ciclo non effettuate indicandole come tali, e l'esecuzione è *In pausa* in un attimo. Quello che sarebbe costata la richiesta scartata
è perso; riprendi come al solito. **Ferma** fa lo stesso: non aspetta la richiesta o la chiamata in corso, che vengono annullate, e l'esecuzione termina subito
(conservata o scartata, a tua scelta).

![La domanda quando un'esecuzione viene fermata](../images/agent-stop.png)

A un comando in corso viene detto di fermarsi, e un comando scritto per poter essere fermato (quelli che scrivono con un modello, cerca e sostituisci) termina subito e lascia quello che aveva
fatto fino a quel momento. Uno che non può essere fermato può ancora portare a termine il lavoro; in entrambi i casi all'agente viene detto che non si sa se la chiamata sia stata eseguita, e quando prosegue controlla lo stato con un comando di
lettura. I comandi dei sotto-agenti vengono annullati allo stesso modo quando l'esecuzione viene messa in pausa, fermata o riceve un messaggio da consegnare subito.

Mentre l'agente aspetta un posto libero presso il suo modello (vedi [Un modello, diversi agenti](#one-model-several-agents)) è *In esecuzione*; **Pausa** o **Ferma** pongono subito fine a quell'attesa.
<a id="the-console"></a>

## La console

**Console** apre una finestra sull'ultima esecuzione dell'agente, con otto schede: **Esegui**, **Esecuzioni**, **Spazio di lavoro**, **Checkpoint**, **Contesto**, **Copia del libro**, **Sotto-agenti** e **Diagnostica**.

![Un'esecuzione avviata nella console: l'agente chiede cosa fare](../images/agent-console-start.png)

**Esegui** mostra la *trascrizione*: quello che hai detto all'agente, quello che lui ha detto (entrambi come [Markdown](https://commonmark.org/help/), quindi elenchi, titoli ed enfasi compaiono come tali) e ogni comando o strumento sui file che ha chiamato, ripiegato su una sola riga con gli
argomenti (fai clic per vederli insieme al risultato, mostrato come testo semplice). Quando il modello invia il suo **ragionamento** (quello che ha pensato prima di rispondere), un blocco ripiegato *Ragionamento* lo mostra prima della risposta, ed è compreso anche nel file scaricato. Che tu ne riceva o no dipende dal modello e dal server: il modello deve comunicarlo, e la tua IA deve avere il ragionamento attivato. Mentre una richiesta è in corso, la console mostra ciò che il modello ha scritto fino a quel momento (il suo ragionamento, aperto perché tu possa seguirlo, e il suo testo) in un blocco contrassegnato *Elaborazione in corso...* alla fine della trascrizione, sopra i messaggi in attesa; quando il giro è finito, viene sostituito dai blocchi veri e propri. Finché è visibile, la console legge l'esecuzione due volte al secondo, altrimenti ogni due secondi. In questo modo viene mostrato solo l'agente stesso, non i suoi sotto-agenti, e ciò che il modello scrive dentro una chiamata (un file lungo, per esempio) compare solo a giro concluso. Ogni messaggio riporta a destra della prima riga l'ora in cui è stato scritto (l'ora del giorno, con la data se si trattava di un altro giorno; passaci sopra con il puntatore per vedere l'indicazione completa), così puoi capire quanto a lungo ha lavorato l'agente e quando si è fermato. Lo stato dell'esecuzione, il **contesto** (quanti token ha usato l'ultima richiesta rispetto al limite del modello, così vedi quanto è vicina una pausa), i giri e i token usati (e il budget di token, quando ce n'è
uno) restano sopra la trascrizione, e il riquadro per il tuo messaggio sotto, mentre la trascrizione scorre. Ciò che l'agente aspetta si trova nella trascrizione, nel punto in cui è stato scritto, in un fumetto a sé che rimane lì quando l'esecuzione prosegue:

![La console mentre l'agente lavora: un messaggio dell'autore attende in coda](../images/agent-console-run.png)

- una **Domanda dell'agente**, quando l'esecuzione è *In attesa di te*; scrivi la risposta nel riquadro e premi **Invia** (oppure **Ctrl+Enter**), e l'agente prosegue;
- un **Rapporto dell'agente**, quando ha chiamato `finish`.

![La domanda di un agente, con le risposte che suggerisce](../images/agent-console-question.png)

![Il rapporto dell'agente alla fine di una conversazione](../images/agent-console-report.png)

![La domanda di un agente, con le risposte che suggerisce](../images/agent-console-question.png)

![Il rapporto dell'agente alla fine di una conversazione](../images/agent-console-report.png)

La riga sopra la trascrizione mostra lo stato dell'esecuzione e i suoi numeri: i giri, la dimensione del contesto rispetto al suo massimo, il **Limite di risposta** (il numero massimo di token che il modello dell'agente può scrivere in una sola risposta; una chiamata che ne richiede di più viene troncata, perciò l'agente scrive i testi lunghi a pezzi) e il totale dei token. Quando l'agente ha fatto un piano (`update_plan`), vi compare un pulsante **Piano** con i passi completati sul totale (**Piano 2/5**); apre i passi in un riquadro a comparsa, ciascuno con un segno per *Fatto*, *In corso* o *Da fare*. Quando ha segnalato dei risultati (`report`), un pulsante **Risultati** con il loro numero (**Risultati 3**) li apre allo stesso modo, ciascuno con la sua gravità. I risultati vengono conservati insieme all'esecuzione, quindi li ritrovi dopo una pausa, un riavvio e quando consulti un'esecuzione più vecchia nella cronologia; il file Markdown di un'esecuzione (**Scarica**) li riporta in una sezione **Risultati**.

![Il piano dell'agente](../images/agent-console-plan.png)

![I risultati dell'agente](../images/agent-console-findings.png)

In una conversazione puoi scrivere anche mentre l'agente **lavora**. Il messaggio viene **messo in coda**: compare come un fumetto tratteggiato alla fine della trascrizione e l'agente
lo legge non appena termina il giro in cui si trova: la richiesta al modello già partita e le chiamate che ha fatto si concludono prima, e la richiesta successiva contiene già
il tuo messaggio (più messaggi in coda vengono inviati insieme come uno solo). Se non vuoi che aspetti nemmeno quello, premi il
piccolo pulsante **Invia ora** (il fulmine) sul fumetto: l'agente abbandona il giro in cui si trova (la richiesta al modello viene annullata, un comando che aspettava la tua approvazione
viene rifiutato, le chiamate non ancora fatte vengono segnate come saltate) e legge subito dopo il tuo messaggio. Il pulsante con il **cestino** accanto ritira il messaggio finché l'agente
non l'ha ancora letto (lo stesso vale per un comando in coda). I comandi già eseguiti restano eseguiti. I messaggi e i comandi in coda vengono conservati anche dopo un riavvio del server (vengono letti quando riprendi), mentre
un'esecuzione che non è una conversazione (avviata *immediatamente*) non accetta messaggi mentre lavora.
<a id="running-a-command-yourself"></a>

### Eseguire un comando da sé

Sotto la trascrizione c'è la riga di comando dell'applicazione (quella della scheda della storia: digita `/`, l'elenco e la guida del comando compaiono sopra di essa) con ciò che puoi eseguire sull'agente: `/compact`, `/clear-workspace` e i
[comandi che l'agente può richiamare](#allowed-commands) che si limitano a leggere o ad aggiungere dati (un comando che modifica o rimuove dati non viene proposto, perché chiederebbe la tua conferma
in una finestra del libro, che un'esecuzione non ha). Il comando lo esegui tu, non l'agente: a quest'ultimo viene comunicato, in un tuo messaggio, che l'hai eseguito e che cosa ha risposto
(e che ciò che aveva letto in precedenza potrebbe non essere più aggiornato, se il comando ha modificato la copia di lavoro), così non crede mai di aver fatto una chiamata che non ha fatto. Funziona come un messaggio:
dove l'esecuzione attende (*In attesa di te*) o è *In pausa* il comando viene eseguito subito e l'esecuzione resta com'è; dove una [conversazione](#the-console) è al lavoro viene
messo in coda, in un fumetto tratteggiato contrassegnato come *Comando*, ed eseguito alla fine del turno dell'agente, nel punto in cui l'agente si sarebbe messo in attesa (l'agente non prosegue per questo).
Il piccolo pulsante **Esegui ora** sul fumetto scarta il giro in cui si trova l'agente, esegue il comando e lascia che l'agente riprenda da lì. Un comando che richiede molto tempo
tiene occupata la casella: aspetta che finisca prima di scrivere all'agente.

![Un comando dell'autore nella console: /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** libera il contesto. All'agente viene chiesto di leggere tutto quello che è successo fin lì e di scrivere un riassunto (che cosa hai chiesto, che cosa è stato fatto, che cosa ha trovato,
le sue note e il suo piano, che cosa stava per fare); quel riassunto sostituisce tutto ciò che lo precede in quello che il modello legge. Nella trascrizione continui a vedere tutto,
e il riassunto come blocco ripiegato, **Riassunto del lavoro precedente**; anche l'esportazione lo conserva. Il testo dopo il comando, se c'è, indica su che cosa il riassunto deve insistere.
La richiesta è dell'agente stesso e i suoi token contano per l'esecuzione. La domanda che viene posta all'agente è il suo **Prompt di compattazione**: quello dell'agente, altrimenti il tuo
predefinito nelle [Impostazioni](account.md#templates), altrimenti quello dell'amministratore, altrimenti quello integrato. Se il contesto è già così pieno che la richiesta
non ci sta, i messaggi più vecchi ne vengono esclusi (il riassunto dice quanti). Fallo prima che il contesto sia pieno: la riga dell'utilizzo mostra quanto manca. Subito dopo la compattazione il contesto indicato è una stima di ciò che conterrà la richiesta successiva (il riassunto, il prompt di sistema e le definizioni degli strumenti); la prima risposta del modello dopo la compattazione la sostituisce con il numero reale.

**Il contesto si sta riempiendo.** Quando il contesto del modello supera il 75% del suo limite, l'agente riceve un avviso dopo ogni giro (un messaggio dell'esecuzione, che vedi nella
trascrizione): quanto è pieno, e che dovrebbe salvare in un file del suo spazio di lavoro ciò che non deve perdere, aggiornare il piano e chiamare `request_compaction`. Oltre il 90% l'avviso dice che l'esecuzione
si ferma quando il contesto è pieno. Se l'agente non compatta prima che il contesto superi la quota **Compact at** della sua definizione (90%, a meno che tu non indichi diversamente), lo fa l'esecuzione da sé: la stessa compattazione, il riassunto inizia con "compacted automatically" e l'agente non riceve anche l'avviso. Una compattazione che non riesce non cambia nulla, l'agente ne viene informato e l'esecuzione riprova solo alcuni giri più tardi. La compattazione richiesta dall'agente è la stessa che chiedi tu (il suo **Prompt di compattazione**, vedi [Creare e modificare un agente](#creating-and-editing-an-agent); i suoi token contano per l'esecuzione); se non riesce, nulla viene modificato e l'agente ne viene informato.
Per gli avvisi serve un limite di contesto: il più basso tra il limite dell'agente e quelli del suo modello.

**Una chiamata che il server del modello non è riuscito a leggere.** Quando un modello scrive un testo lungo dentro una chiamata, la sua risposta può interrompersi a metà del testo (si raggiunge il limite di *una singola risposta*, cioè i **reply tokens** del protocollo o i **max completion tokens** dell'AI, e se nessuno dei due è impostato si applica un valore predefinito del server, oppure il modello semplicemente si ferma; il contesto, per quanto pieno, è un limite diverso), e il server rifiuta la chiamata incompleta ("Failed to parse tool call arguments as JSON"). Ripetere la richiesta con la stessa conversazione porterebbe allo stesso errore, quindi l'esecuzione non si limita a mettersi in pausa: all'agente viene detto nella trascrizione che la sua ultima risposta non è stata utilizzabile e che non è stato fatto nulla, e di scrivere i testi lunghi in un file del suo spazio di lavoro in più passaggi brevi; poi la richiesta viene ripetuta, fino a tre volte di seguito. Se continua a non riuscire, l'esecuzione va in pausa e ciò che è stato detto all'agente resta nella trascrizione, così che un **Riprendi** ponga una domanda diversa da quella fallita. Lo stesso vale per un sotto-agente.

Una chiamata che è stata troncata ma è arrivata all'applicazione (il risultato della chiamata dice "not valid JSON ... cut off in the middle") resta nella trascrizione così come il modello l'ha scritta, perciò puoi leggerla, ma viene rimandata al modello con gli argomenti vuoti: altrimenti un server che rilegge le chiamate precedenti rifiuterebbe ogni richiesta successiva, e l'esecuzione non potrebbe proseguire senza riavvolgerla.

**Chiamate fuori controllo.** Un modello può entrare in un ciclo e scrivere la stessa chiamata centinaia di volte in una sola risposta; i risultati riempirebbero il contesto prima della richiesta successiva. L'esecuzione effettua al massimo 32 chiamate di una risposta, e la ripetizione di una chiamata che si limita a leggere (lo stesso strumento con gli stessi argomenti, nella stessa risposta) viene effettuata una volta sola. Le chiamate tralasciate non compaiono nella trascrizione, e l'agente riceve un avviso che lo dice.

**Girare in tondo.** Un modello può anche ripetersi per molte risposte: la stessa ricerca (elencare i file, elencare i lorebook...) con lo stesso risultato, giro dopo giro, senza arrivare da nessuna parte. L'esecuzione tiene d'occhio questo comportamento. Quando l'agente fa giri che si limitano a guardare, non cambiano nulla e sono uguali a giri precedenti (stesse chiamate, stessi risultati), al terzo gli viene detto che nulla è cambiato. Se continua, al quinto gli vengono tolti gli strumenti per una richiesta: deve rispondere in testo semplice che cosa stava facendo e che cosa lo blocca, e l'esecuzione **va in pausa** con quella risposta come ultimo messaggio, così vedi perché era bloccato invece di pagare altri cento giri. **Riprendi** (o un tuo messaggio) restituisce gli strumenti e fa ripartire il conteggio. Un giro in cui qualcosa è cambiato, o durante il quale dei sotto-agenti stanno lavorando, non viene contato. Un sotto-agente che si ripete viene fermato allo stesso modo, e ciò che ha detto è la sua risposta all'agente che l'ha avviato.

**`/clear-workspace [what to keep]`** elimina i file e tutte le cartelle dello [spazio di lavoro](#the-working-copy) dell'esecuzione (dopo la tua conferma, come con il pulsante dello spazio di lavoro). Indica
dopo il comando che cosa conservare, separando le voci con spazi: file, cartelle (con tutto il contenuto) o modelli come `*.md` o `chapters/*.md`, e un percorso che contiene spazi tra virgolette doppie
(`/clear-workspace /notes.md "/my drafts" *.png`). Le cartelle che contengono un file conservato restano. Se qualcosa di indicato non esiste, non viene eliminato nulla. `/AGENTS.md` e i checkpoint non fanno
parte dello spazio di lavoro e non vengono mai toccati. All'agente viene detto che cosa è stato eliminato e che cosa conservato. Nella trascrizione un comando eseguito da te è un fumetto con il comando e ciò che ha risposto.

Quando il modello dell'agente vede le immagini (vedi [Creare e modificare un agente](#creating-and-editing-an-agent)), accanto a **Invia** c'è **Allega immagine**: scegli un file PNG, JPEG, GIF o WebP, oppure incolla un'immagine dagli appunti
nella casella del messaggio (**Ctrl+V**), e questa resta in attesa sopra la casella (la crocetta la toglie) finché non invii. Un messaggio può avere fino a otto immagini; il testo può essere vuoto.
Le immagini vengono salvate nella cartella **uploads** dello spazio di lavoro (un nome già in uso riceve un numero: `map-2.png`), entro i limiti e secondo le regole dello spazio di lavoro,
e al modello vengono mostrate insieme al tuo messaggio. Eliminale nella scheda **Spazio di lavoro** quando non ti servono più.

I pulsanti in basso sono **Pausa**, **Riprendi** e **Interrompi**, che fanno quello che fanno nella tabella, e **Termina**, che chiude un'esecuzione in attesa di te (il suo lavoro è finito, *Fatto*).

La finestra controlla l'esecuzione ogni due secondi finché è aperta; **Aggiorna** lo fa subito. La scheda **Run** mostra l'ultima esecuzione che non è stata scartata, perciò un'esecuzione terminata o fallita si può ancora leggere lì finché l'agente non ne avvia una nuova; le esecuzioni più vecchie sono in **Esecuzioni**.

**Esecuzioni** è la cronologia dell'agente: tutte le esecuzioni che ha avuto, a partire dalla più recente, con data, stato, giri, token e risultato. Usa l'occhio per **aprire** un'esecuzione
nella scheda **Run** e rileggerne i passaggi e il resoconto (l'esecuzione che apri resta lì finché non ne apri un'altra), la freccia per
**scaricarne** la trascrizione come file Markdown (che cosa è stato detto e quando, ogni comando con i suoi argomenti e il risultato, il resoconto, le conversazioni dei sotto-agenti) e il cestino per **eliminarla**.
Un'esecuzione eliminata finisce nel [cestino](trash.md). Un'esecuzione in corso non si può eliminare: prima fermala. Nell'elenco ci sono anche le esecuzioni che hai fermato e **scartato**,
così puoi leggere che cosa hanno fatto o eliminarle; la scheda **Run** le mostra solo quando le apri.

![La scheda Esecuzioni](../images/agent-runs.png)

**Spazio di lavoro** mostra i file dell'agente: le sue note e i suoi resoconti, che conserva tra un'esecuzione e l'altra. Fai clic su una cartella per entrarci (**Su** torna indietro), fai clic su un
file di testo per leggerlo, usa le frecce per scaricare un file o il cestino per eliminarlo, e **Svuota** elimina tutto (le note superate possono fuorviare una nuova esecuzione).
**Nuova cartella** crea una cartella in quella aperta e **Carica file** vi inserisce un file dal tuo computer, così puoi consegnare all'agente
un incarico, una guida di stile o una bozza. Valgono le stesse regole dei file dell'agente: i nomi non possono contenere `\ < > : " | ? *`, un punto
o uno spazio finale, né essere troppo lunghi o troppo profondi; si applicano i limiti di dimensione e di numero dei file, e un file caricato deve essere di testo (UTF-8),
perché l'agente può leggere solo testo, un'immagine (PNG, JPEG, GIF o WebP, riconosciuta da ciò che il file contiene, non dal nome;
fino a 5 MB, e conta per il totale e per il numero dei file come qualsiasi file) o un file zip (fino a 10 MB, conservato così com'è; l'agente lo estrae, vedi [sotto](#unpacking-a-zip-file)). Un caricamento non sostituisce mai un file: elimina prima quello vecchio.
I file non si possono modificare mentre l'agente lavora: prima mettilo in pausa. Lo spazio di lavoro ha un limite di dimensione, di grandezza dei file e di numero dei file, che il tuo amministratore può impostare nei tuoi [permessi](administration/permissions.md#settings-of-a-permission); la riga
sotto la tabella indica quanto è usato. Il nome `AGENTS.md` al livello principale è riservato alle tue istruzioni, che l'agente vede lì (il file non si può scrivere né eliminare).

![La scheda Spazio di lavoro](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Estrarre un file zip

Carica un file zip nella scheda **Spazio di lavoro** (**Carica file**) quando l'agente deve lavorare su molti file insieme, per esempio i capitoli di
una bozza, e chiedigli di estrarlo: l'agente ha lo strumento `unzip_file`, che estrae `/uploads/draft.zip` nella nuova cartella
`/uploads/draft` (o in una cartella che gli viene indicata; la cartella non deve già esistere). L'estrazione è tutto o niente e un archivio non è mai considerato affidabile:

- Vengono conservati solo i file di testo (UTF-8), le immagini (PNG, JPEG, GIF, WebP) e i file zip. Le altre voci vengono escluse e nominate nella risposta
  all'agente. Un file zip contenuto nell'archivio viene salvato, ma non viene mai estratto da solo.
- I file devono rientrare in ciò che lo spazio di lavoro può ancora contenere (spazio, dimensione dei file, numero di file), altrimenti non viene estratto nulla.
- Un archivio con una voce che porta al di sopra della cartella (`../x`) o che inizia con `/` viene rifiutato per intero, e lo stesso vale per un archivio con lo stesso nome ripetuto due volte (anche
  se cambiano solo le maiuscole), con un nome che è sia un file sia una cartella, con più di 5 000 voci, oppure cifrato o danneggiato.
- Una zip bomb viene rifiutata: si tratta di un archivio che, una volta estratto, supera quello che lo spazio di lavoro può contenere, oppure supera di oltre 100 volte la propria dimensione.

<a id="sub-agents"></a>

## Sotto-agenti

Un agente può affidare un lavoro a un **sotto-agente**: un aiutante con una conversazione propria, che svolge un solo compito e risponde con un testo. Ha i comandi e i file dell'agente (o del modello su cui gira, vedi [più avanti](#models-for-sub-agents)) e lavora nella stessa copia di lavoro e nello stesso spazio di lavoro (ciò che modifica nel libro resta), ma non conosce la conversazione dell'agente, quindi l'agente deve dire tutto nel compito. Lo scopo è che quello che il sotto-agente legge e prova resti fuori dal contesto dell'agente: controllare un capitolo, verificare i nomi, abbozzare una parte.

Imposta **Numero massimo di sotto-agenti** nell'[agente](#creating-and-editing-an-agent) per stabilire quanti possono lavorare contemporaneamente. Zero (il valore predefinito) significa nessuno: all'agente non viene nemmeno detto che esistono.

- Con **uno**, l'agente avvia un sotto-agente e aspetta (è *in sosta*) finché il sotto-agente non ha finito; la chiamata restituisce la sua risposta.
- Con **più di uno**, l'avvio di un sotto-agente ritorna subito e l'agente può andare avanti, avviarne altri, controllarli (`agent_status`), aspettare una risposta (`await_agent`) o fermarne uno (`cancel_agent`). La chiamata che raggiunge il limite aspetta che uno di loro finisca e restituisce ciò che è terminato.

Regole valide in entrambi i casi:

- Un sotto-agente **legge l'intero spazio di lavoro ma scrive solo in una cartella propria**, `/tmp/sub1`, `/tmp/sub2`... (viene creata quando il sotto-agente parte, e ciò che un'esecuzione precedente aveva lasciato in una cartella con lo stesso nome viene cancellato). La sua risposta viene salvata lì come `result.md`, così, quando una risposta lunga viene mostrata troncata, l'agente la legge per intero da quel file. Trovi i file nella scheda **Spazio di lavoro**; occupano una parte della quota dello spazio di lavoro e restano finché non lo svuoti.
- Un sotto-agente gira sul modello principale dell'agente, a meno che l'agente non ne chieda un altro, vedi [Modelli per i sotto-agenti](#models-for-sub-agents).
- Un comando di un sotto-agente che modifica i dati segue l'impostazione **Comandi distruttivi** dell'agente: con *Chiedi prima* è la stessa [finestra](#asking-you) a chiedertelo, e quel sotto-agente aspetta la tua risposta (mettere in pausa l'esecuzione equivale a rifiutare).
- Un sotto-agente **non può avviare sotto-agenti**, concludere l'esecuzione, farti domande né creare checkpoint; termina rispondendo con un testo.
- Tutto rientra nell'**unico budget dell'esecuzione**: giri, token, limiti del modello. Un sotto-agente che raggiunge un limite fallisce e lo segnala; l'agente si imbatte poi nello stesso limite.
- Il numero di richieste che possono essere in viaggio verso il modello nello stesso momento è il valore di **Requests to the model at once** che ti ha assegnato il tuo amministratore (uno, se non è impostato): con uno, l'agente e il suo sotto-agente si alternano.
- Le chiamate che modificano il libro o lo spazio di lavoro vengono eseguite una alla volta, chiunque le faccia, quindi due sotto-agenti non scrivono mai nello stesso istante. Tuttavia, non dire a due di loro di modificare la stessa parte.
- **Mettere in pausa l'esecuzione mette in pausa anche i sotto-agenti.** Si fermano al successivo punto stabile (tra due richieste o due chiamate, oppure subito se la pausa è immediata) e ciò che hanno detto e fatto viene conservato con l'esecuzione, così **Riprendi** fa ripartire tutto da dove si trovava: i sotto-agenti continuano la loro conversazione, e una chiamata dell'agente che ne stava aspettando uno (`await_agent`, oppure `spawn_agent` con un limite di uno) riprende ad aspettare, come se nulla fosse successo. Un sotto-agente che aveva finito prima della pausa è ancora disponibile, se l'agente vuole chiedere informazioni su di lui. Interrompere un'esecuzione e conservarla ha lo stesso effetto; scartarla, ripristinare un checkpoint (il libro in cui lavoravano i sotto-agenti viene sostituito), oppure il fatto che l'agente concluda o ti faccia una domanda, li termina definitivamente. Un agente che chiude il proprio turno mentre dei sotto-agenti stanno ancora lavorando viene avvisato una volta; se lo fa di nuovo, questi vengono fermati.
- Le loro conversazioni non si trovano nella scheda **Esegui**. Le mostra la scheda **Sotto-agenti** della console: scegline uno in alto per leggere ciò che l'agente gli ha detto, ciò che ha risposto, i comandi che ha chiamato con i relativi risultati e come è finito (la risposta che ha dato, oppure perché è fallito o è stato annullato), negli stessi blocchi della trascrizione. La scheda segue l'esecuzione mentre lavora, e mostra anche i sotto-agenti di un'esecuzione precedente (scegli prima quell'esecuzione nella scheda **Esecuzioni**). Una chiamata `spawn_agent` nella scheda **Esegui** ha un pulsante **Sotto-agente** che ne apre la conversazione. Una conversazione su cui l'agente è tornato indietro (un riavvolgimento) è in grigio e contrassegnata come *dimenticato dall'agente*. Il **download** dell'esecuzione (nella scheda **Esecuzioni**) ha una sezione per ogni sotto-agente, con il suo compito, il suo stato e ogni messaggio e chiamata.

![La scheda Sotto-agenti](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modelli per i sotto-agenti

L'agente ha un solo **modello principale**, scelto nella parte alta della finestra di dialogo. In **Modelli per i sotto-agenti** puoi aggiungerne altri, per esempio un modello economico che si limita a leggere o uno dalla scrittura scorrevole che prepara le bozze. Ognuno ha un **ruolo** (il suo nome), una **descrizione** (quando usarlo: l'agente la legge per scegliere), la sua IA e il suo protocollo, un **limite di contesto** facoltativo e ciò che può usare:

![Un modello per i sotto-agenti](../images/agent-models.png)

- **Can use commands and tools.** Se è disattivata, un sotto-agente su questo modello risponde solo con del testo: non riceve né comandi né strumenti.
- **Limit the commands.** Se è disattivata, un sotto-agente su questo modello ha i comandi dell'agente. Se è attivata, ha solo quelli che spunti, e tra questi solo quelli consentiti all'agente (i comandi consentiti all'agente restano il limite massimo). Gli strumenti per i file non sono comandi, quindi ogni sotto-agente li ha. Il modello principale ha la stessa impostazione, per i sotto-agenti che girano su di esso (il pulsante **Modifica** della sua riga).

All'agente vengono comunicati i ruoli, le descrizioni e i comandi di ogni modello, e avvia un sotto-agente su uno di essi con il `profile` di `spawn_agent`; se lo omette, usa il proprio modello. La casella di controllo **I sotto-agenti possono usare il modello principale** (attivata per impostazione predefinita) permette di escludere quest'ultima scelta: l'agente deve allora indicare un altro modello e, se non ce ne sono, non riceve alcuno strumento per i sotto-agenti. Un sotto-agente ha i limiti del proprio modello (quanto può leggere e quanto può essere lunga la sua risposta), e la scheda **Sotto-agenti** e la diagnostica indicano su quale modello ha girato ciascuno.

<a id="one-model-several-agents"></a>

## Un solo modello, più agenti

Un server locale ha spesso un solo slot (una sola GPU): se gli chiedi due risposte insieme, entrambe procedono a rilento o vanno in timeout. L'impostazione **Connessioni** del [modello](inference-providers.md#general-settings) (1, a meno che tu non ne imposti di più) fa sì che tutte le richieste a quel modello si mettano in coda, nell'ordine in cui arrivano: le richieste dei tuoi agenti, quelle degli agenti di altri utenti e la tua scrittura nella finestra della storia. Un'esecuzione che aspetta resta *In esecuzione*, e **Pausa** o **Interrompi** mettono subito fine all'attesa. Tra una risposta del modello e l'altra un agente non occupa alcuna connessione, quindi la tua generazione può inserirsi nel frattempo.
<a id="when-you-are-not-there"></a>

## Quando non ci sei

Un agente che ha bisogno di te, che finisce o che fallisce lo segnala alle schermate aperte dell'applicazione (il contrassegno sulla scheda, un avviso). Quando non hai nessuna schermata aperta, può anche inviare un breve messaggio a un indirizzo che indichi in [Settings](account.md), se un amministratore ti ha dato il [permesso *Notifiche*](administration/permissions.md) (gli amministratori ce l'hanno) ("Message to a URL when an agent needs you"): il tuo topic **ntfy** (l'app ntfy sul telefono lo mostra subito), l'URL dei messaggi di **Gotify** o un webhook di **Discord**; scegli il **Formato** richiesto dal servizio. **Invia un messaggio di prova** lo prova con ciò che è scritto nei campi. Il messaggio nomina l'agente e dice, nella tua lingua, che cosa vuole ("waits for you", "finished", "asks for the approval of the command ...", "failed", "was paused: reason"). **Anche quando l'applicazione è aperta** lo invia in ogni caso.

È il server a chiamare l'indirizzo, quindi un amministratore può disattivare la funzione per tutti (Admin, *Agenti*), e vengono chiamati solo indirizzi su Internet, a meno che l'amministratore non abbia anche spuntato **Consenti indirizzi su questa macchina e nelle reti private** nel tuo permesso: per un ntfy o un Gotify sulla stessa macchina o sulla tua rete, chiedi di farlo. Il messaggio di prova segnala quando l'indirizzo viene rifiutato. Se l'indirizzo contiene un segreto, trattalo come una password: chiunque lo conosca può leggere ciò che viene inviato; il server non lo scrive mai nel suo log, i reindirizzamenti non vengono seguiti e vengono chiamati solo `http` e `https`.

<a id="asking-you"></a>

## Quando ti interpella

Quando l'agente ha bisogno di te, ne vieni informato ovunque ti trovi nell'app:

- un **numero sulla scheda Agenti** conta gli agenti che ti aspettano, e il pulsante **Console** di quell'agente è evidenziato;
- compare un **avviso** con un pulsante **Apri** che apre la console di quell'agente.

L'agente ha bisogno di te quando *ti chiede qualcosa o aspetta il tuo prossimo messaggio*, ti chiede di **approvare un comando**, *ha finito*, *ha fallito*, oppure
*si è messo in pausa da solo* (è stato raggiunto un limite, non è stato possibile interrogare il modello, il server è stato riavviato). Una pausa chiesta da te non conta.

Gli agenti lavorano mentre sei via, quindi tutto questo non dipende dal fatto che l'app sia aperta: il numero è lì quando accedi di nuovo, e ogni finestra del
browser che hai aperta riceve l'avviso. Aprire la console dell'agente lo cancella (le altre finestre si aggiornano).

Quando l'agente è impostato su **Chiedi prima** e vuole eseguire un comando che modifica o rimuove dati, l'esecuzione si ferma in *In attesa di approvazione* e
sopra la console compare una finestra con il comando e i suoi argomenti. **Approva** lo lascia eseguire, **Rifiuta** dice all'agente che hai detto di no, e lui prosegue.
Mettere in pausa o fermare l'esecuzione (o fermare il server) non vale come rifiuto: all'agente non viene detto nulla e, quando fai clic su **Riprendi**, la finestra ricompare per lo stesso comando. Il comando lavora comunque sulla [copia](#the-working-copy) del libro. Se la console è
chiusa, trovi la finestra non appena la apri.

![La finestra che chiede l'approvazione di un comando](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Quando il server si ferma

Fermare il server mette prima in pausa le esecuzioni al lavoro, come fa **Metti in pausa ora** (concede al server qualche secondo): la richiesta e la chiamata in corso vengono abbandonate, l'esecuzione è *In pausa* con il motivo "The server was stopped", e **Riprendi** la fa proseguire. Se invece il server viene terminato a forza o si blocca per un errore, all'avvio successivo mette in pausa le esecuzioni che trova al lavoro ("Interrupted by a restart of the server"). Tutto ciò che l'esecuzione ha fatto viene conservato: i turni salvati, la copia, lo spazio di lavoro e i messaggi e i comandi che avevi messo in coda. Va perso solo il turno non concluso. La ripresa gestisce la chiamata in cui si trovava l'esecuzione:

- Una chiamata che **non era iniziata** (aspettava la tua approvazione, o il suo turno dopo un'altra chiamata) viene fatta di nuovo, quindi un comando che richiede la tua approvazione te la chiede ancora. Anche una chiamata che legge soltanto viene rifatta.
- Una chiamata che **aveva iniziato a modificare qualcosa** può essere stata eseguita in parte: all'agente viene detto che il suo esito è sconosciuto, e lui lo verifica con uno strumento di lettura prima di ripeterla; le chiamate successive sono segnate come non eseguite.
- Un tuo comando che era in esecuzione quando il server si è fermato prosegue quando riprende l'esecuzione. `/compact` e `/clear-workspace` vengono eseguiti di nuovo; qualsiasi altro comando già iniziato **non** viene rieseguito (può essere stato eseguito in parte): l'agente ne viene informato e verifica. I messaggi e i comandi arrivati dopo vengono consegnati come al solito.
- Vengono conservati anche il piano dell'agente e i risultati dei suoi comandi (`list_command_results`, `@result`), così l'agente li ha dopo il riavvio.
- Le chiamate di un sotto-agente rimaste in sospeso sono trattate come quelle dell'agente: quelle non iniziate vengono fatte, quella iniziata gli viene riportata come "outcome unknown", e un sotto-agente che aspettava la tua approvazione la chiede di nuovo.
- Se il server viene **terminato a forza** (`kill -9`, un'interruzione di corrente) mentre un comando è in esecuzione, il comando si interrompe con lui; per ciò che ha fatto vale quanto descritto sopra.

<a id="the-working-copy"></a>

## La copia di lavoro

Ogni esecuzione lavora su una **copia del tuo libro** e dei suoi lorebook, che l'app crea all'avvio dell'esecuzione: i messaggi, i riassunti, i tag e le impostazioni
così come sono in quel momento, e il lorebook con i suoi sotto-lorebook. La copia è nascosta: non compare negli elenchi dei libri e dei lorebook. Qualunque cosa
faccia, l'agente la fa sulla copia; il tuo libro resta com'era.

Quando per l'agente è attiva l'opzione **Scrivi il libro con il modello dell'agente** (lo è per impostazione predefinita), la copia riceve anche il **modello dell'agente** (l'AI e il protocollo del suo profilo di modello principale) al posto dell'AI e del protocollo del tuo libro, ogni volta che l'esecuzione viene avviata o
ripresa. Così i comandi che scrivono con un modello (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, i riassunti) e i comandi delle estensioni che usano un modello (il Lore Generator, l'Arc Outline) usano il modello dell'agente anche quando il tuo libro è impostato su un altro, o su nessuno;
un `profile` indicato nella chiamata ha comunque la precedenza. Con l'opzione disattivata usano il modello del libro. Questa non è una modifica del tuo libro: la revisione non la elenca, e l'applicazione del risultato lascia invariati l'AI e il protocollo del libro.

La copia viene messa nella [cartella](books/folders.md) del tuo libro, così l'agente scrive con le impostazioni stabilite dalle cartelle (lingua,
modelli, punto di vista, tempo verbale, stile e prompt), come fa il libro. La copia non fa parte del contenuto della cartella: lì non viene
conteggiata, e il lavoro al suo interno non cambia il campo *Last modified* della cartella. La copia segue il libro se lo sposti mentre l'esecuzione è in pausa.
L'applicazione del risultato non sposta mai il tuo libro.

Un'esecuzione in pausa conserva la sua copia e torna a lavorarci quando la riprendi. Un'esecuzione che è in stato *Fatto*, o che hai fermato e conservato, la tiene finché non
[ne accetti il risultato o lo scarti](#reviewing-the-result). Quando l'esecuzione è in stato *Fallita*, ne scarti il risultato, oppure le sue modifiche vengono applicate, la copia viene eliminata definitivamente, e l'esecuzione successiva
ne crea una nuova dal libro così com'è in quel momento.
<a id="resuming-a-run"></a>

## Riprendere un'esecuzione

Un'esecuzione in pausa o conservata non blocca il tuo libro, quindi nel frattempo puoi modificarlo. Quando scegli **Riprendi**, la sua copia di lavoro si aggiorna con ciò che hai fatto:

- Ciò che hai cambiato tu e non l'agente (una parte, una voce del lorebook, un'impostazione, un tag...) entra nella copia. Entra anche una parte che hai aggiunto, e l'agente può continuare a partire da quella; ciò che hai eliminato viene eliminato dalla copia.
- Ciò che tu e l'agente avete cambiato entrambi in testi diversi **resta come ce l'ha l'agente**: nulla di quanto ha fatto l'agente va perso. È un [conflitto](#reviewing-the-result) che risolvi quando rivedi il risultato, con entrambi i testi davanti.
- Ciò che hai cambiato tu e l'agente ha eliminato resta eliminato, e ciò che hai eliminato tu e l'agente ha cambiato resta nella copia; la revisione mostra entrambi i casi.

Non serve alcun clic: la sincronizzazione fa parte della ripresa e richiede un momento (pochi secondi se hai cambiato centinaia di elementi). Lo stato della copia precedente viene salvato come [checkpoint](#checkpoints) automatico. Quando l'agente riparte, un messaggio gli dice che cosa è successo, indicando gli elementi con i nomi con cui li conosce ("While the run was paused the user changed the book..."), e può richiederlo di nuovo con `get_sync_report`.

**Un conflitto non sparisce da solo.** Ogni ripresa confronta di nuovo la copia con il libro, quindi il conflitto viene segnalato di nuovo, e l'agente ne viene informato di nuovo, ogni volta che riprendi, finché non lo risolvi: modificando il tuo lato del libro (con il testo dell'agente, o riportandolo com'era), oppure nella revisione.

**Una nota alla ripresa.** **Riprendi** apre una piccola finestra con un campo *Nota per l'agente (facoltativa)*. Quello che scrivi lì è la prima cosa che l'agente legge quando riparte, dopo il resoconto delle modifiche che hai fatto al libro. Serve per un cambio di direzione ("lascia stare il lorebook", "comincia dal capitolo 3") e, a differenza di un messaggio in una conversazione, funziona per ogni esecuzione, anche per una che non aspetta i tuoi messaggi. Lascialo vuoto per riprendere come prima.

![Ripresa di un'esecuzione con una nota](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Rivedere il risultato

Quando un'esecuzione è *Done* (o l'hai fermata con **Interrompi e conserva il risultato**), la riga dell'agente e la console hanno un pulsante **Rivedi le modifiche**. Apre una finestra con tutto ciò che l'agente ha cambiato, confrontato con il tuo libro **com'è adesso**, una riga per ogni modifica. Quando l'agente ha segnalato delle osservazioni, sono elencate sopra le modifiche (**Findings (3)**), così anche una verifica che non ha cambiato nulla ha comunque qualcosa da mostrare:

![Revisione del risultato di un'esecuzione](../images/agent-review.png)

- **Book:** il nome, la descrizione, la lingua, il punto di vista, il tempo verbale, lo stile, i modelli, il numero di versioni conservate per parte, i tag e i dati che un'estensione conserva nel libro (una scaletta dell'arco narrativo, il tracker dei personaggi).
- **Part:** una parte di cui l'agente ha cambiato il testo, le istruzioni, l'ambientazione della scena, il personaggio punto di vista, i personaggi presenti o il riassunto, una parte che ha scritto, una parte che ha eliminato. Le variabili che una generazione conserva con una parte (e i dati delle estensioni) vengono acquisite insieme a essa, come campo **Dati**.
- **Lorebook** ed **Entry:** un lorebook o una voce che l'agente ha creato, cambiato (anche spostato, rinominato, o con altri tag o altri sottolibri) o eliminato.
- **Annotation:** una [nota](books/annotations.md#annotations-and-agents) su un passaggio di una parte che l'agente ha creato, cambiato (la nota, il tipo, lo stato) o eliminato.

Spunta le righe che vuoi, poi **Applica le modifiche scelte**. I pulsanti sopra l'elenco spuntano **all** (tutte), **nessuno**, **only new parts** (il nuovo ramo scritto dall'agente e nient'altro), **only annotations** o tutto ciò che è **without conflicts**. Una riga che ne richiede un'altra (una parte nuova richiede la parte che la precede, se anche quella è nuova) la porta con sé quando la spunti, e perde quelle che la seguono quando togli la spunta. Fai clic su una riga per vederla a destra: il testo del tuo libro attuale e il testo che verrà scritto, **che puoi modificare** prima di applicare. Se non scrivi nulla, viene applicato il testo dell'agente.

Il tuo libro potrebbe essere cambiato da quando è iniziata l'esecuzione (puoi modificarlo non appena l'esecuzione non è in funzione). Ciò che hai cambiato solo tu non è nell'elenco e resta. Ciò che avete cambiato entrambi allo stesso modo non conta come modifica. Ciò che avete cambiato entrambi in testi **diversi** è un **conflitto**: parte senza spunta, e quando lo spunti il testo che vedi a destra sostituisce il testo del libro. **Usa quello del libro** mette nel riquadro il testo del libro (la riga allora non cambia nulla per quel campo), **Usa quello dell'agente** rimette quello dell'agente; oppure scrivi tu il risultato. Una riga che non può essere acquisita (la parte che la precede, o il lorebook in cui si trova, è stata eliminata dal tuo libro) lo segnala e non può essere spuntata.

![Un conflitto nella revisione](../images/agent-review-conflict.png)

Sotto i testi, **Differenze** mostra che cosa cambia **parola per parola**: ciò che è solo nel libro adesso è barrato in rosso, ciò che è solo nel testo da applicare è in verde (segue quello che scrivi nel riquadro). Per un conflitto mostra anche che cosa ha cambiato l'agente e che cosa hai cambiato tu da quando è iniziata l'esecuzione, ciascuno rispetto al libro com'era allora, così puoi vedere chi ha fatto cosa. Una riga in cui l'agente ha cambiato più di una cosa (una parte di cui sono cambiati il testo e l'ambientazione della scena, una voce con un nuovo contenuto e una nuova nota) ha una casella **Accetta questa modifica** accanto a ciascuna di esse: togli la spunta a una per applicare la riga senza di essa, e il libro mantiene il proprio valore di quel campo. La posizione di una parte nella storia va insieme alla parte e non ha una casella, e ciò che l'agente ha creato o eliminato viene accettato o lasciato per intero. **Mostra nella copia** (su una riga che l'agente ha creato o cambiato) apre la [copia del libro](#the-copy-of-the-book) su quella parte o voce, per leggerla al suo posto.

![Le differenze di un conflitto, parola per parola](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### I dati che le estensioni conservano (JSON)

Le estensioni conservano i propri dati in un libro, nelle sue parti, nei lorebook e nelle voci (lo schema di un arco narrativo, il tracker dei personaggi, le variabili di una generazione). Si tratta di JSON, e la revisione lo mostra **formattato e indentato** con il comando
**Unisci i dati JSON** accanto al testo che verrà applicato. I dati non vengono presi in blocco: ciò che ha cambiato solo l'agente viene preso dall'agente, ciò che ha cambiato solo il tuo libro resta, e ciò che hanno cambiato entrambi in **punti
diversi** viene ricomposto punto per punto. C'è un conflitto solo dove entrambi hanno cambiato lo **stesso** punto con valori diversi (l'ordine delle chiavi non conta); finché non decidi, lì viene usata la versione dell'agente.

**Unisci i dati JSON** apre una finestra con i dati delle tre versioni sovrapposti in forma di albero: *All'inizio dell'esecuzione*, *Ora nel libro*, l'*Agente* e il *Risultato*, ciascuno in una colonna, con un contrassegno che indica che cosa è cambiato
e dove (l'agente, il libro, entrambi, un conflitto). Vengono mostrati solo i punti cambiati (togli la spunta a **Solo ciò che è cambiato** per vederli tutti); un punto si apre solo quando lo apri tu, quindi un documento grande non è un problema.

![I dati di un'estensione sovrapposti](../images/agent-json-merge.png)

- Seleziona un punto e prendine i dati da una versione (**Usa quello dell'agente**, **Usa quello del libro**, **Usa quello dell'inizio dell'esecuzione**), **Escludi** (la chiave o l'elemento non compare nel risultato) oppure **Put together from
  inside** (decidono i punti al suo interno, ognuno per sé). Una chiave o un elemento presente in una sola versione si copia nel risultato prendendolo da quella versione. Prendere un intero oggetto o una lista da una versione prevale su ciò che hai scelto
  al suo interno, ma non per sempre: ricomponilo di nuovo dall'interno e le tue scelte tornano.
- Gli elementi di una **lista** non hanno un nome, quindi vengono abbinati in base a ciò che sono: prima quelli con gli stessi dati, poi quelli con lo stesso `uuid`, `id` o `name`, poi quelli che si somigliano di più, e ciò che avanza in ugual numero e
  dello stesso tipo viene considerato modificato. Quando l'abbinamento è sbagliato, usa **Dividi** per separare un elemento in quelli di ciascuna versione, oppure **Abbina a…** per unirlo a un altro elemento con cui il primo non ha versioni in comune.
- **Apri** (o un doppio clic) permette di lavorare su un solo punto: il percorso sopra l'albero ti riporta ai livelli superiori.
- La scheda **Testo** mostra come testo i dati del punto aperto: i dati dell'agente si possono **modificare**, gli altri solo leggere (il libro, l'inizio dell'esecuzione, il risultato), e **Mostra la differenza rispetto a** evidenzia le differenze parola
  per parola. Ciò che scrivi viene controllato come JSON quando torni all'albero, cambi ciò che è mostrato, apri un altro punto o accetti il risultato; se non è JSON valido resti dove sei e ti viene detto che cosa non va, senza che nulla venga
  cambiato. Un testo valido sostituisce i dati dell'agente in quel punto e tutto ciò che contiene viene confrontato di nuovo.
- **Ricomincia** dimentica ciò che hai deciso e scritto; **Accetta il risultato** consegna il risultato alla revisione, dove diventa il testo da applicare (la riga resta come l'hai lasciata finché la revisione è aperta).

Per un campo di questo tipo la revisione offre anche **Usa quello dell'agente** e **Usa quello del libro**, per prendere una delle due versioni così com'è, e **Ricomincia** per tornare ai dati ricomposti.

![I dati dello schema dell'arco nella revisione, con Unisci i dati JSON](../images/agent-review-json.png)

Un lorebook usato anche da altri libri è contrassegnato come **Condiviso**: la modifica va al lorebook stesso, quindi la ricevono anche gli altri libri. All'inizio non è selezionato.

L'applicazione avviene sul libro **direttamente**: le parti mantengono i loro indirizzi, gli altri libri mantengono i collegamenti a un lorebook, e ciò che l'agente ha eliminato finisce nel cestino. Prima viene fatta una **copia di backup del libro com'era**
(si trova tra i backup del libro, con i suoi lorebook), e le modifiche vengono apportate tutte insieme oppure nessuna. **Mostra il ramo su cui l'agente ha terminato** porta inoltre il libro sul ramo in cui si trovava l'agente, quando questo è
tra ciò che hai applicato. I riassunti delle parti modificate risultano superati, come dopo una modifica a mano; i riassunti scritti dall'agente vengono presi così come sono.

Quando le modifiche sono applicate l'esecuzione risulta *Applicata* e la sua copia e i suoi checkpoint vengono eliminati. **Scarta il risultato** butta via la copia e lascia il libro com'è. Finché non fai una delle due cose l'agente ha un'esecuzione non conclusa e
non può avviarne un'altra.

<a id="the-copy-of-the-book"></a>

### La copia del libro

La scheda **Copia del libro** mostra, in sola lettura, il libro su cui lavora l'agente: la **storia**, un ramo alla volta (scegli il ramo in alto; ogni parte con il suo numero, quale swipe è tra gli altri che seguono la stessa parte, il numero di parole, l'ambientazione della scena,
il punto di vista e, ripiegati, le istruzioni e il riassunto), e i **lorebook** con le loro voci (selezionane una per vederne contenuto, nota, tag e impostazioni). Non è una finestra sul tuo libro: non vi si può cambiare nulla, non viene fatto alcun backup
della copia e nessuna estensione vede un libro aperto. Viene letta quando apri la scheda e quando premi **Aggiorna**, anche mentre l'agente lavora, quindi mostra ciò che l'agente ha scritto fino a quel momento. È disponibile finché l'esecuzione ha la sua copia
(non dopo che il risultato è stato applicato o scartato).

![La scheda Copia del libro](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnostica

La scheda **Diagnostica** conta, a partire dalla trascrizione, ciò che l'esecuzione ha fatto, per capire che cosa serve a un agente dai suoi strumenti e dal suo prompt. Funziona con qualsiasi esecuzione, anche vecchia (sceglila prima in **Esecuzioni**), e viene elaborata quando apri la scheda e quando premi **Aggiorna**.

![La scheda Diagnostica](../images/agent-diagnostics.png)

- **Panoramica**: round e chiamate, quante chiamate sono fallite, il tempo del modello, delle chiamate e delle pause (un intervallo di 30 minuti o più tra due passi è una pausa, non lavoro), il contesto al suo picco e alla fine, i token, le compattazioni, i tuoi messaggi e gli avvisi che il runner ha dato all'agente (una chiamata illeggibile, troppe chiamate, un contesto pieno).
- **Strumenti**: per ogni strumento le chiamate, gli errori, i risultati che sono stati troncati, quante volte è stato l'unica chiamata di un round, i caratteri scritti dall'agente, quante chiamate hanno passato un testo come `@file:` o `@result`, quante hanno scritto per esteso un testo lungo (300 caratteri o più) e quante di queste lo hanno copiato da un risultato appena ricevuto dall'agente, i token dei risultati (approssimativi, ricavati dai caratteri), la quota sul totale dei risultati, il risultato più lungo e il tempo.
- **Che cosa hanno riportato le richieste**: registrato mentre l'esecuzione lavora, quindi disponibile solo per le esecuzioni fatte dopo l'aggiunta di questa funzione (un'esecuzione più vecchia dice che non ne ha): quanto le richieste hanno atteso la prima parola (il server che legge il prompt, quindi un tempo breve significa che la sua cache era calda), quanto tempo ci è voluto per scrivere le risposte e quanti token al secondo, quanta parte del prompt il server non ha riletto (la cache; la riportano llama.cpp e OpenAI), quanta parte delle risposte era ragionamento, perché le risposte sono terminate (`length` significa che il limite di una singola risposta l'ha troncata), le chiamate scritte dal modello che non sono state eseguite (ripetizioni, i limiti, le regole sui batch), il tempo che le richieste hanno atteso un posto, i riassunti scritti e quanto hanno richiesto, e gli stessi dati per ogni blocco di 25 round.
- **Che cosa ha scritto il modello**: i caratteri degli argomenti, del testo accanto alle chiamate e del ragionamento, in totale e per ogni blocco di 25 round con il tempo del modello, per vedere dove va il suo output e se a un certo punto ha smesso di usare `@file`. **Longest arguments** mostra l'inizio delle chiamate più grandi, con il percorso nel caso di uno strumento sui file.
- **Round persi in uno schema ricorrente**: lo stesso strumento chiamato un round dopo l'altro (tre o più volte), contrassegnato quando è stato preceduto subito da una ricerca; e le chiamate ripetute con gli stessi argomenti. Mostrano dove uno strumento che accetta molti elementi, o più chiamate in una sola risposta, farebbe risparmiare round.
- **Errori** con gli argomenti della prima chiamata che ha ricevuto ciascun messaggio (per vedere che cosa ha inviato il modello quando una chiamata è fallita), i **risultati più grandi**, i **round più lenti**, le **compattazioni** e i **sotto-agenti** con gli strumenti chiamati da ciascuno.

**Scarica** produce il report in Markdown, **Scarica JSON** in JSON, **Copia** mette il Markdown negli appunti. I tempi sono gli intervalli tra le righe memorizzate, quindi sono approssimativi: il tempo di una risposta comprende l'attesa di un posto libero presso il modello.
<a id="the-context"></a>

### Il contesto

La scheda **Contesto** mostra ciò che il modello legge con la sua **prossima richiesta**, scomposto, così puoi vedere dove finiscono i token e capire perché un agente si comporta in modo strano. Viene creata quando apri la scheda e quando premi **Aggiorna** (non mentre l'esecuzione lavora: conta i token di ogni parte).

- Tre grafici: i **tipi di parti** rispetto al limite del contesto (il prompt dell'agente, le tue istruzioni, le note del runner, le definizioni degli strumenti, il riassunto di una compattazione, i tuoi messaggi, le risposte dell'agente, i risultati delle sue chiamate e lo spazio libero), **ogni parte nell'ordine in cui viene inviata** (una barra per ciascuna, nel colore del suo tipo: uno strumento con una descrizione enorme o un risultato che riempie il contesto saltano all'occhio) e il **contesto a ogni risposta del modello**: una barra impilata di ciò che lo componeva (gli stessi tipi, stimati), la dimensione **riportata** dal modello come linea e il limite come linea tratteggiata. Dove la linea è sopra le barre, il modello ha contato più della stima (immagini, il formato del provider); una barra che scende indica una compattazione o un riavvolgimento.
- Una **tabella delle parti** con tipo, nome, token e quota del contesto. Scegli una riga per leggere **esattamente il testo che viene inviato al modello** per quella parte: una sezione del messaggio di sistema, la descrizione e i parametri di uno strumento, un messaggio, gli argomenti di una chiamata o il suo risultato.
- **Scarica** fornisce l'intero contesto come un unico file Markdown (il messaggio di sistema con le sue sezioni, ogni strumento con la sua descrizione e il suo schema, la conversazione messaggio per messaggio, ogni testo in un blocco di codice), **Copia** mette lo stesso testo negli appunti.

![La scheda Contesto](../images/agent-context.png)

Le dimensioni delle parti sono stime; il numero riportato dal modello è quello reale (la richiesta e la sua risposta). Nel grafico delle risposte il prompt, le istruzioni e gli strumenti sono quelli attuali (una risposta più vecchia potrebbe averne avuti altri, se li hai modificati), mentre la conversazione è quella di allora: un riassunto ha sostituito ciò che lo precedeva, e ciò che un riavvolgimento ha ripercorso è sparito dalle risposte successive (una compattazione a sua volta annullata da un riavvolgimento non viene ripristinata, perciò le barre successive sono un po' troppo piccole). Il messaggio di sistema e gli strumenti sono quelli che userebbe la prossima richiesta, quindi una modifica del prompt, delle istruzioni o dei comandi consentiti si vede subito. I messaggi sono la trascrizione così com'è salvata, senza ciò che aggiunge una ripresa (un «continua», le risposte alle chiamate lasciate in sospeso da un'interruzione). Il ragionamento non fa parte del contesto (non viene rimandato al modello) e le immagini compaiono con i loro nomi di file. Nemmeno ciò che una compattazione ha sostituito è nel contesto; la scheda **Run** e il download di **Esecuzioni** lo conservano ancora.

<a id="checkpoints"></a>

## Checkpoint

Un **checkpoint** è un punto di ripristino della copia di lavoro dell'esecuzione (le parti, i riassunti, i lorebook e i dati delle estensioni, con gli handle che l'agente ha ricevuto) e del
workspace dell'agente, in modo che un lavoro andato storto si possa annullare: l'agente torna indietro con `checkpoint_restore`, oppure lo fai tu nella scheda **Checkpoint** della console. Chi li crea:

- **Inizio dell'esecuzione**, creato quando l'esecuzione comincia. Non viene mai eliminato per far posto ad altri.
- **Automatico**, creato dall'esecuzione prima di un giro in cui l'agente chiama qualcosa che può modificare il libro o il workspace (un comando che non sia una semplice lettura, o uno strumento per i file che scrive), e solo se qualcosa
  è cambiato dall'ultimo checkpoint. Vengono conservati gli ultimi cinque; il più vecchio se ne va quando ne viene creato uno nuovo.
- **Creato apposta**, dall'agente con `checkpoint` (gli viene detto di crearne uno prima di un passaggio rischioso) o da te con **Salva un checkpoint**. Restano finché non vengono cancellati.

![La scheda Checkpoint](../images/agent-checkpoints.png)

Tutti i checkpoint di un'esecuzione condividono una **quota** che l'amministratore imposta nel [permesso](administration/permissions.md#settings-of-a-permission) (100 MB se il campo è vuoto). Una parte è riservata a quelli automatici, così che
l'agente non possa esaurirla tutta; un checkpoint creato apposta che non ci sta viene **rifiutato**, e nulla viene cancellato all'insaputa di chi l'ha richiesto. L'agente riceve allora l'elenco e cancella ciò che non gli serve
(non il checkpoint dell'inizio, e non il più recente); tu puoi cancellarne uno qualsiasi nella scheda. Ciascuno è un archivio (uno ZIP del libro in formato JSON, delle coppie e dei file del workspace) che puoi **scaricare**.

**Ripristina** ricrea la copia di lavoro a partire dal checkpoint: è una nuova copia, quella vecchia viene cancellata, il workspace è quello salvato (i file scritti dopo sono spariti) e gli handle dell'agente per gli elementi
che c'erano funzionano ancora. Lo stato precedente viene prima salvato come checkpoint automatico, se c'è spazio, così un ripristino si può annullare. Un ripristino richiede circa lo stesso tempo dell'avvio di un'esecuzione (mezzo minuto per un libro
di duemila parti). Puoi ripristinare mentre l'agente non lavora; l'agente ripristina da sé tra un giro e l'altro e gli viene detto che cosa è tornato. I checkpoint spariscono quando l'esecuzione rilascia la sua copia.

**Riavvolgi** è un ripristino che riporta indietro anche la *conversazione*. Un ripristino da solo lascia l'agente con il ricordo di un lavoro che non è più nel libro, quindi un'esecuzione che vuoi indirizzare altrove ha bisogno di un riavvolgimento: la copia di lavoro e il workspace tornano al checkpoint, i messaggi successivi al punto in cui il checkpoint è stato creato appaiono in grigio nella trascrizione (puoi ancora leggerli, e l'esportazione li contiene) e l'agente non li legge più, e un avviso dice all'agente che cosa è successo, così che rifaccia il lavoro se serve ancora. L'esecuzione deve essere in pausa o fermata (metti prima in pausa un agente che ti sta aspettando); dopo premi **Riprendi** e l'esecuzione prosegue dall'avviso. Si può riavvolgere a un checkpoint solo finché il suo punto nella conversazione ne fa ancora parte: dopo un riavvolgimento a un checkpoint precedente, quelli successivi (della conversazione annullata) possono solo essere ripristinati. Un checkpoint creato prima che esistesse il riavvolgimento non conosce il proprio punto e può solo essere ripristinato. Con il riavvolgimento viene annullato anche ciò che una compattazione ha fatto dopo il checkpoint; l'agente legge di nuovo i messaggi che la compattazione aveva sostituito.

**Tornare a un messaggio.** Non devi per forza scegliere un checkpoint: ogni messaggio che hai scritto all'agente ha sotto di sé un pulsante **Riavvolgi** nella trascrizione della scheda **Run**. Riporta la conversazione a prima di quel messaggio: l'agente dimentica il messaggio e tutto ciò che segue, e la copia di lavoro e il workspace tornano al checkpoint più recente creato prima di esso (il runner ne crea uno prima di ogni giro che modifica qualcosa, quindi di solito si trova proprio al messaggio). Lo stato di un'esecuzione è noto solo nei suoi checkpoint, perciò quando il più vicino è più vecchio del messaggio vengono dimenticati anche i messaggi tra quel checkpoint e il tuo; la conferma indica di quale checkpoint si tratta e quanti messaggi se ne vanno. I messaggi dimenticati restano nella trascrizione, in grigio. Il pulsante funziona mentre l'agente ti sta aspettando (viene messo in pausa per l'occasione), è in pausa, oppure è stato fermato e conservato; mentre l'agente lavora è disabilitato. Dopo premi **Riprendi** sull'esecuzione, che prosegue dall'avviso.
<a id="creating-and-editing-an-agent"></a>

## Creare e modificare un agente

**Nuovo agente** apre la stessa finestra di **Modifica**:

![La finestra di un nuovo agente](../images/agent-dialog.png)

| Campo | |
|---|---|
| **Nome** | Obbligatorio. |
| **Attivata** | Un agente disattivato non può essere avviato; le sue esecuzioni già esistenti non vengono toccate. |
| **Libro** | Il libro su cui lavora l'agente, obbligatorio. Vengono proposti solo i libri che non hanno un agente, e il libro di un agente non si può cambiare in seguito. Un [agente per il lorebook](#lorebook-agents) ha qui invece **Lorebook**, con le stesse regole. |
| **Modello**, **Protocolli** | Il modello e il protocollo con cui l'agente comunica. Entrambi, o nessuno; un agente senza di essi non può essere avviato. |
| **Scrivi il libro con il modello dell'agente** | Attivo (predefinito): i comandi che fanno scrivere qualcosa a un modello (il turno successivo, gli swipe, i riassunti e i comandi delle estensioni, come il Lore Generator e l'Arc Outline) usano il modello qui sopra, qualunque modello abbia il tuo libro. Disattivato: usano il modello del tuo libro (un comando di un'estensione ripiega sul tuo modello predefinito delle [Settings](account.md) quando il libro non ne ha uno). È così che si combinano i modelli: uno potente che ragiona e uno più economico o più scorrevole che scrive. Un comando può comunque indicare un altro profilo di modello dell'agente. |
| **Chiamate in una risposta** | Quante delle chiamate che l'agente scrive in una risposta vengono eseguite. *Tutti insieme, ignora le regole dei batch*: tutte le chiamate (l'opzione più veloce). *Insieme, i comandi contrassegnati Da solo vengono eseguiti da soli* (predefinito): le chiamate vengono eseguite insieme, ma un comando la cui colonna **Batch** riporta *Da solo*, come uno che effettua una chiamata a un modello, viene eseguito in una risposta a sé, e l'agente ne viene informato. *Una chiamata per risposta*: viene eseguita solo la prima chiamata e l'agente scrive la successiva dopo aver letto il risultato; è più lento (ogni chiamata è un turno a sé, con il ragionamento del modello) ma può reagire a ogni risultato. Un **errore chiude sempre la risposta**, in ogni modalità: le chiamate successive a quella fallita non vengono eseguite (ricevono come risposta che non sono state eseguite perché una chiamata precedente è fallita) e l'agente legge prima l'errore. |
| **Il modello vede le immagini** | Spuntalo quando il modello accetta immagini (l'API del modello non lo dice, quindi lo indichi tu). L'agente ha allora `view_image` e tu puoi allegare immagini ai tuoi messaggi; senza questa opzione non riceve mai un'immagine. |
| **Lingua** | La lingua di tutto ciò che l'agente legge: le descrizioni dei suoi comandi, i loro risultati e i loro errori, e i testi incorporati dell'esecuzione (il suo prompt di sistema predefinito, gli avvisi dell'esecuzione, il prompt di compattazione) quando esistono in quella lingua (inglese, giapponese, cinese); la [lingua dei prompt](account.md#prompt-language) delle tue impostazioni non si applica agli agenti. L'inglese è l'impostazione predefinita e la scelta più sicura, perché i comandi e i loro parametri sono in inglese qualunque sia la lingua (le descrizioni in un'altra lingua mescolano le due), e i modelli, soprattutto quelli piccoli, usano gli strumenti in modo più affidabile così. L'elenco contiene le lingue installate nell'applicazione (un'estensione può aggiungerne una, come la localizzazione cinese). Non ha **niente a che fare con la lingua del libro**: all'agente viene detto di scrivere il testo del libro nella lingua del libro, che può leggere con `get-book-info`. Un'esecuzione mantiene la lingua con cui è stata avviata; una modifica vale per l'esecuzione successiva. |
| **Comandi distruttivi** | Che cosa succede quando l'agente vuole un comando che modifica o rimuove dati: *Eseguili*, *Chiedi prima* (una [finestra](#asking-you) ti chiede di approvarlo) o *Rifiutali*. |
| **Numero massimo di turni**, **Budget di token di un'esecuzione**, **Context limit** | Limiti facoltativi di una singola esecuzione. Il limite assegnato dal tuo amministratore si applica in ogni caso. |
| **Numero massimo di sotto-agenti** | Quanti [sotto-agenti](#sub-agents) l'agente può avere al lavoro contemporaneamente, da 0 a 10. Vuoto o zero significa nessuno. |
| **Modelli per i sotto-agenti** | I [modelli](#models-for-sub-agents) su cui può essere eseguito un sotto-agente, e se può essere eseguito su quello principale. |
| **Compact at (% of context)** | Quando il contesto del modello supera questa quota del suo limite e l'agente non ha [compattato il proprio lavoro](#running-a-command-yourself) da sé, lo fa l'esecuzione: l'agente scrive il riassunto del lavoro precedente, che lo sostituisce. Vuoto vale 90, zero significa mai (l'esecuzione allora si ferma quando il contesto è pieno), altrimenti da 50 a 99. |
| **Prompt di sistema** | Che cosa l'agente è chiamato a essere. Lascialo vuoto e l'agente segue quello predefinito (il tuo, dalle [Settings](account.md#templates), altrimenti quello del tuo amministratore, altrimenti quello incorporato), mostrato in grigio. L'icona informativa offre **Inserisci il template predefinito**, che compila il campo con il testo predefinito perché tu possa modificarne una copia; svuota di nuovo il campo per tornare a seguire il predefinito. |
| **Prompt di compattazione** | Che cosa viene chiesto all'agente quando lo [`/compact`](#running-a-command-yourself): di scrivere il riassunto che sostituisce il lavoro precedente. Vuoto segue quello predefinito, come il prompt di sistema, con la stessa icona informativa. |
| **Istruzioni (agents.md)** | Le tue istruzioni per l'agente, aggiunte al suo prompt in ogni esecuzione. L'agente può leggerle, mai modificarle. Se vuoto, segue il tuo testo predefinito dalle [Settings](account.md#templates), se ne hai uno (è mostrato in grigio), altrimenti non ci sono istruzioni. L'icona informativa offre **Inserisci il template predefinito**, che compila il campo con il tuo testo predefinito perché tu possa modificarne una copia. Sotto, una riga indica quanto pesano il prompt, le istruzioni e i comandi spuntati in **ogni richiesta**, in token (una stima, a cui si aggiungono gli strumenti per i file e per l'esecuzione e le note del runner). |
| **Comandi consentiti** | Vedi sotto. |

![I prompt dell'agente e i suggerimenti del template predefinito](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Comandi consentiti

All'agente vengono offerti solo i comandi che spunti. La tabella elenca ogni comando con il suo effetto (*Distruttivo* modifica o rimuove
dati, *Non distruttivo* si limita a leggere o aggiungere). La casella **Selezione** ne spunta molti in una volta: **Tutti**, **Nessuno** o **Tutti quelli non distruttivi**
(il valore predefinito per un nuovo agente), oppure un ruolo; se spunti tu stesso un comando, la selezione diventa *Personalizzato*. Il campo **Cerca comandi** sopra la tabella mostra solo i comandi che contengono tutte le parole che digiti (in qualsiasi ordine, nel nome o nella descrizione); la selezione si applica comunque a tutti i comandi, anche a quelli nascosti. I comandi portati da un'estensione restano consentiti
quando l'estensione non è caricata, semplicemente non li vedi. La colonna **Batch** indica se il comando viene usato *Insieme* ad altre chiamate in una risposta o *Da solo* (un comando che effettua una chiamata a un modello, come `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` o la compattazione, va da solo; vedi **Chiamate in una risposta** più sotto). Tutte le colonne si possono ridimensionare. La colonna **Token** indica quanto la definizione del comando (nome, descrizione e parametri) aggiunge a ogni richiesta dell'agente, e
la riga sotto le istruzioni somma quelli spuntati: l'intero insieme è di circa 20 000 token, quindi una selezione più ridotta (un ruolo) lascia più spazio nel contesto per il lavoro.

![I comandi consentiti, con i ruoli della casella Selezione](../images/agent-commands.png)

I ruoli sono insiemi di comandi per un compito. Tutti possono leggere il libro e i lorebook (ogni comando che si limita a leggere, compresi quelli delle estensioni), e nessuno può rimuovere dati:

| Ruolo | Oltre a leggere |
|---|---|
| **Auditor** | Niente: controlli di continuità, verifiche di nomi e termini, report. |
| **Custode del lore** | Crea e aggiorna le voci del lorebook e i lorebook, i loro tag e i sotto-lorebook. |
| **Editor** | Modifica le parti e vi aggiunge testo, ne imposta i campi, tiene aggiornati i riassunti (li fa anche riscrivere dal modello) e le informazioni e i tag del libro. |
| **Redattore** | Aggiunge parti e diramazioni, modifica e aggiunge testo, lascia che il modello scriva il turno successivo (`/next`, `/swipe`), tiene aggiornati i riassunti, crea e aggiorna le voci del lorebook per ciò che inventa. |

Ogni comando spuntato aggiunge la sua definizione a ogni richiesta, quindi un ruolo è anche il modo più economico per ottenere un prompt piccolo per un modello debole.
<a id="on-a-phone"></a>

## Sul telefono

Il layout per telefono ha una scheda **Agenti** nel cassetto, per gli utenti che possono usare gli agenti, con accanto al nome il numero degli agenti che hanno bisogno di te. Ogni agente è una scheda con il suo nome, il suo stato e i pulsanti della tabella (vanno a capo su più righe). Le finestre - la console, la revisione, le impostazioni dell'agente - occupano tutto lo schermo, e la revisione mostra la tabella sopra il dettaglio dell'elemento. Tutto funziona come sul computer, solo più in piccolo. La console è disposta a misura di pollice:

![La scheda Agenti su un telefono](../images/phone-agents.png)

![La console su un telefono](../images/phone-agent-console.png)

![La scheda Agenti su un telefono](../images/phone-agents.png)

![La console su un telefono](../images/phone-agent-console.png)

- **Le schede sono icone** (esecuzione, esecuzioni, area di lavoro, punti di ripristino, contesto, copia del libro, sotto-agenti, diagnostica); il titolo della finestra indica quella aperta.
- **Pause, Pause now, Resume, Finish e Stop sono pulsanti a icona in basso, e sono mostrati solo quelli che si possono usare in quel momento**; **Review changes** mantiene il testo, perché è ciò che un'esecuzione terminata aspetta. **Refresh** e **Close** sono icone nell'intestazione.
- **La casella del messaggio è di una sola riga**, con accanto le icone **Invia** e **Allega immagine**. La **riga di comando** (l'icona del terminale) resta nascosta finché non la apri, così la tastiera non copre inutilmente la trascrizione. I messaggi della trascrizione usano tutta la larghezza.
- **Le tabelle sono elenchi di schede**: un'esecuzione, un punto di ripristino, un comando delle impostazioni dell'agente, un elemento della revisione mostrano ciascuno il nome e lo stato, con sotto i dettagli e più in basso i pulsanti, al posto delle colonne. I file dell'area di lavoro mostrano la dimensione sotto il nome, e la barra degli strumenti dell'area di lavoro è fatta di icone. La tabella del contesto mantiene numero, nome e token; il tipo e la quota di una parte si trovano sotto il testo della parte che scegli.

- **La barra superiore mostra chi ti aspetta.** Mentre il cassetto è chiuso, un numero rosso nella barra superiore (accanto al titolo della parte aperta) conta gli agenti che hanno bisogno di te, come fa il contrassegno sulla scheda **Agenti** nel cassetto; toccalo per andare alla scheda **Agenti**. È nascosto quando nessuno aspetta, mentre il cassetto è aperto e nella scheda Agenti stessa.
- **Passa da una parte all'altra scorrendo.** Uno scorrimento laterale sul contenuto porta alla parte successiva del cassetto (scorrendo verso sinistra) o a quella precedente (verso destra). Non fa nulla con il cassetto aperto o mentre l'applicazione blocca la navigazione, e un tocco che inizia in un campo di testo, in una tabella o in qualsiasi cosa scorra di lato viene lasciato a quell'elemento.

Per lavorare a lungo con la trascrizione o la revisione è comunque più comodo uno schermo più grande.

<a id="cloning"></a>

## Clonazione

**Clone** chiede un nome e un libro che non abbia un agente (un lorebook che non ne abbia, per un agente dei lorebook), e copia la definizione
dell'agente e i suoi file (non le sue esecuzioni) in un nuovo agente di quel libro. Puoi avere tanti agenti, cloni compresi, quanti ne consente il tuo amministratore (cinque, a meno che non imposti un altro numero);
raggiunto il limite, **Nuovo agente** e **Clone** sono disattivati e ne spiegano il motivo.

![Clonazione di un agente](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Agenti dei lorebook

Un **agente dei lorebook** lavora su uno dei tuoi lorebook e sui suoi sotto-lorebook, non su un libro: riordina il lore, unisce le voci sullo
stesso argomento, divide quelle che mescolano argomenti, completa ciò che manca a partire da quello che gli dici, copia un lorebook per avviare una variante, e così
via. Lo crei e lo esegui nella scheda **Agenti dei lorebook**, e tutto il resto è come per un agente di un libro: l'esecuzione, la
[console](#the-console), i [punti di ripristino](#checkpoints), la [revisione](#reviewing-the-result) e il [blocco](#the-book-is-locked).

- **Il suo lorebook.** Un lorebook ha al massimo un agente, e il lorebook di un agente non si può cambiare in seguito. Può essere il lorebook di un libro,
  un suo sotto-lorebook o un lorebook che nessun libro usa; l'agente lavora su di esso e su tutti i suoi sotto-lorebook. Un agente di un libro che usa
  il lorebook e l'agente dei lorebook non possono essere in esecuzione contemporaneamente: il secondo viene rifiutato finché il primo lo tiene bloccato.
- **La sua copia.** L'esecuzione lavora su una copia nascosta del lorebook e dei suoi sotto-lorebook. Non contiene alcuna storia: la scheda
  **Copia del lorebook** della console mostra solo i lorebook.
- **I suoi comandi.** Gli vengono offerti solo i comandi dei lorebook: elencare, leggere, cercare, creare, aggiornare, spostare, copiare,
  unire ed eliminare voci e lorebook, i loro tag e sotto-lorebook, e i comandi delle estensioni relativi ai lorebook (come quelli del
  Lore Generator). L'elenco dei **Comandi consentiti** nella sua finestra contiene solo questi.
- **Il suo prompt.** Un prompt di sistema vuoto segue un prompt integrato scritto per i lorebook (i prompt predefiniti delle tue impostazioni e
  dell'amministratore sono per gli agenti dei libri, quindi non si applicano); non si applicano nemmeno le tue istruzioni predefinite. Scrive le voci nella
  lingua delle voci già presenti.
- **Acquisire il risultato.** La revisione elenca i lorebook e le voci che ha modificato, aggiunto ed eliminato, e tu acquisisci ciò che
  vuoi nel lorebook. Non viene fatto alcun backup di un libro: una voce o un lorebook eliminati finiscono nel cestino.
- **Eliminando il lorebook** si elimina anche il suo agente.

<a id="content-ratings"></a>

## Classificazione dei contenuti

Un agente riceve solo il lore che ogni modello con cui può dialogare ha il permesso di ricevere: i suoi modelli (quello principale e quelli dei
suoi [sotto-agenti](#sub-agents)), e il modello del libro quando non ne usa uno proprio. Decide il
**Limite di classificazione dei contenuti** più restrittivo tra questi (vedi [Classificazione dei contenuti](lorebooks/lorebooks.md#content-ratings)). I
lorebook classificati al di sopra restano nella copia di lavoro così come sono, ma l'agente non li vede: non può elencarli, leggerli,
cercarli, modificarli o eliminarli, e la revisione non mostra alcuna loro modifica. Un agente i cui modelli non hanno limiti vede
tutto.

Lo stesso vale per le voci e le [sezioni](lorebooks/entries.md#sections) classificate al di sopra del limite: l'agente legge e
modifica solo le sezioni che vede (`set-lore-section`, `rename-lore-section`, `delete-lore-section`; con una sola sezione
visibile anche `update-lore-entry`), le altre restano come sono, e non può eliminare una voce che ha sezioni che non
vede. Quando acquisisci le modifiche, ogni sezione di una voce modificata è un campo a sé (il suo testo e la sua
classificazione), quindi puoi prendere alcune sezioni e lasciare le altre.

<a id="lore-notes-of-an-imported-book"></a>

## Note sul lore di un libro importato

Dopo che hai [importato](books/story-editor.md#after-an-import) un manoscritto, l'applicazione propone un agente che raccoglie il lore del libro:
**Take lore notes with an agent...** (la stessa voce si trova nel menu delle impostazioni ⚙ di una storia, **Analisi**). Prima chiede conferma:

![La domanda prima che l'agente parta](../images/lore-notes-confirm.png)

Poi crea un agente
chiamato **Lore notes** per il libro, con il modello e il protocollo del libro, e lo avvia (si apre la sua console).

- Legge la storia dalla prima parte all'ultima, poche parti alla volta, e tiene i suoi appunti nei file della sua area di lavoro
  (personaggi, luoghi, cose, termini) in modo da poter continuare dopo una pausa. I riassunti lo aiutano a orientarsi, le parti sono la sua fonte.
- Scrive poi nel lorebook del libro una voce per ogni personaggio, luogo, cosa, gruppo o termine (se il libro non ne ha uno, viene creato
  un lorebook per il libro), usando come filtro i nomi usati dalla storia, nella lingua del libro. Aggiunge fatti a una voce esistente e non
  scrive due volte la stessa cosa.
- Può leggere la storia e i lorebook e scrivere voci; non può modificare la storia e non può eliminare nulla.

È un agente come qualsiasi altro: il libro è [bloccato](#the-book-is-locked) mentre lavora, lavora su una [copia](#the-working-copy), e ciò
che ha scritto diventa tuo solo dopo che l'hai [rivisto](#reviewing-the-result) e acquisito. Leggi le voci prima di farlo: sa solo quello che
dice il testo, e un libro lungo costa molte richieste. Le istruzioni sono quelle dell'agente (**Modifica** le mostra, e puoi cambiarle prima di avviarlo di nuovo).
L'operazione viene rifiutata quando non puoi usare gli agenti, quando il libro non ha un modello e quando il libro ha già un agente (un libro ne ha uno).
<a id="the-book-is-locked"></a>

## Il libro è bloccato

Mentre un'esecuzione di un agente lavora o ti sta aspettando, **il suo libro è bloccato**: puoi leggerlo, ma nulla lo modifica, così l'agente non
lavora mai su un testo che gli si muove sotto i piedi. L'elenco dei libri non apre un libro bloccato, ti dice quale agente lo tiene occupato, e
generazione, modifica, ricerca e sostituzione, riassunti ed eliminazione del libro vengono rifiutati. Usa **Pausa** o **Interrompi** sull'esecuzione per modificare di nuovo il libro;
un'esecuzione in pausa, interrotta o conclusa non lo blocca.

![Un libro su cui lavora un agente nell'elenco dei libri](../images/agent-locked-book.png)

I **lorebook del libro** sono bloccati insieme a esso: il lorebook usato dal libro e i suoi sotto-lorebook. Nella scheda Lorebooks un lorebook di questo tipo è
mostrato come su un telefono, come testo semplice e senza alcuna possibilità di modifica, con una nota che dice quale agente lo tiene occupato; **Aggiorna** lo mostra di nuovo
modificabile dopo che hai messo in pausa o interrotto l'esecuzione. Gli altri lorebook non sono interessati. Un'esecuzione di un [agente dei lorebook](#lorebook-agents) blocca allo stesso modo il proprio lorebook e i relativi sotto-lorebook.

<a id="agents-and-folders"></a>

### Agenti e cartelle

Un libro in una [cartella](books/folders.md) su cui lavora un agente mantiene il suo posto e le sue impostazioni: spostare o eliminare una cartella che lo contiene, così come
modificare un'impostazione che tale cartella trasmette (lingua, modelli, punto di vista, tempo verbale, stile, prompt), viene rifiutato indicando il nome del libro
e dell'agente. Rinominare una cartella, o cambiarne la descrizione, non viene rifiutato. Un'esecuzione in pausa, interrotta o conclusa lascia la presa.

![Il lorebook di un libro su cui lavora un agente](../images/agent-locked-lorebook.png)
