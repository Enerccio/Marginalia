---
label: Esportare un libro
order: 55
---

# Esportare un libro

L'esportazione trasforma la storia in un file che puoi leggere, stampare, inviare o pubblicare altrove. A differenza di un
[backup](backups.md), contiene solo il testo, come un libro finito.

Viene esportato solo il [ramo attivo](branches-and-story-tree.md), cioè le stesse parti che mostra l'editor della storia. Per esportare
un'altra versione della storia, passa prima a quel ramo.

<a id="exporting"></a>

## Come esportare

1. Apri il libro e vai alla scheda **Storia**.
2. Apri il menu delle impostazioni (⚙) nella barra in basso e scegli **Esporta la storia**.
3. Compila la finestra di dialogo e scegli **Esporta**.
4. Marginalia raccoglie le parti del ramo e scrive il file, il che richiede un momento per un libro lungo. Una barra di
   avanzamento mostra a che punto è.
5. Quando il file è pronto, una finestra di dialogo ti permette di scaricarlo. Scegli il pulsante **Scarica** per salvarlo.

![La finestra di dialogo Esporta la storia](../../images/export-dialog.png)

| Campo | |
|---|---|
| **Formato** | Il tipo di file, vedi sotto. |
| **Stile di stampa** | Solo per i formati che hanno font e colori (HTML, Word, PDF, EPUB). L'aspetto del testo, scelto tra gli stili *per le esportazioni*: l'applicazione ne include uno per ciascuno di questi formati, **Pagina HTML**, **E-book (EPUB)**, **Libro PDF** e **Documento Word**, che riproducono l'aspetto che le esportazioni hanno sempre avuto e vengono scelti automaticamente quando selezioni il formato; puoi anche crearne di tuoi, vedi [Stili di stampa](#print-styles). Lo stile che hai scelto per il formato in [Settings → Exports](../account.md#exports) è quello preselezionato. |
| **Nome del file** | Nome del file scaricato senza l'estensione, che Marginalia aggiunge. All'inizio è il nome del libro. |
| **Titolo del libro** | Il titolo nel file (frontespizio e proprietà del file). All'inizio è il nome del libro; modificarlo non rinomina il libro. |
| **Autore** | All'inizio è il tuo nome completo preso dal tuo [account](../account.md). Se è vuoto, non viene indicato alcun autore. |
| **Dal messaggio**, **Al messaggio** | Quali parti esportare. Le parti si contano a partire da 1 nell'ordine della storia, quelle senza testo non vengono contate. Lascia vuoto **Al messaggio** per esportare fino alla fine. |
| **Includi il frontespizio** | Fa iniziare il file con una prima pagina che riporta il titolo e l'autore. |
| **Includi la dichiarazione di paternità** | Chiude il file con una breve dichiarazione su chi ha scritto le parole: quante parole hai scritto tu e quante ne ha generate un modello, in numero di parole e in percentuale, con i modelli usati. Alcuni editori e concorsi la richiedono. Viene calcolata dalla [cronologia delle versioni](version-history.md) delle parti esportate (vedi [Evidenziare il testo generato](story-editor.md#highlighting-generated-text)). Non è disponibile per la chat di SillyTavern. La formulazione è un modello in [Settings → Exports](../account.md#exports). |

![L'esportazione completata, pronta da scaricare](../../images/export-download.png)

<a id="formats"></a>

## Formati

| Formato | |
|---|---|
| **Testo semplice** (`.txt`) | Solo il testo in UTF-8. La formattazione come il *corsivo* viene eliminata, i paragrafi sono separati da una riga vuota. |
| **Markdown** (`.md`) | Il testo così com'è scritto nella storia, per editor come Obsidian o Typora, un sito statico o un repository. Enfasi, titoli, citazioni, elenchi, blocchi di codice e stacchi di scena restano in Markdown. L'HTML grezzo nel testo viene mantenuto come è stato digitato, è il lettore Markdown a decidere se mostrarlo. |
| **HTML** (`.html`) | Una pagina con uno stile simile a quello di un libro già incluso, così appare uguale in ogni browser. Si può stampare e non ha file esterni. |
| **Documento Word** (`.docx`) | Si apre con Word, LibreOffice e programmi simili. Testo giustificato, con titolo e autore impostati nelle proprietà del file. |
| **PDF** (`.pdf`) | Pagine A5 con font incorporati che coprono il testo latino, greco e cirillico, e un font giapponese incluso (Noto Sans JP) per kana, kanji e punteggiatura giapponese. Il testo in altre scritture (caratteri solo cinesi, coreano, arabo) non viene disegnato: il PDF non ha un font per esso. |
| **EPUB** (`.epub`) | Un e-book per e-reader e app di lettura. I libri lunghi vengono divisi in più file all'interno dell'EPUB, così i lettori restano veloci. |
| **HTML per Archive of Our Own** (`.html`) | Per pubblicare su AO3, vedi [sotto](#for-other-tools). |
| **Markdown con front matter** (`.md`) | Per i generatori di siti statici, vedi [sotto](#for-other-tools). |
| **Chat di SillyTavern** (`.jsonl`) | La storia in forma di chat, vedi [sotto](#for-other-tools). |
| **Vault di Obsidian** (`.zip`) | I capitoli e il lorebook come note collegate, vedi [sotto](#for-other-tools). |
| **LaTeX** (`.zip`) | Un progetto LaTeX del libro (`main.tex` e le immagini), vedi [sotto](#for-other-tools). |

Il testo delle parti è in Markdown. Enfasi, titoli, citazioni, elenchi, blocchi di codice e stacchi di scena (`---`) vengono mantenuti in
ogni formato che può mostrarli. L'HTML grezzo nel testo viene mostrato come testo, mai eseguito.

<a id="footnotes"></a>

## Note a piè di pagina

Una nota a piè di pagina si scrive nel testo di una parte come `[^1]` nel punto in cui va il richiamo e `[^1]: the note` su una riga a sé (l'etichetta può essere una parola qualsiasi). Tutti i formati le supportano: **Markdown** mantiene la sintassi; **HTML**, **EPUB** e **HTML per Archive of Our Own** mettono un piccolo numero in apice che rimanda alle note sotto il testo della parte (AO3 riceve il markup semplice che il suo editor conserva); il **testo semplice** scrive il richiamo come `[1]` e le note come righe che iniziano con `[1]` dopo il testo della parte, che è l'aspetto di una nota di chiusura. **Word** e **PDF** hanno vere note a piè di pagina: il richiamo è un piccolo numero in apice e la nota sta in fondo alla stessa pagina, in un corpo più piccolo (nel PDF sotto un breve filetto, e le pagine vengono impaginate finché ciascuna non ha lo spazio che le sue note richiedono; Word numera e posiziona le note da sé, quindi seguono il testo se modifichi il documento). Anche le estensioni possono usarle: l'estensione Conlang Translator scrive la traduzione inglese di ogni battuta come nota a piè di pagina.

<a id="images"></a>

## Immagini

Le [immagini](story-editor.md#images) delle parti vengono collocate dove indica la loro posizione (dopo il testo, a meno che tu non abbia scelto un altro
punto), con le didascalie, nella larghezza che hai assegnato loro (una percentuale della larghezza del testo; senza larghezza l'immagine mantiene
le sue dimensioni, ridotte per stare nella pagina). Non tutti i formati possono affiancare il testo a un'immagine:

| Formato | |
|---|---|
| **HTML**, **EPUB** | Incorporate (nella pagina, o come file del libro). Il testo scorre intorno alle immagini a sinistra o a destra; un'immagine al centro sta tra due colonne di testo. Su uno schermo stretto vanno sopra il testo, e un lettore senza colonne (alcuni e-reader) mostra il primo testo, l'immagine e il resto uno sotto l'altro. Le immagini vicine tra loro nello stesso punto stanno in fila. |
| **Documento Word** | L'immagine intorno a cui scorre il testo è in una piccola tabella che Word posiziona di lato o al centro, e Word le fa scorrere il testo intorno (da entrambi i lati per quella al centro, riga per riga); la didascalia è sotto l'immagine. Le immagini con una larghezza che stanno affiancate formano una riga di una tabella. |
| **PDF** | Il testo scorre intorno alle immagini di lato, la didascalia è disegnata sotto l'immagine. Un'immagine al centro sta tra due colonne di testo allineato a sinistra (una fascia che non sta in fondo a una pagina inizia in quella successiva). Le immagini con una larghezza che stanno affiancate formano una fila. Un'immagine troppo alta per il resto della pagina va alla pagina successiva. |
| **Markdown** | Incorporate nel file come immagini `![caption](data:...)` con la didascalia in corsivo sotto, così resta un unico file. La posizione all'interno del testo viene mantenuta; la larghezza e il testo che scorre intorno no. Non tutti i lettori mostrano le immagini incorporate (GitHub non lo fa), e un libro con molte immagini ha righe molto lunghe, quindi allega immagini alle parti solo se le vuoi in un'esportazione Markdown. |
| **Testo semplice** | Segnalate con `[Image]` o `[Image: caption]` al loro posto nel testo. |
| **HTML per Archive of Our Own** | Segnalate con `[Image: caption]`: AO3 accetta immagini solo da link. |
| **Vault di Obsidian** | Salvate nella cartella `Attachments` del vault e incorporate nella nota del loro capitolo al loro posto, con la didascalia in corsivo. |
| **LaTeX** | Salvate nella cartella `images` del progetto e inserite nel testo al loro posto (una figura con la larghezza dell'immagine, mai più larga del testo) con la didascalia sotto. Il testo non scorre intorno a esse. |
| **Chat di SillyTavern** | Escluse, una chat ha solo testo. |
<a id="for-other-tools"></a>

## Per altri strumenti

Questi formati sono pensati per uno strumento che li legge, non per la lettura. Non hanno la scelta *Stile di stampa*.

**HTML per Archive of Our Own.** AO3 chiede il titolo, l'autore e i titoli dei capitoli in campi propri ed elimina ciò che non
conosce (blocchi di stile, la pagina attorno al testo, le immagini che non sono link), quindi il file non ha il frontespizio. Aprilo in un browser per vedere l'opera così
come apparirà dopo aver incollato il testo. Ogni capitolo (una parte che inizia con un'intestazione e le parti successive fino all'intestazione seguente) ha il proprio titolo sopra due
commenti, `BEGIN chapter N` e `END chapter N`: copia ciò che sta tra i due nell'editor HTML del capitolo su AO3 e il titolo nel
relativo campo del titolo. Il testo è HTML pulito senza interruzioni di riga tra i tag, perché AO3 trasforma ogni interruzione di riga in un `<br>`.

**Markdown con front matter.** Lo stesso Markdown del formato *Markdown*, ma il file inizia con un blocco YAML (`title`, `author`, `lang`,
`date` dell'esportazione) che Jekyll, Hugo, Eleventy e generatori simili leggono, al posto del frontespizio; **Includi il frontespizio** non ha alcun effetto
su di esso. Il blocco è un modello che puoi modificare in [Settings → Exports](../account.md#exports) (`{{title}}`, `{{author}}`, `{{language}}`,
`{{exportDate}}`; il titolo e l'autore hanno già i caratteri di escape per l'uso tra virgolette doppie).

**Chat di SillyTavern.** Un file JSON Lines che l'importazione delle chat di SillyTavern legge: il personaggio prende il nome del libro e tu sei
l'autore. Ogni parte della storia è un messaggio del personaggio (il testo) e, quando la parte è stata scritta con delle istruzioni, queste lo precedono come
tuo messaggio. Il ragionamento del modello, se la parte ne ha, viene conservato come ragionamento del messaggio. Il frontespizio non si applica.

**Vault di Obsidian.** Uno ZIP con una cartella che prende il nome del libro; estrailo e apri la cartella come vault. Contiene una nota che prende il nome del libro (il
front matter, il frontespizio e gli elenchi dei capitoli e del lore), una nota per ogni capitolo in `Chapters` (con link al capitolo precedente e a quello
successivo), una nota per ogni voce abilitata del [lorebook](../lorebooks/index.md) del libro e dei suoi sotto-lorebook in `Lore/<lorebook>` (i tag
della voce sono i tag della nota, il suo commento è un callout) e le immagini in `Attachments`. In ogni nota la prima menzione del nome di
una voce (un nome di almeno tre caratteri, a parole intere, scritto esattamente così) è un link alla sua nota, quindi la vista a grafo mostra quale voce compare in quale
capitolo. Una parte con un'intestazione inizia un capitolo; le parti prima della prima intestazione formano la nota *Inizio* (o *Storia* quando il libro non ha intestazioni).
Il front matter e il frontespizio sono modelli che puoi modificare in [Settings → Exports](../account.md#exports).

**LaTeX.** Uno ZIP con una cartella che prende il nome del libro. `main.tex` è un `book` che si compila con `pdflatex`, `xelatex` o `lualatex` e le immagini delle parti sono in `images`. Il frontespizio è un `titlepage` ricavato dal
[modello del frontespizio](../account.md#exports). L'intestazione di livello più alto della storia è un capitolo, il livello successivo una sezione e così via; non sono
numerate (è la storia stessa a dare un nome ai capitoli) ma sono elencate in un indice. Enfasi, virgolette, elenchi, blocchi di codice e stacchi di scena
diventano ciò che sono in LaTeX, le note a piè di pagina sono vere note a piè di pagina, i caratteri che hanno un significato per LaTeX sono scritti come testo e la lingua
del libro determina la sillabazione (`babel`) quando è una di quelle comuni. Un libro con testo in giapponese, cinese o coreano richiede `xelatex` o `lualatex` (`pdflatex` si ferma con un messaggio): il file carica per esso `xeCJK` o
`luatexja` e con `xelatex` imposti un font che abbia i tuoi caratteri (la riga da modificare è nel commento sopra di essa, per esempio
`\setCJKmainfont{Noto Serif CJK JP}`), altrimenti viene usato solo il font cinese incluso in `xeCJK`. Carica lo ZIP su [Overleaf](https://www.overleaf.com) oppure estrailo
ed esegui `pdflatex main.tex` (due volte, per l'indice). Lo stile di stampa non si applica: l'aspetto è quello della classe, modificalo nel
preambolo di `main.tex`.

<a id="print-styles"></a>

## Stili di stampa

L'esportazione usa gli stili di testo di [Settings → Styles](../account.md#styles) contrassegnati come **For exports**. Gli stili sono per i libri
(la storia e il lettore) oppure per le esportazioni: il menu *Cambia gli stili del testo* e il lettore mostrano solo il primo tipo, la finestra di esportazione solo il
secondo. I quattro stili integrati corrispondono all'aspetto dei formati; usa **Duplica** su uno di essi (o su uno stile per i libri, spuntando **For exports**) per crearne uno tuo, per
esempio lo stile Book su carta. Lo stile viene adattato alla carta: i colori che dipendono dal tema dell'applicazione (il testo chiaro del tema
scuro) diventano quelli scuri adatti a una pagina bianca.

| Formato | Cosa fornisce lo stile |
|---|---|
| **HTML** | L'intero foglio di stile dello stile, compresi il **CSS personalizzato**, i **capilettera**, la larghezza del testo e lo sfondo; il frontespizio e l'indice mantengono l'aspetto del formato. |
| **EPUB** | Il foglio di stile dello stile senza il CSS personalizzato (non tutti gli e-reader lo comprendono; alcuni lettori impostano anche font e dimensioni propri). |
| **PDF** | La famiglia di font (con grazie, senza grazie o a spaziatura fissa tra i font incorporati, scelta in base alla pila di font), la dimensione, l'altezza della riga, l'allineamento, lo spazio tra i paragrafi, il rientro della prima riga, il **colore di sfondo** della pagina (l'intera pagina, frontespizio compreso), i colori del testo, del corsivo, del grassetto, delle citazioni, delle intestazioni e dello stacco di scena, l'allineamento e la dimensione delle intestazioni e il simbolo dello stacco di scena. |
| **Documento Word** | Come il PDF, con il font indicato nello stile (Word ne mostra uno proprio quando il computer non lo ha) invece di quelli incorporati. Lo sfondo è il colore della pagina: Word lo mostra sullo schermo, ma non lo stampa a meno che *Print background colors and images* non sia attivo nelle sue opzioni di stampa. |

I capilettera, il CSS personalizzato (PDF, Word, EPUB), il maiuscoletto delle intestazioni e la larghezza del testo non vengono riprodotti nei file PDF e
Word.

<a id="title-page-template"></a>

## Modello del frontespizio

Il frontespizio è scritto a partire da un modello, lo stesso per tutti i formati. Modificalo in [Settings → Exports](../account.md#exports): il modello è Markdown
con `{{title}}` (il titolo del libro indicato nella finestra) e `{{author}}`, per esempio `## {{title}}` e una riga `written by {{author}}`. Quello predefinito è il
titolo come intestazione e l'autore in corsivo.

Gli stessi modelli (il frontespizio, il front matter, la dichiarazione di paternità) possono essere modificati **per un singolo libro o per una cartella**: nella scheda *Prompt* del libro e nella
finestra della cartella, **Impostazioni dell'estensione** ha un pannello per ogni formato di esportazione, con un campo per ciascuno dei suoi modelli. Viene usata per prima la versione propria del libro, altrimenti quella della
cartella più vicina al di sopra di esso, altrimenti la tua da *Settings → Exports*, altrimenti quella predefinita, così una serie può avere un proprio frontespizio. Un campo vuoto viene ereditato, e indica da dove.
<a id="table-of-contents"></a>

## Sommario

Quando il testo contiene capitoli, il file riceve un sommario dopo il frontespizio. Un capitolo è una parte della
storia che contiene un titolo Markdown (una riga che inizia con `#`, per esempio `# Chapter 3: The Harbour`): è la stessa regola che il
plugin [Chapter Marker](../extensions/chapter-marker.md) usa nella barra laterale della storia. Il primo titolo di una parte è il titolo del capitolo, le parti
senza titolo appartengono al capitolo che le precede. Una storia senza alcun titolo non ha un sommario.

Le parole che l'esportazione aggiunge da sé, come il titolo del sommario, sono nella lingua del libro (impostata nelle
impostazioni del libro), non nella lingua dell'interfaccia; per una lingua di cui l'applicazione non ha i testi si usa l'inglese.

![Il frontespizio e il sommario di un PDF esportato](../../images/export-result.png)

In PDF, Word ed EPUB ogni capitolo inizia su una nuova pagina. Anche il frontespizio e il sommario occupano pagine
proprie.

Le voci sono collegamenti ai capitoli:

| Formato | |
|---|---|
| **HTML** | Collegamenti ai capitoli della pagina. |
| **PDF** | Voci cliccabili con la pagina del capitolo; i capitoli compaiono anche nella struttura (segnalibri) che il lettore PDF mostra accanto alle pagine. |
| **EPUB** | Il sommario del lettore, che è anche una pagina del libro dopo il frontespizio. |
| **Documento Word** (`.docx`) | Voci cliccabili con la pagina del capitolo. All'apertura del file Word chiede di aggiornare i campi: rispondi **Sì** per inserire i numeri di pagina (LibreOffice li inserisce da sé). È un elenco di collegamenti e non un campo sommario di Word. |
| **Markdown** | Nessun sommario. I titoli dei capitoli restano nel testo, e la maggior parte degli editor Markdown ne ricava una struttura. |
| **Testo semplice** | Nessun sommario. |

<a id="page-numbers"></a>

## Numeri di pagina

I file PDF e Word hanno il numero di pagina nel piè di pagina di ogni pagina tranne il frontespizio. Il numero è la
posizione della pagina nel file, quindi il frontespizio è pagina 1 e la prima pagina successiva è pagina 2. Gli altri formati
non hanno pagine proprie.

<a id="the-title-page"></a>

## Il frontespizio

Con **Includi il frontespizio**, il file inizia con il titolo del libro e l'autore in una pagina a sé. La pagina è
ricavata da un modello integrato (`DEFAULT_EXPORT_HEADER_TEMPLATE`), che per ora non si può modificare nell'applicazione.

<a id="good-to-know"></a>

## Buono a sapersi

- L'esportazione è un'istantanea del ramo nel momento in cui scegli **Esporta**. Le parti generate o modificate in seguito non sono
  nel file.
- Il file esportato viene conservato solo finché non chiudi la finestra di download. Se ti serve più tardi, esporta di nuovo.
- Riassunti, lorebook, istruzioni e il ragionamento del modello non vengono esportati, solo il testo e le immagini delle parti. Per salvare
  tutto, fai un [backup](backups.md).
