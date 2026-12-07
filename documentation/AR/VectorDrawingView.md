# VectorDrawingView

## الوصف
`VectorDrawingView` هي عنصر `View` مخصص يعرض مستوى الإحداثيات الرياضي التفاعلي عبر شاشات الرسم والجمع والطرح والملخص والتدريب. تتضمن **شبكة تكيفية 1–2–5** مع شارة حية لخطوة الشبكة، **المحاذاة إلى الشبكة**، **تحجيماً تلقائياً ذكياً ثنائي الاتجاه (`autoScale`)**، **سحباً مباشراً للنهايات** مع مقابض لمس متوهجة، **قوس الزاوية $\theta$** مع كشف تلقائي لـ**الزاوية القائمة (`∟`)**، خطوط الإسقاط والإنشاء، وعرض التلميحات وإجابات المستخدم في وضع التدريب.

## الواجهات
### `OnVectorsChangedListener`
- `onVectorsChanged(float x1, float y1, float x2, float y2)` — تُستدعى لحظياً أثناء سحب المستخدم لرأس `v₁` أو `v₂`.

## الدوال العامة الرئيسية
- `setVectors(float x1, float y1, float x2, float y2)` / `setTempVector(float tx, float ty)` / `resetCanvas()`
- `setResult(float rx, float ry)` / `setResult2(float rx2, float ry2)` / `clearResult()`
- `setSnapToGrid(boolean)` / `snapCoordinate(float)` / `getGridStepMath()`
- `setEndpointDraggingEnabled(boolean)` / `setOnVectorsChangedListener(OnVectorsChangedListener)`
- `screenToMathX(float)` / `screenToMathY(float)` / `autoScale()`
- `setShowProjections(boolean)` / `setShowConstruction(boolean)` / `setShowAngle(boolean)` / `setIsSubtraction(boolean)` / `setAnimationProgress(float)`
- `setUserAnswer(float ux, float uy, Boolean isCorrect)` / `clearUserAnswer()` / `setPracticeHint(PracticeEngine.Operation)`

## طبقات التصيير (`onDraw`)
1. خلفية اللوحة المتوافقة مع السمة والشبكة التكيفية 1–2–5 (`drawGrid`).
2. محورا `X` و`Y` مع رؤوس الأسهم والتسميات.
3. إسقاطات اختيارية على المحاور وخطوط إنشاء متقطعة لمتوازي الأضلاع / المتجه المعاكس.
4. قوس الزاوية $\theta$ أو مربع الزاوية القائمة `∟` مع شارة الدرجات (`drawAngleBetweenVectors`)، بالإضافة إلى تلميحات الإنشاء في وضع التدريب (`drawPracticeConstructionHint`).
5. `v₁` و`v₂` (مع مقابض السحب)، متجه المعاينة الحية، متجهات النتيجة `R`/`D`، ومتجه إجابة المستخدم في وضع التدريب (`?` / `✓` / `✗`).
6. علامة نقطة الأصل وشارة خطوة الشبكة أسفل اليسار (`drawGridScaleChip`).
