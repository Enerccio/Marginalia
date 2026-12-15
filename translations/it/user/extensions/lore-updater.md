---
label: Lore Updater
order: 31
---

# Lore Updater

Le voci del lore descrivono il mondo com'era quando le hai scritte. Quando la storia lo cambia - il re muore, la città cade, un segreto viene svelato - la voce diventa obsoleta, ma modificarla cambierebbe ogni altro libro che usa lo stesso lorebook. Il Lore Updater invece conserva in un solo libro delle **versioni** di una voce: i turni del libro usano la versione valida nel loro punto della storia, e la voce stessa resta com'è finché non decidi di scrivere una versione al suo interno.

<a id="how-versions-hold"></a>

## Come valgono le versioni

Una versione appartiene alla parte dopo la quale vale. Un turno usa la versione più recente della parte più recente che lo precede, quindi una versione creata alla parte 12 viene usata dalla parte 13 in poi, mentre un turno scritto dopo la parte 8 usa ancora il testo più vecchio. Una versione può anche valere fin dall'inizio del libro.

Le versioni seguono i [rami](../books/branches-and-story-tree.md) della storia: una versione creata a una parte di un altro ramo o di un altro swipe viene conservata, ma vale solo finché quella parte si trova sul ramo attivo. Una rigenerazione o uno swipe usa le versioni delle parti precedenti alla parte che sostituisce. Una voce senza versioni usa il proprio testo.

Solo il testo della voce ha delle versioni. Il fatto che una voce venga usata (il suo filtro, i suoi tag, l'intervallo di parti) segue comunque le impostazioni proprie della voce, e una ricerca nel contenuto delle voci usate per trovare altre voci legge il testo proprio della voce.

<a id="in-the-lore-tab-of-the-book"></a>

## Nella scheda Lore del libro

La [scheda Lore](../lorebooks/entries.md#entry-details) di un libro mostra, sopra il testo di una voce aperta, se il libro ne tiene delle versioni:

- Per una voce con versioni, il campo di testo mostra la versione valida alla fine del ramo attivo. Modificarlo cambia la versione del libro, non la voce: la modifica diventa una versione dell'ultima parte del ramo (oppure cambia la versione che quella parte ha già). **Modifica la voce stessa** porta il campo al testo proprio della voce, che usano tutti i libri; **Modifica la versione del libro** torna indietro.
- Per qualunque altra voce, **Tieni versioni in questo libro** inizia a tenerne delle versioni. Finché non ne cambi il testo in questo libro, i turni usano ancora il testo proprio della voce.

La pagina Lorebooks dello spazio di lavoro modifica sempre le voci stesse.

![Una voce con una versione nella scheda Lore del libro](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## La scheda Aggiornamenti del lore

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) ha una scheda **Aggiornamenti del lore** (nel cassetto della storia su un telefono). Elenca le voci di cui il libro tiene versioni. Aprendone una si vedono il testo proprio della voce e le sue versioni sul ramo attivo, dalla più recente; quella che i turni usano ora è in grassetto. Ogni versione mostra la sua parte, se l'hai scritta tu o il modello, e il motivo del modello.

| Pulsante | |
|---|---|
| **Mostra** | Il testo completo della versione (o della voce). |
| **Differenza dalla versione precedente** | Cosa è cambiato rispetto alla versione che la precede su questo ramo (o rispetto al testo proprio della voce per la prima), parola per parola. |
| **Differenza dal testo proprio della voce** | Cosa è cambiato rispetto alla voce stessa. |
| **Modifica** | Cambia il testo della versione. |
| **Scrivi nella voce** | Rende la versione il testo proprio della voce, per ogni libro che usa la voce; questo libro smette di tenerne versioni. Con l'estensione [Lorebook VCS](lorebook-vcs.md) installata, il testo precedente viene conservato nella cronologia della voce. |
| **Elimina** | Elimina la versione. |
| **Nuova versione qui** | Una nuova versione che vale dopo l'ultima parte del ramo attivo, a partire dal testo che vale ora. |
| **Smetti di tenere versioni** | Elimina le versioni della voce in questo libro; i turni usano di nuovo il testo proprio della voce. |

Le versioni create su altri rami si trovano sotto **On other branches**. La casella in cima alla scheda permette di scegliere una voce del lorebook del libro (e dei suoi sotto-lorebook) di cui tenere versioni.

![La scheda Aggiornamenti del lore con le versioni di una voce](../../images/plugin-loreupdater.png)

![La differenza di una versione dal testo proprio della voce](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Leggere la storia

**Leggi la storia** permette a un modello di leggere le parti che non ha ancora letto, con le voci del lore che quelle parti hanno usato, e di proporre nuove versioni delle voci che la storia ha cambiato. Scrive l'intero nuovo testo di una voce nello stile proprio della voce e conserva ciò che è ancora vero; le scene che non cambiano nulla di duraturo (vestiti, stati d'animo, dove si trova qualcuno) non cambiano alcuna voce. La scheda mostra quante parti del ramo attivo sono state lette e la risposta mentre viene scritta; **Interrompi** la annulla.

Le proposte si aprono per la revisione: ognuna mostra la differenza dal testo che valeva prima, il motivo del modello e la parte. Puoi modificare un testo prima di applicarlo e deselezionare ciò che non vuoi. **Applica** salva i testi selezionati come versioni delle rispettive parti. Le parti contano come lette in entrambi i casi, quindi la lettura successiva prosegue dopo di esse; quando la storia è lunga, una lettura prende tante parti quante il modello ne può leggere in una volta, e la scheda dice quante ne restano.

![La revisione delle nuove versioni proposte da una lettura](../../images/plugin-loreupdater-review.png)

Vengono lette solo le voci usate dalle generazioni delle parti: le parti che hai scritto tu, o scritte prima che il libro registrasse l'uso del lore, non portano alcuna voce.

**Impostazioni** nella scheda sceglie il modello e il protocollo della lettura (vuoto: quelli del libro) e contiene **Read from the start**, che fa ripartire la lettura successiva dalla prima parte. Le istruzioni che il modello segue sono il **Prompt di aggiornamento del lore** delle impostazioni dell'estensione di un libro o di una [cartella](../books/folders.md#where-the-settings-of-a-book-come-from) (la scheda Prompts del libro); se è vuoto, usa quello integrato.

<a id="taking-changes-back"></a>

## Annullare le modifiche

Ogni modifica delle versioni - una fatta da te, una fatta dal modello, una versione scritta nella voce - è elencata nel **change log** in fondo alla scheda, e **Revert** la annulla finché il testo è ancora com'era dopo la modifica. Ogni lettura lascia anche un **checkpoint**: tornarci riporta tutte le versioni del libro a com'erano prima di quella lettura (anche ciò che sono ora viene conservato come checkpoint).

<a id="storage"></a>

## Archiviazione

Le versioni, il registro e fin dove il modello ha letto sono conservati con il libro (e finiscono nei suoi backup); i checkpoint sono file del libro.
