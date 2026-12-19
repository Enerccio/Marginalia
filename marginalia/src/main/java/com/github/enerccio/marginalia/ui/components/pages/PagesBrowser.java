package com.github.enerccio.marginalia.ui.components.pages;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.service.PageService;
import com.github.enerccio.marginalia.domain.service.pages.PageLinks;
import com.github.enerccio.marginalia.domain.service.pages.PageLinks.Target;
import com.github.enerccio.marginalia.domain.service.pages.PageTexts;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.marginalia.domain.service.LoreImages;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.server.streams.InMemoryUploadHandler;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Deque;
import java.util.List;
import java.util.Objects;

/**
 * The notes of a namespace as a small wiki ({@link PageService}): a page is shown read only, rendered, with its
 * {@code [[links]]} to follow (a link to a page that does not exist yet offers to write it), the pages that link to it and
 * its tags. Tabs: <b>Read</b>, <b>Edit</b> (the title, the tags, the Markdown text, whether the assistants see it),
 * <b>All pages</b> of the namespace (loaded as they are scrolled to) and <b>Search</b> (full text, all the user's pages).
 * The toolbar goes back, to the root page of the namespace, and starts a new page. A link may lead to a page of another
 * namespace, which is shown here too. The global notes drawer and the Story Notes tab of a book show one each.
 * <p>
 * Nothing is stored before <i>Save</i>; a page changed by someone else since the edit began (a command) is not overwritten
 * without asking. The browser reads its pages again when pages of its namespace are stored elsewhere.
 */
@Configurable(preConstruction = true)
public class PagesBrowser extends Div {

    private static final int SEARCH_LIMIT = 50;
    private static final int HISTORY_LIMIT = 50;
    private static final String LINK_CLICK = JavascriptLibrary.linkClickEventData(PageLinks.HREF_PREFIX);

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private PageService pageService;

    private final String namespace;
    private final String rootTitle;

    private final Tab readTab;
    private final Tab editTab;
    private final Tab allTab;
    private final Tab searchTab;
    private final Tabs tabs;
    private final Button backButton;
    private final Div body = new Div();

    /** The page shown, {@code null} while a missing page is shown ({@link #missing}). */
    private Page current;
    /** A link that leads to no page yet: the page that would be written. */
    private Target missing;
    private final Deque<Target> history = new ArrayDeque<>();

    // the edit
    private TextField titleField;
    private TextField tagsField;
    private TextArea contentField;
    private Checkbox visibleBox;
    private String editedTitle;
    private String editedTags;
    private String editedContent;
    private boolean editedVisible;
    /** When the stored page was changed as the edit began, to find out that it was changed since. */
    private Date editedModification;
    /** The images of the page in the editor: those it had, less the removed ones, and the uploads. */
    private final List<String> editedImages = new ArrayList<>();
    private List<String> savedImages = List.of();
    /** Images uploaded in this edit and not saved yet: deleted when the edit is left without saving. */
    private final Set<String> uploaded = new LinkedHashSet<>();
    private Div imageList;
    private final PageImages images = new PageImages();

    private Grid<Page> allGrid;
    private TextField searchField;
    private Div searchResults;

    private Runnable changeRegistration;
    // a tab change made by the code, not by the user
    private boolean switching;

