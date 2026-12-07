# DatabaseHelper

## Описание
`DatabaseHelper` наследует `SQLiteOpenHelper` и управляет локальной базой SQLite `vectors.db` (таблица `records`), поддерживая вставку, фильтрацию по операции, удаление одной записи, восстановление записи с исходным `id` для Undo и полную очистку таблицы.

## Методы
### `onCreate(SQLiteDatabase)` / `onUpgrade(SQLiteDatabase, int, int)`
- **Описание**: Создаёт и обновляет схему таблицы `records` (`id`, `x1`, `y1`, `x2`, `y2`, `operation`, `resultX`, `resultY`, `length`).

### `insertRecord(float, float, float, float, String, float, float, double)`
- **Описание**: Добавляет новую запись вычисления и возвращает её `id`.

### `restoreRecord(VectorRecord)`
- **Описание**: Повторно вставляет удалённую запись с исходным `id` (`CONFLICT_REPLACE`), сохраняя хронологический порядок при Undo.

### `deleteRecord(int)`
- **Описание**: Удаляет одну запись по `id`.

### `clearAllRecords()`
- **Описание**: Удаляет все записи из таблицы `records`.

### `getAllRecords()` / `getRecordsByOperation(String)`
- **Описание**: Возвращает все записи или фильтрует по `"Addition"` / `"Subtraction"` в порядке убывания `id`.
