package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation.EndReason;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Input;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.server.streams.InMemoryUploadHandler;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.BiConsumer;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * Creates a character or edits one. The fields are applied when the character is saved; relationships (shown for an
 * existing character) are added, corrected, locked and moved to the history right away.
 */
public class CharacterDialog extends Dialog {

    private static final long MAX_UPLOAD_BYTES = 10L * 1024 * 1024;

    /**
     * Which way a new relationship goes, seen from the character of the dialog.
     */
    private enum Perspective {
        OUTGOING(CharacterTrackerLocalization.THIS_CHARACTER_OTHER_CHARACTER),
        INCOMING(CharacterTrackerLocalization.OTHER_CHARACTER_THIS_CHARACTER),
        BOTH_WAYS(CharacterTrackerLocalization.BOTH_WAYS);

        private final String label;

        Perspective(String label) {
            this.label = label;
        }
    }

    private final BookEditor editor;
    private final StoryCharacter character;
    private final boolean isNew;

    private String icon;
    private String color;

    private TextField name;
    private TextField tagline;
    private TextArea note;
    private Image iconPreview;
    private Button removeIcon;

    private final Div relations = new Div();
    private boolean historyOpen;
    private Runnable changeRegistration;
    private ComboBox<StoryCharacter> relationOther;
    private TextField relationName;
    private TextField relationTagline;

