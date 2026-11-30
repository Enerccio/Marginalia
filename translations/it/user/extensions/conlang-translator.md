---
label: Conlang Translator
order: 17
---

# Conlang Translator

Permette ai personaggi della tua storia di parlare una lingua inventata. Tu descrivi la lingua (le sue regole e le sue parole) e il modello
scrive in quella lingua il **discorso diretto** dei personaggi che la parlano, mentre la storia conserva l'inglese che sta dietro.

!!!
Il testo della storia contiene il **conlang**. Tutto ciò che fa leggere la storia a un modello (la generazione successiva, i riassunti,
la scansione dei lorebook, le annotazioni, le altre estensioni) legge l'**inglese** da cui il discorso è stato tradotto, quindi il modello non
deve mai capire la tua lingua per portare avanti la storia. Un clic su un discorso tradotto mostra l'inglese.
!!!

!!!warning Lavori in corso
L'estensione funziona per una persona che usa le schermate descritte qui e, tramite i [comandi](#commands), per un agente. Sul telefono ne è disponibile solo una parte, vedi
[Limiti](#limits).
!!!

<a id="the-idea"></a>

## L'idea

1. Una **lingua** è fatta di due cose: le **regole** (testo, scritto per il modello come un libro di grammatica) e un **lessico** (le parole, scritte
   per lo più dal modello e valutate da te). Le lingue sono conservate nelle tue impostazioni, una volta sola, e può usarle un numero qualsiasi di libri.
2. Un **libro** (o una cartella di libri) sceglie la propria lingua. Una parte viene tradotta **a mano** dal suo menu, **da sola** quando
   è definitiva, oppure **un intervallo alla volta**.
3. Una sola richiesta al modello per ogni parte classifica ogni discorso diretto (è pronunciato nella lingua, o nella lingua comune della
   storia, da questo personaggio, e compreso da chi ascolta?) e traduce i discorsi che vanno tradotti. Una parola che manca alla lingua viene inventata
   secondo le regole, **segnalata con il motivo** e aggiunta al lessico come **nuova**, perché tu possa accettarla, modificarla, bloccarla o scartarla.
4. L'inglese viene conservato (nei dati del libro, come *origine* del discorso) e letto da tutti i modelli. Il conlang è l'originale:
   ciò che vi modifichi a mano rimane, e una parte che hai modificato non viene mai sovrascritta a tua insaputa.
<a id="languages"></a>

## Lingue

Una lingua si modifica in **Settings → Extension Settings → Conlang Translator**, il pannello che elenca le tue lingue.

![Le lingue nelle impostazioni](../../images/plugin-conlang-settings.png)

| Pulsante | |
|---|---|
| **New language** | Una lingua vuota. |
| **Design a language** | Una [procedura guidata](#the-designer) in cui il modello propone ogni parte di una nuova lingua e tu la modifichi e la accetti. |
| **Edit** | L'[editor](#the-editor) della lingua selezionata. |
| **Duplicate** | Una copia indipendente con un nuovo nome, parole comprese. Usala per provare una modifica (una copia è anche l'unico modo per avere una lingua *per un solo libro*: un libro che sceglie una lingua la condivide con tutti gli altri libri che la scelgono). |
| **Compare** | Porta le modifiche di un'altra lingua in quella selezionata, dopo una [revisione](#comparing-and-merging). |
| **Export**, **Import** | Una lingua come documento (JSON): le regole e il lessico, senza i collegamenti a un libro. L'importazione di una lingua di cui hai già il nome propone la revisione delle differenze oppure una nuova lingua. |
| **Delete** | Dopo una domanda di conferma. |

In alto ci sono il **modello e protocollo del progettista**. Sotto l'elenco ci sono le scelte che libri e cartelle **ereditano** da te: la lingua, se una parte viene tradotta automaticamente,
e il modello e protocollo della traduzione. Un libro o una cartella può impostare le proprie, vedi [Scegliere la lingua di un
libro](#choosing-the-language-of-a-book). **Save** nella schermata Settings conserva le modifiche (le parole aggiunte nel frattempo da una traduzione
non vanno perse: una lingua che non hai toccato viene riletta quando la schermata viene salvata).

<a id="the-editor"></a>

### L'editor

L'editor è una finestra con cinque schede; lavora su una copia fino a **Save** e può essere ridimensionata, trascinata e ingrandita al massimo.

| Scheda | |
|---|---|
| **Overview** | Il nome, una descrizione per te, l'opzione **A hyphen is a part of a word** (disattivata: `thal-orun` e `thalorun` sono la stessa parola; attivata, il trattino fa parte della forma), e l'**example book** e l'**example lorebook** che il progettista legge. |
| **Rules** | Le regole divise in **sezioni** (suoni e ortografia, grammatica, formazione delle parole...). Ogni sezione indica **chi la legge**: *the translator* (inviata in ogni richiesta), *only the designer* (la storia della lingua, appunti per creare parole) oppure *nobody* (i tuoi appunti personali). Il plugin non interpreta le regole: sono testo per il modello. |
| **Categories** | Gruppi di parole (*People & Social*, *Nature*, *Particles*...). Il lessico viene mostrato e inviato al modello sotto queste intestazioni. Una categoria **sempre inviata** (particelle, pronomi, numeri) entra in ogni richiesta anche quando il lessico è troppo grande per essere inviato per intero. |
| **Registers** | Gli stili del parlato (*formale*, *dolce*, *volgare*, *arcaico*...) con una nota. Un concetto può avere una forma per ogni registro; il modello sceglie in base a chi parla e a chi si rivolge. |
| **Lexicon** | Le parole, vedi sotto. |

![Le regole di una lingua](../../images/plugin-conlang-rules.png)

<a id="the-lexicon"></a>

### Il lessico

![Il lessico di una lingua](../../images/plugin-conlang-lexicon.png)

La griglia ha una **ricerca** (per parola o significato), filtri per **categoria** e **stato**, e le azioni **Add**, **Edit**, **Accept**,
**Lock**, **Retire**, **Delete** e **Accept all new**. Una parola ha:

- la **forma** (come la scrive la storia), facoltativamente la forma in una **scrittura**, una **categoria** e un **tipo** (radice, composto, particella,
  nome, numero, frase);
- uno o più **significati** (un omofono ne ha diversi, ciascuno con una parte del discorso e una nota) e le **altre forme del concetto**
  (la parola formale, dolce e volgare per la stessa cosa, mostrate e inviate insieme);
- la **motivazione**: perché il modello ha scelto la parola (la regola o le radici). La leggi per giudicare la parola, e viene reinserita nelle richieste successive
  in modo che la prossima invenzione segua la stessa logica;
- un'**origine**: tua, oppure del modello (con la parte per cui è stata inventata, il modello e il momento). Una parola del modello che modifichi diventa tua;
- uno **stato**: **New** (l'ha creata il modello e non l'hai ancora guardata), **Accepted**, **Locked** (il modello può usarla ma non ridefinirla mai) o **Retired**
  (conservata, non proposta al modello: per una parola che è stata sostituita).

Una parola che serve al modello ma che manca nel lessico **non viene mai scartata perché è nuova**: viene aggiunta subito, così la parte successiva dice la stessa cosa nello stesso
modo, e resta in attesa come *New* (una scheda *Words* del libro già aperta la mostra subito). Una traduzione che usa parole non presenti nel lessico e che il modello **non** ha segnalato viene contrassegnata, perché
nessuno può sapere se la parola è un errore.

<a id="names-for-the-name-generator"></a>

### Nomi per il Name generator

La scheda **Names** dell'editor rende la lingua disponibile al [Name generator](name-generator.md): i nomi che produce suonano come la lingua. Aggiungi una **categoria di nomi**
(per esempio *Luoghi* o *Persone*), poi spunta le parole del lessico di cui è composta. La **ricerca** e il **filtro per categoria** restringono l'elenco, **Check all shown** e **Uncheck all shown**
agiscono sulle parole mostrate, e **Preview names** crea 20 nomi dalle parole spuntate in quel momento, prima che tu salvi qualcosa. Il Name generator addestra una catena di Markov sulle parole
spuntate, quindi una categoria ha bisogno di un certo numero di parole (una dozzina o più dà nomi migliori).

Viene conservata solo la tua scelta, non le parole: una parola che modifichi viene letta com'è ora, e una che elimini, o ritiri, viene esclusa quando si creano i nomi. Dopo aver salvato le impostazioni, la
categoria viene proposta nel Name generator (la finestra **Tools** del generatore di lore e dello schema dell'arco, il comando `generate-names`, l'esecuzione di un agente) come *Conlang - lingua - categoria*.
È solo tua: un altro utente dell'installazione vede solo le proprie categorie.

![La scheda Names: una categoria di nomi, le parole di cui è composta e venti nomi ricavati da esse](../../images/plugin-conlang-names.png)

<a id="the-designer"></a>

### Il progettista

Il menu **Design with AI** dell'editor chiede aiuto al modello, sempre con la lingua **così com'è** (le sue regole, i registri, le categorie, il lessico e l'example lorebook), e
sempre sotto forma di **proposta**: nulla viene scritto prima che tu l'abbia rivisto.

![Il menu del progettista](../../images/plugin-conlang-designer-menu.png)

| Azione | |
|---|---|
| **Generate words...** | Parole per una categoria, nel numero che indichi, con una nota ("la cucina di un accampamento d'assedio"). |
| **Add a section with AI...** | Una nuova sezione delle regole per ciò che a queste manca (numeri, colori, formule di cortesia) e le parole che le servono. |
| **Rewrite a section...** | Il modello riscrive una sezione come richiedi. Il modello restituisce l'**intera sezione**, quindi una sezione molto lunga è lenta e costosa: tieni le sezioni brevi, un argomento ciascuna. |
| **Review the language** | Un elenco di contraddizioni, lacune e parole che violano il sistema dei suoni, ciascuna con una sezione e una correzione. Non viene modificato nulla. |
| **Ask the designer...** | Una conversazione; una risposta con parole o sezioni può essere rivista come modifiche. |

**Design a language** nel pannello è una procedura guidata in sette passaggi (le indicazioni di partenza, i suoni, la scrittura, la grammatica, la formazione delle parole, le prime parole per categoria e una prova con
delle frasi). Ogni passaggio è una sezione che il modello propone e che tu modifichi, affini con una nota e accetti; la lingua esiste solo nella finestra fino a **Finish**.

![La procedura guidata che progetta una lingua](../../images/plugin-conlang-wizard.png)

<a id="comparing-and-merging"></a>

### Confrontare e unire

**Compare** (e l'importazione di una lingua che hai già) apre una finestra con le differenze tra due lingue, ciascuna su una riga con una casella di spunta: ciò che è stato aggiunto,
modificato, eliminato o spostato tra i campi della lingua, le regole, le categorie, i registri, le parole e le categorie di nomi. Una modifica che le due parti hanno fatto in modo diverso è un **conflitto**:
il tuo valore viene mantenuto finché non scegli il loro o ne scrivi uno tu. Ciò che selezioni viene scritto nella lingua sullo schermo e memorizzato quando salvi la schermata Settings. La
stessa finestra mostra le proposte del progettista.

![La revisione delle differenze tra due lingue](../../images/plugin-conlang-review.png)
<a id="choosing-the-language-of-a-book"></a>

## Scegliere la lingua di un libro

La scheda **Prompts** della finestra del libro, sotto *Extension Settings*, contiene i campi dell'estensione; la finestra della cartella ha gli stessi. Un campo vuoto significa *eredita*: valgono la cartella
superiore e poi le impostazioni del tuo utente.

![I campi di un libro](../../images/plugin-conlang-book.png)

| Campo | |
|---|---|
| **Language of the speech** | La lingua in cui viene tradotto il libro. Vuoto: il libro non viene tradotto. |
| **Translate a new part by itself** | Una parte viene tradotta quando è definitiva: dopo una generazione, dopo l'annotazione e la riscrittura automatiche se il libro le prevede, come passaggio di [ciò che segue la parte](../books/story-editor.md#what-follows-a-generated-part) (il pannello delle esecuzioni lo mostra, e il suo **Stop** lo interrompe). |
| **Model of the translation**, **Protocol of the translation** | Vuoto: il modello e il protocollo del libro, altrimenti i tuoi valori predefiniti. |
| **Readers of the published book see** | Ciò che mostra il [visualizzatore](#the-viewer). |

<a id="the-conlang-tab-of-the-book"></a>

## La scheda Conlang del libro

La finestra della storia ha una scheda **Conlang** (nello stesso riquadro dei capitoli e del lorebook; puoi trascinarla dove preferisci) per la lingua di *questo* libro. Ha a sua volta quattro
schede, e **Refresh** rilegge la lingua dopo che l'hai modificata nella finestra del libro. Un libro con [più di una lingua](#more-than-one-language-in-a-book) ha accanto a **Refresh**
un campo che sceglie a quale di esse si riferiscono le schede *Words*, *Speakers* e *Quick translate*.

### Words

Il lessico della lingua del libro, con la ricerca, i filtri e le azioni dell'[editor](#the-lexicon): puoi cercare una parola mentre scrivi, modificarla, accettare le parole che il
modello ha inventato, bloccarne o ritirarne una. La modifica viene salvata subito nella tua libreria (le parole aggiunte nel frattempo da una traduzione non vanno perse).

### Speakers

Chi parla la lingua **in questo libro**. I parlanti appartengono al libro, non alla lingua: la stessa lingua è parlata da altre persone in un'altra storia, perciò una lingua
che duplichi, esporti o confronti non porta con sé alcun personaggio.

Per impostazione predefinita **tutti parlano la lingua tranne i personaggi elencati** (oppure, al contrario, solo quelli elencati). È soltanto il valore di partenza: il
testo ha la precedenza («disse nella lingua comune», «la guardia non capì una parola») e il modello decide per ogni battuta. Per ciascun personaggio
puoi annotare il **genere** (una lingua che marca il genere lo sbaglia quando la parte dice solo «her») e la **voce** («formale, secca, rozza»), che
il modello abbina ai registri della lingua. Le modifiche vengono salvate subito nel libro.

Ogni personaggio può avere anche un livello di **comprensione**: *understands nothing*, *knows a few words*, *follows most of it* o *follows everything*. Se lo lasci vuoto (o scegli *follows everything*), ai
modelli non viene detto nulla. Usalo per le persone che sentono la lingua senza parlarla: *Tomáš: understands nothing*, *Gli altri abitanti del villaggio: follows most of it* (il nome è solo testo, quindi va bene anche un gruppo). I livelli sono
**fissi per l'intero libro** e vengono passati ai modelli come informazione; che cosa ne faccia un personaggio dipende dal modello, e puoi sempre aggiungere altro nelle istruzioni («Tomáš non capisce quello che dicono»).
Arrivano ai modelli in due modi: il **modello della storia** riceve un breve messaggio con i livelli (inserito nel prompt come la Author's Note; la casella sopra l'elenco lo disattiva e il numero indica a quanti
messaggi dalla fine va collocato), e il modello che **rivede una parte** (*Annotate with AI*) li riceve come sezione dei fatti, così può segnalare un personaggio che reagisce a parole che non può capire. Se preferisci
posizionare il testo da te, disattiva l'inserimento e usa la [macro](../templates/macros.md#commands) {%{`{{command::conlang-understanding}}`}%} in un template; accetta un elenco facoltativo di personaggi da mantenere.

![La scheda Conlang: i parlanti e due personaggi che non seguono la lingua](../../images/plugin-conlang-tab.png)

### Languages

Le altre lingue del libro, oltre a quella indicata nel suo campo **Language of the speech**: vedi [Più di una lingua in un libro](#more-than-one-language-in-a-book).

### Quick translate

Scrivi un testo in inglese (una frase, un nome, una battuta che non hai ancora scritto), se vuoi indica chi lo dice e a chi, e premi **Translate**: il modello lo traduce nella
lingua del libro tenendo conto delle regole, dei registri e del lessico, oltre che delle note sui personaggi nominati nel testo. Nella storia non viene scritto nulla. Il risultato comprende la
traduzione, una nota sulle scelte fatte e le **parole che sono servite alla traduzione** e che mancavano nel lessico, ciascuna con il significato e il motivo; seleziona quelle che vuoi e premi **Import the selected words**:
entrano nel lessico come *new*, proprio come le parole di una parte tradotta. Le parole della traduzione che non sono nel lessico e non sono state segnalate vengono elencate come avvertimento.

<a id="more-than-one-language-in-a-book"></a>

## Più di una lingua in un libro

Un'epopea può avere un idioma per gli elfi, un altro per i nani e un terzo per gli orchi. Un libro indica **per prima una lingua** (il campo visto sopra, che può essere fornito anche da una cartella o dalle tue impostazioni),
e la scheda **Languages** della scheda **Conlang** permette di aggiungere **altre lingue** dalla tua libreria, una alla volta, e di toglierle.

- **Ogni lingua ha i propri parlanti.** La scheda *Speakers* riguarda la lingua scelta nel campo in alto. La prima lingua è parlata da tutti tranne i personaggi che elenchi, come prima;
  **una lingua che aggiungi parte come «la parlano solo i personaggi elencati», senza nessuno in elenco**, quindi non viene richiesta per nulla finché non indichi chi la parla. Inserisci un personaggio tra le eccezioni della prima
  lingua quando la sua lingua è un'altra, altrimenti la prima lingua viene richiesta anche per le sue battute (una battuta rivendicata da due lingue resta a quella richiesta per prima). Un personaggio può parlare più di una lingua
  (inseriscilo in entrambe; il testo della parte dice al modello in quale delle due è una battuta).
- **Una richiesta per ogni lingua.** Una richiesta contiene le regole e il lessico di una sola lingua, e solo le battute di chi la parla; una parte con battute in due lingue richiede due richieste, una dopo
  l'altra. La seconda legge la parte con l'inglese delle battute della prima e lascia tradotte quelle battute. Se il personaggio del punto di vista e i personaggi presenti in una parte non rientrano tutti tra i parlanti di una
  lingua, quella lingua non viene richiesta per la parte (per una parte che non nomina alcun personaggio vengono richieste tutte le lingue che hanno parlanti).
- **Un passaggio conosce la propria lingua.** Il popover, l'esportazione e il visualizzatore funzionano come prima; rifare **Translate dialogs (constructed language)** per una lingua non tocca le battute delle altre, e **Put the English back**
  può valere per una lingua o per tutte.
- **I menu chiedono quale lingua** quando il libro ne ha più di una: il menu di una parte (*Translate dialogs (constructed language)*: una delle lingue oppure *All languages*) e il clic destro su una frase selezionata (una sola lingua).
  **Translate parts (constructed language)** ha un campo *Language* (per impostazione predefinita tutte le lingue); *the parts that are not translated* significa «non tradotte in quella lingua».
- **L'esecuzione automatica** traduce una parte nuova in tutte le lingue i cui parlanti potrebbero esservi presenti.
<a id="translating"></a>

## Tradurre

- **A mano:** il menu di una parte ha il sottomenu **Translate** (c'è anche nel clic destro sul testo), e al suo interno **Translate dialogs (constructed language)** (queste voci e **Translate parts** compaiono solo in un libro che ha una lingua di questo plugin). Una parte già tradotta viene tradotta di nuovo **dal suo inglese**, quindi è anche il modo per ritradurre una
  parte dopo che le regole o il lessico sono cambiati. Un libro con più di una lingua chiede prima [quale](#more-than-one-language-in-a-book).
- **Da sé:** con **Translate a new part by itself**, una parte generata viene tradotta non appena è definitiva. Un *regenerate* di una parte le dà un nuovo inglese e rimuove la vecchia traduzione.
- **Battute che il modello ha saltato:** a volte una traduzione lascia una battuta in inglese. **Translate → Translate missing dialogs (constructed language)** nel menu di una parte traduce solo le battute ancora in inglese e lascia com'erano quelle tradotte; con del testo selezionato, il clic destro **Translate → Translate missing dialogs in selection (constructed language)** lo fa per le battute toccate dalla selezione. Al modello viene inviata la parte così com'è, con le battute tradotte al suo interno, e gli si chiedono solo le battute ancora in inglese, quindi l'operazione costa meno di una traduzione dell'intera parte. Vengono scritte soltanto battute, quindi non è un modo per tradurre una frase che il modello non riconosce come battuta: per quello usa *Translate selected text*.
- **Una frase scritta da te:** selezionala nel testo di una parte, fai clic destro e scegli **Translate → Translate selected text (constructed language)**. Il modello traduce il testo selezionato
  (spazi e una coppia di virgolette che lo racchiudono vengono esclusi) tenendo conto della lingua, delle note sui personaggi e della storia che lo circonda; il testo viene sostituito dalla traduzione e
  l'inglese viene conservato come originale della battuta, così un clic su di essa mostra l'inglese come per qualsiasi battuta tradotta. Le parole che il modello ha dovuto inventare vengono aggiunte al lessico come
  *new*, come per una parte tradotta. Una selezione che contiene una battuta tradotta viene rifiutata (prima ripristina l'inglese), e lo stesso vale per una selezione fatta in una parte che nel frattempo è cambiata.
- **Un intervallo:** **Translate parts (constructed language)** nel menu degli strumenti della storia apre una finestra che resta aperta accanto alla storia.

  ![Traduzione delle parti](../../images/plugin-conlang-range.png)

  Scegli **From part** e **To part** (parti con testo, contate a partire da 1 come nell'esportazione) e che cosa fare: *Translate the parts that are not translated*, *Translate the translated
  parts again* (dopo che le regole o il lessico sono cambiati) oppure *Put the English back*, previa conferma. La finestra indica quante parti contiene l'intervallo e su quante agisce la scelta,
  mostra *Part n of m* e un pulsante **Stop** che ha effetto dopo la parte in lavorazione (una richiesta al modello già avviata non si può ritirare). Una parte che fallisce viene
  conteggiata e l'operazione prosegue; la mancanza di una lingua o di un modello la interrompe. La storia viene ridisegnata al termine dell'operazione. Una parte che modifichi mentre l'operazione è in corso fa fallire solo quella parte, non l'intera operazione.

Una traduzione viene salvata come qualsiasi modifica del testo: la cronologia della parte riceve una versione, la parte **non viene contrassegnata come modificata** e l'inglese viene conservato. **Una battuta che hai cambiato a mano
viene lasciata com'è** quando la parte viene tradotta di nuovo o riportata all'inglese, perché contiene le tue parole.

!!!
Una traduzione richiede il tempo che il modello impiega per la parte: minuti, con un modello locale che ragiona. L'estensione chiede al modello di ragionare (la traduzione di genere, numero e
registro riesce molto meglio così), quindi concedi al modello un limite di output generoso.
!!!

<a id="what-the-reader-sees"></a>

## Che cosa vede il lettore

<a id="in-the-story"></a>

### Nella storia

Una battuta tradotta ha una **linea punteggiata**. Un clic su di essa mostra l'inglese in un popover: chi l'ha pronunciata, e *(not understood by the listener)* quando chi ascolta non capisce la
lingua; una nota rossa avvisa che hai modificato il testo in conlang dopo la traduzione, quindi l'inglese potrebbe non corrispondere a ciò che il testo dice ora.

**Edit the source** (un pulsante nel popover, presente solo nelle tue viste; i lettori di un libro pubblicato non ce l'hanno) apre una piccola finestra con la traduzione così come compare nella storia e l'inglese
che leggono i modelli. Usalo quando un madrelingua ha corretto la traduzione a mano e l'inglese ora dice un'altra cosa, o quando il modello ha sbagliato l'inglese. Il salvataggio assegna alla battuta il nuovo
inglese, considera la traduzione così com'è ora quella a cui l'inglese si riferisce (la nota rossa scompare) e da quel momento i modelli leggono il nuovo inglese al suo posto. Il testo della parte non viene
cambiato, ed eseguire di nuovo *Translate dialogs (constructed language)* sostituisce entrambi. `conlang-edit-source` fa lo stesso dalla riga di comando.

![La finestra che modifica l'originale di una battuta](../../images/plugin-conlang-source.png)

**Search and replace in the sources** (il pulsante con le frecce in cima alla scheda Conlang) apre la finestra di ricerca e sostituzione dell'applicazione sugli originali inglesi delle battute tradotte del
ramo attivo (testo semplice o espressione regolare, con o senza distinzione tra maiuscole e minuscole; la tabella elenca le battute che hanno una corrispondenza, per parte e numero di battuta). Usalo per un nome scritto in due modi diversi nell'inglese.
Cambiano solo gli originali; per cambiare le parole della traduzione stessa usa la ricerca e sostituzione del libro. Una battuta il cui originale è cambiato dopo la ricerca viene lasciata com'è e conteggiata.

![Ricerca e sostituzione negli originali inglesi delle battute](../../images/plugin-conlang-search-replace.png)

![L'inglese dietro una battuta tradotta](../../images/plugin-conlang-story.png)

<a id="the-viewer"></a>

### Il visualizzatore

Il visualizzatore di un [libro pubblicato](../books/publishing.md) mostra la battuta tradotta nel modo richiesto dal libro, tramite il campo **Readers of the published book see** (una scelta del libro o delle sue cartelle; le tue impostazioni predefinite non
decidono mai che cosa vede un lettore):

| | |
|---|---|
| **The conlang, the English on a click** | L'impostazione predefinita. Un clic (un tocco sul telefono) apre il popover con l'inglese. |
| **The conlang only** | L'inglese non viene mai inviato al browser del lettore. |
| **The English only** | Il libro come se non fosse mai stato tradotto. |

Nella modalità con clic la pagina contiene solo la conlang; l'inglese di una battuta viene richiesto al server quando il lettore ci fa clic.

![L'inglese dietro una battuta tradotta, nel visualizzatore](../../images/plugin-conlang-viewer.png)

<a id="exporting"></a>

## Esportare

Quando il libro ha battute tradotte, la finestra di dialogo di [esportazione](../books/export.md) ha il campo **Translated speech**:

![La finestra di esportazione](../../images/plugin-conlang-export.png)

| | |
|---|---|
| **The conlang, as it is** | L'impostazione predefinita: il testo così com'è salvato. |
| **The English only** | La battuta viene sostituita dal suo inglese. |
| **The conlang, the English in footnotes** | Ogni battuta tradotta riceve una nota a piè di pagina con l'inglese (e chi parla). |
| **The English, the conlang in footnotes** | Il contrario. |

Le note a piè di pagina sono le [note a piè di pagina dell'esportazione](../books/export.md#footnotes): note collegate in HTML ed EPUB, note di chiusura dopo ogni parte nel testo semplice, vere note a piè di pagina in fondo alla pagina in Word e PDF. Una battuta che hai modificato dopo che
è stata tradotta resta com'è e non ha alcuna nota. Un'esportazione non cambia mai il testo salvato del libro.
<a id="commands"></a>

## Comandi

Tutto ciò che si fa dalle schermate è anche un comando, per la [riga di comando](../commands/index.md) e per gli [agenti](../agents.md): un agente può creare una lingua, farla crescere, tradurre un libro e controllare il risultato senza
che una persona intervenga nelle finestre di dialogo. Una lingua si indica con il suo **nome** (maiuscole e minuscole non contano) o con il suo id; una sezione delle regole con il titolo o con il numero in `conlang-list-rules`; una categoria con il nome o il numero; una parola con la sua
forma (l'id di `conlang-list-words` serve solo a distinguere gli omofoni); una parte come negli altri comandi dell'applicazione, con il suo identificativo breve o con la sua posizione sul ramo attivo (la prima parte è 1). La riga di comando accetta tutti
gli argomenti di un comando; un agente può omettere quelli facoltativi.

| Comando | |
|---|---|
| `conlang-list`, `conlang-get`, `conlang-create`, `conlang-duplicate`, `conlang-update`, `conlang-delete`, `conlang-export`, `conlang-import`, `conlang-set-references` | La libreria. `conlang-delete` chiede conferma e non è disponibile per un agente. |
| `conlang-list-name-categories`, `conlang-add-name-category`, `conlang-update-name-category`, `conlang-delete-name-category`, `conlang-preview-names` | Le categorie di nomi per il [generatore di nomi](name-generator.md) (la scheda **Names**). L'aggiunta e l'aggiornamento accettano le parole del lessico (separate da `;`) o un'intera categoria del lessico; l'eliminazione chiede conferma all'utente; l'anteprima richiede il Name generator. I comandi `list-name-categories` e `generate-names` del generatore stesso elencano e creano i nomi. |
| `conlang-set-book-language` | La lingua del libro aperto (il campo **Language of the speech** nelle sue *Extension Settings*). |
| `conlang-add-book-language`, `conlang-remove-book-language` | Le altre lingue del libro aperto. La rimozione chiede conferma all'utente e non è disponibile per un agente. |
| `conlang-list-rules`, `conlang-get-rules`, `conlang-add-rules`, `conlang-update-rules`, `conlang-delete-rules`, `conlang-move-rules` | Le sezioni delle regole. |
| `conlang-list-categories`, `conlang-add-category`, `conlang-update-category`, `conlang-move-category`, `conlang-delete-category` | Le categorie delle parole. |
| `conlang-list-registers`, `conlang-add-register`, `conlang-update-register`, `conlang-delete-register` | I registri. |
| `conlang-list-words` | Il lessico, suddiviso in pagine, con filtri: categoria, stato (*new*, accettata, bloccata, ritirata) e un testo. |
| `conlang-get-word`, `conlang-add-word`, `conlang-update-word`, `conlang-delete-word` | Una parola. Una parola che un agente aggiunge o modifica è attribuita al modello ed è **new**; una parola bloccata non può essere modificata né eliminata. |
| `conlang-lock-word`, `conlang-unlock-word`, `conlang-retire-word`, `conlang-restore-word`, `conlang-accept-words` | Lo stato delle parole. |
| `conlang-check-lexicon` | Significati ripetuti, parole senza categoria, composti con parti che non sono nel lessico e gli omofoni (a titolo informativo). Nessun modello. |
| `conlang-status` | La lingua del libro e quali parti sono tradotte. |
| `conlang-translate-part`, `conlang-translate-range`, `conlang-translate-sentence`, `conlang-translate-text`, `conlang-revert-to-source` | La traduzione: una parte (`missingOnly` traduce solo le battute ancora in inglese, `within` cita un passo per limitare l'operazione a quello), un intervallo (`mode` *new* o *again*), una singola frase di una parte, un testo che viene soltanto restituito e il ritorno all'inglese. Un intervallo chiede conferma all'utente per *again*; lo stesso fa il ritorno all'inglese. Con il parametro facoltativo `language` riguardano una sola lingua del libro (per impostazione predefinita tutte, la prima nel caso di una frase o di un testo). |
| `conlang-edit-source` | Imposta l'originale inglese di una battuta tradotta (`part`, `speech` con la numerazione di `conlang-list-passages`, `source`); la traduzione così com'è ora viene considerata quella che gli corrisponde. Sostituisce il vecchio originale. |
| `conlang-check-translation`, `conlang-get-source`, `conlang-list-passages` | La lettura: le parole di una battuta tradotta che il lessico non ha, il testo di una parte come lo leggono i modelli (l'inglese) e le battute tradotte di una parte con il loro inglese. |
| `conlang-speakers`, `conlang-set-speakers-mode`, `conlang-set-speaker`, `conlang-remove-speaker` | Chi parla la lingua nel libro aperto (`language` indica una delle lingue del libro, per impostazione predefinita la prima); `conlang-set-speaker` imposta anche il livello di `understands`. |
| `conlang-set-understanding-prompt` | Se i livelli di comprensione vengono inseriti automaticamente nel prompt della storia, e a quanti messaggi dalla fine. |
| `conlang-design-words`, `conlang-design-rules`, `conlang-rewrite-rules`, `conlang-design-stage`, `conlang-ask-designer`, `conlang-try-sentences` | Il designer. Con `ask true` un comando restituisce la proposta come elenco numerato di modifiche e la tiene in sospeso; non viene cambiato nulla. |
| `conlang-review` | La revisione della lingua da parte del designer: solo osservazioni. |
| `conlang-apply-changes` | Applica le modifiche in sospeso, tutte o quelle dei numeri indicati (equivale ad **Apply** nella revisione). |
| `conlang-pending-changes`, `conlang-take-pending-changes`, `conlang-discard-pending-changes` | Ciò che l'esecuzione di un agente ha lasciato nel libro, vedi [più avanti](#agent-runs). |
| `conlang-understanding` | Chi non capisce quale lingua, in forma di testo, per la macro {%{`{{command::conlang-understanding::<characters>}}`}%} (i personaggi sono facoltativi). |
| `conlang-lexicon`, `conlang-rules` | Il lessico e le regole inviati da una richiesta di traduzione, in forma di testo, per le [macro](../templates/macros.md#commands) {%{`{{command::conlang-lexicon::<language>}}`}%} e {%{`{{command::conlang-rules::<language>}}`}%}. |

<a id="agent-runs"></a>

### Esecuzioni degli agenti

Un agente lavora su una **copia del libro**, e le lingue non fanno parte del libro, quindi un agente non può modificare la tua libreria a tua insaputa. La prima volta che un'esecuzione **modifica** una lingua (una parola, una regola o le parole
che una traduzione inventa), quella lingua viene copiata nella copia del libro, insieme alla versione da cui è stata copiata; da quel momento l'esecuzione legge e scrive la propria copia. Un'esecuzione che si limita a leggere, o che traduce soltanto con le
parole che ha, non copia mai nulla. La copia va ovunque vada la copia del libro: i checkpoint e il loro ripristino, la revisione dell'esecuzione e la sua eliminazione.

Quando **applichi** il risultato dell'esecuzione, la lingua arriva nel libro, **non nella tua libreria**. La scheda **Conlang** del libro mostra allora *An agent run changed the language ...* con **Review** e **Drop**.
Review confronta tre versioni, cioè la lingua al momento in cui l'esecuzione l'ha copiata, la versione dell'esecuzione e la tua libreria com'è ora: così ciò che nel frattempo hai modificato nella libreria viene conservato, e ciò che avete modificato entrambi è un conflitto che
spetta a te risolvere. Lo stesso si fa con i comandi: `conlang-pending-changes` elenca le modifiche numerate e `conlang-take-pending-changes` le accoglie (ti chiede conferma). Una lingua creata dall'esecuzione viene aggiunta per intero dopo la tua conferma.

L'esecuzione legge la libreria finché non modifica per la prima volta una lingua, e da lì in poi la propria copia: ciò che cambi in una lingua mentre l'esecuzione è al lavoro non viene visto dall'esecuzione, ma non va nemmeno perso.

<a id="limits"></a>

## Limiti

- **La qualità dipende dal modello.** L'estensione controlla ciò che può verificare senza costi (che la battuta citata sia nella parte, la lingua, le parole rispetto al lessico e alle sue regole per
  composti e affissi) e segnala il resto; non controlla la grammatica. Prova una lingua su alcune parti prima di una lunga esecuzione, e usa **Review the language** del designer quando un errore si ripete.
- **Una lingua è condivisa dai libri che la usano.** Una parola che modifichi, o una parola che una traduzione aggiunge, cambia la lingua per tutti i libri della serie. È voluto (un unico mondo), e
  **Duplicate** è il modo per tenere separata una lingua.
- **Le modifiche di un agente alle lingue restano in attesa nel libro.** Sei tu ad accoglierle nella libreria, dopo che l'esecuzione è stata applicata; una lingua non viene bloccata mentre un'esecuzione è al lavoro.
- **I comandi non sostituiscono una parola nella storia** e una nuova traduzione non può conservare le traduzioni il cui inglese non è cambiato (ogni parte dell'intervallo viene richiesta di nuovo).
- **Un telefono** ha il pannello, l'editor, la revisione e la procedura guidata, ma la griglia del lessico scorre in orizzontale; il tocco su una battuta nel visualizzatore funziona; il lato della storia (il menu di una parte, la finestra dell'intervallo, il clic nella storia) non è stato provato su telefono.
