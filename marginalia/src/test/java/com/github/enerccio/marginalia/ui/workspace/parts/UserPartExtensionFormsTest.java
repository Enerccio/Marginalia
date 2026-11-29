package com.github.enerccio.marginalia.ui.workspace.parts;

import com.github.enerccio.llm.commons.extensions.UserExtensionContainer;
import com.github.enerccio.llm.commons.ui.widgets.UserExtensionAccordion;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The settings page refreshes and saves the forms of the extensions' panels ({@link UserSettingsForm}) of the
 * {@link UserExtensionContainer}: an extension needs no decorator of the page.
 */
class UserPartExtensionFormsTest extends MarginaliaTestBase {

    private static final String KEY = "test.settings";

    @Autowired
    private UserExtensionContainer container;

    private final List<String> calls = new ArrayList<>();

    private class Form extends VerticalLayout implements UserSettingsForm {
        @Override
        public void refresh() {
            calls.add("refresh");
        }

        @Override
        public void save(UserSetting userSetting) {
            calls.add("save:" + (userSetting != null));
        }
    }

    @BeforeEach
    void setUp() {
        UI.setCurrent(new UI());
        container.register("test-bundle", new UserExtensionContainer.Panel(KEY, loc -> "Test", Form::new));
    }

    @AfterEach
    void tearDown() {
        container.unregisterAll("test-bundle");
        UI.setCurrent(null);
    }

    @Test
    void theFormsOfTheExtensionPanelsAreRefreshedAndSavedWithThePage() throws Exception {
        login();
        // the settings page without the rest of its tabs: the accordion of the extensions and the loaded settings
        UserPart part = new UserPart(null);
        UserExtensionAccordion accordion = new UserExtensionAccordion();
        // the accordion shows the panels when it is attached; the test has no browser
        accordion.sync();
        set(part, "extensionSettings", accordion);
        set(part, "userSetting", new UserSetting());

        call(part, "refreshExtensionForms");
        assertThat(calls).containsExactly("refresh");
        call(part, "saveExtensionForms");
        assertThat(calls).containsExactly("refresh", "save:true");

        // an extension that is unloaded takes its panel with it
        container.unregisterAll("test-bundle");
        accordion.sync();
        call(part, "saveExtensionForms");
        assertThat(calls).containsExactly("refresh", "save:true");
    }

    private static void set(Object target, String name, Object value) throws Exception {
        Field field = UserPart.class.getDeclaredField(name);
        field.setAccessible(true);
        field.set(target, value);
    }

    private static void call(Object target, String name) throws Exception {
        Method method = UserPart.class.getDeclaredMethod(name);
        method.setAccessible(true);
        method.invoke(target);
    }
}
