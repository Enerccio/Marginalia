package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.List;

/** What is known about the sheet of an outfit, or about its back view. */
public class SheetState {

    /** The picture that was there before the last work on it, null for none. */
    public String previous;
    /** {@link #previous} is the same drawing with other colours. */
    public boolean previousIsTheSameDrawing;
    /** What the check found. */
    public List<String> problems = new ArrayList<>();
    /** The check, or the author, found it good. */
    public boolean good;
    /** What the author wants of the picture; the checks and every new try get it until the author removes it. */
    public String note = "";
    /** Why the check failed, null when it did not. */
    public String error;
}
