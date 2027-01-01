package com.github.enerccio.marginalia.extensions.reviewer;

import com.github.enerccio.llm.commons.extensions.PluginLocalizationBundle;

/**
 * Texts of the Reviewer in the languages besides English; the English text is the key.
 */
public class ReviewerLocalization extends PluginLocalizationBundle {

    public static final ReviewerLocalization T = new ReviewerLocalization();

    public static final String REVIEW = "Review";
    public static final String VIEW_GENERATE_REVIEW = "View / Generate Review";
    public static final String REVIEW_ADVANCED_OPTIONS = "Review: Advanced Options";
    public static final String ADVANCED_OPTIONS = "Advanced Options";
    public static final String DELETE_REVIEW = "Delete Review";
    public static final String REVIEWER_SETTINGS = "Reviewer Settings";
    public static final String REVIEWER_PROFILE_DEFAULT_SELECTED = "Reviewer Profile (Default: selected in settings)";
    public static final String MESSAGE_REVIEW = "Message Review";
    public static final String STOP_GENERATING = "Stop generating";
    public static final String THINKING_PROCESS = "Thinking Process";
    public static final String CLOSE = "Close";
    public static final String GENERATING_REVIEW_PLEASE_WAIT = "Generating review, please wait...";
    public static final String ERROR_GENERATING_REVIEW = "Error generating review: %s";
    public static final String FAILED_TO_START_INFERENCE = "Failed to start inference: %s";
    public static final String PROFILE = "Profile";
    public static final String NEW = "New";
    public static final String RENAME = "Rename";
    public static final String DELETE = "Delete";
    public static final String REVIEWER_MODEL_DEFAULT_MANUSCRIPT = "Reviewer Model (Default: Manuscript AI)";
    public static final String REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT = "Reviewer Protocol (Default: Manuscript Protocol)";
    public static final String NEW_PROFILE = "New Profile";
    public static final String PROFILE_NAME = "Profile Name";
    public static final String CREATE = "Create";
    public static final String PROFILE_NAME_CANNOT_BE_EMPTY = "Profile name cannot be empty";
    public static final String PROFILE_ALREADY_EXISTS = "Profile already exists";
    public static final String CANCEL = "Cancel";
    public static final String CANNOT_RENAME_PROFILE = "Cannot rename %s profile";
    public static final String RENAME_PROFILE = "Rename Profile";
    public static final String NEW_PROFILE_NAME = "New Profile Name";
    public static final String CANNOT_DELETE_PROFILE = "Cannot delete %s profile";
    public static final String ADVANCED_REVIEW_OPTIONS = "Advanced Review Options";
    public static final String PROMPT_FROM_PROFILE = "Prompt from Profile";
    public static final String PROMPT_OVERRIDE = "Prompt Override";
    public static final String USE_STANDARD_PROMPT_INFO = "Use standard prompt info";
    public static final String INCLUDE_LOREBOOK = "Include Lorebook";
    public static final String WITH_SUMMARIES = "With summaries";
    public static final String SEND_THE_SUMMARIES = "Send the summaries of the story before the part, then the parts after the newest summary, as a generation does, instead of as many of the latest parts as fit";
    public static final String SEND_ORIGINAL_TEXT = "Send original text";
    public static final String SEND_THE_TEXT_AS_STORED = "Send the text of the story as it is stored, with the speech in the translated or constructed language, instead of the English a model reads";
    public static final String TOKEN_LIMIT = "Token Limit";
    public static final String GENERATE = "Generate";
    public static final String TOTAL_TOKENS = "Total tokens: %s";
    public static final String REVIEWER_GENERATE_A_REVIEW = "Reviewer: generate a review";
    public static final String VIEW_GENERATE_THREAD = "View / Generate Thread";
    public static final String THREAD_ADVANCED_OPTIONS = "Thread: Advanced Options";
    public static final String THREAD_OPTIONS = "Thread Options";
    public static final String DELETE_THREADS = "Delete Threads";
    public static final String REVIEW_THREAD = "Review Thread";
    public static final String ADVANCED_THREAD_OPTIONS = "Advanced Thread Options";
    public static final String THE_FORMAT_IS_ADDED = "The format of the answer (JSON of the post and the comments) is added after the prompt";
    public static final String COMMENTS_IN_A_THREAD = "Comments in a new thread";
    public static final String COMMENTS_PER_REQUEST = "Comments per request";
    public static final String GENERATE_MORE_ASKS_FOR = "A new thread is written in requests of this many comments; Generate more asks for one more request";
    public static final String GENERATE_MORE = "Generate more";
    public static final String WRITING_THE_THREAD = "Writing the thread...";
    public static final String WRITING_COMMENTS = "Writing comments: %d of %d";
    public static final String ERROR_GENERATING_THREAD = "Error generating the thread: %s";
    public static final String NEW_COMMENT = "new";
    public static final String REPLY_ACTION = "Reply";
    public static final String AWARD_ACTION = "Award";
    public static final String SHARE_ACTION = "Share";
    public static final String JUST_NOW = "just now";
    public static final String MINUTES_AGO = "%dm ago";
    public static final String HOURS_AGO = "%dh ago";
    public static final String DAYS_AGO = "%dd ago";
    public static final String STORED_PROMPT_HAS_RATED_LORE = "The prompt the part was written from may hold lore this model may not get (its content rating limit is lower than some lorebooks of the book). Turn off \"Use standard prompt info\" in the advanced options: the review then sends only the lore the model may get.";
    public static final String SYSTEM_PROMPT_TEMPLATE = "System prompt";
    public static final String SUMMARIES_TEMPLATE = "Summaries (user message)";
    public static final String STORY_TEMPLATE = "Story (user message)";
    public static final String REVIEW_REQUEST_TEMPLATE = "Review request (last user message)";
    public static final String THREAD_REQUEST_TEMPLATE = "Thread request (last user message)";
    public static final String NOT_SENT_WHEN_EMPTY = "A message whose template gives no text is not sent";
    public static final String LORE_MAY_SPOIL = "Send the lore of the part ({{lore}}). Lore can hold secrets a reader of the story does not know yet";
    public static final String SEND_THE_PROMPT_OF_THE_PART = "Send the prompt the part was written from and the request after it, instead of the summaries and story messages of the profile. A server can reuse what it has cached, but the model also reads the instructions for writing the story";
    public static final String VARIABLES_OF_THE_REVIEW = "Variables of the review";
    public static final String THE_PART_UNDER_REVIEW = "The part under review";
    public static final String THE_EARLIER_PARTS = "The parts before it, as many of the latest as fit";
    public static final String THE_SUMMARIES_BEFORE_THE_PART = "The summaries of the earlier story, empty when they are not sent";
    public static final String THE_LORE_OF_THE_PART = "The lore of the part, empty when it is not sent";

