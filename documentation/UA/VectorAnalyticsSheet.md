# VectorAnalyticsSheet

## Опис
`VectorAnalyticsSheet` відкриває нижню панель `BottomSheetDialog` у стилі Material 3 (`sheet_vector_analytics.xml`) із повним математичним розбором `v₁`, `v₂`, `R = v₁ + v₂` та `D = v₁ − v₂`: кут $\theta$ у градусах і радіанах, $\cos\theta$, кольоровий бейдж геометричного відношення, скалярний добуток, площу паралелограма, скалярну проєкцію, полярні координати й одиничні вектори.

## Методи
### `show(Context, float x1, float y1, float x2, float y2)`
- **Опис**: інфлейтить `sheet_vector_analytics.xml`, обчислює всі метрики через `VectorMath`, форматує рядки полярної форми й одиничних векторів та показує нижню панель.

### `applyRelationBadge(Context, TextView, VectorMath.Relation)`
- **Опис**: допоміжний метод повторного використання, що встановлює локалізований підпис і гармонійні кольори Material 3 для бейджа відношення (використовується у панелі аналітики та `SummaryFragment`).
