---
label: Hörbuch
order: 27
---

# Hörbuch

Verwandelt ein Buch mit einem Text-to-Speech-Server Teil für Teil in ein Hörbuch: eine Stimme für den Erzähler und eine für jede Figur, gespeichert
bei den Teilen des Buches und im Reader abspielbar. Du kannst alles einfach durchlaufen lassen (das Modell kennzeichnet, wer spricht und wie, der
Sprachserver liest vor) und erhältst so einen groben Entwurf. Oder du bearbeitest die Teile einzeln im **Hörbuch-Studio**, siehst dir genau an, was an den
Sprachserver geschickt wird, änderst es von Hand und exportierst das Ergebnis als mp3-Dateien mit Kapitelmarken.

Die Erweiterung erzeugt die Sprache nicht selbst: Sie spricht mit einem **Chatterbox-TTS-Server**, den du selbst betreibst (siehe
[Den Sprachserver einrichten](audiobook-server.md)). Der Text des Buches wird nie verändert und nur an die Server geschickt,
die du angegeben hast; das Audio wird in deiner eigenen Installation gespeichert, als Ressourcen, die mit den Teilen verknüpft sind.

<a id="what-you-need"></a>

## Was du brauchst

- Einen Sprachserver und, falls er sich die Grafikkarte mit deinem Sprachmodell teilt, die Anfragen, die Platz schaffen und ihn wieder stoppen
  ([Den Sprachserver einrichten](audiobook-server.md)).
- Stimmen: einen kurzen **Referenzclip** (12 bis 30 Sekunden einer einzelnen Person, ohne Musik) für jede Stimme, die du klonen möchtest, oder eine der Stimmdateien,
  die der Server mitbringt. Ein Erzähler braucht eine ruhige, gleichmäßige Lesestimme.
- Für ein Buch mit mehreren Stimmen ein Sprachmodell, das den Text auszeichnen kann. Standardmäßig ist das das Modell des Buches.
- **ffmpeg** ist optional. Ohne es funktioniert alles mit mp3. Ist es auf dem Server vorhanden (im Docker-Image ist es enthalten, auf einem Desktop wird es im `PATH` oder in den üblichen
  Ordnern wie `/opt/homebrew/bin` gefunden; die Variable `MARGINALIA_FFMPEG` benennt es, wenn es woanders liegt), bekommt der Export das Format **m4b**, und ein Administrator kann das Audio als wav speichern.

<a id="the-settings"></a>

## Die Einstellungen

*Settings → Extension Settings → Audiobook Settings* ist das Panel deines Kontos; speichere die Seite *Einstellungen* nach einer Änderung.

![Das Panel mit einem Backend und den Sprechern](../../images/plugin-audiobook-settings.png)

### Backends

Ein Backend ist ein Sprachserver und das Modell, mit dem er spricht. Mit **+** fügst du eines hinzu. **Duplicate** kopiert das ausgewählte Backend (Adresse, Schlüssel, GPU-Sperre,
Stimme, Standardwerte und die Anfragen vor und nach einem Stapel) unter einem neuen Namen: der schnelle Weg zu einem Backend mit einem anderen Modell auf demselben Rechner,
zum Beispiel Higgs neben Chatterbox, wobei du dann das Modell, die Adresse und die Start- und Stopp-Anfragen änderst.

