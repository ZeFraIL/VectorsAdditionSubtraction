# DatabaseHelper

## Opis
`DatabaseHelper` rozszerza `SQLiteOpenHelper`, zarządzając lokalną bazą SQLite `vectors.db` (tabela `records`) i obsługując dodawanie wpisów, zapytania filtrowane, usuwanie pojedynczego rekordu, przywracanie z oryginalnym `id` dla Undo oraz czyszczenie całej tabeli.

## Metody
### `onCreate(SQLiteDatabase)` / `onUpgrade(SQLiteDatabase, int, int)`
- **Opis**: tworzy i aktualizuje schemat tabeli `records` (`id`, `x1`, `y1`, `x2`, `y2`, `operation`, `resultX`, `resultY`, `length`).

### `insertRecord(float, float, float, float, String, float, float, double)`
- **Opis**: wstawia nowe obliczenie wektorowe i zwraca identyfikator wiersza.

### `restoreRecord(VectorRecord)`
- **Opis**: ponownie wstawia usunięty rekord z jego oryginalnym `id` (`CONFLICT_REPLACE`), aby Undo zachowało kolejność chronologiczną.

### `deleteRecord(int)`
- **Opis**: usuwa pojedynczy rekord po `id`.

### `clearAllRecords()`
- **Opis**: usuwa wszystkie zapisane obliczenia z tabeli `records`.

### `getAllRecords()` / `getRecordsByOperation(String)`
- **Opis**: zwraca wszystkie rekordy lub filtruje według `"Addition"` / `"Subtraction"`, posortowane od najnowszych (`id DESC`).
