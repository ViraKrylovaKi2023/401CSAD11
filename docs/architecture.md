# Архітектура AI-агента build-engineer

## Яку проблему вирішує агент
Створення нового проєкту вимагає однакових повторюваних дій: структура каталогів, система складання,
тести, `.gitignore`, CI для трьох ОС. Агент виконує їх за узгодженим процесом, перевіряє результат
після кожного кроку і не оголошує успіх без проходження перевірок.

## Компоненти
| Компонент | Файл | Роль |
|---|---|---|
| Manifest | `.github/agents/build-engineer.agent.md` | роль, межі, правила, заборони, критерії завершення |
| Skill | `.github/skills/project-scaffold/SKILL.md` | структура, `App.java`, README, `.gitignore` |
| Skill | `.github/skills/build-and-test/SKILL.md` | `pom.xml`, `add()`, `AppTest`, `ci.sh`/`ci.bat` |
| Skill | `.github/skills/github-actions/SKILL.md` | `ci.yml` з матрицею ОС |
| Command | `.github/prompts/git-init.prompt.md` | репозиторій + `.gitignore` |
| Command | `.github/prompts/create-project.prompt.md` | → skill project-scaffold |
| Command | `.github/prompts/create-build.prompt.md` | → skill build-and-test |
| Command | `.github/prompts/create-actions.prompt.md` | → skill github-actions |
| Command | `.github/prompts/check.prompt.md` | read-only перевірка (9 пунктів) |
| Orchestrator | `.github/prompts/init.prompt.md` | git-init → create-project → create-build → create-actions → check |

## Відповідність рекомендованій структурі
Використано формат GitHub Copilot для VS Code: агенти — `.github/agents/*.agent.md`,
commands — prompt-файли `.github/prompts/*.prompt.md` (викликаються як `/назва`),
skills — `.github/skills/<name>/SKILL.md`. Замість `CMakeLists.txt` (варіант C++) використано `pom.xml` (варіант Java/Maven).
Maven налаштовано на каталоги `src/`, `tests/` і каталог складання `build/`, щоб зберегти рекомендовану структуру.

## Потік даних між етапами
```
git-init ──(корінь репо, .gitignore)──► create-project ──(App.java, пакет)──► create-build
   ──(pom.xml, ci.sh/ci.bat, build/hello.jar)──► create-actions ──(ci.yml)──► check ──► CHECK PASSED / FAILED
```

## Обробка помилок оркестратором
- перед стартом перевіряються `git`, `java`, `mvn`; за відсутності — `INIT ABORTED`;
- після кожного кроку виконується його умова перевірки; при невдачі — `INIT FAILED at step N` і зупинка;
- тести не можна вимикати, щоб складання «пройшло»;
- успіх оголошується лише після `CHECK PASSED`;
- ідемпотентність: існуючі коректні файли не перезаписуються, конфігурація не дублюється;
- commit/push агент не виконує — лише пропонує команди.
