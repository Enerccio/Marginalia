---
label: Erste Schritte
order: 990
icon: rocket
---

# Erste Schritte

Marginalia läuft in deinem Browser. Du kannst es auf zwei Arten installieren:

| | [Desktop-App](desktop-app.md) | [Server (Docker)](docker-server.md) |
|---|---|---|
| Am besten für | Eine Person an einem Computer | Mehrere Benutzer oder Zugriff von anderen Geräten |
| Installation | Herunterladen und starten, nichts weiter zu installieren | Docker und Docker Compose |
| Adresse | `http://127.0.0.1:8765` (nur dein Computer) | Port `8080`, normalerweise hinter einem Reverse-Proxy mit HTTPS |
| Daten | `~/.marginalia` | `./data` neben `docker-compose.yml` |

Beide Versionen sind dieselbe Anwendung mit denselben Funktionen: Bücher, Lorebooks, Benutzer, Backups und Erweiterungen.
Um vom Smartphone aus zu schreiben, starte die Server-Version und öffne sie im Browser des Smartphones: siehe
[Marginalia auf dem Smartphone verwenden](../phone.md).

Marginalia hat kein eigenes Modell. Zum Schreiben von Text braucht es eine **OpenAI-kompatible API**: einen Cloud-Dienst (OpenAI,
OpenRouter ...) oder ein Modell, das auf deinem eigenen Computer läuft (llama.cpp, LM Studio, Ollama, vLLM ...). Halte die API-Adresse
und einen API-Schlüssel bereit (ein lokaler Server, der keinen braucht, funktioniert ohne Schlüssel, siehe [Einen Provider hinzufügen](../inference-providers.md#adding-a-provider)).

<a id="steps"></a>

## Schritte

1. Installiere Marginalia: [Desktop-App](desktop-app.md) oder [Server](docker-server.md).
2. [Lege beim ersten Start das Administratorkonto an](first-start.md).
3. Folge der [Schnellstart-Anleitung](quick-start.md): Verbinde ein Modell, erstelle ein Protokoll und schreibe den ersten Teil eines Buches.
4. Optional: Öffne das [Beispielbuch](example-book.md), eine fertige Geschichte mit Zusammenfassungen, Anmerkungen und Übersetzungen, um zu sehen, wie ein langes Buch aussieht.
