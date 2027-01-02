package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.InferenceErrors;
import com.github.enerccio.llm.commons.domain.service.UsageContext;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.UIUpdateThrottle;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.DesktopNotifier;
import com.github.enerccio.llm.commons.ui.widgets.FloatingWindow;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorExtension;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicRunner;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicService;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicStore;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ImageBridge;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.Manga;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.listbox.ListBox;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.web.context.request.RequestAttributes;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * The window that draws the pages of a manga: the pages taken over from its scripts, the open one as it is printed and panel by panel, and the characters and
 * places of the book. The work runs on a thread of its own and stores every step, so the window can be folded and the work can be stopped at any time.
 */
@Configurable(preConstruction = true)
public class ComicDialog extends Dialog {

    /** The work of a run. */
    interface Work {
        void run(ComicRunner runner, AtomicBoolean stopped) throws Exception;
    }

    @Autowired
    private Localization loc;

    private final Manuscript manuscript;
    private final Manga manga;
    private final ComicService service;
    private final ComicStore store;
    /** As they were at the last refresh. */
    private List<ImageBridge.Backend> backends = List.of();
    private String panelBackend;
    /** The session of the user, for the work on another thread. */
    private final RequestAttributes requestAttributes = ThreadCopyRequestAttributes.create();
    private final FloatingWindow floating;

    private ComicData data;
    private String pageId;
    /** Stops the run; null when none is going on. */
    private AtomicBoolean stopped;
    /** What starts when the run has ended, null for nothing. */
    private Runnable next;
    private boolean binding;

    private final ListBox<String> pageList = new ListBox<>();
    /** The ids of the pages in the list with their titles. */
    private final Map<String, String> shownPages = new LinkedHashMap<>();
    private final Button up = icon(Solid.ARROW_UP, MOVE_THE_PAGE_UP, () -> movePage(-1));
    private final Button down = icon(Solid.ARROW_DOWN, MOVE_THE_PAGE_DOWN, () -> movePage(1));
    private final Button delete = icon(Solid.TRASH, DELETE_THE_PAGE, this::deletePage);
    private final Button addPages = new Button(T.localized(ADD_PAGES), Solid.PLUS.create(), e -> new AddPagesDialog(this).open());
    private final Button plan = new Button(T.localized(PLAN_THE_PAGE), Solid.LIST_CHECK.create(), e -> planPage());
    private final Button draw = new Button(T.localized(DRAW_THE_PAGE), Solid.PAINTBRUSH.create(), e -> draw(page() == null ? List.of() : List.of(page())));
    private final Button drawAll = new Button(T.localized(DRAW_ALL_PAGES), Solid.FORWARD.create(), e -> draw(allPages()));
    private final Button download = new Button(T.localized(DOWNLOAD_THE_PAGE), Solid.DOWNLOAD.create(), e -> download(page() == null ? List.of() : List.of(page())));
    private final Button downloadAll = new Button(T.localized(DOWNLOAD_ALL_PAGES), Solid.DOWNLOAD.create(), e -> download(allPages()));
    private final Button stop = new Button(T.localized(STOP), Solid.STOP.create(), e -> stop());
    private final Span status = new Span();
    private final Span hint = new Span();
    private final PagePane pagePane;
    private final PanelsPane panelsPane;
    /** The open log, null when there is none. */
    private LogDialog log;
    private final CastPane castPane;

    public ComicDialog(Manuscript manuscript, Manga manga, ComicService service) {
        this.manuscript = manuscript;
        this.manga = manga;
        this.service = service;
        this.store = service.store(manuscript);
        setHeaderTitle(T.localized(PAGES_OF).formatted(manga.getTitle()));
        setWidth("96vw");
        setHeight("94vh");
        setMaxWidth("96vw");
        setCloseOnOutsideClick(false);
        // Esc would fold a running window by accident
        setCloseOnEsc(false);
        floating = new FloatingWindow(this, "manga-pages", () -> T.localized(PAGES_OF).formatted(manga.getTitle()) + " \u00b7 " + manuscript.getName(), this::stop)
                .container(manuscript);
        try {
            data = store.load();
        } catch (Exception e) {
            failed(e);
            data = new ComicData();
        }
        pagePane = new PagePane(this);
        panelsPane = new PanelsPane(this);
        castPane = new CastPane(this);
        build();
        refresh();
    }

