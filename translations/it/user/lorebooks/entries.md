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
| casella di spunta | **Attivata**. Le voci disattivate non vengono mai usate. |
| **Nome della voce** | Il nome che dai alla voce. Non viene inviato al modello. |
| **Ordine** | La posizione della voce nel prompt, vedi [Ordine e inserimento](#order-and-insertion). Le nuove voci ricevono `100`. |
| **Tag** | I tag che attivano la voce, vedi [Tag](#tags). |
| ⌄ | Mostra i dettagli della voce. |
| espandi | Apre la voce nell'[editor a schermo intero](lorebooks.md#editing-in-full-screen) (desktop). |
| cestino | Elimina la voce (dopo conferma). |

**Aggiungi voce** nella barra degli strumenti aggiunge una voce con ordine `100`. Le modifiche vengono salvate mentre scrivi.

<a id="searching-and-deleting-many-entries"></a>

### Cercare ed eliminare molte voci

Il riquadro con la lente di ingrandimento accanto ai pulsanti mostra solo le voci che contengono il testo nel nome, nel contenuto, nella nota o nel filtro (senza distinguere maiuscole e minuscole); svuotalo per rivederle tutte. Cerca solo tra le voci del lorebook selezionato, non nei sotto-lorebook. Nel layout per telefono il riquadro si trova sopra l'elenco.

Accanto al riquadro ce ne sono altri due che limitano l'elenco. **Tag** mostra le voci che hanno il tag (elenca i tag che almeno una voce del lorebook ha; i tag *negativi* non vengono considerati). **Stato** mostra **Tutte**, **Attivata**, **Disattivata** o **Costante (senza chiavi)**, cioè le voci attivate e prive di filtro, che quindi vengono usate per ogni parte.
La ricerca, il tag e lo stato si combinano: una voce deve soddisfarli tutti. Nel layout per telefono i due riquadri si trovano sotto il riquadro di ricerca.

La colonna di caselle di spunta a sinistra serve a selezionare le voci (quella nell'intestazione seleziona tutte quelle mostrate, quindi fare una ricerca e poi spuntare la casella dell'intestazione seleziona i risultati). Quando qualcosa è selezionato, nella barra degli strumenti compare **Elimina i selezionati** con il numero delle voci; chiede conferma una volta e poi le sposta nel [cestino](../trash.md). Anche la [modifica in blocco](lorebooks.md#mass-edit) ha un pulsante **Elimina le spuntate**. Sul telefono, il menu **⋮** delle voci ha **Select entries**: davanti alle voci compaiono delle caselle di spunta, e compare **Elimina i selezionati** con il numero di quelle spuntate (anche lì ogni voce ha inoltre il proprio pulsante **Delete entry**).


<a id="search-and-replace"></a>

## Cerca e sostituisci

**Cerca e sostituisci** (a destra di **Aggiungi voce**) cambia in una sola volta una parola, un nome o una frase nel nome, nel testo e nel commento di tutte le voci del lorebook. Funziona come il [cerca e sostituisci della storia](../books/story-editor.md#search-and-replace), senza le opzioni per riassunti e rami: **Cerca** elenca le voci con corrispondenze (la tabella ne mostra i nomi) e le corrispondenze al loro interno, com'erano e come saranno; **Sostituisci** modifica le voci. Ha le opzioni **Cerca con regex** (vedi [Espressioni regolari](../regular-expressions.md)) e **Distingui maiuscole e minuscole** (attiva per impostazione predefinita; bloccata mentre la regex è attiva, che può usare `(?i)` per ignorare maiuscole e minuscole). Vengono cercate anche le voci disattivate. Sul telefono il pulsante (un'icona accanto alla casella di spunta *Attivata*) apre la stessa finestra nel layout per telefono.

![La finestra Cerca e sostituisci di un lorebook, con le corrispondenze di una voce aperte](../../images/lorebook-search-replace.png)

La riga di comando dell'editor della storia ha `/search-replace-lore-entries` per il lorebook del libro aperto, vedi [Comandi](../commands/index.md#commands-that-come-with-marginalia).

<a id="entry-details"></a>

## Dettagli della voce

Il pulsante ⌄ apre i dettagli:

![Una voce con i suoi dettagli](../../images/lorebook-entry.png)

| Campo | |
|---|---|
| **Contenuto** | Il testo che entra nel prompt. È un [template](#templates-in-entries): può usare variabili e macro. Si può dividere in [sezioni](#sections). |
| **Modalità di filtro** | **Parole chiave (qualsiasi)**, **Parole chiave (tutte)**, **Testo** o **Regex**, cioè come viene confrontato il *Testo/pattern di filtro*. |
| **Testo/pattern di filtro** | Il filtro, vedi [Filtri](#filters). Vuoto significa nessun filtro. |
| **Modalità di inserimento** | **Nel blocco del lore** o **Prima del prompt utente**, vedi [Ordine e inserimento](#order-and-insertion). |
| **Classificazione dei contenuti** | **Generale**, **Per adulti** o **Esplicito**: quanto è esplicita l'intera voce. Un modello con un limite più basso non riceve mai la voce, vedi [Classificazioni di voci e sezioni](lorebooks.md#ratings-of-entries-and-sections). |
| **Activation Context** | Dove viene cercato il filtro: **Istruzioni** (la richiesta per la parte, impostazione predefinita) o **Istruzioni e parti della storia**, vedi [Guardare nella storia](#looking-into-the-story). |
| **Parti** | Con *Istruzioni e parti della storia*: quante delle parti più recenti della storia vengono cercate insieme alla richiesta, almeno 1. |
| **Dal messaggio** | La voce viene usata solo a partire dalla parte con questo numero, vedi [Limitare una voce ad alcune parti](#limiting-an-entry-to-some-parts). Vuoto: dall'inizio. |
| **Al messaggio** | La voce viene usata solo fino alla parte con questo numero. Vuoto: fino alla fine. |
| **Condizione** | Un template che deve restituire un valore vero perché la voce venga usata, vedi [Una condizione per una voce](#a-condition-for-an-entry). Vuoto: nessuna condizione. |
| **Tag negativi (esclusione)** | Tag che disattivano la voce, vedi [Tag](#tags). |
| **Cerca anche nei riassunti** | Se spuntata, il filtro viene cercato anche nei [riassunti](../books/summaries.md) della storia fino a quel punto, quelli che la prossima richiesta invierebbe (un riassunto che non corrisponde più alla sua storia viene escluso). Richiede un filtro. |
| **Non cercare nel suo contenuto altre voci** | Se spuntata, le parole nel contenuto di questa voce non richiamano mai altre voci, vedi [Voci richiamate da altre voci](#entries-brought-in-by-other-entries). |
| **Solo tramite altre voci** | Se spuntata, la voce non viene mai usata per via della richiesta o della storia stessa; solo quando il suo filtro si trova nel contenuto di un'altra voce che è stata usata, vedi [Voci richiamate da altre voci](#entries-brought-in-by-other-entries). |
| **Nota** | Le tue note. Non vengono inviate al modello. Le voci importate da SillyTavern elencano le impostazioni che non è stato possibile importare. |

Scrivi il contenuto come vuoi che il modello lo legga: una descrizione breve e basata sui fatti funziona meglio:

> **Captain Varro** - comandante della guardia del porto di Ostra, sulla cinquantina, mano sinistra segnata da una cicatrice. Fedele al Duca, diffida
> della gilda dei maghi. Parla con frasi brevi e secche.

<a id="sections"></a>

## Sezioni

Il contenuto di una voce si può dividere in **sezioni** con un nome, ciascuna con la propria classificazione dei contenuti, per esempio *Unnamed*
(la descrizione generale) e *Intimate* (classificata Esplicito). Un modello riceve le sezioni consentite dal suo
[limite di classificazione dei contenuti](lorebooks.md#ratings-of-entries-and-sections), una dopo l'altra nel loro ordine, separate da una riga
vuota; il filtro della voce e tutto il resto agiscono sul testo delle sezioni che il modello riceve.

- **Aggiungi sezione** sopra il contenuto divide il contenuto: il testo che avevi diventa la sezione *Unnamed* e la nuova
  sezione viene aperta.
- Con le sezioni, sopra il contenuto c'è una scheda per ognuna: fai clic su una per modificarne il testo. Accanto alle schede ci sono il suo nome, la sua
  **Classificazione dei contenuti** (vuota: la classificazione della voce), e i pulsanti per spostarla prima o dopo e per eliminarla.
- Senza sezioni una voce ha un'unica sezione senza nome, il suo contenuto; elimina le sezioni fino a lasciarne una e la voce torna
  semplice.

Le sezioni e la classificazione della voce si modificano nei dettagli della voce nell'elenco, nell'[editor a schermo intero](lorebooks.md#editing-in-full-screen) e nella piccola finestra di modifica della
[scheda Lorebook dell'editor della storia](../books/story-editor.md), che mostra anche ogni sezione sotto il suo nome e la sua classificazione.

![I dettagli di una voce con due sezioni: è aperta la seconda, Diary, classificata Per adulti](../../images/lorebook-entry-inline-sections.png)

![Una voce con una seconda sezione, classificata Per adulti, nella finestra di modifica dell'editor della storia](../../images/lorebook-entry-sections.png)
<a id="activation"></a>

## Attivazione

Prima di ogni parte generata, Marginalia esamina le voci del lorebook del libro e dei suoi
[sotto-lorebook](lorebooks.md#sub-lorebooks). Una voce è **attivata** quando:

1. la voce è abilitata, e lo è anche il suo lorebook;
2. la parte che si sta scrivendo rientra nel suo intervallo di parti, se ne ha uno (**Dal messaggio**, **Al messaggio**);
3. nessuno dei suoi **tag negativi** è un tag del libro;
4. non ha **tag**, oppure almeno uno di essi è un tag del libro;
5. la sua **condizione**, se ne ha una, è vera: vedi [Una condizione per una voce](#a-condition-for-an-entry);
6. non ha un **filtro**, oppure il filtro trova corrispondenza nelle istruzioni per la parte (o, con **Activation Context** impostato su *Istruzioni e parti della storia*, nelle istruzioni e nelle parti più recenti della storia).

Tutte le condizioni devono essere soddisfatte. Una voce senza tag e senza filtro è sempre attiva.

<a id="tags"></a>

### Tag

I tag collegano le voci ai **tag del libro** (impostati nella scheda [About](../books/managing-books.md#the-about-tab) del libro).
Usali per condividere un unico lorebook tra libri che ne richiedono parti diverse:

| Tag della voce | Tag negativi | Attiva in un libro con i tag... |
|---|---|---|
| - | - | sempre |
| `winter` | - | `winter` |
| `winter`, `book-2` | - | `winter` **o** `book-2` |
| - | `book-1` | qualsiasi cosa tranne `book-1` |
| `winter` | `book-1` | `winter`, a meno che non abbia anche `book-1` |

I tag devono corrispondere esattamente. Un tag negativo prevale sempre su un tag.

I tag possono anche essere assegnati a un intero lorebook (il campo **Tag** del [lorebook](lorebooks.md); i lorebook importati
da file possono già contenerli). In tal caso valgono come tag di ciascuna delle sue voci.

<a id="filters"></a>

### Filtri

Un filtro attiva la voce solo quando la **richiesta per la parte** la menziona. Viene confrontato con il
[prompt utente](../books/prompts.md#user-prompt) della parte così come viene inviato: l'*Ambientazione della scena*, il *Personaggio POV*,
i *Personaggi presenti* e le *Istruzioni* che hai inserito, all'interno del testo del template del prompt utente.

| Modalità | Trova corrispondenza quando |
|---|---|
| **Parole chiave (qualsiasi)** | Il filtro è un elenco di parole chiave separate da virgole (`Varro, Ostra`); la richiesta ne contiene almeno una, senza distinzione tra maiuscole e minuscole. Gli spazi attorno a una parola chiave vengono ignorati. |
| **Parole chiave (tutte)** | Lo stesso elenco, ma la richiesta deve contenere tutte le parole chiave. |
| **Testo** | Il testo compare in un punto qualsiasi della richiesta, senza distinzione tra maiuscole e minuscole. `varro` corrisponde a *Captain Varro*. |
| **Regex** | L'[espressione regolare](../regular-expressions.md#in-a-lorebook-entry-filter) trova corrispondenza in un punto qualsiasi della richiesta, senza distinzione tra maiuscole e minuscole, anche su più righe. |

Per esempio, la regex `\b(varro|captain)\b` corrisponde alla parola intera *Varro* o *Captain*, mentre
`varro.*(harbor|docks)` trova corrispondenza solo quando sono menzionati sia Varro sia il porto o i moli, in quest'ordine.

!!!warning Per impostazione predefinita il filtro vede la richiesta, non la storia
A meno che la voce non guardi nella storia (vedi [Guardare nella storia](#looking-into-the-story)), un filtro controlla solo le istruzioni per
la nuova parte, non il testo delle parti precedenti. Una voce su Varro viene
attivata quando Varro è menzionato nella scena, nei personaggi o nelle istruzioni della parte che stai scrivendo: inseriscilo
in *Personaggi presenti* quando è nella scena.

La richiesta contiene anche il testo del template del prompt utente. Un filtro su una parola usata dal template
(quello predefinito menziona *characters*, *plot*, *tone*...) è sempre attivo.
!!!

Un'espressione regolare non valida non trova mai corrispondenza; la voce resta inattiva.

Combina tag e filtro quando una voce deve essere usata solo in alcuni libri, e anche lì solo quando è pertinente.

<a id="looking-into-the-story"></a>

### Guardare nella storia

Per impostazione predefinita il filtro viene cercato solo nella richiesta per la parte, quindi una voce sul drago viene usata quando *tu*
menzioni il drago. Quando è la storia a dover mantenere in gioco la voce (il drago era nell'ultima parte, la tua nuova istruzione
dice solo «vola via»), imposta **Activation Context** della voce su **Istruzioni e parti della storia** e **Parti**
sul numero delle parti più recenti in cui cercare insieme alla richiesta (`1` è la parte precedente a quella che si sta scrivendo, `2` le due
precedenti...).

- Il filtro viene cercato nel testo di quelle parti e nella richiesta presi insieme, quindi le parole chiave di **Parole chiave (tutte)** possono essere distribuite
  tra di essi. La richiesta conta sempre.
- La ricerca riguarda solo il testo delle parti, non i loro riassunti, e solo le parti del ramo che stai scrivendo (uno swipe o
  una rigenerazione non cerca nella parte che sostituisce).
- Se la storia è più corta del valore di **Parti**, la ricerca la copre per intero. Marginalia legge solo il numero di parti richiesto dalle voci attivate,
  quindi un lorebook senza voci di questo tipo non tocca affatto la storia.
- Le voci richiamate da [altre voci](#entries-brought-in-by-other-entries) non vengono cercate nella storia, ma solo nel
  contenuto delle voci che sono state usate.

<a id="limiting-an-entry-to-some-parts"></a>

### Limitare una voce ad alcune parti

Certe informazioni sono vere solo per una parte della storia: il travestimento di un personaggio che viene scoperto nel capitolo 5, le voci
prima che scoppi la guerra. Compila **Dal messaggio** e/o **Al messaggio** con i numeri delle parti, così come li numera lo schema
della storia (la prima parte è la `1`; entrambi i numeri sono inclusi). La voce viene allora usata solo quando la parte che si sta scrivendo ha
un numero compreso nell'intervallo, qualunque cosa dica il suo filtro: una voce senza filtro è costante solo all'interno dell'intervallo.

- Un campo vuoto non pone alcun limite: solo **Dal messaggio** `10` significa «dalla parte 10 in poi», solo **Al messaggio** `4` significa «fino alla parte 4».
- La parte che si sta scrivendo è quella successiva all'ultima parte del ramo (una storia di 9 parti scrive la parte `10`). Uno swipe o una
  rigenerazione scrive la parte che sostituisce.
- Contano anche le parti senza testo, come nello schema. Eliminando o inserendo parti i numeri si spostano.
- Se **Dal messaggio** è maggiore di **Al messaggio**, la voce non viene mai usata.
- Una voce fuori dal suo intervallo non viene richiamata nemmeno da [altre voci](#entries-brought-in-by-other-entries).
- L'estensione [Lorebook VCS](../extensions/index.md) conserva l'intervallo nelle versioni di una voce; l'importazione, l'esportazione e la clonazione di un
  lorebook lo mantengono.

<a id="a-condition-for-an-entry"></a>

### Una condizione per una voce

La **Condizione** è un template, scritto come il [contenuto di una voce](#templates-in-entries), che Marginalia elabora prima di
ogni parte. La voce viene usata solo quando il risultato è **vero**: qualsiasi cosa tranne un risultato vuoto, `0`, `false`, `no` e `off`
(con qualsiasi combinazione di maiuscole e minuscole). Vede le stesse cose del contenuto: il personaggio punto di vista, i personaggi presenti, la scena, le
istruzioni del turno, la storia fino a quel momento e le variabili.

![Una voce con una condizione: la voce viene usata solo quando Tomáš è il punto di vista e Mizuki è presente](../../images/lorebook-condition.png)

| Condizione | La voce viene usata quando |
|---|---|
| `{%{{{#if presentCharacters}}yes{{/if}}}%}` | il turno ha personaggi presenti |
| `{%{{{eval::povCharacter == "Fiora"}}}%}` | il punto di vista è Fiora (vedi [Espressioni](../templates/macros.md#expressions)) |
| `{%{{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}}%}` | Fiora è il punto di vista e Mara è presente |
| `{%{{{getvar::revealed}}}%}` | la variabile `revealed` ha un valore (impostato da una parte precedente, vedi [Riferimento delle macro](../templates/macros.md#variables)) |
| `{%{{{command::authors-note}}}%}` | il [comando](../commands/index.md) risponde con qualcosa (si può usare solo un comando fatto per le macro) |

Come funziona:

- Viene controllata dopo l'interruttore di abilitazione, l'intervallo di parti e i tag, e **prima del filtro**: una voce la cui condizione è
  falsa non viene usata nemmeno quando il suo filtro trova corrispondenza, e non viene richiamata neppure da [altre voci](#entries-brought-in-by-other-entries).
- Una condizione che **non può essere valutata** conta come falsa e l'[anteprima](#preview-activation) ne spiega il motivo: non è un template valido,
  usa un nome che non esiste (un errore di battitura), un comando che non esiste o non è fatto per le macro, oppure il tempo è scaduto.
  Nei primi due casi il campo diventa rosso mentre scrivi.
- Si limita a leggere. Un `{%{{{setvar}}}%}` in una condizione non cambia nulla, né per il prompt né per le altre voci, e i comandi disponibili sono
  quelli di sola lettura.
- Viene elaborata una sola volta per ogni voce e parte, quindi `{%{{{random::yes::no}}}%}` non cambia idea tra il primo passaggio e
  i passaggi della profondità di scansione.
- L'[anteprima](#preview-activation) indica le voci la cui condizione è falsa: *Non usata: la condizione è falsa*.

  ![L'anteprima dell'attivazione: la voce di Mizuki non è usata perché la sua condizione è falsa](../../images/lorebook-condition-preview.png)
- Tutte le condizioni di una parte condividono **60 secondi**. Quando sono esauriti, le condizioni rimanenti contano come false
  (*condition failed*, timeout). Una condizione in corso di elaborazione non viene interrotta: il tempo viene controllato prima della successiva.
- L'importazione e l'esportazione dei lorebook, la clonazione e l'estensione Lorebook VCS conservano la condizione.

<a id="entries-brought-in-by-other-entries"></a>

### Voci richiamate da altre voci

Normalmente solo la richiesta per la parte attiva le voci. Con una **profondità di scansione** (il campo del
[lorebook](lorebooks.md#the-lorebook-editor); `0`, il valore predefinito, la disattiva) nel contenuto delle voci
attivate vengono cercati i filtri delle voci non attivate, come se quel contenuto facesse parte della richiesta. Anche una voce il cui
filtro viene trovato lì viene attivata. Questo è il **passaggio 1**; nel contenuto delle voci che ha attivato si cerca nel passaggio 2,
e così via, per tanti passaggi quanti ne indica la profondità di scansione (al massimo 5).

Per esempio, con una profondità di scansione di `1`, la voce *Captain Varro* (filtro `varro`) viene attivata dalla richiesta, e il suo contenuto
dice "...serves the Duke of Ostra". Viene quindi attivata anche la voce *Ostra* (filtro `ostra`), sebbene la richiesta non
menzioni mai la città. Con una profondità di scansione di `2`, la voce *Ostra* richiamerebbe a sua volta una voce sul porto che menziona.

- Contano solo i **filtri**: una voce già usata perché non ha un filtro non ha bisogno di nulla, e una voce
  disattivata, o esclusa dai suoi tag, non viene richiamata.
- Il contenuto in cui si cerca è il testo della voce così com'è scritto; i template al suo interno non vengono eseguiti.
- La **profondità di scansione** del lorebook **usato dal libro** vale per le sue voci e per le voci dei suoi sotto-lorebook. Un
  sotto-lorebook può avere una profondità propria (**Profondità di scansione come sotto-lorebook** nelle sue impostazioni; se è vuota, vale quella del lorebook usato
  dal libro): in tal caso le sue voci vengono trovate tramite il contenuto di altre solo nei passaggi fino a quella profondità, con `0` mai. Il numero di passaggi
  eseguiti è quello indicato dalla profondità maggiore. Il campo di un sotto-lorebook conta solo finché è un sotto-lorebook; quando un libro lo usa
  direttamente, conta la sua normale **Profondità di scansione**.
- Una voce con **Non cercare nel suo contenuto altre voci** selezionato può essere attivata, ma non ne richiama nessuna.
- Una voce con **Solo tramite altre voci** selezionato non viene mai trovata dalla richiesta: viene usata solo quando il contenuto di una voce
  usata contiene il suo filtro. Senza una profondità di scansione, o senza un filtro, non viene mai usata; l'
  [anteprima](#preview-activation) riporta *Non usata: usata solo tramite il contenuto di altre voci*.
- L'ordine nel prompt non dipende da come è stata trovata una voce, vedi [Ordine e inserimento](#order-and-insertion).
- Le estensioni che modificano quali voci vengono usate (vedi [Estensioni](../extensions/index.md)) vengono consultate anche per le voci
  richiamate.
<a id="preview-activation"></a>

## Anteprima dell'attivazione

**Anteprima dell'attivazione** (il pulsante con l'occhio nella barra degli strumenti dell'editor del lorebook, e sul telefono accanto al pulsante di ricerca e sostituzione) risponde alla domanda «quali voci verrebbero usate per questo testo?» senza generare nulla. Scrivi il testo della richiesta in **Testo del turno** (la scena, i personaggi e le istruzioni, come li inseriresti) e la tabella elenca tutte le voci del lorebook e dei suoi sotto-lorebook, nell'ordine in cui vengono usate:

- un segno di spunta verde per le voci che verrebbero usate e un segno grigio per le altre;
- il lorebook della voce, il suo **Ordine**, il **Supera** (vuoto per le voci attivate dal testo, `1`, `2`... per le voci richiamate da [altre voci](#entries-brought-in-by-other-entries));
- il **Motivo**: nessun filtro, filtro trovato nel testo, filtro trovato nel contenuto di un'altra voce (con il filtro e la voce), oppure perché no: disattivata, la parte è fuori dal suo intervallo, un tag negativo del libro, al libro manca un tag della voce, la condizione è falsa o non è stato possibile valutarla, il filtro non è stato trovato.

Anche i tag contano, quindi scegli un libro in **Tag del libro** per usare i suoi tag (senza un libro, nessun tag viene considerato). Quel libro fornisce anche le parti della sua storia per le voci che [guardano nella storia](#looking-into-the-story) (senza un libro, cercano solo nel testo) e il numero della parte successiva per le voci [limitate ad alcune parti](#limiting-an-entry-to-some-parts) (senza un libro, il loro intervallo non viene controllato).
Il testo che scrivi corrisponde alle istruzioni del turno per le [condizioni](#a-condition-for-an-entry); con un libro vengono usati anche le sue variabili e il punto di vista, i personaggi presenti e la scena della sua ultima parte (i comandi di una condizione non vengono eseguiti nell'anteprima). Sotto il testo, una riga indica quante voci verrebbero usate e a quanti token di lore circa corrispondono. Viene usata la profondità di scansione del lorebook.

Nell'[editor a schermo intero](lorebooks.md#editing-in-full-screen) l'occhio si trova anche nella riga del nome di ogni scheda di voce: l'anteprima si apre per quella voce, la sua riga è selezionata e una riga sopra la tabella dice se verrebbe usata e perché, e cambia mentre scrivi. Modifica il filtro nella scheda, poi premi **Aggiorna** nell'anteprima per vedere l'effetto.

![Anteprima dell'attivazione di un lorebook](../../images/lorebook-preview-activation.png)

**Limite di classificazione dei contenuti** mostra in anteprima ciò che riceve un modello con quel limite: le voci e le sezioni al di sopra di esso vengono escluse, come in una generazione con quel modello. Vuoto: nessun limite.

L'anteprima applica solo le regole di Marginalia: il testo è quello che scrivi tu (non il modello di prompt utente che lo circonda), e ciò che un'[estensione](../extensions/index.md) modifica mentre una parte viene generata non ne fa parte.

<a id="order-and-insertion"></a>

## Ordine e inserimento

Le voci attivate vengono inserite nel prompt ordinate per **Ordine**, dal più basso. Le voci con lo stesso ordine mantengono l'ordine in cui sono state create. Le voci di tutti i lorebook inclusi vengono ordinate insieme.

**Modalità di inserimento** decide dove va una voce:

| Modalità | Dove |
|---|---|
| **Nel blocco del lore** | Nel blocco `{%{{{backgroundLore}}}%}` del [modello principale](../books/prompts.md#master-template) - *World & lore context* nel modello predefinito, nel messaggio di sistema. Usala per le conoscenze di sfondo. |
| **Prima del prompt utente** | Subito prima della richiesta della parte, alla fine del prompt. È a questo punto che il modello presta più attenzione. Usala con parsimonia, per ciò che deve influire proprio su questa parte (lo stato attuale di un personaggio, una regola per la scena). |

Le voci sono separate da una riga vuota. Il lore conta ai fini del [limite di contesto](../protocols.md#limits); con molte voci lunghe, nel prompt entra meno storia.

<a id="templates-in-entries"></a>

## Modelli nelle voci

Il contenuto di una voce è un modello come i [prompt del libro](../books/prompts.md#templates). Può usare:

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

Tutte le voci attivate di una parte condividono le variabili nell'ordine di attivazione: una voce può usare `setvar` per un valore che le voci successive nell'ordine (e il modello principale) leggono con `getvar`.

Un errore di sintassi nel contenuto viene mostrato sotto il campo. La voce viene comunque salvata; finché l'errore non è corretto, il suo contenuto viene usato come testo semplice, senza elaborare il modello.

<a id="tips"></a>

## Suggerimenti

- Tieni le voci brevi e fattuali; al modello non serve la prosa, servono i fatti.
- Una voce per personaggio, luogo o concetto, così ognuna può essere attivata da sola.
- Usa le voci sempre attive per il nucleo del mondo, i filtri per i personaggi e i luoghi, e i tag per condividere un lorebook tra più libri.
- Controlla che cosa è stato attivato con **Mostra il prompt** su una parte generata, oppure prova un testo prima di scrivere con l'[Anteprima dell'attivazione](#preview-activation).
- Usa la profondità di scansione con parsimonia: un solo passaggio basta per la maggior parte dei libri, e ogni passaggio può richiamare più lore di quanto volessi.
