# VectorShareHelper

## Description
`VectorShareHelper` handles exporting and sharing charts and history without storage permissions by writing temporary files to `cacheDir/shared_vectors/` on a background `ExecutorService` and sharing them via `androidx.core.content.FileProvider` (`res/xml/file_paths.xml`). Verified by `VectorShareHelperTest`.

## Methods
### `shareCanvasSnapshot(Context, View, float x1, float y1, float x2, float y2)`
- **Description**: Draws the `VectorDrawingView` to a `Bitmap` on the UI thread, compresses it to PNG on a background worker thread, and opens Android's share sheet with `image/png` + a formatted math report.

### `shareRecordText(Context, VectorRecord)`
- **Description**: Shares a clean plain-text mathematical summary (including $\theta$ and $v_1 \cdot v_2$) for a single history entry.

### `exportHistoryCsv(Context, List<VectorRecord>)`
- **Description**: Writes a UTF-8 CSV file (with BOM for Excel compatibility) on a background thread and shares it via `FileProvider` (`text/csv`).

### `buildCsvContent(List<VectorRecord>)`
- **Description**: Pure, unit-tested helper that formats records and derived metrics (`angle_deg`, `dot_product`) into CSV rows.
