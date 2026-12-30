package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.components.ModelReplacement;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.ModelScope;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.AgentRunService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.domain.service.ModelReferenceService;
import com.github.enerccio.marginalia.loc.M_L;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The area of the books: the model of each book and the one of its automatic annotations, and the default models of the user for new books
 * and for annotating.
 */
public class BookModelScope implements ModelScope {

    /** The id of the area. */
    public static final String ID = "books";

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private AgentRunService agentRunService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private ModelReferenceService references;

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public String getLabel(Localization loc) {
        return loc.getValue(M_L.LABEL_BOOKS);
    }

    @Override
    public String getHelp(Localization loc) {
        return loc.getValue(M_L.HELP_REPLACE_MODEL_BOOKS);
    }

    /** The books with the model that an agent works on, or for which something is written now (also before it asks the model). */
    @Override
    public List<String> findUses(AI ai, Localization loc) throws Exception {
        List<String> uses = new ArrayList<>();
        for (Manuscript book : manuscriptService.findAllRegularForUser()) {
            if (book.getAi() == null || !Objects.equals(book.getAi().getId(), ai.getId())) {
                continue;
            }
            AgentRun locking = agentRunService.findLockingRun(book);
            if (locking != null) {
                uses.add(locking.getAgent().getName());
            }
            Runs.ofContainer(book.getId()).stream()
                    .filter(run -> Runs.GENERATION.equals(run.getSource()) || Runs.GENERATION_COMMAND.equals(run.getSource()))
                    .forEach(run -> uses.add(run.getLabel()));
        }
        return uses;
    }

    @Override
    public int replace(ModelReplacement replacement) throws Exception {
        int count = 0;
        for (Manuscript book : references.books(replacement)) {
            int replaced = 0;
            if (replacement.matches(book.getAi())) {
                book.setAi(replacement.getTo());
                replaced++;
            }
            if (replacement.matches(book.getAutoAnnotateModel())) {
                book.setAutoAnnotateModel(replacement.getTo().getUuid());
                replaced++;
            }
            if (replaced > 0) {
                references.saveBook(book);
                count += replaced;
            }
        }
        UserSetting settings = replacement.once("userSetting", () -> settingService.getOrCreate(UserSetting.class));
        int defaults = 0;
        if (replacement.matches(settings.getDefaultModel())) {
            settings.setDefaultModel(replacement.getTo().getId());
            defaults++;
        }
        if (replacement.matches(settings.getDefaultAnnotateModel())) {
            settings.setDefaultAnnotateModel(replacement.getTo().getId());
            defaults++;
        }
        if (defaults > 0) {
            settingService.save(settings);
        }
        return count + defaults;
    }
}
