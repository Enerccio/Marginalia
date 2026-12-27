package com.github.enerccio.marginalia.extensions.storyboard.logic;

import java.util.ArrayList;
import java.util.List;

/** Reads the complete objects of the first array of a JSON answer that is still being written. */
public final class ArrayScanner {

    private ArrayScanner() {
    }

    /** The texts of the objects that are complete. */
    public static List<String> completeObjects(String json) {
        List<String> objects = new ArrayList<>();
        int position = json.indexOf('[');
        if (position < 0) {
            return objects;
        }
        int depth = 0;
        int start = -1;
        boolean inString = false;
        for (int i = position + 1; i < json.length(); i++) {
            char c = json.charAt(i);
            if (inString) {
                if (c == '\\') {
                    i++;
                } else if (c == '"') {
                    inString = false;
                }
            } else if (c == '"') {
                inString = true;
            } else if (c == '{' || c == '[') {
                if (depth++ == 0) {
                    start = i;
                }
            } else if (c == '}' || c == ']') {
                if (--depth < 0) {
                    break;
                }
                if (depth == 0) {
                    objects.add(json.substring(start, i + 1));
                }
            }
        }
        return objects;
    }
}
