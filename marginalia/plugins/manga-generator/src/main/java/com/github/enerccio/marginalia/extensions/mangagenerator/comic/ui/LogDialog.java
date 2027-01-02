package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicData;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.LogDetails;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.LogEntry;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** What was done for a panel or a sheet, step by step: the pictures, what the models were sent, what they thought and what they answered. Grows while a run works. */
class LogDialog extends Dialog {

    /** The panel, or the sheet, the log is of. */
    interface Subject {

        /** Its steps; null when it is not there any more. */
        List<LogEntry> own(ComicData data);

        /** Steps that were done for more than this one, shown before its own. */
        default List<LogEntry> shared(ComicData data) {
            return List.of();
        }

        /** The picture it has now. */
        String picture(ComicData data);

        void pick(ComicData data, LogEntry entry);
    }

    private final ComicDialog window;
    private final Subject subject;
    private final VerticalLayout steps = new VerticalLayout();
    private final Span empty = new Span(T.localized(LOG_IS_EMPTY));
    private final Button clear;
    /** By the ids of the entries. */
    private final Map<String, Step> cards = new HashMap<>();

    LogDialog(ComicDialog window, String label, Subject subject) {
        this.window = window;
        this.subject = subject;
        setHeaderTitle(T.localized(LOG_OF).formatted(label));
        setWidth("min(96vw, 76em)");
        steps.setPadding(false);
        empty.addClassName(CssStyles.HINT_TEXT);
        add(empty, steps);
        clear = new Button(T.localized(CLEAR_THE_LOG), Solid.TRASH.create(), e -> ConfirmDialog.show(T.localized(CLEAR_THE_LOG_QUESTION), () -> {
            window.change(data -> {
                List<LogEntry> own = subject.own(data);
                if (own != null) {
                    own.clear();
                }
            });
            window.refresh();
        }));
        clear.setThemeName("tertiary error");
        getFooter().add(clear, new Button(T.localized(CLOSE), e -> close()));
        refresh();
    }

    void refresh() {
        List<LogEntry> own = subject.own(window.data());
        if (own == null) {
            close();
            return;
        }
        List<LogEntry> all = new ArrayList<>(subject.shared(window.data()));
        all.addAll(own);
        String current = subject.picture(window.data());
        cards.keySet().removeIf(id -> all.stream().noneMatch(entry -> entry.id.equals(id)));
        for (int i = 0; i < all.size(); i++) {
            cards.computeIfAbsent(all.get(i).id, _ -> new Step()).show(all.get(i), i + 1, current);
        }
        Parts.arrange(steps, all.stream().map(entry -> cards.get(entry.id)).toList(), null);
        empty.setVisible(all.isEmpty());
        clear.setEnabled(!window.busy() && !own.isEmpty());
    }

    private static String nameOf(LogEntry.Kind kind) {
        return kind == null ? "" : T.localized(switch (kind) {
            case PLAN -> LOG_PLAN;
            case POSES -> LOG_POSES;
            case STEPS -> LOG_STEPS;
            case DRAW -> LOG_DRAW;
            case ADD_A_CHARACTER -> LOG_ADD_A_CHARACTER;
            case CORRECT -> LOG_CORRECT;
            case CHECK -> LOG_CHECK;
            case TEXTS -> LOG_TEXTS;
            case DESCRIBE -> LOG_DESCRIBE;
            case OTHER -> LOG_OTHER;
        });
    }

    private static String nameOf(LogEntry.Verdict verdict) {
        return T.localized(switch (verdict) {
            case GOOD -> STATE_GOOD;
            case CORRECT -> VERDICT_CORRECT;
            case DRAW_AGAIN -> VERDICT_DRAW_AGAIN;
            case STAYS -> VERDICT_STAYS;
            case EARLIER_STAYS -> VERDICT_EARLIER_STAYS;
        });
    }

    /** A labelled text, as it was written. */
    private static Component text(String label, String text, String style) {
        Span name = new Span(label);
        name.addClassName(MangaStyles.LOG_LABEL);
        Div words = new Div(text);
        words.addClassName(MangaStyles.LOG_TEXT);
        Div block = new Div(name, words);
        block.addClassNames(MangaStyles.LOG_BLOCK, style);
        return block;
    }

    /** The answers are JSON, mostly in one line. */
    private static String readable(String answer) {
        try {
            return new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(JsonParser.parseString(answer));
        } catch (JsonParseException e) {
            return answer;
        }
    }

    private class Step extends VerticalLayout {

        private final H4 title = new H4();
        private final Span verdict = new Span();
        private final Span problems = new Span();
        private final Span isCurrent = new Span(T.localized(THE_PICTURE_NOW));
        private final Button use = new Button(T.localized(USE_THIS_PICTURE), Solid.CHECK.create());
        private boolean built;

        Step() {
            addClassName(MangaStyles.CARD);
            problems.addClassName(MangaStyles.MARK);
            isCurrent.addClassName(MangaStyles.GOOD);
            use.setThemeName("small");
        }

