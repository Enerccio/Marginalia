---
label: Generador de nombres
order: 7
---

# Generador de nombres

Ofrece al modelo una forma de pedir nombres en lugar de inventarlos. Los nombres salen de listas de nombres reales (nombres
de pila y apellidos de muchos países, lugares, deidades, monstruos, fármacos, empresas, comidas y más) y una cadena de
Markov crea con ellos otros nuevos, de modo que suenan como los de su categoría sin ser copias de ellos.

La extensión no tiene pantalla propia ni nada que configurar. Otras extensiones ofrecen sus funciones al modelo; por
ahora son el [Lore Generator](lore-generator.md#tools) y el [Arc Outline](arc-outline.md), donde
eliges qué categorías puede usar el modelo (consulta [Herramientas para el modelo](tools.md)); su conjunto es *Name generator*, junto al
*Name provider* del [Name provider](name-provider.md), que entrega nombres reales en lugar de inventados.

![Elección de las categorías de nombres en la ventana Tools del Lore Generator](../../images/tools-dialog.png)

<a id="what-the-model-can-do"></a>

## Qué puede hacer el modelo

| Función | Qué hace |
|---|---|
| `list_name_categories` | Enumera las categorías de nombres; con un `filter`, solo las que tienen sus palabras en el nombre. |
| `generate_names` | Crea hasta 100 nombres nuevos de una categoría. Opcionalmente, con una longitud mínima y máxima. |

Si no se indica una longitud, los nombres son tan largos como suelen serlo los de esa categoría (una categoría de nombres largos de empresas da
nombres largos; una de nombres de pila cortos, nombres cortos). El modelo puede pedir otras longitudes de entre 2 y 30 letras. Una categoría
pequeña puede devolver menos nombres de los pedidos, porque a la cadena se le acaban los nombres distintos. El modelo es libre de
elegir uno de los nombres, cambiarlo o combinar dos de ellos; consulta la indicación del conjunto *Name generator* en la [ventana de herramientas](tools.md#choosing-the-tools).

<a id="commands"></a>

## Comandos

Los mismos nombres están disponibles como [comandos](../commands/index.md), para la línea de comandos y para los [agentes](../agents.md),
que pueden usarlos en sus propios prompts (por ejemplo, para `/generate-lore-entry` del [Lore Generator](lore-generator.md)):

| Comando | Qué hace |
|---|---|
| `/list-name-categories [<filter>]` | Enumera las categorías como una matriz JSON; con un filtro, solo aquellas cuyo nombre contiene todas sus palabras (cada una al principio de una palabra, en cualquier orden y sin distinguir mayúsculas de minúsculas: `chad male` encuentra *Africa - Central Africa - Chad - Male*, pero no *…Female*). |
| `/generate-names category count [min_length [max_length]]` | Crea hasta 100 nombres de la categoría y los devuelve como una matriz JSON. Cada vez salen nombres distintos. |

Ambos se limitan a leer.

<a id="categories"></a>

## Categorías

Hay unas 1270 categorías. Sus nombres indican lo que son:

- **Nombres de pila y apellidos del mundo**, del Onomastikon de Kate Monk: `Europe Western - France - Surnames`,
  `Ancient World - Egypt - Male`, `India - Hindu Gods - Goddesses`. Son varios cientos.
- **Apellidos de 75 países**, los apellidos romanizados del [conjunto de datos de nombres populares por país](https://github.com/sigpwned/popular-names-by-country-dataset)
  (CC0): `Armenia - Surnames`, `Japan - Surnames`, `Kosovo - Surnames`. Son listas pequeñas (de 6 a unos 150 nombres), así que las
  cadenas se quedan cortas y los nombres nuevos se parecen a los reales; si quieres los reales, usa el
  [Name provider](name-provider.md).
- **Listas de otras colecciones**: dioses, ángeles, demonios, ciudades y estados antiguos, emperadores, planetas (fantasygen),
  Corpora (animales, tarot, nombres de Tolkien, casas de Juego de Tronos, fármacos, hospitales, tejidos, piedras preciosas, lenguajes
  de programación...) y markov-namegen-lib (Pokemon, dragones, cócteles, bancos, topónimos romanos...).

<a id="groups"></a>

### Grupos

Unas 170 entradas son **grupos** de categorías. Reúnen las muchas listas pequeñas de un idioma, de modo que puedes pedir
`German - Male` en lugar de escoger entre *Germany - Germanic - Male*, *Germany - Biblical - Male*, *Austria - First names - Male*
y las demás. Aparecen en la lista como cualquier categoría, y un grupo es un solo elemento en la [ventana de herramientas](tools.md). Los grupos:

- **Por idioma**, cada uno como `- Male`, `- Female` y `- Surnames` donde existen esas listas: alemán, francés, español (los
  apellidos incluyen los de Latinoamérica), italiano, portugués, neerlandés, escandinavo, fínico, báltico, irlandés, escocés, galés, celta (todos
  ellos), eslavo occidental, oriental y meridional, griego, húngaro, rumano, albanés, caucásico, túrquico, persa, árabe, judío, hindú
  (las cuatro listas alfabéticas de nombres masculinos en una sola), surasiático, del Sudeste Asiático, malayo-indonesio, polinesio y las regiones
  africanas (occidental, oriental, austral, septentrional y central). `Chinese`, `Japanese`, `Korean` y `Vietnamese` tienen `- Surnames`.
- **Cualquier género**: `<Language> - Forenames` (`German - Forenames`, `Spanish - Forenames`, `Celtic - Forenames`...) toma las listas masculinas
  y femeninas del idioma y sus listas de nombres válidos para ambos géneros, de modo que una llamada devuelve nombres de hombre y de mujer mezclados
  (las proporciones siguen los tamaños de las listas; en general, entre la mitad y las tres cuartas partes son de hombre). El chino, el japonés, el coreano y el vietnamita
  también lo tienen. Los idiomas en los que la mezcla quedaría desequilibrada (túrquico, surasiático, África occidental y austral, malayo-indonesio) solo tienen los
  grupos masculino y femenino.
- **Del pasado**: anglosajón, germánico medieval, inglés medieval, antiguo Oriente Próximo.
- **Nativos americanos**: `Native American - Male`, `- Female` y `- Surnames` (las categorías del norte de América del Onomastikon:
  apache, sioux, iroqués, cheroqui, inuit...) y lo mismo para Centroamérica y Sudamérica (azteca, maya, inca, amazónico).
- **Otros**: `English - Surnames` (patronímicos, oficios, lugares...), `Saints`, `Deities`, `Fantasy Creatures`, `Game of Thrones Houses`.

Para cada nombre, la extensión primero elige al azar una de las categorías del grupo y luego crea el nombre con la
cadena de esa categoría (con sus longitudes habituales). Así, un nombre suena a un solo pueblo e idioma en vez de a una mezcla de todos,
y una sola llamada devuelve nombres de varios. Las listas de los países, que están divididas por origen o por letra, se eligen según
su tamaño (una lista de 600 nombres sale más a menudo que una de 10); en los grupos de idiomas y países enteros (túrquico,
caucásico, báltico, polinesio, las regiones africanas, nativos americanos...) cada miembro tiene la misma probabilidad. Las fuentes de algunos
grupos son escasas y en parte traducciones al inglés (*Calf-Woman*), así que los nombres salen toscos.
Un grupo es una línea en `name-groups.json` (los miembros y cómo se eligen); consulta el [README del plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md#groups).

Cada categoría tiene una cadena de la longitud que mejor le iba (las listas cortas reciben cadenas cortas, que repiten menos
los originales) y las longitudes que suelen tener sus nombres. Las listas en sí no forman parte de Marginalia: solo las probabilidades,
así que los nombres originales no se pueden extraer de la extensión. Algunas de las fuentes tienen licencias propias; consulta el
[README del plugin](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md).

<a id="usage"></a>

## Uso

Carga la extensión en *Admin → Extensions*. Se aplica a la siguiente generación; las extensiones que la usan la encuentran cuando está
cargada, también si se instala después de ellas o si se descarga y se vuelve a instalar: no hace falta reiniciar el Lore
Generator. Sin ella ni los demás conjuntos, el Lore Generator no tiene el botón *Tools*.
