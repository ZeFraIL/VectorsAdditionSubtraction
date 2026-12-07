# VectorShareHelper

## Popis
`VectorShareHelper` zajišťuje export a sdílení grafů i historie bez oprávnění k úložišti: zapisuje dočasné soubory do `cacheDir/shared_vectors/` v pracovním `ExecutorService` na pozadí a sdílí je přes `androidx.core.content.FileProvider` (`res/xml/file_paths.xml`). Ověřena testy `VectorShareHelperTest`.

## Metody
### `shareCanvasSnapshot(Context, View, float x1, float y1, float x2, float y2)`
- **Popis**: vykreslí `VectorDrawingView` do `Bitmap` na UI vlákně, zkomprimuje jej do PNG na vlákně na pozadí a otevře systémové sdílení Androidu s `image/png` a formátovaným matematickým přehledem.

### `shareRecordText(Context, VectorRecord)`
- **Popis**: sdílí přehledné textové matematické shrnutí (včetně $\theta$ a $v_1 \cdot v_2$) pro jeden záznam historie.

### `exportHistoryCsv(Context, List<VectorRecord>)`
- **Popis**: zapíše CSV soubor v kódování UTF-8 (s BOM pro kompatibilitu s Excelem) na vlákně na pozadí a nasdílí jej přes `FileProvider` (`text/csv`).

### `buildCsvContent(List<VectorRecord>)`
- **Popis**: čistá, jednotkovými testy ověřená metoda formátující záznamy a odvozené metriky (`angle_deg`, `dot_product`) do řádků CSV.
