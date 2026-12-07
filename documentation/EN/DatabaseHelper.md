# DatabaseHelper

## Description
`DatabaseHelper` extends `SQLiteOpenHelper` to manage the local `vectors.db` SQLite database (`records` table), supporting insertion, filtered queries, single-record deletion, exact-ID restoration for Undo, and full table clearing.

## Methods
### `onCreate(SQLiteDatabase)` / `onUpgrade(SQLiteDatabase, int, int)`
- **Description**: Creates and upgrades the `records` schema (`id`, `x1`, `y1`, `x2`, `y2`, `operation`, `resultX`, `resultY`, `length`).

### `insertRecord(float, float, float, float, String, float, float, double)`
- **Description**: Inserts a new vector calculation and returns its row ID.

### `restoreRecord(VectorRecord)`
- **Description**: Re-inserts a deleted record with its original `id` (`CONFLICT_REPLACE`) so Undo preserves chronological order.

### `deleteRecord(int)`
- **Description**: Deletes a single record by `id`.

### `clearAllRecords()`
- **Description**: Removes all saved calculations from the `records` table.

### `getAllRecords()` / `getRecordsByOperation(String)`
- **Description**: Queries all records or filters by `"Addition"` / `"Subtraction"`, ordered newest-first (`id DESC`).
