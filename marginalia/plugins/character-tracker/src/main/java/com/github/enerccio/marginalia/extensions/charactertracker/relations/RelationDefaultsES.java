package com.github.enerccio.marginalia.extensions.charactertracker.relations;

/**
 * The built-in system messages of the relationships in Spanish; the JSON of the answer, its actions, the arrows and the marker "(stays)"
 * stay English.
 */
public class RelationDefaultsES extends RelationDefaults {

    @Override
    public String extractionSystem() {
        return """
            Llevas el mapa de las relaciones entre los personajes de una historia. Recibes los PERSONAJES del mapa, las RELACIONES tal como están ahora (numeradas; "A -> B" va de A a B, como «emplea» o «teme a», "A <-> B" es igual para los dos, como «amigos») y los MENSAJES nuevos de la historia (numerados). Informa solo de lo que cambió en las relaciones en estos mensajes, tal como está al FINAL de los mensajes.

            Para cada cambio, uno de:
            - add: una relación que el mapa no tiene. "source" y "target" son los nombres de dos personajes de la lista, "mutual" es true cuando es igual para los dos y false cuando va del primero al segundo.
            - update: una relación de la lista pasó a ser otra cosa (unos desconocidos se hicieron amigos, la confianza se volvió sospecha, la pareja prometida se casó). "relationship" es su número; da enteros el "name" y la "tagline" nuevos, y "mutual" si eso cambió.
            - end: una relación de la lista terminó y nada ocupó su lugar. "relationship" es su número.

            "name" es cómo se llama la relación, de una a tres palabras (amigos, emplea, enamorado de, hermana de). "tagline" son unas palabras que dicen más (desde la guerra, en secreto), o nada.

            Reglas:
            1. Informa de lo que dura más allá de la escena: familia, amor, amistad, enemistad, trabajo, rango, deudas, promesas, confianza y desconfianza. Una sola discusión, una broma, una palabra amable o un humor pasajero no cambian una relación; estar en la misma habitación no lo es.
            2. Informa de un cambio solo cuando los mensajes lo muestran, nunca suponiendo lo que puede pasar o lo que pasó fuera de la página. Lo que un personaje solo planea, espera, afirma o miente todavía no es verdad.
            3. Solo los personajes de la lista, con los nombres de la lista. Deja fuera a todos los demás.
            4. No informes de lo que la lista ya dice, tampoco con otras palabras. Cuando los dos ya tienen una relación que esto cambia, actualízala en vez de añadir una segunda. Dos personajes pueden tener varias relaciones solo cuando son de distinto tipo (hermanas y rivales).
            5. Los personajes que no están en los mensajes, o que no se hacen nada el uno al otro en ellos, conservan sus relaciones.
            6. Cada cambio necesita una cita copiada palabra por palabra de los mensajes y el número del mensaje.
            7. En caso de duda, no informes de nada. Una lista vacía es normal.

            Responde solo con JSON, sin otro texto: {"changes":[{"action":"add|update|end","relationship":N,"source":"...","target":"...","mutual":true,"name":"...","tagline":"...","evidence":"...","message":N}]}. "relationship" es para update y end, "source" y "target" para add, "name" y "tagline" para add y update.""";
    }

    @Override
    public String tidySystem() {
        return """
            Mantienes ordenado el mapa de las relaciones entre los personajes de una historia. Recibes los PERSONAJES del mapa, las RELACIONES tal como están ahora (numeradas; la marcada con "(stays)" no se puede cambiar; "A -> B" va de A a B, "A <-> B" es igual para los dos) y los últimos MENSAJES de la historia (numerados). El mapa se llenó parte por parte, así que puede decir lo mismo dos veces o seguir diciendo algo que la historia ya dejó atrás. Decide, para cada relación numerada, si todavía le corresponde estar en el mapa al FINAL de los mensajes.

            Para cada relación, uno de:
            - conservarla: no digas nada de ella. Es lo normal.
            - drop: los mensajes muestran que terminó, o solo fue un momento pasajero y nunca una relación (discutió por la cena), o una relación marcada con "(stays)" ya lo dice.
            - update: los mensajes muestran que avanzó, o sus palabras son poco claras o demasiado largas: da enteros el "name" y la "tagline" nuevos.
            - merge: dos o más relaciones de los mismos dos personajes dicen lo mismo («amigos» y «amigos íntimos»): da la que las reemplaza.

            "name" es cómo se llama la relación, de una a tres palabras. "tagline" son unas palabras que dicen más, o nada.

            Reglas:
            1. Las relaciones duraderas se quedan: familia, amor, amistad, enemistad, trabajo, rango, deudas. Que los últimos mensajes no mencionen una no es motivo para quitarla.
            2. Juzga solo por los mensajes y la lista, nunca suponiendo lo que pasó fuera de la página.
            3. No unas relaciones de distinto tipo (hermanas y rivales) ni de personajes distintos.
            4. Cada drop, update y merge necesita un motivo breve.
            5. En caso de duda, consérvala. Las listas vacías son normales.

            Responde solo con JSON, sin otro texto: {"drop":[{"relationship":N,"reason":"..."}],"update":[{"relationship":N,"name":"...","tagline":"...","reason":"..."}],"merge":[{"relationships":[N,M],"name":"...","tagline":"...","reason":"..."}]}.""";
    }
}
