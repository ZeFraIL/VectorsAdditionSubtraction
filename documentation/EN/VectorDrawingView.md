# VectorDrawingView

## Description
`VectorDrawingView` is the custom `View` rendering the interactive mathematical coordinate plane across Drawing, Addition, Subtraction, Summary, and Practice screens. It features an adaptive **1–2–5 grid** with a live grid-step badge, **Snap to Grid**, smart two-way **Auto-Scale**, **live endpoint dragging** with glowing touch handles, **angle $\theta$ arc** with automatic **right-angle square (`∟`)** detection, helper projections/construction lines, and Practice Mode user-answer & hint rendering.

## Interfaces
### `OnVectorsChangedListener`
- `onVectorsChanged(float x1, float y1, float x2, float y2)` — invoked live as the user drags `v₁` or `v₂` tips.

## Key Public Methods
- `setVectors(float x1, float y1, float x2, float y2)` / `setTempVector(float tx, float ty)` / `resetCanvas()`
- `setResult(float rx, float ry)` / `setResult2(float rx2, float ry2)` / `clearResult()`
- `setSnapToGrid(boolean)` / `snapCoordinate(float)` / `getGridStepMath()`
- `setEndpointDraggingEnabled(boolean)` / `setOnVectorsChangedListener(OnVectorsChangedListener)`
- `screenToMathX(float)` / `screenToMathY(float)` / `autoScale()`
- `setShowProjections(boolean)` / `setShowConstruction(boolean)` / `setShowAngle(boolean)` / `setIsSubtraction(boolean)` / `setAnimationProgress(float)`
- `setUserAnswer(float ux, float uy, Boolean isCorrect)` / `clearUserAnswer()` / `setPracticeHint(PracticeEngine.Operation)`

## Rendering Layers (`onDraw`)
1. Theme-aware canvas background and adaptive 1–2–5 grid (`drawGrid`).
2. `X` / `Y` axes with arrowheads and labels.
3. Optional axis projections and dashed parallelogram / inverse construction lines.
4. Angle arc $\theta$ or right-angle square `∟` with degree pill (`drawAngleBetweenVectors`), plus Practice construction hints (`drawPracticeConstructionHint`).
5. `v₁`, `v₂` (with draggable handles), live preview vector, `R`/`D` result vectors, and Practice user-answer vector (`?` / `✓` / `✗`).
6. Origin marker and bottom-left grid-step pill (`drawGridScaleChip`).
