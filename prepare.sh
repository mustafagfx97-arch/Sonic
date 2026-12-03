#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p app/libs app/src/main/assets
if [ ! -s app/libs/spotify-app-remote-release-0.8.0.aar ]; then
 curl --fail --location --retry 2 'https://raw.githubusercontent.com/spotify/android-sdk/v0.8.0-appremote_v2.1.0-auth/app-remote-lib/spotify-app-remote-release-0.8.0.aar' -o app/libs/spotify-app-remote-release-0.8.0.aar
fi
if [ ! -f app/src/main/assets/model/am/final.mdl ]; then
 tmp=$(mktemp -d); trap 'rm -rf "$tmp"' EXIT
 curl --fail --location --retry 2 'https://alphacephei.com/vosk/models/vosk-model-small-en-us-0.15.zip' -o "$tmp/model.zip"
 unzip -q "$tmp/model.zip" -d "$tmp"
 mv "$tmp/vosk-model-small-en-us-0.15" app/src/main/assets/model
 printf 'sonic-en-us-0.15-v1\n' > app/src/main/assets/model/uuid
fi
