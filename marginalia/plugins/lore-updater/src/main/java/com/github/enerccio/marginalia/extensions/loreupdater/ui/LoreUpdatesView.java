package com.github.enerccio.marginalia.extensions.loreupdater.ui;

import com.github.enerccio.marginalia.extensions.loreupdater.service.MainText;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIUpdateThrottle;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.loreupdater.model.EntryLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LayerLogEntry;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreVersion;
import com.github.enerccio.marginalia.extensions.loreupdater.model.VersionSource;
import com.github.enerccio.marginalia.extensions.loreupdater.service.LoreUpdaterService;
import com.github.enerccio.marginalia.extensions.loreupdater.service.LoreUpdaterService.Proposal;
import com.github.enerccio.marginalia.extensions.loreupdater.service.LoreUpdaterService.Reading;
import com.github.enerccio.marginalia.extensions.loreupdater.service.Versions;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.Checkpoint;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.TrackerCheckpoints;
import com.github.enerccio.marginalia.extensions.storytracker.llm.Live;
import com.github.enerccio.marginalia.extensions.storytracker.llm.TrackerModels;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ChangeLogPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.CheckpointsPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ReviewDialog;
import com.github.enerccio.marginalia.extensions.storytracker.ui.StoryTrackerLocalization;
import com.github.enerccio.marginalia.extensions.storytracker.ui.UiAccess;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.web.context.request.RequestAttributes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.github.enerccio.marginalia.extensions.loreupdater.LoreUpdaterLocalization.*;

/**
 * The Lore updates tab of the story view: the entries the book keeps versions of, each with its versions on the active branch (and
 * on other branches), the entry's own text, the differences between them, editing and writing a version into the entry; a reading
 * of the story by the model, which proposes new versions for review; the log of the changes and the checkpoints of the readings.
 */
@Configurable
public class LoreUpdatesView extends VerticalLayout {

    /** The last characters of the answer shown while the model writes. */
    private static final int STREAM_TAIL = 600;

    @Autowired
    private Localization loc;

    private final Manuscript manuscript;
    private final LoreUpdaterService service;
    private final VerticalLayout content = new VerticalLayout();
    private final Set<String> openedEntries = new HashSet<>();
    private final Runnable changeRefresh = UiAccess.coalesced(this, this::refresh);

    private Runnable changeRegistration;
    private Map<String, Integer> positions = new HashMap<>();
    private boolean settingsOpen;
    private boolean logOpen;
    private boolean checkpointsOpen;

    private Thread worker;
    private UIUpdateThrottle throttle;
    private Div stream;

    public LoreUpdatesView(Manuscript manuscript, LoreUpdaterService service) {
        this.manuscript = manuscript;
        this.service = service;
        setSizeFull();
        setPadding(false);
        content.setPadding(true);
        content.setSpacing(true);
        Scroller scroller = new Scroller(content);
        scroller.setSizeFull();
        add(scroller);
        refresh();
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        // the Lore tab and the readings store the versions behind the back of the view
        changeRegistration = service.onChange(manuscript, changeRefresh);
        refresh();
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        if (changeRegistration != null) {
            changeRegistration.run();
            changeRegistration = null;
        }
        super.onDetach(detachEvent);
    }

