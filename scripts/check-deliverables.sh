#!/bin/bash

# Smart Dormitory — M5 deliverables тексеру

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT_DIR" || exit 1

ERRORS=0

echo "===================================="
echo " Smart Dormitory M5 тексеру"
echo "===================================="

# README
if [ -f "README.md" ]; then
    echo "[OK] README.md табылды"
else
    echo "[ERROR] README.md жоқ"
    ERRORS=$((ERRORS + 1))
fi

# Pattern Register
if [ -f "docs/PATTERN_REGISTER.md" ]; then
    echo "[OK] PATTERN_REGISTER.md табылды"
else
    echo "[ERROR] PATTERN_REGISTER.md жоқ"
    ERRORS=$((ERRORS + 1))
fi

# ADR құжаттары
ADR_COUNT=$(find docs/adr -maxdepth 1 -name "*.md" -type f 2>/dev/null | wc -l)

if [ "$ADR_COUNT" -ge 5 ]; then
    echo "[OK] ADR құжаттары: $ADR_COUNT"
else
    echo "[ERROR] ADR құжаттары жеткіліксіз: $ADR_COUNT / 5"
    ERRORS=$((ERRORS + 1))
fi

# Reflection құжаттары
REFLECTION_COUNT=$(find docs -maxdepth 1 -name "reflection-*.md" -type f 2>/dev/null | wc -l)

if [ "$REFLECTION_COUNT" -ge 3 ]; then
    echo "[OK] Reflection құжаттары: $REFLECTION_COUNT"
else
    echo "[ERROR] Reflection құжаттары жеткіліксіз: $REFLECTION_COUNT / 3"
    ERRORS=$((ERRORS + 1))
fi

# Release notes
if [ -f "docs/RELEASE_NOTES_v1.0.md" ]; then
    echo "[OK] Release notes табылды"
else
    echo "[ERROR] docs/RELEASE_NOTES_v1.0.md жоқ"
    ERRORS=$((ERRORS + 1))
fi

# Git tag
if git rev-parse -q --verify "refs/tags/v1.0" >/dev/null; then
    echo "[OK] v1.0 Git tag табылды"
else
    echo "[ERROR] v1.0 Git tag жоқ"
    ERRORS=$((ERRORS + 1))
fi

echo "===================================="

if [ "$ERRORS" -eq 0 ]; then
    echo "SUCCESS: Барлық M5 талаптары орындалды!"
    exit 0
else
    echo "FAILED: $ERRORS талап орындалмаған."
    exit 1
fi