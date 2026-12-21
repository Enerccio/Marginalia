---
label: Note della storia
order: 27
---

# Note della storia

Un piccolo wiki per il tuo libro, nella barra laterale: pagine per la trama che stai pianificando, un'idea che non sei ancora pronto a usare, le
regole di un sistema di magia, ciò che il cattivo vuole davvero. Sono le tue riflessioni, con parole tue, con tag e
collegamenti tra le pagine. A differenza della [Nota dell'autore](authors-note.md), che è un unico testo inviato a ogni generazione, le
note non vengono inviate al modello di propria iniziativa. La [procedura guidata della trama](arc-outline.md#developing-the-plot-in-a-conversation) e
gli agenti possono leggerle, e modificarle se glielo permetti.

<a id="the-notes-tab"></a>

## La scheda Note

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) acquisisce una scheda **Note** accanto a *Struttura*. Mostra le pagine del
libro nello stesso modo in cui vengono mostrate le tue [note globali](../notes.md): una pagina da leggere con il suo `[[links]]` da seguire, le pagine che
vi rimandano e le schede **Modifica**, **Tutte le pagine** e **Cerca**. La prima pagina è la pagina **Notes** del libro. Tutto ciò che riguarda
la lettura, la scrittura e il collegamento delle pagine si trova nella pagina [Notes](../notes.md); un collegamento da una pagina del libro alle tue note globali è
`[[global:Title]]`.

Una pagina mostra i suoi tag sotto il titolo, e una riga quando l'ultima modifica è venuta da un comando, non da te. Quella riga scompare quando
salvi tu la pagina. **Visibile agli assistenti** si trova nella scheda *Modifica* (vedi più avanti).

Le pagine sono memorizzate con il tuo account nello spazio dei nomi del libro, quindi sono incluse nei backup e nelle copie del libro. Un libro le cui
note sono state scritte con una versione precedente dell'estensione le riceve come pagine la prima volta che viene aperto.

<a id="what-assistants-can-see"></a>

## Cosa possono vedere gli assistenti

Gli "assistenti" sono i comandi che le note portano con sé, usati da agenti, macro e procedura guidata della trama. Una pagina con **Visibile agli
assistenti** disattivato per loro non esiste: non viene elencata, trovata, letta o modificata, e un titolo che solo lei ha viene
rifiutato quando provano a crearlo. Disattivalo per ciò che solo tu dovresti vedere. Le pagine che hai disattivato restano comunque
nei tuoi backup.

I comandi (per la barra dei comandi e per gli agenti; il titolo è l'indirizzo di una pagina):

| Comando | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | Le pagine, una pagina con il suo testo, i suoi collegamenti e le pagine che vi rimandano, e una ricerca. |
| `/create-note <title> [<content> [<tags>]]` | Aggiunge una pagina. |
| `/append-to-note <note> <text>` | Aggiunge un paragrafo alla fine di una pagina. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Modificano una pagina, o sostituiscono una parte del suo testo: `find` deve trovarsi nella pagina esattamente come è scritto (maiuscole e minuscole contano) e, a meno che `all` non sia `true`, esattamente una volta; con `all` viene sostituita ogni occorrenza, utile per un nome o un termine in tutta la pagina. La risposta dice quante parti sono state sostituite. Questi comandi cambiano testo esistente, quindi sono *distruttivi*: un agente impostato per chiedere te lo chiede prima. |
| `/delete-note <note>` | Elimina una pagina, dopo una conferma. |
| `/note-text <note>` | Il testo di una pagina, pensato per le macro: {%{`{{command::note-text::Magic}}`}%} lo inserisce in un modello. Vuoto per una pagina che non esiste o è nascosta. |

Una pagina modificata da un comando è contrassegnata con la bacchetta finché non la salvi tu.

<a id="with-the-plot-wizard"></a>

## Con la procedura guidata della trama

Quando questa estensione è installata, la [procedura guidata della trama](arc-outline.md#developing-the-plot-in-a-conversation) della struttura dell'arco ha
un'opzione **Invia le note** (i titoli con le prime righe, il testo completo, oppure niente) e un gruppo di strumenti **Note**:
il modello può cercare e leggere le pagine, seguirne i collegamenti, aggiungere una pagina o aggiungere testo a una quando gli chiedi di conservare qualcosa, e
modificare il testo di una. La modifica del testo di una pagina viene chiesta prima finché *Chiedimi prima che modifichi o elimini qualcosa* è
attivo; la procedura guidata non può eliminare una pagina. Vedi l'opzione e il gruppo nella tabella della procedura guidata.

![La procedura guidata della trama con gli strumenti Note: ha letto una pagina e vi ha aggiunto la domanda aperta](../../images/plugin-storynotes-wizard.png)

<a id="other-extensions"></a>

## Altre estensioni

L'estensione offre due fonti di testo ad altre estensioni (la [Side Query](side-query.md) può allegarle dal suo pulsante
con la spina): **Story notes (titles)** e **Story notes (all)**. Entrambe escludono le pagine nascoste.
