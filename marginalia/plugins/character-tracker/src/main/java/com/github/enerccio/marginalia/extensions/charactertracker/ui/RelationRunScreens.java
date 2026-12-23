package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProgressPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ReviewDialog;
import com.github.enerccio.marginalia.extensions.storytracker.ui.StoryTrackerStyles;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * The progress panel and the review of the relationships: the library's screens with what a run says and how a change looks (the two
 * characters, what the relationship was, what it is now, editable before it is applied).
 */
public final class RelationRunScreens {

    private static final ProgressPanel.Texts<Proposal> TEXTS = new ProgressPanel.Texts<>() {
        @Override
        public String done(TrackerRun<Proposal> run, TrackerRun.Status<Proposal> status) {
            return T.localized(DONE_PARTS_CHANGES_APPLIED).formatted(status.partsRead(), status.added());
        }

        @Override
        public String stopped(TrackerRun.Status<Proposal> status) {
            return T.localized(STOPPED_PARTS_CHANGES_APPLIED).formatted(status.partsRead(), status.added());
        }

        @Override
        public Dialog review(int run, Proposal proposal, Runnable apply, Runnable cancel) {
            return RelationRunScreens.review(run, proposal, apply, cancel);
        }
    };

    private RelationRunScreens() {
    }

    /** The progress panel of a run. */
    public static ProgressPanel<Proposal> panel(TrackerRun<Proposal> run) {
        return new ProgressPanel<>(run, TEXTS);
    }

    /**
     * The review of a proposal: a table of changes grouped by the two characters.
     *
     * @param run the number of the run, for the title
     */
    public static Dialog review(int run, Proposal proposal, Runnable onApply, Runnable onCancel) {
        String title = proposal.tidy() ? T.localized(REVIEW_THE_TIDY) : T.localized(REVIEW_THE_CHANGES_OF_RUN).formatted(run);
        String unchecked = T.localized(proposal.tidy() ? AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP : AN_UNCHECKED_CHANGE_IS_NOT_APPLIED);
        return new ReviewDialog(title, proposal.note(), proposal.changes().stream().map(Row::new).toList(), proposal.reasoning(), unchecked,
                proposal.left(), proposal.tidy(), onApply, onCancel);
    }

    /** A change as a row of the review. */
    private record Row(RelationChange change) implements ReviewDialog.Row {

        @Override
        public String group() {
            // both ways the same: what changed between two characters stands together
            String a = change.getSourceUuid();
            String b = change.getTargetUuid();
            return a.compareTo(b) < 0 ? a + b : b + a;
        }

        @Override
        public String groupTitle() {
            return change.getSourceName() + " – " + change.getTargetName();
        }

        @Override
        public boolean isApply() {
            return change.isApply();
        }

        @Override
        public void setApply(boolean apply) {
            change.setApply(apply);
        }

        @Override
        public String label() {
            return T.localized(switch (change.getAction()) {
                case ADD -> ADD;
                case UPDATE -> REPLACE;
                case END -> REMOVE;
            });
        }

        @Override
        public boolean negative() {
            return change.getAction() == RelationChange.Action.END;
        }

        @Override
        public Component body() {
            Div characters = new Div(new Span(change.characters()));
            characters.addClassName(StoryTrackerStyles.NAME);
            Div box = new Div(characters);
            for (RelationChange.Ended ended : change.getEnded()) {
                Div old = new Div(new Span(ended.text()));
                old.addClassName(StoryTrackerStyles.OLD_ITEM);
                box.add(old);
            }
            if (change.getAction() != RelationChange.Action.END) {
                // what the relationship is called can be corrected before it is applied
                box.add(field(NAME, change.getName(), change::setName), field(TAGLINE, change.getTagline(), change::setTagline));
            }
            return box;
        }

        private static TextField field(String label, String value, Consumer<String> setter) {
            TextField field = new TextField();
            field.setWidthFull();
            field.setValue(StringUtils.defaultString(value));
            field.setPlaceholder(T.localized(label));
            field.setAriaLabel(T.localized(label));
            field.addValueChangeListener(e -> setter.accept(e.getValue()));
            return field;
        }

        @Override
        public String evidence() {
            return change.getEvidence();
        }

        @Override
        public int messageNumber() {
            return change.getPartNumber();
        }

        @Override
        public boolean evidenceFound() {
            return change.isEvidenceFound();
        }
    }
}
