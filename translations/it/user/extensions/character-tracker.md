---
label: Tracciamento personaggi
order: 19
---

# Tracciamento personaggi

Il cast del tuo libro nella barra laterale: un elenco di personaggi con una tagline, una nota, un'icona e un colore, le
relazioni tra di loro e una mappa di queste relazioni.

<a id="the-characters-tab"></a>

## La scheda Characters

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) riceve una scheda **Characters** accanto a *Outline*. Sopra
l'elenco c'è una riga di pulsanti: **Add** (un nuovo personaggio), un menu con l'importazione delle voci del lorebook, la **Relationship map**
e un pulsante a forma di fumetto per il prompt (passa il mouse sopra per vederne i nomi).

Il pulsante a forma di fumetto apre un riquadro con **In prompt**, **Depth** e un ruolo, come la [nota dell'autore](authors-note.md);
il pulsante è verde finché i personaggi sono nel prompt. Quando *In prompt* è selezionato, ogni generazione riceve i personaggi sotto forma di messaggio: una riga con il nome, la tagline tra parentesi
e la nota di ciascun personaggio, e un elenco delle relazioni (`Mara -> Tomas: employs`, `<->` quando valgono in entrambe le
direzioni). *Depth* è il numero di messaggi che lo seguono (`0` proprio alla fine, dopo le tue istruzioni, `1` subito prima di esse) e
il ruolo è *System*, *Assistant* o *User*. Il testo sottrae i suoi token allo spazio riservato alla storia. Non viene inserito nulla
finché il libro non ha personaggi. Le impostazioni vengono salvate insieme al libro.

Il pulsante a forma di bacchetta magica tra i due contiene le voci di menu **Import lore entries as characters** e **Import characters from lore
with AI**, vedi [più sotto](#importing-characters-from-the-lorebook).

L'elenco è ordinato per nome. Ogni personaggio ha il proprio colore e mostra il suo **nome** con sotto la **tagline** in
caratteri più piccoli (due righe al massimo). I pulsanti di un personaggio sono:

| Pulsante | |
|---|---|
| freccia | Espande il personaggio per mostrarne l'**icona** e la **nota**. |
| penna | Apre il personaggio nella finestra di dialogo. |
| cestino | Elimina il personaggio e tutte le sue relazioni, dopo una conferma. |

I personaggi vengono salvati con il libro non appena li modifichi, quindi sono inclusi nei suoi backup.

![La scheda Characters](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Scegliere i personaggi per un turno

Il modulo del [nuovo turno](../books/story-editor.md) ha i campi **POV character** e **Present characters**. Restano
campi di testo libero, ma ognuno ha in fondo un pulsante con l'icona di una persona che elenca i personaggi del libro, ordinati per nome.
Un nome scelto nell'elenco di **POV character** sostituisce il contenuto del campo; un nome scelto nell'elenco di
**Present characters** viene aggiunto alla fine, dopo una virgola, a meno che non ci sia già. L'elenco viene letto quando lo apri,
quindi contiene anche un personaggio che hai aggiunto un attimo prima. Puoi comunque digitare qualsiasi nome, e un nome nel campo non deve per forza essere
un personaggio del libro.

<a id="the-character-dialog"></a>

## La finestra di dialogo del personaggio

**Add** (il pulsante con il più; il suo suggerimento dice *Add new character*) e la penna aprono la stessa finestra di dialogo:

| Campo | |
|---|---|
| **Name** | Obbligatorio. |
| **Tagline** | Poche parole sul personaggio, mostrate nell'elenco e nella mappa. |
| **Note** | Tutto ciò che vuoi ricordare. |
| **Icon** | Carica un file PNG, JPEG o GIF. Viene ridotto a un massimo di 200 x 200 pixel, mantenendo le proporzioni. |
| **Color** | Colore di sfondo del personaggio nell'elenco e nella mappa. |

I campi vengono applicati con **Save**.

![Un personaggio con le sue relazioni](../../images/plugin-charactertracker-dialog.png)

Se premi **Cancel** (o Esc) mentre ci sono modifiche non salvate, compresa una
relazione che hai compilato ma non ancora aggiunto, ti viene chiesto se vuoi scartarle.

![La domanda che compare quando si annulla un personaggio con modifiche non salvate](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Relazioni

Quando apri un personaggio esistente, la finestra di dialogo ne elenca anche le relazioni: quelle che partono dal personaggio (`→`),
quelle che puntano a lui (`←`) e quelle unidirezionali (`↔`), ciascuna con un nome e una tagline. Il pulsante del cestino
elimina una relazione.

Per aggiungerne una, cerca l'altro personaggio, scegli la **Direction** (*this character → other*, *other → this
character* o *both ways*), inserisci un **Name** (per esempio *dà lavoro a*, *amici*) e, se vuoi, una **Tagline**, e premi **Add
relationship** (il pulsante si trova sopra questi campi). Le relazioni vengono salvate subito. Un nuovo personaggio può ricevere relazioni
dopo essere stato salvato.

<a id="importing-characters-from-the-lorebook"></a>

## Importare i personaggi dal lorebook

Se i tuoi personaggi sono già nel lorebook, il menu della bacchetta magica li crea per te. **Import lore entries as
characters** apre una finestra di dialogo con le voci del lorebook del libro e di tutti i suoi sotto-lorebook, ordinate in base al loro
*order*. Ognuna mostra il proprio nome e una casella di controllo, oltre a un'icona **i** che mostra il contenuto della voce in un riquadro, per un'occhiata veloce
prima di decidere; la casella nell'intestazione dell'elenco le seleziona o deseleziona tutte. **Import** crea un personaggio
con il nome di ogni voce selezionata (tagline, nota, icona e colore restano vuoti, da compilare a cura tua), **Close** chiude
senza importare.

Le voci non vengono confrontate con i personaggi che hai già: importando due volte la stessa voce si creano due personaggi.

![Importazione dei personaggi dal lorebook](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Con un modello

**Import characters from lore with AI** fa leggere il lorebook a un modello, che scrive i personaggi per te: il nome,
la tagline, la nota e un colore adatto a ciascuno e, se vuoi, le relazioni tra di loro. Legge tutte le voci del
lorebook del libro e dei suoi sotto-lorebook, comprese quelle su luoghi o eventi, perché un personaggio potrebbe essere citato
soltanto nella voce di qualcos'altro.

| Campo | |
|---|---|
| modello | Il modello e il protocollo da usare; all'inizio il modello del libro (il tuo modello predefinito se il libro non ne ha uno). |
| **Also import the relationships between the characters** | Il modello scrive anche le relazioni che trova nel lore (*padre di*, *dà lavoro a*, *amici*...). La finestra di dialogo ricorda la tua scelta. |
| **Extra instructions** | Aggiunte al prompt solo per questa importazione, per esempio *solo i personaggi principali* o *scrivi le note in inglese*. |

**Read the lore** (oppure <kbd>Ctrl/Cmd+Enter</kbd> in *Extra instructions*) avvia l'importazione. Un lorebook di grandi dimensioni viene inviato in più
richieste, ognuna con la quantità di testo che il modello riesce a contenere; ogni richiesta riceve anche l'elenco dei personaggi che hai e di
quelli trovati fino a quel momento, così il modello usa gli stessi nomi e non elenca due volte un personaggio. La finestra di dialogo mostra quale richiesta
è in corso e quanti personaggi ha scritto il modello; il pulsante diventa **Stop**, che interrompe l'importazione e conserva
ciò che è stato trovato fino ad allora. Una richiesta che fallisce o la cui risposta non può essere letta viene segnalata sotto il pulsante.

Poi la finestra di dialogo elenca ciò che ha trovato, con tutto selezionato:

- **Characters**: quelli nuovi (*New*) e quelli che hai già, la cui tagline o nota è ancora vuota, o il cui colore è
  quello predefinito (*Fills empty fields*). Un personaggio viene riconosciuto dal nome, senza badare a maiuscole e spazi. Dei tuoi personaggi vengono compilati solo i campi
  vuoti: una tagline o una nota scritta da te non viene mai modificata. I personaggi già presenti nel
  tracciamento per i quali non c'è nulla da aggiungere non vengono elencati; la riga sopra l'elenco ne indica il numero. Passa il mouse sopra una nota per leggerla per intero.
- **Relationships** (se le hai richieste): le relazioni che il libro non ha ancora, ciascuna con i suoi personaggi
  (`→` dall'uno all'altro, `↔` in entrambe le direzioni), il nome e la tagline.

![L'importazione dal lore: i personaggi trovati dal modello, quelli nuovi e quelli che completa](../../images/plugin-charactertracker-lore-import.png)

Deseleziona ciò che non vuoi e premi **Import**. Una relazione che riguarda un nuovo personaggio che hai deselezionato non viene importata. Se più avanti
esegui di nuovo l'importazione, viene aggiunto solo ciò che è nuovo.

Il prompt si trova in **Prompt of the import from lore**, in *Settings → Extension Settings → Character Tracker*; lascialo vuoto
per usare quello integrato (mostrato nel campo). Indica al modello che cosa cercare; il plugin aggiunge in coda il formato della risposta,
quindi il tuo prompt non deve descrivere il JSON. Il modello risponde in JSON secondo uno schema; un modello il cui
provider non accetta schemi ricava il formato dal solo prompt.

**Tokens of lore per request**, lì accanto, limita la quantità di lorebook che entra in una singola richiesta. Se è vuoto, ne viene inviato quanto ne
accoglie il contesto del modello (la sua dimensione e quella della risposta sono prese dalle impostazioni dell'AI; se per l'AI non è indicata una dimensione del contesto, circa 8000
token). Un numero più basso produce più richieste con risposte più brevi, il che aiuta un modello che tende a perdersi in un elenco lungo.
<a id="the-relationship-map"></a>

## La mappa delle relazioni

**Relationship map** mostra tutte le relazioni del libro sotto forma di grafo. Ogni personaggio che ha una relazione è un
cerchio con la sua icona (o un riquadro se non ne ha una) sul suo colore, con nome e tagline; ogni relazione è una freccia
tra due personaggi con il suo nome e la sua tagline. La freccia punta verso la destinazione; una relazione unidirectional ha una
freccia a entrambe le estremità. I personaggi senza relazioni non compaiono nella mappa.

![La mappa delle relazioni](../../images/plugin-charactertracker-map.png)

I personaggi sono disposti ad anelli attorno a un personaggio - all'inizio quello con più relazioni: i
personaggi collegati a lui stanno sul primo anello, quelli collegati a questi sul secondo e così via. Fai **doppio clic su un personaggio** per
disporre la mappa attorno a lui. Puoi anche trascinare i personaggi, spostare la mappa e ingrandirla o rimpicciolirla con la rotellina del mouse.

<a id="commands"></a>

## Comandi

I personaggi sono disponibili anche come [comandi](../commands/index.md), per la riga di comando e per gli [agenti](../agents.md). Agiscono sul
libro aperto (un agente: sulla sua copia di lavoro), e una scheda Characters aperta mostra subito la modifica. Un personaggio si
indica con il suo **nome** (maiuscole e minuscole non contano), oppure con il suo **numero** in `/list-characters` (l'ordine dei nomi) quando due
personaggi hanno lo stesso nome. Una relazione si indica con il suo numero in `/list-character-relations`. Un comando che modifica un
personaggio cambia solo i campi che gli fornisci; un testo vuoto cancella una tagline o una nota. L'icona si può impostare solo nella
finestra di dialogo.

| Comando | Cosa fa |
|---|---|
| `/list-characters` | I personaggi ordinati per nome: tagline, colore, presenza di una nota, numero di relazioni. Solo lettura. |
| `/get-character character` | Un personaggio con la sua nota e le sue relazioni. Solo lettura. |
| `/create-character name [tagline [note [color]]]` | Aggiunge un personaggio. `color` è `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Modifica un personaggio. |
| `/delete-character character` | Elimina un personaggio con le sue relazioni, dopo una conferma. |
| `/list-character-relations [character]` | Le relazioni, o quelle di un solo personaggio. Solo lettura. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Aggiunge una relazione da `source` a `target` (*dà lavoro a*), oppure con `bidirectional` `true` una in cui sono alla pari (*amici*). |
| `/update-character-relation relationship [name [tagline]]` | Modifica il nome o la tagline di una relazione. |
| `/delete-character-relation relationship` | Elimina una relazione, dopo una conferma. |
| `/character-tracker-map` | I personaggi e le loro relazioni sotto forma del testo che riceve il prompt. Solo lettura. |

`character-tracker-map` è pensato per la [macro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands): inseriscila nel
template principale, nel prompt utente o in una voce del lorebook per collocare i personaggi nel punto del prompt che preferisci, al posto (o
in aggiunta) dell'inserimento automatico della scheda Characters. Contiene sempre lo stato attuale dei personaggi, che
l'inserimento sia attivato o meno.

Aggiungere e modificare non sono operazioni distruttive; lo sono solo i comandi `delete`, per i quali un agente può essere impostato in modo da chiederti conferma.

La [procedura guidata della trama](arc-outline.md) dell'Arc Outline usa gli stessi comandi quando spunti i suoi strumenti **Characters**, così puoi sviluppare il cast mentre parli della trama.

<a id="phone"></a>

## Telefono

La scheda si trova nel pannello laterale della storia, accanto alla scaletta, come l'[Author's Note](authors-note.md). I pulsanti per il
personaggio POV e per i personaggi presenti si trovano anche nel modulo del nuovo turno sul telefono.
