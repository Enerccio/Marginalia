package com.github.enerccio.marginalia.ui.dialogs.phone.manuscript;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.BackupService;
import com.github.enerccio.marginalia.domain.service.BackupService.BackupExport;
import com.github.enerccio.marginalia.domain.service.BackupService.BackupStrategy;
import com.github.enerccio.marginalia.domain.service.BackupService.ManuscriptBackup;
import com.github.enerccio.marginalia.domain.service.LorebookService.LorebookDecision;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.marginalia.ui.dialogs.LorebookImportDialog;
import com.github.enerccio.llm.commons.ui.dialogs.ProgressBarDialog;
import com.github.enerccio.llm.commons.ui.dialogs.TextInputDialog;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneManuscriptDialog;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneManuscriptDialogPart;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ModalityMode;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.server.streams.DownloadResponse;
import com.vaadin.flow.server.streams.InputStreamDownloadCallback;
import com.vaadin.flow.server.streams.InputStreamDownloadHandler;
import com.vaadin.flow.server.streams.UploadHandler;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/**
 * The backups tab of the {@link PhoneManuscriptDialog}: the strategy fields are stacked and a backup is one row (what
 * it holds and its buttons below) instead of a wide table.
 */
@Configurable
@Extendable
public class PhoneManuscriptBackupPart implements PhoneManuscriptDialogPart {

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private BackupService backupService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private SettingService settingService;

    private final PhoneManuscriptDialog parent;
    private Grid<ManuscriptBackup> grid;
    private Button takeBackupBtn;
    private Button importBackupBtn;
    private Button refreshBtn;
    private Checkbox includeInheritedCheckbox;
    // whether a backup that is taken has the versions of the parts; off, they can be large
    private Checkbox includeHistoryCheckbox;

    private Checkbox perManuscriptCheckbox;
    private ComboBox<BackupStrategy> backupStrategyCombo;
    private IntegerField backupStrategyValueField;
    private boolean loadingStrategy = false;

