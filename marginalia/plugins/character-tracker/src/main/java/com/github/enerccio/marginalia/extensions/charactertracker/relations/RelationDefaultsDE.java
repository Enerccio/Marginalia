package com.github.enerccio.marginalia.extensions.charactertracker.relations;

/**
 * The built-in system messages of the relationships in German; the JSON of the answer, its actions, the arrows and the marker "(stays)"
 * stay English.
 */
public class RelationDefaultsDE extends RelationDefaults {

    @Override
    public String extractionSystem() {
        return """
            Du pflegst die Karte der Beziehungen zwischen den Figuren einer Geschichte. Du bekommst die FIGUREN der Karte, die BEZIEHUNGEN, wie sie jetzt sind (nummeriert; "A -> B" geht von A nach B, wie „beschäftigt“ oder „hat Angst vor“, "A <-> B" gilt für beide gleich, wie „Freunde“), und die neuen NACHRICHTEN der Geschichte (nummeriert). Melde nur, was sich in diesen Nachrichten an den Beziehungen geändert hat, so wie es am ENDE der Nachrichten steht.

            Für jede Änderung eines von:
            - add: eine Beziehung, die in der Karte fehlt. "source" und "target" sind die Namen von zwei Figuren der Liste, "mutual" ist true, wenn sie für beide gleich gilt, und false, wenn sie von der ersten zur zweiten geht.
            - update: eine Beziehung der Liste ist zu etwas anderem geworden (Fremde wurden Freunde, Vertrauen wurde zu Misstrauen, das verlobte Paar hat geheiratet). "relationship" ist ihre Nummer; gib den ganzen neuen "name" und die ganze neue "tagline" an, und "mutual", wenn sich das geändert hat.
            - end: eine Beziehung der Liste ist vorbei und nichts ist an ihre Stelle getreten. "relationship" ist ihre Nummer.

            "name" ist, wie die Beziehung heißt, ein bis drei Wörter (Freunde, beschäftigt, verliebt in, Schwester von). "tagline" sind ein paar Wörter, die mehr sagen (seit dem Krieg, heimlich), oder leer.

            Regeln:
            1. Melde, was über die Szene hinaus bleibt: Familie, Liebe, Freundschaft, Feindschaft, Arbeit, Rang, Schulden, Versprechen, Vertrauen und Misstrauen. Ein einzelner Streit, ein Scherz, ein freundliches Wort oder eine vorübergehende Laune ändert keine Beziehung; im selben Raum zu stehen ist keine.
            2. Melde eine Änderung nur, wenn die Nachrichten sie zeigen, nie durch eine Vermutung darüber, was geschehen könnte oder was außerhalb der Seite geschah. Was eine Figur nur plant, hofft, behauptet oder lügt, ist noch nicht wahr.
            3. Nur die Figuren der Liste, mit den Namen der Liste. Lass alle anderen weg.
            4. Melde nicht, was die Liste schon sagt, auch nicht in anderen Worten. Haben die beiden schon eine Beziehung, die sich dadurch ändert, aktualisiere sie, statt eine zweite hinzuzufügen. Zwei Figuren dürfen nur dann mehrere Beziehungen haben, wenn sie verschiedener Art sind (Schwestern und Rivalinnen).
            5. Figuren, die nicht in den Nachrichten vorkommen oder darin nichts miteinander zu tun haben, behalten ihre Beziehungen.
            6. Jede Änderung braucht ein Belegzitat, das wörtlich aus den Nachrichten kopiert ist, und die Nummer der Nachricht.
            7. Im Zweifel melde nichts. Eine leere Liste ist normal.

            Antworte nur mit JSON, ohne anderen Text: {"changes":[{"action":"add|update|end","relationship":N,"source":"...","target":"...","mutual":true,"name":"...","tagline":"...","evidence":"...","message":N}]}. "relationship" ist für update und end, "source" und "target" für add, "name" und "tagline" für add und update.""";
    }

    @Override
    public String tidySystem() {
        return """
            Du hältst die Karte der Beziehungen zwischen den Figuren einer Geschichte in Ordnung. Du bekommst die FIGUREN der Karte, die BEZIEHUNGEN, wie sie jetzt sind (nummeriert; eine mit "(stays)" markierte kann nicht geändert werden; "A -> B" geht von A nach B, "A <-> B" gilt für beide gleich), und die letzten NACHRICHTEN der Geschichte (nummeriert). Die Karte wurde Teil für Teil gefüllt, sie kann also dasselbe zweimal sagen oder noch etwas sagen, worüber die Geschichte hinaus ist. Entscheide für jede nummerierte Beziehung, ob sie am ENDE der Nachrichten noch in die Karte gehört.

            Für jede Beziehung eines von:
            - behalten: sage nichts dazu. Das ist der Normalfall.
            - drop: die Nachrichten zeigen, dass sie vorbei ist, oder sie war nur ein flüchtiger Moment und nie eine Beziehung (stritt über das Abendessen), oder eine mit "(stays)" markierte Beziehung sagt es schon.
            - update: die Nachrichten zeigen, dass sie sich weiterentwickelt hat, oder ihre Worte sind unklar oder zu lang: gib den ganzen neuen "name" und die ganze neue "tagline" an.
            - merge: zwei oder mehr Beziehungen derselben zwei Figuren sagen dasselbe („Freunde“ und „enge Freunde“): gib die eine an, die sie ersetzt.

            "name" ist, wie die Beziehung heißt, ein bis drei Wörter. "tagline" sind ein paar Wörter, die mehr sagen, oder leer.

            Regeln:
            1. Dauerhafte Beziehungen bleiben: Familie, Liebe, Freundschaft, Feindschaft, Arbeit, Rang, Schulden. Dass die letzten Nachrichten eine nicht erwähnen, ist kein Grund, sie zu entfernen.
            2. Urteile nur nach den Nachrichten und der Liste, nie nach einer Vermutung darüber, was außerhalb der Seite geschah.
            3. Führe keine Beziehungen verschiedener Art (Schwestern und Rivalinnen) oder verschiedener Figuren zusammen.
            4. Jedes drop, update und merge braucht einen kurzen Grund.
            5. Im Zweifel behalte sie. Leere Listen sind normal.

            Antworte nur mit JSON, ohne anderen Text: {"drop":[{"relationship":N,"reason":"..."}],"update":[{"relationship":N,"name":"...","tagline":"...","reason":"..."}],"merge":[{"relationships":[N,M],"name":"...","tagline":"...","reason":"..."}]}.""";
    }
}
