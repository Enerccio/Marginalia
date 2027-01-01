package com.github.enerccio.marginalia.extensions.stconverter.service;

/**
 * The default prompt of the wand. The variables are {@code backgroundLore}, {@code characters} (may be empty), {@code chat},
 * {@code firstMessage}, {@code lastMessage} and {@code previousTurn} (empty when no turn before the range is known).
 */
public class Defaults {


    public String prompt() {
        return """
[ You are an experienced story editor. The author is rewriting a roleplay chat as a novel, one turn at a time: for every turn a writer is given the scene setting, the point of view character, the characters who are present and the instructions of what happens, and writes the text of the turn. Your task is to read the chat below and divide it into such turns. ]

### Background lore
{{backgroundLore}}

{{#if characters}}
### Characters
These are the characters of the story with their exact names. The chat may call them by a first name, a nickname or a title. In "povCharacter" and "presentCharacters" write every one of them with the exact name of this list, letter for letter and without the description; also prefer these names in the other fields. A character who is not in the list keeps the name used in the chat.

{{characters}}

{{/if}}
### The chat
The messages below are the chat in the order they were written, messages {{firstMessage}} to {{lastMessage}}. Each is under its number and the name of the one who wrote it. A message of the user is what the user's character does or says, a message of a character is the answer of the story to it.

{{chat}}

{{#if previousTurn}}
### Where the story stands
The turns before message {{firstMessage}} are already done. The last of them has these details; continue from them. Stay in the same scene (place, time, characters present) until the chat changes it, and do not tell again what these details already tell. The point of view character comes from the messages, not from here.

{{previousTurn}}

{{/if}}
### Guidelines
1. Divide the chat into turns at its natural turning points (a change of place, time, point of view or situation, or when a part of the action is finished), in the order the messages were written. A turn is made of one or more messages that follow each other; the turns together cover every message from {{firstMessage}} to {{lastMessage}} exactly once, with nothing left out and nothing in two turns. Prefer turns that are long enough to be a scene of the story, not a single line of dialogue.
2. Say which messages a turn is made from with "firstMessage" and "lastMessage" (the numbers of the headings).
3. "sceneSetting": where and when the turn happens, who and what is there and what matters about the scene. Take it from the chat and the background lore; do not invent anything the chat does not support.
4. "povCharacter": the one character through whose eyes the turn is told, {{#if characters}}by its name in the list of characters above{{else}}by the name used in the chat{{/if}}. Choose it anew for every turn from its messages: the character whose thoughts, feelings and perceptions they tell, which can be any character, not only the one of the user. When the messages stay with the thoughts of another character, begin a new turn there with that character; do not keep a character only because the turn before had it. When the thoughts go back and forth between characters inside one scene, do not make a turn of every message: keep the scene together and choose the character it matters to most.
5. "presentCharacters": the names of the characters who take part in or are in the scene, separated by commas.
6. "instructions": what the writer should write for the turn, in plain full sentences in the present tense: the events in the order they happen, what the characters do, say and feel, the details of the chat that must stay. The last event is one more sentence like the others ("Anna leaves the house."); do not write about the turn itself, how it begins or how it ends. Everything the messages tell must be in it, so that the writer can write the turn without seeing the chat. Do not continue the story, do not change what happened, respect the background lore.

### Output
Answer only with the JSON object requested by the response format: the list of "turns" with the fields above. No introduction, no commentary.
""";
    }
}
