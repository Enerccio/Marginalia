---
label: Veröffentlichen & Viewer
order: 40
---

# Veröffentlichen & Viewer

Der **Viewer** ist eine Leseansicht deiner Bücher: nur der Text der Geschichte, ohne den Editor drumherum. Er funktioniert
gut auf Smartphones und Tablets. Wenn du ein Buch **veröffentlichst**, können es andere Benutzer derselben Marginalia-Installation im
Viewer lesen.

<a id="opening-the-viewer"></a>

## Den Viewer öffnen

Den Viewer findest du unter `/view` an deiner Marginalia-Adresse, zum Beispiel:

- Desktop-App: `http://127.0.0.1:8765/view`
- Server: `https://marginalia.example.com/view`

Er verwendet dieselbe Anmeldung wie Marginalia.

![Die Bücherliste des Viewers](../../images/viewer-list.png)

Die Liste zeigt deine Bücher mit ihren Tags und dem Zeitpunkt, an dem du sie zuletzt geöffnet hast. Du kannst sie nach **Name** (Bücher, deren Name
mit dem Text beginnt) und **Tags** (Bücher mit allen ausgewählten Tags) filtern. Sortiere sie nach **Zuletzt geöffnet** oder **Name**; ein Klick
auf die aktive Sortierschaltfläche kehrt die Reihenfolge um.

Klicke auf ein Buch, um es zu lesen.

<a id="folders-in-the-list"></a>

### Ordner in der Liste

Die Liste zeigt deine [Ordner](folders.md) so wie die Smartphone-Liste des Arbeitsbereichs: zuerst die Ordner, jeweils mit
der Anzahl der darin enthaltenen Bücher, danach die Bücher des aktuellen Ordners. Klicke auf einen Ordner, um ihn zu öffnen. Der Pfad über den
Filtern (`Books / Novels / Portal fantasy`) zeigt, wo du dich befindest, und ein Klick auf einen Teil davon führt dich dorthin zurück.

![Der Viewer in einem Ordner](../../images/viewer-folder.png)

