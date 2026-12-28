---
label: Hörbuch
order: 27
---

# Hörbuch

Verwandelt ein Buch Teil für Teil mit einem Text-to-Speech-Server in ein Hörbuch: eine Stimme für den Erzähler und eine für jede Figur, die zusammen mit den Teilen des Buches gespeichert und im Reader abgespielt werden. Du kannst die Erweiterung einfach laufen lassen (das Modell kennzeichnet, wer spricht und wie, der Sprachserver liest vor) und so einen groben Entwurf erhalten, oder du arbeitest die Teile im **Hörbuch-Studio** einzeln durch, siehst dir genau an, was an den Sprachserver gesendet wird, änderst es von Hand und exportierst das Ergebnis als mp3-Dateien mit Kapitelmarken.

Die Erweiterung erzeugt die Sprache nicht selbst: Sie spricht mit einem **Chatterbox-TTS-Server**, den du selbst betreibst (siehe [Den Sprachserver einrichten](audiobook-server.md)). Der Text des Buches wird nie verändert und nur an die Server gesendet, die du angegeben hast; das Audio wird in deiner eigenen Installation gespeichert, als Ressourcen, die mit den Teilen verknüpft sind.

<a id="what-you-need"></a>

## Was du brauchst

- Einen Sprachserver und, falls er sich die Grafikkarte mit deinem Sprachmodell teilt, die Anfragen, die Platz schaffen und ihn wieder anhalten ([Den Sprachserver einrichten](audiobook-server.md)).
- Stimmen: einen kurzen **Referenzclip** (12 bis 30 Sekunden mit einer einzelnen Person, ohne Musik) für jede Stimme, die du klonen möchtest, oder eine der Stimmdateien, die der Server mitbringt. Ein Erzähler braucht eine ruhige, gleichmäßige Vorlesestimme.
- Für ein Buch mit mehreren Stimmen ein Sprachmodell, das den Text kennzeichnen kann. Standardmäßig ist das das Modell des Buches.
- **ffmpeg** ist optional. Ohne es funktioniert alles mit mp3. Ist es auf dem Server vorhanden (im Docker-Image ist es enthalten, und auf einem Desktop wird es im `PATH` oder in den üblichen Ordnern wie `/opt/homebrew/bin` gefunden; die Variable `MARGINALIA_FFMPEG` gibt den Ort an, wenn es woanders liegt), bietet der Export zusätzlich das Format **m4b** an, und ein Administrator kann das Audio als wav speichern.

<a id="the-settings"></a>

## Die Einstellungen

*Settings → Extension Settings → Audiobook Settings* ist das Panel deines Kontos; speichere die Seite *Einstellungen* nach einer Änderung.

![Das Panel mit einem Backend und den Sprechern](../../images/plugin-audiobook-settings.png)

### Backends

Ein Backend ist ein Sprachserver mit dem Modell, mit dem er spricht. Mit **+** fügst du eines hinzu. **Duplicate** kopiert das ausgewählte Backend (Adresse, Schlüssel, GPU-Sperre, Stimme, Standardwerte und die Anfragen vor und nach einem Stapel) unter einem neuen Namen: der schnelle Weg zu einem Backend mit einem anderen Modell auf demselben Rechner, zum Beispiel Higgs neben Chatterbox, bei dem du dann das Modell, die Adresse und die Start- und Stopp-Anfragen änderst.

