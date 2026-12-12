#!/usr/bin/env bash
# Складання та тестування (Linux / macOS). Викликається з .github/workflows/ci.yml
set -euo pipefail
cd "$(dirname "$0")"

echo "== Configure: перевірка інструментів =="
java -version
mvn -v

echo "== Build + Test =="
mvn -B -ntp clean verify

echo "== Run: build/hello.jar =="
java -jar build/hello.jar

echo "CI OK"
