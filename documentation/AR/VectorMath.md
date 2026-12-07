# VectorMath

## الوصف
`VectorMath` هي فئة أدوات Java عديمة الحالة توفّر حسابات متجهات ثنائية الأبعاد مستقرة عددياً تستخدمها `VectorDrawingView` و`VectorAnalyticsSheet` و`VectorShareHelper` وشاشات التعلم. مُختبرة عبر `VectorMathTest`.

## التعداد (Enum)
### `Relation`
- `UNDEFINED`, `ORTHOGONAL` ($|\theta - 90^\circ| \le 0.75^\circ$), `COLLINEAR_SAME` ($\theta \le 0.75^\circ$), `COLLINEAR_OPPOSITE` ($|180^\circ - \theta| \le 0.75^\circ$), `ACUTE`, `OBTUSE`.

## الدوال
- `magnitude(float x, float y)` — المعيار الإقليدي $|v| = \sqrt{x^2 + y^2}$.
- `polarAngleDegrees(float x, float y)` / `polarAngleRadians(float x, float y)` — الزاوية عكس عقارب الساعة من محور $+X$ ضمن $[0^\circ, 360^\circ)$ / $[0, 2\pi)$.
- `dotProduct(float x1, float y1, float x2, float y2)` — $x_1 x_2 + y_1 y_2$.
- `crossProduct2D(float x1, float y1, float x2, float y2)` / `parallelogramArea(...)` — $x_1 y_2 - y_1 x_2$ وقيمته المطلقة.
- `angleBetweenRadians(...)` / `angleBetweenDegrees(...)` — تُحسب عبر `atan2(|cross|, dot)` لضمان الدقة قرب $0^\circ$ و$180^\circ$.
- `scalarProjectionV1OnV2(...)` — $(v_1 \cdot v_2) / |v_2|$.
- `unitVector(float x, float y)` — متجه الاتجاه المُطبّع $\hat{u}$.
- `classifyRelation(...)` / `isOrthogonal(...)` / `isCollinear(...)` — تصنيف العلاقات الهندسية واكتشافها.
