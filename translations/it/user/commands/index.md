---
label: Comandi
order: 945
icon: terminal
---

# Comandi

I comandi sono piccole azioni che si eseguono scrivendole, invece di cliccare tra i menu: cercare qualcosa nella storia o
nei lorebook, cercare e sostituire, fare un backup. Le [estensioni](../extensions/index.md) aggiungono comandi propri, per
esempio per generare una voce di lore o per inventare nomi. Gli stessi comandi sono quelli con cui lavora un [agente](../agents.md), perciò un
comando fa una cosa precisa e dice che cosa fa: lo si può leggere mentre si scrive.

La **riga di comando** è il campo accanto al menu sotto la storia, nell'[editor della storia](../books/story-editor.md).

<a id="running-a-command"></a>

## Eseguire un comando

1. Clicca nella riga di comando e scrivi `/`. L'elenco mostra tutti i comandi, ciascuno con il suo nome e una breve
   descrizione. Continuando a scrivere l'elenco si restringe: il filtro guarda il nome del comando, il suo titolo e la sua descrizione.
2. Scegli il comando con il mouse, oppure con i tasti freccia e **Enter**. Un comando che non richiede nulla viene eseguito subito; per
   uno che accetta argomenti, `/name ` viene scritto nel campo e si prosegue con gli argomenti.
