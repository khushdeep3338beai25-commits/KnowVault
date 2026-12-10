#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
if [ ! -f config.properties ]; then echo 'Copy config.example.properties to config.properties and set your MySQL credentials.'; exit 1; fi
if [ -f dist/KnowVault.jar ]; then java -jar dist/KnowVault.jar
elif command -v mvn >/dev/null 2>&1; then mvn -q exec:java
else ./mvnw -q exec:java; fi
