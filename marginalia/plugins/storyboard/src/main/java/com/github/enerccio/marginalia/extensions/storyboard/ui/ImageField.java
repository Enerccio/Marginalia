package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.server.streams.UploadHandler;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** An optional image: shown small, uploaded or taken away. */
class ImageField extends HorizontalLayout {

    private final Image picture = new Image();
    private final Button remove;
    private final Consumer<String> onChange;

    /** @param onChange stores the uuid of the new image, null when it was taken away */
    ImageField(StoryboardDialog window, String label, String uuid, Consumer<String> onChange) {
        this.onChange = onChange;
        setAlignItems(Alignment.CENTER);
        picture.addClassName(StoryboardStyles.POSTER);
        picture.setAlt(label);
        Upload upload = new Upload(UploadHandler.inMemory((metadata, bytes) -> {
            try {
                set(window.service().storeImage(window.book(), metadata.fileName(), bytes));
            } catch (Exception e) {
                window.failed(e);
            }
        }));
        upload.setAcceptedMimeTypes("image/png", "image/jpeg", "image/webp");
        upload.setMaxFileSize(ResourceService.MAX_IMAGE_BYTES);
        upload.setDropAllowed(false);
        Button choose = new Button(label, Solid.IMAGE.create());
        choose.setThemeName("tertiary small");
        upload.setUploadButton(choose);
        upload.addAllFinishedListener(e -> upload.clearFileList());
        remove = StoryboardDialog.icon(Solid.XMARK, REMOVE_THE_IMAGE, () -> set(null));
        add(picture, upload, remove);
        show(uuid);
    }

    void set(String uuid) {
        onChange.accept(uuid);
        show(uuid);
    }

    void show(String uuid) {
        picture.setVisible(uuid != null);
        remove.setVisible(uuid != null);
        if (uuid != null) {
            picture.getElement().setAttribute("src", new ResourceStreamHandler(uuid));
        }
    }
}
