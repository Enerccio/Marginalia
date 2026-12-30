package com.github.enerccio.marginalia.extensions.sidequery.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.github.enerccio.marginalia.extensions.sidequery.model.SideQueryMessage;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;

import static com.github.enerccio.marginalia.extensions.sidequery.SideQueryLocalization.*;

public class SideQueryMessageCard extends VerticalLayout {

    public interface MessageCardListener {
        void onMoveUp(SideQueryMessage message, int currentIndex);
        void onMoveDown(SideQueryMessage message, int currentIndex);
        void onToggleInclude(SideQueryMessage message);
        void onMessageEdited(SideQueryMessage message);
    }

    private final SideQueryMessage message;
    private final MessageCardListener listener;

    private int index;
    private int totalMessages;

    // View components
    private HorizontalLayout headerLayout;
    private Span senderSpan;
    private Button moveUpBtn;
    private Button moveDownBtn;
    private Button editBtn;
    private Button copyBtn;
    private Button toggleBtn;

    private Details reasoningDetails;
    private Markdown reasoningMarkdown;
    private Markdown contentMarkdown;
    private Span infoSpan;

    // Edit components
    private HorizontalLayout editHeaderLayout;
    private TextArea editArea;
    private HorizontalLayout editBtnRow;

    private boolean editing = false;

    public SideQueryMessageCard(SideQueryMessage message, int index, int totalMessages, MessageCardListener listener) {
        this.message = message;
        this.index = index;
        this.totalMessages = totalMessages;
        this.listener = listener;

        setWidthFull();
        setPadding(true);
        setSpacing(false);

        buildCardUI();
        updateCardStyle();
        updateCardData();
        updateButtonStates();
    }

    private void buildCardUI() {
        // --- View Mode Header ---
        headerLayout = new HorizontalLayout();
        headerLayout.setWidthFull();
        headerLayout.setAlignItems(Alignment.CENTER);

        senderSpan = new Span();
        senderSpan.addClassName(CssStyles.TEXT_BOLD);

        moveUpBtn = new Button(Solid.ARROW_UP.create(), e -> {
            if (listener != null) listener.onMoveUp(message, index);
        });
        moveUpBtn.setThemeName("tertiary icon small");
        moveUpBtn.setTooltipText(T.localized(MOVE_MESSAGE_UP));

        moveDownBtn = new Button(Solid.ARROW_DOWN.create(), e -> {
            if (listener != null) listener.onMoveDown(message, index);
        });
        moveDownBtn.setThemeName("tertiary icon small");
        moveDownBtn.setTooltipText(T.localized(MOVE_MESSAGE_DOWN));

        editBtn = new Button(Solid.PEN.create(), e -> setEditing(true));
        editBtn.setThemeName("tertiary icon small");
        editBtn.setTooltipText(T.localized(EDIT_MESSAGE));

        copyBtn = new Button(Solid.COPY.create(), e -> {
            UI.getCurrent().getPage().executeJs("navigator.clipboard.writeText($0)", message.getContents());
            Notification.show(T.localized(COPIED_TO_CLIPBOARD));
        });
        copyBtn.setThemeName("tertiary icon small");
        copyBtn.setTooltipText(T.localized(COPY_MESSAGE));

        toggleBtn = new Button();
        toggleBtn.setThemeName("tertiary icon small");
        toggleBtn.addClickListener(e -> {
            if (listener != null) listener.onToggleInclude(message);
        });

        headerLayout.add(senderSpan, UIUtils.voidComponent(), moveUpBtn, moveDownBtn, editBtn, copyBtn, toggleBtn);

        // --- View Mode Body ---
        reasoningMarkdown = new Markdown();
        reasoningDetails = new Details(T.localized(THINKING_PROCESS), reasoningMarkdown);
        reasoningDetails.setWidthFull();
        reasoningDetails.addClassName(MarginaliaCssStyles.REASONING_BLOCK);
        reasoningDetails.addOpenedChangeListener(e -> message.setReasoningOpened(e.isOpened()));

        contentMarkdown = new Markdown();
        contentMarkdown.setWidthFull();

        infoSpan = new Span();
        infoSpan.addClassName(CssStyles.HINT_TEXT);

        // --- Edit Mode Components ---
        editHeaderLayout = new HorizontalLayout();
        editHeaderLayout.setWidthFull();
        editHeaderLayout.setAlignItems(Alignment.CENTER);

        Span editSenderSpan = new Span(T.localized(EDITING).formatted(message.isFromUser() ? T.localized(USER) : T.localized(AI_LABEL)));
        editSenderSpan.addClassName(CssStyles.TEXT_BOLD);
        editHeaderLayout.add(editSenderSpan);

        editArea = new TextArea();
        editArea.setWidthFull();
        editArea.setMinHeight("100px");

        Button saveEditBtn = new Button(T.localized(SAVE), e -> {
            message.setContents(editArea.getValue());
            setEditing(false);
            if (listener != null) listener.onMessageEdited(message);
        });
        saveEditBtn.setThemeName("primary small");

        Button cancelEditBtn = new Button(T.localized(CANCEL), e -> setEditing(false));
        cancelEditBtn.setThemeName("tertiary small");

        editBtnRow = new HorizontalLayout(saveEditBtn, cancelEditBtn);

        // Standard layout content
        add(headerLayout, reasoningDetails, contentMarkdown, infoSpan);
    }

