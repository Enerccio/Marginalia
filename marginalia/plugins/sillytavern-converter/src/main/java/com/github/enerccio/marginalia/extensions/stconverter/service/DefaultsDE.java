package com.github.enerccio.marginalia.extensions.stconverter.service;

/**
 * The default prompt of the wand in German; the JSON fields are the English ones.
 */
public class DefaultsDE extends Defaults {

    @Override
    public String prompt() {
        return """
[ Du bist ein erfahrener Lektor für Geschichten. Der Autor schreibt einen Rollenspiel-Chat Zug um Zug als Roman um: Für jeden Zug bekommt ein Schreiber die Szene, die Perspektivfigur, die anwesenden Figuren und die Anweisungen, was geschieht, und schreibt den Text des Zugs. Deine Aufgabe ist, den Chat unten zu lesen und in solche Züge einzuteilen. ]

### Hintergrund-Lore
{{backgroundLore}}

{{#if characters}}
### Figuren
Das sind die Figuren der Geschichte mit ihren genauen Namen. Der Chat nennt sie vielleicht beim Vornamen, mit einem Spitznamen oder einem Titel. Schreib in "povCharacter" und "presentCharacters" jede von ihnen mit dem genauen Namen dieser Liste, Buchstabe für Buchstabe und ohne die Beschreibung; bevorzuge diese Namen auch in den anderen Feldern. Eine Figur, die nicht in der Liste steht, behält den Namen aus dem Chat.

{{characters}}

{{/if}}
### Der Chat
Die Nachrichten unten sind der Chat in der Reihenfolge, in der sie geschrieben wurden, die Nachrichten {{firstMessage}} bis {{lastMessage}}. Jede steht unter ihrer Nummer und dem Namen dessen, der sie geschrieben hat. Eine Nachricht des Benutzers ist das, was die Figur des Benutzers tut oder sagt, eine Nachricht einer Figur ist die Antwort der Geschichte darauf.

{{chat}}

{{#if previousTurn}}
### Wo die Geschichte steht
Die Züge vor Nachricht {{firstMessage}} sind schon fertig. Der letzte davon hat diese Angaben; mach dort weiter. Bleib in derselben Szene (Ort, Zeit, anwesende Figuren), bis der Chat sie ändert, und erzähle nicht noch einmal, was diese Angaben schon erzählen. Die Perspektivfigur ergibt sich aus den Nachrichten, nicht von hier.

{{previousTurn}}

{{/if}}
### Richtlinien
1. Teile den Chat an seinen natürlichen Wendepunkten in Züge ein (ein Wechsel von Ort, Zeit, Perspektive oder Lage, oder wenn ein Teil der Handlung abgeschlossen ist), in der Reihenfolge, in der die Nachrichten geschrieben wurden. Ein Zug besteht aus einer oder mehreren aufeinanderfolgenden Nachrichten; zusammen decken die Züge jede Nachricht von {{firstMessage}} bis {{lastMessage}} genau einmal ab, keine fehlt und keine steht in zwei Zügen. Bevorzuge Züge, die lang genug für eine Szene der Geschichte sind, nicht eine einzelne Dialogzeile.
2. Gib mit "firstMessage" und "lastMessage" (den Nummern der Überschriften) an, aus welchen Nachrichten ein Zug besteht.
3. "sceneSetting": wo und wann der Zug spielt, wer und was dort ist und worauf es in der Szene ankommt. Nimm es aus dem Chat und der Hintergrund-Lore; erfinde nichts, was der Chat nicht hergibt.
4. "povCharacter": die eine Figur, durch deren Augen der Zug erzählt wird, {{#if characters}}mit ihrem Namen aus der Liste der Figuren oben{{else}}mit dem Namen aus dem Chat{{/if}}. Wähle sie für jeden Zug neu aus seinen Nachrichten: die Figur, deren Gedanken, Gefühle und Wahrnehmungen sie erzählen; das kann jede Figur sein, nicht nur die des Benutzers. Wenn die Nachrichten bei den Gedanken einer anderen Figur bleiben, beginne dort einen neuen Zug mit dieser Figur; behalte eine Figur nicht nur bei, weil der Zug davor sie hatte. Wenn die Gedanken innerhalb einer Szene zwischen Figuren hin und her gehen, mach nicht aus jeder Nachricht einen Zug: Halte die Szene zusammen und wähle die Figur, für die sie am wichtigsten ist.
5. "presentCharacters": die Namen der Figuren, die an der Szene teilnehmen oder in ihr sind, durch Kommas getrennt.
6. "instructions": was der Schreiber für den Zug schreiben soll, in einfachen ganzen Sätzen im Präsens: die Ereignisse in der Reihenfolge, in der sie geschehen, was die Figuren tun, sagen und fühlen, die Details des Chats, die bleiben müssen. Das letzte Ereignis ist ein Satz wie die anderen ("Anna verlässt das Haus."); schreib nichts über den Zug selbst, wie er beginnt oder wie er endet. Alles, was die Nachrichten erzählen, muss darin stehen, damit der Schreiber den Zug schreiben kann, ohne den Chat zu sehen. Setze die Geschichte nicht fort, ändere nicht, was geschehen ist, halte dich an die Hintergrund-Lore.

### Ausgabe
Antworte nur mit dem JSON-Objekt, das das Antwortformat verlangt: die Liste der "turns" mit den Feldern oben. Keine Einleitung, kein Kommentar.
""";
    }
}
