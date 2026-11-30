---
label: Gestire i libri
order: 100
---

# Gestire i libri
<a id="the-book-list"></a>

## L'elenco dei libri

La scheda **Books** elenca i tuoi libri. I libri degli altri utenti non vengono mostrati. L'elenco mostra una [cartella](folders.md) alla volta, con le
cartelle di quella corrente sopra i suoi libri; al livello principale, se non hai creato cartelle, è semplicemente l'elenco di tutti i tuoi libri.

![La scheda Books](../../images/books.png)

| Colonna | |
|---|---|
| **Name** | Il nome del libro. |
| **Tags** | I tag del libro. |
| **Created** | Quando è stato creato il libro. |
| **Last Modified** | Quando il libro è stato modificato l'ultima volta. |

L'elenco è ordinato per *Last Modified*, dal più recente. Fai clic sull'intestazione di una colonna per ordinare in base a quella; se le colonne di ordinamento
sono più di una, l'elenco viene ordinato in base a tutte, nell'ordine.

La riga sotto le intestazioni filtra l'elenco:

- **Name** - i libri il cui nome *inizia* con il testo. Usa `*` come carattere jolly: `*dragon` trova tutti i libri che hanno
  "dragon" in un punto qualsiasi del nome.
- **Tags** - i libri che hanno *tutti* i tag selezionati.

Il pulsante di aggiornamento alla fine della riga dei filtri ricarica l'elenco.

