package com.github.enerccio.marginalia.extensions.loreupdater;

import com.github.enerccio.llm.commons.extensions.PluginLocalizationBundle;

/**
 * Texts of the Lore Updater plugin in the languages besides English; the English text is the key.
 */
public class LoreUpdaterLocalization extends PluginLocalizationBundle {

    public static final LoreUpdaterLocalization T = new LoreUpdaterLocalization();

    public static final String LORE_UPDATER = "Lore Updater";
    public static final String LORE_UPDATES = "Lore updates";
    public static final String LORE_UPDATE_PROMPT = "Lore update prompt";
    public static final String THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL = "The system message that tells the model how to bring the lore entries up to date with the story";
    public static final String ANOTHER_BRANCH = "another branch";
    public static final String AN_ENTRY_OF_THE_LOREBOOK = "An entry of the lorebook";
    public static final String AN_UNCHECKED_TEXT_IS_LEFT_OUT = "An unchecked text is left out; the parts count as read either way.";
    public static final String A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART = "A version that holds after the last part of the active branch";
    public static final String BY_THE_MODEL = "by the model";
    public static final String CANCEL = "Cancel";
    public static final String CHOOSE_A_MODEL_FOR_THE_READING = "Choose a model for the reading in the settings of the tab, or give the book a model";
    public static final String CLOSE = "Close";
    public static final String DELETE = "Delete";
    public static final String DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT = "Difference from the entry's own text";
    public static final String DIFFERENCE_FROM_THE_PREVIOUS_VERSION = "Difference from the previous version";
    public static final String D_PARTS_ARE_LEFT_TO_READ = "%d parts are left to read: read the story again";
    public static final String EDIT = "Edit";
    public static final String EDITED = "edited";
    public static final String EDIT_THE_BOOK_S_VERSION = "Edit the book's version";
    public static final String EDIT_THE_ENTRY_ITSELF = "Edit the entry itself";
    public static final String EDIT_THE_TEXT = "Edit the text";
    public static final String EVERY_PART_HAS_BEEN_READ = "Every part of the active branch has been read";
    public static final String FROM_THE_START = "from the start";
    public static final String KEEP_VERSIONS = "Keep versions";
    public static final String KEEP_VERSIONS_IN_THIS_BOOK = "Keep versions in this book";
    public static final String MODEL_FOR_THE_READING = "Model for the reading";
    public static final String NEW_VERSION = "new version";
    public static final String NEW_VERSIONS_OF_THE_LORE = "New versions of the lore";
    public static final String NEW_VERSION_AFTER_PART_D = "New version after part %d";
    public static final String NEW_VERSION_HERE = "New version here";
    public static final String NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET = "No entry has versions in this book yet. Choose one above, keep versions from an entry in the Lore tab, or let the model read the story.";
    public static final String ON_OTHER_BRANCHES_D = "On other branches (%d)";
    public static final String PART_D = "part %d";
    public static final String PROTOCOL_FOR_THE_READING = "Protocol for the reading";
    public static final String READ_D_OF_D_PARTS = "Read %d of %d parts";
    public static final String READ_FROM_THE_START = "Read from the start";
    public static final String READ_THE_STORY = "Read the story";
    public static final String SAVE = "Save";
    public static final String SETTINGS = "Settings";
    public static final String SHOW = "Show";
    public static final String STOP = "Stop";
    public static final String STOP_KEEPING_VERSIONS = "Stop keeping versions";
    public static final String STOP_KEEPING_VERSIONS_OF_S = "Stop keeping versions of %s? Its versions are deleted (the log can bring them back) and the turns use the entry's own text.";
    public static final String S_D_VERSIONS = "%s: %d versions";
    public static final String S_ENTRY_THIS_VERSION = "%s: the entry → this version";
    public static final String S_PREVIOUS_THIS_VERSION = "%s: the previous version → this version";
    public static final String S_THE_ENTRY_S_OWN_TEXT = "%s: the entry's own text";
    public static final String THE_CHANGE_CAN_NOT_BE_TAKEN_BACK = "The change can not be taken back: the text was changed since, or the entry is gone";
    public static final String THE_CHECKED_TEXTS_BECOME_VERSIONS = "The checked texts become versions of the entries in this book, from the part where the story changed them. The entries themselves stay as they are.";
    public static final String THE_ENTRY_IS_GONE = "The entry is gone";
    public static final String THE_ENTRY_S_OWN_TEXT = "The entry's own text";
    public static final String THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH = "The last part read is not on this branch: the next reading starts at the first part";
    public static final String THE_MODEL_OF_THE_BOOK = "The model of the book";
    public static final String THE_MODEL_READS_PARTS_D_TO_D = "The model reads parts %d to %d…";
    public static final String THE_MODEL_READS_THE_PARTS_NOT_READ_YET = "The model reads the parts not read yet and proposes new versions of the entries they used";
    public static final String THE_NEXT_READING_STARTS_AT_THE_FIRST_PART = "The next reading starts at the first part of the active branch. The versions stay. Go on?";
    public static final String THE_READING_FAILED_S = "The reading failed: %s";
    public static final String THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK = "The story can change this entry in this book: the turns use the book's version, other books keep the entry as it is";
    public static final String THE_STORY_CHANGED_NO_ENTRY = "The parts read change no entry";
    public static final String THE_TEXTS_ARE_THE_SAME = "The texts are the same";
    public static final String THE_TURNS_USE_THIS_VERSION_NOW = "The turns use this version now";
    public static final String THIS_BOOK_HAS_ITS_OWN_VERSION = "This book has its own version of the entry: the text below is the one at the end of the active branch, and edits change it, not the entry";
    public static final String VERSION_DELETED = "version deleted";
    public static final String VERSION_EDITED = "version edited";
    public static final String WRITE_INTO_THE_ENTRY = "Write into the entry";
    public static final String WRITE_THIS_VERSION_INTO_S = "Write this version into %s? Every book that uses the entry gets the text, and this book keeps no versions of it any more (the log can take it back).";
    public static final String WRITE_THIS_VERSION_INTO_S_HISTORY = "Write this version into %s? Every book that uses the entry gets the text, and this book keeps no versions of it any more. The history of the entry (Lorebook VCS) keeps the text before.";
    public static final String WRITTEN_INTO_THE_ENTRY = "written into the entry";
    public static final String YOU_EDIT_THE_ENTRY_ITSELF = "You edit the entry itself: every book that uses it gets the change";

