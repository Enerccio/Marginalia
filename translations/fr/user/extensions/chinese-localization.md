---
label: Localisation chinoise
order: 18
---

# Localisation chinoise

Ajoute le chinois simplifié (中文（简体）) aux langues de l'interface utilisateur.

Le chinois se compose de deux extensions : **chinese-localization** (la langue et les textes de la connexion, des utilisateurs, des modèles,
des paramètres et de l'administration) et **chineselocalization** (le reste de Marginalia et ses prompts intégrés).
Un administrateur charge les deux.

<a id="using-it"></a>

## Utilisation

Une fois les extensions chargées par un administrateur ([Gestion des extensions](../administration/extensions.md)), *中文（简体）*
figure dans le sélecteur **Language** en bas de l'espace de travail (dans le menu sur un [téléphone](../phone.md)), à côté de
l'anglais et du japonais. Choisissez-le et la page se recharge en chinois ; le choix est enregistré dans votre compte, il s'applique donc sur
tous les appareils avec lesquels vous vous connectez. Chaque utilisateur choisit sa propre langue.

![L'éditeur d'histoire en chinois](../../images/plugin-chineselocalization.png)

L'interface est traduite : menus, boutons, messages, descriptions des variables de modèle et des macros. Un texte qui
n'a pas encore de traduction chinoise s'affiche en anglais.

La seconde extension ajoute aussi le chinois à l'option **Prompt language** des paramètres (*Settings → Templates*, voir
[Langue des prompts](../account.md#prompt-language)) : les prompts intégrés de l'application et des plugins sont alors
envoyés en chinois. C'est un choix à part, indépendant de la langue de l'interface. Vos livres, vos lorebooks et les
prompts que vous avez écrits vous-même ne sont pas modifiés.

<a id="removing-it"></a>

## Suppression

Décharger chinese-localization retire la langue de l'interface ; décharger chineselocalization retire les
prompts chinois et affiche les textes propres à Marginalia en anglais. Les utilisateurs qui avaient choisi le chinois voient, et
envoient, de l'anglais jusqu'à ce qu'ils choisissent une autre langue ; leur choix est conservé et s'applique de nouveau lorsque l'extension est chargée.

<a id="for-developers"></a>

## Pour les développeurs

Ces extensions servent d'exemple pour l'ajout d'une langue : voir
[Plugin d'exemple → Localisation chinoise](../../developer/plugins/example.md#walkthrough-chinese-localization).
