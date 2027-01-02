package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptTemplates;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.BubbleSize;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.FrontView;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.MarkedPart;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PageLayout;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PersonMask;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PictureStrip;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PoseSketch;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.ScriptPages;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.SheetSize;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * Makes the pages on a worker thread: the plans of all pages, then all drawings, all checks, the corrections and at last the places of the texts. The work goes in
 * batches of one kind, because the language model and the image model often don't fit on the GPU together; the request of the one is over before the other
 * starts. After every step the book is saved, so a run that is stopped goes on where it was.
 */
public class ComicRunner {

    /** The language models; an answer that can't be had throws. */
    public interface Models {

        enum Job {
            PLAN(false), CHECK(true), CHECK_SHEET(true), BUBBLES(false), POSES(false), STEPS(false), DESCRIBE(true);

            /** Whether it is for the model that looks at the pictures. */
            final boolean looks;

            Job(boolean looks) {
                this.looks = looks;
            }
        }

        /** @param said gets every answer with the reasoning, also one that can't be used */
        <T> T ask(Job job, String prompt, List<byte[]> pictures, Class<T> answer, Consumer<LogDetails.Answer> said) throws Exception;

        /** The name of the model of the job, for the log. */
        String name(Job job);

        /** Whether the model of the job reads pictures. */
        boolean seesPictures(Job job);
    }

    /** A picture to draw; the references are their bytes. With a mask only its white part of the first reference is drawn again. */
    public record Picture(String prompt, List<byte[]> references, int width, int height, long seed, byte[] mask) {

        Picture(String prompt, List<byte[]> references, int width, int height, long seed) {
            this(prompt, references, width, height, seed, null);
        }
    }

    /** The image backends. */
    public interface Drawing {

        /** The backend that draws the panel; for null the one of the panels that have none of their own. */
        String backend(ComicPanel panel);

        /** The name of the backend, for the log. */
        String name(boolean sheets, String backend);

        /** How many reference pictures the backend of the panel takes. */
        int references(ComicPanel panel);

        /** Whether it can add one person after the other to a picture. */
        boolean steps(ComicPanel panel);

        /**
         * Draws until {@code next} gives null.
         *
         * @param sheets on the backend of the sheets, whatever {@code backend} is
         * @param done gets the picture, or null and what went wrong; called before the next one is asked for
         */
        void draw(boolean sheets, String backend, Supplier<Picture> next, BiConsumer<byte[], String> done) throws Exception;
    }

    /** The pages as they are stored, and their pictures. */
    public interface Store {

        ComicData load() throws Exception;

        void update(Consumer<ComicData> change) throws Exception;

        byte[] read(String uuid) throws Exception;

        String store(byte[] picture) throws Exception;

        /** Stores the texts of a step of the log. */
        String storeText(String json) throws Exception;
    }

    /** What it does now, for the author: called on the thread of the work. */
    public interface Progress {

        void doing(String what);

        /** Something was stored. */
        void changed();
    }

    /** So many pictures in a row that failed end the run: the server is not there. */
    private static final int FAILURES = 3;

    private final Store store;
    private final Models models;
    private final Drawing drawing;
    private final ComicSettings settings;
    private final PromptTemplates templates;
    private final Progress progress;
    private final BooleanSupplier stop;
    private final boolean checking;
    private final WorkLog log;
    /** The picture that is drawn now and since when, and on which backend. */
    private Picture asked;
    private long askedAt;
    private String askedOn;
    /** The entry of the last question to a language model, null when there is none. */
    private String lastEntry;

    /** The panels that failed in this run: not tried again in it. */
    private final Set<String> failed = new HashSet<>();
    /** The panels that are drawn in steps, by their ids. Not stored: a run that is stopped begins such a panel anew. */
    private final Map<String, Steps> steps = new HashMap<>();
    private int failuresInARow;
    /** An error of a callback, thrown when the drawing is over. */
    private Exception broken;

    public ComicRunner(Store store, Models models, Drawing drawing, ComicSettings settings, PromptTemplates templates, Progress progress, BooleanSupplier stop) {
        this.store = store;
        this.models = models;
        this.drawing = drawing;
        this.settings = settings;
        this.templates = templates;
        this.progress = progress;
        this.stop = stop;
        this.log = new WorkLog(store, settings.log);
        // a model without eyes would only guess
        this.checking = settings.check && models.seesPictures(Models.Job.CHECK);
    }

    public static long newSeed() {
        return ThreadLocalRandom.current().nextLong(1, 1L << 48);
    }

    // --- the sheets ---

    private record Sheet(ComicCharacter character, ComicOutfit outfit) {
    }

    /**
     * Draws the sheets of the outfits, also of those that have one, checks them and corrects them or draws them again. The first sheet of a character is drawn
     * from the text; the other outfits after it by the backend of the panels, which keeps the face, and only when it is finished.
     */
    public void drawSheets(Collection<String> outfitIds) throws Exception {
        List<SheetJob> fromText = new ArrayList<>();
        List<SheetJob> fromSheet = new ArrayList<>();
        for (ComicCharacter character : store.load().characters) {
            boolean face = character.anySheet() != null;
            for (ComicOutfit outfit : character.outfits) {
                if (!outfitIds.contains(outfit.id) || character.lookIn(outfit).isEmpty() && !isDrawnAfterReference(outfit)) {
                    continue;
                }
                if (!face || !isDrawnAfterAnother(character, outfit)) {
                    fromText.add(new SheetJob(outfit, false, isDrawnAfterReference(outfit), PanelWork.DRAW));
                    face = true;
                } else {
                    SheetJob job = new SheetJob(outfit, false, true, PanelWork.DRAW);
                    job.afterAnother = true;
                    fromSheet.add(job);
                }
            }
        }
        finish(fromText);
        finish(fromSheet);
    }

    /** Whether the sheet is drawn after the sheet of another outfit, when there is one. */
    private boolean isDrawnAfterAnother(ComicCharacter character, ComicOutfit outfit) {
        // the usual outfit again is another try at the character
        boolean again = outfit == character.usual() && outfit.sheet != null;
        boolean onlyOne = outfit.sheet != null && character.outfits.stream().noneMatch(other -> other != outfit && other.sheet != null);
        return drawing.references(null) >= 1 && !again && !onlyOne && (!outfit.clothes.isBlank() || isDrawnAfterReference(outfit));
    }

    private boolean isDrawnAfterReference(ComicOutfit outfit) {
        return outfit.reference != null && drawing.references(null) >= 1;
    }

    /** Has a model look at the reference picture of an outfit and say what it shows. Null when there is no picture. */
    public ComicAnswers.Described describe(String outfitId) throws Exception {
        if (!models.seesPictures(Models.Job.DESCRIBE)) {
            throw new IllegalStateException(T.localized(THE_CHECKING_MODEL_IS_BLIND));
        }
        Sheet sheet = sheet(store.load(), outfitId);
        if (sheet == null || sheet.outfit.reference == null) {
            return null;
        }
        progress.doing(T.localized(LOOKING_AT_THE_PICTURE));
        // not a picture of a step: it is no sheet that could be used
        return ask(data -> sheet(data, outfitId) == null ? null : sheet(data, outfitId).outfit.sheetLog, LogEntry.Kind.DESCRIBE, null, Models.Job.DESCRIBE,
                ComicPrompts.describe(sheet.character, sheet.outfit), List.of(reference(sheet.outfit)), ComicAnswers.Described.class);
    }

