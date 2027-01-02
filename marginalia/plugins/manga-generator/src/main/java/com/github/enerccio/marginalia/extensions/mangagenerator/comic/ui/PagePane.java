package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PageLayout;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.google.gson.Gson;
import com.vaadin.flow.component.dependency.Uses;
import com.vaadin.flow.dom.DomEvent;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * The page as it is printed: the panels in their frames with the bubbles, drawn in the browser on a canvas (the pictures and the fonts are there). The bubbles
 * and the mouths they point to are moved with the mouse.
 */
class PagePane extends VerticalLayout {

    private static final String MOVED = "comic-moved";

    /** What the browser draws. */
    private record Page(String name, int width, int height, List<Frame> frames) {
    }

    private record Frame(String panel, String picture, int x, int y, int w, int h, List<Text> texts) {
    }

    private record Text(String kind, String text, int x, int y, Integer mx, Integer my) {
    }

    private final ComicDialog window;
    private final Gson gson = new Gson();
    private final Span empty = new Span(T.localized(THE_PAGE_IS_NOT_PLANNED));
    private final Span error = new Span();
    private final Span help = new Span(T.localized(MOVE_THE_BUBBLES));
    private final Select<String> layout = new Select<>();
    private final Div view = new Div();
    private final Element canvas = new Element("canvas");
    private final Div pictures = new Div();
    private final Div downloads = new Div();
    private String shown;
    private List<String> shownOptions;

    PagePane(ComicDialog window) {
        this.window = window;
        setSizeFull();
        addClassName(MangaStyles.PANE);
        empty.addClassName(MangaStyles.EMPTY);
        error.addClassName(MangaStyles.MARK);
        help.addClassName(CssStyles.HINT_TEXT);
        layout.setLabel(T.localized(LAYOUT_OF_THE_PAGE));
        layout.setHelperText(T.localized(LAYOUT_OF_THE_PAGE_HELP));
        layout.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                window.changePage(page -> page.layout = e.getValue());
                refresh();
            }
        });
        pictures.addClassName(MangaStyles.HIDDEN);
        downloads.addClassName(MangaStyles.HIDDEN);
        view.addClassName(MangaStyles.PAGE);
        view.setWidthFull();
        view.getElement().appendChild(canvas);
        view.getElement().addEventListener(MOVED, this::moved).addEventData("event.detail.panel").addEventData("event.detail.index").addEventData("event.detail.x")
                .addEventData("event.detail.y").addEventData("event.detail.mx").addEventData("event.detail.my");
        add(empty, error, layout, help, view, pictures, downloads);
    }

    void refresh() {
        ComicPage page = window.page();
        boolean planned = page != null && !page.panels.isEmpty();
        empty.setVisible(!planned);
        empty.setText(T.localized(page == null ? NO_PAGES_YET : THE_PAGE_IS_NOT_PLANNED));
        error.setText(page == null || page.error == null ? "" : page.error);
        error.setVisible(page != null && page.error != null);
        layout.setVisible(planned);
        help.setVisible(planned && page.panels.stream().anyMatch(panel -> !panel.texts.isEmpty()));
        view.setVisible(planned);
        if (!planned) {
            shown = null;
            return;
        }
        List<String> options = PageLayout.options(page.panels.size());
        if (!options.equals(shownOptions)) {
            shownOptions = options;
            layout.setItems(options);
        }
        layout.setValue(PageLayout.fitting(page.layout, page.panels.size()));
        Page spec = spec(page);
        String json = gson.toJson(spec);
        if (json.equals(shown)) {
            return;
        }
        shown = json;
        load(pictures, List.of(spec));
        view.getElement().executeJs(ComicCanvas.SHOW, view.getElement(), pictures.getElement(), json);
    }

    /** Draws the pages at full size and gives them to the browser as PNG files. */
    void download(List<ComicPage> pages) {
        List<Page> specs = pages.stream().map(this::spec).toList();
        load(downloads, specs);
        getElement().executeJs(ComicCanvas.DOWNLOAD, downloads.getElement(), gson.toJson(specs));
    }

    /** The pictures are loaded by elements of the page: only these have addresses that the session of the user may read. */
    private static void load(Div into, List<Page> pages) {
        List<String> wanted = pages.stream().flatMap(page -> page.frames().stream()).map(Frame::picture).filter(Objects::nonNull).distinct().toList();
        HashSet<String> there = new HashSet<>();
        into.getChildren().toList().forEach(child -> {
            String uuid = child.getElement().getAttribute("data-uuid");
            if (wanted.contains(uuid)) {
                there.add(uuid);
            } else {
                into.remove(child);
            }
        });
        for (String uuid : wanted) {
            if (there.add(uuid)) {
                Image image = new Image();
                image.getElement().setAttribute("data-uuid", uuid);
                image.getElement().setAttribute("src", new ResourceStreamHandler(uuid));
                into.add(image);
            }
        }
    }

    private Page spec(ComicPage page) {
        ComicSettings settings = window.service().settings();
        boolean rightToLeft = window.data().rightToLeft;
        PageLayout.Placed placed = PageLayout.place(PageLayout.fitting(page.layout, page.panels.size()), (double) settings.wideHeight / settings.wideWidth,
                (double) settings.halfHeight / settings.halfWidth, rightToLeft);
        List<Frame> frames = new ArrayList<>();
        for (int i = 0; i < page.panels.size(); i++) {
            ComicPanel panel = page.panels.get(i);
            PageLayout.Box box = placed.boxes().get(i);
            List<Text> texts = new ArrayList<>();
            for (int n = 0; n < panel.texts.size(); n++) {
                PanelText text = panel.texts.get(n);
                // not placed yet: at the top, in reading order
                int side = n % 2 == 0 == rightToLeft ? 720 : 280;
                texts.add(new Text(text.kind.name(), text.text, text.x == null ? side : text.x, text.y == null ? Math.min(900, 120 + n * 160) : text.y, text.mouthX,
                        text.mouthY));
            }
            frames.add(new Frame(panel.id, panel.picture, box.x(), box.y(), box.width(), box.height(), texts));
        }
        return new Page(page.title, PageLayout.PAGE_WIDTH, placed.height(), frames);
    }

    private void moved(DomEvent event) {
        String panelId = event.getEventData().get("event.detail.panel").asString();
        int index = event.getEventData().get("event.detail.index").asInt();
        int x = event.getEventData().get("event.detail.x").asInt();
        int y = event.getEventData().get("event.detail.y").asInt();
        int mouthX = event.getEventData().get("event.detail.mx").asInt();
        int mouthY = event.getEventData().get("event.detail.my").asInt();
        window.changePanel(panelId, panel -> {
            if (index >= 0 && index < panel.texts.size()) {
                PanelText text = panel.texts.get(index);
                text.x = Math.clamp(x, 0, 1000);
                text.y = Math.clamp(y, 0, 1000);
                text.mouthX = mouthX < 0 ? null : Math.min(mouthX, 1000);
                text.mouthY = mouthX < 0 ? null : Math.clamp(mouthY, 0, 1000);
            }
        });
        refresh();
    }
}
