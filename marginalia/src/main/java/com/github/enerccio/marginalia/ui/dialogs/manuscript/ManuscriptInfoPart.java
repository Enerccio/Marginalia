package com.github.enerccio.marginalia.ui.dialogs.manuscript;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.AIService;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.ProtocolService;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.ui.dialogs.ManuscriptDialog;
import com.github.enerccio.marginalia.ui.main.Viewer;
import com.github.enerccio.marginalia.ui.widgets.*;
import com.github.enerccio.llm.commons.ui.widgets.*;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.RouteConfiguration;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.VaadinRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.vaadin.firitin.layouts.VTabSheet;

import java.util.List;
import java.util.Objects;

@Configurable
@Extendable
public class ManuscriptInfoPart implements ManuscriptDialogPart {

    @Autowired
    private Localization loc;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private ChatMessageService chatMessageService;

    private final ManuscriptDialog parent;

    @PublicAPI(from = "1.1.0", type = TextField.class)
    private TextField nameField;
    private TagMultiComboBox tags;
    @PublicAPI(from = "1.1.0", type = TextArea.class)
    private TextArea descriptionField;
    private InheritedLanguageCombo languageCombo;
    private HistoryLimitField historyLimitField;
    private ComboBox<AI> aiCombo;
    // the model the combo box was loaded with
    private AI shownAi;
    @PublicAPI(from = "1.1.0", type = ComboBox.class)
    private ComboBox<Protocol> protocolCombo;
    private Checkbox publishedCheckbox;
    private Checkbox showImagesCheckbox;
    private Checkbox extendedApiOnlyCheckbox;

    private IntegerField totalWordCountField;
    private IntegerField totalTokenCountField;
    private IntegerField branchWordCountField;
    private IntegerField branchTokenCountField;
    private AuthorshipField authorshipField;

    private boolean loading = false;

