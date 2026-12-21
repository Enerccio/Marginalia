---
label: Guía del usuario
icon: person
expanded: true
order: 900
---

# Guía del usuario

Esta parte del manual es para quienes escriben con Marginalia y para quienes lo administran para otras personas. Explica
cada pantalla y cada ajuste, desde instalar Marginalia y conectar un modelo hasta ramificar una historia, crear un
lorebook y hacer copias de seguridad de la base de datos. No necesitas saber nada de programación; unas pocas páginas sobre plantillas
profundizan más para quienes quieran afinar lo que se envía al modelo.

Si eres nuevo, empieza por [Primeros pasos](getting-started/index.md): te lleva desde la instalación hasta la primera
parte generada de un libro en pocos minutos.

<a id="how-marginalia-works"></a>

## Cómo funciona Marginalia

Escribes una historia junto con un gran modelo de lenguaje. Para cada **parte** de la historia dices qué debe pasar —la
escena, desde el punto de vista de quién, quién está presente, unas frases de instrucciones— y el modelo escribe la prosa.
Antes de cada parte, Marginalia construye el prompt para el modelo a partir de:

```mermaid
flowchart LR
    instr["Your instructions<br/>for the next part"] --> prompt
    story["The story so far<br/>(active branch)"] --> prompt
    sum["Summaries<br/>of older parts"] --> prompt
    lore["Lorebook entries<br/>relevant now"] --> prompt
    \style["Book prompts<br/>POV, tense, style"] --> prompt
    prompt["Prompt<br/>(templates)"] --> model["Model<br/>(inference provider + protocol)"]
    model --> part["New part"]
```

Todo lo que aparece en este esquema se puede ajustar, y la guía del usuario está organizada en torno a él.

<a id="core-concepts"></a>

## Conceptos básicos

