---
label: Importare ed esportare
order: 80
---

# Importare ed esportare

<a id="exporting"></a>

## Esportare

Seleziona il lorebook nell'editor e clicca il pulsante di **esportazione** (icona del file, *Esporta il lorebook*). Il browser scarica
`<lorebook name>.json` con:

- il lorebook e **tutti i suoi sotto-lorebook** (di ogni livello), con i loro nomi, la descrizione, lo stato di attivazione e i tag;
- ogni voce con il contenuto, la nota, l'ordine, il filtro, la modalità di inserimento, i tag e i tag negativi.

Usalo per conservare una copia, condividere un mondo con altri utenti o spostarlo in un'altra installazione. Anche i dati che le
[estensioni](../extensions/index.md) conservano in un lorebook o in una voce sono nel file, e vengono ripristinati dall'importazione.
Le revisioni delle voci dell'estensione [Lorebook VCS](../extensions/lorebook-vcs.md) appartengono alle vecchie voci e non compaiono
nelle voci create dall'importazione; l'estensione ha una sua esportazione per questo.

<a id="exporting-for-sillytavern"></a>

### Esportare per SillyTavern

Il pulsante di **esportazione** apre un menu con due elementi: **Esporta il lorebook** (il file descritto sopra) ed **Esporta in SillyTavern**,
che scarica il lorebook come file world info di SillyTavern, importabile da SillyTavern. È l'operazione inversa
dell'[importazione](#importing-sillytavern-world-info):

| Marginalia | SillyTavern |
|---|---|
| *Nome della voce* | Title / memo (`comment`) |
| *Contenuto*, *Ordine*, *Attivata* | Contenuto, ordine, disattivata |
| Nessun filtro | Voce costante (🔵) |
| Filtro *Testo* | Una chiave primaria |
| *Parole chiave (qualsiasi)* | Una chiave primaria per ogni parola chiave |
| *Parole chiave (tutte)* | La prima parola chiave è la chiave primaria, le altre sono chiavi secondarie con la logica *AND ALL* |
| *Regex* | Una chiave scritta come `/pattern/flags` |
| *Nel blocco del lore* | Posizione *before character definitions* |
| *Prima del prompt utente* | Posizione *at depth* 1 |
| Tag | Filtro per personaggio (in base al nome); i tag negativi solo quando la voce non ha tag (*exclude*) |

