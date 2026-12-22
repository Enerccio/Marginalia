---
label: Namensanbieter
order: 6
---

# Namensanbieter

Gibt dem Modell echte Namen zur Auswahl, statt es Namen erfinden zu lassen: die häufigsten Vornamen und Nachnamen vieler Länder. Während der [Namensgenerator](name-generator.md) neue Namen erfindet, die nur wie eine Kategorie klingen, liefert diese Erweiterung Namen, die es wirklich gibt, jeweils mit der Originalschreibweise neben der romanisierten: `Satō` und `佐藤`.

Die Erweiterung hat keine eigene Oberfläche und nichts zu konfigurieren. Andere Erweiterungen stellen ihre Funktionen dem Modell zur Verfügung: der [Lore Generator](lore-generator.md#tools) und die [Arc Outline](arc-outline.md), in denen du auswählst, welche Listen das Modell verwenden darf. Ihre Suite heißt *Name provider* im [Werkzeugfenster](tools.md), neben der Suite *Name generator*, und du kannst Listen von beiden, von einer von beiden oder von keiner ankreuzen.

<a id="what-the-model-can-do"></a>

## Was das Modell tun kann

| Funktion | Was sie macht |
|---|---|
| `list_real_name_lists` | Listet die Namenslisten auf; mit einem `filter` nur die, deren Name seine Wörter enthält. |
| `pick_real_names` | Wählt bis zu 100 verschiedene Namen aus einer Liste zufällig aus. Jeder Name ist ein Paar aus dem romanisierten und dem originalen Namen. |

Eine Liste mit weniger Namen als angefordert liefert alle ihre Namen. Dem Modell wird gesagt (siehe den Hinweis der Suite *Name provider* im [Werkzeugfenster](tools.md#choosing-the-tools)), dass es einen Namen aus dem Gelieferten auswählen und so schreiben soll, wie er zurückgegeben wurde, bei passendem Setting mit dem Original daneben; es darf einen Vornamen mit einem Nachnamen desselben Landes kombinieren.

<a id="commands"></a>

## Befehle

Dieselben Namen stehen auch als [Befehle](../commands/index.md) zur Verfügung, für die Kommandozeile und für [Agenten](../agents.md), die sie in ihren eigenen Prompts verwenden können (zum Beispiel für `/generate-lore-entry` des [Lore Generators](lore-generator.md)):

| Befehl | Was er macht |
|---|---|
| `/list-real-name-lists [<filter>]` | Listet die Listen als JSON-Array auf; mit einem Filter nur die, deren Name alle seine Wörter enthält (jedes am Wortanfang, in beliebiger Reihenfolge, ohne Beachtung der Groß- und Kleinschreibung). |
| `/pick-real-names list count` | Wählt bis zu 100 Namen der Liste zufällig aus und gibt sie als JSON-Array von Paaren zurück, jeweils der romanisierte und der originale Name. |

Beide lesen nur.

<a id="lists"></a>

## Listen

Es gibt etwa 180 Listen, benannt `<Country> - Surnames` und `<Country> - Forenames`: Nachnamen aus 75 Ländern und Vornamen aus 106 (`Japan - Surnames`, `Czechia - Forenames`, `Kosovo - Surnames`). Vornamen beider Geschlechter stehen in einer Liste. Eine Liste hat zwischen 5 und etwa 150 Namen, die häufigsten des Landes. Die Namen sind nicht neu gebildet: Ein Name, den du bekommst, ist ein Name, den Menschen tatsächlich tragen.

Einige Dutzend Einträge sind **Gruppen** von Listen nach Sprache: `<Language> - Forenames` und `<Language> - Surnames` für Spanisch (18 Länder), Portugiesisch, Französisch, Deutsch, Englisch, Arabisch, West-, Ost- und Südslawisch, Nordgermanisch, Nordisch, Uralisch, Baltisch, Turksprachig, Persisch, Chinesisch, Südasiatisch, Südostasiatisch, Kaukasisch, Albanisch und Rumänisch (wo es solche Listen gibt). Sie werden wie jede Liste aufgeführt und sind im [Werkzeugfenster](tools.md) ein einzelner Eintrag. Jeder Name einer Gruppe wird aus einer ihrer Listen zufällig gewählt, wobei jedes Land die gleiche Chance hat. Eine Anfrage nach 20 Namen liefert also Namen aus mehreren Ländern, nie zweimal denselben Namen. Länder, in denen mehrere Sprachen gesprochen werden (Belgien, Luxemburg, Malta, Andorra), gehören zu keiner Gruppe. Eine Gruppe ist eine Zeile in `name-groups.json`, siehe die [Plugin-README](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-provider/README.md#groups).

Die Daten stammen aus dem [Datensatz „popular names by country“](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0), der sie aus den Wikipedia-Listen der häufigsten Nachnamen und der beliebtesten Vornamen übernimmt. Die Namen in nichtlateinischen Schriften (Chinesisch, Japanisch, Koreanisch, Arabisch, Kyrillisch ...) haben eine Romanisierung, entweder aus der Quelle oder maschinell übersetzt. Prüfe daher die Schreibweise, wenn es darauf ankommt.

<a id="usage"></a>

## Verwendung

Lade die Erweiterung unter *Admin → Extensions*. Sie gilt für die nächste Generierung, auch wenn sie nach den Erweiterungen installiert wird, die sie verwenden, oder wenn sie entladen und neu installiert wird. Ohne sie und die anderen Suiten gibt es keinen Button *Tools*.
