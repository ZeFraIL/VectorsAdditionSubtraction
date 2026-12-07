# VectorAnalyticsSheet

## Opis
`VectorAnalyticsSheet` wyświetla dolny panel `BottomSheetDialog` w stylu Material 3 (`sheet_vector_analytics.xml`) zawierający pełną analizę matematyczną `v₁`, `v₂`, `R = v₁ + v₂` oraz `D = v₁ − v₂`: kąt $\theta$ w stopniach i radianach, $\cos\theta$, kolorową etykietę relacji geometrycznej, iloczyn skalarny, pole równoległoboku, rzut skalarny, współrzędne biegunowe i wektory jednostkowe.

## Metody
### `show(Context, float x1, float y1, float x2, float y2)`
- **Opis**: ładuje `sheet_vector_analytics.xml`, oblicza wszystkie metryki przez `VectorMath`, formatuje wiersze współrzędnych biegunowych i wersorów oraz wyświetla panel dolny.

### `applyRelationBadge(Context, TextView, VectorMath.Relation)`
- **Opis**: wielokrotnego użytku metoda pomocnicza ustawiająca zlokalizowaną etykietę oraz spójne kolory Material 3 dla kapsułki relacji (używana w panelu analityki oraz w `SummaryFragment`).
