package com.github.enerccio.marginalia.extensions.charactertracker.service;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationLog;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collection;
import java.util.List;

/**
 * Follows the active branch of a book with the cursor of the relationships, see {@link TrackerProcess}. The lock of a book is the one of
 * the edits of the author ({@link CharacterTrackerService#edit}): the characters and the relationships are stored together.
 */
@Configurable
public class RelationProcessService extends TrackerProcess<CharacterBook> {

    private final CharacterTrackerService service;

    public RelationProcessService(CharacterTrackerService service) {
        super(service, RelationExtractionService.SOURCE);
        this.service = service;
    }

    /** Who is mentioned is looked for in the text, the present characters field is not split. */
    @Override
    protected Collection<String> separators(CharacterBook book) {
        return List.of();
    }

    @Override
    protected int partsPerRun(CharacterBook book) {
        return book.getSettings().getPartsPerRun();
    }

    @Override
    protected TrackerChangeLog.Outcome revert(CharacterBook book, String entryId) {
        return RelationLog.revert(book, entryId);
    }

    @Override
    public Object lockOf(Manuscript manuscript) {
        return service.lockOf(manuscript);
    }
}
