# DatabaseHelper

## الوصف
تمتد `DatabaseHelper` من `SQLiteOpenHelper` لإدارة قاعدة البيانات المحلية `vectors.db` (جدول `records`)، مع دعم الإدراج، الاستعلامات المصفّاة، حذف سجل واحد، الاستعادة بالمعرّف الأصلي لعملية Undo، ومسح الجدول بالكامل.

## الدوال
### `onCreate(SQLiteDatabase)` / `onUpgrade(SQLiteDatabase, int, int)`
- **الوصف**: إنشاء وترقية مخطط جدول `records` (`id`, `x1`, `y1`, `x2`, `y2`, `operation`, `resultX`, `resultY`, `length`).

### `insertRecord(float, float, float, float, String, float, float, double)`
- **الوصف**: إدراج حساب متجهي جديد وإرجاع معرّف الصف.

### `restoreRecord(VectorRecord)`
- **الوصف**: إعادة إدراج سجل محذوف باستخدام `id` الأصلي (`CONFLICT_REPLACE`) حتى يحافظ التراجع (Undo) على الترتيب الزمني.

### `deleteRecord(int)`
- **الوصف**: حذف سجل واحد حسب `id`.

### `clearAllRecords()`
- **الوصف**: إزالة جميع الحسابات المحفوظة من جدول `records`.

### `getAllRecords()` / `getRecordsByOperation(String)`
- **الوصف**: استرجاع كل السجلات أو تصفيتها حسب `"Addition"` / `"Subtraction"` بترتيب الأحدث أولاً (`id DESC`).
