package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputException;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.github.enerccio.marginalia.extensions.storyboard.StoryboardExtension;
import com.github.enerccio.marginalia.extensions.storyboard.StoryboardLog;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ArrayScanner;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ClipCodes;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ClipLists;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ClipResults;
import com.github.enerccio.marginalia.extensions.storyboard.logic.Hashes;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PromptText;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.Take;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipAnswer;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipDraft;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipTask;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService.Outcome;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.grid.dnd.GridDropLocation;
import com.vaadin.flow.component.grid.dnd.GridDropMode;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.server.streams.UploadHandler;
import org.apache.commons.io.FileUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** The clips of a scene: the list, the editor of the selected one, and the videos that come back. */
class ClipsPane extends VerticalLayout {

    private final StoryboardDialog window;
    private final Grid<Clip> grid = new Grid<>();
    private final ClipEditor editor;
    private final Button make = new Button(T.localized(MAKE_CLIPS), Solid.WAND_MAGIC_SPARKLES.create(), e -> make());
    private final Button eye = StoryboardDialog.icon(Solid.EYE, SHOW_THE_REQUEST, this::showRequest);
    private final Button add = new Button(T.localized(ADD_A_CLIP), Solid.PLUS.create(), e -> addClip());
    private final Button undo = new Button(T.localized(UNDO), Solid.ROTATE_LEFT.create(), e -> undo());
    private final Button look = new Button(T.localized(LOOK_FOR_NEW_VIDEOS), Solid.FOLDER_OPEN.create(), e -> lookForVideos());
    private final Button play = new Button(T.localized(PLAY_THE_SCENE), Solid.PLAY.create(), e -> play());
    private final Upload upload;
    private List<Clip> clips = List.of();
    private String selected;
    private boolean binding;
    private Clip dragged;
    private AssignDialog assign;

    ClipsPane(StoryboardDialog window) {
        this.window = window;
        editor = new ClipEditor(window, this);
        setSizeFull();
        setPadding(false);
        setSpacing(false);

        make.setThemeName("primary");
        undo.setTooltipText(T.localized(UNDO_HELP));
        look.setTooltipText(T.localized(LOOK_FOR_NEW_VIDEOS_HELP));
        look.setVisible(window.service().hasLinkedFolder());
        upload = upload();
        HorizontalLayout bar = StoryboardDialog.row(make, eye, add, undo, upload, look, play);
        bar.setPadding(true);

        grid.addThemeVariants(GridVariant.LUMO_COMPACT);
        grid.addColumn(clip -> clips.indexOf(clip) + 1).setWidth("3.5em").setFlexGrow(0);
        grid.addComponentColumn(ClipsPane::poster).setWidth("7.5em").setFlexGrow(0);
        grid.addComponentColumn(this::summary).setHeader(T.localized(CLIP)).setFlexGrow(1);
        grid.addColumn(clip -> clip.seconds + " s").setAutoWidth(true).setFlexGrow(0);
        grid.addComponentColumn(clip -> {
            Component icon = clip.locked ? Solid.LOCK.create() : new Span();
            icon.addClassName(StoryboardStyles.LOCK);
            return icon;
        }).setWidth("3em").setFlexGrow(0);
        grid.setSizeFull();
        grid.setRowsDraggable(true);
        grid.setDropMode(GridDropMode.BETWEEN);
        grid.addDragStartListener(e -> dragged = e.getDraggedItems().getFirst());
        grid.addDragEndListener(e -> dragged = null);
        grid.addDropListener(e -> e.getDropTargetItem().ifPresent(target -> {
            if (dragged != null && !target.code.equals(dragged.code)) {
                String code = dragged.code;
                window.changeScene(scene -> {
                    ClipLists.move(scene.clips, code, scene.clips.size());
                    int at = ClipLists.indexOf(scene.clips, target.code) + (e.getDropLocation() == GridDropLocation.BELOW ? 1 : 0);
                    ClipLists.move(scene.clips, code, at);
                });
                refresh();
            }
        }));
        grid.addSelectionListener(e -> {
            if (!binding) {
                selected = e.getFirstSelectedItem().map(clip -> clip.code).orElse(null);
                editor.show(selectedClip());
            }
        });
        editor.setWidth("55%");
        editor.setHeightFull();
        HorizontalLayout body = new HorizontalLayout(grid, editor);
        body.setSizeFull();
        body.expand(grid);
        body.addClassName(CssStyles.MIN_HEIGHT_0);
        add(bar, body);
        expand(body);
    }

    private static Component poster(Clip clip) {
        Take take = clip.take();
        String image = take != null && take.poster != null ? take.poster : clip.startImage;
        if (image == null) {
            Span none = new Span();
            none.addClassName(StoryboardStyles.POSTER);
            return none;
        }
        Image picture = new Image();
        picture.setAlt("");
        picture.addClassName(StoryboardStyles.POSTER);
        picture.getElement().setAttribute("src", new ResourceStreamHandler(image));
        return picture;
    }

