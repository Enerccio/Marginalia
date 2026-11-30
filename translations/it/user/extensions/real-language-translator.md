---
label: Traduttore in lingua reale
order: 3
---

# Traduttore in lingua reale

Permette ai personaggi della tua storia di parlare una **lingua reale**: una storia ambientata in Giappone può essere scritta in inglese da te e dal modello, e il discorso diretto dei personaggi diventa
giapponese autentico (kana e kanji, oppure romaji), con l'inglese conservato dietro. È il [Conlang Translator](conlang-translator.md) per una lingua che esiste: la stessa idea e le stesse
schermate, senza un lessico.

!!!
Il testo della storia contiene la **traduzione**. Tutto ciò che legge la storia per passarla a un modello (la generazione successiva, i riassunti, la scansione dei lorebook, le annotazioni, le altre estensioni)
legge l'**inglese** da cui il discorso è stato tradotto, quindi tu scrivi e guidi la storia in inglese. Un clic su un discorso tradotto mostra l'inglese.
!!!

!!!warning Lavori in corso
La traduzione di parti, intervalli e frasi, le impostazioni, la scheda del libro, il visualizzatore, l'esportazione e i [comandi](#commands) ci sono. Un secondo passaggio che rifinisce la traduzione,
più lingue reali in un solo libro e una lingua per ciascun personaggio non ci sono, vedi [Limiti](#limits).
!!!

<a id="the-idea"></a>

## L'idea

1. Una **lingua** è un breve insieme di regole per il traduttore: la **scrittura** (kana e kanji, solo kana, romaji), se vengono scritti i **suffissi onorifici** dei nomi, come viene scelto il
   **registro del discorso** in base al rapporto tra chi parla e chi ascolta, come si scrivono i **nomi** e qualunque altra cosa vuoi che sia rispettata. Il modello conosce già la lingua, quindi
   non c'è alcun lessico. Le lingue sono conservate nelle tue impostazioni, una volta sola, e le può usare un numero qualsiasi di libri.
2. Un **libro** (o una cartella di libri) sceglie la propria lingua. Una parte viene tradotta **a mano** dal suo menu, **da sola** quando è definitiva, oppure **un intervallo alla volta**.
3. Una sola richiesta al modello per ogni parte classifica ogni discorso diretto (è detto nella lingua, o in inglese, da questo personaggio, ed è compreso da chi ascolta?) e traduce il discorso
   che lo è, con la voce e il registro richiesti dal personaggio e dal rapporto.
4. L'inglese viene conservato (nei dati del libro, come *originale* del discorso) ed è letto da ogni modello. La traduzione è il testo originale: ciò che vi modifichi a mano resta, e una parte che
   modifichi non viene mai sovrascritta a tua insaputa.

L'estensione controlla ciò che può senza costi: il discorso citato deve trovarsi nella parte, la lingua deve essere quella del libro e la traduzione deve essere nella **scrittura** che hai chiesto (una traduzione
in romaji che contiene kanji, o una in soli kana con dei kanji, viene conservata e *segnalata*). Non può controllare il giapponese in sé: leggi qualche parte prima di avviare un lavoro lungo.

<a id="languages"></a>

## Lingue

Una lingua si modifica in **Settings → Extension Settings → Real Language Translator**.

