package com.github.enerccio.marginalia.extensions.temporarynpcs.service;

import com.github.enerccio.marginalia.extensions.temporarynpcs.model.EffectiveNpc;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.TemporaryNpc;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * The text work of the plugin, without services: what the model reads of the NPCs and the search of the list.
 */
public final class NpcText {

    private NpcText() {
    }

    /**
     * What the prompt gets of the NPCs: each one as its name on a line of its own ({@code ### Name}) followed by its text, blank lines
     * between them, in the order given. An NPC with neither name nor text is left out.
     *
     * @return the text, empty when there is nothing
     */
    public static String render(List<TemporaryNpc> npcs) {
        List<String> blocks = new ArrayList<>();
        for (TemporaryNpc npc : npcs) {
            String name = StringUtils.strip(npc.getName());
            String text = StringUtils.strip(npc.getText());
            if (StringUtils.isEmpty(name) && StringUtils.isEmpty(text)) {
                continue;
            }
            if (StringUtils.isEmpty(name)) {
                blocks.add(text);
            } else if (StringUtils.isEmpty(text)) {
                blocks.add("### " + name);
            } else {
                blocks.add("### " + name + "\n" + text);
            }
        }
        return String.join("\n\n", blocks);
    }

    /**
     * The NPCs that match the search: every word of it (separated by spaces) is in the name or the text, ignoring case. A blank search
     * matches all of them.
     */
    public static List<EffectiveNpc> search(List<EffectiveNpc> npcs, String query) {
        if (StringUtils.isBlank(query)) {
            return npcs;
        }
        String[] words = query.toLowerCase(Locale.ROOT).trim().split("\\s+");
        List<EffectiveNpc> result = new ArrayList<>();
        for (EffectiveNpc item : npcs) {
            String haystack = (StringUtils.defaultString(item.npc().getName()) + "\n" + StringUtils.defaultString(item.npc().getText()))
                    .toLowerCase(Locale.ROOT);
            boolean all = true;
            for (String word : words) {
                if (!haystack.contains(word)) {
                    all = false;
                    break;
                }
            }
            if (all) {
                result.add(item);
            }
        }
        return result;
    }
}