    /**
     * @param namespace the object uuid of the pages, {@code null} for the global notes
     * @param rootTitle the title of the root page when the namespace has none yet
     */
    public PagesBrowser(String namespace, String rootTitle) {
        this.namespace = namespace;
        this.rootTitle = rootTitle;
        addClassName(MarginaliaCssStyles.PAGES_BROWSER);

        backButton = new Button(Solid.ARROW_LEFT.create(), _ -> back());
        backButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
        backButton.setTooltipText(loc.getValue(M_L.LABEL_PAGE_BACK));
        backButton.setAriaLabel(loc.getValue(M_L.LABEL_PAGE_BACK));
        backButton.setEnabled(false);
        Button home = new Button(Solid.HOME.create(), _ -> confirmLeave(this::openRoot));
        home.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
        home.setTooltipText(loc.getValue(M_L.LABEL_MAIN_PAGE));
        home.setAriaLabel(loc.getValue(M_L.LABEL_MAIN_PAGE));
        Button add = new Button(Solid.PLUS.create(), _ -> confirmLeave(() -> startNew(null)));
        add.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
        add.setTooltipText(loc.getValue(M_L.LABEL_NEW_PAGE));
        add.setAriaLabel(loc.getValue(M_L.LABEL_NEW_PAGE));

        readTab = new Tab(loc.getValue(M_L.LABEL_PAGE_READ));
        editTab = new Tab(loc.getValue(L.LABEL_EDIT));
        allTab = new Tab(loc.getValue(M_L.LABEL_ALL_PAGES));
        searchTab = new Tab(loc.getValue(M_L.LABEL_SEARCH));
        tabs = new Tabs(readTab, editTab, allTab, searchTab);
        tabs.addClassName(MarginaliaCssStyles.PAGES_TABS);
        tabs.addThemeVariants(TabsVariant.LUMO_SMALL);
        tabs.addSelectedChangeListener(e -> {
            if (switching) {
                return;
            }
            Tab from = e.getPreviousTab();
            Tab to = e.getSelectedTab();
            if (from == editTab && hasUnsavedChanges()) {
                ConfirmDialog.show(loc.getValue(M_L.MSG_DISCARD_UNSAVED_CHANGES), () -> show(to), () -> select(editTab));
            } else {
                show(to);
            }
        });

        Div toolbar = new Div(backButton, home, tabs, add);
        toolbar.addClassName(MarginaliaCssStyles.PAGES_TOOLBAR);
        body.addClassName(MarginaliaCssStyles.PAGES_BODY);
        add(toolbar, body);
        openRoot();
    }

    // --- navigation ---

