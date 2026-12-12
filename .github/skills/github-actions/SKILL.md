---
name: github-actions
description: Створення .github/workflows/ci.yml з матрицею Windows / Linux / macOS, що викликає ci.sh або ci.bat.
---

# Skill: github-actions

## Коли застосовувати
Коли локальне складання (`ci.sh` / `ci.bat`) вже працює і потрібна автоматична перевірка в GitHub.

## Вхідні дані
| Параметр | Приклад |
|---|---|
| `branches` | `develop`, `master` |
| `os_matrix` | `ubuntu-latest`, `windows-latest`, `macos-latest` |
| `java_version` | `17` |

## Результат
`.github/workflows/ci.yml`:
- тригери: `push` (develop, master, feature/**) і `pull_request` (develop, master);
- **одна** job `build` зі `strategy.matrix.os` і `fail-fast: false`;
- кроки: `actions/checkout@v4` → `actions/setup-java@v4` (конфігурація) → **лише виклик** `ci.sh` (Linux/macOS) або `ci.bat` (Windows) → завантаження `build/hello.jar` і звітів тестів як artifacts;
- `permissions: contents: read`, без секретів.

## Перевірка
```bash
python3 -c "import yaml;d=yaml.safe_load(open('.github/workflows/ci.yml'));print(d['jobs']['build']['strategy']['matrix']['os'])"
grep -q "ci.sh" .github/workflows/ci.yml && grep -q "ci.bat" .github/workflows/ci.yml
! grep -q "mvn " .github/workflows/ci.yml   # mvn викликається лише зі скриптів
```
У GitHub: вкладка **Actions** → 3 зелені jobs.

## Приклад
Вхід: матриця з 3 ОС. Очікувано: 3 jobs `build-test (ubuntu-latest|windows-latest|macos-latest)`, кожна з artifact `hello-<os>`.

## Типовий сценарій помилки
На Linux/macOS: `Permission denied: ./ci.sh` — файл без біта виконання.
Дія: у workflow перед запуском `chmod +x ./ci.sh` (або `git update-index --chmod=+x ci.sh`).
На Windows: крок падає через кирилицю в `ci.bat` — тримати `ci.bat` в ASCII.
