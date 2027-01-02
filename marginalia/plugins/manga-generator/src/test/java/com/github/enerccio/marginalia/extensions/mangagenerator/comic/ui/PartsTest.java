package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PartsTest {

    private final Span a = new Span("a");
    private final Span b = new Span("b");
    private final Span c = new Span("c");
    private final List<Component> removed = new ArrayList<>();
    private final VerticalLayout list = new VerticalLayout(a, b, c) {
        @Override
        public void remove(Component... components) {
            removed.addAll(List.of(components));
            super.remove(components);
        }
    };

    private void arrange(Component still, Span... wanted) {
        removed.clear();
        Parts.arrange(list, List.of(wanted), still);
        assertEquals(List.of(wanted), list.getChildren().toList());
    }

    @Test
    void nothingIsTouchedWhenNothingChanged() {
        arrange(null, a, b, c);
        assertTrue(removed.isEmpty());
    }

    @Test
    void theOneThatMovesStaysInThePageAndItsNeighbourIsPutPastIt() {
        arrange(b, b, a, c);
        assertEquals(List.of(a), removed);
        arrange(b, a, b, c);
        assertEquals(List.of(a), removed);
        arrange(b, a, c, b);
        assertEquals(List.of(c), removed);
    }

    @Test
    void onlyWhatIsGoneIsRemovedAndNewOnesAreAdded() {
        Span d = new Span("d");
        arrange(null, a, c, d);
        assertEquals(List.of(b), removed);
    }

    @Test
    void aFieldIsSetOnlyWhenTheStoredTextIsAnother() {
        TextField field = new TextField();
        field.setValue("Ann ");
        Parts.show(field, "Ann");
        assertEquals("Ann ", field.getValue());
        Parts.show(field, "Bea");
        assertEquals("Bea", field.getValue());
    }
}
