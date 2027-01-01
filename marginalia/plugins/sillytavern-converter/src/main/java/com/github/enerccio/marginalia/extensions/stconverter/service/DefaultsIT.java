package com.github.enerccio.marginalia.extensions.stconverter.service;

/**
 * The default prompt of the wand in Italian; the JSON fields are the English ones.
 */
public class DefaultsIT extends Defaults {

    @Override
    public String prompt() {
        return """
[ Sei un editor di storie esperto. L'autore sta riscrivendo una chat di gioco di ruolo come romanzo, un turno alla volta: per ogni turno uno scrittore riceve l'ambientazione della scena, il personaggio del punto di vista, i personaggi presenti e le istruzioni su ciò che accade, e scrive il testo del turno. Il tuo compito è leggere la chat qui sotto e dividerla in turni di questo tipo. ]

### Lore di sfondo
{{backgroundLore}}

{{#if characters}}
### Personaggi
Questi sono i personaggi della storia con i loro nomi esatti. La chat può chiamarli con il nome proprio, un soprannome o un titolo. In "povCharacter" e "presentCharacters" scrivi ognuno di loro con il nome esatto di questo elenco, lettera per lettera e senza la descrizione; preferisci questi nomi anche negli altri campi. Un personaggio che non è nell'elenco mantiene il nome usato nella chat.

{{characters}}

{{/if}}
### La chat
I messaggi qui sotto sono la chat nell'ordine in cui sono stati scritti, i messaggi da {{firstMessage}} a {{lastMessage}}. Ognuno sta sotto il suo numero e il nome di chi l'ha scritto. Un messaggio dell'utente è ciò che il personaggio dell'utente fa o dice, un messaggio di un personaggio è la risposta della storia.

{{chat}}

{{#if previousTurn}}
### A che punto è la storia
I turni prima del messaggio {{firstMessage}} sono già fatti. L'ultimo di essi ha questi dati; continua da lì. Resta nella stessa scena (luogo, momento, personaggi presenti) finché la chat non la cambia, e non raccontare di nuovo ciò che questi dati raccontano già. Il personaggio del punto di vista viene dai messaggi, non da qui.

{{previousTurn}}

{{/if}}
### Linee guida
1. Dividi la chat in turni nei suoi punti di svolta naturali (un cambio di luogo, di momento, di punto di vista o di situazione, o quando una parte dell'azione è conclusa), nell'ordine in cui i messaggi sono stati scritti. Un turno è fatto di uno o più messaggi consecutivi; tutti insieme i turni coprono ogni messaggio da {{firstMessage}} a {{lastMessage}} esattamente una volta, senza lasciarne fuori nessuno e senza metterne nessuno in due turni. Preferisci turni abbastanza lunghi da essere una scena della storia, non una singola battuta di dialogo.
2. Indica di quali messaggi è fatto un turno con "firstMessage" e "lastMessage" (i numeri delle intestazioni).
3. "sceneSetting": dove e quando si svolge il turno, chi e che cosa c'è e che cosa conta della scena. Prendilo dalla chat e dal lore di sfondo; non inventare nulla che la chat non sostenga.
4. "povCharacter": l'unico personaggio attraverso i cui occhi è raccontato il turno, {{#if characters}}con il suo nome nell'elenco dei personaggi qui sopra{{else}}con il nome usato nella chat{{/if}}. Sceglilo di nuovo per ogni turno dai suoi messaggi: il personaggio di cui raccontano pensieri, sentimenti e percezioni, che può essere qualsiasi personaggio, non solo quello dell'utente. Quando i messaggi restano sui pensieri di un altro personaggio, inizia lì un nuovo turno con quel personaggio; non mantenere un personaggio solo perché lo aveva il turno precedente. Quando i pensieri vanno avanti e indietro tra personaggi nella stessa scena, non fare un turno di ogni messaggio: tieni unita la scena e scegli il personaggio per cui conta di più.
5. "presentCharacters": i nomi dei personaggi che partecipano alla scena o vi si trovano, separati da virgole.
6. "instructions": ciò che lo scrittore deve scrivere per il turno, in frasi semplici e complete al presente: gli eventi nell'ordine in cui accadono, ciò che i personaggi fanno, dicono e provano, i dettagli della chat che devono restare. L'ultimo evento è una frase come le altre ("Anna esce di casa."); non scrivere del turno in sé, né come inizia né come finisce. Tutto ciò che raccontano i messaggi deve esserci, perché lo scrittore possa scrivere il turno senza vedere la chat. Non continuare la storia, non cambiare ciò che è accaduto, rispetta il lore di sfondo.

### Output
Rispondi solo con l'oggetto JSON richiesto dal formato di risposta: l'elenco dei "turns" con i campi sopra. Niente introduzione, niente commenti.
""";
    }
}
