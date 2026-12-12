---
agent: build-engineer
description: Створити конфігурацію складання Maven, тестову функцію, юніт-тест і ci-скрипти через skill build-and-test.
---

# /create-build

Діяти як агент `build-engineer`. Застосувати skill `.github/skills/build-and-test/SKILL.md`
(підкоманди build-config → test-function → unit-test → ci-scripts).

**Передумови:** існує `src/ua/lpnu/hello/App.java`; встановлено JDK 17+ і Maven 3.9+.

**Дії:**
1. Створити `pom.xml`, якщо його немає; якщо є — додати лише відсутні елементи (без дублювання залежностей).
2. Переконатися, що `App.add(int,int)` існує.
3. Створити `tests/ua/lpnu/hello/AppTest.java` з тестом `BasicAddition`.
4. Створити `ci.sh` і `ci.bat`.
5. Запустити `./ci.sh` (або `ci.bat` на Windows).

**Очікувані файли:** `pom.xml`, `tests/ua/lpnu/hello/AppTest.java`, `ci.sh`, `ci.bat`, після запуску `build/hello.jar`.

**Перевірка:** `mvn -B verify` → `BUILD SUCCESS`, `Tests run: 2, Failures: 0`.

**Повідомлення про помилку:** `CREATE-BUILD FAILED: <фрагмент виводу Maven>`. Тести не вимикати.