Ogni riga ha dei pulsanti: la stella rende il libro un [preferito](folders.md#favorites), la penna lo apre, **Move to folder** lo mette
in una [cartella](folders.md), il pulsante di clonazione ne fa una copia e il pulsante del cestino lo elimina. L'intestazione ha **New folder**,
il menu **Manage** (**Organise**, la finestra per [spostare e copiare](folders.md#organise) libri e cartelle, **Tag books**,
**Statistics** e il sottomenu **Mass changes**) e **Import**, che crea un nuovo libro da file che hai già (vedi [Importare un libro](#importing-a-book)).

<a id="a-book-is-open-in-one-window"></a>

### Un libro è aperto in una sola finestra

Un libro può essere aperto in una sola finestra alla volta, anche considerando le schede del browser, altri browser e il telefono. Quando apri un libro che è
aperto altrove, Marginalia indica da quando e propone **Open here**: il libro si apre allora qui e la sua finestra nell'altro posto
si chiude, spiegando il motivo (se lì è in corso la generazione di una parte, la domanda lo segnala e **Open here** interrompe la generazione; quanto
scritto fino a quel momento resta). **Cancel** lo lascia dov'è. Quando accedi e Marginalia apre il libro che avevi aperto per ultimo, non lo
sottrae a un'altra finestra: lo lascia chiuso e ti dice dove si trova. Una finestra in una scheda che è stata chiusa o su un dispositivo che si è spento
non trattiene il libro: **Open here** lo prende subito.

<a id="advanced-search"></a>

### Ricerca avanzata

**Search** (nell'intestazione, accanto a **Manage**; sul telefono, la lente d'ingrandimento nell'intestazione) apre una finestra che trova i libri in base a più criteri
di quanti ne consenta la riga dei filtri. Compila ciò che vuoi controllare, lascia vuoto il resto e premi **Search** (oppure Enter in un campo di testo):

| Campo | Trova i libri... |
| ----- | -------------- |
| **Name** | il cui nome contiene il testo (`*` è un carattere jolly). |
| **Tags to include** | che hanno i tag: *All of the tags* o *Any of the tags*, secondo quanto scegli accanto al campo. |
| **Tags to exclude** | che non hanno i tag: con *Any of the tags* viene escluso un libro che ne ha almeno uno, con *All of the tags* solo un libro che li ha tutti. |
| **Created from / to**, **Modified from / to** | creati o modificati l'ultima volta nell'intervallo; il giorno di una data *to* è compreso. |
| **Number of parts from / to** | con quel numero di parti in tutti i loro rami (le parti nel cestino non vengono contate). |
| **Text** | con una parte che contiene tutte le parole del testo. Le parole, `"phrases"` e `*` funzionano come nella [ricerca nella storia](story-editor.md#searching-the-story). |
| **Include versions** | disattivata (impostazione predefinita): si cerca solo nel testo attuale delle parti; attivata: un libro viene trovato anche quando le parole sono in una versione precedente di una sua parte, vedi [Cronologia delle versioni](version-history.md#searching-the-old-text). |
| **Search in all branches** | disattivata (impostazione predefinita): il testo viene cercato solo nel ramo in cui si trova il libro (la storia come la vedi quando apri il libro); attivata: nelle parti di tutti i rami. |

Un libro deve superare tutti i controlli che hai compilato. I libri trovati sono elencati sotto con i loro tag, a partire dall'ultimo modificato;
un clic sull'intestazione di una colonna li ordina. Il pulsante della cartella apre un libro (nella sua finestra sopra la ricerca, così chiudendo il
libro torni ai risultati). **Clear** svuota i campi.

![La ricerca avanzata dei libri](../../images/book-search-advanced.png)

<a id="cloning-a-book"></a>

### Clonare un libro

Il pulsante di clonazione chiede il **Name** del nuovo libro (per impostazione predefinita il nome dell'originale con *(Copy)*) e ha la
casella di controllo **Only current branch**, selezionata per impostazione predefinita. Il nuovo libro è un libro separato che riceve:

![Clonare un libro](../../images/book-clone.png)

- le impostazioni del libro (descrizione, lingua, prompt, punto di vista, tempo verbale, stile, impostazioni di backup), i dati
  che le estensioni conservano nel libro e i tag;
- lo stesso **Model**, **Protocol** e **lorebook**. Il lorebook è *collegato*, non copiato: una sua modifica si vede in entrambi
  i libri;
- la storia con una propria copia delle parti, dei loro riassunti e delle immagini. Con **Only current branch** vengono copiate solo le parti
  dall'inizio alla fine del [ramo attivo](branches-and-story-tree.md); senza questa opzione, tutti i rami.

Il clone avvia una propria [cronologia delle versioni](version-history.md#backups-copies-and-the-trash) (una versione per parte); la cronologia dell'originale non viene copiata.

Il clone non è pubblicato, anche se l'originale lo è. L'originale non viene modificato. Il clone viene messo nella stessa
[cartella](folders.md) dell'originale.

<a id="tagging-many-books-at-once"></a>

### Assegnare tag a molti libri insieme

**Tag books** (nel menu **Manage** dell'intestazione) apre una finestra che assegna un tag a molti libri, o lo toglie, senza aprirli
uno per uno. Scegli il **Tag** (o digitane uno nuovo e premi Enter) e l'elenco mostra tutti i libri con i loro tag; i libri che hanno
il tag scelto vengono per primi e lo mostrano evidenziato. Ogni riga ha un pulsante **+** che applica il tag a quel libro e un
pulsante **-** che lo rimuove. Per fare lo stesso con diversi libri, spunta le loro caselle di controllo (la casella nell'intestazione le spunta tutte)
e usa **Apply the tag to the checked** o **Remove the tag from the checked** in basso. Un libro su cui sta lavorando un agente è
in grigio: è bloccato, quindi non può essere spuntato né modificato finché l'esecuzione non viene messa in pausa o fermata. La stessa finestra assegna i tag
ai [lorebook e alle loro voci](../lorebooks/lorebooks.md#tagging-many-at-once).

![Assegnare tag ai libri](../../images/multi-tag-books.png)

<a id="changing-the-model-and-protocol-of-many-books"></a>

### Cambiare modello e protocollo di molti libri

Il sottomenu **Mass changes** del menu **Manage** ha la voce **Mass Change Model/Protocol**. Apre una finestra che assegna un
**Model** e/o un **Protocol** a molti libri senza aprirli uno per uno. Lascia vuota una casella (mostra *Do not replace*) e quella
parte dei libri resta com'è: scegli solo un modello per cambiare i modelli e mantenere i protocolli. La tabella elenca per nome i libri
della [cartella](folders.md) corrente con il modello e il protocollo che hanno ora; **Include subfolders** aggiunge i libri
che si trovano nelle sottocartelle. Digita nel filtro sotto **Name** per restringere l'elenco, spunta i
libri da cambiare (la casella nell'intestazione spunta tutti i libri mostrati) e premi **Replace and exit**. I libri che il
filtro nasconde perdono la spunta, quindi viene cambiato solo ciò che vedi. Un libro su cui sta lavorando un agente è in grigio: è bloccato, quindi
non può essere spuntato né modificato finché l'esecuzione non viene messa in pausa o fermata.

![Cambiare modello e protocollo di molti libri](../../images/mass-change-model-protocol.png)

La voce **Mass Change Language** dello stesso menu funziona allo stesso modo per la **Language** dei libri: scegli la lingua,
filtra e spunta i libri, premi **Replace and exit**. La tabella mostra la lingua che ogni libro ha ora, compresa quella che eredita
dalle sue cartelle (vedi [Lingua](folders.md#language)).

![Cambiare la lingua di molti libri](../../images/mass-change-language.png)

La voce **Mass Change Only in the Extended API** imposta la casella [Only in the extended API](#the-about-tab) su molti libri: spuntala
per tenere i libri fuori dall'elenco dei libri dell'[API HTTP](../account.md#api-keys), togli la spunta per elencarli di nuovo, poi filtra e
spunta i libri e premi **Replace and exit**. La tabella mostra l'impostazione che ogni libro ha ora.

<a id="renaming-many-books"></a>

### Rinominare molti libri

La voce **Mass Rename** rinomina in una volta sola i libri spuntati. Scegli come:

| Modo | Cosa fa |
|---|---|
| **Add prefix** | Mette il **Text to add** prima del nome. |
| **Add postfix** | Mette il **Text to add** dopo il nome. |
| **Find and replace** | Sostituisce ogni occorrenza di **Find** nel nome con **Replace with** (se è vuoto, la rimuove). Il testo viene preso così com'è, non come un modello; **Case sensitive** è disattivata per impostazione predefinita. |
| **Number the books** | Assegna dei numeri ai libri: il **Name pattern** è il nuovo nome, con `{name}` per il nome attuale e `{n}` per il numero, per esempio `{name} {n}`, `{n}. {name}` o `Chapter {n}`. Il primo libro spuntato riceve **Start at**, ciascuno dei successivi **Step** in più, e **Digits** riempie il numero con degli zeri (`007`). |

![Numerare i libri di tutte le cartelle](../../images/mass-rename.png)

La colonna **New name** mostra mentre digiti che cosa riceverebbe ogni libro spuntato, quindi controllala prima di premere **Rename**. La
numerazione conta i libri spuntati nell'ordine dell'elenco (per nome). Gli spazi all'inizio e alla fine del nuovo nome vengono
rimossi. Non viene rinominato nulla, e la finestra resta aperta, quando manca un testo, quando il modello non contiene `{n}`, quando nessun nome
cambierebbe o quando un nome risulterebbe vuoto. Il filtro, **Include subfolders** e i libri bloccati funzionano come nelle altre modifiche
di massa.

**Tag books** e la voce **Tag folders** agiscono allo stesso modo sui libri, o sulle cartelle, della cartella corrente.
## Creating a book

1. Fai clic su **Add Book**.
2. Inserisci il nome e conferma.

Il nuovo libro viene messo nella [cartella](folders.md) mostrata dall'elenco, e lo stesso vale per i libri che importi. Si apre subito. Parte con il **Default Model** e il **Default Protocol** che hai scelto nella scheda *Settings*
(vedi [Account e impostazioni](../account.md)), se li hai impostati; altrimenti selezionali nella scheda *About* prima di
generare.

<a id="importing-a-book"></a>

### Importare un libro

**Import** nell'intestazione dell'elenco (il pulsante con il file sul telefono) apre un'unica finestra per tutto ciò da cui può nascere un nuovo libro.
Scegli la **Source**; il testo, i file accettati e le opzioni sotto il nome cambiano di conseguenza:

| Source | Cosa caricare | Opzioni |
|---|---|---|
| **Import from archive** | un `.zip` di file `.md`, una parte per ogni file, vedi [Importare nel libro](story-editor.md#importing-into-the-book) | nessuna |
| **Import from SillyTavern** | una o più chat `.jsonl`, vedi [sotto](#importing-from-sillytavern) | unire i messaggi dell'utente e dell'assistente |
| **Import from LM Studio** | una o più conversazioni, vedi [sotto](#importing-from-lm-studio) | unire i messaggi dell'utente e dell'assistente |
| **Import from a document** | un manoscritto in un solo file (Word, LibreOffice, RTF, Markdown, testo semplice, EPUB), vedi [sotto](#importing-a-finished-manuscript) | parole per parte, livello di titolo dei capitoli |
| **Import from an Obsidian vault** | lo `.zip` di un vault, vedi [sotto](#from-an-obsidian-vault-or-a-scrivener-project) | le stesse |
| **Import from a Scrivener project** | lo `.zip` di un progetto `.scriv`, vedi [sotto](#from-an-obsidian-vault-or-a-scrivener-project) | le stesse |

Carica il file, dai un nome al libro (viene compilato in base al file, al titolo di un documento o al personaggio di una chat; se lo lasci vuoto, il libro si chiama
*New book*) e fai clic su **Import**. Una finestra di avanzamento con **Stop** mostra le parti man mano che vengono salvate;
se interrompi, ciò che è già stato salvato rimane. Un file che la sorgente non riesce a leggere viene rifiutato con un avviso, mentre gli altri file caricati restano.

La stessa finestra, aperta dal menu delle impostazioni (⚙) di un libro, aggiunge le parti a quel libro nel punto che scegli, vedi
[Importare nel libro](story-editor.md#importing-into-the-book).

![Le sorgenti della finestra di importazione](../../images/import-source.png)

![Importazione di uno zip di file di testo come nuovo libro](../../images/archive-upload.png)

<a id="importing-a-finished-manuscript"></a>

### Importare un manoscritto finito

Per una bozza che esiste già, scegli **Import from a document** e carica il file: un `.docx` (Word), `.odt` (LibreOffice,
OpenOffice), `.rtf` (Rich Text, da WordPad, TextEdit e qualsiasi altro programma), `.md` (un file Markdown), `.txt` (testo semplice) o `.epub` (un e-book). Il testo diventa le parti di un nuovo libro, tutto contrassegnato come scritto da te (l'importazione non viene conteggiata come scrittura nelle
[statistiche](statistics.md) e la cronologia di una parte riporta *Import from a document*).

- **Capitoli.** Un paragrafo con uno stile *Heading* (un titolo `#` in un file Markdown) dà inizio a un capitolo, e ogni capitolo comincia con il suo titolo (il primo
  titolo di una parte è il titolo del capitolo, come nell'[esportazione](export.md)). **Chapters start at heading level** indica quali titoli
  sono questi: il livello che scegli e quelli superiori (all'inizio è selezionato il livello più alto presente nel documento); i titoli
  di livello inferiore restano nel testo come titoli più piccoli. Un documento senza titoli è un unico capitolo. Il *Title* del documento non viene
  importato come testo, ma dà il nome al libro (in un file Markdown lo fa il `title:` di un'intestazione in cima, oppure un unico titolo `#` posto prima
  di capitoli `##`). Un file di testo semplice non ha titoli, quindi è una riga a sé che dice `Chapter 12`, `Part IV: The Return`,
  `Book two` o `Prologue` (anche `Epilogue`, `Interlude`, `Preface`, `Foreword`, `Afterword`) a dare inizio a un capitolo; in questo caso la scelta del livello
  di titolo non serve.
- **Parole per parte.** Il testo viene tagliato tra un paragrafo e l'altro in parti di circa questo numero di parole (all'inizio 1000), al confine di paragrafo
  più vicino a quel numero. Una parte non contiene mai la fine di un capitolo e l'inizio del successivo, e un capitolo non viene tagliato
  inutilmente: ciò che avanzerebbe alla fine di un capitolo, quando è meno della metà del numero, resta con la parte precedente,
  quindi un capitolo lungo fino a una volta e mezzo il numero è un'unica parte. Un paragrafo più lungo del numero non viene tagliato.
- Una riga sotto il nome indica quanti capitoli, parole e parti produrrà l'importazione; cambia quando modifichi le opzioni.
- **Paragrafi di un file di testo.** Le righe vuote separano i paragrafi e le righe di uno stesso paragrafo vengono unite (un testo mandato a capo a una certa
  colonna diventa un solo paragrafo); in un file senza righe vuote ogni riga è un paragrafo. Un file Markdown viene mantenuto così com'è
  scritto, tagliato in corrispondenza di righe vuote, titoli e blocchi di codice; viene letto anche il testo in Windows-1252 anziché in UTF-8.
- **Formattazione.** Il corsivo e il grassetto vengono mantenuti (come `*italic*`, `**bold**` del Markdown); il resto della formattazione (font, dimensioni,
  allineamento), le immagini, le intestazioni e i piè di pagina, le note a piè di pagina, i commenti e il testo eliminato nelle revisioni non vengono importati. Le tabelle vengono
  lette cella per cella.

![Importazione di un documento Word, tagliato in parti di circa 500 parole](../../images/document-import.png)

Un vecchio file `.doc` deve prima essere salvato come `.docx`, `.odt` o `.rtf`.

**Un EPUB** viene letto pagina per pagina nel suo ordine di lettura. I titoli delle pagine (da `h1` a `h6`) sono i capitoli; una pagina senza
titolo che è nominata nell'indice dell'e-book riceve quel nome come titolo. La copertina, l'indice, le note a piè di pagina e
le letture del testo ruby vengono tralasciati, e il titolo dell'e-book dà il nome al libro. Un libro protetto da DRM non può essere letto.

<a id="from-an-obsidian-vault-or-a-scrivener-project"></a>

#### Da un vault di Obsidian o da un progetto di Scrivener

Sono entrambi cartelle, quindi per prima cosa comprimi la cartella in uno zip (su Mac con **Compress** nel Finder; anche il `.scriv` di Scrivener è una cartella) e carica lo `.zip`. Le opzioni sono le
stesse di un documento.

- **Vault di Obsidian.** Ogni nota (`.md`) è un capitolo che prende il nome della nota (o il `title:` della sua intestazione), nell'ordine dei percorsi, con i numeri
  considerati come numeri (`Chapter 2` prima di `Chapter 10`). Una cartella è una parte superiore rispetto alle sue note, e i titoli all'interno di una nota stanno sotto quello
  della nota stessa. I link `[[Note|text]]` diventano il loro testo; gli incorporamenti (`[[file]]` preceduto da un `!`), i commenti `%%...%%`, gli ID dei blocchi e l'indicatore di un callout vengono rimossi; un'evidenziazione
  `==text==` diventa testo semplice. Le cartelle nascoste (`.obsidian`, `.trash`), gli allegati e le note senza testo vengono saltati. Se il
  vault contiene note che non fanno parte della storia, eliminale prima di creare lo zip.
- **Progetto di Scrivener.** Viene importato il manoscritto (la cartella *Draft* del raccoglitore, Scrivener 2 e 3), non le ricerche, il cestino o i documenti
  che non sono *included in compile*. Una cartella, o un documento che ha altri documenti sotto di sé, è un titolo (la sua profondità nel raccoglitore è il suo
  livello, il suo nome è il testo); i documenti che costituiscono tutto il contenuto di una cartella sono le sue scene, una dopo l'altra, con un'interruzione di scena
  tra l'una e l'altra (i loro titoli non vengono usati). Un documento che si trova direttamente nel manoscritto o in una cartella di altre cartelle è un capitolo con il suo titolo. Il
  nome del progetto dà il nome al libro.

Qualunque sia la sorgente, al termine dell'importazione il nuovo libro viene aperto (anche se l'hai interrotta), e la finestra [**Import finished**](story-editor.md#after-an-import) propone di scrivere
i riassunti delle parti e di far prendere a un agente le note di lore.

### Importing from SillyTavern

Per continuare un gioco di ruolo o una storia che hai iniziato in [SillyTavern](https://github.com/SillyTavern/SillyTavern), usa
**Import → Import from SillyTavern**. In SillyTavern, esporta la chat
(*Manage chat files*, oppure prendi i file `.jsonl` da `data/<user>/chats/<character>/`), poi:

1. Carica **una o più** chat `.jsonl`. Un file che non è una chat di SillyTavern viene rifiutato, gli altri restano.
2. Dai un nome al libro (viene compilato in base al personaggio della prima chat).
3. Spunta **Merge user and assistant messages into one part** se vuoi una parte per ogni turno: il messaggio dell'utente
   (più messaggi di seguito vengono uniti con una riga vuota) diventa le *instructions* della parte e la risposta successiva
   il suo testo. Senza questa opzione ogni messaggio è una parte a sé, con il messaggio come testo della parte, così il libro si legge come
   si leggeva la chat.
4. Fai clic su **Import**. Una finestra di avanzamento con **Stop** mostra le parti man mano che vengono salvate; se interrompi, ciò che è già stato salvato rimane.

![Importazione di una chat di SillyTavern](../../images/sillytavern-import.png)

SillyTavern copia la chat quando crei un *branch* o un *checkpoint*, quindi le chat di una stessa storia hanno l'inizio
in comune. Caricale insieme: Marginalia trova i messaggi comuni e li salva una sola volta, e le chat diventano i
rami di un unico albero, che puoi percorrere nella [vista ad albero](story-editor.md). Gli *swipes* (risposte alternative) di un messaggio diventano parti sorelle, e il libro si apre alla fine della chat scritta per ultima (in base alla data del suo
ultimo messaggio). Le chat che non cominciano con lo stesso messaggio diventano prime parti separate. I messaggi nascosti (di sistema) vengono
saltati, così come gli swipe vuoti. Il ragionamento e il nome del modello di una risposta vengono conservati con la parte.

### Importing from LM Studio

Per continuare una conversazione che hai avuto in [LM Studio](https://lmstudio.ai), usa **Import → Import from LM Studio**.
LM Studio conserva ogni conversazione in un file `<number>.conversation.json` nella cartella `.lmstudio/conversations` della tua cartella home (su Windows
`%USERPROFILE%\.lmstudio\conversations`). Funziona come [l'importazione da SillyTavern](#importing-from-sillytavern):

1. Carica **una o più** conversazioni. Un file che non è una conversazione di LM Studio viene rifiutato, gli altri restano.
2. Dai un nome al libro (viene compilato con il nome della conversazione, o con il nome del file quando la conversazione non ne ha uno).
3. Spunta **Merge user and assistant messages into one part** per avere una parte per ogni turno (il tuo messaggio diventa le *instructions* della parte), oppure lascia
   l'opzione disattivata perché ogni messaggio sia una parte a sé.
4. Fai clic su **Import**.

![La finestra di importazione da LM Studio con una conversazione caricata](../../images/lmstudio-import.png)

Le versioni di un messaggio conservate da LM Studio (le risposte che hai rigenerato, il testo che hai modificato) diventano parti sorelle e il libro si apre sulla versione che era
visualizzata; le conversazioni che hanno l'inizio in comune vengono unite in un unico albero. Il pensiero di un modello di ragionamento viene conservato
come ragionamento della parte, insieme al nome del modello. Il prompt di sistema della conversazione, le chiamate agli strumenti e i file allegati non vengono
importati.

Per creare un libro a partire da un file di backup, usa **Import Backup as New Book** nella scheda *Settings*, vedi
[Backup dei libri](backups.md#importing-a-backup-as-a-new-book).
<a id="the-about-tab"></a>

## La scheda About

![La scheda About di un libro](../../images/book-about.png)

| Campo | |
|---|---|
| **Name** | Il nome del libro. |
| **Tags** | Etichette per ordinare i tuoi libri e per l'attivazione dei [lorebook](../lorebooks/entries.md). Digita per scegliere un'etichetta esistente o crearne una nuova. |
| **Description** | Di che cosa parla il libro. È disponibile ai modelli di prompt come descrizione del libro. |
| **Language** | La lingua in cui è scritto il libro. Serve per la sillabazione automatica del testo nello stile di lettura a libro e nel [visualizzatore](publishing.md); non cambia ciò che scrive il modello. Se è vuoto significa *eredita*: vale la lingua della [cartella](folders.md#language) più vicina sopra il libro che ne imposta una, altrimenti l'inglese; la casella mostra allora quale lingua è e da dove viene. |
| **Model** | Il [provider di inferenza](../inference-providers.md) che scrive questo libro. |
| **Protocols** | Il [protocollo](../protocols.md) con le impostazioni di generazione. |
| **Versions kept per part** | Quante versioni precedenti del testo di una parte conserva la [cronologia](version-history.md). Se è vuoto significa *eredita*: il numero in grigio nella casella è il limite in vigore e la riga sottostante indica quale cartella, le tue impostazioni o l'amministratore lo stabiliscono. **0** non conserva alcuna cronologia. |
| **Published** | Permette agli altri utenti di leggere il libro, vedi [Pubblicazione e visualizzatore](publishing.md). Una volta selezionata la casella, sotto di essa compare il link di lettura del libro (`<address of Marginalia>/view/<book ID>`); copialo e invialo ai lettori. |
| **Show the images to readers** | Selezionata per impostazione predefinita. I lettori di un libro pubblicato vedono le immagini delle sue parti; deselezionala per mostrare loro soltanto il testo. Tu vedi sempre le tue immagini. |
| **Only in the extended API** | Non selezionata per impostazione predefinita. I programmi che usano l'[API HTTP](../account.md#api-keys) vedono il libro nel loro elenco di libri solo quando chiedono tutti i libri; possono comunque lavorarci tramite il suo uuid. È pensata per i libri che uno script non dovrebbe prendere in considerazione di norma, come le bozze o i libri archiviati. |

Le modifiche vengono salvate mentre digiti.

Più sotto ci sono i conteggi, in sola lettura:

| | |
|---|---|
| **Total Word Count**, **Total Token Count** | Tutte le parti del libro, in tutti i rami. |
| **Active Branch Word Count**, **Active Branch Token Count** | Solo le parti del [ramo attivo](branches-and-story-tree.md). |
| **Authorship of the branch** | Premi **Calculate**: vedrai quale percentuale delle parole del ramo attivo hai scritto tu e quale ha generato un modello, oltre al numero di parole. Il calcolo si basa sulla [cronologia delle versioni](version-history.md) di ogni parte, quindi su un libro lungo richiede un po' di tempo, e una parte con la cronologia disattivata viene confrontata con il testo che il modello ha generato per primo. Vedi [Evidenziare il testo generato](story-editor.md#highlighting-generated-text). |

Per generare, un libro ha bisogno di un modello e di un protocollo. Senza di essi la generazione si interrompe con *Book is missing model.* o
*Book is missing protocol.*

<a id="deleting-a-book"></a>

## Eliminare un libro

Fai clic sul pulsante del cestino nell'elenco dei libri e conferma. Il libro scompare dal tuo elenco.

Un libro non viene eliminato finché qualcosa ci sta lavorando: una parte in fase di generazione, un gruppo di riassunti in elaborazione, una traduzione, una finestra di riscrittura o di annotazione,
oppure il libro aperto in un'altra finestra. Marginalia in questo caso dice che cosa lo impedisce (*This is in use: ...*); aspetta che finisca oppure
interrompilo, poi elimina di nuovo. Lo stesso vale per il ripristino di un [backup](backups.md) nel libro mentre un'altra finestra o un'esecuzione ci sta lavorando.

I libri eliminati non vengono rimossi subito dal database. Finché un amministratore non li rimuove, con tutte le loro parti,
usando [Cleanup](../administration/cleanup.md), puoi recuperare il libro dalla scheda [Trash](../trash.md). Fino a quel momento i dati sono ancora presenti nei
[backup del database](../administration/database-backups.md). I [backup](backups.md) del libro stesso sono file e restano
dove si trovano.
