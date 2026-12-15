package com.github.enerccio.marginalia.ui.components.pages;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.github.enerccio.marginalia.domain.service.PageService;
import com.github.enerccio.marginalia.domain.service.PageService.LinkSuggestion;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.popover.PopoverPosition;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.dom.ElementUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.UUID;

/**
 * Suggestions for a {@code [[link]]} while it is typed into the text of a page: a popover under the text area lists the
 * pages whose title has what was typed after {@code [[}, the global notes and the books whose name has it (with their
 * folders). A click (or the arrow keys and Enter) puts the choice into the text in place of what was typed: a page
 * completes the link, the global notes or a book put their prefix ({@code global:}, the book's uuid and a colon), after
 * which the pages of those notes are suggested. Escape closes the list until something else is typed.
 */
@Configurable(preConstruction = true)
public class PageLinkHelper {

    private static final int LIMIT = 8;
    private static final String OPEN = "[[";
    private static final String CLOSE = "]]";

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private PageService pageService;

    private final TextArea textArea;
    private final String namespace;
    private final String id = "page-links-" + UUID.randomUUID();
    private final Popover popover;
    private final Div list = new Div();

    /**
     * @param textArea  the text of the page
     * @param namespace the namespace of the page (its {@code [[Title]]} links name pages of it)
     */
    public PageLinkHelper(TextArea textArea, String namespace) {
        this.textArea = textArea;
        this.namespace = namespace;
        list.addClassName(MarginaliaCssStyles.PAGES_LINK_OPTIONS);
        popover = new Popover(list);
        popover.setTarget(textArea);
        popover.setPosition(PopoverPosition.BOTTOM_START);
        popover.setOpenOnClick(false);
        popover.setOpenOnFocus(false);
        popover.setOpenOnHover(false);
        popover.setAutofocus(false);
        popover.setAriaLabel(loc.getValue(M_L.LABEL_LINK_SUGGESTIONS));
        // the popover hangs on the page, not on the dialog or the drawer of the text: an open modal dialog would make the server drop
        // its clicks
        ElementUtil.setIgnoreParentInert(popover.getElement(), true);

        textArea.getElement().addEventListener(JavascriptLibrary.OPEN_TOKEN_EVENT, e -> {
                    if (e.getEventData().get("event.detail.open").asBoolean()) {
                        suggest(e.getEventData().get("event.detail.query").asString(),
                                (int) e.getEventData().get("event.detail.start").asDouble(),
                                (int) e.getEventData().get("event.detail.end").asDouble());
                    } else {
                        popover.close();
                    }
                })
                .addEventData("event.detail.open")
                .addEventData("event.detail.query")
                .addEventData("event.detail.start")
                .addEventData("event.detail.end");
        textArea.addAttachListener(_ -> JavascriptLibrary.watchOpenToken(textArea.getElement(), OPEN, CLOSE,
                "." + MarginaliaCssStyles.PAGES_LINK_OPTION + "[data-for=\"" + id + "\"]"));
        textArea.addDetachListener(_ -> popover.close());
    }

    private void suggest(String query, int start, int end) {
        List<LinkSuggestion> suggestions;
        try {
            suggestions = pageService.suggestLinks(namespace, query, LIMIT);
        } catch (Exception e) {
            popover.close();
            return;
        }
        list.removeAll();
        if (suggestions.isEmpty()) {
            popover.close();
            return;
        }
        for (LinkSuggestion suggestion : suggestions) {
            list.add(option(suggestion, start, end));
        }
        popover.open();
    }

    private Div option(LinkSuggestion suggestion, int start, int end) {
        Span label = new Span(switch (suggestion.kind()) {
            case GLOBAL -> loc.getValue(M_L.LABEL_GLOBAL_NOTES);
            default -> suggestion.label();
        });
        label.addClassName(MarginaliaCssStyles.PAGES_TITLE);
        Div text = new Div(label);
        text.addClassName(MarginaliaCssStyles.PAGES_CARD_BODY);
        if (suggestion.detail() != null) {
            Span detail = new Span(suggestion.detail());
            detail.addClassName(MarginaliaCssStyles.PAGES_NAMESPACE);
            text.add(new Div(detail));
        }
        Div option = new Div(switch (suggestion.kind()) {
            case PAGE -> Solid.FILE_LINES.create();
            case GLOBAL -> Solid.NOTE_STICKY.create();
            case BOOK -> Solid.BOOK.create();
        }, text);
        option.addClassName(MarginaliaCssStyles.PAGES_LINK_OPTION);
        option.getElement().setAttribute("data-for", id);
        option.addClickListener(_ -> {
            JavascriptLibrary.replaceTextAreaRange(textArea.getElement(), start, end, suggestion.insert(), CLOSE);
            if (suggestion.kind() == PageService.LinkKind.PAGE) {
                popover.close();
            }
        });
        return option;
    }
}
