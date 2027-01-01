package com.github.enerccio.marginalia.extensions.formsofaddress;

import com.github.enerccio.llm.commons.extensions.PluginLocalizationBundle;

/**
 * Texts of the Forms of Address in the languages besides English; the English text is the key.
 */
public class FormsOfAddressLocalization extends PluginLocalizationBundle {

    public static final FormsOfAddressLocalization T = new FormsOfAddressLocalization();

    public static final String FORMS_OF_ADDRESS = "Forms of Address";
    public static final String INSERT_INTO_PROMPT = "Insert into prompt";
    public static final String INSERTION_DEPTH = "Insertion depth";
    public static final String MESSAGES_AFTER_THE_FORMS = "Messages after the forms of address: 0 = after the instructions, 1 = right before them";
    public static final String ROLE = "Role";
    public static final String SYSTEM = "System";
    public static final String ASSISTANT = "Assistant";
    public static final String USER = "User";
    public static final String TOKENS_TAKEN_FROM_THE_ROOM = "~%d tokens, taken from the room for the story";
    public static final String TOKENS_NOT_INSERTED = "~%d tokens, not inserted";
    public static final String NOTHING_IS_INSERTED_UNTIL = "Nothing is inserted until a field is filled in";
    public static final String IMPORT_CHARACTERS = "Import characters";
    public static final String ADD_CHARACTER = "Add character";
    public static final String RENAME_OR_DELETE = "Rename or delete";
    public static final String NAME = "Name";
    public static final String SAVE = "Save";
    public static final String CANCEL = "Cancel";
    public static final String DELETE = "Delete";
    public static final String DELETE_THE_CHARACTER = "Delete %s with all forms of address from and to this character?";
    public static final String THERE_IS_ALREADY_A_CHARACTER = "There is already a character with this name";
    public static final String SPEAKS_ADDRESSED = "Speaks ↓ Addressed →";
    public static final String HOW_ADDRESSES = "How %1$s addresses %2$s";
    public static final String EACH_ROW_SPEAKS = "Each row speaks, each column is spoken to. Separate several forms with commas; leave a field empty when it does not matter.";
    public static final String IMPORT_OR_ADD_CHARACTERS = "Import the characters of the book or add them by name, then fill in what they call each other.";
    public static final String FROM = "From";
    public static final String CHARACTER_TRACKER = "Character Tracker";
    public static final String LOREBOOK = "Lorebook";
    public static final String IMPORT = "Import";
    public static final String IMPORT_D = "Import (%d)";
    public static final String NOTHING_TO_IMPORT = "The Character Tracker and the lorebooks of this book have no other characters to import.";

