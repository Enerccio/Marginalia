package com.github.enerccio.marginalia.ui.dialogs.story;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.marginalia.domain.service.PlannerRunService;
import com.github.enerccio.marginalia.loc.M_L;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;

import java.util.function.Predicate;

/**
 * Starts the automatic run of the planner ({@link PlannerRunService}): how many of the scenes that are not done to write, and whether
 * and when the book is summarized on the way.
 */
class PlannerRunDialog extends Dialog {

    /**
     * @param open    how many scenes are not done (at least one)
     * @param onStart starts the run with the options; true when it started (the dialog closes), false when it was refused (the reason
     *                is shown by the caller)
     */
    PlannerRunDialog(Localization loc, int open, Predicate<PlannerRunService.Options> onStart) {
        setHeaderTitle(loc.getValue(M_L.LABEL_PLANNER_WRITE_AUTOMATICALLY));
        setWidth("520px");
        setMaxWidth("95vw");

        IntegerField scenes = new IntegerField(loc.getValue(M_L.LABEL_PLANNER_SCENES_TO_WRITE));
        scenes.setMin(1);
        scenes.setMax(open);
        scenes.setValue(open);
        scenes.setStepButtonsVisible(true);
        scenes.setWidthFull();

        Checkbox summarize = new Checkbox(loc.getValue(M_L.LABEL_PLANNER_SUMMARIZE), true);
        IntegerField over = tokens(loc.getValue(M_L.LABEL_PLANNER_SUMMARIZE_OVER), PlannerRunService.DEFAULT_SUMMARIZE_OVER);
        IntegerField keep = tokens(loc.getValue(M_L.LABEL_PLANNER_KEEP_UNSUMMARIZED), PlannerRunService.DEFAULT_KEEP_UNSUMMARIZED);
        keep.setMin(0);
        summarize.addValueChangeListener(event -> {
            over.setEnabled(event.getValue());
            keep.setEnabled(event.getValue());
        });

        Span info = new Span(loc.getValue(M_L.MSG_PLANNER_RUN_INFO));
        info.addClassNames(CssStyles.HINT_TEXT, CssStyles.PRE_WRAP);

        VerticalLayout layout = new VerticalLayout(scenes, summarize, over, keep, info);
        layout.setPadding(false);
        layout.getThemeList().add("spacing-xs");
        add(layout);
        DialogFocus.onOpen(this, scenes);

        Button start = new Button(loc.getValue(M_L.LABEL_START), _ -> {
            Integer count = scenes.getValue();
            if (count == null || count < 1 || scenes.isInvalid()) {
                scenes.setInvalid(true);
                return;
            }
            long overValue = over.getValue() == null ? 0 : over.getValue();
            long keepValue = keep.getValue() == null ? 0 : keep.getValue();
            if (summarize.getValue() && (overValue < 1 || keepValue < 0 || keepValue >= overValue)) {
                keep.setInvalid(true);
                return;
            }
            keep.setInvalid(false);
            if (onStart.test(new PlannerRunService.Options(Math.min(count, open), summarize.getValue(), overValue, keepValue))) {
                close();
            }
        });
        start.setThemeName("primary");
        getFooter().add(new Button(loc.getValue(L.LABEL_CANCEL), _ -> close()), start);
        DialogShortcuts.submitWith(start, scenes, over, keep);
    }

    private static IntegerField tokens(String label, long value) {
        IntegerField field = new IntegerField(label);
        field.setMin(1);
        field.setStep(500);
        field.setValue((int) value);
        field.setWidthFull();
        return field;
    }
}
