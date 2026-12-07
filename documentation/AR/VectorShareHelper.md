# VectorShareHelper

## الوصف
تتولى `VectorShareHelper` تصدير ومشاركة المخططات والسجل دون الحاجة إلى أذونات التخزين، وذلك بكتابة ملفات مؤقتة في `cacheDir/shared_vectors/` عبر `ExecutorService` في الخلفية ومشاركتها بواسطة `androidx.core.content.FileProvider` (`res/xml/file_paths.xml`). مُختبرة عبر `VectorShareHelperTest`.

## الدوال
### `shareCanvasSnapshot(Context, View, float x1, float y1, float x2, float y2)`
- **الوصف**: رسم `VectorDrawingView` إلى `Bitmap` على خيط الواجهة، ضغطه بصيغة PNG على خيط عمل خلفي، وفتح نافذة المشاركة في Android مع `image/png` وتقرير رياضي منسّق.

### `shareRecordText(Context, VectorRecord)`
- **الوصف**: مشاركة ملخص رياضي نصي واضح (يشمل $\theta$ و$v_1 \cdot v_2$) لسجل واحد من التاريخ.

### `exportHistoryCsv(Context, List<VectorRecord>)`
- **الوصف**: كتابة ملف CSV بترميز UTF-8 (مع BOM لتوافق Excel) في خيط خلفي ومشاركته عبر `FileProvider` (`text/csv`).

### `buildCsvContent(List<VectorRecord>)`
- **الوصف**: دالة مساعدة نقية ومختبرة بالوحدة تنسّق السجلات والمؤشرات المشتقة (`angle_deg`, `dot_product`) في صفوف CSV.
