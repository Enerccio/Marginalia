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
        List<PanelCard> now = new ArrayList<>();
        for (int i = 0; i < panels.size(); i++) {
            ComicPanel panel = panels.get(i);
            int number = i + 1;
            now.add(cards.stream().filter(card -> card.isOf(panel, number)).findFirst().orElseGet(() -> new PanelCard(window, panel, number)));
        }
        cards.stream().filter(card -> !now.contains(card)).forEach(this::remove);
        now.stream().filter(card -> !cards.contains(card)).forEach(this::add);
        cards.clear();
        cards.addAll(now);
        for (int i = 0; i < panels.size(); i++) {
            cards.get(i).show(panels.get(i));
        }
    }
}
