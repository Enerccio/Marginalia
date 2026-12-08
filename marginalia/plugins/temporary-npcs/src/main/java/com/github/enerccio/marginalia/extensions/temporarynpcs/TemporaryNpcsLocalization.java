package com.github.enerccio.marginalia.extensions.temporarynpcs;

import com.github.enerccio.llm.commons.extensions.PluginLocalizationBundle;

/**
 * Texts of the Temporary NPCs plugin in the languages besides English; the English text is the key.
 */
public class TemporaryNpcsLocalization extends PluginLocalizationBundle {

    public static final TemporaryNpcsLocalization T = new TemporaryNpcsLocalization();

    public static final String TEMPORARY_NPCS = "Temporary NPCs";
    public static final String THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK = "The checked temporary NPCs of the book, each as its name and its text";
    public static final String EDIT = "Edit";
    public static final String DELETE = "Delete";
    public static final String INSERTION = "Insertion";
    public static final String THE_NPCS_CAN_NOT_BE_READ = "The temporary NPCs can not be read: %s";
    public static final String SEARCH = "Search";
    public static final String ADD = "Add";
    public static final String MOVE_TO = "Move to";
    public static final String UNCHECK_ALL = "Uncheck all";
    public static final String NO_TEMPORARY_NPCS_YET = "No temporary NPCs yet";
    public static final String D_CHECKED_ABOUT_D_TOKENS = "%d checked, about %d tokens in the prompt";
    public static final String INCLUDE_IN_THE_PROMPT = "Include in the prompt of the next turns";
    public static final String ALL_MY_BOOKS = "All my books";
    public static final String FOLDER_S = "Folder %s";
    public static final String THIS_BOOK = "This book";
    public static final String WITH_THE_LORE = "With the lore";
    public static final String BEFORE_THE_INSTRUCTIONS = "Before the instructions of the turn";
    public static final String ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS = "Only where a template has {{temporary-npcs}}";
    public static final String DELETE_S = "Delete %s?";
    public static final String DELETE_S_IT_IS_SHARED = "Delete %s? It is shared: the other books lose it too.";
    public static final String THE_NPCS_CAN_NOT_BE_CHANGED = "The temporary NPCs can not be changed: %s";
    public static final String NAME = "Name";
    public static final String TEXT = "Text";
    public static final String NEW_TEMPORARY_NPC = "New temporary NPC";
    public static final String EDIT_TEMPORARY_NPC = "Edit temporary NPC";
    public static final String KEPT_FOR = "Kept for";
    public static final String WHAT_THE_MODEL_READS_ABOUT_THEM = "What the model reads about them while they are checked";
    public static final String SAVE = "Save";
    public static final String THE_NPC_NEEDS_A_NAME = "The NPC needs a name";
    public static final String CANCEL = "Cancel";
    public static final String WRITE_WITH_THE_LORE_GENERATOR = "Write with the Lore Generator";
    public static final String THE_BOOK_HAS_NO_LOREBOOK = "The book has no lorebook for the Lore Generator to read";
    public static final String THE_LORE_GENERATOR_CAN_NOT_BE_OPENED = "The Lore Generator can not be opened: %s";

