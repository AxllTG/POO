#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
bash .tools/apache-maven-3.9.6/bin/mvn compile exec:java -Dapp.ui.type=CLI "$@"