    @Override
    protected void loadKeys() {
        ja(FORMS_OF_ADDRESS, "呼び方");
        zh(FORMS_OF_ADDRESS, "称呼方式");
        fr(FORMS_OF_ADDRESS, "Appellations");
        es(FORMS_OF_ADDRESS, "Tratamientos");
        de(FORMS_OF_ADDRESS, "Anreden");
        ko(FORMS_OF_ADDRESS, "호칭");
        it(FORMS_OF_ADDRESS, "Appellativi");

        ja(INSERT_INTO_PROMPT, "プロンプトに挿入");
        zh(INSERT_INTO_PROMPT, "插入提示词");
        fr(INSERT_INTO_PROMPT, "Insérer dans le prompt");
        es(INSERT_INTO_PROMPT, "Insertar en el prompt");
        de(INSERT_INTO_PROMPT, "In den Prompt einfügen");
        ko(INSERT_INTO_PROMPT, "프롬프트에 삽입");
        it(INSERT_INTO_PROMPT, "Inserisci nel prompt");

        ja(INSERTION_DEPTH, "挿入の深さ");
        zh(INSERTION_DEPTH, "插入深度");
        fr(INSERTION_DEPTH, "Profondeur d'insertion");
        es(INSERTION_DEPTH, "Profundidad de inserción");
        de(INSERTION_DEPTH, "Einfügetiefe");
        ko(INSERTION_DEPTH, "삽입 깊이");
        it(INSERTION_DEPTH, "Profondità di inserimento");

        ja(MESSAGES_AFTER_THE_FORMS, "呼び方の後ろのメッセージ数: 0 = 指示の後、1 = 指示の直前");
        zh(MESSAGES_AFTER_THE_FORMS, "称呼方式之后的消息数：0 = 在指令之后，1 = 紧接在指令之前");
        fr(MESSAGES_AFTER_THE_FORMS, "Messages après les appellations : 0 = après les instructions, 1 = juste avant elles");
        es(MESSAGES_AFTER_THE_FORMS, "Mensajes después de los tratamientos: 0 = después de las instrucciones, 1 = justo antes de ellas");
        de(MESSAGES_AFTER_THE_FORMS, "Nachrichten nach den Anreden: 0 = nach den Anweisungen, 1 = direkt davor");
        ko(MESSAGES_AFTER_THE_FORMS, "호칭 뒤의 메시지 수: 0 = 지시문 뒤, 1 = 지시문 바로 앞");
        it(MESSAGES_AFTER_THE_FORMS, "Messaggi dopo gli appellativi: 0 = dopo le istruzioni, 1 = subito prima di esse");

        ja(ROLE, "ロール");
        zh(ROLE, "角色");
        fr(ROLE, "Rôle");
        es(ROLE, "Rol");
        de(ROLE, "Rolle");
        ko(ROLE, "역할");
        it(ROLE, "Ruolo");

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

        ja(TOKENS_TAKEN_FROM_THE_ROOM, "約%dトークン、物語用の枠から差し引かれます");
        zh(TOKENS_TAKEN_FROM_THE_ROOM, "约 %d 个词元，从故事可用的空间中扣除");
        fr(TOKENS_TAKEN_FROM_THE_ROOM, "~%d jetons, pris sur la place réservée à l'histoire");
        es(TOKENS_TAKEN_FROM_THE_ROOM, "~%d tokens, tomados del espacio para la historia");
        de(TOKENS_TAKEN_FROM_THE_ROOM, "~%d Tokens, vom Platz für die Geschichte abgezogen");
        ko(TOKENS_TAKEN_FROM_THE_ROOM, "~%d 토큰, 이야기를 위한 공간에서 차지함");
        it(TOKENS_TAKEN_FROM_THE_ROOM, "~%d token, presi dallo spazio per la storia");

        ja(TOKENS_NOT_INSERTED, "約%dトークン、挿入されません");
        zh(TOKENS_NOT_INSERTED, "约 %d 个词元，未插入");
        fr(TOKENS_NOT_INSERTED, "~%d jetons, non insérée");
        es(TOKENS_NOT_INSERTED, "~%d tokens, no insertados");
        de(TOKENS_NOT_INSERTED, "~%d Tokens, nicht eingefügt");
        ko(TOKENS_NOT_INSERTED, "~%d 토큰, 삽입되지 않음");
        it(TOKENS_NOT_INSERTED, "~%d token, non inseriti");

        ja(NOTHING_IS_INSERTED_UNTIL, "欄を埋めるまで何も挿入されません");
        zh(NOTHING_IS_INSERTED_UNTIL, "填写至少一格之前不会插入任何内容");
        fr(NOTHING_IS_INSERTED_UNTIL, "Rien n'est inséré tant qu'aucun champ n'est rempli");
        es(NOTHING_IS_INSERTED_UNTIL, "No se inserta nada hasta que se rellene un campo");
        de(NOTHING_IS_INSERTED_UNTIL, "Nichts wird eingefügt, solange kein Feld ausgefüllt ist");
        ko(NOTHING_IS_INSERTED_UNTIL, "칸을 채우기 전에는 아무것도 삽입되지 않습니다");
        it(NOTHING_IS_INSERTED_UNTIL, "Non viene inserito nulla finché non si compila un campo");

        ja(IMPORT_CHARACTERS, "キャラクターを取り込む");
        zh(IMPORT_CHARACTERS, "导入角色");
        fr(IMPORT_CHARACTERS, "Importer des personnages");
        es(IMPORT_CHARACTERS, "Importar personajes");
        de(IMPORT_CHARACTERS, "Charaktere importieren");
        ko(IMPORT_CHARACTERS, "캐릭터 가져오기");
        it(IMPORT_CHARACTERS, "Importa personaggi");

        ja(ADD_CHARACTER, "キャラクターを追加");
        zh(ADD_CHARACTER, "添加角色");
        fr(ADD_CHARACTER, "Ajouter un personnage");
        es(ADD_CHARACTER, "Añadir personaje");
        de(ADD_CHARACTER, "Charakter hinzufügen");
        ko(ADD_CHARACTER, "캐릭터 추가");
        it(ADD_CHARACTER, "Aggiungi personaggio");

        ja(RENAME_OR_DELETE, "名前の変更または削除");
        zh(RENAME_OR_DELETE, "重命名或删除");
        fr(RENAME_OR_DELETE, "Renommer ou supprimer");
        es(RENAME_OR_DELETE, "Renombrar o eliminar");
        de(RENAME_OR_DELETE, "Umbenennen oder löschen");
        ko(RENAME_OR_DELETE, "이름 변경 또는 삭제");
        it(RENAME_OR_DELETE, "Rinomina o elimina");

        ja(NAME, "名前");
        zh(NAME, "名称");
        fr(NAME, "Nom");
        es(NAME, "Nombre");
        de(NAME, "Name");
        ko(NAME, "이름");
        it(NAME, "Nome");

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

        ja(DELETE, "削除");
        zh(DELETE, "删除");
        fr(DELETE, "Supprimer");
        es(DELETE, "Eliminar");
        de(DELETE, "Löschen");
        ko(DELETE, "삭제");
        it(DELETE, "Elimina");

        ja(DELETE_THE_CHARACTER, "%s と、このキャラクターに関するすべての呼び方を削除しますか？");
        zh(DELETE_THE_CHARACTER, "删除 %s 以及与该角色相关的所有称呼？");
        fr(DELETE_THE_CHARACTER, "Supprimer %s et toutes les appellations de ce personnage et envers lui ?");
        es(DELETE_THE_CHARACTER, "¿Eliminar %s y todos los tratamientos de este personaje y hacia él?");
        de(DELETE_THE_CHARACTER, "%s mit allen Anreden von und an diesen Charakter löschen?");
        ko(DELETE_THE_CHARACTER, "%s 및 이 캐릭터와 관련된 모든 호칭을 삭제할까요?");
        it(DELETE_THE_CHARACTER, "Eliminare %s e tutti gli appellativi da e verso questo personaggio?");

        ja(THERE_IS_ALREADY_A_CHARACTER, "この名前のキャラクターは既にいます");
        zh(THERE_IS_ALREADY_A_CHARACTER, "已存在同名角色");
        fr(THERE_IS_ALREADY_A_CHARACTER, "Un personnage porte déjà ce nom");
        es(THERE_IS_ALREADY_A_CHARACTER, "Ya hay un personaje con este nombre");
        de(THERE_IS_ALREADY_A_CHARACTER, "Es gibt bereits einen Charakter mit diesem Namen");
        ko(THERE_IS_ALREADY_A_CHARACTER, "이 이름의 캐릭터가 이미 있습니다");
        it(THERE_IS_ALREADY_A_CHARACTER, "Esiste già un personaggio con questo nome");

        ja(SPEAKS_ADDRESSED, "話し手 ↓ 相手 →");
        zh(SPEAKS_ADDRESSED, "说话者 ↓ 对象 →");
        fr(SPEAKS_ADDRESSED, "Parle ↓ Interpellé →");
        es(SPEAKS_ADDRESSED, "Habla ↓ Interpelado →");
        de(SPEAKS_ADDRESSED, "Spricht ↓ Angesprochen →");
        ko(SPEAKS_ADDRESSED, "말하는 사람 ↓ 상대 →");
        it(SPEAKS_ADDRESSED, "Parla ↓ Interpellato →");

        ja(HOW_ADDRESSES, "%1$s から %2$s への呼び方");
        zh(HOW_ADDRESSES, "%1$s 如何称呼 %2$s");
        fr(HOW_ADDRESSES, "Comment %1$s appelle %2$s");
        es(HOW_ADDRESSES, "Cómo llama %1$s a %2$s");
        de(HOW_ADDRESSES, "Wie %1$s %2$s anredet");
        ko(HOW_ADDRESSES, "%1$s → %2$s 호칭");
        it(HOW_ADDRESSES, "Come %1$s chiama %2$s");

        ja(EACH_ROW_SPEAKS, "行が話し手、列が相手です。複数の呼び方はカンマで区切り、決めなくてよい欄は空のままにします。");
        zh(EACH_ROW_SPEAKS, "每行是说话者，每列是对象。多个称呼用逗号分隔；无关紧要的可以留空。");
        fr(EACH_ROW_SPEAKS, "Chaque ligne parle, chaque colonne est interpellée. Séparez plusieurs formes par des virgules ; laissez vide ce qui n'a pas d'importance.");
        es(EACH_ROW_SPEAKS, "Cada fila habla, a cada columna se le habla. Separe varias formas con comas; deje vacío lo que no importe.");
        de(EACH_ROW_SPEAKS, "Jede Zeile spricht, jede Spalte wird angesprochen. Mehrere Anreden mit Kommas trennen; leer lassen, was keine Rolle spielt.");
        ko(EACH_ROW_SPEAKS, "행은 말하는 사람, 열은 상대입니다. 여러 호칭은 쉼표로 구분하고, 중요하지 않은 칸은 비워 두세요.");
        it(EACH_ROW_SPEAKS, "Ogni riga parla, a ogni colonna ci si rivolge. Separare più forme con virgole; lasciare vuoto ciò che non importa.");

        ja(IMPORT_OR_ADD_CHARACTERS, "本のキャラクターを取り込むか名前で追加し、互いの呼び方を記入してください。");
        zh(IMPORT_OR_ADD_CHARACTERS, "导入本书的角色或按名称添加，然后填写他们之间的称呼。");
        fr(IMPORT_OR_ADD_CHARACTERS, "Importez les personnages du livre ou ajoutez-les par leur nom, puis indiquez comment ils s'appellent entre eux.");
        es(IMPORT_OR_ADD_CHARACTERS, "Importe los personajes del libro o añádalos por su nombre y rellene cómo se llaman entre sí.");
        de(IMPORT_OR_ADD_CHARACTERS, "Importieren Sie die Charaktere des Buchs oder fügen Sie sie mit Namen hinzu und tragen Sie ein, wie sie einander anreden.");
        ko(IMPORT_OR_ADD_CHARACTERS, "책의 캐릭터를 가져오거나 이름으로 추가한 다음 서로 부르는 호칭을 입력하세요.");
        it(IMPORT_OR_ADD_CHARACTERS, "Importare i personaggi del libro o aggiungerli per nome, poi indicare come si chiamano tra loro.");

        ja(FROM, "取り込み元");
        zh(FROM, "来源");
        fr(FROM, "Source");
        es(FROM, "Origen");
        de(FROM, "Aus");
        ko(FROM, "출처");
        it(FROM, "Da");

        ja(CHARACTER_TRACKER, "キャラクタートラッカー");
        zh(CHARACTER_TRACKER, "角色追踪");
        fr(CHARACTER_TRACKER, "Character Tracker");
        es(CHARACTER_TRACKER, "Character Tracker");
        de(CHARACTER_TRACKER, "Character Tracker");
        ko(CHARACTER_TRACKER, "캐릭터 트래커");
        it(CHARACTER_TRACKER, "Character Tracker");

        ja(LOREBOOK, "ロアブック");
        zh(LOREBOOK, "世界书");
        fr(LOREBOOK, "Lorebook");
        es(LOREBOOK, "Lorebook");
        de(LOREBOOK, "Lorebook");
        ko(LOREBOOK, "로어북");
        it(LOREBOOK, "Lorebook");

        ja(IMPORT, "取り込む");
        zh(IMPORT, "导入");
        fr(IMPORT, "Importer");
        es(IMPORT, "Importar");
        de(IMPORT, "Importieren");
        ko(IMPORT, "가져오기");
        it(IMPORT, "Importa");

        ja(IMPORT_D, "取り込む (%d)");
        zh(IMPORT_D, "导入 (%d)");
        fr(IMPORT_D, "Importer (%d)");
        es(IMPORT_D, "Importar (%d)");
        de(IMPORT_D, "Importieren (%d)");
        ko(IMPORT_D, "가져오기 (%d)");
        it(IMPORT_D, "Importa (%d)");

        ja(NOTHING_TO_IMPORT, "この本のキャラクタートラッカーとロアブックに、ほかに取り込めるキャラクターはいません。");
        zh(NOTHING_TO_IMPORT, "本书的角色追踪和世界书中没有其他可导入的角色。");
        fr(NOTHING_TO_IMPORT, "Le Character Tracker et les lorebooks de ce livre n'ont pas d'autres personnages à importer.");
        es(NOTHING_TO_IMPORT, "El Character Tracker y los lorebooks de este libro no tienen más personajes que importar.");
        de(NOTHING_TO_IMPORT, "Der Character Tracker und die Lorebooks dieses Buchs haben keine weiteren Charaktere zum Importieren.");
        ko(NOTHING_TO_IMPORT, "이 책의 캐릭터 트래커와 로어북에 가져올 다른 캐릭터가 없습니다.");
        it(NOTHING_TO_IMPORT, "Il Character Tracker e i lorebook di questo libro non hanno altri personaggi da importare.");
    }
}
