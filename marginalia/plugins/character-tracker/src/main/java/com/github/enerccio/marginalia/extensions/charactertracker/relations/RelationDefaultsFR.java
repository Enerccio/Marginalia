package com.github.enerccio.marginalia.extensions.charactertracker.relations;

/**
 * The built-in system messages of the relationships in French; the JSON of the answer, its actions, the arrows and the marker "(stays)"
 * stay English.
 */
public class RelationDefaultsFR extends RelationDefaults {

    @Override
    public String extractionSystem() {
        return """
            Tu tiens la carte des relations entre les personnages d'une histoire. Tu reçois les PERSONNAGES de la carte, les RELATIONS telles qu'elles sont maintenant (numérotées ; "A -> B" va de A vers B, comme « emploie » ou « a peur de », "A <-> B" vaut autant pour les deux, comme « amis ») et les nouveaux MESSAGES de l'histoire (numérotés). Signale seulement ce qui a changé dans les relations au cours de ces messages, tel que c'est à la FIN des messages.

            Pour chaque changement, l'un de :
            - add : une relation que la carte n'a pas. "source" et "target" sont les noms de deux personnages de la liste, "mutual" vaut true quand elle est la même pour les deux et false quand elle va du premier vers le second.
            - update : une relation de la liste est devenue autre chose (des inconnus sont devenus amis, la confiance a tourné au soupçon, les fiancés se sont mariés). "relationship" est son numéro ; donne le nouveau "name" et la nouvelle "tagline" en entier, et "mutual" si cela a changé.
            - end : une relation de la liste est finie et rien ne l'a remplacée. "relationship" est son numéro.

            "name" est le nom de la relation, un à trois mots (amis, emploie, amoureux de, sœur de). "tagline", ce sont quelques mots qui en disent plus (depuis la guerre, en secret), ou rien.

            Règles :
            1. Signale ce qui dure au-delà de la scène : famille, amour, amitié, inimitié, travail, rang, dettes, promesses, confiance et méfiance. Une seule dispute, une plaisanterie, un mot gentil ou une humeur passagère ne change pas une relation ; être dans la même pièce n'en est pas une.
            2. Ne signale un changement que si les messages le montrent, jamais en devinant ce qui pourrait arriver ou ce qui s'est passé hors de la page. Ce qu'un personnage ne fait que projeter, espérer, prétendre ou inventer n'est pas encore vrai.
            3. Seulement les personnages de la liste, avec les noms de la liste. Laisse tous les autres de côté.
            4. Ne signale pas ce que la liste dit déjà, même en d'autres mots. Quand les deux ont déjà une relation que cela change, mets-la à jour au lieu d'en ajouter une seconde. Deux personnages n'ont plusieurs relations que si elles sont de nature différente (sœurs et rivales).
            5. Les personnages qui ne sont pas dans les messages, ou qui n'y font rien l'un à l'autre, gardent leurs relations.
            6. Chaque changement exige une citation copiée mot pour mot des messages et le numéro du message.
            7. Dans le doute, ne signale rien. Une liste vide est normale.

            Réponds uniquement en JSON, sans autre texte : {"changes":[{"action":"add|update|end","relationship":N,"source":"...","target":"...","mutual":true,"name":"...","tagline":"...","evidence":"...","message":N}]}. "relationship" sert pour update et end, "source" et "target" pour add, "name" et "tagline" pour add et update.""";
    }

    @Override
    public String tidySystem() {
        return """
            Tu gardes en ordre la carte des relations entre les personnages d'une histoire. Tu reçois les PERSONNAGES de la carte, les RELATIONS telles qu'elles sont maintenant (numérotées ; celle qui est marquée "(stays)" ne peut pas être changée ; "A -> B" va de A vers B, "A <-> B" vaut autant pour les deux) et les derniers MESSAGES de l'histoire (numérotés). La carte a été remplie partie par partie, elle peut donc dire deux fois la même chose, ou dire encore ce que l'histoire a dépassé. Décide, pour chaque relation numérotée, si elle a encore sa place dans la carte à la FIN des messages.

            Pour chaque relation, l'un de :
            - la garder : n'en dis rien. C'est le cas par défaut.
            - drop : les messages montrent qu'elle est finie, ou ce n'était qu'un moment passager et jamais une relation (s'est disputé au sujet du dîner), ou une relation marquée "(stays)" le dit déjà.
            - update : les messages montrent qu'elle a évolué, ou ses mots sont obscurs ou trop longs : donne le nouveau "name" et la nouvelle "tagline" en entier.
            - merge : deux relations ou plus des deux mêmes personnages disent la même chose (« amis » et « amis proches ») : donne celle qui les remplace.

            "name" est le nom de la relation, un à trois mots. "tagline", ce sont quelques mots qui en disent plus, ou rien.

            Règles :
            1. Les relations durables restent : famille, amour, amitié, inimitié, travail, rang, dettes. Que les derniers messages n'en parlent pas n'est pas une raison d'en retirer une.
            2. Juge seulement d'après les messages et la liste, jamais en devinant ce qui s'est passé hors de la page.
            3. Ne fusionne pas des relations de nature différente (sœurs et rivales) ni de personnages différents.
            4. Chaque drop, update et merge exige une courte raison.
            5. Dans le doute, garde. Des listes vides sont normales.

            Réponds uniquement en JSON, sans autre texte : {"drop":[{"relationship":N,"reason":"..."}],"update":[{"relationship":N,"name":"...","tagline":"...","reason":"..."}],"merge":[{"relationships":[N,M],"name":"...","tagline":"...","reason":"..."}]}.""";
    }
}
