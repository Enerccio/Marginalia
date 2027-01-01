package com.github.enerccio.marginalia.extensions.formsofaddress.commands;

import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.domain.service.impl.commands.manuscript.read.ManuscriptReadSupport;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressText;
import com.github.enerccio.marginalia.extensions.formsofaddress.service.AddressService;

/**
 * The forms of address as the command {@code forms-of-address}, for the {@code {{command::forms-of-address}}} macro and for
 * agents. It answers whether or not <i>Insert into prompt</i> is switched on.
 */
public class AddressCommands extends ManuscriptReadSupport {

    public static final String FORMS_OF_ADDRESS = "forms-of-address";

    private static final String HUMAN_NAME = "Forms of address";
    private static final String RESULT = "Text: the forms of address; empty when none is filled in";
    private static final String TEXT = "What the characters of the book call each other, as plain text, one line for every pair. Also for the "
            + "{{command::forms-of-address}} macro of a template; with characters only the pairs among them, for example "
            + "{{command::forms-of-address::{{presentCharacters}}}}. Reads only.";

    private final AddressService service;

    public AddressCommands(AddressService service) {
        this.service = service;
    }

    // two forms of one command: a macro and the command line find a form by the number of its arguments

    @Command(commandName = FORMS_OF_ADDRESS, humanNameText = HUMAN_NAME, dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            availableInMacros = true, descriptionText = TEXT, signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT))
    public void allForms(CommandContext context) throws Exception {
        giveForms(context, null);
    }

    @Command(commandName = FORMS_OF_ADDRESS, humanNameText = HUMAN_NAME, dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            availableInMacros = true, descriptionText = TEXT,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "characters", type = String.class, optional = true,
                            descriptionText = "The names of the characters, separated by commas; all characters when it is left out")}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT))
    public void formsOfCharacters(CommandContext context) throws Exception {
        giveForms(context, context.get("characters", String.class));
    }

    private void giveForms(CommandContext context, String characters) throws Exception {
        Book book = new Book(context);
        context.setReturn(AddressText.build(service.load(book.manuscript), characters));
    }
}
