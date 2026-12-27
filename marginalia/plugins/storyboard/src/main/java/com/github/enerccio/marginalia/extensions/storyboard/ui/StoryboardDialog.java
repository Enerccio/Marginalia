package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.InferenceErrors;
import com.github.enerccio.llm.commons.domain.service.UsageContext;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.UIUpdateThrottle;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.DesktopNotifier;
import com.github.enerccio.llm.commons.ui.widgets.FloatingWindow;
import com.github.enerccio.llm.commons.ui.widgets.ModelProtocolPicker;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.storyboard.StoryboardLog;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ClipLists;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.Storyboard;
import com.github.enerccio.marginalia.extensions.storyboard.model.StoryboardSettings;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService.Outcome;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService.Request;
import com.github.enerccio.marginalia.extensions.storyboard.service.VideoException;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.listbox.ListBox;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.component.textfield.TextArea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.web.context.request.RequestAttributes;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/**
 * The window of the storyboard: the scenes of the book on the left; the script and the clips of the open one and the cast on the right. It keeps
 * the storyboard as it was stored last, runs one request to the model at a time, and takes in videos one after the other in the background.
 */
@Configurable(preConstruction = true)
public class StoryboardDialog extends Dialog {

    @Autowired
    private Localization loc;

    private final Manuscript manuscript;
    private final StoryboardService service;
    /** The session of the user, for the work on other threads. */
    private final RequestAttributes requestAttributes = ThreadCopyRequestAttributes.create();
    private final ExecutorService worker = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "storyboard-videos");
        thread.setDaemon(true);
        return thread;
    });
    private final FloatingWindow floating;

    private Storyboard board;
    private String sceneId;
    private CancellationToken token;
    private int videosWaiting;
    private boolean binding;

    private final ListBox<String> sceneList = new ListBox<>();
    private final Button up;
    private final Button down;
    private final Button delete;
    private final Span status = new Span();
    private final Button stop = new Button(T.localized(STOP), Solid.STOP.create(), e -> cancel());
    private final TabSheet tabs = new TabSheet();
    private final ScriptPane scriptPane;
    private final ClipsPane clipsPane;
    private final CastPane castPane;

    public StoryboardDialog(Manuscript manuscript, StoryboardService service) {
        this.manuscript = manuscript;
        this.service = service;
        setHeaderTitle(T.localized(STORYBOARD));
        setWidth("96vw");
        setHeight("94vh");
        setMaxWidth("96vw");
        setCloseOnOutsideClick(false);
        // Esc would fold a running window by accident
        setCloseOnEsc(false);
        floating = new FloatingWindow(this, "storyboard", () -> T.localized(STORYBOARD) + " \u00b7 " + manuscript.getName(), this::cancel).container(manuscript);
        try {
            board = service.load(manuscript);
        } catch (Exception e) {
            failed(e);
            board = new Storyboard();
        }
        sceneId = board.scenes.isEmpty() ? null : board.scenes.getFirst().id;

        scriptPane = new ScriptPane(this);
        clipsPane = new ClipsPane(this);
        castPane = new CastPane(this);
        up = icon(Solid.ARROW_UP, MOVE_UP, () -> moveScene(-1));
        down = icon(Solid.ARROW_DOWN, MOVE_DOWN, () -> moveScene(1));
        delete = icon(Solid.TRASH, DELETE_THE_SCENE, this::deleteScene);
        build();
        refresh();
    }

    private void build() {
        ModelProtocolPicker model = new ModelProtocolPicker();
        try {
            StoryboardSettings settings = service.settings();
            model.setSelection(service.resolveAI(settings, manuscript), service.resolveProtocol(settings, manuscript));
        } catch (Exception e) {
            failed(e);
        }
        model.addSelectionListener(() -> {
            try {
                StoryboardSettings settings = service.settings();
                settings.aiId = model.getAi() == null ? null : model.getAi().getId();
                settings.protocolId = model.getProtocol() == null ? null : model.getProtocol().getId();
                service.saveSettings(settings);
            } catch (Exception e) {
                failed(e);
            }
        });
        Select<ProfileKind> profile = new Select<>();
        profile.setLabel(T.localized(VIDEO_MODEL));
        profile.setItems(ProfileKind.values());
        profile.setItemLabelGenerator(StoryboardDialog::profileName);
        profile.setValue(board.profile);
        profile.setTooltipText(T.localized(VIDEO_MODEL_HELP));
        profile.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                change(b -> b.profile = e.getValue());
                refresh();
            }
        });
        Button export = new Button(T.localized(EXPORT), Solid.FILE_EXPORT.create(), e -> new ExportDialog(service, board, scene()).open());
        stop.addThemeName("error");
        HorizontalLayout top = new HorizontalLayout(model, profile, export, stop, status);
        top.setWidthFull();
        top.setWrap(true);
        top.setPadding(true);
        top.setAlignItems(FlexComponent.Alignment.END);
        top.addClassName(StoryboardStyles.BAR);

        sceneList.setWidthFull();
        sceneList.setItemLabelGenerator(id -> {
            Scene scene = board.scene(id);
            return scene == null ? "" : scene.title.isBlank() ? T.localized(UNTITLED) : scene.title;
        });
        sceneList.addValueChangeListener(e -> {
            if (!binding && e.getValue() != null) {
                sceneId = e.getValue();
                refresh();
            }
        });
        Button add = new Button(T.localized(NEW_SCENE), Solid.PLUS.create(), e -> addScene());
        add.setThemeName("primary small");
        HorizontalLayout sceneButtons = new HorizontalLayout(add, up, down, delete);
        sceneButtons.setSpacing(false);
        VerticalLayout left = new VerticalLayout(sceneButtons, sceneList);
        left.setWidth("17em");
        left.setHeightFull();
        left.addClassName(StoryboardStyles.PANE);
        left.setFlexShrink(0);

        tabs.add(T.localized(SCRIPT), scriptPane);
        tabs.add(T.localized(CLIPS), clipsPane);
        tabs.add(T.localized(CAST_AND_LOOK), castPane);
        tabs.setSizeFull();
        tabs.addClassName(CssStyles.MIN_HEIGHT_0);

        HorizontalLayout body = new HorizontalLayout(left, tabs);
        body.setSizeFull();
        body.setSpacing(false);
        body.expand(tabs);
        body.addClassName(CssStyles.MIN_HEIGHT_0);
        VerticalLayout content = new VerticalLayout(top, body);
        content.setSizeFull();
        content.setPadding(false);
        content.setSpacing(false);
        content.addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_HIDDEN);
        content.expand(body);
        add(content);
        getFooter().add(new Button(T.localized(CLOSE), e -> close()));
    }

    static String profileName(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> T.localized(PROFILE_GENERAL);
            case LTX2 -> "LTX-2";
            case WAN22 -> "Wan 2.2";
            case CUSTOM -> T.localized(PROFILE_CUSTOM);
        };
    }

    static Button icon(Solid icon, String tooltip, Runnable action) {
        Button button = new Button(icon.create(), e -> action.run());
        button.setThemeName("tertiary icon small");
        button.setTooltipText(T.localized(tooltip));
        button.setAriaLabel(T.localized(tooltip));
        return button;
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        if (!floating.isMinimised()) {
            cancel();
            // the videos that wait are still taken in
            worker.shutdown();
        }
    }

    // --- what the panes work with ---

    Manuscript book() {
        return manuscript;
    }

    StoryboardService service() {
        return service;
    }

    Storyboard board() {
        return board;
    }

    /** The open scene, null when there is none. */
    Scene scene() {
        return sceneId == null ? null : board.scene(sceneId);
    }

    boolean busy() {
        return token != null;
    }

    /** Changes the stored storyboard and keeps the result; a failure is shown. */
    boolean change(Consumer<Storyboard> change) {
        try {
            board = service.update(manuscript, change);
            return true;
        } catch (Exception e) {
            failed(e);
            return false;
        }
    }

    /** Changes the open scene, when it is still there. */
    boolean changeScene(Consumer<Scene> change) {
        String id = sceneId;
        return change(b -> {
            Scene scene = id == null ? null : b.scene(id);
            if (scene != null) {
                change.accept(scene);
            }
        });
    }

    /** Changes a clip of the open scene, when it is still there. */
    boolean changeClip(String code, Consumer<Clip> change) {
        return changeScene(scene -> {
            int index = ClipLists.indexOf(scene.clips, code);
            if (index >= 0) {
                change.accept(scene.clips.get(index));
            }
        });
    }

    void failed(Throwable e) {
        StoryboardLog.get().warn("{}", e.getMessage(), e);
        if (e instanceof IllegalStateException || e instanceof IllegalArgumentException || e instanceof VideoException) {
            Notification.error(e.getMessage() == null ? e.toString() : e.getMessage());
        } else {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Shows the storyboard as it is stored. */
    void refresh() {
        binding = true;
        try {
            if (scene() == null) {
                sceneId = board.scenes.isEmpty() ? null : board.scenes.getFirst().id;
            }
            sceneList.setItems(board.scenes.stream().map(scene -> scene.id).toList());
            sceneList.setValue(sceneId);
        } finally {
            binding = false;
        }
        scriptPane.refresh();
        clipsPane.refresh();
        castPane.refresh();
        refreshState();
    }

    void refreshSceneNames() {
        binding = true;
        try {
            sceneList.setItems(board.scenes.stream().map(scene -> scene.id).toList());
            sceneList.setValue(sceneId);
        } finally {
            binding = false;
        }
    }

    private void refreshState() {
        boolean busy = busy();
        stop.setVisible(busy);
        if (!busy) {
            status.setText(videosWaiting > 0 ? T.localized(TAKING_IN_VIDEOS).formatted(videosWaiting) : "");
        }
        sceneList.setEnabled(!busy);
        int index = scene() == null ? -1 : board.scenes.indexOf(scene());
        up.setEnabled(!busy && index > 0);
        down.setEnabled(!busy && index >= 0 && index < board.scenes.size() - 1);
        delete.setEnabled(!busy && index >= 0);
        floating.setRunning(busy || videosWaiting > 0);
    }

    // --- the scenes ---

    private void addScene() {
        if (busy()) {
            return;
        }
        Scene scene = new Scene();
        scene.title = T.localized(SCENE_X).formatted(board.scenes.size() + 1);
        if (change(b -> b.scenes.add(scene))) {
            sceneId = scene.id;
            tabs.setSelectedIndex(0);
            refresh();
        }
    }

    private void moveScene(int step) {
        String id = sceneId;
        change(b -> {
            Scene scene = b.scene(id);
            if (scene != null) {
                int target = Math.clamp(b.scenes.indexOf(scene) + step, 0, b.scenes.size() - 1);
                b.scenes.remove(scene);
                b.scenes.add(target, scene);
            }
        });
        refresh();
    }

    private void deleteScene() {
        String id = sceneId;
        ConfirmDialog.show(T.localized(DELETE_THE_SCENE_QUESTION), () -> {
            change(b -> b.scenes.removeIf(scene -> scene.id.equals(id)));
            refresh();
        });
    }

    // --- the model ---

    /** What came of a request. */
    interface Done {
        void accept(Request request, Outcome outcome, String text);
    }

    /**
     * Sends a request; the window is busy until it is answered.
     *
     * @param progress gets everything that came in so far, on the thread of the page
     * @param done     called at the end, also after a failure (which is shown before)
     * @param notify   the source of the desktop notification, null for none
     */
    void run(Callable<Request> build, Consumer<String> progress, Done done, String notify) {
        if (busy()) {
            return;
        }
        UI ui = UI.getCurrent();
        try {
            Request request = build.call();
            if (request.exceedsContext()) {
                Notification.warning(T.localized(THE_REQUEST_IS_TOO_LARGE).formatted(request.promptTokens(), request.promptLimit()));
            } else if (request.skippedLore() > 0) {
                Notification.show(T.localized(LORE_WAS_LEFT_OUT).formatted(request.skippedLore()));
            }
            UIUpdateThrottle shown = new UIUpdateThrottle(ui);
            StoryboardService.Listener listener = new StoryboardService.Listener() {
                @Override
                public void onProgress(String text, boolean thinking) {
                    shown.update(() -> {
                        status.setText(T.localized(thinking ? THE_MODEL_THINKS : THE_MODEL_WRITES));
                        if (!thinking) {
                            progress.accept(text);
                        }
                    });
                }

                @Override
                public void onDone(Outcome outcome, String text, Throwable error) {
                    ui.access(() -> {
                        try (InRequestScope _ = new InRequestScope(requestAttributes)) {
                            shown.cancel();
                            token = null;
                            if (outcome == Outcome.FAILED) {
                                StoryboardLog.get().warn("The request failed: {}", error == null ? "" : error.getMessage(), error);
                                Notification.error(error instanceof IllegalStateException && error.getMessage() != null ? error.getMessage()
                                        : InferenceErrors.messageOf(loc, error));
                            }
                            done.accept(request, outcome, text);
                            refresh();
                            tell(ui, notify, outcome);
                        }
                        UIPushGuard.push(ui);
                    });
                }
            };
            status.setText(T.localized(WAITING_FOR_THE_MODEL));
            try (UsageContext _ = UsageContext.open(manuscript); Runs.Binding _ = floating.bind()) {
                token = service.stream(request, listener);
            }
            refresh();
        } catch (Exception e) {
            token = null;
            StoryboardLog.get().warn("The request could not be sent: {}", e.getMessage(), e);
            Notification.error(e instanceof IllegalStateException && e.getMessage() != null ? e.getMessage() : InferenceErrors.messageOf(loc, e));
            refresh();
        }
    }

    private void tell(UI ui, String source, Outcome outcome) {
        if (source != null && outcome == Outcome.COMPLETED) {
            new DesktopNotifier(ui).finished(source, false, manuscript.getName());
        } else if (source != null && outcome == Outcome.FAILED) {
            new DesktopNotifier(ui).failed(source, false, manuscript.getName());
        }
    }

    private void cancel() {
        if (token != null) {
            token.cancel();
        }
    }

    /** Shows what the model would get. */
    void showRequest(Callable<Request> build) {
        try {
            Request request = build.call();
            String size = T.localized(ABOUT_TOKENS).formatted(request.promptTokens(), request.loreEntries());
            showText(T.localized(REQUEST), size, request.asText());
        } catch (Exception e) {
            failed(e);
        }
    }

    static void showText(String title, String hint, String text) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(title);
        dialog.setWidth("70vw");
        dialog.setHeight("80vh");
        Span note = new Span(hint);
        note.addClassName(CssStyles.HINT_TEXT);
        TextArea area = new TextArea();
        area.setReadOnly(true);
        area.setWidthFull();
        area.setValue(text);
        area.addClassName(CssStyles.MIN_HEIGHT_0);
        VerticalLayout content = new VerticalLayout(note, area);
        content.setSizeFull();
        content.setPadding(false);
        content.addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_HIDDEN);
        content.expand(area);
        dialog.add(content);
        dialog.getFooter().add(new Button(T.localized(CLOSE), e -> dialog.close()));
        dialog.open();
    }

    // --- the videos ---

    /**
     * Takes in a video in the background, after the ones that wait.
     *
     * @param work  makes the take and gives the storyboard with it
     * @param after always called at the end, on the thread of the work (to delete an uploaded file)
     */
    void takeIn(Callable<Storyboard> work, Runnable after) {
        UI ui = UI.getCurrent();
        videosWaiting++;
        refreshState();
        worker.submit(() -> {
            Storyboard[] result = new Storyboard[1];
            Exception[] error = new Exception[1];
            try (InRequestScope _ = new InRequestScope(requestAttributes)) {
                result[0] = work.call();
            } catch (Exception e) {
                error[0] = e;
            } finally {
                after.run();
            }
            ui.access(() -> {
                try (InRequestScope _ = new InRequestScope(requestAttributes)) {
                    videosWaiting--;
                    if (error[0] != null) {
                        failed(error[0]);
                    } else {
                        // read again: the author may have changed something after the video was stored
                        board = service.load(manuscript);
                    }
                    if (busy()) {
                        refreshState();
                    } else {
                        clipsPane.refresh();
                        refreshState();
                    }
                } catch (Exception e) {
                    failed(e);
                }
                UIPushGuard.push(ui);
            });
        });
    }

    static HorizontalLayout row(Component... components) {
        HorizontalLayout row = new HorizontalLayout(components);
        row.setWidthFull();
        row.setWrap(true);
        row.setAlignItems(FlexComponent.Alignment.END);
        return row;
    }

    static List<String> castNames(Storyboard board, com.github.enerccio.marginalia.extensions.storyboard.model.CastKind kind) {
        return board.cast.stream().filter(entry -> entry.kind == kind && !entry.name.isBlank()).map(entry -> entry.name.strip()).distinct().toList();
    }
}