    private byte[] reference(ComicOutfit outfit) throws Exception {
        byte[] picture = store.read(outfit.reference);
        log.knows(picture, outfit.reference);
        return picture;
    }

    /** Draws the backs of the outfits after their sheets, on the backend of the panels; an outfit without a sheet is left out. */
    public void drawBacks(Collection<String> outfitIds) throws Exception {
        if (drawing.references(null) < 1) {
            throw new IllegalStateException(T.localized(BACK_NEEDS_REFERENCES));
        }
        List<SheetJob> jobs = new ArrayList<>();
        store.load().characters.forEach(character -> character.outfits.stream().filter(outfit -> outfitIds.contains(outfit.id) && outfit.sheet != null)
                .forEach(outfit -> jobs.add(new SheetJob(outfit, true, true, PanelWork.DRAW))));
        finish(jobs);
    }

    /** Checks a sheet, or a back view, and corrects it or draws it again as after drawing it. */
    public void checkSheet(String outfitId, boolean back) throws Exception {
        if (!models.seesPictures(Models.Job.CHECK_SHEET)) {
            throw new IllegalStateException(T.localized(THE_CHECKING_MODEL_IS_BLIND));
        }
        Sheet sheet = sheet(store.load(), outfitId);
        if (sheet == null || sheet.outfit.picture(back) == null) {
            return;
        }
        boolean afterAnother = !back && isDrawnAfterAnother(sheet.character, sheet.outfit);
        SheetJob job = new SheetJob(sheet.outfit, back, back || afterAnother || isDrawnAfterReference(sheet.outfit), PanelWork.CHECK);
        job.afterAnother = afterAnother;
        job.asked = true;
        if (sheet.character.lookIn(sheet.outfit).isEmpty() && !isDrawnAfterReference(sheet.outfit) || back && (drawing.references(null) < 1 || sheet.outfit.sheet == null)) {
            // it can't be drawn
            job.onlyTell();
        }
        finish(List.of(job));
    }

    /** Goes on with a sheet, or a back view, with a note of the author for the checks and the tries: as after drawing it. A blank one removes the note. */
    public void refineSheet(String outfitId, boolean back, String note) throws Exception {
        store.update(data -> onOutfit(data, outfitId, outfit -> outfit.state(back).note = note));
        if (!note.isBlank() && !models.seesPictures(Models.Job.CHECK_SHEET)) {
            // nobody looks at it: the note is the correction
            correctSheet(outfitId, back, note, null);
        } else {
            checkSheet(outfitId, back);
        }
    }

    /**
     * Changes something in a sheet or a back view. What the check finds then is only told: the author chose this.
     *
     * @param mask white where it is drawn again, null for the whole picture
     */
    public void correctSheet(String outfitId, boolean back, String what, byte[] mask) throws Exception {
        Sheet sheet = sheet(store.load(), outfitId);
        if (sheet == null || sheet.outfit.picture(back) == null) {
            return;
        }
        if (drawing.references(null) < 1) {
            throw new IllegalStateException(T.localized(CORRECTING_NEEDS_REFERENCES));
        }
        SheetJob job = new SheetJob(sheet.outfit, back, true, PanelWork.CHANGE);
        job.tries.change = what;
        job.mask = mask;
        job.onlyTell();
        finish(List.of(job));
    }

    private static Sheet sheet(ComicData data, String outfitId) {
        for (ComicCharacter character : data.characters) {
            for (ComicOutfit outfit : character.outfits) {
                if (outfit.id.equals(outfitId)) {
                    return new Sheet(character, outfit);
                }
            }
        }
        return null;
    }

    /** Draws, checks and corrects until nothing is left to do, all of one kind together like the panels. */
    private void finish(List<SheetJob> jobs) throws Exception {
        while (!stop.getAsBoolean() && jobs.stream().anyMatch(job -> job.tries.work != PanelWork.NOTHING)) {
            drawSheets(jobs.stream().filter(job -> job.tries.work == PanelWork.DRAW && !job.fromPicture).toList(), true);
            drawSheets(jobs.stream().filter(job -> job.tries.work == PanelWork.CHANGE || job.tries.work == PanelWork.DRAW && job.fromPicture).toList(), false);
            checkSheets(jobs.stream().filter(job -> job.tries.work == PanelWork.CHECK).toList());
        }
    }

    private void drawSheets(List<SheetJob> jobs, boolean fromText) throws Exception {
        if (jobs.isEmpty() || stop.getAsBoolean()) {
            return;
        }
        List<SheetJob> todo = new ArrayList<>(jobs);
        SheetJob[] current = new SheetJob[1];
        // the picture the marked part is put into
        byte[][] old = new byte[1][];
        draw(fromText, drawing.backend(null), () -> {
            while (!todo.isEmpty()) {
                SheetJob job = todo.removeFirst();
                PanelWork work = job.tries.work;
                // whatever comes of it, it is not drawn twice
                job.tries.work = PanelWork.NOTHING;
                // read again: the sheet it is drawn after may be of this run, and the author may have removed the outfit
                Sheet sheet = sheet(store.load(), job.outfit);
                if (sheet == null || job.back && sheet.outfit.sheet == null) {
                    continue;
                }
                current[0] = job;
                progress.doing(T.localized(job.back ? DRAWING_THE_BACK : DRAWING_THE_SHEET).formatted(nameOf(sheet), jobs.size() - todo.size(), jobs.size()));
                if (work == PanelWork.CHANGE) {
                    old[0] = store.read(job.tries.picture);
                    return changed(job, old[0]);
                }
                Picture picture = drawn(job, sheet);
                return new Picture(picture.prompt() + ComicPanel.asOrder(sheet.outfit.state(job.back).note), picture.references(), picture.width(), picture.height(), picture.seed());
            }
            return null;
        }, (picture, error) -> {
            SheetJob job = current[0];
            if (picture == null) {
                logDrawn(ofSheet(job), kindOf(job), null, null, error);
                throw new IllegalStateException(error);
            }
            boolean good = job.staysGood();
            LogEntry.Kind kind = kindOf(job);
            byte[] result = job.mask == null ? picture : MarkedPart.paste(old[0], picture, job.mask);
            job.tries.newPicture(store.store(result));
            job.tries.good = good;
            job.tries.work = (checking || job.asked) && !good ? PanelWork.CHECK : PanelWork.NOTHING;
            job.mask = null;
            store.update(data -> onOutfit(data, job.outfit, job::show));
            logDrawn(ofSheet(job), kind, result, job.tries.picture, null);
            progress.changed();
        });
    }

    /** A correction is an order with words of the check or the author. */
    private static LogEntry.Kind kindOf(SheetJob job) {
        return job.tries.change == null ? LogEntry.Kind.DRAW : LogEntry.Kind.CORRECT;
    }

    private static String nameOf(Sheet sheet) {
        return sheet.character.name + (sheet.character.outfits.size() < 2 || sheet.outfit.name.isBlank() ? "" : " (" + sheet.outfit.name + ")");
    }

    /** One figure: as high as on a sheet, and as wide as it needs. */
    private SheetSize sizeOf(boolean back) {
        return new SheetSize(back ? Math.max(64, settings.sheetWidth * 4 / 7 / 16 * 16) : settings.sheetWidth, settings.sheetHeight);
    }

