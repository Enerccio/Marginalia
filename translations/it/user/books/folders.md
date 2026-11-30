---
label: Cartelle
order: 98
---

# Cartelle

Le cartelle ordinano i tuoi libri come le cartelle di un disco ordinano i file. Una cartella contiene libri e altre cartelle, a qualsiasi profondità,
e l'elenco dei libri mostra una cartella alla volta. Una cartella può anche avere delle **impostazioni** (lingua, punto di vista, tempo verbale, stile,
i template e i prompt): i libri al suo interno, e nelle cartelle sottostanti, scrivono usando queste, a meno che non ne abbiano di proprie.
È il motivo principale per usare le cartelle: imposti lo stile di una serie una volta sola, e ogni libro della serie lo adotta.

![La scheda Books con le cartelle](../../images/books-folders.png)

<a id="moving-around"></a>

## Spostarsi tra le cartelle

Sopra i libri, l'elenco mostra le cartelle contenute in quella corrente, nell'ordine delle colonne ordinate. Fai clic sul **nome** di una
cartella per aprirla. Il percorso di pulsanti sopra l'elenco (`Books / Sci-fi / Expanse`) mostra dove ti trovi; fai clic su una sua parte
per tornare lì.

La casella di controllo **Include subfolders** elenca tutti i libri sotto la cartella corrente, a qualsiasi profondità (al livello più alto sono
tutti i tuoi libri), e aggiunge una colonna **Folder** con la posizione di ciascuno. La cartella corrente e la casella di controllo vengono
ricordate, anche quando ricarichi la pagina.

