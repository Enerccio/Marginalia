---
label: Usare Marginalia su un telefono
order: 985
icon: device-mobile
---

# Usare Marginalia su un telefono

Marginalia ha un layout pensato per i telefoni. Dal browser del telefono puoi scrivere, modificare e rigenerare le parti, modificare i lorebook, gestire i tuoi modelli e
(come amministratore) l'installazione. Il layout per telefono **non è una copia di quello desktop**: le
stesse cose sono disposte su una sola colonna, alcune finestre sono più semplici e non tutte le estensioni funzionano. Questa pagina elenca
le differenze.

Per leggere un libro sul telefono c'è anche il [visualizzatore](books/publishing.md), pensato proprio per questo.

<a id="when-the-phone-layout-is-used"></a>

## Quando viene usato il layout per telefono

Marginalia controlla la larghezza della finestra del browser **quando la pagina viene caricata**. Se è inferiore a 768 pixel ottieni il layout per telefono, se è superiore ottieni lo [spazio di lavoro](index.md#the-workspace) normale.

- I tablet e i telefoni in orizzontale di solito sono più larghi di 768 pixel e ottengono il layout desktop.
- Il layout **non cambia mentre lavori**. Se giri il telefono o il tablet su un lato, o ridimensioni la finestra, il
  layout resta quello di prima finché non **ricarichi la pagina**. Quindi, per avere il layout desktop più ampio su un tablet o su un
  telefono girato, ruotalo e ricarica; per tornare al layout per telefono, rimettilo in verticale e ricarica di nuovo.
- Anche una finestra stretta del browser desktop ottiene il layout per telefono, cosa utile per provarlo.

Come la versione desktop, anche il layout per telefono può essere aggiunto alla schermata iniziale come un'app (*Install app* / *Add to Home Screen*
nel menu del browser).

<a id="the-workspace"></a>

## Lo spazio di lavoro

Le schede sulla sinistra sono sostituite da un **cassetto**. Tocca il pulsante del menu nella barra superiore per aprirlo, tocca una scheda per passare
a essa. La scheda in cui ti trovi occupa tutto lo schermo e il suo nome è mostrato nella barra superiore.

![Lo spazio di lavoro su telefono con il cassetto aperto](../images/phone-workspace-drawer.png)

