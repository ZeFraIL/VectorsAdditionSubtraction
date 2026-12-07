# VectorDrawingView

## Опис
`VectorDrawingView` — це кастомний `View`, що відображає інтерактивну математичну координатну площину на екранах малювання, додавання, віднімання, підсумку та тренажера. Підтримує адаптивну **сітку 1–2–5** із живим бейджем кроку, **прив'язку до сітки**, розумне двостороннє **автомасштабування (`autoScale`)**, **живе перетягування кінців** із підсвіченими ручками, **дугу кута $\theta$** з автоматичним розпізнаванням **прямого кута (`∟`)**, лінії проєкцій/побудови, а також відображення підказок і відповідей у режимі тренажера.

## Інтерфейси
### `OnVectorsChangedListener`
- `onVectorsChanged(float x1, float y1, float x2, float y2)` — викликається в реальному часі під час перетягування кінців `v₁` або `v₂`.

## Основні публічні методи
- `setVectors(float x1, float y1, float x2, float y2)` / `setTempVector(float tx, float ty)` / `resetCanvas()`
- `setResult(float rx, float ry)` / `setResult2(float rx2, float ry2)` / `clearResult()`
- `setSnapToGrid(boolean)` / `snapCoordinate(float)` / `getGridStepMath()`
- `setEndpointDraggingEnabled(boolean)` / `setOnVectorsChangedListener(OnVectorsChangedListener)`
- `screenToMathX(float)` / `screenToMathY(float)` / `autoScale()`
- `setShowProjections(boolean)` / `setShowConstruction(boolean)` / `setShowAngle(boolean)` / `setIsSubtraction(boolean)` / `setAnimationProgress(float)`
- `setUserAnswer(float ux, float uy, Boolean isCorrect)` / `clearUserAnswer()` / `setPracticeHint(PracticeEngine.Operation)`

## Шари рендерингу (`onDraw`)
1. Фон полотна відповідно до теми та адаптивна сітка 1–2–5 (`drawGrid`).
2. Осі `X` / `Y` зі стрілками та підписами.
3. Опціональні проєкції на осі й пунктирні лінії побудови паралелограма / протилежного вектора.
4. Дуга кута $\theta$ або квадрат прямого кута `∟` із підписом градусів (`drawAngleBetweenVectors`), а також підказки побудови для тренажера (`drawPracticeConstructionHint`).
5. `v₁`, `v₂` (із ручками перетягування), вектор попереднього перегляду, результуючі вектори `R`/`D` і вектор відповіді користувача (`?` / `✓` / `✗`).
6. Маркер початку координат і бейдж кроку сітки в нижньому лівому куті (`drawGridScaleChip`).
