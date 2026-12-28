---
label: Guion gráfico
order: 32
---

# Guion gráfico

Convierte escenas de tu historia en clips de vídeo. El modelo escribe un guion a partir de las partes que elijas y después lo divide en clips de hasta unos cinco segundos, cada uno con un prompt para un modelo de vídeo. El guion gráfico no crea los vídeos: tú llevas los prompts al programa que los hace (ComfyUI, un servicio en línea) y traes de vuelta los vídeos terminados para ver la escena en orden.

Elige **Storyboard** en el menú de ajustes (⚙) del [editor de historias](../books/story-editor.md). El guion gráfico se guarda junto con el libro, así que está incluido en las [copias de seguridad](../books/backups.md) y en las copias del libro.

En la parte superior eliges el modelo de lenguaje y el protocolo que escriben los textos, y el **Modelo de vídeo** que hará los vídeos: los prompts se escriben en el estilo que ese modelo entiende. *General* sirve para la mayoría de los modelos; *LTX-2* y *Wan 2.2* tienen su propio estilo y su propio número de fotogramas.

<a id="scenes-and-the-script"></a>

## Escenas y guion

1. **Nueva escena** añade una escena. Ponle un título y indica la primera y la última parte de la historia que muestra.
2. **Contexto anterior** y **Contexto posterior** son otras partes que el modelo lee como trasfondo pero no muestra.
3. Si quieres, describe la escena: qué mostrar, el ambiente, el ritmo, qué dejar fuera. La descripción puede elegir solo un pasaje de las partes.
4. **Escribir el guion** genera el guion en directo: el escenario, quién está presente y los momentos numerados, cada uno con su acción, su diálogo y su duración en segundos (de 0,5 a 5). Normalmente un momento se convierte en un clip de esa duración. Edita el guion como quieras: todo lo que viene después se hace a partir de él.

![El guion de una escena](../../images/plugin-storyboard-script.png)

El lore del libro que activa la escena también se entrega al modelo. El botón del ojo muestra la petición completa.

Si más adelante editas una parte de la historia, la escena te indica qué partes han cambiado desde que se escribió el guion. Nada se vuelve a escribir por sí solo: escribe el guion de nuevo o haz clic en **Sigue siendo válida**.

<a id="cast-and-look"></a>

## Reparto y aspecto

Un modelo de vídeo no conoce a tus personajes, y cada clip se hace por separado. **Reparto y aspecto** guarda el aspecto de cada personaje y de cada lugar para todo el libro. **Borrador a partir de la escena** permite que el modelo describa los del guion que aún no están; puedes editarlos y añadir los tuyos.

![Reparto y aspecto](../../images/plugin-storyboard-cast.png)

Un prompt los nombra entre corchetes, por ejemplo `[Mizuki] opens the door`. El modelo de vídeo recibe el **Aspecto** en lugar del nombre, y la **Etiqueta corta** cuando el nombre vuelve a aparecer en el mismo prompt. Así, un cambio en el aspecto llega a todos los prompts a la vez. Una **Imagen de referencia** es para los modelos de vídeo que admiten una; va en el ZIP de la exportación.

## Clips

**Crear los clips** divide el guion en clips. Aparecen uno a uno mientras el modelo escribe. Selecciona uno para editarlo: su duración, plano, cámara, acción, luz, personajes, lugar, diálogo y sonido, cómo termina y el prompt. Debajo del prompt aparece lo que recibe el modelo de vídeo.

![Los clips de una escena, uno de ellos abierto](../../images/plugin-storyboard-clips.png)

| Acción | Qué hace |
|---|---|
| **Reescribir** | El modelo escribe el clip de nuevo según tu indicación («más cerca», «ella no sonríe»). |
| **Dividir** | Convierte un clip en dos. |
| **Unir con el siguiente** | Convierte dos clips en uno. Se conservan los vídeos de ambos. |
| **Insertar después** | Escribe un clip nuevo entre este y el siguiente. |
| **Reescribir el prompt** | Escribe el prompt de nuevo a partir de los campos, que se quedan como están. |
| **Deshacer** | Revierte el último cambio hecho por el modelo o la última eliminación. Un segundo clic lo recupera. |

