package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.service.StorageLocationService.Mode;
import com.github.enerccio.llm.commons.domain.service.StorageLocationService.StorageLocation;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.extensions.storyboard.StoryboardLog;
import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;
import com.github.enerccio.marginalia.extensions.storyboard.model.StoryboardSettings;
import com.github.enerccio.marginalia.extensions.storyboard.model.TargetProfile;
import com.github.enerccio.marginalia.extensions.storyboard.model.VideoStorage;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService;
import com.github.enerccio.marginalia.extensions.storyboard.service.VideoFiles;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** The prompts and the target profiles of the user, and for an administrator where the full videos are: a panel of the extension settings. */
public class StoryboardSettingsForm extends VerticalLayout implements UserSettingsForm {

    private final StoryboardService service;
    private final TextArea initialQuery = area(TEXT_BEFORE_EVERY_REQUEST, "4em");
    private final TextField language = new TextField(T.localized(LANGUAGE_OF_THE_PROMPTS));
    private final TextArea scriptPrompt = area(SCRIPT_PROMPT, "10em");
    private final TextArea castPrompt = area(CAST_PROMPT, "10em");
    private final TextArea clipsPrompt = area(CLIPS_PROMPT, "10em");
    private final TextArea editPrompt = area(EDIT_PROMPT, "10em");
    private final Select<ProfileKind> profile = new Select<>();
    private final IntegerField fps = number(FRAMES_PER_SECOND, 1);
    private final IntegerField step = number(FRAMES_IN_STEPS_OF, 1);
    private final IntegerField extra = number(PLUS_FRAMES, 0);
    private final IntegerField width = number(WIDTH, 16);
    private final IntegerField height = number(HEIGHT, 16);
    private final Checkbox sound = new Checkbox(T.localized(THE_MODEL_MAKES_SOUND));
    private final TextArea style = area(STYLE_OF_THE_PROMPT, "7em");
    private final Map<ProfileKind, TargetProfile> profiles = new EnumMap<>(ProfileKind.class);
    private ProfileKind shown;
    // where the full videos are, shown to an administrator only
    private final ComboBox<StorageLocation> managed = location(FULL_VIDEOS);
    private final ComboBox<StorageLocation> linked = location(FOLDER_WITH_NEW_VIDEOS);
    private final TextField folder = new TextField(T.localized(FOLDER_IN_THE_LOCATION));
    private final boolean admin;
    private VideoStorage storage;

    public StoryboardSettingsForm(StoryboardService service) {
        this.service = service;
        this.admin = service.isAdmin();
        setWidthFull();
        language.setHelperText(T.localized(LANGUAGE_OF_THE_PROMPTS_HELP));
        for (TextArea area : List.of(scriptPrompt, castPrompt, clipsPrompt, editPrompt, style)) {
            area.setHelperText(T.localized(EMPTY_IS_THE_BUILT_IN_TEXT));
        }
        profile.setLabel(T.localized(VIDEO_MODEL));
        profile.setItems(ProfileKind.values());
        profile.setItemLabelGenerator(StoryboardDialog::profileName);
        profile.addValueChangeListener(e -> {
            keepProfile();
            showProfile(e.getValue());
        });
        add(initialQuery, language, scriptPrompt, castPrompt, clipsPrompt, editPrompt, StoryboardDialog.row(profile, fps, step, extra, width, height, sound), style);
        if (admin) {
            add(storageSection());
        }
        refresh();
    }

    private static TextArea area(String label, String minHeight) {
        TextArea area = new TextArea(T.localized(label));
        area.setWidthFull();
        area.setMinHeight(minHeight);
        return area;
    }

    private static IntegerField number(String label, int min) {
        IntegerField field = new IntegerField(T.localized(label));
        field.setMin(min);
        field.setStepButtonsVisible(true);
        field.setWidth("10em");
        return field;
    }

    @Override
    public void refresh() {
        StoryboardSettings settings = service.settings();
        initialQuery.setValue(StringUtils.defaultString(settings.initialQuery));
        language.setValue(StringUtils.defaultString(settings.promptLanguage));
        scriptPrompt.setValue(StringUtils.defaultIfBlank(settings.scriptPrompt, T.defaults().scriptPrompt()));
        castPrompt.setValue(StringUtils.defaultIfBlank(settings.castPrompt, T.defaults().castPrompt()));
        clipsPrompt.setValue(StringUtils.defaultIfBlank(settings.clipsPrompt, T.defaults().clipsPrompt()));
        editPrompt.setValue(StringUtils.defaultIfBlank(settings.editPrompt, T.defaults().editPrompt()));
        profiles.clear();
        for (ProfileKind kind : ProfileKind.values()) {
            profiles.put(kind, settings.profile(kind));
        }
        refreshStorage();
        // nothing of the old values is kept
        shown = null;
        profile.setValue(ProfileKind.GENERAL);
        showProfile(ProfileKind.GENERAL);
    }

