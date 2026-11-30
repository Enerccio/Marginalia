---
label: Localización al chino
order: 18
---

# Localización al chino

Añade el chino simplificado (中文（简体）) a los idiomas de la interfaz de usuario.

El chino son dos extensiones: **chinese-localization** (el idioma y los textos del inicio de sesión, los usuarios, los modelos,
los ajustes y la administración) y **chineselocalization** (el resto de Marginalia y sus prompts integrados).
Un administrador carga las dos.

<a id="using-it"></a>

## Cómo se usa

Después de que un administrador cargue las extensiones ([Gestionar extensiones](../administration/extensions.md)), *中文（简体）*
aparece en el selector **Language** en la parte inferior del espacio de trabajo (en el menú en un [teléfono](../phone.md)), junto a
inglés y japonés. Elígelo y la página se recarga en chino; la elección se guarda en tu cuenta, así que se usa en
todos los dispositivos en los que inicies sesión. Cada usuario elige su propio idioma.

![El editor de historias en chino](../../images/plugin-chineselocalization.png)

La interfaz está traducida: menús, botones, mensajes, las descripciones de las variables de plantilla y de las macros. Un texto que
todavía no tiene traducción al chino se muestra en inglés.

La segunda extensión también añade el chino al **Prompt language** de los ajustes (*Settings → Templates*, consulta
[Idioma de los prompts](../account.md#prompt-language)): entonces los prompts integrados de la aplicación y de los plugins se
envían en chino. Es una elección aparte, independiente del idioma de la interfaz. Tus libros, lorebooks y los
prompts que hayas escrito tú no cambian.

<a id="removing-it"></a>

## Cómo quitarlo

Al descargar chinese-localization desaparece el idioma de la interfaz; al descargar chineselocalization desaparecen los
prompts en chino y los textos propios de Marginalia se muestran en inglés. Los usuarios que lo habían elegido ven, y
envían, inglés hasta que elijan otro idioma; su elección se conserva y vuelve a aplicarse cuando se carga la extensión.

<a id="for-developers"></a>

## Para desarrolladores

Las extensiones son el ejemplo de cómo añadir un idioma: consulta
[Plugin de ejemplo → Localización al chino](../../developer/plugins/example.md#walkthrough-chinese-localization).
