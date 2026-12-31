package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.github.enerccio.marginalia.extensions.imagegenerator.ImageGeneratorLog;

import java.util.List;

/** A backend behind a {@link ServerGate}: the server is there before every image, and an image it was taken away from is made again. */
public class GatedBackend implements ImageBackend {

    private static final int TRIES = 3;

    private final ImageBackend backend;
    private final ServerGate gate;

    public GatedBackend(ImageBackend backend, ServerGate gate) {
        this.backend = backend;
        this.gate = gate;
    }

    @Override
    public byte[] generate(ImageRequest request, Cancel cancel) throws BackendException {
        for (int attempt = 1; ; attempt++) {
            gate.ensure(cancel);
            try {
                return backend.generate(request, cancel);
            } catch (BackendException e) {
                if (attempt == TRIES || cancel.isCancelled() || gate.status().usable()) {
                    throw e;
                }
                ImageGeneratorLog.get().info("The image server was taken away, the image is made again");
            }
        }
    }

    /** Only the gate: the server itself runs only while it is needed. */
    @Override
    public void test() throws BackendException {
        gate.status();
    }

    @Override
    public List<String> loras() throws BackendException {
        return gate.status().usable() ? backend.loras() : List.of();
    }
}
