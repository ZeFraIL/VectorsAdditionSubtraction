# VectorMath

## Описание
`VectorMath` — утилитный класс без состояния для численно устойчивых 2D-векторных расчётов, используемый в `VectorDrawingView`, `VectorAnalyticsSheet`, `VectorShareHelper` и учебных фрагментах. Покрыт модульными тестами `VectorMathTest`.

## Перечисление
### `Relation`
- `UNDEFINED`, `ORTHOGONAL` ($|\theta - 90^\circ| \le 0.75^\circ$), `COLLINEAR_SAME` ($\theta \le 0.75^\circ$), `COLLINEAR_OPPOSITE` ($|180^\circ - \theta| \le 0.75^\circ$), `ACUTE`, `OBTUSE`.

## Методы
- `magnitude(float x, float y)` — длина вектора $|v| = \sqrt{x^2 + y^2}$.
- `polarAngleDegrees(float x, float y)` / `polarAngleRadians(float x, float y)` — полярный угол против часовой стрелки от оси $+X$ в $[0^\circ, 360^\circ)$ / $[0, 2\pi)$.
- `dotProduct(float x1, float y1, float x2, float y2)` — скалярное произведение $x_1 x_2 + y_1 y_2$.
- `crossProduct2D(...)` / `parallelogramArea(...)` — 2D-определитель $x_1 y_2 - y_1 x_2$ и площадь параллелограмма.
- `angleBetweenRadians(...)` / `angleBetweenDegrees(...)` — угол между векторами через `atan2(|cross|, dot)`.
- `scalarProjectionV1OnV2(...)` — скалярная проекция $(v_1 \cdot v_2) / |v_2|$.
- `unitVector(float x, float y)` — единичный вектор $\hat{u}$.
- `classifyRelation(...)` / `isOrthogonal(...)` / `isCollinear(...)` — определение взаимного расположения.
