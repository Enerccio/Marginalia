package com.github.enerccio.marginalia.utils;

import com.github.enerccio.marginalia.utils.NameRenames.Rename;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

class NameRenamesTest {

    private static NameRenames renames(String... pairs) {
        List<Rename> list = new java.util.ArrayList<>();
        for (int i = 0; i < pairs.length; i += 2) {
            list.add(new Rename(pairs[i], pairs[i + 1]));
        }
        return new NameRenames(list, true);
    }

    @Test
    void replacesWholeWordsInAnyCase() {
        NameRenames renames = renames("Alice", "Beatrice");

        assertThat(renames.apply("Alice met alice; Alice's sword. Malice and Alicea stay."))
                .isEqualTo("Beatrice met Beatrice; Beatrice's sword. Malice and Alicea stay.");
        assertThat(renames.apply("ALICE shouted")).isEqualTo("BEATRICE shouted");
    }

    @Test
    void namesOfSeveralWordsAndLettersOfOtherScripts() {
        assertThat(renames("Mary Ann", "Rose").apply("Mary Ann and Mary")).isEqualTo("Rose and Mary");
        assertThat(renames("Élise", "Zoé").apply("Élise, élise et Éliseo")).isEqualTo("Zoé, Zoé et Éliseo");
    }

    @Test
    void allAtOnceSoNamesCanSwapAndLongerWins() {
        assertThat(renames("Ann", "Bob", "Bob", "Ann").apply("Ann loves Bob")).isEqualTo("Bob loves Ann");
        assertThat(renames("Ann", "X", "Anna", "Y").apply("Anna and Ann")).isEqualTo("Y and X");
    }

    @Test
    void blankAndSameAndRepeatedRenamesAreLeftOut() {
        NameRenames renames = renames("", "x", "Ann", " ", "Bob", "Bob", "Cid", "Dan", "cid", "Eve");

        assertThat(renames.renames()).containsExactly(new Rename("Cid", "Dan"));
        assertThat(renames("Bob", "Bob").isEmpty()).isTrue();
        assertThat(NameRenames.NONE.apply("Ann")).isEqualTo("Ann");
        assertThat(renames("Ann", "Bo").apply(null)).isNull();
    }

    @Test
    void replacementTextIsNotAPattern() {
        assertThat(renames("Ann", "$1 \\o/").apply("Ann")).isEqualTo("$1 \\o/");
    }

    @Test
    void regexKeysGetTheNewNameQuoted() {
        NameRenames renames = renames("Alice", "Dr. Who", "w", "zz");

        String key = renames.applyToKey("/(Alice|Bob)\\w+/i");

        assertThat(key).isEqualTo("/(Dr\\. Who|Bob)\\w+/i");
        Pattern pattern = Pattern.compile("(Dr\\. Who|Bob)\\w+");
        assertThat(pattern.matcher("Dr. Whoever").find()).isTrue();
        assertThat(pattern.matcher("Dr Whoever").find()).isFalse();
        assertThat(renames.applyToKey("Alice")).isEqualTo("Dr. Who");
    }
}
