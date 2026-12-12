---
agent: build-engineer
description: Оркестратор — повний сценарій git-init → create-project → create-build → create-actions → check.
---

# /init (orchestrator)

Діяти як агент `build-engineer`.

**Передумови (перевірити перед стартом):** `git --version`, `java -version` (17+), `mvn -v` (3.9+).
Якщо чогось бракує — зупинитись: `INIT ABORTED: відсутній <інструмент>`.

**Порядок кроків:**
| Крок | Command | Вхід від попереднього кроку | Вихід |
|---|---|---|---|
| 1 | `/git-init` | — | репозиторій, `.gitignore` |
| 2 | `/create-project` | корінь репозиторію | `App.java`, `README.md` |
| 3 | `/create-build` | шлях `App.java`, пакет | `pom.xml`, тест, `ci.sh/.bat`, `build/hello.jar` |
| 4 | `/create-actions` | робочі `ci.sh/.bat` | `ci.yml` |
| 5 | `/check` | усі файли | `CHECK PASSED` / `CHECK FAILED` |

**Правила:**
1. Після кожного кроку перевірити його власну умову перевірки. Якщо вона не виконана — **зупинитись**,
   вивести `INIT FAILED at step N (<command>): <причина>` і не переходити далі.
2. Повторний запуск `/init` не перезаписує вже правильні файли й не дублює конфігурацію (ідемпотентність).
3. Не робити commit/push автоматично — запропонувати користувачу команди `git add` / `git commit`.
4. Успіх оголошується **лише** якщо крок 5 повернув `CHECK PASSED`.

**Фінальний звіт:** список створених/пропущених файлів по кроках + таблиця `/check`.
