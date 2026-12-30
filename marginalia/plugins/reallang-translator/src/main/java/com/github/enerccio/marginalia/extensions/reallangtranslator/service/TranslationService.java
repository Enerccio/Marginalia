package com.github.enerccio.marginalia.extensions.reallangtranslator.service;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.extensions.reallangtranslator.ReallangKind;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.BookSettings;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.GlossaryEntry;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.RealLanguage;
import com.github.enerccio.marginalia.extensions.reallangtranslator.store.RealStore;
import com.github.enerccio.marginalia.extensions.reallangtranslator.translate.*;
import com.github.enerccio.marginalia.extensions.translatorcommon.model.Speakers;
import com.github.enerccio.marginalia.extensions.translatorcommon.service.ModelClient;
import com.github.enerccio.marginalia.extensions.translatorcommon.service.ModelSelection;
import com.github.enerccio.marginalia.extensions.translatorcommon.service.RunProgress;
import com.github.enerccio.marginalia.extensions.translatorcommon.service.TranslationWriter;
import com.github.enerccio.marginalia.extensions.translatorcommon.translate.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;

/**
 * Translates the direct speech of a part into the language of the book: asks the model (one request for a part), checks the answer, writes the
 * translations into the text of the part (one edit, with a version in the history, not flagged as the author's) and makes a passage of every speech
 * with its English source ({@link TranslationWriter}).
 * <p>
 * The part is read as the model reads it (so a part that is translated already is translated again from its source). A run that asks the model and
 * is stopped or fails writes nothing.
 */
@Configurable
public class TranslationService {

    /** What came of a translation. */
    public enum Status {
        /** The speeches were written into the text. */
        TRANSLATED,
        /** The model found no speech in the language: nothing was changed. */
        NOTHING_TO_TRANSLATE,
        /** The book has no language, or the one it names is not in the library. */
        NO_LANGUAGE,
        /** There is no model for the request. */
        NO_MODEL,
        /** The part has no text. */
        EMPTY,
        /** The model did not answer in the expected form; nothing was changed. */
        BAD_ANSWER,
        /** The selection holds a translated speech already (or part of one); nothing was changed. */
        OVERLAPS,
        /** The part was changed since the selection was made; nothing was changed. */
        CHANGED
    }

    /**
     * @param status      what came of it
     * @param translated  how many speeches were written into the text
     * @param dropped     how many speeches of the answer could not be used (quote not found, another language, overlap)
     * @param wrongScript how many written speeches are not in the script the language asks for
     * @param note        what the user should know, may be empty
     * @param glossaryMisses how many written speeches write a name of the glossary another way than the glossary says
     * @param proposed    how many names the model chose a written form for and that were added to the glossary of the book as proposals
     */
    public record Outcome(Status status, int translated, int dropped, int wrongScript, String note, int glossaryMisses, int proposed) {

        public Outcome(Status status, int translated, int dropped, int wrongScript, String note) {
            this(status, translated, dropped, wrongScript, note, 0, 0);
        }

        static Outcome of(Status status, String note) {
            return new Outcome(status, 0, 0, 0, note);
        }
    }

    /**
     * What a quick translation came to. {@code status} is TRANSLATED when there is a text; the other fields are empty otherwise.
     */
    public record Quick(Status status, String text, String reading, String choice, String model, boolean wrongScript) {

        static Quick failed(Status status) {
            return new Quick(status, "", "", "", "", false);
        }
    }

    /** How much of the story before and after a selected sentence the model reads (characters). */
    private static final int AROUND = 400;

    /** How often the caller of {@link #translateLines} is asked whether it stopped. */
    private static final long STOP_POLL_MILLIS = 200;

    @Autowired
    private ManuscriptService manuscriptService;
    @Autowired
    private ChatMessageService chatMessageService;
    @Autowired
    private PartTextRegistry partTexts;
    @Autowired
    private SettingService settingService;

    private final TranslationWriter writer = new TranslationWriter(ReallangKind.ID);
    private final ModelClient modelClient = new ModelClient("reallang-translator");
    private final GlossaryService glossary;

    public TranslationService(GlossaryService glossary) {
        this.glossary = glossary;
    }

    /**
     * The part as it is stored now.
     */
    public ChatMessage find(ChatMessage part) throws Exception {
        return chatMessageService.find(part);
    }

