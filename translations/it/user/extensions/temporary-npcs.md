---
label: PNG temporanei
order: 30
---

# PNG temporanei

Personaggi minori per le prossime scene (un oste, una guardia, il capitano di una nave), annotati con un nome e un testo,
come piccole voci di lorebook. Spunti quelli che il modello deve conoscere in questo momento; i PNG spuntati entrano nel prompt di ogni
turno del libro finché non togli la spunta, senza parole chiave del lorebook né regole di attivazione.

<a id="the-temporary-npcs-tab"></a>

## La scheda Temporary NPCs

Nella barra laterale sinistra dell'[editor della storia](../books/story-editor.md) compare la scheda **PNG temporanei** (sul telefono si trova nel cassetto
della storia). Elenca tutti i PNG che il libro può usare:

- i PNG di **tutti i miei libri**, condivisi da tutti i libri che scrivi,
- i PNG di ogni **folder** in cui si trova il libro (e delle cartelle superiori), condivisi dai libri di quella cartella,
- i PNG di **questo libro**.

Ogni riga mostra il nome, l'inizio del testo e dove è conservato il PNG. La casella di spunta davanti alla riga inserisce il PNG
nel prompt dei turni di questo libro. La spunta viene memorizzata libro per libro: un PNG di tutti i tuoi libri può essere spuntato in un libro e non
in un altro.

| Controllo | |
|---|---|
| **Inserimento** | Dove vengono inseriti nel prompt i PNG spuntati, vedi [più avanti](#where-they-go). Memorizzato per ogni libro. |
| **Cerca** | Mostra solo i PNG il cui nome o testo contiene tutte le parole che digiti. |
| **Aggiungi** | Un nuovo PNG. Scegli dove conservarlo (**Conservato per**), poi dagli un nome e un testo. |
| **Modifica** | Modifica il PNG selezionato (oppure fai doppio clic su di esso). Cambiando **Conservato per** lo sposti a quel livello. |
| **Elimina** | Elimina il PNG selezionato. Un PNG di tutti i tuoi libri o di una cartella sparisce anche per gli altri libri. |
| **Sposta in** | Sposta il PNG selezionato in tutti i tuoi libri, in una delle cartelle del libro o in questo libro. Rimane spuntato. |
| **Deseleziona tutto** | Toglie tutti i PNG dal prompt di questo libro. |

Sotto **Inserimento** la scheda indica quanti PNG sono spuntati e all'incirca quanti token occupano.

<a id="writing-an-npc-with-the-lore-generator"></a>

## Scrivere un PNG con il Lore Generator

Quando è installato il [Lore Generator](lore-generator.md), la finestra di dialogo del PNG ha il pulsante **Scrivi con il generatore di lore**. Apre
la finestra del Lore Generator per il PNG, con tutto ciò che offre per una voce di lore: i tuoi prompt di generazione salvati, gli
strumenti, il modello, la generazione e la compattazione. Il modello legge tutto il lore del libro. **Usa il testo**, in fondo
alla finestra, inserisce il testo compattato nel campo **Testo** del PNG e chiude la finestra; premi **Salva** sul PNG per conservarlo. Per
questa funzione il libro deve avere un lorebook.

<a id="where-they-go"></a>

## Dove vengono inseriti

I PNG spuntati vengono scritti uno dopo l'altro, ciascuno con il nome su una riga a sé (`### Name`) seguito dal suo testo.

| Insertion | |
|---|---|
| **Con il lore** | Aggiunti dopo le voci di lorebook attivate, quindi fanno parte di {%{`{{backgroundLore}}`}%} nel template principale. È l'impostazione predefinita. |
| **Prima delle istruzioni del turno** | Messi prima del prompt utente, come una voce di lorebook inserita *Before User Prompt*. |
| **Only where a template has {%{`{{temporary-npcs}}`}%}** | Non vengono inseriti automaticamente: li posizioni tu con la variabile di template. |

La variabile {%{`{{temporary-npcs}}`}%} stampa i PNG spuntati del libro in qualsiasi [template](../templates/templates.md)
(il template principale, il prompt utente, una voce di lorebook, i prompt di riassunto), qualunque sia l'opzione **Inserimento** scelta. Se
la usi insieme a *With the lore* o *Before the instructions*, il modello riceve i PNG due volte: in questo caso scegli quindi *Only where a template
has it*. I PNG senza spunta non vengono mai inviati.

<a id="storage"></a>

## Dove vengono salvati

I PNG di tutti i tuoi libri sono conservati nelle tue impostazioni utente, quelli di una cartella insieme alla cartella, quelli di un libro (con le
spunte e il punto di inserimento) insieme al libro, così ciascuno finisce nei backup del proprio contenitore.