    private Picture drawn(SheetJob job, Sheet sheet) throws Exception {
        SheetSize size = sizeOf(job.back);
        if (job.back) {
            return new Picture(ComicPrompts.back(sheet.character, sheet.outfit), List.of(FrontView.of(store.read(sheet.outfit.sheet))), size.width(), size.height(), newSeed());
        }
        String face = job.afterAnother ? otherSheet(sheet) : null;
        if (isDrawnAfterReference(sheet.outfit)) {
            byte[] reference = reference(sheet.outfit);
            // with room for one picture only, the one the author chose
            return face == null || drawing.references(null) < 2
                    ? new Picture(ComicPrompts.afterReference(sheetOrder(sheet)), List.of(reference), size.width(), size.height(), newSeed())
                    : new Picture(ComicPrompts.outfitAfterReference(sheet.character, sheet.outfit), List.of(store.read(face), reference), size.width(), size.height(), newSeed());
        }
        return new Picture(face == null ? sheetOrder(sheet) : ComicPrompts.outfit(sheet.character, sheet.outfit), face == null ? List.of() : List.of(store.read(face)),
                size.width(), size.height(), newSeed());
    }

    private Picture changed(SheetJob job, byte[] picture) throws Exception {
        SheetSize size = SheetSize.of(picture, sizeOf(job.back));
        String prompt = ComicPrompts.changeSheet(job.back, job.mask == null ? "" : MarkedPart.where(job.mask), job.tries.change);
        // the mask and its picture have the size that is drawn
        return new Picture(prompt, List.of(size.fit(picture)), size.width(), size.height(), newSeed(), job.mask == null ? null : size.fit(job.mask));
    }

    private String sheetOrder(Sheet sheet) {
        return ComicPrompts.sheet(templates, orElse(settings.sheetPrompt, ComicPrompts.SHEET), sheet.character, sheet.outfit);
    }

    /** The sheet of another outfit, null when there is none. */
    private static String otherSheet(Sheet sheet) {
        return sheet.character.outfits.stream().filter(other -> other != sheet.outfit && other.sheet != null).map(other -> other.sheet).findFirst().orElse(null);
    }

    private void checkSheets(List<SheetJob> jobs) throws Exception {
        for (int i = 0; i < jobs.size() && !stop.getAsBoolean(); i++) {
            SheetJob job = jobs.get(i);
            job.tries.work = PanelWork.NOTHING;
            Sheet sheet = sheet(store.load(), job.outfit);
            String checked = job.tries.picture;
            if (sheet == null || !checked.equals(sheet.outfit.picture(job.back))) {
                // the author did something with it meanwhile
                continue;
            }
            progress.doing(T.localized(CHECKING_THE_SHEETS).formatted(i + 1, jobs.size()));
            // what it has to fit to, before the checked one
            String model = job.back ? sheet.outfit.sheet : sheet.outfit == sheet.character.usual() ? null : otherSheet(sheet);
            boolean after = !job.back && isDrawnAfterReference(sheet.outfit);
            String pictures = after ? withReference(model != null) : model == null ? "The picture is the character sheet to check."
                    : job.back ? "Picture 1 is the character sheet. Picture 2 is the one to check: the same person from behind."
                    : "Picture 1 is the sheet of the same person in another outfit: the face, the hair, the age and the build have to be the same, the clothes are others on purpose. "
                    + "Picture 2 is the character sheet to check.";
            try {
                ComicAnswers.SheetCheck check = ask(ofSheet(job), LogEntry.Kind.CHECK, checked, Models.Job.CHECK_SHEET, ComicPrompts.withNote(ComicPrompts.checkSheet(templates, orElse(settings.sheetCheckPrompt, ComicPrompts.SHEET_CHECK),
                        pictures, job.back ? ComicPrompts.back(sheet.character, sheet.outfit) : sheetOrder(sheet)), sheet.outfit.state(job.back).note),
                        pictures(Stream.of(model, after ? sheet.outfit.reference : null, checked).filter(Objects::nonNull).toList()), ComicAnswers.SheetCheck.class);
                ComicAnswers.Check judged = asCheck(check, sheet.character.name.strip());
                judge(job.tries, judged, List.of(), settings.rounds);
                String entry = lastEntry;
                if (job.tries.work == PanelWork.CHANGE && drawing.references(null) < 1) {
                    job.tries.work = PanelWork.DRAW;
                    job.tries.change = null;
                }
                store.update(data -> onOutfit(data, job.outfit, outfit -> {
                    if (checked.equals(outfit.picture(job.back))) {
                        job.show(outfit);
                    }
                    WorkLog.conclude(outfit.log(job.back), entry, verdict(job.tries, checked), problems(judged));
                }));
            } catch (Exception e) {
                if (stop.getAsBoolean()) {
                    return;
                }
                MangaGeneratorLog.get().warn("Checking a sheet failed: {}", e.getMessage(), e);
                store.update(data -> onOutfit(data, job.outfit, outfit -> outfit.state(job.back).error = message(e)));
            }
            progress.changed();
        }
    }

    /** What the checking model is sent when the author gave a picture of the outfit. */
    private static String withReference(boolean andAnotherSheet) {
        String reference = " shows the person the sheet was drawn after. Compare the two first: whoever is on the sheet has to be recognised as this person, with the same sex, age, build, face, "
                + "hair colour and haircut and, as far as they are seen, the same clothes; somebody else is a mistake, a POSE, also when the order leaves it open. Pose, framing, background, light and "
                + "drawing style are others on purpose, and so is what the order expressly describes in another way. ";
        return andAnotherSheet ? "Picture 1 is the sheet of the same person in another outfit: the face, the hair, the age and the build have to be the same, the clothes are others on purpose. "
                + "Picture 2" + reference + "Picture 3 is the character sheet to check." : "Picture 1" + reference + "Picture 2 is the character sheet to check.";
    }

    /** The answer as one about a panel. A hand too many is a mistake whatever the model makes of it. */
    private static ComicAnswers.Check asCheck(ComicAnswers.SheetCheck check, String name) {
        ComicAnswers.Check plain = withoutContradiction(new ComicAnswers.Check(List.of(), check.problems(), check.ok(), check.mistake(), check.fix()));
        List<String> hands = new ArrayList<>();
        for (ComicAnswers.Figure figure : check.figures() == null ? List.<ComicAnswers.Figure>of() : check.figures()) {
            long count = figure == null || figure.hands() == null ? 0 : figure.hands().stream().filter(hand -> hand != null && !hand.isBlank()).count();
            if (count > 2) {
                hands.add(T.localized(HAS_TOO_MANY_HANDS).formatted(name, count));
            }
        }
        return withPeople(plain, hands);
    }

    private static void onOutfit(ComicData data, String id, Consumer<ComicOutfit> change) {
        Sheet sheet = sheet(data, id);
        if (sheet != null) {
            change.accept(sheet.outfit);
        }
    }

    // --- the pages ---