- **Unterordner einbeziehen** listet alle Bücher unterhalb des aktuellen Ordners in beliebiger Tiefe auf, wobei der Ordner jedes Buchs unter seinem Namen steht.
- **Favoriten**, der Ordner der obersten Ebene, der existiert, solange du ein Lieblingsbuch hast, listet die Lieblingsbücher aller
  Ordner auf. Favoriten legst du in der [Bücherliste](folders.md#favorites) fest, nicht im Viewer.
- Die Filter wirken innerhalb des aktuellen Ordners (oder darunter mit *Unterordner einbeziehen*). Um alle deine Bücher zu durchsuchen, gehe also zur
  obersten Ebene und setze das Häkchen. **Zuletzt geöffnet** sortiert die Ordner nach ihrer letzten Änderung.
- Der Viewer öffnet sich in dem Ordner, in dem du aufgehört hast: Nach dem Lesen eines Buchs bringt dich der Pfeil zurück in denselben Ordner, und
  beim nächsten Besuch oder nach einem Neuladen beginnst du ebenfalls dort. Die Stelle wird in einem Cookie deines Browsers gespeichert (`marginalia_viewer_folder`), der
  Server speichert sie nicht, ein anderer Browser beginnt also auf der obersten Ebene. Ein gelöschter Ordner führt zur obersten Ebene.

<a id="reading"></a>

## Lesen

Die Leseansicht zeigt den [aktiven Zweig](branches-and-story-tree.md) des Buchs vom ersten bis zum letzten Abschnitt
im Buchlesestil (Blocksatz, mit Silbentrennung für die [Sprache](managing-books.md#the-about-tab) des Buchs). Andere Zweige, die Anweisungen für die Züge und die Metadaten werden nicht angezeigt. Die Pfeilschaltfläche
oben links bringt dich zurück zur Liste.

Die runde Schaltfläche oben rechts öffnet ein Menü mit **Textstilen** zum Lesen: die Stile *Normal* und *Book* sowie
die Stile, die du unter [Settings → Styles](../account.md#styles) erstellt hast (der mit dem Häkchen ist aktiv; bis du eine Wahl triffst, gilt der Stil Book).
Angeboten werden nur deine eigenen Stile, auch bei einem veröffentlichten Buch eines anderen Benutzers: Was der Autor zum Schreiben verwendet,
gelangt nicht zum Leser. Die Auswahl wird in einem Cookie deines Browsers gespeichert (`marginalia_reader_style`) und gilt daher für jedes Buch, das du
dort liest; der Server speichert sie nicht. Ein Stil, der nicht dir gehört (etwa weil sich im selben Browser ein anderer Benutzer angemeldet hat), wird ignoriert.

![Das Menü der Stile im Reader](../../images/viewer-style-menu.png)

![Ein Buch lesen](../../images/viewer-reading.png)

Du liest das Buch so, wie es jetzt ist: Neue Abschnitte erscheinen, wenn die Seite das nächste Mal geöffnet wird.

Ein langes Buch wird in Stücken gelesen: Die Abschnitte rund um deine Position werden angezeigt, die nächsten (und vorherigen) kommen beim
Scrollen hinzu, und weit entfernte werden wieder entfernt; eine Markierung *Loading* am Rand erscheint, wenn du schneller scrollst, als sie
eintreffen. Es werden höchstens so viele Abschnitte auf einmal geladen, wie die Einstellung **Auf einmal geladene Abschnitte in der Geschichte** in [deinem Konto](../account.md) festlegt; bleibt das Feld leer, wird das ganze Buch auf einmal geladen.

Der Viewer merkt sich, wo du bei jedem Buch aufgehört hast zu lesen: Beim nächsten Mal öffnet er das Buch an diesem Abschnitt. Die Position wird
nur im lokalen Speicher deines Browsers (pro Buch) abgelegt, nicht auf dem Server. Ein anderer Browser oder ein geleerter
Browser-Speicher beginnt also am Anfang.

[Bilder der Abschnitte](story-editor.md#images) werden dort angezeigt, wo der Autor sie platziert hat (nach dem Text, sofern der Autor keine andere Stelle gewählt hat), dir und den Lesern eines
[veröffentlichten](#publishing-a-book) Buchs, es sei denn, du entfernst auf dem Tab *About* des Buchs das Häkchen bei **Die Bilder den Lesern zeigen** (standardmäßig ist es gesetzt). Ohne Häkchen sehen die Leser den Text ohne die Bilder. Die Bilder werden nur so lange aus deinem Konto gelesen, wie das Buch veröffentlicht ist, nicht mehr, wenn du die Veröffentlichung zurücknimmst.

<a id="publishing-a-book"></a>

## Ein Buch veröffentlichen

Standardmäßig kannst nur du deine Bücher im Viewer öffnen. So lässt du andere Benutzer ein Buch lesen:

1. Öffne das Buch und setze auf dem Tab *About* das Häkchen bei **Veröffentlicht**.
2. Kopiere den Leserlink, der auf dem Tab *About* unter dem Kontrollkästchen erscheint. Der Link ist die Adresse deiner
   Installation (einschließlich ihres Kontextpfads, falls Marginalia nicht vom Stammverzeichnis aus bereitgestellt wird), gefolgt von `/view/` und der
   ID des Buchs: `<address of Marginalia>/view/<book ID>`. In Docker, wo Marginalia als Root-Anwendung läuft, sieht er
   so aus: `https://marginalia.example.com/view/0b6f3c1e-...`; wenn die Anwendung unter einem Kontextpfad wie
   `/marginalia` bereitgestellt ist, lautet der Link `https://example.com/marginalia/view/0b6f3c1e-...`. (Du kannst dieselbe Adresse auch
   aus der Adressleiste des Browsers kopieren, wenn das Buch im Viewer geöffnet ist.)
3. Sende die Adresse an die anderen Benutzer.

Andere Benutzer brauchen ein Konto in derselben Marginalia-Installation; sie melden sich an und sehen das Buch. Veröffentlichte Bücher erscheinen nicht
in ihrer Viewer-Liste, nur die Adresse öffnet sie. Sie können das Buch nur lesen, nicht ändern.

Beim Veröffentlichen wird das Buch so geteilt, wie es ist: Nur der Text der Abschnitte wird geteilt, die Bilder der Abschnitte bleiben privat.

Entferne das Häkchen bei **Veröffentlicht**, um das Teilen zu beenden: Die Adresse zeigt dann für alle außer dir *Book not found*. Gelöschte Bücher
lassen sich gar nicht mehr öffnen.
