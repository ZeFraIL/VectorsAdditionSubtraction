# HistoryAdapter

## الوصف
تربط `HistoryAdapter` عناصر `VectorRecord` ببطاقات Material 3 من `item_vector_record.xml`. تعرض كل بطاقة شارة ملونة `+` / `−`، عنوان العملية المترجم، شارة الطول، إحداثيات المدخلات والنتيجة، الزاوية المحسوبة $\theta$ والضرب القياسي $v_1 \cdot v_2$، وأزرار أيقونة سريعة لـ**المشاركة** و**الحذف**، بينما يؤدي النقر على البطاقة إلى فتح المتجهات على لوحة الملخص.

## الواجهات
### `OnRecordActionListener`
- `onOpenRecord(VectorRecord)` — يفتح السجل في `SummaryFragment`.
- `onShareRecord(VectorRecord)` — يشارك تقريراً رياضياً منسّقاً للسجل.
- `onDeleteRecord(VectorRecord, int)` — يحذف السجل مع دعم التراجع (Undo).

## الدوال
### `setRecords(List<VectorRecord>)` / `getRecords()`
- **الوصف**: استبدال القائمة المعروضة حالياً أو إرجاع نسخة منها (تُستخدم للتصفية وتصدير CSV).

### `getRecordAt(int)` / `removeAt(int)` / `insertAt(int, VectorRecord)`
- **الوصف**: دعم السحب للحذف واستعادة Undo في الموضع الأصلي بدقة.

### `onBindViewHolder(ViewHolder, int)`
- **الوصف**: تنسيق شارات العملية، تنسيق الإحداثيات والمؤشرات عبر `VectorMath`، وربط مستمعات الفتح والمشاركة والحذف.
