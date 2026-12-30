# Audiobook

Turns a book into an audiobook, part by part, with a text-to-speech server and a voice for the narrator and each
character. Three engines: Chatterbox (Chatterbox-TTS-Server), and in ComfyUI (the TTS Audio Suite nodes) Higgs Audio v3, which voices the
delivery of a line and more sounds (crying, panting, a moan), and DramaBox (English only, strongly acted emotions; LTX-2 Community License), which can
also speak just the emotional lines of a book read by another engine. *Voices and clips* manages the actors and their reference clips, with a quality check
(a voice model copies the recording: a clean clip matters).

**Status: work in progress.** So far: the settings (the speech servers and the requests made around a batch, *Settings → Extension Settings → Audiobook Settings*) and *Convert to audio* in the tools menu of the story editor (a queue: the narrator reads the chosen parts, one mp3 per part, cached by content). A player in the reader (headphones button) plays the converted parts; the parts can be labelled by a language model first (who speaks, how, sound tags). The studio (tools menu) shows the script of a part segment by segment: edit, hear, take again, make the part, mark it final. A new part can be made into audio by itself when it is final (off by default). The export of the book has two audiobook formats (a zip with a file per chapter, one mp3 with chapter marks). With ffmpeg there are an m4b and a video with subtitles (`export.Subtitles`, timed by the stored pieces). While the [Real Language Translator](../reallang-translator/README.md) is loaded a book can be translated line by line before it is spoken (`translate/`, called through `RealLanguageBridge`). The text is spelled for the voice (numbers, abbreviations, numbered headings, a dictionary of the book), the book itself is not changed. The cast of a book gives the narrator and each character an actor (a voice of yours, also per mood and per language), and with base actors for men, women and children every unnamed speaker gets a variation of their own of the base clip (by gender and age, the same in every chapter; ffmpeg with rubberband); commands (`/audiobook-status`, `-convert`, `-stop`, `-set-part-status`, `-set-language`, `-cast`) and a notification when a batch is over; the user manual is [Audiobook](../../../manual/user/extensions/audiobook.md) with [the server side](../../../manual/user/extensions/audiobook-server.md); see [TODO.md](TODO.md) for the plan and for what was found out on a real server (`experiments/` has the scripts). For reading
aloud with the voice of your device, without a server, use [Read Aloud](../tts-reader/README.md).

## Building

See the [plugins README](../README.md#building-plugins).
