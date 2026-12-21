---
label: Comandi
order: 945
icon: terminal
---

# Comandi

I comandi sono piccole azioni che esegui digitandole, invece di cliccare tra i menu: cercare qualcosa nella storia o
nei lorebook, cercare e sostituire, fare un backup. Le [estensioni](../extensions/index.md) aggiungono comandi propri, per
esempio per generare una voce di lore o inventare nomi. Gli stessi comandi sono quelli con cui lavora un [agente](../agents.md), perciò un
comando fa una sola cosa chiara e dice che cosa fa: puoi leggerlo mentre digiti.

La **riga di comando** è il campo accanto al menu sotto la storia, nell'[editor della storia](../books/story-editor.md).

<a id="running-a-command"></a>

## Eseguire un comando

1. Clicca nella riga di comando e digita `/`. L'elenco mostra tutti i comandi, ciascuno con il suo nome e una breve
   descrizione. Continuando a digitare l'elenco si restringe: il filtro considera il nome del comando, il titolo e la descrizione.
2. Scegli il comando con il mouse, oppure con i tasti freccia e **Enter**. Un comando che non richiede nulla parte subito; per
   uno che accetta argomenti, nel campo viene scritto `/name ` e tu continui con gli argomenti.
![L'elenco dei comandi, aperto digitando una barra](../../images/command-list.png)

3. Digita gli argomenti e premi **Enter**, oppure clicca il pulsante di avvio accanto al campo, per eseguirlo. Il campo si svuota
   appena il comando parte; un testo che non è un comando rimane, così puoi correggerlo.

Un testo che non inizia con `/` non è un comando e non viene eseguito nulla. Cliccare fuori dal campo o premere **Esc**
non esegue mai niente, quindi non puoi avviare un comando per sbaglio.

<a id="the-help"></a>

## L'aiuto

Mentre digiti, sopra il campo si apre una piccola finestra. Copre una parte della storia ma non sposta nulla, e si chiude quando
esci dal campo o esegui il comando. Mostra:

- che cosa fa il comando,
- le forme del comando (vedi [Forme](#forms-of-a-command)) compatibili con quello che hai digitato finora, con l'argomento che
  stai digitando evidenziato e la sua descrizione,
- che cosa restituisce il comando,
- un suggerimento quando hai digitato più argomenti di quanti il comando ne accetti, o quando nessun comando ha quel nome.

![L'aiuto di /search-replace-lore-entries mentre si digita il secondo argomento](../../images/command-help.png)

Finché stai ancora digitando il nome, l'aiuto è l'elenco dei comandi.

<a id="arguments"></a>

## Argomenti

Gli argomenti sono separati da spazi, e più spazi consecutivi contano come uno. Per mettere uno spazio *dentro* un argomento hai
tre modi:

| Digiti                       | Il comando riceve               | Perché                                     |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | un argomento, `two words`       | `\ ` (barra rovesciata, spazio) è uno spazio |
| `/search-parts "two words"`  | un argomento, `two words`       | le virgolette doppie tengono insieme tutto ciò che racchiudono |
| `/search-parts say\ "hi"`    | un argomento, `say hi`          | le virgolette possono iniziare nel mezzo di un argomento |

Gli altri caratteri speciali:

| Digiti                        | Ottieni                    |
|-------------------------------|----------------------------|
| `\\`                          | una barra rovesciata       |
| `\"`                          | una virgoletta doppia, con o senza virgolette attorno: `"say \"hi\""` è `say "hi"` |
| `""`                          | un argomento vuoto         |

Una barra rovesciata davanti a qualsiasi altro carattere resta com'è, quindi `C:\books\story` viene passato invariato. Se apri le virgolette e
non le chiudi, tutto ciò che segue fino alla fine della riga appartiene a quell'argomento.

Gli argomenti sono testo. Un comando che vuole un numero, un sì/no o una tra poche opzioni converte da sé il testo; se il testo non
è adatto, il comando non viene eseguito e una notifica lo segnala.

<a id="forms-of-a-command"></a>

## Forme di un comando

Un comando può accettare argomenti diversi: `/list-parts` senza nulla e `/list-parts 2` con un argomento
sono due **forme** dello stesso comando. Marginalia sceglie la forma in base al numero di argomenti che hai digitato e al loro
aspetto. Se nessuna forma è adatta, una notifica dice che il comando non accetta quegli argomenti, e l'aiuto mostra le
forme che ha.

<a id="the-result"></a>

## Il risultato

Quando un comando restituisce qualcosa, lo si vede in una finestra sopra la riga di comando. Chiudila con la croce, con **Esc**,
o semplicemente vai avanti: sparisce quando digiti qualcosa di nuovo o esegui un altro comando. Un comando che non restituisce nulla non
mostra alcuna finestra.

![Il risultato di /take-backup sopra la riga di comando](../../images/command-result.png)

Se un comando fallisce, o se il comando non esiste, ricevi una notifica con il motivo.

<a id="commands-that-take-time"></a>

## Comandi che richiedono tempo

La maggior parte dei comandi risponde subito. Un comando che ha bisogno di tempo mostra una finestra con una barra animata e un pulsante **Interrompi**. La
finestra sta di lato e la pagina resta utilizzabile; il suo ⌄ la ripiega nel
[pannello delle esecuzioni](../books/story-editor.md#the-panel-of-the-runs), dove il comando è elencato insieme a ciò che il modello scrive, in
tutte le tue pagine. Sotto la barra il comando può dire che cosa sta facendo in quel momento e, in caratteri
più piccoli, il dettaglio del passaggio. **Interrompi** annulla il comando, che dovrebbe terminare immediatamente. Sono di questo tipo i comandi che fanno scrivere al modello
un riassunto o delle note, come `/generate-annotation`.

`/next`, `/swipe` e `/regenerate` digitati nella barra dei comandi della storia non hanno una finestra di questo genere: la nuova parte compare man mano nella
storia come quando premi il pulsante rotondo, il pulsante rotondo la ferma, e la storia è bloccata solo come per qualsiasi generazione (puoi continuare a
lavorare nel lore, nelle altre parti e nelle schede laterali). Il risultato del comando compare sopra la barra quando la parte è pronta. Fino
ad allora la barra rifiuta un secondo di questi comandi (il testo resta e puoi eseguirlo più tardi); gli altri comandi funzionano.

![La finestra di un comando in esecuzione](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## Comandi che modificano i dati

Ogni comando dichiara che cosa fa ai dati già esistenti, e la barra dei comandi lo mostra con una piccola etichetta accanto
al comando, nell'elenco e nell'aiuto:

- **Distruttivo** (rosso) - il comando modifica o rimuove dati esistenti, come i comandi di ricerca e sostituzione che
  riscrivono il libro. Passa il puntatore sull'etichetta per vedere la spiegazione.
- **Non distruttivo** (verde) - il comando si limita a leggere dati o ad aggiungerne di nuovi, come `/take-backup`, che aggiunge un backup e
  non cambia nient'altro.

L'etichetta è un'informazione per te; non ferma il comando quando lo esegui. Un [agente](../agents.md) invece si regola su di essa: un comando
distruttivo non gli viene dato, oppure deve prima chiederti il permesso, oppure lo esegue, secondo quanto impostato per quell'agente. Un comando che chiede
conferma per conto proprio è descritto più sotto.

<a id="commands-that-ask-first"></a>

## Comandi che chiedono prima di agire

Un comando che modifica molte cose può chiedere prima di farlo. I comandi di ricerca e sostituzione non hanno un'anteprima, quindi dopo la
ricerca mostrano quante corrispondenze hanno trovato in quanti elementi e che cosa verrebbe sostituito con che cosa, e solo **Sì**
modifica il libro; **No** lascia tutto com'era. La domanda rimane finché non rispondi.

![La domanda di /search-replace-parts](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Comandi forniti con Marginalia

| Comando                              | Cosa fa                                                                            |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | Cerca e sostituisce nella storia del libro aperto, come la finestra **Cerca e sostituisci** della scheda della storia. Le opzioni sono `true`/`false`, in quest'ordine, e ognuna di quelle omesse ha il valore predefinito di quella finestra ([regex](../regular-expressions.md) no, distinzione tra maiuscole e minuscole sì, riassunti sì, tutti i rami no, riconvalida sì); per impostarne una, indica anche quelle che la precedono. `maxHits` rifiuta una sostituzione che trova più corrispondenze di quel numero, e con `dryRun` `true` non viene modificato nulla: la risposta conta le corrispondenze e ne mostra alcune, ed è così che un agente guarda prima di sostituire. Non c'è anteprima: dopo la ricerca ti viene chiesto se sostituire il numero di corrispondenze trovate, e solo **Sì** modifica il libro. La sostituzione non può essere interrotta. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | Lo stesso per le voci (nome, testo e commento) del lorebook del libro aperto. |
| `/take-backup`                       | Crea un backup del libro aperto; compare nella scheda **Backup** del libro. Se nessun libro è aperto, lo segnala. |
| `/get-book-info` | Il nome, le impostazioni, il modello, i totali (parti, parole, token) e i tag del libro aperto. |
| `/list-parts [branch] [offset] [limit]` | Le parti di un ramo: handle, posizione, dimensione, swipe, stato del riassunto e una breve anteprima. |
| `/get-part <part> [branch] [offset] [length] [field]` | Il testo di una parte a fette (oppure il suo `instructions`, `scene`, `pov`, `present` o `reasoning`) e ciò da cui è stata generata. |
| `/list-swipes <part> [branch]` | Le alternative (swipe) di una parte, con il numero del ramo che mostra ciascuna. |
| `/list-branches [offset] [limit]` | I rami del libro, numerati, con il punto in cui ciascuno si separa dagli altri. |
| `/get-part-metrics <part> [branch]` | Token, tempi, modello e protocollo di una parte. |
| `/show-prompt <part> [branch] [offset] [length]` | Il prompt da cui è stata generata una parte, così come è stato salvato. |
| `/search-parts <query> [limit]` | Ricerca a testo completo nelle parti di tutti i rami, con estratti. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | Quante volte e dove compaiono nomi o parole (predefiniti: niente regex, nessuna distinzione tra maiuscole e minuscole, solo parti, ramo attivo). |
| `/compare-parts <a> <b> [branchA] [branchB]` | Le frasi che differiscono tra due parti; `0` come `b` confronta la parte `a` con il testo che il modello ha prodotto all'inizio. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | Token (con il tokenizer del modello del libro), parole e caratteri di un testo, oppure di una parte quando il testo è il suo handle. |
| `/list-summaries [branch]` | I riassunti di un ramo, le parti che coprono e se sono ancora validi. |
| `/get-summary <part> [branch]` | Il riassunto di una parte. |
| `/check-summaries [branch]` | I riassunti non aggiornati e le parti modificate che li hanno resi tali. |
| `/get-template-variables <scope> [part] [branch]` | Le variabili di template del libro (`global`) o di una parte (`part`). |
| `/list-lorebooks` | I lorebook del libro aperto (quello principale e i suoi sottolibri) con i loro numeri, il conteggio delle voci, i tag e i sottolibri. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | Le voci di un lorebook con le loro impostazioni e un'anteprima; il filtro conserva le voci il cui nome o tag lo contiene. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | Una voce: impostazioni, chiavi, attivazione (ricorsione, contesto, intervallo di parti, condizione), tag, commento, la sua classificazione dei contenuti, le sue sezioni (nome, classificazione, lunghezza) e il suo testo a fette. |
| `/search-lore <query> [regex] [limit]` | Le voci di tutti i lorebook del libro il cui nome, testo o commento contiene la query, con estratti. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | Quali voci userebbe una generazione per un testo, o per un turno come quello che ha prodotto una parte, e perché (nessun filtro, filtro trovato - nel testo, oppure nel contenuto di un'altra voce quando il lorebook ha una [profondità di scansione](../lorebooks/entries.md#entries-brought-in-by-other-entries) - oppure non usata perché è disattivata, un tag del libro lo decide, o il filtro non è nel testo), con il testo del lore e i suoi token. Il testo può essere l'handle di una parte. |
| `/list-annotations [status [part [offset [limit]]]]` | Le [annotazioni](../books/annotations.md) del libro o di una parte: quelle aperte, a meno che `status` non indichi `resolved`, `dismissed`, `orphaned` o `all`. |
| `/get-annotation <annotation>` | Un'annotazione per intero, con il testo attorno al suo brano. |
| `/get-book-statistics [range] [side]` | Ciò che è stato fatto nel libro aperto giorno per giorno (token, parole, parti, modifiche, tempo, dimensione): vedi [Statistiche di scrittura](../books/statistics.md#commands). |
| `/get-statistics [range] [by] [side]` | Lo stesso per tutti i tuoi libri, per giorno o per libro. Non richiede un libro aperto. |

<a id="reading-the-story"></a>

### Leggere la storia

I comandi qui sopra che leggono il libro (da `/get-book-info` a `/get-template-variables`) non modificano nulla; rispondono con testo JSON,
quindi può usarli anche un agente. Ogni riga di una risposta ha un **`handle`**: l'identificatore della parte (o del lorebook, o della voce), che
non cambia quando le parti vengono aggiunte, spostate o eliminate. Una parte si indica con il suo handle, oppure con la sua **posizione** su un ramo, dove la prima
parte della storia è `1`; un ramo con l'handle di una qualsiasi delle sue parti, oppure con il suo **numero** dato da `/list-branches` (i numeri seguono
l'ordine di creazione delle estremità dei rami, quindi cambiano quando un ramo viene aggiunto o eliminato). Posizioni e numeri sono più facili da digitare,
gli handle sono ciò che un agente dovrebbe usare, e i comandi che modificano la storia accettano solo handle. Se non si indica un ramo, i comandi lavorano
sul ramo attivo. Le liste si sfogliano a pagine con `offset` e `limit`, i testi lunghi vengono tagliati a fette (`offset`, `length`) e la risposta indica
la lunghezza totale. Come per gli altri comandi, le opzioni sono posizionali: per impostarne una, indica anche quelle che la precedono.

I comandi che leggono i lorebook (da `/list-lorebooks` a `/preview-lore-activation`) funzionano allo stesso modo e raggiungono solo i lorebook del libro
aperto: il lorebook principale e i suoi sottolibri. Un lorebook si indica con il suo **handle** o con il suo **numero** dato da `/list-lorebooks` (quello principale è `1`), una voce con il suo
**handle** o con il suo **numero nel lorebook**, nell'ordine del lorebook (la prima voce è `1`); i numeri cambiano quando voci o sottolibri vengono
aggiunti o rimossi. Se non si indica un lorebook, viene usato quello principale.
<a id="changing-the-story-and-the-lore"></a>

### Modificare la storia e il lore

Questi comandi modificano il libro aperto (o la copia di lavoro di un agente, che è dove finiscono le modifiche di un agente). Una parte, un lorebook o
una voce si indicano sempre con il loro **handle**, mai con una posizione o un numero: questi cambiano quando si aggiunge o si elimina qualcosa, e una
posizione che era giusta quando è stata letta può corrispondere a un'altra parte nel momento in cui viene scritta. Le opzioni sono posizionali come prima. Un
comando che rimuove testo o dati è `DESTRUCTIVE` e ti chiede conferma (un agente è invece regolato dalla sua modalità distruttiva);
aggiungere e modificare no. Una modifica della storia può rendere superati i riassunti (un riassunto porta con sé l'hash della storia che
descrive): la risposta li elenca e dice che cosa fare, `/revalidate-summaries` se sono ancora giusti, `/regenerate-summary` se non lo sono.

| Comando | Che cosa fa |
|---------|--------------|
| `/edit-part <part> <old> <new> [field]` | Sostituisce `old` con `new` nel testo di una parte; `old` deve essere trovato esattamente una volta, altrimenti non cambia nulla e l'errore dice quante volte è stato trovato. `field` modifica invece i personaggi `instructions`, `scene`, `pov` o `present` del turno. |
| `/replace-part-text <part> <text> [field]` | Sostituisce l'intero testo di una parte. Chiede prima conferma. |
| `/append-to-part <part> <text> [separator]` | Aggiunge del testo alla fine di una parte, dopo una riga vuota, a meno che `separator` non dica diversamente. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | Modifica ciò da cui è stata creata una parte, che una sua nuova generazione riutilizza; un testo vuoto svuota un campo, un campo che ometti resta com'è. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | Scrive una nuova parte dopo l'ultima parte del ramo attivo, o dopo `parent` (un nuovo ramo); diventa la fine del ramo attivo. |
| `/insert-part <text> <part> [before]` | Inserisce una nuova parte nella storia subito dopo `part` (o subito prima quando `before` è `true`). Tutto ciò che seguiva quel punto, tutti i rami compresi, ora segue la nuova parte; nulla viene eliminato o rifatto, quindi le altre parti conservano i loro riassunti e dati e scendono di una posizione. I riassunti che coprivano quel punto diventano superati (la risposta dice quali). Alla fine del ramo equivale a `/create-part`. |
| `/branch-part <part>` | Copia una parte (e il suo riassunto) accanto a essa, come nuovo swipe che avvia un ramo, e rende la copia la fine attiva. |
| `/delete-part <part>` | Elimina una parte e il suo riassunto; le parti che la seguivano restano. Chiede prima conferma. |
| `/switch-branch <part>` | Rende attivo il ramo che passa per una parte. |
| `/set-summary <part> <text>` | Sostituisce il testo del riassunto di una parte. |
| `/remove-summary <part> [unwind]` | Rimuove il riassunto di una parte (`unwind` ripristina ciò che un meta riassunto aveva sostituito). Chiede prima conferma. |
| `/revalidate-summaries [part]` | Dichiara che i riassunti superati descrivono ancora la storia (tutto il ramo attivo, o solo quello di quella parte). Usalo solo dopo aver controllato. |
| `/regenerate-summary <part>` | Fa rifare al modello il riassunto di una parte. Lento, costa token. |
| `/create-meta-summary <from> <to>` | Fa unire al modello in uno solo i riassunti dalla parte `from` (la più recente) indietro fino a `to`. Lento, costa token. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | Fa scrivere al modello la parte successiva, come il pulsante **New turn**. Lento, costa token; di un libro viene eseguita una generazione alla volta, le altre aspettano. `profile` indica il nome di uno dei profili di modello di un agente. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | Fa scrivere al modello un'altra versione dell'ultima parte di un ramo. Ciò che ometti viene preso dalla parte. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | Fa riscrivere al modello l'ultima parte di un ramo, sostituendone il testo. Chiede prima conferma. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | Fa riscrivere al modello una parte qualsiasi a partire dalle tue istruzioni (vedi [Rielaborare una parte](../books/story-editor.md#redrafting-a-part)) e ne sostituisce il testo. `prompt` è un prompt di rielaborazione da usare al posto di quello del libro, `profile` un profilo di modello di un agente, `apply` `false` restituisce soltanto il testo. `DESTRUCTIVE`; chiede prima conferma. Lento, costa token. |
| `/impersonate [instructions] [outline] [prompt]` | Fa preparare al modello, al posto tuo, una bozza delle istruzioni del turno successivo (vedi [Abbozzare le istruzioni](../books/story-editor.md#drafting-the-instructions)) e restituisce il testo; non viene modificato nulla. `instructions` è ciò di cui la parte dovrebbe parlare (se vuoto, continua la storia dove porta), `outline` un piano della storia per il modello, `prompt` un prompt di impersonificazione da usare al posto di quello del libro. Solo per te nella barra dei comandi: a un [agente](../agents.md) non viene offerto. Lento, costa token. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | Modifica le impostazioni descrittive del libro; solo i valori che fornisci. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | Sostituisce i template dei prompt del libro. Ciascuno viene prima controllato. `DESTRUCTIVE`: un template sbagliato rovina ogni generazione successiva. |
| `/set-book-tags [add] [remove]` | Aggiunge e toglie tag del libro (separati da virgole). |
| `/set-book-history-limit [maxVersions]` | Imposta quante versioni di una parte conserva la [cronologia](../books/version-history.md#how-many-versions-are-kept) del libro (con `0` d'ora in poi non ne conserva nessuna); senza un numero il libro non pone limiti. Valgono comunque i limiti delle cartelle, dell'utente e dell'amministratore. Non elimina alcuna versione. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | Aggiunge una voce a un lorebook (quello radice se non ne è indicato nessuno; un libro che non ha lorebook ne riceve uno, con lo stesso nome del libro). `keys` è un elenco di parole chiave separate da virgole; `filteringMode` è `KEYWORDS_OR` (predefinito), `KEYWORDS_AND`, `TEXT` o `REGEX`. Un problema del template o dell'espressione regolare viene salvato e segnalato. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | Modifica i campi che fornisci. |
| `/delete-lore-entry <entry>` | Elimina una voce. Chiede prima conferma. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | Imposta il testo (e la classificazione) di una [sezione](../lorebooks/entries.md#sections) della voce, creando una nuova sezione quando non ce n'è una con quel nome (in posizione `position`, contando da 1; in fondo se non è indicata). |
| `/rename-lore-section <entry> <section> <name>` | Rinomina una sezione. |
| `/delete-lore-section <entry> <section>` | Elimina una sezione. Chiede prima conferma. |
| `/move-lore-entry <entry> <lorebook>` | Sposta una voce in un altro lorebook del libro. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | Modifica i tag e i tag negativi di una voce (separati da virgole). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | Modifica quando una voce viene usata: `preventRecursion`, `recursionOnly` e `activationSummaries` (`true` / `false`), `activationContext` (`INSTRUCTIONS` o `INCLUDE_PARTS`) con `activationParts`, l'intervallo di parti `fromMessage` / `toMessage` (0 rimuove un limite) e il template `condition` (un testo vuoto lo rimuove). Un valore dato come testo vuoto viene lasciato com'è (tranne `condition`). |
| `/create-lorebook <name> [parent]` | Crea un lorebook che è un sottolibro di `parent` (quello radice se non ne è indicato nessuno; un libro che non ha lorebook ne riceve prima uno). |
| `/set-lorebook <lorebook> [name] [enabled]` | Rinomina un lorebook oppure lo attiva o disattiva. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | Modifica quali lorebook contiene un lorebook; un lorebook non può contenere se stesso. Per un [agente](../agents.md), `/add-subbook` ripristina anche un lorebook che aveva eliminato o tolto dal suo genitore in precedenza (lo indica con l'handle che aveva), con le sue voci. |
| `/delete-lorebook <lorebook>` | Elimina un lorebook con le sue voci (non quello radice). Chiede prima conferma. |
| `/copy-lore-entry <entry> [lorebook] [name]` | Crea una copia di una voce con i suoi campi, i tag e i dati delle estensioni, in `lorebook` (il lorebook della voce se non ne è indicato nessuno) e con il nome `name` (lo stesso nome se non ne è indicato nessuno). |
| `/merge-lore-entries <entry> <from> [payload]` | Unisce la voce `from` in `entry` ed elimina `from`: `entry` conserva il nome e le impostazioni e riceve le chiavi e i tag di entrambe, e il testo `payload` (se non ne è indicato nessuno, i due testi uno dopo l'altro). Le sezioni vengono unite in base al nome: una sezione di `from` che manca a `entry` viene aggiunta, il testo di una che hanno entrambe viene concatenato (oppure `payload`, per la sezione *Unnamed*). Chiede prima conferma. |
| `/copy-lorebook <lorebook> [name] [parent]` | Crea un nuovo lorebook con una copia di ogni voce di `lorebook`, come sottolibro di `parent` (quello radice se non ne è indicato nessuno). I sottolibri dell'originale diventano sottolibri della copia, non vengono copiati. |
| `/merge-lorebooks <lorebook> <from>` | Sposta ogni voce e sottolibro di `from` in `lorebook` ed elimina `from` (non quello radice). Le voci restano come sono; unisci i duplicati con `/merge-lore-entries`. Chiede prima conferma. |
<a id="annotations"></a>

### Annotazioni

I comandi che leggono le [annotazioni](../books/annotations.md) (`/list-annotations`, `/get-annotation`) rispondono in JSON come gli altri comandi di lettura;
un'annotazione si indica con il suo **identificatore**, una parte con il suo identificatore nei comandi che modificano qualcosa. Questi comandi modificano solo le note,
mai la storia, quindi solo l'eliminazione chiede conferma. Un agente può usarli tutti; le sue note arrivano nel tuo libro quando [esamini il risultato](../books/annotations.md#annotations-and-agents).

| Comando | Cosa fa |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | Aggiunge una nota a una parte. `quote` sono le parole del brano, copiate dalla parte: la nota si colloca su quel brano e lo segue quando il testo viene modificato. Senza citazione, o con una che non è nel testo, la nota riguarda l'intera parte (la risposta lo segnala). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | Modifica la nota, il tipo o il fatto che il modello riceva la nota; un testo o un tipo vuoto resta com'è. |
| `/resolve-annotation <annotation> [status]` | Imposta lo stato: `resolved` (predefinito), `dismissed` o `open`. |
| `/reattach-annotation <annotation> [quote]` | Sposta una nota sul brano che la citazione trova nella sua parte; senza citazione la nota riguarda l'intera parte. |
| `/delete-annotation <annotation>` | Elimina una nota (si può ripristinare dal cestino). Chiede prima conferma. |
| `/scan-phrases [from to]` | Controlla le parti del ramo attivo in base all'[elenco delle frasi da tenere d'occhio](../books/annotations.md) del libro e aggiunge una nota per ogni nuova occorrenza (senza modello). Senza argomenti controlla l'intero ramo; con due parti, quelle dall'una all'altra. Risponde con il numero di note create. |
| `/generate-annotation <part> [profile]` | Fa esaminare la parte al modello come [Annotate with AI](../books/annotations.md#letting-a-model-annotate) e aggiunge come note tutto ciò che trova (fonte *IA*; una citazione che non è nel testo crea una nota sull'intera parte). Non viene chiesto nulla: le note sono l'unica modifica, e si possono risolvere, modificare o eliminare. Esamina con il modello del libro; un agente usa il proprio modello quando *Scrivi il libro con il modello dell'agente* è attivo (come fanno i comandi del Lore Generator), `profile` è un profilo di modello di un agente. Viene eseguito da solo, richiede tempo, consuma token. |

<a id="the-planner"></a>

### Il planner

I comandi per il [planner](../books/story-editor.md#the-planner-tab) del libro. Una scena si indica con il suo **numero** nell'elenco (a partire da 1, `/get-planned-scenes`
li mostra); i numeri cambiano quando una scena viene spostata o eliminata, quindi rileggi l'elenco dopo averlo modificato. Modificano solo il planner, mai la storia. Aggiungere,
spostare e segnare una scena come completata non richiedono conferma; modificare il testo di una scena ed eliminarne una sono operazioni distruttive (a un [agente](../agents.md) viene chiesta conferma come per gli altri
comandi distruttivi).

| Comando | Cosa fa |
|---------|--------------|
| `/get-planned-scenes` | Le scene con numero, titolo, ambientazione della scena, personaggio POV, personaggi presenti, istruzioni e l'indicazione se sono completate. |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Aggiunge una scena in fondo all'elenco. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Modifica il titolo e i dettagli indicati; ciò che viene omesso resta, un testo vuoto lo cancella. |
| `/set-planned-scene-done <scene> [done]` | Segna la scena come scritta (`done` è `true` per impostazione predefinita) o non scritta. |
| `/move-planned-scene <scene> <to>` | Sposta la scena nella posizione `to` (1 è la prima, l'ultima posizione se il numero è troppo grande). |
| `/delete-planned-scene <scene>` | Elimina la scena. |

I comandi che fanno scrivere o esaminare il modello richiedono tempo: `/generate-annotation` e i due riassunti mostrano la finestra **Interrompi**,
`/next`, `/swipe` e `/regenerate` scrivono in streaming nella storia (vedi [Comandi che richiedono tempo](#commands-that-take-time)).

<a id="commands-that-come-with-extensions"></a>

## Comandi forniti dalle estensioni

Li vedi nell'elenco finché l'estensione è caricata; ognuno è descritto nella documentazione della sua estensione.

| Comando | Estensione | Cosa fa |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | I tuoi prompt di generazione salvati, o il testo di uno di essi. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | Genera il testo di una voce di lore con la lore del lorebook, lo compatta (a meno che `compact` sia `false`) e lo restituisce. Non salva nulla. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | Compatta un testo generato in un testo denso per una voce di lore e lo restituisce. Non salva nulla. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | Le categorie di nomi inventati, e i nomi di una di esse. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | Gli elenchi di nomi reali, e nomi scelti da uno di essi. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | I tipi di luoghi reali, una ricerca per nome, tipo e paese, i luoghi intorno a un punto, e la distanza tra due luoghi. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | Gli archi e i capitoli della scaletta. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | Aggiungono, modificano, spostano ed eliminano un arco (`<arc>` è il suo numero). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | Lo stesso per i capitoli di un arco. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | I generatori della scheda Arcs. Restituiscono il risultato e lo aggiungono alla scaletta solo con `save`. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | I personaggi del libro, e uno di essi con la sua nota e le sue relazioni. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | Aggiungono, modificano ed eliminano un personaggio. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | Le relazioni tra i personaggi. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | Le pagine delle note del libro (non quelle nascoste agli assistenti), una con il suo testo e i suoi collegamenti, e una ricerca. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | Aggiungono una pagina, aggiungono testo a una pagina, la modificano, ne correggono il testo e la eliminano; `note-text` è pensato per la macro {%{`{{command::note-text::Title}}`}%}. |

I comandi del Lore Generator, del Name generator, del Name provider e del Place provider leggono soltanto: quelli che generano restituiscono del testo e
lasciano a te, o all'agente che li ha chiamati, il compito di inserirlo in una voce. I comandi di Arc Outline e di
Character Tracker modificano anche la scaletta e i personaggi del libro aperto; solo i loro comandi `delete` sono distruttivi. Story Notes
modifica anche le pagine del libro aperto; lì sono distruttivi anche `update-note` e `edit-note`, dato che sostituiscono testo esistente.

<a id="limits"></a>

## Limiti

- La riga di comando si trova nella scheda della storia del layout desktop. La [vista per telefono](../phone.md) non ce l'ha ancora.
- Un comando viene eseguito a tuo nome, nella tua sessione, e lavora con il libro che hai aperto.
