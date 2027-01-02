package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.github.enerccio.marginalia.extensions.httphooks.ServerGoneException;
import com.github.enerccio.marginalia.extensions.imagegenerator.ImageGeneratorLog;

import java.util.List;

import static com.github.enerccio.marginalia.extensions.imagegenerator.ImageGeneratorLocalization.*;

/** A backend behind a {@link ServerGate}: the server is there before every image, and an image it was taken away from is made again. */
public class GatedBackend implements ImageBackend {

    private static final int TRIES = 5;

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
                if (attempt == TRIES || cancel.isCancelled() || !isTakenAway(e)) {
                    throw e;
                }
                ImageGeneratorLog.get().info("The image server was taken away, the image is made again");
            }
        }
    }

    /**
     * A connection that breaks in the middle of an image is the server that stops, also when the gate does not know it yet. Any other error is one of the
     * image, unless the gate says that the server is not there.
     */
    private boolean isTakenAway(BackendException e) throws BackendException {
        if (e instanceof ServerGoneException) {
            gate.pause();
            return true;
        }
        return !gate.status().usable();
    }

    /** Only the gate: the server itself runs only while it is needed. */
    @Override
    public void test() throws BackendException {
        gate.status();
    }

    /** The server is not started for the list; an error, not an empty list, which would replace the one from before. */
    @Override
    public List<String> loras() throws BackendException {
        if (!gate.status().usable()) {
            throw new BackendException(T.localized(THE_IMAGE_SERVER_IS_OFF));
        }
        return backend.loras();
    }

    @Override
    public List<String> loras(Cancel cancel) throws BackendException {
        gate.ensure(cancel);
        return backend.loras();
    }
}