    private void updateCardStyle() {
        addClassName(SideQueryStyles.CARD);
        setClassName(SideQueryStyles.CARD_USER, message.isFromUser());
        setClassName(SideQueryStyles.CARD_EXCLUDED, !message.isIncluded());
    }

    private void updateCardData() {
        senderSpan.setText(message.isFromUser() ? T.localized(USER) : T.localized(AI_LABEL));

        toggleBtn.setIcon(message.isIncluded() ? Solid.EYE.create() : Solid.EYE_SLASH.create());
        toggleBtn.setTooltipText(message.isIncluded() ? T.localized(EXCLUDE_FROM_CONTEXT) : T.localized(INCLUDE_IN_CONTEXT));

        if (StringUtils.isNotBlank(message.getReasoning())) {
            reasoningMarkdown.setContent(message.getReasoning());
            reasoningDetails.setVisible(true);
            reasoningDetails.setOpened(message.isReasoningOpened());
        } else {
            reasoningDetails.setVisible(false);
        }

        contentMarkdown.setContent(message.getContents() != null ? message.getContents() : "");

        if (StringUtils.isNotBlank(message.getGenInfoText())) {
            infoSpan.setText(message.getGenInfoText());
            infoSpan.setVisible(true);
        } else {
            infoSpan.setVisible(false);
        }

        updateCardStyle();
    }

    public void updatePosition(int index, int totalMessages) {
        this.index = index;
        this.totalMessages = totalMessages;
        updateButtonStates();
    }

    private void updateButtonStates() {
        moveUpBtn.setEnabled(index > 0);
        moveDownBtn.setEnabled(index < totalMessages - 1);
    }

    public void setEditing(boolean editing) {
        this.editing = editing;
        removeAll();

        if (editing) {
            editArea.setValue(message.getContents() != null ? message.getContents() : "");
            add(editHeaderLayout, editArea, editBtnRow);
        } else {
            updateCardData();
            add(headerLayout, reasoningDetails, contentMarkdown, infoSpan);
        }
    }

    public boolean isEditing() {
        return editing;
    }

    /**
     * Directly updates content for streaming responses without full UI recreation.
     */
    public void updateContent(String contents) {
        message.setContents(contents);
        contentMarkdown.setContent(contents != null ? contents : "");
    }

    /**
     * Directly updates reasoning text for streaming responses without full UI recreation.
     */
    public void updateReasoning(String reasoning) {
        message.setReasoning(reasoning);
        if (StringUtils.isNotBlank(reasoning)) {
            reasoningMarkdown.setContent(reasoning);
            if (!reasoningDetails.isVisible()) {
                reasoningDetails.setVisible(true);
                reasoningDetails.setOpened(message.isReasoningOpened());
            }
        }
    }

    /**
     * Updates optional info text (e.g. token counts / timing info).
     */
    public void updateGenInfo(String genInfoText) {
        message.setGenInfoText(genInfoText);
        if (StringUtils.isNotBlank(genInfoText)) {
            infoSpan.setText(genInfoText);
            infoSpan.setVisible(true);
        } else {
            infoSpan.setVisible(false);
        }
    }

    /**
     * Refreshes the view from current message state.
     */
    public void refresh() {
        if (!editing) {
            updateCardData();
            updateButtonStates();
        }
    }

    public SideQueryMessage getMessage() {
        return message;
    }
}