    /** Plans the pages that have no plan. */
    public void plan(Collection<String> pageIds) throws Exception {
        List<ComicPage> todo = store.load().pages.stream().filter(page -> pageIds.contains(page.id) && page.panels.isEmpty()).toList();
        for (int i = 0; i < todo.size() && !stop.getAsBoolean(); i++) {
            ComicPage page = todo.get(i);
            progress.doing(T.localized(PLANNING_THE_PAGE).formatted(i + 1, todo.size()));
            // read again: the page before may have brought new places
            ComicData data = store.load();
            int count = Math.max(1, new ScriptPages.ScriptPage(page.title, page.script).panels());
            String layout = PageLayout.fitting(page.layout, count);
            List<ComicCharacter> seen = models.seesPictures(Models.Job.PLAN) ? data.characters.stream().filter(character -> character.isUsable() && character.anySheet() != null
                    && character.isIn(page.script)).toList() : List.of();
            String template = orElse(settings.planPrompt, ComicPrompts.PLAN);
            String prompt = ComicPrompts.plan(templates, template, data, page, PageLayout.wide(layout));
            if (!seen.isEmpty()) {
                prompt = "The pictures are the character sheets of: " + String.join(", ", seen.stream().map(character -> character.name.strip()).toList()) + ".\n\n" + prompt;
            }
            try {
                ComicAnswers.Plan plan = ask(ofPage(page.id), LogEntry.Kind.PLAN, null, Models.Job.PLAN, prompt, pictures(seen.stream().map(ComicCharacter::anySheet).toList()), ComicAnswers.Plan.class);
                store.update(current -> {
                    ComicPage target = current.page(page.id);
                    // the author may have removed or planned it meanwhile
                    if (target != null && target.panels.isEmpty()) {
                        apply(plan, current, target, template);
                    }
                });
            } catch (Exception e) {
                if (stop.getAsBoolean()) {
                    return;
                }
                MangaGeneratorLog.get().warn("Planning a page failed: {}", e.getMessage(), e);
                store.update(current -> {
                    if (current.page(page.id) != null) {
                        current.page(page.id).error = message(e);
                    }
                });
            }
            progress.changed();
        }
    }

    static void apply(ComicAnswers.Plan plan, ComicData data, ComicPage page, String template) {
        if (plan.places() != null) {
            for (ComicAnswers.Place place : plan.places()) {
                // a known place keeps its words: they are what makes the panels look alike
                if (place != null && place.name() != null && !place.name().isBlank() && data.place(place.name()) == null) {
                    data.places.add(new ComicPlace(place.name().strip(), place.look() == null ? "" : place.look().strip()));
                }
            }
        }
        for (ComicAnswers.Panel planned : plan.panels()) {
            ComicPanel panel = new ComicPanel();
            panel.place = planned.place() == null ? "" : planned.place().strip();
            if (planned.characters() != null) {
                for (ComicAnswers.Worn worn : planned.characters()) {
                    ComicCharacter character = worn == null || worn.name() == null ? null : data.character(worn.name().replaceAll("[\\[\\]]", ""));
                    if (character != null && !panel.characters.contains(character.name.strip())) {
                        panel.characters.add(character.name.strip());
                        ComicOutfit outfit = character.outfit(worn.outfit());
                        if (outfit != null) {
                            panel.outfits.put(character.id, outfit.id);
                        }
                        if (Boolean.TRUE.equals(worn.fromBehind()) && ComicPrompts.asksForBacks(template)) {
                            panel.fromBehind.add(character.id);
                        }
                    }
                }
            }
            panel.prompt = planned.prompt() == null ? "" : planned.prompt().strip();
            panel.wantsFigures = ComicPrompts.asksForBodies(template) && planned.bodies() != null && planned.bodies().needsFigures;
            // the model lists only the main one at times and orders others in the prompt
            panel.characters = new ArrayList<>(PanelOrder.seen(data, panel).stream().map(character -> character.name.strip()).toList());
            for (ComicCharacter character : PanelOrder.seen(data, panel)) {
                // nobody changes clothes because the model did not say what they wear
                ComicOutfit worn = panel.outfits.containsKey(character.id) ? null : PanelOrder.wornLast(data, page, character);
                if (worn != null) {
                    panel.outfits.put(character.id, worn.id);
                }
            }
            if (planned.texts() != null) {
                planned.texts().stream().filter(text -> text != null && text.text() != null && !text.text().isBlank())
                        .forEach(text -> panel.texts.add(new PanelText(text.kind() == null ? TextKind.SPEECH : text.kind(),
                                text.speaker() == null ? "" : text.speaker().replaceAll("[\\[\\]]", "").strip(), unquoted(text.text()))));
            }
            panel.seed = newSeed();
            page.panels.add(panel);
        }
        page.error = null;
    }

    private static String unquoted(String text) {
        return text.strip().replaceAll("(?s)^[\"\u201C\u201E\u201D]([^\"\u201C\u201D]*)[\"\u201C\u201D]$", "$1").strip();
    }

    /** Plans the pages that have no plan and does everything that is left to do with the panels of all of them. */
    public void make(Collection<String> pageIds) throws Exception {
        plan(pageIds);
        boolean more = true;
        while (more && !stop.getAsBoolean()) {
            placeCharacters(pageIds);
            writeSteps(pageIds);
            more = drawPanels(pageIds);
            more |= checkPanels(pageIds);
        }
        placeTexts(pageIds);
    }

    /** Asks for the figures of the panels that want them, before they are drawn. A panel that gets none is drawn from its words. */
    private void placeCharacters(Collection<String> pageIds) throws Exception {
        if (!settings.poses) {
            return;
        }
        for (String id : panels(pageIds, panel -> (panel.wantsFigures || panel.characters.size() > 2) && isToDraw(panel) && panel.work == PanelWork.DRAW)) {
            if (stop.getAsBoolean()) {
                return;
            }
            ComicData data = store.load();
            ComicPanel panel = data.panel(id);
            if (panel == null) {
                continue;
            }
            // more than two people in one order: poses are missed, clothes mixed up, and who has no place for the sheet comes from the words alone
            boolean crowded = panel.rounds == 0 && panel.figures.isEmpty() && !panel.withoutFigures && PanelOrder.canBeSteps(data, panel, drawing.references(panel), drawing.steps(panel));
            if (!panel.wantsFigures && !crowded) {
                continue;
            }
            String order = panel.prompt;
            List<ComicFigure> figures = List.of();
            if (panel.figures.isEmpty() && !panel.withoutFigures && (PanelOrder.hasRoomForFigures(data, panel, drawing.references(panel))
                    || PanelOrder.canBeSteps(data, panel, drawing.references(panel), drawing.steps(panel)))) {
                try {
                    figures = suggestPoses(id);
                } catch (Exception e) {
                    if (stop.getAsBoolean()) {
                        return;
                    }
                    MangaGeneratorLog.get().warn("Placing the characters of a panel failed: {}", e.getMessage(), e);
                }
            }
            List<ComicFigure> found = figures;
            store.update(current -> onPanel(current, id, target -> {
                // the author may have written another order or placed them meanwhile
                if (!order.equals(target.prompt)) {
                    return;
                }
                target.wantsFigures = false;
                if (target.figures.isEmpty() && !target.withoutFigures && !found.isEmpty()) {
                    target.figures = new ArrayList<>(found);
                    target.figuresSuggested = true;
                }
            }));
            progress.changed();
        }
    }