    public PhoneManuscriptBackupPart(PhoneManuscriptDialog parent) {
        this.parent = parent;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "mainLayout", type = VerticalLayout.class),
                    @APILocals(name = "strategyForm", type = VerticalLayout.class),
                    @APILocals(name = "toolbar", type = FlexLayout.class)})
    @Override
    public Component create() throws Exception {
        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setPadding(true);
        mainLayout.setSpacing(true);

        VerticalLayout strategyForm = new VerticalLayout();
        strategyForm.setWidthFull();
        strategyForm.setPadding(false);

        perManuscriptCheckbox = new Checkbox(loc.getValue(M_L.LABEL_PER_MANUSCRIPT_BACKUP));

        backupStrategyCombo = new ComboBox<>(loc.getValue(M_L.LABEL_BACKUP_STRATEGY));
        backupStrategyCombo.setWidthFull();
        backupStrategyCombo.setItems(BackupStrategy.values());
        backupStrategyCombo.setClearButtonVisible(true);
        backupStrategyCombo.setItemLabelGenerator(s -> {
            if (s == null) {
                return loc.getValue(M_L.ENUM_BACKUP_STRATEGY_NONE);
            }
            return loc.getValue(loc.getBackupStrategy(s));
        });

        backupStrategyValueField = new IntegerField(loc.getValue(M_L.LABEL_BACKUP_STRATEGY_VALUE_MESSAGES));
        backupStrategyValueField.setWidthFull();
        backupStrategyValueField.setMin(1);
        backupStrategyValueField.setStepButtonsVisible(true);

        perManuscriptCheckbox.addValueChangeListener(e -> {
            if (loadingStrategy) return;
            if (Boolean.TRUE.equals(e.getValue())) {
                backupStrategyCombo.setReadOnly(false);
                saveManuscriptStrategy();
            } else {
                try {
                    Manuscript manuscript = parent.refreshManuscript();
                    manuscript.setBackupStrategy(null);
                    manuscript.setBackupStrategyValue(null);
                    parent.save();
                    loadBackupStrategyUI();
                } catch (Exception ex) {
                    UIUtils.internalServerError(loc, ex);
                }
            }
        });

        backupStrategyCombo.addValueChangeListener(e -> {
            if (loadingStrategy) return;
            updateStrategyValueFieldState(e.getValue());
            if (perManuscriptCheckbox.getValue()) {
                saveManuscriptStrategy();
            }
        });

        backupStrategyValueField.addValueChangeListener(e -> {
            if (loadingStrategy) return;
            if (e.isFromClient() && perManuscriptCheckbox.getValue()) {
                saveManuscriptStrategy();
            }
        });

        strategyForm.add(perManuscriptCheckbox, backupStrategyCombo, backupStrategyValueField);

        FlexLayout toolbar = new FlexLayout();
        toolbar.setWidthFull();
        toolbar.addClassNames(CssStyles.FLEX_WRAP, CssStyles.GAP_S);

        takeBackupBtn = new Button(loc.getValue(M_L.LABEL_TAKE_BACKUP), Solid.PLUS.create(), event -> takeBackup());
        takeBackupBtn.setThemeName("primary");

        importBackupBtn = new Button(loc.getValue(M_L.LABEL_IMPORT_BACKUP), Solid.FILE_IMPORT.create(), event -> openImportDialog());

        refreshBtn = new Button(loc.getValue(L.LABEL_REFRESH), Solid.REFRESH.create(), event -> refreshBackups());

        includeInheritedCheckbox = new Checkbox(loc.getValue(M_L.LABEL_EXPORT_INHERITED_SETTINGS), true);

        includeHistoryCheckbox = new Checkbox(loc.getValue(M_L.LABEL_BACKUP_INCLUDE_HISTORY), false);

        toolbar.add(takeBackupBtn, includeHistoryCheckbox, importBackupBtn, refreshBtn, includeInheritedCheckbox);

        grid = new Grid<>(ManuscriptBackup.class, false);
        grid.setSizeFull();
        // rows grow with their content, so the buttons of a backup wrap under its description
        grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT);
        grid.addComponentColumn(this::createItem).setFlexGrow(1);

        mainLayout.add(strategyForm, toolbar, grid);
        mainLayout.setFlexGrow(1, grid);
        return mainLayout;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class)},
            locals = {@APILocals(name = "date", type = Span.class),
                    @APILocals(name = "counts", type = Span.class),
                    @APILocals(name = "restoreBtn", type = Button.class),
                    @APILocals(name = "cloneBtn", type = Button.class),
                    @APILocals(name = "exportComponent", type = Component.class),
                    @APILocals(name = "deleteBtn", type = Button.class),
                    @APILocals(name = "actions", type = FlexLayout.class),
                    @APILocals(name = "item", type = VerticalLayout.class)})
    private Component createItem(ManuscriptBackup backup) {
        Span date = new Span(backup.getBackupCreationDate() != null
                ? loc.getDateHourFormat().format(backup.getBackupCreationDate())
                : "");
        date.addClassName(CssStyles.TEXT_BOLD);

        Span counts = new Span(loc.getValue(M_L.LABEL_MESSAGES_COUNT) + ": " + backup.getTotalMessagesCount()
                + ", " + loc.getValue(M_L.LABEL_RESOURCES) + ": " + backup.getImageCount());
        counts.addClassName(CssStyles.HINT_TEXT);

        Button restoreBtn = new Button(loc.getValue(M_L.LABEL_RESTORE_BACKUP), Solid.UNDO.create(), event -> openRestoreOptionsDialog(backup));
        restoreBtn.setThemeName("small primary");

        Button cloneBtn = new Button(loc.getValue(M_L.LABEL_CLONE_BACKUP), Solid.COPY.create(), event -> cloneBackup(backup));
        cloneBtn.setThemeName("small");

        Component exportComponent = createExport(backup);

        Button deleteBtn = new Button(Solid.TRASH.create(), event -> deleteBackup(backup));
        deleteBtn.setThemeName("small error");

        FlexLayout actions = new FlexLayout(restoreBtn, cloneBtn, exportComponent, deleteBtn);
        actions.setWidthFull();
        actions.addClassNames(CssStyles.FLEX_WRAP, CssStyles.GAP_S);

        VerticalLayout item = new VerticalLayout(date, counts, actions);
        item.setWidthFull();
        item.setPadding(false);
        item.setSpacing(false);
        item.addClassName(CssStyles.MIN_WIDTH_0);
        return item;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "strategy", type = BackupService.BackupStrategy.class)})
    private void updateStrategyValueFieldState(BackupStrategy strategy) {
        if (strategy == null || strategy == BackupStrategy.DISABLED) {
            backupStrategyValueField.setVisible(false);
        } else if (strategy == BackupStrategy.AFTER_N_MESSAGES) {
            backupStrategyValueField.setVisible(true);
            backupStrategyValueField.setLabel(loc.getValue(M_L.LABEL_BACKUP_STRATEGY_VALUE_MESSAGES));
        } else if (strategy == BackupStrategy.AFTER_N_MINUTES) {
            backupStrategyValueField.setVisible(true);
            backupStrategyValueField.setLabel(loc.getValue(M_L.LABEL_BACKUP_STRATEGY_VALUE_MINUTES));
        }
        if (!perManuscriptCheckbox.getValue()) {
            backupStrategyValueField.setReadOnly(true);
        } else {
            backupStrategyValueField.setReadOnly(strategy == null);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class),
                    @APILocals(name = "userSetting", type = UserSetting.class),
                    @APILocals(name = "strategy", type = BackupService.BackupStrategy.class),
                    @APILocals(name = "valStr", type = String.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void loadBackupStrategyUI() {
        loadingStrategy = true;
        try {
            Manuscript manuscript = parent.refreshManuscript();
            UserSetting userSetting = settingService.getOrCreate(UserSetting.class);

            boolean hasOverride = manuscript.getBackupStrategy() != null || manuscript.getBackupStrategyValue() != null;
            perManuscriptCheckbox.setValue(hasOverride);

            BackupStrategy strategy;
            String valStr;

            if (hasOverride) {
                strategy = manuscript.getBackupStrategy();
                valStr = manuscript.getBackupStrategyValue();
                backupStrategyCombo.setReadOnly(false);
            } else {
                strategy = userSetting.getBackupStrategy();
                valStr = userSetting.getBackupStrategyValue();
                backupStrategyCombo.setReadOnly(true);
            }

            backupStrategyCombo.setValue(strategy);
            if (StringUtils.isNotBlank(valStr) && StringUtils.isNumeric(valStr)) {
                backupStrategyValueField.setValue(Integer.parseInt(valStr));
            } else {
                backupStrategyValueField.setValue(1);
            }

            updateStrategyValueFieldState(strategy);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        } finally {
            loadingStrategy = false;
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class),
                    @APILocals(name = "strategy", type = BackupService.BackupStrategy.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void saveManuscriptStrategy() {
        try {
            Manuscript manuscript = parent.refreshManuscript();
            BackupStrategy strategy = backupStrategyCombo.getValue();
            manuscript.setBackupStrategy(strategy);
            manuscript.setBackupStrategyValue(strategy != null && backupStrategyValueField.getValue() != null ? String.valueOf(backupStrategyValueField.getValue()) : null);
            parent.save();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * A backup without images is downloaded right away, one with images asks first whether to pack them.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class)},
            locals = {@APILocals(name = "exportBtn", type = Button.class)})
    private Component createExport(ManuscriptBackup backup) {
        if (backup.getImageCount() == 0) {
            Button exportBtn = new Button(loc.getValue(M_L.LABEL_EXPORT_BACKUP), Solid.DOWNLOAD.create());
            exportBtn.setThemeName("small");
            return downloadOf(backup, exportBtn);
        }
        Button exportBtn = new Button(loc.getValue(M_L.LABEL_EXPORT_BACKUP), Solid.DOWNLOAD.create(), event -> askAboutImages(backup));
        exportBtn.setThemeName("small");
        return exportBtn;
    }

    /**
     * @return an anchor around the button that downloads the JSON of the backup
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Anchor.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class),
                    @APIParameter(name = "button", type = Button.class)},
            locals = {@APILocals(name = "anchor", type = Anchor.class)})
    private Anchor downloadOf(ManuscriptBackup backup, Button button) {
        Anchor anchor = new Anchor(new InputStreamDownloadHandler((InputStreamDownloadCallback) downloadEvent -> {
            try {
                // a copy of the stored file, deleted when it's downloaded, so a big backup is never in memory
                BackupExport export = backupService.exportBackup(backup, false, includeInheritedCheckbox.getValue(), null);
                return new DownloadResponse(new TempFileInputStream(export.file()), export.fileName(), export.mimeType(), export.file().length());
            } catch (Exception e) {
                throw new IOException(e);
            }
        }), "");
        anchor.getElement().setAttribute("download", true);
        anchor.add(button);
        return anchor;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class)},
            locals = {@APILocals(name = "dialog", type = Dialog.class),
                    @APILocals(name = "withImages", type = Button.class),
                    @APILocals(name = "without", type = Button.class),
                    @APILocals(name = "withoutImages", type = Anchor.class),
                    @APILocals(name = "content", type = VerticalLayout.class)})
    private void askAboutImages(ManuscriptBackup backup) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(loc.getValue(M_L.LABEL_EXPORT_BACKUP));
        dialog.setWidth("90vw");

        Button withImages = new Button(loc.getValue(M_L.LABEL_WITH_RESOURCES), Solid.IMAGES.create(), event -> {
            dialog.close();
            packWithImages(backup);
        });
        withImages.setThemeName("primary");

        Button without = new Button(loc.getValue(M_L.LABEL_WITHOUT_RESOURCES), Solid.FILE_CODE.create());
        // the download starts with the click, the dialog closes with it
        Anchor withoutImages = downloadOf(backup, without);
        without.addClickListener(event -> dialog.close());

        VerticalLayout content = new VerticalLayout(new Span(String.format(loc.getValue(M_L.MSG_BACKUP_EXPORT_RESOURCES), backup.getImageCount())));
        content.setPadding(false);
        dialog.add(content);
        dialog.getFooter().add(new Button(loc.getValue(L.LABEL_CANCEL), event -> dialog.close()), withoutImages, withImages);
        dialog.open();
    }

    /**
     * Packs the images into a file on disk, one image at a time, and offers it for download.
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class)},
            locals = {@APILocals(name = "packed", type = AtomicReference.class),
                    @APILocals(name = "failure", type = AtomicReference.class),
                    @APILocals(name = "packing", type = ProgressBarDialog.class)})
    private void packWithImages(ManuscriptBackup backup) {
        AtomicReference<BackupExport> packed = new AtomicReference<>();
        // the worker thread does not read the component
        boolean inherited = includeInheritedCheckbox.getValue();
        AtomicReference<Exception> failure = new AtomicReference<>();

        ProgressBarDialog packing = new ProgressBarDialog(true);
        packing.setTitle(loc.getValue(M_L.MSG_PACKING_BACKUP));
        packing.setTotal((long) backup.getImageCount());
        packing.create();
        packing.setAction(dialog -> {
            try {
                packed.set(backupService.exportBackup(backup, true, inherited, dialog::updateProgress));
            } catch (Exception e) {
                failure.set(e);
            }
        });
        packing.setAfterAction(() -> {
            if (failure.get() != null) {
                UIUtils.internalServerError(loc, failure.get());
            } else {
                showPacked(packed.get());
            }
        });
        packing.open();
    }

    @PublicAPI(from = "1.14.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "export", type = BackupService.BackupExport.class)},
            locals = {@APILocals(name = "result", type = Dialog.class),
                    @APILocals(name = "download", type = Anchor.class),
                    @APILocals(name = "downloadButton", type = Button.class),
                    @APILocals(name = "content", type = VerticalLayout.class),
                    @APILocals(name = "missing", type = Span.class),
                    @APILocals(name = "external", type = Span.class)})
    private void showPacked(BackupExport export) {
        Dialog result = new Dialog();
        result.setHeaderTitle(loc.getValue(M_L.LABEL_EXPORT_BACKUP));
        result.setCloseOnEsc(true);
        result.setCloseOnOutsideClick(false);
        result.setModality(ModalityMode.STRICT);

        Anchor download = new Anchor(new InputStreamDownloadHandler((InputStreamDownloadCallback) event ->
                new DownloadResponse(new FileInputStream(export.file()), export.fileName(), export.mimeType(), export.file().length())), "");
        download.getElement().setAttribute("download", true);
        Button downloadButton = new Button(loc.getValue(L.LABEL_DOWNLOAD) + " " + export.fileName(), Solid.DOWNLOAD.create());
        downloadButton.setThemeName("primary");
        download.add(downloadButton);

        VerticalLayout content = new VerticalLayout(new Span(String.format(loc.getValue(M_L.MSG_BACKUP_READY), export.fileName())), download);
        if (export.missingImages() > 0) {
            Span missing = new Span(String.format(loc.getValue(M_L.MSG_BACKUP_RESOURCES_MISSING), export.missingImages()));
            missing.addClassName(CssStyles.TEXT_ERROR);
            content.add(missing);
        }
        if (export.externalFiles() > 0) {
            Span external = new Span(String.format(loc.getValue(M_L.MSG_BACKUP_EXTERNAL_FILES), export.externalFiles()));
            external.addClassName(CssStyles.TEXT_SECONDARY);
            content.add(external);
        }
        content.setPadding(false);
        result.add(content);
        result.getFooter().add(new Button(loc.getValue(L.LABEL_CLOSE), event -> result.close()));
        // the file is kept only as long as the dialog is open
        result.addOpenedChangeListener(event -> {
            if (!event.isOpened()) {
                FileUtils.deleteQuietly(export.file());
            }
        });
        result.open();
    }

    /**
     * Deletes the file when it has been read.
     */
    private static final class TempFileInputStream extends FileInputStream {
        private final File file;

        private TempFileInputStream(File file) throws IOException {
            super(file);
            this.file = file;
        }

        @Override
        public void close() throws IOException {
            try {
                super.close();
            } finally {
                FileUtils.deleteQuietly(file);
            }
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void takeBackup() {
        try {
            Manuscript manuscript = parent.refreshManuscript();
            backupService.takeBackup(manuscript, includeHistoryCheckbox.getValue());
            refreshBackups();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = Dialog.class),
                    @APILocals(name = "upload", type = Upload.class),
                    @APILocals(name = "cancelBtn", type = Button.class),
                    @APILocals(name = "layout", type = VerticalLayout.class)})
    private void openImportDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(loc.getValue(M_L.LABEL_IMPORT_BACKUP));
        dialog.setWidth("90vw");

        // a backup can be big (and have images), it is read from a file and not held in memory
        Upload upload = new Upload(UploadHandler.toTempFile((metadata, file) -> {
            try {
                Manuscript manuscript = parent.refreshManuscript();
                backupService.importBackup(manuscript, file);
                dialog.close();
                refreshBackups();
            } catch (IllegalArgumentException e) {
                Notification.warning(e.getMessage());
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            } finally {
                FileUtils.deleteQuietly(file);
            }
        }));
        upload.setAcceptedFileExtensions(".json", ".zip");

        Button cancelBtn = new Button(loc.getValue(L.LABEL_CANCEL), event -> dialog.close());

        VerticalLayout layout = new VerticalLayout(upload);
        layout.setPadding(true);

        dialog.add(layout);
        dialog.getFooter().add(cancelBtn);
        dialog.open();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class)},
            locals = {@APILocals(name = "dialog", type = Dialog.class),
                    @APILocals(name = "layout", type = VerticalLayout.class),
                    @APILocals(name = "msgSpan", type = Span.class),
                    @APILocals(name = "fullRestoreBtn", type = Button.class),
                    @APILocals(name = "messagesOnlyBtn", type = Button.class),
                    @APILocals(name = "cancelBtn", type = Button.class)})
    private void openRestoreOptionsDialog(ManuscriptBackup backup) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(loc.getValue(M_L.LABEL_RESTORE_OPTION_TITLE));
        dialog.setWidth("90vw");

        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(true);
        layout.setSpacing(true);

        Span msgSpan = new Span(loc.getValue(M_L.LABEL_RESTORE_OPTION_MSG));

        Button fullRestoreBtn = new Button(loc.getValue(M_L.LABEL_FULL_RESTORE), Solid.CHECK_DOUBLE.create(), event -> {
            dialog.close();
            try {
                LorebookImportDialog.resolve(backupService.analyzeLorebooks(backup),
                        decisions -> performRestore(backup, false, decisions));
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
        fullRestoreBtn.setThemeName("primary");
        fullRestoreBtn.setWidthFull();

        Button messagesOnlyBtn = new Button(loc.getValue(M_L.LABEL_MESSAGES_ONLY_RESTORE), Solid.COMMENT_ALT.create(), event -> {
            dialog.close();
            performRestore(backup, true, null);
        });
        messagesOnlyBtn.setWidthFull();

        layout.add(msgSpan, fullRestoreBtn, messagesOnlyBtn);
        dialog.add(layout);

        Button cancelBtn = new Button(loc.getValue(L.LABEL_CANCEL), event -> dialog.close());
        dialog.getFooter().add(cancelBtn);

        dialog.open();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class),
                    @APIParameter(name = "messagesOnly", type = boolean.class),
                    @APIParameter(name = "lorebookDecisions", type = Map.class)},
            locals = {@APILocals(name = "current", type = Manuscript.class),
                    @APILocals(name = "restored", type = Manuscript.class),
                    @APILocals(name = "onClose", type = Runnable.class),
                    @APILocals(name = "updated", type = Manuscript.class),
                    @APILocals(name = "newDialog", type = PhoneManuscriptDialog.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void performRestore(ManuscriptBackup backup, boolean messagesOnly, Map<String, LorebookDecision> lorebookDecisions) {
        try {
            Manuscript current = parent.refreshManuscript();
            Manuscript restored = backupService.applyBackup(current, backup, messagesOnly, lorebookDecisions);
            Runnable onClose = parent.getOnClose();

            parent.close();

            Manuscript updated = manuscriptService.find(restored.getId());
            PhoneManuscriptDialog newDialog = new PhoneManuscriptDialog(updated);
            newDialog.setOnClose(onClose);
            newDialog.create();
            newDialog.open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class)},
            locals = {@APILocals(name = "dialog", type = TextInputDialog.class)})
    private void cloneBackup(ManuscriptBackup backup) {
        TextInputDialog dialog = new TextInputDialog.Builder(loc.getValue(M_L.LABEL_NEW_MANUSCRIPT_NAME), newName -> {
            if (backup.getImageCount() == 0) {
                cloneBackup(backup, newName, false);
                return;
            }
            ConfirmDialog.show(String.format(loc.getValue(M_L.MSG_CLONE_BACKUP_RESOURCES), backup.getImageCount()),
                    loc.getValue(M_L.LABEL_WITH_RESOURCES), loc.getValue(M_L.LABEL_WITHOUT_RESOURCES),
                    () -> cloneBackup(backup, newName, true), () -> cloneBackup(backup, newName, false), true);
        }).messageRequired().showCancel(true).build();
        dialog.open();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class),
                    @APIParameter(name = "newName", type = String.class),
                    @APIParameter(name = "withImages", type = boolean.class)},
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void cloneBackup(ManuscriptBackup backup, String newName, boolean withImages) {
        try {
            LorebookImportDialog.resolve(backupService.analyzeLorebooks(backup), decisions -> {
                try {
                    Manuscript cloned = backupService.cloneBackup(backup, newName, decisions, withImages);
                    Notification.success(loc.getValue(M_L.LABEL_CLONE_BACKUP) + ": " + cloned.getName());
                    refreshBackups();
                } catch (Exception e) {
                    UIUtils.internalServerError(loc, e);
                }
            });
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "backup", type = BackupService.ManuscriptBackup.class)})
    private void deleteBackup(ManuscriptBackup backup) {
        ConfirmDialog.show(loc.getValue(L.MSG_CONFIRM_DELETE), () -> {
            try {
                backupService.deleteBackup(backup);
                refreshBackups();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class),
                    @APILocals(name = "backups", type = List.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void refreshBackups() {
        try {
            Manuscript manuscript = parent.refreshManuscript();
            if (manuscript != null) {
                List<ManuscriptBackup> backups = backupService.getBackups(manuscript);
                grid.setItems(backups != null ? backups : new ArrayList<>());
            }
            loadBackupStrategyUI();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "frozen", type = boolean.class)})
    @Override
    public void setFrozen(boolean frozen) {
        // no need
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "manuscript", type = Manuscript.class)})
    @Override
    public void load(Manuscript manuscript) {
        refreshBackups();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabLeave() throws Exception {

    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabEnter() throws Exception {
        refreshBackups();
    }
}