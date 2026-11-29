package com.github.enerccio.marginalia.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import com.github.enerccio.marginalia.ui.dialogs.ManuscriptDialog;
import com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptStoryPart;
import com.github.enerccio.marginalia.ui.dialogs.story.StoryDockLayout;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dnd.DragStartEvent;
import com.vaadin.flow.component.dnd.DropEvent;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.TabSheet;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The tab dock of the story editor (the sidebar tabs and the story itself): the story part, its default layout and the
 * layout, selection and minimized tabs kept in the attributes of the manuscript. The dock itself is tested in the platform
 * ({@code com.github.enerccio.llm.commons.ui.widgets.TabDockTest}).
 */
class TabDockTest extends MarginaliaTestBase {

    @Autowired
    private ManuscriptService manuscriptService;

    // UI.setCurrent keeps a weak reference only
    private UI ui;

    @BeforeEach
    void currentUI() {
        ui = new UI();
        UI.setCurrent(ui);
    }

    @AfterEach
    void noCurrentUI() {
        UI.setCurrent(null);
        ui = null;
    }

    private static JsonObject json(String text) {
        return JsonParser.parseString(text).getAsJsonObject();
    }

    /**
     * A layout of one column, every argument is the tabs of a sheet: {@code "\"a\",\"b\""}.
     */
    private static JsonObject layout(String... groups) {
        return columns(groups);
    }

    /**
     * A layout of columns, every column is an array of sheets: {@code {"a","b"}, {"c"}} is a column with the sheets a, b and a
     * column with the sheet c. Written as one string per sheet, a {@code null} starts the next column.
     */
    private static JsonObject columns(String... groupsAndSeparators) {
        StringBuilder text = new StringBuilder("{\"columns\":[{\"groups\":[");
        boolean first = true;
        for (String group : groupsAndSeparators) {
            if (group == null) {
                text.append("]},{\"groups\":[");
                first = true;
                continue;
            }
            text.append(first ? "" : ",").append("{\"tabs\":[").append(group).append("]}");
            first = false;
        }
        return json(text.append("]}]}").toString());
    }

    /**
     * Everything under the component, in the order it is shown.
     */
    private static List<Component> descendants(Component root) {
        List<Component> all = new java.util.ArrayList<>();
        root.getChildren().forEach(child -> {
            all.add(child);
            all.addAll(descendants(child));
        });
        return all;
    }

    private static <T extends Component> List<T> descendants(Component root, Class<T> type) {
        return descendants(root).stream().filter(type::isInstance).map(type::cast).collect(Collectors.toList());
    }

    private static List<Div> divs(TabDock dock, String className) {
        return descendants(dock, Div.class).stream().filter(div -> div.getClassNames().contains(className))
                .collect(Collectors.toList());
    }

    private static List<TabSheet> sheets(TabDock dock) {
        return descendants(dock, TabSheet.class);
    }

    /**
     * The strips for a new sheet of all columns, in order.
     */
    private static List<Div> zones(TabDock dock) {
        return divs(dock, CssStyles.TAB_DOCK_ZONE).stream()
                .filter(div -> !div.getClassNames().contains(CssStyles.TAB_DOCK_SIDE_ZONE)).collect(Collectors.toList());
    }

    /**
     * The strips for a new column.
     */
    private static List<Div> sideZones(TabDock dock) {
        return divs(dock, CssStyles.TAB_DOCK_SIDE_ZONE);
    }

    private static void dragEnd(SplitLayout split, double position) {
        // the browser reports the sizes of the two sides, the split layout works out its position from them
        ComponentUtil.fireEvent(split, new SplitLayout.SplitterDragEndEvent(split, true, position + "%", (100 - position) + "%"));
    }

    private static List<String> captions(TabSheet sheet) {
        List<String> captions = new java.util.ArrayList<>();
        for (int i = 0; i < sheet.getTabCount(); i++) {
            captions.add(sheet.getTabAt(i).getLabel());
        }
        return captions;
    }

    private TabDock dock(String... ids) {
        TabDock dock = new TabDock();
        for (String id : ids) {
            dock.add(id, id.toUpperCase(), new Div());
        }
        // the drag and drop events need the UI
        ui.add(dock);
        return dock;
    }

    private static void drag(Tab tab) {
        ComponentUtil.fireEvent(tab, new DragStartEvent<>(tab, true));
    }

