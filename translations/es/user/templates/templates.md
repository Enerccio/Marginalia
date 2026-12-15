---
label: Prompt templates
order: 100
---

# Plantillas de prompt

Las plantillas usan la sintaxis de [Handlebars](https://handlebarsjs.com/guide/), ampliada con [macros](macros.md) de SillyTavern. Esta página trata las variables que recibe cada plantilla y la parte de Handlebars de la sintaxis.

{%{

## Variables

Una variable entre dobles llaves se reemplaza por su valor: `{{instructions}}` se convierte en las instrucciones que escribiste para la parte. Un valor vacío no imprime nada.

<a id="variables-of-each-template"></a>

### Variables de cada plantilla

| Plantilla | Variables |
|---|---|
| **Plantilla principal** | `{{backgroundLore}}` entradas de lorebook activadas (*En el bloque de lore*), `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}`, `{{summaries}}` todos los resúmenes de la rama, `{{annotations}}` las [notas](../books/annotations.md#giving-a-note-to-the-model) que marcaste para dárselas al modelo, para las partes del prompt |
| **User Prompt** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}` - las instrucciones del turno |
| **Summary Prompt** | `{{text}}` las partes que resumir, `{{backgroundLore}}` el lore activo cuando se escribió la parte resumida |
| **Meta Summary Prompt** | `{{summaryBlocks}}` los resúmenes que fusionar, del más antiguo al más reciente, `{{backgroundLore}}` el lore activo cuando se escribió la parte del metarresumen |
| **Lorebook entry** | `{{sceneSetting}}`, `{{povCharacter}}`, `{{presentCharacters}}`, `{{instructions}}`, `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` |

<a id="variables-available-everywhere"></a>

### Variables disponibles en todas partes

Además de las suyas, cada plantilla puede usar:

| Variable | |
|---|---|
| `{{povCharacter}}`, `{{sceneSetting}}`, `{{presentCharacters}}`, `{{instructions}}` | Las instrucciones del turno de la parte que se está escribiendo (para un resumen: de la parte resumida). |
| `{{narrativePov}}`, `{{narrativeTense}}`, `{{style}}` | Los ajustes narrativos del libro. |
| `{{manuscriptName}}`, `{{manuscriptDescription}}` | El nombre y la descripción del libro. |
| `{{temporary-npcs}}` | Los PNJ marcados del libro, cuando la extensión [Temporary NPCs](../extensions/temporary-npcs.md) está instalada. Otras extensiones también pueden añadir variables; las sugerencias las enumeran. |

La ventana emergente de sugerencias (ⓘ) de cada campo de plantilla también las enumera.

<a id="typos"></a>

### Erratas

Una variable que no existe se imprime como la palabra **`Error`**: `{{instruction}}` (falta la *s*) pone *Error* en el prompt. Los campos de plantilla (los *Prompts* del libro, los *Ajustes*, las entradas de lorebook) enumeran esos nombres bajo el campo como *Unknown names (sent to the model as "Error")*. Es solo una advertencia (la plantilla se guarda igualmente), así que corrige los nombres que enumera. Las variables y las secciones se comprueban en todas partes, también dentro de ramas `{{#if}}` que no se imprimen. Los nombres usados solo como condición no se señalan, porque no imprimen *Error*: en `{{#if name}}` un nombre desconocido es falso, en el `{{if name}}` de SillyTavern se toma como texto plano, lo que es verdadero.

<a id="sections"></a>

## Secciones

Una sección imprime su contenido solo cuando la variable tiene un valor. Dentro, `{{.}}` es el valor:

```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```

Con una *Ambientación de la escena* vacía, desaparece toda la línea; las plantillas predeterminadas lo usan en todas partes, de modo que el prompt no tiene encabezados vacíos.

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

`{{#unless x}}...{{/unless}}` es lo contrario de `{{#if x}}`. La forma de SillyTavern `{{if x}}...{{/if}}` también funciona y tiene más opciones (negación, variables, comparaciones); véase [Condicionales](macros.md#conditionals).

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

El comentario `{{// ...}}` y el escape `\{\{...\}\}` de SillyTavern también funcionan; véase [Utilidades](macros.md#utility).

<a id="order-of-evaluation"></a>

## Orden de evaluación

Para una parte generada, las plantillas se procesan en este orden:

1. el **user prompt**;
2. las **entradas de lorebook** que se activaron, en su orden;
3. la **plantilla principal**.

Todas comparten un mismo conjunto de [variables](macros.md#variables): un valor establecido con `{{setvar}}` en el user prompt se puede leer en las entradas de lorebook y en la plantilla principal; un valor establecido en una entrada de lorebook es visible para las entradas posteriores y para la plantilla principal, pero no para el user prompt, que ya fue procesado.

Los filtros del lorebook ven el user prompt procesado, así que una macro del user prompt puede producir texto que active entradas.

<a id="what-is-kept-between-parts"></a>

## Qué se conserva entre partes

| | |
|---|---|
| **Variables locales** (`{{setvar}}`, `{{.name}}`) | Se guardan con la parte generada. La siguiente parte empieza con los valores de la última parte de la rama activa, de modo que cada rama tiene sus propios valores. *Regenerar* vuelve a empezar desde los valores de la parte anterior. |
| **Variables globales** (`{{setglobalvar}}`, `{{$name}}`) | Se guardan con el libro, compartidas por todas las ramas. *Regenerar* o eliminar una parte no las deshace. |
| **Resúmenes** | Pueden leer variables, pero sus cambios se descartan. |

`{{pick}}` da el mismo resultado cada vez para el mismo libro, `{{random}}` uno nuevo cada vez.

<a id="writing-your-own-templates"></a>

## Escribir tus propias plantillas

Parte de la predeterminada: abre la ventana emergente de sugerencias y pulsa **Insertar la plantilla predeterminada**, y luego cámbiala. Cosas que conservar:

- el bloque `{{#backgroundLore}}` de la plantilla principal: sin él, el lorebook no se usa (solo las entradas con *Antes del prompt de usuario* siguen llegando al modelo);
- el bloque `{{#summaries}}` de la plantilla principal: sin él, se pierden los resúmenes;
- `{{instructions}}` en el user prompt: sin él, el modelo no ve lo que debe suceder;
- `{{text}}` en el summary prompt: sin él, no hay nada que resumir.

}%}
