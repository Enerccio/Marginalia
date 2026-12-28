package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.AIService;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.ProtocolService;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.UIUpdateThrottle;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.ModelProtocolPicker;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.ShortVersionService;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.vaadin.flow.component.ModalityMode;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.function.Consumer;

/**
 * Lets a model write the short version of a lore entry: the text streams into a field where it can be changed, and only
 * <b>Use this text</b> hands it over. Closing the dialog stops the model.
 */
@Configurable
public class ShortVersionDialog extends Dialog {

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private ShortVersionService shortVersionService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    private final LorebookEntry entry;
    private final Consumer<String> onUse;

    private ModelProtocolPicker modelPicker;
    private TextArea result;
    private Button write;
    private Button use;
    private CancellationToken token;
    private boolean writing;

    /**
     * @param onUse gets the text when the author uses it
     */
    public ShortVersionDialog(LorebookEntry entry, Consumer<String> onUse) {
        this.entry = entry;
        this.onUse = onUse;
    }

    public ShortVersionDialog create() {
        setHeaderTitle(loc.getValue(M_L.LABEL_SHORT_VERSION) + ": " + StringUtils.defaultString(entry.getName()));
        setWidth("700px");
        setMaxWidth("96%");
        setModality(ModalityMode.STRICT);
        setCloseOnEsc(false);
        setCloseOnOutsideClick(false);
        UIUtils.fitPhone(this, true);

        Span hint = new Span(loc.getValue(M_L.HELP_SHORT_VERSION));
        hint.addClassName(CssStyles.HINT_TEXT);

        modelPicker = new ModelProtocolPicker();
        try {
            UserSetting settings = settingService.getOrCreate(UserSetting.class);
            AI ai = settings.getDefaultModel() == null ? null : aiService.find(settings.getDefaultModel());
            Protocol protocol = settings.getDefaultProtocol() == null ? null : protocolService.find(settings.getDefaultProtocol());
            modelPicker.setSelection(ai == null || ai.isDeleted() ? null : ai, protocol == null || protocol.isDeleted() ? null : protocol);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        modelPicker.addSelectionListener(this::updateButtons);

        result = new TextArea(loc.getValue(M_L.LABEL_SHORT_VERSION));
        result.setWidthFull();
        result.setMinRows(4);
        result.setMaxRows(14);
        result.setValue(StringUtils.defaultString(entry.getShortVersion()));
        result.addValueChangeListener(event -> updateButtons());

        write = new Button("", event -> writeOrStop());
        use = new Button(loc.getValue(M_L.LABEL_JSON_APPLY_TEXT), event -> use());
        use.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        VerticalLayout content = new VerticalLayout(hint, modelPicker, write, result);
        content.setPadding(false);
        add(content);
        getFooter().add(new Button(loc.getValue(L.LABEL_CLOSE), event -> close()), use);

        DialogFocus.onOpen(this, result);
        DialogShortcuts.submitWith(use, result);
        addOpenedChangeListener(event -> {
            if (!event.isOpened()) {
                stop();
            }
        });
        updateButtons();
        return this;
    }

    private void updateButtons() {
        write.setText(loc.getValue(writing ? L.LABEL_STOP : M_L.LABEL_WRITE_WITH_MODEL));
        write.setEnabled(writing || modelPicker.getAi() != null);
        modelPicker.setEnabled(!writing);
        result.setReadOnly(writing);
        use.setEnabled(!writing && StringUtils.isNotBlank(result.getValue()));
    }

    void writeOrStop() {
        if (writing) {
            stop();
            return;
        }
        UI ui = UI.getCurrent();
        UIUpdateThrottle shown = new UIUpdateThrottle(ui);
        String before = result.getValue();
        writing = true;
        updateButtons();
        try {
            token = shortVersionService.write(entry, modelPicker.getAi(), modelPicker.getProtocol(), new ShortVersionService.Callback() {
                @Override
                public void onProgress(String text) {
                    shown.update(() -> result.setValue(text));
                }

                @Override
                public void onFinished(String text) {
                    end(StringUtils.defaultIfBlank(text, before), null);
                }

                @Override
                public void onError(Throwable error) {
                    end(before, error);
                }

                private void end(String text, Throwable error) {
                    ui.access(() -> {
                        shown.flush();
                        result.setValue(text);
                        writing = false;
                        updateButtons();
                        if (error != null) {
                            UIUtils.inferenceError(loc, error);
                        }
                        UIPushGuard.push(ui);
                    });
                }
            });
            if (token == null) {
                writing = false;
                Notification.warning(loc.getValue(M_L.MSG_SHORT_VERSION_NO_CONTENT));
            }
        } catch (Exception e) {
            writing = false;
            UIUtils.inferenceError(loc, e);
        }
        updateButtons();
    }

    private void stop() {
        if (token != null && !token.isCancelled()) {
            token.cancel();
        }
    }

    void use() {
        String text = result.getValue();
        close();
        onUse.accept(text.strip());
    }

    // for the tests

    TextArea getResult() {
        return result;
    }

    ModelProtocolPicker getModelPicker() {
        return modelPicker;
    }
}
