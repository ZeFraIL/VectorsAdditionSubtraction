# DatabaseHelper

## Опис
`DatabaseHelper` успадковує `SQLiteOpenHelper` для керування локальною базою даних `vectors.db` (таблиця `records`), підтримуючи вставку, фільтровані запити, видалення одного запису, відновлення з точним `id` для Undo та повне очищення таблиці.

## Методи
### `onCreate(SQLiteDatabase)` / `onUpgrade(SQLiteDatabase, int, int)`
- **Опис**: створює та оновлює схему таблиці `records` (`id`, `x1`, `y1`, `x2`, `y2`, `operation`, `resultX`, `resultY`, `length`).

### `insertRecord(float, float, float, float, String, float, float, double)`
- **Опис**: вставляє нове векторне обчислення та повертає ідентифікатор рядка.

### `restoreRecord(VectorRecord)`
- **Опис**: повторно вставляє видалений запис із його оригінальним `id` (`CONFLICT_REPLACE`), щоб Undo зберігав хронологічний порядок.

### `deleteRecord(int)`
- **Опис**: видаляє окремий запис за `id`.

### `clearAllRecords()`
- **Опис**: видаляє всі збережені обчислення з таблиці `records`.

### `getAllRecords()` / `getRecordsByOperation(String)`
- **Опис**: повертає всі записи або фільтрує за `"Addition"` / `"Subtraction"`, відсортовані від новіших до старіших (`id DESC`).