| Einstellung | Was sie bewirkt |
|---|---|
| Name | Der Name, der im Convert-Dialog angezeigt wird. |
| Address | Die Basisadresse des Sprachservers oder dessen, was an ihn weiterleitet, zum Beispiel `http://localhost:8004`. |
| API-Schlüssel | Wird als Bearer-Token gesendet, wenn der Server (oder dein Proxy) einen verlangt. Er wird verschlüsselt gespeichert und nicht mehr angezeigt; gib einen neuen ein, um ihn zu ersetzen, oder wähle **Den Schlüssel entfernen**. |
| Speech model | **Chatterbox Turbo** (Englisch, mit Klang-Tags wie `[sigh]`, am schnellsten und die Voreinstellung), **Chatterbox** (Englisch, mit einer *Exaggeration* des Vortrags), **Chatterbox Multilingual** (23 Sprachen) oder **Higgs Audio v3 in ComfyUI** (viele Sprachen, vertont die Stimmung einer Zeile und Geräusche wie Weinen, Keuchen oder Stöhnen; siehe [unten](#higgs-audio-v3-emotions-and-sounds)). Die [GPU-Sperre](../administration/gpus.md) des Backends (oder die Anfragen vor einem Stapel) muss dieses Modell geladen lassen. Ein Buch, das ein anderes Modell braucht, verwendet ein anderes Backend. |
| GPU lock | Die [GPU-Sperre](../administration/gpus.md) der GPU, auf der der Server läuft, wenn er sie sich mit dem Sprachmodell oder anderen Servern teilt (auch mit dem [Image Generator](image-generator.md)): Jeder Stapel und jede Hörprobe kommt der Reihe nach auf der GPU an die Reihe, und die Sperre lädt zuerst den Sprachserver. Wird nur angezeigt, wenn der Administrator GPU-Sperren eingerichtet hat. |
| The server is on this machine or on my network | Erlaubt Adressen des lokalen Netzwerks. Lass es für einen Server in der Cloud ausgeschaltet: Er kann dann nicht dazu gebracht werden, deinen eigenen Rechner anzusprechen. |
| Timeout of a request | Wie lange auf ein Stück Sprache gewartet wird. |
| Restart the server after (pieces) | Für einen Sprachserver, der Speicher verliert und in einem langen Stapel vom System beendet wird: Nach dieser Anzahl von Stücken werden die Anfragen nach dem Stapel und dann die Anfragen davor mitten im Stapel erneut gemacht (stoppen, starten, laden), und die Arbeit geht mit einem frischen Server weiter. 0 (die Voreinstellung) tut das nie. Ein Server, der abstürzt, wird unabhängig davon wieder gestartet, siehe [Fehlerbehebung](audiobook-server.md#troubleshooting). |
| Key of the requests around a batch | Der Schlüssel, den die Anfragen vor und nach einem Stapel als `Authorization: Bearer` mitschicken. Er wird verschlüsselt gespeichert und nicht mehr angezeigt (mit **Den Schlüssel entfernen** wird er gelöscht), sodass er nicht in die Header jeder Anfrage geschrieben werden muss, wo er lesbar wäre. Leer: Es wird der *API-Schlüssel* von oben verwendet, was du willst, wenn ein Proxy wie LiteLLM alles bedient. Eine Anfrage mit einem eigenen `Authorization`-Header behält diesen. |
| Narrator voice | Der Erzähler eines Buches ohne Besetzung. Eine Stimmdatei des Servers wird so geschrieben: `predefined:Henry.wav`. |
| Precision | Nur Higgs: die Genauigkeit, mit der das Modell rechnet. **fp32** (die Voreinstellung) ist die sichere Wahl: Auf einer AMD-Karte machte **bf16** aus Stücken Kauderwelsch, Geräuscheffekte und falsche Stimmen. bf16 braucht etwa halb so viel Grafikspeicher (etwa 8 GB statt 16) und ist schneller, wo es funktioniert. |
| Send the text of the clip to Higgs | Nur Higgs, experimentell: Der [Text des Clips](#voices-and-clips) wird mitgeschickt. Lass es ausgeschaltet: In Tests hat es die Stimme verändert. |
| Check the length of the pieces | Standardmäßig eingeschaltet. Ein Stück, das weit länger ist als sein Text (4 s plus 0,6 s pro Wort: Das Modell hat weitergeredet oder ein Geräusch statt der Worte erzeugt), wird mit dem nächsten Seed neu erzeugt, bis zu **Wiederholungen** Mal; der erste Durchlauf mit passender Länge wird behalten, sonst der kürzeste. |
| Check the words with speech recognition | Standardmäßig ausgeschaltet; braucht die [Spracherkennung](#speech-recognition). Nach jedem Stapel wird jedes Stück transkribiert und mit seinem Text verglichen. Weicht ein Stück um mehr als **Max. word errors (%)** seiner Wörter ab, wird es mit dem nächsten Seed neu erzeugt und erneut geprüft, bis zu **Wiederholungen** Runden; der Durchlauf mit den wenigsten falschen Wörtern wird behalten. Die Konvertierung meldet, wie viele Stücke neu erzeugt wurden und wie viele immer noch abweichen. |
| Defaults of a segment | Temperature, CFG weight, Speed und Chunk size, mit denen ein Stück beginnt (das Studio kann sie für ein einzelnes Stück ändern). Higgs verwendet nur die Temperature. |
| Before a batch, After a batch | Anfragen, die um jeden Stapel von Teilen (und jede Hörprobe) herum gemacht werden, innerhalb der GPU-Sperre. Die Grafikkarte freizugeben und den Sprachserver zu starten ist Aufgabe der GPU-Sperre; siehe [Eine GPU für das Modell und die Sprache](audiobook-server.md#one-gpu-for-the-model-and-the-speech). Leer tut nichts. |

**Verbindung testen** tut, was ein Stapel tut: Es nimmt die GPU-Sperre (damit ein angehaltener Sprachserver gestartet wird), macht die Anfragen vor einem Stapel, fragt den Server, ob er erreichbar ist und ein Modell geladen hat,
und macht die Anfragen nach dem Stapel. Ohne Sperre oder Anfragen fragt es nur an.

Ein Buch mit Stücken in einer anderen Schrift (Japanisch in einem englischen Buch) schickt sie mit ihrer Sprache an das mehrsprachige Modell, wenn du ein Backend
dafür hast; ohne ein solches bleiben sie beim Modell des Buches. Ein Higgs-Buch behält sie: Higgs liest sie selbst, in derselben Stimme.
<a id="higgs-audio-v3-emotions-and-sounds"></a>

### Higgs Audio v3: Emotionen und Geräusche

Bei einem Backend **Higgs Audio v3 in ComfyUI** sind die Labels des Sprachmodells zu hören. Die Adresse des Backends ist dein ComfyUI
(mit den TTS-Audio-Suite-Nodes, siehe [Den Sprachserver einrichten](audiobook-server.md#higgs-audio-v3-in-comfyui)).

- Der **Vortrag** eines Sprechtexts wird gesprochen: traurig, wütend, fröhlich, amüsiert, angespannt, ängstlich, überrascht, zärtlich, sarkastisch, flehend, verzweifelt,
  angewidert, erregt, geflüstert oder geschrien. Ein starker Vortrag (Intensität 0,8 und mehr) klingt ausdrucksvoller, ein schwacher (unter 0,2) wird schlicht gelesen.
  Der Erzähler liest schlicht.
- Das Sprachmodell darf mehr **Geräusche** in die Sprache einbauen als bei Chatterbox Turbo: Lachen, leises Lachen, Kichern, Seufzen, Keuchen, Husten, Räuspern,
  Schniefen, Niesen, Stöhnen, Weinen, Schluchzen, Schreien, Hecheln, Raunen, Summen und Pssst.
- Das Programm liest außerdem die **Erzählung rund um jede Rede** (englisch) und gibt der Rede das Geräusch, das dort genannt wird, wenn das Modell keines gesetzt hat:
  *"You look funny," she giggled.* bekommt ein Kichern, *She burst out laughing. "Careful!"* ein Lachen, *a soft moan escaped her lips. "Yes..."* ein Raunen,
  *panting* oder *out of breath* ein Hecheln, *cried quietly* oder *burst into tears* ein Weinen. Es lässt aus, was nur wie ein Geräusch aussieht: *"Stop!" she cried.*
  (ein Ausruf), *moaned about the weather*, *the wind moaned*, *the floorboards groaned*, *stifled a giggle*, *didn't laugh* sowie ein Geräusch, das die Erzählung
  einer anderen benannten Figur zuschreibt. *"You look funny," he mocked her.* bekommt einen sarkastischen oder amüsierten Vortrag, aber kein Geräusch. Die Erzählung selbst wird so gelesen, wie sie geschrieben ist.
- **Der Erzähler liest immer schlicht**: ohne Geräusche und ohne Stimmung, auch bei einer Rede, die das Modell dem Erzähler überlassen hat.
- Higgs braucht keinen Clip pro Stimmung: Ein Clip einer Stimme genügt. Higgs übernimmt die Aufnahme des Clips, deshalb kommt es mehr als bei Chatterbox auf einen sauberen Clip an
  ([Ein guter Clip](#a-good-clip)).
- Jedes Stück wird von ComfyUI erzeugt, und danach wird dessen Speicher geleert (einige Sekunden pro Stück). Das verhindert bei manchen Grafikkarten Abstürze.
- Higgs spricht oft über das letzte Wort eines Stücks hinaus weiter (ein Atemzug, der Beginn eines weiteren Geräuschs), und der Clip endet mitten darin. Das ist als
  kurzes „Whoosh“ vor der Pause zu hören. Mit **ffmpeg** schneidet die Erweiterung dieses Ende ab und blendet jedes Stück aus; ohne ffmpeg bleiben die Stücke so, wie Higgs sie erzeugt hat.
- Das Modell Higgs Audio v3 steht unter einer **Forschungs- und Nicht-kommerziell-Lizenz**: Für ein Hörbuch, das du verkaufst, brauchst du eine Lizenz von Boson AI.

<a id="speech-recognition"></a>

### Spracherkennung

Die **Spracherkennung** schreibt auf, was ein Sprechtext sagt. Sie prüft die Stücke eines Stapels (wenn bei einem Backend **Check the words with speech
recognition** gesetzt ist) und erkennt den [Text eines Stimm-Clips](#voices-and-clips). Wähle, wo sie läuft:

| Einstellung | Was sie bewirkt |
|---|---|
| Spracherkennung | **ComfyUI (Granite ASR)**: das Granite-Sprachmodell der TTS Audio Suite in deinem ComfyUI (die Adresse ist die von ComfyUI). **OpenAI-kompatibel (whisper)**: jeder Server mit `/v1/audio/transcriptions`, etwa ein Whisper-Server (faster-whisper, speaches) oder die OpenAI API. |
| Adresse, Api key | Die Adresse von ComfyUI oder die Basis der API (mit oder ohne `/v1`); der Schlüssel wird verschlüsselt gespeichert. Leere Adresse: keine Spracherkennung. |
| GPU lock | Die [GPU-Sperre](../administration/gpus.md), die die Erkennung belegt. Gib ihr auf einer einzelnen Karte mit fp32-Higgs eine eigene Sperre, deren Schritte ComfyUI neu starten: ComfyUI hält das Sprachmodell im Speicher des Servers, und das Laden der Erkennung daneben ließ dem Server den Speicher ausgehen. |
| Model of the recognition | Leer: `granite-speech-4.1-2b` bei ComfyUI, `whisper-1` bei der OpenAI-kompatiblen Variante. |
| Timeout, The server is on this machine or on my network | Wie bei einem Backend. |

**Verbindung testen** prüft, ob ComfyUI die Nodes hat oder ob der Server antwortet. Die Stücke eines Stapels werden nach dem Stapel geprüft, wenn der Sprachserver
zurückgegeben wird, sodass die Erkennung und das Sprachmodell die Karte nie gleichzeitig brauchen.

<a id="cleanup-of-clips"></a>

### Bereinigung der Clips

Die **Bereinigung der Clips** säubert einen Referenz-Clip auf einem ComfyUI mit der [TTS Audio Suite](audiobook-server.md#higgs-audio-v3-in-comfyui) (dasselbe ComfyUI wie für Higgs funktioniert).
Das Ergebnis ist eine neue **Version** des Clips unter [Stimmen und Clips](#voices-and-clips); der Clip selbst bleibt erhalten.

| Einstellung | Was sie bewirkt |
|---|---|
| Adresse, Api key | Die Adresse von ComfyUI; der Schlüssel wird verschlüsselt gespeichert. Leere Adresse: keine Bereinigung. |
| GPU lock | Die [GPU-Sperre](../administration/gpus.md), die die Bereinigung belegt. Gib ihr eine eigene Sperre, nicht die der Sprachausgabe oder der Spracherkennung, deren Schritte ComfyUI neu starten, damit die Bereinigungsmodelle nie neben dem Sprachmodell geladen sind. |
| Timeout, The server is on this machine or on my network | Wie bei einem Backend (das Timeout gilt für eine Bereinigung, standardmäßig 10 Minuten: ComfyUI lädt ein Modell bei der ersten Verwendung herunter). |
| Cleanup | Die Bereinigungen (Presets), die unter „Stimmen und Clips“ zur Auswahl stehen, nach Namen. Jede ist eine Liste von Schritten, die nacheinander laufen. **Standard-Bereinigungen** stellt die mitgelieferten wieder her. |

Ein Schritt ist einer von diesen:

- **Trennmodell**: ein Modell der Suite, das das Audio in zwei Teile zerlegt, den *extrahierten* und den *übrigen* Teil, und einen davon behält. Welcher
  Teil die Stimme enthält, hängt vom Modell ab: Ein Vocals-Modell (`MelBandRoformer`) extrahiert die Stimme, ein Denoise- oder De-Reverb-Modell extrahiert das Rauschen oder den
  Raum, daher behältst du den übrigen Teil. Die **Aggressiveness** (0 bis 20) bestimmt, wie viel entfernt wird.
- **Voice Fixer**: stellt eine verschlechterte Stimme wieder her (Telefon, alte Aufnahme). Er verändert den Klang der Stimme stärker als eine Trennung.
- **ffmpeg (hier)**: der Filter von **Mit ffmpeg bereinigen**, den die Anwendung zwischen den Schritten auf ComfyUI ausführt.
- **Lautheit normalisieren (hier)**: hebt (oder senkt) den Pegel des Clips auf die Lautheit, die du angibst (standardmäßig -18 LUFS, wie beim Hörbuch), mit
  ffmpeg in der Anwendung. Nur der Pegel ändert sich, die Spitzen bleiben unterhalb der Übersteuerung. Setze ihn ans Ende, nach die Schritte, die etwas entfernen (sie
  machen die Stimme leiser). Eine Bereinigung nur aus diesem Schritt (und dem ffmpeg-Filter) nutzt weder ComfyUI noch dessen GPU-Sperre.

Die mitgelieferten Bereinigungen: *Voice from music* (die Stimme aus einem Film oder Lied), *Remove noise*, *Remove echo* (der Raum und das Echo),
*Raise a quiet voice* (allein der Lautheitsschritt), *Restore the voice* und *Film or game clip* (die Stimme aus der Musik, dann der Raum, dann das Rauschen: Wurde das Rauschen zuerst entfernt, trat der Raum
eines Filmclips hervor). *Remove echo* braucht bei manchen ComfyUI-Einrichtungen eine Korrektur, siehe [den Sprachserver](audiobook-server.md#higgs-audio-v3-in-comfyui). **Verbindung testen** prüft, ob ComfyUI die Nodes hat, und füllt die Modellliste mit denen deines
Servers. Die Modelle lädt ComfyUI bei der ersten Verwendung durch eine Bereinigung herunter.

<a id="shared-speech-servers"></a>

### Geteilte Sprachserver

Bei einer Installation mit mehreren Benutzern kann der Administrator Sprachserver für alle bereithalten, sodass eine GPU-Maschine einmal eingerichtet wird und niemand eine Adresse oder einen Schlüssel braucht. Der Administrator macht das im selben Bereich (die letzten Abschnitte, nur für Administratoren sichtbar): **Geteilte Sprachserver** öffnet ein Fenster mit denselben Feldern wie bei einem eigenen Backend, dazu die Angabe, wer ihn nutzen darf: **alle Benutzer** oder die in der Liste ausgewählten Benutzer. Ein Schalter dort, **Benutzer dürfen eigene Sprachserver hinzufügen**, legt fest, ob die Backends weiter unten noch erlaubt sind.

Das bekommst du:

- **Verwendetes Backend** oben im Bereich listet die geteilten Server auf, die du nutzen darfst (mit *(shared)* markiert), und deine eigenen. Das Fenster *In Audio umwandeln* und das Studio verwenden den, den du auswählst; auch die Befehle verwenden ihn.
- Du siehst nur den Namen eines geteilten Servers, nie seine Adresse, Schlüssel oder Anfragen. Die Stapel aller Benutzer auf einer Serveradresse warten aufeinander, sodass zwei Benutzer dieselbe GPU nicht zweimal starten können.
- Wenn der Administrator dir einen Server entzieht, wird ein Auftrag, der ihn noch nennt, abgelehnt; wähle einen anderen.
- Wenn der Administrator deine eigenen Server abschaltet, weist der Bereich darauf hin. Die von dir hinzugefügten bleiben erhalten und werden wieder verwendet, wenn der Schalter wieder eingeschaltet wird.
- Die *Erzählerstimme* eines geteilten Servers sollte eine Stimmdatei des Servers sein (`predefined:Henry.wav`): Ein Referenz-Clip ist eine Ressource eines einzelnen Benutzers und kann von den anderen nicht gelesen werden. Stimmen deiner Schauspieler funktionieren wie immer.
<a id="actors"></a>

### Sprecher

Ein **Sprecher** ist eine Stimme von dir: ein Referenzclip (eine deiner Audio-[Ressourcen](../resources.md) oder ein hier neu hochgeladener) oder eine
Stimmdatei des Servers, mit eigenen Stimmen für eine **Stimmung** (ein Flüstern, ein Schrei) oder eine **Sprache** (ein Clip, der
Japanisch spricht). Die Sprache hat Vorrang vor der Stimmung, und gibt es keine Stimme dafür, liest die Stimme des Sprechers. Deine Sprecher werden in
deinem Konto gespeichert; jedes Buch kann seinem Erzähler und seinen Figuren einen Sprecher zuweisen.

Ein Sprecher kann eine **Kurzbeschreibung** haben, eine kurze eigene Notiz: die Figur, die er spielt, ein Buch, *tief und alt*, irgendein Stichwort, das dir hilft,
den richtigen zu finden. Die Auswahlfelder für einen Sprecher (die Einstellungen, die Besetzung) zeigen sie unter dem Namen, und *Stimmen und Clips* zeigt sie unter dem Namen in
der Liste der Sprecher. In der Besetzung kannst du in ein Sprecherfeld tippen, um einen Sprecher anhand eines Teils seines Namens oder seiner Kurzbeschreibung zu finden.

**Vorschau** neben einer Stimme (beim Sprecher, in den Einstellungen und in der Besetzung) lässt einige Sätze mit ihr sprechen (bei einer Sprache einen kurzen Satz in der Sprache der Stimme) und spielt sie ab; wenn die GPU etwas anderes hält, lädt die GPU-Sperre zuerst den Sprachserver. Der Pfeil daneben bietet weitere Beispiele an: **mit Geräuschen** (ein Seufzer, ein Lachen, ein Keuchen) für die Modelle, die sie wiedergeben (Chatterbox Turbo, Higgs Audio v3), und bei Higgs jede **Stimmung** der Auszeichnung (traurig, geflüstert, sarkastisch ...). Ist die Stimme ein Clip, spielt die Schaltfläche mit der Audiodatei den
**Referenzclip** selbst so ab, wie er gespeichert ist, sofort (kein Sprachserver, keine GPU). Die Sprecher sind nach Namen sortiert.

Jedes Beispiel belegt die GPU nur für sich. Nach einem Beispiel bleibt die GPU mit dem Sprachserver geladen, sodass die nächsten Beispiele sofort kommen, bis eine Anfrage des Sprachmodells (oder eines anderen Servers) die GPU braucht.

![Ein Sprecher mit einer Stimme für eine Stimmung](../../images/plugin-audiobook-actor.png)

<a id="voices-and-clips"></a>

### Stimmen und Clips

**Stimmen und Clips** (neben den Sprechern) ist ein einziges Fenster für deine Sprecher und die Clips, von denen ihre Stimmen geklont werden. Es hat drei Tabs, zunächst
nebeneinander: **Sprecher**, **Clips** und **Clip**. Ziehe einen Tab neben, unter oder zu einem anderen, um ihn dort anzuordnen; das Fenster öffnet sich wieder so,
wie du es verlassen hast.

- **Sprecher**: jeder mit seiner Stimme, der Anzahl weiterer Stimmen (Stimmungen, Sprachen) und der schlechtesten Qualität seiner Clips; füge einen hinzu, bearbeite oder lösche ihn.
  Das Fadenkreuz bei einem Sprecher, dessen Stimme ein Clip ist, wählt diesen Clip in **Clips** aus und öffnet die Ordner darüber.
- **Clips**: deine Clips in **Ordnern** (zum Beispiel einer pro Figur), mit den aus einem Clip erstellten **Versionen** darunter, jeweils mit Länge,
  **Qualität** und dem Ort, an dem sie verwendet werden (Sprecher, mit Stimmung oder Sprache, und die Erzähler deiner Backends). **Einen Clip hinzufügen** lädt einen hoch.
  Die Ordner sind anfangs geschlossen; was du öffnest, bleibt offen, solange das Fenster geöffnet ist, auch nach einer Änderung an einem Clip.
  - Hake Clips an (Ordner haben kein Kästchen), um mit mehreren gleichzeitig zu arbeiten. **Zusammenführen** erstellt aus den angehakten Clips einen neuen Clip, einen nach dem anderen, in der Reihenfolge
    der Liste, ohne Pause dazwischen: eine längere Referenz aus kurzen Aufnahmen einer Stimme. Er wird nach ihnen benannt, kommt in ihren Ordner, wenn
    sie sich einen teilen, und erhält ihre Texte, wenn jeder einen hat; die angehakten Clips bleiben erhalten. Wav-Clips im selben Format werden unverändert verbunden; mp3-Clips oder Wavs
    in verschiedenen Formaten brauchen ffmpeg. **Angehakte löschen** löscht die angehakten Clips nach einer Rückfrage; ein Clip, der noch verwendet wird, bleibt erhalten, und die Meldung
    nennt ihn.
- **Clip**: der ausgewählte Clip.
  - **Name** und **Ordner**: benenne den Clip um (die Datei behält ihren Namen) und lege ihn in einen Ordner, einen neuen durch Eingabe seines Namens. Eine Version bleibt im
    Ordner des Clips, aus dem sie erstellt wurde, und gibt an, woraus und wie sie erstellt wurde.
  - Seine **Wellenform**: Klicke, um den Abspielkopf dorthin zu setzen und **Abspielen** zu drücken, oder ziehe darüber, um einen Bereich auszuwählen (die Felder **Von** und **Bis** folgen auf die
    Hundertstelsekunde genau, und die Auswahl folgt ihnen). Die Lupe zoomt in die Auswahl, für eine präzise Kante, die andere zeigt wieder den ganzen
    Clip. **Auswahl abspielen** spielt den Bereich ab, **Um den Schnitt herum abspielen** spielt eineinhalb Sekunden auf jeder Seite davon ohne ihn ab: so klingt der
    Clip, wenn der Bereich herausgeschnitten ist.
  - **Herunterladen** (benannt nach dem Clip und seiner Version), nachlesen, was daran nicht stimmt, **Ersetzen...** oder **Löschen** (nur wenn ihn nichts verwendet; seine Versionen rücken zu dem Clip auf, aus dem er
    erstellt wurde).
  - **Mit ffmpeg bereinigen** erstellt eine Version mit weniger gleichmäßigem Rauschen und Brummen. Musik, Effekte oder andere Stimmen entfernt es nicht.
  - **Mit KI säubern** erstellt eine Version mit der gewählten [Bereinigung](#cleanup-of-clips) auf ComfyUI. Sie läuft im Hintergrund: Du kannst weiterarbeiten,
    und eine Meldung sagt, wann die Version fertig ist.
  - **Schneiden** erstellt eine Version nur mit dem ausgewählten Bereich des Clips (**Diesen Teil behalten**) oder ohne ihn (**Diesen Teil herausschneiden**), für ein Geräusch, das keine
    Bereinigung entfernt: ein Tier, ein Husten, eine Tür. Die Übergänge werden ausgeblendet, damit sie nicht knacken. Ein Wav-Clip wird ohne ffmpeg geschnitten, bei einem mp3 wird es benötigt.
  - **Diese Version verwenden** setzt eine Version überall dort ein, wo der Clip, aus dem sie erstellt wurde, verwendet wird. Die Abschnitte werden mit der neuen Stimme neu erstellt, und der alte Clip bleibt
    bestehen, bis du ihn löschst.
  - **Stimme ausprobieren**: Tippe einen Text und **Sprechen**: Das verwendete Backend spricht ihn mit diesem Clip genau wie getippt (keine Auszeichnung, keine zusätzlichen Geräusche), mit
    dem **Seed**, den du angibst (leer: 42, der der Umwandlungen), und spielt ihn ab. Das ⓘ listet die Tags auf, die das Modell des Backends liest, in seiner eigenen Syntax
    (`[cough]` für Chatterbox Turbo, `<|sfx:cough|>` oder `<|emotion:sadness|>` für Higgs); ein Klick fügt eines in den Text ein. Es belegt die GPU-Sperre des Backends und erscheint in den Aufträgen wie eine Umwandlung. Auch Bereinigung und Erkennung eines Clips sind Aufträge.
  - **Text des Clips**: die im Clip gesprochenen Worte. Tippe sie ein oder drücke **Erkennen**, damit die [Spracherkennung](#speech-recognition) sie aufschreibt,
    korrigiere sie und **Speichern**. Der Sprecher-Dialog zeigt dasselbe Feld für den Clip der Stimme des Sprechers. Eine Version und eine Ersetzung übernehmen den
    Text. Higgs bekommt ihn nur, wenn das Backend ihn sendet (standardmäßig aus).
- **Ersetzen...** setzt einen anderen Clip, einen von dir oder einen dort hochgeladenen, überall ein, wo der Clip verwendet wird.

Auswahlfelder für eine Stimme (der Sprecher, der Erzähler eines Backends) zeigen einen Clip als *Ordner / Clip › Version*.

<a id="a-good-clip"></a>

#### Ein guter Clip

Ein Stimmmodell kopiert die **Aufnahme**, nicht nur die Stimme: Der Raum, ein Rauschen, die Musik unter einer Filmszene kehren in jeder Zeile wieder, oft als leises
„Wusch“ unter den Worten, das kein Filter des Ergebnisses entfernt. Also:

- Verwende eine saubere Aufnahme eines einzelnen Sprechers mit echten Pausen (die Probe eines Synchronsprechers, eine zu Hause in einem ruhigen Raum aufgenommene Lesung), 12 bis 30 Sekunden. Ein Clip, aus einem Film oder einer Serie
  geschnitten, ist der schlimmste Fall.
- Die Qualitätsstufen werden am Clip gemessen: **Sauber** (die Pausen liegen mindestens 45 dB unter der Sprache), **Brauchbar** (35 bis 45 dB oder länger als 30 s,
  was Chatterbox abschneidet), **Mangelhaft** (Hintergrundgeräusche, unter 35 dB; verzerrt; kürzer als 8 s). Ein Clip, der nicht sauber ist, wird beim Hinzufügen gemeldet.
- Ein Trennmodell behält, was wie eine Stimme klingt: Der Ruf einer Eule oder der Gesang eines Vogels bleibt erhalten (im Test mit mehreren Modellen). Schneide ein solches Geräusch
  mit **Schneiden** heraus.
- Säubere einen Clip mit KI ([Bereinigung von Clips](#cleanup-of-clips)): Im Test brachte die Bereinigung *Film- oder Spielclip* einen Clip mit Rauschen, Brummen und Echo von
  *Mangelhaft* auf *Sauber* (die Pausen gingen von 38 auf 89 dB unter der Sprache). Höre dir die Version an, bevor du sie verwendest: Ein Trennmodell kann auch einen Atemzug oder das Ende eines leisen Wortes
  entfernen. Die ffmpeg-Bereinigung senkt nur ein gleichmäßiges Rauschen: Bei einem Filmclip gewann sie etwa 3 dB, und der Clip blieb *Mangelhaft*.
- Ohne ComfyUI säuberst du einen Clip von Hand: mit der Rauschunterdrückung von [Audacity](https://www.audacityteam.org/) mit einem Rauschprofil aus einer Pause
  des Clips oder mit einem Vocal Remover wie dem [Ultimate Vocal Remover](https://github.com/Anjok07/ultimatevocalremovergui) für einen Clip mit Musik.

<a id="converting-new-parts-by-itself"></a>

### Neue Abschnitte von selbst umwandeln

*Neue Abschnitte von selbst in Audio umwandeln* ist die Voreinstellung für alle deine Bücher; siehe [Automatische Umwandlung](#automatic-conversion).
<a id="the-cast-and-the-pronunciation-of-a-book"></a>

## Die Besetzung und die Aussprache eines Buchs

Beides wird zusammen mit dem Buch gespeichert (es ist Teil seines Backups) und im Dialog **In Audio umwandeln** bearbeitet.

Die **Besetzung** legt fest, wer vorliest: ein Sprecher für den **Erzähler**, einer für **Andere Sprecher** (alle, die das Modell nennt und die in der Besetzung nicht vorkommen; leer: der Erzähler liest) und einer für jede **Figur**. Eine Figur hat einen Namen und weitere Namen, unter denen der Text sie ansprechen kann (*Tom* für *Tomáš Novák*), durch Kommas getrennt. Eine wörtliche Rede wird der Figur zugeordnet, wenn ihr Name, einer der weiteren Namen oder ein Wort des Namens, das keine andere Figur teilt, passt – unabhängig von Groß- und Kleinschreibung und von Akzenten. **Die Figuren des Buchs hinzufügen** füllt die Liste anhand der Erzählperspektive und der anwesenden Figuren der Teile.

![Die Besetzung eines Buchs](../../images/plugin-audiobook-cast.png)

**Unbenannte Sprecher** (die Wache, der Wirt, das Mädchen am Fenster) können jeweils eine eigene Stimme aus einer oder zwei Aufnahmen bekommen. Gib der Besetzung Basissprecher: **Andere Männer**, **Andere Frauen** und, wenn du magst, **Kinder** (leer: die Frauenstimme, erhöht). Die Kennzeichnung bestimmt dann auch Geschlecht und Alter jedes Sprechers, den die Besetzung nicht nennt, und jeder von ihnen spricht mit einer *Variation* des Basisclips seiner Art: etwas höher oder tiefer, andere Formanten, schneller oder langsamer, dunkler oder heller. Ein jugendlicher Junge bekommt die Männerstimme, ein jugendliches Mädchen und ein Kind die Frauenstimme, ein alter Sprecher eine tiefere und langsamere. Die Variation ergibt sich aus dem Namen des Sprechers und dem Buch, sodass derselbe Sprecher in jedem Kapitel und bei jedem Durchlauf gleich klingt. Lässt du alle drei leer, liest jeden unbenannten Sprecher wie bisher **Andere Sprecher**.

Die bisher aufgetretenen Sprecher stehen unter den Basissprechern, mit dem Geschlecht und dem Alter, die sie zuerst erhalten haben (ein späterer Teil ändert sie nicht). Du kannst Geschlecht oder Alter korrigieren, den Sprecher anhören, ihm **eine andere Variation** geben (der Würfel) oder ihn aus der Liste entfernen. Ein geänderter Sprecher wird beim nächsten Umwandeln der Teile neu erzeugt.

Eine Variation benötigt **ffmpeg** mit dem Filter *rubberband* auf dem Server (die Pakete für Debian und Ubuntu, die das Docker-Image installiert, sind normalerweise damit gebaut; `ffmpeg -filters | grep rubberband` zeigt, ob das bei deinem der Fall ist). Jede Variation wird einmal erzeugt, wenn sie zum ersten Mal gebraucht wird, und als verborgene Kopie ihres Clips aufbewahrt, sodass sie in deinen Backups enthalten ist. Ohne ffmpeg weist die Besetzung darauf hin: Unbenannte Sprecher teilen sich die Basisstimme ihrer Art, und bereits erzeugte Variationen werden weiterhin verwendet. Eine Variation verändert nur einen Clip von dir; ein Sprecher, dessen Stimme eine Stimme des Sprachservers ist, wird unverändert verwendet.

Die **Aussprache** legt fest, wie der Text *für die Stimme* geschrieben wird; das Buch selbst wird nie verändert. Das **Wörterbuch** ersetzt ganze Wörter (Groß- und Kleinschreibung zählt) durch das, was dafür gesprochen wird: eine Umschrift für einen Namen oder ein erfundenes Wort oder eine Lesung in Kana für Japanisch. Bei einem englischen Buch lesen die Regeln auch weitere Dinge vor: Zahlen, Ordnungszahlen, Jahreszahlen, Uhrzeiten, Geldbeträge und Abkürzungen als Wörter, eine Überschrift, die nur aus einer Zahl besteht, als *Chapter four. The Arch* (das Wort vor der Zahl bestimmst du), Markdown-Zeichen wie `*` werden weggelassen, und ein Szenenwechsel (`***`, `---`) wird nicht gelesen, sondern ist eine längere Pause. Schalte die Regeln für ein Buch in einer anderen Sprache aus; das Wörterbuch gilt weiterhin. **Einen Text ausprobieren** zeigt, als was ein Textstück gelesen wird. Ein Stück, dessen gesprochener Text sich ändert, wird neu erzeugt, die übrigen bleiben erhalten.

![Die Aussprache eines Buchs](../../images/plugin-audiobook-pronunciation.png)
<a id="converting-a-book"></a>

## Ein Buch umwandeln

*Menü „Tools“ des Story-Editors (die Zahnrad-Schaltfläche) → **In Audio umwandeln***.

![Der Dialog vor dem Start](../../images/plugin-audiobook-convert.png)

1. Wähle das **Backend** und klicke auf **Laden**: Die Teile mit Text der aktiven Verzweigung werden aufgelistet (der erste ist Nr. 1), jeweils mit ihrem Zustand:
   *Nicht generiert*, *Etikettiert* (die Etiketten des Modells sind gespeichert, aber noch kein Audio), *Generiert* (mit einer Wiedergabe-Schaltfläche und einem Download) oder
   *Generiert (der Text hat sich geändert)* (das Audio wurde aus einem älteren Text erzeugt und wird neu erzeugt); *(endgültig)* wird bei einem Teil ergänzt, den das Studio als endgültig markiert hat.
2. Lass **Label the parts with a language model** für die schlichte Version ausgeschaltet: Der Erzähler liest jeden Absatz. Schalte die Option ein, damit
   das Modell entscheidet, wer jedes Stück wörtlicher Rede spricht, wie (ruhig, flüsternd, schreiend ...) und wo ein Sound-Tag passt; die Besetzung liefert die
   Stimmen. Das Modell des Buches ist vorausgewählt; wähle ein anderes, wenn du magst. Die Teile werden zuerst etikettiert, dann gesprochen. Ein Teil, der für seinen Text bereits Etiketten hat, wird
   auch bei ausgeschaltetem Kästchen mit ihnen gelesen (das Modell wird nicht gefragt). Wenn du also ein etikettiertes Buch noch einmal ohne das Kästchen laufen lässt, wird sein Dialog nicht zu schlichter Erzählung; mit **Etiketten entfernen** forderst du schlichte Erzählung oder neue Etiketten an.
3. Hake die Teile an (das Kästchen in der Kopfzeile wählt alle aus) und **plane**, was mit ihnen geschehen soll; die Spalte **Plan** zeigt es an, noch wird nichts ausgeführt:
   **Generieren** (erzeugt, was fehlt; ein Teil, der auf dem neuesten Stand ist, wird nicht noch einmal erzeugt), **Neu generieren** (löscht das Audio, entfernt die Etiketten, generiert),
   **Audio löschen** (die Stücke und das zusammengefügte Audio des Teils; die Etiketten bleiben), **Etiketten entfernen** (das Modell wird beim nächsten Erzeugen des Teils erneut gefragt),
   **Den Plan leeren**. Schritte addieren sich bei einem Teil (Audio löschen und Etiketten entfernen ohne Generieren räumen nur auf); ein Teil, der als endgültig markiert ist, wird in jedem Plan ausgelassen.
4. **Starten** führt den Plan aus. Wenn dabei Audio oder Etiketten entfernt werden, wird vorher nachgefragt. Was generiert werden soll, kommt in deine Warteschlange, die weiterläuft, wenn du das Fenster schließt
   und wenn du die Seite verlässt; ein Teil, der in der Warteschlange wartet oder läuft, wird aus einem Plan ausgelassen. Der Zustand, die bisher erzeugten Stücke und die Meldung des Auftrags stehen in der Zeile des Teils.
   Während das Modell einen Teil etikettiert, steht in seiner Zeile *Labelling pieces 17-32 of 120* (das Modell wird jeweils zu etwa 16 Stücken gefragt); **Klicke auf den Zustand** eines Teils, der etikettiert wurde, um für jede Anfrage die
   Überlegungen des Modells und seine Antwort mitzulesen, während sie eintreffen. Wenn das Etikettieren des Teils endet (auch wenn es fehlschlägt oder gestoppt wird), wird alles beim Teil gespeichert, jeder Durchlauf nach den vorherigen;
   lies es erneut oder lösche es mit **Reasoning** im Studio. Neue Etiketten und neues Audio lassen es unberührt, und es ist zusammen mit dem Audio in den Backups und Exporten des Buches enthalten.

![Die Warteschlange: bisher erzeugte Stücke und ein Download, wenn ein Teil fertig ist](../../images/plugin-audiobook-queue.png)

Wie ein Teil entsteht, damit du weißt, was dich erwartet:

- Der Text wird **vom Programm aufgeteilt**, nie vom Modell, und zwar in Erzählstücke und Stücke wörtlicher Rede (zwischen geraden oder
  geschwungenen doppelten Anführungszeichen oder japanischen Eckklammern; eine Überschrift gehört zur Erzählung). Das Modell *etikettiert* nur die nummerierten Stücke. Ein Text
  mit Sound-Tags wird nur verwendet, wenn er das Stück mit hinzugefügten Tags ist und sonst nichts verändert wurde, sodass das Modell dein Buch nie verändern kann.
- **Wer ein Stück spricht, entscheidet bei wörtlicher Rede das Modell; die Erzählung gehört dem Erzähler.** Ein Brief, eine Notiz, eine Nachricht oder die Gedanken einer Figur haben keine Anführungszeichen, deshalb
  zählt das Programm sie zur Erzählung. Ein solches Stück wird von der Figur (der Stimme der Besetzung) nur gelesen, wenn es **kursiv beginnt** (`*...*` oder `_..._`) und das Modell die
  Figur aus dem Kontext benennt (eine Unterschrift, „die Handschrift war unverkennbar“). Erzählung in der dritten Person, auch wenn sie aus der Sicht einer Figur erzählt wird („She watched as
  Percy crossed the room“), gehört immer dem Erzähler: Das Programm ignoriert eine Figur, die das Modell einem Stück ohne Kursivschrift zuweist. Kursivschrift für Betonung, Geräusche oder Fremdwörter ist
  ebenfalls Erzählung. Die Worte bleiben immer deine.
- **Die Anweisung an das Modell ist eine Vorlage, die du ändern kannst.** *Settings → Einstellungen der Erweiterung → Audiobook Settings → Labelling prompt* ist deine Standardeinstellung; ein Buch (Tab *Prompts* →
  *Einstellungen der Erweiterung* → *Hörbuch*) oder ein Ordner kann eine eigene haben. Leer bedeutet: die des übergeordneten Ordners, dann deine, dann die eingebaute. Sie ist wie die anderen
  [Prompts](../books/prompts.md) aufgebaut: Die Variablen sind `{{characters}}`, `{{deliveries}}`, `{{tags}}` und `{{wordsPerTag}}`, und im Hinweis-Popover gibt es **Standardvorlage einfügen**. Eine geänderte
  Anweisung bewirkt, dass die Etiketten der Teile beim nächsten Erzeugen erneut angefragt werden.
- **Die Lautstärke der Teile wird angeglichen**, wenn das Programm ffmpeg installiert ist (dasselbe, das die `.m4b` erzeugt): Das zusammengefügte Audio jedes Teils wird auf eine einheitliche Lautstärke gebracht
  (EBU R128, linear, sodass die Dynamik erhalten bleibt; **-18 LUFS**, sofern du es nicht in *Settings → Einstellungen der Erweiterung → Audiobook Settings* änderst, wo du es auch ausschalten kannst). Die Stücke
  bleiben so, wie der Server sie erzeugt hat; nur der zusammengefügte Teil wird angeglichen, sodass ein Hörbuch von Teil zu Teil nicht in der Lautstärke springt. **Teile, die früher erzeugt wurden**, bleiben unberührt, bis
  du sie erneut umwandelst: Dadurch werden sie aus den gespeicherten Stücken erneut zusammengefügt und angeglichen, und der Sprachserver wird um nichts gebeten (das Sprachmodell wird ebenfalls nicht entladen). Wenn du die
  Angleichung ausschaltest, bleiben die Teile, die angeglichen wurden, wie sie sind. Schlägt ffmpeg bei einem Teil fehl, behält er sein Audio, wie es war, und das Ergebnis weist darauf hin.
- Alle Teile eines Klicks werden **in einem Stapel pro Sprachmodell** erzeugt: Die Anfragen vor dem Stapel laufen einmal, dann werden alle Stücke
  gesprochen, dann laufen die Anfragen nach dem Stapel einmal. So muss die Grafikkarte nicht für jeden Teil die Modelle wechseln.
- Jedes Stück wird **nach seinem Inhalt aufbewahrt** (Text, Stimme, Modell, Sprache, Einstellungen, Seed). Ein Teil, der bereits auf dem neuesten Stand ist, kostet
  nichts, ein geänderter Absatz ist das einzige Stück, das neu erzeugt wird, und ein Teil, der fehlgeschlagen ist, behält die bereits erzeugten Stücke, wenn du
  auf **Wiederholen** klickst.
- Die Stücke werden mit Pausen zusammengefügt, die davon abhängen, wo sie stehen (nach einer Überschrift, zwischen Absätzen, vor *he said*), zu einer mp3 pro
  Teil, die beim Teil aufbewahrt wird.
- Solange eine Generierung von dir läuft, wartet die Sprachausgabe, damit das Sprachmodell nicht unter ihr entladen wird.
- Ein Teil, den du im Studio als **endgültig** markiert hast, bleibt unberührt, und der Dialog nennt, wie viele es waren.
- **Das gesamte Hörbuch** fügt jeden Teil mit aktuellem Audio zu einer mp3 mit je einer Kapitelmarke pro Teil zusammen und zeigt unter der Liste einen Download-Link an (die ausgelassenen Teile werden genannt). Dieselbe Datei ist das Exportformat *eine mp3 mit Kapitelmarken*.
- **Alle stoppen** bricht die wartenden Teile ab und stoppt den laufenden sofort: Die Anfrage an das Sprachmodell (das Etikettieren) oder an den Sprachserver (das Stück, das gerade gesprochen wird) wird verworfen, nicht abgewartet. Ein Stapel, der vor seinem Beginn gestoppt wird, sendet die Anfragen davor nicht, sodass das Sprachmodell geladen bleibt. Ein Teil, dessen Stücke vor dem Stopp alle erzeugt waren, bekommt sein Audio trotzdem (es wird nur zusammengefügt); die anderen behalten die Stücke, die sie haben, und der nächste Durchlauf erzeugt nur die fehlenden. **Herunterladen** liefert die mp3 eines fertigen Teils.
<a id="the-audiobook-studio"></a>

## Das Hörbuch-Studio

*Menü Tools → **Hörbuch-Studio*** (die Stimme des ausgewählten Stücks mit einer Vorschau steht neben dem jeweiligen Sprecher) ist der Ort, an dem das fertige Hörbuch entsteht, Abschnitt für Abschnitt: Du siehst das Skript, änderst es, hörst dir ein Stück an und erstellst den Abschnitt.

![Das Studio mit einer ausgewählten Rede](../../images/plugin-audiobook-studio.png)

- Während der Abschnitt kommentiert oder erstellt wird, zeigt eine Leiste an, dass gerade etwas läuft, und die Schaltflächen, die weitere Arbeit starten würden, warten.
- **Kommentieren / Annotieren** erstellt das Skript des Abschnitts (mit dem Sprachmodell, wenn du das wünschst, sonst mit dem Erzähler) und zeigt die Stücke in einer Tabelle: Sprecher, Vortragsweise, Intensität, den gesprochenen Text und eine Markierung für ein Stück, das du geändert hast. Solange es läuft, erscheint daneben eine Schaltfläche **Stopp**, die die Anfrage an das Sprachmodell beendet.
- **Reasoning** zeigt, was das Sprachmodell jedes Mal gesagt hat, als es den Abschnitt gekennzeichnet hat (das Datum des Durchlaufs und die Stücke jeder Anfrage, sein Reasoning und seine Antwort), sodass du sehen kannst, warum eine Zeile an einen Sprecher ging oder eine Vortragsweise bekam. **Reasoning löschen** entfernt es dort; die Kennzeichnungen und das Audio bleiben erhalten.
- Wähle ein Stück aus, um den **Sprecher**, den **gesprochenen Text**, die **Vortragsweise**, die **Intensität** (die Übertreibung der Stimme, bei den Modellen, die eine haben; bei Higgs sind Vortragsweise und Intensität die Markierungen wie `<|emotion:sadness|>` am Anfang des gesprochenen Textes, die ihnen folgen, wenn du sie änderst), die **Sprache**, den **Seed** und die **Pause danach** zu bearbeiten. **Anwenden** übernimmt die Änderung und **sperrt** das Stück: Eine neue Annotation lässt ein gesperrtes Stück unverändert.
  **Entsperren** gibt es wieder an die Annotation zurück. *Die Anfrage, die der Sprachserver erhält* zeigt die genaue Anfrage.
- **Anhören** erstellt das Audio eines Stücks (nur dieses Stücks, der Sprachserver wird dafür gestartet); **Ein anderer Take** erstellt es mit einem neuen Seed noch einmal, und die **Takes** werden aufbewahrt, sodass du den auswählen kannst, der dir gefällt (*Diesen Take verwenden und anhören*). Eine gute Stimme ist oft eine Frage des Seeds.
- **Den Abschnitt aus diesem Skript erstellen** fügt die Stücke so zusammen, wie sie sind, ohne neue Annotation.
- Der **Status** des Abschnitts ist *Entwurf*, *geprüft* oder *endgültig*. Ein endgültiger Abschnitt wird nicht erneut annotiert oder umgewandelt, und der Export kann auf die endgültigen Abschnitte beschränkt werden.

<a id="exporting"></a>

## Exportieren

Das Hörbuch ist ein Format von *Geschichte exportieren* des Buches: **Hörbuch (eine mp3 je Kapitel, in einer ZIP-Datei)**, **Hörbuch (eine mp3 mit Kapitelmarken)** und, wenn ffmpeg installiert ist, **Hörbuch (eine m4b mit Kapiteln)**. Sie werden aus dem Audio der Abschnitte erstellt, die auf dem neuesten Stand sind: Ein Abschnitt ohne Audio oder mit Audio, das älter ist als sein Text oder als sein Skript im Studio, wird ausgelassen, und das Fenster sagt dir, welcher. Die mp3-Dateien tragen ID3-Tags (den Titel des Buches, das Kapitel, die Titelnummer), und die einzelne Datei hat Kapitelmarken, die Player wie VLC und die meisten Hörbuch-Apps anzeigen; die ZIP-Datei enthält eine Playlist. Das Kontrollkästchen **Hörbuch: nur die als endgültig markierten Abschnitte** beschränkt den Export auf die Abschnitte, die du im Studio abgeschlossen hast.

Die **m4b** ist das Format, das Apple Books und die meisten Hörbuch-Apps auf dem Smartphone verlangen: AAC-Audio (64 kbit/s, genug für Sprache) in einem MP4-Container mit den Kapiteln, dem Titel, dem Autor und dem Genre. ffmpeg erstellt sie, deshalb wird das Format nur auf einem Server angeboten, auf dem ffmpeg vorhanden ist. Als mp3 gespeichertes Audio wird dafür ein zweites Mal kodiert; als wav gespeichertes Audio wird einmal kodiert.

<a id="how-the-audio-is-stored"></a>

### Wie das Audio gespeichert wird

Ein Administrator legt das für die gesamte Installation fest, unter *Settings → Extension Settings → Audiobook Settings* (der letzte Abschnitt, der nur für Administratoren sichtbar ist):

- **mp3** (Standard): klein, wird ohne Decoder zusammengefügt, ffmpeg ist nicht nötig. Die m4b ist ein zweiter verlustbehafteter Schritt.
- **wav**: verlustfrei, etwa zehnmal so groß (eine Stunde Sprache sind etwa 170 MB), ffmpeg ist nötig. Die Stücke werden beim Sprachserver als wav angefordert und als wav zusammengefügt; der Browser spielt es unverändert ab; die mp3- und ZIP-Exporte werden von ffmpeg kodiert (96 kbit/s), und die m4b wird einmal kodiert.

Die Wahl gilt für alles, was ab dann erstellt wird. Früher erstellte Abschnitte behalten ihr Audio und werden so verstanden, wie sie sind; ein Abschnitt aus beiden Arten (ein gesperrtes Stück des Studios von früher) wird als wav zusammengefügt, und ein Export von Abschnitten beider Arten funktioniert, braucht aber ffmpeg.

Ein Export des ganzen Buches wird aus den gespeicherten Dateien der Abschnitte in temporäre Dateien des Servers erstellt und von dort heruntergeladen, sodass seine Länge nicht durch den Speicher der Anwendung begrenzt ist; der temporäre Ordner braucht aber, solange der Export erstellt wird, Platz für etwa das Doppelte des Audios des Buches (bei wav etwa 350 MB pro Stunde).

![Der Export-Dialog mit den Hörbuch-Formaten](../../images/plugin-audiobook-export.png)

<a id="automatic-conversion"></a>

## Automatische Umwandlung

Ein Buch kann das Audio eines neuen Abschnitts von selbst erstellen, sobald der Abschnitt endgültig ist: nach der automatischen Annotation, dem Redraft und den Übersetzungen, falls das Buch sie hat, als letzter Schritt von [dem, was auf den Abschnitt folgt](../books/story-editor.md#what-follows-a-generated-part) (im Panel der Durchläufe, bis das Audio erstellt ist; sein **Stopp** nimmt den Abschnitt aus der Warteschlange). Sie ist standardmäßig **aus**. Du wählst sie im Tab *Prompts* des Buches unter den Erweiterungseinstellungen, für einen Ordner mit Büchern oder für alle deine Bücher in den Hörbuch-Einstellungen; die nächstliegende Einstellung gilt:

- **Nein**,
- **Ja: Der Erzähler liest den Abschnitt**,
- **Yes: labelled by the model of the book, the cast gives the voices**; ein Buch ohne Modell bekommt die schlichte Erzählung, und du wirst darüber informiert.

![Die Einstellung in einem Buch](../../images/plugin-audiobook-auto.png)

Der Abschnitt kommt in deine Warteschlange, mit der Besetzung und der Aussprache des Buches. Ein Hinweis sagt dir, dass er eingereiht ist, und ein weiterer, dass sein Audio fertig ist oder fehlgeschlagen ist; sie erscheinen nur auf der Seite, die die Erzeugung gestartet hat, der Auftrag steht in jedem Fall im Fenster *In Audio umwandeln*.

<a id="listening"></a>

## Zuhören

Ein veröffentlichtes Buch (oder der Reader) mit Abschnitten, die Audio haben, bekommt eine Player-Leiste: Wiedergabe, Pause, Stopp, die Geschwindigkeit, der gerade gehörte Abschnitt wird im Text markiert. Sie startet ab der Auswahl oder ab dem ersten sichtbaren Abschnitt, spielt die Abschnitte der Reihe nach ab und lädt den nächsten, während der aktuelle läuft, und die Medienbedienung des Geräts kennt das Buch. Audio, das aus einem älteren Text eines Abschnitts erstellt wurde, wird nicht angeboten. Das Audio wird dem Besitzer des Buches ausgeliefert und, solange das Buch veröffentlicht ist, allen, die es öffnen können; ein Buch, dessen Veröffentlichung zurückgenommen wird, wird sofort nicht mehr ausgeliefert (beim nächsten Abschnitt, den der Player lädt).

![Der Player im Reader](../../images/plugin-audiobook-player.png)

<a id="a-part-without-audio"></a>

### Ein Abschnitt ohne Audio

Der Player hält bei einem Abschnitt ohne Audio an, damit kein Teil der Geschichte übersprungen wird, und sagt dir das. Ist die Erweiterung [Read Aloud](tts-reader.md) installiert, zeigt die Leiste außerdem eine Lautsprecher-Schaltfläche, **Read this part (and the next ones without audio) with the voice of the browser**. Nichts wird mit einer Computerstimme gelesen, solange du die Schaltfläche nicht drückst. Dann liest sie diesen Abschnitt und die folgenden Abschnitte ohne Audio mit der Stimme deines Geräts vor, und wenn sie einen Abschnitt mit Audio erreicht, übernimmt wieder der Player. Spätere Abschnitte ohne Audio im selben Hörvorgang werden auf dieselbe Weise gelesen, ohne dass erneut gefragt wird; **Stopp** bringt sie zum Schweigen, und wenn du den Player neu startest, wird wieder gefragt. Stimme, Geschwindigkeit und Tonhöhe sind die von Read Aloud.
<a id="commands"></a>

## Befehle

Dieselben Dinge als [Befehle](../commands/index.md) (die Befehlszeile des Story-Editors, das Makro `command` einer Vorlage, ein Agent). Teile werden so nummeriert, wie der Dialog „Convert" sie nummeriert, oder über ihr Kürzel benannt.

| Befehl | Was er macht |
|---|---|
| `/audiobook-status [from [to]]` | Der verwendete Sprachserver, die Art, wie das Buch selbstständig umwandelt, wie viele Teile Audio haben (keines, fertig, älter als der Text, älter als das Skript), der Status jedes aufgeführten Teils im Studio und die Warteschlange. Nur langsam, wenn das Buch lang ist. |
| `/audiobook-convert [from [to [labelling [what [wait]]]]]` | Stellt die Teile in die Warteschlange (ohne Argumente das ganze Buch, einen Teil, wenn nur `from` angegeben ist). `labelling` `true` verwendet das Modell des Buches; `what` ist `audio` oder `script` (nur das Skript für das Studio, es wird nichts gesprochen). Mit `wait` `true` bleibt der Befehl aktiv, bis die Aufträge beendet sind, zeigt an, wie weit sie sind, und meldet, wie jeder einzelne geendet hat; wenn du ihn abbrichst, werden die Aufträge abgebrochen, die noch nicht gestartet sind. |
| `/audiobook-stop` | Bricht die wartenden Teile ab; der laufende Teil hält nach seinem Abschnitt an. |
| `/audiobook-set-part-status part status` | `draft`, `reviewed` oder `final` im Studio; der Teil braucht ein Skript. |
| `/audiobook-cast` | Der Erzähler, der Ersatz und die Figuren der Besetzung mit ihren Sprechern, die Basissprecher für unbenannte Sprecher und die bisher aufgetretenen unbenannten Sprecher (Geschlecht, Alter, Variation). |

![Das Ergebnis eines Befehls](../../images/plugin-audiobook-command.png)

Das Audio wird für **dein** Buch erzeugt, nicht für die versteckte Arbeitskopie eines [Agenten](../agents.md): Ein Agent kann die Besetzung lesen und erhält von den anderen Befehlen eine Ablehnung mit dem Hinweis, dass du sie selbst ausführen musst. Führe sie in der Befehlszeile aus, oder gib einem Agenten die Aufgabe, das Buch vorzubereiten (annotieren, prüfen), und wandle es selbst um.

<a id="notifications"></a>

## Benachrichtigungen

Wenn ein Stapel von Umwandlungen beendet ist, kann der Browser dich benachrichtigen ([Benachrichtigungen](../account.md#notifications), sodass du den Tab verlassen kannst, während der Sprachserver arbeitet). In der Benachrichtigungsliste auf der Seite *Einstellungen* gibt es zwei Zeilen: **In Audio umwandeln** (die Stapel, die du im Dialog oder mit dem Befehl startest) und **Convert to audio (automatic)** (ein neuer Teil, der selbstständig in Audio umgewandelt wurde). Ein Stapel, den du abgebrochen hast, löst keine Benachrichtigung aus, ein Stapel mit einem fehlgeschlagenen Teil meldet, dass er fehlgeschlagen ist.

![Die Benachrichtigungsliste](../../images/plugin-audiobook-notifications.png)

<a id="what-it-does-not-do-yet"></a>

## Was es (noch) nicht kann

- Nur Mp3 und wav (kein opus); die Lautstärke der Abschnitte ist die, die die Stimmen liefern.
- Keine Soundeffekte und keine Atmosphäre.
- Zwei Sprach-Engines, Chatterbox und Higgs Audio v3 (in ComfyUI).
- Das Vorhören einer Stimme außerhalb eines Segments.
- Die Besetzung ist nicht Teil der Sicherung eines Buches von deinen *Sprechern*: Ein wiederhergestelltes Buch behält seine Besetzung, nennt aber Sprecher, die in deinem Konto vorhanden sein müssen.
