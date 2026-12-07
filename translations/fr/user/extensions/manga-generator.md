---
label: Générateur de manga
order: 8
---

# Générateur de manga

Transformez votre histoire en manga : le modèle adapte des parties du livre en un script de pages et de cases, puis rédige des tags
de génération d'images pour chaque case, prêts pour Stable Diffusion, Forge, Midjourney et consorts. Il peut aussi traduire le script
dans une autre langue. C'est un portage de l'extension
[MangaGenerator](https://github.com/Enerccio/SillyTavern-MangaGenerator) de SillyTavern.

<a id="opening-it"></a>

## L'ouvrir

Choisissez **Manga Generator** dans le menu des paramètres (⚙) de l'[éditeur d'histoire](../books/story-editor.md). Une grande fenêtre s'ouvre ;
rien n'est ajouté à l'écran de l'histoire lui-même. Vous pouvez déplacer la fenêtre et la redimensionner.

<a id="mangas"></a>

## Les mangas

Un livre peut avoir plusieurs mangas, affichés sous forme d'onglets en haut de la fenêtre. Les boutons à côté des onglets permettent d'ajouter un manga (+),
de le renommer, de le déplacer vers la gauche ou la droite et de le supprimer. Un manga est conservé avec le livre : il figure donc dans les sauvegardes et les
copies du livre.

Sous les onglets se trouvent les paramètres du manga ouvert :

