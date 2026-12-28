package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;

/** The built-in prompts, French. */
public class StoryboardDefaultsFR extends StoryboardDefaults {

    @Override
    public String scriptPrompt() {
        return blocks("""
                Tu es scénariste. Adapte les parties indiquées du bloc %1$s en scénario d'une seule scène de film.

                - Suis le bloc %2$s, s'il existe : il dit ce que l'auteur veut voir. S'il désigne un passage, le scénario commence et finit avec ce passage ; laisse de côté tout ce qui précède et ce qui suit, même si les parties contiennent davantage.
                - Garde les événements dans l'ordre de l'histoire et n'en ajoute aucun. Transforme les pensées et la narration en ce qu'une caméra voit et qu'un micro entend.
                - Écris chaque temps fort en entier, trois à cinq phrases même s'il est bref : qui fait quoi et comment ; où sont les personnages et ce qui les entoure ; posture, mains, visage ; ce qui bouge, se brise ou change, et comment le temps fort se termine. Utilise les détails concrets de l'histoire. Qui ne lit que le scénario doit pouvoir se le représenter.
                - Un temps fort est un instant avec une seule action ou une courte réplique, et porte sa durée entre crochets, de 0.5 à 5 secondes : le temps qu'il prend à l'écran. Un regard ou un coup est bref, un mouvement lent ou une réplique plus long (environ deux mots par seconde). Les phrases décrivent cet instant de plus près, elles n'ajoutent pas d'actions : se réveiller, se redresser et regarder autour de soi sont trois temps forts. Écris autant de temps forts que la scène en demande.
                - Prends l'apparence des personnages et des lieux dans le bloc %3$s et dans l'histoire.

                Écris exactement cette structure, en Markdown, et rien avant ni après :

                ## Décor
                Où et quand, la lumière, l'ambiance.

                ## Présents
                - Nom : ce qu'il ou elle porte et tient dans cette scène

                ## Temps forts
                1. [3.5 s] Ce qui se passe, au présent, en trois à cinq phrases complètes sur cette seule action : comment elle se fait ; la posture, les mains et le visage ; ce qu'il y a autour et comment cela bouge ; comment elle finit. L'action suivante est le temps fort suivant.
                   - Nom : "Ce qui est dit" (comment)
                   - Son : ce qu'on entend""");
    }

    @Override
    public String castPrompt() {
        return blocks("""
                Liste les personnages et les lieux visibles dans le bloc %4$s qui ne sont pas encore dans le bloc %5$s, chacun avec une apparence fixe pour un modèle vidéo. Prends l'apparence dans le bloc %3$s, le scénario et le bloc %1$s ; s'ils ne disent rien, choisis quelque chose de simple qui convient.

                Pour chaque entrée :
                - name : comme l'écrit le scénario
                - kind : CHARACTER ou PLACE
                - look : un groupe de 15 à 25 mots en {{language}} qui peut s'insérer dans une phrase, sans le nom. Personnage : âge, carrure, peau, cheveux, visage, vêtements. Lieu : type de lieu, matériaux, couleurs, ce qui s'y trouve. Seulement ce qui reste identique dans toutes les scènes : sans action, ambiance ni lumière, sans saleté, humidité ni dégâts, rien qui soit tenu, mis ou posé.
                - label : 3 à 6 mots en {{language}} qui distinguent l'entrée des autres, par exemple "the woman in the red coat\"""");
    }

    @Override
    public String clipsPrompt() {
        return blocks("""
                Découpe le bloc %4$s en clips d'une vidéo, dans l'ordre. Un clip montre une action avec au plus un mouvement de caméra et dure au plus {{seconds}} secondes. Un temps fort est d'ordinaire un clip, avec la durée que le scénario donne entre crochets ; n'en utilise plusieurs que s'il faut une coupe, et répartis la durée entre eux. Couvre tous les temps forts du scénario.

                S'il y a un bloc %6$s, l'auteur garde ces clips tels quels : n'écris pas de clip pour ce qu'ils montrent déjà.

                {{rules}}""");
    }

