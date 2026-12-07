# VectorAnalyticsSheet

## Popis
`VectorAnalyticsSheet` zobrazuje Material 3 spodní panel `BottomSheetDialog` (`sheet_vector_analytics.xml`) obsahující kompletní matematický rozbor `v₁`, `v₂`, `R = v₁ + v₂` a `D = v₁ − v₂`: úhel $\theta$ ve stupních a radiánech, $\cos\theta$, barevný štítek geometrického vztahu, skalární součin, obsah rovnoběžníku, skalární průmět, polární souřadnice a jednotkové vektory.

## Metody
### `show(Context, float x1, float y1, float x2, float y2)`
- **Popis**: načte `sheet_vector_analytics.xml`, spočítá všechny metriky pomocí `VectorMath`, naformátuje řádky polárního tvaru a jednotkových vektorů a zobrazí spodní panel.

### `applyRelationBadge(Context, TextView, VectorMath.Relation)`
- **Popis**: znovupoužitelná pomocná metoda nastavující lokalizovaný popisek a sladěné Material 3 barvy pro pilulku vztahu (používá se ve spodním panelu i v `SummaryFragment`).
