---
label: Convertitore
order: 16
---

# Convertitore

!!!
Prima della versione 1.6.0 questa estensione si chiamava *SillyTavern Converter*. È cambiato solo il nome: i suoi file, i dati salvati con i tuoi libri e i layout salvati sono gli stessi.
!!!

Riscrivi come racconto una chat di gioco di ruolo di [SillyTavern](https://github.com/SillyTavern/SillyTavern), turno per turno: carica la
chat (o una conversazione di [LM Studio](https://lmstudio.ai)) in un libro, lascia che il modello la suddivida in *dettagli del turno* usando la chat e il lore del libro, e inserisci ogni turno
nel nuovo modulo del turno del racconto con un clic.

La fonte non deve per forza essere una chat: il convertitore può anche prendere le parti di un altro tuo libro (da un file di backup o
dal libro stesso) e darti le loro istruzioni una per una, per [riscrivere un libro](#redrafting-a-book).

Per creare un libro direttamente da una chat (ogni messaggio, oppure ogni coppia utente-assistente, una parte), vedi
[Importare da SillyTavern](../books/managing-books.md#importing-from-sillytavern). Il convertitore serve per l'altro percorso: tieni la
chat accanto a te e scrivi di nuovo il racconto, con il modello, a partire da istruzioni ricavate dalla chat.

!!!
Il Convertitore funziona anche nel [layout per telefono](../phone.md#extensions), vedi [Su un telefono](#on-a-phone).
!!!

<a id="the-converter-tab"></a>

## La scheda Converter

La barra laterale sinistra dell'[editor del racconto](../books/story-editor.md) ha una scheda **Converter** (testo piccolo; la scheda scorre
quando la barra laterale è bassa). Sopra le sue due liste c'è la sezione **Converti in dettagli del turno**, chiusa finché non la apri, in modo che
le liste abbiano più spazio. Contiene:

| | |
|---|---|
| **Modello** e **Protocollo** | Con cosa lavora la bacchetta. Partono dal modello e dal protocollo del libro; la scelta viene salvata con il libro. |
| **Da**, **A** | L'intervallo di messaggi su cui lavora la bacchetta. Scrivi i numeri, fai clic nella chat oppure usa **Tutti**. |
| Conteggio dei token | Quanti token occupa la richiesta: i messaggi dell'intervallo più il prompt e il lore (contato una sola volta). Usalo per mantenere l'intervallo entro il contesto del modello. |
| **Converti l'intervallo** | La bacchetta: chiede al modello i dettagli del turno dell'intervallo. Diventa **Interrompi** mentre il modello lavora. |
| Pulsante con la penna | Modifica il prompt della bacchetta (variabili `{{backgroundLore}}`, `{{chat}}`, `{{firstMessage}}`, `{{lastMessage}}`, `{{previousTurn}}`), con un pulsante **Predefinito**. |
| **Allinea ai turni** | Sposta l'intervallo ai confini dei turni, vedi sotto. Viene salvato con il libro. |
| **Modalità automatica** | Mostra i controlli che convertono tutto l'intervallo a lotti, vedi sotto. |

<a id="align-to-turns"></a>

### Allinea ai turni

Un turno del racconto è formato dai messaggi dell'utente (le istruzioni) seguiti dal messaggio del personaggio. Con **Allinea ai
turni** selezionato, ogni intervallo che scegli (facendo clic, scrivendo i numeri o con **Tutti**) viene spostato ai confini dei turni:
l'inizio torna al primo messaggio del suo turno, e la fine torna all'ultimo messaggio del personaggio che la precede,
così l'intervallo non finisce mai su un messaggio dell'utente che appartiene al turno successivo. La fine della chat resta dov'è. Un
intervallo che si trova interamente nei messaggi dell'utente prima di una risposta viene esteso in avanti fino a quella risposta.

<a id="auto-mode"></a>

### Modalità automatica

**Modalità automatica** mostra una riga con **Messaggi per lotto**, il pulsante **Converti a lotti** e il numero di richieste che ne risultano,
con i token che occupano in tutto. Il pulsante divide l'intervallo attuale in lotti di quel numero di messaggi e li invia
al modello uno dopo l'altro (dopo aver chiesto conferma), proprio come fa la bacchetta per un solo intervallo. Con **Allinea ai turni** ogni
lotto termina alla fine di un turno (l'ultimo messaggio del personaggio entro la dimensione, oppure la fine del turno quando è più lungo
della dimensione), così nessun turno viene spezzato in due; senza questa opzione i lotti vengono tagliati esattamente in base al numero, e un turno
sul confine può essere diviso in due.

Mentre procede, la chat mostra il lotto a cui è arrivato, la riga di stato indica quale lotto su quanti, e il pulsante diventa
**Interrompi**. I dettagli del turno di ogni lotto vengono salvati non appena è terminato, come con la bacchetta (i turni che toccano l'intervallo
e che non hai selezionato vengono sostituiti). Quando tutti i lotti sono terminati, l'intervallo torna com'era e si apre la scheda
**Dettagli del turno**. Un lotto la cui risposta non è utilizzabile (vuota, o non corrispondente a quanto richiesto) viene inviato di nuovo, fino a tre volte in tutto. Quando interrompi, o un lotto continua a fallire, la notifica ne indica il motivo e l'intervallo è ciò che resta, così puoi proseguire da lì.

<a id="what-a-range-continues-from"></a>

### Da dove riprende un intervallo

Il prompt comunica al modello i dettagli dell'ultimo turno che termina prima dell'intervallo (l'ambientazione della scena, il personaggio POV, i personaggi presenti
e le istruzioni, in `{{previousTurn}}`), così i turni dell'intervallo restano nella stessa scena finché
la chat non la cambia. Il personaggio del punto di vista viene scelto per ogni turno in base ai suoi messaggi: quello di cui raccontano i pensieri. È così che un lotto della modalità automatica continua da quello precedente: i dettagli del turno di
un lotto vengono salvati prima che venga inviato il successivo. Quando prima dell'intervallo non c'è alcun turno, questa parte del prompt viene omessa.

<a id="the-chat"></a>

## La chat

Carica il file `.jsonl` di una chat (in SillyTavern si trova in `data/<user>/chats/<character>/`, oppure esportalo dalla
chat), o una conversazione di LM Studio (`<number>.conversation.json` nella cartella `.lmstudio/conversations` della tua cartella home). I
due tipi si distinguono da ciò che c'è nel file. La chat non deve avere ramificazioni: di ogni messaggio viene letto lo swipe che era visualizzato (in LM Studio la versione
che era visualizzata), mentre i messaggi di sistema nascosti e quelli vuoti vengono tralasciati; il prompt di sistema di una conversazione di LM Studio, il suo ragionamento
e le chiamate agli strumenti non sono messaggi della chat. Se la tua chat ha ramificazioni, importa prima quella che vuoi riscrivere (vedi
[Importare da SillyTavern](../books/managing-books.md#importing-from-sillytavern) per unire le ramificazioni in un albero).

La scheda **Chat** è una tabella dei messaggi: una casella di controllo, il numero e il messaggio, con il nome di chi lo ha detto in grassetto sopra il
testo (i messaggi dell'utente sono contrassegnati con `»`).

- Seleziona la casella di un messaggio che hai già esaminato, così puoi vedere cosa resta da fare. Il pulsante con la doppia freccia
  sopra la tabella scorre fino al prossimo messaggio non selezionato (dopo quello che hai selezionato o cliccato per ultimo, ricominciando dall'
  inizio quando arriva alla fine).
- **Fai clic** su un messaggio per renderlo l'intervallo, **Shift+clic** su un altro per estendere l'intervallo fino a esso. L'intervallo è
  evidenziato e il conteggio dei token lo segue.
- **Rinomina nomi** assegna ai personaggi altri nomi, vedi sotto.
- Il pulsante con la croce sopra la tabella rimuove dal libro la chat e i dettagli del turno (dopo aver chiesto conferma).

![La scheda Converter con una chat e l'intervallo scelto](../../images/plugin-stconverter-chat.png)

<a id="rename-names"></a>

### Rinomina nomi

Quando i personaggi hanno nel tuo racconto nomi diversi da quelli della chat (per esempio perché li hai cambiati durante
l'[importazione del lore](../lorebooks/import-export.md#renaming-characters)), premi **Rinomina nomi** sopra i messaggi. Ogni riga contiene un vecchio nome,
scelto dalla lista (chi parla nella chat, e i personaggi dei dettagli del turno) o scritto a mano, e il suo nuovo nome. **Salva** cambia i nomi
subito nei messaggi e nei dettagli del turno che hai, anche in quelli selezionati, e il modello riceve i messaggi con i nuovi nomi; non occorre
caricare o convertire di nuovo nulla.

- Un vecchio nome viene sostituito ovunque compaia come parola intera, senza distinzione tra maiuscole e minuscole. Aggiungi una riga per ogni forma usata dalla chat (*Alice Liddell* e *Alice*).
- **Aggiungi le ridenominazioni del lorebook** aggiunge le ridenominazioni fatte quando è stato importato il lore del libro. Il pulsante è presente quando il lorebook del
  libro (o uno dei suoi sotto-lorebook) contiene le voci che l'importazione crea con **Informa il modello delle ridenominazioni**.
- I vecchi nomi sono sempre quelli del file, che resta così com'è: cambia una riga per dare a un personaggio un altro nome, rimuovila per riavere il
  vecchio nome.

Le ridenominazioni vengono salvate con il libro, anche per la prossima chat che carichi. Funzionano allo stesso modo per le parti di un libro.
<a id="turn-details"></a>

## Dettagli del turno

Usa la bacchetta e si apre la scheda **Dettagli del turno** con quello che il modello ha preparato, nell'ordine della chat. Una riga è un turno:
i messaggi da cui è composto e, in un unico elemento, l'ambientazione della scena, il personaggio POV, i personaggi presenti e
le istruzioni, ciascuno sotto una riga in grassetto con il proprio nome.
Al modello viene detto di coprire ogni messaggio dell'intervallo esattamente una volta; i numeri fuori dall'intervallo vengono riportati entro i suoi limiti.

- **Fai clic su una riga** per aprire il modulo del *nuovo turno* della storia e copiarvi tutti e quattro i campi del turno. Modifica ciò
  che vuoi e genera. (La casella di controllo di una riga e il pulsante di eliminazione non aprono il modulo.)
- Spunta la casella di un turno che hai già usato; la doppia freccia porta al turno successivo non spuntato.
- Il pulsante di unione di un turno **lo unisce al turno successivo**: si apre un modulo con i dettagli di entrambi già riuniti (le
  ambientazioni della scena e le istruzioni una sotto l'altra, i personaggi presenti di entrambi, il personaggio POV del primo; quando
  il secondo turno ne ha un altro, il modulo lo segnala). Modifica ciò che non va e premi **Unisci**
  (oppure <kbd>Ctrl/Cmd+Enter</kbd>): le due righe diventano una sola che copre i messaggi di entrambe, spuntata solo se lo erano entrambe.
- Le frecce di un turno **lo spostano su o giù** nell'elenco, per scrivere i turni in un ordine diverso da quello della chat (un turno
  conserva i messaggi che copre). I turni creati dalle parti di un libro non possono essere spostati: il loro ordine è quello delle parti.
- Eseguire di nuovo la bacchetta su un intervallo **sostituisce** i turni precedenti che toccano l'intervallo, tranne quelli spuntati; i nuovi
  turni vanno al loro posto nell'ordine della chat e l'ordine che hai creato spostando i turni viene mantenuto.
- **Ricomincia** elimina tutti i dettagli del turno, anche quelli spuntati (dopo aver chiesto conferma), e sceglie l'intera chat come intervallo, per convertirla
  di nuovo, ad esempio con un altro prompt o un altro modello. La chat con le sue spunte, i nomi cambiati, il prompt e il modello restano.

![I dettagli del turno preparati dal modello](../../images/plugin-stconverter-turns.png)

<a id="redrafting-a-book"></a>

## Riscrivere un libro

Per riscrivere un libro, parte per parte, carica quello vecchio come sorgente. Finché non ha una sorgente, la scheda mostra **Carica una chat**, **Carica un backup** e
**Scegli un libro**:

- **Scegli un libro** apre un elenco dei tuoi libri (escluso quello in cui ti trovi). Vengono caricate le parti del ramo su cui si trova il libro,
  dalla prima parte fino a quella a cui il libro è arrivato ora.
- **Carica un backup** accetta un file di backup di un libro: il JSON, lo `.zip` con le immagini, o un file che hai scaricato dai
  [backup](../books/backups.md) di un libro. Il backup viene solo letto, nulla viene ripristinato. Il ramo è quello su cui si trovava il libro
  quando è stato creato il backup.

Di ogni parte il convertitore conserva le istruzioni, l'ambientazione della scena, il personaggio POV, i personaggi presenti e il testo della parte,
e nient'altro (niente riassunti, lorebook, ragionamento, immagini, altri rami o impostazioni), così un libro lungo resta leggero.
Un libro senza parti non carica nulla, e un backup le cui parti non risalgono alla prima parte viene rifiutato perché danneggiato.

La scheda ha quindi due elenchi, come con una chat ma senza la bacchetta (il libro ha già le sue istruzioni, perciò la sezione **Convert
to turn details** non c'è):

- **Parti** è il testo di ogni parte, con la stessa casella di controllo e la freccia verso la parte successiva non spuntata. Leggi il vecchio testo accanto
  alla storia che stai scrivendo.
- **Dettagli del turno** ha una riga per parte con l'ambientazione della scena, il personaggio POV, i personaggi presenti e le istruzioni.
  **Fai clic su una riga** per inserirli nel modulo del nuovo turno della storia, come con una chat, e genera la nuova parte. Spunta i
  turni che hai completato. Due turni possono essere **uniti** come con una chat (il pulsante di unione del primo), per scrivere due parti
  del vecchio libro come una sola; i turni uniti vengono conservati con il libro.

Con un libro viene conservata una sola sorgente. Per caricarne un'altra, rimuovi quella attuale con la croce (dopo aver chiesto conferma); così
dimentichi anche le spunte fatte su di essa.

<a id="on-a-phone"></a>

## Su un telefono

Nel layout per telefono la scheda **Convertitore** si trova nel pannello laterale della storia, accanto allo schema e alle altre schede delle estensioni (apri il
pannello con il pulsante in alto a sinistra nella storia). Tutto quanto sopra funziona allo stesso modo, con queste differenze:

- Non c'è il tasto Shift, quindi **l'intervallo si sceglie con due tocchi**: tocca un messaggio per iniziare l'intervallo, tocca un altro per concluderlo (l'intervallo va
  dall'uno all'altro, in qualunque ordine); il tocco successivo inizia un nuovo intervallo. Puoi anche digitare **Da** e **A** oppure usare **Tutte**.
- I dettagli del turno non hanno una colonna per i numeri dei messaggi: sono la prima riga di ogni turno (**Msg**).
- **Tocca un turno** e il pannello si chiude e si apre il modulo del nuovo turno della storia con i quattro campi già compilati.
- La scheda è più comoda da usare in orizzontale; le finestre di dialogo (il prompt della bacchetta, la scelta di un libro) si adattano allo schermo.

<a id="storage"></a>

## Archiviazione

Il file caricato viene archiviato come una [risorsa](../resources.md) tua (una chat di SillyTavern può pesare megabyte, con tutto
ciò che SillyTavern aggiunge ai messaggi), collegata al libro. Le parti di un libro vengono archiviate allo stesso modo come un piccolo file
JSON (`<book name>.redraft.json`) con le istruzioni e il testo; il libro conserva solo le spunte. Le spunte, i dettagli del turno, i nomi cambiati, il modello e il prompt sono archiviati negli
attributi del libro, quindi si trovano nei [backup del libro](../books/backups.md) e nelle copie.

!!!warning
Il file della chat non è nei backup del libro, e una copia di un libro punta allo stesso file. Dopo un ripristino le spunte e i dettagli
del turno ci sono, ma il convertitore chiede di nuovo la chat (carica lo stesso file; questo sostituisce i dettagli del turno
e le spunte). Lo stesso vale per le parti di un libro: carica di nuovo il libro o il backup e spunta di nuovo. Rimuovere la sorgente
con la croce elimina la risorsa.
!!!
