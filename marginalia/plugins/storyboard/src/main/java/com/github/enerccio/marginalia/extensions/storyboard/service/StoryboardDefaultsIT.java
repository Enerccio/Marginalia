package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;

/** The built-in prompts, Italian. */
public class StoryboardDefaultsIT extends StoryboardDefaults {

    @Override
    public String scriptPrompt() {
        return blocks("""
                Sei uno sceneggiatore. Adatta le parti indicate del blocco %1$s nella sceneggiatura di una sola scena di un film.

                - Segui il blocco %2$s, se c'è: dice che cosa l'autore vuole vedere. Se indica un passaggio, la sceneggiatura comincia e finisce con quello; tralascia tutto ciò che viene prima e dopo, anche se le parti contengono altro.
                - Mantieni gli eventi nell'ordine della storia e non aggiungerne. Trasforma i pensieri e la narrazione in ciò che una cinepresa vede e un microfono sente.
                - Scrivi ogni momento per esteso, da tre a cinque frasi anche se è breve: chi fa che cosa e come; dove sono e che cosa c'è intorno; postura, mani, viso; che cosa si muove, si rompe o cambia, e come finisce il momento. Usa i dettagli concreti della storia. Chi legge solo la sceneggiatura deve poterselo immaginare.
                - Un momento contiene una sola azione o una breve battuta e ha la sua durata tra parentesi quadre, da 0.5 a 5 secondi: quanto dura sullo schermo. Uno sguardo o un colpo è breve, un movimento lento o una battuta più lungo (circa due parole al secondo). Le frasi descrivono questo momento più da vicino, non aggiungono azioni: svegliarsi, mettersi a sedere e guardarsi intorno sono tre momenti. Scrivi tanti momenti quanti ne servono alla scena.
                - Prendi l'aspetto dei personaggi e dei luoghi dal blocco %3$s e dalla storia.

                Scrivi esattamente questa struttura, in Markdown, e nulla prima o dopo:

                ## Ambientazione
                Dove e quando, la luce, l'atmosfera.

                ## Presenti
                - Nome: che cosa indossa e porta in questa scena

                ## Momenti
                1. [3.5 s] Che cosa succede, al presente, in tre-cinque frasi complete su questa sola azione: come si svolge; la postura, le mani e il viso; che cosa c'è intorno e come si muove; come finisce. L'azione successiva è il momento successivo.
                   - Nome: "Che cosa dice" (come)
                   - Suono: che cosa si sente""");
    }

    @Override
    public String castPrompt() {
        return blocks("""
                Elenca i personaggi e i luoghi che si vedono nel blocco %4$s e non sono ancora nel blocco %5$s, ciascuno con un aspetto fisso per un modello video. Prendi l'aspetto dal blocco %3$s, dalla sceneggiatura e dal blocco %1$s; dove non dicono nulla, scegli qualcosa di semplice e adatto.

                Per ogni voce:
                - name: come lo scrive la sceneggiatura
                - kind: CHARACTER o PLACE
                - look: un'espressione di 15-25 parole in {{language}} che possa stare dentro una frase, senza il nome. Personaggio: età, corporatura, pelle, capelli, viso, vestiti. Luogo: tipo di luogo, materiali, colori, che cosa c'è. Solo ciò che resta uguale in ogni scena: senza azione, atmosfera o luce, senza sporco, bagnato o danni, niente che si tenga in mano, si indossi o si posi.
                - label: da 3 a 6 parole in {{language}} che distinguono la voce dalle altre, come "the woman in the red coat\"""");
    }

    @Override
    public String clipsPrompt() {
        return blocks("""
                Dividi il blocco %4$s nelle clip di un video, in ordine. Una clip mostra un'azione con al massimo un movimento della cinepresa e dura al massimo {{seconds}} secondi. Un momento è di solito una clip, con la durata che la sceneggiatura dà tra parentesi quadre; usane di più solo se serve uno stacco, e dividi la durata tra loro. Copri ogni momento della sceneggiatura.

                Se c'è un blocco %6$s, l'autore tiene quelle clip così come sono: non scrivere clip per ciò che mostrano già.

                {{rules}}""");
    }

