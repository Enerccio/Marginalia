#!/bin/bash
# shoot-all.sh   Retakes all screenshots that are not taken by the setup chain itself (bin/chain.txt takes those on the way).
#   Needs the chain to be done (bin/rebuild.sh). Pictures go to screenshots/out/; bin/publish.sh copies them to manual/images.
# What state a part runs on:
#   13-db-backup   the story, summaries, pictures, users, trash, backups - before any plugin data (core screens)
#   21-chaptermarker  everything, with the plugin data (plugin screens, export)
#   22-arcoutline     everything incl. the Arc Outline (the sidebar with the tabs dragged apart)
. "$(dirname "$0")/env.sh"
cd "$SHOT_ROOT"
"$SHOT_ROOT/bin/start-llm.sh" >/dev/null
python3 bin/make-broken-plugin.py >/dev/null
run() { echo "=== $*"; node "flows/$@" 2>&1 | grep -v "^  saved\|dismissed"; }
# the steps hold the plugin JARs of the day they were made: swap in the ones that were built now, then start
on() { "$SHOT_ROOT/bin/restore.sh" "$1" --no-start >/dev/null; "$SHOT_ROOT/bin/refresh-plugins.sh" >/dev/null; "$SHOT_ROOT/bin/start-app.sh" >/dev/null; curl -s -X POST "localhost:$SHOT_LLM_PORT/v1/_reset" >/dev/null; }

on 13-db-backup
run shoot-admin.mjs
run shoot-workspace.mjs
run shoot-book.mjs
run shoot-book-extra.mjs
run shoot-lorebook-tab.mjs
run shoot-phone.mjs
# these change the data: every one on a fresh copy
for part in language quick-start context-warning verification; do
  on 13-db-backup
  run shoot-extra.mjs --only $part
