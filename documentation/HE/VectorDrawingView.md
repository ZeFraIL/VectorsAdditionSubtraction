# VectorDrawingView

## תיאור
`VectorDrawingView` היא תצוגת `View` מותאמת אישית המרנדרת את מישור הצירים המתמטי האינטראקטיבי במסכי הציור, החיבור, החיסור, הסיכום והתרגול. היא כוללת **רשת אדפטיבית 1–2–5** עם תגית צעד רשת חיה, **הצמדה לרשת**, **קנה מידה אוטומטי דו-כיווני (`autoScale`)**, **גרירת קצוות חיה** עם ידיות מגע זוהרות, **קשת זווית $\theta$** עם זיהוי אוטומטי של **זווית ישרה (`∟`)**, קווי היטל ובנייה, ורינדור רמזים ותשובות משתמש במצב תרגול.

## ממשקים
### `OnVectorsChangedListener`
- `onVectorsChanged(float x1, float y1, float x2, float y2)` — מופעל בזמן אמת כשהמשתמש גורר את ראשי `v₁` או `v₂`.

## מתודות ציבוריות מרכזיות
- `setVectors(float x1, float y1, float x2, float y2)` / `setTempVector(float tx, float ty)` / `resetCanvas()`
- `setResult(float rx, float ry)` / `setResult2(float rx2, float ry2)` / `clearResult()`
- `setSnapToGrid(boolean)` / `snapCoordinate(float)` / `getGridStepMath()`
- `setEndpointDraggingEnabled(boolean)` / `setOnVectorsChangedListener(OnVectorsChangedListener)`
- `screenToMathX(float)` / `screenToMathY(float)` / `autoScale()`
- `setShowProjections(boolean)` / `setShowConstruction(boolean)` / `setShowAngle(boolean)` / `setIsSubtraction(boolean)` / `setAnimationProgress(float)`
- `setUserAnswer(float ux, float uy, Boolean isCorrect)` / `clearUserAnswer()` / `setPracticeHint(PracticeEngine.Operation)`

## שכבות רינדור (`onDraw`)
1. רקע קנבס מותאם ערכת נושא ורשת אדפטיבית 1–2–5 (`drawGrid`).
2. צירי `X` / `Y` עם חיצים ותוויות.
3. היטלים אופציונליים על הצירים וקווי בנייה מקווקווים של מקבילית / וקטור נגדי.
4. קשת זווית $\theta$ או ריבוע זווית ישרה `∟` עם תגית מעלות (`drawAngleBetweenVectors`), וכן רמזי בנייה במצב תרגול (`drawPracticeConstructionHint`).
5. `v₁`, `v₂` (עם ידיות גרירה), וקטור תצוגה מקדימה, וקטורי תוצאה `R`/`D`, ווקטור תשובת משתמש במצב תרגול (`?` / `✓` / `✗`).
6. סמן ראשית ותגית צעד הרשת בפינה השמאלית התחתונה (`drawGridScaleChip`).
