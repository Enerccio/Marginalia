package com.github.enerccio.marginalia.ui.dialogs;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.ui.widgets.ContentRatingSelect;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.streams.DownloadResponse;
import com.vaadin.flow.server.streams.InputStreamDownloadCallback;
import com.vaadin.flow.server.streams.InputStreamDownloadHandler;
import org.apache.commons.lang3.StringUtils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Exports a lorebook as a Markdown file: asks for the highest content rating that goes into it (none: everything) and whether the sub
 * lorebooks do.
 */
public class LorebookMarkdownExportDialog extends Dialog {

    private final Localization loc;
    private final LorebookService lorebookService;
    private final Lorebook lorebook;

    private final ComboBox<ContentRating> limit;
    private final Checkbox subbooks;
    private final Anchor download;

    public LorebookMarkdownExportDialog(Localization loc, LorebookService lorebookService, Lorebook lorebook) throws Exception {
        this.loc = loc;
        this.lorebookService = lorebookService;
        this.lorebook = lorebook;

        setHeaderTitle(loc.getValue(M_L.LABEL_EXPORT_TO_MARKDOWN));
        setWidth("450px");

        limit = ContentRatingSelect.forModel(loc);
        limit.setHelperText(loc.getValue(M_L.HELP_EXPORT_RATING_LIMIT));
        limit.setErrorMessage(loc.getValue(M_L.MSG_LOREBOOK_ABOVE_EXPORT_LIMIT));
        limit.setManualValidation(true);
        limit.setWidthFull();
        limit.addValueChangeListener(event -> update());

        subbooks = new Checkbox(loc.getValue(M_L.LABEL_INCLUDE_SUB_LOREBOOKS), true);
        subbooks.setVisible(!lorebookService.getSubbooks(lorebook).isEmpty());

        Button button = new Button(loc.getValue(M_L.LABEL_EXPORT_BACKUP), Solid.DOWNLOAD.create());
        button.setThemeName("primary");
        // the choices are read when the file is made
        download = new Anchor(new InputStreamDownloadHandler((InputStreamDownloadCallback) event -> {
            try {
                byte[] data = export().getBytes(StandardCharsets.UTF_8);
                return new DownloadResponse(new ByteArrayInputStream(data), fileName(), "text/markdown", data.length);
            } catch (Exception e) {
                throw new IOException(e);
            }
        }), "");
        download.getElement().setAttribute("download", true);
        download.add(button);

        VerticalLayout content = new VerticalLayout(limit, subbooks);
        content.setPadding(false);
        add(content);
        getFooter().add(new Button(loc.getValue(L.LABEL_CLOSE), event -> close()), download);
        UIUtils.fitPhone(this, false);
    }

    private void update() {
        // a lorebook above the limit itself has nothing to export, and its name is not for the file
        boolean hidden = limit.getValue() != null && !limit.getValue().allows(lorebook.getRating());
        limit.setInvalid(hidden);
        download.setEnabled(!hidden);
    }

    String export() throws Exception {
        return lorebookService.exportToMarkdown(lorebook, limit.getValue(), subbooks.getValue());
    }

    String fileName() {
        return StringUtils.defaultIfBlank(lorebook.getName(), "lorebook").replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_") + ".md";
    }
}
