---
label: Plantillas de prompt
order: 100
---

# Plantillas de prompt

Las plantillas usan la sintaxis de [Handlebars](https://handlebarsjs.com/guide/), ampliada con las
[macros](macros.md) de SillyTavern. Esta página trata las variables que recibe cada plantilla y la parte de la sintaxis que corresponde a Handlebars.

{%{

## Variables

Una variable entre llaves dobles se sustituye por su valor: `{{instructions}}` se convierte en las instrucciones que escribiste para
la parte. Un valor vacío no imprime nada.

<a id="variables-of-each-template"></a>

### Variables de cada plantilla

| Plantilla | Variables |
|---|---|
| **Master Template** | `{{backgroundLore}}` entradas de lorebook activadas (*In Lore Block*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` todos los resúmenes de la rama, `{{annotations}}` las [notas](../books/annotations.md#giving-a-note-to-the-model) que marcaste para dárselas al modelo, para las partes que están en el prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - las instrucciones del turno |
| **Summary Prompt** | `{{text}}` las partes que se van a resumir, `{{backgroundLore}}` el lore activo cuando se escribió la parte resumida |
| **Meta Summary Prompt** | `{{summaryBlocks}}` los resúmenes que se van a fusionar, del más antiguo al más reciente, `{{backgroundLore}}` el lore activo cuando se escribió la parte del metarresumen |
| **Lorebook entry** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Variables disponibles en todas partes

Además de las suyas, toda plantilla puede usar:

| Variable | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Las instrucciones del turno de la parte que se está escribiendo (en un resumen: de la parte resumida). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Los ajustes narrativos del libro. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | El nombre y la descripción del libro. |
| `{{temporary-npcs}}` | Los NPC marcados del libro, cuando la extensión [Temporary NPCs](../extensions/temporary-npcs.md) está instalada. Otras extensiones también pueden añadir variables; las sugerencias las enumeran. |

La ventana de sugerencias (ⓘ) de cada campo de plantilla también las enumera.

<a id="typos"></a>

### Errores tipográficos

Una variable que no existe se imprime como la palabra **`Error`**: `{{instruction}}` (falta la *s*) pone *Error* en
el prompt. Los campos de plantilla (los *Prompts* del libro, *Settings*, las entradas de lorebook) enumeran esos nombres bajo el campo como
*Unknown names (sent to the model as "Error")*. Es solo una advertencia (la plantilla se guarda igualmente), así que corrige los nombres
que enumera. Las variables y las secciones se comprueban en todas partes, también dentro de ramas `{{#if}}` que no se imprimen. Los nombres
usados solo como condición no se señalan, porque no imprimen *Error*: en `{{#if name}}` un nombre desconocido es
falso, y en el `{{if name}}` de SillyTavern se toma como texto sin más, que es verdadero.

<a id="sections"></a>

## Secciones

Una sección imprime su contenido solo cuando la variable tiene un valor. Dentro, `{{.}}` es el valor:

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Con un *Scene Setting* vacío, desaparece la línea entera: las plantillas por defecto lo usan en todas partes, de modo que el prompt
no tiene encabezados vacíos.

Una **sección invertida** imprime su contenido solo cuando la variable está vacía:

```handlebars
{{^povCharacter}}Write from an omniscient narrator's point of view.{{/povCharacter}}
```

<a id="conditions"></a>

## Condiciones

`{{#if}}` con un `{{else}}` opcional:

```handlebars
{{#if presentCharacters}}
Characters present: {{presentCharacters}}
{{else}}
The POV character is alone.
{{/if}}
```

`{{#unless x}}...{{/unless}}` es lo opuesto a `{{#if x}}`. La forma `{{if x}}...{{/if}}` de SillyTavern también funciona y
tiene más opciones (negación, variables, comparaciones); consulta [Conditionals](macros.md#conditionals).

Las macros sin argumentos se pueden usar como variables en secciones y condiciones:

```handlebars
{{#lastMessage}}The story so far ends with: {{.}}{{/lastMessage}}
{{#if summary}}...{{/if}}
```

<a id="comments-and-escaping"></a>

## Comentarios y escape

| Sintaxis | Resultado |
|---|---|
| `{{!-- a comment --}}`, `{{! short comment }}` | Se eliminan de la salida. Úsalos para notas en tus plantillas. |
| `\{{instructions}}` | Imprime `{{instructions}}` literalmente en lugar del valor. |
| `{{{instructions}}}` | Igual que `{{instructions}}`. En Marginalia nada se escapa como HTML, así que `<`, `&` y las comillas se imprimen tal cual. |

El comentario `{{// ...}}` y el escape `\{\{...\}\}` de SillyTavern también funcionan; consulta [Utility](macros.md#utility).

<a id="order-of-evaluation"></a>

## Orden de evaluación

Para una parte generada, las plantillas se procesan en este orden:

1. el **user prompt**;
2. las **entradas de lorebook** que se activaron, en su orden;
3. el **master template**.

Todas comparten un mismo conjunto de [variables](macros.md#variables): un valor establecido con `{{setvar}}` en el user prompt se puede
leer en las entradas de lorebook y en el master template; un valor establecido en una entrada de lorebook es visible para las entradas posteriores y
para el master template, pero no para el user prompt, que ya se procesó.

Los filtros del lorebook ven el user prompt ya procesado, así que una macro en el user prompt puede producir texto que active
entradas.

<a id="what-is-kept-between-parts"></a>

## Qué se conserva entre partes

| | |
|---|---|
| **Variables locales** (`{{setvar}}`, `{{.name}}`) | Se guardan con la parte generada. La parte siguiente empieza con los valores de la última parte de la rama activa, así que cada rama tiene sus propios valores. *Regenerate* vuelve a empezar desde los valores de la parte anterior. |
| **Variables globales** (`{{setglobalvar}}`, `{{$name}}`) | Se guardan con el libro y las comparten todas las ramas. *Regenerate* y borrar una parte no las deshacen. |
| **Resúmenes** | Pueden leer variables, pero sus cambios se descartan. |

`{{pick}}` da el mismo resultado cada vez para el mismo libro, `{{random}}` uno nuevo cada vez.

<a id="writing-your-own-templates"></a>

## Escribir tus propias plantillas

Parte de la predeterminada: abre la ventana de sugerencias y haz clic en **Insert Default Template**, y luego cámbiala. Cosas que conviene conservar:

- el bloque `{{#backgroundLore}}` del master template: sin él, el lorebook no se usa (solo las entradas con
  *Before User Prompt* siguen llegando al modelo);
- el bloque `{{#summaries}}` del master template: sin él, se pierden los resúmenes;
- `{{instructions}}` en el user prompt: sin él, el modelo no ve lo que debe ocurrir;
- `{{text}}` en el summary prompt: sin él, no hay nada que resumir.

}%}