La riga di una cartella mostra quanti libri si trovano al suo interno, a qualsiasi profondità. La riga di un libro mostra le parole e i token del suo
[ramo attivo](branches-and-story-tree.md). I filtri **Name** e **Tags** funzionano sia sulle cartelle sia sui libri
(le cartelle hanno dei tag, vedi [Assegnare tag alle cartelle](#tagging-folders)), nella cartella corrente oppure, con *Include subfolders*, anche sotto di essa.

Il valore **Last Modified** di una cartella segue i suoi libri: quando un libro al suo interno, o in una cartella sottostante, cambia (oppure cambia
una delle sue parti), viene aggiornata anche la cartella. Ordina in base a questa colonna per vedere dove hai scritto per ultimo. Aprire un libro, o spostarlo, non conta.

<a id="what-the-buttons-do"></a>

### Cosa fanno i pulsanti

| Pulsante | |
|---|---|
| **New folder** (intestazione) | Crea una cartella in quella corrente. Il nome non deve essere vuoto, superare i 255 caratteri o contenere una `/`, e non deve coincidere con il nome di un'altra cartella nella stessa posizione (maiuscole e minuscole non contano). |
| l'ingranaggio di una cartella | Le [impostazioni della cartella](#folder-settings). |
| la penna di una cartella | La rinomina. |
| il cestino di una cartella | La elimina, vedi [Eliminare una cartella](#deleting-a-folder). |
| **Move to folder** (un libro) | Sceglie la cartella in cui mettere il libro. |
| la stella di un libro | Lo rende un [preferito](#favorites). |
| **Add Book**, le importazioni | Il nuovo libro finisce nella **cartella corrente**. Un [clone](managing-books.md#cloning-a-book) viene messo accanto all'originale. |

<a id="folder-settings"></a>

## Impostazioni della cartella

L'ingranaggio di una cartella ne apre le impostazioni (la finestra **Organise** ha lo stesso pulsante, tasto `i`):

![Le impostazioni di una cartella](../../images/folder-settings.png)

- **Name**, **Description** e **Tags**.
- **Language**, e gli stessi campi della scheda [Prompts](prompts.md) di un libro: template principale, punto di vista, tempo verbale,
  stile e i prompt.
- **Versions kept per part**: quante versioni precedenti di una parte la [cronologia](version-history.md#how-many-versions-are-kept)
  conserva per i libri nella cartella e nelle cartelle sottostanti. Tra tutti i limiti al di sopra di un libro si applica il più restrittivo.
- **Extension Settings**, quando un'[estensione](../extensions/index.md) caricata ha impostazioni che i libri ereditano, vedi
  [Impostazioni delle estensioni](prompts.md#settings-of-extensions).
- **Phrase watch list**: le frasi che vengono cercate nei libri della cartella, in aggiunta a quelle delle tue impostazioni e delle
  cartelle superiori, vedi [Tenere d'occhio le frasi](annotations.md#watching-for-phrases).

Tutto è facoltativo. Un campo vuoto viene *ereditato*, e lo segnala: il testo grigio nel campo è il valore che eredita,
e la riga sottostante dice da dove proviene. Premi **Save** per salvare la cartella; il nome e la descrizione si possono
cambiare in qualsiasi momento, ma una modifica della lingua o di un'impostazione di testo viene rifiutata mentre un agente lavora su un libro nella
cartella o sotto di essa: il messaggio indica il libro, [metti in pausa o ferma la sua esecuzione](../agents.md) prima.

<a id="where-the-settings-of-a-book-come-from"></a>

### Da dove vengono le impostazioni di un libro

Per ognuna di queste impostazioni, un libro usa il primo di questi valori che non sia vuoto:

1. quello del **libro** stesso (le sue schede *About* e *Prompts*),
2. quello della **cartella** in cui si trova il libro,
3. quello della cartella superiore, e così via fino in cima,
4. quello delle tue **impostazioni utente** (*Settings → Templates*, vedi [Account e impostazioni](../account.md)),
5. il **valore predefinito integrato**.

Un testo vuoto o fatto di soli spazi vale come non impostato. La ricerca avviene quando serve (quando viene generata una parte, creato un riassunto,
riscritta una parte...), e nulla viene copiato nel libro quando lo metti in una cartella: **spostare un libro in un'altra cartella cambia
il modo in cui scrive**, e modificare un'impostazione di una cartella cambia tutti i libri sottostanti che non ne impostano una propria.

La scheda [Prompts](prompts.md#inherited-settings) di un libro lo mostra: sotto ogni campo è indicata la provenienza del suo valore
(*Inherited from the folder "Sci-fi"*, *Inherited from your settings* oppure *Built-in default*).

<a id="language"></a>

### Lingua

La casella **Language** di un libro (nella scheda [About](managing-books.md#the-about-tab)) e di una cartella può essere lasciata vuota,
il che significa *eredita*: il libro prende la lingua della cartella superiore più vicina che ne imposta una, altrimenti l'inglese. Una casella
vuota mostra qual è quella lingua e da dove proviene. La casella ha un pulsante per svuotarla; svuotandola si torna a ereditare (prima
diventava inglese). Tutto ciò che mostra o usa la lingua di un libro usa quella che il libro ha tenendo conto delle sue cartelle: la
sillabazione del testo, l'esportazione e la tabella [Mass Change Language](#mass-changes).

<a id="deleting-a-folder"></a>

## Eliminare una cartella

Il pulsante con il cestino di una cartella chiede cosa fare:

- **una cartella vuota** viene eliminata dopo una conferma;
- **una cartella che contiene libri o cartelle** propone **Move its content to the folder above** (la scelta predefinita) oppure **Delete
  everything in it as well**. La seconda chiede un'ulteriore conferma, indicando il numero di libri e cartelle, e manda i libri nel
  [Trash](../trash.md), da cui puoi recuperarli. La cartella eliminata, invece, non compare nel Trash.

Se una cartella al suo interno ha lo stesso nome di una cartella che si trova in quella superiore, lo spostamento del contenuto verso l'alto viene rifiutato (i nomi sono univoci):
rinomina prima una delle due. Una cartella con un libro su cui sta lavorando un agente non può essere eliminata né spostata, perché le impostazioni di quel
libro cambierebbero durante l'esecuzione.
## Organise

**Organise** (nel menu **Manage** dell'intestazione dell'elenco) apre una finestra con due riquadri, ognuno dei quali mostra una cartella, per spostare e copiare libri e
cartelle dall'uno all'altro senza aprirli uno per uno. Si apre con il riquadro di sinistra sulla cartella in cui ti trovavi e quello di destra
sulla cartella che mostrava l'ultima volta.

![La finestra Organise](../../images/organise-dialog.png)

| Tasto | |
|---|---|
| Left / Right / Tab | L'altro riquadro. |
| Up / Down | Il cursore. |
| Enter | Apre la cartella sotto il cursore. |
| Backspace | Sale di un livello. |
| Space o Insert | Contrassegna la voce sotto il cursore; Shift + Up / Down contrassegna mentre ti sposti. |
| Clic su una casella di spunta | Contrassegna la voce o toglie il contrassegno; **Shift + clic** contrassegna (o libera) tutte le voci comprese tra questa e la casella cliccata in precedenza. |

Una fila di pulsanti in basso agisce su ciò che è **contrassegnato** (oppure, se non c'è nulla di contrassegnato, su ciò che si trova sotto il cursore) e
mostra il relativo tasto tra parentesi:

| Pulsante | Tasto | |
|---|---|---|
| **Copy** | `c` | Copia nella cartella dell'*altro* riquadro. |
| **Move** | `m` | Sposta nella cartella dell'altro riquadro. |
| **New folder** | `n` | Crea una cartella dentro la cartella del riquadro attivo. |
| **Rename** | `Shift+r` | Rinomina la cartella o il libro sotto il cursore. |
| **Delete** | `Delete` | Elimina l'elemento, come nell'elenco. |
| **Folder settings** | `i` | Le [impostazioni](#folder-settings) della cartella sotto il cursore. |
| **Mass Change Model/Protocol**, **Mass Change Language**, **Mass Rename**, **Tag books** | `p`, `l`, `Shift+n`, `t` | Le [modifiche di massa](#mass-changes) per i libri contrassegnati, oppure per i libri della cartella del riquadro attivo (con una propria opzione *Include subfolders*). Dopo una rinomina di massa i riquadri mostrano i nuovi nomi. |
| **Advanced search** | `f` | La [ricerca](managing-books.md#advanced-search) nella cartella del riquadro attivo, volendo con *Include subfolders*. Ogni risultato ha **Show in folder**, che porta il riquadro in quel punto e contrassegna il libro. |
| **Show folder in the list** | `o` | Chiude la finestra e apre la cartella del riquadro attivo nell'elenco dei libri. |

Quando chiudi la finestra, l'elenco dei libri viene riletto, così ciò che hai creato, spostato, copiato, rinominato o eliminato compare subito (se la cartella in cui
si trovava l'elenco non esiste più, si torna al livello principale).

I tasti sono azioni delle [scorciatoie da tastiera](../account.md#keyboard-shortcuts) in *Settings*: puoi cambiarli o rimuoverli
da lì (in modo predefinito non ci sono tasti funzione, perché il Mac e i browser li riservano per sé). I pulsanti mostrano il tasto che hai impostato.

<a id="copying"></a>

### Copiare

La **copia** di un libro è un [clone](managing-books.md#cloning-a-book); la finestra chiede se copiare soltanto il ramo
corrente. La copia di una cartella è una nuova cartella con le impostazioni, la descrizione e i tag dell'originale e le copie di tutti i libri
e le cartelle che contiene. Una copia può richiedere molto tempo, quindi viene eseguita dietro una barra di avanzamento che non si può interrompere. Se fallisce a metà, le
copie già fatte vengono conservate, ognuna completa.

Uno **spostamento** avviene immediatamente e si può annullare spostando di nuovo indietro. Una cartella non può essere spostata dentro se stessa o dentro una sua sottocartella.

<a id="when-a-name-is-taken"></a>

### Quando un nome è già in uso

Quando nella destinazione esiste già una cartella con lo stesso nome, la finestra chiede che cosa fare con quella cartella, con **Apply to all**
per applicare la scelta alle altre:

| Scelta | |
|---|---|
| **Rename** | La cartella riceve un altro nome. |
| **Skip** | Viene lasciata dov'è (e non viene copiata). |
| **Merge** | Il suo contenuto viene messo nella cartella già presente; le cartelle interne con lo stesso nome vengono unite a loro volta. |

I libri non entrano mai in conflitto: i loro nomi possono ripetersi.

<a id="mass-changes"></a>

## Modifiche di massa

Il menu **Manage → Mass changes** dell'elenco (e i pulsanti di Organise) modificano molti libri in una volta sola. **Mass Change
Model/Protocol** assegna ai libri un modello e/o un protocollo, **Mass Change Language** una lingua, **Mass Rename**
aggiunge un prefisso o un suffisso ai loro nomi, sostituisce un testo al loro interno o li numera, **Mass Change Only in the Extended API**
li esclude dall'elenco dei libri dell'API HTTP o li include di nuovo (solo da menu), **Tag books**
e **Tag folders** aggiungono o rimuovono un tag. Vedi [Gestire i libri](managing-books.md#tagging-many-books-at-once). Dall'elenco
agiscono sui libri della cartella corrente, con una propria opzione **Include subfolders**.

<a id="favorites"></a>

## Preferiti

La stella sulla riga di un libro lo rende un **preferito**. Finché ne hai almeno uno, il livello principale mostra la cartella virtuale **Favorites**
(una stella) con i libri preferiti di tutte le tue cartelle. È soltanto una vista: non puoi crearvi libri o cartelle, e togliendo
la stella il libro viene rimosso da questa vista, non dalla sua cartella. I preferiti sono conservati nelle tue impostazioni.

<a id="tagging-folders"></a>

## Assegnare tag alle cartelle

Le cartelle hanno i tag come i libri. **Manage → Mass changes → Tag folders** assegna tag a molte cartelle in una volta sola. I tag di una cartella non
cambiano i tag dei suoi libri e non fanno parte di un [backup](backups.md).

<a id="folders-and-other-features"></a>

## Cartelle e altre funzioni

- **Backup.** Un [backup](backups.md#backups-and-folders) ricorda le cartelle del suo libro, e un file esportato può contenere le
  impostazioni che il libro eredita.
- **Agenti.** Un [agente](../agents.md#agents-and-folders) scrive con le impostazioni delle cartelle del suo libro.
- **Assistente di aiuto.** Se glielo consenti, l'[assistente](../administration/help-assistant.md#your-books) può consultare i tuoi
  libri e le tue cartelle.
- **Telefono.** Il [layout per telefono](../phone.md#books) mostra le stesse cartelle come schede e permette di crearle, rinominarle, configurarle ed eliminarle; Organise e le modifiche di massa si trovano nel menu **⋮** della sua intestazione.
- **Visualizzatore.** Anche il [visualizzatore](publishing.md#folders-in-the-list) elenca le cartelle e si apre in quella che avevi lasciato.
