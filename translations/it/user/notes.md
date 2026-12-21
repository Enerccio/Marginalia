---
label: Note
order: 950
icon: note
---

# Note

Le tue note sono una piccola wiki personale: pagine con un titolo, dei tag e un testo in Markdown, collegate tra loro come le pagine di
Wikipedia. Le **note globali** appartengono a te, non a un libro, e si possono aprire da qualsiasi punto dell'applicazione. Anche un libro può
avere pagine proprie (l'estensione [Story Notes](extensions/story-notes.md) le mostra nell'editor della storia); si consultano e si scrivono
allo stesso modo, e un collegamento può portare dalle une alle altre.

<a id="opening-the-global-notes"></a>

## Aprire le note globali

Il pulsante rotondo con il foglietto adesivo apre le tue note globali accanto a ciò che stai facendo: l'elenco dei libri, l'editor della
storia, una finestra di impostazioni. La pagina e le sue finestre di dialogo fanno spazio alle note, così puoi leggere una nota e scrivere nello stesso momento.
Lo stesso pulsante le richiude. Trascina il bordo delle note per allargarle o restringerle; la larghezza viene ricordata nel tuo
browser. Su un telefono le note scorrono verso l'alto dal fondo dello schermo, e il pulsante resta nascosto mentre il cassetto con le schede è aperto.

La prima volta che le apri vedi la **Pagina principale**, che viene creata vuota per te: un buon posto per i collegamenti alle pagine
che usi più spesso.

<a id="reading-and-browsing"></a>

## Leggere e sfogliare

Una pagina viene mostrata come la leggeresti: con il titolo, i tag e il testo. Ogni `[[link]]` nel testo si può cliccare e apre
la pagina indicata; un collegamento a una pagina che non esiste ancora apre un segnaposto con **Crea**, che dà inizio a quella pagina.
Sotto il testo trovi le pagine che **rimandano qui**.

I pulsanti accanto alle schede servono a tornare **indietro** alla pagina da cui vieni, a passare alla **pagina principale** e ad avviare una **nuova pagina**.

| Scheda | |
|---|---|
| **Leggi** | La pagina come descritta sopra. |
| **Modifica** | Il titolo, i tag (separati da virgole), il testo in Markdown e *Visibile agli assistenti*. **Salva** lo memorizza, **Annulla** torna alla lettura, **Elimina la pagina** la rimuove (la pagina principale non può essere eliminata). Uscendo da una pagina modificata, viene chiesta conferma prima di scartare le modifiche. |
| **Tutte le pagine** | Tutte le pagine di queste note in ordine di titolo, con la prima riga del testo e i tag; ne vengono caricate altre man mano che scorri. Clicca su una per leggerla. |
| **Cerca** | Cerca nei titoli, nei tag e nel testo di **tutte** le tue pagine, quelle globali e quelle di ogni libro; un risultato che viene da altrove indica dove si trova. Le parole della ricerca devono comparire tutte in una pagina; `"two words"` cerca le parole insieme e `drag*` cerca le parole che iniziano con *drag*. |

Un titolo è unico tra le pagine delle stesse note (maiuscole e minuscole non contano) e non può contenere parentesi, una barra (`|`) né
un'interruzione di riga: un collegamento non potrebbe indicarlo. Rinominare una pagina cambia i collegamenti che puntano a essa nelle altre tue pagine.

<a id="links"></a>

## Collegamenti

| Scritto | Porta a |
|---|---|
| `[[Title]]` | La pagina *Title* delle stesse note (quelle globali, oppure lo stesso libro). |
| `[[Title\|other words]]` | La stessa pagina, mostrando *other words*. |
| `[[global:Title]]` | La pagina *Title* delle tue note globali, dalle note di un libro. |
| `[[<book uuid>:Title]]` | La pagina *Title* delle note di un libro. |

**Immagini.** In Modifica, **Aggiungi immagine** carica un'immagine nella pagina (oppure trascinala lì). Le immagini della pagina sono elencate sotto il
testo: cliccane una per inserirla nel testo nel punto in cui si trova il cursore (come `![name](resource:…)`), e la croce la rimuove dalla pagina
quando salvi. Il pulsante di copia copia l'immagine negli appunti, per incollarla in un altro programma (i browser lo permettono solo in
una pagina servita via HTTPS o dal tuo computer). Un'immagine che il testo mostra ancora resta. Le immagini seguono il libro quando viene copiato o salvato in un backup.

Non devi ricordare titoli o id: mentre digiti `[[` nel testo, un elenco sotto di esso suggerisce ciò che corrisponde a quanto
hai scritto finora: le pagine di queste note, le tue **note globali** e i tuoi **libri** (con le cartelle in cui si trovano). Clicca su una voce,
oppure sceglila con i tasti freccia e Invio. Una pagina completa il collegamento. Le note globali o un libro inseriscono il loro prefisso
(`global:`, l'uuid del libro), e l'elenco mostra allora le loro pagine. Esc nasconde l'elenco finché non riprendi a scrivere.

Una pagina di un altro libro o delle note globali si apre nello stesso punto, con una riga che dice a chi appartiene.

<a id="where-they-are-kept"></a>

## Dove vengono conservate

Le pagine sono memorizzate nel database insieme al tuo account; gli altri utenti non le vedono mai. Le pagine di un libro fanno parte dei suoi
[backup](books/backups.md) e delle sue copie e tornano insieme a essi; vengono eliminate definitivamente quando il libro viene eliminato definitivamente.
Le note globali sono conservate insieme al resto dei tuoi dati nei backup del database dell'amministratore.
