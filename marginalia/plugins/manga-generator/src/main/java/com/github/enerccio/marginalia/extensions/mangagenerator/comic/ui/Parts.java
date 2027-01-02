package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasValue;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import java.util.List;

/** Brings what is shown up to date without building it again: only what is another now is touched, so the scrolling, the focus and what is typed stay. */
final class Parts {

    private Parts() {
    }

    /**
     * Makes the list hold these components in this order. The ones that are in it already stay in the page.
     *
     * @param still when others have to move past each other, this one is not taken out of the page (it has the focus); may be null
     */
    static void arrange(VerticalLayout list, List<? extends Component> wanted, Component still) {
        list.getChildren().filter(child -> !wanted.contains(child)).toList().forEach(list::remove);
        for (int i = 0; i < wanted.size(); i++) {
            Component next = wanted.get(i);
            if (next == still && list.indexOf(next) > i) {
                // those before it come back behind it
                while (list.getComponentAt(i) != next) {
                    list.remove(list.getComponentAt(i));
                }
            }
            if (i >= list.getComponentCount() || list.getComponentAt(i) != next) {
                if (list.indexOf(next) >= 0) {
                    list.remove(next);
                }
                list.addComponentAtIndex(i, next);
            }
        }
    }

    /** Shows the stored text when it is another than the one the field gave last. */
    static void show(HasValue<?, String> field, String stored) {
        if (!stored.strip().equals(field.getValue().strip())) {
            field.setValue(stored);
        }
    }
}
