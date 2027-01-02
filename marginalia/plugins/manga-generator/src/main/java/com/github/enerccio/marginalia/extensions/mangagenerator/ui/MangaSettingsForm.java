package com.github.enerccio.marginalia.extensions.mangagenerator.ui;

import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicService;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui.ProfilesEditor;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.MangaService;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptData;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.TranslationScope;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * The defaults a new manga starts with (also its translation settings), the text put before every request and the drawing profiles: a panel of <i>Settings → Extension Settings</i>.
 * Saved with the settings of the user. A prompt that is empty or the built-in one is not stored: the built-in one is used.
 */
public class MangaSettingsForm extends VerticalLayout implements UserSettingsForm {

    private final MangaService service;
    private final ComicService comics;
    private final ProfilesEditor drawing;

    private TextArea initialQuery;
    private IntegerField tokenBudget;
    private IntegerField pageCount;
    private IntegerField splitCount;
    private IntegerField contextLeft;
    private IntegerField contextRight;
    private PromptField prompt;
    private PromptField tagsPrompt;
    private TextArea rules;
    private TextField translationLanguage;
    private Select<TranslationScope> translationScope;
    private TextArea translationRules;
    private Checkbox autoTranslate;
    private PromptField translationPrompt;

    public MangaSettingsForm(MangaService service, ComicService comics) {
        this.service = service;
        this.comics = comics;
        this.drawing = ProfilesEditor.of(comics);

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        Span hint = new Span(T.localized(A_NEW_MANGA_STARTS));
        hint.addClassName(CssStyles.HINT_TEXT);

        initialQuery = area(T.localized(TEXT_BEFORE_EVERY_REQUEST),
                T.localized(PUT_INTO_THE_SYSTEM_MESSAGE), "8em");
        tokenBudget = number(T.localized(TOKEN_BUDGET), 512);
        pageCount = MangaDialog.pageCountField(T.localized(PAGES_PER_SECTION), T.localized(AUTOMATIC));
        splitCount = number(T.localized(PARTS_PER_SECTION), 1);
        contextLeft = number(T.localized(CONTEXT_PARTS_BEFORE), 0);
        contextRight = number(T.localized(CONTEXT_PARTS_AFTER), 0);
        HorizontalLayout numbers = new HorizontalLayout(tokenBudget, pageCount, splitCount, contextLeft, contextRight);
        numbers.setWidthFull();
        numbers.setWrap(true);

        prompt = new PromptField(T.localized(DEFAULT_SCRIPT_PROMPT), PromptData.Script.class, "16em");
        prompt.setInherited(T.localized(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT), T.defaults().prompt());
        tagsPrompt = new PromptField(T.localized(DEFAULT_TAGS_PROMPT), PromptData.Script.class, "12em");
        tagsPrompt.setInherited(T.localized(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT), T.defaults().tagsPrompt());
        rules = area(T.localized(DEFAULT_ADDITIONAL_RULES), T.localized(PUT_IN_PLACE_OF_ADDITIONALRULES), "6em");

        translationLanguage = new TextField(T.localized(TARGET_LANGUAGE));
        translationLanguage.setWidthFull();
        translationLanguage.setHelperText(T.localized(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN));
        translationScope = MangaDialog.translationScopeSelect();
        translationRules = area(T.localized(TRANSLATION_REQUIREMENTS), T.localized(PUT_IN_PLACE_OF_TRANSLATIONRULES), "6em");
        autoTranslate = new Checkbox(T.localized(AUTO_TRANSLATE));
        autoTranslate.setTooltipText(T.localized(TRANSLATE_A_SCRIPT_AS_SOON));
        translationPrompt = new PromptField(T.localized(DEFAULT_TRANSLATION_PROMPT), PromptData.Translation.class, "12em");
        translationPrompt.setInherited(T.localized(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT), T.defaults().translationPrompt());

        add(hint, initialQuery, numbers, prompt, tagsPrompt, rules, translationLanguage, translationScope, translationRules, autoTranslate,
                translationPrompt, new H4(T.localized(DRAWING_PROFILES)), drawing);
        refresh();
    }

