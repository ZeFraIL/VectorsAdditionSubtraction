# VectorShareHelper

## Опис
`VectorShareHelper` відповідає за експорт і поширення графіків та історії без дозволів на сховище: записує тимчасові файли в `cacheDir/shared_vectors/` у фоновому `ExecutorService` і ділиться ними через `androidx.core.content.FileProvider` (`res/xml/file_paths.xml`). Перевірений тестом `VectorShareHelperTest`.

## Методи
### `shareCanvasSnapshot(Context, View, float x1, float y1, float x2, float y2)`
- **Опис**: відмальовує `VectorDrawingView` у `Bitmap` в UI-потоці, стискає його в PNG у фоновому потоці та відкриває системне меню поширення Android з `image/png` і форматованим математичним звітом.

### `shareRecordText(Context, VectorRecord)`
- **Опис**: ділиться зрозумілим текстовим математичним звітом (включно з $\theta$ та $v_1 \cdot v_2$) для окремого запису історії.

### `exportHistoryCsv(Context, List<VectorRecord>)`
- **Опис**: записує CSV-файл у кодуванні UTF-8 (з BOM для сумісності з Excel) у фоновому потоці й ділиться ним через `FileProvider` (`text/csv`).

### `buildCsvContent(List<VectorRecord>)`
- **Опис**: чистий, покритий модульними тестами метод, який форматує записи та похідні метрики (`angle_deg`, `dot_product`) у рядки CSV.
