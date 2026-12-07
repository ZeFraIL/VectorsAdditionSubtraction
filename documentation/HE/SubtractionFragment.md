# SubtractionFragment

## תיאור
`SubtractionFragment` מייצג את שלב 3 בשיעור וממחיש חיסור וקטורים $\vec{D} = \vec{v_1} - \vec{v_2}$ בתור $\vec{v_1} + (-\vec{v_2})$. בדומה ל-`AdditionFragment`, הוא תומך בגרירת קצוות בזמן אמת, חישוב חי של קואורדינטות ההפרש, האורך, הזווית הקוטבית והזווית $\theta$, מתגי עזר (**היטלים**, **קווי בנייה**, **הצמדה לרשת**) וגישה ישירה אל `VectorAnalyticsSheet`.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפחת את `fragment_subtraction.xml`.

### `onViewCreated(View, Bundle)`
- **תיאור**: קוראת את `x1`, `y1`, `x2`, `y2` ו-`snapToGrid`, מגדירה את `VectorDrawingView` במצב חיסור עם גרירה חיה, מפעילה את האנימציה של 6 שניות ומעבירה ערכים מעודכנים אל `SummaryFragment`.

### `updateSubtractionResult()`
- **תיאור**: מחשבת את `D = (x1 - x2, y1 - y2)`, האורך, הזווית הקוטבית והזווית $\theta$ דרך `VectorMath`, ומעדכנת את הקנבס והממשק בזמן אמת.

### `revealResult(boolean)`
- **תיאור**: מציגה את כרטיס הנוסחה וכפתור **הבא: סיכום**.

### `onDestroyView()`
- **תיאור**: מבטלת כל `ValueAnimator` פעיל.
