# StartFragment

## תיאור
`StartFragment` הוא מסך הבית הראשי בתוך `MainActivity`. הוא מציג כרטיס פתיחה בגרדיאנט EdTech, תגיות מושגים צבעוניות (`v₁`, `v₂`, `R (+)`, `D (−)`), כפתור ראשי **התחל עכשיו** להתחלת השיעור בן 4 השלבים, כפתור טונאלי **מצב תרגול** לפתיחת `PracticeFragment`, ותגית ספירה לאחור של 7 שניות להפעלה אוטומטית.

## מתודות
### `onCreateView(LayoutInflater, ViewGroup, Bundle)`
- **תיאור**: מנפחת את `fragment_start.xml`.

### `onViewCreated(View, Bundle)`
- **תיאור**: מחברת את כפתורי **התחל עכשיו** (`action_start_to_drawing`) ו**מצב תרגול** (`action_start_to_practice`) ומפעילה `CountDownTimer` של 7 שניות המנווט אוטומטית אל `DrawingFragment`.

### `navigateTo(int)`
- **תיאור**: מבטלת את טיימר הספירה לאחור ומנווטת בבטחה ליעד שנבחר אם הפרגמנט עדיין מחובר.

### `onDestroyView()`
- **תיאור**: מבטלת את טיימר הספירה לאחור למניעת דליפות זיכרון או ניווט לאחר השמדת התצוגה.
