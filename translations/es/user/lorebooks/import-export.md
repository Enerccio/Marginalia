---
label: Importar y exportar
order: 80
---

# Importar y exportar

<a id="exporting"></a>

## Exportar

Selecciona el lorebook en el editor y haz clic en el botón de **exportación** (icono de archivo, *Exportar lorebook*). El navegador descarga
`<lorebook name>.json` con:

- el lorebook y **todos sus sublorebooks** (de todos los niveles), con sus nombres, descripción, estado de activación y etiquetas;
- cada entrada con su contenido, [versión corta](entries.md#short-versions), nota, orden, filtro, modo de inserción, etiquetas y etiquetas negativas.

Sirve para conservar una copia, para compartir un mundo con otros usuarios o para llevarlo a otra instalación. Los datos que las
[extensiones](../extensions/index.md) guardan en un lorebook o en una entrada también van en el archivo, y la importación los restaura.
Las revisiones de entradas de la extensión [Lorebook VCS](../extensions/lorebook-vcs.md) pertenecen a las entradas antiguas y no aparecen
en las entradas que crea la importación; la extensión tiene su propia exportación para ellas.

<a id="exporting-for-sillytavern"></a>

### Exportar para SillyTavern

El botón de **exportación** abre un menú: **Exportar lorebook** (el archivo anterior), **Exportar a Markdown**
([un archivo para leer](#exporting-as-markdown)) y **Exportar a SillyTavern**, que descarga el lorebook como un archivo de world info de SillyTavern que este puede importar. Es lo inverso de la
[importación](#importing-sillytavern-world-info):

| Marginalia | SillyTavern |
|---|---|
| *Nombre de la entrada* | Título / memo (`comment`) |
| *Contenido*, *Orden*, *Activado* | Contenido, orden, desactivada |
| Sin filtro | Entrada constante (🔵) |
| Filtro *Texto* | Una clave primaria |
| *Palabras clave (cualquiera)* | Una clave primaria por cada palabra clave |
| *Palabras clave (todas)* | La primera palabra clave es la clave primaria, las demás son claves secundarias con la lógica *AND ALL* |
| *Expresión regular* | Una clave escrita como `/pattern/flags` |
| *En el bloque de lore* | Posición *before character definitions* |
| *Antes del prompt de usuario* | Posición *at depth* 1 |
| Etiquetas | Filtro de personaje (por nombre); las etiquetas negativas solo cuando la entrada no tiene etiquetas (*exclude*) |

Los **sublorebooks se fusionan**: el archivo contiene primero las entradas del lorebook y después las de sus sublorebooks, ya que
SillyTavern no tiene lorebooks dentro de lorebooks. Lo que SillyTavern no tiene con qué representar se omite: la *Nota* de una
entrada, las etiquetas negativas junto con etiquetas, los datos de las extensiones. SillyTavern busca las claves en el chat reciente; consulta
[qué funciona de otra manera](#what-works-differently) para el sentido contrario.

!!! warning
A regular expression is written in the Java syntax. SillyTavern uses JavaScript, so simple expressions work, but
something Java-only (possessive quantifiers, `\p{...}` classes) does not match there.
!!!

<a id="exporting-as-markdown"></a>

### Exportar a Markdown

**Exportar a Markdown** en el menú del botón de **exportación** genera un único archivo de texto, `<lorebook name>.md`, para leer, imprimir o dárselo a
alguien que no tiene Marginalia. No se puede volver a importar como lorebook con su configuración; para eso usa **Exportar lorebook**.
Una ventana pide:

- **Límite de clasificación del contenido**: la [clasificación de contenido](lorebooks.md#content-ratings) más alta que entra en el archivo. Vacío significa que
  se exporta todo.
- **Incluir sublorebooks**: si los sublorebooks, de todos sus niveles, siguen al lorebook en el archivo (aparece cuando tiene alguno).

El archivo tiene un encabezado para el lorebook, uno para cada entrada en su orden y uno para cada sección con nombre de una entrada. Bajo
el encabezado de una entrada van su filtro, etiquetas y etiquetas negativas, su nota y su contenido tal como lo escribiste, con las
[macros](../templates/macros.md) sin cambios. Los encabezados dentro de un contenido se bajan de nivel para que queden bajo el encabezado de su
entrada. Los lorebooks y las entradas desactivados aparecen en el archivo, marcados como *Desactivado*. Las imágenes se omiten.

Con un límite, todo lo que tenga una clasificación superior desaparece del archivo sin dejar rastro:

- un sublorebook por encima del límite, con sus entradas y todos los sublorebooks que cuelgan de él (también uno que otro lorebook incluya);
- una entrada por encima del límite, o una cuyas secciones estén todas por encima;
- una sección por encima del límite. El filtro, las etiquetas y la nota de su entrada también se omiten, ya que pueden revelar de qué trata la sección.

Los nombres y las descripciones de lo que se queda se exportan tal cual, así que comprueba que no mencionen lo que quieres dejar fuera. Un
lorebook que por sí mismo tiene una clasificación superior al límite no se puede exportar con él.

<a id="importing-a-marginalia-lorebook"></a>

## Importar un lorebook de Marginalia

1. Haz clic en el botón de **importación** (icono de archivo) y elige **Importar lorebook de Marginalia**.
2. Sube un archivo exportado desde Marginalia.

La importación siempre crea lorebooks **nuevos** (el lorebook y sus sublorebooks, con la misma estructura), incluso cuando
ya tienes lorebooks con los mismos nombres. El lorebook importado queda seleccionado en el editor. Las etiquetas se emparejan por
nombre con tus etiquetas existentes, o se crean.

También se pueden importar archivos de versiones anteriores de Marginalia (un solo lorebook sin sublorebooks).

!!!
Los lorebooks también viajan dentro de las [copias de seguridad de libros](../books/backups.md). Al restaurar o clonar una copia de seguridad se puede enlazar con lorebooks
que ya tienes en lugar de crear copias; consulta [Restaurar una copia de seguridad](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Importar un lorebook que comparte otro usuario

**Importar de otro usuario** en el menú de importación muestra los lorebooks que otros usuarios [comparten](lorebooks.md#sharing-a-lorebook) con
su nombre, autor y descripción; abre una fila para leer las entradas y haz clic en **Importar** para obtener una copia privada. Solo se incluyen los
sublorebooks que el autor comparte. A diferencia de la importación de un archivo, no hace falta exportar nada ni enviarlo: el autor solo
marca **Compartir con otros usuarios**.

<a id="importing-an-archive-of-text-files"></a>

## Importar un archivo comprimido de archivos de texto

1. Haz clic en el botón de **importación** y elige **Importar desde un archivo comprimido**.
2. Sube un archivo `.zip` con archivos `.md` (Markdown).
3. Revisa los **nombres de las entradas** en la tabla y cámbialos si quieres; después haz clic en **Importar**.

![La ventana para subir el archivo comprimido](../../images/archive-lorebook-upload.png)

![Los nombres de las entradas antes de la importación](../../images/archive-entry-names.png)

Marginalia crea un lorebook nuevo con el nombre del archivo (sin `.zip`) con **una entrada por cada archivo `.md`**. Los
archivos se toman en el orden de sus nombres, comparando como números los números que hay dentro de los nombres (`2.md` va antes que
`10.md`), también en las carpetas del archivo comprimido; las entradas reciben el *Orden* 1, 2, 3... en esa secuencia. Todo el archivo es el
*Contenido*. Los demás archivos, las carpetas, los archivos ocultos (`.name`) y la carpeta `__MACOSX` de los archivos comprimidos creados en un Mac se omiten.

Los **nombres de las entradas** se rellenan a partir de, en este orden:

1. un archivo `names.txt` en la raíz del archivo comprimido: un nombre por línea, la primera línea para el primer archivo `.md` en el
   orden indicado antes, y así sucesivamente (una línea vacía deja ese archivo para la regla siguiente; las líneas sobrantes se ignoran). Sirve para poner nombre a
   muchos archivos a la vez, por ejemplo desde un script;
2. el primer encabezado del archivo (`# Chapter 1` da *Chapter 1*);
3. el nombre del archivo sin `.md`.

La tabla del cuadro de diálogo muestra el resultado, y puedes escribir encima de cualquier nombre.

Después la importación muestra su progreso. **Detener** la termina tras la entrada que se está guardando: el lorebook conserva las entradas que
ya se importaron (la importación no se deshace), y un mensaje indica cuántos archivos se importaron.

Las entradas se importan **desactivadas**: no tienen filtro, así que, de estar activadas, se enviarían con cada solicitud, algo que
difícilmente se quiere con un libro entero de capítulos. Activa las que necesites, con un filtro o [etiquetas](entries.md#tags):
**Edición masiva** es la forma rápida de hacerlo con muchas entradas.

Para poner los mismos archivos en una historia como partes, consulta [Importar en el libro](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## Importar el world info de SillyTavern

1. Haz clic en el botón **Importar** y elige **Importar desde SillyTavern**.
2. Sube el archivo de world info (`.json`) exportado desde SillyTavern.
3. En **Cambiar nombres**, añade los nombres que quieras cambiar, si hay alguno (más abajo se explica), y haz clic en **Importar**.

Marginalia crea un lorebook nuevo con el nombre del world info (o del archivo) y convierte cada entrada:

| SillyTavern | Marginalia |
|---|---|
| Título / memo (`comment`) | *Nombre de la entrada* (la primera clave cuando no hay título) |
| Contenido | *Contenido* - las macros como `{%{{{user}}}%}` y `{%{{{char}}}%}` siguen funcionando, consulta las [macros](../templates/macros.md) |
| Orden | *Orden* |
| Desactivada | *Activado* sin marcar |
| Constante (🔵), o sin claves | siempre activa (sin filtro) |
| Claves principales, claves secundarias opcionales con su lógica | un filtro, véase más abajo |
| Distinguir mayúsculas, coincidir con palabras completas | integrado en el filtro |
| Posición *antes / después de las definiciones del personaje*, *mensajes de ejemplo* | *En el bloque de lore* |
| Posición *nota del autor* (arriba / abajo), *en profundidad* | *Antes del prompt de usuario* |
| Filtro de personajes | etiquetas (o etiquetas negativas para *excluir*), por nombre de personaje y etiqueta |

**Las claves se convierten en filtros.** Una única clave simple se convierte en un filtro de *Texto* (`dragon`). Todo lo demás (varias claves,
claves secundarias (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), claves escritas como `/regex/`, coincidencia que distingue mayúsculas o de palabra completa)
se convierte en un único filtro de *Expresión regular* que hace lo mismo. Por ejemplo, las claves `dragon`, `wyrm` con la clave secundaria
`fire` (*AND ANY*) se convierten en:

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

No necesitas leer estas expresiones; edítalas solo si conoces las expresiones regulares.

<a id="renaming-characters"></a>

### Cambiar el nombre de los personajes

El world info escrito para la historia de otra persona suele tener los personajes correctos con los nombres equivocados. La ventana **Cambiar nombres**
que se abre tras subir el archivo los modifica durante la importación. Cada fila contiene un nombre antiguo y su nombre nuevo: elige el
nombre antiguo de la lista (los títulos, claves y nombres de personaje que se encuentran en el archivo) o escríbelo, y luego escribe el nombre nuevo.
**Añadir cambio de nombre** añade una fila, y la cruz elimina una. Pulsar <kbd>Enter</kbd> en un campo importa.

Un nombre antiguo se sustituye siempre que aparezca como palabra completa, sin distinguir mayúsculas: `Alice`, `alice` y `Alice's` pasan a ser el nuevo
nombre, `Malice` se queda igual, y `ALICE` pasa a ser el nuevo nombre en mayúsculas. Los cambios afectan al nombre del lorebook y a los
nombres, claves (también dentro de las claves `/regex/`), contenidos y filtros de personaje de las entradas. Todos los cambios se hacen a la vez,
así que dos personajes pueden intercambiar sus nombres.

Con **Informar al modelo de los cambios de nombre** marcado (el valor predeterminado), el lorebook recibe una entrada más por cada cambio de nombre, llamada
como `Alice → Beatrice`, que dice que Beatrice se llamaba antes Alice y que una mención de Alice significa Beatrice. Su
filtro son los dos nombres (*Palabras clave (cualquiera)*), de modo que entra en juego siempre que cualquiera de los dos nombres aparezca en la petición, por ejemplo cuando
las partes anteriores de la historia todavía usan el nombre antiguo o el modelo conoce al personaje por el original. Elimina estas
entradas cuando ya nada use el nombre antiguo.

Deja la lista vacía para importar el archivo tal cual.

<a id="what-works-differently"></a>

### Qué funciona de otra manera

Los ajustes de SillyTavern sin equivalente en Marginalia se enumeran en la **Nota** de la entrada, por ejemplo
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Son estos:

- probabilidad, grupos de inclusión, sticky, cooldown y delay: la entrada simplemente está activa siempre que coincide;
- la inserción *en profundidad*: la entrada va en su lugar antes del prompt de usuario.

La mayor diferencia es **con qué se comparan las claves**. SillyTavern analiza el chat reciente. Marginalia compara las claves con
la [petición de la parte que se está escribiendo](entries.md#filters) (su escena, personajes e instrucciones), y una entrada importada
empieza con exactamente eso (su **Activation Context** es *Instrucciones*), así que una entrada que SillyTavern activaba porque
un nombre aparecía en los últimos mensajes se activa en Marginalia solo cuando mencionas el nombre en el turno. Para obtener lo que hace
SillyTavern, cambia el **Activation Context** de la entrada a *Instrucciones y partes de la historia* y **Partes** al
número de las partes más recientes que se deben revisar, consulta [Mirar dentro de la historia](entries.md#looking-into-the-story). La activación recursiva (entradas que activan otras entradas)
tampoco la configura la importación: actívala con la **scan depth** del lorebook, consulta
[Entradas introducidas por otras entradas](entries.md#entries-brought-in-by-other-entries).

Después de importar, repasa las entradas y decide cuáles deben estar siempre activas, cuáles conservan sus filtros y
cuáles es mejor gestionar con [etiquetas](entries.md#tags).
