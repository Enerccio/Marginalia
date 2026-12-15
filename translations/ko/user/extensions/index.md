---
label: 확장 기능
order: 930
icon: plug
---

# 확장 기능

확장 기능은 애플리케이션 자체를 바꾸지 않고 Marginalia에 기능을 추가합니다. Marginalia에는 30개의 확장 기능이 포함되어 있습니다.

| 확장 기능 | 추가되는 기능 |
|---|---|
| [xAI Grok](grok.md) | xAI의 Grok 모델을 추론 제공자로 추가합니다. xAI 자체 API를 사용하며, 추론 과정은 답변과 따로 표시됩니다. |
| [Arc Outline](arc-outline.md) | 책의 아크(arc)와 그 챕터를 상태와 함께 사이드바에 표시합니다. 모델이 아크를 대신 써 줄 수도 있습니다. |
| [Anthropic Claude](anthropic.md) | Anthropic의 Claude 모델을 추론 제공자로 추가합니다. Anthropic 자체 API를 사용하며, 사고 요약이 추론으로 표시됩니다. |
| [Audiobook](audiobook.md) | 음성 서버를 이용해 책을 오디오북으로 만듭니다. 화자와 각 등장인물에게 목소리를 지정하고, 최종본을 위한 스튜디오가 있으며, 챕터 표시가 있는 mp3로 내보낼 수 있습니다. [음성 서버 설정하기](audiobook-server.md). |
| [Author's Note](authors-note.md) | 책의 모든 생성에 삽입되는, 모델에게 전하는 메모. |
| [Beta Readers](beta-readers.md) | 직접 만든 독자(페르소나)와, 혼자 또는 그룹으로 책에 대해 나누는 대화. |
| [Book Description Generator](book-description-generator.md) | About 탭의 버튼으로, 이야기의 일정 범위를 바탕으로 모델이 책의 이름과 설명을 써 줍니다. |
| [Chapter Marker](chapter-marker.md) | 각 부분의 Markdown 제목을 바탕으로 스토리 개요에 챕터 제목을 표시합니다. |
| [Character Tracker](character-tracker.md) | 책의 등장인물과 그 관계, 그리고 관계도. |
| [Conlang Translator](conlang-translator.md) | 직접 설명한 인공어로 등장인물의 대사를 표시합니다. 모델을 위해 그 뒤에 영어가 유지되고, 독자는 클릭해서 볼 수 있습니다. |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | 도구 결과에 다른 역할을 요구하는 API를 가진 이전 Gemma 4 모델에서도 함수 호출이 동작하게 합니다. 최신 채팅 템플릿에서는 필요하지 않습니다. |
| [Google Gemini](google-genai.md) | Google의 Gemini 모델을 추론 제공자로 추가합니다. Google 자체 API를 사용하며, 사고 요약이 추론으로 표시됩니다. |
| [Image Generator](image-generator.md) | 이야기의 한 부분에 대한 이미지를 만듭니다. 모델이 프롬프트를 쓰고, ComfyUI 또는 OpenAI 방식의 이미지 API가 그리며, 다시 뽑거나 채택할 수 있습니다. |
| [Prompt History](prompt-history.md) | 모델에 보낸 최근 20개의 요청을(에이전트 실행별로도) 답변 및 추론과 함께 세션에 보관합니다. 플러그인 디버깅과 프롬프트 확인용이며, Settings → Extension Settings 또는 에이전트의 콘솔에서 엽니다. |
| [Prompt Inspector](prompt-inspector.md) | 생성의 프롬프트를 보여 주고 모델에 보내기 전에 확인을 받습니다. 스토리의 설정 메뉴에서 켜고 끕니다. |
| [Instruction Exporter](instruction-exporter.md) | 스토리의 지시문, 장면 설정, 등장인물을 클립보드로 복사합니다. |
| [Knowledge Tracker](knowledge-tracker.md) | 추적 중인 각 등장인물이 아는 것과 모르는 것을 프롬프트에 넣어, 모델이 등장인물에게 알 수 없는 지식을 부여하지 않게 합니다. |
| [Lore Generator](lore-generator.md) | 이미 있는 로어를 바탕으로 모델이 로어북 항목의 내용을 써 줍니다. |
| [Lore Updater](lore-updater.md) | 이야기가 로어 항목을 바꿀 때 한 책 안에서 항목의 버전을 관리합니다. 턴은 자기 부분에서 유효한 버전을 사용하고, Lore 탭에서 그 버전을 편집하며, 모델이 이야기를 읽고 새 버전을 제안할 수 있고, 버전을 항목에 기록할 수도 있습니다. |
| [Lorebook VCS](lorebook-vcs.md) | 로어북 항목의 수정 이력. |
| [Manga Generator](manga-generator.md) | 이야기의 부분들을 페이지와 컷으로 이루어진 만화 스크립트와 이미지 생성 태그로 바꿉니다. |
| [Tools for the model](tools.md) | 생성기의 **Tools** 버튼. 모델이 사용할 수 있는 도구 모음(이름, 장소)과 그 카테고리를 고릅니다. |
| [Name generator](name-generator.md) | 모델이 이름을 지어내는 대신 사용할 이름. 마르코프 체인으로 만든 약 1270개의 이름 목록. |
| [Name provider](name-provider.md) | 모델이 고를 수 있는 실제 이름. 약 100개국의 이름과 성을 원래 표기와 함께 제공합니다. |
| [Place provider](place-provider.md) | 모델이 조회할 수 있는 실제 장소. 도시, 바다, 만, 강, 산 등을 좌표 및 국가와 함께 제공하며, 한 장소의 주변과 두 장소 사이의 거리도 알 수 있습니다. |
| [Real Language Translator](real-language-translator.md) | 실제 언어(일본을 배경으로 한 이야기라면 일본어)로 등장인물의 대사를 표시합니다. 모델을 위해 그 뒤에 영어가 유지되고, 독자는 클릭해서 볼 수 있습니다. |
| [Reviewer](reviewer.md) | 모델이 쓴 스토리 부분의 리뷰(독자 반응, 비평). |
| [Side Query](side-query.md) | 스토리 옆에서 모델과 나누는, 책에 대한 대화. |
| [Converter](sillytavern-converter.md) | 스토리 옆의 SillyTavern 채팅과, 그 채팅을 이야기로 다시 쓰기 위해 모델이 준비한 턴 세부 정보. 또는 이전 책(백업 또는 책 자체)의 부분들과 그 지시문을 가져와 다시 초고를 만드는 기능. |
| [State Tracker](state-tracker.md) | 추적 중인 등장인물의 현재 상태(옷차림, 소지품, 손에 든 무기, 부상, 기분 또는 직접 만든 카테고리)를 프롬프트에 넣어 모델이 이를 지키게 합니다. |
| [Story Notes](story-notes.md) | 사이드바에 있는, 직접 만든 페이지(태그, 페이지 간 링크)로 이루어진 작은 위키. 플롯, 아이디어, 세계의 규칙을 적어 둘 수 있으며, 플롯 마법사와 에이전트는 허용한 페이지를 읽고 바꿀 수 있습니다. |
| [Temporary NPCs](temporary-npcs.md) | 이름과 텍스트로 이루어진 조연 등장인물. 모든 책, 폴더 또는 한 책 단위로 보관되며, 체크 상자로 책의 턴 프롬프트에 넣을 수 있습니다. Lore Generator가 이들을 써 줄 수도 있습니다. |
| [Read Aloud](tts-reader.md) | 뷰어에서 게시된 책을 기기의 음성으로 소리 내어 읽어 줍니다. |
| [Chinese localization](chinese-localization.md) | 사용자 인터페이스 언어로 중국어 간체를 추가합니다. |

<a id="installing"></a>

## 설치

확장 기능은 **관리자**가 Marginalia 설치 전체를 대상으로 *Admin → Extensions*에서 설치합니다. 확장 기능은 JAR 파일이며 **Load Extension (.jar)**로 업로드합니다. 자세한 내용은 [확장 기능 관리](../administration/extensions.md)를 참고하세요.

설치된 확장 기능은 모든 사용자가 쓸 수 있습니다. Marginalia가 실행되는 동안 로드된 확장 기능은 그 뒤에 열린 창에 나타납니다. 책을 닫았다가 다시 열거나 페이지를 새로 고쳐서 확인하세요.

!!!warning 버전을 맞춰 사용하세요
확장 기능은 특정 Marginalia 버전의 사용자 인터페이스에 연결됩니다. 다른 버전용으로 만들어진 확장 기능은 동작하지 않거나 애플리케이션 일부를 망가뜨릴 수 있습니다. 사용 중인 Marginalia 버전에 포함된 확장 기능을 쓰세요.
!!!

위의 확장 기능은 Marginalia 소스 코드(`marginalia/plugins`)의 일부이며 따로 빌드됩니다. [플러그인 README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)를 참고하세요.

<a id="extensions-on-a-phone"></a>

## 휴대폰에서의 확장 기능

[휴대폰 레이아웃](../phone.md)에는 전용 클래스가 있으므로 확장 기능이 이를 지원해야 합니다. Arc Outline, Author's Note, Beta Readers, Chapter Marker, Character Tracker, Instruction Exporter, Reviewer는 지원합니다. Side Query, Lore Generator, Lorebook VCS는 휴대폰에서 아무것도 추가하지 않습니다([휴대폰에서 Marginalia 사용하기](../phone.md#extensions) 참고). Name generator, Name provider, Place provider, Gemma 4 tools fix, Google Gemini는 자체 화면이 없으며(Google Gemini는 모델 대화상자에 제공자를 추가할 뿐이고, 휴대폰에도 이 대화상자가 있습니다), Chinese localization은 휴대폰 메뉴의 언어 선택기에 있습니다. 확장 기능은 Admin 페이지에서 설치하는데, 휴대폰에는 이 페이지가 없습니다.

<a id="extension-settings"></a>

## 확장 기능 설정

설정이 있는 확장 기능은 **Settings → Extension Settings**(*Settings* 페이지의 세 번째 탭)에 섹션을 추가합니다. 이 설정은 *Settings*의 나머지와 마찬가지로 사용자 계정에 속하며, **Save** 버튼으로 저장됩니다.

<a id="where-extension-data-is-kept"></a>

## 확장 기능의 데이터가 보관되는 곳

확장 기능은 데이터를 그 데이터가 속한 대상과 함께 보관합니다. 리뷰는 스토리 부분과, 대화는 책과, 수정 이력은 로어북과 함께 보관되므로 [데이터베이스 백업](../administration/database-backups.md)에 포함됩니다. [책 백업](../books/backups.md)과 내보내기에도 포함되는지는 각 확장 기능의 페이지에 설명되어 있습니다.

확장 기능을 제거해도 그 데이터는 삭제되지 않습니다. 다시 설치하면 데이터가 되살아납니다.
