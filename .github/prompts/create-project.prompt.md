---
agent: build-engineer
description: Створити початковий Hello World-проєкт на Java через skill project-scaffold.
---

# /create-project

Діяти як агент `build-engineer`. Застосувати skill `.github/skills/project-scaffold/SKILL.md`.

**Вхід:** `language=java`, `project_name=401CSAD11`, `package=ua.lpnu.hello`, `author="Крилова Віра Сергіївна, КІ-401"`.

**Передумови:** виконано `/git-init`.

**Дії:** виконати кроки skill; існуючі файли, що відповідають вимогам, не перезаписувати.

**Очікувані файли:** `src/ua/lpnu/hello/App.java`, `README.md`, `.gitignore`, каталоги `tests/`, `docs/`.

**Перевірка:** `test -f src/ua/lpnu/hello/App.java && grep -q "Hello, World!" src/ua/lpnu/hello/App.java`.

**Повідомлення про помилку:** `CREATE-PROJECT FAILED: <файл> відсутній / не містить Hello, World!`.
