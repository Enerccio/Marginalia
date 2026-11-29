package com.github.enerccio.marginalia.extensions.knowledgetracker;

import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class KnowledgeTrackerActivator implements BundleActivator {

    private ServiceRegistration<ApplicationExtension> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        KnowledgeTrackerExtension extension = new KnowledgeTrackerExtension();
        registration = context.registerService(ApplicationExtension.class, extension, null);
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        if (registration != null) {
            registration.unregister();
            registration = null;
        }
    }
}
