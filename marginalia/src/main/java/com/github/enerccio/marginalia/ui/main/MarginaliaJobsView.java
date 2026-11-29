package com.github.enerccio.marginalia.ui.main;

import com.github.enerccio.llm.commons.ui.main.JobsView;
import com.github.enerccio.llm.commons.utils.BuildInfo;
import com.github.enerccio.marginalia.loc.M_L;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Configurable;

/** {@code /jobs} of Marginalia: the platform's {@link JobsView} with Marginalia's login. */
@Route("jobs")
@Configurable(preConstruction = true)
public class MarginaliaJobsView extends JobsView {

    @Override
    protected String getAppTitle() {
        return "Marginalia";
    }

    @Override
    protected String getAppDescription() {
        return loc.getValue(M_L.LABEL_APP_DESC);
    }

    @Override
    protected String getAppAdditionalInformation() {
        return BuildInfo.current().getNamedShortText();
    }
}
