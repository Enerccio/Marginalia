---
label: Modèles de prompt
order: 100
---

# Modèles de prompt

Les modèles utilisent la syntaxe [Handlebars](https://handlebarsjs.com/guide/), étendue par les
[macros](macros.md) de SillyTavern. Cette page présente les variables que reçoit chaque modèle et la partie Handlebars de la syntaxe.

{%{

## Variables

Une variable entre doubles accolades est remplacée par sa valeur : `{{instructions}}` devient les instructions que vous avez écrites pour
la partie. Une valeur vide n'imprime rien.

<a id="variables-of-each-template"></a>

### Variables de chaque modèle

| Modèle | Variables |
|---|---|
| **Modèle principal** | `{{backgroundLore}}` entrées de lorebook activées (*Dans le bloc de lore*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` tous les résumés de la branche, `{{annotations}}` les [notes](../books/annotations.md#giving-a-note-to-the-model) que vous avez marquées pour les donner au modèle, pour les parties présentes dans le prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - les instructions du tour |
| **Summary Prompt** | `{{text}}` les parties à résumer, `{{backgroundLore}}` le lore actif quand la partie résumée a été écrite |
| **Meta Summary Prompt** | `{{summaryBlocks}}` les résumés à fusionner, les plus anciens d'abord, `{{backgroundLore}}` le lore actif quand la partie du méta-résumé a été écrite |
| **Entrée de lorebook** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Variables disponibles partout

En plus de ses propres variables, chaque modèle peut utiliser :

| Variable | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Les instructions du tour de la partie en cours d'écriture (pour un résumé : de la partie résumée). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Les réglages narratifs du livre. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | Le nom et la description du livre. |
| `{{temporary-npcs}}` | Les PNJ cochés du livre, quand l'extension [Temporary NPCs](../extensions/temporary-npcs.md) est installée. D'autres extensions peuvent aussi ajouter des variables ; les indications les listent. |

La fenêtre d'indications (ⓘ) de chaque champ de modèle les liste aussi.

<a id="typos"></a>

### Fautes de frappe

Une variable qui n'existe pas est imprimée sous la forme du mot **`Error`** : `{{instruction}}` (*s* manquant) met *Error* dans
le prompt. Les champs de modèle (*Prompts* du livre, *Paramètres*, entrées de lorebook) listent ces noms sous le champ sous la forme
*Unknown names (sent to the model as "Error")*. Ce n'est qu'un avertissement - le modèle est quand même enregistré - corrigez donc les noms
qu'il liste. Les variables et les sections sont vérifiées partout, y compris dans les branches `{{#if}}` qui ne sont pas imprimées. Les noms
utilisés seulement comme condition ne sont pas signalés, car ils n'impriment pas *Error* : dans `{{#if name}}` un nom inconnu est
faux, dans le `{{if name}}` de SillyTavern il est pris comme du texte simple, ce qui est vrai.

## Sections

Une section n'imprime son contenu que si la variable a une valeur. À l'intérieur, `{{.}}` est la valeur :

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Avec un *Cadre de la scène* vide, toute la ligne disparaît - les modèles par défaut l'utilisent partout, de sorte que le prompt
n'a pas de titres vides.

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

`{{#unless x}}...{{/unless}}` est l'inverse de `{{#if x}}`. La forme SillyTavern `{{if x}}...{{/if}}` fonctionne aussi et
offre plus d'options (négation, variables, comparaisons), voir [Conditionnelles](macros.md#conditionals).

Les macros sans arguments peuvent être utilisées comme des variables dans les sections et les conditions :

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## Commentaires et échappement

| Syntaxe | Résultat |
|---|---|
| `{{!-- a comment --}}`, `{{! short comment }}` | Retirés de la sortie. Utilisez-les pour des notes dans vos modèles. |
| `\{{instructions}}` | Imprime `{{instructions}}` littéralement au lieu de la valeur. |
| `{{{instructions}}}` | Comme `{{instructions}}`. Rien n'est échappé en HTML dans Marginalia, de sorte que `<`, `&` et les guillemets sont imprimés tels quels. |

Le commentaire `{{// ...}}` et l'échappement `\{\{...\}\}` de SillyTavern fonctionnent aussi, voir [Utilitaires](macros.md#utility).

<a id="order-of-evaluation"></a>

## Ordre d'évaluation

Pour une partie générée, les modèles sont traités dans cet ordre :

1. le **user prompt** ;
2. les **entrées de lorebook** qui ont été activées, dans leur ordre ;
3. le **modèle principal**.

Tous partagent un même jeu de [variables](macros.md#variables) : une valeur définie avec `{{setvar}}` dans le user prompt peut
être lue dans les entrées de lorebook et dans le modèle principal ; une valeur définie dans une entrée de lorebook est visible des entrées suivantes et
du modèle principal, mais pas du user prompt, qui a déjà été traité.

Les filtres du lorebook voient le user prompt traité, de sorte qu'une macro dans le user prompt peut produire du texte qui active
des entrées.

<a id="what-is-kept-between-parts"></a>

## Ce qui est conservé entre les parties

| | |
|---|---|
| **Variables locales** (`{{setvar}}`, `{{.name}}`) | Enregistrées avec la partie générée. La partie suivante démarre avec les valeurs de la dernière partie de la branche active, de sorte que chaque branche a ses propres valeurs. *Régénérer* repart des valeurs de la partie précédente. |
| **Variables globales** (`{{setglobalvar}}`, `{{$name}}`) | Enregistrées avec le livre, partagées par toutes les branches. Elles ne sont pas annulées par *Régénérer* ni par la suppression d'une partie. |
| **Résumés** | Peuvent lire les variables, mais leurs modifications sont écartées. |

`{{pick}}` donne le même résultat à chaque fois pour le même livre, `{{random}}` un nouveau à chaque fois.

<a id="writing-your-own-templates"></a>

## Écrire vos propres modèles

Partez du modèle par défaut : ouvrez la fenêtre d'indications et cliquez sur **Insérer le modèle par défaut**, puis modifiez-le. À conserver :

- le bloc `{{#backgroundLore}}` dans le modèle principal - sans lui, le lorebook n'est pas utilisé (seules les entrées avec
  *Avant le prompt utilisateur* parviennent encore au modèle) ;
- le bloc `{{#summaries}}` dans le modèle principal - sans lui, les résumés sont perdus ;
- `{{instructions}}` dans le user prompt - sans lui, le modèle ne voit pas ce qui doit se passer ;
- `{{text}}` dans le summary prompt - sans lui, il n'y a rien à résumer.

}%}
