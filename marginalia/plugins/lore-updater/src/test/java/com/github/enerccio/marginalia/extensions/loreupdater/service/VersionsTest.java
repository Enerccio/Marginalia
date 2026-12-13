package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.marginalia.extensions.loreupdater.model.EntryLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LayerLogEntry;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreVersion;
import com.github.enerccio.marginalia.extensions.loreupdater.model.VersionSource;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog.Outcome;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** Which version holds on a branch, the edits of the Lore tab and the revert of the log. */
class VersionsTest {

    private static final String BASE = "Aldric is the king of Varn.";

    private static EntryLayer entry() {
        return new EntryLayer("e1", "lb", "Aldric");
    }

    @Test
    void noVersionKeepsTheEntrysText() {
        assertEquals(BASE, Versions.effectiveText(entry(), BASE, List.of("p1", "p2")));
        assertEquals(BASE, Versions.effectiveText(null, BASE, List.of("p1")));
    }

    @Test
    void theLatestPartOnTheBranchHolds() {
        EntryLayer entry = entry();
        Versions.add(entry, "after p3", "p3", VersionSource.MODEL, null, 1);
        Versions.add(entry, "after p1", "p1", VersionSource.MODEL, null, 2);
        Versions.add(entry, "after x2", "x2", VersionSource.MODEL, null, 3);

        assertEquals(BASE, Versions.effectiveText(entry, BASE, List.of()));
        assertEquals("after p1", Versions.effectiveText(entry, BASE, List.of("p1", "p2")));
        assertEquals("after p3", Versions.effectiveText(entry, BASE, List.of("p1", "p2", "p3", "p4")));
        // the other branch has its own version, the first part is shared
        assertEquals("after x2", Versions.effectiveText(entry, BASE, List.of("p1", "x2")));
        assertEquals(List.of("after x2"), Versions.offBranch(entry, List.of("p1", "p2", "p3")).stream().map(LoreVersion::getText).toList());
    }

    @Test
    void aVersionFromTheStartHoldsBeforeAnyPart() {
        EntryLayer entry = entry();
        Versions.add(entry, "start", null, VersionSource.EDIT, null, 1);
        Versions.add(entry, "after p2", "p2", VersionSource.EDIT, null, 2);
        assertEquals("start", Versions.effectiveText(entry, BASE, List.of()));
        assertEquals("start", Versions.effectiveText(entry, BASE, List.of("p1")));
        LoreVersion last = Versions.effective(entry, List.of("p1", "p2"));
        assertEquals("after p2", last.getText());
        assertEquals("start", Versions.previous(entry, last, List.of("p1", "p2")).getText());
    }

    @Test
    void theNewestOfAPartHolds() {
        EntryLayer entry = entry();
        Versions.add(entry, "first", "p1", VersionSource.MODEL, null, 1);
        Versions.add(entry, "second", "p1", VersionSource.EDIT, null, 2);
        assertEquals("second", Versions.effectiveText(entry, BASE, List.of("p1")));
    }

    @Test
    void anEditAddsAVersionAtTheLastPartThenChangesIt() {
        EntryLayer entry = entry();
        Versions.add(entry, "after p1", "p1", VersionSource.MODEL, null, 1);
        List<String> branch = List.of("p1", "p2");

        LayerLogEntry added = Versions.edit(entry, BASE, "edited at p2", branch, 2);
        assertEquals(LayerLogEntry.Action.ADDED, added.getAction());
        assertEquals(2, entry.getVersions().size());
        assertEquals("p2", entry.getVersions().get(1).getPartUuid());

        LayerLogEntry changed = Versions.edit(entry, BASE, "edited again", branch, 3);
        assertEquals(LayerLogEntry.Action.CHANGED, changed.getAction());
        assertEquals("edited at p2", changed.getPreviousText());
        assertEquals(2, entry.getVersions().size());
        assertEquals("edited again", Versions.effectiveText(entry, BASE, branch));
        // the version of the first part is left alone
        assertEquals("after p1", Versions.effectiveText(entry, BASE, List.of("p1")));

        assertNull(Versions.edit(entry, BASE, "edited again", branch, 4));
    }

    @Test
    void anEditOfABookWithoutPartsHoldsFromTheStart() {
        EntryLayer entry = entry();
        Versions.edit(entry, BASE, "new", List.of(), 1);
        assertNull(entry.getVersions().getFirst().getPartUuid());
    }

    @Test
    void theLogTakesChangesBack() {
        LoreLayer layer = new LoreLayer();
        EntryLayer entry = layer.findOrAdd("e1", "lb", "Aldric");
        Map<String, String> bases = new HashMap<>(Map.of("e1", BASE));
        LayerUndo undo = new LayerUndo(layer, new LayerUndo.Base() {
            @Override
            public String text(String entryUuid) {
                return bases.get(entryUuid);
            }

            @Override
            public void write(String entryUuid, String text) {
                bases.put(entryUuid, text);
            }
        });

        LayerLogEntry added = Versions.add(entry, "v1", "p1", VersionSource.MODEL, "crowned", 1);
        LayerLogEntry changed = Versions.change(entry, entry.getVersions().getFirst(), "v1 edited", 2);
        TrackerChangeLog.add(layer.getChangeLog(), List.of(added, changed));

        // the version is not as the addition left it: the addition can't be taken back before the edit
        assertEquals(Outcome.ALREADY_HANDLED, undo.check(added));
        assertEquals(Outcome.REVERTED, TrackerChangeLog.revert(layer.getChangeLog(), changed.getId(), undo));
        assertEquals("v1", entry.getVersions().getFirst().getText());
        assertEquals(Outcome.REVERTED, TrackerChangeLog.revert(layer.getChangeLog(), added.getId(), undo));
        assertTrue(entry.getVersions().isEmpty());

        // a bake writes the entry and drops the versions; the revert brings both back
        Versions.add(entry, "v2", "p2", VersionSource.MODEL, null, 3);
        bases.put("e1", "v2");
        LayerLogEntry baked = Versions.baked(entry, BASE, "v2", 4);
        TrackerChangeLog.add(layer.getChangeLog(), List.of(baked));
        assertEquals(Outcome.REVERTED, TrackerChangeLog.revert(layer.getChangeLog(), baked.getId(), undo));
        assertEquals(BASE, bases.get("e1"));
        assertEquals("v2", entry.getVersions().getFirst().getText());

        // a deletion comes back too, but not while the version is there
        LoreVersion version = entry.getVersions().getFirst();
        LayerLogEntry deleted = Versions.delete(entry, version, 5);
        TrackerChangeLog.add(layer.getChangeLog(), List.of(deleted));
        assertEquals(Outcome.REVERTED, TrackerChangeLog.revert(layer.getChangeLog(), deleted.getId(), undo));
        assertEquals(version.getId(), entry.getVersions().getFirst().getId());
    }

    @Test
    void aBakeIsNotTakenBackAfterTheEntryChanged() {
        LoreLayer layer = new LoreLayer();
        EntryLayer entry = layer.findOrAdd("e1", "lb", "Aldric");
        Versions.add(entry, "v1", "p1", VersionSource.MODEL, null, 1);
        LayerLogEntry baked = Versions.baked(entry, BASE, "v1", 2);
        LayerUndo undo = new LayerUndo(layer, new LayerUndo.Base() {
            @Override
            public String text(String entryUuid) {
                return "edited by hand";
            }

            @Override
            public void write(String entryUuid, String text) {
                fail("must not write");
            }
        });
        assertEquals(Outcome.ALREADY_HANDLED, undo.check(baked));
    }
}
