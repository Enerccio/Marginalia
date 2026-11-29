package com.github.enerccio.marginalia.ui.workspace.phone.parts;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.traits.APILocals;
import com.github.enerccio.llm.commons.domain.traits.APIReturn;
import com.github.enerccio.llm.commons.domain.traits.Extendable;
import com.github.enerccio.llm.commons.domain.traits.PublicAPI;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.ui.workspace.Workspace;
import com.github.enerccio.marginalia.ui.workspace.parts.UserPart;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

/**
 * The settings tab for phones. It is the desktop {@link UserPart} (so the extension settings panels, which decorate
 * {@code UserPart.refresh} and {@code UserPart.save}, work unchanged) with a header that fits a narrow screen: the
 * buttons are stacked below the title instead of sharing its row.
 */
@Configurable
@Extendable
public class PhoneSettingsPart extends UserPart {

    @Autowired
    private Localization loc;

    public PhoneSettingsPart(Workspace workspace) {
        super(workspace);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "saveButton", type = Button.class),
                    @APILocals(name = "buttons", type = HorizontalLayout.class),
                    @APILocals(name = "titleSpan", type = Span.class),
                    @APILocals(name = "importBackupAsNewButton", type = Button.class),
                    @APILocals(name = "headerLayout", type = VerticalLayout.class)})
    @Override
    protected Component createHeader() {
        unsavedChangesSpan = createUnsavedChangesSpan();
        discardButton = createDiscardButton();
        Button saveButton = createSaveButton();

        HorizontalLayout buttons = new HorizontalLayout(discardButton, saveButton);
        buttons.setWidthFull();
        buttons.setSpacing(true);
        buttons.setFlexGrow(1, discardButton, saveButton);

        Span titleSpan = createTitle();

        // a backup file can be brought back as a new book from the phone too
        Button importBackupAsNewButton = new Button(loc.getValue(M_L.LABEL_IMPORT_BACKUP_AS_NEW), event -> openImportBackupAsNewDialog());
        importBackupAsNewButton.setWidthFull();

        VerticalLayout headerLayout = new VerticalLayout(titleSpan, unsavedChangesSpan, importBackupAsNewButton, buttons);
        headerLayout.setWidthFull();
        headerLayout.setPadding(false);
        headerLayout.setSpacing(false);
        headerLayout.addClassName(CssStyles.GAP_S);
        return headerLayout;
    }

}
