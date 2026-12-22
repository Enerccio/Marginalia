---
label: Prompt-Verlauf
order: 5
---

# Prompt-Verlauf

Zeigt, was wirklich an das Modell gesendet wurde und was es geantwortet hat – zum Debuggen eines Plugins oder um zu prüfen, was im Prompt von allem steht, das keine reguläre Generierung ist.

<a id="how-it-works"></a>

## So funktioniert es

Die Erweiterung speichert die letzten **20 Anfragen**, die in deiner Sitzung an die Modelle gesendet wurden: die gesendeten Nachrichten, die Antwort und
die Überlegungen des Modells (wenn der Anbieter sie mitschickt). Alle Arten von Anfragen werden gespeichert, auch Generierungen. Sie fügt das Panel **Prompt-Verlauf** zu *Settings → Extension
Settings* hinzu; die Schaltfläche **Prompt-Verlauf anzeigen** öffnet die Liste, die neueste Anfrage zuerst, mit:

- dem **Datum** der Anfrage,
- dem **Modell**: dem Namen der KI und der Modell-ID,
- dem **Anfragetyp**: `generation` (ein neuer Abschnitt, ein Swipe, eine Neugenerierung), `annotate`, `summary`, `impersonate`,
  `redraft`, `agent`, `help` oder dem Namen einer eigenen Art von Aufgabe einer Erweiterung,
- dem Status (läuft, abgeschlossen, abgebrochen, fehlgeschlagen) und der Dauer.

Wähle eine Anfrage aus, um sie in den Tabs unter der Liste zu lesen: **Anfrage** (jede Nachricht unter ihrer Rolle), **Reasoning**
und **Antwort** (die Antwort, die Funktionen, die das Modell aufgerufen hat, und der Fehler einer fehlgeschlagenen Anfrage). **Aktualisieren**
lädt die Liste neu und **Leeren** leert sie. Eine Anfrage erscheint in der Liste, sobald sie gesendet wird: Während sie läuft, wachsen ihre Antwort und ihre Überlegungen im
Dialog mit, während das Modell sie schreibt.

![Der Verlauf der Anfragen](../../images/plugin-prompt-history.png)

Für einen [Agenten](../agents.md) hat die Fußzeile seiner Konsole die Schaltfläche **Prompt-Verlauf**: Sie öffnet dieselbe Liste mit den
Anfragen dieses Laufs.

<a id="notes"></a>

## Hinweise

- Der Verlauf wird nur im Arbeitsspeicher gehalten, platzsparend gepackt. Er ist weg, wenn du dich abmeldest oder der Server neu startet, und er ist nicht Teil eines Backups.
- Jede Browsersitzung hat ihre eigene Liste. Die Anfragen eines Agenten sind nicht darin: Sie werden pro Lauf gespeichert (20 pro Lauf, für die 10 letzten Läufe) und von der Konsole des Laufs aus angezeigt.
- Die Nachrichten werden vollständig angezeigt, einschließlich des Story-Textes.
