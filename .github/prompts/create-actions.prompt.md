---
agent: build-engineer
description: Створити CI workflow GitHub Actions (Windows, Linux, macOS) через skill github-actions.
---

# /create-actions

Діяти як агент `build-engineer`. Застосувати skill `.github/skills/github-actions/SKILL.md`.

**Передумови:** існують і працюють `ci.sh` та `ci.bat`.

**Дії:** створити `.github/workflows/ci.yml` (одна job, matrix з 3 ОС, кроки checkout → setup-java → ci-скрипт → upload-artifact).
Якщо файл існує — не додавати другу job, а оновити існуючу.

**Очікувані файли:** `.github/workflows/ci.yml`.

**Перевірка:** YAML парситься; matrix містить `ubuntu-latest`, `windows-latest`, `macos-latest`; у файлі немає прямого виклику `mvn`.

**Повідомлення про помилку:** `CREATE-ACTIONS FAILED: <невалідний YAML / відсутня ОС>`.
