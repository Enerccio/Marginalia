---
label: Lore Updater
order: 31
---

# Lore Updater

Le voci del lore descrivono il mondo com'era quando le hai scritte. Quando la storia cambia (il re muore, la città cade,
un segreto viene alla luce) la voce non è più aggiornata, ma modificarla cambierebbe tutti gli altri libri che usano lo stesso
lorebook. Il Lore Updater conserva invece le **versioni** di una voce in un solo libro: i turni del libro usano la versione
valida nel loro punto della storia, e la voce stessa resta com'è finché non decidi di scriverci dentro una versione.

<a id="how-versions-hold"></a>

## Quando vale una versione

Una versione appartiene alla parte dopo la quale vale. Un turno usa la versione più recente dell'ultima parte che lo precede, quindi una
versione creata alla parte 12 viene usata dalla parte 13 in poi, e un turno scritto dopo la parte 8 usa ancora il testo precedente. Una versione
può anche valere dall'inizio del libro.

Le versioni seguono i [rami](../books/branches-and-story-tree.md) della storia: una versione creata in una parte di un altro
ramo o di un altro swipe viene conservata, ma vale solo finché quella parte è sul ramo attivo. Una rigenerazione o uno swipe usano
le versioni delle parti che precedono quella che sostituiscono. Una voce senza versioni usa il proprio testo.

Solo il testo della voce ha delle versioni: per una voce con [sezioni](../lorebooks/entries.md#sections), il testo della sua prima
sezione. Se una voce viene usata (il suo filtro, i suoi tag, l'intervallo di parti) dipende ancora
dalle impostazioni della voce stessa, e una ricerca di altre voci nel contenuto delle voci usate legge il testo proprio
della voce.

<a id="in-the-lore-tab-of-the-book"></a>

## Nella scheda Lore del libro

La [scheda Lore](../lorebooks/entries.md#entry-details) di un libro mostra, sopra il testo di una voce aperta, se il libro
ne conserva delle versioni (con le sezioni, mentre è aperta la prima):

- Per una voce con versioni, il campo di testo mostra la versione valida alla fine del ramo attivo. Modificandolo
  si cambia la versione del libro, non la voce: la modifica diventa una versione dell'ultima parte del ramo (oppure cambia la
  versione che quella parte ha già). **Modifica la voce stessa** fa passare il campo al testo proprio della voce, che tutti i libri
  usano; **Modifica la versione del libro** torna indietro.
- Per qualsiasi altra voce, **Tieni versioni in questo libro** inizia a conservarne le versioni. Finché non ne modifichi il testo in questo
  libro, i turni usano ancora il testo proprio della voce.

La pagina Lorebooks del workspace modifica sempre le voci stesse.

![Una voce con una versione nella scheda Lore del libro](../../images/plugin-loreupdater-lore-tab.png)

<a id="the-lore-updates-tab"></a>

## La scheda Aggiornamenti del lore

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) ha in più la scheda **Aggiornamenti del lore** (nel pannello a scomparsa della storia
su un telefono). Elenca le voci di cui il libro conserva delle versioni. Aprendone una si vedono il testo proprio della voce e le sue versioni
sul ramo attivo, dalla più recente; quella che i turni usano ora è in grassetto. Ogni versione mostra la sua parte, se l'hai scritta tu
o il modello, e la motivazione del modello.

| Pulsante | |
|---|---|
| **Mostra** | L'intero testo della versione (o della voce). |
| **Differenza dalla versione precedente** | Che cosa è cambiato rispetto alla versione precedente su questo ramo (o, per la prima, rispetto al testo proprio della voce), parola per parola. |
| **Differenza dal testo proprio della voce** | Che cosa è cambiato rispetto alla voce stessa. |
| **Modifica** | Cambia il testo della versione. |
| **Scrivi nella voce** | Rende la versione il testo proprio della voce, per ogni libro che usa la voce; questo libro smette di conservarne le versioni. Con l'estensione [Lorebook VCS](lorebook-vcs.md) installata, il testo precedente viene conservato nella cronologia della voce. |
| **Elimina** | Elimina la versione. |
| **Nuova versione qui** | Una nuova versione che vale dopo l'ultima parte del ramo attivo, a partire dal testo valido ora. |
| **Smetti di tenere versioni** | Elimina le versioni della voce in questo libro; i turni tornano a usare il testo proprio della voce. |

Le versioni create su altri rami si trovano sotto **On other branches**. Il riquadro in cima alla scheda permette di scegliere una voce del
lorebook del libro (e dei suoi sotto-lorebook) di cui conservare le versioni.

![La scheda Aggiornamenti del lore con le versioni di una voce](../../images/plugin-loreupdater.png)

![La differenza tra una versione e il testo proprio della voce](../../images/plugin-loreupdater-diff.png)

<a id="reading-the-story"></a>

## Leggere la storia

**Leggi la storia** fa leggere a un modello le parti che non ha ancora letto, insieme alle voci del lore usate da quelle parti, e gli fa proporre
nuove versioni delle voci che la storia ha cambiato. Il modello riscrive per intero il testo di una voce nello stile della voce stessa e conserva
ciò che è ancora vero; le scene che non cambiano nulla di duraturo (vestiti, stati d'animo, dove si trova qualcuno) non cambiano nessuna voce. La scheda
mostra quante parti del ramo attivo sono state lette e la risposta mentre viene scritta; **Interrompi** la annulla.

Le proposte si aprono per la revisione: ognuna mostra la differenza rispetto al testo valido in precedenza, la motivazione del modello e la parte.
Puoi modificare un testo prima di applicarlo e togliere la spunta a ciò che non vuoi. **Applica** salva i testi spuntati come versioni
delle rispettive parti. Le parti contano comunque come lette, quindi la lettura successiva riprende dopo di esse; quando la storia è lunga, una
singola lettura prende tante parti quante il modello riesce a leggerne in una volta, e la scheda indica quante ne restano.

![La revisione delle nuove versioni proposte da una lettura](../../images/plugin-loreupdater-review.png)

Vengono lette solo le voci usate dalle generazioni delle parti: le parti che hai scritto tu, o scritte prima che il libro registrasse l'uso del
lore, non portano con sé alcuna voce.

**Impostazioni** nella scheda permette di scegliere il modello e il protocollo della lettura (se vuoti: quelli del libro) e contiene **Read from
the start**, che fa ripartire la lettura successiva dalla prima parte. Le istruzioni che il modello segue sono il
**Prompt di aggiornamento del lore** delle impostazioni delle estensioni di un libro o di una [cartella](../books/folders.md#where-the-settings-of-a-book-come-from)
(la scheda Prompts del libro); se è vuoto, usa quello integrato.

<a id="taking-changes-back"></a>

## Annullare le modifiche

Ogni modifica delle versioni (una fatta da te, una fatta dal modello, una versione scritta nella voce) è elencata nel
**registro delle modifiche** in fondo alla scheda, e **Revert** la annulla finché il testo è ancora come la modifica l'ha lasciato.
Ogni lettura lascia inoltre un **checkpoint**: tornando a esso, tutte le versioni del libro tornano com'erano prima
di quella lettura (anche lo stato attuale viene conservato come checkpoint).

<a id="storage"></a>

## Archiviazione

Le versioni, il registro e il punto fino a cui il modello ha letto sono conservati con il libro (e finiscono nei suoi backup); i checkpoint
sono file del libro.
