package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.marginalia.extensions.loreupdater.model.EntryLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LayerLogEntry;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LayerLogEntry.Action;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreVersion;
import com.github.enerccio.marginalia.extensions.loreupdater.model.VersionSource;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The versions of an entry on a branch, and their changes. A branch is the uuids of its parts in order; a turn written after the
 * branch (the next part) uses the version of the latest part of the branch that has one, the newest of them when a part has more,
 * or the entry's own text when no part has one. No Spring, no database: the service stores what these change.
 */
public final class Versions {

    private Versions() {
    }

    /** The position of the version's part on the branch (1 is the first part, 0 the start of the book), -1 when it is not there. */
    static int position(LoreVersion version, Map<String, Integer> positions) {
        if (version.getPartUuid() == null) {
            return 0;
        }
        Integer position = positions.get(version.getPartUuid());
        return position == null ? -1 : position;
    }

    /** The parts of the branch by uuid, with their positions (the first part is 1). */
    public static Map<String, Integer> positions(List<String> branch) {
        Map<String, Integer> positions = new HashMap<>();
        for (int i = 0; i < branch.size(); i++) {
            positions.put(branch.get(i), i + 1);
        }
        return positions;
    }

    /** The versions of the entry that are on the branch, the one that holds last. */
    public static List<LoreVersion> onBranch(EntryLayer entry, List<String> branch) {
        Map<String, Integer> positions = positions(branch);
        List<LoreVersion> on = new ArrayList<>();
        for (LoreVersion version : entry.getVersions()) {
            if (position(version, positions) >= 0) {
                on.add(version);
            }
        }
        // the order of the list is the order they were made: a stable sort keeps it within a part
        on.sort(Comparator.comparingInt(version -> position(version, positions)));
        return on;
    }

    /** The versions of the entry on other branches (their part is not on this one). */
    public static List<LoreVersion> offBranch(EntryLayer entry, List<String> branch) {
        Map<String, Integer> positions = positions(branch);
        return entry.getVersions().stream().filter(version -> position(version, positions) < 0).toList();
    }

    /** The version that holds after the branch, {@code null} when the entry's own text does. */
    public static LoreVersion effective(EntryLayer entry, List<String> branch) {
        if (entry == null) {
            return null;
        }
        List<LoreVersion> on = onBranch(entry, branch);
        return on.isEmpty() ? null : on.getLast();
    }

    /** The text that holds after the branch. */
    public static String effectiveText(EntryLayer entry, String base, List<String> branch) {
        LoreVersion version = effective(entry, branch);
        return version == null ? base : version.getText();
    }

    /** The version that held before this one on the branch, {@code null} for the entry's own text. */
    public static LoreVersion previous(EntryLayer entry, LoreVersion version, List<String> branch) {
        List<LoreVersion> on = onBranch(entry, branch);
        int index = on.indexOf(version);
        return index > 0 ? on.get(index - 1) : null;
    }

    /**
     * An edit of the text as it holds after the branch (what the Lore tab shows): changes the version of the last part of the
     * branch, or adds one there.
     *
     * @return what goes into the log, {@code null} when nothing changed
     */
    public static LayerLogEntry edit(EntryLayer entry, String base, String text, List<String> branch, long time) {
        String last = branch.isEmpty() ? null : branch.getLast();
        LoreVersion current = effective(entry, branch);
        if (Objects.equals(effectiveText(entry, base, branch), text)) {
            return null;
        }
        if (current != null && Objects.equals(current.getPartUuid(), last)) {
            return change(entry, current, text, time);
        }
        return add(entry, text, last, VersionSource.EDIT, null, time);
    }

    /** A new version. */
    public static LayerLogEntry add(EntryLayer entry, String text, String partUuid, VersionSource source, String reason, long time) {
        LoreVersion version = new LoreVersion(text, partUuid, source, reason, time);
        entry.getVersions().add(version);
        return new LayerLogEntry(Action.ADDED, time, entry, version, text, null);
    }

    /** A new text of a version, {@code null} when it is the same. */
    public static LayerLogEntry change(EntryLayer entry, LoreVersion version, String text, long time) {
        if (Objects.equals(version.getText(), text)) {
            return null;
        }
        String before = version.getText();
        version.setText(text);
        version.setSource(VersionSource.EDIT);
        return new LayerLogEntry(Action.CHANGED, time, entry, version, text, before);
    }

    /** Deletes a version. */
    public static LayerLogEntry delete(EntryLayer entry, LoreVersion version, long time) {
        entry.getVersions().remove(version);
        LayerLogEntry log = new LayerLogEntry(Action.DELETED, time, entry, version, version.getText(), null);
        log.getVersions().add(version.copy());
        return log;
    }

    /**
     * The text was written into the lore entry: the versions of the entry go (into the log, for the revert).
     *
     * @param before the entry's own text before
     */
    public static LayerLogEntry baked(EntryLayer entry, String before, String text, long time) {
        LayerLogEntry log = new LayerLogEntry(Action.BAKED, time, entry, null, text, before);
        entry.getVersions().forEach(version -> log.getVersions().add(version.copy()));
        entry.getVersions().clear();
        return log;
    }
}
