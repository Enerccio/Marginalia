package com.github.enerccio.marginalia.extensions.audiobook.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.audiobook.AudiobookLog;
import com.github.enerccio.marginalia.extensions.audiobook.label.Age;
import com.github.enerccio.marginalia.extensions.audiobook.label.Gender;
import com.github.enerccio.marginalia.extensions.audiobook.model.Actor;
import com.github.enerccio.marginalia.extensions.audiobook.model.Cast;
import com.github.enerccio.marginalia.extensions.audiobook.model.CastExtra;
import com.github.enerccio.marginalia.extensions.audiobook.model.CastMember;
import com.github.enerccio.marginalia.extensions.audiobook.script.VoiceRef;
import com.github.enerccio.marginalia.extensions.audiobook.service.AudiobookService;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;

import java.util.ArrayList;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.audiobook.AudiobookLocalization.*;

/**
 * The cast of a book: the actor that reads the narration, the actor for a speaker nobody knows, and an actor for each character. The actors are the
 * voices of the user (settings); a new one can be made here. The base voices of unnamed speakers (men, women, children) give every speaker the cast
 * does not name a variation of their own; the speakers met so far are listed with their gender and age. The cast is stored with the book by <i>Save</i>.
 */
public class CastDialog extends Dialog {

    private final AudiobookService service;
    private final Manuscript manuscript;
    private final Cast cast;
    private final Runnable saved;

    private final ComboBox<Actor> narrator = actorSelect(T.localized(NARRATOR));
    private final ComboBox<Actor> fallback = actorSelect(T.localized(OTHER_SPEAKERS));
    private final ComboBox<Actor> men = actorSelect(T.localized(OTHER_MEN));
    private final ComboBox<Actor> women = actorSelect(T.localized(OTHER_WOMEN));
    private final ComboBox<Actor> children = actorSelect(T.localized(CHILDREN));
    private final VerticalLayout characters = new VerticalLayout();
    private final List<CharacterRow> rows = new ArrayList<>();
    private final VerticalLayout extras = new VerticalLayout();
    private final List<ExtraRow> extraRows = new ArrayList<>();
    private final Button save = new Button(T.localized(SAVE), e -> save());