    /** Opens the root page of the namespace (created when it has none). */
    public void openRoot() {
        try {
            showPage(pageService.root(namespace, rootTitle), true);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Opens the page of the namespace with the title, or offers to write it when there is none. */
    public void open(String title) {
        open(new Target(namespace, title));
    }

    /** Opens the page a link leads to, or offers to write it when there is none. */
    public void open(Target target) {
        try {
            Page page = pageService.resolve(target);
            if (page != null) {
                showPage(page, true);
            } else {
                showMissing(target, true);
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    private void showPage(Page page, boolean remember) {
        if (remember) {
            remember();
        }
        current = page;
        missing = null;
        select(readTab);
        show(readTab);
    }

    private void showMissing(Target target, boolean remember) {
        if (remember) {
            remember();
        }
        current = null;
        missing = target;
        select(readTab);
        show(readTab);
    }

    private void remember() {
        Target here = here();
        if (here != null && (history.isEmpty() || !here.equals(history.peek()))) {
            history.push(here);
            while (history.size() > HISTORY_LIMIT) {
                history.removeLast();
            }
        }
        backButton.setEnabled(!history.isEmpty());
    }

    private Target here() {
        if (current != null) {
            return new Target(current.getObjectUuid(), current.getTitle());
        }
        return missing;
    }

    private void back() {
        confirmLeave(() -> {
            if (history.isEmpty()) {
                return;
            }
            Target target = history.pop();
            backButton.setEnabled(!history.isEmpty());
            try {
                Page page = pageService.resolve(target);
                if (page != null) {
                    showPage(page, false);
                } else {
                    showMissing(target, false);
                }
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
    }

    /** Runs the move when the edit has no unsaved changes, or after the user agreed to drop them. */
    private void confirmLeave(Runnable move) {
        if (tabs.getSelectedTab() == editTab && hasUnsavedChanges()) {
            ConfirmDialog.show(loc.getValue(M_L.MSG_DISCARD_UNSAVED_CHANGES), move);
        } else {
            move.run();
        }
    }

    private void select(Tab tab) {
        switching = true;
        try {
            tabs.setSelectedTab(tab);
        } finally {
            switching = false;
        }
    }

    private void show(Tab tab) {
        // an edit that is left (or built again) without saving drops what it uploaded
        dropUploads(current);
        body.removeAll();
        if (tab == editTab) {
            body.add(buildEdit());
        } else if (tab == allTab) {
            body.add(buildAll());
        } else if (tab == searchTab) {
            body.add(buildSearch());
        } else {
            body.add(buildRead());
        }
    }

    // --- read ---

    private Component buildRead() {
        VerticalLayout layout = column();
        if (current == null && missing == null) {
            return layout;
        }
        String title = current != null ? current.getTitle() : missing.title();
        String pageNamespace = current != null ? current.getObjectUuid() : missing.namespace();
        H3 heading = new H3(title);
        heading.addClassName(MarginaliaCssStyles.PAGES_HEADING);
        layout.add(heading);
        Span where = namespaceLabel(pageNamespace);
        if (where != null) {
            layout.add(where);
        }
        if (current == null) {
            Span text = new Span(loc.getValue(M_L.MSG_PAGE_DOES_NOT_EXIST).formatted(title));
            text.addClassName(MarginaliaCssStyles.PAGES_EMPTY);
            Button create = new Button(loc.getValue(M_L.LABEL_CREATE_PAGE).formatted(title), _ -> startNew(missing));
            create.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            layout.add(text, create);
            return layout;
        }
        if (!current.getTags().isEmpty()) {
            layout.add(tags(current.getTags()));
        }
        if (current.isChangedByCommand()) {
            Span flag = new Span(loc.getValue(M_L.MSG_PAGE_CHANGED_BY_COMMAND));
            flag.addClassName(MarginaliaCssStyles.PAGES_FLAG);
            layout.add(flag);
        }
        if (current.getContent().isBlank()) {
            Span empty = new Span(loc.getValue(M_L.MSG_PAGE_EMPTY));
            empty.addClassName(MarginaliaCssStyles.PAGES_EMPTY);
            layout.add(empty);
        } else {
            Markdown markdown = new Markdown();
            markdown.setContent(images.withAddresses(PageLinks.linkify(current.getContent(), current.getObjectUuid()), markdown));
            markdown.addClassName(MarginaliaCssStyles.PAGES_CONTENT);
            markdown.setWidthFull();
            // a click on a [[link]] opens the page it leads to (or offers to write it)
            markdown.getElement().addEventListener("click", e -> followLink(e.getEventData().get(LINK_CLICK)))
                    .addEventData(LINK_CLICK);
            layout.add(markdown);
        }
        try {
            List<Page> backlinks = pageService.backlinks(current);
            if (!backlinks.isEmpty()) {
                Div linked = new Div(linksLabel(loc.getValue(M_L.LABEL_LINKED_FROM)));
                linked.addClassName(MarginaliaCssStyles.PAGES_LINKS);
                backlinks.forEach(p -> linked.add(linkButton(p, false)));
                layout.add(linked);
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        return layout;
    }

    private void followLink(Object data) {
        Target target = PageLinks.targetOfHref(data == null ? null : data.toString().replace("\"", ""));
        if (target != null) {
            open(target);
        }
    }

    /** "in <book>" or "Global notes" for a page of another namespace than this browser's, {@code null} for its own. */
    private Span namespaceLabel(String pageNamespace) {
        if (Objects.equals(pageNamespace, namespace)) {
            return null;
        }
        String name;
        try {
            name = pageNamespace == null ? loc.getValue(M_L.LABEL_GLOBAL_NOTES) : pageService.namespaceName(pageNamespace);
        } catch (Exception e) {
            name = null;
        }
        Span label = new Span(loc.getValue(M_L.LABEL_PAGE_IN).formatted(name != null ? name : pageNamespace));
        label.addClassName(MarginaliaCssStyles.PAGES_NAMESPACE);
        return label;
    }

    private Div tags(List<String> values) {
        Div tags = new Div();
        tags.addClassName(MarginaliaCssStyles.PAGES_TAGS);
        values.forEach(t -> {
            Span tag = new Span(t);
            tag.addClassName(MarginaliaCssStyles.PAGES_TAG);
            tags.add(tag);
        });
        return tags;
    }

    private static Span linksLabel(String text) {
        Span label = new Span(text);
        label.addClassName(MarginaliaCssStyles.PAGES_LINKS_LABEL);
        return label;
    }

    private Button linkButton(Page page, boolean missingPage) {
        Button button = new Button(page.getTitle(), _ -> confirmLeave(() -> showPage(page, true)));
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
        if (missingPage) {
            button.addClassName(MarginaliaCssStyles.PAGES_MISSING);
        }
        return button;
    }

    // --- edit ---

    /** Opens the edit of a new page (of the link's namespace and title, or of this namespace without a title). */
    private void startNew(Target target) {
        remember();
        current = null;
        missing = target != null ? target : new Target(namespace, "");
        select(editTab);
        show(editTab);
    }

    private Component buildEdit() {
        VerticalLayout layout = column();
        Page page = current;
        editedTitle = page != null ? page.getTitle() : missing != null ? missing.title() : "";
        editedTags = page != null ? String.join(", ", page.getTags()) : "";
        editedContent = page != null ? page.getContent() : "";
        editedVisible = page == null || page.isAiVisible();
        editedModification = page != null ? page.getModification() : null;
        savedImages = page != null ? List.copyOf(page.getImages()) : List.of();
        editedImages.clear();
        editedImages.addAll(savedImages);

        titleField = new TextField(loc.getValue(M_L.LABEL_TITLE));
        titleField.setRequiredIndicatorVisible(true);
        titleField.setWidthFull();
        titleField.setMaxLength(PageTexts.MAX_TITLE);
        titleField.setValue(editedTitle);

        tagsField = new TextField(loc.getValue(M_L.LABEL_TAGS));
        tagsField.setHelperText(loc.getValue(M_L.LABEL_SEPARATED_BY_COMMAS));
        tagsField.setWidthFull();
        tagsField.setValue(editedTags);

        contentField = new TextArea(loc.getValue(M_L.LABEL_PAGE_TEXT));
        contentField.setWidthFull();
        contentField.setMinHeight("320px");
        contentField.setMaxLength(PageTexts.MAX_CONTENT);
        contentField.setValue(editedContent);
        contentField.setValueChangeMode(ValueChangeMode.LAZY);
        contentField.addValueChangeListener(_ -> showLength());
        // typing [[ suggests the pages, the global notes and the books to link to
        new PageLinkHelper(contentField, page != null ? page.getObjectUuid() : missing != null ? missing.namespace() : namespace);
        showLength();

        visibleBox = new Checkbox(loc.getValue(M_L.LABEL_VISIBLE_TO_ASSISTANTS), editedVisible);
        visibleBox.setTooltipText(loc.getValue(M_L.HELP_VISIBLE_TO_ASSISTANTS));

        Button save = new Button(loc.getValue(L.LABEL_SAVE), _ -> save(false));
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        Button cancel = new Button(loc.getValue(L.LABEL_CANCEL), _ -> confirmLeave(this::cancelEdit));
        Div buttons = new Div(save, cancel);
        buttons.addClassName(MarginaliaCssStyles.PAGES_LINKS);
        if (page != null && !page.isRoot()) {
            Button delete = new Button(loc.getValue(M_L.LABEL_DELETE_PAGE), _ -> delete(page));
            delete.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY);
            buttons.add(delete);
        }
        layout.add(titleField, tagsField, contentField, buildImages(page), visibleBox, buttons);
        // Enter in the title or the tags, Ctrl/Cmd+Enter in the text saves
        DialogShortcuts.submitWith(save, titleField, tagsField, contentField);
        (page != null ? contentField : titleField).focus();
        return layout;
    }

    /**
     * The images of the page under its text: a click on one puts it into the text at the cursor, the cross removes it from the page
     * (when the page is saved), the button uploads more.
     */
    private Component buildImages(Page page) {
        imageList = new Div();
        imageList.addClassName(MarginaliaCssStyles.PAGES_IMAGES);
        InMemoryUploadHandler handler = new InMemoryUploadHandler((metadata, data) -> {
            try {
                Resource image = pageService.uploadImage(page, metadata.fileName(), data);
                uploaded.add(image.getUuid());
                if (!editedImages.contains(image.getUuid())) {
                    editedImages.add(image.getUuid());
                }
                showImages();
            } catch (IllegalArgumentException e) {
                Notification.error(loc.getValue(M_L.ERROR_INVALID_IMAGE));
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
        Upload upload = new Upload(handler);
        upload.setAcceptedMimeTypes("image/png", "image/jpeg", "image/gif", "image/webp");
        upload.setMaxFileSize(ResourceService.MAX_IMAGE_BYTES);
        upload.setUploadButton(new Button(loc.getValue(L.LABEL_ADD_IMAGE), Solid.IMAGE.create()));
        upload.setDropAllowed(true);
        upload.addFileRejectedListener(_ -> Notification.error(loc.getValue(M_L.ERROR_INVALID_IMAGE)));
        upload.addAllFinishedListener(_ -> upload.clearFileList());
        upload.addClassName(MarginaliaCssStyles.PAGES_IMAGE_UPLOAD);
        showImages();
        Div box = new Div(imageList, upload);
        box.addClassName(MarginaliaCssStyles.PAGES_IMAGES_BOX);
        return box;
    }

    private void showImages() {
        imageList.removeAll();
        for (String uuid : List.copyOf(editedImages)) {
            Resource image = images.find(uuid);
            if (image == null) {
                continue;
            }
            String name = StringUtils.defaultIfBlank(image.getOriginalName(), uuid);
            Image thumb = new Image(images.stream(image), name);
            thumb.addClassName(MarginaliaCssStyles.PAGES_IMAGE_THUMB);
            Div card = new Div(thumb);
            card.addClassName(MarginaliaCssStyles.PAGES_IMAGE);
            card.getElement().setAttribute("title", loc.getValue(M_L.HELP_INSERT_IMAGE_INTO_TEXT).formatted(name));
            // a click on the picture puts it into the text where the cursor is
            thumb.addClickListener(_ -> insertImage(name, uuid));
            Button remove = new Button(Solid.XMARK.create(), _ -> {
                editedImages.remove(uuid);
                showImages();
            });
            remove.addThemeVariants(ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_CONTRAST);
            remove.addClassName(MarginaliaCssStyles.PAGES_IMAGE_REMOVE);
            remove.setAriaLabel(loc.getValue(M_L.LABEL_REMOVE_IMAGE));
            remove.setTooltipText(loc.getValue(M_L.LABEL_REMOVE_IMAGE));
            // the picture into the clipboard, to paste it into another program
            Button copy = new Button(Solid.COPY.create(), _ -> JavascriptLibrary.copyImageToClipboard(thumb.getElement(),
                    copied -> {
                        if (copied) {
                            Notification.success(loc.getValue(M_L.MSG_COPIED_TO_CLIPBOARD));
                        } else {
                            Notification.error(loc.getValue(M_L.ERROR_IMAGE_NOT_COPIED));
                        }
                    }));
            copy.addThemeVariants(ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_CONTRAST);
            copy.addClassName(MarginaliaCssStyles.PAGES_IMAGE_COPY);
            copy.setAriaLabel(loc.getValue(M_L.LABEL_COPY_IMAGE));
            copy.setTooltipText(loc.getValue(M_L.LABEL_COPY_IMAGE));
            card.add(remove, copy);
            imageList.add(card);
        }
        imageList.setVisible(imageList.getComponentCount() > 0);
    }

    /** Puts the Markdown of the image into the text in place of the selection (at the end when the text has no cursor). */
    private void insertImage(String name, String uuid) {
        TextArea field = contentField;
        if (field == null) {
            return;
        }
        int dot = name.lastIndexOf('.');
        String markup = LoreImages.markup(dot > 0 ? name.substring(0, dot) : name, uuid);
        JavascriptLibrary.getTextAreaSelection(field.getElement()).then(String.class, selection -> {
            String value = StringUtils.defaultString(field.getValue());
            int start = value.length();
            int end = value.length();
            String[] parts = StringUtils.defaultString(selection).split(";");
            if (parts.length == 2) {
                try {
                    start = Math.clamp(Integer.parseInt(parts[0]), 0, value.length());
                    end = Math.clamp(Integer.parseInt(parts[1]), start, value.length());
                } catch (NumberFormatException e) {
                    // no cursor: at the end
                }
            }
            JavascriptLibrary.replaceTextAreaRange(field.getElement(), start, end, markup, null);
        });
    }

    /** Deletes the images uploaded in the edit that were not saved. */
    private void dropUploads(Page page) {
        if (uploaded.isEmpty()) {
            return;
        }
        List<String> dropped = List.copyOf(uploaded);
        uploaded.clear();
        try {
            pageService.dropImages(page == null || page.getId() == null ? null : pageService.find(page.getId()), dropped);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    private void showLength() {
        contentField.setHelperText(loc.getValue(M_L.MSG_PAGE_CHARACTERS).formatted(contentField.getValue().length()));
    }

    private boolean hasUnsavedChanges() {
        return titleField != null && (!StringUtils.defaultString(titleField.getValue()).equals(editedTitle)
                || !StringUtils.defaultString(tagsField.getValue()).equals(editedTags)
                || !StringUtils.defaultString(contentField.getValue()).equals(editedContent)
                || visibleBox.getValue() != editedVisible
                || !editedImages.equals(savedImages));
    }

    private void cancelEdit() {
        titleField = null;
        if (current != null) {
            showPage(current, false);
        } else if (missing != null && !missing.title().isBlank()) {
            showMissing(missing, false);
        } else {
            back();
        }
    }

    private void save(boolean overwrite) {
        String title;
        List<String> tags;
        try {
            title = PageTexts.cleanTitle(titleField.getValue());
            tags = PageTexts.parseTags(tagsField.getValue());
            PageTexts.cleanContent(contentField.getValue());
        } catch (IllegalArgumentException e) {
            titleField.setInvalid(true);
            titleField.setErrorMessage(loc.getValue(M_L.ERROR_PAGE_TITLE_INVALID));
            return;
        }
        try {
            Page page;
            if (current != null) {
                page = pageService.find(current.getId());
                if (page == null || page.isDeleted()) {
                    // deleted in the meantime: written again
                    page = new Page();
                    page.setObjectUuid(current.getObjectUuid());
                } else if (!overwrite && editedModification != null && page.getModification() != null
                        && page.getModification().after(editedModification)) {
                    ConfirmDialog.show(loc.getValue(M_L.MSG_PAGE_CHANGED_WHILE_EDITING), () -> save(true));
                    return;
                }
            } else {
                page = new Page();
                page.setObjectUuid(missing != null ? missing.namespace() : namespace);
            }
            boolean renamed = page.getId() != null && !page.getTitle().strip().equals(title);
            page.setContent(contentField.getValue());
            page.setTags(tags);
            page.setAiVisible(visibleBox.getValue());
            page.setChangedByCommand(false);
            List<String> removed = new ArrayList<>(page.getImages());
            removed.addAll(uploaded);
            page.setImages(editedImages);
            Page saved;
            if (renamed) {
                pageService.rename(page, title);
                saved = pageService.find(page.getId());
            } else {
                page.setTitle(title);
                saved = pageService.save(page);
            }
            titleField = null;
            uploaded.clear();
            // what the author removed goes, unless the text still shows it
            pageService.dropImages(saved, removed);
            showPage(saved, false);
        } catch (IllegalStateException e) {
            titleField.setInvalid(true);
            titleField.setErrorMessage(loc.getValue(M_L.ERROR_PAGE_TITLE_TAKEN));
        } catch (IllegalArgumentException e) {
            titleField.setInvalid(true);
            titleField.setErrorMessage(e.getMessage());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    private void delete(Page page) {
        ConfirmDialog.show(loc.getValue(M_L.MSG_DELETE_PAGE).formatted(page.getTitle()), () -> {
            try {
                pageService.deletePage(page);
                titleField = null;
                history.removeIf(t -> t.names(page.getObjectUuid(), page.getTitle()));
                openRoot();
            } catch (Exception e) {
                Notification.error(e.getMessage() == null ? e.toString() : e.getMessage());
            }
        });
    }

    // --- all pages ---

    private Component buildAll() {
        allGrid = new Grid<>();
        allGrid.addThemeVariants(GridVariant.LUMO_NO_BORDER, GridVariant.LUMO_COMPACT);
        allGrid.addComponentColumn(this::card);
        allGrid.setItems(query -> {
            try {
                return pageService.list(namespace, query.getOffset(), query.getLimit()).stream();
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }, _ -> {
            try {
                return (int) pageService.count(namespace);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        });
        allGrid.addItemClickListener(e -> showPage(e.getItem(), true));
        allGrid.setSizeFull();
        VerticalLayout layout = column();
        layout.setSizeFull();
        layout.add(allGrid);
        return layout;
    }

    private Div card(Page page) {
        Span title = new Span(page.getTitle());
        title.addClassName(MarginaliaCssStyles.PAGES_TITLE);
        Div body = new Div(title);
        body.addClassName(MarginaliaCssStyles.PAGES_CARD_BODY);
        String line = PageTexts.firstLine(page.getContent(), 120);
        if (!line.isEmpty()) {
            Div preview = new Div(line);
            preview.addClassName(MarginaliaCssStyles.PAGES_PREVIEW);
            body.add(preview);
        }
        if (!page.getTags().isEmpty()) {
            body.add(tags(page.getTags()));
        }
        Div card = new Div(body);
        card.addClassName(MarginaliaCssStyles.PAGES_CARD);
        return card;
    }

    // --- search ---

    private Component buildSearch() {
        searchField = new TextField();
        searchField.setPlaceholder(loc.getValue(M_L.LABEL_SEARCH_PAGES));
        searchField.setPrefixComponent(Solid.SEARCH.create());
        searchField.setClearButtonVisible(true);
        searchField.setWidthFull();
        searchField.setValueChangeMode(ValueChangeMode.LAZY);
        searchField.addValueChangeListener(_ -> search());
        searchResults = new Div();
        searchResults.setWidthFull();
        VerticalLayout layout = column();
        layout.add(searchField, searchResults);
        searchField.focus();
        return layout;
    }

    private void search() {
        searchResults.removeAll();
        String query = searchField.getValue();
        if (StringUtils.isBlank(query)) {
            return;
        }
        try {
            List<Page> found = pageService.search(query, null, SEARCH_LIMIT);
            if (found.isEmpty()) {
                Span none = new Span(loc.getValue(M_L.MSG_SEARCH_NO_RESULTS));
                none.addClassName(MarginaliaCssStyles.PAGES_EMPTY);
                searchResults.add(none);
                return;
            }
            VerticalLayout list = column();
            for (Page page : found) {
                Span title = new Span(page.getTitle());
                title.addClassName(MarginaliaCssStyles.PAGES_TITLE);
                Div body = new Div(title);
                body.addClassName(MarginaliaCssStyles.PAGES_CARD_BODY);
                Span where = namespaceLabel(page.getObjectUuid());
                if (where != null) {
                    body.add(new Div(where));
                }
                Div snippet = new Div(PageTexts.snippet(page.getContent(), query.replace("\"", "").replace("*", ""), 160));
                snippet.addClassName(MarginaliaCssStyles.PAGES_PREVIEW);
                body.add(snippet);
                Div card = new Div(body);
                card.addClassName(MarginaliaCssStyles.PAGES_CARD);
                card.addClickListener(_ -> showPage(page, true));
                list.add(card);
            }
            searchResults.add(list);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    // --- the rest ---

    private static VerticalLayout column() {
        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setSpacing(true);
        layout.setDefaultHorizontalComponentAlignment(FlexComponent.Alignment.STRETCH);
        return layout;
    }

    /** The pages were stored elsewhere: what is shown is read again, an edit in progress is left as it is. */
    private void reload() {
        Tab tab = tabs.getSelectedTab();
        if (tab == editTab) {
            return;
        }
        try {
            if (current != null) {
                Page fresh = pageService.find(current.getId());
                if (fresh == null || fresh.isDeleted()) {
                    current = null;
                    missing = null;
                    openRoot();
                    return;
                }
                current = fresh;
            } else if (missing != null) {
                Page created = pageService.resolve(missing);
                if (created != null) {
                    current = created;
                    missing = null;
                }
            }
        } catch (Exception e) {
            return;
        }
        if (tab == allTab && allGrid != null) {
            allGrid.getDataProvider().refreshAll();
        } else if (tab == readTab) {
            show(readTab);
        }
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        if (changeRegistration == null) {
            changeRegistration = pageService.onChange(namespace, () -> UIUtils.accessComponent(this, this::reload));
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        dropUploads(current);
        if (changeRegistration != null) {
            changeRegistration.run();
            changeRegistration = null;
        }
    }
}
