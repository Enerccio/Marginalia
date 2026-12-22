---
label: Prompt-Vorlagen
order: 100
---

# Prompt-Vorlagen

Vorlagen verwenden die [Handlebars](https://handlebarsjs.com/guide/)-Syntax, erweitert um die [Makros](macros.md) von SillyTavern. Diese Seite behandelt die Variablen, die jede Vorlage erhält, und den Handlebars-Teil der Syntax.

{%{

<a id="variables"></a>

## Variablen

Eine Variable in doppelten geschweiften Klammern wird durch ihren Wert ersetzt: `{{instructions}}` wird zu den Anweisungen, die du für den Abschnitt geschrieben hast. Ein leerer Wert gibt nichts aus.

<a id="variables-of-each-template"></a>

### Variablen der einzelnen Vorlagen

| Vorlage | Variablen |
|---|---|
| **Hauptvorlage** | `{{backgroundLore}}` aktivierte Lorebook-Einträge (*Im Lore-Block*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` alle Zusammenfassungen des Zweigs, `{{annotations}}` die [Notizen](../books/annotations.md#giving-a-note-to-the-model), die du markiert hast, um sie dem Modell zu geben, für die Abschnitte im Prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` – die Anweisungen für den Zug |
| **Summary Prompt** | `{{text}}` die zusammenzufassenden Abschnitte, `{{backgroundLore}}` Lore, die aktiv war, als der zusammengefasste Abschnitt geschrieben wurde |
| **Meta Summary Prompt** | `{{summaryBlocks}}` die zusammenzuführenden Zusammenfassungen, die ältesten zuerst, `{{backgroundLore}}` Lore, die aktiv war, als der Abschnitt der Meta-Zusammenfassung geschrieben wurde |
| **Lorebook-Eintrag** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Überall verfügbare Variablen

Neben ihren eigenen Variablen kann jede Vorlage Folgendes verwenden:

| Variable | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Die Anweisungen für den Zug des Abschnitts, der gerade geschrieben wird (bei einer Zusammenfassung: des zusammengefassten Abschnitts). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Die Erzähleinstellungen des Buchs. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | Name und Beschreibung des Buchs. |
| `{{temporary-npcs}}` | Die markierten NPCs des Buchs, wenn die Erweiterung [Temporary NPCs](../extensions/temporary-npcs.md) installiert ist. Auch andere Erweiterungen können Variablen hinzufügen; die Hinweise listen sie auf. |

Das Hinweis-Popover (ⓘ) jedes Vorlagenfelds listet sie ebenfalls auf.

<a id="typos"></a>

### Tippfehler

Eine Variable, die nicht existiert, wird als das Wort **`Error`** ausgegeben: `{{instruction}}` (das *s* fehlt) setzt *Fehler* in den Prompt. Die Vorlagenfelder (*Prompts* des Buchs, *Einstellungen*, Lorebook-Einträge) listen solche Namen unter dem Feld als *Unknown names (sent to the model as "Error")* auf. Das ist nur eine Warnung – die Vorlage wird trotzdem gespeichert –, korrigiere also die aufgelisteten Namen. Variablen und Abschnitte werden überall geprüft, auch innerhalb von `{{#if}}`-Zweigen, die nicht ausgegeben werden. Namen, die nur als Bedingung verwendet werden, werden nicht gemeldet, weil sie nicht *Fehler* ausgeben: In `{{#if name}}` ist ein unbekannter Name falsch, im SillyTavern-`{{if name}}` wird er als einfacher Text aufgefasst, was wahr ist.

<a id="sections"></a>

## Abschnitte

Ein Abschnitt gibt seinen Inhalt nur aus, wenn die Variable einen Wert hat. Darin ist `{{.}}` der Wert:

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Bei einem leeren *Schauplatz der Szene* verschwindet die ganze Zeile – die Standardvorlagen nutzen das überall, damit der Prompt keine leeren Überschriften enthält.

Ein **invertierter Abschnitt** gibt seinen Inhalt nur aus, wenn die Variable leer ist:

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

<a id="conditions"></a>

## Bedingungen

`{{#if}}` mit einem optionalen `{{else}}`:

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}` ist das Gegenteil von `{{#if x}}`. Die SillyTavern-Form `{{if x}}...{{/if}}` funktioniert ebenfalls und bietet mehr Möglichkeiten (Verneinung, Variablen, Vergleiche), siehe [Bedingungen](macros.md#conditionals).

Makros ohne Argumente lassen sich wie Variablen in Abschnitten und Bedingungen verwenden:

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## Kommentare und Maskierung

| Syntax | Ergebnis |
|---|---|
| `{{!-- a comment --}}`, `{{! short comment }}` | Wird aus der Ausgabe entfernt. Nutze sie für Notizen in deinen Vorlagen. |
| `\{{instructions}}` | Gibt `{{instructions}}` wörtlich statt des Werts aus. |
| `{{{instructions}}}` | Wie `{{instructions}}`. In Marginalia wird nichts HTML-maskiert, daher werden `<`, `&` und Anführungszeichen unverändert ausgegeben. |

Der SillyTavern-Kommentar `{{// ...}}` und die Maskierung `\{\{...\}\}` funktionieren ebenfalls, siehe [Utility](macros.md#utility).

<a id="order-of-evaluation"></a>

## Reihenfolge der Auswertung

Für einen generierten Abschnitt werden die Vorlagen in dieser Reihenfolge verarbeitet:

1. der **User Prompt**;
2. die **Lorebook-Einträge**, die aktiviert wurden, in ihrer Reihenfolge;
3. die **Hauptvorlage**.

Alle teilen sich einen gemeinsamen Satz von [Variablen](macros.md#variables): Ein Wert, der im User Prompt mit `{{setvar}}` gesetzt wurde, kann in Lorebook-Einträgen und in der Hauptvorlage gelesen werden; ein Wert, der in einem Lorebook-Eintrag gesetzt wurde, ist für spätere Einträge und die Hauptvorlage sichtbar, nicht aber für den User Prompt, der bereits verarbeitet wurde.

Lorebook-Filter sehen den verarbeiteten User Prompt, daher kann ein Makro im User Prompt Text erzeugen, der Einträge aktiviert.

<a id="what-is-kept-between-parts"></a>

## Was zwischen den Abschnitten erhalten bleibt

| | |
|---|---|
| **Lokale Variablen** (`{{setvar}}`, `{{.name}}`) | Werden mit dem generierten Abschnitt gespeichert. Der nächste Abschnitt beginnt mit den Werten des letzten Abschnitts des aktiven Zweigs, sodass jeder Zweig seine eigenen Werte hat. *Neu generieren* beginnt wieder mit den Werten des vorherigen Abschnitts. |
| **Globale Variablen** (`{{setglobalvar}}`, `{{$name}}`) | Werden mit dem Buch gespeichert und von allen Zweigen geteilt. Sie werden weder durch *Neu generieren* noch durch das Löschen eines Abschnitts rückgängig gemacht. |
| **Zusammenfassungen** | Können Variablen lesen, ihre Änderungen werden aber verworfen. |

`{{pick}}` liefert für dasselbe Buch jedes Mal dasselbe Ergebnis, `{{random}}` jedes Mal ein neues.

<a id="writing-your-own-templates"></a>

## Eigene Vorlagen schreiben

Gehe von der Standardvorlage aus: Öffne das Hinweis-Popover und klicke auf **Standardvorlage einfügen**, dann ändere sie. Das solltest du beibehalten:

- den `{{#backgroundLore}}`-Block in der Hauptvorlage – ohne ihn wird das Lorebook nicht verwendet (nur Einträge mit *Vor dem Benutzerprompt* erreichen das Modell weiterhin);
- den `{{#summaries}}`-Block in der Hauptvorlage – ohne ihn gehen Zusammenfassungen verloren;
- `{{instructions}}` im User Prompt – ohne es sieht das Modell nicht, was geschehen soll;
- `{{text}}` im Summary Prompt – ohne es gibt es nichts zusammenzufassen.

}%}
