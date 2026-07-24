# StartFragment

## תיאור
`StartFragment` הוא המסך הראשון של האפליקציה. הוא משמש כמסך פתיחה (splash screen) המציג את שם האפליקציה וטיימר לספירה לאחור. לאחר 7 שניות, הוא מעביר אוטומטית את המשתמש למסך הציור. הוא כולל גם כפתור "Start Now" למעבר מיידי.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפח (Inflates) את פריסת ה-`fragment_start.xml` ומחזיר את תצוגת השורש.

### `onViewCreated(View, Bundle)`
- **תיאור**: מגדיר את רכיבי הממשק, כולל מאזין ללחיצה על הכפתור ו-`CountDownTimer` למעבר אוטומטי.

### `navigateToDrawing()`
- **תיאור**: מבטל את הטיימר ומשתמש ב-`NavController` כדי לעבור ל-`DrawingFragment`.

### `onDestroyView()`
- **תיאור**: מבטיח שהטיימר יבוטל כאשר התצוגה מושמדת כדי למנוע דליפות זיכרון או ניסיונות ניווט מפרגמנט שאינו מחובר.
