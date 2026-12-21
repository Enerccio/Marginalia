---
label: Note
order: 950
icon: note
---

# Note

Le tue note sono una piccola wiki personale: pagine con titolo, tag e testo in Markdown, collegate tra loro come le pagine di
Wikipedia. Le **note globali** appartengono a te, non a un libro, e si possono aprire da qualsiasi punto dell'applicazione. Un libro può
avere anche pagine proprie (l'estensione [Note della storia](extensions/story-notes.md) le mostra nell'editor della storia); entrambe si
sfogliano e si scrivono allo stesso modo, e un collegamento può portare dall'una all'altra.

<a id="opening-the-global-notes"></a>

## Aprire le note globali

Il pulsante rotondo con il foglietto apre le tue note globali accanto a ciò che stai facendo: l'elenco dei libri, l'editor della storia,
una finestra delle impostazioni. La pagina e le sue finestre si fanno da parte per lasciarle spazio, così puoi leggere una nota e scrivere allo stesso tempo.
Lo stesso pulsante le chiude di nuovo. Trascina il bordo delle note per allargarle o restringerle; la larghezza viene ricordata nel
tuo browser. Su un telefono le note scorrono verso l'alto dal fondo dello schermo.

La prima volta che le apri vedi la **Pagina principale**, creata vuota per te: un buon posto per i collegamenti alle pagine che usi più spesso.

<a id="reading-and-browsing"></a>

## Leggere e sfogliare

Una pagina si mostra come la leggeresti: il suo titolo, i suoi tag e il suo testo. Ogni `[[link]]` nel testo si può cliccare e apre la
pagina che nomina; un collegamento a una pagina che non esiste ancora apre un segnaposto con **Crea**, che avvia quella pagina.
Sotto il testo ci sono le pagine che **rimandano qui**.

I pulsanti accanto alle schede tornano **indietro** alla pagina da cui sei arrivato, alla **pagina principale**, e avviano una **nuova pagina**.

| Scheda | |
|---|---|
| **Leggi** | La pagina come descritto sopra. |
| **Modifica** | Il titolo, i tag (separati da virgole), il testo in Markdown e *Visibile agli assistenti*. **Salva** la memorizza, **Annulla** torna alla lettura, **Elimina la pagina** la rimuove (la pagina principale non può essere eliminata). Lasciando una pagina modificata, viene chiesta conferma prima di scartare le modifiche. |
| **Tutte le pagine** | Tutte le pagine di queste note per titolo, con la prima riga del testo e i tag; altre vengono caricate scorrendo. Clicca su una per leggerla. |
| **Cerca** | Cerca nei titoli, nei tag e nel testo di **tutte** le tue pagine, quelle globali e quelle di ogni libro; un risultato proveniente da un altro punto indica dove si trova. Le parole della ricerca devono essere tutte presenti in una pagina; `"two words"` cerca le parole insieme e `drag*` le parole che iniziano per *drag*. |

Un titolo è unico tra le pagine delle stesse note (non conta maiuscole o minuscole) e non può contenere parentesi, una barra verticale (`|`)
o un a capo: un collegamento non potrebbe nominarlo. Rinominare una pagina modifica i collegamenti a essa nelle tue altre pagine.

<a id="links"></a>

## Collegamenti

| Scritto | Porta a |
|---|---|
| `[[Title]]` | La pagina *Titolo* delle stesse note (quelle globali, oppure dello stesso libro). |
| `[[Title\|other words]]` | La stessa pagina, mostrando *altre parole*. |
| `[[global:Title]]` | La pagina *Titolo* delle tue note globali, dalle note di un libro. |
| `[[<book uuid>:Title]]` | La pagina *Titolo* delle note di un libro. |

**Immagini.** In Modifica, **Aggiungi immagine** carica un'immagine nella pagina (oppure la si trascina lì). Le immagini della pagina sono elencate sotto il suo testo: clicca su una per inserirla nel testo dove si trova il cursore (come `![name](resource:…)`), e la croce la rimuove dalla pagina
quando salvi. Il pulsante di copia copia l'immagine negli appunti, per incollarla in un altro programma (i browser lo consentono solo
su una pagina servita in HTTPS o dal proprio computer). Un'immagine ancora mostrata dal testo resta. Le immagini vengono incluse quando il libro viene copiato o salvato in un backup.

Non devi ricordare titoli o id: mentre digiti `[[` nel testo, sotto compare un elenco che suggerisce ciò che corrisponde a quanto hai
scritto finora: le pagine di queste note, le tue **note globali** e i tuoi **libri** (con le cartelle in cui si trovano). Clicca su una voce,
oppure scegli con i tasti freccia e Invio. Una pagina completa il collegamento. Le note globali o un libro inseriscono il loro prefisso
(`global:`, l'uuid del libro), e l'elenco mostra allora le loro pagine. Esc nasconde l'elenco finché non digiti di nuovo.

Una pagina di un altro libro o delle note globali si apre nello stesso punto, con una riga che indica di chi è la pagina.

<a id="where-they-are-kept"></a>

## Dove sono conservate

Le pagine sono memorizzate nel database insieme al tuo account; gli altri utenti non le vedono mai. Le pagine di un libro si trovano nei suoi
[backup](books/backups.md) e nelle copie e tornano con esse; vengono eliminate in modo definitivo quando il libro viene eliminato in modo definitivo.
Le note globali sono conservate insieme al resto dei tuoi dati nei backup del database dell'amministratore.