    @Override
    protected void loadKeys() {
        ja(REVIEW, "レビュー");
        zh(REVIEW, "评论");
        fr(REVIEW, "Critique");
        es(REVIEW, "Revisión");
        de(REVIEW, "Rezension");
        ko(REVIEW, "검토");
        it(REVIEW, "Rivedi");

        ja(VIEW_GENERATE_REVIEW, "レビューの表示 / 生成");
        zh(VIEW_GENERATE_REVIEW, "查看 / 生成评论");
        fr(VIEW_GENERATE_REVIEW, "Voir / générer la critique");
        es(VIEW_GENERATE_REVIEW, "Ver / generar revisión");
        de(VIEW_GENERATE_REVIEW, "Rezension anzeigen / generieren");
        ko(VIEW_GENERATE_REVIEW, "리뷰 보기 / 생성");
        it(VIEW_GENERATE_REVIEW, "Visualizza / genera la recensione");

        ja(REVIEW_ADVANCED_OPTIONS, "レビュー: 詳細オプション");
        zh(REVIEW_ADVANCED_OPTIONS, "评论：高级选项");
        fr(REVIEW_ADVANCED_OPTIONS, "Critique : options avancées");
        es(REVIEW_ADVANCED_OPTIONS, "Revisión: opciones avanzadas");
        de(REVIEW_ADVANCED_OPTIONS, "Rezension: Erweiterte Optionen");
        ko(REVIEW_ADVANCED_OPTIONS, "리뷰: 고급 옵션");
        it(REVIEW_ADVANCED_OPTIONS, "Recensione: opzioni avanzate");

        ja(ADVANCED_OPTIONS, "詳細オプション");
        zh(ADVANCED_OPTIONS, "高级选项");
        fr(ADVANCED_OPTIONS, "Options avancées");
        es(ADVANCED_OPTIONS, "Opciones avanzadas");
        de(ADVANCED_OPTIONS, "Erweiterte Optionen");
        ko(ADVANCED_OPTIONS, "고급 옵션");
        it(ADVANCED_OPTIONS, "Opzioni avanzate");

        ja(DELETE_REVIEW, "レビューを削除");
        zh(DELETE_REVIEW, "删除评论");
        fr(DELETE_REVIEW, "Supprimer la critique");
        es(DELETE_REVIEW, "Eliminar revisión");
        de(DELETE_REVIEW, "Rezension löschen");
        ko(DELETE_REVIEW, "리뷰 삭제");
        it(DELETE_REVIEW, "Elimina la recensione");

        ja(REVIEWER_SETTINGS, "レビュアー設定");
        zh(REVIEWER_SETTINGS, "评论者设置");
        fr(REVIEWER_SETTINGS, "Paramètres du critique");
        es(REVIEWER_SETTINGS, "Ajustes del revisor");
        de(REVIEWER_SETTINGS, "Einstellungen des Rezensenten");
        ko(REVIEWER_SETTINGS, "리뷰어 설정");
        it(REVIEWER_SETTINGS, "Impostazioni del recensore");

        ja(REVIEWER_PROFILE_DEFAULT_SELECTED, "レビュアープロファイル（デフォルト: 設定で選択したもの）");
        zh(REVIEWER_PROFILE_DEFAULT_SELECTED, "评论者配置文件（默认：在设置中选择的）");
        fr(REVIEWER_PROFILE_DEFAULT_SELECTED, "Profil du critique (par défaut : celui choisi dans les paramètres)");
        es(REVIEWER_PROFILE_DEFAULT_SELECTED, "Perfil del revisor (predeterminado: el seleccionado en los ajustes)");
        de(REVIEWER_PROFILE_DEFAULT_SELECTED, "Rezensentenprofil (Standard: in den Einstellungen gewählt)");
        ko(REVIEWER_PROFILE_DEFAULT_SELECTED, "리뷰어 프로필 (기본값: 설정에서 선택됨)");
        it(REVIEWER_PROFILE_DEFAULT_SELECTED, "Profilo del recensore (predefinito: selezionato nelle impostazioni)");

        ja(MESSAGE_REVIEW, "メッセージのレビュー");
        zh(MESSAGE_REVIEW, "消息评论");
        fr(MESSAGE_REVIEW, "Critique du message");
        es(MESSAGE_REVIEW, "Revisión del mensaje");
        de(MESSAGE_REVIEW, "Rezension der Nachricht");
        ko(MESSAGE_REVIEW, "메시지 리뷰");
        it(MESSAGE_REVIEW, "Recensione del messaggio");

        ja(STOP_GENERATING, "生成を停止");
        zh(STOP_GENERATING, "停止生成");
        fr(STOP_GENERATING, "Arrêter la génération");
        es(STOP_GENERATING, "Detener la generación");
        de(STOP_GENERATING, "Generierung stoppen");
        ko(STOP_GENERATING, "생성 중지");
        it(STOP_GENERATING, "Interrompi la generazione");

        ja(THINKING_PROCESS, "思考プロセス");
        zh(THINKING_PROCESS, "思考过程");
        fr(THINKING_PROCESS, "Réflexion");
        es(THINKING_PROCESS, "Proceso de razonamiento");
        de(THINKING_PROCESS, "Denkprozess");
        ko(THINKING_PROCESS, "추론 과정");
        it(THINKING_PROCESS, "Processo di ragionamento");

        ja(CLOSE, "閉じる");
        zh(CLOSE, "关闭");
        fr(CLOSE, "Fermer");
        es(CLOSE, "Cerrar");
        de(CLOSE, "Schließen");
        ko(CLOSE, "닫기");
        it(CLOSE, "Chiudi");

        ja(GENERATING_REVIEW_PLEASE_WAIT, "レビューを生成中です。お待ちください...");
        zh(GENERATING_REVIEW_PLEASE_WAIT, "正在生成评论，请稍候……");
        fr(GENERATING_REVIEW_PLEASE_WAIT, "Génération de la critique, veuillez patienter...");
        es(GENERATING_REVIEW_PLEASE_WAIT, "Generando la revisión, espera un momento...");
        de(GENERATING_REVIEW_PLEASE_WAIT, "Die Rezension wird generiert, bitte warten ...");
        ko(GENERATING_REVIEW_PLEASE_WAIT, "리뷰를 생성하는 중입니다. 잠시 기다려 주세요...");
        it(GENERATING_REVIEW_PLEASE_WAIT, "Generazione della recensione, attendi...");

        ja(ERROR_GENERATING_REVIEW, "レビューの生成中にエラーが発生しました: %s");
        zh(ERROR_GENERATING_REVIEW, "生成评论时出错：%s");
        fr(ERROR_GENERATING_REVIEW, "Erreur lors de la génération de la critique : %s");
        es(ERROR_GENERATING_REVIEW, "Error al generar la revisión: %s");
        de(ERROR_GENERATING_REVIEW, "Fehler beim Generieren der Rezension: %s");
        ko(ERROR_GENERATING_REVIEW, "리뷰 생성 오류: %s");
        it(ERROR_GENERATING_REVIEW, "Errore nella generazione della recensione: %s");

        ja(FAILED_TO_START_INFERENCE, "推論を開始できませんでした: %s");
        zh(FAILED_TO_START_INFERENCE, "无法启动推理：%s");
        fr(FAILED_TO_START_INFERENCE, "Échec du lancement de l'inférence : %s");
        es(FAILED_TO_START_INFERENCE, "No se pudo iniciar la inferencia: %s");
        de(FAILED_TO_START_INFERENCE, "Die Inferenz konnte nicht gestartet werden: %s");
        ko(FAILED_TO_START_INFERENCE, "추론을 시작하지 못했습니다: %s");
        it(FAILED_TO_START_INFERENCE, "Impossibile avviare l'inferenza: %s");

        ja(PROFILE, "プロファイル");
        zh(PROFILE, "配置文件");
        fr(PROFILE, "Profil");
        es(PROFILE, "Perfil");
        de(PROFILE, "Profil");
        ko(PROFILE, "프로필");
        it(PROFILE, "Profilo");

        ja(NEW, "新規");
        zh(NEW, "新建");
        fr(NEW, "Nouveau");
        es(NEW, "Nuevo");
        de(NEW, "Neu");
        ko(NEW, "새로 만들기");
        it(NEW, "Nuovo");

        ja(RENAME, "名前を変更");
        zh(RENAME, "重命名");
        fr(RENAME, "Renommer");
        es(RENAME, "Renombrar");
        de(RENAME, "Umbenennen");
        ko(RENAME, "이름 바꾸기");
        it(RENAME, "Rinomina");

        ja(DELETE, "削除");
        zh(DELETE, "删除");
        fr(DELETE, "Supprimer");
        es(DELETE, "Eliminar");
        de(DELETE, "Löschen");
        ko(DELETE, "삭제");
        it(DELETE, "Elimina");

        ja(REVIEWER_MODEL_DEFAULT_MANUSCRIPT, "レビュアーモデル（デフォルト: 原稿のAI）");
        zh(REVIEWER_MODEL_DEFAULT_MANUSCRIPT, "评论者模型（默认：稿件的 AI）");
        fr(REVIEWER_MODEL_DEFAULT_MANUSCRIPT, "Modèle du critique (par défaut : celui du manuscrit)");
        es(REVIEWER_MODEL_DEFAULT_MANUSCRIPT, "Modelo del revisor (predeterminado: la IA del manuscrito)");
        de(REVIEWER_MODEL_DEFAULT_MANUSCRIPT, "Rezensentenmodell (Standard: KI des Manuskripts)");
        ko(REVIEWER_MODEL_DEFAULT_MANUSCRIPT, "리뷰어 모델 (기본값: 원고 AI)");
        it(REVIEWER_MODEL_DEFAULT_MANUSCRIPT, "Modello del recensore (predefinito: IA del manoscritto)");

        ja(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT, "レビュアープロトコル（デフォルト: 原稿のプロトコル）");
        zh(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT, "评论者协议（默认：稿件的协议）");
        fr(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT, "Protocole du critique (par défaut : celui du manuscrit)");
        es(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT, "Protocolo del revisor (predeterminado: el protocolo del manuscrito)");
        de(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT, "Rezensentenprotokoll (Standard: Protokoll des Manuskripts)");
        ko(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT, "리뷰어 프로토콜 (기본값: 원고 프로토콜)");
        it(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT, "Protocollo del recensore (predefinito: protocollo del manoscritto)");

        ja(NEW_PROFILE, "新しいプロファイル");
        zh(NEW_PROFILE, "新建配置文件");
        fr(NEW_PROFILE, "Nouveau profil");
        es(NEW_PROFILE, "Nuevo perfil");
        de(NEW_PROFILE, "Neues Profil");
        ko(NEW_PROFILE, "새 프로필");
        it(NEW_PROFILE, "Nuovo profilo");

        ja(PROFILE_NAME, "プロファイル名");
        zh(PROFILE_NAME, "配置文件名称");
        fr(PROFILE_NAME, "Nom du profil");
        es(PROFILE_NAME, "Nombre del perfil");
        de(PROFILE_NAME, "Profilname");
        ko(PROFILE_NAME, "프로필 이름");
        it(PROFILE_NAME, "Nome del profilo");

        ja(CREATE, "作成");
        zh(CREATE, "创建");
        fr(CREATE, "Créer");
        es(CREATE, "Crear");
        de(CREATE, "Erstellen");
        ko(CREATE, "만들기");
        it(CREATE, "Crea");

        ja(PROFILE_NAME_CANNOT_BE_EMPTY, "プロファイル名は空にできません");
        zh(PROFILE_NAME_CANNOT_BE_EMPTY, "配置文件名称不能为空");
        fr(PROFILE_NAME_CANNOT_BE_EMPTY, "Le nom du profil ne peut pas être vide");
        es(PROFILE_NAME_CANNOT_BE_EMPTY, "El nombre del perfil no puede estar vacío");
        de(PROFILE_NAME_CANNOT_BE_EMPTY, "Der Profilname darf nicht leer sein");
        ko(PROFILE_NAME_CANNOT_BE_EMPTY, "프로필 이름은 비워 둘 수 없습니다");
        it(PROFILE_NAME_CANNOT_BE_EMPTY, "Il nome del profilo non può essere vuoto");

        ja(PROFILE_ALREADY_EXISTS, "プロファイルは既に存在します");
        zh(PROFILE_ALREADY_EXISTS, "配置文件已存在");
        fr(PROFILE_ALREADY_EXISTS, "Le profil existe déjà");
        es(PROFILE_ALREADY_EXISTS, "El perfil ya existe");
        de(PROFILE_ALREADY_EXISTS, "Das Profil existiert bereits");
        ko(PROFILE_ALREADY_EXISTS, "프로필이 이미 있습니다");
        it(PROFILE_ALREADY_EXISTS, "Il profilo esiste già");

        ja(CANCEL, "キャンセル");
        zh(CANCEL, "取消");
        fr(CANCEL, "Annuler");
        es(CANCEL, "Cancelar");
        de(CANCEL, "Abbrechen");
        ko(CANCEL, "취소");
        it(CANCEL, "Annulla");

        ja(CANNOT_RENAME_PROFILE, "%s プロファイルの名前は変更できません");
        zh(CANNOT_RENAME_PROFILE, "无法重命名 %s 配置文件");
        fr(CANNOT_RENAME_PROFILE, "Impossible de renommer le profil %s");
        es(CANNOT_RENAME_PROFILE, "No se puede renombrar el perfil %s");
        de(CANNOT_RENAME_PROFILE, "Das Profil %s kann nicht umbenannt werden");
        ko(CANNOT_RENAME_PROFILE, "%s 프로필의 이름을 바꿀 수 없습니다");
        it(CANNOT_RENAME_PROFILE, "Impossibile rinominare il profilo %s");

        ja(RENAME_PROFILE, "プロファイル名を変更");
        zh(RENAME_PROFILE, "重命名配置文件");
        fr(RENAME_PROFILE, "Renommer le profil");
        es(RENAME_PROFILE, "Renombrar perfil");
        de(RENAME_PROFILE, "Profil umbenennen");
        ko(RENAME_PROFILE, "프로필 이름 바꾸기");
        it(RENAME_PROFILE, "Rinomina il profilo");

        ja(NEW_PROFILE_NAME, "新しいプロファイル名");
        zh(NEW_PROFILE_NAME, "新配置文件名称");
        fr(NEW_PROFILE_NAME, "Nouveau nom du profil");
        es(NEW_PROFILE_NAME, "Nombre nuevo del perfil");
        de(NEW_PROFILE_NAME, "Neuer Profilname");
        ko(NEW_PROFILE_NAME, "새 프로필 이름");
        it(NEW_PROFILE_NAME, "Nuovo nome del profilo");

        ja(CANNOT_DELETE_PROFILE, "%s プロファイルは削除できません");
        zh(CANNOT_DELETE_PROFILE, "无法删除 %s 配置文件");
        fr(CANNOT_DELETE_PROFILE, "Impossible de supprimer le profil %s");
        es(CANNOT_DELETE_PROFILE, "No se puede eliminar el perfil %s");
        de(CANNOT_DELETE_PROFILE, "Das Profil %s kann nicht gelöscht werden");
        ko(CANNOT_DELETE_PROFILE, "%s 프로필을 삭제할 수 없습니다");
        it(CANNOT_DELETE_PROFILE, "Impossibile eliminare il profilo %s");

        ja(ADVANCED_REVIEW_OPTIONS, "レビューの詳細オプション");
        zh(ADVANCED_REVIEW_OPTIONS, "高级评论选项");
        fr(ADVANCED_REVIEW_OPTIONS, "Options avancées de critique");
        es(ADVANCED_REVIEW_OPTIONS, "Opciones avanzadas de la revisión");
        de(ADVANCED_REVIEW_OPTIONS, "Erweiterte Rezensionsoptionen");
        ko(ADVANCED_REVIEW_OPTIONS, "고급 리뷰 옵션");
        it(ADVANCED_REVIEW_OPTIONS, "Opzioni avanzate di recensione");

        ja(PROMPT_FROM_PROFILE, "プロファイルからのプロンプト");
        zh(PROMPT_FROM_PROFILE, "来自配置文件的提示词");
        fr(PROMPT_FROM_PROFILE, "Prompt du profil");
        es(PROMPT_FROM_PROFILE, "Prompt del perfil");
        de(PROMPT_FROM_PROFILE, "Prompt aus dem Profil");
        ko(PROMPT_FROM_PROFILE, "프로필의 프롬프트");
        it(PROMPT_FROM_PROFILE, "Prompt dal profilo");

        ja(PROMPT_OVERRIDE, "プロンプトの上書き");
        zh(PROMPT_OVERRIDE, "提示词覆盖");
        fr(PROMPT_OVERRIDE, "Prompt de remplacement");
        es(PROMPT_OVERRIDE, "Prompt alternativo");
        de(PROMPT_OVERRIDE, "Prompt überschreiben");
        ko(PROMPT_OVERRIDE, "프롬프트 재정의");
        it(PROMPT_OVERRIDE, "Sostituzione del prompt");

        ja(USE_STANDARD_PROMPT_INFO, "標準のプロンプト情報を使用");
        zh(USE_STANDARD_PROMPT_INFO, "使用标准提示词信息");
        fr(USE_STANDARD_PROMPT_INFO, "Utiliser les informations du prompt standard");
        es(USE_STANDARD_PROMPT_INFO, "Usar la información estándar del prompt");
        de(USE_STANDARD_PROMPT_INFO, "Standard-Promptinfo verwenden");
        ko(USE_STANDARD_PROMPT_INFO, "표준 프롬프트 정보 사용");
        it(USE_STANDARD_PROMPT_INFO, "Usa le informazioni standard del prompt");

        ja(INCLUDE_LOREBOOK, "ロアブックを含める");
        zh(INCLUDE_LOREBOOK, "包含世界书");
        fr(INCLUDE_LOREBOOK, "Inclure le lorebook");
        es(INCLUDE_LOREBOOK, "Incluir el lorebook");
        de(INCLUDE_LOREBOOK, "Lorebook einbeziehen");
        ko(INCLUDE_LOREBOOK, "로어북 포함");
        it(INCLUDE_LOREBOOK, "Includi il lorebook");

        ja(WITH_SUMMARIES, "要約を含める");
        zh(WITH_SUMMARIES, "包含摘要");
        fr(WITH_SUMMARIES, "Avec les résumés");
        es(WITH_SUMMARIES, "Con resúmenes");
        de(WITH_SUMMARIES, "Mit Zusammenfassungen");
        ko(WITH_SUMMARIES, "요약 포함");
        it(WITH_SUMMARIES, "Con i riassunti");

        ja(SEND_THE_SUMMARIES, "生成と同様に、パートより前の物語の要約を送り、その後に最新の要約より後のパートを送ります（収まる限りの最新のパートを送る代わりに）");
        zh(SEND_THE_SUMMARIES, "与生成时一样，先发送该段落之前故事的摘要，再发送最新摘要之后的段落（而不是发送尽可能多的最新段落）");
        fr(SEND_THE_SUMMARIES, "Envoyer les résumés de l'histoire avant la partie, puis les parties après le résumé le plus récent, comme le fait une génération, au lieu d'autant de dernières parties que possible");
        es(SEND_THE_SUMMARIES, "Enviar los resúmenes de la historia anterior a la parte, y después las partes posteriores al resumen más reciente, como hace una generación, en lugar de tantas de las últimas partes como quepan");
        de(SEND_THE_SUMMARIES, "Die Zusammenfassungen der Geschichte vor dem Abschnitt senden, dann die Abschnitte nach der neuesten Zusammenfassung, wie es eine Generierung tut, statt so vieler der letzten Abschnitte, wie hineinpassen");
        ko(SEND_THE_SUMMARIES, "들어가는 만큼의 최신 파트 대신, 생성처럼 파트 앞 이야기의 요약과 가장 새로운 요약 이후의 파트를 전송합니다");
        it(SEND_THE_SUMMARIES, "Invia i riassunti della storia prima della parte, poi le parti dopo il riassunto più recente, come fa una generazione, invece di tante delle ultime parti quante ne entrano");

        ja(SEND_ORIGINAL_TEXT, "原文を送る");
        zh(SEND_ORIGINAL_TEXT, "发送原文");
        fr(SEND_ORIGINAL_TEXT, "Envoyer le texte original");
        es(SEND_ORIGINAL_TEXT, "Enviar el texto original");
        de(SEND_ORIGINAL_TEXT, "Originaltext senden");
        ko(SEND_ORIGINAL_TEXT, "원문 전송");
        it(SEND_ORIGINAL_TEXT, "Invia il testo originale");

        ja(SEND_THE_TEXT_AS_STORED, "モデルが読む英語の代わりに、翻訳後の言語または人工言語の台詞を含む、保存されているままの物語のテキストを送ります");
        zh(SEND_THE_TEXT_AS_STORED, "发送故事的存储原样文本（对白为翻译后的语言或构造语言），而不是模型所读取的英文");
        fr(SEND_THE_TEXT_AS_STORED, "Envoyer le texte de l'histoire tel qu'il est enregistré, avec les répliques dans la langue traduite ou construite, au lieu de l'anglais que lit un modèle");
        es(SEND_THE_TEXT_AS_STORED, "Enviar el texto de la historia tal como está guardado, con los diálogos en el idioma traducido o construido, en lugar del inglés que lee un modelo");
        de(SEND_THE_TEXT_AS_STORED, "Den Text der Geschichte so senden, wie er gespeichert ist, mit der Rede in der übersetzten oder konstruierten Sprache, statt des Englischen, das ein Modell liest");
        ko(SEND_THE_TEXT_AS_STORED, "모델이 읽는 영어 대신, 번역되거나 인공어로 된 대사를 포함해 저장된 그대로의 이야기 텍스트를 전송합니다");
        it(SEND_THE_TEXT_AS_STORED, "Invia il testo della storia così com'è memorizzato, con le battute nella lingua tradotta o inventata, invece dell'inglese che legge un modello");

        ja(TOKEN_LIMIT, "トークン上限");
        zh(TOKEN_LIMIT, "词元上限");
        fr(TOKEN_LIMIT, "Limite de jetons");
        es(TOKEN_LIMIT, "Límite de tokens");
        de(TOKEN_LIMIT, "Token-Limit");
        ko(TOKEN_LIMIT, "토큰 제한");
        it(TOKEN_LIMIT, "Limite di token");

        ja(GENERATE, "生成");
        zh(GENERATE, "生成");
        fr(GENERATE, "Générer");
        es(GENERATE, "Generar");
        de(GENERATE, "Generieren");
        ko(GENERATE, "생성");
        it(GENERATE, "Genera");

        ja(TOTAL_TOKENS, "合計トークン数: %s");
        zh(TOTAL_TOKENS, "总词元数：%s");
        fr(TOTAL_TOKENS, "Total des jetons : %s");
        es(TOTAL_TOKENS, "Total de tokens: %s");
        de(TOTAL_TOKENS, "Tokens insgesamt: %s");
        ko(TOTAL_TOKENS, "전체 토큰: %s");
        it(TOTAL_TOKENS, "Token totali: %s");

        ja(REVIEWER_GENERATE_A_REVIEW, "レビュアー: レビューを生成");
        zh(REVIEWER_GENERATE_A_REVIEW, "审阅器：生成审阅");
        fr(REVIEWER_GENERATE_A_REVIEW, "Critique : générer une critique");
        es(REVIEWER_GENERATE_A_REVIEW, "Revisor: generar una revisión");
        de(REVIEWER_GENERATE_A_REVIEW, "Rezensent: eine Rezension generieren");
        ko(REVIEWER_GENERATE_A_REVIEW, "리뷰어: 리뷰 생성");
        it(REVIEWER_GENERATE_A_REVIEW, "Recensore: genera una recensione");
    

        ja(VIEW_GENERATE_THREAD, "スレッドの表示 / 生成");
        zh(VIEW_GENERATE_THREAD, "查看 / 生成讨论帖");
        fr(VIEW_GENERATE_THREAD, "Voir / générer le fil");
        es(VIEW_GENERATE_THREAD, "Ver / generar hilo");
        de(VIEW_GENERATE_THREAD, "Thread anzeigen / generieren");
        ko(VIEW_GENERATE_THREAD, "스레드 보기 / 생성");
        it(VIEW_GENERATE_THREAD, "Visualizza / genera il thread");

        ja(THREAD_ADVANCED_OPTIONS, "スレッド: 詳細オプション");
        zh(THREAD_ADVANCED_OPTIONS, "讨论帖：高级选项");
        fr(THREAD_ADVANCED_OPTIONS, "Fil : options avancées");
        es(THREAD_ADVANCED_OPTIONS, "Hilo: opciones avanzadas");
        de(THREAD_ADVANCED_OPTIONS, "Thread: Erweiterte Optionen");
        ko(THREAD_ADVANCED_OPTIONS, "스레드: 고급 옵션");
        it(THREAD_ADVANCED_OPTIONS, "Thread: opzioni avanzate");

        ja(THREAD_OPTIONS, "スレッドのオプション");
        zh(THREAD_OPTIONS, "讨论帖选项");
        fr(THREAD_OPTIONS, "Options du fil");
        es(THREAD_OPTIONS, "Opciones del hilo");
        de(THREAD_OPTIONS, "Thread-Optionen");
        ko(THREAD_OPTIONS, "스레드 옵션");
        it(THREAD_OPTIONS, "Opzioni del thread");

        ja(DELETE_THREADS, "スレッドを削除");
        zh(DELETE_THREADS, "删除讨论帖");
        fr(DELETE_THREADS, "Supprimer les fils");
        es(DELETE_THREADS, "Eliminar los hilos");
        de(DELETE_THREADS, "Threads löschen");
        ko(DELETE_THREADS, "스레드 삭제");
        it(DELETE_THREADS, "Elimina i thread");

        ja(REVIEW_THREAD, "レビュースレッド");
        zh(REVIEW_THREAD, "评论讨论帖");
        fr(REVIEW_THREAD, "Fil de critiques");
        es(REVIEW_THREAD, "Hilo de reseñas");
        de(REVIEW_THREAD, "Rezensions-Thread");
        ko(REVIEW_THREAD, "리뷰 스레드");
        it(REVIEW_THREAD, "Thread di recensioni");

        ja(ADVANCED_THREAD_OPTIONS, "スレッドの詳細オプション");
        zh(ADVANCED_THREAD_OPTIONS, "讨论帖高级选项");
        fr(ADVANCED_THREAD_OPTIONS, "Options avancées du fil");
        es(ADVANCED_THREAD_OPTIONS, "Opciones avanzadas del hilo");
        de(ADVANCED_THREAD_OPTIONS, "Erweiterte Thread-Optionen");
        ko(ADVANCED_THREAD_OPTIONS, "스레드 고급 옵션");
        it(ADVANCED_THREAD_OPTIONS, "Opzioni avanzate del thread");

        ja(THE_FORMAT_IS_ADDED, "回答の形式（投稿とコメントのJSON）はプロンプトの後に追加されます");
        zh(THE_FORMAT_IS_ADDED, "回答格式（帖子和评论的 JSON）会附加在提示词之后");
        fr(THE_FORMAT_IS_ADDED, "Le format de la réponse (JSON du message et des commentaires) est ajouté après le prompt");
        es(THE_FORMAT_IS_ADDED, "El formato de la respuesta (JSON de la publicación y los comentarios) se añade después del prompt");
        de(THE_FORMAT_IS_ADDED, "Das Format der Antwort (JSON des Beitrags und der Kommentare) wird nach dem Prompt angefügt");
        ko(THE_FORMAT_IS_ADDED, "답변 형식(게시물과 댓글의 JSON)은 프롬프트 뒤에 추가됩니다");
        it(THE_FORMAT_IS_ADDED, "Il formato della risposta (JSON del post e dei commenti) viene aggiunto dopo il prompt");

        ja(COMMENTS_IN_A_THREAD, "新しいスレッドのコメント数");
        zh(COMMENTS_IN_A_THREAD, "新讨论帖的评论数");
        fr(COMMENTS_IN_A_THREAD, "Commentaires d'un nouveau fil");
        es(COMMENTS_IN_A_THREAD, "Comentarios de un hilo nuevo");
        de(COMMENTS_IN_A_THREAD, "Kommentare eines neuen Threads");
        ko(COMMENTS_IN_A_THREAD, "새 스레드의 댓글 수");
        it(COMMENTS_IN_A_THREAD, "Commenti di un nuovo thread");

        ja(COMMENTS_PER_REQUEST, "1回のリクエストのコメント数");
        zh(COMMENTS_PER_REQUEST, "每次请求的评论数");
        fr(COMMENTS_PER_REQUEST, "Commentaires par requête");
        es(COMMENTS_PER_REQUEST, "Comentarios por solicitud");
        de(COMMENTS_PER_REQUEST, "Kommentare pro Anfrage");
        ko(COMMENTS_PER_REQUEST, "요청당 댓글 수");
        it(COMMENTS_PER_REQUEST, "Commenti per richiesta");

        ja(GENERATE_MORE_ASKS_FOR, "新しいスレッドはこの数のコメントずつリクエストして書かれます。「さらに生成」はもう1回リクエストします");
        zh(GENERATE_MORE_ASKS_FOR, "新讨论帖按每次请求这么多条评论来生成；“生成更多”会再请求一次");
        fr(GENERATE_MORE_ASKS_FOR, "Un nouveau fil est écrit par requêtes de ce nombre de commentaires ; Générer plus demande une requête de plus");
        es(GENERATE_MORE_ASKS_FOR, "Un hilo nuevo se escribe en solicitudes de este número de comentarios; Generar más pide una solicitud más");
        de(GENERATE_MORE_ASKS_FOR, "Ein neuer Thread wird in Anfragen mit so vielen Kommentaren geschrieben; Mehr generieren stellt eine weitere Anfrage");
        ko(GENERATE_MORE_ASKS_FOR, "새 스레드는 이 수만큼의 댓글씩 요청하여 작성됩니다. '더 생성'은 요청을 한 번 더 보냅니다");
        it(GENERATE_MORE_ASKS_FOR, "Un nuovo thread viene scritto in richieste di questo numero di commenti; Genera altro chiede una richiesta in più");

        ja(GENERATE_MORE, "さらに生成");
        zh(GENERATE_MORE, "生成更多");
        fr(GENERATE_MORE, "Générer plus");
        es(GENERATE_MORE, "Generar más");
        de(GENERATE_MORE, "Mehr generieren");
        ko(GENERATE_MORE, "더 생성");
        it(GENERATE_MORE, "Genera altro");

        ja(WRITING_THE_THREAD, "スレッドを作成中...");
        zh(WRITING_THE_THREAD, "正在撰写讨论帖...");
        fr(WRITING_THE_THREAD, "Écriture du fil...");
        es(WRITING_THE_THREAD, "Escribiendo el hilo...");
        de(WRITING_THE_THREAD, "Thread wird geschrieben...");
        ko(WRITING_THE_THREAD, "스레드 작성 중...");
        it(WRITING_THE_THREAD, "Scrittura del thread...");

        ja(WRITING_COMMENTS, "コメントを作成中: %d / %d");
        zh(WRITING_COMMENTS, "正在撰写评论：%d / %d");
        fr(WRITING_COMMENTS, "Écriture des commentaires : %d sur %d");
        es(WRITING_COMMENTS, "Escribiendo comentarios: %d de %d");
        de(WRITING_COMMENTS, "Kommentare werden geschrieben: %d von %d");
        ko(WRITING_COMMENTS, "댓글 작성 중: %d / %d");
        it(WRITING_COMMENTS, "Scrittura dei commenti: %d di %d");

        ja(ERROR_GENERATING_THREAD, "スレッドの生成エラー: %s");
        zh(ERROR_GENERATING_THREAD, "生成讨论帖时出错：%s");
        fr(ERROR_GENERATING_THREAD, "Erreur lors de la génération du fil : %s");
        es(ERROR_GENERATING_THREAD, "Error al generar el hilo: %s");
        de(ERROR_GENERATING_THREAD, "Fehler beim Generieren des Threads: %s");
        ko(ERROR_GENERATING_THREAD, "스레드 생성 오류: %s");
        it(ERROR_GENERATING_THREAD, "Errore nella generazione del thread: %s");

        ja(NEW_COMMENT, "新着");
        zh(NEW_COMMENT, "新");
        fr(NEW_COMMENT, "nouveau");
        es(NEW_COMMENT, "nuevo");
        de(NEW_COMMENT, "neu");
        ko(NEW_COMMENT, "새 댓글");
        it(NEW_COMMENT, "nuovo");

        ja(REPLY_ACTION, "返信");
        zh(REPLY_ACTION, "回复");
        fr(REPLY_ACTION, "Répondre");
        es(REPLY_ACTION, "Responder");
        de(REPLY_ACTION, "Antworten");
        ko(REPLY_ACTION, "답글");
        it(REPLY_ACTION, "Rispondi");

        ja(AWARD_ACTION, "アワード");
        zh(AWARD_ACTION, "奖励");
        fr(AWARD_ACTION, "Récompenser");
        es(AWARD_ACTION, "Premiar");
        de(AWARD_ACTION, "Auszeichnen");
        ko(AWARD_ACTION, "어워드");
        it(AWARD_ACTION, "Premia");

        ja(SHARE_ACTION, "共有");
        zh(SHARE_ACTION, "分享");
        fr(SHARE_ACTION, "Partager");
        es(SHARE_ACTION, "Compartir");
        de(SHARE_ACTION, "Teilen");
        ko(SHARE_ACTION, "공유");
        it(SHARE_ACTION, "Condividi");

        ja(JUST_NOW, "たった今");
        zh(JUST_NOW, "刚刚");
        fr(JUST_NOW, "à l'instant");
        es(JUST_NOW, "ahora mismo");
        de(JUST_NOW, "gerade eben");
        ko(JUST_NOW, "방금");
        it(JUST_NOW, "proprio ora");

        ja(MINUTES_AGO, "%d分前");
        zh(MINUTES_AGO, "%d分钟前");
        fr(MINUTES_AGO, "il y a %d min");
        es(MINUTES_AGO, "hace %d min");
        de(MINUTES_AGO, "vor %d Min.");
        ko(MINUTES_AGO, "%d분 전");
        it(MINUTES_AGO, "%d min fa");

        ja(HOURS_AGO, "%d時間前");
        zh(HOURS_AGO, "%d小时前");
        fr(HOURS_AGO, "il y a %d h");
        es(HOURS_AGO, "hace %d h");
        de(HOURS_AGO, "vor %d Std.");
        ko(HOURS_AGO, "%d시간 전");
        it(HOURS_AGO, "%d h fa");

        ja(DAYS_AGO, "%d日前");
        zh(DAYS_AGO, "%d天前");
        fr(DAYS_AGO, "il y a %d j");
        es(DAYS_AGO, "hace %d d");
        de(DAYS_AGO, "vor %d T.");
        ko(DAYS_AGO, "%d일 전");
        it(DAYS_AGO, "%d g fa");
        ja(STORED_PROMPT_HAS_RATED_LORE, "このパートを書いたプロンプトには、このモデルに渡せないロアが含まれている可能性があります（モデルのコンテンツのレーティング上限が、このブックの一部のロアブックより低いため）。詳細オプションで「標準のプロンプト情報を使用」をオフにしてください。モデルが受け取れるロアだけが送られます。");
        zh(STORED_PROMPT_HAS_RATED_LORE, "写出该段落的提示词可能包含此模型不应得到的世界书内容（模型的内容分级上限低于本书的部分世界书）。请在高级选项中关闭“使用标准提示词信息”：评论将只发送模型可以得到的内容。");
        fr(STORED_PROMPT_HAS_RATED_LORE, "Le prompt dont la partie est issue peut contenir du lore que ce modèle ne doit pas recevoir (sa limite de classification du contenu est inférieure à certains lorebooks du livre). Désactivez « Utiliser les informations du prompt standard » dans les options avancées : la critique n'envoie alors que le lore que le modèle peut recevoir.");
        es(STORED_PROMPT_HAS_RATED_LORE, "El prompt con el que se escribió la parte puede contener lore que este modelo no debe recibir (su límite de clasificación del contenido es menor que algunos lorebooks del libro). Desactiva «Usar la información estándar del prompt» en las opciones avanzadas: la crítica solo envía entonces el lore que el modelo puede recibir.");
        de(STORED_PROMPT_HAS_RATED_LORE, "Der Prompt, aus dem der Teil geschrieben wurde, kann Lore enthalten, die dieses Modell nicht bekommen darf (seine Grenze der Inhaltseinstufung liegt unter einigen Lorebooks des Buchs). Schalte in den erweiterten Optionen „Standard-Promptinfo verwenden“ aus: die Rezension sendet dann nur die Lore, die das Modell bekommen darf.");
        ko(STORED_PROMPT_HAS_RATED_LORE, "이 파트를 쓴 프롬프트에는 이 모델이 받으면 안 되는 로어가 들어 있을 수 있습니다(모델의 콘텐츠 등급 한도가 이 책의 일부 로어북보다 낮습니다). 고급 옵션에서 \"표준 프롬프트 정보 사용\"을 끄세요. 그러면 리뷰는 모델이 받을 수 있는 로어만 보냅니다.");
        it(STORED_PROMPT_HAS_RATED_LORE, "Il prompt da cui è stata scritta la parte può contenere lore che questo modello non deve ricevere (il suo limite di classificazione dei contenuti è più basso di alcuni lorebook del libro). Disattiva «Usa le informazioni standard del prompt» nelle opzioni avanzate: la recensione invia allora solo il lore che il modello può ricevere.");

        ja(SYSTEM_PROMPT_TEMPLATE, "システムプロンプト");
        zh(SYSTEM_PROMPT_TEMPLATE, "系统提示词");
        fr(SYSTEM_PROMPT_TEMPLATE, "Prompt système");
        es(SYSTEM_PROMPT_TEMPLATE, "Prompt del sistema");
        de(SYSTEM_PROMPT_TEMPLATE, "Systemprompt");
        ko(SYSTEM_PROMPT_TEMPLATE, "시스템 프롬프트");
        it(SYSTEM_PROMPT_TEMPLATE, "Prompt di sistema");

        ja(SUMMARIES_TEMPLATE, "要約（ユーザーメッセージ）");
        zh(SUMMARIES_TEMPLATE, "摘要（用户消息）");
        fr(SUMMARIES_TEMPLATE, "Résumés (message utilisateur)");
        es(SUMMARIES_TEMPLATE, "Resúmenes (mensaje del usuario)");
        de(SUMMARIES_TEMPLATE, "Zusammenfassungen (Benutzernachricht)");
        ko(SUMMARIES_TEMPLATE, "요약 (사용자 메시지)");
        it(SUMMARIES_TEMPLATE, "Riassunti (messaggio dell'utente)");

        ja(STORY_TEMPLATE, "ストーリー（ユーザーメッセージ）");
        zh(STORY_TEMPLATE, "故事（用户消息）");
        fr(STORY_TEMPLATE, "Histoire (message utilisateur)");
        es(STORY_TEMPLATE, "Historia (mensaje del usuario)");
        de(STORY_TEMPLATE, "Geschichte (Benutzernachricht)");
        ko(STORY_TEMPLATE, "이야기 (사용자 메시지)");
        it(STORY_TEMPLATE, "Storia (messaggio dell'utente)");

        ja(REVIEW_REQUEST_TEMPLATE, "レビューの依頼（最後のユーザーメッセージ）");
        zh(REVIEW_REQUEST_TEMPLATE, "评论请求（最后一条用户消息）");
        fr(REVIEW_REQUEST_TEMPLATE, "Demande de critique (dernier message utilisateur)");
        es(REVIEW_REQUEST_TEMPLATE, "Petición de la revisión (último mensaje del usuario)");
        de(REVIEW_REQUEST_TEMPLATE, "Rezensionsauftrag (letzte Benutzernachricht)");
        ko(REVIEW_REQUEST_TEMPLATE, "리뷰 요청 (마지막 사용자 메시지)");
        it(REVIEW_REQUEST_TEMPLATE, "Richiesta della recensione (ultimo messaggio dell'utente)");

        ja(THREAD_REQUEST_TEMPLATE, "スレッドの依頼（最後のユーザーメッセージ）");
        zh(THREAD_REQUEST_TEMPLATE, "帖子请求（最后一条用户消息）");
        fr(THREAD_REQUEST_TEMPLATE, "Demande de fil (dernier message utilisateur)");
        es(THREAD_REQUEST_TEMPLATE, "Petición del hilo (último mensaje del usuario)");
        de(THREAD_REQUEST_TEMPLATE, "Thread-Auftrag (letzte Benutzernachricht)");
        ko(THREAD_REQUEST_TEMPLATE, "스레드 요청 (마지막 사용자 메시지)");
        it(THREAD_REQUEST_TEMPLATE, "Richiesta della discussione (ultimo messaggio dell'utente)");

        ja(NOT_SENT_WHEN_EMPTY, "テンプレートの結果が空のメッセージは送信されません");
        zh(NOT_SENT_WHEN_EMPTY, "模板结果为空的消息不会发送");
        fr(NOT_SENT_WHEN_EMPTY, "Un message dont le modèle ne donne aucun texte n'est pas envoyé");
        es(NOT_SENT_WHEN_EMPTY, "Un mensaje cuya plantilla no da ningún texto no se envía");
        de(NOT_SENT_WHEN_EMPTY, "Eine Nachricht, deren Vorlage keinen Text ergibt, wird nicht gesendet");
        ko(NOT_SENT_WHEN_EMPTY, "템플릿 결과가 비어 있는 메시지는 전송되지 않습니다");
        it(NOT_SENT_WHEN_EMPTY, "Un messaggio il cui modello non produce testo non viene inviato");

        ja(LORE_MAY_SPOIL, "このパートのロアを送信します（{{lore}}）。ロアには、読者がまだ知らない秘密が含まれることがあります");
        zh(LORE_MAY_SPOIL, "发送该部分的设定（{{lore}}）。设定中可能有读者尚不知道的秘密");
        fr(LORE_MAY_SPOIL, "Envoyer le lore de la partie ({{lore}}). Le lore peut contenir des secrets que le lecteur ne connaît pas encore");
        es(LORE_MAY_SPOIL, "Enviar el lore de la parte ({{lore}}). El lore puede contener secretos que el lector aún no conoce");
        de(LORE_MAY_SPOIL, "Die Lore des Teils senden ({{lore}}). Sie kann Geheimnisse enthalten, die Leser der Geschichte noch nicht kennen");
        ko(LORE_MAY_SPOIL, "이 파트의 로어를 보냅니다({{lore}}). 로어에는 독자가 아직 모르는 비밀이 있을 수 있습니다");
        it(LORE_MAY_SPOIL, "Invia il lore della parte ({{lore}}). Il lore può contenere segreti che il lettore non conosce ancora");

        ja(SEND_THE_PROMPT_OF_THE_PART, "プロファイルの要約とストーリーのメッセージの代わりに、パートの執筆に使ったプロンプトとその後に依頼を送信します。サーバーはキャッシュを再利用できますが、モデルは執筆の指示も読みます");
        zh(SEND_THE_PROMPT_OF_THE_PART, "发送撰写该部分时所用的提示词，再附上请求，代替配置中的摘要和故事消息。服务器可以重用缓存，但模型也会读到写作指令");
        fr(SEND_THE_PROMPT_OF_THE_PART, "Envoyer le prompt qui a servi à écrire la partie, puis la demande, à la place des messages de résumés et d'histoire du profil. Le serveur peut réutiliser son cache, mais le modèle lit aussi les instructions d'écriture");
        es(SEND_THE_PROMPT_OF_THE_PART, "Enviar el prompt con el que se escribió la parte y después la petición, en lugar de los mensajes de resúmenes e historia del perfil. El servidor puede reutilizar su caché, pero el modelo también lee las instrucciones de escritura");
        de(SEND_THE_PROMPT_OF_THE_PART, "Den Prompt senden, mit dem der Teil geschrieben wurde, und danach den Auftrag, statt der Zusammenfassungs- und Geschichtsnachricht des Profils. Ein Server kann seinen Cache wiederverwenden, aber das Modell liest auch die Schreibanweisungen");
        ko(SEND_THE_PROMPT_OF_THE_PART, "프로필의 요약 및 이야기 메시지 대신 파트를 쓸 때 사용한 프롬프트와 그 뒤에 요청을 보냅니다. 서버는 캐시를 재사용할 수 있지만 모델은 집필 지시도 읽습니다");
        it(SEND_THE_PROMPT_OF_THE_PART, "Invia il prompt con cui è stata scritta la parte e poi la richiesta, al posto dei messaggi dei riassunti e della storia del profilo. Il server può riutilizzare la cache, ma il modello legge anche le istruzioni di scrittura");

        ja(VARIABLES_OF_THE_REVIEW, "レビューの変数");
        zh(VARIABLES_OF_THE_REVIEW, "评论的变量");
        fr(VARIABLES_OF_THE_REVIEW, "Variables de la critique");
        es(VARIABLES_OF_THE_REVIEW, "Variables de la revisión");
        de(VARIABLES_OF_THE_REVIEW, "Variablen der Rezension");
        ko(VARIABLES_OF_THE_REVIEW, "리뷰의 변수");
        it(VARIABLES_OF_THE_REVIEW, "Variabili della recensione");

        ja(THE_PART_UNDER_REVIEW, "レビュー対象のパート");
        zh(THE_PART_UNDER_REVIEW, "被评论的部分");
        fr(THE_PART_UNDER_REVIEW, "La partie critiquée");
        es(THE_PART_UNDER_REVIEW, "La parte que se revisa");
        de(THE_PART_UNDER_REVIEW, "Der rezensierte Teil");
        ko(THE_PART_UNDER_REVIEW, "리뷰 대상 파트");
        it(THE_PART_UNDER_REVIEW, "La parte recensita");

        ja(THE_EARLIER_PARTS, "その前のパート（新しいものから収まるだけ）");
        zh(THE_EARLIER_PARTS, "之前的部分，从最近的开始，能放下多少就发送多少");
        fr(THE_EARLIER_PARTS, "Les parties précédentes, autant des plus récentes que possible");
        es(THE_EARLIER_PARTS, "Las partes anteriores, tantas de las más recientes como quepan");
        de(THE_EARLIER_PARTS, "Die Teile davor, so viele der neuesten, wie Platz haben");
        ko(THE_EARLIER_PARTS, "그 이전 파트 (최신 것부터 들어가는 만큼)");
        it(THE_EARLIER_PARTS, "Le parti precedenti, quante delle più recenti ci stanno");

        ja(THE_SUMMARIES_BEFORE_THE_PART, "それ以前のストーリーの要約。送信しない場合は空");
        zh(THE_SUMMARIES_BEFORE_THE_PART, "之前故事的摘要，不发送时为空");
        fr(THE_SUMMARIES_BEFORE_THE_PART, "Les résumés de l'histoire précédente, vide s'ils ne sont pas envoyés");
        es(THE_SUMMARIES_BEFORE_THE_PART, "Los resúmenes de la historia anterior, vacío si no se envían");
        de(THE_SUMMARIES_BEFORE_THE_PART, "Die Zusammenfassungen der früheren Geschichte, leer, wenn sie nicht gesendet werden");
        ko(THE_SUMMARIES_BEFORE_THE_PART, "이전 이야기의 요약. 보내지 않으면 비어 있음");
        it(THE_SUMMARIES_BEFORE_THE_PART, "I riassunti della storia precedente, vuoto se non vengono inviati");

        ja(THE_LORE_OF_THE_PART, "パートのロア。送信しない場合は空");
        zh(THE_LORE_OF_THE_PART, "该部分的设定，不发送时为空");
        fr(THE_LORE_OF_THE_PART, "Le lore de la partie, vide s'il n'est pas envoyé");
        es(THE_LORE_OF_THE_PART, "El lore de la parte, vacío si no se envía");
        de(THE_LORE_OF_THE_PART, "Die Lore des Teils, leer, wenn sie nicht gesendet wird");
        ko(THE_LORE_OF_THE_PART, "파트의 로어. 보내지 않으면 비어 있음");
        it(THE_LORE_OF_THE_PART, "Il lore della parte, vuoto se non viene inviato");
    }
}
