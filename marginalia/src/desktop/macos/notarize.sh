#!/usr/bin/env bash
# Notarizes signed .dmg files with Apple and staples the ticket to them, so Gatekeeper opens them without asking:
#   notarize.sh <file.dmg>...
# The credentials of notarytool come from the environment, one of:
#   NOTARY_PROFILE                                a profile saved with `xcrun notarytool store-credentials`
#                                                 (NOTARY_KEYCHAIN: the keychain it is in, when not the default one)
#   NOTARY_KEY, NOTARY_KEY_ID, NOTARY_ISSUER      an App Store Connect API key: the .p8 file, its key id, the issuer id
# NOTARY_TIMEOUT: how long to wait for Apple (default 2h; usually minutes, the first submissions of a team can take hours).
# All the files are submitted first, so Apple checks them at the same time, then each is waited for and stapled.
set -euo pipefail

if [ -n "${NOTARY_PROFILE:-}" ]; then
  auth=(--keychain-profile "$NOTARY_PROFILE")
  if [ -n "${NOTARY_KEYCHAIN:-}" ]; then
    auth+=(--keychain "$NOTARY_KEYCHAIN")
  fi
elif [ -n "${NOTARY_KEY:-}" ] && [ -n "${NOTARY_KEY_ID:-}" ] && [ -n "${NOTARY_ISSUER:-}" ]; then
  auth=(--key "$NOTARY_KEY" --key-id "$NOTARY_KEY_ID" --issuer "$NOTARY_ISSUER")
else
  echo "notarize: set NOTARY_PROFILE, or NOTARY_KEY, NOTARY_KEY_ID and NOTARY_ISSUER" >&2
  exit 2
fi
timeout="${NOTARY_TIMEOUT:-2h}"

# json_field <name>: the field of the JSON object on stdin
json_field() {
  /usr/bin/python3 -c 'import json,sys; print(json.load(sys.stdin).get(sys.argv[1], ""))' "$1"
}

dmgs=("$@")
ids=()
for dmg in "${dmgs[@]}"; do
  result=$(xcrun notarytool submit "$dmg" "${auth[@]}" --output-format json)
  id=$(printf '%s' "$result" | json_field id)
  if [ -z "$id" ]; then
    echo "notarize: $(basename "$dmg") was not submitted: $result" >&2
    exit 1
  fi
  echo "notarize: $(basename "$dmg") submitted (submission $id)"
  ids+=("$id")
done

failed=0
for index in "${!ids[@]}"; do
  dmg="${dmgs[$index]}"
  id="${ids[$index]}"
  if ! xcrun notarytool wait "$id" "${auth[@]}" --timeout "$timeout" > /dev/null; then
    echo "notarize: $(basename "$dmg"): Apple did not finish within $timeout. Submission $id goes on;" \
      "xcrun notarytool info $id shows its state, and xcrun stapler staple on this same file works once it is accepted" >&2
    failed=1
    continue
  fi
  status=$(xcrun notarytool info "$id" "${auth[@]}" --output-format json | json_field status)
  echo "notarize: $(basename "$dmg"): $status (submission $id)"
  if [ "$status" != "Accepted" ]; then
    # the log names every file Apple refused and why
    xcrun notarytool log "$id" "${auth[@]}" || true
    failed=1
    continue
  fi
  xcrun stapler staple "$dmg"
  xcrun stapler validate "$dmg"
done
exit "$failed"
