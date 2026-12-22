---
label: Gemma 4 tools fix
order: 15
---

# Gemma 4 tools fix

Sorgt dafür, dass Function Calling mit Gemma-4-Modellen funktioniert, deren API für die Ergebnisse der Aufrufe eine andere Rolle erwartet.

!!!warning Mit einem aktuellen Chat-Template nicht nötig
Lade sie nur für ein altes Gemma-4-Modell. Das Chat-Template von Google für Gemma 4 liest die Ergebnisse seit April 2026 mit der Rolle `tool`, also mit der, die Marginalia sendet (jedes spätere GGUF hat es). Mit einem solchen Template verschlechtert die Erweiterung den Prompt: Das Ergebnis kommt als zusätzlicher Turn an, den das Template nicht kennt. llama.cpp ignoriert die alte Form außerdem, sodass dort die Rolle `tool` die einzige ist, die funktioniert.

Ein altes GGUF behält das Template, mit dem es erstellt wurde. Um deins zu prüfen, lass einen Funktionsaufruf samt Ergebnis mit dem `/apply-template` von llama.cpp rendern und such im Modell-Turn nach `<|tool_response>`: Wenn es dort steht, lade die Erweiterung nicht. Hilft einem Modell, das seine Aufrufe als Text schreibt, statt sie auszuführen, stattdessen die *Regel für Funktionsaufrufe* in den [Modelleinstellungen](../inference-providers.md).
!!!

<a id="how-it-works"></a>

## So funktioniert es

Wenn das Modell eine Funktion aufruft, schickt Marginalia das Ergebnis in einer Nachricht mit der Rolle `tool` an das Modell zurück. Manche Server, auf denen Gemma 4 läuft, erwarten stattdessen die Rolle `tool_responses` und antworten sonst mit einem Fehler oder ignorieren das Ergebnis.

Die Erweiterung ändert die Rolle für solche Modelle: Wenn das *Modell* eines [Inferenzanbieters](../inference-providers.md) `gemma4` oder `gemma-4` enthält (unabhängig von Groß- und Kleinschreibung), werden die Ergebnisse von Funktionsaufrufen an dieses Modell als `tool_responses` gesendet. Anfragen an andere Modelle bleiben unverändert. Sie ist eine Portierung der SillyTavern-Erweiterung [SillyTavern-Gemma4-Tools-Fix](https://github.com/Enerccio/SillyTavern-Gemma4-Tools-Fix).

<a id="usage"></a>

## Verwendung

Es gibt nichts zu konfigurieren. Lade die Erweiterung unter *Admin → Extensions*; sie wirkt ab der nächsten Anfrage.
