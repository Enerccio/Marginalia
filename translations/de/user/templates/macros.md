---
label: Makro-Referenz
order: 90
---

# Makro-Referenz

Marginalia versteht die Makros von [SillyTavern](https://docs.sillytavern.app/usage/core-concepts/macros/), sodass
Prompts und World Info, die für SillyTavern geschrieben wurden, ohne Änderungen funktionieren. Makros funktionieren in jeder
[Vorlage](templates.md): Master-Vorlage, User-Prompt, Zusammenfassungs-Prompt und Lorebook-Einträgen.

{%{

## Syntax

| Form | Beispiel |
|---|---|
| ohne Argumente | `{{user}}` |
| Argumente getrennt durch `::` | `{{setvar::mood::nervous}}` |
| erstes Argument nach einem Leerzeichen | `{{getvar mood}}`, `{{setvar greeting::Hello}}` |
| veraltetes einzelnes `:` | `{{getvar:mood}}`, `{{random:north,south}}` |
| verschachtelte Makros | `{{getvar::{{user}}_mood}}` |
| mit Geltungsbereich (Inhalt als letztes Argument) | `{{setvar backstory}}Long text...{{/setvar}}` |

- Makronamen unterscheiden nicht zwischen Groß- und Kleinschreibung: `{{User}}` und `{{USER}}` funktionieren.
- Leerzeichen um Namen und Argumente werden ignoriert: `{{ getvar :: mood }}`.
- Zusätzliche `::` gehören zum letzten Argument: `{{setvar::x::a::b}}` setzt `x` auf `a::b`.
- Der Inhalt eines Makros mit Geltungsbereich wird zuerst ausgewertet, dann eingerückt entfernt und von Leerraum am Anfang und Ende befreit. Mit `#` nach den Klammern,
  `{{#setvar name}}...{{/setvar}}`, bleibt der Leerraum exakt erhalten.

<a id="names-and-participants"></a>

## Namen und Beteiligte

Marginalia kennt keine Personas oder Charakterkarten; die Namen stammen aus den Anweisungen für den Abschnitt, der gerade geschrieben wird.

| Makro | Ergebnis |
|---|---|
| `{{user}}` | Die Point-of-View-Figur. |
| `{{char}}` | Die Point-of-View-Figur. Alias `{{charIfNotGroup}}`. |
| `{{group}}` | Die anwesenden Figuren, oder die Point-of-View-Figur, wenn keine angegeben sind. Alias `{{groupNotMuted}}`. |
| `{{notChar}}` | Die anwesenden Figuren außer der Point-of-View-Figur (durch Komma oder Zeilenumbruch getrennt, verbunden mit `, `). |
| `{{description}}` | Die Beschreibung des Buchs. |
| `{{scenario}}` | Der Schauplatz der Szene. |
| `{{input}}` | Die Anweisungen für den Abschnitt. |

Die SillyTavern-Marker `<USER>`, `<BOT>`, `<CHAR>`, `<GROUP>` und `<CHARIFNOTGROUP>` (in beliebiger Schreibweise) funktionieren ebenfalls.

Bei der Point-of-View-Figur *Alice* und den anwesenden Figuren *Alice, Bob, Carol*:
`{{user}}` → *Alice*, `{{group}}` → *Alice, Bob, Carol*, `{{notChar}}` → *Bob, Carol*.

<a id="story-history"></a>

## Bisheriger Handlungsverlauf

| Makro | Ergebnis |
|---|---|
| `{{lastMessage}}` | Der Text des letzten Abschnitts des aktiven Zweigs. Alias `{{lastCharMessage}}`. |
| `{{lastMessageId}}` | Die Position des letzten Abschnitts, ab 0 gezählt. |
| `{{lastUserMessage}}` | Die Anweisungen des letzten Abschnitts. |
| `{{summary}}` | Die neueste [Zusammenfassung](../books/summaries.md) des aktiven Zweigs. |
| `{{closest-message}}`, `{{closest-message::n}}` | Der Abschnitt, der dem gerade geschriebenen am nächsten liegt: der letzte oder der *n*-te von ihm aus zurückgezählt (`::2` ist der vorletzte). Leer, wenn es keinen solchen Abschnitt gibt. Alias `{{closestMessage}}`. |
| `{{closest-summary}}`, `{{closest-summary::n}}` | Dasselbe für die Zusammenfassungen des Zweigs: die neueste oder die *n*-te von ihr aus zurückgezählt. Alias `{{closestSummary}}`. |
| `{{current-message}}` | Der Text des Abschnitts, den *Neu generieren* oder ein Swipe ersetzt; leer bei einem neuen Abschnitt. Alias `{{currentMessage}}`. |

Beim ersten Abschnitt eines Buchs sind sie leer. Bei *Neu generieren* ist der „letzte Abschnitt“ der Abschnitt vor dem neu generierten.

Die Zahl bei `closest-message` und `closest-summary` kann ein Makro sein und somit aus einer Variablen stammen:
`{{setvar::back::3}}{{closest-message::{{getvar::back}}}}` ist der drittletzte Abschnitt. Eine Zahl, die keine positive ganze
Zahl ist, ergibt nichts. `closest-summary` zählt die Zusammenfassungen der Abschnitte des Zweigs, eine [Meta-Zusammenfassung](../books/summaries.md)
und die Zusammenfassungen, die sie ersetzt, eingeschlossen; `{{summary}}` entspricht `{{closest-summary}}`.

<a id="date-and-time"></a>

## Datum und Uhrzeit

| Makro | Beispielergebnis |
|---|---|
| `{{time}}` | `2:30 PM` |
| `{{time::UTC+2}}` | `4:30 PM` - die Uhrzeit bei einem UTC-Offset (`UTC-5:30` funktioniert auch) |
| `{{date}}` | `March 15, 2026` |
| `{{weekday}}` | `Sunday` |
| `{{isodate}}` | `2026-03-15` |
| `{{isotime}}` | `14:30` |
| `{{datetimeformat::YYYY-MM-DD HH:mm}}` | `2026-03-15 14:30` - [moment.js-Formatkürzel](https://momentjs.com/docs/#/displaying/format/); Text in `[brackets]` wird unverändert ausgegeben: `{{datetimeformat::dddd [the] D. MMMM}}` → `Sunday the 15. March` |
| `{{idleDuration}}` | `2 hours` - Zeit seit dem Schreiben des letzten Abschnitts, `just now` beim ersten Abschnitt. Alias `{{idle_duration}}`. |
| `{{timeDiff::2026-01-01 12:00::2026-01-01 10:00}}` | `in 2 hours` - der Unterschied zwischen zwei Zeitangaben; `now`, Datumsangaben (`2026-01-08`) und ISO-Zeitangaben funktionieren. Unbekannte Werte ergeben nichts. |

Die Zeiten richten sich nach der Zeitzone des Computers oder Servers, auf dem Marginalia läuft, und sind immer auf Englisch. Bei der
[Docker-Version](../getting-started/docker-server.md) legst du die Zeitzone mit der Umgebungsvariablen `TZ` fest, z. B.
`TZ=Europe/Prague`.

<a id="variables"></a>

## Variablen

Variablen speichern Werte zwischen den Abschnitten: Zähler, die Stimmung einer Figur, Dinge, die die Geschichte festgelegt hat. Es gibt zwei
Arten:

- **Lokale** Variablen gehören zum Handlungszweig: Jeder Abschnitt merkt sich ihre Werte, und ein neuer Abschnitt beginnt mit den
  Werten des vorherigen Abschnitts;
- **globale** Variablen gehören zum Buch und werden von allen Zweigen geteilt.

Siehe [Was zwischen Abschnitten erhalten bleibt](templates.md#what-is-kept-between-parts).

| Lokal | Global | |
|---|---|---|
| `{{getvar::name}}` | `{{getglobalvar::name}}` | Der Wert; leer, wenn nicht gesetzt. |
| `{{setvar::name::value}}` | `{{setglobalvar::name::value}}` | Setzt den Wert. Gibt nichts aus. |
| `{{addvar::name::value}}` | `{{addglobalvar::name::value}}` | Addiert eine Zahl oder hängt Text an, wenn einer der Werte keine Zahl ist. Gibt nichts aus. |
| `{{incvar::name}}` | `{{incglobalvar::name}}` | Addiert 1 und gibt den neuen Wert aus. Ein Wert, der keine Zahl ist, beginnt bei 0. |
| `{{decvar::name}}` | `{{decglobalvar::name}}` | Subtrahiert 1 und gibt den neuen Wert aus. |
| `{{hasvar::name}}` | `{{hasglobalvar::name}}` | `true` oder `false`. |
| `{{deletevar::name}}` | `{{deleteglobalvar::name}}` | Entfernt die Variable. Alias `flushvar` / `flushglobalvar`. |

Zahlen werden ohne überflüssige Nullen am Ende ausgegeben: `1.50` plus `1.5` ergibt `3`.

```handlebars
{{setvar::hp::10}}{{addvar::hp::5}}HP: {{getvar::hp}}      → HP: 15
{{setvar::items::a rope}}{{addvar::items::, a lamp}}{{getvar::items}}   → a rope, a lamp
```

<a id="shorthands"></a>

### Kurzschreibweisen

`{{.name}}` ist eine lokale Variable, `{{$name}}` eine globale. Allein gibt eine Kurzschreibweise den Wert aus. Mit einem Operator:

| Kurzschreibweise | Wirkung | Ausgabe |
|---|---|---|
| `{{.hp = 20}}` | setzt den Wert | nichts |
| `{{.hp += 5}}`, `{{.hp -= 5}}` | addiert / subtrahiert (`+=` hängt Text an Text an) | nichts |
| `{{.turn++}}`, `{{.turn--}}` | addiert / subtrahiert 1 | der neue Wert |
| `{{.hp == 17}}`, `{{.hp != 17}}` | vergleicht | `true` / `false` |
| `{{.hp > 10}}`, `>=`, `<`, `<=` | vergleicht Zahlen (`false` für Text) | `true` / `false` |

Ersatzwerte und Standardwerte:

- `{{.name || Guest}}` gibt *Guest* aus, wenn die Variable leer oder falsy ist (`0`, `false`, `no`, `off`);
- `{{.name ?? Guest}}` gibt *Guest* nur aus, wenn die Variable gar nicht gesetzt ist;
- `{{.title ||= Wanderer}}` setzt die Variable auf *Wanderer*, wenn sie leer oder falsy ist, und gibt sie dann aus;
- `{{.title ??= Wanderer}}` setzt sie nur, wenn sie gar nicht gesetzt ist, und gibt sie dann aus.

Werte können Makros enthalten: `{{.log += -> {{user}}}}`.

Ein Abschnittszähler zum Beispiel am Anfang des User-Prompts (`+=` gibt nichts aus, und `{{trim}}` entfernt die leere
Zeile, die dabei übrig bleibt):

```handlebars
{{.part += 1}}{{trim}}
This is part {{.part}} of the story.
```

<a id="conditionals"></a>

## Bedingungen

```handlebars
{{if presentCharacters}}
  Present: {{presentCharacters}}
{{else}}
  {{user}} is alone.
{{/if}}
```

Die Bedingung kann sein:

| Bedingung | Wahr, wenn |
|---|---|
| ein Makroname - `{{if user}}` | das Makro einen Wert liefert |
| eine Variable - `{{if .mood}}`, `{{if $chapter}}` | die Variable einen Wert hat |
| eine Vorlagenvariable - `{{if sceneSetting}}` | die Variable einen Wert hat |
| ein Vergleich - `{{if .hp > 20}}` | der Vergleich wahr ist |
| beliebiger Text - `{{if yes}}` | immer, außer bei den falsy-Werten |
| Negation - `{{if !user}}`, `{{if !.mood}}` | das Gegenteil zutrifft |

Als falsy gelten ein leerer Wert sowie `0`, `false`, `no`, `off` (in beliebiger Schreibweise). Alles andere ist wahr.

- Die Kurzform `{{if user::text}}` gibt *text* aus, wenn die Bedingung wahr ist.
- Nur der Zweig, der genommen wird, wird ausgewertet: Ein `{{setvar}}` im anderen Zweig findet nicht statt.
- `{{if}}`-Blöcke werden wie Makros mit Geltungsbereich eingerückt entfernt und von Leerraum am Anfang und Ende befreit, sodass sie zur besseren Lesbarkeit eingerückt werden können. `{{#if}}`
  (das [Handlebars-if](templates.md#conditions)) behält den Leerraum bei.
- Ein `{{if}}` ohne `{{/if}}` wird als Text ausgegeben.
<a id="expressions"></a>

## Ausdrücke

`{{eval::expression}}` liefert `true` oder `false`. Verwende es dort, wo du einen Vergleich brauchst, den `{{if}}` nicht leisten kann: auf den Werten
der Vorlage (nicht nur auf Variablen), verknüpft mit `and`, `or` und `not`:

```handlebars
{{eval::povCharacter == "Fiora" and presentCharacters has "Mara"}}
{{if {{eval::.hp < 10 or not .armed}} }}Fiora is in danger.{{/if}}
```

| In einem Ausdruck | Bedeutung |
|---|---|
| `"text"`, `'text'` | Ein Text. **Ein Text steht immer in Anführungszeichen**: Ein Wort ohne Anführungszeichen ist ein Name. |
| `12`, `-3.5`, `true`, `false` | Eine Zahl oder ein Wahrheitswert. |
| `povCharacter`, `presentCharacters`, `sceneSetting`... | Ein Wert der Vorlage, wie in `{{povCharacter}}`. Ein Makro ohne Argumente funktioniert ebenfalls (`user`, `summary`, `lastMessage`). |
| `.mood`, `$chapter` | Eine lokale oder eine globale [Variable](#variables); leer, wenn sie nicht gesetzt ist. |
| `( )` | Gruppierung. |

Vergleiche:

| Operator | Wahr, wenn |
|---|---|
| `==`, `!=` | Gleich, ungleich. Zahlen werden nach ihrem Wert verglichen (`5 == 5.0`), alles andere genau, daher ist `"Fiora" == "fiora"` falsch. |
| `~=` | Gleich, ohne Beachtung der Groß- und Kleinschreibung. |
| `<`, `<=`, `>`, `>=` | Die Zahlen stehen in dieser Reihenfolge. Falsch, wenn eine Seite keine Zahl ist. |
| `contains` | Der Text links enthält den Text rechts, ohne Beachtung der Groß- und Kleinschreibung: `presentCharacters contains "ma"` gilt auch für *Mara*. |
| `has` | Die Liste links, getrennt durch Kommas, Semikolons oder Zeilenumbrüche, enthält den Eintrag rechts, ohne Beachtung der Groß- und Kleinschreibung und der Leerzeichen um die Einträge: `presentCharacters has "Mara"` gilt nicht für *Marati*. |

Verknüpfung: `and` (`&&`), `or` (`||`), `not` (`!`); `not` bindet am stärksten, dann `and`, dann `or`. Ein einzelner Wert ist wahr, außer er ist leer,
`0`, `false`, `no` oder `off`. Makros sind innerhalb eines Textes erlaubt (`"{{user}}"`) und werden zuerst aufgelöst.

Ein ungültiger Ausdruck gibt `Error` aus: ein Syntaxfehler, ein Wort ohne Anführungszeichen, das kein Name ist (`povCharacter == Fiora`), oder ein unbekannter
Name. Alle Namen werden geprüft, auch in dem Teil eines `and` / `or`, der gar nicht erreicht würde, sodass sich kein Tippfehler verstecken kann. In einer
[Lorebook-Bedingung](../lorebooks/entries.md#a-condition-for-an-entry) macht ein `Error` den Eintrag unbenutzbar, und die Vorschau weist darauf hin.

<a id="randomness"></a>

## Zufall

| Makro | Ergebnis |
|---|---|
| `{{random::red::green::blue}}` | Eine der Optionen, jedes Mal eine andere. Auch `{{random:red,green,blue}}` und `{{random}}red, green{{/random}}`. |
| `{{pick::sword::axe::bow}}` | Eine der Optionen, aber für dasselbe Buch und dieselbe Stelle in der Vorlage immer **dieselbe**. Verwende es für Dinge, die gleich bleiben müssen, etwa einen zufällig gewählten Namen. |
| `{{roll::2d6+3}}` | Ein Würfelwurf: `1d20`, `3d4-10`, `d100`; auch `{{roll d100}}`, `{{roll:6}}` (ein sechsseitiger Würfel). Ungültige Würfe ergeben nichts. |

<a id="generation-info"></a>

## Generierungsinfo

| Makro | Ergebnis |
|---|---|
| `{{model}}` | Der Name des [Inferenzanbieters](../inference-providers.md) des Buches. |
| `{{maxContextTokens}}` | Das Kontextlimit in Tokens (Protokoll oder Anbieter, siehe [Limits](../protocols.md#limits)). Alias `{{maxContext}}`. |
| `{{maxResponseTokens}}` | Das Antwortlimit in Tokens. Alias `{{maxResponse}}`. |
| `{{maxPrompt}}` | Kontext minus Antwort: der Platz für den Prompt. |
| `{{lastGenerationType}}` | `normal` für einen neuen Teil, `regenerate`, `swipe` oder `quiet` in Zusammenfassungen. |

<a id="commands"></a>

## Befehle

| Makro | Ergebnis |
|---|---|
| `{{command::name}}`, `{{command::name::argument::argument}}` | Was ein [Befehl](../commands/index.md) antwortet, als Text. Nur ein Befehl, der für Makros gedacht ist, kann verwendet werden (er liest nur; eine Erweiterung gibt das an, zum Beispiel `{{command::character-tracker-map}}` des [Character Tracker](../extensions/character-tracker.md)); jeder andere Name gibt `Error` aus. Ein Befehl, der fehlschlägt, gibt nichts aus. |

Der Befehl wird ausgeführt, wenn die Generierung das Makro erreicht (gar nicht, wenn es in einem Zweig eines `{{if}}` steht, der nicht genommen wird),
und zwar für das Buch, das generiert wird, und nur in den Prompts einer Generierung (dem Benutzer-Prompt, den Lorebook-Einträgen und der Master-
Vorlage); anderswo gibt das Makro nichts aus. Die Antwort wird bei dem Teil gespeichert, an den der neue Teil anschließt: Die nächste
Generierung ab demselben Teil und die anderen Vorlagen derselben Generierung verwenden sie, statt den Befehl erneut auszuführen.
**Neu generieren** und **Swipe** fragen den Befehl erneut ab, ebenso jeder neue Teil, da er an einen neuen letzten Teil anschließt.

<a id="utility"></a>

## Hilfsmittel

| Makro | Ergebnis |
|---|---|
| `{{newline}}`, `{{newline::2}}` | Ein oder mehrere Zeilenumbrüche. |
| `{{space}}`, `{{space::4}}` | Ein oder mehrere Leerzeichen. |
| `{{trim}}` | Entfernt die Zeilenumbrüche um sich herum. Nützlich nach Zeilen, die nur Variablen setzen. |
| `{{noop}}` | Nichts. |
| `{{join::separator::a::b::c}}` | Die Texte nach dem ersten, verbunden mit dem ersten als Trennzeichen dazwischen, in beliebiger Anzahl (auch Makros): `{{join::-::{{user}}::{{scenario}}}}`. Leere Texte werden ausgelassen, sodass ein optionales Makro kein überzähliges Trennzeichen hinterlässt. Die Leerzeichen um ein geschriebenes Argument werden entfernt; für ein Trennzeichen mit Leerzeichen verwende daher ein Makro: `{{join::{{space}}::a::b}}`, `{{join::{{newline}}::a::b}}`. |
| `{{reverse::text}}` | Der umgekehrte Text. |
| `{{// comment}}` | Ein Kommentar, wird entfernt. `{{//}}` ... `{{///}}` kommentiert alles dazwischen aus, Makros eingeschlossen. |
| `\{\{user\}\}` | Gibt `{{user}}` wörtlich aus. |

<a id="sillytavern-only-macros"></a>

## Nur für SillyTavern gedachte Makros

Makros, die nur in SillyTavern-Chats Sinn ergeben – Personas und Felder von Charakterkarten (`{{persona}}`,
`{{personality}}`, `{{charPrompt}}`, `{{mesExamples}}`...), Sequenzen des Instruct-Modus (`{{instructUserPrefix}}`...),
Author's Notes, Swipe-IDs, `{{outlet}}` und Ähnliches –, werden erkannt und geben **nichts** aus, damit importierte World Info
sie nicht in den Prompt trägt. `{{isMobile}}` und `{{hasExtension}}` geben `false` aus.

Ein Makro, das Marginalia nicht kennt:

- mit Argumenten (`{{fooBar::x}}`) wird so ausgegeben, wie es ist, genau wie in SillyTavern;
- ohne Argumente (`{{fooBar}}`) wird als **`Error`** ausgegeben, genauso wie eine unbekannte
  [Vorlagenvariable](templates.md#typos).

}%}
