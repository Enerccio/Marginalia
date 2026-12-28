---
label: Risoluzione dei problemi e FAQ
order: 900
icon: question
---

# Risoluzione dei problemi e FAQ

<a id="where-are-the-logs"></a>

## Dove si trovano i log?

La maggior parte dei problemi lascia una traccia nel log:

| Installazione | Log |
|---|---|
| App desktop | `~/.marginalia/desktop/logs/marginalia.log` (`%USERPROFILE%\.marginalia\desktop\logs` su Windows); l'esecuzione precedente si trova in `marginalia.log.1` |
| Docker | `docker compose logs -f marginalia` |

Anche le finestre di errore nell'applicazione (*Errore interno del server*) mostrano l'errore; il log contiene tutti i dettagli.

Quando segnali un problema, includi il testo della versione nell'angolo in basso a sinistra della pagina (per esempio
`Marginalia 1.5.0 (93ec118)`: la versione e il commit Git della build).

<a id="installing-and-starting"></a>

## Installazione e avvio

**macOS dice che l'app "è danneggiata" o "non può essere aperta".**
L'app non è ancora firmata. Fai clic con il tasto destro sull'app e scegli *Apri*, oppure esegui
`xattr -dr com.apple.quarantine /Applications/Marginalia.app`. Vedi [App desktop](getting-started/desktop-app.md).

**Windows SmartScreen blocca l'app.**
Fai clic su *Ulteriori informazioni* → *Esegui comunque*.

**Il browser apre una porta diversa da 8765.**
La porta 8765 era occupata, quindi l'app desktop ne ha scelta una libera. Usa **Open Marginalia** nel menu della barra di sistema, oppure avviala con
`--port` per fissare la porta.

**"Marginalia did not start in time".**
L'app desktop non è riuscita ad avviare il proprio server. Il log ne spiega il motivo: spesso un altro programma sta usando i file, oppure c'è un'estensione danneggiata (vedi [sotto](#extensions)).

**Docker: la porta 8080 è già in uso.**
Cambia la parte sinistra della mappatura delle porte in `docker-compose.yml`, per esempio `"8081:8080"`, e apri la porta 8081.

**Marginalia è lento o si interrompe con "OutOfMemoryError".**
Aumenta la memoria: `-Xmx2g` (o più) in `JAVA_TOOL_OPTIONS` in `docker-compose.yml`.

<a id="logging-in"></a>

## Accesso

**"Save login" non mi mantiene connesso.**
Gli accessi salvati richiedono HTTPS su un server. Metti Marginalia dietro un reverse proxy con HTTPS, vedi
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy).

