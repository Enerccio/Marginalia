---
label: Guida utente
icon: person
expanded: true
order: 900
---

# Guida utente

Questa parte del manuale è per chi scrive con Marginalia e per chi lo gestisce per altri. Spiega ogni schermata e
impostazione, dall'installazione di Marginalia e dal collegamento di un modello fino a creare rami in una storia,
costruire un lorebook ed eseguire il backup del database. Non serve sapere nulla di programmazione; alcune pagine sui
template vanno più a fondo, per chi vuole regolare con precisione ciò che viene inviato al modello.

Se sei agli inizi, comincia da [Primi passi](getting-started/index.md): in pochi minuti ti porta dall'installazione alla prima
parte generata di un libro.

<a id="how-marginalia-works"></a>

## Come funziona Marginalia

Scrivi una storia insieme a un grande modello linguistico. Per ogni **parte** della storia dici che cosa deve succedere -
la scena, il punto di vista, chi è presente, qualche frase di istruzioni - e il modello scrive la prosa.
Prima di ogni parte Marginalia costruisce il prompt per il modello a partire da:

```mermaid
flowchart LR
    instr["Your instructions<br/>for the next part"] --> prompt
    story["The story so far<br/>(active branch)"] --> prompt
    sum["Summaries<br/>of older parts"] --> prompt
    lore["Lorebook entries<br/>relevant now"] --> prompt
    \style["Book prompts<br/>POV, tense, style"] --> prompt
    prompt["Prompt<br/>(templates)"] --> model["Model<br/>(inference provider + protocol)"]
    model --> part["New part"]
```

Tutto ciò che compare in questo schema si può regolare, e la guida utente è organizzata seguendolo.

<a id="core-concepts"></a>

## Concetti fondamentali

