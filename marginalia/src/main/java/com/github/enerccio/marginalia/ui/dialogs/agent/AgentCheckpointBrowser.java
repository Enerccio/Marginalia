package com.github.enerccio.marginalia.ui.dialogs.agent;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.service.CheckpointService;
import com.github.enerccio.marginalia.domain.service.CheckpointService.CheckpointException;
import com.github.enerccio.marginalia.domain.service.agent.CheckpointStore;
import com.github.enerccio.marginalia.domain.service.agent.CheckpointStore.Info;
import com.github.enerccio.marginalia.domain.service.agent.CheckpointText;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.LocalizationKey;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.dialogs.TextInputDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.streams.DownloadResponse;
import com.vaadin.flow.server.streams.InputStreamDownloadCallback;
import com.vaadin.flow.server.streams.InputStreamDownloadHandler;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/**
 * The checkpoints of a run: restore points of its working copy and its workspace. The user sees who made each one (the
 * start of the run, the runner before a round that changes something, or the agent or the user on purpose), saves one,
 * restores one or rewinds to one (the conversation goes back with it), downloads the archive and deletes one. They share a quota; what the agent can do with them is in the
 * checkpoint tools. Saving and restoring change the copy, so they wait until the agent does not work.
 */
@Configurable
@Extendable
public class AgentCheckpointBrowser extends VerticalLayout implements LLMInteract {

    @Autowired
    private Localization loc;

    @Autowired
    private CheckpointService checkpointService;

    private final Supplier<AgentRun> run;
    private final BooleanSupplier busy;
    private final Runnable restored;
    private final Runnable rewound;

    private Grid<Info> grid;
    // a phone shows a checkpoint as a card, see AgentCard
    private boolean phone = UIUtils.isPhone();
    private Span usageLabel;
    private Span emptyLabel;
    private Button saveButton;
    // the checkpoints the conversation can go back to, read with the list
    private Set<String> rewindable = Set.of();
    // what the grid shows now, to leave it alone while nothing changed
    private String shownRows;

    /**
     * @param run      the run whose checkpoints are shown, as it is now; null for none
     * @param busy     whether the agent works now, the copy is then only to look at
     * @param restored called after a checkpoint was restored, the console shows the run again
     */
    public AgentCheckpointBrowser(Supplier<AgentRun> run, BooleanSupplier busy, Runnable restored) {
        this(run, busy, restored, restored);
    }

