package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

/** A place of the book with its light, the same words for every panel that shows it. */
public class ComicPlace {

    public String name = "";
    public String look = "";

    public ComicPlace() {
    }

    public ComicPlace(String name, String look) {
        this.name = name;
        this.look = look;
    }
}
