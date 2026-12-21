package com.github.enerccio.marginalia.ui.widgets;

import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.loc.M_L;
import com.vaadin.flow.component.combobox.ComboBox;

/**
 * A choice of a {@link ContentRating}: the rating of a lorebook (empty is general) or the limit of a model (empty is no limit).
 */
public final class ContentRatingSelect {

    private ContentRatingSelect() {
    }

    /** The label of the rating; null is {@code empty}. */
    public static String label(Localization loc, ContentRating rating, String empty) {
        if (rating == null) {
            return empty;
        }
        return loc.getValue(switch (rating) {
            case GENERAL -> M_L.ENUM_CONTENT_RATING_GENERAL;
            case MATURE -> M_L.ENUM_CONTENT_RATING_MATURE;
            case EXPLICIT -> M_L.ENUM_CONTENT_RATING_EXPLICIT;
        });
    }

    /** The rating of a lorebook; never empty, general is the default. */
    public static ComboBox<ContentRating> forLorebook(Localization loc) {
        ComboBox<ContentRating> select = new ComboBox<>(loc.getValue(M_L.LABEL_CONTENT_RATING));
        select.setItems(ContentRating.values());
        select.setItemLabelGenerator(rating -> label(loc, rating, ""));
        select.setAllowCustomValue(false);
        select.setValue(ContentRating.GENERAL);
        return select;
    }

    /** The limit of a model; empty (cleared) is no limit. */
    public static ComboBox<ContentRating> forModel(Localization loc) {
        ComboBox<ContentRating> select = new ComboBox<>(loc.getValue(M_L.LABEL_CONTENT_RATING_LIMIT));
        select.setItems(ContentRating.values());
        select.setItemLabelGenerator(rating -> label(loc, rating, ""));
        select.setAllowCustomValue(false);
        select.setClearButtonVisible(true);
        select.setPlaceholder(loc.getValue(L.LABEL_UNLIMITED));
        select.setHelperText(loc.getValue(M_L.HELP_AI_CONTENT_RATING_LIMIT));
        return select;
    }
}
