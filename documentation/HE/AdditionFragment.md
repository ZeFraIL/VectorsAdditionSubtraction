# AdditionFragment

## תיאור
`AdditionFragment` מייצג את שלב 2 בשיעור וממחיש חיבור וקטורים $\vec{R} = \vec{v_1} + \vec{v_2}$. המסך מריץ אנימציה בת 6 שניות, תומך ב**גרירת קצוות חיה** של `v₁` ו-`v₂` (המבטלת מוקדם את אנימציית הפתיחה בעת גרירה), מציג בזמן אמת קואורדינטות, אורך, זווית קוטבית וזווית $\theta$, וכולל מתגי **היטלים**, **קווי בנייה** ו**הצמדה לרשת** לצד כפתור **אנליטיקה** הפותח את `VectorAnalyticsSheet`.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפחת את `fragment_addition.xml`.

### `onViewCreated(View, Bundle)`
- **תיאור**: קוראת את `x1`, `y1`, `x2`, `y2` ו-`snapToGrid`, מגדירה את `VectorDrawingView` עם גרירת קצוות חיה ו-`OnVectorsChangedListener`, מפעילה את `ValueAnimator` (6 שניות) ומעבירה את הקואורדינטות המעודכנות ו-`snapToGrid` אל `SubtractionFragment`.

### `updateAdditionResult()`
- **תיאור**: מחשבת את `R = (x1 + x2, y1 + y2)`, האורך, הזווית הקוטבית (מעלות/רדיאנים) והזווית $\theta$ באמצעות `VectorMath`, ומעדכנת את הקנבס וכרטיס התוצאה בזמן אמת.

### `revealResult(boolean)`
- **תיאור**: חושפת את כרטיס הנוסחה וכפתור **הבא** (עם אנימציה בסיום רגיל, או מיידית בעת גרירה מוקדמת).

### `onDestroyView()`
- **תיאור**: מבטלת כל `ValueAnimator` פעיל למניעת דליפות מחזור חיים.
