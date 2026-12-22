---
label: Namensgenerator
order: 7
---

# Namensgenerator

Gibt dem Modell eine Möglichkeit, nach Namen zu fragen, statt sie zu erfinden. Die Namen stammen aus Listen echter Namen – Vor- und Nachnamen vieler Länder, Orte, Gottheiten, Monster, Drogen, Firmen, Speisen und mehr – und werden durch eine Markov-Kette neu gebildet, sodass sie wie die Kategorie klingen, ohne Kopien davon zu sein.

Die Erweiterung hat keine eigene Oberfläche und nichts zu konfigurieren. Andere Erweiterungen stellen ihre Funktionen dem Modell zur Verfügung; im Moment sind das der [Lore Generator](lore-generator.md#tools) und die [Arc Outline](arc-outline.md), wo du auswählst, welche Kategorien das Modell verwenden darf (siehe [Werkzeuge für das Modell](tools.md)); ihre Suite heißt *Name generator* und steht neben dem *Name provider* des [Name provider](name-provider.md), der echte statt erfundener Namen liefert.

![Auswahl der Namenskategorien im Fenster „Tools“ des Lore Generators](../../images/tools-dialog.png)

<a id="what-the-model-can-do"></a>

## Was das Modell tun kann

| Funktion | Was sie tut |
|---|---|
| `list_name_categories` | Listet die Kategorien von Namen auf; mit einem `filter` nur die, deren Name seine Wörter enthält. |
| `generate_names` | Erzeugt bis zu 100 neue Namen aus einer Kategorie. Optional mit kürzester und längster Länge. |

Ohne Längenangabe sind die Namen so lang, wie die Namen dieser Kategorie üblicherweise sind (eine Kategorie langer Firmennamen liefert lange Namen, eine mit kurzen Vornamen kurze). Das Modell kann andere Längen zwischen 2 und 30 Buchstaben anfordern. Eine kleine Kategorie liefert unter Umständen weniger Namen als angefordert, weil der Kette die unterschiedlichen Namen ausgehen. Das Modell darf sich frei einen der Namen aussuchen, ihn abwandeln oder zwei davon kombinieren; siehe den Hinweis der Suite *Name generator* im [Tools-Fenster](tools.md#choosing-the-tools).

<a id="commands"></a>

## Befehle

Dieselben Namen sind auch als [Befehle](../commands/index.md) verfügbar, für die Kommandozeile und für [Agenten](../agents.md), die sie in ihren eigenen Prompts verwenden können (zum Beispiel für `/generate-lore-entry` des [Lore Generators](lore-generator.md)):

| Befehl | Was er tut |
|---|---|
| `/list-name-categories [<filter>]` | Listet die Kategorien als JSON-Array auf; mit einem Filter nur die, deren Name alle seine Wörter enthält (jedes am Wortanfang, in beliebiger Reihenfolge, ohne Beachtung der Groß- und Kleinschreibung: `chad male` findet *Africa - Central Africa - Chad - Male*, aber nicht *…Female*). |
| `/generate-names category count [min_length [max_length]]` | Erzeugt bis zu 100 Namen der Kategorie und gibt sie als JSON-Array zurück. Jedes Mal andere Namen. |

Beide lesen nur.

<a id="categories"></a>

## Kategorien

Es gibt etwa 1270 Kategorien. Ihre Namen sagen, worum es geht:

- **Vor- und Nachnamen der Welt** aus Kate Monks Onomastikon: `Europe Western - France - Surnames`, `Ancient World - Egypt - Male`, `India - Hindu Gods - Goddesses`. Mehrere hundert davon.
- **Nachnamen aus 75 Ländern**, die romanisierten Nachnamen des [Datensatzes „popular names by country“](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0): `Armenia - Surnames`, `Japan - Surnames`, `Kosovo - Surnames`. Das sind kleine Listen (6 bis etwa 150 Namen), daher bleiben die Ketten kurz und die neuen Namen liegen nah an den echten; für die echten Namen selbst nimm den [Name provider](name-provider.md).
- **Listen aus anderen Sammlungen**: Götter, Engel, Dämonen, antike Städte und Staaten, Kaiser, Planeten (fantasygen), Corpora (Tiere, Tarot, Tolkien-Namen, Häuser aus Game of Thrones, Drogen, Krankenhäuser, Stoffe, Edelsteine, Programmiersprachen ...) und markov-namegen-lib (Pokemon, Drachen, Cocktails, Banken, römische Ortsnamen ...).

<a id="groups"></a>

### Gruppen

Etwa 170 Einträge sind **Gruppen** von Kategorien. Sie fassen die vielen kleinen Listen einer Sprache zusammen, sodass du nach `German - Male` fragst, statt zwischen *Germany - Germanic - Male*, *Germany - Biblical - Male*, *Austria - First names - Male* und den übrigen zu wählen. Sie werden wie jede Kategorie aufgelistet, und eine Gruppe ist im [Tools-Fenster](tools.md) ein einzelner Eintrag. Die Gruppen:

- **Nach Sprache**, jeweils als `- Male`, `- Female` und `- Surnames`, wo es solche Listen gibt: Deutsch, Französisch, Spanisch (die Nachnamen schließen Lateinamerika ein), Italienisch, Portugiesisch, Niederländisch, Skandinavisch, Finnisch, Baltisch, Irisch, Schottisch, Walisisch, Keltisch (alle zusammen), West-, Ost- und Südslawisch, Griechisch, Ungarisch, Rumänisch, Albanisch, Kaukasisch, Türkisch, Persisch, Arabisch, Jüdisch, Hindu (die vier alphabetischen Listen männlicher Namen als eine), Südasiatisch, Südostasiatisch, Malaiisch-Indonesisch, Polynesisch und die afrikanischen Regionen (West, Ost, Süd, Nord, Zentral). `Chinese`, `Japanese`, `Korean` und `Vietnamese` haben `- Surnames`.
- **Beliebiges Geschlecht**: `<Language> - Forenames` (`German - Forenames`, `Spanish - Forenames`, `Celtic - Forenames` ...) nimmt die männlichen und weiblichen Listen der Sprache sowie ihre Listen von Namen für beide Geschlechter, sodass ein Aufruf Männer- und Frauennamen gemischt liefert (die Anteile folgen den Größen der Listen, meist zwischen der Hälfte und drei Vierteln Männer). Chinesisch, Japanisch, Koreanisch und Vietnamesisch haben das ebenfalls. Sprachen, bei denen die Mischung schief wäre (Türkisch, Südasiatisch, West- und Südafrikanisch, Malaiisch-Indonesisch), haben nur die männlichen und weiblichen Gruppen.
- **Aus der Vergangenheit**: Angelsächsisch, Mittelalterlich-Germanisch, Mittelalterlich-Englisch, Alter Orient.
- **Indigene Völker Amerikas**: `Native American - Male`, `- Female` und `- Surnames` (die nordamerikanischen Kategorien des Onomastikons: Apache, Sioux, Irokesen, Cherokee, Inuit ...) und dasselbe für Mittel- und Südamerika (Azteken, Maya, Inka, Amazonas).
- **Sonstiges**: `English - Surnames` (Patronyme, Berufe, Orte ...), `Saints`, `Deities`, `Fantasy Creatures`, `Game of Thrones Houses`.

Für jeden Namen wählt die Erweiterung zuerst zufällig eine der Kategorien der Gruppe aus und bildet den Namen dann mit der Kette dieser Kategorie (mit ihren üblichen Längen). So klingt ein Name nach einem Volk und einer Sprache statt nach einer Mischung aus allen, und ein Aufruf liefert Namen aus mehreren. Die Listen der Länder, die nach Herkunft oder nach Buchstaben aufgeteilt sind, werden nach ihrer Größe gewählt (eine Liste mit 600 Namen wird häufiger gewählt als eine mit 10); in den Gruppen ganzer Sprachen und Länder (Türkisch, Kaukasisch, Baltisch, Polynesisch, die afrikanischen Regionen, Indigene Völker Amerikas ...) hat jedes Mitglied dieselbe Chance. Die Quellen mancher Gruppen sind kurz und teils englische Übersetzungen (*Calf-Woman*), daher sind die Namen grob.
Eine Gruppe ist eine Zeile in `name-groups.json` (die Mitglieder und wie sie gewählt werden), siehe die [README des Plugins](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md#groups).

Jede Kategorie hat eine Kette in der Länge, die am besten passte (kurze Listen bekommen kurze Ketten, die die Originale weniger wiederholen), und die Längen, die ihre Namen üblicherweise haben. Die Listen selbst sind nicht Teil von Marginalia: Nur die Wahrscheinlichkeiten sind es, sodass sich die ursprünglichen Namen nicht aus der Erweiterung auslesen lassen. Einige der Quellen haben eigene Lizenzen, siehe die [README des Plugins](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md).

<a id="usage"></a>

## Verwendung

Lade die Erweiterung unter *Admin → Extensions*. Sie gilt ab der nächsten Generierung; Erweiterungen, die sie nutzen, finden sie, sobald sie geladen ist, auch wenn sie nach ihnen installiert oder entladen und erneut installiert wird – ein Neustart des Lore Generators ist nicht nötig. Ohne sie und die anderen Suiten hat der Lore Generator keinen Button *Tools*.
