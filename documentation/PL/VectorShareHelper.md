# VectorShareHelper

## Opis
`VectorShareHelper` obsługuje eksport i udostępnianie wykresów oraz historii bez uprawnień do pamięci masowej, zapisując pliki tymczasowe w `cacheDir/shared_vectors/` w wątku roboczym `ExecutorService` i udostępniając je przez `androidx.core.content.FileProvider` (`res/xml/file_paths.xml`). Zweryfikowana przez `VectorShareHelperTest`.

## Metody
### `shareCanvasSnapshot(Context, View, float x1, float y1, float x2, float y2)`
- **Opis**: rysuje `VectorDrawingView` do `Bitmap` w wątku UI, kompresuje do PNG w wątku w tle i otwiera systemowe okno udostępniania Androida z `image/png` oraz sformatowanym raportem matematycznym.

### `shareRecordText(Context, VectorRecord)`
- **Opis**: udostępnia czytelne tekstowe podsumowanie matematyczne (w tym $\theta$ i $v_1 \cdot v_2$) dla pojedynczego wpisu historii.

### `exportHistoryCsv(Context, List<VectorRecord>)`
- **Opis**: zapisuje plik CSV w kodowaniu UTF-8 (z BOM dla zgodności z programem Excel) w wątku w tle i udostępnia go przez `FileProvider` (`text/csv`).

### `buildCsvContent(List<VectorRecord>)`
- **Opis**: czysta, objęta testami jednostkowymi metoda formatująca rekordy i metryki pochodne (`angle_deg`, `dot_product`) w wiersze CSV.
