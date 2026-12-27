package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ClipCodes;
import com.github.enerccio.marginalia.extensions.storyboard.model.CastEntry;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.Storyboard;
import com.github.enerccio.marginalia.extensions.storyboard.model.StoryboardSettings;
import com.github.enerccio.marginalia.extensions.storyboard.model.Take;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/**
 * The storyboard in the attributes of the book. A change is applied to the storyboard as it is stored at that moment, in one transaction, so what
 * another window or a video that came in wrote meanwhile is not lost.
 */
public class StoryboardStore {

    private final ManuscriptService manuscripts;
    private final ResourceService resources;
    private final Gson gson = new Gson();

    public StoryboardStore(ManuscriptService manuscripts, ResourceService resources) {
        this.manuscripts = manuscripts;
        this.resources = resources;
    }

    public Storyboard load(Manuscript book) throws Exception {
        return read(manuscripts.find(book));
    }

    /**
     * Changes the stored storyboard. The files that nothing in it names any more are deleted.
     *
     * @param change gets the stored storyboard; it must be short and must not call a model
     * @return the storyboard with the change
     */
    public Storyboard update(Manuscript book, Consumer<Storyboard> change) throws Exception {
        Storyboard[] result = new Storyboard[1];
        Set<String> dropped = new HashSet<>();
        manuscripts.update(book, current -> {
            Storyboard board = read(current);
            Set<String> before = files(board);
            change.accept(board);
            result[0] = board;
            // the change may be tried again
            dropped.clear();
            dropped.addAll(before);
            dropped.removeAll(files(board));
            if (current.getAttributes() == null) {
                current.setAttributes(new JsonObject());
            }
            current.getAttributes().add(StoryboardSettings.KEY, gson.toJsonTree(board));
        });
        if (!dropped.isEmpty()) {
            resources.softDelete(dropped);
        }
        return result[0];
    }

    private Storyboard read(Manuscript book) {
        JsonObject attributes = book == null ? null : book.getAttributes();
        Storyboard board = attributes != null && attributes.has(StoryboardSettings.KEY)
                ? gson.fromJson(attributes.get(StoryboardSettings.KEY), Storyboard.class) : null;
        return board == null ? new Storyboard() : board;
    }

    /** The uuids of the files the storyboard names. */
    static Set<String> files(Storyboard board) {
        Set<String> files = new HashSet<>();
        for (CastEntry entry : board.cast) {
            files.add(entry.image);
        }
        for (Scene scene : board.scenes) {
            List<Clip> clips = new ArrayList<>(scene.clips);
            if (scene.undo != null) {
                clips.addAll(scene.undo);
            }
            for (Clip clip : clips) {
                files.add(clip.startImage);
                for (Take take : clip.takes) {
                    files.addAll(java.util.Arrays.asList(take.preview, take.poster, take.lastFrame, take.full));
                }
            }
        }
        files.remove(null);
        return files;
    }

    /** A new clip with a code of its own. */
    public static Clip newClip(Set<String> usedCodes) {
        Clip clip = new Clip();
        clip.code = ClipCodes.next(usedCodes);
        return clip;
    }
}
