package com.github.enerccio.marginalia.extensions.formsofaddress.commands;

import com.github.enerccio.llm.commons.domain.traits.Command;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The command has a form for every way a macro calls it: the number of the arguments picks the form.
 */
class AddressCommandsTest {

    @Test
    void aMacroMayNameTheCharactersOrLeaveThemOut() {
        List<Command> forms = Arrays.stream(AddressCommands.class.getDeclaredMethods())
                .map(method -> method.getAnnotation(Command.class)).filter(Objects::nonNull).toList();
        assertEquals(List.of(0, 1), forms.stream().map(form -> form.signature().value().length).sorted().toList());
        assertTrue(forms.stream().allMatch(form -> form.commandName().equals(AddressCommands.FORMS_OF_ADDRESS)
                && form.availableInMacros() && form.readOnly()));
    }
}
