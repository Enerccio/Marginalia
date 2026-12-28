package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;

/** The built-in prompts, Chinese. */
public class StoryboardDefaultsZH extends StoryboardDefaults {

    @Override
    public String scriptPrompt() {
        return blocks("""
                你是一名编剧。请把 %1$s 中指定的部分改编成电影中一场戏的剧本。

                - 如有 %2$s，请遵循它：其中写明作者想看到什么。如果它指定了某个段落，剧本就从该段落开始并在该段落结束；即使各部分还有更多内容，也要略去其前后的一切。
                - 事件保持故事的顺序，不要添加。把思想和叙述转化为摄影机看得到、麦克风听得到的内容。
                - 每个节拍都要写完整，再短也要三到五句：谁做什么、怎么做；他们在哪里、周围有什么；姿势、双手、表情；什么在移动、破碎或变化，以及节拍如何结束。使用故事中的具体细节。只读剧本的人也必须能想象出画面。
                - 一个节拍是只有一个动作或一句短台词的瞬间，并在方括号中注明它在银幕上的时长，0.5 到 5 秒。一个眼神或一击很短，缓慢的动作或台词较长（每秒约两个词）。这些句子是把这一瞬间写得更细，而不是增加动作：醒来、坐起、环顾四周是三个节拍。场景需要多少节拍就写多少。
                - 人物和地点的外观取自 %3$s 和故事。

                严格按以下结构用 Markdown 书写，前后不要有任何其他内容：

                ## 场景
                地点和时间、光线、气氛。

                ## 在场
                - 姓名：在这场戏中的穿着和携带的物品

                ## 节拍
                1. [3.5 s] 发生的事，用现在时，用三到五个完整的句子写这一个动作：如何完成；姿势、双手和表情；周围有什么、如何运动；如何结束。下一个动作就是下一个节拍。
                   - 姓名：“说的话”（语气）
                   - 声音：听到的声音""");
    }

    @Override
    public String castPrompt() {
        return blocks("""
                列出 %4$s 中出现、但尚未在 %5$s 中的人物和地点，并为每一项给出供视频模型使用的固定外观。外观取自 %3$s、剧本和 %1$s；没有说明之处，选择朴素合适的外观。

                每一项：
                - name：与剧本写法一致
                - kind：CHARACTER 或 PLACE
                - look：一个可以放进句子里的 {{language}} 短语，15 到 25 个词，不含姓名。人物：年龄、体型、肤色、头发、面容、衣着。地点：类型、材质、颜色、陈设。只写在每个场景中都不变的内容：不写动作、气氛或光线，不写污渍、潮湿或破损，也不写拿着、戴上或放下的东西。
                - label：3 到 6 个 {{language}} 词，能与其他项区分，例如 "the woman in the red coat\"""");
    }

    @Override
    public String clipsPrompt() {
        return blocks("""
                把 %4$s 按顺序拆分成视频的片段。每个片段展示一个动作，最多一次镜头运动，最长 {{seconds}} 秒。一个节拍通常就是一个片段，时长取剧本方括号中的时长；只有需要剪切时才用多个片段，并把时长分给它们。要覆盖剧本的每个节拍。

                如果有 %6$s，作者会原样保留这些片段：不要为它们已经展示的内容再写片段。

                {{rules}}""");
    }

    @Override
    public String editPrompt() {
        return blocks("""
                处理视频的一个片段：%7$s 中标有 >>> 的那个。列出其他片段是为了让你的片段与前后衔接；不要重复它们展示的内容。

                {{task}}

                作者的指示：{{instruction}}

                {{rules}}""");
    }

    @Override
    public String clipRules() {
        return blocks("""
                片段的字段：
                - title：几个字
                - beat：所属的剧本节拍编号
                - seconds：时长，最短 0.5；取节拍的时长，只有台词需要时才更长
                - shot：景别和角度
                - camera：唯一的镜头运动，或说明镜头不动
                - action：发生的事，用现在时
                - light：光线和气氛
                - characters、place：与 %5$s 中一致的名称
                - lookNotes：此片段中与 %5$s 中外观不同之处，例如污渍、湿衣服或手中的物品；没有不同则留空，绝不写外观本身
                - dialogue：逐字的台词，每秒最多两个词；delivery 是嗓音和说话方式，例如 "low and hoarse"，绝不是姓名；较长的台词分到多个片段
                - sound：其他声音
                - continues：仅当画面在同一地点、同一镜头中不经剪切、从上一个片段的最后一帧继续时为 true；每个新镜头都为 false
                - endState：片段结束时谁在哪里、是什么状态
                - prompt：给视频模型的文本
                - negativePrompt：不应出现的内容，或留空

                提示词：
                - 用 {{language}} 书写；台词保留原来的语言。
                - 视频模型对故事和其他片段一无所知：写出所有看得到的内容。绝不要写“和之前一样”。
                - %5$s 中每个人物和地点的名称都写在方括号里，例如 [Mira]。方括号会被替换成外观，所以不要自己描述该外观。外观很长：每个名称第一次出现时放在长短语读来通顺的位置，并写成 "the hands of [Mira]"，绝不要写 "[Mira]'s hands"。在台词之外，绝不要写不带方括号的名称。
                - 也要写出 lookNotes 的内容，用词要融入句子。
                - {{style}}""");
    }

    @Override
    public String task(ClipTask task) {
        return switch (task) {
            case REWRITE -> "按指示重写这个片段。指示未涉及的内容保持不变。用一个片段作答。";
            case PROMPT -> "作者修改了片段的字段。写一个准确展示这些字段的新提示词，字段保持不变。用一个片段作答。";
            case SPLIT -> "把片段拆成两个，合起来展示同样的内容，各有自己的时长。除非剪切更好，否则第二个接续第一个。用两个片段作答。";
            case MERGE -> "把这个片段与紧随其后的片段合并成一个，展示两者的要点。用一个片段作答。";
            case INSERT -> "写一个紧接在标记片段之后、下一个片段之前的新片段。只用这个新片段作答。";
        };
    }

    @Override
    public String style(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> "风格：两到五个朴素的句子：景别、谁在哪里、动作、镜头、光线。";
            case LTX2 -> "风格：一个流畅的段落，四到八句，用现在时，按事情发生的顺序。先写景别，再写场景、动作、镜头和光线。描写声音，台词放在引号里，并说明是怎样的声音说的。";
            case WAN22 -> "风格：80 到 120 个词：主体、场景、动态、镜头、光线、画面质感。模型不生成声音，所以省略台词和声音；说话的人物嘴唇会动。";
            case CUSTOM -> "风格：朴素的描述性句子：景别、谁在哪里、动作、镜头、光线、声音。";
        };
    }
}