    private void build() {
        addPages.setThemeName("primary small");
        draw.setThemeName("primary");
        plan.setTooltipText(T.localized(PLAN_THE_PAGE_HELP));
        draw.setTooltipText(T.localized(DRAW_THE_PAGE_HELP));
        stop.addThemeName("error");
        Button settings = new Button(T.localized(DRAWING_SETTINGS), Solid.GEAR.create(), e -> new ComicSettingsDialog(this).open());
        HorizontalLayout top = new HorizontalLayout(plan, draw, drawAll, download, downloadAll, settings, stop, status);
        top.setWidthFull();
        top.setWrap(true);
        top.setPadding(true);
        top.setAlignItems(FlexComponent.Alignment.CENTER);
        hint.addClassName(CssStyles.HINT_TEXT);
        VerticalLayout head = new VerticalLayout(top, hint);
        head.setPadding(false);
        head.setSpacing(false);
        head.addClassName(MangaStyles.BAR);

        pageList.setWidthFull();
        pageList.setItemLabelGenerator(this::titleOf);
        pageList.addValueChangeListener(e -> {
            if (!binding && e.getValue() != null) {
                pageId = e.getValue();
                refresh();
            }
        });
        HorizontalLayout buttons = new HorizontalLayout(addPages, up, down, delete);
        buttons.setSpacing(false);
        VerticalLayout left = new VerticalLayout(buttons, pageList);
        left.setWidth("17em");
        left.setHeightFull();
        left.setFlexShrink(0);
        left.addClassName(MangaStyles.PANE);

        TabSheet tabs = new TabSheet();
        tabs.add(T.localized(PAGE), pagePane);
        tabs.add(T.localized(PANELS), panelsPane);
        tabs.add(T.localized(CHARACTERS_AND_LOOK), castPane);
        tabs.setSizeFull();
        tabs.addClassName(CssStyles.MIN_HEIGHT_0);

        HorizontalLayout body = new HorizontalLayout(left, tabs);
        body.setSizeFull();
        body.setSpacing(false);
        body.expand(tabs);
        body.addClassName(CssStyles.MIN_HEIGHT_0);
        VerticalLayout content = new VerticalLayout(head, body);
        content.setSizeFull();
        content.setPadding(false);
        content.setSpacing(false);
        content.addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_HIDDEN);
        content.expand(body);
        add(content);
        getFooter().add(new Button(T.localized(CLOSE), e -> close()));
    }

    static Button icon(Solid icon, String tooltip, Runnable action) {
        Button button = new Button(icon.create(), e -> action.run());
        button.setThemeName("tertiary icon small");
        button.setTooltipText(T.localized(tooltip));
        button.setAriaLabel(T.localized(tooltip));
        return button;
    }

    /** A picture of the book; null shows nothing. A click opens it large. */
    static Image picture(String uuid, String label) {
        Image image = new Image();
        image.setAlt(label);
        image.addClassName(MangaStyles.PICTURE);
        show(image, uuid);
        image.addClickListener(e -> {
            String src = image.getElement().getAttribute("data-uuid");
            if (src != null) {
                Image large = new Image();
                large.setAlt(label);
                large.addClassName(MangaStyles.LARGE);
                large.getElement().setAttribute("src", new ResourceStreamHandler(src));
                Dialog dialog = new Dialog(large);
                dialog.getFooter().add(new Button(T.localized(CLOSE), c -> dialog.close()));
                dialog.open();
            }
        });
        return image;
    }

    static void show(Image image, String uuid) {
        if (uuid == null) {
            image.getElement().removeAttribute("src");
            image.getElement().removeAttribute("data-uuid");
        } else if (!uuid.equals(image.getElement().getAttribute("data-uuid"))) {
            image.getElement().setAttribute("src", new ResourceStreamHandler(uuid));
            image.getElement().setAttribute("data-uuid", uuid);
        }
        image.setVisible(uuid != null);
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        if (!floating.isMinimised()) {
            stop();
        }
    }

    // --- what the panes work with ---

    Manuscript book() {
        return manuscript;
    }

    Manga manga() {
        return manga;
    }

    ComicService service() {
        return service;
    }

    ComicStore store() {
        return store;
    }

    ComicData data() {
        return data;
    }

    private String titleOf(String id) {
        ComicPage page = data.page(id);
        return page == null ? "" : page.title + (page.panels.isEmpty() ? "" : " \u00b7 " + page.panels.stream().filter(panel -> panel.good).count() + "/"
                + page.panels.size());
    }

    private List<ComicPage> allPages() {
        return data.pagesOf(manga.getId());
    }

    /** The open page, null when there is none. */
    ComicPage page() {
        return pageId == null ? null : data.page(pageId);
    }

    void openPage(String id) {
        pageId = id;
    }

    boolean busy() {
        return stopped != null;
    }

    /** Changes the stored pages and keeps the result; a failure is shown. */
    boolean change(Consumer<ComicData> change) {
        try {
            store.update(change);
            data = store.load();
            return true;
        } catch (Exception e) {
            failed(e);
            return false;
        }
    }

    boolean changePage(Consumer<ComicPage> change) {
        String id = pageId;
        return change(d -> {
            ComicPage page = d.page(id);
            if (page != null) {
                change.accept(page);
            }
        });
    }

    boolean changePanel(String id, Consumer<ComicPanel> change) {
        return change(d -> {
            ComicPanel panel = d.panel(id);
            if (panel != null) {
                change.accept(panel);
            }
        });
    }

    void failed(Throwable e) {
        MangaGeneratorLog.get().warn("{}", e.getMessage(), e);
        if (e instanceof IllegalStateException || e instanceof IllegalArgumentException) {
            Notification.error(e.getMessage() == null ? e.toString() : e.getMessage());
        } else {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Whether the backend of the panel can draw a part of a picture again. */
    boolean drawsParts(ComicPanel panel) {
        ImageBridge.Backend own = backends.stream().filter(backend -> backend.id().equals(panel.backend)).findFirst().orElse(panelBackend());
        return own != null && own.mask();
    }

    /** Whether a sheet can be corrected, and a part of it: that is done by the backend of the panels. */
    boolean correctsSheets(boolean aPart) {
        ImageBridge.Backend own = panelBackend();
        return own != null && own.references() > 0 && (!aPart || own.mask());
    }

    /** The backends that can draw a panel. */
    List<ImageBridge.Backend> backends() {
        return backends;
    }

    /** The one of the settings, null when it is not there. */
    ImageBridge.Backend panelBackend() {
        return backends.stream().filter(backend -> backend.id().equals(panelBackend)).findFirst().orElse(null);
    }

    void showLog(String label, LogDialog.Subject subject) {
        LogDialog opened = new LogDialog(this, label, subject);
        log = opened;
        opened.addOpenedChangeListener(e -> {
            if (!e.isOpened() && log == opened) {
                log = null;
            }
        });
        opened.open();
    }

    /** Shows the pages as they are stored. Nothing is built again that is there already: only what is another now changes. */
    void refresh() {
        try {
            panelBackend = service.settings().panelBackend;
            backends = service.images().backends();
        } catch (Exception e) {
            MangaGeneratorLog.get().warn("The image backends could not be read: {}", e.getMessage(), e);
        }
        List<ComicPage> pages = allPages();
        binding = true;
        try {
            if (pages.stream().noneMatch(page -> page.id.equals(pageId))) {
                pageId = pages.isEmpty() ? null : pages.getFirst().id;
            }
            List<String> ids = pages.stream().map(page -> page.id).toList();
            if (!ids.equals(List.copyOf(shownPages.keySet()))) {
                pageList.setItems(ids);
            } else {
                ids.stream().filter(id -> !titleOf(id).equals(shownPages.get(id))).forEach(id -> pageList.getListDataView().refreshItem(id));
            }
            shownPages.clear();
            ids.forEach(id -> shownPages.put(id, titleOf(id)));
            pageList.setValue(pageId);
        } finally {
            binding = false;
        }
        pagePane.refresh();
        panelsPane.refresh();
        castPane.refresh();
        refreshState();
    }

    void refreshState() {
        boolean busy = busy();
        List<ComicPage> pages = allPages();
        ComicPage page = page();
        int index = pages.indexOf(page);
        stop.setVisible(busy);
        plan.setEnabled(!busy && page != null);
        draw.setEnabled(!busy && page != null);
        drawAll.setEnabled(!busy && !pages.isEmpty());
        download.setEnabled(hasPictures(page));
        downloadAll.setEnabled(pages.stream().anyMatch(ComicDialog::hasPictures));
        up.setEnabled(!busy && index > 0);
        down.setEnabled(!busy && index >= 0 && index < pages.size() - 1);
        delete.setEnabled(!busy && index >= 0);
        castPane.setBusy(busy);
        if (log != null) {
            log.refresh();
        }
        if (!busy) {
            status.setText(summary(page));
        }
        refreshHint();
        floating.setRunning(busy);
    }

    private static boolean hasPictures(ComicPage page) {
        return page != null && page.panels.stream().anyMatch(panel -> panel.picture != null);
    }

    private static String summary(ComicPage page) {
        if (page == null || page.panels.isEmpty()) {
            return "";
        }
        long good = page.panels.stream().filter(panel -> panel.good).count();
        long bad = page.panels.stream().filter(ComicPanel::isBad).count();
        return T.localized(PANELS_GOOD_AND_BAD).formatted(good, page.panels.size(), bad);
    }

    /** What is missing for drawing: the backends, or a model that can look at the pictures. */
    private void refreshHint() {
        String text = "";
        try {
            ComicSettings settings = service.settings();
            List<ImageBridge.Backend> backends = service.images().backends();
            AI checker = service.checkAi(settings, manuscript);
            if (backends.isEmpty()) {
                text = T.localized(THE_IMAGE_GENERATOR_IS_NEEDED);
            } else if (backends.stream().noneMatch(backend -> backend.id().equals(settings.panelBackend))) {
                text = T.localized(CHOOSE_THE_IMAGE_BACKENDS);
            } else if (settings.check && checker != null && !checker.isMultimodal()) {
                text = T.localized(THE_MODEL_CANT_SEE_PICTURES).formatted(checker.getName());
            }
        } catch (Exception e) {
            failed(e);
        }
        hint.setText(text);
        hint.setVisible(!text.isEmpty());
    }

    // --- the pages ---

    private void movePage(int step) {
        String id = pageId;
        change(d -> {
            List<ComicPage> pages = d.pagesOf(manga.getId());
            ComicPage page = d.page(id);
            int target = pages.indexOf(page) + step;
            if (page != null && target >= 0 && target < pages.size()) {
                // between them may be pages of another manga
                int other = d.pages.indexOf(pages.get(target));
                d.pages.remove(page);
                d.pages.add(other, page);
            }
        });
        refresh();
    }

    private void deletePage() {
        String id = pageId;
        ConfirmDialog.show(T.localized(DELETE_THE_PAGE_QUESTION), () -> {
            change(d -> d.pages.removeIf(page -> page.id.equals(id)));
            refresh();
        });
    }

    // --- the work ---

    private void planPage() {
        ComicPage page = page();
        if (page == null) {
            return;
        }
        if (page.panels.isEmpty()) {
            startPlan(page.id);
        } else {
            ConfirmDialog.show(T.localized(PLAN_THE_PAGE_AGAIN), () -> {
                if (!busy() && change(d -> d.page(page.id).panels.clear())) {
                    startPlan(page.id);
                }
            });
        }
    }

    private void startPlan(String id) {
        start((runner, _) -> runner.plan(List.of(id)), false);
    }

    private void draw(List<ComicPage> pages) {
        if (busy() || pages.isEmpty()) {
            return;
        }
        List<String> ids = pages.stream().map(page -> page.id).toList();
        String without = without(pages);
        Runnable run = () -> start((runner, _) -> runner.make(ids), true);
        if (without.isEmpty()) {
            run.run();
        } else {
            ConfirmDialog.show(T.localized(NO_SHEETS_FOR).formatted(without), run);
        }
    }

    /** The names of the characters on the pages that have no sheet: they would look different in every panel. */
    private String without(Collection<ComicPage> pages) {
        LinkedHashSet<String> names = new LinkedHashSet<>();
        for (ComicPage page : pages) {
            if (page.panels.isEmpty()) {
                data.characters.stream().filter(character -> character.isUsable() && character.anySheet() == null && character.isIn(page.script))
                        .forEach(character -> names.add(character.name.strip()));
            }
            for (ComicPanel panel : page.panels) {
                PanelOrder.seen(data, panel).stream().filter(character -> panel.outfitOf(character).sheet == null).forEach(character -> names.add(character.name.strip()
                        + (character.outfits.size() < 2 ? "" : " (" + CastPane.outfitName(panel.outfitOf(character)) + ")")));
            }
        }
        return String.join(", ", names);
    }

    /** Does what is left to do on the open page; while something runs the panel waits in the store, the run finds it. */
    void drawOpenPage() {
        refresh();
        if (!busy() && page() != null) {
            draw(List.of(page()));
        }
    }

    /** @param tell whether the end is worth a notification of the desktop */
    void start(Work work, boolean tell) {
        if (busy()) {
            return;
        }
        UI ui = UI.getCurrent();
        AtomicBoolean stopping = new AtomicBoolean();
        stopped = stopping;
        status.setText(T.localized(STARTING));
        refreshState();
        UIUpdateThrottle shown = new UIUpdateThrottle(ui);
        ComicRunner.Progress progress = new ComicRunner.Progress() {
            @Override
            public void doing(String what) {
                shown.update("status", () -> status.setText(what));
            }

            @Override
            public void changed() {
                shown.update("pages", () -> {
                    try (InRequestScope _ = new InRequestScope(requestAttributes)) {
                        data = store.load();
                        refresh();
                    } catch (Exception e) {
                        failed(e);
                    }
                });
            }
        };
        Thread thread = new Thread(() -> {
            Exception error = null;
            try (InRequestScope _ = new InRequestScope(requestAttributes); UsageContext _ = UsageContext.open(manuscript); Runs.Binding _ = floating.bind()) {
                work.run(service.runner(manuscript, progress, stopping::get), stopping);
            } catch (Exception e) {
                error = e;
            }
            Exception failure = stopping.get() || error instanceof CancellationException ? null : error;
            ui.access(() -> {
                try (InRequestScope _ = new InRequestScope(requestAttributes)) {
                    shown.cancel();
                    stopped = null;
                    data = store.load();
                    refresh();
                    if (failure != null) {
                        MangaGeneratorLog.get().warn("The work on the pages failed: {}", failure.getMessage(), failure);
                        Notification.error(failure instanceof IllegalStateException && failure.getMessage() != null ? failure.getMessage()
                                : InferenceErrors.messageOf(loc, failure));
                    }
                    Runnable waiting = next;
                    next = null;
                    if (waiting != null) {
                        waiting.run();
                    }
                    if (tell && failure != null) {
                        new DesktopNotifier(ui).failed(MangaGeneratorExtension.NOTIFY_PAGES, false, manuscript.getName());
                    } else if (tell && !stopping.get()) {
                        new DesktopNotifier(ui).finished(MangaGeneratorExtension.NOTIFY_PAGES, false, manuscript.getName());
                    }
                } catch (Exception e) {
                    failed(e);
                }
                UIPushGuard.push(ui);
            });
        }, "manga-pages");
        thread.setDaemon(true);
        thread.start();
    }

    /** Stops a run and asks for the note the work on a picture goes on with, which begins when the run has ended. */
    void askForNote(String note, Consumer<String> go) {
        stop();
        new NoteDialog(note, text -> {
            if (busy()) {
                next = () -> go.accept(text);
            } else {
                go.accept(text);
            }
        }).open();
    }

    private void stop() {
        // also what waits for the end of the run
        next = null;
        if (stopped != null) {
            stopped.set(true);
            status.setText(T.localized(STOPPING));
        }
    }

    private void download(List<ComicPage> pages) {
        pagePane.download(pages.stream().filter(ComicDialog::hasPictures).toList());
    }
}
