package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.ui.dialogs.ProgressBarDialog;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.ExporterService;
import com.github.enerccio.marginalia.domain.service.ExporterService.ExportLoreEntry;
import com.github.enerccio.marginalia.domain.service.ExporterService.ExportOptions;
import com.github.enerccio.marginalia.domain.service.ExporterService.Exporter;
import com.github.enerccio.marginalia.domain.styles.PartStyle;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.extensions.ExportTextRegistry;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.marginalia.ui.styles.PartStyleApplier;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ModalityMode;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.server.streams.DownloadResponse;
import com.vaadin.flow.server.streams.InputStreamDownloadCallback;
import com.vaadin.flow.server.streams.InputStreamDownloadHandler;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Exports the active branch of a book: asks for the format and the book details, collects the messages of the branch,
 * exports them and offers the result for download.
 */
@Configurable(preConstruction = true)
@Extendable
public class ExportDialog extends Dialog implements LLMInteract {

    @Autowired
    private Localization loc;

    @Autowired
    private ExporterService exporterService;

    @Autowired
    private ExportTextRegistry exportTexts;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private MessageRevisionService messageRevisionService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private PartStyleService partStyleService;

    @Autowired
    private ExportSettingsService exportSettingsService;

    @Autowired
    private User user;

    @PublicAPI(from = "1.1.0", type = Manuscript.class)
    private final Manuscript manuscript;

    /**
     * One entry of the choice of the print style: null style is the look the format has by itself.
     */
    private record StyleChoice(String text, PartStyle style) {
    }

    @PublicAPI(from = "1.1.0", type = Select.class)
    private Select<Exporter> format;
    private Select<StyleChoice> styleChoice;
    private TextField fileName;
    private TextField bookTitle;
    private TextField author;
    private IntegerField from;
    private IntegerField to;
    private Checkbox includeHeaders;
    private Checkbox includeAuthorship;

