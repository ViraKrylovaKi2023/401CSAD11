# Інструкція використання

## 1. Запуск агента
Вимоги: VS Code, розширення GitHub Copilot + Copilot Chat, увімкнений режим Agent.

```
Copilot Chat → режим Agent → агент build-engineer
/init                 # повний сценарій
/check                # лише перевірка, нічого не змінює
```
Окремі команди: `/git-init`, `/create-project`, `/create-build`, `/create-actions`.

## 2. Локальна перевірка
Вимоги: JDK 17+, Maven 3.9+.

Linux / macOS:
```bash
chmod +x ci.sh
./ci.sh
```
Windows:
```bat
ci.bat
```
Очікуваний вивід:
```
Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
Hello, World!
2 + 3 = 5
CI OK
```
Перевірка, що `build/` не потрапляє в Git:
```bash
git check-ignore build     # виводить: build
git ls-files build         # порожньо
```

## 3. Запуск зібраного застосунку
```bash
java -jar build/hello.jar
```
Готовий `hello.jar` для кожної ОС також доступний в artifacts запуску GitHub Actions (`hello-<os>`).

## 4. Перевірка реакції на зламаний тест
Змінити в `App.add` `a + b` на `a - b` і запустити `./ci.sh` — складання падає:
```
BasicAddition(ua.lpnu.hello.AppTest) expected:<5> but was:<-1>
Tests run: 2, Failures: 1
```
