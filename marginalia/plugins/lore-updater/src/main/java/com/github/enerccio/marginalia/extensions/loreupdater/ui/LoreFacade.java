package com.github.enerccio.marginalia.extensions.loreupdater.ui;

import com.github.enerccio.marginalia.extensions.loreupdater.service.MainText;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.ui.widgets.LoreSectionsBar;
import com.github.enerccio.marginalia.extensions.loreupdater.service.LoreUpdaterService;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

import static com.github.enerccio.marginalia.extensions.loreupdater.LoreUpdaterLocalization.*;

/**
 * The bar above the text of an entry in the Lore tab of a book. When the book keeps versions of the entry, the text field shows the
 * version that holds at the end of the active branch and its edits go into the book's versions ({@link #beforeSave}); the bar
 * switches to the entry's own text (which all books use) and back. For another entry it offers to keep versions of it.
 */
@Configurable
public class LoreFacade extends HorizontalLayout {

    private static final String BOOK_KEY = LoreUpdaterService.SOURCE + ".book";
    /** The uuids of the entries whose own text the view edits (the user switched the facade off for them). */
    private static final String OWN_TEXT_KEY = LoreUpdaterService.SOURCE + ".ownText";

    @Autowired
    private Localization loc;

    private final LoreUpdaterService service;
    private final VerticalLayout lorebookView;
    private final Supplier<Manuscript> book;
    private final LorebookEntry entry;
    private final TextArea payload;
    private final Lorebook lorebook;
    private final LoreSectionsBar sections;

    /**
     * @param sections the section tabs above the field (null when the view has none): the versions follow the main section, so
     *                 the bar works only while that one is open and hides for the others
     */
    public LoreFacade(LoreUpdaterService service, VerticalLayout lorebookView, Supplier<Manuscript> book, LorebookEntry entry,
                      TextArea payload, Lorebook lorebook, LoreSectionsBar sections) {
        this.service = service;
        this.lorebookView = lorebookView;
        this.book = book;
        this.entry = entry;
        this.payload = payload;
        this.lorebook = lorebook;
        this.sections = sections;
        setWidthFull();
        setAlignItems(FlexComponent.Alignment.CENTER);
        addClassName(CssStyles.FLEX_WRAP);
        if (sections != null) {
            // the view has put the text of the opened section into the field already
            sections.addSelectListener(_ -> show());
        }
        show();
    }

    /** Whether the field shows the main section (the one the versions follow). */
    private boolean mainOpen() {
        return sections == null || Objects.equals(sections.getSelected(), sections.getFirstName());
    }

    /** The view of the Lore tab of a book: its entries show the book's versions. */
    public static void attach(VerticalLayout lorebookView, Supplier<Manuscript> book) {
        ComponentUtil.setData(lorebookView, BOOK_KEY, book);
    }

    @SuppressWarnings("unchecked")
    public static Supplier<Manuscript> bookOf(VerticalLayout lorebookView) {
        Object book = ComponentUtil.getData(lorebookView, BOOK_KEY);
        return book instanceof Supplier<?> supplier ? (Supplier<Manuscript>) supplier : null;
    }

    @SuppressWarnings("unchecked")
    private static Set<String> ownText(VerticalLayout lorebookView) {
        Object set = ComponentUtil.getData(lorebookView, OWN_TEXT_KEY);
        if (set == null) {
            set = Collections.synchronizedSet(new HashSet<String>());
            ComponentUtil.setData(lorebookView, OWN_TEXT_KEY, set);
        }
        return (Set<String>) set;
    }

    /**
     * Before the view stores an entry: when the book keeps versions of it and the text is not the entry's own any more, the text
     * goes into the book's version and the entry is stored with its own text.
     */
    public static void beforeSave(LoreUpdaterService service, VerticalLayout lorebookView, LorebookEntry entry) throws Exception {
        Supplier<Manuscript> supplier = bookOf(lorebookView);
        Manuscript book = supplier == null ? null : supplier.get();
        if (book == null || entry.getUuid() == null || ownText(lorebookView).contains(entry.getUuid())) {
            return;
        }
        LorebookEntry stored = service.entry(entry.getUuid());
        if (stored == null) {
            return;
        }
        String base = MainText.of(stored);
        String text = MainText.of(entry);
        if (Objects.equals(base, text)) {
            // another field of the entry changed (the field of the text holds the version, the entry its own text)
            return;
        }
        if (service.edit(book, entry, base, text)) {
            MainText.set(entry, MainText.of(stored));
        }
    }

    private void show() {
        removeAll();
        setVisible(mainOpen());
        if (!isVisible()) {
            return;
        }
        Manuscript manuscript = book.get();
        try {
            boolean tracked = manuscript != null && service.tracks(manuscript, entry.getUuid());
            boolean own = ownText(lorebookView).contains(entry.getUuid());
            Span note = new Span();
            note.addClassName(CssStyles.TEXT_SECONDARY);
            if (!tracked) {
                payload.setValue(MainText.of(entry));
                Button keep = new Button(T.localized(KEEP_VERSIONS_IN_THIS_BOOK), _ -> {
                    try {
                        service.track(book.get(), entry, lorebook);
                        ownText(lorebookView).remove(entry.getUuid());
                        show();
                    } catch (Exception e) {
                        UIUtils.internalServerError(loc, e);
                    }
                });
                keep.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
                keep.setTooltipText(T.localized(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK));
                add(keep);
                return;
            }
            Button toggle;
            if (own) {
                payload.setValue(MainText.of(entry));
                note.setText(T.localized(YOU_EDIT_THE_ENTRY_ITSELF));
                toggle = new Button(T.localized(EDIT_THE_BOOK_S_VERSION), _ -> {
                    ownText(lorebookView).remove(entry.getUuid());
                    show();
                });
            } else {
                payload.setValue(StringUtils.defaultString(service.shownText(manuscript, entry)));
                note.setText(T.localized(THIS_BOOK_HAS_ITS_OWN_VERSION));
                toggle = new Button(T.localized(EDIT_THE_ENTRY_ITSELF), _ -> {
                    ownText(lorebookView).add(entry.getUuid());
                    show();
                });
            }
            toggle.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
            add(note, toggle);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** The extension is unloaded: the field shows the entry's own text again and the bar goes. */
    public void detach() {
        if (mainOpen()) {
            payload.setValue(MainText.of(entry));
        }
        getParent().ifPresent(parent -> ((com.vaadin.flow.component.HasComponents) parent).remove(this));
    }
}