        void show(LogEntry entry, int number, String current) {
            if (!built) {
                built = true;
                build(entry);
            }
            title.setText(number + " · " + nameOf(entry.kind));
            verdict.setText(entry.failed ? T.localized(LOG_FAILED) : entry.verdict == null ? "" : nameOf(entry.verdict));
            verdict.setClassName(MangaStyles.GOOD, !entry.failed && entry.verdict == LogEntry.Verdict.GOOD);
            verdict.setClassName(MangaStyles.MARK, entry.failed || entry.verdict != null && entry.verdict != LogEntry.Verdict.GOOD);
            problems.setText(String.join("\n", entry.problems));
            problems.setVisible(!entry.problems.isEmpty());
            boolean now = entry.picture != null && entry.picture.equals(current);
            isCurrent.setVisible(now);
            use.setVisible(entry.picture != null && !now);
            use.setEnabled(!window.busy());
        }

        private void build(LogEntry entry) {
            LogDetails details = null;
            try {
                details = window.store().details(entry);
            } catch (Exception e) {
                MangaGeneratorLog.get().warn("The details of a step could not be read: {}", e.getMessage(), e);
            }
            HorizontalLayout head = new HorizontalLayout(title, verdict, about(entry, details));
            head.setAlignItems(FlexComponent.Alignment.BASELINE);
            head.setWrap(true);
            VerticalLayout words = new VerticalLayout(problems);
            words.setPadding(false);
            words.setMinWidth("18em");
            words.setWidth("0");
            HorizontalLayout body = new HorizontalLayout();
            body.setWidthFull();
            body.setWrap(true);
            if (entry.picture != null) {
                use.addClickListener(e -> {
                    window.change(data -> subject.pick(data, entry));
                    window.refresh();
                });
                VerticalLayout left = new VerticalLayout(ComicDialog.picture(entry.picture, nameOf(entry.kind)), isCurrent, use);
                left.setPadding(false);
                left.setWidth("18em");
                body.add(left);
            }
            body.add(words);
            body.setFlexGrow(1, words);
            if (details != null) {
                fill(words, entry, details);
            } else if (entry.details != null) {
                words.add(new Span(T.localized(LOG_IS_GONE)));
            }
            add(head, body);
        }

        private Span about(LogEntry entry, LogDetails details) {
            List<String> parts = new ArrayList<>();
            UI ui = UI.getCurrent();
            DateTimeFormatter format = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT, FormatStyle.MEDIUM);
            parts.add((ui == null ? format : format.withLocale(ui.getLocale())).format(Instant.ofEpochMilli(entry.at).atZone(ZoneId.systemDefault())));
            if (details != null) {
                if (details.model != null && !details.model.isBlank()) {
                    parts.add(details.model);
                }
                parts.add(T.localized(SECONDS).formatted(Math.max(1, Math.round(details.millis / 1000.0))));
                if (details.width > 0) {
                    parts.add(details.width + "×" + details.height);
                    parts.add("seed " + details.seed);
                }
            }
            Span about = new Span(String.join(" · ", parts));
            about.addClassName(CssStyles.HINT_TEXT);
            return about;
        }

        private void fill(VerticalLayout words, LogEntry entry, LogDetails details) {
            boolean drawn = details.answers.isEmpty() && details.width > 0;
            for (LogDetails.Answer answer : details.answers) {
                words.add(text(T.localized(REASONING), answer.reasoning.isEmpty() ? T.localized(NO_REASONING) : answer.reasoning, MangaStyles.LOG_REASONING));
                words.add(text(T.localized(ANSWER), readable(answer.text), MangaStyles.LOG_ANSWER));
                if (answer.error != null) {
                    words.add(mark(answer.error));
                }
            }
            if (details.error != null && details.answers.stream().noneMatch(answer -> details.error.equals(answer.error))) {
                words.add(mark(details.error));
            }
            VerticalLayout sent = new VerticalLayout();
            sent.setPadding(false);
            if (!entry.references.isEmpty() || entry.mask != null) {
                HorizontalLayout pictures = new HorizontalLayout();
                pictures.setWrap(true);
                for (int i = 0; i < entry.references.size(); i++) {
                    pictures.add(small(entry.references.get(i), T.localized(PICTURE_X).formatted(i + 1)));
                }
                if (entry.mask != null) {
                    pictures.add(small(entry.mask, T.localized(MARKED_PART)));
                }
                sent.add(pictures);
            }
            if (details.prompt != null) {
                sent.add(text(T.localized(ORDER), details.prompt, MangaStyles.LOG_ORDER));
            }
            if (drawn) {
                words.add(sent);
            } else if (sent.getComponentCount() > 0) {
                Details more = new Details(T.localized(WHAT_WAS_SENT), sent);
                more.setWidthFull();
                words.add(more);
            }
        }

        private Span mark(String error) {
            Span mark = new Span(error);
            mark.addClassName(MangaStyles.MARK);
            return mark;
        }

        private Component small(String uuid, String label) {
            Image picture = ComicDialog.picture(uuid, label);
            picture.addClassName(MangaStyles.LOG_PICTURE);
            Span name = new Span(label);
            name.addClassName(CssStyles.HINT_TEXT);
            return new Div(picture, name);
        }
    }
}
