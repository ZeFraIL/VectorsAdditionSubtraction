# HistoryFragment

## الوصف
تُنفّذ `HistoryFragment` ميزة **السجل 2.0**: تحمّل العمليات المحفوظة من SQLite في خيط خلفي وتوفّر شرائح تصفية حسب العملية (**الكل**، **الجمع**، **الطرح**)، عدّاداً مباشراً للسجلات، فتحاً مباشراً في `SummaryFragment` عند النقر، **السحب للحذف (وزر الحذف) مع Snackbar للتراجع (Undo)**، **مسح الكل** مع نافذة تأكيد، مشاركة نصية لكل سجل، و**تصدير CSV** عبر `VectorShareHelper`.

## الدوال
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **الوصف**: تضخيم `fragment_history.xml`.

### `onViewCreated(View, Bundle)`
- **الوصف**: تهيئة `HistoryAdapter`، إيماءات السحب `ItemTouchHelper`، مجموعة شرائح التصفية `ChipGroup`، وإجراءات **تصدير CSV** و**مسح الكل**، ثم تحميل السجلات.

### `loadRecords()`
- **الوصف**: استدعاء `DatabaseHelper.getRecordsByOperation` في خيط خلفي وتحديث القائمة وحالة الفراغ والعدّاد.

### `deleteRecordWithUndo(View, VectorRecord, int)`
- **الوصف**: إزالة السجل من المحوّل وSQLite وعرض `Snackbar` يتيح عبر إجراء **تراجع (Undo)** استعادة السجل نفسه بواسطة `DatabaseHelper.restoreRecord`.

### `confirmClearAll()`
- **الوصف**: عرض حوار تأكيد Material قبل مسح جميع الحسابات المحفوظة.

### `onDestroy()`
- **الوصف**: إيقاف `ExecutorService` الخلفي.
