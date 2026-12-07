# VectorDrawingView

## Opis
`VectorDrawingView` to niestandardowy widok `View` renderujący interaktywną matematyczną płaszczyznę współrzędnych na ekranach rysowania, dodawania, odejmowania, podsumowania i treningu. Oferuje adaptacyjną **siatkę 1–2–5** z bieżącą etykietą kroku, **przyciąganie do siatki**, inteligentne dwukierunkowe **autoskalowanie (`autoScale`)**, **przeciąganie końców na żywo** ze świecącymi uchwytami, **łuk kąta $\theta$** z automatycznym wykrywaniem **kąta prostego (`∟`)**, linie rzutów i konstrukcji oraz renderowanie wskazówek i odpowiedzi w trybie treningu.

## Interfejsy
### `OnVectorsChangedListener`
- `onVectorsChanged(float x1, float y1, float x2, float y2)` — wywoływany na żywo podczas przeciągania grotów `v₁` lub `v₂`.

## Główne metody publiczne
- `setVectors(float x1, float y1, float x2, float y2)` / `setTempVector(float tx, float ty)` / `resetCanvas()`
- `setResult(float rx, float ry)` / `setResult2(float rx2, float ry2)` / `clearResult()`
- `setSnapToGrid(boolean)` / `snapCoordinate(float)` / `getGridStepMath()`
- `setEndpointDraggingEnabled(boolean)` / `setOnVectorsChangedListener(OnVectorsChangedListener)`
- `screenToMathX(float)` / `screenToMathY(float)` / `autoScale()`
- `setShowProjections(boolean)` / `setShowConstruction(boolean)` / `setShowAngle(boolean)` / `setIsSubtraction(boolean)` / `setAnimationProgress(float)`
- `setUserAnswer(float ux, float uy, Boolean isCorrect)` / `clearUserAnswer()` / `setPracticeHint(PracticeEngine.Operation)`

## Warstwy renderowania (`onDraw`)
1. Tło płótna dopasowane do motywu i adaptacyjna siatka 1–2–5 (`drawGrid`).
2. Osie `X` / `Y` ze strzałkami i etykietami.
3. Opcjonalne rzuty na osie oraz przerywane linie konstrukcyjne równoległoboku / wektora przeciwnego.
4. Łuk kąta $\theta$ lub kwadrat kąta prostego `∟` z etykietą stopni (`drawAngleBetweenVectors`), a także wskazówki konstrukcyjne dla treningu (`drawPracticeConstructionHint`).
5. `v₁`, `v₂` (z uchwytami przeciągania), wektor podglądu, wektory wynikowe `R`/`D` oraz wektor odpowiedzi użytkownika (`?` / `✓` / `✗`).
6. Znacznik początku układu i kapsułka kroku siatki w lewym dolnym rogu (`drawGridScaleChip`).
