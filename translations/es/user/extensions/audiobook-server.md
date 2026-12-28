---
label: Configuración del servidor de voz
order: 28
---

# Configuración del servidor de voz para el Audiolibro

La extensión [Audiolibro](audiobook.md) necesita un **Chatterbox-TTS-Server** ([devnen/Chatterbox-TTS-Server](https://github.com/devnen/Chatterbox-TTS-Server),
FastAPI, licencia MIT) al que pueda acceder por HTTP. Esta página trata del lado del servidor. Lo que aparece aquí se probó en una sola máquina (una AMD Radeon AI PRO R9700
con 32 GB, LiteLLM delante de todo, `llama-server` en modo router); es posible que tu hardware y tu proxy necesiten otros valores.

<a id="which-setup-is-yours"></a>

## ¿Cuál es tu configuración?

| Tu situación | Qué hacer |
|---|---|
| El servidor de voz funciona en **otra máquina**, en la CPU, o en una tarjeta con espacio suficiente **junto al modelo de lenguaje** | Ejecuta el servidor, pon su dirección en un backend y **no elijas ningún bloqueo de GPU**. No hace falta nada más. |
| El servidor de voz y el modelo de lenguaje **comparten una tarjeta** y no caben juntos | Necesitas un [bloqueo de GPU](../administration/gpus.md): sus pasos de **acquire** liberan la tarjeta e inician el servidor de voz, y sus pasos de **release** lo detienen. El resto de esta página trata de ello. |
| El modelo de lenguaje es un modelo en la nube | No hay nada que liberar: ejecuta el servidor de voz donde quieras y no elijas ningún bloqueo de GPU. |

Es decir: **sí, las solicitudes previas y posteriores (pre y post) solo hacen falta cuando los dos modelos se turnan en una misma GPU.** Son las que crean los turnos: el plugin las hace
una vez alrededor de un *lote* (todo lo que iniciaste con un clic), no alrededor de cada parte.

<a id="1-the-speech-server"></a>

## 1. El servidor de voz

Ejecuta Chatterbox-TTS-Server en un contenedor (o desde el código fuente) de modo que `GET /api/model-info` responda. Lo que importa:

- **El modelo.** Turbo (`chatterbox-turbo`) es el valor por defecto de la extensión y el que mejor sonó en las pruebas; el modelo multilingüe solo hace falta para texto en un idioma distinto del del libro. El modelo se define en el `config.yaml` del servidor
  (o en `POST /save_settings` y `POST /restart_server`). El *Modelo de voz* del backend debe ser el modelo que el servidor tiene cargado después de los pasos de acquire de su bloqueo de GPU.
- **El japonés necesita `pykakasi` en la imagen.** Sin él, el servidor registra *pykakasi not available - Japanese text processing skipped* y lee mal los kanji. Añade `RUN python3 -m pip install --no-cache-dir pykakasi` a su Dockerfile (antes de `COPY . .`). Existe la misma omisión silenciosa con los paquetes de hebreo, ruso y chino.
- **Las voces** son archivos de la carpeta `reference_audio/` del servidor (móntala, para que se conserven). La extensión sube por sí misma los clips de tus actores (`POST /upload_reference`) antes de un lote, con un nombre formado a partir del hash del clip. El servidor no tiene ninguna llamada para borrar: los clips se acumulan ahí.
- El servidor **no tiene autenticación**. No publiques su puerto; si no está en una red privada, pon un proxy delante.
- `restart: "no"` para un contenedor que otra cosa inicia bajo demanda. `restart: unless-stopped` lo inicia al arrancar y ocupa la tarjeta sin necesidad.

En el backend (*Settings → Extension Settings → Audiobook Settings*) escribe su dirección, marca *El servidor está en esta máquina o en mi red* si es el caso y pulsa **Probar la conexión**: lo que quieres ver es *the server answers, the model is loaded*.
La extensión se comunica con `/tts` (el conjunto completo de parámetros: voz, idioma, exageración, peso CFG, temperatura, velocidad, semilla) y con `GET /api/model-info`, `/get_predefined_voices`, `/get_reference_files`, `/upload_reference`. Si hay un proxy entre tú y el servidor, tiene que dejar pasar todo esto.

<a id="higgs-audio-v3-in-comfyui"></a>

## Higgs Audio v3 en ComfyUI

Un backend con el modelo de voz **Higgs Audio v3 in ComfyUI** habla con un [ComfyUI](https://github.com/comfyanonymous/ComfyUI) que tenga los nodos de
[TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite), no con Chatterbox-TTS-Server. Su dirección es la de ComfyUI (por ejemplo
`http://gpu-server:8188`). Se configuró en la misma AMD R9700, con la imagen `yanwk/comfyui-boot:rocm`.

1. **Instala la suite** en la carpeta `custom_nodes` de ComfyUI (`git clone https://github.com/diodiogod/TTS-Audio-Suite`). Sus paquetes de Python se instalan en el
   contenedor. Para conservarlos cuando se vuelva a crear el contenedor, indica a pip una carpeta en un volumen: añade `PIP_USER=true` al entorno del contenedor y monta
   `./storage/local:/root/.local`.
2. **No dejes nunca que pip reemplace el torch de la imagen** (una compilación CUDA sustituiría a la de ROCm). Escribe las versiones instaladas en un archivo e instala usándolo como
   restricción:
   ```sh
   PIP_USER=false python3 -m pip list --format=freeze | grep -iE '^(torch|torchaudio|torchvision|numpy|numba|transformers)==' > /root/.local/keep.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install -r requirements.txt
   PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install librosa
   ```
   No ejecutes el `install.py` de la suite completo: podría reinstalar torch. `librosa` no figura en su `requirements.txt` y la suite no se carga sin él.
3. **El modelo**: `hf download bosonai/higgs-audio-v3-tts-4b --local-dir <ComfyUI>/models/TTS/higgs_audio_v3/higgs-audio-v3-tts-4b` (unos 8 GB), o deja que la
   suite lo descargue la primera vez. Necesita unos 8 GB de la tarjeta gráfica.
4. **Probar la conexión** en el backend dice *the server answers* con el modelo del nodo cuando ComfyUI y el nodo están disponibles.

Lo que hace la extensión con él: sube los clips del reparto a la carpeta de entrada de ComfyUI (`POST /upload/image`, con un nombre formado a partir del clip), enumera
las voces de la suite y los clips con `GET /object_info`, envía un workflow propio a `/prompt` por cada fragmento, espera en `/history` y obtiene el audio
de `/view` (el workflow también pasa la información de generación del nodo TTS al nodo `PreviewAny` del núcleo: la suite responde a un error con un segundo de silencio y una ejecución que terminó bien, y solo esa información indica que el fragmento falló, que entonces falla con su motivo en lugar de conservarse): con ffmpeg en el lado de Marginalia, como flac, que recorta después de la última palabra, atenúa progresivamente al final y guarda como mp3 o wav; sin ffmpeg, como el mp3 de ComfyUI, sin recortar (el almacenamiento en wav no funciona entonces). **Después de cada fragmento llama a `POST /free` con
`{"free_memory": true}`**: en la R9700, el tercer fragmento seguido con el modelo cargado hizo fallar la tarjeta gráfica (`HSA_STATUS_ERROR_EXCEPTION`, ComfyUI se cierra);
vaciar la memoria entre fragmentos mantiene el modelo cargado y lo evita, a cambio de unos 3 segundos por fragmento. ComfyUI se inicia y se detiene alrededor de un lote con el
mismo tipo de solicitudes que el servidor de voz ([los pasos](#the-steps)).

**Usa fp32 en una tarjeta AMD.** Con la precisión `auto` (bf16 en la R9700 con ROCm 7.2), muchos fragmentos salieron como galimatías, como efectos de sonido (una frase sobre
golpes se convirtió en once golpes) o con una voz equivocada, y cambiar la semilla solo cambiaba la suerte. Los mismos fragmentos en fp32 salieron palabra por palabra correctos. La **Precisión** del backend
es fp32 por defecto; necesita unos 16 GB de la tarjeta. El reconocimiento de voz Granite de la suite tiene el mismo problema en bf16 (galimatías a partir del
segundo reconocimiento), por lo que la extensión también lo ejecuta en float32.

**La limpieza de clips** ([Limpieza de clips](audiobook.md#cleanup-of-clips)) usa dos nodos más de la misma suite, `VocalRemovalNode` (modelos de separación)
y `VoiceFixerNode`, con `LoadAudio` y `SaveAudio` de ComfyUI; no hace falta ningún otro paquete de nodos. La suite descarga un modelo la primera vez que se
usa (los modelos MelBand Roformer ocupan unos 900 MB cada uno). En la R9700 funcionaron los modelos MelBand (voces, reducción de ruido) y el reparador de voz, con unos 25 segundos
para un clip de 16 segundos. Los modelos UVR, en cambio, al principio no funcionaron:

- `UVR-DeEcho-DeReverb` (usado por *Remove echo* y *Film or game clip*) falló con `module 'samplerate' has no attribute 'resample'`. El contenedor
  tenía `samplerate` 0.1.0, un wrapper que necesita la biblioteca del sistema `libsamplerate`, que la imagen no incluye. El paquete actual trae la suya; instálalo
  con la restricción de torch y reinicia ComfyUI:
  ```sh
  PIP_CONSTRAINT=/root/.local/keep.txt python3 -m pip install --user 'samplerate>=0.2.1'
  ```
  Después, la eliminación de reverberación tardó unos 5 segundos para un clip de 16 segundos.
- `UVR-DeNoise` no se pudo descargar (la dirección de la suite respondió 404); coloca el archivo en `models/TTS/UVR/` a mano para usarlo. El modelo de reducción de ruido MelBand
  no necesita ese paso y es el de las limpiezas por defecto.

El motor **Fish Audio S2 Pro** de la suite no funcionó en esa tarjeta: su audio salió como números no válidos (NaN). Los pesos de Higgs Audio v3 están bajo una
licencia de investigación y no comercial.
<a id="dramabox-in-comfyui"></a>

## DramaBox en ComfyUI

Un backend con el modelo de voz **DramaBox en ComfyUI** usa el mismo ComfyUI y el mismo [TTS Audio Suite](https://github.com/diodiogod/TTS-Audio-Suite) que Higgs
(pasos 1 y 2 anteriores). Lo que cambia:

- **El modelo** lo descarga la suite la primera vez que se usa (unos 16 GB) y necesita unos 24 GB de la tarjeta gráfica, por lo que no cabe junto a
  Higgs en una tarjeta de 32 GB. Necesita una tarjeta con CUDA o ROCm.
- **Probar la conexión** responde *the server answers* con el modelo cuando ComfyUI tiene el nodo `DramaBoxEngineNode`.
- La extensión envía su propio prompt con los ajustes por defecto del nodo (`duration_multiplier` 1.1, `memory_mode` fast, `precision` auto) y libera la memoria
  después de cada generación, igual que con Higgs.
- **Higgs y DramaBox en un mismo ComfyUI**: cuando cambia el motor, la extensión hace que ComfyUI descargue antes los modelos. Da a cada backend un
  [bloqueo de GPU](../administration/gpus.md) propio cuya liberación detenga ComfyUI, como se describe [más abajo](#one-gpu-for-the-model-and-the-speech): ComfyUI puede conservar
  un modelo descargado en la memoria del servidor.
- El modelo está bajo la **LTX-2 Community License**, véase [DramaBox](audiobook.md#dramabox-acted-emotions).

<a id="one-gpu-for-the-model-and-the-speech"></a>

## Una sola GPU para el modelo y la voz

Una tarjeta que contiene el modelo de lenguaje no tiene sitio para el modelo de voz. El administrador configura el intercambio una sola vez en
[Admin → GPUs](../administration/gpus.md), con una GPU y un bloqueo para cada cosa que se pueda cargar en ella, y elige el bloqueo en la IA del
modelo de lenguaje y en el backend de voz. El plan es el mismo para cualquier proxy:

```
lock "Speech (Chatterbox)"  acquire: 1. unload the language model
                                     2. start the speech server (and wait until it is ready; load its model if it starts empty)
                            release: 3. stop the speech server
lock "Language model"       acquire: nothing (the router loads the model by itself with the next request)
                            release: nothing (the speech lock unloads it first)
```

Un lote (o una muestra) del backend de voz ejecuta los pasos de adquisición del bloqueo de voz cuando la GPU contiene el modelo de lenguaje, y después todas las
piezas; la GPU queda cargada con el servidor de voz. La siguiente petición al modelo de lenguaje espera a que termine el lote, ejecuta el paso de liberación
del bloqueo de voz (detener el servidor) y continúa. Varios lotes y muestras seguidos pagan el intercambio una sola vez.

**El orden no es negociable.** Al iniciar el contenedor de voz mientras el modelo de lenguaje ocupaba la tarjeta, se llenó la memoria del host en la prueba
(30 GB de RAM, el swap, y después el OOM killer se llevó por delante otros servicios): la descarga **debe ir primero**. El primer paso de adquisición que falla termina
la lista, de modo que no se inicia nada en una tarjeta llena; y cuando falla un paso de liberación, el siguiente bloqueo no se carga en absoluto (puede que la GPU siga llena) y el
trabajo falla con el error. Los pasos de liberación se ejecutan todos, pase lo que pase con alguno de ellos.

**Higgs, DramaBox, el reconocimiento de voz y la limpieza de clips en un mismo ComfyUI** reciben cada uno un bloqueo propio, todos con los mismos pasos (descargar el
modelo de lenguaje, iniciar ComfyUI; liberación: detener ComfyUI). ComfyUI conserva en la memoria del servidor un modelo que ha descargado (Higgs en fp32 ocupa unos 16 GB), y cargar
el reconocimiento de voz a su lado dejó al servidor sin memoria en la prueba; con un bloqueo para cada uno, cada cambio reinicia ComfyUI, de modo que solo hay uno cargado a la vez.

Por qué *detener* el contenedor en lugar de descargar el modelo dentro del servidor: una descarga dentro del servidor dejó ocupado cerca de 1 GB de la tarjeta tras
muchos intercambios de modelos; detener el contenedor lo libera todo.

<a id="the-steps"></a>

### Los pasos

Cada paso es un método, una dirección, unas cabeceras, un cuerpo, un tiempo límite y una espera posterior (segundos); las cabeceras se guardan cifradas, de modo que la clave del
proxy puede escribirse en ellas (`Authorization: Bearer ...`). Con un LiteLLM delante de todo, los pasos del bloqueo de voz son (*Before 1*
a *3* son sus pasos de adquisición, *After 1* su paso de liberación):

| | Método y dirección | Cabeceras | Cuerpo | Qué hace |
|---|---|---|---|---|
| Before 1 | `POST http://litellm:4000/v1/chat/completions` | `X-Llama-Unload: all`, `Content-Type: application/json` | `{"model": "openai/unload", "messages": [{"role": "user", "content": "unload"}]}` | Descarga el modelo de lenguaje; lo responde el propio hook, tarda de 1 a 2 s. |
| Before 2 | `POST http://litellm:4000/gpu/tts/start` | | | Inicia el contenedor de voz y responde cuando el servidor está listo (unos 13 s). |
| Before 3 (solo si el servidor se inicia sin modelo) | `POST http://litellm:4000/gpu/tts/load` | | | Carga el modelo (de 8 a 14 s, 50 s la primera vez que se descarga). |
| After 1 | `POST http://litellm:4000/gpu/tts/stop` | | | Detiene el contenedor (menos de un segundo). |

Para un backend **Higgs**, *Before 2* es `POST http://litellm:4000/gpu/comfy/start` (responde cuando ComfyUI está en marcha, unos 15 s; el modelo se carga con la primera
pieza), no hay *Before 3*, y *After 1* es `POST http://litellm:4000/gpu/comfy/stop`. Los dos pass-through están en el README de `tools/gpu-control`.

El modelo de lenguaje vuelve por sí solo: la siguiente petición normal hace que el router lo cargue (alrededor de un minuto para un modelo grande; con el
[hook de caché de prompts](../prompt-cache.md) se restaura la caché de tu sesión), así que no hace falta ninguna petición después del lote para ello.

Sin LiteLLM, las mismas peticiones van a lo que inicie y detenga tus contenedores; la única regla es el orden indicado arriba.

<a id="what-answers-those-addresses"></a>

### Qué responde en esas direcciones

- **`X-Llama-Unload`** lo responde el hook `gpu_unload.py` de LiteLLM, descrito con su código en
  [Liberar la GPU para otro modelo](../prompt-cache.md#freeing-the-gpu-for-another-model) (funciona sin el hook de caché). Con una ruta `openai/*`, el nombre del modelo en el cuerpo debe empezar por `openai/`: cualquier otro nombre se responde con 400 *después* de que los modelos se hayan descargado.
- **`/gpu/tts/start`, `/stop`, `/load`** son **pass-through endpoints** de LiteLLM hacia el pequeño controlador `tools/gpu-control` del repositorio, que inicia y detiene contenedores por su nombre. Su
  README incluye el archivo compose con el **Docker socket proxy** (para que el controlador pueda iniciar y detener contenedores y nada más; el propio socket equivale a root en el host) y los ajustes en los que es fácil equivocarse: `POST=1`, `ALLOW_START=1`, `ALLOW_STOP=1`, **`CONTAINERS=0`**. En LiteLLM:

  ```yaml
  general_settings:
    pass_through_endpoints:
      - path: "/gpu/tts/start"
        target: "http://gpu-control:8000/chatterbox/start"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/stop"
        target: "http://gpu-control:8000/chatterbox/stop"
        headers: {X-Control-Token: os.environ/GPU_CONTROL_TOKEN}
      - path: "/gpu/tts/load"
        target: "http://chatterbox:8004/restart_server"
  ```

  (el contenedor se llama `chatterbox` y `GPU_CONTROL_CONTAINERS=chatterbox=http://chatterbox:8004/api/model-info` le indica al controlador qué debe esperar; el token del controlador se queda en su `.env` y en el entorno de LiteLLM, Marginalia solo tiene la clave de LiteLLM).
- **Todos los contenedores y LiteLLM comparten una red de Docker** (`docker network create ai`, una sola vez). Pon `networks: [default, ai]` y la red externa `ai` en cada archivo compose: un `docker network connect` hecho a mano se pierde cuando se recrea un contenedor.

<a id="checking-it"></a>

## Comprobación

1. `curl http://<speech server>/api/model-info` responde (`loaded` true después de un arranque).
2. *Probar la conexión* en el backend indica que el modelo está cargado. Si el bloqueo de GPU es lo único que inicia el servidor, pruébalo con el bloqueo elegido: *the server answers, no model is loaded* es la respuesta de un servidor detenido y vuelto a iniciar que todavía tiene que cargar el modelo.
3. Convierte una parte corta con **Convertir en audio**. La ventana muestra cómo se van generando las piezas; después, el contenedor de voz debería estar detenido y `nvidia-smi` / `nvtop` / `rocm-smi` mostrar de nuevo la tarjeta libre.
4. Si la primera llamada tras cargar el modelo tarda mucho, es el motor calentándose (una sola vez, 28 s en la primera ejecución, no se ha vuelto a ver).
<a id="troubleshooting"></a>

## Solución de problemas

| Síntoma | Causa |
|---|---|
| *No model is loaded* / 503 "TTS engine model is not currently loaded" | El servidor arrancó vacío (un envoltorio de arranque que descarga el modelo una vez): añada el paso **Before 3** a los pasos de adquisición del bloqueo. |
| Se generan los primeros fragmentos, luego el servidor dice *Model not loaded* y su registro muestra `Request received for /api/unload` | Algo que no es Marginalia descarga el modelo (la extensión nunca llama a `/api/unload`): normalmente un envoltorio de arranque en el contenedor que espera a que el servidor responda y después descarga el modelo «para que el arranque sea barato». Su espera puede terminar solo después del primer fragmento, porque el servidor, que tiene un único hilo, estaba ocupado, y entonces la descarga cae en mitad del lote (un traceback de timeout de `urllib` en el registro del contenedor es ese envoltorio esperando). El patrón que hay que buscar en el archivo compose es `command: sh -c "python3 server.py & ... until python3 -c \"...urlopen('.../api/model-info'...)\"; do sleep 3; done; python3 -c \"...urlopen(Request('.../api/unload', method='POST')...)\"; wait"`. Sustitúyalo por `command: ["python3", "server.py"]`: un simple arranque deja Turbo cargado, y la descarga solo servía para mantener libre la tarjeta tras un arranque, algo que un contenedor que el controlador inicia y detiene no necesita. Para saber quién la envió, lea el registro de la extensión (*Admin → Extensions → Log*): enumera todas las peticiones anteriores y posteriores a un lote con su dirección y la hora en que se respondieron, y cuándo empiezan y terminan los fragmentos; los pasos del bloqueo de la GPU están en el registro de la aplicación. Una descarga que llega mientras el registro indica que el lote está en curso, o desde una dirección que no figura en la lista, no es de la extensión. |
| El lote se detiene a medias (el registro de la extensión dice *Cannot reach*, o el registro del servidor simplemente termina) y un reinicio manual funciona | El servidor murió, normalmente porque el sistema lo mató por consumir toda la memoria (`dmesg \| grep -i oom` en el host: un proceso `python3` de muchos GB). La extensión lo reinicia entonces por sí misma (las peticiones posteriores al lote, los pasos de liberación y adquisición del bloqueo de la GPU, y después las peticiones anteriores) y vuelve a generar el fragmento una vez; si no se puede recuperar el servidor, o vuelve a caerse enseguida, el resto del lote falla de inmediato y el registro explica el motivo. Para evitar que un servidor con fugas de memoria llegue a ese punto, configure **Reiniciar el servidor tras (fragmentos)** en el backend (por ejemplo, 100), y un `mem_limit` en el contenedor para que el sistema mate solo a este. |
| Higgs en ComfyUI: tras unos 15 fragmentos, todos fallan con *Higgs failed on the server: CUDA out of memory* (`Tried to allocate 1.45 GiB`), hasta que se reinicia ComfyUI | El códec de audio de Higgs nunca se libera: transformers 5.15.1 conserva en una caché todos los códecs que cargó (`@lru_cache` sobre un método de `HiggsAudioV2TokenizerModel`), unos 770 MB de la tarjeta en fp32 por cada recarga del modelo, y la suite lo recarga en cada fragmento una vez que ComfyUI lo ha descargado. Configure **Reiniciar el servidor tras (fragmentos)** en el backend con el valor 10, o vacíe esa caché cuando la suite descargue el modelo (`HiggsAudioV2TokenizerModel._get_conv1d_layers.cache_clear()`) hasta que transformers lo corrija. |
| La conversión falla de inmediato con la respuesta del proxy | Falló el primer paso de adquisición del bloqueo de la GPU (una clave incorrecta, la ruta de descarga no encontrada); la lista se detiene ahí a propósito. |
| El host se queda sin memoria cuando empieza el lote | El modelo de lenguaje seguía en la tarjeta: falta el paso de descarga en el bloqueo de voz o no es el primero, o la IA del modelo de lenguaje no tiene un bloqueo de la misma GPU. |
| El japonés se lee como un galimatías | Falta `pykakasi` en la imagen del servidor; además, el backend debe ser el multilingüe para ese fragmento. |
| La subida de un clip falla detrás de un proxy | El proxy tiene que pasar sin cambios un cuerpo multipart (`/upload_reference`). No se ha probado a través del pass-through de LiteLLM; use un archivo de voz del servidor (`predefined:Name.wav`) hasta que funcione. |
| El lote de otro usuario descarga el modelo bajo el suyo | Todos los backends e IA de una misma tarjeta deben nombrar un bloqueo de la misma [GPU](../administration/gpus.md): solo así se turnan. Un backend sin bloqueo no espera a nadie. Dos instalaciones de Marginalia en una misma tarjeta no comparten una GPU. |
