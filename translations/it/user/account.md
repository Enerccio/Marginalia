---
label: Account e impostazioni
order: 920
icon: person
---

# Account e impostazioni

Tutto ciò che crei in Marginalia appartiene al tuo account: libri, lorebook, tag, provider di inferenza, protocolli e impostazioni. Gli altri utenti non li vedono (tranne i libri che [pubblichi](books/publishing.md)), e tu non vedi i loro.

<a id="your-account"></a>

## Il tuo account

I pulsanti in fondo all'area di lavoro:

| Pulsante | |
|---|---|
| **Lingua** | La lingua dell'interfaccia utente, vedi [Lingua](#language). |
| pulsante sole / luna | Accanto alla lingua: passa dal tema scuro a quello chiaro e viceversa, vedi [Tema](#theme). |
| **Cambia password** | Cambia la password, il nome utente e il nome completo, vedi sotto. |
| **Esci** | Ti disconnette su questo dispositivo. |
| **Amministratore** | Solo per gli amministratori, vedi [Amministrazione](administration/index.md). |

<a id="changing-the-password"></a>

### Cambiare la password

**Cambia password** apre una finestra di dialogo con **Nome utente**, **Nome completo**, **Password attuale**, **Password** e **Ripeti la password**:

- inserisci la **password attuale** per ogni modifica (lasciala vuota se il tuo account non ha una password);
- per cambiare la password, inserisci quella nuova in entrambi i campi della password;
- lascia vuoti entrambi i campi della password per cambiare solo il nome e mantenere la password;
- spunta **Log out everywhere else (other browsers and all saved logins)** per disconnettere il tuo account da tutti gli altri dispositivi senza cambiare la password, vedi sotto;
- il nome utente non deve essere usato da un altro account, nemmeno con maiuscole e minuscole diverse, e non può contenere `/ \ : * ? " < > |`, iniziare o finire con un punto, né finire con `-deleted`. Cambiandolo, i tuoi file vengono spostati di conseguenza e il tuo account viene disconnesso dagli altri dispositivi.

Fai clic su **OK** per salvare. Se la password attuale è sbagliata, non viene salvato nulla.

Cambiare la password termina tutti gli accessi salvati (*Ricorda l'accesso*), su ogni dispositivo, compreso questo: dovranno accedere di nuovo con la nuova password. Vengono terminate anche le altre sessioni aperte in questo momento (un browser su un altro dispositivo che mostra ancora l'area di lavoro); prosegue solo quella in cui stai lavorando. Se hai perso un dispositivo o la tua password è trapelata, cambiando la password disconnetti quel dispositivo.

**Log out everywhere else** fa lo stesso senza una nuova password: tutti gli accessi salvati del tuo account vengono dimenticati e tutte le altre sessioni aperte vengono terminate. Usalo se hai lasciato l'accesso attivo da qualche parte, per esempio su un computer che non è tuo. Richiede la password attuale, come ogni altra modifica in questa finestra di dialogo. La sessione in cui ti trovi resta attiva, ma anche il suo accesso salvato viene dimenticato, quindi anche questo browser chiederà la password la prossima volta.

Una generazione avviata da una sessione terminata (anche con la disconnessione) si interrompe con essa; gli agenti continuano a lavorare e troverai i loro risultati quando tornerai.

<a id="language"></a>

### Lingua

Il selettore **Lingua** sopra i pulsanti cambia la lingua dell'interfaccia utente. La scelta viene salvata nel tuo account: la pagina si ricarica nella nuova lingua, così come ogni altra pagina che hai aperta (anche su un altro dispositivo), e viene usata di nuovo al prossimo accesso. La schermata di accesso è nella lingua richiesta dal tuo browser, quando l'applicazione la possiede (altrimenti nella lingua predefinita); finché non scegli una lingua, l'applicazione resta in quella anche dopo l'accesso.

L'elenco contiene solo le lingue installate. Inglese, giapponese, francese, spagnolo, tedesco, coreano e italiano sono inclusi in Marginalia; un amministratore può aggiungerne altre caricando un'[estensione](extensions/index.md), per esempio la [localizzazione cinese](extensions/chinese-localization.md). I testi che una lingua non traduce sono mostrati in inglese. Le estensioni incluse portano i propri testi in giapponese, cinese, francese, spagnolo, tedesco, coreano e italiano (quelli in cinese compaiono quando è caricata la localizzazione cinese).
Le date sono scritte secondo le convenzioni di quella lingua. I tuoi libri e i loro testi non vengono tradotti, solo l'interfaccia.

![Il selettore Lingua](../images/language-selector.png)

![L'area di lavoro in giapponese](../images/ui-japanese.png)

<a id="theme"></a>

### Tema

Il pulsante accanto al selettore **Lingua** fa passare l'interfaccia utente dal tema scuro (quello predefinito) a quello chiaro e viceversa. La scelta viene salvata nel tuo account e usata di nuovo al prossimo accesso, su qualsiasi dispositivo; una pagina già aperta in un'altra scheda cambia quando viene ricaricata. I grafici e la mappa delle relazioni assumono i colori del tema quando vengono aperti.

![L'area di lavoro nel tema chiaro](../images/theme-light.png)

<a id="logging-in"></a>

### Accedere

**Ricorda l'accesso** nella schermata di accesso ti mantiene connesso su questo dispositivo per 30 giorni (su un server richiede HTTPS, vedi [Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Esci** lo termina.

Un account può avere una password vuota; in questo caso accedi con il solo nome utente. Se un amministratore ha cancellato la password che avevi dimenticato, accedi in questo modo e imposta subito una nuova password con **Cambia password**. È comodo per l'app desktop sul tuo computer, ma non farlo mai su un server che altri possono raggiungere.

<a id="settings"></a>

## Impostazioni

La scheda **Impostazioni** contiene i tuoi valori predefiniti per tutti i tuoi libri.

![La scheda Impostazioni](../images/settings-defaults.png)

In alto ci sono tre pulsanti:

- **Importa il backup come nuovo libro** - crea un libro da un file di backup, vedi [Backup dei libri](books/backups.md#importing-a-backup-as-a-new-book);
- **Scarta le modifiche** - elimina le modifiche non salvate e ricarica le impostazioni salvate;
- **Salva** - salva le impostazioni.

!!!info Modifiche non salvate
Le impostazioni non vengono salvate automaticamente. Appena modifichi un campo (comprese le impostazioni delle estensioni), in alto compare *Unsaved changes* e le altre schede, **Amministratore** ed **Esci** vengono bloccati. Fai clic su **Salva** o **Scarta le modifiche** per sbloccarli.
!!!

<a id="general-settings"></a>

### Impostazioni generali

| Campo | |
|---|---|
| **Modello predefinito** | Il [provider di inferenza](inference-providers.md) con cui partono i nuovi libri. |
| **Protocollo predefinito** | Il [protocollo](protocols.md) con cui partono i nuovi libri. |
| **Modello predefinito per annotare**, **Protocollo predefinito per annotare** | Il modello che [annota una parte](books/annotations.md#letting-a-model-annotate) quando non ne scegli un altro per l'esecuzione. Se vuoto, è il modello del libro. |
| **Strategia di backup** | [Backup dei libri](books/backups.md#automatic-backups) automatici per i libri senza una propria strategia: *Nessun backup*, *Dopo N messaggi* o *Dopo N minuti*, con il numero accanto. |
| **Versioni conservate per parte** | Quante versioni precedenti del testo di una parte la [cronologia](books/version-history.md#how-many-versions-are-kept) conserva per tutti i tuoi libri, a meno che una cartella, un libro o l'amministratore non pongano un limite più stretto. Se vuoto, qui non c'è alcun limite; **0** non conserva alcuna cronologia. |
| **Parti caricate insieme nella storia** | Quante parti di un libro la [storia](books/story-editor.md) e il [visualizzatore](books/publishing.md) tengono caricate. La storia parte dalle ultime parti, il visualizzatore da dove avevi smesso di leggere (o dalle prime parti); le parti precedenti e successive vengono caricate man mano che scorri e quelle lontane da te vengono di nuovo scaricate. Se vuoto, vengono caricate tutte le parti insieme. |
| **Minuti di attesa di un'esecuzione in pausa** | Quanto tempo un'esecuzione che hai messo in pausa nel [pannello delle esecuzioni](books/story-editor.md#the-panel-of-the-runs) ([ciò che segue una parte generata](books/story-editor.md#what-follows-a-generated-part), **Scrivi automaticamente** del pianificatore) attende prima del passaggio successivo quando non premi **Riprendi**. Il valore predefinito è 15; **0** attende finché non la riprendi. |
| **Obiettivo giornaliero: parole scritte**, **Obiettivo giornaliero: minuti di modifica** | L'obiettivo di una giornata per il calendario delle [statistiche di scrittura](books/statistics.md#the-daily-goal): le parole che scrivi tu e i minuti che dedichi alla modifica, su tutti i tuoi libri. Se vuoto, non c'è alcun obiettivo. |
| **Registra le statistiche di scrittura**, **Keep statistics for (months)** | Se le tue [statistiche di scrittura](books/statistics.md#privacy-clearing-not-recording-keeping-less) vengono conteggiate, e per quanti mesi vengono conservate (vuoto o 0: tutte). Un amministratore può disattivare la registrazione per tutti e impostare un periodo più breve. |

**Modello predefinito** e **Protocollo predefinito** vengono usati solo quando si crea un libro; modificarli non cambia i libri esistenti. L'estensione [Lore Generator](extensions/lore-generator.md) non ha un libro e genera con questi. La strategia di backup si applica a tutti i libri senza una *Sostituzione per manoscritto*, a partire dalla loro prossima parte generata.
<a id="templates"></a>

### Template

I valori predefiniti per i [prompt del libro](books/prompts.md):

| Campo | |
|---|---|
| **Lingua dei prompt** | La lingua dei prompt integrati: inglese (predefinita), giapponese, francese, spagnolo, tedesco, italiano, coreano o cinese quando è caricata la [localizzazione cinese](extensions/chinese-localization.md). Vedi [Lingua dei prompt](#prompt-language) più avanti. |
| **Template principale** | La struttura del prompt, vedi [Template principale](books/prompts.md#master-template). |
| **Punto di vista (POV)**, **Tempo verbale** | La voce narrante e il tempo. |
| **Stile** | Indicazioni di stile e di tono. |
| **Prompt utente predefinito** | La richiesta per ogni parte, vedi [Prompt utente](books/prompts.md#user-prompt). |
| **Prompt di riassunto predefinito** | La richiesta per un [riassunto](books/summaries.md#the-summary-prompt). |
| **Prompt di meta-riassunto predefinito** | La richiesta per un [meta-riassunto](books/summaries.md#the-meta-summary-prompt), che unisce più riassunti. |
| **Prompt di sistema per riscrivere**, **Prompt di riscrittura** | Il messaggio di sistema e l'ultimo messaggio di una [riscrittura](books/story-editor.md#redrafting-a-part) di una parte, vedi [Prompt di riscrittura](books/prompts.md#redraft-prompt). |
| **Prompt di sistema per annotare**, **Prompt di annotazione** | Il messaggio di sistema e l'ultimo messaggio della richiesta a un modello di [annotare](books/annotations.md#letting-a-model-annotate) una parte, vedi [Prompt di annotazione](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Che cosa cerca il modello quando annota, per i libri e le cartelle che non impostano nulla, vedi [Prompt di annotazione](books/prompts.md#annotate-prompt). |
| **Prompt di impersonificazione** | La richiesta a un modello di [abbozzare le istruzioni](books/story-editor.md#drafting-the-instructions) del turno successivo al posto tuo, vedi [Prompt di impersonificazione](books/prompts.md#impersonate-prompt). |
| **Prompt di compattazione degli agenti** | Solo per gli utenti che possono usare gli [agenti](agents.md). Che cosa viene chiesto ai tuoi agenti quando li [`/compact`](agents.md#running-a-command-yourself), se il loro prompt di compattazione è vuoto; se qui è vuoto, vale quello impostato dal tuo amministratore, altrimenti quello integrato. |
| **Istruzioni degli agenti (agents.md)** | Solo per gli utenti che possono usare gli [agenti](agents.md). Le tue istruzioni per gli agenti che non ne hanno di proprie, aggiunte al loro prompt a ogni esecuzione. Se è vuoto, non ce ne sono. |
| **Messaggio a un URL quando un agente ha bisogno di te**, **Formato del messaggio**, **Anche quando l'applicazione è aperta**, **Invia un messaggio di prova** | Solo per gli utenti con il permesso [*Notifiche*](administration/permissions.md) (e non solo per chi usa gli [agenti](agents.md)), nella scheda *Generale*, e solo se il tuo amministratore lo consente. Dove inviare un breve messaggio quando un agente chiede qualcosa, ti aspetta, termina o fallisce e tu hai l'applicazione chiusa: vedi [Quando non ci sei](agents.md#when-you-are-not-there). |
| **Prompt di sistema degli agenti** | Solo per gli utenti che possono usare gli [agenti](agents.md). Che cosa viene detto ai tuoi agenti di essere quando il loro prompt di sistema è vuoto; se qui è vuoto, vale quello impostato dal tuo amministratore, altrimenti quello integrato. Testo semplice, non un template. |

![La scheda Template](../images/settings-templates.png)

Più in basso, per un utente che può usare gli agenti, ci sono i prompt degli agenti:

![I prompt degli agenti nella scheda Template](../images/settings-templates-agents.png)

Ogni campo, finché è vuoto, mostra in grigio il valore predefinito integrato e ha il riquadro dei suggerimenti con
**Inserisci il template predefinito** e le [variabili e macro](templates/index.md) disponibili.

<a id="prompt-language"></a>

#### Lingua dei prompt

**Lingua dei prompt** sceglie la lingua dei prompt integrati: quello a cui corrisponde un campo vuoto (il testo in grigio cambia
non appena scegli un'altra lingua) e quindi ciò che viene inviato al modello per la generazione, i riassunti, la riscrittura, le annotazioni
e l'impersonificazione. La seguono anche i prompt dei plugin che ne hanno di propri (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook) e quelli degli agenti.
È indipendente dalla lingua dell'interfaccia: puoi usare l'applicazione in inglese e inviare prompt in giapponese.
Un modello segue meglio le istruzioni nella lingua della storia, quindi scegli quella in cui sono scritti i tuoi libri. Cambiano solo i
prompt integrati: un prompt che hai scritto tu, qui o in un libro o in una cartella, resta com'è. Un [agente](agents.md)
legge i suoi prompt e avvisi nella propria lingua (*Lingua* nelle impostazioni dell'agente), non in questa.

Questi valori predefiniti si applicano **a ogni libro il cui campo corrispondente è vuoto**, immediatamente, e non solo ai nuovi libri. Un libro che
imposta un proprio valore nella sua scheda *Prompt* lo mantiene. Quindi:

- imposta qui ciò che tutti i tuoi libri hanno in comune;
- imposta ciò che è specifico di un libro nella sua scheda *Prompt*;
- svuota il campo di un libro per riportarlo al valore predefinito delle *Impostazioni*.

<a id="styles"></a>

### Stili

Gli stili di testo dei tuoi libri: l'aspetto del testo delle parti nella storia e nel lettore. La scheda elenca gli stili **Normale**
e **Libro**, forniti dall'applicazione e non modificabili (sono contrassegnati come *integrato*), e i tuoi.
Seleziona uno stile per modificarlo a destra; i pulsanti sotto l'elenco:

- **Duplica** - crea uno stile tuo a partire da quello selezionato (anche da uno integrato: è così che si comincia), con il nome
  *... (copy)*, che poi puoi rinominare e modificare;
- **Elimina** - elimina uno stile tuo; uno stile integrato non può essere eliminato;
- **Imposta come predefinito** - rende lo stile quello usato dai libri, a meno che non ne [scelgano un altro](books/story-editor.md#text-styles) nel
  menu delle impostazioni della storia. Lo stile predefinito è contrassegnato come *predefinito* nell'elenco.
- **Esporta** e **Importa** - salva lo stile selezionato come file `.style.json` e aggiunge ai tuoi gli stili di un file di questo tipo (non vengono memorizzati
  finché non salvi le impostazioni). Vedi [Condividere uno stile](books/styling-guide.md#share-a-style-export-and-import).

La [guida agli stili](books/styling-guide.md) illustra ogni opzione e offre uno stile di esempio da scaricare.

![La scheda Stili, con lo stile horror della guida agli stili selezionato](../images/settings-styles.png)

Per uno stile tuo il modulo a destra ha un **Nome**, la casella **Per le esportazioni (non offerto per i libri)** e due schede. Uno stile è
per i libri oppure per le esportazioni: uno stile per le esportazioni è offerto nella [finestra di esportazione](books/export.md#print-styles) (l'applicazione ne fornisce
quattro, gli aspetti delle esportazioni HTML, EPUB, PDF e Word) e non può essere lo stile predefinito dei libri, mentre uno stile per i libri non è offerto
nella finestra di esportazione. L'elenco li contrassegna con *(export)*.

- **Opzioni** - in gruppi: *Testo* (font, dimensione, interlinea, spaziatura tra lettere e parole, colore, allineamento, sillabazione, lo spazio
  tra i paragrafi, il **rientro della prima riga** dei paragrafi e un **capolettera** dopo i titoli), *Pagina* (la larghezza della colonna
  di testo, centrata, e il **colore di sfondo**, che riempie tutta l'area dietro il testo), *Enfasi, link e codice* (i colori del testo in corsivo e in grassetto e dei link, il
  font del codice), *Citazioni*, *Titoli* (font, dimensione del primo livello, colore, allineamento, maiuscoletto) e il simbolo e il
  colore della *Separazione delle scene* (`---`). Una casella accetta qualsiasi valore CSS (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); una casella vuota
  mantiene l'aspetto dell'applicazione. Le caselle dei font propongono combinazioni di font comuni e accettano le tue.
- **CSS personalizzato** - un CSS tuo, aggiunto dopo le opzioni e applicato all'interno dello stile, così una regola che scrivi vale solo per il
  testo con questo stile: `.chat-message-markdown p { text-indent: 1.5em !important; }` fa rientrare i paragrafi, le dichiarazioni semplici
  (`font-size: 1.2rem;`) si applicano a tutto il testo. Sotto, **CSS generato** mostra il foglio di stile prodotto dalle opzioni (in sola lettura).
  Le parentesi graffe `{ }` devono corrispondersi, altrimenti lo stile non viene salvato.

![La scheda CSS personalizzato di uno stile](../images/settings-styles-css.png)

Sotto il modulo l'**Anteprima** mostra un testo di esempio nello stile e segue ogni modifica mentre scrivi.

Come le altre schede, la scheda Stili si salva con il **Salva** delle impostazioni, e **Scarta le modifiche** annulla anche le sue
modifiche: duplicare, modificare, eliminare e impostare il predefinito cambiano solo la copia di lavoro, e *Unsaved changes* (insieme
al lucchetto) compare non appena fai una di queste operazioni. Uno stile senza nome, o con un CSS personalizzato le cui parentesi graffe non corrispondono, viene
rifiutato quando salvi.
<a id="exports"></a>

### Esportazioni

Con che cosa viene esportato ogni formato di file: la scheda ha una sezione per ogni formato che ha qualcosa da impostare (**Testo semplice**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown con front matter**, **Vault di Obsidian**; fai clic sul nome per aprirla).

- **Stile di stampa** (HTML, Word, PDF ed EPUB, i formati con caratteri e colori) - lo stile che la [finestra di esportazione](books/export.md) preseleziona
  per il formato. All'inizio è l'aspetto che l'applicazione prevede per il formato (**Pagina HTML**, **Libro PDF**...); l'elenco contiene gli
  [stili per le esportazioni](#styles), quelli predefiniti e i tuoi. Scegline un altro per esportare sempre quel formato con quello stile, finché non cambi la
  scelta nella finestra per una singola esportazione.
- **Front matter** (Markdown con front matter e il vault di Obsidian) - il blocco YAML che apre il file, con `{{title}}`, `{{author}}`,
  `{{language}}` e `{{exportDate}}`. Se è vuoto si usa il blocco predefinito.
- **Frontespizio** (tutti i formati tranne quelli destinati ad altri strumenti; il vault di Obsidian lo ha nella nota del libro) - il template del frontespizio, un template Handlebars che scrive Markdown, con `{{title}}` e
  `{{author}}` (l'icona di informazioni nel campo li elenca). Se è vuoto si usa quello predefinito: il titolo come intestazione e l'autore in corsivo sotto.
  **Fill default** nel riquadro di informazioni ti fa partire dal template predefinito.
- **Dichiarazione di paternità** (tutti i formati tranne la chat di SillyTavern) - il testo che la casella di controllo *Includi la dichiarazione di paternità* dell'esportazione
  aggiunge alla fine: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` e `{{models}}` (i modelli separati da virgole, vuoto quando non ce ne sono). Se è vuoto si usa il testo predefinito.

Queste sono le tue versioni: un libro o una cartella possono avere le proprie, vedi [Template del frontespizio](books/export.md#title-page-template). La scheda si salva con il **Salva** delle impostazioni e **Scarta le modifiche** ne annulla le modifiche, come per le altre. Un template non valido
viene rifiutato al momento del salvataggio. Uno stile creato nella scheda Styles può essere scelto qui dopo aver salvato.

![La scheda Exports, con la sezione HTML aperta](../images/settings-exports.png)

<a id="tags"></a>

### Tag

Una tabella di tutti i tuoi tag (quelli che assegni a libri, lorebook e voci dei lorebook) con il numero di oggetti a cui
è collegato ciascun tag. Fai clic sull'intestazione di una colonna per ordinare in base a essa. A differenza delle altre schede, agisce subito: non fa parte delle
modifiche non salvate e non ha nulla da salvare.

![La scheda Tags](../images/settings-tags.png)

| Pulsante | |
|---|---|
| **Rinomina** (matita) | Chiede il nuovo nome del tag; ogni oggetto mantiene il tag con il nuovo nome. |
| **Elimina** (cestino) | Chiede conferma, poi elimina il tag e lo rimuove da tutti gli oggetti che lo hanno. |

Se il nuovo nome è quello di un altro tag (nel confronto dei nomi non si distingue tra maiuscole e minuscole), la ridenominazione renderebbe i due tag
identici, perciò ti viene chiesto se **unirli**. L'unione sposta sul tag esistente tutto ciò che aveva il tag rinominato
ed elimina quello rinominato; un oggetto che li ha entrambi si ritrova con il tag esistente una sola volta. Se annulli, non cambia
nulla e il tag mantiene il vecchio nome.

![La domanda se unire due tag](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Scorciatoie da tastiera

I tasti delle [scorciatoie dell'editor della storia](books/story-editor.md#keyboard-shortcuts) (funzionano nell'editor
della storia su un computer, il [layout per telefono](phone.md) non ne ha).
La tabella elenca tutte le azioni, comprese quelle aggiunte dalle [estensioni](extensions/index.md), con il relativo tasto, e i tasti dei pulsanti della finestra [Organise](books/folders.md#organise) dell'elenco dei libri. Ogni voce del menu delle impostazioni della storia, del menu di una parte e del menu contestuale del suo testo è un'azione di questa tabella (la maggior parte non ha un tasto finché non gliene assegni uno), e i menu mostrano il tasto accanto alla voce.

| Pulsante | |
|---|---|
| **Registra** | Premi la nuova combinazione di tasti (prima i modificatori o tutti insieme, per esempio `Ctrl+Shift+K`); un clic in qualsiasi altro punto annulla. |
| **Ripristina il predefinito** | Restituisce all'azione il tasto predefinito. |
| **Svuota** | L'azione non ha alcun tasto. |

Una nota in rosso segnala un tasto condiviso da due azioni, un tasto che il browser riserva a sé (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` e simili,
che la pagina non riceve mai) e `Alt` con una lettera (su alcune tastiere, per esempio su macOS, digita un carattere). Un tasto senza
`Ctrl`, `Alt` o `Meta` funziona solo quando nessun campo di testo ha il focus. I tasti si salvano con **Salva** come le altre
impostazioni e valgono subito nelle storie aperte.

![Impostazioni, Scorciatoie da tastiera](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Notifiche

Una notifica del browser sul desktop quando un modello ha finito, così puoi lasciare la scheda mentre lavora. La scheda ha una casella di controllo
**Usa le notifiche del desktop**, i pulsanti qui sotto e un elenco di ciò che invia notifiche:

- **Generazione della storia**, **Annota con l'IA**, **Annotate with AI (automatic)**, **Riscrittura**, **Redraft (automatic)**, **Abbozza le istruzioni**,
  **Riassunto**, **Rigenera tutti i riassunti** e **Assistente di aiuto**, più ciò che aggiungono le [estensioni](extensions/index.md), con il nome dell'estensione
  (*Recensore: genera una recensione*, *Generatore di lore: genera il lore*, *Generatore di immagini: genera l'immagine*, *Struttura degli archi: genera i capitoli*...).
  Le voci di *Generatore di manga* contrassegnate con *(automatic)* sono la sua modalità continua.
- Le voci contrassegnate con *(automatic)* sono le esecuzioni che il libro avvia da sé, l'[annotazione automatica](books/story-editor.md) dopo una generazione
  e la riscrittura che la segue. Si scelgono separatamente dalla finestra che apri tu: con **Annota con l'IA** selezionata e
  **Annotate with AI (automatic)** no, l'annotazione automatica è silenziosa; con la sola voce automatica selezionata, solo l'annotazione
  automatica invia una notifica.
- Anche un'esecuzione che termina con un errore invia una notifica (*… failed*), una che interrompi tu no.

La casella di controllo attiva le notifiche per il tuo account e abilita due pulsanti. **Registra questo browser** chiede al browser il
permesso (a partire da quel clic); la riga sotto i pulsanti riporta ciò che dice questo browser: consentito, bloccato (consentilo nelle impostazioni
del sito del browser) o non ancora richiesto. Il permesso appartiene al browser, non al tuo account: ogni browser o dispositivo in cui vuoi
ricevere le notifiche va registrato una volta, mentre la casella di controllo e l'elenco sono gli stessi ovunque. **Invia una notifica di prova** ne mostra una
subito, anche mentre la pagina è in primo piano.

Il campo **Filtro** restringe l'elenco in base al nome, **Seleziona i mostrati** e **Deseleziona i mostrati** agiscono sulle voci che mostra e lasciano le altre
come sono. Una notifica viene mostrata solo mentre non stai guardando la pagina (sei in un'altra scheda, o la finestra non è in primo piano); facendo clic
su di essa torni alla pagina.

Le notifiche richiedono un indirizzo `https://` o `localhost`: con un semplice indirizzo `http://` di un server nella tua rete il browser non
le offre, e la scheda lo segnala. Nemmeno una scheda che il browser ha sospeso (di solito su un telefono) può mostrarle. La scheda si salva con il
**Salva** delle impostazioni, come le altre.

<a id="phrase-watch-list"></a>

### Elenco delle frasi sorvegliate

Il tuo [elenco delle frasi sorvegliate](books/annotations.md#watching-for-phrases), usato da tutti i libri (cartelle e libri aggiungono i propri), e i
**template di annotazione** tra cui scelgono le sue voci e quelle delle cartelle e dei libri: che cosa dice la nota di una frase trovata,
il suo tipo e se viene data al modello. Si salva con il **Salva** delle impostazioni, come le altre schede.

![L'elenco delle frasi sorvegliate nelle impostazioni](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### Chiavi API

Chiavi per i programmi e gli script che usano Marginalia tramite la sua API HTTP (`/api/v1`): un programma invia la chiave nell'intestazione
`Authorization: Bearer <key>` e fa quello che potresti fare tu, nei tuoi libri. Sono disponibili solo per gli amministratori e per gli utenti con il permesso
[*Accesso API*](administration/permissions.md), oppure per tutti quando l'amministratore ha aperto l'API a ogni utente; senza il permesso la scheda
lo segnala. L'amministratore può anche disattivare le chiavi API (**Admin → Accesso API**); in questo caso la scheda lo segnala.

![La scheda delle chiavi API](../images/settings-api-keys.png)

![Una nuova chiave, mostrata una sola volta](../images/api-key-created.png)

**Nuova chiave API** chiede un **Nome** (che cosa usa la chiave, così sai quale revocare), l'**Accesso** e quando
**Scade** (dopo un numero di giorni, oppure mai se il campo è vuoto). L'accesso è una combinazione qualsiasi di:

| Accesso | |
|---|---|
| **Leggi** | I tuoi libri e le tue cartelle, e i comandi che si limitano a leggere. |
| **Write** | Tutti i comandi, anche quelli che modificano o eliminano; include *Leggi*. |
| **Aggiornare l'installazione** | Solo per gli amministratori: l'[aggiornamento](administration/updates.md) dell'installazione (il suo stato, il suo log, il suo avvio). |
| **Gestire le estensioni** | Solo per gli amministratori: installare, aggiornare, arrestare e rimuovere le [estensioni](administration/extensions.md). |

Ogni chiave può leggere la versione di Marginalia. Dai a una chiave solo ciò che serve al suo programma: uno script che installa plugin ha bisogno solo di
*Gestire le estensioni*, e una chiave di questo tipo non può toccare i tuoi libri. L'aggiornamento e le estensioni smettono di funzionare per una chiave quando il suo proprietario non è più amministratore; gli altri
suoi accessi restano.

La chiave viene mostrata una sola volta, subito dopo la creazione: copiala in quel momento, perché Marginalia ne conserva solo un'impronta e non può mostrarla di nuovo. L'elenco
mostra le tue chiavi con la parte iniziale di ciascuna, quando è stata creata, quando scade e quando è stata usata l'ultima volta; il pulsante con il cestino
**revoca** una chiave, e i programmi che la usano perdono subito l'accesso. Il pulsante con la penna **modifica** una chiave: il nome, l'accesso e
i giorni che mancano alla scadenza (campo vuoto: mai; i giorni rimanenti sono già compilati, e una chiave scaduta mantiene la sua scadenza a meno che tu non inserisca
un nuovo numero di giorni). La chiave in sé resta la stessa, quindi i programmi che la usano continuano con il nuovo accesso. Una chiave smette di funzionare anche quando
scade e quando un amministratore toglie il permesso. Le chiavi vengono salvate quando le crei, le modifichi o le revochi, non con il
pulsante **Salva** delle impostazioni.

<a id="devices"></a>

#### Dispositivi

Quando l'amministratore offre l'**accesso da dispositivo** (**Admin → Accesso API**), un programma o un dispositivo può accedere senza una chiave:

1. Mostra un codice come `WDJB-MJHT` e un link a questo Marginalia.
2. Apri il link (accedi prima, se richiesto), oppure premi **Collega un dispositivo** in questa scheda e digita il codice.
3. Controlla il nome del dispositivo, poi premi **Approva** (o **Rifiuta**).

**Associa un dispositivo** mostra invece un codice QR: un dispositivo dotato di fotocamera lo scansiona e viene approvato da solo, senza codici da digitare. Tieni
aperta la finestra finché non indica che il dispositivo è collegato. Se l'indirizzo al suo interno è `localhost`, cambialo con quello che il dispositivo può raggiungere
(l'indirizzo di questo computer sulla tua rete, oppure quello pubblico del server). Il codice funziona una sola volta, e solo mentre la finestra è aperta.

![Associa un dispositivo: l'indirizzo raggiunto dal dispositivo e il codice QR da scansionare](../images/api-pair-device.png)

Un dispositivo legge e scrive, ma non può mai aggiornare l'installazione né gestire le estensioni. È elencato insieme alle tue chiavi e si revoca allo
stesso modo; resta collegato (rinnova i suoi token da solo) finché non lo revochi, finché l'amministratore non disattiva l'accesso da dispositivo, o finché non
rimane inutilizzato per il periodo stabilito dall'amministratore.

**La pagina dell'API**: apri `/api/v1/` del tuo Marginalia in un browser (per esempio `https://marginalia.example.org/api/v1/`) per vedere tutte
le chiamate, i loro argomenti e le loro risposte. Incolla una chiave in **API key** in alto: la pagina elenca allora anche tutti i comandi che quella chiave può
eseguire, ciascuno con i suoi argomenti, e **Try it out** → **Execute** invia la chiamata con quella chiave e mostra la risposta. Le chiamate sono
reali: un comando modifica il tuo libro, un aggiornamento riavvia il server. La pagina conserva la chiave solo finché la scheda è aperta, mai su disco.

L'elenco dei tuoi libri indica la [cartella](books/folders.md) in cui si trova ciascun libro (nome e percorso), e l'elenco delle tue cartelle
mostra come sono annidate e quali libri contiene ciascuna. Un libro con **Solo nell'API estesa** selezionato nella sua
[scheda About](books/managing-books.md#the-about-tab) è escluso da entrambi gli elenchi, a meno che il programma non chieda tutti i libri (`?all`); un
programma può comunque lavorarci tramite il suo uuid.

Per gli sviluppatori, le chiamate sono descritte nel [manuale per sviluppatori](../developer/api.md).

### Extension Settings

Impostazioni delle [estensioni](extensions/index.md) installate, una sezione per estensione (per esempio *Impostazioni del recensore*
e *Impostazioni della query laterale*). Si salvano con lo stesso pulsante **Salva**. La scheda è vuota quando non è installata nessuna estensione con
impostazioni.

![La scheda Extension Settings con le impostazioni del Lore Generator](../images/settings-extensions.png)