    /** @param saved called after the cast is stored */
    public CastDialog(AudiobookService service, Manuscript manuscript, Runnable saved) {
        this.service = service;
        this.manuscript = manuscript;
        this.cast = service.castOf(manuscript);
        this.saved = saved;

        setHeaderTitle(T.localized(CAST));
        // the speech server stays up for the samples while the window is open, from the first sample
        setWidth("min(64em, 95vw)");
        // the characters make it long: the content scrolls between the header and the buttons
        setMaxHeight("92vh");
        setCloseOnOutsideClick(false);

        Span help = new Span(T.localized(THE_CAST_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        Span fallbackHelp = new Span(T.localized(THE_FALLBACK_HELP));
        fallbackHelp.addClassName(CssStyles.HINT_TEXT);

        characters.setPadding(false);
        characters.setSpacing(false);
        cast.getMembers().forEach(this::addCharacter);
        Button addCharacter = new Button(T.localized(ADD_A_CHARACTER), Solid.PLUS.create(), e -> addCharacter(new CastMember()));
        Button addFromBook = new Button(T.localized(ADD_THE_CHARACTERS_OF_THE_BOOK), Solid.USERS.create(), e -> addBookCharacters());
        Button newActor = new Button(T.localized(NEW_ACTOR), Solid.MICROPHONE.create(), e -> newActor(null));

        reloadActors();
        narrator.setValue(service.getSettings().findActor(cast.getNarratorActorId()));
        fallback.setValue(service.getSettings().findActor(cast.getFallbackActorId()));
        HorizontalLayout special = new HorizontalLayout(narrator, previewOf(narrator), fallback, previewOf(fallback));
        special.setAlignItems(FlexComponent.Alignment.END);
        special.setWrap(true);

        men.setValue(service.getSettings().findActor(cast.getMenActorId()));
        women.setValue(service.getSettings().findActor(cast.getWomenActorId()));
        children.setValue(service.getSettings().findActor(cast.getChildrenActorId()));
        // what an unnamed speaker gets depends on every base (and on the fallback)
        for (ComboBox<Actor> base : List.of(men, women, children, fallback, narrator)) {
            base.addValueChangeListener(e -> extraRows.forEach(ExtraRow::showVariation));
        }
        HorizontalLayout bases = new HorizontalLayout(men, previewOf(men), women, previewOf(women), children, previewOf(children));
        bases.setAlignItems(FlexComponent.Alignment.END);
        bases.setWrap(true);
        Span basesHelp = new Span(T.localized(THE_BASE_VOICES_HELP));
        basesHelp.addClassName(CssStyles.HINT_TEXT);
        VerticalLayout basesPart = new VerticalLayout(new H4(T.localized(UNNAMED_SPEAKERS)), basesHelp, bases);
        basesPart.setPadding(false);
        if (!AudiobookService.canMakeShiftedClips()) {
            Span noFfmpeg = new Span(T.localized(SHIFTS_NEED_FFMPEG));
            noFfmpeg.addClassName(CssStyles.HINT_TEXT);
            basesPart.add(noFfmpeg);
        }
        extras.setPadding(false);
        extras.setSpacing(false);
        cast.getExtras().forEach(this::addExtra);
        if (!cast.getExtras().isEmpty()) {
            Span extrasHelp = new Span(T.localized(THE_UNNAMED_SPEAKERS_HELP));
            extrasHelp.addClassName(CssStyles.HINT_TEXT);
            basesPart.add(extrasHelp, extras);
        }

        VerticalLayout content = new VerticalLayout(help, new HorizontalLayout(newActor), special, fallbackHelp, new H4(T.localized(CHARACTERS)),
                characters, new HorizontalLayout(addCharacter, addFromBook), basesPart);
        content.setPadding(false);
        add(content);

        save.addThemeName("primary");
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), save);
    }

    /** A button that has the voice of the actor of the box spoken. */
    private VoicePreview previewOf(ComboBox<Actor> select) {
        VoicePreview preview = new VoicePreview(service, () -> select.getValue() == null ? "" : select.getValue().getVoice(), () -> null);
        select.addValueChangeListener(e -> preview.refresh());
        return preview;
    }

    private static ComboBox<Actor> actorSelect(String label) {
        ComboBox<Actor> select = new ComboBox<>(label);
        // the clear button stands for "not set"
        select.setClearButtonVisible(true);
        select.setPlaceholder(T.localized(NOT_SET));
        select.setItemLabelGenerator(ActorDialog::nameOf);
        select.setRenderer(new com.vaadin.flow.data.renderer.ComponentRenderer<>(ActorDialog::nameWithTagline));
        select.setWidth("16em");
        return select;
    }

    private List<ComboBox<Actor>> selects() {
        List<ComboBox<Actor>> all = new ArrayList<>(List.of(narrator, fallback, men, women, children));
        rows.forEach(r -> all.add(r.actor));
        return all;
    }

    /** Gives every box the actors of the user; each keeps its pick when the actor still exists. */
    private void reloadActors() {
        List<Actor> actors = service.getSettings().getActors();
        for (ComboBox<Actor> select : selects()) {
            Actor picked = select.getValue();
            ActorDialog.setSearchableItems(select, actors);
            select.setValue(picked == null ? null : actors.stream().filter(a -> a.getId().equals(picked.getId())).findFirst().orElse(null));
        }
    }

    /** Opens the dialog of a new actor; the one that is made is put into the box (null for none). */
    private void newActor(ComboBox<Actor> into) {
        new ActorDialog(service, new Actor(), actor -> {
            reloadActors();
            if (into != null) {
                into.setValue(service.getSettings().findActor(actor.getId()));
            }
        }).open();
    }

