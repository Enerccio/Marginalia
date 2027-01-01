package com.github.enerccio.marginalia.extensions.formsofaddress.ui;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * CSS classes used only by this plugin; the rules are in {@code formsofaddress.css} inside the bundle and the application
 * puts them into the page while the extension is loaded (see {@code ExtensionHasCss}).
 */
public final class AddressStyles {

    public static final String CONTROLS = "forms-of-address-controls";
    public static final String HINT = "forms-of-address-hint";
    public static final String MATRIX = "forms-of-address-matrix";
    public static final String CORNER = "forms-of-address-corner";
    public static final String NAME = "forms-of-address-name";
    public static final String SELF = "forms-of-address-self";
    public static final String INPUT = "forms-of-address-input";

    private static final String RESOURCE = "/formsofaddress.css";

    private static volatile String css;

    private AddressStyles() {
    }

    /** The text of {@code formsofaddress.css}, read once. */
    public static String css() {
        if (css == null) {
            try (InputStream in = AddressStyles.class.getResourceAsStream(RESOURCE)) {
                if (in == null) {
                    throw new IllegalStateException("Missing " + RESOURCE);
                }
                css = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        return css;
    }
}