    /** How a panel is drawn in steps. */
    private static final class Steps {
        /** The order of the panel the steps were written for. */
        private String order;
        /** The ids of the characters in the order they are drawn in: two, then one by one. */
        private List<String> people;
        /** The orders: of the first picture, then of each person who is added. */
        private List<String> orders;
        /** How many are drawn, of which try, and the picture so far. */
        private int done;
        private long seed;
        private byte[] picture;
        /** The part around the person who is drawn now, and the mask of the whole picture. */
        private PictureStrip strip;
        private byte[] mask;

        private boolean isFor(ComicPanel panel) {
            return order.equals(panel.order());
        }
    }

    /** Asks for the orders of the steps of the panels whose people don't fit into one order. A panel that gets none is drawn at once. */
    private void writeSteps(Collection<String> pageIds) throws Exception {
        for (String id : panels(pageIds, panel -> panel.figures.size() > 2 && isToDraw(panel) && panel.work == PanelWork.DRAW)) {
            ComicData data = store.load();
            ComicPanel panel = data.panel(id);
            if (stop.getAsBoolean() || panel == null) {
                return;
            }
            Steps known = steps.get(id);
            List<ComicCharacter> seen = PanelOrder.seen(data, panel);
            if (known != null && known.isFor(panel) || !PanelOrder.canBeSteps(data, panel, drawing.references(panel), drawing.steps(panel))
                    || seen.stream().anyMatch(character -> PanelOrder.figure(panel, character) == null) || PanelOrder.sitTogether(data, panel, drawing.references(panel))) {
                continue;
            }
            List<ComicCharacter> people = PanelOrder.inSteps(data, panel, ratio(data, panel, settings));
            progress.doing(T.localized(LOOKING_FOR_POSES));
            try {
                ComicAnswers.Steps answer = ask(ofPanel(id), LogEntry.Kind.STEPS, null, Models.Job.STEPS, ComicPrompts.steps(panel, people.subList(0, 2), people.subList(2, people.size())), List.of(), ComicAnswers.Steps.class);
                Steps written = new Steps();
                written.order = panel.order();
                written.people = people.stream().map(character -> character.id).toList();
                written.orders = PosePlanner.steps(answer, data, panel, people);
                if (written.orders != null) {
                    steps.put(id, written);
                }
            } catch (Exception e) {
                if (stop.getAsBoolean()) {
                    return;
                }
                MangaGeneratorLog.get().warn("Writing the steps of a panel failed: {}", e.getMessage(), e);
            }
        }
    }

    /** The next picture of a panel that is drawn in steps, null when it is drawn at once. */
    private Picture nextStep(ComicData data, ComicPage page, ComicPanel panel, String style, int width, int height) throws Exception {
        Steps plan = steps.get(panel.id);
        if (plan == null || !plan.isFor(panel) || panel.work != PanelWork.DRAW || !PanelOrder.canBeSteps(data, panel, drawing.references(panel), drawing.steps(panel))) {
            return null;
        }
        List<ComicCharacter> people = plan.people.stream().map(id -> PanelOrder.seen(data, panel).stream().filter(character -> character.id.equals(id)).findFirst().orElse(null)).toList();
        if (PanelOrder.sitTogether(data, panel, drawing.references(panel)) || people.size() != PanelOrder.seen(data, panel).size() || people.stream().anyMatch(character -> character == null || PanelOrder.figure(panel, character) == null)) {
            // the author changed who is in it, or how they sit
            return null;
        }
        if (plan.seed != panel.seed) {
            plan.seed = panel.seed;
            plan.done = 0;
            plan.picture = null;
        }
        if (plan.done == 0) {
            ComicPanel first = PanelOrder.only(panel, people.subList(0, 2), plan.orders.getFirst());
            PanelOrder.Order order = PanelOrder.draw(data, page, first, style, drawing.references(panel));
            return new Picture(order.prompt(), references(data, first, order.references(), null, width, height), width, height, panel.seed);
        }
        ComicCharacter person = people.get(plan.done + 1);
        List<ComicCharacter> before = people.subList(0, plan.done + 1);
        plan.mask = PersonMask.draw(PanelOrder.figure(panel, person), before.stream().map(character -> PanelOrder.figure(panel, character)).toList(), width, height);
        PictureStrip strip = PictureStrip.around(plan.mask);
        plan.strip = strip;
        PanelOrder.Order order = PanelOrder.add(data, panel, SO_FAR, before, person, plan.orders.get(plan.done), figure -> strip.shows(figure.at(ComicFigure.Joint.NECK)[0]));
        List<byte[]> references = references(data, PanelOrder.only(panel, List.of(person), ""), order.references(), plan.picture, width, height);
        for (int i = 0; i < references.size(); i++) {
            if (order.references().get(i).equals(SO_FAR) || order.references().get(i).equals(PanelOrder.POSE)) {
                references.set(i, strip.cut(references.get(i)));
            }
        }
        return new Picture(order.prompt(), references, strip.drawnWidth(), strip.drawnHeight(), panel.seed, strip.cut(plan.mask));
    }

    /** Among the references: the picture so far of a panel that is drawn in steps. */
    private static final String SO_FAR = "so far";

    private List<byte[]> references(ComicData data, ComicPanel panel, List<String> uuids, byte[] soFar, int width, int height) throws Exception {
        List<byte[]> references = new ArrayList<>();
        Set<String> sheets = data.characters.stream().flatMap(character -> character.outfits.stream()).flatMap(outfit -> Stream.of(outfit.sheet, outfit.back).filter(Objects::nonNull))
                .collect(Collectors.toSet());
        for (String uuid : uuids) {
            if (uuid.equals(SO_FAR)) {
                references.add(soFar);
            } else if (uuid.equals(PanelOrder.POSE)) {
                references.add(PoseSketch.draw(PanelOrder.figures(data, panel), width, height));
            } else {
                byte[] reference = store.read(uuid);
                references.add(sheets.contains(uuid) ? FrontView.of(reference) : reference);
            }
        }
        return references;
    }

    /** One backend after the other, so that no server loads its model for each panel anew. @return whether something was drawn */
    private boolean drawPanels(Collection<String> pageIds) throws Exception {
        List<String> backends = store.load().pages.stream().filter(page -> pageIds.contains(page.id)).flatMap(page -> page.panels.stream()).filter(this::isToDraw)
                .map(drawing::backend).distinct().toList();
        boolean drawn = false;
        for (String backend : backends) {
            drawn |= !stop.getAsBoolean() && drawPanels(pageIds, backend);
        }
        return drawn;
    }