    @Override
    protected void loadKeys() {
        ja(TEMPORARY_NPCS, "一時NPC");
        zh(TEMPORARY_NPCS, "临时NPC");
        fr(TEMPORARY_NPCS, "PNJ temporaires");
        es(TEMPORARY_NPCS, "PNJ temporales");
        de(TEMPORARY_NPCS, "Temporäre NPCs");
        ko(TEMPORARY_NPCS, "임시 NPC");
        it(TEMPORARY_NPCS, "PNG temporanei");

        ja(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK, "この本でチェックされた一時NPC（名前とテキスト）");
        zh(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK, "本书中已勾选的临时NPC，每个为名称及其文本");
        fr(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK, "Les PNJ temporaires cochés du livre, chacun avec son nom et son texte");
        es(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK, "Los PNJ temporales marcados del libro, cada uno con su nombre y su texto");
        de(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK, "Die angehakten temporären NPCs des Buchs, jeweils Name und Text");
        ko(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK, "책에서 체크된 임시 NPC, 각각 이름과 텍스트");
        it(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK, "I PNG temporanei spuntati del libro, ciascuno con nome e testo");

        ja(EDIT, "編集");
        zh(EDIT, "编辑");
        fr(EDIT, "Modifier");
        es(EDIT, "Editar");
        de(EDIT, "Bearbeiten");
        ko(EDIT, "편집");
        it(EDIT, "Modifica");

        ja(DELETE, "削除");
        zh(DELETE, "删除");
        fr(DELETE, "Supprimer");
        es(DELETE, "Eliminar");
        de(DELETE, "Löschen");
        ko(DELETE, "삭제");
        it(DELETE, "Elimina");

        ja(INSERTION, "挿入位置");
        zh(INSERTION, "插入位置");
        fr(INSERTION, "Insertion");
        es(INSERTION, "Inserción");
        de(INSERTION, "Einfügung");
        ko(INSERTION, "삽입 위치");
        it(INSERTION, "Inserimento");

        ja(THE_NPCS_CAN_NOT_BE_READ, "一時NPCを読み込めません: %s");
        zh(THE_NPCS_CAN_NOT_BE_READ, "无法读取临时NPC：%s");
        fr(THE_NPCS_CAN_NOT_BE_READ, "Impossible de lire les PNJ temporaires : %s");
        es(THE_NPCS_CAN_NOT_BE_READ, "No se pueden leer los PNJ temporales: %s");
        de(THE_NPCS_CAN_NOT_BE_READ, "Die temporären NPCs können nicht gelesen werden: %s");
        ko(THE_NPCS_CAN_NOT_BE_READ, "임시 NPC를 읽을 수 없습니다: %s");
        it(THE_NPCS_CAN_NOT_BE_READ, "Impossibile leggere i PNG temporanei: %s");

        ja(SEARCH, "検索");
        zh(SEARCH, "搜索");
        fr(SEARCH, "Rechercher");
        es(SEARCH, "Buscar");
        de(SEARCH, "Suchen");
        ko(SEARCH, "검색");
        it(SEARCH, "Cerca");

        ja(ADD, "追加");
        zh(ADD, "添加");
        fr(ADD, "Ajouter");
        es(ADD, "Añadir");
        de(ADD, "Hinzufügen");
        ko(ADD, "추가");
        it(ADD, "Aggiungi");

        ja(MOVE_TO, "移動先");
        zh(MOVE_TO, "移动到");
        fr(MOVE_TO, "Déplacer vers");
        es(MOVE_TO, "Mover a");
        de(MOVE_TO, "Verschieben nach");
        ko(MOVE_TO, "이동");
        it(MOVE_TO, "Sposta in");

        ja(UNCHECK_ALL, "すべてのチェックを外す");
        zh(UNCHECK_ALL, "全部取消勾选");
        fr(UNCHECK_ALL, "Tout décocher");
        es(UNCHECK_ALL, "Desmarcar todo");
        de(UNCHECK_ALL, "Alle abwählen");
        ko(UNCHECK_ALL, "모두 체크 해제");
        it(UNCHECK_ALL, "Deseleziona tutto");

        ja(NO_TEMPORARY_NPCS_YET, "一時NPCはまだありません");
        zh(NO_TEMPORARY_NPCS_YET, "还没有临时NPC");
        fr(NO_TEMPORARY_NPCS_YET, "Aucun PNJ temporaire pour l'instant");
        es(NO_TEMPORARY_NPCS_YET, "Todavía no hay PNJ temporales");
        de(NO_TEMPORARY_NPCS_YET, "Noch keine temporären NPCs");
        ko(NO_TEMPORARY_NPCS_YET, "아직 임시 NPC가 없습니다");
        it(NO_TEMPORARY_NPCS_YET, "Ancora nessun PNG temporaneo");

        ja(D_CHECKED_ABOUT_D_TOKENS, "%d 件チェック済み、プロンプトで約 %d トークン");
        zh(D_CHECKED_ABOUT_D_TOKENS, "已勾选 %d 个，提示词中约 %d 个词元");
        fr(D_CHECKED_ABOUT_D_TOKENS, "%d cochés, environ %d jetons dans le prompt");
        es(D_CHECKED_ABOUT_D_TOKENS, "%d marcados, unos %d tokens en el prompt");
        de(D_CHECKED_ABOUT_D_TOKENS, "%d angehakt, etwa %d Tokens im Prompt");
        ko(D_CHECKED_ABOUT_D_TOKENS, "%d개 체크됨, 프롬프트에서 약 %d 토큰");
        it(D_CHECKED_ABOUT_D_TOKENS, "%d spuntati, circa %d token nel prompt");

        ja(INCLUDE_IN_THE_PROMPT, "次のターンのプロンプトに含める");
        zh(INCLUDE_IN_THE_PROMPT, "包含在之后各回合的提示词中");
        fr(INCLUDE_IN_THE_PROMPT, "Inclure dans le prompt des prochains tours");
        es(INCLUDE_IN_THE_PROMPT, "Incluir en el prompt de los próximos turnos");
        de(INCLUDE_IN_THE_PROMPT, "In den Prompt der nächsten Züge aufnehmen");
        ko(INCLUDE_IN_THE_PROMPT, "다음 턴의 프롬프트에 포함");
        it(INCLUDE_IN_THE_PROMPT, "Includi nel prompt dei prossimi turni");

        ja(ALL_MY_BOOKS, "すべての本");
        zh(ALL_MY_BOOKS, "我的所有书");
        fr(ALL_MY_BOOKS, "Tous mes livres");
        es(ALL_MY_BOOKS, "Todos mis libros");
        de(ALL_MY_BOOKS, "Alle meine Bücher");
        ko(ALL_MY_BOOKS, "내 모든 책");
        it(ALL_MY_BOOKS, "Tutti i miei libri");

        ja(FOLDER_S, "フォルダー %s");
        zh(FOLDER_S, "文件夹 %s");
        fr(FOLDER_S, "Dossier %s");
        es(FOLDER_S, "Carpeta %s");
        de(FOLDER_S, "Ordner %s");
        ko(FOLDER_S, "폴더 %s");
        it(FOLDER_S, "Cartella %s");

        ja(THIS_BOOK, "この本");
        zh(THIS_BOOK, "本书");
        fr(THIS_BOOK, "Ce livre");
        es(THIS_BOOK, "Este libro");
        de(THIS_BOOK, "Dieses Buch");
        ko(THIS_BOOK, "이 책");
        it(THIS_BOOK, "Questo libro");

        ja(WITH_THE_LORE, "ロアと一緒に");
        zh(WITH_THE_LORE, "与设定资料一起");
        fr(WITH_THE_LORE, "Avec le lore");
        es(WITH_THE_LORE, "Con el lore");
        de(WITH_THE_LORE, "Mit der Lore");
        ko(WITH_THE_LORE, "로어와 함께");
        it(WITH_THE_LORE, "Con il lore");

        ja(BEFORE_THE_INSTRUCTIONS, "ターンの指示の前");
        zh(BEFORE_THE_INSTRUCTIONS, "在本回合指令之前");
        fr(BEFORE_THE_INSTRUCTIONS, "Avant les instructions du tour");
        es(BEFORE_THE_INSTRUCTIONS, "Antes de las instrucciones del turno");
        de(BEFORE_THE_INSTRUCTIONS, "Vor den Anweisungen des Zugs");
        ko(BEFORE_THE_INSTRUCTIONS, "턴의 지시문 앞");
        it(BEFORE_THE_INSTRUCTIONS, "Prima delle istruzioni del turno");

        ja(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS, "テンプレートに {{temporary-npcs}} がある場所のみ");
        zh(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS, "仅在模板含有 {{temporary-npcs}} 的位置");
        fr(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS, "Seulement là où un modèle contient {{temporary-npcs}}");
        es(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS, "Solo donde una plantilla tenga {{temporary-npcs}}");
        de(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS, "Nur wo eine Vorlage {{temporary-npcs}} enthält");
        ko(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS, "템플릿에 {{temporary-npcs}}가 있는 곳만");
        it(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS, "Solo dove un modello contiene {{temporary-npcs}}");

        ja(DELETE_S, "%s を削除しますか？");
        zh(DELETE_S, "删除 %s？");
        fr(DELETE_S, "Supprimer %s ?");
        es(DELETE_S, "¿Eliminar %s?");
        de(DELETE_S, "%s löschen?");
        ko(DELETE_S, "%s을(를) 삭제할까요?");
        it(DELETE_S, "Eliminare %s?");

        ja(DELETE_S_IT_IS_SHARED, "%s を削除しますか？共有されているため、他の本からも消えます。");
        zh(DELETE_S_IT_IS_SHARED, "删除 %s？它是共享的：其他书也会失去它。");
        fr(DELETE_S_IT_IS_SHARED, "Supprimer %s ? Il est partagé : les autres livres le perdent aussi.");
        es(DELETE_S_IT_IS_SHARED, "¿Eliminar %s? Está compartido: los demás libros también lo pierden.");
        de(DELETE_S_IT_IS_SHARED, "%s löschen? Er ist geteilt: Die anderen Bücher verlieren ihn auch.");
        ko(DELETE_S_IT_IS_SHARED, "%s을(를) 삭제할까요? 공유되어 있어 다른 책에서도 사라집니다.");
        it(DELETE_S_IT_IS_SHARED, "Eliminare %s? È condiviso: anche gli altri libri lo perdono.");

        ja(THE_NPCS_CAN_NOT_BE_CHANGED, "一時NPCを変更できません: %s");
        zh(THE_NPCS_CAN_NOT_BE_CHANGED, "无法更改临时NPC：%s");
        fr(THE_NPCS_CAN_NOT_BE_CHANGED, "Impossible de modifier les PNJ temporaires : %s");
        es(THE_NPCS_CAN_NOT_BE_CHANGED, "No se pueden cambiar los PNJ temporales: %s");
        de(THE_NPCS_CAN_NOT_BE_CHANGED, "Die temporären NPCs können nicht geändert werden: %s");
        ko(THE_NPCS_CAN_NOT_BE_CHANGED, "임시 NPC를 변경할 수 없습니다: %s");
        it(THE_NPCS_CAN_NOT_BE_CHANGED, "Impossibile modificare i PNG temporanei: %s");

        ja(NAME, "名前");
        zh(NAME, "名称");
        fr(NAME, "Nom");
        es(NAME, "Nombre");
        de(NAME, "Name");
        ko(NAME, "이름");
        it(NAME, "Nome");

        ja(TEXT, "テキスト");
        zh(TEXT, "文本");
        fr(TEXT, "Texte");
        es(TEXT, "Texto");
        de(TEXT, "Text");
        ko(TEXT, "텍스트");
        it(TEXT, "Testo");

        ja(NEW_TEMPORARY_NPC, "新しい一時NPC");
        zh(NEW_TEMPORARY_NPC, "新建临时NPC");
        fr(NEW_TEMPORARY_NPC, "Nouveau PNJ temporaire");
        es(NEW_TEMPORARY_NPC, "Nuevo PNJ temporal");
        de(NEW_TEMPORARY_NPC, "Neuer temporärer NPC");
        ko(NEW_TEMPORARY_NPC, "새 임시 NPC");
        it(NEW_TEMPORARY_NPC, "Nuovo PNG temporaneo");

        ja(EDIT_TEMPORARY_NPC, "一時NPCを編集");
        zh(EDIT_TEMPORARY_NPC, "编辑临时NPC");
        fr(EDIT_TEMPORARY_NPC, "Modifier le PNJ temporaire");
        es(EDIT_TEMPORARY_NPC, "Editar PNJ temporal");
        de(EDIT_TEMPORARY_NPC, "Temporären NPC bearbeiten");
        ko(EDIT_TEMPORARY_NPC, "임시 NPC 편집");
        it(EDIT_TEMPORARY_NPC, "Modifica PNG temporaneo");

        ja(KEPT_FOR, "保存先");
        zh(KEPT_FOR, "保存于");
        fr(KEPT_FOR, "Conservé pour");
        es(KEPT_FOR, "Guardado para");
        de(KEPT_FOR, "Gespeichert für");
        ko(KEPT_FOR, "보관 위치");
        it(KEPT_FOR, "Conservato per");

        ja(WHAT_THE_MODEL_READS_ABOUT_THEM, "チェック中にモデルが読む内容");
        zh(WHAT_THE_MODEL_READS_ABOUT_THEM, "勾选时模型读到的关于他们的内容");
        fr(WHAT_THE_MODEL_READS_ABOUT_THEM, "Ce que le modèle lit à leur sujet tant qu'ils sont cochés");
        es(WHAT_THE_MODEL_READS_ABOUT_THEM, "Lo que el modelo lee sobre ellos mientras están marcados");
        de(WHAT_THE_MODEL_READS_ABOUT_THEM, "Was das Modell über sie liest, solange sie angehakt sind");
        ko(WHAT_THE_MODEL_READS_ABOUT_THEM, "체크되어 있는 동안 모델이 읽는 내용");
        it(WHAT_THE_MODEL_READS_ABOUT_THEM, "Ciò che il modello legge su di loro finché sono spuntati");

        ja(SAVE, "保存");
        zh(SAVE, "保存");
        fr(SAVE, "Enregistrer");
        es(SAVE, "Guardar");
        de(SAVE, "Speichern");
        ko(SAVE, "저장");
        it(SAVE, "Salva");

        ja(THE_NPC_NEEDS_A_NAME, "NPCには名前が必要です");
        zh(THE_NPC_NEEDS_A_NAME, "NPC需要一个名称");
        fr(THE_NPC_NEEDS_A_NAME, "Le PNJ a besoin d'un nom");
        es(THE_NPC_NEEDS_A_NAME, "El PNJ necesita un nombre");
        de(THE_NPC_NEEDS_A_NAME, "Der NPC braucht einen Namen");
        ko(THE_NPC_NEEDS_A_NAME, "NPC에는 이름이 필요합니다");
        it(THE_NPC_NEEDS_A_NAME, "Il PNG ha bisogno di un nome");

        ja(CANCEL, "キャンセル");
        zh(CANCEL, "取消");
        fr(CANCEL, "Annuler");
        es(CANCEL, "Cancelar");
        de(CANCEL, "Abbrechen");
        ko(CANCEL, "취소");
        it(CANCEL, "Annulla");

        ja(WRITE_WITH_THE_LORE_GENERATOR, "ロアジェネレーターで書く");
        zh(WRITE_WITH_THE_LORE_GENERATOR, "用设定生成器撰写");
        fr(WRITE_WITH_THE_LORE_GENERATOR, "Écrire avec le générateur de lore");
        es(WRITE_WITH_THE_LORE_GENERATOR, "Escribir con el generador de lore");
        de(WRITE_WITH_THE_LORE_GENERATOR, "Mit dem Lore-Generator schreiben");
        ko(WRITE_WITH_THE_LORE_GENERATOR, "로어 생성기로 쓰기");
        it(WRITE_WITH_THE_LORE_GENERATOR, "Scrivi con il generatore di lore");

        ja(THE_BOOK_HAS_NO_LOREBOOK, "この本にはロアジェネレーターが読むロアブックがありません");
        zh(THE_BOOK_HAS_NO_LOREBOOK, "本书没有可供设定生成器读取的设定集");
        fr(THE_BOOK_HAS_NO_LOREBOOK, "Le livre n'a pas de lorebook que le générateur de lore puisse lire");
        es(THE_BOOK_HAS_NO_LOREBOOK, "El libro no tiene un lorebook que el generador de lore pueda leer");
        de(THE_BOOK_HAS_NO_LOREBOOK, "Das Buch hat kein Lorebook, das der Lore-Generator lesen kann");
        ko(THE_BOOK_HAS_NO_LOREBOOK, "책에 로어 생성기가 읽을 로어북이 없습니다");
        it(THE_BOOK_HAS_NO_LOREBOOK, "Il libro non ha un lorebook che il generatore di lore possa leggere");

        ja(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED, "ロアジェネレーターを開けません: %s");
        zh(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED, "无法打开设定生成器：%s");
        fr(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED, "Impossible d'ouvrir le générateur de lore : %s");
        es(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED, "No se puede abrir el generador de lore: %s");
        de(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED, "Der Lore-Generator kann nicht geöffnet werden: %s");
        ko(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED, "로어 생성기를 열 수 없습니다: %s");
        it(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED, "Impossibile aprire il generatore di lore: %s");
    }
}
