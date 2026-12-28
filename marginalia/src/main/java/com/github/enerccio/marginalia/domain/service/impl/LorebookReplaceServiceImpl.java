package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.service.search.replace.TextHit;
import com.github.enerccio.marginalia.domain.model.LoreSections;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookReplaceService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.search.replace.EntityTextSearch;
import com.github.enerccio.marginalia.domain.service.search.replace.EntityTextSearch.FieldChange;
import com.github.enerccio.marginalia.domain.service.search.replace.TaskProgress;
import com.github.enerccio.llm.commons.domain.service.search.replace.TextSearch;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.llm.commons.domain.traits.CommonTxReadOnly;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LorebookReplaceServiceImpl implements LorebookReplaceService {

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    /**
     * An entry to change.
     */
    private record EntryChange(Long id, List<FieldChange> fields, List<SectionChange> sections) {

        int hits() {
            return fields.stream().mapToInt(f -> f.hits().size()).sum() + sections.stream().mapToInt(s -> s.hits().size()).sum();
        }
    }

    /**
     * What a replace does to one section of the content of an entry (found by its place and name).
     */
    private record SectionChange(int index, String name, String oldText, String newText, List<TextHit> hits) {

        boolean holds(LoreSections sections) {
            return index < sections.size() && sections.get(index).getName().equals(name)
                    && sections.get(index).getContent().equals(oldText);
        }
    }

    private record PlanImpl(Long lorebookId, List<Item> items, List<EntryChange> changes) implements Plan {

        @Override
        public int hitCount() {
            return items.stream().mapToInt(item -> item.hits().size()).sum();
        }
    }

    @Override
    @CommonTxReadOnly
    public Plan plan(Lorebook lorebook, Options options, TaskProgress progress) throws Exception {
        return plan(lorebook, options, null, null, progress);
    }

    @Override
    @CommonTxReadOnly
    public Plan plan(Lorebook lorebook, Options options, java.util.Set<Long> lorebookIds, ContentRating limit,
                     TaskProgress progress) throws Exception {
        Lorebook owned = owned(lorebook);
        TextSearch search = TextSearch.of(options.search(), options.replacement(), options.regex(), options.caseSensitive());

        // the database narrows the entries down by _fulltext, the fields of those are then searched
        List<LorebookEntryService.EntryFulltext> rows = lorebookEntryService.findFulltextsContaining(owned, search.literal()).stream()
                .filter(row -> search.matches(row.fulltext()))
                .toList();
        progress.checkCancelled();

        List<Item> items = new ArrayList<>();
        List<EntryChange> changes = new ArrayList<>();
        long done = 0;
        for (LorebookEntryService.EntryFulltext row : rows) {
            progress.checkCancelled();
            LorebookEntry entry = lorebookEntryService.find(row.entryId());
            if (lorebookIds != null && (entry.getLorebook() == null || !lorebookIds.contains(entry.getLorebook().getId()))) {
                progress.update(++done, rows.size());
                continue;
            }
            if (!entry.visibleAt(limit)) {
                progress.update(++done, rows.size());
                continue;
            }
            // the content is in the sections (reading them takes an old single text into them), not in the field of the text
            LoreSections sections = Hibernate.unproxy(entry, LorebookEntry.class).getSections();
            List<FieldChange> fields = EntityTextSearch.search(entry, search).stream()
                    .filter(field -> !field.field().getName().equals("payload")).toList();
            List<SectionChange> inSections = new ArrayList<>();
            for (int i = 0; i < sections.size(); i++) {
                LoreSection section = sections.get(i);
                if (limit != null && !limit.allows(entry.ratingOf(section))) {
                    continue;
                }
                TextSearch.Result result = search.apply(section.getName(), section.getContent());
                if (result.found()) {
                    inSections.add(new SectionChange(i, section.getName(), section.getContent(), result.newText(), result.hits()));
                }
            }
            if (!fields.isEmpty() || !inSections.isEmpty()) {
                EntryChange change = new EntryChange(entry.getId(), fields, inSections);
                changes.add(change);
                List<TextHit> hits = new ArrayList<>();
                // the content first, the hits of a section are named by the section
                inSections.forEach(s -> hits.addAll(s.hits()));
                fields.forEach(f -> hits.addAll(f.hits()));
                items.add(new Item(entry.getId(), entry.getName(), hits));
            }
            progress.update(++done, rows.size());
        }
        return new PlanImpl(owned.getId(), items, changes);
    }

    @Override
    @CommonTx
    public Result apply(Lorebook lorebook, Plan plan, TaskProgress progress) throws Exception {
        Lorebook owned = owned(lorebook);
        PlanImpl planned = (PlanImpl) plan;
        if (!Objects.equals(planned.lorebookId(), owned.getId())) {
            throw new IllegalArgumentException("The plan is of another lorebook");
        }

        int changed = 0;
        int hits = 0;
        int skipped = 0;
        long done = 0;
        for (EntryChange change : planned.changes()) {
            progress.update(done++, planned.changes().size());
            // saving serializes the fields of the object it gets, a lazy proxy has none
            LorebookEntry entry = Hibernate.unproxy(lorebookEntryService.find(change.id()), LorebookEntry.class);
            if (entry == null || entry.isDeleted() || !EntityTextSearch.hasTexts(entry, change.fields())
                    || !change.sections().stream().allMatch(section -> section.holds(entry.getSections()))) {
                skipped++;
                continue;
            }
            // the same words are replaced in both texts: a short version that fitted the content still does
            boolean fits = !entry.isShortVersionOutdated();
            EntityTextSearch.apply(entry, change.fields());
            for (SectionChange section : change.sections()) {
                entry.getSections().get(section.index()).setContent(section.newText());
            }
            if (fits) {
                entry.confirmShortVersion();
            }
            lorebookEntryService.save(entry);
            changed++;
            hits += change.hits();
        }
        progress.update(planned.changes().size(), planned.changes().size());
        return new Result(changed, hits, skipped);
    }

    private Lorebook owned(Lorebook lorebook) throws Exception {
        Lorebook owned = lorebook == null ? null : lorebookService.findForUser(lorebook.getUuid());
        if (owned == null) {
            throw new IllegalArgumentException("The lorebook is not available");
        }
        return owned;
    }

}
