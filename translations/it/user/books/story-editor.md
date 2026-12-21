---
label: Editor della storia
order: 90
---

# Editor della storia

La scheda **Storia** di un libro è il posto in cui si scrive. Mostra le parti del [ramo attivo](branches-and-story-tree.md)
dall'inizio alla fine.

![L'editor della storia](../../images/hero-story-editor.png)

Questa pagina descrive il layout su computer. Su un telefono la storia è su una sola colonna, con la struttura in un pannello a scomparsa, vedi
[Usare Marginalia su un telefono](../phone.md#the-story).

| Area | |
|---|---|
| **Struttura** (a sinistra) | Una voce per ogni parte, `#1`, `#2`... con l'ID della parte nel database. Fai clic su una voce per scorrere fino alla parte (se non è ancora caricata, prima vengono caricate le parti che la precedono). L'intestazione mostra quante parti ha il ramo. Una parte che ha un [riassunto](summaries.md) ha una piccola icona di documento dopo la sua voce. L'estensione [Chapter Marker](../extensions/chapter-marker.md) mostra qui i titoli dei capitoli. |
| **Lorebook** (a sinistra, accanto a Struttura) | Uno sguardo al lore del libro, con una casella di ricerca e la modifica rapida del testo di una voce, vedi [La scheda del lorebook](#the-lorebook-tab). |
| **Annotazioni** (a sinistra, accanto a Struttura) | Le [note](annotations.md) sui passaggi della storia, per l'intero libro. |
| **Pianificatore** (a sinistra, accanto a Struttura) | Le scene che pensi di scrivere, un elenco che compili a mano, vedi [La scheda del pianificatore](#the-planner-tab). |
| **Storia** (al centro) | Il testo di ogni parte, con il suo menu (☰) e i suoi metadati a destra, e sotto la storia la barra inferiore. |
| **Barra inferiore** | Il pulsante **Riassunti** (icona a elenco) e il menu delle impostazioni (⚙) a sinistra, la riga di comando e il pulsante **+** a destra. |

Ecco come si presenta un libro nuovo. Tutti questi elementi sono schede che puoi disporre come preferisci, storia compresa, vedi
[Disporre le schede](#arranging-the-tabs). Il divisore tra la barra laterale e la storia si può trascinare: Marginalia
ricorda dove l'hai lasciato (la posizione è salvata con il libro) e lo rimette lì quando riapri il libro.

La storia si apre sempre in fondo, sulla parte più recente. Un libro lungo non viene disegnato tutto in una volta: vengono caricate solo le ultime parti,
e quelle precedenti si aggiungono sopra man mano che scorri verso l'alto, senza spostare la parte che stai leggendo. Le parti all'altro
capo vengono rimosse di nuovo, così non ne restano caricate più di quante ne indica l'impostazione **Parti caricate insieme nella storia** del tuo
[account](../account.md) (se è vuota, vengono caricate tutte). Se scorri più velocemente di quanto arrivino le parti, un avviso *Loading
earlier parts* (o *later parts*) sul bordo indica che ce ne sono altre. Se fai clic su una parte nella struttura, o ne trovi una
con la ricerca, vengono caricate le parti che la circondano; quando inizi una nuova parte torni alla fine della storia.

<a id="searching-the-story"></a>

### Cercare nella storia

Sopra la struttura c'è un campo di ricerca per il testo del **ramo in cui ti trovi** (la ricerca dell'albero della storia
cerca in tutti i rami). Poiché un libro lungo non viene caricato tutto in una volta, la ricerca del browser (Ctrl+F) non può trovare
il testo nelle parti non caricate; questa invece sì.

- Scrivi quello che cerchi; la ricerca parte quando smetti di digitare. Se scrivi più parole, devono trovarsi tutte nella stessa parte, una frase
  va tra virgolette doppie (`"old key"`) e `*` sta per qualsiasi sequenza di caratteri (`light*house`). Maiuscole e minuscole non fanno differenza.
- Ogni punto in cui compare una parola è una corrispondenza, e le corrispondenze sono numerate lungo tutto il ramo. Sotto il campo vedi
  *Match 3 of 27, in part #5* e una barra che mostra a che punto sei. La storia scorre fino alla corrispondenza e carica le parti che la circondano
  se non sono già caricate.
- I pulsanti **su** e **giù** portano alla corrispondenza precedente e a quella successiva (dopo l'ultima si ricomincia dalla prima).
  **Enter** nel campo fa la stessa cosa del pulsante giù, **Shift+Enter** quella del pulsante su.
- Tutte le corrispondenze nelle parti caricate sono evidenziate nel testo, e quella in cui ti trovi ha un colore più intenso. Svuota il
  campo per togliere l'evidenziazione.

Sul telefono la ricerca si trova nel pannello della struttura; il pannello si chiude quando mostra una corrispondenza, riaprilo per passare alla successiva.

<a id="the-lorebook-tab"></a>

### La scheda del lorebook

La scheda **Lorebook** della barra laterale mostra il lore del lorebook del libro senza lasciare la storia, così non devi
cambiare scheda per controllare cosa dice una voce o per correggerne una parola. Viene riletta ogni volta che torni alla scheda *Storia*, quindi
le modifiche fatte nella scheda *Lorebook* del libro si vedono subito.

- La **casella di ricerca** in alto mostra solo le voci che contengono il testo nel nome, nel contenuto, nella nota o nel filtro (maiuscole e minuscole non fanno differenza).
- La **penna** di una voce apre una piccola finestra con il nome, l'indicazione se la voce è usata, il filtro e il modo in cui viene cercato, la
  classificazione dei contenuti, il contenuto (con le sue [sezioni](../lorebooks/entries.md#sections), una alla volta) e la nota; **Salva** li scrive (i tag, l'ordine e le impostazioni di attivazione si modificano nella scheda *Lorebook* del libro). Non si può
  modificare nulla mentre un agente lavora sul lorebook.
- Il **pulsante di espansione** (⤢) apre l'[editor del lorebook a schermo intero](../lorebooks/lorebooks.md#editing-in-full-screen) (solo su computer): quello
  accanto alla casella di ricerca lo apre sul lorebook, quello di una voce su quella voce, quello di un sotto-lorebook (con *Includi i sotto-lorebook*) su
  quel lorebook. La scheda viene ricaricata quando chiudi l'editor.

- Ogni voce è una riga con il nome e la penna; la freccia la apre per mostrarne il **contenuto** (visualizzato come Markdown) e il **testo che la attiva** (il
  *Testo/pattern di filtro*, con un avviso quando è un'espressione regolare). Una voce con
  [sezioni](../lorebooks/entries.md#sections) mostra ciascuna di esse sotto il suo nome e la sua classificazione dei contenuti, e una voce classificata mostra la sua
  **Classificazione dei contenuti**.
- **Includi i sotto-lorebook** mostra il lorebook e ciascuno dei suoi sotto-lorebook (e i loro, a qualsiasi profondità) in righe separate, con le rispettive voci
  sotto; fai clic sulla freccia di un lorebook per nasconderne le voci. Senza questa opzione sono elencate solo le voci del lorebook del libro.
- Le voci e i lorebook disattivati (non vengono usati per la storia) sono mostrati in tono attenuato.
- Un libro senza lorebook mostra invece un avviso.

![La scheda Lorebook con due voci aperte](../../images/story-lorebook-tab.png)

![Una voce con due sezioni nella scheda Lorebook: Unnamed e Diary, classificata Mature](../../images/lorebook-tab-sections.png)

Come ogni scheda dell'editor, può essere trascinata fuori in un pannello a sé, vedi sotto.
<a id="the-planner-tab"></a>

### La scheda Pianificatore

La scheda **Pianificatore** è un elenco delle scene che vuoi far attraversare alla storia, nell'ordine che preferisci. Ogni scena contiene i dettagli di un turno che
la scrive: un **titolo** per l'elenco, l'**ambientazione della scena**, il **Personaggio POV**, i **personaggi presenti** e le **istruzioni**, gli stessi quattro
campi del modulo per un nuovo turno.

![La scheda Pianificatore con quattro scene, di cui la prima già scritta](../../images/planner-tab.png)

- **Aggiungi scena** apre un modulo per una nuova scena, che finisce in fondo all'elenco. La penna modifica una scena, le frecce la spostano in su o in giù, il cestino la elimina.
- Il **+** nella riga di una scena **inserisce una nuova scena** subito sotto, tra quella scena e la successiva.
- Il pulsante di unione di una scena **la unisce con la successiva**: si apre un modulo con i dettagli di entrambe già accostati (i due titoli, le ambientazioni
  e le istruzioni una sotto l'altra, i personaggi presenti di entrambe, il Personaggio POV della prima; quando la seconda scena ne ha un altro, il modulo
  indica quale). Cambia quello che non va e premi **Unisci** (o <kbd>Ctrl/Cmd+Enter</kbd>): le due scene diventano una sola, al posto della prima. Risulta
  fatta solo se lo erano entrambe.
- **Importa dal ramo** aggiunge una scena per ogni parte del ramo su cui si trova il libro (dalla prima alla più recente) che ha i dettagli del turno: la sua
  ambientazione della scena, il Personaggio POV, i personaggi presenti e le istruzioni, con la prima riga delle istruzioni come titolo. Le parti senza dettagli del turno
  vengono tralasciate, e le scene si aggiungono dopo quelle che hai già, non fatte. Usalo per pianificare la riscrittura di una storia che hai scritto: importa, unisci i turni
  che vanno insieme, inserisci quello che manca, poi scrivi le scene su un nuovo ramo o in una copia del libro.
- La casella davanti a una scena indica che è **fatta** (scritta): il titolo è barrato e la scena è attenuata. Niente lo controlla al posto tuo: spuntala
  quando hai scritto la scena. La riga sopra l'elenco conta quante sono fatte.
- **Fai clic su una scena** per mettere i suoi dettagli nel **modulo per un nuovo turno** (il modulo si apre, con l'ambientazione, il POV, i personaggi presenti e le istruzioni della
  scena al suo interno; quello che c'era viene sostituito) e premi **Genera** quando sei soddisfatto. Sul telefono prima si chiude il cassetto.
- **Scrivi automaticamente** scrive le prossime scene non ancora fatte, una dopo l'altra, nel loro ordine, senza che tu debba fare
  clic su niente. Scegli quante (per impostazione predefinita, tutte). Ogni scena passa per l'intero ciclo di una parte che generi: la parte viene
  generata dai dettagli della scena, poi si esegue [ciò che segue una parte generata](#what-follows-a-generated-part) (l'annotazione
  automatica e la riscrittura, i traduttori, i tracker, l'audio, secondo le impostazioni del libro), la scena viene spuntata come fatta e inizia
  la successiva.
  - **Riassumi durante la scrittura** (attivo per impostazione predefinita) evita che il prompt perda le scene più vecchie: dopo una scena, quando le parti
    senza un [riassunto](summaries.md) superano in totale il valore di **Summarize when the text without a summary is over**, vengono
    riassunte, ma almeno il valore di **Keep the newest text without a summary** resta com'è. I riassunti finiscono sempre alla fine di una
    parte. Unire i vecchi riassunti in [meta riassunti](summaries.md#meta-summaries) spetta ancora a te.
  - **Pausa** sulla sua voce nel [pannello delle esecuzioni](#the-panel-of-the-runs) lascia terminare il lavoro in corso (la scena, o il passaggio
    dopo la sua parte), poi si ferma prima del passaggio o della scena successiva; **Riprendi** prosegue. Trattiene anche ciò che segue la parte della scena: metti in pausa
    mentre una scena viene scritta per leggerla prima della sua annotazione, oppure durante l'annotazione per correggere le note prima della riscrittura.
    Un **Riprendi** su una delle due voci fa proseguire entrambe.
  - Non si avvia finché un passaggio successivo a una parte aspetterebbe un tuo intervento: l'annotazione automatica che chiede conferma prima di aggiungere le note,
    o una riscrittura che chiede conferma prima di essere applicata. Prima lascia che il libro le accetti senza chiedere (oppure disattivale); il messaggio indica
    i passaggi.
  - L'esecuzione è una sola voce del [pannello delle esecuzioni](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, e il suo **Interrompi** la ferma
    dove si trova: le scene scritte fino a quel momento restano spuntate, la scena in corso non viene spuntata (la sua parte resta nella storia). Anche chiudere la
    pagina la ferma, così come un passaggio che fallisce; un messaggio indica quante scene sono state scritte.

  ![Scrivi automaticamente: quante scene, e i riassunti lungo il percorso](../../images/planner-write-automatically.png)
- Le scene sono salvate con il libro, quindi si trovano anche nei suoi backup e nelle sue copie. Anche un modello può aggiungere scene: la [procedura guidata per la trama](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  dell'estensione Arc Outline e un [agente](../agents.md) possono leggere e modificare il pianificatore con i [comandi](../commands/index.md#the-planner); l'elenco
  mostra subito ciò che hanno aggiunto.

![Il modulo per una nuova scena](../../images/planner-scene-dialog.png)

![Un clic su una scena compila il modulo per un nuovo turno con i suoi dettagli](../../images/planner-new-turn.png)

Come ogni scheda dell'editor, può essere trascinata fuori in un pannello tutto suo, vedi più avanti.

<a id="arranging-the-tabs"></a>

### Disporre le schede

L'editor è un insieme di schede: la **Storia** vera e propria (le parti e la barra inferiore sotto di esse), la **Struttura**, il **Lorebook** e le
schede aggiunte dalle [estensioni](../extensions/index.md) (Characters, Arcs, Side Query...). Trascina una scheda per la sua intestazione per
ridisporle (solo su computer; il telefono mantiene un'unica colonna con la struttura in un cassetto). Un nuovo libro ha la Struttura e il Lorebook in un pannello
a sinistra e la Storia in una colonna a sé a destra; puoi mettere la storia dove vuoi, per esempio al centro con la
struttura da un lato e il lore dall'altro, oppure sopra la struttura:

- Rilasciala su una delle strisce tratteggiate che compaiono sopra, tra e sotto i pannelli di una colonna per **staccarla** in un
  pannello tutto suo in quella colonna; i pannelli di una colonna sono impilati uno sotto l'altro.
- Rilasciala su una delle strisce alte a sinistra, a destra o tra le colonne per **staccarla di lato**: ottiene una
  colonna tutta sua, accanto alle altre. Allarga l'editor con i divisori per fare spazio ad altre colonne.

I pannelli e le colonne sono separati da divisori: trascinali per dare a ogni pannello lo spazio che ti serve. Le dimensioni vengono salvate
con la disposizione.

![La barra laterale con Characters in una colonna a sé e Side Query sotto](../../images/story-editor-tabs.png)

- Rilasciala sull'intestazione delle schede o sul corpo di un altro pannello per **unirti** a quel pannello (rilasciandola su una scheda finisce prima di
  quella scheda, rilasciandola sul corpo finisce per ultima). Un pannello che perde la sua ultima scheda scompare, e lo stesso succede a una colonna senza pannelli.

La disposizione e le dimensioni vengono salvate con il libro, quindi restano le stesse alla successiva apertura e in ogni browser, e così pure la scheda che ogni
pannello mostra. Una scheda di un'estensione non caricata conserva il suo posto per quando
l'estensione tornerà.

La storia è sempre da qualche parte: la sua scheda non può essere chiusa, e una scheda che si trova in un pannello insieme ad altre è nascosta
mentre ne è selezionata un'altra. Qualsiasi cosa mostri una parte riporta in primo piano la storia: fare clic su una voce della struttura, su un risultato della
ricerca, scegliere un ramo nell'[albero della storia](branches-and-story-tree.md) e avviare una generazione selezionano prima la scheda **Storia**.
Mentre una generazione prepara il suo prompt (di solito pochi secondi) le altre schede sono disattivate; una volta che il modello scrive, sono
di nuovo utilizzabili, vedi [più avanti](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Ridurre a icona le schede

Ogni scheda, tranne quella della storia, ha un piccolo pulsante **⌄** (una freccia verso il basso) accanto al nome. Serve a **ridurre a icona** la scheda: la scheda lascia il suo pannello (un pannello
le cui schede sono tutte ridotte a icona scompare temporaneamente) e in una barra sul bordo dell'editor compare la sua icona rotonda, un cerchio colorato con un disegno (un elenco per
la struttura, un libro per il lorebook, un fumetto per le annotazioni, una lente d'ingrandimento per Side Query e così via; una scheda di
un'estensione priva di disegno riceve una o due lettere). Passa il puntatore sull'icona per vedere di quale scheda si tratta. Nulla viene chiuso: la scheda conserva ciò che stava mostrando. Fai clic sull'icona
e la scheda torna nel pannello e nella posizione tra le schede in cui si trovava, e viene mostrata.

La barra è presente finché c'è almeno una scheda ridotta a icona. Il pulsante in cima (le frecce circolari) sposta la barra sul lato successivo
dell'editor, in senso orario: sinistra, alto, destra, basso. La storia non può essere ridotta a icona, quindi sullo schermo c'è sempre qualcosa.

![Schede ridotte a icona nella barra sul bordo dell'editor](../../images/story-minimized-tabs.png)

Le icone sono in ordine alfabetico secondo i nomi delle schede finché non lo cambi: trascina un'icona sopra un'altra e ne prenderà
il posto. Quali schede sono ridotte a icona, dove si trova la barra e l'ordine delle icone vengono salvati con il libro, insieme alla disposizione e alle dimensioni.

<a id="maximizing-a-tab"></a>

### Ingrandire una scheda

Fai **doppio clic** sul nome di una scheda e questa occuperà da sola l'intero editor: le altre schede, gli altri pannelli e la barra delle schede
ridotte a icona vengono temporaneamente nascosti. Fai di nuovo doppio clic e tutto torna come prima, con gli stessi pannelli, le stesse dimensioni e
le stesse schede mostrate. Anche aprendo un'altra scheda (dal menu o con una scorciatoia da tastiera) torna tutto com'era. L'ingrandimento non viene salvato
con il libro: un libro riaperto mostra tutti i suoi pannelli.

<a id="the-default-arrangement"></a>

### La disposizione predefinita

Un nuovo libro si apre con la disposizione standard (la struttura, il lorebook e le annotazioni a sinistra, la storia a
destra). Per rendere standard la tua disposizione, sistema le schede come preferisci (pannelli, dimensioni, schede ridotte a icona, lato
della barra) e scegli **Salva il layout come mio predefinito** nel menu delle impostazioni (⚙) della storia. Ogni libro che non ha una disposizione
propria (cioè un libro che non hai riorganizzato) si aprirà allora con quella; un libro che hai sistemato mantiene la sua disposizione. La disposizione predefinita
è conservata nelle tue impostazioni utente.

Per tornare alla disposizione predefinita, scegli **Ripristina il layout predefinito** nel menu delle impostazioni (⚙) della storia e conferma. Si tratta di
quella che hai salvato, oppure di quella standard se non ne hai salvata nessuna. Vengono soltanto rimesse a posto le schede (e dimenticate le dimensioni e ciò che è
ridotto a icona): i tuoi testi, la scheda mostrata da ciascun pannello e le schede delle estensioni restano, queste ultime nel primo pannello.

<a id="writing-the-next-part"></a>

## Scrivere la parte successiva

1. Fai clic su **+** nell'angolo in basso a destra. Si apre il pannello *Istruzioni del nuovo turno*.
2. Compila i campi. Sono tutti facoltativi, ma il modello ha bisogno di almeno qualche indicazione:

   | Campo | |
   |---|---|
   | **Ambientazione della scena** | Dove e quando si svolge la parte, per esempio *Il faro, una notte di tempesta nel tardo autunno*. |
   | **Personaggio POV** | Dal punto di vista di chi è scritta la parte. |
   | **Personaggi presenti** | Chi è in scena, e in quale stato. |
   | **Istruzioni** | Che cosa deve succedere in questa parte. |

   *Ambientazione della scena*, *Personaggio POV* e *Personaggi presenti* vengono compilati a partire dall'ultima parte, quindi modifichi soltanto
   ciò che cambia. *Istruzioni* è vuoto ogni volta.
3. Fai clic su **Genera**.

![Il pannello Istruzioni del nuovo turno](../../images/new-turn-instructions.png)

La nuova parte compare in fondo e si riempie man mano che il modello scrive. Con i [modelli di ragionamento](../inference-providers.md#reasoning-models)
compare prima il ragionamento, sotto **Mostra il ragionamento**.

Mentre una parte viene generata, il pulsante **+** diventa un pulsante rosso **Interrompi**. Interrompendo, il testo scritto
fino a quel momento viene conservato come parte.

<a id="while-a-part-is-generated"></a>

### Mentre una parte viene generata

Per i primi secondi, mentre il prompt viene composto a partire dal libro, l'intera finestra del libro resta in attesa. Appena il modello inizia
a scrivere, sono bloccate soltanto la nuova parte e le parti che la precedono:

- **La nuova parte** non si può toccare finché non è terminata: nessuna modifica, nessun menu.
- **Le parti che la precedono** restano dove sono: puoi modificarle, annotarle e abbozzarle di nuovo, ma non eliminarle, unirle o diramarle, e la
  storia resta sul suo ramo (nessuno swipe, nessun cambio di ramo). Una modifica a una parte precedente, o al lore, non raggiunge la
  parte in fase di scrittura: il suo prompt è già stato composto. Vale per ciò che viene dopo.
- **Tutto il resto è libero**: il lore, le impostazioni e il prompt del libro, le schede della barra sinistra (side query, struttura dell'arco, note...),
  la barra dei comandi. Una richiesta al modello attende una connessione libera del modello se la generazione occupa l'unica disponibile.
- **In attesa**: un secondo turno, la ricerca e sostituzione, un'importazione nel libro e l'eliminazione di massa. Anche le schede dell'albero e dei backup attendono.

Ciò che la finestra mostra in grigio viene rifiutato anche quando a chiederlo è un comando, un agente o un'estensione: Marginalia indica che cosa lo impedisce
(*This is in use: …*).

**Uscire dal libro interrompe la generazione.** Il pulsante di uscita chiede prima conferma; *Sì* equivale a **Interrompi**: ciò che è arrivato viene conservato. Chiudere
la scheda del browser ha lo stesso effetto, e il browser chiede conferma prima che la scheda venga chiusa o ricaricata mentre viene generata una parte. Una breve perdita
della rete, o un portatile chiuso per un minuto, non equivalgono a uscire: la pagina torna e mostra ciò che è arrivato nel frattempo.

Quando il modello restituisce un errore (server non raggiungibile, chiave API errata, contesto troppo lungo...), l'errore viene mostrato.
Se non è ancora arrivato alcun testo, la storia resta com'era: una nuova parte o un nuovo swipe vengono rimossi e una parte rigenerata recupera il
testo precedente. Il testo arrivato prima dell'errore viene conservato, come con **Interrompi**. Risolvi il problema e
genera di nuovo.

Il modo in cui i campi entrano nel prompt è stabilito dallo [User Prompt](prompts.md#user-prompt) del libro. Con lo user
prompt predefinito, il modello li riceve come *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* e *Plot Specifications for the Next Part*.

!!!
Il testo è scritto in Markdown: `*italics*`, `**bold**`, `# Heading` e così via vengono mostrati formattati. Una parte con un
titolo `#` è un capitolo per l'estensione [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Abbozzare le istruzioni

Non sai che cosa dovrebbe succedere dopo? **Abbozza le istruzioni**, sotto il campo *Istruzioni* del pannello, lascia che sia il modello a scrivere
le istruzioni al posto tuo, come le scriveresti tu. Si apre una finestra con:

| | |
|---|---|
| **Indicazioni** | Di che cosa deve trattare la parte: un'idea di massima, una direzione («lei lo affronta a proposito della lettera»), oppure niente del tutto, e il modello continua la storia dove porta. All'inizio contiene ciò che hai già digitato in *Istruzioni*. |
| **Piano della storia** | Solo quando qualcosa ne fornisce uno. L'[Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) lo fa, con i dati del capitolo corrente. È di sola lettura; il modello lo segue. |

**Abbozza le istruzioni** avvia il modello e trasmette la risposta man mano in **Istruzioni abbozzate**, che puoi modificare o svuotare
prima di proseguire; **Abbozza di nuovo** fa un altro tentativo, **Interrompi** conserva ciò che è arrivato. Nulla viene modificato finché non fai clic su
**Usa come istruzioni**: a quel punto il testo sostituisce le *Istruzioni* del pannello (gli altri campi non vengono toccati) e il pannello si riapre,
pronto per **Genera**.

Il modello riceve la storia fino a quel punto (la parte più vecchia sotto forma di [riassunti](summaries.md), come in una generazione), l'ambientazione della scena, il POV e
i personaggi presenti indicati nel pannello, il lore dell'ultima parte, le tue istruzioni più recenti come esempi di come le scrivi, le tue
indicazioni e il piano. Non vede le voci del lorebook che un nuovo turno attiverebbe. La richiesta è
l'[impersonate prompt](prompts.md#impersonate-prompt). Il modello è quello del libro; abbozzare consuma token come qualsiasi richiesta.

![Abbozzare le istruzioni del turno successivo](../../images/impersonate-dialog.png)

La stessa cosa si fa con il comando [`/impersonate`](../commands/index.md), che restituisce il testo. Gli [agenti](../agents.md) non lo ricevono: scrivono
la storia con istruzioni proprie.
<a id="the-settings-menu"></a>

## Il menu delle impostazioni

Il menu delle impostazioni (⚙) nella barra in basso raggruppa ciò che agisce sull'intera storia. **Cerca e sostituisci** è in cima; il resto si trova in sottomenu
(anche sul telefono, tranne le voci riservate al desktop):

| Sottomenu | Voci |
|---|---|
| **Aspetto** | **Cambia gli stili del testo**, **Evidenzia il testo generato** e **Annotazioni a margine** (solo desktop, l'ultima) |
| **Analisi** | **Annota un intervallo di parti con l'IA**, **Crea riassunti**, **Prendi appunti sul lore con un agente**, **Annotazione automatica**, **Elenco di frasi da sorvegliare**, **Token del ramo**, **Utilizzo del lore**, **Statistiche** |
| **Importazione ed esportazione** | **Importa**, **Esporta la storia** (e le voci delle estensioni che importano o esportano, come **Esporta le istruzioni**) |
| **Pulizia** | **Cancella la cronologia del libro**, **Svuota il cestino della cronologia**, **Eliminazione di massa** |
| **Layout** (solo desktop) | **Salva il layout come mio predefinito**, **Ripristina il layout predefinito** |

Le voci aggiunte dalle [estensioni](../extensions/index.md) si trovano nel sottomenu più adatto, oppure in fondo al menu. I tasti associati alle voci sono in
*Settings → Keyboard shortcuts*, dove ogni voce è indicata insieme al suo sottomenu (*Analisi › Statistiche*). Le sezioni seguenti spiegano dove si trova ogni voce.

<a id="the-part-menu"></a>

## Il menu della parte

Ogni parte ha un menu (☰) nell'angolo in alto a destra. **Modifica**, **Scarta le modifiche**, **Rigenera**, **Swipe**, **Riscrittura**, **Cronologia** e **Immagini** sono
direttamente nel menu, **Elimina** è l'ultima voce e il resto è suddiviso in quattro sottomenu: **Annotazioni** (*Annota la parte*, *Annota con l'IA*), **Riassunto**
(*Genera riassunto* / *Mostra il riassunto*, *Elimina il riassunto*), **Ispeziona** (*Mostra il prompt*, *Confronta il prompt*, *Utilizzo dei token*, *Utilizzo del lore*) e **Rami e unione** (*Dirama la storia*,
*Unisci alla parte precedente*). Un sottomenu che non contiene nulla per quella parte non viene mostrato. Il Reviewer aggiunge il suo sottomenu **Revisione** dopo *Riassunto*. Le voci:

| Voce | |
|---|---|
| **Modifica** | Trasforma il testo in un campo modificabile. **Salva** (la stessa voce di menu) lo salva. Anche l'avvio di una generazione o l'uscita dalla scheda salvano le modifiche aperte. |
| **Scarta le modifiche** | Solo mentre il testo è in modifica: chiude il campo senza salvare, e la parte conserva il testo dell'ultimo salvataggio. Se hai cambiato il testo, prima ti viene chiesta conferma. |
| **Rigenera** | Scrive di nuovo l'ultima parte, sostituendone il testo. Solo sull'ultima parte. |
| **Swipe** | Scrive un'altra versione dell'ultima parte e conserva quella precedente come ramo separato. Solo sull'ultima parte. Vedi [Rami e albero della storia](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Riscrittura** | Fa riscrivere questa parte al modello in base alle tue istruzioni, su qualsiasi parte, vedi [più avanti](#redrafting-a-part). Non disponibile mentre il testo è in modifica. |
| **Cronologia (n)** | Le [versioni del testo](version-history.md) della parte, con il numero di versioni: puoi confrontarle, ripristinarne una, dare un nome a una di esse. Non disponibile mentre il testo è in modifica. |
| **Annota la parte** | Crea una [nota](annotations.md#making-an-annotation) sull'intera parte. Per annotare delle parole, selezionale e fai clic con il tasto destro (**Annota la selezione**). |
| **Annota con l'IA** | Fa [rivedere la parte](annotations.md#letting-a-model-annotate) a un modello, che propone delle note. Non disponibile mentre il testo è in modifica. Per più parti insieme usa **Annota un intervallo di parti con l'IA** nel menu delle impostazioni (⚙), e per ogni nuova parte **Annotazione automatica** (vedi [Annotazioni](annotations.md#annotating-every-new-part-automatically)). |
| **Dirama la storia** | Avvia un nuovo ramo a partire da questa parte, vedi [Rami e albero della storia](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Unisci alla parte precedente** | Aggiunge il testo di questa parte alla parte che la precede, vedi [più avanti](#merging-a-part-into-the-previous-one). Non disponibile sulla prima parte. |
| **Mostra il prompt** | Mostra il prompt esatto inviato al modello per questa parte, nelle schede *YAML*, *JSON* e *Grezzo*. |
| **Utilizzo dei token** | Mostra come è stato usato il contesto del modello per questa parte: un grafico delle sezioni del prompt (istruzioni del modello, lore, immagini del lore, riassunti, storia fino a quel punto, tue istruzioni, spazio riservato alla risposta) e la dimensione di ogni messaggio inviato al modello. Se una porzione della storia non ci stava, indica quante parti sono state escluse. Le parti scritte prima che questi dati venissero registrati non hanno il grafico. |
| **Utilizzo del lore** | Elenca le voci del [lorebook](../lorebooks/index.md) entrate nel prompt di questa parte, con i token costati da ciascuna e cosa l'ha trovata (il prompt, oppure il contenuto di un'altra voce quando il lorebook cerca più in profondità). Per le parti digitate a mano, scritte prima che questi dati venissero registrati o scritte per un libro senza lorebook viene indicato che non è stato registrato nulla. Per l'intero libro usa **Utilizzo del lore** nel menu delle impostazioni (⚙), vedi [più avanti](#which-lore-entries-were-used). |
| **Immagini** | Allega delle immagini alla parte, vedi [Immagini](#images). |
| **Genera riassunto** / **Mostra il riassunto** | Riassume la storia fino a questa parte, oppure mostra il riassunto, vedi [Riassunti](summaries.md). |
| **Elimina il riassunto** | Rimuove il riassunto di questa parte. Per un [meta-riassunto](summaries.md#meta-summaries) chiede se scioglierlo o eliminarlo completamente. |
| **Elimina** | Elimina la parte, vedi [più avanti](#deleting-a-part). |

*Rigenera* e *Swipe* usano i dettagli del turno dell'ultima parte (vedi [più avanti](#turn-details)). Per cambiare ciò che deve
succedere, modifica prima quelli.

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

**Dettagli del turno** apre l'*Ambientazione della scena*, il *Personaggio POV*, i *Personaggi presenti* e le *Istruzioni* da cui è stata
scritta la parte. Per l'ultima parte si possono cambiare (le modifiche vengono salvate subito) e vengono usati da *Rigenera* e
*Swipe*. Per le parti precedenti sono di sola lettura.

![Dettagli del turno di una parte](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Modificare il testo

Il testo generato è tuo e puoi cambiarlo. Scegli **Modifica** nel menu della parte, cambia il testo e scegli **Salva**. Le parti
modificate vengono inviate al modello così come le hai modificate.

Modificare una parte coperta da un [riassunto](summaries.md) rende quel riassunto superato; Marginalia se ne accorge alla generazione
successiva ed elimina il riassunto. Perché questo non accada di sorpresa, **Salva** controlla prima il nuovo testo: quando
renderebbe superati dei riassunti, una finestra indica quanti sono e offre **Torna alla modifica** (non viene salvato nulla, l'editor resta
aperto con il tuo testo), **Salva comunque** (i riassunti diventano superati) e **Salva e riconvalida i riassunti** (il testo viene
salvato e i riassunti restano validi, per una modifica che non altera ciò che dicono, come un refuso). Il controllo viene fatto per
**Salva** (il menu, la scorciatoia e il pulsante dell'editor); i salvataggi automatici, per esempio quando avvii una generazione
con l'editor aperto, non chiedono nulla.

<a id="keyboard-shortcuts"></a>

## Scorciatoie da tastiera

Su un computer (il [layout per telefono](../phone.md) non ne ha) il ciclo di scrittura funziona con la tastiera:

| Tasto | |
|---|---|
| `+` | Apre il pannello *Istruzioni del nuovo turno* con il cursore in *Istruzioni*. |
| `Ctrl+Enter` | Genera dal pannello aperto. `Esc` lo chiude; la tastiera torna alla storia. |
| `Ctrl+.` | Interrompe la generazione in corso. |
| `s` / `r` | **Swipe** / **Rigenera** sull'ultima parte. |
| `e` | Apre l'editor della parte più visibile sullo schermo (l'ultima parte quando non ce n'è una). |
| `Ctrl+S` | Salva la parte in fase di modifica (anche mentre il cursore è nel suo testo). |
| `/` | Porta il cursore nella barra dei comandi (prima viene mostrata la scheda della storia). |
| `Ctrl+Shift+F` | Apre la scheda *Struttura* e porta il cursore nella ricerca del ramo (`Enter` / `Shift+Enter` passano alla corrispondenza successiva / precedente). |
| `Ctrl+Shift+H` | Apre la finestra *Cerca e sostituisci* del libro. |
| `a` | **Annota la selezione**: crea una nota sul testo selezionato in una parte. |
| `Alt+PageDown` / `Alt+PageUp` | Mostra la scheda successiva / precedente, scorrendo le schede di tutti i riquadri nell'ordine del layout e poi ricominciando. |

Un tasto senza `Ctrl`, `Alt` o `Meta` (come `+`, `s`, `r`, `e`, `a`, `/`) funziona solo quando nessun campo di testo è attivo, quindi non
intralcia mai la digitazione. Le scorciatoie funzionano nella scheda della storia del libro aperto e non mentre sopra di essa è aperta un'altra
finestra. I pulsanti mostrano il proprio tasto nel suggerimento, e il menu dell'ultima parte lo mostra accanto a *Modifica*, *Rigenera* e *Swipe*. Su un Mac `Cmd` funziona dove un tasto indica `Ctrl` (a meno che tu non abbia assegnato quel tasto `Cmd` a un'altra azione). Puoi cambiare ogni tasto in
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Eliminare una parte

**Elimina** rimuove la parte dalla storia. Le parti che la seguivano restano e proseguono dalla parte precedente, quindi
eliminare una parte nel mezzo della storia significa semplicemente toglierla. Eliminando l'ultima parte, quella precedente diventa la nuova
fine del ramo.

<a id="deleting-many-parts-at-once"></a>

### Eliminare più parti insieme

Il menu delle impostazioni (⚙) contiene **Eliminazione di massa**. Attivandola compare una casella di selezione a sinistra di ogni parte e sotto
la storia appare una barra con il numero delle parti spuntate e un pulsante **Elimina**. Spunta le parti di cui vuoi sbarazzarti (le spunte restano
mentre scorri, anche se la storia carica solo una finestra di parti); **Shift + clic** su una casella spunta (o deseleziona) tutte le parti
comprese tra quella e l'ultima su cui avevi cliccato; una parte spuntata è tinta di rosso. Poi premi **Elimina**: dopo una conferma le parti vengono eliminate
una per una, con una barra di avanzamento che non si può interrompere. Vengono eliminate come si elimina una singola parte: le parti che seguivano una parte
eliminata proseguono da quella precedente, e le parti eliminate finiscono nel cestino. Dopodiché la storia viene mostrata di nuovo e l'eliminazione di massa
è disattivata. **Annulla** nella barra, oppure scegliere di nuovo **Eliminazione di massa**, la disattiva senza eliminare nulla. Anche l'avvio di una
generazione la disattiva. Una parte spuntata su cui sta lavorando una finestra o una traduzione rimane nella storia, e Marginalia indica che cosa
la sta occupando.

![Eliminazione di massa con alcune parti spuntate](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Riscrivere una parte

**Rigenera** e **Swipe** agiscono solo sull'ultima parte e la scrivono da zero. **Riscrittura** funziona su qualsiasi parte, anche su una
vecchia nel mezzo della storia, e conserva ciò che non chiedi di cambiare. Scegli **Riscrittura** nel menu della parte:

1. Scrivi che cosa deve cambiare in **Istruzioni per la riscrittura**: *aggiungi più dialogo tra i due*, *rendi il combattimento
   più lungo*, *togli la spiegazione della mappa*, *lascia il finale com'è*. Con le istruzioni vuote la parte viene riscritta con
   gli stessi eventi.
2. Scegli **Lunghezza** se la parte deve diventare **Più breve** o **Più lungo** (il valore predefinito è **Stessa lunghezza**): dopo le tue istruzioni viene aggiunta una frase che
   lo chiede (vedi [Redraft Shorter Prompt e Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Scegli **Riscrittura**. Il testo arriva man mano in **Testo riscritto**; **Interrompi** lo ferma in anticipo. Scegli **Riscrivi di nuovo** per
   un altro tentativo, anche con istruzioni diverse. **Differenze** mostra che cosa è cambiato rispetto alla parte, parola per parola.
   Quando la parte ha [annotazioni](annotations.md) aperte, **Deal with the open annotations of the part** (spuntata all'inizio)
   le passa anche al modello, e **Applica** le segna come risolte.
3. Il testo riscritto è un campo che puoi ancora modificare (l'icona nell'angolo lo fa ingrandire fino a contenere tutto il testo), e **Differenze** tiene conto delle tue modifiche. **Applica** sostituisce con esso il testo della parte; **Chiudi** lo
   scarta. Nel libro non cambia nulla prima di **Applica**.

![La finestra di riscrittura: le istruzioni, il nuovo testo e le differenze](../../images/redraft-dialog.png)

Il modello riceve i [prompt di riscrittura](prompts.md#redraft-prompt): la parte, le tue istruzioni, la storia che precede
la parte (la storia più vecchia sotto forma di [riassunti](summaries.md) dove ce ne sono di validi, il resto come testo, con la parte più recente per prima
quando non ci sta tutto), quanto più possibile della storia che segue la parte (fino a un quarto dello spazio disponibile), il lore che i
lorebook forniscono ora a quella parte (ricalcolato per il turno della parte, così che la modifica di una voce arrivi fino alla riscrittura; il lore
con cui la parte era stata scritta viene usato solo quando il libro non ha lorebook), il punto di vista, il tempo verbale e lo stile del libro, nonché l'ambientazione della scena, il personaggio del punto di vista, i personaggi
presenti e le istruzioni del turno da cui è nata la parte. La storia che segue la parte è inclusa perché il nuovo testo continui
a portare verso di essa: gli eventi su cui si basano le parti successive dovrebbero restare.

La parte conserva il suo posto, il suo riassunto, le sue immagini e le informazioni su come è stata generata; il testo, le parole e i token vengono sostituiti
e la parte risulta modificata. Applicare la riscrittura è una modifica come **Salva** nell'editor, quindi i [riassunti](summaries.md)
che descrivono il vecchio testo diventano obsoleti, e Marginalia dice quanti sono. Un riassunto sulla parte stessa è uno di questi.

Quando un riassunto descrive la parte (la parte ne ha uno, o ce l'ha una parte più recente del ramo), la finestra ha la casella
**Revalidate the summaries this redraft makes outdated**, non spuntata all'inizio. Spuntala quando i riassunti dicono ancora la
cosa giusta (la riscrittura ha cambiato le parole, non quello che succede): **Applica** ne ricalcola allora l'hash e restano
validi. Lasciala non spuntata quando gli eventi sono cambiati, e rifai i riassunti.

La finestra non blocca la storia, vedi [Lavorare accanto alla finestra](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Lavorare accanto alle finestre di riscrittura e di annotazione

Su un computer le finestre **Riscrittura** e **Annota con l'IA** stanno a destra della storia e la lasciano utilizzabile: puoi leggere,
scorrere e modificare la storia mentre il modello scrive. Trascina una finestra per il titolo per spostarla, o per il bordo per ridimensionarla. La freccia
(⌄) nel titolo ripiega la finestra nel [pannello delle esecuzioni](#the-panel-of-the-runs) in basso a sinistra nella pagina: il modello
continua a lavorare, **Apri** (o un clic sulla voce) riporta la finestra e **Ferma** ferma il modello (quando ha finito, **Chiudi** chiude
la finestra). Su un telefono le finestre coprono comunque la storia, ma si ripiegano allo stesso modo.

![La finestra di riscrittura accanto alla storia mentre il modello scrive, e l'esecuzione nel pannello in basso a sinistra](../../images/redraft-beside-story.png)

**Chiudi e Ferma sono due cose diverse.** Il **Interrompi** della finestra ferma il modello e la finestra resta con quello che è arrivato. **Chiudi**
mentre il modello lavora non lo ferma: la finestra si ripiega nel pannello e il modello prosegue nella sua coda; la sua risposta è nella
finestra quando la riapri. Chiudi una finestra il cui modello ha finito, oppure usa **Chiudi** nel pannello, e sparisce; chiudendo il libro o la scheda del browser
si ferma anche una finestra ripiegata. Lo stesso vale
per le altre finestre che aspettano un modello: un **riassunto** (e *Crea riassunti*, *Rewrite all summaries*), il
[Reviewer](../extensions/reviewer.md), la descrizione del libro, i generatori di lore e di scaletta, i generatori di immagini e di manga e
il creatore di personas di Beta Readers. Anche le finestre *Studio* e *Convert* dell'audiolibro non bloccano la pagina; chiuderle non ha mai
fermato la conversione.

Finché una finestra è aperta (o ripiegata) su una parte, la parte mostra accanto al suo menu che cosa sta facendo (*Redrafting · The book*), e
**Rigenera**, **Swipe**, **Riscrittura**, **Annota con l'IA**, **Merge into previous** ed **Elimina** sono disattivati per quella parte, così che la
finestra non perda la sua parte. Modificare la parte resta possibile. Chiudendo il libro si chiudono le sue finestre e si fermano i relativi modelli. Una parte su cui sta
lavorando un [traduttore](../extensions/real-language-translator.md) mostra allo stesso modo *Traduzione delle battute della parte...*, e
due traduttori non lavorano mai contemporaneamente sulla stessa parte: il secondo segnala che la parte è in uso.

- Quando usi **Applica** su una riscrittura dell'intera parte e la parte è stata cambiata dopo l'apertura della finestra (l'hai modificata nel frattempo),
  Marginalia chiede prima conferma: **Differenze** confronta allora la parte com'è adesso con la riscrittura, così vedi che cosa verrebbe
  sostituito applicandola; scegli **Applica comunque** o **Annulla**. Una riscrittura che [si applica da sola](annotations.md#annotating-every-new-part-automatically) non
  lo fa quando la parte è stata cambiata: in quel caso la finestra ti aspetta.
- Quando la parte è stata eliminata prima che tu scelga **Applica** per la riscrittura o aggiunga le annotazioni, la finestra lo segnala, non scrive nulla e
  si chiude.
<a id="the-panel-of-the-runs"></a>

### Il pannello delle esecuzioni

Tutto ciò che in questo momento sta lavorando sui tuoi libri con un modello è elencato in basso a sinistra in ogni pagina: una generazione, una
riscrittura o un'annotazione, una traduzione del traduttore [Real Language](../extensions/real-language-translator.md) o
[Conlang](../extensions/conlang-translator.md), un rifacimento dei riassunti, il Knowledge Tracker che legge la storia, una conversione [Audiobook](../extensions/audiobook.md), un comando della
barra dei comandi che richiede un po' di tempo (*Abbozza le istruzioni*, un riassunto...: la sua finestra sta di lato e si ripiega come le altre), un
[agente](../agents.md) al lavoro. Sono elencate anche le
finestre in cui aspetti una risposta, finché il modello sta rispondendo: **Impersonate**, l'assistente di aiuto, una traduzione
rapida, il designer di Conlang, una chat di Side Query (e la denominazione della sua scheda), Beta Readers o la procedura guidata per la trama. Il pannello elenca le tue
esecuzioni da **tutte le pagine che hai aperte** (un'altra scheda, il telefono), non solo quelle avviate in questa pagina. Se non c'è nulla in esecuzione, non si vede nulla.
Anche la finestra dei Knowledge e State Tracker è una voce del pannello: se la chiudi mentre il modello lavora, si ripiega al suo interno.

![Il pannello delle esecuzioni aperto: la riscrittura ripiegata al suo interno, con la fine del testo del modello, Apri e Interrompi](../../images/runs-panel.png)

- **Chiuso** è una piccola barra: la prima esecuzione, quante altre ce ne sono (*Translating the speech of the part... · 2 more*) e una barra in movimento
  mentre un modello lavora. Fai clic per aprire l'elenco; si apre da solo quando vi ripieghi una finestra.
- **Aperto**, ogni esecuzione mostra che cosa fa, il libro, da quanto tempo è in corso, che cosa sta aspettando e la fine di ciò che il modello scrive:
  - *Waiting for the model: 2 requests before this one* quando il modello è occupato con altre richieste (vedi
    *Connessioni* in [Fornitori di inferenza](../inference-providers.md));
  - *Il modello sta ragionando...* o *Il modello sta scrivendo...*, con sotto la fine del suo ragionamento o della sua risposta;
  - *Ti aspetta* quando l'esecuzione attende una tua decisione (una riscrittura da applicare, una proposta del Knowledge Tracker da rivedere,
    la domanda del Prompt Inspector prima di una generazione, un comando della procedura guidata per la trama da autorizzare).
- **Pausa** (su [ciò che segue una parte generata](#what-follows-a-generated-part) e sul comando **Scrivi automaticamente** del pianificatore) lascia
  terminare il passo in corso, poi trattiene l'esecuzione prima del passo successivo: *In pausa dopo questo passo* mentre il passo lavora, poi
  *Paused, goes on at ...* (oppure *In pausa finché non riprendi*). **Riprendi** la fa proseguire.

  ![Un'esecuzione di Scrivi automaticamente in pausa nel pannello delle esecuzioni, con Riprendi e Interrompi](../../images/runs-panel-paused.png)
- **Interrompi** ferma l'esecuzione, ovunque sia stata avviata. **Apri**, o un clic sulla voce, mostra di nuovo una finestra ripiegata (solo nella
  pagina in cui era stata aperta) oppure l'esecuzione stessa; diventa **Rivedi** quando l'esecuzione ti aspetta. Un'esecuzione del Knowledge Tracker apre il suo
  libro in questa pagina (se qui non è aperto nessun altro libro; altrimenti ti viene chiesto di chiudere prima quello), passa alla scheda Conoscenza
  e mostra la revisione. L'**Interrompi** di un agente lo mette in pausa. **Chiudi** chiude una finestra definitivamente (e ferma il suo modello).
- **Ciò che è terminato** resta nell'elenco per due ore, sotto ciò che è in esecuzione, con l'esito (*Completato*, *Non riuscito*) e la durata: una
  traduzione, dei riassunti, ciò che ha seguito una parte, la sessione di un agente, un'importazione, un lavoro proseguito dopo che hai lasciato la sua pagina. **Chiudi**
  lo toglie dall'elenco. Una generazione della storia e le esecuzioni che hai interrotto non vengono conservate.
- Su un computer puoi spostare il pannello trascinandolo per la sua maniglia (⋮ alla sua sinistra); in questo browser resta dove lo lasci. Nella metà inferiore
  della pagina, quando lo apri si estende verso l'alto, come quando è nel suo angolo, e rimane sempre all'interno della pagina. Quando si trova dove sta il
  pulsante rotondo dell'[assistente di aiuto](../administration/help-assistant.md) (sopra un libro sono entrambi nell'angolo in basso a sinistra), il pulsante si sposta di lato
  e torna al suo posto quando lo spazio si libera.

Quando un'esecuzione che hai avviato termina dopo che la sua pagina è stata chiusa, un'altra tua pagina aperta invia la sua [notifica](../account.md#notifications)
(per le esecuzioni che ne hanno una, come il rifacimento dei riassunti).

**Che cosa viene rifiutato mentre qualcosa è in esecuzione.** La parte successiva non viene generata finché è aperta una finestra di [riscrittura](#redrafting-a-part) del libro
(prima chiudila, o applicala) né mentre un comando della barra dei comandi sta per generare. Una parte non viene unita a quella
precedente mentre una finestra o una traduzione lavora su quest'ultima, e la ricerca e sostituzione esclude la parte che una generazione sta scrivendo (viene
conteggiata come saltata). Un [agente](../agents.md) non si avvia su un libro aperto in una finestra o su cui sta lavorando qualcos'altro. Quando
più esecuzioni aspettano lo stesso modello, la tua prossima generazione passa davanti all'annotazione, alla traduzione o all'audio della parte precedente.

<a id="redrafting-only-a-passage"></a>

### Riscrivere solo un passaggio

Per riscrivere poche frasi e lasciare invariato il resto della parte, selezionale nel testo della parte e fai **clic destro** (una
pressione prolungata sul telefono): il menu contiene **Riscrivi la selezione**. (Il menu ☰ della parte non lo offre, perché in alcuni browser aprirlo può
far perdere la selezione.) La finestra funziona come descritto sopra, con due differenze: mostra il **Testo selezionato**, e la
riscrittura è solo il testo che lo sostituisce. Il modello riceve l'intera parte con la selezione contrassegnata, oltre alla storia e alla lore
circostanti, così il nuovo passaggio si collega alle frasi che lo precedono e lo seguono. **Differenze** confronta la selezione con il
testo riscritto; **Applica** mette il testo riscritto al posto della selezione e conserva il resto della parte, compreso lo
spazio o l'interruzione di riga ai bordi della selezione. Con [annotazioni](annotations.md) aperte, la casella di controllo propone solo quelle
il cui passaggio si sovrappone alla selezione. Se la parte è stata modificata dopo che hai selezionato il testo (in un'altra finestra), **Applica** si rifiuta
e devi selezionarlo di nuovo. Mentre la parte è in modifica viene usata la selezione nell'editor, e la modifica viene prima salvata.


<a id="what-follows-a-generated-part"></a>

### Cosa segue una parte generata

Quando una parte che hai generato (dalla pagina o dalla barra dei comandi) è completa, il libro può fare da solo altre operazioni su di essa, in quest'ordine:

1. **Annota**: l'[annotazione automatica](annotations.md#annotating-every-new-part-automatically) rivede la parte.
2. **Segna le frasi**: l'[elenco delle frasi da controllare](annotations.md#watching-for-phrases) annota le frasi che trova (senza modello).
3. **Riscrittura**: la parte viene scritta di nuovo per tenere conto delle note.
4. **Traduci**: i traduttori [Real language](../extensions/real-language-translator.md) e [Conlang](../extensions/conlang-translator.md) traducono le battute.
5. **Conoscenza** e **Stato**: il [Knowledge Tracker](../extensions/knowledge-tracker.md) e lo [State Tracker](../extensions/state-tracker.md) la leggono, entrambi contemporaneamente.
6. **Audio**: l'[Audiobook](../extensions/audiobook.md) la trasforma in audio.

Vengono eseguiti solo i passi che il libro ha attivato. Girano sul server, quindi la pagina può essere chiusa, e formano un'unica voce nel
[pannello delle esecuzioni](#the-panel-of-the-runs): *After part 14: Annotate ✓ · Redraft … · Translate*, con il testo del modello e un solo
**Interrompi**. Ciò che cambia il testo viene per primo, così il tracker e l'audio ricevono il testo definitivo. Un passo che ti aspetta (note o una riscrittura
tra cui scegliere) apre la sua finestra, e la voce offre **Rivedi** per aprirla in un'altra pagina.

- **Pausa** sulla voce lascia terminare il passo in corso e trattiene il successivo, per esempio per correggere o aggiungere note dopo
  l'annotazione, prima che parta la riscrittura. La voce riporta *Paused, goes on at ...*; **Riprendi** la fa proseguire subito. Trascorsi i
  minuti di **Minuti di attesa di un'esecuzione in pausa** nelle [tue impostazioni](../account.md#general-settings) (15, se non li cambi) prosegue da
  sola; con 0 aspetta finché non premi **Riprendi**. **Interrompi** funziona anche mentre è in pausa, e la pausa è gestita sul server come il resto:
  chiudere la pagina non cambia nulla.
- **Interrompi**, la chiusura di una finestra che ti aspetta o un passo non riuscito la fanno terminare lì: ciò che è stato fatto resta, il resto non viene eseguito, e un
  messaggio elenca ciò che rimane, da fare a mano (ogni passo ha la propria azione sulla parte).
- Mentre è in corso la **riscrittura**, la parte successiva non può essere generata (ti verrebbe detto quale esecuzione lo impedisce); mentre sono in corso gli altri passi, sì.
- La parte non può essere eliminata finché il suo testo non è definitivo; generarla di nuovo pone fine a ciò che seguiva la sua versione precedente.
- Un [agente](../agents.md) esegue questi passi con i propri comandi: nulla segue una parte generata da un agente.
<a id="merging-a-part-into-the-previous-one"></a>

## Unire una parte a quella precedente

A un modello che si è fermato a metà di una frase (il limite della risposta, una connessione interrotta) non si può chiedere in modo affidabile di «continuare» lo stesso testo. Scrivi invece la parte successiva (*continua da dove si è fermata l'ultima parte*) e unisci le due con **Unisci alla parte precedente** nel menu della seconda. Si apre una revisione:

- **Unisci i testi con**: una riga vuota, un'interruzione di riga, uno spazio o niente. La scelta è preimpostata in base alla fine del testo precedente: un nuovo paragrafo dopo un testo che terminava con una frase compiuta, uno spazio dopo un testo troncato.
- L'**impostazione della scena**, il **Personaggio POV**, i **personaggi presenti** e le **istruzioni** di entrambi i turni, combinati in campi che puoi modificare. Ciò che i due turni hanno in comune all'inizio viene conservato una sola volta («Scrivi il duello. Sii breve» e «Scrivi il duello. Aggiungi la pioggia» danno la prima, e «Aggiungi la pioggia» sulla riga successiva).
- **Dati**: ciò che le due parti conservano, valore per valore (per esempio le [variabili](../templates/macros.md) della storia e i dati delle estensioni), con l'indicazione se il valore è uguale, diverso o presente solo in una delle parti. La parte unita conserva il valore della **parte successiva** (è il punto in cui si trova ora la storia), a meno che per quel valore tu non scelga quello della parte precedente o non lo escluda. I valori uguali sono nascosti, a meno che tu non chieda di vederli.

![La revisione prima che una parte venga unita a quella precedente](../../images/part-merge-dialog.png)

La parte precedente mantiene il suo posto, il suo riassunto e le informazioni su come è stata generata (prompt, modello, tempi); riceve il testo unito, il ragionamento e le immagini uniti, e le sue parole e i suoi token vengono ricontati. La parte che hai unito viene eliminata (si trova nel [Cestino](../trash.md)) e ciò che la seguiva continua dalla parte precedente. I riassunti che coprono le due parti diventano obsoleti, come dopo una modifica. La [cronologia](version-history.md#backups-copies-and-the-trash) della parte che è stata unita viene rimossa, e la parte che rimane ha il testo unito come versione **Unito**. La parte non può essere unita quando è la prima del libro, o quando la parte che la precede ha altre continuazioni (swipe della parte): prima eliminale o trasformale in un ramo.

<a id="images"></a>

## Immagini

Una parte può avere delle immagini: una mappa, il ritratto di un personaggio, un'illustrazione. Scegli **Immagini** nel menu della parte per aprire l'elenco delle immagini della parte.

![La finestra di dialogo Immagini di una parte](../../images/images-dialog.png)

- **Aggiungi immagine** (oppure trascina un file sul pulsante) carica un'immagine PNG, JPEG, GIF o WebP fino a 10 MB. Le immagini WebP vengono convertite in PNG al momento del caricamento, perché i file Word e PDF non possono contenere WebP.
- La **Didascalia** viene mostrata sotto l'immagine. Può essere vuota.
- **Posizione nella parte** è una griglia 3x3. La colonna indica il lato del testo (sinistra, centro, destra), la riga il punto al suo interno: in alto è prima del testo, al centro è a metà del testo, in basso è dopo. Fai clic su un riquadro per scegliere.
- **Il testo scorre attorno all'immagine** fa sì che il testo giri attorno all'immagine invece di stare sopra e sotto. A sinistra o a destra, il testo scorre accanto all'immagine. Nella colonna centrale il testo sta su entrambi i lati: alcuni blocchi di testo (circa 400 caratteri, almeno due blocchi) in quella riga diventano due colonne, la prima parte a sinistra dell'immagine e il resto a destra, così che il testo si legga scendendo lungo la colonna sinistra e prosegua in quella destra. Due immagini nello stesso punto stanno una sopra l'altra tra le colonne. Quando il testo non ha spazio per due colonne (un solo paragrafo, oppure i blocchi sono già occupati dalla fascia soprastante), l'immagine è un blocco a sé, centrato.
- **Larghezza** è la larghezza dell'immagine in percentuale della larghezza del testo. **Automatico** mantiene le dimensioni dell'immagine (mai più larga del testo; un'immagine con testo su entrambi i lati è al 30 %). Un'immagine accanto a cui scorre il testo è al massimo al 60 %, e una con testo su entrambi i lati al massimo al 40 %, così al testo resta un po' di spazio. L'altezza segue le proporzioni dell'immagine.
- Il pulsante del cestino rimuove l'immagine dalla parte.

![La posizione di un'immagine: al centro, con il testo che le scorre attorno](../../images/images-position.png)

**Anteprima come nel visualizzatore** (un pulsante della finestra di dialogo, e la stessa voce nel menu della parte quando la parte ha immagini) mostra la parte come la mostra il [visualizzatore](publishing.md), con lo stile di testo del libro: le immagini dove le hai messe, e un interruttore per passare tra schermo largo e stretto (telefono). Usa il testo così com'è in quel momento nell'editor, salvato o no.

![L'anteprima: il testo in due colonne con l'immagine nel mezzo](../../images/images-preview.png)

L'editor della storia invece non usa la posizione: mostra le immagini sotto il testo della parte, come elenco. La posizione è usata dal visualizzatore e dalle [esportazioni](export.md#images).

Il punto del testo in cui va un'immagine non dipende da numeri salvati insieme a essa: il testo viene diviso tra i suoi blocchi (paragrafi, elenchi, citazioni e blocchi di codice non vengono mai spezzati), così le immagini restano al loro posto quando modifichi il testo. Il centro è il punto tra due blocchi più vicino alla metà del testo; un'immagine posta in basso, con il testo che le scorre attorno, viene inserita prima dell'ultimo blocco, così che almeno quel blocco le scorra accanto. Le immagini nello stesso punto restano nell'ordine dell'elenco; quelle vicine tra loro nello stesso punto (e che non lasciano scorrere il testo attorno) si affiancano in una riga quando ci stanno. PDF e Word lo fanno per le immagini che hanno una larghezza.

Le immagini **non fanno parte del testo**. Il modello non le vede mai, non sono nel prompt, non contano come token e non modificano i [riassunti](summaries.md). Non sono nemmeno Markdown: un link `![](...)` scritto nel testo non è un'immagine della parte, usa invece **Immagini**.

Da sapere:

- **Rigenera** conserva le immagini della parte, anche quando la generazione fallisce. **Swipe** scrive una nuova parte (una nuova versione accanto alla vecchia), che inizia senza immagini. **Dirama la storia** copia le immagini nella nuova parte.
- Le immagini appartengono al tuo account. Nel [visualizzatore](publishing.md) le vedono anche i lettori di un libro pubblicato, a meno che tu non tolga la spunta a **Mostra le immagini ai lettori** nella scheda *Informazioni* del libro.
- Un [backup](backups.md) ricorda quali immagini ha una parte, ma non i file delle immagini. Ripristinando un backup in un altro account o in un'altra installazione si ottengono parti senza le loro immagini.
- Rimuovendo un'immagine da una parte la si toglie soltanto dalla parte. Il file rimane ed è ancora elencato in [Resources](../resources.md), dove puoi scaricarlo, sostituirlo o eliminarlo. Eliminandolo da lì lo si rimuove da tutte le parti che lo usano. Il file in sé resta nella cartella dei dati.

<a id="summaries"></a>

## Riassunti

Il pulsante **Riassunti** nella barra inferiore (a sinistra del menu delle impostazioni ⚙) apre la panoramica dei riassunti del ramo, dove si possono modificare, eliminare e unire in meta-riassunti. Il suggerimento a comparsa del pulsante mostra quanti token occupano nel prompt i riassunti in uso. Vedi [Riassunti](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Quanto contesto occupa la storia

Il menu delle impostazioni (⚙) contiene **Token del ramo**. Mostra, prima ancora che tu generi qualcosa, quanto del prompt occupa la storia del ramo attivo: una barra per la storia **senza riassunti** (tutte le parti) e **con riassunti** (i riassunti e le parti successive all'ultimo), e una tabella con le parti, i token e la quota del **budget del prompt** (il contesto del modello del libro meno lo spazio per la risposta). Contano solo i riassunti che descrivono ancora la storia; quelli che non corrispondono più vengono indicati per nome, e vengono scartati quando si genera una parte. Il lore, il modello di sistema e le istruzioni del turno occupano spazio nello stesso budget. Senza un modello con una dimensione del contesto la tabella non mostra le quote.

![Token del ramo](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Quali voci del lore sono state usate

**Utilizzo del lore** nel menu delle impostazioni (⚙, **Analisi**) indica quali voci del lorebook del libro sono state usate dalle generazioni e quali non lo sono mai state,
così un lorebook si può sfoltire in base a ciò che fa e non a intuito. Ogni generazione registra quali voci sono entrate nel suo prompt
(e i token di ciascuna); la finestra somma questi dati sulle parti:

- **Parti** sceglie che cosa viene contato: il **Ramo attivo**, oppure **Tutti i rami**, ogni ramo e ogni swipe del libro.
- **Dalla parte** e **Alla parte** limitano l'intervallo, con la stessa numerazione dello schema (la prima parte di un ramo è 1, in tutti i rami il numero indica
  a che profondità si trova la parte nell'albero); lasciali vuoti per l'inizio e la fine.
- **Mostra** tiene le voci che, nelle parti contate, sono risultate **Mai usata**, **A volte usata** o **Sempre usata**.

![La finestra Utilizzo del lore](../../images/lore-usage.png)

La tabella ha una riga per ogni voce dei lorebook del libro, con le più usate per prime: il suo lorebook, se è stata usata mai, a volte o sempre,
in quante parti (tra quelle che hanno una registrazione, con la percentuale), i token che è costata in tutte quante e per ogni utilizzo, e la prima e
l'ultima parte che l'ha usata. Fai clic su un'intestazione per ordinare. Una voce usata in precedenza ma che ora non è nei lorebook del libro (eliminata, spostata, oppure
il suo lorebook è disattivato o non appartiene più al libro) resta nell'elenco contrassegnata come *ora non è nel lorebook*; una voce eliminata non ha nome.

Vengono contate solo le parti che hanno una registrazione: una parte digitata a mano, scritta prima che Marginalia conservasse questa registrazione, oppure scritta quando il libro non aveva
un lorebook non ne ha, e la finestra dice quante sono. Le voci *Sempre usata* potrebbero essere voci costanti, quelle *Mai usata* sono candidate alla rimozione o
a un filtro migliore; [**Anteprima dell'attivazione**](../lorebooks/entries.md#preview-activation) nell'editor del lorebook mostra perché una voce ora non si attiva.

<a id="text-styles"></a>

## Stili del testo

Il menu delle impostazioni (⚙) nella barra in basso ha **Appearance → Cambia gli stili del testo**, un menu con una voce per ogni stile, in ordine di nome.
Per sapere come creare uno stile, consulta la [guida agli stili](styling-guide.md).
Uno stile decide l'aspetto del testo delle parti: carattere, dimensione, colori, allineamento, titoli... L'applicazione include due
stili che non si possono modificare: **Normale** (l'aspetto dell'applicazione) e **Libro** (uno stile di lettura simile a un libro, quello usato dal
[visualizzatore](publishing.md)), e puoi crearne di tuoi in [Settings → Styles](../account.md#styles).

- La prima voce, **Predefinito (...)**, segue il tuo *stile predefinito* (quello contrassegnato in *Settings → Styles*, Normale se non ne hai
  scelto nessuno). Un libro nuovo non ha uno stile proprio e mostra quello.
- Scegliendo un'altra voce, lo stile viene memorizzato **nel libro**, quindi sostituisce quello predefinito solo per quel libro; la voce spuntata è
  quella che il libro ha ora. **Predefinito** annulla la scelta.
- Se elimini uno stile, i libri che lo usavano tornano al tuo stile predefinito.

![Appearance, Cambia gli stili del testo: gli stili tra cui scegliere](../../images/story-style-menu.png)

Nello stile **Libro** i paragrafi sono giustificati e le parole lunghe vengono sillabate automaticamente, usando il dizionario della
**Lingua** del libro (impostata nella [scheda About](managing-books.md#the-about-tab)). La sillabazione è eseguita dal browser;
per alcune lingue rare non ha un dizionario e il testo semplicemente non viene sillabato.

I libri che avevano attivo il vecchio interruttore *Cambia gli stili del testo* continuano a mostrare lo stile Libro finché non scegli un'altra voce.

<a id="highlighting-generated-text"></a>

## Evidenziare il testo generato

Il menu delle impostazioni (⚙) ha anche la voce spuntabile **Evidenzia il testo generato**. Finché è attiva, le parole scritte da un modello sono
evidenziate in ogni parte, così ciò che hai aggiunto o riscritto risalta. Marginalia segue il testo attraverso le
[versioni della parte](version-history.md): ogni versione viene sovrapposta a quella precedente, e le parole che hanno in comune conservano
il loro autore, quindi una frase che hai digitato in un testo generato resta tua per quante volte il modello riscriva il resto. Una parte
che non hai mai modificato è evidenziata per intero; una parte che hai scritto tu non ha nulla di evidenziato. Ciò che ha scritto un agente conta come
del modello. L'interruttore non viene salvato: è di nuovo disattivato quando la pagina viene riaperta.

Una parte la cui [cronologia è disattivata](version-history.md) non ha versioni da seguire: viene confrontata con il testo che il modello ha generato
per primo. L'evidenziazione funziona anche sul [telefono](../phone.md).

Lo stesso conteggio fornisce il rapporto: la scheda **Info** del libro ha **Paternità del ramo** con un pulsante **Calcola**, che indica
quale percentuale delle parole del ramo attivo hai scritto tu e quale ha generato un modello, e
[l'esportazione](export.md) può concludere il file con una dichiarazione al riguardo.

![Testo generato evidenziato e il menu delle impostazioni](../../images/highlight-generated.png)

<a id="commands"></a>

## Comandi

Accanto al menu sotto la storia c'è una **riga di comando**: digita `/` per vedere i comandi, scegline uno e premi **Enter**
(o il pulsante di riproduzione) per eseguirlo. Ciò che un comando restituisce viene mostrato in una piccola finestra sopra la riga. Consulta
[Comandi](../commands/index.md) per sapere come scrivere gli argomenti, che cosa mostra la guida e come fermare un comando che impiega
molto tempo. Per ora la riga di comando è presente solo nella scheda della storia del layout desktop.
<a id="search-and-replace"></a>

## Cerca e sostituisci

Anche il menu delle impostazioni (⚙) ha **Cancella la cronologia del libro** e **Svuota il cestino della cronologia**, vedi [Cronologia delle versioni](version-history.md#deleting-versions).

Il menu delle impostazioni (⚙) ha anche **Cerca e sostituisci**, che cambia in un colpo solo una parola, un nome o una frase in tutta la storia. La finestra ha un campo **Cerca** e un campo **Sostituisci con**, oltre a queste opzioni:

![Il menu delle impostazioni con Cerca e sostituisci](../../images/story-settings-menu.png)

![La finestra Cerca e sostituisci con una ricerca digitata](../../images/search-replace-dialog.png)

| Opzione | Predefinito | Significato |
|---|---|---|
| **Cerca con regex** | disattivata | Il testo cercato è un'[espressione regolare](../regular-expressions.md) e la sostituzione può usarne i gruppi (`$1`). Altrimenti il testo viene cercato così come è digitato. |
| **Distingui maiuscole e minuscole** | attivata | Un testo viene trovato solo con le maiuscole e minuscole con cui l'hai digitato (*John* non trova *john*). Disattivata: maiuscole e minuscole non contano. Bloccata mentre **Cerca con regex** è attiva. |
| **Cerca nei riassunti** | attivata | Anche i [riassunti](summaries.md) vengono cercati e modificati. |
| **Cerca in tutti i rami** | disattivata | Vengono cercati tutti i [rami](branches-and-story-tree.md), altrimenti solo quello attivo. |
| **Riconvalida tutti i riassunti** | attivata | Dopo la sostituzione ogni [riassunto](summaries.md) del libro è di nuovo valido, vedi sotto. |

Con un'espressione regolare le maiuscole e minuscole contano sempre così come sono digitate; inizia l'espressione con `(?i)` per ignorarle. Premi **Cerca** (il pulsante a destra dei campi; sul telefono sotto di essi). La barra di avanzamento mostra a che punto è la ricerca e **Interrompi**, accanto, la ferma. Una ricerca non modifica nulla.

La tabella elenca ogni parte della storia e ogni riassunto che contiene una corrispondenza, con il suo tipo e il suo id. Apri una riga per vederne le corrispondenze: il testo intorno alla corrispondenza com'è ora e come sarà dopo la sostituzione. Una corrispondenza o una sostituzione troppo lunga da mostrare viene indicata come *[testo cercato]* o *[testo sostitutivo]*.

![Le corrispondenze di una ricerca, con la prima parte aperta](../../images/search-replace-found.png)

Premere **Enter** nel campo **Cerca** o **Sostituisci con** equivale a premere **Cerca**.

Quando la ricerca è terminata, i campi e le opzioni sono bloccati e il pulsante **Sostituisci** è abilitato. **Cerca di nuovo** dimentica quanto trovato e sblocca la finestra, così puoi cambiare la ricerca. **Sostituisci** modifica la storia: la finestra resta completamente bloccata (non funziona nemmeno **Interrompi**) finché l'operazione non è finita, poi è di nuovo vuota. Le parti sostituite vengono segnate come modificate, come se le avessi modificate tu.

Una sostituzione nel testo descritto da un [riassunto](summaries.md#when-summaries-become-outdated) renderebbe il riassunto obsoleto. Con **Riconvalida tutti i riassunti** attiva, Marginalia ricalcola il valore di controllo di tutti i riassunti del libro (anche di quelli di tutti i rami, di quelli non toccati dalla sostituzione e di quelli che erano già obsoleti), così che dopo risultino tutti validi. Questo rende valido anche un riassunto obsoleto senza che il suo testo venga esaminato, quindi usala quando sai che i riassunti dicono ancora le cose giuste.

Con l'opzione disattivata vengono aggiornati solo i riassunti inclusi nella ricerca. Quelli non inclusi (i riassunti dei rami non cercati, che condividono le parti precedenti con il ramo attivo; oppure tutti, se i riassunti non vengono cercati) diventano obsoleti. Se esistono riassunti di questo tipo, Marginalia ti dice quanti sono e chiede se continuare. Un riassunto che era già obsoleto rimane tale.

![L'avviso sui riassunti che diventerebbero obsoleti](../../images/search-replace-warning.png)

Nel [layout per telefono](../phone.md) la stessa finestra ha i campi e i pulsanti uno sotto l'altro, e la tabella ha una sola colonna che mostra il tipo e l'id, e sotto di essi la corrispondenza e la sostituzione.

La [panoramica dei riassunti](summaries.md#search-and-replace-in-the-summaries) ha la stessa finestra per i soli riassunti.

La stessa operazione di ricerca e sostituzione può essere eseguita dalla [riga di comando](../commands/index.md#commands-that-come-with-marginalia) con `/search-replace-parts`; chiede conferma prima di sostituire.

<a id="importing-into-the-book"></a>

## Importare nel libro

Il menu delle impostazioni (⚙) ha **Importa** (sotto **Importazione ed esportazione**). È la stessa finestra della scheda Books che crea un nuovo libro da un file (vedi [Gestire i libri](managing-books.md#creating-a-book)), ma applicata al libro in cui ti trovi: le parti vengono invece **aggiunte alla storia**. La **Source** può essere l'archivio zip di file `.md`, un documento (Word, LibreOffice, RTF, Markdown, testo semplice, EPUB), lo zip di un vault di Obsidian o lo zip di un progetto Scrivener; ciascuno ha lo stesso testo e le stesse opzioni di quella finestra (le parole per parte e il livello di titolo dei capitoli), e una riga indica che cosa produrrà l'importazione. Le chat di SillyTavern e LM Studio non sono proposte: sono un albero di rami, che non può trovare posto nel mezzo di una storia.

**Inserisci le parti** indica dove vanno:

- **Alla fine della storia**: dopo l'ultima parte del ramo attivo (la prima parte, in un libro vuoto).
- **Prima di una parte** o **Dopo una parte**: scegli la parte dall'elenco (i numeri sono le posizioni nel ramo attivo, con l'inizio del testo). Le parti vengono inserite tra due parti: tutto ciò che seguiva quel punto, con tutti i suoi rami, segue le nuove parti, e nessuna parte viene modificata o ricreata. La fine della storia resta dov'era (la storia è più lunga di quel numero di parti). I riassunti che coprono quel punto diventano obsoleti, poiché descrivono la storia senza le nuove parti: la finestra dei [riassunti](summaries.md) li mostra e li ricrea.

![La finestra di importazione di un libro](../images/book-import-into.png)

Le parti di un archivio sono i file nell'ordine dei loro nomi, con i numeri all'interno dei nomi confrontati come numeri (`2.md` prima di `10.md`), anche nelle cartelle dell'archivio. Le cartelle, i file nascosti (`.name`), la cartella `__MACOSX` e i file che non sono `.md` vengono ignorati. Il file è il testo della parte così com'è, non viene inviato al modello né modificato; tutte le parti risultano scritte da te.

L'importazione mostra una barra di avanzamento con il numero di parti completate. **Interrompi** la termina dopo la parte che si sta salvando: le parti già aggiunte restano nella storia (l'importazione non viene annullata) e un messaggio indica quante ne sono state importate.

<a id="after-an-import"></a>

### Dopo un'importazione

Quando le parti sono nel libro, una finestra **Importazione terminata** propone le due cose che rendono più facile continuare a scrivere una storia lunga (un libro appena importato come nuovo viene prima aperto, e la finestra gli compare davanti). Entrambe si trovano anche nel menu delle impostazioni (⚙, **Analisi**), quindi si possono fare più tardi o ripetere:

- **Create summaries...** scrive i riassunti di ciò che è stato importato, vedi [Creare i riassunti](summaries.md#create-summaries). Fallo per primo: un agente blocca il libro mentre lavora.
- **Take lore notes with an agent...** avvia un [agente](../agents.md) che legge la storia e scrive i personaggi, i luoghi, le cose e i termini che trova come voci del lorebook del libro, vedi [Note sul lore](../agents.md#lore-notes-of-an-imported-book).

**Non ora** chiude la finestra senza fare nessuna delle due.

![La finestra dopo un'importazione](../../images/import-finished.png)

La stessa importazione in un lorebook è descritta in [Importazione ed esportazione](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Esportare la storia

Il menu delle impostazioni (⚙) ha anche **Esporta la storia**, che salva il ramo attivo come file di testo, Markdown, HTML, Word, PDF o EPUB. Vedi [Esportare un libro](export.md).

<a id="what-the-model-gets"></a>

## Che cosa riceve il modello

Per ogni nuova parte Marginalia invia:

1. Il **master template** come messaggio di sistema: ruolo, voci del [lorebook](../lorebooks/index.md), punto di vista, tempo verbale, stile e [riassunti](summaries.md). Il prompt di jailbreak del [provider di inferenza](../inference-providers.md#general-settings), se abilitato, viene per primo.
2. Le parti precedenti del ramo attivo come risposte precedenti del modello stesso: tutte quelle che rientrano nel [limite di contesto](../protocols.md#limits), a partire dalle più recenti. Le parti più vecchie che non ci stanno vengono escluse (a meno che un [riassunto](summaries.md) non le copra).
3. Il **prompt utente** con le istruzioni per la nuova parte.

*Mostra il prompt* su qualsiasi parte mostra esattamente che cosa è stato inviato. Vedi [Prompt del libro](prompts.md) per i template.