| Paramètre | Ce qu'il fait |
|---|---|
| Model and protocol | Le destinataire des requêtes. Par défaut, ceux du livre ; le dernier choix est mémorisé. |
| Token budget | La longueur du script demandé au modèle (`{{tokenBudget}}` dans le prompt). |
| Parts per section | Le nombre de parties de l'histoire qu'adapte une nouvelle section. |
| Context before / after | Le nombre de parties supplémentaires, avant et après celles-ci, qu'une nouvelle section donne au modèle comme arrière-plan. |
| Script prompt, Tags prompt | Remplacent les prompts intégrés pour ce manga. **Reset to default** rétablit le texte intégré. |
| Additional rules | Insérées à la place de `{{additionalRules}}` dans le prompt du script, pour vos propres règles (pas d'onomatopées, un style...). |
| Translation | La langue dans laquelle les scripts sont traduits, ce qui est traduit, vos exigences, *Auto-translate* et le prompt de traduction, voir [Traduction](#translation). |
| Copy all | Copie dans le presse-papiers tous les scripts du manga, puis toutes les traductions, puis tous les textes de tags. |
| Continuous mode | Génère le manga de lui-même, voir [Mode continu](#continuous-mode). |

<a id="settings"></a>

## Les paramètres

*Settings → Extension Settings → Manga Generator Settings* contient les valeurs de départ d'un **nouveau** manga : le budget de tokens, le nombre de parties par
section, le contexte avant et après, le prompt du script, le prompt des tags et les règles supplémentaires, les paramètres de traduction
(langue cible, éléments à traduire, exigences de traduction, *Auto-translate* et le prompt de traduction), ainsi qu'un texte placé avant chaque
requête, pour les instructions qui valent pour tous vos mangas. Un prompt laissé vide, ou inchangé, correspond au prompt intégré. Un manga que vous avez
déjà créé conserve ses propres paramètres. Le panneau s'enregistre avec le bouton **Save** de la page *Settings*.

<a id="sections"></a>

## Les sections

**Add section** ajoute une section pour les parties de l'histoire qui suivent la dernière section (la première commence à la partie 1).
Les parties sont numérotées à partir de 1, comme dans le plan. Une section affiche :

- **Adapt from part / to part** : les parties que le modèle transforme en cases,
- **Context from part / to part** : les parties que le modèle lit ; celles qui sont en dehors de l'intervalle adapté ne servent que d'arrière-plan
  (les événements antérieurs, ou ce qui vient ensuite), et le modèle a pour consigne de ne pas les adapter. Modifiez n'importe lequel des quatre nombres dès que
  vous voulez un autre découpage.

Chaque section possède trois vues, **Script**, **Tags** et **Translation** :

1. **Generate script** écrit le script en direct dans la section. La réflexion d'un modèle de raisonnement s'affiche au-dessus
   (*Thought for 12.3 s*). Le script poursuit la numérotation des pages de la section précédente et ne répète pas ce que son
   script couvre déjà.
2. Passez à **Tags** puis **Generate tags** : pour chaque case du script, des tags pour les personnages et la scène.
3. Passez à **Translation** puis **Translate** : le script dans la langue du manga, voir [Traduction](#translation).

![La fenêtre Manga Generator avec le script d'une section](../../images/plugin-manga.png)

Chaque texte peut être **modifié** à la main (le stylo) ou **copié**, et une génération peut être arrêtée avec **Abort** : ce que le modèle
a écrit jusque-là est conservé. Les sections génèrent indépendamment les unes des autres, vous pouvez donc en lancer plusieurs ; tant qu'un modèle écrit, les sections
ne peuvent pas être supprimées et les mangas ne peuvent pas être modifiés.

![La même section dans la vue Tags](../../images/plugin-manga-tags.png)

**Override** donne à une section son propre prompt de script, prompt de tags ou ses propres règles supplémentaires, ou un **Rules addendum** qui s'ajoute
aux règles du manga au lieu de les remplacer. L'œil montre la requête exacte que le modèle recevrait, avec sa taille.

<a id="translation"></a>

## Traduction

La traduction est une passe à part : elle lit le script d'une section (tel qu'il est maintenant, y compris si vous l'avez modifié) et le réécrit dans
une autre langue. Les tags ne sont pas traduits, car les générateurs d'images lisent des tags en anglais. **Translation**, dans les paramètres du manga,
définit :

![La traduction d'un manga : en allemand, dialogues seulement, avec des exigences](../../images/plugin-manga-translation-settings.png)

| Paramètre | Ce qu'il fait |
|---|---|
| Target language | La langue dans laquelle la traduction est écrite, nommée comme le modèle doit la lire : *English*, *Brazilian Portuguese*, *Japanese*... Rien n'est traduit tant que ce champ est vide. |
| What to translate | **Dialogue only** : les répliques que les personnages disent à voix haute ; **Everything on the page** : les dialogues, les pensées, les cartouches, les panneaux et les onomatopées, tout ce qu'un lecteur voit lettré sur la page ; **The whole script** : également les titres des pages, les étiquettes, les notes de mise en page et de cadrage et les descriptions des cases. Ce qui n'est pas traduit reste tel qu'il figure dans le script. |
| Translation requirements | Vos propres exigences, insérées à la place de `{{translationRules}}` dans le prompt de traduction : comment traduire les noms (les garder, les transcrire, employer une forme donnée), s'il faut conserver les suffixes honorifiques comme *-san*, comment rendre un terme propre à l'univers. |
| Auto-translate | Lorsque cette option est activée, la traduction se lance d'elle-même juste après la génération d'un script (par *Generate script* ou par le mode continu). Lorsqu'elle est désactivée, vous traduisez une section avec **Translate** dans sa vue *Translation*. |
| Translation prompt | Remplace le prompt de traduction intégré pour ce manga. `{{targetLanguage}}`, `{{translationScope}}` (les instructions de *What to translate*) et `{{translationRules}}` sont remplacés. |

La requête de traduction contient le script de la section et la traduction de la section précédente, afin que les noms et les
termes soient traduits de la même façon tout au long du manga ; elle ne contient ni texte de l'histoire ni lore. Une section est traduite avec le modèle
et le protocole du manga. La traduction peut être modifiée, copiée et arrêtée comme le script, et l'œil montre sa requête.

![La vue Translation d'une section : ses dialogues en allemand](../../images/plugin-manga-translation.png)

<a id="continuous-mode"></a>

## Mode continu

**Continuous mode** (à côté de *Add section*) laisse le manga s'écrire tout seul, un type de texte à la fois, de sorte que le modèle reçoit le même prompt
encore et encore (et un serveur qui conserve un cache de prompts peut le réutiliser : le script, les tags et la traduction ont chacun leur propre
[identifiant de session](../prompt-cache.md)). Choisissez ce qu'il génère dans la liste à côté du bouton :

- **Scripts only** : il parcourt les sections dans l'ordre et génère le script de chaque section qui n'en a pas (une section qui a déjà un
  script est laissée telle quelle). Quand toutes en ont un, il ajoute une section pour les parties suivantes de l'histoire (comme le fait *Add section*, avec
  le *Parts per section* et le contexte du manga), génère son script, et continue, jusqu'à ce que l'histoire n'ait plus de partie pour une autre
  section.
- **Tags only** : il génère les tags de chaque section qui a un script mais pas de tags. Il n'ajoute aucune section ; il se termine quand chaque script a
  ses tags.
- **Translations only** : il traduit le script de chaque section qui a un script mais pas de traduction, comme *Tags only*. Il a besoin de la
  langue cible.

Avec *Auto-translate* activé, *Scripts only* traduit chaque script qu'il écrit avant de passer à la section suivante.

Dans chacun de ces cas, il se termine quand vous appuyez sur **Stop continuous mode** (le bouton prend ce nom ; ce que le modèle a écrit jusque-là est conservé). Une défaillance
du modèle, une section dont les parties ne contiennent aucun texte ou une réponse vide l'arrêtent également, avec un message. Pendant qu'il tourne, les sections ne peuvent pas
être générées ni modifiées à la main, et les mangas ne peuvent pas être modifiés. Si vous fermez la fenêtre pendant qu'il tourne, elle se replie dans le [panneau des exécutions](../books/story-editor.md#the-panel-of-the-runs) et il continue ; la fermer à cet endroit l'arrête. Chaque section sur laquelle il travaille est amenée à l'écran
par défilement. Pour obtenir les scripts et les tags, lancez d'abord *Scripts only*, puis *Tags only*.
<a id="the-lore-and-the-size-of-the-context"></a>

## Le lore et la taille du contexte

Le modèle reçoit le texte des parties de la section et, avec lui, le lore que ce texte appelle : les entrées du lorebook du livre (et de ses
sous-lorebooks) dont les filtres apparaissent dans ce texte, trouvées comme lors d'une génération, profondeur d'analyse comprise. Les entrées
toujours actives sont également incluses. Les personnages et les lieux de ces parties parviennent ainsi au modèle avec leurs descriptions, dont les balises d'image
ont besoin.

Le tout doit tenir dans la **taille du contexte** du modèle : le contexte de l'IA et du protocole, moins la place réservée à la
réponse. Quand les entrées ne tiennent pas, les dernières sont laissées de côté (une notification indique combien ; l'œil le montre aussi) : réduisez la section
ou raccourcissez le lore. Une requête qui ne tient pas, même sans le lore, est tout de même envoyée, avec un avertissement.

<a id="what-is-different-from-sillytavern"></a>

## Les différences avec SillyTavern

- Un message de chat correspond à une **partie** de l'histoire ; il n'y a pas de noms devant les messages, pas de persona ni de fiche de personnage :
  les personnages viennent du lorebook.
- Le « trigger » de world info de l'extension n'est pas nécessaire : le lore est activé par le texte lui-même.
- La taille du contexte est reprise de l'IA et du protocole, il n'y a pas de réglage pour elle.
- Une nouvelle section prend 3 parties avec 1 partie de contexte de chaque côté, car une partie d'histoire est bien plus longue qu'un message de chat.
  Vous pouvez modifier cela dans les paramètres (ci-dessous).
- Les onglets se déplacent avec les boutons fléchés, et non par glisser-déposer.