    private boolean drawPanels(Collection<String> pageIds, String backend) throws Exception {
        String[] current = new String[1];
        long[] seed = new long[1];
        boolean[] drawn = new boolean[1];
        // the picture and the mask of a marked part, null when a whole picture is drawn
        byte[][] part = new byte[2][];
        // the steps of the panel, null when it is drawn at once
        Steps[] step = new Steps[1];
        LogEntry.Kind[] kind = new LogEntry.Kind[1];
        draw(false, backend, () -> {
            part[0] = part[1] = null;
            step[0] = null;
            ComicData data = store.load();
            int waiting = 0;
            ComicPage page = null;
            ComicPanel panel = null;
            for (ComicPage each : data.pages) {
                for (ComicPanel candidate : pageIds.contains(each.id) ? each.panels : List.<ComicPanel>of()) {
                    if (isToDraw(candidate)) {
                        waiting++;
                        if (panel == null && Objects.equals(backend, drawing.backend(candidate)) && isReady(data, each, candidate, pageIds)) {
                            page = each;
                            panel = candidate;
                        }
                    }
                }
            }
            if (panel == null) {
                return null;
            }
            current[0] = panel.id;
            seed[0] = panel.seed;
            progress.doing(T.localized(DRAWING_A_PANEL).formatted(page.panels.indexOf(panel) + 1, page.title, waiting));
            boolean wide = PageLayout.wide(PageLayout.fitting(page.layout, page.panels.size())).get(page.panels.indexOf(panel));
            int width = wide ? settings.wideWidth : settings.halfWidth;
            int height = wide ? settings.wideHeight : settings.halfHeight;
            String style = orElse(data.style, orElse(settings.style, ComicPrompts.STYLE));
            Picture next = nextStep(data, page, panel, style, width, height);
            if (next != null) {
                step[0] = steps.get(panel.id);
                kind[0] = step[0].picture == null ? LogEntry.Kind.DRAW : LogEntry.Kind.ADD_A_CHARACTER;
                part[0] = step[0].picture;
                part[1] = step[0].picture == null ? null : step[0].mask;
                return next;
            }
            PanelOrder.Order order = panel.work == PanelWork.CHANGE ? PanelOrder.change(data, panel, drawing.references(panel),
                    panel.mask == null ? "" : MarkedPart.where(store.read(panel.mask))) : null;
            kind[0] = order == null ? LogEntry.Kind.DRAW : LogEntry.Kind.CORRECT;
            if (order == null) {
                order = PanelOrder.draw(data, page, panel, style, drawing.references(panel));
            }
            List<byte[]> references = references(data, panel, order.references(), null, width, height);
            if (panel.work == PanelWork.CHANGE && panel.mask != null && !references.isEmpty()) {
                part[0] = references.getFirst();
                part[1] = store.read(panel.mask);
            }
            return new Picture(order.prompt(), references, width, height, panel.seed, part[1]);
        }, (picture, error) -> {
            String id = current[0];
            if (picture == null) {
                failed.add(id);
                logDrawn(ofPanel(id), kind[0], null, null, error == null ? "?" : error);
                store.update(data -> onPanel(data, id, panel -> panel.error = error == null ? "?" : error));
                progress.changed();
                if (++failuresInARow >= FAILURES) {
                    throw new IllegalStateException(error);
                }
                return;
            }
            failuresInARow = 0;
            drawn[0] = true;
            byte[] whole = step[0] != null && part[1] != null ? step[0].strip.putBack(part[0], picture) : picture;
            byte[] result = part[1] != null ? MarkedPart.paste(part[0], whole, part[1]) : picture;
            if (step[0] != null) {
                step[0].picture = result;
                step[0].done++;
                if (step[0].done < step[0].orders.size()) {
                    // the next one is drawn into it
                    if (settings.log) {
                        logDrawn(ofPanel(id), kind[0], result, store.store(result), null);
                        progress.changed();
                    }
                    return;
                }
                // drawn again only with another seed
                step[0].picture = null;
                step[0].done = 0;
            }
            boolean isPart = part[1] != null && step[0] == null;
            String uuid = store.store(result);
            store.update(data -> onPanel(data, id, panel -> {
                if (isPart) {
                    panel.newPart(uuid);
                } else {
                    panel.newPicture(uuid);
                }
                // another seed: the author ordered it again while it was drawn
                if (panel.seed == seed[0]) {
                    // the author looks at the part they marked in a good picture
                    panel.work = checking && !(isPart && panel.good) ? PanelWork.CHECK : PanelWork.NOTHING;
                    if (panel.work == PanelWork.NOTHING) {
                        panel.change = null;
                    }
                }
            }));
            logDrawn(ofPanel(id), kind[0], result, uuid, null);
            progress.changed();
        });
        return drawn[0];
    }

    private boolean isToDraw(ComicPanel panel) {
        return (panel.work == PanelWork.DRAW || panel.work == PanelWork.CHANGE) && !failed.contains(panel.id);
    }

    /** With the strict order a panel waits until the ones of its place before it are finished. */
    private boolean isReady(ComicData data, ComicPage page, ComicPanel panel, Collection<String> pageIds) {
        if (!settings.strict || !checking || panel.work == PanelWork.CHANGE) {
            return true;
        }
        Set<String> inRun = new HashSet<>();
        data.pages.stream().filter(each -> pageIds.contains(each.id)).forEach(each -> each.panels.forEach(one -> inRun.add(one.id)));
        return PanelOrder.before(data, page, panel).stream().noneMatch(earlier -> inRun.contains(earlier.id) && PanelOrder.samePlace(earlier, panel)
                && earlier.work != PanelWork.NOTHING && !failed.contains(earlier.id));
    }

    /** @return whether something was checked */
    private boolean checkPanels(Collection<String> pageIds) throws Exception {
        List<String> todo = panels(pageIds, panel -> panel.work == PanelWork.CHECK && panel.picture != null && !failed.contains(panel.id));
        if (!checking) {
            boolean[] changed = new boolean[1];
            store.update(data -> {
                changed[0] = false;
                todo.forEach(id -> onPanel(data, id, panel -> {
                    // nobody looks at it: the note is the correction
                    boolean correct = !panel.note.isBlank() && drawing.references(panel) > 0;
                    panel.work = correct ? PanelWork.CHANGE : PanelWork.NOTHING;
                    panel.change = correct ? panel.note : null;
                    changed[0] |= correct;
                }));
            });
            return changed[0];
        }
        for (int i = 0; i < todo.size() && !stop.getAsBoolean(); i++) {
            String id = todo.get(i);
            ComicData data = store.load();
            ComicPanel panel = data.panel(id);
            if (panel == null || panel.work != PanelWork.CHECK) {
                continue;
            }
            progress.doing(T.localized(CHECKING_THE_PANELS).formatted(i + 1, todo.size()));
            List<ComicCharacter> seen = PanelOrder.seen(data, panel).stream().filter(character -> character.anySheet() != null).toList();
            List<byte[]> pictures = pictures(seen.stream().map(character -> panel.outfitOf(character).sheet == null ? character.anySheet() : panel.outfitOf(character).sheet).toList());
            pictures.add(store.read(panel.picture));
            String checked = panel.picture;
            try {
                ComicAnswers.Check check = ask(ofPanel(id), LogEntry.Kind.CHECK, checked, Models.Job.CHECK, ComicPrompts.withNote(ComicPrompts.check(templates, orElse(settings.checkPrompt, ComicPrompts.CHECK),
                        seen, data, panel), panel.note), pictures, ComicAnswers.Check.class);
                String entry = lastEntry;
                store.update(current -> onPanel(current, id, target -> {
                    // not when the author did something with it meanwhile
                    if (target.work == PanelWork.CHECK && checked.equals(target.picture)) {
                        List<String> expected = seen.stream().map(character -> character.name.strip()).toList();
                        judge(target, check, expected, settings.rounds);
                        ComicAnswers.Check judged = withoutContradiction(check);
                        WorkLog.conclude(target.log, entry, verdict(target, checked), problems(withPeople(judged, wrongPeople(judged, expected))));
                    }
                }));
            } catch (Exception e) {
                if (stop.getAsBoolean()) {
                    return false;
                }
                MangaGeneratorLog.get().warn("Checking a panel failed: {}", e.getMessage(), e);
                failed.add(id);
                store.update(current -> onPanel(current, id, target -> target.error = message(e)));
            }
            progress.changed();
        }
        return !todo.isEmpty();
    }

