# VectorMath

## Popis
`VectorMath` je bezstavová pomocná Java třída poskytující numericky stabilní výpočty 2D vektorů pro `VectorDrawingView`, `VectorAnalyticsSheet`, `VectorShareHelper` a výukové fragmenty. Ověřena testy `VectorMathTest`.

## Enum
### `Relation`
- `UNDEFINED`, `ORTHOGONAL` ($|\theta - 90^\circ| \le 0.75^\circ$), `COLLINEAR_SAME` ($\theta \le 0.75^\circ$), `COLLINEAR_OPPOSITE` ($|180^\circ - \theta| \le 0.75^\circ$), `ACUTE`, `OBTUSE`.

## Metody
- `magnitude(float x, float y)` — euklidovská norma $|v| = \sqrt{x^2 + y^2}$.
- `polarAngleDegrees(float x, float y)` / `polarAngleRadians(float x, float y)` — úhel proti směru hodinových ručiček od osy $+X$ v intervalu $[0^\circ, 360^\circ)$ / $[0, 2\pi)$.
- `dotProduct(float x1, float y1, float x2, float y2)` — $x_1 x_2 + y_1 y_2$.
- `crossProduct2D(float x1, float y1, float x2, float y2)` / `parallelogramArea(...)` — $x_1 y_2 - y_1 x_2$ a jeho absolutní hodnota.
- `angleBetweenRadians(...)` / `angleBetweenDegrees(...)` — počítáno přes `atan2(|cross|, dot)` pro přesnost v blízkosti $0^\circ$ a $180^\circ$.
- `scalarProjectionV1OnV2(...)` — $(v_1 \cdot v_2) / |v_2|$.
- `unitVector(float x, float y)` — normalizovaný směrový (jednotkový) vektor $\hat{u}$.
- `classifyRelation(...)` / `isOrthogonal(...)` / `isCollinear(...)` — klasifikace a detekce geometrických vztahů.