    private void addCharacter(CastMember member) {
        CharacterRow row = new CharacterRow(member);
        rows.add(row);
        characters.add(row.layout);
    }

    private void addBookCharacters() {
        // a name the cast already resolves (by name, alias or a unique word of a name) is not added again
        Cast shown = new Cast();
        for (CharacterRow row : rows) {
            CastMember probe = new CastMember();
            probe.setName(row.name.getValue());
            probe.setAliases(row.aliases.getValue());
            shown.getMembers().add(probe);
        }
        int added = 0;
        for (String character : service.bookCharacters(manuscript)) {
            if (shown.find(character) == null) {
                CastMember member = new CastMember();
                member.setName(character);
                addCharacter(member);
                shown.getMembers().add(member);
                added++;
            }
        }
        Notification.success(T.localized(CHARACTERS_ADDED).formatted(added));
    }

    private void save() {
        cast.setNarratorActorId(narrator.getValue() == null ? null : narrator.getValue().getId());
        cast.setFallbackActorId(fallback.getValue() == null ? null : fallback.getValue().getId());
        cast.setMenActorId(men.getValue() == null ? null : men.getValue().getId());
        cast.setWomenActorId(women.getValue() == null ? null : women.getValue().getId());
        cast.setChildrenActorId(children.getValue() == null ? null : children.getValue().getId());
        cast.setExtras(extraRows.stream().map(r -> r.extra).toList());
        List<CastMember> members = new ArrayList<>();
        for (CharacterRow row : rows) {
            if (!row.name.getValue().isBlank()) {
                members.add(row.read());
            }
        }
        cast.setMembers(members);
        try {
            service.saveCast(manuscript, cast);
        } catch (RuntimeException e) {
            AudiobookLog.get().warn("The cast could not be stored: {}", e.getMessage(), e);
            Notification.error(T.localized(THE_CAST_COULD_NOT_BE_STORED).formatted(e.getMessage()));
            return;
        }
        saved.run();
        close();
    }

    private void addExtra(CastExtra extra) {
        ExtraRow row = new ExtraRow(extra);
        extraRows.add(row);
        extras.add(row.layout);
        // after it is in the list: the variation is that of the cast as shown (with this speaker's reroll)
        row.showVariation();
    }

    /** The bases of the boxes as they are now (not yet saved): what an unnamed speaker sounds like with them. */
    private Cast shownCast() {
        Cast shown = new Cast();
        shown.setNarratorActorId(narrator.getValue() == null ? null : narrator.getValue().getId());
        shown.setFallbackActorId(fallback.getValue() == null ? null : fallback.getValue().getId());
        shown.setMenActorId(men.getValue() == null ? null : men.getValue().getId());
        shown.setWomenActorId(women.getValue() == null ? null : women.getValue().getId());
        shown.setChildrenActorId(children.getValue() == null ? null : children.getValue().getId());
        shown.setMembers(cast.getMembers());
        shown.setExtras(extraRows.stream().map(r -> r.extra).toList());
        return shown;
    }

    /** The voice of an unnamed speaker with the boxes as they are, null when nobody has a voice for them. */
    private VoiceRef voiceOf(CastExtra extra) {
        return service.extraVoice(manuscript, shownCast(), extra);
    }

    private static String labelOf(Gender gender) {
        return switch (gender) {
            case MALE -> T.localized(MALE);
            case FEMALE -> T.localized(FEMALE);
            case UNKNOWN -> T.localized(UNKNOWN);
        };
    }

    private static String labelOf(Age age) {
        return switch (age) {
            case CHILD -> T.localized(CHILD);
            case TEEN -> T.localized(TEENAGER);
            case ADULT -> T.localized(ADULT);
            case ELDERLY -> T.localized(ELDERLY);
            case UNKNOWN -> T.localized(UNKNOWN);
        };
    }

    /** An unnamed speaker: the name the model gave, the gender and age (changeable), the variation they get, a sample, another variation. */
    private final class ExtraRow {
        private final CastExtra extra;
        private final Select<Gender> gender = new Select<>();
        private final Select<Age> age = new Select<>();
        private final Span variation = new Span();
        private HorizontalLayout layout;
        private VoicePreview preview;

