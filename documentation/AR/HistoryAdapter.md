# HistoryAdapter

## الوصف
`HistoryAdapter` هو محول `RecyclerView` قياسي يربط قائمة من كائنات `VectorRecord` بواجهة المستخدم. يتم عرض كل سجل داخل `MaterialCardView` كما هو محدد في `item_vector_record.xml`.

## الأساليب (Methods)
### `HistoryAdapter(List<VectorRecord>)` (المُنشئ)
- **الوصف**: يهيئ المحول مع قائمة البيانات.

### `onCreateViewHolder(...)`
- **الوصف**: ينفخ تخطيط العنصر وينشئ مثيلاً جديداً من `ViewHolder`.

### `onBindViewHolder(...)`
- **الوصف**: يملأ عروض العناصر (نوع العملية، الإحداثيات، النتيجة، الطول) بالبيانات من كائن `VectorRecord` المحدد.

### `getItemCount()`
- **الوصف**: يرجع العدد الإجمالي للسجلات في القائمة.

### `ViewHolder` (فئة داخلية ثابتة)
- **الوصف**: يحتفظ بمراجع للعروض داخل كل بطاقة عنصر لتحسين الأداء من خلال إعادة تدوير العروض.
