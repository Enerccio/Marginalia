---
label: Trabajos
order: 86
---

# Trabajos

Todo lo que la aplicación pide a una **IA externa** es un *trabajo*: una generación, un resumen, una anotación, una ejecución de agente, un capítulo
convertido a audio, una imagen. Cada trabajo se registra con el usuario para el que se ejecutó, cuándo empezó y terminó, cómo terminó y cada *llamada*
que hizo a un modelo o a un backend de voz o de imagen, de nuevo con su propio inicio y fin. La pestaña **Jobs** de la página Admin muestra el registro;
la página `/jobs` muestra lo que se está ejecutando en este momento.

Solo se guardan metadatos: quién, cuándo, cuánto tiempo, qué IA o servidor (el nombre de la IA, o el host del servidor de voz o de imagen; nunca
la ruta de la dirección ni la consulta), el modelo, cómo terminó y el mensaje de error breve de un fallo. **Nunca se almacena ningún prompt, ninguna respuesta, ningún texto**.

<a id="what-is-one-job"></a>

## Qué es un trabajo

- Una **petición que nada agrupa** (una generación, una anotación, una reescritura, una suplantación, un resumen de una parte, una pregunta al asistente de ayuda, una petición de un plugin como la traducción de una parte o una entrada de lore) es un trabajo propio con una sola llamada. Su tipo es la clase de tarea (`generation`, `annotate`, `summary`...).
- Una **reescritura de los resúmenes** es un solo trabajo (`summary`) con una llamada por cada resumen escrito.
- Una **sesión de trabajo de una ejecución de agente** es un solo trabajo (`agent`) con una llamada por cada ronda del agente; una ejecución que se pausa y se reanuda tiene un trabajo por cada sesión, y las peticiones de un subagente son trabajos propios.
- Una **conversión a audio** es un solo trabajo (`audiobook`) por cada lote de partes, con las peticiones del modelo de etiquetado y cada fragmento locutado como llamadas suyas.
- Una imagen hecha por el **Image Generator** es un trabajo propio (`image-generator`) con una llamada de imagen.

<a id="what-runs-now-jobs"></a>

## Qué se ejecuta ahora: `/jobs`

![La página /jobs con una generación en curso](../../images/jobs-live.png)

Abre `/jobs` en la dirección de tu Marginalia (por ejemplo `http://localhost:8080/jobs`; el enlace **Open the live view** de la pestaña
lo hace). Pide el inicio de sesión como cualquier otra página y no muestra nada a los usuarios que no son administradores. La lista se actualiza cada
dos segundos y muestra, para cada trabajo en ejecución, el usuario, el tipo, cuánto tiempo lleva, cuántas de sus llamadas han terminado y qué está
en curso ahora (la IA o el servidor y cuánto tiempo lleva esperando la llamada), y el libro de la ejecución para la que trabaja el trabajo, con su **Stop**. Es el vistazo rápido cuando el servidor parece ocupado: una larga lista de llamadas esperando
a un mismo modelo te dice por qué todo va lento.

Debajo de los trabajos, **Runs** enumera lo que está trabajando ahora en un libro e impide que se borren o se cambien partes de él mientras tanto
(consulta el [panel de las ejecuciones](../books/story-editor.md#the-panel-of-the-runs), que muestra lo mismo a cada usuario para sus propios
libros): el usuario, el libro, qué hace, por dónde va (lo que dice el panel: *Waiting for the model*, *The model is thinking/writing...*, *Working*, *Waits
for you*, y para una generación su etapa, como *INFERENCE* mientras escribe su parte; la ventana de un libro abierto no muestra nada ahí), desde cuándo, y cuántos objetos retiene (el libro, partes). La ventana de un libro abierto también es una ejecución. **Stop**
detiene la ejecución como lo haría su usuario. **End**, tras una pregunta, finaliza una ejecución sin detener su trabajo: lo que retiene se libera de
inmediato. Úsalo solo para una ejecución que nunca termina; su trabajo todavía puede escribir cuando despierte. La mayoría de esas ejecuciones terminan solas: una ejecución
para la que nada ha trabajado en una hora, y que no te espera a ti ni a su modelo, la finaliza el servidor, y lo mismo pasa con la ventana de una página
que se cerró.

<a id="the-log-the-jobs-tab"></a>

## El registro: la pestaña Jobs

![La pestaña Jobs de la página Admin](../../images/admin-jobs.png)

| | |
|---|---|
| **User, Kind, Status** | Filtros. El *tipo* es lo que es el trabajo (`generation`, `summary`, `annotate`, `agent`, `audiobook`, `image-generator`...); una petición hecha por código que no dio nombre a su tarea es `untagged`. |
| **Older than (days)** | Solo los trabajos que empezaron hace ese número de días o antes. |
| **Refresh** | Vuelve a leer el registro. |
| **Delete these jobs** | Borra definitivamente los trabajos que muestra el filtro y sus llamadas, tras una pregunta que dice cuántos son. Sin ningún filtro puesto, borra todo el registro. |
| **Open the live view** | Abre `/jobs` en una pestaña nueva. |

Haz clic en una fila para ver las llamadas del trabajo: el tipo (modelo de lenguaje, audio, imagen), la IA o el servidor, el modelo, inicio, fin, duración,
estado y el error de una que falló. Un trabajo que aparece como fallido hizo una llamada que falló, o el código que lo ejecutaba lo finalizó como fallido;
una llamada cancelada es una que detuviste (o una que aún estaba en ejecución cuando terminó su trabajo).

![Las llamadas de una conversión a audiolibro](../../images/admin-jobs-calls.png)

Un trabajo fallido muestra qué llamada falló y por qué:

![Una conversión fallida con el error de su llamada de voz](../../images/admin-jobs-failed.png)

**Nada se borra solo.** El registro crece con cada petición, así que vacíalo de vez en cuando: pon *Older than (days)*
(por ejemplo 30), mira lo que aparece y borra. La [limpieza](cleanup.md) elimina los trabajos de un usuario junto con el usuario.

![Los trabajos de más de 30 días y la pregunta antes de borrarlos](../../images/admin-jobs-old.png)

![La pregunta antes de borrar los trabajos](../../images/admin-jobs-delete.png)

Un trabajo se escribe en el registro cuando termina; un trabajo que aún está en ejecución solo está en `/jobs`. Si la aplicación se detiene, los trabajos que estaban
en ejecución se pierden (nunca llegaron a terminar). Un trabajo que nadie finalizó y que no hace ninguna llamada durante media hora se finaliza como completado.
