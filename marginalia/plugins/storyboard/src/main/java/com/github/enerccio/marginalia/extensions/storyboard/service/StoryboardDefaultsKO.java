package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;

/** The built-in prompts, Korean. */
public class StoryboardDefaultsKO extends StoryboardDefaults {

    @Override
    public String scriptPrompt() {
        return blocks("""
                당신은 시나리오 작가입니다. %1$s 중 지정된 파트를 영화 한 장면의 대본으로 각색하세요.

                - %2$s 가 있으면 따르세요. 작가가 보고 싶은 것이 적혀 있습니다. 특정 대목을 지정하면 대본은 그 대목에서 시작하고 끝납니다. 파트에 내용이 더 있어도 그 앞뒤는 모두 빼세요.
                - 사건은 이야기의 순서를 지키고 새로 만들지 마세요. 생각과 서술은 카메라에 보이고 마이크에 들리는 것으로 바꾸세요.
                - 인물과 장소의 모습은 %3$s 와(과) 이야기에서 가져오세요.

                정확히 다음 구조의 Markdown으로 쓰고 앞뒤에 아무것도 붙이지 마세요.

                ## 배경
                장소와 시간, 빛, 분위기.

                ## 등장
                - 이름: 이 장면에서 입고 지닌 것

                ## 비트
                1. 일어나는 일. 현재형으로, 비트마다 행동이나 대화 하나.
                   - 이름: "하는 말" (어조)
                   - 소리: 들리는 것""");
    }

    @Override
    public String castPrompt() {
        return blocks("""
                %4$s 에 보이는 인물과 장소 중 아직 %5$s 에 없는 것을 나열하고, 각각 영상 모델을 위한 고정된 모습을 적으세요. 모습은 %3$s, 대본, %1$s 에서 가져오고, 언급이 없으면 어울리는 평범한 것을 고르세요.

                각 항목:
                - name: 대본에 적힌 대로
                - kind: CHARACTER 또는 PLACE
                - look: 문장 안에 들어갈 수 있는 {{language}} 15~25단어의 구. 이름은 넣지 않음. 인물: 나이, 체격, 피부, 머리, 얼굴, 옷. 장소: 종류, 재질, 색, 놓인 것. 모든 장면에서 변하지 않는 것만 씀. 행동, 분위기, 빛, 더러움, 젖음, 손상, 손에 들거나 걸치거나 내려놓는 물건은 쓰지 않음.
                - label: 다른 항목과 구별되는 {{language}} 3~6단어. 예: "the woman in the red coat\"""");
    }

    @Override
    public String clipsPrompt() {
        return blocks("""
                %4$s 을(를) 순서대로 영상의 클립으로 나누세요. 클립 하나는 약 {{seconds}}초이며, 행동 하나를 보여 주고 카메라 움직임은 많아야 하나입니다. 비트 하나에 여러 클립이 필요할 수 있습니다. 대본의 모든 비트를 다루세요.

                %6$s 이(가) 있으면 작가가 그 클립을 그대로 둡니다. 이미 보여 주는 내용의 클립은 쓰지 마세요.

                {{rules}}""");
    }

    @Override
    public String editPrompt() {
        return blocks("""
                영상의 클립 하나를 다룹니다. %7$s 에서 >>> 표시가 된 클립입니다. 다른 클립은 그 사이에 맞추기 위해 실려 있으니, 그것들이 보여 주는 것을 되풀이하지 마세요.

                {{task}}

                작가의 지시: {{instruction}}

                {{rules}}""");
    }

    @Override
    public String clipRules() {
        return blocks("""
                클립의 항목:
                - title: 짧은 제목
                - beat: 해당하는 대본 비트의 번호
                - seconds: 길이
                - shot: 샷의 크기와 각도
                - camera: 단 하나의 카메라 움직임, 또는 움직이지 않음
                - action: 일어나는 일, 현재형
                - light: 빛과 분위기
                - characters, place: %5$s 에 있는 그대로의 이름
                - lookNotes: 이 클립에서 %5$s 의 모습과 다른 점. 예: 더러움, 젖은 옷, 손에 든 물건. 다른 점이 없으면 비우고, 모습 자체는 절대 쓰지 않음
                - dialogue: 대사를 그대로, 1초에 두 단어까지. delivery 는 목소리와 말투이며 예: "low and hoarse", 이름은 절대 쓰지 않음. 긴 대사는 여러 클립에 나눔
                - sound: 그 밖의 소리
                - continues: 같은 장소, 같은 샷에서 앞 클립의 마지막 프레임부터 컷 없이 화면이 이어질 때만 true. 새 샷에서는 항상 false
                - endState: 클립이 끝날 때 누가 어디에 어떻게 있는지
                - prompt: 영상 모델을 위한 글
                - negativePrompt: 보여서는 안 되는 것, 없으면 비움

                프롬프트:
                - {{language}} 로 쓰고, 대사는 원래 언어로 둡니다.
                - 영상 모델은 이야기도 다른 클립도 모릅니다. 보이는 것을 모두 쓰고 "이전처럼"이라고 절대 쓰지 마세요.
                - %5$s 의 모든 인물과 장소의 이름은 [Mira] 처럼 대괄호로 쓰세요. 대괄호는 모습으로 바뀌므로 그 모습을 직접 묘사하지 마세요. 모습은 길기 때문에 각 이름은 긴 구가 자연스럽게 읽히는 곳에서 먼저 언급하고, "[Mira]'s hands"가 아니라 "the hands of [Mira]"로 쓰세요. 대사 밖에서는 괄호 없는 이름을 절대 쓰지 마세요.
                - lookNotes 의 내용도 문장에 어울리는 말로 쓰세요.
                - {{style}}""");
    }

    @Override
    public String task(ClipTask task) {
        return switch (task) {
            case REWRITE -> "지시대로 클립을 다시 쓰세요. 지시가 건드리지 않는 것은 그대로 두세요. 클립 하나로 답하세요.";
            case PROMPT -> "작가가 클립의 항목을 바꾸었습니다. 이 항목을 정확히 보여 주는 새 프롬프트를 쓰고 항목은 그대로 두세요. 클립 하나로 답하세요.";
            case SPLIT -> "클립을 합쳐서 같은 내용을 보여 주는 둘로 나누고 각각 길이를 정하세요. 컷이 더 낫지 않다면 두 번째는 첫 번째에 이어집니다. 클립 두 개로 답하세요.";
            case MERGE -> "클립을 바로 다음 클립과 합쳐 둘의 중요한 점을 보여 주는 하나로 만드세요. 클립 하나로 답하세요.";
            case INSERT -> "표시된 클립 바로 뒤, 다음 클립 앞에 올 새 클립을 쓰세요. 새 클립으로만 답하세요.";
        };
    }

    @Override
    public String style(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> "문체: 간결한 두 문장에서 다섯 문장. 샷, 누가 어디에, 행동, 카메라, 빛.";
            case LTX2 -> "문체: 현재형의 네 문장에서 여덟 문장으로 된 매끄러운 한 단락. 일어나는 순서대로. 먼저 샷, 그다음 장면, 행동, 카메라, 빛. 소리를 묘사하고, 대사는 따옴표에 넣어 어떤 목소리인지 함께 쓰세요.";
            case WAN22 -> "문체: 80~120단어. 대상, 장면, 움직임, 카메라, 빛, 화면의 느낌. 모델은 소리를 내지 않으므로 말과 소리는 빼세요. 말하는 인물은 입술을 움직입니다.";
            case CUSTOM -> "문체: 간결한 묘사 문장. 샷, 누가 어디에, 행동, 카메라, 빛, 소리.";
        };
    }
}