Il cassetto ha le stesse schede della versione desktop - **Libri**, **Lorebook**, **Impostazioni**, **Protocolli**, **Provider di inferenza**,
**Agenti dei libri** e **Agenti dei lorebook** (solo per gli utenti autorizzati a usare gli [agenti](agents.md#on-a-phone)), **Risorse** e **Cestino** - e, per un amministratore,
**Amministratore** (il pulsante della versione desktop qui è una scheda). In basso ci sono il selettore **Lingua**, **Cambia password** ed **Esci**. Le estensioni possono aggiungere pulsanti, ma solo
nei punti che conoscono sul telefono, vedi [Estensioni](#extensions).

Finché la scheda *Impostazioni* ha modifiche non salvate, il cassetto è bloccato come sul desktop: prima salva o scarta.

<a id="books"></a>

### Libri

L'elenco dei libri è su una sola colonna. Sopra ci sono il filtro per nome, il filtro per tag e i pulsanti di ordinamento (*Ultima modifica*,
*Creato*, *Nome*; tocca di nuovo quello attivo per invertire l'ordine), poi **Aggiungi libro**, la lente (la [ricerca avanzata](books/managing-books.md#advanced-search): tag da includere ed escludere, date, numero di parti e testo) e l'aggiornamento. Ogni libro ha
dei pulsanti: la stella lo rende un preferito, **Sposta nella cartella** lo mette in una [cartella](books/folders.md), la matita lo apre e il cestino lo elimina (nel [Cestino](trash.md)).

![L'elenco dei libri su telefono](../images/phone-book-list.png)

L'elenco mostra una [cartella](books/folders.md) alla volta, come sul desktop: il percorso della cartella in cui ti trovi sotto forma di pulsanti per tornare indietro,
la casella **Includi le sottocartelle**, poi le cartelle sopra i libri (tocca una cartella per entrarci; mostra quanti libri contiene) e, al
livello principale, la cartella virtuale **Preferiti**. I filtri per nome e per tag cercano nella cartella corrente, oppure in tutto ciò che si trova al suo interno con *Includi le
sottocartelle*. **Aggiungi libro** e le importazioni mettono il nuovo libro nella cartella in cui ti trovi. La cartella in cui ti trovi viene ricordata.

![Le cartelle su telefono](../images/phone-folders.png)

![Il menu dell'elenco dei libri](../images/phone-books-menu.png)

Una cartella si crea con il pulsante **Nuova cartella** dell'intestazione e si rinomina, si configura (descrizione, tag, lingua, modello e protocollo
per i suoi libri) o si elimina dal pulsante **⋮** della sua riga. Il pulsante **⋮** nell'intestazione contiene le finestre che lavorano su molti libri:
**Organizza** (i due pannelli delle cartelle sono uno sopra l'altro su un telefono, non c'è il suggerimento per la tastiera), **Tagga i libri**, **Tagga le cartelle** e
le modifiche di massa delle [cartelle](books/folders.md) (modello e protocollo, lingua, rinomina). La
lingua di un libro può essere ereditata anche qui da una cartella, e la scheda *Prompt* mostra da dove proviene ciascun valore.

<a id="lorebooks"></a>

### Lorebook

Il telefono ha **l'intero editor dei lorebook** della versione desktop, disposto su una sola colonna. Il lorebook si sceglie in una casella; il pulsante **⋮**
accanto apre il menu del lorebook: **Aggiungi lorebook**, **Clone**, **Elimina**, **Importa** (un file di lorebook, un file
SillyTavern, un archivio zip di file Markdown, un lorebook condiviso da un altro utente), **Esporta** (il lorebook o il formato SillyTavern),
**Tagga i lorebook** e **Modifica la descrizione**. Sotto la casella *Attivata*, il conteggio dei token e i pulsanti per
**Cerca e sostituisci** e l'**anteprima di attivazione**, la sezione **Impostazioni** si apre sul nome, i sotto-lorebook, i tag, la profondità di
scansione e *Condividi con altri utenti* del lorebook. Vedi [Lorebook](lorebooks/index.md).

Più sotto ci sono **Aggiungi voce** (e il **⋮** con la modifica di massa e i tag di molte voci), la casella di ricerca e le voci. Una voce si apre
mostrando su una riga la sua casella di attivazione e il nome; aperta, ha un modulo: nome, ordine, tag, modalità di filtro e testo, modalità di inserimento, tag negativi,
il contesto di attivazione e il suo intervallo, *Cerca anche nei riassunti*, *Prevent recursion*, *Solo tramite altre voci*, il contenuto, la nota e
**Delete entry**. Tutto ciò che viene modificato è salvato subito, come sul desktop. Sotto la casella di ricerca ci sono le caselle dei tag e dello stato che
limitano l'elenco; **Seleziona le voci** nel menu **⋮** mette una casella davanti a ogni voce e mostra **Elimina i selezionati** per quelle
spuntate. Ciò che qui manca: la casella *Solo i lorebook radice*.

La scheda **Lorebook** del cassetto della storia mostra il lore del libro come la scheda del desktop: una casella di ricerca, le voci che si aprono sul loro
contenuto e la penna che modifica il testo di una voce.

Lo stesso editor è usato nella scheda *Lorebook* di un libro. Quando il lorebook del libro ha dei sotto-lorebook, la casella
**Lorebook mostrato** sotto di esso fa passare la scheda a uno qualsiasi di essi, e viceversa, senza cambiare il lorebook del libro. Mentre un
[agente](agents.md) lavora su un libro che usa il lorebook, il lorebook è mostrato come testo e nulla al suo interno può essere modificato.

![Un lorebook su telefono](../images/phone-lorebook.png)

![Il menu del lorebook](../images/phone-lorebook-menu.png)

![Le impostazioni del lorebook](../images/phone-lorebook-settings.png)

![Una voce aperta nel suo modulo, con le revisioni del Lorebook VCS sopra](../images/phone-lorebook-entry.png)

Il pulsante accanto alla casella *Attivata* apre **Cerca e sostituisci** per le voci del lorebook, vedi
[Voci](lorebooks/entries.md#search-and-replace).

![Cerca e sostituisci di un lorebook su telefono](../images/phone-lorebook-search-replace.png)

<a id="settings-protocols-providers-resources-trash"></a>

### Impostazioni, protocolli, provider, risorse, cestino

- **Impostazioni** sono le stesse della versione desktop, disposte in una colonna stretta; **Importa il backup come nuovo libro** è il pulsante sopra *Scarta le modifiche*.
- **Protocolli** e **Provider di inferenza** elencano ogni voce come testo con i pulsanti accanto (sotto, per i provider, che ne hanno di più). Le
  finestre di modifica sono quelle del desktop, quindi un protocollo può essere [condiviso](protocols.md#sharing-a-protocol) dal telefono, e il
  pulsante **Importa da un altro utente** sopra l'elenco importa un protocollo condiviso da un altro utente.
- **Risorse** raggruppa i file per oggetto che li usa (apri un gruppo con la sua freccia), ogni file è una scheda (un'immagine, il nome, il tipo, la dimensione, la data e i pulsanti per scaricare, sostituire ed eliminare), con
  una casella per *Elimina i selezionati*; spuntare un gruppo elimina tutti i suoi file.
- **Cestino** mostra ogni oggetto eliminato come una scheda (nome, tipo, quando è stato eliminato). La spiegazione del cestino si trova
  dietro il pulsante *i*; i pulsanti dei filtri vanno a capo su una seconda riga. Il ripristino funziona come descritto in [Cestino](trash.md).

![Le risorse su telefono](../images/phone-resources.png)

![I provider di inferenza su telefono, con il pulsante info di un provider condiviso](../images/phone-providers.png)

![Il cestino su telefono](../images/phone-trash.png)
<a id="the-book-window"></a>

## La finestra del libro

Aprendo un libro lo si vede a **schermo intero**. Il pulsante di chiusura è la **✕** nell'angolo in alto, e le schede - *Informazioni*, *Prompt*, *Lorebook*, *Storia*, *Vista dei rami*, *Backup* - formano un'unica riga che si scorre in orizzontale. Fanno le stesse cose che sul desktop (vedi [Libri](books/index.md)), con i loro campi in un'unica colonna.

<a id="the-story"></a>

### La storia

La scheda della storia è un'unica colonna di parti. Le differenze rispetto all'[editor della storia](books/story-editor.md):

![La storia di un libro su un telefono](../images/phone-book-story.png)

- Lo **schema** (e le schede che le estensioni aggiungono accanto, come la [Nota dell'autore](extensions/authors-note.md))
  si trova in un **cassetto**. Si apre con il pulsante in alto a sinistra.
- Il pulsante **Riassunti** e il menu delle impostazioni (⚙, con *Cambia gli stili del testo*, *Cerca e sostituisci*, *Importa*, *Eliminazione di massa* ed *Esporta la storia*) si trovano nella barra in alto, non
  in basso.
- Il pulsante **+** per una nuova parte è in basso.
- La finestra **Riassunti** ha la sua barra dei menu (*Cerca e sostituisci*, *Create summaries...*, *Rigenera tutti i riassunti*, *Esporta i riassunti*, *Importa i riassunti*) in una riga a parte;
  su uno schermo stretto le voci sono dietro il pulsante **⋯**. [Importare i riassunti](books/summaries.md#export-and-import-of-the-summaries)
  si fa nella stessa finestra del desktop, adattata alla larghezza dello schermo.

![Importa i riassunti su un telefono](../images/phone-summaries-import.png)
- [Annotazioni](books/annotations.md): la scheda **Annotazioni** si trova nel cassetto accanto allo schema; un tocco su un passaggio sottolineato
  ne apre la nota; **Annota la parte** e **Annota con l'IA** sono nel menu della parte, **Annota la selezione** nel menu che si apre con una pressione prolungata sul testo selezionato.
- **Cerca e sostituisci** apre la stessa finestra del desktop, con i campi e i pulsanti uno sotto l'altro:

  ![Cerca e sostituisci nella storia su un telefono](../images/phone-search-replace.png)

- Una parte è solo il suo testo sotto una piccola riga con due icone. La prima è il **menu** della parte (modifica, rigenera,
  swipe, ramo, cronologia, mostra il prompt, immagini, riassunto, elimina); la seconda apre un **popup** con ciò che il desktop mostra nella
  colonna a destra di una parte: gli id, il modello, il protocollo, i token, le parole e i dettagli del turno.
- **Cronologia** nel menu di una parte apre la [cronologia delle versioni](books/version-history.md) come pagina a schermo intero: le versioni sono
  schede sopra la versione selezionata, con le stesse azioni del desktop.

  ![La cronologia delle versioni di una parte su un telefono](../images/phone-history.png)

- **Statistiche** si trova nel menu delle impostazioni della storia (le statistiche del libro) e in un pulsante nell'intestazione dell'elenco dei libri
  (tutti i libri). La finestra è una pagina a schermo intero; il suo calendario mostra le ultime 16 settimane (un anno sul desktop), vedi
  [Statistiche di scrittura](books/statistics.md).

  ![Le statistiche di tutti i libri su un telefono](../images/phone-statistics.png)

- La panoramica dei [riassunti](books/summaries.md) mantiene una larghezza fissa e scorre in orizzontale.

<a id="administration"></a>

## Amministrazione

Un amministratore ha la scheda **Amministratore** nel cassetto, con le stesse schede della [pagina desktop](administration/index.md) in una riga che si scorre in orizzontale:
*Utenti*, *Backup del database*, *Pulizia*, *File di risorse*, *Assistente di aiuto*, *Agenti*, *Comandi degli agenti*, *Aggiorna* ed *Estensioni*. Gli elenchi (utenti, backup, estensioni) sono
schede con i pulsanti sotto il testo, e le barre degli strumenti vanno a capo su una seconda riga. L'installazione di un'estensione (*Load Extension*) e il caricamento di un backup del database aprono il selettore di file del telefono. Gli altri utenti non vedono la scheda.

![Gli utenti della scheda Amministratore su un telefono](../images/phone-admin-users.png)

![I backup del database su un telefono](../images/phone-admin-backups.png)

<a id="what-is-missing"></a>

## Cosa manca

Il telefono fa ciò che fa il desktop, con queste differenze:

| Manca o è diverso sul telefono | Dove farlo |
|---|---|
| La casella *Solo i lorebook radice* e la selezione di molte voci del lorebook da eliminare in una volta | Layout desktop. |
| La barra dei comandi, le scorciatoie da tastiera, la vista delle differenze di una parte rigenerata e le note a margine | Layout desktop: richiedono una tastiera o uno schermo largo. |
| Le finestre con molte colonne o due pannelli (la panoramica dei [riassunti](books/summaries.md), la conversazione dei Beta Readers, il Generatore di manga) sono piccole | Funzionano: in orizzontale è più comodo. |

Tutto ciò che non è in questo elenco funziona come sul desktop: generare, modificare, rigenerare, fare swipe e creare rami delle
parti, riassunti e meta-riassunti, prompt del libro, albero dei rami, backup del libro, esportazione, risorse, cestino, lorebook e amministrazione.

<a id="extensions"></a>

## Estensioni

Il layout per telefono ha le proprie classi, quindi un'estensione deve supportarlo esplicitamente. Le estensioni fornite con
Marginalia:

| Estensione | Sul telefono |
|---|---|
| [Arc Outline](extensions/arc-outline.md) | Funziona. La scheda Arcs si trova nel cassetto dello schema. |
| [Author's Note](extensions/authors-note.md) | Funziona. La nota si trova nel cassetto dello schema della storia. |
| [Beta Readers](extensions/beta-readers.md) | Funziona. La scheda Beta Readers si trova nel cassetto dello schema; lo spazio per la conversazione è poco, in orizzontale è più comodo. |
| [Book Description Generator](extensions/book-description-generator.md) | Funziona. Il pulsante si trova in fondo alla scheda Informazioni; la finestra mostra le opzioni sopra il risultato. |
| [Chapter Marker](extensions/chapter-marker.md) | Funziona. I titoli dei capitoli si trovano nel cassetto dello schema. |
| [Character Tracker](extensions/character-tracker.md) | Funziona. La scheda Characters si trova nel cassetto dello schema. |
| [Story Notes](extensions/story-notes.md) | Funziona. La scheda Notes si trova nel cassetto dello schema; la finestra della pagina si adatta allo schermo, per scrivere una pagina lunga è più comodo l'orientamento orizzontale. |
| [Conlang Translator](extensions/conlang-translator.md) | In parte. Il pannello in *Settings → Extension Settings*, l'editor, la revisione e la procedura guidata funzionano (la griglia del lessico scorre in orizzontale), come pure il tocco su un discorso tradotto nel visualizzatore; il lato della storia (**Translate dialogs**, **Traduci le parti (lingua inventata)**, il clic nella storia) non è stato provato su un telefono, vedi [Limiti](extensions/conlang-translator.md#limits). |
| [Converter](extensions/sillytavern-converter.md) | Funziona. La scheda Converter si trova nel cassetto dello schema; l'intervallo della chat si sceglie con due tocchi, vedi [Su un telefono](extensions/sillytavern-converter.md#on-a-phone). |
| [Instruction Exporter](extensions/instruction-exporter.md) | Funziona. **Esporta le istruzioni** si trova nel menu delle impostazioni della storia. |
| [Manga Generator](extensions/manga-generator.md) | Funziona. **Generatore di manga** si trova nel menu delle impostazioni della storia; la sua finestra è grande, quindi in orizzontale è più comodo. |
| [Storyboard](extensions/storyboard.md) | Pensata per uno schermo grande: la sua finestra ha più pannelli affiancati. Usa un computer. |
| [Reviewer](extensions/reviewer.md) | Funziona. Le sue voci si trovano nel menu di una parte, le sue impostazioni in *Settings → Extension Settings*. |
| [Side Query](extensions/side-query.md) | Funziona. La scheda Side Query si trova nel cassetto dello schema. |
| [Lore Generator](extensions/lore-generator.md) | Funziona. Il pulsante con la bacchetta si trova nella riga di ogni voce del lorebook; la sua finestra mostra il prompt sopra il risultato. |
| [Lorebook VCS](extensions/lorebook-vcs.md) | Funziona. Il pannello del lorebook si trova sotto la sua riga *Attivata*, le revisioni di una voce sono in cima al suo modulo. |
| [Image Generator](extensions/image-generator.md) | Funziona. **Genera immagine** si trova nel menu di una parte. |

Le estensioni di altra provenienza possono comportarsi in modo diverso o non aggiungere nulla sul telefono; compaiono dove
il loro autore le ha fatte funzionare. Se un'estensione sembra mancare, controllala nel layout desktop. Come un'estensione
supporta il telefono è descritto nel [manuale per sviluppatori](../developer/plugins/extendable.md#the-phone-twins).

<a id="tips"></a>

## Consigli

- Scrivere testi lunghi su un telefono è più comodo in orizzontale. Dopo la rotazione il layout resta quello per telefono, finché non
  ricarichi la pagina.
- Se ti serve qualcosa che sul telefono manca, ruota il telefono su un lato e ricarica, oppure apri Marginalia in una
  finestra più larga; i tuoi libri e le tue impostazioni sono gli stessi ovunque.
- Per raggiungere Marginalia da un telefono deve girare come [server](getting-started/docker-server.md): l'[app desktop](getting-started/desktop-app.md) è in ascolto solo sul tuo computer.
