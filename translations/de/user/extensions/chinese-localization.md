---
label: Chinesische Lokalisierung
order: 18
---

# Chinesische Lokalisierung

Fügt Vereinfachtes Chinesisch (中文（简体）) zu den Sprachen der Benutzeroberfläche hinzu.

Chinesisch besteht aus zwei Erweiterungen: **chinese-localization** (die Sprache und die Texte von Anmeldung, Benutzern, Modellen,
Einstellungen und Administration) und **chineselocalization** (der Rest von Marginalia und seine eingebauten Prompts).
Ein Administrator lädt beide.

<a id="using-it"></a>

## Verwendung

Nachdem ein Administrator die Erweiterungen geladen hat ([Erweiterungen verwalten](../administration/extensions.md)), erscheint *中文（简体）*
im Auswahlfeld **Sprache** am unteren Rand des Arbeitsbereichs (auf einem [Smartphone](../phone.md) im Menü), neben
Englisch und Japanisch. Wähle die Sprache aus, und die Seite wird auf Chinesisch neu geladen; die Auswahl wird in deinem Konto gespeichert und gilt daher auf
jedem Gerät, auf dem du dich anmeldest. Jeder Benutzer wählt seine eigene Sprache.

![Der Story-Editor auf Chinesisch](../../images/plugin-chineselocalization.png)

Die Oberfläche wird übersetzt: Menüs, Schaltflächen, Meldungen, die Beschreibungen von Vorlagenvariablen und Makros. Ein Text, für den es
noch keine chinesische Übersetzung gibt, wird auf Englisch angezeigt.

Die zweite Erweiterung fügt außerdem Chinesisch zur **Sprache der Prompts** in den Einstellungen hinzu (*Settings → Templates*, siehe
[Sprache der Prompts](../account.md#prompt-language)): Die eingebauten Prompts der Anwendung und der Plugins werden dann
auf Chinesisch gesendet. Das ist eine eigene Einstellung, unabhängig von der Sprache der Oberfläche. Deine Bücher, Lorebooks und die
Prompts, die du selbst geschrieben hast, werden nicht verändert.

<a id="removing-it"></a>

## Entfernen

Wenn du chinese-localization entlädst, entfällt die Sprache der Oberfläche; wenn du chineselocalization entlädst, entfallen die
chinesischen Prompts, und die eigenen Texte von Marginalia werden auf Englisch angezeigt. Benutzer, die Chinesisch gewählt hatten, sehen und
senden Englisch, bis sie eine andere Sprache wählen; ihre Auswahl bleibt erhalten und gilt wieder, sobald die Erweiterung geladen wird.

<a id="for-developers"></a>

## Für Entwickler

Die Erweiterungen dienen als Beispiel dafür, wie man eine Sprache hinzufügt: siehe
[Beispiel-Plugin → Chinesische Lokalisierung](../../developer/plugins/example.md#walkthrough-chinese-localization).
