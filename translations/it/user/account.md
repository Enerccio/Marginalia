---
label: Account e impostazioni
order: 920
icon: person
---

# Account e impostazioni

Tutto ciò che crei in Marginalia appartiene al tuo account: libri, lorebook, tag, provider di inferenza, protocolli
e impostazioni. Gli altri utenti non li vedono (tranne i libri che [pubblichi](books/publishing.md)), e tu non vedi i loro.

<a id="your-account"></a>

## Il tuo account

I pulsanti in fondo all'area di lavoro:

| Pulsante | |
|---|---|
| **Language** | La lingua dell'interfaccia, vedi [Lingua](#language). |
| pulsante sole / luna | Accanto alla lingua: passa dal tema scuro a quello chiaro e viceversa, vedi [Tema](#theme). |
| **Change Password** | Cambia la password, il nome utente e il nome completo, vedi sotto. |
| **Logout** | Ti disconnette su questo dispositivo. |
| **Admin** | Solo per gli amministratori, vedi [Amministrazione](administration/index.md). |

<a id="changing-the-password"></a>

### Cambiare la password

**Change Password** apre una finestra di dialogo con **Username**, **Full Name**, **Current Password**, **Password** e
**Repeat password**:

- inserisci la **password attuale** per qualsiasi modifica (lascia il campo vuoto se il tuo account non ha una password);
- per cambiare la password, inserisci quella nuova in entrambi i campi della password;
- lascia vuoti entrambi i campi della password per cambiare solo il nome e mantenere la password;
- spunta **Log out everywhere else (other browsers and all saved logins)** per disconnettere il tuo account da tutti gli altri dispositivi
  senza cambiare la password, vedi sotto;
- il nome utente non deve essere già usato da un altro account, nemmeno con maiuscole diverse, e non può contenere
  `/ \ : * ? " < > |`, iniziare o finire con un punto, o finire con `-deleted`. Se lo cambi, i tuoi file vengono spostati di conseguenza e il tuo
  account viene disconnesso dagli altri dispositivi.

Fai clic su **OK** per salvare. Se la password attuale è sbagliata, non viene salvato nulla.

Cambiando la password terminano tutti gli accessi salvati (*Save login*), su ogni dispositivo, compreso questo: bisogna accedere
di nuovo con la nuova password. Vengono chiuse anche le altre tue sessioni aperte in questo momento (per esempio un browser su un altro dispositivo
che mostra ancora l'area di lavoro); continua solo quella in cui stai lavorando. Se hai perso un dispositivo o la tua password è trapelata,
cambiando la password quel dispositivo viene disconnesso.

**Log out everywhere else** fa la stessa cosa senza una nuova password: tutti gli accessi salvati del tuo account vengono dimenticati e
tutte le altre sessioni aperte vengono chiuse. Usalo quando hai lasciato l'accesso attivo da qualche parte, per esempio su un computer che
non è tuo. Richiede la password attuale, come ogni altra modifica in questa finestra di dialogo. La sessione in cui ti trovi resta attiva, ma
anche il suo accesso salvato viene dimenticato, quindi la prossima volta pure questo browser chiederà la password.

Una generazione avviata da una sessione che viene chiusa (anche con il logout) si interrompe con essa; gli agenti continuano a lavorare e troverai
i loro risultati quando torni.

<a id="language"></a>

### Lingua

Il selettore **Language** sopra i pulsanti cambia la lingua dell'interfaccia. La scelta viene salvata nel
tuo account: la pagina si ricarica nella nuova lingua, così come ogni altra pagina che hai aperta (anche su un altro
dispositivo), e la lingua viene usata di nuovo al prossimo accesso. La schermata di accesso, invece, è sempre nella lingua predefinita.

L'elenco contiene solo le lingue installate. Inglese, giapponese, francese, spagnolo, tedesco, coreano e italiano sono inclusi in Marginalia; un amministratore
può aggiungerne altre caricando un'[estensione](extensions/index.md), per esempio la
[localizzazione cinese](extensions/chinese-localization.md). I testi che una lingua non traduce vengono mostrati in inglese. Le estensioni incluse hanno i propri testi in giapponese, cinese, francese, spagnolo, tedesco, coreano e italiano (quelli in cinese compaiono quando è caricata la localizzazione cinese).
Le date sono scritte secondo l'uso della lingua scelta. I tuoi libri e i loro testi non vengono tradotti, solo l'interfaccia.

![Il selettore Language](../images/language-selector.png)

![L'area di lavoro in giapponese](../images/ui-japanese.png)

<a id="theme"></a>

### Tema

Il pulsante accanto al selettore **Language** fa passare l'interfaccia dal tema scuro (quello predefinito) a quello
chiaro e viceversa. La scelta viene salvata nel tuo account e riutilizzata al prossimo accesso, su qualsiasi dispositivo; una pagina
già aperta in un'altra scheda cambia quando viene ricaricata. I grafici e la mappa delle relazioni prendono i colori del tema
nel momento in cui vengono aperti.

![L'area di lavoro con il tema chiaro](../images/theme-light.png)

<a id="logging-in"></a>

### Accedere

**Save login** nella schermata di accesso ti mantiene connesso su questo dispositivo per 30 giorni (su un server richiede HTTPS, vedi
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Logout** termina l'accesso.

Un account può avere la password vuota; in questo caso si accede solo con il nome utente. Se un amministratore ha cancellato la tua
password dimenticata, accedi in questo modo e imposta subito una nuova password con **Change Password**. La password vuota è comoda per l'app desktop sul
tuo computer, ma non usarla mai su un server raggiungibile da altri.

<a id="settings"></a>

## Impostazioni

La scheda **Settings** contiene le impostazioni predefinite per tutti i tuoi libri.

![La scheda Settings](../images/settings-defaults.png)

In alto ci sono tre pulsanti:

- **Import Backup as New Book** - crea un libro da un file di backup, vedi
  [Backup dei libri](books/backups.md#importing-a-backup-as-a-new-book);
- **Discard Changes** - annulla le modifiche non salvate e ricarica le impostazioni salvate;
- **Save** - salva le impostazioni.

!!!info Modifiche non salvate
Le impostazioni non vengono salvate automaticamente. Non appena modifichi un campo (comprese le impostazioni delle estensioni), in alto compare
*Unsaved changes* e le altre schede, **Admin** e **Logout** vengono bloccati. Fai clic su **Save** o su **Discard Changes** per
sbloccarli.
!!!

<a id="general-settings"></a>

### Impostazioni generali

| Campo | |
|---|---|
| **Default Model** | Il [provider di inferenza](inference-providers.md) con cui partono i nuovi libri. |
| **Default Protocol** | Il [protocollo](protocols.md) con cui partono i nuovi libri. |
| **Default model for annotating**, **Default protocol for annotating** | Il modello che [annota una parte](books/annotations.md#letting-a-model-annotate) quando non ne scegli un altro per quella esecuzione. Se vuoto, è il modello del libro. |
| **Backup Strategy** | I [backup automatici dei libri](books/backups.md#automatic-backups) per i libri senza una strategia propria: *No Backups*, *After N Messages* o *After N Minutes*, con il numero accanto. |
| **Versions kept per part** | Quante versioni precedenti del testo di una parte la [cronologia](books/version-history.md#how-many-versions-are-kept) conserva per tutti i tuoi libri, a meno che una cartella, un libro o l'amministratore non pongano un limite più stretto. Se vuoto, qui non c'è alcun limite; con **0** non viene conservata nessuna cronologia. |
| **Parts loaded at once in the story** | Quante parti di un libro la [storia](books/story-editor.md) e il [visualizzatore](books/publishing.md) tengono caricate. La storia parte dalle ultime parti, il visualizzatore dal punto in cui avevi smesso di leggere (o dalle prime parti); le parti precedenti e successive vengono caricate mentre scorri e quelle lontane da te vengono di nuovo scaricate. Se vuoto, vengono caricate tutte le parti insieme. |
| **Minutes a paused run waits** | Per quanto tempo un'esecuzione che hai messo in pausa nel [pannello delle esecuzioni](books/story-editor.md#the-panel-of-the-runs) ([ciò che segue una parte generata](books/story-editor.md#what-follows-a-generated-part), **Write automatically** del pianificatore) aspetta prima del passo successivo se non premi **Resume**. Il valore predefinito è 15; con **0** aspetta finché non la riprendi. |
| **Daily goal: words written**, **Daily goal: minutes of editing** | L'obiettivo giornaliero per il calendario delle [statistiche di scrittura](books/statistics.md#the-daily-goal): le parole che scrivi tu e i minuti che passi a modificare, su tutti i tuoi libri. Se vuoto, non c'è nessun obiettivo. |
| **Record writing statistics**, **Keep statistics for (months)** | Se le tue [statistiche di scrittura](books/statistics.md#privacy-clearing-not-recording-keeping-less) vengono conteggiate e per quanti mesi vengono conservate (vuoto o 0: tutte). Un amministratore può disattivare la registrazione per tutti e impostare un periodo più breve. |

*Default Model* e *Default Protocol* vengono usati solo alla creazione di un libro; cambiarli non modifica i libri
esistenti. L'estensione [Lore Generator](extensions/lore-generator.md) non ha un libro e genera usando questi valori. La strategia di backup si applica a tutti i libri senza un *Per manuscript override*, a partire dalla loro successiva parte generata.
<a id="templates"></a>

### Template

I valori predefiniti per i [prompt del libro](books/prompts.md):

| Campo | |
|---|---|
| **Prompt language** | La lingua dei prompt integrati: inglese (predefinito), giapponese, francese, spagnolo, tedesco, italiano, coreano o cinese quando è caricata la [localizzazione cinese](extensions/chinese-localization.md). Vedi [Lingua dei prompt](#prompt-language) più avanti. |
| **Master Template** | La cornice del prompt, vedi [Master template](books/prompts.md#master-template). |
| **Point of View (POV)**, **Tense** | La voce narrante e il tempo verbale. |
| **Style** | Le linee guida di stile e tono. |
| **Default User Prompt** | La richiesta per ogni parte, vedi [Prompt utente](books/prompts.md#user-prompt). |
| **Default Summary Prompt** | La richiesta di un [riassunto](books/summaries.md#the-summary-prompt). |
| **Default Meta Summary Prompt** | La richiesta di un [meta riassunto](books/summaries.md#the-meta-summary-prompt), che unisce più riassunti. |
| **Redraft System Prompt**, **Redraft Prompt** | Il messaggio di sistema e l'ultimo messaggio di una [riscrittura](books/story-editor.md#redrafting-a-part) di una parte, vedi [Prompt di riscrittura](books/prompts.md#redraft-prompt). |
| **Annotate System Prompt**, **Annotate Prompt** | Il messaggio di sistema e l'ultimo messaggio della richiesta con cui si chiede a un modello di [annotare](books/annotations.md#letting-a-model-annotate) una parte, vedi [Prompt di annotazione](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Che cosa cerca il modello quando annota, per i libri e le cartelle che non impostano nulla, vedi [Prompt di annotazione](books/prompts.md#annotate-prompt). |
| **Impersonate Prompt** | La richiesta con cui si chiede a un modello di [abbozzare le istruzioni](books/story-editor.md#drafting-the-instructions) del turno successivo al posto tuo, vedi [Prompt di impersonificazione](books/prompts.md#impersonate-prompt). |
| **Compaction prompt of agents** | Solo per gli utenti che possono usare gli [agenti](agents.md). Che cosa viene chiesto ai tuoi agenti quando li [`/compact`](agents.md#running-a-command-yourself), se il loro prompt di compattazione è vuoto; se è vuoto anche qui, vale quello impostato dal tuo amministratore, altrimenti quello integrato. |
| **Instructions of agents (agents.md)** | Solo per gli utenti che possono usare gli [agenti](agents.md). Le tue istruzioni per gli agenti che non ne hanno di proprie, aggiunte al loro prompt a ogni esecuzione. Se è vuoto, non ce ne sono. |
| **Message to a URL when an agent needs you**, **Format of the message**, **Also when the application is open**, **Send a test message** | Solo per gli utenti con il permesso [*Notifications*](administration/permissions.md) (e non solo per chi usa gli [agenti](agents.md)), nella scheda *General*, e solo se il tuo amministratore lo consente. Dove inviare un breve messaggio quando un agente chiede qualcosa, ti aspetta, termina o fallisce e tu hai l'applicazione chiusa: vedi [Quando non ci sei](agents.md#when-you-are-not-there). |
| **System prompt of agents** | Solo per gli utenti che possono usare gli [agenti](agents.md). Che cosa viene detto ai tuoi agenti di essere quando il loro prompt di sistema è vuoto; se è vuoto anche qui, vale quello impostato dal tuo amministratore, altrimenti quello integrato. Testo semplice, non un template. |

![La scheda Templates](../images/settings-templates.png)

Più in basso, per un utente che può usare gli agenti, si trovano i prompt degli agenti:

![I prompt degli agenti nella scheda Templates](../images/settings-templates-agents.png)

Ogni campo, finché è vuoto, mostra in grigio il valore predefinito integrato e ha il riquadro dei suggerimenti con
**Insert Default Template** e le [variabili e macro](templates/index.md) disponibili.

<a id="prompt-language"></a>

#### Lingua dei prompt

**Prompt language** sceglie la lingua dei prompt integrati: ciò che un campo vuoto rappresenta (il testo grigio cambia
non appena scegli un'altra lingua), e quindi ciò che viene inviato al modello per la generazione, i riassunti, la riscrittura, le annotazioni
e l'impersonificazione. La seguono anche i prompt dei plugin che ne hanno di propri (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) e quelli degli agenti.
È indipendente dalla lingua dell'interfaccia: puoi usare l'applicazione in inglese e inviare prompt in giapponese.
Un modello segue meglio le istruzioni nella lingua della storia, quindi scegli quella in cui sono scritti i tuoi libri. Cambiano solo i
prompt integrati: un prompt scritto da te, qui o in un libro o in una cartella, resta com'è. Un [agente](agents.md)
legge i suoi prompt e avvisi nella propria lingua (*Language* nelle impostazioni dell'agente), non in questa.

Questi valori predefiniti si applicano a **ogni libro il cui campo corrispondente è vuoto**, immediatamente, e non solo ai libri nuovi. Un libro che
imposta un proprio valore nella sua scheda *Prompts* lo mantiene. Quindi:

- imposta qui ciò che è comune a tutti i tuoi libri;
- imposta ciò che è specifico di un libro nella sua scheda *Prompts*;
- svuota il campo di un libro per riportarlo al valore predefinito di *Settings*.

<a id="styles"></a>

### Stili

Gli stili di testo dei tuoi libri: l'aspetto del testo delle parti nella storia e nel lettore. La scheda elenca gli stili **Normal**
e **Book**, forniti dall'applicazione e non modificabili (sono contrassegnati come *built in*), e i tuoi.
Seleziona uno stile per modificarlo a destra; i pulsanti sotto l'elenco sono:

- **Duplicate** - crea uno stile tuo a partire da quello selezionato (anche da uno integrato: è così che si comincia), chiamato
  *... (copy)*, che puoi poi rinominare e modificare;
- **Delete** - elimina uno stile tuo; uno stile integrato non può essere eliminato;
- **Set as default** - fa dello stile quello usato dai libri, a meno che non ne [scelgano un altro](books/story-editor.md#text-styles) nel
  menu delle impostazioni della storia. Lo stile predefinito è contrassegnato come *default* nell'elenco.
- **Export** e **Import** - salvano lo stile selezionato in un file `.style.json` e aggiungono ai tuoi gli stili di un file di questo tipo (non vengono memorizzati
  finché non salvi le impostazioni). Vedi [Condividere uno stile](books/styling-guide.md#share-a-style-export-and-import).

La [guida agli stili](books/styling-guide.md) passa in rassegna ogni opzione e contiene uno stile di esempio da scaricare.

![La scheda Styles, con selezionato lo stile horror della guida agli stili](../images/settings-styles.png)

Per uno stile tuo, il modulo a destra ha un campo **Name**, la casella **For exports (not offered for books)** e due schede. Uno stile è
destinato o ai libri o alle esportazioni: uno stile per le esportazioni viene proposto nella [finestra di esportazione](books/export.md#print-styles) (l'applicazione ne fornisce
quattro, ossia l'aspetto delle esportazioni HTML, EPUB, PDF e Word) e non può essere lo stile predefinito dei libri, mentre uno stile per i libri non viene proposto
nella finestra di esportazione. L'elenco contrassegna i primi con *(export)*.

- **Options** - suddivise in gruppi: *Text* (carattere, dimensione, interlinea, spaziatura tra lettere e tra parole, colore, allineamento, sillabazione, lo spazio
  tra i paragrafi, il **rientro della prima riga** dei paragrafi e un **capolettera** dopo i titoli), *Page* (la larghezza della colonna
  di testo, centrata, e il **colore di sfondo**, che riempie tutta l'area dietro il testo), *Emphasis, links and code* (i colori del corsivo, del grassetto e dei link, il
  carattere del codice), *Quotes*, *Headings* (carattere, dimensione del primo livello, colore, allineamento, maiuscoletto) e il simbolo e il
  colore di *Scene break* (`---`). In una casella si può scrivere qualsiasi valore CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); una casella vuota
  mantiene l'aspetto dell'applicazione. Le caselle dei caratteri propongono combinazioni di font comuni e accettano anche le tue.
- **Custom CSS** - CSS scritto da te, aggiunto dopo le opzioni e applicato all'interno dello stile, così che una regola che scrivi valga solo per il
  testo con questo stile: `.chat-message-markdown p { text-indent: 1.5em !important; }` fa rientrare i paragrafi, le dichiarazioni semplici
  (`font-size: 1.2rem;`) si applicano a tutto il testo. Più sotto, **Generated CSS** mostra il foglio di stile prodotto dalle opzioni (in sola lettura).
  Le parentesi graffe `{ }` devono corrispondersi, altrimenti lo stile non viene salvato.

![La scheda Custom CSS di uno stile](../images/settings-styles-css.png)

Sotto il modulo, **Preview** mostra un testo di esempio nello stile e segue ogni modifica mentre scrivi.

Come le altre schede, la scheda Styles viene salvata con il pulsante **Save** delle impostazioni, e **Discard Changes** annulla anche le sue
modifiche: duplicare, modificare, eliminare e impostare lo stile predefinito cambiano solo la copia di lavoro, e *Unsaved changes* (insieme
al lucchetto) compare non appena fai una qualsiasi di queste operazioni. Uno stile senza nome, o un CSS personalizzato le cui parentesi graffe non si corrispondono, viene
rifiutato al momento del salvataggio.
<a id="exports"></a>

### Esportazioni

Con che cosa viene esportato ciascun formato di file: la scheda ha una sezione per ogni formato che ha qualcosa da impostare (**Plain text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown with front matter**, **Obsidian vault**; fai clic sul nome per aprirla).

- **Print style** (HTML, Word, PDF ed EPUB, i formati con font e colori): lo stile che la [finestra di esportazione](books/export.md) preseleziona
  per il formato. All'inizio è l'aspetto che l'applicazione fornisce per quel formato (**HTML page**, **PDF book**...); l'elenco contiene gli
  [stili per le esportazioni](#styles), quelli integrati e i tuoi. Scegline un altro per esportare ogni volta quel formato con quello stile, finché non cambi la
  scelta nella finestra per una singola esportazione.
- **Front matter** (Markdown con front matter e vault di Obsidian): il blocco YAML con cui inizia il file, con `{{title}}`, `{{author}}`,
  `{{language}}` e `{{exportDate}}`. Se è vuoto, si usa il blocco predefinito.
- **Title page** (tutti i formati tranne quelli destinati ad altri strumenti; il vault di Obsidian la inserisce nella nota del libro): il modello del frontespizio, un modello Handlebars che scrive Markdown, con `{{title}}` e
  `{{author}}` (l'icona informativa nel campo li elenca). Se è vuoto, si usa quello predefinito: il titolo come intestazione e sotto l'autore in corsivo.
  **Fill default** nel riquadro informativo ti permette di partire da quello predefinito.
- **Authorship statement** (tutti i formati tranne la chat di SillyTavern): il testo che la casella di controllo *Include authorship statement* dell'esportazione
  aggiunge alla fine: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` e `{{models}}` (i modelli separati da virgole, vuoto quando non ce ne sono). Se è vuoto, si usa il testo predefinito.

Queste sono le tue versioni: un libro o una cartella possono avere le proprie, vedi [Modello del frontespizio](books/export.md#title-page-template). La scheda viene salvata con il pulsante **Save** delle impostazioni e **Discard Changes** ne annulla le modifiche, come per le altre. Un modello non valido
viene rifiutato al momento del salvataggio. Uno stile creato nella scheda Styles può essere scelto qui dopo il salvataggio.

![La scheda Exports, con la sezione HTML aperta](../images/settings-exports.png)

<a id="tags"></a>

### Tag

Una tabella di tutti i tuoi tag (quelli che assegni a libri, lorebook e voci dei lorebook) con il numero di oggetti a cui ciascun
tag è collegato. Fai clic sull'intestazione di una colonna per ordinare in base a essa. A differenza delle altre schede, agisce subito: non fa parte delle
modifiche non salvate e non c'è nulla da salvare.

![La scheda Tags](../images/settings-tags.png)

| Pulsante | |
|---|---|
| **Rename** (matita) | Chiede il nuovo nome del tag; ogni oggetto mantiene il tag con il nuovo nome. |
| **Delete** (cestino) | Chiede conferma, poi elimina il tag e lo rimuove da tutti gli oggetti che lo hanno. |

Se il nuovo nome è quello di un altro tag (i nomi vengono confrontati ignorando maiuscole e minuscole), rinominarlo renderebbe i due tag
identici, quindi ti viene chiesto se **unirli**. Con Merge tutto ciò che aveva il tag rinominato passa al tag
esistente e quello rinominato viene eliminato; un oggetto che li ha entrambi si ritrova con il tag esistente una sola volta. Con Cancel non cambia
nulla e il tag mantiene il vecchio nome.

![La richiesta di conferma per unire due tag](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Scorciatoie da tastiera

I tasti delle [scorciatoie dell'editor della storia](books/story-editor.md#keyboard-shortcuts) (funzionano nell'editor
della storia su computer; il [layout per telefono](phone.md) non ne ha).
La tabella elenca tutte le azioni, comprese quelle aggiunte dalle [estensioni](extensions/index.md), con il relativo tasto, e i tasti dei pulsanti della finestra [Organise](books/folders.md#organise) dell'elenco dei libri. Ogni voce del menu delle impostazioni della storia, del menu di una parte e del menu che si apre con il clic destro sul suo testo è un'azione di questa tabella (la maggior parte non ha un tasto finché non gliene assegni uno), e i menu mostrano il tasto accanto alla voce.

| Pulsante | |
|---|---|
| **Record** | Premi la nuova combinazione di tasti (prima i modificatori o tutti insieme, per esempio `Ctrl+Shift+K`); un clic in qualsiasi altro punto annulla. |
| **Reset to default** | Restituisce all'azione il suo tasto predefinito. |
| **Clear** | L'azione non ha alcun tasto. |

Una nota in rosso segnala un tasto condiviso da due azioni, un tasto che il browser riserva a sé (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` e simili,
la pagina non li riceve mai) e `Alt` con una lettera (su alcune tastiere, per esempio su macOS, digita un carattere). Un tasto senza
`Ctrl`, `Alt` o `Meta` funziona solo quando nessun campo di testo è attivo. I tasti vengono salvati con **Save** come le altre
impostazioni e si applicano subito nelle storie aperte.

![Impostazioni, scorciatoie da tastiera](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Notifiche

Una notifica desktop del browser quando un modello ha finito, così puoi lasciare la scheda mentre lavora. La scheda ha una casella di controllo
**Use desktop notifications**, i pulsanti descritti sotto e un elenco di ciò che invia notifiche:

- **Story generation**, **Annotate with AI**, **Annotate with AI (automatic)**, **Redraft**, **Redraft (automatic)**, **Draft Instructions**,
  **Summary**, **Resummarize all summaries** e **Help assistant**, più ciò che aggiungono le [estensioni](extensions/index.md), con il nome dell'estensione
  (*Reviewer: generate a review*, *Lore Generator: generate lore*, *Image Generator: generate the image*, *Arc Outline: generate chapters*...).
  Le voci di *Manga Generator* contrassegnate con *(automatic)* sono la sua modalità continua.
- Le voci contrassegnate con *(automatic)* sono le esecuzioni che il libro avvia da solo, l'[annotazione automatica](books/story-editor.md) dopo una generazione
  e la riscrittura che la segue. Si scelgono separatamente rispetto alla finestra che apri tu: con **Annotate with AI** selezionata e
  **Annotate with AI (automatic)** no, l'annotazione automatica è silenziosa; con la sola voce automatica selezionata, solo l'annotazione
  automatica invia notifiche.
- Anche un'esecuzione che termina con un errore invia una notifica (*… failed*), una che interrompi tu no.

La casella di controllo attiva le notifiche per il tuo account e abilita due pulsanti. **Register this browser** chiede al browser
l'autorizzazione (a partire da quel clic); la riga sotto i pulsanti riporta la risposta di questo browser: consentite, bloccate (consentile nelle impostazioni del sito
del browser) o non ancora richieste. L'autorizzazione appartiene al browser, non al tuo account: ogni browser o dispositivo su cui vuoi
le notifiche va registrato una volta, mentre la casella di controllo e l'elenco sono gli stessi ovunque. **Send a test notification** ne mostra una
subito, anche mentre la pagina è in primo piano.

Il campo **Filter** restringe l'elenco in base al nome; **Check shown** e **Uncheck shown** agiscono sulle voci mostrate e lasciano le altre
come sono. Una notifica viene mostrata solo mentre non stai guardando la pagina (sei in un'altra scheda, o la finestra non è in primo piano); facendo clic su di essa
si torna alla pagina.

Le notifiche richiedono un indirizzo `https://` oppure `localhost`: con un semplice indirizzo `http://` di un server nella tua rete il browser non
le offre, e la scheda lo segnala. Nemmeno una scheda che il browser ha messo in sospensione (di solito su un telefono) può mostrarle. La scheda viene salvata con il pulsante
**Save** delle impostazioni, come le altre.

<a id="phrase-watch-list"></a>

### Elenco delle frasi da controllare

Il tuo [elenco delle frasi da controllare](books/annotations.md#watching-for-phrases), usato da tutti i libri (cartelle e libri vi aggiungono le proprie), e i
**modelli di annotazione** tra cui scelgono le sue voci e le voci di cartelle e libri: che cosa dice la nota di una frase trovata,
il suo tipo e se viene data al modello. Si salva con il pulsante **Save** delle impostazioni, come le altre schede.

![L'elenco delle frasi da controllare nelle impostazioni](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Chiavi API

Chiavi per i programmi e gli script che usano Marginalia tramite la sua API HTTP (`/api/v1`): un programma invia la chiave nell'intestazione
`Authorization: Bearer <key>` e può fare ciò che potresti fare tu, nei tuoi libri. Sono riservate agli amministratori e agli utenti con il permesso
[*API access*](administration/permissions.md), oppure a tutti quando l'amministratore ha aperto l'API a ogni utente; in mancanza del permesso, la scheda
lo segnala. L'amministratore può anche disattivare le chiavi API (**Admin → API access**); in tal caso la scheda lo segnala.

![La scheda delle chiavi API](../images/settings-api-keys.png)

![Una nuova chiave, mostrata una sola volta](../images/api-key-created.png)

**New API key** chiede un **Name** (che cosa usa la chiave, così sai quale revocare), l'**Access** e la scadenza,
**Expires** (dopo un certo numero di giorni, oppure mai se il campo è vuoto). L'accesso è una combinazione qualsiasi di:

| Accesso | |
|---|---|
| **Read** | I tuoi libri e le tue cartelle, e i comandi che si limitano a leggere. |
| **Write** | Tutti i comandi, compresi quelli che modificano o eliminano; include *Read*. |
| **Update the installation** | Solo per gli amministratori: l'[aggiornamento](administration/updates.md) dell'installazione (il suo stato, il suo log, il suo avvio). |
| **Manage the extensions** | Solo per gli amministratori: installare, aggiornare, arrestare e rimuovere le [estensioni](administration/extensions.md). |

Ogni chiave può leggere la versione di Marginalia. Dai a una chiave solo ciò che serve al suo programma: uno script che installa plugin ha bisogno soltanto di
*Manage the extensions*, e una chiave di questo tipo non può toccare i tuoi libri. L'aggiornamento e le estensioni smettono di funzionare per una chiave quando il suo proprietario non è più amministratore; gli altri
accessi restano.

La chiave viene mostrata una sola volta, subito dopo la creazione: copiala in quel momento, perché Marginalia ne conserva solo un'impronta e non può mostrarla di nuovo. L'elenco
mostra le tue chiavi con l'inizio di ciascuna, quando è stata creata, quando scade e quando è stata usata l'ultima volta; il pulsante del cestino
**revoca** una chiave, e i programmi che la usano perdono subito l'accesso. Il pulsante della penna **modifica** una chiave: il nome, l'accesso e
i giorni che mancano alla scadenza (vuoto: mai; il campo è già compilato con i giorni rimanenti, e una chiave scaduta mantiene la sua scadenza a meno che tu non inserisca
un nuovo numero di giorni). La chiave in sé resta la stessa, quindi i programmi che la usano continuano con il nuovo accesso. Una chiave smette di funzionare anche quando
scade e quando un amministratore toglie il permesso. Le chiavi vengono salvate quando le crei, le modifichi o le revochi, non con il
pulsante **Save** delle impostazioni.

<a id="devices"></a>

#### Dispositivi

Quando l'amministratore mette a disposizione il **device login** (**Admin → API access**), un programma o un dispositivo può accedere senza una chiave:

1. Mostra un codice come `WDJB-MJHT` e un link a questo Marginalia.
2. Apri il link (accedi prima, se richiesto), oppure premi **Connect a device** in questa scheda e digita il codice.
3. Controlla il nome del dispositivo, poi premi **Approve** (oppure **Deny**).

**Pair a device** mostra invece un codice QR: un dispositivo con fotocamera lo scansiona e viene approvato automaticamente, senza codici da digitare. Tieni
aperta la finestra finché non indica che il dispositivo è connesso. Se l'indirizzo che contiene è `localhost`, cambialo con quello che il dispositivo può raggiungere
(l'indirizzo di questo computer nella tua rete, oppure quello pubblico del server). Il codice funziona una sola volta, e solo finché la finestra è aperta.

![Pair a device: l'indirizzo che il dispositivo raggiunge e il codice QR da scansionare](../images/api-pair-device.png)

Un dispositivo legge e scrive, ma non può mai aggiornare l'installazione né gestire le estensioni. È elencato insieme alle tue chiavi e si revoca allo
stesso modo; resta connesso (rinnova da sé i propri token) finché non lo revochi, l'amministratore non disattiva il device login oppure non
rimane inutilizzato per il tempo stabilito dall'amministratore.

**La pagina dell'API**: apri `/api/v1/` del tuo Marginalia in un browser (per esempio `https://marginalia.example.org/api/v1/`) per vedere tutte le
chiamate, i loro argomenti e le loro risposte. Incolla una chiave in **API key** in alto: la pagina elenca allora anche tutti i comandi che quella chiave può
eseguire, ciascuno con i suoi argomenti, e **Try it out** → **Execute** invia la chiamata con quella chiave e mostra la risposta. Le chiamate sono
reali: un comando modifica il tuo libro, un aggiornamento riavvia il server. La pagina conserva la chiave solo finché la scheda è aperta, mai su disco.

L'elenco dei tuoi libri indica la [cartella](books/folders.md) in cui si trova ciascun libro (il nome e il percorso), e l'elenco delle tue cartelle
mostra come sono annidate e quali libri contiene ciascuna. Un libro con **Only in the extended API** selezionato nella sua
[scheda About](books/managing-books.md#the-about-tab) viene escluso da entrambi gli elenchi, a meno che il programma non richieda tutti i libri (`?all`); un
programma può comunque lavorarci usando il suo uuid.

Per gli sviluppatori, le chiamate sono descritte nel [manuale per sviluppatori](../developer/api.md).

<a id="extension-settings"></a>

### Impostazioni delle estensioni

Le impostazioni delle [estensioni](extensions/index.md) installate, con una sezione per ogni estensione (per esempio *Reviewer Settings*
e *SideQuery Settings*). Si salvano con lo stesso pulsante **Save**. La scheda è vuota quando non è installata nessuna estensione con
impostazioni.

![La scheda Extension Settings con le impostazioni di Lore Generator](../images/settings-extensions.png)
