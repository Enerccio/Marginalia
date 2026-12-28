---
label: Note della storia
order: 27
---

# Note della storia

Una piccola wiki per il tuo libro, nella barra laterale: pagine per la trama che stai pianificando, un'idea che non sei ancora pronto a usare, le regole di un sistema magico, ciò che il cattivo vuole davvero. Sono il tuo pensiero, con le tue parole, con tag e collegamenti tra le pagine. A differenza della [Nota dell'autore](authors-note.md), che è un unico testo inviato a ogni generazione, le note non vengono inviate da sole al modello. Il [wizard della trama](arc-outline.md#developing-the-plot-in-a-conversation) e gli agenti possono leggerle, e modificarle se glielo permetti.

<a id="the-notes-tab"></a>

## La scheda Note

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) ha una scheda **Note** accanto a *Struttura*. Mostra le pagine del libro come vengono mostrate le tue [note globali](../notes.md): una pagina da leggere con i suoi `[[links]]` da seguire, le pagine che rimandano a essa, e le schede **Modifica**, **Tutte le pagine** e **Cerca**. La prima pagina è la pagina **Note** del libro. Tutto ciò che riguarda la lettura, la scrittura e il collegamento delle pagine si trova nella pagina [Note](../notes.md); un collegamento da una pagina del libro alle tue note globali è `[[global:Title]]`.

![Una pagina nella scheda Note: i suoi collegamenti e la pagina che rimanda a essa](../../images/plugin-storynotes-tab.png)

Una pagina mostra i suoi tag sotto il titolo, e una riga quando l'ultima modifica è arrivata da un comando e non da te. Quella riga scompare quando salvi tu stesso la pagina. **Visibile agli assistenti** si trova nella scheda *Modifica* (vedi sotto).

Le pagine sono salvate con il tuo account nello spazio dei nomi del libro, quindi si trovano nei backup e nelle copie del libro. Un libro le cui note sono state scritte con una versione precedente dell'estensione le riceve come pagine la prima volta che viene aperto.

<a id="what-assistants-can-see"></a>

## Che cosa possono vedere gli assistenti

Per "assistenti" si intendono i comandi che le note mettono a disposizione, usati da agenti, macro e dal wizard della trama. Una pagina con **Visibile agli assistenti** disattivato per loro non esiste: non viene elencata, trovata, letta né modificata, e un titolo che esiste solo in quella pagina viene rifiutato se provano a crearlo. Disattivalo per ciò che deve restare visibile solo a te. Le pagine che hai nascosto restano comunque nei tuoi backup.

I comandi (per la barra dei comandi e per gli agenti; il titolo è l'indirizzo di una pagina):

| Comando | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | Le pagine, una pagina con il suo testo, i suoi collegamenti e le pagine che rimandano a essa, e una ricerca. |
| `/create-note <title> [<content> [<tags>]]` | Aggiunge una pagina. |
| `/append-to-note <note> <text>` | Aggiunge un paragrafo alla fine di una pagina. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Modificano una pagina, o sostituiscono un frammento del suo testo: `find` deve trovarsi nella pagina esattamente come è scritto (le maiuscole contano) e, a meno che `all` sia `true`, esattamente una volta; con `all` ogni occorrenza viene sostituita, per un nome o un termine in tutta la pagina. La risposta indica quanti frammenti sono stati sostituiti. Cambiano un testo che esiste già, quindi sono *distruttivi*: un agente impostato per chiedere ti interpella prima. |
| `/delete-note <note>` | Elimina una pagina, dopo una conferma. |
| `/note-text <note>` | Il testo di una pagina, pensato per le macro: {%{`{{command::note-text::Magic}}`}%} lo inserisce in un template. Vuoto per una pagina che non esiste o è nascosta. |

Una pagina modificata da un comando è contrassegnata dalla bacchetta magica finché non la salvi tu stesso.

<a id="with-the-plot-wizard"></a>

## Con il wizard della trama

Quando questa estensione è installata, il [wizard della trama](arc-outline.md#developing-the-plot-in-a-conversation) dell'Arc Outline ha un'opzione **Invia le note** (i titoli con le prime righe, il testo completo, oppure niente) e un gruppo di strumenti **Note**: il modello può cercare e leggere le pagine, seguirne i collegamenti, aggiungere una pagina o aggiungere qualcosa a una esistente quando gli chiedi di tenere traccia di qualcosa, e modificare il testo di una pagina. Prima di modificare il testo di una pagina viene chiesta conferma finché *Chiedimi prima che modifichi o elimini qualcosa* è attivo; il wizard non può eliminare una pagina. Vedi l'opzione e il gruppo nella tabella del wizard.

![Il wizard della trama con gli strumenti Note: ha letto una pagina e vi ha aggiunto la domanda aperta](../../images/plugin-storynotes-wizard.png)

<a id="other-extensions"></a>

## Altre estensioni

L'estensione offre due fonti di testo ad altre estensioni (la [Side Query](side-query.md) può allegarle dal suo pulsante a forma di spina): **Story notes (titles)** e **Story notes (all)**. Entrambe escludono le pagine nascoste.