    @Override
    public String editPrompt() {
        return blocks("""
                Travaille sur un clip d'une vidéo : celui marqué par >>> dans le bloc %7$s. Les autres sont là pour que le tien s'insère entre eux ; ne répète pas ce qu'ils montrent.

                {{task}}

                Consigne de l'auteur : {{instruction}}

                {{rules}}""");
    }

    @Override
    public String clipRules() {
        return blocks("""
                Les champs d'un clip :
                - title : quelques mots
                - beat : le numéro du temps fort du scénario auquel il appartient
                - seconds : la durée, à partir de 0.5 ; celle du temps fort, plus longue seulement si les répliques l'exigent
                - shot : la taille et l'angle du plan
                - camera : l'unique mouvement de caméra, ou le fait qu'elle ne bouge pas
                - action : ce qui se passe, au présent
                - light : la lumière et l'ambiance
                - characters, place : les noms comme dans le bloc %5$s
                - lookNotes : ce qui diffère dans ce clip de l'apparence du bloc %5$s, par exemple la saleté, des vêtements mouillés ou un objet en main ; vide si rien ne diffère, jamais l'apparence elle-même
                - dialogue : les répliques mot pour mot, deux mots par seconde au plus ; delivery est la voix et la manière de parler, par exemple "low and hoarse", jamais un nom ; répartis les répliques plus longues sur plusieurs clips
                - sound : les autres sons
                - continues : true seulement si l'image reprend à la dernière image du clip précédent sans coupe, dans le même lieu et le même plan ; false à chaque nouveau plan
                - endState : qui est où, et comment, à la fin du clip
                - prompt : le texte pour le modèle vidéo
                - negativePrompt : ce qui ne doit pas se voir, ou vide

                Le prompt :
                - Écris-le en {{language}} ; les répliques restent dans leur langue.
                - Le modèle vidéo ne sait rien de l'histoire ni des autres clips : dis tout ce qu'on voit. N'écris jamais "comme avant".
                - Écris entre crochets le nom de chaque personnage et de chaque lieu du bloc %5$s, par exemple [Mira]. Les crochets sont remplacés par l'apparence, ne la décris donc pas toi-même. Elle est longue : cite chaque nom la première fois là où un long groupe de mots se lit bien, et écris "the hands of [Mira]", jamais "[Mira]'s hands". En dehors des répliques, n'écris jamais un nom sans ses crochets.
                - Dis aussi ce que disent les lookNotes, avec des mots qui s'intègrent à la phrase.
                - {{style}}""");
    }

    @Override
    public String task(ClipTask task) {
        return switch (task) {
            case REWRITE -> "Réécris le clip selon la consigne. Garde ce qu'elle ne touche pas. Réponds avec un clip.";
            case PROMPT -> "L'auteur a modifié les champs du clip. Écris un nouveau prompt qui montre exactement ces champs et laisse les champs tels quels. Réponds avec un clip.";
            case SPLIT -> "Divise le clip en deux qui montrent ensemble la même chose, chacun avec sa durée. Le second continue le premier, sauf si une coupe est préférable. Réponds avec deux clips.";
            case MERGE -> "Fusionne le clip avec celui qui le suit en un seul qui montre l'essentiel des deux. Réponds avec un clip.";
            case INSERT -> "Écris un nouveau clip qui vient juste après le clip marqué et avant le suivant. Réponds avec le nouveau clip seulement.";
        };
    }

    @Override
    public String style(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> "Style : deux à cinq phrases simples : le plan, qui et où, l'action, la caméra, la lumière.";
            case LTX2 -> "Style : un paragraphe fluide de quatre à huit phrases au présent, dans l'ordre des événements. Nomme d'abord le plan, puis la scène, l'action, la caméra et la lumière. Décris les sons et mets les répliques entre guillemets, avec la voix qui les dit.";
            case WAN22 -> "Style : 80 à 120 mots : le sujet, la scène, le mouvement, la caméra, la lumière, le rendu de l'image. Le modèle ne produit pas de son, omets donc paroles et sons ; un personnage qui parle remue les lèvres.";
            case CUSTOM -> "Style : des phrases descriptives simples : le plan, qui et où, l'action, la caméra, la lumière, le son.";
        };
    }
}
