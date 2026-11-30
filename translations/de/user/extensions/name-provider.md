---
label: Namensgeber
order: 6
---

# Namensgeber

Gibt dem Modell echte Namen zur Auswahl, statt dass es welche erfindet: die häufigsten Vor- und Nachnamen vieler Länder. Während der [Namensgenerator](name-generator.md) neue Namen erfindet, die nur nach einer Kategorie klingen, liefert diese Erweiterung Namen, die es wirklich gibt, jeweils mit der Originalschreibweise neben der romanisierten: `Satō` und `佐藤`.

Die Erweiterung hat keinen eigenen Bildschirm und nichts zu konfigurieren. Andere Erweiterungen bieten dem Modell ihre Funktionen an: der [Lore Generator](lore-generator.md#tools) und die [Arc Outline](arc-outline.md), wo du auswählst, welche Listen das Modell verwenden darf. Ihre Suite ist *Name provider* im [Werkzeugfenster](tools.md), neben der Suite *Name generator*, und du kannst Listen aus beiden, aus einer davon oder aus keiner ankreuzen.

<a id="what-the-model-can-do"></a>

## Was das Modell tun kann

| Funktion | Was sie tut |
|---|---|
| `list_real_name_lists` | Listet die Namenslisten auf; mit einem `filter` nur jene, die dessen Wörter im Namen tragen. |
| `pick_real_names` | Wählt zufällig bis zu 100 verschiedene Namen aus einer Liste aus. Jeder Name ist ein Paar: der romanisierte Name und der originale. |

Eine Liste mit weniger Namen als angefordert gibt alle zurück. Dem Modell wird gesagt (siehe den Hinweis der Suite *Name provider* im [Werkzeugfenster](tools.md#choosing-the-tools)), dass es einen Namen aus dem wählen soll, was es bekommt, und ihn so schreiben soll, wie er zurückgegeben wurde, mit dem Original daneben, wenn das zum Setting passt; es darf einen Vornamen mit einem Nachnamen desselben Landes kombinieren.

<a id="commands"></a>

## Befehle

Dieselben Namen sind als [Befehle](../commands/index.md) verfügbar, für die Kommandozeile und für [Agenten](../agents.md), die sie in ihren eigenen Prompts verwenden können (zum Beispiel für `/generate-lore-entry` des [Lore Generator](lore-generator.md)):

| Befehl | Was er tut |
|---|---|
| `/list-real-name-lists [<filter>]` | Listet die Listen als JSON-Array auf; mit einem Filter nur jene, deren Name alle seine Wörter enthält (jedes am Anfang eines Wortes, in beliebiger Reihenfolge, ohne Beachtung der Groß- und Kleinschreibung). |
| `/pick-real-names list count` | Wählt zufällig bis zu 100 Namen der Liste aus und gibt sie als JSON-Array von Paaren zurück: der romanisierte Name und der originale. |

Beide lesen nur.

<a id="lists"></a>

## Listen

Es gibt etwa 180 Listen mit den Namen `<Country> - Surnames` und `<Country> - Forenames`: Nachnamen aus 75 Ländern und Vornamen aus 106 (`Japan - Surnames`, `Czechia - Forenames`, `Kosovo - Surnames`). Vornamen beider Geschlechter stehen in einer Liste. Eine Liste hat zwischen 5 und etwa 150 Namen, die häufigsten des Landes. Die Namen werden nicht neu erfunden: Ein Name, den du bekommst, ist ein Name, den Menschen tragen.

Einige Dutzend Einträge sind **Gruppen** von Listen nach Sprache: `<Language> - Forenames` und `<Language> - Surnames` für Spanisch (18 Länder), Portugiesisch, Französisch, Deutsch, Englisch, Arabisch, West-, Ost- und Südslawisch, Nordgermanisch, Nordisch, Uralisch, Baltisch, Turksprachen, Persisch, Chinesisch, Südasiatisch, Südostasiatisch, Kaukasisch, Albanisch und Rumänisch (wo es solche Listen gibt). Sie werden wie jede Liste aufgeführt und sind ein einzelner Eintrag im [Werkzeugfenster](tools.md). Jeder Name einer Gruppe wird aus einer ihrer Listen gewählt, die zufällig bestimmt wird, jedes Land mit derselben Wahrscheinlichkeit, sodass eine Anfrage nach 20 Namen Namen aus mehreren Ländern liefert, nie denselben Namen zweimal. Länder, in denen mehrere Sprachen gesprochen werden (Belgien, Luxemburg, Malta, Andorra), gehören zu keiner Gruppe. Eine Gruppe ist eine Zeile in `name-groups.json`, siehe die [README des Plugins](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-provider/README.md#groups).

Die Daten stammen aus dem [Datensatz der beliebten Namen nach Land](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0), der sie aus Wikipedias Listen der häufigsten Nachnamen und der beliebtesten Vornamen übernimmt. Die in nicht lateinischen Schriften geschriebenen Namen (Chinesisch, Japanisch, Koreanisch, Arabisch, Kyrillisch...) haben eine Romanisierung, entweder eine aus der Quelle oder eine maschinell übersetzte; prüfe also die Schreibweise, wenn es darauf ankommt.

<a id="usage"></a>

## Verwendung

Lade die Erweiterung unter *Admin → Extensions*. Sie gilt ab der nächsten Generierung, auch wenn sie nach den Erweiterungen installiert wird, die sie verwenden, oder entladen und erneut installiert wird. Ohne sie und die anderen Suiten gibt es keinen Button *Tools*.
