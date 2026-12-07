# VectorDrawingView

## Описание
`VectorDrawingView` — кастомный `View`, отрисовывающий интерактивную математическую координатную плоскость на экранах Рисования, Сложения, Вычитания, Итога и Тренажёра. Поддерживает адаптивную **сетку 1–2–5** с плашкой шага, **привязку к сетке**, умное двустороннее **автомасштабирование**, **живое перетаскивание концов** с подсветкой маркеров, **дугу угла $\theta$** с автоматическим **маркером прямого угла (`∟`)**, проекции, линии построения, а также вектор ответа и пунктирные подсказки тренажёра.

## Интерфейсы
### `OnVectorsChangedListener`
- `onVectorsChanged(float x1, float y1, float x2, float y2)` — вызывается в реальном времени при перетаскивании концов `v₁` или `v₂`.

## Основные публичные методы
- `setVectors(float x1, float y1, float x2, float y2)` / `setTempVector(float tx, float ty)` / `resetCanvas()`
- `setResult(float rx, float ry)` / `setResult2(float rx2, float ry2)` / `clearResult()`
- `setSnapToGrid(boolean)` / `snapCoordinate(float)` / `getGridStepMath()`
- `setEndpointDraggingEnabled(boolean)` / `setOnVectorsChangedListener(OnVectorsChangedListener)`
- `screenToMathX(float)` / `screenToMathY(float)` / `autoScale()`
- `setShowProjections(boolean)` / `setShowConstruction(boolean)` / `setShowAngle(boolean)` / `setIsSubtraction(boolean)` / `setAnimationProgress(float)`
- `setUserAnswer(float ux, float uy, Boolean isCorrect)` / `clearUserAnswer()` / `setPracticeHint(PracticeEngine.Operation)`

## Слои отрисовки (`onDraw`)
1. Фон холста и адаптивная сетка 1–2–5 (`drawGrid`).
2. Оси `X` / `Y` со стрелками и подписями.
3. Опциональные проекции и пунктирные линии построения.
4. Дуга угла $\theta$ или квадрат прямого угла `∟` с плашкой градусов (`drawAngleBetweenVectors`) и пунктирные подсказки тренажёра (`drawPracticeConstructionHint`).
5. Векторы `v₁`, `v₂` (с маркерами перетаскивания), предпросмотр, результирующие `R`/`D` и вектор ответа тренажёра (`?` / `✓` / `✗`).
6. Точка начала координат и плашка шага сетки внизу слева (`drawGridScaleChip`).
