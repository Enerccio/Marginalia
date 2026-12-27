package com.github.enerccio.marginalia.extensions.storyboard.service;

/** A video could not be taken in; the message is for the user. */
public class VideoException extends Exception {

    public VideoException(String message) {
        super(message);
    }

    public VideoException(String message, Throwable cause) {
        super(message, cause);
    }
}