    private Component summary(Clip clip) {
        Span title = new Span(clip.title.isBlank() ? T.localized(UNTITLED) : clip.title);
        VerticalLayout cell = new VerticalLayout(title);
        cell.setPadding(false);
        cell.setSpacing(false);
        String marks = String.join(" \u00b7 ", marks(clip));
        if (!marks.isEmpty()) {
            Span mark = new Span(marks);
            mark.addClassName(StoryboardStyles.MARK);
            cell.add(mark);
        }
        return cell;
    }

    /** What about the clip no longer fits. */
    private List<String> marks(Clip clip) {
        List<String> marks = new ArrayList<>();
        Scene scene = window.scene();
        int index = scene == null ? -1 : ClipLists.indexOf(scene.clips, clip.code);
        if (index < 0) {
            return marks;
        }
        if (clip.scriptHash != null && !clip.scriptHash.equals(Hashes.of(scene.script))) {
            marks.add(T.localized(THE_SCRIPT_CHANGED));
        }
        if (Hashes.promptOutdated(clip)) {
            marks.add(T.localized(PROMPT_OUT_OF_DATE));
        }
        if (ClipLists.brokenLink(scene.clips, index)) {
            marks.add(T.localized(ANOTHER_CLIP_BEFORE));
        }
        if (PromptText.speechTooLong(clip)) {
            marks.add(T.localized(TOO_MUCH_SPEECH));
        }
        if (takeOutdated(clip)) {
            marks.add(T.localized(VIDEO_OF_ANOTHER_PROMPT));
        }
        return marks;
    }

    boolean takeOutdated(Clip clip) {
        Take take = clip.take();
        return take != null && take.promptHash != null && !take.promptHash.equals(Hashes.of(PromptText.expand(clip.prompt, window.board().cast)));
    }

    Clip selectedClip() {
        Scene scene = window.scene();
        int index = scene == null || selected == null ? -1 : ClipLists.indexOf(scene.clips, selected);
        return index < 0 ? null : scene.clips.get(index);
    }

    void refresh() {
        Scene scene = window.scene();
        show(scene == null ? List.of() : scene.clips);
        editor.show(selectedClip());
        boolean free = scene != null && !window.busy();
        make.setEnabled(free);
        eye.setEnabled(free);
        add.setEnabled(free);
        undo.setEnabled(free && scene.undo != null);
        play.setEnabled(scene != null && !scene.clips.isEmpty());
        look.setEnabled(free);
        grid.setEnabled(!window.busy());
    }

    /** Shows the list again after a field of the selected clip was changed; the editor keeps the cursor. */
    void refreshList() {
        Scene scene = window.scene();
        show(scene == null ? List.of() : scene.clips);
    }

    private void show(List<Clip> list) {
        binding = true;
        try {
            clips = List.copyOf(list);
            grid.setItems(clips);
            Clip clip = selectedClip();
            if (clip != null && clips.contains(clip)) {
                grid.select(clip);
            }
        } finally {
            binding = false;
        }
    }

    // --- the clips ---

    private void make() {
        Scene scene = window.scene();
        Runnable start = () -> window.run(() -> window.service().clipsRequest(window.book(), window.board(), scene), this::showDrafts, (request, outcome, text) -> {
            // clips that were stopped are kept only when there were none
            boolean partial = outcome != Outcome.COMPLETED;
            List<ClipDraft> drafts = drafts(text, partial);
            if (!drafts.isEmpty() && (!partial || scene.clips.isEmpty())) {
                String id = scene.id;
                window.change(board -> {
                    Scene target = board.scene(id);
                    if (target != null) {
                        ClipResults.replaceAll(target, drafts, request.scriptHash(), ClipCodes.used(board));
                    }
                });
            }
        }, StoryboardExtension.NOTIFY_CLIPS);
        if (scene.clips.stream().allMatch(clip -> clip.locked)) {
            start.run();
        } else {
            ConfirmDialog.show(T.localized(REPLACE_THE_CLIPS), start);
        }
    }

    private void showRequest() {
        window.showRequest(() -> window.service().clipsRequest(window.book(), window.board(), window.scene()));
    }

    /** The clips that are complete so far, while the model writes. */
    private void showDrafts(String text) {
        List<Clip> made = new ArrayList<>();
        for (ClipDraft draft : drafts(text, true)) {
            Clip clip = new Clip();
            clip.code = "new-" + made.size();
            draft.applyTo(clip);
            made.add(clip);
        }
        if (made.size() != clips.size()) {
            show(made);
        }
    }

    private static List<ClipDraft> drafts(String text, boolean partial) {
        List<ClipDraft> drafts = new ArrayList<>();
        try {
            if (!partial) {
                return StructuredOutputs.parse(text, ClipAnswer.class).clips();
            }
            for (String object : ArrayScanner.completeObjects(text)) {
                drafts.add(StructuredOutputs.parse(object, ClipDraft.class));
            }
        } catch (StructuredOutputException e) {
            StoryboardLog.get().warn("The clips could not be read: {}", e.getMessage());
        }
        return drafts;
    }

