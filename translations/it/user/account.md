---
label: Account e impostazioni
order: 920
icon: person
---

# Account e impostazioni

Tutto ciò che crei in Marginalia appartiene al tuo account: libri, lorebook, tag, provider di inferenza, protocolli
e impostazioni. Gli altri utenti non li vedono (a eccezione dei libri che [pubblichi](books/publishing.md)), e tu non vedi i loro.

<a id="your-account"></a>

## Il tuo account

I pulsanti in fondo all'area di lavoro:

| Pulsante | |
|---|---|
| **Language** | La lingua dell'interfaccia utente, vedi [Lingua](#language). |
| pulsante sole / luna | Accanto alla lingua: passa dal tema scuro a quello chiaro e viceversa, vedi [Tema](#theme). |
| **Change Password** | Cambia la password, il nome utente e il nome completo, vedi sotto. |
| **Logout** | Ti disconnette da questo dispositivo. |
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
- il nome utente non deve essere già usato da un altro account, nemmeno con maiuscole e minuscole diverse, e non può contenere
  `/ \ : * ? " < > |`, iniziare o finire con un punto, o terminare con `-deleted`. Cambiandolo, i tuoi file vengono spostati di conseguenza e
  il tuo account viene disconnesso dagli altri dispositivi.

Fai clic su **OK** per salvare. Se la password attuale è sbagliata, non viene salvato nulla.

Il cambio della password termina tutti gli accessi salvati (*Save login*), su ogni dispositivo compreso questo: sarà necessario accedere
di nuovo con la nuova password. Vengono terminate anche le altre sessioni aperte in quel momento (per esempio un browser su un altro dispositivo che mostra
ancora l'area di lavoro); prosegue solo quella in cui stai lavorando. Se hai perso un dispositivo o la tua password è trapelata,
cambiando la password quel dispositivo viene disconnesso.

**Log out everywhere else** fa la stessa cosa senza impostare una nuova password: tutti gli accessi salvati del tuo account vengono dimenticati e
tutte le altre sessioni aperte vengono terminate. Usalo se hai lasciato l'accesso attivo da qualche parte, per esempio su un computer
che non è tuo. Richiede la password attuale, come ogni altra modifica in questa finestra. La sessione in cui ti trovi rimane, ma
viene dimenticato anche il suo accesso salvato, quindi anche questo browser chiederà la password la volta successiva.

Una generazione avviata da una sessione che è stata terminata (anche con la disconnessione) si interrompe insieme a essa; gli agenti continuano a lavorare e troverai
i loro risultati quando torni.

<a id="language"></a>

### Lingua

Il selettore **Language** sopra i pulsanti cambia la lingua dell'interfaccia utente. La scelta viene salvata nel
tuo account: la pagina si ricarica nella nuova lingua, così come tutte le altre pagine che hai aperte (anche su un altro
dispositivo), e la lingua viene usata di nuovo al prossimo accesso. La schermata di accesso, invece, è sempre nella lingua predefinita.

L'elenco contiene solo le lingue installate. Inglese, giapponese, francese, spagnolo, tedesco, coreano e italiano sono inclusi in Marginalia; un amministratore
può aggiungerne altre caricando un'[estensione](extensions/index.md), per esempio la
[localizzazione cinese](extensions/chinese-localization.md). I testi che una lingua non traduce vengono mostrati in inglese. Le estensioni incluse hanno i propri testi in giapponese, cinese, francese, spagnolo, tedesco, coreano e italiano (quelli cinesi compaiono quando è caricata la localizzazione cinese).
Le date sono scritte secondo l'uso della lingua scelta. I tuoi libri e i loro testi non vengono tradotti, solo l'interfaccia.

![Il selettore Language](../images/language-selector.png)

![L'area di lavoro in giapponese](../images/ui-japanese.png)

<a id="theme"></a>

### Tema

Il pulsante accanto al selettore **Language** fa passare l'interfaccia utente dal tema scuro (quello predefinito) a quello
chiaro e viceversa. La scelta viene salvata nel tuo account e usata di nuovo al prossimo accesso, su qualsiasi dispositivo; una pagina
già aperta in un'altra scheda cambia quando viene ricaricata. I grafici e la mappa delle relazioni assumono i colori del tema
nel momento in cui vengono aperti.

![L'area di lavoro con il tema chiaro](../images/theme-light.png)

<a id="logging-in"></a>

### Accesso

**Save login** nella schermata di accesso ti mantiene connesso su questo dispositivo per 30 giorni (su un server richiede HTTPS, vedi
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Logout** pone fine all'accesso salvato.

Un account può avere una password vuota; in questo caso si accede con il solo nome utente. Se un amministratore ha cancellato la
password che avevi dimenticato, accedi in questo modo e imposta subito una nuova password con **Change Password**. È comodo per l'applicazione desktop sul
tuo computer, ma non farlo mai su un server raggiungibile da altri.

<a id="settings"></a>

## Impostazioni

La scheda **Settings** contiene le tue impostazioni predefinite per tutti i tuoi libri.

![La scheda Settings](../images/settings-defaults.png)

In alto ci sono tre pulsanti:

- **Import Backup as New Book** - crea un libro da un file di backup, vedi
  [Backup dei libri](books/backups.md#importing-a-backup-as-a-new-book);
- **Discard Changes** - annulla le modifiche non salvate e ricarica le impostazioni salvate;
- **Save** - salva le impostazioni.

!!!info Modifiche non salvate
Le impostazioni non vengono salvate automaticamente. Non appena modifichi un campo (comprese le impostazioni delle estensioni), in alto compare *Unsaved changes*
e le altre schede, **Admin** e **Logout** vengono bloccati. Fai clic su **Save** o **Discard Changes** per
sbloccarli.
!!!

<a id="general-settings"></a>

### Impostazioni generali

| Campo | |
|---|---|
| **Default Model** | Il [provider di inferenza](inference-providers.md) con cui iniziano i nuovi libri. |
| **Default Protocol** | Il [protocollo](protocols.md) con cui iniziano i nuovi libri. |
| **Default model for annotating**, **Default protocol for annotating** | Il modello che [annota una parte](books/annotations.md#letting-a-model-annotate) quando non ne scegli un altro per l'esecuzione. Se vuoto, è il modello del libro. |
| **Backup Strategy** | [Backup dei libri](books/backups.md#automatic-backups) automatici per i libri senza una strategia propria: *No Backups*, *After N Messages* o *After N Minutes*, con il numero accanto. |
| **Versions kept per part** | Quante versioni precedenti del testo di una parte vengono conservate nella [cronologia](books/version-history.md#how-many-versions-are-kept) per tutti i tuoi libri, a meno che una cartella, un libro o l'amministratore non pongano un limite più basso. Se vuoto, qui non c'è alcun limite; con **0** non viene conservata alcuna cronologia. |
| **Parts loaded at once in the story** | Quante parti di un libro restano caricate nella [storia](books/story-editor.md) e nel [visualizzatore](books/publishing.md). La storia parte dalle ultime parti, il visualizzatore dal punto in cui hai interrotto la lettura (o dalle prime parti); le parti precedenti e successive vengono caricate mentre scorri e quelle lontane da te vengono di nuovo scaricate. Se vuoto, tutte le parti vengono caricate insieme. |
| **Daily goal: words written**, **Daily goal: minutes of editing** | L'obiettivo giornaliero per il calendario delle [statistiche di scrittura](books/statistics.md#the-daily-goal): le parole che scrivi di tuo pugno e i minuti di revisione, su tutti i tuoi libri. Se vuoto, non c'è alcun obiettivo. |
| **Record writing statistics**, **Keep statistics for (months)** | Se le tue [statistiche di scrittura](books/statistics.md#privacy-clearing-not-recording-keeping-less) vengono conteggiate, e per quanti mesi vengono conservate (vuoto o 0: tutti). Un amministratore può disattivare la registrazione per tutti e impostare un periodo più breve. |

*Default Model* e *Default Protocol* vengono usati solo quando si crea un libro; modificarli non cambia i libri
esistenti. L'estensione [Lore Generator](extensions/lore-generator.md) non ha un libro e genera usando questi valori. La strategia di backup si applica a tutti i libri senza un *Per manuscript override*, a partire dalla loro successiva parte generata.
<a id="templates"></a>

### Template

I valori predefiniti per i [prompt del libro](books/prompts.md):

| Campo | |
|---|---|
| **Prompt language** | La lingua dei prompt integrati: inglese (predefinita), giapponese, francese, spagnolo, tedesco, italiano, coreano, oppure cinese quando è caricata la [localizzazione cinese](extensions/chinese-localization.md). Vedi [Lingua dei prompt](#prompt-language) più avanti. |
| **Master Template** | La cornice del prompt, vedi [Master template](books/prompts.md#master-template). |
| **Point of View (POV)**, **Tense** | La voce narrante e il tempo verbale. |
| **Style** | Le indicazioni di stile e tono. |
| **Default User Prompt** | La richiesta per ogni parte, vedi [User prompt](books/prompts.md#user-prompt). |
| **Default Summary Prompt** | La richiesta per un [riassunto](books/summaries.md#the-summary-prompt). |
| **Default Meta Summary Prompt** | La richiesta per un [meta riassunto](books/summaries.md#the-meta-summary-prompt), che unisce più riassunti. |
| **Redraft System Prompt**, **Redraft Prompt** | Il messaggio di sistema e l'ultimo messaggio di una [riscrittura](books/story-editor.md#redrafting-a-part) di una parte, vedi [Redraft prompt](books/prompts.md#redraft-prompt). |
| **Annotate System Prompt**, **Annotate Prompt** | Il messaggio di sistema e l'ultimo messaggio della richiesta a un modello di [annotare](books/annotations.md#letting-a-model-annotate) una parte, vedi [Annotate prompt](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Che cosa cerca il modello quando annota, per i libri e le cartelle che non impostano nulla, vedi [Annotate prompt](books/prompts.md#annotate-prompt). |
| **Impersonate Prompt** | La richiesta a un modello di [abbozzare le istruzioni](books/story-editor.md#drafting-the-instructions) del turno successivo al posto tuo, vedi [Impersonate prompt](books/prompts.md#impersonate-prompt). |
| **Compaction prompt of agents** | Solo per gli utenti che possono usare gli [agenti](agents.md). Che cosa viene chiesto ai tuoi agenti quando li [`/compact`](agents.md#running-a-command-yourself), se il loro prompt di compattazione è vuoto; se qui è vuoto, vale quello impostato dal tuo amministratore, altrimenti quello integrato. |
| **Instructions of agents (agents.md)** | Solo per gli utenti che possono usare gli [agenti](agents.md). Le tue istruzioni per gli agenti che non ne hanno di proprie, aggiunte al loro prompt a ogni esecuzione. Se è vuoto, non ce ne sono. |
| **Message to a URL when an agent needs you**, **Format of the message**, **Also when the application is open**, **Send a test message** | Solo per gli utenti con il permesso [*Notifications*](administration/permissions.md) (e non solo per chi usa gli [agenti](agents.md)), nella scheda *General*, e solo se il tuo amministratore lo consente. Dove inviare un breve messaggio quando un agente chiede qualcosa, ti aspetta, finisce o fallisce e tu hai l'applicazione chiusa: vedi [Quando non ci sei](agents.md#when-you-are-not-there). |
| **System prompt of agents** | Solo per gli utenti che possono usare gli [agenti](agents.md). Che cosa viene detto ai tuoi agenti di essere quando il loro prompt di sistema è vuoto; se qui è vuoto, vale quello impostato dal tuo amministratore, altrimenti quello integrato. È testo semplice, non un template. |

![La scheda Templates](../images/settings-templates.png)

Più in basso, per un utente che può usare gli agenti, ci sono i prompt degli agenti:

![I prompt degli agenti nella scheda Templates](../images/settings-templates-agents.png)

Ogni campo, finché è vuoto, mostra in grigio il valore predefinito integrato, e ha il riquadro dei suggerimenti con
**Insert Default Template** e le [variabili e macro](templates/index.md) disponibili.

<a id="prompt-language"></a>

#### Lingua dei prompt

**Prompt language** sceglie la lingua dei prompt integrati: ciò che un campo vuoto sottintende (il testo grigio cambia
non appena scegli un'altra lingua), e quindi ciò che viene inviato al modello per la generazione, i riassunti, la riscrittura, le annotazioni
e la funzione impersonate. La seguono anche i prompt dei plugin che ne hanno di propri (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) e quelli degli agenti.
È indipendente dalla lingua dell'interfaccia: puoi usare l'applicazione in inglese e inviare prompt in giapponese.
Un modello segue meglio le istruzioni se sono nella lingua della storia, quindi scegli quella in cui sono scritti i tuoi libri. Cambiano
solo i prompt integrati: un prompt che hai scritto tu, qui oppure in un libro o in una cartella, resta com'è. Un [agente](agents.md)
legge i suoi prompt e avvisi nella propria lingua (*Language* nelle impostazioni dell'agente), non in questa.

Questi valori predefiniti si applicano subito a **ogni libro il cui campo corrispondente è vuoto**, non solo ai libri nuovi. Un libro che
imposta un proprio valore nella sua scheda *Prompts* lo mantiene. Quindi:

- imposta qui ciò che tutti i tuoi libri hanno in comune;
- imposta ciò che è specifico di un libro nella sua scheda *Prompts*;
- svuota il campo di un libro per riportarlo al valore predefinito di *Settings*.

<a id="styles"></a>

### Stili

Gli stili di testo dei tuoi libri: l'aspetto che il testo delle parti ha nella storia e nel lettore. La scheda elenca gli stili **Normal**
e **Book**, forniti dall'applicazione e non modificabili (sono contrassegnati come *built in*), e i tuoi.
Seleziona uno stile per modificarlo sulla destra; i pulsanti sotto l'elenco sono:

- **Duplicate** - crea uno stile tuo a partire da quello selezionato (anche da uno integrato: è così che si comincia), chiamato
  *... (copy)*, che poi puoi rinominare e modificare;
- **Delete** - elimina uno stile tuo; uno stile integrato non si può eliminare;
- **Set as default** - fa sì che i libri usino questo stile, a meno che non ne [scelgano un altro](books/story-editor.md#text-styles) nel
  menu delle impostazioni della storia. Lo stile predefinito è contrassegnato come *default* nell'elenco.
- **Export** e **Import** - salvano lo stile selezionato come file `.style.json` e aggiungono ai tuoi gli stili contenuti in un file di questo tipo (non vengono memorizzati
  finché non salvi le impostazioni). Vedi [Condividere uno stile](books/styling-guide.md#share-a-style-export-and-import).

La [guida agli stili](books/styling-guide.md) passa in rassegna tutte le opzioni e offre uno stile di esempio da scaricare.

![La scheda Styles, con selezionato lo stile horror della guida agli stili](../images/settings-styles.png)

Per uno stile tuo, il modulo sulla destra ha un campo **Name**, la casella **For exports (not offered for books)** e due schede. Uno stile è
destinato ai libri oppure alle esportazioni: uno stile per le esportazioni è proposto nella [finestra di esportazione](books/export.md#print-styles) (l'applicazione ne fornisce
quattro, l'aspetto delle esportazioni HTML, EPUB, PDF e Word) e non può essere lo stile predefinito dei libri, mentre uno stile per i libri non è proposto
nella finestra di esportazione. L'elenco contrassegna i primi con *(export)*.

- **Options** - divise in gruppi: *Text* (font, dimensione, interlinea, spaziatura tra lettere e tra parole, colore, allineamento, sillabazione, lo spazio
  tra i paragrafi, il **rientro della prima riga** dei paragrafi e un **capolettera** dopo i titoli), *Page* (la larghezza della colonna
  di testo, centrata, e il **colore di sfondo**, che riempie tutta l'area dietro il testo), *Emphasis, links and code* (i colori del corsivo, del grassetto e dei link, il
  font del codice), *Quotes*, *Headings* (font, dimensione del primo livello, colore, allineamento, maiuscoletto) e il simbolo e
  il colore dello *Scene break* (`---`). Una casella accetta qualsiasi valore CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); una casella vuota
  mantiene l'aspetto dell'applicazione. Le caselle dei font propongono le combinazioni di font più comuni e accettano anche le tue.
- **Custom CSS** - CSS scritto da te, aggiunto dopo le opzioni e applicato all'interno dello stile, così che una regola che scrivi valga solo per il
  testo con questo stile: `.chat-message-markdown p { text-indent: 1.5em !important; }` fa rientrare i paragrafi, mentre le semplici dichiarazioni
  (`font-size: 1.2rem;`) si applicano a tutto il testo. Sotto, **Generated CSS** mostra il foglio di stile prodotto dalle opzioni (in sola lettura).
  Le parentesi graffe `{ }` devono corrispondersi, altrimenti lo stile non viene salvato.

![La scheda Custom CSS di uno stile](../images/settings-styles-css.png)

Sotto il modulo, la **Preview** mostra un testo di esempio nello stile scelto e segue ogni modifica mentre scrivi.

Come le altre schede, la scheda Styles si salva con il pulsante **Save** delle impostazioni, e **Discard Changes** annulla anche le sue
modifiche: duplicare, modificare, eliminare e impostare lo stile predefinito cambiano solo la copia di lavoro, e *Unsaved changes* (insieme
al lucchetto) compare non appena fai una di queste operazioni. Uno stile senza nome, o con un CSS personalizzato in cui le parentesi graffe non si corrispondono, viene
rifiutato al momento del salvataggio.
<a id="exports"></a>

### Esportazioni

Con che cosa viene esportato ciascun formato di file: la scheda ha una sezione per ogni formato che ha qualcosa da impostare (**Plain text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown with front matter**, **Obsidian vault**; fai clic sul nome per aprirla).

- **Print style** (HTML, Word, PDF ed EPUB, i formati con font e colori) - lo stile che la [finestra di esportazione](books/export.md) preseleziona
  per il formato. All'inizio è l'aspetto che l'applicazione propone per quel formato (**HTML page**, **PDF book**...); l'elenco contiene gli
  [stili per le esportazioni](#styles), quelli predefiniti e i tuoi. Scegline un altro per esportare sempre quel formato con quello stile, finché non cambi la
  scelta nella finestra per una singola esportazione.
- **Front matter** (Markdown with front matter e Obsidian vault) - il blocco YAML con cui inizia il file, con `{{title}}`, `{{author}}`,
  `{{language}}` e `{{exportDate}}`. Se è vuoto, si usa il blocco predefinito.
- **Title page** (tutti i formati tranne quelli per altri strumenti; Obsidian vault lo inserisce nella nota del libro) - il template del frontespizio, un template Handlebars che scrive Markdown, con `{{title}}` e
  `{{author}}` (l'icona informativa nel campo li elenca). Se è vuoto, si usa quello predefinito: il titolo come intestazione e l'autore in corsivo sotto.
  **Fill default** nel riquadro informativo ti fa partire da quello predefinito.
- **Authorship statement** (tutti i formati tranne la chat di SillyTavern) - il testo che la casella *Include authorship statement* dell'esportazione
  aggiunge alla fine: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` e `{{models}}` (i modelli separati da virgole, vuoto quando non ce ne sono). Se è vuoto, si usa il testo predefinito.

Queste sono le tue versioni: un libro o una cartella possono averne una propria, vedi [Template del frontespizio](books/export.md#title-page-template). La scheda viene salvata con il **Save** delle impostazioni e **Discard Changes** ne annulla le modifiche, come per le altre. Un template non valido
viene rifiutato al salvataggio. Uno stile che crei nella scheda Styles può essere scelto qui dopo aver salvato.

![La scheda Exports, con la sezione HTML aperta](../images/settings-exports.png)

<a id="tags"></a>

### Tag

Una tabella di tutti i tuoi tag (quelli che assegni a libri, lorebook e voci dei lorebook) con il numero di oggetti a cui ciascun
tag è collegato. Fai clic sull'intestazione di una colonna per ordinare in base a essa. A differenza delle altre schede, agisce subito: non fa parte delle
modifiche non salvate e non ha nulla da salvare.

![La scheda Tags](../images/settings-tags.png)

| Pulsante | |
|---|---|
| **Rename** (matita) | Chiede il nuovo nome del tag; ogni oggetto conserva il tag con il nuovo nome. |
| **Delete** (cestino) | Chiede conferma, poi elimina il tag e lo rimuove da tutti gli oggetti che lo hanno. |

Se il nuovo nome è quello di un altro tag (i nomi vengono confrontati senza distinguere maiuscole e minuscole), rinominando i due tag diventerebbero uguali,
quindi ti viene chiesto se **unirli**. L'unione sposta tutto ciò che ha il tag rinominato sul tag
esistente ed elimina quello rinominato; un oggetto che li ha entrambi si ritrova con il tag esistente una sola volta. Se annulli, non cambia
nulla e il tag conserva il vecchio nome.

![La richiesta di conferma per unire due tag](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Scorciatoie da tastiera

I tasti delle [scorciatoie dell'editor della storia](books/story-editor.md#keyboard-shortcuts) (funzionano nell'editor
della storia su computer, il [layout per telefono](phone.md) non ne ha).
La tabella elenca tutte le azioni, anche quelle aggiunte dalle [estensioni](extensions/index.md), con il relativo tasto, e i tasti dei pulsanti della finestra [Organise](books/folders.md#organise) dell'elenco dei libri. Ogni voce del menu delle impostazioni della storia, del menu di una parte e del menu del clic destro sul suo testo è un'azione qui (la maggior parte non ha un tasto finché non gliene assegni uno), e i menu mostrano il tasto accanto alla voce.

| Pulsante | |
|---|---|
| **Record** | Premi la nuova combinazione di tasti (prima i modificatori o tutti insieme, per esempio `Ctrl+Shift+K`); un clic in qualsiasi altro punto annulla. |
| **Reset to default** | Restituisce all'azione il suo tasto predefinito. |
| **Clear** | L'azione non ha alcun tasto. |

Una nota rossa segnala un tasto condiviso da due azioni, un tasto che il browser riserva a sé (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` e simili,
la pagina non li riceve mai) e `Alt` con una lettera (su alcune tastiere, per esempio in macOS, digita un carattere). Un tasto senza
`Ctrl`, `Alt` o `Meta` funziona solo quando nessun campo di testo ha il focus. I tasti vengono salvati con **Save** come le altre
impostazioni e si applicano subito nelle storie aperte.

![Impostazioni, Keyboard shortcuts](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Notifiche

Una notifica desktop del browser quando un modello ha finito, così puoi lasciare la scheda mentre lavora. La scheda ha una casella
**Use desktop notifications**, i pulsanti descritti sotto e un elenco di ciò che invia notifiche:

- **Story generation**, **Annotate with AI**, **Annotate with AI (automatic)**, **Redraft**, **Redraft (automatic)**, **Draft Instructions**,
  **Summary**, **Resummarize all summaries** e **Help assistant**, più ciò che aggiungono le [estensioni](extensions/index.md), con il nome dell'estensione
  (*Reviewer: generate a review*, *Lore Generator: generate lore*, *Image Generator: generate the image*, *Arc Outline: generate chapters*...).
  Le voci di *Manga Generator* contrassegnate con *(automatic)* sono la sua modalità continua.
- Le voci contrassegnate con *(automatic)* sono le esecuzioni che il libro avvia da sé, l'[annotazione automatica](books/story-editor.md) dopo una generazione
  e la riscrittura che la segue. Si scelgono separatamente dalla finestra che apri tu: con **Annotate with AI** selezionata e
  **Annotate with AI (automatic)** no, l'annotazione automatica è silenziosa; con selezionata solo la voce automatica, invia notifiche solo l'annotazione
  automatica.
- Anche un'esecuzione che termina con un errore invia una notifica (*… failed*), una che interrompi tu no.

La casella attiva le notifiche per il tuo account e abilita due pulsanti. **Register this browser** chiede il permesso al
browser (a partire da quel clic); la riga sotto i pulsanti riporta lo stato di questo browser: consentite, bloccate (consentile nelle impostazioni del sito
del browser) o non ancora richieste. Il permesso appartiene al browser, non al tuo account: ogni browser o dispositivo in cui vuoi
ricevere le notifiche va registrato una volta, mentre la casella e l'elenco sono gli stessi ovunque. **Send a test notification** ne mostra una
subito, anche mentre la pagina è in primo piano.

Il campo **Filter** restringe l'elenco in base al nome, **Check shown** e **Uncheck shown** agiscono sulle voci mostrate e lasciano le altre
come sono. Una notifica viene mostrata solo mentre non stai guardando la pagina (un'altra scheda, oppure la finestra non è in primo piano); facendo clic su di essa
torni alla pagina.

Le notifiche richiedono un indirizzo `https://` oppure `localhost`: su un semplice indirizzo `http://` di un server nella tua rete il browser non
le offre, e la scheda lo segnala. Nemmeno una scheda che il browser ha messo in pausa (di solito su un telefono) può mostrarle. La scheda viene salvata con il
**Save** delle impostazioni, come le altre.

<a id="phrase-watch-list"></a>

### Elenco delle frasi da controllare

Il tuo [elenco delle frasi da controllare](books/annotations.md#watching-for-phrases), usato da tutti i libri (cartelle e libri aggiungono il proprio), e i
**template di annotazione** tra cui scelgono le sue voci e quelle delle cartelle e dei libri: che cosa dice la nota di una frase trovata,
il suo tipo e se viene passata al modello. Viene salvato con il **Save** delle impostazioni, come le altre schede.

![L'elenco delle frasi da controllare nelle impostazioni](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Chiavi API

Le chiavi per i programmi e gli script che usano Marginalia tramite la sua API HTTP (`/api/v1`): un programma invia la chiave nell'intestazione
`Authorization: Bearer <key>` e fa quello che potresti fare tu, nei tuoi libri. Sono disponibili solo per gli amministratori e per gli utenti con il permesso
[*API access*](administration/permissions.md); senza quel permesso la scheda lo segnala.

![La scheda delle chiavi API](../images/settings-api-keys.png)

![Una nuova chiave, mostrata una sola volta](../images/api-key-created.png)

**New API key** chiede un **Name** (che cosa usa la chiave, così sai quale revocare), l'**Access** e quando la chiave
**Expires** (dopo un certo numero di giorni, oppure mai se il campo è vuoto). L'accesso è una combinazione qualsiasi di:

| Access | |
|---|---|
| **Read** | I tuoi libri e le tue cartelle, e i comandi che si limitano a leggere. |
| **Write** | Tutti i comandi, anche quelli che modificano o eliminano; include *Read*. |
| **Update the installation** | Solo per gli amministratori: l'[aggiornamento](administration/updates.md) dell'installazione (il suo stato, il suo log, il suo avvio). |
| **Manage the extensions** | Solo per gli amministratori: installare, aggiornare, arrestare e rimuovere le [estensioni](administration/extensions.md). |

Ogni chiave può leggere la versione di Marginalia. Dai a una chiave solo ciò che serve al suo programma: uno script che installa plugin ha bisogno solo di
*Manage the extensions*, e una chiave del genere non può toccare i tuoi libri. L'aggiornamento e le estensioni smettono di funzionare per una chiave quando il suo proprietario non è più amministratore; gli altri
accessi restano.

La chiave viene mostrata una sola volta, subito dopo la creazione: copiala in quel momento, perché Marginalia ne conserva solo un'impronta e non può mostrarla di nuovo. L'
elenco mostra le tue chiavi con la parte iniziale di ciascuna, quando è stata creata, quando scade e quando è stata usata l'ultima volta; il pulsante con il cestino
**revoca** una chiave, e i programmi che la usano perdono subito l'accesso. Il pulsante con la penna **modifica** una chiave: il nome, l'accesso e
i giorni che mancano alla scadenza (vuoto: mai; i giorni rimanenti sono già compilati, e una chiave scaduta mantiene la sua scadenza, a meno che tu non inserisca
nuovi giorni). La chiave in sé rimane la stessa, quindi i programmi che la usano continuano a funzionare con il nuovo accesso. Una chiave smette di funzionare anche quando
scade e quando un amministratore toglie il permesso. Le chiavi vengono salvate quando le crei, le modifichi o le revochi, non con il
**Save** delle impostazioni.

**La pagina dell'API**: apri `/api/v1/` della tua Marginalia in un browser (per esempio `https://marginalia.example.org/api/v1/`) per vedere ogni
chiamata, i suoi argomenti e le sue risposte. Incolla una chiave in **API key** in alto: la pagina elenca allora anche tutti i comandi che quella chiave può
eseguire, ciascuno con i suoi argomenti, e **Try it out** → **Execute** invia la chiamata con quella chiave e mostra la risposta. Le chiamate sono
reali: un comando modifica il tuo libro, un aggiornamento riavvia il server. La pagina conserva la chiave solo finché la scheda è aperta, mai sul disco.

L'elenco dei tuoi libri indica la [cartella](books/folders.md) in cui si trova ciascun libro (il nome e il percorso), e l'elenco delle tue cartelle
mostra come sono annidate e quali libri contiene ciascuna. Un libro che ha **Only in the extended API** selezionato nella sua
[scheda About](books/managing-books.md#the-about-tab) viene escluso da entrambi gli elenchi, a meno che il programma non richieda tutti i libri (`?all`); un
programma può comunque lavorarci tramite il suo uuid.

Per gli sviluppatori, le chiamate sono descritte nel [manuale per sviluppatori](../developer/api.md).

<a id="extension-settings"></a>

### Impostazioni delle estensioni

Le impostazioni delle [estensioni](extensions/index.md) installate, una sezione per ogni estensione (per esempio *Reviewer Settings*
e *SideQuery Settings*). Vengono salvate con lo stesso pulsante **Save**. La scheda è vuota quando non è installata nessuna estensione con
impostazioni.

![La scheda Extension Settings con le impostazioni di Lore Generator](../images/settings-extensions.png)
