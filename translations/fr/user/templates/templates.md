---
label: Modèles de prompt
order: 100
---

# Modèles de prompt

Les modèles utilisent la syntaxe [Handlebars](https://handlebarsjs.com/guide/), étendue par les [macros](macros.md) de SillyTavern. Cette page présente les variables que reçoit chaque modèle et la partie Handlebars de la syntaxe.

{%{

## Variables

Une variable entre doubles accolades est remplacée par sa valeur : `{{instructions}}` devient les instructions que vous avez écrites pour
la partie. Une valeur vide n'imprime rien.

<a id="variables-of-each-template"></a>

### Variables de chaque modèle

| Modèle | Variables |
|---|---|
| **Master Template** | `{{backgroundLore}}` entrées de lorebook activées (*In Lore Block*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` tous les résumés de la branche, `{{annotations}}` les [notes](../books/annotations.md#giving-a-note-to-the-model) que vous avez marquées pour être données au modèle, pour les parties présentes dans le prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - les instructions du tour |
| **Summary Prompt** | `{{text}}` les parties à résumer, `{{backgroundLore}}` le lore actif quand la partie résumée a été écrite |
| **Meta Summary Prompt** | `{{summaryBlocks}}` les résumés à fusionner, du plus ancien au plus récent, `{{backgroundLore}}` le lore actif quand la partie du méta-résumé a été écrite |
| **Lorebook entry** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Variables disponibles partout

En plus de ses propres variables, chaque modèle peut utiliser :

| Variable | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Les instructions du tour de la partie en cours d'écriture (pour un résumé : celles de la partie résumée). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Les réglages narratifs du livre. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | Le nom et la description du livre. |
| `{{temporary-npcs}}` | Les PNJ cochés du livre, lorsque l'extension [Temporary NPCs](../extensions/temporary-npcs.md) est installée. D'autres extensions peuvent aussi ajouter des variables ; les astuces les listent. |

La bulle d'astuces (ⓘ) de chaque champ de modèle les liste aussi.

<a id="typos"></a>

### Fautes de frappe

Une variable qui n'existe pas est imprimée sous la forme du mot **`Error`** : `{{instruction}}` (*s* manquant) met *Error* dans
le prompt. Les champs de modèle (*Prompts* du livre, *Settings*, entrées de lorebook) listent de tels noms sous le champ, dans
*Unknown names (sent to the model as "Error")*. Ce n'est qu'un avertissement - le modèle est quand même enregistré - alors corrigez les noms
listés. Les variables et les sections sont vérifiées partout, y compris dans les branches `{{#if}}` qui ne sont pas imprimées. Les noms
utilisés uniquement comme condition ne sont pas signalés, car ils n'impriment pas *Error* : dans `{{#if name}}` un nom inconnu est
faux, dans le `{{if name}}` de SillyTavern il est pris comme du texte simple, ce qui est vrai.

## Sections

Une section n'imprime son contenu que si la variable a une valeur. À l'intérieur, `{{.}}` est la valeur :

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Si *Scene Setting* est vide, toute la ligne disparaît - les modèles par défaut l'utilisent partout, de sorte que le prompt
ne contient pas de titres vides.

Une **section inversée** n'imprime son contenu que si la variable est vide :

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

## Conditions

`{{#if}}` avec un `{{else}}` facultatif :

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}` est l'opposé de `{{#if x}}`. La forme SillyTavern `{{if x}}...{{/if}}` fonctionne aussi et
offre plus d'options (négation, variables, comparaisons), voir [Conditionnelles](macros.md#conditionals).

Les macros sans argument peuvent être utilisées comme des variables dans les sections et les conditions :

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## Commentaires et échappement

| Syntaxe | Résultat |
|---|---|
| `{{!-- a comment --}}`, `{{! short comment }}` | Supprimés de la sortie. Utilisez-les pour des notes dans vos modèles. |
| `\{{instructions}}` | Imprime littéralement `{{instructions}}` au lieu de la valeur. |
| `{{{instructions}}}` | Identique à `{{instructions}}`. Rien n'est échappé en HTML dans Marginalia, donc `<`, `&` et les guillemets sont imprimés tels quels. |

Le commentaire SillyTavern `{{// ...}}` et l'échappement `\{\{...\}\}` fonctionnent aussi, voir [Utilitaires](macros.md#utility).

<a id="order-of-evaluation"></a>

## Ordre d'évaluation

Pour une partie générée, les modèles sont traités dans cet ordre :

1. le **user prompt** ;
2. les **entrées de lorebook** qui ont été activées, dans leur ordre ;
3. le **master template**.

Tous partagent un même ensemble de [variables](macros.md#variables) : une valeur définie avec `{{setvar}}` dans le user prompt peut
être lue dans les entrées de lorebook et dans le master template ; une valeur définie dans une entrée de lorebook est visible des entrées suivantes et
du master template, mais pas du user prompt, qui a déjà été traité.

Les filtres du lorebook voient le user prompt traité : une macro du user prompt peut donc produire du texte qui active
des entrées.

<a id="what-is-kept-between-parts"></a>

## Ce qui est conservé entre les parties

| | |
|---|---|
| **Variables locales** (`{{setvar}}`, `{{.name}}`) | Enregistrées avec la partie générée. La partie suivante démarre avec les valeurs de la dernière partie de la branche active, si bien que chaque branche a ses propres valeurs. *Regenerate* repart des valeurs de la partie précédente. |
| **Variables globales** (`{{setglobalvar}}`, `{{$name}}`) | Enregistrées avec le livre, partagées par toutes les branches. Elles ne sont pas annulées par *Regenerate* ni par la suppression d'une partie. |
| **Résumés** | Peuvent lire les variables, mais leurs modifications sont ignorées. |

`{{pick}}` donne le même résultat à chaque fois pour un même livre, `{{random}}` un nouveau à chaque fois.

<a id="writing-your-own-templates"></a>

## Écrire vos propres modèles

Partez du modèle par défaut : ouvrez la bulle d'astuces et cliquez sur **Insert Default Template**, puis modifiez-le. À conserver :

- le bloc `{{#backgroundLore}}` dans le master template - sans lui, le lorebook n'est pas utilisé (seules les entrées avec
  *Before User Prompt* parviennent encore au modèle) ;
- le bloc `{{#summaries}}` dans le master template - sans lui, les résumés sont perdus ;
- `{{instructions}}` dans le user prompt - sans lui, le modèle ne voit pas ce qui doit se passer ;
- `{{text}}` dans le summary prompt - sans lui, il n'y a rien à résumer.

}%}
