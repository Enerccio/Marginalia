package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;

/** The built-in prompts, Spanish. */
public class StoryboardDefaultsES extends StoryboardDefaults {

    @Override
    public String scriptPrompt() {
        return blocks("""
                Eres guionista. Adapta las partes indicadas del bloque %1$s al guion de una sola escena de película.

                - Sigue el bloque %2$s, si lo hay: dice lo que el autor quiere ver. Si nombra un pasaje, el guion empieza y termina con él; omite todo lo anterior y lo posterior, aunque las partes contengan más.
                - Mantén los hechos en el orden de la historia y no añadas ninguno. Convierte los pensamientos y la narración en lo que ve una cámara y oye un micrófono.
                - Escribe cada momento por extenso, de tres a cinco frases aunque sea breve: quién hace qué y cómo; dónde están y qué hay a su alrededor; postura, manos, cara; qué se mueve, se rompe o cambia, y cómo termina el momento. Usa los detalles concretos de la historia. Quien lea solo el guion debe poder imaginarlo.
                - Un momento contiene una sola acción o una frase corta y lleva su duración entre corchetes, de 0.5 a 5 segundos: lo que dura en pantalla. Una mirada o un golpe es breve; un movimiento lento o una frase hablada, más largo (unas dos palabras por segundo). Las frases describen este momento con más detalle, no añaden acciones: despertar, incorporarse y mirar alrededor son tres momentos. Escribe tantos momentos como necesite la escena.
                - Toma el aspecto de los personajes y lugares del bloque %3$s y de la historia.

                Escribe exactamente esta estructura, en Markdown, y nada antes ni después:

                ## Escenario
                Dónde y cuándo, la luz, el ambiente.

                ## Presentes
                - Nombre: lo que lleva puesto y consigo en esta escena

                ## Momentos
                1. [3.5 s] Lo que ocurre, en presente, en tres a cinco frases completas sobre esta única acción: cómo se hace; la postura, las manos y la cara; lo que hay alrededor y cómo se mueve; cómo termina. La acción siguiente es el momento siguiente.
                   - Nombre: "Lo que dice" (cómo)
                   - Sonido: lo que se oye""");
    }

    @Override
    public String castPrompt() {
        return blocks("""
                Enumera los personajes y lugares que se ven en el bloque %4$s y que aún no están en el bloque %5$s, cada uno con un aspecto fijo para un modelo de vídeo. Toma el aspecto del bloque %3$s, del guion y del bloque %1$s; donde no digan nada, elige algo sencillo que encaje.

                Para cada entrada:
                - name: como lo escribe el guion
                - kind: CHARACTER o PLACE
                - look: una frase de 15 a 25 palabras en {{language}} que pueda ir dentro de una oración, sin el nombre. Personaje: edad, complexión, piel, pelo, cara, ropa. Lugar: tipo de lugar, materiales, colores, qué hay en él. Solo lo que no cambia en ninguna escena: sin acción, ambiente ni luz, sin suciedad, humedad ni daños, nada que se sostenga, se ponga o se deje.
                - label: de 3 a 6 palabras en {{language}} que distingan la entrada de las demás, como "the woman in the red coat\"""");
    }

    @Override
    public String clipsPrompt() {
        return blocks("""
                Divide el bloque %4$s en los clips de un vídeo, en orden. Un clip muestra una acción con un movimiento de cámara como máximo y dura {{seconds}} segundos como máximo. Un momento suele ser un clip, con la duración que el guion da entre corchetes; usa varios solo si necesita un corte, y reparte la duración entre ellos. Cubre todos los momentos del guion.

                Si hay un bloque %6$s, el autor conserva esos clips tal como están: no escribas clips para lo que ya muestran.

                {{rules}}""");
    }

