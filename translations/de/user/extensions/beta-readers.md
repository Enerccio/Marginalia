---
label: Betaleser
order: 22
---

# Betaleser

Erfundene Leser und ein Chat mit ihnen über dein Buch. Du beschreibst eine **Persona** (einen Namen, ein Icon und ein paar Zeilen dazu, wie die Person liest und was ihr wichtig ist), und das Modell spielt sie: Es reagiert auf die Teile deiner Geschichte so, wie dieser Leser es täte, allein oder in einer Gruppe, die miteinander diskutiert. Nichts von dem, was die Leser sagen, ist Teil des Buchs.

![Ein Gruppenchat mit zwei Personas](../../images/plugin-betareaders-chat.png)

<a id="the-beta-readers-tab"></a>

## Der Tab „Betaleser“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Betaleser**, neben *Gliederung*. Er enthält einen Tab für jeden offenen Chat des Buchs. Mit **+** startest du einen Chat, und das Menü (⋮) daneben enthält:

| Eintrag | |
|---|---|
| Neuer Chat | Dasselbe wie **+**. |
| Chat umbenennen | Ändert den Titel des Chats. |
| Chat schließen | Schließt den Tab; der Chat bleibt erhalten und befindet sich unter *Geschlossene Chats*. |
| Chat-Einstellungen | Ändert die [Optionen des Chats](#the-options-of-a-chat). |
| Chat löschen | Löscht den Chat samt Verlauf, nach einer Bestätigung. |
| Personas dieses Buchs | Die Personas, die nur zu diesem Buch gehören, siehe [unten](#personas). |
| Geschlossene Chats | Öffnet einen geschlossenen Chat wieder. |

Die Chats werden mit dem Buch gespeichert und sind daher in dessen Backups enthalten.

![Der Tab vor dem ersten Chat](../../images/plugin-betareaders-tab.png)

![Das Menü der Chats](../../images/plugin-betareaders-menu.png)

## Personas

Eine Persona hat einen **Namen**, eine **Beschreibung** (was das Modell spielt: wie die Persona liest, was sie mag und was sie ärgert) und ein optionales **Icon**, ein auf kleine Größe verkleinertes Bild. Ohne Icon ist die Persona ein Kreis mit den ersten Buchstaben des Namens.

Die Personas deines Kontos bilden die **Persona-Bibliothek** unter *Settings → Extension Settings → Beta Readers*, die mit sechs Lesern beginnt: Athena, Vesper, Ember, Quill, Nox und Sable. **Personas bearbeiten** öffnet die Bibliothek in einem Fenster, in dem du Personas hinzufügen, bearbeiten, kopieren, löschen und umsortieren, ihre Icons hochladen und fehlende Starter-Personas mit **Die Starter-Personas hinzufügen** ergänzen kannst. Die Änderungen werden mit **Speichern** übernommen, und **Abbrechen** verwirft sie.

![Die Persona-Bibliothek](../../images/plugin-betareaders-library.png)

Ein Buch kann eigene Personas haben: *Personas dieses Buchs* im Menü der Chats öffnet dasselbe Fenster mit den Personas, die nur dieses Buch anbietet. Sie sind mit *(this book)* gekennzeichnet, wenn du sie für einen Chat auswählst.

![Die Personas eines Buchs](../../images/plugin-betareaders-book-personas.png)

**Mit dem Modell schreiben** im Fenster einer Persona nimmt dir das Schreiben ab: Beschreibe die Persona in wenigen Worten (*ein Leser, den nur interessiert, wer es getan hat und warum*), klicke auf die Schaltfläche, und das Modell füllt **Name** und **Beschreibung** im Stil der Bibliothek aus. Das sind nur Felder: Ändere sie oder lass das Modell erneut schreiben, und klicke auf **Speichern**, wenn sie passen. Das Modell, das schreibt, ist das der Chats (bei den Personas eines Buchs das des Buchs, bei der Bibliothek das in den Einstellungen des Plugins, sonst dein Standardmodell); die Namen, die bereits in der Liste stehen, werden ihm mitgeteilt, damit es keinen davon wählt.

![Eine vom Modell geschriebene Persona](../../images/plugin-betareaders-write-persona.png)

Ein Chat behält eine **Kopie** seiner Personas, sodass eine Änderung in der Bibliothek einen bereits begonnenen Chat nicht verändert; die Kopie wird geändert, wenn du es verlangst (siehe [die Gruppe](#a-group)).

<a id="starting-a-chat"></a>

## Einen Chat starten

**+** öffnet das Fenster für einen neuen Chat.

![Das Fenster für einen neuen Chat](../../images/plugin-betareaders-new-chat.png)

| Feld | |
|---|---|
| Kind | **Eine Persona** oder **Eine Gruppe**. Das lässt sich später nicht mehr ändern. |
| Title | Leer: die Namen der Personas. |
| Persona(s) | Eine Persona für einen Chat mit einer; bei einer Gruppe mindestens eine (eine Gruppe kann mit einer Persona beginnen, und weitere kommen später dazu). |

Der eingeklappte Bereich **Geschichte, Medium, Modell und Format** enthält die [Optionen eines Chats](#the-options-of-a-chat). Jede davon kann leer bleiben, und dann wird sie übernommen.

Ein Chat mit **einer Persona** ist ein Gespräch zwischen dir und dieser Persona. Eine **Gruppe** ist ein Gespräch aller anwesenden Personas mit dir und untereinander: Eine Antwort kann mehrere von ihnen nacheinander zu Wort kommen lassen, und sie dürfen sich widersprechen, einander necken und auf den Punkten der anderen aufbauen. Eine Nachricht in der Antwort kann auch eine Erzählung sein (*Erzähler*): eine kurze Beschreibung dessen, was die Persona tut.
<a id="talking"></a>

## Sich unterhalten

Schreibe in das Feld unten und drücke auf **Senden**; die Antwort erscheint, während sie geschrieben wird, und **Stopp** (die Schaltfläche heißt *Stopp*, solange das Modell
antwortet) bricht sie ab. Eine Antwort ist ein Zug des Modells: das Denken des Modells, wenn es welches sendet (ein geschlossener Bereich **Reasoning**;
ein Modell, das nicht denkt, zeigt keinen) und die Nachrichten der Personas, jeweils mit dem, was sie tun und sagen.

<a id="sending-a-scene"></a>

### Eine Szene senden

**Als Szene senden** (neben *Senden*) sendet den Text als Szene statt als etwas, das du sagst: ein Szenenwechsel (*Das Licht geht aus, und die Bar
verstummt.*) oder die Beschreibung dessen, was du tust (*Ich lege das Manuskript auf den Tisch und warte.*). Im Verlauf erscheint sie als Karte **Szene**,
und die Personas reagieren darauf, sobald sie geschieht, wie auf eine Nachricht. Nutze die Szene des Chats (siehe [unten](#the-scene)) für den Ausgangspunkt
des Gesprächs und diese Schaltfläche für das, was danach passiert. Eine Szenennachricht lässt sich wie deine Nachrichten bearbeiten und löschen; sie sendet keine Abschnitte der
Geschichte (das Kästchen *Die letzten Abschnitte einbeziehen* gehört zu *Senden*).

![Eine Szene im Verlauf eines Chats und die Antwort darauf](../../images/plugin-betareaders-scene.png)

Den Personas der Gruppe wird nur am Ende deiner letzten Nachricht mitgeteilt, wer anwesend ist (nichts davon wird gespeichert). Wenn du eine
Persona hinzufügst oder entfernst, ändert sich daher nie der frühere Verlauf.

<a id="sending-the-story"></a>

### Die Geschichte senden

Der Chat behält keine Kopie der Geschichte. Er merkt sich, welche Abschnitte du den Personas **gegeben** hast, und für jede Anfrage wird die Geschichte, die sie lesen,
neu aus der Geschichte in ihrem aktuellen Stand aufgebaut: die Abschnitte, die ihnen gegeben wurden, wobei die Zusammenfassungen an die Stelle der ältesten treten, soweit sie
in den Kontext des Modells passen. Die Abschnitte stehen vor der Nachricht, die sie gegeben hat, sodass ein Abschnitt nur einmal in der Anfrage vorkommt und der Anfang der
Anfrage derselbe Text bleibt, wenn du weitere Abschnitte gibst: Ein Modellserver, der den Anfang des Prompts zwischenspeichert, liest nur das Neue. Ein bearbeiteter
Abschnitt wird in seiner bearbeiteten Fassung gelesen, und ein gelöschter Abschnitt wird nicht mehr gelesen, was die Anfrage ab der Nachricht verändert, die ihn gegeben hat. Eine später
erstellte Zusammenfassung ersetzt die Abschnitte, die sie beschreibt, ab der nächsten Nachricht.

**Die letzten Abschnitte einbeziehen** gibt den Personas mehr von der Geschichte: Es fügt die Abschnitte hinzu, die sie noch nicht bekommen haben (siehe
[unten](#how-much-of-the-story-the-personas-read)). Lass es ausgeschaltet, um nur zu plaudern und ihnen die Geschichte später zu geben. Die Beschriftung des Kästchens nennt, wie
viele Abschnitte es hinzufügen würde (*Die Geschichte einbeziehen (5 Abschnitte)*, *Die letzten Abschnitte einbeziehen (2 neue)*, *keine neuen*). Es folgt der Geschichte von selbst: Wenn du einen Abschnitt hinzufügst, bearbeitest oder löschst
oder den Zweig wechselst, ändert sich die Zahl, und das Kästchen ist angehakt, wenn es etwas Neues gibt. Eine Nachricht von dir gibt an, welche Abschnitte sie gegeben hat (*Abschnitte 1-5 gesendet*).

**Letzter Abschnitt** und **Erster Abschnitt** neben dem Kästchen bestimmen, [wie viel von der Geschichte die Personas lesen](#how-much-of-the-story-the-personas-read); ändere sie dort, während du
weiterliest.

Unter dem Kästchen stehen, was die Personas gelesen haben (*Die Personas haben gelesen: Abschnitte 1-5*) und die Größe des Kontexts (*Kontext: 2.266 von 30.720
Tokens*): was die nächste Nachricht senden würde, also der Verlauf, das, was du getippt hast, und, wenn **Die letzten Abschnitte einbeziehen** angehakt ist, die Abschnitte, die es hinzufügen würde. Die Angabe ändert sich, wenn du das Kästchen anhakst oder beim Tippen kurz innehältst. Die Abschnitte bekommen mindestens die Hälfte des Kontexts; wenn der Verlauf neben ihnen nicht hineinpasst, werden die ältesten Nachrichten (mit den Abschnitten, die sie gegeben haben) aus der Anfrage ausgelassen, nicht gelöscht, und ein Hinweis nennt, wie viele.

<a id="changing-the-conversation"></a>

### Die Unterhaltung ändern

| Schaltfläche | |
|---|---|
| Stift (deine Nachricht) | Bearbeitet deine Nachricht; die Abschnitte, die sie gegeben hat, bleiben gegeben. |
| Papierkorb | Löscht deine Nachricht oder eine Nachricht einer Antwort (der Rest des Zugs bleibt, und das Modell sieht den Zug ohne sie). |
| Regenerate | Verwirft die letzte Antwort und fragt erneut. |

Wenn eine Antwort fehlgeschlagen ist oder es keine gibt, weist das Panel darauf hin und bietet **Erneut fragen** an.

![Die Aktionen einer Nachricht](../../images/plugin-betareaders-actions.png)

<a id="a-group"></a>

### Eine Gruppe

*Personas (n)* über der Unterhaltung listet auf, wer anwesend ist. In einer Gruppe kannst du:

- **Eine Persona hinzuholen**, aus der Bibliothek oder dem Buch, mit einer optionalen Notiz, die der Gruppe sagt, warum sie gekommen ist („Mara hat das ganze
  Buch gelesen“). Im Verlauf erscheint eine Zeile (*Mara joined the conversation.*), damit das Modell weiß, wann.
- Eine Persona **wegschicken** (die Pfeil-Schaltfläche in ihrer Zeile), wieder mit einer Notiz. Sie bleibt in der Liste, ausgegraut und mit *(left)* markiert. Die letzte
  Persona kann nicht gehen.
- **Aus der Bibliothek aktualisieren**: übernimmt die aktuelle Beschreibung und das aktuelle Symbol der Persona aus der Bibliothek (oder dem Buch) in den Chat.

![Eine Persona, die der Gruppe beigetreten ist](../../images/plugin-betareaders-joined.png)

![Eine Persona hinzuholen](../../images/plugin-betareaders-bring-in.png)
<a id="the-options-of-a-chat"></a>

## Die Optionen eines Chats

Das Fenster eines neuen Chats und **Chat-Einstellungen** haben dieselben Optionen; jede kann leer bleiben, dann erbt der Chat sie.

| Option | |
|---|---|
| Your name | Wie die Personas dich nennen; deine Nachrichten zeigen ihn anstelle von *Du*. Leer: ohne Namen. |
| Scene | Wo und wie das Gespräch stattfindet, in ein paar Sätzen: *eine verregnete Bar nach Feierabend*, *ein Videoanruf nach dem Buchclub*. Ohne Szene ist der Chat ein Online-Chat, siehe [unten](#the-scene). Wenn du sie in einem laufenden Chat änderst, ändert sich der System-Prompt ab der nächsten Anfrage, und im Verlauf bleibt keine Zeile zurück; nutze [eine Szenennachricht](#sending-a-scene) für das, was ab jetzt geschieht. |
| Medium | Wofür der Text steht: ein Buch, ein Film, eine Fernsehserie, ein Manga oder Comic, ein Hörspiel, ein Theaterstück, ein Spiel oder eine Visual Novel. Die Personas reagieren so, wie es das Publikum dieses Mediums tun würde. Wenn du es in einem laufenden Chat änderst, bleibt eine Zeile im Verlauf zurück (*Ab jetzt wird der Text gelesen als: ...*). |
| Model | Die KI, die antwortet. |
| Protocol | Das [Protokoll](../protocols.md), das dafür verwendet wird. |
| Reply format | Wie das Modell zum Schreiben aufgefordert wird: **Automatisch** (JSON in einem Schema, wenn das Modell eines befolgen kann, sonst freier Text), **JSON** (immer in einem Schema), **JSON ohne Schema** oder **Freier Text**. Siehe [das Reasoning](#the-reasoning). |
| Die Personas lesen bis Abschnitt | Die [Spoiler-Grenze](#how-much-of-the-story-the-personas-read). Nur im Fenster eines neuen Chats; bei einem bestehenden Chat findest du sie unter dem Textfeld. |
| Beginnen ab Abschnitt | Der Abschnitt, mit dem die Geschichte beginnt, die die Personas bekommen. Wie oben. |
| Die Zusammenfassungen der Geschichte verwenden | Siehe unten. |
| Most messages in a turn | Die höchste Anzahl an Nachrichten, die die Personas als Antwort auf eine Nachricht von dir schreiben (1 bis 50). Leer: deine Einstellung unter *Einstellungen → Einstellungen der Erweiterung → Betaleser*. Eine Antwort, die mehr enthält, wird abgeschnitten, und dem Modell wird die Grenze mitgeteilt. |

![Die Einstellungen eines Chats](../../images/plugin-betareaders-chat-settings.png)

<a id="the-reasoning"></a>

### Das Reasoning

Das **Reasoning** über einer Antwort ist das Denken des Modells, so wie der Server es sendet (genauso wie bei den anderen Generatoren von Marginalia); ein Modell, das nicht denkt, hat keines, und es wird nichts angezeigt. Das Plugin verlangt vom Modell kein eigenes Reasoning: Ein paar Sätze, die unter einem Schema geschrieben werden, wären eher ein Plan als Denken und würden einem Modell, das denkt, nur im Weg stehen. Das Denken, das zwischen `<think>`-Tags in den Text geschrieben wird, wird ebenfalls als Reasoning angezeigt.

**JSON ohne Schema** (in den *Chat-Einstellungen*) verlangt dasselbe JSON nur im Prompt, ohne ein Antwortformat; nutze es mit einem Server, der ein Schema nicht zusammen mit dem Denken des Modells verarbeiten kann.

<a id="the-text-as-it-is-written"></a>

### Der Text, während er entsteht

Die Antwort wird angezeigt, während das Modell sie schreibt, Nachricht für Nachricht und Wort für Wort: Die Nachricht, die gerade geschrieben wird, erscheint, sobald bekannt ist, wer spricht, und wächst dann. Ein Teil, der eine Handlung ist, erscheint, sobald sein Typ geschrieben ist, damit eine Geste nie zuerst wie Rede aussieht.

Das Gespräch folgt der Antwort nach unten, während sie wächst. Scrolle nach oben, um etwas Früheres zu lesen, und es bleibt dort, wo du bist; scrolle wieder ans Ende, und es folgt wieder. Wenn du eine Nachricht sendest, springt die Ansicht immer ans Ende.

<a id="the-scene"></a>

### Die Szene

Die Szene ist ein Text, der bei jedem Chat in den System-Prompt kommt, nach dem Prompt, damit die Personas wissen, wo sie sind und wie sie miteinander reden. Sie ist eine [geerbte Einstellung](../books/prompts.md#inherited-settings): die des Chats selbst, sonst die des Buchs, sonst die des nächstgelegenen Ordners, sonst die unter *Einstellungen → Einstellungen der Erweiterung → Betaleser*, sonst die eingebaute: **ein Online-Chat**, in dem alle kurze Nachrichten schreiben, von wo auch immer sie gerade sind. Ein eigener Prompt, der `{{scene}}` enthält, bestimmt, wo die Szene steht; ohne diesen Platzhalter wird die Szene nach dem Prompt angefügt.

<a id="how-much-of-the-story-the-personas-read"></a>

### Wie viel von der Geschichte die Personas lesen

Die Abschnitte sind ab 1 nummeriert, wie im Tab *Gliederung* der Geschichte.

- **Die Personas lesen bis Abschnitt** (das Feld **Letzter Abschnitt** unter dem Textfeld) ist die Spoiler-Grenze: Die Personas bekommen nie einen Abschnitt danach, und die Zusammenfassungen werden nur aus der Geschichte bis dorthin gesammelt. Erhöhe sie, wenn die Geschichte weitergeht, und die nächste Nachricht bietet die zurückgehaltenen Abschnitte als neue an. Senke sie, und die Personas lesen die späteren Abschnitte sofort nicht mehr.
- **Beginnen ab Abschnitt** (**Erster Abschnitt**) lässt die früheren Abschnitte weg, auch als Zusammenfassungen. Nutze es, damit die Personas nur ein Kapitel lesen.
- **Die Zusammenfassungen der Geschichte verwenden** (standardmäßig eingeschaltet) lässt die Geschichte mit den Zusammenfassungen beginnen und danach mit den Abschnitten nach der neuesten davon, was eine lange Geschichte klein hält. Zusammenfassungen gelten nur, wenn die Geschichte an ihrem Anfang beginnt.

Ein erster Abschnitt nach dem letzten wird abgelehnt.

Wenn du diese Werte unter dem Textfeld änderst (sie werden gespeichert, sobald du aufhörst zu tippen oder auf eine Schritt-Schaltfläche klickst), ändert sich die Geschichte, die die Personas lesen, ab der nächsten Nachricht; nichts wird erneut gesendet, denn die Geschichte wird für jede Nachricht neu zusammengestellt.

![Ein Chat, der nur die Abschnitte 2 bis 3 liest](../../images/plugin-betareaders-spoiler.png)

Das Lorebook wird nicht an die Personas gesendet: Sie wissen nur, was die Geschichte ihnen erzählt.

<a id="settings"></a>

## Einstellungen

*Einstellungen → Einstellungen der Erweiterung → Betaleser* ist der Ort für deine Standardwerte:

![Die Einstellungen des Plugins](../../images/plugin-betareaders-settings.png)

| Einstellung | |
|---|---|
| Medium | Das Medium der Chats. |
| Model of the chats | Die KI. Leer: das Modell des Buchs. |
| Protocol of the chats | Leer: das Protokoll des Buchs. |
| Prompt of a chat with one persona | Der System-Prompt eines Einzelchats. Leer: der eingebaute Prompt. |
| Prompt of a group chat | Der System-Prompt eines Gruppenchats. Leer: der eingebaute Prompt. |
| Scene | Siehe [oben](#the-scene). Leer: ein Online-Chat. |
| Most messages in a turn | Die höchste Anzahl an Nachrichten, die die Personas als Antwort auf eine Nachricht von dir schreiben, für jeden Chat, der keine eigene Grenze festlegt (1 bis 50). Leer: automatisch, 3 für einen Chat mit einer Persona und etwa zwei für jede Persona einer Gruppe (höchstens 8). Eine knappe Grenze hält die Antworten kurz; erhöhe sie, wenn die Personas mitten im Gespräch abgeschnitten werden. |
| Persona library | **Personas bearbeiten**, siehe [oben](#personas). |
| Mediums | **Medien bearbeiten**: Jedes Medium hat einen Namen und den Prompt, der den Personas sagt, wie sie darauf reagieren sollen. **Die eingebauten Medien wiederherstellen** fügt die fehlenden wieder hinzu. |

`{{medium}}` wird in einem Prompt durch den Text des Mediums ersetzt und `{{scene}}` durch die Szene. Die Einstellungen werden mit der Schaltfläche **Speichern** auf der Seite *Einstellungen* gespeichert.

Die Szene, das Medium, das Modell, das Protokoll und die beiden Prompts sind ebenfalls [geerbte Einstellungen](../books/prompts.md#inherited-settings): Der Tab *Prompts* eines Buchs und die Einstellungen eines [Ordners](../books/folders.md) haben sie im Bereich **Einstellungen der Erweiterung**. Ein Buch verwendet seinen eigenen Wert, sonst den des nächstgelegenen Ordners, sonst den aus den *Einstellungen*, sonst den eingebauten; das Modell und das Protokoll des Buchs sind der letzte Ausweg. Ein Chat überschreibt das Medium, das Modell und das Protokoll für sich in seinen [Optionen](#the-options-of-a-chat).

<a id="on-a-phone"></a>

## Auf dem Smartphone

Funktioniert. Der Tab **Betaleser** befindet sich in der Gliederungsleiste der Geschichte, und die Chats sind dieselben wie am Desktop; der Platz für das Gespräch ist klein, daher ist das Querformat einfacher. Siehe [Marginalia auf dem Smartphone verwenden](../phone.md#extensions).

<a id="storage"></a>

## Speicherung

Die Personas und die Chats eines Buchs werden in den Attributen des Buchs gespeichert (also mit seinen Backups), die Personas deines Kontos und die Einstellungen in deinen Benutzereinstellungen. Das Modell wird mit den üblichen Grenzen der KI angefragt, und die Tokens werden als vom Buch verbraucht gezählt.
