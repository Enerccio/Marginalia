---
label: Prompt-Vorlagen
order: 100
---

# Prompt-Vorlagen

Vorlagen verwenden die [Handlebars](https://handlebarsjs.com/guide/)-Syntax, erweitert um SillyTavern-
[Makros](macros.md). Diese Seite behandelt die Variablen, die jede Vorlage erhält, und den Handlebars-Teil der Syntax.

{%{

<a id="variables"></a>

## Variablen

Eine Variable in doppelten geschweiften Klammern wird durch ihren Wert ersetzt: `{{instructions}}` wird zu den Anweisungen, die Sie für
den Abschnitt geschrieben haben. Ein leerer Wert gibt nichts aus.

<a id="variables-of-each-template"></a>

### Variablen der einzelnen Vorlagen

| Vorlage | Variablen |
|---|---|
| **Hauptvorlage** | `{{backgroundLore}}` aktivierte Lorebook-Einträge (*Im Lore-Block*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` alle Zusammenfassungen des Zweigs, `{{annotations}}` die [Notizen](../books/annotations.md#giving-a-note-to-the-model), die Sie markiert haben, um sie dem Modell zu geben, für die Abschnitte im Prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - die Anweisungen des Turns |
| **Summary Prompt** | `{{text}}` die zusammenzufassenden Abschnitte, `{{backgroundLore}}` die Lore, die aktiv war, als der zusammengefasste Abschnitt geschrieben wurde |
| **Meta Summary Prompt** | `{{summaryBlocks}}` die zusammenzuführenden Zusammenfassungen, die ältesten zuerst, `{{backgroundLore}}` die Lore, die aktiv war, als der Abschnitt der Meta-Zusammenfassung geschrieben wurde |
| **Lorebook entry** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Überall verfügbare Variablen

Neben ihren eigenen Variablen kann jede Vorlage Folgendes verwenden:

| Variable | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Die Turn-Anweisungen des Abschnitts, der gerade geschrieben wird (bei einer Zusammenfassung: des zusammengefassten Abschnitts). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Die Erzähleinstellungen des Buches. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | Name und Beschreibung des Buches. |
| `{{temporary-npcs}}` | Die angehakten NPCs des Buches, wenn die Erweiterung [Temporary NPCs](../extensions/temporary-npcs.md) installiert ist. Auch andere Erweiterungen können Variablen hinzufügen; die Hinweise listen sie auf. |

Das Hinweis-Popover (ⓘ) jedes Vorlagenfelds listet sie ebenfalls auf.

<a id="typos"></a>

### Tippfehler

Eine Variable, die nicht existiert, wird als das Wort **`Error`** ausgegeben: `{{instruction}}` (das *s* fehlt) schreibt *Error* in
den Prompt. Die Vorlagenfelder (die *Prompts* des Buches, die *Einstellungen*, Lorebook-Einträge) listen solche Namen unter dem Feld auf als
*Unknown names (sent to the model as "Error")*. Es ist nur eine Warnung - die Vorlage wird trotzdem gespeichert -, korrigieren Sie also die Namen,
die dort stehen. Variablen und Abschnitte werden überall geprüft, auch innerhalb von `{{#if}}`-Zweigen, die nicht ausgegeben werden. Namen,
die nur als Bedingung verwendet werden, werden nicht gemeldet, weil sie nicht *Error* ausgeben: In `{{#if name}}` ist ein unbekannter Name
falsch, im SillyTavern-`{{if name}}` wird er als einfacher Text aufgefasst, was wahr ist.

<a id="sections"></a>

## Abschnitte

Ein Abschnitt gibt seinen Inhalt nur aus, wenn die Variable einen Wert hat. Darin ist `{{.}}` der Wert:

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Bei einem leeren *Schauplatz der Szene* verschwindet die ganze Zeile - die Standardvorlagen verwenden das überall, damit der Prompt
keine leeren Überschriften enthält.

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

`{{#unless x}}...{{/unless}}` ist das Gegenteil von `{{#if x}}`. Die SillyTavern-Form `{{if x}}...{{/if}}` funktioniert ebenfalls und
bietet mehr Möglichkeiten (Verneinung, Variablen, Vergleiche), siehe [Conditionals](macros.md#conditionals).

Makros ohne Argumente können wie Variablen in Abschnitten und Bedingungen verwendet werden:

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## Kommentare und Maskierung

| Syntax | Ergebnis |
|---|---|
| `{{!-- a comment --}}`, `{{! short comment }}` | Wird aus der Ausgabe entfernt. Verwenden Sie sie für Notizen in Ihren Vorlagen. |
| `\{{instructions}}` | Gibt `{{instructions}}` buchstäblich statt des Werts aus. |
| `{{{instructions}}}` | Dasselbe wie `{{instructions}}`. In Marginalia wird nichts HTML-maskiert, daher werden `<`, `&` und Anführungszeichen unverändert ausgegeben. |

Der SillyTavern-Kommentar `{{// ...}}` und die Maskierung `\{\{...\}\}` funktionieren ebenfalls, siehe [Utility](macros.md#utility).

<a id="order-of-evaluation"></a>

## Reihenfolge der Auswertung

Für einen erzeugten Abschnitt werden die Vorlagen in dieser Reihenfolge verarbeitet:

1. der **User Prompt**;
2. die **Lorebook-Einträge**, die aktiviert wurden, in ihrer Reihenfolge;
3. die **Hauptvorlage**.

Alle teilen sich einen Satz [Variablen](macros.md#variables): Ein Wert, der im User Prompt mit `{{setvar}}` gesetzt wird, kann
in Lorebook-Einträgen und in der Hauptvorlage gelesen werden; ein Wert, der in einem Lorebook-Eintrag gesetzt wird, ist für spätere Einträge und
die Hauptvorlage sichtbar, aber nicht für den User Prompt, der bereits verarbeitet wurde.

Lorebook-Filter sehen den verarbeiteten User Prompt, daher kann ein Makro im User Prompt Text erzeugen, der Einträge
aktiviert.

<a id="what-is-kept-between-parts"></a>

## Was zwischen Abschnitten erhalten bleibt

| | |
|---|---|
| **Lokale Variablen** (`{{setvar}}`, `{{.name}}`) | Werden mit dem erzeugten Abschnitt gespeichert. Der nächste Abschnitt beginnt mit den Werten des letzten Abschnitts des aktiven Zweigs, sodass jeder Zweig seine eigenen Werte hat. *Neu generieren* beginnt wieder mit den Werten des vorherigen Abschnitts. |
| **Globale Variablen** (`{{setglobalvar}}`, `{{$name}}`) | Werden mit dem Buch gespeichert und von allen Zweigen geteilt. Sie werden durch *Neu generieren* oder das Löschen eines Abschnitts nicht rückgängig gemacht. |
| **Zusammenfassungen** | Können Variablen lesen, aber ihre Änderungen werden verworfen. |

`{{pick}}` liefert für dasselbe Buch jedes Mal dasselbe Ergebnis, `{{random}}` jedes Mal ein neues.

<a id="writing-your-own-templates"></a>

## Eigene Vorlagen schreiben

Beginnen Sie mit der Standardvorlage: Öffnen Sie das Hinweis-Popover und klicken Sie auf **Standardvorlage einfügen**, und ändern Sie sie dann. Was erhalten bleiben sollte:

- der Block `{{#backgroundLore}}` in der Hauptvorlage - ohne ihn wird das Lorebook nicht verwendet (nur Einträge mit
  *Vor dem Benutzerprompt* erreichen das Modell noch);
- der Block `{{#summaries}}` in der Hauptvorlage - ohne ihn gehen Zusammenfassungen verloren;
- `{{instructions}}` im User Prompt - ohne es sieht das Modell nicht, was geschehen soll;
- `{{text}}` im Summary Prompt - ohne es gibt es nichts zusammenzufassen.

}%}
