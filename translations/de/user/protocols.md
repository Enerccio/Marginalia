---
label: Protokolle
order: 970
icon: sliders
---

# Protokolle

Ein Protokoll ist eine Sammlung von Generierungseinstellungen: die Sampling-Parameter (Temperatur, Top P und Penalties) und,
optional, eigene Limits für Kontext und Antwort. Der [Inferenz-Anbieter](inference-providers.md) legt fest, *welches* Modell schreibt; das Protokoll legt fest, *wie* es schreibt.

Protokolle sind von den Anbietern getrennt. So kannst du mehrere davon behalten, zum Beispiel ein vorsichtiges und ein kreatives, und
ein Buch zwischen ihnen wechseln lassen, ohne die Verbindung anzufassen. Wie Anbieter gehören auch Protokolle zu deinem Konto; du kannst eines [teilen](#sharing-a-protocol), damit andere Benutzer eine Kopie importieren können.

![Der Tab Protokolle](../images/protocols-list.png)

<a id="creating-a-protocol"></a>

## Ein Protokoll erstellen

Öffne den Tab **Protokolle** und klicke auf **Protokoll hinzufügen**. Vorhandene Protokolle bearbeitest du mit dem Stift-Button und löschst sie
mit dem Papierkorb-Button. Mit dem Klon-Button (zwei Blätter) erstellst du eine Kopie eines Protokolls mit allen Einstellungen unter einem Namen, den du
bestätigst (standardmäßig der des Originals mit *(Copy)*). Das ist praktisch, um andere Sampling-Einstellungen auszuprobieren, ohne die funktionierenden zu verlieren.

**Von anderem Benutzer importieren** (über der Liste) zeigt die Protokolle, die andere Benutzer [teilen](#sharing-a-protocol), und importiert eine Kopie davon.

![Der Protokoll-Dialog](../images/protocol-dialog.png)

| Feld | |
|---|---|
| **Name** | Dein Name für das Protokoll, z. B. `Creative` oder `Long context`. |
| **Typ** | Das Anfrageformat. Derzeit nur **Chat Completion**. |
| **Maximale Kontext-Tokens** | Optional. Gesamtzahl der Tokens für Prompt und Antwort von Büchern, die dieses Protokoll verwenden. Leer bedeutet: die **Maximale Kontextgröße** des Anbieters wird verwendet. |
| **Maximale Antwort-Tokens** | Optional. Die längste Antwort. Leer bedeutet: die **Maximale Antwort-Tokens** des Anbieters werden verwendet. |
| **Temperatur** | Zufälligkeit des Textes. Niedriger (um `0.7`) ist fokussierter und vorhersehbarer, höher (`1.0` und mehr) ist abwechslungsreicher und überraschender. |
| **Top P** | Nucleus Sampling: Das Modell wählt nur aus den wahrscheinlichsten Wörtern, deren Wahrscheinlichkeiten sich zu diesem Wert addieren (`0`-`1`). `0.9`-`0.95` ist eine gängige Wahl. |
| **Frequency Penalty** | Bestraft Wörter danach, wie oft sie schon vorkamen, und verringert so Wiederholungen. Meist `0`-`1`. |
| **Presence Penalty** | Bestraft Wörter, die überhaupt schon vorkamen, und drängt das Modell so zu neuen Themen. Meist `0`-`1`. |
| **Mit anderen Benutzern teilen** | Wenn aktiviert, können andere Benutzer das Protokoll ansehen und eine Kopie importieren, siehe [unten](#sharing-a-protocol). Bei einem neuen Protokoll deaktiviert. |

Jeder Sampling-Parameter hat ein Kontrollkästchen **Enable**. Ein Parameter, der nicht aktiviert ist, wird von Marginalia nicht gesetzt, und das
Modell verwendet seinen eigenen Standardwert. Aktiviere nur, was du ändern möchtest.

<a id="sharing-a-protocol"></a>

## Ein Protokoll teilen

Aktiviere **Mit anderen Benutzern teilen** im Protokoll-Dialog, und jeder andere Benutzer dieser Installation sieht das Protokoll unter **Von anderem Benutzer importieren** (dem Button neben **Protokoll hinzufügen**), mit seinem Namen und seinem Autor (dein vollständiger Name oder dein Login, falls du keinen hast). Er kann eine Zeile öffnen, um die Einstellungen zu sehen, und auf **Importieren** klicken. Dadurch entsteht ein eigenes Protokoll mit denselben Einstellungen und demselben Namen. Teilen bedeutet nur Lesezugriff: Niemand sonst kann dein Protokoll ändern, löschen oder verwenden, und die Kopie ist privat und nicht mit deinem verbunden - was einer von euch danach ändert, wirkt sich auf den anderen nicht aus. Deaktivierst du die Option, verschwindet das Protokoll aus der Liste der anderen; bereits angelegte Kopien bleiben deren Eigentum.

## Limits

Die Limits des [Inferenz-Anbieters](inference-providers.md#general-settings) gelten immer. Ein Protokoll kann sie
senken, jedes einzeln, aber nie über die des Anbieters hinaus anheben:

| | Wert im Protokoll gesetzt | Wert im Protokoll leer |
|---|---|---|
| Kontext | **Maximale Kontext-Tokens**, oder die **Maximale Kontextgröße** des Anbieters, falls diese kleiner ist | **Maximale Kontextgröße** des Anbieters |
| Antwort | **Maximale Antwort-Tokens**, oder die **Maximale Antwort-Tokens** des Anbieters, falls diese kleiner sind | **Maximale Antwort-Tokens** des Anbieters |

Ein Protokoll mit **Maximale Kontext-Tokens** 128 000, das mit einem Anbieter von 32 000 verwendet wird, erhält 32 000: Der Anbieter bestimmt, was der
Dienst (oder der Administrator, der ihn bereitstellt) erlaubt.

Marginalia hält Platz für die Antwort frei und füllt den Rest des Kontexts mit dem Prompt: Vorlagen, Lorebook-Einträge, Zusammenfassungen und so viel von der Geschichte, wie hineinpasst. Bei einem Kontext von 32 000 Tokens und Antworten von bis zu 2 000
Tokens bekommt der Prompt 30 000 Tokens. Das Antwortlimit wird auch an die API gesendet (`max_completion_tokens`).

Nutze die Protokoll-Limits, um Prompts kürzer zu halten, als das Modell erlaubt, zum Beispiel um lange Bücher mit einem Cloud-Modell mit großem Kontext günstiger und
schneller zu machen oder um Antworten bei manchen Büchern kürzer zu halten. Die Protokoll-Limits werden auch für
[Zusammenfassungen](books/summaries.md) von Büchern mit diesem Protokoll verwendet.

Lass beide leer, wenn du sie nicht brauchst: Dann gelten die Werte des Anbieters, und wenn du den Anbieter eines
Buches wechselst, wandern seine Limits mit.

<a id="using-a-protocol-in-a-book"></a>

## Ein Protokoll in einem Buch verwenden

Jedes Buch hat sein Protokoll im Feld **Protokolle** im Tab **Info / Über**. Um ein Protokoll für alle neuen Bücher zu verwenden,
wähle es als **Standardprotokoll** im Tab **Einstellungen** aus. Ein Buch ohne Protokoll kann nichts generieren und zeigt
*Dem Buch fehlt ein Protokoll.*

<a id="suggested-settings"></a>

## Empfohlene Einstellungen

Ausgangspunkte, passe sie für dein Modell an:

| Verwendung | Temperatur | Top P | Frequency Penalty | Presence Penalty |
|---|---|---|---|---|
| Ausgewogene Prosa | `0.8` | `0.95` | aus | aus |
| Kreativ, abwechslungsreich | `1.0` | `0.95` | `0.3` | `0.3` |
| Konsistent, nah an den Anweisungen | `0.6` | `0.9` | aus | aus |

Reasoning-Modelle ignorieren Sampling-Parameter oft oder lehnen sie ab; lass sie dafür deaktiviert.
