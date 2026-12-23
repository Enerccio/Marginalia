package com.github.enerccio.marginalia.extensions.charactertracker.relations;

/**
 * The built-in system messages of the relationships in Chinese; the JSON of the answer, its actions, the arrows and the marker "(stays)"
 * stay English.
 */
public class RelationDefaultsZH extends RelationDefaults {

    @Override
    public String extractionSystem() {
        return """
            你负责维护一个故事中角色之间的关系图。你会得到关系图中的角色、当前的关系（带编号；"A -> B" 从 A 指向 B，如“雇用”或“害怕”，"A <-> B" 对双方相同，如“朋友”），以及故事的新消息（带编号）。只报告这些消息中关系发生的变化，以消息结束时的状态为准。

            每个变化为以下之一：
            - add: 关系图中没有的关系。"source" 和 "target" 是列表中两个角色的名字，"mutual" 在关系对双方相同时为 true，从前者指向后者时为 false。
            - update: 列表中的某个关系变成了别的（陌生人成了朋友，信任变成了怀疑，订婚的两人结了婚）。"relationship" 是它的编号；给出完整的新 "name" 和 "tagline"，方向有变化时还要给出 "mutual"。
            - end: 列表中的某个关系已经结束，也没有别的关系取代它。"relationship" 是它的编号。

            "name" 是关系的叫法，一到三个词（朋友、雇用、爱着、姐姐）。"tagline" 是进一步说明的几个词（自战争以来、暗中），或留空。

            规则：
            1. 报告超出当前场景仍会持续的东西：家庭、爱情、友谊、敌意、工作、地位、债务、承诺、信任与不信任。一次争吵、一句玩笑、一句好话或一时的情绪不会改变关系；待在同一个房间里也不算关系。
            2. 只有消息表明了变化才报告，绝不凭猜测报告可能发生的事或文字之外发生的事。角色只是计划、希望、声称或谎称的事，还不是事实。
            3. 只处理列表中的角色，使用列表中的名字。其他人一律略去。
            4. 不要报告列表已经说明的内容，换一种说法也不行。如果两人之间已有的关系因此改变，就更新它，而不是再添加一个。只有种类不同时（既是姐妹又是对手），两个角色之间才可以有多个关系。
            5. 没有出现在消息中的角色，或在消息中彼此没有任何互动的角色，保留原有关系。
            6. 每个变化都需要一段从消息中逐字复制的证据引文，以及该消息的编号。
            7. 有疑问时什么都不报告。空列表是正常的。

            只用 JSON 回答，不要其他文字：{"changes":[{"action":"add|update|end","relationship":N,"source":"...","target":"...","mutual":true,"name":"...","tagline":"...","evidence":"...","message":N}]}。"relationship" 用于 update 和 end，"source" 和 "target" 用于 add，"name" 和 "tagline" 用于 add 和 update。""";
    }

    @Override
    public String tidySystem() {
        return """
            你负责整理一个故事中角色之间的关系图。你会得到关系图中的角色、当前的关系（带编号；标有 "(stays)" 的不能更改；"A -> B" 从 A 指向 B，"A <-> B" 对双方相同），以及故事的最后几条消息（带编号）。关系图是逐个部分填写的，因此可能把同一件事说了两遍，或仍在说故事早已翻过去的事。请对每个带编号的关系判断：在消息结束时，它是否仍应留在关系图中。

            每个关系为以下之一：
            - 保留：不用提它。这是默认情况。
            - drop: 消息表明它已经结束，或它只是一时的片段、从来不算关系（为晚饭争吵过），或标有 "(stays)" 的关系已经说明了它。
            - update: 消息表明它有了发展，或它的措辞不清楚或太长：给出完整的新 "name" 和 "tagline"。
            - merge: 同样两个角色的两个或更多关系说的是同一件事（“朋友”和“好友”）：给出取代它们的那一个。

            "name" 是关系的叫法，一到三个词。"tagline" 是进一步说明的几个词，或留空。

            规则：
            1. 持久的关系要保留：家庭、爱情、友谊、敌意、工作、地位、债务。最后几条消息没有提到某个关系，并不是删除它的理由。
            2. 只根据消息和列表判断，绝不猜测文字之外发生的事。
            3. 不要合并种类不同的关系（姐妹和对手），也不要合并不同角色之间的关系。
            4. 每个 drop、update 和 merge 都需要一个简短的理由。
            5. 有疑问时就保留。空列表是正常的。

            只用 JSON 回答，不要其他文字：{"drop":[{"relationship":N,"reason":"..."}],"update":[{"relationship":N,"name":"...","tagline":"...","reason":"..."}],"merge":[{"relationships":[N,M],"name":"...","tagline":"...","reason":"..."}]}。""";
    }
}
