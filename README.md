# 401CSAD11 — AI-агент для автоматизації розробки та CI/CD

**Студентка:** Крилова Віра Сергіївна
**Група:** КІ-401
**Дисципліна:** АПКС, лабораторна робота №1
**Варіант:** 11 → варіант 5 таблиці (Java + Maven + JUnit)

## Опис
Репозиторій містить AI-агента `build-engineer` (manifest, 3 skills, 6 commands з оркестратором `init`)
і згенерований ним кросплатформний проєкт **Hello World** на Java з юніт-тестом `BasicAddition`
та CI у GitHub Actions для Windows, Linux і macOS.

## Структура
```
.github/agents/build-engineer.agent.md   # manifest агента
.github/skills/*/SKILL.md                # project-scaffold, build-and-test, github-actions
.github/prompts/*.prompt.md              # git-init, create-project, create-build, create-actions, check, init
.github/workflows/ci.yml                 # CI: matrix ubuntu / windows / macos
src/ua/lpnu/hello/App.java               # застосунок
tests/ua/lpnu/hello/AppTest.java         # юніт-тести
pom.xml, ci.sh, ci.bat                   # складання
docs/                                    # architecture.md, usage.md, ai-log.md
```

## Запуск агента (VS Code + GitHub Copilot Chat)
1. Відкрити репозиторій у VS Code, відкрити Copilot Chat у режимі **Agent**.
2. Обрати агента `build-engineer` і ввести `/init` — буде виконано весь сценарій.
3. Окремі операції: `/git-init`, `/create-project`, `/create-build`, `/create-actions`, `/check`.

## Складання і запуск проєкту
Потрібні JDK 17+ і Maven 3.9+.
```bash
./ci.sh            # Linux / macOS
ci.bat             # Windows
java -jar build/hello.jar
```
Детальніше — `docs/usage.md`.