    /**
     * The settings of the book as they apply now.
     */
    public BookSettings settings(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        return resolve(current != null ? current : manuscript);
    }

    /**
     * What applies to the book: the language, the automatic run, the model and the protocol are the inherited settings (the book's own, else a
     * folder's, else the user's), the number of earlier parts and the speakers are the book's own.
     */
    BookSettings resolve(Manuscript book) throws Exception {
        BookSettings settings = RealStore.readBook(book.getAttributes());
        settings.setLanguageId(StringUtils.trimToNull(manuscriptService.resolveExtension(book, RealInherited.LANGUAGE).value()));
        settings.setAuto(RealInherited.YES.equals(manuscriptService.resolveExtension(book, RealInherited.AUTO).value()));
        settings.setAiUuid(StringUtils.trimToNull(manuscriptService.resolveExtension(book, RealInherited.AI).value()));
        settings.setProtocolUuid(StringUtils.trimToNull(manuscriptService.resolveExtension(book, RealInherited.PROTOCOL).value()));
        return settings;
    }

    /**
     * The language of the library the book names, null when it names none or the language is gone.
     */
    public RealLanguage languageOf(BookSettings settings) throws Exception {
        UserSetting user = settingService.getOrCreate(UserSetting.class);
        return RealStore.find(user.getAttributes(), settings.getLanguageId());
    }

    /**
     * The languages of the library of the user.
     */
    public List<RealLanguage> library() throws Exception {
        return RealStore.readLibrary(settingService.getOrCreate(UserSetting.class).getAttributes());
    }

    /**
     * A language of the book with the speakers it has in this book.
     */
    public record BookLang(RealLanguage language, Speakers speakers) {
    }

    /**
     * The languages of the book that are in the library: the one it names first, then the others. A language that is gone from the library is left out.
     */
    public List<BookLang> languagesOf(BookSettings settings) throws Exception {
        UserSetting user = settingService.getOrCreate(UserSetting.class);
        List<BookLang> languages = new ArrayList<>();
        for (String id : settings.languageIds()) {
            RealLanguage language = RealStore.find(user.getAttributes(), id);
            if (language != null) {
                languages.add(new BookLang(language, settings.speakersOf(id)));
            }
        }
        return languages;
    }

