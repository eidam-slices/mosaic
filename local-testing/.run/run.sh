#!/bin/bash

MODULE_NAME="local-testing"

./gradlew :$MODULE_NAME:installDist --console=rich 2>/dev/null

# exit if build failed
if [ $? -ne 0 ]; then
  exit 1
fi


clear # clear previous output

# run application
./$MODULE_NAME/build/install/$MODULE_NAME/bin/$MODULE_NAME
