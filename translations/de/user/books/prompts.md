---
label: Buch-Prompts
order: 70
---

# Buch-Prompts

Der Tab **Prompts** eines Buchs enthält die Texte, aus denen Marginalia den Prompt zusammensetzt: zwei Vorlagen, die erzählerischen Einstellungen sowie die Prompts für Zusammenfassungen und Überarbeitungen. Sie bestimmen die Stimme des Buchs weit stärker als die Modelleinstellungen.

![Der Tab „Prompts"](../../images/book-prompts.png)

<a id="defaults-and-book-values"></a>

## Standardwerte und Buchwerte

Jedes Feld ist optional. Ein leeres Feld wird geerbt: vom nächstgelegenen [Ordner](folders.md) oberhalb des Buchs, der es festlegt, sonst vom Standard unter **Einstellungen → Templates** (siehe [Konto & Einstellungen](../account.md)), und wenn auch dieser leer ist, vom eingebauten Standard in der [Prompt-Sprache](../account.md#prompt-language) deiner Einstellungen. Der geerbte Wert wird im leeren Feld grau angezeigt.

Lege also das, was alle deine Bücher gemeinsam haben, in den *Einstellungen* fest, was eine Reihe gemeinsam hat, in ihrem Ordner, und nur das, was für ein Buch besonders ist, im Tab *Prompts*. Änderungen werden beim Tippen gespeichert.

<a id="inherited-settings"></a>

### Geerbte Einstellungen

Unter einem leeren Feld steht eine Zeile, die angibt, woher der Wert stammt, damit klar ist, warum das Buch so schreibt, wie es schreibt:

- *Geerbt vom Ordner „Sci-fi"* - ein [Ordner](folders.md#where-the-settings-of-a-book-come-from) legt ihn fest (genannt wird der nächstgelegene oberhalb des Buchs),
- *Aus deinen Einstellungen geerbt* - der Wert aus *Einstellungen → Templates*,
- *Eingebauter Standard* - nichts legt ihn fest.

![Der Tab „Prompts" eines Buchs in einem Ordner](../../images/book-prompts-inherited.png)

Dieselben Felder gibt es in den Einstellungen eines Ordners, mit denselben Zeilen. Ein leerer Text gilt als nicht festgelegt. Da der Wert erst beim Aufbau des Prompts nachgeschlagen wird, wirkt sich das Verschieben des Buchs in einen anderen Ordner oder eine Änderung des Ordners auf den nächsten Teil aus, den du generierst.

<a id="settings-of-extensions"></a>

### Einstellungen der Erweiterungen

Eine [Erweiterung](../extensions/index.md) kann Einstellungen mitbringen, die Bücher und Ordner auf dieselbe Weise erben (zum Beispiel das Medium, als das ein Chat über das Buch es behandelt). Du findest sie im Bereich **Einstellungen der Erweiterung** unterhalb der Prompts, im Tab *Prompts* eines Buchs und in den Einstellungen eines Ordners, jeweils als **einklappbares Panel pro Erweiterung** (alle geschlossen, außer dem ersten, in dem etwas festgelegt ist, damit ein eingetragener Wert nicht verborgen bleibt). Sie funktionieren wie die Felder oben: Ein leeres Feld wird von den Ordnern oberhalb des Buchs geerbt, dann von den eigenen Einstellungen der Erweiterung unter *Einstellungen → Einstellungen der Erweiterung*, dann von ihrem Standard, und die Zeile unter dem Feld zeigt jeweils, woher der Wert kommt. Die Vorlagen der [Exportformate](export.md#title-page-template) (Titelseite, Vorspann, Erklärung zur Urheberschaft) stehen im selben Bereich, ein Panel pro Format. Ein Wert, den du für eine Erweiterung festlegst, bleibt beim Buch oder Ordner erhalten, auch wenn die Erweiterung nicht geladen ist.

Jedes Feld hat ein Hinweis-Popover mit **Standardvorlage einfügen**, das den Standard als Ausgangspunkt für deine eigene Version in das Feld kopiert. Die Vorlagenfelder listen außerdem die **Verfügbaren Vorlagenvariablen** und die **Verfügbaren Makros** auf.

![Das Hinweis-Popover eines Vorlagenfelds](../../images/template-hints.png)

<a id="the-fields"></a>

## Die Felder

| Feld | Verwendet in | |
|---|---|---|
| **Hauptvorlage** | Systemnachricht | Der Rahmen des Prompts: die Rolle des Modells und die Stellen, an denen Lore, erzählerische Einstellungen und Zusammenfassungen eingefügt werden. Eine Vorlage. |
| **Erzählperspektive (POV)** | Hauptvorlage | Die Erzählstimme, z. B. *Ich-Perspektive*, *Personale Er-/Sie-Perspektive*. Reiner Text. |
| **Zeitform** | Hauptvorlage | z. B. *Präteritum*, *Präsens*. Reiner Text. |
| **Stil** | Hauptvorlage | Richtlinien für Stil und Ton der Prosa. Reiner Text. |
| **Standard-Benutzerprompt** | letzte Nachricht | Die Anfrage für den nächsten Teil, aufgebaut aus den [Anweisungen für den Zug](story-editor.md#writing-the-next-part). Eine Vorlage. |
| **Standard-Zusammenfassungsprompt** | Zusammenfassungen | Die Anfrage für eine [Zusammenfassung](summaries.md). Eine Vorlage. |
| **Standard-Metazusammenfassungsprompt** | Metazusammenfassungen | Die Anfrage für eine [Metazusammenfassung](summaries.md#meta-summaries), die Zusammenfassungen zusammenführt. Eine Vorlage. |
| **Systemprompt für Überarbeitungen** | Überarbeitungen | Die Systemnachricht einer [Überarbeitung](story-editor.md#redrafting-a-part): die Vorgaben, die Erzählung und die Zusammenfassungen. Eine Vorlage. |
| **Überarbeitungsprompt** | Überarbeitungen | Die letzte Nachricht einer Überarbeitung, die eigentliche Anfrage: die Lore, die die Lorebooks dem Teil jetzt liefern (damit eine Änderung an einem Eintrag die Überarbeitung erreicht; die Lore, mit der der Teil geschrieben wurde, nur wenn das Buch kein Lorebook hat), die Geschichte nach dem Teil, der Teil und die Anweisungen. Eine Vorlage. |
| **Prompt zum Kürzen beim Überarbeiten**, **Prompt zum Verlängern beim Überarbeiten** | Überarbeitungen | Der Satz, der nach deinen Anweisungen angehängt wird, wenn im Fenster zur [Überarbeitung](story-editor.md#redrafting-a-part) **Kürzer** oder **Länger** gewählt ist. Reiner Text, keine Vorlage. Leer bedeutet den eingebauten Text. |
| **Systemprompt für Anmerkungen** | Kommentieren | Die Systemnachricht einer Anfrage an ein Modell, einen Teil zu [kommentieren](annotations.md#letting-a-model-annotate). Eine Vorlage. |
| **Annotationsprompt** | Kommentieren | Die letzte Nachricht der Anfrage zum Kommentieren. Eine Vorlage. |
| **Annotate Instructions** (*Worauf geachtet werden soll*) | Kommentieren | Worauf das Modell beim Kommentieren achtet (*Kontinuitätsfehler markieren*, *schwache Dialoge*), der Text von `{%{{{annotateInstructions}}}%}` des Annotationsprompts. Reiner Text. Lege ihn hier, in einem Ordner oder unter *Einstellungen → Templates* fest, dann startet das Fenster *Mit KI kommentieren* damit. |
| **Impersonate-Prompt** | Anweisungen entwerfen | Die Anfrage an ein Modell, an deiner Stelle die [Anweisungen](story-editor.md#drafting-the-instructions) für den nächsten Zug zu entwerfen. Eine Vorlage. |

*Erzählperspektive (POV)*, *Zeitform* und *Stil* werden unverändert in die Hauptvorlage eingefügt; Makros funktionieren darin nicht.

Eine Vorlage mit einem Syntaxfehler wird nicht gespeichert; eine Warnung zeigt den Fehler an.

<a id="templates"></a>

## Vorlagen

Vorlagen sind Text mit Platzhaltern in doppelten geschweiften Klammern. Jede Vorlage hat ihre eigenen Variablen:

| Vorlage | Variablen |
|---|---|
| Hauptvorlage | `{%{{{backgroundLore}}}%}` (aktivierte Lorebook-Einträge), `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}`, `{%{{{summaries}}}%}`, `{%{{{annotations}}}%}` (die Notizen, die du dem Modell gegeben hast) |
| Benutzerprompt | `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` |
| Zusammenfassungsprompt | `{%{{{backgroundLore}}}%}` (die Lore, die die Lorebooks dem Teil jetzt liefern), `{%{{{text}}}%}` (die zusammenzufassenden Teile) |
| Metazusammenfassungsprompt | `{%{{{backgroundLore}}}%}` (wie oben), `{%{{{summaryBlocks}}}%}` (die zusammenzuführenden Zusammenfassungen) |
| Systemprompt für Überarbeitungen, Überarbeitungsprompt | `{%{{{text}}}%}` (der Teil), `{%{{{redraftInstructions}}}%}` (was du geändert haben möchtest), `{%{{{previousStory}}}%}`, `{%{{{summaries}}}%}`, `{%{{{followingStory}}}%}`, `{%{{{backgroundLore}}}%}`, `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` und der Zug, aus dem der Teil geschrieben wurde: `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}` und `{%{{{annotations}}}%}` (deine offenen Notizen zum Teil, leer, außer du forderst sie im Überarbeitungsfenster an), und für die [Überarbeitung einer Auswahl](story-editor.md#redrafting-only-a-passage) `{%{{{selection}}}%}` (der ausgewählte Text; leer, wenn der ganze Teil überarbeitet wird), `{%{{{selectionBefore}}}%}` und `{%{{{selectionAfter}}}%}` (der Text des Teils davor und danach) |
| Impersonate-Prompt | `{%{{{impersonateInstructions}}}%}` (deine Vorgabe), `{%{{{outline}}}%}` (der Plan der Geschichte, den ein Aufrufer mitgibt, z. B. das aktuelle Kapitel des Arc Outline), `{%{{{previousStory}}}%}`, `{%{{{summaries}}}%}`, `{%{{{backgroundLore}}}%}` (die Lore des letzten Teils), `{%{{{instructionExamples}}}%}` (deine Anweisungen der letzten drei Teile, die ältesten zuerst), `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}` und der Zug, für den die Anweisungen gedacht sind: `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}` |
| Systemprompt für Anmerkungen, Annotationsprompt | Die Variablen der Überarbeitungsprompts, mit `{%{{{annotateInstructions}}}%}` (worauf du das Augenmerk legen möchtest) statt `{%{{{redraftInstructions}}}%}`, `{%{{{annotations}}}%}` (die Notizen, die der Teil bereits hat), `{%{{{facts}}}%}` (was Erweiterungen über die Geschichte an dieser Stelle wissen, zum Beispiel was die Figuren wissen; leer ohne eine solche Erweiterung) und `{%{{{outputFormat}}}%}` (wie dem Modell gesagt wird, wie es antworten soll) |

Ein Abschnitt gibt seinen Inhalt nur aus, wenn die Variable nicht leer ist, sodass der Prompt keine leeren Überschriften enthält:

{%{
```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```
}%}

`{%{{{.}}}%}` innerhalb eines Abschnitts ist der Wert der Variable. Bei einem leeren *Schauplatz der Szene* entfällt die ganze Zeile.

Alle Vorlagen können außerdem die zu SillyTavern kompatiblen **Makros** verwenden, etwa `{%{{{user}}}%}` (die Figur der Erzählperspektive), `{%{{{description}}}%}` (die Beschreibung des Buchs), `{%{{{random::a::b}}}%}`, `{%{{{getvar::name}}}%}` und `{%{{{setvar::name::value}}}%}`. Die vollständige Syntax und die Makroreferenz findest du unter [Vorlagen & Makros](../templates/index.md).

<a id="master-template"></a>

## Hauptvorlage

Die Hauptvorlage wird zur **Systemnachricht**, der ersten Nachricht des Prompts. Der eingebaute Standard hat diese Blöcke:

1. **Systemrolle** - das Modell ist ein Autor, der die Geschichte fortsetzt.
2. **Welt- & Lore-Kontext** - die aktivierten Einträge des [Lorebooks](../lorebooks/index.md) (`backgroundLore`).
3. **Schreibstil & Mechanik** - Erzählperspektive, Zeitform, Stil und allgemeine Prosaregeln.
4. **Zusammenfassung der bisherigen Geschichte** - die [Zusammenfassungen](summaries.md).
5. **Anmerkungen des Autors zur Geschichte** - nur wenn du dem Modell [Notizen](annotations.md#giving-a-note-to-the-model) gegeben hast.

Ist beim [Inferenzanbieter](../inference-providers.md#general-settings) ein Jailbreak-Prompt aktiviert, wird er vor der Hauptvorlage eingefügt.

<a id="user-prompt"></a>

## Benutzerprompt

Der Benutzerprompt ist die **letzte Nachricht** des Prompts: die Anfrage für den Teil, der geschrieben werden soll. Er wird aus den *Anweisungen für den neuen Zug* gefüllt (bei *Neu generieren* und *Variante* aus den *Details des Zugs*). Der eingebaute Standard bittet um den nächsten Abschnitt mit der Figur der Erzählperspektive, dem Ort, den anwesenden Figuren und den Handlungsanweisungen, gefolgt von Regeln: keine neuen Figuren, außer sie werden gewünscht, die Anweisungen befolgen, die Kontinuität wahren und nur den Text der Geschichte ausgeben.

Lorebook-Einträge mit dem Einfügemodus *Vor dem Benutzerprompt* werden direkt davor eingefügt; siehe [Einträge & Aktivierung](../lorebooks/entries.md).
<a id="redraft-prompt"></a>

## Überarbeitungsprompt

Die [Überarbeitung](story-editor.md#redrafting-a-part) eines Abschnitts besteht aus einer Anfrage mit zwei Prompts: Der **Systemprompt für Überarbeitungen** ist die
Systemnachricht, die Geschichte vor dem Abschnitt folgt darauf als frühere Nachrichten der Unterhaltung (die Abschnitte als Antworten des
Modells, so wie eine Generierung sie sendet), und der **Überarbeitungsprompt** ist die letzte Nachricht des Nutzers. Der eingebaute Standard weist das
Modell an, deine Anweisungen umzusetzen, alles zu behalten, was du nicht ändern wolltest, mit der Geschichte vor und nach dem Abschnitt konsistent zu bleiben,
den Ton beizubehalten und nur mit dem überarbeiteten Abschnitt zu antworten. Beide Prompts haben dieselben Variablen; `{%{{{previousStory}}}%}` ist nur ein
Hinweis darauf, dass die Geschichte als Nachrichten folgt. Lass im Systemprompt, was von einer Überarbeitung zur nächsten gleich bleibt, und im
letzten Prompt, was sich ändert (das Lore, das nicht für jeden Abschnitt gleich ist, die Geschichte nach dem Abschnitt, den Abschnitt, die Anweisungen): Ein Server, der sich den gelesenen Prompt merkt, kann dann
den größten Teil davon wiederverwenden. Deine eigene Version des letzten Prompts sollte die Variablen behalten, die sie braucht: Ohne `{%{{{text}}}%}` sieht das Modell
den Abschnitt nicht. Für jeden Prompt gilt die Regel aller Prompts: das Feld des Buches, sonst das in *Settings → Templates*, sonst der
eingebaute.

Wenn du nur eine [markierte Passage](story-editor.md#redrafting-only-a-passage) überarbeitest, wird derselbe Prompt verwendet, mit
gefülltem `{%{{{selection}}}%}`: Der eingebaute Standard zeigt dann den Abschnitt mit der Passage zwischen `[[PASSAGE TO REDRAFT]]` und
`[[/PASSAGE TO REDRAFT]]` und weist das Modell an, nur mit dem Text zu antworten, der die Passage ersetzt. Ein eigener Prompt,
der `{%{{{selection}}}%}` nicht kennt, führt dazu, dass das Modell mit dem ganzen Abschnitt antwortet, und die ganze Antwort ersetzt dann die
Markierung; füge einen `{%{{#selection}}%}...{%{{{/selection}}}%}`-Block (und `{%{{{^selection}}}%}` für den anderen Fall) hinzu, um das zu behandeln.

<a id="redraft-shorter-and-longer"></a>

## Kürzer und länger überarbeiten

Die Auswahl **Länge** im Fenster der [Überarbeitung](story-editor.md#redrafting-a-part) (**Gleiche Länge**, **Kürzer**, **Länger**) ändert
die Überarbeitungsprompts nicht: Bei **Kürzer** wird der Text des **Prompts zum Kürzen beim Überarbeiten** (bei **Länger** der des **Redraft Longer
Prompt**) nach dem eingefügt, was du in *Anweisungen für die Überarbeitung* geschrieben hast, und zwar an der Stelle von `{%{{{redraftInstructions}}}%}`; so funktioniert es auch mit einem eigenen Überarbeitungsprompt. Bei leeren Anweisungen ist er die einzige Anweisung. Die beiden Texte folgen der Regel aller Prompts: das Feld des Buches, sonst der
nächste Ordner darüber, der eines festlegt, sonst das in *Settings → Templates*, sonst der eingebaute Text, der um etwa ein Drittel bis die Hälfte
kürzer bittet (bei länger: anderthalb- bis doppelt so lang), ohne zu ändern, was passiert.

<a id="annotate-prompt"></a>

## Annotationsprompt

Wenn ein Modell [einen Abschnitt kommentiert](annotations.md#letting-a-model-annotate), bekommt es dieselbe Art von Anfrage wie bei einer Überarbeitung: den
**Systemprompt für Anmerkungen** als Systemnachricht, die Geschichte vor dem Abschnitt als frühere Nachrichten und den **Annotationsprompt** als
letzte Nachricht. Der eingebaute Standard macht das Modell zum Lektor: Es findet die Passagen, die im Sinne deiner
Anweisungen ein Problem haben, zitiert jede buchstabengetreu und schreibt dir eine kurze Anmerkung, ohne Lob und Füllwörter und ohne
die Anmerkungen zu wiederholen, die der Abschnitt schon hat. Wenn eine Erweiterung [Fakten über die Geschichte](annotations.md#letting-a-model-annotate) liefert (der
Knowledge Tracker: was die Figuren wissen), zeigt der Standardprompt sie als *Established facts*, und der Lektor markiert, was ihnen
widerspricht. Der Prompt hat die Variable `{%{{{outputFormat}}}%}` an der Stelle, an der die Art der Antwort
beschrieben wird (JSON, Textblöcke oder eine freie Rezension, je nach gewähltem Antwortformat); behalte sie in einem eigenen Prompt, sonst wird dem
Modell nicht gesagt, wie es antworten soll. Beide Annotationsprompts folgen der Regel aller Prompts: das Feld des Buches, sonst das in
*Settings → Templates*, sonst der eingebaute.

**Worauf geachtet werden soll** (*Annotate Instructions*) folgt derselben Regel, sodass du es einmal festlegen kannst: in *Settings → Templates* für alle deine
Bücher, in einem Ordner für die Bücher darin oder im Tab *Prompts* für ein einzelnes Buch. Das Fenster *Mit KI kommentieren* zeigt, was gilt, als
grauen Text seines Feldes und nennt, woher es stammt; lass das Feld leer, um es zu verwenden, tippe etwas ein, um es für diesen
Durchlauf zu ersetzen, oder klicke auf das Info-Symbol des Feldes und auf **Fill default**, um das Geltende ins Feld zu kopieren und es für diesen Durchlauf zu bearbeiten. Ist nirgends etwas festgelegt, gilt die Standardaufgabe des Prompts. Dasselbe gilt für die automatische Annotation und den
Befehl `/generate-annotation`.

## Impersonate-Prompt

Wenn ein Modell [die Anweisungen](story-editor.md#drafting-the-instructions) für die nächste Runde entwirft, bekommt es eine Anfrage, die wie bei der Überarbeitung als einzige
Nachricht gesendet wird. Der eingebaute Standard bittet das Modell, das zu schreiben, was du in *Anweisungen* eintippen würdest: eine Handlungsvorgabe
für den nächsten Abschnitt (was geschieht, wer was tut, wo der Abschnitt endet), die deine Vorgaben ausarbeitet und dem Plan folgt,
die Geschichte dort fortsetzt, wo sie endete, wie deine eigenen früheren Anweisungen geschrieben ist und nicht der Prosatext selbst ist. Ohne Vorgaben
setzt es die Geschichte dort fort, wohin sie führt. Deine Vorgaben stehen dort, wo der Prompt `{%{{{impersonateInstructions}}}%}` einsetzt; behalte es in einem eigenen Prompt. Der Impersonate-Prompt folgt der Regel aller Prompts: das Feld des Buches, sonst der *Impersonate-Prompt* in *Settings →
Templates*, sonst der eingebaute.

<a id="how-the-prompt-is-put-together"></a>

## So wird der Prompt zusammengesetzt

```
system     jailbreak (if enabled) + master template
user       [ Generate story. ]
assistant  part #1
user       [ Generate more story. ]
assistant  part #2
...        (as many earlier parts as fit)
user       lore "Before User Prompt" + user prompt
```

Frühere Abschnitte werden als eigene Antworten des Modells gesendet, sodass es sie in derselben Stimme fortsetzt. Ist die Geschichte länger
als das [Kontextlimit](../protocols.md#limits), werden die ältesten Abschnitte zuerst weggelassen; [Zusammenfassungen](summaries.md)
behalten sie in verdichteter Form in der Geschichte.

**Prompt anzeigen** im Menü jedes Abschnitts zeigt den genauen Prompt, aus dem dieser Abschnitt entstanden ist. **Prompts vergleichen** stellt ihn neben
den Prompt eines früheren Abschnitts und zeigt, wo sie zum ersten Mal voneinander abweichen; dort endet der [Prompt-Cache](../prompt-cache.md#compare-prompt) eines Servers.

<a id="tips"></a>

## Tipps

- Schreibe Regeln, die für jeden Abschnitt gelten (keine neuen Figuren, Länge, Formatierung), in den Nutzerprompt: Als letzte
  Nachricht hat er die stärkste Wirkung.
- Schreibe dauerhafte Fakten über die Welt und die Figuren in das [Lorebook](../lorebooks/index.md), nicht in den *Stil*.
- Bitte in den Anweisungen um eine Länge („etwa 800 Wörter“), statt dich auf das Antwortlimit zu verlassen, das den
  Text abschneidet.
- Generiere nach der Änderung einer Vorlage einen Abschnitt und prüfe ihn mit **Prompt anzeigen**.
