# VectorMath

## Opis
`VectorMath` to bezstanowa klasa narzędziowa w Javie zapewniająca numerycznie stabilne obliczenia na wektorach 2D dla `VectorDrawingView`, `VectorAnalyticsSheet`, `VectorShareHelper` i fragmentów lekcyjnych. Zweryfikowana przez `VectorMathTest`.

## Enum
### `Relation`
- `UNDEFINED`, `ORTHOGONAL` ($|\theta - 90^\circ| \le 0.75^\circ$), `COLLINEAR_SAME` ($\theta \le 0.75^\circ$), `COLLINEAR_OPPOSITE` ($|180^\circ - \theta| \le 0.75^\circ$), `ACUTE`, `OBTUSE`.

## Metody
- `magnitude(float x, float y)` — norma euklidesowa $|v| = \sqrt{x^2 + y^2}$.
- `polarAngleDegrees(float x, float y)` / `polarAngleRadians(float x, float y)` — kąt przeciwny do ruchu wskazówek zegara od osi $+X$ w przedziale $[0^\circ, 360^\circ)$ / $[0, 2\pi)$.
- `dotProduct(float x1, float y1, float x2, float y2)` — $x_1 x_2 + y_1 y_2$.
- `crossProduct2D(float x1, float y1, float x2, float y2)` / `parallelogramArea(...)` — $x_1 y_2 - y_1 x_2$ oraz jego wartość bezwzględna.
- `angleBetweenRadians(...)` / `angleBetweenDegrees(...)` — obliczany za pomocą `atan2(|cross|, dot)` dla wysokiej precyzji w pobliżu $0^\circ$ i $180^\circ$.
- `scalarProjectionV1OnV2(...)` — $(v_1 \cdot v_2) / |v_2|$.
- `unitVector(float x, float y)` — znormalizowany wektor kierunkowy (wersor) $\hat{u}$.
- `classifyRelation(...)` / `isOrthogonal(...)` / `isCollinear(...)` — klasyfikacja i wykrywanie relacji geometrycznych.
