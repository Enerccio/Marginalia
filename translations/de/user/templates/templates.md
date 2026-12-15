---
label: Prompt templates
order: 100
---

# Prompt templates

Templates verwenden die Syntax von [Handlebars](https://handlebarsjs.com/guide/), erweitert um die
[Makros](macros.md) von SillyTavern. Diese Seite behandelt die Variablen, die jedes Template erhält, und den Handlebars-Teil der Syntax.

{%{

<a id="variables"></a>

## Variablen

Eine Variable in doppelten geschweiften Klammern wird durch ihren Wert ersetzt: `{{instructions}}` wird zu den Anweisungen, die Sie für
den Teil geschrieben haben. Ein leerer Wert gibt nichts aus.

<a id="variables-of-each-template"></a>

### Variablen der einzelnen Templates

| Template | Variablen |
|---|---|
| **Master Template** | `{{backgroundLore}}` aktivierte Lorebook-Einträge (*In Lore Block*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` alle Zusammenfassungen der Verzweigung, `{{annotations}}` die [Notizen](../books/annotations.md#giving-a-note-to-the-model), die Sie markiert haben, um sie dem Modell zu geben, für die Teile im Prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - die Turn-Anweisungen |
| **Summary Prompt** | `{{text}}` die zusammenzufassenden Teile, `{{backgroundLore}}` Lore, die aktiv war, als der zusammengefasste Teil geschrieben wurde |
| **Meta Summary Prompt** | `{{summaryBlocks}}` die zusammenzuführenden Zusammenfassungen, älteste zuerst, `{{backgroundLore}}` Lore, die aktiv war, als der Teil der Meta-Zusammenfassung geschrieben wurde |
| **Lorebook entry** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Überall verfügbare Variablen

Neben den eigenen Variablen kann jedes Template Folgendes verwenden:

| Variable | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Die Turn-Anweisungen des Teils, der geschrieben wird (bei einer Zusammenfassung: des zusammengefassten Teils). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Die Erzähleinstellungen des Buches. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | Der Name und die Beschreibung des Buches. |
| `{{temporary-npcs}}` | Die angehakten NPCs des Buches, wenn die Erweiterung [Temporary NPCs](../extensions/temporary-npcs.md) installiert ist. Auch andere Erweiterungen können Variablen hinzufügen; die Hinweise listen sie auf. |

Auch das Hinweis-Popover (ⓘ) jedes Template-Feldes listet sie auf.

<a id="typos"></a>

### Tippfehler

Eine Variable, die nicht existiert, wird als das Wort **`Error`** ausgegeben: `{{instruction}}` (fehlendes *s*) setzt *Error* in
den Prompt. Die Template-Felder (*Prompts* des Buches, *Settings*, Lorebook-Einträge) listen solche Namen unter dem Feld als
*Unknown names (sent to the model as "Error")* auf. Das ist nur eine Warnung - das Template wird trotzdem gespeichert -, korrigieren Sie also die Namen,
die sie nennt. Variablen und Abschnitte werden überall geprüft, auch in `{{#if}}`-Zweigen, die nicht ausgegeben werden. Namen,
die nur als Bedingung verwendet werden, werden nicht gemeldet, weil sie nicht *Error* ausgeben: In `{{#if name}}` ist ein unbekannter Name
falsch, im SillyTavern-`{{if name}}` wird er als einfacher Text genommen, was wahr ist.

<a id="sections"></a>

## Abschnitte

Ein Abschnitt gibt seinen Inhalt nur aus, wenn die Variable einen Wert hat. Darin ist `{{.}}` der Wert:

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Bei einer leeren *Scene Setting* verschwindet die ganze Zeile - die Standard-Templates verwenden das überall, damit der Prompt
keine leeren Überschriften hat.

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
| `{{!-- a comment --}}`, `{{! short comment }}` | Wird aus der Ausgabe entfernt. Verwenden Sie sie für Notizen in Ihren Templates. |
| `\{{instructions}}` | Gibt `{{instructions}}` wörtlich statt des Wertes aus. |
| `{{{instructions}}}` | Dasselbe wie `{{instructions}}`. In Marginalia wird nichts HTML-maskiert, sodass `<`, `&` und Anführungszeichen unverändert ausgegeben werden. |

Der SillyTavern-Kommentar `{{// ...}}` und die Maskierung `\{\{...\}\}` funktionieren ebenfalls, siehe [Utility](macros.md#utility).

<a id="order-of-evaluation"></a>

## Reihenfolge der Auswertung

Für einen generierten Teil werden die Templates in dieser Reihenfolge verarbeitet:

1. der **User Prompt**;
2. die **Lorebook-Einträge**, die aktiviert wurden, in ihrer Reihenfolge;
3. das **Master Template**.

Alle teilen sich einen Satz [Variablen](macros.md#variables): Ein Wert, der im User Prompt mit `{{setvar}}` gesetzt wird, kann
in Lorebook-Einträgen und im Master Template gelesen werden; ein in einem Lorebook-Eintrag gesetzter Wert ist für spätere Einträge und
das Master Template sichtbar, aber nicht für den User Prompt, der bereits verarbeitet wurde.

Lorebook-Filter sehen den verarbeiteten User Prompt, sodass ein Makro im User Prompt Text erzeugen kann, der Einträge
aktiviert.

<a id="what-is-kept-between-parts"></a>

## Was zwischen Teilen erhalten bleibt

| | |
|---|---|
| **Lokale Variablen** (`{{setvar}}`, `{{.name}}`) | Werden mit dem generierten Teil gespeichert. Der nächste Teil beginnt mit den Werten des letzten Teils der aktiven Verzweigung, sodass jede Verzweigung ihre eigenen Werte hat. *Regenerate* beginnt wieder mit den Werten des Teils davor. |
| **Globale Variablen** (`{{setglobalvar}}`, `{{$name}}`) | Werden mit dem Buch gespeichert und von allen Verzweigungen geteilt. Sie werden durch *Regenerate* oder das Löschen eines Teils nicht rückgängig gemacht. |
| **Zusammenfassungen** | Können Variablen lesen, aber ihre Änderungen werden verworfen. |

`{{pick}}` liefert für dasselbe Buch jedes Mal dasselbe Ergebnis, `{{random}}` jedes Mal ein neues.

<a id="writing-your-own-templates"></a>

## Eigene Templates schreiben

Gehen Sie vom Standard aus: Öffnen Sie das Hinweis-Popover, klicken Sie auf **Insert Default Template** und ändern Sie es dann. Das sollten Sie beibehalten:

- den Block `{{#backgroundLore}}` im Master Template - ohne ihn wird das Lorebook nicht verwendet (nur Einträge mit
  *Before User Prompt* erreichen das Modell noch);
- den Block `{{#summaries}}` im Master Template - ohne ihn gehen Zusammenfassungen verloren;
- `{{instructions}}` im User Prompt - ohne sie sieht das Modell nicht, was geschehen soll;
- `{{text}}` im Summary Prompt - ohne sie gibt es nichts zusammenzufassen.

}%}
