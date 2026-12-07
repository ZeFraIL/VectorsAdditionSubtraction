# VectorMath

## Description
`VectorMath` is a stateless Java utility class providing numerically stable 2D vector calculations used by `VectorDrawingView`, `VectorAnalyticsSheet`, `VectorShareHelper`, and the learning fragments. Verified by `VectorMathTest`.

## Enum
### `Relation`
- `UNDEFINED`, `ORTHOGONAL` ($|\theta - 90^\circ| \le 0.75^\circ$), `COLLINEAR_SAME` ($\theta \le 0.75^\circ$), `COLLINEAR_OPPOSITE` ($|180^\circ - \theta| \le 0.75^\circ$), `ACUTE`, `OBTUSE`.

## Methods
- `magnitude(float x, float y)` — Euclidean norm $|v| = \sqrt{x^2 + y^2}$.
- `polarAngleDegrees(float x, float y)` / `polarAngleRadians(float x, float y)` — counter-clockwise angle from $+X$ in $[0^\circ, 360^\circ)$ / $[0, 2\pi)$.
- `dotProduct(float x1, float y1, float x2, float y2)` — $x_1 x_2 + y_1 y_2$.
- `crossProduct2D(float x1, float y1, float x2, float y2)` / `parallelogramArea(...)` — $x_1 y_2 - y_1 x_2$ and its absolute value.
- `angleBetweenRadians(...)` / `angleBetweenDegrees(...)` — computed via `atan2(|cross|, dot)` for precision near $0^\circ$ and $180^\circ$.
- `scalarProjectionV1OnV2(...)` — $(v_1 \cdot v_2) / |v_2|$.
- `unitVector(float x, float y)` — normalized direction vector $\hat{u}$.
- `classifyRelation(...)` / `isOrthogonal(...)` / `isCollinear(...)` — geometric relation detection.
