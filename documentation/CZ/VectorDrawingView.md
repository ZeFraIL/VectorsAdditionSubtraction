# VectorDrawingView

## Popis
`VectorDrawingView` je vlastní komponenta `View` vykreslující interaktivní matematickou souřadnicovou rovinu na obrazovkách kreslení, sčítání, odčítání, souhrnu i procvičování. Nabízí adaptivní **mřížku 1–2–5** s živým štítkem kroku, **přichycení k mřížce**, chytré obousměrné **automatické měřítko (`autoScale`)**, **živé přetahování koncových bodů** se zářícími úchyty, **oblouk úhlu $\theta$** s automatickou detekcí **pravého úhlu (`∟`)**, průměty a konstrukční čáry a vykreslování nápověd a odpovědí v režimu procvičování.

## Rozhraní
### `OnVectorsChangedListener`
- `onVectorsChanged(float x1, float y1, float x2, float y2)` — voláno živě při přetahování konců `v₁` nebo `v₂`.

## Klíčové veřejné metody
- `setVectors(float x1, float y1, float x2, float y2)` / `setTempVector(float tx, float ty)` / `resetCanvas()`
- `setResult(float rx, float ry)` / `setResult2(float rx2, float ry2)` / `clearResult()`
- `setSnapToGrid(boolean)` / `snapCoordinate(float)` / `getGridStepMath()`
- `setEndpointDraggingEnabled(boolean)` / `setOnVectorsChangedListener(OnVectorsChangedListener)`
- `screenToMathX(float)` / `screenToMathY(float)` / `autoScale()`
- `setShowProjections(boolean)` / `setShowConstruction(boolean)` / `setShowAngle(boolean)` / `setIsSubtraction(boolean)` / `setAnimationProgress(float)`
- `setUserAnswer(float ux, float uy, Boolean isCorrect)` / `clearUserAnswer()` / `setPracticeHint(PracticeEngine.Operation)`

## Vykreslovací vrstvy (`onDraw`)
1. Pozadí plátna dle motivu a adaptivní mřížka 1–2–5 (`drawGrid`).
2. Osy `X` / `Y` se šipkami a popisky.
3. Volitelné průměty na osy a čárkované konstrukční čáry rovnoběžníku / opačného vektoru.
4. Oblouk úhlu $\theta$ nebo čtvereček pravého úhlu `∟` se štítkem stupňů (`drawAngleBetweenVectors`) a konstrukční nápovědy pro procvičování (`drawPracticeConstructionHint`).
5. `v₁`, `v₂` (s úchyty pro přetahování), živý náhledový vektor, výsledné vektory `R`/`D` a vektor uživatelské odpovědi (`?` / `✓` / `✗`).
6. Značka počátku a pilulka kroku mřížky v levém dolním rohu (`drawGridScaleChip`).
