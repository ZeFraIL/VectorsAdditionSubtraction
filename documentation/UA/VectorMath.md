# VectorMath

## Опис
`VectorMath` — це утилітний Java-клас без стану, що забезпечує чисельно стійкі обчислення 2D-векторів для `VectorDrawingView`, `VectorAnalyticsSheet`, `VectorShareHelper` і навчальних фрагментів. Перевірений тестами `VectorMathTest`.

## Enum
### `Relation`
- `UNDEFINED`, `ORTHOGONAL` ($|\theta - 90^\circ| \le 0.75^\circ$), `COLLINEAR_SAME` ($\theta \le 0.75^\circ$), `COLLINEAR_OPPOSITE` ($|180^\circ - \theta| \le 0.75^\circ$), `ACUTE`, `OBTUSE`.

## Методи
- `magnitude(float x, float y)` — евклідова норма $|v| = \sqrt{x^2 + y^2}$.
- `polarAngleDegrees(float x, float y)` / `polarAngleRadians(float x, float y)` — кут проти годинникової стрілки від $+X$ у межах $[0^\circ, 360^\circ)$ / $[0, 2\pi)$.
- `dotProduct(float x1, float y1, float x2, float y2)` — $x_1 x_2 + y_1 y_2$.
- `crossProduct2D(float x1, float y1, float x2, float y2)` / `parallelogramArea(...)` — $x_1 y_2 - y_1 x_2$ та його абсолютне значення.
- `angleBetweenRadians(...)` / `angleBetweenDegrees(...)` — обчислюється через `atan2(|cross|, dot)` для точності поблизу $0^\circ$ та $180^\circ$.
- `scalarProjectionV1OnV2(...)` — $(v_1 \cdot v_2) / |v_2|$.
- `unitVector(float x, float y)` — нормований напрямний вектор $\hat{u}$.
- `classifyRelation(...)` / `isOrthogonal(...)` / `isCollinear(...)` — класифікація й визначення геометричних відношень.
