---
label: Ortsanbieter
order: 5
---

# Ortsanbieter

Gibt dem Modell echte Orte der Erde zum Nachschlagen, statt sie erfinden zu lassen: Städte, Länder, Meere und Buchten, Flüsse, Seen,
Inseln, Berge, Wüsten, Häfen und Flughäfen, mit ihren Koordinaten und den Ländern, in denen sie liegen. Die Erweiterung kann auch sagen, was
sich in der Umgebung eines Ortes befindet und wie weit zwei Orte voneinander entfernt sind, damit eine Geschichte auf der realen Landkarte ihre Entfernungen und Nachbarn richtig bekommt.

Die Erweiterung hat keine eigene Oberfläche und nichts zu konfigurieren. Der [Lore Generator](lore-generator.md#tools) und die
[Arc Outline](arc-outline.md) bieten sie dem Modell als Suite *Place provider* ihrer Schaltfläche **Tools** an
([Tools für das Modell](tools.md)), ein- oder ausgeschaltet; außerdem gibt es sie als Befehle für [Agenten](../agents.md) und für die Kommandozeile.

<a id="what-it-knows"></a>

## Was sie kennt

Die Daten stammen von [Natural Earth](https://www.naturalearthdata.com/) (gemeinfrei), einer Karte der **bedeutenden** Orte: rund
18 000, darunter 4 900 Städte, 250 Länder, 4 500 Provinzen und Bundesstaaten, 1 100 Flüsse, 500 Seen, 400 Inseln, 350 Berge und
Gebirge, 1 000 Häfen und 900 Flughäfen. Es ist kein Ortsverzeichnis: Ein kleiner Bach oder ein Dorf ist nicht enthalten. Natural Earth zeichnet
außerdem die meisten Meeresarme als Buchten. Fragst du also nach den Meeresarmen Kanadas, erhältst du die vier, die es kennt (Hamilton Inlet, Bathurst Inlet, Minto Inlet und
Richard Collinson Inlet), nicht die Hunderte an der Küste von British Columbia.

<a id="commands"></a>

## Befehle

Alle lesen nur.

| Befehl | Was er tut |
|---|---|
| `/list-place-types` | Listet die Ortstypen auf (`city`, `capital`, `bay`, `inlet`, `river`, `mountain range`, `island`...) mit ihrer jeweiligen Anzahl. |
| `/search-places query [type [country [limit]]]` | Sucht nach Name, Typ und Land, der beste Treffer zuerst. `*` als Suchbegriff ist ein beliebiger Name: `/search-places * inlets Canada` listet die Meeresarme Kanadas auf. |
| `/places-near place radius_km [type [limit]]` | Die Orte im Umkreis eines Ortes oder Punktes, die nächsten zuerst, mit der Entfernung in Kilometern und der Richtung. |
| `/distance-between from to` | Die Entfernung in Luftlinie über die Erde (nicht auf der Straße) in Kilometern und Meilen, mit der Richtung. |

Ein *Ort* ist ein Name (`Ottawa`; `Paris, France`, wenn mehrere Orte den Namen tragen, wobei das Komma und das Land oder die Provinz einen davon auswählen) oder
Koordinaten (`45.42, -75.69`). Ein *Typ* kann im Plural oder so geschrieben werden, wie man ihn sagt: `inlets`, `mountains`, `towns`, `states`. Ein
*Land* ist ein Name oder ein Code: `Canada`, `Czechia`, `CA`, `CAN`. Namen werden ohne Beachtung von Groß- und Kleinschreibung und Akzenten verglichen. Höchstens 100 Orte
werden zurückgegeben (25 ohne Angabe eines Limits), und die Antwort nennt, wie viele insgesamt passen.

Eine Suche nach einem Typ findet auch Orte eines ähnlichen Gewässertyps, die das Wort im Namen tragen: `inlet` findet Hamilton Inlet,
das Natural Earth als Bucht führt.

<a id="using-it-from-an-agent"></a>

## Verwendung durch einen Agenten

Ein Agent, dem die Befehle erlaubt sind (sie gehören zur Auswahl *Alle nicht destruktiven* und zur Rolle *Auditor*), kann sie als
Funktionen aufrufen. Sie sind für einen Prompt wie „Lass das erste Kapitel in einem Fischerdorf an einem Fjord in Norwegen spielen, zwei Tage Seereise von
der Hauptstadt entfernt" gedacht: Der Agent sucht `fjords of Norway`, wählt einen Treffer aus und fragt die Entfernung nach Oslo ab.

<a id="usage"></a>

## Verwendung

Lade die Erweiterung unter *Admin → Extensions*. Aktiviere im Lore Generator und in der Arc Outline unter **Tools** die Option *Diese Suite verwenden* des Place
provider; ihr Hinweis sagt dem Modell, einen echten Ort nachzuschlagen, statt zu raten, wo er liegt oder wie weit er entfernt ist.