| Pulsante | |
|---|---|
| **Add** | Una nuova lingua. Parte da uno dei **modelli predefiniti** (giapponese in kana e kanji, solo in kana, in romaji, oppure un'altra lingua) che compila i campi; cambia quello che vuoi. |
| **Edit**, **Delete**, **Move up**, **Move down** | La lingua selezionata. L'eliminazione chiede conferma. |
| **Duplicate** | Una copia indipendente con un nuovo nome. Un libro che sceglie una lingua la condivide con ogni altro libro che la sceglie; la copia è il modo per riservare una lingua a un solo libro. |

L'editor ha questi campi:

![Le lingue nelle impostazioni](../../images/plugin-reallang-settings.png)

| Campo | |
|---|---|
| **Name** | Come la chiami tu ("Giapponese, romaji per il romanzo"). |
| **The language as the model names it** | La parola con cui il modello risponde per un discorso in quella lingua ("Japanese"); se vuoto: il nome. |
| **Script** | *Kana and kanji*, *Kana only*, *Romaji (Latin letters)*, oppure *Another script (not checked)*. |
| **Write the honorific suffixes of names** | san, sama, kun... |
| **Also write how it is read (romaji)** | Il modello scrive anche la lettura della traduzione; il riquadro a comparsa la mostra sopra l'inglese. |
| **Politeness and speech level**, **Names of people and places**, **Other rules** | Brevi testi per il traduttore. I modelli predefiniti per il giapponese forniscono un testo per i primi due (forma piana tra pari in confidenza, forma cortese con gli estranei, keigo verso i superiori; un nome straniero in katakana). |

![L'editor di una lingua](../../images/plugin-reallang-editor.png)

Sotto l'elenco ci sono le scelte che libri e cartelle **ereditano** da te: la lingua, se una parte viene tradotta da sola, e il modello e il protocollo della traduzione. Salva con **Save** la
schermata Settings per conservare le modifiche.

<a id="choosing-the-language-of-a-book"></a>

## Scegliere la lingua di un libro

La scheda **Prompts** della finestra del libro, sotto *Extension Settings*, ha i campi dell'estensione; la finestra della cartella ha gli stessi. Vuoto significa *eredita*: prima dalla cartella superiore, poi dalle tue impostazioni.

| Campo | |
|---|---|
| **Language of the speech** | La lingua in cui il libro viene tradotto. Se vuoto: il libro non viene tradotto. |
| **Translate a new part by itself** | Una parte viene tradotta quando è definitiva: dopo una generazione, dopo l'annotazione automatica e la riscrittura se il libro le prevede, come passaggio di [ciò che segue la parte](../books/story-editor.md#what-follows-a-generated-part) (il pannello delle esecuzioni lo mostra, il suo **Stop** lo ferma). |
| **Model of the translation**, **Protocol of the translation** | Se vuoti: il modello e il protocollo del libro, altrimenti i tuoi predefiniti. |
| **Readers of the published book see** | Ciò che mostra il [visualizzatore](#what-the-reader-sees). |

![I campi di un libro](../../images/plugin-reallang-book.png)

<a id="the-real-language-tab-of-the-book"></a>

## La scheda Real language del libro

La finestra della storia ha una scheda **Real language** (nello stesso pannello dei capitoli e del lorebook) per la lingua di *questo* libro, con **Refresh** per rileggerla.

![La scheda Real language della storia, con i parlanti e il loro livello di comprensione](../../images/plugin-reallang-tab.png)

**Speakers.** Chi parla la lingua **in questo libro** (un libro con [più di una lingua](#more-than-one-language-in-a-book) ha una scheda *Speakers* per ciascuna). In modo predefinito la parlano tutti tranne i personaggi elencati (oppure solo quelli elencati). Il testo ha la precedenza su questa scelta ("disse in inglese",
"la guardia non riuscì a capire una parola"). Per ogni personaggio annota il **genere** e la **voce**: il registro del discorso li segue. Scrivi qui l'età, il rango e come il personaggio si rivolge
agli altri ("un giovane ufficiale, cortese con i superiori, schietto con gli amici"): è questo che permette al traduttore di scegliere tra la forma piana e il keigo. I parlanti appartengono al libro.

Ogni personaggio può anche avere un livello di **comprensione**: *understands nothing*, *knows a few words*, *follows most of it* oppure *follows everything*. Lascialo vuoto (o *follows everything*) e ai
modelli non viene detto nulla. Usalo per le persone che sentono la lingua senza parlarla: *Tomáš: understands nothing (Japanese)*, *Gli altri abitanti del villaggio: follows most of it* (il nome è solo testo, quindi funziona anche un gruppo). I livelli sono
**fissi per tutto il libro** e vengono passati ai modelli come informazione; che cosa ne faccia un personaggio dipende dal modello, e puoi sempre aggiungere altro nelle istruzioni ("Tomáš non capisce quello che dicono").
Arrivano ai modelli in due modi: il **modello della storia** riceve un breve messaggio con i livelli (inserito nel prompt come la Author's Note; la casella sopra l'elenco lo disattiva e il numero dice a quanti
messaggi dalla fine va inserito), e il modello che **revisiona una parte** (*Annotate with AI*) li riceve come sezione dei fatti, così può segnalare un personaggio che reagisce a parole che non può comprendere. Se preferisci
posizionare il testo tu, disattiva l'inserimento e usa la [macro](../templates/macros.md#commands) {%{`{{command::reallang-understanding}}`}%} in un template; accetta un elenco facoltativo di personaggi da includere.

**Languages.** Le altre lingue del libro, oltre a quella indicata nel suo campo **Language of the speech**: vedi [più sotto](#more-than-one-language-in-a-book).

**Quick translate.** Scrivi un testo in inglese, facoltativamente chi lo dice e a chi, e premi **Translate**: il modello lo traduce con le regole della lingua (con più lingue, scegli
quale). Nella storia non viene scritto nulla; la traduzione la copi tu.

**Glossary.** Come si scrivono nella lingua i nomi e le parole speciali della storia (una [sezione più sotto](#the-glossary-of-names-and-special-words)); una scheda *Glossary* per ogni lingua del libro.
<a id="the-glossary-of-names-and-special-words"></a>

## Il glossario dei nomi e delle parole speciali

Senza un glossario il modello sceglie di nuovo in ogni parte come si scrive un nome: `Saellen` è `サエレン` in una parte e resta in caratteri latini in quella successiva, `Tomáš` diventa `トマーシュ` oppure `トマシュ`. Il glossario fissa la scelta una volta per tutte. Una voce comprende

- la **parola** come la scrive la storia (`Saellen`, `witch`), la chiave della voce, senza distinzione tra maiuscole e minuscole;
- **come si scrive** nella lingua (`サエレン`, `魔女`), oppure *keep it as it is* per un titolo, un luogo o un termine inventato che non va tradotto;
- **come si legge** (facoltativo, per una lingua con una lettura: `魔女` letto `ウィッチ`), e una **nota** per il traduttore (il titolo onorifico che riceve il personaggio, l'ordine del cognome);
- se **si applica**.

**Tre livelli, uniti.** Il glossario di una lingua si trova su tre livelli: la **lingua** (nel suo editor, in *Settings → Extension Settings*: i nomi e i termini di tutti i libri in questa lingua), le **cartelle** in cui si trova il libro (una serie definisce i nomi che i suoi libri hanno in comune; le cartelle si annidano) e il **libro** (il suo glossario, quello usato di più). Il modello riceve l'*unione*; per la stessa parola **vince il livello più vicino**, perciò un libro può scrivere un nome in modo diverso dalla sua cartella. La scheda *Glossary* della scheda *Real language* li mostra tutti con il livello da cui proviene ciascuna voce e modifica una voce là dove si trova. Una parola di un livello superiore che questo libro non deve usare viene **disattivata per questo libro** (una voce del libro che è spenta; la si riattiva allo stesso modo, oppure la si elimina per riavere la parola del livello superiore). Una voce del libro può essere **spostata in alto**, in una cartella o nella lingua, quando si rivela comune. Il glossario di una cartella e di un libro è conservato **per ogni lingua** del libro, perché un nome si scrive in modo diverso in ogni lingua.

**Che cosa ne fa la traduzione.** Il glossario fa parte della richiesta, così il modello scrive le parole come sono elencate. Un glossario fino a 100 voci va per intero in ogni richiesta (un server che mette in cache il prompt lo legge una volta sola); uno più grande viene inviato con le voci che riguardano la parte. Dopo la risposta il plugin lo **controlla**: una battuta il cui testo inglese contiene una parola del glossario, ma la cui traduzione non la scrive come indica il glossario, viene mantenuta e **segnalata** (decide l'autore). Un nome di cui il modello **ha dovuto scegliere** la forma scritta, e che il glossario non elenca, viene aggiunto al glossario del libro come **proposta** (la colonna *Status* riporta *Proposed*; una scheda *Glossary* aperta la mostra subito): da quel momento il modello la usa, e *Accept* indica che l'hai esaminata, oppure *Edit* la modifica. Una parola che un livello qualsiasi ha già (anche se disattivata) non viene mai proposta di nuovo.

![Il glossario del libro: le voci dei tre livelli, un nome proposto dal modello attende di essere accettato](../../images/plugin-reallang-glossary.png)

![Una voce del glossario](../../images/plugin-reallang-glossary-entry.png)

![Il glossario in fondo all'editor di una lingua](../../images/plugin-reallang-editor-glossary.png)

I relativi comandi sono nella tabella qui sotto. Una parte che un libro ha tradotto prima che esistesse il glossario conserva la sua traduzione; traducila di nuovo per usare il glossario.

<a id="extracting-the-words-by-model"></a>

## Estrarre le parole con il modello

Scrivere a mano il glossario è un lavoro lento per un libro lungo. La scheda **Word extraction** (accanto alle schede del glossario della scheda *Real language*) fa leggere al modello un **intervallo di parti** e gli fa elencare i nomi e le parole speciali che trova, con la forma che ciascuno ha nella lingua. Tutto ciò che trova e che il glossario non ha ancora viene aggiunto al glossario del libro come **proposta**: il modello la usa dalla richiesta successiva in poi, e tu la accetti, la modifichi o la elimini nella scheda *Glossary*. Nella storia non cambia nulla.

![La scheda Word extraction dopo un'esecuzione: i termini trovati dal modello sono nel glossario come proposte](../../images/plugin-reallang-extraction.png)

- **Language.** Se il libro ha più di una lingua, è la lingua a cui è destinato il glossario.
- **Prompt.** Le istruzioni per il modello: che cosa cercare e come si scrive nella lingua ogni tipo di parola. Scegline uno dalla libreria, oppure *None: only my specification*. Il plugin include un prompt per il giapponese (luoghi e organizzazioni del mondo reale nella loro consueta forma giapponese, nomi stranieri inventati in katakana, nomi giapponesi in kanji con la lettura, termini coniati per il mondo della storia come kanji con una lettura in katakana, *gikun*); è contrassegnato come *built-in* ed è sempre disponibile.
- **Specification.** Testo libero per *questo* libro, aggiunto dopo il prompt: che cosa tralasciare (i personaggi minori), come scrivere qui un certo tipo di parola, una grafia che desideri. Senza un prompt, è tutto ciò che viene detto al modello.
- **From part / To part**, poi **Extract the words**. Le parti vengono lette una dopo l'altra (una parte richiede minuti, con un modello lento), la scheda mostra *Part 3 of 12*, **Stop** si ferma dopo la parte che è in lettura. Una parte che non riesce viene conteggiata e l'esecuzione continua; se il libro non ha una lingua, un modello, oppure né un prompt né una specifica, l'esecuzione termina.

Le parole che il glossario ha già (a qualsiasi livello, anche disattivate) vengono comunicate al modello e non vengono proposte di nuovo, perciò una seconda esecuzione sullo stesso intervallo aggiunge solo le novità. La *categoria* in cui il modello ha messo un termine ("Fictional coined term / gikun") viene scritta nella nota della voce. Non devi descrivere il formato dell'output: il plugin richiede un formato fisso, qualunque cosa dica il prompt.

**La libreria dei prompt.** In *Settings → Extension Settings → Real Language Translator* c'è l'elenco **Extraction prompts**: i tuoi prompt, ciascuno con un nome e le istruzioni, da aggiungere, modificare, eliminare e riordinare. **Copy a built-in prompt** mette nel tuo elenco una copia del prompt incluso, da modificare. I prompt appartengono a te, non a un libro; un libro ricorda quale ha scelto e la sua specifica.

![La libreria dei prompt di estrazione nelle impostazioni](../../images/plugin-reallang-prompts.png)

<a id="more-than-one-language-in-a-book"></a>

## Più di una lingua in un libro

Una storia con personaggi che parlano giapponese e altri che parlano coreano ha bisogno di entrambe le lingue. Un libro indica **per prima una lingua** (il campo qui sopra, che può essere fornito anche da una cartella o dalle tue impostazioni) e la scheda **Languages** aggiunge **altre lingue**
dalla tua libreria, una alla volta, e le toglie di nuovo.

- **Ogni lingua ha i propri parlanti**, in una scheda dedicata. La prima lingua è parlata da tutti tranne che dai personaggi che elenchi, come prima; **una lingua che aggiungi parte come "la parlano solo i personaggi
  elencati" senza nessuno in elenco**, perciò non viene richiesta per nulla finché non elenchi chi la parla. Inserisci un personaggio come eccezione della prima lingua quando la sua è un'altra lingua, altrimenti anche la prima lingua
  viene richiesta per le sue battute (una battuta rivendicata da due lingue resta a quella che viene richiesta per prima). Un personaggio può parlare più di una lingua (inseriscilo in entrambi gli elenchi; il testo della parte dice al modello in quale
  lingua è una battuta).
- **Una richiesta per ogni lingua**: le regole e le note di una sola lingua, e solo le battute dei suoi parlanti. Una parte con battute in due lingue richiede due richieste, una dopo l'altra; la seconda
  legge la parte con l'inglese delle battute della prima e lascia tradotte quelle battute. Una parte in cui il punto di vista e i personaggi presenti sono tutti estranei ai parlanti di una lingua non viene richiesta
  per quella lingua (una parte che non nomina alcun personaggio viene richiesta per ogni lingua che ha dei parlanti).
- **Un passaggio conosce la propria lingua.** **Translate dialogs (real language)**, usato di nuovo per una lingua, lascia stare le battute delle altre, e **Put the English back** può valere per una sola lingua o per tutte.
- **I menu chiedono quale lingua** quando il libro ne ha più di una: il menu di una parte (una delle lingue oppure *All languages*) e il clic destro su una frase selezionata (una sola lingua).
  **Translate parts** ha un campo *Language* (per impostazione predefinita tutte le lingue); *the parts that are not translated* significa "non tradotte in quella lingua".
- **L'esecuzione automatica** traduce una parte nuova in ogni lingua i cui parlanti possono esservi presenti.
<a id="translating"></a>

## Tradurre

- **A mano:** il menu di una parte ha il sottomenu **Translate** (c'è anche con il clic destro sul testo), e al suo interno **Translate dialogs (real language)** (queste voci e **Translate parts (real language)** compaiono solo in un libro che ha una lingua di questo plugin). Una parte già tradotta viene tradotta di nuovo **a partire dal suo inglese**. Un libro con più di una lingua chiede prima [quale](#more-than-one-language-in-a-book).
- **Da sola:** con **Translate a new part by itself**, una parte generata viene tradotta non appena è definitiva. Un *regenerate* di una parte le dà un nuovo testo inglese e rimuove la vecchia traduzione.
- **Seguire una traduzione.** La traduzione di una singola parte (a mano, di una selezione o automatica) non blocca la pagina: è elencata nel [pannello delle esecuzioni](../books/story-editor.md#the-panel-of-the-runs) in basso a sinistra, con la fine del **ragionamento** del modello o della sua **risposta** man mano che arrivano, e un pulsante **Stop**. Nel frattempo la parte mostra *Translating the speech of the part...*, e nient'altro può tradurla. **Stop** annulla subito la richiesta e non ne avvia altre; con più lingue, quelle scritte prima dell'interruzione restano tradotte. La traduzione di un [intervallo](#translating) ha una finestra propria, che resta aperta accanto alla storia.
- **Battute sfuggite al modello:** a volte una traduzione lascia una battuta in inglese. **Translate → Translate missing dialogs (real language)** nel menu di una parte traduce solo le battute ancora in inglese e lascia com'erano quelle tradotte; con del testo selezionato, la voce del clic destro **Translate → Translate missing dialogs in selection (real language)** fa lo stesso per le battute toccate dalla selezione. Il modello riceve la parte così com'è, con le battute tradotte al loro posto, e gli si chiedono solo quelle ancora in inglese, quindi l'operazione costa meno della traduzione dell'intera parte. Vengono scritte soltanto battute, perciò non è un modo per tradurre una frase che il modello non considera parlato: per quella usa *Translate selected text*.
- **Una frase scritta da te:** selezionala nel testo di una parte, fai clic destro e scegli **Translate → Translate selected text (real language)**. Il modello la traduce tenendo conto della storia che la circonda; l'inglese viene
  conservato come originale. Una selezione che contiene una battuta già tradotta viene rifiutata.
- **Un intervallo:** **Translate parts (real language)** nel menu degli strumenti della storia apre una finestra che resta aperta accanto alla storia: *Translate the parts that are not translated*, *Translate the
  translated parts again* o *Put the English back*, da una parte a un'altra, con un pulsante **Stop**.

![La finestra che traduce un intervallo di parti](../../images/plugin-reallang-range.png)

Una traduzione viene salvata come qualsiasi modifica del testo: la cronologia della parte riceve una versione, la parte **non viene segnata come modificata** e l'inglese è conservato. **Una battuta che hai cambiato a mano viene
lasciata com'è** quando la parte viene tradotta di nuovo o riportata in inglese, perché contiene le tue parole.

<a id="what-the-reader-sees"></a>

## Che cosa vede il lettore

Una battuta tradotta ha una **linea punteggiata**; un clic su di essa mostra l'inglese in un riquadro a comparsa: la lettura (quando la lingua la richiede), chi l'ha detta e se chi ascolta non la capisce, e una
nota rossa quando hai modificato la traduzione dopo che era stata fatta.

**Edit the source** (un pulsante nel riquadro, solo nelle tue viste) apre una finestra con la traduzione così come compare nella storia e l'inglese che i modelli leggono. Usalo quando un madrelingua ha corretto
a mano il giapponese e ora l'inglese dice qualcosa di diverso, o quando il modello ha sbagliato l'inglese. Salvando, la battuta riceve il suo nuovo inglese, la traduzione com'è adesso diventa quella a cui l'inglese si riferisce
(la nota rossa scompare) e i modelli leggono il nuovo inglese al suo posto. Il testo della parte non cambia. `reallang-edit-source` fa lo stesso dalla riga di comando.

**Search and replace in the sources** (il pulsante con le frecce in cima alla scheda *Real language*) apre la finestra di ricerca e sostituzione dell'applicazione sugli originali inglesi delle battute tradotte
del ramo attivo (testo semplice o espressione regolare). Cambiano solo gli originali; le parole della traduzione vera e propria si sostituiscono con la ricerca e sostituzione del libro.

![La finestra che modifica l'originale di una battuta](../../images/plugin-reallang-source.png)

![Ricerca e sostituzione sugli originali inglesi delle battute](../../images/plugin-reallang-search-replace.png)

![Una battuta tradotta con l'inglese in un riquadro a comparsa](../../images/plugin-reallang-story.png)

Il [libro pubblicato](../books/publishing.md) la mostra nel modo richiesto dal libro, con **Readers of the published book see**: *the translation, the English on click* (l'impostazione predefinita), *the translation
only* (l'inglese non viene mai inviato al browser del lettore) o *the English only*.

<a id="exporting"></a>

## Esportare

Quando il libro contiene battute tradotte, la finestra di [esportazione](../books/export.md) ha il campo **Translated speech (real language)**: *the translation as it is*, *the English only*, *the translation with
the English in footnotes* o *the English with the translation in footnotes*. Un'esportazione non modifica mai il testo salvato del libro.

![La finestra di esportazione con le battute tradotte](../../images/plugin-reallang-export.png)

<a id="together-with-the-conlang-translator"></a>

## Insieme al Conlang Translator

Un libro può contenere entrambe le cose: una lingua inventata per gli elfi e il giapponese per la città. Ogni plugin ha i propri parlanti, la propria impostazione della lingua e i propri passaggi, e i passaggi dei due non
interferiscono tra loro. L'inglese che ogni modello legge li contiene di nuovo entrambi. L'[esportazione](../books/export.md) riunisce le note a piè di pagina di entrambi in un'unica numerazione, e il visualizzatore disegna le battute di entrambi nella stessa pagina. Imposta
lo stesso valore in **Readers of the published book see** per entrambi: una pagina viene disegnata una sola volta, dal plugin che ci arriva per primo.
<a id="commands"></a>

## Comandi

Tutto ciò che fanno le schermate è anche un comando, per la [riga di comando](../commands/index.md) e per gli [agenti](../agents.md). Una lingua si indica con il suo **nome** (maiuscole e minuscole non contano) o con il suo id; una parte con il suo handle o
con la sua posizione sul ramo attivo (la prima parte è 1).

| Comando | |
|---|---|
| `reallang-list`, `reallang-create`, `reallang-update`, `reallang-delete` | La libreria. `reallang-create` accetta un `preset` (`ja-kana-kanji`, `ja-kana`, `ja-romaji`, `other`). `reallang-delete` chiede conferma. |
| `reallang-set-book-language` | La lingua del libro aperto (il campo **Lingua dei dialoghi** delle sue *Extension Settings*). |
| `reallang-add-book-language`, `reallang-remove-book-language` | Le altre lingue del libro aperto. La rimozione chiede conferma all'utente. |
| `reallang-status` | La lingua del libro e quali parti sono tradotte. |
| `reallang-translate-part`, `reallang-translate-range`, `reallang-translate-sentence`, `reallang-translate-text`, `reallang-revert-to-source` | Tradurre: una parte (`missingOnly` traduce solo le battute ancora in inglese, `within` cita un brano per limitare l'operazione a quello), un intervallo (`mode` *new* o *again*), una frase di una parte, un testo che viene solo restituito, e la ritraduzione in inglese. Con `language`, facoltativo, riguardano una sola lingua del libro (tutte per impostazione predefinita, la prima per una frase o un testo). |
| `reallang-glossary`, `reallang-glossary-set`, `reallang-glossary-remove`, `reallang-glossary-accept`, `reallang-glossary-switch`, `reallang-glossary-move` | Il [glossario](#the-glossary-of-names-and-special-words) del libro aperto in una lingua: leggere le voci unite con il loro livello, aggiungere o modificare una voce a un `level` (`language`, `folder` con il nome `folder`, `book`), rimuoverne una (chiede conferma), accettare le proposte, disattivare o riattivare per il libro una parola di un livello superiore, spostare verso l'alto una voce del libro. |
| `reallang-extract-terms`, `reallang-extraction-set` | L'[estrazione delle parole](#extracting-the-words-by-model): `reallang-extraction-set` sceglie il `prompt` e scrive il `specification` del libro aperto (ciò che viene omesso resta), `reallang-extract-terms` legge le parti from..to e propone i termini al glossario del libro (`language` per la lingua). |
| `reallang-extraction-prompts`, `reallang-extraction-prompt-set`, `reallang-extraction-prompt-remove` | La libreria dei prompt di estrazione: elencare quelli integrati e i propri, aggiungerne o modificarne uno (indicando uno integrato se ne crea una copia), rimuoverne uno (chiede conferma). |
| `reallang-edit-source` | Imposta l'originale inglese di una battuta tradotta (`part`, `speech` secondo la numerazione di `reallang-list-passages`, `source`); la traduzione così com'è ora vale come quella a cui appartiene. Sostituisce il vecchio originale. |
| `reallang-get-source`, `reallang-list-passages` | Lettura: il testo di una parte come lo leggono i modelli (l'inglese), e le battute tradotte di una parte con la loro lettura e l'inglese. |
| `reallang-speakers`, `reallang-set-speakers-mode`, `reallang-set-speaker`, `reallang-remove-speaker` | Chi parla la lingua nel libro aperto (`language` indica una delle lingue del libro, la prima per impostazione predefinita); `reallang-set-speaker` imposta anche il livello di `understands`. |
| `reallang-set-understanding-prompt` | Se i livelli di comprensione vengono inseriti da soli nel prompt della storia, e a quanti messaggi dalla fine. |
| `reallang-understanding` | Chi non capisce quale lingua, come testo, per la [macro](../templates/macros.md#commands) {%{`{{command::reallang-understanding::<characters>}}`}%} (i personaggi sono facoltativi). |

Una lingua è fatta di poche righe di regole e non ha una copia di lavoro per l'esecuzione di un agente (il Conlang Translator copia una lingua con il suo lessico): un agente che crea o modifica una lingua cambia subito la tua libreria. I parlanti,
le impostazioni del libro e i brani appartengono al libro, e la copia del libro usata dall'esecuzione li porta con sé.

<a id="limits"></a>

## Limiti

- **La qualità è quella del modello.** La cortesia è la parte difficile del giapponese; le regole e le note sui personaggi la guidano, e sono alcune parti lette da una persona a stabilire se bastano.
- **I parlanti decidono quali lingue vengono richieste**, in base al punto di vista e ai personaggi presenti in una parte. Una battuta di un personaggio che la parte non nomina può sfuggire a una lingua di cui sono elencati
  i parlanti; all'interno di una richiesta decide il testo della parte.
- **Nessun secondo passaggio** che riscriva una traduzione per renderla più naturale, e per ora nessun controllo tramite ritraduzione.
- **Niente furigana.** La lettura è una riga nel popover, non testo ruby nella pagina.
- **Una parte tradotta dall'altro plugin di traduzione** viene letta da questo modello con quella traduzione nel testo (non con il suo inglese); gli viene solo detto che la battuta lì è in un'altra lingua.
- **Su un telefono** ci sono il pannello e l'editor; il lato storia (menu, finestra dell'intervallo, clic nella storia) non è stato provato lì.