![L'elenco dei comandi, aperto scrivendo una barra](../../images/command-list.png)

3. Scrivi gli argomenti e premi **Enter**, oppure clicca sul pulsante di avvio accanto al campo, per eseguirlo. Il campo si svuota
   appena il comando parte; un testo che non è un comando resta, così puoi correggerlo.

Un testo che non inizia con `/` non è un comando e non viene eseguito nulla. Cliccare fuori dal campo o premere **Esc**
non esegue mai nulla, quindi non puoi avviare un comando per sbaglio.

<a id="the-help"></a>

## L'aiuto

Mentre scrivi, sopra il campo si apre una piccola finestra. Copre una parte della storia ma non sposta nulla, e si chiude quando
esci dal campo o esegui il comando. Mostra:

- che cosa fa il comando,
- le forme del comando (vedi [Forme](#forms-of-a-command)) che corrispondono a quanto hai scritto finora, con l'argomento che
  stai scrivendo evidenziato e la sua descrizione,
- che cosa restituisce il comando,
- un suggerimento quando hai scritto più argomenti di quanti ne accetti il comando, o quando nessun comando ha quel nome.

![L'aiuto di /search-replace-lore-entries mentre si scrive il secondo argomento](../../images/command-help.png)

Finché stai ancora scrivendo il nome, l'elenco dei comandi è l'aiuto.

<a id="arguments"></a>

## Argomenti

Gli argomenti sono separati da spazi, e più spazi ripetuti contano come uno solo. Per inserire uno spazio *dentro* un argomento, hai
tre modi:

| Scrivi                       | Il comando riceve               | Perché                                     |
|------------------------------|---------------------------------|--------------------------------------------|
| `/search-parts two\ words`   | un argomento, `two words`       | `\ ` (backslash, spazio) è uno spazio         |
| `/search-parts "two words"`  | un argomento, `two words`       | le virgolette doppie tengono insieme tutto ciò che contengono |
| `/search-parts say\ "hi"`    | un argomento, `say hi`          | le virgolette possono iniziare a metà di un argomento |

Gli altri caratteri speciali:

| Scrivi                        | Ottieni                    |
|-------------------------------|----------------------------|
| `\\`                          | un backslash                |
| `\"`                          | una virgoletta doppia, con o senza virgolette attorno: `"say \"hi\""` diventa `say "hi"` |
| `""`                          | un argomento vuoto          |

Un backslash davanti a qualsiasi altro carattere resta com'è, quindi `C:\books\story` viene passato invariato. Se apri una virgoletta e
non la chiudi, tutto fino alla fine della riga appartiene a quell'argomento.

Gli argomenti sono testo. Un comando che vuole un numero, un sì/no o una tra poche opzioni converte da solo il testo; se il testo non
è adatto, il comando non viene eseguito e una notifica lo segnala.

<a id="forms-of-a-command"></a>

## Forme di un comando

Uno stesso comando può accettare argomenti diversi: `/list-parts` senza nulla e `/list-parts 2` con un argomento
sono due **forme** dello stesso comando. Marginalia sceglie la forma in base al numero di argomenti che hai scritto e a come
sono fatti. Se nessuna forma è adatta, una notifica dice che il comando non accetta questi argomenti, e l'aiuto mostra le
forme che ha.

<a id="the-result"></a>

## Il risultato

Quando un comando restituisce qualcosa, il risultato appare in una finestra sopra la riga di comando. Chiudila con la croce, con **Esc**,
o semplicemente prosegui: sparisce quando scrivi qualcosa di nuovo o esegui un altro comando. Un comando che non restituisce nulla non mostra
alcuna finestra.

![Il risultato di /take-backup sopra la riga di comando](../../images/command-result.png)

Se un comando fallisce, o il comando non esiste, ricevi una notifica con il motivo.

<a id="commands-that-take-time"></a>

## Comandi che richiedono tempo

La maggior parte dei comandi risponde subito. Un comando che richiede tempo mostra una finestra con una barra animata e un pulsante **Interrompi**. La
finestra resta di lato e la pagina rimane utilizzabile; il suo ⌄ la riduce nel
[pannello delle esecuzioni](../books/story-editor.md#the-panel-of-the-runs), dove il comando compare con ciò che scrive il modello, su
tutte le tue pagine. Sotto la barra il comando può dire che cosa sta facendo ora e, in caratteri più
piccoli, il dettaglio del passo. **Interrompi** annulla il comando; dovrebbe tornare subito. I comandi che fanno scrivere al modello
un riassunto o degli appunti, come `/generate-annotation`, sono di questo tipo.

`/next`, `/swipe` e `/regenerate` scritti nella barra dei comandi della storia non hanno una finestra di questo tipo: la nuova parte scorre nella
storia come quando premi il pulsante rotondo, il pulsante rotondo la interrompe, e la storia è bloccata solo come in ogni generazione (puoi continuare a
lavorare nel lore, nelle altre parti e nelle schede laterali). Il risultato del comando appare sopra la barra quando la parte è completata. Fino
ad allora la barra rifiuta un secondo comando di questi (il testo resta e puoi eseguirlo più tardi); gli altri comandi funzionano.

![La finestra di un comando in esecuzione](../../images/command-running.png)

<a id="commands-that-change-data"></a>

## Comandi che modificano i dati

Ogni comando dichiara che cosa fa ai dati già esistenti, e la barra dei comandi lo mostra con una piccola etichetta accanto al
comando, nell'elenco e nell'aiuto:

- **Distruttivo** (rosso) - il comando modifica o rimuove dati esistenti, come i comandi di ricerca e sostituzione che
  riscrivono il libro. Passa il puntatore sull'etichetta per vedere la spiegazione.
- **Non distruttivo** (verde) - il comando si limita a leggere dati o ad aggiungerne di nuovi, come `/take-backup`, che aggiunge un backup e
  non modifica nient'altro.

L'etichetta è un'informazione per te; non ferma il comando quando lo esegui. Un [agente](../agents.md) invece la rispetta: non
riceve un comando distruttivo, oppure deve chiederti prima, oppure lo esegue, a seconda di come è impostato quell'agente. Un comando che chiede
conferma da solo è descritto qui sotto.

<a id="commands-that-ask-first"></a>

## Comandi che chiedono prima

Un comando che cambia molte cose può chiedere conferma prima di agire. I comandi di ricerca e sostituzione non hanno anteprima, quindi dopo la
ricerca mostrano quante corrispondenze hanno trovato in quanti elementi e che cosa verrebbe sostituito con che cosa, e solo **Sì**
modifica il libro; **No** lascia tutto com'era. La domanda resta finché non rispondi.

![La domanda di /search-replace-parts](../../images/command-confirm.png)
<a id="commands-that-come-with-marginalia"></a>

## Comandi inclusi in Marginalia

| Comando                              | Cosa fa                                                                            |
|--------------------------------------|------------------------------------------------------------------------------------|
| `/search-replace-parts <search> <replace> [regex] [caseSensitive] [summaries] [allBranches] [revalidateSummaries] [maxHits] [dryRun]` | Cerca e sostituisce nella storia del libro aperto, come la finestra **Cerca e sostituisci** della scheda della storia. Le opzioni sono `true`/`false`, in quest'ordine, e ognuna che tralasci ha il valore predefinito di quella finestra ([regex](../regular-expressions.md) no, maiuscole/minuscole distinte sì, riassunti sì, tutti i rami no, riconvalida sì); per impostarne una, indica anche quelle che la precedono. `maxHits` rifiuta una sostituzione che trova più corrispondenze di quel numero, e con `dryRun` `true` non viene modificato nulla: la risposta conta le corrispondenze e ne mostra alcune, ed è così che un agente controlla prima di sostituire. Non c'è anteprima: dopo la ricerca ti viene chiesto se sostituire il numero di corrispondenze trovate, e solo **Sì** modifica il libro. La sostituzione non può essere interrotta. |
| `/search-replace-lore-entries <search> <replace> [regex] [caseSensitive] [maxHits] [dryRun]` | Lo stesso per le voci (nome, testo e commento) del lorebook del libro aperto. |
| `/take-backup`                       | Crea un backup del libro aperto; compare nella scheda **Backup** del libro. Risponde che nessun libro è aperto quando non ce n'è nessuno. |
| `/get-book-info` | Il nome, le impostazioni, il modello, i totali (parti, parole, token) e i tag del libro aperto. |
| `/list-parts [branch] [offset] [limit]` | Le parti di un ramo: identificativo, posizione, dimensione, swipe, stato del riassunto e una breve anteprima. |
| `/get-part <part> [branch] [offset] [length] [field]` | Il testo di una parte a porzioni (o il suo `instructions`, `scene`, `pov`, `present` o `reasoning`) e da che cosa è stata ottenuta. |
| `/list-swipes <part> [branch]` | Le alternative (swipe) di una parte, con il numero del ramo che mostra ciascuna. |
| `/list-branches [offset] [limit]` | I rami del libro, numerati, con il punto in cui ciascuno si separa dagli altri. |
| `/get-part-metrics <part> [branch]` | Token, tempi, modello e protocollo di una parte. |
| `/show-prompt <part> [branch] [offset] [length]` | Il prompt da cui è stata ottenuta una parte generata, così come è stato salvato. |
| `/search-parts <query> [limit]` | Ricerca a testo completo nelle parti di tutti i rami, con frammenti. |
| `/find-occurrences <terms> [regex] [caseSensitive] [summaries] [allBranches] [limit]` | Quante volte e dove ricorrono nomi o parole (predefiniti: senza regex, senza distinzione tra maiuscole e minuscole, solo parti, ramo attivo). |
| `/compare-parts <a> <b> [branchA] [branchB]` | Le frasi che differiscono tra due parti; `0` come `b` confronta la parte `a` con il testo che il modello ha prodotto per primo. |
| `/count-tokens <text>`, `/count-tokens <part> <branch>` | Token (con il tokenizzatore del modello del libro), parole e caratteri di un testo, o di una parte quando il testo è il suo identificativo. |
| `/list-summaries [branch]` | I riassunti di un ramo, le parti che coprono e se sono ancora validi. |
| `/get-summary <part> [branch]` | Il riassunto di una parte. |
| `/check-summaries [branch]` | I riassunti obsoleti e le parti modificate che li hanno resi tali. |
| `/get-template-variables <scope> [part] [branch]` | Le variabili del template del libro (`global`) o di una parte (`part`). |
| `/list-lorebooks` | I lorebook del libro aperto (la radice e i suoi sottolibri) con i loro numeri, il numero di voci, i tag e i sottolibri. |
| `/list-lore-entries [lorebook] [filter] [offset] [limit]` | Le voci di un lorebook con le loro impostazioni e un'anteprima; il filtro mantiene le voci il cui nome o tag lo contiene. |
| `/get-lore-entry <entry> [lorebook] [offset] [length]` | Una voce: impostazioni, chiavi, attivazione (ricorsione, contesto, intervallo di parti, condizione), tag, commento, la sua classificazione del contenuto, le sue sezioni (nome, classificazione, lunghezza) e il suo testo a porzioni. |
| `/search-lore <query> [regex] [limit]` | Le voci di tutti i lorebook del libro il cui nome, testo o commento contiene la query, con frammenti. |
| `/preview-lore-activation <text> [limit]`, `/preview-lore-activation <part> <branch> <limit>` | Quali voci userebbe una generazione per un testo, o per un turno come quello che ha prodotto una parte, e perché (nessun filtro, filtro trovato - nel testo, o nel contenuto di un'altra voce quando il lorebook ha una [profondità di scansione](../lorebooks/entries.md#entries-brought-in-by-other-entries) - oppure non usata perché è disattivata, la decide un tag del libro, o il filtro non è nel testo), con il testo del lore e i suoi token. Il testo può essere l'identificativo di una parte. |
| `/list-annotations [status [part [offset [limit]]]]` | Le [annotazioni](../books/annotations.md) del libro o di una parte: quelle aperte, a meno che `status` non indichi `resolved`, `dismissed`, `orphaned` o `all`. |
| `/get-annotation <annotation>` | Un'annotazione per intero, con il testo attorno al suo passaggio. |
| `/get-book-statistics [range] [side]` | Che cosa è stato fatto al libro aperto giorno per giorno (token, parole, parti, modifiche, tempo, dimensione): vedi [Statistiche di scrittura](../books/statistics.md#commands). |
| `/get-statistics [range] [by] [side]` | Lo stesso per tutti i tuoi libri, per giorno o per libro. Non richiede un libro aperto. |

<a id="reading-the-story"></a>

### Leggere la storia

I comandi qui sopra che leggono il libro (da `/get-book-info` a `/get-template-variables`) non modificano nulla; rispondono in testo JSON,
così può usarli anche un agente. Ogni riga di una risposta ha un **`handle`**: l'identificativo della parte (o del lorebook, o della voce), che
non cambia quando le parti vengono aggiunte, spostate o eliminate. Una parte si indica con il suo identificativo, o con la sua **posizione** su un ramo, dove la prima
parte della storia è `1`; un ramo con l'identificativo di una qualsiasi sua parte, o con il suo **numero** a partire da `/list-branches` (i numeri seguono
la creazione delle estremità dei rami, quindi cambiano quando un ramo viene aggiunto o eliminato). Posizioni e numeri sono più facili da digitare,
gli identificativi sono ciò che un agente dovrebbe usare, e i comandi che modificano la storia accettano solo identificativi. Senza un ramo i comandi lavorano sul
ramo attivo. Gli elenchi sono paginati con `offset` e `limit`, i testi lunghi sono divisi in porzioni (`offset`, `length`) e la risposta indica
la lunghezza totale. Come per gli altri comandi, le opzioni sono posizionali: per impostarne una, indica anche quelle che la precedono.

I comandi che leggono i lorebook (da `/list-lorebooks` a `/preview-lore-activation`) funzionano allo stesso modo e raggiungono solo i lorebook del libro
aperto: il lorebook radice e i suoi sottolibri. Un lorebook si indica con il suo **identificativo** o con il suo **numero** a partire da `/list-lorebooks` (la radice è `1`), una voce con il suo
**identificativo** o con il suo **numero nel lorebook**, nell'ordine del lorebook (la prima voce è `1`); i numeri cambiano quando voci o sottolibri vengono
aggiunti o rimossi. Senza un lorebook si usa il lorebook radice.
<a id="changing-the-story-and-the-lore"></a>

### Modificare la storia e il lore

Questi comandi modificano il libro aperto (o la copia di lavoro di un agente, che è il luogo in cui finiscono le modifiche di un agente). Una parte, un lorebook o una voce si indica sempre con il suo **handle**, mai con una posizione o un numero: questi cambiano quando si aggiunge o si elimina qualcosa, e una posizione che era giusta al momento della lettura può essere un'altra parte quando si scrive. Le opzioni sono posizionali come prima. Un comando che rimuove testo o dati è `DESTRUCTIVE` e chiede di confermare (un agente è invece coperto dalla sua modalità distruttiva); aggiungere e modificare non lo richiedono. Una modifica della storia può rendere obsoleti dei riassunti (un riassunto porta con sé l'hash della storia che descrive): la risposta li elenca e dice che cosa fare, `/revalidate-summaries` se sono ancora corretti, `/regenerate-summary` se non lo sono.

| Comando | Che cosa fa |
|---------|-------------|
| `/edit-part <part> <old> <new> [field]` | Sostituisce `old` con `new` nel testo di una parte; `old` deve essere trovato esattamente una volta, altrimenti non cambia nulla e l'errore dice quante volte è stato trovato. `field` modifica invece i caratteri `instructions`, `scene`, `pov` o `present` del turno. |
| `/replace-part-text <part> <text> [field]` | Sostituisce l'intero testo di una parte. Chiede conferma prima. |
| `/append-to-part <part> <text> [separator]` | Aggiunge testo alla fine di una parte, dopo una riga vuota a meno che `separator` non indichi diversamente. |
| `/set-part-fields <part> [instructions] [scene] [pov] [present]` | Cambia ciò da cui una parte è stata ricavata, che una nuova generazione della stessa riutilizza; un testo vuoto cancella un campo, un campo che non indichi resta com'è. |
| `/create-part <text> [parent] [instructions] [scene] [pov] [present]` | Scrive una nuova parte dopo l'ultima parte del ramo attivo, oppure dopo `parent` (un nuovo ramo); diventa la fine del ramo attivo. |
| `/insert-part <text> <part> [before]` | Inserisce una nuova parte nella storia subito dopo `part` (o subito prima quando `before` è `true`). Tutto ciò che seguiva quel punto, rami compresi, ora segue la nuova parte; non viene eliminato né rifatto nulla, quindi le altre parti mantengono i loro riassunti e dati e scalano di una posizione. I riassunti che coprivano quel punto diventano obsoleti (la risposta dice quali). Alla fine del ramo equivale a `/create-part`. |
| `/branch-part <part>` | Copia una parte (e il suo riassunto) accanto a sé, come un nuovo swipe che avvia un ramo, e rende la copia la fine attiva. |
| `/delete-part <part>` | Elimina una parte e il suo riassunto; le parti che la seguivano restano. Chiede conferma prima. |
| `/switch-branch <part>` | Rende attivo il ramo che passa per una parte. |
| `/set-summary <part> <text>` | Sostituisce il testo del riassunto di una parte. |
| `/remove-summary <part> [unwind]` | Rimuove il riassunto di una parte (`unwind` ripristina ciò che un meta-riassunto aveva sostituito). Chiede conferma prima. |
| `/revalidate-summaries [part]` | Dichiara che i riassunti obsoleti descrivono ancora la storia (tutti quelli del ramo attivo, oppure solo quelli di quella parte). Usalo solo dopo aver controllato. |
| `/regenerate-summary <part>` | Fa rifare al modello il riassunto di una parte. Lento, consuma token. |
| `/create-meta-summary <from> <to>` | Fa unire al modello in uno solo i riassunti dalla parte `from` (la più recente) fino a `to`. Lento, consuma token. |
| `/next [scene] [pov] [present] [instructions] [after] [profile]` | Fa scrivere al modello la parte successiva, come il pulsante **New turn**. Lento, consuma token; di un libro si esegue una sola generazione alla volta, le altre aspettano. `profile` indica uno dei profili modello di un agente. |
| `/swipe [part] [scene] [pov] [present] [instructions] [profile]` | Fa scrivere al modello un'altra versione dell'ultima parte di un ramo. Ciò che non indichi viene preso dalla parte. |
| `/regenerate [part] [scene] [pov] [present] [instructions] [profile]` | Fa riscrivere al modello l'ultima parte di un ramo, sostituendone il testo. Chiede conferma prima. |
| `/redraft-part <part> [instructions] [prompt] [profile] [apply]` | Fa riscrivere al modello una parte qualsiasi a partire dalle tue istruzioni (vedi [Riscrivere una parte](../books/story-editor.md#redrafting-a-part)) e ne sostituisce il testo. `prompt` è un prompt di riscrittura da usare al posto di quello del libro, `profile` un profilo modello di un agente, `apply` `false` restituisce soltanto il testo. `DESTRUCTIVE`; chiede conferma prima. Lento, consuma token. |
| `/impersonate [instructions] [outline] [prompt]` | Fa redigere al modello le istruzioni del turno successivo al posto tuo (vedi [Redigere le istruzioni](../books/story-editor.md#drafting-the-instructions)) e ne restituisce il testo; nulla viene modificato. `instructions` è l'argomento della parte (se vuoto, continua la storia dove porta), `outline` un piano della storia per il modello, `prompt` un prompt di impersonificazione da usare al posto di quello del libro. Solo per te nella barra dei comandi: a un [agente](../agents.md) non viene offerto. Lento, consuma token. |
| `/set-book-info [name] [description] [pov] [tense] [style] [language]` | Cambia le impostazioni descrittive del libro; solo i valori che indichi. |
| `/set-book-prompts [template] [userPrompt] [summaryPrompt] [metaSummaryPrompt]` | Sostituisce i template di prompt del libro. Ognuno viene prima verificato. `DESTRUCTIVE`: un template errato rovina ogni generazione successiva. |
| `/set-book-tags [add] [remove]` | Aggiunge e toglie tag del libro (separati da virgole). |
| `/set-book-history-limit [maxVersions]` | Stabilisce quante versioni di una parte conserva la [cronologia](../books/version-history.md#how-many-versions-are-kept) del libro (`0` da ora in poi non ne conserva nessuna); senza un numero il libro non pone alcun limite. Restano validi i limiti delle cartelle, dell'utente e dell'amministratore. Non elimina alcuna versione. |
| `/create-lore-entry <name> <payload> [lorebook] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode] [tags]` | Aggiunge una voce a un lorebook (la radice se non ne viene indicato uno; un libro senza lorebook ne riceve uno, con il nome del libro). `keys` è un elenco di parole chiave separate da virgole; `filteringMode` è `KEYWORDS_OR` (predefinito), `KEYWORDS_AND`, `TEXT` o `REGEX`. Un problema del template o dell'espressione regolare viene salvato e segnalato. |
| `/update-lore-entry <entry> [name] [payload] [comment] [enabled] [order] [keys] [filteringMode] [insertionMode]` | Cambia i campi che indichi. |
| `/delete-lore-entry <entry>` | Elimina una voce. Chiede conferma prima. |
| `/set-lore-section <entry> <section> <content> [rating] [position]` | Imposta il testo (e la valutazione) di una [sezione](../lorebooks/entries.md#sections) della voce, una nuova sezione se non ce n'è nessuna con quel nome (in posizione `position`, contando da 1; in fondo se manca). |
| `/rename-lore-section <entry> <section> <name>` | Rinomina una sezione. |
| `/delete-lore-section <entry> <section>` | Elimina una sezione. Chiede conferma prima. |
| `/move-lore-entry <entry> <lorebook>` | Sposta una voce in un altro lorebook del libro. |
| `/set-lore-entry-tags <entry> [add] [remove] [addNegative] [removeNegative]` | Cambia i tag e i tag negativi di una voce (separati da virgole). |
| `/set-lore-entry-activation <entry> [preventRecursion] [recursionOnly] [activationContext] [activationParts] [activationSummaries] [fromMessage] [toMessage] [condition]` | Cambia quando una voce viene usata: `preventRecursion`, `recursionOnly` e `activationSummaries` (`true` / `false`), `activationContext` (`INSTRUCTIONS` o `INCLUDE_PARTS`) con `activationParts`, l'intervallo di parti `fromMessage` / `toMessage` (0 elimina un limite) e il template `condition` (un testo vuoto lo rimuove). Un valore indicato come testo vuoto resta com'è (tranne `condition`). |
| `/set-lore-short-version <entry> <text> [onMatch]` | Imposta la [versione breve](../lorebooks/entries.md#short-versions) di una voce; un testo vuoto la disattiva. `onMatch`: ciò che viene inviato quando il filtro corrisponde, `FULL` o `SHORT`. |
| `/create-lorebook <name> [parent]` | Crea un lorebook che è un sottolibro di `parent` (la radice se non ne viene indicato uno; un libro senza lorebook ne riceve prima uno). |
| `/set-lorebook <lorebook> [name] [enabled]` | Rinomina un lorebook oppure lo attiva o disattiva. |
| `/add-subbook <lorebook> <subbook>`, `/remove-subbook <lorebook> <subbook>` | Cambia quali lorebook contiene un lorebook; un lorebook non può contenere se stesso. Per un [agente](../agents.md), `/add-subbook` ripristina anche un lorebook che aveva eliminato o tolto in precedenza dal suo genitore (lo indica con l'handle che aveva), con le sue voci. |
| `/delete-lorebook <lorebook>` | Elimina un lorebook con le sue voci (non la radice). Chiede conferma prima. |
| `/copy-lore-entry <entry> [lorebook] [name]` | Crea una copia di una voce con i suoi campi, i tag e i dati delle estensioni, in `lorebook` (il lorebook della voce se non ne viene indicato uno) e con il nome `name` (lo stesso nome se non ne viene indicato uno). |
| `/merge-lore-entries <entry> <from> [payload]` | Unisce la voce `from` in `entry` ed elimina `from`: `entry` mantiene il suo nome e le sue impostazioni e riceve le chiavi e i tag di entrambe, e il testo `payload` (se non ne viene indicato uno, i due testi uno dopo l'altro). Le sezioni vengono unite per nome: una sezione di `from` che manca a `entry` viene aggiunta, il testo di una sezione presente in entrambe viene unito (oppure `payload`, per la sezione *Unnamed*). Chiede conferma prima. |
| `/copy-lorebook <lorebook> [name] [parent]` | Crea un nuovo lorebook con una copia di ogni voce di `lorebook`, come sottolibro di `parent` (la radice se non ne viene indicato uno). I sottolibri dell'originale diventano sottolibri della copia, non vengono copiati. |
| `/merge-lorebooks <lorebook> <from>` | Sposta ogni voce e sottolibro di `from` in `lorebook` ed elimina `from` (non la radice). Le voci restano così come sono; unisci i duplicati con `/merge-lore-entries`. Chiede conferma prima. |
<a id="annotations"></a>

### Annotazioni

I comandi che leggono le [annotazioni](../books/annotations.md) (`/list-annotations`, `/get-annotation`) rispondono in JSON come gli altri comandi di lettura;
un'annotazione si indica con il suo **handle**, una parte con il suo handle per i comandi che modificano qualcosa. Questi comandi cambiano solo le note,
mai la storia, quindi solo la cancellazione chiede prima conferma. Un agente può usarli tutti; le sue note arrivano nel tuo libro quando [rivedi il risultato](../books/annotations.md#annotations-and-agents).

| Comando | Che cosa fa |
|---------|--------------|
| `/create-annotation <part> <text> [quote [type]]` | Aggiunge una nota a una parte. `quote` sono le parole del passaggio, copiate dalla parte: la nota si colloca su quel passaggio e lo segue quando il testo viene modificato. Senza una citazione, o con una citazione che non è nel testo, la nota riguarda l'intera parte (la risposta lo dice). |
| `/update-annotation <annotation> <text> [type [sendToPrompt]]` | Cambia la nota, il tipo o se il modello riceve la nota; un testo o un tipo vuoto resta com'è. |
| `/resolve-annotation <annotation> [status]` | Imposta lo stato: `resolved` (predefinito), `dismissed` o `open`. |
| `/reattach-annotation <annotation> [quote]` | Sposta una nota sul passaggio che la citazione trova nella sua parte; senza citazione la nota riguarda l'intera parte. |
| `/delete-annotation <annotation>` | Elimina una nota (si può ripristinare dal cestino). Chiede prima conferma. |
| `/scan-phrases [from to]` | Controlla le parti del ramo attivo cercando le occorrenze della [lista di frasi da tenere d'occhio](../books/annotations.md) del libro e aggiunge una nota per ogni nuova occorrenza (senza modello). Senza argomenti controlla l'intero ramo; con due parti, le parti dall'una all'altra. Risponde indicando quante note ha creato. |
| `/generate-annotation <part> [profile]` | Fa rivedere la parte al modello come [Annotate with AI](../books/annotations.md#letting-a-model-annotate) e aggiunge tutto ciò che trova come note (origine *IA*; una citazione che non è nel testo crea una nota sull'intera parte). Non viene chiesto nulla: le note sono l'unica modifica, e possono essere risolte, modificate o eliminate. La revisione usa il modello del libro; un agente usa il proprio modello quando è attiva l'opzione *Scrivi il libro con il modello dell'agente* (come i comandi del Lore Generator), `profile` è un profilo di modello di un agente. Viene eseguito da solo, richiede tempo, consuma token. |

<a id="the-planner"></a>

### Il planner

I comandi per il [planner](../books/story-editor.md#the-planner-tab) del libro. Una scena si indica con il suo **numero** nella lista (da 1, `/get-planned-scenes`
le mostra); i numeri cambiano quando una scena viene spostata o eliminata, quindi rileggi la lista dopo averla modificata. Cambiano solo il planner, mai la storia. Aggiungere,
spostare e segnare una scena come completata non richiede conferma; modificare il testo di una scena ed eliminarne una sono operazioni distruttive (a un [agente](../agents.md) viene chiesto come per gli altri
comandi distruttivi).

| Comando | Che cosa fa |
|---------|--------------|
| `/get-planned-scenes` | Le scene con numero, titolo, ambientazione, personaggio POV, personaggi presenti, istruzioni e se sono completate. |
| `/add-planned-scene <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Aggiunge una scena in fondo alla lista. |
| `/update-planned-scene <scene> <title> [instructions [sceneSetting [povCharacter [presentCharacters]]]]` | Cambia il titolo e i dettagli indicati; ciò che viene omesso resta com'è, un testo vuoto lo cancella. |
| `/set-planned-scene-done <scene> [done]` | Segna la scena come scritta (`done` è `true` per impostazione predefinita) o come non scritta. |
| `/move-planned-scene <scene> <to>` | Sposta la scena nella posizione `to` (1 è la prima; se il numero è troppo grande, l'ultima). |
| `/delete-planned-scene <scene>` | Elimina la scena. |

I comandi che fanno scrivere o rivedere il testo al modello richiedono tempo: `/generate-annotation` e i due riassunti mostrano la finestra **Interrompi**,
`/next`, `/swipe` e `/regenerate` scrivono in streaming nella storia (vedi [Comandi che richiedono tempo](#commands-that-take-time)).

<a id="commands-that-come-with-extensions"></a>

## Comandi che arrivano con le estensioni

Li vedi nella lista finché l'estensione è caricata; ciascuno è descritto nella documentazione della sua estensione.

| Comando | Estensione | Che cosa fa |
|---|---|---|
| `/list-lore-templates [<template>]` | [Lore Generator](../extensions/lore-generator.md) | I tuoi prompt di generazione salvati, o il testo di uno di essi. |
| `/generate-lore-entry [<prompt> ...]` | [Lore Generator](../extensions/lore-generator.md) | Genera il testo di una voce di lore con la lore del lorebook, lo compatta (a meno che `compact` sia `false`) e lo restituisce. Non memorizza nulla. |
| `/compact-lore-entry <text> [...]` | [Lore Generator](../extensions/lore-generator.md) | Compatta un testo generato in un testo denso per una voce di lore e lo restituisce. Non memorizza nulla. |
| `/list-name-categories [<filter>]`, `/generate-names <category> <count> [...]` | [Name generator](../extensions/name-generator.md) | Le categorie di nomi inventati, e i nomi di una di esse. |
| `/list-real-name-lists`, `/pick-real-names <list> <count>` | [Name provider](../extensions/name-provider.md) | Gli elenchi di nomi reali, e nomi scelti da uno di essi. |
| `/list-place-types`, `/search-places <query> [...]`, `/places-near <place> <radius_km> [...]`, `/distance-between <from> <to>` | [Place provider](../extensions/place-provider.md) | I tipi di luoghi reali, una ricerca per nome, tipo e paese, i luoghi intorno a un punto, e la distanza fra due luoghi. |
| `/get-arc-outline [<arc> [<notes>]]` | [Arc Outline](../extensions/arc-outline.md) | Gli archi e i capitoli dello schema. |
| `/add-arc`, `/update-arc`, `/move-arc`, `/delete-arc` | [Arc Outline](../extensions/arc-outline.md) | Aggiungono, modificano, spostano ed eliminano un arco (`<arc>` è il suo numero). |
| `/add-outline-chapter`, `/update-outline-chapter`, `/move-outline-chapter`, `/delete-outline-chapter` | [Arc Outline](../extensions/arc-outline.md) | Lo stesso per i capitoli di un arco. |
| `/generate-arc`, `/generate-outline-chapters <arc>`, `/import-arc-from-story` | [Arc Outline](../extensions/arc-outline.md) | I generatori della scheda Arcs. Restituiscono il risultato e lo aggiungono allo schema solo con `save`. |
| `/list-characters`, `/get-character <character>` | [Character Tracker](../extensions/character-tracker.md) | I personaggi del libro, e uno con la sua nota e le sue relazioni. |
| `/create-character`, `/update-character`, `/delete-character` | [Character Tracker](../extensions/character-tracker.md) | Aggiungono, modificano ed eliminano un personaggio. |
| `/list-character-relations`, `/add-character-relation`, `/update-character-relation`, `/delete-character-relation` | [Character Tracker](../extensions/character-tracker.md) | Le relazioni fra i personaggi. |
| `/list-notes`, `/get-note <note>`, `/search-notes <query>` | [Story Notes](../extensions/story-notes.md) | Le pagine delle note del libro (non quelle nascoste agli assistenti), una con il suo testo e i suoi collegamenti, e una ricerca. |
| `/create-note`, `/append-to-note`, `/update-note`, `/edit-note`, `/delete-note`, `/note-text <note>` | [Story Notes](../extensions/story-notes.md) | Aggiungono, integrano, cambiano, modificano ed eliminano una pagina; `note-text` è pensato per la macro {%{`{{command::note-text::Title}}`}%}. |

I comandi del Lore Generator, del Name generator, del Name provider e del Place provider si limitano a leggere: quelli che generano restituiscono testo e
lasciano a te, o all'agente che li ha chiamati, il compito di inserirlo in una voce. I comandi di Arc Outline e
Character Tracker cambiano anche lo schema e i personaggi del libro aperto; solo i loro comandi `delete` sono distruttivi. Anche Story Notes
cambia le pagine del libro aperto; qui anche `update-note` e `edit-note` sono distruttivi, perché sostituiscono testo esistente.

<a id="limits"></a>

## Limiti

- La riga di comando si trova nella scheda della storia del layout desktop. La [vista per smartphone](../phone.md) non ce l'ha ancora.
- Un comando viene eseguito come te, nella tua sessione, e lavora con il libro che hai aperto.
