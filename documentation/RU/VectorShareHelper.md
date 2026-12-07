# VectorShareHelper

## Описание
`VectorShareHelper` отвечает за экспорт и отправку графиков и истории без разрешений на доступ к памяти: временные файлы сохраняются в `cacheDir/shared_vectors/` в фоновом потоке `ExecutorService` и передаются через `androidx.core.content.FileProvider` (`res/xml/file_paths.xml`). Проверено тестом `VectorShareHelperTest`.

## Методы
### `shareCanvasSnapshot(Context, View, float x1, float y1, float x2, float y2)`
- **Описание**: Отрисовывает `VectorDrawingView` в `Bitmap` в UI-потоке, сжимает PNG в фоновом потоке и открывает системное меню «Поделиться» с `image/png` и текстовой сводкой.

### `shareRecordText(Context, VectorRecord)`
- **Описание**: Отправляет форматированный текстовый отчёт (включая $\theta$ и $v_1 \cdot v_2$) для одной записи истории.

### `exportHistoryCsv(Context, List<VectorRecord>)`
- **Описание**: Формирует UTF-8 CSV (с BOM для корректного открытия в Excel) в фоновом потоке и отправляет через `FileProvider` (`text/csv`).

### `buildCsvContent(List<VectorRecord>)`
- **Описание**: Чистый тестируемый метод генерации CSV-строк с производными метриками (`angle_deg`, `dot_product`).
