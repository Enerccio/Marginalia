---
label: Lore Generator
order: 10
---

# Lore Generator

Permette al modello di scrivere per te il contenuto di una [voce del lorebook](../lorebooks/entries.md). Legge il lore che hai già, così la nuova voce si inserisce nel mondo, e compatta il risultato nella forma breve e densa in cui le voci del lore funzionano meglio.

!!!
Il Lore Generator funziona nel [layout per telefono](../phone.md#extensions): il pulsante con la bacchetta è nella riga di una voce, e la finestra ha il prompt sopra il risultato.
!!!

<a id="opening-the-generator"></a>

## Aprire il generatore

Con l'estensione installata, ogni riga dell'editor del lorebook ha un pulsante con la bacchetta (**Genera una voce del lore**). Apre il generatore per quella voce. Se la voce ha già un contenuto, la finestra di dialogo lo segnala in alto: copiare il risultato nella voce sostituisce il contenuto.

Altre estensioni possono aprire la stessa finestra per un testo proprio: **Scrivi con il generatore di lore** nella finestra di dialogo di un [NPC temporaneo](temporary-npcs.md). Il modello allora vede tutto il lore del libro, e **Usa il testo** prende il posto di **Copia nella voce del lore**: restituisce il testo compattato a quella finestra di dialogo e chiude la finestra. Nulla viene ricordato con una voce del lore.

Anche l'[editor a schermo intero](../lorebooks/lorebooks.md#editing-in-full-screen) ha la bacchetta: in ogni riga del suo elenco di voci, e come **Genera una voce del lore** nella riga del nome di una scheda di voce. Ciò che copi nella voce compare subito nella sua scheda. Aperto da un libro (la sua scheda *Lorebook*, o la scheda lorebook della storia), l'editor conosce il libro, quindi è il libro a pagare il modello come nella pagina del lorebook.

Il generatore parte con il tuo **Modello predefinito** e il tuo **Protocollo predefinito** da *Impostazioni*, vedi [Account e impostazioni](../account.md). Gli elenchi **Modello** e **Protocolli** sotto l'intestazione della finestra di dialogo permettono di usare un altro modello o protocollo per questa generazione (la scelta non viene salvata); il protocollo è facoltativo. Senza un modello mostra solo un avviso.

![Il lore generator](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## Cosa vede il modello

Le due scelte in cima alla finestra di dialogo decidono quale lore entra nella richiesta:

| Scelta | |
|---|---|
| **Lorebook attuale** (predefinito) / **Tutto il lore** | Solo le voci del lorebook in cui si trova la voce, ignorandone i [sotto-lorebook](../lorebooks/lorebooks.md); oppure le voci di quel lorebook insieme a tutti i suoi sotto-lorebook. |
| **Only up to position (n)** (predefinito) / **Tutte le voci** | *n* è l'ordine della voce. Vengono mostrate solo le voci che la precedono (un ordine più basso, oppure lo stesso ordine e creata prima), così il modello costruisce su ciò che esiste già e non riceve lore scritto dopo la voce. *Tutte le voci* mostra tutto. |

La voce che stai generando non è mai inclusa, con o senza contenuto. Che altre voci o lorebook siano abilitati, i loro tag e filtri e la loro modalità di inserimento vengono ignorati: ciò che scegli qui è ciò che viene inviato, nell'ordine in cui le voci vengono inserite in un prompt. I template delle voci vengono elaborati come al solito.

<a id="prompts"></a>

## Prompt

Il prompt di generazione è ciò che chiedi al modello di scrivere. I prompt sono elencati nella casella accanto alle scelte, nella stessa riga in alto; il testo di quello selezionato è nell'area di testo a sinistra, e puoi modificarlo per una singola generazione senza salvare. Le due metà della finestra di dialogo sono separate da un divisore che puoi trascinare.

| Pulsante | |
|---|---|
| **Salva** | Salva il testo con il nome selezionato. |
| **Salva come** | Chiede un nome e salva il testo come nuovo prompt (o ne sostituisce uno con quel nome, dopo aver chiesto). |
| **Elimina** | Elimina il prompt selezionato. Quando viene eliminato l'ultimo, torna il prompt integrato `DEFAULT`. |

Il prompt integrato ha dei segnaposto tra parentesi (l'argomento, i dettagli da includere, la lunghezza, la struttura): compilali prima di eseguirlo. I prompt appartengono al tuo account, e quello che hai usato per ultimo viene selezionato di nuovo alla successiva apertura della finestra di dialogo.

<a id="managing-the-prompts-in-the-settings"></a>

### Gestire i prompt nelle impostazioni

*Impostazioni → Extension Settings → Lore Generator* elenca tutti i tuoi prompt di generazione con la prima riga di ciascuno. Selezionane uno per modificarne il testo sotto l'elenco. **Nuovo** aggiunge un prompt vuoto con un nome che indichi, **Rinomina** cambia il nome (il prompt mantiene il suo posto e resta quello usato per ultimo se lo era), **Duplica** copia il prompt selezionato subito sotto di sé come *nome (copy)*, ed **Elimina** lo rimuove dopo aver chiesto conferma; quando viene eliminato l'ultimo, torna il prompt integrato `DEFAULT`. Come le altre impostazioni, le modifiche vengono memorizzate quando fai clic su **Salva** nella pagina delle impostazioni.

<a id="generation-and-compaction"></a>

## Generazione e compattazione

Il lato destro ha due schede.

**Generazione** - **Esegui la generazione** invia il lore seguito dal prompt di generazione. La risposta compare man mano che viene scritta, con il ragionamento del modello (quando ne dà) in una sezione *Processo di ragionamento* sopra di essa. **Interrompi** (al posto di *Esegui la generazione*) la termina in anticipo; ciò che è stato scritto fino a quel momento viene conservato.

**Compattazione** - disponibile una volta che esiste una generazione. **Esegui la compattazione** invia lo stesso lore seguito dal prompt di compattazione, con il testo generato al suo interno, e il modello lo condensa in una voce compatta. Il prompt di compattazione si imposta in *Impostazioni → Extension Settings → Lore Generator*; quando è vuoto, viene usato quello integrato (elimina la prosa e conserva i fatti). Eseguire di nuovo la generazione scarta la compattazione.

![La compattazione di una voce generata](../../images/plugin-loregenerator-compaction.png)

Mentre il modello lavora, tutti i controlli sono bloccati tranne **Interrompi**; non puoi nemmeno chiudere la finestra di dialogo.

<a id="remembered-per-entry"></a>

### Ricordato per voce

Quando usi **Copia nella voce del lore**, le opzioni di quella generazione vengono memorizzate con la voce: il testo del prompt, quale prompt salvato lo ha originato, le scelte su lore e voci e le categorie di nomi selezionate. Riaprire il generatore per quella voce le ripristina, con la precedenza sul prompt che hai usato per ultimo e sulle tue categorie di nomi salvate. Una voce in cui non è mai stato generato nulla si apre con i valori predefiniti consueti. Le opzioni appartengono alla voce, quindi viaggiano con i backup e le esportazioni del lorebook.

<a id="tools"></a>

### Strumenti

Quando è installata una suite di [strumenti per il modello](tools.md) (nomi dal [Name generator](name-generator.md) o dal [Name provider](name-provider.md), luoghi dal [Place provider](place-provider.md)), la riga in alto ha un pulsante **Strumenti**. Apre la finestra in cui scegli quali suite, e per quelle con categorie quali categorie, il modello può usare; vedi [Strumenti per il modello](tools.md) per come funziona. Finché qualcosa è selezionato il modello può chiamare gli strumenti durante la generazione (non la compattazione), e il suggerimento di ciascuna suite che riceve viene aggiunto alla fine del prompt di generazione. La scelta viene salvata con il tuo account e con la voce.

<a id="attachments"></a>

### Allegati

Sotto il prompt puoi aggiungere file che il modello deve guardare: immagini di riferimento, una mappa, una scheda personaggio. Trascinali sull'area di caricamento, sceglili, oppure incollali nel prompt con Ctrl+V (uno screenshot o un file copiato diventa un allegato; il testo incollato viene inserito come al solito). Fino a 20 MB ciascuno. Sono elencati con nome, tipo e dimensione, e il pulsante del cestino ne rimuove uno. Vengono inviati con la generazione, non con la compattazione, e puoi aggiungerli ed eliminarli solo mentre non è in corso alcuna generazione.

Se il modello può usarli dipende dal modello e dal [provider di inferenza](../inference-providers.md): le immagini vengono inviate come immagini, l'audio solo come WAV o MP3, gli altri file come file. Quando il provider rifiuta un allegato, ricevi un messaggio e non viene generato nulla.

<a id="copying-the-result"></a>

## Copiare il risultato

**Copia nella voce del lore** è disponibile quando la compattazione ha un risultato. Il testo compattato diventa il **contenuto** della voce, e il testo generato prima della compattazione finisce nella sua **nota**. Entrambi vengono sostituiti. Se la compattazione è un unico blocco di codice (il prompt integrato lo richiede, per rendere il testo facile da copiare), il blocco di codice attorno viene rimosso. Il lorebook viene aggiornato, e la finestra di dialogo resta aperta; **Esci** la chiude.
<a id="commands"></a>

## Comandi

Il generatore funziona anche senza la finestra di dialogo, come tre [comandi](../commands/index.md) per la riga di comando e per gli [agenti](../agents.md). Eseguono gli stessi due passaggi della finestra di dialogo e, come essa, non memorizzano nulla: restituiscono il testo, e inserirlo in una voce (ciò che fa **Copia nella voce del lore**) spetta al chiamante, quindi tutti e tre si limitano a leggere. Il lorebook e la voce vengono indicati per numero, come in `/list-lorebooks` e `/list-lore-entries`; il modello è il tuo modello e protocollo predefiniti.

| Comando | Cosa fa |
|---|---|
| `/list-lore-templates [template]` | Elenca i tuoi prompt di generazione salvati (nome, lunghezza, inizio del testo) e quello usato per ultimo. Con un nome restituisce il testo completo di quel prompt. |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | Genera un testo con il lore del lorebook, lo compatta (come `/compact-lore-entry`) e restituisce il testo compattato; con `compact` `false` restituisce il testo generato così com'è. Il testo inviato è un template seguito dal prompt del chiamante (vedi sotto). Con `images` il modello guarda anche le immagini, come con gli allegati della finestra di dialogo. |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | Compatta il testo con lo stesso lore e restituisce il risultato, senza il blocco di codice attorno. |

La voce a cui è destinato il testo decide quale lore vede il modello. Indica il suo handle o il suo numero come `entry` (e il `lorebook` in cui si trova, per handle o numero, quando dai il numero) e il lore è lo stesso della finestra di dialogo: con `limit` `UP_TO_POSITION` (il valore predefinito) le voci che la precedono, mai la voce stessa. Una voce che non esiste ancora non ha un numero: indica invece il `order` che avrà (il `order` di `/list-lore-entries`, il più basso viene per primo) e il modello vede le voci prima di quell'ordine; senza nessuno dei due, il testo viene scritto per una nuova voce dopo tutte le altre. `scope` è `CURRENT_LOREBOOK` (il valore predefinito) o `ALL_LORE`, `limit` è `UP_TO_POSITION` o `ALL_ENTRIES`, come nella finestra di dialogo.

Una generazione vale quanto il suo prompt, quindi il comando parte sempre da uno dei tuoi prompt di generazione salvati (vedi [Prompt](#prompts)): quello indicato in `template`, oppure quello usato per ultimo quando non ne viene indicato nessuno. Il `prompt` del chiamante lo segue sotto il titolo *Task for this entry* ed è il posto dove vanno l'argomento, i fatti, la lunghezza e le sezioni, cioè ciò che il template richiede. `template` `none` invia solo il prompt, per un chiamante che ha scritto da sé l'intero prompt, per esempio dopo aver ottenuto il testo di un template da `/list-lore-templates` e averlo modificato. Un comando chiamato con un template e senza prompt invia solo il template.

Le `images` di `/generate-lore-entry` sono le immagini che la finestra di dialogo allegherebbe alla generazione. Un [agente](../agents.md) passa un elenco di percorsi di file immagine del suo spazio di lavoro (`/refs/map.png`; al massimo 8, PNG, JPEG, GIF o WebP, ridimensionate se grandi), che inserisci lì con **Carica file** nella scheda Workspace. La barra dei comandi non ha modo di indicare un'immagine, quindi `images` è per gli agenti. È il tuo modello predefinito a guardare le immagini: se non accetta immagini il comando fallisce e lo dice. Solo la generazione accetta immagini, come nella finestra di dialogo; la compattazione lavora solo sul testo.

Il parametro `compact` di `/generate-lore-entry` è `true` per impostazione predefinita: il comando genera e compatta in una sola chiamata, così un [agente](../agents.md) ha bisogno di un solo comando e non può dimenticare il secondo passaggio. Passa `compact` `false` per ottenere il lungo testo generato (per esempio per rivederlo o modificarlo) ed esegui `/compact-lore-entry` su di esso più tardi.

Qui il modello non riceve alcuno strumento. Un chiamante che vuole dei nomi li chiede prima, con `/generate-names` del [Name generator](name-generator.md) o `/pick-real-names` del [Name provider](name-provider.md), e scrive nel prompt quelli che gli piacciono. Un agente può anche prendere il testo di un template da `/list-lore-templates`, modificarlo e passare il risultato come prompt.

<a id="storage"></a>

## Archiviazione

I prompt e il prompt di compattazione sono memorizzati con le tue impostazioni, quindi i [backup del database](../administration/database-backups.md) li includono. Nulla viene memorizzato con il lorebook; il testo generato esiste solo nella finestra di dialogo finché non lo copi.