    public ManuscriptInfoPart(ManuscriptDialog parent) {
        this.parent = parent;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "container", type = VTabSheet.class)},
            locals = {@APILocals(name = "mainLayout", type = VerticalLayout.class),
                    @APILocals(name = "formLayout", type = FormLayout.class),
                    @APILocals(name = "syntheticFormLayout", type = FormLayout.class)})
    @Override
    public Component create(VTabSheet container) throws Exception {
        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setPadding(true);
        mainLayout.setSpacing(true);

        createFields();

        FormLayout formLayout = new FormLayout();
        formLayout.setWidthFull();
        formLayout.add(nameField, tags, descriptionField);
        formLayout.setColspan(descriptionField, 2);
        formLayout.add(languageCombo, historyLimitField, aiCombo, protocolCombo, publishedCheckbox, showImagesCheckbox,
                extendedApiOnlyCheckbox);
        formLayout.setColspan(publishedCheckbox, 2);
        formLayout.setColspan(showImagesCheckbox, 2);
        formLayout.setColspan(extendedApiOnlyCheckbox, 2);

        FormLayout syntheticFormLayout = new FormLayout();
        syntheticFormLayout.setWidthFull();
        syntheticFormLayout.add(totalWordCountField, totalTokenCountField, branchWordCountField, branchTokenCountField, authorshipField);
        syntheticFormLayout.setColspan(authorshipField, 2);

        mainLayout.add(formLayout, syntheticFormLayout);

        container.add(loc.getValue(M_L.LABEL_INFO_PART), mainLayout);
        return mainLayout;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    private void createFields() {
        nameField = new TextField(loc.getValue(L.LABEL_NAME));
        nameField.setWidthFull();
        nameField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                if (StringUtils.isBlank(e.getValue())) {
                    nameField.setInvalid(true);
                    nameField.setErrorMessage(loc.getValue(M_L.ERROR_NAME_CANT_BE_EMPTY));
                } else {
                    nameField.setInvalid(false);
                    nameField.setErrorMessage("");
                }
                autosave();
            }
        });

        tags = new TagMultiComboBox(loc.getValue(M_L.LABEL_TAGS));

        descriptionField = new TextArea(loc.getValue(L.LABEL_DESCRIPTION));
        descriptionField.setWidthFull();
        ResizableTextArea.install(loc, descriptionField, "160px");
        descriptionField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
        });

        languageCombo = new InheritedLanguageCombo(loc.getValue(L.LABEL_LANGUAGE));
        languageCombo.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
        });

        historyLimitField = new HistoryLimitField(loc.getValue(M_L.LABEL_HISTORY_MAX_VERSIONS));
        historyLimitField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
        });

        aiCombo = new ComboBox<>(loc.getValue(L.LABEL_MODEL));
        aiCombo.setWidthFull();
        aiCombo.setItemLabelGenerator(AI::getName);
        aiCombo.setClearButtonVisible(true);
        aiCombo.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
        });

        protocolCombo = new ComboBox<>(loc.getValue(L.LABEL_PROTOCOLS));
        protocolCombo.setWidthFull();
        protocolCombo.setItemLabelGenerator(Protocol::getName);
        protocolCombo.setClearButtonVisible(true);
        protocolCombo.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
        });

        showImagesCheckbox = new Checkbox(loc.getValue(M_L.LABEL_SHOW_IMAGES_TO_READERS));
        showImagesCheckbox.setHelperComponent(new Span(loc.getValue(M_L.MSG_SHOW_IMAGES_TO_READERS_HELP)));
        showImagesCheckbox.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
        });
        extendedApiOnlyCheckbox = new Checkbox(loc.getValue(M_L.LABEL_EXTENDED_API_ONLY));
        extendedApiOnlyCheckbox.setHelperComponent(new Span(loc.getValue(M_L.MSG_EXTENDED_API_ONLY_HELP)));
        extendedApiOnlyCheckbox.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
        });
        publishedCheckbox = new Checkbox(loc.getValue(M_L.LABEL_PUBLISHED));
        publishedCheckbox.setHelperComponent(new Span(loc.getValue(M_L.MSG_PUBLISHED_HELP)));
        publishedCheckbox.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                autosave();
            }
            if (e.getValue()) {
                String relativeUrl = RouteConfiguration.forSessionScope().getUrl(Viewer.class) + "/" + parent.getManuscript().getUuid();
                RouterLink routerLink = new RouterLink(relativeUrl, Viewer.class, parent.getManuscript().getUuid());
                VerticalLayout verticalLayout = new VerticalLayout(new Span(loc.getValue(M_L.MSG_PUBLISHED_HELP)),
                        routerLink);
                verticalLayout.setWidthFull();
                verticalLayout.setSpacing(false);
                verticalLayout.setPadding(false);
                verticalLayout.setMargin(false);
                publishedCheckbox.setHelperComponent(verticalLayout);
                UI.getCurrent().getPage().fetchCurrentURL(url -> {
                    String baseUri = url.getProtocol() + "://" + url.getAuthority();
                    String fullPath = baseUri + VaadinRequest.getCurrent().getContextPath() + "/" + relativeUrl;
                    routerLink.setText(fullPath);
                });
            } else {
                publishedCheckbox.setHelperComponent(new Span(loc.getValue(M_L.MSG_PUBLISHED_HELP)));
            }
        });

        totalWordCountField = new IntegerField(loc.getValue(M_L.LABEL_TOTAL_WORD_COUNT));
        totalWordCountField.setWidthFull();
        totalWordCountField.setReadOnly(true);

        totalTokenCountField = new IntegerField(loc.getValue(M_L.LABEL_TOTAL_TOKEN_COUNT));
        totalTokenCountField.setWidthFull();
        totalTokenCountField.setReadOnly(true);

        branchWordCountField = new IntegerField(loc.getValue(M_L.LABEL_BRANCH_WORD_COUNT));
        branchWordCountField.setWidthFull();
        branchWordCountField.setReadOnly(true);

        branchTokenCountField = new IntegerField(loc.getValue(M_L.LABEL_BRANCH_TOKEN_COUNT));
        branchTokenCountField.setWidthFull();
        branchTokenCountField.setReadOnly(true);

        authorshipField = new AuthorshipField(() -> {
            try {
                return refreshModel();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
                return null;
            }
        });
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Manuscript.class))
    private Manuscript refreshModel() throws Exception {
        return parent.refreshManuscript();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void autosave() {
        if (loading) {
            return;
        }
        try {
            Manuscript manuscript = refreshModel();
            if (manuscript == null) {
                return;
            }

            if (StringUtils.isNotBlank(nameField.getValue()))
                manuscript.setName(nameField.getValue());
            manuscript.setDescription(descriptionField.getValue());
            manuscript.setLanguage(languageCombo.getValue());
            manuscript.setHistoryMaxVersions(historyLimitField.getValue());
            // only what was picked here: the model may have been replaced since the book was shown (ReplaceModelDialog, another page)
            if (!Objects.equals(aiCombo.getValue(), shownAi)) {
                manuscript.setAi(aiCombo.getValue());
                shownAi = aiCombo.getValue();
            }
            manuscript.setProtocol(protocolCombo.getValue());
            manuscript.setPublished(Boolean.TRUE.equals(publishedCheckbox.getValue()));
            manuscript.setShowImagesToReaders(Boolean.TRUE.equals(showImagesCheckbox.getValue()));
            manuscript.setExtendedApiOnly(Boolean.TRUE.equals(extendedApiOnlyCheckbox.getValue()));

            manuscript = parent.save();
            parent.setHeaderTitle(manuscript.getName());
            updateSyntheticFields(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "manuscript", type = Manuscript.class)})
    private void updateSyntheticFields(Manuscript manuscript) throws Exception {
        if (manuscript == null || manuscript.getId() == null) {
            totalWordCountField.setValue(0);
            totalTokenCountField.setValue(0);
            branchWordCountField.setValue(0);
            branchTokenCountField.setValue(0);
            return;
        }

        int totalWords = chatMessageService.getTotalWordCount(manuscript);
        int totalTokens = chatMessageService.getTotalTokenCount(manuscript);
        int branchWords = chatMessageService.getBranchWordCount(manuscript.getActiveLeaf());
        long branchTokens = chatMessageService.getBranchTokenCount(manuscript.getActiveLeaf());

        totalWordCountField.setValue(totalWords);
        totalTokenCountField.setValue(totalTokens);
        branchWordCountField.setValue(branchWords);
        branchTokenCountField.setValue((int) branchTokens);
    }

    /**
     * Free from the inference on: the generation does not need the settings of the book (its prompt is built), only its part.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "hold", type = GenerationHold.class)})
    @Override
    public void setHold(GenerationHold hold) {
        setFrozen(hold != null && hold.isWhole());
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "frozen", type = boolean.class)})
    @Override
    public void setFrozen(boolean frozen) {

    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "manuscript", type = Manuscript.class)},
            locals = {@APILocals(name = "models", type = List.class),
                    @APILocals(name = "protocols", type = List.class),
                    @APILocals(name = "e", type = Exception.class)})
    @Override
    public void load(Manuscript manuscript) {
        if (manuscript == null) {
            return;
        }
        loading = true;
        try {
            List<AI> models = aiService.findAllForUser();
            aiCombo.setItems(models);

            List<Protocol> protocols = protocolService.findAllForUser();
            protocolCombo.setItems(protocols);

            nameField.setValue(StringUtils.defaultString(manuscript.getName()));
            publishedCheckbox.setValue(manuscript.isPublished());
            showImagesCheckbox.setValue(manuscript.isShowImagesToReaders());
            extendedApiOnlyCheckbox.setValue(manuscript.isExtendedApiOnly());
            descriptionField.setValue(StringUtils.defaultString(manuscript.getDescription()));
            languageCombo.load(manuscript.getOwnLanguage(), manuscript.getFolder());
            historyLimitField.load(manuscript.getHistoryMaxVersions(), manuscriptService.resolveInheritedHistoryLimit(manuscript.getFolder()));
            aiCombo.setValue(manuscript.getAi());
            shownAi = aiCombo.getValue();
            protocolCombo.setValue(manuscript.getProtocol());
            tags.setForEntity(manuscript);

            updateSyntheticFields(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        } finally {
            loading = false;
        }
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
        authorshipField.reset();
        updateSyntheticFields(parent.getManuscript());
    }
}