    /**
     * @param rewound called after the run was rewound: the messages after the checkpoint are marked, the console shows the
     *                transcript again from its start
     */
    public AgentCheckpointBrowser(Supplier<AgentRun> run, BooleanSupplier busy, Runnable restored, Runnable rewound) {
        this.run = run;
        this.busy = busy;
        this.restored = restored;
        this.rewound = rewound;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "help", type = Span.class),
                    @APILocals(name = "refreshButton", type = Button.class),
                    @APILocals(name = "button", type = Button.class),
                    @APILocals(name = "toolbar", type = HorizontalLayout.class)})
    public void create() {
        setSizeFull();
        setPadding(false);
        setSpacing(false);
        addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_AUTO, CssStyles.GAP_S);

        Span help = new Span(loc.getValue(M_L.HELP_AGENT_CHECKPOINTS));
        help.addClassName(CssStyles.HINT_TEXT);
        Button refreshButton = new Button(loc.getValue(L.LABEL_REFRESH), Solid.ARROWS_ROTATE.create(), event -> refresh());
        saveButton = new Button(loc.getValue(M_L.LABEL_SAVE_CHECKPOINT), Solid.FLOPPY_DISK.create(), event ->
                new TextInputDialog.Builder(loc.getValue(M_L.LABEL_SAVE_CHECKPOINT), this::save)
                        .inputMessageLabel(loc.getValue(M_L.LABEL_CHECKPOINT_LABEL)).showCancel(true).build().open());
        for (Button button : List.of(refreshButton, saveButton)) {
            button.addThemeVariants(ButtonVariant.LUMO_SMALL);
        }
        HorizontalLayout toolbar = new HorizontalLayout(saveButton, refreshButton);
        toolbar.setWidthFull();
        toolbar.setWrap(true);
        toolbar.setAlignItems(FlexComponent.Alignment.CENTER);

        grid = new Grid<>();
        grid.setWidthFull();
        grid.addThemeVariants(GridVariant.LUMO_COMPACT);
        if (phone) {
            grid.addThemeVariants(GridVariant.LUMO_NO_BORDER, GridVariant.LUMO_ROW_STRIPES);
            grid.setAllRowsVisible(true);
            grid.addComponentColumn(this::card).setHeader(loc.getValue(M_L.LABEL_AGENT_CHECKPOINTS));
        } else {
            grid.addColumn(Info::id).setHeader(loc.getValue(L.LABEL_NAME)).setFlexGrow(0).setWidth("80px");
            grid.addColumn(info -> loc.getValue(kindText(info))).setHeader(loc.getValue(L.LABEL_TYPE)).setFlexGrow(1);
            grid.addColumn(Info::round).setHeader(loc.getValue(M_L.LABEL_ROUNDS)).setFlexGrow(0).setWidth("80px");
            grid.addColumn(Info::label).setHeader(loc.getValue(M_L.LABEL_CHECKPOINT_LABEL)).setFlexGrow(3);
            grid.addColumn(info -> CheckpointText.bytes(info.bytes())).setHeader(loc.getValue(L.LABEL_SIZE)).setFlexGrow(1);
            grid.addColumn(AgentCheckpointBrowser::created).setHeader(loc.getValue(L.LABEL_CREATED)).setFlexGrow(2);
            grid.addComponentColumn(this::actions).setHeader("").setFlexGrow(0).setWidth("210px");
        }

        usageLabel = new Span();
        usageLabel.addClassNames(CssStyles.HINT_TEXT);
        emptyLabel = new Span(loc.getValue(M_L.MSG_AGENT_CHECKPOINTS_EMPTY));
        emptyLabel.addClassNames(CssStyles.HINT_TEXT);

        add(help, toolbar, grid, emptyLabel, usageLabel);
        refresh();
    }

    private static String created(Info info) {
        return DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT)
                .format(Instant.ofEpochMilli(info.created()).atZone(ZoneId.systemDefault()));
    }

    /**
     * Whether to show the checkpoints as cards: the default is the screen of the user, set it before {@link #create()}.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "phone", type = boolean.class)})
    void setPhone(boolean phone) {
        this.phone = phone;
    }

    // package visible for the tests, like the actions
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "info", type = CheckpointStore.Info.class)})
    Component card(Info info) {
        return AgentCard.of(info.id() + " - " + loc.getValue(kindText(info)), created(info), List.of(
                loc.getValue(M_L.LABEL_ROUNDS) + ": " + info.round() + "   " + loc.getValue(L.LABEL_SIZE) + ": "
                        + CheckpointText.bytes(info.bytes()), StringUtils.defaultString(info.label())), actions(info));
    }

    private static LocalizationKey kindText(Info info) {
        return switch (info.kind()) {
            case START -> M_L.ENUM_CHECKPOINT_START;
            case AUTOMATIC -> M_L.ENUM_CHECKPOINT_AUTOMATIC;
            case MANUAL -> M_L.ENUM_CHECKPOINT_MANUAL;
        };
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "info", type = CheckpointStore.Info.class)},
            locals = {@APILocals(name = "restoreButton", type = Button.class),
                    @APILocals(name = "current", type = AgentRun.class),
                    @APILocals(name = "rewindButton", type = Button.class),
                    @APILocals(name = "downloadButton", type = Button.class),
                    @APILocals(name = "download", type = Anchor.class),
                    @APILocals(name = "deleteButton", type = Button.class),
                    @APILocals(name = "actions", type = HorizontalLayout.class)})
    private Component actions(Info info) {
        boolean working = busy.getAsBoolean();
        Button restoreButton = new Button(Solid.ROTATE_LEFT.create(), event ->
                ConfirmDialog.open(String.format(loc.getValue(M_L.MSG_AGENT_CONFIRM_RESTORE_CHECKPOINT), info.id()),
                        () -> restore(info), () -> {}));
        restoreButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        restoreButton.setTooltipText(loc.getValue(working ? M_L.MSG_AGENT_CHECKPOINT_BUSY : L.LABEL_RESTORE));
        restoreButton.setEnabled(!working);

        AgentRun current = run.get();
        boolean paused = current != null && current.getStatus().isResumable();
        Button rewindButton = new Button(Solid.BACKWARD_STEP.create(), event ->
                ConfirmDialog.open(String.format(loc.getValue(M_L.MSG_AGENT_CONFIRM_REWIND_CHECKPOINT), info.id()),
                        () -> rewind(info), () -> {}));
        rewindButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        rewindButton.setTooltipText(loc.getValue(working ? M_L.MSG_AGENT_CHECKPOINT_BUSY : !paused ? M_L.MSG_AGENT_REWIND_PAUSE_FIRST
                : !rewindable.contains(info.id()) ? M_L.MSG_AGENT_REWIND_UNAVAILABLE : M_L.LABEL_REWIND));
        rewindButton.setEnabled(!working && paused && rewindable.contains(info.id()));

        Button downloadButton = new Button(Solid.DOWNLOAD.create());
        downloadButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        downloadButton.setTooltipText(loc.getValue(L.LABEL_DOWNLOAD));
        Anchor download = new Anchor(new InputStreamDownloadHandler((InputStreamDownloadCallback) downloadEvent -> {
            try {
                Path file = checkpointService.file(run.get(), info.id());
                return new DownloadResponse(Files.newInputStream(file), "checkpoint-" + info.id() + ".zip", "application/zip",
                        Files.size(file));
            } catch (Exception e) {
                throw new IOException(e);
            }
        }), "");
        download.getElement().setAttribute("download", true);
        download.add(downloadButton);

        Button deleteButton = new Button(Solid.TRASH.create(), event ->
                ConfirmDialog.open(loc.getValue(L.MSG_CONFIRM_DELETE), () -> delete(info), () -> {}));
        deleteButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ERROR);
        deleteButton.setTooltipText(loc.getValue(L.LABEL_DELETE));

        HorizontalLayout actions = new HorizontalLayout(restoreButton, rewindButton, download, deleteButton);
        actions.setSpacing(false);
        return actions;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "label", type = String.class)},
            locals = {@APILocals(name = "info", type = CheckpointStore.Info.class),
                    @APILocals(name = "e", type = CheckpointService.CheckpointException.class),
                    @APILocals(name = "e", type = Exception.class)})
    void save(String label) {
        if (isBusy()) {
            return;
        }
        try {
            Info info = checkpointService.makeManual(run.get(), label).checkpoint();
            Notification.success(String.format(loc.getValue(M_L.MSG_AGENT_CHECKPOINT_SAVED), info.id()));
        } catch (CheckpointException e) {
            Notification.warning(String.format(loc.getValue(L.ERROR_AGENT_ACTION_FAILED), e.getMessage()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        refresh();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "info", type = CheckpointStore.Info.class)},
            locals = {@APILocals(name = "result", type = CheckpointService.Restored.class),
                    @APILocals(name = "e", type = CheckpointService.CheckpointException.class),
                    @APILocals(name = "e", type = Exception.class)})
    void restore(Info info) {
        if (isBusy()) {
            return;
        }
        try {
            CheckpointService.Restored result = checkpointService.restore(run.get(), info.id());
            Notification.success(String.format(loc.getValue(M_L.MSG_AGENT_CHECKPOINT_RESTORED), info.id(), result.removedFiles().size()));
            restored.run();
        } catch (CheckpointException e) {
            Notification.warning(String.format(loc.getValue(L.ERROR_AGENT_ACTION_FAILED), e.getMessage()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        refresh();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "info", type = CheckpointStore.Info.class)},
            locals = {@APILocals(name = "result", type = CheckpointService.Rewound.class),
                    @APILocals(name = "e", type = RuntimeException.class),
                    @APILocals(name = "e", type = Exception.class)})
    void rewind(Info info) {
        if (isBusy()) {
            return;
        }
        try {
            CheckpointService.Rewound result = checkpointService.rewind(run.get(), info.id());
            Notification.success(String.format(loc.getValue(M_L.MSG_AGENT_CHECKPOINT_REWOUND), info.id(), result.forgotten(),
                    result.restored().removedFiles().size()));
            rewound.run();
        } catch (CheckpointException | IllegalStateException e) {
            Notification.warning(String.format(loc.getValue(L.ERROR_AGENT_ACTION_FAILED), e.getMessage()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        refresh();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "info", type = CheckpointStore.Info.class)},
            locals = {@APILocals(name = "e", type = CheckpointService.CheckpointException.class),
                    @APILocals(name = "e", type = Exception.class)})
    void delete(Info info) {
        try {
            checkpointService.delete(run.get(), info.id(), false);
        } catch (CheckpointException e) {
            Notification.warning(String.format(loc.getValue(L.ERROR_AGENT_ACTION_FAILED), e.getMessage()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        refresh();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = boolean.class))
    private boolean isBusy() {
        if (busy.getAsBoolean()) {
            Notification.warning(loc.getValue(M_L.MSG_AGENT_CHECKPOINT_BUSY));
            refresh();
            return true;
        }
        return false;
    }

    /**
     * Reads the checkpoints again, and the buttons that depend on whether the agent works and has a working copy.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "current", type = AgentRun.class),
                    @APILocals(name = "infos", type = List.class),
                    @APILocals(name = "shown", type = String.class),
                    @APILocals(name = "usage", type = CheckpointService.Usage.class),
                    @APILocals(name = "e", type = Exception.class)})
    public void refresh() {
        if (grid == null) {
            return;
        }
        try {
            AgentRun current = run.get();
            List<Info> infos = current == null ? List.of() : checkpointService.list(current);
            rewindable = current == null ? Set.of() : checkpointService.rewindable(current);
            // the same rows again would replace them, and the selection of the user in them; the buttons of a row depend on the state
            String shown = busy.getAsBoolean() + ":" + (current == null ? null : current.getStatus()) + ":" + rewindable + ":" + infos;
            if (!shown.equals(shownRows)) {
                shownRows = shown;
                grid.setItems(infos);
            }
            emptyLabel.setVisible(infos.isEmpty());
            boolean canSave = current != null && current.getWorkingCopy() != null && !busy.getAsBoolean();
            saveButton.setEnabled(canSave);
            saveButton.setTooltipText(busy.getAsBoolean() ? loc.getValue(M_L.MSG_AGENT_CHECKPOINT_BUSY) : null);
            if (current == null || infos.isEmpty()) {
                UIUtils.setTextIfChanged(usageLabel, "");
            } else {
                CheckpointService.Usage usage = checkpointService.usage(current);
                UIUtils.setTextIfChanged(usageLabel, String.format(loc.getValue(M_L.MSG_AGENT_CHECKPOINTS_USAGE), CheckpointText.bytes(usage.usedBytes()),
                        CheckpointText.bytes(usage.quotaBytes()), CheckpointText.bytes(usage.reserveBytes())));
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    // for the tests of the browser

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Grid.class))
    Grid<Info> getGrid() {
        return grid;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Set.class))
    Set<String> getRewindable() {
        return rewindable;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Button.class))
    Button getSaveButton() {
        return saveButton;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Span.class))
    Span getUsageLabel() {
        return usageLabel;
    }
}