    private static TextArea area(String label, String helper, String minHeight) {
        TextArea area = new TextArea(label);
        area.setWidthFull();
        area.setMinHeight(minHeight);
        area.setHelperText(helper);
        return area;
    }

    private static IntegerField number(String label, int min) {
        IntegerField field = new IntegerField(label);
        field.setMin(min);
        field.setStepButtonsVisible(true);
        return field;
    }

    /**
     * Shows the stored settings.
     */
    @Override
    public void refresh() {
        MangaSettings settings = service.getSettings();
        initialQuery.setValue(settings.getInitialQuery());
        tokenBudget.setValue(settings.getDefaultTokenBudget());
        pageCount.setValue(MangaDialog.orEmpty(settings.getDefaultPageCount()));
        splitCount.setValue(settings.getDefaultSplitCount());
        contextLeft.setValue(settings.getDefaultContextLeft());
        contextRight.setValue(settings.getDefaultContextRight());
        prompt.setValue(StringUtils.defaultIfBlank(settings.getDefaultPromptOverride(), T.defaults().prompt()));
        tagsPrompt.setValue(StringUtils.defaultIfBlank(settings.getDefaultTagsPromptOverride(), T.defaults().tagsPrompt()));
        rules.setValue(StringUtils.defaultString(settings.getDefaultAdditionalRules()));
        translationLanguage.setValue(settings.getDefaultTranslationLanguage());
        translationScope.setValue(settings.getDefaultTranslationScope());
        translationRules.setValue(settings.getDefaultTranslationRules());
        autoTranslate.setValue(settings.isDefaultAutoTranslate());
        translationPrompt.setValue(StringUtils.defaultIfBlank(settings.getDefaultTranslationPromptOverride(), T.defaults().translationPrompt()));
        drawing.show(comics.settings(), null);
    }

    /** Stores the values of the form into the user's settings, as the settings page saves. */
    @Override
    public void save(UserSetting userSetting) {
        service.saveSettings(save(), userSetting);
        // read again as well: the drawing settings keep the models and the sizes in them
        ComicSettings settings = comics.settings();
        drawing.store(settings);
        comics.saveSettings(settings, userSetting);
    }

    /**
     * The stored settings with what the form shows. The stored ones are read again: the manga window keeps the chosen model
     * in them, and the form does not know about it.
     */
    public MangaSettings save() {
        MangaSettings settings = service.getSettings();
        settings.setInitialQuery(initialQuery.getValue());
        settings.setDefaultTokenBudget(valueOr(tokenBudget, MangaSettings.DEFAULT_TOKEN_BUDGET));
        settings.setDefaultPageCount(valueOr(pageCount, 0));
        settings.setDefaultSplitCount(valueOr(splitCount, MangaSettings.DEFAULT_SPLIT_COUNT));
        settings.setDefaultContextLeft(valueOr(contextLeft, MangaSettings.DEFAULT_CONTEXT));
        settings.setDefaultContextRight(valueOr(contextRight, MangaSettings.DEFAULT_CONTEXT));
        settings.setDefaultPromptOverride(override(prompt, T.defaults().prompt()));
        settings.setDefaultTagsPromptOverride(override(tagsPrompt, T.defaults().tagsPrompt()));
        settings.setDefaultAdditionalRules(StringUtils.defaultIfBlank(rules.getValue(), null));
        settings.setDefaultTranslationLanguage(StringUtils.strip(translationLanguage.getValue()));
        settings.setDefaultTranslationScope(translationScope.getValue());
        settings.setDefaultTranslationRules(StringUtils.defaultIfBlank(translationRules.getValue(), null));
        settings.setDefaultAutoTranslate(autoTranslate.getValue());
        settings.setDefaultTranslationPromptOverride(override(translationPrompt, T.defaults().translationPrompt()));
        return settings;
    }

    private static int valueOr(IntegerField field, int fallback) {
        Integer value = field.getValue();
        return value == null || value < field.getMin() ? fallback : value;
    }

    private static String override(TextArea area, String builtIn) {
        String value = area.getValue();
        return StringUtils.isBlank(value) || value.equals(builtIn) ? null : value;
    }
}
