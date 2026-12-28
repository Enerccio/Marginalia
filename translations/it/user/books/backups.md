---
label: Backup del libro
order: 50
---

# Backup del libro

Il backup di un libro è un'istantanea di un singolo libro: le sue impostazioni e i suoi prompt, tutte le parti di tutti i rami, i riassunti, i tag e il lorebook. I backup servono per tornare a uno stato precedente della storia, per fare una copia di un libro o per spostare un libro su un'altra installazione di Marginalia o su un altro utente.

I backup dei libri sono separati dai [backup del database](../administration/database-backups.md) che gli amministratori fanno dell'intera installazione.

![La scheda Backup di un libro](../../images/book-backups.png)

<a id="taking-a-backup"></a>

## Creare un backup

Nella scheda **Backup** del libro, fai clic su **Crea un backup**. Il backup compare in cima all'elenco con la sua **Data**, il numero di **Messaggi** (parti) che contiene e il numero di **Immagini** (le [immagini delle parti](story-editor.md#images)) usate dalle sue parti.

I backup possono anche essere creati automaticamente, vedi [più avanti](#automatic-backups).

Un backup contiene l'intero albero della storia, i riassunti e le [annotazioni](annotations.md) delle parti; ripristinarlo, copiare un libro e importare un backup riportano anche le note.

<a id="the-history-of-the-parts"></a>

## La cronologia delle parti

Un backup non contiene la [cronologia delle versioni](version-history.md) delle parti, a meno che tu non lo richieda: seleziona **Includi la cronologia delle versioni** accanto a **Crea un backup** (all'inizio non è selezionata, perché la cronologia può occupare molte volte lo spazio della storia). Ripristinando un backup di questo tipo, come libro o come copia, tornano le versioni con i loro nomi, il ragionamento di quelle generate e il cestino della cronologia; le versioni vengono ridotte al limite del libro in cui arrivano. I backup automatici non hanno mai la cronologia. Ripristinando un backup senza cronologia, ogni parte riceve un'unica prima versione, come per un libro precedente alla cronologia.

<a id="backups-and-folders"></a>

## Backup e cartelle

Un backup ricorda le [cartelle](folders.md) in cui si trovava il suo libro, da quella più in alto in giù, ciascuna con il proprio nome, la descrizione, la lingua e le impostazioni del testo che definisce. **Restore as new book** e **Clona il backup** inseriscono il nuovo libro nella cartella indicata dal backup, se ancora la possiedi; altrimenti, nelle cartelle con gli stessi nomi (quella che hai viene usata così com'è, quella mancante viene creata con le impostazioni che aveva). Un backup senza cartella, o con cartelle che non è possibile creare, viene ripristinato al livello superiore. **Ripristina** su un libro (completo o solo messaggi) mantiene il libro nella sua cartella. I tag di una cartella non sono nel backup. I backup più vecchi vengono ripristinati come prima.

<a id="pictures-in-a-backup"></a>

## Le immagini in un backup

Un backup ricorda **quali immagini** hanno le parti (e le loro didascalie), ma **non i file delle immagini**. Così i backup, compresi quelli automatici, restano piccoli. Le immagini rimangono nelle tue [Risorse](../resources.md). Per portare con te le immagini insieme a un backup, devi includerle quando lo [esporti](#exporting-and-importing).

<a id="restoring-a-backup"></a>

## Ripristinare un backup

Fai clic su **Ripristina** accanto al backup e scegli:

| Opzione | Cosa viene ripristinato |
|---|---|
| **Ripristino completo** | Tutto: nome, descrizione, pubblicazione, prompt e altre impostazioni del libro, tag, modello, protocollo, lorebook e tutte le parti. |
| **Ripristina solo i messaggi** | Solo le parti (tutti i rami) e i riassunti. Le impostazioni, i prompt e il lorebook attuali del libro restano invariati. |

!!!warning
Il ripristino sostituisce **tutte le parti** del libro con quelle del backup. Le parti scritte dopo il backup andranno perse.
Se pensi di poterne avere ancora bisogno, crea prima un backup dello stato attuale.
!!!

La finestra del libro si chiude e si riapre con il libro ripristinato.

Le immagini delle parti ripristinate, e ogni altro file a cui le parti rimandano (per esempio l'audio di un [audiolibro](../extensions/audiobook.md)), sono quelli elencati nel backup, purché tu li abbia ancora nelle [Risorse](../resources.md). Una risorsa che hai eliminato nel frattempo non c'è più nella parte. Il ripristino non riporta indietro i file eliminati, a meno che il backup provenga da un'esportazione con le risorse che hai [importato](#importing-a-backup).

**Modello e protocollo** vengono cercati tra i tuoi provider di inferenza e i tuoi protocolli: prima quello esatto del backup, poi uno con lo stesso nome. Se non esiste né l'uno né l'altro, il libro mantiene il modello o il protocollo attuale.

I **Lorebook** del backup vengono confrontati con i tuoi. Quando esiste un lorebook con lo stesso nome ma con un'identità diversa, Marginalia chiede per ciascuno se **Collega a quello esistente** oppure **Crea nuovo** a partire dal backup. I lorebook che non possiedi affatto possono essere importati (**Importa**) oppure esclusi (**Non importare**).

![Scegliere cosa fare con i lorebook](../../images/lorebook-import.png)

<a id="copying-a-book"></a>

## Copiare un libro

**Clona il backup** crea un nuovo libro a partire dal backup, con un nome che inserisci tu. Il libro originale non viene modificato. Usalo per provare qualcosa di radicale su una copia del libro, o per iniziare un nuovo libro dallo stesso incipit.

Se il backup rimanda a delle risorse (immagini, l'audio di un audiolibro, altri file), Marginalia chiede **Con risorse** o **Senza risorse**:

- *Con risorse* dà al nuovo libro **copie proprie** delle risorse (gli stessi file, nuove voci nelle [Risorse](../resources.md)), così eliminare o sostituire un'immagine in un libro non tocca l'altro. Le risorse che hai eliminato dopo la creazione del backup vengono escluse.
- *Senza risorse* clona solo il testo.

![Clonare con o senza risorse](../../images/backup-clone-images.png)
<a id="exporting-and-importing"></a>

## Esportazione e importazione

**Esporta** scarica il backup come file JSON (`<book name>_backup.json`). Conservalo come copia aggiuntiva, oppure portalo
su un'altra installazione.

Se il backup rimanda a delle risorse, Marginalia chiede se vuoi includerle (le immagini delle parti e ogni altro file citato nei loro dati, come l'audio di un audiolibro):

![Esportazione di un backup che contiene immagini](../../images/backup-export-images.png)

- **Senza risorse** scarica subito il JSON, come sopra. Le risorse vi sono solo richiamate.
- **Con risorse** comprime il backup e tutte le sue risorse in un **file ZIP** (`<book name>_backup.zip`). Una barra di avanzamento
  mostra quanti file sono pronti; il file viene costruito su disco un file alla volta, quindi anche un libro con molti
  file di grandi dimensioni non usa molta memoria. L'audiolibro di un libro lungo pesa centinaia di megabyte: includilo solo quando serve. Quando è pronto, fai clic su **Scarica**. Il file viene conservato solo finché non chiudi
  quella finestra di dialogo.

Se una risorsa non può essere inclusa perché l'hai eliminata o il suo file manca, la finestra di dialogo indica quante ne sono state escluse.

La casella **Includi le impostazioni ereditate nell'esportazione** (attiva per impostazione predefinita, accanto ai pulsanti di esportazione) stabilisce che cosa
il file dice delle impostazioni che il libro riceve dalle sue [cartelle](folders.md#where-the-settings-of-a-book-come-from). Se è attiva, la lingua,
il template principale, il punto di vista, il tempo verbale, lo stile e i prompt che il libro non imposta da sé vengono scritti nel file come
valori propri del libro, presi dalle cartelle in cui si trovava quando è stato creato il backup (prima la più vicina) e poi dalle tue impostazioni, così che il
libro si legga allo stesso modo in un'installazione o in un account che non ha queste cartelle e impostazioni; i valori predefiniti incorporati non vengono scritti.
Se è disattivata, il file contiene solo ciò che il libro imposta da sé. Il file non indica mai in quale cartella si trovi il libro: dove un libro è archiviato è una
scelta locale. (L'esportazione della storia, [Esportare un libro](export.md), scrive solo il testo e non contiene impostazioni.)

Lo ZIP contiene `backup.json` (lo stesso JSON), `resources.json` (l'elenco delle risorse) e i file. Non è
necessario decomprimerlo: entrambi i modi di recuperare un backup accettano sia il `.zip` sia il `.json`.

Ci sono due modi per riportare indietro un file di backup:

- **Importa backup** nella scheda *Backup* aggiunge il file all'elenco dei backup di **questo libro**. Nulla cambia finché non lo
  *Ripristini*.
- **Importa il backup come nuovo libro** nella scheda *Impostazioni* crea un **nuovo libro** a partire dal file.

Entrambi accettano un file `.json` o `.zip`. Il file viene caricato sul server e letto da lì, quindi un backup di grandi dimensioni non
è un problema.

<a id="external-files"></a>

### File esterni

I file che si trovano in una [posizione di archiviazione](../administration/storage-locations.md) dell'amministratore, come i video, non vengono inclusi
nello ZIP. Contiene solo i riferimenti a essi, e Marginalia ti dice quanti sono. Se il libro viene ripristinato sulla stessa installazione dallo stesso
utente, ritrova i file. In qualsiasi altro posto il libro viene ripristinato lo stesso, ma questi file non sono disponibili.

<a id="importing-a-backup"></a>

### Importare un backup

Quando il file è uno ZIP con immagini, le immagini vengono prima aggiunte alle tue [Risorse](../resources.md), e il
backup poi le usa. Un'immagine che hai già (lo stesso file) non viene archiviata di nuovo: viene usata quella esistente, quindi
importare la tua stessa esportazione non aggiunge nulla. Un file JSON senza immagini viene importato così com'è.

Importare **come nuovo libro** dà al nuovo libro **voci proprie** in Risorse, anche quando hai già le stesse
immagini: le voci puntano agli stessi file, quindi lo spazio su disco non viene usato due volte. Se il file non contiene immagini (un semplice
JSON), il nuovo libro riceve copie delle immagini elencate nel file che hai ancora; quelle che non hai
vengono escluse. Tutto ciò che nel file non è un'immagine utilizzabile (non è un PNG, JPEG, GIF o WebP, oppure è troppo grande) viene ignorato.

<a id="importing-a-backup-as-a-new-book"></a>

### Importare un backup come nuovo libro

1. Apri la scheda **Impostazioni** e fai clic su **Importa il backup come nuovo libro**.
2. Inserisci il **Nome del nuovo libro**: il caricamento si attiva quando il nome è stato compilato.
3. Carica il file di backup.
4. Decidi cosa fare dei lorebook, se richiesto.

Il nuovo libro compare nella scheda *Libri*.

<a id="deleting-backups"></a>

## Eliminare i backup

Il pulsante del cestino rimuove un backup definitivamente. I backup automatici non vengono ruotati: restano finché non li elimini.

<a id="automatic-backups"></a>

## Backup automatici

Marginalia può creare un backup da sola mentre scrivi. Imposta il valore predefinito per tutti i libri in
**Impostazioni → General Settings → Backup Strategy**:

| Strategia | |
|---|---|
| **Nessun backup** | Nessun backup automatico. |
| **Dopo N messaggi** | Un backup dopo ogni *N* parti generate. |
| **Dopo N minuti** | Un backup dopo la generazione di una parte, se sono trascorsi almeno *N* minuti dall'ultimo backup automatico. |

Per usare una strategia diversa per un singolo libro, seleziona **Sostituzione per manoscritto** nella sua scheda *Backup* e scegli la
strategia e il numero lì. Deselezionandola, il libro torna al valore predefinito delle *Impostazioni*.

I backup automatici vengono creati solo dopo la generazione di una parte, quindi un libro che ti limiti a leggere non riceve nuovi backup.

<a id="where-backups-are-stored"></a>

## Dove vengono archiviati i backup

Ogni backup è un file JSON nella cartella dei dati di Marginalia:

```
~/.marginalia/data/<your login>/backups/manuscripts/<book id>/
```

Con la [versione Docker](../getting-started/docker-server.md) questa è `./data/data/<login>/...` sull'host. I file
non sono nel database, quindi un [backup del database](../administration/database-backups.md) non li contiene. Includi
l'intera cartella `.marginalia` nei tuoi backup.

Nemmeno i file delle immagini sono nei backup: si trovano nella cartella `data/<your login>/images` accanto a
`backups`. Non sono neppure in un [backup del database](../administration/database-backups.md), vedi lì.
