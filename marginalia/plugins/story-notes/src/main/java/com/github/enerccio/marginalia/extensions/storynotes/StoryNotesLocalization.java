package com.github.enerccio.marginalia.extensions.storynotes;

import com.github.enerccio.llm.commons.extensions.PluginLocalizationBundle;

/**
 * Texts of the Story Notes in the languages besides English; the English text is the key.
 */
public class StoryNotesLocalization extends PluginLocalizationBundle {

    public static final StoryNotesLocalization T = new StoryNotesLocalization();

    public static final String NOTES = "Notes";
    public static final String DELETE_THE_NOTE_PAGE = "Delete the note %s?";

    @Override
    protected void loadKeys() {
        ja(NOTES, "ノート");
        zh(NOTES, "笔记");
        fr(NOTES, "Notes");
        es(NOTES, "Notas");
        de(NOTES, "Notizen");
        ko(NOTES, "메모");
        it(NOTES, "Note");

        ja(DELETE_THE_NOTE_PAGE, "ノート「%s」を削除しますか？");
        zh(DELETE_THE_NOTE_PAGE, "删除笔记“%s”吗？");
        fr(DELETE_THE_NOTE_PAGE, "Supprimer la note %s ?");
        es(DELETE_THE_NOTE_PAGE, "¿Eliminar la nota %s?");
        de(DELETE_THE_NOTE_PAGE, "Die Notiz %s löschen?");
        ko(DELETE_THE_NOTE_PAGE, "메모 %s을(를) 삭제하시겠습니까?");
        it(DELETE_THE_NOTE_PAGE, "Eliminare la nota %s?");
    }
}
