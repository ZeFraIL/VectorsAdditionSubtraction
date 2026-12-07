# VectorAnalyticsSheet

## Описание
`VectorAnalyticsSheet` открывает Material 3 `BottomSheetDialog` (`sheet_vector_analytics.xml`) с полным математическим разбором `v₁`, `v₂`, `R = v₁ + v₂` и `D = v₁ − v₂`: угол $\theta$ в градусах и радианах, $\cos\theta$, цветной бейдж геометрического расположения, скалярное произведение, площадь параллелограмма, проекция, полярные координаты и единичные векторы.

## Методы
### `show(Context, float x1, float y1, float x2, float y2)`
- **Описание**: Загружает `sheet_vector_analytics.xml`, вычисляет все метрики через `VectorMath`, форматирует строки полярной формы и единичных векторов и показывает шторку.

### `applyRelationBadge(Context, TextView, VectorMath.Relation)`
- **Описание**: Переиспользуемый метод, задающий локализованный текст и гармонизированные цвета Material 3 для бейджа расположения (используется в шторке и на `SummaryFragment`).
