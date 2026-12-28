package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ClipLists;
import com.github.enerccio.marginalia.extensions.storyboard.logic.DialogueText;
import com.github.enerccio.marginalia.extensions.storyboard.logic.Hashes;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PromptText;
import com.github.enerccio.marginalia.extensions.storyboard.model.CastKind;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.TargetProfile;
import com.github.enerccio.marginalia.extensions.storyboard.model.Take;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipTask;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.dom.Element;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** The fields of a clip, what the model can do with it, its prompt and its videos. Every change is stored at once. */
class ClipEditor extends VerticalLayout {

    private final StoryboardDialog window;
    private final ClipsPane pane;
    private Clip clip;

    private final Span none = new Span(T.localized(CHOOSE_A_CLIP));
    private final VerticalLayout content = new VerticalLayout();
    private final VerticalLayout fields = new VerticalLayout();
    private final Span code = new Span();
    private final Checkbox locked = new Checkbox(T.localized(LOCKED));
    private final TextField title = text(TITLE, (c, value) -> c.title = value);
    private final NumberField seconds = new NumberField(T.localized(SECONDS));
    private final TextField shot = text(SHOT, (c, value) -> c.shot = value);
    private final TextField camera = text(CAMERA, (c, value) -> c.camera = value);
    private final TextArea action = area(ACTION, (c, value) -> c.action = value);
    private final TextField light = text(LIGHT, (c, value) -> c.light = value);
    private final MultiSelectComboBox<String> characters = new MultiSelectComboBox<>(T.localized(CHARACTERS));
    private final ComboBox<String> place = new ComboBox<>(T.localized(PLACE));
    private final TextField lookNotes = text(LOOK_NOTES, (c, value) -> c.lookNotes = value);
    private final TextArea dialogue = area(DIALOGUE, (c, value) -> c.dialogue = DialogueText.read(value));
    private final TextField sound = text(SOUND, (c, value) -> c.sound = value);
    private final Checkbox continues = new Checkbox(T.localized(CONTINUES));
    private final TextField endState = text(END_STATE, (c, value) -> c.endState = value);
    private final TextArea prompt = area(PROMPT, (c, value) -> {
        c.prompt = value;
        // written by hand it is right for the fields as they are
        c.promptFields = Hashes.ofFields(c);
    });
    private final TextField negative = text(NEGATIVE_PROMPT, (c, value) -> c.negativePrompt = value);
    private final TextArea expanded = new TextArea(T.localized(WHAT_THE_VIDEO_MODEL_GETS));
    private final Span facts = new Span();
    private final List<Button> tasks = new ArrayList<>();
    private Button merge;
    private Button up;
    private Button down;
    private final HorizontalLayout startRow = new HorizontalLayout();
    private final VerticalLayout videoBox = new VerticalLayout();

