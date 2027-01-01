package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.github.enerccio.marginalia.extensions.httphooks.Http;
import com.github.enerccio.marginalia.extensions.httphooks.UrlGuard;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * A gate in front of a ComfyUI that shares its GPU: it takes the card and starts the server when it is asked to ({@code POST /_gpu/start}, answered at
 * once) and tells how far it is ({@code GET /_gpu/status}: {@code state} off, queued, switching, on or restoring, {@code ready} true when ComfyUI answers).
 * It gives the card back by itself when somebody else wants it and ComfyUI has nothing to do, also between two images, so it is asked before every image.
 * It is never told to stop: that would cut off the work of others.
 */
public class ServerGate {

    private static final long POLL_MILLIS = 2000;
    private static final int LIMIT_MINUTES = 120;

    private final String address;
    /** How often a start is asked for again after the connection behind the gate was lost: with two polls in between about a minute. */
    private static final int LOST_TRIES = 15;

    private final String origin;
    private final boolean local;
    private final long pollMillis;

    /** @param origin the {@code Origin} header the gate wants, blank for none */
    public ServerGate(String address, String origin, boolean local) {
        this(address, origin, local, POLL_MILLIS);
    }

    ServerGate(String address, String origin, boolean local, long pollMillis) {
        this.address = address.strip().replaceAll("/+$", "");
        this.origin = origin;
        this.local = local;
        this.pollMillis = pollMillis;
    }

    /** What the gate says about the server. */
    public record Status(String state, boolean ready, int position, String holder, String error) {

        public boolean usable() {
            return ready && "on".equals(state);
        }
    }

    /**
     * Starts the server when it does not run and waits until it can be used, however long somebody else has the card (up to two hours).
     *
     * @throws BackendException it was cancelled, the server could not be started or the time is over
     */
    public void ensure(ImageBackend.Cancel cancel) throws BackendException {
        long deadline = System.nanoTime() + LIMIT_MINUTES * 60_000_000_000L;
        boolean asked = false;
        int lost = 0;
        while (true) {
            Status status = status();
            if (status.usable()) {
                cancel.waiting(null);
                return;
            }
            if ("off".equals(status.state())) {
                // whoever shares out the card was started again and has forgotten the request: it is made again for a while
                boolean again = asked && status.error() != null && status.error().toLowerCase(Locale.ROOT).contains("connection") && lost++ < LOST_TRIES;
                if (again) {
                    ImageGeneratorLogs.info("The start of the image server is asked for again: {}", status.error());
                    cancel.waiting(status);
                    pause();
                    if (cancel.isCancelled()) {
                        throw new BackendException("Cancelled");
                    }
                }
                if (!again && asked && status.error() != null) {
                    throw new BackendException("The image server could not be started: " + status.error());
                }
                // 409: it still gives the card back
                asked = start();
            }
            cancel.waiting(status);
            if (System.nanoTime() > deadline) {
                throw new BackendException("The image server was not ready in " + LIMIT_MINUTES + " minutes");
            }
            pause();
            if (cancel.isCancelled()) {
                throw new BackendException("Cancelled");
            }
        }
    }

    /** Gives the gate time to notice what happened. */
    void pause() throws BackendException {
        try {
            Thread.sleep(pollMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new BackendException("Interrupted", e);
        }
    }

    Status status() throws BackendException {
        HttpResponse<byte[]> response = Http.send(request("/_gpu/status").GET().build());
        Http.requireOk(response, "Asking the gate of the image server");
        try {
            JsonObject o = JsonParser.parseString(new String(response.body(), StandardCharsets.UTF_8)).getAsJsonObject();
            return new Status(text(o, "state"), o.has("ready") && o.get("ready").isJsonPrimitive() && o.get("ready").getAsBoolean(),
                    o.has("position") && o.get("position").isJsonPrimitive() ? o.get("position").getAsInt() : 0, text(o, "holder"), text(o, "error"));
        } catch (RuntimeException e) {
            throw new BackendException("The gate of the image server answered with something else than its status: " + Http.excerpt(response), e);
        }
    }

    private boolean start() throws BackendException {
        HttpResponse<byte[]> response = Http.send(request("/_gpu/start").POST(HttpRequest.BodyPublishers.noBody()).build());
        if (response.statusCode() == 409) {
            return false;
        }
        Http.requireOk(response, "Starting the image server");
        return true;
    }

    private HttpRequest.Builder request(String path) throws BackendException {
        HttpRequest.Builder builder = Http.request(UrlGuard.check(address + path, local), 30);
        if (origin != null && !origin.isBlank()) {
            builder.header("Origin", origin.strip());
        }
        return builder;
    }

    private static String text(JsonObject o, String name) {
        return o.has(name) && o.get(name).isJsonPrimitive() && !o.get(name).getAsString().isBlank() ? o.get(name).getAsString() : null;
    }
}
