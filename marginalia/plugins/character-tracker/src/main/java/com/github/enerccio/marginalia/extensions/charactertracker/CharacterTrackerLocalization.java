package com.github.enerccio.marginalia.extensions.charactertracker;

import com.github.enerccio.llm.commons.extensions.PluginLocalizationBundle;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.*;

import com.github.enerccio.llm.commons.loc.Language;

import java.util.Map;

/**
 * Texts of the Character Tracker in the languages besides English; the English text is the key.
 */
public class CharacterTrackerLocalization extends PluginLocalizationBundle {

    public static final CharacterTrackerLocalization T = new CharacterTrackerLocalization();

    // the built-in prompts of the relationships, one object per prompt language
    private final RelationDefaults englishDefaults = new RelationDefaults();
    private final Map<Language, RelationDefaults> translatedDefaults = Map.of(JA, new RelationDefaultsJA(), ZH, new RelationDefaultsZH(),
            FR, new RelationDefaultsFR(), ES, new RelationDefaultsES(), DE, new RelationDefaultsDE(), IT, new RelationDefaultsIT(),
            KO, new RelationDefaultsKO());

    /** The built-in prompts of the relationships in the prompt language of the user. */
    public RelationDefaults defaults() {
        return forPromptLanguage(englishDefaults, translatedDefaults);
    }

    public static final String CHARACTERS = "Characters";
    public static final String RELATIONSHIP_MAP = "Relationship map";
    public static final String THERE_ARE_NO_RELATIONSHIPS = "There are no relationships yet. Add them in the dialog of a character.";
    public static final String DOUBLE_CLICK_A_CHARACTER = "Double-click a character to arrange the map around it. Drag to move, scroll to zoom.";
    public static final String CLOSE = "Close";
    public static final String ADD = "Add";
    public static final String ADD_NEW_CHARACTER = "Add new character";
    public static final String MORE_ACTIONS = "More actions";
    public static final String IMPORT_LORE_ENTRIES_AS_CHARACTERS = "Import lore entries as characters";
    public static final String CHARACTERS_IN_THE_PROMPT = "Characters in the prompt";
    public static final String IN_PROMPT = "In prompt";
    public static final String INSERT_THE_CHARACTERS_AND_THEIR = "Insert the characters and their relationships into the prompt of every generation";
    public static final String DEPTH = "Depth";
    public static final String MESSAGES_AFTER_THE_CHARACTERS = "Messages after the characters: 0 = after the instructions, 1 = right before them";
    public static final String ROLE_OF_THE_MESSAGE = "Role of the message with the characters";
    public static final String SYSTEM = "System";
    public static final String ASSISTANT = "Assistant";
    public static final String USER = "User";
    public static final String IMPORTED_CHARACTERS = "Imported %d characters";
    public static final String SHOW_ICON_AND_NOTE = "Show icon and note";
    public static final String EDIT_CHARACTER = "Edit character";
    public static final String DELETE_CHARACTER = "Delete character";
    public static final String NO_ICON_OR_NOTE = "No icon or note";
    public static final String DELETE_THE_CHARACTER_AND_ALL = "Delete the character %s and all its relationships?";
    public static final String THIS_CHARACTER_OTHER_CHARACTER = "This character → other character";
    public static final String OTHER_CHARACTER_THIS_CHARACTER = "Other character → this character";
    public static final String BOTH_WAYS = "Both ways (↔)";
    public static final String NEW_CHARACTER = "New character";
    public static final String SAVE_THE_CHARACTER_TO_ADD = "Save the character to add its relationships.";
    public static final String SAVE = "Save";
    public static final String CANCEL = "Cancel";
    public static final String NAME = "Name";
    public static final String TAGLINE = "Tagline";
    public static final String NOTE = "Note";
    public static final String ICON = "Icon";
    public static final String THE_FILE = "The file is not an image that can be read";
    public static final String UPLOAD_ICON = "Upload icon";
    public static final String THE_FILE_IS_NOT_AN_IMAGE = "The file is not an image or it is too big";
    public static final String REMOVE_ICON = "Remove icon";
    public static final String ICON_SCALED_DOWN = "Icon (scaled down to at most %1$d x %1$d pixels)";
    public static final String COLOR = "Color";
    public static final String CHARACTER = "Character";
    public static final String DELETE_RELATIONSHIP = "Delete relationship";
    public static final String RELATIONSHIPS = "Relationships";
    public static final String SEARCH_CHARACTER = "Search character";
    public static final String DIRECTION = "Direction";
    public static final String ADD_RELATIONSHIP = "Add relationship";
    public static final String CHOOSE_A_CHARACTER_AND_ENTER = "Choose a character and enter the name of the relationship";
    public static final String THERE_IS_NO_OTHER_CHARACTER = "There is no other character yet";
    public static final String THERE_ARE_UNSAVED_CHANGES_DISCARD = "There are unsaved changes. Discard them?";
    public static final String THE_NAME_IS_REQUIRED = "The name is required";
    public static final String THE_LOREBOOK_OF_THE_BOOK = "The lorebook of the book has no entries.";
    public static final String IMPORT = "Import";
    public static final String EMPTY = "(empty)";
    public static final String IMPORT_D = "Import (%d)";
    public static final String DELETE_THE_RELATIONSHIP = "Delete the relationship %s?";
    public static final String PICK_THE_POV_CHARACTER = "Pick the POV character (Ctrl/Cmd+click adds another one)";
    public static final String ADD_A_PRESENT_CHARACTER = "Add a present character (Ctrl/Cmd+click keeps the list open)";
    public static final String THERE_ARE_NO_CHARACTERS_YET = "There are no characters yet";
    public static final String IMPORT_CHARACTERS_FROM_LORE_WITH_AI = "Import characters from lore with AI";
    public static final String ALSO_IMPORT_THE_RELATIONSHIPS = "Also import the relationships between the characters";
    public static final String EXTRA_INSTRUCTIONS = "Extra instructions";
    public static final String ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT = "Added to the prompt for this import only, e.g. \"only the main characters\"";
    public static final String THE_LOREBOOK_HAS_D_ENTRIES = "The lorebook of the book has %d entries; the model reads all of them.";
    public static final String THE_PROMPT_IS_SET_IN_THE_SETTINGS = "The prompt is set in Settings → Extension Settings → Character Tracker.";
    public static final String STATUS = "Status";
    public static final String NEW_CHARACTER_STATUS = "New";
    public static final String FILLS_EMPTY_FIELDS = "Fills empty fields";
    public static final String STOP = "Stop";
    public static final String READ_THE_LORE = "Read the lore";
    public static final String CHOOSE_A_MODEL = "Choose a model";
    public static final String REQUEST_D_OF_D_ENTRIES = "Request %d of %d (entries %d–%d of %d)";
    public static final String THINKING = "thinking…";
    public static final String D_CHARACTERS_WRITTEN = "%d characters written";
    public static final String THE_REQUEST_FAILED = "Request %d failed: %s";
    public static final String THE_ANSWER_COULD_NOT_BE_READ = "The answer to request %d could not be read: %s";
    public static final String FOUND_D_CHARACTERS = "The model found %d characters.";
    public static final String D_ARE_ALREADY_IN_THE_TRACKER = "%d of them are already in the tracker with nothing to add.";
    public static final String NOTHING_NEW_TO_IMPORT = "There is nothing new to import.";
    public static final String CHECK_WHAT_TO_IMPORT = "Check what to import.";
    public static final String IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS = "Imported %d new characters, updated %d, added %d relationships";
    public static final String CHARACTER_TRACKER = "Character Tracker";
    public static final String LORE_IMPORT_PROMPT = "Prompt of the import from lore";
    public static final String THE_PROMPT_OF_IMPORT_CHARACTERS_WITH = "Tells the model what to read from the lorebook entries in Import characters from lore with AI; empty uses the built-in prompt. The plugin adds the format of the answer after it.";
    public static final String LORE_TOKENS_PER_REQUEST = "Tokens of lore per request";
    public static final String AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK = "At most this many tokens of lorebook entries go into one request of the import; empty sends as many as the model's context takes. Smaller parts make shorter answers but more requests.";
    public static final String READ_THE_STORY_FOR_THE_RELATIONSHIPS = "Character Tracker: read the story for the relationships";
    public static final String RELATIONSHIPS_PROMPT = "Prompt of the relationships";
    public static final String RELATIONSHIPS_TIDY_PROMPT = "Prompt of the tidy of the relationships";
    public static final String THE_SYSTEM_MESSAGE_OF_THE_READING = "The system message that tells the model how to read the story for what changed between the characters. Keep the JSON answer format, the plugin reads it. Empty = the inherited one, else the built-in text.";
    public static final String THE_SYSTEM_MESSAGE_OF_THE_TIDY = "The system message of the tidy, which drops, rewords and merges relationships. Keep the JSON answer format, the plugin reads it. Empty = the inherited one, else the built-in text.";
    public static final String SETTINGS = "Settings";
    public static final String LOCK = "Lock";
    public static final String UNLOCK = "Unlock";
    public static final String REMOVE = "Remove";
    public static final String RESTORE = "Restore";
    public static final String MAKE_IT_CURRENT_AGAIN = "Make it current again";
    public static final String HISTORY_N = "History (%d)";
    public static final String REPLACED = "replaced";
    public static final String REMOVED = "removed";
    public static final String PART_N = "Part %d";
    public static final String DONE_PARTS_CHANGES_APPLIED = "Done: %d parts read, %d changes applied";
    public static final String STOPPED_PARTS_CHANGES_APPLIED = "Stopped: %d parts read, %d changes applied";
    public static final String REVIEW_THE_CHANGES_OF_RUN = "Review the changes (run %d)";
    public static final String REVIEW_THE_TIDY = "Review the tidy";
    public static final String AN_UNCHECKED_CHANGE_IS_NOT_APPLIED = "A change you uncheck is not applied.";
    public static final String REPLACE = "Replace";
    public static final String TIDIED = "tidied";
    public static final String TIDIED_AFTER_PART_N = "Tidied after part %d; a reprocess from that part brings it back";
    public static final String ENDED_BY_THE_STORY_IN_PART_N = "Ended by the story in part %d; a reprocess from that part brings it back";
    public static final String READ_FROM_THE_STORY_IN_PART_N = "Read from the story in part %d; a reprocess from that part takes it back";
    public static final String BY_THE_TIDY_PART_N = "by the tidy, part %d";
    public static final String WRITTEN_BY_THE_TIDY_AFTER_PART_N = "Written by the tidy after part %d, not stated by the story; a reprocess from that part takes it back";
    public static final String REPROCESS_FROM_PART_N = "Reprocess from part %d? What was read from it and from the later parts is taken back and read again.";
    public static final String RELATIONSHIPS_FROM_THE_STORY = "Relationships from the story";
    public static final String UPDATE_FROM_THE_STORY = "Update from the story";
    public static final String ASK_THE_MODEL_WHAT_CHANGED_BETWEEN = "Ask the model what changed between the characters in the parts that are not processed yet";
    public static final String TIDY_THE_RELATIONSHIPS = "Tidy the relationships";
    public static final String ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER = "Ask the model which relationships are over, are worded badly or are listed twice, from the last parts; locked ones stay";
    public static final String READ_N_PARTS_FOR_THE_RELATIONSHIPS = "Read %d parts with the model in %d requests? The story text alone is about %d tokens; the instructions, the lorebook and the characters are sent with every request on top of it.";
    public static final String WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ = "When a part is final, the model reads it for changes of the relationships (at the latest before the next generation)";
    public static final String SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST = "Show what the model found for review before anything is applied. Off: it is applied at once; a relationship shows the part it came from.";
    public static final String THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE = "The relationship has been changed since, it was not touched";
    public static final String AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP = "An unchecked change keeps the relationship as it is";
    public static final String THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE = "The tidy leaves a locked relationship alone";
    public static final String NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP = "Not true any more: keep it in the history, out of the map and the prompt";
    public static final String DELETE_THIS_RELATIONSHIP_FOR_GOOD = "Delete this relationship for good?";
    public static final String EDIT_RELATIONSHIP = "Edit relationship";

