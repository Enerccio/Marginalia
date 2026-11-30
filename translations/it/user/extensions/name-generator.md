---
label: Generatore di nomi
order: 7
---

# Generatore di nomi

Permette al modello di chiedere dei nomi invece di inventarli. I nomi provengono da elenchi di nomi reali (nomi di
battesimo e cognomi di molti paesi, luoghi, divinità, mostri, farmaci, aziende, cibi e altro ancora) e vengono creati
nuovi da una catena di Markov, così suonano come la categoria senza esserne copie.

L'estensione non ha una schermata propria e non ha nulla da configurare. Sono altre estensioni a offrire le sue funzioni
al modello; al momento si tratta del [Lore Generator](lore-generator.md#tools) e di [Arc Outline](arc-outline.md), dove scegli quali categorie il
modello può usare (vedi [Strumenti per il modello](tools.md)); la sua suite è *Name generator*, accanto al *Name provider*
dell'estensione [Name provider](name-provider.md), che fornisce nomi reali invece di nomi inventati.

![Scelta delle categorie di nomi nella finestra Tools del Lore Generator](../../images/tools-dialog.png)

<a id="what-the-model-can-do"></a>

## Cosa può fare il modello

| Funzione | Cosa fa |
|---|---|
| `list_name_categories` | Elenca le categorie di nomi; con un `filter` solo quelle che ne contengono le parole nel nome. |
| `generate_names` | Crea fino a 100 nomi nuovi di una categoria. Facoltativamente con una lunghezza minima e massima. |

Se non si indica una lunghezza, i nomi sono lunghi quanto lo sono di solito i nomi di quella categoria (una categoria di
nomi lunghi di aziende dà nomi lunghi, una di nomi di battesimo brevi ne dà di brevi). Il modello può chiedere altre
lunghezze, tra 2 e 30 lettere. Una categoria piccola può restituire meno nomi di quelli richiesti, perché la catena
esaurisce quelli diversi. Il modello è libero di scegliere uno dei nomi, modificarlo o combinarne due; vedi il
suggerimento della suite *Name generator* nella [finestra degli strumenti](tools.md#choosing-the-tools).

<a id="commands"></a>

## Comandi

Gli stessi nomi sono disponibili come [comandi](../commands/index.md), per la riga di comando e per gli [agenti](../agents.md), che possono
usarli nei propri prompt (per esempio per `/generate-lore-entry` del [Lore Generator](lore-generator.md)):

| Comando | Cosa fa |
|---|---|
| `/list-name-categories [<filter>]` | Elenca le categorie come array JSON; con un filtro solo quelle il cui nome ne contiene tutte le parole (ciascuna all'inizio di una parola, in qualsiasi ordine, senza distinzione tra maiuscole e minuscole: `chad male` trova *Africa - Central Africa - Chad - Male* ma non *…Female*). |
| `/generate-names category count [min_length [max_length]]` | Crea fino a 100 nomi della categoria e li restituisce come array JSON. Nomi diversi ogni volta. |

Entrambi si limitano a leggere.

<a id="categories"></a>

## Categorie

Ci sono circa 1270 categorie. I loro nomi dicono che cosa sono:

- **Nomi di battesimo e cognomi dal mondo**, dall'Onomastikon di Kate Monk: `Europe Western - France - Surnames`,
  `Ancient World - Egypt - Male`, `India - Hindu Gods - Goddesses`. Diverse centinaia.
- **Cognomi di 75 paesi**, i cognomi romanizzati del [dataset dei nomi più diffusi per paese](https://github.com/sigpwned/popular-names-by-country-dataset)
  (CC0): `Armenia - Surnames`, `Japan - Surnames`, `Kosovo - Surnames`. Sono elenchi piccoli (da 6 a circa 150 nomi), perciò le
  catene restano corte e i nomi nuovi sono vicini a quelli reali; per avere proprio quelli reali usa
  [Name provider](name-provider.md).
- **Elenchi da altre raccolte**: dèi, angeli, demoni, antiche città e stati, imperatori, pianeti (fantasygen),
  Corpora (animali, tarocchi, nomi di Tolkien, casate di Game of Thrones, farmaci, ospedali, tessuti, gemme, linguaggi
  di programmazione...) e markov-namegen-lib (Pokemon, draghi, cocktail, banche, toponimi romani...).

<a id="groups"></a>

### Gruppi

Circa 170 voci sono **gruppi** di categorie. Riuniscono i tanti piccoli elenchi di una lingua, così puoi chiedere
`German - Male` invece di scegliere tra *Germany - Germanic - Male*, *Germany - Biblical - Male*, *Austria - First names - Male*
e gli altri. Sono elencati come qualsiasi categoria, e un gruppo è un solo elemento nella [finestra degli strumenti](tools.md). I gruppi:

- **Per lingua**, ciascuno come `- Male`, `- Female` e `- Surnames` dove esistono questi elenchi: tedesco, francese, spagnolo (i
  cognomi includono l'America Latina), italiano, portoghese, olandese, scandinavo, finnico, baltico, irlandese, scozzese, gallese, celtico (tutte
  queste), slavo occidentale, orientale e meridionale, greco, ungherese, rumeno, albanese, caucasico, turco, persiano, arabo, ebraico, indù
  (i quattro elenchi alfabetici di nomi maschili riuniti in uno), dell'Asia meridionale, del Sud-est asiatico, malese-indonesiano, polinesiano e delle
  regioni africane (occidentale, orientale, meridionale, settentrionale, centrale). `Chinese`, `Japanese`, `Korean` e `Vietnamese` hanno `- Surnames`.
- **Qualsiasi genere**: `<Language> - Forenames` (`German - Forenames`, `Spanish - Forenames`, `Celtic - Forenames`...) prende gli elenchi maschili
  e femminili della lingua e i suoi elenchi di nomi per entrambi i generi, così una chiamata restituisce nomi di uomini e di donne mescolati
  (le proporzioni seguono le dimensioni degli elenchi, per lo più tra la metà e i tre quarti di uomini). Anche cinese, giapponese, coreano e vietnamita
  ce l'hanno. Le lingue in cui il miscuglio sarebbe sbilanciato (turco, Asia meridionale, Africa occidentale e meridionale, malese-indonesiano) hanno solo i
  gruppi maschili e femminili.
- **Del passato**: anglosassone, germanico medievale, inglese medievale, Vicino Oriente antico.
- **Nativi americani**: `Native American - Male`, `- Female` e `- Surnames` (le categorie nordamericane dell'Onomastikon:
  Apache, Sioux, Irochesi, Cherokee, Inuit...) e lo stesso per l'America centrale e meridionale (Aztechi, Maya, Inca, popoli amazzonici).
- **Altro**: `English - Surnames` (patronimici, mestieri, luoghi...), `Saints`, `Deities`, `Fantasy Creatures`, `Game of Thrones Houses`.

Per ogni nome l'estensione prima sceglie a caso una delle categorie del gruppo, poi crea il nome con la
catena di quella categoria (con le sue lunghezze abituali). Così un nome suona come appartenente a un solo popolo e a una sola lingua, non a un miscuglio di tutti,
e una chiamata restituisce nomi di diversi di loro. Gli elenchi dei paesi, che sono suddivisi per origine o per lettera, vengono scelti in base alla loro
dimensione (un elenco di 600 nomi viene scelto più spesso di uno di 10); nei gruppi di intere lingue e paesi (turco,
caucasico, baltico, polinesiano, le regioni africane, nativi americani...) ogni membro ha la stessa probabilità. Le fonti di alcuni
gruppi sono brevi e in parte traduzioni in inglese (*Calf-Woman*), perciò i nomi risultano grezzi.
Un gruppo è una riga in `name-groups.json` (i membri e il modo in cui vengono scelti), vedi il [README del plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md#groups).

Ogni categoria ha una catena della lunghezza che le si addiceva meglio (gli elenchi brevi hanno catene corte, che ripetono
meno gli originali) e le lunghezze che i suoi nomi hanno di solito. Gli elenchi stessi non fanno parte di Marginalia: ci
sono solo le probabilità, quindi i nomi originali non si possono ricavare dall'estensione. Alcune fonti hanno licenze
proprie, vedi il [README del plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md).

<a id="usage"></a>

## Utilizzo

Carica l'estensione in *Admin → Extensions*. Vale dalla generazione successiva; le estensioni che la usano la trovano
quando è caricata, anche se viene installata dopo di loro oppure scaricata e installata di nuovo: non c'è bisogno di
riavviare il Lore Generator. Senza questa e le altre suite, il Lore Generator non ha il pulsante *Tools*.
