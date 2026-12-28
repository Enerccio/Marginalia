---
label: Voci e attivazione
order: 90
---

# Voci e attivazione

<a id="the-entry-list"></a>

## L'elenco delle voci

Ogni riga dell'editor del lorebook è una voce:

| Colonna | |
|---|---|
| casella di controllo | **Attivata**. Le voci disattivate non vengono mai usate. |
| **Nome della voce** | Il nome che dai alla voce. Non viene inviato al modello. |
| **Ordine** | Posizione della voce nel prompt, vedi [Ordine e inserimento](#order-and-insertion). Le nuove voci ricevono `100`. |
| **Tag** | Tag che attivano la voce, vedi [Tag](#tags). |
| ⌄ | Mostra i dettagli della voce. |
| espandi | Apre la voce nell'[editor a schermo intero](lorebooks.md#editing-in-full-screen) (desktop). |
| cestino | Elimina la voce (dopo conferma). |

**Aggiungi voce** nella barra degli strumenti aggiunge una voce con ordine `100`. Le modifiche vengono salvate mentre scrivi.

<a id="searching-and-deleting-many-entries"></a>

### Cercare ed eliminare molte voci

La casella con la lente accanto ai pulsanti mostra solo le voci che hanno il testo nel nome, nel contenuto, nella nota o nel
filtro (le maiuscole non contano); svuotala per vederle di nuovo tutte. Cerca solo tra le voci del lorebook selezionato,
non nei sotto-lorebook. Nel layout per telefono la casella si trova sopra l'elenco.

Accanto alla casella ci sono altre due caselle che restringono l'elenco. **Tag** mostra le voci che hanno quel tag (elenca i tag
che ha almeno una voce del lorebook; i tag *negativi* non vengono considerati). **Stato** mostra **Tutte**, **Attivata**,
**Disattivata** oppure **Costante (senza chiavi)**: le voci che sono attivate e non hanno filtro, quindi vengono usate per ogni parte.
La ricerca, il tag e lo stato si combinano: una voce deve soddisfarli tutti. Il layout per telefono ha le due caselle sotto la
casella di ricerca.

La colonna delle caselle di controllo a sinistra seleziona le voci (quella nell'intestazione seleziona tutte quelle mostrate, quindi
con una ricerca e poi la casella dell'intestazione si selezionano le voci trovate). Quando qualcosa è selezionato, nella barra degli strumenti compare **Elimina i selezionati**
con il numero delle voci; chiede conferma una sola volta e poi le sposta nel [cestino](../trash.md). Anche la [modifica di massa](lorebooks.md#mass-edit) ha un
pulsante **Elimina le spuntate**. Sul telefono, il menu **⋮** delle voci contiene **Select entries**: davanti alle voci compaiono
le caselle di controllo e compare **Elimina i selezionati** con il numero di quelle spuntate (anche qui ogni voce ha il proprio pulsante **Delete
entry**).


<a id="search-and-replace"></a>

## Cerca e sostituisci

**Cerca e sostituisci** (a destra di **Aggiungi voce**) cambia una parola, un nome o una frase nel nome, nel testo e nel commento di
tutte le voci del lorebook in una sola volta. Funziona come la [ricerca e sostituzione della storia](../books/story-editor.md#search-and-replace),
senza le opzioni per i riassunti e i rami: **Cerca** elenca le voci con corrispondenze (la tabella mostra i loro nomi) e
le corrispondenze al loro interno così come sono e come saranno, **Sostituisci** modifica le voci. Ha le opzioni **Cerca con regex** (vedi [Espressioni regolari](../regular-expressions.md)) e **Distingui maiuscole e minuscole** (attiva per impostazione predefinita; bloccata mentre la regex è attiva, la quale
può usare `(?i)` per ignorare le maiuscole). Vengono cercate anche le voci disattivate. Sul telefono il pulsante (un'icona accanto alla
casella *Attivata*) apre la stessa finestra nel layout per telefono.

![La finestra Cerca e sostituisci di un lorebook, con le corrispondenze di una voce aperte](../../images/lorebook-search-replace.png)

La riga di comando dell'editor della storia ha `/search-replace-lore-entries` per il lorebook del libro aperto, vedi
[Comandi](../commands/index.md#commands-that-come-with-marginalia).

<a id="entry-details"></a>

## Dettagli della voce

Il pulsante ⌄ apre i dettagli:

![Una voce con i suoi dettagli](../../images/lorebook-entry.png)

| Campo | |
|---|---|
| **Contenuto** | Il testo che entra nel prompt. Un [template](#templates-in-entries): può usare variabili e macro. Può essere diviso in [sezioni](#sections). |
| **Versione breve** | Poche righe che il modello riceve al posto del contenuto finché non ha bisogno dell'intera voce, vedi [Versioni brevi](#short-versions). |
| **Modalità di filtro** | **Parole chiave (qualsiasi)**, **Parole chiave (tutte)**, **Testo** o **Regex**: come viene confrontato *Testo/pattern di filtro*. |
| **Testo/pattern di filtro** | Il filtro, vedi [Filtri](#filters). Vuoto significa nessun filtro. |
| **Modalità di inserimento** | **Nel blocco del lore** o **Prima del prompt utente**, vedi [Ordine e inserimento](#order-and-insertion). |
| **Classificazione dei contenuti** | **Generale**, **Per adulti** o **Esplicito**: quanto è esplicita l'intera voce. Un modello il cui limite è più basso non riceve mai la voce, vedi [Classificazione di voci e sezioni](lorebooks.md#ratings-of-entries-and-sections). |
| **Activation Context** | Dove viene cercato il filtro: **Istruzioni** (la richiesta per la parte, l'impostazione predefinita) oppure **Istruzioni e parti della storia**, vedi [Cercare nella storia](#looking-into-the-story). |
| **Parti** | Con *Istruzioni e parti della storia*: quante delle parti più recenti della storia vengono cercate insieme alla richiesta, almeno 1. |
| **Dal messaggio** | La voce viene usata solo a partire dalla parte con questo numero, vedi [Limitare una voce ad alcune parti](#limiting-an-entry-to-some-parts). Vuoto: dall'inizio. |
| **Al messaggio** | La voce viene usata solo fino alla parte con questo numero. Vuoto: fino alla fine. |
| **Condizione** | Un template che deve dare un valore vero perché la voce venga usata, vedi [Una condizione per una voce](#a-condition-for-an-entry). Vuoto: nessuna condizione. |
| **Tag negativi (esclusione)** | Tag che disattivano la voce, vedi [Tag](#tags). |
| **Cerca anche nei riassunti** | Se spuntata, il filtro viene cercato anche nei [riassunti](../books/summaries.md) della storia fin qui, quelli che la richiesta successiva invierebbe (un riassunto che non corrisponde più alla sua storia viene escluso). Richiede un filtro. |
| **Non cercare nel suo contenuto altre voci** | Se spuntata, le parole nel contenuto di questa voce non richiamano mai altre voci, vedi [Voci richiamate da altre voci](#entries-brought-in-by-other-entries). |
| **Solo tramite altre voci** | Se spuntata, la voce non viene mai usata a causa della richiesta o della storia stessa; solo quando il suo filtro viene trovato nel contenuto di un'altra voce che è stata usata, vedi [Voci richiamate da altre voci](#entries-brought-in-by-other-entries). |
| **Nota** | Le tue note. Non vengono inviate al modello. Le voci importate da SillyTavern elencano le impostazioni che non è stato possibile importare qui. |

Scrivi il contenuto come vuoi che lo legga il modello: una descrizione breve e concreta funziona meglio:

> **Captain Varro** - commander of the harbor watch of Ostra, fifties, scarred left hand. Loyal to the Duke, distrusts
> the mages' guild. Speaks in short, clipped sentences.

<a id="sections"></a>

## Sezioni

Il contenuto di una voce può essere diviso in **sezioni** con un nome, ciascuna con la propria classificazione dei contenuti, per esempio *Unnamed*
(la descrizione generale) e *Intimate* (classificata Esplicito). Un modello riceve le sezioni che il suo
[limite di classificazione dei contenuti](lorebooks.md#ratings-of-entries-and-sections) consente, una dopo l'altra nel loro ordine, separate da una riga
vuota; il filtro della voce e tutto il resto operano sul testo delle sezioni che il modello riceve.

- **Aggiungi sezione** sopra il contenuto divide il contenuto: il testo che avevi diventa la sezione *Unnamed* e la nuova
  sezione viene aperta.
- Con le sezioni, sopra il contenuto c'è una scheda per ciascuna: fai clic su una per modificarne il testo. Accanto alle schede ci sono il nome, la
  **Classificazione dei contenuti** (vuoto: la classificazione della voce), i pulsanti per spostarla prima o dopo e per eliminarla.
- Senza sezioni una voce ha una sola sezione senza nome, il suo contenuto; elimina le sezioni fino a ridurle a una e la voce torna
  semplice.

Le sezioni e la classificazione della voce si modificano nei dettagli della voce nell'elenco, nell'
[editor a schermo intero](lorebooks.md#editing-in-full-screen) e nella piccola finestra di modifica della
[scheda Lorebook dell'editor della storia](../books/story-editor.md), che mostra anche ogni sezione con il suo nome e la sua classificazione.

![I dettagli di una voce con due sezioni: la seconda, Diary, classificata Per adulti, è aperta](../../images/lorebook-entry-inline-sections.png)

![Una voce con una seconda sezione, classificata Per adulti, nella finestra di modifica dell'editor della storia](../../images/lorebook-entry-sections.png)
<a id="short-versions"></a>

## Versioni brevi

Un filtro fa risparmiare token escludendo una voce, ma così il modello non sa nemmeno che quel personaggio o quel luogo esista.
Con una **versione breve** lo sa sempre: riceve poche righe al posto della voce e apre da solo la voce completa quando
la parte che sta per scrivere ne ha bisogno.

Spunta **Versione breve** sotto il contenuto e scrivi da una a tre frasi: chi o che cosa è, che cosa non va sbagliato
(se un personaggio è vivo, chi è per gli altri) e che cosa contiene la voce completa. Per esempio:

> Mara Venn, 41 anni, pilota del porto di Saltmere, sorella di Osric. Viva. La voce completa contiene il suo aspetto, il suo modo di parlare e il suo segreto.

- **Scrivi con il modello** prepara una bozza del testo a partire dal contenuto, con un modello a tua scelta. Leggila, modificala, poi premi **Use this
  text**. Le sezioni valutate sopra la voce non vengono lette per questo scopo, perché chi riceve la voce riceve la versione breve.
- **Quando il filtro corrisponde** indica che cosa viene inviato in quel caso: **Invia la voce completa** (l'impostazione predefinita) oppure **Invia la versione breve**.
- Sotto il testo vedi quanti token occupa la versione breve e quanti il contenuto.
- Se in seguito modifichi il contenuto, una nota segnala che la voce è cambiata dopo la scrittura della versione breve. Riscrivila oppure
  premi **Va ancora bene**.

![La versione breve di una voce il cui contenuto è stato modificato in seguito](../../images/lorebook-short-version.png)

![Una versione breve scritta dal modello](../../images/lorebook-short-version-dialog.png)

Che cosa riceve il prompt di una parte da una voce con una versione breve:

| La voce | Il prompt riceve |
|---|---|
| Il suo filtro corrisponde | La voce completa, oppure la versione breve se hai scelto così |
| Il suo filtro non corrisponde | La versione breve |
| Non ha un filtro | La versione breve |
| È disattivata, oppure esclusa dai suoi tag, dalla sua condizione, dal suo intervallo di parti o dalla sua classificazione del contenuto | Nulla |

Il modello apre le voci con una funzione, quindi serve un modello in grado di chiamare funzioni; gli altri scrivono con le versioni brevi. La funzione viene
offerta solo quando il prompt contiene una voce in versione breve, e una parte del contesto (al massimo un decimo) viene tenuta libera per ciò che il modello apre.
Un modello piccolo può dimenticare di aprire le voci di cui ha bisogno, oppure aprirne troppe: per lui lascia disattivate le versioni brevi.
[**Utilizzo del lore**](../books/story-editor.md#which-lore-entries-were-used) mostra quali voci sono state inviate in versione breve e quali il modello ha aperto.

Le versioni brevi servono per scrivere le parti della storia. Annotazione, riscrittura, riassunti, agenti ed estensioni ricevono il testo completo
delle voci che vengono usate.
<a id="activation"></a>

## Attivazione

Prima di ogni parte generata, Marginalia passa in rassegna le voci del lorebook del libro e dei suoi
[sotto-lorebook](lorebooks.md#sub-lorebooks). Una voce viene **attivata** quando:

1. la voce è abilitata, così come il suo lorebook;
2. la parte che si sta scrivendo rientra nel suo intervallo di parti, se ne ha uno (**Dal messaggio**, **Al messaggio**);
3. nessuno dei suoi **tag negativi** è un tag del libro;
4. non ha **tag**, oppure almeno uno di essi è un tag del libro;
5. la sua **condizione**, se ne ha una, è vera, vedi [Una condizione per una voce](#a-condition-for-an-entry);
6. non ha alcun **filtro**, oppure il filtro corrisponde alle istruzioni per la parte (o, con **Activation Context** *Istruzioni e parti della storia*, alle istruzioni e alle parti più recenti della storia).

Tutte le condizioni devono essere soddisfatte. Una voce senza tag e senza filtro è sempre attiva.

<a id="tags"></a>

### Tag

I tag collegano le voci con i **tag del libro** (impostati nella scheda [About](../books/managing-books.md#the-about-tab) del libro).
Usali per condividere un unico lorebook tra libri che hanno bisogno di parti diverse di esso:

| Tag della voce | Tag negativi | Attiva in un libro con tag... |
|---|---|---|
| - | - | sempre |
| `winter` | - | `winter` |
| `winter`, `book-2` | - | `winter` **oppure** `book-2` |
| - | `book-1` | qualsiasi tranne `book-1` |
| `winter` | `book-1` | `winter`, a meno che non abbia anche `book-1` |

I tag devono corrispondere esattamente. Un tag negativo prevale sempre su un tag.

I tag possono essere assegnati anche a un intero lorebook (il campo **Tag** del [lorebook](lorebooks.md); i lorebook importati
da file possono contenerli). In tal caso valgono come tag di ciascuna delle sue voci.

<a id="filters"></a>

### Filtri

Un filtro attiva la voce solo quando la **richiesta per la parte** la menziona. Viene confrontato con il
[prompt utente](../books/prompts.md#user-prompt) della parte così come viene inviato: l'*Ambientazione della scena*, il *Personaggio POV*, i
*Personaggi presenti* e le *Istruzioni* che hai inserito, all'interno della formulazione del template del prompt utente.

| Modalità | Corrisponde quando |
|---|---|
| **Parole chiave (qualsiasi)** | Il filtro è un elenco di parole chiave separate da virgole (`Varro, Ostra`); la richiesta ne contiene almeno una, senza distinzione tra maiuscole e minuscole. Gli spazi attorno a una parola chiave vengono ignorati. |
| **Parole chiave (tutte)** | Lo stesso elenco, ma la richiesta deve contenere ogni parola chiave. |
| **Testo** | Il testo compare in un punto qualsiasi della richiesta, senza distinzione tra maiuscole e minuscole. `varro` corrisponde a *Captain Varro*. |
| **Regex** | L'[espressione regolare](../regular-expressions.md#in-a-lorebook-entry-filter) corrisponde in un punto qualsiasi della richiesta, senza distinzione tra maiuscole e minuscole, su più righe. |

Ad esempio, la regex `\b(varro|captain)\b` corrisponde alla parola intera *Varro* o *Captain*, e
`varro.*(harbor|docks)` corrisponde solo quando Varro e il porto (harbor) o i moli (docks) sono menzionati entrambi, in quest'ordine.

!!!warning Per impostazione predefinita il filtro vede la richiesta, non la storia
A meno che la voce non guardi nella storia (vedi [Guardare nella storia](#looking-into-the-story)), un filtro controlla solo le istruzioni per
la nuova parte, non il testo delle parti precedenti. Una voce su Varro viene
attivata quando Varro è menzionato nella scena, nei personaggi o nelle istruzioni della parte che stai scrivendo: mettilo
in *Personaggi presenti* quando è nella scena.

La richiesta contiene anche il testo del template del prompt utente stesso. Un filtro per una parola che il template usa
(quello predefinito menziona *characters*, *plot*, *tone*...) è sempre attivo.
!!!

Un'espressione regolare non valida non corrisponde mai; la voce resta inattiva.

Combina tag e filtro quando una voce deve essere usata solo in alcuni libri, e lì solo quando è pertinente.

<a id="looking-into-the-story"></a>

### Guardare nella storia

Per impostazione predefinita il filtro viene cercato solo nella richiesta per la parte, quindi una voce sul drago viene usata quando *tu*
menzioni il drago. Quando invece la storia deve mantenere in gioco la voce (il drago era nell'ultima parte, la tua nuova istruzione
dice solo «vola via»), imposta **Activation Context** della voce su **Istruzioni e parti della storia** e **Parti**
sul numero delle parti più recenti da cercare insieme alla richiesta (`1` è la parte prima di quella che si sta scrivendo, `2` le due
precedenti...).

- Il filtro viene cercato nel testo di quelle parti e nella richiesta insieme, quindi le parole chiave di **Parole chiave (tutte)** possono essere suddivise
  tra le due. La richiesta conta sempre.
- Viene cercato solo il testo delle parti, non i loro riassunti, e solo le parti del ramo che stai scrivendo (uno swipe o
  una rigenerazione non cerca nella parte che sostituisce).
- Una storia più corta di **Parti** viene cercata per intero. Marginalia legge solo tante parti quante ne servono alle voci attivate,
  quindi un lorebook senza tali voci non tocca affatto la storia.
- Le voci richiamate da [altre voci](#entries-brought-in-by-other-entries) non vengono cercate nella storia, ma solo nel
  contenuto delle voci che sono state usate.

<a id="limiting-an-entry-to-some-parts"></a>

### Limitare una voce ad alcune parti

Alcune informazioni valgono solo per una parte della storia: il travestimento di un personaggio che viene smascherato nel capitolo 5, le voci
prima dell'inizio della guerra. Compila **Dal messaggio** e/o **Al messaggio** con i numeri delle parti, come li numera lo schema della storia
(la prima parte è `1`; entrambi i numeri sono inclusi). La voce viene allora usata solo quando la parte che si sta scrivendo ha
un numero compreso nell'intervallo, qualunque cosa dica il suo filtro: una voce senza filtro è costante solo all'interno dell'intervallo.

- Un campo vuoto significa nessun limite: solo **Dal messaggio** `10` vuol dire «dalla parte 10 in poi», solo **Al messaggio** `4` vuol dire «fino alla parte 4».
- La parte che si sta scrivendo è quella successiva all'ultima parte del ramo (una storia di 9 parti scrive la parte `10`). Uno swipe o una
  rigenerazione scrive la parte che sostituisce.
- Contano anche le parti senza testo, come nello schema. Eliminare o inserire parti sposta i numeri.
- Se **Dal messaggio** è maggiore di **Al messaggio**, la voce non viene mai usata.
- Una voce fuori dal suo intervallo non viene richiamata nemmeno da [altre voci](#entries-brought-in-by-other-entries).
- L'estensione [Lorebook VCS](../extensions/index.md) conserva l'intervallo nelle versioni di una voce; l'importazione, l'esportazione e la clonazione di un
  lorebook lo mantengono.

<a id="a-condition-for-an-entry"></a>

### Una condizione per una voce

La **Condizione** è un template, scritto come il [contenuto di una voce](#templates-in-entries), che Marginalia elabora prima di
ogni parte. La voce viene usata solo quando il risultato è **vero**: qualsiasi cosa tranne un risultato vuoto, `0`, `false`, `no` e `off`
(maiuscole o minuscole). Vede le stesse cose del contenuto: il personaggio del punto di vista, i personaggi presenti, la scena, le
istruzioni del turno, la storia finora e le variabili.

![Una voce con una condizione: la voce viene usata solo quando Tomáš è il punto di vista e Mizuki è presente](../../images/lorebook-condition.png)

| Condizione | La voce viene usata quando |
|---|---|
| `{%{{{#if presentCharacters}}yes{{/if}}}%}` | il turno ha personaggi presenti |
| `{%{{{eval::povCharacter == "Fiora"}}}%}` | il punto di vista è Fiora (vedi [Espressioni](../templates/macros.md#expressions)) |
| `{%{{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}}%}` | Fiora è il punto di vista e Mara è presente |
| `{%{{{getvar::revealed}}}%}` | la variabile `revealed` ha un valore (impostato da una parte precedente, vedi [Riferimento delle macro](../templates/macros.md#variables)) |
| `{%{{{command::authors-note}}}%}` | il [comando](../commands/index.md) risponde con qualcosa (si può usare solo un comando pensato per le macro) |

Come funziona:

- Viene controllata dopo l'interruttore di abilitazione, l'intervallo di parti e i tag, e **prima del filtro**: una voce la cui condizione è
  falsa non viene usata nemmeno se il suo filtro corrisponde, e non viene richiamata nemmeno da [altre voci](#entries-brought-in-by-other-entries).
- Una condizione che **non si può decidere** vale come falsa e l'[anteprima](#preview-activation) ne spiega il motivo: non è un template valido,
  usa un nome che non esiste (un refuso), un comando che non esiste o non è pensato per le macro, oppure il tempo è scaduto.
  Per i primi due casi il campo diventa rosso mentre scrivi.
- Legge soltanto. Un `{%{{{setvar}}}%}` in una condizione non cambia nulla, né per il prompt né per le altre voci, e i comandi sono
  solo quelli che si limitano a leggere.
- Viene elaborata una sola volta per ogni voce e per ogni parte, quindi `{%{{{random::yes::no}}}%}` non cambia idea tra il primo passaggio e
  i passaggi della profondità di scansione.
- L'[anteprima](#preview-activation) indica le voci la cui condizione è falsa: *Non usata: la condizione è falsa*.

  ![L'anteprima dell'attivazione: la voce di Mizuki non viene usata perché la sua condizione è falsa](../../images/lorebook-condition-preview.png)
- Tutte le condizioni di una parte condividono **60 secondi**. Quando sono esauriti, le condizioni rimaste valgono come false
  (*condition failed*, timeout). Una condizione in corso di esecuzione non viene interrotta, il tempo viene controllato prima della successiva.
- L'importazione e l'esportazione del lorebook, la clonazione e l'estensione Lorebook VCS conservano la condizione.

<a id="entries-brought-in-by-other-entries"></a>

### Voci richiamate da altre voci

Normalmente solo la richiesta per la parte attiva le voci. Con una **profondità di scansione** (il campo del
[lorebook](lorebooks.md#the-lorebook-editor); `0`, che è il valore predefinito, la disattiva) il contenuto delle voci che sono
state attivate viene cercato per i filtri delle voci che non lo sono state, come se fosse parte della richiesta. Anche una voce il cui
filtro viene trovato lì viene attivata. Questo è il **passaggio 1**; il contenuto delle voci che ha attivato viene cercato nel passaggio 2,
e così via, per tanti passaggi quanti ne indica la profondità di scansione (al massimo 5).

Ad esempio, con una profondità di scansione di `1`, una voce *Captain Varro* (filtro `varro`) viene attivata dalla richiesta e il suo contenuto
dice «...serves the Duke of Ostra». Una voce *Ostra* (filtro `ostra`) viene allora attivata a sua volta, anche se la richiesta non
menziona mai la città. Con una profondità di scansione di `2`, la voce *Ostra* richiamerebbe a sua volta una voce sul porto che menziona.

- Contano solo i **filtri**: una voce già usata perché non ha filtro non ha bisogno di nulla, e una voce
  disattivata, o esclusa dai suoi tag, non viene richiamata.
- Il contenuto che viene cercato è il testo della voce così com'è scritto, i template al suo interno non vengono eseguiti. Di una voce usata con la sua
  [versione breve](#short-versions), viene cercata la versione breve.
- La **profondità di scansione** del lorebook che **il libro usa** vale per le sue voci e per le voci dei suoi sotto-lorebook. Un sotto-lorebook
  può avere una profondità propria (**Profondità di scansione come sotto-lorebook** nelle sue impostazioni; se vuoto: quella del lorebook che il libro
  usa): le sue voci vengono allora trovate dal contenuto di altre solo nei passaggi fino a quella profondità, `0` mai. I passaggi eseguiti
  sono tanti quanti ne indica la profondità maggiore. Il campo di un sotto-lorebook vale solo finché è un sotto-lorebook; quando un libro lo usa
  direttamente, vale la sua normale **Profondità di scansione**.
- Una voce con **Non cercare nel suo contenuto altre voci** spuntato può essere attivata, ma non richiama nessuno.
- Una voce con **Solo tramite altre voci** spuntato non viene mai trovata dalla richiesta: viene usata solo quando il contenuto di una voce
  che è stata usata contiene il suo filtro. Senza una profondità di scansione, o senza un filtro, non viene mai usata; l'
  [anteprima](#preview-activation) dice *Non usata: usata solo tramite il contenuto di altre voci*.
- L'ordine nel prompt non dipende da come una voce è stata trovata, vedi [Ordine e inserimento](#order-and-insertion).
- Le estensioni che cambiano quali voci vengono usate (vedi [Estensioni](../extensions/index.md)) vengono interpellate anche per le voci
  richiamate in questo modo.
<a id="preview-activation"></a>

## Anteprima dell'attivazione

**Anteprima dell'attivazione** (il pulsante con l'occhio nella barra degli strumenti dell'editor del lorebook e, su telefono, accanto al pulsante di ricerca e sostituzione) risponde alla domanda «quali voci verrebbero usate per questo testo?» senza generare nulla. Scrivi il testo della richiesta in **Testo del turno** (la scena, i personaggi e le istruzioni, come li inseriresti normalmente) e la tabella elenca tutte le voci del lorebook e dei suoi sotto-lorebook, nell'ordine in cui vengono usate:

- un segno di spunta verde per le voci che verrebbero usate e un segno grigio per le altre;
- il lorebook della voce, il suo **Ordine**, il **Supera** (vuoto per le voci attivate dal testo, `1`, `2`... per le voci
  richiamate da [altre voci](#entries-brought-in-by-other-entries));
- **Inviata come**: la voce completa o la sua [versione breve](#short-versions) (anche per una voce il cui filtro non è stato trovato);
- il **Motivo**: nessun filtro, filtro trovato nel testo, filtro trovato nel contenuto di un'altra voce (con il filtro e la voce), oppure il motivo per cui non viene usata: disattivata, la parte è fuori dal suo intervallo, un tag negativo del libro, il libro non ha un tag della voce, la condizione è falsa o non è stato possibile stabilirla, il filtro non è stato trovato.

Contano anche i tag, quindi scegli un libro in **Tag del libro** per usare i suoi tag (senza un libro, nessun tag viene considerato). Quel libro fornisce anche le parti della sua storia per le voci che [cercano nella storia](#looking-into-the-story) (senza un libro, cercano solo nel testo) e il numero della parte successiva per le voci [limitate ad alcune parti](#limiting-an-entry-to-some-parts) (senza un libro, il loro intervallo non viene controllato). Il testo che scrivi è le istruzioni del turno per le [condizioni](#a-condition-for-an-entry); con un libro vengono usati anche le sue variabili e il punto di vista, i personaggi presenti e la scena della sua ultima parte (i comandi di una condizione non vengono eseguiti nell'anteprima). Sotto il testo, una riga indica quante voci verrebbero usate e circa quanti token di lore rappresentano. Viene usata la profondità di scansione del lorebook.

Nell'[editor a schermo intero](lorebooks.md#editing-in-full-screen) l'occhio si trova anche nella riga del nome di ogni scheda delle voci: l'anteprima si apre per quella voce, la sua riga è selezionata e una riga sopra la tabella indica se verrebbe usata e perché, e cambia man mano che scrivi. Modifica il filtro nella scheda, poi premi **Aggiorna** nell'anteprima per vedere l'effetto.

![Anteprima dell'attivazione di un lorebook](../../images/lorebook-preview-activation.png)

![La voce di Mizuki viene inserita con la versione breve, il suo filtro non è stato trovato](../../images/lorebook-short-version-preview.png)

**Limite di classificazione dei contenuti** mostra in anteprima ciò che riceve un modello con quel limite: le voci e le sezioni oltre il limite vengono escluse, come in una generazione con quel modello. Se è vuoto: nessun limite.

L'anteprima applica solo le regole di Marginalia: il testo è quello che scrivi tu (non il template del prompt utente che lo circonda), e ciò che un'[estensione](../extensions/index.md) modifica durante la generazione di una parte non ne fa parte.

<a id="order-and-insertion"></a>

## Ordine e inserimento

Le voci attivate vengono inserite nel prompt ordinate per **Ordine**, dal più basso. Le voci con lo stesso ordine mantengono l'ordine in cui sono state create. Le voci di tutti i lorebook inclusi vengono ordinate insieme.

**Modalità di inserimento** decide dove va una voce:

| Modalità | Dove |
|---|---|
| **Nel blocco del lore** | Nel blocco `{%{{{backgroundLore}}}%}` del [template principale](../books/prompts.md#master-template) - *World & lore context* nel template predefinito, nel messaggio di sistema. Usala per le conoscenze di sfondo. |
| **Prima del prompt utente** | Subito prima della richiesta per la parte, alla fine del prompt. È ciò a cui il modello presta più attenzione. Usala con parsimonia, per ciò che deve influenzare proprio questa parte (lo stato attuale di un personaggio, una regola per la scena). |

Le voci sono separate da una riga vuota. Il lore conta ai fini del [limite di contesto](../protocols.md#limits); con molte voci lunghe, nel prompt entra meno storia.

<a id="templates-in-entries"></a>

## Template nelle voci

Il contenuto di una voce è un template come i [prompt del libro](../books/prompts.md#templates). Può usare:

| Variabile | |
|---|---|
| `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` | Le istruzioni per la parte. |
| `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` | Le impostazioni narrative del libro. |

e tutte le [macro](../templates/macros.md). Per esempio, una voce che si adatta al personaggio del punto di vista:

{%{
```handlebars
Varro {{#povCharacter}}is seen through the eyes of {{.}}: {{/povCharacter}}a stern, scarred officer.
```
}%}

Tutte le voci attivate di una parte condividono le loro variabili nell'ordine di attivazione: una voce può `setvar` un valore che le voci successive nell'ordine (e il template principale) leggono con `getvar`.

Un errore di sintassi nel contenuto viene mostrato sotto il campo. La voce viene comunque salvata; finché non lo correggi, il suo contenuto viene usato come testo semplice, senza elaborare il template.

<a id="tips"></a>

## Consigli

- Mantieni le voci brevi e fattuali; il modello non ha bisogno di prosa, ha bisogno di fatti.
- Una voce per ogni personaggio, luogo o concetto, così ciascuna può essere attivata da sola.
- Usa voci sempre attive per il nucleo del mondo, filtri per il cast e i luoghi, e tag per condividere un lorebook tra più libri.
- Dai alle voci lunghe dei personaggi importanti una [versione breve](#short-versions), così il modello non dimentica mai che esistono.
- Controlla che cosa è stato attivato con **Mostra il prompt** su una parte generata, oppure prova un testo prima di scrivere con l'[Anteprima dell'attivazione](#preview-activation).
- Usa la profondità di scansione con parsimonia: un solo passaggio basta per la maggior parte dei libri, e ogni passaggio può portare dentro più lore di quanto volessi.