    private static <T extends Component> void drop(T target) {
        ComponentUtil.fireEvent(target, new DropEvent<>(target, true, "move"));
    }

    private static Tab tab(TabDock dock, String caption) {
        return sheets(dock).stream().flatMap(sheet -> {
            List<Tab> tabs = new java.util.ArrayList<>();
            for (int i = 0; i < sheet.getTabCount(); i++) {
                tabs.add(sheet.getTabAt(i));
            }
            return tabs.stream();
        }).filter(tab -> caption.equals(tab.getLabel())).findFirst().orElseThrow();
    }

    // ---- the story part

    private static final String STORY = ManuscriptStoryPart.STORY_TAB;
    private static final String CHAPTERS = ManuscriptStoryPart.CHAPTERS_TAB;
    private static final String LOREBOOK = ManuscriptStoryPart.LOREBOOK_TAB;
    private static final String ANNOTATIONS = ManuscriptStoryPart.ANNOTATIONS_TAB;
    private static final String PLANNER = ManuscriptStoryPart.PLANNER_TAB;

    private Manuscript book() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.setName(uniqueName("book"));
        return manuscriptService.save(manuscript);
    }

    private ManuscriptDialog opened(Manuscript manuscript) throws Exception {
        ManuscriptDialog dialog = new ManuscriptDialog(manuscript);
        dialog.create();
        dialog.open();
        return dialog;
    }

    @Test
    void storyIsATabOfTheDockAtTheRightOfTheSidebar() throws Exception {
        login();
        ManuscriptDialog dialog = opened(book());

        TabDock dock = leftBar(dialog);
        assertThat(dock.getLayout()).isEqualTo(json("{\"columns\":["
                + "{\"size\":20,\"groups\":[{\"tabs\":[\"" + CHAPTERS + "\",\"" + LOREBOOK + "\",\"" + ANNOTATIONS + "\",\"" + PLANNER + "\"]}]},"
                + "{\"size\":80,\"groups\":[{\"tabs\":[\"" + STORY + "\"]}]}]}"));
        assertThat(sheets(dock)).hasSize(2);
        assertThat(captions(sheets(dock).get(1))).hasSize(1);
        // one splitter between the two columns, the story is not in a split layout of its own
        assertThat(descendants(dock, SplitLayout.class)).hasSize(1);
    }

    @Test
    void storyPartKeepsTheLayoutInTheManuscript() throws Exception {
        login();
        Manuscript manuscript = book();
        ManuscriptDialog dialog = opened(manuscript);

        TabDock dock = leftBar(dialog);
        dock.add("extra", "Extra", new Div());
        attached(dock);

        drag(tab(dock, "Extra"));
        // the strip under the sheet of the sidebar, the first column
        drop(zones(dock).get(1));

        Manuscript saved = manuscriptService.find(manuscript);
        assertThat(saved.getAttributes().getAsJsonObject(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE))
                .isEqualTo(json("{\"columns\":["
                        + "{\"size\":20,\"groups\":[{\"tabs\":[\"" + CHAPTERS + "\",\"" + LOREBOOK + "\",\"" + ANNOTATIONS + "\",\"" + PLANNER + "\"]},{\"tabs\":[\"extra\"]}]},"
                        + "{\"size\":80,\"groups\":[{\"tabs\":[\"" + STORY + "\"]}]}]}"));

        // a dialog opened later has the sheets as they were left
        TabDock restored = leftBar(opened(saved));
        restored.add("extra", "Extra", new Div());
        assertThat(sheets(restored)).hasSize(3);
        assertThat(captions(sheets(restored).get(1))).containsExactly("Extra");
    }

    @Test
    void theUserCanPutTheStoryAnywhere() throws Exception {
        login();
        Manuscript manuscript = book();
        TabDock dock = leftBar(opened(manuscript));
        attached(dock);

        // the story takes a column of its own at the left
        drag(tab(dock, "Story"));
        drop(sideZones(dock).get(0));

        Manuscript saved = manuscriptService.find(manuscript);
        JsonObject stored = saved.getAttributes().getAsJsonObject(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE);
        assertThat(stored.getAsJsonArray("columns").get(0).getAsJsonObject().getAsJsonArray("groups").get(0)
                .getAsJsonObject().getAsJsonArray("tabs")).hasSize(1).first().isEqualTo(new com.google.gson.JsonPrimitive(STORY));

        // and it is there when the book is opened again
        TabDock restored = leftBar(opened(saved));
        assertThat(restored.getLayout().getAsJsonArray("columns").get(0).getAsJsonObject().getAsJsonArray("groups").get(0)
                .getAsJsonObject().getAsJsonArray("tabs")).hasSize(1).first().isEqualTo(new com.google.gson.JsonPrimitive(STORY));
    }

    @Test
    void storyPartKeepsTheWidthOfTheStoryInTheManuscript() throws Exception {
        login();
        Manuscript manuscript = book();
        TabDock dock = leftBar(opened(manuscript));

        dragEnd(descendants(dock, SplitLayout.class).get(0), 35);

        Manuscript saved = manuscriptService.find(manuscript);
        JsonObject stored = saved.getAttributes().getAsJsonObject(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE);
        assertThat(stored.getAsJsonArray("columns").get(0).getAsJsonObject().get("size").getAsDouble()).isEqualTo(35.0);
        assertThat(stored.getAsJsonArray("columns").get(1).getAsJsonObject().get("size").getAsDouble()).isEqualTo(65.0);

        // a dialog opened later has the divider where it was left
        TabDock restored = leftBar(opened(saved));
        assertThat(descendants(restored, SplitLayout.class).get(0).getSplitterPosition()).isEqualTo(35.0);
    }

    @Test
    void aLayoutSavedBeforeTheStoryWasATabGetsTheStoryAtTheRight() throws Exception {
        login();
        Manuscript manuscript = book();
        // the sidebar in two sheets, the splitter at 30 %: what the old versions stored
        manuscript.getAttributes().add(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE,
                layout("\"" + CHAPTERS + "\"", "\"" + LOREBOOK + "\""));
        manuscript.getAttributes().addProperty(ManuscriptStoryPart.SPLIT_POSITION_ATTRIBUTE, 30.0);
        manuscript = manuscriptService.save(manuscript);

        TabDock dock = leftBar(opened(manuscript));

        assertThat(dock.getLayout()).isEqualTo(json("{\"columns\":["
                // the tabs of the annotations and the planner are new to the layout: they go to the first sheet, as the tabs of extensions do
                + "{\"size\":30,\"groups\":[{\"tabs\":[\"" + CHAPTERS + "\",\"" + ANNOTATIONS + "\",\"" + PLANNER + "\"]},{\"tabs\":[\"" + LOREBOOK + "\"]}]},"
                + "{\"size\":70,\"groups\":[{\"tabs\":[\"" + STORY + "\"]}]}]}"));
        assertThat(sheets(dock)).hasSize(3);

        // the next save of the layout drops the old attribute
        dragEnd(descendants(dock, SplitLayout.class).get(0), 40);
        Manuscript saved = manuscriptService.find(manuscript);
        assertThat(saved.getAttributes().has(ManuscriptStoryPart.SPLIT_POSITION_ATTRIBUTE)).isFalse();
        assertThat(saved.getAttributes().getAsJsonObject(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE)
                .getAsJsonArray("columns").get(0).getAsJsonObject().get("size").getAsDouble()).isEqualTo(40.0);
    }

    @Test
    void aSplitterSavedBeforeTheStoryWasATabIsTheWidthOfTheSidebar() throws Exception {
        login();
        Manuscript manuscript = book();
        manuscript.getAttributes().addProperty(ManuscriptStoryPart.SPLIT_POSITION_ATTRIBUTE, 35.0);
        manuscript = manuscriptService.save(manuscript);

        TabDock dock = leftBar(opened(manuscript));

        assertThat(descendants(dock, SplitLayout.class).get(0).getSplitterPosition()).isEqualTo(35.0);
        assertThat(dock.getLayout().getAsJsonArray("columns")).hasSize(2);
    }

    @Test
    void restoreDefaultLayoutPutsTheTabsBack() throws Exception {
        login();
        Manuscript manuscript = book();
        ManuscriptDialog dialog = opened(manuscript);
        TabDock dock = leftBar(dialog);
        attached(dock);
        drag(tab(dock, "Story"));
        drop(sideZones(dock).get(0));
        dragEnd(descendants(dock, SplitLayout.class).get(0), 35);
        assertThat(manuscriptService.find(manuscript).getAttributes().has(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE)).isTrue();

        java.lang.reflect.Method restore = ManuscriptStoryPart.class.getDeclaredMethod("restoreDefaultLayout");
        restore.setAccessible(true);
        restore.invoke(storyPart(dialog));

        assertThat(dock.getLayout()).isEqualTo(json("{\"columns\":["
                + "{\"size\":20,\"groups\":[{\"tabs\":[\"" + CHAPTERS + "\",\"" + LOREBOOK + "\",\"" + ANNOTATIONS + "\",\"" + PLANNER + "\"]}]},"
                + "{\"size\":80,\"groups\":[{\"tabs\":[\"" + STORY + "\"]}]}]}"));
        Manuscript saved = manuscriptService.find(manuscript);
        assertThat(saved.getAttributes().has(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE)).isFalse();
        assertThat(saved.getAttributes().has(ManuscriptStoryPart.SPLIT_POSITION_ATTRIBUTE)).isFalse();
    }

    @Test
    void restoreDefaultLayoutKeepsTheTabsOfExtensions() throws Exception {
        login();
        ManuscriptDialog dialog = opened(book());
        TabDock dock = leftBar(dialog);
        dock.add("extra", "Extra", new Div());
        attached(dock);
        drag(tab(dock, "Extra"));
        drop(sideZones(dock).get(0));
        assertThat(sheets(dock)).hasSize(3);

        java.lang.reflect.Method restore = ManuscriptStoryPart.class.getDeclaredMethod("restoreDefaultLayout");
        restore.setAccessible(true);
        restore.invoke(storyPart(dialog));

        // in the first sheet, with the tabs of the sidebar
        assertThat(captions(sheets(dock).get(0))).hasSize(5).contains("Extra");
    }

    @Test
    void showStorySelectsTheStoryTabWhenItIsBehindAnother() throws Exception {
        login();
        Manuscript manuscript = book();
        // the story and the outline in one sheet
        manuscript.getAttributes().add(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE,
                layout("\"" + CHAPTERS + "\",\"" + STORY + "\",\"" + LOREBOOK + "\""));
        manuscript = manuscriptService.save(manuscript);
        ManuscriptDialog dialog = opened(manuscript);
        TabDock dock = leftBar(dialog);
        TabSheet sheet = sheets(dock).get(0);
        sheet.setSelectedTab(tab(dock, "Story"));
        sheet.setSelectedTab(sheet.getTabAt(0));
        assertThat(sheet.getSelectedTab()).isNotEqualTo(tab(dock, "Story"));

        storyPart(dialog).showStory();

        assertThat(sheet.getSelectedTab()).isEqualTo(tab(dock, "Story"));
    }

    @Test
    void choosingABranchInTheTreeShowsTheStory() throws Exception {
        login();
        Manuscript manuscript = book();
        manuscript.getAttributes().add(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE,
                layout("\"" + CHAPTERS + "\",\"" + STORY + "\",\"" + LOREBOOK + "\""));
        manuscript = manuscriptService.save(manuscript);
        ManuscriptDialog dialog = opened(manuscript);
        TabDock dock = leftBar(dialog);
        TabSheet sheet = sheets(dock).get(0);
        sheet.setSelectedTab(sheet.getTabAt(0));

        // what the tree does after it made another part the end of the branch
        dialog.selectStoryPart();

        assertThat(sheet.getSelectedTab()).isEqualTo(tab(dock, "Story"));
    }

    @Test
    void aGenerationLeavesTheStoryEnabledAndTheOtherTabsNot() throws Exception {
        login();
        ManuscriptDialog dialog = opened(book());
        TabDock dock = leftBar(dialog);
        // a book without parts opens on the info tab, the tab sheet of the dialog disables the content of the others
        dialog.selectStoryPart();

        dialog.freeze();
        assertThat(tab(dock, "Story").isEnabled()).isTrue();
        assertThat(tab(dock, "Lorebook").isEnabled()).isFalse();

        dialog.unfreeze();
        assertThat(tab(dock, "Lorebook").isEnabled()).isTrue();
    }

    @Test
    void storyPartStoresTheSelectedSidebarTab() throws Exception {
        login();
        Manuscript manuscript = new Manuscript();
        manuscript.setName(uniqueName("book"));
        manuscript = manuscriptService.save(manuscript);
        ManuscriptDialog dialog = new ManuscriptDialog(manuscript);
        dialog.create();
        dialog.open();
        TabDock dock = leftBar(dialog);
        dock.add("extra", "Extra", new Div());
        sheets(dock).get(0).setSelectedTab(tab(dock, "Extra"));

        assertThat(dialog.storeState().getAsJsonObject("parts").getAsJsonObject("story").getAsJsonObject("tabs"))
                .isEqualTo(json("{\"selected\":[\"extra\"]}"));
    }

    private static Div bar(TabDock dock) {
        return divs(dock, CssStyles.TAB_DOCK_BAR).get(0);
    }

    @Test
    void storyPartKeepsTheMinimizedTabsInTheManuscript() throws Exception {
        login();
        Manuscript manuscript = book();
        ManuscriptDialog dialog = opened(manuscript);
        TabDock dock = leftBar(dialog);
        attached(dock);

        // the story is the one tab that has no button
        assertThat(descendants(tab(dock, "Story"), Button.class).get(0).isVisible()).isFalse();
        assertThat(dock.minimize(STORY)).isFalse();
        dock.minimize(LOREBOOK);
        dock.setDockSide(TabDock.DockSide.TOP);

        JsonObject stored = manuscriptService.find(manuscript).getAttributes()
                .getAsJsonObject(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE);
        assertThat(stored.getAsJsonArray("minimized").toString()).isEqualTo("[\"" + LOREBOOK + "\"]");
        assertThat(stored.get("dock").getAsString()).isEqualTo("top");

        // a dialog opened later has them as they were left
        TabDock reopened = leftBar(opened(manuscriptService.find(manuscript)));
        assertThat(reopened.isMinimized(LOREBOOK)).isTrue();
        assertThat(reopened.getDockSide()).isEqualTo(TabDock.DockSide.TOP);
    }

    @Test
    void theDefaultLayoutOfTheUserIsUsedByBooksWithoutOne() throws Exception {
        login();
        ManuscriptDialog dialog = opened(book());
        TabDock dock = leftBar(dialog);
        attached(dock);
        dock.minimize(ANNOTATIONS);
        dock.setDockSide(TabDock.DockSide.RIGHT);
        JsonObject arranged = dock.getLayout();

        storyPart(dialog).saveLayoutAsDefault();

        // a book that has no arrangement opens with it, and does not store it
        Manuscript other = book();
        TabDock otherDock = leftBar(opened(other));
        assertThat(otherDock.getLayout()).isEqualTo(arranged);
        assertThat(manuscriptService.find(other).getAttributes().has(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE)).isFalse();

        // a book with its own arrangement keeps it
        Manuscript own = book();
        own.getAttributes().add(ManuscriptStoryPart.TABS_CONFIG_ATTRIBUTE, StoryDockLayout.defaultLayout(STORY, null, CHAPTERS, LOREBOOK, ANNOTATIONS));
        own = manuscriptService.save(own);
        TabDock ownDock = leftBar(opened(own));
        assertThat(ownDock.isMinimized(ANNOTATIONS)).isFalse();
        assertThat(ownDock.getDockSide()).isEqualTo(TabDock.DockSide.LEFT);
    }

    @Test
    void restoreDefaultLayoutGoesToTheDefaultOfTheUser() throws Exception {
        login();
        ManuscriptDialog dialog = opened(book());
        TabDock dock = leftBar(dialog);
        attached(dock);
        dock.minimize(ANNOTATIONS);
        storyPart(dialog).saveLayoutAsDefault();
        dock.restore(ANNOTATIONS);
        dock.minimize(LOREBOOK);

        java.lang.reflect.Method restore = ManuscriptStoryPart.class.getDeclaredMethod("restoreDefaultLayout");
        restore.setAccessible(true);
        restore.invoke(storyPart(dialog));

        assertThat(dock.isMinimized(ANNOTATIONS)).isTrue();
        assertThat(dock.isMinimized(LOREBOOK)).isFalse();
    }

    /**
     * The content of a dialog is not in the UI in the test, the drag and drop events need it: the dock is moved there.
     */
    private void attached(TabDock dock) {
        dock.removeFromParent();
        ui.add(dock);
    }

    private static ManuscriptStoryPart storyPart(ManuscriptDialog dialog) throws Exception {
        java.lang.reflect.Field story = ManuscriptDialog.class.getDeclaredField("storyPart");
        story.setAccessible(true);
        return (ManuscriptStoryPart) story.get(dialog);
    }

    private static TabDock leftBar(ManuscriptDialog dialog) throws Exception {
        java.lang.reflect.Field bar = ManuscriptStoryPart.class.getDeclaredField("leftBar");
        bar.setAccessible(true);
        return (TabDock) bar.get(storyPart(dialog));
    }
}
