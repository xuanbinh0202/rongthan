#!/usr/bin/env bash
set -e
cd "$(dirname "$0")/.."
OUT="../RongThanClient_PROTECTED"
KEY="doi-key-release-cua-ban"
python3 tools/protect_client.py --output "$OUT" --key "$KEY"
