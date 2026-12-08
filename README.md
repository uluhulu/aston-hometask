# aston-hometask

Учебное задание: неизменяемый (immutable) класс с полем изменяемого типа.

## Описание

- `MutableAddress` — изменяемый класс (поле `city`, есть сеттер).
- `ImmutablePerson` — неизменяемый класс с полями `name` и `address`. Поле `address` имеет изменяемый тип, поэтому оно защищено копированием.
- `App` — демонстрация: показывает, что состояние `ImmutablePerson` не меняется ни через исходный объект, ни через объект из геттера.

## Структура проекта

```
src/
└── ru/aston/hometask/
    ├── App.java
    ├── ImmutablePerson.java
    └── MutableAddress.java
```

## Применённые техники immutable

- Класс объявлен `final`.
- Все поля `private final`.
- Нет сеттеров.
- Защитная копия изменяемого поля в конструкторе.
- Защитная копия изменяемого поля в геттере.
- Конструктор копирования в `MutableAddress`.
- Проверки на `null` через `Objects.requireNonNull`.
- Переопределены `equals`, `hashCode`, `toString`.

## Запуск

Из корня проекта:

```bash
javac -d bin src/ru/aston/hometask/*.java
java -cp bin ru.aston.hometask.App
```

Или кнопкой **Run** над методом `main` в VS Code.

Требуется Java 16+ (используется pattern matching для `instanceof`).

## Ожидаемый результат

Во всех трёх строках город остаётся `Москва`:

```
Исходно:        ImmutablePerson{name='Юлия', address=MutableAddress{city='Москва'}}
После original: ImmutablePerson{name='Юлия', address=MutableAddress{city='Москва'}}
После геттера:  ImmutablePerson{name='Юлия', address=MutableAddress{city='Москва'}}
```