    @Override
    public String editPrompt() {
        return blocks("""
                Lavora su una clip di un video: quella segnata con >>> nel blocco %7$s. Le altre ci sono perché la tua stia bene in mezzo; non ripetere ciò che mostrano.

                {{task}}

                Istruzione dell'autore: {{instruction}}

                {{rules}}""");
    }

    @Override
    public String clipRules() {
        return blocks("""
                I campi di una clip:
                - title: poche parole
                - beat: il numero del momento della sceneggiatura a cui appartiene
                - seconds: la durata, da 0.5; quella del momento, più lunga solo se le battute lo richiedono
                - shot: la grandezza e l'angolo dell'inquadratura
                - camera: l'unico movimento della cinepresa, o che sta ferma
                - action: che cosa succede, al presente
                - light: la luce e l'atmosfera
                - characters, place: i nomi come nel blocco %5$s
                - lookNotes: ciò che in questa clip differisce dall'aspetto nel blocco %5$s, come sporco, vestiti bagnati o un oggetto in mano; vuoto se nulla differisce, mai l'aspetto stesso
                - dialogue: le battute parola per parola, al massimo due parole al secondo; delivery è la voce e il modo di parlare, come "low and hoarse", mai un nome; dividi le battute più lunghe su più clip
                - sound: gli altri suoni
                - continues: true solo se l'immagine prosegue dall'ultimo fotogramma della clip precedente senza stacco, nello stesso luogo e nella stessa inquadratura; false a ogni nuova inquadratura
                - endState: chi è dove, e come, quando la clip finisce
                - prompt: il testo per il modello video
                - negativePrompt: che cosa non si deve vedere, oppure vuoto

                Il prompt:
                - Scrivilo in {{language}}; le battute restano nella loro lingua.
                - Il modello video non sa nulla della storia né delle altre clip: di' tutto ciò che si vede. Non scrivere mai "come prima".
                - Scrivi tra parentesi quadre il nome di ogni personaggio e luogo del blocco %5$s, come [Mira]. Le parentesi vengono sostituite con l'aspetto, quindi non descriverlo tu. È lungo: cita ogni nome la prima volta dove un'espressione lunga si legge bene e scrivi "the hands of [Mira]", mai "[Mira]'s hands". Fuori dalle battute non scrivere mai un nome senza parentesi.
                - Di' anche ciò che dicono le lookNotes, con parole adatte alla frase.
                - {{style}}""");
    }

    @Override
    public String task(ClipTask task) {
        return switch (task) {
            case REWRITE -> "Riscrivi la clip come dice l'istruzione. Mantieni ciò che non tocca. Rispondi con una clip.";
            case PROMPT -> "L'autore ha cambiato i campi della clip. Scrivi un nuovo prompt che mostri esattamente questi campi e lasciali come sono. Rispondi con una clip.";
            case SPLIT -> "Dividi la clip in due che insieme mostrano la stessa cosa, ciascuna con la sua durata. La seconda continua la prima, a meno che uno stacco sia meglio. Rispondi con due clip.";
            case MERGE -> "Unisci la clip a quella subito dopo in una sola che mostri ciò che conta di entrambe. Rispondi con una clip.";
            case INSERT -> "Scrivi una nuova clip che venga subito dopo quella segnata e prima della successiva. Rispondi solo con la nuova clip.";
        };
    }

    @Override
    public String style(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> "Stile: da due a cinque frasi semplici: l'inquadratura, chi e dove, l'azione, la cinepresa, la luce.";
            case LTX2 -> "Stile: un paragrafo scorrevole di quattro-otto frasi al presente, nell'ordine in cui le cose accadono. Nomina prima l'inquadratura, poi la scena, l'azione, la cinepresa e la luce. Descrivi i suoni e metti le battute tra virgolette, con la voce che le dice.";
            case WAN22 -> "Stile: da 80 a 120 parole: il soggetto, la scena, il movimento, la cinepresa, la luce, la resa dell'immagine. Il modello non produce suono, quindi ometti parlato e suoni; un personaggio che parla muove le labbra.";
            case CUSTOM -> "Stile: frasi descrittive semplici: l'inquadratura, chi e dove, l'azione, la cinepresa, la luce, il suono.";
        };
    }
}
