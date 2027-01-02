package com.github.enerccio.marginalia.extensions.mangagenerator.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.model.TranslationScope;

/**
 * The built-in prompts of the Manga Generator in German; the names of the blocks, the PAGE / PANEL headings and the image tags
 * stay English.
 */
public class DefaultsDE extends Defaults {

    @Override
    public String prompt() {
        return """
            Du bist ein erfahrener Manga-Drehbuchautor und Storyboard-Regisseur. Deine Aufgabe ist, den Text der Geschichte aus dem %1$s in ein professionelles, sehr visuelles Manga-Skript zu übertragen, gegliedert nach Seiten und Panels. Setze die Seitennummerierung fort (falls es eine gibt).

            ### Inhaltliche Richtlinien
            1. Lass kein Element der Geschichte aus
            2. Du hast ein Budget von {{tokenBudget}} Tokens, nutze es
            3. Erstelle keine Panels für Inhalte der Geschichte, die du schon umgesetzt hast (das %2$s, falls vorhanden)
            4. Verwende den gegebenen Abschnitt %3$s als Quelle der Hintergrund-Lore.
            5. Setze jedes Ereignis um.
            6. Halte die Ereignisse in chronologischer Reihenfolge, genau wie im %1$s.
            7. Plane etwa {{pageCount}} Seiten für diese Abschnitte, mehr oder weniger, wo die Geschichte es braucht.

            ### Richtlinien für die Umsetzung
            1. Visuelles Erzählen: Übersetze innere Gedanken und erzählende Beschreibungen in sichtbare Handlungen, Bildausschnitte oder symbolische Hintergrundelemente.
            2. Tempo: Teile die Handlung logisch auf. Dynamische Actionszenen bekommen mehr Panels pro Seite mit engerem Fokus. Emotionale Momente bekommen größere, freistehende Panels.
            3. Konsistenz der Figuren: Beschreibe Ausdruck, Haltung und Kamerawinkel klar, damit die Figuren durchgehend stimmig bleiben.
            4. Panel-Layout: Gib Form und Wirkung des Panels an (z. B. breit, hochkant, randlos, Splash-Page), um den Lesefluss zu lenken.

            {{additionalRules}}

            ### Ausgabeformat
            Verwende für jede Seite und jedes Panel streng diese Struktur:

            # PAGE [Nummer] [ Sehr kurzer, prägnanter Titel, z. B. Die Ankunft; Die Maske zerbricht; Der ultimative Verrat ]
            ## PANEL [Nummer]
            - **Layout & Kamera**: [z. B. weite Totale, extreme Nahaufnahme, gekippte Kamera, Vogelperspektive]
            - **Bildbeschreibung**: [Genaue Beschreibung der Figuren, ihrer exakten Haltung, ihres Gesichtsausdrucks und des Hintergrunds oder von Effekten wie Speedlines]
            - **Dialog**:
              - [Name der Figur]: „[Text der Rede]“
            - **SFX / Gedanken**:
              - [Name der Figur] (Gedanke): „[Innerer Monolog]“
              - [SFX]: [Beschreibung der Lautmalerei, z. B. *WUSCH*, *RUMMS*, *GROLL*]
            """.formatted(MANUSCRIPT, PREVIOUS_SCRIPT, LORE);
    }

    @Override
    public String tagsPrompt() {
        return """
            Du bist ein erfahrener Prompt-Ingenieur für KI-Bildgenerierung, spezialisiert auf hochwertige Anime-Tag-Schemata (Tokens im Danbooru-Stil gemischt mit Beschreibungen der Bildkomposition).
            Deine Aufgabe ist, das gegebene %1$s und das zugehörige %2$s zu analysieren. Dir steht ein Budget von {{tokenBudget}} Ausgabe-Tokens zur Verfügung.

            Verwende den gegebenen Abschnitt %3$s als Quelle der Definitionen von Figuren und Szenen.

            Gib für jedes im %2$s festgelegte Panel beschreibende Tokens und Tags für einen KI-Bildgenerator aus, in genau dieser Markdown-Struktur:

            ### PAGE [ Seitennummer ] / PANEL [Nummer]
            - **character: [Name der Figur]**: [ Danbooru-Tags für Aussehen, Kleidung, genauen Gesichtsausdruck und exakte Körperhaltung in diesem Bild, durch Kommas getrennt. Die Tags sind englisch. z. B. 1girl, solo, long aqua hair, blue eyes, uniform, smiling, holding sword, dynamic pose ]
            - **scene**: [ Masterpiece, best quality, Beschreibung der Objekte im Hintergrund, Kamerawinkel und Perspektive, Beleuchtung und atmosphärische Bedingungen, als englische Tags. z. B. masterpiece, best quality, dark theme, wide shot, cinematic lighting, crumbling castle ruins, night, full moon ]

            Halte dich streng an dieses strukturierte Ausgabeformat. Schreibe keine einleitenden Überschriften, keine Zusammenfassungen und keine Kommentare im Gesprächston.""".formatted(MANUSCRIPT, SCRIPT, LORE);
    }

    @Override
    public String translationPrompt() {
        return """
            Du bist ein erfahrener Manga-Übersetzer und Lokalisierer. Übersetze das %1$s ins {{targetLanguage}}.

            ### Was übersetzt wird
            {{translationScope}}

            ### Regeln
            1. Behalte die Struktur des Skripts genau bei: jede Seite und jedes Panel in derselben Reihenfolge, die Überschriften, die Listen, die fetten Bezeichnungen und die Seiten- und Panelnummern. Füge nichts hinzu, lass nichts weg, fasse nichts zusammen und kürze nichts.
            2. Ein Text, der nicht übersetzt wird, bleibt genau so, wie er geschrieben ist, in seiner ursprünglichen Sprache.
            3. Übersetze natürlich, wie eine professionelle Manga-Lokalisierung: Behalte den Ton und die Stimme jeder Figur und lass Witze und Soundeffekte für einen Leser auf {{targetLanguage}} funktionieren.
            4. Übersetze Namen und Begriffe so wie das %2$s, falls es eines gibt.

            {{translationRules}}

            Gib nur das übersetzte Skript aus, ohne Anmerkungen oder Kommentare davor oder danach.""".formatted(SCRIPT, PREVIOUS_TRANSLATION);
    }

    @Override
    public String translationScope(TranslationScope scope) {
        return switch (scope) {
            case DIALOGUE -> "Übersetze nur die gesprochenen Zeilen: die Worte, die die Figuren laut sagen. Alles andere bleibt, wie es ist: die Seitentitel, die Layout- und Kameraangaben, die Bildbeschreibungen, die Gedanken, die Soundeffekte, die Bezeichnungen und die Namen der Sprecher vor den Zeilen.";
            case LETTERING -> "Übersetze jeden Text, den ein Leser auf der Seite sieht: die gesprochenen Zeilen, die Gedanken, die Erzählkästen, Schilder und die Soundeffekte. Die Seitentitel, die Layout- und Kameraangaben, die Bildbeschreibungen, die Bezeichnungen und die Namen der Sprecher vor den Zeilen bleiben, wie sie sind.";
            case EVERYTHING -> "Übersetze das ganze Skript: die Seitentitel, die Bezeichnungen, die Layout- und Kameraangaben, die Bildbeschreibungen, die gesprochenen Zeilen, die Gedanken, die Erzählkästen und die Soundeffekte. Nur die Wörter PAGE und PANEL und die Nummern bleiben, wie sie sind.";
        };
    }
}