    @Override
    protected void loadKeys() {
        ja(LORE_UPDATER, "ロアアップデーター");
        zh(LORE_UPDATER, "设定更新器");
        fr(LORE_UPDATER, "Mise à jour du lore");
        es(LORE_UPDATER, "Actualizador de lore");
        de(LORE_UPDATER, "Lore-Aktualisierer");
        ko(LORE_UPDATER, "로어 업데이터");
        it(LORE_UPDATER, "Aggiornamento del lore");

        ja(LORE_UPDATES, "ロアの更新");
        zh(LORE_UPDATES, "设定更新");
        fr(LORE_UPDATES, "Mises à jour du lore");
        es(LORE_UPDATES, "Actualizaciones del lore");
        de(LORE_UPDATES, "Lore-Aktualisierungen");
        ko(LORE_UPDATES, "로어 업데이트");
        it(LORE_UPDATES, "Aggiornamenti del lore");

        ja(LORE_UPDATE_PROMPT, "ロア更新プロンプト");
        zh(LORE_UPDATE_PROMPT, "设定更新提示词");
        fr(LORE_UPDATE_PROMPT, "Prompt de mise à jour du lore");
        es(LORE_UPDATE_PROMPT, "Prompt de actualización del lore");
        de(LORE_UPDATE_PROMPT, "Prompt der Lore-Aktualisierung");
        ko(LORE_UPDATE_PROMPT, "로어 업데이트 프롬프트");
        it(LORE_UPDATE_PROMPT, "Prompt di aggiornamento del lore");

        ja(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL, "ストーリーに合わせてロアエントリーを更新する方法をモデルに伝えるシステムメッセージ");
        zh(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL, "告诉模型如何根据故事更新设定条目的系统消息");
        fr(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL, "Le message système qui explique au modèle comment mettre les entrées du lore à jour selon l'histoire");
        es(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL, "El mensaje de sistema que indica al modelo cómo actualizar las entradas del lore según la historia");
        de(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL, "Die Systemnachricht, die dem Modell sagt, wie es die Lore-Einträge an die Geschichte anpasst");
        ko(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL, "스토리에 맞춰 로어 항목을 갱신하는 방법을 모델에게 알려 주는 시스템 메시지");
        it(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL, "Il messaggio di sistema che spiega al modello come aggiornare le voci del lore secondo la storia");

        ja(ANOTHER_BRANCH, "別の分岐");
        zh(ANOTHER_BRANCH, "另一个分支");
        fr(ANOTHER_BRANCH, "une autre branche");
        es(ANOTHER_BRANCH, "otra rama");
        de(ANOTHER_BRANCH, "ein anderer Zweig");
        ko(ANOTHER_BRANCH, "다른 분기");
        it(ANOTHER_BRANCH, "un altro ramo");

        ja(AN_ENTRY_OF_THE_LOREBOOK, "ロアブックのエントリー");
        zh(AN_ENTRY_OF_THE_LOREBOOK, "设定集中的条目");
        fr(AN_ENTRY_OF_THE_LOREBOOK, "Une entrée du lorebook");
        es(AN_ENTRY_OF_THE_LOREBOOK, "Una entrada del lorebook");
        de(AN_ENTRY_OF_THE_LOREBOOK, "Ein Eintrag des Lorebooks");
        ko(AN_ENTRY_OF_THE_LOREBOOK, "로어북의 항목");
        it(AN_ENTRY_OF_THE_LOREBOOK, "Una voce del lorebook");

        ja(AN_UNCHECKED_TEXT_IS_LEFT_OUT, "チェックを外したテキストは使われません。どちらの場合もパートは読み済みになります。");
        zh(AN_UNCHECKED_TEXT_IS_LEFT_OUT, "未勾选的文本将被舍弃；无论如何这些部分都算作已读。");
        fr(AN_UNCHECKED_TEXT_IS_LEFT_OUT, "Un texte décoché est écarté ; les parties comptent comme lues dans tous les cas.");
        es(AN_UNCHECKED_TEXT_IS_LEFT_OUT, "Un texto sin marcar se descarta; las partes cuentan como leídas en cualquier caso.");
        de(AN_UNCHECKED_TEXT_IS_LEFT_OUT, "Ein nicht angehakter Text wird ausgelassen; die Teile gelten in jedem Fall als gelesen.");
        ko(AN_UNCHECKED_TEXT_IS_LEFT_OUT, "체크하지 않은 텍스트는 제외되며, 어느 경우든 해당 파트는 읽은 것으로 처리됩니다.");
        it(AN_UNCHECKED_TEXT_IS_LEFT_OUT, "Un testo non selezionato viene scartato; le parti contano comunque come lette.");

        ja(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART, "アクティブな分岐の最後のパート以降に有効なバージョン");
        zh(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART, "在当前分支最后一部分之后生效的版本");
        fr(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART, "Une version valable après la dernière partie de la branche active");
        es(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART, "Una versión válida después de la última parte de la rama activa");
        de(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART, "Eine Version, die nach dem letzten Teil des aktiven Zweigs gilt");
        ko(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART, "활성 분기의 마지막 파트 이후에 적용되는 버전");
        it(A_VERSION_THAT_HOLDS_AFTER_THE_LAST_PART, "Una versione valida dopo l'ultima parte del ramo attivo");

        ja(BY_THE_MODEL, "モデルによる");
        zh(BY_THE_MODEL, "由模型生成");
        fr(BY_THE_MODEL, "par le modèle");
        es(BY_THE_MODEL, "por el modelo");
        de(BY_THE_MODEL, "vom Modell");
        ko(BY_THE_MODEL, "모델 작성");
        it(BY_THE_MODEL, "dal modello");

        ja(CANCEL, "キャンセル");
        zh(CANCEL, "取消");
        fr(CANCEL, "Annuler");
        es(CANCEL, "Cancelar");
        de(CANCEL, "Abbrechen");
        ko(CANCEL, "취소");
        it(CANCEL, "Annulla");

        ja(CHOOSE_A_MODEL_FOR_THE_READING, "タブの設定で読み取り用のモデルを選ぶか、本にモデルを設定してください");
        zh(CHOOSE_A_MODEL_FOR_THE_READING, "请在此标签页的设置中为阅读选择模型，或为本书设置模型");
        fr(CHOOSE_A_MODEL_FOR_THE_READING, "Choisissez un modèle pour la lecture dans les paramètres de l'onglet, ou donnez un modèle au livre");
        es(CHOOSE_A_MODEL_FOR_THE_READING, "Elija un modelo para la lectura en los ajustes de la pestaña o asigne un modelo al libro");
        de(CHOOSE_A_MODEL_FOR_THE_READING, "Wählen Sie in den Einstellungen des Tabs ein Modell für das Lesen oder geben Sie dem Buch ein Modell");
        ko(CHOOSE_A_MODEL_FOR_THE_READING, "탭 설정에서 읽기용 모델을 고르거나 책에 모델을 지정하세요");
        it(CHOOSE_A_MODEL_FOR_THE_READING, "Scegli un modello per la lettura nelle impostazioni della scheda, oppure assegna un modello al libro");

        ja(CLOSE, "閉じる");
        zh(CLOSE, "关闭");
        fr(CLOSE, "Fermer");
        es(CLOSE, "Cerrar");
        de(CLOSE, "Schließen");
        ko(CLOSE, "닫기");
        it(CLOSE, "Chiudi");

        ja(DELETE, "削除");
        zh(DELETE, "删除");
        fr(DELETE, "Supprimer");
        es(DELETE, "Eliminar");
        de(DELETE, "Löschen");
        ko(DELETE, "삭제");
        it(DELETE, "Elimina");

        ja(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT, "エントリー本来のテキストとの差分");
        zh(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT, "与条目原文的差异");
        fr(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT, "Différence avec le texte propre de l'entrée");
        es(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT, "Diferencia con el texto propio de la entrada");
        de(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT, "Unterschied zum eigenen Text des Eintrags");
        ko(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT, "항목 원래 텍스트와의 차이");
        it(DIFFERENCE_FROM_THE_ENTRY_S_OWN_TEXT, "Differenza dal testo proprio della voce");

        ja(DIFFERENCE_FROM_THE_PREVIOUS_VERSION, "前のバージョンとの差分");
        zh(DIFFERENCE_FROM_THE_PREVIOUS_VERSION, "与上一版本的差异");
        fr(DIFFERENCE_FROM_THE_PREVIOUS_VERSION, "Différence avec la version précédente");
        es(DIFFERENCE_FROM_THE_PREVIOUS_VERSION, "Diferencia con la versión anterior");
        de(DIFFERENCE_FROM_THE_PREVIOUS_VERSION, "Unterschied zur vorigen Version");
        ko(DIFFERENCE_FROM_THE_PREVIOUS_VERSION, "이전 버전과의 차이");
        it(DIFFERENCE_FROM_THE_PREVIOUS_VERSION, "Differenza dalla versione precedente");

        ja(D_PARTS_ARE_LEFT_TO_READ, "残り%d パートが未読です。もう一度ストーリーを読み取ってください");
        zh(D_PARTS_ARE_LEFT_TO_READ, "还有 %d 个部分未读：请再次阅读故事");
        fr(D_PARTS_ARE_LEFT_TO_READ, "Il reste %d parties à lire : relancez la lecture de l'histoire");
        es(D_PARTS_ARE_LEFT_TO_READ, "Quedan %d partes por leer: vuelva a leer la historia");
        de(D_PARTS_ARE_LEFT_TO_READ, "%d Teile sind noch zu lesen: lesen Sie die Geschichte erneut");
        ko(D_PARTS_ARE_LEFT_TO_READ, "읽을 파트가 %d개 남았습니다. 스토리를 다시 읽으세요");
        it(D_PARTS_ARE_LEFT_TO_READ, "Restano %d parti da leggere: rileggi la storia");

        ja(EDIT, "編集");
        zh(EDIT, "编辑");
        fr(EDIT, "Modifier");
        es(EDIT, "Editar");
        de(EDIT, "Bearbeiten");
        ko(EDIT, "편집");
        it(EDIT, "Modifica");

        ja(EDITED, "編集済み");
        zh(EDITED, "已编辑");
        fr(EDITED, "modifiée");
        es(EDITED, "editada");
        de(EDITED, "bearbeitet");
        ko(EDITED, "편집됨");
        it(EDITED, "modificata");

        ja(EDIT_THE_BOOK_S_VERSION, "本のバージョンを編集");
        zh(EDIT_THE_BOOK_S_VERSION, "编辑本书的版本");
        fr(EDIT_THE_BOOK_S_VERSION, "Modifier la version du livre");
        es(EDIT_THE_BOOK_S_VERSION, "Editar la versión del libro");
        de(EDIT_THE_BOOK_S_VERSION, "Die Version des Buchs bearbeiten");
        ko(EDIT_THE_BOOK_S_VERSION, "책의 버전 편집");
        it(EDIT_THE_BOOK_S_VERSION, "Modifica la versione del libro");

        ja(EDIT_THE_ENTRY_ITSELF, "エントリー自体を編集");
        zh(EDIT_THE_ENTRY_ITSELF, "编辑条目本身");
        fr(EDIT_THE_ENTRY_ITSELF, "Modifier l'entrée elle-même");
        es(EDIT_THE_ENTRY_ITSELF, "Editar la entrada misma");
        de(EDIT_THE_ENTRY_ITSELF, "Den Eintrag selbst bearbeiten");
        ko(EDIT_THE_ENTRY_ITSELF, "항목 자체 편집");
        it(EDIT_THE_ENTRY_ITSELF, "Modifica la voce stessa");

        ja(EDIT_THE_TEXT, "テキストを編集");
        zh(EDIT_THE_TEXT, "编辑文本");
        fr(EDIT_THE_TEXT, "Modifier le texte");
        es(EDIT_THE_TEXT, "Editar el texto");
        de(EDIT_THE_TEXT, "Den Text bearbeiten");
        ko(EDIT_THE_TEXT, "텍스트 편집");
        it(EDIT_THE_TEXT, "Modifica il testo");

        ja(EVERY_PART_HAS_BEEN_READ, "アクティブな分岐のすべてのパートは読み取り済みです");
        zh(EVERY_PART_HAS_BEEN_READ, "当前分支的所有部分都已读过");
        fr(EVERY_PART_HAS_BEEN_READ, "Toutes les parties de la branche active ont été lues");
        es(EVERY_PART_HAS_BEEN_READ, "Todas las partes de la rama activa ya se han leído");
        de(EVERY_PART_HAS_BEEN_READ, "Alle Teile des aktiven Zweigs wurden gelesen");
        ko(EVERY_PART_HAS_BEEN_READ, "활성 분기의 모든 파트를 읽었습니다");
        it(EVERY_PART_HAS_BEEN_READ, "Tutte le parti del ramo attivo sono state lette");

        ja(FROM_THE_START, "最初から");
        zh(FROM_THE_START, "从开头起");
        fr(FROM_THE_START, "depuis le début");
        es(FROM_THE_START, "desde el principio");
        de(FROM_THE_START, "von Anfang an");
        ko(FROM_THE_START, "처음부터");
        it(FROM_THE_START, "dall'inizio");

        ja(KEEP_VERSIONS, "バージョンを保持");
        zh(KEEP_VERSIONS, "保留版本");
        fr(KEEP_VERSIONS, "Garder des versions");
        es(KEEP_VERSIONS, "Guardar versiones");
        de(KEEP_VERSIONS, "Versionen führen");
        ko(KEEP_VERSIONS, "버전 유지");
        it(KEEP_VERSIONS, "Tieni versioni");

        ja(KEEP_VERSIONS_IN_THIS_BOOK, "この本でバージョンを保持");
        zh(KEEP_VERSIONS_IN_THIS_BOOK, "在本书中保留版本");
        fr(KEEP_VERSIONS_IN_THIS_BOOK, "Garder des versions dans ce livre");
        es(KEEP_VERSIONS_IN_THIS_BOOK, "Guardar versiones en este libro");
        de(KEEP_VERSIONS_IN_THIS_BOOK, "Versionen in diesem Buch führen");
        ko(KEEP_VERSIONS_IN_THIS_BOOK, "이 책에서 버전 유지");
        it(KEEP_VERSIONS_IN_THIS_BOOK, "Tieni versioni in questo libro");

        ja(MODEL_FOR_THE_READING, "読み取り用のモデル");
        zh(MODEL_FOR_THE_READING, "阅读所用的模型");
        fr(MODEL_FOR_THE_READING, "Modèle pour la lecture");
        es(MODEL_FOR_THE_READING, "Modelo para la lectura");
        de(MODEL_FOR_THE_READING, "Modell für das Lesen");
        ko(MODEL_FOR_THE_READING, "읽기용 모델");
        it(MODEL_FOR_THE_READING, "Modello per la lettura");

        ja(NEW_VERSION, "新しいバージョン");
        zh(NEW_VERSION, "新版本");
        fr(NEW_VERSION, "nouvelle version");
        es(NEW_VERSION, "nueva versión");
        de(NEW_VERSION, "neue Version");
        ko(NEW_VERSION, "새 버전");
        it(NEW_VERSION, "nuova versione");

        ja(NEW_VERSIONS_OF_THE_LORE, "ロアの新しいバージョン");
        zh(NEW_VERSIONS_OF_THE_LORE, "设定的新版本");
        fr(NEW_VERSIONS_OF_THE_LORE, "Nouvelles versions du lore");
        es(NEW_VERSIONS_OF_THE_LORE, "Nuevas versiones del lore");
        de(NEW_VERSIONS_OF_THE_LORE, "Neue Versionen der Lore");
        ko(NEW_VERSIONS_OF_THE_LORE, "로어의 새 버전");
        it(NEW_VERSIONS_OF_THE_LORE, "Nuove versioni del lore");

        ja(NEW_VERSION_AFTER_PART_D, "パート%d 以降の新しいバージョン");
        zh(NEW_VERSION_AFTER_PART_D, "第 %d 部分之后的新版本");
        fr(NEW_VERSION_AFTER_PART_D, "Nouvelle version après la partie %d");
        es(NEW_VERSION_AFTER_PART_D, "Nueva versión después de la parte %d");
        de(NEW_VERSION_AFTER_PART_D, "Neue Version nach Teil %d");
        ko(NEW_VERSION_AFTER_PART_D, "파트 %d 이후의 새 버전");
        it(NEW_VERSION_AFTER_PART_D, "Nuova versione dopo la parte %d");

        ja(NEW_VERSION_HERE, "ここに新しいバージョン");
        zh(NEW_VERSION_HERE, "在此新建版本");
        fr(NEW_VERSION_HERE, "Nouvelle version ici");
        es(NEW_VERSION_HERE, "Nueva versión aquí");
        de(NEW_VERSION_HERE, "Neue Version hier");
        ko(NEW_VERSION_HERE, "여기에 새 버전");
        it(NEW_VERSION_HERE, "Nuova versione qui");

        ja(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET, "この本にはまだバージョンのあるエントリーがありません。上で選ぶか、ロアタブのエントリーでバージョンを保持するか、モデルにストーリーを読ませてください。");
        zh(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET, "本书中还没有任何条目有版本。请在上方选择一个，或在设定标签页的条目中保留版本，或让模型阅读故事。");
        fr(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET, "Aucune entrée n'a encore de versions dans ce livre. Choisissez-en une ci-dessus, gardez des versions depuis une entrée de l'onglet Lore, ou laissez le modèle lire l'histoire.");
        es(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET, "Ninguna entrada tiene versiones en este libro todavía. Elija una arriba, guarde versiones desde una entrada de la pestaña Lore o deje que el modelo lea la historia.");
        de(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET, "Noch kein Eintrag hat Versionen in diesem Buch. Wählen Sie oben einen, führen Sie Versionen von einem Eintrag im Lore-Tab aus, oder lassen Sie das Modell die Geschichte lesen.");
        ko(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET, "이 책에서 버전이 있는 항목이 아직 없습니다. 위에서 고르거나, 로어 탭의 항목에서 버전을 유지하거나, 모델이 스토리를 읽게 하세요.");
        it(NO_ENTRY_HAS_VERSIONS_IN_THIS_BOOK_YET, "Nessuna voce ha ancora versioni in questo libro. Scegline una qui sopra, tieni versioni da una voce nella scheda Lore, oppure lascia che il modello legga la storia.");

        ja(ON_OTHER_BRANCHES_D, "他の分岐（%d）");
        zh(ON_OTHER_BRANCHES_D, "在其他分支上（%d）");
        fr(ON_OTHER_BRANCHES_D, "Sur d'autres branches (%d)");
        es(ON_OTHER_BRANCHES_D, "En otras ramas (%d)");
        de(ON_OTHER_BRANCHES_D, "Auf anderen Zweigen (%d)");
        ko(ON_OTHER_BRANCHES_D, "다른 분기에 있음 (%d)");
        it(ON_OTHER_BRANCHES_D, "Su altri rami (%d)");

        ja(PART_D, "パート%d");
        zh(PART_D, "第 %d 部分");
        fr(PART_D, "partie %d");
        es(PART_D, "parte %d");
        de(PART_D, "Teil %d");
        ko(PART_D, "파트 %d");
        it(PART_D, "parte %d");

        ja(PROTOCOL_FOR_THE_READING, "読み取り用のプロトコル");
        zh(PROTOCOL_FOR_THE_READING, "阅读所用的协议");
        fr(PROTOCOL_FOR_THE_READING, "Protocole pour la lecture");
        es(PROTOCOL_FOR_THE_READING, "Protocolo para la lectura");
        de(PROTOCOL_FOR_THE_READING, "Protokoll für das Lesen");
        ko(PROTOCOL_FOR_THE_READING, "읽기용 프로토콜");
        it(PROTOCOL_FOR_THE_READING, "Protocollo per la lettura");

        ja(READ_D_OF_D_PARTS, "%d / %d パートを読み取り済み");
        zh(READ_D_OF_D_PARTS, "已读 %d / %d 个部分");
        fr(READ_D_OF_D_PARTS, "%d parties lues sur %d");
        es(READ_D_OF_D_PARTS, "%d de %d partes leídas");
        de(READ_D_OF_D_PARTS, "%d von %d Teilen gelesen");
        ko(READ_D_OF_D_PARTS, "%d / %d 파트 읽음");
        it(READ_D_OF_D_PARTS, "Lette %d parti su %d");

        ja(READ_FROM_THE_START, "最初から読み取る");
        zh(READ_FROM_THE_START, "从头阅读");
        fr(READ_FROM_THE_START, "Lire depuis le début");
        es(READ_FROM_THE_START, "Leer desde el principio");
        de(READ_FROM_THE_START, "Von Anfang an lesen");
        ko(READ_FROM_THE_START, "처음부터 읽기");
        it(READ_FROM_THE_START, "Leggi dall'inizio");

        ja(READ_THE_STORY, "ストーリーを読み取る");
        zh(READ_THE_STORY, "阅读故事");
        fr(READ_THE_STORY, "Lire l'histoire");
        es(READ_THE_STORY, "Leer la historia");
        de(READ_THE_STORY, "Die Geschichte lesen");
        ko(READ_THE_STORY, "스토리 읽기");
        it(READ_THE_STORY, "Leggi la storia");

        ja(SAVE, "保存");
        zh(SAVE, "保存");
        fr(SAVE, "Enregistrer");
        es(SAVE, "Guardar");
        de(SAVE, "Speichern");
        ko(SAVE, "저장");
        it(SAVE, "Salva");

        ja(SETTINGS, "設定");
        zh(SETTINGS, "设置");
        fr(SETTINGS, "Paramètres");
        es(SETTINGS, "Ajustes");
        de(SETTINGS, "Einstellungen");
        ko(SETTINGS, "설정");
        it(SETTINGS, "Impostazioni");

        ja(SHOW, "表示");
        zh(SHOW, "显示");
        fr(SHOW, "Afficher");
        es(SHOW, "Mostrar");
        de(SHOW, "Anzeigen");
        ko(SHOW, "보기");
        it(SHOW, "Mostra");

        ja(STOP, "停止");
        zh(STOP, "停止");
        fr(STOP, "Arrêter");
        es(STOP, "Detener");
        de(STOP, "Stopp");
        ko(STOP, "중지");
        it(STOP, "Ferma");

        ja(STOP_KEEPING_VERSIONS, "バージョンの保持をやめる");
        zh(STOP_KEEPING_VERSIONS, "停止保留版本");
        fr(STOP_KEEPING_VERSIONS, "Ne plus garder de versions");
        es(STOP_KEEPING_VERSIONS, "Dejar de guardar versiones");
        de(STOP_KEEPING_VERSIONS, "Keine Versionen mehr führen");
        ko(STOP_KEEPING_VERSIONS, "버전 유지 중지");
        it(STOP_KEEPING_VERSIONS, "Smetti di tenere versioni");

        ja(STOP_KEEPING_VERSIONS_OF_S, "%s のバージョンの保持をやめますか？バージョンは削除され（ログから戻せます）、ターンはエントリー本来のテキストを使います。");
        zh(STOP_KEEPING_VERSIONS_OF_S, "停止保留 %s 的版本？其版本将被删除（可通过日志恢复），之后的回合使用条目原文。");
        fr(STOP_KEEPING_VERSIONS_OF_S, "Ne plus garder de versions de %s ? Ses versions sont supprimées (le journal peut les rétablir) et les tours utilisent le texte propre de l'entrée.");
        es(STOP_KEEPING_VERSIONS_OF_S, "¿Dejar de guardar versiones de %s? Sus versiones se eliminan (el registro puede recuperarlas) y los turnos usan el texto propio de la entrada.");
        de(STOP_KEEPING_VERSIONS_OF_S, "Keine Versionen von %s mehr führen? Seine Versionen werden gelöscht (das Protokoll kann sie zurückholen), und die Züge verwenden den eigenen Text des Eintrags.");
        ko(STOP_KEEPING_VERSIONS_OF_S, "%s의 버전 유지를 중지할까요? 버전은 삭제되며(로그에서 되돌릴 수 있음) 턴은 항목의 원래 텍스트를 사용합니다.");
        it(STOP_KEEPING_VERSIONS_OF_S, "Smettere di tenere versioni di %s? Le sue versioni vengono eliminate (il registro può ripristinarle) e i turni usano il testo proprio della voce.");

        ja(S_D_VERSIONS, "%s：%d 個のバージョン");
        zh(S_D_VERSIONS, "%s：%d 个版本");
        fr(S_D_VERSIONS, "%s : %d versions");
        es(S_D_VERSIONS, "%s: %d versiones");
        de(S_D_VERSIONS, "%s: %d Versionen");
        ko(S_D_VERSIONS, "%s: 버전 %d개");
        it(S_D_VERSIONS, "%s: %d versioni");

        ja(S_ENTRY_THIS_VERSION, "%s：エントリー → このバージョン");
        zh(S_ENTRY_THIS_VERSION, "%s：条目 → 此版本");
        fr(S_ENTRY_THIS_VERSION, "%s : l'entrée → cette version");
        es(S_ENTRY_THIS_VERSION, "%s: la entrada → esta versión");
        de(S_ENTRY_THIS_VERSION, "%s: der Eintrag → diese Version");
        ko(S_ENTRY_THIS_VERSION, "%s: 항목 → 이 버전");
        it(S_ENTRY_THIS_VERSION, "%s: la voce → questa versione");

        ja(S_PREVIOUS_THIS_VERSION, "%s：前のバージョン → このバージョン");
        zh(S_PREVIOUS_THIS_VERSION, "%s：上一版本 → 此版本");
        fr(S_PREVIOUS_THIS_VERSION, "%s : la version précédente → cette version");
        es(S_PREVIOUS_THIS_VERSION, "%s: la versión anterior → esta versión");
        de(S_PREVIOUS_THIS_VERSION, "%s: die vorige Version → diese Version");
        ko(S_PREVIOUS_THIS_VERSION, "%s: 이전 버전 → 이 버전");
        it(S_PREVIOUS_THIS_VERSION, "%s: la versione precedente → questa versione");

        ja(S_THE_ENTRY_S_OWN_TEXT, "%s：エントリー本来のテキスト");
        zh(S_THE_ENTRY_S_OWN_TEXT, "%s：条目原文");
        fr(S_THE_ENTRY_S_OWN_TEXT, "%s : le texte propre de l'entrée");
        es(S_THE_ENTRY_S_OWN_TEXT, "%s: el texto propio de la entrada");
        de(S_THE_ENTRY_S_OWN_TEXT, "%s: der eigene Text des Eintrags");
        ko(S_THE_ENTRY_S_OWN_TEXT, "%s: 항목의 원래 텍스트");
        it(S_THE_ENTRY_S_OWN_TEXT, "%s: il testo proprio della voce");

        ja(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK, "この変更は元に戻せません。その後テキストが変更されたか、エントリーが削除されています");
        zh(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK, "此更改无法撤回：文本此后已被修改，或条目已不存在");
        fr(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK, "La modification ne peut pas être annulée : le texte a changé depuis, ou l'entrée n'existe plus");
        es(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK, "El cambio no se puede deshacer: el texto cambió desde entonces o la entrada ya no existe");
        de(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK, "Die Änderung lässt sich nicht zurücknehmen: der Text wurde seitdem geändert oder der Eintrag ist weg");
        ko(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK, "변경을 되돌릴 수 없습니다. 그 뒤 텍스트가 바뀌었거나 항목이 없어졌습니다");
        it(THE_CHANGE_CAN_NOT_BE_TAKEN_BACK, "La modifica non può essere annullata: il testo è cambiato nel frattempo oppure la voce non esiste più");

        ja(THE_CHECKED_TEXTS_BECOME_VERSIONS, "チェックしたテキストは、ストーリーが変えたパート以降のこの本のエントリーのバージョンになります。エントリー自体は変わりません。");
        zh(THE_CHECKED_TEXTS_BECOME_VERSIONS, "勾选的文本将成为本书中这些条目的版本，自故事改变它们的那一部分起生效。条目本身保持不变。");
        fr(THE_CHECKED_TEXTS_BECOME_VERSIONS, "Les textes cochés deviennent des versions des entrées dans ce livre, à partir de la partie où l'histoire les a changées. Les entrées elles-mêmes restent telles quelles.");
        es(THE_CHECKED_TEXTS_BECOME_VERSIONS, "Los textos marcados pasan a ser versiones de las entradas en este libro, desde la parte en que la historia las cambió. Las entradas mismas no cambian.");
        de(THE_CHECKED_TEXTS_BECOME_VERSIONS, "Die angehakten Texte werden Versionen der Einträge in diesem Buch, ab dem Teil, in dem die Geschichte sie geändert hat. Die Einträge selbst bleiben, wie sie sind.");
        ko(THE_CHECKED_TEXTS_BECOME_VERSIONS, "체크한 텍스트는 스토리가 바꾼 파트부터 이 책에서 항목의 버전이 됩니다. 항목 자체는 그대로입니다.");
        it(THE_CHECKED_TEXTS_BECOME_VERSIONS, "I testi selezionati diventano versioni delle voci in questo libro, dalla parte in cui la storia le ha cambiate. Le voci stesse restano come sono.");

        ja(THE_ENTRY_IS_GONE, "エントリーは存在しません");
        zh(THE_ENTRY_IS_GONE, "条目已不存在");
        fr(THE_ENTRY_IS_GONE, "L'entrée n'existe plus");
        es(THE_ENTRY_IS_GONE, "La entrada ya no existe");
        de(THE_ENTRY_IS_GONE, "Der Eintrag ist weg");
        ko(THE_ENTRY_IS_GONE, "항목이 없습니다");
        it(THE_ENTRY_IS_GONE, "La voce non esiste più");

        ja(THE_ENTRY_S_OWN_TEXT, "エントリー本来のテキスト");
        zh(THE_ENTRY_S_OWN_TEXT, "条目原文");
        fr(THE_ENTRY_S_OWN_TEXT, "Le texte propre de l'entrée");
        es(THE_ENTRY_S_OWN_TEXT, "El texto propio de la entrada");
        de(THE_ENTRY_S_OWN_TEXT, "Der eigene Text des Eintrags");
        ko(THE_ENTRY_S_OWN_TEXT, "항목의 원래 텍스트");
        it(THE_ENTRY_S_OWN_TEXT, "Il testo proprio della voce");

        ja(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH, "最後に読んだパートはこの分岐にありません。次の読み取りは最初のパートから始まります");
        zh(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH, "最后读过的部分不在此分支上：下次阅读将从第一部分开始");
        fr(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH, "La dernière partie lue n'est pas sur cette branche : la prochaine lecture commence à la première partie");
        es(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH, "La última parte leída no está en esta rama: la próxima lectura empieza en la primera parte");
        de(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH, "Der zuletzt gelesene Teil ist nicht auf diesem Zweig: das nächste Lesen beginnt beim ersten Teil");
        ko(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH, "마지막으로 읽은 파트가 이 분기에 없습니다. 다음 읽기는 첫 파트부터 시작합니다");
        it(THE_LAST_READ_PART_IS_NOT_ON_THIS_BRANCH, "L'ultima parte letta non è su questo ramo: la prossima lettura parte dalla prima parte");

        ja(THE_MODEL_OF_THE_BOOK, "本のモデル");
        zh(THE_MODEL_OF_THE_BOOK, "本书的模型");
        fr(THE_MODEL_OF_THE_BOOK, "Le modèle du livre");
        es(THE_MODEL_OF_THE_BOOK, "El modelo del libro");
        de(THE_MODEL_OF_THE_BOOK, "Das Modell des Buchs");
        ko(THE_MODEL_OF_THE_BOOK, "책의 모델");
        it(THE_MODEL_OF_THE_BOOK, "Il modello del libro");

        ja(THE_MODEL_READS_PARTS_D_TO_D, "モデルがパート%d〜%d を読み取っています…");
        zh(THE_MODEL_READS_PARTS_D_TO_D, "模型正在阅读第 %d 至 %d 部分…");
        fr(THE_MODEL_READS_PARTS_D_TO_D, "Le modèle lit les parties %d à %d…");
        es(THE_MODEL_READS_PARTS_D_TO_D, "El modelo lee las partes %d a %d…");
        de(THE_MODEL_READS_PARTS_D_TO_D, "Das Modell liest die Teile %d bis %d…");
        ko(THE_MODEL_READS_PARTS_D_TO_D, "모델이 파트 %d~%d를 읽는 중…");
        it(THE_MODEL_READS_PARTS_D_TO_D, "Il modello legge le parti da %d a %d…");

        ja(THE_MODEL_READS_THE_PARTS_NOT_READ_YET, "モデルが未読のパートを読み取り、それらが使ったエントリーの新しいバージョンを提案します");
        zh(THE_MODEL_READS_THE_PARTS_NOT_READ_YET, "模型阅读尚未读过的部分，并为这些部分用到的条目提出新版本");
        fr(THE_MODEL_READS_THE_PARTS_NOT_READ_YET, "Le modèle lit les parties pas encore lues et propose de nouvelles versions des entrées qu'elles ont utilisées");
        es(THE_MODEL_READS_THE_PARTS_NOT_READ_YET, "El modelo lee las partes aún no leídas y propone nuevas versiones de las entradas que usaron");
        de(THE_MODEL_READS_THE_PARTS_NOT_READ_YET, "Das Modell liest die noch nicht gelesenen Teile und schlägt neue Versionen der Einträge vor, die sie verwendet haben");
        ko(THE_MODEL_READS_THE_PARTS_NOT_READ_YET, "모델이 아직 읽지 않은 파트를 읽고 그 파트들이 사용한 항목의 새 버전을 제안합니다");
        it(THE_MODEL_READS_THE_PARTS_NOT_READ_YET, "Il modello legge le parti non ancora lette e propone nuove versioni delle voci che hanno usato");

        ja(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART, "次の読み取りはアクティブな分岐の最初のパートから始まります。バージョンは残ります。続けますか？");
        zh(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART, "下次阅读将从当前分支的第一部分开始。版本会保留。继续吗？");
        fr(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART, "La prochaine lecture commence à la première partie de la branche active. Les versions restent. Continuer ?");
        es(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART, "La próxima lectura empieza en la primera parte de la rama activa. Las versiones se conservan. ¿Continuar?");
        de(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART, "Das nächste Lesen beginnt beim ersten Teil des aktiven Zweigs. Die Versionen bleiben. Fortfahren?");
        ko(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART, "다음 읽기는 활성 분기의 첫 파트부터 시작합니다. 버전은 유지됩니다. 계속할까요?");
        it(THE_NEXT_READING_STARTS_AT_THE_FIRST_PART, "La prossima lettura parte dalla prima parte del ramo attivo. Le versioni restano. Continuare?");

        ja(THE_READING_FAILED_S, "読み取りに失敗しました：%s");
        zh(THE_READING_FAILED_S, "阅读失败：%s");
        fr(THE_READING_FAILED_S, "La lecture a échoué : %s");
        es(THE_READING_FAILED_S, "La lectura falló: %s");
        de(THE_READING_FAILED_S, "Das Lesen ist fehlgeschlagen: %s");
        ko(THE_READING_FAILED_S, "읽기에 실패했습니다: %s");
        it(THE_READING_FAILED_S, "La lettura non è riuscita: %s");

        ja(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK, "この本ではストーリーがこのエントリーを変えられます。ターンは本のバージョンを使い、他の本はエントリーをそのまま使います");
        zh(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK, "在本书中故事可以改变此条目：回合使用本书的版本，其他书保持条目原样");
        fr(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK, "L'histoire peut changer cette entrée dans ce livre : les tours utilisent la version du livre, les autres livres gardent l'entrée telle quelle");
        es(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK, "La historia puede cambiar esta entrada en este libro: los turnos usan la versión del libro, los demás libros conservan la entrada tal cual");
        de(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK, "Die Geschichte kann diesen Eintrag in diesem Buch ändern: die Züge verwenden die Version des Buchs, andere Bücher behalten den Eintrag, wie er ist");
        ko(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK, "이 책에서는 스토리가 이 항목을 바꿀 수 있습니다. 턴은 책의 버전을 쓰고, 다른 책은 항목을 그대로 씁니다");
        it(THE_STORY_CAN_CHANGE_THIS_ENTRY_IN_THIS_BOOK, "In questo libro la storia può cambiare questa voce: i turni usano la versione del libro, gli altri libri tengono la voce com'è");

        ja(THE_STORY_CHANGED_NO_ENTRY, "読み取ったパートで変わったエントリーはありません");
        zh(THE_STORY_CHANGED_NO_ENTRY, "读过的部分没有改变任何条目");
        fr(THE_STORY_CHANGED_NO_ENTRY, "Les parties lues ne changent aucune entrée");
        es(THE_STORY_CHANGED_NO_ENTRY, "Las partes leídas no cambian ninguna entrada");
        de(THE_STORY_CHANGED_NO_ENTRY, "Die gelesenen Teile ändern keinen Eintrag");
        ko(THE_STORY_CHANGED_NO_ENTRY, "읽은 파트로 바뀐 항목이 없습니다");
        it(THE_STORY_CHANGED_NO_ENTRY, "Le parti lette non cambiano nessuna voce");

        ja(THE_TEXTS_ARE_THE_SAME, "テキストは同じです");
        zh(THE_TEXTS_ARE_THE_SAME, "文本相同");
        fr(THE_TEXTS_ARE_THE_SAME, "Les textes sont identiques");
        es(THE_TEXTS_ARE_THE_SAME, "Los textos son iguales");
        de(THE_TEXTS_ARE_THE_SAME, "Die Texte sind gleich");
        ko(THE_TEXTS_ARE_THE_SAME, "텍스트가 같습니다");
        it(THE_TEXTS_ARE_THE_SAME, "I testi sono uguali");

        ja(THE_TURNS_USE_THIS_VERSION_NOW, "現在ターンはこのバージョンを使います");
        zh(THE_TURNS_USE_THIS_VERSION_NOW, "当前回合使用此版本");
        fr(THE_TURNS_USE_THIS_VERSION_NOW, "Les tours utilisent maintenant cette version");
        es(THE_TURNS_USE_THIS_VERSION_NOW, "Los turnos usan ahora esta versión");
        de(THE_TURNS_USE_THIS_VERSION_NOW, "Die Züge verwenden jetzt diese Version");
        ko(THE_TURNS_USE_THIS_VERSION_NOW, "지금 턴은 이 버전을 사용합니다");
        it(THE_TURNS_USE_THIS_VERSION_NOW, "Ora i turni usano questa versione");

        ja(THIS_BOOK_HAS_ITS_OWN_VERSION, "この本にはこのエントリーの独自バージョンがあります。下のテキストはアクティブな分岐の終わりの時点のもので、編集はエントリーではなくそれを変えます");
        zh(THIS_BOOK_HAS_ITS_OWN_VERSION, "本书有此条目的自己的版本：下方文本是当前分支末尾时的版本，编辑修改的是它而不是条目");
        fr(THIS_BOOK_HAS_ITS_OWN_VERSION, "Ce livre a sa propre version de l'entrée : le texte ci-dessous est celui de la fin de la branche active, et les modifications le changent, pas l'entrée");
        es(THIS_BOOK_HAS_ITS_OWN_VERSION, "Este libro tiene su propia versión de la entrada: el texto de abajo es el del final de la rama activa, y las ediciones lo cambian a él, no a la entrada");
        de(THIS_BOOK_HAS_ITS_OWN_VERSION, "Dieses Buch hat eine eigene Version des Eintrags: der Text unten ist der am Ende des aktiven Zweigs, und Änderungen betreffen ihn, nicht den Eintrag");
        ko(THIS_BOOK_HAS_ITS_OWN_VERSION, "이 책에는 이 항목의 고유 버전이 있습니다. 아래 텍스트는 활성 분기 끝 시점의 것이며, 편집하면 항목이 아니라 이 버전이 바뀝니다");
        it(THIS_BOOK_HAS_ITS_OWN_VERSION, "Questo libro ha una propria versione della voce: il testo qui sotto è quello alla fine del ramo attivo, e le modifiche cambiano questo, non la voce");

        ja(VERSION_DELETED, "バージョン削除");
        zh(VERSION_DELETED, "版本已删除");
        fr(VERSION_DELETED, "version supprimée");
        es(VERSION_DELETED, "versión eliminada");
        de(VERSION_DELETED, "Version gelöscht");
        ko(VERSION_DELETED, "버전 삭제됨");
        it(VERSION_DELETED, "versione eliminata");

        ja(VERSION_EDITED, "バージョン編集");
        zh(VERSION_EDITED, "版本已编辑");
        fr(VERSION_EDITED, "version modifiée");
        es(VERSION_EDITED, "versión editada");
        de(VERSION_EDITED, "Version bearbeitet");
        ko(VERSION_EDITED, "버전 편집됨");
        it(VERSION_EDITED, "versione modificata");

        ja(WRITE_INTO_THE_ENTRY, "エントリーに書き込む");
        zh(WRITE_INTO_THE_ENTRY, "写入条目");
        fr(WRITE_INTO_THE_ENTRY, "Écrire dans l'entrée");
        es(WRITE_INTO_THE_ENTRY, "Escribir en la entrada");
        de(WRITE_INTO_THE_ENTRY, "In den Eintrag schreiben");
        ko(WRITE_INTO_THE_ENTRY, "항목에 쓰기");
        it(WRITE_INTO_THE_ENTRY, "Scrivi nella voce");

        ja(WRITE_THIS_VERSION_INTO_S, "このバージョンを %s に書き込みますか？エントリーを使うすべての本にこのテキストが入り、この本はもうバージョンを保持しません（ログから戻せます）。");
        zh(WRITE_THIS_VERSION_INTO_S, "将此版本写入 %s？所有使用该条目的书都会得到此文本，本书将不再保留其版本（可通过日志撤回）。");
        fr(WRITE_THIS_VERSION_INTO_S, "Écrire cette version dans %s ? Tous les livres qui utilisent l'entrée reçoivent le texte, et ce livre n'en garde plus de versions (le journal peut l'annuler).");
        es(WRITE_THIS_VERSION_INTO_S, "¿Escribir esta versión en %s? Todos los libros que usan la entrada reciben el texto, y este libro deja de guardar versiones (el registro puede deshacerlo).");
        de(WRITE_THIS_VERSION_INTO_S, "Diese Version in %s schreiben? Jedes Buch, das den Eintrag verwendet, erhält den Text, und dieses Buch führt keine Versionen mehr davon (das Protokoll kann es zurücknehmen).");
        ko(WRITE_THIS_VERSION_INTO_S, "이 버전을 %s에 쓸까요? 이 항목을 쓰는 모든 책이 이 텍스트를 받으며, 이 책은 더 이상 버전을 유지하지 않습니다(로그에서 되돌릴 수 있음).");
        it(WRITE_THIS_VERSION_INTO_S, "Scrivere questa versione in %s? Ogni libro che usa la voce riceve il testo, e questo libro non ne tiene più versioni (il registro può annullarlo).");

        ja(WRITE_THIS_VERSION_INTO_S_HISTORY, "このバージョンを %s に書き込みますか？エントリーを使うすべての本にこのテキストが入り、この本はもうバージョンを保持しません。以前のテキストはエントリーの履歴（Lorebook VCS）に残ります。");
        zh(WRITE_THIS_VERSION_INTO_S_HISTORY, "将此版本写入 %s？所有使用该条目的书都会得到此文本，本书将不再保留其版本。条目的历史（Lorebook VCS）会保留之前的文本。");
        fr(WRITE_THIS_VERSION_INTO_S_HISTORY, "Écrire cette version dans %s ? Tous les livres qui utilisent l'entrée reçoivent le texte, et ce livre n'en garde plus de versions. L'historique de l'entrée (Lorebook VCS) garde le texte d'avant.");
        es(WRITE_THIS_VERSION_INTO_S_HISTORY, "¿Escribir esta versión en %s? Todos los libros que usan la entrada reciben el texto, y este libro deja de guardar versiones. El historial de la entrada (Lorebook VCS) conserva el texto anterior.");
        de(WRITE_THIS_VERSION_INTO_S_HISTORY, "Diese Version in %s schreiben? Jedes Buch, das den Eintrag verwendet, erhält den Text, und dieses Buch führt keine Versionen mehr davon. Die Historie des Eintrags (Lorebook VCS) behält den Text davor.");
        ko(WRITE_THIS_VERSION_INTO_S_HISTORY, "이 버전을 %s에 쓸까요? 이 항목을 쓰는 모든 책이 이 텍스트를 받으며, 이 책은 더 이상 버전을 유지하지 않습니다. 이전 텍스트는 항목의 이력(Lorebook VCS)에 남습니다.");
        it(WRITE_THIS_VERSION_INTO_S_HISTORY, "Scrivere questa versione in %s? Ogni libro che usa la voce riceve il testo, e questo libro non ne tiene più versioni. La cronologia della voce (Lorebook VCS) conserva il testo precedente.");

        ja(WRITTEN_INTO_THE_ENTRY, "エントリーに書き込み");
        zh(WRITTEN_INTO_THE_ENTRY, "已写入条目");
        fr(WRITTEN_INTO_THE_ENTRY, "écrite dans l'entrée");
        es(WRITTEN_INTO_THE_ENTRY, "escrita en la entrada");
        de(WRITTEN_INTO_THE_ENTRY, "in den Eintrag geschrieben");
        ko(WRITTEN_INTO_THE_ENTRY, "항목에 씀");
        it(WRITTEN_INTO_THE_ENTRY, "scritta nella voce");

        ja(YOU_EDIT_THE_ENTRY_ITSELF, "エントリー自体を編集しています。これを使うすべての本に変更が反映されます");
        zh(YOU_EDIT_THE_ENTRY_ITSELF, "您正在编辑条目本身：所有使用它的书都会得到此更改");
        fr(YOU_EDIT_THE_ENTRY_ITSELF, "Vous modifiez l'entrée elle-même : tous les livres qui l'utilisent reçoivent la modification");
        es(YOU_EDIT_THE_ENTRY_ITSELF, "Está editando la entrada misma: todos los libros que la usan reciben el cambio");
        de(YOU_EDIT_THE_ENTRY_ITSELF, "Sie bearbeiten den Eintrag selbst: jedes Buch, das ihn verwendet, erhält die Änderung");
        ko(YOU_EDIT_THE_ENTRY_ITSELF, "항목 자체를 편집하고 있습니다. 이 항목을 쓰는 모든 책에 변경이 반영됩니다");
        it(YOU_EDIT_THE_ENTRY_ITSELF, "Stai modificando la voce stessa: ogni libro che la usa riceve la modifica");
    }
}
