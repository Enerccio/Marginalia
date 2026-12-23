package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.github.enerccio.llm.commons.ui.widgets.GraphView;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;

import java.util.Comparator;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * Map of all relationships of the characters: a node for every character that has a relationship (its icon, name,
 * tagline and color) and an edge for every relationship (name and tagline, an arrow at the target, at both ends when
 * the relationship is unidirectional). The characters are arranged in rings around the character with most
 * relationships; a double click on a character arranges them around it. The map follows the changes of a run while it is open.
 */
public class RelationshipMapDialog extends Dialog {

    private final BookEditor editor;
    private final VerticalLayout content = new VerticalLayout();
    private Runnable changeRegistration;
    /** The graph that is shown: it is only arranged anew when it changed. */
    private String shown;

    /** @param processNow reads the relationships from the parts of the story that were not read yet */
    public RelationshipMapDialog(BookEditor editor, Runnable processNow) {
        this.editor = editor;

        setHeaderTitle(T.localized(RELATIONSHIP_MAP));
        setWidth("90vw");
        setHeight("80vh");
        setResizable(true);
        setDraggable(true);

        content.setSizeFull();
        content.setPadding(false);
        add(content);
        refresh();

        Button process = new Button(T.localized(UPDATE_FROM_THE_STORY), Solid.PLAY.create(), _ -> processNow.run());
        process.setTooltipText(T.localized(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN));
        process.setEnabled(editor.book().sortedCharacters().size() > 1);
        getFooter().add(process, new Button(T.localized(CLOSE), _ -> close()));
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        changeRegistration = editor.onChange(this::refresh);
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        if (changeRegistration != null) {
            changeRegistration.run();
            changeRegistration = null;
        }
        super.onDetach(detachEvent);
    }

    private void refresh() {
        JsonObject config = buildGraph(editor.book());
        String graphJson = config.toString();
        if (graphJson.equals(shown)) {
            return;
        }
        shown = graphJson;
        content.removeAll();
        if (config.getAsJsonArray("nodes").isEmpty()) {
            Span empty = new Span(T.localized(THERE_ARE_NO_RELATIONSHIPS));
            empty.addClassName(CharacterTrackerStyles.MAP_EMPTY);
            content.add(empty);
        } else {
            Span hint = new Span(T.localized(DOUBLE_CLICK_A_CHARACTER));
            hint.addClassName(CharacterTrackerStyles.MAP_HINT);
            GraphView graph = new GraphView();
            graph.setGraph(graphJson);
            content.add(hint, graph);
            content.setFlexGrow(1, graph);
        }
    }

    /**
     * The graph for {@link GraphView}: characters with a relationship, and the relationships between them.
     */
    static JsonObject buildGraph(CharacterBook book) {
        List<CharacterRelation> relations = book.allRelations();
        relations.sort(Comparator.comparing((CharacterRelation r) -> StringUtils.defaultString(r.getName()),
                String.CASE_INSENSITIVE_ORDER).thenComparing(CharacterRelation::getUuid));

        JsonArray edges = new JsonArray();
        for (CharacterRelation relation : relations) {
            JsonObject edge = new JsonObject();
            edge.addProperty("id", relation.getUuid());
            edge.addProperty("source", relation.getSourceUuid());
            edge.addProperty("target", relation.getTargetUuid());
            edge.addProperty("label", join(relation.getName(), relation.getTagline()));
            edge.addProperty("bothWays", relation.getDirection() == RelationDirection.UNIDIRECTIONAL);
            edges.add(edge);
        }

        JsonArray nodes = new JsonArray();
        StoryCharacter center = null;
        int centerRelations = -1;
        for (StoryCharacter character : book.sortedCharacters()) {
            int count = (int) relations.stream().filter(r -> r.involves(character.getUuid())).count();
            if (count == 0) {
                continue;
            }
            String color = CharacterTrackerService.safeColor(character.getColor());
            JsonObject node = new JsonObject();
            node.addProperty("id", character.getUuid());
            node.addProperty("label", join(character.getName(), character.getTagline()));
            node.addProperty("color", color);
            node.addProperty("textColor", CharacterTrackerService.textColor(color));
            String icon = CharacterTrackerService.iconSource(character.getIcon());
            if (icon != null) {
                node.addProperty("image", icon);
            }
            nodes.add(node);
            // the characters are sorted by name, so the first of those with most relationships wins
            if (count > centerRelations) {
                center = character;
                centerRelations = count;
            }
        }

        JsonObject config = new JsonObject();
        config.add("nodes", nodes);
        config.add("edges", edges);
        if (center != null) {
            config.addProperty("centerId", center.getUuid());
        }
        return config;
    }

    private static String join(String name, String tagline) {
        return StringUtils.isBlank(tagline) ? StringUtils.defaultString(name) : name + "\n" + tagline;
    }
}
