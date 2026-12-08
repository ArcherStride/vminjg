#!/usr/bin/env bash
# 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh

# Cleans build files in a way that './gradlew clean' can only dream of.

# The location were this script can be found.
SCRIPT_PATH="$( cd -- "$(dirname "$0")" >/dev/null 2>&1 || exit ; pwd -P )"

{
  cd $SCRIPT_PATH/../..

  pkill -9 -f gradle

  rm -rvf ~/.gradle
  find . -name .gradle -exec rm -rvf {} \;
  find . -name build -exec rm -rvf {} \;
}
