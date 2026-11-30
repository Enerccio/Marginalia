---
label: Chinesische Lokalisierung
order: 18
---

# Chinesische Lokalisierung

Fügt den Sprachen der Benutzeroberfläche vereinfachtes Chinesisch (中文（简体）) hinzu.

Chinesisch besteht aus zwei Erweiterungen: **chinese-localization** (die Sprache und die Texte der Anmeldung, der Benutzer, der Modelle,
der Einstellungen und der Verwaltung) und **chineselocalization** (der Rest von Marginalia und seine eingebauten Prompts).
Ein Administrator lädt beide.

<a id="using-it"></a>

## Verwendung

Nachdem ein Administrator die Erweiterungen geladen hat ([Erweiterungen verwalten](../administration/extensions.md)), steht *中文（简体）*
in der Auswahl **Language** unten im Arbeitsbereich (auf einem [Smartphone](../phone.md) im Menü), neben
Englisch und Japanisch. Wählen Sie den Eintrag, und die Seite wird auf Chinesisch neu geladen; die Wahl wird in Ihrem Konto gespeichert, gilt also auf
jedem Gerät, auf dem Sie sich anmelden. Jeder Benutzer wählt seine eigene Sprache.

![Der Story-Editor auf Chinesisch](../../images/plugin-chineselocalization.png)

Die Oberfläche ist übersetzt: Menüs, Schaltflächen, Meldungen, die Beschreibungen der Vorlagenvariablen und Makros. Ein Text, für den es noch
keine chinesische Übersetzung gibt, wird auf Englisch angezeigt.

Die zweite Erweiterung fügt außerdem der **Prompt language** in den Einstellungen Chinesisch hinzu (*Settings → Templates*, siehe
[Prompt-Sprache](../account.md#prompt-language)): Die eingebauten Prompts der Anwendung und der Plugins werden dann
auf Chinesisch gesendet. Das ist eine eigene Wahl, unabhängig von der Sprache der Oberfläche. Ihre Bücher, Lorebooks und die
Prompts, die Sie selbst geschrieben haben, werden nicht verändert.

<a id="removing-it"></a>

## Entfernen

Wird chinese-localization entladen, verschwindet die Sprache der Oberfläche; wird chineselocalization entladen, verschwinden die
chinesischen Prompts und die eigenen Texte von Marginalia werden auf Englisch angezeigt. Benutzer, die Chinesisch gewählt hatten, sehen und
senden Englisch, bis sie eine andere Sprache wählen; ihre Wahl bleibt erhalten und gilt wieder, sobald die Erweiterung geladen wird.

<a id="for-developers"></a>

## Für Entwickler

Die Erweiterungen sind das Beispiel dafür, wie man eine Sprache hinzufügt: siehe
[Beispiel-Plugin → Chinesische Lokalisierung](../../developer/plugins/example.md#walkthrough-chinese-localization).
