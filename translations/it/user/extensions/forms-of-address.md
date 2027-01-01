---
label: Appellativi
order: 33
---

# Appellativi

Come si chiamano tra loro i personaggi di un libro: nome, cognome, un soprannome, *Professore*, *Sensei*, *-san*. Li inserisci una
volta sola, per ogni coppia di personaggi, e il modello li riceve a ogni generazione, così un personaggio non dice *Tom* in un capitolo
e *Signor Hale* in quello dopo.

<a id="the-forms-of-address-tab"></a>

## La scheda Appellativi

La barra laterale sinistra dell'[editor della storia](../books/story-editor.md) ha una scheda **Appellativi** accanto a *Struttura*. Le modifiche
vengono salvate nel libro man mano che le fai e usate dalla generazione successiva.

![La scheda Appellativi](../../images/plugin-formsofaddress.png)

1. Aggiungi i personaggi: **Importa personaggi** propone quelli del [Character Tracker](character-tracker.md) e le voci dei
   [lorebook](../lorebooks/index.md) del libro, e tu spunti quelli che vuoi. **Aggiungi personaggio** ne aggiunge uno indicandone il nome.
2. Compila la matrice. Una **riga** è il personaggio che parla, una **colonna** quello a cui si rivolge, quindi le due direzioni di una
   coppia sono due campi distinti: Mizuki dice *Hájek-san*, Tomáš dice *Mizuki*.

Scrivi in un campo ciò che dice chi parla. Più appellativi si separano con virgole, e puoi aggiungere quando si usa ciascuno:
`Captain, in private Rin`. Mentre scrivi, il campo suggerisce come gli altri chiamano quel personaggio e le parti del nome. Lascia
vuoto un campo quando non ha importanza: al modello vengono inviati solo i campi compilati.

Un clic su un nome permette di rinominare il personaggio (gli appellativi restano) o di eliminarlo con tutti i suoi appellativi.

!!!
Un doppio clic sulla scheda la mostra da sola a tutto schermo nell'editor, il che aiuta con un cast numeroso. Un altro doppio clic riporta la storia.
!!!

<a id="importing-characters"></a>

## Importare i personaggi

![Importazione dei personaggi](../../images/plugin-formsofaddress-import.png)

Un lorebook contiene anche luoghi e oggetti, quindi all'inizio non è spuntato nulla; il suggerimento che compare su un nome mostra il testo della sua voce.
L'importazione copia solo i nomi. I personaggi già presenti nella matrice non vengono proposti, quindi puoi importare di nuovo quando il libro ne acquista
di nuovi.

<a id="where-it-goes-in-the-prompt"></a>

## Dove finisce nel prompt

| Campo | |
|---|---|
| **Inserisci nel prompt** | Attiva o disattiva l'inserimento senza eliminare gli appellativi. |
| **Profondità di inserimento** | Dove vanno gli appellativi, contando in messaggi dalla fine del prompt: `0` - dopo le istruzioni del turno (l'ultimissimo messaggio), `1` - subito prima di esse, `2` - prima dell'ultima parte della storia, e così via. Una profondità elevata li colloca subito dopo il prompt di sistema. |
| **Ruolo** | Se vengono inviati come messaggio *Sistema*, *Utente* o *Assistente*. |

Sotto i campi c'è una stima delle dimensioni in token, che vengono sottratti allo spazio disponibile per la storia. Vengono inviate tutte le coppie compilate,
quindi una matrice grande ne occupa di più.

<a id="the-forms-as-a-macro"></a>

## Gli appellativi come macro

Invece dell'inserimento automatico, puoi posizionare tu stesso gli appellativi con una [macro](../templates/macros.md#commands), nel template
principale, nel prompt utente o in una voce del lorebook:

| Macro | Risultato |
|---|---|
| {%{`{{command::forms-of-address}}`}%} | Gli appellativi di tutti i personaggi. |
| {%{`{{command::forms-of-address::{{presentCharacters}}}}`}%} | Solo quelli tra i **Personaggi presenti** nel turno. Puoi anche scrivere dei nomi, separati da virgole. |

Basta una parte del nome: *Rin* trova *Rin Kobayashi*. La macro funziona che **Inserisci nel prompt** sia attivo o no, quindi disattivalo
quando usi la macro, altrimenti il modello riceve gli appellativi due volte.

Gli [agenti](../agents.md) possono leggere gli appellativi con lo stesso comando, `forms-of-address`.

<a id="storage"></a>

## Archiviazione

Gli appellativi sono salvati insieme al libro, quindi fanno parte dei [backup del libro](../books/backups.md) e delle copie.
