---
label: Nebenabfrage
order: 1
---

# Nebenabfrage

Ein Chat mit dem Modell neben deiner Geschichte: Frage nach der Handlung, prüfe die Kontinuität, sammle Ideen für Namen oder das nächste Kapitel –
ohne dem Buch etwas hinzuzufügen.

!!!
Die Nebenabfrage funktioniert im [Telefon-Layout](../phone.md#extensions): Ihr Tab befindet sich in der Gliederungsleiste der Geschichte.
!!!

![Nebenabfrage neben der Geschichte](../../images/plugin-sidequery.png)

<a id="the-side-query-tab"></a>

## Der Tab „Nebenabfrage“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält neben *Gliederung* einen Tab **Side Query**. Ziehe die
Trennlinie, um ihm mehr Platz zu geben.

Der Tab enthält Unterhaltungen, jede in einem eigenen Tab: **+** öffnet eine neue (*Tab 2*, *Tab 3* ...), der Stift benennt einen Tab um,
**×** schließt ihn (der letzte Tab lässt sich nicht schließen). Mit *KI-Benennung der Tabs aktivieren* im Profil benennt das Modell einen Tab
nach seiner ersten Antwort, es sei denn, du hast den Tab selbst umbenannt. Unterhaltungen gehören zum Buch und bleiben erhalten, bis du
ihren Tab schließt.

<a id="asking"></a>

## Fragen stellen

Tippe unten eine Frage in das Feld und klicke auf **SENDEN**. Die Antwort erscheint, während sie geschrieben wird; **STOPP** (anstelle
von *SENDEN*) unterbricht sie.

| Button | |
|---|---|
| **SENDEN** | Sendet die Frage. |
| **UNDO** | Entfernt die letzte Nachricht. War es deine Frage, kommt sie zum Bearbeiten zurück in das Feld. |
| **REGENERATE** | Entfernt die letzte Antwort und fragt erneut. |

Jede Nachricht hat Buttons, um sie nach oben oder unten zu **verschieben**, zu **bearbeiten**, in die Zwischenablage zu **kopieren** und aus dem
Kontext **auszuschließen** (oder wieder einzubeziehen). Ausgeschlossene Nachrichten bleiben in der Unterhaltung, werden aber nicht an das Modell gesendet – nützlich,
um eine falsche Antwort loszuwerden, ohne sie zu löschen.

<a id="what-the-model-sees"></a>

## Was das Modell sieht

Die Optionen über der Unterhaltung legen fest, was mit deinen Fragen gesendet wird:

| Option | |
|---|---|
| **Lorebook** | Das Lore des Buches (siehe unten). |
| **Chat-Protokolle** *from* … *bis* | Die Geschichtsteile des aktiven Zweigs in diesem Bereich, wie in der Gliederung ab 1 nummeriert: `1` bis `6` sind die Teile `#1` bis `#6`. |
| **Plug button** | Öffnet eine Liste der Daten, die andere Erweiterungen anbieten, mit je einem Kontrollkästchen (siehe unten). |
| **Tokens** | Die ungefähre Größe der Anfrage. |

!!!
*Lorebook* sammelt das Lore wie eine Generierung: das Lorebook des Buches und seine Unter-Lorebooks (deaktivierte Lorebooks werden
übersprungen), die aktivierten Einträge, deren Tags zu den Tags des Buches passen, wobei [Makros](../templates/macros.md) verarbeitet werden. Schlüsselwort-Filter
werden nicht angewendet – es gibt keinen Story-Prompt, mit dem sie abgeglichen werden könnten, also wird jeder anwendbare Eintrag gesendet. Von den
Einträgen gesetzte Variablen werden nicht gespeichert.
!!!

<a id="data-of-other-extensions"></a>

### Daten anderer Erweiterungen

Der Plug-Button öffnet ein Popover mit den **zusätzlichen Quellen**, die andere Erweiterungen anbieten, zum Beispiel bietet die
[Arc Outline](arc-outline.md) deine Gliederung an. Jede Quelle hat ein Kontrollkästchen; die Liste hat bis zu zwei Teile:

- **Über das Buch**: Eine angehakte Quelle wird der Anfrage nach dem Lorebook unter ihrem Namen hinzugefügt.
- **About story parts**: Für jeden Geschichtsteil im Bereich der *Chat-Protokolle* wird eine angehakte Quelle abgefragt, und was sie liefert, wird
  nach dem Text dieses Teils hinzugefügt. Sie wirkt nur, solange *Chat-Protokolle* eingeschaltet ist.

Die Auswahl wird mit dem Tab gespeichert. Ist eine Erweiterung nicht installiert (oder gestoppt), erscheinen ihre Quellen nicht in der Liste und werden nicht
gesendet; sie kommen zurück, wenn die Erweiterung wieder da ist. Wird nichts angeboten, weist das Popover darauf hin.

Die Anfrage wird so aufgebaut:

1. eine Systemnachricht: die *Anfängliche Systemabfrage* des Profils, die Lorebook-Einträge (*Lorebook Context*), die angehakten
   Quellen über das Buch und die Geschichtsteile (*Chat History Context*, gekennzeichnet mit ihren Gliederungsnummern
   *Message #1*, *#2* ..., jeweils gefolgt von den angehakten Quellen über Geschichtsteile);
2. die Nachrichten der Unterhaltung, die einbezogen sind, als Chat. Die *Anweisungen vor der Benutzereingabe* des Profils werden
   an den Anfang deiner letzten Frage vor ihren Text gesetzt.

Modell und Protokoll stammen aus dem Profil (siehe unten), standardmäßig sind es die des Buches. Ein günstiges, schnelles Modell reicht meist
für Fragen zur Geschichte aus.

<a id="saved-queries"></a>

## Gespeicherte Abfragen

Fragen, die du oft stellst, kannst du speichern:

- **Prompt speichern** (Disketten-Symbol) speichert den Text im Feld unter dem in der Liste gewählten Namen oder fragt nach einem Namen;
- **Prompt speichern unter ...** speichert ihn unter einem neuen Namen;
- wähle einen Namen in der Liste, um den gespeicherten Text in das Feld zu übernehmen;
- der Papierkorb-Button löscht die gewählte gespeicherte Abfrage.

Gespeicherte Abfragen gehören zu deinem Konto und stehen in jedem Buch zur Verfügung.

Einige nützliche Beispiele:

- *Liste jede namentlich genannte Figur auf, die bisher aufgetreten ist, mit einer Zeile zu jeder.*
- *Welche Handlungsfäden sind noch offen?*
- *Schlage fünf Namen für eine Hafenstadt in dieser Welt vor.*

<a id="profiles"></a>

## Profile

Die Einstellungen der Nebenabfrage findest du unter **Einstellungen → Extension Settings → SideQuery Settings**, organisiert in **Profilen** wie die des
[Reviewers](reviewer.md#profiles). Das ausgewählte Profil ist das verwendete:

![Die SideQuery-Einstellungen](../../images/plugin-sidequery-settings.png)

| Feld | |
|---|---|
| **Profil**, **Neu**, **Umbenennen**, **Löschen** | Profile auswählen und verwalten. *_Default* kann weder umbenannt noch gelöscht werden. |
| **SideQuery Model**, **SideQuery Protocol** | Der zu verwendende [Inferenz-Anbieter](../inference-providers.md) und das [Protokoll](../protocols.md). Leer: die des Buches. |
| **Anfängliche Systemabfrage** | Der Anfang der Systemnachricht, z. B. die Rolle des Assistenten. |
| **Anweisungen vor der Benutzereingabe** | Text, der direkt vor deine letzte Frage gesetzt wird – Regeln für die Antworten, z. B. *Antworte kurz. Zitiere die Geschichte, wenn du kannst.* |
| **KI-Benennung der Tabs aktivieren** | Nach der ersten Antwort in einem Tab wird das Modell nach einem kurzen Namen für die Unterhaltung gefragt (eine zusätzliche Anfrage). Tabs, die du umbenannt hast, behalten ihren Namen. |

Klicke oben auf der Seite *Einstellungen* auf **Speichern**, um die Änderungen zu sichern.

<a id="storage"></a>

## Speicherung

Unterhaltungen werden mit dem Buch gespeichert, sodass sie Teil von [Buch-Backups](../books/backups.md) und Kopien sind. Profile
und gespeicherte Abfragen werden in deinen Benutzereinstellungen gespeichert.