    /** @param existing the character to edit, {@code null} to create a new one */
    public CharacterDialog(BookEditor editor, StoryCharacter existing) {
        this.editor = editor;
        this.isNew = existing == null;
        this.character = isNew ? new StoryCharacter() : existing;
        this.icon = character.getIcon();
        this.color = CharacterTrackerService.safeColor(character.getColor());

        setHeaderTitle(isNew ? T.localized(NEW_CHARACTER) : T.localized(EDIT_CHARACTER));
        setWidth("640px");
        setMaxWidth("95vw");
        setMaxHeight("90vh");
        setCloseOnOutsideClick(false);
        setCloseOnEsc(false);
        addDialogCloseActionListener(_ -> requestClose());

        VerticalLayout content = new VerticalLayout();
        content.setPadding(false);
        content.add(buildFields());
        if (isNew) {
            content.add(new Span(T.localized(SAVE_THE_CHARACTER_TO_ADD)));
        } else {
            content.add(buildRelations());
        }
        add(content);

        Button save = new Button(T.localized(SAVE), _ -> save());
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        Button cancel = new Button(T.localized(CANCEL), _ -> requestClose());
        getFooter().add(cancel, save);
        DialogShortcuts.submitWith(save, name, tagline, note);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        if (!isNew) {
            changeRegistration = editor.onChange(this::refreshRelations);
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        if (changeRegistration != null) {
            changeRegistration.run();
            changeRegistration = null;
        }
        super.onDetach(detachEvent);
    }

    private Component buildFields() {
        name = new TextField(T.localized(NAME));
        name.setRequiredIndicatorVisible(true);
        name.setWidthFull();
        DialogFocus.onOpen(this, name);
        name.setValue(StringUtils.defaultString(character.getName()));

        tagline = new TextField(T.localized(TAGLINE));
        tagline.setWidthFull();
        tagline.setValue(StringUtils.defaultString(character.getTagline()));

        note = new TextArea(T.localized(NOTE));
        note.setWidthFull();
        note.setMinHeight("120px");
        note.setValue(StringUtils.defaultString(character.getNote()));

        VerticalLayout fields = new VerticalLayout(name, tagline, note, buildIcon(), buildColor());
        fields.setPadding(false);
        return fields;
    }

    private Component buildIcon() {
        iconPreview = new Image();
        iconPreview.setAlt(T.localized(ICON));
        iconPreview.addClassName(CharacterTrackerStyles.ICON);

        InMemoryUploadHandler handler = new InMemoryUploadHandler((_, data) -> {
            try {
                icon = CharacterTrackerService.createIcon(data);
                refreshIcon();
            } catch (IllegalArgumentException e) {
                Notification.error(T.localized(THE_FILE));
            }
        });
        Upload upload = new Upload(handler);
        upload.setAcceptedMimeTypes("image/png", "image/jpeg", "image/gif");
        upload.setMaxFileSize((int) MAX_UPLOAD_BYTES);
        upload.setMaxFiles(1);
        upload.setDropAllowed(true);
        upload.setUploadButton(new Button(T.localized(UPLOAD_ICON), Solid.IMAGE.create()));
        upload.addFileRejectedListener(_ -> Notification.error(T.localized(THE_FILE_IS_NOT_AN_IMAGE)));
        upload.addSucceededListener(_ -> upload.clearFileList());

        removeIcon = new Button(T.localized(REMOVE_ICON), Solid.TRASH.create(), _ -> {
            icon = null;
            refreshIcon();
        });
        removeIcon.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        Span caption = new Span(T.localized(ICON_SCALED_DOWN).formatted(CharacterTrackerService.MAX_ICON_SIZE));
        VerticalLayout layout = new VerticalLayout(caption, new HorizontalLayout(upload, removeIcon), iconPreview);
        layout.setPadding(false);
        layout.setSpacing(false);
        refreshIcon();
        return layout;
    }

    private void refreshIcon() {
        String source = CharacterTrackerService.iconSource(icon);
        iconPreview.setVisible(source != null);
        removeIcon.setVisible(source != null);
        if (source != null) {
            iconPreview.setSrc(source);
        }
    }

    private Component buildColor() {
        Input input = new Input();
        input.setType("color");
        input.setValue(color);
        input.setValueChangeMode(ValueChangeMode.ON_CHANGE);
        input.addClassName(CharacterTrackerStyles.COLOR_INPUT);
        input.addValueChangeListener(e -> color = CharacterTrackerService.safeColor(e.getValue()));

        HorizontalLayout layout = new HorizontalLayout(new Span(T.localized(COLOR)), input);
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        return layout;
    }

    private Component buildRelations() {
        relations.addClassName(CharacterTrackerStyles.RELATIONS);
        refreshRelations();

        VerticalLayout layout = new VerticalLayout(new H4(T.localized(RELATIONSHIPS)), relations, buildNewRelation());
        layout.setPadding(false);
        layout.addClassName(CharacterTrackerStyles.DIALOG_SECTION);
        return layout;
    }

    private Component buildNewRelation() {
        List<StoryCharacter> others = editor.book().sortedCharacters().stream()
                .filter(c -> !c.getUuid().equals(character.getUuid())).toList();

        relationOther = new ComboBox<>(T.localized(SEARCH_CHARACTER));
        relationOther.setItems((c, filter) -> StringUtils.defaultString(c.getName()).toLowerCase(Locale.ROOT)
                .contains(StringUtils.defaultString(filter).toLowerCase(Locale.ROOT)), others);
        relationOther.setItemLabelGenerator(StoryCharacter::getName);
        relationOther.setClearButtonVisible(true);
        relationOther.setWidthFull();

        Select<Perspective> perspective = new Select<>();
        perspective.setLabel(T.localized(DIRECTION));
        perspective.setItems(Perspective.values());
        perspective.setItemLabelGenerator(p -> T.localized(p.label));
        perspective.setValue(Perspective.OUTGOING);
        perspective.setWidthFull();

        relationName = new TextField(T.localized(NAME));
        relationName.setWidthFull();
        relationTagline = new TextField(T.localized(TAGLINE));
        relationTagline.setWidthFull();

        Button add = new Button(T.localized(ADD_RELATIONSHIP), Solid.PLUS.create(), _ -> {
            StoryCharacter target = relationOther.getValue();
            if (target == null || StringUtils.isBlank(relationName.getValue())) {
                Notification.error(T.localized(CHOOSE_A_CHARACTER_AND_ENTER));
                return;
            }
            addRelation(target, perspective.getValue(), relationName.getValue().trim(),
                    StringUtils.trimToEmpty(relationTagline.getValue()));
            relationOther.clear();
            relationName.clear();
            relationTagline.clear();
        });
        add.setEnabled(!others.isEmpty());
        DialogShortcuts.submitWith(add, relationName, relationTagline);
        if (others.isEmpty()) {
            relationOther.setHelperText(T.localized(THERE_IS_NO_OTHER_CHARACTER));
        }

        VerticalLayout layout = new VerticalLayout(add, relationOther, perspective, relationName, relationTagline);
        layout.setPadding(false);
        return layout;
    }

    private void addRelation(StoryCharacter otherCharacter, Perspective perspective, String name, String tagline) {
        CharacterRelation relation = new CharacterRelation();
        relation.setName(name);
        relation.setTagline(tagline);
        switch (perspective) {
            case INCOMING -> {
                relation.setDirection(RelationDirection.SOURCE_TARGET);
                relation.setSourceUuid(otherCharacter.getUuid());
                relation.setTargetUuid(character.getUuid());
            }
            case BOTH_WAYS -> {
                relation.setDirection(RelationDirection.UNIDIRECTIONAL);
                relation.setSourceUuid(character.getUuid());
                relation.setTargetUuid(otherCharacter.getUuid());
            }
            default -> {
                relation.setDirection(RelationDirection.SOURCE_TARGET);
                relation.setSourceUuid(character.getUuid());
                relation.setTargetUuid(otherCharacter.getUuid());
            }
        }
        editor.edit(book -> book.put(relation));
    }

    private void refreshRelations() {
        relations.removeAll();
        CharacterBook book = editor.book();
        for (CharacterRelation relation : book.relationsOf(character)) {
            relations.add(currentRow(relation));
        }
        List<CharacterRelation> past = book.pastRelationsOf(character);
        if (!past.isEmpty()) {
            Div rows = new Div();
            rows.addClassName(CharacterTrackerStyles.RELATIONS);
            past.forEach(relation -> rows.add(pastRow(relation)));
            Details history = new Details(T.localized(HISTORY_N).formatted(past.size()), rows);
            history.setOpened(historyOpen);
            history.addOpenedChangeListener(e -> historyOpen = e.isOpened());
            relations.add(history);
        }
    }

    private Component currentRow(CharacterRelation relation) {
        Integer position = editor.positionOf(relation.getSourceMessage());
        Span source = position == null ? null
                : source(relation.isFromTidy() ? BY_THE_TIDY_PART_N : PART_N,
                relation.isFromTidy() ? WRITTEN_BY_THE_TIDY_AFTER_PART_N : READ_FROM_THE_STORY_IN_PART_N, position);
        Button lock = iconButton(relation.isLocked() ? Solid.LOCK : Solid.LOCK_OPEN, relation.isLocked() ? UNLOCK : LOCK,
                THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, () -> change(relation, (_, r) -> r.setLocked(!relation.isLocked())));
        if (!relation.isLocked()) {
            lock.addThemeVariants(ButtonVariant.LUMO_CONTRAST);
        }
        Button edit = iconButton(Solid.PEN, EDIT_RELATIONSHIP, EDIT_RELATIONSHIP, () -> new RelationDialog(editor, relation).open());
        Button remove = iconButton(Solid.XMARK, REMOVE, NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, () -> change(relation,
                (book, r) -> book.end(r, EndReason.REMOVED, System.currentTimeMillis(), null, null)));
        return row(relation, source, lock, edit, remove);
    }

    private Component pastRow(CharacterRelation relation) {
        boolean tidied = relation.getEndReason() == EndReason.TIDIED;
        Span why = new Span(T.localized(tidied ? TIDIED : relation.getEndReason() == EndReason.REPLACED ? REPLACED : REMOVED));
        why.addClassName(CharacterTrackerStyles.RELATION_SOURCE);
        Integer position = editor.positionOf(relation.getEndedBy());
        if (position != null) {
            why.add(source(PART_N, tidied ? TIDIED_AFTER_PART_N : ENDED_BY_THE_STORY_IN_PART_N, position));
        }
        Button restore = iconButton(Solid.ROTATE_LEFT, RESTORE, MAKE_IT_CURRENT_AGAIN, () -> change(relation, CharacterBook::restore));
        Button delete = iconButton(Solid.TRASH, DELETE_RELATIONSHIP, DELETE_RELATIONSHIP, () -> ConfirmDialog.show(
                T.localized(DELETE_THIS_RELATIONSHIP_FOR_GOOD), () -> change(relation, CharacterBook::delete)));
        return row(relation, why, restore, delete);
    }

    /** Changes the relationship as it is stored now; nothing happens when it is not in the book any more. */
    private void change(CharacterRelation relation, BiConsumer<CharacterBook, CharacterRelation> change) {
        editor.edit(book -> {
            CharacterRelation current = book.relation(relation.getUuid());
            CharacterRelation stored = current != null ? current : book.pastRelation(relation.getUuid());
            if (stored != null) {
                change.accept(book, stored);
            }
        });
    }

    /** "→ Bob: friends, since the war", where it came from and the buttons. */
    private Component row(CharacterRelation relation, Span origin, Button... buttons) {
        Span other = new Span(describeRelation(relation));
        other.addClassName(CharacterTrackerStyles.RELATION_CHARACTER);
        Div text = new Div(other, new Span(relation.describe()));
        text.addClassName(CharacterTrackerStyles.RELATION_TEXT);
        if (origin != null) {
            text.add(origin);
        }
        Div row = new Div(text);
        row.add(buttons);
        row.addClassName(CharacterTrackerStyles.RELATION);
        return row;
    }

    private static Span source(String label, String title, int position) {
        Span source = new Span(T.localized(label).formatted(position));
        source.addClassName(CharacterTrackerStyles.RELATION_SOURCE);
        source.setTitle(T.localized(title).formatted(position));
        return source;
    }

    private static Button iconButton(Solid icon, String label, String hint, Runnable action) {
        Button button = new Button(icon.create(), _ -> action.run());
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        button.setAriaLabel(T.localized(label));
        button.setTooltipText(T.localized(hint));
        return button;
    }

    /**
     * The other character with an arrow: → the opened character targets it, ← it targets the opened
     * character, ↔ unidirectional.
     */
    private String describeRelation(CharacterRelation relation) {
        StoryCharacter other = editor.book().get(relation.otherEnd(character.getUuid()));
        String otherName = other != null ? other.getName() : "?";
        if (relation.getDirection() == RelationDirection.UNIDIRECTIONAL) {
            return "↔ " + otherName;
        }
        return (character.getUuid().equals(relation.getSourceUuid()) ? "→ " : "← ") + otherName;
    }

    /**
     * True when a field differs from the stored character or a relationship was filled in but not added yet.
     * Relationships already added or changed are applied right away and are not counted.
     */
    private boolean hasUnsavedChanges() {
        if (!name.getValue().equals(StringUtils.defaultString(character.getName()))
                || !tagline.getValue().equals(StringUtils.defaultString(character.getTagline()))
                || !note.getValue().equals(StringUtils.defaultString(character.getNote()))
                || !Objects.equals(icon, character.getIcon())
                || !color.equals(CharacterTrackerService.safeColor(character.getColor()))) {
            return true;
        }
        return relationOther != null && (relationOther.getValue() != null
                || StringUtils.isNotEmpty(relationName.getValue())
                || StringUtils.isNotEmpty(relationTagline.getValue()));
    }

    private void requestClose() {
        if (hasUnsavedChanges()) {
            ConfirmDialog.show(T.localized(THERE_ARE_UNSAVED_CHANGES_DISCARD), this::close);
        } else {
            close();
        }
    }

    private void save() {
        if (StringUtils.isBlank(name.getValue())) {
            name.setInvalid(true);
            name.setErrorMessage(T.localized(THE_NAME_IS_REQUIRED));
            return;
        }
        boolean saved = editor.edit(book -> {
            // the relationships and the other characters may have changed meanwhile, the fields are the author's
            StoryCharacter stored = book.get(character.getUuid());
            StoryCharacter target = stored != null ? stored : character;
            target.setName(name.getValue().trim());
            target.setTagline(StringUtils.trimToEmpty(tagline.getValue()));
            target.setNote(StringUtils.defaultString(note.getValue()));
            target.setIcon(icon);
            target.setColor(color);
            book.put(target);
        });
        if (saved) {
            close();
        }
    }
}
