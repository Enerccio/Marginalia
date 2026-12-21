---
label: Editor della storia
order: 90
---

# Editor della storia

La scheda **Storia** di un libro è il luogo in cui si scrive. Mostra le parti del [ramo attivo](branches-and-story-tree.md)
dall'inizio alla fine.

![L'editor della storia](../../images/hero-story-editor.png)

Questa pagina descrive il layout per desktop. Su un telefono la storia occupa una sola colonna e la struttura si trova in un pannello laterale, vedi
[Usare Marginalia su un telefono](../phone.md#the-story).

| Area | |
|---|---|
| **Struttura** (a sinistra) | Una voce per ogni parte, `#1`, `#2`... con l'ID della parte nel database. Clicca una voce per scorrere fino alla parte (se non è ancora caricata, vengono caricate prima le parti che la precedono). L'intestazione indica quante parti ha il ramo. Una parte che ha un [riassunto](summaries.md) ha una piccola icona di documento dopo la sua voce. L'estensione [Chapter Marker](../extensions/chapter-marker.md) mostra qui i titoli dei capitoli. |
| **Lorebook** (a sinistra, accanto a Struttura) | Uno sguardo al lore del libro, con un campo di ricerca e la modifica rapida del testo di una voce, vedi [La scheda Lorebook](#the-lorebook-tab). |
| **Annotazioni** (a sinistra, accanto a Struttura) | Le [note](annotations.md) sui passaggi della storia, per l'intero libro. |
| **Pianificatore** (a sinistra, accanto a Struttura) | Le scene che prevedi di scrivere, un elenco che compili a mano, vedi [La scheda Pianificatore](#the-planner-tab). |
| **Storia** (al centro) | Il testo di ogni parte, con il suo menu (☰) e i suoi metadati sulla destra, e sotto la barra inferiore. |
| **Barra inferiore** | Il pulsante **Riassunti** (icona a elenco) e il menu delle impostazioni (⚙) a sinistra, la riga di comando e il pulsante **+** a destra. |

Così appare un libro nuovo. Tutte queste schede si possono disporre come preferisci, compresa la storia, vedi
[Disporre le schede](#arranging-the-tabs). Il divisore tra la barra laterale e la storia si può trascinare, e Marginalia
ricorda dove l'hai lasciato (viene salvato con il libro) e lo ripristina quando riapri il libro.

La storia si apre sempre in fondo, alla parte più recente. Un libro lungo non viene disegnato tutto in una volta: vengono caricate
solo le ultime parti, e quelle precedenti vengono aggiunte sopra man mano che scorri verso l'alto, senza spostare la parte che stai leggendo. Le parti
all'estremità opposta vengono scartate di nuovo, così non restano caricate più parti di quante indica l'impostazione **Parti caricate insieme nella storia** del tuo
[account](../account.md) (se è vuota, vengono caricate tutte). Se scorri più velocemente di quanto arrivino le parti, un indicatore *Loading
earlier parts* (o *later parts*) sul bordo segnala che ce ne sono altre. Cliccando una parte nella struttura, o trovandone una
con la ricerca, vengono caricate le parti intorno ad essa, e iniziando una nuova parte si torna alla fine della storia.

<a id="searching-the-story"></a>

### Cercare nella storia

Sopra la struttura c'è un campo di ricerca per il testo del **ramo in cui ti trovi** (la ricerca dell'albero della storia
cerca in tutti i rami). Poiché un libro lungo non viene caricato tutto insieme, la ricerca del browser (Ctrl+F) non può trovare
il testo nelle parti non caricate; questa invece può.

- Scrivi ciò che cerchi; la ricerca parte quando smetti di scrivere. Più parole devono trovarsi tutte nella stessa parte, una frase
  va tra virgolette doppie (`"old key"`) e `*` sta per un carattere qualsiasi (`light*house`). Maiuscole e minuscole non contano.
- Ogni punto in cui compare una parola è una corrispondenza, e le corrispondenze sono numerate in tutto il ramo. Sotto il campo vedi
  *Match 3 of 27, in part #5* e una barra che indica a che punto sei. La storia scorre fino alla corrispondenza e carica le parti intorno ad essa
  se non sono caricate.
- I pulsanti **su** e **giù** vanno alla corrispondenza precedente e a quella successiva (dopo l'ultima si ricomincia dalla prima).
  **Enter** nel campo fa lo stesso del pulsante giù, **Shift+Enter** come il pulsante su.
- Tutte le corrispondenze nelle parti caricate sono evidenziate nel testo, quella a cui sei arrivato con un colore più intenso. Svuota il
  campo per rimuovere l'evidenziazione.

Su un telefono la ricerca si trova nel pannello laterale della struttura; il pannello si chiude quando mostra una corrispondenza, riaprilo per la successiva.

<a id="the-lorebook-tab"></a>

### La scheda Lorebook

La scheda **Lorebook** della barra laterale mostra il lore del lorebook del libro senza uscire dalla storia, così non devi
cambiare scheda per controllare cosa dice una voce o per correggerne una parola. Viene riletta ogni volta che torni alla scheda *Storia*, quindi
le modifiche fatte nella scheda *Lorebook* del libro compaiono subito.

- Il **campo di ricerca** in alto mostra solo le voci che hanno il testo nel nome, nel contenuto, nella nota o nel filtro (maiuscole e minuscole non contano).
- La **penna** di una voce apre una piccola finestra con il suo nome, se è in uso, il filtro e il modo in cui viene cercata, la classificazione dei contenuti,
  il contenuto (con le sue [sezioni](../lorebooks/entries.md#sections), una alla volta) e la nota; **Salva** li scrive (i tag, l'ordine e le impostazioni di attivazione si modificano nella scheda *Lorebook* del libro). Non si può
  modificare nulla mentre un agente lavora sul lorebook.
- Il **pulsante di espansione** (⤢) apre l'[editor del lorebook a schermo intero](../lorebooks/lorebooks.md#editing-in-full-screen) (solo su desktop): quello
  accanto al campo di ricerca sul lorebook, quello di una voce su quella voce, quello di un sotto-lorebook (con *Includi i sotto-lorebook*) su
  quel lorebook. La scheda viene ricaricata quando chiudi l'editor.

- Ogni voce è una riga con il suo nome e la penna; la freccia la apre per mostrare il suo **contenuto** (reso in Markdown) e il **testo che la attiva** (il
  *Testo/pattern di filtro*, con una nota quando è un'espressione regolare). Una voce con
  [sezioni](../lorebooks/entries.md#sections) mostra ciascuna sezione sotto il suo nome e la classificazione dei contenuti, e una voce classificata mostra la sua
  **Classificazione dei contenuti**.
- **Includi i sotto-lorebook** mostra il lorebook e ciascuno dei suoi sotto-lorebook (e i loro, a qualsiasi profondità) come righe a sé stanti, con le loro voci
  sotto; clicca la freccia di un lorebook per nasconderne le voci. Senza questa opzione sono elencate solo le voci del lorebook del libro.
- Le voci e i lorebook disattivati (non usati per la storia) sono mostrati attenuati.
- Un libro senza lorebook mostra invece una nota.

![La scheda Lorebook con due voci aperte](../../images/story-lorebook-tab.png)

![Una voce con due sezioni nella scheda Lorebook: Unnamed e Diary, classificata Mature](../../images/lorebook-tab-sections.png)

Come ogni scheda dell'editor, può essere trascinata fuori in un pannello a sé, vedi sotto.
<a id="the-planner-tab"></a>

### La scheda Pianificatore

La scheda **Pianificatore** è un elenco delle scene che vuoi attraversare con la storia, nell'ordine in cui le vuoi. Ogni scena contiene i dettagli di un turno che
la scrive: un **titolo** per l'elenco, l'**ambientazione della scena**, il **Personaggio POV**, i **personaggi presenti** e le **istruzioni**, gli stessi quattro
campi del modulo del nuovo turno.

![Il Pianificatore con quattro scene, la prima già scritta](../../images/planner-tab.png)

- **Aggiungi scena** apre un modulo per una nuova scena, che va in fondo all'elenco. La penna modifica una scena, le frecce la spostano in alto o in basso, il cestino la elimina.
- Il **+** nella riga di una scena **inserisce una nuova scena** subito sotto di essa, tra quella scena e la successiva.
- Il pulsante di unione di una scena **la unisce con la successiva**: si apre un modulo con i dettagli di entrambe già riuniti (i due titoli, le ambientazioni
  e le istruzioni una sotto l'altra, i personaggi presenti di entrambe, il personaggio POV della prima; quando la seconda scena ne ha un altro, il modulo
  lo segnala). Modifica ciò che non va e premi **Unisci** (oppure <kbd>Ctrl/Cmd+Enter</kbd>): le due scene diventano una sola, al posto della prima. Risulta
  scritta solo se lo erano entrambe.
- **Importa dal ramo** aggiunge una scena per ogni parte del ramo su cui si trova il libro (dalla prima parte alla più recente) che abbia dei dettagli del turno: la sua
  ambientazione, il personaggio POV, i personaggi presenti e le istruzioni, con la prima riga delle istruzioni come titolo. Le parti senza dettagli del turno
  vengono escluse, e le scene si aggiungono dopo quelle che hai già, non segnate come scritte. Usalo per pianificare la riscrittura di una storia che hai già scritto: importa, unisci i turni
  che stanno insieme, inserisci ciò che manca, poi scrivi le scene su un nuovo ramo o in una copia del libro.
- La casella davanti a una scena indica che è **fatta** (scritta): il titolo appare barrato e la scena attenuata. Nessun controllo lo fa al posto tuo: spunta la casella
  quando hai scritto la scena. La riga sopra l'elenco conta quante scene sono fatte.
- **Fai clic su una scena** per portare i suoi dettagli nel **modulo del nuovo turno** (il modulo si apre con l'ambientazione, il POV, i personaggi presenti e le istruzioni della
  scena; ciò che c'era prima viene sostituito) e premi **Genera** quando sei soddisfatto. Su telefono il pannello laterale si chiude prima.
- **Scrivi automaticamente** scrive le scene successive che non sono fatte, una dopo l'altra, nel loro ordine, senza che tu debba
  fare clic su nulla. Scegli quante (tutte per impostazione predefinita). Ogni scena attraversa l'intero ciclo di una parte che generi: la parte viene
  generata a partire dai dettagli della scena, poi viene eseguito [ciò che segue una parte generata](#what-follows-a-generated-part) (l'annotazione
  e la riscrittura automatiche, i traduttori, i tracker, l'audio, secondo come li ha impostati il libro), la scena viene spuntata come fatta e parte la
  successiva.
  - **Riassumi durante la scrittura** (attivo per impostazione predefinita) evita che il prompt perda le scene più vecchie: dopo una scena, quando le parti
    senza [riassunto](summaries.md) superano in totale **Summarize when the text without a summary is over**, vengono
    riassunte, ma almeno **Keep the newest text without a summary** resta così com'è. I riassunti terminano sempre alla fine di una
    parte. Unire i vecchi riassunti in [meta-riassunti](summaries.md#meta-summaries) resta compito tuo.
  - **Pausa** sulla sua voce nel [pannello delle esecuzioni](#the-panel-of-the-runs) lascia terminare il lavoro in corso (la scena, o il passaggio
    successivo alla sua parte), poi si ferma prima del passaggio o della scena seguente; **Riprendi** fa proseguire. Blocca anche ciò che segue la parte della scena: metti
    in pausa mentre una scena viene scritta per rileggerla prima della sua annotazione, oppure durante l'annotazione per correggere le note prima della riscrittura.
    Un **Riprendi** su una qualsiasi delle due voci fa proseguire entrambe.
  - Non parte se un passaggio successivo a una parte resterebbe in attesa di te: l'annotazione automatica che chiede conferma prima di aggiungere le sue note,
    o una riscrittura che chiede conferma prima di essere applicata. Fai in modo che il libro le accetti senza chiedere (oppure disattivale) prima; il messaggio indica
    i passaggi.
  - L'esecuzione è una sola voce del [pannello delle esecuzioni](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, e il suo pulsante **Interrompi** la ferma
    dove si trova: le scene scritte fino a quel momento restano spuntate, la scena in corso no (la sua parte resta nella storia). Anche chiudere la
    pagina la ferma, e lo stesso fa un passaggio che fallisce; un messaggio indica quante scene sono state scritte.

  ![Scrivi automaticamente: quante scene, e i riassunti lungo il percorso](../../images/planner-write-automatically.png)
- Le scene vengono salvate con il libro, quindi si trovano nei suoi backup e nelle sue copie. Anche un modello può aggiungere scene: la [creazione guidata della trama](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  dell'estensione Arc Outline e un [agente](../agents.md) possono leggere e modificare il pianificatore con dei [comandi](../commands/index.md#the-planner); l'elenco
  mostra subito ciò che hanno aggiunto.

![Il modulo per una nuova scena](../../images/planner-scene-dialog.png)

![Un clic su una scena riempie il modulo del nuovo turno con i suoi dettagli](../../images/planner-new-turn.png)

Come ogni scheda dell'editor, può essere trascinata fuori in un pannello a parte, vedi sotto.

<a id="arranging-the-tabs"></a>

### Disporre le schede

L'editor è un insieme di schede: la **Storia** vera e propria (le parti e la barra in basso sotto di esse), la **Struttura**, il **Lorebook** e le
schede che aggiungono le [estensioni](../extensions/index.md) (Characters, Arcs, Side Query...). Trascina una scheda dalla sua intestazione per riordinarle
(solo su desktop; il telefono mantiene una sola colonna con la struttura in un pannello laterale). Un libro nuovo ha la Struttura e il Lorebook in un pannello
a sinistra e la Storia in una colonna a sé a destra; puoi mettere la storia dove vuoi, per esempio al centro con la
struttura da un lato e il lore dall'altro, oppure sopra la struttura:

- Rilasciala su una delle strisce tratteggiate che compaiono sopra, tra e sotto i pannelli di una colonna per **staccarla** in un
  pannello a sé in quella colonna; i pannelli di una colonna sono impilati uno sotto l'altro.
- Rilasciala su una delle strisce alte a sinistra, a destra o tra le colonne per **staccarla di lato**: ottiene una
  colonna tutta sua, accanto alle altre. Allarga l'editor con i divisori per fare spazio a più colonne.

I pannelli e le colonne sono separati da divisori: trascinali per dare a ogni pannello lo spazio che ti serve. Le dimensioni vengono salvate
con la disposizione.

![La barra laterale con Characters in una colonna a sé e Side Query sotto](../../images/story-editor-tabs.png)

- Rilasciala sull'intestazione della scheda o sul corpo di un altro pannello per **unirla** a quel pannello (rilasciandola su una scheda la si mette prima di quella
  scheda, rilasciandola sul corpo la si mette per ultima). Un pannello che perde la sua ultima scheda scompare, e lo stesso vale per una colonna senza pannelli.

La disposizione e le dimensioni vengono salvate con il libro, quindi sono le stesse la volta successiva che lo apri e in ogni browser, e lo stesso vale per la scheda che ogni
pannello mostra. La scheda di un'estensione che non è caricata mantiene il suo posto per quando
l'estensione tornerà.

La storia è sempre da qualche parte: la sua scheda non può essere chiusa, e una scheda che si trova in un pannello insieme ad altre è nascosta
finché ne è selezionata un'altra. Tutto ciò che mostra una parte riporta in primo piano la storia: fare clic su una voce della struttura, un risultato della
ricerca, scegliere un ramo nell'[albero della storia](branches-and-story-tree.md) e avviare una generazione selezionano prima la scheda **Storia**.
Mentre una generazione prepara il suo prompt (di solito qualche secondo) le altre schede sono disattivate; quando il modello scrive, tornano
utilizzabili, vedi [sotto](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Minimizzare le schede

Ogni scheda tranne quella della storia ha accanto al nome un piccolo pulsante **⌄** (una freccia verso il basso). Serve a **minimizzare** la scheda: la scheda lascia il suo pannello (un pannello le cui schede sono tutte minimizzate scompare per il momento) e un'icona rotonda che la rappresenta, un cerchio colorato con un disegno (un elenco per
lo schema, un libro per il lorebook, un fumetto per le annotazioni, una lente d'ingrandimento per Side Query e così via; una scheda di un'estensione che non ha un disegno riceve una o due lettere), compare in una barra
al margine dell'editor. Passa il mouse sull'icona per vedere di quale scheda si tratta. Nulla viene chiuso, la scheda conserva ciò che stava mostrando. Fai clic sull'icona e la scheda torna nel pannello e al posto che occupava tra le schede, e viene mostrata.

La barra è presente finché una scheda è minimizzata. Il pulsante in alto (le frecce che girano in cerchio) sposta la barra sul lato successivo
dell'editor, in senso orario: sinistra, alto, destra, basso. La storia non può essere minimizzata, quindi sullo schermo c'è sempre qualcosa.

![Schede minimizzate nella barra al margine dell'editor](../../images/story-minimized-tabs.png)

Le icone sono in ordine alfabetico secondo i nomi delle schede finché non lo cambi: trascina un'icona su un'altra e prenderà
il posto di quella. Quali schede sono minimizzate, dove si trova la barra e l'ordine delle icone vengono salvati con il libro, insieme alla disposizione e alle dimensioni.

<a id="maximizing-a-tab"></a>

### Massimizzare una scheda

Fai **doppio clic** sul nome di una scheda e quella occupa da sola tutto l'editor: le altre schede, gli altri pannelli e la barra delle schede minimizzate sono nascosti per il momento. Fai di nuovo doppio clic e tutto torna com'era, con gli stessi pannelli, le stesse dimensioni e le stesse schede mostrate. Anche aprire un'altra scheda (dal menu o con una scorciatoia da tastiera) riporta tutto com'era. La massimizzazione non viene salvata
con il libro: un libro aperto di nuovo mostra tutti i suoi pannelli.

<a id="the-default-arrangement"></a>

### La disposizione predefinita

Un nuovo libro si apre con la disposizione standard (lo schema, il lorebook e le annotazioni a sinistra, la storia
a destra). Per rendere standard la tua disposizione, sistema le schede come preferisci (pannelli, dimensioni, schede minimizzate, lato
della barra) e scegli **Salva il layout come mio predefinito** nel menu delle impostazioni (⚙) della storia. Ogni libro che non ha una disposizione
propria (un libro che non hai riorganizzato) si aprirà allora con questa; un libro che hai organizzato mantiene la sua disposizione. Quella predefinita viene
conservata nelle tue impostazioni utente.

Per tornare alla disposizione predefinita, scegli **Ripristina il layout predefinito** nel menu delle impostazioni (⚙) della storia e conferma. Si tratta di
quella che hai salvato, oppure di quella standard se non ne hai salvata nessuna. Vengono solo riportate le schede al loro posto (e dimenticate le dimensioni e ciò che è
minimizzato): i tuoi testi, la scheda mostrata da ciascun pannello e le schede delle estensioni restano, queste ultime nel primo pannello.

<a id="writing-the-next-part"></a>

## Scrivere la parte successiva

1. Fai clic su **+** nell'angolo in basso a destra. Si apre il pannello *Istruzioni del nuovo turno*.
2. Compila i campi. Sono tutti facoltativi, ma il modello ha bisogno almeno di qualche indicazione:

   | Campo | |
   |---|---|
   | **Ambientazione della scena** | Dove e quando si svolge la parte, ad esempio *Il faro, una notte di tempesta a fine autunno*. |
   | **Personaggio POV** | Dal punto di vista di chi è scritta la parte. |
   | **Personaggi presenti** | Chi è nella scena e in che stato. |
   | **Istruzioni** | Cosa deve accadere in questa parte. |

   *Ambientazione della scena*, *Personaggio POV* e *Personaggi presenti* vengono compilati a partire dall'ultima parte, così cambi solo
   ciò che è diverso. *Istruzioni* parte vuoto ogni volta.
3. Fai clic su **Genera**.

![Il pannello Istruzioni del nuovo turno](../../images/new-turn-instructions.png)

La nuova parte compare in fondo e si riempie man mano che il modello la scrive. Per i [modelli di ragionamento](../inference-providers.md#reasoning-models)
il ragionamento compare per primo sotto **Mostra il ragionamento**.

Mentre una parte viene generata, il pulsante **+** diventa un pulsante rosso **Interrompi**. Interrompere mantiene come parte il testo scritto
fino a quel momento.

<a id="while-a-part-is-generated"></a>

### Mentre una parte viene generata

Per i primi secondi, mentre il prompt viene composto a partire dal libro, l'intera finestra del libro resta in attesa. Non appena il modello inizia a
scrivere, vengono bloccate solo la nuova parte e quelle che la precedono:

- **La nuova parte** non può essere toccata finché non è terminata: né modifiche né menu.
- **Le parti precedenti** restano dove sono: puoi modificarle, annotarle e riscriverle, ma non eliminarle, unirle o ramificarle, e la
  storia resta sul suo ramo (niente swipe, niente cambio di ramo). Una modifica a una parte precedente, o al lore, non raggiunge la
  parte in corso di scrittura: il suo prompt è già stato composto. Conterà per ciò che viene dopo.
- **Tutto il resto è libero**: il lore, le impostazioni e il prompt del libro, le schede della barra a sinistra (side query, schema dell'arco, note...),
  la barra dei comandi. Una richiesta al modello attende una connessione libera del modello se la generazione ha l'unica disponibile.
- **In attesa**: un secondo turno, cerca e sostituisci, un'importazione nel libro e l'eliminazione di massa. Anche le schede dell'albero e dei backup restano in attesa.

Ciò che la finestra mostra in grigio viene rifiutato anche quando lo richiede un comando, un agente o un'estensione: Marginalia indica che cosa è d'intralcio
(*This is in use: …*).

**Uscire dal libro interrompe la generazione.** Il pulsante di uscita chiede prima conferma; *Sì* equivale a **Interrompi**: ciò che è arrivato viene mantenuto. Chiudere
la scheda del browser fa lo stesso, e il browser chiede conferma prima che la scheda venga chiusa o ricaricata mentre una parte viene generata. Una breve perdita
di rete, o un portatile chiuso per un minuto, non conta come uscita: la pagina ritorna e mostra ciò che è arrivato nel frattempo.

Quando il modello restituisce un errore (server non raggiungibile, chiave API sbagliata, contesto troppo lungo...), l'errore viene mostrato.
Se non è ancora arrivato alcun testo, la storia resta com'era: una nuova parte o uno swipe vengono rimossi e una parte rigenerata riottiene il
testo precedente. Il testo già arrivato prima dell'errore viene mantenuto, come con **Interrompi**. Risolvi il problema e
genera di nuovo.

Il modo in cui i campi entrano nel prompt è stabilito dallo [User Prompt](prompts.md#user-prompt) del libro. Con lo user
prompt predefinito, il modello li riceve come *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* e *Plot Specifications for the Next Part*.

!!!
Il testo è scritto in Markdown: `*italics*`, `**bold**`, `# Heading` e così via vengono mostrati formattati. Una parte con un'intestazione
`#` è un capitolo per l'estensione [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Abbozzare le istruzioni

Non sai che cosa dovrebbe accadere dopo? **Abbozza le istruzioni**, sotto il campo *Istruzioni* del pannello, permette al modello di scrivere
le istruzioni al tuo posto, come le scriveresti tu. Si apre una finestra con:

| | |
|---|---|
| **Indicazioni** | Di che cosa deve trattare la parte: un'idea approssimativa, una direzione ("lei lo affronta riguardo alla lettera"), oppure niente del tutto, e il modello prosegue la storia dove questa lo porta. Parte da ciò che hai già scritto in *Istruzioni*. |
| **Piano della storia** | Solo quando qualcosa lo fornisce. L'[Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) lo fa, con i dati del capitolo corrente. Sola lettura; il modello lo segue. |

**Abbozza le istruzioni** avvia il modello e trasmette la risposta in **Istruzioni abbozzate**, che puoi modificare o svuotare
prima di proseguire; **Abbozza di nuovo** riprova ancora una volta, **Ferma** mantiene ciò che è arrivato. Nulla viene modificato finché non fai clic su
**Usa come istruzioni**: il testo sostituisce allora le *Istruzioni* del pannello (gli altri campi non vengono toccati) e il pannello si riapre,
pronto per **Genera**.

Il modello riceve la storia fino a quel punto (la storia più vecchia sotto forma di [riassunti](summaries.md), come in una generazione), l'ambientazione della scena, il POV e
i personaggi presenti che si trovano nel pannello, il lore dell'ultima parte, le tue ultime istruzioni come esempio di come le scrivi, le tue
indicazioni e il piano. Non vede le voci del lorebook che un nuovo turno attiverebbe. La richiesta è il
[prompt di impersonificazione](prompts.md#impersonate-prompt). Il modello è quello del libro; abbozzare costa token come qualsiasi richiesta.

![Abbozzare le istruzioni del turno successivo](../../images/impersonate-dialog.png)

Lo stesso vale per il comando [`/impersonate`](../commands/index.md), che restituisce il testo. Gli [agenti](../agents.md) non lo ricevono, scrivono
la storia con istruzioni proprie.
<a id="the-settings-menu"></a>

## Il menu delle impostazioni

Il menu delle impostazioni (⚙) nella barra inferiore raggruppa ciò che agisce sull'intera storia. **Cerca e sostituisci** è in cima; il resto è nei sottomenu
(anche su telefono, tranne le voci disponibili solo su desktop):

| Sottomenu | Voci |
|---|---|
| **Aspetto** | **Cambia gli stili del testo**, **Evidenzia il testo generato** e **Annotazioni a margine** (solo desktop, quest'ultima) |
| **Analisi** | **Annota un intervallo di parti con l'IA**, **Crea riassunti**, **Prendi appunti sul lore con un agente**, **Annotazione automatica**, **Elenco di frasi da sorvegliare**, **Token del ramo**, **Utilizzo del lore**, **Statistiche** |
| **Importazione ed esportazione** | **Importa**, **Esporta la storia** (e le voci delle estensioni che importano o esportano, come **Esporta le istruzioni**) |
| **Pulizia** | **Cancella la cronologia del libro**, **Svuota il cestino della cronologia**, **Eliminazione di massa** |
| **Layout** (solo desktop) | **Salva il layout come mio predefinito**, **Ripristina il layout predefinito** |

Le voci che le [estensioni](../extensions/index.md) aggiungono si trovano nel sottomenu più adatto, oppure in fondo al menu. I tasti delle voci si trovano in
*Settings → Keyboard shortcuts*, dove una voce è indicata con il suo sottomenu (*Analisi › Statistiche*). Le sezioni seguenti spiegano dove si trova ciascuna voce.

<a id="the-part-menu"></a>

## Il menu della parte

Ogni parte ha un menu (☰) nell'angolo in alto a destra. **Modifica**, **Scarta le modifiche**, **Rigenera**, **Swipe**, **Riscrittura**, **Cronologia** e **Immagini** si trovano
nel menu stesso, **Elimina** ne è l'ultima voce, e il resto è in quattro sottomenu: **Annotazioni** (*Annota la parte*, *Annota con l'IA*), **Riassunto**
(*Genera riassunto* / *Mostra il riassunto*, *Elimina il riassunto*), **Ispeziona** (*Mostra il prompt*, *Confronta il prompt*, *Utilizzo dei token*, *Utilizzo del lore*) e **Rami e unione** (*Dirama la storia*,
*Unisci alla parte precedente*). Un sottomenu che per la parte non contiene nulla non viene mostrato. Il Reviewer aggiunge il suo sottomenu **Revisione** dopo *Riassunto*. Le voci:

| Voce | |
|---|---|
| **Modifica** | Trasforma il testo in un campo modificabile. **Salva** (la stessa voce di menu) lo salva. Anche avviare una generazione o lasciare la scheda salva le modifiche aperte. |
| **Scarta le modifiche** | Solo mentre il testo è in modifica: chiude il campo senza salvare, la parte conserva il testo con cui era stata salvata l'ultima volta. Se hai cambiato il testo, prima ti viene chiesta conferma. |
| **Rigenera** | Scrive di nuovo l'ultima parte, sostituendone il testo. Solo sull'ultima parte. |
| **Swipe** | Scrive un'altra versione dell'ultima parte e conserva la vecchia come ramo separato. Solo sull'ultima parte. Vedi [Rami e albero della storia](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Riscrittura** | Permette al modello di scrivere di nuovo questa parte a partire dalle tue istruzioni, su qualsiasi parte, vedi [sotto](#redrafting-a-part). Non mentre il testo è in modifica. |
| **Cronologia (n)** | Le [versioni del testo](version-history.md) della parte, con il numero di versioni: puoi confrontarle, ripristinarne una, dare un nome a una. Non mentre il testo è in modifica. |
| **Annota la parte** | Crea una [nota](annotations.md#making-an-annotation) sull'intera parte. Per annotare delle parole, selezionale e fai clic con il tasto destro (**Annota la selezione**). |
| **Annota con l'IA** | Permette a un modello di [rivedere la parte](annotations.md#letting-a-model-annotate) e proporre note. Non mentre il testo è in modifica. Per più parti insieme usa **Annota un intervallo di parti con l'IA** nel menu delle impostazioni (⚙), e per ogni nuova parte **Annotazione automatica** (vedi [Annotazioni](annotations.md#annotating-every-new-part-automatically)). |
| **Dirama la storia** | Avvia un nuovo ramo da questa parte, vedi [Rami e albero della storia](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Unisci alla parte precedente** | Aggiunge il testo di questa parte a quella che la precede, vedi [sotto](#merging-a-part-into-the-previous-one). Non sulla prima parte. |
| **Mostra il prompt** | Mostra il prompt esatto che è stato inviato al modello per questa parte, nelle schede *YAML*, *JSON* e *Grezzo*. |
| **Utilizzo dei token** | Mostra come è stato usato il contesto del modello per questa parte: un grafico delle sezioni del prompt (istruzioni del modello, lore, immagini del lore, riassunti, storia finora, le tue istruzioni, spazio riservato alla risposta) e la dimensione di ogni messaggio inviato al modello. Se una parte della storia non è entrata, indica quante parti sono rimaste fuori. Le parti scritte prima che questo dato venisse registrato non hanno il grafico. |
| **Utilizzo del lore** | Elenca le voci del [lorebook](../lorebooks/index.md) che sono entrate nel prompt di questa parte, con i token che ciascuna è costata e ciò che l'ha trovata (il prompt, oppure il contenuto di un'altra voce quando il lorebook scandaglia più a fondo). Per le parti scritte a mano, scritte prima che questo dato venisse registrato, o scritte per un libro senza lorebook, viene indicato che non è stato registrato nulla. Per l'intero libro usa **Utilizzo del lore** nel menu delle impostazioni (⚙), vedi [sotto](#which-lore-entries-were-used). |
| **Immagini** | Allega immagini alla parte, vedi [Immagini](#images). |
| **Genera riassunto** / **Mostra il riassunto** | Riassume la storia fino a questa parte, oppure mostra il riassunto, vedi [Riassunti](summaries.md). |
| **Elimina il riassunto** | Rimuove il riassunto di questa parte. Per un [meta-riassunto](summaries.md#meta-summaries) chiede se scioglierlo o eliminarlo completamente. |
| **Elimina** | Elimina la parte, vedi [sotto](#deleting-a-part). |

*Rigenera* e *Swipe* usano i dettagli del turno dell'ultima parte (vedi [sotto](#turn-details)). Per cambiare ciò che deve
accadere, modificali prima.

![Il menu di una parte, con il sottomenu Ispeziona aperto](../../images/story-part-menu.png)

![Utilizzo dei token di una parte](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadati della parte

Accanto a ogni parte:

| | |
|---|---|
| **Order #n \| DB ID: m** | La posizione della parte nel ramo e il suo ID nel database. |
| **Modello** | Il provider di inferenza che ha scritto la parte. |
| **Tokens: x (y)** | `x` token di testo nella parte, `y` token nel prompt che l'ha prodotta. |
| **Parole** | Le parole della parte. |
| **Dettagli del turno** | Le istruzioni da cui è stata scritta la parte. |

<a id="turn-details"></a>

### Dettagli del turno

**Dettagli del turno** apre *Ambientazione della scena*, *Personaggio POV*, *Personaggi presenti* e *Istruzioni*, da cui la parte è stata
scritta. Per l'ultima parte si possono modificare (le modifiche vengono salvate subito) e vengono usati da *Rigenera* e
*Swipe*. Per le parti precedenti sono di sola lettura.

![Dettagli del turno di una parte](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Modificare il testo

Il testo generato è tuo e puoi cambiarlo. Scegli **Modifica** nel menu della parte, cambia il testo e scegli **Salva**. Le parti
modificate vengono inviate al modello così come le hai modificate.

Modificare una parte coperta da un [riassunto](summaries.md) rende quel riassunto obsoleto; Marginalia se ne accorge alla generazione
successiva e scarta il riassunto. Perché questo non avvenga di sorpresa, **Salva** controlla prima il nuovo testo: quando
renderebbe obsoleti dei riassunti, una finestra indica quanti sono e offre **Torna alla modifica** (non viene salvato nulla, l'editor resta
aperto con il tuo testo), **Salva comunque** (i riassunti diventano obsoleti) e **Salva e riconvalida i riassunti** (il testo viene
salvato e i riassunti restano validi, per una modifica che non altera ciò che dicono, come un refuso). Il controllo viene eseguito per
**Salva** (il menu, la scorciatoia e il pulsante dell'editor); i salvataggi automatici, per esempio quando avvii una generazione
con l'editor aperto, non lo chiedono.

<a id="keyboard-shortcuts"></a>

## Scorciatoie da tastiera

Su un computer (il [layout per telefono](../phone.md) non le ha) il ciclo di scrittura funziona con la tastiera:

| Tasto | |
|---|---|
| `+` | Apre il pannello *Istruzioni del nuovo turno* con il cursore in *Istruzioni*. |
| `Ctrl+Enter` | Genera dal pannello aperto. `Esc` lo chiude; la tastiera torna alla storia. |
| `Ctrl+.` | Interrompe la generazione in corso. |
| `s` / `r` | **Swipe** / **Rigenera** l'ultima parte. |
| `e` | Apre l'editor della parte più visibile sullo schermo (l'ultima parte se nessuna lo è). |
| `Ctrl+S` | Salva la parte che si sta modificando (anche mentre il cursore è nel suo testo). |
| `/` | Porta il cursore nella barra dei comandi (prima viene mostrata la scheda della storia). |
| `Ctrl+Shift+F` | Apre la scheda *Struttura* e porta il cursore nella ricerca del ramo (`Enter` / `Shift+Enter` vanno alla corrispondenza successiva / precedente). |
| `Ctrl+Shift+H` | Apre la finestra *Cerca e sostituisci* del libro. |
| `a` | **Annota la selezione**: crea una nota sul testo selezionato in una parte. |
| `Alt+PageDown` / `Alt+PageUp` | Mostra la scheda successiva / precedente, scorrendo le schede di tutti i pannelli nell'ordine del layout e ricominciando da capo. |

Un tasto senza `Ctrl`, `Alt` o `Meta` (come `+`, `s`, `r`, `e`, `a`, `/`) funziona solo quando nessun campo di testo ha il focus, così
non interferisce mai con la scrittura. Le scorciatoie funzionano nella scheda della storia del libro aperto e non mentre un'altra finestra è
aperta sopra di essa. I pulsanti mostrano il loro tasto nel tooltip, e il menu dell'ultima parte lo mostra dopo *Modifica*, *Rigenera* e *Swipe*. Su Mac `Cmd` funziona dove un tasto indica `Ctrl` (a meno che tu non abbia assegnato quel tasto `Cmd` a un'altra azione). Puoi cambiare ogni tasto in
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Eliminare una parte

**Elimina** rimuove la parte dalla storia. Le parti che la seguivano restano e proseguono dalla parte che la precedeva, quindi eliminare una parte nel mezzo della storia significa semplicemente toglierla. Eliminando l'ultima parte, la parte precedente diventa la nuova fine del ramo.

<a id="deleting-many-parts-at-once"></a>

### Eliminare molte parti in una volta

Il menu delle impostazioni (⚙) contiene **Eliminazione di massa**. Attivandola, a sinistra di ogni parte compare una casella di controllo e sotto la storia appare una barra con il numero delle parti selezionate e un pulsante **Elimina**. Seleziona le parti che vuoi eliminare (le selezioni vengono mantenute mentre scorri, perché la storia carica solo una finestra di parti); **Shift + clic** su una casella seleziona (o deseleziona) tutte le parti comprese tra quella e la casella su cui hai cliccato prima; una parte selezionata è colorata di rosso. Poi premi **Elimina**: dopo una conferma le parti vengono eliminate una alla volta, con una barra di avanzamento che non può essere interrotta. Vengono eliminate come si elimina una singola parte: le parti che seguivano una parte eliminata proseguono dalla parte che la precedeva, e le parti eliminate vanno nel cestino. Poi la storia viene mostrata di nuovo e l'eliminazione di massa si disattiva. **Annulla** nella barra, o scegliere di nuovo **Eliminazione di massa**, la disattiva senza eliminare nulla. Anche avviare una generazione la disattiva. Una parte selezionata su cui sta lavorando una finestra o una traduzione resta nella storia, e Marginalia indica che cosa la sta usando.

![Eliminazione di massa con alcune parti selezionate](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Riscrivere una parte

**Rigenera** e **Swipe** funzionano solo sull'ultima parte e la scrivono da zero. **Riscrittura** funziona su qualsiasi parte, anche una vecchia nel mezzo della storia, e mantiene ciò che non chiedi di cambiare. Scegli **Riscrittura** nel menu della parte:

1. Scrivi che cosa deve cambiare in **Istruzioni per la riscrittura**: *aggiungi più dialogo tra i due*, *allunga il combattimento*, *togli la spiegazione della mappa*, *lascia il finale così com'è*. Se le istruzioni sono vuote, la parte viene scritta di nuovo con gli stessi eventi.
2. Scegli **Lunghezza** se la parte deve diventare **Più breve** o **Più lungo** (il valore predefinito è **Stessa lunghezza**): una frase che lo richiede viene aggiunta dopo le tue istruzioni (vedi [Redraft Shorter Prompt e Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Scegli **Riscrittura**. Il testo scorre in **Testo riscritto**; **Interrompi** lo ferma in anticipo. Scegli **Riscrivi di nuovo** per un altro tentativo, se vuoi con istruzioni diverse. **Differenze** mostra che cosa è cambiato rispetto alla parte, parola per parola.
   Quando la parte ha [annotazioni](annotations.md) aperte, **Deal with the open annotations of the part** (selezionata all'inizio) le passa anche al modello, e **Applica** le segna come risolte.
3. Il testo riscritto è un campo che puoi ancora modificare (l'icona nell'angolo lo fa crescere fino a contenere tutto il testo), e **Differenze** segue le tue modifiche. **Applica** sostituisce con esso il testo della parte; **Chiudi** lo scarta. Nulla nel libro cambia prima di **Applica**.

![La finestra di riscrittura: le istruzioni, il nuovo testo e le differenze](../../images/redraft-dialog.png)

Il modello riceve i [prompt di riscrittura](prompts.md#redraft-prompt): la parte, le tue istruzioni, la storia che precede la parte (la storia più vecchia sotto forma di [riassunti](summaries.md) dove ce ne sono di validi, il resto come testo, con la parte più recente per prima quando non entra tutto), tanta parte della storia successiva quanta ne entra (fino a un quarto dello spazio), la lore che i lorebook forniscono ora a quella parte (calcolata di nuovo per il turno della parte, così la modifica di una voce arriva alla riscrittura; la lore con cui la parte è stata scritta si usa solo quando il libro non ha alcun lorebook), il punto di vista, il tempo verbale e lo stile del libro, e l'ambientazione della scena, il personaggio di punto di vista, i personaggi presenti e le istruzioni del turno da cui proviene la parte. La storia successiva alla parte c'è perché il nuovo testo continui a condurre ad essa: gli eventi su cui si basano le parti seguenti dovrebbero restare.

La parte conserva il suo posto, il suo riassunto, le sue immagini e il modo in cui è stata generata; il testo, le sue parole e i suoi token vengono sostituiti e la parte risulta modificata. Applicare la riscrittura è una modifica come **Salva** nell'editor, quindi i [riassunti](summaries.md) che descrivono il vecchio testo diventano obsoleti, e Marginalia dice quanti sono. Il riassunto della parte stessa è uno di questi.

Quando un riassunto descrive la parte (la parte ne ha uno, oppure ce l'ha una parte più recente del ramo), la finestra ha la casella **Revalidate the summaries this redraft makes outdated**, non selezionata all'inizio. Selezionala quando i riassunti dicono ancora la cosa giusta (la riscrittura ha cambiato la formulazione, non ciò che accade): **Applica** ricalcola allora il loro hash e restano validi. Lasciala deselezionata quando gli eventi sono cambiati, e rifai i riassunti.

La finestra non blocca la storia, vedi [Lavorare accanto alla finestra](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Lavorare accanto alle finestre di riscrittura e di annotazione

Su un computer le finestre **Riscrittura** e **Annota con l'IA** stanno a destra della storia e la lasciano utilizzabile: puoi leggere, scorrere e modificare la storia mentre il modello scrive. Trascina una finestra dal titolo per spostarla, o dal bordo per ridimensionarla. La freccia (⌄) nel titolo riduce la finestra nel [pannello delle esecuzioni](#the-panel-of-the-runs) in basso a sinistra della pagina: il modello continua, **Apri** (o un clic sulla voce) riporta la finestra e **Ferma** ferma il modello (quando ha finito, **Chiudi** chiude la finestra). Su un telefono le finestre coprono ancora la storia, ma si riducono allo stesso modo.

![La finestra di riscrittura accanto alla storia mentre il modello scrive, e l'esecuzione nel pannello in basso a sinistra](../../images/redraft-beside-story.png)

**Chiudi e Interrompi sono due cose diverse.** Il pulsante **Interrompi** della finestra ferma il modello e la finestra resta con ciò che è arrivato. **Chiudi** mentre il modello lavora non lo ferma: la finestra si riduce nel pannello e il modello continua nella sua coda; la sua risposta è nella finestra quando la riapri. Chiudi una finestra il cui modello ha finito, oppure usa **Chiudi** nel pannello, e sparisce; chiudere il libro o la scheda del browser ferma anche una finestra ridotta. Lo stesso vale per le altre finestre che aspettano un modello: un **riassunto** (e *Crea riassunti*, *Rewrite all summaries*), il [Reviewer](../extensions/reviewer.md), la descrizione del libro, i generatori di lore e di scaletta, i generatori di immagini e di manga, e lo scrittore di personas dei Beta Readers. Anche le finestre *Studio* e *Convert* dell'audiolibro non bloccano la pagina; chiuderle non ha mai fermato la conversione.

Finché una finestra è aperta (o ridotta) su una parte, la parte mostra che cosa sta facendo accanto al suo menu (*Redrafting · The book*), e **Rigenera**, **Swipe**, **Riscrittura**, **Annota con l'IA**, **Merge into previous** ed **Elimina** sono disattivati per quella parte, così la finestra non perde la sua parte. Modificare la parte resta possibile. Chiudere il libro chiude le sue finestre e ferma i loro modelli. Una parte su cui lavora un [traduttore](../extensions/real-language-translator.md) mostra allo stesso modo *Traduzione delle battute della parte...*, e due traduttori non lavorano mai insieme sulla stessa parte: il secondo dice che la parte è in uso.

- Quando usi **Applica** su una riscrittura dell'intera parte e la parte è stata modificata dopo l'apertura della finestra (l'hai modificata nel frattempo), Marginalia chiede prima conferma: **Differenze** confronta allora la parte com'è adesso con la riscrittura, così vedi che cosa verrebbe sostituito; scegli **Applica comunque** o **Annulla**. Una riscrittura che [si applica da sola](annotations.md#annotating-every-new-part-automatically) non lo fa quando la parte è stata modificata: la finestra aspetta te.
- Quando la parte è stata eliminata prima che tu usi **Applica** sulla riscrittura o aggiunga le annotazioni, la finestra lo dice, non scrive nulla e si chiude.
<a id="the-panel-of-the-runs"></a>

### Il pannello delle esecuzioni

Tutto ciò che in questo momento lavora sui tuoi libri con un modello è elencato in basso a sinistra di ogni pagina: una generazione, una riscrittura o un'annotazione, una traduzione del traduttore [Real Language](../extensions/real-language-translator.md) o [Conlang](../extensions/conlang-translator.md), una riscrittura dei riassunti, il Knowledge Tracker che legge la storia, una conversione [Audiobook](../extensions/audiobook.md), un comando della barra dei comandi che richiede tempo (*Abbozza le istruzioni*, un riassunto...: la sua finestra sta a lato e si ripiega come le altre), un [agente](../agents.md) al lavoro. Sono elencate anche le finestre in cui attendi una risposta, finché il modello risponde: **Impersonate**, l'assistente di aiuto, una traduzione rapida, il progettista di Conlang, una chat di Side Query (e la denominazione della sua scheda), Beta Readers o la procedura guidata della trama. Il pannello elenca le tue esecuzioni da **tutte le pagine aperte** (un'altra scheda, il telefono), non solo quelle avviate in questa pagina. Se nulla è in esecuzione, non viene mostrato nulla. Anche la finestra dei Knowledge e State Tracker è una voce del pannello: chiusa mentre il modello lavora, vi si ripiega.

![Il pannello delle esecuzioni aperto: la riscrittura ripiegata al suo interno, con la fine del testo del modello, Apri e Interrompi](../../images/runs-panel.png)

- **Chiuse**, è una piccola barra: la prima esecuzione, quante altre ce ne sono (*Translating the speech of the part... · 2 more*) e una barra in movimento mentre un modello lavora. Fai clic per aprire l'elenco; si apre da solo quando ci ripieghi una finestra. Quando alcune esecuzioni sono terminate, la sua **×** (*Svuota*) le chiude tutte insieme, senza aprire l'elenco.
- **Aperta**, ogni esecuzione mostra che cosa fa, il libro, da quanto tempo è in corso, che cosa attende e la fine di ciò che scrive il modello:
  - *Waiting for the model: 2 requests before this one* quando il modello è occupato con altre richieste (vedi *Connessioni* in [Inference providers](../inference-providers.md));
  - *Il modello sta ragionando...* oppure *Il modello sta scrivendo...*, con sotto la fine del suo ragionamento o della sua risposta;
  - *Ti aspetta* quando l'esecuzione attende una tua decisione (una riscrittura da applicare, una proposta del Knowledge Tracker da rivedere, la domanda del Prompt Inspector prima di una generazione, un comando della procedura guidata della trama da consentire).
- **Pausa** (su [ciò che segue una parte generata](#what-follows-a-generated-part) e su **Scrivi automaticamente** del pianificatore) lascia terminare il passo in corso, poi trattiene l'esecuzione prima del passo successivo: *In pausa dopo questo passo* mentre il passo lavora, poi *Paused, goes on at ...* (oppure *In pausa finché non riprendi*). **Riprendi** la lascia proseguire.

  ![Un'esecuzione in pausa di Scrivi automaticamente nel pannello delle esecuzioni, con Riprendi e Interrompi](../../images/runs-panel-paused.png)
- **Interrompi** ferma l'esecuzione, ovunque sia stata avviata. **Apri**, o un clic sulla voce, mostra di nuovo una finestra ripiegata (solo nella pagina in cui è stata aperta) oppure l'esecuzione stessa; diventa **Rivedi** quando l'esecuzione ti aspetta. Un'esecuzione del Knowledge Tracker apre il suo libro in questa pagina (quando qui non è aperto un altro libro; altrimenti ti viene chiesto di chiudere prima quello), passa alla scheda Conoscenza e mostra la revisione. **Interrompi** su un agente lo mette in pausa. **Chiudi** chiude una finestra per sempre (e ferma il suo modello).
- **Ciò che è terminato** resta nell'elenco per due ore, sotto ciò che è in corso, con l'esito (*Completato*, *Non riuscito*) e il tempo impiegato: una traduzione, dei riassunti, ciò che ha seguito una parte, la sessione di un agente, un'importazione, un lavoro proseguito dopo che hai lasciato la sua pagina. **Chiudi** lo toglie dall'elenco. Una generazione della storia e le esecuzioni che hai interrotto non vengono conservate.
- Su un computer puoi spostare il pannello con la sua maniglia (⋮ alla sua sinistra); resta dove lo lasci in questo browser. Nella metà inferiore della pagina, quando lo apri cresce verso l'alto, come nel suo angolo, ed è sempre mantenuto dentro la pagina. Quando si trova dove sta il pulsante rotondo delle [note globali](../notes.md) o dell'[assistente di aiuto](../administration/help-assistant.md) (su un libro stanno tutti nell'angolo in basso a sinistra), i pulsanti si spostano e tornano quando il posto è libero.

Quando un'esecuzione che hai avviato termina dopo che la sua pagina è stata chiusa, un'altra tua pagina aperta invia la sua [notifica](../account.md#notifications) (per le esecuzioni che ne hanno una, come la riscrittura dei riassunti).

**Che cosa viene rifiutato mentre qualcosa è in esecuzione.** La parte successiva non viene generata mentre è aperta una finestra di [riscrittura](#redrafting-a-part) del libro (chiudila, o applicala, prima) o mentre un comando della barra dei comandi sta per generare. Una parte non viene unita alla parte precedente mentre una finestra o una traduzione lavora su quella; la ricerca e sostituzione lascia fuori la parte che una generazione sta scrivendo (viene contata come saltata). Un [agente](../agents.md) non parte su un libro aperto in una finestra o su cui lavora qualunque altra cosa. Quando più esecuzioni attendono lo stesso modello, la tua generazione successiva passa prima dell'annotazione, della traduzione o dell'audio della parte che la precede.

<a id="redrafting-only-a-passage"></a>

### Riscrivere solo un passaggio

Per riscrivere poche frasi lasciando intatto il resto della parte, selezionale nel testo della parte e fai **clic con il tasto destro** (una pressione prolungata su un telefono): il menu offre **Riscrivi la selezione**. (Il menu ☰ della parte non è previsto per questo, perché aprirlo può far perdere la selezione in alcuni browser.) La finestra funziona come sopra, con due differenze: mostra il **Testo selezionato** e la riscrittura è solo il testo che lo sostituisce. Il modello riceve l'intera parte con la selezione evidenziata, e la storia e il lore attorno, così il nuovo passaggio si raccorda con le frasi che lo precedono e lo seguono. **Differenze** confronta la selezione con il testo riscritto; **Applica** mette il testo riscritto al posto della selezione e conserva il resto della parte, compresi lo spazio o l'a capo ai margini della selezione. Con [annotazioni](annotations.md) aperte, la casella di controllo offre solo quelle il cui passaggio si sovrappone alla selezione. Se la parte è stata modificata dopo che hai selezionato il testo (in un'altra finestra), **Applica** rifiuta e devi selezionare di nuovo. Mentre la parte è in modifica viene usata la selezione nell'editor, e la modifica viene salvata prima.


<a id="what-follows-a-generated-part"></a>

### Ciò che segue una parte generata

Quando una parte che hai generato (dalla pagina o dalla barra dei comandi) è completa, il libro può fare altro con essa in modo autonomo, in quest'ordine:

1. **Annota**: l'[annotazione automatica](annotations.md#annotating-every-new-part-automatically) rivede la parte.
2. **Segna le frasi**: l'[elenco di frasi da tenere d'occhio](annotations.md#watching-for-phrases) annota le frasi che trova (senza modello).
3. **Riscrittura**: la parte viene riscritta per tenere conto delle note.
4. **Traduci**: i traduttori [Real language](../extensions/real-language-translator.md) e [Conlang](../extensions/conlang-translator.md) traducono i suoi discorsi.
5. **Conoscenza** e **Stato**: il [Knowledge Tracker](../extensions/knowledge-tracker.md) e lo [State Tracker](../extensions/state-tracker.md) la leggono, entrambi nello stesso momento.
6. **Audio**: l'[Audiobook](../extensions/audiobook.md) la trasforma in audio.

Vengono eseguiti solo i passi che il libro ha attivato. Girano sul server, quindi la pagina può essere chiusa, e sono una sola voce nel [pannello delle esecuzioni](#the-panel-of-the-runs): *After part 14: Annotate ✓ · Redraft … · Translate*, con il testo del modello e un solo **Interrompi**. Ciò che modifica il testo viene per primo, così il tracker e l'audio ricevono il testo definitivo. Un passo che ti aspetta (note o una riscrittura da scegliere) apre la sua finestra, e la voce ha **Rivedi** per aprirla in un'altra pagina.

- **Pausa** sulla voce lascia terminare il passo in corso e trattiene il successivo, per esempio per correggere o aggiungere note dopo l'annotazione prima che parta la riscrittura. La voce dice *Paused, goes on at ...*; **Riprendi** la lascia proseguire subito. Dopo i minuti indicati in **Minuti di attesa di un'esecuzione in pausa** nelle [tue impostazioni](../account.md#general-settings) (15 se non li cambi) prosegue da sola; con 0 attende finché non premi **Riprendi**. **Interrompi** funziona anche in pausa, e vale sul server come il resto: chiudere la pagina non cambia nulla.
- **Interrompi**, la chiusura di una finestra che ti aspetta, o un passo che fallisce la termina lì: ciò che è stato fatto resta, il resto non viene eseguito, e un messaggio indica che cosa resta da fare a mano (ogni passo ha la propria azione sulla parte).
- Mentre la **riscrittura** è in corso, la parte successiva non può essere generata (ti viene detto da quale esecuzione); mentre gli altri passi sono in corso, può esserlo.
- La parte non può essere eliminata finché il suo testo non è definitivo; generarla di nuovo termina ciò che seguiva la sua versione precedente.
- Un [agente](../agents.md) esegue questi passi con i propri comandi: nulla segue una parte generata da un agente.
<a id="merging-a-part-into-the-previous-one"></a>

## Unire una parte alla precedente

Un modello che si è fermato a metà di una frase (il limite di risposta, una connessione interrotta) non può essere invitato a «continuare» lo stesso testo in modo affidabile. Scrivi invece la parte successiva (*continua da dove si era fermata l'ultima parte*) e unisci le due con
**Unisci alla parte precedente** nel menu della seconda. Si apre una revisione:

- **Unisci i testi con**: una riga vuota, un a capo, uno spazio o niente. Viene preselezionato in base alla fine del testo
  precedente: un paragrafo dopo un testo che chiudeva una frase, uno spazio dopo uno che era stato interrotto.
- L'**ambientazione della scena**, il **Personaggio POV**, i **personaggi presenti** e le **istruzioni** di entrambi i turni, combinati in campi
  che puoi modificare. Ciò che i due turni hanno in comune all'inizio viene mantenuto una sola volta («Scrivi il duello. Sii breve» e «Scrivi il
  duello. Aggiungi la pioggia» danno la prima frase e, su una riga successiva, «Aggiungi la pioggia»).
- **Dati**: ciò che le due parti conservano, valore per valore (per esempio le [variabili](../templates/macros.md) della storia
  e i dati delle estensioni), con l'indicazione se il valore è uguale, diverso o presente solo in una delle parti. La parte unita
  conserva il valore della **parte successiva** (è lì che la storia si trova ora), a meno che tu non scelga per essa il valore della parte
  precedente, oppure lasci il valore fuori. I valori uguali sono nascosti, a meno che tu non chieda di vederli.

![La revisione prima di unire una parte alla precedente](../../images/part-merge-dialog.png)

La parte precedente mantiene il suo posto, il suo riassunto e il modo in cui è stata generata (prompt, modello, tempi); riceve il testo unito,
il ragionamento e le immagini uniti, e le sue parole e i suoi token vengono ricontati. La parte che hai unito viene eliminata (si trova nel
[Cestino](../trash.md)) e ciò che la seguiva prosegue dalla parte precedente. I riassunti che coprono le due parti diventano
obsoleti, come dopo una modifica. La [cronologia](version-history.md#backups-copies-and-the-trash) della parte che è stata unita viene rimossa, e la parte che rimane ha il testo unito come versione **Unito**. La parte non può essere unita quando è la prima parte del libro, o quando la parte che la precede ha
altre continuazioni (swipe della parte): eliminale oppure trasformale prima in un ramo.

<a id="images"></a>

## Immagini

Una parte può avere delle immagini: una mappa, il ritratto di un personaggio, un'illustrazione. Scegli **Immagini** nel menu della parte per aprire
l'elenco delle immagini della parte.

![La finestra Immagini di una parte](../../images/images-dialog.png)

- **Aggiungi immagine** (oppure trascina un file su di essa) carica un'immagine PNG, JPEG, GIF o WebP di al massimo 10 MB. Le immagini WebP vengono
  convertite in PNG al momento del caricamento, perché i file Word e PDF non possono contenere WebP.
- **Didascalia** viene mostrata sotto l'immagine. Può essere vuota.
- **Posizione nella parte** è una griglia 3x3. La colonna è il lato del testo (sinistra, centro, destra), la riga è il punto nel testo:
  in alto è prima del testo, al centro è a metà del testo, in basso è dopo il testo. Fai clic su un quadrato per sceglierlo.
- **Il testo scorre attorno all'immagine** fa sì che il testo scorra attorno all'immagine invece che sopra e sotto di essa. A sinistra o a
  destra, il testo scorre accanto all'immagine. Nella colonna centrale il testo sta su entrambi i lati: alcuni blocchi di testo (circa 400
  caratteri, almeno due blocchi) in quella riga diventano due colonne, la prima parte a sinistra dell'immagine e il resto a
  destra, così il testo si legge lungo la colonna sinistra e prosegue in quella destra. Due immagini nello stesso punto stanno una sopra l'altra
  tra le colonne. Quando il testo non ha spazio per due colonne (un solo paragrafo, oppure i blocchi sono già occupati dalla fascia
  superiore), l'immagine diventa un blocco a sé, centrato.
- **Larghezza** è la larghezza dell'immagine in percentuale rispetto alla larghezza del testo. **Automatico** mantiene la dimensione
  dell'immagine (mai più larga del testo; un'immagine con testo su entrambi i lati è al 30 %). Un'immagine accanto a cui scorre il testo è al massimo al 60 %,
  e una con testo su entrambi i lati al massimo al 40 %, così il testo conserva un po' di spazio.
  L'altezza segue le proporzioni dell'immagine.
- Il pulsante del cestino rimuove l'immagine dalla parte.

![La posizione di un'immagine: al centro, con il testo che scorre attorno](../../images/images-position.png)

**Anteprima come nel visualizzatore** (un pulsante della finestra, e la stessa voce nel menu della parte quando la parte ha delle immagini) mostra la
parte nel modo in cui la mostra il [visualizzatore](publishing.md), con lo stile del testo del libro: le immagini dove le hai messe,
e un interruttore per uno schermo largo o stretto (telefono). Usa il testo nell'editor così com'è ora, salvato o no.

![L'anteprima: il testo su due colonne con l'immagine tra di esse](../../images/images-preview.png)

L'editor della storia, invece, non usa la posizione: mostra le immagini sotto il testo della parte, come un elenco. La posizione
viene usata dal visualizzatore e dalle [esportazioni](export.md#images).

Il punto del testo in cui va un'immagine non dipende da numeri salvati insieme a essa: il testo viene tagliato tra i suoi blocchi (paragrafi,
elenchi, citazioni e blocchi di codice non vengono mai tagliati), così le immagini restano al loro posto quando modifichi il testo. Il centro è il
punto tra due blocchi più vicino alla metà del testo; un'immagine attorno a cui scorre il testo, in basso, viene messa prima
dell'ultimo blocco, in modo che almeno quel blocco scorra accanto a essa. Le immagini nello stesso punto restano nell'ordine dell'elenco; quelle vicine nello stesso punto (e che non fanno scorrere il testo attorno a sé) stanno in fila quando c'è spazio. PDF e Word lo fanno per le immagini che hanno una larghezza.

Le immagini **non fanno parte del testo**. Il modello non le vede mai, non sono nel prompt, non contano come
token e non modificano i [riassunti](summaries.md). Non sono nemmeno Markdown: un link `![](...)` scritto nel
testo non è un'immagine della parte, usa invece **Immagini**.

Da sapere:

- **Rigenera** mantiene le immagini della parte, anche quando la generazione fallisce. **Swipe** scrive una nuova parte
  (una nuova versione accanto a quella vecchia), che parte senza immagini. **Dirama la storia** copia le immagini nella nuova parte.
- Le immagini appartengono al tuo account. Nel [visualizzatore](publishing.md) anche i lettori di un libro pubblicato le vedono, a meno che tu non disattivi
  **Mostra le immagini ai lettori** nella scheda *Informazioni* del libro.
- Un [backup](backups.md) ricorda quali immagini ha una parte, ma non i file delle immagini. Ripristinare un backup in
  un altro account o in un'altra installazione dà parti senza le loro immagini.
- Rimuovere un'immagine da una parte la toglie solo dalla parte. Il file resta ed è ancora elencato nelle
  [Risorse](../resources.md), dove puoi scaricarlo, sostituirlo o eliminarlo. Eliminarlo da lì lo rimuove da ogni
  parte che lo usa. Il file stesso resta nella cartella dei dati.

<a id="summaries"></a>

## Riassunti

Il pulsante **Riassunti** nella barra in basso (a sinistra del menu delle impostazioni ⚙) apre la panoramica dei riassunti del
ramo, dove possono essere modificati, eliminati e uniti in meta-riassunti. Il suggerimento del pulsante mostra quanti
token occupano nel prompt i riassunti in uso. Vedi [Riassunti](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Quanto contesto occupa la storia

Il menu delle impostazioni (⚙) contiene **Token del ramo**. Mostra, prima di generare qualsiasi cosa, quanto del prompt occupa la storia del ramo attivo: una barra per la storia **senza riassunti** (tutte le parti) e **con riassunti** (i riassunti
e le parti successive al più recente), e una tabella con le parti, i token e la quota del **budget del prompt**
(il contesto del modello del libro meno lo spazio per la risposta). Contano solo i riassunti che descrivono ancora la storia;
quelli che non corrispondono più sono indicati per nome e vengono scartati quando si genera una parte. Il lore, il template di sistema e le
istruzioni del turno sottraggono spazio allo stesso budget. Senza un modello con una dimensione del contesto la tabella non ha quote.

![Token del ramo](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Quali voci del lore sono state usate

**Utilizzo del lore** nel menu delle impostazioni (⚙, **Analisi**) mostra quali voci del lorebook del libro sono state usate nelle generazioni e quali non lo sono mai state,
così un lorebook può essere sfoltito in base a ciò che fa davvero e non a naso. Ogni generazione registra quali voci sono entrate nel suo prompt
(e i token di ciascuna); la finestra le somma su tutte le parti:

- **Parti** sceglie che cosa viene conteggiato: il **Ramo attivo**, oppure **Tutti i rami**, cioè ogni ramo e ogni swipe del libro.
- **Dalla parte** e **Alla parte** limitano l'intervallo, con la numerazione dell'indice (la prima parte di un ramo è 1; in tutti i rami il numero indica
  la profondità della parte nell'albero); lasciali vuoti per indicare l'inizio e la fine.
- **Mostra** mantiene le voci che sono state **Mai usata**, **A volte usata** o **Sempre usata** nelle parti conteggiate.

![La finestra Utilizzo del lore](../../images/lore-usage.png)

La tabella ha una riga per ogni voce dei lorebook del libro, a partire dalla più usata: il suo lorebook, se è stata mai, a volte o sempre
usata, in quante parti (tra quelle che hanno una registrazione, con la percentuale), i token che è costata in tutte e per ogni uso, e la prima e
l'ultima parte che l'ha usata. Fai clic su un'intestazione per ordinare. Una voce che in passato è stata usata ma ora non è nei lorebook del libro (eliminata, spostata, oppure
il suo lorebook è disattivato o non appartiene più al libro) resta nell'elenco contrassegnata con *ora non è nel lorebook*; una voce eliminata non ha nome.

Vengono conteggiate solo le parti che hanno una registrazione: una parte scritta a mano, scritta prima che Marginalia tenesse questa registrazione, o scritta quando il libro non aveva
alcun lorebook non ce l'ha, e la finestra indica quante sono. Le voci *Sempre usata* potrebbero essere voci costanti, quelle *Mai usata* sono candidate alla rimozione o
a un filtro migliore; [**Anteprima dell'attivazione**](../lorebooks/entries.md#preview-activation) nell'editor del lorebook mostra perché una voce ora non si attiva.

<a id="text-styles"></a>

## Stili del testo

Il menu delle impostazioni (⚙) nella barra in basso ha **Aspetto → Cambia gli stili del testo**, un menu con una voce per ogni stile, in ordine alfabetico.
Per sapere come creare uno stile, consulta la [guida agli stili](styling-guide.md).
Uno stile decide l'aspetto del testo delle parti: carattere, dimensione, colori, allineamento, titoli... L'applicazione include due
stili che non possono essere modificati: **Normale** (l'aspetto dell'applicazione) e **Libro** (uno stile di lettura simile a quello di un libro, quello che usa il
[visualizzatore](publishing.md)), e puoi crearne di tuoi in [Settings → Styles](../account.md#styles).

- La prima voce, **Predefinito (...)**, segue il tuo *stile predefinito* (quello contrassegnato in *Settings → Styles*, Normale se non
  ne hai scelto nessuno). Un libro nuovo non ha uno stile proprio e mostra questo.
- Scegliendo un'altra voce lo stile viene memorizzato **nel libro**, quindi prevale sullo stile predefinito solo per quel libro; la voce spuntata è
  quella che il libro ha ora. **Predefinito** annulla la scelta.
- Uno stile che elimini viene sostituito dal tuo stile predefinito nei libri che lo usavano.

![Aspetto, Cambia gli stili del testo: gli stili tra cui scegliere](../../images/story-style-menu.png)

Nello stile **Libro** i paragrafi sono giustificati e le parole lunghe vengono sillabate automaticamente, usando il dizionario della
**Lingua** del libro (impostata nella [scheda About](managing-books.md#the-about-tab)). La sillabazione è eseguita dal browser;
per alcune lingue rare non c'è un dizionario e il testo semplicemente non viene sillabato.

I libri che avevano il vecchio interruttore *Change Styles For Text* attivo continuano a mostrare lo stile Libro finché non scegli un'altra voce.

<a id="highlighting-generated-text"></a>

## Evidenziare il testo generato

Il menu delle impostazioni (⚙) ha anche la voce selezionabile **Evidenzia il testo generato**. Quando è attiva, le parole scritte da un modello vengono
evidenziate in ogni parte, così ciò che hai aggiunto o riscritto risalta. Marginalia segue il testo attraverso le
[versioni della parte](version-history.md): ogni versione viene sovrapposta alla precedente, e le parole che hanno in comune conservano
l'autore originale, così una frase che hai scritto tu dentro un testo generato resta tua per quante volte il modello riscriva il resto. Una parte
che non hai mai modificato viene evidenziata per intero; una parte scritta interamente da te non ha nulla di evidenziato. Ciò che ha scritto un agente conta come
scritto dal modello. L'interruttore non viene salvato: si disattiva di nuovo quando la pagina viene riaperta.

Una parte per cui la [cronologia è disattivata](version-history.md) non ha versioni da seguire: viene confrontata con il testo che il modello ha generato
per primo. L'evidenziazione funziona anche sul [telefono](../phone.md).

Lo stesso conteggio fornisce la proporzione: la scheda **Info** del libro ha **Paternità del ramo** con un pulsante **Calcola**, che indica
quale percentuale delle parole del ramo attivo hai scritto tu e quale è stata generata da un modello, e
[l'esportazione](export.md) può terminare il file con una dichiarazione in merito.

![Il testo generato evidenziato e il menu delle impostazioni](../../images/highlight-generated.png)

<a id="commands"></a>

## Comandi

Accanto al menu sotto la storia c'è una **riga di comando**: digita `/` per vedere i comandi, scegline uno e premi **Enter**
(o il pulsante di riproduzione) per eseguirlo. Ciò che un comando restituisce viene mostrato in una piccola finestra sopra la riga. Vedi
[Comandi](../commands/index.md) per come scrivere gli argomenti, che cosa mostra l'aiuto e come interrompere un comando che richiede un
po' di tempo. Per ora la riga di comando è presente solo nella scheda della storia del layout desktop.
<a id="search-and-replace"></a>

## Cerca e sostituisci

Il menu delle impostazioni (⚙) contiene anche **Cancella la cronologia del libro** e **Svuota il cestino della cronologia**, vedi [Cronologia delle versioni](version-history.md#deleting-versions).

Il menu delle impostazioni (⚙) contiene anche **Cerca e sostituisci**, che modifica in una sola volta una parola, un nome o una frase in tutta la storia. La finestra ha un campo **Cerca** e un campo **Sostituisci con** e queste opzioni:

![Il menu delle impostazioni con Cerca e sostituisci](../../images/story-settings-menu.png)

![La finestra Cerca e sostituisci con una ricerca digitata](../../images/search-replace-dialog.png)

| Opzione | Predefinito | Significato |
|---|---|---|
| **Cerca con regex** | disattivata | Il testo da cercare è un'[espressione regolare](../regular-expressions.md) e la sostituzione può usarne i gruppi (`$1`). Altrimenti il testo viene cercato così com'è stato digitato. |
| **Distingui maiuscole e minuscole** | attivata | Un testo viene trovato solo con le maiuscole e le minuscole che hai digitato (*Marco* non trova *marco*). Se è disattivata, la differenza non conta. Bloccata finché **Cerca con regex** è attiva. |
| **Cerca nei riassunti** | attivata | Vengono cercati e modificati anche i [riassunti](summaries.md). |
| **Cerca in tutti i rami** | disattivata | Vengono cercati tutti i [rami](branches-and-story-tree.md), altrimenti solo quello attivo. |
| **Riconvalida tutti i riassunti** | attivata | Dopo la sostituzione ogni [riassunto](summaries.md) del libro torna valido, vedi sotto. |

Con un'espressione regolare le maiuscole e le minuscole contano sempre come le hai digitate: per ignorarle, comincia con `(?i)`. Premi **Cerca** (il pulsante a destra dei campi; sul telefono, sotto di essi). La barra di avanzamento mostra a che punto è la ricerca e **Interrompi** accanto a essa la ferma. Una ricerca non modifica nulla.

La tabella elenca ogni parte della storia e ogni riassunto che contiene una corrispondenza, con il suo tipo e il suo id. Apri una riga per vedere le corrispondenze al suo interno: il testo intorno alla corrispondenza così com'è e come sarà dopo la sostituzione. Una corrispondenza o una sostituzione troppo lunga per essere mostrata è scritta come *[testo cercato]* o *[testo sostitutivo]*.

![Le corrispondenze di una ricerca, con la prima parte aperta](../../images/search-replace-found.png)

Premere **Enter** nel campo **Cerca** o **Sostituisci con** equivale a premere **Cerca**.

Quando la ricerca è terminata, i campi e le opzioni sono bloccati e il pulsante **Sostituisci** è attivo. **Cerca di nuovo** dimentica ciò che è stato trovato e sblocca la finestra, così puoi cambiare la ricerca. **Sostituisci** modifica la storia: la finestra resta completamente bloccata (nemmeno **Interrompi** funziona) finché l'operazione non è finita, poi torna vuota. Le parti sostituite vengono segnate come modificate, come se le avessi modificate tu.

Una sostituzione nel testo che un [riassunto](summaries.md#when-summaries-become-outdated) descrive renderebbe il riassunto obsoleto. Con **Riconvalida tutti i riassunti** attivata, Marginalia ricalcola il valore di controllo di ogni riassunto del libro (anche quelli di tutti i rami, quelli che la sostituzione non ha toccato e quelli che erano già obsoleti), così che tutti siano validi al termine. Questo rende valido anche un riassunto obsoleto senza che il suo testo venga esaminato, quindi usala quando sai che i riassunti dicono ancora la cosa giusta.

Con l'opzione disattivata vengono aggiornati solo i riassunti coperti dalla ricerca. Quelli che la ricerca non copre (i riassunti dei rami che non vengono cercati, che condividono le parti precedenti con il ramo attivo; oppure tutti, quando i riassunti non vengono cercati) diventano obsoleti. Se ci sono riassunti di questo tipo, Marginalia ti dice quanti sono e chiede se proseguire. Un riassunto già obsoleto resta tale.

![L'avviso sui riassunti che diventerebbero obsoleti](../../images/search-replace-warning.png)

Nel [layout per telefono](../phone.md) la stessa finestra ha i campi e i pulsanti uno sotto l'altro, e la tabella ha una sola colonna che mostra il tipo e l'id, e sotto di essi la corrispondenza e la sostituzione.

La [panoramica dei riassunti](summaries.md#search-and-replace-in-the-summaries) ha la stessa finestra, solo per i riassunti.

La stessa ricerca e sostituzione può essere eseguita dalla [riga di comando](../commands/index.md#commands-that-come-with-marginalia) con `/search-replace-parts`; prima di sostituire, chiede conferma.

<a id="importing-into-the-book"></a>

## Importare nel libro

Il menu delle impostazioni (⚙) contiene **Importa** (sotto **Importazione ed esportazione**). È la finestra della scheda Books che crea un nuovo libro da un file (vedi [Gestire i libri](managing-books.md#creating-a-book)), ma per il libro in cui ti trovi: le parti vengono invece **aggiunte alla storia**. La **Source** è una tra queste: lo zip di file `.md`, un documento (Word, LibreOffice, RTF, Markdown, testo semplice, EPUB), lo zip di un vault di Obsidian o lo zip di un progetto Scrivener; ognuna ha lo stesso testo e le stesse opzioni che ha lì (le parole per parte e il livello di titolo dei capitoli), e una riga indica che cosa produrrà l'importazione. Le chat di SillyTavern e LM Studio non sono disponibili: sono un albero di rami, che non può trovare posto in mezzo a una storia.

**Inserisci le parti** indica dove vanno:

- **Alla fine della storia**: dopo l'ultima parte del ramo attivo (la prima parte di un libro vuoto).
- **Prima di una parte** o **Dopo una parte**: scegli la parte dall'elenco (i numeri sono le posizioni nel ramo attivo, compreso l'inizio del testo). Le parti vengono inserite tra due parti: tutto ciò che seguiva quel punto, con tutti i suoi rami, segue le nuove parti, e nessuna parte viene modificata o rifatta. La fine della storia resta dov'era (la storia è più lunga di altrettante parti). I riassunti che coprono quel punto diventano obsoleti, perché descrivono la storia senza le nuove parti: la finestra dei [riassunti](summaries.md) li mostra e li rifà.

![La finestra di importazione di un libro](../images/book-import-into.png)

Le parti di un archivio sono i file nell'ordine dei loro nomi, con i numeri all'interno dei nomi confrontati come numeri (`2.md` prima di `10.md`), anche nelle cartelle dell'archivio. Le cartelle, i file nascosti (`.name`), la cartella `__MACOSX` e i file che non sono `.md` vengono saltati. Il file è il testo della parte così com'è, non viene inviato al modello e non viene modificato; tutte le parti contano come scritte da te.

L'importazione mostra una barra di avanzamento con il numero di parti completate. **Interrompi** la termina dopo la parte che si sta salvando: le parti già aggiunte restano nella storia (l'importazione non viene annullata) e un messaggio indica quante ne sono state importate.

<a id="after-an-import"></a>

### Dopo un'importazione

Quando le parti sono nel libro, una finestra **Importazione terminata** propone le due operazioni che rendono più facile scrivere una storia lunga (un libro appena importato come nuovo viene aperto per primo, e la finestra compare davanti a esso). Entrambe si trovano anche nel menu delle impostazioni (⚙, **Analisi**), quindi si possono fare più tardi o di nuovo:

- **Create summaries...** scrive i riassunti di ciò che è stato importato, vedi [Create summaries](summaries.md#create-summaries). Fallo per primo: un agente blocca il libro mentre lavora.
- **Take lore notes with an agent...** avvia un [agente](../agents.md) che legge la storia e scrive i personaggi, i luoghi, le cose e i termini che trova come voci del lorebook del libro, vedi [Lore notes](../agents.md#lore-notes-of-an-imported-book).

**Non ora** chiude la finestra senza fare nessuna delle due cose.

![La finestra dopo un'importazione](../../images/import-finished.png)

La stessa importazione in un lorebook è descritta in [Importazione ed esportazione](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Esportare la storia

Il menu delle impostazioni (⚙) contiene anche **Esporta la storia**, che salva il ramo attivo come file di testo, Markdown, HTML, Word, PDF o EPUB. Vedi [Esportare un libro](export.md).

<a id="what-the-model-gets"></a>

## Che cosa riceve il modello

Per ogni nuova parte Marginalia invia:

1. Il **master template** come messaggio di sistema: ruolo, voci del [lorebook](../lorebooks/index.md), punto di vista, tempo verbale, stile e [riassunti](summaries.md). Il jailbreak prompt dell'[inference provider](../inference-providers.md#general-settings), se attivato, viene per primo.
2. Le parti precedenti del ramo attivo come risposte precedenti del modello stesso, tante quante ne entrano nel [limite di contesto](../protocols.md#limits), dalla più recente. Le parti più vecchie che non ci stanno vengono escluse (a meno che un [riassunto](summaries.md) non le copra).
3. Il **user prompt** con le istruzioni per la nuova parte.

*Mostra il prompt* su una qualsiasi parte mostra esattamente ciò che è stato inviato. Per i template, vedi [Book prompts](prompts.md).
