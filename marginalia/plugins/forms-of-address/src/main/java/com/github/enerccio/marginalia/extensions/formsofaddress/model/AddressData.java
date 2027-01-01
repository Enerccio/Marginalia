package com.github.enerccio.marginalia.extensions.formsofaddress.model;

import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.storytracker.scene.PresentCharacters;
import org.apache.commons.lang3.StringUtils;

import java.util.*;

/**
 * The forms of address of a book, stored in the book's attributes under {@link #KEY}: the characters and, for every pair
 * of them, what one calls the other. The pairs are kept by the ids of the characters, so a renamed character keeps them.
 */
public class AddressData {

    public static final String KEY = "com.github.enerccio.marginalia.extensions.formsofaddress";

    /** A character of the matrix. */
    public record Person(String id, String name) {
    }

    /** Whether the forms are inserted into the prompt by the plugin (the macro works either way). */
    private boolean enabled = true;
    /**
     * Number of prompt messages that follow the forms: 0 puts them after the current instructions (the very end of the
     * prompt), 1 right before them and so on.
     */
    private int depth = 1;
    private LLMRole role = LLMRole.SYSTEM;

    private List<Person> people = new ArrayList<>();
    /** Id of the speaker, id of the one spoken to, the forms as the author wrote them. */
    private Map<String, Map<String, String>> forms = new LinkedHashMap<>();

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int getDepth() {
        return Math.max(0, depth);
    }

    public void setDepth(int depth) {
        this.depth = Math.max(0, depth);
    }

    public LLMRole getRole() {
        return role != null ? role : LLMRole.SYSTEM;
    }

    public void setRole(LLMRole role) {
        this.role = role;
    }

    /** The characters in the order they were added. */
    public List<Person> getPeople() {
        return people != null ? Collections.unmodifiableList(people) : List.of();
    }

    public Person find(String id) {
        return getPeople().stream().filter(person -> person.id().equals(id)).findFirst().orElse(null);
    }

    /** Whether a character other than {@code exceptId} (may be {@code null}) has this name. */
    public boolean hasName(String name, String exceptId) {
        String normalized = PresentCharacters.normalize(name);
        return getPeople().stream().anyMatch(person -> !person.id().equals(exceptId)
                && PresentCharacters.normalize(person.name()).equals(normalized));
    }

    /**
     * Adds a character.
     *
     * @return false when the name is empty or there already is a character with it
     */
    public boolean add(String name) {
        if (PresentCharacters.normalize(name).isEmpty() || hasName(name, null)) {
            return false;
        }
        if (people == null) {
            people = new ArrayList<>();
        }
        people.add(new Person(UUID.randomUUID().toString(), StringUtils.normalizeSpace(name)));
        return true;
    }

    /**
     * Gives a character another name, the forms from and to it stay.
     *
     * @return false when the character is gone, the name is empty or another character has it
     */
    public boolean rename(String id, String name) {
        Person person = find(id);
        if (person == null || PresentCharacters.normalize(name).isEmpty() || hasName(name, id)) {
            return false;
        }
        people.set(people.indexOf(person), new Person(id, StringUtils.normalizeSpace(name)));
        return true;
    }

    /** Removes a character with the forms from and to it. */
    public void remove(String id) {
        if (people != null) {
            people.removeIf(person -> person.id().equals(id));
        }
        if (forms != null) {
            forms.remove(id);
            forms.values().forEach(row -> row.remove(id));
            forms.values().removeIf(Map::isEmpty);
        }
    }

    /** What the speaker calls the other one, empty when it is not filled in. */
    public String getForm(String speaker, String addressed) {
        Map<String, String> row = forms != null ? forms.get(speaker) : null;
        return row != null ? StringUtils.defaultString(row.get(addressed)) : "";
    }

    /** Sets what the speaker calls the other one; empty clears it. Ignored when one of them is gone. */
    public void setForm(String speaker, String addressed, String form) {
        if (find(speaker) == null || find(addressed) == null || speaker.equals(addressed)) {
            return;
        }
        if (forms == null) {
            forms = new LinkedHashMap<>();
        }
        String text = StringUtils.normalizeSpace(form);
        if (StringUtils.isEmpty(text)) {
            Map<String, String> row = forms.get(speaker);
            if (row != null) {
                row.remove(addressed);
                if (row.isEmpty()) {
                    forms.remove(speaker);
                }
            }
        } else {
            forms.computeIfAbsent(speaker, _ -> new LinkedHashMap<>()).put(addressed, text);
        }
    }

    /**
     * What to offer for a field of the column of a character: what the others call it already, then its name, and the
     * first and the last word of the name.
     */
    public List<String> suggestions(String addressed) {
        Set<String> result = new LinkedHashSet<>();
        for (Person speaker : getPeople()) {
            String form = getForm(speaker.id(), addressed);
            if (!form.isEmpty()) {
                result.add(form);
            }
        }
        Person person = find(addressed);
        if (person != null) {
            result.add(person.name());
            String[] words = person.name().split(" ");
            result.add(words[0]);
            result.add(words[words.length - 1]);
        }
        return List.copyOf(result);
    }
}
