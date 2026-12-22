---
label: Erweiterungen verwalten
order: 70
---

# Erweiterungen verwalten

Auf dem Tab **Extensions** der Admin-Seite installierst und entfernst du [Erweiterungen](../extensions/index.md) für die gesamte
Installation.

![Der Tab „Erweiterungen"](../../images/admin-extensions.png)

<a id="installing"></a>

## Installieren

Klicke auf **Erweiterung laden (.jar)** (oder ziehe die Datei darauf) und wähle die JAR-Datei der Erweiterung aus. Sie wird in den
Ordner `extensions` im [Datenordner](index.md#the-data-folder) kopiert und sofort gestartet; *Extension loaded
successfully.* bestätigt das. Die Erweiterung erscheint in der Liste:

| Spalte | |
|---|---|
| **ID** | Die interne Nummer der Erweiterung in diesem Durchlauf. |
| **Name der Erweiterung** | Ihr Name. |
| **Version** | Ihre Version. Die Schaltfläche **#** daneben zeigt beim Darüberfahren den SHA-256-Hash der JAR-Datei der Erweiterung an; klicke darauf, um den Hash zu kopieren, z. B. um ihn mit dem vom Autor veröffentlichten zu vergleichen. |
| **Zustand** | *Aktiv*, wenn sie läuft; *Gestoppt*, wenn du sie gestoppt hast (siehe [Stoppen und Starten](#stopping-and-starting)); *Installiert* oder *Aufgelöst*, wenn der Start fehlgeschlagen ist (siehe [Wenn eine Erweiterung fehlschlägt](#when-an-extension-fails)). |
| **Überprüfung** | *Gültig* oder *Ungültig*; klicke darauf, um den Bericht der Prüfung zu lesen, die Marginalia vor dem Start der Erweiterung durchgeführt hat. |
| **Aktionen** | **Stopp** / **Starten**, **Protokoll** und **Entladen**. |

Nutzer sehen die Erweiterung in Fenstern, die sie von da an öffnen – ein Buch, das bereits geöffnet war, muss geschlossen und
neu geöffnet oder die Seite neu geladen werden.

JAR-Dateien können auch direkt in den Ordner `extensions` kopiert werden, zum Beispiel auf einem Server ohne Zugriff auf die
Oberfläche; sie werden beim nächsten Start geladen. So lässt sich auch das Docker-Setup vorbereiten: Lege die JARs in
`./data/extensions` ab. Die JARs lassen sich ebenfalls in Docker bauen, siehe
[Plugins](../getting-started/docker-server.md#plugins) im Server-Handbuch.

!!!warning Verwende Erweiterungen, die für diese Version gebaut wurden
Erweiterungen verändern Teile der Benutzeroberfläche einer bestimmten Marginalia-Version. Verwende die Erweiterungen, die aus demselben Quellcode
wie die Anwendung gebaut wurden (siehe die [Plugins-README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md)).
Eine inkompatible Erweiterung kann sich nicht laden lassen oder Teile der Anwendung beschädigen. Die Erweiterungs-API ist in
1.0 nicht eingefroren; rechne also damit, Erweiterungen zusammen mit Marginalia zu aktualisieren.
!!!

<a id="stopping-and-starting"></a>

## Stoppen und Starten

**Stopp** entlädt die Erweiterung sofort, ohne sie zu entfernen: Sie verschwindet aus den Ansichten, zu denen sie etwas beigetragen hat, aber ihre
JAR-Datei und ihre Daten bleiben erhalten, und sie wird mit dem Zustand *Gestoppt* aufgeführt. Die Schaltfläche heißt dann **Starten** und lädt sie wieder
(sie wird zuerst geprüft, wie beim Start der Anwendung; schlägt die Prüfung fehl, bleibt sie gestoppt und der Bericht
wird angezeigt). Eine gestoppte Erweiterung bleibt auch nach einem Neustart von Marginalia gestoppt. Wenn du eine neue Version einer gestoppten
Erweiterung hochlädst, wird sie gestartet.

Das Stoppen wird durch eine leere Datei gespeichert, die so heißt wie die JAR-Datei mit angehängtem `.STOPPED` (`sidequery.jar.STOPPED`) im
Ordner `extensions`. Auf einem Server ohne Zugriff auf die Oberfläche legst du sie an, damit eine Erweiterung nicht startet, oder löschst sie,
damit die Erweiterung beim nächsten Start gestartet wird.

<a id="the-extension-log"></a>

## Das Protokoll der Erweiterung

**Protokoll** öffnet das Protokoll der Erweiterung: das, was die Erweiterung selbst mit dem Logger geschrieben hat, den Marginalia Erweiterungen zur Verfügung stellt
([Logging](../../developer/plugins/overview.md#logging)). Es zeigt den letzten Teil der Datei, **Aktualisieren** liest sie erneut ein
und **Leeren** löscht sie. Die Datei heißt `extensions/<name>.jar.log` (zum Beispiel `sidequery.jar.log`); wenn sie größer als
2 MB wird, wird sie nach `.log.old` verschoben und eine neue begonnen. Sie wird gelöscht, wenn die Erweiterung entladen wird. Erweiterungen, die
nichts protokollieren, haben ein leeres Protokoll. Was die Erweiterung protokolliert, landet auch im Anwendungsprotokoll (benannt `extension.<name>`, auf der Stufe der Zeile), steht also auch im Protokoll des Servers; Probleme von Marginalia selbst stehen nur dort.

![Das Protokoll einer Erweiterung](../../images/extension-log.png)

<a id="removing"></a>

## Entfernen

**Entladen** fragt nach einer Bestätigung, stoppt dann die Erweiterung sofort und löscht ihre JAR-Datei (und ihr Protokoll) aus dem
Ordner `extensions`.
Ihre Daten bleiben erhalten (siehe [Wo die Daten von Erweiterungen liegen](../extensions/index.md#where-extension-data-is-kept)); wenn du sie wieder
lädst, sind die Daten wieder da.

<a id="updating"></a>

## Aktualisieren

Um eine neuere Version einer Erweiterung zu installieren, nutze **Erweiterung laden (.jar)** mit der neuen Datei – der Dateiname
spielt keine Rolle. Die installierte Version wird entladen, ihre JAR-Datei gelöscht und die neue Version an ihrer Stelle gestartet. Schlägt das Laden der neuen
Version fehl, zeigt der Upload den Fehler an, und die alte Version läuft weiter.

Erweiterungen lassen sich auch per Skript installieren, aktualisieren, stoppen und entfernen, mit einem [API-Schlüssel](../account.md#api-keys), der
den Zugriff *Die Erweiterungen verwalten* hat. Ein Skript kann zuvor den Commit, den der Server ausführt, mit dem Quellcode vergleichen, aus dem die Plugins gebaut wurden, um zu erkennen,
ob sie eingespielt werden können, ohne Marginalia selbst zu aktualisieren (siehe das [Entwicklerhandbuch](../../developer/api.md#plugins-without-a-full-update)).

<a id="when-an-extension-fails"></a>

## Wenn eine Erweiterung fehlschlägt

Wenn eine hochgeladene Erweiterung nicht geladen werden kann, zeigt der Upload *Failed to load extension: ...* an, und ihre JAR-Datei wird nicht behalten.

Marginalia prüft eine Erweiterung gegen die Version, in der sie läuft, bevor sie gestartet wird. Eine Erweiterung, die nicht
passt – typischerweise eine, die für eine andere Version von Marginalia gebaut wurde –, wird nicht geladen. Ein Upload zeigt den Bericht der Prüfung an
und wird nicht behalten; eine Erweiterung im Ordner `extensions` bleibt in der Liste, ungestartet, mit **Ungültig** in der Spalte
*Überprüfung*, und der Bericht steht im Protokoll. Die Prüfung wird nach einer Aktualisierung von Marginalia wiederholt, sodass eine
Erweiterung, die vorher funktionierte, danach abgelehnt werden kann: Besorge die Version der Erweiterung, die für die neue
Version von Marginalia gebaut wurde, und lade sie. Solange eine Erweiterung ungültig ist, informiert eine **rote Leiste oben im Arbeitsbereich**
alle: Ein Administrator sieht beim Darüberfahren, welche Erweiterungen betroffen sind, und öffnet mit einem Klick auf die Leiste diese Seite; andere Nutzer werden gebeten, es dem Administrator mitzuteilen (eine Erweiterung,
die du selbst gestoppt hast, zählt nicht). Neben der JAR-Datei jeder Erweiterung findest du eine kleine Datei `.valid` oder `.invalid` mit dem
Bericht; sie wird mit der Erweiterung entfernt und kann ignoriert werden.

![Die rote Leiste über dem Arbeitsbereich, wenn eine Erweiterung ungültig ist](../../images/invalid-extensions-warning.png)

![Der Überprüfungsbericht einer Erweiterung, die nicht passt, und eine gestoppte Erweiterung (Schaltfläche Starten)](../../images/extension-verification.png)

Eine Erweiterung im Ordner `extensions`, deren Start fehlschlägt (zum Beispiel eine für eine andere Version gebaute), hindert
die anderen nicht am Laden. Sie wird mit dem Zustand *Installiert* oder *Aufgelöst* statt *Aktiv* aufgeführt und kann mit
**Entladen** entfernt werden. Eine Datei, die gar keine Erweiterung ist, wird übersprungen und nicht aufgeführt – lösche sie aus dem Ordner `extensions`.
Das Protokoll (`docker compose logs` oder `desktop/logs/marginalia.log` für die Desktop-App) enthält die Details zum
Fehler.
