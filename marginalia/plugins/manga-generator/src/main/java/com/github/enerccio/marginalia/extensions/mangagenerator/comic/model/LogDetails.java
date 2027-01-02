package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.List;

/** The texts of a {@link LogEntry}: what a model was sent and what it said. */
public class LogDetails {

    /** An answer of a language model; there are two when the first was not in the form it was asked for. */
    public static class Answer {
        /** What the model thought before it answered, empty when it does not tell. */
        public String reasoning = "";
        public String text = "";
        /** Why it could not be used, null when it could. */
        public String error;
    }

    /** The name of the AI or of the image backend. */
    public String model;
    public String prompt;
    public long millis;
    /** Of an image model. */
    public int width;
    public int height;
    public long seed;
    /** Why it failed, null when it did not. */
    public String error;
    public List<Answer> answers = new ArrayList<>();
}
