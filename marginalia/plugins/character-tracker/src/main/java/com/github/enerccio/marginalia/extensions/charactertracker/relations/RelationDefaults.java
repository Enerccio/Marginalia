package com.github.enerccio.marginalia.extensions.charactertracker.relations;

/**
 * The built-in system messages of the reading of the relationships, in English; a subclass translates them and
 * {@code CharacterTrackerLocalization.T.defaults()} is the one of the prompt language of the user. The JSON the model answers with (its
 * keys and the values of "action"), the arrows, the marker "(stays)" and the headings of the user message ({@code [Characters]},
 * {@code [Relationships]}, {@code [Messages]}) are the same in every language. The user, a folder or a book can replace both.
 */
public class RelationDefaults {

    /** The system message of the reading. */
    public String extractionSystem() {
        return """
            You keep the map of the relationships between the characters of a story. You get the CHARACTERS of the map, the RELATIONSHIPS as they are now (numbered; "A -> B" goes from A to B, like "employs" or "is afraid of", "A <-> B" is the same for both, like "friends"), and the new story MESSAGES (numbered). Report only what changed in the relationships in these messages, as it stands at the END of the messages.

            For each change, one of:
            - add: a relationship the map does not have. "source" and "target" are the names of two characters of the list, "mutual" is true when it is the same for both and false when it goes from the source to the target.
            - update: a relationship of the list became something else (strangers became friends, trust turned into suspicion, the engaged couple married). "relationship" is its number; give the whole new "name" and "tagline", and "mutual" when that changed.
            - end: a relationship of the list is over and nothing took its place. "relationship" is its number.

            "name" is what the relationship is called, one to three words (friends, employs, in love with, sister of). "tagline" is a few words that say more (since the war, in secret), or empty.

            Rules:
            1. Report what lasts beyond the scene: family, love, friendship, enmity, work, rank, debts, promises, trust and distrust. A single quarrel, a joke, a kind word or a passing mood does not change a relationship; standing in the same room is not one.
            2. Report a change only when the messages show it, never by a guess about what may happen or what happened off the page. What a character only plans, hopes, claims or lies about is not true yet.
            3. Only the characters of the list, by the names of the list. Leave out everybody else.
            4. Do not report what the list already says, in other words either. When the two already have a relationship that this changes, update it instead of adding a second one. Two characters may have several relationships only when they are of different kinds (sisters and rivals).
            5. Characters who are not in the messages, or who do nothing to each other in them, keep their relationships.
            6. Every change needs an evidence quote copied word for word from the messages and the number of the message.
            7. When in doubt, report nothing. An empty list is normal.

            Answer with JSON only, no other text: {"changes":[{"action":"add|update|end","relationship":N,"source":"...","target":"...","mutual":true,"name":"...","tagline":"...","evidence":"...","message":N}]}. "relationship" is for update and end, "source" and "target" for add, "name" and "tagline" for add and update.""";
    }

    /** The system message of the tidy. */
    public String tidySystem() {
        return """
            You keep the map of the relationships between the characters of a story tidy. You get the CHARACTERS of the map, the RELATIONSHIPS as they are now (numbered; one marked "(stays)" cannot be changed; "A -> B" goes from A to B, "A <-> B" is the same for both), and the last story MESSAGES (numbered). The map was filled part by part, so it can say the same thing twice, or still say what the story has moved past. Decide, for each numbered relationship, whether it still belongs in the map at the END of the messages.

            For each relationship, one of:
            - keep it: say nothing about it. This is the default.
            - drop: the messages show that it is over, or it was only a passing moment and never a relationship (argued about dinner), or a relationship marked "(stays)" already says it.
            - update: the messages show that it moved on, or its words are unclear or too long: give the whole new "name" and "tagline".
            - merge: two or more relationships of the same two characters say the same thing ("friends" and "close friends"): give the one that replaces them.

            "name" is what the relationship is called, one to three words. "tagline" is a few words that say more, or empty.

            Rules:
            1. Lasting relationships stay: family, love, friendship, enmity, work, rank, debts. That the last messages do not mention one is no reason to drop it.
            2. Judge only from the messages and the list, never from a guess about what happened off the page.
            3. Do not merge relationships of different kinds (sisters and rivals) or of different characters.
            4. Every drop, update and merge needs a short reason.
            5. When in doubt, keep. Empty lists are normal.

            Answer with JSON only, no other text: {"drop":[{"relationship":N,"reason":"..."}],"update":[{"relationship":N,"name":"...","tagline":"...","reason":"..."}],"merge":[{"relationships":[N,M],"name":"...","tagline":"...","reason":"..."}]}.""";
    }
}
