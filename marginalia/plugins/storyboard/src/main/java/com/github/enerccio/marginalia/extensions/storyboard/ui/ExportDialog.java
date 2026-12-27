package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ShotList;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.Storyboard;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.streams.DownloadHandler;
import com.vaadin.flow.server.streams.DownloadResponse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** Takes the prompts out: to the clipboard, or as files. */
class ExportDialog extends Dialog {

    private interface Content {
        byte[] make(List<Scene> scenes) throws Exception;
    }

    private final Checkbox all = new Checkbox(T.localized(ALL_SCENES));
    private final Storyboard board;
    private final Scene scene;

    ExportDialog(StoryboardService service, Storyboard board, Scene scene) {
        this.board = board;
        this.scene = scene;
        setHeaderTitle(T.localized(EXPORT));
        setWidth("min(36em, 95vw)");
        all.setValue(scene == null);
        all.setEnabled(scene != null);
        Span help = new Span(T.localized(EXPORT_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        Button copy = new Button(T.localized(COPY_THE_PROMPTS), Solid.COPY.create(), e -> {
            JavascriptLibrary.copyToClipboard(UI.getCurrent().getPage(), ShotList.prompts(scenes(), board.cast));
            Notification.success(T.localized(COPIED));
        });
        VerticalLayout content = new VerticalLayout(help, all, copy,
                download(T.localized(SHOT_LIST), "shot-list.md", "text/markdown", scenes -> service.exportMarkdown(board, scenes).getBytes(StandardCharsets.UTF_8)),
                download(T.localized(JSON_FOR_SCRIPTS), "clips.json", "application/json", scenes -> service.exportJson(board, scenes).getBytes(StandardCharsets.UTF_8)),
                download(T.localized(ZIP_WITH_THE_IMAGES), "storyboard.zip", "application/zip", scenes -> service.exportZip(board, scenes)));
        content.setPadding(false);
        add(content);
        getFooter().add(new Button(T.localized(CLOSE), e -> close()));
    }

    private List<Scene> scenes() {
        return all.getValue() || scene == null ? board.scenes : List.of(scene);
    }

    private Anchor download(String text, String fileName, String type, Content content) {
        Anchor anchor = new Anchor(DownloadHandler.fromInputStream(event -> {
            try {
                byte[] bytes = content.make(scenes());
                return new DownloadResponse(new ByteArrayInputStream(bytes), fileName, type, bytes.length);
            } catch (Exception e) {
                throw new IOException(e);
            }
        }), "");
        anchor.add(new Button(text, Solid.DOWNLOAD.create()));
        return anchor;
    }
}
