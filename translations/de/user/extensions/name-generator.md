---
label: Namensgenerator
order: 7
---

# Namensgenerator

Gibt dem Modell die Möglichkeit, nach Namen zu fragen, statt sie zu erfinden. Die Namen stammen aus Listen echter Namen – Vornamen und Nachnamen vieler Länder, Orte, Gottheiten, Monster, Medikamente, Firmen, Speisen und mehr – und werden durch eine Markow-Kette neu gebildet. So klingen sie nach der Kategorie, ohne Kopien davon zu sein.

Die Erweiterung hat keinen eigenen Bildschirm und nichts zu konfigurieren. Andere Erweiterungen bieten dem Modell ihre Funktionen an; derzeit sind das der [Lore Generator](lore-generator.md#tools) und der [Arc Outline](arc-outline.md), wo du auswählst, welche Kategorien das Modell verwenden darf (siehe [Werkzeuge für das Modell](tools.md)). Ihre Suite heißt *Name generator*, daneben steht der *Name provider* des [Name provider](name-provider.md), der echte Namen statt erfundener ausgibt.

![Auswahl der Namenskategorien im Werkzeugfenster des Lore Generator](../../images/tools-dialog.png)

<a id="what-the-model-can-do"></a>

## Was das Modell tun kann

| Funktion | Was sie tut |
|---|---|
| `list_name_categories` | Listet die Namenskategorien auf; mit einem `filter` nur jene, deren Name dessen Wörter enthält. |
| `generate_names` | Erzeugt bis zu 100 neue Namen einer Kategorie. Optional mit einer kürzesten und längsten Länge. |

Ohne Längenangabe sind die Namen so lang, wie die Namen dieser Kategorie üblicherweise sind (eine Kategorie mit langen Firmennamen liefert lange Namen, eine mit kurzen Vornamen kurze). Das Modell kann andere Längen zwischen 2 und 30 Buchstaben anfordern. Eine kleine Kategorie liefert unter Umständen weniger Namen als angefordert, weil der Kette die verschiedenen Namen ausgehen. Dem Modell steht es frei, einen der Namen zu wählen, ihn abzuändern oder zwei davon zu kombinieren; siehe den Hinweis der Suite *Name generator* im [Werkzeugfenster](tools.md#choosing-the-tools).

<a id="commands"></a>

## Befehle

Dieselben Namen stehen auch als [Befehle](../commands/index.md) zur Verfügung, für die Befehlszeile und für [Agenten](../agents.md), die sie in ihren eigenen Prompts verwenden können (zum Beispiel für `/generate-lore-entry` des [Lore Generator](lore-generator.md)):

| Befehl | Was er tut |
|---|---|
| `/list-name-categories [<filter>]` | Listet die Kategorien als JSON-Array auf; mit einem Filter nur jene, deren Name alle seine Wörter enthält (jedes am Anfang eines Wortes, in beliebiger Reihenfolge, ohne Beachtung der Groß- und Kleinschreibung: `chad male` findet *Africa - Central Africa - Chad - Male*, aber nicht *…Female*). |
| `/generate-names category count [min_length [max_length]]` | Erzeugt bis zu 100 Namen der Kategorie und gibt sie als JSON-Array zurück. Jedes Mal andere Namen. |

Beide lesen nur.

<a id="categories"></a>

## Kategorien

Es gibt etwa 1270 Kategorien. Ihre Namen sagen, was sie sind:

- **Vornamen und Nachnamen der Welt**, aus Kate Monks Onomastikon: `Europe Western - France - Surnames`, `Ancient World - Egypt - Male`, `India - Hindu Gods - Goddesses`. Mehrere Hundert davon.
- **Nachnamen aus 75 Ländern**, die romanisierten Nachnamen aus dem [Datensatz beliebter Namen nach Ländern](https://github.com/sigpwned/popular-names-by-country-dataset) (CC0): `Armenia - Surnames`, `Japan - Surnames`, `Kosovo - Surnames`. Es sind kleine Listen (6 bis etwa 150 Namen), daher bleiben die Ketten kurz und die neuen Namen liegen nah an den echten; wenn du die echten selbst willst, nimm den [Name provider](name-provider.md).
- **Listen aus anderen Sammlungen**: Götter, Engel, Dämonen, antike Städte und Staaten, Kaiser, Planeten (fantasygen), Corpora (Tiere, Tarot, Tolkien-Namen, Häuser aus Game of Thrones, Medikamente, Krankenhäuser, Stoffe, Edelsteine, Programmiersprachen ...) und markov-namegen-lib (Pokemon, Drachen, Cocktails, Banken, römische Ortsnamen ...).

<a id="groups"></a>

### Gruppen

Etwa 170 Einträge sind **Gruppen** von Kategorien. Sie fassen die vielen kleinen Listen einer Sprache zusammen, sodass du nach `German - Male` fragst, statt zwischen *Germany - Germanic - Male*, *Germany - Biblical - Male*, *Austria - First names - Male* und den übrigen auszuwählen. Sie werden wie jede Kategorie aufgelistet, und eine Gruppe ist ein einziger Eintrag im [Werkzeugfenster](tools.md). Die Gruppen:

- **Nach Sprache**, jeweils als `- Male`, `- Female` und `- Surnames`, wo es solche Listen gibt: Deutsch, Französisch, Spanisch (die Nachnamen schließen Lateinamerika ein), Italienisch, Portugiesisch, Niederländisch, Skandinavisch, Ostseefinnisch, Baltisch, Irisch, Schottisch, Walisisch, Keltisch (alle davon), West-, Ost- und Südslawisch, Griechisch, Ungarisch, Rumänisch, Albanisch, Kaukasisch, Turksprachig, Persisch, Arabisch, Jüdisch, Hinduistisch (die vier alphabetischen Listen männlicher Namen als eine), Südasiatisch, Südostasiatisch, Malaiisch-Indonesisch, Polynesisch und die afrikanischen Regionen (West, Ost, Süd, Nord, Zentral). `Chinese`, `Japanese`, `Korean` und `Vietnamese` haben `- Surnames`.
- **Beliebiges Geschlecht**: `<Language> - Forenames` (`German - Forenames`, `Spanish - Forenames`, `Celtic - Forenames` ...) nimmt die männlichen und die weiblichen Listen der Sprache sowie ihre Listen mit Namen für beide Geschlechter, sodass ein Aufruf Männer- und Frauennamen gemischt liefert (die Anteile richten sich nach der Größe der Listen, meist zwischen der Hälfte und drei Vierteln Männer). Chinesisch, Japanisch, Koreanisch und Vietnamesisch haben das auch. Sprachen, bei denen die Mischung einseitig wäre (Turksprachig, Südasiatisch, West- und Südafrikanisch, Malaiisch-Indonesisch), haben nur die männlichen und weiblichen Gruppen.
- **Aus der Vergangenheit**: Angelsächsisch, Mittelalterlich-Germanisch, Mittelalterlich-Englisch, Alter Orient.
- **Indigene Völker Amerikas**: `Native American - Male`, `- Female` und `- Surnames` (die nordamerikanischen Kategorien des Onomastikon: Apache, Sioux, Iroquois, Cherokee, Inuit ...) und dasselbe für Mittel- und Südamerika (Aztec, Maya, Inca, Amazonian).
- **Sonstiges**: `English - Surnames` (Patronyme, Berufe, Orte ...), `Saints`, `Deities`, `Fantasy Creatures`, `Game of Thrones Houses`.

Für jeden Namen wählt die Erweiterung zuerst zufällig eine der Kategorien der Gruppe und bildet dann den Namen mit der Kette dieser Kategorie (mit deren üblichen Längen). Ein Name klingt nach einem Volk und einer Sprache statt nach einer Mischung aus allen, und ein Aufruf liefert Namen aus mehreren. Die Listen der Länder, die nach Herkunft oder nach Buchstaben aufgeteilt sind, werden nach ihrer Größe gewählt (eine Liste mit 600 Namen wird häufiger gewählt als eine mit 10); in den Gruppen ganzer Sprachen und Länder (Turksprachig, Kaukasisch, Baltisch, Polynesisch, die afrikanischen Regionen, Indigene Völker Amerikas ...) hat jedes Mitglied dieselbe Chance. Die Quellen mancher Gruppen sind kurz und teilweise englische Übersetzungen (*Calf-Woman*), daher sind die Namen holprig.
Eine Gruppe ist eine Zeile in `name-groups.json` (die Mitglieder und wie sie gewählt werden), siehe die [README des Plugins](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md#groups).

Jede Kategorie hat eine Kette mit der Länge, die am besten zu ihr passte (kurze Listen bekommen kurze Ketten, die die Originale seltener wiederholen), und die Längen, die ihre Namen üblicherweise haben. Die Listen selbst sind nicht Teil von Marginalia: nur die Wahrscheinlichkeiten sind es, sodass die ursprünglichen Namen nicht aus der Erweiterung ausgelesen werden können. Einige der Quellen haben eigene Lizenzen, siehe die [README des Plugins](https://github.com/Enerccio/llm-vaadin-commons-extensions/blob/master/name-generator/README.md).

<a id="usage"></a>

## Verwendung

Lade die Erweiterung unter *Admin → Extensions*. Sie gilt ab der nächsten Generierung; Erweiterungen, die sie nutzen, finden sie, sobald sie geladen ist, auch wenn sie nach ihnen installiert oder entladen und wieder installiert wird – der Lore Generator muss nicht neu gestartet werden. Ohne sie und die anderen Suiten hat der Lore Generator keine Schaltfläche *Tools*.
