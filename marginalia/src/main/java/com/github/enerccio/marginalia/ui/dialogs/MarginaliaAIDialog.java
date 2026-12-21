package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.ui.dialogs.AIDialog;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.ui.widgets.ContentRatingSelect;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;

/**
 * The dialog of a model with the settings Marginalia keeps in it: the content rating limit, the lorebooks rated above which are
 * never sent to the model (see {@link ContentGate}).
 */
@Configurable
public class MarginaliaAIDialog extends AIDialog {

    @Autowired
    private ContentGate contentGate;

    private ComboBox<ContentRating> limitSelect;

    public MarginaliaAIDialog() {
        super();
    }

    public MarginaliaAIDialog(AI ai) {
        super(ai);
    }

    @Override
    protected List<Component> createApplicationFields(AI ai) {
        limitSelect = ContentRatingSelect.forModel(loc);
        limitSelect.setWidthFull();
        limitSelect.setValue(ai == null ? null : contentGate.limitOf(ai));
        return List.of(limitSelect);
    }

    @Override
    protected void applyApplicationFields(AI ai) {
        if (limitSelect != null) {
            contentGate.setLimit(ai, limitSelect.getValue());
        }
    }
}