| Concepto               | Qué es                                                                                                                                                                 | Más información                                           |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------|
| **Libro**              | Una historia con todo lo que le pertenece: partes, prompts, lorebook, resúmenes, copias de seguridad.                                                                  | [Libros](books/index.md)                                   |
| **Parte**              | Un fragmento de la historia, normalmente una respuesta del modelo. Puedes editarla, regenerarla o eliminarla.                                                          | [Editor de historias](books/story-editor.md)                     |
| **Rama**               | Las partes forman un árbol: puedes escribir otra versión de una parte o continuar de forma distinta desde cualquiera anterior. La *rama activa* es la que ves y la que lee el modelo. | [Ramas y árbol de la historia](books/branches-and-story-tree.md) |
| **Lorebook**           | Notas sobre el mundo y los personajes. Cada **entrada** se incluye en el prompt solo cuando es pertinente, p. ej. cuando aparece el nombre de un personaje.            | [Lorebooks](lorebooks/index.md)                           |
| **Resumen**            | Una versión condensada de las partes antiguas, para que un libro largo siga cabiendo en lo que el modelo puede leer de una vez.                                        | [Resúmenes](books/summaries.md)                           |
| **Metarresumen**       | Un resumen de resúmenes: varios resúmenes fusionados en un texto más corto, para liberar contexto.                                                                     | [Resúmenes](books/summaries.md#meta-summaries)            |
| **Plantilla**          | El texto con marcadores y macros a partir del cual se construye el prompt. Cada libro tiene sus propios prompts, con valores predeterminados en *Ajustes*.             | [Plantillas y macros](templates/index.md)                  |
| **Proveedor de inferencia** | La conexión con un modelo: dirección de la API, clave de API, modelo y sus límites.                                                                               | [Proveedores de inferencia](inference-providers.md)             |
| **Protocolo**          | Ajustes de generación: temperatura, top P, penalizaciones y límites opcionales. El proveedor indica *qué* modelo escribe; el protocolo, *cómo*.                        | [Protocolos](protocols.md)                                 |
| **Carpeta**            | Un lugar para los libros, anidado tan profundamente como quieras. También puede contener ajustes (idioma, estilo, prompts) que heredan los libros que hay en ella.     | [Carpetas](books/folders.md)                               |
| **Etiqueta**           | Una marca en libros y lorebooks; las etiquetas también deciden qué entradas de lorebook usa un libro.                                                                  | [Gestionar libros](books/managing-books.md)                 |
| **Extensión**          | Un plugin que añade funciones, como marcadores de capítulo o revisiones con IA.                                                                                        | [Extensiones](extensions/index.md)                         |
| **Comando**            | Una pequeña acción que ejecutas escribiendo `/name` en la línea de comandos situada junto al menú de la historia; las extensiones añaden los suyos.                   | [Comandos](commands/index.md)                             |
| **Agente**             | Un LLM que trabaja por su cuenta en un libro, mediante los comandos, sobre una copia del libro; tú revisas lo que ha hecho y lo aceptas o lo desechas.                 | [Agentes](agents.md)                                       |

Todo lo que creas pertenece a tu cuenta. Los demás usuarios del mismo Marginalia no ven tus libros, lorebooks,
proveedores ni ajustes: solo los libros que decidas [publicar](books/publishing.md), y los lorebooks y protocolos que decidas
[compartir](lorebooks/lorebooks.md#sharing-a-lorebook) (otros pueden importar una copia, también de los [protocolos](protocols.md#sharing-a-protocol)).

<a id="the-workspace"></a>

## El espacio de trabajo

Tras iniciar sesión verás el espacio de trabajo. Las pestañas de la izquierda son las áreas principales de Marginalia, cada una señalada con un pequeño icono:

![El espacio de trabajo](../images/workspace.png)

| Pestaña                 |                                                                                                             |
|-------------------------|-------------------------------------------------------------------------------------------------------------|
| **Libros**              | Tus libros. Abre uno para escribir. Consulta [Libros](books/index.md).                                                 |
| **Lorebooks**           | Todos tus lorebooks y sus entradas. Consulta [Lorebooks](lorebooks/index.md).                                  |
| **Ajustes**             | Tus valores predeterminados: modelo, protocolo y los prompts por defecto para los libros nuevos. Consulta [Cuenta y ajustes](account.md). |
| **Protocolos**          | Ajustes de generación. Consulta [Protocolos](protocols.md).                                                         |
| **Proveedores de inferencia** | Conexiones con los modelos. Consulta [Proveedores de inferencia](inference-providers.md).                                   |
| **Recursos**            | Los archivos que has subido, como las imágenes de las partes. Consulta [Recursos](resources.md).                           |
| **Papelera**            | Lo que has eliminado, hasta que un administrador haga limpieza. Restáuralo desde aquí. Consulta [Papelera](trash.md).            |
| **Agentes de libros**, **Agentes de lorebooks** | (Experimental) Tus agentes de libros y de lorebooks, sus ejecuciones y los resultados por revisar. Solo para los usuarios que pueden usar agentes. Consulta [Agentes](agents.md). |

Abajo están **Cambiar la contraseña**, **Cerrar sesión** y, para los administradores, **Administración**. Las extensiones pueden añadir más pestañas
y botones.

En una pantalla estrecha (menos de 768 píxeles) verás en su lugar un [diseño para teléfono](phone.md) más sencillo: las pestañas están en un cajón (Administración
incluida) y las ventanas tienen una sola columna. El diseño se elige al cargar la página: después de girar un dispositivo o cambiar el tamaño de la ventana,
recarga la página para obtener el otro.

<a id="sections-of-this-guide"></a>

## Secciones de esta guía

| Sección                                       | Para                                                                                                                                                                                                                 |
|-----------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [Primeros pasos](getting-started/index.md)   | Instalar la [aplicación de escritorio](getting-started/desktop-app.md) o un [servidor](getting-started/docker-server.md), el [primer arranque](getting-started/first-start.md) y una [guía rápida](getting-started/quick-start.md). |
| [Proveedores de inferencia](inference-providers.md) | Conectar modelos en la nube y locales, límites de contexto, modelos de razonamiento.                                                                                                                                 |
| [Recursos](resources.md)                     | Los archivos que has subido: descargarlos, reemplazarlos y eliminarlos.                                                                                                                                              |
| [Notas](notes.md) | Tus notas globales, un wiki que puedes abrir junto a cualquier cosa: leer, escribir y buscar páginas, y enlaces entre ellas y hacia las páginas de los libros. |
| [Papelera](trash.md)                             | Libros, lorebooks y otros objetos eliminados, y cómo restaurarlos.                                                                                       |
| [Protocolos](protocols.md)                     | Temperatura, top P, penalizaciones y límites por protocolo.                                                                                                                                                          |
| [Libros](books/index.md)                       | Gestión de libros (clonar, etiquetas, importar desde un archivo comprimido), el editor de historias (buscar y reemplazar), las ramas, los prompts del libro, los resúmenes, las copias de seguridad y la publicación.                                  |
| [Lorebooks](lorebooks/index.md)               | Creación de lorebooks, entradas y cómo se activan, importación y exportación (incluido SillyTavern).                                                                                                                 |
| [Plantillas y macros](templates/index.md)      | Qué se envía al modelo y cómo cambiarlo; la referencia de macros.                                                                                                                                                    |
| [Extensiones](extensions/index.md)             | Las extensiones incluidas: Author's Note, Chapter Marker, Gemma 4 tools fix, Google Gemini, Instruction Exporter, Lore Generator, Lorebook VCS, Name generator, Name provider, Place provider, Reviewer, Side Query, Arc Outline, Character Tracker y la localización al chino.                        |
| [Agentes](agents.md) | (Experimental) Dejar que un modelo trabaje por su cuenta en un libro: agentes, la consola, revisión y aplicación del resultado, límites. |
| [Comandos](commands/index.md) | La línea de comandos junto al menú de la historia: ejecutar comandos, escribir argumentos, detener un comando largo. |
| [Expresiones regulares](regular-expressions.md) | Las expresiones regulares de la búsqueda y reemplazo y de los filtros, y el límite de tiempo. |
| [Cuenta y ajustes](account.md)              | Tu contraseña, nombre de usuario y ajustes predeterminados.                                                                                                                                                          |
| [Administración](administration/index.md)     | Para administradores: usuarios y sus permisos, copias de seguridad de la base de datos, limpieza, instalación de extensiones, el asistente de ayuda y los agentes.                                                                                        |
| [Usar Marginalia en un teléfono](phone.md)       | El diseño para teléfono: en qué se diferencia del de escritorio, qué falta, qué extensiones funcionan.                                                                                                               |
| [Solución de problemas y preguntas frecuentes](troubleshooting.md)   | Registros, problemas habituales y sus soluciones.                                                                                                                                                                    |

<a id="conventions"></a>

## Convenciones

- Los nombres de pestañas, botones y campos van en **negrita** o *cursiva*, escritos tal como aparecen en Marginalia, p. ej.
  *Administración → Users*.
- `~/.marginalia` es la carpeta de datos en tu directorio personal (`%USERPROFILE%\.marginalia` en Windows); en un servidor con
  Docker es la carpeta `./data` situada junto a `docker-compose.yml`.
- La mayoría de los cambios se guardan en cuanto los haces. La excepción es la pestaña *Ajustes*, que tiene un botón **Guardar**.
