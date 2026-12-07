# VectorMath

## תיאור
`VectorMath` היא מחלקת עזר חסרת מצב (stateless) ב-Java המספקת חישובים דו-ממדיים יציבים נומרית עבור `VectorDrawingView`, `VectorAnalyticsSheet`, `VectorShareHelper` והפרגמנטים הלימודיים. מאומתת באמצעות `VectorMathTest`.

## Enum
### `Relation`
- `UNDEFINED`, `ORTHOGONAL` ($|\theta - 90^\circ| \le 0.75^\circ$), `COLLINEAR_SAME` ($\theta \le 0.75^\circ$), `COLLINEAR_OPPOSITE` ($|180^\circ - \theta| \le 0.75^\circ$), `ACUTE`, `OBTUSE`.

## מתודות
- `magnitude(float x, float y)` — נורמה אוקלידית $|v| = \sqrt{x^2 + y^2}$.
- `polarAngleDegrees(float x, float y)` / `polarAngleRadians(float x, float y)` — זווית נגד כיוון השעון מציר $+X$ בטווח $[0^\circ, 360^\circ)$ / $[0, 2\pi)$.
- `dotProduct(float x1, float y1, float x2, float y2)` — $x_1 x_2 + y_1 y_2$.
- `crossProduct2D(float x1, float y1, float x2, float y2)` / `parallelogramArea(...)` — $x_1 y_2 - y_1 x_2$ וערכו המוחלט.
- `angleBetweenRadians(...)` / `angleBetweenDegrees(...)` — מחושב דרך `atan2(|cross|, dot)` לדיוק גבוה בקרבת $0^\circ$ ו-$180^\circ$.
- `scalarProjectionV1OnV2(...)` — $(v_1 \cdot v_2) / |v_2|$.
- `unitVector(float x, float y)` — וקטור כיוון מנורמל $\hat{u}$.
- `classifyRelation(...)` / `isOrthogonal(...)` / `isCollinear(...)` — סיווג וזיהוי קשרים גאומטריים.
