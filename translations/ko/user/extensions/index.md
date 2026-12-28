---
label: 확장 기능
order: 930
icon: plug
---

# 확장 기능

확장 기능은 애플리케이션 자체를 바꾸지 않고 Marginalia에 기능을 더해 줍니다. Marginalia에는 서른 개의 확장 기능이 함께 제공됩니다.

| 확장 기능 | 추가되는 기능 |
|---|---|
| [xAI Grok](grok.md) | xAI의 Grok 모델을 xAI 자체 API로 사용하는 추론 제공자입니다. 추론 과정은 답변과 따로 표시됩니다. |
| [Arc Outline](arc-outline.md) | 책의 아크와 그 챕터를 상태와 함께 사이드바에 보여 줍니다. 모델이 아크를 대신 써 줄 수도 있습니다. |
| [Anthropic Claude](anthropic.md) | Anthropic의 Claude 모델을 Anthropic 자체 API로 사용하는 추론 제공자입니다. 사고 요약이 추론 과정으로 표시됩니다. |
| [Audiobook](audiobook.md) | 음성 서버를 이용해 책을 오디오북으로 만듭니다. 화자와 등장인물마다 목소리를 정하고, 스튜디오에서 최종본을 다듬고, 챕터 표시가 들어간 mp3로 내보냅니다. [음성 서버 설정하기](audiobook-server.md). |
| [Author's Note](authors-note.md) | 책의 모든 생성 요청에 끼워 넣는, 모델에게 보내는 메모입니다. |
| [Beta Readers](beta-readers.md) | 직접 만들어 낸 독자(페르소나)와 책에 대해 대화합니다. 일대일로도, 그룹으로도 할 수 있습니다. |
| [Book Description Generator](book-description-generator.md) | 이야기의 일정 범위를 바탕으로 모델이 책의 이름과 설명을 써 줍니다. About 탭의 버튼으로 실행합니다. |
| [Chapter Marker](chapter-marker.md) | 각 파트의 Markdown 제목을 이용해 이야기 개요에 챕터 제목을 표시합니다. |
| [Character Tracker](character-tracker.md) | 책의 등장인물과 그들의 관계를 관리하고, 모델이 이야기를 읽고 이를 갱신할 수 있습니다. 관계도도 제공됩니다. |
| [Conlang Translator](conlang-translator.md) | 직접 설명한 인공 언어로 등장인물의 대사를 보여 줍니다. 모델에게는 영어 원문이 그대로 전달되고, 독자는 클릭해서 원문을 볼 수 있습니다. |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | 도구 결과에 다른 역할을 요구하는 구형 Gemma 4 모델에서도 함수 호출이 동작하게 해 줍니다. 최신 채팅 템플릿에서는 필요하지 않습니다. |
| [Google Gemini](google-genai.md) | Google의 Gemini 모델을 Google 자체 API로 사용하는 추론 제공자입니다. 사고 요약이 추론 과정으로 표시됩니다. |
| [Image Generator](image-generator.md) | 이야기의 한 파트에 맞는 이미지를 만듭니다. 모델이 프롬프트를 쓰면 ComfyUI 또는 OpenAI 방식의 이미지 API가 그림을 그리고, 다시 뽑거나 채택할 수 있습니다. |
| [Prompt History](prompt-history.md) | 세션에서(그리고 에이전트 실행마다) 모델에 보낸 최근 20개의 요청을 답변과 추론 과정까지 함께 보관합니다. 플러그인을 디버깅하거나 프롬프트를 확인할 때 쓰며, 설정 → Extension Settings 또는 에이전트의 콘솔에서 엽니다. |
| [Prompt Inspector](prompt-inspector.md) | 생성에 쓰이는 프롬프트를 보여 주고, 모델에 보내기 전에 확인을 받습니다. 이야기의 설정 메뉴에서 켜고 끌 수 있습니다. |
| [Instruction Exporter](instruction-exporter.md) | 이야기의 지시문, 장면 설정, 등장인물을 클립보드에 복사합니다. |
| [Knowledge Tracker](knowledge-tracker.md) | 추적 중인 각 등장인물이 아는 것과 모르는 것을 프롬프트에 넣어, 모델이 등장인물에게 알 수 없는 지식을 부여하지 않도록 합니다. |
| [Lore Generator](lore-generator.md) | 이미 갖고 있는 로어를 바탕으로 모델이 로어북 항목의 내용을 써 줍니다. |
| [Lore Updater](lore-updater.md) | 한 책 안에서 이야기가 바꾸어 가는 로어 항목의 버전을 관리합니다. 각 턴은 그 파트에서 유효한 버전을 사용하고, Lore 탭에서 이를 편집할 수 있습니다. 모델이 이야기를 읽고 새 버전을 제안할 수도 있으며, 버전을 항목에 직접 써 넣을 수도 있습니다. |
| [Lorebook VCS](lorebook-vcs.md) | 로어북 항목의 변경 이력을 관리합니다. |
| [Manga Generator](manga-generator.md) | 이야기의 일부를 페이지와 컷으로 구성된 만화 대본과 이미지 생성 태그로 바꿉니다. |
| [Tools for the model](tools.md) | 생성기의 **도구** 버튼입니다. 모델이 사용할 수 있는 도구 모음(이름, 장소 등)과 그 안의 카테고리를 정합니다. |
| [Name generator](name-generator.md) | 모델이 이름을 지어내는 대신 사용할 이름을 제공합니다. 마르코프 체인 기반의 이름 목록 약 1270개가 들어 있습니다. |
| [Name provider](name-provider.md) | 모델이 골라 쓸 수 있는 실제 이름을 제공합니다. 약 100개국의 이름과 성을 원래 표기와 함께 담고 있습니다. |
| [Place provider](place-provider.md) | 모델이 찾아볼 수 있는 실제 장소를 제공합니다. 도시, 바다, 만, 강, 산 등을 좌표와 국가 정보와 함께 담고 있으며, 어떤 장소의 주변과 두 장소 사이의 거리도 알려 줍니다. |
| [Real Language Translator](real-language-translator.md) | 등장인물의 대사를 실제 언어(일본이 배경인 이야기라면 일본어)로 보여 줍니다. 모델에게는 영어 원문이 그대로 전달되고, 독자는 클릭해서 원문을 볼 수 있습니다. |
| [Reviewer](reviewer.md) | 모델이 이야기의 파트를 읽고 독자 반응이나 평을 써 줍니다. |
| [Side Query](side-query.md) | 이야기 옆에서 책에 대해 모델과 나누는 대화입니다. |
| [Converter](sillytavern-converter.md) | 이야기 옆에 SillyTavern 채팅과, 모델이 그 채팅을 바탕으로 준비한 턴 세부 내용을 보여 주어 채팅을 이야기로 다시 쓸 수 있게 해 줍니다. 또는 (백업이나 책 자체에서 가져온) 예전 책의 파트와 그 지시문을 불러와 다시 초안을 쓸 수 있게 해 줍니다. |
| [State Tracker](state-tracker.md) | 추적 중인 등장인물의 현재 상태(옷차림, 소지품, 손에 든 무기, 부상, 기분, 또는 직접 만든 카테고리)를 프롬프트에 넣어 모델이 이를 지키도록 합니다. |
| [Story Notes](story-notes.md) | 줄거리, 아이디어, 세계관 규칙을 적는, 태그와 페이지 간 링크가 있는 나만의 작은 위키를 사이드바에 제공합니다. 플롯 마법사와 에이전트는 허용한 페이지를 읽고 수정할 수 있습니다. |
| [Storyboard](storyboard.md) | 이야기의 장면을 대본과, 영상 모델용 프롬프트가 붙은 짧은 클립으로 바꾸고, 완성된 영상을 순서대로 재생합니다. |
| [Temporary NPCs](temporary-npcs.md) | 조연 인물을 이름과 텍스트로 관리합니다. 모든 책, 한 폴더, 또는 한 책 단위로 보관할 수 있고, 체크 상자로 책의 턴 프롬프트에 포함할지 정합니다. Lore Generator가 이들을 써 줄 수도 있습니다. |
| [Read Aloud](tts-reader.md) | 뷰어에서 공개된 책을 기기의 음성으로 소리 내어 읽어 줍니다. |
| [Chinese localization](chinese-localization.md) | 사용자 인터페이스 언어로 중국어 간체를 추가합니다. |

<a id="installing"></a>

## 설치

확장 기능은 **관리자**가 Marginalia 전체 설치본에 대해 *Admin → Extensions*에서 설치합니다.
확장 기능은 JAR 파일이며, **확장 기능 불러오기 (.jar)**로 업로드합니다. 자세한 내용은 [확장 기능 관리](../administration/extensions.md)를 참고하세요.

설치된 확장 기능은 모든 사용자가 사용할 수 있습니다. Marginalia가 실행되는 중에 불러온 확장 기능은 그 이후에 여는 창에 나타납니다. 책을 닫았다가 다시 열거나 페이지를 새로 고치면 볼 수 있습니다.

!!!warning 버전을 맞춰 사용하세요
확장 기능은 특정 Marginalia 버전의 사용자 인터페이스에 연결됩니다. 다른 버전용으로 만든 확장 기능은 동작하지 않거나 애플리케이션의 일부를 망가뜨릴 수 있습니다.
사용 중인 Marginalia 버전과 함께 제공되는 확장 기능을 사용하세요.
!!!

위의 확장 기능은 Marginalia 소스 코드(`marginalia/plugins`)에 포함되어 있으며 별도로 빌드됩니다.
[플러그인 README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)를 참고하세요.

<a id="extensions-on-a-phone"></a>

## 휴대폰에서의 확장 기능

[휴대폰 레이아웃](../phone.md)은 자체 클래스를 사용하므로, 확장 기능이 이를 지원해야 합니다. Arc Outline, Author's Note, Beta Readers, Chapter Marker, Character Tracker, Instruction Exporter, Reviewer는 지원합니다. Side Query, Lore Generator, Lorebook VCS는 휴대폰에서 추가되는 기능이 없습니다([휴대폰에서 Marginalia 사용하기](../phone.md#extensions) 참고). Name generator, Name provider, Place provider, Gemma 4 tools fix, Google Gemini에는 자체 화면이 없으며(Google Gemini는 모델 대화 상자에 제공자만 추가하는데, 이는 휴대폰에도 있습니다), Chinese localization은 휴대폰 메뉴의 언어 선택기에 들어 있습니다. 확장 기능은 관리자 페이지에서 설치하는데, 휴대폰에는 이 페이지가 없습니다.

<a id="extension-settings"></a>

## 확장 기능 설정

설정이 있는 확장 기능은 **설정 → Extension Settings**(*설정* 페이지의 세 번째 탭)에 섹션을 추가합니다.
이 설정은 *설정*의 다른 항목과 마찬가지로 내 계정에 속하며, **저장** 버튼으로 저장됩니다.

<a id="where-extension-data-is-kept"></a>

## 확장 기능 데이터가 저장되는 곳

확장 기능은 데이터를 그 데이터가 속한 대상과 함께 보관합니다. 리뷰는 이야기 파트와, 대화는 책과, 변경 이력은 로어북과 함께 저장되므로 [데이터베이스 백업](../administration/database-backups.md)에 포함됩니다.
[책 백업](../books/backups.md)과 내보내기에도 포함되는지는 각 확장 기능의 페이지에 설명되어 있습니다.

확장 기능을 제거해도 그 데이터는 삭제되지 않습니다. 다시 설치하면 데이터가 되살아납니다.
