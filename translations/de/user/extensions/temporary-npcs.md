---
label: Temporäre NPCs
order: 30
---

# Temporäre NPCs

Nebenfiguren für die nächsten Szenen – ein Wirt, eine Wache, der Kapitän eines Schiffs –, festgehalten als Name und Text,
wie kleine Lorebook-Einträge. Du hakst diejenigen an, die das Modell jetzt kennen soll; angehakte NPCs gehen in den Prompt
jedes Zuges des Buchs ein, bis du den Haken wieder entfernst, ganz ohne Lorebook-Schlüsselwörter oder Aktivierungsregeln.

<a id="the-temporary-npcs-tab"></a>

## Der Tab „Temporary NPCs“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Temporäre NPCs** (auf dem Smartphone in der
Schublade der Story). Er listet alle NPCs auf, die das Buch verwenden kann:

- die NPCs von **alle meine Bücher**, die sich alle deine Bücher teilen,
- die NPCs jedes **Ordners**, in dem das Buch liegt (und der darüberliegenden Ordner), die sich die Bücher dieses Ordners teilen,
- die NPCs von **dieses Buch**.

Jede Zeile zeigt den Namen, den Anfang des Textes und wo der NPC gespeichert ist. Das Kontrollkästchen davor nimmt den NPC
in den Prompt der Züge dieses Buchs auf. Der Haken wird pro Buch gespeichert: Ein NPC aus all my books kann in einem Buch
angehakt sein und in einem anderen nicht.

| Bedienelement | |
|---|---|
| **Einfügung** | Wo die angehakten NPCs in den Prompt eingefügt werden, siehe [unten](#where-they-go). Wird pro Buch gespeichert. |
| **Suchen** | Zeigt nur die NPCs, deren Name oder Text jedes eingegebene Wort enthält. |
| **Hinzufügen** | Ein neuer NPC. Wähle, wo er gespeichert wird (**Gespeichert für**), und gib ihm einen Namen und einen Text. |
| **Bearbeiten** | Ändert den ausgewählten NPC (oder doppelklicke ihn). Wenn du **Gespeichert für** änderst, wird er auf diese Ebene verschoben. |
| **Löschen** | Löscht den ausgewählten NPC. Ein NPC aus all my books oder aus einem Ordner ist damit auch für die anderen Bücher weg. |
| **Verschieben nach** | Verschiebt den ausgewählten NPC nach all my books, in einen der Ordner des Buchs oder in dieses Buch. Er bleibt angehakt. |
| **Alle abwählen** | Nimmt alle NPCs aus dem Prompt dieses Buchs heraus. |

Unter **Einfügung** zeigt der Tab, wie viele NPCs angehakt sind und wie viele Tokens sie ungefähr belegen.

<a id="writing-an-npc-with-the-lore-generator"></a>

## Einen NPC mit dem Lore Generator schreiben

Wenn der [Lore Generator](lore-generator.md) installiert ist, hat der NPC-Dialog eine Schaltfläche **Mit dem Lore-Generator schreiben**. Sie
öffnet das Fenster des Lore Generators für den NPC, mit allem, was er auch für einen Lore-Eintrag bietet: deine gespeicherten
Generierungs-Prompts, die Werkzeuge, das Modell, die Generierung und die Verdichtung. Das Modell liest die gesamte Lore des
Buchs. **Text übernehmen** am unteren Rand des Fensters übernimmt den verdichteten Text in das Feld **Text** des NPCs und schließt
das Fenster; speichere den NPC mit **Speichern**, um ihn zu behalten. Dafür braucht das Buch ein Lorebook.

<a id="where-they-go"></a>

## Wo sie eingefügt werden

Die angehakten NPCs werden nacheinander geschrieben, jeweils mit dem Namen in einer eigenen Zeile (`### Name`), gefolgt von ihrem Text.

| Insertion | |
|---|---|
| **Mit der Lore** | Wird nach den aktivierten Lorebook-Einträgen angefügt und ist damit Teil von {%{`{{backgroundLore}}`}%} der Master-Vorlage. Die Standardeinstellung. |
| **Vor den Anweisungen des Zugs** | Wird vor den User-Prompt gesetzt, wie ein Lorebook-Eintrag, der mit *Before User Prompt* eingefügt wird. |
| **Only where a template has {%{`{{temporary-npcs}}`}%}** | Wird nicht von selbst eingefügt: Du platzierst sie mit der Vorlagenvariable. |

Die Variable {%{`{{temporary-npcs}}`}%} gibt die angehakten NPCs des Buchs in jeder beliebigen [Vorlage](../templates/templates.md) aus –
in der Master-Vorlage, im User-Prompt, in einem Lorebook-Eintrag, in den Zusammenfassungs-Prompts –, egal welche **Einfügung**
gewählt ist. Wenn du sie zusammen mit *With the lore* oder *Before the instructions* verwendest, bekommt das Modell die NPCs
doppelt; wähle dann also *Only where a template
has it*. Nicht angehakte NPCs werden nie gesendet.

<a id="storage"></a>

## Speicherung

Die NPCs von all my books werden in deinen Benutzereinstellungen gespeichert, die eines Ordners beim Ordner, die eines Buchs
(zusammen mit den Haken und der Einfügeposition) beim Buch, sodass jeder in die jeweils zugehörigen Backups eingeht.
