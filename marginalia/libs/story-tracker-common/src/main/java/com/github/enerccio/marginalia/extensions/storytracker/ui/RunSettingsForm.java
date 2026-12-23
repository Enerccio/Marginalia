package com.github.enerccio.marginalia.extensions.storytracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.extensions.storytracker.llm.LoreMode;
import com.github.enerccio.marginalia.extensions.storytracker.llm.TrackerModels;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasEnabled;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

import static com.github.enerccio.marginalia.extensions.storytracker.ui.StoryTrackerLocalization.*;

/**
 * The settings of how a tracker reads the story of a book ({@link RunSettings}): by itself or not, reviewed or not, how many parts at
 * once, the tidy, the lorebook, the model; and the settings new books start with. Every change is stored at once. A tracker with
 * more settings puts its fields among these ({@link #insertAfter}); the view gives the form (or what it is in) its width.
 */
@Configurable(preConstruction = true)
public class RunSettingsForm extends VerticalLayout {

    /** What the tracker brings to the form. */
    public interface Tracker {

        /** Changes the settings of the book as they are stored now, and stores them. */
        void change(Consumer<RunSettings> change);

        /** The tooltip of <b>Process new parts automatically</b>. */
        String automaticHint();

        /** The tooltip of <b>Ask before applying</b>. */
        String askHint();

        /** The tooltip of <b>Use these settings for new books</b>. */
        default String bookDefaultsHint() {
            return T.localized(A_BOOK_WHERE_THE_TRACKER_WAS_NEVER_USED_STARTS_WITH_THEM);
        }

        /** Whether the user saved settings for new books. */
        boolean hasBookDefaults();

        /** The settings of this book are the ones new books start with. */
        void saveBookDefaults() throws Exception;

        void clearBookDefaults() throws Exception;
    }

    @Autowired
    private Localization loc;

    private final Tracker tracker;
    private final Checkbox auto;
    private final Checkbox ask;
    private final IntegerField parts;
    private final Checkbox autoTidy;
    private final IntegerField tidyEvery;
    private final Select<LoreMode> lore = new Select<>();
    private final ComboBox<AI> model;
    private final ComboBox<Protocol> protocol;

