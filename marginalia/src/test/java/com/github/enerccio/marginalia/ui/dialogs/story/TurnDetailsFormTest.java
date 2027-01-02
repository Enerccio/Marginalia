package com.github.enerccio.marginalia.ui.dialogs.story;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

/** What is put into the turn details from outside (the character picker of an extension) is saved with the part. */
class TurnDetailsFormTest extends MarginaliaTestBase {

    @Autowired
    private Localization loc;

    @Test
    void whatIsSetIsShownAndSavedOnTheLastPartOnly() throws Exception {
        login();
        ChatMessage message = new ChatMessage();
        message.setPovCharacter("Ana");
        AtomicBoolean last = new AtomicBoolean(true);
        AtomicInteger saves = new AtomicInteger();
        TurnDetailsForm form = new TurnDetailsForm(loc, message, () -> message, last::get, saves::incrementAndGet);

        form.setPovCharacter("Ben");
        form.setPresentCharacters("Ana, Ben");
        assertThat(message.getPovCharacter()).isEqualTo("Ben");
        assertThat(message.getPresentCharacters()).isEqualTo("Ana, Ben");
        assertThat(form.toTurnInput().povCharacter()).isEqualTo("Ben");
        assertThat(form.toTurnInput().presentCharacters()).isEqualTo("Ana, Ben");
        assertThat(saves.get()).isEqualTo(2);
        assertThat(form.getMessage()).isSameAs(message);

        last.set(false);
        form.setPovCharacter("Cid");
        form.setPresentCharacters("Cid");
        assertThat(message.getPovCharacter()).isEqualTo("Ben");
        assertThat(message.getPresentCharacters()).isEqualTo("Ana, Ben");
        assertThat(saves.get()).isEqualTo(2);
    }

    @Test
    void aPartToldInItsOwnWayIsRegeneratedThatWay() throws Exception {
        login();
        ChatMessage message = new ChatMessage();
        message.setNarrativePov("First person");
        assertThat(new TurnDetailsForm(loc, message, () -> message, () -> true, () -> {
        }).toTurnInput().narrativePov()).isEqualTo("First person");
        assertThat(new TurnDetailsForm(loc, new ChatMessage(), () -> message, () -> false, () -> {
        }).toTurnInput().narrativePov()).isEmpty();
    }
}
