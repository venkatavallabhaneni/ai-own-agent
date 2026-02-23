#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${1:-http://localhost:8080}"
PROMPT="${2:-Check service health for billing}"

curl -sS -X POST "${BASE_URL}/agent/run" \
  -H "Content-Type: application/json" \
  -d "{\"prompt\":\"${PROMPT}\"}" | cat

echo