    /** How much worse the wrong people are than a wrong pose, and that than a detail; the problems are counted on top. */
    private static final int WRONG_PEOPLE = 1000;
    private static final int WRONG_POSE = 100;

    /**
     * What follows from a check: a detail is corrected in the picture once and is a note after that, everything else is drawn again, until the rounds are used
     * up. Another try can be a worse one, so the best of them stays.
     */
    static void judge(ComicPanel panel, ComicAnswers.Check answer, List<String> expected, int rounds) {
        ComicAnswers.Check alone = withoutContradiction(answer);
        List<String> people = wrongPeople(alone, expected);
        ComicAnswers.Check check = withPeople(alone, people);
        boolean corrected = panel.change != null;
        panel.change = null;
        panel.work = PanelWork.NOTHING;
        panel.problems = new ArrayList<>(check.problems() == null || check.ok() ? List.of() : check.problems().stream().filter(text -> text != null && !text.isBlank()).toList());
        panel.good = check.ok();
        if (check.ok()) {
            panel.best = null;
            return;
        }
        if (panel.problems.isEmpty()) {
            panel.problems.add(check.fix() == null || check.fix().isBlank() ? "?" : check.fix().strip());
        }
        boolean detail = check.mistake() == ComicAnswers.Mistake.DETAIL;
        int weight = WRONG_PEOPLE * people.size() + (detail ? 0 : WRONG_POSE) + panel.problems.size();
        if (panel.best == null || weight < panel.best.weight) {
            panel.best = new ComicTry(panel.picture, panel.problems, weight, detail);
        }
        if (panel.rounds >= rounds || detail && corrected) {
            panel.useBest();
            return;
        }
        panel.rounds++;
        if (detail && check.fix() != null && !check.fix().isBlank()) {
            panel.work = PanelWork.CHANGE;
            panel.change = check.fix().strip();
        } else {
            panel.work = PanelWork.DRAW;
            if (panel.figuresSuggested) {
                // the figures of the model did not help, they may be the mistake: the next try goes without them
                panel.figures = new ArrayList<>();
                panel.figuresSuggested = false;
            } else {
                // the words of the order were not enough; a figure does not help against the wrong people
                panel.wantsFigures = people.isEmpty() && panel.figures.isEmpty();
            }
        }
        panel.seed = newSeed();
    }

    private static List<String> problems(ComicAnswers.Check check) {
        return check.problems() == null ? List.of() : check.problems().stream().filter(text -> text != null && !text.isBlank()).toList();
    }

    /** A model may name mistakes and call the drawing good all the same: the mistakes count. */
    private static ComicAnswers.Check withoutContradiction(ComicAnswers.Check check) {
        boolean problems = check.problems() != null && check.problems().stream().anyMatch(problem -> problem != null && !problem.isBlank());
        return check.ok() && problems && check.mistake() != ComicAnswers.Mistake.NONE
                ? new ComicAnswers.Check(check.people(), check.problems(), false, check.mistake(), check.fix()) : check;
    }

    /**
     * Compares who the model saw with who has to be there: a model that lists the same character twice may still call the drawing good. The wrong people
     * can't be corrected in the picture.
     */
    private static List<String> wrongPeople(ComicAnswers.Check check, List<String> expected) {
        List<String> problems = new ArrayList<>();
        if (check.people() == null) {
            return problems;
        }
        for (String name : expected) {
            List<ComicAnswers.Seen> seen = check.people().stream().filter(person -> person != null && isNamed(person.name(), name)).toList();
            if (seen.isEmpty() && check.people().stream().noneMatch(person -> person != null && expected.stream().anyMatch(each -> isNamed(person.name(), each)))) {
                // a list without any of the names says nothing about who is there
                break;
            }
            if (seen.size() != 1) {
                problems.add(T.localized(seen.isEmpty() ? IS_NOT_IN_THE_PICTURE : IS_IN_THE_PICTURE_TWICE).formatted(name));
            } else if (Boolean.TRUE.equals(seen.getFirst().anotherOutfit()) && (check.ok() || check.mistake() != ComicAnswers.Mistake.DETAIL)) {
                // with a mere detail beside it the model means a colour or a pocket
                problems.add(T.localized(WEARS_ANOTHER_OUTFIT).formatted(name));
            }
            for (ComicAnswers.Seen person : seen) {
                long hands = person.hands() == null ? 0 : person.hands().stream().filter(hand -> hand != null && !hand.isBlank()).count();
                if (hands > 2) {
                    problems.add(T.localized(HAS_TOO_MANY_HANDS).formatted(name, hands));
                }
            }
        }
        return problems;
    }

    private static ComicAnswers.Check withPeople(ComicAnswers.Check check, List<String> people) {
        if (people.isEmpty()) {
            return check;
        }
        List<String> problems = new ArrayList<>(people);
        if (!check.ok() && check.problems() != null) {
            problems.addAll(check.problems());
        }
        return new ComicAnswers.Check(check.people(), problems, false, ComicAnswers.Mistake.POSE, check.fix());
    }

    /** The model may write more behind the name: "Ann, in the foreground". */
    private static boolean isNamed(String text, String name) {
        String given = text == null ? "" : text.replaceAll("[\\[\\]]", "").strip().toLowerCase();
        String wanted = name.toLowerCase();
        return given.startsWith(wanted) && (given.length() == wanted.length() || !Character.isLetterOrDigit(given.charAt(wanted.length())) && !given.startsWith("'s", wanted.length()));
    }

    private void placeTexts(Collection<String> pageIds) throws Exception {
        List<String> todo = models.seesPictures(Models.Job.BUBBLES) ? panels(pageIds, panel -> panel.picture != null && !panel.isLettered()) : List.of();
        for (int i = 0; i < todo.size() && !stop.getAsBoolean(); i++) {
            String id = todo.get(i);
            ComicData data = store.load();
            ComicPanel panel = data.panel(id);
            if (panel == null || panel.picture == null || panel.isLettered()) {
                continue;
            }
            boolean wide = isWide(data, panel);
            double ratio = wide ? (double) settings.wideHeight / settings.wideWidth : (double) settings.halfHeight / settings.halfWidth;
            List<BubbleSize> sizes = panel.texts.stream().map(text -> BubbleSize.of(text, wide, ratio)).toList();
            progress.doing(T.localized(PLACING_THE_TEXTS).formatted(i + 1, todo.size()));
            try {
                ComicAnswers.Bubbles bubbles = ask(ofPanel(id), LogEntry.Kind.TEXTS, panel.picture, Models.Job.BUBBLES, ComicPrompts.bubbles(data, panel, sizes), List.of(store.read(panel.picture)), ComicAnswers.Bubbles.class);
                store.update(current -> onPanel(current, id, target -> {
                    if (panel.picture.equals(target.picture)) {
                        place(target, bubbles, sizes, ratio);
                    }
                }));
            } catch (Exception e) {
                if (stop.getAsBoolean()) {
                    return;
                }
                // the page shows them at the top of the panel, where the author can move them
                MangaGeneratorLog.get().warn("Placing the texts failed: {}", e.getMessage(), e);
            }
            progress.changed();
        }
    }

