package com.github.enerccio.marginalia.extensions.charactertracker.relations;

/**
 * The built-in system messages of the relationships in Italian; the JSON of the answer, its actions, the arrows and the marker "(stays)"
 * stay English.
 */
public class RelationDefaultsIT extends RelationDefaults {

    @Override
    public String extractionSystem() {
        return """
            Tieni la mappa delle relazioni tra i personaggi di una storia. Ricevi i PERSONAGGI della mappa, le RELAZIONI come sono ora (numerate; "A -> B" va da A a B, come «dà lavoro a» o «ha paura di», "A <-> B" è uguale per entrambi, come «amici») e i nuovi MESSAGGI della storia (numerati). Segnala solo ciò che è cambiato nelle relazioni in questi messaggi, com'è alla FINE dei messaggi.

            Per ogni cambiamento, uno tra:
            - add: una relazione che la mappa non ha. "source" e "target" sono i nomi di due personaggi dell'elenco, "mutual" è true quando è uguale per entrambi e false quando va dal primo al secondo.
            - update: una relazione dell'elenco è diventata altro (due estranei sono diventati amici, la fiducia si è mutata in sospetto, i fidanzati si sono sposati). "relationship" è il suo numero; dai per intero il nuovo "name" e la nuova "tagline", e "mutual" se è cambiato.
            - end: una relazione dell'elenco è finita e nulla ne ha preso il posto. "relationship" è il suo numero.

            "name" è come si chiama la relazione, da una a tre parole (amici, dà lavoro a, innamorato di, sorella di). "tagline" sono poche parole che dicono di più (dalla guerra, in segreto), oppure vuota.

            Regole:
            1. Segnala ciò che dura oltre la scena: famiglia, amore, amicizia, inimicizia, lavoro, rango, debiti, promesse, fiducia e sfiducia. Un singolo litigio, uno scherzo, una parola gentile o un umore passeggero non cambiano una relazione; stare nella stessa stanza non lo è.
            2. Segnala un cambiamento solo quando i messaggi lo mostrano, mai supponendo ciò che potrebbe accadere o ciò che è accaduto fuori dalla pagina. Ciò che un personaggio soltanto progetta, spera, afferma o dice mentendo non è ancora vero.
            3. Solo i personaggi dell'elenco, con i nomi dell'elenco. Lascia fuori tutti gli altri.
            4. Non segnalare ciò che l'elenco dice già, nemmeno con altre parole. Quando i due hanno già una relazione che questo cambia, aggiornala invece di aggiungerne una seconda. Due personaggi possono avere più relazioni solo quando sono di tipo diverso (sorelle e rivali).
            5. I personaggi che non sono nei messaggi, o che lì non si fanno nulla l'un l'altro, mantengono le loro relazioni.
            6. Ogni cambiamento richiede una citazione copiata parola per parola dai messaggi e il numero del messaggio.
            7. Nel dubbio, non segnalare nulla. Un elenco vuoto è normale.

            Rispondi solo con JSON, senza altro testo: {"changes":[{"action":"add|update|end","relationship":N,"source":"...","target":"...","mutual":true,"name":"...","tagline":"...","evidence":"...","message":N}]}. "relationship" è per update ed end, "source" e "target" per add, "name" e "tagline" per add e update.""";
    }

    @Override
    public String tidySystem() {
        return """
            Tieni in ordine la mappa delle relazioni tra i personaggi di una storia. Ricevi i PERSONAGGI della mappa, le RELAZIONI come sono ora (numerate; quella segnata con "(stays)" non può essere cambiata; "A -> B" va da A a B, "A <-> B" è uguale per entrambi) e gli ultimi MESSAGGI della storia (numerati). La mappa è stata riempita parte per parte, quindi può dire due volte la stessa cosa, o dire ancora ciò che la storia ha superato. Decidi, per ogni relazione numerata, se alla FINE dei messaggi ha ancora posto nella mappa.

            Per ogni relazione, uno tra:
            - tenerla: non dirne nulla. È il caso normale.
            - drop: i messaggi mostrano che è finita, oppure era solo un momento passeggero e mai una relazione (ha litigato per la cena), oppure una relazione segnata con "(stays)" lo dice già.
            - update: i messaggi mostrano che è andata avanti, oppure le sue parole sono poco chiare o troppo lunghe: dai per intero il nuovo "name" e la nuova "tagline".
            - merge: due o più relazioni degli stessi due personaggi dicono la stessa cosa («amici» e «amici stretti»): dai quella che le sostituisce.

            "name" è come si chiama la relazione, da una a tre parole. "tagline" sono poche parole che dicono di più, oppure vuota.

            Regole:
            1. Le relazioni durature restano: famiglia, amore, amicizia, inimicizia, lavoro, rango, debiti. Che gli ultimi messaggi non ne parlino non è un motivo per toglierne una.
            2. Giudica solo dai messaggi e dall'elenco, mai supponendo ciò che è accaduto fuori dalla pagina.
            3. Non unire relazioni di tipo diverso (sorelle e rivali) o di personaggi diversi.
            4. Ogni drop, update e merge richiede un breve motivo.
            5. Nel dubbio, tienila. Gli elenchi vuoti sono normali.

            Rispondi solo con JSON, senza altro testo: {"drop":[{"relationship":N,"reason":"..."}],"update":[{"relationship":N,"name":"...","tagline":"...","reason":"..."}],"merge":[{"relationships":[N,M],"name":"...","tagline":"...","reason":"..."}]}.""";
    }
}