    /**
     * @param manuscript the book with the up to date active leaf, which is the end of the exported branch
     */
    public ExportDialog(Manuscript manuscript) {
        this.manuscript = manuscript;

        setHeaderTitle(loc.getValue(M_L.LABEL_EXPORT_STORY));
        setWidth("500px");
        setCloseOnEsc(true);
        setCloseOnOutsideClick(false);
        setModality(ModalityMode.STRICT);

        format = new Select<>();
        format.setLabel(loc.getValue(M_L.LABEL_EXPORT_FORMAT));
        List<Exporter> exporters = exporterService.getExporters();
        format.setItems(exporters);
        format.setItemLabelGenerator(e -> e.getName() + " (." + e.getFileExtension() + ")");
        if (!exporters.isEmpty()) {
            format.setValue(exporters.getFirst());
        }

        styleChoice = createStyleChoice();
        // only a format that has fonts and colors takes a style, and each has the look it had before styles
        styleChoice.setVisible(format.getValue() != null && format.getValue().supportsStyles());
        selectDefaultStyle(format.getValue());
        format.addValueChangeListener(event -> {
            styleChoice.setVisible(event.getValue() != null && event.getValue().supportsStyles());
            selectDefaultStyle(event.getValue());
        });

        fileName = new TextField(loc.getValue(M_L.LABEL_FILE_NAME), StringUtils.defaultString(manuscript.getName()), "");
        bookTitle = new TextField(loc.getValue(M_L.LABEL_BOOK_TITLE), StringUtils.defaultString(manuscript.getName()), "");
        author = new TextField(loc.getValue(M_L.LABEL_AUTHOR), StringUtils.defaultIfBlank(user.getFullName(), user.getLogin()), "");
        DialogFocus.onOpen(this, fileName);

        from = new IntegerField(loc.getValue(M_L.LABEL_FROM_MESSAGE));
        from.setMin(1);
        from.setValue(1);
        from.setStepButtonsVisible(true);
        to = new IntegerField(loc.getValue(M_L.LABEL_TO_MESSAGE));
        to.setMin(1);
        to.setStepButtonsVisible(true);

        includeHeaders = new Checkbox(loc.getValue(M_L.LABEL_INCLUDE_TITLE_PAGE), true);

        includeAuthorship = new Checkbox(loc.getValue(M_L.LABEL_INCLUDE_AUTHORSHIP), false);
        includeAuthorship.setHelperText(loc.getValue(M_L.HELP_INCLUDE_AUTHORSHIP));
        includeAuthorship.setVisible(format.getValue() != null && format.getValue().usesAuthorship());
        format.addValueChangeListener(event -> includeAuthorship.setVisible(event.getValue() != null && event.getValue().usesAuthorship()));

        FormLayout form = new FormLayout();
        form.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1));
        form.add(format, styleChoice, fileName, bookTitle, author, from, to, includeHeaders, includeAuthorship);
        createExtensionFields().forEach(form::add);
        form.getChildren().forEach(c -> c.getElement().getClassList().add(CssStyles.FULL_WIDTH));
        add(form);

        Button export = new Button(loc.getValue(M_L.LABEL_EXPORT_BACKUP), Solid.FILE_EXPORT.create(), event -> start());
        export.setThemeName("primary");
        export.setEnabled(!exporters.isEmpty());
        getFooter().add(new Button(loc.getValue(L.LABEL_CANCEL), event -> close()), export);
        DialogShortcuts.submitWith(export, fileName, bookTitle, author, from, to);
    }

    /**
     * The fields an extension adds to the dialog, after the title page check box (empty here: a decorator of this method adds components to
     * the list it returns, and reads them when it decorates {@code export} to change what is exported).
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = List.class),
            locals = {@APILocals(name = "fields", type = List.class)})
    private List<Component> createExtensionFields() {
        List<Component> fields = new ArrayList<>();
        return fields;
    }

    /**
     * The choice of the style of the exported text: the styles for exports (the looks of the formats that the application brings, and the
     * user's own styles marked for exports) by name. The style of the format is chosen first, and again when the format changes.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = Select.class),
            locals = {@APILocals(name = "choice", type = Select.class),
                    @APILocals(name = "choices", type = List.class),
                    @APILocals(name = "style", type = PartStyle.class),
                    @APILocals(name = "e", type = Exception.class)})
    private Select<StyleChoice> createStyleChoice() {
        Select<StyleChoice> choice = new Select<>();
        choice.setLabel(loc.getValue(M_L.LABEL_EXPORT_STYLE));
        choice.setItemLabelGenerator(StyleChoice::text);
        List<StyleChoice> choices = new ArrayList<>();
        try {
            for (PartStyle style : PartStyleApplier.sorted(partStyleService.listForExport(), loc)) {
                choices.add(new StyleChoice(style.getDisplayName(loc), style));
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        choice.setItems(choices);
        return choice;
    }

    /**
     * Chooses the style the format has when the author does not: the one the user set for the format in the settings, else the look of the
     * format itself (nothing when the format has none or the user has no such style).
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "exporter", type = ExporterService.Exporter.class)},
            locals = {@APILocals(name = "styleId", type = String.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void selectDefaultStyle(Exporter exporter) {
        if (exporter == null) {
            return;
        }
        String styleId;
        try {
            styleId = exportSettingsService.getStyleId(exporter);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        if (styleId == null) {
            return;
        }
        styleChoice.getListDataView().getItems().filter(item -> item.style().getId().equals(styleId)).findFirst()
                .ifPresent(styleChoice::setValue);
    }

    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "exporter", type = ExporterService.Exporter.class),
                    @APILocals(name = "field", type = TextField.class),
                    @APILocals(name = "languageCode", type = String.class),
                    @APILocals(name = "templates", type = Map.class),
                    @APILocals(name = "lore", type = List.class),
                    @APILocals(name = "e", type = Exception.class),
                    @APILocals(name = "style", type = PartStyle.class),
                    @APILocals(name = "options", type = ExporterService.ExportOptions.class),
                    @APILocals(name = "file", type = String.class),
                    @APILocals(name = "last", type = Integer.class)})
    private void start() {
        Exporter exporter = format.getValue();
        boolean valid = true;
        for (TextField field : new TextField[]{fileName, bookTitle}) {
            field.setInvalid(StringUtils.isBlank(field.getValue()));
            valid &= !field.isInvalid();
        }
        if (from.isInvalid() || to.isInvalid()) {
            valid = false;
        } else if (from.getValue() != null && to.getValue() != null && to.getValue() < from.getValue()) {
            to.setErrorMessage(loc.getValue(M_L.ERROR_EXPORT_RANGE_INVALID));
            to.setInvalid(true);
            valid = false;
        } else {
            to.setInvalid(false);
        }
        if (!valid || exporter == null) {
            return;
        }

        String languageCode;
        Map<String, String> templates;
        List<ExportLoreEntry> lore;
        try {
            languageCode = manuscriptService.getLanguage(manuscript).getCode();
            templates = exportSettingsService.getTemplates(exporter, manuscript);
            lore = exporter.usesLore() ? exporterService.collectLore(manuscript) : List.of();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        PartStyle style = exporter.supportsStyles() && styleChoice.getValue() != null ? styleChoice.getValue().style() : null;
        ExportOptions options = new ExportOptions(bookTitle.getValue().trim(), StringUtils.trimToEmpty(author.getValue()),
                includeHeaders.getValue(), languageCode, style, templates, lore);
        String file = fileNameFor(fileName.getValue(), exporter);
        int first = from.getValue() == null ? 1 : from.getValue();
        Integer last = to.getValue();
        close();
        collect(exporter, options, file, first, last);
    }

    /**
     * Messages are collected on the active branch as it is now, in a dialog of its own since long books take a while.
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "exporter", type = ExporterService.Exporter.class),
                    @APIParameter(name = "options", type = ExporterService.ExportOptions.class),
                    @APIParameter(name = "file", type = String.class),
                    @APIParameter(name = "first", type = int.class),
                    @APIParameter(name = "last", type = Integer.class)},
            locals = {@APILocals(name = "collected", type = AtomicReference.class),
                    @APILocals(name = "collecting", type = ProgressBarDialog.class)})
    private void collect(Exporter exporter, ExportOptions options, String file, int first, Integer last) {
        AtomicReference<List<ChatMessage>> collected = new AtomicReference<>(List.of());

        ProgressBarDialog collecting = new ProgressBarDialog(true);
        collecting.setTitle(loc.getValue(M_L.MSG_EXPORT_COLLECTING));
        collecting.create();
        collecting.setAction(dialog -> {
            try {
                collected.set(chatMessageService.getBranchFromLeaf(manuscript.getActiveLeaf()).stream()
                        .filter(m -> StringUtils.isNotBlank(m.getResponse()))
                        .toList());
            } catch (Exception e) {
                failed(dialog, e);
            }
        });
        collecting.setAfterAction(() -> {
            List<ChatMessage> all = collected.get();
            int toIndex = last == null ? all.size() : Math.min(last, all.size());
            if (first > toIndex) {
                Notification.warning(loc.getValue(M_L.MSG_EXPORT_NOTHING));
                return;
            }
            List<ChatMessage> range = all.subList(first - 1, toIndex);
            ExportOptions withStatement = options;
            if (exporter.usesAuthorship() && includeAuthorship.getValue()) {
                try {
                    // worked out on the stored parts: their history is what tells who wrote the words
                    withStatement = options.withAuthorship(messageRevisionService.authorship(range));
                } catch (Exception e) {
                    UIUtils.internalServerError(loc, e);
                    return;
                }
            }
            export(exporter, withStatement, file, applyExportTexts(range));
        });
        collecting.open();
    }

    /**
     * The parts as the exporters get them: what the extensions registered in the {@link ExportTextRegistry} changed in the text (a passage
     * replaced, with a footnote), all of them at once on the stored text. The stored parts are not changed.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = List.class),
            parameters = {@APIParameter(name = "messages", type = List.class)})
    private List<ChatMessage> applyExportTexts(List<ChatMessage> messages) {
        return exportTexts.apply(messages, new ExportTextRegistry.Session() {
            @Override
            public Object source() {
                return ExportDialog.this;
            }

            @Override
            public Manuscript manuscript() {
                return manuscript;
            }
        });
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "exporter", type = ExporterService.Exporter.class),
                    @APIParameter(name = "options", type = ExporterService.ExportOptions.class),
                    @APIParameter(name = "file", type = String.class),
                    @APIParameter(name = "messages", type = List.class)},
            locals = {@APILocals(name = "exported", type = AtomicReference.class),
                    @APILocals(name = "exporting", type = ProgressBarDialog.class)})
    private void export(Exporter exporter, ExportOptions options, String file, List<ChatMessage> messages) {
        // the export is written into a temporary file and downloaded from it, it is never held in memory
        AtomicReference<Path> exported = new AtomicReference<>();

        ProgressBarDialog exporting = new ProgressBarDialog(true);
        exporting.setTitle(loc.getValue(M_L.MSG_EXPORTING));
        exporting.setTotal((long) messages.size());
        exporting.create();
        exporting.setAction(dialog -> {
            Path target = null;
            try {
                target = Files.createTempFile("marginalia-export-", "." + exporter.getFileExtension());
                exporter.exportTo(options, messages, new DialogProgress(dialog), target);
                if (dialog.isEndingWithoutResult()) {
                    // the exporter ended the dialog itself (it had nothing to export), there is nothing to download
                    deleteQuietly(target);
                } else {
                    exported.set(target);
                }
            } catch (Exception e) {
                deleteQuietly(target);
                failed(dialog, e);
            }
        });
        exporting.setAfterAction(() -> showResult(exporter, file, exported.get()));
        exporting.open();
    }

    /**
     * Called on the worker thread of the progress dialog, which then must not run its after action.
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "dialog", type = ProgressBarDialog.class),
                    @APIParameter(name = "e", type = Exception.class)})
    private void failed(ProgressBarDialog dialog, Exception e) {
        dialog.endWithoutResult();
        dialog.vaadinLocked(() -> {
            dialog.close();
            UIUtils.internalServerError(loc, e);
        });
    }

    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "exporter", type = ExporterService.Exporter.class),
                    @APIParameter(name = "file", type = String.class),
                    @APIParameter(name = "exported", type = Path.class)},
            locals = {@APILocals(name = "result", type = Dialog.class),
                    @APILocals(name = "download", type = Anchor.class),
                    @APILocals(name = "downloadButton", type = Button.class),
                    @APILocals(name = "content", type = VerticalLayout.class)})
    private void showResult(Exporter exporter, String file, Path exported) {
        Dialog result = new Dialog();
        result.setHeaderTitle(loc.getValue(M_L.LABEL_EXPORT_STORY));
        result.setCloseOnEsc(true);
        result.setCloseOnOutsideClick(false);
        result.setModality(ModalityMode.STRICT);

        Anchor download = new Anchor(new InputStreamDownloadHandler((InputStreamDownloadCallback) event ->
                new DownloadResponse(Files.newInputStream(exported), file, exporter.getMimeType(), Files.size(exported))), "");
        download.getElement().setAttribute("download", true);
        Button downloadButton = new Button(loc.getValue(L.LABEL_DOWNLOAD) + " " + file, Solid.DOWNLOAD.create());
        downloadButton.setThemeName("primary");
        download.add(downloadButton);

        VerticalLayout content = new VerticalLayout(new Span(String.format(loc.getValue(M_L.MSG_EXPORT_READY), file)), download);
        content.setPadding(false);
        result.add(content);
        result.getFooter().add(new Button(loc.getValue(L.LABEL_CLOSE), event -> result.close()));
        // the file is kept only as long as the dialog is open (it can be downloaded more than once)
        result.addOpenedChangeListener(event -> {
            if (!event.isOpened()) {
                deleteQuietly(exported);
            }
        });
        result.addDetachListener(event -> deleteQuietly(exported));
        result.open();
    }

    private static void deleteQuietly(Path file) {
        if (file != null) {
            try {
                Files.deleteIfExists(file);
            } catch (Exception e) {
                // a temporary file that stays is not worth an error
            }
        }
    }

    /**
     * @return name of the file with the extension of the exporter, characters that file systems don't allow replaced
     */
    static String fileNameFor(String name, Exporter exporter) {
        String extension = "." + exporter.getFileExtension();
        String base = name.trim();
        if (base.toLowerCase().endsWith(extension)) {
            base = base.substring(0, base.length() - extension.length());
        }
        base = base.replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_").trim();
        return (base.isEmpty() ? "export" : base) + extension;
    }

    /** The progress window of an export as the {@link ExporterService.ExportProgress} of the exporter. */
    private static final class DialogProgress implements ExporterService.ExportProgress {

        private final ProgressBarDialog dialog;

        private DialogProgress(ProgressBarDialog dialog) {
            this.dialog = dialog;
        }

        @Override
        public void updateProgress() {
            dialog.updateProgress();
        }

        @Override
        public void stopWithoutResult(String message) {
            // the after action sees the flag and offers no download, as after a failed export
            dialog.endWithoutResult();
            dialog.vaadinLocked(() -> {
                dialog.close();
                if (message != null) {
                    Notification.warning(message, Notification.DURATION_LONGER);
                }
            });
        }

        @Override
        public void warn(String message) {
            dialog.vaadinLocked(() -> Notification.warning(message));
        }
    }
}
