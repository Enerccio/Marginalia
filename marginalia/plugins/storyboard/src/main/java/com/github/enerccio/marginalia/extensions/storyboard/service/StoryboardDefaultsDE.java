package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;

/** The built-in prompts, German. */
public class StoryboardDefaultsDE extends StoryboardDefaults {

    @Override
    public String scriptPrompt() {
        return blocks("""
                Du bist Drehbuchautor. Adaptiere die genannten Teile des Blocks %1$s zum Drehbuch einer einzelnen Filmszene.

                - Folge dem Block %2$s, falls vorhanden: Er sagt, was der Autor sehen will. Nennt er eine Passage, beginnt und endet das Drehbuch mit ihr; lass alles davor und danach weg, auch wenn die Teile mehr enthalten.
                - Behalte die Ereignisse in der Reihenfolge der Geschichte und erfinde keine dazu. Mache aus Gedanken und Erzählung etwas, das eine Kamera sieht und ein Mikrofon hört.
                - Schreibe jeden Beat aus, drei bis fünf Sätze, auch wenn er kurz ist: wer was wie tut; wo die Figuren sind und was um sie herum ist; Haltung, Hände, Gesicht; was sich bewegt, zerbricht oder verändert, und wie der Beat endet. Nutze die konkreten Einzelheiten der Geschichte. Wer nur das Drehbuch liest, muss es sich vorstellen können.
                - Ein Beat ist ein Moment mit einer Handlung oder einem kurzen Satz und hat seine Länge in eckigen Klammern, von 0.5 bis 5 Sekunden: wie lange er auf der Leinwand dauert. Ein Blick oder ein Schlag ist kurz, eine langsame Bewegung oder ein gesprochener Satz länger (etwa zwei Wörter pro Sekunde). Die Sätze beschreiben diesen Moment genauer, sie fügen keine Handlungen hinzu: Aufwachen, sich aufsetzen und sich umsehen sind drei Beats. Schreibe so viele Beats, wie die Szene braucht.
                - Nimm das Aussehen der Figuren und Orte aus dem Block %3$s und der Geschichte.

                Schreibe genau diese Struktur in Markdown und nichts davor oder danach:

                ## Schauplatz
                Wo und wann, das Licht, die Stimmung.

                ## Anwesend
                - Name: was die Figur in dieser Szene trägt und bei sich hat

                ## Beats
                1. [3.5 s] Was geschieht, im Präsens, in drei bis fünf ganzen Sätzen über diese eine Handlung: wie sie abläuft; Haltung, Hände und Gesicht; was darum herum ist und wie es sich bewegt; wie sie endet. Die nächste Handlung ist der nächste Beat.
                   - Name: "Was gesagt wird" (wie)
                   - Geräusch: was man hört""");
    }

    @Override
    public String castPrompt() {
        return blocks("""
                Liste die Figuren und Orte auf, die im Block %4$s zu sehen sind und noch nicht im Block %5$s stehen, jeweils mit einem festen Aussehen für ein Videomodell. Nimm das Aussehen aus dem Block %3$s, dem Drehbuch und dem Block %1$s; wo sie nichts sagen, wähle etwas Schlichtes, das passt.

                Für jeden Eintrag:
                - name: wie im Drehbuch geschrieben
                - kind: CHARACTER oder PLACE
                - look: eine Wortgruppe von 15 bis 25 Wörtern auf {{language}}, die in einem Satz stehen kann, ohne den Namen. Figur: Alter, Statur, Haut, Haare, Gesicht, Kleidung. Ort: Art des Ortes, Materialien, Farben, was dort steht. Nur was in jeder Szene gleich bleibt: keine Handlung, Stimmung oder Beleuchtung, kein Schmutz, keine Nässe, keine Schäden, nichts, was gehalten, angelegt oder abgelegt wird.
                - label: 3 bis 6 Wörter auf {{language}}, die den Eintrag von den anderen unterscheiden, etwa "the woman in the red coat\"""");
    }

    @Override
    public String clipsPrompt() {
        return blocks("""
                Zerlege den Block %4$s der Reihe nach in die Clips eines Videos. Ein Clip zeigt eine Handlung mit höchstens einer Kamerabewegung und ist höchstens {{seconds}} Sekunden lang. Ein Beat ist meist ein Clip, mit der Länge, die im Drehbuch in eckigen Klammern steht; nimm nur dann mehrere, wenn er einen Schnitt braucht, und teile die Länge auf sie auf. Decke jeden Beat des Drehbuchs ab.

                Gibt es einen Block %6$s, behält der Autor diese Clips, wie sie sind: Schreibe keine Clips für das, was sie schon zeigen.

                {{rules}}""");
    }

