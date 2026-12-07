# SummaryFragment

## תיאור
`SummaryFragment` מייצג את שלב 4 בשיעור ומציג יחד את `v₁` (כחול), `v₂` (אדום), `R = v₁ + v₂` (ירוק) ו-`D = v₁ − v₂` (מגנטה). המשתמש יכול לגרור את `v₁` ו-`v₂` בזמן אמת (תוך הפעלה מחדש של כפתור **שמירה** לאחר שינוי), לצפות ברצועת אנליטיקה חיה (`θ`, `v₁·v₂` ותגית קשר), לפתוח את `VectorAnalyticsSheet` המלא, **לשתף** את התרשים כ-PNG + דוח מפורמט דרך `VectorShareHelper`, לשמור את שתי התוצאות ל-SQLite, להתחיל מחדש או לפתוח את ההיסטוריה.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפחת את `fragment_summary.xml`.

### `onViewCreated(View, Bundle)`
- **תיאור**: מגדירה את `VectorDrawingView` עם שני וקטורי התוצאה, גרירה חיה ומתגי עזר; מחברת את **שיתוף**, רצועת האנליטיקה הלחיצה, **שמירה למסד הנתונים** (`ExecutorService` ברקע), **תרגיל חדש** ו**צפייה בהיסטוריה**.

### `updateLiveAnalyticsStrip()`
- **תיאור**: מחשבת מחדש את $\theta$, המכפלה הסקלרית $v_1 \cdot v_2$ ותגית הקשר הצבעונית (`VectorAnalyticsSheet.applyRelationBadge`) בכל שינוי בווקטורים.

### `onDestroy()`
- **תיאור**: סוגרת את ה-`ExecutorService` שפועל ברקע.
