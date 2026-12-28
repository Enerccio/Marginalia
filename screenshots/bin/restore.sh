#!/bin/bash
. "$(dirname "$0")/env.sh"
name="$1"; [ -z "$name" ] && { echo "usage: restore.sh <name>"; ls "$SHOT_ROOT/steps"; exit 2; }
[ -f "$SHOT_ROOT/steps/$name.tar.gz" ] || { echo "no such step: $name"; ls "$SHOT_ROOT/steps"; exit 1; }
"$SHOT_ROOT/bin/stop-app.sh"
rm -rf "$SHOT_HOME/.marginalia"
tar -C "$SHOT_HOME" --exclude="._*" -xzf "$SHOT_ROOT/steps/$name.tar.gz"
# the providers of the fake model name the port the step was made with
db="$SHOT_HOME/.marginalia/marginalia.sqlite"
[ ! -f "$db" ] || sqlite3 "$db" "UPDATE ais_openaicompat SET uri = 'http://localhost:$SHOT_LLM_PORT/v1' WHERE uri LIKE 'http://localhost:%/v1'" || exit 1
echo "restored $name"
[ "$2" = "--no-start" ] || "$SHOT_ROOT/bin/start-app.sh"
