---
label: Temporäre NPCs
order: 30
---

# Temporäre NPCs

Nebenfiguren für die nächsten Szenen – ein Wirt, eine Wache, der Kapitän eines Schiffs – festgehalten als Name und Text, wie kleine Lorebook-Einträge. Du markierst die NPCs, die das Modell jetzt kennen soll; markierte NPCs kommen in den Prompt jedes Zugs des Buches, bis du die Markierung wieder aufhebst, ohne Lorebook-Schlüsselwörter und ohne Aktivierungsregeln.

<a id="the-temporary-npcs-tab"></a>

## Der Tab „Temporäre NPCs“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) enthält einen Tab **Temporäre NPCs** (auf dem Smartphone in der Schublade der Geschichte). Er listet alle NPCs auf, die das Buch verwenden kann:

- die NPCs von **allen meinen Büchern**, die für jedes Buch gelten, das du schreibst,
- die NPCs jedes **Ordners**, in dem das Buch liegt (und der darüberliegenden Ordner), die für die Bücher dieses Ordners gelten,
- die NPCs **dieses Buches**.

Jede Zeile zeigt den Namen, den Anfang des Textes und den Ort, an dem der NPC gespeichert ist. Mit dem Kontrollkästchen davor nimmst du den NPC in den Prompt der Züge dieses Buches auf. Die Markierung gilt pro Buch: Ein NPC von allen meinen Büchern kann in einem Buch markiert sein und in einem anderen nicht.

| Bedienelement | |
|---|---|
| **Einfügung** | Wo die markierten NPCs in den Prompt kommen, siehe [unten](#where-they-go). Gilt pro Buch. |
| **Suchen** | Zeigt nur die NPCs, deren Name oder Text jedes eingegebene Wort enthält. |
| **Hinzufügen** | Ein neuer NPC. Wähle, wo er gespeichert wird (**Gespeichert für**), und gib ihm einen Namen und einen Text. |
| **Bearbeiten** | Ändert den ausgewählten NPC (oder doppelklicke ihn). Wenn du **Gespeichert für** änderst, wird er auf diese Ebene verschoben. |
| **Löschen** | Löscht den ausgewählten NPC. Ein NPC von allen meinen Büchern oder von einem Ordner ist damit auch für die anderen Bücher verschwunden. |
| **Verschieben nach** | Verschiebt den ausgewählten NPC zu allen meinen Büchern, in einen der Ordner des Buches oder zu dieses Buch. Er bleibt markiert. |
| **Markierung aller aufheben / Alle abwählen** | Nimmt alle NPCs aus dem Prompt dieses Buches. |

Unter **Einfügung** zeigt der Tab, wie viele NPCs markiert sind und wie viele Tokens sie ungefähr belegen.

<a id="writing-an-npc-with-the-lore-generator"></a>

## Einen NPC mit dem Lore-Generator schreiben

Wenn der [Lore-Generator](lore-generator.md) installiert ist, hat der NPC-Dialog einen Button **Mit dem Lore-Generator schreiben**. Er öffnet das Fenster des Lore-Generators für den NPC, mit allem, was er für einen Lore-Eintrag bietet: deine gespeicherten Generierungs-Prompts, die Werkzeuge, das Modell, die Generierung und die Verdichtung. Das Modell liest die gesamte Lore des Buches. Mit **Text übernehmen** unten im Fenster wird der verdichtete Text in den **Text** des NPCs eingetragen und das Fenster geschlossen; mit **Speichern** sicherst du den NPC. Das Buch braucht dafür ein Lorebook.

<a id="where-they-go"></a>

## Wohin sie kommen

Die markierten NPCs werden nacheinander geschrieben, jeweils mit dem Namen in einer eigenen Zeile (`### Name`), gefolgt von ihrem Text.

| Einfügung | |
|---|---|
| **Mit der Lore** | Nach den aktivierten Lorebook-Einträgen eingefügt, sodass sie Teil von {%{`{{backgroundLore}}`}%} des Master-Templates sind. Die Voreinstellung. |
| **Vor den Anweisungen des Zugs** | Vor den Benutzerprompt gesetzt, wie ein Lorebook-Eintrag, der *Vor dem Benutzerprompt* eingefügt wird. |
| **Nur dort, wo ein Template {%{`{{temporary-npcs}}`}%} hat** | Werden nicht von selbst eingefügt: Du platzierst sie mit der Template-Variablen. |

Die Variable {%{`{{temporary-npcs}}`}%} gibt die markierten NPCs des Buches in jedem [Template](../templates/templates.md) aus – im Master-Template, im Benutzerprompt, in einem Lorebook-Eintrag, in den Zusammenfassungs-Prompts – ganz gleich, welche **Einfügung** gewählt ist. Wenn du sie zusammen mit *Mit der Lore* oder *Vor den Anweisungen des Zugs* verwendest, bekommt das Modell die NPCs doppelt; wähle dann also *Nur dort, wo ein Template sie hat*. Nicht markierte NPCs werden nie gesendet.

<a id="storage"></a>

## Speicherung

Die NPCs von allen meinen Büchern werden in deinen Benutzereinstellungen gespeichert, die eines Ordners beim Ordner und die eines Buches (mit den Markierungen und der Einfügung) beim Buch, sodass jede Gruppe in ihre eigenen Backups eingeht.
