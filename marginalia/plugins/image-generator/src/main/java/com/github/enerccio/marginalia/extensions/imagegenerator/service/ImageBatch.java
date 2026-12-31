package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import com.github.enerccio.marginalia.extensions.httphooks.BackendException;

/**
 * Many images in a row: the GPU lock is taken once and the requests before and after are made once around all of them, so a server that is started for the
 * images is not stopped between two. The next image is asked for when the one before it is there: it can use it as a reference.
 */
public final class ImageBatch {

    /** The work of the one who wants the images. */
    public interface Work {

        /** The next image to make, null when there is none left. */
        ImageRequest next();

        /** The image, or what went wrong with it; the batch goes on. */
        void done(byte[] image, BackendException error);
    }

    private ImageBatch() {
    }

    /**
     * Runs on a worker thread until there is no image left or it is cancelled.
     *
     * @throws BackendException the GPU could not be taken or a request before the images failed: nothing was made
     */
    public static void run(ImageJob.Gpu gpu, ImageBackend backend, ImageJob.Hooks before, ImageJob.Hooks after, Work work, ImageBackend.Cancel cancel)
            throws BackendException {
        // nothing to do: the server is not started for it
        ImageRequest request = cancel.isCancelled() ? null : work.next();
        if (request == null) {
            return;
        }
        try (ImageJob.Lease _ = gpu.take(cancel)) {
            before.run();
            try {
                while (request != null && !cancel.isCancelled()) {
                    byte[] image = null;
                    BackendException error = null;
                    try {
                        image = backend.generate(request, cancel);
                    } catch (BackendException e) {
                        error = e;
                    }
                    if (!cancel.isCancelled() || image != null) {
                        work.done(image, error);
                    }
                    request = cancel.isCancelled() ? null : work.next();
                }
            } finally {
                try {
                    after.run();
                } catch (BackendException e) {
                    ImageGeneratorLogs.warn("The request after the images failed: {}", e.getMessage());
                }
            }
        }
    }
}