    ClipEditor(StoryboardDialog window, ClipsPane pane) {
        this.window = window;
        this.pane = pane;
        addClassName(StoryboardStyles.PANE);
        none.addClassName(CssStyles.HINT_TEXT);
        code.addClassName(CssStyles.HINT_TEXT);
        facts.addClassName(StoryboardStyles.MARK);

        seconds.setMin(0.5);
        seconds.setMax(60);
        seconds.setStep(0.5);
        seconds.setStepButtonsVisible(true);
        seconds.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null && !seconds.isInvalid() && e.getValue() >= 0.5 && e.getValue() <= 60) {
                change(c -> c.seconds = e.getValue());
            }
        });
        characters.setAllowCustomValue(true);
        characters.addCustomValueSetListener(e -> {
            Set<String> value = new LinkedHashSet<>(characters.getValue());
            value.add(e.getDetail().strip());
            change(c -> c.characters = new ArrayList<>(value));
            fillCast();
        });
        characters.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                change(c -> c.characters = new ArrayList<>(e.getValue()));
            }
        });
        place.setAllowCustomValue(true);
        place.setClearButtonVisible(true);
        place.addCustomValueSetListener(e -> {
            change(c -> c.place = e.getDetail().strip());
            fillCast();
        });
        place.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                change(c -> c.place = e.getValue() == null ? "" : e.getValue());
            }
        });
        dialogue.setHelperText(T.localized(DIALOGUE_HELP));
        continues.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                String own = clip.code;
                window.changeScene(scene -> {
                    int index = ClipLists.indexOf(scene.clips, own);
                    if (index >= 0) {
                        scene.clips.get(index).continues = e.getValue();
                        scene.clips.get(index).continuesCode = e.getValue() && index > 0 ? scene.clips.get(index - 1).code : null;
                    }
                });
                changed();
            }
        });
        locked.setTooltipText(T.localized(LOCKED_HELP));
        locked.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                change(c -> c.locked = e.getValue());
                show(clip);
            }
        });
        prompt.setMinHeight("8em");
        prompt.setHelperText(T.localized(PROMPT_HELP));
        expanded.setReadOnly(true);
        expanded.setWidthFull();

        FormLayout form = new FormLayout(title, seconds, shot, camera, action, light, characters, place, lookNotes, dialogue, sound, endState, continues);
        form.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("28em", 2));
        form.setColspan(action, 2);
        form.setColspan(dialogue, 2);

        up = StoryboardDialog.icon(Solid.ARROW_UP, MOVE_UP, () -> pane.move(clip, -1));
        down = StoryboardDialog.icon(Solid.ARROW_DOWN, MOVE_DOWN, () -> pane.move(clip, 1));
        Button duplicate = StoryboardDialog.icon(Solid.CLONE, DUPLICATE, () -> pane.duplicate(clip));
        Button delete = StoryboardDialog.icon(Solid.TRASH, DELETE, () -> pane.delete(clip));
        tasks.add(delete);
        HorizontalLayout head = new HorizontalLayout(code, locked, up, down, duplicate, delete);
        head.setAlignItems(Alignment.CENTER);

        merge = task(MERGE_WITH_THE_NEXT, Solid.OBJECT_GROUP, ClipTask.MERGE, MERGE_HELP, false);
        HorizontalLayout model = StoryboardDialog.row(task(REWRITE, Solid.PEN, ClipTask.REWRITE, REWRITE_HELP, true),
                task(SPLIT, Solid.SCISSORS, ClipTask.SPLIT, SPLIT_HELP, false), merge,
                task(INSERT_AFTER, Solid.PLUS, ClipTask.INSERT, INSERT_HELP, false));

        Button rewritePrompt = new Button(T.localized(REWRITE_THE_PROMPT), Solid.WAND_MAGIC_SPARKLES.create(), e -> pane.task(clip, ClipTask.PROMPT, ""));
        rewritePrompt.setThemeName("tertiary small");
        rewritePrompt.setTooltipText(T.localized(REWRITE_THE_PROMPT_HELP));
        tasks.add(rewritePrompt);
        Button copy = new Button(T.localized(COPY_THE_PROMPT), Solid.COPY.create(), e -> {
            JavascriptLibrary.copyToClipboard(UI.getCurrent().getPage(), expanded.getValue());
            Notification.success(T.localized(COPIED));
        });
        copy.setThemeName("tertiary small");

        startRow.setAlignItems(Alignment.CENTER);
        startRow.setWrap(true);
        videoBox.setPadding(false);
        fields.setPadding(false);
        fields.add(form, facts, prompt, negative, startRow);
        content.setPadding(false);
        content.add(head, videoBox, model, fields, StoryboardDialog.row(rewritePrompt, copy), expanded);
        add(none, content);
        show(null);
    }

    private Button task(String label, Solid icon, ClipTask task, String help, boolean required) {
        Button button = new Button(T.localized(label), icon.create(),
                e -> new InstructionDialog(T.localized(label), T.localized(help), required, instruction -> pane.task(clip, task, instruction)).open());
        button.setThemeName("small");
        tasks.add(button);
        return button;
    }

    private TextField text(String label, BiConsumer<Clip, String> setter) {
        TextField field = new TextField(T.localized(label));
        field.setWidthFull();
        store(field, setter);
        return field;
    }

    private TextArea area(String label, BiConsumer<Clip, String> setter) {
        TextArea field = new TextArea(T.localized(label));
        field.setWidthFull();
        store(field, setter);
        return field;
    }

    private void store(AbstractField<?, String> field, BiConsumer<Clip, String> setter) {
        field.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                change(c -> setter.accept(c, e.getValue().strip()));
            }
        });
    }

    private void change(java.util.function.Consumer<Clip> change) {
        if (clip != null) {
            window.changeClip(clip.code, change);
            changed();
        }
    }

    /** The clip as it is stored now; the fields are not filled again, the cursor may be in one. */
    private void changed() {
        clip = pane.selectedClip();
        derived();
        pane.refreshList();
    }

    void show(Clip shown) {
        clip = shown == null ? null : pane.selectedClip();
        none.setVisible(clip == null);
        content.setVisible(clip != null);
        if (clip == null) {
            videoBox.removeAll();
            return;
        }
        code.setText(T.localized(CODE_X).formatted(clip.code));
        locked.setValue(clip.locked);
        title.setValue(clip.title);
        seconds.setValue(clip.seconds);
        shot.setValue(clip.shot);
        camera.setValue(clip.camera);
        action.setValue(clip.action);
        light.setValue(clip.light);
        fillCast();
        lookNotes.setValue(clip.lookNotes);
        dialogue.setValue(DialogueText.write(clip.dialogue));
        sound.setValue(clip.sound);
        continues.setValue(clip.continues);
        endState.setValue(clip.endState);
        prompt.setValue(clip.prompt);
        negative.setValue(clip.negativePrompt);
        derived();
        showStart();
        showVideo();

        boolean free = !window.busy();
        fields.setEnabled(free && !clip.locked);
        locked.setEnabled(free);
        videoBox.setEnabled(free);
        tasks.forEach(button -> button.setEnabled(free && !clip.locked));
        Scene scene = window.scene();
        int index = ClipLists.indexOf(scene.clips, clip.code);
        boolean last = index == scene.clips.size() - 1;
        merge.setEnabled(free && !clip.locked && !last && !scene.clips.get(index + 1).locked);
        up.setEnabled(free && index > 0);
        down.setEnabled(free && !last);
    }

    private void fillCast() {
        clip = pane.selectedClip();
        Set<String> names = new LinkedHashSet<>(StoryboardDialog.castNames(window.board(), CastKind.CHARACTER));
        names.addAll(clip.characters);
        characters.setItems(names);
        characters.setValue(new LinkedHashSet<>(clip.characters));
        Set<String> places = new LinkedHashSet<>(StoryboardDialog.castNames(window.board(), CastKind.PLACE));
        if (!clip.place.isBlank()) {
            places.add(clip.place);
        }
        place.setItems(places);
        place.setValue(clip.place.isBlank() ? null : clip.place);
    }

    /** What follows from the fields. */
    private void derived() {
        TargetProfile profile = window.service().settings().profile(window.board().profile);
        seconds.setHelperText(T.localized(FRAMES_AT_FPS).formatted(profile.frames(clip.seconds), profile.fps));
        expanded.setValue(PromptText.expand(clip.prompt, window.board().cast));
        List<String> notes = new ArrayList<>();
        if (Hashes.promptOutdated(clip)) {
            notes.add(T.localized(THE_FIELDS_CHANGED));
        }
        if (PromptText.speechTooLong(clip)) {
            notes.add(T.localized(SPEECH_TAKES).formatted((int) Math.ceil(PromptText.speechSeconds(clip.dialogue))));
        }
        List<String> unknown = PromptText.unknownNames(clip.prompt, window.board().cast);
        if (!unknown.isEmpty()) {
            notes.add(T.localized(NOT_IN_THE_CAST).formatted(String.join(", ", unknown)));
        }
        facts.setText(String.join(" ", notes));
        facts.setVisible(!notes.isEmpty());
    }

    private void showStart() {
        startRow.removeAll();
        ImageField image = new ImageField(window, T.localized(START_IMAGE), clip.startImage, uuid -> change(c -> c.startImage = uuid));
        startRow.add(image);
        Scene scene = window.scene();
        int index = ClipLists.indexOf(scene.clips, clip.code);
        Take before = index > 0 ? scene.clips.get(index - 1).take() : null;
        if (before != null && before.lastFrame != null) {
            Button use = new Button(T.localized(LAST_FRAME_OF_THE_CLIP_BEFORE), Solid.BACKWARD_STEP.create(), e -> {
                try {
                    image.set(window.service().copyImage(window.book(), before.lastFrame));
                } catch (Exception error) {
                    window.failed(error);
                }
            });
            use.setThemeName("tertiary small");
            startRow.add(use);
        }
    }

    private void showVideo() {
        videoBox.removeAll();
        Take take = clip.take();
        if (take == null) {
            return;
        }
        boolean full = window.service().fullAvailable(take);
        Element video = new Element("video").setAttribute("controls", true).setAttribute("preload", "metadata").setAttribute("playsinline", true);
        video.getClassList().add(StoryboardStyles.VIDEO);
        play(video, take.preview != null ? take.preview : full ? take.full : null);
        videoBox.getElement().appendChild(video);

        Select<Take> takes = new Select<>();
        takes.setLabel(T.localized(VIDEO));
        takes.setItems(clip.takes);
        takes.setItemLabelGenerator(item -> clip.takes.indexOf(item) + 1 + ". " + item.fileName);
        takes.setValue(take);
        takes.setWidth("20em");
        takes.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                change(c -> c.chosenTake = e.getValue().id);
                show(clip);
            }
        });
        Button delete = StoryboardDialog.icon(Solid.TRASH, DELETE_THE_VIDEO, () -> ConfirmDialog.show(T.localized(DELETE_THE_VIDEO_QUESTION), () -> {
            change(c -> c.takes.removeIf(other -> other.id.equals(take.id)));
            show(clip);
        }));
        HorizontalLayout row = StoryboardDialog.row(takes, delete);
        if (full && take.preview != null) {
            Checkbox original = new Checkbox(T.localized(PLAY_THE_ORIGINAL));
            original.addValueChangeListener(e -> play(video, e.getValue() ? take.full : take.preview));
            row.add(original);
        }
        if (clip.takes.size() > 1) {
            Button clear = new Button(T.localized(DELETE_THE_OTHER_VIDEOS), e -> ConfirmDialog.show(T.localized(DELETE_THE_OTHER_VIDEOS_QUESTION), () -> {
                change(c -> c.takes.removeIf(other -> !other.id.equals(take.id)));
                show(clip);
            }));
            clear.setThemeName("tertiary small");
            row.add(clear);
        }
        videoBox.add(row);
        if (take.full != null && !full) {
            videoBox.add(mark(T.localized(THE_ORIGINAL_IS_NOT_AVAILABLE)));
        }
        if (pane.takeOutdated(clip)) {
            videoBox.add(mark(T.localized(VIDEO_OF_ANOTHER_PROMPT)));
        }
    }

    private static Span mark(String text) {
        Span mark = new Span(text);
        mark.addClassName(StoryboardStyles.MARK);
        return mark;
    }

    private static void play(Element video, String uuid) {
        if (uuid == null) {
            video.removeAttribute("src");
        } else {
            video.setAttribute("src", new ResourceStreamHandler(uuid));
        }
    }
}