    /** Gives the selected clip to the model. */
    void task(Clip clip, ClipTask task, String instruction) {
        Scene scene = window.scene();
        String id = scene.id;
        window.run(() -> window.service().editRequest(window.book(), window.board(), scene, clip, task, instruction), text -> {
        }, (request, outcome, text) -> {
            if (outcome != Outcome.COMPLETED) {
                return;
            }
            List<ClipDraft> drafts = drafts(text, false);
            String[] shown = new String[1];
            window.change(board -> {
                Scene target = board.scene(id);
                shown[0] = target == null ? null : ClipResults.apply(target, clip.code, task, drafts, ClipCodes.used(board));
            });
            if (shown[0] == null) {
                Notification.warning(T.localized(THE_CLIP_WAS_NOT_CHANGED));
            } else {
                selected = shown[0];
            }
        }, null);
    }

    private void addClip() {
        String after = selected;
        String[] code = new String[1];
        String sceneId = window.scene().id;
        window.change(board -> {
            Scene scene = board.scene(sceneId);
            if (scene != null) {
                Clip clip = new Clip();
                clip.code = ClipCodes.next(ClipCodes.used(board));
                int index = ClipLists.indexOf(scene.clips, after);
                scene.clips.add(index < 0 ? scene.clips.size() : index + 1, clip);
                code[0] = clip.code;
            }
        });
        selected = code[0];
        refresh();
    }

    void duplicate(Clip clip) {
        String[] code = new String[1];
        String sceneId = window.scene().id;
        window.change(board -> {
            Scene scene = board.scene(sceneId);
            int index = scene == null ? -1 : ClipLists.indexOf(scene.clips, clip.code);
            if (index >= 0) {
                Clip copy = ClipLists.copy(scene.clips.get(index));
                copy.code = ClipCodes.next(ClipCodes.used(board));
                copy.takes = new ArrayList<>();
                copy.chosenTake = null;
                copy.locked = false;
                scene.clips.add(index + 1, copy);
                code[0] = copy.code;
            }
        });
        selected = code[0];
        refresh();
    }

    void move(Clip clip, int step) {
        window.changeScene(scene -> ClipLists.move(scene.clips, clip.code, ClipLists.indexOf(scene.clips, clip.code) + step));
        refresh();
    }

    void delete(Clip clip) {
        window.changeScene(scene -> {
            scene.undo = ClipLists.copy(scene.clips);
            scene.clips.removeIf(other -> other.code.equals(clip.code));
        });
        selected = null;
        refresh();
        Notification.show(T.localized(CLIP_DELETED));
    }

    private void undo() {
        window.changeScene(scene -> {
            if (scene.undo != null) {
                List<Clip> now = scene.clips;
                scene.clips = ClipLists.restore(scene.undo, now);
                scene.undo = now;
            }
        });
        refresh();
    }

    private void play() {
        new PlayDialog(window.scene()).open();
    }

    // --- the videos ---

    private Upload upload() {
        Upload videos = new Upload(UploadHandler.toTempFile((metadata, file) -> {
            Scene scene = window.scene();
            String code = ClipCodes.in(metadata.fileName(), StoryboardService.currentCodes(window.board()));
            if (code != null) {
                takeIn(new AssignDialog.Video(file, metadata.fileName()), code);
            } else if (scene == null || scene.clips.isEmpty()) {
                FileUtils.deleteQuietly(file);
                Notification.warning(T.localized(MAKE_A_CLIP_FIRST));
            } else {
                if (assign == null || !assign.isOpened()) {
                    assign = new AssignDialog(List.copyOf(scene.clips), selectedClip(), this::takeIn);
                    assign.open();
                }
                assign.add(new AssignDialog.Video(file, metadata.fileName()));
            }
        }));
        videos.setAcceptedFileExtensions(".mp4", ".m4v", ".mov", ".webm", ".mkv");
        videos.setUploadButton(new Button(T.localized(ADD_VIDEOS), Solid.FILM.create()));
        videos.setDropLabel(new Span(T.localized(DROP_VIDEOS)));
        videos.addAllFinishedListener(e -> videos.clearFileList());
        videos.addFileRejectedListener(e -> Notification.error(e.getErrorMessage()));
        return videos;
    }

    private void takeIn(AssignDialog.Video video, String code) {
        if (code == null) {
            FileUtils.deleteQuietly(video.file());
            return;
        }
        window.takeIn(() -> window.service().importUpload(window.book(), code, video.file().toPath(), video.name()), () -> FileUtils.deleteQuietly(video.file()));
    }

    private void lookForVideos() {
        try {
            List<StoryboardService.LinkedVideo> found = window.service().newLinkedVideos(window.service().load(window.book()));
            Set<String> paths = new HashSet<>();
            for (StoryboardService.LinkedVideo video : found) {
                if (paths.add(video.file().path())) {
                    window.takeIn(() -> window.service().importLinked(window.book(), video), () -> {
                    });
                }
            }
            Notification.show(T.localized(NEW_VIDEOS_FOUND).formatted(found.size()));
        } catch (Exception e) {
            window.failed(e);
        }
    }
}
