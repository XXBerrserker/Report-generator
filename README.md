# Report Generator

Учебный проект по курсу **АИП (Алгоритмы и паттерны проектирования)**, 2 курс.  
Система генерации отчётов с гибкой структурой, поддержкой экспорта в разные форматы, элементами оформления и кэшированием результатов.

---

## Паттерны проектирования

| Паттерн | Реализация | Назначение |
|---|---|---|
| **Template Method** | `ReportGenerator` → `StandardReportGenerator`, `SummaryReportGenerator` | Фиксирует порядок шагов генерации: `prepareData → format → export → notify` |
| **Strategy** | `ExportStrategy` → `HtmlExportStrategy`, `PdfExportStrategy`, `ExcelExportStrategy` | Выбор формата экспорта без изменения генератора |
| **Composite** | `ReportComponent` → `Report → Section → Table / Chart / Text` | Иерархическая структура элементов отчёта |
| **Decorator** | `ReportDecorator` → `HeaderDecorator`, `WatermarkDecorator`, `PaginationDecorator` | Добавление оформления без создания подклассов |
| **Proxy** | `LazyReportDataProxy` над `RealReportDataLoader` | Ленивая загрузка секций с внутренним кэшированием |

---

## Структура проекта

```
├── src/com/reportgenerator/
│   ├── entity/          # POJO-сущности: ReportData, SectionData, ReportConfig
│   ├── composite/       # Паттерн Composite: Report, Section, Table, Chart, Text
│   ├── strategy/        # Паттерн Strategy: Html/Pdf/ExcelExportStrategy
│   ├── decorator/       # Паттерн Decorator: Header/Watermark/PaginationDecorator
│   ├── template/        # Паттерн Template Method: Standard/SummaryReportGenerator
│   ├── proxy/           # Паттерн Proxy: LazyReportDataProxy, RealReportDataLoader
│   ├── cache/           # ReportCache — кэш финальных результатов
│   ├── validator/       # Валидаторы входных данных и entity-объектов
│   ├── exception/       # Собственные исключения
│   ├── reader/          # Чтение .txt файлов через Java 8 Files.lines()
│   └── Main.java
├── data/
│   ├── reports.txt      # Конфигурации отчётов (содержит заведомо невалидные строки)
│   ├── sections.txt     # Данные секций (содержит заведомо невалидные строки)
│   └── configs.txt      # Настройки экспорта и декораторов
└── test/com/reportgenerator/
    ├── CompositeTest.java
    ├── StrategyTest.java
    ├── DecoratorTest.java
    ├── ValidatorTest.java
    ├── CacheTest.java
    ├── ProxyTest.java
    ├── TemplateMethodTest.java
    └── ReaderTest.java
```

---

## Требования

- **Java 8+**
- Сборщик не требуется — чистый `javac`

---

## Запуск

### Компиляция

```bash
mkdir -p out

# Исходники
find src -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d out

# Тесты
find test -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -cp out -d out
```

### Запуск приложения

```bash
java -cp out com.reportgenerator.Main
```

### Запуск тестов

```bash
java -cp out com.reportgenerator.CompositeTest
java -cp out com.reportgenerator.StrategyTest
java -cp out com.reportgenerator.DecoratorTest
java -cp out com.reportgenerator.ValidatorTest
java -cp out com.reportgenerator.CacheTest
java -cp out com.reportgenerator.ProxyTest
java -cp out com.reportgenerator.TemplateMethodTest
java -cp out com.reportgenerator.ReaderTest
```

Или все сразу:

```bash
for cls in CompositeTest StrategyTest DecoratorTest ValidatorTest CacheTest ProxyTest TemplateMethodTest ReaderTest; do
  echo "--- $cls ---"
  java -cp out com.reportgenerator.$cls
done
```

---

## Пример вывода

```
=== Loading data files ===
[SKIP] Invalid report line: "INVALID_LINE_WITHOUT_SEMICOLONS" -> Expected 4 fields, got 1
[SKIP] Invalid report line: "-5;Отчёт с отрицательным id;..." -> id must be positive

=== Loaded reports: 4 ===
  ReportData{id=1, title='Квартальный отчёт', author='Иванов И.И.', creationDate=2024-01-15}
  ...

--- Квартальный отчёт [HTML] ---
<!DOCTYPE html>
<html>
<body>
*** CONFIDENTIAL ***
╔══════════════════════════════════════╗
║ Report : Квартальный отчёт
║ Author : Иванов И.И.
║ Date   : 2024-01-15
╚══════════════════════════════════════╝
...
*** CONFIDENTIAL ***
</body>
</html>

[CACHE HIT] 1_HTML   ← повторный запрос возвращается из кэша
```

---

## Формат входных файлов

Файлы читаются из каталога `data/`. Поля разделяются символом `;`.  
Невалидные строки пропускаются автоматически с выводом в `System.err`.

**`reports.txt`** — `id;title;author;date(yyyy-MM-dd)`
```
1;Квартальный отчёт;Иванов И.И.;2024-01-15
INVALID_LINE
2;Годовой отчёт;Петров П.П.;2024-12-31
```

**`sections.txt`** — `id;reportId;title;type(TABLE|CHART|TEXT);content`
```
1;1;Финансовые показатели;TABLE;Доход|500000
2;1;Динамика продаж;CHART;Q1:120 Q2:145
BROKEN_LINE
```

**`configs.txt`** — `reportId;format(PDF|EXCEL|HTML);decorators(HEADER,WATERMARK,PAGINATION)`
```
1;HTML;HEADER,WATERMARK
2;PDF;HEADER,PAGINATION
3;EXCEL;HEADER
```

---

## Требования задания

- Entity-классы не содержат бизнес-логики
- `toString()`, `equals()`, `hashCode()` переопределены вручную (без `Objects`)
- Чтение файлов — только Java 8+ (`Files.lines()`)
- Невалидные строки пропускаются, приложение продолжает работу
- Все классы организованы по пакетам
- Используются собственные классы исключений
- Разработаны классы-валидаторы

---

## Автор

2 курс, Java — АИП, Задание №8
