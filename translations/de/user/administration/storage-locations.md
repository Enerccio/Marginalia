---
label: Speicherorte
order: 84
---

# Speicherorte

Marginalia verwaltet die Dateien seiner Benutzer in seinem [Datenordner](index.md#the-data-folder). Große Dateien, vor allem Videos, liegen unter Umständen besser auf einem anderen Datenträger. Ein **Speicherort** ist ein Ordner außerhalb des Datenordners, den du für ausgewählte Benutzer öffnest. [Erweiterungen](extensions.md), die mit großen Dateien arbeiten, bieten die Speicherorte an, die ein Benutzer verwenden darf; die Dateien erscheinen in den [Ressourcen](../resources.md) des Benutzers als *Externe Datei*.

<a id="adding-a-location"></a>

## Einen Speicherort hinzufügen

1. Öffne auf der Admin-Seite den Tab **Speicherorte** und klicke auf **Speicherort hinzufügen**.
2. Gib einen **Namen** ein, den die Benutzer sehen, und den **Ordner auf dem Server**, also seinen vollständigen Pfad. Der Ordner muss existieren.
3. Wähle den **Umgang mit den Dateien**. Er lässt sich später nicht mehr ändern.

    | | |
    |---|---|
    | **Verwaltet** | Dateien, die Benutzer hochladen, werden hier abgelegt, und zwar in einem eigenen Ordner für jeden Benutzer. Ein Benutzer kann nur seine eigenen Dateien verwenden. Der Tab [Ressourcendateien](resource-files.md) findet und löscht Dateien, die nirgends mehr verwendet werden. |
    | **Verknüpft** | Der Ordner enthält bereits Dateien, zum Beispiel eine Videosammlung. Benutzer können sie durchsuchen und verwenden. Marginalia liest sie nur: Hier wird nie etwas geschrieben, verschoben oder gelöscht. |

4. Wähle die **Benutzer, die ihn verwenden dürfen**. Das gilt auch für Administratoren: Füge dich selbst hinzu, wenn du den Speicherort nutzen möchtest.
5. **Testen** prüft, ob der Ordner vorhanden und lesbar ist, und bei einem verwalteten Speicherort außerdem, ob Marginalia hineinschreiben kann. **Speichern** führt dieselben Prüfungen durch.

![Einen Speicherort hinzufügen](../../images/admin-storage-locations.png)

!!!warning
Jeder Benutzer eines verknüpften Speicherorts kann **alle Dateien im Ordner und seinen Unterordnern** sehen und verwenden, außer versteckten Dateien (deren Name mit einem Punkt beginnt). Links, die aus dem Ordner hinausführen, werden nicht verfolgt.
!!!

Der Ordner darf nicht der Datenordner von Marginalia sein, nicht in ihm liegen und ihn nicht enthalten. Ein verwalteter Ordner darf sich nicht mit dem Ordner eines anderen Speicherorts überschneiden, und zwei Installationen können sich keinen Ordner teilen.

<a id="with-docker"></a>

## Mit Docker

Der Container sieht nur die Ordner, die du in ihn einbindest. Füge jeden als Volume in `docker-compose.yml` hinzu, bei einem verknüpften Speicherort mit `:ro` (schreibgeschützt):

```yaml
    volumes:
      - ./data:/var/marginalia/.marginalia
      - /mnt/disk2/marginalia-videos:/media/managed
      - /mnt/disk2/film-archive:/media/archive:ro
```

Starte den Container neu und gib als Ordner den Pfad **im Container** ein: `/media/managed`, `/media/archive`.

Ein verwalteter Ordner muss für den Benutzer `jetty` des Containers beschreibbar sein. Marginalia ändert den Besitzer dieser Ordner nicht; das erledigst du einmalig selbst:

```sh
docker compose exec -u root marginalia chown jetty:jetty /media/managed
```

<a id="when-the-disk-is-not-there"></a>

## Wenn der Datenträger nicht da ist

Die Dateien eines Speicherorts, der nicht eingebunden ist, sind **nicht verfügbar**, aber nicht verloren: Bücher und Ressourcen verweisen weiterhin auf sie, und sie funktionieren wieder, sobald der Datenträger zurück ist. *Ressourcendateien* überspringt den Speicherort in der Zwischenzeit.

Marginalia legt in einem verwalteten Ordner eine kleine Datei namens `.storage-location` ab. Fehlt sie, gilt der Datenträger als nicht eingebunden, und es wird nichts geschrieben, sodass Uploads nie in einem leeren Einhängepunkt landen. Lass die Datei, wo sie ist, und verschiebe sie mit, wenn du den Ordner verschiebst.

<a id="changing-and-removing-a-location"></a>

## Einen Speicherort ändern und entfernen

- **Den Ordner verschieben**: Verschiebe ihn samt Inhalt, bearbeite dann den Speicherort und gib den neuen Ordner ein. Die Dateien werden dort gefunden.
- **Einen Benutzer aus der Liste nehmen**: Die Dateien, die er aus dem Speicherort verwendet, sind für ihn und für die Leser seiner veröffentlichten Bücher nicht mehr verfügbar, bis du ihn wieder hinzufügst.
- **Einen Speicherort entfernen** löscht keine Datei. Die Meldung nennt, wie viele seiner Dateien in Verwendung sind; sie werden nicht verfügbar. Füge einen Speicherort mit demselben Ordner und demselben Umgang mit den Dateien hinzu, um sie zurückzubekommen.

<a id="backups"></a>

## Sicherungen

Externe Dateien sind in keiner Sicherung enthalten, die Marginalia erstellt: weder in einer [Buchsicherung](../books/backups.md#external-files) noch in einer [Datenbanksicherung](database-backups.md). Sichere die Ordner selbst.
