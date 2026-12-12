---
agent: build-engineer
description: Перевірити Git-репозиторій, створити/оновити .gitignore, показати стан Git.
---

# /git-init

Діяти як агент `build-engineer` (`.github/agents/build-engineer.agent.md`).

**Передумови:** встановлено `git`; поточний каталог — корінь проєкту.

**Дії:**
1. `git rev-parse --is-inside-work-tree`. Якщо не репозиторій — `git init -b develop`. Якщо репозиторій вже є — нічого не ініціалізувати повторно.
2. Створити `.gitignore` або дописати лише відсутні рядки: `build/`, `target/`, `.idea/`, `*.iml`, `.env`, `*.key`, `*.pem`, `*.log`.
3. Показати `git status --short` і `git branch --show-current`.

**Очікувані файли:** `.gitignore`.

**Перевірка:** `git check-ignore -q build/x && echo OK`.

**Повідомлення про помилку:** `GIT-INIT FAILED: <причина>` (наприклад, `git не знайдено в PATH`). Не виконувати `reset`, `clean`, `push --force`.
