package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.service.impl.NotificationServiceImpl;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.service.StoryNotifications;
import com.github.enerccio.marginalia.loc.M_L;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * The notification service with Marginalia's own built-in sources ({@link StoryNotifications}) listed first, before the
 * platform's summaries and help assistant.
 */
public class MarginaliaNotificationService extends NotificationServiceImpl {

    @Autowired
    private Localization localization;

    @Override
    protected void registerBuiltIn() {
        registerBuiltIn(new Source(StoryNotifications.GENERATION, () -> localization.getValue(M_L.LABEL_STORY_GENERATION)));
        registerBuiltIn(new Source(StoryNotifications.ANNOTATE, () -> localization.getValue(L.LABEL_ANNOTATE_WITH_AI), true));
        registerBuiltIn(new Source(StoryNotifications.REDRAFT, () -> localization.getValue(L.LABEL_REDRAFT), true));
        registerBuiltIn(new Source(StoryNotifications.IMPERSONATE, () -> localization.getValue(L.LABEL_IMPERSONATE)));
        super.registerBuiltIn();
    }
}
