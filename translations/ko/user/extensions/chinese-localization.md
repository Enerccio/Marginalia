---
label: 중국어 현지화
order: 18
---

# 중국어 현지화

사용자 인터페이스 언어에 중국어 간체(中文（简体）)를 추가합니다.

중국어는 두 개의 확장으로 이루어져 있습니다. **chinese-localization**(언어, 그리고 로그인·사용자·모델·설정·관리 화면의 텍스트)과 **chineselocalization**(Marginalia의 나머지 부분과 기본 제공 프롬프트)입니다.
관리자가 두 확장을 모두 로드합니다.

<a id="using-it"></a>

## 사용하기

관리자가 확장을 로드하면([확장 관리하기](../administration/extensions.md)), 작업 공간 하단([휴대폰](../phone.md)에서는 메뉴 안)의 **Language** 선택 상자에 영어, 일본어와 함께 *中文（简体）*가 나타납니다. 이를 선택하면 페이지가 중국어로 다시 로드됩니다. 선택한 언어는 계정에 저장되므로 로그인하는 모든 기기에서 사용됩니다. 언어는 사용자마다 각자 선택합니다.

![중국어로 표시된 스토리 편집기](../../images/plugin-chineselocalization.png)

메뉴, 버튼, 메시지, 템플릿 변수와 매크로의 설명 등 인터페이스가 번역됩니다. 아직 중국어 번역이 없는 텍스트는 영어로 표시됩니다.

두 번째 확장은 설정의 **Prompt language**(*Settings → Templates*, [프롬프트 언어](../account.md#prompt-language) 참조)에도 중국어를 추가합니다. 그러면 애플리케이션과 플러그인의 기본 제공 프롬프트가 중국어로 전송됩니다. 이는 인터페이스 언어와는 별개로 선택하는 항목입니다. 책, 로어북, 직접 작성한 프롬프트는 변경되지 않습니다.

<a id="removing-it"></a>

## 제거하기

chinese-localization을 언로드하면 인터페이스 언어가 사라지고, chineselocalization을 언로드하면 중국어 프롬프트가 사라지며 Marginalia 자체의 텍스트가 영어로 표시됩니다. 중국어를 선택했던 사용자는 다른 언어를 고를 때까지 영어를 보게 되고 프롬프트도 영어로 전송됩니다. 선택 내용은 유지되며, 확장을 다시 로드하면 다시 적용됩니다.

<a id="for-developers"></a>

## 개발자를 위한 안내

이 확장들은 언어를 추가하는 방법을 보여 주는 예제입니다.
[예제 플러그인 → 중국어 현지화](../../developer/plugins/example.md#walkthrough-chinese-localization)를 참조하세요.
