---
label: Proveedor de nombres
order: 6
---

# Proveedor de nombres

Da al modelo nombres reales entre los que elegir en lugar de inventarlos: los nombres de pila y apellidos más comunes de muchos
países. Mientras que el [Generador de nombres](name-generator.md) crea nombres nuevos que solo suenan como una categoría, esta
extensión entrega nombres que existen, cada uno con la grafía original junto a la romanizada: `Satō` y `佐藤`.

La extensión no tiene pantalla propia ni nada que configurar. Otras extensiones ofrecen sus funciones al modelo: el
[Generador de lore](lore-generator.md#tools) y el [Esquema de arco](arc-outline.md), donde eliges qué listas puede
usar el modelo. Su conjunto es *Name provider* en la [ventana de herramientas](tools.md), junto al de *Name generator*, y puedes
marcar listas de ambos, de uno de ellos o de ninguno.

<a id="what-the-model-can-do"></a>

## Qué puede hacer el modelo

| Función | Qué hace |
|---|---|
| `list_real_name_lists` | Muestra las listas de nombres; con un `filter`, solo las que tienen sus palabras en el nombre. |
| `pick_real_names` | Elige al azar hasta 100 nombres distintos de una lista. Cada nombre es un par: el nombre romanizado y el original. |

Una lista con menos nombres de los pedidos los devuelve todos. Al modelo se le indica (consulta la sugerencia del conjunto *Name provider*
en la [ventana de herramientas](tools.md#choosing-the-tools)) que elija un nombre entre los que recibe y que lo escriba tal como se le devolvió, con el original
al lado cuando convenga a la ambientación; puede combinar un nombre de pila con un apellido del mismo país.

<a id="commands"></a>

## Comandos

Los mismos nombres están disponibles como [comandos](../commands/index.md), para la línea de comandos y para los [agentes](../agents.md),
que pueden usarlos en sus propios prompts (por ejemplo, para `/generate-lore-entry` del [Generador de lore](lore-generator.md)):

| Comando | Qué hace |
|---|---|
| `/list-real-name-lists [<filter>]` | Muestra las listas como un array JSON; con un filtro, solo aquellas cuyo nombre tiene todas sus palabras (cada una al principio de una palabra, en cualquier orden, sin distinguir mayúsculas de minúsculas). |
| `/pick-real-names list count` | Elige al azar hasta 100 nombres de la lista y los devuelve como un array JSON de pares: el nombre romanizado y el original. |

Ambos solo leen.

<a id="lists"></a>

## Listas

Hay unas 180 listas, llamadas `<Country> - Surnames` y `<Country> - Forenames`: apellidos de 75 países y nombres de pila de
106 (`Japan - Surnames`, `Czechia - Forenames`, `Kosovo - Surnames`). Los nombres de pila de ambos géneros están en una misma lista. Una lista tiene
desde 5 hasta unos 150 nombres, los más comunes del país. Los nombres no se crean de nuevo: el nombre que recibes es un nombre que
lleva gente real.

Unas pocas decenas de entradas son **grupos** de listas por idioma: `<Language> - Forenames` y `<Language> - Surnames` para el español
(18 países), el portugués, el francés, el alemán, el inglés, el árabe, las lenguas eslavas occidentales, orientales y meridionales, las germánicas septentrionales, las nórdicas, las urálicas,
las bálticas, las túrquicas, el persa, el chino, las del sur de Asia, las del sudeste asiático, las caucásicas, el albanés y el rumano (donde existen tales listas). Aparecen
como cualquier otra lista y son un solo elemento en la [ventana de herramientas](tools.md). Cada nombre de un grupo se elige de una de sus listas
tomada al azar, cada país con la misma probabilidad, de modo que una petición de 20 nombres obtiene nombres de varios países, nunca el mismo nombre
dos veces. Los países donde se hablan varios idiomas (Bélgica, Luxemburgo, Malta, Andorra) no están en ningún grupo. Un grupo es una
línea en `name-groups.json`, consulta el [README del plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-provider/README.md#groups).

Los datos son el [conjunto de datos de nombres populares por país](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0), que
los toma de las listas de Wikipedia de los apellidos más comunes y los nombres de pila más populares. Los nombres escritos en
alfabetos no latinos (chino, japonés, coreano, árabe, cirílico...) tienen una romanización, ya sea la de la fuente o
una hecha mediante traducción automática, así que revisa la grafía cuando sea importante.

<a id="usage"></a>

## Uso

Carga la extensión en *Admin → Extensions*. Se aplica a la siguiente generación, también cuando se instala después de las
extensiones que la usan o cuando se descarga y se vuelve a instalar. Sin ella y sin los demás conjuntos no hay botón
*Tools*.
