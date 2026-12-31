package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.List;

/** A checked picture of a panel that is made again: the best one stays when none of them is good. */
public class ComicTry {

    public String picture;
    public List<String> problems = new ArrayList<>();
    /** How much is wrong with it, 0 for nothing. */
    public int weight;
    /** Only details are wrong: they are notes, the picture can be printed. */
    public boolean good;

    public ComicTry() {
    }

    public ComicTry(String picture, List<String> problems, int weight, boolean good) {
        this.picture = picture;
        this.problems = new ArrayList<>(problems);
        this.weight = weight;
        this.good = good;
    }
}