**Ho dimenticato la password.**
Un amministratore può impostarne una nuova, oppure cancellarla in modo che tu possa accedere con una password vuota e impostarne una nuova da solo,
in *Admin → Users* (vedi [Reimpostare una password dimenticata](administration/users.md#resetting-a-forgotten-password)).
Non esiste il ripristino della password via e-mail.

**Nessuno riesce più ad accedere come amministratore.**
Senza un amministratore, la password può essere reimpostata solo nel database:

1. Arresta Marginalia e copia `marginalia.sqlite` dalla [cartella dei dati](administration/index.md#the-data-folder) come
   backup.
2. Rimuovi la password dell'amministratore con lo strumento `sqlite3`:
   ```sh
   sqlite3 marginalia.sqlite "UPDATE users SET passwordHash = NULL WHERE login = 'admin';"
   ```
   (usa il nome utente corretto).
3. Avvia Marginalia, accedi con quel nome utente e una password **vuota**, e imposta subito una nuova password con
   **Cambia password**.

**"Server connection lost" o la pagina continua a ricaricarsi.**
Dietro un reverse proxy, il proxy deve inoltrare i WebSocket e consentire richieste lunghe: vedi l'esempio di nginx in
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy). Con l'app desktop, probabilmente l'app è stata
chiusa; riavviala.

**Lo spazio di lavoro blocca il browser quando si apre.**
Marginalia riapre ciò che avevi aperto quando te ne sei andato, quindi un libro molto lungo (per esempio uno importato da un
archivio) può bloccare la pagina prima che tu possa cambiare qualcosa. Apri `/reset` sul tuo indirizzo di Marginalia (per esempio
`https://marginalia.example.com/reset`) e accedi: lo stato salvato dello spazio di lavoro (libri aperti, schede selezionate,
filtri) viene dimenticato e ti ritrovi in uno spazio di lavoro vuoto. Poi imposta **Parti caricate insieme nella storia** nel tuo
[account](account.md) prima di riaprire il libro.

<a id="models-and-generation"></a>

## Modelli e generazione

**"Failed to download model list".**
Controlla che l'URL termini con `/v1`, che la chiave API sia corretta e che il server del modello sia in esecuzione. Alcuni servizi non elencano
i propri modelli: digita invece l'ID del modello. Vedi [Provider di inferenza](inference-providers.md#per-type-settings).

**Docker: non si riesce a raggiungere un server di modelli sulla stessa macchina.**
All'interno del container, `localhost` è il container stesso. Usa `http://host.docker.internal:<port>/v1` e fai in modo che il server dei
modelli resti in ascolto su tutti gli indirizzi, vedi [Modelli sulla stessa macchina](getting-started/docker-server.md#models-on-the-same-machine).

**"Book is missing model." / "Book is missing protocol."**
Selezionali nella scheda *Informazioni* del libro. Imposta *Modello predefinito* e *Protocollo predefinito* in *Impostazioni* in modo che i nuovi libri li ricevano.

**"Contextual limit not sufficient."**
Il prompt senza alcuna storia è già più grande dello spazio che il contesto lascia dopo la risposta. Aumenta
*Dimensione massima del contesto* del provider (o *Token massimi di contesto* del protocollo), riduci *Token massimi di risposta*, oppure accorcia
i template, le voci del lorebook e i riassunti. Vedi [Limiti](protocols.md#limits).

**Il modello segnala che il contesto è troppo lungo.**
Il conteggio dei token di Marginalia è leggermente impreciso per alcuni modelli. Riduci *Dimensione massima del contesto* di qualche centinaio di token. Un avviso
prima della richiesta indica le dimensioni stimate quando il prompt sembra già troppo grande.

**"The provider did not answer in time", "The provider is limiting requests", "The provider rejected the API key"...**
Marginalia spiega in parole semplici gli errori dell'API del modello, vedi
[Messaggi di errore](inference-providers.md#error-messages). *Prova la connessione* nella finestra del provider controlla URL, chiave e
modello senza bisogno di un libro. Timeout e tentativi si impostano per ogni provider.

**Il testo si interrompe a metà frase.**
È stato raggiunto il limite di risposta. Aumenta *Token massimi di risposta* (o *Token massimi di risposta* del protocollo): i modelli con ragionamento
ne richiedono molti di più, perché anche il ragionamento viene conteggiato.

**Le richieste falliscono quando il ragionamento è abilitato.**
L'API non supporta `reasoning_effort`. Disattiva *Abilita il ragionamento* nel provider.

**"The summaries of the messages with IDs ... are outdated ... Continue generation and delete them?"**
Una parte coperta da un riassunto è stata modificata o eliminata. Rispondi *Sì* per eliminare i riassunti obsoleti e continuare, poi
generane di nuovi. Rispondi *No* per fermarti e conservarli: sono contrassegnati nella panoramica dei riassunti, dove puoi riconvalidare
quelli che dicono ancora il vero. Vedi [Quando i riassunti diventano obsoleti](books/summaries.md#when-summaries-become-outdated).

**Il prompt contiene la parola "Error".**
Un template usa una variabile o una macro che non esiste, spesso un errore di battitura come `instruction` invece di `instructions`.
Il campo del template elenca questi nomi sotto di sé. Vedi [Errori di battitura](templates/templates.md#typos).

<a id="lorebooks"></a>

## Lorebook

**Una voce non viene usata.** Passa in rassegna le condizioni in [Attivazione](lorebooks/entries.md#activation):

- La voce è abilitata? Il suo lorebook è abilitato, e lo sono anche tutti i sotto-lorebook lungo il percorso?
- Ha dei tag? In tal caso il libro ne deve avere uno (i tag del libro sono nella scheda *Informazioni*). I tag negativi la escludono.
- Il lorebook stesso ha dei **Tag**? Valgono per tutte le sue voci.
- Ha un filtro? I filtri vedono solo le **istruzioni della parte in corso di scrittura**, non la storia precedente:
  menziona il personaggio in *Personaggi presenti* o nelle istruzioni.
- Il filtro è un'espressione regolare? Una non valida non corrisponde mai.

**Mostra il prompt** su una parte generata mostra quale lore è stato inviato.

**Il modello sbaglia i dettagli di un personaggio anche se la voce esiste.** Una voce con una
[versione breve](lorebooks/entries.md#short-versions) potrebbe essere stata inviata in forma breve senza che il modello l'abbia aperta: **Utilizzo del lore** della parte mostra entrambe. Inserisci nella versione breve ciò che non
deve essere sbagliato, assegna alla voce un filtro in modo che le sue scene ricevano il testo completo, oppure disattiva la versione breve per un modello
che non apre le voci da solo.

<a id="prompts-and-settings"></a>

## Prompt e impostazioni

**Non riesco a passare a un'altra scheda.**
La scheda *Impostazioni* contiene modifiche non salvate. Fai clic su **Salva** o su **Scarta le modifiche**.

**Il mio prompt di riassunto non viene usato.**
Il prompt di riassunto del libro (scheda *Prompt*) ha la precedenza sul *Prompt di riassunto predefinito* in *Impostazioni*; svuota il campo del libro
per usare quello predefinito. I meta-riassunti hanno un prompt proprio, il *Prompt di meta-riassunto predefinito*.

**Le macro in Style, Point of View o Tense non funzionano.**
Questi campi sono testo semplice; solo i template elaborano le macro. Inserisci la macro nel template principale o nel prompt dell'utente.

<a id="backups"></a>

## Backup

**Ho ripristinato un backup del database, ma non è cambiato nulla.**
Un ripristino viene applicato al successivo avvio. Riavvia Marginalia. Vedi [Ripristino](administration/database-backups.md#restoring).

**I backup dei libri non ci sono dopo il passaggio a un altro computer.**
I backup dei libri sono file, non fanno parte del database. Copia anche la cartella `data`, vedi
[La cartella dei dati](administration/index.md#the-data-folder).

<a id="extensions"></a>

## Estensioni

**Un'estensione installata non compare.**
Chiudi e riapri il libro, oppure ricarica la pagina.

**Un'estensione non si carica e non è elencata in Admin → Extensions.**
Arresta Marginalia, elimina il suo JAR dalla cartella `extensions`, poi riavvia. Vedi
[Quando un'estensione non funziona](administration/extensions.md#when-an-extension-fails).

**Un'estensione è stata rifiutata o ha smesso di funzionare dopo l'aggiornamento di Marginalia.**
Le estensioni sono create per una versione di Marginalia e vengono controllate quando vengono caricate. Apri il rapporto
(Admin → Extensions → *Verifica*) e carica la versione dell'estensione che corrisponde al tuo Marginalia. Vedi
[Quando un'estensione non funziona](administration/extensions.md#when-an-extension-fails).

**Dopo aver aggiornato un'estensione, continua a funzionare la versione vecchia.**
Scarica prima la versione vecchia, poi carica quella nuova, oppure riavvia Marginalia.
## FAQ

**I miei testi vengono inviati da qualche parte?**
Solo ai provider di inferenza che configuri: il prompt di ogni parte (e le richieste di conteggio dei token) va all'API
di quel provider. Con un modello in esecuzione sul tuo computer, nulla esce da esso. Marginalia non ha alcuna telemetria.

**Quale modello dovrei usare?**
Qualsiasi modello che scriva buona narrativa e abbia un contesto abbastanza ampio; un contesto di 32 000 token o più è
comodo per i libri lunghi. Provane alcuni con lo stesso libro: cambiare provider richiede un solo clic nella scheda *Informazioni*.

**Più persone possono lavorare a un solo libro?**
No. Ogni libro appartiene a un solo utente. Gli altri utenti possono leggerlo quando è [pubblicato](books/publishing.md).

**Posso usare Marginalia offline?**
Sì, con un modello in esecuzione in locale (llama.cpp, LM Studio, Ollama...). Marginalia stessa non richiede alcuna connessione a internet.

**Come faccio a portare il mio libro fuori da Marginalia?**
[Esporta la storia](books/export.md) come testo, HTML, Word, PDF o EPUB dal menu delle impostazioni (⚙) della scheda *Storia*.
Per conservare tutto, compresi tutti i rami, [esporta un backup del libro](books/backups.md#exporting-and-importing) (JSON).
Puoi anche leggerlo nel [lettore](books/publishing.md).

**Funziona su un telefono?**
Il [lettore](books/publishing.md) è pensato per i telefoni, e Marginalia può essere aggiunta alla schermata Home come un'app
(*Install app* / *Add to Home Screen* nel menu del browser). L'editor ha un [layout per telefono](phone.md) quando la finestra
del browser è più stretta di 768 pixel. Non ha la pagina Admin, ha un editor dei lorebook ridotto e non include tutte le estensioni, quindi funziona
meglio per scrivere e leggere; la configurazione e l'amministrazione sono più comode su uno schermo più grande.

**Esiste un tema chiaro o un'altra lingua?**
Sì a entrambi: il pulsante con il sole / la luna accanto al selettore della lingua cambia il tema (scuro per impostazione predefinita), e il selettore della lingua offre il giapponese e le lingue che arrivano con le estensioni (vedi [Account](account.md#theme)).