| Einstellung | Was sie bewirkt |
|---|---|
| Name | Der Name, der im Dialog „Convert“ angezeigt wird. |
| Address | Die Basisadresse des Sprachservers oder dessen, was an ihn weiterleitet, zum Beispiel `http://localhost:8004`. |
| API-Schlüssel | Wird als Bearer-Token gesendet, wenn der Server (oder dein Proxy) einen verlangt. Er wird verschlüsselt gespeichert und nicht erneut angezeigt; gib einen neuen ein, um ihn zu ersetzen, oder wähle **Den Schlüssel entfernen**. |
| Speech model | **Chatterbox Turbo** (Englisch, mit Klang-Tags wie `[sigh]`, am schnellsten und der Standard), **Chatterbox** (Englisch, mit einer *exaggeration*, einer Übertreibung des Vortrags), **Chatterbox Multilingual** (23 Sprachen), **DramaBox in ComfyUI** (Englisch, starke Emotionen; siehe [unten](#dramabox-acted-emotions)) oder **Higgs Audio v3 in ComfyUI** (viele Sprachen, spricht die Stimmung einer Zeile mit und Geräusche wie Weinen, Keuchen oder ein Stöhnen; siehe [unten](#higgs-audio-v3-emotions-and-sounds)). Die [GPU-Sperre](../administration/gpus.md) des Backends (oder die Anfragen vor einem Stapel) muss dieses Modell geladen lassen. Ein Buch, das ein anderes Modell braucht, nutzt ein anderes Backend. |
| GPU lock | Die [GPU-Sperre](../administration/gpus.md) der GPU, auf der der Server läuft, wenn er sie sich mit dem Sprachmodell oder anderen Servern teilt (auch mit dem [Image Generator](image-generator.md)): Jeder Stapel und jedes Hörbeispiel kommt auf der GPU der Reihe nach dran, und die Sperre lädt zuerst den Sprachserver. Wird nur angezeigt, wenn der Administrator GPU-Sperren eingerichtet hat. |
| The server is on this machine or on my network | Erlaubt Adressen des lokalen Netzwerks. Lass die Option für einen Server in der Cloud ausgeschaltet: Dann kann er nicht dazu gebracht werden, deinen eigenen Rechner aufzurufen. |
| Timeout of a request | Wie lange auf ein Stück Sprache gewartet wird. |
| Restart the server after (pieces) | Für einen Sprachserver, der Speicher verliert und in einem langen Stapel vom System beendet wird: Nach dieser Anzahl von Stücken werden mitten im Stapel die Anfragen nach dem Stapel und dann die Anfragen vor dem Stapel erneut ausgeführt (anhalten, starten, laden), und die Arbeit geht mit einem frischen Server weiter. 0 (der Standard) tut das nie. Ein Server, der abstürzt, wird unabhängig davon wieder gestartet, siehe [Fehlerbehebung](audiobook-server.md#troubleshooting). |
| Key of the requests around a batch | Der Schlüssel, den die Anfragen vor und nach einem Stapel als `Authorization: Bearer` mitsenden. Er wird verschlüsselt gespeichert und nicht erneut angezeigt (**Den Schlüssel entfernen** löscht ihn), sodass er nicht in die Header jeder Anfrage geschrieben werden muss, wo er lesbar wäre. Leer: Es wird der *API-Schlüssel* von oben verwendet, was du willst, wenn ein einzelner Proxy wie LiteLLM alles bedient. Eine Anfrage mit einem eigenen `Authorization`-Header behält diesen. |
| Narrator voice | Der Erzähler eines Buches ohne Besetzung. Eine Stimmdatei des Servers wird als `predefined:Henry.wav` geschrieben. |
| Precision | Nur Higgs: die Genauigkeit, in der das Modell rechnet. **fp32** (der Standard) ist die sichere Wahl: Auf einer AMD-Karte machte **bf16** aus Stücken Kauderwelsch, Geräusche und falsche Stimmen. bf16 braucht etwa halb so viel Grafikspeicher (etwa 8 GB statt 16) und ist schneller, wo es funktioniert. |
| Send the text of the clip to Higgs | Nur Higgs, experimentell: Der [Text des Clips](#voices-and-clips) wird mitgeschickt. Lass die Option ausgeschaltet: In Tests hat sie die Stimme verändert. |
| Check the length of the pieces | Standardmäßig eingeschaltet. Ein Stück, das weit länger ist als sein Text (4 s plus 0,6 s pro Wort: Das Modell hat weitergesprochen oder statt der Worte ein Geräusch erzeugt), wird mit dem nächsten Seed neu erzeugt, bis zu **Wiederholungen**-mal; der erste Durchgang mit passender Länge wird behalten, sonst der kürzeste. |
| Check the words with speech recognition | Standardmäßig ausgeschaltet, für DramaBox eingeschaltet; benötigt die [Spracherkennung](#speech-recognition). Nach jedem Stapel wird jedes Stück transkribiert und mit seinem Text verglichen. Ein Stück, das um mehr als **Max. word errors (%)** seiner Wörter abweicht, wird mit dem nächsten Seed neu erzeugt und erneut geprüft, bis zu **Wiederholungen** Runden; der Durchgang mit den wenigsten falschen Wörtern wird behalten. Die Konvertierung meldet, wie viele Stücke neu erzeugt wurden und wie viele noch abweichen. |
| Defaults of a segment | Temperatur, CFG-Gewicht, Tempo und Chunk-Größe, mit denen ein Stück beginnt (das Studio kann sie für ein einzelnes Stück ändern). Higgs verwendet nur die Temperatur, DramaBox keine davon. |
| Before a batch, After a batch | Anfragen, die um jeden Stapel von Teilen (und jedes Hörbeispiel) herum gemacht werden, innerhalb der GPU-Sperre. Die Grafikkarte freizugeben und den Sprachserver zu starten ist die Aufgabe der GPU-Sperre; siehe [Eine GPU für das Modell und die Sprache](audiobook-server.md#one-gpu-for-the-model-and-the-speech). Leer bewirkt nichts. |

**Verbindung testen** macht dasselbe wie ein Stapel: Es nimmt die GPU-Sperre (ein angehaltener Sprachserver wird also gestartet), führt die Anfragen vor einem Stapel aus, fragt den Server, ob er erreichbar ist und ein Modell geladen hat, und führt die Anfragen nach dem Stapel aus. Ohne Sperre oder Anfragen fragt es nur nach.

Ein Buch mit Stücken in einer anderen Schrift (Japanisch in einem englischen Buch) sendet diese mit ihrer Sprache an das Multilingual-Modell, wenn du ein Backend dafür hast; sie bleiben beim Modell des Buches, wenn du keines hast (DramaBox spricht nur Englisch und liest sie schlecht). Ein Higgs-Buch behält sie: Higgs liest sie selbst, in derselben Stimme.
<a id="higgs-audio-v3-emotions-and-sounds"></a>

### Higgs Audio v3: Emotionen und Geräusche

Mit einem Backend **Higgs Audio v3 in ComfyUI** sind die Labels des Sprachmodells zu hören. Die Adresse des Backends ist dein ComfyUI
(mit den Nodes der TTS Audio Suite, siehe [Den Sprachserver einrichten](audiobook-server.md#higgs-audio-v3-in-comfyui)).

- Der **Vortrag** einer Rede wird gesprochen: traurig, wütend, fröhlich, amüsiert, angespannt, ängstlich, überrascht, zärtlich, sarkastisch, flehend, verzweifelt,
  angewidert, erregt, geflüstert oder geschrien. Ein starker Vortrag (Intensität 0,8 und mehr) ist ausdrucksvoller, ein schwacher (unter 0,2) wird schlicht gelesen.
  Der Erzähler liest schlicht.
- Das Sprachmodell darf mehr **Geräusche** in die Rede setzen als bei Chatterbox Turbo: Lachen, Kichern, Glucksen, Seufzen, Keuchen, Husten, Räuspern,
  Schniefen, Niesen, Stöhnen, Weinen, Schluchzen, Schreien, Hecheln, Wimmern, Summen und Zischen zur Ruhe (Pst).
- Das Programm liest außerdem die **Erzählung rund um jede Rede** (Englisch) und gibt der Rede das Geräusch, das dort genannt wird, wenn das Modell keines gesetzt hat:
  *"You look funny," she giggled.* bekommt ein Kichern, *She burst out laughing. "Careful!"* ein Lachen, *a soft moan escaped her lips. "Yes..."* ein Stöhnen,
  *panting* oder *out of breath* Hecheln, *cried quietly* oder *burst into tears* Weinen. Es lässt aus, was nur wie ein Geräusch aussieht: *"Stop!" she cried.*
  (ein Ausruf), *moaned about the weather*, *the wind moaned*, *the floorboards groaned*, *stifled a giggle*, *didn't laugh* sowie ein Geräusch, das die Erzählung
  einer anderen benannten Figur zuschreibt. *"You look funny," he mocked her.* bekommt einen sarkastischen oder amüsierten Vortrag und kein Geräusch. Die Erzählung selbst wird so gelesen, wie sie geschrieben ist.
- **Der Erzähler wird immer schlicht gelesen**: keine Geräusche und keine Stimmung, auch bei einer Rede, die das Modell dem Erzähler überlassen hat.
- Higgs braucht keinen Clip pro Stimmung: Ein Clip einer Stimme genügt. Es kopiert die Aufnahme des Clips, deshalb kommt es auf einen sauberen Clip mehr an als bei Chatterbox
  ([Ein guter Clip](#a-good-clip)).
- Jedes Stück wird von ComfyUI erzeugt und danach wird dessen Speicher geleert (einige Sekunden pro Stück); das verhindert bei manchen Grafikkarten Abstürze.
- Higgs spricht oft nach dem letzten Wort eines Stücks weiter (ein Atemzug, der Beginn eines weiteren Geräuschs), und der Clip endet mitten darin, was als
  kurzes „Wusch“ vor der Pause zu hören ist. Mit **ffmpeg** schneidet die Erweiterung diesen Ausläufer ab und blendet jedes Stück aus; ohne ffmpeg bleiben die Stücke so, wie Higgs sie erzeugt hat.
- Das Modell Higgs Audio v3 steht unter einer **Lizenz für Forschung und nicht kommerzielle Nutzung**: Für ein Hörbuch, das du verkaufst, brauchst du eine Lizenz von Boson AI.

<a id="dramabox-acted-emotions"></a>

### DramaBox: gespielte Emotionen

**DramaBox in ComfyUI** spielt eine Zeile stärker als die anderen Modelle: ein Schrei, ein Schluchzen in der Stimme, ein zitterndes Flüstern. Es spricht **nur Englisch**, und
seine Adresse ist dein ComfyUI mit den Nodes der TTS Audio Suite, wie bei Higgs (siehe [Den Sprachserver einrichten](audiobook-server.md#dramabox-in-comfyui)).

- DramaBox wird in Worten gesagt, wie es sprechen soll. Die Erweiterung schreibt vor jedes Stück eine kurze Regieanweisung und setzt den Text in Anführungszeichen:
  `A woman says angrily, "Get out."` Gesprochen wird nur, was in den Anführungszeichen steht. Die Anweisung richtet sich nach Sprecher, Vortrag und Intensität (unter 0,2: nur
  *says*); du siehst sie im gesprochenen Text des Stücks im Studio und kannst dort eine eigene schreiben, die dann so bleibt, wie du sie geschrieben hast.
- *A man*, *A woman* oder *A person* stammt aus dem **Geschlecht** des [Schauspielers](#actors), der zu hören ist, oder aus dem, was die Kennzeichnung über einen unbenannten Sprecher sagt. Lege es
  bei deinen Schauspielern fest. Der Erzähler wird immer gleichmäßig gelesen.
- Es gibt **keine Geräusche**: Ein Geräusch-Tag wie ein Lachen wird weggelassen.
- Es braucht Stimmen, die aus einem **Clip** erzeugt wurden, von dem es die ersten 10 Sekunden verwendet, oder eine Stimme der Suite.
- Manchmal sagt es etwas, das nicht im Text steht, meist vor dem ersten Wort. **Wörter per Spracherkennung prüfen** ist deshalb bei einem DramaBox-Backend eingeschaltet
  und erzeugt ein solches Stück neu; richte die [Spracherkennung](#speech-recognition) ein, ohne sie wird nichts geprüft.
- Seine Clips beginnen und enden mit Stille, einem Rauschen oder Atemzügen. Mit **ffmpeg** schneidet die Erweiterung sie ab; ohne ffmpeg bleiben sie.
- Eine lange Rede wird in mehreren kürzeren Stücken mit derselben Anweisung erzeugt und zusammengefügt.
- **Lizenz:** die LTX-2 Community License. Ein Unternehmen mit einem Jahresumsatz von 10 Millionen US-Dollar oder mehr braucht eine kostenpflichtige Lizenz, was du veröffentlichst, muss
  angeben, dass es maschinell erzeugt wurde, und du darfst keine Person ohne ihre Zustimmung nachahmen. Lies die Lizenz, bevor du ein damit erstelltes Hörbuch veröffentlichst.

<a id="dramabox-for-the-emotional-lines-only"></a>

#### DramaBox nur für die emotionalen Zeilen

Ein Buch kann zwei Engines nutzen. Wenn du ein DramaBox-Backend hast und ein anderes Backend verwendet wird, wähle das DramaBox-Backend unter **Backend für emotionale Rede** in
*Verwendetes Backend*. DramaBox spricht dann eine Zeile, wenn all dies zutrifft; alles andere liest das verwendete Backend:

- eine Figur spricht sie, nicht der Erzähler;
- sie hat einen anderen Vortrag als neutral oder ruhig, mit einer Intensität von 0,4 oder mehr, der Teil muss also gekennzeichnet sein;
- sie ist in lateinischer Schrift und enthält kein Geräusch;
- die Stimme des Sprechers ist ein Clip.

Verwende es nicht für ein Buch in einer anderen Sprache als Englisch. Eine Konvertierung erzeugt zuerst alle Stücke der einen Engine und dann die der anderen, sodass die Grafikkarte das Modell
einmal pro Stapel wechselt und nicht bei jeder Zeile. Teile, die bereits annotiert sind, behalten ihre Engines, bis du sie erneut annotierst.

<a id="speech-recognition"></a>

### Spracherkennung

Die **Spracherkennung** schreibt auf, was ein Stück Rede sagt. Sie prüft die Stücke eines Stapels (wenn bei einem Backend **Wörter per Spracherkennung prüfen** eingeschaltet ist) und erkennt den [Text eines Stimm-Clips](#voices-and-clips). Wähle, wo sie läuft:

| Einstellung | Was sie bewirkt |
|---|---|
| Spracherkennung | **ComfyUI (Granite ASR)**: das Granite-Sprachmodell der TTS Audio Suite in deinem ComfyUI (die Adresse ist die von ComfyUI). **OpenAI-kompatibel (whisper)**: jeder Server mit `/v1/audio/transcriptions`, etwa ein whisper-Server (faster-whisper, speaches) oder die OpenAI API. |
| Address, Api key | Die Adresse von ComfyUI oder die Basis der API (mit oder ohne `/v1`); der Schlüssel wird verschlüsselt gespeichert. Leere Adresse: keine Spracherkennung. |
| GPU lock | Die [GPU-Sperre](../administration/gpus.md), die die Erkennung belegt. Gib ihr auf einer einzelnen Karte mit fp32-Higgs eine eigene Sperre, deren Schritte ComfyUI neu starten: ComfyUI hält das Sprachmodell im Speicher des Servers, und das Laden der Erkennung daneben hat dem Server den Speicher ausgehen lassen. |
| Model of the recognition | Leer: `granite-speech-4.1-2b` für ComfyUI, `whisper-1` für den OpenAI-kompatiblen Server. |
| Timeout, The server is on this machine or on my network | Wie bei einem Backend. |

**Verbindung testen** prüft, ob ComfyUI die Nodes hat oder ob der Server antwortet. Die Stücke eines Stapels werden nach dem Stapel geprüft, wenn der Sprachserver
zurückgegeben wird, sodass die Erkennung und das Sprachmodell die Karte nie gleichzeitig brauchen.
<a id="cleanup-of-clips"></a>

### Bereinigung der Clips

**Bereinigung der Clips** bereinigt einen Referenz-Clip auf einem ComfyUI mit der [TTS Audio Suite](audiobook-server.md#higgs-audio-v3-in-comfyui) (derselben, die auch für Higgs funktioniert). Das Ergebnis ist eine neue **Version** des Clips in [Stimmen und Clips](#voices-and-clips); der Clip selbst bleibt erhalten.

| Einstellung | Was sie bewirkt |
|---|---|
| Address, Api key | Die Adresse von ComfyUI; der Schlüssel wird verschlüsselt gespeichert. Leere Adresse: keine Bereinigung. |
| GPU lock | Die [GPU lock](../administration/gpus.md), die die Bereinigung belegt. Gib ihr eine eigene Sperre, nicht die der Sprachausgabe oder der Spracherkennung, deren Schritte ComfyUI neu starten, damit die Bereinigungsmodelle nie neben dem Sprachmodell geladen werden. |
| Timeout, The server is on this machine or on my network | Wie bei einem Backend (das Timeout gilt für eine Bereinigung, standardmäßig 10 Minuten: ComfyUI lädt ein Modell beim ersten Gebrauch herunter). |
| Cleanup | Die Bereinigungen (Voreinstellungen), aus denen du in Stimmen und Clips nach Namen wählen kannst. Jede ist eine Liste von Schritten, die nacheinander ausgeführt werden. **Standard-Bereinigungen** stellt die mitgelieferten wieder her. |

Ein Schritt ist einer der folgenden:

- **Trennmodell**: ein Modell der Suite, das das Audio in zwei Teile aufteilt, den *extrahierten* Teil und den *verbleibenden* Teil, und einen davon behält. Welcher
  Teil die Stimme enthält, hängt vom Modell ab: Ein Vocals-Modell (`MelBandRoformer`) extrahiert die Stimme, ein Denoise- oder De-Reverb-Modell extrahiert das Rauschen oder den
  Raum, also behalte den verbleibenden Teil. **Aggressiveness** (0 bis 20) legt fest, wie viel entfernt wird.
- **Voice Fixer**: stellt eine beschädigte Stimme wieder her (ein Telefon, eine alte Aufnahme). Er verändert den Klang der Stimme stärker als eine Trennung.
- **ffmpeg (hier)**: der Filter von **Mit ffmpeg bereinigen**, den die Anwendung zwischen den Schritten auf ComfyUI ausführt.
- **Lautheit normalisieren (hier)**: hebt (oder senkt) den Pegel des Clips auf die Lautheit, die du angibst (standardmäßig -18 LUFS, wie beim Hörbuch), mit
  ffmpeg in der Anwendung. Nur der Pegel ändert sich, die Spitzen bleiben unter der Übersteuerung. Setze ihn ans Ende, nach die Schritte, die etwas entfernen (sie
  machen die Stimme leiser). Eine Bereinigung nur aus diesem Schritt (und dem ffmpeg-Filter) verwendet weder ComfyUI noch dessen GPU lock.

Die mitgelieferten Bereinigungen: *Voice from music* (die Stimme aus einem Film oder einem Lied), *Remove noise*, *Remove echo* (der Raum und das Echo),
*Raise a quiet voice* (allein der Lautheitsschritt), *Restore the voice* und *Film or game clip* (die Stimme aus der Musik, dann der Raum, dann das Rauschen: Wenn zuerst das Rauschen entfernt wurde, trat der Raum
eines Filmclips deutlicher hervor). *Remove echo* braucht in manchen ComfyUI-Setups eine Korrektur, siehe [der Sprachserver](audiobook-server.md#higgs-audio-v3-in-comfyui). **Verbindung testen** prüft, ob ComfyUI die Nodes hat, und füllt die Modellliste mit denen deines
Servers. Die Modelle lädt ComfyUI beim ersten Gebrauch in einer Bereinigung herunter.

<a id="shared-speech-servers"></a>

### Geteilte Sprachserver

Bei einer Installation mit mehreren Benutzern kann der Administrator Sprachserver für alle bereitstellen, sodass eine GPU-Maschine einmal eingerichtet wird und niemand eine Adresse oder einen Schlüssel braucht. Der Administrator tut das im selben Panel (die letzten Abschnitte, nur für Administratoren sichtbar): **Geteilte Sprachserver** öffnet ein Fenster mit denselben Feldern wie ein eigenes Backend, dazu der Angabe, wer es nutzen darf: **alle Benutzer** oder die in der Liste ausgewählten Benutzer. Ein Schalter dort, **Benutzer dürfen eigene Sprachserver hinzufügen**, legt fest, ob die Backends darunter weiterhin erlaubt sind.

Das bekommst du:

- **Verwendetes Backend** oben im Panel listet die geteilten Server auf, die du nutzen darfst (mit *(shared)* markiert), und deine eigenen. Das Fenster *In Audio umwandeln* und das Studio verwenden den, den du auswählst; die Befehle verwenden ihn ebenfalls.
- Du siehst nur den Namen eines geteilten Servers, nie seine Adresse, Schlüssel oder Anfragen. Die Stapel aller Benutzer auf einer Serveradresse warten aufeinander, sodass zwei Benutzer dieselbe GPU nicht doppelt starten können.
- Wenn der Administrator dir einen Server entzieht, wird ein Auftrag, der ihn noch nennt, abgelehnt; wähle einen anderen.
- Wenn der Administrator deine eigenen Server abschaltet, weist das Panel darauf hin. Die von dir hinzugefügten bleiben erhalten und werden wieder verwendet, wenn der Schalter wieder eingeschaltet wird.
- Die *Erzählerstimme* eines geteilten Servers sollte eine Stimmdatei des Servers sein (`predefined:Henry.wav`): Ein Referenz-Clip ist eine Ressource eines einzelnen Benutzers und kann von den anderen nicht gelesen werden. Stimmen deiner Schauspieler funktionieren wie immer.

<a id="actors"></a>

### Schauspieler

Ein **Schauspieler** ist eine Stimme von dir: ein Referenz-Clip (eine deiner Audio-[Ressourcen](../resources.md) oder ein hier neu hochgeladener) oder eine
Stimmdatei des Servers, mit eigenen Stimmen für eine **Stimmung** (ein Flüstern, ein Schrei) oder eine **Sprache** (ein Clip, der
Japanisch spricht). Die Sprache hat Vorrang vor der Stimmung, und wenn es dafür keine Stimme gibt, liest die Stimme des Schauspielers. Deine Schauspieler werden in
deinem Konto gespeichert; jedes Buch kann seinem Erzähler und seinen Figuren einen Schauspieler geben.

Ein Schauspieler kann einen **Untertitel** haben, eine kurze eigene Notiz: die Figur, die er spielt, ein Buch, *tief und alt*, jedes Stichwort, das dir hilft, den
richtigen auszuwählen. Die Auswahlfelder für Schauspieler (die Einstellungen, die Besetzung) zeigen ihn unter dem Namen, und *Stimmen und Clips* unter dem Namen in
der Liste der Schauspieler. In der Besetzung kannst du in ein Schauspielerfeld tippen, um einen Schauspieler anhand eines Teils seines Namens oder seines Untertitels zu finden.

**Geschlecht** gibt an, ob die Stimme die eines Mannes oder einer Frau ist. [DramaBox](#dramabox-acted-emotions) erhält es mit jeder Zeile; die anderen Modelle brauchen es nicht.

**Vorschau** neben einer Stimme (im Schauspieler, in den Einstellungen und in der Besetzung) lässt ein paar Sätze mit ihr sprechen (bei einer Sprache ein kurzer Satz in der Sprache der Stimme) und spielt sie ab; wenn die GPU etwas anderes hält, lädt die GPU lock zuerst den Sprachserver. Der Pfeil daneben bietet weitere Beispiele an: **mit Geräuschen** (ein Seufzen, ein Lachen, ein Keuchen) für die Modelle, die sie sprechen (Chatterbox Turbo, Higgs Audio v3), und für Higgs und DramaBox jede **Stimmung** der Kennzeichnung (traurig, geflüstert, sarkastisch ...). Wenn die Stimme ein Clip ist, spielt die Schaltfläche mit der Audiodatei den
**Referenz-Clip** selbst so ab, wie er gespeichert ist, sofort (kein Sprachserver, keine GPU). Die Schauspieler sind nach Namen sortiert.

Jedes Beispiel belegt die GPU nur für sich. Die GPU bleibt nach einem Beispiel mit dem Sprachserver geladen, sodass die nächsten Beispiele sofort kommen, bis eine Anfrage des Sprachmodells (oder eines anderen Servers) die GPU braucht.

![Ein Schauspieler mit einer Stimme für eine Stimmung](../../images/plugin-audiobook-actor.png)
<a id="voices-and-clips"></a>

### Stimmen und Clips

**Stimmen und Clips** (neben den Sprechern) ist ein Fenster für deine Sprecher und die Clips, aus denen ihre Stimmen geklont werden. Es hat drei Tabs, die zunächst nebeneinander liegen: **Sprecher**, **Clips** und **Clip**. Ziehe einen Tab, um ihn neben, unter oder zusammen mit einem anderen anzuordnen; das Fenster öffnet sich beim nächsten Mal wieder so, wie du es verlassen hast.

- **Sprecher**: jeder mit seiner Stimme, der Anzahl seiner weiteren Stimmen (Stimmungen, Sprachen) und der schlechtesten Qualität seiner Clips; einen Sprecher hinzufügen, bearbeiten oder löschen.
  Das Fadenkreuz bei einem Sprecher, dessen Stimme ein Clip ist, wählt diesen Clip in **Clips** aus und öffnet dabei die darüberliegenden Ordner.
- **Clips**: deine Clips in **Ordnern** (zum Beispiel einer pro Figur), darunter die aus einem Clip erzeugten **Versionen**, jeweils mit Länge, **Qualität** und dem Ort, an dem sie verwendet werden (Sprecher, mit Stimmung oder Sprache, und die Erzähler deiner Backends). **Clip hinzufügen** lädt einen Clip hoch.
  Die Ordner sind anfangs geschlossen; was du öffnest, bleibt offen, solange das Fenster geöffnet ist, auch nach einer Änderung an einem Clip.
  - Hake Clips an (Ordner haben kein Kästchen), um mehrere auf einmal zu bearbeiten. **Zusammenführen** erstellt aus den angehakten Clips einen neuen Clip, bei dem sie ohne Pause in der Reihenfolge der Liste hintereinander liegen: eine längere Referenz aus kurzen Aufnahmen einer Stimme. Er wird nach ihnen benannt, kommt in ihren Ordner, wenn sie sich einen teilen, und erhält ihre Texte, wenn jeder einen hat; die angehakten Clips bleiben bestehen. Wav-Clips im selben Format werden unverändert aneinandergefügt; mp3-Clips oder Wavs in unterschiedlichen Formaten erfordern ffmpeg. **Angehakte löschen** löscht die angehakten Clips nach einer Rückfrage; ein Clip, der noch verwendet wird, bleibt erhalten, und die Meldung nennt ihn.
- **Clip**: der ausgewählte Clip.
  - **Name** und **Ordner**: Benenne den Clip um (die Datei behält ihren Namen) und lege ihn in einen Ordner, einen neuen durch Eingabe seines Namens. Eine Version bleibt im Ordner des Clips, aus dem sie erzeugt wurde, und gibt an, woraus und wie sie erzeugt wurde.
  - Seine **Wellenform**: Klicke, um die Abspielposition dorthin zu setzen und **Abspielen** zu drücken, oder ziehe darüber, um einen Bereich auszuwählen (die Felder **Von** und **Bis** folgen auf die Hundertstelsekunde genau, und die Auswahl folgt ihnen). Die Lupe zoomt in die Auswahl, um eine Kante präzise zu setzen, die andere zeigt wieder den ganzen Clip. **Auswahl abspielen** spielt den Bereich ab, **Um den Schnitt herum abspielen** spielt jeweils anderthalb Sekunden auf beiden Seiten ab, ohne den Bereich: so klingt der Clip, wenn der Bereich herausgeschnitten ist.
  - Du kannst ihn **Herunterladen** (benannt nach dem Clip und seiner Version), nachlesen, was an ihm nicht stimmt, ihn **Ersetzen...** oder **Löschen** (nur wenn ihn nichts verwendet; seine Versionen rücken zu dem Clip auf, aus dem er erzeugt wurde).
  - **Mit ffmpeg bereinigen** erzeugt eine Version mit weniger gleichmäßigem Rauschen und Brummen. Musik, Effekte oder andere Stimmen entfernt es nicht.
  - **Mit KI säubern** erzeugt eine Version mit der gewählten [Bereinigung](#cleanup-of-clips) auf ComfyUI. Das läuft im Hintergrund: Du kannst weiterarbeiten, und eine Meldung sagt dir, wann die Version fertig ist.
  - **Schneiden** erzeugt eine Version, die nur den ausgewählten Bereich des Clips enthält (**Diesen Teil behalten**) oder ihn nicht enthält (**Diesen Teil herausschneiden**), für ein Geräusch, das keine Bereinigung entfernt: ein Tier, ein Husten, eine Tür. Die Übergänge werden ausgeblendet, damit sie nicht knacken. Ein Wav-Clip wird ohne ffmpeg geschnitten, ein mp3 braucht es.
  - **Diese Version verwenden** setzt eine Version überall dort ein, wo der Clip, aus dem sie erzeugt wurde, verwendet wird. Die Abschnitte werden mit der neuen Stimme neu erzeugt, und der alte Clip bleibt bestehen, bis du ihn löschst.
  - **Stimme ausprobieren**: Gib einen Text ein und klicke auf **Sprechen**: Das verwendete Backend spricht ihn mit diesem Clip genau so, wie er getippt ist (ohne Auszeichnung, ohne hinzugefügte Geräusche), mit dem **Seed**, den du angibst (leer: 42, der Wert der Umwandlungen), und spielt ihn ab. Das ⓘ listet die Tags auf, die das Modell des Backends liest, in seiner eigenen Syntax (`[cough]` für Chatterbox Turbo, `<|sfx:cough|>` oder `<|emotion:sadness|>` für Higgs); ein Klick fügt eines in den Text ein. Es belegt die GPU-Sperre des Backends und erscheint wie eine Umwandlung in den Jobs. Auch die Bereinigung und die Erkennung eines Clips sind Jobs.
  - **Text des Clips**: die im Clip gesprochenen Worte. Tippe sie ein, oder drücke **Erkennen**, damit die [Spracherkennung](#speech-recognition) sie aufschreibt, korrigiere sie und klicke auf **Speichern**. Der Sprecher-Dialog zeigt dasselbe Feld für den Clip der Stimme des Sprechers. Eine Version und eine Ersetzung übernehmen den Text. Higgs bekommt ihn nur, wenn das Backend ihn sendet (standardmäßig aus).
- **Ersetzen...** setzt einen anderen Clip, einen von deinen oder einen, den du hochlädst, überall dort ein, wo der Clip verwendet wird.

Auswahlfelder für eine Stimme (der Sprecher, der Erzähler eines Backends) zeigen einen Clip als *Ordner / Clip › Version*.

<a id="a-good-clip"></a>

#### Ein guter Clip

Ein Stimmmodell kopiert die **Aufnahme**, nicht nur die Stimme: der Raum, ein Rauschen, die Musik unter einer Filmszene kehren in jeder Zeile wieder, oft als leises „Wusch“ unter den Worten, das kein Filter des Ergebnisses entfernt. Also:

- Verwende eine saubere Aufnahme eines einzelnen Sprechers mit echten Pausen (die Probe eines Synchronsprechers, eine zu Hause in einem ruhigen Raum aufgenommene Lesung), 12 bis 30 Sekunden lang. Ein aus einem Film oder einer Serie geschnittener Clip ist der schlechteste Fall.
- Die Qualitätsstufen werden am Clip gemessen: **Sauber** (die Pausen liegen mindestens 45 dB unter der Sprache), **Brauchbar** (35 bis 45 dB oder länger als 30 s, was Chatterbox abschneidet), **Mangelhaft** (Hintergrundgeräusche, unter 35 dB; verzerrt; kürzer als 8 s). Ein Clip, der nicht sauber ist, wird beim Hinzufügen gemeldet.
- Ein Trennmodell behält, was nach einer Stimme klingt: Der Ruf einer Eule oder der Gesang eines Vogels bleibt erhalten (im Test mit mehreren Modellen). Schneide ein solches Geräusch mit **Schneiden** heraus.
- Säubere einen Clip mit KI ([Bereinigung von Clips](#cleanup-of-clips)): Im Test hob die Bereinigung *Film or game clip* einen Clip mit Rauschen, Brummen und Echo von *Mangelhaft* auf *Sauber* (die Pausen lagen statt 38 nun 89 dB unter der Sprache). Höre dir die Version an, bevor du sie verwendest: Ein Trennmodell kann auch einen Atemzug oder das Ende eines leisen Wortes wegnehmen. Die ffmpeg-Bereinigung senkt nur ein gleichmäßiges Rauschen: Bei einem Filmclip gewann sie etwa 3 dB, und der Clip blieb *Mangelhaft*.
- Ohne ComfyUI säuberst du einen Clip von Hand: mit der Rauschunterdrückung von [Audacity](https://www.audacityteam.org/) mit einem Rauschprofil aus einer Pause des Clips oder mit einem Vocal Remover wie [Ultimate Vocal Remover](https://github.com/Anjok07/ultimatevocalremovergui) für einen Clip mit Musik.

<a id="converting-new-parts-by-itself"></a>

### Neue Abschnitte von selbst umwandeln

*Neue Abschnitte von selbst in Audio umwandeln* ist die Vorgabe für alle deine Bücher; siehe [Automatische Umwandlung](#automatic-conversion).
<a id="the-cast-and-the-pronunciation-of-a-book"></a>

## Die Besetzung und die Aussprache eines Buchs

Beides wird zusammen mit dem Buch gespeichert (es wandert in dessen Backup) und im Dialog **In Audio umwandeln** bearbeitet.

Die **Besetzung** legt fest, wer vorliest: ein Sprecher für den **Erzähler**, einer für **Andere Sprecher** (alle, die das Modell nennt und die in der Besetzung nicht vorkommen; leer: der Erzähler liest) und je einer für jede **Figur**. Eine Figur hat einen Namen und weitere Namen, unter denen der Text sie nennen kann (*Tom* für *Tomáš Novák*), durch Kommas getrennt. Eine Rede wird der Figur zugeordnet, wenn ihr Name, einer der weiteren Namen oder ein Wort des Namens, das keine andere Figur teilt, passt – unabhängig von Groß- und Kleinschreibung und von Akzenten. **Die Figuren des Buchs hinzufügen** füllt die Liste mit den Erzählperspektiven und den anwesenden Figuren der Teile.

![Die Besetzung eines Buchs](../../images/plugin-audiobook-cast.png)

**Unbenannte Sprecher** (die Wache, der Wirt, das Mädchen am Fenster) können jeweils eine eigene Stimme bekommen, und zwar aus einer oder zwei Aufnahmen. Gib der Besetzung Basis-Sprecher: **Andere Männer**, **Andere Frauen** und, wenn du magst, **Kinder** (leer: die Frauenstimme, angehoben). Die Kennzeichnung bestimmt dann auch Geschlecht und Alter jedes Sprechers, den die Besetzung nicht nennt, und jeder von ihnen spricht mit einer *Variation* des Basisclips seiner Art: etwas höher oder tiefer, andere Formanten, schneller oder langsamer, dunkler oder heller. Ein Junge im Teenageralter bekommt die Männerstimme, ein Mädchen im Teenageralter und ein Kind die Frauenstimme, ein alter Sprecher eine tiefere und langsamere. Die Variation ergibt sich aus dem Namen des Sprechers und dem Buch, sodass derselbe Sprecher in jedem Kapitel und bei jedem Durchlauf gleich klingt. Lässt du alle drei leer, liest wie bisher **Andere Sprecher** jeden unbenannten Sprecher.

Die bisher aufgetretenen Sprecher stehen unter den Basisstimmen, mit dem Geschlecht und dem Alter, die sie zuerst erhalten haben (ein späterer Teil ändert sie nicht). Du kannst Geschlecht oder Alter korrigieren, den Sprecher anhören, ihm **eine andere Variation** geben (der Würfel) oder ihn aus der Liste entfernen. Ein geänderter Sprecher wird bei der nächsten Umwandlung der Teile neu erzeugt.

Für eine Variation braucht der Server **ffmpeg** mit dem Filter *rubberband* (die Pakete für Debian und Ubuntu, die das Docker-Image installiert, sind normalerweise damit gebaut; `ffmpeg -filters | grep rubberband` zeigt, ob das bei deinem der Fall ist). Jede Variation wird einmal erzeugt, wenn sie zum ersten Mal gebraucht wird, und als verborgene Kopie ihres Clips aufbewahrt, sodass sie in deinen Backups mitwandert. Ohne ffmpeg weist die Besetzung darauf hin: Unbenannte Sprecher teilen sich die Basisstimme ihrer Art, und bereits erzeugte Variationen werden weiterhin verwendet. Eine Variation verändert nur einen Clip von dir; ein Sprecher, dessen Stimme eine Stimme des Sprachservers ist, wird unverändert verwendet.

Die **Aussprache** legt fest, wie der Text *für die Stimme* geschrieben wird; das Buch selbst wird nie verändert. Das **Wörterbuch** ersetzt ganze Wörter (Groß- und Kleinschreibung zählt) durch das, was dafür gesprochen wird: eine Umschrift für einen Namen oder ein selbst erfundenes Wort oder eine Lesung in Kana für Japanisch. Bei einem englischen Buch lesen die Regeln auch weitere Dinge laut vor: Zahlen, Ordnungszahlen, Jahreszahlen, Uhrzeiten, Geldbeträge und Abkürzungen als Wörter, eine Überschrift, die nur aus einer Zahl besteht, als *Chapter four. The Arch* (das Wort vor der Zahl bestimmst du), Markdown-Zeichen wie `*` werden weggelassen, und ein Szenenwechsel (`***`, `---`) wird nicht gelesen, sondern ergibt eine längere Pause. Schalte die Regeln für ein Buch in einer anderen Sprache aus; das Wörterbuch gilt weiterhin. **Einen Text ausprobieren** zeigt, als was ein Textstück gelesen wird. Ein Stück, dessen gesprochener Text sich ändert, wird neu erzeugt, die anderen bleiben erhalten.

![Die Aussprache eines Buchs](../../images/plugin-audiobook-pronunciation.png)
<a id="converting-a-book"></a>

## Ein Buch umwandeln

*Menü „Tools" des Story-Editors (die Zahnrad-Schaltfläche) → **In Audio umwandeln***.

![Der Dialog vor dem Start](../../images/plugin-audiobook-convert.png)

1. Wähle das **Backend** und klicke auf **Laden**: Die Teile der aktiven Verzweigung, die Text enthalten, werden aufgelistet (der erste hat die Nummer 1), jeweils mit ihrem Stand:
   *Nicht generiert*, *Etikettiert* (die Etiketten des Modells sind gespeichert, aber noch kein Audio), *Generiert* (mit einer Abspielschaltfläche und einem Download) oder
   *Generiert (der Text hat sich geändert)* (das Audio wurde aus einem älteren Text erzeugt und wird neu erstellt); *(endgültig)* steht bei einem Teil, den das Studio als endgültig markiert hat.
2. Lass **Die Teile mit einem Sprachmodell etikettieren** ausgeschaltet, wenn du die einfache Version möchtest: Der Erzähler liest jeden Absatz. Schalte die Option ein, damit
   das Modell entscheidet, wer jede wörtliche Rede spricht, wie (ruhig, flüsternd, schreiend ...) und wo ein Klang-Tag passt; die Besetzung liefert dann die
   Stimmen. Das Modell des Buches ist voreingestellt; wähle ein anderes, wenn du magst. Die Teile werden zuerst etikettiert und dann gesprochen. Ein Teil, der für seinen Text bereits Etiketten hat, wird
   auch bei ausgeschaltetem Kästchen mit ihnen gelesen (das Modell wird nicht gefragt). Wenn du also ein etikettiertes Buch ohne das Kästchen erneut laufen lässt, werden seine Dialoge nicht zu reiner Erzählung; mit **Etiketten entfernen** forderst du reine Erzählung oder neue Etiketten an.
3. Hake die Teile an (das Kästchen in der Kopfzeile wählt alle aus) und **plane**, was mit ihnen geschehen soll; die Spalte **Plan** zeigt es an, und noch wird nichts ausgeführt:
   **Generieren** (erstellt, was fehlt; ein aktueller Teil wird nicht noch einmal erstellt), **Neu generieren** (löscht das Audio, entfernt die Etiketten, generiert),
   **Audio löschen** (die einzelnen Stücke und das zusammengefügte Audio des Teils; die Etiketten bleiben), **Etiketten entfernen** (das Modell wird beim nächsten Erstellen des Teils erneut gefragt),
   **Den Plan leeren**. Die Schritte addieren sich bei einem Teil (Audio löschen und Etiketten entfernen ohne Generieren räumen nur auf); ein als endgültig markierter Teil wird aus jedem Plan ausgelassen.
4. **Starten** führt den Plan aus. Wenn dabei Audio oder Etiketten entfernt werden, wird vorher nachgefragt. Was generiert werden soll, kommt in deine Warteschlange, die weiterläuft, wenn du das Fenster schließt
   und wenn du die Seite verlässt; ein Teil, der in der Warteschlange wartet oder läuft, wird aus einem Plan ausgelassen. Der Status, die bisher erstellten Stücke und die Meldung des Auftrags werden in der Zeile des Teils angezeigt.
   Während das Modell einen Teil etikettiert, steht in dessen Zeile *Labelling pieces 17-32 of 120* (das Modell wird zu etwa 16 Stücken gleichzeitig gefragt); **klicke auf den Status** eines Teils, der etikettiert wurde, um für jede Anfrage die
   Überlegungen des Modells und seine Antwort mitzulesen, während sie eintreffen. Wenn die Etikettierung des Teils endet (auch wenn sie fehlschlägt oder gestoppt wird), wird alles beim Teil gespeichert, jeder Durchlauf nach den vorherigen;
   lies es mit **Reasoning** im Studio erneut oder lösche es dort. Neue Etiketten und neues Audio lassen es unberührt, und es ist zusammen mit dem Audio in den Backups und Exporten des Buches enthalten.

![Die Warteschlange: bisher erstellte Stücke und ein Download, wenn ein Teil fertig ist](../../images/plugin-audiobook-queue.png)

So wird ein Teil erstellt, damit du weißt, was dich erwartet:

- Der Text wird **vom Programm zerlegt**, nie vom Modell, und zwar in Erzählstücke und Stücke direkter Rede (zwischen geraden oder
  geschweiften doppelten Anführungszeichen oder japanischen Eckklammern; eine Überschrift ist Erzählung). Das Modell *etikettiert* nur die nummerierten Stücke. Ein Text
  mit Klang-Tags wird nur verwendet, wenn er das Stück mit hinzugefügten Tags ist und sonst nichts verändert wurde, sodass das Modell dein Buch nie verändern kann.
- **Wer ein Stück spricht, entscheidet bei wörtlicher Rede das Modell; die Erzählung gehört dem Erzähler.** Ein Brief, eine Notiz, eine Nachricht oder die Gedanken einer Figur haben keine Anführungszeichen, daher
  behandelt das Programm sie als Erzählung. Ein solches Stück wird nur dann von der Figur (der Stimme der Besetzung) gelesen, wenn es **kursiv beginnt** (`*...*` oder `_..._`) und das Modell die
  Figur aus dem Kontext benennt (eine Unterschrift, „die Handschrift war unverkennbar"). Erzählung in der dritten Person, auch wenn sie aus der Sicht einer Figur erzählt wird („She watched as
  Percy crossed the room"), gehört immer dem Erzähler: Das Programm ignoriert eine Figur, die das Modell einem Stück ohne Kursivschrift zuweist. Kursivschrift für Betonung, Geräusche oder fremdsprachige Wörter ist ebenfalls
  Erzählung. Die Worte sind immer deine.
- **Die Anweisung an das Modell ist eine Vorlage, die du ändern kannst.** *Settings → Einstellungen der Erweiterung → Audiobook Settings → Labelling prompt* ist dein Standard; ein Buch (Tab *Prompts* →
  *Einstellungen der Erweiterung* → *Hörbuch*) oder ein Ordner kann eine eigene haben. Leer bedeutet: die des übergeordneten Ordners, dann deine, dann die integrierte. Sie wird wie die anderen
  [Prompts](../books/prompts.md) geschrieben: Die Variablen sind `{{characters}}`, `{{deliveries}}`, `{{tags}}` und `{{wordsPerTag}}`, und das Hinweis-Popover enthält **Standardvorlage einfügen**. Eine geänderte
  Anweisung bewirkt, dass die Etiketten der Teile beim nächsten Erstellen erneut abgefragt werden.
- **Die Lautstärke der Teile wird angeglichen**, wenn das Programm ffmpeg installiert ist (dasselbe, das die `.m4b` erzeugt): Das zusammengefügte Audio jedes Teils wird auf eine einheitliche Lautstärke gebracht
  (EBU R128, linear, damit die Dynamik erhalten bleibt; **-18 LUFS**, sofern du es nicht in *Settings → Einstellungen der Erweiterung → Audiobook Settings* änderst, wo du es auch ausschalten kannst). Die einzelnen Stücke
  bleiben so, wie der Server sie erzeugt hat; nur der zusammengefügte Teil wird angeglichen, sodass die Lautstärke eines hörbuchs nicht von Teil zu Teil springt. **Zuvor erstellte Teile** bleiben unberührt, bis
  du sie erneut umwandelst: Dabei werden sie aus den gespeicherten Stücken neu zusammengefügt und angeglichen, ohne den Sprachserver zu bemühen (auch das Sprachmodell wird nicht entladen). Wenn du den
  Angleich ausschaltest, bleiben bereits angeglichene Teile unverändert. Schlägt ffmpeg bei einem Teil fehl, behält er sein Audio, wie es war, und das Ergebnis weist darauf hin.
- Alle Teile eines Klicks werden **in einem Stapel pro Sprachmodell** erstellt: Die Anfragen vor dem Stapel laufen einmal, dann werden alle Stücke
  gesprochen, dann laufen die Anfragen nach dem Stapel einmal. So muss die Grafikkarte nicht für jeden Teil die Modelle wechseln.
- Jedes Stück wird **anhand seines Inhalts aufbewahrt** (Text, Stimme, Modell, Sprache, Einstellungen, Seed). Ein Teil, der bereits aktuell ist, kostet
  nichts, ein geänderter Absatz ist das einzige Stück, das neu erstellt wird, und ein fehlgeschlagener Teil behält die bereits erstellten Stücke, wenn du auf
  **Wiederholen** klickst.
- Die Stücke werden mit Pausen zusammengefügt, die von ihrer Position abhängen (nach einer Überschrift, zwischen Absätzen, vor *sagte er*), und zwar zu einer mp3 pro
  Teil, die beim Teil aufbewahrt wird.
- Solange eine Generierung von dir läuft, wartet die Sprachausgabe, damit das Sprachmodell nicht darunter entladen wird.
- Ein Teil, den du im Studio als **endgültig** markiert hast, wird nicht angerührt, und der Dialog nennt, wie viele es waren.
- **Das gesamte Hörbuch** fügt jeden Teil mit aktuellem Audio zu einer mp3 mit je einer Kapitelmarke pro Teil zusammen und zeigt unter der Liste einen Download-Link an (die ausgelassenen Teile werden genannt). Dieselbe Datei ist das Exportformat *one mp3 with chapter marks*.
- **Alle stoppen** bricht die wartenden Teile ab und stoppt den laufenden sofort: Die Anfrage an das Sprachmodell (die Etikettierung) oder an den Sprachserver (das Stück, das gerade gesprochen wird) wird verworfen, nicht abgewartet. Ein Stapel, der vor seinem Beginn gestoppt wird, sendet die Anfragen davor nicht, sodass das Sprachmodell geladen bleibt. Ein Teil, dessen Stücke vor dem Stopp alle erstellt wurden, bekommt trotzdem sein Audio (es wird nur zusammengefügt); die anderen behalten die Stücke, die sie haben, und der nächste Durchlauf erstellt nur die fehlenden. **Herunterladen** liefert die mp3 eines fertigen Teils.
<a id="the-audiobook-studio"></a>

## Das Hörbuch-Studio

*Menü Tools → **Hörbuch-Studio*** (die Stimme des ausgewählten Stücks mit einer Vorschau findest du neben seinem Sprecher) ist der Ort, an dem das fertige Hörbuch entsteht, Abschnitt für Abschnitt: Du siehst das Skript, änderst es, hörst dir ein Stück an und erstellst den Abschnitt.

![Das Studio mit einer ausgewählten Rede](../../images/plugin-audiobook-studio.png)

- Während der Abschnitt kommentiert oder erstellt wird, zeigt ein Balken an, dass etwas läuft, und die Schaltflächen, die weitere Arbeit starten würden, warten.
- **Kommentieren / Annotieren** erstellt das Skript des Abschnitts (auf Wunsch mit dem Sprachmodell, sonst mit dem Erzähler) und zeigt die Stücke in einer Tabelle: Sprecher, Vortragsweise, Intensität, den gesprochenen Text und eine Markierung für ein Stück, das du geändert hast. Solange der Vorgang läuft, erscheint daneben eine Schaltfläche **Stopp / Stoppen**, die die Anfrage an das Sprachmodell beendet.
- **Reasoning** zeigt, was das Sprachmodell jedes Mal gesagt hat, als es den Abschnitt beschriftet hat (das Datum des Durchlaufs sowie die Stücke jeder Anfrage, sein Reasoning und seine Antwort), damit du sehen kannst, warum eine Zeile einem Sprecher zugeordnet wurde oder eine bestimmte Vortragsweise bekam. **Reasoning löschen** entfernt es dort; die Beschriftungen und das Audio bleiben erhalten.
- Wähle ein Stück aus, um seinen **Sprecher**, den **gesprochenen Text**, die **Vortragsweise**, die **Intensität** (die Übertreibung der Stimme, bei den Modellen, die eine haben; bei Higgs sind Vortragsweise und Intensität die Markierungen wie `<|emotion:sadness|>` am Anfang des gesprochenen Textes, bei DramaBox die Regieanweisung vor der wörtlichen Rede; sie folgen deinen Änderungen), die **Sprache**, den **Seed** und die **Pause danach** zu bearbeiten. **Anwenden** übernimmt die Änderung und **sperrt** das Stück: Eine neue Annotation lässt ein gesperrtes Stück unverändert.
  **Entsperren** gibt es an die Annotation zurück. *Die Anfrage, die der Sprachserver erhält* zeigt die genaue Anfrage.
- **Anhören** erstellt das Audio eines Stücks (nur dieses Stücks; der Sprachserver wird dafür gestartet); **Ein anderer Take** erstellt es mit einem neuen Seed noch einmal, und die **Takes** werden aufbewahrt, sodass du den auswählen kannst, der dir gefällt (*Diesen Take verwenden und anhören*). Eine gute Stimme ist oft eine Frage des Seeds.
- **Den Abschnitt aus diesem Skript erstellen** fügt die Stücke so zusammen, wie sie sind, ohne neue Annotation.
- Der **Status** des Abschnitts ist *Entwurf*, *geprüft* oder *endgültig*. Ein endgültiger Abschnitt wird nicht erneut annotiert oder umgewandelt, und der Export kann auf die endgültigen Abschnitte beschränkt werden.

<a id="exporting"></a>

## Exportieren

Das Hörbuch ist ein Format von *Geschichte exportieren* des Buches: **Hörbuch (eine mp3 je Kapitel, in einer ZIP-Datei)**, **Hörbuch (eine mp3 mit Kapitelmarken)** und, wenn ffmpeg installiert ist, **Hörbuch (eine m4b mit Kapiteln)**. Sie werden aus dem Audio der Abschnitte erstellt, die auf dem aktuellen Stand sind: Ein Abschnitt ohne Audio oder mit Audio, das älter ist als sein Text oder sein Skript im Studio, wird weggelassen, und das Fenster sagt dir, welcher. Die mp3-Dateien tragen ID3-Tags (den Titel des Buches, das Kapitel, die Titelnummer), und die einzelne Datei hat Kapitelmarken, die Player wie VLC und die meisten Hörbuch-Apps anzeigen; die ZIP-Datei enthält eine Playlist. Das Kontrollkästchen **Hörbuch: nur die als endgültig markierten Abschnitte** beschränkt den Export auf die Abschnitte, die du im Studio abgeschlossen hast.

Die **m4b** ist das Format, das Apple Books und die meisten Hörbuch-Apps auf dem Smartphone verlangen: AAC-Audio (64 kbit/s, genug für Sprache) in einem MP4-Container mit den Kapiteln, dem Titel, dem Autor und dem Genre. ffmpeg erstellt sie, daher wird das Format nur auf einem Server angeboten, auf dem ffmpeg vorhanden ist. Als mp3 gespeichertes Audio wird dafür ein zweites Mal kodiert; als wav gespeichertes Audio wird einmal kodiert.

<a id="how-the-audio-is-stored"></a>

### Wie das Audio gespeichert wird

Ein Administrator wählt das für die gesamte Installation unter *Settings → Extension Settings → Audiobook Settings* (der letzte Abschnitt, nur für Administratoren sichtbar):

- **mp3** (Standard): klein, ohne Decoder zusammengefügt, ffmpeg ist nicht nötig. Die m4b ist ein zweiter verlustbehafteter Schritt.
- **wav**: verlustfrei, etwa zehnmal so groß (eine Stunde Sprache sind etwa 170 MB), ffmpeg ist nötig. Die Stücke werden beim Sprachserver als wav angefragt und als wav zusammengefügt; der Browser spielt es direkt ab; die mp3- und ZIP-Exporte werden von ffmpeg kodiert (96 kbit/s), und die m4b wird einmal kodiert.

Die Wahl gilt für alles, was ab dann erstellt wird. Früher erstellte Abschnitte behalten ihr Audio und werden so verstanden, wie sie sind; ein Abschnitt aus beiden Arten (ein gesperrtes Stück des Studios von früher) wird als wav zusammengefügt, und ein Export von Abschnitten beider Arten funktioniert, braucht aber ffmpeg.

Ein Export des ganzen Buches wird aus den gespeicherten Dateien der Abschnitte in temporäre Dateien des Servers erstellt und von dort heruntergeladen, sodass seine Länge nicht vom Arbeitsspeicher der Anwendung begrenzt wird; der temporäre Ordner braucht aber Platz für etwa das Doppelte des Audios des Buches (bei wav etwa 350 MB pro Stunde), solange der Export erstellt wird.

![Der Export-Dialog mit den Hörbuchformaten](../../images/plugin-audiobook-export.png)

<a id="automatic-conversion"></a>

## Automatische Umwandlung

Ein Buch kann das Audio eines neuen Abschnitts selbstständig erstellen, sobald der Abschnitt endgültig ist: nach der automatischen Annotation, dem Redraft und den Übersetzungen, falls das Buch sie hat, als letzter Schritt von [dem, was auf den Abschnitt folgt](../books/story-editor.md#what-follows-a-generated-part) (im Panel der Läufe, bis das Audio erstellt ist; sein **Stopp / Stoppen** nimmt den Abschnitt aus der Warteschlange). Sie ist standardmäßig **aus**. Du stellst sie im Tab *Prompts* des Buches unter den Erweiterungseinstellungen ein, für einen Ordner mit Büchern oder für alle deine Bücher in den Hörbuch-Einstellungen; die nächstliegende Einstellung gilt:

- **Nein**,
- **Ja: Der Erzähler liest den Abschnitt**,
- **Yes: labelled by the model of the book, the cast gives the voices**; ein Buch ohne Modell bekommt die schlichte Erzählung, und du wirst darüber informiert.

![Die Einstellung in einem Buch](../../images/plugin-audiobook-auto.png)

Der Abschnitt kommt in deine Warteschlange, mit der Besetzung und der Aussprache des Buches. Eine Meldung sagt dir, dass er eingereiht ist, und eine weitere, dass sein Audio fertig ist oder fehlgeschlagen ist; sie erscheinen nur auf der Seite, die die Erzeugung gestartet hat, der Auftrag steht in jedem Fall im Fenster *In Audio umwandeln*.

<a id="listening"></a>

## Zuhören

Ein veröffentlichtes Buch (oder der Reader), das Abschnitte mit Audio hat, bekommt eine Player-Leiste: Wiedergabe, Pause, Stopp, die Geschwindigkeit, der gerade gehörte Abschnitt im Text markiert. Sie startet bei der Auswahl oder beim ersten Abschnitt im sichtbaren Bereich, spielt die Abschnitte der Reihe nach ab und lädt den nächsten, während der aktuelle läuft, und die Mediensteuerung des Geräts kennt das Buch. Audio, das aus einem älteren Text eines Abschnitts erstellt wurde, wird nicht angeboten. Das Audio wird dem Besitzer des Buches ausgeliefert und, solange das Buch veröffentlicht ist, allen, die es öffnen können; ein Buch, dessen Veröffentlichung zurückgenommen wird, wird sofort nicht mehr ausgeliefert (beim nächsten Abschnitt, den der Player lädt).

![Der Player im Reader](../../images/plugin-audiobook-player.png)

<a id="a-part-without-audio"></a>

### Ein Abschnitt ohne Audio

Der Player hält bei einem Abschnitt ohne Audio an, damit kein Teil der Geschichte übersprungen wird, und sagt das auch. Ist die Erweiterung [Read Aloud](tts-reader.md) installiert, zeigt die Leiste außerdem eine Lautsprecher-Schaltfläche, **Diesen Abschnitt (und die folgenden ohne Audio) mit der Stimme des Browsers vorlesen**. Nichts wird mit einer Computerstimme gelesen, solange du nicht darauf drückst. Dann liest sie diesen Abschnitt und die folgenden Abschnitte ohne Audio mit der Stimme deines Geräts vor, und wenn sie einen Abschnitt mit Audio erreicht, übernimmt wieder der Player. Spätere Abschnitte ohne Audio im selben Hörvorgang werden auf dieselbe Weise gelesen, ohne erneut zu fragen; **Stopp / Stoppen** schaltet sie stumm, und wenn du den Player neu startest, wird wieder gefragt. Stimme, Geschwindigkeit und Tonhöhe sind die von Read Aloud.
<a id="commands"></a>

## Befehle

Dieselben Dinge als [Befehle](../commands/index.md) (die Befehlszeile des Story-Editors, das Makro `command` einer Vorlage, ein Agent). Die Teile werden so nummeriert, wie der Dialog „Umwandeln" sie nummeriert, oder über ihr Kürzel benannt.

| Befehl | Was er macht |
|---|---|
| `/audiobook-status [from [to]]` | Der verwendete Sprachserver, die Art, wie das Buch selbstständig umwandelt, wie viele Teile Audio haben (keine, bereit, älter als der Text, älter als das Skript), der Status jedes aufgelisteten Teils im Studio und die Warteschlange. Nur bei einem langen Buch langsam. |
| `/audiobook-convert [from [to [labelling [what [wait]]]]]` | Stellt die Teile in die Warteschlange (ohne Argumente das ganze Buch, nur einen Teil, wenn nur `from` angegeben ist). `labelling` `true` verwendet das Modell des Buchs; `what` ist `audio` oder `script` (nur das Skript für das Studio, es wird nichts gesprochen). Mit `wait` `true` bleibt der Befehl bestehen, bis die Aufträge beendet sind, zeigt an, wie weit sie sind, und meldet, wie jeder einzelne endete; wenn du ihn abbrichst, werden die Aufträge abgebrochen, die noch nicht gestartet sind. |
| `/audiobook-stop` | Bricht die wartenden Teile ab; der laufende Teil hält nach seinem aktuellen Abschnitt an. |
| `/audiobook-set-part-status part status` | `draft`, `reviewed` oder `final` im Studio; der Teil braucht ein Skript. |
| `/audiobook-cast` | Der Erzähler, die Ersatzstimme und die Figuren der Besetzung mit ihren Sprechern, die Basissprecher für unbenannte Sprecher und die bisher aufgetretenen unbenannten Sprecher (Geschlecht, Alter, Variation). |

![Das Ergebnis eines Befehls](../../images/plugin-audiobook-command.png)

Das Audio wird für **dein** Buch erzeugt, nicht für die versteckte Arbeitskopie eines [Agenten](../agents.md): Ein Agent kann die Besetzung lesen, bekommt von den anderen Befehlen aber eine Absage, die besagt, dass du sie selbst ausführen musst. Führe sie in der Befehlszeile aus, oder gib einem Agenten die Aufgabe, das Buch vorzubereiten (annotieren, prüfen), und wandle es selbst um.

<a id="notifications"></a>

## Benachrichtigungen

Wenn ein Stapel von Umwandlungen abgeschlossen ist, kann der Browser dich benachrichtigen ([Benachrichtigungen](../account.md#notifications)), sodass du den Tab verlassen kannst, während der Sprachserver arbeitet. In der Benachrichtigungsliste auf der Seite *Einstellungen* gibt es zwei Zeilen: **In Audio umwandeln** (die Stapel, die du im Dialog oder mit dem Befehl startest) und **In Audio umwandeln (automatisch)** (ein neuer Teil, der selbstständig in Audio umgewandelt wurde). Ein Stapel, den du abgebrochen hast, löst keine Benachrichtigung aus; ein Stapel mit einem fehlgeschlagenen Teil meldet, dass er fehlgeschlagen ist.

![Die Benachrichtigungsliste](../../images/plugin-audiobook-notifications.png)

<a id="what-it-does-not-do-yet"></a>

## Was (noch) nicht möglich ist

- Nur Mp3 und wav (kein opus); die Lautstärke der Abschnitte ist das, was die Stimmen liefern.
- Keine Soundeffekte und keine Atmosphäre.
- Drei Sprach-Engines: Chatterbox sowie Higgs Audio v3 und DramaBox in ComfyUI.
- Das Probehören einer Stimme außerhalb eines Segments.
- Die Besetzung ist nicht Teil der Sicherung eines Buchs von deinen *Sprechern*: Ein wiederhergestelltes Buch behält seine Besetzung, nennt aber Sprecher, die in deinem Konto vorhanden sein müssen.
