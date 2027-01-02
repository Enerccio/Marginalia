package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.SettingsChanges;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicProfile;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicPrompts;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicService;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ImageBridge;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptData;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.PromptField;
import com.google.gson.Gson;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * The texts and the LoRAs of the drawing: the default and the profiles, one of them shown. A part of the drawing settings and of the panel in
 * <i>Settings → Extension Settings</i>; whoever shows it gives it the settings ({@link #show}) and takes them back when it saves ({@link #store}).
 */
public class ProfilesEditor extends VerticalLayout {

    /** The id of the default in the picker. */
    private static final String DEFAULT = "";

    private final Select<String> picker = new Select<>();
    private final Button add = ComicDialog.icon(Solid.PLUS, ADD_A_PROFILE, () -> create(new ComicProfile().duplicate(T.localized(NEW_PROFILE))));
    private final Button duplicate = ComicDialog.icon(Solid.COPY, DUPLICATE_THE_PROFILE, this::duplicate);
    private final Button delete = ComicDialog.icon(Solid.TRASH, DELETE_THE_PROFILE, this::delete);
    private final TextField name = new TextField(T.localized(NAME_OF_THE_PROFILE));
    private final TextArea style = new TextArea(T.localized(PANEL_STYLE));
    private final PromptField cast = new PromptField(T.localized(CAST_PROMPT), PromptData.Cast.class, "14em");
    private final PromptField sheet = new PromptField(T.localized(SHEET_PROMPT), PromptData.Sheet.class, "14em");
    private final PromptField plan = new PromptField(T.localized(PLAN_PROMPT), PromptData.Plan.class, "14em");
    private final PromptField check = new PromptField(T.localized(CHECK_PROMPT), PromptData.Check.class, "14em");
    private final PromptField sheetCheck = new PromptField(T.localized(SHEET_CHECK_PROMPT), PromptData.SheetCheck.class, "14em");
    private final LoraFields sheetLora;
    private final LoraFields panelLora;

    /** Changed here, and put into the stored settings by {@link #store}. */
    private ComicSettings edited = new ComicSettings();
    private List<ComicProfile> profiles = new ArrayList<>();
    /** The one that is shown, null for the default. */
    private ComicProfile current;
    private boolean binding;

    /** @param sheets the backend of the sheets, {@code panels} of the panels: their LoRAs can be chosen; null without the LoRAs */
    ProfilesEditor(ImageBridge images, Select<ImageBridge.Backend> sheets, Select<ImageBridge.Backend> panels) {
        setPadding(false);
        setWidthFull();
        sheetLora = sheets == null ? null : new LoraFields(SHEET_LORA, images, sheets, null, 1);
        panelLora = panels == null ? null : new LoraFields(PANEL_LORA, images, panels, null, 1);
        picker.setLabel(T.localized(DRAWING_PROFILE));
        picker.setWidth("20em");
        picker.setItemLabelGenerator(id -> nameOf(profiles.stream().filter(profile -> profile.id.equals(id)).findFirst().orElse(null)));
        picker.addValueChangeListener(e -> {
            if (!binding && e.getValue() != null) {
                commit();
                open(e.getValue());
            }
        });
        HorizontalLayout bar = new HorizontalLayout(picker, add, duplicate, delete);
        bar.setAlignItems(FlexComponent.Alignment.END);
        name.setWidth("20em");
        style.setWidthFull();
        style.setMaxHeight("18em");
        Span help = new Span(T.localized(DRAWING_PROFILES_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        add(help, bar, name);
        for (LoraFields lora : new LoraFields[]{sheetLora, panelLora}) {
            if (lora != null) {
                HorizontalLayout row = new HorizontalLayout(lora.file, lora.read, lora.strength);
                row.setWrap(true);
                row.setAlignItems(FlexComponent.Alignment.BASELINE);
                add(row);
            }
        }
        add(style, cast, sheet, sheetCheck, plan, check);
    }

    /** The editor for a page that does not show the backends; it has the LoRAs when the backends are chosen already. */
    public static ProfilesEditor of(ComicService service) {
        ComicSettings settings = service.settings();
        List<ImageBridge.Backend> backends = List.of();
        try {
            backends = service.images().backends();
        } catch (Exception e) {
            MangaGeneratorLog.get().warn("The image backends could not be read: {}", e.getMessage(), e);
        }
        return new ProfilesEditor(service.images(), chosen(backends, settings.sheetBackend), chosen(backends, settings.panelBackend));
    }

    private static Select<ImageBridge.Backend> chosen(List<ImageBridge.Backend> backends, String id) {
        ImageBridge.Backend backend = backends.stream().filter(each -> each.id().equals(id)).findFirst().orElse(null);
        if (backend == null) {
            return null;
        }
        Select<ImageBridge.Backend> select = new Select<>();
        select.setItems(backend);
        select.setValue(backend);
        return select;
    }

    /** The name of the profile, null is the default. */
    static String nameOf(ComicProfile profile) {
        if (profile == null) {
            return T.localized(DEFAULT_PROFILE);
        }
        if (!profile.name.isBlank()) {
            return profile.name.strip();
        }
        return T.localized(switch (profile.id) {
            case ComicProfile.BLACK_AND_WHITE -> BLACK_AND_WHITE_MANGA;
            case ComicProfile.WESTERN_COMIC -> WESTERN_COMIC;
            default -> NEW_PROFILE;
        });
    }

    /** Shows the settings, which are not changed. */
    public void show(ComicSettings settings, String profileId) {
        edited = new Gson().fromJson(new Gson().toJson(settings), ComicSettings.class);
        profiles = new ArrayList<>(edited.profiles());
        refreshPicker(settings.profile(profileId) == null ? DEFAULT : profileId);
    }

    /** Puts what was changed into the settings that are about to be saved. */
    public void store(ComicSettings settings) {
        commit();
        settings.style = edited.style;
        settings.castPrompt = edited.castPrompt;
        settings.sheetPrompt = edited.sheetPrompt;
        settings.planPrompt = edited.planPrompt;
        settings.checkPrompt = edited.checkPrompt;
        settings.sheetCheckPrompt = edited.sheetCheckPrompt;
        settings.sheetLora = edited.sheetLora;
        settings.sheetLoraStrength = edited.sheetLoraStrength;
        settings.panelLora = edited.panelLora;
        settings.panelLoraStrength = edited.panelLoraStrength;
        Gson gson = new Gson();
        // the built-in ones are not stored, so they can become better
        settings.profiles = gson.toJson(profiles).equals(gson.toJson(ComicProfile.builtIn())) ? null : new ArrayList<>(profiles);
    }

    /** Whether every number can be saved. */
    boolean isValid() {
        return valid(sheetLora) && valid(panelLora);
    }

    private static boolean valid(LoraFields lora) {
        return lora == null || !lora.strength.isInvalid() && lora.strength.getValue() != null;
    }

    /** The fields that send the dialog with the keyboard. */
    Component[] fields() {
        List<Component> fields = new ArrayList<>(List.of(name, style, cast, sheet, sheetCheck, plan, check));
        for (LoraFields lora : new LoraFields[]{sheetLora, panelLora}) {
            if (lora != null) {
                fields.add(lora.strength);
            }
        }
        return fields.toArray(Component[]::new);
    }

    private void refreshPicker(String selected) {
        binding = true;
        try {
            List<String> ids = new ArrayList<>(List.of(DEFAULT));
            profiles.forEach(profile -> ids.add(profile.id));
            picker.setItems(ids);
            picker.setValue(selected);
        } finally {
            binding = false;
        }
        open(selected);
    }

    private void create(ComicProfile profile) {
        commit();
        profiles.add(profile);
        refreshPicker(profile.id);
        SettingsChanges.changed(this);
    }

    private void duplicate() {
        commit();
        ComicProfile from = current == null ? new ComicProfile() : current;
        create(from.duplicate(T.localized(COPY_OF).formatted(nameOf(current))));
    }

    private void delete() {
        if (current != null) {
            profiles.remove(current);
            current = null;
            refreshPicker(DEFAULT);
            SettingsChanges.changed(this);
        }
    }

    private void open(String id) {
        current = profiles.stream().filter(profile -> profile.id.equals(id)).findFirst().orElse(null);
        boolean isDefault = current == null;
        name.setVisible(!isDefault);
        name.setValue(isDefault ? "" : nameOf(current));
        delete.setEnabled(!isDefault);
        ComicProfile own = isDefault ? new ComicProfile() : current;
        String empty = T.localized(isDefault ? EMPTY_OR_UNCHANGED_THE_BUILT : EMPTY_OR_UNCHANGED_THE_DEFAULT);
        style.setHelperText(empty);
        style.setValue(orElse(own.style, orElse(edited.style, ComicPrompts.STYLE)));
        fill(cast, empty, own.castPrompt, edited.castPrompt, ComicPrompts.CAST);
        fill(sheet, empty, own.sheetPrompt, edited.sheetPrompt, ComicPrompts.SHEET);
        fill(plan, empty, own.planPrompt, edited.planPrompt, ComicPrompts.PLAN);
        fill(check, empty, own.checkPrompt, edited.checkPrompt, ComicPrompts.CHECK);
        fill(sheetCheck, empty, own.sheetCheckPrompt, edited.sheetCheckPrompt, ComicPrompts.SHEET_CHECK);
        if (sheetLora != null) {
            boolean has = own.sheetLora != null;
            sheetLora.choose(has ? emptyToNull(own.sheetLora) : edited.sheetLora, has ? own.sheetLoraStrength : edited.sheetLoraStrength);
        }
        if (panelLora != null) {
            boolean has = own.panelLora != null;
            panelLora.choose(has ? emptyToNull(own.panelLora) : edited.panelLora, has ? own.panelLoraStrength : edited.panelLoraStrength);
        }
    }

    /** Takes what the fields show into the one that is open. */
    private void commit() {
        if (current == null) {
            edited.style = own(style, null, ComicPrompts.STYLE);
            edited.castPrompt = own(cast, null, ComicPrompts.CAST);
            edited.sheetPrompt = own(sheet, null, ComicPrompts.SHEET);
            edited.planPrompt = own(plan, null, ComicPrompts.PLAN);
            edited.checkPrompt = own(check, null, ComicPrompts.CHECK);
            edited.sheetCheckPrompt = own(sheetCheck, null, ComicPrompts.SHEET_CHECK);
            if (isChosen(sheetLora)) {
                edited.sheetLora = sheetLora.value();
                edited.sheetLoraStrength = sheetLora.strength.getValue();
            }
            if (isChosen(panelLora)) {
                edited.panelLora = panelLora.value();
                edited.panelLoraStrength = panelLora.strength.getValue();
            }
            return;
        }
        String typed = name.getValue().strip();
        if (!typed.isEmpty() && !typed.equals(nameOf(current))) {
            current.name = typed;
        }
        current.style = own(style, edited.style, ComicPrompts.STYLE);
        current.castPrompt = own(cast, edited.castPrompt, ComicPrompts.CAST);
        current.sheetPrompt = own(sheet, edited.sheetPrompt, ComicPrompts.SHEET);
        current.planPrompt = own(plan, edited.planPrompt, ComicPrompts.PLAN);
        current.checkPrompt = own(check, edited.checkPrompt, ComicPrompts.CHECK);
        current.sheetCheckPrompt = own(sheetCheck, edited.sheetCheckPrompt, ComicPrompts.SHEET_CHECK);
        if (isChosen(sheetLora)) {
            double strength = sheetLora.strength.getValue();
            boolean same = Objects.equals(sheetLora.value(), edited.sheetLora) && strength == edited.sheetLoraStrength;
            current.sheetLora = same ? null : Objects.requireNonNullElse(sheetLora.value(), "");
            current.sheetLoraStrength = same ? 1 : strength;
        }
        if (isChosen(panelLora)) {
            double strength = panelLora.strength.getValue();
            boolean same = Objects.equals(panelLora.value(), edited.panelLora) && strength == edited.panelLoraStrength;
            current.panelLora = same ? null : Objects.requireNonNullElse(panelLora.value(), "");
            current.panelLoraStrength = same ? 1 : strength;
        }
    }

    /** What was chosen stays while the backend can't use a LoRA. */
    private static boolean isChosen(LoraFields lora) {
        return lora != null && lora.usable() && valid(lora);
    }

    private static String emptyToNull(String text) {
        return text == null || text.isBlank() ? null : text;
    }

    private void fill(PromptField field, String help, String own, String ofTheDefault, String builtIn) {
        // the default falls back on the built-in text, a profile on the default
        String inherited = current == null ? builtIn : orElse(ofTheDefault, builtIn);
        field.setValue(orElse(own, orElse(ofTheDefault, builtIn)));
        field.setInherited(help, inherited);
    }

    private static String orElse(String text, String other) {
        return text == null ? other : text;
    }

    /** Null when it is empty or the text that is used without it. */
    private static String own(TextArea area, String ofTheDefault, String builtIn) {
        String value = area.getValue().strip();
        return value.isEmpty() || value.equals((ofTheDefault != null ? ofTheDefault : builtIn).strip()) ? null : value;
    }
}
