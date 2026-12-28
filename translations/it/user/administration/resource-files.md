---
label: File di risorse
order: 85
---

# File di risorse

I file delle [risorse](../resources.md) (le immagini che gli utenti allegano alle parti della storia, i file caricati) sono salvati nella
cartella dei dati di ogni utente, in `data/<login>/images` e `data/<login>/resources`. Eliminare una risorsa, o sostituirne il
contenuto, modifica solo il database: il file resta sul disco e né la [pulizia](cleanup.md) né altro
lo rimuove. **File di risorse** trova i file che non sono più usati da nulla, permette di scaricarli e li elimina dal
disco per recuperare spazio.

<a id="cleaning-up-the-files"></a>

## Pulire i file

1. Apri la scheda **File di risorse** della pagina di amministrazione e fai clic su **Scansiona i file**. Una barra di avanzamento mostra le cartelle in lettura.
   Non viene modificato nulla.
2. La tabella elenca i file **a cui nessuna risorsa fa riferimento**: il percorso (`<user folder>/images/<file>`), la dimensione e la data
   dell'ultima modifica. Tutti sono selezionati. Deseleziona quelli che vuoi conservare; **Seleziona tutto** e **Deseleziona tutto** modificano
   l'intera selezione, e la freccia nell'intestazione della prima colonna fa lo stesso. Una riga sopra la tabella indica quanti file
   sono inutilizzati, la loro dimensione e quanti sono selezionati.
3. Facoltativamente, fai clic su **Scarica come ZIP** per ottenere i file selezionati in un unico archivio (le voci hanno come nome il loro percorso), oppure sulla
   freccia in una riga per scaricare un singolo file. È la copia di sicurezza da conservare prima di eliminare.
4. **Elimina i selezionati** rimuove dal disco i file selezionati dopo la tua conferma. **Chiudi** svuota la tabella senza
   eliminare nulla.

![La scheda File di risorse dopo una scansione](../../images/admin-resource-files.png)

!!!warning
I file eliminati non si possono recuperare. Nel dubbio, scaricali prima come ZIP.
!!!

<a id="what-counts-as-used"></a>

## Cosa conta come usato

Un file è usato quando **qualsiasi risorsa di qualsiasi utente vi fa riferimento**, anche se eliminata: una risorsa nel
[Cestino](../trash.md) può essere ripristinata, e la sua immagine deve tornare a funzionare. Quindi i file delle risorse eliminate vengono elencati
solo dopo che la [pulizia](cleanup.md) ha rimosso le risorse dal database, insieme ai file dei contenuti che sono stati
sostituiti (il vecchio file resta lì) e ai file lasciati da caricamenti non riusciti.

I file vengono confrontati per nome (un identificatore casuale), nelle cartelle di tutti gli utenti, anche nelle cartelle `<login>-deleted` degli
utenti eliminati: i loro file restano *in uso* finché la pulizia non elimina definitivamente l'utente e le sue risorse.

Vengono scansionati anche i file che Marginalia ha salvato nelle [posizioni di archiviazione](storage-locations.md) gestite; la tabella mostra il nome della
posizione davanti al percorso. Un file in queste posizioni viene elencato solo quando ha almeno un'ora, così un caricamento ancora in corso è al sicuro. Le posizioni
collegate, e quelle il cui disco non è presente, non vengono mai toccate.

Per il resto, vengono lette solo le cartelle `images` e `resources` delle cartelle nella cartella dei dati, nient'altro (i backup del database,
gli spazi di lavoro degli agenti e così via non vengono toccati).

Un file che un utente carica dopo la scansione non viene eliminato: **Elimina i selezionati** legge di nuovo il database e conserva i file a cui
le risorse fanno riferimento nel frattempo (il messaggio indica quanti file sono stati conservati).

La scansione legge la cartella dei dati, il che può richiedere un po' di tempo con molti file; **Interrompi** sulla barra di avanzamento la annulla.