        ExtraRow(CastExtra extra) {
            this.extra = extra;
            Span name = new Span(extra.getName());
            name.setWidth("12em");
            gender.setLabel(T.localized(GENDER));
            gender.setItems(Gender.values());
            gender.setItemLabelGenerator(CastDialog::labelOf);
            gender.setValue(extra.getGender());
            gender.setWidth("9em");
            gender.addValueChangeListener(e -> {
                extra.setGender(e.getValue());
                showVariation();
            });
            age.setLabel(T.localized(AGE));
            age.setItems(Age.values());
            age.setItemLabelGenerator(CastDialog::labelOf);
            age.setValue(extra.getAge());
            age.setWidth("9em");
            age.addValueChangeListener(e -> {
                extra.setAge(e.getValue());
                showVariation();
            });
            variation.addClassName(CssStyles.HINT_TEXT);
            preview = new VoicePreview(service, () -> {
                VoiceRef voice = voiceOf(extra);
                return voice == null ? "" : voice.toString();
            }, () -> null);
            Button another = new Button(Solid.DICE.create(), e -> {
                extra.setReroll(extra.getReroll() + 1);
                showVariation();
            });
            another.setThemeName("tertiary icon");
            another.setTooltipText(T.localized(ANOTHER_VARIATION));
            Button remove = new Button(Solid.TRASH.create(), e -> {
                extraRows.remove(this);
                extras.remove(this.layout);
            });
            remove.setThemeName("tertiary icon");
            remove.setTooltipText(T.localized(REMOVE));
            layout = new HorizontalLayout(name, gender, age, preview, another, remove, variation);
            layout.setAlignItems(FlexComponent.Alignment.CENTER);
            layout.setWrap(true);
        }

        private void showVariation() {
            VoiceRef voice = voiceOf(extra);
            String text = voice == null || voice.shift() == null ? T.localized(THE_BASE_VOICE)
                    : voice.shift().describe(T.localized(FORMANTS), T.localized(TEMPO), T.localized(DARKER), T.localized(BRIGHTER));
            variation.setText(T.localized(VARIATION_OF).formatted(text));
            if (preview != null) {
                preview.refresh();
            }
        }
    }

    /** One character: its name, other names, and the actor that plays it. */
    private final class CharacterRow {
        private final CastMember member;
        private final TextField name = new TextField(T.localized(NAME));
        private final TextField aliases = new TextField(T.localized(OTHER_NAMES));
        private final ComboBox<Actor> actor = actorSelect(T.localized(ACTOR));
        private HorizontalLayout layout;

        CharacterRow(CastMember member) {
            this.member = member;
            name.setValue(member.getName());
            name.setWidth("12em");
            aliases.setValue(member.getAliases());
            aliases.setWidth("12em");
            ActorDialog.setSearchableItems(actor, service.getSettings().getActors());
            actor.setValue(service.getSettings().findActor(member.getActorId()));
            Button remove = new Button(Solid.TRASH.create(), e -> {
                rows.remove(this);
                characters.remove(this.layout);
            });
            remove.setThemeName("tertiary icon");
            remove.setTooltipText(T.localized(REMOVE));
            Button newActor = new Button(Solid.PLUS.create(), e -> newActor(actor));
            newActor.setThemeName("tertiary icon");
            newActor.setTooltipText(T.localized(NEW_ACTOR));
            layout = new HorizontalLayout(name, aliases, actor, previewOf(actor), newActor, remove);
            layout.setAlignItems(FlexComponent.Alignment.END);
            layout.setWrap(true);
            DialogShortcuts.submitWith(save, name, aliases);
        }

        CastMember read() {
            member.setName(name.getValue().strip());
            member.setAliases(aliases.getValue().strip());
            member.setActorId(actor.getValue() == null ? null : actor.getValue().getId());
            return member;
        }
    }
}