Arrastra los clips, o usa las flechas, para cambiar su orden. Un clip **Bloqueado** no lo modifica el modelo y se mantiene cuando vuelves a crear los clips.

La lista señala lo que ya no concuerda: el guion cambió después de crear el clip, un campo cambió después de escribir el prompt, un clip continúa a otro que ya no está antes que él, el diálogo es demasiado largo para el clip o el vídeo se hizo a partir de otro prompt.

<a id="clips-that-continue-each-other"></a>

### Clips que se continúan

Un clip puede continuar desde el último fotograma del clip anterior. Cuando ese clip tiene un vídeo, **Último fotograma del clip anterior** convierte ese fotograma en la **Imagen inicial** de este, para un modelo de vídeo que parte de una imagen. También puedes subir una imagen inicial.

<a id="taking-the-prompts-out"></a>

## Sacar los prompts

**Copiar el prompt** copia el prompt de un clip. **Exportar** ofrece todos ellos, de la escena abierta o de todas las escenas: al portapapeles, como lista de planos para leer (Markdown), como JSON para tus scripts y flujos de trabajo, o como un ZIP con ambos y las imágenes.

Cada clip tiene un **código** corto, como `k7f3`. Consérvalo en el nombre del archivo de vídeo: así el vídeo encuentra su clip. La exportación sugiere un nombre de archivo con el código.

<a id="bringing-the-videos-back"></a>

## Traer los vídeos de vuelta

Suelta los vídeos en la pestaña **Clips** o haz clic en **Añadir vídeos** (MP4, MOV, WebM o MKV). Un vídeo con el código de un clip en su nombre va a ese clip; para los demás eliges tú el clip. Un clip puede tener varios vídeos: elige el que se usa y elimina los otros cuando no los necesites.

El guion gráfico guarda una pequeña vista previa de cada vídeo. **Reproducir la escena** reproduce los clips en orden; un clip sin vídeo muestra su texto durante el tiempo que dura el clip. Un clic pasa al clip siguiente.

Si tu administrador ha configurado un lugar para los vídeos completos, también se guarda el original y **Reproducir el original** lo muestra. Con una carpeta enlazada, **Buscar vídeos nuevos** incorpora los vídeos que han aparecido allí con el código de un clip en su nombre.

<a id="settings"></a>

## Ajustes

*Settings → Extension Settings → Storyboard Settings* contiene:

- un texto que se coloca antes de cada petición,
- el idioma de los prompts: inglés por defecto, que es el que mejor entienden la mayoría de los modelos de vídeo. El diálogo se queda en el idioma de la historia,
- los prompts del guion, del reparto, de los clips y de los cambios de un clip,
- para cada modelo de vídeo, su frecuencia de fotogramas, los números de fotogramas que puede crear, el tamaño, si genera sonido y cómo quiere su prompt.

<a id="for-administrators"></a>

### Para administradores

La misma página incluye el almacenamiento de los vídeos, para todos los usuarios de la instalación. Primero añade las [ubicaciones de almacenamiento](../administration/storage-locations.md), junto con los usuarios que pueden usarlas.

| Ajuste | |
|---|---|
| **Guardar los vídeos subidos en** | Una ubicación gestionada para los vídeos completos. Sin ella solo se guarda la vista previa. |
| **Buscar vídeos nuevos en** | Una ubicación enlazada, por ejemplo la carpeta de salida de ComfyUI, y opcionalmente una carpeta dentro de ella. |

Las vistas previas necesitan el programa **ffmpeg** en el servidor, en el `PATH` o indicado por la variable de entorno `MARGINALIA_FFMPEG`. Sin él no hay vistas previas pequeñas ni últimos fotogramas; en ese caso el vídeo se guarda tal cual si hay una ubicación de almacenamiento configurada o si no pesa más de 10 MB.