| Concetto               | Che cos'è                                                                                                                                                             | Per saperne di più                                        |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------|
| **Libro**              | Una storia con tutto ciò che le appartiene: parti, prompt, lorebook, riassunti, backup.                                                                               | [Libri](books/index.md)                                   |
| **Parte**              | Un brano della storia, di norma una risposta del modello. Puoi modificarla, rigenerarla o eliminarla.                                                                 | [Editor della storia](books/story-editor.md)              |
| **Ramo**               | Le parti formano un albero: puoi scrivere un'altra versione di una parte o proseguire in modo diverso da una qualsiasi parte precedente. Il *ramo attivo* è quello che vedi e che il modello legge. | [Rami e albero della storia](books/branches-and-story-tree.md) |
| **Lorebook**           | Appunti sul mondo e sui personaggi. Ogni **voce** viene inserita nel prompt solo quando è pertinente, per esempio quando compare il nome di un personaggio.           | [Lorebook](lorebooks/index.md)                           |
| **Riassunto**          | Una versione condensata delle parti più vecchie, perché anche un libro lungo rientri in ciò che il modello può leggere in una volta.                                  | [Riassunti](books/summaries.md)                           |
| **Meta-riassunto**     | Un riassunto di riassunti: più riassunti fusi in un unico testo più breve, per liberare spazio nel contesto.                                                          | [Riassunti](books/summaries.md#meta-summaries)            |
| **Template**           | Il testo con segnaposto e macro da cui viene costruito il prompt. Ogni libro ha i propri prompt, con valori predefiniti in *Impostazioni*.                            | [Template e macro](templates/index.md)                  |
| **Provider di inferenza** | Il collegamento a un modello: indirizzo dell'API, chiave API, modello e i suoi limiti.                                                                             | [Provider di inferenza](inference-providers.md)             |
| **Protocollo**         | Impostazioni di generazione: temperature, top P, penalità e limiti facoltativi. Il provider dice *quale* modello scrive, il protocollo *come*.                        | [Protocolli](protocols.md)                                |
| **Cartella**           | Un posto per i libri, annidabile quanto vuoi. Può anche contenere impostazioni (lingua, stile, prompt) che i libri al suo interno ereditano.                          | [Cartelle](books/folders.md)                              |
| **Tag**                | Un'etichetta su libri e lorebook; i tag decidono anche quali voci di lorebook usa un libro.                                                                           | [Gestire i libri](books/managing-books.md)                |
| **Estensione**         | Un plugin che aggiunge funzioni, come i segnali di capitolo o le revisioni con l'IA.                                                                                  | [Estensioni](extensions/index.md)                         |
| **Comando**            | Una piccola azione che esegui digitando `/name` nella riga di comando accanto al menu della storia; le estensioni ne aggiungono di proprie.                              | [Comandi](commands/index.md)                              |
| **Agente**             | Un LLM che lavora da solo su un libro, tramite i comandi, su una copia del libro; tu controlli ciò che ha fatto e lo accetti o lo scarti.                             | [Agenti](agents.md)                                       |

Tutto ciò che crei appartiene al tuo account. Gli altri utenti dello stesso Marginalia non vedono i tuoi libri, lorebook,
provider o impostazioni: vedono solo i libri che scegli di [pubblicare](books/publishing.md) e i lorebook e protocolli che scegli di
[condividere](lorebooks/lorebooks.md#sharing-a-lorebook) (gli altri possono importarne una copia, anche dei [protocolli](protocols.md#sharing-a-protocol)).

<a id="the-workspace"></a>

## L'area di lavoro

Dopo l'accesso vedi l'area di lavoro. Le schede a sinistra sono le sezioni principali di Marginalia, ciascuna contrassegnata da una piccola icona:

![L'area di lavoro](../images/workspace.png)

| Scheda                  |                                                                                                             |
|-------------------------|-------------------------------------------------------------------------------------------------------------|
| **Libri**               | I tuoi libri. Aprine uno per scrivere. Vedi [Libri](books/index.md).                                        |
| **Lorebook**            | Tutti i tuoi lorebook e le loro voci. Vedi [Lorebook](lorebooks/index.md).                                  |
| **Impostazioni**        | I tuoi valori predefiniti: modello, protocollo e i prompt predefiniti per i nuovi libri. Vedi [Account e impostazioni](account.md). |
| **Protocolli**          | Impostazioni di generazione. Vedi [Protocolli](protocols.md).                                               |
| **Provider di inferenza** | Collegamenti ai modelli. Vedi [Provider di inferenza](inference-providers.md).                            |
| **Risorse**             | I file che hai caricato, per esempio le immagini delle parti. Vedi [Risorse](resources.md).                 |
| **Cestino**             | Ciò che hai eliminato, finché un amministratore non fa pulizia. Da qui puoi ripristinarlo. Vedi [Cestino](trash.md). |
| **Agenti dei libri**, **Agenti dei lorebook** | (Sperimentale) I tuoi agenti dei libri e dei lorebook, le loro esecuzioni e i risultati da controllare. Solo per gli utenti che possono usare gli agenti. Vedi [Agenti](agents.md). |

In basso ci sono **Cambia password**, **Esci** e, per gli amministratori, **Amministratore**. Le estensioni possono aggiungere altre schede
e pulsanti.

Su uno schermo stretto (meno di 768 pixel) hai invece un [layout per telefono](phone.md) più semplice: le schede sono in un pannello a scomparsa (compresa
quella di amministrazione) e le finestre hanno una sola colonna. Il layout viene scelto al caricamento della pagina: dopo aver ruotato un dispositivo o ridimensionato la finestra,
ricarica la pagina per passare all'altro.

<a id="sections-of-this-guide"></a>

## Sezioni di questa guida

| Sezione                                       | Contenuto                                                                                                                                                                                                            |
|-----------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [Primi passi](getting-started/index.md)   | Installare l'[app desktop](getting-started/desktop-app.md) o un [server](getting-started/docker-server.md), il [primo avvio](getting-started/first-start.md) e un [avvio rapido](getting-started/quick-start.md). |
| [Provider di inferenza](inference-providers.md) | Collegare modelli cloud e locali, limiti di contesto, modelli con ragionamento.                                                                                                                             |
| [Risorse](resources.md)                       | I file che hai caricato: scaricarli, sostituirli ed eliminarli.                                                                                                                                                      |
| [Note](notes.md) | Le tue note globali, una wiki che puoi aprire accanto a qualsiasi cosa: leggere, scrivere e cercare pagine, collegamenti tra di esse e alle pagine dei libri. |
| [Cestino](trash.md)                           | Libri, lorebook e altri oggetti eliminati, e come ripristinarli.                                                                                         |
| [Protocolli](protocols.md)                    | Temperature, top P, penalità e limiti per protocollo.                                                                                                                                                                |
| [Libri](books/index.md)                       | Gestire i libri (clonazione, tag, importazione da un archivio), l'editor della storia (cerca e sostituisci), rami, prompt del libro, riassunti, backup e pubblicazione.                                                                                                |
| [Lorebook](lorebooks/index.md)                | Creare lorebook, le voci e il modo in cui vengono attivate, importazione ed esportazione (SillyTavern compreso).                                                                                                     |
| [Template e macro](templates/index.md)        | Che cosa viene inviato al modello e come modificarlo; il riferimento delle macro.                                                                                                                                    |
| [Estensioni](extensions/index.md)             | Le estensioni incluse: Author's Note, Chapter Marker, Gemma 4 tools fix, Google Gemini, Instruction Exporter, Lore Generator, Lorebook VCS, Name generator, Name provider, Place provider, Reviewer, Side Query, Arc Outline, Character Tracker e la localizzazione cinese.                                                                                             |
| [Agenti](agents.md) | (Sperimentale) Lasciare che un modello lavori da solo su un libro: agenti, la console, controllo e applicazione del risultato, limiti. |
| [Comandi](commands/index.md) | La riga di comando accanto al menu della storia: eseguire comandi, scrivere gli argomenti, interrompere un comando lungo. |
| [Espressioni regolari](regular-expressions.md) | Le espressioni regolari di cerca e sostituisci e dei filtri, e il limite di tempo. |
| [Account e impostazioni](account.md)           | La password, il nome utente e le impostazioni predefinite.                                                                                                                                                           |
| [Amministrazione](administration/index.md)    | Per gli amministratori: utenti e relativi permessi, backup del database, pulizia, installazione delle estensioni, l'assistente di aiuto e gli agenti.                                                                                                                    |
| [Usare Marginalia su un telefono](phone.md)   | Il layout per telefono: in che cosa differisce dal desktop, che cosa manca, quali estensioni funzionano.                                                                                                             |
| [Risoluzione dei problemi e FAQ](troubleshooting.md) | Log, problemi comuni e relative soluzioni.                                                                                                                                                                       |

<a id="conventions"></a>

## Convenzioni

- I nomi di schede, pulsanti e campi sono in **grassetto** o in *corsivo*, scritti come appaiono in Marginalia, per esempio
  *Amministratore → Users*.
- `~/.marginalia` è la cartella dei dati nella tua directory home (`%USERPROFILE%\.marginalia` su Windows); su un server
  Docker è la cartella `./data` accanto a `docker-compose.yml`.
- La maggior parte delle modifiche viene salvata non appena le fai. Fa eccezione la scheda *Impostazioni*, che ha un pulsante **Salva**.
