package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.DialogueLine;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** The dialogue of a clip as text to edit: {@code Name: words (how)}, one line for each. */
public final class DialogueText {

    private static final Pattern LINE = Pattern.compile("(?:([^:\uFF1A]{1,60})[:\uFF1A]\\s*)?(.*?)(?:\\s*\\(([^()]*)\\))?");

    private DialogueText() {
    }

    public static String write(List<DialogueLine> dialogue) {
        StringBuilder text = new StringBuilder();
        for (DialogueLine line : dialogue) {
            text.append(text.isEmpty() ? "" : "\n").append(line.speaker.isBlank() ? "" : line.speaker + ": ").append(line.line)
                    .append(line.delivery.isBlank() ? "" : " (" + line.delivery + ")");
        }
        return text.toString();
    }

    public static List<DialogueLine> read(String text) {
        List<DialogueLine> dialogue = new ArrayList<>();
        for (String line : text.split("\\R")) {
            Matcher matcher = LINE.matcher(line.strip());
            if (matcher.matches() && !matcher.group(2).isBlank()) {
                dialogue.add(new DialogueLine(group(matcher, 1), group(matcher, 2), group(matcher, 3)));
            }
        }
        return dialogue;
    }

    private static String group(Matcher matcher, int group) {
        return matcher.group(group) == null ? "" : matcher.group(group).strip();
    }
}
