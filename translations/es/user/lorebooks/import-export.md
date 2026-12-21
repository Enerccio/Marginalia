---
label: Importar y exportar
order: 80
---

# Importar y exportar

<a id="exporting"></a>

## Exportar

Selecciona el lorebook en el editor y pulsa el botón de **exportación** (icono de archivo, *Exportar lorebook*). El navegador descarga
`<lorebook name>.json` con:

- el lorebook y **todos sus sublorebooks** (de todos los niveles), con sus nombres, descripción, estado de activación y etiquetas;
- cada entrada con su contenido, nota, orden, filtro, modo de inserción, etiquetas y etiquetas negativas.

Úsalo para guardar una copia, para compartir un mundo con otros usuarios o para trasladarlo a otra instalación. Los datos que
las [extensiones](../extensions/index.md) guardan en un lorebook o en una entrada también están en el archivo, y la importación los restaura.
Las revisiones de entradas de la extensión [Lorebook VCS](../extensions/lorebook-vcs.md) pertenecen a las entradas antiguas y no aparecen
en las entradas que crea la importación; la extensión tiene su propia exportación para ellas.

<a id="exporting-for-sillytavern"></a>

### Exportar para SillyTavern

El botón de **exportación** abre un menú con dos opciones: **Exportar lorebook** (el archivo anterior) y **Exportar a SillyTavern**,
que descarga el lorebook como un archivo de world info de SillyTavern que este puede importar. Es lo contrario de la
[importación](#importing-sillytavern-world-info):

| Marginalia | SillyTavern |
|---|---|
| *Nombre de la entrada* | Título / memo (`comment`) |
| *Contenido*, *Orden*, *Activado* | Contenido, orden, desactivada |
| Sin filtro | Entrada constante (🔵) |
| Filtro *Texto* | Una clave principal |
| *Palabras clave (cualquiera)* | Una clave principal por cada palabra clave |
| *Palabras clave (todas)* | La primera palabra clave es la clave principal; las demás son claves secundarias con la lógica *AND ALL* |
| *Expresión regular* | Una clave escrita como `/pattern/flags` |
| *En el bloque de lore* | Posición *before character definitions* |
| *Antes del prompt de usuario* | Posición *at depth* 1 |
| Etiquetas | Filtro de personajes (por nombre); las etiquetas negativas solo cuando la entrada no tiene etiquetas (*exclude*) |

Los **sublorebooks se fusionan**: el archivo tiene primero las entradas del lorebook y después las de sus sublorebooks, ya que
SillyTavern no tiene lorebooks dentro de lorebooks. Lo que no tiene equivalente en SillyTavern se omite: la *Nota* de una
entrada, las etiquetas negativas cuando van junto con etiquetas y los datos de las extensiones. SillyTavern busca las claves en el chat reciente; consulta
[lo que funciona de otra manera](#what-works-differently) para el sentido contrario.

!!! warning
Las expresiones regulares se escriben con la sintaxis de Java. SillyTavern usa JavaScript, así que las expresiones sencillas funcionan, pero
lo que es exclusivo de Java (cuantificadores posesivos, clases `\p{...}`) no produce coincidencias allí.
!!!

<a id="importing-a-marginalia-lorebook"></a>

## Importar un lorebook de Marginalia

1. Pulsa el botón de **Importar** (icono de archivo) y elige **Importar lorebook de Marginalia**.
2. Sube un archivo exportado desde Marginalia.

La importación siempre crea lorebooks **nuevos** (el lorebook y sus sublorebooks, con la misma estructura), incluso cuando
ya tienes lorebooks con los mismos nombres. El lorebook importado queda seleccionado en el editor. Las etiquetas se emparejan por
nombre con las que ya tienes, o se crean.

También se pueden importar archivos de versiones anteriores de Marginalia (un único lorebook sin sublorebooks).

!!!
Los lorebooks también viajan dentro de las [copias de seguridad de libros](../books/backups.md). Al restaurar o clonar una copia de seguridad se puede enlazar con lorebooks
que ya tienes en lugar de crear copias; consulta [Restaurar una copia de seguridad](../books/backups.md#restoring-a-backup).
!!!

<a id="importing-a-lorebook-another-user-shares"></a>

## Importar un lorebook que comparte otro usuario

**Importar de otro usuario**, en el menú de importación, muestra los lorebooks que otros usuarios [comparten](lorebooks.md#sharing-a-lorebook), con
su nombre, autor y descripción; abre una fila para leer las entradas y pulsa **Importar** para obtener una copia privada. Solo se incluyen los
sublorebooks que el autor comparte. A diferencia de la importación de un archivo, no hay que exportar ni enviar nada: al autor le basta con
marcar **Compartir con otros usuarios**.

<a id="importing-an-archive-of-text-files"></a>

## Importar un archivo comprimido de archivos de texto

1. Pulsa el botón de **Importar** y elige **Importar desde un archivo comprimido**.
2. Sube un archivo `.zip` con archivos `.md` (Markdown).
3. Revisa los **nombres de las entradas** en la tabla, cámbialos si quieres y pulsa **Importar**.

![La ventana para subir el archivo comprimido](../../images/archive-lorebook-upload.png)

![Los nombres de las entradas antes de la importación](../../images/archive-entry-names.png)

Marginalia crea un lorebook nuevo con el nombre del archivo (sin `.zip`) con **una entrada por cada archivo `.md`**. Los
archivos se toman en el orden de sus nombres, comparando como números los números que contienen (`2.md` va antes que
`10.md`), también en las carpetas del archivo comprimido; las entradas reciben el *Orden* 1, 2, 3... en esa secuencia. El archivo entero es el
*Contenido*. Se omiten los demás archivos, las carpetas, los archivos ocultos (`.name`) y la carpeta `__MACOSX` de los archivos comprimidos creados en un Mac.

Los **Nombres de las entradas** se rellenan a partir de, por este orden:

1. un archivo `names.txt` en la raíz del archivo comprimido: un nombre por línea, la primera línea para el primer archivo `.md` según el
   orden anterior, y así sucesivamente (una línea vacía deja ese archivo para la regla siguiente; las líneas sobrantes se ignoran). Úsalo para dar nombre
   a muchos archivos a la vez, por ejemplo desde un script;
2. el primer encabezado del archivo (`# Chapter 1` da *Chapter 1*);
3. el nombre del archivo sin `.md`.

La tabla del cuadro de diálogo muestra el resultado, y puedes escribir encima de cualquier nombre.

A continuación, la importación muestra su progreso. **Detener** la finaliza después de la entrada que se está guardando: el lorebook conserva las entradas que
ya se habían importado (la importación no se deshace), y un mensaje indica cuántos de los archivos se importaron.

Las entradas se importan **desactivadas**: no tienen filtro, así que, activadas, se enviarían con cada solicitud, cosa que
difícilmente se quiere con un libro entero de capítulos. Activa las que necesites, con un filtro o con [etiquetas](entries.md#tags);
la **Edición masiva** es la forma rápida de hacerlo con muchas entradas.

Si lo que quieres es meter esos mismos archivos en una historia como partes, consulta [Importar en el libro](../books/story-editor.md#importing-into-the-book).
<a id="importing-sillytavern-world-info"></a>

## Importar world info de SillyTavern

1. Haga clic en el botón **import** y elija **Importar desde SillyTavern**.
2. Suba el archivo de world info (`.json`) exportado desde SillyTavern.
3. En **Cambiar nombres**, añada los nombres que quiera cambiar, si los hay (véase más abajo), y haga clic en **Importar**.

Marginalia crea un nuevo lorebook con el nombre del world info (o el del archivo) y convierte cada entrada:

| SillyTavern | Marginalia |
|---|---|
| Título / memo (`comment`) | *Nombre de la entrada* (la primera clave cuando no hay título) |
| Content | *Contenido*: las macros como `{%{{{user}}}%}` y `{%{{{char}}}%}` siguen funcionando, véase [macros](../templates/macros.md) |
| Order | *Orden* |
| Disabled | *Activado* sin marcar |
| Constant (🔵), o sin claves | siempre activa (sin filtro) |
| Claves primarias, claves secundarias opcionales con su lógica | un filtro, véase más abajo |
| Case-sensitive, match whole words | incorporado en el filtro |
| Posición *before / after character definitions*, *example messages* | *En el bloque de lore* |
| Posición *author's note* (top / bottom), *at depth* | *Antes del prompt de usuario* |
| Character filter | etiquetas (o etiquetas negativas para *exclude*), por nombre de personaje y etiqueta |

**Las claves se convierten en filtros.** Una única clave simple se convierte en un filtro *Texto* (`dragon`). Todo lo demás (varias claves,
claves secundarias (*AND ANY*, *AND ALL*, *NOT ANY*, *NOT ALL*), claves escritas como `/regex/`, coincidencia que distingue mayúsculas
o de palabras completas) se convierte en un único filtro *Expresión regular* que hace lo mismo. Por ejemplo, las claves `dragon`, `wyrm` con la clave secundaria
`fire` (*AND ANY*) pasan a ser:

```
(?s)^(?=.*(?:\Qdragon\E|\Qwyrm\E))(?=.*(?:\Qfire\E))
```

No necesita leer estas expresiones; edítelas solo si sabe de expresiones regulares.

<a id="renaming-characters"></a>

### Cambiar el nombre de los personajes

Un world info escrito para la historia de otra persona suele tener los personajes adecuados con los nombres equivocados. La ventana **Cambiar nombres**
que se abre tras la subida los cambia durante la importación. Cada fila es un nombre antiguo y su nombre nuevo: elija el
nombre antiguo en la lista (los títulos, claves y nombres de personajes encontrados en el archivo) o escríbalo, y luego escriba el nombre nuevo.
**Añadir cambio de nombre** añade una fila, la cruz quita una. <kbd>Enter</kbd> en un campo importa.

Un nombre antiguo se sustituye dondequiera que aparezca como palabra completa, con cualquier combinación de mayúsculas y minúsculas: `Alice`, `alice` y `Alice's` pasan a ser el nombre
nuevo, `Malice` se queda como está y `ALICE` pasa a ser el nombre nuevo en mayúsculas. Los cambios de nombre afectan al nombre del lorebook y a los
nombres, claves (también dentro de claves `/regex/`), contenidos y filtros de personaje de las entradas. Todos los cambios se hacen a la vez,
así que dos personajes pueden intercambiar sus nombres.

Con **Informar al modelo de los cambios de nombre** marcado (es lo predeterminado), el lorebook recibe una entrada más por cada cambio de nombre, llamada
algo así como `Alice → Beatrice`, que dice que antes Beatrice se llamaba Alice y que una mención de Alice se refiere a Beatrice. Su
filtro son los dos nombres (*Palabras clave (cualquiera)*), así que entra siempre que cualquiera de los dos esté en la petición, por ejemplo cuando
partes anteriores de la historia todavía usan el nombre antiguo o el modelo conoce al personaje por el original. Elimine estas
entradas cuando ya nada use el nombre antiguo.

Deje la lista vacía para importar el archivo tal como está.

<a id="what-works-differently"></a>

### Qué funciona de otra manera

Los ajustes de SillyTavern que no tienen equivalente en Marginalia se enumeran en la **Nota** de la entrada, por ejemplo
*Imported from SillyTavern, not supported: probability 50%, inclusion group "weather".* Son estos:

- probability, inclusion groups, sticky, cooldown y delay: la entrada simplemente está activa siempre que coincide;
- la inserción *at depth*: en su lugar, la entrada va antes del prompt de usuario.

La mayor diferencia es **con qué se comparan las claves**. SillyTavern examina el chat reciente. Marginalia las compara con
la [petición de la parte que se está escribiendo](entries.md#filters) (su escena, personajes e instrucciones), y una entrada importada
empieza exactamente con eso (su **Activation Context** es *Instrucciones*), de modo que una entrada que SillyTavern activaba porque
un nombre aparecía en los últimos mensajes se activa en Marginalia solo cuando usted menciona el nombre en el turno. Para obtener lo que
hace SillyTavern, ponga el **Activation Context** de la entrada en *Instrucciones y partes de la historia*, y en **Partes**
el número de partes más recientes que se deben examinar, véase [Buscar en la historia](entries.md#looking-into-the-story). La activación recursiva (entradas que activan otras entradas)
tampoco la establece la importación: actívela con la **scan depth** del lorebook, véase
[Entradas traídas por otras entradas](entries.md#entries-brought-in-by-other-entries).

Después de importar, repase las entradas y decida cuáles deben estar siempre activas, cuáles conservan sus filtros y
cuáles se manejan mejor con [etiquetas](entries.md#tags).
