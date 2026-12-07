# DatabaseHelper

## תיאור
`DatabaseHelper` יורשת מ-`SQLiteOpenHelper` ומנהלת את מסד הנתונים המקומי `vectors.db` (טבלת `records`), כולל הוספה, שאילתות מסוננות, מחיקת רשומה בודדת, שחזור לפי מזהה מדויק לצורך Undo וניקוי מלא של הטבלה.

## מתודות
### `onCreate(SQLiteDatabase)` / `onUpgrade(SQLiteDatabase, int, int)`
- **תיאור**: יוצרת ומשדרגת את סכמת טבלת `records` (`id`, `x1`, `y1`, `x2`, `y2`, `operation`, `resultX`, `resultY`, `length`).

### `insertRecord(float, float, float, float, String, float, float, double)`
- **תיאור**: מוסיפה חישוב וקטורי חדש ומחזירה את מזהה השורה.

### `restoreRecord(VectorRecord)`
- **תיאור**: מכניסה מחדש רשומה שנמחקה עם ה-`id` המקורי שלה (`CONFLICT_REPLACE`) כך ש-Undo שומר על הסדר הכרונולוגי.

### `deleteRecord(int)`
- **תיאור**: מוחקת רשומה בודדת לפי `id`.

### `clearAllRecords()`
- **תיאור**: מוחקת את כל החישובים השמורים מטבלת `records`.

### `getAllRecords()` / `getRecordsByOperation(String)`
- **תיאור**: שולפת את כל הרשומות או מסננת לפי `"Addition"` / `"Subtraction"`, ממוינות מהחדשה לישנה (`id DESC`).
