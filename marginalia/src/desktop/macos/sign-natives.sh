#!/usr/bin/env bash
# Signs the macOS native libraries inside JARs and WARs (also JARs inside a WAR), in place:
#   sign-natives.sh <identity> <keychain or ""> <file or folder>...
# Apple's notary service looks into archives and refuses a bundle that carries an unsigned Mach-O file in one (SQLite,
# JNA, Brotli and Netty bring theirs). A JAR that is itself signed (META-INF/*.SF) is left alone: changing an entry
# would break its signature. Called by the desktop build (pom.xml, src/desktop/installer.xml) when it signs.
set -euo pipefail

identity="$1"
keychain="$2"
shift 2
codesign_args=(--force --options runtime --timestamp --sign "$identity")
if [ "$identity" = "-" ]; then
  # ad hoc, to try the script out: no timestamp
  codesign_args=(--force --options runtime --sign -)
fi
if [ -n "$keychain" ]; then
  codesign_args+=(--keychain "$keychain")
fi

signed=0

# sign_archive <absolute path>: signs the Mach-O entries of the archive and of the archives in it
sign_archive() {
  local archive="$1" work entry before
  local -a changed=()
  if unzip -Z1 "$archive" 2>/dev/null | grep -qE '^META-INF/[^/]+\.SF$'; then
    if unzip -Z1 "$archive" | grep -qE '\.(dylib|jnilib)$'; then
      echo "sign-natives: $(basename "$archive") is a signed JAR, its native libraries are left as they are" >&2
    fi
    return 0
  fi
  local entries
  entries=$(unzip -Z1 "$archive" 2>/dev/null | grep -E '\.(dylib|jnilib|so|jar)$' || true)
  [ -z "$entries" ] && return 0
  work=$(mktemp -d)
  while IFS= read -r entry; do
    case "$entry" in
      */) continue ;;
      *.jar)
        unzip -q -o "$archive" "$entry" -d "$work"
        before=$signed
        sign_archive "$work/$entry"
        if [ "$signed" -gt "$before" ]; then
          changed+=("$entry")
        fi
        ;;
      *)
        unzip -q -o "$archive" "$entry" -d "$work"
        if file -b "$work/$entry" | grep -q 'Mach-O'; then
          codesign "${codesign_args[@]}" "$work/$entry"
          changed+=("$entry")
          signed=$((signed + 1))
        fi
        ;;
    esac
  done <<< "$entries"
  if [ "${#changed[@]}" -gt 0 ]; then
    # zip replaces the entries of the same name and keeps the others
    (cd "$work" && zip -q "$archive" "${changed[@]}")
    echo "sign-natives: $(basename "$archive"): ${#changed[@]} entries signed"
  fi
  rm -rf "$work"
}

for target in "$@"; do
  if [ -d "$target" ]; then
    while IFS= read -r -d '' archive; do
      sign_archive "$(cd "$(dirname "$archive")" && pwd)/$(basename "$archive")"
    done < <(find "$target" -type f \( -name '*.jar' -o -name '*.war' \) -print0)
  elif [ -f "$target" ]; then
    sign_archive "$(cd "$(dirname "$target")" && pwd)/$(basename "$target")"
  fi
done
echo "sign-natives: $signed native libraries signed"
