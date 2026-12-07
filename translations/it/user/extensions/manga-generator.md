---
label: Manga Generator
order: 8
---

# Manga Generator

Trasforma la tua storia in un manga: il modello adatta alcune parti del libro in una sceneggiatura fatta di tavole e vignette, e poi scrive i tag per la generazione delle immagini di ogni vignetta, pronti per Stable Diffusion, Forge, Midjourney e simili. Può anche tradurre la sceneggiatura in un'altra lingua. È un porting dell'estensione
[MangaGenerator](https://github.com/Enerccio/SillyTavern-MangaGenerator) di SillyTavern.

<a id="opening-it"></a>

## Come aprirlo

Scegli **Manga Generator** nel menu delle impostazioni (⚙) dell'[editor della storia](../books/story-editor.md). Si apre una grande finestra; alla schermata della storia non viene aggiunto nulla. Puoi trascinare la finestra e ridimensionarla.

<a id="mangas"></a>

## I manga

Un libro può avere diversi manga, mostrati come schede nella parte alta della finestra. I pulsanti accanto alle schede permettono di aggiungere un manga (+), rinominarlo, spostarlo a sinistra o a destra ed eliminarlo. Un manga viene conservato insieme al libro, quindi è incluso nei backup e nelle copie del libro.

Sotto le schede ci sono le impostazioni del manga aperto:

| Impostazione | Cosa fa |
|---|---|
| Model and protocol | A chi vengono inviate le richieste. Per impostazione predefinita, quelli del libro; l'ultima scelta viene ricordata. |
| Token budget | Quanto deve essere lunga la sceneggiatura richiesta al modello (`{{tokenBudget}}` nel prompt). |
| Parts per section | Quante parti della storia adatta una nuova sezione. |
| Context before / after | Quante altre parti, prima e dopo quelle, una nuova sezione fornisce al modello come sfondo. |
| Script prompt, Tags prompt | Sostituiscono i prompt predefiniti di questo manga. **Reset to default** ripristina il testo predefinito. |
| Additional rules | Vengono inserite al posto di `{{additionalRules}}` nel prompt della sceneggiatura, per le tue regole personali (niente effetti sonori, uno stile...). |
| Translation | La lingua in cui vengono tradotte le sceneggiature, cosa viene tradotto, i tuoi requisiti, *Auto-translate* e il prompt di traduzione, vedi [Traduzione](#translation). |
| Copy all | Copia negli appunti tutte le sceneggiature del manga, poi tutte le traduzioni, poi tutti i testi dei tag. |
| Continuous mode | Genera il manga in autonomia, vedi [Modalità continua](#continuous-mode). |

<a id="settings"></a>

## Impostazioni

*Settings → Extension Settings → Manga Generator Settings* contiene i valori da cui parte un **nuovo** manga: il budget di token, le parti per sezione, il contesto prima e dopo, il prompt della sceneggiatura, il prompt dei tag e le regole aggiuntive, le impostazioni di traduzione (lingua di destinazione, cosa tradurre, requisiti di traduzione, *Auto-translate* e il prompt di traduzione), oltre a un testo inserito prima di ogni richiesta, per le istruzioni che valgono per tutti i tuoi manga. Un prompt lasciato vuoto, o non modificato, corrisponde a quello predefinito. Un manga che hai già creato mantiene le proprie impostazioni. Il pannello si salva con il pulsante **Save** della pagina *Settings*.

<a id="sections"></a>

## Le sezioni

**Add section** aggiunge una sezione per le parti della storia che seguono l'ultima sezione (la prima inizia dalla parte 1).
Le parti sono numerate a partire da 1, come nella struttura della storia. Una sezione mostra:

- **Adapt from part / to part**: le parti che il modello trasforma in vignette,
- **Context from part / to part**: le parti che il modello legge; quelle al di fuori dell'intervallo da adattare fanno solo da sfondo (eventi precedenti, o ciò che viene dopo), e al modello viene detto di non adattarle. Puoi cambiare uno qualsiasi dei quattro numeri ogni volta che vuoi una porzione diversa.

Ogni sezione ha tre viste, **Script**, **Tags** e **Translation**:

1. **Generate script** scrive la sceneggiatura nella sezione, man mano che arriva. Il ragionamento di un modello che ragiona viene mostrato sopra di essa (*Thought for 12.3 s*). La sceneggiatura prosegue la numerazione delle tavole della sezione precedente e non ripete ciò che quella sceneggiatura copre già.
2. Passa a **Tags** e premi **Generate tags**: per ogni vignetta della sceneggiatura, i tag per i personaggi e la scena.
3. Passa a **Translation** e premi **Translate**: la sceneggiatura nella lingua del manga, vedi [Traduzione](#translation).

![La finestra di Manga Generator con la sceneggiatura di una sezione](../../images/plugin-manga.png)

Ogni testo può essere **modificato** a mano (la penna) e **copiato**, e una generazione può essere interrotta con **Abort**: ciò che il modello ha scritto fino a quel momento viene conservato. Le sezioni vengono generate in modo indipendente, quindi puoi avviarne diverse; mentre un modello sta scrivendo, le sezioni non possono essere eliminate e i manga non possono essere modificati.

![La stessa sezione nella vista Tags](../../images/plugin-manga-tags.png)

**Override** assegna a una singola sezione un proprio prompt della sceneggiatura, un proprio prompt dei tag o proprie regole aggiuntive, oppure un **Rules addendum** che si aggiunge alle regole del manga invece di sostituirle. L'occhio mostra l'esatta richiesta che il modello riceverebbe, con la sua dimensione.

<a id="translation"></a>

## Traduzione

La traduzione è un passaggio a sé: legge la sceneggiatura di una sezione (così com'è in quel momento, anche se l'hai modificata) e la riscrive in un'altra lingua. I tag non vengono tradotti: i generatori di immagini leggono tag in inglese. **Translation**, nelle impostazioni del manga, permette di impostare:

![La traduzione di un manga: tedesco, solo i dialoghi, con requisiti](../../images/plugin-manga-translation-settings.png)

| Impostazione | Cosa fa |
|---|---|
| Target language | La lingua in cui viene scritta la traduzione, indicata come deve leggerla il modello: *English*, *Brazilian Portuguese*, *Japanese*... Finché è vuota, non viene tradotto nulla. |
| What to translate | **Dialogue only**: le battute che i personaggi dicono ad alta voce; **Everything on the page**: i dialoghi, i pensieri, le didascalie, i cartelli e gli effetti sonori, ossia tutto ciò che il lettore vede scritto sulla tavola; **The whole script**: anche i titoli delle tavole, le etichette, le note su impaginazione e inquadrature e le descrizioni delle vignette. Ciò che non viene tradotto resta com'è nella sceneggiatura. |
| Translation requirements | I tuoi requisiti personali, inseriti al posto di `{{translationRules}}` nel prompt di traduzione: come trattare i nomi (mantenerli, trascriverli, usare una forma precisa), se conservare gli onorifici come *-san*, come rendere un termine del mondo narrativo. |
| Auto-translate | Quando è attivo, la traduzione parte da sola subito dopo la generazione di una sceneggiatura (con *Generate script* o con la modalità continua). Quando è disattivato, traduci una sezione con **Translate** nella sua vista *Translation*. |
| Translation prompt | Sostituisce il prompt di traduzione predefinito per questo manga. `{{targetLanguage}}`, `{{translationScope}}` (le istruzioni di *What to translate*) e `{{translationRules}}` vengono sostituiti. |

La richiesta di traduzione contiene la sceneggiatura della sezione e la traduzione della sezione precedente, così che nomi e termini vengano tradotti allo stesso modo in tutto il manga; non contiene né testo della storia né lore. Una sezione viene tradotta con il modello e il protocollo del manga. La traduzione può essere modificata, copiata e interrotta come la sceneggiatura, e l'occhio ne mostra la richiesta.

![La vista Translation di una sezione: i suoi dialoghi in tedesco](../../images/plugin-manga-translation.png)

<a id="continuous-mode"></a>

## Modalità continua

**Continuous mode** (accanto ad *Add section*) lascia che il manga si scriva da solo, un tipo di testo alla volta, in modo che il modello riceva sempre lo stesso prompt (e un server che mantiene una cache dei prompt possa riutilizzarlo: la sceneggiatura, i tag e la traduzione hanno ciascuno un proprio [ID di sessione](../prompt-cache.md)). Scegli cosa deve generare nella casella accanto al pulsante:

- **Scripts only**: percorre le sezioni in ordine e genera la sceneggiatura di ogni sezione che non ne ha una (una sezione che ha già una sceneggiatura viene lasciata com'è). Quando tutte ne hanno una, aggiunge una sezione per le parti successive della storia (come fa *Add section*, con le *Parts per section* e il contesto del manga), ne genera la sceneggiatura e va avanti, finché nella storia non restano più parti per un'altra sezione.
- **Tags only**: genera i tag di ogni sezione che ha una sceneggiatura ma non ha tag. Non aggiunge sezioni; termina quando ogni sceneggiatura ha i suoi tag.
- **Translations only**: traduce la sceneggiatura di ogni sezione che ha una sceneggiatura ma non ha una traduzione, come *Tags only*. Richiede la lingua di destinazione.

Con *Auto-translate* attivo, *Scripts only* traduce ogni sceneggiatura che scrive prima di passare alla sezione successiva.

In tutti i casi, si ferma quando premi **Stop continuous mode** (il pulsante si trasforma in questo; ciò che il modello ha scritto fino a quel momento viene conservato). Anche un errore del modello, una sezione le cui parti non contengono testo o una risposta vuota la fermano, con un messaggio. Mentre è in esecuzione, le sezioni non possono essere generate o modificate a mano, e i manga non possono essere modificati. Se chiudi la finestra mentre è in esecuzione, si riduce nel [pannello delle esecuzioni](../books/story-editor.md#the-panel-of-the-runs) e continua a lavorare; chiudendola da lì, la fermi. La visualizzazione scorre fino a ogni sezione su cui sta lavorando. Per ottenere le sceneggiature e i tag, esegui prima *Scripts only* e poi *Tags only*.
<a id="the-lore-and-the-size-of-the-context"></a>

## Il lore e la dimensione del contesto

Il modello riceve il testo delle parti della sezione e, insieme, il lore che il testo richiama: le voci del lorebook del libro (e dei suoi
sotto-lorebook) i cui filtri compaiono in quel testo, trovate come in una generazione, compresa la profondità di scansione. Arrivano anche le voci
sempre attive. Così i personaggi e i luoghi di quelle parti raggiungono il modello con le loro descrizioni, di cui i tag immagine
hanno bisogno.

Tutto questo deve rientrare nella **context size** del modello: il contesto dell'AI e del protocollo, meno lo spazio per la
risposta. Quando le voci non ci stanno, le ultime vengono escluse (un avviso indica quante; lo mostra anche l'icona dell'occhio): riduci la
sezione o accorcia il lore. Una richiesta che non ci sta nemmeno senza il lore viene inviata comunque, con un avvertimento.

<a id="what-is-different-from-sillytavern"></a>

## Cosa cambia rispetto a SillyTavern

- Un messaggio di chat è una **parte** della storia; non ci sono nomi davanti ai messaggi, né persona né scheda personaggio:
  i personaggi vengono dal lorebook.
- Il "trigger" delle world info dell'estensione non serve: il lore è attivato dal testo stesso.
- La dimensione del contesto è presa dall'AI e dal protocollo, non c'è un'impostazione apposita.
- Una nuova sezione comprende 3 parti con 1 parte di contesto per ciascun lato, dato che una parte di una storia è molto più lunga di un messaggio di chat.
  Puoi cambiarlo nelle impostazioni (qui sotto).
- Le schede si spostano con i pulsanti freccia, non trascinandole.
