---
label: Revisore
order: 2
---

# Revisore

Permette al modello di recensire quello che hai scritto: le reazioni dei lettori, la critica di un editor, un controllo di coerenza, qualunque cosa tu gli
chieda nel prompt. Le recensioni vengono conservate insieme alla parte, accanto alla storia, e non entrano mai a far parte del libro.

![La recensione di una parte della storia](../../images/plugin-reviewer.png)

<a id="reviewing-a-part"></a>

## Recensire una parte

Il menu (☰) di ogni parte nell'[editor della storia](../books/story-editor.md) ha un sottomenu **Revisione**:

| Voce | |
|---|---|
| **Visualizza / genera la recensione** | Apre la finestra della recensione. Se la parte non ha ancora una recensione, ne viene generata subito una. |
| **Opzioni avanzate** | Apre le [opzioni avanzate](#advanced-options), poi genera una recensione con quelle. |
| **Elimina la recensione** | Rimuove tutte le recensioni della parte. |
| **Visualizza / genera il thread** | Apre il [thread di recensione](#review-threads) della parte. Se la parte non ne ha ancora uno, ne viene scritto subito uno. |
| **Thread: opzioni avanzate** | Le [opzioni avanzate](#advanced-options) di un thread, poi scrive un nuovo thread con quelle. |
| **Elimina i thread** | Rimuove tutti i thread della parte. |

Nella finestra della recensione:

- **‹** / **›** scorrono le recensioni della parte; **›** sull'ultima recensione ne genera una nuova;
- **Interrompi la generazione** ferma la recensione in corso di scrittura;
- fai clic sul testo di una recensione per modificarlo; viene salvato quando fai clic fuori dal campo;
- *Processo di ragionamento* mostra il ragionamento dei [modelli che ragionano](../inference-providers.md#reasoning-models);
- **Chiudi** chiude la finestra.

<a id="review-threads"></a>

## Thread di recensione

Un thread di recensione è la recensione in forma di discussione su un forum, e ne ha anche l'aspetto: il post dell'autore che chiede un parere, poi i
commenti dei lettori, con le risposte annidate sotto i commenti a cui rispondono, con nomi utente, punteggi e flair. Il modello
scrive solo i nomi, i punteggi, i flair e i testi; gli avatar, gli orari e i pulsanti sono inventati dal plugin (fanno
qualcosa solo il pulsante **−** e la linea a sinistra di un commento: comprimono il commento e le sue risposte).

![Un thread di recensione: il post dell'autore e i commenti annidati dei lettori](../../images/plugin-reviewer-thread.png)

Un nuovo thread viene scritto in richieste di pochi commenti (*Commenti per richiesta*) finché non raggiunge il numero di *Commenti di un nuovo thread*;
la finestra mostra i commenti man mano che vengono scritti. Poi:

- **Genera altro** fa un'altra richiesta: il modello riceve il thread fino a quel punto e scrive nuovi commenti al post o
  risposte a qualsiasi commento, anche in profondità in una discussione. I commenti che aggiunge sono contrassegnati come **nuovo** fino alla richiesta successiva;
- **‹** / **›** scorrono i thread della parte; **›** sull'ultimo ne scrive uno nuovo;
- **Interrompi la generazione** ferma la richiesta; quello che stava scrivendo viene scartato e il thread resta com'era.

Il thread usa lo stesso modello, lo stesso protocollo e lo stesso contesto della storia di una recensione (vedi sotto), con il **Prompt del thread (utente)** del profilo
come richiesta. Il plugin aggiunge il formato della risposta (il JSON del post e dei commenti) dopo il prompt, quindi il
prompt dice solo di che cosa parla il thread: i lettori, il loro umore, ciò di cui discutono. Il modello deve essere in grado di scrivere
in JSON; a un provider che accetta uno schema JSON viene chiesto di rispettarlo.

<a id="what-the-model-gets"></a>

## Che cosa riceve il modello

Per impostazione predefinita la recensione usa lo **stesso prompt con cui è stata scritta la parte** (*Usa le informazioni standard del prompt*): il prompt
di sistema con il lore e i riassunti, le parti precedenti, poi la parte stessa e infine il prompt di recensione. Il modello
recensisce la parte con l'intero contesto della storia.

Il **pre-prompt** del profilo, se impostato, viene per primo come messaggio di sistema.

<a id="advanced-options"></a>

## Opzioni avanzate

| Opzione | |
|---|---|
| **Sostituzione del prompt** | Un prompt di recensione diverso per questa recensione. All'inizio contiene il prompt del profilo. |
| **Usa le informazioni standard del prompt** | Attivata: il prompt con cui è stata scritta la parte, come sopra. Disattivata: solo le parti della storia, con le opzioni qui sotto. Quando il modello della recensione ha un [limite di classificazione dei contenuti](../lorebooks/lorebooks.md#content-ratings) inferiore a quello di alcuni lorebook del libro, il prompt memorizzato non viene inviato (potrebbe contenere il loro lore): disattiva questa opzione, e la recensione riceverà solo il lore che il modello può ricevere. |
| **Includi il lorebook** | (solo se disattivata) Aggiunge il lore che era attivo quando la parte è stata scritta. |
| **Con i riassunti** | (solo se disattivata) Invia prima i [riassunti](../books/summaries.md) della storia, poi le parti successive al riassunto più recente, come fa una generazione: la parte con il riassunto più recente e tutto ciò che la precede sono rappresentati dai riassunti. I riassunti prendono per primi il loro spazio dal limite di token, le parti ricevono il resto, a partire dalle più recenti. Un riassunto la cui storia è stata modificata dopo la sua creazione non viene inviato (la recensione non lo rimuove). Disattivata: nessun riassunto, tante parti tra le ultime quante ce ne stanno. |
| **Invia il testo originale** | Mostrata solo quando è caricato un traduttore ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)). Disattivata: la recensione legge l'inglese che sta dietro il parlato tradotto, come fa ogni modello. Attivata: la parte recensita (e, con *Usa le informazioni standard del prompt* disattivata, le parti precedenti) viene inviata così com'è memorizzata, con il parlato nella traduzione. Il prompt con cui è stata scritta la parte (*Usa le informazioni standard del prompt* attivata) è stato costruito dall'inglese e resta tale. |
| **Limite di token** | (solo se disattivata) Quanti token di storia inviare: le parti fino a quella recensita inclusa, a partire dalle più recenti, tante quante ce ne stanno. All'inizio corrisponde allo spazio per il prompt del modello. |
| **Commenti di un nuovo thread**, **Commenti per richiesta** | (solo per i thread) Come nel [profilo](#profiles), per questo thread. |

Con *Usa le informazioni standard del prompt* disattivata, la finestra mostra la dimensione della richiesta (*Total tokens*). **Genera** apre la
finestra della recensione con queste opzioni; anche le recensioni successive generate in quella finestra le usano. Per un thread, la sostituzione
del prompt prende il posto del prompt del thread e *Genera* scrive un nuovo thread.

![Opzioni avanzate di recensione](../../images/plugin-reviewer-advanced.png)

<a id="profiles"></a>

## Profili

Le impostazioni del revisore si trovano in **Impostazioni → Extension Settings → Reviewer Settings**. Sono organizzate in **profili**:

![Le impostazioni del revisore](../../images/plugin-reviewer-settings.png)

| Campo | |
|---|---|
| **Profilo** | Il profilo da modificare, che è anche quello usato per tutte le recensioni. |
| **Nuovo**, **Rinomina**, **Elimina** | Gestiscono i profili. Il profilo *_Default* non può essere rinominato né eliminato. |
| **Reviewer Model** | Il [provider di inferenza](../inference-providers.md) che scrive le recensioni. Vuoto: il modello del libro. |
| **Reviewer Protocol** | Il [protocollo](../protocols.md). Vuoto: il protocollo del libro. |
| **Pre-prompt della recensione (sistema)** | Un messaggio di sistema inviato per primo, ad es. *You are a demanding fiction editor.* |
| **Post-prompt della recensione (utente)** | La richiesta della recensione, inviata per ultima. |
| **Prompt del thread (utente)** | La richiesta per un [thread di recensione](#review-threads); il formato della risposta viene aggiunto dopo. |
| **Commenti di un nuovo thread** | Quanti commenti riceve un nuovo thread (30 per impostazione predefinita). |
| **Commenti per richiesta** | Quanti commenti chiede una richiesta (10 per impostazione predefinita), e quanti ne aggiunge **Genera altro**. |

Fai clic su **Salva** in cima alla pagina *Impostazioni* per conservare le modifiche.

Il post-prompt predefinito simula una discussione su un forum di storie: un thread inventato con trenta risposte di lettori
diversi, positive e negative. Altre idee:

- *List continuity errors in the last part compared to the earlier story. Quote the passages.*
- *As a line editor, point out clichés, repetitions and weak verbs in the last part, with suggestions.*
- *Describe how a first-time reader would feel at the end of this part, and what they expect next.*

Crea un profilo per ogni tipo di recensione e seleziona quello che vuoi prima di recensire. Un modello più economico per le recensioni
fa risparmiare: impostalo come *Reviewer Model* del profilo.

<a id="storage"></a>

## Archiviazione

Le recensioni e i thread sono memorizzati con la parte della storia, quindi fanno parte dei [backup del libro](../books/backups.md) e delle copie.
[Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) non li copia. I profili sono
memorizzati nelle tue impostazioni utente.