    /**
     * The language of the book with this id; the first one for null.
     *
     * @throws IllegalArgumentException when the book does not have the language
     */
    private BookLang pick(List<BookLang> languages, String languageId) {
        if (languageId == null) {
            return languages.getFirst();
        }
        return languages.stream().filter(item -> item.language().getId().equals(languageId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("The book does not have that language"));
    }

    /**
     * Translates the speech of the part into every language of the book.
     */
    public Outcome translate(Manuscript manuscript, ChatMessage part) throws Exception {
        return translate(manuscript, part, null);
    }

    /**
     * Translates the speech of the part. A request is for one language, so a book with several languages takes one request for each, one after the
     * other: the next one reads the part as the model reads it, with the English of the speeches the first one translated, and leaves them translated.
     * With no language given every language of the book whose speakers may be in the part is asked for (the point of view and the characters present
     * decide; a part that names none asks for all of them).
     *
     * @param languageId the language to translate into (its id in the library), null for all of the book's
     * @throws IllegalArgumentException when the book does not have the language
     */
    public Outcome translate(Manuscript manuscript, ChatMessage part, String languageId) throws Exception {
        return translate(manuscript, part, languageId, RunScope.ALL);
    }

    /**
     * Translates the speeches of the part that are still in English and leaves the translated ones as they are: the part the model missed some
     * speeches of is finished, without translating each one by hand.
     *
     * @param languageId the language to translate into (its id in the library), null for all of the book's
     */
    public Outcome translateMissing(Manuscript manuscript, ChatMessage part, String languageId) throws Exception {
        return translate(manuscript, part, languageId, RunScope.MISSING);
    }

    /**
     * As {@link #translateMissing}, only for the speeches the range {@code [start, end)} of the part touches.
     *
     * @param expected the text of the part the range is in; the part must still have it
     */
    public Outcome translateMissingIn(Manuscript manuscript, ChatMessage part, String expected, int start, int end, String languageId) throws Exception {
        ChatMessage current = chatMessageService.find(part);
        if (current == null) {
            throw new IllegalArgumentException("The part does not exist");
        }
        String text = StringUtils.defaultString(expected);
        if (!text.equals(StringUtils.defaultString(current.getResponse()))) {
            return Outcome.of(Status.CHANGED, "The part was changed after the selection was made.");
        }
        int[] range = SelectionRange.trim(text, start, end);
        if (range[1] <= range[0]) {
            return Outcome.of(Status.EMPTY, "Nothing is selected.");
        }
        return translate(manuscript, part, languageId, RunScope.missingIn(range[0], range[1]));
    }

    private Outcome translate(Manuscript manuscript, ChatMessage part, String languageId, RunScope scope) throws Exception {
        Manuscript book = manuscriptService.find(manuscript);
        ChatMessage current = chatMessageService.find(part);
        if (book == null || current == null) {
            throw new IllegalArgumentException("The part does not exist");
        }
        BookSettings settings = resolve(book);
        List<BookLang> languages = languagesOf(settings);
        if (languages.isEmpty()) {
            return Outcome.of(Status.NO_LANGUAGE, settings.getLanguageId() == null ? "The book has no language." : "The language of the book is not in your library.");
        }
        if (languageId != null) {
            languages = List.of(pick(languages, languageId));
        } else if (languages.size() > 1) {
            List<String> names = Speakers.namesOf(current.getPovCharacter(), current.getPresentCharacters());
            languages = languages.stream().filter(item -> item.speakers().mayBeInvolved(names)).toList();
            if (languages.isEmpty()) {
                return new Outcome(Status.NOTHING_TO_TRANSLATE, 0, 0, 0, "");
            }
        }
        if (StringUtils.isBlank(writer.readOf(current).text())) {
            return Outcome.of(Status.EMPTY, "The part has no text.");
        }
        ModelSelection model = resolveModel(book, settings);
        if (model == null) {
            return Outcome.of(Status.NO_MODEL, "There is no model for the translation: the book has none and neither have your defaults.");
        }
        if (languages.size() == 1) {
            return pass(book, current, settings, languages.getFirst(), model, scope);
        }
        int translated = 0;
        int dropped = 0;
        int wrong = 0;
        int misses = 0;
        int proposed = 0;
        Outcome failure = null;
        for (BookLang language : languages) {
            // the part as the pass before it left it
            Outcome outcome = pass(book, chatMessageService.find(part), settings, language, model, scope);
            translated += outcome.translated();
            dropped += outcome.dropped();
            wrong += outcome.wrongScript();
            misses += outcome.glossaryMisses();
            proposed += outcome.proposed();
            if (outcome.status() != Status.TRANSLATED && outcome.status() != Status.NOTHING_TO_TRANSLATE && failure == null) {
                failure = new Outcome(outcome.status(), 0, 0, 0, language.language().getName() + ": " + outcome.note());
            }
        }
        if (translated > 0) {
            String note = wrong > 0 ? wrong + " translation(s) are not in the script the language asks for." : "";
            if (failure != null) {
                note = (note + " " + failure.note()).strip();
            }
            return new Outcome(Status.TRANSLATED, translated, dropped, wrong, note, misses, proposed);
        }
        return failure != null ? failure : new Outcome(Status.NOTHING_TO_TRANSLATE, 0, dropped, 0, "");
    }

    /**
     * One request for one language of the book, and the write of its speeches.
     */
    private Outcome pass(Manuscript book, ChatMessage current, BookSettings settings, BookLang bookLang, ModelSelection model, RunScope scope) throws Exception {
        RealLanguage language = bookLang.language();
        // the text the model reads: a part that is translated already is translated again from its English (the other languages too)
        Reverse.Result read = writer.readOf(current);
        String source = read.text();
        if (StringUtils.isBlank(source)) {
            return Outcome.of(Status.EMPTY, "The part has no text.");
        }
        // the speeches of the other languages stay translated, and nothing of this answer may land on them
        List<TranslationPlan.Accepted> carried = writer.carried(current, read, language.getId(), scope.missingOnly());
        int[] window = scope.window(read.model());
        // a run that writes only the missing speeches shows the model the part as it is stored: the speeches that are translated already are
        // not asked for again (the model would translate them and the plugin would throw the answer away)
        String shown = scope.shown(read.model());
        boolean translated = scope.showsStored(read.model());

        List<GlossaryEntry> names = glossary.active(book, language);
        TranslationPrompt.Request request = TranslationPrompt.build(language, names, bookLang.speakers(), shown, scene(book, current, settings), translated);
        TranslationAnswer answer = TranslationAnswer.parse(modelClient.ask(model, book, request.system(), request.user()));
        if (answer == null) {
            return Outcome.of(Status.BAD_ANSWER, "The model did not answer in the expected form.");
        }
        AnswerChecker.Checked checked = AnswerChecker.check(shown, answer, language, names);
        // the ranges of the answer are in the text that was shown; the plan and the window are in the text the model reads
        Map<AnswerChecker.Item, int[]> ranges = new IdentityHashMap<>();
        checked.accepted().forEach(item -> ranges.put(item, scope.inModel(read.model(), item.start(), item.end())));
        List<AnswerChecker.Item> usable = checked.accepted().stream().filter(item -> !TranslationWriter.overlapsAny(carried, ranges.get(item)[0], ranges.get(item)[1]))
                .filter(item -> RunScope.admits(window, ranges.get(item)[0], ranges.get(item)[1])).toList();
        List<TranslationPlan.Accepted> accepted = new ArrayList<>(usable.stream().map(item -> new TranslationPlan.Accepted(item.speech(), ranges.get(item)[0], ranges.get(item)[1])).toList());
        accepted.addAll(carried);
        TranslationPlan plan = TranslationPlan.make(source, accepted);
        int dropped = (int) checked.speeches().stream().filter(item -> !item.accepted()).count() + (checked.accepted().size() - usable.size());
        if (plan.translatedCount() == 0 || scope.missingOnly() && usable.isEmpty()) {
            return new Outcome(Status.NOTHING_TO_TRANSLATE, 0, dropped, 0, "");
        }
        Map<Speech, String> readings = new IdentityHashMap<>();
        usable.forEach(item -> readings.put(item.speech(), StringUtils.defaultString(item.entry().reading()).strip()));
        writer.write(book, current, plan, read, language.getId(), model.ai().getName(),
                (span, planned) -> span.setReading(readings.getOrDefault(planned.speech(), "")));
        int wrong = (int) usable.stream().filter(item -> item.script() != null).count();
        int misses = (int) usable.stream().filter(item -> !item.glossary().isEmpty()).count();
        int proposed = glossary.propose(book, language, answer.names(), source).size();
        String note = (wrong > 0 ? wrong + " translation(s) are not in the script the language asks for. " : "")
                + (misses > 0 ? misses + " translation(s) write a name of the glossary another way than the glossary says. " : "")
                + (proposed > 0 ? proposed + " name(s) were added to the glossary of the book to look at." : "");
        return new Outcome(Status.TRANSLATED, scope.missingOnly() ? usable.size() : plan.translatedCount(), dropped, wrong, note.strip(), misses, proposed);
    }

    /**
     * Puts the English back into the part: every translated speech the author did not edit is its source again and its passage is gone. The history
     * keeps the translated version. A part with no translated speech is not touched.
     */
    public TranslationWriter.Reverted revert(Manuscript manuscript, ChatMessage part) throws Exception {
        return revert(manuscript, part, null);
    }

    /**
     * Puts the English back for the speeches of one language of the book, the speeches of the other languages stay translated.
     *
     * @param languageId the language (its id), null for all of them
     */
    public TranslationWriter.Reverted revert(Manuscript manuscript, ChatMessage part, String languageId) throws Exception {
        Manuscript book = manuscriptService.find(manuscript);
        ChatMessage current = chatMessageService.find(part);
        if (book == null || current == null) {
            throw new IllegalArgumentException("The part does not exist");
        }
        Reverse.Result read = writer.readOf(current);
        return languageId == null ? writer.revert(book, current, read) : writer.revert(book, current, read, languageId);
    }

    private TranslationPrompt.Scene scene(Manuscript book, ChatMessage part, BookSettings settings) throws Exception {
        List<String> earlier = new ArrayList<>();
        if (settings.getContextParts() > 0) {
            List<ChatMessage> branch = chatMessageService.getBranchFromLeaf(part);
            int index = branch.size() - 1;
            for (int i = 0; i < branch.size(); i++) {
                if (branch.get(i).getId().equals(part.getId())) {
                    index = i;
                    break;
                }
            }
            List<ChatMessage> before = branch.subList(Math.max(0, index - settings.getContextParts()), index);
            earlier.addAll(partTexts.forModel(before));
        }
        return new TranslationPrompt.Scene(StringUtils.defaultString(part.getPovCharacter()), StringUtils.defaultString(part.getPresentCharacters()), earlier);
    }

    /**
     * Translates one sentence the author selected (typically one written by hand) into the language: the model translates it, the sentence is
     * replaced by the translation in the text of the part, and a passage keeps the English it was, like the speeches of a translated part. A selection
     * that holds a translated speech is refused.
     *
     * @param expected the text of the part the range is in; the part must still have it
     * @param start    first character of the selection in {@code expected}
     * @param end      end of the selection (exclusive)
     */
    public Outcome translateSelection(Manuscript manuscript, ChatMessage part, String expected, int start, int end) throws Exception {
        return translateSelection(manuscript, part, expected, start, end, null);
    }

    /**
     * Translates the selected sentence into one language of the book.
     *
     * @param languageId the language (its id), null for the first one of the book
     * @throws IllegalArgumentException when the book does not have the language
     */
    public Outcome translateSelection(Manuscript manuscript, ChatMessage part, String expected, int start, int end, String languageId) throws Exception {
        Manuscript book = manuscriptService.find(manuscript);
        ChatMessage current = chatMessageService.find(part);
        if (book == null || current == null) {
            throw new IllegalArgumentException("The part does not exist");
        }
        String text = StringUtils.defaultString(expected);
        if (!text.equals(StringUtils.defaultString(current.getResponse()))) {
            return Outcome.of(Status.CHANGED, "The part was changed after the selection was made.");
        }
        int[] range = SelectionRange.trim(text, start, end);
        if (range[1] <= range[0]) {
            return Outcome.of(Status.EMPTY, "Nothing is selected.");
        }
        BookSettings settings = resolve(book);
        List<BookLang> languages = languagesOf(settings);
        if (languages.isEmpty()) {
            return Outcome.of(Status.NO_LANGUAGE, "The book has no language.");
        }
        BookLang chosen = pick(languages, languageId);
        RealLanguage language = chosen.language();
        ModelSelection model = resolveModel(book, settings);
        if (model == null) {
            return Outcome.of(Status.NO_MODEL, "There is no model for the translation.");
        }
        Reverse.Result read = writer.readOf(current);
        if (writer.overlaps(current, range[0], range[1])) {
            return Outcome.of(Status.OVERLAPS, "The selection holds a translated speech.");
        }
        String english = text.substring(range[0], range[1]);
        StringBuilder who = new StringBuilder();
        if (StringUtils.isNotBlank(current.getPovCharacter())) {
            who.append("Point of view: ").append(current.getPovCharacter().strip()).append(". ");
        }
        if (StringUtils.isNotBlank(current.getPresentCharacters())) {
            who.append("Characters present: ").append(current.getPresentCharacters().strip()).append('.');
        }
        String around = text.substring(Math.max(0, range[0] - AROUND), range[0]) + "[[" + english + "]]"
                + text.substring(range[1], Math.min(text.length(), range[1] + AROUND));
        TranslationPrompt.Request request = QuickTranslation.build(language, glossary.active(book, language), chosen.speakers(), english, who.toString().strip(), around);
        QuickTranslation.Answer answer = QuickTranslation.parse(modelClient.ask(model, book, request.system(), request.user()));
        if (answer == null) {
            return Outcome.of(Status.BAD_ANSWER, "The model did not answer in the expected form.");
        }
        ChatMessage saved = writer.writeSelection(book, current, text, range[0], range[1], answer.text(), language.getId(), model.ai().getName(), read,
                span -> span.setReading(answer.reading()));
        if (saved == null) {
            return Outcome.of(Status.CHANGED, "The part was changed while it was being translated.");
        }
        int wrong = ScriptCheck.problem(language.getScript(), answer.text()) == null ? 0 : 1;
        return new Outcome(Status.TRANSLATED, 1, 0, wrong, wrong > 0 ? "The translation is not in the script the language asks for." : "");
    }

    /**
     * Translates a text for the author; nothing is written.
     *
     * @param context who says it, to whom, in what situation; may be empty
     */
    public Quick quickTranslate(Manuscript manuscript, String text, String context) throws Exception {
        return quickTranslate(manuscript, text, context, null);
    }

    /**
     * Translates a text into one language of the book; nothing is written.
     *
     * @param languageId the language (its id), null for the first one of the book
     * @throws IllegalArgumentException when the book does not have the language
     */
    public Quick quickTranslate(Manuscript manuscript, String text, String context, String languageId) throws Exception {
        Manuscript book = manuscriptService.find(manuscript);
        if (book == null) {
            throw new IllegalArgumentException("The book does not exist");
        }
        if (StringUtils.isBlank(text)) {
            return Quick.failed(Status.EMPTY);
        }
        BookSettings settings = resolve(book);
        List<BookLang> languages = languagesOf(settings);
        if (languages.isEmpty()) {
            return Quick.failed(Status.NO_LANGUAGE);
        }
        BookLang chosen = pick(languages, languageId);
        RealLanguage language = chosen.language();
        ModelSelection model = resolveModel(book, settings);
        if (model == null) {
            return Quick.failed(Status.NO_MODEL);
        }
        TranslationPrompt.Request request = QuickTranslation.build(language, glossary.active(book, language), chosen.speakers(), text, context, null);
        QuickTranslation.Answer answer = QuickTranslation.parse(modelClient.ask(model, book, request.system(), request.user()));
        if (answer == null) {
            return Quick.failed(Status.BAD_ANSWER);
        }
        boolean wrong = ScriptCheck.problem(language.getScript(), answer.text()) != null;
        return new Quick(Status.TRANSLATED, answer.text(), answer.reading(), answer.choice(), model.ai().getName(), wrong);
    }

    /**
     * Translates lines of the book (narration and speech) into a language of the library, whether the book has that language or not; nothing is written. One
     * request, with the model, the protocol and the glossary the book has for the translation.
     *
     * @param before  the lines before, with their translation; may be empty
     * @param stopped asked while the request goes; a request that was stopped ends with a {@link CancellationException}
     * @param chunks  told what the model writes as it comes ({@code true}: its reasoning), null for nobody
     * @return the translations in the order of the lines, null for a line the model left out
     * @throws IllegalArgumentException when the language is not in the library
     * @throws IllegalStateException    when there is no model for the request
     */
    public List<String> translateLines(Manuscript manuscript, String languageId, List<LinesTranslation.Line> before, List<LinesTranslation.Line> lines,
                                       BooleanSupplier stopped, BiConsumer<Boolean, String> chunks) throws Exception {
        if (lines.isEmpty()) {
            return List.of();
        }
        Manuscript book = manuscriptService.find(manuscript);
        if (book == null) {
            throw new IllegalArgumentException("The book does not exist");
        }
        RealLanguage language = RealStore.find(settingService.getOrCreate(UserSetting.class).getAttributes(), languageId);
        if (language == null) {
            throw new IllegalArgumentException("The language is not in the library of the Real Language Translator");
        }
        BookSettings settings = resolve(book);
        ModelSelection model = resolveModel(book, settings);
        if (model == null) {
            throw new IllegalStateException("There is no model for the translation: the book has none and neither have your defaults");
        }
        TranslationPrompt.Request request = LinesTranslation.build(language, glossary.active(book, language), settings.speakersOf(languageId), before, lines);
        RunProgress progress = new RunProgress(chunks == null ? null : new RunProgress.Listener() {
            @Override
            public void requestStarted() {
            }

            @Override
            public void chunk(boolean reasoning, String text) {
                chunks.accept(reasoning, text);
            }
        });
        // the request blocks this thread, so the question whether the caller stopped is asked by another one
        AtomicBoolean over = new AtomicBoolean();
        Thread watch = stopped == null ? null : Thread.ofVirtual().name("reallang-lines-stop").start(() -> {
            try {
                while (!over.get()) {
                    if (stopped.getAsBoolean()) {
                        progress.stop();
                        return;
                    }
                    Thread.sleep(STOP_POLL_MILLIS);
                }
            } catch (InterruptedException e) {
                // the request is over
            }
        });
        try (RunProgress.Binding _ = progress.bind()) {
            return LinesTranslation.parse(modelClient.ask(model, book, request.system(), request.user()), lines.size());
        } finally {
            over.set(true);
            if (watch != null) {
                watch.interrupt();
            }
        }
    }

    /**
     * The model and the protocol of the book's settings of this plugin, else the book's, else the defaults of the user; null when there is none.
     */
    ModelSelection resolveModel(Manuscript book, BookSettings settings) throws Exception {
        return modelClient.choose(settings.getAiUuid(), settings.getProtocolUuid(), book);
    }
}