    private void showProfile(ProfileKind kind) {
        shown = kind;
        if (kind == null || !profiles.containsKey(kind)) {
            return;
        }
        TargetProfile value = profiles.get(kind);
        fps.setValue(value.fps);
        step.setValue(value.frameStep);
        extra.setValue(value.frameExtra);
        width.setValue(value.width);
        height.setValue(value.height);
        sound.setValue(value.sound);
        style.setValue(StringUtils.defaultIfBlank(value.style, T.defaults().style(kind)));
    }

    private void keepProfile() {
        if (shown == null) {
            return;
        }
        TargetProfile standard = TargetProfile.of(shown);
        TargetProfile value = new TargetProfile();
        value.fps = valueOr(fps, standard.fps);
        value.frameStep = valueOr(step, standard.frameStep);
        value.frameExtra = valueOr(extra, standard.frameExtra);
        value.width = valueOr(width, standard.width);
        value.height = valueOr(height, standard.height);
        value.sound = sound.getValue();
        value.style = override(style, T.defaults().style(shown));
        profiles.put(shown, value);
    }

    @Override
    public void save(UserSetting userSetting) {
        keepProfile();
        // read again: the window keeps the chosen model in them
        StoryboardSettings settings = service.settings();
        settings.initialQuery = initialQuery.getValue();
        settings.promptLanguage = language.getValue().strip();
        settings.scriptPrompt = override(scriptPrompt, T.defaults().scriptPrompt());
        settings.castPrompt = override(castPrompt, T.defaults().castPrompt());
        settings.clipsPrompt = override(clipsPrompt, T.defaults().clipsPrompt());
        settings.editPrompt = override(editPrompt, T.defaults().editPrompt());
        settings.profiles = new EnumMap<>(profiles);
        service.saveSettings(settings, userSetting);
        saveStorage();
    }

    private void refreshStorage() {
        storage = null;
        if (!admin) {
            return;
        }
        try {
            VideoStorage stored = service.videoStorage();
            show(managed, service.allLocations(Mode.MANAGED), stored.managed());
            show(linked, service.allLocations(Mode.LINKED), stored.linked());
            folder.setValue(StringUtils.defaultString(stored.linkedFolder()));
            storage = shownStorage();
        } catch (Exception e) {
            StoryboardLog.get().warn("The storage locations could not be read: {}", e.getMessage(), e);
        }
    }

    private static void show(ComboBox<StorageLocation> box, List<StorageLocation> locations, String id) {
        box.setItems(locations);
        box.setValue(locations.stream().filter(location -> location.id().equals(id)).findFirst().orElse(null));
    }

    private VideoStorage shownStorage() {
        return new VideoStorage(managed.getValue() == null ? null : managed.getValue().id(), linked.getValue() == null ? null : linked.getValue().id(),
                folder.getValue().strip());
    }

    /** The storage is a setting of the installation: it is written only when the administrator changed it. */
    private void saveStorage() {
        if (storage == null || storage.equals(shownStorage())) {
            return;
        }
        try {
            service.saveVideoStorage(shownStorage());
            storage = shownStorage();
        } catch (Exception e) {
            StoryboardLog.get().warn("The storage could not be saved: {}", e.getMessage(), e);
            Notification.error(String.valueOf(e.getMessage()));
        }
    }

    private static int valueOr(IntegerField field, int fallback) {
        Integer value = field.getValue();
        return value == null || value < field.getMin() ? fallback : value;
    }

    private static String override(TextArea area, String builtIn) {
        String value = area.getValue();
        return StringUtils.isBlank(value) || value.equals(builtIn) ? null : value;
    }

    /** For an administrator: the storage locations of the videos, for everyone on the installation. */
    private VerticalLayout storageSection() {
        Span help = new Span(T.localized(STORAGE_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        VerticalLayout section = new VerticalLayout(help);
        section.addClassName(StoryboardStyles.CARD);
        section.add(StoryboardDialog.row(managed, linked, folder));
        if (!VideoFiles.available()) {
            Span missing = new Span(T.localized(FFMPEG_IS_NOT_INSTALLED));
            missing.addClassName(StoryboardStyles.MARK);
            section.add(missing);
        }
        return section;
    }

    private static ComboBox<StorageLocation> location(String label) {
        ComboBox<StorageLocation> box = new ComboBox<>(T.localized(label));
        box.setItemLabelGenerator(StorageLocation::name);
        box.setClearButtonVisible(true);
        return box;
    }
}
