---
label: Importazione ed esportazione
order: 80
---

# Importazione ed esportazione

<a id="exporting"></a>

## Esportazione

Seleziona il lorebook nell'editor e fai clic sul pulsante **esportazione** (icona del file, *Esporta il lorebook*). Il browser scarica
`<lorebook name>.json` con:

- il lorebook e **tutti i suoi sotto-lorebook** (a ogni livello), con nomi, descrizione, stato di attivazione e tag;
- ogni voce con il suo contenuto, la [versione breve](entries.md#short-versions), la nota, l'ordine, il filtro, la modalità di inserimento, i tag e i tag negativi.

Serve per conservare una copia, per condividere un mondo con altri utenti o per trasferirlo su un'altra installazione. Anche i dati che
le [estensioni](../extensions/index.md) conservano in un lorebook o in una voce sono nel file, e vengono ripristinati dall'importazione.
Le revisioni delle voci dell'estensione [Lorebook VCS](../extensions/lorebook-vcs.md) appartengono alle vecchie voci e non compaiono
sulle voci create dall'importazione; l'estensione ha una propria esportazione per queste.

<a id="exporting-for-sillytavern"></a>

### Esportazione per SillyTavern

Il pulsante **esportazione** apre un menu: **Esporta il lorebook** (il file descritto sopra), **Esporta in Markdown**
([un file da leggere](#exporting-as-markdown)) ed **Esporta in SillyTavern**, che scarica il lorebook come file world info di SillyTavern, importabile da SillyTavern. È l'inverso dell'[importazione](#importing-sillytavern-world-info):

| Marginalia | SillyTavern |
|---|---|
| *Nome della voce* | Titolo / memo (`comment`) |
| *Contenuto*, *Ordine*, *Attivata* | Contenuto, ordine, disattivata |
| Nessun filtro | Voce costante (🔵) |
| Filtro *Testo* | Una chiave primaria |
| *Parole chiave (qualsiasi)* | Una chiave primaria per ogni parola chiave |
| *Parole chiave (tutte)* | La prima parola chiave è la chiave primaria, le altre sono chiavi secondarie con la logica *AND ALL* |
| *Regex* | Una chiave scritta come `/pattern/flags` |
| *Nel blocco del lore* | Posizione *before character definitions* |
| *Prima del prompt utente* | Posizione *at depth* 1 |
| Tag | Filtro per personaggio (per nome); i tag negativi solo quando la voce non ha tag (*exclude*) |

I **sotto-lorebook vengono uniti**: il file contiene prima le voci del lorebook, poi quelle dei suoi sotto-lorebook, dato che
SillyTavern non ha lorebook dentro i lorebook. Ciò per cui SillyTavern non ha un equivalente viene tralasciato: la *Nota* di una
voce, i tag negativi insieme ai tag, i dati delle estensioni. SillyTavern cerca le chiavi nella chat recente; per la direzione opposta vedi
[cosa funziona in modo diverso](#what-works-differently).

!!! warning
A regular expression is written in the Java syntax. SillyTavern uses JavaScript, so simple expressions work, but
something Java-only (possessive quantifiers, `\p{...}` classes) does not match there.
!!!

<a id="exporting-as-markdown"></a>

### Esportazione in Markdown

**Esporta in Markdown** nel menu del pulsante **esportazione** crea un unico file di testo, `<lorebook name>.md`, da leggere, stampare o dare a
chi non ha Marginalia. Non può essere reimportato come lorebook con le sue impostazioni; per questo usa **Esporta il lorebook**.
Una finestra chiede:

- **Limite di classificazione dei contenuti**: la [classificazione dei contenuti](lorebooks.md#content-ratings) più alta che entra nel file. Se è vuoto,
  viene esportato tutto.
- **Includi i sotto-lorebook**: indica se i sotto-lorebook, a ogni livello, seguono il lorebook nel file (compare solo se ne ha).

Il file ha un titolo per il lorebook, uno per ogni voce nel loro ordine e uno per ogni sezione con nome di una voce. Sotto
il titolo di una voce ci sono il suo filtro, i tag e i tag negativi, la nota e il contenuto così come lo hai scritto, con le
[macro](../templates/macros.md) invariate. I titoli all'interno di un contenuto vengono abbassati di livello, in modo che restino sotto il titolo della
loro voce. I lorebook e le voci disattivati sono nel file, contrassegnati come *Disattivato*. Le immagini vengono escluse.

Con un limite, tutto ciò che ha una classificazione superiore scompare dal file senza lasciare traccia:

- un sotto-lorebook oltre il limite, con le sue voci e ogni sotto-lorebook al di sotto (anche uno che un altro lorebook include a sua volta);
- una voce oltre il limite, o una voce le cui sezioni sono tutte oltre il limite;
- una sezione oltre il limite. Anche il filtro, i tag e la nota della sua voce vengono tralasciati, perché potrebbero rivelare di cosa
  parla la sezione.

I nomi e le descrizioni di ciò che resta vengono esportati così come sono, quindi controlla che non accennino a ciò che vuoi tenere fuori. Un
lorebook che di per sé ha una classificazione superiore al limite non può essere esportato con quel limite.

<a id="importing-a-marginalia-lorebook"></a>

## Importare un lorebook di Marginalia

1. Fai clic sul pulsante **importazione** (icona del file) e scegli **Importa un lorebook di Marginalia**.
2. Carica un file esportato da Marginalia.

L'importazione crea sempre **nuovi** lorebook - il lorebook e i suoi sotto-lorebook, con la stessa struttura - anche quando
hai già lorebook con gli stessi nomi. Il lorebook importato viene selezionato nell'editor. I tag vengono associati per
nome ai tag già esistenti, oppure creati.

Si possono importare anche i file di versioni più vecchie di Marginalia (un singolo lorebook senza sotto-lorebook).

!!!
I lorebook viaggiano anche all'interno dei [backup dei libri](../books/backups.md). Ripristinando o clonando un backup si può collegare lorebook
che hai già invece di crearne copie; vedi [Ripristinare un backup](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Importare un lorebook condiviso da un altro utente

**Importa da un altro utente** nel menu di importazione elenca i lorebook che gli altri utenti [condividono](lorebooks.md#sharing-a-lorebook), con
nome, autore e descrizione; apri una riga per leggere le voci, fai clic su **Importa** per ottenere una copia privata. Sono inclusi solo i sotto-lorebook
che l'autore condivide. A differenza dell'importazione da file, non occorre esportare e inviare nulla: l'autore deve solo
selezionare **Condividi con altri utenti**.

<a id="importing-an-archive-of-text-files"></a>

## Importare un archivio di file di testo

1. Fai clic sul pulsante **importazione** e scegli **Importa da un archivio**.
2. Carica un file `.zip` con file `.md` (Markdown).
3. Controlla i **nomi delle voci** nella tabella e modificali se vuoi, poi fai clic su **Importa**.

![La finestra per caricare l'archivio](../../images/archive-lorebook-upload.png)

![I nomi delle voci prima dell'importazione](../../images/archive-entry-names.png)

Marginalia crea un nuovo lorebook con il nome del file (senza `.zip`) con **una voce per ogni file `.md`**. I
file vengono presi nell'ordine dei loro nomi, con i numeri all'interno dei nomi confrontati come numeri (`2.md` viene prima di
`10.md`), anche nelle cartelle dell'archivio; le voci ricevono l'*Ordine* 1, 2, 3... in quella sequenza. L'intero file è il
*Contenuto*. Gli altri file, le cartelle, i file nascosti (`.name`) e la cartella `__MACOSX` degli archivi creati su Mac vengono ignorati.

I **nomi delle voci** vengono ricavati da, in quest'ordine:

1. un file `names.txt` nella radice dell'archivio: un nome per riga, la prima riga per il primo file `.md` nell'
   ordine indicato sopra, e così via (una riga vuota lascia quel file alla regola successiva; le righe in più vengono ignorate). Serve per dare un nome
   a molti file in una volta, per esempio da uno script;
2. il primo titolo del file (`# Chapter 1` dà *Chapter 1*);
3. il nome del file senza `.md`.

La tabella nella finestra mostra il risultato, e puoi scrivere sopra qualsiasi nome.

L'importazione mostra poi i suoi progressi. **Interrompi** la termina dopo la voce in corso di salvataggio: il lorebook conserva le voci già
importate (l'importazione non viene annullata), e un messaggio indica quanti file sono stati importati.

Le voci vengono importate **disattivate**: non hanno filtro, quindi se fossero attivate verrebbero inviate a ogni richiesta, cosa che
per un intero libro di capitoli difficilmente si desidera. Attiva quelle che ti servono, con un filtro o con i [tag](entries.md#tags) -
**Modifica di massa** è il modo rapido per farlo con molte voci.

Per inserire gli stessi file in una storia come parti, vedi invece [Importare nel libro](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## Importare il world info di SillyTavern

1. Fai clic sul pulsante **importa** e scegli **Importa da SillyTavern**.
2. Carica il file del world info (`.json`) esportato da SillyTavern.
3. In **Rinomina nomi** aggiungi i nomi che vuoi cambiare, se ce ne sono (vedi sotto), e fai clic su **Importa**.

Marginalia crea un nuovo lorebook che prende il nome dal world info (o dal file) e converte ogni voce:

| SillyTavern | Marginalia |
|---|---|
| Title / memo (`comment`) | *Nome della voce* (la prima chiave se manca il titolo) |
| Content | *Contenuto* - le macro come `{%{{{user}}}%}` e `{%{{{char}}}%}` continuano a funzionare, vedi [macro](../templates/macros.md) |
| Order | *Ordine* |
| Disabled | *Attivata* senza spunta |
| Constant (🔵), or no keys | sempre attiva (nessun filtro) |
| Primary keys, optional secondary keys with their logic | un filtro, vedi sotto |
| Case-sensitive, match whole words | integrati nel filtro |
| Position *before / after character definitions*, *example messages* | *Nel blocco del lore* |
| Position *author's note* (top / bottom), *at depth* | *Prima del prompt utente* |
| Character filter | tag (o tag negativi per *exclude*), in base al nome e al tag del personaggio |

**Le chiavi diventano filtri.** Una singola chiave semplice diventa un filtro *Testo* (`dragon`). Qualsiasi altro caso - più chiavi,
chiavi secondarie (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), chiavi scritte come `/regex/`, corrispondenza che distingue maiuscole e minuscole o che riguarda solo parole intere - diventa un unico filtro *Regex* che fa la stessa cosa. Per esempio, le chiavi `dragon`, `wyrm` con la chiave secondaria
`fire` (*AND ANY*) diventano:

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

Non devi leggere queste espressioni; modificale solo se conosci le espressioni regolari.

<a id="renaming-characters"></a>

### Rinominare i personaggi

Il world info scritto per la storia di qualcun altro ha spesso i personaggi giusti con i nomi sbagliati. La finestra **Rinomina nomi**
che si apre dopo il caricamento li cambia durante l'importazione. Ogni riga contiene un vecchio nome e il suo nuovo nome: scegli il
vecchio nome dall'elenco (i titoli, le chiavi e i nomi dei personaggi trovati nel file) oppure scrivilo, poi scrivi il nuovo nome.
**Aggiungi ridenominazione** aggiunge una riga, la croce ne rimuove una. <kbd>Enter</kbd> in un campo avvia l'importazione.

Un vecchio nome viene sostituito ovunque compaia come parola intera, senza distinzione tra maiuscole e minuscole: `Alice`, `alice` e `Alice's` diventano il nuovo
nome, `Malice` resta com'è, e `ALICE` diventa il nuovo nome in maiuscolo. Le ridenominazioni cambiano il nome del lorebook e i
nomi, le chiavi (anche all'interno delle chiavi `/regex/`), i contenuti e i filtri dei personaggi delle voci. Tutte le ridenominazioni vengono eseguite in una volta sola,
quindi due personaggi possono scambiarsi i nomi.

Con **Informa il modello delle ridenominazioni** selezionato (come per impostazione predefinita) il lorebook riceve una voce in più per ogni ridenominazione, chiamata
come `Alice → Beatrice`, che dice che Beatrice si chiamava prima Alice e che una menzione di Alice significa Beatrice. Il suo
filtro sono i due nomi (*Parole chiave (qualsiasi)*), quindi entra in gioco ogni volta che uno dei due nomi compare nella richiesta, per esempio quando
le parti più vecchie della storia usano ancora il vecchio nome o il modello conosce il personaggio dall'originale. Elimina queste
voci quando nulla usa più il vecchio nome.

Lascia vuoto l'elenco per importare il file così com'è.

<a id="what-works-differently"></a>

### Cosa funziona in modo diverso

Le impostazioni di SillyTavern senza un equivalente in Marginalia sono elencate nella **Nota** della voce, per esempio
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Sono:

- probabilità, gruppi di inclusione, sticky, cooldown e delay - la voce è semplicemente attiva ogni volta che c'è una corrispondenza;
- inserimento *at depth* - la voce va invece prima del prompt utente.

La differenza più grande riguarda **ciò con cui vengono confrontate le chiavi**. SillyTavern analizza la chat recente. Marginalia confronta
la [richiesta per la parte che si sta scrivendo](entries.md#filters) - con la sua scena, i personaggi e le istruzioni - e una voce
importata parte proprio da questo (il suo **Activation Context** è *Istruzioni*), quindi una voce che SillyTavern ha attivato perché
un nome è comparso negli ultimi messaggi, in Marginalia si attiva solo se citi il nome nel turno. Per ottenere ciò che fa
SillyTavern, imposta l'**Activation Context** della voce su *Istruzioni e parti della storia* e **Parti** sul
numero delle parti più recenti da esaminare, vedi [Esaminare la storia](entries.md#looking-into-the-story). Anche l'attivazione ricorsiva (voci che attivano altre voci)
non viene impostata dall'importazione: attivala con la **scan depth** del lorebook, vedi
[Voci richiamate da altre voci](entries.md#entries-brought-in-by-other-entries).

Dopo l'importazione, passa in rassegna le voci e decidi quali devono essere sempre attive, quali mantengono i loro filtri e
quali conviene gestire con i [tag](entries.md#tags).
