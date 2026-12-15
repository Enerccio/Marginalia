---
label: Template dei prompt
order: 100
---

# Template dei prompt

I template usano la sintassi [Handlebars](https://handlebarsjs.com/guide/), estesa con le [macro](macros.md) di SillyTavern. Questa pagina descrive le variabili che ogni template riceve e la parte di sintassi che riguarda Handlebars.

{%{

<a id="variables"></a>

## Variabili

Una variabile tra doppie parentesi graffe viene sostituita dal suo valore: `{{instructions}}` diventa le istruzioni che hai scritto per la parte. Un valore vuoto non stampa nulla.

<a id="variables-of-each-template"></a>

### Variabili di ciascun template

| Template | Variabili |
|---|---|
| **Template principale** | `{{backgroundLore}}` voci del lorebook attivate (*Nel blocco del lore*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` tutti i riassunti del ramo, `{{annotations}}` le [note](../books/annotations.md#giving-a-note-to-the-model) che hai contrassegnato per darle al modello, per le parti nel prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - le istruzioni del turno |
| **Summary Prompt** | `{{text}}` le parti da riassumere, `{{backgroundLore}}` il lore attivo quando la parte riassunta è stata scritta |
| **Meta Summary Prompt** | `{{summaryBlocks}}` i riassunti da unire, dal più vecchio, `{{backgroundLore}}` il lore attivo quando è stata scritta la parte del meta riassunto |
| **Voce del lorebook** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Variabili disponibili ovunque

Oltre alle proprie variabili, ogni template può usare:

| Variabile | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Le istruzioni del turno della parte che si sta scrivendo (per un riassunto: della parte riassunta). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Le impostazioni narrative del libro. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | Il nome e la descrizione del libro. |
| `{{temporary-npcs}}` | Gli NPC selezionati del libro, quando l'estensione [Temporary NPCs](../extensions/temporary-npcs.md) è installata. Anche altre estensioni possono aggiungere variabili; i suggerimenti le elencano. |

Anche il popover dei suggerimenti (ⓘ) di ogni campo template le elenca.

<a id="typos"></a>

### Errori di battitura

Una variabile che non esiste viene stampata come la parola **`Error`**: `{{instruction}}` (senza la *s*) mette *Errore* nel prompt. I campi template (*Prompt* del libro, *Impostazioni*, voci del lorebook) elencano questi nomi sotto il campo come *Unknown names (sent to the model as "Error")*. È solo un avviso - il template viene comunque salvato - quindi correggi i nomi elencati. Variabili e sezioni vengono controllate ovunque, anche all'interno di rami `{{#if}}` che non vengono stampati. I nomi usati solo come condizione non vengono segnalati, perché non stampano *Errore*: in `{{#if name}}` un nome sconosciuto è falso, mentre nel `{{if name}}` di SillyTavern viene preso come testo semplice, che è vero.

<a id="sections"></a>

## Sezioni

Una sezione stampa il suo contenuto solo quando la variabile ha un valore. All'interno, `{{.}}` è il valore:

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Con un'*Ambientazione della scena* vuota, l'intera riga scompare - i template predefiniti lo usano ovunque, così il prompt non ha titoli vuoti.

Una **sezione invertita** stampa il suo contenuto solo quando la variabile è vuota:

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

<a id="conditions"></a>

## Condizioni

`{{#if}}` con un `{{else}}` facoltativo:

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}` è l'opposto di `{{#if x}}`. Funziona anche la forma di SillyTavern `{{if x}}...{{/if}}`, che ha più opzioni (negazione, variabili, confronti); vedi [Conditionals](macros.md#conditionals).

Le macro senza argomenti possono essere usate come variabili nelle sezioni e nelle condizioni:

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## Commenti ed escape

| Sintassi | Risultato |
|---|---|
| `{{!-- a comment --}}`, `{{! short comment }}` | Rimossi dall'output. Usali per le note nei tuoi template. |
| `\{{instructions}}` | Stampa `{{instructions}}` letteralmente invece del valore. |
| `{{{instructions}}}` | Come `{{instructions}}`. In Marginalia nulla viene sottoposto a escape HTML, quindi `<`, `&` e le virgolette vengono stampati così come sono. |

Funzionano anche il commento `{{// ...}}` e l'escape `\{\{...\}\}` di SillyTavern; vedi [Utility](macros.md#utility).

<a id="order-of-evaluation"></a>

## Ordine di valutazione

Per ogni parte generata, i template vengono elaborati in questo ordine:

1. il **user prompt**;
2. le **voci del lorebook** che sono state attivate, nel loro ordine;
3. il **template principale**.

Tutti condividono un unico insieme di [variabili](macros.md#variables): un valore impostato con `{{setvar}}` nel user prompt può essere letto nelle voci del lorebook e nel template principale; un valore impostato in una voce del lorebook è visibile alle voci successive e al template principale, ma non al user prompt, che è già stato elaborato.

I filtri del lorebook vedono il user prompt elaborato, quindi una macro nel user prompt può produrre testo che attiva delle voci.

<a id="what-is-kept-between-parts"></a>

## Cosa viene conservato tra le parti

| | |
|---|---|
| **Variabili locali** (`{{setvar}}`, `{{.name}}`) | Salvate con la parte generata. La parte successiva parte con i valori dell'ultima parte del ramo attivo, quindi ogni ramo ha i propri valori. *Rigenera* riparte dai valori della parte precedente. |
| **Variabili globali** (`{{setglobalvar}}`, `{{$name}}`) | Salvate con il libro, condivise da tutti i rami. Non vengono annullate da *Rigenera* né dall'eliminazione di una parte. |
| **Riassunti** | Possono leggere le variabili, ma le loro modifiche vengono scartate. |

`{{pick}}` dà lo stesso risultato ogni volta per lo stesso libro, `{{random}}` uno nuovo ogni volta.

<a id="writing-your-own-templates"></a>

## Scrivere i tuoi template

Parti da quello predefinito: apri il popover dei suggerimenti e fai clic su **Inserisci il template predefinito**, poi modificalo. Cose da mantenere:

- il blocco `{{#backgroundLore}}` nel template principale - senza di esso il lorebook non viene usato (solo le voci con *Prima del prompt utente* raggiungono comunque il modello);
- il blocco `{{#summaries}}` nel template principale - senza di esso i riassunti vanno persi;
- `{{instructions}}` nel user prompt - senza di esso il modello non vede cosa deve succedere;
- `{{text}}` nel summary prompt - senza di esso non c'è nulla da riassumere.

}%}