I **sotto-lorebook vengono uniti**: il file contiene prima le voci del lorebook, poi quelle dei suoi sotto-lorebook, perché
SillyTavern non ha lorebook dentro altri lorebook. Ciò che non ha un equivalente in SillyTavern viene tralasciato: la *Nota* di una
voce, i tag negativi insieme ai tag, i dati delle estensioni. SillyTavern cerca le chiavi nella chat recente; per la direzione opposta vedi
[cosa funziona in modo diverso](#what-works-differently).

!!! warning
Un'espressione regolare è scritta nella sintassi di Java. SillyTavern usa JavaScript, quindi le espressioni semplici funzionano, ma
ciò che è specifico di Java (quantificatori possessivi, classi `\p{...}`) lì non trova corrispondenze.
!!!

<a id="importing-a-marginalia-lorebook"></a>

## Importare un lorebook di Marginalia

1. Clicca il pulsante di **importazione** (icona del file) e scegli **Importa un lorebook di Marginalia**.
2. Carica un file esportato da Marginalia.

L'importazione crea sempre **nuovi** lorebook (il lorebook e i suoi sotto-lorebook, con la stessa struttura), anche quando
hai già lorebook con gli stessi nomi. Il lorebook importato viene selezionato nell'editor. I tag vengono abbinati per
nome ai tag già esistenti, oppure creati.

Si possono importare anche i file di versioni precedenti di Marginalia (un solo lorebook senza sotto-lorebook).

!!!
I lorebook viaggiano anche all'interno dei [backup dei libri](../books/backups.md). Ripristinando o clonando un backup è possibile collegarsi ai lorebook
che hai già invece di crearne delle copie; vedi [Ripristinare un backup](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Importare un lorebook condiviso da un altro utente

**Importa da un altro utente** nel menu di importazione elenca i lorebook che gli altri utenti [condividono](lorebooks.md#sharing-a-lorebook), con
nome, autore e descrizione; apri una riga per leggere le voci, clicca **Importa** per ottenerne una copia privata. Sono inclusi
solo i sotto-lorebook che l'autore condivide. A differenza dell'importazione da file, non serve esportare né inviare nulla: all'autore basta
selezionare **Condividi con altri utenti**.

<a id="importing-an-archive-of-text-files"></a>

## Importare un archivio di file di testo

1. Clicca il pulsante di **importazione** e scegli **Importa da un archivio**.
2. Carica un file `.zip` con file `.md` (Markdown).
3. Controlla i **nomi delle voci** nella tabella e modificali se vuoi, poi clicca **Importa**.

![La finestra per caricare l'archivio](../../images/archive-lorebook-upload.png)

![I nomi delle voci prima dell'importazione](../../images/archive-entry-names.png)

Marginalia crea un nuovo lorebook con il nome del file (senza `.zip`) con **una voce per ogni file `.md`**. I
file vengono presi nell'ordine dei loro nomi, confrontando come numeri i numeri contenuti nei nomi (`2.md` viene prima di
`10.md`), anche nelle cartelle dell'archivio; le voci ricevono l'*Ordine* 1, 2, 3... secondo quella sequenza. L'intero file diventa il
*Contenuto*. Gli altri file, le cartelle, i file nascosti (`.name`) e la cartella `__MACOSX` degli archivi creati su Mac vengono ignorati.

I **Nomi delle voci** vengono compilati a partire, nell'ordine, da:

1. un file `names.txt` nella radice dell'archivio: un nome per riga, la prima riga per il primo file `.md` nell'ordine
   descritto sopra, e così via (una riga vuota lascia quel file alla regola successiva; le righe in eccesso vengono ignorate). Usalo per dare il nome a
   molti file in una volta, per esempio da uno script;
2. il primo titolo del file (`# Chapter 1` dà *Chapter 1*);
3. il nome del file senza `.md`.

La tabella nella finestra di dialogo mostra il risultato, e puoi sovrascrivere qualsiasi nome.

L'importazione mostra poi il suo avanzamento. **Interrompi** la termina dopo la voce che si sta salvando: il lorebook conserva le voci
già importate (l'importazione non viene annullata), e un messaggio indica quanti file sono stati importati.

Le voci vengono importate **disattivate**: non hanno un filtro, quindi, se fossero attivate, verrebbero inviate con ogni richiesta, cosa che
per un intero libro di capitoli difficilmente si vuole. Attiva quelle che ti servono, con un filtro o con i [tag](entries.md#tags):
**Modifica di massa** è il modo rapido per farlo su molte voci.

Per inserire invece gli stessi file in una storia come parti, vedi [Importare nel libro](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## Importare le world info di SillyTavern

1. Fai clic sul pulsante **import** e scegli **Importa da SillyTavern**.
2. Carica il file delle world info (`.json`) esportato da SillyTavern.
3. In **Rinomina nomi**, aggiungi i nomi che vuoi cambiare, se ce ne sono (vedi sotto), e fai clic su **Importa**.

Marginalia crea un nuovo lorebook che prende il nome dalle world info (o dal file) e converte ogni voce:

| SillyTavern | Marginalia |
|---|---|
| Titolo / memo (`comment`) | *Nome della voce* (la prima chiave quando non c'è un titolo) |
| Content | *Contenuto* - le macro come `{%{{{user}}}%}` e `{%{{{char}}}%}` continuano a funzionare, vedi [macro](../templates/macros.md) |
| Order | *Ordine* |
| Disabled | *Attivata* deselezionata |
| Constant (🔵), o nessuna chiave | sempre attiva (nessun filtro) |
| Chiavi primarie, chiavi secondarie facoltative con la loro logica | un filtro, vedi sotto |
| Case-sensitive, match whole words | integrati nel filtro |
| Posizione *before / after character definitions*, *example messages* | *Nel blocco del lore* |
| Posizione *author's note* (top / bottom), *at depth* | *Prima del prompt utente* |
| Character filter | tag (o tag negativi per *exclude*), in base al nome e al tag del personaggio |

**Le chiavi diventano filtri.** Una singola chiave semplice diventa un filtro *Testo* (`dragon`). Tutto il resto - più chiavi,
chiavi secondarie (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), chiavi scritte come `/regex/`, corrispondenza con distinzione tra maiuscole e minuscole
o a parola intera - diventa un unico filtro *Regex* che fa la stessa cosa. Per esempio, le chiavi `dragon`, `wyrm` con la chiave secondaria
`fire` (*AND ANY*) diventano:

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

Non hai bisogno di leggere queste espressioni; modificale solo se conosci le espressioni regolari.

<a id="renaming-characters"></a>

### Rinominare i personaggi

Le world info scritte per la storia di qualcun altro hanno spesso i personaggi giusti con i nomi sbagliati. La finestra **Rinomina nomi**
che si apre dopo il caricamento li cambia durante l'importazione. Ogni riga è composta da un nome vecchio e dal suo nome nuovo: scegli il
nome vecchio dall'elenco (i titoli, le chiavi e i nomi dei personaggi trovati nel file) o digitalo, poi digita il nome nuovo.
**Aggiungi ridenominazione** aggiunge una riga, la croce ne rimuove una. <kbd>Enter</kbd> in un campo avvia l'importazione.

Un nome vecchio viene sostituito ovunque compaia come parola intera, con qualsiasi combinazione di maiuscole e minuscole: `Alice`, `alice` e `Alice's` diventano il nome
nuovo, `Malice` rimane, e `ALICE` diventa il nome nuovo in maiuscole. Le ridenominazioni cambiano il nome del lorebook e i
nomi, le chiavi (anche all'interno delle chiavi `/regex/`), i contenuti e i filtri dei personaggi delle voci. Tutte le ridenominazioni vengono fatte contemporaneamente,
quindi due personaggi possono scambiarsi i nomi.

Con **Informa il modello delle ridenominazioni** selezionata (l'impostazione predefinita) il lorebook riceve una voce in più per ogni ridenominazione, con un nome
come `Alice → Beatrice`, che dice che Beatrice prima si chiamava Alice e che un riferimento ad Alice indica Beatrice. Il suo
filtro è costituito dai due nomi (*Parole chiave (qualsiasi)*), quindi viene inserita ogni volta che uno dei due nomi è nella richiesta, per esempio quando
parti più vecchie della storia usano ancora il nome vecchio o il modello conosce il personaggio dall'originale. Elimina queste
voci quando nulla usa più il nome vecchio.

Lascia l'elenco vuoto per importare il file così com'è.

<a id="what-works-differently"></a>

### Cosa funziona diversamente

Le impostazioni di SillyTavern che non hanno un corrispettivo in Marginalia sono elencate nella **Nota** della voce, per esempio
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Si tratta di:

- probability, inclusion groups, sticky, cooldown e delay - la voce è semplicemente attiva ogni volta che c'è una corrispondenza;
- inserimento *at depth* - la voce viene invece messa prima del prompt utente.

La differenza più grande è **con che cosa vengono confrontate le chiavi**. SillyTavern esamina la chat recente. Marginalia le confronta con
la [richiesta per la parte che si sta scrivendo](entries.md#filters) - la sua scena, i personaggi e le istruzioni - e una voce
importata inizia esattamente con questo (il suo **Activation Context** è *Istruzioni*), quindi una voce che SillyTavern attivava perché
un nome era comparso negli ultimi messaggi viene attivata in Marginalia solo quando menzioni il nome nel turno. Per ottenere quello che
fa SillyTavern, imposta l'**Activation Context** della voce su *Istruzioni e parti della storia* e **Parti** sul
numero delle parti più recenti in cui cercare, vedi [Cercare nella storia](entries.md#looking-into-the-story). Neanche l'attivazione ricorsiva (voci che attivano altre voci)
viene impostata dall'importazione: attivala con la **scan depth** del lorebook, vedi
[Voci richiamate da altre voci](entries.md#entries-brought-in-by-other-entries).

Dopo l'importazione, scorri le voci e decidi quali devono essere sempre attive, quali mantengono i loro filtri e
quali è meglio gestire con i [tag](entries.md#tags).