    private void refresh() {
        content.removeAll();
        LoreLayer layer;
        List<Part> branch;
        try {
            layer = service.load(manuscript);
            branch = service.parts(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        List<String> uuids = branch.stream().map(Part::uuid).toList();
        positions = new HashMap<>(Versions.positions(uuids));

        content.add(createReadingBar(layer, branch));
        if (stream != null) {
            content.add(stream);
        }
        content.add(createSettings(layer));
        content.add(createTrackRow(layer));

        if (layer.getEntries().isEmpty()) {
            Span empty = new Span(T.localized(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET));
            empty.addClassName(CssStyles.TEXT_SECONDARY);
            content.add(empty);
        }
        for (EntryLayer entry : layer.getEntries()) {
            content.add(createEntry(entry, uuids));
        }

        Component log = ChangeLogPanel.create(layer.getChangeLog(), this::describe, entry -> service.canRevert(manuscript, layer, entry),
                this::revert, logOpen, opened -> logOpen = opened);
        if (log != null) {
            content.add(log);
        }
        try {
            Component checkpoints = CheckpointsPanel.create(service.checkpoints(manuscript, branch), false, worker == null,
                    this::restoreCheckpoint, checkpointsOpen, opened -> checkpointsOpen = opened);
            if (checkpoints != null) {
                content.add(checkpoints);
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    // --- the reading ---

    private Component createReadingBar(LoreLayer layer, List<Part> branch) {
        Integer read = layer.getCheckedUntil() == null ? Integer.valueOf(0) : positions.get(layer.getCheckedUntil());
        Span status = new Span(read == null ? T.localized(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH)
                : T.localized(READ_D_OF_D_PARTS).formatted(read, branch.size()));
        status.addClassName(CssStyles.TEXT_SECONDARY);
        Button action;
        if (worker != null) {
            action = new Button(T.localized(STOP), Solid.STOP.create(), _ -> stop());
            action.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_SMALL);
        } else {
            action = new Button(T.localized(READ_THE_STORY), Solid.BOOK_OPEN.create(), _ -> startReading());
            action.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);
            action.setTooltipText(T.localized(THE_MODEL_READS_THE_PARTS_NOT_READ_YET));
        }
        HorizontalLayout bar = new HorizontalLayout(action, status);
        bar.setAlignItems(FlexComponent.Alignment.CENTER);
        bar.addClassName(CssStyles.FLEX_WRAP);
        return bar;
    }

    private void startReading() {
        Reading reading;
        try {
            reading = service.prepare(manuscript);
        } catch (IllegalStateException e) {
            Notification.warning(T.localized(CHOOSE_A_MODEL_FOR_THE_READING));
            return;
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        if (reading == null) {
            Notification.success(T.localized(EVERY_PART_HAS_BEEN_READ));
            return;
        }
        UI ui = UI.getCurrent();
        RequestAttributes attributes = ThreadCopyRequestAttributes.create();
        throttle = new UIUpdateThrottle(ui);
        stream = new Div();
        stream.addClassNames(CssStyles.PRE_WRAP, CssStyles.TEXT_SECONDARY, CssStyles.WRAP_ANYWHERE);
        stream.setText(T.localized(THE_MODEL_READS_PARTS_D_TO_D).formatted(reading.parts().getFirst().number(), reading.parts().getLast().number()));
        StringBuilder answer = new StringBuilder();
        Live live = new Live() {
            @Override
            public void chunk(boolean reasoning, String piece) {
                if (reasoning) {
                    return;
                }
                String tail;
                synchronized (answer) {
                    answer.append(piece);
                    tail = answer.length() > STREAM_TAIL ? "…" + answer.substring(answer.length() - STREAM_TAIL) : answer.toString();
                }
                throttle.update(() -> {
                    if (stream != null) {
                        stream.setText(tail);
                    }
                });
            }

            @Override
            public void started() {
                synchronized (answer) {
                    answer.setLength(0);
                }
            }
        };
        worker = Thread.ofVirtual().name(LoreUpdaterService.SOURCE + "-reading").start(() -> {
            try (InRequestScope _ = new InRequestScope(attributes)) {
                List<Proposal> proposals = service.ask(manuscript, reading, live);
                UiAccess.run(ui, () -> {
                    finished();
                    review(reading, proposals);
                });
            } catch (InterruptedException e) {
                UiAccess.run(ui, this::finished);
            } catch (Exception e) {
                UiAccess.run(ui, () -> {
                    finished();
                    if (Thread.currentThread().isInterrupted() || e.getCause() instanceof InterruptedException) {
                        return;
                    }
                    Notification.error(T.localized(THE_READING_FAILED_S).formatted(StringUtils.defaultString(e.getMessage(), e.getClass().getSimpleName())));
                });
            }
        });
        refresh();
    }

    private void stop() {
        if (worker != null) {
            worker.interrupt();
        }
        finished();
    }

    private void finished() {
        if (throttle != null) {
            throttle.cancel();
            throttle = null;
        }
        worker = null;
        stream = null;
        refresh();
    }

    /** The proposals for review; Apply stores the checked ones and moves the reading on. */
    private void review(Reading reading, List<Proposal> proposals) {
        List<ProposalRow> rows = proposals.stream().map(ProposalRow::new).toList();
        Runnable apply = () -> {
            try {
                List<Proposal> accepted = new ArrayList<>();
                for (ProposalRow row : rows) {
                    if (row.isApply()) {
                        accepted.add(row.accepted());
                    }
                }
                service.apply(manuscript, reading, accepted);
                if (reading.remainingParts() > 0) {
                    Notification.success(T.localized(D_PARTS_ARE_LEFT_TO_READ).formatted(reading.remainingParts()));
                }
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
            refresh();
        };
        if (rows.isEmpty()) {
            // nothing changed: the parts count as read
            apply.run();
            Notification.success(T.localized(THE_STORY_CHANGED_NO_ENTRY));
            return;
        }
        new ReviewDialog(T.localized(NEW_VERSIONS_OF_THE_LORE), T.localized(THE_CHECKED_TEXTS_BECOME_VERSIONS), rows, null,
                T.localized(AN_UNCHECKED_TEXT_IS_LEFT_OUT), List.of(), true, apply, () -> {
        }).open();
    }

    /** A proposal in the review: the difference, and the text that can be edited before it is applied. */
    private static final class ProposalRow implements ReviewDialog.Row {
        private final Proposal proposal;
        private final com.vaadin.flow.component.textfield.TextArea text;
        private boolean apply = true;

        ProposalRow(Proposal proposal) {
            this.proposal = proposal;
            this.text = new com.vaadin.flow.component.textfield.TextArea();
            text.setValue(proposal.after());
            text.setWidthFull();
        }

        Proposal accepted() {
            return new Proposal(proposal.entryUuid(), proposal.lorebookUuid(), proposal.name(), proposal.before(),
                    StringUtils.defaultIfBlank(text.getValue(), proposal.after()), proposal.partUuid(), proposal.partNumber(), proposal.reason());
        }

        @Override
        public String group() {
            return proposal.entryUuid();
        }

        @Override
        public String groupTitle() {
            return proposal.name();
        }

        @Override
        public boolean isApply() {
            return apply;
        }

        @Override
        public void setApply(boolean apply) {
            this.apply = apply;
        }

        @Override
        public String label() {
            return T.localized(PART_D).formatted(proposal.partNumber());
        }

        @Override
        public boolean negative() {
            return false;
        }

        @Override
        public Component body() {
            com.github.enerccio.llm.commons.ui.widgets.WordDiffView diff =
                    new com.github.enerccio.llm.commons.ui.widgets.WordDiffView(T.localized(THE_TEXTS_ARE_THE_SAME));
            diff.show(proposal.before(), proposal.after());
            text.addValueChangeListener(e -> diff.show(proposal.before(), e.getValue()));
            Details edit = new Details(T.localized(EDIT_THE_TEXT), text);
            VerticalLayout body = new VerticalLayout(diff, edit);
            body.setPadding(false);
            body.setSpacing(false);
            return body;
        }

        @Override
        public String evidence() {
            return StringUtils.defaultString(proposal.reason());
        }

        @Override
        public int messageNumber() {
            return proposal.partNumber();
        }

        @Override
        public boolean evidenceFound() {
            return true;
        }
    }

    // --- the settings and the entries ---

    private Component createSettings(LoreLayer layer) {
        ComboBox<AI> model = new ComboBox<>(T.localized(MODEL_FOR_THE_READING));
        ComboBox<Protocol> protocol = new ComboBox<>(T.localized(PROTOCOL_FOR_THE_READING));
        model.setPlaceholder(T.localized(THE_MODEL_OF_THE_BOOK));
        protocol.setPlaceholder(T.localized(THE_MODEL_OF_THE_BOOK));
        try {
            TrackerModels models = new TrackerModels();
            List<AI> ais = models.availableModels();
            model.setItems(ais);
            model.setItemLabelGenerator(AI::getName);
            ais.stream().filter(ai -> ai.getUuid().equals(layer.getAiUuid())).findFirst().ifPresent(model::setValue);
            List<Protocol> protocols = models.availableProtocols();
            protocol.setItems(protocols);
            protocol.setItemLabelGenerator(Protocol::getName);
            protocols.stream().filter(p -> p.getUuid().equals(layer.getProtocolUuid())).findFirst().ifPresent(protocol::setValue);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        model.setWidthFull();
        protocol.setWidthFull();
        Runnable save = () -> {
            try {
                service.setModel(manuscript, model.getValue() == null ? null : model.getValue().getUuid(),
                        protocol.getValue() == null ? null : protocol.getValue().getUuid());
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        };
        model.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                save.run();
            }
        });
        protocol.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                save.run();
            }
        });
        Button fromStart = new Button(T.localized(READ_FROM_THE_START), _ -> ConfirmDialog.show(T.localized(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART), () -> {
            try {
                service.readFromStart(manuscript);
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }));
        fromStart.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        fromStart.setEnabled(worker == null && layer.getCheckedUntil() != null);
        VerticalLayout box = new VerticalLayout(model, protocol, fromStart);
        box.setPadding(false);
        box.setSpacing(false);
        Details details = new Details(T.localized(SETTINGS), box);
        details.setOpened(settingsOpen);
        details.addOpenedChangeListener(e -> settingsOpen = e.isOpened());
        details.setWidthFull();
        return details;
    }

    /** Choosing an entry of the book's lorebooks to keep versions of. */
    private Component createTrackRow(LoreLayer layer) {
        ComboBox<LorebookEntry> entries = new ComboBox<>();
        entries.setPlaceholder(T.localized(AN_ENTRY_OF_THE_LOREBOOK));
        entries.setItemLabelGenerator(LorebookEntry::getName);
        entries.setWidthFull();
        Map<String, Lorebook> lorebookOf = new HashMap<>();
        try {
            List<LorebookEntry> items = new ArrayList<>();
            for (Map.Entry<Lorebook, List<LorebookEntry>> lorebook : service.bookEntries(manuscript).entrySet()) {
                for (LorebookEntry entry : lorebook.getValue()) {
                    if (layer.find(entry.getUuid()) == null) {
                        items.add(entry);
                        lorebookOf.put(entry.getUuid(), lorebook.getKey());
                    }
                }
            }
            entries.setItems(items);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        Button keep = new Button(T.localized(KEEP_VERSIONS), Solid.PLUS.create(), _ -> {
            LorebookEntry entry = entries.getValue();
            if (entry == null) {
                return;
            }
            try {
                openedEntries.add(entry.getUuid());
                service.track(manuscript, entry, lorebookOf.get(entry.getUuid()));
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
        keep.addThemeVariants(ButtonVariant.LUMO_SMALL);
        keep.setTooltipText(T.localized(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK));
        HorizontalLayout row = new HorizontalLayout(entries, keep);
        row.setWidthFull();
        row.setAlignItems(FlexComponent.Alignment.BASELINE);
        row.setFlexGrow(1, entries);
        return row;
    }

    private Component createEntry(EntryLayer entry, List<String> branch) {
        String base = baseText(entry);
        List<LoreVersion> on = Versions.onBranch(entry, branch);
        List<LoreVersion> off = Versions.offBranch(entry, branch);
        LoreVersion holding = on.isEmpty() ? null : on.getLast();

        VerticalLayout rows = new VerticalLayout();
        rows.setPadding(false);
        rows.setSpacing(false);
        if (base == null) {
            Span gone = new Span(T.localized(THE_ENTRY_IS_GONE));
            gone.addClassName(CssStyles.TEXT_SECONDARY);
            rows.add(gone);
        } else {
            rows.add(createBaseRow(entry, base, holding == null));
        }
        // newest first: the one that holds now on top
        for (int i = on.size() - 1; i >= 0; i--) {
            LoreVersion version = on.get(i);
            LoreVersion previous = i > 0 ? on.get(i - 1) : null;
            rows.add(createVersionRow(entry, version, previous == null ? base : previous.getText(), base, version == holding));
        }
        if (!off.isEmpty()) {
            VerticalLayout others = new VerticalLayout();
            others.setPadding(false);
            others.setSpacing(false);
            off.forEach(version -> others.add(createVersionRow(entry, version, null, base, false)));
            rows.add(new Details(T.localized(ON_OTHER_BRANCHES_D).formatted(off.size()), others));
        }

        String current = holding != null ? holding.getText() : base;
        Button add = new Button(T.localized(NEW_VERSION_HERE), Solid.PLUS.create(), _ ->
                VersionDialogs.edit(T.localized(NEW_VERSION_AFTER_PART_D).formatted(branch.size()), StringUtils.defaultString(current), text -> {
                    try {
                        service.addVersion(manuscript, entry.getEntryUuid(), text, branch.isEmpty() ? null : branch.getLast());
                    } catch (Exception e) {
                        UIUtils.internalServerError(loc, e);
                    }
                }));
        add.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        add.setTooltipText(T.localized(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART));
        Button untrack = new Button(T.localized(STOP_KEEPING_VERSIONS), Solid.TRASH.create(), _ ->
                ConfirmDialog.show(T.localized(STOP_KEEPING_VERSIONS_OF_S).formatted(entry.getName()), () -> {
                    try {
                        service.untrack(manuscript, entry.getEntryUuid());
                    } catch (Exception e) {
                        UIUtils.internalServerError(loc, e);
                    }
                }));
        untrack.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ERROR);
        HorizontalLayout actions = new HorizontalLayout(add, untrack);
        actions.addClassName(CssStyles.FLEX_WRAP);
        rows.add(actions);

        String summary = holding == null ? T.localized(S_THE_ENTRY_S_OWN_TEXT).formatted(entry.getName())
                : T.localized(S_D_VERSIONS).formatted(entry.getName(), on.size());
        Details details = new Details(summary, rows);
        details.setWidthFull();
        details.setOpened(openedEntries.contains(entry.getEntryUuid()));
        details.addOpenedChangeListener(e -> {
            if (e.isOpened()) {
                openedEntries.add(entry.getEntryUuid());
            } else {
                openedEntries.remove(entry.getEntryUuid());
            }
        });
        return details;
    }

    /** The entry's own text, {@code null} when the entry is gone. */
    private String baseText(EntryLayer entry) {
        try {
            LorebookEntry stored = service.entry(entry.getEntryUuid());
            return stored == null ? null : MainText.of(stored);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return null;
        }
    }

    private Component createBaseRow(EntryLayer entry, String base, boolean holds) {
        Span label = new Span(T.localized(THE_ENTRY_S_OWN_TEXT));
        if (holds) {
            label.addClassName(CssStyles.TEXT_BOLD);
        }
        Button show = smallButton(Solid.EYE, T.localized(SHOW), () -> VersionDialogs.show(entry.getName(), base));
        return row(label, show);
    }

    /**
     * @param previous the text before the version on the branch ({@code null} for a version of another branch)
     * @param base     the entry's own text, {@code null} when the entry is gone
     */
    private Component createVersionRow(EntryLayer entry, LoreVersion version, String previous, String base, boolean holds) {
        Integer position = version.getPartUuid() == null ? Integer.valueOf(0) : positions.get(version.getPartUuid());
        String where = position == null ? T.localized(ANOTHER_BRANCH) : position == 0 ? T.localized(FROM_THE_START) : T.localized(PART_D).formatted(position);
        String who = version.getSource() == VersionSource.MODEL ? T.localized(BY_THE_MODEL) : T.localized(EDITED);
        Span label = new Span(where + " · " + who + (StringUtils.isBlank(version.getReason()) ? "" : " · " + version.getReason()));
        label.addClassName(CssStyles.WRAP_ANYWHERE);
        if (holds) {
            label.addClassName(CssStyles.TEXT_BOLD);
            label.setTitle(T.localized(THE_TURNS_USE_THIS_VERSION_NOW));
        }
        List<Component> buttons = new ArrayList<>();
        buttons.add(smallButton(Solid.EYE, T.localized(SHOW), () -> VersionDialogs.show(entry.getName(), version.getText())));
        if (previous != null) {
            buttons.add(smallButton(Solid.CODE_COMPARE, T.localized(DIFFERENCE_FROM_THE_PREVIOUS_VERSION),
                    () -> VersionDialogs.diff(T.localized(S_PREVIOUS_THIS_VERSION).formatted(entry.getName()), previous, version.getText())));
        }
        if (base != null) {
            buttons.add(smallButton(Solid.CODE_BRANCH, T.localized(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT),
                    () -> VersionDialogs.diff(T.localized(S_ENTRY_THIS_VERSION).formatted(entry.getName()), base, version.getText())));
        }
        buttons.add(smallButton(Solid.PEN, T.localized(EDIT), () -> VersionDialogs.edit(entry.getName(), version.getText(), text -> {
            try {
                service.changeVersion(manuscript, entry.getEntryUuid(), version.getId(), text);
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        })));
        if (base != null) {
            buttons.add(smallButton(Solid.FILE_IMPORT, T.localized(WRITE_INTO_THE_ENTRY), () -> ConfirmDialog.show(
                    T.localized(service.keepsHistory() ? WRITE_THIS_VERSION_INTO_S_HISTORY : WRITE_THIS_VERSION_INTO_S).formatted(entry.getName()), () -> {
                        try {
                            if (!service.bake(manuscript, entry.getEntryUuid(), version.getId())) {
                                Notification.warning(T.localized(THE_ENTRY_IS_GONE));
                            }
                        } catch (Exception e) {
                            UIUtils.internalServerError(loc, e);
                        }
                    })));
        }
        buttons.add(smallButton(Solid.TRASH, T.localized(DELETE), () -> {
            try {
                service.deleteVersion(manuscript, entry.getEntryUuid(), version.getId());
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }));
        return row(label, buttons.toArray(Component[]::new));
    }

    private static Button smallButton(Solid icon, String tooltip, Runnable action) {
        Button button = new Button(icon.create(), _ -> action.run());
        button.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY_INLINE);
        button.setTooltipText(tooltip);
        button.setAriaLabel(tooltip);
        return button;
    }

    private static Component row(Component label, Component... buttons) {
        HorizontalLayout actions = new HorizontalLayout(buttons);
        actions.setSpacing(false);
        actions.addClassName(CssStyles.MARGIN_LEFT_AUTO);
        HorizontalLayout row = new HorizontalLayout(label, actions);
        row.setWidthFull();
        row.setAlignItems(FlexComponent.Alignment.CENTER);
        row.addClassName(CssStyles.FLEX_WRAP);
        return row;
    }

    // --- the log and the checkpoints ---

    /** A line of the log: "Aldric, part 12: new version (the model)", "Aldric: written into the entry". */
    private String describe(LayerLogEntry entry) {
        Integer position = entry.getMessageUuid() == null ? null : positions.get(entry.getMessageUuid());
        String where = position == null ? "" : " (" + T.localized(PART_D).formatted(position) + ")";
        String what = switch (entry.getAction()) {
            case ADDED -> T.localized(NEW_VERSION);
            case CHANGED -> T.localized(VERSION_EDITED);
            case DELETED -> T.localized(VERSION_DELETED);
            case BAKED -> T.localized(WRITTEN_INTO_THE_ENTRY);
        };
        return entry.getCharacterName() + where + ": " + what;
    }

    private void revert(LayerLogEntry entry) {
        try {
            TrackerChangeLog.Outcome outcome = service.revert(manuscript, entry.getId());
            if (outcome != TrackerChangeLog.Outcome.REVERTED) {
                Notification.warning(T.localized(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK));
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        refresh();
    }

    private void restoreCheckpoint(Checkpoint checkpoint) {
        if (worker != null) {
            return;
        }
        try {
            TrackerCheckpoints.Restore outcome = service.restoreCheckpoint(manuscript, checkpoint.id());
            switch (outcome) {
                case RESTORED -> Notification.success(CheckpointsPanel.restoredMessage(checkpoint, positions.getOrDefault(checkpoint.partUuid(), 0)));
                case NOT_ON_BRANCH -> Notification.warning(StoryTrackerLocalization.T.localized(
                        StoryTrackerLocalization.THE_PART_OF_THE_CHECKPOINT_IS_NOT_ON_THE_ACTIVE_BRANCH));
                case GONE -> Notification.warning(StoryTrackerLocalization.T.localized(StoryTrackerLocalization.THE_CHECKPOINT_CAN_NOT_BE_READ));
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        refresh();
    }
}