    @Override
    public String editPrompt() {
        return blocks("""
                Trabaja en un clip de un vídeo: el marcado con >>> en el bloque %7$s. Los demás están ahí para que el tuyo encaje entre ellos; no repitas lo que muestran.

                {{task}}

                Instrucción del autor: {{instruction}}

                {{rules}}""");
    }

    @Override
    public String clipRules() {
        return blocks("""
                Los campos de un clip:
                - title: unas pocas palabras
                - beat: el número del momento del guion al que pertenece
                - seconds: la duración, desde 0.5; la del momento, más larga solo si las frases habladas lo necesitan
                - shot: el tamaño y el ángulo del plano
                - camera: el único movimiento de cámara, o que no se mueve
                - action: lo que ocurre, en presente
                - light: la luz y el ambiente
                - characters, place: los nombres como están en el bloque %5$s
                - lookNotes: lo que en este clip difiere del aspecto del bloque %5$s, como suciedad, ropa mojada o un objeto en la mano; vacío si nada difiere, nunca el aspecto mismo
                - dialogue: las frases palabra por palabra, dos palabras por segundo como máximo; delivery es la voz y la forma de hablar, como "low and hoarse", nunca un nombre; reparte las frases más largas entre varios clips
                - sound: los demás sonidos
                - continues: true solo si la imagen sigue desde el último fotograma del clip anterior sin corte, en el mismo lugar y el mismo plano; false en cada plano nuevo
                - endState: quién está dónde, y cómo, al terminar el clip
                - prompt: el texto para el modelo de vídeo
                - negativePrompt: lo que no debe verse, o vacío

                El prompt:
                - Escríbelo en {{language}}; las frases habladas se quedan en su idioma.
                - El modelo de vídeo no sabe nada de la historia ni de los otros clips: di todo lo que se ve. No escribas nunca "como antes".
                - Escribe entre corchetes el nombre de cada personaje y lugar del bloque %5$s, como [Mira]. Los corchetes se sustituyen por el aspecto, así que no lo describas tú. Es largo: menciona cada nombre por primera vez donde una expresión larga se lea bien y escribe "the hands of [Mira]", nunca "[Mira]'s hands". Fuera de las frases habladas no escribas nunca un nombre sin corchetes.
                - Di también lo que dicen las lookNotes, con palabras que encajen en la frase.
                - {{style}}""");
    }

    @Override
    public String task(ClipTask task) {
        return switch (task) {
            case REWRITE -> "Escribe de nuevo el clip según la instrucción. Conserva lo que no toca. Responde con un clip.";
            case PROMPT -> "El autor cambió los campos del clip. Escribe un prompt nuevo que muestre exactamente esos campos y déjalos como están. Responde con un clip.";
            case SPLIT -> "Divide el clip en dos que muestren juntos lo mismo, cada uno con su duración. El segundo continúa el primero, salvo que sea mejor un corte. Responde con dos clips.";
            case MERGE -> "Une el clip con el que va justo después en uno solo que muestre lo importante de ambos. Responde con un clip.";
            case INSERT -> "Escribe un clip nuevo que vaya justo después del marcado y antes del siguiente. Responde solo con el clip nuevo.";
        };
    }

    @Override
    public String style(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> "Estilo: de dos a cinco frases sencillas: el plano, quién y dónde, la acción, la cámara, la luz.";
            case LTX2 -> "Estilo: un párrafo fluido de cuatro a ocho frases en presente, en el orden en que ocurre. Nombra primero el plano, luego la escena, la acción, la cámara y la luz. Describe los sonidos y pon las frases habladas entre comillas, con la voz que las dice.";
            case WAN22 -> "Estilo: de 80 a 120 palabras: el sujeto, la escena, el movimiento, la cámara, la luz, el aspecto de la imagen. El modelo no genera sonido, así que omite el habla y los sonidos; un personaje que habla mueve los labios.";
            case CUSTOM -> "Estilo: frases descriptivas sencillas: el plano, quién y dónde, la acción, la cámara, la luz, el sonido.";
        };
    }
}
