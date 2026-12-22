---
label: Papierkorb
order: 955
icon: trash
---

# Papierkorb

Löschen in Marginalia zerstört nicht sofort etwas: Ein gelöschtes Buch, Lorebook, ein gelöschter Story-Teil oder Inferenz-Anbieter
wird nur als gelöscht markiert und in deinen Listen ausgeblendet. Der Tab **Papierkorb** listet diese gelöschten Objekte auf und holt sie
zurück.

Gelöschte Objekte bleiben im Papierkorb, bis ein Administrator die [Bereinigung](administration/cleanup.md) ausführt, die sie
endgültig aus der Datenbank entfernt. Was die Bereinigung entfernt hat, lässt sich nicht mehr wiederherstellen (nur ein
zuvor erstelltes [Datenbank-Backup](administration/database-backups.md) enthält es noch).

![Der Tab Papierkorb](../images/trash-tab.png)

Die Tabelle lädt beim Scrollen nach. Die zuletzt gelöschten Objekte stehen oben.

| Spalte | |
|---|---|
| (Kontrollkästchen) | Wählt das Objekt zum Wiederherstellen aus. Das Kästchen in der Kopfzeile wählt alle Objekte aus. |
| **Typ** | Die Art des Objekts: Buch, Lorebook, Lorebook-Eintrag, Nachricht (ein Story-Teil), Version eines Teils (ein gelöschter Eintrag des [Versionsverlaufs](books/version-history.md#deleting-versions); beim Wiederherstellen wird er aus dem Papierkorb des Verlaufs genommen), Zusammenfassung, Modell (Inferenz-Anbieter), Protokoll, Tag, Agent, Agentenlauf, Ressource ... |
| **Name** | Der Name des Objekts. Story-Teile und Tag-Verknüpfungen haben keinen Namen und zeigen ihre ID; nutze *Erweiterter Inhalt*, um einen Story-Teil zu lesen. |
| **Benutzer** | Wem das Objekt gehört. Nur Administratoren sehen diese Spalte. |
| **Gelöscht** | Wann das Objekt gelöscht wurde. |
| **Erweiterter Inhalt** | Öffnet die gespeicherten Daten des Objekts, siehe [unten](#extended-content). |

Oberhalb der Tabelle zeigt **Typ** nur eine Art von Objekt an, **Aktualisieren** lädt die Tabelle neu.

<a id="restoring"></a>

## Wiederherstellen

Wähle die Objekte aus, die du zurückhaben möchtest, und klicke auf **Ausgewählte wiederherstellen**. Marginalia fragt nach, bevor es sie wiederherstellt. Die Objekte
sind danach wieder in ihren Listen, genau so, wie sie gelöscht wurden, und die anderen Tabs werden aktualisiert.

<a id="objects-that-belong-to-other-objects"></a>

### Objekte, die zu anderen Objekten gehören

Wenn du ein Objekt löschst, wird auch gelöscht, was zu ihm gehört, und beim Wiederherstellen kommt das zurück: Ein Buch nimmt seine Story-Teile,
deren Zusammenfassungen und seine Tags mit, ein Lorebook seine Einträge, ein Story-Teil seine Zusammenfassung und die darunterliegenden Teile,
ein Inferenz-Anbieter seine Nutzungszahlen. Du musst sie nicht auswählen: Stelle das Buch wieder her, und seine Geschichte kommt mit.
In der Tabelle erscheinen sie als eigene Zeilen (ein Buch mit einer langen Geschichte füllt die Tabelle mit seinen Teilen); einen von
ihnen allein wiederherzustellen funktioniert nur, wenn das Objekt, zu dem er gehört, nicht gelöscht ist. Etwas, das du zuvor einzeln gelöscht hattest (ein
Eintrag, ein Story-Teil), kommt ebenfalls mit seinem Lorebook oder Buch zurück, da Marginalia es nicht von dem unterscheiden kann, was gemeinsam mit ihm
gelöscht wurde.

Manche Objekte können nicht ohne ein anderes Objekt existieren:

- Ein Eintrag braucht sein Lorebook,
- ein Story-Teil und eine Zusammenfassung brauchen ihr Buch,
- ein Buch braucht sein Modell (Inferenz-Anbieter), sein Protokoll und sein Lorebook, solange es sie verwendet,
- eine Tag-Verknüpfung braucht ihren Tag.

Ein Objekt, dessen Lorebook, Buch ... gelöscht ist, **kann nur zusammen damit wiederhergestellt werden**: Wähle beide aus. Wenn du nur
den Eintrag auswählst, stellt Marginalia **nichts** wieder her und sagt dir, was fehlt:

> Nothing was restored. These objects need a deleted object that is not selected. Select it too, or leave them deleted.
> Lorebook Entry "mosh" needs the deleted Lorebook "Phrasebook" (lorebook)

![Wiederherstellung abgelehnt, weil das Lorebook des Eintrags ebenfalls gelöscht ist](../images/trash-restore-blocked.png)

Wähle das genannte Objekt aus und stelle erneut wieder her. Objekte, die nicht mehr gelöscht sind (zwischenzeitlich wiederhergestellt, oder ein
Objekt, das du nicht gelöscht hattest), sind kein Problem.

!!!info Ein wiederhergestellter Story-Teil
Bei einem Story-Teil, der mitten aus einer Geschichte gelöscht wurde, wurden die nachfolgenden Teile zu seinem Elternteil verschoben. Beim Wiederherstellen
kommt der Teil als neuer Zweig unter seinem Elternteil zurück, **ohne** die Teile, die auf ihn folgten: Sie bleiben dort,
wohin sie verschoben wurden. Stelle stattdessen ein ganzes Buch wieder her, wenn du die Geschichte so haben möchtest, wie sie war.
!!!

<a id="deleting-for-good"></a>

## Endgültig löschen

Auf die Bereinigung zu warten ist nicht immer das, was du willst: Einen Story-Teil oder einen Lorebook-Eintrag, den du garantiert nie wieder brauchst, kannst du
sofort entfernen. Wähle ihn aus und klicke auf **Endgültig löschen**; Marginalia fragt vorher nach, und **das lässt sich nicht rückgängig machen**.

![Einen Story-Teil endgültig löschen](../images/trash-delete-permanently.png)

- Nur **Story-Teile** und **Lorebook-Einträge** können endgültig gelöscht werden (samt ihren Zusammenfassungen und Tags). Die Schaltfläche
  ist deaktiviert, solange etwas anderes ausgewählt ist: Bücher, Lorebooks und alles Übrige warten auf die
  [Bereinigung](administration/cleanup.md) des Administrators, damit du nicht versehentlich ein ganzes Buch entfernen kannst.
- Story-Teile unterhalb eines entfernten Teils werden nicht mit ihm entfernt, egal ob sie gelöscht sind oder nicht: Sie wandern zu seinem
  Elternteil, wie wenn du einen Teil im Editor löschst. Wenn der Teil die Position war, an der ein Buch geöffnet war, öffnet sich das Buch
  stattdessen beim Elternteil.
- Marginalia löscht nichts, wenn etwas nicht entfernt werden kann (zum Beispiel weil eine Erweiterung das Objekt noch braucht), und sagt
  dir, welches Objekt das ist.

<a id="extended-content"></a>

### Erweiterter Inhalt

Marginalia speichert einen großen Teil der Daten eines Objekts (den Text eines Story-Teils, die Einstellungen eines Lorebook-Eintrags, Notizen, die
[Erweiterungen](extensions/index.md) gespeichert haben) als JSON daneben. **Erweiterter Inhalt** in einer Zeile zeigt sie an, sodass du
prüfen kannst, was ein Objekt enthält, bevor du es wiederherstellst, zum Beispiel um den richtigen Story-Teil zu finden. Objekte ohne solche
Daten (Ressourcen) haben keinen Link; bei einem Objekt, das keine hat, steht *Dieses Objekt hat keinen erweiterten Inhalt.*

<a id="administrators"></a>

## Administratoren

Administratoren sehen die gelöschten Objekte **aller Benutzer** und können jedes davon wiederherstellen. Der Filter **Benutzer** oberhalb der
Tabelle zeigt die Objekte eines Benutzers; die Spalte **Benutzer** sagt, wem sie gehören. Wiederhergestellte Objekte gehen zurück an ihren
Eigentümer.

Dieselbe Tabelle gibt es unter *Admin → Cleanup* (**Papierkorb**), sodass du sehen kannst, was die nächste Bereinigung entfernt. Objekte eines gelöschten
Benutzers können nicht wiederhergestellt werden: Sie hängen vom Benutzer ab.