    @Override
    protected void loadKeys() {
        ja(CHARACTERS, "キャラクター");
        zh(CHARACTERS, "角色");
        fr(CHARACTERS, "Personnages");
        es(CHARACTERS, "Personajes");
        de(CHARACTERS, "Figuren");
        ko(CHARACTERS, "캐릭터");
        it(CHARACTERS, "Personaggi");

        ja(RELATIONSHIP_MAP, "関係図");
        zh(RELATIONSHIP_MAP, "关系图");
        fr(RELATIONSHIP_MAP, "Carte des relations");
        es(RELATIONSHIP_MAP, "Mapa de relaciones");
        de(RELATIONSHIP_MAP, "Beziehungskarte");
        ko(RELATIONSHIP_MAP, "관계도");
        it(RELATIONSHIP_MAP, "Mappa delle relazioni");

        ja(THERE_ARE_NO_RELATIONSHIPS, "関係はまだありません。キャラクターのダイアログで追加してください。");
        zh(THERE_ARE_NO_RELATIONSHIPS, "还没有任何关系。请在角色的对话框中添加。");
        fr(THERE_ARE_NO_RELATIONSHIPS, "Il n'y a pas encore de relations. Ajoutez-les dans la fenêtre d'un personnage.");
        es(THERE_ARE_NO_RELATIONSHIPS, "Todavía no hay relaciones. Añádelas en el cuadro de diálogo de un personaje.");
        de(THERE_ARE_NO_RELATIONSHIPS, "Es gibt noch keine Beziehungen. Füge sie im Dialog einer Figur hinzu.");
        ko(THERE_ARE_NO_RELATIONSHIPS, "아직 관계가 없습니다. 캐릭터 대화 상자에서 추가하세요.");
        it(THERE_ARE_NO_RELATIONSHIPS, "Non ci sono ancora relazioni. Aggiungile nella finestra di un personaggio.");

        ja(DOUBLE_CLICK_A_CHARACTER, "キャラクターをダブルクリックすると、そのキャラクターを中心にマップを配置します。ドラッグで移動、スクロールで拡大縮小できます。");
        zh(DOUBLE_CLICK_A_CHARACTER, "双击角色可围绕该角色重新排列关系图。拖动可移动，滚动可缩放。");
        fr(DOUBLE_CLICK_A_CHARACTER, "Double-cliquez sur un personnage pour organiser la carte autour de lui. Faites glisser pour déplacer, la molette pour zoomer.");
        es(DOUBLE_CLICK_A_CHARACTER, "Haz doble clic en un personaje para organizar el mapa a su alrededor. Arrastra para mover, usa la rueda para ampliar.");
        de(DOUBLE_CLICK_A_CHARACTER, "Doppelklicke auf eine Figur, um die Karte um sie herum anzuordnen. Ziehen zum Verschieben, Scrollen zum Zoomen.");
        ko(DOUBLE_CLICK_A_CHARACTER, "캐릭터를 더블 클릭하면 그 캐릭터를 중심으로 관계도를 배치합니다. 드래그하여 이동하고 스크롤하여 확대/축소합니다.");
        it(DOUBLE_CLICK_A_CHARACTER, "Fai doppio clic su un personaggio per disporre la mappa attorno a lui. Trascina per spostare, scorri per ingrandire.");

        ja(CLOSE, "閉じる");
        zh(CLOSE, "关闭");
        fr(CLOSE, "Fermer");
        es(CLOSE, "Cerrar");
        de(CLOSE, "Schließen");
        ko(CLOSE, "닫기");
        it(CLOSE, "Chiudi");

        ja(ADD, "追加");
        zh(ADD, "添加");
        fr(ADD, "Ajouter");
        es(ADD, "Añadir");
        de(ADD, "Hinzufügen");
        ko(ADD, "추가");
        it(ADD, "Aggiungi");

        ja(ADD_NEW_CHARACTER, "新しいキャラクターを追加");
        zh(ADD_NEW_CHARACTER, "添加新角色");
        fr(ADD_NEW_CHARACTER, "Ajouter un nouveau personnage");
        es(ADD_NEW_CHARACTER, "Añadir personaje nuevo");
        de(ADD_NEW_CHARACTER, "Neue Figur hinzufügen");
        ko(ADD_NEW_CHARACTER, "새 캐릭터 추가");
        it(ADD_NEW_CHARACTER, "Aggiungi un nuovo personaggio");

        ja(MORE_ACTIONS, "その他の操作");
        zh(MORE_ACTIONS, "更多操作");
        fr(MORE_ACTIONS, "Plus d'actions");
        es(MORE_ACTIONS, "Más acciones");
        de(MORE_ACTIONS, "Weitere Aktionen");
        ko(MORE_ACTIONS, "추가 작업");
        it(MORE_ACTIONS, "Altre azioni");

        ja(IMPORT_LORE_ENTRIES_AS_CHARACTERS, "ロアエントリをキャラクターとしてインポート");
        zh(IMPORT_LORE_ENTRIES_AS_CHARACTERS, "将世界书条目导入为角色");
        fr(IMPORT_LORE_ENTRIES_AS_CHARACTERS, "Importer des entrées de lore comme personnages");
        es(IMPORT_LORE_ENTRIES_AS_CHARACTERS, "Importar entradas de lore como personajes");
        de(IMPORT_LORE_ENTRIES_AS_CHARACTERS, "Lore-Einträge als Figuren importieren");
        ko(IMPORT_LORE_ENTRIES_AS_CHARACTERS, "로어 항목을 캐릭터로 가져오기");
        it(IMPORT_LORE_ENTRIES_AS_CHARACTERS, "Importa le voci del lore come personaggi");

        ja(CHARACTERS_IN_THE_PROMPT, "プロンプト内のキャラクター");
        zh(CHARACTERS_IN_THE_PROMPT, "提示词中的角色");
        fr(CHARACTERS_IN_THE_PROMPT, "Personnages dans le prompt");
        es(CHARACTERS_IN_THE_PROMPT, "Personajes en el prompt");
        de(CHARACTERS_IN_THE_PROMPT, "Figuren im Prompt");
        ko(CHARACTERS_IN_THE_PROMPT, "프롬프트의 캐릭터");
        it(CHARACTERS_IN_THE_PROMPT, "Personaggi nel prompt");

        ja(IN_PROMPT, "プロンプトに含める");
        zh(IN_PROMPT, "加入提示词");
        fr(IN_PROMPT, "Dans le prompt");
        es(IN_PROMPT, "En el prompt");
        de(IN_PROMPT, "Im Prompt");
        ko(IN_PROMPT, "프롬프트에 포함");
        it(IN_PROMPT, "Nel prompt");

        ja(INSERT_THE_CHARACTERS_AND_THEIR, "すべての生成のプロンプトに、キャラクターとその関係を挿入します");
        zh(INSERT_THE_CHARACTERS_AND_THEIR, "将角色及其关系插入每次生成的提示词");
        fr(INSERT_THE_CHARACTERS_AND_THEIR, "Insérer les personnages et leurs relations dans le prompt de chaque génération");
        es(INSERT_THE_CHARACTERS_AND_THEIR, "Insertar los personajes y sus relaciones en el prompt de cada generación");
        de(INSERT_THE_CHARACTERS_AND_THEIR, "Die Figuren und ihre Beziehungen in den Prompt jeder Generierung einfügen");
        ko(INSERT_THE_CHARACTERS_AND_THEIR, "모든 생성의 프롬프트에 캐릭터와 그 관계를 삽입");
        it(INSERT_THE_CHARACTERS_AND_THEIR, "Inserisci i personaggi e le loro relazioni nel prompt di ogni generazione");

        ja(DEPTH, "深さ");
        zh(DEPTH, "深度");
        fr(DEPTH, "Profondeur");
        es(DEPTH, "Profundidad");
        de(DEPTH, "Tiefe");
        ko(DEPTH, "깊이");
        it(DEPTH, "Profondità");

        ja(MESSAGES_AFTER_THE_CHARACTERS, "キャラクターの後ろのメッセージ数: 0 = 指示の後、1 = 指示の直前");
        zh(MESSAGES_AFTER_THE_CHARACTERS, "角色之后的消息数：0 = 在指令之后，1 = 紧接在指令之前");
        fr(MESSAGES_AFTER_THE_CHARACTERS, "Messages après les personnages : 0 = après les instructions, 1 = juste avant elles");
        es(MESSAGES_AFTER_THE_CHARACTERS, "Mensajes después de los personajes: 0 = después de las instrucciones, 1 = justo antes de ellas");
        de(MESSAGES_AFTER_THE_CHARACTERS, "Nachrichten nach den Figuren: 0 = nach den Anweisungen, 1 = direkt davor");
        ko(MESSAGES_AFTER_THE_CHARACTERS, "캐릭터 뒤의 메시지 수: 0 = 지시문 뒤, 1 = 지시문 바로 앞");
        it(MESSAGES_AFTER_THE_CHARACTERS, "Messaggi dopo i personaggi: 0 = dopo le istruzioni, 1 = subito prima di esse");

        ja(ROLE_OF_THE_MESSAGE, "キャラクターを含むメッセージのロール");
        zh(ROLE_OF_THE_MESSAGE, "包含角色的消息的角色");
        fr(ROLE_OF_THE_MESSAGE, "Rôle du message contenant les personnages");
        es(ROLE_OF_THE_MESSAGE, "Rol del mensaje con los personajes");
        de(ROLE_OF_THE_MESSAGE, "Rolle der Nachricht mit den Figuren");
        ko(ROLE_OF_THE_MESSAGE, "캐릭터 메시지의 역할");
        it(ROLE_OF_THE_MESSAGE, "Ruolo del messaggio con i personaggi");

        ja(SYSTEM, "システム");
        zh(SYSTEM, "系统");
        fr(SYSTEM, "Système");
        es(SYSTEM, "Sistema");
        de(SYSTEM, "System");
        ko(SYSTEM, "시스템");
        it(SYSTEM, "Sistema");

        ja(ASSISTANT, "アシスタント");
        zh(ASSISTANT, "助手");
        fr(ASSISTANT, "Assistant");
        es(ASSISTANT, "Asistente");
        de(ASSISTANT, "Assistent");
        ko(ASSISTANT, "어시스턴트");
        it(ASSISTANT, "Assistente");

        ja(USER, "ユーザー");
        zh(USER, "用户");
        fr(USER, "Utilisateur");
        es(USER, "Usuario");
        de(USER, "Benutzer");
        ko(USER, "사용자");
        it(USER, "Utente");

        ja(IMPORTED_CHARACTERS, "%d人のキャラクターをインポートしました");
        zh(IMPORTED_CHARACTERS, "已导入 %d 个角色");
        fr(IMPORTED_CHARACTERS, "%d personnages importés");
        es(IMPORTED_CHARACTERS, "Se han importado %d personajes");
        de(IMPORTED_CHARACTERS, "%d Figuren importiert");
        ko(IMPORTED_CHARACTERS, "캐릭터 %d개를 가져왔습니다");
        it(IMPORTED_CHARACTERS, "Importati %d personaggi");

        ja(SHOW_ICON_AND_NOTE, "アイコンとメモを表示");
        zh(SHOW_ICON_AND_NOTE, "显示图标和备注");
        fr(SHOW_ICON_AND_NOTE, "Afficher l'icône et la note");
        es(SHOW_ICON_AND_NOTE, "Mostrar icono y nota");
        de(SHOW_ICON_AND_NOTE, "Symbol und Notiz anzeigen");
        ko(SHOW_ICON_AND_NOTE, "아이콘과 메모 표시");
        it(SHOW_ICON_AND_NOTE, "Mostra icona e nota");

        ja(EDIT_CHARACTER, "キャラクターを編集");
        zh(EDIT_CHARACTER, "编辑角色");
        fr(EDIT_CHARACTER, "Modifier le personnage");
        es(EDIT_CHARACTER, "Editar personaje");
        de(EDIT_CHARACTER, "Figur bearbeiten");
        ko(EDIT_CHARACTER, "캐릭터 편집");
        it(EDIT_CHARACTER, "Modifica il personaggio");

        ja(DELETE_CHARACTER, "キャラクターを削除");
        zh(DELETE_CHARACTER, "删除角色");
        fr(DELETE_CHARACTER, "Supprimer le personnage");
        es(DELETE_CHARACTER, "Eliminar personaje");
        de(DELETE_CHARACTER, "Figur löschen");
        ko(DELETE_CHARACTER, "캐릭터 삭제");
        it(DELETE_CHARACTER, "Elimina il personaggio");

        ja(NO_ICON_OR_NOTE, "アイコンもメモもありません");
        zh(NO_ICON_OR_NOTE, "没有图标或备注");
        fr(NO_ICON_OR_NOTE, "Ni icône ni note");
        es(NO_ICON_OR_NOTE, "Sin icono ni nota");
        de(NO_ICON_OR_NOTE, "Kein Symbol und keine Notiz");
        ko(NO_ICON_OR_NOTE, "아이콘이나 메모 없음");
        it(NO_ICON_OR_NOTE, "Nessuna icona o nota");

        ja(DELETE_THE_CHARACTER_AND_ALL, "キャラクター「%s」とそのすべての関係を削除しますか？");
        zh(DELETE_THE_CHARACTER_AND_ALL, "要删除角色“%s”及其所有关系吗？");
        fr(DELETE_THE_CHARACTER_AND_ALL, "Supprimer le personnage %s et toutes ses relations ?");
        es(DELETE_THE_CHARACTER_AND_ALL, "¿Eliminar al personaje %s y todas sus relaciones?");
        de(DELETE_THE_CHARACTER_AND_ALL, "Die Figur %s und alle ihre Beziehungen löschen?");
        ko(DELETE_THE_CHARACTER_AND_ALL, "캐릭터 %s과(와) 모든 관계를 삭제하시겠습니까?");
        it(DELETE_THE_CHARACTER_AND_ALL, "Eliminare il personaggio %s e tutte le sue relazioni?");

        ja(THIS_CHARACTER_OTHER_CHARACTER, "このキャラクター → 他のキャラクター");
        zh(THIS_CHARACTER_OTHER_CHARACTER, "此角色 → 其他角色");
        fr(THIS_CHARACTER_OTHER_CHARACTER, "Ce personnage → autre personnage");
        es(THIS_CHARACTER_OTHER_CHARACTER, "Este personaje → otro personaje");
        de(THIS_CHARACTER_OTHER_CHARACTER, "Diese Figur → andere Figur");
        ko(THIS_CHARACTER_OTHER_CHARACTER, "이 캐릭터 → 다른 캐릭터");
        it(THIS_CHARACTER_OTHER_CHARACTER, "Questo personaggio → altro personaggio");

        ja(OTHER_CHARACTER_THIS_CHARACTER, "他のキャラクター → このキャラクター");
        zh(OTHER_CHARACTER_THIS_CHARACTER, "其他角色 → 此角色");
        fr(OTHER_CHARACTER_THIS_CHARACTER, "Autre personnage → ce personnage");
        es(OTHER_CHARACTER_THIS_CHARACTER, "Otro personaje → este personaje");
        de(OTHER_CHARACTER_THIS_CHARACTER, "Andere Figur → diese Figur");
        ko(OTHER_CHARACTER_THIS_CHARACTER, "다른 캐릭터 → 이 캐릭터");
        it(OTHER_CHARACTER_THIS_CHARACTER, "Altro personaggio → questo personaggio");

        ja(BOTH_WAYS, "双方向（↔）");
        zh(BOTH_WAYS, "双向（↔）");
        fr(BOTH_WAYS, "Dans les deux sens (↔)");
        es(BOTH_WAYS, "En ambos sentidos (↔)");
        de(BOTH_WAYS, "In beide Richtungen (↔)");
        ko(BOTH_WAYS, "양방향 (↔)");
        it(BOTH_WAYS, "In entrambi i sensi (↔)");

        ja(NEW_CHARACTER, "新しいキャラクター");
        zh(NEW_CHARACTER, "新角色");
        fr(NEW_CHARACTER, "Nouveau personnage");
        es(NEW_CHARACTER, "Personaje nuevo");
        de(NEW_CHARACTER, "Neue Figur");
        ko(NEW_CHARACTER, "새 캐릭터");
        it(NEW_CHARACTER, "Nuovo personaggio");

        ja(SAVE_THE_CHARACTER_TO_ADD, "関係を追加するには、先にキャラクターを保存してください。");
        zh(SAVE_THE_CHARACTER_TO_ADD, "请先保存角色，再添加其关系。");
        fr(SAVE_THE_CHARACTER_TO_ADD, "Enregistrez le personnage pour ajouter ses relations.");
        es(SAVE_THE_CHARACTER_TO_ADD, "Guarda el personaje para añadir sus relaciones.");
        de(SAVE_THE_CHARACTER_TO_ADD, "Speichere die Figur, um ihre Beziehungen hinzuzufügen.");
        ko(SAVE_THE_CHARACTER_TO_ADD, "관계를 추가하려면 먼저 캐릭터를 저장하세요.");
        it(SAVE_THE_CHARACTER_TO_ADD, "Salva il personaggio per aggiungere le sue relazioni.");

        ja(SAVE, "保存");
        zh(SAVE, "保存");
        fr(SAVE, "Enregistrer");
        es(SAVE, "Guardar");
        de(SAVE, "Speichern");
        ko(SAVE, "저장");
        it(SAVE, "Salva");

        ja(CANCEL, "キャンセル");
        zh(CANCEL, "取消");
        fr(CANCEL, "Annuler");
        es(CANCEL, "Cancelar");
        de(CANCEL, "Abbrechen");
        ko(CANCEL, "취소");
        it(CANCEL, "Annulla");

        ja(NAME, "名前");
        zh(NAME, "名称");
        fr(NAME, "Nom");
        es(NAME, "Nombre");
        de(NAME, "Name");
        ko(NAME, "이름");
        it(NAME, "Nome");

        ja(TAGLINE, "キャッチフレーズ");
        zh(TAGLINE, "标语");
        fr(TAGLINE, "Accroche");
        es(TAGLINE, "Lema");
        de(TAGLINE, "Kurzbeschreibung");
        ko(TAGLINE, "한 줄 소개");
        it(TAGLINE, "Slogan");

        ja(NOTE, "メモ");
        zh(NOTE, "备注");
        fr(NOTE, "Note");
        es(NOTE, "Nota");
        de(NOTE, "Notiz");
        ko(NOTE, "메모");
        it(NOTE, "Nota");

        ja(ICON, "アイコン");
        zh(ICON, "图标");
        fr(ICON, "Icône");
        es(ICON, "Icono");
        de(ICON, "Symbol");
        ko(ICON, "아이콘");
        it(ICON, "Icona");

        ja(THE_FILE, "ファイルは読み取れる画像ではありません");
        zh(THE_FILE, "该文件不是可读取的图片");
        fr(THE_FILE, "Le fichier n'est pas une image lisible");
        es(THE_FILE, "El archivo no es una imagen que se pueda leer");
        de(THE_FILE, "Die Datei ist kein lesbares Bild");
        ko(THE_FILE, "읽을 수 있는 이미지 파일이 아닙니다");
        it(THE_FILE, "Il file non è un'immagine leggibile");

        ja(UPLOAD_ICON, "アイコンをアップロード");
        zh(UPLOAD_ICON, "上传图标");
        fr(UPLOAD_ICON, "Téléverser une icône");
        es(UPLOAD_ICON, "Subir icono");
        de(UPLOAD_ICON, "Symbol hochladen");
        ko(UPLOAD_ICON, "아이콘 업로드");
        it(UPLOAD_ICON, "Carica icona");

        ja(THE_FILE_IS_NOT_AN_IMAGE, "ファイルが画像ではないか、大きすぎます");
        zh(THE_FILE_IS_NOT_AN_IMAGE, "该文件不是图片，或者太大");
        fr(THE_FILE_IS_NOT_AN_IMAGE, "Le fichier n'est pas une image ou il est trop gros");
        es(THE_FILE_IS_NOT_AN_IMAGE, "El archivo no es una imagen o es demasiado grande");
        de(THE_FILE_IS_NOT_AN_IMAGE, "Die Datei ist kein Bild oder sie ist zu groß");
        ko(THE_FILE_IS_NOT_AN_IMAGE, "이미지가 아니거나 너무 큽니다");
        it(THE_FILE_IS_NOT_AN_IMAGE, "Il file non è un'immagine oppure è troppo grande");

        ja(REMOVE_ICON, "アイコンを削除");
        zh(REMOVE_ICON, "移除图标");
        fr(REMOVE_ICON, "Retirer l'icône");
        es(REMOVE_ICON, "Quitar icono");
        de(REMOVE_ICON, "Symbol entfernen");
        ko(REMOVE_ICON, "아이콘 제거");
        it(REMOVE_ICON, "Rimuovi icona");

        ja(ICON_SCALED_DOWN, "アイコン（最大 %1$d x %1$d ピクセルに縮小されます）");
        zh(ICON_SCALED_DOWN, "图标（将缩小到最大 %1$d x %1$d 像素）");
        fr(ICON_SCALED_DOWN, "Icône (réduite à %1$d x %1$d pixels au plus)");
        es(ICON_SCALED_DOWN, "Icono (reducido a un máximo de %1$d x %1$d píxeles)");
        de(ICON_SCALED_DOWN, "Symbol (auf höchstens %1$d x %1$d Pixel verkleinert)");
        ko(ICON_SCALED_DOWN, "아이콘 (최대 %1$d x %1$d 픽셀로 축소됨)");
        it(ICON_SCALED_DOWN, "Icona (ridotta ad al massimo %1$d x %1$d pixel)");

        ja(COLOR, "色");
        zh(COLOR, "颜色");
        fr(COLOR, "Couleur");
        es(COLOR, "Color");
        de(COLOR, "Farbe");
        ko(COLOR, "색상");
        it(COLOR, "Colore");

        ja(CHARACTER, "キャラクター");
        zh(CHARACTER, "角色");
        fr(CHARACTER, "Personnage");
        es(CHARACTER, "Personaje");
        de(CHARACTER, "Figur");
        ko(CHARACTER, "캐릭터");
        it(CHARACTER, "Personaggio");

        ja(DELETE_RELATIONSHIP, "関係を削除");
        zh(DELETE_RELATIONSHIP, "删除关系");
        fr(DELETE_RELATIONSHIP, "Supprimer la relation");
        es(DELETE_RELATIONSHIP, "Eliminar relación");
        de(DELETE_RELATIONSHIP, "Beziehung löschen");
        ko(DELETE_RELATIONSHIP, "관계 삭제");
        it(DELETE_RELATIONSHIP, "Elimina la relazione");

        ja(RELATIONSHIPS, "関係");
        zh(RELATIONSHIPS, "关系");
        fr(RELATIONSHIPS, "Relations");
        es(RELATIONSHIPS, "Relaciones");
        de(RELATIONSHIPS, "Beziehungen");
        ko(RELATIONSHIPS, "관계");
        it(RELATIONSHIPS, "Relazioni");

        ja(SEARCH_CHARACTER, "キャラクターを検索");
        zh(SEARCH_CHARACTER, "搜索角色");
        fr(SEARCH_CHARACTER, "Rechercher un personnage");
        es(SEARCH_CHARACTER, "Buscar personaje");
        de(SEARCH_CHARACTER, "Figur suchen");
        ko(SEARCH_CHARACTER, "캐릭터 검색");
        it(SEARCH_CHARACTER, "Cerca un personaggio");

        ja(DIRECTION, "方向");
        zh(DIRECTION, "方向");
        fr(DIRECTION, "Sens");
        es(DIRECTION, "Dirección");
        de(DIRECTION, "Richtung");
        ko(DIRECTION, "방향");
        it(DIRECTION, "Direzione");

        ja(ADD_RELATIONSHIP, "関係を追加");
        zh(ADD_RELATIONSHIP, "添加关系");
        fr(ADD_RELATIONSHIP, "Ajouter une relation");
        es(ADD_RELATIONSHIP, "Añadir relación");
        de(ADD_RELATIONSHIP, "Beziehung hinzufügen");
        ko(ADD_RELATIONSHIP, "관계 추가");
        it(ADD_RELATIONSHIP, "Aggiungi una relazione");

        ja(CHOOSE_A_CHARACTER_AND_ENTER, "キャラクターを選択し、関係の名前を入力してください");
        zh(CHOOSE_A_CHARACTER_AND_ENTER, "请选择角色并输入关系的名称");
        fr(CHOOSE_A_CHARACTER_AND_ENTER, "Choisissez un personnage et saisissez le nom de la relation");
        es(CHOOSE_A_CHARACTER_AND_ENTER, "Elige un personaje e introduce el nombre de la relación");
        de(CHOOSE_A_CHARACTER_AND_ENTER, "Wähle eine Figur und gib den Namen der Beziehung ein");
        ko(CHOOSE_A_CHARACTER_AND_ENTER, "캐릭터를 선택하고 관계의 이름을 입력하세요");
        it(CHOOSE_A_CHARACTER_AND_ENTER, "Scegli un personaggio e inserisci il nome della relazione");

        ja(THERE_IS_NO_OTHER_CHARACTER, "他のキャラクターはまだいません");
        zh(THERE_IS_NO_OTHER_CHARACTER, "还没有其他角色");
        fr(THERE_IS_NO_OTHER_CHARACTER, "Il n'y a pas encore d'autre personnage");
        es(THERE_IS_NO_OTHER_CHARACTER, "Todavía no hay otro personaje");
        de(THERE_IS_NO_OTHER_CHARACTER, "Es gibt noch keine andere Figur");
        ko(THERE_IS_NO_OTHER_CHARACTER, "아직 다른 캐릭터가 없습니다");
        it(THERE_IS_NO_OTHER_CHARACTER, "Non c'è ancora un altro personaggio");

        ja(THERE_ARE_UNSAVED_CHANGES_DISCARD, "保存されていない変更があります。破棄しますか？");
        zh(THERE_ARE_UNSAVED_CHANGES_DISCARD, "有未保存的更改。要放弃吗？");
        fr(THERE_ARE_UNSAVED_CHANGES_DISCARD, "Il y a des modifications non enregistrées. Les abandonner ?");
        es(THERE_ARE_UNSAVED_CHANGES_DISCARD, "Hay cambios sin guardar. ¿Descartarlos?");
        de(THERE_ARE_UNSAVED_CHANGES_DISCARD, "Es gibt nicht gespeicherte Änderungen. Verwerfen?");
        ko(THERE_ARE_UNSAVED_CHANGES_DISCARD, "저장하지 않은 변경 사항이 있습니다. 버리시겠습니까?");
        it(THERE_ARE_UNSAVED_CHANGES_DISCARD, "Ci sono modifiche non salvate. Scartarle?");

        ja(THE_NAME_IS_REQUIRED, "名前は必須です");
        zh(THE_NAME_IS_REQUIRED, "名称为必填项");
        fr(THE_NAME_IS_REQUIRED, "Le nom est obligatoire");
        es(THE_NAME_IS_REQUIRED, "El nombre es obligatorio");
        de(THE_NAME_IS_REQUIRED, "Der Name ist erforderlich");
        ko(THE_NAME_IS_REQUIRED, "이름은 필수입니다");
        it(THE_NAME_IS_REQUIRED, "Il nome è obbligatorio");

        ja(THE_LOREBOOK_OF_THE_BOOK, "このブックのロアブックにはエントリがありません。");
        zh(THE_LOREBOOK_OF_THE_BOOK, "该书的世界书中没有条目。");
        fr(THE_LOREBOOK_OF_THE_BOOK, "Le lorebook du livre n'a pas d'entrées.");
        es(THE_LOREBOOK_OF_THE_BOOK, "El lorebook del libro no tiene entradas.");
        de(THE_LOREBOOK_OF_THE_BOOK, "Das Lorebook des Buchs hat keine Einträge.");
        ko(THE_LOREBOOK_OF_THE_BOOK, "책의 로어북에 항목이 없습니다.");
        it(THE_LOREBOOK_OF_THE_BOOK, "Il lorebook del libro non ha voci.");

        ja(IMPORT, "インポート");
        zh(IMPORT, "导入");
        fr(IMPORT, "Importer");
        es(IMPORT, "Importar");
        de(IMPORT, "Importieren");
        ko(IMPORT, "가져오기");
        it(IMPORT, "Importa");

        ja(EMPTY, "（空）");
        zh(EMPTY, "（空）");
        fr(EMPTY, "(vide)");
        es(EMPTY, "(vacío)");
        de(EMPTY, "(leer)");
        ko(EMPTY, "(비어 있음)");
        it(EMPTY, "(vuoto)");

        ja(IMPORT_D, "インポート（%d）");
        zh(IMPORT_D, "导入（%d）");
        fr(IMPORT_D, "Importer (%d)");
        es(IMPORT_D, "Importar (%d)");
        de(IMPORT_D, "Importieren (%d)");
        ko(IMPORT_D, "가져오기 (%d)");
        it(IMPORT_D, "Importa (%d)");

        ja(DELETE_THE_RELATIONSHIP, "関係「%s」を削除しますか？");
        zh(DELETE_THE_RELATIONSHIP, "要删除关系“%s”吗？");
        fr(DELETE_THE_RELATIONSHIP, "Supprimer la relation %s ?");
        es(DELETE_THE_RELATIONSHIP, "¿Eliminar la relación %s?");
        de(DELETE_THE_RELATIONSHIP, "Die Beziehung %s löschen?");
        ko(DELETE_THE_RELATIONSHIP, "관계 %s을(를) 삭제하시겠습니까?");
        it(DELETE_THE_RELATIONSHIP, "Eliminare la relazione %s?");

        ja(PICK_THE_POV_CHARACTER, "視点キャラクターを選択（Ctrl/Cmd+クリックで追加）");
        zh(PICK_THE_POV_CHARACTER, "选择视角角色（Ctrl/Cmd+点击可再添加一个）");
        fr(PICK_THE_POV_CHARACTER, "Choisir le personnage du point de vue (Ctrl/Cmd+clic en ajoute un autre)");
        es(PICK_THE_POV_CHARACTER, "Elige el personaje del punto de vista (Ctrl/Cmd+clic añade otro)");
        de(PICK_THE_POV_CHARACTER, "Die POV-Figur wählen (Strg/Cmd+Klick fügt eine weitere hinzu)");
        ko(PICK_THE_POV_CHARACTER, "시점 인물 선택 (Ctrl/Cmd+클릭으로 추가)");
        it(PICK_THE_POV_CHARACTER, "Scegli il personaggio POV (Ctrl/Cmd+clic ne aggiunge un altro)");

        ja(ADD_A_PRESENT_CHARACTER, "登場キャラクターを追加（Ctrl/Cmd+クリックでリストを開いたまま）");
        zh(ADD_A_PRESENT_CHARACTER, "添加在场角色（Ctrl/Cmd+点击保持列表打开）");
        fr(ADD_A_PRESENT_CHARACTER, "Ajouter un personnage présent (Ctrl/Cmd+clic garde la liste ouverte)");
        es(ADD_A_PRESENT_CHARACTER, "Añadir un personaje presente (Ctrl/Cmd+clic mantiene la lista abierta)");
        de(ADD_A_PRESENT_CHARACTER, "Eine anwesende Figur hinzufügen (Strg/Cmd+Klick lässt die Liste offen)");
        ko(ADD_A_PRESENT_CHARACTER, "등장인물 추가 (Ctrl/Cmd+클릭하면 목록이 열린 채로 유지)");
        it(ADD_A_PRESENT_CHARACTER, "Aggiungi un personaggio presente (Ctrl/Cmd+clic lascia aperto l'elenco)");

        ja(THERE_ARE_NO_CHARACTERS_YET, "キャラクターはまだいません");
        zh(THERE_ARE_NO_CHARACTERS_YET, "还没有角色");
        fr(THERE_ARE_NO_CHARACTERS_YET, "Il n'y a pas encore de personnages");
        es(THERE_ARE_NO_CHARACTERS_YET, "Todavía no hay personajes");
        de(THERE_ARE_NO_CHARACTERS_YET, "Es gibt noch keine Figuren");
        ko(THERE_ARE_NO_CHARACTERS_YET, "아직 캐릭터가 없습니다");
        it(THERE_ARE_NO_CHARACTERS_YET, "Non ci sono ancora personaggi");

        ja(IMPORT_CHARACTERS_FROM_LORE_WITH_AI, "AIでロアからキャラクターをインポート");
        zh(IMPORT_CHARACTERS_FROM_LORE_WITH_AI, "用 AI 从世界书导入角色");
        fr(IMPORT_CHARACTERS_FROM_LORE_WITH_AI, "Importer les personnages du lore avec l'IA");
        es(IMPORT_CHARACTERS_FROM_LORE_WITH_AI, "Importar personajes del lore con IA");
        de(IMPORT_CHARACTERS_FROM_LORE_WITH_AI, "Figuren mit KI aus der Lore importieren");
        ko(IMPORT_CHARACTERS_FROM_LORE_WITH_AI, "AI로 로어에서 캐릭터 가져오기");
        it(IMPORT_CHARACTERS_FROM_LORE_WITH_AI, "Importa i personaggi dal lore con l'IA");

        ja(ALSO_IMPORT_THE_RELATIONSHIPS, "キャラクター同士の関係もインポートする");
        zh(ALSO_IMPORT_THE_RELATIONSHIPS, "同时导入角色之间的关系");
        fr(ALSO_IMPORT_THE_RELATIONSHIPS, "Importer aussi les relations entre les personnages");
        es(ALSO_IMPORT_THE_RELATIONSHIPS, "Importar también las relaciones entre los personajes");
        de(ALSO_IMPORT_THE_RELATIONSHIPS, "Auch die Beziehungen zwischen den Figuren importieren");
        ko(ALSO_IMPORT_THE_RELATIONSHIPS, "캐릭터 사이의 관계도 가져오기");
        it(ALSO_IMPORT_THE_RELATIONSHIPS, "Importa anche le relazioni tra i personaggi");

        ja(EXTRA_INSTRUCTIONS, "追加の指示");
        zh(EXTRA_INSTRUCTIONS, "附加说明");
        fr(EXTRA_INSTRUCTIONS, "Instructions supplémentaires");
        es(EXTRA_INSTRUCTIONS, "Instrucciones adicionales");
        de(EXTRA_INSTRUCTIONS, "Zusätzliche Anweisungen");
        ko(EXTRA_INSTRUCTIONS, "추가 지시");
        it(EXTRA_INSTRUCTIONS, "Istruzioni aggiuntive");

        ja(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT, "今回のインポートだけプロンプトに追加されます（例：「主要キャラクターのみ」）");
        zh(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT, "仅在本次导入时添加到提示词中，例如“只要主要角色”");
        fr(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT, "Ajoutées au prompt pour cet import seulement, p. ex. « seulement les personnages principaux »");
        es(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT, "Se añaden al prompt solo en esta importación, p. ej. «solo los personajes principales»");
        de(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT, "Werden nur für diesen Import an den Prompt angehängt, z. B. „nur die Hauptfiguren“");
        ko(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT, "이번 가져오기에서만 프롬프트에 추가됩니다(예: \"주요 캐릭터만\")");
        it(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT, "Aggiunte al prompt solo per questa importazione, ad es. «solo i personaggi principali»");

        ja(THE_LOREBOOK_HAS_D_ENTRIES, "この本のロアブックには%d件のエントリがあり、モデルはすべてを読みます。");
        zh(THE_LOREBOOK_HAS_D_ENTRIES, "本书的世界书有 %d 个条目，模型会全部读取。");
        fr(THE_LOREBOOK_HAS_D_ENTRIES, "Le lorebook du livre a %d entrées ; le modèle les lit toutes.");
        es(THE_LOREBOOK_HAS_D_ENTRIES, "El lorebook del libro tiene %d entradas; el modelo las lee todas.");
        de(THE_LOREBOOK_HAS_D_ENTRIES, "Das Lorebook des Buchs hat %d Einträge; das Modell liest alle.");
        ko(THE_LOREBOOK_HAS_D_ENTRIES, "이 책의 로어북에는 항목이 %d개 있으며, 모델이 모두 읽습니다.");
        it(THE_LOREBOOK_HAS_D_ENTRIES, "Il lorebook del libro ha %d voci; il modello le legge tutte.");

        ja(THE_PROMPT_IS_SET_IN_THE_SETTINGS, "プロンプトは 設定 → 拡張機能の設定 → Character Tracker で設定します。");
        zh(THE_PROMPT_IS_SET_IN_THE_SETTINGS, "提示词在 设置 → 扩展设置 → Character Tracker 中设置。");
        fr(THE_PROMPT_IS_SET_IN_THE_SETTINGS, "Le prompt se règle dans Paramètres → Paramètres des extensions → Character Tracker.");
        es(THE_PROMPT_IS_SET_IN_THE_SETTINGS, "El prompt se configura en Ajustes → Ajustes de extensiones → Character Tracker.");
        de(THE_PROMPT_IS_SET_IN_THE_SETTINGS, "Der Prompt wird unter Einstellungen → Erweiterungseinstellungen → Character Tracker festgelegt.");
        ko(THE_PROMPT_IS_SET_IN_THE_SETTINGS, "프롬프트는 설정 → 확장 설정 → Character Tracker에서 설정합니다.");
        it(THE_PROMPT_IS_SET_IN_THE_SETTINGS, "Il prompt si imposta in Impostazioni → Impostazioni delle estensioni → Character Tracker.");

        ja(STATUS, "状態");
        zh(STATUS, "状态");
        fr(STATUS, "Statut");
        es(STATUS, "Estado");
        de(STATUS, "Status");
        ko(STATUS, "상태");
        it(STATUS, "Stato");

        ja(NEW_CHARACTER_STATUS, "新規");
        zh(NEW_CHARACTER_STATUS, "新建");
        fr(NEW_CHARACTER_STATUS, "Nouveau");
        es(NEW_CHARACTER_STATUS, "Nuevo");
        de(NEW_CHARACTER_STATUS, "Neu");
        ko(NEW_CHARACTER_STATUS, "새 캐릭터");
        it(NEW_CHARACTER_STATUS, "Nuovo");

        ja(FILLS_EMPTY_FIELDS, "空の項目を埋める");
        zh(FILLS_EMPTY_FIELDS, "填写空白字段");
        fr(FILLS_EMPTY_FIELDS, "Complète les champs vides");
        es(FILLS_EMPTY_FIELDS, "Rellena los campos vacíos");
        de(FILLS_EMPTY_FIELDS, "Füllt leere Felder");
        ko(FILLS_EMPTY_FIELDS, "빈 항목 채우기");
        it(FILLS_EMPTY_FIELDS, "Completa i campi vuoti");

        ja(STOP, "停止");
        zh(STOP, "停止");
        fr(STOP, "Arrêter");
        es(STOP, "Detener");
        de(STOP, "Stopp");
        ko(STOP, "중지");
        it(STOP, "Ferma");

        ja(READ_THE_LORE, "ロアを読む");
        zh(READ_THE_LORE, "读取世界书");
        fr(READ_THE_LORE, "Lire le lore");
        es(READ_THE_LORE, "Leer el lore");
        de(READ_THE_LORE, "Lore lesen");
        ko(READ_THE_LORE, "로어 읽기");
        it(READ_THE_LORE, "Leggi il lore");

        ja(CHOOSE_A_MODEL, "モデルを選択してください");
        zh(CHOOSE_A_MODEL, "请选择模型");
        fr(CHOOSE_A_MODEL, "Choisissez un modèle");
        es(CHOOSE_A_MODEL, "Elige un modelo");
        de(CHOOSE_A_MODEL, "Wähle ein Modell");
        ko(CHOOSE_A_MODEL, "모델을 선택하세요");
        it(CHOOSE_A_MODEL, "Scegli un modello");

        ja(REQUEST_D_OF_D_ENTRIES, "リクエスト %d / %d（エントリ %d–%d / %d）");
        zh(REQUEST_D_OF_D_ENTRIES, "第 %d / %d 个请求（条目 %d–%d / %d）");
        fr(REQUEST_D_OF_D_ENTRIES, "Requête %d sur %d (entrées %d–%d sur %d)");
        es(REQUEST_D_OF_D_ENTRIES, "Solicitud %d de %d (entradas %d–%d de %d)");
        de(REQUEST_D_OF_D_ENTRIES, "Anfrage %d von %d (Einträge %d–%d von %d)");
        ko(REQUEST_D_OF_D_ENTRIES, "요청 %d / %d (항목 %d–%d / %d)");
        it(REQUEST_D_OF_D_ENTRIES, "Richiesta %d di %d (voci %d–%d di %d)");

        ja(THINKING, "考え中…");
        zh(THINKING, "思考中…");
        fr(THINKING, "réflexion…");
        es(THINKING, "pensando…");
        de(THINKING, "denkt nach…");
        ko(THINKING, "생각 중…");
        it(THINKING, "sta pensando…");

        ja(D_CHARACTERS_WRITTEN, "%d人のキャラクターを書き出し済み");
        zh(D_CHARACTERS_WRITTEN, "已写出 %d 个角色");
        fr(D_CHARACTERS_WRITTEN, "%d personnages écrits");
        es(D_CHARACTERS_WRITTEN, "%d personajes escritos");
        de(D_CHARACTERS_WRITTEN, "%d Figuren geschrieben");
        ko(D_CHARACTERS_WRITTEN, "캐릭터 %d개 작성됨");
        it(D_CHARACTERS_WRITTEN, "%d personaggi scritti");

        ja(THE_REQUEST_FAILED, "リクエスト %d が失敗しました：%s");
        zh(THE_REQUEST_FAILED, "第 %d 个请求失败：%s");
        fr(THE_REQUEST_FAILED, "La requête %d a échoué : %s");
        es(THE_REQUEST_FAILED, "La solicitud %d ha fallado: %s");
        de(THE_REQUEST_FAILED, "Anfrage %d ist fehlgeschlagen: %s");
        ko(THE_REQUEST_FAILED, "요청 %d 실패: %s");
        it(THE_REQUEST_FAILED, "La richiesta %d non è riuscita: %s");

        ja(THE_ANSWER_COULD_NOT_BE_READ, "リクエスト %d の回答を読み取れませんでした：%s");
        zh(THE_ANSWER_COULD_NOT_BE_READ, "无法读取第 %d 个请求的回答：%s");
        fr(THE_ANSWER_COULD_NOT_BE_READ, "La réponse à la requête %d n'a pas pu être lue : %s");
        es(THE_ANSWER_COULD_NOT_BE_READ, "No se ha podido leer la respuesta a la solicitud %d: %s");
        de(THE_ANSWER_COULD_NOT_BE_READ, "Die Antwort auf Anfrage %d konnte nicht gelesen werden: %s");
        ko(THE_ANSWER_COULD_NOT_BE_READ, "요청 %d의 답변을 읽을 수 없습니다: %s");
        it(THE_ANSWER_COULD_NOT_BE_READ, "Non è stato possibile leggere la risposta alla richiesta %d: %s");

        ja(FOUND_D_CHARACTERS, "モデルは%d人のキャラクターを見つけました。");
        zh(FOUND_D_CHARACTERS, "模型找到了 %d 个角色。");
        fr(FOUND_D_CHARACTERS, "Le modèle a trouvé %d personnages.");
        es(FOUND_D_CHARACTERS, "El modelo ha encontrado %d personajes.");
        de(FOUND_D_CHARACTERS, "Das Modell hat %d Figuren gefunden.");
        ko(FOUND_D_CHARACTERS, "모델이 캐릭터 %d개를 찾았습니다.");
        it(FOUND_D_CHARACTERS, "Il modello ha trovato %d personaggi.");

        ja(D_ARE_ALREADY_IN_THE_TRACKER, "そのうち%d人はすでにトラッカーにあり、追加する内容はありません。");
        zh(D_ARE_ALREADY_IN_THE_TRACKER, "其中 %d 个已在追踪器中，没有可补充的内容。");
        fr(D_ARE_ALREADY_IN_THE_TRACKER, "%d d'entre eux sont déjà dans le suivi, sans rien à ajouter.");
        es(D_ARE_ALREADY_IN_THE_TRACKER, "%d de ellos ya están en el registro y no hay nada que añadir.");
        de(D_ARE_ALREADY_IN_THE_TRACKER, "%d davon sind schon im Tracker, ohne etwas Neues.");
        ko(D_ARE_ALREADY_IN_THE_TRACKER, "그중 %d개는 이미 트래커에 있어 추가할 내용이 없습니다.");
        it(D_ARE_ALREADY_IN_THE_TRACKER, "%d di questi sono già nel tracker e non c'è nulla da aggiungere.");

        ja(NOTHING_NEW_TO_IMPORT, "インポートする新しい内容はありません。");
        zh(NOTHING_NEW_TO_IMPORT, "没有新的内容可导入。");
        fr(NOTHING_NEW_TO_IMPORT, "Il n'y a rien de nouveau à importer.");
        es(NOTHING_NEW_TO_IMPORT, "No hay nada nuevo que importar.");
        de(NOTHING_NEW_TO_IMPORT, "Es gibt nichts Neues zu importieren.");
        ko(NOTHING_NEW_TO_IMPORT, "가져올 새 항목이 없습니다.");
        it(NOTHING_NEW_TO_IMPORT, "Non c'è nulla di nuovo da importare.");

        ja(CHECK_WHAT_TO_IMPORT, "インポートするものにチェックを入れてください。");
        zh(CHECK_WHAT_TO_IMPORT, "请勾选要导入的内容。");
        fr(CHECK_WHAT_TO_IMPORT, "Cochez ce qu'il faut importer.");
        es(CHECK_WHAT_TO_IMPORT, "Marca lo que quieres importar.");
        de(CHECK_WHAT_TO_IMPORT, "Hake an, was importiert werden soll.");
        ko(CHECK_WHAT_TO_IMPORT, "가져올 항목을 선택하세요.");
        it(CHECK_WHAT_TO_IMPORT, "Seleziona cosa importare.");

        ja(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS, "新しいキャラクター%d人をインポート、%d人を更新、関係を%d件追加しました");
        zh(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS, "已导入 %d 个新角色，更新 %d 个，添加 %d 个关系");
        fr(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS, "%d nouveaux personnages importés, %d mis à jour, %d relations ajoutées");
        es(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS, "Se han importado %d personajes nuevos, actualizado %d y añadido %d relaciones");
        de(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS, "%d neue Figuren importiert, %d aktualisiert, %d Beziehungen hinzugefügt");
        ko(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS, "새 캐릭터 %d개를 가져오고 %d개를 업데이트했으며 관계 %d개를 추가했습니다");
        it(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS, "Importati %d nuovi personaggi, aggiornati %d, aggiunte %d relazioni");

        ja(CHARACTER_TRACKER, "Character Tracker");
        zh(CHARACTER_TRACKER, "Character Tracker");
        fr(CHARACTER_TRACKER, "Character Tracker");
        es(CHARACTER_TRACKER, "Character Tracker");
        de(CHARACTER_TRACKER, "Character Tracker");
        ko(CHARACTER_TRACKER, "Character Tracker");
        it(CHARACTER_TRACKER, "Character Tracker");

        ja(LORE_IMPORT_PROMPT, "ロアからのインポートのプロンプト");
        zh(LORE_IMPORT_PROMPT, "从世界书导入的提示词");
        fr(LORE_IMPORT_PROMPT, "Prompt de l'import depuis le lore");
        es(LORE_IMPORT_PROMPT, "Prompt de la importación desde el lore");
        de(LORE_IMPORT_PROMPT, "Prompt des Imports aus der Lore");
        ko(LORE_IMPORT_PROMPT, "로어에서 가져오기 프롬프트");
        it(LORE_IMPORT_PROMPT, "Prompt dell'importazione dal lore");

        ja(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH, "「AIでロアからキャラクターをインポート」で、ロアブックのエントリから何を読み取るかをモデルに伝えます。空の場合は組み込みのプロンプトを使います。回答の形式はプラグインがその後に追加します。");
        zh(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH, "告诉模型在“用 AI 从世界书导入角色”中从世界书条目里读取什么；留空则使用内置提示词。插件会在其后添加回答格式。");
        fr(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH, "Indique au modèle ce qu'il doit lire dans les entrées du lorebook pour Importer les personnages du lore avec l'IA ; vide, le prompt intégré est utilisé. Le plugin ajoute ensuite le format de la réponse.");
        es(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH, "Indica al modelo qué leer de las entradas del lorebook en Importar personajes del lore con IA; si está vacío se usa el prompt integrado. El plugin añade después el formato de la respuesta.");
        de(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH, "Sagt dem Modell, was es beim Import von Figuren mit KI aus den Lorebook-Einträgen lesen soll; leer nimmt den eingebauten Prompt. Das Plugin hängt das Format der Antwort an.");
        ko(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH, "'AI로 로어에서 캐릭터 가져오기'에서 모델이 로어북 항목에서 무엇을 읽을지 알려 줍니다. 비워 두면 내장 프롬프트를 사용합니다. 답변 형식은 플러그인이 뒤에 덧붙입니다.");
        it(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH, "Dice al modello cosa leggere dalle voci del lorebook in Importa i personaggi dal lore con l'IA; se vuoto si usa il prompt integrato. Il plugin aggiunge poi il formato della risposta.");

        ja(LORE_TOKENS_PER_REQUEST, "1リクエストあたりのロアのトークン数");
        zh(LORE_TOKENS_PER_REQUEST, "每次请求的世界书词元数");
        fr(LORE_TOKENS_PER_REQUEST, "Tokens de lore par requête");
        es(LORE_TOKENS_PER_REQUEST, "Tokens de lore por solicitud");
        de(LORE_TOKENS_PER_REQUEST, "Lore-Tokens pro Anfrage");
        ko(LORE_TOKENS_PER_REQUEST, "요청당 로어 토큰 수");
        it(LORE_TOKENS_PER_REQUEST, "Token di lore per richiesta");

        ja(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK, "インポートの1回のリクエストに入れるロアブックのエントリは最大でこのトークン数までです。空の場合はモデルのコンテキストに収まるだけ送ります。小さく分けると回答は短くなりますが、リクエストが増えます。");
        zh(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK, "导入的每次请求最多放入这么多词元的世界书条目；留空则按模型上下文能容纳的量发送。分得越小回答越短，但请求越多。");
        fr(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK, "Au plus ce nombre de tokens d'entrées du lorebook par requête de l'import ; vide, autant que le contexte du modèle en accepte. Des parts plus petites donnent des réponses plus courtes mais plus de requêtes.");
        es(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK, "Como máximo esta cantidad de tokens de entradas del lorebook en cada solicitud de la importación; si está vacío, tantos como quepan en el contexto del modelo. Partes más pequeñas dan respuestas más cortas pero más solicitudes.");
        de(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK, "Höchstens so viele Tokens an Lorebook-Einträgen gehen in eine Anfrage des Imports; leer schickt so viele, wie der Kontext des Modells fasst. Kleinere Teile geben kürzere Antworten, aber mehr Anfragen.");
        ko(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK, "가져오기의 요청 하나에 들어가는 로어북 항목은 최대 이 토큰 수까지입니다. 비워 두면 모델의 컨텍스트에 들어가는 만큼 보냅니다. 작게 나누면 답변은 짧아지지만 요청이 늘어납니다.");
        it(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK, "Al massimo questi token di voci del lorebook in una richiesta dell'importazione; se vuoto, quanti ne entrano nel contesto del modello. Parti più piccole danno risposte più brevi ma più richieste.");

        ja(SETTINGS, "設定");
        zh(SETTINGS, "设置");
        fr(SETTINGS, "Paramètres");
        es(SETTINGS, "Ajustes");
        de(SETTINGS, "Einstellungen");
        ko(SETTINGS, "설정");
        it(SETTINGS, "Impostazioni");

        ja(LOCK, "ロック");
        zh(LOCK, "锁定");
        fr(LOCK, "Verrouiller");
        es(LOCK, "Bloquear");
        de(LOCK, "Sperren");
        ko(LOCK, "잠금");
        it(LOCK, "Blocca");

        ja(UNLOCK, "ロック解除");
        zh(UNLOCK, "解锁");
        fr(UNLOCK, "Déverrouiller");
        es(UNLOCK, "Desbloquear");
        de(UNLOCK, "Entsperren");
        ko(UNLOCK, "잠금 해제");
        it(UNLOCK, "Sblocca");

        ja(REMOVE, "外す");
        zh(REMOVE, "移除");
        fr(REMOVE, "Retirer");
        es(REMOVE, "Quitar");
        de(REMOVE, "Entfernen");
        ko(REMOVE, "제거");
        it(REMOVE, "Rimuovi");

        ja(RESTORE, "復元");
        zh(RESTORE, "恢复");
        fr(RESTORE, "Restaurer");
        es(RESTORE, "Restaurar");
        de(RESTORE, "Wiederherstellen");
        ko(RESTORE, "복원");
        it(RESTORE, "Ripristina");

        ja(MAKE_IT_CURRENT_AGAIN, "再び現在の値にする");
        zh(MAKE_IT_CURRENT_AGAIN, "重新设为当前值");
        fr(MAKE_IT_CURRENT_AGAIN, "La rendre actuelle à nouveau");
        es(MAKE_IT_CURRENT_AGAIN, "Volver a hacerlo actual");
        de(MAKE_IT_CURRENT_AGAIN, "Wieder aktuell machen");
        ko(MAKE_IT_CURRENT_AGAIN, "다시 현재 값으로");
        it(MAKE_IT_CURRENT_AGAIN, "Rendilo di nuovo attuale");

        ja(HISTORY_N, "履歴（%d）");
        zh(HISTORY_N, "历史（%d）");
        fr(HISTORY_N, "Historique (%d)");
        es(HISTORY_N, "Historial (%d)");
        de(HISTORY_N, "Verlauf (%d)");
        ko(HISTORY_N, "기록 (%d)");
        it(HISTORY_N, "Cronologia (%d)");

        ja(REPLACED, "置き換え");
        zh(REPLACED, "已替换");
        fr(REPLACED, "remplacé");
        es(REPLACED, "reemplazado");
        de(REPLACED, "ersetzt");
        ko(REPLACED, "교체됨");
        it(REPLACED, "sostituito");

        ja(REMOVED, "外した");
        zh(REMOVED, "已移除");
        fr(REMOVED, "retiré");
        es(REMOVED, "quitado");
        de(REMOVED, "entfernt");
        ko(REMOVED, "제거됨");
        it(REMOVED, "rimosso");

        ja(PART_N, "パート %d");
        zh(PART_N, "第 %d 部分");
        fr(PART_N, "Partie %d");
        es(PART_N, "Parte %d");
        de(PART_N, "Abschnitt %d");
        ko(PART_N, "파트 %d");
        it(PART_N, "Parte %d");

        ja(DONE_PARTS_CHANGES_APPLIED, "完了：%d パートを読み、%d 件の変更を適用");
        zh(DONE_PARTS_CHANGES_APPLIED, "完成：读取了 %d 个部分，应用了 %d 项更改");
        fr(DONE_PARTS_CHANGES_APPLIED, "Terminé : %d parties lues, %d changements appliqués");
        es(DONE_PARTS_CHANGES_APPLIED, "Hecho: %d partes leídas, %d cambios aplicados");
        de(DONE_PARTS_CHANGES_APPLIED, "Fertig: %d Teile gelesen, %d Änderungen übernommen");
        ko(DONE_PARTS_CHANGES_APPLIED, "완료: 파트 %d개를 읽고 변경 %d개를 적용함");
        it(DONE_PARTS_CHANGES_APPLIED, "Fatto: %d parti lette, %d modifiche applicate");

        ja(STOPPED_PARTS_CHANGES_APPLIED, "停止：%d パートを読み、%d 件の変更を適用");
        zh(STOPPED_PARTS_CHANGES_APPLIED, "已停止：读取了 %d 个部分，应用了 %d 项更改");
        fr(STOPPED_PARTS_CHANGES_APPLIED, "Arrêté : %d parties lues, %d changements appliqués");
        es(STOPPED_PARTS_CHANGES_APPLIED, "Detenido: %d partes leídas, %d cambios aplicados");
        de(STOPPED_PARTS_CHANGES_APPLIED, "Angehalten: %d Teile gelesen, %d Änderungen übernommen");
        ko(STOPPED_PARTS_CHANGES_APPLIED, "중지됨: 파트 %d개를 읽고 변경 %d개를 적용함");
        it(STOPPED_PARTS_CHANGES_APPLIED, "Fermato: %d parti lette, %d modifiche applicate");

        ja(REVIEW_THE_CHANGES_OF_RUN, "変更の確認（%d 回目）");
        zh(REVIEW_THE_CHANGES_OF_RUN, "审阅更改（第 %d 轮）");
        fr(REVIEW_THE_CHANGES_OF_RUN, "Examiner les modifications (passe %d)");
        es(REVIEW_THE_CHANGES_OF_RUN, "Revisar los cambios (ejecución %d)");
        de(REVIEW_THE_CHANGES_OF_RUN, "Die Änderungen prüfen (Lauf %d)");
        ko(REVIEW_THE_CHANGES_OF_RUN, "변경 사항 검토 (실행 %d)");
        it(REVIEW_THE_CHANGES_OF_RUN, "Rivedi le modifiche (esecuzione %d)");

        ja(REVIEW_THE_TIDY, "整理を確認");
        zh(REVIEW_THE_TIDY, "审阅整理");
        fr(REVIEW_THE_TIDY, "Vérifier le rangement");
        es(REVIEW_THE_TIDY, "Revisar la ordenación");
        de(REVIEW_THE_TIDY, "Aufräumen prüfen");
        ko(REVIEW_THE_TIDY, "정리 검토");
        it(REVIEW_THE_TIDY, "Rivedi il riordino");

        ja(AN_UNCHECKED_CHANGE_IS_NOT_APPLIED, "チェックを外した変更は適用されません。");
        zh(AN_UNCHECKED_CHANGE_IS_NOT_APPLIED, "取消勾选的更改不会被应用。");
        fr(AN_UNCHECKED_CHANGE_IS_NOT_APPLIED, "Un changement que vous décochez n'est pas appliqué.");
        es(AN_UNCHECKED_CHANGE_IS_NOT_APPLIED, "Un cambio que desmarques no se aplica.");
        de(AN_UNCHECKED_CHANGE_IS_NOT_APPLIED, "Eine Änderung, deren Haken du entfernst, wird nicht übernommen.");
        ko(AN_UNCHECKED_CHANGE_IS_NOT_APPLIED, "체크를 해제한 변경은 적용되지 않습니다.");
        it(AN_UNCHECKED_CHANGE_IS_NOT_APPLIED, "Una modifica che deselezioni non viene applicata.");

        ja(REPLACE, "置き換え");
        zh(REPLACE, "替换");
        fr(REPLACE, "Remplacer");
        es(REPLACE, "Reemplazar");
        de(REPLACE, "Ersetzen");
        ko(REPLACE, "교체");
        it(REPLACE, "Sostituisci");

        ja(TIDIED, "整理済み");
        zh(TIDIED, "已整理");
        fr(TIDIED, "rangé");
        es(TIDIED, "ordenado");
        de(TIDIED, "aufgeräumt");
        ko(TIDIED, "정리됨");
        it(TIDIED, "riordinato");

        ja(TIDIED_AFTER_PART_N, "パート %d の後に整理されました。そのパートから再処理すると元に戻ります");
        zh(TIDIED_AFTER_PART_N, "在第 %d 部分之后被整理；从该部分重新处理会将其恢复");
        fr(TIDIED_AFTER_PART_N, "Rangé après la partie %d ; un retraitement depuis cette partie le rétablit");
        es(TIDIED_AFTER_PART_N, "Ordenado después de la parte %d; reprocesar desde esa parte lo restablece");
        de(TIDIED_AFTER_PART_N, "Nach Teil %d aufgeräumt; eine Neuverarbeitung ab diesem Teil stellt es wieder her");
        ko(TIDIED_AFTER_PART_N, "파트 %d 이후에 정리됨. 그 파트부터 다시 처리하면 되돌아옵니다");
        it(TIDIED_AFTER_PART_N, "Riordinato dopo la parte %d; una rielaborazione da quella parte lo ripristina");

        ja(ENDED_BY_THE_STORY_IN_PART_N, "パート %d で物語により終了。そのパートから再処理すると元に戻ります");
        zh(ENDED_BY_THE_STORY_IN_PART_N, "在第 %d 部分被故事结束；从该部分重新处理会将其恢复");
        fr(ENDED_BY_THE_STORY_IN_PART_N, "Terminé par l'histoire dans la partie %d ; un retraitement depuis cette partie le rétablit");
        es(ENDED_BY_THE_STORY_IN_PART_N, "Terminado por la historia en la parte %d; reprocesar desde esa parte lo restablece");
        de(ENDED_BY_THE_STORY_IN_PART_N, "In Teil %d von der Geschichte beendet; eine Neuverarbeitung ab diesem Teil stellt es wieder her");
        ko(ENDED_BY_THE_STORY_IN_PART_N, "파트 %d에서 이야기에 의해 끝남. 그 파트부터 다시 처리하면 되돌아옵니다");
        it(ENDED_BY_THE_STORY_IN_PART_N, "Terminato dalla storia nella parte %d; una rielaborazione da quella parte lo ripristina");

        ja(READ_FROM_THE_STORY_IN_PART_N, "パート %d で物語から読み取った値。そのパートからの再処理で取り消されます");
        zh(READ_FROM_THE_STORY_IN_PART_N, "在第 %d 部分从故事中读取；从该部分重新处理会撤回它");
        fr(READ_FROM_THE_STORY_IN_PART_N, "Lu dans l'histoire, partie %d ; un retraitement depuis cette partie le retire");
        es(READ_FROM_THE_STORY_IN_PART_N, "Leído de la historia en la parte %d; volver a procesar desde esa parte lo deshace");
        de(READ_FROM_THE_STORY_IN_PART_N, "Aus der Geschichte gelesen in Teil %d; eine Neuverarbeitung ab diesem Teil nimmt es zurück");
        ko(READ_FROM_THE_STORY_IN_PART_N, "파트 %d에서 이야기로부터 읽은 값. 그 파트부터 다시 처리하면 취소됩니다");
        it(READ_FROM_THE_STORY_IN_PART_N, "Letto dalla storia nella parte %d; una rielaborazione da quella parte lo annulla");

        ja(BY_THE_TIDY_PART_N, "整理による・パート %d");
        zh(BY_THE_TIDY_PART_N, "由整理写入，第 %d 部分");
        fr(BY_THE_TIDY_PART_N, "par le rangement, partie %d");
        es(BY_THE_TIDY_PART_N, "por la ordenación, parte %d");
        de(BY_THE_TIDY_PART_N, "vom Aufräumen, Teil %d");
        ko(BY_THE_TIDY_PART_N, "정리에 의해, 파트 %d");
        it(BY_THE_TIDY_PART_N, "dal riordino, parte %d");

        ja(WRITTEN_BY_THE_TIDY_AFTER_PART_N, "パート %d の後に整理が書いた値で、物語に書かれたものではありません。そのパートから再処理すると元に戻ります");
        zh(WRITTEN_BY_THE_TIDY_AFTER_PART_N, "由整理在第 %d 部分之后写入，并非故事中所述；从该部分重新处理会将其撤回");
        fr(WRITTEN_BY_THE_TIDY_AFTER_PART_N, "Écrit par le rangement après la partie %d, l'histoire ne le dit pas ; un retraitement depuis cette partie le retire");
        es(WRITTEN_BY_THE_TIDY_AFTER_PART_N, "Escrito por la ordenación después de la parte %d, la historia no lo dice; reprocesar desde esa parte lo retira");
        de(WRITTEN_BY_THE_TIDY_AFTER_PART_N, "Vom Aufräumen nach Teil %d geschrieben, nicht von der Geschichte genannt; eine Neuverarbeitung ab diesem Teil nimmt es zurück");
        ko(WRITTEN_BY_THE_TIDY_AFTER_PART_N, "파트 %d 이후 정리가 쓴 값으로, 이야기에 나온 것이 아닙니다. 그 파트부터 다시 처리하면 되돌려집니다");
        it(WRITTEN_BY_THE_TIDY_AFTER_PART_N, "Scritto dal riordino dopo la parte %d, non detto dalla storia; una rielaborazione da quella parte lo ritira");

        ja(REPROCESS_FROM_PART_N, "パート %d から再処理しますか？そのパート以降から読み取った内容は取り消され、もう一度読まれます。");
        zh(REPROCESS_FROM_PART_N, "要从第 %d 部分重新处理吗？从该部分及之后读取的内容会被撤回并重新读取。");
        fr(REPROCESS_FROM_PART_N, "Retraiter à partir de la partie %d ? Ce qui a été lu dans celle-ci et dans les suivantes est retiré et relu.");
        es(REPROCESS_FROM_PART_N, "¿Volver a procesar desde la parte %d? Lo leído en ella y en las siguientes se deshace y se vuelve a leer.");
        de(REPROCESS_FROM_PART_N, "Ab Teil %d neu verarbeiten? Was in ihm und den späteren Teilen gelesen wurde, wird zurückgenommen und neu gelesen.");
        ko(REPROCESS_FROM_PART_N, "파트 %d부터 다시 처리할까요? 그 파트와 이후 파트에서 읽은 내용은 취소되고 다시 읽힙니다.");
        it(REPROCESS_FROM_PART_N, "Rielaborare dalla parte %d? Ciò che è stato letto in essa e nelle parti successive viene annullato e riletto.");

        ja(RELATIONSHIPS_FROM_THE_STORY, "物語からの関係");
        zh(RELATIONSHIPS_FROM_THE_STORY, "来自故事的关系");
        fr(RELATIONSHIPS_FROM_THE_STORY, "Relations tirées de l'histoire");
        es(RELATIONSHIPS_FROM_THE_STORY, "Relaciones de la historia");
        de(RELATIONSHIPS_FROM_THE_STORY, "Beziehungen aus der Geschichte");
        ko(RELATIONSHIPS_FROM_THE_STORY, "이야기에서 읽은 관계");
        it(RELATIONSHIPS_FROM_THE_STORY, "Relazioni dalla storia");

        ja(UPDATE_FROM_THE_STORY, "物語から更新");
        zh(UPDATE_FROM_THE_STORY, "根据故事更新");
        fr(UPDATE_FROM_THE_STORY, "Mettre à jour depuis l'histoire");
        es(UPDATE_FROM_THE_STORY, "Actualizar desde la historia");
        de(UPDATE_FROM_THE_STORY, "Aus der Geschichte aktualisieren");
        ko(UPDATE_FROM_THE_STORY, "이야기에서 업데이트");
        it(UPDATE_FROM_THE_STORY, "Aggiorna dalla storia");

        ja(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN, "まだ処理していないパートでキャラクターの間に何が変わったかをモデルに尋ねます");
        zh(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN, "询问模型在尚未处理的部分中角色之间发生了什么变化");
        fr(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN, "Demander au modèle ce qui a changé entre les personnages dans les parties pas encore traitées");
        es(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN, "Pregunta al modelo qué cambió entre los personajes en las partes que aún no se han procesado");
        de(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN, "Frag das Modell, was sich zwischen den Figuren in den noch nicht verarbeiteten Teilen geändert hat");
        ko(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN, "아직 처리하지 않은 파트에서 캐릭터 사이에 무엇이 바뀌었는지 모델에게 묻습니다");
        it(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN, "Chiedi al modello cosa è cambiato tra i personaggi nelle parti non ancora elaborate");

        ja(TIDY_THE_RELATIONSHIPS, "関係を整理");
        zh(TIDY_THE_RELATIONSHIPS, "整理关系");
        fr(TIDY_THE_RELATIONSHIPS, "Ranger les relations");
        es(TIDY_THE_RELATIONSHIPS, "Ordenar las relaciones");
        de(TIDY_THE_RELATIONSHIPS, "Beziehungen aufräumen");
        ko(TIDY_THE_RELATIONSHIPS, "관계 정리");
        it(TIDY_THE_RELATIONSHIPS, "Riordina le relazioni");

        ja(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER, "最後のパートをもとに、終わった関係、表現のよくない関係、重複している関係をモデルに尋ねます。ロックした関係はそのまま残ります");
        zh(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER, "根据最后几个部分询问模型哪些关系已经结束、措辞不当或重复列出；锁定的关系会保留");
        fr(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER, "Demander au modèle, d'après les dernières parties, quelles relations sont finies, mal formulées ou en double ; celles qui sont verrouillées restent");
        es(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER, "Pregunta al modelo, según las últimas partes, qué relaciones han terminado, están mal redactadas o aparecen dos veces; las bloqueadas se quedan");
        de(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER, "Frag das Modell anhand der letzten Teile, welche Beziehungen vorbei, schlecht formuliert oder doppelt sind; gesperrte bleiben");
        ko(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER, "마지막 파트를 바탕으로 끝났거나 표현이 좋지 않거나 중복된 관계를 모델에게 묻습니다. 잠긴 관계는 그대로 남습니다");
        it(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER, "Chiedi al modello, dalle ultime parti, quali relazioni sono finite, scritte male o elencate due volte; quelle bloccate restano");

        ja(READ_N_PARTS_FOR_THE_RELATIONSHIPS, "%dパートをモデルで%d回のリクエストに分けて読みますか？物語の本文だけで約%dトークンです。各リクエストにはさらに指示、ロアブック、キャラクターが加わります。");
        zh(READ_N_PARTS_FOR_THE_RELATIONSHIPS, "要用模型读取 %d 个部分（共 %d 次请求）吗？仅故事文本就约 %d 个词元；每次请求还会附加指令、世界书和角色。");
        fr(READ_N_PARTS_FOR_THE_RELATIONSHIPS, "Lire %d parties avec le modèle en %d requêtes ? Le texte de l'histoire seul fait environ %d tokens ; les instructions, le lorebook et les personnages s'y ajoutent à chaque requête.");
        es(READ_N_PARTS_FOR_THE_RELATIONSHIPS, "¿Leer %d partes con el modelo en %d solicitudes? Solo el texto de la historia son unos %d tokens; las instrucciones, el lorebook y los personajes se envían además con cada solicitud.");
        de(READ_N_PARTS_FOR_THE_RELATIONSHIPS, "%d Teile mit dem Modell in %d Anfragen lesen? Allein der Text der Geschichte sind etwa %d Tokens; die Anweisungen, das Lorebook und die Figuren kommen bei jeder Anfrage dazu.");
        ko(READ_N_PARTS_FOR_THE_RELATIONSHIPS, "%d개 파트를 모델로 %d번의 요청에 나누어 읽을까요? 이야기 본문만 약 %d 토큰이며, 요청마다 지시문, 로어북, 캐릭터가 추가로 전송됩니다.");
        it(READ_N_PARTS_FOR_THE_RELATIONSHIPS, "Leggere %d parti con il modello in %d richieste? Il solo testo della storia è di circa %d token; le istruzioni, il lorebook e i personaggi si aggiungono a ogni richiesta.");

        ja(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ, "パートが確定すると、モデルがそれを読んで関係の変化を探します（遅くとも次の生成の前まで）");
        zh(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ, "某个部分定稿后，模型会读取它以查找关系的变化（最迟在下一次生成之前）");
        fr(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ, "Quand une partie est définitive, le modèle la lit pour y trouver les changements des relations (au plus tard avant la génération suivante)");
        es(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ, "Cuando una parte es definitiva, el modelo la lee en busca de cambios en las relaciones (a más tardar antes de la siguiente generación)");
        de(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ, "Wenn ein Teil fertig ist, liest das Modell ihn auf Änderungen der Beziehungen (spätestens vor der nächsten Generierung)");
        ko(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ, "파트가 확정되면 모델이 읽고 관계의 변화를 찾습니다(늦어도 다음 생성 전까지)");
        it(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ, "Quando una parte è definitiva, il modello la legge per trovare i cambiamenti delle relazioni (al più tardi prima della generazione successiva)");

        ja(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST, "適用する前に、モデルが見つけた内容を確認用に表示します。オフの場合はすぐに適用され、関係には読み取ったパートが表示されます。");
        zh(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST, "在应用任何内容之前先显示模型的发现以供审阅。关闭：立即应用；关系会显示其来源部分。");
        fr(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST, "Montrer ce que le modèle a trouvé pour relecture avant d'appliquer quoi que ce soit. Désactivé : c'est appliqué aussitôt ; une relation indique la partie d'où elle vient.");
        es(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST, "Muestra lo que encontró el modelo para revisarlo antes de aplicar nada. Desactivado: se aplica al momento; una relación muestra la parte de la que viene.");
        de(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST, "Zeig dir, was das Modell gefunden hat, zur Prüfung, bevor etwas angewendet wird. Aus: Es wird sofort angewendet; eine Beziehung zeigt den Teil, aus dem sie stammt.");
        ko(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST, "적용하기 전에 모델이 찾은 내용을 검토용으로 보여 줍니다. 끄면 바로 적용되며, 관계에는 읽어 온 파트가 표시됩니다.");
        it(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST, "Mostra ciò che il modello ha trovato per la revisione prima di applicare qualcosa. Disattivato: si applica subito; una relazione mostra la parte da cui viene.");

        ja(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE, "関係はその後変更されているため、手を加えませんでした");
        zh(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE, "该关系此后已被更改，未作改动");
        fr(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE, "La relation a changé depuis, elle n'a pas été touchée");
        es(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE, "La relación ha cambiado desde entonces, no se ha tocado");
        de(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE, "Die Beziehung wurde seitdem geändert, sie blieb unberührt");
        ko(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE, "관계가 그 후 변경되어 그대로 두었습니다");
        it(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE, "La relazione è cambiata da allora, non è stata toccata");

        ja(AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP, "チェックを外した変更では関係はそのまま残ります");
        zh(AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP, "未勾选的更改会让关系保持原样");
        fr(AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP, "Un changement décoché laisse la relation telle quelle");
        es(AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP, "Un cambio sin marcar deja la relación como está");
        de(AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP, "Eine abgewählte Änderung lässt die Beziehung, wie sie ist");
        ko(AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP, "선택을 해제한 변경은 관계를 그대로 둡니다");
        it(AN_UNCHECKED_CHANGE_KEEPS_THE_RELATIONSHIP, "Una modifica non selezionata lascia la relazione com'è");

        ja(THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, "整理はロックした関係に手を加えません");
        zh(THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, "整理时不会改动锁定的关系");
        fr(THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, "Le rangement ne touche pas à une relation verrouillée");
        es(THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, "La ordenación no toca una relación bloqueada");
        de(THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, "Das Aufräumen lässt eine gesperrte Beziehung in Ruhe");
        ko(THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, "정리는 잠긴 관계를 건드리지 않습니다");
        it(THE_TIDY_LEAVES_A_LOCKED_RELATIONSHIP_ALONE, "Il riordino non tocca una relazione bloccata");

        ja(NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, "もう当てはまらない：履歴に残し、マップとプロンプトからは外します");
        zh(NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, "不再成立：保留在历史中，不再出现在关系图和提示词里");
        fr(NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, "Ce n'est plus vrai : la garder dans l'historique, hors de la carte et du prompt");
        es(NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, "Ya no es cierta: se guarda en el historial, fuera del mapa y del prompt");
        de(NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, "Stimmt nicht mehr: im Verlauf behalten, nicht mehr in der Karte und im Prompt");
        ko(NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, "더 이상 사실이 아님: 기록에는 남기고 관계도와 프롬프트에서는 뺍니다");
        it(NOT_TRUE_ANY_MORE_KEEP_THE_RELATIONSHIP, "Non è più vera: resta nella cronologia, fuori dalla mappa e dal prompt");

        ja(DELETE_THIS_RELATIONSHIP_FOR_GOOD, "この関係を完全に削除しますか？");
        zh(DELETE_THIS_RELATIONSHIP_FOR_GOOD, "要彻底删除此关系吗？");
        fr(DELETE_THIS_RELATIONSHIP_FOR_GOOD, "Supprimer définitivement cette relation ?");
        es(DELETE_THIS_RELATIONSHIP_FOR_GOOD, "¿Eliminar esta relación definitivamente?");
        de(DELETE_THIS_RELATIONSHIP_FOR_GOOD, "Diese Beziehung endgültig löschen?");
        ko(DELETE_THIS_RELATIONSHIP_FOR_GOOD, "이 관계를 완전히 삭제할까요?");
        it(DELETE_THIS_RELATIONSHIP_FOR_GOOD, "Eliminare definitivamente questa relazione?");

        ja(EDIT_RELATIONSHIP, "関係を編集");
        zh(EDIT_RELATIONSHIP, "编辑关系");
        fr(EDIT_RELATIONSHIP, "Modifier la relation");
        es(EDIT_RELATIONSHIP, "Editar la relación");
        de(EDIT_RELATIONSHIP, "Beziehung bearbeiten");
        ko(EDIT_RELATIONSHIP, "관계 편집");
        it(EDIT_RELATIONSHIP, "Modifica la relazione");

        ja(READ_THE_STORY_FOR_THE_RELATIONSHIPS, "Character Tracker：物語から関係を読み取る");
        zh(READ_THE_STORY_FOR_THE_RELATIONSHIPS, "Character Tracker：从故事中读取关系");
        fr(READ_THE_STORY_FOR_THE_RELATIONSHIPS, "Character Tracker : lire l'histoire pour les relations");
        es(READ_THE_STORY_FOR_THE_RELATIONSHIPS, "Character Tracker: leer la historia para las relaciones");
        de(READ_THE_STORY_FOR_THE_RELATIONSHIPS, "Character Tracker: die Geschichte nach Beziehungen lesen");
        ko(READ_THE_STORY_FOR_THE_RELATIONSHIPS, "Character Tracker: 이야기에서 관계 읽기");
        it(READ_THE_STORY_FOR_THE_RELATIONSHIPS, "Character Tracker: leggere la storia per le relazioni");

        ja(RELATIONSHIPS_PROMPT, "関係のプロンプト");
        zh(RELATIONSHIPS_PROMPT, "关系的提示词");
        fr(RELATIONSHIPS_PROMPT, "Prompt des relations");
        es(RELATIONSHIPS_PROMPT, "Prompt de las relaciones");
        de(RELATIONSHIPS_PROMPT, "Prompt der Beziehungen");
        ko(RELATIONSHIPS_PROMPT, "관계 프롬프트");
        it(RELATIONSHIPS_PROMPT, "Prompt delle relazioni");

        ja(RELATIONSHIPS_TIDY_PROMPT, "関係の整理のプロンプト");
        zh(RELATIONSHIPS_TIDY_PROMPT, "整理关系的提示词");
        fr(RELATIONSHIPS_TIDY_PROMPT, "Prompt du rangement des relations");
        es(RELATIONSHIPS_TIDY_PROMPT, "Prompt de la ordenación de las relaciones");
        de(RELATIONSHIPS_TIDY_PROMPT, "Prompt für das Aufräumen der Beziehungen");
        ko(RELATIONSHIPS_TIDY_PROMPT, "관계 정리 프롬프트");
        it(RELATIONSHIPS_TIDY_PROMPT, "Prompt del riordino delle relazioni");

        ja(THE_SYSTEM_MESSAGE_OF_THE_READING, "キャラクターの間に何が変わったかを物語からどう読み取るかをモデルに伝えるシステムメッセージです。JSONの回答形式は残してください。プラグインがそれを読み取ります。空の場合は継承されたもの、それもなければ組み込みの文章を使います。");
        zh(THE_SYSTEM_MESSAGE_OF_THE_READING, "告诉模型如何从故事中读取角色之间变化的系统消息。请保留 JSON 回答格式，插件会读取它。留空 = 使用继承的内容，否则使用内置文本。");
        fr(THE_SYSTEM_MESSAGE_OF_THE_READING, "Le message système qui dit au modèle comment lire dans l'histoire ce qui a changé entre les personnages. Gardez le format de réponse JSON, l'extension le lit. Vide = celui qui est hérité, sinon le texte intégré.");
        es(THE_SYSTEM_MESSAGE_OF_THE_READING, "El mensaje de sistema que indica al modelo cómo leer en la historia lo que cambió entre los personajes. Conserva el formato de respuesta JSON, el plugin lo lee. Vacío = el heredado o, si no hay, el texto integrado.");
        de(THE_SYSTEM_MESSAGE_OF_THE_READING, "Die Systemnachricht, die dem Modell sagt, wie es in der Geschichte liest, was sich zwischen den Figuren geändert hat. Behalte das JSON-Antwortformat bei, das Plugin liest es. Leer = die geerbte, sonst der eingebaute Text.");
        ko(THE_SYSTEM_MESSAGE_OF_THE_READING, "캐릭터 사이에 무엇이 바뀌었는지 이야기에서 어떻게 읽을지 모델에게 알려 주는 시스템 메시지입니다. JSON 답변 형식은 플러그인이 읽으므로 그대로 두세요. 비워 두면 상속된 메시지를, 없으면 내장 텍스트를 사용합니다.");
        it(THE_SYSTEM_MESSAGE_OF_THE_READING, "Il messaggio di sistema che dice al modello come leggere nella storia cosa è cambiato tra i personaggi. Mantieni il formato di risposta JSON, il plugin lo legge. Vuoto = quello ereditato, altrimenti il testo integrato.");

        ja(THE_SYSTEM_MESSAGE_OF_THE_TIDY, "関係を取り除き、言い換え、統合する整理のシステムメッセージです。JSONの回答形式は残してください。プラグインがそれを読み取ります。空の場合は継承されたもの、それもなければ組み込みの文章を使います。");
        zh(THE_SYSTEM_MESSAGE_OF_THE_TIDY, "整理用的系统消息，它会删除、改写和合并关系。请保留 JSON 回答格式，插件会读取它。留空 = 使用继承的内容，否则使用内置文本。");
        fr(THE_SYSTEM_MESSAGE_OF_THE_TIDY, "Le message système du rangement, qui retire, reformule et fusionne des relations. Gardez le format de réponse JSON, l'extension le lit. Vide = celui qui est hérité, sinon le texte intégré.");
        es(THE_SYSTEM_MESSAGE_OF_THE_TIDY, "El mensaje de sistema de la ordenación, que quita, reformula y une relaciones. Conserva el formato de respuesta JSON, el plugin lo lee. Vacío = el heredado o, si no hay, el texto integrado.");
        de(THE_SYSTEM_MESSAGE_OF_THE_TIDY, "Die Systemnachricht des Aufräumens, das Beziehungen entfernt, umformuliert und zusammenführt. Behalte das JSON-Antwortformat bei, das Plugin liest es. Leer = die geerbte, sonst der eingebaute Text.");
        ko(THE_SYSTEM_MESSAGE_OF_THE_TIDY, "관계를 빼고, 고쳐 쓰고, 합치는 정리의 시스템 메시지입니다. JSON 답변 형식은 플러그인이 읽으므로 그대로 두세요. 비워 두면 상속된 메시지를, 없으면 내장 텍스트를 사용합니다.");
        it(THE_SYSTEM_MESSAGE_OF_THE_TIDY, "Il messaggio di sistema del riordino, che toglie, riformula e unisce le relazioni. Mantieni il formato di risposta JSON, il plugin lo legge. Vuoto = quello ereditato, altrimenti il testo integrato.");
    }
}
