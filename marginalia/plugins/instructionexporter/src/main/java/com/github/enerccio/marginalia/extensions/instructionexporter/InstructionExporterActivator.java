package com.github.enerccio.marginalia.extensions.instructionexporter;

import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class InstructionExporterActivator implements BundleActivator {

    private ServiceRegistration<ApplicationExtension> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        InstructionExporterExtension extension = new InstructionExporterExtension();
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