    @Override
    public String editPrompt() {
        return blocks("""
                Bearbeite einen Clip eines Videos: den mit >>> markierten im Block %7$s. Die anderen stehen dort, damit deiner dazwischen passt; wiederhole nicht, was sie zeigen.

                {{task}}

                Anweisung des Autors: {{instruction}}

                {{rules}}""");
    }

    @Override
    public String clipRules() {
        return blocks("""
                Die Felder eines Clips:
                - title: ein paar Wörter
                - beat: die Nummer des Beats im Drehbuch, zu dem er gehört
                - seconds: die Länge, ab 0.5; die des Beats, länger nur, wenn die gesprochenen Sätze es brauchen
                - shot: Größe und Winkel der Einstellung
                - camera: die eine Kamerabewegung, oder dass die Kamera steht
                - action: was geschieht, im Präsens
                - light: Licht und Stimmung
                - characters, place: die Namen wie im Block %5$s
                - lookNotes: was in diesem Clip vom Aussehen im Block %5$s abweicht, etwa Schmutz, nasse Kleidung oder ein Gegenstand in der Hand; leer, wenn nichts abweicht, nie das Aussehen selbst
                - dialogue: die Sätze Wort für Wort, höchstens zwei Wörter pro Sekunde; delivery ist die Stimme und die Sprechweise, etwa "low and hoarse", nie ein Name; verteile längere Sätze auf mehrere Clips
                - sound: die übrigen Geräusche
                - continues: nur dann true, wenn das Bild ohne Schnitt beim letzten Bild des vorigen Clips weiterläuft, am selben Ort und in derselben Einstellung; false bei jeder neuen Einstellung
                - endState: wer am Ende des Clips wo und wie ist
                - prompt: der Text für das Videomodell
                - negativePrompt: was nicht zu sehen sein darf, oder leer

                Der Prompt:
                - Schreibe ihn auf {{language}}; gesprochene Sätze bleiben in ihrer Sprache.
                - Das Videomodell weiß nichts von der Geschichte oder den anderen Clips: Sage alles, was zu sehen ist. Schreibe nie "wie zuvor".
                - Schreibe den Namen jeder Figur und jedes Ortes aus dem Block %5$s in eckigen Klammern, etwa [Mira]. Die Klammern werden durch das Aussehen ersetzt, beschreibe es also nicht selbst. Es ist lang: Nenne jeden Namen zuerst dort, wo eine lange Wortgruppe gut zu lesen ist, und schreibe "the hands of [Mira]", nie "[Mira]'s hands". Schreibe außerhalb der gesprochenen Sätze nie einen Namen ohne Klammern.
                - Sage auch, was in lookNotes steht, in Worten, die in den Satz passen.
                - {{style}}""");
    }

    @Override
    public String task(ClipTask task) {
        return switch (task) {
            case REWRITE -> "Schreibe den Clip neu, wie die Anweisung es sagt. Behalte, was sie nicht betrifft. Antworte mit einem Clip.";
            case PROMPT -> "Der Autor hat die Felder des Clips geändert. Schreibe einen neuen Prompt, der genau diese Felder zeigt, und lass die Felder, wie sie sind. Antworte mit einem Clip.";
            case SPLIT -> "Teile den Clip in zwei, die zusammen dasselbe zeigen, jeder mit eigener Länge. Der zweite setzt den ersten fort, außer ein Schnitt ist besser. Antworte mit zwei Clips.";
            case MERGE -> "Fasse den Clip mit dem direkt folgenden zu einem einzigen zusammen, der das Wichtige von beiden zeigt. Antworte mit einem Clip.";
            case INSERT -> "Schreibe einen neuen Clip, der direkt nach dem markierten und vor dem nächsten kommt. Antworte nur mit dem neuen Clip.";
        };
    }

    @Override
    public String style(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> "Stil: zwei bis fünf schlichte Sätze: die Einstellung, wer und wo, die Handlung, die Kamera, das Licht.";
            case LTX2 -> "Stil: ein fließender Absatz von vier bis acht Sätzen im Präsens, in der Reihenfolge des Geschehens. Nenne zuerst die Einstellung, dann die Szene, die Handlung, die Kamera und das Licht. Beschreibe die Geräusche und setze gesprochene Sätze in Anführungszeichen, mit der Stimme, die sie sagt.";
            case WAN22 -> "Stil: 80 bis 120 Wörter: das Motiv, die Szene, die Bewegung, die Kamera, das Licht, die Bildwirkung. Das Modell erzeugt keinen Ton, lass also Sprache und Geräusche weg; eine sprechende Figur bewegt die Lippen.";
            case CUSTOM -> "Stil: schlichte beschreibende Sätze: die Einstellung, wer und wo, die Handlung, die Kamera, das Licht, der Ton.";
        };
    }
}
