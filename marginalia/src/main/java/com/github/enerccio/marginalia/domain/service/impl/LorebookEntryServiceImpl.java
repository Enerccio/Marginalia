package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.domain.service.impl.ExtendableServiceImpl;

import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.repository.LorebookEntryRepository;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.templates.LorebookTemplateData;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.llm.commons.domain.traits.CommonTxReadOnly;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class LorebookEntryServiceImpl extends ExtendableServiceImpl<LorebookEntry, LorebookEntryRepository> implements LorebookEntryService {

    @Autowired
    private TagRelationService tagRelationService;

    @Autowired
    private Localization loc;

    @Autowired
    @Lazy
    private AgentRunService agentRunService;

    @Autowired
    private TemplateService templateService;

    @Autowired
    @Lazy
    private LorebookService lorebookService;

    /**
     * An entry of a lorebook of a book an agent works on can't be changed, see {@link AgentRunService#checkNotLocked(Lorebook)}.
     */
    @Override
    @CommonTx
    public LorebookEntry save(LorebookEntry entry) throws Exception {
        if (entry != null && entry.isLimitedView()) {
            // the sections a model may not get were cut off: saving it would delete them
            throw new IllegalStateException("A lorebook entry cut to a content rating limit can't be saved");
        }
        if (entry != null && entry.getLorebook() != null) {
            agentRunService.checkNotLocked(entry.getLorebook());
        }
        return super.save(entry);
    }

    /**
     * A soft deleted entry takes its tags with it.
     */
    @Override
    @CommonTx
    public LorebookEntry delete(LorebookEntry entry, boolean hard) throws Exception {
        if (entry != null && entry.getLorebook() != null) {
            agentRunService.checkNotLocked(entry.getLorebook());
        }
        if (!hard && entry != null && entry.getId() != null) {
            tagRelationService.deleteForObject(entry, false);
        }
        return super.delete(entry, hard);
    }

    @Override
    @CommonTx
    public EntrySaved create(Lorebook lorebook, LorebookEntry fields) throws Exception {
        Lorebook book = ownLorebook(lorebook);
        LorebookEntry entry = new LorebookEntry();
        entry.setLorebook(book);
        copyFields(fields == null ? new LorebookEntry() : fields, entry);
        List<EntryProblem> problems = validate(entry);
        return new EntrySaved(save(entry), problems);
    }

    @Override
    @CommonTx
    public EntrySaved update(LorebookEntry entry) throws Exception {
        LorebookEntry stored = entry == null || entry.getUuid() == null ? null : (LorebookEntry) Hibernate.unproxy(findForUser(entry.getUuid()));
        if (stored == null || stored.isDeleted()) {
            throw new IllegalArgumentException("The entry does not exist");
        }
        if (stored != entry) {
            copyFields(entry, stored);
        }
        List<EntryProblem> problems = validate(stored);
        return new EntrySaved(save(stored), problems);
    }

    @Override
    @CommonTx
    public LorebookEntry move(LorebookEntry entry, Lorebook target) throws Exception {
        LorebookEntry stored = entry == null || entry.getUuid() == null ? null : (LorebookEntry) Hibernate.unproxy(findForUser(entry.getUuid()));
        if (stored == null || stored.isDeleted()) {
            throw new IllegalArgumentException("The entry does not exist");
        }
        Lorebook book = ownLorebook(target);
        agentRunService.checkNotLocked(stored.getLorebook());
        agentRunService.checkNotLocked(book);
        stored.setLorebook(book);
        return save(stored);
    }

    @Override
    @CommonTxReadOnly
    public List<EntryProblem> validate(LorebookEntry entry) throws Exception {
        List<EntryProblem> problems = new ArrayList<>();
        // the sections are rendered as one template (a model gets them together), so they are checked together
        String text = entry.getText(null);
        if (StringUtils.isNotBlank(text)) {
            TemplateService.ValidationResult result = templateService.isValidTemplate(text, "lorebookEntry", LorebookTemplateData.class);
            if (!result.isValid()) {
                problems.add(new EntryProblem(EntryProblemKind.INVALID_TEMPLATE, "payload", result.errorMessage(), List.of()));
            } else if (result.hasWarnings()) {
                problems.add(new EntryProblem(EntryProblemKind.UNKNOWN_NAME, "payload",
                        "The template uses names that do not exist: " + String.join(", ", result.unknownNames()), result.unknownNames()));
            }
        }
        if (entry.getFilteringMode() == FilteringMode.REGEX && StringUtils.isNotBlank(entry.getFiltering())) {
            try {
                Pattern.compile(entry.getFiltering(), Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE | Pattern.DOTALL);
            } catch (PatternSyntaxException e) {
                problems.add(new EntryProblem(EntryProblemKind.INVALID_REGEX, "filtering", e.getDescription(), List.of()));
            }
        }
        return problems;
    }

    @Override
    @CommonTx
    public void deleteEntry(Lorebook lorebook, LorebookEntry entry) throws Exception {
        Lorebook book = ownLorebook(lorebook);
        LorebookEntry stored = entry == null ? null : (LorebookEntry) Hibernate.unproxy(find(entry));
        if (stored == null || stored.isDeleted() || stored.getLorebook() == null || !stored.getLorebook().getId().equals(book.getId())) {
            throw new IllegalArgumentException("The entry does not exist");
        }
        delete(stored, false);
    }

    private Lorebook ownLorebook(Lorebook lorebook) throws Exception {
        Lorebook stored = lorebook == null || lorebook.getUuid() == null ? null : (Lorebook) Hibernate.unproxy(lorebookService.findForUser(lorebook.getUuid()));
        if (stored == null || stored.isDeleted()) {
            throw new IllegalArgumentException("The lorebook does not exist");
        }
        return stored;
    }

    private void copyFields(LorebookEntry from, LorebookEntry to) {
        to.setName(StringUtils.defaultIfBlank(from.getName(), loc.getValue(M_L.LABEL_ENTRY)));
        to.setSections(from.getSections().copy());
        to.setRating(from.getRating());
        to.setComment(from.getComment());
        to.setEnabled(from.isEnabled());
        to.setOrder(from.getOrder());
        to.setFiltering(from.getFiltering());
        to.setFilteringMode(from.getFilteringMode());
        to.setInsertionMode(from.getInsertionMode());
        to.setPreventRecursion(from.isPreventRecursion());
        to.setRecursionOnly(from.isRecursionOnly());
        to.setActivationSummaries(from.isActivationSummaries());
        to.setActivationContext(from.getActivationContext());
        to.setActivationParts(from.getActivationParts());
        to.setFromMessage(from.getFromMessage());
        to.setToMessage(from.getToMessage());
        to.setActivationCondition(from.getActivationCondition());
        to.copyShortVersionFrom(from);
    }

    @Override
    @CommonTxReadOnly
    public List<LorebookEntry> getEntriesForLorebook(Long lorebookId) throws Exception {
        if (lorebookId == null) {
            return Collections.emptyList();
        }
        return getRepository().findByLorebookOrdered(lorebookId);
    }

    @Override
    @CommonTxReadOnly
    public List<LorebookEntry> getEntriesForLorebook(Lorebook lorebook) throws Exception {
        if (lorebook == null || lorebook.getId() == null) {
            return Collections.emptyList();
        }
        return getEntriesForLorebook(lorebook.getId());
    }

    @Override
    @CommonTxReadOnly
    public List<EntryFulltext> findFulltextsContaining(Lorebook lorebook, String literal) throws Exception {
        if (lorebook == null || lorebook.getId() == null) {
            return Collections.emptyList();
        }
        return getRepository().findFulltextsContaining(lorebook.getId(), literal).stream()
                .map(row -> new EntryFulltext((Long) row[0], (String) row[1]))
                .toList();
    }
}