    /** Asks the model for the poses of a panel; nothing is stored. */
    public List<ComicFigure> suggestPoses(String panelId) throws Exception {
        ComicData data = store.load();
        ComicPanel panel = data.panel(panelId);
        if (panel == null) {
            return List.of();
        }
        double ratio = ratio(data, panel, settings);
        progress.doing(T.localized(LOOKING_FOR_POSES));
        return PosePlanner.figures(ask(ofPanel(panelId), LogEntry.Kind.POSES, null, Models.Job.POSES, ComicPrompts.poses(data, panel, ratio), List.of(), ComicAnswers.Poses.class), data, panel, ratio);
    }

    /** The width of the picture of the panel as a part of its height. */
    public static double ratio(ComicData data, ComicPanel panel, ComicSettings settings) {
        return isWide(data, panel) ? (double) settings.wideWidth / settings.wideHeight : (double) settings.halfWidth / settings.halfHeight;
    }

    private static boolean isWide(ComicData data, ComicPanel panel) {
        for (ComicPage page : data.pages) {
            int index = page.panels.indexOf(panel);
            if (index >= 0) {
                return PageLayout.wide(PageLayout.fitting(page.layout, page.panels.size())).get(index);
            }
        }
        return true;
    }

    static void place(ComicPanel panel, ComicAnswers.Bubbles bubbles, List<BubbleSize> sizes, double ratio) {
        if (bubbles.bubbles() == null) {
            return;
        }
        for (int i = 0; i < Math.min(panel.texts.size(), bubbles.bubbles().size()); i++) {
            ComicAnswers.Bubble bubble = bubbles.bubbles().get(i);
            PanelText text = panel.texts.get(i);
            text.x = Math.clamp(bubble.x(), 0, 1000);
            text.y = Math.clamp(bubble.y(), 0, 1000);
            boolean mouth = (text.kind == TextKind.SPEECH || text.kind == TextKind.THOUGHT) && (bubble.mouthX() > 0 || bubble.mouthY() > 0);
            text.mouthX = mouth ? Math.clamp(bubble.mouthX(), 0, 1000) : null;
            text.mouthY = mouth ? Math.clamp(bubble.mouthY(), 0, 1000) : null;
            if (mouth && i < sizes.size()) {
                text.x = sizes.get(i).besideTheFace(text.x, text.y, text.mouthX, text.mouthY, ratio);
            }
        }
    }

    // --- helpers ---

    private interface Next {
        Picture get() throws Exception;
    }

    private interface Done {
        void accept(byte[] picture, String error) throws Exception;
    }

    /** An error in a callback ends the batch and is thrown here, not through the code of the backend. */
    private void draw(boolean sheets, String backend, Next next, Done done) throws Exception {
        broken = null;
        askedOn = drawing.name(sheets, backend);
        // the first is asked for here: without work the server is not started
        drawing.draw(sheets, backend, () -> {
            if (broken != null || stop.getAsBoolean()) {
                return null;
            }
            try {
                asked = next.get();
                askedAt = System.currentTimeMillis();
                return asked;
            } catch (Exception e) {
                broken = e;
                return null;
            }
        }, (picture, error) -> {
            try {
                done.accept(picture, error);
            } catch (Exception e) {
                broken = e;
            }
        });
        if (broken != null) {
            throw broken;
        }
    }

    /** Writes down the picture that was asked for last. */
    private void logDrawn(WorkLog.Where where, LogEntry.Kind kind, byte[] picture, String uuid, String error) {
        LogEntry entry = new LogEntry();
        entry.kind = kind;
        entry.picture = uuid;
        entry.failed = uuid == null;
        LogDetails details = new LogDetails();
        details.model = askedOn;
        details.prompt = asked.prompt();
        details.width = asked.width();
        details.height = asked.height();
        details.seed = asked.seed();
        details.millis = System.currentTimeMillis() - askedAt;
        details.error = error;
        if (uuid != null) {
            log.knows(picture, uuid);
        }
        log.add(where, entry, details, asked.references(), asked.mask());
    }

    /**
     * Asks a language model and writes down what it was sent, thought and answered.
     *
     * @param looksAt the uuid of the last of the pictures when the question is about it, else null
     */
    private <T> T ask(WorkLog.Where where, LogEntry.Kind kind, String looksAt, Models.Job job, String prompt, List<byte[]> pictures, Class<T> answer) throws Exception {
        LogDetails details = new LogDetails();
        long begin = System.currentTimeMillis();
        lastEntry = null;
        try {
            T result = models.ask(job, prompt, pictures, answer, details.answers::add);
            logAsked(where, kind, looksAt, job, prompt, pictures, details, begin);
            return result;
        } catch (Exception e) {
            if (!stop.getAsBoolean()) {
                details.error = message(e);
                logAsked(where, kind, looksAt, job, prompt, pictures, details, begin);
            }
            throw e;
        }
    }

    private void logAsked(WorkLog.Where where, LogEntry.Kind kind, String looksAt, Models.Job job, String prompt, List<byte[]> pictures, LogDetails details, long begin) {
        LogEntry entry = new LogEntry();
        entry.kind = kind;
        entry.picture = looksAt;
        entry.failed = details.error != null;
        details.model = models.name(job);
        details.prompt = prompt;
        details.millis = System.currentTimeMillis() - begin;
        lastEntry = log.add(where, entry, details, looksAt == null ? pictures : pictures.subList(0, pictures.size() - 1), null);
    }

    private static WorkLog.Where ofPanel(String id) {
        return data -> data.panel(id) == null ? null : data.panel(id).log;
    }

    private static WorkLog.Where ofPage(String id) {
        return data -> data.page(id) == null ? null : data.page(id).log;
    }

    private static WorkLog.Where ofSheet(SheetJob job) {
        return data -> {
            Sheet sheet = sheet(data, job.outfit);
            return sheet == null ? null : sheet.outfit.log(job.back);
        };
    }

    /** What the judgement made of the panel, for the log. */
    private static LogEntry.Verdict verdict(ComicPanel panel, String checked) {
        return switch (panel.work) {
            case CHANGE -> LogEntry.Verdict.CORRECT;
            case DRAW -> LogEntry.Verdict.DRAW_AGAIN;
            default -> !checked.equals(panel.picture) ? LogEntry.Verdict.EARLIER_STAYS : panel.good ? LogEntry.Verdict.GOOD : LogEntry.Verdict.STAYS;
        };
    }

    private List<byte[]> pictures(List<String> sheets) throws Exception {
        List<byte[]> pictures = new ArrayList<>();
        for (String sheet : sheets) {
            pictures.add(store.read(sheet));
        }
        return pictures;
    }

    private List<String> panels(Collection<String> pageIds, Predicate<ComicPanel> which) throws Exception {
        return store.load().pages.stream().filter(page -> pageIds.contains(page.id)).flatMap(page -> page.panels.stream()).filter(which).map(panel -> panel.id).toList();
    }

    private static void onPanel(ComicData data, String id, Consumer<ComicPanel> change) {
        ComicPanel panel = data.panel(id);
        if (panel != null) {
            change.accept(panel);
        }
    }

    private static String orElse(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }

    private static String message(Exception e) {
        return e.getMessage() == null ? e.toString() : e.getMessage();
    }
}
