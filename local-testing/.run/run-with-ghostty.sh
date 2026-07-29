#!/bin/bash

if [ -z "$1" ]; then
  echo "Error: No command provided to run with ghostty"
  exit 1
fi

CMD="$1"
PROJECT_DIR="$(pwd)"

exec /Applications/Ghostty.app/Contents/MacOS/ghostty -e fish -c "cd '$PROJECT_DIR'; and $CMD; exec fish"