done
on 13-db-backup
run shoot-commands.mjs                           # /take-backup adds a backup to the book: a copy, discarded
on 13-db-backup
run shoot-summaries-transfer.mjs                  # exports the summaries and chooses the edited file in the import window, nothing is imported: a copy, discarded
on 13-db-backup
run shoot-search-replace.mjs                     # looks only, but leaves the workspace on the Lorebooks tab: a copy, discarded
on 13-db-backup
run shoot-help.mjs                               # chooses the model of the help assistant (installation wide), a permission for the administrator: a copy, discarded
on 13-db-backup
run shoot-permissions.mjs                        # changes the permissions of jana: a copy, discarded
on 13-db-backup
run plugin-googlegenai.mjs                       # installs the Gemini plugin: a copy, discarded
on 13-db-backup
run plugin-stconverter.mjs                         # a chat uploaded to the converter and the turns the fake model prepares: a copy, discarded
on 13-db-backup
run plugin-manga.mjs                              # a manga with a section (script and tags from the fake model): a copy, discarded
on 13-db-backup
run shoot-features.mjs                            # annotations, redraft, merge, shortcuts, the light theme...: a copy, discarded
on 13-db-backup
run plugin-anthropic.mjs                          # installs the Anthropic plugin and adds a Claude provider: a copy, discarded
on 13-db-backup
run plugin-grok.mjs                               # installs the Grok plugin and adds a Grok provider: a copy, discarded
on 13-db-backup
run shoot-platform.mjs                           # GPUs, API keys, phrase watch list: changes the data, a copy, discarded
on 13-db-backup
run shoot-folders.mjs                             # folders made through the UI, the book moved into one, the phone list, the assistant with books: a copy, discarded
on 13-db-backup
run shoot-history.mjs                             # changes the last part (edits, a redraft), names a version: a copy, discarded
on 13-db-backup
# the statistics of the dataset are one or two days: the application makes its tables (it was just started), then a year of history is
# written into them (bin/seed-statistics.py, the application stopped) and the daily goals are set by the flow
"$SHOT_ROOT/bin/stop-app.sh" >/dev/null
python3 bin/seed-statistics.py "$SHOT_HOME/.marginalia/marginalia.sqlite"
"$SHOT_ROOT/bin/start-app.sh" >/dev/null
run shoot-statistics.mjs                          # the goals in the Settings, the statistics windows (book, all books, phone): a copy, discarded
on 13-db-backup
run shoot-styles.mjs                              # imports the horror style, saves the settings of the administrator, picks a style for the story, the position of a picture: a copy, discarded
on 13-db-backup
run plugin-imagegenerator.mjs                     # installs the Image Generator, adds a backend (the fake model draws one fixed picture), makes an image of the last part: a copy, discarded
on 13-db-backup
run shoot-lorebook-editor.mjs                    # the full-screen lorebook editor, nothing saved: a copy, discarded
on 13-db-backup
run shoot-short-version.mjs                       # a short version of an entry in the details, the draft of a model, the preview: a copy, discarded
on 13-db-backup
run shoot-storage-locations.mjs                   # Admin → Storage locations, nothing saved
run plugin-storyboard.mjs                         # installs Storyboard, a scene with script, cast and clips (queued answers): a copy, discarded
on 14-characters
run plugin-formsofaddress.mjs                     # installs Forms of Address, imports characters and fills in the matrix: a copy, discarded
on 13-db-backup
run shoot-lore-sections.mjs                       # a second section of an entry in the edit dialog and the full-screen editor, nothing saved: a copy, discarded
run shoot-agent-commands.mjs                      # Admin → Agent commands, the name generator checked for the lorebook agents
on 13-db-backup
run shoot-runs.mjs                                # the redraft window beside the story folded into the panel of the runs (the fake model answers slowly): a copy, discarded
on 13-db-backup
run shoot-books-extra.mjs                        # imports a lorebook with subbooks and a book from a zip: a copy, discarded
on 13-db-backup
run shoot-new.mjs                                 # installs three plugins, a generation, an edited part under a summary: a copy, discarded
on 22-arcoutline
run shoot-agents.mjs                             # four agents with runs (the fake model answers from its queue), three more books: a copy, discarded
on 22-arcoutline
run shoot-tabs.mjs                               # drags the sidebar tabs apart (saved with the book): a copy, discarded
on 22-arcoutline
run plugin-arcoutline-wizard.mjs                  # the plot wizard: a conversation, the planner tools, the approval, the summary (the fake model answers from its queue): a copy, discarded
# the red bar for invalid extensions: the Author's Note JAR is replaced by the broken one and its report is deleted, so that the
# application verifies it again at the start
on 13-db-backup
"$SHOT_ROOT/bin/stop-app.sh" >/dev/null
# the installed JAR keeps its name (with the version), its content is replaced
installed=$(ls "$SHOT_HOME"/.marginalia/extensions/authorsnote-*.jar | head -1)
cp out/broken/authorsnote.jar "$installed"
rm -f "${installed%.jar}.valid"
"$SHOT_ROOT/bin/start-app.sh" >/dev/null
run shoot-invalid-extensions.mjs                  # a copy, discarded
# plugin screens
on 21-chaptermarker
run shoot-plugin-characters.mjs
on 21-chaptermarker
run shoot-plugin-reviewer-thread.mjs               # the thread is kept with the part: a copy, discarded
on 21-chaptermarker                                # the sidebar width of the Characters flow is saved with the book: the other flows click on the menu below the story
run plugin-instructionexporter.mjs
run shoot-export.mjs
run plugin-chinese.mjs
# plugins the steps do not hold: the JAR is copied into the restored copy before the application starts
with() {
  "$SHOT_ROOT/bin/restore.sh" "$2" --no-start >/dev/null
  cp "$REPO_ROOT/marginalia/plugins/$1/target/$1-"*.jar "$SHOT_HOME/.marginalia/extensions/"
  "$SHOT_ROOT/bin/refresh-plugins.sh" >/dev/null; "$SHOT_ROOT/bin/start-app.sh" >/dev/null
  curl -s -X POST "localhost:$SHOT_LLM_PORT/v1/_reset" >/dev/null
}
with knowledge-tracker 23-betareaders
run shoot-plugin-knowledgetracker.mjs
with knowledge-tracker 23-betareaders
run shoot-plugin-knowledgetracker-review.mjs
with state-tracker 23-betareaders
run shoot-plugin-statetracker.mjs
with story-notes 23-betareaders
run plugin-storynotes.mjs                           # four pages of the Notes tab, the plot wizard adds to one: a copy, discarded
with lore-updater 21-chaptermarker
run shoot-plugin-loreupdater.mjs
on 13-db-backup
run plugin-audiobook.mjs                          # installs the Audiobook: a copy, discarded
"$SHOT_ROOT/bin/shoot-conlang.sh"
"$SHOT_ROOT/bin/shoot-reallang.sh"
"$SHOT_ROOT/bin/shoot-jobs.sh"
echo "=== annotated UI maps"
SP="${PILLOW_PATH:-$SHOT_ROOT/.run/pil}"
[ -d "$SP" ] || python3 -m pip install --quiet --target "$SP" pillow
# Pillow is built for one version of Python: take the first python3 that can load the one in the folder
PY=python3; for p in $(which -a python3); do PYTHONPATH="$SP" "$p" -c 'from PIL import Image' 2>/dev/null && { PY="$p"; break; }; done
mkdir -p out/maps && cp out/dev-ui-map-workspace-not-annotated.png out/dev-ui-map-book-not-annotated.png out/maps/ \
  && PYTHONPATH="$SP" "$PY" ../tools/annotate_ui_maps.py --images out/maps \
  && cp out/maps/dev-ui-map-workspace.png out/maps/dev-ui-map-book.png out/
on 21-chaptermarker
echo done
