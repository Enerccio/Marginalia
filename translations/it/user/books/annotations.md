---
label: Annotazioni
order: 95
---

# Annotazioni

Un'**annotazione** è una nota per te su un passaggio di una parte: *scena debole*, *la cronologia è sbagliata*, *da rivedere*. Funziona come
un commento in un programma di videoscrittura: il testo della storia resta pulito, il passaggio viene solo segnato e la nota gli sta
accanto. Le note possono anche arrivare da un modello o da un'[estensione](../extensions/index.md) che controlla la storia.

Un'annotazione è **per l'autore**. Non viene inviata al modello, a meno che non sia tu a deciderlo per quella nota, vedi
[Dare una nota al modello](#giving-a-note-to-the-model).

<a id="what-an-annotation-is"></a>

## Che cos'è un'annotazione

| | |
|---|---|
| **Passaggio** | Le parole a cui si riferisce la nota, oppure l'**intera parte**. |
| **Nota** | Ciò che vuoi ricordare. |
| **Tipo** | Una parola facoltativa scelta da te (*continuità*, *stile*, *ritmo*...). |
| **Fonte** | Chi l'ha scritta: tu, un modello (*AI*), un *agent* o un'*extension*. Il segno nel testo ha un colore diverso per ciascuno. |
| **Stato** | *Open*, *Resolved*, *Dismissed* o *Orphaned*. Solo le note aperte sono segnate nel testo. |

Una parte può avere un numero qualsiasi di annotazioni, anche su passaggi che si sovrappongono.

<a id="making-an-annotation"></a>

## Creare un'annotazione

**Su un passaggio.** Seleziona le parole nel testo della parte (possono avere una formattazione, e la selezione non deve essere
precisa), poi fai **clic destro** su di esse (una pressione prolungata sul telefono) e scegli **Annotate selection**, oppure premi il relativo [tasto](story-editor.md#keyboard-shortcuts) (`a`). La finestra mostra il passaggio; scrivi la nota, un
tipo facoltativo, indica se il modello deve ricevere la nota, e premi **Save**. Il menu (☰) della parte non ha questa voce: aprendolo si perde la selezione. Il menu del clic destro contiene **Annotate selection**, [**Redraft selection**](story-editor.md#redrafting-only-a-passage) e **Copy**, e sul testo di una parte sostituisce
quello del browser, per questo ha anche **Copy**. Mentre stai modificando la parte, viene usata la selezione
nell'editor: la modifica viene prima salvata.

**Sull'intera parte.** Scegli **Annotate part** nel menu della parte.

**Con un modello.** Scegli **Annotate with AI**, vedi [più avanti](#letting-a-model-annotate).

**Dalla riga di comando** (e per le estensioni): [`/create-annotation`](../commands/index.md#annotations).

![Il menu del clic destro sul testo di una parte](../../images/story-text-menu.png)

![La finestra di una nuova annotazione](../../images/annotation-dialog.png)

<a id="reading-the-annotations"></a>

## Leggere le annotazioni

Un passaggio con una nota aperta è sottolineato con una **linea ondulata**, colorata in base a chi ha scritto la nota (blu tu, arancione un
modello, verde un agente, rosso un'estensione). Una nota all'interno di un'altra è sottolineata più in basso, così si vedono entrambe.

![La nota di un passaggio sottolineato, aperta in corrispondenza del segno](../../images/annotation-popover.png)

- **Fai clic sul testo sottolineato** per vedere le note che riguardano quel punto (tutte, dove i passaggi si sovrappongono). Si aprono
  accanto al testo; sul telefono tocca il passaggio.
- Un **fumetto con un numero** nell'intestazione di una parte conta le note della parte che richiedono un'occhiata. Fai clic per
  vederle tutte, comprese quelle sull'intera parte e quelle che hanno perso il loro passaggio.
- A **margine** (menu con gli ingranaggi della storia, **Annotations in the margin**; solo su computer, e la scelta viene ricordata per te) le note di ogni parte stanno in una colonna
  a sinistra del suo testo, nell'ordine dei rispettivi passaggi, invece che nel riquadro a comparsa. La nota sotto il puntatore e il suo passaggio sottolineato si illuminano insieme, e un clic su
  un passaggio porta in vista la sua nota. Le note sono le stesse (risolvere, modificare...); le note risolte e scartate lì non vengono mostrate, così come non sono sottolineate.
- La scheda **Annotations** elenca le note dell'intero libro, raggruppate per parte nell'ordine della storia, con un filtro
  (*Need a look*, *Closed*, *All*). **Show in story** (o il numero della parte) ti porta alla parte.

![Le note a margine di una parte](../../images/annotations-margin.png)

![La scheda Annotations](../../images/annotations-tab.png)

Ogni nota mostra chi l'ha scritta, il tipo, lo stato, il passaggio, la nota stessa e queste azioni:

| | |
|---|---|
| ✓ **Resolve** | Il problema è sistemato. La nota lascia il testo e resta nell'elenco. |
| ✗ **Dismiss** | Non vale la pena occuparsi della nota. Come sopra. |
| ↶ **Reopen** | Riapre una nota chiusa. |
| ✎ **Edit** | Modifica la nota e il tipo. |
| 🗑 **Delete** | Elimina la nota; si può ripristinare dal [cestino](../trash.md). |
| **Give to the model with the part** | Vedi più avanti. |
| **Attach to selection** | Per una nota senza passaggio: seleziona del testo nella parte, poi fai clic su questa voce. |

<a id="annotations-follow-the-text"></a>

## Le annotazioni seguono il testo

Quando modifichi il testo non devi preoccuparti di dove si trovi una nota. Marginalia mantiene il passaggio di ogni nota legato alle parole
a cui si riferiva:

- il testo aggiunto o rimosso **prima** del passaggio lo sposta;
- una modifica **all'interno** del passaggio lo allunga o lo accorcia;
- le parole che scrivi **proprio all'inizio o alla fine** del passaggio ne restano fuori;
- correggendo un refuso in un passaggio di una sola parola, la nota resta su quella parola.

Quando il passaggio viene **eliminato** o riscritto in modo tale da non poter essere ritrovato, la nota diventa **Orphaned**. Viene conservata: collegala
a un altro passaggio (**Attach to selection**), scartala oppure eliminala. Se fai tornare le parole (con l'annulla), la nota
ritrova il suo passaggio.

Quando una parte viene **generata di nuovo** il testo è nuovo, quindi le note ritrovano i loro passaggi in base alle parole che citavano;
quelle le cui parole sono scomparse restano orfane. Quando due parti vengono [unite](story-editor.md#merging-a-part-into-the-previous-one), le note della seconda passano
alla parte risultante. Un **ramo** di una parte ne copia le note. Le note sono incluse nei [backup](backups.md), nelle copie di un libro e
nelle esportazioni di un backup.
<a id="letting-a-model-annotate"></a>

## Far annotare un modello

**Annotate with AI**, nel menu di una parte, chiede a un modello di revisionarla. Indichi cosa cercare (*segnala gli errori di continuità*,
*dialoghi deboli*, *contraddice il lore*; se lasci vuoto si usa ciò che il libro, la sua cartella o le tue impostazioni
[hanno definito una volta per tutte](prompts.md#annotate-prompt), altrimenti il compito del prompt), scegli il modello e premi **Annotate**.

Il modello legge la parte come fa la [riscrittura](story-editor.md#redrafting-a-part): la parte, la storia che la precede (la storia
più vecchia sotto forma di [riassunti](summaries.md)), tutta la storia successiva che riesce a starci, il lore e lo stile del libro, e le
note che la parte ha già, così da non ripeterle. Non indica mai posizioni: **cita** il passaggio, e Marginalia
cerca la citazione nel testo. Una citazione che non viene trovata non va persa: la nota viene proposta come nota sull'intera parte,
contrassegnata come *not found in the text*.

**Nulla viene aggiunto al libro finché non accetti.** Le note proposte dal modello sono elencate ciascuna con una casella di spunta (tutte
selezionate); togli la spunta a quelle che non vuoi e scegli **Add the selected annotations**.

Su un computer la finestra non blocca la storia, e può essere ripiegata nell'angolo della pagina mentre il modello lavora, vedi
[Lavorare accanto alla finestra](story-editor.md#working-beside-the-redraft-and-annotation-windows).

| Opzione | |
|---|---|
| **Model** | Il modello che fa la revisione. Se è vuoto, si usa il **Default model for annotating** delle tue [impostazioni](../account.md#general-settings), altrimenti il modello del libro. Revisionare è un lavoro di analisi, quindi spesso non è il modello che scrive la prosa. |
| **Answer format** | *Automatic* (strutturato, quando il modello sa rispondere in JSON), *Structured (JSON)*, *Text blocks* (per i modelli che non rispettano un formato) oppure *Free critique, then extraction* (il modello scrive una recensione libera, e un secondo modello, di solito più economico, la trasforma in note: sceglilo in **Model that extracts the notes**). |

![Le note che un modello propone per una parte](../../images/annotate-ai-proposals.png)

**Un intervallo di parti (in blocco).** **Annotate with AI**, nel menu di una parte, revisiona solo quella parte. Per revisionarne diverse, apri il
menu delle impostazioni (⚙) della storia e scegli **Annotate a range of parts with AI** (anche sul telefono). È la stessa finestra, con in più
**From part** e **To part** da scegliere (sono entrambi obbligatori, **Annotate** resta in attesa finché non li hai indicati; non importa quale
dei due venga prima; sono elencate solo le parti che hanno un testo). **Annotate** revisiona quindi le parti dell'intervallo una dopo l'altra, con le stesse istruzioni, lo stesso formato di
risposta e lo stesso modello, leggendo ciascuna insieme alla storia che la circonda, come per una singola parte. Le proposte sono elencate sotto il numero della
rispettiva parte, tutte selezionate, e **Add the selected annotations** aggiunge ciascuna alla sua parte. **Stop** ferma la parte in corso
e non ne avvia altre; quanto trovato fino a quel momento resta nell'elenco. Una parte la cui risposta non si riesce a leggere, o che
non sta nel contesto del modello, viene saltata (la finestra dice quale) e l'esecuzione prosegue; un errore del modello invece la interrompe.
Ogni parte è una richiesta al modello, quindi un intervallo lungo costa altrettante richieste (e token).

![Annotare un intervallo di parti: le proposte sono elencate sotto il numero della rispettiva parte](../../images/annotate-ai-batch.png)

**Fatti dalle estensioni.** Un'[estensione](../extensions/index.md) che sa sulla storia più di quanto dica il suo testo può fornire queste informazioni al
revisore, che segnala allora come errori di continuità i passaggi che le contraddicono. Il [Knowledge Tracker](../extensions/knowledge-tracker.md#annotating-with-what-the-characters-know)
lo fa: dice al modello che cosa sapeva ciascun personaggio monitorato della parte quando la parte inizia, così che venga annotato un personaggio che usa un nome mai
sentito. I fatti sono nel [prompt di annotazione](prompts.md#annotate-prompt) integrato (un prompt tuo deve usare
`{%{{{facts}}}%}`); senza un'estensione di questo tipo il prompt resta com'era.

Se una risposta non si riesce a leggere, Marginalia dice al modello che cosa non va e glielo richiede, tante volte quanti sono i
**Retries** dell'IA (2, se non li hai cambiati, vedi [modelli](../inference-providers.md)); se ancora non si riesce a leggerla, viene mostrata la risposta del
modello, così che il lavoro non vada perso. Il prompt è il [prompt di annotazione](prompts.md#annotate-prompt).

<a id="annotating-every-new-part-automatically"></a>

### Annotare automaticamente ogni nuova parte

Il menu delle impostazioni (⚙) della storia ha **Automatic annotation** (anche sul telefono; un segno di spunta indica che è attiva). Fa sì che il
libro revisioni ogni parte subito dopo che è stata generata e, se vuoi, la riscriva. Le impostazioni sono salvate insieme al libro:

| Opzione | |
|---|---|
| **Model**, **Protocol** | Il modello che fa la revisione. Se è vuoto, si usa il modello del libro (non il **Default model for annotating** delle tue impostazioni, che è quello con cui parte la finestra che apri tu). |
| **What to look for** | Le istruzioni, come in **Annotate with AI**. Se è vuoto, si usa ciò che il libro eredita (vedi [Prompt di annotazione](prompts.md#annotate-prompt)), altrimenti il compito del prompt; quando avvii con il campo vuoto, il campo mostra poi il testo che è stato usato. |
| **Annotate every generated part automatically** | La attiva. Dopo che una parte è stata generata (una nuova parte, uno swipe o una rigenerazione; non una che è stata fermata o è fallita) il modello la revisiona **subito**, senza aprire una finestra: il [pannello delle esecuzioni](story-editor.md#the-panel-of-the-runs) la mostra come uno dei passaggi di [ciò che segue la parte](story-editor.md#what-follows-a-generated-part). |
| **Add the annotations without asking** | Quando il modello ha finito, le note che ha trovato vengono aggiunte. Senza questa opzione, la finestra di annotazione si apre con le proposte (nella pagina in cui hai generato; da **Review** nel pannello in qualsiasi pagina) e aspetta che tu le scelga, come quando la avvii tu. |
| **Then redraft the part to address the annotations** | Solo insieme a quella qui sopra. Dopo l'aggiunta delle note il modello [riscrive](story-editor.md#redrafting-a-part) la parte, con le annotazioni aperte della parte e senza istruzioni proprie. Scrive con il modello del libro e non tocca i riassunti: la parte è nuova, nessun riassunto la descrive. Un modello che non ha trovato nulla non ha nulla da riscrivere. |
| **Apply the redraft without asking** | Solo insieme alla riscrittura. Quando il modello ha finito, la riscrittura sostituisce il testo della parte e le note di cui si è occupata vengono contrassegnate come risolte. Senza questa opzione, o se hai modificato la parte mentre il modello scriveva, la finestra di riscrittura si apre con il risultato e ti aspetta. |

La finestra di riscrittura che ti aspetta ha due schede: **Redrafted text** (il testo, il suo ragionamento e le differenze rispetto alla parte) e **Original text with annotations** (la parte com'era, con i passaggi delle note aperte evidenziati come nella storia, e le note sotto; fai clic su un'evidenziazione per saltare alla sua nota, oppure passa il puntatore sull'una o sull'altra per illuminarle entrambe). Guarda l'originale per vedere di che cosa è stato chiesto al modello di occuparsi, poi modifica il testo o applicalo.

![Le impostazioni dell'annotazione automatica](../../images/annotate-auto.png)

**Chiudere una finestra che ti aspetta, oppure premere Stop nel pannello, mette fine a ciò che segue la parte.** Non viene più aggiunto né applicato nulla, e
i passaggi successivi (una traduzione, l'audio) non vengono eseguiti; il messaggio del pannello li nomina, così puoi farli a mano. Quello che è già stato
aggiunto o applicato resta. Mentre è in corso la riscrittura non si può generare una nuova parte (continuerebbe dal vecchio testo); mentre vengono
preparate le note, invece, si può.

Ogni parte generata costa almeno un'altra richiesta al modello (due con la riscrittura). Se generi con un server locale che tiene in cache un solo prompt,
la revisione vi sostituisce la storia e la generazione successiva deve rileggerla da capo: per la revisione scegli un altro **Model**, oppure
un secondo server.
<a id="watching-for-phrases"></a>

## Controllare le frasi

Un **elenco di frasi da controllare** contiene le parole che non vuoi nella prosa: i cliché (*un brivido le corse lungo la schiena*, *arazzo*), i tic di
un modello, un nome che hai scartato. In una parte vengono cercate **senza un modello**, e ogni punto in cui si trova una frase diventa un'annotazione di
quel passo (la sua origine è *Phrase watch list*, e accanto è indicata la voce che ha trovato corrispondenza). Da lì in poi è una nota come le altre:
lascia che se ne occupi la [riscrittura](#redrafting-to-address-the-notes), oppure usa **Dismiss** su un risultato che va bene così (in un dialogo, per esempio).

![L'elenco delle frasi da controllare di un libro](../../images/phrase-watch-dialog.png)

Le frasi non sono vietate nel testo prodotto dal modello. Un divieto fermerebbe una frase solo dopo che è iniziata e spingerebbe il modello verso il
sinonimo più vicino; una nota sul testo finito permette di riscrivere il passo nel suo insieme.

**Dove si trovano gli elenchi.** Nelle tue impostazioni c'è una scheda **Phrase watch list** con il tuo elenco, usato da tutti i libri; una
[cartella](folders.md#folder-settings) aggiunge un elenco per i libri che contiene e per le cartelle sottostanti, e un libro ne aggiunge uno proprio, in **Phrase watch
list** del menu delle impostazioni (⚙) della storia. Gli elenchi si sommano. Una voce con la stessa frase di una ereditata la sostituisce (per assegnarle
un altro template, per esempio), e una contrassegnata con **Off here** la esclude per quella cartella o quel libro; le frasi ereditate sono elencate sotto le tue,
ciascuna con **Switch off here**.

**Come viene trovata una frase.** Senza distinguere tra maiuscole e minuscole e solo come parole intere (*arazzo* non viene trovato in *arazzi*); qualsiasi spazio o interruzione
di riga corrisponde a qualsiasi altro, e virgolette e apostrofi dritti e tipografici corrispondono tra loro. Seleziona **Regular expression** per scrivere invece
un'[espressione regolare](../regular-expressions.md), anche in questo caso senza distinguere tra maiuscole e minuscole. Un'espressione che non può essere usata viene rifiutata quando
salvi. In una parte vengono create al massimo 100 note.

**Template di annotazione.** Il contenuto di una nota è definito da un **template di annotazione** delle tue impostazioni (nella stessa scheda): un nome, la **Note**, in cui
`{%{{{match}}}%}` sono le parole trovate e `{%{{{phrase}}}%}` la voce dell'elenco, un **Type** (il colore del segno) e **Give to the model
with the part** (vedi [Dare una nota al modello](#giving-a-note-to-the-model)). Ogni voce di un elenco ne sceglie uno; una voce che non ne ha
riceve una nota predefinita (*Watched phrase: "…"*), senza tipo e non data al modello.

**Quando vengono controllate le parti.** In **Phrase watch list** del libro:

| Opzione | |
|---|---|
| **Annotate the watched phrases in every generated part** | Dopo che una parte è stata generata, viene controllata subito dopo l'[annotazione automatica](#annotating-every-new-part-automatically) (è un passaggio di [ciò che segue la parte](story-editor.md#what-follows-a-generated-part), che l'annotazione automatica sia attiva o no). Quando il libro esegue anche la riscrittura automatica (**Add the annotations without asking** e **Then redraft the part…** dell'annotazione automatica), la riscrittura si occupa anche di queste note; una riscrittura applicata senza chiedere viene controllata di nuovo, e se ha reinserito una frase viene riscritta ancora, al massimo tre volte (i risultati dell'ultima restano come note per te). Vengono controllate anche le parti scritte da un [agente](../agents.md). |
| **Save and scan the story** | Salva l'elenco e controlla subito le parti del ramo attivo, per un libro già scritto: tutte, oppure quelle da **From part** a **To part** (i numeri delle parti nel ramo). Il comando `/scan-phrases [from to]` fa la stessa cosa. |

Un punto che ha già una nota dell'elenco per la stessa frase non ne riceve una seconda, anche se l'hai scartata, quindi la storia può essere
analizzata di nuovo dopo che è cambiata. Una nota risolta non conta: quando la frase è ancora lì (una riscrittura l'ha reinserita), riceve
una nuova nota. I template di annotazione appartengono alle tue impostazioni: un libro esportato con ciò che eredita porta con sé
le frasi, e su un'altra installazione le loro note sono quella predefinita.

<a id="giving-a-note-to-the-model"></a>

## Dare una nota al modello

Seleziona **Give to the model with the part** in una nota e questa diventa anche una nota per il modello: le note delle parti che sono
nel prompt entrano nel template principale come `{%{{{annotations}}}%}` (il template predefinito ha un blocco *Author's notes on the
story*; un template tuo deve usare la variabile). Vengono date solo le note **aperte** con questa casella selezionata, e solo per le
parti che entrano nel prompt. Usala per ciò che il modello deve tenere a mente mentre continua (*questo personaggio sta nascondendo
la lettera*), non per le osservazioni di revisione.

<a id="redrafting-to-address-the-notes"></a>

## Riscrivere per tenere conto delle note

Quando una parte ha note aperte, la finestra di [riscrittura](story-editor.md#redrafting-a-part) ha una casella di controllo **Deal with the open
annotations of the part**. Se è selezionata, il modello riceve le note (il passo e la nota) insieme alle tue istruzioni e
riscrive la parte per tenerne conto; quando usi **Apply** sulla riscrittura, quelle note vengono contrassegnate come risolte. Nella
[riscrittura di una selezione](story-editor.md#redrafting-only-a-passage) vengono date solo le note il cui passo si sovrappone alla
selezione.

<a id="commands"></a>

## Comandi

[`/list-annotations`](../commands/index.md#annotations), `/get-annotation`, `/create-annotation`, `/update-annotation`,
`/resolve-annotation`, `/reattach-annotation` e `/delete-annotation` permettono di lavorare con le note dalla riga di comando.
Le estensioni possono usare gli stessi comandi. [`/generate-annotation <part>`](../commands/index.md#annotations) è **Annotate with AI** in forma di comando: il modello esamina la parte con il modello del libro
(un agente usa il proprio modello quando *Write the book with the model of the agent* è attivo; `profile` sceglie un altro profilo di modello dell'agente), con le istruzioni, il formato di risposta e il prompt del libro, e ogni nota che trova viene aggiunta subito,
dato che non c'è nessuno a sceglierle. È una richiesta al modello, quindi viene eseguita da sola e consuma token.

<a id="annotations-and-agents"></a>

## Annotazioni e agenti

Un [agente](../agents.md) legge e scrive le annotazioni con gli stessi comandi: può annotare un intero libro (*continuità*, *stile*...), risolvere le note di cui si è occupato, modificarle
o eliminarle. Lavora su una copia del libro, quindi nulla arriva alle tue note finché non [esamini il risultato](../agents.md#reviewing-the-result):

- Una nota creata dall'agente è una riga **Annotation - Added**, una che ha risolto, scartato o riscritto è **Changed** (con nota, tipo, stato e *give to the model* come
  campi, ciascuno con la propria casella **Take this change**), una che ha eliminato è **Deleted**. Le note di una parte eliminata dall'agente se ne vanno con la parte e non hanno righe.
- La riga indica in quale parte si trova la nota (`3: ` e l'inizio della nota); **Show in the copy** apre la parte nella copia dell'agente. Una nota su una parte scritta dall'agente ha bisogno
  di quella parte: selezionando la nota si seleziona anche la parte.
- **Only annotations** sopra l'elenco seleziona solo le note. Il passo di una nota accettata è lo stesso quando il testo della parte è lo stesso; quando accetti il
  nuovo testo della parte scritto dall'agente, o il tuo testo è diverso, la nota ritrova le sue parole nel testo del tuo libro e, se non ci riesce, diventa una nota sull'intera parte.
- Una nota che hai scritto mentre l'agente era in pausa arriva nella sua copia quando riprende (e una nota che hai risolto risulta risolta anche lì), così l'agente ne è a conoscenza; una nota che sia tu sia l'agente
  avete modificato è un conflitto come qualsiasi altro.