    /** @param settings the settings of the book now */
    public RunSettingsForm(RunSettings settings, TrackerModels models, Tracker tracker) {
        this.tracker = tracker;
        setPadding(false);
        setSpacing(false);

        auto = checkbox(PROCESS_NEW_PARTS_AUTOMATICALLY, settings.isAutoProcess(), RunSettings::setAutoProcess);
        auto.setTooltipText(tracker.automaticHint());
        ask = checkbox(ASK_BEFORE_APPLYING, settings.isAskBeforeApplying(), RunSettings::setAskBeforeApplying);
        ask.setTooltipText(tracker.askHint());
        parts = number(PARTS_PER_RUN, settings.getPartsPerRun(), RunSettings::setPartsPerRun);
        autoTidy = checkbox(TIDY_AUTOMATICALLY, settings.isAutoTidy(), RunSettings::setAutoTidy);
        autoTidy.setTooltipText(T.localized(AT_THE_END_OF_A_RUN_THAT_APPLIES_ITS_CHANGES));
        tidyEvery = number(TIDY_AFTER_N_PARTS, settings.getTidyEveryParts(), RunSettings::setTidyEveryParts);
        tidyEvery.setHelperText(T.localized(THE_TIDY_READS_THIS_MANY_OF_THE_LAST_PARTS));

        lore.setLabel(T.localized(LOREBOOK_FOR_THE_MODEL));
        lore.setItems(LoreMode.RESOLVE, LoreMode.WHOLE, LoreMode.NONE);
        lore.setItemLabelGenerator(mode -> T.localized(switch (mode) {
            case RESOLVE -> ENTRIES_THE_PARTS_ACTIVATE;
            case WHOLE -> THE_WHOLE_LOREBOOK;
            case NONE -> NO_LOREBOOK;
        }));
        lore.setValue(settings.getLoreMode());
        lore.setWidthFull();
        lore.addValueChangeListener(e -> {
            if (e.getValue() != null) {
                tracker.change(s -> s.setLoreMode(e.getValue()));
            }
        });

        model = new ComboBox<>(T.localized(MODEL_FOR_THE_EXTRACTION));
        protocol = new ComboBox<>(T.localized(PROTOCOL_FOR_THE_EXTRACTION));
        try {
            fill(model, models.availableModels(), AI::getName, ai -> ai.getUuid().equals(settings.getAiUuid()));
            fill(protocol, models.availableProtocols(), Protocol::getName, p -> p.getUuid().equals(settings.getProtocolUuid()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        model.addValueChangeListener(e -> tracker.change(s -> s.setAiUuid(e.getValue() == null ? null : e.getValue().getUuid())));
        protocol.addValueChangeListener(e -> tracker.change(s -> s.setProtocolUuid(e.getValue() == null ? null : e.getValue().getUuid())));

        add(auto, ask, parts, autoTidy, tidyEvery, lore, model, protocol, createBookDefaults());
    }

    public Checkbox automatic() {
        return auto;
    }

    public Checkbox ask() {
        return ask;
    }

    public Checkbox tidyAutomatically() {
        return autoTidy;
    }

    public IntegerField tidyEvery() {
        return tidyEvery;
    }

    /** Puts the fields of a tracker after one of the form, in this order. */
    public void insertAfter(Component field, Component... fields) {
        int at = indexOf(field) + 1;
        for (Component added : fields) {
            addComponentAtIndex(at++, added);
        }
    }

    /** Whether the story is read with the model: without it only <b>Process new parts automatically</b> means something. */
    public void setReadsWithModel(boolean reads) {
        for (HasEnabled field : List.<HasEnabled>of(ask, parts, autoTidy, tidyEvery, lore, model, protocol)) {
            field.setEnabled(reads);
        }
    }

    private interface Setter<V> {
        void set(RunSettings settings, V value);
    }

    private Checkbox checkbox(String label, boolean value, Setter<Boolean> setter) {
        Checkbox box = new Checkbox(T.localized(label), value);
        box.addValueChangeListener(e -> tracker.change(s -> setter.set(s, e.getValue())));
        return box;
    }

    private IntegerField number(String label, int value, Setter<Integer> setter) {
        IntegerField field = new IntegerField(T.localized(label));
        field.setMin(1);
        field.setStepButtonsVisible(true);
        field.setValue(value);
        field.setWidthFull();
        field.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 1) {
                tracker.change(s -> setter.set(s, e.getValue()));
            }
        });
        return field;
    }

    private static <V> void fill(ComboBox<V> box, List<V> items, ItemLabelGenerator<V> label,
                                 Predicate<V> selected) {
        box.setPlaceholder(T.localized(THE_MODEL_OF_THE_BOOK));
        box.setWidthFull();
        box.setClearButtonVisible(true);
        box.setItems(items);
        box.setItemLabelGenerator(label);
        items.stream().filter(selected).findFirst().ifPresent(box::setValue);
    }

    /** Saves the settings of this book as the ones a book starts with where the tracker was never used, or forgets them. */
    private Div createBookDefaults() {
        Button use = new Button(T.localized(USE_THESE_SETTINGS_FOR_NEW_BOOKS), Solid.FLOPPY_DISK.create());
        use.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        use.setTooltipText(tracker.bookDefaultsHint());
        Button forget = new Button(T.localized(FORGET_THE_SETTINGS_FOR_NEW_BOOKS), Solid.XMARK.create());
        forget.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        forget.setEnabled(tracker.hasBookDefaults());
        use.addClickListener(_ -> {
            try {
                tracker.saveBookDefaults();
                forget.setEnabled(true);
                Notification.success(T.localized(NEW_BOOKS_START_WITH_THESE_SETTINGS));
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
        forget.addClickListener(_ -> {
            try {
                tracker.clearBookDefaults();
                forget.setEnabled(false);
                Notification.success(T.localized(NEW_BOOKS_START_WITH_THE_BUILT_IN_SETTINGS));
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
        return new Div(use, forget);
    }
}
