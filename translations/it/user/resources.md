---
label: Risorse
order: 960
icon: image
---

# Risorse

La scheda **Risorse** elenca i file che hai caricato in Marginalia: le
[immagini delle parti](books/story-editor.md#images) dei tuoi libri e l'audio che estensioni come
[Audiobook](extensions/audiobook.md) salvano insieme ad esse. La scheda è il posto in cui ritrovare un file, ascoltare un audio,
scaricarlo, sostituirlo con uno migliore senza toccare i libri che lo usano e eliminare ciò che non ti
serve più.

![La scheda Risorse](../images/resources-tab.png)

I file sono raggruppati in base a ciò che li usa: ogni riga della tabella è un oggetto (per esempio una parte di un libro,
`ChatMessage #123`) con il numero dei suoi file, la loro dimensione totale e la data del più recente. Fai clic sulla freccia nella
riga per aprire l'oggetto e vedere i suoi file. La tabella si carica mentre scorri e mentre apri un gruppo, così resta veloce
anche con migliaia di file. Fai clic sull'intestazione di una colonna per ordinare in base ad essa: i gruppi e i file al loro interno la seguono; per impostazione predefinita i più recenti
vengono per primi.

| Riga / colonna | |
|---|---|
| **Usato da** | L'oggetto a cui sono stati aggiunti i file. *niente* raggruppa i file che non sono usati da nulla. *(gone)* dopo il nome significa che l'oggetto è stato eliminato o non esiste più, quindi probabilmente i file non servono più: la [pulizia](administration/cleanup.md) dell'amministratore li rimuove quando nient'altro li usa. All'interno di un gruppo: una piccola anteprima di un'immagine e il nome del file così come è stato caricato. |
| **Tipo** | Il tipo del file, per esempio `image/png`. *File esterno* indica un file che non si trova nella cartella dei dati ma in una [posizione di archiviazione](administration/storage-locations.md) dell'amministratore; non può essere aperto finché quel disco non è presente. |
| **Dimensione** | La dimensione del file; per un gruppo, la somma dei suoi file. |
| **Creato** | Quando il file è stato caricato; per un gruppo, il file più recente. |

Questa è una nota che resta a tua disposizione. Un'immagine continua a funzionare anche dopo che la parte a cui era stata aggiunta non esiste più, e la stessa immagine può
essere usata da più parti (per esempio dopo che hai [creato un ramo](books/branches-and-story-tree.md)
della storia, il ramo ha le stesse immagini della parte da cui è stato creato); la pulizia conserva un file finché una qualsiasi parte
lo usa ancora.

<a id="play"></a>

## Riproduci

Un file di tipo audio (`audio/mpeg`, `audio/wav`...) ha un pulsante **Riproduci** (triangolo) davanti agli altri pulsanti.
Riproduce il file nella pagina; il pulsante diventa **Pausa** durante la riproduzione e torna a Riproduci quando lo fermi o
quando l'audio finisce. Viene riprodotto un solo file alla volta: avviarne un altro ferma quello in corso.

<a id="download"></a>

## Scaricare

Il pulsante di download (freccia verso il basso) nella riga salva il file sul tuo computer.

<a id="replace-the-content"></a>

## Sostituire il contenuto

Il pulsante di caricamento nella riga apre una finestra in cui scegli un nuovo file. Il nuovo contenuto viene salvato come nuovo file e
la voce ora punta a quello, quindi **tutto ciò che usa la voce mostra il nuovo contenuto**; non devi modificare
le parti. Usalo per sostituire un'immagine con una versione migliore o per correggere un caricamento sbagliato.

- Un'immagine può essere sostituita solo da un'immagine (PNG, JPEG, GIF o WebP, fino a 10 MB, come quando
  [aggiungi immagini](books/story-editor.md#images)).
- Il nome della voce diventa il nome del nuovo file.
- Il file precedente non viene eliminato dalla cartella dei dati, vedi [sotto](#what-delete-does).
- Il nuovo file di una voce esterna viene salvato nella cartella dei dati; il file esterno resta così com'è.

![Sostituzione del contenuto di una risorsa](../images/resources-replace.png)

<a id="deleting"></a>

## Eliminare

Il pulsante cestino nella riga elimina un file. Per eliminarne diversi, selezionali nella prima colonna e scegli
**Elimina i selezionati** sopra la tabella. Selezionando un gruppo (la riga di un oggetto) si eliminano tutti i suoi file. La casella nell'intestazione seleziona tutti i gruppi. Marginalia chiede conferma prima di eliminare.

<a id="what-delete-does"></a>

### Cosa fa l'eliminazione

- Il file scompare dalla tabella e dalle parti che lo usano: una parte semplicemente non mostra più alcuna immagine. Il testo,
  i riassunti e le esportazioni della parte non cambiano.
- La voce viene solo **contrassegnata come eliminata**. La [pulizia](administration/cleanup.md) nell'amministrazione la rimuove
  definitivamente dal database.
- **Il file resta nella cartella dei dati** (`data/<your login>/images`), anche dopo la pulizia. Eliminare una risorsa
  non libera di per sé spazio su disco: un amministratore rimuove i file che nulla usa più nella
  scheda [Resource Files](administration/resource-files.md) dell'amministrazione.
- Finché la pulizia non rimuove la voce, puoi recuperarla dal [Cestino](trash.md): il file è ancora nella cartella dei dati,
  quindi l'immagine torna a funzionare. Dopo la pulizia solo un [backup dell'intero database](administration/database-backups.md)
  fatto in precedenza contiene la voce; il file in sé è ancora nella cartella.
