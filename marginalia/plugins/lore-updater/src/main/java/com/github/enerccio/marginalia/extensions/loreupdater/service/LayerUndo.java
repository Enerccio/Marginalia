package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.marginalia.extensions.loreupdater.model.EntryLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LayerLogEntry;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreVersion;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog.Outcome;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog.Undo;

import java.util.Objects;

/**
 * Takes a change of the log back, while things are as the change left them: a version that was edited or deleted since, or a lore
 * entry whose text changed after it was baked, is left alone.
 */
public class LayerUndo implements Undo<LayerLogEntry> {

    /** The text of a lore entry, for the revert of a bake. */
    public interface Base {
        /** The entry's own text, {@code null} when the entry is gone. */
        String text(String entryUuid);

        /** Writes the entry's own text. */
        void write(String entryUuid, String text);
    }

    private final LoreLayer layer;
    private final Base base;

    public LayerUndo(LoreLayer layer, Base base) {
        this.layer = layer;
        this.base = base;
    }

    @Override
    public Outcome check(LayerLogEntry log) {
        EntryLayer entry = layer.find(log.getCharacterId());
        return switch (log.getAction()) {
            case ADDED, CHANGED -> {
                LoreVersion version = entry == null ? null : entry.find(log.getItemId());
                if (version == null) {
                    yield Outcome.GONE;
                }
                yield Objects.equals(version.getText(), log.getText()) ? Outcome.REVERTED : Outcome.ALREADY_HANDLED;
            }
            case DELETED -> entry != null && entry.find(log.getItemId()) != null ? Outcome.ALREADY_HANDLED : Outcome.REVERTED;
            case BAKED -> {
                String text = base.text(log.getCharacterId());
                if (text == null) {
                    yield Outcome.GONE;
                }
                yield Objects.equals(text, log.getText()) && (entry == null || entry.getVersions().isEmpty())
                        ? Outcome.REVERTED : Outcome.ALREADY_HANDLED;
            }
        };
    }

    @Override
    public void undo(LayerLogEntry log) {
        EntryLayer entry = layer.find(log.getCharacterId());
        switch (log.getAction()) {
            case ADDED -> entry.getVersions().remove(entry.find(log.getItemId()));
            case CHANGED -> entry.find(log.getItemId()).setText(log.getPreviousText());
            case DELETED -> {
                EntryLayer target = entry != null ? entry : layer.findOrAdd(log.getCharacterId(), null, log.getCharacterName());
                log.getVersions().forEach(version -> target.getVersions().add(version.copy()));
            }
            case BAKED -> {
                base.write(log.getCharacterId(), log.getPreviousText());
                EntryLayer target = entry != null ? entry : layer.findOrAdd(log.getCharacterId(), null, log.getCharacterName());
                log.getVersions().forEach(version -> target.getVersions().add(version.copy()));
            }
        }
    }
}
