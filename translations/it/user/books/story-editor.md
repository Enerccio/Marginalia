---
label: Editor della storia
order: 90
---

# Editor della storia

La scheda **Story** di un libro è il posto in cui scrivi. Mostra le parti del [ramo attivo](branches-and-story-tree.md)
dall'inizio alla fine.

![L'editor della storia](../../images/hero-story-editor.png)

Questa pagina descrive la disposizione su computer. Su un telefono la storia occupa una sola colonna, con l'outline in un pannello a scomparsa, vedi
[Usare Marginalia sul telefono](../phone.md#the-story).

| Area | |
|---|---|
| **Outline** (a sinistra) | Una voce per ogni parte, `#1`, `#2`... con l'ID della parte nel database. Fai clic su una voce per scorrere fino alla parte (se non è ancora caricata, vengono caricate prima le parti che la precedono). L'intestazione mostra quante parti ha il ramo. Una parte che ha un [riassunto](summaries.md) ha una piccola icona a forma di documento dopo la sua voce. L'estensione [Chapter Marker](../extensions/chapter-marker.md) mostra qui i titoli dei capitoli. |
| **Lorebook** (a sinistra, accanto a Outline) | Uno sguardo al lore del libro, con una casella di ricerca e una modifica rapida del testo di una voce, vedi [La scheda Lorebook](#the-lorebook-tab). |
| **Annotations** (a sinistra, accanto a Outline) | Le [note](annotations.md) su passaggi della storia, per l'intero libro. |
| **Planner** (a sinistra, accanto a Outline) | Le scene che hai in programma di scrivere, un elenco che compili a mano, vedi [La scheda Planner](#the-planner-tab). |
| **Story** (al centro) | Il testo di ogni parte, con il suo menu (☰) e i suoi metadati a destra, e sotto la barra inferiore. |
| **Barra inferiore** | Il pulsante **Summaries** (icona a elenco) e il menu delle impostazioni (⚙) a sinistra, la riga di comando e il pulsante **+** a destra. |

Ecco come si presenta un libro nuovo. Sono tutte schede che puoi disporre come preferisci, storia compresa, vedi
[Disporre le schede](#arranging-the-tabs). Il divisore tra la barra laterale e la storia si può trascinare: Marginalia
ricorda dove l'hai lasciato (la posizione è salvata con il libro) e lo rimette lì quando riapri il libro.

La storia si apre sempre in fondo, sulla parte più recente. Un libro lungo non viene disegnato tutto in una volta: vengono caricate
solo le ultime parti, e quelle precedenti si aggiungono sopra man mano che scorri verso l'alto, senza spostare la parte che stai leggendo. Le parti all'altro
capo vengono tolte di nuovo, così non ne restano caricate più di quante ne indica l'impostazione **Parts loaded at once in the story** del tuo
[account](../account.md) (se è vuota, vengono caricate tutte). Se scorri più velocemente di quanto arrivino le parti, un'indicazione *Loading
earlier parts* (o *later parts*) sul bordo segnala che c'è dell'altro. Facendo clic su una parte nell'outline, o trovandone una
con la ricerca, vengono caricate le parti circostanti, e iniziando una nuova parte torni alla fine della storia.

<a id="searching-the-story"></a>

### Cercare nella storia

Sopra l'outline c'è un campo per cercare nel testo del **ramo in cui ti trovi** (la ricerca dell'albero della storia
cerca in tutti i rami). Poiché un libro lungo non viene caricato tutto in una volta, la ricerca del browser (Ctrl+F) non può trovare
il testo nelle parti non caricate; questa invece sì.

- Scrivi quello che cerchi; la ricerca parte quando smetti di digitare. Se scrivi più parole, devono trovarsi tutte nella stessa parte, una frase
  va tra virgolette doppie (`"old key"`) e `*` sta per qualsiasi carattere (`light*house`). Maiuscole e minuscole non contano.
- Ogni punto in cui compare una parola è una corrispondenza, e le corrispondenze sono numerate lungo tutto il ramo. Sotto il campo vedi
  *Match 3 of 27, in part #5* e una barra che indica a che punto sei. La storia scorre fino alla corrispondenza e carica le parti circostanti
  se non sono già caricate.
- I pulsanti **su** e **giù** portano alla corrispondenza precedente e a quella successiva (dopo l'ultima si ricomincia dalla prima).
  **Enter** nel campo fa lo stesso del pulsante giù, **Shift+Enter** lo stesso del pulsante su.
- Tutte le corrispondenze nelle parti caricate sono evidenziate nel testo, quella in cui ti trovi con un colore più intenso. Svuota il
  campo per togliere l'evidenziazione.

Sul telefono la ricerca si trova nel pannello a scomparsa dell'outline; il pannello si chiude quando mostra una corrispondenza, riaprilo per passare alla successiva.

<a id="the-lorebook-tab"></a>

### La scheda Lorebook

La scheda **Lorebook** della barra laterale mostra il lore del lorebook del libro senza lasciare la storia, così non devi
cambiare scheda per controllare cosa dice una voce o per correggerne una parola. Viene riletta ogni volta che torni alla scheda *Story*, quindi
le modifiche che hai fatto nella scheda *Lorebook* del libro compaiono subito.

- La **casella di ricerca** in alto mostra solo le voci che contengono il testo nel nome, nel contenuto, nella nota o nel filtro (maiuscole e minuscole non contano).
- La **penna** di una voce apre una piccola finestra con il nome, l'indicazione se la voce è usata, il filtro e il modo in cui viene cercato, il contenuto
  e la nota; **Save** li salva (i tag, l'ordine e le impostazioni di attivazione si cambiano nella scheda *Lorebook* del libro). Non si può
  cambiare nulla mentre un agente lavora sul lorebook.
- Il **pulsante di espansione** (⤢) apre l'[editor del lorebook a schermo intero](../lorebooks/lorebooks.md#editing-in-full-screen) (solo su computer): quello
  accanto alla casella di ricerca lo apre sul lorebook, quello di una voce su quella voce, quello di un sotto-lorebook (con *Include sub lorebooks*) su
  quel lorebook. La scheda viene caricata di nuovo quando chiudi l'editor.

- Ogni voce è una riga con il suo nome e la penna; la freccia la apre per mostrarne il **contenuto** (visualizzato come Markdown) e il **testo che la attiva** (il
  *Filtering Text/Pattern*, con una nota quando è un'espressione regolare).
- **Include sub lorebooks** mostra il lorebook e ciascuno dei suoi sotto-lorebook (e i loro, a qualsiasi profondità) come righe a sé, con le rispettive voci
  sotto; fai clic sulla freccia di un lorebook per nasconderne le voci. Senza questa opzione sono elencate solo le voci del lorebook del libro.
- Le voci e i lorebook disattivati (non usati per la storia) sono mostrati attenuati.
- Un libro senza lorebook mostra invece un avviso.

![La scheda Lorebook con due voci aperte](../../images/story-lorebook-tab.png)

Come ogni scheda dell'editor, può essere trascinata fuori in un pannello a sé, vedi sotto.
<a id="the-planner-tab"></a>

### La scheda Planner

La scheda **Planner** è un elenco delle scene che vuoi far attraversare alla storia, nell'ordine in cui le vuoi. Ogni scena contiene i dettagli di un turno che
la scrive: un **title** per l'elenco, la **scene setting**, il **POV character**, i **present characters** e le **instructions**, cioè gli stessi quattro
campi del modulo del nuovo turno.

![La scheda Planner con quattro scene, di cui la prima già scritta](../../images/planner-tab.png)

- **Add scene** apre un modulo per una nuova scena, che va in fondo all'elenco. La penna modifica una scena, le frecce la spostano su o giù, il cestino la elimina.
- Il **+** nella riga di una scena **inserisce una nuova scena** subito sotto, tra quella scena e la successiva.
- Il pulsante di unione di una scena **la unisce con la successiva**: si apre un modulo con i dettagli di entrambe già messi insieme (i due titoli, le ambientazioni
  e le istruzioni una sotto l'altra, i personaggi presenti di entrambe, il personaggio POV della prima; quando la seconda scena ne ha un altro, il modulo
  indica quale). Cambia ciò che non va e premi **Merge** (oppure <kbd>Ctrl/Cmd+Enter</kbd>): le due scene diventano una sola, al posto della prima. Risulta
  completata solo se lo erano entrambe.
- **Import from the branch** aggiunge una scena per ogni parte del ramo su cui si trova il libro (dalla prima parte alla più recente) che ha i dettagli del turno: la sua
  ambientazione, il personaggio POV, i personaggi presenti e le istruzioni, con la prima riga delle istruzioni come titolo. Le parti senza dettagli del turno
  vengono saltate, e le scene si aggiungono dopo quelle che hai già, non segnate come completate. Usalo per pianificare la riscrittura di una storia che hai già scritto: importa, unisci i turni
  che vanno insieme, inserisci ciò che manca, poi scrivi le scene su un nuovo ramo o in una copia del libro.
- La casella davanti a una scena indica che è **completata** (scritta): il titolo è barrato e la scena è attenuata. Nulla la controlla al posto tuo, spuntala
  quando hai scritto la scena. La riga sopra l'elenco conta quante sono completate.
- **Fai clic su una scena** per mettere i suoi dettagli nel **modulo del nuovo turno** (il modulo si apre, con l'ambientazione, il POV, i personaggi presenti e le istruzioni della
  scena al suo interno; ciò che c'era viene sostituito) e premi **Generate** quando ti soddisfa. Sul telefono, prima si chiude il pannello a scomparsa.
- Le scene vengono salvate con il libro, quindi sono incluse nei suoi backup e nelle sue copie. Anche un modello può aggiungere scene: la [procedura guidata della trama](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  dell'estensione Arc Outline e un [agente](../agents.md) possono leggere e modificare il planner con i [comandi](../commands/index.md#the-planner); l'elenco
  mostra subito ciò che hanno aggiunto.

![Il modulo per una nuova scena](../../images/planner-scene-dialog.png)

![Un clic su una scena compila il modulo del nuovo turno con i suoi dettagli](../../images/planner-new-turn.png)

Come ogni scheda dell'editor, può essere trascinata fuori in un pannello tutto suo, vedi sotto.

<a id="arranging-the-tabs"></a>

### Disporre le schede

L'editor è un insieme di schede: la **Story** vera e propria (le parti e la barra inferiore sotto di esse), l'**Outline**, il **Lorebook** e le
schede aggiunte dalle [estensioni](../extensions/index.md) (Characters, Arcs, Side Query...). Trascina una scheda per la sua intestazione per
riorganizzarle (solo su desktop, il telefono mantiene un'unica colonna con l'outline in un pannello a scomparsa). Un nuovo libro ha l'Outline e il Lorebook in un pannello
a sinistra e la Story in una colonna tutta sua a destra; puoi mettere la storia dove vuoi, per esempio al centro con
l'outline da un lato e il lore dall'altro, oppure sopra l'outline:

- Rilasciala su una delle strisce tratteggiate che compaiono sopra, tra e sotto i pannelli di una colonna per **staccarla** in un
  pannello tutto suo in quella colonna; i pannelli di una colonna sono impilati uno sotto l'altro.
- Rilasciala su una delle strisce verticali a sinistra, a destra o tra le colonne per **staccarla di lato**: ottiene una
  colonna tutta sua, accanto alle altre. Allarga l'editor con i divisori per fare spazio ad altre colonne.

I pannelli e le colonne sono separati da divisori: trascinali per dare a ogni pannello lo spazio che ti serve. Le dimensioni vengono salvate
con la disposizione.

![La barra laterale con Characters in una colonna tutta sua e Side Query sotto](../../images/story-editor-tabs.png)

- Rilasciala sull'intestazione delle schede o sul corpo di un altro pannello per **unirla** a quel pannello (rilasciandola su una scheda la si mette prima di quella
  scheda, rilasciandola sul corpo la si mette per ultima). Un pannello che perde la sua ultima scheda scompare, e lo stesso vale per una colonna senza pannelli.

La disposizione e le dimensioni vengono salvate con il libro, quindi sono le stesse la prossima volta che lo apri e in qualsiasi browser, e lo stesso vale per la scheda
mostrata da ciascun pannello. La scheda di un'estensione non caricata conserva il suo posto per quando
l'estensione tornerà.

La storia è sempre da qualche parte: la sua scheda non può essere chiusa, e una scheda che si trova in un pannello insieme ad altre è nascosta
mentre ne è selezionata un'altra. Tutto ciò che mostra una parte riporta in primo piano la storia: fare clic su una voce dell'outline, su un risultato della
ricerca, scegliere un ramo nell'[albero della storia](branches-and-story-tree.md) e avviare una generazione selezionano prima la scheda **Story**.
Mentre una generazione prepara il suo prompt (di solito pochi secondi) le altre schede sono disattivate; quando il modello inizia a scrivere, sono
di nuovo utilizzabili, vedi [sotto](#while-a-part-is-generated).

<a id="minimizing-tabs"></a>

### Ridurre a icona le schede

Ogni scheda tranne la storia ha un piccolo pulsante **⌄** (freccia verso il basso) accanto al nome. Serve a **ridurre a icona** la scheda: la scheda lascia il suo pannello (un pannello
le cui schede sono tutte ridotte a icona scompare temporaneamente) e una sua icona rotonda, un cerchio colorato con un disegno (un elenco per
l'outline, un libro per il lorebook, un fumetto per le annotazioni, una lente d'ingrandimento per Side Query e così via; una scheda di
un'estensione priva di disegno riceve una o due lettere), compare in una barra sul
bordo dell'editor. Passa il mouse sopra l'icona per vedere di quale scheda si tratta. Nulla viene chiuso, la scheda conserva ciò che stava mostrando. Fai clic
sull'icona e la scheda torna nel pannello e nella posizione tra le schede in cui si trovava, e viene mostrata.

La barra è presente finché c'è qualche scheda ridotta a icona. Il pulsante in cima (le frecce circolari) sposta la barra sul lato successivo
dell'editor, in senso orario: sinistra, alto, destra, basso. La storia non può essere ridotta a icona, quindi sullo schermo c'è sempre qualcosa.

![Schede ridotte a icona nella barra sul bordo dell'editor](../../images/story-minimized-tabs.png)

Le icone sono in ordine alfabetico secondo i nomi delle schede finché non lo cambi: trascina un'icona su un'altra e prenderà
il posto di quella. Quali schede sono ridotte a icona, dove si trova la barra e l'ordine delle icone vengono salvati con il libro, insieme alla disposizione e alle dimensioni.

<a id="the-default-arrangement"></a>

### La disposizione predefinita

Un nuovo libro si apre con la disposizione standard (l'outline, il lorebook e le annotazioni a sinistra, la storia a
destra). Per far diventare standard la tua disposizione, sistema le schede come preferisci (pannelli, dimensioni, schede ridotte a icona, il lato della
barra) e scegli **Save layout as my default** nel menu delle impostazioni (⚙) della storia. Ogni libro che non ha una disposizione
propria (un libro che non hai riorganizzato) si aprirà quindi con questa; un libro che hai sistemato mantiene la sua disposizione. La disposizione predefinita viene
conservata nelle tue impostazioni utente.

Per tornare alla disposizione predefinita, scegli **Restore default layout** nel menu delle impostazioni (⚙) della storia e conferma. Si tratta di
quella che hai salvato, oppure di quella standard se non ne hai salvata nessuna. Riporta al loro posto solo le schede (e dimentica le dimensioni e ciò che è
ridotto a icona): i tuoi testi, la scheda mostrata da ciascun pannello e le schede delle estensioni restano, queste ultime nel primo pannello.
<a id="writing-the-next-part"></a>

## Scrivere la parte successiva

1. Fai clic su **+** nell'angolo in basso a destra. Si apre il pannello *New Turn Instructions*.
2. Compila i campi. Sono tutti facoltativi, ma il modello ha bisogno di almeno qualche indicazione:

   | Campo | |
   |---|---|
   | **Scene Setting** | Dove e quando si svolge la parte, per esempio *Il faro, una notte di tempesta nel tardo autunno*. |
   | **POV Character** | Il personaggio dal cui punto di vista è scritta la parte. |
   | **Present Characters** | Chi è presente nella scena, e in quale stato. |
   | **Instructions** | Che cosa deve succedere in questa parte. |

   *Scene Setting*, *POV Character* e *Present Characters* vengono compilati a partire dall'ultima parte, quindi devi cambiare solo
   ciò che è diverso. *Instructions* è vuoto ogni volta.
3. Fai clic su **Generate**.

![Il pannello New Turn Instructions](../../images/new-turn-instructions.png)

La nuova parte compare in fondo e si riempie man mano che il modello la scrive. Con i [modelli di ragionamento](../inference-providers.md#reasoning-models)
compare prima il ragionamento, sotto **View Reasoning**.

Mentre una parte viene generata, il pulsante **+** si trasforma in un pulsante rosso **Stop**. Interrompendo la generazione, il testo scritto fino a quel momento
resta come parte.

<a id="while-a-part-is-generated"></a>

### Mentre una parte viene generata

Per i primi secondi, mentre il prompt viene composto a partire dal libro, l'intera finestra del libro resta in attesa. Non appena il modello inizia
a scrivere, sono bloccate solo la nuova parte e quelle che la precedono:

- **La nuova parte** non si può toccare finché non è terminata: niente modifiche, niente menu.
- **Le parti precedenti** restano dove sono: puoi modificarle, annotarle e riscriverle, ma non eliminarle, unirle o creare diramazioni da esse, e la
  storia resta sul suo ramo (nessuno swipe, nessun cambio di ramo). Una modifica a una parte precedente, o al lore, non arriva alla
  parte in fase di scrittura: il suo prompt era già stato composto. Vale per ciò che viene dopo.
- **Tutto il resto è libero**: il lore, le impostazioni e il prompt del libro, le schede della barra di sinistra (domanda a margine, schema dell'arco narrativo, note...),
  la barra dei comandi. Una richiesta al modello attende che si liberi una connessione del modello, se la generazione occupa l'unica disponibile.
- **In attesa**: un secondo turno, cerca e sostituisci, un'importazione nel libro e l'eliminazione di massa. Anche le schede dell'albero e dei backup restano in attesa.

Ciò che la finestra mostra in grigio viene rifiutato anche quando lo richiede un comando, un agente o un'estensione: Marginalia indica che cosa lo impedisce
(*This is in use: …*).

**Uscire dal libro interrompe la generazione.** Il pulsante di uscita chiede prima conferma; *Yes* equivale a **Stop**: ciò che è arrivato viene conservato. Chiudere
la scheda del browser ha lo stesso effetto, e il browser chiede conferma prima che la scheda venga chiusa o ricaricata mentre una parte è in fase di generazione. Una breve interruzione
della rete, o un portatile chiuso per un minuto, non equivalgono a uscire: la pagina ritorna e mostra ciò che è arrivato nel frattempo.

Quando il modello restituisce un errore (server non raggiungibile, chiave API errata, contesto troppo lungo...), l'errore viene mostrato.
Se non era ancora arrivato alcun testo, la storia resta com'era: una nuova parte o un nuovo swipe vengono rimossi, e una parte rigenerata riprende il
testo precedente. Il testo già arrivato prima dell'errore viene conservato, come con **Stop**. Risolvi il problema e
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

Non sai che cosa dovrebbe succedere dopo? **Draft Instructions**, sotto il campo *Instructions* del pannello, permette al modello di scrivere
le istruzioni al posto tuo, come le scriveresti tu. Si apre una finestra con:

| | |
|---|---|
| **Guidance** | Di che cosa dovrebbe trattare la parte: un'idea di massima, una direzione ("lei lo affronta a proposito della lettera"), oppure niente del tutto, e il modello continua la storia dove essa conduce. All'inizio contiene ciò che hai già scritto in *Instructions*. |
| **Plan of the Story** | Solo quando qualcosa ne fornisce uno. Lo fa l'[Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter), con i dati del capitolo corrente. È di sola lettura; il modello lo segue. |

**Draft Instructions** avvia il modello e fa comparire la risposta man mano in **Drafted Instructions**, che puoi modificare o svuotare
prima di proseguire; **Draft Again** fa un altro tentativo, **Stop** conserva ciò che è arrivato. Nulla cambia finché non fai clic su
**Use as Instructions**: a quel punto il testo sostituisce le *Instructions* del pannello (gli altri campi non vengono toccati) e il pannello si apre
di nuovo, pronto per **Generate**.

Il modello riceve la storia fino a quel punto (la parte più vecchia sotto forma di [riassunti](summaries.md), come in una generazione), l'ambientazione della scena, il POV e
i personaggi presenti indicati nel pannello, il lore dell'ultima parte, le tue istruzioni più recenti come esempi di come le scrivi, la tua
guida e il piano. Non vede le voci del tuo lorebook che un nuovo turno attiverebbe. La richiesta è
l'[impersonate prompt](prompts.md#impersonate-prompt). Il modello è quello del libro; abbozzare le istruzioni consuma token come qualsiasi richiesta.

![Abbozzare le istruzioni del turno successivo](../../images/impersonate-dialog.png)

La stessa funzione è disponibile con il comando [`/impersonate`](../commands/index.md), che restituisce il testo. Gli [agenti](../agents.md) non lo ricevono: scrivono
la storia con istruzioni proprie.

<a id="the-settings-menu"></a>

## Il menu delle impostazioni

Il menu delle impostazioni (⚙) nella barra in basso raggruppa ciò che agisce sull'intera storia. **Search and replace** è in cima; il resto si trova in sottomenu
(anche sul telefono, tranne le voci disponibili solo su desktop):

| Sottomenu | Voci |
|---|---|
| **Appearance** | **Change Styles For Text**, **Highlight Generated Text** e **Annotations in the margin** (solo desktop, l'ultima) |
| **Analysis** | **Annotate a range of parts with AI**, **Create summaries**, **Take lore notes with an agent**, **Automatic annotation**, **Phrase watch list**, **Branch Tokens**, **Lore Usage**, **Statistics** |
| **Import & export** | **Import**, **Export story** (e le voci delle estensioni che importano o esportano, come **Export instructions**) |
| **Cleanup** | **Clear history of the book**, **Empty trash of the history**, **Mass delete** |
| **Layout** (solo desktop) | **Save layout as my default**, **Restore default layout** |

Le voci aggiunte dalle [estensioni](../extensions/index.md) si trovano nel sottomenu più adatto, oppure in fondo al menu. I tasti associati alle voci sono in
*Settings → Keyboard shortcuts*, dove ogni voce è indicata insieme al suo sottomenu (*Analysis › Statistics*). Le sezioni seguenti spiegano dove si trova ciascuna voce.
<a id="the-part-menu"></a>

## Il menu della parte

Ogni parte ha un menu (☰) nell'angolo in alto a destra. **Edit**, **Discard Changes**, **Regenerate**, **Swipe**, **Redraft**, **History** e **Images** si trovano
direttamente nel menu, **Delete** è l'ultima voce, e il resto è raccolto in quattro sottomenu: **Annotations** (*Annotate part*, *Annotate with AI*), **Summary**
(*Generate summary* / *View summary*, *Delete summary*), **Inspect** (*Show Prompt*, *Compare Prompt*, *Token Usage*, *Lore Usage*) e **Branch & merge** (*Branch Story*,
*Merge into previous part*). Un sottomenu che non contiene nulla per quella parte non viene mostrato. Il Reviewer aggiunge il proprio sottomenu **Review** dopo *Summary*. Le voci:

| Voce | |
|---|---|
| **Edit** | Trasforma il testo in un campo modificabile. **Save** (la stessa voce di menu) lo salva. Anche avviare una generazione o lasciare la scheda salva le modifiche aperte. |
| **Discard Changes** | Solo mentre il testo è in modifica: chiude il campo senza salvare, e la parte conserva il testo dell'ultimo salvataggio. Se hai cambiato il testo, prima ti viene chiesta conferma. |
| **Regenerate** | Scrive di nuovo l'ultima parte, sostituendone il testo. Solo sull'ultima parte. |
| **Swipe** | Scrive un'altra versione dell'ultima parte e conserva quella vecchia come ramo separato. Solo sull'ultima parte. Vedi [Rami e albero della storia](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Redraft** | Permette al modello di riscrivere questa parte seguendo le tue istruzioni, su qualsiasi parte, vedi [più avanti](#redrafting-a-part). Non disponibile mentre il testo è in modifica. |
| **History (n)** | Le [versioni del testo](version-history.md) della parte, con il numero di versioni: puoi confrontarle, ripristinarne una, dare un nome a una di esse. Non disponibile mentre il testo è in modifica. |
| **Annotate part** | Crea una [nota](annotations.md#making-an-annotation) sull'intera parte. Per annotare delle parole, selezionale e fai clic con il tasto destro (**Annotate selection**). |
| **Annotate with AI** | Lascia che un modello [riveda la parte](annotations.md#letting-a-model-annotate) e proponga delle note. Non disponibile mentre il testo è in modifica. Per più parti insieme usa **Annotate a range of parts with AI** nel menu delle impostazioni (⚙), e per ogni nuova parte **Automatic annotation** (vedi [Annotazioni](annotations.md#annotating-every-new-part-automatically)). |
| **Branch Story** | Avvia un nuovo ramo a partire da questa parte, vedi [Rami e albero della storia](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Merge into previous part** | Aggiunge il testo di questa parte a quella che la precede, vedi [più avanti](#merging-a-part-into-the-previous-one). Non disponibile sulla prima parte. |
| **Show Prompt** | Mostra il prompt esatto inviato al modello per questa parte, nelle schede *YAML*, *JSON* e *Raw*. |
| **Token Usage** | Mostra come è stato usato il contesto del modello per questa parte: un grafico delle sezioni del prompt (istruzioni del modello, lore, immagini della lore, riassunti, storia fino a quel punto, le tue istruzioni, spazio riservato alla risposta) e la dimensione di ogni messaggio inviato al modello. Se una parte della storia non ci stava, indica quante parti sono state lasciate fuori. Le parti scritte prima che questi dati venissero registrati non hanno il grafico. |
| **Lore Usage** | Elenca le voci del [lorebook](../lorebooks/index.md) finite nel prompt di questa parte, con i token che ciascuna è costata e che cosa l'ha richiamata (il prompt, oppure il contenuto di un'altra voce quando il lorebook cerca più in profondità). Per le parti scritte a mano, scritte prima che questi dati venissero registrati o scritte per un libro senza lorebook, viene indicato che non è stato registrato nulla. Per l'intero libro usa **Lore Usage** nel menu delle impostazioni (⚙), vedi [più avanti](#which-lore-entries-were-used). |
| **Images** | Allega immagini alla parte, vedi [Immagini](#images). |
| **Generate summary** / **View summary** | Riassume la storia fino a questa parte, oppure mostra il riassunto, vedi [Riassunti](summaries.md). |
| **Delete summary** | Rimuove il riassunto di questa parte. Per un [meta-riassunto](summaries.md#meta-summaries) chiede se scomporlo o eliminarlo del tutto. |
| **Delete** | Elimina la parte, vedi [più avanti](#deleting-a-part). |

*Regenerate* e *Swipe* usano i dettagli del turno dell'ultima parte (vedi [più avanti](#turn-details)). Per cambiare ciò che
deve accadere, modificali prima.

![Il menu di una parte, con il sottomenu Inspect aperto](../../images/story-part-menu.png)

![Token Usage di una parte](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadati della parte

Accanto a ogni parte:

| | |
|---|---|
| **Order #n \| DB ID: m** | La posizione della parte nel ramo e il suo ID nel database. |
| **Model** | Il provider di inferenza che ha scritto la parte. |
| **Tokens: x (y)** | `x` token di testo nella parte, `y` token nel prompt che l'ha prodotta. |
| **Words** | Le parole della parte. |
| **Turn Details** | Le istruzioni da cui è stata scritta la parte. |

<a id="turn-details"></a>

### Dettagli del turno

**Turn Details** apre i campi *Scene Setting*, *POV Character*, *Present Characters* e *Instructions* da cui è stata
scritta la parte. Per l'ultima parte si possono modificare (le modifiche vengono salvate subito) e vengono usati da *Regenerate* e
*Swipe*. Per le parti precedenti sono in sola lettura.

![Dettagli del turno di una parte](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Modificare il testo

Il testo generato è tuo e puoi cambiarlo. Scegli **Edit** nel menu della parte, modifica il testo e scegli **Save**. Le parti
modificate vengono inviate al modello così come le hai cambiate.

Modificare una parte coperta da un [riassunto](summaries.md) rende quel riassunto superato; Marginalia se ne accorge alla
generazione successiva e scarta il riassunto. Perché questo non accada a sorpresa, **Save** controlla prima il nuovo testo: quando
il salvataggio renderebbe superati dei riassunti, una finestra indica quanti e offre **Back to editing** (non viene salvato nulla, l'editor resta
aperto con il tuo testo), **Save anyway** (i riassunti diventano superati) e **Save and revalidate summaries** (il testo viene
salvato e i riassunti restano validi, per una modifica che non altera ciò che dicono, come un refuso). Il controllo viene eseguito per
**Save** (il menu, la scorciatoia e il pulsante dell'editor); i salvataggi automatici, per esempio quando avvii una generazione
con l'editor aperto, non chiedono nulla.

<a id="keyboard-shortcuts"></a>

## Scorciatoie da tastiera

Su un computer (il [layout per telefono](../phone.md) non ne ha) il ciclo di scrittura funziona con la tastiera:

| Tasto | |
|---|---|
| `+` | Apre il pannello *New Turn Instructions* con il cursore in *Instructions*. |
| `Ctrl+Enter` | Genera dal pannello aperto. `Esc` lo chiude; la tastiera torna alla storia. |
| `Ctrl+.` | Ferma la generazione in corso. |
| `s` / `r` | **Swipe** / **Regenerate** dell'ultima parte. |
| `e` | Apre l'editor della parte più visibile sullo schermo (l'ultima parte quando nessuna lo è). |
| `Ctrl+S` | Salva la parte che si sta modificando (anche mentre il cursore è nel suo testo). |
| `/` | Porta il cursore nella barra dei comandi (prima viene mostrata la scheda della storia). |
| `Ctrl+Shift+F` | Apre la scheda *Outline* e porta il cursore nella ricerca del ramo (`Enter` / `Shift+Enter` vanno al risultato successivo / precedente). |
| `Ctrl+Shift+H` | Apre la finestra *Search and replace* del libro. |
| `a` | **Annotate selection**: crea una nota sul testo selezionato in una parte. |
| `Alt+PageDown` / `Alt+PageUp` | Mostra la scheda successiva / precedente, scorrendo le schede di tutti i fogli nell'ordine del layout e poi ricominciando. |

Un tasto senza `Ctrl`, `Alt` o `Meta` (come `+`, `s`, `r`, `e`, `a`, `/`) funziona solo quando nessun campo di testo è attivo, così non
intralcia mai la digitazione. Le scorciatoie funzionano nella scheda della storia del libro aperto e non mentre sopra di essa è aperta
un'altra finestra. I pulsanti mostrano il proprio tasto nel suggerimento a comparsa, e il menu dell'ultima parte lo mostra dopo *Edit*, *Regenerate* e *Swipe*. Su un Mac `Cmd` funziona dove un tasto indica `Ctrl` (a meno che tu non abbia assegnato quel tasto `Cmd` a un'altra azione). Puoi cambiare ogni tasto in
[Impostazioni → Scorciatoie da tastiera](../account.md#keyboard-shortcuts).
<a id="deleting-a-part"></a>

## Eliminare una parte

**Delete** rimuove la parte dalla storia. Le parti che la seguivano restano e proseguono dalla parte che la precedeva, quindi eliminare una parte a metà della storia si limita a toglierla. Se elimini l'ultima parte, quella che la precede diventa la nuova fine del ramo.

<a id="deleting-many-parts-at-once"></a>

### Eliminare molte parti in una volta

Il menu delle impostazioni (⚙) contiene **Mass delete**. Attivandolo compare una casella di spunta a sinistra di ogni parte e, sotto la storia, una barra con il numero delle parti spuntate e un pulsante **Delete**. Spunta le parti di cui vuoi liberarti (le spunte si conservano mentre scorri, anche se la storia carica solo una finestra di parti alla volta); **Shift + clic** su una casella spunta (o deseleziona) tutte le parti comprese tra quella e quella su cui avevi fatto clic in precedenza; una parte spuntata è colorata di rosso. Poi premi **Delete**: dopo una conferma le parti vengono eliminate una per una, con una barra di avanzamento che non si può interrompere. Vengono eliminate come si elimina una singola parte: le parti che seguivano una parte eliminata proseguono dalla parte che la precedeva, e le parti eliminate finiscono nel cestino. A quel punto la storia viene mostrata di nuovo e l'eliminazione multipla è disattivata. **Cancel** nella barra, oppure scegliere di nuovo **Mass delete**, la disattiva senza eliminare nulla. Anche l'avvio di una generazione la disattiva. Una parte spuntata su cui sta lavorando una finestra o una traduzione viene lasciata nella storia, e Marginalia dice che cosa la sta occupando.

![Eliminazione multipla con alcune parti spuntate](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Riscrivere una parte

**Regenerate** e **Swipe** agiscono solo sull'ultima parte e la scrivono da zero. **Redraft** agisce su qualsiasi parte, anche una vecchia a metà della storia, e conserva ciò che non chiedi di cambiare. Scegli **Redraft** nel menu della parte:

1. Scrivi che cosa deve cambiare in **Instructions for the redraft**: *aggiungi più dialogo tra i due*, *allunga il combattimento*, *togli la spiegazione della mappa*, *lascia il finale com'è*. Se le istruzioni sono vuote, la parte viene scritta di nuovo con gli stessi eventi.
2. Scegli **Length** se la parte deve diventare **Shorter** o **Longer** (il valore predefinito è **Same length**): dopo le tue istruzioni viene aggiunta una frase che lo richiede (vedi [Redraft Shorter Prompt e Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Scegli **Redraft**. Il testo arriva man mano in **Redrafted text**; **Stop** lo interrompe prima della fine. Scegli **Redraft again** per un altro tentativo, anche con istruzioni diverse. **Differences** mostra, parola per parola, che cosa è cambiato rispetto alla parte.
   Quando la parte ha [annotazioni](annotations.md) aperte, **Deal with the open annotations of the part** (spuntata all'inizio) le passa anche al modello, e **Apply** le segna come risolte.
3. Il testo riscritto è un campo che puoi ancora modificare (l'icona nell'angolo lo ingrandisce fino a contenere tutto il testo), e **Differences** tiene conto delle tue modifiche. **Apply** sostituisce il testo della parte con questo; **Close** lo scarta. Nulla cambia nel libro prima di **Apply**.

![La finestra di riscrittura: le istruzioni, il nuovo testo e le differenze](../../images/redraft-dialog.png)

Il modello riceve i [prompt di riscrittura](prompts.md#redraft-prompt): la parte, le tue istruzioni, la storia che precede la parte (la storia più vecchia sotto forma di [riassunti](summaries.md) dove ce ne sono di validi, il resto come testo, a partire dalla parte più recente quando non ci sta tutto), tanta parte della storia successiva quanta ne ci sta (fino a un quarto dello spazio), il lore che i lorebook assegnano ora a quella parte (ricalcolato per il turno della parte, così la modifica di una voce arriva anche alla riscrittura; il lore con cui la parte era stata scritta viene usato solo quando il libro non ha un lorebook), il punto di vista, il tempo verbale e lo stile del libro, e l'ambientazione della scena, il personaggio del punto di vista, i personaggi presenti e le istruzioni del turno da cui la parte è nata. La storia successiva alla parte è inclusa perché il nuovo testo continui a collegarsi a essa: gli eventi su cui si basano le parti seguenti dovrebbero restare.

La parte conserva il suo posto, il suo riassunto, le sue immagini e le informazioni su come è stata generata; il testo, il numero di parole e di token vengono sostituiti e la parte risulta modificata. Applicare la riscrittura è una modifica come **Save** nell'editor, quindi i [riassunti](summaries.md) che descrivono il vecchio testo diventano superati, e Marginalia dice quanti sono. Un riassunto sulla parte stessa è uno di questi.

Quando un riassunto descrive la parte (ne ha uno la parte stessa, oppure una parte più recente del ramo), la finestra presenta la casella di spunta **Revalidate the summaries this redraft makes outdated**, inizialmente non spuntata. Spuntala quando i riassunti dicono ancora la cosa giusta (la riscrittura ha cambiato le parole, non ciò che accade): **Apply** ne ricalcola allora l'hash e restano validi. Lasciala senza spunta quando gli eventi sono cambiati, e crea di nuovo i riassunti.

La finestra non blocca la storia, vedi [Lavorare accanto alla finestra](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Lavorare accanto alle finestre di riscrittura e di annotazione

Su un computer le finestre **Redraft** e **Annotate with AI** stanno a destra della storia e la lasciano utilizzabile: puoi leggere, scorrere e modificare la storia mentre il modello scrive. Trascina una finestra per il titolo per spostarla, o per il bordo per ridimensionarla. La freccia (⌄) nel titolo ripiega la finestra nel [pannello delle esecuzioni](#the-panel-of-the-runs) in basso a sinistra nella pagina: il modello va avanti, **Open** (o un clic sulla voce) riporta la finestra e **Stop** ferma il modello (quando ha finito, **Close** chiude la finestra). Su un telefono le finestre coprono ancora la storia, ma si ripiegano allo stesso modo.

![La finestra di riscrittura accanto alla storia mentre il modello scrive, e l'esecuzione nel pannello in basso a sinistra](../../images/redraft-beside-story.png)

**Close e Stop sono due cose diverse.** Lo **Stop** della finestra ferma il modello e la finestra resta con ciò che è arrivato. **Close** mentre il modello lavora non lo ferma: la finestra si ripiega nel pannello e il modello va avanti nella sua coda; quando la riapri, la risposta è nella finestra. Chiudi una finestra il cui modello ha finito, oppure usa **Close** nel pannello, e la finestra scompare; chiudere il libro o la scheda del browser ferma anche una finestra ripiegata. Lo stesso vale per le altre finestre che aspettano un modello: un **riassunto** (e *Create summaries*, *Rewrite all summaries*), il [Reviewer](../extensions/reviewer.md), la descrizione del libro, i generatori di lore e di scaletta, i generatori di immagini e di manga, e lo scrittore di personas di Beta Readers. Anche le finestre *Studio* e *Convert* dell'audiolibro non bloccano la pagina; chiuderle non ha mai fermato la conversione.

Mentre una finestra è aperta (o ripiegata) su una parte, la parte mostra accanto al suo menu che cosa sta facendo (*Redrafting · The book*), e **Regenerate**, **Swipe**, **Redraft**, **Annotate with AI**, **Merge into previous** e **Delete** sono disattivati per quella parte, così la finestra non perde la sua parte. Modificare la parte resta possibile. Chiudere il libro chiude le sue finestre e ferma i loro modelli. Una parte su cui sta lavorando un [traduttore](../extensions/real-language-translator.md) mostra *Translating the speech of the part...* nello stesso modo, e due traduttori non lavorano mai contemporaneamente sulla stessa parte: il secondo dice che la parte è in uso.

- Quando usi **Apply** per una riscrittura dell'intera parte e la parte è stata cambiata dopo l'apertura della finestra (nel frattempo l'hai modificata), Marginalia prima chiede conferma: **Differences** confronta allora la parte com'è adesso con la riscrittura, così vedi che cosa verrebbe sostituito applicandola; scegli **Apply anyway** o **Cancel**. Una riscrittura che [si applica da sola](annotations.md#annotating-every-new-part-automatically) non lo fa quando la parte è stata cambiata: la finestra aspetta invece te.
- Quando la parte è stata eliminata prima che tu usi **Apply** per la riscrittura o aggiunga le annotazioni, la finestra lo dice, non scrive nulla e si chiude.
<a id="the-panel-of-the-runs"></a>

### Il pannello delle attività

Tutto ciò che in questo momento sta lavorando sui tuoi libri con un modello è elencato in basso a sinistra in ogni pagina: una generazione, una riscrittura (redraft) o un'annotazione, una traduzione del traduttore [Real Language](../extensions/real-language-translator.md) o [Conlang](../extensions/conlang-translator.md), un rifacimento dei riassunti, il Knowledge Tracker che legge la storia, una conversione in [Audiobook](../extensions/audiobook.md), un comando della barra dei comandi che richiede un po' di tempo (*Draft instructions*, un riassunto...: la sua finestra sta di lato e si ripiega come le altre), un [agente](../agents.md) al lavoro. Sono elencate anche le finestre in cui aspetti una risposta, mentre il modello risponde: **Impersonate**, l'assistente di aiuto, una traduzione rapida, il designer di Conlang, una chat di Side Query (e l'assegnazione del nome alla sua scheda), Beta Readers o la procedura guidata per la trama. Il pannello elenca le tue attività di **tutte le pagine che hai aperte** (un'altra scheda, il telefono), non solo quelle avviate in questa pagina. Se non c'è niente in corso, non viene mostrato nulla. Anche la finestra dei Knowledge e State Tracker è una voce del pannello: se la chiudi mentre il modello lavora, si ripiega al suo interno.

![Il pannello delle attività aperto: la riscrittura ripiegata al suo interno, con la fine del testo del modello, Open e Stop](../../images/runs-panel.png)

- **Da chiuso** è una piccola barra: la prima attività, quante altre ce ne sono (*Translating the speech of the part... · 2 more*) e una barra in movimento mentre un modello lavora. Fai clic per aprire l'elenco; si apre da solo quando vi ripieghi una finestra.
- **Da aperto**, ogni attività mostra che cosa fa, il libro, da quanto tempo è in corso, che cosa sta aspettando e la fine di ciò che il modello scrive:
  - *Waiting for the model: 2 requests before this one* quando il modello è occupato con altre richieste (vedi *Connections* in [Fornitori di inferenza](../inference-providers.md));
  - *The model is thinking...* o *The model is writing...*, con sotto la fine del suo ragionamento o della sua risposta;
  - *Waits for you* quando l'attività aspetta una tua decisione (una riscrittura da applicare, una proposta del Knowledge Tracker da esaminare, la domanda del Prompt Inspector prima di una generazione, un comando della procedura guidata per la trama da autorizzare).
- **Stop** ferma l'attività, ovunque sia stata avviata. **Open**, o un clic sulla voce, mostra di nuovo una finestra ripiegata (solo nella pagina in cui era stata aperta) oppure l'attività stessa; diventa **Review** quando l'attività aspetta te. Un'attività del Knowledge Tracker apre il suo libro in questa pagina (se qui non è aperto un altro libro; altrimenti ti viene chiesto di chiudere prima quello), passa alla scheda Knowledge e mostra la revisione. Lo **Stop** di un agente lo mette in pausa. **Close** chiude definitivamente una finestra (e ferma il suo modello).
- **Ciò che è terminato** resta nell'elenco per due ore, sotto le attività in corso, con l'esito (*Completed*, *Failed*) e il tempo impiegato: una traduzione, dei riassunti, ciò che è seguito a una parte, la sessione di un agente, un'importazione, un lavoro proseguito dopo che hai lasciato la sua pagina. **Close** lo toglie dall'elenco. Una generazione della storia e le attività che hai fermato non vengono conservate.
- Su un computer puoi spostare il pannello usando la sua maniglia (⋮ alla sua sinistra); in questo browser resta dove lo lasci. Se si trova nella metà inferiore della pagina, quando lo apri cresce verso l'alto, come nel suo angolo, e rimane sempre all'interno della pagina. Quando occupa il posto del pulsante rotondo dell'[assistente di aiuto](../administration/help-assistant.md) (sopra un libro sono entrambi nell'angolo in basso a sinistra), il pulsante si sposta di lato e torna indietro quando il posto è libero.

Quando un'attività che hai avviato termina dopo che la sua pagina è stata chiusa, un'altra tua pagina aperta invia la relativa [notifica](../account.md#notifications) (per le attività che ne prevedono una, come il rifacimento dei riassunti).

**Che cosa viene rifiutato mentre qualcosa è in corso.** La parte successiva non viene generata finché è aperta una finestra di [riscrittura](#redrafting-a-part) del libro (chiudila, o applicala, prima) o mentre un comando della barra dei comandi sta per generare. Una parte non viene unita a quella precedente mentre una finestra o una traduzione lavora su quest'ultima, e la ricerca e sostituzione esclude la parte che una generazione sta scrivendo (viene contata come saltata). Un [agente](../agents.md) non si avvia su un libro che è aperto in una finestra o su cui sta lavorando qualcos'altro. Quando più attività aspettano lo stesso modello, la tua prossima generazione passa davanti all'annotazione, alla traduzione o all'audio della parte che la precede.

<a id="redrafting-only-a-passage"></a>

### Riscrivere solo un passaggio

Per riscrivere alcune frasi lasciando intatto il resto della parte, selezionale nel testo della parte e fai **clic destro** (una pressione prolungata sul telefono): nel menu c'è **Redraft selection**. (Il menu ☰ della parte non offre questa funzione, perché in alcuni browser aprirlo può far perdere la selezione.) La finestra funziona come descritto sopra, con due differenze: mostra il **Selected text**, e la riscrittura è soltanto il testo che lo sostituisce. Il modello riceve l'intera parte con la selezione evidenziata, insieme alla storia e al lore circostanti, in modo che il nuovo passaggio si colleghi alle frasi che lo precedono e lo seguono. **Differences** confronta la selezione con il testo riscritto; **Apply** mette il testo riscritto al posto della selezione e conserva il resto della parte, compresi lo spazio o l'interruzione di riga ai margini della selezione. Se ci sono [annotazioni](annotations.md) aperte, la casella di controllo propone solo quelle il cui passaggio si sovrappone alla selezione. Se la parte è stata modificata dopo che hai selezionato il testo (in un'altra finestra), **Apply** rifiuta l'operazione e devi selezionarlo di nuovo. Mentre stai modificando la parte viene usata la selezione nell'editor, e la modifica viene prima salvata.


<a id="what-follows-a-generated-part"></a>

### Che cosa segue una parte generata

Quando una parte che hai generato (dalla pagina o dalla barra dei comandi) è completa, il libro può fare da sé altre operazioni su di essa, in quest'ordine:

1. **Annotate**: l'[annotazione automatica](annotations.md#annotating-every-new-part-automatically) esamina la parte.
2. **Mark phrases**: l'[elenco delle frasi da sorvegliare](annotations.md#watching-for-phrases) annota le frasi che trova (senza modello).
3. **Redraft**: la parte viene scritta di nuovo per tenere conto delle note.
4. **Translate**: i traduttori [Real language](../extensions/real-language-translator.md) e [Conlang](../extensions/conlang-translator.md) ne traducono i dialoghi.
5. **Knowledge**: il [Knowledge Tracker](../extensions/knowledge-tracker.md) la legge.
6. **Audio**: l'[Audiobook](../extensions/audiobook.md) la trasforma in audio.

Vengono eseguiti solo i passaggi che il libro ha attivati. Vengono eseguiti sul server, quindi puoi chiudere la pagina, e costituiscono un'unica voce nel [pannello delle attività](#the-panel-of-the-runs): *After part 14: Annotate ✓ · Redraft … · Translate*, con il testo del modello e un unico **Stop**. Ciò che modifica il testo viene per primo, così il tracker e l'audio ricevono il testo definitivo. Un passaggio che aspetta te (note o una riscrittura da scegliere) apre la sua finestra, e la voce ha **Review** per aprirla in un'altra pagina.

- **Stop**, la chiusura di una finestra che aspetta te o un passaggio che fallisce interrompono la sequenza in quel punto: ciò che è stato fatto resta, il resto non viene eseguito, e un messaggio indica che cosa manca, da fare a mano (ogni passaggio ha la propria azione sulla parte).
- Mentre è in corso la **riscrittura**, non si può generare la parte successiva (ti viene detto quale attività lo impedisce); mentre sono in corso gli altri passaggi, si può.
- La parte non può essere eliminata finché il suo testo non è definitivo; generarla di nuovo interrompe ciò che seguiva la versione precedente.
- Un [agente](../agents.md) esegue questi passaggi con i propri comandi: nulla segue una parte generata da un agente.
<a id="merging-a-part-into-the-previous-one"></a>

## Unire una parte alla precedente

A un modello che si è fermato a metà di una frase (per il limite di lunghezza della risposta o una connessione interrotta) non si può dire in modo affidabile di «continuare» lo stesso testo. Scrivi invece la parte successiva (*continua da dove si è fermata l'ultima parte*) e unisci le due con **Merge into previous part** nel menu della seconda. Si apre una revisione:

- **Join the texts with**: una riga vuota, un'interruzione di riga, uno spazio o niente. La scelta è preselezionata in base a come finisce il testo precedente: un nuovo paragrafo dopo un testo che chiudeva una frase, uno spazio dopo un testo troncato.
- L'**ambientazione della scena**, il **personaggio punto di vista**, i **personaggi presenti** e le **istruzioni** di entrambi i turni, combinati in campi che puoi modificare. Ciò che i due turni hanno in comune all'inizio viene tenuto una volta sola ("Write the duel. Keep it short" e "Write the duel. Add rain" danno la prima, e "Add rain" sulla riga successiva).
- **Data**: ciò che le due parti conservano, valore per valore (per esempio le [variabili](../templates/macros.md) della storia e i dati delle estensioni), con l'indicazione se il valore è uguale, diverso o presente solo in una delle parti. La parte unita conserva il valore della **parte successiva** (è il punto in cui la storia si trova ora), a meno che tu non scelga per esso il valore della parte precedente o non lo escluda. I valori uguali restano nascosti, a meno che tu non chieda di vederli.

![La revisione prima di unire una parte alla precedente](../../images/part-merge-dialog.png)

La parte precedente mantiene il suo posto, il suo riassunto e le informazioni su come è stata generata (prompt, modello, tempi); riceve il testo unito, il ragionamento e le immagini uniti, e le sue parole e i suoi token vengono ricontati. La parte che hai unito viene eliminata (si trova nel [Cestino](../trash.md)) e ciò che la seguiva continua dalla parte precedente. I riassunti che coprono le due parti diventano superati, come dopo una modifica. La [cronologia](version-history.md#backups-copies-and-the-trash) della parte unita viene rimossa, e la parte che resta ha il testo unito come versione **Merged**. La parte non può essere unita quando è la prima parte del libro, o quando la parte che la precede ha altre continuazioni (swipe della parte): prima eliminale o trasformale in un ramo.

<a id="images"></a>

## Immagini

Una parte può avere delle immagini: una mappa, il ritratto di un personaggio, un'illustrazione. Scegli **Images** nel menu della parte per aprire l'elenco delle immagini della parte.

![La finestra Images di una parte](../../images/images-dialog.png)

- **Add image** (oppure trascinaci sopra un file) carica un'immagine PNG, JPEG, GIF o WebP fino a 10 MB. Le immagini WebP vengono convertite in PNG al momento del caricamento, perché i file Word e PDF non possono contenere WebP.
- **Caption** è la didascalia mostrata sotto l'immagine. Può essere vuota.
- **Position in the part** è una griglia 3x3. La colonna indica il lato del testo (sinistra, centro, destra), la riga il punto al suo interno: in alto significa prima del testo, al centro significa a metà del testo, in basso significa dopo di esso. Fai clic su un riquadro per scegliere.
- **Text flows around the image** fa scorrere il testo intorno all'immagine anziché sopra e sotto. A sinistra o a destra, il testo scorre accanto all'immagine. Nella colonna centrale il testo sta su entrambi i lati: alcuni blocchi di testo (circa 400 caratteri, almeno due blocchi) in quella riga diventano due colonne, la prima porzione a sinistra dell'immagine e il resto a destra, così il testo si legge scendendo nella colonna di sinistra e prosegue in quella di destra. Due immagini nello stesso punto stanno una sopra l'altra tra le colonne. Quando il testo non ha spazio per due colonne (un solo paragrafo, oppure i blocchi sono già occupati dalla fascia soprastante), l'immagine è un blocco a sé, centrato.
- **Width** è la larghezza dell'immagine in percentuale rispetto alla larghezza del testo. **Automatic** mantiene le dimensioni dell'immagine (mai più larga del testo; un'immagine con il testo su entrambi i lati è al 30 %). Un'immagine accanto alla quale scorre il testo è al massimo al 60 %, e una con il testo su entrambi i lati al massimo al 40 %, in modo che al testo resti un po' di spazio. L'altezza segue le proporzioni dell'immagine.
- Il pulsante con il cestino rimuove l'immagine dalla parte.

![La posizione di un'immagine: al centro, con il testo che le scorre intorno](../../images/images-position.png)

**Preview as in the viewer** (un pulsante della finestra, e la stessa voce nel menu della parte quando la parte ha delle immagini) mostra la parte come la mostra il [visualizzatore](publishing.md), con lo stile del testo del libro: le immagini dove le hai messe, e un interruttore per scegliere tra uno schermo largo o stretto (telefono). Usa il testo che si trova ora nell'editor, salvato o no.

![L'anteprima: il testo su due colonne con l'immagine in mezzo](../../images/images-preview.png)

L'editor della storia in sé non usa la posizione: mostra le immagini sotto il testo della parte, come elenco. La posizione è usata dal visualizzatore e dalle [esportazioni](export.md#images).

Il punto del testo in cui va un'immagine non dipende da numeri salvati insieme a essa: il testo viene tagliato tra i suoi blocchi (paragrafi, elenchi, citazioni e blocchi di codice non vengono mai tagliati), quindi le immagini restano al loro posto quando modifichi il testo. Il centro è il punto tra due blocchi più vicino alla metà del testo; un'immagine in basso intorno alla quale scorre il testo viene messa prima dell'ultimo blocco, così che almeno quel blocco le scorra accanto. Le immagini nello stesso punto restano nell'ordine dell'elenco; quelle che si trovano una accanto all'altra nello stesso punto (e non lasciano scorrere il testo intorno a sé) stanno in fila quando ci stanno. PDF e Word lo fanno per le immagini che hanno una larghezza.

Le immagini **non fanno parte del testo**. Il modello non le vede mai, non sono nel prompt, non contano come token e non modificano i [riassunti](summaries.md). Non sono nemmeno Markdown: un collegamento `![](...)` scritto nel testo non è un'immagine della parte, usa invece **Images**.

Buono a sapersi:

- **Regenerate** conserva le immagini della parte, anche quando la generazione fallisce. **Swipe** scrive una nuova parte (una nuova versione accanto a quella vecchia), che parte senza immagini. **Branch Story** copia le immagini nella nuova parte.
- Le immagini appartengono al tuo account. Nel [visualizzatore](publishing.md) le vedono anche i lettori di un libro pubblicato, a meno che tu non tolga la spunta a **Show the images to readers** nella scheda *About* del libro.
- Un [backup](backups.md) ricorda quali immagini ha una parte, ma non i file delle immagini. Ripristinando un backup in un altro account o in un'altra installazione si ottengono parti senza le loro immagini.
- Rimuovere un'immagine da una parte la toglie soltanto dalla parte. Il file resta ed è ancora elencato in [Risorse](../resources.md), dove puoi scaricarlo, sostituirlo o eliminarlo. Eliminandolo lì viene rimosso da tutte le parti che lo usano. Il file in sé resta nella cartella dei dati.

<a id="summaries"></a>

## Riassunti

Il pulsante **Summaries** nella barra inferiore (a sinistra del menu delle impostazioni ⚙) apre la panoramica dei riassunti del ramo, dove si possono modificare, eliminare e unire in meta-riassunti. Il suggerimento del pulsante mostra quanti token occupano nel prompt i riassunti in uso. Vedi [Riassunti](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Quanto contesto occupa la storia

Il menu delle impostazioni (⚙) contiene **Branch Tokens**. Mostra, prima ancora di generare qualcosa, quanto la storia del ramo attivo occupa del prompt: una barra per la storia **senza riassunti** (tutte le parti) e **con i riassunti** (i riassunti e le parti successive al più recente), e una tabella con le parti, i token e la quota del **budget del prompt** (il contesto del modello del libro meno lo spazio per la risposta). Contano solo i riassunti che descrivono ancora la storia; quelli che non corrispondono più vengono indicati per nome, e vengono eliminati quando si genera una parte. Il lore, il template di sistema e le istruzioni del turno occupano spazio nello stesso budget. Senza un modello con una dimensione del contesto, la tabella non riporta le quote.

![Branch Tokens](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Quali voci del lorebook sono state usate

**Lore Usage** nel menu delle impostazioni (⚙, **Analysis**) indica quali voci del lorebook del libro sono state usate dalle generazioni e quali non lo sono mai state,
così si può sfoltire un lorebook in base a ciò che fa e non tirando a indovinare. Ogni generazione registra quali voci sono entrate nel suo prompt
(e i token di ciascuna); la finestra somma questi dati sulle parti:

- **Parts** sceglie che cosa viene contato: l'**Active branch** (il ramo attivo), oppure **All branches**, cioè ogni ramo e ogni swipe del libro.
- **From part** e **To part** limitano l'intervallo, con la numerazione della struttura (la prima parte di un ramo è la 1; con tutti i rami il numero indica quanto
  in profondità si trova la parte nell'albero); lasciali vuoti per andare dall'inizio alla fine.
- **Show** mantiene le voci che nelle parti contate sono state **Never used** (mai usate), **Sometimes used** (usate a volte) o **Always used** (usate sempre).

![La finestra Lore Usage](../../images/lore-usage.png)

La tabella ha una riga per ogni voce dei lorebook del libro, con le più usate in cima: il suo lorebook, se è stata usata mai, a volte o sempre,
in quante parti (tra quelle che hanno una registrazione, con la percentuale), i token che è costata in totale e per ogni utilizzo, e la prima e
l'ultima parte che l'hanno usata. Fai clic su un'intestazione per ordinare. Una voce che è stata usata in passato ma ora non è nei lorebook del libro (eliminata, spostata, oppure
il suo lorebook è disattivato o non appartiene più al libro) resta nell'elenco con l'indicazione *not in the lorebook now*; una voce eliminata non ha nome.

Vengono contate solo le parti che hanno una registrazione: una parte digitata a mano, scritta prima che Marginalia tenesse questa registrazione, o scritta quando il libro non aveva
un lorebook, non ne ha, e la finestra dice quante sono. Le voci *Always used* potrebbero essere voci costanti, quelle *never used* sono candidate alla rimozione o
a un filtro migliore; [**Preview activation**](../lorebooks/entries.md#preview-activation) nell'editor del lorebook mostra perché una voce non si attiva in questo momento.

<a id="text-styles"></a>

## Stili del testo

Il menu delle impostazioni (⚙) nella barra in basso ha **Appearance → Change Styles For Text**, un menu con una voce per ogni stile, in ordine di nome.
Per sapere come creare uno stile, vedi la [guida agli stili](styling-guide.md).
Uno stile decide l'aspetto del testo delle parti: carattere, dimensione, colori, allineamento, titoli... L'applicazione offre due
stili che non si possono modificare: **Normal** (l'aspetto dell'applicazione) e **Book** (uno stile di lettura simile a un libro, quello usato dal
[visualizzatore](publishing.md)), e puoi crearne di tuoi in [Settings → Styles](../account.md#styles).

- La prima voce, **Default (...)**, segue il tuo *stile predefinito* (quello contrassegnato in *Settings → Styles*, oppure Normal se non
  ne hai scelto nessuno). Un libro nuovo non ha uno stile proprio e mostra quello.
- Scegliendo un'altra voce, lo stile viene memorizzato **nel libro**, quindi sostituisce quello predefinito solo per quel libro; la voce spuntata è
  quella che il libro ha ora. **Default** annulla la scelta.
- Se elimini uno stile, i libri che lo usavano tornano al tuo stile predefinito.

![Appearance, Change Styles For Text: gli stili tra cui scegliere](../../images/story-style-menu.png)

Nello stile **Book** i paragrafi sono giustificati e le parole lunghe vengono sillabate automaticamente, usando il dizionario della
**Language** del libro (impostata nella [scheda About](managing-books.md#the-about-tab)). La sillabazione è eseguita dal browser;
per alcune lingue rare non ha un dizionario e il testo semplicemente non viene sillabato.

I libri che avevano attivo il vecchio interruttore *Change Styles For Text* continuano a mostrare lo stile Book finché non scegli un'altra voce.

<a id="highlighting-generated-text"></a>

## Evidenziare il testo generato

Il menu delle impostazioni (⚙) ha anche la voce spuntabile **Highlight Generated Text**. Finché è attiva, le parole scritte da un modello sono
evidenziate in ogni parte, così risalta ciò che hai aggiunto o riscritto tu. Marginalia segue il testo attraverso le
[versioni della parte](version-history.md): ogni versione viene sovrapposta a quella precedente, e le parole che hanno in comune mantengono
l'autore originario, perciò una frase che hai digitato in un testo generato resta tua per quante volte il modello riscriva il resto. Una parte
che non hai mai modificato è evidenziata per intero; in una parte che hai scritto tu non c'è nulla di evidenziato. Ciò che ha scritto un agente conta come
scritto dal modello. L'impostazione non viene salvata: quando la pagina viene riaperta è di nuovo disattivata.

Una parte la cui [cronologia è disattivata](version-history.md) non ha versioni da seguire: viene confrontata con il testo che il modello ha generato
per primo. L'evidenziazione funziona anche sul [telefono](../phone.md).

Lo stesso conteggio fornisce la proporzione: la scheda **Info** del libro ha **Authorship of the branch** con un pulsante **Calculate**, che indica
quale percentuale delle parole del ramo attivo hai scritto tu e quale ha generato un modello, e
[l'esportazione](export.md) può chiudere il file con una dichiarazione in proposito.

![Testo generato evidenziato e il menu delle impostazioni](../../images/highlight-generated.png)

<a id="commands"></a>

## Comandi

Accanto al menu sotto la storia c'è una **riga di comando**: digita `/` per vedere i comandi, scegline uno e premi **Enter**
(o il pulsante di riproduzione) per eseguirlo. Ciò che un comando restituisce viene mostrato in una piccola finestra sopra la riga. Vedi
[Commands](../commands/index.md) per sapere come scrivere gli argomenti, che cosa mostra la guida e come fermare un comando che impiega
molto tempo. Per ora la riga di comando si trova solo nella scheda della storia del layout desktop.
<a id="search-and-replace"></a>

## Cerca e sostituisci

Il menu delle impostazioni (⚙) contiene anche **Clear history of the book** ed **Empty trash of the history**, vedi [Cronologia delle versioni](version-history.md#deleting-versions).

Il menu delle impostazioni (⚙) contiene anche **Search and replace**, che cambia una parola, un nome o una frase in tutta la storia in una volta sola. La finestra ha un campo **Search for** e un campo **Replace with**, oltre a queste opzioni:

![Il menu delle impostazioni con Search and replace](../../images/story-settings-menu.png)

![La finestra Search and replace con una ricerca digitata](../../images/search-replace-dialog.png)

| Opzione | Predefinito | Significato |
|---|---|---|
| **Search by regex** | disattivata | Il testo cercato è un'[espressione regolare](../regular-expressions.md) e la sostituzione può usarne i gruppi (`$1`). Altrimenti il testo viene cercato così come è stato digitato. |
| **Case sensitive** | attivata | Un testo viene trovato solo con le maiuscole e minuscole che hai digitato (*John* non trova *john*). Disattivata: maiuscole e minuscole non contano. Bloccata mentre **Search by regex** è attiva. |
| **Search in summaries** | attivata | Anche i [riassunti](summaries.md) vengono esaminati e modificati. |
| **Search in all branches** | disattivata | Vengono esaminati tutti i [rami](branches-and-story-tree.md), altrimenti solo quello attivo. |
| **Revalidate all summaries** | attivata | Dopo la sostituzione ogni [riassunto](summaries.md) del libro è di nuovo valido, vedi sotto. |

Con un'espressione regolare le maiuscole e minuscole contano sempre come le hai digitate; falla iniziare con `(?i)` per ignorarle. Premi **Search** (il pulsante a destra dei campi; sul telefono sotto di essi). La barra di avanzamento mostra a che punto è la ricerca e **Stop**, accanto, la interrompe. Una ricerca non modifica nulla.

La tabella elenca ogni parte della storia e ogni riassunto che contiene una corrispondenza, con il tipo e l'id. Apri una riga per vedere le corrispondenze al suo interno: il testo intorno alla corrispondenza com'è e come sarà dopo la sostituzione. Una corrispondenza o una sostituzione troppo lunga da mostrare viene indicata come *[searched text]* o *[replace text]*.

![Le corrispondenze di una ricerca, con la prima parte aperta](../../images/search-replace-found.png)

Premere **Enter** nel campo **Search for** o **Replace with** equivale a premere **Search**.

Quando la ricerca è terminata, i campi e le opzioni sono bloccati e il pulsante **Replace** è abilitato. **Search again** dimentica ciò che è stato trovato e sblocca la finestra, così puoi cambiare la ricerca. **Replace** modifica la storia: la finestra resta completamente bloccata (nemmeno **Stop** funziona) finché l'operazione non è finita, e poi è di nuovo vuota. Le parti sostituite vengono contrassegnate come modificate, come se le avessi modificate tu.

Una sostituzione nel testo descritto da un [riassunto](summaries.md#when-summaries-become-outdated) renderebbe il riassunto non aggiornato. Con **Revalidate all summaries** attiva, Marginalia ricalcola il valore di controllo di ogni riassunto del libro (anche quelli di tutti i rami, quelli non toccati dalla sostituzione e quelli che prima non erano aggiornati), così che dopo siano tutti validi. In questo modo diventa valido anche un riassunto non aggiornato, senza che il suo testo venga esaminato: usa quindi l'opzione quando sai che i riassunti dicono ancora le cose giuste.

Con l'opzione disattivata vengono aggiornati solo i riassunti compresi nella ricerca. Quelli che non vi sono compresi (i riassunti dei rami non esaminati, che condividono le parti precedenti con il ramo attivo; oppure tutti, quando la ricerca non include i riassunti) diventano non aggiornati. Se ci sono riassunti di questo tipo, Marginalia ti dice quanti sono e chiede se continuare. Un riassunto che era già non aggiornato resta tale.

![L'avviso sui riassunti che diventerebbero non aggiornati](../../images/search-replace-warning.png)

Nella [disposizione per telefono](../phone.md) la stessa finestra ha i campi e i pulsanti uno sotto l'altro, e la tabella ha una sola colonna che mostra il tipo e l'id e, sotto di essi, la corrispondenza e la sostituzione.

La [Panoramica dei riassunti](summaries.md#search-and-replace-in-the-summaries) ha la stessa finestra solo per i riassunti.

La stessa operazione di ricerca e sostituzione può essere eseguita dalla [riga di comando](../commands/index.md#commands-that-come-with-marginalia) con `/search-replace-parts`; chiede conferma prima di sostituire.

<a id="importing-into-the-book"></a>

## Importare nel libro

Il menu delle impostazioni (⚙) contiene **Import** (sotto **Import & export**). È la finestra della scheda Books che crea un nuovo libro da un file (vedi [Gestire i libri](managing-books.md#creating-a-book)), ma per il libro in cui ti trovi: le parti vengono invece **aggiunte alla storia**. La **Source** è una tra: l'archivio zip di file `.md`, un documento (Word, LibreOffice, RTF, Markdown, testo semplice, EPUB), lo zip di un vault di Obsidian o lo zip di un progetto Scrivener; ognuna ha lo stesso testo e le stesse opzioni di quella finestra (le parole per parte e il livello di titolo dei capitoli), e una riga indica che cosa produrrà l'importazione. Le chat di SillyTavern e LM Studio non vengono proposte: sono un albero di rami, che non può trovare posto nel mezzo di una storia.

**Put the parts** indica dove vanno le parti:

- **At the end of the story**: dopo l'ultima parte del ramo attivo (la prima parte di un libro vuoto).
- **Before a part** o **After a part**: scegli la parte dall'elenco (i numeri sono le posizioni nel ramo attivo, con l'inizio del testo). Le parti vengono inserite tra due parti: tutto ciò che seguiva quel punto, con tutti i suoi rami, segue le nuove parti, e nessuna parte viene modificata o rifatta. La fine della storia resta dov'era (la storia è più lunga di altrettante parti). I riassunti che coprono quel punto non sono più aggiornati, perché descrivono la storia senza le nuove parti: la finestra dei [riassunti](summaries.md) li mostra e li rifà.

![La finestra di importazione di un libro](../images/book-import-into.png)

Le parti di un archivio sono i file nell'ordine dei loro nomi, con i numeri all'interno dei nomi confrontati come numeri (`2.md` prima di `10.md`), anche nelle cartelle dell'archivio. Le cartelle, i file nascosti (`.name`), la cartella `__MACOSX` e i file che non sono `.md` vengono saltati. Il file è il testo della parte così com'è: non viene inviato al modello e non viene modificato; tutte le parti contano come scritte da te.

L'importazione mostra una barra di avanzamento con il numero di parti completate. **Stop** la termina dopo la parte che si sta salvando: le parti già aggiunte restano nella storia (l'importazione non viene annullata), e un messaggio dice quante ne sono state importate.

<a id="after-an-import"></a>

### Dopo un'importazione

Quando le parti sono nel libro, una finestra **Import finished** propone le due cose che rendono più facile continuare a scrivere una storia lunga (un libro appena importato come nuovo viene prima aperto, e la finestra gli compare davanti). Entrambe si trovano anche nel menu delle impostazioni (⚙, **Analysis**), quindi si possono fare in seguito o ripetere:

- **Create summaries...** scrive i riassunti di ciò che è stato importato, vedi [Creare i riassunti](summaries.md#create-summaries). Fallo per primo: un agente blocca il libro mentre lavora.
- **Take lore notes with an agent...** avvia un [agente](../agents.md) che legge la storia e scrive i personaggi, i luoghi, le cose e i termini che trova come voci del lorebook del libro, vedi [Appunti sul mondo della storia](../agents.md#lore-notes-of-an-imported-book).

**Not now** chiude la finestra e non fa nessuna delle due cose.

![La finestra dopo un'importazione](../../images/import-finished.png)

La stessa importazione in un lorebook è descritta in [Importazione ed esportazione](../lorebooks/import-export.md#importing-an-archive-of-text-files).

<a id="exporting-the-story"></a>

## Esportare la storia

Il menu delle impostazioni (⚙) contiene anche **Export story**, che salva il ramo attivo come file di testo, Markdown, HTML, Word, PDF o EPUB. Vedi [Esportare un libro](export.md).

<a id="what-the-model-gets"></a>

## Che cosa riceve il modello

Per ogni nuova parte Marginalia invia:

1. Il **master template** come messaggio di sistema: ruolo, voci del [lorebook](../lorebooks/index.md), punto di vista, tempo verbale, stile e [riassunti](summaries.md). Il prompt di jailbreak del [fornitore di inferenza](../inference-providers.md#general-settings), se abilitato, viene per primo.
2. Le parti precedenti del ramo attivo come risposte già date dal modello stesso: tante quante ne entrano nel [limite di contesto](../protocols.md#limits), partendo dalle più recenti. Le parti più vecchie che non ci stanno vengono tralasciate (a meno che un [riassunto](summaries.md) non le copra).
3. Lo **user prompt** con le istruzioni per la nuova parte.

*Show Prompt* su una qualsiasi parte mostra esattamente che cosa è stato inviato. Per i template vedi [Prompt del libro](prompts.md).
