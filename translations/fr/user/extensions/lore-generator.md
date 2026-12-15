---
label: Lore Generator
order: 10
---

# Lore Generator

Laisse le modèle écrire pour vous le contenu d'une [entrée de lorebook](../lorebooks/entries.md). Il lit le lore que vous avez déjà,
de sorte que la nouvelle entrée s'accorde avec le monde, puis compacte le résultat sous la forme courte et dense dans laquelle les entrées de lore fonctionnent le mieux.

!!!
Lore Generator fonctionne dans la [disposition pour téléphone](../phone.md#extensions) : le bouton baguette se trouve dans la ligne d'une entrée, et la fenêtre place le prompt au-dessus du résultat.
!!!

<a id="opening-the-generator"></a>

## Ouvrir le générateur

Une fois l'extension installée, chaque ligne de l'éditeur de lorebook reçoit un bouton baguette (**Generate lore entry**). Il ouvre
le générateur pour cette entrée. Si l'entrée a déjà du contenu, la boîte de dialogue l'indique en haut : copier le résultat dans
l'entrée remplace le contenu.

D'autres extensions peuvent ouvrir la même fenêtre pour un texte qui leur est propre : **Write with the Lore Generator** dans la boîte de dialogue d'un
[PNJ temporaire](temporary-npcs.md). Le modèle voit alors tout le lore du livre, et **Use the text** prend la place de
**Copy to Lore Entry** : il renvoie le texte compacté à cette boîte de dialogue et ferme la fenêtre. Rien n'est mémorisé
avec une entrée de lore.

L'[éditeur plein écran](../lorebooks/lorebooks.md#editing-in-full-screen) a aussi la baguette : dans chaque ligne de sa liste
d'entrées, et sous le nom **Generate lore entry** dans la ligne du nom d'un onglet d'entrée. Ce que vous copiez dans l'entrée apparaît aussitôt dans son onglet.
Ouvert depuis un livre (son onglet *Lorebook*, ou l'onglet lorebook de l'histoire), l'éditeur connaît le livre, de sorte que le livre paie
le modèle comme sur la page du lorebook.

Le générateur démarre avec votre **Default Model** et votre **Default Protocol** de *Settings*, voir
[Compte et réglages](../account.md). Les listes **Model** et **Protocols** sous l'en-tête de la boîte de dialogue permettent d'utiliser
un autre modèle ou un autre protocole pour cette génération (le choix n'est pas enregistré) ; le protocole est facultatif. Sans modèle, la boîte de dialogue
n'affiche qu'un avertissement.

![Le générateur de lore](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## Ce que voit le modèle

Les deux choix en haut de la boîte de dialogue déterminent quel lore entre dans la requête :

| Choix | |
|---|---|
| **Current Lorebook** (par défaut) / **All Lore** | Seulement les entrées du lorebook où se trouve l'entrée, sans ses [sous-lorebooks](../lorebooks/lorebooks.md) ; ou les entrées de ce lorebook avec tous ses sous-lorebooks. |
| **Only up to position (n)** (par défaut) / **All entries** | *n* est l'ordre de l'entrée. Seules les entrées qui la précèdent sont montrées (un ordre inférieur, ou le même ordre et créées plus tôt), de sorte que le modèle s'appuie sur ce qui existe déjà et ne reçoit pas de lore écrit après l'entrée. *All entries* montre tout. |

L'entrée que vous générez n'est jamais incluse, qu'elle ait du contenu ou non. Que d'autres entrées ou lorebooks soient
activés ou non, leurs tags, leurs filtres et leur mode d'insertion sont ignorés : ce que vous choisissez ici est ce qui est envoyé, dans
l'ordre où les entrées sont insérées dans un prompt. Les modèles des entrées sont traités comme d'habitude.

## Prompts

Le prompt de génération est ce que vous demandez au modèle d'écrire. Les prompts sont listés dans la boîte à côté des choix, dans la
même ligne du haut ; le texte de celui qui est sélectionné se trouve dans la zone de texte à gauche, et vous pouvez le modifier pour une seule
génération sans l'enregistrer. Les deux moitiés de la boîte de dialogue sont séparées par un séparateur que vous pouvez faire glisser.

| Bouton | |
|---|---|
| **Save** | Enregistre le texte sous le nom sélectionné. |
| **Save as** | Demande un nom et enregistre le texte comme nouveau prompt (ou remplace celui de ce nom, après confirmation). |
| **Delete** | Supprime le prompt sélectionné. Quand le dernier est supprimé, le prompt intégré `DEFAULT` revient. |

Le prompt intégré contient des marqueurs entre crochets (le sujet, les détails à inclure, la longueur, la structure) :
remplissez-les avant de le lancer. Les prompts appartiennent à votre compte, et celui que vous avez utilisé en dernier est de nouveau sélectionné à la prochaine ouverture
de la boîte de dialogue.

<a id="managing-the-prompts-in-the-settings"></a>

### Gérer les prompts dans les réglages

*Settings → Extension Settings → Lore Generator* liste tous vos prompts de génération avec la première ligne de chacun. Sélectionnez-en un
pour modifier son texte sous la liste. **New** ajoute un prompt vide sous un nom que vous donnez, **Rename** change le nom (le
prompt garde sa place et reste celui utilisé en dernier s'il l'était), **Duplicate** copie le prompt sélectionné juste en dessous sous le nom
*nom (copy)*, et **Delete** le supprime après confirmation ; quand le dernier est supprimé, le prompt intégré `DEFAULT`
revient. Comme les autres réglages, les modifications sont enregistrées quand vous cliquez sur **Save** sur la page des réglages.

<a id="generation-and-compaction"></a>

## Génération et compaction

Le côté droit comporte deux onglets.

**Generation** - **Run Generation** envoie le lore suivi du prompt de génération. La réponse apparaît au fur et à mesure
de l'écriture, avec le raisonnement du modèle (quand il en donne un) dans une section *Thinking Process* au-dessus. **Stop** (à la place de
*Run Generation*) l'interrompt ; ce qui a été écrit jusque-là est conservé.

**Compaction** - disponible dès qu'il y a une génération. **Run Compaction** envoie le même lore suivi du
prompt de compaction, avec le texte généré à l'intérieur, et le modèle le condense en une entrée compacte. Le prompt
de compaction se règle dans *Settings → Extension Settings → Lore Generator* ; quand il est vide, le prompt intégré est utilisé (il
retire la prose et garde les faits). Relancer la génération supprime la compaction.

![La compaction d'une entrée générée](../../images/plugin-loregenerator-compaction.png)

Pendant que le modèle travaille, tous les contrôles sont figés sauf **Stop** ; vous ne pouvez pas non plus fermer la boîte de dialogue.

<a id="remembered-per-entry"></a>

### Mémorisé par entrée

Quand vous faites **Copy to Lore Entry**, les options de cette génération sont stockées avec l'entrée : le texte du prompt, le prompt
enregistré dont il provient, les choix de lore et d'entrées et les catégories de noms cochées. Rouvrir le générateur pour cette entrée
les rétablit, avec priorité sur le prompt utilisé en dernier et sur vos catégories de noms enregistrées. Une entrée qui n'a
jamais été générée s'ouvre avec les valeurs par défaut habituelles. Les options appartiennent à l'entrée : elles suivent donc les sauvegardes et
les exportations du lorebook.

<a id="tools"></a>

### Outils

Quand une suite d'[outils pour le modèle](tools.md) est installée (des noms du [Name generator](name-generator.md) ou du
[Name provider](name-provider.md), des lieux du [Place provider](place-provider.md)), la ligne du haut comporte un bouton **Tools**.
Il ouvre la fenêtre où vous choisissez les suites, et pour celles qui ont des catégories lesquelles, que le modèle peut utiliser ; voir
[Outils pour le modèle](tools.md) pour son fonctionnement. Tant que quelque chose est coché, le modèle peut appeler les outils pendant la
génération (pas pendant la compaction), et l'indication de chaque suite qu'il reçoit est ajoutée à la fin du prompt de génération. Le choix
est enregistré avec votre compte et avec l'entrée.

<a id="attachments"></a>

### Pièces jointes

Sous le prompt, vous pouvez ajouter des fichiers que le modèle doit regarder : images de référence, une carte, une fiche de personnage. Déposez-les sur
la zone d'envoi, choisissez-les, ou collez-les dans le prompt avec Ctrl+V (une capture d'écran ou un fichier copié devient une
pièce jointe ; le texte collé est inséré comme d'habitude). 20 Mo au maximum chacune. Elles sont listées avec leur nom, leur type et leur taille, et le bouton
corbeille en retire une. Elles sont envoyées avec la génération, pas avec la compaction, et vous ne pouvez en ajouter ou en supprimer que lorsqu'aucune
génération n'est en cours.

La possibilité pour le modèle de les utiliser dépend du modèle et du [fournisseur d'inférence](../inference-providers.md) : les images
sont envoyées comme images, l'audio seulement en WAV ou MP3, les autres fichiers comme fichiers. Quand le fournisseur refuse une pièce jointe, vous recevez un
message et rien n'est généré.

<a id="copying-the-result"></a>

## Copier le résultat

**Copy to Lore Entry** est disponible quand la compaction a un résultat. Le texte compacté devient le **contenu** de
l'entrée, et le texte généré avant la compaction va dans sa **note**. Les deux sont remplacés. Si la compaction
est un seul bloc de code (le prompt intégré le demande, pour que le texte soit facile à copier), le bloc de code autour est
retiré. Le lorebook est actualisé et la boîte de dialogue reste ouverte ; **Exit** la ferme.
<a id="commands"></a>

## Commandes

Le générateur fonctionne aussi sans la boîte de dialogue, sous la forme de trois [commandes](../commands/index.md) pour la ligne de commande et pour les
[agents](../agents.md). Elles font les deux mêmes étapes que la boîte de dialogue et, comme elle, ne stockent rien : elles renvoient
le texte, et le placer dans une entrée (ce que fait **Copy to Lore Entry**) revient à l'appelant ; les trois ne font donc que lire. Le
lorebook et l'entrée sont donnés par leur numéro, comme dans `/list-lorebooks` et `/list-lore-entries` ; le modèle et le protocole sont
vos valeurs par défaut.

| Commande | Ce qu'elle fait |
|---|---|
| `/list-lore-templates [template]` | Liste vos prompts de génération enregistrés (nom, longueur, début du texte) et celui utilisé en dernier. Avec un nom, elle renvoie le texte complet de ce prompt. |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | Génère un texte avec le lore du lorebook, le compacte (comme `/compact-lore-entry`) et renvoie le texte compacté ; avec `compact` `false`, elle renvoie le texte généré tel quel. Le texte envoyé est un modèle suivi du prompt de l'appelant (voir plus bas). Avec `images`, le modèle regarde aussi des images, comme avec les pièces jointes de la boîte de dialogue. |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | Compacte le texte avec le même lore et renvoie le résultat, sans le bloc de code autour. |

L'entrée à laquelle le texte est destiné détermine le lore que voit le modèle. Donnez son identifiant ou son numéro comme `entry` (et le `lorebook` où elle se trouve, par identifiant ou par numéro, quand vous donnez le numéro) et le lore est le même que dans
la boîte de dialogue : avec `limit` `UP_TO_POSITION` (par défaut), les entrées qui la précèdent, jamais l'entrée elle-même. Une entrée qui
n'existe pas encore n'a pas de numéro : donnez à la place le `order` qu'elle aura (le `order` de `/list-lore-entries`, le plus bas vient en premier)
et le modèle voit les entrées qui précèdent cet ordre ; sans l'un ni l'autre, le texte est écrit pour une nouvelle entrée placée après toutes les autres.
`scope` vaut `CURRENT_LOREBOOK` (par défaut) ou `ALL_LORE`, `limit` vaut `UP_TO_POSITION` ou `ALL_ENTRIES`, comme dans la boîte de dialogue.

Une génération ne vaut que par son prompt : la commande part donc toujours de l'un de vos prompts de génération enregistrés (voir
[Prompts](#prompts)) : celui nommé dans `template`, ou celui utilisé en dernier si aucun n'est nommé. Le `prompt` de l'appelant
le suit sous le titre *Task for this entry* ; c'est là que vont le sujet, les faits, la longueur et les sections,
ce que demande le modèle. `template` `none` envoie le prompt seul, pour un appelant qui a rédigé lui-même tout le
prompt, par exemple après avoir obtenu le texte d'un modèle avec `/list-lore-templates` et l'avoir modifié. Une commande
appelée avec un modèle et sans prompt envoie uniquement le modèle.

Les `images` de `/generate-lore-entry` sont les images que la boîte de dialogue joindrait à la génération. Un [agent](../agents.md) passe une liste de
chemins de fichiers image de son espace de travail (`/refs/map.png` ; 8 au maximum, PNG, JPEG, GIF ou WebP, réduites si elles sont grandes), que vous y déposez avec
**Upload file** dans l'onglet Workspace. La barre de commandes ne permet pas de nommer une image, donc `images` est réservé aux agents. C'est votre modèle par défaut qui regarde les
images : s'il n'accepte pas les images, la commande échoue et le dit. Seule la génération accepte des images, comme dans la boîte de dialogue ; la compaction travaille sur le texte seul.

Le paramètre `compact` de `/generate-lore-entry` vaut `true` par défaut : la commande génère et compacte en un seul appel, de sorte qu'un [agent](../agents.md) n'a besoin que d'une commande et ne peut pas oublier la seconde étape. Passez `compact` `false` pour obtenir le long texte généré (par exemple pour le relire ou le modifier), et lancez `/compact-lore-entry` dessus plus tard.

Le modèle ne reçoit aucun outil ici. Un appelant qui veut des noms les demande d'abord, avec `/generate-names` du
[Name generator](name-generator.md) ou `/pick-real-names` du [Name provider](name-provider.md), et écrit ceux qui lui
plaisent dans le prompt. Un agent peut aussi prendre le texte d'un modèle avec `/list-lore-templates`, le modifier et passer le
résultat comme prompt.

<a id="storage"></a>

## Stockage

Les prompts et le prompt de compaction sont stockés avec vos réglages, de sorte que les [sauvegardes de la base de données](../administration/database-backups.md)
les incluent. Rien n'est stocké avec le lorebook ; le texte généré n'existe que dans la boîte de dialogue, jusqu'à ce que vous le copiiez.
