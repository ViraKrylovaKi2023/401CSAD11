---
name: project-scaffold
description: Створення мінімального Hello World-проєкту на Java (структура каталогів, вихідний файл, README, .gitignore).
---

# Skill: project-scaffold

## Коли застосовувати
На початку роботи в порожньому або новому репозиторії, а також під час повторного запуску,
щоб доповнити відсутні файли структури.

## Вхідні дані
| Параметр | Приклад |
|---|---|
| `language` | `java` |
| `project_name` | `401CSAD11` |
| `package` | `ua.lpnu.hello` |
| `author` | `Крилова Віра Сергіївна, КІ-401` |

## Результат (файли)
- `src/ua/lpnu/hello/App.java` — клас `App` з методами `greeting()`, `add(int,int)`, `main()`;
- `tests/` — порожній каталог для тестів (заповнює skill build-and-test);
- `docs/` — каталог документації;
- `README.md` — ПІП, група, варіант, опис, запуск агента;
- `.gitignore` — `build/`, `target/`, IDE, секрети (`.env`, `*.key`, `*.pem`), `*.log`.

## Кроки
1. Створити каталоги `src/ua/lpnu/hello`, `tests/ua/lpnu/hello`, `docs`, якщо їх немає.
2. Створити `App.java`, якщо файлу немає. `main` друкує `Hello, World!`.
3. Створити або доповнити `.gitignore` (додавати лише відсутні рядки).
4. Створити `README.md`, якщо його немає.

## Перевірка
```bash
test -f src/ua/lpnu/hello/App.java
grep -q "Hello, World!" src/ua/lpnu/hello/App.java
grep -qx "build/" .gitignore
```
Команда запуску (після складання): `java -jar build/hello.jar`.

## Приклад
Вхід: `language=java, project_name=401CSAD11`.
Очікуваний результат: 4 файли/каталоги вище, перевірки повертають код 0.

## Типовий сценарій помилки
`App.java` створено в `src/main/java/...` (стандартний макет Maven), а `pom.xml` очікує `src/`.
Дія: не дублювати файл; перенести його в `src/ua/lpnu/hello/` або узгодити `<sourceDirectory>` і повідомити користувача.
