package com.github.enerccio.marginalia.extensions.nameprovider;

import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class NameProviderActivator implements BundleActivator {

    private ServiceRegistration<ApplicationExtension> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        registration = context.registerService(ApplicationExtension.class, new NameProviderExtension(), null);
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        if (registration != null) {
            registration.unregister();
            registration = null;
        }
    }
}
