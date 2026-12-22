---
label: Hilfeassistent
order: 60
---

# Hilfeassistent

Der Hilfeassistent ist ein Chat, der Fragen zu Marginalia anhand des Handbuchs beantwortet. Ein Administrator legt fest, welches Modell er verwendet, und erteilt den Benutzern, die ihn befragen dürfen, in deren [Berechtigungen](permissions.md) die Berechtigung **Hilfeassistent** (Administratoren dürfen es immer); sie brauchen kein eigenes Modell. Benutzer, die schon existierten, als die Berechtigungen eingeführt wurden, haben sie erhalten, wenn der Assistent damals eingeschaltet war; neue Benutzer haben sie nicht.

Sobald ein Benutzer ihn verwenden kann, sieht er unten rechts im Fenster einen runden Roboter-Button. Er öffnet den Chat; das Panel zeigt an, welches Modell antwortet, und warnt, wenn das Limit des Benutzers gilt (siehe [Wer bezahlt](#who-pays)). Das Modell schlägt die Antworten im Handbuch nach (es kann darin suchen und dessen Seiten lesen), nennt die verwendeten Seiten als Links zum [veröffentlichten Handbuch](https://enerccio.github.io/Marginalia/) (sie öffnen sich in einem neuen Tab) und erklärt: Es ändert nichts und sieht die Bücher des Benutzers nicht, sofern der Benutzer es nicht erlaubt (siehe [Deine Bücher](#your-books)). Es kann auch nachsehen, was schiefgelaufen ist, wenn etwas fehlschlägt (siehe [Wenn etwas schiefgeht](#when-something-goes-wrong)), und den Benutzer irgendwohin führen, wenn du das erlaubst (siehe [Den Weg zeigen](#showing-the-way)). Das Gespräch bleibt erhalten, bis sich der Benutzer abmeldet (das Schließen des Panels oder das Neuladen der Seite behält es), der Besen-Button löscht es. Es liest das Handbuch in der Sprache der Oberfläche des Benutzers, wenn das Handbuch in diese übersetzt ist, und die Links führen zum Handbuch in dieser Sprache; eine Seite, die nicht übersetzt ist, wird auf Englisch gelesen.

![Der Hilfeassistent beantwortet eine Frage](../../images/help-assistant.png)

Der Button erscheint, wenn ein Benutzer Marginalia öffnet, und das Modell sowie die Limit-Warnung werden bei jedem Öffnen des Panels neu gelesen; wenn du die Berechtigung entziehst oder das Modell entfernst, verlieren Benutzer, die die Seite schon geöffnet haben, den Button, sobald sie sie neu laden (oder das Panel öffnen).

<a id="settings"></a>

## Einstellungen

Öffne **Admin → Hilfeassistent**:

![Der Tab Hilfeassistent](../../images/admin-help-assistant.png)

| Einstellung | |
|---|---|
| **Modell** | Eines *deiner eigenen* [Modelle](../inference-providers.md), mit den Benutzern geteilt oder nicht. Modelle, die andere Administratoren teilen, stehen nicht in der Liste. |
| **Lesen von Administrationsdaten erlauben** | Lässt den Assistenten den Zustand der Erweiterungen und ihre Logs, die Datenbank-Backups und die anderen Daten der Admin-Seite lesen, *für einen Administrator, der ihn danach fragt*, siehe [Administrationsdaten](#administration-data). Standardmäßig aus. |
| **Prompt für Administratoren**, **Prompt für andere Benutzer** | Die Anweisungen, die das Modell bei jeder Frage erhält; siehe [Prompts](#prompts). |

Zwei Einstellungen hängen vom Benutzer ab und befinden sich in dessen [Berechtigung](permissions.md#settings-of-a-permission) **Hilfeassistent** (öffne sie mit dem Schlüssel-Button unter **Admin → Users**; beide sind standardmäßig aus):

| Einstellung der Berechtigung | |
|---|---|
| **Limits anwenden** | Nur für ein geteiltes Modell, siehe [Wer bezahlt](#who-pays). |
| **Navigation in der Oberfläche erlauben** | Lässt den Assistenten einen Bereich öffnen, einen Tab auswählen oder den Dialog zum Hinzufügen von etwas öffnen, wenn ein Benutzer ihn bittet, ihm zu zeigen, wo etwas ist, siehe [Den Weg zeigen](#showing-the-way). |

Ein Administrator, der keine solche Berechtigung hat, wird mit beiden ausgeschalteten Einstellungen bedient.

Die Einstellungen werden mit **Speichern** gespeichert. Der Assistent fragt das Modell ohne [Protokoll](../protocols.md) an, daher gelten die Einstellungen des Modells selbst. Er hört von selbst auf zu arbeiten, wenn das Modell gelöscht wird oder wenn sein Eigentümer kein Administrator mehr ist; so wird ein Modell, das einem gewöhnlichen Benutzer gehört, nie für alle freigegeben.

<a id="what-the-assistant-sees-of-the-screen"></a>

## Was der Assistent vom Bildschirm sieht

Das Modell kann sehen, was der Benutzer gerade tut (es wird angewiesen, das zu tun, wenn sich eine Frage auf „hier“ oder „das“ bezieht): welcher Bereich, Tab oder Dialog geöffnet ist, als kurze Beschreibung für jeden Teil des Bildschirms – zum Beispiel der Titel des geöffneten Buchs und dessen geöffneter Tab oder der Titel eines geöffneten Dialogs. Die Tabs, die nicht geöffnet sind, werden nur aufgelistet, und es liest sie nur, wenn die Frage es erfordert. Bei einem geöffneten Formular erhält es außerdem, was daran gerade falsch ist: die Felder, die das Formular als ungültig markiert, samt der angezeigten Meldung, die leeren Pflichtfelder und das, was das Formular feldübergreifend prüft (bei einem Modell: Die Antwort muss kleiner als der Kontext sein). Es erhält nur die *Namen* der Felder, nie das, was darin eingetippt ist. Den Text einer Geschichte, eines Lorebook-Eintrags, einen API-Schlüssel oder ein Passwort erhält es nie.

![Der Assistent erklärt, warum das Formular eines neuen Modells noch nicht gespeichert werden kann](../../images/help-assistant-form.png)

<a id="your-books"></a>

## Deine Bücher

Das Panel des Assistenten hat das Kontrollkästchen **Den Assistenten meine Bücher ansehen lassen**, standardmäßig aus und von jedem Benutzer für sich selbst gesetzt (es wird in dessen Einstellungen gespeichert). Ein Hinweis darunter erklärt, was es bedeutet: Der Assistent liest Ordnernamen, Titel, Beschreibungen und die Schreibeinstellungen der Bücher und durchsucht deren Text, liest aber nie den Text einer Geschichte, und was er liest, wird an die KI gesendet, die antwortet – das ist das Modell, das du oben gewählt hast; sag das den Benutzern also, wenn es ein Dienst außerhalb deiner Kontrolle ist.

![Das Panel des Assistenten mit dem Kontrollkästchen für die Bücher](../../images/help-assistant-books.png)

Wenn es eingeschaltet ist, erhält das Modell drei Funktionen, alle schreibgeschützt und nur für die Bücher des Benutzers, der fragt:

| Funktion | |
|---|---|
| `list_folder` | Die Unterordner eines Ordners mit der Anzahl der Bücher darunter sowie dessen Bücher mit Titel und Beschreibung. Ein Pfad wie `Sci-fi/Expanse` benennt den Ordner, ohne Angabe ist es die oberste Ebene. |
| `search_books` | Findet Bücher anhand der Wörter des Titels oder der Beschreibung oder anhand des Textes der Geschichte, optional innerhalb eines Ordners („Wo ist mein Buch über wahre Liebende?“). Es sagt, wo ein Treffer war und in welchem Ordner; der gefundene Text wird nicht zurückgegeben. |
| `get_book_settings` | Die Sprache, Erzählperspektive, Zeitform und der Stil eines Buchs und woher jedes davon kommt (das Buch, ein Ordner, die Benutzereinstellungen oder der eingebaute Standard). Die Prompts werden nur als *ein eigener Text* oder *der eingebaute Text* angegeben, samt ihrer Herkunft. |

Es kann nichts ändern, verschieben oder erstellen. Die Listen sind gekürzt (hundert Einträge, zwanzig Treffer) und die Beschreibungen verkürzt.

<a id="when-something-goes-wrong"></a>

## Wenn etwas schiefgeht

Wenn ein Benutzer sagt, dass etwas fehlgeschlagen ist („Ich bekomme einen Fehler“, „Es speichert nicht“, „Das Modell antwortet nicht“), kann der Assistent lesen, was Marginalia ihm angezeigt hat: die letzten Fehler, die fehlgeschlagenen Anfragen an den Modellanbieter (falscher Schlüssel, kein solches Modell, Limit erreicht, Zeitüberschreitung ...), die Warnungen und die Meldungen von Formularen, die nicht gespeichert werden konnten, die neuesten zuerst und mit der Angabe, wie lange es jeweils her ist. Er erklärt, was die Meldung bedeutet und was zu beheben ist, und bei einem geöffneten Formular sagt er, welche Felder zu ändern sind.

Was aufgezeichnet wird und wo:

* alles, was einem Benutzer als Fehler oder Warnung in einer Benachrichtigung angezeigt wird, sowie die Meldung einer fehlgeschlagenen Validierung wird für die Sitzung gespeichert (die letzten 20);
* unerwartete Fehler (die mit einem Dialog mit Stack-Trace) und fehlgeschlagene Anfragen an einen Anbieter werden zusätzlich vom Browser-Tab gespeichert (die letzten drei, in dessen Session Storage), sodass sie auch nach dem Neuladen der Seite oder nach dem Ablaufen der Sitzung noch vorhanden sind.

Der Assistent erhält den Text, den der Benutzer gesehen hat, und bei einem Fehler die Namen und Meldungen der Exceptions, ohne den Stack-Trace. Jeder Text wird bei 400 Zeichen abgeschnitten, und was wie ein Schlüssel, ein Token oder ein Passwort aussieht, wird entfernt; der Text einer Meldung kann aber dennoch einen Teil dessen enthalten, was ein Anbieter oder das System gesagt hat, zum Beispiel die Antwort eines Anbieters auf eine Anfrage. Das Modell, das antwortet, ist das, das du gewählt hast, und das kann ein externer Anbieter sein: Denk daran, wenn du es [auswählst](#settings).
<a id="showing-the-way"></a>

## Den Weg zeigen

Ist **Navigation in der Oberfläche erlauben** in den Berechtigungen des Benutzers aktiviert, kann der Assistent auf Wunsch einige Dinge direkt im Fenster tun
("Zeig mir, wo die Lorebooks sind", "Bring mich zu den Backups", "Wie füge ich ein Modell hinzu?"): einen Bereich öffnen (Books, Lorebooks, Settings, ...), die Admin-Seite
(die nur Administratoren haben), einen Tab der Settings, der Admin-Seite oder des Story-Editors auswählen oder die Schaltfläche drücken, die
den Dialog zum Hinzufügen eines Books, eines Modells oder eines Protokolls öffnet (der Dialog wird nur geöffnet, es wird nichts angelegt, bis der Benutzer ihn ausfüllt
und bestätigt; er wird nicht angeboten, solange ein anderer Dialog offen ist). Der Assistent sagt dem Benutzer, was er getan hat.
Mehr kann er nicht: Er drückt keine anderen Schaltflächen, tippt nichts ein, speichert, löscht und generiert nichts, schließt keinen Dialog und meldet niemanden ab. Ein Benutzer, der
etwas nicht öffnen kann, kann es auch nicht vom Assistenten öffnen lassen. Der Assistent bewegt sich nicht von sich aus, sondern nur auf Anfrage.
Wo die Navigation gesperrt ist (der geöffnete Bereich hat ungespeicherte Änderungen, ein Book wird gerade generiert), kann er sich nicht bewegen.

![Der Assistent hat auf Anfrage den Tab Database Backups geöffnet](../../images/help-assistant-navigate.png)

Wenn du das erlaubst, erfährt das Modell außerdem die Namen der Elemente auf dem Bildschirm und was sie bieten; das sind dieselben Arten von
Informationen wie unter [Was der Assistent vom Bildschirm sieht](#what-the-assistant-sees-of-the-screen).

<a id="administration-data"></a>

## Administrationsdaten

Ist **Lesen von Administrationsdaten erlauben** aktiviert, kann der Assistent die Daten der Admin-Seite für einen Administrator lesen, der danach fragt
("Warum funktioniert Side Query nicht?", "Wann war das letzte Backup?"), und für niemanden sonst. Ein gewöhnlicher Benutzer
bekommt sie nie, egal was die Einstellung sagt, und das wird bei jedem Lesen erneut geprüft.

| Thema | Was gelesen wird |
|---|---|
| Extensions | Jede installierte [Extension](../extensions/index.md) mit ihrer Version, ob sie aktiv ist, von dir gestoppt wurde oder nicht starten konnte, und das Ergebnis ihrer Überprüfung |
| Das Log einer Extension | Die letzten Zeilen ihres Logs (standardmäßig 40, höchstens 200), dasselbe wie **Admin → Extensions → Log** |
| Benutzer | Wie viele Benutzer es gibt, wie viele Administratoren und wie viele gesperrt sind; keine Namen |
| Datenbank-Backups | Die Größe der Datenbank, wie viele Backups es gibt und wann das neueste erstellt wurde, der Zeitplan, ob eine Wiederherstellung aussteht |
| Bereinigung | Was eine [Bereinigung](cleanup.md) entfernen würde (es wird nichts entfernt) und was sie blockiert |
| Anwendung | Die Java-Version, der verwendete Arbeitsspeicher und wie lange die Anwendung bereits läuft |

Der Zugriff ist rein lesend: Der Assistent kann dort nichts starten, stoppen oder entfernen. Bedenke, dass alles davon an das Modell gesendet wird, das
antwortet, und das kann ein externer Anbieter sein. Das Log einer Extension kann außerdem Text enthalten, den die Extension geschrieben hat (eine
Logzeile wird bei 400 Zeichen abgeschnitten, und Schlüssel, Tokens und Passwörter werden entfernt, aber darüber hinaus geschieht nichts damit). Deshalb ist die Einstellung ausgeschaltet, bis du sie
einschaltest.

## Prompts

Es gibt zwei Prompts: einen für Administratoren (die nach der Admin-Seite fragen dürfen) und einen für alle anderen (denen
gesagt wird, dass die Administration Administratoren vorbehalten ist). Beide sind mit den Standardtexten gefüllt; ändere den Text und speichere, **Reset
to default** stellt den Standard wieder her. Ein Prompt, der leer ist oder dem Standard entspricht, wird als "der Standard" gespeichert, sodass er
mit einer neuen Version von Marginalia besser wird; einen geänderten Prompt musst du selbst auf dem aktuellen Stand halten.

`{{manualIndex}}` wird in einem Prompt durch die Liste der Seiten des Handbuchs ersetzt (Pfad, Titel und worum es auf der Seite geht); so
weiß das Modell, was es lesen kann. Lässt du es weg, findet das Modell Seiten nur über die Suche. Behalte die Anweisungen bei, im Handbuch
nachzuschlagen und dies zu sagen, wenn es eine Frage nicht abdeckt, sonst werden die Antworten unzuverlässiger. Die Regeln
für die Werkzeuge, die Fehler lesen, sich durch die Oberfläche bewegen und die Administrationsdaten lesen, werden von
Marginalia zum Prompt hinzugefügt (du musst sie nicht darin behalten), und zwar nur für die Werkzeuge, die erlaubt sind.

<a id="who-pays"></a>

## Wer bezahlt

Die Benutzer sehen nie das Modell oder seinen API-Schlüssel; ihre Fragen laufen über die Anwendung.

| Modell | **Limits anwenden** (Berechtigung des Benutzers) | Was passiert |
|---|---|---|
| Geteilt | an | Eine Frage ist eine Anfrage wie jede andere an das geteilte Modell: Das [Limit](../inference-providers.md#limits-of-shared-providers), das du für den Benutzer festgelegt hast, wird geprüft, und die Tokens werden zur Nutzung des Benutzers addiert. Ein Benutzer, dessen Limit erreicht ist (oder der das Modell nicht nutzen darf), bekommt keine Antwort. |
| Geteilt | aus | Der Besitzer des Modells zahlt. Das Limit des Benutzers wird ignoriert und für den Benutzer wird nichts gezählt. |
| Nicht geteilt | (keine Wirkung) | Der Besitzer des Modells zahlt: kein Limit, nichts wird für den Benutzer gezählt. Das Modell wird nur vom Assistenten verwendet. |

Deine eigenen Fragen zählen auf dieselbe Weise; für dich ist das Modell einfach ein weiteres Modell.
