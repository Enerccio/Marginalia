package com.github.enerccio.marginalia.ui.components;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.utils.BuildInfo;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.marginalia.ui.components.pages.PagesBrowser;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.page.Page;
import com.vaadin.flow.dom.ElementUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

/**
 * The global notes: a round button fixed in the bottom left corner of the page that opens the user's global notes
 * ({@link PagesBrowser} of the namespace {@code null}) in a drawer at the right side of the window, which the page and the
 * dialogs make room for, so it splits the window with whatever is open. The drawer starts at a fifth of the window and keeps
 * the width the user drags it to (in the browser); on a phone it slides up from the bottom instead. The button opens and
 * closes it. While a dialog is open the button and the drawer stay usable above it. The button steps aside when the panel of the
 * runs or the help assistant's button (which moves to the left while a dialog is open) would cover it.
 */
@Configurable(preConstruction = true)
public class GlobalNotesWidget extends Div {

    @Autowired
    private MarginaliaLocalization loc;

    private final Button fab;
    private final Div panel;
    private final Div handle;
    private boolean open;

    public GlobalNotesWidget() {
        addClassName(MarginaliaCssStyles.GLOBAL_NOTES_ROOT);

        fab = new Button(Solid.NOTE_STICKY.create(), _ -> toggle());
        fab.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        fab.addClassName(MarginaliaCssStyles.GLOBAL_NOTES_FAB);
        fab.setTooltipText(loc.getValue(M_L.LABEL_GLOBAL_NOTES));
        fab.setAriaLabel(loc.getValue(M_L.LABEL_GLOBAL_NOTES));

        Span title = new Span(loc.getValue(M_L.LABEL_GLOBAL_NOTES));
        title.setTitle(loc.getValue(M_L.HELP_GLOBAL_NOTES));
        Button close = new Button(Solid.XMARK.create(), _ -> toggle());
        close.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
        close.setTooltipText(loc.getValue(L.LABEL_CLOSE));
        close.setAriaLabel(loc.getValue(L.LABEL_CLOSE));
        Div header = new Div(title, close);
        header.addClassName(MarginaliaCssStyles.GLOBAL_NOTES_HEADER);

        handle = new Div();
        handle.addClassName(MarginaliaCssStyles.GLOBAL_NOTES_HANDLE);

        panel = new Div(handle, header, new PagesBrowser(null, loc.getValue(M_L.LABEL_MAIN_PAGE)));
        panel.addClassName(MarginaliaCssStyles.GLOBAL_NOTES_PANEL);

        // the button after the drawer: on a phone the drawer comes up under it, and the button closes it again
        add(panel, fab);
    }

    /** Opens the drawer when it is closed, closes it when it is open. */
    public void toggle() {
        setOpen(!open);
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
        panel.setClassName(MarginaliaCssStyles.GLOBAL_NOTES_OPEN, open);
        // the page makes room for it
        getUI().ifPresent(ui -> roomFor(ui.getPage()));
        // open, the button closes the drawer
        fab.setIcon(open ? Solid.XMARK.create() : Solid.NOTE_STICKY.create());
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        // a strict modal dialog is open: the clicks would be dropped on the server
        ElementUtil.setIgnoreParentInert(getElement(), true);
        JavascriptLibrary.keepOnTopOfDialogs(getElement());
        JavascriptLibrary.resizableSideDrawer(panel.getElement(), handle.getElement(), BuildInfo.current().setting("globalNotesWidth"));
        JavascriptLibrary.keepClearOf(getElement(), fab.getElement(), ".help-fab, ." + CssStyles.RUN_CORNER);
        roomFor(attachEvent.getUI().getPage());
    }

    /** The page and its dialogs make room for the open drawer, or take the room back. */
    private void roomFor(Page page) {
        JavascriptLibrary.setRootClass(page, MarginaliaCssStyles.GLOBAL_NOTES_OPEN, open);
        JavascriptLibrary.makeRoomInDialogs(page, open);
    }
}
