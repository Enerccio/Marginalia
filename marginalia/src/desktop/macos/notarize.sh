#!/usr/bin/env bash
# Notarizes signed .dmg files with Apple and staples the ticket to them, so Gatekeeper opens them without asking:
#   notarize.sh <file.dmg>...
# The credentials of notarytool come from the environment, one of:
#   NOTARY_PROFILE                                a profile saved with `xcrun notarytool store-credentials`
#                                                 (NOTARY_KEYCHAIN: the keychain it is in, when not the default one)
#   NOTARY_KEY, NOTARY_KEY_ID, NOTARY_ISSUER      an App Store Connect API key: the .p8 file, its key id, the issuer id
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

for dmg in "$@"; do
  echo "notarize: submitting $(basename "$dmg")"
  result=$(xcrun notarytool submit "$dmg" "${auth[@]}" --wait --timeout 1h --output-format json)
  id=$(printf '%s' "$result" | /usr/bin/python3 -c 'import json,sys; print(json.load(sys.stdin).get("id", ""))')
  status=$(printf '%s' "$result" | /usr/bin/python3 -c 'import json,sys; print(json.load(sys.stdin).get("status", ""))')
  echo "notarize: $(basename "$dmg"): $status (submission $id)"
  if [ "$status" != "Accepted" ]; then
    # the log names every file Apple refused and why
    [ -n "$id" ] && xcrun notarytool log "$id" "${auth[@]}" || true
    exit 1
  fi
  xcrun stapler staple "$dmg"
  xcrun stapler validate "$dmg"
done
