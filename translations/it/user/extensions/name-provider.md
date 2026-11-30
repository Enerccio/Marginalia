---
label: Fornitore di nomi
order: 6
---

# Fornitore di nomi

Offre al modello nomi veri tra cui scegliere invece di inventarli: i nomi e i cognomi più comuni di molti paesi. Mentre il [Generatore di nomi](name-generator.md) crea nomi nuovi che suonano soltanto come quelli di una categoria, questa estensione fornisce nomi che esistono, ciascuno con la grafia originale accanto a quella romanizzata: `Satō` e `佐藤`.

L'estensione non ha una schermata propria e non c'è nulla da configurare. Sono altre estensioni a offrire le sue funzioni al modello: il [Generatore di lore](lore-generator.md#tools) e la [Scaletta degli archi](arc-outline.md), dove scegli quali elenchi il modello può usare. La sua suite è *Name provider* nella [finestra degli strumenti](tools.md), accanto a quella del *Name generator*, e puoi spuntare gli elenchi di entrambe, di una sola o di nessuna.

<a id="what-the-model-can-do"></a>

## Cosa può fare il modello

| Funzione | Cosa fa |
|---|---|
| `list_real_name_lists` | Elenca gli elenchi di nomi; con un `filter` solo quelli che ne contengono le parole nel nome. |
| `pick_real_names` | Sceglie a caso fino a 100 nomi diversi da un elenco. Ogni nome è una coppia, il nome romanizzato e quello originale. |

Un elenco con meno nomi di quelli richiesti li restituisce tutti. Al modello viene detto (vedi il suggerimento della suite *Name provider* nella [finestra degli strumenti](tools.md#choosing-the-tools)) di scegliere un nome tra quelli che riceve e di scriverlo così come gli è stato restituito, con l'originale accanto quando si addice all'ambientazione; può combinare un nome e un cognome dello stesso paese.

<a id="commands"></a>

## Comandi

Gli stessi nomi sono disponibili come [comandi](../commands/index.md), per la riga di comando e per gli [agenti](../agents.md), che possono usarli nei propri prompt (per esempio per `/generate-lore-entry` del [Generatore di lore](lore-generator.md)):

| Comando | Cosa fa |
|---|---|
| `/list-real-name-lists [<filter>]` | Restituisce gli elenchi come array JSON; con un filtro solo quelli il cui nome contiene tutte le sue parole (ciascuna all'inizio di una parola, in qualsiasi ordine, senza distinzione tra maiuscole e minuscole). |
| `/pick-real-names list count` | Sceglie a caso fino a 100 nomi dell'elenco e li restituisce come array JSON di coppie, il nome romanizzato e quello originale. |

Entrambi si limitano a leggere.

<a id="lists"></a>

## Elenchi

Ci sono circa 180 elenchi, chiamati `<Country> - Surnames` e `<Country> - Forenames`: cognomi di 75 paesi e nomi di 106 (`Japan - Surnames`, `Czechia - Forenames`, `Kosovo - Surnames`). I nomi di entrambi i generi stanno in un unico elenco. Un elenco ha da 5 a circa 150 nomi, i più comuni del paese. I nomi non vengono creati sul momento: quello che ottieni è un nome che le persone portano davvero.

Alcune decine di voci sono **gruppi** di elenchi per lingua: `<Language> - Forenames` e `<Language> - Surnames` per lo spagnolo (18 paesi), il portoghese, il francese, il tedesco, l'inglese, l'arabo, le lingue slave occidentali, orientali e meridionali, germaniche settentrionali, nordiche, uraliche, baltiche, turche, il persiano, il cinese, le lingue dell'Asia meridionale, del Sud-est asiatico, del Caucaso, l'albanese e il rumeno (dove esistono elenchi di questo tipo). Compaiono come qualsiasi altro elenco e valgono come un solo elemento nella [finestra degli strumenti](tools.md). Ogni nome di un gruppo è preso da uno dei suoi elenchi scelto a caso, con la stessa probabilità per ogni paese, quindi una richiesta di 20 nomi restituisce nomi di diversi paesi, mai lo stesso nome due volte. I paesi in cui si parlano più lingue (Belgio, Lussemburgo, Malta, Andorra) non fanno parte di nessun gruppo. Un gruppo è una riga in `name-groups.json`, vedi il [README del plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-provider/README.md#groups).

I dati provengono dal [dataset dei nomi popolari per paese](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0), che li ricava dagli elenchi di Wikipedia dei cognomi più comuni e dei nomi più diffusi. I nomi scritti in alfabeti non latini (cinese, giapponese, coreano, arabo, cirillico...) hanno una romanizzazione, presa dalla fonte oppure prodotta con la traduzione automatica, quindi controlla la grafia quando è importante.

<a id="usage"></a>

## Utilizzo

Carica l'estensione in *Admin → Extensions*. Vale a partire dalla generazione successiva, anche quando viene installata dopo le estensioni che la usano, oppure scaricata e installata di nuovo. Senza questa e le altre suite non c'è il pulsante *Tools*.
