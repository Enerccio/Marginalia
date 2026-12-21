package com.github.enerccio.marginalia.domain.collections;

/**
 * How explicit the content of a lorebook is, and how explicit the content a model may be sent is (its limit). Ordered from
 * the mildest: a model sees a lorebook when the rating of the lorebook is not above its limit, see
 * {@link com.github.enerccio.marginalia.domain.service.ContentGate}.
 */
public enum ContentRating {

    GENERAL, MATURE, EXPLICIT;

    /** Whether content of {@code rating} may go to a model with this limit; a null rating is {@link #GENERAL}. */
    public boolean allows(ContentRating rating) {
        return (rating == null ? GENERAL : rating).ordinal() <= ordinal();
    }

    /** The stricter (lower) of the two limits; null is no limit. */
    public static ContentRating stricter(ContentRating a, ContentRating b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        return a.ordinal() <= b.ordinal() ? a : b;
    }

    /** The higher (more explicit) of the two ratings; null is general. */
    public static ContentRating higher(ContentRating a, ContentRating b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        return a.ordinal() >= b.ordinal() ? a : b;
    }

    /** The value of the name, null when it is none of them. */
    public static ContentRating parse(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        try {
            return valueOf(name.strip().toUpperCase(java.util.Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
