# DatabaseHelper

## Popis
`DatabaseHelper` dědí z `SQLiteOpenHelper` a spravuje lokální SQLite databázi `vectors.db` (tabulka `records`), včetně vkládání, filtrovaných dotazů, mazání jednotlivého záznamu, obnovení s přesným `id` pro Undo a kompletního vymazání tabulky.

## Metody
### `onCreate(SQLiteDatabase)` / `onUpgrade(SQLiteDatabase, int, int)`
- **Popis**: vytváří a aktualizuje schéma tabulky `records` (`id`, `x1`, `y1`, `x2`, `y2`, `operation`, `resultX`, `resultY`, `length`).

### `insertRecord(float, float, float, float, String, float, float, double)`
- **Popis**: vloží nový vektorový výpočet a vrátí identifikátor řádku.

### `restoreRecord(VectorRecord)`
- **Popis**: znovu vloží smazaný záznam s jeho původním `id` (`CONFLICT_REPLACE`), aby Undo zachovalo chronologické pořadí.

### `deleteRecord(int)`
- **Popis**: smaže jeden záznam podle `id`.

### `clearAllRecords()`
- **Popis**: odstraní všechny uložené výpočty z tabulky `records`.

### `getAllRecords()` / `getRecordsByOperation(String)`
- **Popis**: načte všechny záznamy nebo filtruje podle `"Addition"` / `"Subtraction"`, seřazené od nejnovějších (`id DESC`).
