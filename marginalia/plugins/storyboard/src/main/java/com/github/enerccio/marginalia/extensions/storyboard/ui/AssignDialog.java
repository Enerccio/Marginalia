package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** Videos whose names have no code of a clip: the author says which clip each belongs to. */
class AssignDialog extends Dialog {

    /** An uploaded video. */
    record Video(File file, String name) {
    }

    private record Row(Video video, ComboBox<Clip> clip) {
    }

    private final List<Row> rows = new ArrayList<>();
    private final VerticalLayout list = new VerticalLayout();
    private final List<Clip> clips;
    private final Clip selected;

    /** @param onAssign gets each video with the code of its clip, null when the author left it out */
    AssignDialog(List<Clip> clips, Clip selected, BiConsumer<Video, String> onAssign) {
        this.clips = clips;
        this.selected = selected;
        setHeaderTitle(T.localized(WHICH_CLIP));
        setWidth("min(44em, 95vw)");
        Span help = new Span(T.localized(WHICH_CLIP_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        list.setPadding(false);
        add(help, list);
        boolean[] accepted = new boolean[1];
        Button take = new Button(T.localized(TAKE_IN), e -> {
            accepted[0] = true;
            close();
        });
        take.setThemeName("primary");
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), take);
        addOpenedChangeListener(e -> {
            if (!e.isOpened()) {
                rows.forEach(row -> onAssign.accept(row.video(), accepted[0] && row.clip().getValue() != null ? row.clip().getValue().code : null));
                rows.clear();
            }
        });
    }

    void add(Video video) {
        ComboBox<Clip> clip = new ComboBox<>(video.name());
        clip.setItems(clips);
        clip.setItemLabelGenerator(item -> clips.indexOf(item) + 1 + ". " + item.title + " (" + item.code + ")");
        clip.setWidthFull();
        clip.setClearButtonVisible(true);
        if (rows.isEmpty()) {
            clip.setValue(selected);
        }
        rows.add(new Row(video, clip));
        list.add(clip);
    }
}
