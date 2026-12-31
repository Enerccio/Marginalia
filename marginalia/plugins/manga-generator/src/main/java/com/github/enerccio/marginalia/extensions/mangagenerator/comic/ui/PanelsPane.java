package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import java.util.ArrayList;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** The panels of the open page, one card each. The cards stay while the panels are the same, so nothing the author types is lost while the work goes on. */
class PanelsPane extends VerticalLayout {

    private final ComicDialog window;
    private final Span empty = new Span(T.localized(THE_PAGE_IS_NOT_PLANNED));
    private final List<PanelCard> cards = new ArrayList<>();
    private String shown;

    PanelsPane(ComicDialog window) {
        this.window = window;
        setSizeFull();
        addClassName(MangaStyles.PANE);
        empty.addClassName(MangaStyles.EMPTY);
        add(empty);
    }

    void refresh() {
        ComicPage page = window.page();
        List<ComicPanel> panels = page == null ? List.of() : page.panels;
        empty.setVisible(panels.isEmpty());
        String now = (page == null ? "" : page.id) + panels.stream().map(panel -> panel.id + panel.texts.size()).toList();
        if (!now.equals(shown)) {
            shown = now;
            cards.forEach(this::remove);
            cards.clear();
            for (int i = 0; i < panels.size(); i++) {
                PanelCard card = new PanelCard(window, panels.get(i), i + 1);
                cards.add(card);
                add(card);
            }
        }
        for (int i = 0; i < panels.size(); i++) {
            cards.get(i).show(panels.get(i));
        }
    }

    /** The cards are built again: the places or the characters they offer are others now. */
    void rebuild() {
        shown = null;
        refresh();
    }
}
