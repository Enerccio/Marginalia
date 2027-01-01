package com.github.enerccio.marginalia.extensions.formsofaddress.model;

import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData.Person;
import com.github.enerccio.marginalia.extensions.storytracker.scene.PresentCharacters;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * The forms of address as the model reads them: one line for every filled pair.
 */
public final class AddressText {

    private static final String HEADER = """
            # Forms of address
            What the characters call each other when they speak to each other. Each line is: speaker -> the person spoken to: the form of address. \
            Where a line gives several forms, the speaker uses the one that fits the moment. Keep to these forms.
            """;

    private AddressText() {
    }

    /** The forms between all the characters, empty when none is filled in. */
    public static String build(AddressData data) {
        return lines(data, data.getPeople());
    }

    /**
     * The forms between the characters of a list, empty when it names fewer than two of them or none of their forms is
     * filled in.
     *
     * @param characters the names as free text, such as the present characters of a turn; empty = all characters
     */
    public static String build(AddressData data, String characters) {
        if (StringUtils.isBlank(characters)) {
            return build(data);
        }
        Set<String> present = PresentCharacters.normalizedNames(characters, null);
        return lines(data, data.getPeople().stream().filter(person -> isNamed(person, present)).toList());
    }

    private static String lines(AddressData data, List<Person> people) {
        StringBuilder lines = new StringBuilder();
        for (Person speaker : people) {
            for (Person addressed : people) {
                String form = data.getForm(speaker.id(), addressed.id());
                if (!form.isEmpty()) {
                    lines.append("- ").append(speaker.name()).append(" -> ").append(addressed.name()).append(": ").append(form).append('\n');
                }
            }
        }
        return lines.isEmpty() ? "" : HEADER + lines.toString().strip();
    }

    /** A part of the name is enough ("Rin" for "Rin Kobayashi"), and so is a longer one ("Captain Rin Kobayashi"). */
    private static boolean isNamed(Person person, Set<String> present) {
        List<String> words = words(PresentCharacters.normalize(person.name()));
        return present.stream().map(AddressText::words).anyMatch(other -> words.containsAll(other) || other.containsAll(words));
    }

    private static List<String> words(String name) {
        return Arrays.asList(name.split(" "));
    }
}
