---
label: Reviewer
order: 2
---

# Reviewer

Permette al modello di recensire ciò che hai scritto: reazioni dei lettori, la critica di un editor, un controllo di coerenza, qualunque cosa gli chiedi nel prompt. Le recensioni vengono conservate insieme alla parte, accanto alla storia, e non diventano mai parte del libro.

![La recensione di una parte della storia](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Recensire una parte

Il menu (☰) di ogni parte nell'[editor della storia](../books/story-editor.md) ha in più un sottomenu **Review**:

| Voce | |
|---|---|
| **View / Generate Review** | Apre la finestra della recensione. Se la parte non ha ancora una recensione, ne viene generata subito una. |
| **Advanced Options** | Apre le [opzioni avanzate](#advanced-options), poi genera una recensione con quelle opzioni. |
| **Delete Review** | Rimuove tutte le recensioni della parte. |
| **View / Generate Thread** | Apre il [thread di recensione](#review-threads) della parte. Se la parte non ne ha ancora uno, ne viene scritto subito uno. |
| **Thread: Advanced Options** | Le [opzioni avanzate](#advanced-options) di un thread, poi scrive un nuovo thread con quelle opzioni. |
| **Delete Threads** | Rimuove tutti i thread della parte. |

Nella finestra della recensione:

- **‹** / **›** scorrono le recensioni della parte; **›** sull'ultima recensione ne genera una nuova;
- **Stop generating** interrompe la recensione in corso di scrittura;
- fai clic sul testo di una recensione per modificarlo; viene salvato quando fai clic fuori dal campo;
- *Thinking Process* mostra il ragionamento dei [modelli di ragionamento](../inference-providers.md#reasoning-models);
- **Close** chiude la finestra.

<a id="review-threads"></a>

## Thread di recensione

Un thread di recensione è la recensione sotto forma di discussione in un forum, e ne ha anche l'aspetto: il post dell'autore che chiede un parere, poi i commenti dei lettori, con le risposte annidate sotto i commenti a cui replicano, e con nomi utente, punteggi e flair. Il modello scrive solo i nomi, i punteggi, i flair e i testi; gli avatar, gli orari e i pulsanti sono inventati dal plugin (solo il pulsante **−** e la linea a sinistra di un commento fanno qualcosa: comprimono il commento e le sue risposte).

![Un thread di recensione: il post dell'autore e i commenti annidati dei lettori](../../images/plugin-reviewer-thread.png)

Un nuovo thread viene scritto con richieste di pochi commenti ciascuna (*Comments per request*) finché non raggiunge il numero indicato in *Comments in a new thread*; la finestra mostra i commenti man mano che vengono scritti. Poi:

- **Generate more** invia un'altra richiesta: il modello riceve il thread scritto fino a quel momento e aggiunge nuovi commenti al post o risposte a un commento qualsiasi, anche in profondità in una discussione. I commenti che aggiunge sono contrassegnati come **new** fino alla richiesta successiva;
- **‹** / **›** scorrono i thread della parte; **›** sull'ultimo scrive un nuovo thread;
- **Stop generating** ferma la richiesta; ciò che stava scrivendo viene scartato e il thread rimane com'era.

Il thread usa lo stesso modello, lo stesso protocollo e lo stesso contesto della storia di una recensione (vedi sotto), con il **Thread Prompt** del profilo come richiesta. Il plugin aggiunge dopo il prompt il formato della risposta (un JSON con il post e i commenti), quindi il prompt deve dire solo di cosa tratta il thread: i lettori, il loro umore, ciò di cui discutono. Il modello deve essere in grado di scrivere in JSON; se il provider accetta uno schema JSON, gli viene chiesto di rispettarlo.

<a id="what-the-model-gets"></a>

## Cosa riceve il modello

Per impostazione predefinita la recensione usa lo **stesso prompt da cui è stata scritta la parte** (*Use standard prompt info*): il prompt di sistema con il lore e i riassunti, le parti precedenti, poi la parte stessa e infine il prompt di recensione. Il modello recensisce la parte conoscendo l'intero contesto della storia.

Il **pre-prompt** del profilo, se impostato, viene per primo, come messaggio di sistema.

<a id="advanced-options"></a>

## Opzioni avanzate

| Opzione | |
|---|---|
| **Prompt Override** | Un prompt di recensione diverso per questa recensione. All'inizio contiene il prompt del profilo. |
| **Use standard prompt info** | Attiva: il prompt da cui è stata scritta la parte, come descritto sopra. Disattivata: solo le parti della storia, con le opzioni seguenti. |
| **Include Lorebook** | (solo se disattivata) Aggiunge il lore che era attivo quando è stata scritta la parte. |
| **With summaries** | (solo se disattivata) Invia prima i [riassunti](../books/summaries.md) della storia, poi le parti successive al riassunto più recente, come avviene in una generazione: la parte con il riassunto più recente e tutto ciò che la precede sono rappresentati dai riassunti. I riassunti occupano per primi il loro spazio entro il limite di token, alle parti va il resto, a partire dalle più recenti. Un riassunto la cui storia è stata modificata dopo la sua creazione non viene inviato (la recensione non lo rimuove). Disattivata: nessun riassunto, tante delle ultime parti quante ne entrano. |
| **Send original text** | Compare solo quando è caricato un traduttore ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)). Disattivata: la recensione legge l'inglese che sta dietro ai dialoghi tradotti, come fa ogni modello. Attiva: la parte recensita (e, con *Use standard prompt info* disattivata, anche le parti precedenti) viene inviata così come è memorizzata, con i dialoghi tradotti. Il prompt da cui è stata scritta la parte (*Use standard prompt info* attiva) è stato costruito a partire dall'inglese e rimane tale. |
| **Token Limit** | (solo se disattivata) Quanti token di storia inviare: le parti fino a quella recensita compresa, a partire dalle più recenti, tante quante ne entrano. All'inizio corrisponde allo spazio che il modello riserva al prompt. |
| **Comments in a new thread**, **Comments per request** | (solo per i thread) Come nel [profilo](#profiles), per questo thread. |

Con *Use standard prompt info* disattivata, la finestra mostra la dimensione della richiesta (*Total tokens*). **Generate** apre la finestra della recensione con queste opzioni; anche le recensioni successive generate in quella finestra le usano. Per un thread, il prompt alternativo sostituisce il prompt del thread e *Generate* scrive un nuovo thread.

![Opzioni avanzate di recensione](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Profili

Le impostazioni di Reviewer si trovano in **Settings → Extension Settings → Reviewer Settings**. Sono organizzate in **profili**:

![Le impostazioni di Reviewer](../../images/plugin-reviewer-settings.png)

| Campo | |
|---|---|
| **Profile** | Il profilo da modificare, che è anche quello usato per tutte le recensioni. |
| **New**, **Rename**, **Delete** | Gestiscono i profili. Il profilo *_Default* non può essere rinominato né eliminato. |
| **Reviewer Model** | Il [provider di inferenza](../inference-providers.md) che scrive le recensioni. Vuoto: il modello del libro. |
| **Reviewer Protocol** | Il [protocollo](../protocols.md). Vuoto: il protocollo del libro. |
| **Review Pre-Prompt (System)** | Un messaggio di sistema inviato per primo, per esempio *Sei un editor di narrativa molto esigente.* |
| **Review Post-Prompt (User)** | La richiesta di recensione, inviata per ultima. |
| **Thread Prompt (User)** | La richiesta di un [thread di recensione](#review-threads); il formato della risposta viene aggiunto in coda. |
| **Comments in a new thread** | Quanti commenti riceve un nuovo thread (30 per impostazione predefinita). |
| **Comments per request** | Quanti commenti chiede una singola richiesta (10 per impostazione predefinita) e quanti ne aggiunge **Generate more**. |

Fai clic su **Save** in cima alla pagina *Settings* per conservare le modifiche.

Il post-prompt predefinito simula una discussione in un forum di racconti: un thread inventato con trenta risposte di lettori diversi, positive e negative. Altre idee:

- *Elenca gli errori di coerenza nell'ultima parte rispetto alla storia precedente. Cita i passaggi.*
- *Come farebbe un revisore di stile, segnala cliché, ripetizioni e verbi deboli nell'ultima parte, con suggerimenti.*
- *Descrivi come si sentirebbe un lettore alla prima lettura arrivato alla fine di questa parte, e cosa si aspetterebbe dopo.*

Crea un profilo per ogni tipo di recensione e seleziona quello che vuoi prima di recensire. Usare un modello più economico per le recensioni fa risparmiare: impostalo come *Reviewer Model* del profilo.

<a id="storage"></a>

## Archiviazione

Le recensioni e i thread sono memorizzati insieme alla parte della storia, quindi sono inclusi nei [backup del libro](../books/backups.md) e nelle copie.
[Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) non li copia. I profili sono memorizzati nelle tue impostazioni utente.
