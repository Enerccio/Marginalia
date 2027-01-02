package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** A page that is drawn: one page of a script, taken over when it was added, so a script that is written again does not change it. */
public class ComicPage {

    public String id = UUID.randomUUID().toString();
    /** The id of the manga it belongs to. */
    public String manga;
    /** The heading of the page in the script. */
    public String title = "";
    public String script = "";
    /** The rows of the page, how many panels each has ("1-2-1"); null for the usual one. */
    public String layout;
    /** Empty until the page is planned. */
    public List<ComicPanel> panels = new ArrayList<>();
    /** Why the plan failed, null when it did not. */
    public String error;
    /** The plans. */
    public List<LogEntry> log = new ArrayList<>();
}
