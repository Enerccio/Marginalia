---
label: Lore Updater
order: 31
---

# Lore Updater

Le voci del lorebook descrivono il mondo com'era quando le hai scritte. Quando la storia lo cambia (il re muore, la città cade, un segreto viene svelato), la voce non è più aggiornata, ma modificarla cambierebbe ogni altro libro che usa lo stesso lorebook. Il Lore Updater invece conserva nel libro delle **versioni** di una voce: i turni del libro usano la versione valida in quel punto della storia, e la voce resta com'è finché non decidi di scrivere una versione al suo interno.

<a id="how-versions-hold"></a>

## Come valgono le versioni

Una versione appartiene alla parte dopo la quale è valida. Un turno usa la versione più recente dell'ultima parte che lo precede, quindi una versione creata alla parte 12 viene usata dalla parte 13 in poi, mentre un turno scritto dopo la parte 8 usa ancora il testo più vecchio. Una versione può anche valere fin dall'inizio del libro.

Le versioni seguono i [rami](../books/branches-and-story-tree.md) della storia: una versione creata a una parte di un altro ramo o di un altro swipe viene conservata, ma vale solo finché quella parte si trova sul ramo attivo. Una rigenerazione o uno swipe usa le versioni delle parti che precedono la parte che sostituisce. Una voce senza versioni usa il proprio testo.

Solo il testo della voce ha delle versioni. Il fatto che una voce venga usata o meno (il suo filtro, i suoi tag, l'intervallo di parti) dipende comunque dalle impostazioni della voce stessa, e una ricerca nel contenuto delle voci usate per trovare altre voci legge il testo proprio della voce.

<a id="in-the-lore-tab-of-the-book"></a>

## Nella scheda Lore del libro

La [scheda Lore](../lorebooks/entries.md#entry-details) di un libro mostra, sopra il testo di una voce aperta, se il libro conserva versioni di quella voce:

- Per una voce con versioni, il campo di testo mostra la versione valida alla fine del ramo attivo. Modificarlo cambia la versione del libro, non la voce: la modifica diventa una versione dell'ultima parte del ramo (oppure cambia la versione che quella parte ha già). **Edit the entry itself** porta il campo al testo proprio della voce, che usano tutti i libri; **Edit the book's version** riporta alla versione del libro.
- Per qualsiasi altra voce, **Keep versions in this book** inizia a conservarne le versioni. Finché non ne modifichi il testo in questo libro, i turni usano ancora il testo proprio della voce.

La pagina Lorebooks dell'area di lavoro modifica sempre le voci stesse.

<a id="the-lore-updates-tab"></a>

## La scheda Lore updates

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) ottiene una scheda **Lore updates** (nel pannello della storia su telefono). Elenca le voci di cui il libro conserva le versioni. Aprendone una si vedono il testo proprio della voce e le sue versioni sul ramo attivo, dalla più recente; quella che i turni usano ora è in grassetto. Ogni versione mostra la sua parte, se l'hai scritta tu o il modello, e il motivo indicato dal modello.

| Pulsante | |
|---|---|
| **Show** | Il testo completo della versione (o della voce). |
| **Difference from the previous version** | Cosa è cambiato rispetto alla versione precedente su questo ramo (o rispetto al testo proprio della voce, per la prima), parola per parola. |
| **Difference from the entry's own text** | Cosa è cambiato rispetto alla voce stessa. |
| **Edit** | Modifica il testo della versione. |
| **Write into the entry** | Rende la versione il testo proprio della voce, per ogni libro che usa la voce; questo libro smette di conservarne le versioni. Con l'estensione [Lorebook VCS](lorebook-vcs.md) installata, il testo precedente resta nella cronologia della voce. |
| **Delete** | Elimina la versione. |
| **New version here** | Una nuova versione valida dopo l'ultima parte del ramo attivo, a partire dal testo che vale ora. |
| **Stop keeping versions** | Elimina le versioni della voce in questo libro; i turni usano di nuovo il testo proprio della voce. |

Le versioni create su altri rami si trovano sotto **On other branches**. La casella in cima alla scheda permette di scegliere una voce del lorebook del libro (e dei suoi sotto-lorebook) di cui conservare le versioni.

<a id="reading-the-story"></a>

## Leggere la storia

**Read the story** permette a un modello di leggere le parti che non ha ancora letto, insieme alle voci del lorebook che quelle parti hanno usato, e di proporre nuove versioni delle voci che la storia ha cambiato. Scrive l'intero nuovo testo di una voce nello stile della voce stessa e mantiene ciò che è ancora vero; le scene che non cambiano nulla di duraturo (vestiti, stati d'animo, dove si trova qualcuno) non modificano alcuna voce. La scheda mostra quante parti del ramo attivo sono state lette e la risposta man mano che viene scritta; **Stop** la interrompe.

Le proposte si aprono per la revisione: ognuna mostra la differenza rispetto al testo valido prima, il motivo indicato dal modello e la parte. Puoi modificare un testo prima di applicarlo e deselezionare ciò che non vuoi. **Apply** salva i testi selezionati come versioni delle rispettive parti. Le parti contano comunque come lette, quindi la lettura successiva prosegue dopo di esse; quando la storia è lunga, una lettura prende tutte le parti che il modello riesce a leggere in una volta sola, e la scheda indica quante ne restano.

Vengono lette solo le voci usate dalle generazioni delle parti: le parti che hai scritto tu, o scritte prima che il libro registrasse l'uso del lorebook, non portano alcuna voce.

**Settings** nella scheda sceglie il modello e il protocollo della lettura (vuoto: quelli del libro) e contiene **Read from the start**, che fa ripartire la lettura successiva dalla prima parte. Le istruzioni che il modello segue sono il **Lore update prompt** delle impostazioni dell'estensione di un libro o di una [cartella](../books/folders.md#where-the-settings-of-a-book-come-from) (la scheda Prompts del libro); se è vuoto, usa quello integrato.

<a id="taking-changes-back"></a>

## Annullare le modifiche

Ogni modifica alle versioni (una fatta da te, una fatta dal modello, una versione scritta nella voce) è elencata nel **change log** in fondo alla scheda, e **Revert** la annulla finché il testo è ancora come l'ha lasciato la modifica. Ogni lettura lascia inoltre un **checkpoint**: tornare a esso riporta tutte le versioni del libro a com'erano prima di quella lettura (anche lo stato attuale viene conservato come checkpoint).

<a id="storage"></a>

## Archiviazione

Le versioni, il registro e il punto a cui il modello è arrivato nella lettura sono conservati con il libro (e finiscono nei suoi backup); i checkpoint sono file del libro.
