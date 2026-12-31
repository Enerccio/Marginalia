package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.ScriptPages;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicPage;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSection;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** Takes pages of the scripts over: a page that is drawn keeps the script it was added with. */
class AddPagesDialog extends Dialog {

    private record Item(int section, int number, ScriptPages.ScriptPage page) {
    }

    private final ComicDialog window;
    private final CheckboxGroup<Item> pages = new CheckboxGroup<>();
    private final Span empty = new Span(T.localized(NO_PAGES_IN_THE_SCRIPTS));

    AddPagesDialog(ComicDialog window) {
        this.window = window;
        setHeaderTitle(T.localized(ADD_PAGES));
        setWidth("36em");
        setMaxWidth("96vw");
        empty.addClassName(MangaStyles.EMPTY);
        pages.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
        pages.setItemLabelGenerator(item -> T.localized(PAGE_OF_SECTION).formatted(item.page().title(), item.section(), item.page().panels()));
        Checkbox translated = new Checkbox(T.localized(TAKE_THE_TRANSLATIONS));
        translated.setVisible(window.manga().getSections().stream().anyMatch(section -> StringUtils.isNotBlank(section.getTranslation())));
        translated.addValueChangeListener(e -> fill(e.getValue()));
        fill(false);
        VerticalLayout content = new VerticalLayout(translated, empty, pages);
        content.setPadding(false);
        add(content);
        Button add = new Button(T.localized(ADD_PAGES), e -> {
            addPages();
            close();
        });
        add.setThemeName("primary");
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), add);
    }

    private void fill(boolean translated) {
        List<Item> items = new ArrayList<>();
        List<MangaSection> sections = window.manga().getSections();
        for (int i = 0; i < sections.size(); i++) {
            String translation = sections.get(i).getTranslation();
            List<ScriptPages.ScriptPage> found = ScriptPages.split(translated && StringUtils.isNotBlank(translation) ? translation : sections.get(i).getScript());
            for (int n = 0; n < found.size(); n++) {
                items.add(new Item(i + 1, n, found.get(n)));
            }
        }
        pages.setItems(items);
        // the ones that are not there yet
        List<String> there = window.data().pagesOf(window.manga().getId()).stream().map(page -> page.script).toList();
        pages.setValue(items.stream().filter(item -> !there.contains(item.page().text())).collect(Collectors.toCollection(LinkedHashSet::new)));
        empty.setVisible(items.isEmpty());
    }

    private void addPages() {
        List<ComicPage> added = pages.getListDataView().getItems().filter(pages.getValue()::contains).map(item -> {
            ComicPage page = new ComicPage();
            page.manga = window.manga().getId();
            page.title = item.page().title();
            page.script = item.page().text();
            return page;
        }).toList();
        if (!added.isEmpty() && window.change(data -> data.pages.addAll(added))) {
            window.openPage(added.getFirst().id);
            window.refresh();
        }
    }
}
