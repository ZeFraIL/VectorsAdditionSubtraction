# VectorShareHelper

## תיאור
`VectorShareHelper` מטפלת בייצוא ושיתוף תרשימים והיסטוריה ללא צורך בהרשאות אחסון, באמצעות כתיבת קבצים זמניים אל `cacheDir/shared_vectors/` ב-`ExecutorService` ברקע ושיתופם דרך `androidx.core.content.FileProvider` (`res/xml/file_paths.xml`). מאומתת באמצעות `VectorShareHelperTest`.

## מתודות
### `shareCanvasSnapshot(Context, View, float x1, float y1, float x2, float y2)`
- **תיאור**: מציירת את `VectorDrawingView` אל `Bitmap` ב-UI thread, דוחסת אותו ל-PNG ב-worker thread ברקע ופותחת את חלון השיתוף של Android עם `image/png` ודוח מתמטי מפורמט.

### `shareRecordText(Context, VectorRecord)`
- **תיאור**: משתפת סיכום מתמטי טקסטואלי נקי (כולל $\theta$ ו-$v_1 \cdot v_2$) עבור רשומת היסטוריה בודדת.

### `exportHistoryCsv(Context, List<VectorRecord>)`
- **תיאור**: כותבת קובץ CSV בקידוד UTF-8 (עם BOM לתאימות ל-Excel) ב-thread רקע ומשתפת אותו באמצעות `FileProvider` (`text/csv`).

### `buildCsvContent(List<VectorRecord>)`
- **תיאור**: פונקציית עזר טהורה ומכוסה בבדיקות יחידה המפרמטת רשומות ומדדים נגזרים (`angle_deg`, `dot_product`) לשורות CSV.
