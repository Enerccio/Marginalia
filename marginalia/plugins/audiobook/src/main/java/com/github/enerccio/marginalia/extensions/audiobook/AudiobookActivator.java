package com.github.enerccio.marginalia.extensions.audiobook;

import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class AudiobookActivator implements BundleActivator {

    private ServiceRegistration<ApplicationExtension> registration;

    @Override
    public void start(BundleContext context) {
        registration = context.registerService(ApplicationExtension.class, new AudiobookExtension(), null);
    }

    @Override
    public void stop(BundleContext context) {
        if (registration != null) {
            registration.unregister();
            registration = null;
        }
    }
}
